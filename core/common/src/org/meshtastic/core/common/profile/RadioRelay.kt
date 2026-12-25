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
package org.meshtastic.core.common.profile

import kotlinx.coroutines.flow.Flow

/**
 * MT_SW: a separate window or tab never has a link to a device of its own. The main one keeps it, and the other talks to
 * the device through it over a channel on the same computer (or inside the same browser), so opening or closing a window
 * never breaks the link.
 */
interface RadioRelay {
    /** In the main window: the windows and tabs that ask for a device, one for each channel they open. */
    val clients: Flow<RelayClient>

    /** In a separate window: a channel to the main one, or null when the main one cannot be reached. */
    suspend fun connect(address: String): RelayConnection?
}

/** One end of a channel between two windows; a message is a kind byte ([RelayMessage]) and what goes with it. */
interface RelayConnection {
    /** Ends when the other end is gone. Collected once. */
    val incoming: Flow<ByteArray>

    suspend fun send(message: ByteArray)

    fun close()
}

class RelayClient(val profile: Int, val address: String, val connection: RelayConnection)

object RelayMessage {
    /** The other window wants the device's frames. */
    const val OPEN: Byte = 0

    /** The main window has the device open for it. */
    const val READY: Byte = 1

    /** A frame from or for the radio follows. */
    const val FRAME: Byte = 2

    /** The device was disconnected on purpose in the other window. */
    const val OFF: Byte = 3
}

/** Null on a phone, where there are no separate windows. */
object RadioRelayControls {
    var current: RadioRelay? = null
}
