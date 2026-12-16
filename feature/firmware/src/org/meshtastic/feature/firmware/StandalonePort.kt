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
internal fun standalonePortKey(address: String): String? =
    address.takeIf { it.startsWith(STANDALONE_PORT_PREFIX) }?.removePrefix(STANDALONE_PORT_PREFIX)

/** Marks the address of an update of a device found in its Bluetooth update mode, with no connection to it. */
internal const val STANDALONE_DFU_PREFIX = "standalone-dfu:"

/**
 * Marks the address of an update of a device that works as usual, picked over Bluetooth: no connection to the app, the
 * update mode is started over Bluetooth straight from here.
 */
internal const val STANDALONE_BLE_PREFIX = "standalone-ble:"

/** The Bluetooth address inside a standalone address (update mode or working device); null otherwise. */
internal fun standaloneDfuAddress(address: String): String? =
    address.takeIf { it.startsWith(STANDALONE_DFU_PREFIX) }?.removePrefix(STANDALONE_DFU_PREFIX)
        ?: address.takeIf { it.startsWith(STANDALONE_BLE_PREFIX) }?.removePrefix(STANDALONE_BLE_PREFIX)

/** True when the standalone [address] is one of a device already waiting in its update mode. */
internal fun standaloneInUpdateMode(address: String): Boolean = address.startsWith(STANDALONE_DFU_PREFIX)

private const val MAC_PARTS = 6
private const val HEX = 16
private const val BYTE = 0xFF
private const val MIN_BRAND_LENGTH = 3

/**
 * The address the device has when it runs its application: its update mode advertises from that address plus one in the
 * last byte (see `NordicDfu.bootloaderAddress`), so this takes one away. Unchanged when it is not a six-part MAC.
 */
@Suppress("ReturnCount")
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
    /** The board is not on the model list: home-made or other. */
    val diy: Boolean = false,
    val releases: List<FirmwareRelease> = emptyList(),
    val release: FirmwareRelease? = null,
    val loading: Boolean = false,
)

private val BRAND_ALIASES: List<Pair<Regex, String>> =
    listOf(
        Regex("^(lilygo|t-echo|t-beam|t-deck|t-watch|ttgo|t3s3|t-lora)", RegexOption.IGNORE_CASE) to "LILYGO",
        Regex("^rak", RegexOption.IGNORE_CASE) to "RAK",
        Regex("^heltec", RegexOption.IGNORE_CASE) to "Heltec",
        Regex("^(seeed|xiao|wio|sensecap)", RegexOption.IGNORE_CASE) to "Seeed",
        Regex("^(thinknode|crowpanel|elecrow)", RegexOption.IGNORE_CASE) to "Elecrow",
        Regex("^(m5|cardputer)", RegexOption.IGNORE_CASE) to "M5Stack",
        Regex("^(raspberry|pi |pico|rp2040)", RegexOption.IGNORE_CASE) to "Raspberry Pi",
        Regex("^(nano g|station g)", RegexOption.IGNORE_CASE) to "B&Q Consulting",
    )

/** The maker of a board, read from its name, so a long list can be shown under the makers. */
@Suppress("ReturnCount")
internal fun deviceBrand(displayName: String): String {
    val name = displayName.trim()
    if (name.isEmpty()) return OTHER_BRAND
    BRAND_ALIASES.firstOrNull { it.first.containsMatchIn(name) }
        ?.let {
            return it.second
        }
    val first = name.substringBefore(' ')
    return if (first.length >= MIN_BRAND_LENGTH && first.any { it.isLetter() }) first else OTHER_BRAND
}

internal const val OTHER_BRAND = "—"

/** The models under their makers: makers by name, the models of one maker by name, the unnamed last. */
internal fun groupModelsByBrand(models: List<DeviceHardware>): List<Pair<String, List<DeviceHardware>>> = models
    .groupBy { deviceBrand(it.displayName.ifBlank { it.platformioTarget }) }
    .map { (brand, list) -> brand to list.sortedBy { it.displayName.lowercase() } }
    .sortedWith(compareBy({ it.first == OTHER_BRAND }, { it.first.lowercase() }))

/** The series of a firmware version: "2.8" for "v2.8.3.abc123", the whole text when it has no such shape. */
internal fun releaseSeries(id: String): String {
    val parts = id.removePrefix("v").split('.')
    return if (parts.size >= 2 && parts[0].all { it.isDigit() } && parts[1].all { it.isDigit() }) {
        parts[0] + "." + parts[1]
    } else {
        id.removePrefix("v")
    }
}

/** The versions under their series, in the order given (the list comes newest first), each series once. */
internal fun groupReleasesBySeries(releases: List<FirmwareRelease>): List<Pair<String, List<FirmwareRelease>>> =
    releases.groupBy { releaseSeries(it.id) }.toList()
