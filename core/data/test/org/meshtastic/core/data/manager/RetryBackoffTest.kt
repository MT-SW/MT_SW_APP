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

private const val MINUTE = 60_000L

class RetryBackoffTest {
    private val backoff = RetryBackoff()

    @Test
    fun nothingIsSentWithoutAFailure() {
        backoff.packetHeard(0)
        assertFalse(backoff.isDue())
    }

    @Test
    fun theFirstSendWaitsForOnePacket() {
        backoff.failed(0)
        assertFalse(backoff.isDue())
        backoff.packetHeard(1)
        assertTrue(backoff.isDue())
    }

    @Test
    fun pausesGrowAndThenFivePacketsStartOver() {
        var now = 0L
        backoff.failed(now)
        backoff.packetHeard(now)
        backoff.sent()
        for (pause in listOf(5, 10, 15)) {
            backoff.failed(now)
            backoff.packetHeard(now + pause * MINUTE - 1)
            assertFalse(backoff.isDue())
            now += pause * MINUTE
            backoff.packetHeard(now)
            assertTrue(backoff.isDue())
            backoff.sent()
        }
        backoff.failed(now)
        repeat(RetryBackoff.PACKETS_AFTER_PAUSES - 1) { backoff.packetHeard(now) }
        assertFalse(backoff.isDue())
        backoff.packetHeard(now)
        assertTrue(backoff.isDue())
        backoff.sent()
        // A new round: the next pause is five minutes again.
        backoff.failed(now)
        backoff.packetHeard(now + 5 * MINUTE)
        assertTrue(backoff.isDue())
    }

    @Test
    fun successStartsOver() {
        backoff.failed(0)
        backoff.packetHeard(0)
        backoff.sent()
        backoff.reset()
        backoff.failed(0)
        backoff.packetHeard(1)
        assertTrue(backoff.isDue())
    }
}
