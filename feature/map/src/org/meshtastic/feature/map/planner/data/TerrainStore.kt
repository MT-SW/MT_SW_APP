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
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.feature.map.terrain.TileIndex

/**
 * Terrain tiles saved on the device, so the planner and the terrain panorama work without the internet where the
 * terrain was saved. One file per tile; an empty file records a tile the archive does not have (sea).
 */
class TerrainStore(
    private val files: TerrainFiles = terrainFiles(),
    private val ageDays: suspend () -> Int = { DEFAULT_MAX_AGE_DAYS },
) {
    constructor(
        fileSystem: FileSystem,
        directory: Path,
        ageDays: suspend () -> Int = { DEFAULT_MAX_AGE_DAYS },
    ) : this(DiskTerrainFiles(fileSystem, directory), ageDays)

    private fun nameOf(tile: TileIndex): String = "${tile.zoom}-${tile.x}-${tile.y}.tile"

    /** Makes the saved terrain readable; to be called before anything else is asked of the store. */
    suspend fun load() = files.load()

    fun has(tile: TileIndex): Boolean = files.savedAt(nameOf(tile)) != null

    /** Saved tiles older than this many days are fetched again. */
    var maxAgeDays: Int = DEFAULT_MAX_AGE_DAYS

    /** Loads the saved terrain and reads the chosen age again (chosen in the panorama and kept in the settings). */
    suspend fun refreshAge() {
        load()
        maxAgeDays = ageDays()
    }

    /** Whether the tile is saved and younger than [maxAgeDays]. */
    fun isFresh(tile: TileIndex): Boolean {
        val savedAt = files.savedAt(nameOf(tile))
        return savedAt != null && nowMillis - savedAt < maxAgeDays * MS_PER_DAY
    }

    /** The saved bytes (empty: no tile there), or null when this tile was never saved. */
    fun read(tile: TileIndex): ByteArray? = files.read(nameOf(tile))

    /** Saves a tile; false when the disk refused (full, no access). */
    fun write(tile: TileIndex, bytes: ByteArray?): Boolean = files.write(nameOf(tile), bytes ?: ByteArray(0))

    /** Waits until the written tiles are really kept; false when some of them were refused. */
    suspend fun flush(): Boolean = files.flush()

    /** The space the saved terrain takes, in bytes. */
    fun sizeBytes(): Long = files.sizeBytes()

    /** Deletes all saved terrain. */
    fun clear() = files.clear()

    private companion object {
        const val DEFAULT_MAX_AGE_DAYS = 30
        const val MS_PER_DAY = 24L * 60 * 60 * 1000
    }
}
