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
@file:Suppress("CyclomaticComplexMethod", "LongMethod", "MagicNumber", "ReturnCount")

package org.meshtastic.feature.firmware.esp32usb

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.UiText
import org.meshtastic.core.resources.firmware_esp_usb_bad_address
import org.meshtastic.core.resources.firmware_esp_usb_bad_extra
import org.meshtastic.core.resources.firmware_esp_usb_chip_mismatch
import org.meshtastic.core.resources.firmware_esp_usb_erase_refused
import org.meshtastic.core.resources.firmware_esp_usb_failed
import org.meshtastic.core.resources.firmware_esp_usb_merged_refused
import org.meshtastic.core.resources.firmware_esp_usb_no_bootloader
import org.meshtastic.core.resources.firmware_esp_usb_no_port
import org.meshtastic.core.resources.firmware_esp_usb_partition_mismatch
import org.meshtastic.core.resources.firmware_esp_usb_unknown_file
import org.meshtastic.feature.firmware.FirmwareFileHandler
import org.meshtastic.feature.firmware.FirmwareUpdateState
import org.meshtastic.feature.firmware.FirmwareUsbManager
import org.meshtastic.feature.firmware.ota.FirmwareHashUtil
import org.meshtastic.feature.firmware.ota.MeshLink
import org.meshtastic.feature.firmware.ota.UpdateEvent
import org.meshtastic.feature.firmware.ota.UploadImage
import kotlin.time.Clock

/** Start of the first application partition in the standard ESP32 layouts. */
private const val APP_ADDRESS = 0x10000L
private const val PORT_RELEASE_MS = 1_500L

// Writes an image over USB. Without an explicit choice only a bare application image is written.

/** What the last finished flash did, for the screen to show. */
internal data class Esp32FlashSummary(val files: Int, val kilobytes: Int, val seconds: Long)

internal val esp32LastFlash = MutableStateFlow<Esp32FlashSummary?>(null)

