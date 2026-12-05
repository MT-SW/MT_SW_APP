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
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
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
import org.meshtastic.core.resources.firmware_esp_usb_unknown_file
import org.meshtastic.feature.firmware.FirmwareFileHandler
import org.meshtastic.feature.firmware.FirmwareUpdateState
import org.meshtastic.feature.firmware.FirmwareUsbManager
import org.meshtastic.feature.firmware.ota.FirmwareHashUtil
import org.meshtastic.feature.firmware.ota.MeshLink
import org.meshtastic.feature.firmware.ota.UpdateEvent
import org.meshtastic.feature.firmware.ota.UploadImage

/** Start of the first application partition in the standard ESP32 layouts. */
private const val APP_ADDRESS = 0x10000L
private const val PORT_RELEASE_MS = 1_500L
private const val FAST_BAUD = 460_800

/** Writes an image over USB. Without an explicit choice only a bare application image is written. */
@SingleIn(AppScope::class)
@Inject
class Esp32UsbUpdateHandler(
    private val usbManager: FirmwareUsbManager,
    private val meshLink: MeshLink,
    private val fileHandler: FirmwareFileHandler,
) {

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
            if (options.advanced && options.fastBaud) loader.tryFasterBaudRate(FAST_BAUD)
            writing = true
            if (eraseSize != null) {
                onEvent(UpdateEvent.Erasing)
                loader.eraseAll(eraseSize)
            }
            onEvent(UpdateEvent.Streaming(UploadImage.Application, lowSpeed = false))
            val total = writes.sumOf { it.second.size }
            var done = 0
            for ((at, bytes) in writes) {
                loader.write(at, bytes, FirmwareHashUtil.calculateMd5Hex(bytes)) {
                    onEvent(UpdateEvent.Progress((done + it * bytes.size) / total, total))
                }
                done += bytes.size
            }
            loader.finish()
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
