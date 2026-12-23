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
package org.meshtastic.core.data.manager

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class RetryBackoffTest {
    private val backoff = RetryBackoff()

    private fun assertSendsAfter(packets: Int) {
        backoff.failed()
        repeat(packets - 1) { backoff.packetHeard() }
        assertFalse(backoff.isDue())
        backoff.packetHeard()
        assertTrue(backoff.isDue())
        backoff.sent()
    }

    @Test
    fun nothingIsSentWithoutAFailure() {
        repeat(20) { backoff.packetHeard() }
        assertFalse(backoff.isDue())
    }

    @Test
    fun morePacketsAreNeededAfterEachFailure() {
        for (packets in listOf(2, 5, 10, 15, 15)) assertSendsAfter(packets)
    }

    @Test
    fun successStartsOver() {
        assertSendsAfter(2)
        assertSendsAfter(5)
        backoff.reset()
        assertSendsAfter(2)
    }
}
