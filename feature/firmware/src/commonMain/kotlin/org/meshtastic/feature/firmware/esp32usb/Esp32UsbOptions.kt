/*
 * Copyright (c) 2026 MT_SW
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
package org.meshtastic.feature.firmware.esp32usb

import kotlinx.coroutines.flow.MutableStateFlow

/** Choices for one USB update. Kept in memory only and cleared after every run, so nothing risky stays switched on. */
internal data class Esp32UsbOptions(
    val allowMerged: Boolean = false,
    val advanced: Boolean = false,
    val address: String = "",
) {
    companion object {
        val current = MutableStateFlow(Esp32UsbOptions())
    }
}

private const val FLASH_SECTOR = 0x1000L
private const val MAX_FLASH = 0x4000000L

/** Reads "0x10000" or "65536"; null unless it is a sector boundary inside the largest supported flash. */
internal fun parseFlashAddress(text: String): Long? {
    val trimmed = text.trim()
    val value =
        if (trimmed.startsWith("0x", ignoreCase = true)) {
            trimmed.drop(2).toLongOrNull(16)
        } else {
            trimmed.toLongOrNull()
        }
    return value?.takeIf { it >= 0 && it < MAX_FLASH && it % FLASH_SECTOR == 0L }
}
