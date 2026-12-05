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

import co.touchlab.kermit.Logger
import kotlinx.coroutines.delay

/** Serial port as the bootloader needs it. Implemented per platform. */
interface Esp32SerialPort {
    suspend fun write(data: ByteArray)

    /** Returns whatever arrived within [timeoutMs]; empty when nothing did. */
    suspend fun read(timeoutMs: Long): ByteArray

    suspend fun setControlLines(dtr: Boolean, rts: Boolean)

    suspend fun setBaudRate(baud: Int)

    fun close()
}

internal class Esp32LoaderException(message: String) : Exception(message)

private const val CMD_FLASH_BEGIN = 0x02
private const val CMD_FLASH_DATA = 0x03
private const val CMD_FLASH_END = 0x04
private const val CMD_SYNC = 0x08
private const val CMD_READ_REG = 0x0A
private const val CMD_SPI_SET_PARAMS = 0x0B
private const val CMD_SPI_ATTACH = 0x0D
private const val CMD_CHANGE_BAUD = 0x0F
private const val CMD_FLASH_MD5 = 0x13
private const val BLOCK_SIZE = 0x400
private const val CHECKSUM_SEED = 0xEF
private const val HEADER_SIZE = 8
private const val STATUS_SIZE = 4
private const val MD5_HEX_LENGTH = 32
private const val CHIP_MAGIC_REGISTER = 0x40001000L
private const val SYNC_ATTEMPTS = 10
private const val SYNC_TIMEOUT_MS = 200L
private const val COMMAND_TIMEOUT_MS = 3_000L
private const val ERASE_TIMEOUT_MS = 120_000L
private const val READ_SLICE_MS = 50L
private const val RESET_HOLD_MS = 100L
private const val BOOT_HOLD_MS = 50L

private val CHIP_MAGICS =
    mapOf(
        0x00F01D83L to 0,
        0x000007C6L to 2,
        0x00000009L to 9,
        0x6921506FL to 5,
        0x1B31506FL to 5,
        0x4881606FL to 5,
        0x4361606FL to 5,
    )

private fun le32(vararg values: Long): ByteArray =
    ByteArray(values.size * 4) { (values[it / 4] shr (8 * (it % 4))).toByte() }

/**
 * Talks to the ESP32 ROM bootloader. Writes only the address ranges it is given: there is no implicit full erase.
 */
internal class Esp32RomLoader(private val port: Esp32SerialPort) {
    private val pending = ArrayDeque<Byte>()

    /** Chip id as found in image headers, or null when the chip is not one we know. */
    var chipId: Int? = null
        private set

    suspend fun connect() {
        // Classic auto-reset circuit: hold EN low, then release it while IO0 is low.
        port.setControlLines(dtr = false, rts = true)
        delay(RESET_HOLD_MS)
        port.setControlLines(dtr = true, rts = false)
        delay(BOOT_HOLD_MS)
        port.setControlLines(dtr = false, rts = false)
        val sync = byteArrayOf(0x07, 0x07, 0x12, 0x20) + ByteArray(32) { 0x55 }
        var synced = false
        var attempt = 0
        while (!synced && attempt < SYNC_ATTEMPTS) {
            attempt++
            synced =
                try {
                    command(CMD_SYNC, sync, timeoutMs = SYNC_TIMEOUT_MS)
                    true
                } catch (e: Esp32LoaderException) {
                    Logger.d { "ESP32 USB: sync attempt $attempt failed: ${e.message}" }
                    false
                }
        }
        if (!synced) throw Esp32LoaderException("no answer from bootloader")
        // The ROM answers one sync several times; drop the extras.
        while (port.read(SYNC_TIMEOUT_MS).isNotEmpty()) Unit
        pending.clear()
        val magic = command(CMD_READ_REG, le32(CHIP_MAGIC_REGISTER)).value
        chipId = CHIP_MAGICS[magic]
        Logger.i { "ESP32 USB: synced after $attempt attempt(s), chip=$chipId magic=$magic" }
        command(CMD_SPI_ATTACH, ByteArray(8))
    }

    /** Switches both ends to a faster rate; call after [connect]. */
    suspend fun changeBaudRate(baud: Int) {
        command(CMD_CHANGE_BAUD, le32(baud.toLong(), 0))
        port.setBaudRate(baud)
        delay(BOOT_HOLD_MS)
        pending.clear()
        Logger.i { "ESP32 USB: baud rate $baud" }
    }

