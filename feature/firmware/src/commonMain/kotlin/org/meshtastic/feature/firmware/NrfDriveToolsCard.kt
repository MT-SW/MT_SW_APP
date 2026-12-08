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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import org.meshtastic.core.resources.firmware_nrf_tools
import org.meshtastic.core.resources.firmware_nrf_tools_bootloader
import org.meshtastic.core.resources.firmware_nrf_tools_done
import org.meshtastic.core.resources.firmware_nrf_tools_erase
import org.meshtastic.core.resources.firmware_nrf_tools_erase_warning
import org.meshtastic.core.resources.firmware_nrf_tools_failed
import org.meshtastic.core.resources.firmware_nrf_tools_info
import org.meshtastic.core.resources.firmware_nrf_tools_pick_drive
import org.meshtastic.core.resources.firmware_nrf_tools_steps
import org.meshtastic.core.ui.component.Card
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.icon.Delete
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Usb

enum class NrfDriveToolState {
    Idle,
    Working,
    Done,
    Failed,
}

/** Bootloader alone, or memory erase alone, for an nRF52 on a cable, connected to the app or not. */
@Composable
internal fun NrfDriveToolsCard(actions: FirmwareUpdateActions) {
    // null: closed; true: erase; false: bootloader.
    var asking by rememberSaveable { mutableStateOf<Boolean?>(null) }
    asking?.let { erase ->
        MeshtasticDialog(
            onDismiss = { asking = null },
            title =
            stringResource(
                if (erase) Res.string.firmware_nrf_tools_erase else Res.string.firmware_nrf_tools_bootloader,
            ),
            confirmText = stringResource(Res.string.firmware_nrf_tools_pick_drive),
            onConfirm = {
                asking = null
                actions.onRunNrfDriveTool(erase)
            },
            dismissText = stringResource(Res.string.cancel),
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth().verticalScrollWithBar(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(stringResource(Res.string.firmware_nrf_tools_steps))
                    if (erase) {
                        Text(
                            stringResource(Res.string.firmware_nrf_tools_erase_warning),
                            color = MaterialTheme.colorScheme.error,
                        )
                    }
                }
            },
        )
    }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    stringResource(Res.string.firmware_nrf_tools),
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.weight(1f),
                )
                InfoButton(
                    Res.string.firmware_nrf_tools,
                    Res.string.firmware_nrf_tools_info,
                    tint = Color(HINT_INFO_YELLOW),
                )
            }
            val working = actions.nrfDriveTool == NrfDriveToolState.Working
            OutlinedButton(onClick = { asking = false }, enabled = !working, modifier = Modifier.fillMaxWidth()) {
                Icon(MeshtasticIcons.Usb, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(Res.string.firmware_nrf_tools_bootloader))
            }
            OutlinedButton(onClick = { asking = true }, enabled = !working, modifier = Modifier.fillMaxWidth()) {
                Icon(MeshtasticIcons.Delete, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(Res.string.firmware_nrf_tools_erase))
            }
            when (actions.nrfDriveTool) {
                NrfDriveToolState.Idle -> Unit
                NrfDriveToolState.Working -> ProgressSpinner()
                NrfDriveToolState.Done -> Text(stringResource(Res.string.firmware_nrf_tools_done))
                NrfDriveToolState.Failed -> Text(stringResource(Res.string.firmware_nrf_tools_failed))
            }
        }
    }
}
