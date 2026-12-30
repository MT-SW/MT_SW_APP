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
package org.meshtastic.core.data.repository

import org.meshtastic.proto.HardwareModel
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class ExtraDeviceHardwareTest {
    @Test
    fun `finds a board by its own model number`() {
        assertEquals("chatter2", extraDeviceHardware(HardwareModel.CHATTER_2.value, null)?.platformioTarget)
    }

    @Test
    fun `finds a board reporting PRIVATE_HW only by its target`() {
        val privateHw = HardwareModel.PRIVATE_HW.value
        assertEquals("thinknode_g3", extraDeviceHardware(privateHw, "thinknode_g3")?.platformioTarget)
        assertNull(extraDeviceHardware(privateHw, null))
        assertNull(extraDeviceHardware(privateHw, "some-own-board"))
    }

    @Test
    fun `every extra board has what the updater needs`() {
        EXTRA_DEVICE_HARDWARE.forEach {
            val known = it.architecture.startsWith("esp32") || it.architecture == "nrf52840"
            assertEquals(true, it.platformioTarget.isNotBlank() && known)
        }
    }

    @Test
    fun `no target is listed twice`() {
        val targets = EXTRA_DEVICE_HARDWARE.map { it.platformioTarget }
        assertEquals(targets.distinct(), targets)
    }

    @Test
    fun `finds an added board by the target the radio reports`() {
        val model = HardwareModel.RADIOMASTER_900_BANDIT_NANO.value
        val target = "radiomaster_900_bandit_micro"
        assertEquals(target, extraDeviceHardware(model, target)?.platformioTarget)
    }
}
