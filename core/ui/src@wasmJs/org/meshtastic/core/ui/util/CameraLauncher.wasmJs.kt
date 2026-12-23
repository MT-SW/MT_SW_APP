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
    "ParameterNaming",
    // Every js("...") snippet references its Kotlin parameters inside the JS source, which detekt cannot see.
    "UnusedParameter",
)

package org.meshtastic.core.ui.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import co.touchlab.kermit.Logger
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.await
import kotlinx.coroutines.launch
import org.khronos.webgl.ArrayBuffer
import org.khronos.webgl.Int8Array
import org.khronos.webgl.toByteArray
import kotlin.js.Promise

/** A picture from the camera: a preview over the page with a shutter and a cross. Null where there is no camera API. */
@Composable
actual fun rememberCameraLauncher(onPhotoTaken: (bytes: ByteArray, mimeType: String) -> Unit): (() -> Unit)? {
    val current = rememberUpdatedState(onPhotoTaken)
    val scope = rememberCoroutineScope()
    if (!hasCamera()) return null
    return {
        scope.launch {
            try {
                val photo = takePhoto().await<JsAny?>() ?: return@launch
                current.value(Int8Array(photo.unsafeCast<ArrayBuffer>()).toByteArray(), "image/jpeg")
            } catch (e: CancellationException) {
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Throwable) {
                Logger.w { "Camera: no picture: ${e::class.simpleName}" }
            }
        }
    }
}

private fun hasCamera(): Boolean = js("!!(navigator.mediaDevices && navigator.mediaDevices.getUserMedia)")

/** Resolves to the JPEG bytes (an ArrayBuffer), or null when the person gave up. */
private fun takePhoto(): Promise<JsAny?> = js(
    """navigator.mediaDevices.getUserMedia({ video: { facingMode: 'environment' } }).then((stream) =>
        new Promise((resolve) => {
            const box = document.createElement('div');
            box.style.cssText = 'position:fixed;inset:0;z-index:1000;background:#000;display:flex;' +
                'flex-direction:column;align-items:center;justify-content:center;gap:16px';
            const video = document.createElement('video');
            video.autoplay = true;
            video.playsInline = true;
            video.srcObject = stream;
            video.style.cssText = 'max-width:100%;max-height:80%';
            const row = document.createElement('div');
            row.style.cssText = 'display:flex;gap:48px';
            const button = (text) => {
                const b = document.createElement('button');
                b.textContent = text;
                b.style.cssText = 'width:64px;height:64px;border-radius:32px;border:0;font-size:28px;cursor:pointer';
                row.appendChild(b);
                return b;
            };
            const finish = (value) => {
                stream.getTracks().forEach((t) => t.stop());
                box.remove();
                resolve(value);
            };
            button('✕').onclick = () => finish(null);
            button('📷').onclick = () => {
                if (!video.videoWidth) return;
                const scale = Math.min(1, 1600 / Math.max(video.videoWidth, video.videoHeight));
                const canvas = document.createElement('canvas');
                canvas.width = Math.round(video.videoWidth * scale);
                canvas.height = Math.round(video.videoHeight * scale);
                canvas.getContext('2d').drawImage(video, 0, 0, canvas.width, canvas.height);
                canvas.toBlob((blob) => blob ? blob.arrayBuffer().then(finish) : finish(null), 'image/jpeg', 0.9);
            };
            box.appendChild(video);
            box.appendChild(row);
            document.body.appendChild(box);
        }))""",
)
