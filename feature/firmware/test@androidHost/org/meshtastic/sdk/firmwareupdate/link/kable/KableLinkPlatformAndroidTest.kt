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
package org.meshtastic.sdk.firmwareupdate.link.kable

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

/**
 * The ATT payload is the MTU less its 3-byte header (Bluetooth Core, ATT), and no attribute value exceeds 512 bytes.
 */
internal class KableLinkPlatformAndroidTest {
    @Test
    fun theDefault23ByteMTULeavesA20BytePayload() {
        assertEquals(20, attPayloadLength(23))
    }

    @Test
    fun anMTUOf517IsClampedToThe512ByteAttributeCap() {
        assertEquals(512, attPayloadLength(517))
    }

    @Test
    fun anMTUWithNoRoomPastTheHeaderHasNoPayloadLength() {
        assertNull(attPayloadLength(3))
    }
}
