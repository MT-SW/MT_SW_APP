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
package org.meshtastic.feature.map.planner.data

import okio.FileSystem
import okio.Path
import okio.Path.Companion.toPath
import org.meshtastic.core.common.util.writeAtomically
import org.meshtastic.feature.map.layers.mapDownloadsDirectory
import org.meshtastic.feature.map.layers.mapLayerFileSystem

/** Where [TerrainStore] keeps its tiles: files on the device, the browser's database on the web. */
interface TerrainFiles {
    /** Reads what was saved before; needed only where that cannot be done on demand. */
    suspend fun load() = Unit

    /** When the file was saved (epoch milliseconds), or null when there is no such file. */
    fun savedAt(name: String): Long?

    fun read(name: String): ByteArray?

    fun write(name: String, bytes: ByteArray): Boolean

    /** Waits for writes that finish later; false when one of them failed. */
    suspend fun flush(): Boolean = true

    fun sizeBytes(): Long

    fun clear()
}

/** The terrain storage of this platform. */
internal expect fun terrainFiles(): TerrainFiles

/** The folder of the saved terrain, next to the map layers. */
internal fun terrainDirectory(): Path = mapDownloadsDirectory() / "terrain"

/** Terrain as one file per tile in [directory]. */
class DiskTerrainFiles(
    private val fileSystem: FileSystem = mapLayerFileSystem(),
    private val directory: Path = terrainDirectory(),
) : TerrainFiles {
    private fun pathOf(name: String): Path = directory / name.toPath()

    override fun savedAt(name: String): Long? =
        fileSystem.metadataOrNull(pathOf(name))?.let { it.lastModifiedAtMillis ?: 0L }

    override fun read(name: String): ByteArray? {
        val path = pathOf(name)
        return try {
            if (fileSystem.exists(path)) fileSystem.read(path) { readByteArray() } else null
        } catch (_: Exception) {
            null
        }
    }

    override fun write(name: String, bytes: ByteArray): Boolean = try {
        fileSystem.createDirectories(directory)
        fileSystem.writeAtomically(pathOf(name), bytes)
        true
    } catch (_: Exception) {
        false
    }

    override fun sizeBytes(): Long = try {
        if (fileSystem.exists(directory)) {
            fileSystem.list(directory).sumOf { fileSystem.metadataOrNull(it)?.size ?: 0L }
        } else {
            0L
        }
    } catch (_: Exception) {
        0L
    }

    override fun clear() {
        try {
            if (fileSystem.exists(directory)) fileSystem.deleteRecursively(directory)
        } catch (_: Exception) {
            // best effort
        }
    }
}
