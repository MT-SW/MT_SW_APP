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
@file:Suppress("LongMethod", "MagicNumber", "ModifierMissing")

package org.meshtastic.core.ui.component

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.close
import org.meshtastic.core.resources.mt_sw_close_countdown
import org.meshtastic.core.resources.nbw_body
import org.meshtastic.core.resources.nbw_title

private const val NARROW_BAND_DIALOG_CLOSE_DELAY_SECONDS = 10

/**
 * Educational dialog nudging users whose LoRa channel bandwidth exceeds 200 kHz (the Long/Medium/Short presets, or an
 * equivalent custom config) toward the narrower NarrowFast/NarrowSlow presets.
 *
 * The close button stays disabled — showing a countdown — for [NARROW_BAND_DIALOG_CLOSE_DELAY_SECONDS] seconds, and the
 * dialog cannot be dismissed by tapping outside or pressing back before then, so the message is actually read.
 */
@Composable
fun NarrowBandWarningDialog(onClose: () -> Unit) {
    var secondsRemaining by remember { mutableIntStateOf(NARROW_BAND_DIALOG_CLOSE_DELAY_SECONDS) }

    LaunchedEffect(Unit) {
        while (secondsRemaining > 0) {
            delay(1000L)
            secondsRemaining--
        }
    }

    // Not closable until the countdown ends: the cross is hidden and a swipe or back does nothing.
    InfoWindow(
        title = stringResource(Res.string.nbw_title),
        onDismiss = { if (secondsRemaining <= 0) onClose() },
        closeCross = false,
    ) {
        Text(
            text = stringResource(Res.string.nbw_body),
        )
        Button(
            onClick = onClose,
            enabled = secondsRemaining <= 0,
            modifier = Modifier.align(Alignment.End),
        ) {
            Text(
                text =
                if (secondsRemaining > 0) {
                    stringResource(Res.string.mt_sw_close_countdown, secondsRemaining)
                } else {
                    stringResource(Res.string.close)
                },
            )
        }
    }
}
