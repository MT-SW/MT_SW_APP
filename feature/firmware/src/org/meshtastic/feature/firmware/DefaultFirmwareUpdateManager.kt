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
package org.meshtastic.feature.firmware

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import org.meshtastic.core.common.state.RadioOperation
import org.meshtastic.core.common.state.RadioOperationLock
import org.meshtastic.core.common.util.CommonUri
import org.meshtastic.core.model.DeviceHardware
import org.meshtastic.core.model.FirmwareRelease
import org.meshtastic.core.model.SoftDeviceVariant
import org.meshtastic.core.repository.FirmwareUpdateAuthorization
import org.meshtastic.core.repository.FirmwareUpdateStatusRepository
import org.meshtastic.core.repository.RadioPrefs
import org.meshtastic.core.repository.isBle
import org.meshtastic.core.repository.isSerial
import org.meshtastic.core.repository.isTcp
import org.meshtastic.core.resources.Res
import org.meshtastic.feature.firmware.esp32usb.Esp32UsbOptions
import org.meshtastic.feature.firmware.esp32usb.Esp32UsbUpdateHandler
import org.meshtastic.sdk.firmwareupdate.Esp32OtaUpdateHandler
import org.meshtastic.sdk.firmwareupdate.UpdateEvent
import org.meshtastic.sdk.firmwareupdate.dfu.DfuJob
import org.meshtastic.sdk.firmwareupdate.dfu.DfuZipPackage
import org.meshtastic.sdk.firmwareupdate.dfu.SecureDfuHandler

/** Which update path a connection and device architecture take. */
internal enum class FirmwareUpdateRoute {
    Usb,
    Esp32Usb,
    NordicDfu,
    Esp32Ota,
}

/**
 * Default [FirmwareUpdateManager] that routes to the correct handler based on the current connection type and device
 * architecture. All handlers are KMP-ready and work on Android, Desktop, and (future) iOS.
 *
 * The BLE handlers take a prepared image from [FirmwareImageObtainer] and report [UpdateEvent]s through an
 * [UpdateStateMapper]; the returned artifact is the downloaded file the caller deletes.
 */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
