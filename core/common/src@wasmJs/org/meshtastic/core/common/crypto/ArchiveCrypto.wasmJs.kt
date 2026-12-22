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

import okio.ByteString.Companion.toByteString
import org.khronos.webgl.Uint8Array
import org.meshtastic.core.common.util.copyBytes

// The browser's own crypto (WebCrypto) only answers asynchronously, while these calls are not suspending, so the
// derivation is computed here with okio's HMAC.

private const val MAX_RANDOM_CHUNK = 65_536

/** PBKDF2 with HMAC-SHA256 (RFC 8018). */
actual fun pbkdf2Sha256(password: ByteArray, salt: ByteArray, iterations: Int, keyBytes: Int): ByteArray {
    // HMAC pads a short key with zeros, so an empty password and a single zero byte give the same result.
    val key = (if (password.isEmpty()) ByteArray(1) else password).toByteString()
    val out = ByteArray(keyBytes)
    var block = 1
    var offset = 0
    while (offset < keyBytes) {
        val index =
            byteArrayOf((block ushr 24).toByte(), (block ushr 16).toByte(), (block ushr 8).toByte(), block.toByte())
        var u = (salt + index).toByteString().hmacSha256(key)
        val sum = u.toByteArray()
        repeat(iterations - 1) {
            u = u.hmacSha256(key)
            for (i in sum.indices) sum[i] = (sum[i].toInt() xor u[i].toInt()).toByte()
        }
        val count = minOf(sum.size, keyBytes - offset)
        sum.copyInto(out, offset, 0, count)
        offset += count
        block++
    }
    return out
}

actual fun secureRandomBytes(size: Int): ByteArray {
    val out = ByteArray(size)
    var offset = 0
    while (offset < size) {
        val chunk = Uint8Array(minOf(MAX_RANDOM_CHUNK, size - offset))
        fillRandom(chunk)
        val bytes = chunk.copyBytes()
        bytes.copyInto(out, offset)
        offset += bytes.size
    }
    return out
}

private fun fillRandom(target: Uint8Array) {
    js("crypto.getRandomValues(target)")
}
