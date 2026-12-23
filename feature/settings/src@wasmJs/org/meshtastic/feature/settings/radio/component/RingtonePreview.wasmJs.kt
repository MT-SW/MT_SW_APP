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
@file:Suppress(
    // The js("...") snippet references its Kotlin parameter inside the JS source, which detekt cannot see.
    "UnusedParameter",
)

package org.meshtastic.feature.settings.radio.component

import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import co.touchlab.kermit.Logger
import org.jetbrains.compose.resources.stringResource
import org.khronos.webgl.Int8Array
import org.khronos.webgl.toInt8Array
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.play
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.PlayArrow

/** The browser plays the ringtone itself, through our own RTTTL synthesizer ([RtttlSynth]). */
@Suppress("TooGenericExceptionCaught")
@Composable
internal actual fun RingtonePreviewButton(ringtoneInput: String, enabled: Boolean) {
    IconButton(
        onClick = {
            try {
                RtttlSynth.toWav(ringtoneInput)?.let { playOnce(it.toInt8Array()) }
            } catch (e: Exception) {
                Logger.e(e) { "Failed to play ringtone" }
            }
        },
        enabled = enabled,
    ) {
        Icon(MeshtasticIcons.PlayArrow, contentDescription = stringResource(Res.string.play))
    }
}

private fun playOnce(wav: Int8Array): Unit = js(
    """{
        const url = URL.createObjectURL(new Blob([wav], { type: 'audio/wav' }));
        const audio = new Audio(url);
        audio.onended = () => URL.revokeObjectURL(url);
        audio.play().catch(() => URL.revokeObjectURL(url));
    }""",
)
