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

/**
 * Builds the bare SDK transport of a saved device address. The connection pool owns what this returns, so one device
 * has one connection whether it is shown in the app or collected in the background.
 */
fun interface RadioTransportSource {
    /** A new, not yet connected transport for [address], or null when this platform cannot open it. */
    fun transportFor(address: String): RadioTransport?
}
