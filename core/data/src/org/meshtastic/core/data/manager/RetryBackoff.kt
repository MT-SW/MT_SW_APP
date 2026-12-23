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

/**
 * When a message that did not get out is sent once more. One send is one ordinary send: the radio makes its own tries
 * and only then reports the failure. After a failure a packet from the mesh is waited for; after the next failures a
 * pause of 5, 10 and 15 minutes comes first; after that only [PACKETS_AFTER_PAUSES] packets start over. Success starts
 * over too.
 */
internal class RetryBackoff {
    /** Sends made in this round. */
    private var step = 0
    private var failedAt: Long? = null
    private var heard = 0

    /** The failure has been noticed; called again while it lasts, it changes nothing. */
    fun failed(now: Long) {
        if (failedAt == null) {
            failedAt = now
            heard = 0
        }
    }

    /** A packet of someone else received by radio. Packets during a pause do not count. */
    fun packetHeard(now: Long) {
        val since = failedAt ?: return
        if (now - since >= PAUSES_MS.getOrElse(step) { 0L }) heard++
    }

    fun isDue(): Boolean = failedAt != null && heard >= if (step < PAUSES_MS.size) 1 else PACKETS_AFTER_PAUSES

    fun sent() {
        step = if (step < PAUSES_MS.size) step + 1 else 1
        failedAt = null
        heard = 0
    }

    fun reset() {
        step = 0
        failedAt = null
        heard = 0
    }

    companion object {
        private const val MINUTE_MS = 60_000L

        /** The pause before each send of a round; the first one waits only for the mesh to be heard. */
        val PAUSES_MS = listOf(0L, 5 * MINUTE_MS, 10 * MINUTE_MS, 15 * MINUTE_MS)

        /** After the last pause this many packets must be heard before it all starts over. */
        const val PACKETS_AFTER_PAUSES = 5
    }
}
