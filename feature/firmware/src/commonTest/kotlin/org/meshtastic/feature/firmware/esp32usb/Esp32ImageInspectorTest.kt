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
import kotlin.test.assertIs
import kotlin.test.assertNull

class Esp32ImageInspectorTest {
    private fun ByteArray.le32(at: Int, value: Long) {
        for (i in 0 until 4) this[at + i] = (value shr (8 * i)).toByte()
    }

    private fun merged(size: Int): ByteArray {
        val data = ByteArray(size)
        data[0] = 0xE9.toByte()
        data[12] = 9
        data[0x8000] = 0xAA.toByte()
        data[0x8001] = 0x50
        data.le32(0x8004, 0x10000)
        data.le32(0x8008, 0x1000)
        return data
    }

    @Test
    fun appImageIsRecognised() {
        val data = ByteArray(64)
        data[0] = 0xE9.toByte()
        data[12] = 9
        data.le32(0x20, 0xABCD5432L)
        assertEquals(Esp32Image.App(9), inspectEsp32Image(data))
    }

    @Test
    fun factoryAndFullAreDistinct() {
        assertIs<Esp32Image.Factory>(inspectEsp32Image(merged(0x10800)))
        assertIs<Esp32Image.Full>(inspectEsp32Image(merged(0x12000)))
    }

    @Test
    fun otherFilesAreRefused() {
        assertNull(inspectEsp32Image(ByteArray(64)))
        assertNull(inspectEsp32Image(ByteArray(0)))
    }
}
