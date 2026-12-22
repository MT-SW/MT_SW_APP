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
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import co.touchlab.kermit.Logger
import io.ktor.client.HttpClient
import io.ktor.client.engine.js.Js
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsBytes
import io.ktor.http.contentType
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import org.meshtastic.core.ui.util.rememberSaveFileLauncher
import org.meshtastic.core.ui.util.writeWebFile

/** Only works for servers that allow cross-origin reads; otherwise null, as on a failed download elsewhere. */
@Suppress("TooGenericExceptionCaught")
actual suspend fun downloadImageBytes(url: String): DownloadedImage? {
    val client = HttpClient(Js)
    return try {
        val response = client.get(url)
        DownloadedImage(bytes = response.bodyAsBytes(), mimeType = response.contentType()?.toString() ?: "image/jpeg")
    } catch (e: CancellationException) {
        throw e
    } catch (e: Throwable) {
        Logger.w(throwable = e) { "Failed to download image for save: ${e.message}" }
        null
    } finally {
        client.close()
    }
}

@Composable
actual fun rememberImageSaver(): ImageSaverLauncher {
    val scope = rememberCoroutineScope()
    val pending = remember { mutableListOf<ByteArray>() }
    val save = rememberSaveFileLauncher { uri ->
        val bytes = pending.removeLastOrNull() ?: return@rememberSaveFileLauncher
        scope.launch {
            if (!writeWebFile(uri, bytes)) Logger.w { "Failed to save image in the browser" }
        }
    }
    return ImageSaverLauncher { bytes, fileName, mimeType ->
        pending.clear()
        pending.add(bytes)
        save(fileName, mimeType)
    }
}
