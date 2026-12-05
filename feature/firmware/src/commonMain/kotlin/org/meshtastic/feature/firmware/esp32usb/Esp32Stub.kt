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

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okio.ByteString.Companion.decodeBase64
import org.meshtastic.core.resources.Res

/**
 * Espressif's flasher stub (esp-flasher-stub 2.0.0, Apache-2.0 OR MIT, Copyright Espressif Systems), shipped unchanged
 * in `files/esp32stub`.
 */
internal class Esp32Stub(
    val entry: Long,
    val text: ByteArray,
    val textStart: Long,
    val data: ByteArray,
    val dataStart: Long,
)

@Serializable
private data class StubJson(
    val entry: Long,
    val text: String,
    @SerialName("text_start") val textStart: Long,
    val data: String = "",
    @SerialName("data_start") val dataStart: Long = 0,
)

private val STUB_NAMES =
    mapOf(
        0 to "esp32",
        2 to "esp32s2",
        5 to "esp32c3",
        9 to "esp32s3",
        12 to "esp32c2",
        13 to "esp32c6",
        16 to "esp32h2",
    )

private val stubJson = Json { ignoreUnknownKeys = true }

/** The stub for [chipId], or null when none is shipped for it. */
internal suspend fun loadEsp32Stub(chipId: Int): Esp32Stub? {
    val name = STUB_NAMES[chipId] ?: return null
    val json = stubJson.decodeFromString<StubJson>(Res.readBytes("files/esp32stub/$name.json").decodeToString())
    return Esp32Stub(
        entry = json.entry,
        text = requireNotNull(json.text.decodeBase64()).toByteArray(),
        textStart = json.textStart,
        data = json.data.decodeBase64()?.toByteArray() ?: ByteArray(0),
        dataStart = json.dataStart,
    )
}
