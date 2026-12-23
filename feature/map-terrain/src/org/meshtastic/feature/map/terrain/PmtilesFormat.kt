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
@file:Suppress("MagicNumber", "ReturnCount")

package org.meshtastic.feature.map.terrain

// The parts of the PMTiles v3 format that the readers written here (iPhone/iPad and the browser) share.

internal const val PMTILES_HEADER_BYTES = 127L
internal const val PMTILES_MAX_DEPTH = 4
private const val COMPRESSION_GZIP = 2

internal class PmtilesHeader(
    val rootOffset: Long,
    val rootLength: Long,
    val leafOffset: Long,
    val tileDataOffset: Long,
    val internalGzip: Boolean,
    val tileGzip: Boolean,
)

internal class PmtilesEntry(val tileId: Long, val offset: Long, val length: Long, val runLength: Long)

internal fun parsePmtilesHeader(b: ByteArray): PmtilesHeader {
    check(b.size >= PMTILES_HEADER_BYTES && b[0] == 'P'.code.toByte() && b[1] == 'M'.code.toByte()) {
        "PMTiles: bad header"
    }
    return PmtilesHeader(
        rootOffset = le64(b, 8),
        rootLength = le64(b, 16),
        leafOffset = le64(b, 40),
        tileDataOffset = le64(b, 56),
        internalGzip = b[97].toInt() == COMPRESSION_GZIP,
        tileGzip = b[98].toInt() == COMPRESSION_GZIP,
    )
}

internal fun parsePmtilesDirectory(data: ByteArray): List<PmtilesEntry> {
    var pos = 0

    fun varint(): Long {
        var result = 0L
        var shift = 0
        while (true) {
            val byte = data[pos++].toInt() and 0xFF
            result = result or ((byte and 0x7F).toLong() shl shift)
            if (byte and 0x80 == 0) return result
            shift += 7
        }
    }
    val count = varint().toInt()
    val ids = LongArray(count)
    var last = 0L
    for (i in 0 until count) {
        last += varint()
        ids[i] = last
    }
    val runs = LongArray(count) { varint() }
    val lengths = LongArray(count) { varint() }
    val entries = ArrayList<PmtilesEntry>(count)
    var prevEnd = 0L
    for (i in 0 until count) {
        val raw = varint()
        val offset = if (raw == 0L && i > 0) prevEnd else raw - 1
        entries.add(PmtilesEntry(ids[i], offset, lengths[i], runs[i]))
        prevEnd = offset + lengths[i]
    }
    return entries
}

internal fun findPmtilesEntry(entries: List<PmtilesEntry>, id: Long): PmtilesEntry? {
    var m = 0
    var n = entries.size - 1
    while (m <= n) {
        val k = (n + m) ushr 1
        val c = id - entries[k].tileId
        if (c > 0) {
            m = k + 1
        } else if (c < 0) {
            n = k - 1
        } else {
            return entries[k]
        }
    }
    if (n >= 0) {
        val e = entries[n]
        if (e.runLength == 0L || id - e.tileId < e.runLength) return e
    }
    return null
}

/** Hilbert-curve tile id, as the PMTiles v3 spec defines it. */
internal fun pmtilesTileId(zoom: Int, x: Int, y: Int): Long {
    var acc = 0L
    for (z in 0 until zoom) acc += 1L shl (2 * z)
    val n = 1L shl zoom
    var tx = x.toLong()
    var ty = y.toLong()
    var d = 0L
    var s = n / 2
    while (s > 0) {
        val rx = if (tx and s > 0) 1L else 0L
        val ry = if (ty and s > 0) 1L else 0L
        d += s * s * ((3 * rx) xor ry)
        if (ry == 0L) {
            if (rx == 1L) {
                tx = n - 1 - tx
                ty = n - 1 - ty
            }
            val t = tx
            tx = ty
            ty = t
        }
        s /= 2
    }
    return acc + d
}

private fun le64(b: ByteArray, at: Int): Long {
    var v = 0L
    for (i in 7 downTo 0) v = (v shl 8) or (b[at + i].toLong() and 0xFF)
    return v
}
