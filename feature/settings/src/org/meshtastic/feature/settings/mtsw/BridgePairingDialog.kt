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
package org.meshtastic.feature.settings.mtsw

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.zacsweers.metrox.viewmodel.metroViewModel
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.bridge_pairing_accept
import org.meshtastic.core.resources.bridge_pairing_code
import org.meshtastic.core.resources.bridge_pairing_no_code
import org.meshtastic.core.resources.bridge_pairing_pin
import org.meshtastic.core.resources.bridge_pairing_title
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.ui.component.InputFieldShape
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.elementLook
import org.meshtastic.core.ui.component.inputFieldColors

/** Asks to confirm a pairing with the shared device where the system shows no window of its own (Linux). */
@Composable
fun BridgePairingDialog(viewModel: RadioBridgeViewModel = metroViewModel()) {
    val request by viewModel.bluetoothPairing.collectAsStateWithLifecycle()
    val pending = request ?: return
    val code = pending.code
    if (code == ASK_FOR_PIN) {
        PinDialog { pin -> viewModel.answerBluetoothPairing(pending.id, pin != null, pin) }
        return
    }
    MeshtasticDialog(
        title = stringResource(Res.string.bridge_pairing_title),
        message =
        if (code != null) {
            stringResource(Res.string.bridge_pairing_code, code)
        } else {
            stringResource(Res.string.bridge_pairing_no_code)
        },
        confirmText = stringResource(Res.string.bridge_pairing_accept),
        onConfirm = { viewModel.answerBluetoothPairing(pending.id, true) },
        dismissText = stringResource(Res.string.cancel),
        onDismiss = { viewModel.answerBluetoothPairing(pending.id, false) },
        dismissable = false,
    )
}

/** Asks for the PIN of the radio the computer is pairing with; [onAnswer] gets null when the user gives up. */
@Composable
private fun PinDialog(onAnswer: (String?) -> Unit) {
    var pin by remember { mutableStateOf("") }
    MeshtasticDialog(
        title = stringResource(Res.string.bridge_pairing_title),
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(stringResource(Res.string.bridge_pairing_pin))
                TextField(
                    value = pin,
                    onValueChange = { typed -> pin = typed.filter(Char::isDigit).take(PIN_DIGITS) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                    shape = InputFieldShape,
                    colors = inputFieldColors(),
                    modifier = Modifier.fillMaxWidth().elementLook(UiOptions.GROUP_INPUT, InputFieldShape),
                )
            }
        },
        confirmText = stringResource(Res.string.bridge_pairing_accept),
        onConfirm = { if (pin.isNotEmpty()) onAnswer(pin) },
        dismissText = stringResource(Res.string.cancel),
        onDismiss = { onAnswer(null) },
        dismissable = false,
    )
}

/** The code the helper sends when the system wants the PIN typed rather than a code confirmed. */
private const val ASK_FOR_PIN = "?"
private const val PIN_DIGITS = 6

