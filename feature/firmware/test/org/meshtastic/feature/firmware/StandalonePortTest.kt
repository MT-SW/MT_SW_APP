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

import org.meshtastic.core.ble.NordicDfu
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class StandalonePortTest {
    @Test
    fun applicationAddressIsOneBelowTheUpdateModeAddress() {
        assertEquals("AA:BB:CC:DD:EE:0F", applicationAddressOf("AA:BB:CC:DD:EE:10"))
        assertEquals("AA:BB:CC:DD:EE:FF", applicationAddressOf("AA:BB:CC:DD:EE:00"))
    }

    @Test
    fun applicationAddressAndBootloaderAddressAreInverse() {
        val app = "11:22:33:44:55:FE"
        assertEquals(app, applicationAddressOf(NordicDfu.bootloaderAddress(app)))
    }

    @Test
    fun notAMacStaysUnchanged() {
        assertEquals("not-a-mac", applicationAddressOf("not-a-mac"))
    }

    @Test
    fun dfuAddressIsReadOnlyFromItsPrefix() {
        assertEquals("AA:BB:CC:DD:EE:10", standaloneDfuAddress(STANDALONE_DFU_PREFIX + "AA:BB:CC:DD:EE:10"))
        assertNull(standaloneDfuAddress("AA:BB:CC:DD:EE:10"))
        assertNull(standaloneDfuAddress(STANDALONE_PORT_PREFIX + "COM3"))
    }

    @Test
    fun boardsAreGroupedUnderTheirMakers() {
        assertEquals("Heltec", deviceBrand("Heltec V3"))
        assertEquals("LILYGO", deviceBrand("LilyGo T-Beam"))
        assertEquals("LILYGO", deviceBrand("T-Echo"))
        assertEquals("RAK", deviceBrand("RAK WisBlock 4631"))
        assertEquals("Elecrow", deviceBrand("ThinkNode M1"))
        assertEquals(OTHER_BRAND, deviceBrand(""))
    }

    @Test
    fun versionsAreGroupedBySeries() {
        assertEquals("2.8", releaseSeries("v2.8.3.cafa04a"))
        assertEquals("2.7", releaseSeries("2.7.15"))
        assertEquals("nightly", releaseSeries("nightly"))
    }
}
