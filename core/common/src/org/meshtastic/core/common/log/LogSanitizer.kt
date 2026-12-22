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
package org.meshtastic.core.common.log

/**
 * Removes what could identify a person or a radio from a log line before it leaves the device: addresses, node ids,
 * keys, coordinates, e-mail addresses, long numbers and quoted text (names and message contents are logged quoted).
 */
object LogSanitizer {
    private val RULES =
        listOf(
            Regex("""[\w.+-]+@[\w-]+\.[\w.-]+""") to "<email>",
            Regex("""(?i)\b(?:[0-9a-f]{2}[:-]){5}[0-9a-f]{2}\b""") to "<mac>",
            Regex("""\b(?:\d{1,3}\.){3}\d{1,3}\b""") to "<ip>",
            Regex("""(?i)\b(?:[0-9a-f]{1,4}:){4,7}[0-9a-f]{1,4}\b""") to "<ip>",
            Regex("""(?i)\b[0-9a-f]{0,4}::[0-9a-f:]*[0-9a-f]\b""") to "<ip>",
            Regex("""(?i)\b(wss?|https?)://[^\s/]+[^\s]*""") to "$1://<host>",
            Regex("""![0-9a-fA-F]{8}\b""") to "!<node>",
            // Node and device numbers written without the "!": 0x1a2b3c4d or a1b2c3d4.
            Regex("""\b0x[0-9a-fA-F]{6,}\b""") to "<id>",
            Regex("""\b(?=[0-9a-f]*\d)(?=\d*[a-f])[0-9a-f]{8}\b""") to "<id>",
            Regex(""""[^"\n]*"|'[^'\n]*'|„[^”\n]*”""") to "<text>",
            Regex("""-?\d{1,3}\.\d{4,}""") to "<coord>",
            Regex("""(?<![\w/+=])(?=[A-Za-z0-9+/_-]*\d)[A-Za-z0-9+/_-]{16,}={0,2}""") to "<key>",
            Regex("""\b\d{7,}\b""") to "<number>",
        )

    fun sanitize(line: String): String = RULES.fold(line) { text, (pattern, replacement) ->
        pattern.replace(text, replacement)
    }
}