    /** Erases the whole flash of [flashSize] bytes, using the ROM's erase-on-begin. */
    suspend fun eraseAll(flashSize: Long) {
        Logger.i { "ESP32 USB: erasing $flashSize bytes" }
        // id, total size, block, sector, page, status mask
        command(CMD_SPI_SET_PARAMS, le32(0, flashSize, 0x10000, 0x1000, 0x100, 0xFFFF))
        var begin = le32(flashSize, 0, BLOCK_SIZE.toLong(), 0)
        if (chipId != 0) begin += le32(0)
        command(CMD_FLASH_BEGIN, begin, timeoutMs = ERASE_TIMEOUT_MS)
    }

    /** Writes [image] at [address] and verifies it by MD5 when [expectedMd5] is given. */
    suspend fun write(address: Long, image: ByteArray, expectedMd5: String?, onProgress: (Float) -> Unit) {
        val blocks = (image.size + BLOCK_SIZE - 1) / BLOCK_SIZE
        Logger.i { "ESP32 USB: write address=$address size=${image.size} blocks=$blocks" }
        var begin = le32(image.size.toLong(), blocks.toLong(), BLOCK_SIZE.toLong(), address)
        // ROMs newer than the classic ESP32 take an extra "encrypted" word.
        if (chipId != 0) begin += le32(0)
        command(CMD_FLASH_BEGIN, begin, timeoutMs = ERASE_TIMEOUT_MS)
        for (index in 0 until blocks) {
            val from = index * BLOCK_SIZE
            val block = ByteArray(BLOCK_SIZE) { 0xFF.toByte() }
            image.copyInto(block, 0, from, minOf(from + BLOCK_SIZE, image.size))
            val checksum = block.fold(CHECKSUM_SEED) { acc, b -> acc xor (b.toInt() and 0xFF) }
            command(CMD_FLASH_DATA, le32(BLOCK_SIZE.toLong(), index.toLong(), 0, 0) + block, checksum)
            onProgress((index + 1f) / blocks)
        }
        if (expectedMd5 != null) {
            val reply = command(CMD_FLASH_MD5, le32(address, image.size.toLong(), 0, 0), timeoutMs = ERASE_TIMEOUT_MS)
            val actual = reply.data.take(MD5_HEX_LENGTH).toByteArray().decodeToString()
            if (!actual.equals(expectedMd5, ignoreCase = true)) throw Esp32LoaderException("MD5 mismatch")
        }
    }

    /** Leaves the bootloader and restarts the application. */
    suspend fun finish() {
        try {
            command(CMD_FLASH_END, le32(0))
        } catch (e: Esp32LoaderException) {
            Logger.d { "ESP32 USB: no answer to flash end: ${e.message}" }
        }
        port.setControlLines(dtr = false, rts = true)
        delay(RESET_HOLD_MS)
        port.setControlLines(dtr = false, rts = false)
        Logger.i { "ESP32 USB: restarted device" }
    }

    private class Reply(val value: Long, val data: ByteArray)

    private suspend fun command(
        code: Int,
        payload: ByteArray,
        checksum: Int = 0,
        timeoutMs: Long = COMMAND_TIMEOUT_MS,
    ): Reply {
        val header = byteArrayOf(0, code.toByte(), payload.size.toByte(), (payload.size shr 8).toByte())
        port.write(Slip.encode(header + le32(checksum.toLong()) + payload))
        var waited = 0L
        while (waited < timeoutMs) {
            val frame = nextFrame()
            if (frame == null) {
                val chunk = port.read(READ_SLICE_MS)
                if (chunk.isEmpty()) waited += READ_SLICE_MS else chunk.forEach { pending.addLast(it) }
            } else if (frame.size >= HEADER_SIZE + STATUS_SIZE && frame[0] == 1.toByte() && frame[1] == code.toByte()) {
                val status = frame.size - STATUS_SIZE
                if (frame[status] != 0.toByte()) {
                    throw Esp32LoaderException("command $code failed, error ${frame[status + 1]}")
                }
                val value = (0 until 4).fold(0L) { acc, i -> acc or ((frame[4 + i].toLong() and 0xFF) shl (8 * i)) }
                return Reply(value, frame.copyOfRange(HEADER_SIZE, status))
            } else {
                // Boot log noise or a late reply to an earlier command.
                waited += 1
            }
        }
        throw Esp32LoaderException("timeout on command $code")
    }

    private fun nextFrame(): ByteArray? {
        while (pending.isNotEmpty() && pending.first() != Slip.END) pending.removeFirst()
        val end = (1 until pending.size).firstOrNull { pending[it] == Slip.END } ?: return null
        val body = ByteArray(end - 1) { pending[it + 1] }
        // An empty body means two delimiters back to back: keep the second as the next opening one.
        repeat(if (body.isEmpty()) 1 else end + 1) { pending.removeFirst() }
        return Slip.decode(body)
    }
}
