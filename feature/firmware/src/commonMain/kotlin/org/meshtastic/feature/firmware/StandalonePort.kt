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

import org.meshtastic.core.model.DeviceHardware
import org.meshtastic.core.model.FirmwareRelease

/**
 * Marks the address of an update that has no connected device: the user picked a serial port by hand. What follows the
 * prefix is the port key the system gave (a COM port, a device path or a USB device).
 */
internal const val STANDALONE_PORT_PREFIX = "standalone-port:"

/** The port key inside a standalone [address], or null when [address] belongs to a connected device. */
internal fun standalonePortKey(address: String): String? = address.takeIf { it.startsWith(STANDALONE_PORT_PREFIX) }
    ?.removePrefix(STANDALONE_PORT_PREFIX)

/** Marks the address of an update of a device found in its Bluetooth update mode, with no connection to it. */
internal const val STANDALONE_DFU_PREFIX = "standalone-dfu:"

/** The address the device advertises from in its update mode, inside a standalone address; null otherwise. */
internal fun standaloneDfuAddress(address: String): String? = address.takeIf { it.startsWith(STANDALONE_DFU_PREFIX) }
    ?.removePrefix(STANDALONE_DFU_PREFIX)

private const val MAC_PARTS = 6
private const val HEX = 16
private const val BYTE = 0xFF

/**
 * The address the device has when it runs its application: its update mode advertises from that address plus one in
 * the last byte (see `NordicDfu.bootloaderAddress`), so this takes one away. Unchanged when it is not a six-part MAC.
 */
internal fun applicationAddressOf(bootloaderAddress: String): String {
    val parts = bootloaderAddress.split(":")
    if (parts.size != MAC_PARTS) return bootloaderAddress
    val last = parts[MAC_PARTS - 1].toIntOrNull(HEX) ?: return bootloaderAddress
    val decremented = ((last - 1) and BYTE).toString(HEX).uppercase().padStart(2, '0')
    return parts.take(MAC_PARTS - 1).joinToString(":") + ":" + decremented
}

/**
 * What the user picks for a device that is not connected: its [model] from the catalogue and a [release] of a channel,
 * so that nothing but the cable is needed (the web flasher does the same in a browser).
 */
data class StandaloneChoice(
    val models: List<DeviceHardware> = emptyList(),
    val model: DeviceHardware? = null,
    val releases: List<FirmwareRelease> = emptyList(),
    val release: FirmwareRelease? = null,
    val loading: Boolean = false,
)
