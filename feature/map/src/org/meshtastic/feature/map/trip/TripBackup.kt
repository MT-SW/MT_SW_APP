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
package org.meshtastic.feature.map.trip

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import okio.FileSystem
import okio.Path
import org.meshtastic.core.repository.AppDataFiles

private const val FOLDER = "trips"
private const val PATH_PARTS = 3

/** MT_SW: the files of the saved hikes in [root], as "Kopia danych aplikacji" saves and restores them. */
internal class TripFiles(private val fs: FileSystem, private val root: Path) {
    private val staging: Path = (root.parent ?: root) / "trips_restore"

    fun paths(): List<String> = fs.listOrNull(root)
        .orEmpty()
        .flatMap { hike ->
            fs.listOrNull(hike)
                .orEmpty()
                .filter { fs.metadataOrNull(it)?.isRegularFile == true }
                .map { "$FOLDER/${hike.name}/${it.name}" }
        }
        .sorted()

    fun read(path: String): ByteArray {
        val (hike, file) = parts(path)
        return fs.read(root / hike / file) { readByteArray() }
    }

    fun stage(path: String, bytes: ByteArray) {
        val (hike, file) = parts(path)
        fs.createDirectories(staging / hike)
        fs.write(staging / hike / file) { write(bytes) }
    }

    fun commit() {
        val hikes = fs.listOrNull(staging).orEmpty()
        for (hike in hikes) {
            val target = root / hike.name
            fs.deleteRecursively(target)
            fs.createDirectories(target)
            fs.list(hike).forEach { fs.atomicMove(it, target / it.name) }
        }
        discard()
        Logger.i { "Wędrówki: przywrócone z kopii: ${hikes.size}" }
    }

    fun discard() {
        fs.deleteRecursively(staging)
    }

    /** The hike and the file of [path]; a path that could leave the hikes folder is refused. */
    private fun parts(path: String): Pair<String, String> {
        val parts = path.split('/')
        require(parts.size == PATH_PARTS && parts[0] == FOLDER && parts.drop(1).all(::isPlainName)) {
            "Not a hike file in the backup"
        }
        return parts[1] to parts[2]
    }

    private fun isPlainName(name: String) = name.isNotEmpty() && name != "." && name != ".." && '\\' !in name
}

/** The hikes as part of the app data backup. */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class TripBackup(private val store: TripStore) : AppDataFiles {
    private val files by lazy { TripFiles(store.fileSystem, store.directory) }

    override fun paths(): List<String> = files.paths()

    override fun read(path: String): ByteArray = files.read(path)

    override fun stage(path: String, bytes: ByteArray) = files.stage(path, bytes)

    override fun commit() {
        files.commit()
        store.refresh()
    }

    override fun discard() = files.discard()
}
