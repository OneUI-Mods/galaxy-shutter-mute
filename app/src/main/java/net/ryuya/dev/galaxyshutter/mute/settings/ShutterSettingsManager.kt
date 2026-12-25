package net.ryuya.dev.galaxyshutter.mute.settings

import android.content.ComponentName
import android.content.Context
import android.content.ServiceConnection
import android.content.pm.PackageManager
import android.os.IBinder
import android.os.RemoteException
import android.provider.Settings
import java.util.concurrent.atomic.AtomicReference
import kotlin.coroutines.resume
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import net.ryuya.dev.galaxyshutter.mute.BuildConfig
import rikka.shizuku.Shizuku

enum class ShutterSoundState { On, Off, Undefined, Invalid, ReadFailed }

private val shutterIo = Dispatchers.IO.limitedParallelism(1)

class ShutterSettingsManager(private val context: Context) {
    enum class Access { UNAVAILABLE, DENIED, PERMANENTLY_DENIED, GRANTED }

    private fun access(): Access = try {
        when {
            !Shizuku.pingBinder() || Shizuku.getVersion() < 13 -> Access.UNAVAILABLE
            Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED -> Access.GRANTED
            else -> deniedAccess(Shizuku.shouldShowRequestPermissionRationale())
        }
    } catch (_: RuntimeException) {
        Access.UNAVAILABLE
    }

    suspend fun requestAccess(requestCode: Int) = withContext(shutterIo) {
        if (access() == Access.DENIED) {
            try {
                Shizuku.requestPermission(requestCode)
            } catch (_: RuntimeException) {
                // 要求直前に切断された場合も、呼び出し元で権限を再確認する。
            }
        }
    }

    suspend fun load(): Pair<Access, ShutterSoundState?> = withContext(shutterIo) {
        val permission = access()
        if (permission != Access.GRANTED) return@withContext permission to null
        val state = readShutterSound(
            readSystem = { Settings.System.getString(context.contentResolver, SHUTTER_SOUND_KEY) },
            readService = { ShutterServiceConnection.call { it.readShutterSoundValue() } },
        )
        permission to state
    }

    suspend fun setShutterSoundEnabled(enabled: Boolean): Boolean = withContext(shutterIo) {
        access() == Access.GRANTED && ShutterServiceConnection.call { it.setEnabled(enabled) } == true
    }

    internal companion object {
        fun deniedAccess(shouldShowRationale: Boolean): Access =
            if (shouldShowRationale) Access.PERMANENTLY_DENIED else Access.DENIED

        fun parseShutterSoundValue(value: String?): ShutterSoundState = when (value) {
            "0" -> ShutterSoundState.Off
            "1" -> ShutterSoundState.On
            null -> ShutterSoundState.Undefined
            else -> ShutterSoundState.Invalid
        }

        suspend fun readShutterSound(
            readSystem: () -> String?,
            readService: suspend () -> String?,
        ): ShutterSoundState = try {
            parseShutterSoundValue(readSystem())
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: RuntimeException) {
            // settings get は未定義を文字列「null」で返す。接続やコマンドの失敗とは区別する。
            val output = readService()
            if (output == null) ShutterSoundState.ReadFailed
            else parseShutterSoundValue(output.takeUnless { it == "null" })
        }
    }
}

/** 同じタグの接続はプロセスで一つに限定し、接続待ちの中断中も次の操作を開始させない。 */
private object ShutterServiceConnection : ServiceConnection {
    private val lock = Mutex()
    private val waiting = AtomicReference<CancellableContinuation<IBinder?>?>()
    private val args = Shizuku.UserServiceArgs(
        ComponentName(BuildConfig.APPLICATION_ID, ShutterUserService::class.java.name)
    ).tag("shutter-setting").version(BuildConfig.VERSION_CODE)
        .daemon(false).processNameSuffix("shutter_setting")

    override fun onServiceConnected(name: ComponentName, binder: IBinder) {
        waiting.getAndSet(null)?.resume(binder)
    }

    override fun onServiceDisconnected(name: ComponentName) {
        waiting.getAndSet(null)?.resume(null)
    }

    suspend fun <T> call(operation: (IShutterUserService) -> T): T? = lock.withLock {
        try {
            val binder = withTimeoutOrNull(5_000) {
                suspendCancellableCoroutine<IBinder?> { continuation ->
                    waiting.set(continuation)
                    continuation.invokeOnCancellation { waiting.compareAndSet(continuation, null) }
                    if (!continuation.isActive) return@suspendCancellableCoroutine
                    try {
                        Shizuku.bindUserService(args, this@ShutterServiceConnection)
                    } catch (cancelled: CancellationException) {
                        continuation.cancel(cancelled)
                    } catch (_: RuntimeException) {
                        waiting.getAndSet(null)?.resume(null)
                    }
                }
            } ?: return@withLock null
            currentCoroutineContext().ensureActive()
            operation(IShutterUserService.Stub.asInterface(binder))
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: RemoteException) {
            null
        } catch (_: RuntimeException) {
            null
        } finally {
            waiting.set(null)
            // 13.1.5 では接続キャッシュの解除とサービス停止が別経路。片方が失敗しても両方試みる。
            unbind(removeService = false)
            unbind(removeService = true)
        }
    }

    private fun unbind(removeService: Boolean) {
        try {
            Shizuku.unbindUserService(args, this, removeService)
        } catch (_: RuntimeException) {
            // 切断済みでも元の結果やキャンセルを上書きしない。
        }
    }
}
