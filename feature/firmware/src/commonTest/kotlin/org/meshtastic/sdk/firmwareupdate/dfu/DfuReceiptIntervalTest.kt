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
package org.meshtastic.sdk.firmwareupdate.dfu

import kotlin.test.Test
import kotlin.test.assertEquals

internal class DfuReceiptIntervalTest {

    @Test
    fun `a link of 20-byte packets asks for a receipt at least every eight packets when adaptive`() {
        assertEquals(8, receiptIntervalFor(configured = 32, packetSize = 20, adaptive = true))
        assertEquals(8, receiptIntervalFor(configured = 10, packetSize = 20, adaptive = true))
    }

    @Test
    fun `the interval the user chose is never raised`() {
        assertEquals(4, receiptIntervalFor(configured = 4, packetSize = 20, adaptive = true))
        assertEquals(8, receiptIntervalFor(configured = 8, packetSize = 20, adaptive = true))
    }

    @Test
    fun `a link with larger packets keeps the interval`() {
        assertEquals(32, receiptIntervalFor(configured = 32, packetSize = 244, adaptive = true))
    }

    @Test
    fun `without adaptive slowing down nothing changes`() {
        assertEquals(32, receiptIntervalFor(configured = 32, packetSize = 20, adaptive = false))
    }
}
