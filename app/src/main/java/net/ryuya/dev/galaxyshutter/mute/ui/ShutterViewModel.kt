package net.ryuya.dev.galaxyshutter.mute.ui

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import net.ryuya.dev.galaxyshutter.mute.settings.ShutterSettingsManager
import rikka.shizuku.Shizuku

class ShutterViewModel(context: Context) : ViewModel() {
    private val shutterManager = ShutterSettingsManager(context.applicationContext)
    private val _uiState = MutableStateFlow(ShutterUiState())
    val uiState = _uiState.asStateFlow()
    private var pollingJob: Job? = null
    private var refreshJob: Job? = null
    private var writing = false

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

    fun startPolling() {
        pollingJob?.cancel()
        pollingJob = viewModelScope.launch {
            while (true) {
                checkStatusAndLoad()
                delay(60_000)
            }
        }
    }

    fun stopPolling() {
        pollingJob?.cancel()
        pollingJob = null
    }

    fun requestAccess() {
        if (shutterManager.access() == ShutterSettingsManager.Access.DENIED) {
            runCatching {
                if (!Shizuku.shouldShowRequestPermissionRationale()) {
                    Shizuku.requestPermission(SHUTTER_PERMISSION_REQUEST)
                }
            }
        }
        checkStatusAndLoad()
    }

    fun checkStatusAndLoad() {
        if (writing) return
        refreshJob?.cancel()
        refreshJob = viewModelScope.launch { refresh() }
    }

    private suspend fun refresh(updateFailed: Boolean = _uiState.value.updateFailed) {
        val (permission, current) = withContext(Dispatchers.IO) {
            val access = when (shutterManager.access()) {
                ShutterSettingsManager.Access.UNAVAILABLE -> PermissionState.ShizukuUnavailable
                ShutterSettingsManager.Access.DENIED -> PermissionState.ShizukuDenied
                ShutterSettingsManager.Access.GRANTED -> PermissionState.Granted
            }
            access to if (access == PermissionState.Granted) shutterManager.isShutterSoundEnabled() else null
        }
        _uiState.value = ShutterUiState(permission, current, isLoading = false, updateFailed = updateFailed)
    }

    fun toggleShutterSound() {
        if (writing || _uiState.value.isLoading) return
        val current = _uiState.value.isShutterSoundEnabled ?: return
        refreshJob?.cancel()
        writing = true
        _uiState.update { it.copy(isLoading = true, updateFailed = false) }
        viewModelScope.launch {
            try {
                val written = shutterManager.setShutterSoundEnabled(!current)
                refresh(updateFailed = !written)
            } finally {
                writing = false
            }
        }
    }

    override fun onCleared() {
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

data class ShutterUiState(
    val permissionState: PermissionState = PermissionState.Checking,
    val isShutterSoundEnabled: Boolean? = null,
    val isLoading: Boolean = true,
    val updateFailed: Boolean = false,
)

enum class PermissionState { Checking, Granted, ShizukuUnavailable, ShizukuDenied }
