/*
 * Copyright (c) 2026 MT_SW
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
package org.meshtastic.feature.firmware.esp32usb

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class Esp32UsbOptionsTest {
    @Test
    fun onlySectorAlignedAddressesAreAccepted() {
        assertEquals(0x10000L, parseFlashAddress("0x10000"))
        assertNull(parseFlashAddress("0x10001"))
        assertNull(parseFlashAddress("abc"))
    }
}
