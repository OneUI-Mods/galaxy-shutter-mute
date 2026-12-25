package net.ryuya.dev.galaxyshutter.mute.settings

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class ShutterSettingsManagerTest {
    @Test
    fun onlyExactZeroAndOneAreSwitchValues() {
        assertEquals(ShutterSoundState.Off, ShutterSettingsManager.parseShutterSoundValue("0"))
        assertEquals(ShutterSoundState.On, ShutterSettingsManager.parseShutterSoundValue("1"))
        assertEquals(ShutterSoundState.Undefined, ShutterSettingsManager.parseShutterSoundValue(null))
        for (value in listOf("2", "-1", "abc", "null", "", "01", " 1", "0\n")) {
            assertEquals(value, ShutterSoundState.Invalid, ShutterSettingsManager.parseShutterSoundValue(value))
        }
    }

    @Test
    fun successfulSystemReadsNeverStartTheService() = runBlocking {
        for (value in listOf(null, "2", "0", "1")) {
            val actual = ShutterSettingsManager.readShutterSound(
                readSystem = { value },
                readService = { error("通常の読み取りが成功した場合はサービスを呼び出さない") },
            )
            assertEquals(ShutterSettingsManager.parseShutterSoundValue(value), actual)
        }
    }

    @Test
    fun deniedSystemReadUsesServiceAndDistinguishesMissingFromFailure() = runBlocking {
        val results = mapOf(
            "0" to ShutterSoundState.Off,
            "1" to ShutterSoundState.On,
            "null" to ShutterSoundState.Undefined,
            "abc" to ShutterSoundState.Invalid,
            null to ShutterSoundState.ReadFailed,
        )
        for ((output, expected) in results) {
            var calls = 0
            val state = ShutterSettingsManager.readShutterSound(
                readSystem = { throw SecurityException() },
                readService = {
                    calls++
                    output
                },
            )
            assertEquals(1, calls)
            assertEquals(expected, state)
        }
    }

    @Test
    fun cancellationDoesNotStartFallback() {
        assertThrows(CancellationException::class.java) {
            runBlocking {
                ShutterSettingsManager.readShutterSound(
                    readSystem = { throw CancellationException() },
                    readService = { error("キャンセル後に接続しない") },
                )
            }
        }
    }
}
