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

import okio.FileSystem
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.uuid.Uuid

class TripFilesTest {
    private val fs = FileSystem.SYSTEM
    private val tmp = FileSystem.SYSTEM_TEMPORARY_DIRECTORY / "tripFilesTest-${Uuid.random()}"
    private val from = TripFiles(fs, tmp / "a" / "trips")
    private val to = TripFiles(fs, tmp / "b" / "trips")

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
        assertFalse(fs.exists(tmp / "b" / "trips_restore"))
    }

    @Test
    fun `a path leaving the hikes folder is refused`() {
        listOf("trips/../x", "trips/one/..", "other/one/x", "trips/one/a/b", "/trips/one/x").forEach { path ->
            assertFailsWith<IllegalArgumentException> { to.stage(path, ByteArray(1)) }
        }
    }
}
