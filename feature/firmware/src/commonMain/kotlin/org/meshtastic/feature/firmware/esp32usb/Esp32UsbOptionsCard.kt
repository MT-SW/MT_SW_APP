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
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import co.touchlab.kermit.Logger
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.firmware_esp_usb_add_file
import org.meshtastic.core.resources.firmware_esp_usb_address
import org.meshtastic.core.resources.firmware_esp_usb_advanced
import org.meshtastic.core.resources.firmware_esp_usb_erase
import org.meshtastic.core.resources.firmware_esp_usb_fast
import org.meshtastic.core.resources.firmware_esp_usb_info
import org.meshtastic.core.resources.firmware_esp_usb_merged
import org.meshtastic.core.resources.firmware_esp_usb_merged_warning
import org.meshtastic.core.resources.firmware_esp_usb_remove_file
import org.meshtastic.core.resources.firmware_esp_usb_title
import org.meshtastic.core.ui.component.Card
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.Switch
import org.meshtastic.core.ui.icon.Delete
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Settings
import org.meshtastic.core.ui.icon.Speed
import org.meshtastic.core.ui.icon.Warning
import org.meshtastic.core.ui.util.rememberOpenFileLauncher

private const val INFO_YELLOW = 0xFFFFC107

@Composable
private fun OptionRow(icon: ImageVector, label: StringResource, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Icon(icon, contentDescription = null)
        Text(stringResource(label), modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onChange)
    }
}

@Composable
private fun ExtraFiles(options: Esp32UsbOptions, onChange: (Esp32UsbOptions) -> Unit) {
    val picker = rememberOpenFileLauncher { uri ->
        if (uri != null) {
            // Read the latest value: the options may have changed while the picker was open.
            val latest = Esp32UsbOptions.current.value
            val name = uri.pathSegments.lastOrNull().orEmpty()
            onChange(latest.copy(advanced = true, extras = latest.extras + Esp32ExtraFile(uri, name)))
        }
    }
    options.extras.forEachIndexed { index, extra ->
        fun replace(list: List<Esp32ExtraFile>) = onChange(options.copy(extras = list))
        OutlinedTextField(
            value = extra.address,
            onValueChange = { text ->
                replace(options.extras.mapIndexed { i, item -> if (i == index) item.copy(address = text) else item })
            },
            label = { Text(extra.name) },
            placeholder = { Text(stringResource(Res.string.firmware_esp_usb_address)) },
            isError = parseFlashAddress(extra.address) == null,
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
        TextButton(onClick = { replace(options.extras.filterIndexed { i, _ -> i != index }) }) {
            Text(stringResource(Res.string.firmware_esp_usb_remove_file))
        }
    }
    TextButton(onClick = { picker("*/*") }) { Text(stringResource(Res.string.firmware_esp_usb_add_file)) }
}

@Composable
internal fun Esp32UsbOptionsCard(modifier: Modifier = Modifier) {
    val options by Esp32UsbOptions.current.collectAsStateWithLifecycle()
    fun set(value: Esp32UsbOptions) {
        Logger.i { "ESP32 USB options: merged=${value.allowMerged} advanced=${value.advanced}" }
        Esp32UsbOptions.current.value = value
    }
    Card(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    stringResource(Res.string.firmware_esp_usb_title),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f),
                )
                InfoButton(
                    Res.string.firmware_esp_usb_title,
                    Res.string.firmware_esp_usb_info,
                    tint = Color(INFO_YELLOW),
                )
            }
            OptionRow(MeshtasticIcons.Warning, Res.string.firmware_esp_usb_merged, options.allowMerged) {
                set(options.copy(allowMerged = it))
            }
            if (options.allowMerged) {
                Text(
                    stringResource(Res.string.firmware_esp_usb_merged_warning),
                    color = MaterialTheme.colorScheme.error,
                )
            }
            OptionRow(MeshtasticIcons.Settings, Res.string.firmware_esp_usb_advanced, options.advanced) {
                set(options.copy(advanced = it))
            }
            if (options.advanced) {
                OutlinedTextField(
                    value = options.address,
                    onValueChange = { set(options.copy(address = it)) },
                    label = { Text(stringResource(Res.string.firmware_esp_usb_address)) },
                    isError = options.address.isNotBlank() && parseFlashAddress(options.address) == null,
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OptionRow(MeshtasticIcons.Delete, Res.string.firmware_esp_usb_erase, options.eraseAll) {
                    set(options.copy(eraseAll = it))
                }
                OptionRow(MeshtasticIcons.Speed, Res.string.firmware_esp_usb_fast, options.fastBaud) {
                    set(options.copy(fastBaud = it))
                }
                ExtraFiles(options, ::set)
            }
        }
    }
}
