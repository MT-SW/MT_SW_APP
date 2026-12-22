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
package org.meshtastic.core.common.log

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class LogSanitizerTest {
    @Test
    fun removesWhatIdentifiesAPersonOrARadio() {
        val line =
            "to 192.168.1.20 AA:BB:CC:DD:EE:FF node !a1b2c3d4 at 50.87031,20.62752 name \"Jan Kowalski\" " +
                "mail jan@example.com key 1PG7OiApB1nwvP+rz05pAQ== num 3735928559 hex 0xdeadbeef id 9f8e7d6c"
        val clean = LogSanitizer.sanitize(line)
        listOf(
            "192.168",
            "AA:BB",
            "a1b2c3d4",
            "50.87",
            "Kowalski",
            "example.com",
            "1PG7",
            "3735928559",
            "deadbeef",
            "9f8e7d6c",
        )
            .forEach {
                assertFalse(it in clean, "$it left in: $clean")
            }
    }

    @Test
    fun keepsAnOrdinaryLine() {
        val line = "HTTP radio read failed (3): TimeoutCancellationException"
        assertEquals(line, LogSanitizer.sanitize(line))
    }
}
