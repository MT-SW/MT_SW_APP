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

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.zacsweers.metrox.viewmodel.metroViewModel
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.bridge_pairing_accept
import org.meshtastic.core.resources.bridge_pairing_code
import org.meshtastic.core.resources.bridge_pairing_no_code
import org.meshtastic.core.resources.bridge_pairing_title
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.ui.component.MeshtasticDialog

/** Asks to confirm a pairing with the shared device where the system shows no window of its own (Linux). */
@Composable
fun BridgePairingDialog(viewModel: RadioBridgeViewModel = metroViewModel()) {
    val request by viewModel.bluetoothPairing.collectAsStateWithLifecycle()
    val pending = request ?: return
    val code = pending.code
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
