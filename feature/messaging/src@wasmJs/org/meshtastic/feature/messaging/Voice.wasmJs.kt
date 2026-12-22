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
import org.meshtastic.core.common.util.awaitOrThrowException
import kotlin.js.Promise

/** The browser's microphone, resampled by the browser to what the speech model expects. */
@Composable
actual fun rememberMicRecorder(): MicRecorder {
    val recorder = remember {
        MicRecorder(
            permission = {
                runCatching { openMicrophone().awaitOrThrowException<JsBoolean>() }.getOrNull()?.toBoolean() == true
            },
            start = { startRecording() },
            stop = {
                val samples = stopRecording()
                val pcm = ByteArray(samples * 2)
                for (i in 0 until samples) {
                    val value = recordedSample(i)
                    pcm[2 * i] = value.toByte()
                    pcm[2 * i + 1] = (value shr 8).toByte()
                }
                pcm
            },
        )
    }
    DisposableEffect(recorder) { onDispose { releaseMicrophone() } }
    return recorder
}

private fun openMicrophone(): Promise<JsBoolean> = js(
    """(async () => {
        if (!navigator.mediaDevices?.getUserMedia) return false;
        const stream = await navigator.mediaDevices.getUserMedia({ audio: { channelCount: 1 } });
        globalThis.mtswMic = { stream, parts: [], pcm: new Int16Array(0) };
        return true;
    })()""",
)

private fun startRecording() {
    js(
        """{
            const mic = globalThis.mtswMic;
            mic.context = new AudioContext({ sampleRate: 16000 });
            mic.node = mic.context.createScriptProcessor(4096, 1, 1);
            mic.node.onaudioprocess = (e) => mic.parts.push(new Float32Array(e.inputBuffer.getChannelData(0)));
            mic.context.createMediaStreamSource(mic.stream).connect(mic.node);
            mic.node.connect(mic.context.destination);
        }""",
    )
}

private fun releaseMicrophone() {
    js(
        """{
            const mic = globalThis.mtswMic;
            if (!mic) return;
            mic.node?.disconnect();
            mic.context?.close();
            mic.stream.getTracks().forEach((t) => t.stop());
            mic.node = mic.context = null;
        }""",
    )
}

private fun stopRecording(): Int {
    releaseMicrophone()
    return joinSamples()
}

private fun joinSamples(): Int = js(
    """{
        const mic = globalThis.mtswMic;
        if (!mic) return 0;
        const pcm = new Int16Array(mic.parts.reduce((n, p) => n + p.length, 0));
        let at = 0;
        for (const part of mic.parts) {
            for (const s of part) pcm[at++] = Math.max(-1, Math.min(1, s)) * 32767;
        }
        mic.parts = [];
        mic.pcm = pcm;
        return pcm.length;
    }""",
)

private fun recordedSample(index: Int): Int = js("globalThis.mtswMic.pcm[index]")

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
