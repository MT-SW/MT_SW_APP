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
@file:Suppress("MagicNumber")

package org.meshtastic.feature.firmware.esp32usb

import co.touchlab.kermit.Logger

/** One row of the ESP32 partition table. */
data class Esp32Partition(val type: Int, val subtype: Int, val offset: Long, val size: Long, val label: String)

/** What a `.bin` file holds, judged by its content and never by its name. */
internal sealed interface Esp32Image {
    /** Chip id from the image header. */
    val chipId: Int

    /** Bare application image: safe to write into an application partition, erases nothing else. */
    data class App(override val chipId: Int) : Esp32Image

    /** Bootloader, partition table and application merged, written from address 0 for a clean install. */
    data class Factory(override val chipId: Int, val partitions: List<Esp32Partition>) : Esp32Image

    /** Merged image reaching past the first application partition: replaces the other partitions too. */
    data class Full(override val chipId: Int, val partitions: List<Esp32Partition>) : Esp32Image
}

private const val IMAGE_MAGIC = 0xE9
private const val CHIP_ID_OFFSET = 12
private const val APP_DESC_OFFSET = 0x20
private const val APP_DESC_MAGIC = 0xABCD5432L
private const val PARTITION_TABLE_OFFSET = 0x8000
private const val PARTITION_ENTRY_SIZE = 32
private const val PARTITION_MAX_ENTRIES = 95
private const val PARTITION_MAGIC_0 = 0xAA
private const val PARTITION_MAGIC_1 = 0x50
private const val PARTITION_TYPE_APP = 0
private const val LABEL_OFFSET = 12
private const val LABEL_LENGTH = 16

/** The classic ESP32 and S2 keep the bootloader at 0x1000; later chips keep it at 0. */
private val BOOTLOADER_OFFSETS = listOf(0, 0x1000)

private fun ByteArray.u8(at: Int): Int = this[at].toInt() and 0xFF

private fun ByteArray.u16(at: Int): Int = u8(at) or (u8(at + 1) shl 8)

private fun ByteArray.u32(at: Int): Long = u16(at).toLong() or (u16(at + 2).toLong() shl 16)

internal fun parsePartitionTable(data: ByteArray): List<Esp32Partition> = (0 until PARTITION_MAX_ENTRIES)
    .asSequence()
    .map { PARTITION_TABLE_OFFSET + it * PARTITION_ENTRY_SIZE }
    .takeWhile {
        it + PARTITION_ENTRY_SIZE <= data.size &&
            data.u8(it) == PARTITION_MAGIC_0 &&
            data.u8(it + 1) == PARTITION_MAGIC_1
    }
    .map { at ->
        val label = data.copyOfRange(at + LABEL_OFFSET, at + LABEL_OFFSET + LABEL_LENGTH)
        Esp32Partition(
            type = data.u8(at + 2),
            subtype = data.u8(at + 3),
            offset = data.u32(at + 4),
            size = data.u32(at + 8),
            label = label.takeWhile { it != 0.toByte() }.toByteArray().decodeToString(),
        )
    }
    .toList()

private const val MIN_FLASH = 0x400000L

/** The smallest standard flash size (4 MB and up, doubling) that holds every partition. */
internal fun flashSizeFor(partitions: List<Esp32Partition>): Long {
    val end = partitions.maxOfOrNull { it.offset + it.size } ?: 0L
    return generateSequence(MIN_FLASH) { it * 2 }.first { it >= end }
}

/** Returns null for a file that is not a recognisable ESP32 image; such a file must not be written automatically. */
internal fun inspectEsp32Image(data: ByteArray): Esp32Image? {
    val partitions = parsePartitionTable(data)
    val image =
        if (partitions.isNotEmpty()) {
            val boot = BOOTLOADER_OFFSETS.firstOrNull {
                it + CHIP_ID_OFFSET + 2 <= data.size && data.u8(it) == IMAGE_MAGIC
            }
            val firstApp = partitions.filter { it.type == PARTITION_TYPE_APP }.minByOrNull { it.offset }
            when {
                boot == null || firstApp == null -> null

                data.size > firstApp.offset + firstApp.size ->
                    Esp32Image.Full(data.u16(boot + CHIP_ID_OFFSET), partitions)

                else -> Esp32Image.Factory(data.u16(boot + CHIP_ID_OFFSET), partitions)
            }
        } else if (
            data.size >= APP_DESC_OFFSET + 4 && data.u8(0) == IMAGE_MAGIC && data.u32(APP_DESC_OFFSET) == APP_DESC_MAGIC
        ) {
            Esp32Image.App(data.u16(CHIP_ID_OFFSET))
        } else {
            null
        }
    Logger.i {
        "ESP32 image: size=${data.size} kind=${image?.let { it::class.simpleName } ?: "unknown"} " +
            "chip=${image?.chipId} partitions=${partitions.size}"
    }
    return image
}
