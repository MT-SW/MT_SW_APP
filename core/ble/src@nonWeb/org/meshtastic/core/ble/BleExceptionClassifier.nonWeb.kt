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
package org.meshtastic.core.ble

import org.meshtastic.core.model.TransportFailureKind

/**
 * Failures arrive as typed Kable or platform exceptions, so the message is read only for the two desktop (btleplug)
 * refusals that carry no type of their own: BlueZ on Linux answers an unpaired radio with "Not paired", and Windows
 * (WinRT) fails the first protected read of an unpaired radio with "Windows UWP threw error on read". Both mean the
 * radio has to be paired in the system first.
 */
internal actual fun Throwable.platformMessageFailureKind(): TransportFailureKind? {
    val text = message ?: return null
    return if (DESKTOP_PAIRING_MESSAGES.any { it in text }) TransportFailureKind.PairingRequired else null
}

private val DESKTOP_PAIRING_MESSAGES = listOf("Not paired", "Windows UWP threw error on read")
