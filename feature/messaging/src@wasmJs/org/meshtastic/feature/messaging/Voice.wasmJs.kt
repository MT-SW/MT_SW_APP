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
package org.meshtastic.feature.messaging

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember

// Dictation needs the on-device speech model, which a browser does not run, so the recorder is never offered.
@Composable
actual fun rememberMicRecorder(): MicRecorder =
    remember { MicRecorder(permission = { false }, start = {}, stop = { ByteArray(0) }) }

/** Reading aloud with the browser's own voices. */
@Composable
actual fun rememberSpeaker(): Speaker {
    val speaker = remember {
        object : Speaker {
            override fun speak(text: String) = speakInBrowser(text)

            override fun stop() = stopSpeaking()
        }
    }
    DisposableEffect(speaker) { onDispose { speaker.stop() } }
    return speaker
}

private fun speakInBrowser(text: String) {
    js(
        "{ if (window.speechSynthesis) { window.speechSynthesis.cancel(); " +
            "const u = new SpeechSynthesisUtterance(text); u.lang = navigator.language; " +
            "window.speechSynthesis.speak(u); } }",
    )
}

private fun stopSpeaking() {
    js("{ if (window.speechSynthesis) window.speechSynthesis.cancel(); }")
}
