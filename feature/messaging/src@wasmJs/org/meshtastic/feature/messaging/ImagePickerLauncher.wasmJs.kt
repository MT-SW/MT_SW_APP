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
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import org.meshtastic.core.ui.util.readWebFile
import org.meshtastic.core.ui.util.rememberOpenFileLauncher

@Suppress("ParameterNaming") // the name is the one of the common declaration
@Composable
actual fun rememberImagePickerLauncher(onImagePicked: (bytes: ByteArray, mimeType: String) -> Unit): () -> Unit {
    val scope = rememberCoroutineScope()
    val open = rememberOpenFileLauncher { uri ->
        if (uri != null) {
            scope.launch {
                val bytes = readWebFile(uri) ?: return@launch
                onImagePicked(bytes, mimeTypeOf(uri.toString()))
            }
        }
    }
    return { open("image/*") }
}

private fun mimeTypeOf(name: String): String = when (name.substringAfterLast('.').lowercase()) {
    "png" -> "image/png"
    "gif" -> "image/gif"
    "webp" -> "image/webp"
    "bmp" -> "image/bmp"
    else -> "image/jpeg"
}
