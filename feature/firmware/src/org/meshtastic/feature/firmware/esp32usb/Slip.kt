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

/** SLIP framing used by the ESP32 serial bootloader. */
internal object Slip {
    const val END: Byte = 0xC0.toByte()
    private const val ESC: Byte = 0xDB.toByte()
    private const val ESC_END: Byte = 0xDC.toByte()
    private const val ESC_ESC: Byte = 0xDD.toByte()

    fun encode(payload: ByteArray): ByteArray {
        val out = ArrayList<Byte>(payload.size + 2)
        out.add(END)
        for (b in payload) {
            when (b) {
                END -> {
                    out.add(ESC)
                    out.add(ESC_END)
                }

                ESC -> {
                    out.add(ESC)
                    out.add(ESC_ESC)
                }

                else -> out.add(b)
            }
        }
        out.add(END)
        return out.toByteArray()
    }

    /** [body] is a frame without its delimiters. */
    fun decode(body: ByteArray): ByteArray {
        val out = ArrayList<Byte>(body.size)
        var escaped = false
        for (b in body) {
            if (escaped) {
                out.add(if (b == ESC_END) END else ESC)
                escaped = false
            } else if (b == ESC) {
                escaped = true
            } else {
                out.add(b)
            }
        }
        return out.toByteArray()
    }
}
