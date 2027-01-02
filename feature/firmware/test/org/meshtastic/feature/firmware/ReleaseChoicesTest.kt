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
package org.meshtastic.feature.firmware

import org.meshtastic.core.model.FirmwareRelease
import kotlin.test.Test
import kotlin.test.assertEquals

class ReleaseChoicesTest {

    @Test
    fun `newer listed release replaces the saved one`() {
        val saved = FirmwareRelease(id = "v2.8.3.aaa")
        val listed = FirmwareRelease(id = "v2.8.4.bbb")

        assertEquals(listed, newestRelease(saved, listed))
        assertEquals(listed, newestRelease(listed, saved))
        assertEquals(saved, newestRelease(saved, null))
    }
}
