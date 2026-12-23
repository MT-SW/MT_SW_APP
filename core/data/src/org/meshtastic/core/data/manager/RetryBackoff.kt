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
 * and only then reports the failure. After a failure packets from the mesh are waited for, 2 the first time, then 5,
 * 10 and 15 after each further failure, and 15 from then on. Success starts over.
 */
internal class RetryBackoff {
    /** Sends made since the last success. */
    private var step = 0
    private var waiting = false
    private var heard = 0

    /** The failure has been noticed; called again while it lasts, it changes nothing. */
    fun failed() {
        if (!waiting) {
            waiting = true
            heard = 0
        }
    }

    /** A packet of someone else received by radio. */
    fun packetHeard() {
        if (waiting) heard++
    }

    fun isDue(): Boolean = waiting && heard >= PACKETS_NEEDED[step]

    fun sent() {
        step = (step + 1).coerceAtMost(PACKETS_NEEDED.lastIndex)
        waiting = false
        heard = 0
    }

    fun reset() {
        step = 0
        waiting = false
        heard = 0
    }

    companion object {
        /** The packets to hear before each send; the last number stays for all further ones. */
        val PACKETS_NEEDED = listOf(2, 5, 10, 15)
    }
}
