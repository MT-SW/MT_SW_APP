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

import okio.FileSystem
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.uuid.Uuid

class MapDataFilesTest {
    private val fs = FileSystem.SYSTEM
    private val tmp = FileSystem.SYSTEM_TEMPORARY_DIRECTORY / "mapDataFilesTest-${Uuid.random()}"
    private val from = MapDataFiles(fs, tmp / "a")
    private val to = MapDataFiles(fs, tmp / "b")

    @AfterTest
    fun tearDown() {
        fs.deleteRecursively(tmp)
    }

    private fun put(root: String, hike: String, file: String, text: String) {
        fs.createDirectories(tmp / root / "trips" / hike)
        fs.write(tmp / root / "trips" / hike / file) { writeUtf8(text) }
    }

    @Test
    fun `a restored hike replaces the same one and leaves the others`() {
        put("a", "one", "trip.json", "new")
        put("a", "one", "p1.jpg", "picture")
        put("b", "one", "trip.json", "old")
        put("b", "one", "gone.jpg", "old picture")
        put("b", "two", "trip.json", "kept")

        from.paths().forEach { to.stage(it, from.read(it)) }
        assertContentEquals("old".encodeToByteArray(), to.read("trips/one/trip.json"))
        to.commit()

        assertEquals(listOf("trips/one/p1.jpg", "trips/one/trip.json", "trips/two/trip.json"), to.paths())
        assertContentEquals("new".encodeToByteArray(), to.read("trips/one/trip.json"))
        assertFalse(fs.exists(tmp / "b" / "data_restore"))
    }

    private fun write(path: String, text: String) {
        fs.createDirectories((tmp / path).parent!!)
        fs.write(tmp / path) { writeUtf8(text) }
    }

    @Test
    fun `planner results, history, areas and layers travel, downloaded data does not`() {
        write("a/planner/snapshots.txt", "plan")
        write("a/device_history/x.json", "history")
        write("a/propagation/region-1.txt", "area")
        write("a/map_layers/my layer.kml", "layer")
        write("a/map_layers/scratch.coverage", "scratch")
        write("a/map_layers/offline-styles/s.json", "style")
        write("a/terrain/t.bin", "terrain")
        write("a/buildings/b.json", "buildings")
        write("b/map_layers/other.kml", "kept")

        val saved = from.paths()
        assertEquals(
            listOf(
                "device_history/x.json",
                "map_layers/my layer.kml",
                "planner/snapshots.txt",
                "propagation/region-1.txt",
            ),
            saved,
        )
        saved.forEach { to.stage(it, from.read(it)) }
        to.commit()

        assertEquals((saved + "map_layers/other.kml").sorted(), to.paths())
        assertContentEquals("layer".encodeToByteArray(), to.read("map_layers/my layer.kml"))
    }

    @Test
    fun `a path leaving its folder is refused`() {
        listOf(
            "trips/../x",
            "trips/one/..",
            "other/one/x",
            "trips/one/a/b",
            "/trips/one/x",
            "planner/..",
            "map_layers/a/b",
        )
            .forEach { path -> assertFailsWith<IllegalArgumentException> { to.stage(path, ByteArray(1)) } }
    }
}
