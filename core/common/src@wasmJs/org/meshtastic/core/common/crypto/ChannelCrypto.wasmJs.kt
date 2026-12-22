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

package org.meshtastic.core.common.crypto

// AES (FIPS 197) written out here: the browser's WebCrypto only answers asynchronously, and counter mode needs just the
// block encryption.

private const val BLOCK = 16
private const val WORD = 4

private fun xtime(value: Int): Int = ((value shl 1) xor (if (value and 0x80 != 0) 0x1B else 0)) and 0xFF

/** The S-box, computed from the field inverse and the affine transform instead of being typed in as a table. */
private val sBox: IntArray by lazy {
    val box = IntArray(256)
    var p = 1
    var q = 1
    do {
        p = p xor xtime(p)
        q = q xor (q shl 1)
        q = q xor (q shl 2)
        q = q xor (q shl 4)
        q = q and 0xFF
        if (q and 0x80 != 0) q = q xor 0x09
        fun rotate(by: Int) = ((q shl by) or (q ushr (8 - by))) and 0xFF
        box[p] = q xor rotate(1) xor rotate(2) xor rotate(3) xor rotate(4) xor 0x63
    } while (p != 1)
    box[0] = 0x63
    box
}

private fun expandKey(key: ByteArray): IntArray {
    val keyWords = key.size / WORD
    val rounds = keyWords + 6
    val w = IntArray(BLOCK * (rounds + 1))
    for (i in key.indices) w[i] = key[i].toInt() and 0xFF
    var rcon = 1
    for (i in keyWords until WORD * (rounds + 1)) {
        val t = IntArray(WORD) { w[(i - 1) * WORD + it] }
        if (i % keyWords == 0) {
            val first = t[0]
            for (j in 0 until WORD - 1) t[j] = sBox[t[j + 1]]
            t[WORD - 1] = sBox[first]
            t[0] = t[0] xor rcon
            rcon = xtime(rcon)
        } else if (keyWords > 6 && i % keyWords == WORD) {
            for (j in 0 until WORD) t[j] = sBox[t[j]]
        }
        for (j in 0 until WORD) w[i * WORD + j] = w[(i - keyWords) * WORD + j] xor t[j]
    }
    return w
}

private fun encryptBlock(input: ByteArray, w: IntArray): IntArray {
    val rounds = w.size / BLOCK - 1
    var s = IntArray(BLOCK) { (input[it].toInt() and 0xFF) xor w[it] }
    for (round in 1..rounds) {
        // SubBytes and ShiftRows together: the state is stored column by column.
        val t = IntArray(BLOCK) { sBox[s[(it + WORD * (it % WORD)) % BLOCK]] }
        if (round < rounds) {
            for (c in 0 until BLOCK step WORD) {
                val a0 = t[c]
                val a1 = t[c + 1]
                val a2 = t[c + 2]
                val a3 = t[c + 3]
                val all = a0 xor a1 xor a2 xor a3
                t[c] = a0 xor all xor xtime(a0 xor a1)
                t[c + 1] = a1 xor all xor xtime(a1 xor a2)
                t[c + 2] = a2 xor all xor xtime(a2 xor a3)
                t[c + 3] = a3 xor all xor xtime(a3 xor a0)
            }
        }
        for (i in 0 until BLOCK) t[i] = t[i] xor w[round * BLOCK + i]
        s = t
    }
    return s
}

/** AES in counter mode, big-endian counter (the same operation both encrypts and decrypts). */
actual fun aesCtrTransform(key: ByteArray, counterBlock: ByteArray, data: ByteArray): ByteArray {
    require(key.size == 16 || key.size == 24 || key.size == 32) { "Unsupported AES key size: ${key.size}" }
    require(counterBlock.size == BLOCK) { "Counter block must be $BLOCK bytes" }
    val w = expandKey(key)
    val counter = counterBlock.copyOf()
    val out = ByteArray(data.size)
    var offset = 0
    while (offset < data.size) {
        val stream = encryptBlock(counter, w)
        for (i in 0 until minOf(BLOCK, data.size - offset)) {
            out[offset + i] = (data[offset + i].toInt() xor stream[i]).toByte()
        }
        offset += BLOCK
        for (i in BLOCK - 1 downTo 0) {
            counter[i]++
            if (counter[i] != 0.toByte()) break
        }
    }
    return out
}
