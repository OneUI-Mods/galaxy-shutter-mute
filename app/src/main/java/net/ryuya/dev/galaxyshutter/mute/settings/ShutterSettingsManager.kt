package net.ryuya.dev.galaxyshutter.mute.settings

import android.content.ComponentName
import android.content.Context
import android.content.ServiceConnection
import android.content.pm.PackageManager
import android.os.IBinder
import android.provider.Settings
import kotlin.coroutines.resume
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import net.ryuya.dev.galaxyshutter.mute.BuildConfig
import rikka.shizuku.Shizuku

class ShutterSettingsManager(private val context: Context) {
    enum class Access { UNAVAILABLE, DENIED, GRANTED }

    fun access(): Access = try {
        when {
            !Shizuku.pingBinder() || Shizuku.getVersion() < 13 -> Access.UNAVAILABLE
            Shizuku.checkSelfPermission() != PackageManager.PERMISSION_GRANTED -> Access.DENIED
            else -> Access.GRANTED
        }
    } catch (_: RuntimeException) {
        Access.UNAVAILABLE
    }

    fun isShutterSoundEnabled(): Boolean? = try {
        Settings.System.getInt(context.contentResolver, SHUTTER_SOUND_KEY, 1) == 1
    } catch (_: SecurityException) {
        null
    } catch (_: IllegalArgumentException) {
        null
    }

    suspend fun setShutterSoundEnabled(enabled: Boolean): Boolean {
        if (access() != Access.GRANTED) return false
        val args = Shizuku.UserServiceArgs(ComponentName(context, ShutterUserService::class.java))
            .tag("shutter-setting").version(BuildConfig.VERSION_CODE)
            .daemon(false).processNameSuffix("shutter_setting")
        var connection: ServiceConnection? = null
        return try {
            val service = withTimeoutOrNull(5000) {
                suspendCancellableCoroutine<IShutterUserService?> { result ->
                    val client = object : ServiceConnection {
                        override fun onServiceConnected(name: ComponentName, binder: IBinder) {
                            if (result.isActive) result.resume(IShutterUserService.Stub.asInterface(binder))
                        }

                        override fun onServiceDisconnected(name: ComponentName) {
                            if (result.isActive) result.resume(null)
                        }
                    }
                    connection = client
                    Shizuku.bindUserService(args, client)
                }
            } ?: return false
            withContext(Dispatchers.IO) { service.setEnabled(enabled) }
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: android.os.RemoteException) {
            false
        } catch (_: RuntimeException) {
            false
        } finally {
            connection?.let { client ->
                runCatching { Shizuku.unbindUserService(args, client, true) }
            }
        }
    }
}
