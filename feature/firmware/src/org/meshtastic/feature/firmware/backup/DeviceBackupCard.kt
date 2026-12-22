/*
 * Copyright (c) 2026 MT_SW
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
@file:Suppress("LongMethod", "ViewModelInjection")

package org.meshtastic.feature.firmware.backup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.zacsweers.metrox.viewmodel.metroViewModel
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.util.DateFormatter
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.device_backup_auto
import org.meshtastic.core.resources.device_backup_confirm
import org.meshtastic.core.resources.device_backup_info
import org.meshtastic.core.resources.device_backup_last
import org.meshtastic.core.resources.device_backup_none
import org.meshtastic.core.resources.device_backup_restore
import org.meshtastic.core.resources.device_backup_restore_auto
import org.meshtastic.core.resources.device_backup_save
import org.meshtastic.core.resources.device_backup_title
import org.meshtastic.core.ui.component.AlertDialog
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.Card
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.StyledCard
import org.meshtastic.core.ui.component.SwitchPreference
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.icon.History
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Refresh

private const val BACKUP_INFO_YELLOW = 0xFFF5C839

@Composable
internal fun DeviceBackupCard(modifier: Modifier = Modifier) {
    val viewModel = metroViewModel<DeviceBackupViewModel>()
    val autoBackup by viewModel.autoBackup.collectAsStateWithLifecycle()
    val autoRestore by viewModel.autoRestore.collectAsStateWithLifecycle()
    val latest by viewModel.latest.collectAsStateWithLifecycle()
    var confirm by remember { mutableStateOf(false) }
    StyledCard(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(
                    stringResource(Res.string.device_backup_title),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f),
                )
                InfoButton(
                    Res.string.device_backup_title,
                    Res.string.device_backup_info,
                    tint = Color(BACKUP_INFO_YELLOW),
                )
            }
            SwitchPreference(
                title = stringResource(Res.string.device_backup_auto),
                checked = autoBackup,
                enabled = true,
                onCheckedChange = viewModel::setAutoBackup,
                icon = MeshtasticIcons.History,
            )
            SwitchPreference(
                title = stringResource(Res.string.device_backup_restore_auto),
                checked = autoRestore,
                enabled = autoBackup,
                onCheckedChange = viewModel::setAutoRestore,
                icon = MeshtasticIcons.Refresh,
            )
            val saved = latest
            Text(
                text =
                if (saved == null) {
                    stringResource(Res.string.device_backup_none)
                } else {
                    stringResource(Res.string.device_backup_last, DateFormatter.formatDateTime(saved.timeMillis))
                },
                style = MaterialTheme.typography.bodyMedium,
            )
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = viewModel::saveNow, modifier = Modifier.weight(1f)) {
                    Text(stringResource(Res.string.device_backup_save), textAlign = TextAlign.Center)
                }
                Button(onClick = { confirm = true }, modifier = Modifier.weight(1f), enabled = saved != null) {
                    Text(stringResource(Res.string.device_backup_restore), textAlign = TextAlign.Center)
                }
            }
        }
    }
    if (confirm) {
        AlertDialog(
            onDismissRequest = { confirm = false },
            title = { Text(stringResource(Res.string.device_backup_restore)) },
            text = { Text(stringResource(Res.string.device_backup_confirm)) },
            confirmButton = {
                Button(
                    onClick = {
                        confirm = false
                        viewModel.restoreLatest()
                    },
                ) {
                    Text(stringResource(Res.string.device_backup_restore))
                }
            },
            dismissButton = { TextButton(onClick = { confirm = false }) { Text(stringResource(Res.string.cancel)) } },
        )
    }
}
