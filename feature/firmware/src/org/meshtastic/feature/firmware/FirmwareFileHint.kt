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
@file:Suppress("MultipleEmitters", "UnnecessaryLaunchedEffect")

package org.meshtastic.feature.firmware

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import co.touchlab.kermit.Logger
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.firmware_file_hint_ble
import org.meshtastic.core.resources.firmware_file_hint_info
import org.meshtastic.core.resources.firmware_file_hint_title
import org.meshtastic.core.resources.firmware_file_hint_usb
import org.meshtastic.core.ui.component.InfoButton

internal const val HINT_INFO_YELLOW = 0xFFF5C839

/** Says which file to pick for an nRF52 update from a local file, depending on the connection. */
@Composable
internal fun FirmwareFileHint(overBluetooth: Boolean) {
    LaunchedEffect(overBluetooth) { Logger.i { "Firmware file hint shown: bluetooth=$overBluetooth" } }
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(
            text =
            stringResource(
                if (overBluetooth) Res.string.firmware_file_hint_ble else Res.string.firmware_file_hint_usb,
            ),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f),
        )
        InfoButton(
            Res.string.firmware_file_hint_title,
            Res.string.firmware_file_hint_info,
            tint = Color(HINT_INFO_YELLOW),
        )
    }
    Spacer(Modifier.height(8.dp))
}
