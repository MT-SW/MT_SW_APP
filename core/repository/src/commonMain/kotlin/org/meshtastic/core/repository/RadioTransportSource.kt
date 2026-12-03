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
package org.meshtastic.core.repository

import org.meshtastic.sdk.RadioTransport
import org.meshtastic.sdk.TransportIdentity

/**
 * Builds the bare SDK transport of a saved device address. The connection pool owns what this returns, so one device
 * has one connection whether it is shown in the app or collected in the background.
 */
fun interface RadioTransportSource {
    /** A new, not yet connected transport for [address], or null when this platform cannot open it. */
    fun transportFor(address: String): RadioTransport?

    /**
     * Waits, without a time limit, until a quiet (background) connection to [address] can be made. Platforms where the
     * system holds a pending connection by itself override this; elsewhere it returns at once.
     */
    suspend fun awaitBackgroundReady(address: String) {}
}

/** The one connection per device: what the app view uses instead of a transport of its own. */
interface SharedRadioTransports {
    fun foreground(address: String, identity: TransportIdentity): SharedForegroundTransport

    /**
     * Hears every frame of the shown device exactly as the radio sent it (bare protobuf), including the packets the SDK
     * does not pass on. One tap per [key]; setting it again replaces it.
     */
    fun setFrameTap(key: String, tap: (address: String, payload: ByteArray) -> Unit)
}

/** The app view's side of a shared connection. */
interface SharedForegroundTransport : RadioTransport {
    /** Call before disconnecting for a switch of device: the connection then stays open for the background. */
    fun handOverOnDisconnect()
}
