package net.ryuya.dev.galaxyshutter.mute.ui

import android.content.Context
import android.database.ContentObserver
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import net.ryuya.dev.galaxyshutter.mute.settings.SHUTTER_SOUND_KEY
import net.ryuya.dev.galaxyshutter.mute.settings.ShutterSettingsManager
import net.ryuya.dev.galaxyshutter.mute.settings.ShutterSettingsManager.Access
import net.ryuya.dev.galaxyshutter.mute.settings.ShutterSoundState
import rikka.shizuku.Shizuku

class ShutterViewModel(context: Context) : ViewModel() {
    private val resolver = context.applicationContext.contentResolver
    private val shutterManager = ShutterSettingsManager(context.applicationContext)
    private val _uiState = MutableStateFlow(ShutterUiState())
    val uiState = _uiState.asStateFlow()
    private var refreshJob: Job? = null
    private val updates = RefreshCoordinator {
        refreshJob?.cancel()
        if (_uiState.value.soundState == ShutterSoundState.ReadFailed) {
            _uiState.update { it.copy(isLoading = true) }
        }
        refreshJob = viewModelScope.launch {
            val (access, state) = shutterManager.load()
            _uiState.update {
                it.copy(permissionState = access.toPermissionState(), soundState = state, isLoading = false)
            }
        }
    }

    private var observing = false
    private val settingObserver = object : ContentObserver(Handler(Looper.getMainLooper())) {
        override fun onChange(selfChange: Boolean) {
            if (observing) checkStatusAndLoad()
        }
    }
    private val binderReceived = Shizuku.OnBinderReceivedListener { checkStatusAndLoad() }
    private val binderDead = Shizuku.OnBinderDeadListener { checkStatusAndLoad() }
    private val permissionResult = Shizuku.OnRequestPermissionResultListener { requestCode, _ ->
        if (requestCode == SHUTTER_PERMISSION_REQUEST) checkStatusAndLoad()
    }

    init {
        Shizuku.addBinderReceivedListenerSticky(binderReceived)
        Shizuku.addBinderDeadListener(binderDead)
        Shizuku.addRequestPermissionResultListener(permissionResult)
    }

    fun startObserving() {
        if (observing) return
        // 端末が監視を拒否する場合も、画面復帰時の読み取りは継続する。
        observing = try {
            resolver.registerContentObserver(Settings.System.getUriFor(SHUTTER_SOUND_KEY), false, settingObserver)
            true
        } catch (_: RuntimeException) {
            false
        }
    }

    fun stopObserving() {
        if (!observing) return
        observing = false
        try {
            resolver.unregisterContentObserver(settingObserver)
        } catch (_: RuntimeException) {
            // 解除できなかった場合にも、停止中の通知は無視する。
        }
    }

    fun requestAccess() {
        viewModelScope.launch {
            shutterManager.requestAccess(SHUTTER_PERMISSION_REQUEST)
            checkStatusAndLoad()
        }
    }

    fun checkStatusAndLoad() = updates.requestRefresh()

    fun setShutterSoundEnabled(enabled: Boolean) {
        val current = _uiState.value
        if (current.isLoading || current.permissionState != PermissionState.Granted ||
            current.soundState == null || current.soundState == ShutterSoundState.ReadFailed
        ) return

        viewModelScope.launch {
            updates.write {
                refreshJob?.cancel()
                _uiState.update { it.copy(isLoading = true, updateFailed = false) }
                val written = shutterManager.setShutterSoundEnabled(enabled)
                _uiState.update { it.copy(updateFailed = !written) }
                // 書き込み後の確認と、その間に届いた通知を一回の読み取りにまとめる。
                checkStatusAndLoad()
            }
        }
    }

    override fun onCleared() {
        stopObserving()
        Shizuku.removeBinderReceivedListener(binderReceived)
        Shizuku.removeBinderDeadListener(binderDead)
        Shizuku.removeRequestPermissionResultListener(permissionResult)
        super.onCleared()
    }

    class Factory(private val context: Context) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T = ShutterViewModel(context) as T
    }

    private companion object {
        const val SHUTTER_PERMISSION_REQUEST = 1
    }
}

/** メインスレッドで書き込み中の再確認要求をまとめ、例外やキャンセル時にも保留を解除する。 */
internal class RefreshCoordinator(private val refresh: () -> Unit) {
    private var writing = false
    private var pendingRefresh = false

    fun requestRefresh() {
        if (writing) pendingRefresh = true else refresh()
    }

    suspend fun write(action: suspend () -> Unit) {
        if (writing) return
        writing = true
        try {
            action()
        } finally {
            writing = false
            if (pendingRefresh) {
                pendingRefresh = false
                refresh()
            }
        }
    }
}

data class ShutterUiState(
    val permissionState: PermissionState = PermissionState.Checking,
    val soundState: ShutterSoundState? = null,
    val isLoading: Boolean = true,
    val updateFailed: Boolean = false,
)

enum class PermissionState { Checking, Granted, ShizukuUnavailable, ShizukuDenied, PermanentlyDenied }

internal fun Access.toPermissionState(): PermissionState = when (this) {
    Access.UNAVAILABLE -> PermissionState.ShizukuUnavailable
    Access.DENIED -> PermissionState.ShizukuDenied
    Access.PERMANENTLY_DENIED -> PermissionState.PermanentlyDenied
    Access.GRANTED -> PermissionState.Granted
}
