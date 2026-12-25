package net.ryuya.dev.galaxyshutter.mute.ui

import android.content.ActivityNotFoundException
import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import net.ryuya.dev.galaxyshutter.mute.LicenseDocumentsButton
import net.ryuya.dev.galaxyshutter.mute.R
import net.ryuya.dev.galaxyshutter.mute.ui.theme.MaterialYouCard
import rikka.shizuku.ShizukuProvider

@Composable
fun PermissionScreen(
    permissionState: PermissionState,
    materialYouEnabled: Boolean?,
    onRetry: () -> Unit,
    onAuthorize: () -> Unit,
) {
    val context = LocalContext.current
    val permanentlyDenied = permissionState == PermissionState.PermanentlyDenied
    var launchFailed by remember(permissionState) { mutableStateOf(false) }
    val unavailable = permissionState == PermissionState.ShizukuUnavailable
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .wrapContentWidth(Alignment.CenterHorizontally)
            .widthIn(max = 640.dp)
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(start = 24.dp, top = 32.dp, end = 24.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.semantics { heading() },
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        ) {
            Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                val tone = if (unavailable) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Warning,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                        tint = tone,
                    )
                    Text(
                        text = stringResource(
                            when {
                                unavailable -> R.string.shizuku_stopped
                                permanentlyDenied -> R.string.permission_denied_title
                                else -> R.string.permission_required_title
                            }
                        ),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = tone,
                        modifier = Modifier.semantics { heading() },
                    )
                }
                Text(
                    text = stringResource(
                        when {
                            unavailable -> R.string.shizuku_start
                            permanentlyDenied -> R.string.permission_denied_message
                            else -> R.string.permission_required_message
                        }
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        Button(
            onClick = {
                when {
                    unavailable -> onRetry()
                    permanentlyDenied -> launchFailed = !openShizuku(context)
                    else -> onAuthorize()
                }
            },
            modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp),
        ) {
            Text(
                text = stringResource(
                    when {
                        unavailable -> R.string.permission_retry
                        permanentlyDenied -> R.string.shizuku_open
                        else -> R.string.shizuku_authorize
                    }
                ),
                style = MaterialTheme.typography.labelLarge,
            )
        }
        if (permanentlyDenied) {
            if (launchFailed) {
                Text(stringResource(R.string.shizuku_open_failed), color = MaterialTheme.colorScheme.error)
            }
            TextButton(onClick = onRetry, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.permission_retry))
            }
        }
        MaterialYouCard(materialYouEnabled)
        LicenseDocumentsButton(materialYouEnabled == true)
    }
}

private fun openShizuku(context: Context): Boolean {
    return try {
        val intent = context.packageManager.getLaunchIntentForPackage(ShizukuProvider.MANAGER_APPLICATION_ID)
            ?: return false
        context.startActivity(intent)
        true
    } catch (_: ActivityNotFoundException) {
        false
    } catch (_: SecurityException) {
        false
    }
}
