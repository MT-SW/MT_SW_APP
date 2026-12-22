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
package org.meshtastic.web.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.web_ble_pick_body
import org.meshtastic.core.resources.web_ble_pick_button
import org.meshtastic.core.resources.web_ble_pick_title
import org.meshtastic.core.ui.component.AlertDialog
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.sdk.firmwareupdate.link.kable.WebFirmwareDevices

/** Shown while an update waits for the user to choose the radio in the browser's Bluetooth chooser. */
@Composable
internal fun FirmwareDevicePickDialog() {
    val pick by WebFirmwareDevices.pending.collectAsState()
    pick?.let { request ->
        AlertDialog(
            onDismissRequest = request::dismiss,
            title = { Text(stringResource(Res.string.web_ble_pick_title)) },
            text = { Text(stringResource(Res.string.web_ble_pick_body)) },
            confirmButton = {
                Button(onClick = request::confirm) { Text(stringResource(Res.string.web_ble_pick_button)) }
            },
            dismissButton = { OutlinedButton(onClick = request::dismiss) { Text(stringResource(Res.string.cancel)) } },
        )
    }
}
