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
package org.meshtastic.feature.map.layers

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoSet
import dev.zacsweers.metro.SingleIn
import okio.FileSystem
import okio.Path
import org.meshtastic.core.repository.AppDataFiles
import org.meshtastic.feature.map.trip.TripStore

/** A hike is a folder of its own (`trips/<hike>/<file>`) and is replaced as a whole. */
private const val TRIPS = "trips"

/** Folders whose files are replaced one by one: `<folder>/<file>`. */
private val FILE_FOLDERS = listOf("planner", "device_history", "propagation", LAYERS_DIR)

/**
 * MT_SW: the saved hikes, the planner's remembered results, the history of the device comparison, the propagation areas
 * and the imported map layers, all folders inside [base], as "Kopia danych aplikacji" saves and restores them.
 * Downloaded data (terrain, buildings, map tiles) is not listed here and stays out of the backup.
 */
internal class MapDataFiles(private val fs: FileSystem, private val base: Path) {
    private val staging: Path = base / "data_restore"

    fun owns(path: String): Boolean = path.substringBefore('/').let { it == TRIPS || it in FILE_FOLDERS }

    fun paths(): List<String> {
        val hikes =
            fs.listOrNull(base / TRIPS).orEmpty().flatMap { hike -> files(hike).map { "$TRIPS/${hike.name}/$it" } }
        val others =
            FILE_FOLDERS.flatMap { folder ->
                // The planner's coverage layers are scratch results, dropped on restart anyway.
                files(base / folder).filterNot { it.endsWith(".$COVERAGE_EXTENSION") }.map { "$folder/$it" }
            }
        return (hikes + others).sorted()
    }

    fun read(path: String): ByteArray = fs.read(resolve(base, path)) { readByteArray() }

    fun stage(path: String, bytes: ByteArray) {
        val target = resolve(staging, path)
        target.parent?.let { fs.createDirectories(it) }
        fs.write(target) { write(bytes) }
    }

    fun commit() {
        var count = 0
        for (hike in fs.listOrNull(staging / TRIPS).orEmpty()) {
            val target = base / TRIPS / hike.name
            fs.deleteRecursively(target)
            fs.createDirectories(target)
            fs.list(hike).forEach {
                fs.atomicMove(it, target / it.name)
                count++
            }
        }
        for (folder in FILE_FOLDERS) {
            for (file in fs.listOrNull(staging / folder).orEmpty()) {
                val target = base / folder / file.name
                fs.createDirectories(base / folder)
                fs.delete(target, mustExist = false)
                fs.atomicMove(file, target)
                count++
            }
        }
        discard()
        Logger.i { "Kopia danych: przywrócone pliki mapy i planera: $count" }
    }

    fun discard() {
        fs.deleteRecursively(staging)
    }

    private fun files(folder: Path): List<String> =
        fs.listOrNull(folder).orEmpty().filter { fs.metadataOrNull(it)?.isRegularFile == true }.map { it.name }

    /** [path] inside [root]; a path that could leave its folder is refused. */
    private fun resolve(root: Path, path: String): Path {
        val parts = path.split('/')
        val expected = if (parts[0] == TRIPS) HIKE_PARTS else FILE_PARTS
        require(owns(path) && parts.size == expected && parts.drop(1).all(::isPlainName)) {
            "Not a map data file in the backup"
        }
        return parts.fold(root) { folder, name -> folder / name }
    }

    private fun isPlainName(name: String) = name.isNotEmpty() && name != "." && name != ".." && '\\' !in name

    private companion object {
        const val HIKE_PARTS = 3
        const val FILE_PARTS = 2
    }
}

/** The map and planner data as part of the app data backup. */
@SingleIn(AppScope::class)
@ContributesIntoSet(AppScope::class)
class MapDataBackup(private val trips: TripStore) : AppDataFiles {
    private val files by lazy {
        val layers = mapLayersDirectory()
        MapDataFiles(mapLayerFileSystem(), layers.parent ?: layers)
    }

    override fun owns(path: String): Boolean = files.owns(path)

    override suspend fun paths(): List<String> = files.paths()

    override suspend fun read(path: String): ByteArray = files.read(path)

    override fun stage(path: String, bytes: ByteArray) = files.stage(path, bytes)

    override suspend fun commit() {
        files.commit()
        trips.refresh()
    }

    override fun discard() = files.discard()
}
