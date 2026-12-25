package net.ryuya.dev.galaxyshutter.mute.settings

import android.content.Context
import android.os.Binder
import android.os.Build
import android.os.SystemClock
import java.io.IOException
import java.util.concurrent.TimeUnit
import kotlin.system.exitProcess

internal const val SHUTTER_SOUND_KEY = "csc_pref_camera_forced_shuttersound_key"

class ShutterUserService(context: Context) : IShutterUserService.Stub() {
    private val ownerUid = context.applicationInfo.uid
    private val user = (ownerUid / 100_000).toString()

    override fun setEnabled(enabled: Boolean): Boolean {
        if (Binder.getCallingUid() != ownerUid) return false
        val value = if (enabled) "1" else "0"
        return command("put", value) != null && command("get") == value
    }

    override fun readShutterSoundValue(): String? {
        if (Binder.getCallingUid() != ownerUid) return null
        return command("get")
    }

    private fun command(verb: String, value: String? = null): String? {
        val args = mutableListOf("/system/bin/settings", "--user", user, verb, "system", SHUTTER_SOUND_KEY)
        if (value != null) args.add(value)
        val process = try {
            ProcessBuilder(args).start()
        } catch (_: IOException) {
            return null
        }
        try {
            val finished = if (Build.VERSION.SDK_INT >= 26) {
                process.waitFor(2, TimeUnit.SECONDS)
            } else {
                waitForExit(process)
            }
            if (!finished || process.exitValue() != 0) return null
            // 終了コードが正常でも、標準エラーに出た診断を設定値として扱わない。
            if (process.errorStream.use { it.read() } != -1) return null
            // コマンドが付加する末尾の改行だけを除き、設定値中の空白や改行は残す。
            val output = process.inputStream.bufferedReader().use { it.readText() }
            if (verb == "get" && output.isEmpty()) return null
            return output.removeSuffix("\n")
        } catch (_: IOException) {
            return null
        } catch (_: InterruptedException) {
            Thread.currentThread().interrupt()
            return null
        } finally {
            if (Build.VERSION.SDK_INT >= 26) process.destroyForcibly() else process.destroy()
        }
    }

    private fun waitForExit(process: Process): Boolean {
        val deadline = SystemClock.elapsedRealtime() + 2000
        do {
            if (runCatching { process.exitValue() }.isSuccess) return true
            Thread.sleep(25)
        } while (SystemClock.elapsedRealtime() < deadline)
        return false
    }

    override fun destroy(): Unit = exitProcess(0)
}