@SingleIn(AppScope::class)
@Inject
class Esp32UsbUpdateHandler(
    private val usbManager: FirmwareUsbManager,
    private val meshLink: MeshLink,
    private val fileHandler: FirmwareFileHandler,
    private val uiPrefs: UiPrefs,
) {

    /**
     * Saves the settings partitions and checks that an application image fits where it is about to go. Returns false
     * when it does not. Leaves the device in the ROM loader again.
     */
    private suspend fun backUpSettings(loader: Esp32RomLoader, appWrite: Pair<Long, Int>?): Boolean {
        loader.startStub()
        val partitions = loader.readPartitions()
        val target = appWrite?.let { (at, _) -> partitions.firstOrNull { it.offset == at } }
        if (appWrite != null && partitions.isNotEmpty() && (target == null || appWrite.second > target.size)) {
            Logger.w { "ESP32 USB: file does not fit the partitions, found=${target != null}" }
            loader.finish()
            return false
        }
        val stamp = Clock.System.now().epochSeconds
        val wanted = settingsPartitions(partitions)
        for (partition in wanted) {
            val bytes = loader.readFlash(partition.offset, partition.size.toInt()) {}
            fileHandler.storeBackup(backupName(stamp, partition), bytes)
        }
        Logger.i { "ESP32 USB: saved ${wanted.size} settings partition(s)" }
        loader.connect()
        return true
    }

    internal suspend fun startUpdate(
        firmware: ByteArray,
        portKey: String,
        updateState: (FirmwareUpdateState) -> Unit,
        onEvent: (UpdateEvent) -> Unit,
    ) {
        fun refuse(message: UiText) = updateState(FirmwareUpdateState.Error(message, nothingWritten = true))
        val options = Esp32UsbOptions.current.value
        // One-shot: a full install or a manual address must be chosen again next time.
        Esp32UsbOptions.current.value = Esp32UsbOptions()
        val image = inspectEsp32Image(firmware)
        val manual = options.address.takeIf { options.advanced && it.isNotBlank() }
        val address =
            when {
                manual != null -> parseFlashAddress(manual)
                image is Esp32Image.App -> APP_ADDRESS
                image != null && options.allowMerged -> 0L
                else -> null
            }
        if (address == null) {
            Logger.w { "ESP32 USB: refused, manual=${manual != null} recognised=${image != null}" }
            val reason =
                when {
                    manual != null -> Res.string.firmware_esp_usb_bad_address
                    image == null -> Res.string.firmware_esp_usb_unknown_file
                    else -> Res.string.firmware_esp_usb_merged_refused
                }
            refuse(UiText.Resource(reason))
            return
        }
        // Erasing is only allowed when a merged image then rewrites the bootloader at address 0.
        val partitions =
            when (image) {
                is Esp32Image.Factory -> image.partitions
                is Esp32Image.Full -> image.partitions
                else -> null
            }
        val eraseSize =
            if (options.advanced && options.eraseAll) {
                if (partitions == null || address != 0L) {
                    Logger.w { "ESP32 USB: erase refused for a file that is not a full install" }
                    refuse(UiText.Resource(Res.string.firmware_esp_usb_erase_refused))
                    return
                }
                flashSizeFor(partitions)
            } else {
                null
            }
        // Every extra file is read and checked before anything is written.
        val extras = if (options.advanced) options.extras else emptyList()
        val writes = mutableListOf(address to firmware)
        for (extra in extras) {
            val at = parseFlashAddress(extra.address)
            val bytes = fileHandler.importFromUri(extra.uri)?.let { fileHandler.readBytes(it) }
            if (at == null || bytes == null || bytes.isEmpty()) {
                Logger.w { "ESP32 USB: extra file refused, address ok=${at != null} read=${bytes != null}" }
                refuse(UiText.Resource(Res.string.firmware_esp_usb_bad_extra))
                return
            }
            writes += at to bytes
        }
        if (!writesDoNotOverlap(writes.map { it.first to it.second.size })) {
            Logger.w { "ESP32 USB: files overlap" }
            refuse(UiText.Resource(Res.string.firmware_esp_usb_bad_extra))
            return
        }
        // The app holds the port while connected to the device.
        meshLink.release()
        delay(PORT_RELEASE_MS)
        var port: Esp32SerialPort? = null
        var writing = false
        var connected = false
        try {
            port = usbManager.openEsp32Port(portKey)
            if (port == null) {
                refuse(UiText.Resource(Res.string.firmware_esp_usb_no_port))
                return
            }
            val loader = Esp32RomLoader(port)
            onEvent(UpdateEvent.Connecting(1, 1))
            loader.connect()
            connected = true
            if (image != null && loader.chipId != image.chipId) {
                Logger.w { "ESP32 USB: chip mismatch, file=${image.chipId} device=${loader.chipId}" }
                loader.finish()
                refuse(UiText.Resource(Res.string.firmware_esp_usb_chip_mismatch))
                return
            }
            if (uiPrefs.esp32AutoBackup.value) {
                val appWrite = if (image is Esp32Image.App) address to firmware.size else null
                if (!backUpSettings(loader, appWrite)) {
                    refuse(UiText.Resource(Res.string.firmware_esp_usb_partition_mismatch))
                    return
                }
            }
            if (options.advanced && options.baud > 0) loader.tryFasterBaudRate(options.baud)
            writing = true
            val started = Clock.System.now()
            if (eraseSize != null) {
                onEvent(UpdateEvent.Erasing)
                loader.eraseAll(eraseSize)
            }
            onEvent(UpdateEvent.Streaming(UploadImage.Application, lowSpeed = false))
            val total = writes.sumOf { it.second.size }
            var done = 0
            for ((at, bytes) in writes) {
                val md5 = FirmwareHashUtil.calculateMd5Hex(bytes)
                val progress: (Float) -> Unit = {
                    onEvent(UpdateEvent.Progress((done + it * bytes.size) / total, total))
                }
                val packed = if (options.compress) fileHandler.deflate(bytes) else null
                if (packed != null) {
                    loader.writeCompressed(at, bytes, packed, md5, progress)
                } else {
                    loader.write(at, bytes, md5, progress)
                }
                done += bytes.size
            }
            loader.finish()
            val seconds = (Clock.System.now() - started).inWholeSeconds
            esp32LastFlash.value = Esp32FlashSummary(writes.size, total / 1024, seconds)
            Logger.i { "ESP32 USB: done, chip=${loader.chipId} files=${writes.size} bytes=$total" }
            onEvent(UpdateEvent.Completed(lowSpeed = false))
        } catch (e: CancellationException) {
            throw e
        } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
            Logger.e(e) { "ESP32 USB: update failed, writing=$writing" }
            val message =
                UiText.Resource(
                    if (connected) Res.string.firmware_esp_usb_failed else Res.string.firmware_esp_usb_no_bootloader,
                )
            updateState(FirmwareUpdateState.Error(message, nothingWritten = !writing))
        } finally {
            port?.close()
        }
    }
}
