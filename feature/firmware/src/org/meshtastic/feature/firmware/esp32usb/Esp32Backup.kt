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

private const val TABLE_END = 0x9000
private const val TYPE_DATA = 1
private const val SUBTYPE_OTA = 0
private const val SUBTYPE_PHY = 1
private const val SUBTYPE_COREDUMP = 3
private const val BOOTSTRAP_FLASH = 0x400000L

/** Reads the partition table off the device. The stub must be running. */
internal suspend fun Esp32RomLoader.readPartitions(): List<Esp32Partition> {
    setFlashSize(BOOTSTRAP_FLASH)
    val head = readFlash(0, TABLE_END) {}
    val partitions = parsePartitionTable(head)
    if (partitions.isNotEmpty()) setFlashSize(flashSizeFor(partitions))
    return partitions
}

/** The partitions holding what the user set up: not the OTA selector, radio calibration or crash dumps. */
internal fun settingsPartitions(partitions: List<Esp32Partition>): List<Esp32Partition> = partitions.filter {
    it.type == TYPE_DATA && it.subtype !in setOf(SUBTYPE_OTA, SUBTYPE_PHY, SUBTYPE_COREDUMP)
}

/** Name of a partition's backup file; the address in it is what restoring it needs. */
internal fun backupName(stamp: Long, partition: Esp32Partition): String {
    val label = partition.label.filter { it.isLetterOrDigit() }.ifEmpty { "dane" }
    return "kopia-$stamp-$label-0x${partition.offset.toString(16)}.bin"
}

/** Runs the stub for this chip, or throws when none is shipped for it. */
internal suspend fun Esp32RomLoader.startStub() {
    val stub = chipId?.let { loadEsp32Stub(it) }
    if (stub == null) {
        Logger.w { "ESP32 USB: no flasher stub for chip $chipId" }
        throw Esp32LoaderException("no flasher stub for this chip")
    }
    runStub(stub)
}
