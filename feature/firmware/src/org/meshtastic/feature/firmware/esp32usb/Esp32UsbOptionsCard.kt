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

package org.meshtastic.feature.firmware.esp32usb

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import co.touchlab.kermit.Logger
import dev.zacsweers.metrox.viewmodel.metroViewModel
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.firmware_dfu_section_transfer
import org.meshtastic.core.resources.firmware_esp_usb_add_file
import org.meshtastic.core.resources.firmware_esp_usb_address
import org.meshtastic.core.resources.firmware_esp_usb_address_hint
import org.meshtastic.core.resources.firmware_esp_usb_advanced
import org.meshtastic.core.resources.firmware_esp_usb_advanced_active
import org.meshtastic.core.resources.firmware_esp_usb_app_only
import org.meshtastic.core.resources.firmware_esp_usb_app_only_hint
import org.meshtastic.core.resources.firmware_esp_usb_compress
import org.meshtastic.core.resources.firmware_esp_usb_compress_hint
import org.meshtastic.core.resources.firmware_esp_usb_erase
import org.meshtastic.core.resources.firmware_esp_usb_erase_hint
import org.meshtastic.core.resources.firmware_esp_usb_fast
import org.meshtastic.core.resources.firmware_esp_usb_fast_hint
import org.meshtastic.core.resources.firmware_esp_usb_files_hint
import org.meshtastic.core.resources.firmware_esp_usb_info
import org.meshtastic.core.resources.firmware_esp_usb_merged
import org.meshtastic.core.resources.firmware_esp_usb_merged_warning
import org.meshtastic.core.resources.firmware_esp_usb_preset_app
import org.meshtastic.core.resources.firmware_esp_usb_preset_boot_new
import org.meshtastic.core.resources.firmware_esp_usb_preset_boot_old
import org.meshtastic.core.resources.firmware_esp_usb_preset_ota
import org.meshtastic.core.resources.firmware_esp_usb_preset_partitions
import org.meshtastic.core.resources.firmware_esp_usb_remove_file
import org.meshtastic.core.resources.firmware_esp_usb_title
import org.meshtastic.core.resources.firmware_esp_usb_wipe
import org.meshtastic.core.resources.firmware_esp_usb_wipe_confirm
import org.meshtastic.core.ui.component.ButtonRow
import org.meshtastic.core.ui.component.ExpandMotion
import org.meshtastic.core.ui.component.GlassChoiceChip
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.InfoWindow
import org.meshtastic.core.ui.component.InputFieldShape
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.SidedRow
import org.meshtastic.core.ui.component.StyledCard
import org.meshtastic.core.ui.component.SwitchPreference
import org.meshtastic.core.ui.component.TitledCard
import org.meshtastic.core.ui.component.popIn
import org.meshtastic.core.ui.icon.CheckCircle
import org.meshtastic.core.ui.icon.Delete
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Pressure
import org.meshtastic.core.ui.icon.Settings
import org.meshtastic.core.ui.icon.Warning
import org.meshtastic.core.ui.util.rememberOpenFileLauncher
import org.meshtastic.feature.firmware.BigChoice

private const val INFO_YELLOW = 0xFFF5C839
private const val BAUD_FAST = 460_800
private const val BAUD_FASTEST = 921_600

/** Usual places in the standard layouts; the bootloader's differs between chip families. */
private val ADDRESS_PRESETS =
    listOf(
        Res.string.firmware_esp_usb_preset_boot_old to "0x1000",
        Res.string.firmware_esp_usb_preset_boot_new to "0x0",
        Res.string.firmware_esp_usb_preset_partitions to "0x8000",
        Res.string.firmware_esp_usb_preset_ota to "0xE000",
        Res.string.firmware_esp_usb_preset_app to "0x10000",
    )

