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
package org.meshtastic.feature.firmware

/**
 * Marks the address of an update that has no connected device: the user picked a serial port by hand. What follows the
 * prefix is the port key the system gave (a COM port, a device path or a USB device).
 */
internal const val STANDALONE_PORT_PREFIX = "standalone-port:"

/** The port key inside a standalone [address], or null when [address] belongs to a connected device. */
internal fun standalonePortKey(address: String): String? = address.takeIf { it.startsWith(STANDALONE_PORT_PREFIX) }
    ?.removePrefix(STANDALONE_PORT_PREFIX)
