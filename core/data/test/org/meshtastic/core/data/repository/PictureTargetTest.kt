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
package org.meshtastic.core.data.repository

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class PictureTargetTest {
    @Test
    fun `an own build takes the picture of the board it is named after`() {
        assertEquals("heltec-v2_1", pictureTarget(listOf("heltec-v2_1"), "heltec-v2_1-eco"))
        assertEquals("tbeam-s3", pictureTarget(listOf("tbeam", "tbeam-s3"), "tbeam-s3_mini"))
    }

    @Test
    fun `any other name takes the picture the model has over the mesh`() {
        assertEquals("heltec-v2_1", pictureTarget(listOf("heltec-v2_1"), "moja-plytka"))
        assertEquals("a", pictureTarget(listOf("a", "b"), "moja-plytka"))
    }

    @Test
    fun `nothing is guessed`() {
        assertNull(pictureTarget(listOf("heltec-v2_1"), "heltec-v2_1"))
        assertNull(pictureTarget(emptyList(), "moja-plytka"))
        assertNull(pictureTarget(listOf("heltec-v2_1"), null))
    }
}
