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
@file:Suppress("LongMethod", "MagicNumber", "UnnecessaryLaunchedEffect", "ViewModelInjection")

package org.meshtastic.feature.firmware.esp32usb

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.zacsweers.metrox.viewmodel.metroViewModel
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.firmware_esp_tools_auto_backup
import org.meshtastic.core.resources.firmware_esp_tools_auto_backup_hint
import org.meshtastic.core.resources.firmware_esp_tools_backup
import org.meshtastic.core.resources.firmware_esp_tools_buttons_hint
import org.meshtastic.core.resources.firmware_esp_tools_flash_size
import org.meshtastic.core.resources.firmware_esp_tools_info
import org.meshtastic.core.resources.firmware_esp_tools_info_text
import org.meshtastic.core.resources.firmware_esp_tools_monitor
import org.meshtastic.core.resources.firmware_esp_tools_summary
import org.meshtastic.core.resources.firmware_esp_tools_title
import org.meshtastic.core.resources.firmware_esp_usb_failed
import org.meshtastic.core.resources.firmware_esp_usb_wiped
import org.meshtastic.core.ui.component.ExpandMotion
import org.meshtastic.core.ui.component.IndeterminateProgressLine
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.InfoWindow
import org.meshtastic.core.ui.component.ProgressLine
import org.meshtastic.core.ui.component.StyledCard
import org.meshtastic.core.ui.component.SwitchPreference
import org.meshtastic.core.ui.icon.DataArray
import org.meshtastic.core.ui.icon.History
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Save
import org.meshtastic.core.ui.icon.Search
import org.meshtastic.core.ui.util.rememberSaveFileLauncher
import org.meshtastic.feature.firmware.BigChoice

private const val INFO_YELLOW = 0xFFF5C839

@Composable
internal fun Esp32ToolsCard(modifier: Modifier = Modifier, standalonePortKey: String? = null) {
    val viewModel = metroViewModel<Esp32ToolsViewModel>()
    LaunchedEffect(standalonePortKey) { viewModel.useStandalonePort(standalonePortKey) }
    val state by viewModel.state.collectAsStateWithLifecycle()
    val lastFlash by esp32LastFlash.collectAsStateWithLifecycle()
    val autoBackup by viewModel.autoBackup.collectAsStateWithLifecycle()
    val save = rememberSaveFileLauncher { viewModel.saveBackup(it) }
    LaunchedEffect(state.backup != null) {
        if (state.backup != null) save("kopia-esp32.bin", "application/octet-stream")
    }
    StyledCard(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    stringResource(Res.string.firmware_esp_tools_title),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f),
                )
                InfoButton(
                    Res.string.firmware_esp_tools_title,
                    Res.string.firmware_esp_tools_info_text,
                    tint = Color(INFO_YELLOW),
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                val third = Modifier.weight(1f)
                BigChoice(MeshtasticIcons.Search, Res.string.firmware_esp_tools_info, false, third) {
                    viewModel.readInfo()
                }
                BigChoice(MeshtasticIcons.Save, Res.string.firmware_esp_tools_backup, false, third) {
                    viewModel.readBackup()
                }
                BigChoice(MeshtasticIcons.DataArray, Res.string.firmware_esp_tools_monitor, false, third) {
                    viewModel.startMonitor()
                }
            }
            Text(
                stringResource(Res.string.firmware_esp_tools_buttons_hint),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            SwitchPreference(
                title = stringResource(Res.string.firmware_esp_tools_auto_backup),
                summary = stringResource(Res.string.firmware_esp_tools_auto_backup_hint),
                checked = autoBackup,
                enabled = true,
                onCheckedChange = viewModel::setAutoBackup,
                icon = MeshtasticIcons.History,
            )
            ExpandMotion(visible = state.busy) {
                if (state.progress > 0f) {
                    ProgressLine(progress = state.progress, modifier = Modifier.fillMaxWidth())
                } else {
                    IndeterminateProgressLine(modifier = Modifier.fillMaxWidth())
                }
            }
            ExpandMotion(visible = state.failed) {
                Text(stringResource(Res.string.firmware_esp_usb_failed), color = MaterialTheme.colorScheme.error)
            }
            if (state.erased) {
                Text(stringResource(Res.string.firmware_esp_usb_wiped))
            }
            ExpandMotion(value = lastFlash) { flash ->
                Text(
                    stringResource(
                        Res.string.firmware_esp_tools_summary,
                        flash.files,
                        flash.kilobytes,
                        flash.seconds.toInt(),
                    ),
                )
            }
            state.chip?.let { Text(it) }
            state.flashMegabytes?.let { Text(stringResource(Res.string.firmware_esp_tools_flash_size, it.toInt())) }
            state.partitions.forEach {
                Text(
                    "${it.label}  0x${it.offset.toString(16)}  ${it.size / 1024} KB",
                    fontFamily = FontFamily.Monospace,
                )
            }
        }
    }
    state.monitor?.let { MonitorDialog(it, viewModel::stopMonitor) }
}

@Composable
private fun MonitorDialog(text: String, onClose: () -> Unit) {
    InfoWindow(title = stringResource(Res.string.firmware_esp_tools_monitor), onDismiss = onClose) {
        Text(text, style = MaterialTheme.typography.bodySmall, fontFamily = FontFamily.Monospace)
    }
}