/** What to flash, as two big choices; everything for advanced users is behind the gear. */
@Composable
internal fun Esp32UsbOptionsCard(modifier: Modifier = Modifier) {
    val options by Esp32UsbOptions.current.collectAsStateWithLifecycle()
    var window by remember { mutableStateOf(false) }
    var confirmErase by remember { mutableStateOf(false) }
    val tools = metroViewModel<Esp32ToolsViewModel>()
    fun set(value: Esp32UsbOptions) {
        val advanced =
            value.address.isNotBlank() ||
                value.eraseAll ||
                value.baud > 0 ||
                !value.compress ||
                value.extras.isNotEmpty()
        Logger.i { "ESP32 USB options: merged=${value.allowMerged} advanced=$advanced" }
        Esp32UsbOptions.current.value = value.copy(advanced = advanced)
    }
    StyledCard(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            SidedRow(
                control = {
                    IconButton(
                        onClick = {
                            Logger.i { "ESP32 USB: advanced settings opened" }
                            window = true
                        },
                    ) {
                        Icon(
                            imageVector = MeshtasticIcons.Settings,
                            contentDescription = stringResource(Res.string.firmware_esp_usb_advanced),
                        )
                    }
                    InfoButton(
                        Res.string.firmware_esp_usb_title,
                        Res.string.firmware_esp_usb_info,
                        tint = Color(INFO_YELLOW),
                    )
                },
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    stringResource(Res.string.firmware_esp_usb_title),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f),
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                val half = Modifier.weight(1f)
                BigChoice(
                    MeshtasticIcons.CheckCircle,
                    Res.string.firmware_esp_usb_app_only,
                    !options.allowMerged,
                    half,
                ) {
                    set(options.copy(allowMerged = false))
                }
                BigChoice(MeshtasticIcons.Warning, Res.string.firmware_esp_usb_merged, options.allowMerged, half) {
                    set(options.copy(allowMerged = true))
                }
            }
            Column(modifier = Modifier.popIn(options.allowMerged), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                if (!options.allowMerged) {
                    Hint(Res.string.firmware_esp_usb_app_only_hint)
                } else {
                    Text(
                        stringResource(Res.string.firmware_esp_usb_merged_warning),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error,
                    )
                }
            }
            ExpandMotion(visible = options.advanced) {
                if (options.advanced) {
                    Text(
                        stringResource(Res.string.firmware_esp_usb_advanced_active),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
    if (window) {
        InfoWindow(title = stringResource(Res.string.firmware_esp_usb_advanced), onDismiss = { window = false }) {
            AdvancedSettings(options, ::set)
            ButtonRow {
                OutlinedButton(onClick = { confirmErase = true }) {
                    Text(stringResource(Res.string.firmware_esp_usb_wipe))
                }
            }
        }
    }
    if (confirmErase) {
        EraseConfirmation(
            onConfirm = {
                confirmErase = false
                window = false
                tools.eraseFlash()
            },
            onDismiss = { confirmErase = false },
        )
    }
}

@Composable
private fun EraseConfirmation(onConfirm: () -> Unit, onDismiss: () -> Unit) {
    MeshtasticDialog(
        titleRes = Res.string.firmware_esp_usb_wipe,
        messageRes = Res.string.firmware_esp_usb_wipe_confirm,
        confirmTextRes = Res.string.firmware_esp_usb_wipe,
        onConfirm = onConfirm,
        onDismiss = onDismiss,
    )
}

@Composable
private fun AdvancedSettings(options: Esp32UsbOptions, onChange: (Esp32UsbOptions) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        TitledCard(title = stringResource(Res.string.firmware_dfu_section_transfer)) {
            SwitchPreference(
                title = stringResource(Res.string.firmware_esp_usb_erase),
                summary = stringResource(Res.string.firmware_esp_usb_erase_hint),
                checked = options.eraseAll,
                enabled = true,
                onCheckedChange = { onChange(options.copy(eraseAll = it)) },
                icon = MeshtasticIcons.Delete,
            )
            Text(stringResource(Res.string.firmware_esp_usb_fast))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(0, BAUD_FAST, BAUD_FASTEST).forEach { baud ->
                    val selected = options.baud == baud
                    GlassChoiceChip(onClick = { onChange(options.copy(baud = baud)) }, selected = selected) {
                        Text(if (baud == 0) "115200" else baud.toString())
                    }
                }
            }
            Hint(Res.string.firmware_esp_usb_fast_hint)
            SwitchPreference(
                title = stringResource(Res.string.firmware_esp_usb_compress),
                summary = stringResource(Res.string.firmware_esp_usb_compress_hint),
                checked = options.compress,
                enabled = true,
                onCheckedChange = { onChange(options.copy(compress = it)) },
                icon = MeshtasticIcons.Pressure,
            )
        }
        Hint(Res.string.firmware_esp_usb_address_hint)
        OutlinedTextField(
            value = options.address,
            onValueChange = { onChange(options.copy(address = it)) },
            label = { Text(stringResource(Res.string.firmware_esp_usb_address)) },
            isError = options.address.isNotBlank() && parseFlashAddress(options.address) == null,
            singleLine = true,
            shape = InputFieldShape,
            modifier = Modifier.fillMaxWidth(),
        )
        Hint(Res.string.firmware_esp_usb_files_hint)
        ExtraFiles(options, onChange)
    }
}

@Composable
private fun ExtraFiles(options: Esp32UsbOptions, onChange: (Esp32UsbOptions) -> Unit) {
    val picker = rememberOpenFileLauncher { uri ->
        if (uri != null) {
            // Read the latest value: the options may have changed while the picker was open.
            val latest = Esp32UsbOptions.current.value
            val name = uri.pathSegments.lastOrNull().orEmpty()
            onChange(latest.copy(extras = latest.extras + Esp32ExtraFile(uri, name)))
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
            shape = InputFieldShape,
            modifier = Modifier.fillMaxWidth(),
        )
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            ADDRESS_PRESETS.forEach { (label, address) ->
                GlassChoiceChip(
                    onClick = {
                        val offset = address
                        Logger.i { "ESP32 USB options: preset offset $offset" }
                        replace(options.extras.mapIndexed { i, e -> if (i == index) e.copy(address = address) else e })
                    },
                    selected = extra.address == address,
                ) {
                    Text("${stringResource(label)} $address")
                }
            }
        }
        ButtonRow {
            OutlinedButton(onClick = { replace(options.extras.filterIndexed { i, _ -> i != index }) }) {
                Text(stringResource(Res.string.firmware_esp_usb_remove_file))
            }
        }
    }
    ButtonRow {
        OutlinedButton(onClick = { picker("*/*") }) { Text(stringResource(Res.string.firmware_esp_usb_add_file)) }
    }
}

@Composable
private fun Hint(text: StringResource) {
    Text(
        stringResource(text),
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}