@Suppress("LongMethod", "LongParameterList")
class DefaultFirmwareUpdateManager(
    private val radioPrefs: RadioPrefs,
    private val secureDfuHandler: SecureDfuHandler,
    private val meshLink: RadioMeshLink,
    private val usbUpdateHandler: UsbUpdateHandler,
    private val esp32OtaUpdateHandler: Esp32OtaUpdateHandler,
    private val esp32UsbUpdateHandler: Esp32UsbUpdateHandler,
    private val imageObtainer: FirmwareImageObtainer,
    private val radioOperationLock: RadioOperationLock,
    private val firmwareUpdateStatusRepository: FirmwareUpdateStatusRepository,
) : FirmwareUpdateManager {

    override suspend fun startUpdate(
        release: FirmwareRelease,
        hardware: DeviceHardware,
        address: String,
        updateState: (FirmwareUpdateState) -> Unit,
        firmwareUri: CommonUri?,
        authorization: FirmwareUpdateAuthorization?,
    ): FirmwareArtifact? = flash(authorization) {
        // A device picked over Bluetooth with no connection to the app: one found in its update mode has its
        // application address one below the one it advertises from; a working one is addressed as it is, and the
        // update mode is started over Bluetooth first.
        standaloneDfuAddress(address)?.let {
            if (hardware.isEsp32Arc && !standaloneInUpdateMode(address)) {
                return@flash standaloneEsp32Ota(release, hardware, it, updateState, firmwareUri)
            }
            val inUpdateMode = standaloneInUpdateMode(address)
            Logger.i {
                "Update: start, route=NordicDfu (device picked over Bluetooth, no app connection, " +
                    "inUpdateMode=$inUpdateMode), ownFile=${firmwareUri != null}"
            }
            return@flash nordicDfu(
                release,
                hardware,
                if (inUpdateMode) applicationAddressOf(it) else it,
                updateState,
                firmwareUri,
                alreadyInUpdateMode = inUpdateMode,
                releaseAppLink = false,
            )
        }
        val chosenRoute = route(hardware, address)
        Logger.i {
            "Update: start, route=$chosenRoute, model=${hardware.platformioTarget.ifEmpty {
                hardware.hwModelSlug
            }}, " +
                "ownFile=${firmwareUri != null}, release=${release.id}"
        }
        val target = getTarget(address)
        when (chosenRoute) {
            FirmwareUpdateRoute.Usb ->
                if (standalonePortKey(address) != null) {
                    usbUpdateHandler.startPickedUpdate(release, hardware, updateState, firmwareUri)
                } else {
                    usbUpdateHandler.startUpdate(
                        release = release,
                        hardware = hardware,
                        target = target,
                        updateState = updateState,
                        firmwareUri = firmwareUri,
                    )
                }

            FirmwareUpdateRoute.Esp32Usb -> {
                // With full install on, a release is taken as its factory image.
                // With no connected device nothing is known of what it holds, so a release goes on as its full
                // image.
                val factory = Esp32UsbOptions.current.value.allowMerged || standalonePortKey(address) != null
                val obtained = imageObtainer.esp32(release, hardware, firmwareUri, updateState, factory)
                obtained.image?.let {
                    // The address passed in is the port key itself, without the transport prefix.
                    val onEvent = UpdateStateMapper(updateState)::onEvent
                    esp32UsbUpdateHandler.startUpdate(
                        it,
                        standalonePortKey(address) ?: address,
                        updateState,
                        onEvent,
                    )
                }
                obtained.artifact
            }

            FirmwareUpdateRoute.NordicDfu ->
                nordicDfu(release, hardware, target, updateState, firmwareUri, mayUseLibrary = true)

            FirmwareUpdateRoute.Esp32Ota -> {
                val obtained = imageObtainer.esp32(release, hardware, firmwareUri, updateState)
                obtained.image?.let {
                    firmwareUpdateStatusRepository.beginOtaUpdate()
                    try {
                        esp32OtaUpdateHandler.startUpdate(it, target, UpdateStateMapper(updateState)::onEvent)
                    } finally {
                        firmwareUpdateStatusRepository.endOtaUpdate()
                    }
                }
                obtained.artifact
            }
        }
    }

    /**
     * One flash at a time, holding the radio operation. While it runs, the radio released by the update engine is
     * released under [authorization], so the same flash may take it back.
     */
    private suspend fun <T> flash(authorization: FirmwareUpdateAuthorization?, block: suspend () -> T): T =
        radioOperationLock.withOperation(RadioOperation.FirmwareUpdate) {
            meshLink.during(authorization) { block() }
        }

    /** A working ESP32 picked over Bluetooth with no app connection: the OTA request goes straight to the device. */
    private suspend fun standaloneEsp32Ota(
        release: FirmwareRelease,
        hardware: DeviceHardware,
        address: String,
        updateState: (FirmwareUpdateState) -> Unit,
        firmwareUri: CommonUri?,
    ): FirmwareArtifact? {
        Logger.i { "Update: start, route=Esp32Ota (device picked over Bluetooth, no app connection)" }
        val obtained = imageObtainer.esp32(release, hardware, firmwareUri, updateState)
        obtained.image?.let { image ->
            firmwareUpdateStatusRepository.beginOtaUpdate()
            try {
                esp32OtaUpdateHandler.startStandaloneUpdate(image, address, UpdateStateMapper(updateState)::onEvent)
            } finally {
                firmwareUpdateStatusRepository.endOtaUpdate()
            }
        }
        return obtained.artifact
    }

    override suspend fun recoverDfuDevice(
        release: FirmwareRelease,
        hardware: DeviceHardware,
        address: String,
        updateState: (FirmwareUpdateState) -> Unit,
        firmwareUri: CommonUri?,
        authorization: FirmwareUpdateAuthorization?,
    ): FirmwareArtifact? = flash(authorization) {
        // Recovery is inherently a BLE DFU operation — route straight to the DFU handler rather than the
        // connection-type dispatch in route(), which would fail with no live connection. The handler derives
        // MAC+1 from address and its buttonless trigger already no-ops when the device is already in DFU mode.
        nordicDfu(release, hardware, address, updateState, firmwareUri = firmwareUri)
    }

    override suspend fun eraseOverBle(
        release: FirmwareRelease,
        hardware: DeviceHardware,
        address: String,
        withFirmware: Boolean,
        updateState: (FirmwareUpdateState) -> Unit,
        firmwareUri: CommonUri?,
        authorization: FirmwareUpdateAuthorization?,
    ): FirmwareArtifact? = flash(authorization) {
        val picked = standaloneDfuAddress(address)
        check((picked != null || radioPrefs.isBle()) && hardware.isNrf52Arc) {
            "BLE erase needs an nRF52 node on BLE"
        }
        // The firmware is in hand before anything on the device is touched.
        val obtained =
            if (withFirmware) imageObtainer.nordicDfu(release, hardware, firmwareUri, updateState) else null
        if (obtained != null && obtained.image == null) return@flash obtained.artifact
        val erasers = SoftDeviceVariant.entries.associate { it.wireValue to nrfEraserPackage(it) }
        val job = DfuJob.Erase(erasers, hardware.softDeviceVariant?.wireValue, obtained?.image)
        val onEvent = UpdateStateMapper(updateState)::onEvent
        if (picked == null) {
            secureDfuHandler.update(job, address, onEvent = onEvent)
        } else {
            val inUpdateMode = standaloneInUpdateMode(address)
            Logger.i { "Erase: device with no app connection, inUpdateMode=$inUpdateMode" }
            val target = if (inUpdateMode) applicationAddressOf(picked) else picked
            secureDfuHandler.update(job, target, inUpdateMode, releaseAppLink = false, onEvent = onEvent)
        }
        obtained?.artifact
    }

    /** The eraser carried by the app (source: tools/nrf-eraser), so erasing needs no internet. */
    private suspend fun nrfEraserPackage(softDevice: SoftDeviceVariant): DfuZipPackage {
        val name =
            when (softDevice) {
                SoftDeviceVariant.S140_6_1_1 -> "s140_v6"
                SoftDeviceVariant.S140_7_3_0 -> "s140_v7"
            }
        return DfuZipPackage(
            initPacket = Res.readBytes("files/nrf_eraser/$name.dat"),
            firmware = Res.readBytes("files/nrf_eraser/$name.bin"),
        )
    }

    override suspend fun upgradeBootloaderOverBle(
        release: FirmwareRelease,
        hardware: DeviceHardware,
        address: String,
        bootloader: BootloaderDfuZip,
        updateState: (FirmwareUpdateState) -> Unit,
        firmwareUri: CommonUri?,
        authorization: FirmwareUpdateAuthorization?,
    ): FirmwareArtifact? = flash(authorization) {
        // A device picked over Bluetooth with no app connection is addressed like for a firmware update.
        val picked = standaloneDfuAddress(address)
        check((picked != null || radioPrefs.isBle()) && hardware.isNrf52Arc) {
            "BLE bootloader upgrade needs an nRF52 node on BLE"
        }
        val obtained =
            imageObtainer.nordicBootloaderUpgrade(release, hardware, bootloader, updateState, firmwareUri)
        obtained.image?.let {
            val job = DfuJob.BootloaderUpgrade(it, bootloader.toBootloaderTarget())
            val onEvent = UpdateStateMapper(updateState)::onEvent
            if (picked == null) {
                secureDfuHandler.update(job, address, onEvent = onEvent)
            } else {
                val inUpdateMode = standaloneInUpdateMode(address)
                Logger.i { "Bootloader upgrade: device with no app connection, inUpdateMode=$inUpdateMode" }
                val target = if (inUpdateMode) applicationAddressOf(picked) else picked
                secureDfuHandler.update(job, target, inUpdateMode, releaseAppLink = false, onEvent = onEvent)
            }
        }
        obtained.artifact
    }

    private suspend fun nordicDfu(
        release: FirmwareRelease,
        hardware: DeviceHardware,
        target: String,
        updateState: (FirmwareUpdateState) -> Unit,
        firmwareUri: CommonUri?,
        // Recovery stays on the app's method: it finds a device already in update mode at its other address.
        mayUseLibrary: Boolean = false,
        alreadyInUpdateMode: Boolean = false,
        releaseAppLink: Boolean = true,
    ): FirmwareArtifact? {
        val obtained = imageObtainer.nordicDfu(release, hardware, firmwareUri, updateState)
        obtained.image?.let {
            val onEvent = UpdateStateMapper(updateState)::onEvent
            val zip = obtained.artifact
            if (mayUseLibrary && zip != null && secureDfuHandler.usesLibrary) {
                secureDfuHandler.updateWithLibrary(zip.uri.toString(), it.firmware.size, target, onEvent)
            } else {
                secureDfuHandler.update(DfuJob.Application(it), target, alreadyInUpdateMode, releaseAppLink, onEvent)
            }
        }
        return obtained.artifact
    }

    internal fun route(hardware: DeviceHardware, address: String = ""): FirmwareUpdateRoute = when {
        // No connected device: the user picked a serial port, which is always a cable update of an ESP32.
        standalonePortKey(address) != null ->
            if (hardware.isEsp32Arc) FirmwareUpdateRoute.Esp32Usb else FirmwareUpdateRoute.Usb

        radioPrefs.isSerial() -> {
            if (hardware.isEsp32Arc) FirmwareUpdateRoute.Esp32Usb else FirmwareUpdateRoute.Usb
        }

        radioPrefs.isBle() -> {
            if (hardware.isEsp32Arc) {
                FirmwareUpdateRoute.Esp32Ota
            } else {
                FirmwareUpdateRoute.NordicDfu
            }
        }

        radioPrefs.isTcp() -> {
            if (hardware.isEsp32Arc) {
                FirmwareUpdateRoute.Esp32Ota
            } else {
                error("Wi-Fi OTA only supported for ESP32 devices")
            }
        }

        else -> error("Unknown connection type for firmware update")
    }

    internal fun getTarget(address: String): String = when {
        radioPrefs.isSerial() -> ""
        radioPrefs.isBle() -> address
        radioPrefs.isTcp() -> address
        else -> ""
    }
}
