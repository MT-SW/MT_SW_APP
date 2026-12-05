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
package org.meshtastic.feature.firmware.esp32usb

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import org.meshtastic.core.resources.firmware_esp_tools_backup
import org.meshtastic.core.resources.firmware_esp_tools_close
import org.meshtastic.core.resources.firmware_esp_tools_flash_size
import org.meshtastic.core.resources.firmware_esp_tools_info
import org.meshtastic.core.resources.firmware_esp_tools_info_text
import org.meshtastic.core.resources.firmware_esp_tools_monitor
import org.meshtastic.core.resources.firmware_esp_tools_summary
import org.meshtastic.core.resources.firmware_esp_tools_title
import org.meshtastic.core.resources.firmware_esp_usb_failed
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.ScrollbarLazyColumn
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Save
import org.meshtastic.core.ui.util.rememberSaveFileLauncher

private const val INFO_YELLOW = 0xFFFFC107

@Composable
internal fun Esp32ToolsCard(modifier: Modifier = Modifier) {
    val viewModel = metroViewModel<Esp32ToolsViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()
    val lastFlash by esp32LastFlash.collectAsStateWithLifecycle()
    val autoBackup by viewModel.autoBackup.collectAsStateWithLifecycle()
    val save = rememberSaveFileLauncher { viewModel.saveBackup(it) }
    LaunchedEffect(state.backup != null) {
        if (state.backup != null) save("kopia-esp32.bin", "application/octet-stream")
    }
    Card(modifier = modifier.fillMaxWidth()) {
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
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(MeshtasticIcons.Save, contentDescription = null)
                Text(stringResource(Res.string.firmware_esp_tools_auto_backup), modifier = Modifier.weight(1f))
                Switch(checked = autoBackup, onCheckedChange = viewModel::setAutoBackup)
            }
            TextButton(onClick = { viewModel.readInfo() }, enabled = !state.busy) {
                Text(stringResource(Res.string.firmware_esp_tools_info))
            }
            TextButton(onClick = { viewModel.readBackup() }, enabled = !state.busy) {
                Text(stringResource(Res.string.firmware_esp_tools_backup))
            }
            TextButton(onClick = { viewModel.startMonitor() }, enabled = !state.busy) {
                Text(stringResource(Res.string.firmware_esp_tools_monitor))
            }
            if (state.busy) {
                if (state.progress > 0f) {
                    LinearProgressIndicator(progress = { state.progress }, modifier = Modifier.fillMaxWidth())
                } else {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                }
            }
            if (state.failed) {
                Text(stringResource(Res.string.firmware_esp_usb_failed), color = MaterialTheme.colorScheme.error)
            }
            lastFlash?.let {
                Text(stringResource(Res.string.firmware_esp_tools_summary, it.files, it.kilobytes, it.seconds.toInt()))
            }
            state.chip?.let { Text(it) }
            state.flashMegabytes?.let { Text(stringResource(Res.string.firmware_esp_tools_flash_size, it.toInt())) }
            state.partitions.forEach {
                Text("${it.label}  0x${it.offset.toString(16)}  ${it.size / 1024} KB", fontFamily = FontFamily.Monospace)
            }
        }
    }
    state.monitor?.let { MonitorDialog(it, viewModel::stopMonitor) }
}

@Composable
private fun MonitorDialog(text: String, onClose: () -> Unit) {
    val lines = text.split('\n')
    val list = rememberLazyListState()
    LaunchedEffect(text) { list.scrollToItem(lines.lastIndex.coerceAtLeast(0)) }
    AlertDialog(
        onDismissRequest = onClose,
        title = { Text(stringResource(Res.string.firmware_esp_tools_monitor)) },
        text = {
            ScrollbarLazyColumn(state = list, modifier = Modifier.fillMaxWidth().heightIn(max = 400.dp)) {
                items(lines) { Text(it, fontFamily = FontFamily.Monospace) }
            }
        },
        confirmButton = { TextButton(onClick = onClose) { Text(stringResource(Res.string.firmware_esp_tools_close)) } },
    )
}
