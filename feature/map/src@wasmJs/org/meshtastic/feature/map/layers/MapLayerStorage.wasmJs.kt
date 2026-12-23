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
)

package org.meshtastic.feature.map.layers

import co.touchlab.kermit.Logger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import okio.FileSystem
import okio.Path
import okio.Path.Companion.toPath
import okio.fakefilesystem.FakeFileSystem
import kotlin.io.encoding.Base64
import kotlin.io.encoding.ExperimentalEncodingApi
import kotlin.time.Duration.Companion.seconds

private const val STORE_KEY = "mtsw-map-layers"

// The browser keeps about 5 MB for the whole site.
private const val MAX_STORED_CHARS = 2_500_000
private val SAVE_EVERY = 3.seconds

/**
 * A browser has no synchronous file system: the layers live in memory, and a copy in the browser's storage brings them
 * back after a reload, as far as they fit.
 */
private val webLayerFileSystem: FileSystem by lazy { FakeFileSystem().also(::restoreAndKeep) }

actual fun mapLayersDirectory(): Path = "/$LAYERS_DIR".toPath()

actual fun mapLayerFileSystem(): FileSystem = webLayerFileSystem

actual fun mapLayersCacheDirectory(): Path = "/cache/kml-geojson".toPath()

/** One line per file: its name, a tab, its content in Base64. */
@OptIn(ExperimentalEncodingApi::class)
private fun restoreAndKeep(files: FakeFileSystem) {
    val directory = mapLayersDirectory()
    var saved = readStored(STORE_KEY)
    saved.lineSequence().filter { '\t' in it }.forEach { line ->
        runCatching {
            files.createDirectories(directory)
            files.write(directory / line.substringBefore('\t')) { write(Base64.decode(line.substringAfter('\t'))) }
        }
    }
    CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
        while (true) {
            delay(SAVE_EVERY)
            val now =
                runCatching {
                    var length = 0
                    files.listOrNull(directory).orEmpty()
                        .filter { files.metadata(it).isRegularFile }
                        .mapNotNull { path ->
                            val line = path.name + "\t" + Base64.encode(files.read(path) { readByteArray() })
                            line.takeIf { length + it.length <= MAX_STORED_CHARS }?.also { length += it.length }
                        }
                        .joinToString("\n")
                }
                    .getOrNull() ?: continue
            if (now != saved) {
                saved = now
                if (!writeStored(STORE_KEY, now)) Logger.w { "Map layers: too large to keep in the browser" }
            }
        }
    }
}

private fun readStored(key: String): String =
    js("{ try { return localStorage.getItem(key) || ''; } catch (e) { return ''; } }")

private fun writeStored(key: String, value: String): Boolean =
    js("{ try { localStorage.setItem(key, value); return true; } catch (e) { return false; } }")
