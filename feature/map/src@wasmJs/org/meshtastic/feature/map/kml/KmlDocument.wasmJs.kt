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
package org.meshtastic.feature.map.kml

import co.touchlab.kermit.Logger
import org.meshtastic.feature.map.layers.isKmzArchive

/** The most a single KML entry may grow to when unpacked. */
private const val MAX_KML_BYTES = 32L * 1024 * 1024

actual fun readKmlDocument(bytes: ByteArray): String? {
    if (!bytes.isKmzArchive()) return bytes.decodeToString()
    return guarded {
        val entry = zipEntries(bytes).firstOrNull { it.name.endsWith(".kml", ignoreCase = true) }
        entry?.let { unzip(bytes, it, MAX_KML_BYTES)?.decodeToString() }
    }
}

actual fun readKmlArchiveImages(bytes: ByteArray, hrefs: Set<String>, budgetBytes: Long): Map<String, ByteArray> {
    if (!bytes.isKmzArchive()) return emptyMap()
    return guarded {
        val images = mutableMapOf<String, ByteArray>()
        var left = budgetBytes
        for (entry in zipEntries(bytes)) {
            if (entry.name !in hrefs) continue
            val data = unzip(bytes, entry, left) ?: break
            left -= data.size
            images[entry.name] = data
        }
        images
    }
        .orEmpty()
}

private fun <T> guarded(block: () -> T): T? = try {
    block()
} catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
    Logger.w { "KMZ: the archive could not be read: ${e::class.simpleName}" }
    null
}
