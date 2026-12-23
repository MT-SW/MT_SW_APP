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

@Composable
actual fun rememberMultiImagePicker(onPicked: (List<PickedImage>) -> Unit): (() -> Unit)? {
    val current = rememberUpdatedState(onPicked)
    val scope = rememberCoroutineScope()
    return {
        pickImageFiles(MAX_PICKED_IMAGES) { files ->
            scope.launch {
                val images =
                    (0 until files.length).mapNotNull { index ->
                        val file = files[index] ?: return@mapNotNull null
                        try {
                            val bytes = Int8Array(bufferOf(file).await<JsAny>().unsafeCast<ArrayBuffer>()).toByteArray()
                            PickedImage(bytes, if (typeOf(file) == "image/png") "image/png" else "image/jpeg")
                        } catch (e: CancellationException) {
                            throw e
                        } catch (@Suppress("TooGenericExceptionCaught") e: Throwable) {
                            Logger.w { "Gallery: a picture could not be read: ${e::class.simpleName}" }
                            null
                        }
                    }
                Logger.i { "Gallery: picked ${files.length}, read ${images.size}" }
                current.value(images)
            }
        }
    }
}

private fun pickImageFiles(limit: Int, onPicked: (JsArray<JsAny>) -> Unit): Unit = js(
    """{
        const input = document.createElement('input');
        input.type = 'file';
        input.accept = 'image/*';
        input.multiple = true;
        input.style.display = 'none';
        input.addEventListener('change', () => { onPicked(Array.from(input.files).slice(0, limit)); input.remove(); });
        input.addEventListener('cancel', () => input.remove());
        document.body.appendChild(input);
        input.click();
    }""",
)

private fun bufferOf(file: JsAny): Promise<JsAny> = js("file.arrayBuffer()")

private fun typeOf(file: JsAny): String = js("file.type")
