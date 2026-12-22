package org.meshtastic.web.ui

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.web_ble_pick_body
import org.meshtastic.core.resources.web_ble_pick_button
import org.meshtastic.core.resources.web_ble_pick_title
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
                TextButton(onClick = request::confirm) { Text(stringResource(Res.string.web_ble_pick_button)) }
            },
            dismissButton = { TextButton(onClick = request::dismiss) { Text(stringResource(Res.string.cancel)) } },
        )
    }
}
