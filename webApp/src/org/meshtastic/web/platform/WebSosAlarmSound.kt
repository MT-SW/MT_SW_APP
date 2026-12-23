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
package org.meshtastic.web.platform

import co.touchlab.kermit.Logger
import org.khronos.webgl.Int8Array
import org.khronos.webgl.toInt8Array
import org.meshtastic.core.repository.SosAlarmSound
import org.meshtastic.core.repository.SosAlarmStyle
import org.meshtastic.core.repository.SosSiren

private const val SIREN_SECONDS = 1.4
private const val BELL_SECONDS = 4.0

/**
 * The siren of the SOS alarm in the browser: the same sound as on a computer, looped until [stop]. A browser plays
 * sound only on a page the person has already clicked in.
 */
object WebSosAlarmSound : SosAlarmSound {
    private var player: JsAny? = null

    override fun start(flash: Boolean, style: SosAlarmStyle) {
        if (player != null) return
        val wav = if (style == SosAlarmStyle.BELL) SosSiren.bellWav(BELL_SECONDS) else SosSiren.wav(SIREN_SECONDS)
        player = playLoop(wav.toInt8Array()) { Logger.w { "SOS alarm: the browser did not allow the sound" } }
    }

    override fun stop() {
        player?.let(::stopPlayer)
        player = null
    }
}

@Suppress("UnusedParameter") // read by name inside the js() body
private fun playLoop(wav: Int8Array, onRefused: () -> Unit): JsAny =
    js(
        """{
        const url = URL.createObjectURL(new Blob([wav], { type: 'audio/wav' }));
        const audio = new Audio(url);
        audio.loop = true;
        audio.play().catch(() => onRefused());
        return audio;
    }""",
    )

@Suppress("UnusedParameter") // read by name inside the js() body
private fun stopPlayer(player: JsAny): Unit = js("{ player.pause(); URL.revokeObjectURL(player.src); }")
