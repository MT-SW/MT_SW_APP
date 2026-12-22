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

import org.meshtastic.core.model.DeviceHardware
import org.meshtastic.core.model.FirmwareRelease
import org.meshtastic.core.model.FirmwareReleaseType

data class FirmwareUpdateActions(
    val onReleaseTypeSelect: (FirmwareReleaseType) -> Unit,
    /** Starts the update; `true` means the user opted into wiping the device as part of it (default off in the UI). */
    val onStartUpdate: (Boolean) -> Unit,
    val onPickFile: () -> Unit,
    /** Saves the update file through a file picker; null where the platform picks the whole drive instead. */
    val onSaveFile: ((String) -> Unit)?,
    /** Pick the device's UF2 volume for a maintenance pass, which vets the drive before writing to it. */
    val onPickVolume: () -> Unit,
    val onBootloaderUpgrade: () -> Unit,
    /** Upgrades the bootloader over BLE, then reinstalls the selected release. */
    val onBleBootloaderUpgrade: () -> Unit,
    /** Picks the user's own firmware file to put back after a bootloader upgrade over BLE. */
    val onBleBootloaderOwnFile: () -> Unit = {},
    val bootloaderPicker: BootloaderPickerState = BootloaderPickerState(),
    val onLoadBootloaderVersions: () -> Unit = {},
    /** A release tag, or null for the latest bootloader. */
    val onChooseBootloaderVersion: (String?) -> Unit = {},
    val onPickBootloaderPackage: () -> Unit = {},
    val savedFirmware: SavedFirmwareState = SavedFirmwareState(),
    val onLoadSavedFirmware: () -> Unit = {},
    val onLoadFirmwareToSave: () -> Unit = {},
    val onSaveFirmware: (DeviceHardware, FirmwareRelease) -> Unit = { _, _ -> },
    val onRemoveSavedFirmware: (SavedFirmware) -> Unit = {},
    val onUseSavedFirmware: (SavedFirmware) -> Unit = {},
    val savedBootloaders: SavedBootloadersState = SavedBootloadersState(),
    val onLoadSavedBootloaders: () -> Unit = {},
    val onLoadModelVersions: (String) -> Unit = {},
    /** Model, release tag and, when it takes another one's place, that model. */
    val onSaveBootloader: (String, String, String?) -> Unit = { _, _, _ -> },
    val onRemoveSavedBootloader: (String) -> Unit = {},
    /** A model, or null for every saved one with an older version. */
    val onUpdateSavedBootloaders: (String?) -> Unit = {},
    /** Model and release tag of a bootloader picked by hand; the firmware file is picked next. */
    val onChooseManualBootloader: (String, String) -> Unit = { _, _ -> },
    /** Runs a cable tool: true erases the memory, false writes the bootloader. See [showNrfDriveTools]. */
    val onRunNrfDriveTool: (Boolean) -> Unit = {},
    /**
     * Gets the firmware to put back afterwards. First: ask for the user's own file. Second: true after an erase, false
     * after the bootloader.
     */
    val onPrepareNrfFirmware: (Boolean, Boolean) -> Unit = { _, _ -> },
    val onWriteNrfFirmware: () -> Unit = {},
    val onStartNrfTool: (Boolean) -> Unit = {},
    val onBleEraseOnly: () -> Unit = {},
    val onCancelNrfTool: () -> Unit = {},
    val showNrfDriveTools: Boolean = false,
    val nrfDriveTool: NrfDriveToolState = NrfDriveToolState.Idle,
    val onConfirmBootloaderUpgrade: () -> Unit,
    /** Leaves the bootloader as it is and moves on to reinstalling the firmware. */
    val onSkipBootloaderUpgrade: () -> Unit,
    val onConfirmLocalFile: () -> Unit,
    val onDismissLocalFile: () -> Unit,
    val onRetry: () -> Unit,
    val onUsbInstead: () -> Unit = {},
    val onUsbPickFile: () -> Unit = {},
    /** Waits again for the flashed device to come back, without flashing it again. */
    val onRetryVerification: () -> Unit,
    val onCancel: () -> Unit,
    /** Opens Chirpy Hop over the screen while an update runs. */
    val onPlayChirpyHop: () -> Unit,
    val onDone: () -> Unit,
    val onDismissBootloaderWarning: () -> Unit,
    /** Turns the own-file mode (file name not compared with the device model) on or off. */
    val onCustomFileModeChange: (Boolean) -> Unit = {},
    val onSelectHardwareKind: (String) -> Unit = {},
    val onSelectDiy: () -> Unit = {},
    /** Opens the radio's Bluetooth settings, where its pairing mode is changed. */
    val onOpenBluetoothSettings: () -> Unit,
    val onSelectPort: (SerialPortChoice) -> Unit = {},
    val onRefreshPorts: () -> Unit = {},
    val onSelectDfuDevice: (DfuDeviceChoice) -> Unit = {},
    /** Null where updating another device is not possible, which hides the button. */
    val onOpenOtherDevice: (() -> Unit)? = null,
    /** Back to the connected device from the other-device choice; null when none is connected. */
    val onShowConnectedDevice: (() -> Unit)? = null,
    val onSelectModel: (DeviceHardware) -> Unit = {},
    val onSelectRelease: (FirmwareRelease) -> Unit = {},
    /** The versions of the chosen channel, for the choice by hand. */
    val versions: List<FirmwareRelease> = emptyList(),
    /** The models a connected device can be given by hand, next to an own file. */
    val connectedModels: List<DeviceHardware> = emptyList(),
)
