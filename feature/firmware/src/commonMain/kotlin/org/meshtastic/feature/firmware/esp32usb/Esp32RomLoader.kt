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
@file:Suppress("MagicNumber", "ReturnCount", "TooManyFunctions")

package org.meshtastic.feature.firmware.esp32usb

import co.touchlab.kermit.Logger
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import okio.ByteString.Companion.toByteString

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
private const val CMD_MEM_BEGIN = 0x05
private const val CMD_MEM_END = 0x06
private const val CMD_MEM_DATA = 0x07
private const val CMD_FLASH_DEFL_BEGIN = 0x10
private const val CMD_FLASH_DEFL_DATA = 0x11
private const val BLOCK_WRITE_TIMEOUT_MS = 30_000L
private const val CMD_WRITE_REG = 0x09
private const val SPI_USR = 1L shl 18
private const val SPI_USR_COMMAND_AND_MISO = (1L shl 31) or (1L shl 28)
private const val SPI_READ_ID = (7L shl 28) or 0x9FL
private const val FLASH_ID_BITS = 24L
private const val SPI_POLLS = 10
private const val CMD_ERASE_FLASH = 0xD0
private const val CMD_READ_FLASH = 0xD2
private const val RAM_BLOCK = 0x1800
private const val FLASH_SECTOR_SIZE = 0x1000L
private const val READ_IN_FLIGHT = 64L
private const val STUB_STATUS_SIZE = 2
private const val CMD_FLASH_DATA = 0x03
private const val CMD_FLASH_END = 0x04
private const val CMD_SYNC = 0x08
private const val CMD_READ_REG = 0x0A
private const val CMD_SPI_SET_PARAMS = 0x0B
private const val CMD_SPI_ATTACH = 0x0D
private const val CMD_CHANGE_BAUD = 0x0F
private const val CMD_FLASH_MD5 = 0x13
private const val BLOCK_SIZE = 0x400
private const val DEFAULT_FLASH_BYTES = 0x400000L
private const val ROM_BAUD = 115_200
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

/** Talks to the ESP32 ROM bootloader. Writes only the address ranges it is given: there is no implicit full erase. */
internal class Esp32RomLoader(private val port: Esp32SerialPort) {
    private val pending = ArrayDeque<Byte>()

    private var statusSize = STATUS_SIZE

    /** Chip id as found in image headers, or null when the chip is not one we know. */
    var chipId: Int? = null
        private set

