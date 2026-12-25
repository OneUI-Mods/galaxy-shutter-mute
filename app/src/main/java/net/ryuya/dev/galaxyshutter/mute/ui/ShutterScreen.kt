package net.ryuya.dev.galaxyshutter.mute.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import net.ryuya.dev.galaxyshutter.mute.LicenseDocumentsButton
import net.ryuya.dev.galaxyshutter.mute.R
import net.ryuya.dev.galaxyshutter.mute.settings.ShutterSoundState
import net.ryuya.dev.galaxyshutter.mute.ui.theme.MaterialYouCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShutterScreen(
    uiState: ShutterUiState,
    materialYouEnabled: Boolean?,
    onSetEnabled: (Boolean) -> Unit,
    onRetry: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .wrapContentWidth(Alignment.CenterHorizontally)
                .widthIn(max = 640.dp)
                .fillMaxWidth()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            SoundStatus(uiState.soundState)
            when (uiState.soundState) {
                ShutterSoundState.On, ShutterSoundState.Off -> SoundSwitch(
                    checked = uiState.soundState == ShutterSoundState.On,
                    busy = uiState.isLoading,
                    onSetEnabled = onSetEnabled,
                )
                ShutterSoundState.Undefined, ShutterSoundState.Invalid -> {
                    // 現在値を推測して反転せず、利用者が明示的に選んだ値だけを書き込む。
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        OutlinedButton(
                            onClick = { onSetEnabled(true) },
                            enabled = !uiState.isLoading,
                            modifier = Modifier.weight(1f),
                        ) { Text(stringResource(R.string.shutter_sound_set_on)) }
                        OutlinedButton(
                            onClick = { onSetEnabled(false) },
                            enabled = !uiState.isLoading,
                            modifier = Modifier.weight(1f),
                        ) { Text(stringResource(R.string.shutter_sound_set_off)) }
                    }
                    if (uiState.isLoading) LinearProgressIndicator(Modifier.fillMaxWidth())
                }
                ShutterSoundState.ReadFailed -> {
                    Button(onClick = onRetry, enabled = !uiState.isLoading, modifier = Modifier.fillMaxWidth()) {
                        if (uiState.isLoading) {
                            CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
                        } else {
                            Text(stringResource(R.string.permission_retry))
                        }
                    }
                }
                null -> Unit
            }

            if (uiState.updateFailed) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer,
                        contentColor = MaterialTheme.colorScheme.onErrorContainer,
                    )
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Icon(painterResource(R.drawable.ic_error), null, Modifier.size(20.dp))
                        Text(
                            text = stringResource(R.string.shutter_sound_update_failed),
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                }
            }
            MaterialYouCard(materialYouEnabled)
            LicenseDocumentsButton(materialYouEnabled == true)
        }
    }
}

@Composable
private fun SoundStatus(state: ShutterSoundState?) {
    val title = when (state) {
        ShutterSoundState.On -> R.string.shutter_sound_on
        ShutterSoundState.Off -> R.string.shutter_sound_off
        ShutterSoundState.Undefined -> R.string.shutter_sound_undefined
        ShutterSoundState.Invalid -> R.string.shutter_sound_invalid
        ShutterSoundState.ReadFailed -> R.string.shutter_sound_unavailable
        null -> R.string.permission_checking_title
    }
    val hint = when (state) {
        ShutterSoundState.On -> R.string.shutter_sound_on_hint
        ShutterSoundState.Off -> R.string.shutter_sound_off_hint
        ShutterSoundState.Undefined, ShutterSoundState.Invalid -> R.string.shutter_sound_choose
        else -> null
    }
    val colors = MaterialTheme.colorScheme
    val soundOn = state == ShutterSoundState.On
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (soundOn) colors.primaryContainer else colors.surfaceContainerHigh,
            contentColor = if (soundOn) colors.onPrimaryContainer else colors.onSurface,
        ),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            if (state == null) {
                CircularProgressIndicator(modifier = Modifier.size(32.dp), strokeWidth = 3.dp)
            } else {
                val icon = when (state) {
                    ShutterSoundState.On -> R.drawable.ic_volume_up
                    ShutterSoundState.Off -> R.drawable.ic_volume_off
                    else -> R.drawable.ic_error
                }
                Icon(painterResource(icon), null, Modifier.size(32.dp))
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(stringResource(title), style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                if (hint != null) Text(stringResource(hint), style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
private fun SoundSwitch(checked: Boolean, busy: Boolean, onSetEnabled: (Boolean) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().heightIn(min = 72.dp).padding(horizontal = 20.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.shutter_sound_label),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                )
                Text(
                    text = stringResource(R.string.shutter_sound_description),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            if (busy) CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
            Switch(
                checked = checked,
                enabled = !busy,
                onCheckedChange = onSetEnabled,
                thumbContent = if (checked) {
                    { Icon(painterResource(R.drawable.ic_volume_up), null, Modifier.size(SwitchDefaults.IconSize)) }
                } else null,
            )
        }
    }
}
