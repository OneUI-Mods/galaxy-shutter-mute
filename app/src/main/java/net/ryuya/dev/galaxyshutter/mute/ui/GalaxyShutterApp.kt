package net.ryuya.dev.galaxyshutter.mute.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.LifecycleStartEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import net.ryuya.dev.galaxyshutter.mute.ui.theme.GalaxyShutterMuteTheme
import net.ryuya.dev.galaxyshutter.mute.ui.theme.rememberMaterialYouEnabled

/** 表示中だけ設定を監視し、権限画面などから戻ったときにも読み直す。 */
@Composable
fun GalaxyShutterApp() {
    val context = LocalContext.current
    val viewModel: ShutterViewModel = viewModel(factory = ShutterViewModel.Factory(context))
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val materialYouEnabled = rememberMaterialYouEnabled()

    LifecycleStartEffect(viewModel) {
        viewModel.startObserving()
        onStopOrDispose { viewModel.stopObserving() }
    }
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) { viewModel.checkStatusAndLoad() }

    GalaxyShutterMuteTheme(dynamicColor = materialYouEnabled == true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            when (uiState.permissionState) {
                PermissionState.Granted, PermissionState.Checking -> ShutterScreen(
                    uiState = uiState,
                    materialYouEnabled = materialYouEnabled,
                    onSetEnabled = viewModel::setShutterSoundEnabled,
                    onRetry = viewModel::checkStatusAndLoad,
                )
                else -> PermissionScreen(
                    permissionState = uiState.permissionState,
                    materialYouEnabled = materialYouEnabled,
                    onRetry = viewModel::checkStatusAndLoad,
                    onAuthorize = viewModel::requestAccess,
                )
            }
        }
    }
}
