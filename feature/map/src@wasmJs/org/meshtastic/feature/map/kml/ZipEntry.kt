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

package org.meshtastic.feature.map.kml

// A small synchronous ZIP reader for KMZ: a browser only unpacks asynchronously, and layers are read at once.
// The unpacking follows the DEFLATE format description (RFC 1951).

internal class ZipEntry(val name: String, val method: Int, val start: Int, val packed: Int, val size: Long)

private fun ByteArray.le16(at: Int): Int = (this[at].toInt() and 0xFF) or ((this[at + 1].toInt() and 0xFF) shl 8)

private fun ByteArray.le32(at: Int): Long = le16(at).toLong() or (le16(at + 2).toLong() shl 16)

/** The entries listed in the archive's central directory. */
internal fun zipEntries(zip: ByteArray): List<ZipEntry> {
    var end = zip.size - 22
    while (end >= 0 && zip.le32(end) != 0x06054B50L) end--
    check(end >= 0) { "Not a ZIP archive" }
    val count = zip.le16(end + 10)
    var at = zip.le32(end + 16).toInt()
    return List(count) {
        check(zip.le32(at) == 0x02014B50L) { "Damaged ZIP directory" }
        val nameLength = zip.le16(at + 28)
        val local = zip.le32(at + 42).toInt()
        val entry =
            ZipEntry(
                name = zip.decodeToString(at + 46, at + 46 + nameLength),
                method = zip.le16(at + 10),
                start = local + 30 + zip.le16(local + 26) + zip.le16(local + 28),
                packed = zip.le32(at + 20).toInt(),
                size = zip.le32(at + 24),
            )
        at += 46 + nameLength + zip.le16(at + 30) + zip.le16(at + 32)
        entry
    }
}

/** The content of [entry], or null when it is larger than [limit] or packed in a way that is not read here. */
internal fun unzip(zip: ByteArray, entry: ZipEntry, limit: Long): ByteArray? {
    if (entry.size > limit) return null
    return when (entry.method) {
        0 -> zip.copyOfRange(entry.start, entry.start + entry.packed)
        8 -> Inflater(zip, entry.start, ByteArray(entry.size.toInt())).run()
        else -> null
    }
}

private class Huffman(lengths: IntArray) {
    private val counts = IntArray(16)
    private val symbols = IntArray(lengths.size)

    init {
        for (length in lengths) counts[length]++
        counts[0] = 0
        val offsets = IntArray(16)
        for (i in 1 until 16) offsets[i] = offsets[i - 1] + counts[i - 1]
        for ((symbol, length) in lengths.withIndex()) if (length != 0) symbols[offsets[length]++] = symbol
    }

    fun decode(bit: () -> Int): Int {
        var code = 0
        var first = 0
        var index = 0
        for (length in 1 until 16) {
            code = code or bit()
            val count = counts[length]
            if (code - first < count) return symbols[index + code - first]
            index += count
            first = (first + count) shl 1
            code = code shl 1
        }
        error("Bad code")
    }
}

private val LENGTH_BASE =
    intArrayOf(
        3,
        4,
        5,
        6,
        7,
        8,
        9,
        10,
        11,
        13,
        15,
        17,
        19,
        23,
        27,
        31,
        35,
        43,
        51,
        59,
        67,
        83,
        99,
        115,
        131,
        163,
        195,
        227,
        258,
    )
private val LENGTH_EXTRA =
    intArrayOf(0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 0)
private val DISTANCE_BASE =
    intArrayOf(
        1,
        2,
        3,
        4,
        5,
        7,
        9,
        13,
        17,
        25,
        33,
        49,
        65,
        97,
        129,
        193,
        257,
        385,
        513,
        769,
        1025,
        1537,
        2049,
        3073,
        4097,
        6145,
        8193,
        12289,
        16385,
        24577,
    )
private val DISTANCE_EXTRA =
    intArrayOf(0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9, 10, 10, 11, 11, 12, 12, 13, 13)
private val CODE_ORDER = intArrayOf(16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15)

private class Inflater(private val data: ByteArray, private var at: Int, private val out: ByteArray) {
    private var buffer = 0
    private var bits = 0
    private var size = 0

    private fun bit(): Int {
        if (bits == 0) {
            buffer = data[at++].toInt() and 0xFF
            bits = 8
        }
        val value = buffer and 1
        buffer = buffer shr 1
        bits--
        return value
    }

    private fun bits(count: Int): Int {
        var value = 0
        for (i in 0 until count) value = value or (bit() shl i)
        return value
    }

    fun run(): ByteArray {
        do {
            val last = bit() == 1
            when (bits(2)) {
                0 -> stored()
                1 -> block(fixedLiterals(), Huffman(IntArray(30) { 5 }))
                2 -> dynamic()
                else -> error("Bad block")
            }
        } while (!last)
        check(size == out.size) { "Short entry" }
        return out
    }

    private fun stored() {
        bits = 0
        val length = data.le16(at)
        at += 4
        data.copyInto(out, size, at, at + length)
        at += length
        size += length
    }

    private fun fixedLiterals() = Huffman(
        IntArray(288) {
            when {
                it < 144 -> 8
                it < 256 -> 9
                it < 280 -> 7
                else -> 8
            }
        },
    )

    private fun dynamic() {
        val literals = bits(5) + 257
        val distances = bits(5) + 1
        val codes = bits(4) + 4
        val codeLengths = IntArray(19)
        for (i in 0 until codes) codeLengths[CODE_ORDER[i]] = bits(3)
        val table = Huffman(codeLengths)
        val lengths = IntArray(literals + distances)
        var i = 0
        while (i < lengths.size) {
            val symbol = table.decode(::bit)
            if (symbol < 16) {
                lengths[i++] = symbol
                continue
            }
            val value = if (symbol == 16) lengths[i - 1] else 0
            val repeat =
                when (symbol) {
                    16 -> 3 + bits(2)
                    17 -> 3 + bits(3)
                    else -> 11 + bits(7)
                }
            for (n in 0 until repeat) lengths[i++] = value
        }
        block(Huffman(lengths.copyOfRange(0, literals)), Huffman(lengths.copyOfRange(literals, lengths.size)))
    }

    private fun block(literals: Huffman, distances: Huffman) {
        while (true) {
            val symbol = literals.decode(::bit)
            if (symbol == 256) return
            if (symbol < 256) {
                out[size++] = symbol.toByte()
                continue
            }
            val index = symbol - 257
            var length = LENGTH_BASE[index] + bits(LENGTH_EXTRA[index])
            val code = distances.decode(::bit)
            val distance = DISTANCE_BASE[code] + bits(DISTANCE_EXTRA[code])
            // Byte by byte: a copy may overlap what it is writing.
            while (length-- > 0) {
                out[size] = out[size - distance]
                size++
            }
        }
    }
}
