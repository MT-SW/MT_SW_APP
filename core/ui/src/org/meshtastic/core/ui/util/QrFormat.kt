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
@file:Suppress("MagicNumber")

package org.meshtastic.core.ui.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import co.touchlab.kermit.Logger
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.getStringSuspend
import org.meshtastic.core.resources.qr_code_save_failed
import org.meshtastic.core.resources.qr_code_saved
import qrcode.QRCode
import qrcode.raw.ErrorCorrectionLevel

/** MT_SW: file formats a QR code can be saved in, the same on Android, desktop and iPhone/iPad. */
enum class QrFormat(val label: String, val extension: String, val mimeType: String) {
    PNG("PNG", "png", "image/png"),
    SVG("SVG", "svg", "image/svg+xml"),
}

private const val QUIET_ZONE = 4
private const val PNG_SCALE = 16

/** The dark modules of the QR code for [text], with the standard 4-module quiet zone around them. */
private class QrModules(val size: Int, private val dark: BooleanArray) {
    fun isDark(x: Int, y: Int): Boolean = dark[y * size + x]
}

private fun qrModules(text: String): QrModules {
    val raw = QRCode.ofSquares().withErrorCorrectionLevel(ErrorCorrectionLevel.HIGH).build(text).rawData
    val total = raw.size + QUIET_ZONE * 2
    val dark = BooleanArray(total * total)
    for (row in raw.indices) {
        for (col in raw.indices) {
            if (raw[row][col].dark) dark[(row + QUIET_ZONE) * total + col + QUIET_ZONE] = true
        }
    }
    return QrModules(total, dark)
}

/** The QR code for [text] as a scalable SVG: one path of squares, black on white. */
internal fun encodeQrSvg(text: String): ByteArray {
    val m = qrModules(text)
    val path = StringBuilder()
    for (y in 0 until m.size) for (x in 0 until m.size) if (m.isDark(x, y)) path.append("M$x,${y}h1v1h-1z")
    val svg =
        "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
            "<svg xmlns=\"http://www.w3.org/2000/svg\" viewBox=\"0 0 ${m.size} ${m.size}\" " +
            "width=\"${m.size * PNG_SCALE}\" height=\"${m.size * PNG_SCALE}\" shape-rendering=\"crispEdges\">" +
            "<rect width=\"${m.size}\" height=\"${m.size}\" fill=\"#fff\"/><path fill=\"#000\" d=\"$path\"/></svg>\n"
    return svg.encodeToByteArray()
}

/**
 * The QR code for [text] as a 1-bit PNG, written in pure Kotlin (stored deflate blocks), so every platform produces the
 * same file without a platform image encoder.
 */
internal fun encodeQrPng(text: String): ByteArray {
    val m = qrModules(text)
    val px = m.size * PNG_SCALE
    val rowBytes = (px + 7) / 8
    val raw = ByteArray((rowBytes + 1) * px) // filter byte 0 per row, bits: 1 = white
    for (y in 0 until px) {
        val base = y * (rowBytes + 1) + 1
        for (x in 0 until px) {
            if (!m.isDark(x / PNG_SCALE, y / PNG_SCALE)) {
                raw[base + x / 8] = (raw[base + x / 8].toInt() or (0x80 shr (x % 8))).toByte()
            }
        }
    }
    val out = ArrayList<Byte>(raw.size + 256)
    fun put(bytes: ByteArray) = bytes.forEach { out.add(it) }
    fun int(v: Int) = byteArrayOf((v ushr 24).toByte(), (v ushr 16).toByte(), (v ushr 8).toByte(), v.toByte())
    fun chunk(type: String, data: ByteArray) {
        put(int(data.size))
        val body = type.encodeToByteArray() + data
        put(body)
        put(int(crc32(body)))
    }
    put(byteArrayOf(0x89.toByte(), 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A))
    chunk("IHDR", int(px) + int(px) + byteArrayOf(1, 0, 0, 0, 0)) // 1-bit grayscale
    // zlib stream of stored blocks
    val z = ArrayList<Byte>(raw.size + 64)
    z.add(0x78.toByte())
    z.add(0x01.toByte())
    var pos = 0
    while (pos < raw.size) {
        val n = minOf(65535, raw.size - pos)
        z.add((if (pos + n >= raw.size) 1 else 0).toByte())
        z.add(n.toByte())
        z.add((n ushr 8).toByte())
        z.add(n.inv().toByte())
        z.add((n.inv() ushr 8).toByte())
        for (i in pos until pos + n) z.add(raw[i])
        pos += n
    }
    chunk("IDAT", z.toByteArray() + int(adler32(raw)))
    chunk("IEND", ByteArray(0))
    return out.toByteArray()
}

private fun crc32(data: ByteArray): Int {
    var c = -1
    for (b in data) {
        c = c xor (b.toInt() and 0xFF)
        repeat(8) { c = if (c and 1 != 0) (c ushr 1) xor 0xEDB88320.toInt() else c ushr 1 }
    }
    return c.inv()
}

private fun adler32(data: ByteArray): Int {
    var a = 1
    var b = 0
    for (v in data) {
        a = (a + (v.toInt() and 0xFF)) % 65521
        b = (b + a) % 65521
    }
    return (b shl 16) or a
}

/** The QR code for [text] in the chosen [format]. */
internal fun encodeQr(text: String, format: QrFormat): ByteArray = when (format) {
    QrFormat.PNG -> encodeQrPng(text)
    QrFormat.SVG -> encodeQrSvg(text)
}

/**
 * Returns a function that asks where to save the QR code of a text in the chosen format (file dialog or the system save
 * screen), then reports the result with a short message. Errors go to the log.
 */
@Composable
fun rememberSaveQrCode(): (text: String, format: QrFormat) -> Unit {
    var pending by remember { mutableStateOf<Pair<String, QrFormat>?>(null) }
    val showToast = rememberShowToast()
    val save =
        rememberFileExporter(
            content = { pending?.let { (text, format) -> encodeQr(text, format) } },
            onResult = { saved ->
                Logger.i { "QR code save finished: saved=$saved format=${pending?.second}" }
                showToast(getStringSuspend(if (saved) Res.string.qr_code_saved else Res.string.qr_code_save_failed))
            },
        )
    return remember(save) {
        { text, format ->
            Logger.i { "QR code save started: format=$format" }
            pending = text to format
            save("MT_SW-qr.${format.extension}", format.mimeType)
        }
    }
}
