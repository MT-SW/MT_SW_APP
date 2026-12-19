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
package org.meshtastic.feature.settings.radio.component

import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import co.touchlab.kermit.Logger
import kotlinx.cinterop.BetaInteropApi
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.usePinned
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.play
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.PlayArrow
import platform.AVFAudio.AVAudioPlayer
import platform.Foundation.NSData
import platform.Foundation.create

// The player stops when it is released, so the one that is playing is kept here.
private var currentPlayer: AVAudioPlayer? = null

@OptIn(ExperimentalForeignApi::class, BetaInteropApi::class)
private fun playWav(wav: ByteArray) {
    val data = wav.usePinned { NSData.create(bytes = it.addressOf(0), length = wav.size.toULong()) }
    val player = AVAudioPlayer(data = data, error = null)
    player.prepareToPlay()
    player.play()
    currentPlayer = player
}

/** MT_SW: the iPhone plays the ringtone itself, through our own RTTTL synthesizer ([RtttlSynth]). */
@Suppress("TooGenericExceptionCaught")
@Composable
internal actual fun RingtonePreviewButton(ringtoneInput: String, enabled: Boolean) {
    IconButton(
        onClick = {
            try {
                RtttlSynth.toWav(ringtoneInput)?.let { playWav(it) }
            } catch (e: Exception) {
                Logger.e(e) { "Failed to play ringtone" }
            }
        },
        enabled = enabled,
    ) {
        Icon(MeshtasticIcons.PlayArrow, contentDescription = stringResource(Res.string.play))
    }
}