    suspend fun connect() {
        // A reset leaves the ROM loader running, whatever ran before.
        statusSize = STATUS_SIZE
        pending.clear()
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
        var extra = port.read(SYNC_TIMEOUT_MS)
        while (extra.isNotEmpty()) extra = port.read(SYNC_TIMEOUT_MS)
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

    /** Tries the faster rate and, when the device stops answering, resets it and carries on at the normal one. */
    suspend fun tryFasterBaudRate(baud: Int) {
        try {
            changeBaudRate(baud)
            command(CMD_READ_REG, le32(CHIP_MAGIC_REGISTER))
        } catch (e: CancellationException) {
            throw e
        } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
            Logger.w(e) { "ESP32 USB: $baud failed, back to $ROM_BAUD" }
            port.setBaudRate(ROM_BAUD)
            pending.clear()
            connect()
        }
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

    /** Loads Espressif's flasher stub into RAM; needed for reading the flash back. */
    suspend fun runStub(stub: Esp32Stub) {
        loadRam(stub.textStart, stub.text)
        loadRam(stub.dataStart, stub.data)
        command(CMD_MEM_END, le32(if (stub.entry == 0L) 1 else 0, stub.entry))
        val hello = awaitFrame(COMMAND_TIMEOUT_MS).decodeToString()
        if (hello != "OHAI") throw Esp32LoaderException("flasher stub did not start")
        statusSize = STUB_STATUS_SIZE
        Logger.i { "ESP32 USB: flasher stub running" }
    }

    /** Tells the loader how big the flash is, so that reads past 4 MB are accepted. */
    suspend fun setFlashSize(size: Long) {
        // id, total size, block, sector, page, status mask
        command(CMD_SPI_SET_PARAMS, le32(0, size, 0x10000, 0x1000, 0x100, 0xFFFF))
    }

    private suspend fun writeRegister(address: Long, value: Long) {
        command(CMD_WRITE_REG, le32(address, value, 0xFFFFFFFFL, 0))
    }

    /**
     * Flash size in bytes as the memory chip itself reports it (JEDEC ID read through the SPI registers), or null when
     * the answer is not a usual size. Reads only.
     */
    suspend fun detectFlashSize(): Long? {
        val classic = chipId == 0
        val base =
            when (chipId) {
                0 -> 0x3FF42000L

                2 -> 0x3F402000L

                5,
                9,
                12,
                -> 0x60002000L

                13,
                16,
                -> 0x60003000L

                else -> return null
            }
        val user = base + if (classic) 0x1C else 0x18
        val user2 = base + if (classic) 0x24 else 0x20
        val misoLength = base + if (classic) 0x2C else 0x28
        val data = base + if (classic) 0x80 else 0x58
        writeRegister(misoLength, FLASH_ID_BITS - 1)
        writeRegister(user, SPI_USR_COMMAND_AND_MISO)
        writeRegister(user2, SPI_READ_ID)
        writeRegister(data, 0)
        writeRegister(base, SPI_USR)
        var polls = 0
        while (command(CMD_READ_REG, le32(base)).value and SPI_USR != 0L) {
            if (++polls >= SPI_POLLS) return null
        }
        val id = command(CMD_READ_REG, le32(data)).value
        val code = ((id shr 16) and 0xFF).toInt()
        Logger.i { "ESP32 USB: flash id=$id" }
        return if (code in 0x12..0x1A) 1L shl code else null
    }

    /** Erases the whole flash. Only works after [runStub]. */
    suspend fun eraseFlash() {
        check(statusSize == STUB_STATUS_SIZE) { "flasher stub is not running" }
        Logger.i { "ESP32 USB: erasing the whole flash" }
        command(CMD_ERASE_FLASH, ByteArray(0), timeoutMs = ERASE_TIMEOUT_MS)
    }

    /** Reads [size] bytes from [address]. Only works after [runStub]. */
    suspend fun readFlash(address: Long, size: Int, onProgress: (Float) -> Unit): ByteArray {
        check(statusSize == STUB_STATUS_SIZE) { "flasher stub is not running" }
        val offset = address
        Logger.i { "ESP32 USB: read offset=$offset size=$size" }
        command(CMD_READ_FLASH, le32(address, size.toLong(), FLASH_SECTOR_SIZE, READ_IN_FLIGHT))
        val out = ByteArray(size)
        var received = 0
        while (received < size) {
            val packet = awaitFrame(COMMAND_TIMEOUT_MS)
            if (received + packet.size > size) throw Esp32LoaderException("read overflow")
            packet.copyInto(out, received)
            received += packet.size
            port.write(Slip.encode(le32(received.toLong())))
            onProgress(received.toFloat() / size)
        }
        val digest = awaitFrame(COMMAND_TIMEOUT_MS).toByteString().hex()
        if (digest != out.toByteString().md5().hex()) throw Esp32LoaderException("MD5 mismatch on read")
        return out
    }

    private suspend fun loadRam(address: Long, bytes: ByteArray) {
        val blocks = (bytes.size + RAM_BLOCK - 1) / RAM_BLOCK
        command(CMD_MEM_BEGIN, le32(bytes.size.toLong(), blocks.toLong(), RAM_BLOCK.toLong(), address))
        for (index in 0 until blocks) {
            val block = bytes.copyOfRange(index * RAM_BLOCK, minOf((index + 1) * RAM_BLOCK, bytes.size))
            val checksum = block.fold(CHECKSUM_SEED) { acc, b -> acc xor (b.toInt() and 0xFF) }
            command(CMD_MEM_DATA, le32(block.size.toLong(), index.toLong(), 0, 0) + block, checksum)
        }
    }

    private suspend fun awaitFrame(timeoutMs: Long): ByteArray {
        var waited = 0L
        while (waited < timeoutMs) {
            nextFrame()?.let {
                return it
            }
            val chunk = port.read(READ_SLICE_MS)
            if (chunk.isEmpty()) waited += READ_SLICE_MS else chunk.forEach { pending.addLast(it) }
        }
        throw Esp32LoaderException("timeout waiting for data")
    }

    /**
     * Tells the loader the flash size before a write, as esptool does before every write: a ROM that has not been told
     * refuses the begin command at once ("error 6"). The size the chip reports is used, else 4 MB; never less than the
     * end of the write.
     */
    private suspend fun prepareFlash(end: Long) {
        val detected =
            try {
                detectFlashSize()
            } catch (e: Esp32LoaderException) {
                Logger.w(e) { "ESP32 USB: flash size not read" }
                null
            }
        val size = maxOf(detected ?: DEFAULT_FLASH_BYTES, end)
        Logger.i { "ESP32 USB: flash parameters, detected=$detected using=$size" }
        setFlashSize(size)
    }

    /** Writes [image] at [address] and verifies it by MD5 when [expectedMd5] is given. */
    suspend fun write(address: Long, image: ByteArray, expectedMd5: String?, onProgress: (Float) -> Unit) {
        val blocks = (image.size + BLOCK_SIZE - 1) / BLOCK_SIZE
        val offset = address
        Logger.i { "ESP32 USB: write offset=$offset size=${image.size} blocks=$blocks" }
        prepareFlash(address + image.size)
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

    /** Like [write], sending [packed], the zlib stream of [image]; the device unpacks it. */
    suspend fun writeCompressed(
        address: Long,
        image: ByteArray,
        packed: ByteArray,
        expectedMd5: String,
        onProgress: (Float) -> Unit,
    ) {
        val blocks = (packed.size + BLOCK_SIZE - 1) / BLOCK_SIZE
        val offset = address
        Logger.i { "ESP32 USB: compressed write offset=$offset size=${image.size} packed=${packed.size}" }
        // The ROM wants the unpacked size rounded up to whole blocks, the stub the exact one.
        prepareFlash(address + image.size)
        val rounded = (image.size + BLOCK_SIZE - 1) / BLOCK_SIZE * BLOCK_SIZE
        val size = if (statusSize == STUB_STATUS_SIZE) image.size else rounded
        var begin = le32(size.toLong(), blocks.toLong(), BLOCK_SIZE.toLong(), address)
        if (chipId != 0 && statusSize != STUB_STATUS_SIZE) begin += le32(0)
        command(CMD_FLASH_DEFL_BEGIN, begin, timeoutMs = ERASE_TIMEOUT_MS)
        for (index in 0 until blocks) {
            val block = packed.copyOfRange(index * BLOCK_SIZE, minOf((index + 1) * BLOCK_SIZE, packed.size))
            val checksum = block.fold(CHECKSUM_SEED) { acc, b -> acc xor (b.toInt() and 0xFF) }
            val payload = le32(block.size.toLong(), index.toLong(), 0, 0) + block
            command(CMD_FLASH_DEFL_DATA, payload, checksum, BLOCK_WRITE_TIMEOUT_MS)
            onProgress((index + 1f) / blocks)
        }
        val reply = command(CMD_FLASH_MD5, le32(address, image.size.toLong(), 0, 0), timeoutMs = ERASE_TIMEOUT_MS)
        val actual = reply.data.take(MD5_HEX_LENGTH).toByteArray().decodeToString()
        if (!actual.equals(expectedMd5, ignoreCase = true)) throw Esp32LoaderException("MD5 mismatch")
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
            } else if (frame.size >= HEADER_SIZE + statusSize && frame[0] == 1.toByte() && frame[1] == code.toByte()) {
                val status = frame.size - statusSize
                if (frame[status] != 0.toByte()) {
                    Logger.w { "ESP32 USB: command $code refused, status=${frame[status]} error=${frame[status + 1]}" }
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
