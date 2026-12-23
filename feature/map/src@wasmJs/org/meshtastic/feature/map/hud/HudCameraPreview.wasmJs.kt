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
    // Every js("...") snippet references its Kotlin parameters inside the JS source, which detekt cannot see.
    "UnusedParameter",
    "MagicNumber",
)

package org.meshtastic.feature.map.hud

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.layout.ContentScale
import kotlinx.coroutines.delay
import org.jetbrains.skia.ColorAlphaType
import org.jetbrains.skia.ColorType
import org.jetbrains.skia.ImageInfo
import org.khronos.webgl.ArrayBuffer
import org.khronos.webgl.Int8Array
import org.khronos.webgl.toByteArray
import kotlin.time.Duration.Companion.milliseconds
import org.jetbrains.skia.Image as SkiaImage

private val FRAME_EVERY = 100.milliseconds

/**
 * The back camera in the browser. The app draws on one canvas, which a video element cannot lie under, so the frames are
 * copied into an ordinary picture, about ten a second.
 */
@Composable
actual fun HudCameraPreview(
    onIntrinsics: (CameraIntrinsics?) -> Unit,
    onAvailable: (Boolean) -> Unit,
    onStill: (HudStill?) -> Unit,
    modifier: Modifier,
) {
    var frame by remember { mutableStateOf<ImageBitmap?>(null) }
    val available by rememberUpdatedState(onAvailable)
    val camera = remember { openCamera { available(false) } }
    DisposableEffect(camera) { onDispose { closeCamera(camera) } }
    LaunchedEffect(camera) {
        var reported = false
        while (true) {
            delay(FRAME_EVERY)
            val data = grabFrame(camera) ?: continue
            val width = frameWidth(camera)
            val height = frameHeight(camera)
            val info = ImageInfo(width, height, ColorType.RGBA_8888, ColorAlphaType.OPAQUE)
            val image = SkiaImage.makeRaster(info, Int8Array(data).toByteArray(), width * 4)
            frame = image.toComposeImageBitmap()
            image.close()
            if (!reported) {
                reported = true
                available(true)
            }
        }
    }
    frame?.let { Image(it, contentDescription = null, modifier = modifier, contentScale = ContentScale.Crop) }
}

private fun openCamera(onFailed: () -> Unit): JsAny = js(
    """(() => {
        const camera = { video: document.createElement('video'), canvas: document.createElement('canvas'),
            stream: null, closed: false };
        camera.video.muted = true;
        camera.video.playsInline = true;
        navigator.mediaDevices.getUserMedia({ video: { facingMode: 'environment' } })
            .then((stream) => {
                if (camera.closed) { stream.getTracks().forEach((t) => t.stop()); return; }
                camera.stream = stream;
                camera.video.srcObject = stream;
                return camera.video.play();
            })
            .catch(() => onFailed());
        return camera;
    })()""",
)

private fun grabFrame(camera: JsAny): ArrayBuffer? = js(
    """(() => {
        const video = camera.video;
        if (!video.videoWidth) return null;
        const scale = Math.min(1, 480 / Math.max(video.videoWidth, video.videoHeight));
        const canvas = camera.canvas;
        const width = Math.round(video.videoWidth * scale);
        const height = Math.round(video.videoHeight * scale);
        if (canvas.width !== width) canvas.width = width;
        if (canvas.height !== height) canvas.height = height;
        const context = canvas.getContext('2d', { willReadFrequently: true });
        context.drawImage(video, 0, 0, width, height);
        return context.getImageData(0, 0, width, height).data.buffer;
    })()""",
)

private fun frameWidth(camera: JsAny): Int = js("camera.canvas.width")

private fun frameHeight(camera: JsAny): Int = js("camera.canvas.height")

private fun closeCamera(camera: JsAny): Unit = js(
    """{
        camera.closed = true;
        if (camera.stream) camera.stream.getTracks().forEach((t) => t.stop());
    }""",
)
