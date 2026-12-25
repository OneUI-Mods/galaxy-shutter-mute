package net.ryuya.dev.galaxyshutter.mute.ui.theme

import android.content.Context
import android.content.SharedPreferences
import android.os.Build
import android.os.UserManager
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.core.content.edit
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import net.ryuya.dev.galaxyshutter.mute.R

private fun uiPreferences(context: Context) =
    context.getSharedPreferences("app_ui", Context.MODE_PRIVATE)

/** 未対応端末と初回ロック解除前には設定を開かず、スイッチを無効にする。 */
@Composable
internal fun rememberMaterialYouEnabled(): Boolean? {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return null
    val context = LocalContext.current
    val userManager = remember(context) { context.getSystemService(UserManager::class.java) }
    var unlocked by remember(userManager) { mutableStateOf(userManager?.isUserUnlocked == true) }
    if (!unlocked) {
        LifecycleEventEffect(Lifecycle.Event.ON_RESUME) { unlocked = userManager?.isUserUnlocked == true }
        return null
    }

    val preferences = remember(context) { uiPreferences(context) }
    var enabled by remember(preferences) { mutableStateOf(preferences.getBoolean("dynamic", true)) }
    DisposableEffect(preferences) {
        val listener = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
            if (key == "dynamic" || key == null) enabled = preferences.getBoolean("dynamic", true)
        }
        preferences.registerOnSharedPreferenceChangeListener(listener)
        onDispose { preferences.unregisterOnSharedPreferenceChangeListener(listener) }
    }
    return enabled
}

@Composable
internal fun MaterialYouCard(enabled: Boolean?) {
    val context = LocalContext.current
    val supported = enabled != null
    val checked = enabled == true
    Surface(shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surfaceContainerLow) {
        Row(
            modifier = Modifier.fillMaxWidth()
                .toggleable(checked, enabled = supported, role = Role.Switch) {
                    uiPreferences(context).edit { putBoolean("dynamic", it) }
                }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(stringResource(R.string.material_you), style = MaterialTheme.typography.titleMedium)
                Text(
                    stringResource(if (supported) R.string.material_you_description else R.string.material_you_unavailable),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Switch(checked = checked, enabled = supported, onCheckedChange = null)
        }
    }
}
