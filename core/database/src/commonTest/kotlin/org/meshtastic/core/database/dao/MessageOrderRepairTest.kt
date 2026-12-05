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
package org.meshtastic.core.database.dao

import kotlin.test.Test
import kotlin.test.assertEquals

class MessageOrderRepairTest {
    @Test
    fun `messages saved at the same moment are put in the order of their shown time`() {
        val rows = listOf(OrderedMessage(1, 100_000, 50_000), OrderedMessage(2, 100_010, 10_000))

        assertEquals(mapOf(2L to 100_000L, 1L to 100_010L), repairedOrder(rows))
    }

    @Test
    fun `a message that came much later stays where it is`() {
        val rows = listOf(OrderedMessage(1, 100_000, 50_000), OrderedMessage(2, 200_000, 10_000))

        assertEquals(emptyMap(), repairedOrder(rows))
    }
}
