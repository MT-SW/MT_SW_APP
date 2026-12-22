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
@file:Suppress("UnusedParameter") // read by name inside the js() bodies

package org.meshtastic.web.platform

import okio.Buffer
import okio.BufferedSink
import org.khronos.webgl.Int8Array
import org.khronos.webgl.toByteArray
import org.khronos.webgl.toInt8Array
import org.meshtastic.core.common.util.awaitOrThrowException
import org.meshtastic.core.repository.FolderService
import kotlin.js.Promise

/**
 * The browser's "folder" is the user's downloads: a written file is downloaded, and reading asks the user to choose the
 * files. Nothing goes to the server.
 */
class WebFolderService : FolderService {
    override suspend fun writeFile(folder: String, name: String, block: suspend (BufferedSink) -> Unit): Boolean {
        val buffer = Buffer()
        block(buffer)
        download(buffer.readByteArray().toInt8Array(), name)
        return true
    }

    override suspend fun readFiles(folder: String, suffixes: List<String>): List<Pair<String, ByteArray>> {
        val picked: JsArray<JsPickedFile> = pickFiles(suffixes.joinToString(",")).awaitOrThrowException()
        return picked
            .toList()
            .filter { file -> suffixes.any { file.name.endsWith(it, ignoreCase = true) } }
            .map { it.name to it.bytes.toByteArray() }
    }
}

private external interface JsPickedFile : JsAny {
    val name: String
    val bytes: Int8Array
}

private fun download(bytes: Int8Array, name: String): Unit = js(
    """{
        const url = URL.createObjectURL(new Blob([bytes], { type: 'application/octet-stream' }));
        const link = document.createElement('a');
        link.href = url;
        link.download = name;
        link.click();
        setTimeout(() => URL.revokeObjectURL(url), 60000);
    }""",
)

private fun pickFiles(accept: String): Promise<JsArray<JsPickedFile>> = js(
    """new Promise((resolve) => {
        const input = document.createElement('input');
        input.type = 'file';
        input.multiple = true;
        input.accept = accept;
        input.onchange = () => resolve(Promise.all(Array.from(input.files).map(
            async (file) => ({ name: file.name, bytes: new Int8Array(await file.arrayBuffer()) }))));
        input.oncancel = () => resolve([]);
        input.click();
    })""",
)
