package net.ryuya.dev.galaxyshutter.mute.ui

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import net.ryuya.dev.galaxyshutter.mute.settings.ShutterSettingsManager
import net.ryuya.dev.galaxyshutter.mute.settings.ShutterSettingsManager.Access
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class ShutterViewModelTest {
    @Test
    fun notificationsDuringSuspendedWriteTriggerOneRefreshAfterCompletion() = runBlocking {
        var refreshes = 0
        val updates = RefreshCoordinator { refreshes++ }
        val finishWrite = CompletableDeferred<Unit>()
        val write = launch(start = CoroutineStart.UNDISPATCHED) {
            updates.write { finishWrite.await() }
        }

        repeat(3) { updates.requestRefresh() }
        updates.write { error("書き込みを重複させない") }
        assertEquals(0, refreshes)
        finishWrite.complete(Unit)
        write.join()
        assertEquals(1, refreshes)

        updates.write {}
        assertEquals(1, refreshes)
        updates.requestRefresh()
        assertEquals(2, refreshes)
    }

    @Test
    fun cancellationFlushesPendingRefreshAndUnlocksWrites() = runBlocking {
        var refreshes = 0
        val updates = RefreshCoordinator { refreshes++ }
        val write = launch(start = CoroutineStart.UNDISPATCHED) {
            updates.write { awaitCancellation() }
        }
        updates.requestRefresh()
        write.cancelAndJoin()
        assertEquals(1, refreshes)
        updates.write { updates.requestRefresh() }
        assertEquals(2, refreshes)
    }

    @Test
    fun failureAlsoFlushesPendingRefreshExactlyOnce() {
        var refreshes = 0
        val updates = RefreshCoordinator { refreshes++ }
        assertThrows(SecurityException::class.java) {
            runBlocking {
                updates.write {
                    updates.requestRefresh()
                    updates.requestRefresh()
                    throw SecurityException()
                }
            }
        }
        assertEquals(1, refreshes)
        updates.requestRefresh()
        assertEquals(2, refreshes)
    }

    @Test
    fun permanentDenialRequiresManagementUntilPermissionIsGranted() {
        assertEquals(PermissionState.ShizukuDenied, ShutterSettingsManager.deniedAccess(false).toPermissionState())
        assertEquals(PermissionState.PermanentlyDenied, ShutterSettingsManager.deniedAccess(true).toPermissionState())
        assertEquals(PermissionState.Granted, Access.GRANTED.toPermissionState())
        assertEquals(PermissionState.ShizukuUnavailable, Access.UNAVAILABLE.toPermissionState())
    }
}
