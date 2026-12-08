/*
 * Copyright (c) 2026 Meshtastic LLC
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
package org.meshtastic.feature.firmware

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.firmware_bootloader_manual
import org.meshtastic.core.resources.firmware_nrf_tools
import org.meshtastic.core.resources.firmware_nrf_tools_bootloader
import org.meshtastic.core.resources.firmware_nrf_tools_bootloader_and_install
import org.meshtastic.core.resources.firmware_nrf_tools_bootloader_only
import org.meshtastic.core.resources.firmware_nrf_tools_bootloader_warning
import org.meshtastic.core.resources.firmware_nrf_tools_done
import org.meshtastic.core.resources.firmware_nrf_tools_erase
import org.meshtastic.core.resources.firmware_nrf_tools_erase_and_install
import org.meshtastic.core.resources.firmware_nrf_tools_erase_only
import org.meshtastic.core.resources.firmware_nrf_tools_erase_warning
import org.meshtastic.core.resources.firmware_nrf_tools_failed
import org.meshtastic.core.resources.firmware_nrf_tools_firmware_drive
import org.meshtastic.core.resources.firmware_nrf_tools_info
import org.meshtastic.core.resources.firmware_nrf_tools_next
import org.meshtastic.core.resources.firmware_nrf_tools_pick_drive
import org.meshtastic.core.resources.firmware_nrf_tools_steps
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.icon.Delete
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.SystemUpdate

enum class NrfDriveToolState {
    Idle,
    Working,
    PickBootloaderDrive,
    PickEraseDrive,
    PickFirmwareDrive,
    Done,
    Failed,
}

/** A write is running, or the memory is erased and the firmware is still to be written. */
internal val NrfDriveToolState.isBusy: Boolean
    get() = this == NrfDriveToolState.Working || this == NrfDriveToolState.PickFirmwareDrive

private enum class NrfAsk {
    Bootloader,
    Erase,
    EraseOnly,
}

/** Extra options of an nRF52 update: the bootloader alone, or an erase, alone or followed by the firmware. */
@Composable
internal fun NrfDriveOptions(
    actions: FirmwareUpdateActions,
    ownFile: Boolean,
    showBootloader: Boolean,
    canErase: Boolean,
) {
    var manual by rememberSaveable { mutableStateOf(false) }
    if (manual) ManualBootloaderDialog(actions) { manual = false }
    var asking by rememberSaveable { mutableStateOf<NrfAsk?>(null) }
    asking?.let { ask ->
        val erase = ask != NrfAsk.Bootloader
        MeshtasticDialog(
            onDismiss = { asking = null },
            title =
            stringResource(
                if (erase) Res.string.firmware_nrf_tools_erase else Res.string.firmware_nrf_tools_bootloader,
            ),
            confirmText =
            stringResource(
                when (ask) {
                    NrfAsk.Erase -> Res.string.firmware_nrf_tools_erase_and_install
                    NrfAsk.Bootloader -> Res.string.firmware_nrf_tools_bootloader_and_install
                    NrfAsk.EraseOnly -> Res.string.firmware_nrf_tools_next
                },
            ),
            onConfirm = {
                asking = null
                if (ask == NrfAsk.EraseOnly) {
                    actions.onStartNrfTool(true)
                } else {
                    actions.onPrepareNrfFirmware(ownFile, ask == NrfAsk.Erase)
                }
            },
            dismissText = stringResource(Res.string.cancel),
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth().verticalScrollWithBar(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    if (erase) {
                        Text(
                            stringResource(Res.string.firmware_nrf_tools_erase_warning),
                            color = MaterialTheme.colorScheme.error,
                        )
                    }
                    Text(stringResource(Res.string.firmware_nrf_tools_steps))
                    if (ask == NrfAsk.Bootloader) {
                        Text(
                            stringResource(Res.string.firmware_nrf_tools_bootloader_warning),
                            color = MaterialTheme.colorScheme.error,
                        )
                        OutlinedButton(
                            onClick = {
                                asking = null
                                actions.onStartNrfTool(false)
                            },
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(stringResource(Res.string.firmware_nrf_tools_bootloader_only))
                        }
                        TextButton(
                            onClick = {
                                asking = null
                                actions.onLoadSavedBootloaders()
                                manual = true
                            },
                        ) {
                            Text(stringResource(Res.string.firmware_bootloader_manual))
                        }
                    }
                    if (ask == NrfAsk.Erase) {
                        OutlinedButton(onClick = { asking = NrfAsk.EraseOnly }, modifier = Modifier.fillMaxWidth()) {
                            Text(stringResource(Res.string.firmware_nrf_tools_erase_only))
                        }
                    }
                }
            },
        )
    }

    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        val tool = actions.nrfDriveTool
        val working = tool == NrfDriveToolState.Working
        if (showBootloader) {
            OutlinedButton(
                onClick = { asking = NrfAsk.Bootloader },
                enabled = !working,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Icon(MeshtasticIcons.SystemUpdate, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(Res.string.firmware_nrf_tools_bootloader))
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedButton(
                onClick = { asking = NrfAsk.Erase },
                enabled = !working && canErase,
                modifier = Modifier.weight(1f),
            ) {
                Icon(MeshtasticIcons.Delete, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(Res.string.firmware_nrf_tools_erase))
            }
            InfoButton(
                Res.string.firmware_nrf_tools,
                Res.string.firmware_nrf_tools_info,
                tint = Color(HINT_INFO_YELLOW),
            )
        }
        when (tool) {
            NrfDriveToolState.Idle -> Unit

            NrfDriveToolState.Working -> ProgressSpinner()

            NrfDriveToolState.PickBootloaderDrive,
            NrfDriveToolState.PickEraseDrive,
            NrfDriveToolState.PickFirmwareDrive,
            -> {
                val firmware = tool == NrfDriveToolState.PickFirmwareDrive
                Text(
                    stringResource(
                        if (firmware) {
                            Res.string.firmware_nrf_tools_firmware_drive
                        } else {
                            Res.string.firmware_nrf_tools_steps
                        },
                    ),
                )
                OutlinedButton(
                    onClick = {
                        val erase = tool == NrfDriveToolState.PickEraseDrive
                        if (firmware) actions.onWriteNrfFirmware() else actions.onRunNrfDriveTool(erase)
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(stringResource(Res.string.firmware_nrf_tools_pick_drive))
                }
                TextButton(onClick = actions.onCancelNrfTool) { Text(stringResource(Res.string.cancel)) }
            }

            NrfDriveToolState.Done -> Text(stringResource(Res.string.firmware_nrf_tools_done))

            NrfDriveToolState.Failed -> Text(stringResource(Res.string.firmware_nrf_tools_failed))
        }
    }
}
