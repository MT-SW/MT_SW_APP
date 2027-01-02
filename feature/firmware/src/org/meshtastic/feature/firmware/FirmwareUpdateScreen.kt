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
@file:Suppress("TooManyFunctions", "MultipleEmitters")

package org.meshtastic.feature.firmware

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.NonRestartableComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.collapse
import androidx.compose.ui.semantics.expand
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigationevent.NavigationEventInfo
import androidx.navigationevent.compose.NavigationBackHandler
import androidx.navigationevent.compose.rememberNavigationEventState
import co.touchlab.kermit.Logger
import com.mikepenz.markdown.m3.Markdown
import dev.zacsweers.metrox.viewmodel.metroViewModel
import kotlin.math.abs
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.util.CommonUri
import org.meshtastic.core.model.DeviceHardware
import org.meshtastic.core.model.FirmwareRelease
import org.meshtastic.core.model.FirmwareReleaseType
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.model.versionLabel
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.UiText
import org.meshtastic.core.resources.advanced
import org.meshtastic.core.resources.back
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.dont_show_again_for_device
import org.meshtastic.core.resources.firmware_bootloader_latest_option
import org.meshtastic.core.resources.firmware_bootloader_manual
import org.meshtastic.core.resources.firmware_bootloader_my_file
import org.meshtastic.core.resources.firmware_bootloader_no_release
import org.meshtastic.core.resources.firmware_bootloader_original_warning
import org.meshtastic.core.resources.firmware_bootloader_other_version
import org.meshtastic.core.resources.firmware_bootloader_own_file_info
import org.meshtastic.core.resources.firmware_bootloader_own_file_text
import org.meshtastic.core.resources.firmware_bootloader_own_package
import org.meshtastic.core.resources.firmware_bootloader_risk
import org.meshtastic.core.resources.firmware_bootloader_risk_accept
import org.meshtastic.core.resources.firmware_bootloader_then_firmware
import org.meshtastic.core.resources.firmware_bootloader_usb_info
import org.meshtastic.core.resources.firmware_bootloader_usb_text
import org.meshtastic.core.resources.firmware_bootloader_use_original
import org.meshtastic.core.resources.firmware_bootloader_which
import org.meshtastic.core.resources.firmware_hardware_diy
import org.meshtastic.core.resources.firmware_hardware_kind_hint
import org.meshtastic.core.resources.firmware_hardware_kind_info
import org.meshtastic.core.resources.firmware_hardware_kind_own_file_only
import org.meshtastic.core.resources.firmware_hardware_kind_title
import org.meshtastic.core.resources.firmware_maintenance_bootloader_available
import org.meshtastic.core.resources.firmware_maintenance_bootloader_installed
import org.meshtastic.core.resources.firmware_maintenance_bootloader_last_fault
import org.meshtastic.core.resources.firmware_maintenance_bootloader_latest_hint
import org.meshtastic.core.resources.firmware_maintenance_bootloader_up_to_date
import org.meshtastic.core.resources.firmware_maintenance_bootloader_up_to_date_hint
import org.meshtastic.core.resources.firmware_maintenance_upgrade_bootloader_action
import org.meshtastic.core.resources.firmware_maintenance_upgrade_confirm_text
import org.meshtastic.core.resources.firmware_maintenance_upgrade_confirm_title
import org.meshtastic.core.resources.firmware_nrf_tools_bootloader
import org.meshtastic.core.resources.firmware_recovery_button
import org.meshtastic.core.resources.firmware_recovery_explanation
import org.meshtastic.core.resources.firmware_source_mtsw
import org.meshtastic.core.resources.firmware_source_original
import org.meshtastic.core.resources.firmware_standalone_esp_ota_body
import org.meshtastic.core.resources.firmware_standalone_esp_ota_title
import org.meshtastic.core.resources.firmware_update_alpha
import org.meshtastic.core.resources.firmware_update_architecture
import org.meshtastic.core.resources.firmware_update_bluetooth_unsupported
import org.meshtastic.core.resources.firmware_update_bootloader_installed
import org.meshtastic.core.resources.firmware_update_bootloader_latest
import org.meshtastic.core.resources.firmware_update_bootloader_older_than
import org.meshtastic.core.resources.firmware_update_checking
import org.meshtastic.core.resources.firmware_update_checklist_app_open
import org.meshtastic.core.resources.firmware_update_checklist_ble_nearby
import org.meshtastic.core.resources.firmware_update_checklist_power
import org.meshtastic.core.resources.firmware_update_checklist_title
import org.meshtastic.core.resources.firmware_update_checklist_usb
import org.meshtastic.core.resources.firmware_update_checklist_wifi_network
import org.meshtastic.core.resources.firmware_update_choose_port_empty
import org.meshtastic.core.resources.firmware_update_choose_port_info
import org.meshtastic.core.resources.firmware_update_choose_port_refresh
import org.meshtastic.core.resources.firmware_update_choose_port_text
import org.meshtastic.core.resources.firmware_update_choose_port_title
import org.meshtastic.core.resources.firmware_update_confirm_file_button
import org.meshtastic.core.resources.firmware_update_confirm_file_message
import org.meshtastic.core.resources.firmware_update_confirm_file_title
import org.meshtastic.core.resources.firmware_update_connected_device
import org.meshtastic.core.resources.firmware_update_custom_file_summary
import org.meshtastic.core.resources.firmware_update_custom_file_title
import org.meshtastic.core.resources.firmware_update_details
import org.meshtastic.core.resources.firmware_update_device
import org.meshtastic.core.resources.firmware_update_dfu_none
import org.meshtastic.core.resources.firmware_update_dfu_scan
import org.meshtastic.core.resources.firmware_update_dfu_scanning
import org.meshtastic.core.resources.firmware_update_dfu_stop
import org.meshtastic.core.resources.firmware_update_dfu_title
import org.meshtastic.core.resources.firmware_update_dfu_update_mode
import org.meshtastic.core.resources.firmware_update_done
import org.meshtastic.core.resources.firmware_update_esp_full_bin_body
import org.meshtastic.core.resources.firmware_update_esp_full_bin_title
import org.meshtastic.core.resources.firmware_update_get_hint
import org.meshtastic.core.resources.firmware_update_keep_going
import org.meshtastic.core.resources.firmware_update_local_file
import org.meshtastic.core.resources.firmware_update_mode_bluetooth
import org.meshtastic.core.resources.firmware_update_mode_usb
import org.meshtastic.core.resources.firmware_update_model_pick
import org.meshtastic.core.resources.firmware_update_model_search
import org.meshtastic.core.resources.firmware_update_model_title
import org.meshtastic.core.resources.firmware_update_models_loading
import org.meshtastic.core.resources.firmware_update_needs_pin_text
import org.meshtastic.core.resources.firmware_update_needs_pin_title
import org.meshtastic.core.resources.firmware_update_nightly
import org.meshtastic.core.resources.firmware_update_not_in_update_mode_message
import org.meshtastic.core.resources.firmware_update_not_in_update_mode_title
import org.meshtastic.core.resources.firmware_update_other_device
import org.meshtastic.core.resources.firmware_update_own_file_warning_body
import org.meshtastic.core.resources.firmware_update_own_file_warning_title
import org.meshtastic.core.resources.firmware_update_rak4631_bootloader_hint
import org.meshtastic.core.resources.firmware_update_reconnect_needs_selection
import org.meshtastic.core.resources.firmware_update_release_notes
import org.meshtastic.core.resources.firmware_update_reset_not_applied
import org.meshtastic.core.resources.firmware_update_restarts_note
import org.meshtastic.core.resources.firmware_update_running
import org.meshtastic.core.resources.firmware_update_select_file
import org.meshtastic.core.resources.firmware_update_slow_bootloader_hint
import org.meshtastic.core.resources.firmware_update_source_local
import org.meshtastic.core.resources.firmware_update_stable
import org.meshtastic.core.resources.firmware_update_stop
import org.meshtastic.core.resources.firmware_update_stop_text
import org.meshtastic.core.resources.firmware_update_stop_title
import org.meshtastic.core.resources.firmware_update_success_reset_not_applied
import org.meshtastic.core.resources.firmware_update_success_reset_unconfirmed
import org.meshtastic.core.resources.firmware_update_success_wiped
import org.meshtastic.core.resources.firmware_update_target
import org.meshtastic.core.resources.firmware_update_title
import org.meshtastic.core.resources.firmware_update_try_again
import org.meshtastic.core.resources.firmware_update_unidentified_summary
import org.meshtastic.core.resources.firmware_update_unidentified_title
import org.meshtastic.core.resources.firmware_update_unsupported_in_browser
import org.meshtastic.core.resources.firmware_update_unsupported_transport
import org.meshtastic.core.resources.firmware_update_up_to_date
import org.meshtastic.core.resources.firmware_update_update
import org.meshtastic.core.resources.firmware_update_usb_bootloader_warning
import org.meshtastic.core.resources.firmware_update_usb_hint
import org.meshtastic.core.resources.firmware_update_usb_instead
import org.meshtastic.core.resources.firmware_update_usb_pick_file
import org.meshtastic.core.resources.firmware_update_usb_unsupported
import org.meshtastic.core.resources.firmware_update_verification_failed
import org.meshtastic.core.resources.firmware_update_version_available
import org.meshtastic.core.resources.firmware_update_version_none
import org.meshtastic.core.resources.firmware_update_version_older
import org.meshtastic.core.resources.firmware_update_version_title
import org.meshtastic.core.resources.firmware_update_wipe_ble_detail
import org.meshtastic.core.resources.firmware_update_wipe_confirm_button
import org.meshtastic.core.resources.firmware_update_wipe_confirm_title
import org.meshtastic.core.resources.firmware_update_wipe_confirm_warning
import org.meshtastic.core.resources.firmware_update_wipe_label
import org.meshtastic.core.resources.firmware_update_wipe_usb_detail
import org.meshtastic.core.resources.firmware_usb_choose_drive
import org.meshtastic.core.resources.firmware_usb_choose_drive_bootloader
import org.meshtastic.core.resources.firmware_usb_choose_drive_erase
import org.meshtastic.core.resources.firmware_usb_choose_drive_firmware
import org.meshtastic.core.resources.firmware_usb_drive_read
import org.meshtastic.core.resources.firmware_usb_install_bootloader
import org.meshtastic.core.resources.firmware_usb_save_firmware
import org.meshtastic.core.resources.firmware_usb_step_check_bootloader
import org.meshtastic.core.resources.firmware_usb_step_choose_drive
import org.meshtastic.core.resources.firmware_usb_step_done
import org.meshtastic.core.resources.firmware_usb_step_install_bootloader
import org.meshtastic.core.resources.firmware_usb_step_install_bootloader_body
import org.meshtastic.core.resources.firmware_usb_step_install_bootloader_pending
import org.meshtastic.core.resources.firmware_usb_step_save
import org.meshtastic.core.resources.firmware_usb_step_save_text
import org.meshtastic.core.resources.firmware_usb_step_update_mode
import org.meshtastic.core.resources.firmware_usb_step_update_mode_done
import org.meshtastic.core.resources.firmware_usb_title_bootloader
import org.meshtastic.core.resources.firmware_usb_title_erase
import org.meshtastic.core.resources.firmware_usb_title_firmware
import org.meshtastic.core.resources.learn_more
import org.meshtastic.core.resources.next
import org.meshtastic.core.resources.open_bluetooth_settings
import org.meshtastic.core.resources.skip
import org.meshtastic.core.resources.unknown
import org.meshtastic.core.resources.unknown_device
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.ButtonRow
import org.meshtastic.core.ui.component.DeviceHardwareImage
import org.meshtastic.core.ui.component.DropdownMenu
import org.meshtastic.core.ui.component.ExpandMotion
import org.meshtastic.core.ui.component.FloatingBarUnderlap
import org.meshtastic.core.ui.component.IndeterminateProgressLine
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.InfoWindow
import org.meshtastic.core.ui.component.InputFieldShape
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.PickField
import org.meshtastic.core.ui.component.ProgressLine
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.SegmentedButton
import org.meshtastic.core.ui.component.SidedRow
import org.meshtastic.core.ui.component.SosBarAction
import org.meshtastic.core.ui.component.StyledCard
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.component.Switch
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.component.buttonsAlignment
import org.meshtastic.core.ui.component.buttonsOnLeft
import org.meshtastic.core.ui.component.elementLook
import org.meshtastic.core.ui.component.floatingBarEndPadding
import org.meshtastic.core.ui.component.inputFieldColors
import org.meshtastic.core.ui.component.mainActionShadow
import org.meshtastic.core.ui.component.popIn
import org.meshtastic.core.ui.component.rememberMotionScale
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.game.MtswGame
import org.meshtastic.core.ui.game.MtswGameDialog
import org.meshtastic.core.ui.icon.ArrowBack
import org.meshtastic.core.ui.icon.Bluetooth
import org.meshtastic.core.ui.icon.Check
import org.meshtastic.core.ui.icon.CheckCircle
import org.meshtastic.core.ui.icon.Close
import org.meshtastic.core.ui.icon.ExpandLess
import org.meshtastic.core.ui.icon.ExpandMore
import org.meshtastic.core.ui.icon.Folder
import org.meshtastic.core.ui.icon.HardwareModel
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.Info
import org.meshtastic.core.ui.icon.LinkTilted
import org.meshtastic.core.ui.icon.MeshRadioSearch
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Refresh
import org.meshtastic.core.ui.icon.Search
import org.meshtastic.core.ui.icon.SystemUpdate
import org.meshtastic.core.ui.icon.Usb
import org.meshtastic.core.ui.icon.Warning
import org.meshtastic.core.ui.icon.Wifi
import org.meshtastic.core.ui.theme.LocalMonospaceFontFamily
import org.meshtastic.core.ui.theme.primaryText
import org.meshtastic.core.ui.util.KeepScreenOn
import org.meshtastic.core.ui.util.keepScreenOnWhile
import org.meshtastic.core.ui.util.rememberOpenDocumentTreeLauncher
import org.meshtastic.core.ui.util.rememberOpenFileLauncher
import org.meshtastic.core.ui.util.rememberOpenUrl
import org.meshtastic.core.ui.util.rememberSaveFileLauncher
import org.meshtastic.feature.firmware.backup.DeviceBackupCard
import org.meshtastic.feature.firmware.esp32usb.Esp32ToolsCard
import org.meshtastic.feature.firmware.esp32usb.Esp32UsbOptionsCard
import org.meshtastic.feature.firmware.game.ChirpyHopDialog
import org.meshtastic.feature.firmware.game.ChirpyHopPlayButton
import org.meshtastic.feature.firmware.game.ChirpyHopUpdatePhase
import org.meshtastic.feature.firmware.game.LocalOurGame
import org.meshtastic.feature.firmware.game.toChirpyHopStatus
import kotlin.math.roundToInt

/**
 * Flashing instructions for the OTAFIX 2.1 bootloader, which lifts the BLE DFU MTU cap (20-byte → 244-byte packets,
 * ~10× faster updates). Offered on the Success screen after a low-speed transfer — never mid-upload, where leaving the
 * app could drop the DFU link and brick the device.
 */
private const val OTAFIX_BOOTLOADER_URL =
    "https://github.com/meshtastic/nRF52_Bootloader/blob/master/changelog.md#otafix-21"

private const val BOOTLOADER_UPDATE_DOCS_URL =
    "https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/"

@Composable
@Suppress("LongMethod")
fun FirmwareUpdateScreen(
    onNavigateUp: () -> Unit,
    onOpenBluetoothSettings: () -> Unit,
    viewModel: FirmwareUpdateViewModel,
    modifier: Modifier = Modifier,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val selectedReleaseType by viewModel.selectedReleaseType.collectAsStateWithLifecycle()
    val deviceHardware by viewModel.deviceHardware.collectAsStateWithLifecycle()
    val currentVersion by viewModel.currentFirmwareVersion.collectAsStateWithLifecycle()
    val bootloaderFault by viewModel.bootloaderFault.collectAsStateWithLifecycle()
    val selectedRelease by viewModel.selectedRelease.collectAsStateWithLifecycle()
    val pendingLocalFirmwareFile by viewModel.pendingLocalFirmwareFile.collectAsStateWithLifecycle()
    val nightlyUnlocked by viewModel.nightlyUnlocked.collectAsStateWithLifecycle()

    var showExitConfirmation by remember { mutableStateOf(false) }
    var showChirpyHop by rememberSaveable { mutableStateOf(false) }
    val chirpyHopBestScore by viewModel.chirpyHopBestScore.collectAsStateWithLifecycle()

    val filePickerLauncher = rememberOpenFileLauncher { uri: CommonUri? ->
        uri?.let { viewModel.prepareLocalFirmwareFile(it) }
    }

    val bootloaderFileLauncher = rememberOpenFileLauncher { uri: CommonUri? ->
        uri?.let { viewModel.prepareLocalFirmwareFile(it, afterBootloader = true) }
    }

    val bootloaderPackageLauncher = rememberOpenFileLauncher { uri: CommonUri? ->
        uri?.let { viewModel.chooseOwnBootloaderFile(it) }
    }
    val bootloaderPicker by viewModel.bootloaderPicker.collectAsStateWithLifecycle()

    val usbFileLauncher = rememberOpenFileLauncher { uri: CommonUri? ->
        uri?.let { viewModel.updateOverUsbFromFile(it) }
    }
    val saveFileLauncher = rememberSaveFileLauncher { uri -> viewModel.saveDfuFile(uri) }

    // USB passes pick the whole volume, not a filename, so the app can read INFO_UF2.TXT and confirm it really is the
    // device's update drive before writing anything to it.
    val volumePickerLauncher = rememberOpenDocumentTreeLauncher { uri ->
        uri?.let { viewModel.writeToVolume(it) }
    }

    val channelReleases by viewModel.channelReleases.collectAsStateWithLifecycle()
    val connectedModels by viewModel.connectedModels.collectAsStateWithLifecycle()
    val baseActions =
        remember(viewModel, onNavigateUp, onOpenBluetoothSettings) {
            FirmwareUpdateActions(
                onReleaseTypeSelect = viewModel::setReleaseType,
                onStartUpdate = viewModel::startUpdate,
                onPickFile = {
                    if (state is FirmwareUpdateState.Ready) {
                        filePickerLauncher("*/*")
                    }
                },
                onSaveFile =
                if (viewModel.picksUsbVolume) {
                    null
                } else {
                    { fileName -> saveFileLauncher(fileName, UF2_MIME_TYPE) }
                },
                onPickVolume = volumePickerLauncher,
                onBootloaderUpgrade = viewModel::startBootloaderUpgrade,
                onBleBootloaderUpgrade = viewModel::startBleBootloaderUpgrade,
                onBleBootloaderOwnFile = { bootloaderFileLauncher("*/*") },
                onLoadBootloaderVersions = viewModel::loadBootloaderVersions,
                onChooseBootloaderVersion = viewModel::chooseBootloaderVersion,
                onPickBootloaderPackage = { bootloaderPackageLauncher("*/*") },
                onConfirmBootloaderUpgrade = viewModel::confirmBootloaderUpgrade,
                onSkipBootloaderUpgrade = viewModel::skipBootloaderUpgrade,
                onConfirmLocalFile = viewModel::confirmLocalFirmwareFile,
                onDismissLocalFile = viewModel::dismissLocalFirmwareFile,
                onRetry = viewModel::retryAfterError,
                onUsbInstead = viewModel::updateOverUsbInstead,
                onUsbPickFile = { usbFileLauncher("*/*") },
                onRetryVerification = viewModel::retryVerification,
                onCancel = { showExitConfirmation = true },
                onPlayChirpyHop = { showChirpyHop = true },
                onDone = { onNavigateUp() },
                onDismissBootloaderWarning = viewModel::dismissBootloaderWarningForCurrentDevice,
                onCustomFileModeChange = viewModel::setCustomFileMode,
                onSelectHardwareKind = viewModel::selectHardwareKind,
                onSelectDiy = viewModel::selectStandaloneDiy,
                onOpenBluetoothSettings = onOpenBluetoothSettings,
                onSelectPort = viewModel::selectStandalonePort,
                onSelectDfuDevice = viewModel::selectStandaloneDfuDevice,
                onOpenOtherDevice = viewModel::openOtherDeviceChoice.takeIf { viewModel.otherDeviceAvailable },
                onShowConnectedDevice = viewModel::checkForUpdates.takeIf { viewModel.connectedDeviceAvailable },
                onRefreshPorts = viewModel::refreshPorts,
                onSelectModel = viewModel::selectStandaloneModel,
                onSelectRelease = viewModel::selectStandaloneRelease,
            )
        }
    val savedBootloaders by viewModel.savedBootloaders.collectAsStateWithLifecycle()
    val nrfDriveTool by viewModel.nrfDriveToolState.collectAsStateWithLifecycle()
    val savedFirmware by viewModel.savedFirmware.collectAsStateWithLifecycle()
    var erasing by rememberSaveable { mutableStateOf(false) }
    val nrfToolPicker = rememberOpenDocumentTreeLauncher { uri ->
        uri?.let { viewModel.runNrfDriveTool(erasing, it) }
    }
    val nrfFirmwarePicker = rememberOpenDocumentTreeLauncher { uri ->
        uri?.let { viewModel.writeNrfToolFirmware(it) }
    }
    val nrfFilePicker = rememberOpenFileLauncher { uri: CommonUri? ->
        uri?.let { viewModel.prepareNrfToolFirmware(it) }
    }
    val actions =
        baseActions.copy(
            versions = channelReleases,
            connectedModels = connectedModels,
            bootloaderPicker = bootloaderPicker,
            savedBootloaders = savedBootloaders,
            savedFirmware = savedFirmware,
            onLoadSavedFirmware = viewModel::loadSavedFirmware,
            onLoadFirmwareToSave = viewModel::loadFirmwareToSave,
            onSaveFirmware = viewModel::saveFirmware,
            onRemoveSavedFirmware = viewModel::removeSavedFirmware,
            onUseSavedFirmware = viewModel::useSavedFirmware,
            onLoadSavedBootloaders = viewModel::loadSavedBootloaders,
            onSaveBootloader = viewModel::saveBootloader,
            onRemoveSavedBootloader = viewModel::removeSavedBootloader,
            onUpdateSavedBootloaders = viewModel::updateSavedBootloaders,
            onLoadModelVersions = viewModel::loadModelVersions,
            onChooseManualBootloader = viewModel::chooseManualBootloader,
            showNrfDriveTools = viewModel.supportsNrfDriveTools,
            nrfDriveTool = nrfDriveTool,
            onRunNrfDriveTool = { erase ->
                erasing = erase
                nrfToolPicker()
            },
            onPrepareNrfFirmware = { ownFile, erase ->
                viewModel.setNrfToolErase(erase)
                if (ownFile) nrfFilePicker("*/*") else viewModel.prepareNrfToolFirmware()
            },
            onWriteNrfFirmware = { nrfFirmwarePicker() },
            onStartNrfTool = viewModel::startNrfDriveTool,
            onBleEraseOnly = { viewModel.startBleErase(withFirmware = false) },
            onCancelNrfTool = viewModel::resetNrfDriveTool,
        )

    val keepOn = shouldKeepFirmwareScreenOn(state) || nrfDriveTool.isBusy
    KeepScreenOn(keepOn)

    val backHandlerState = rememberNavigationEventState(NavigationEventInfo.None)
    NavigationBackHandler(
        state = backHandlerState,
        isBackEnabled = keepOn,
        onBackCompleted = { showExitConfirmation = true },
    )

    if (showExitConfirmation) {
        MeshtasticDialog(
            onDismiss = { showExitConfirmation = false },
            title = stringResource(Res.string.firmware_update_stop_title),
            message = stringResource(Res.string.firmware_update_stop_text),
            confirmText = stringResource(Res.string.firmware_update_stop),
            onConfirm = {
                showExitConfirmation = false
                viewModel.cancelUpdate()
                onNavigateUp()
            },
            dismissText = stringResource(Res.string.firmware_update_keep_going),
        )
    }

    pendingLocalFirmwareFile?.let { pendingFile ->
        LocalFirmwareFileConfirmationDialog(
            pendingFile = pendingFile,
            onConfirm = actions.onConfirmLocalFile,
            onDismiss = actions.onDismissLocalFile,
        )
    }

    val chirpyHopStatus = state.toChirpyHopStatus()
    if (showChirpyHop) {
        if (chirpyHopStatus == null) {
            LaunchedEffect(Unit) { showChirpyHop = false }
        } else if (selectedReleaseType == FirmwareReleaseType.MTSW) {
            MtswGameDialog(
                game = MtswGame.CATCH,
                onClose = { showChirpyHop = false },
                modifier = Modifier.keepScreenOnWhile(chirpyHopStatus.phase == ChirpyHopUpdatePhase.Active),
                status = chirpyHopStatus.message.asString(),
                progress = chirpyHopStatus.progress,
            )
        } else {
            ChirpyHopDialog(
                status = chirpyHopStatus,
                bestScore = chirpyHopBestScore,
                onScore = viewModel::recordChirpyHopScore,
                onClose = { showChirpyHop = false },
            )
        }
    }

    val standaloneChoice by viewModel.standaloneChoice.collectAsStateWithLifecycle()
    CompositionLocalProvider(
        LocalStandaloneChoice provides standaloneChoice,
        LocalOurGame provides (selectedReleaseType == FirmwareReleaseType.MTSW),
    ) {
        FirmwareUpdateScaffold(
            modifier = modifier,
            onNavigateUp = onNavigateUp,
            state = state,
            selectedReleaseType = selectedReleaseType,
            showNightly = nightlyUnlocked,
            actions = actions,
            deviceHardware = deviceHardware,
            currentVersion = currentVersion,
            selectedRelease = selectedRelease,
            bootloaderFault = bootloaderFault,
        )
    }
}

@Composable
private fun LocalFirmwareFileConfirmationDialog(
    pendingFile: PendingLocalFirmwareFile,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    MeshtasticDialog(
        onDismiss = onDismiss,
        title = stringResource(Res.string.firmware_update_confirm_file_title),
        confirmText = stringResource(Res.string.firmware_update_confirm_file_button),
        onConfirm = onConfirm,
        dismissText = stringResource(Res.string.cancel),
        text = {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = stringResource(Res.string.firmware_update_confirm_file_message),
                    style = MaterialTheme.typography.bodyMedium,
                )
                if (pendingFile.ownFile) {
                    Spacer(Modifier.height(12.dp))
                    OwnFileWarning()
                }
                Spacer(Modifier.height(12.dp))
                SelectionContainer {
                    Text(
                        text = pendingFile.fileName,
                        modifier = Modifier.fillMaxWidth(),
                        style = MaterialTheme.typography.bodyMedium,
                        fontFamily = LocalMonospaceFontFamily.current,
                    )
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    text = stringResource(Res.string.firmware_update_device, pendingFile.deviceName),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = stringResource(Res.string.firmware_update_target, pendingFile.platformioTarget),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        },
    )
}

@Composable
@Suppress("LongMethod")
private fun FirmwareUpdateScaffold(
    onNavigateUp: () -> Unit,
    state: FirmwareUpdateState,
    selectedReleaseType: FirmwareReleaseType,
    showNightly: Boolean,
    actions: FirmwareUpdateActions,
    deviceHardware: DeviceHardware?,
    currentVersion: String?,
    selectedRelease: FirmwareRelease?,
    bootloaderFault: BootloaderFault?,
    modifier: Modifier = Modifier,
) {
    FloatingBarUnderlap()
    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(Res.string.firmware_update_title)) },
                navigationIcon = {
                    // The same gate as the back gesture: leaving mid-update asks first.
                    IconButton(
                        onClick = {
                            val busy = shouldKeepFirmwareScreenOn(state) || actions.nrfDriveTool.isBusy
                            if (busy) actions.onCancel() else onNavigateUp()
                        },
                    ) {
                        Icon(MeshtasticIcons.ArrowBack, contentDescription = stringResource(Res.string.back))
                    }
                },
                actions = {
                    if (!shouldKeepFirmwareScreenOn(state)) SavedBootloadersAction(actions)
                    SosBarAction()
                },
            )
        },
    ) { padding ->
        Column(
            modifier =
            Modifier.padding(padding)
                .fillMaxSize()
                .verticalScrollWithBar(rememberScrollState(), sideMargin = 16.dp)
                .padding(horizontal = 24.dp)
                .floatingBarEndPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // MT_SW: the card, the pickers and the page below change in one step (see rememberShownPage): everything
            // fades out, takes its new place with one movement and fades in.
            val shown = rememberShownPage(state, selectedReleaseType)
            // While the port of another device is being chosen, the card must not show the connected one.
            val choosingOther = shown.page.state is FirmwareUpdateState.ChoosePort
            val unknownDevice = DeviceHardware(displayName = stringResource(Res.string.unknown_device))
            val shownHardware = if (choosingOther) unknownDevice else deviceHardware
            if (shownHardware != null) {
                Spacer(Modifier.height(16.dp))
                val showReleaseSelector = offersChannels(shown.page.state)
                DeviceInfoCard(
                    deviceHardware = shownHardware,
                    release = if (choosingOther) null else selectedRelease,
                    currentFirmwareVersion = if (choosingOther) null else currentVersion,
                    selectedReleaseType = selectedReleaseType,
                    bootloader = (shown.page.state as? FirmwareUpdateState.Ready)?.bootloader,
                    // Only Ready's release is the selected channel's; a channel switch checks again first.
                    showUpdateStatus = showReleaseSelector && state is FirmwareUpdateState.Ready,
                    keepUpdateStatus = showReleaseSelector,
                    contentModifier = Modifier.graphicsLayer { alpha = shown.card.value },
                )
                Spacer(Modifier.height(16.dp))
                Box(Modifier.fillMaxWidth().glideHeight(bleed = 8.dp)) {
                    if (showReleaseSelector) {
                        Column(Modifier.graphicsLayer { alpha = shown.selector.value }) {
                            ReleaseTypeSelector(selectedReleaseType, showNightly, actions.onReleaseTypeSelect)
                            Spacer(Modifier.height(16.dp))
                        }
                    }
                }
            }

            Box(contentAlignment = Alignment.TopCenter) {
                FirmwareUpdateContent(state = state, shown = shown, actions = actions)
            }
            bootloaderFault
                ?.takeUnless {
                    state is FirmwareUpdateState.Idle ||
                        state is FirmwareUpdateState.Checking ||
                        state is FirmwareUpdateState.Ready
                }
                .let { fault -> ExpandMotion(value = fault) { BootloaderFaultLine(it) } }
        }
    }
}

private fun shouldKeepFirmwareScreenOn(state: FirmwareUpdateState): Boolean = when (state) {
    is FirmwareUpdateState.Downloading,
    is FirmwareUpdateState.Processing,
    is FirmwareUpdateState.Updating,
    is FirmwareUpdateState.Verifying,
    -> true

    // A maintenance pass is mid-sequence: the device may already have no application, and the pass queue lives in
    // the
    // ViewModel, so letting the screen sleep (and the ViewModel clear) would strand the device.
    is FirmwareUpdateState.AwaitingFileSave -> state.step.isDestructive || state.retryMessage != null

    // The device is sitting in update mode with the rest of the sequence queued in the ViewModel.
    is FirmwareUpdateState.ReviewingBootloader -> true

    else -> false
}

@Suppress("LongMethod")
@Composable
private fun FirmwareUpdateContent(
    state: FirmwareUpdateState,
    shown: ShownPage,
    actions: FirmwareUpdateActions,
) {
    // Switching the channel or the source checks again. What was on the screen stays there, dimmed and not to be
    // touched, until the new one is ready: swapping everything for a spinner and back was two hard jumps.
    val held = remember { HeldReady() }
    val checking = state is FirmwareUpdateState.Checking || state is FirmwareUpdateState.Idle
    if (state is FirmwareUpdateState.Ready) {
        held.ready = state
    } else if (!checking) {
        held.ready = null
    }
    val previous = held.ready.takeIf { checking }
    val scale = rememberMotionScale(UiOptions.PAGE_MOTION_SCALE)
    val lineAlpha by
        animateFloatAsState(
            if (previous != null) 1f else 0f,
            tween((FADE_OUT_MS * scale).roundToInt()),
            label = "firmwareLine",
        )
    Box(Modifier.fillMaxWidth().height(4.dp)) {
        if (previous != null || lineAlpha > 0f) {
            IndeterminateProgressLine(modifier = Modifier.fillMaxWidth().graphicsLayer { alpha = lineAlpha })
        }
    }

    FirmwareContentColumn(
        state = shown.page.state,
        selectedReleaseType = shown.page.type,
        actions = actions,
        waiting = shown.waiting,
        // Only what changes fades; the two tabs and the download hint above it stay where they are.
        changing = Modifier.graphicsLayer { alpha = shown.body.value },
    )
}

/** The channels and the source are offered before a run; recovery takes the stored channel, so not there. */
private fun offersChannels(state: FirmwareUpdateState): Boolean = (
    state is FirmwareUpdateState.Ready ||
        state is FirmwareUpdateState.Idle ||
        state is FirmwareUpdateState.Checking
    ) &&
    (state as? FirmwareUpdateState.Ready)?.isRecovery != true

/** What is on the screen now, and how visible its three parts are. */
private class ShownPage(
    val page: FirmwarePage,
    val waiting: Boolean,
    val card: Animatable<Float, AnimationVector1D>,
    val selector: Animatable<Float, AnimationVector1D>,
    val body: Animatable<Float, AnimationVector1D>,
)

/**
 * MT_SW: one change at a time. What is on the screen fades out whole, only then the new content takes its place and
 * fades in: the card, the pickers and the page below at the same moment, so nothing moves on its own. The steps in
 * between (the channel already switched, the check still running) do not restart it.
 */
@Composable
private fun rememberShownPage(state: FirmwareUpdateState, selectedReleaseType: FirmwareReleaseType): ShownPage {
    val checking = state is FirmwareUpdateState.Checking || state is FirmwareUpdateState.Idle
    val scale = rememberMotionScale(UiOptions.PAGE_MOTION_SCALE)
    val latest = FirmwarePage(state, selectedReleaseType)
    val current by rememberUpdatedState(latest)
    var shown by remember { mutableStateOf(latest) }
    val card = remember { Animatable(1f) }
    val selector = remember { Animatable(1f) }
    val body = remember { Animatable(1f) }
    val key = latest.key()
    LaunchedEffect(key, scale) {
        fun millis(base: Int) = (base * scale).roundToInt()
        suspend fun fade(target: Float, ms: Int, parts: List<Animatable<Float, AnimationVector1D>>) = coroutineScope {
            parts.forEach { launch { it.animateTo(target, tween(millis(ms))) } }
        }
        when {
            key == shown.key() -> fade(1f, FADE_IN_MS, listOf(card, selector, body))

            // Only ever down: a page already half gone does not come back while the check runs.
            checking -> fade(minOf(body.value, WAITING_ALPHA), FADE_OUT_MS, listOf(body))

            else -> {
                val leaving =
                    listOfNotNull(
                        body,
                        card.takeIf {
                            (current.state is FirmwareUpdateState.ChoosePort) !=
                                (shown.state is FirmwareUpdateState.ChoosePort)
                        },
                        selector.takeIf { offersChannels(current.state) != offersChannels(shown.state) },
                    )
                fade(0f, FADE_OUT_MS, leaving)
                delay(SETTLE_MILLIS)
                shown = current
                // The new content is built unseen first, so the time of building it is not taken from the fade.
                withFrameNanos {}
                withFrameNanos {}
                fade(1f, FADE_IN_MS, listOf(card, selector, body))
            }
        }
    }
    // The same page keeps showing what is new on it (progress); another one waits for its turn.
    val page = if (key == shown.key()) latest else shown
    SideEffect { if (key == shown.key()) shown = latest }
    return ShownPage(page, key != shown.key(), card, selector, body)
}

private class GlideHolder {
    var height: Animatable<Int, AnimationVector1D>? = null
}

/**
 * MT_SW: a change of height happens gradually, and what does not fit yet is not drawn: what is below moves by exactly
 * the same steps and nothing is drawn over it. Used for the card and the pickers, so they move as one. A part that
 * already opens by itself (small steps) is followed at once. [bleed] leaves room for shadows.
 */
@Composable
private fun Modifier.glideHeight(bleed: Dp = 0.dp): Modifier {
    val scale = rememberMotionScale(UiOptions.PAGE_MOTION_SCALE)
    val scope = rememberCoroutineScope()
    val holder = remember { GlideHolder() }
    if (scale <= 0f) return this
    return drawWithContent {
        val room = bleed.toPx()
        clipRect(-room, -room, size.width + room, size.height + room) { this@drawWithContent.drawContent() }
    }
        .layout { measurable, constraints ->
            val placeable = measurable.measure(constraints)
            if (isLookingAhead) {
                return@layout layout(placeable.width, placeable.height) { placeable.place(0, 0) }
            }
            val height =
                holder.height ?: Animatable(placeable.height, Int.VectorConverter).also { holder.height = it }
            if (height.targetValue != placeable.height) {
                val small = abs(placeable.height - height.targetValue) < GLIDE_STEP.roundToPx()
                scope.launch {
                    if (small && !height.isRunning) {
                        height.snapTo(placeable.height)
                    } else {
                        height.animateTo(
                            placeable.height,
                            tween((FADE_IN_MS * scale).roundToInt(), easing = FastOutSlowInEasing),
                        )
                    }
                }
            }
            layout(placeable.width, height.value) { placeable.place(0, 0) }
        }
}

private val GLIDE_STEP = 12.dp

private class HeldReady {
    var ready: FirmwareUpdateState.Ready? = null
}

private data class FirmwarePage(val state: FirmwareUpdateState, val type: FirmwareReleaseType) {
    /** What counts as another page. The steps of a running update are one page, so its opened parts stay open. */
    fun key(): Any = when (state) {
        is FirmwareUpdateState.Ready -> listOf("ready", type, state.release?.id, state.deviceHardware)

        is FirmwareUpdateState.ChoosePort -> "port"

        FirmwareUpdateState.Idle,
        FirmwareUpdateState.Checking,
        -> "checking"

        // The steps of a run share a page; how it ends is another one.
        else -> if (state.runningStep() != null) "run" else state::class
    }
}

/** How long the old content takes to go and the new one to come, at animation scale 1. */
private const val FADE_OUT_MS = 280
private const val FADE_IN_MS = 500
private const val SETTLE_MILLIS = 60L
private const val WAITING_ALPHA = 0.3f
private const val STALE_ALPHA = 0.4f
private const val STATUS_OUT_MS = 250
private const val STATUS_IN_MS = 400

@Composable
@Suppress("ModifierNaming")
private fun FirmwareContentColumn(
    state: FirmwareUpdateState,
    selectedReleaseType: FirmwareReleaseType,
    actions: FirmwareUpdateActions,
    waiting: Boolean,
    changing: Modifier = Modifier,
) {
    Column(
        modifier =
        Modifier.fillMaxWidth().pointerInput(waiting) {
            if (waiting) {
                awaitPointerEventScope {
                    while (true) awaitPointerEvent(PointerEventPass.Initial).changes.forEach { it.consume() }
                }
            }
        },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
    ) {
        val onPlayChirpyHop =
            actions.onPlayChirpyHop.takeIf { state.toChirpyHopStatus()?.phase == ChirpyHopUpdatePhase.Active }
        val showTabs =
            actions.onOpenOtherDevice != null &&
                (state is FirmwareUpdateState.Ready || state is FirmwareUpdateState.ChoosePort)
        if (showTabs) {
            val otherSelected = state is FirmwareUpdateState.ChoosePort || LocalStandaloneChoice.current != null
            DeviceModeTabs(
                otherSelected = otherSelected,
                onShowConnectedDevice = actions.onShowConnectedDevice,
                onShowOther = actions.onOpenOtherDevice,
            )
            Spacer(Modifier.height(16.dp))
        }
        if (state is FirmwareUpdateState.Ready || state is FirmwareUpdateState.ChoosePort) {
            FirmwareDownloadHint()
            Spacer(Modifier.height(16.dp))
        }
        // Held here so an opened Details stays open as the run moves on, and into the failure that ends it.
        var detailsExpanded by rememberSaveable { mutableStateOf(false) }
        Column(modifier = changing.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            val step = state.runningStep()
            if (step != null) {
                ProgressContent(
                    stage = step.stage,
                    progressState = step.progressState,
                    onCancel =
                    actions.onCancel.takeIf { step.progressState != null && step.stage.isUpdateStep },
                    onPlayChirpyHop = onPlayChirpyHop,
                    determinate = step.determinate,
                    detailsExpanded = detailsExpanded,
                    onDetailsExpandedChange = { detailsExpanded = it },
                )
            } else {
                OtherStateContent(
                    state = state,
                    selectedReleaseType = selectedReleaseType,
                    actions = actions,
                    detailsExpanded = detailsExpanded,
                    onDetailsExpandedChange = { detailsExpanded = it },
                )
            }
        }
    }
}

@Composable
internal fun OtherStateContent(
    state: FirmwareUpdateState,
    selectedReleaseType: FirmwareReleaseType,
    actions: FirmwareUpdateActions,
    detailsExpanded: Boolean,
    onDetailsExpandedChange: (Boolean) -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        when (state) {
            is FirmwareUpdateState.Idle,
            FirmwareUpdateState.Checking,
            -> CheckingState()

            is FirmwareUpdateState.ChoosePort ->
                ChoosePortState(
                    state = state,
                    onSelect = actions.onSelectPort,
                    onRefresh = actions.onRefreshPorts,
                    onSelectDfu = actions.onSelectDfuDevice,
                )

            is FirmwareUpdateState.Ready -> {
                ReadyState(state = state, selectedReleaseType = selectedReleaseType, actions = actions)
            }

            is FirmwareUpdateState.Downloading,
            is FirmwareUpdateState.Processing,
            is FirmwareUpdateState.Updating,
            FirmwareUpdateState.Verifying,
            -> Unit

            is FirmwareUpdateState.VerificationFailed ->
                VerificationFailedState(
                    onRetry = actions.onRetryVerification,
                    restoreRefused = state.restoreRefused,
                    factoryResetNotApplied = state.factoryResetNotApplied,
                    onIgnore = actions.onDone,
                )

            is FirmwareUpdateState.Error ->
                ErrorState(
                    state = state,
                    onRetry = actions.onRetry,
                    usbHint = state.usbHint,
                    onUsbUpdate = if (state.usbNeedsOwnFile) actions.onUsbPickFile else actions.onUsbInstead,
                    needsOwnFile = state.usbNeedsOwnFile,
                    detailsExpanded = detailsExpanded,
                    onDetailsExpandedChange = onDetailsExpandedChange,
                )

            is FirmwareUpdateState.Success -> {
                LocalFirmwareDfuReport.current()
                SuccessState(
                    onDone = actions.onDone,
                    wasLowSpeedTransfer = state.wasLowSpeedTransfer,
                    deviceWasWiped = state.deviceWasWiped,
                    factoryResetNotApplied = state.factoryResetNotApplied,
                    factoryResetUnconfirmed = state.factoryResetUnconfirmed,
                )
            }

            is FirmwareUpdateState.ReviewingBootloader ->
                BootloaderReviewState(
                    versions = state.versions,
                    onUpgrade = actions.onConfirmBootloaderUpgrade,
                    onSkip = actions.onSkipBootloaderUpgrade,
                )

            is FirmwareUpdateState.AwaitingFileSave ->
                AwaitingFileSaveState(
                    state = state,
                    onSaveFile = actions.onSaveFile.takeUnless { state.needsDrive },
                    onPickVolume = actions.onPickVolume,
                )
        }
    }
}

private data class RunningStep(
    val stage: FirmwareUpdateStage,
    val progressState: ProgressState?,
    val determinate: Boolean = false,
)

private fun FirmwareUpdateState.runningStep(): RunningStep? = when (this) {
    is FirmwareUpdateState.Downloading ->
        RunningStep(FirmwareUpdateStage.Preparing, progressState, determinate = true)

    is FirmwareUpdateState.Processing -> RunningStep(stage, progressState)

    is FirmwareUpdateState.Updating -> RunningStep(FirmwareUpdateStage.Sending, progressState, determinate = true)

    FirmwareUpdateState.Verifying -> RunningStep(FirmwareUpdateStage.Restarting, null)

    // A handler reports Success before the app has reconnected; the update is not final until verified.
    is FirmwareUpdateState.Success -> if (verified) null else RunningStep(FirmwareUpdateStage.Restarting, null)

    else -> null
}

/** Preparing, sending and restarting are the steps of a running update; stopping and file checks are not. */
private val FirmwareUpdateStage.isUpdateStep: Boolean
    get() =
        this == FirmwareUpdateStage.Preparing ||
            this == FirmwareUpdateStage.Sending ||
            this == FirmwareUpdateStage.Restarting

@Composable
@NonRestartableComposable
internal fun VerifyingState(onPlayChirpyHop: (() -> Unit)? = null) {
    ProgressContent(
        stage = FirmwareUpdateStage.Restarting,
        progressState = null,
        onCancel = null,
        onPlayChirpyHop = onPlayChirpyHop,
    )
}

@Composable
internal fun CheckingState() {
    ProgressSpinner(size = 64.dp)
    Spacer(Modifier.height(24.dp))
    Text(stringResource(Res.string.firmware_update_checking), style = MaterialTheme.typography.bodyLarge)
}

@Composable
@Suppress("LongMethod", "ReturnCount", "CyclomaticComplexMethod")
private fun ReadyState(
    state: FirmwareUpdateState.Ready,
    selectedReleaseType: FirmwareReleaseType,
    actions: FirmwareUpdateActions,
) {
    if (state.hardwareKindChoosable && !state.isRecovery) {
        // Without a connection the model list comes first; the kind is asked only for a board that is not on it.
        val standalone = LocalStandaloneChoice.current
        // Only an own file can go to such a board: there are no releases to download for it.
        val ownFile = selectedReleaseType == FirmwareReleaseType.LOCAL
        if (standalone == null && ownFile) {
            HardwareKindChoice(state, actions.onSelectHardwareKind)
            Spacer(Modifier.height(16.dp))
        }
        // Nothing else is offered until the app knows which installer to use, and a release can never be installed
        // on a board the app does not know: only a model picked from the list opens that way.
        if (state.deviceHardware.isUnidentified || (!ownFile && standalone?.model == null)) {
            standalone?.let { StandaloneSection(it, state, selectedReleaseType, actions) }
            if (standalone == null && !ownFile) {
                Text(
                    stringResource(Res.string.firmware_hardware_kind_own_file_only),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }
            return
        }
    }

    // Unknown == no update path for this transport+device combo (e.g. ESP32 over Serial, nRF52 over TCP). Say so
    // up front instead of offering a button whose handler would only throw on press.
    if (state.updateMethod is FirmwareUpdateMethod.Unknown) {
        Box(modifier = Modifier.popIn()) {
            UnsupportedTransportState()
        }
        return
    }
    if (state.blePairingNeedsPin) {
        Box(modifier = Modifier.popIn()) {
            PinPairingRequiredState(onOpenBluetoothSettings = actions.onOpenBluetoothSettings)
        }
        return
    }

    LocalStandaloneChoice.current?.let { StandaloneSection(it, state, selectedReleaseType, actions) }

    var showWipeConfirmation by remember { mutableStateOf(false) }
    // Deliberately not persisted anywhere: the wipe is an explicit per-update opt-in, never sticky.
    var wipeDevice by rememberSaveable { mutableStateOf(false) }
    val device = state.deviceHardware
    val haptic = LocalHapticFeedback.current

    val wipeOffer = wipeOffer(state, selectedReleaseType)
    val wipeArmed = wipeOffer.offered && wipeDevice && wipeOffer.refusal == null
    val start = {
        if (selectedReleaseType == FirmwareReleaseType.LOCAL) actions.onPickFile() else actions.onStartUpdate(wipeArmed)
    }

    if (showWipeConfirmation) {
        WipeConfirmationDialog(
            onDismiss = { showWipeConfirmation = false },
            onConfirm = {
                showWipeConfirmation = false
                start()
            },
        )
    }

    ExpandMotion(visible = state.showBootloaderWarning) {
        BootloaderWarningCard(deviceHardware = device, onDismissForDevice = actions.onDismissBootloaderWarning)
        Spacer(Modifier.height(16.dp))
    }

    ExpandMotion(
        visible = state.maintenance.showBootloaderUpgrade || state.usbBootloaderOwnFile,
        alignment = Alignment.CenterHorizontally,
    ) {
        BootloaderChoiceCard(
            confirmText = stringResource(Res.string.firmware_bootloader_usb_text, device.displayName),
            infoText = Res.string.firmware_bootloader_usb_info,
            latestBootloader = state.maintenance.latestBootloader,
            reinstallVersion = state.release?.id?.removePrefix("v")?.takeIf { state.maintenance.showBootloaderUpgrade },
            actions = actions,
            onUpgrade = actions.onBootloaderUpgrade,
        )
        Spacer(Modifier.height(16.dp))
    }

    // One bootloader button on the screen: the offer with a reinstall wins, then the cable one, then the manual one.
    val bootloaderOffered =
        state.maintenance.showBootloaderUpgrade ||
            state.usbBootloaderOwnFile ||
            (state.bleBootloaderUpgrade != null && !state.isRecovery)
    val overBluetooth = state.updateMethod is FirmwareUpdateMethod.Ble
    val manualPossible =
        !bootloaderOffered &&
            (overBluetooth || !actions.showNrfDriveTools) &&
            (device.isNrf52Arc || device.isUnidentified) &&
            !state.isRecovery &&
            !state.blePairingNeedsPin &&
            (state.updateMethod is FirmwareUpdateMethod.Ble || state.updateMethod is FirmwareUpdateMethod.Usb)
    ExpandMotion(visible = manualPossible) {
        ManualBootloaderCard(actions)
        Spacer(Modifier.height(16.dp))
    }

    ExpandMotion(
        value = state.bleBootloaderUpgrade?.takeUnless { state.isRecovery },
        alignment = Alignment.CenterHorizontally,
    ) { bleOffer ->
        BootloaderChoiceCard(
            confirmText = stringResource(Res.string.firmware_bootloader_own_file_text, device.displayName),
            infoText = Res.string.firmware_bootloader_own_file_info,
            reinstallVersion = bleOffer.reinstall?.id?.removePrefix("v"),
            actions = actions,
            onUpgrade = actions.onBleBootloaderUpgrade,
        )
        Spacer(Modifier.height(16.dp))
    }

    // Without a connection the list stands next to the model; with one it is offered here. An own file has no choice
    // of model or version: it goes to the connected device, and another one is picked in "Other device".
    val fromRelease = !state.isRecovery && selectedReleaseType != FirmwareReleaseType.LOCAL
    ExpandMotion(
        visible = fromRelease && LocalStandaloneChoice.current == null && actions.versions.isNotEmpty(),
    ) {
        // The model (ours only) and the version: two small fields side by side.
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (selectedReleaseType == FirmwareReleaseType.MTSW) {
                ModelPicker(
                    state.deviceHardware,
                    actions.connectedModels,
                    actions.onSelectModel,
                    Modifier.weight(1f),
                )
            }
            VersionPicker(
                releases = actions.versions,
                selected = state.release,
                loading = false,
                onSelect = actions.onSelectRelease,
                modifier = Modifier.weight(1f),
            )
        }
        Spacer(Modifier.height(16.dp))
    }

    if (fromRelease) SavedFirmwareChoice(actions, device.platformioTarget, state.release?.id)

    ExpandMotion(
        visible = (device.isNrf52Arc || device.isUnidentified) && !state.isRecovery,
        alignment = Alignment.CenterHorizontally,
    ) {
        // Over Bluetooth the bootloader itself says which eraser fits, so any known nRF52 will do.
        val canErase = if (overBluetooth) device.isNrf52Arc && !state.blePairingNeedsPin else actions.showNrfDriveTools
        LaunchedEffect(canErase, device.platformioTarget) {
            Logger.i {
                "Erase: button enabled=$canErase, bluetooth=$overBluetooth, arch=${device.architecture}, " +
                    "target=${device.platformioTarget}, pairingNeedsPin=${state.blePairingNeedsPin}"
            }
        }
        NrfDriveOptions(
            actions = actions,
            ownFile = selectedReleaseType == FirmwareReleaseType.LOCAL || state.release == null,
            showBootloader = !bootloaderOffered && actions.showNrfDriveTools && !overBluetooth,
            canErase = canErase,
            overBluetooth = overBluetooth,
        )
        Spacer(Modifier.height(16.dp))
    }

    ExpandMotion(visible = wipeOffer.offered) {
        WipeDeviceToggle(
            updateMethod = state.updateMethod,
            refusal = wipeOffer.refusal,
            wipeDevice = wipeDevice,
            onWipeDeviceChange = { wipeDevice = it },
        )
        Spacer(Modifier.height(16.dp))
    }

    ExpandMotion(visible = state.isRecovery, alignment = Alignment.CenterHorizontally) {
        Text(
            text = stringResource(Res.string.firmware_recovery_explanation),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(16.dp))
    }

    val otaAddress = standaloneDfuAddress(state.address)
    ExpandMotion(visible = device.isEsp32Arc && otaAddress != null && !standaloneInUpdateMode(state.address)) {
        EspStandaloneOtaWarning()
        Spacer(Modifier.height(16.dp))
    }

    ExpandMotion(
        visible = selectedReleaseType == FirmwareReleaseType.LOCAL && device.isEsp32Arc,
        alignment = Alignment.CenterHorizontally,
    ) {
        EspFullBinNotice()
        Spacer(Modifier.height(16.dp))
    }

    ExpandMotion(
        visible =
        selectedReleaseType == FirmwareReleaseType.LOCAL && state.updateMethod !is FirmwareUpdateMethod.Unknown,
    ) {
        OwnFileCard(
            unidentified =
            device.isUnidentified || (state.hardwareKindChoosable && LocalStandaloneChoice.current?.model == null),
            customFile = state.customFile,
            onCustomFileChange = actions.onCustomFileModeChange,
        )
        Spacer(Modifier.height(16.dp))
    }

    ExpandMotion(visible = state.updateMethod !is FirmwareUpdateMethod.Unknown) {
        DeviceBackupCard()
        Spacer(Modifier.height(16.dp))
    }

    ExpandMotion(visible = state.updateMethod is FirmwareUpdateMethod.Ble && !device.isEsp32Arc) {
        LocalFirmwareDfuSettings.current()
    }

    ExpandMotion(visible = state.updateMethod is FirmwareUpdateMethod.EspUsb) {
        Esp32UsbOptionsCard()
        Spacer(Modifier.height(16.dp))
        Esp32ToolsCard(standalonePortKey = standalonePortKey(state.address))
    }

    Spacer(Modifier.height(16.dp))
    UpdateChecklist(updateMethod = state.updateMethod)

    Spacer(Modifier.height(24.dp))

    val isBle = state.updateMethod is FirmwareUpdateMethod.Ble
    val isNrf = !device.isEsp32Arc && (device.architecture.isBlank() || device.architecture.startsWith("nrf52"))
    val isUsb = state.updateMethod is FirmwareUpdateMethod.Usb
    if (selectedReleaseType == FirmwareReleaseType.LOCAL && isNrf && (isBle || isUsb)) {
        FirmwareFileHint(overBluetooth = isBle)
    }

    ReadyActionButton(state, selectedReleaseType) {
        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
        if (wipeArmed) showWipeConfirmation = true else start()
    }
}

/**
 * Explains how OTA works on an ESP32 running MT_SW firmware: the first flash has to be a full image (`-full.bin`) put
 * on with a web flasher, because that is what makes later updates from this app possible. It erases the settings.
 */
@Composable
private fun EspFullBinNotice(modifier: Modifier = Modifier) {
    StyledCard(
        modifier = modifier.fillMaxWidth(),
        baseColor = MaterialTheme.colorScheme.secondaryContainer,
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(MeshtasticIcons.Info, contentDescription = null, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(8.dp))
                Text(
                    text = stringResource(Res.string.firmware_update_esp_full_bin_title),
                    style = MaterialTheme.typography.titleSmall,
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = stringResource(Res.string.firmware_update_esp_full_bin_body),
                style = MaterialTheme.typography.bodySmall,
            )
        }
    }
}

/** Warning for an ESP32 updated over Bluetooth with no app connection: it works only with an OTA partition. */
@Composable
private fun EspStandaloneOtaWarning(modifier: Modifier = Modifier) {
    StyledCard(
        modifier = modifier.fillMaxWidth(),
        baseColor = MaterialTheme.colorScheme.errorContainer,
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(MeshtasticIcons.Warning, contentDescription = null, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(8.dp))
                Text(
                    text = stringResource(Res.string.firmware_standalone_esp_ota_title),
                    style = MaterialTheme.typography.titleSmall,
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = stringResource(Res.string.firmware_standalone_esp_ota_body),
                style = MaterialTheme.typography.bodySmall,
            )
        }
    }
}

/** Clear risk notice for flashing a file whose name was not checked against the device (own file / unlisted device). */
@Composable
private fun OwnFileWarning(modifier: Modifier = Modifier) {
    StyledCard(
        modifier = modifier.fillMaxWidth(),
        baseColor = MaterialTheme.colorScheme.errorContainer,
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(MeshtasticIcons.Warning, contentDescription = null, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(8.dp))
                Text(
                    text = stringResource(Res.string.firmware_update_own_file_warning_title),
                    style = MaterialTheme.typography.titleSmall,
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = stringResource(Res.string.firmware_update_own_file_warning_body),
                style = MaterialTheme.typography.bodySmall,
            )
        }
    }
}

/**
 * Own-file options for the local-file source: a device the catalogue does not know can only take the user's own file
 * (name unchecked); for a known one the name check can be switched off, e.g. for self-built firmware.
 */
@Composable
private fun OwnFileCard(unidentified: Boolean, customFile: Boolean, onCustomFileChange: (Boolean) -> Unit) {
    StyledCard(modifier = Modifier.fillMaxWidth()) {
        SidedRow(
            control = {
                if (!unidentified) {
                    val left = buttonsOnLeft()
                    if (!left) Spacer(Modifier.width(8.dp))
                    Switch(checked = customFile, onCheckedChange = onCustomFileChange)
                    if (left) Spacer(Modifier.width(12.dp))
                }
            },
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text =
                    stringResource(
                        if (unidentified) {
                            Res.string.firmware_update_unidentified_title
                        } else {
                            Res.string.firmware_update_custom_file_title
                        },
                    ),
                    style = MaterialTheme.typography.bodyLarge,
                )
                Text(
                    text =
                    stringResource(
                        if (unidentified) {
                            Res.string.firmware_update_unidentified_summary
                        } else {
                            Res.string.firmware_update_custom_file_summary
                        },
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
    if (unidentified || customFile) {
        Spacer(Modifier.height(12.dp))
        OwnFileWarning()
    }
}

/** The model list of a device with no connection and, for a board that is not on it, the question about its kind. */
@Composable
private fun StandaloneSection(
    choice: StandaloneChoice,
    state: FirmwareUpdateState.Ready,
    selectedReleaseType: FirmwareReleaseType,
    actions: FirmwareUpdateActions,
) {
    StandaloneChoiceCard(
        choice = choice,
        selectedReleaseType = selectedReleaseType,
        onSelectModel = actions.onSelectModel,
        onSelectDiy = actions.onSelectDiy,
        onSelectRelease = actions.onSelectRelease,
    )
    Spacer(Modifier.height(16.dp))
    if (choice.diy && selectedReleaseType == FirmwareReleaseType.LOCAL) {
        HardwareKindChoice(state, actions.onSelectHardwareKind)
        Spacer(Modifier.height(16.dp))
    }
}

/**
 * What kind of hardware this is, for a board the app cannot tell by itself. A kind the current connection cannot flash
 * is greyed out.
 */
@Composable
private fun HardwareKindChoice(state: FirmwareUpdateState.Ready, onSelect: (String) -> Unit) {
    val device = state.deviceHardware
    val method = state.updateMethod
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                stringResource(Res.string.firmware_hardware_kind_title),
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.weight(1f),
            )
            InfoButton(
                Res.string.firmware_hardware_kind_title,
                Res.string.firmware_hardware_kind_info,
                tint = Color(HINT_INFO_YELLOW),
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            HardwareKindButton(
                label = "ESP32",
                icon = MeshtasticIcons.Wifi,
                selected = device.isEsp32Arc,
                enabled = !standaloneInUpdateMode(state.address),
                onClick = { onSelect("esp32") },
            )
            HardwareKindButton(
                label = "nRF52",
                icon = MeshtasticIcons.Bluetooth,
                selected = device.isNrf52Arc,
                enabled = method != FirmwareUpdateMethod.Wifi,
                onClick = { onSelect("nrf52") },
            )
            HardwareKindButton(
                label = "RP2040",
                icon = MeshtasticIcons.Usb,
                selected = device.isRp2040Arc,
                enabled = method != FirmwareUpdateMethod.Wifi && method != FirmwareUpdateMethod.Ble,
                onClick = { onSelect("rp2040") },
            )
        }
        if (device.isUnidentified) {
            Text(
                stringResource(Res.string.firmware_hardware_kind_hint),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun RowScope.HardwareKindButton(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    val content: @Composable RowScope.() -> Unit = {
        Icon(icon, contentDescription = null)
        Spacer(Modifier.width(4.dp))
        Text(label, maxLines = 1)
    }
    if (selected) {
        Button(onClick = onClick, enabled = enabled, modifier = Modifier.weight(1f), content = content)
    } else {
        OutlinedButton(onClick = onClick, enabled = enabled, modifier = Modifier.weight(1f), content = content)
    }
}

/** The model and version the user picked for a device with no connection; null for a connected device. */
@Suppress("CompositionLocalAllowlist")
internal val LocalStandaloneChoice = compositionLocalOf<StandaloneChoice?> { null }

/**
 * Model and version of a device with no connection, picked from the catalogue and the release list like in the web
 * flasher.
 */
@Suppress("LongMethod")
@Composable
private fun StandaloneChoiceCard(
    choice: StandaloneChoice,
    selectedReleaseType: FirmwareReleaseType,
    onSelectModel: (DeviceHardware) -> Unit,
    onSelectDiy: () -> Unit,
    onSelectRelease: (FirmwareRelease) -> Unit,
) {
    StyledCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(stringResource(Res.string.firmware_update_model_title), style = MaterialTheme.typography.titleMedium)
            var modelMenu by remember { mutableStateOf(false) }
            var query by remember { mutableStateOf("") }
            Box {
                OutlinedButton(onClick = { modelMenu = true }, modifier = Modifier.fillMaxWidth()) {
                    Text(
                        choice.model?.displayName?.takeIf { it.isNotBlank() }
                            ?: stringResource(Res.string.firmware_hardware_diy).takeIf {
                                choice.diy && selectedReleaseType == FirmwareReleaseType.LOCAL
                            }
                            ?: stringResource(
                                if (choice.loading && choice.models.isEmpty()) {
                                    Res.string.firmware_update_models_loading
                                } else {
                                    Res.string.firmware_update_model_pick
                                },
                            ),
                        maxLines = 1,
                    )
                }
                DropdownMenu(expanded = modelMenu, onDismissRequest = { modelMenu = false }) {
                    OutlinedTextField(
                        value = query,
                        onValueChange = { query = it },
                        singleLine = true,
                        placeholder = { Text(stringResource(Res.string.firmware_update_model_search)) },
                        shape = InputFieldShape,
                        colors = inputFieldColors(),
                        modifier =
                        Modifier.padding(horizontal = 12.dp).elementLook(UiOptions.GROUP_INPUT, InputFieldShape),
                    )
                    val shown =
                        choice.models.filter {
                            query.isBlank() ||
                                it.displayName.contains(query, ignoreCase = true) ||
                                it.platformioTarget.contains(query, ignoreCase = true) ||
                                deviceBrand(it.displayName).contains(query, ignoreCase = true)
                        }
                    groupModelsByBrand(shown).forEach { (brand, list) ->
                        GroupHeader(brand)
                        list.forEach { model ->
                            DropdownMenuItem(
                                text = { Text(model.displayName.ifBlank { model.platformioTarget }) },
                                onClick = {
                                    modelMenu = false
                                    onSelectModel(model)
                                },
                            )
                        }
                    }
                    // Always last, with an own file only: a board that is not on the list.
                    if (selectedReleaseType == FirmwareReleaseType.LOCAL) {
                        DropdownMenuItem(
                            text = { Text(stringResource(Res.string.firmware_hardware_diy)) },
                            leadingIcon = { Icon(MeshtasticIcons.HardwareModel, contentDescription = null) },
                            onClick = {
                                modelMenu = false
                                onSelectDiy()
                            },
                        )
                    }
                }
            }
            if (selectedReleaseType != FirmwareReleaseType.LOCAL && choice.model != null) {
                VersionPicker(choice.releases, choice.release, choice.loading, onSelectRelease)
            }
        }
    }
}

/** The model whose files are taken from the internet, of those matching the connected device. */
@Composable
private fun ModelPicker(
    model: DeviceHardware,
    models: List<DeviceHardware>,
    onSelect: (DeviceHardware) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    Box(modifier) {
        PickField(
            label = stringResource(Res.string.firmware_update_model_title),
            value = model.displayName,
            enabled = models.isNotEmpty(),
            onClick = { expanded = true },
        )
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            groupModelsByBrand(models).forEach { (brand, list) ->
                GroupHeader(brand)
                list.forEach { entry ->
                    DropdownMenuItem(
                        text = { Text(entry.displayName) },
                        onClick = {
                            expanded = false
                            onSelect(entry)
                        },
                    )
                }
            }
        }
    }
}

/** The button with the chosen version; it opens the list of all versions, grouped by series. */
@Composable
@Suppress("ComposableParamOrder")
private fun VersionPicker(
    releases: List<FirmwareRelease>,
    selected: FirmwareRelease?,
    loading: Boolean,
    onSelect: (FirmwareRelease) -> Unit,
    modifier: Modifier = Modifier,
) {
    // Both sources can share a list: ours are marked, the version numbers alone would not tell.
    val mixed =
        releases.any { it.releaseType == FirmwareReleaseType.MTSW } &&
            releases.any { it.releaseType != FirmwareReleaseType.MTSW }
    fun label(release: FirmwareRelease): String {
        val version = release.versionLabel
        return if (mixed && release.releaseType == FirmwareReleaseType.MTSW) "MT_SW $version" else version
    }
    var versionMenu by remember { mutableStateOf(false) }
    Box(modifier) {
        PickField(
            label = stringResource(Res.string.firmware_update_version_title),
            value =
            selected?.let(::label)
                ?: stringResource(
                    if (loading) {
                        Res.string.firmware_update_models_loading
                    } else {
                        Res.string.firmware_update_version_none
                    },
                ),
            enabled = releases.isNotEmpty(),
            onClick = { versionMenu = true },
        )
        DropdownMenu(expanded = versionMenu, onDismissRequest = { versionMenu = false }) {
            groupReleasesBySeries(releases).forEach { (series, list) ->
                // Our versions have their own names, the number of the base they were built on says nothing.
                if (list.any { it.releaseType != FirmwareReleaseType.MTSW }) GroupHeader(series)
                list.forEach { release ->
                    DropdownMenuItem(
                        text = { Text(label(release)) },
                        onClick = {
                            versionMenu = false
                            onSelect(release)
                        },
                    )
                }
            }
        }
    }
}

/** A label with a line in a long list: the maker of the boards below it, or the series of the versions below it. */
@Composable
private fun GroupHeader(label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
    ) {
        Text(
            label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
            maxLines = 1,
        )
        HorizontalDivider(modifier = Modifier.weight(1f))
    }
}

/** The two ways in: the device connected to the app, or another one picked by cable or over Bluetooth. */
@Composable
private fun DeviceModeTabs(otherSelected: Boolean, onShowConnectedDevice: (() -> Unit)?, onShowOther: (() -> Unit)?) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
    ) {
        val connectedLabel = stringResource(Res.string.firmware_update_connected_device)
        val otherLabel = stringResource(Res.string.firmware_update_other_device)
        // Both buttons equally wide and tall; a long name breaks into a second line and stays in the middle.
        val half = Modifier.weight(1f).fillMaxHeight()
        val tight = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
        if (otherSelected) {
            OutlinedButton(
                onClick = { onShowConnectedDevice?.invoke() },
                enabled = onShowConnectedDevice != null,
                modifier = half,
                contentPadding = tight,
            ) {
                DeviceModeLabel(MeshtasticIcons.LinkTilted, connectedLabel)
            }
            Button(onClick = { onShowOther?.invoke() }, modifier = half, contentPadding = tight) {
                DeviceModeLabel(MeshtasticIcons.MeshRadioSearch, otherLabel)
            }
        } else {
            Button(onClick = {}, modifier = half, contentPadding = tight) {
                DeviceModeLabel(MeshtasticIcons.LinkTilted, connectedLabel)
            }
            OutlinedButton(onClick = { onShowOther?.invoke() }, modifier = half, contentPadding = tight) {
                DeviceModeLabel(MeshtasticIcons.MeshRadioSearch, otherLabel)
            }
        }
    }
}

/** The icon and name of one of the two tabs, together in the middle of the button. */
@Composable
private fun RowScope.DeviceModeLabel(icon: ImageVector, label: String) {
    Icon(icon, contentDescription = null)
    Spacer(Modifier.width(8.dp))
    Text(label, maxLines = 2, textAlign = TextAlign.Center, modifier = Modifier.weight(1f, fill = false))
}

/** How to get MT_SW_FIRMWARE: from the version list of this screen, or as a file from the link below. */
@Composable
private fun FirmwareDownloadHint() {
    val uriHandler = LocalUriHandler.current
    StyledCard(
        baseColor = MaterialTheme.colorScheme.surfaceVariant,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        ) {
            Icon(MeshtasticIcons.Info, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    stringResource(Res.string.firmware_update_get_hint),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    FIRMWARE_RELEASES_URL.removePrefix("https://"),
                    modifier =
                    Modifier.clickable(role = Role.Button) {
                        Logger.i { "Firmware update: link to the MT_SW_FIRMWARE releases opened" }
                        uriHandler.openUri(FIRMWARE_RELEASES_URL)
                    }
                        .padding(vertical = 4.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                    textDecoration = TextDecoration.Underline,
                )
            }
        }
    }
}

private const val FIRMWARE_RELEASES_URL = "https://github.com/MT-SW/MT_SW_FIRMWARE/releases"

/** The way to pick another device: by the USB cable or over Bluetooth, one at a time. */
@Composable
private fun TransportSwitch(
    bluetooth: Boolean,
    usbAvailable: Boolean,
    bluetoothAvailable: Boolean,
    onChange: (Boolean) -> Unit,
) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        val usbLabel = stringResource(Res.string.firmware_update_mode_usb)
        val bluetoothLabel = stringResource(Res.string.firmware_update_mode_bluetooth)
        val usbContent: @Composable RowScope.() -> Unit = {
            Icon(MeshtasticIcons.Usb, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(usbLabel, maxLines = 1)
        }
        val bluetoothContent: @Composable RowScope.() -> Unit = {
            Icon(MeshtasticIcons.Bluetooth, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(bluetoothLabel, maxLines = 1)
        }
        if (bluetooth) {
            OutlinedButton(
                onClick = { onChange(false) },
                enabled = usbAvailable,
                modifier = Modifier.weight(1f),
                content = usbContent,
            )
            Button(
                onClick = { onChange(true) },
                enabled = bluetoothAvailable,
                modifier = Modifier.weight(1f),
                content = bluetoothContent,
            )
        } else {
            Button(
                onClick = { onChange(false) },
                enabled = usbAvailable,
                modifier = Modifier.weight(1f),
                content = usbContent,
            )
            OutlinedButton(
                onClick = { onChange(true) },
                enabled = bluetoothAvailable,
                modifier = Modifier.weight(1f),
                content = bluetoothContent,
            )
        }
    }
    val missing =
        when {
            !usbAvailable -> Res.string.firmware_update_usb_unsupported
            !bluetoothAvailable -> Res.string.firmware_update_bluetooth_unsupported
            else -> null
        }
    if (missing != null) {
        Spacer(Modifier.height(8.dp))
        Text(
            stringResource(missing),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

/** No device is connected: the cable ports or the Bluetooth devices to pick from, for an own or factory file. */
@Composable
private fun ChoosePortState(
    state: FirmwareUpdateState.ChoosePort,
    onSelect: (SerialPortChoice) -> Unit,
    onRefresh: () -> Unit,
    onSelectDfu: (DfuDeviceChoice) -> Unit,
    scanViewModel: DfuScanViewModel = metroViewModel(),
) {
    val scan by scanViewModel.state.collectAsStateWithLifecycle()
    var bluetoothChosen by rememberSaveable { mutableStateOf(false) }
    val bluetooth = scan.supported && (bluetoothChosen || !state.cableSupported)
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Spacer(Modifier.height(8.dp))
        TransportSwitch(
            bluetooth = bluetooth,
            usbAvailable = state.cableSupported,
            bluetoothAvailable = scan.supported,
            onChange = { bluetoothChosen = it },
        )
        SwapMotion(bluetooth, modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) { wireless ->
            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                if (wireless) {
                    BluetoothDevicesPart(scan, onSelectDfu, scanViewModel::scan, scanViewModel::stop)
                } else {
                    CablePortsPart(state, onSelect, onRefresh)
                }
            }
        }
    }
}

@Suppress("LongMethod")
@Composable
private fun CablePortsPart(
    state: FirmwareUpdateState.ChoosePort,
    onSelect: (SerialPortChoice) -> Unit,
    onRefresh: () -> Unit,
) {
    Spacer(Modifier.height(16.dp))
    Icon(
        MeshtasticIcons.Usb,
        contentDescription = null,
        modifier = Modifier.size(48.dp),
        tint = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    Spacer(Modifier.height(16.dp))
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            stringResource(Res.string.firmware_update_choose_port_title),
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center,
        )
        InfoButton(
            Res.string.firmware_update_choose_port_title,
            Res.string.firmware_update_choose_port_info,
            tint = Color(CHOOSE_PORT_INFO_YELLOW),
        )
    }
    Spacer(Modifier.height(8.dp))
    Text(
        stringResource(
            if (state.ports.isEmpty()) {
                Res.string.firmware_update_choose_port_empty
            } else {
                Res.string.firmware_update_choose_port_text
            },
        ),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center,
    )
    Spacer(Modifier.height(16.dp))
    val largeHeight = ButtonDefaults.LargeContainerHeight
    state.ports.forEach { port ->
        Button(
            onClick = { onSelect(port) },
            shapes = ButtonDefaults.shapesFor(largeHeight),
            modifier = Modifier.popIn().fillMaxWidth().height(largeHeight),
        ) {
            Icon(MeshtasticIcons.Usb, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(port.label, style = ButtonDefaults.textStyleFor(largeHeight), maxLines = 1)
        }
        Spacer(Modifier.height(8.dp))
    }
    OutlinedButton(
        onClick = onRefresh,
        enabled = !state.refreshing,
        shapes = ButtonDefaults.shapesFor(largeHeight),
        modifier = Modifier.fillMaxWidth().height(largeHeight),
    ) {
        Icon(MeshtasticIcons.Refresh, contentDescription = null)
        Spacer(Modifier.width(8.dp))
        Text(
            stringResource(Res.string.firmware_update_choose_port_refresh),
            style = ButtonDefaults.textStyleFor(largeHeight),
        )
    }
}

/** Devices over Bluetooth: those in their update mode and those that work as usual, also from other networks. */
@Suppress("LongMethod")
@Composable
private fun BluetoothDevicesPart(
    scan: DfuScanState,
    onSelectDfu: (DfuDeviceChoice) -> Unit,
    onScan: () -> Unit,
    onStop: () -> Unit,
) {
    Spacer(Modifier.height(16.dp))
    Icon(
        MeshtasticIcons.Bluetooth,
        contentDescription = null,
        modifier = Modifier.size(48.dp),
        tint = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    Spacer(Modifier.height(16.dp))
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            stringResource(Res.string.firmware_update_dfu_title),
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center,
        )
        InfoButton(
            Res.string.firmware_update_dfu_title,
            Res.string.firmware_update_choose_port_info,
            tint = Color(CHOOSE_PORT_INFO_YELLOW),
        )
    }
    Spacer(Modifier.height(8.dp))
    if (scan.devices.isEmpty() && !scan.scanning) {
        Text(
            stringResource(Res.string.firmware_update_dfu_none),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(8.dp))
    }
    val largeHeight = ButtonDefaults.LargeContainerHeight
    scan.devices.forEach { device ->
        Button(
            onClick = { onSelectDfu(device) },
            shapes = ButtonDefaults.shapesFor(largeHeight),
            modifier = Modifier.fillMaxWidth().height(largeHeight),
        ) {
            Icon(MeshtasticIcons.Bluetooth, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(device.name, style = ButtonDefaults.textStyleFor(largeHeight), maxLines = 1)
                if (device.inUpdateMode) {
                    Text(
                        stringResource(Res.string.firmware_update_dfu_update_mode),
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1,
                    )
                }
            }
        }
        Spacer(Modifier.height(8.dp))
    }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        Button(
            onClick = onScan,
            enabled = !scan.scanning,
            shapes = ButtonDefaults.shapesFor(largeHeight),
            modifier = Modifier.weight(1f).height(largeHeight),
        ) {
            Icon(MeshtasticIcons.Search, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(
                stringResource(
                    if (scan.scanning) Res.string.firmware_update_dfu_scanning else Res.string.firmware_update_dfu_scan,
                ),
                style = ButtonDefaults.textStyleFor(largeHeight),
                maxLines = 1,
            )
        }
        OutlinedButton(
            onClick = onStop,
            enabled = scan.scanning,
            shapes = ButtonDefaults.shapesFor(largeHeight),
            modifier = Modifier.weight(1f).height(largeHeight),
        ) {
            Icon(MeshtasticIcons.Close, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(
                stringResource(Res.string.firmware_update_dfu_stop),
                style = ButtonDefaults.textStyleFor(largeHeight),
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun UnsupportedTransportState() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(16.dp))
        Icon(
            MeshtasticIcons.Warning,
            contentDescription = null,
            modifier = Modifier.size(48.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(16.dp))
        Text(
            stringResource(
                if (bluetoothFirmwareUpdateSupported) {
                    Res.string.firmware_update_unsupported_transport
                } else {
                    Res.string.firmware_update_unsupported_in_browser
                },
            ),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun PinPairingRequiredState(onOpenBluetoothSettings: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(16.dp))
        Icon(
            MeshtasticIcons.Warning,
            contentDescription = null,
            modifier = Modifier.size(48.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(16.dp))
        Text(
            stringResource(Res.string.firmware_update_needs_pin_title),
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(8.dp))
        Text(
            stringResource(Res.string.firmware_update_needs_pin_text),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(24.dp))
        Button(onClick = onOpenBluetoothSettings, modifier = Modifier.fillMaxWidth()) {
            Icon(MeshtasticIcons.Bluetooth, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(stringResource(Res.string.open_bluetooth_settings))
        }
    }
}

/** What has to stay true while the update runs; the second line depends on how the radio is connected. */
@Composable
internal fun UpdateChecklist(updateMethod: FirmwareUpdateMethod) {
    val staysConnected =
        when (updateMethod) {
            FirmwareUpdateMethod.Ble -> Res.string.firmware_update_checklist_ble_nearby

            FirmwareUpdateMethod.Wifi -> Res.string.firmware_update_checklist_wifi_network

            FirmwareUpdateMethod.Usb,
            FirmwareUpdateMethod.EspUsb,
            -> Res.string.firmware_update_checklist_usb

            FirmwareUpdateMethod.Unknown -> null
        }
    val items =
        listOfNotNull(
            Res.string.firmware_update_checklist_power,
            staysConnected,
            Res.string.firmware_update_checklist_app_open,
        )
    StyledCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = spacedBy(8.dp)) {
            Text(
                text = stringResource(Res.string.firmware_update_checklist_title),
                modifier = Modifier.semantics { heading() },
                style = MaterialTheme.typography.titleMedium,
            )
            items.forEach { item ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        MeshtasticIcons.Check,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp),
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(text = stringResource(item), style = MaterialTheme.typography.bodyMedium)
                }
            }
            Text(
                text = stringResource(Res.string.firmware_update_restarts_note),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
internal fun WipeConfirmationDialog(onDismiss: () -> Unit, onConfirm: () -> Unit) {
    MeshtasticDialog(
        onDismiss = onDismiss,
        title = stringResource(Res.string.firmware_update_wipe_confirm_title),
        message = stringResource(Res.string.firmware_update_wipe_confirm_warning),
        confirmText = stringResource(Res.string.firmware_update_wipe_confirm_button),
        onConfirm = onConfirm,
        dismissText = stringResource(Res.string.cancel),
    )
}

/** The Ready state's primary action: pick a local file, or start the release update over the active transport. */
@Composable
private fun ReadyActionButton(
    state: FirmwareUpdateState.Ready,
    selectedReleaseType: FirmwareReleaseType,
    onClick: () -> Unit,
) {
    if (state.updateMethod is FirmwareUpdateMethod.Unknown) return
    if (selectedReleaseType != FirmwareReleaseType.LOCAL && state.release == null) return
    Column {
        val largeHeight = ButtonDefaults.LargeContainerHeight
        Button(
            onClick = onClick,
            shapes = ButtonDefaults.shapesFor(largeHeight),
            modifier = Modifier.fillMaxWidth().height(largeHeight).mainActionShadow(CircleShape),
        ) {
            if (selectedReleaseType == FirmwareReleaseType.LOCAL) {
                Icon(MeshtasticIcons.Folder, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(Res.string.firmware_update_select_file))
            } else {
                Icon(
                    imageVector =
                    when (state.updateMethod) {
                        FirmwareUpdateMethod.Ble -> MeshtasticIcons.Bluetooth

                        FirmwareUpdateMethod.Usb,
                        FirmwareUpdateMethod.EspUsb,
                        -> MeshtasticIcons.Usb

                        FirmwareUpdateMethod.Wifi -> MeshtasticIcons.Wifi
                    },
                    contentDescription = null,
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    if (state.isRecovery) {
                        stringResource(Res.string.firmware_recovery_button)
                    } else {
                        stringResource(Res.string.firmware_update_update)
                    },
                )
            }
        }
        if (selectedReleaseType != FirmwareReleaseType.LOCAL && state.release != null) {
            Spacer(Modifier.height(24.dp))
            ReleaseNotesCard(state.release.releaseNotes)
        }
    }
}

/** Whether the wipe opt-in is shown for this Ready state, and the reason it is disabled when it is. */
internal data class WipeOffer(val offered: Boolean, val refusal: UsbMaintenanceRefusal? = null)

/**
 * A wipe can only be offered where a mechanism exists for it: the vetted UF2 erase sequence over USB, or a
 * post-verification factory reset over BLE/WiFi. Local files and recovery flows never wipe.
 */
internal fun wipeOffer(state: FirmwareUpdateState.Ready, selectedReleaseType: FirmwareReleaseType): WipeOffer {
    val offered =
        selectedReleaseType != FirmwareReleaseType.LOCAL &&
            state.release != null &&
            !state.isRecovery &&
            when (state.updateMethod) {
                FirmwareUpdateMethod.Usb -> state.maintenance.show

                FirmwareUpdateMethod.Ble,
                FirmwareUpdateMethod.Wifi,
                -> true

                FirmwareUpdateMethod.EspUsb,
                FirmwareUpdateMethod.Unknown,
                -> false
            }
    val refusal = state.maintenance.eraseRefusal.takeIf { state.updateMethod is FirmwareUpdateMethod.Usb }
    return WipeOffer(offered = offered, refusal = refusal)
}

/**
 * Per-update opt-in for wiping the device as part of the update — always off by default.
 *
 * Over USB this is a true flash erase (the vetted UF2 maintenance sequence, which reinstalls the selected release
 * afterwards); over BLE/WiFi it is a factory reset issued only after the update is verified. A USB erase the gate
 * refuses stays **visible but disabled with its reason shown**, because the reason is the useful part — it tells the
 * user this app can't confirm their device's SoftDevice and points them at the web flasher.
 */
@Composable
internal fun WipeDeviceToggle(
    updateMethod: FirmwareUpdateMethod,
    refusal: UsbMaintenanceRefusal?,
    wipeDevice: Boolean,
    onWipeDeviceChange: (Boolean) -> Unit,
) {
    val enabled = refusal == null
    StyledCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            SidedRow(
                control = {
                    Switch(
                        checked = wipeDevice && enabled,
                        onCheckedChange = null,
                        enabled = enabled,
                        modifier = Modifier.minimumInteractiveComponentSize(),
                    )
                },
                modifier =
                Modifier.toggleable(
                    value = wipeDevice && enabled,
                    enabled = enabled,
                    role = Role.Switch,
                    onValueChange = onWipeDeviceChange,
                ),
                verticalAlignment = Alignment.CenterVertically,
                gap = 8.dp,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(Res.string.firmware_update_wipe_label),
                        style = MaterialTheme.typography.bodyLarge,
                    )
                    Text(
                        text =
                        when (updateMethod) {
                            FirmwareUpdateMethod.Usb -> stringResource(Res.string.firmware_update_wipe_usb_detail)
                            else -> stringResource(Res.string.firmware_update_wipe_ble_detail)
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            refusal?.let {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = usbMaintenanceRefusalText(it),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun ReleaseNotesCard(releaseNotes: String) {
    StyledCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = stringResource(Res.string.firmware_update_release_notes),
                style = MaterialTheme.typography.titleMedium,
            )
            Spacer(modifier = Modifier.height(12.dp))
            Markdown(content = releaseNotes, modifier = Modifier.fillMaxWidth())
        }
    }
}

@Composable
internal fun DeviceInfoCard(
    deviceHardware: DeviceHardware,
    release: FirmwareRelease?,
    currentFirmwareVersion: String? = null,
    selectedReleaseType: FirmwareReleaseType = FirmwareReleaseType.STABLE,
    bootloader: BootloaderStatus? = null,
    showUpdateStatus: Boolean = true,
    keepUpdateStatus: Boolean = false,
    contentModifier: Modifier = Modifier,
) {
    StyledCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            // The card itself follows the height, so its edges and shadow are always whole.
            modifier = Modifier.fillMaxWidth().glideHeight().then(contentModifier).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // The card names the radio right below the picture.
            DeviceHardwareImage(deviceHardware, Modifier.size(96.dp))
            Spacer(Modifier.height(12.dp))
            Text(
                text = deviceHardware.displayName,
                modifier = Modifier.semantics { heading() },
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text =
                stringResource(
                    Res.string.firmware_update_running,
                    currentFirmwareVersion?.takeIf { it.isNotBlank() } ?: stringResource(Res.string.unknown),
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
            // The running version is read before an update and not after, so the status would go stale once one starts.
            // While the next channel is being checked the line stays, faded, so the card does not shrink and grow.
            val status = radioUpdateStatus(currentFirmwareVersion, release, selectedReleaseType)
            val fresh = status.takeIf { showUpdateStatus }
            var lastStatus by remember { mutableStateOf(fresh) }
            SideEffect {
                if (fresh != null) lastStatus = fresh
                if (!showUpdateStatus && !keepUpdateStatus) lastStatus = null
            }
            val shown = fresh ?: lastStatus.takeIf { keepUpdateStatus }
            val statusAlpha by animateFloatAsState(if (fresh != null) 1f else STALE_ALPHA, label = "firmwareStatus")
            // The old words fade out whole, then the new ones fade in; the card's height follows.
            val pace = rememberMotionScale(UiOptions.PAGE_MOTION_SCALE)
            val out = (STATUS_OUT_MS * pace).roundToInt()
            AnimatedContent(
                targetState = shown,
                transitionSpec = {
                    (fadeIn(tween((STATUS_IN_MS * pace).roundToInt(), out)) togetherWith fadeOut(tween(out))) using
                        SizeTransform(clip = false) { _, _ -> snap() }
                },
                contentAlignment = Alignment.TopCenter,
                label = "firmwareStatusLine",
            ) { line ->
                if (line != null) {
                    Text(
                        text =
                        when (line) {
                            RadioUpdateStatus.UpToDate -> stringResource(Res.string.firmware_update_up_to_date)

                            is RadioUpdateStatus.Available ->
                                stringResource(Res.string.firmware_update_version_available, line.version)

                            is RadioUpdateStatus.Older ->
                                stringResource(Res.string.firmware_update_version_older, line.version)

                            RadioUpdateStatus.LocalFile -> stringResource(Res.string.firmware_update_source_local)
                        },
                        modifier = Modifier.padding(top = 4.dp).graphicsLayer { alpha = statusAlpha },
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Center,
                    )
                }
            }
            bootloader?.let { BootloaderVersionLines(it) }
            AdvancedDetails(deviceHardware)
        }
    }
}

/** PlatformIO target and architecture, closed by default: support asks for them, nobody else needs them. */
@Composable
private fun AdvancedDetails(deviceHardware: DeviceHardware) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    Column(modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
        // Only words and an arrow: a button drew more attention than these details are worth.
        Row(
            modifier =
            Modifier.align(Alignment.CenterHorizontally)
                .clickable(role = Role.Button) {
                    expanded = !expanded
                    Logger.i { "Firmware screen: advanced details shown=$expanded" }
                }
                .semantics {
                    if (expanded) {
                        collapse {
                            expanded = false
                            true
                        }
                    } else {
                        expand {
                            expanded = true
                            true
                        }
                    }
                }
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(stringResource(Res.string.advanced), color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.width(4.dp))
            Icon(
                if (expanded) MeshtasticIcons.ExpandLess else MeshtasticIcons.ExpandMore,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        AnimatedVisibility(visible = expanded) {
            SelectionContainer {
                Column(modifier = Modifier.fillMaxWidth()) {
                    listOf(
                        Res.string.firmware_update_target to deviceHardware.platformioTarget,
                        Res.string.firmware_update_architecture to deviceHardware.architecture,
                    )
                        .filter { (_, value) -> value.isNotBlank() }
                        .forEach { (label, value) ->
                            Text(
                                text = stringResource(label, value),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                }
            }
        }
    }
}

/** Installed bootloader against the latest release, as the running device reports it in its metadata. */
@Composable
private fun BootloaderVersionLines(bootloader: BootloaderStatus) {
    Column(modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
        Text(
            modifier = Modifier.fillMaxWidth(),
            text =
            when (val installed = bootloader.installed) {
                is InstalledBootloader.Known ->
                    stringResource(Res.string.firmware_update_bootloader_installed, installed.version.toString())

                InstalledBootloader.OlderThanFirstNumbered ->
                    stringResource(
                        Res.string.firmware_update_bootloader_older_than,
                        FIRST_NUMBERED_BOOTLOADER.toString(),
                    )
            },
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        bootloader.latest?.let {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(Res.string.firmware_update_bootloader_latest, it.toString()),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/**
 * Offers the OTAFIX bootloader upgrade where an image exists for the device's Board-ID.
 *
 * Destructive, so it sits behind a confirmation and is rendered as a low-emphasis text button rather than anything that
 * competes with the primary update action — the same treatment [BootloaderWarningCard] uses. Factory erase is not
 * offered here: it lives on the update action itself as the [WipeDeviceToggle] opt-in, so an erase always ends with a
 * release installed. A missing bootloader image hides the card — that is a coverage gap, not something a user can act
 * on.
 */
@Composable
internal fun BootloaderUpgradeCard(
    deviceName: String,
    latestBootloader: String?,
    onBootloaderUpgrade: () -> Unit,
    confirmMessage: String = stringResource(Res.string.firmware_maintenance_upgrade_confirm_text, deviceName),
) {
    var showUpgradeConfirmation by rememberSaveable { mutableStateOf(false) }

    if (showUpgradeConfirmation) {
        MeshtasticDialog(
            onDismiss = { showUpgradeConfirmation = false },
            title = stringResource(Res.string.firmware_maintenance_upgrade_confirm_title),
            message = confirmMessage,
            confirmText = stringResource(Res.string.firmware_maintenance_upgrade_bootloader_action),
            onConfirm = {
                showUpgradeConfirmation = false
                onBootloaderUpgrade()
            },
            dismissText = stringResource(Res.string.cancel),
        )
    }

    StyledCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            ButtonRow {
                TextButton(onClick = { showUpgradeConfirmation = true }) {
                    Text(stringResource(Res.string.firmware_maintenance_upgrade_bootloader_action))
                }
            }
            latestBootloader?.let {
                Text(
                    text = stringResource(Res.string.firmware_maintenance_bootloader_latest_hint, it),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 12.dp),
                )
            }
        }
    }
}

/**
 * The bootloader upgrade over Bluetooth or USB. The dialog asks which bootloader to install (the latest, another
 * release or an own file) and which firmware goes back afterwards: the user's own file, or the official release when
 * there is one, named as such with what that may cost.
 */
@Composable
private fun BootloaderChoiceCard(
    confirmText: String,
    infoText: StringResource,
    reinstallVersion: String?,
    actions: FirmwareUpdateActions,
    onUpgrade: () -> Unit,
    latestBootloader: String? = null,
) {
    var asking by rememberSaveable { mutableStateOf(false) }
    var manual by rememberSaveable { mutableStateOf(false) }

    if (manual) ManualBootloaderDialog(actions) { manual = false }
    if (asking) {
        BootloaderChoiceDialog(
            confirmText = confirmText,
            reinstallVersion = reinstallVersion,
            actions = actions,
            onUpgrade = onUpgrade,
            onDismiss = { asking = false },
            onManual = {
                asking = false
                actions.onLoadSavedBootloaders()
                manual = true
            },
        )
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedButton(
                onClick = {
                    actions.onChooseBootloaderVersion(null)
                    asking = true
                },
                modifier = Modifier.weight(1f),
            ) {
                Icon(MeshtasticIcons.SystemUpdate, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(Res.string.firmware_nrf_tools_bootloader))
            }
            InfoButton(Res.string.firmware_nrf_tools_bootloader, infoText, tint = Color(HINT_INFO_YELLOW))
        }
        latestBootloader?.let {
            Text(
                text = stringResource(Res.string.firmware_maintenance_bootloader_latest_hint, it),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 12.dp),
            )
        }
    }
}

@Composable
@Suppress("LongMethod")
private fun BootloaderChoiceDialog(
    confirmText: String,
    reinstallVersion: String?,
    actions: FirmwareUpdateActions,
    onUpgrade: () -> Unit,
    onDismiss: () -> Unit,
    onManual: () -> Unit,
) {
    val picker = actions.bootloaderPicker
    var listShown by rememberSaveable { mutableStateOf(false) }
    var original by rememberSaveable { mutableStateOf(false) }
    var riskAccepted by rememberSaveable(picker.version, picker.ownFileName) { mutableStateOf(false) }
    val useOriginal = original && reinstallVersion != null
    // Anything but the latest bootloader needs its own confirmation before the dialog can go on.
    val ready = picker.isLatest || riskAccepted

    InfoWindow(title = stringResource(Res.string.firmware_maintenance_upgrade_confirm_title), onDismiss = onDismiss) {
        OutlinedButton(onClick = onManual, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(Res.string.firmware_bootloader_manual))
        }
        Text(text = confirmText, style = MaterialTheme.typography.bodyMedium)

        Text(
            text = stringResource(Res.string.firmware_bootloader_which),
            style = MaterialTheme.typography.titleSmall,
        )
        BootloaderOption(stringResource(Res.string.firmware_bootloader_latest_option), picker.isLatest) {
            actions.onChooseBootloaderVersion(null)
        }
        BootloaderOption(
            picker.version ?: stringResource(Res.string.firmware_bootloader_other_version),
            picker.version != null,
        ) {
            listShown = !listShown
            if (picker.versions.isEmpty()) actions.onLoadBootloaderVersions()
        }
        if (listShown) {
            if (picker.loading) ProgressSpinner()
            picker.versions.forEach { tag ->
                ButtonRow {
                    TextButton(
                        onClick = {
                            listShown = false
                            actions.onChooseBootloaderVersion(tag)
                        },
                    ) {
                        Text(tag)
                    }
                }
            }
        }
        BootloaderOption(
            picker.ownFileName ?: stringResource(Res.string.firmware_bootloader_own_package),
            picker.ownFileName != null,
            actions.onPickBootloaderPackage,
        )
        if (!picker.isLatest) {
            Text(
                text = stringResource(Res.string.firmware_bootloader_risk),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.error,
            )
            BootloaderOption(stringResource(Res.string.firmware_bootloader_risk_accept), riskAccepted) {
                riskAccepted = !riskAccepted
            }
        }

        Text(
            text = stringResource(Res.string.firmware_bootloader_then_firmware),
            style = MaterialTheme.typography.titleSmall,
        )
        BootloaderOption(stringResource(Res.string.firmware_bootloader_my_file), !useOriginal) {
            original = false
        }
        if (reinstallVersion == null) {
            Text(
                text = stringResource(Res.string.firmware_bootloader_no_release),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        } else {
            BootloaderOption(
                stringResource(Res.string.firmware_bootloader_use_original, reinstallVersion),
                useOriginal,
            ) {
                original = true
            }
            Text(
                text = stringResource(Res.string.firmware_bootloader_original_warning, reinstallVersion),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
            )
        }
        ButtonRow {
            OutlinedButton(
                onClick = {
                    onDismiss()
                    Logger.i { "Bootloader upgrade: confirmed, latest=${picker.isLatest}, official fw=$useOriginal" }
                    if (useOriginal) onUpgrade() else actions.onBleBootloaderOwnFile()
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = ready,
            ) {
                Text(stringResource(Res.string.next))
            }
        }
    }
}

/** One choice in the bootloader dialog: filled with a tick when chosen, outlined otherwise. */
@Composable
private fun BootloaderOption(label: String, selected: Boolean, onClick: () -> Unit) {
    if (selected) {
        Button(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
            Icon(MeshtasticIcons.Check, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(label)
        }
    } else {
        OutlinedButton(onClick = onClick, modifier = Modifier.fillMaxWidth()) { Text(label) }
    }
}

/** The `Last-Fault:` line a USB maintenance drive reported, in the bootloader's own format so it can be quoted. */
@Composable
internal fun BootloaderFaultLine(fault: BootloaderFault) {
    Text(
        stringResource(Res.string.firmware_maintenance_bootloader_last_fault, fault.toString()),
        modifier = Modifier.padding(top = 16.dp),
        style = MaterialTheme.typography.bodySmall,
        fontFamily = LocalMonospaceFontFamily.current,
        color = MaterialTheme.colorScheme.error,
        textAlign = TextAlign.Center,
    )
}

/**
 * Installed against latest bootloader, read from the drive before an upgrade is written. The drive's full tag tells
 * pre-2.6.0 builds apart, which the running firmware's packed `bootloader_version` cannot.
 */
@Composable
internal fun BootloaderReviewState(versions: BootloaderVersions, onUpgrade: () -> Unit, onSkip: () -> Unit) {
    val title =
        if (versions.isCurrent) {
            Res.string.firmware_maintenance_bootloader_up_to_date
        } else {
            UsbFileSaveStep.BootloaderUpgrade.title()
        }
    UsbStepsLayout(title = stringResource(title)) {
        UpdateModeStep()
        UsbStepCard(
            number = 2,
            title = stringResource(Res.string.firmware_usb_step_choose_drive),
            text = stringResource(Res.string.firmware_usb_drive_read),
            done = true,
        )
        UsbStepCard(
            number = 3,
            done = versions.isCurrent,
            title =
            stringResource(
                if (versions.isCurrent) {
                    Res.string.firmware_usb_step_check_bootloader
                } else {
                    Res.string.firmware_usb_step_install_bootloader
                },
            ),
            text =
            stringResource(
                if (versions.isCurrent) {
                    Res.string.firmware_maintenance_bootloader_up_to_date_hint
                } else {
                    Res.string.firmware_usb_step_install_bootloader_body
                },
            ),
        ) {
            Text(
                stringResource(
                    Res.string.firmware_maintenance_bootloader_installed,
                    versions.installed ?: stringResource(Res.string.unknown),
                ),
                style = MaterialTheme.typography.bodyMedium,
                fontFamily = LocalMonospaceFontFamily.current,
            )
            Text(
                stringResource(Res.string.firmware_maintenance_bootloader_available, versions.available),
                style = MaterialTheme.typography.bodyMedium,
                fontFamily = LocalMonospaceFontFamily.current,
            )
            if (versions.isCurrent) {
                Button(onClick = onSkip) { Text(stringResource(Res.string.next)) }
            } else {
                // Stacked: the step column is narrow, and a translated label must not squeeze the primary action.
                Button(onClick = onUpgrade, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(Res.string.firmware_usb_install_bootloader))
                }
                OutlinedButton(onClick = onSkip, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(Res.string.skip))
                }
            }
        }
    }
}

/** A USB pass: its title, a retry explanation when the last attempt at this pass failed, then its numbered steps. */
@Composable
private fun UsbStepsLayout(title: String, retryMessage: UiText? = null, steps: @Composable ColumnScope.() -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = spacedBy(12.dp)) {
        Icon(
            MeshtasticIcons.Usb,
            contentDescription = null,
            modifier = Modifier.size(64.dp),
            tint = MaterialTheme.colorScheme.primary,
        )
        Text(
            title,
            modifier = Modifier.semantics { heading() },
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center,
        )
        retryMessage?.let {
            Text(
                it.asString(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.error,
                textAlign = TextAlign.Center,
            )
        }
        steps()
    }
}

/** One numbered step: a check once it is done, otherwise its number, and the action it needs, if any. */
@Composable
private fun UsbStepCard(
    number: Int,
    title: String,
    text: String,
    done: Boolean = false,
    action: (@Composable ColumnScope.() -> Unit)? = null,
) {
    val colors = MaterialTheme.colorScheme
    StyledCard(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(16.dp), horizontalArrangement = spacedBy(12.dp)) {
            Box(
                modifier =
                Modifier.size(28.dp)
                    .background(if (done) colors.primary else colors.secondaryContainer, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                if (done) {
                    Icon(
                        MeshtasticIcons.Check,
                        contentDescription = stringResource(Res.string.firmware_usb_step_done),
                        tint = colors.onPrimary,
                        modifier = Modifier.size(18.dp),
                    )
                } else {
                    Text("$number", style = MaterialTheme.typography.labelLarge, color = colors.onSecondaryContainer)
                }
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = spacedBy(8.dp)) {
                Text(title, modifier = Modifier.semantics { heading() }, style = MaterialTheme.typography.titleMedium)
                Text(text, style = MaterialTheme.typography.bodyMedium, color = colors.onSurfaceVariant)
                action?.let { buttons ->
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = buttonsAlignment(),
                        verticalArrangement = spacedBy(8.dp),
                    ) {
                        buttons()
                    }
                }
            }
        }
    }
}

/** The app restarts the radio into update mode before any USB pass asks for its drive. */
@Composable
private fun UpdateModeStep() {
    UsbStepCard(
        number = 1,
        title = stringResource(Res.string.firmware_usb_step_update_mode),
        text = stringResource(Res.string.firmware_usb_step_update_mode_done),
        done = true,
    )
}

private fun UsbFileSaveStep.title(): StringResource = when (this) {
    UsbFileSaveStep.Firmware -> Res.string.firmware_usb_title_firmware
    UsbFileSaveStep.FactoryErase -> Res.string.firmware_usb_title_erase
    UsbFileSaveStep.BootloaderUpgrade -> Res.string.firmware_usb_title_bootloader
}

/** What picking the drive does on this pass; only a bootloader pass stops to show versions before writing. */
private fun UsbFileSaveStep.chooseDriveText(): StringResource = when (this) {
    UsbFileSaveStep.Firmware -> Res.string.firmware_usb_choose_drive_firmware
    UsbFileSaveStep.FactoryErase -> Res.string.firmware_usb_choose_drive_erase
    UsbFileSaveStep.BootloaderUpgrade -> Res.string.firmware_usb_choose_drive_bootloader
}

/**
 * Copy for a pre-flight refusal shown inline next to the disabled button.
 *
 * Resolves the same [usbMaintenanceRefusalMessage] mapping the ViewModel uses for a refusal raised mid-flow, so the two
 * call sites can never drift out of sync with each other.
 */
@Composable
private fun usbMaintenanceRefusalText(refusal: UsbMaintenanceRefusal): String =
    usbMaintenanceRefusalMessage(refusal).asString()

@Composable
private fun BootloaderWarningCard(deviceHardware: DeviceHardware, onDismissForDevice: () -> Unit) {
    val openUrl = rememberOpenUrl()

    StyledCard(
        modifier = Modifier.fillMaxWidth(),
        baseColor = MaterialTheme.colorScheme.errorContainer,
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = MeshtasticIcons.Warning, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(
                    text =
                    stringResource(Res.string.firmware_update_usb_bootloader_warning, deviceHardware.displayName),
                    style = MaterialTheme.typography.bodyMedium,
                )
            }

            val slug = deviceHardware.hwModelSlug
            if (slug.equals("RAK4631", ignoreCase = true)) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = stringResource(Res.string.firmware_update_rak4631_bootloader_hint),
                    style = MaterialTheme.typography.bodySmall,
                )
            }

            val infoUrl = deviceHardware.bootloaderInfoUrl
            if (!infoUrl.isNullOrEmpty()) {
                Spacer(Modifier.height(8.dp))
                ButtonRow {
                    TextButton(onClick = { openUrl(infoUrl) }) { Text(text = stringResource(Res.string.learn_more)) }
                }
            }

            Spacer(Modifier.height(8.dp))
            ButtonRow {
                TextButton(onClick = onDismissForDevice) {
                    Text(text = stringResource(Res.string.dont_show_again_for_device))
                }
            }
        }
    }
}

@Composable
private fun ReleaseTypeSelector(
    selectedReleaseType: FirmwareReleaseType,
    showNightly: Boolean,
    onReleaseTypeSelect: (FirmwareReleaseType) -> Unit,
) {
    val types = buildList {
        add(FirmwareReleaseType.STABLE to Res.string.firmware_update_stable)
        add(FirmwareReleaseType.ALPHA to Res.string.firmware_update_alpha)
        if (showNightly) add(FirmwareReleaseType.NIGHTLY to Res.string.firmware_update_nightly)
        add(FirmwareReleaseType.LOCAL to Res.string.firmware_update_local_file)
    }
    val ours = selectedReleaseType == FirmwareReleaseType.MTSW
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        // First where the firmware comes from (a channel on the internet or a file), then whose it is. Ours has one
        // channel only, the one marked as stable.
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            types.forEachIndexed { index, (type, label) ->
                val stableOfOurs = ours && type == FirmwareReleaseType.STABLE
                SegmentedButton(
                    selected = selectedReleaseType == type || stableOfOurs,
                    onClick = { if (!stableOfOurs) onReleaseTypeSelect(type) },
                    enabled = !ours || type == FirmwareReleaseType.STABLE || type == FirmwareReleaseType.LOCAL,
                    shape = SegmentedButtonDefaults.itemShape(index = index, count = types.size),
                ) {
                    Text(stringResource(label))
                }
            }
        }
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            val original = !ours && selectedReleaseType != FirmwareReleaseType.LOCAL
            SegmentedButton(
                selected = original,
                onClick = { if (!original) onReleaseTypeSelect(FirmwareReleaseType.STABLE) },
                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
            ) {
                Text(stringResource(Res.string.firmware_source_original))
            }
            SegmentedButton(
                selected = ours,
                onClick = { if (!ours) onReleaseTypeSelect(FirmwareReleaseType.MTSW) },
                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
            ) {
                Text(stringResource(Res.string.firmware_source_mtsw))
            }
        }
    }
}

/**
 * One step of a running update: the plain stage title and message over a bar, with the transport's own phase text kept
 * under Details.
 *
 * @param determinate True where [ProgressState.progress] measures something (downloading, sending); waits get an
 *   indeterminate bar, since a still bar reads as stalled.
 */
@Composable
internal fun ProgressContent(
    stage: FirmwareUpdateStage,
    progressState: ProgressState?,
    onCancel: (() -> Unit)?,
    onPlayChirpyHop: (() -> Unit)?,
    determinate: Boolean = false,
    detailsExpanded: Boolean = false,
    onDetailsExpandedChange: (Boolean) -> Unit = {},
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
    ) {
        Text(
            stage.title().asString(),
            modifier =
            Modifier.semantics {
                heading()
                liveRegion = LiveRegionMode.Polite
            },
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center,
        )
        stage.message()?.let { message ->
            Spacer(Modifier.height(8.dp))
            Text(
                text = message.asString(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }

        Spacer(Modifier.height(24.dp))
        val barModifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)
        if (determinate && progressState != null) {
            ProgressLine(progress = progressState.progress, modifier = barModifier)
        } else {
            // Waits (reboot, bootloader swap) have no measure of progress; a full static bar read as stalled.
            ProgressSpinner(size = 64.dp)
        }

        progressState?.details?.let { details ->
            Spacer(Modifier.height(8.dp))
            Text(
                text = details.asString(),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }

        progressState?.hint?.let { hint ->
            Spacer(Modifier.height(8.dp))
            Text(
                text = hint.asString(),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primaryText,
                textAlign = TextAlign.Center,
            )
        }

        // A stop or a file check has no transport behind it, so its phase text only repeats the title.
        val phase = progressState?.message?.asString().orEmpty()
        if (phase.isNotEmpty() && stage.isUpdateStep) {
            Spacer(Modifier.height(8.dp))
            DetailsSection(phase, expanded = detailsExpanded, onExpandedChange = onDetailsExpandedChange)
        }

        if (onPlayChirpyHop != null) {
            Spacer(Modifier.height(16.dp))
            ChirpyHopPlayButton(onClick = onPlayChirpyHop)
        }
        if (onCancel != null) {
            Spacer(Modifier.height(24.dp))
            OutlinedButton(onClick = onCancel) { Text(stringResource(Res.string.cancel)) }
        }
    }
}

/** Technical text most people never need, collapsed until asked for. */
@Composable
private fun DetailsSection(text: String, expanded: Boolean, onExpandedChange: (Boolean) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        TextButton(
            onClick = { onExpandedChange(!expanded) },
            modifier =
            Modifier.semantics {
                if (expanded) {
                    collapse {
                        onExpandedChange(false)
                        true
                    }
                } else {
                    expand {
                        onExpandedChange(true)
                        true
                    }
                }
            },
        ) {
            Text(stringResource(Res.string.firmware_update_details))
            Spacer(Modifier.width(4.dp))
            Icon(
                if (expanded) MeshtasticIcons.ExpandLess else MeshtasticIcons.ExpandMore,
                contentDescription = null,
            )
        }
        AnimatedVisibility(visible = expanded) {
            SelectionContainer {
                Text(
                    text = text,
                    modifier = Modifier.fillMaxWidth(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

/**
 * One USB pass as numbered steps. The radio is already in update mode, so the first step is done and the drive is the
 * step the person acts on; a bootloader pass shows versions on its own third step before anything is written.
 */
@Composable
internal fun AwaitingFileSaveState(
    state: FirmwareUpdateState.AwaitingFileSave,
    onSaveFile: ((String) -> Unit)?,
    onPickVolume: () -> Unit,
) {
    // A maintenance pass has no artifact yet: the image is chosen from what the volume reports, so the user points at
    // the drive and the app names the file. Where the platform picks drives (no onSaveFile), firmware does the same.
    val fileName = state.fileName
    UsbStepsLayout(title = stringResource(state.step.title()), retryMessage = state.retryMessage) {
        UpdateModeStep()
        if (fileName != null && onSaveFile != null) {
            UsbStepCard(
                number = 2,
                title = stringResource(Res.string.firmware_usb_step_save),
                text = stringResource(Res.string.firmware_usb_step_save_text),
            ) {
                Button(onClick = { onSaveFile(fileName) }) {
                    Text(stringResource(Res.string.firmware_usb_save_firmware))
                }
            }
        } else {
            UsbStepCard(
                number = 2,
                title = stringResource(Res.string.firmware_usb_step_choose_drive),
                text = stringResource(state.step.chooseDriveText()),
            ) {
                Button(onClick = onPickVolume) { Text(stringResource(Res.string.firmware_usb_choose_drive)) }
            }
        }
        ExpandMotion(visible = state.step == UsbFileSaveStep.BootloaderUpgrade) {
            UsbStepCard(
                number = 3,
                title = stringResource(Res.string.firmware_usb_step_install_bootloader),
                text = stringResource(Res.string.firmware_usb_step_install_bootloader_pending),
            )
        }
    }
}

@Composable
private fun VerificationFailedState(
    onRetry: () -> Unit,
    restoreRefused: Boolean = false,
    factoryResetNotApplied: Boolean = false,
    onIgnore: () -> Unit,
) {
    Icon(
        MeshtasticIcons.Warning,
        contentDescription = null,
        modifier = Modifier.size(64.dp),
        tint = MaterialTheme.colorScheme.error,
    )
    Spacer(Modifier.height(24.dp))
    // A restore refused while another radio stayed selected is not a timeout: the image is written, but the updated
    // radio is not the selected one, so the selection instruction is the whole message and the timeout text never
    // shows for a refused restore.
    Text(
        stringResource(
            if (restoreRefused) {
                Res.string.firmware_update_reconnect_needs_selection
            } else {
                Res.string.firmware_update_verification_failed
            },
        ),
        color = MaterialTheme.colorScheme.error,
        style = MaterialTheme.typography.bodyLarge,
        textAlign = TextAlign.Center,
    )
    if (factoryResetNotApplied) {
        Spacer(Modifier.height(12.dp))
        Text(
            text = stringResource(Res.string.firmware_update_reset_not_applied),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
    Spacer(Modifier.height(32.dp))
    Row(horizontalArrangement = spacedBy(16.dp)) {
        OutlinedButton(onClick = onRetry) {
            Icon(MeshtasticIcons.Refresh, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(stringResource(Res.string.firmware_update_try_again))
        }
        Button(onClick = onIgnore) { Text(stringResource(Res.string.firmware_update_done)) }
    }
}

@Composable
internal fun ErrorState(
    state: FirmwareUpdateState.Error,
    onRetry: () -> Unit,
    usbHint: Boolean = false,
    onUsbUpdate: () -> Unit = {},
    needsOwnFile: Boolean = false,
    detailsExpanded: Boolean = false,
    onDetailsExpandedChange: (Boolean) -> Unit = {},
) {
    val openUrl = rememberOpenUrl()
    val advice = state.bootloaderAdvice
    Icon(
        MeshtasticIcons.Warning,
        contentDescription = null,
        modifier = Modifier.size(64.dp),
        tint = MaterialTheme.colorScheme.error,
    )
    Spacer(Modifier.height(24.dp))
    Text(
        if (advice) {
            stringResource(Res.string.firmware_update_not_in_update_mode_title)
        } else {
            FirmwareUpdateStage.Failed.title().asString()
        },
        modifier = Modifier.semantics { heading() },
        style = MaterialTheme.typography.titleLarge,
        textAlign = TextAlign.Center,
    )
    Spacer(Modifier.height(8.dp))
    Text(
        if (advice) stringResource(Res.string.firmware_update_not_in_update_mode_message) else state.error.asString(),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center,
    )
    if (advice) {
        TextButton(onClick = { openUrl(BOOTLOADER_UPDATE_DOCS_URL) }) { Text(stringResource(Res.string.learn_more)) }
    }
    ExpandMotion(visible = state.factoryResetNotApplied) {
        Spacer(Modifier.height(12.dp))
        Text(
            text = stringResource(Res.string.firmware_update_reset_not_applied),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
    // The advice replaces the failure's own text, which then moves under Details.
    ExpandMotion(value = if (advice) state.details ?: state.error else state.details) { details ->
        Spacer(Modifier.height(8.dp))
        DetailsSection(details.asString(), expanded = detailsExpanded, onExpandedChange = onDetailsExpandedChange)
    }
    if (usbHint) {
        Spacer(Modifier.height(16.dp))
        Text(
            stringResource(Res.string.firmware_update_usb_hint),
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(16.dp))
        val label =
            if (needsOwnFile) Res.string.firmware_update_usb_pick_file else Res.string.firmware_update_usb_instead
        Button(onClick = onUsbUpdate) { Text(stringResource(label)) }
    }
    LocalFirmwareDfuReport.current()
    LocalFirmwareDfuFailureHint.current()
    Spacer(Modifier.height(32.dp))
    Button(onClick = onRetry) {
        Icon(MeshtasticIcons.Refresh, contentDescription = null)
        Spacer(Modifier.width(8.dp))
        Text(stringResource(Res.string.firmware_update_try_again))
    }
}

@Composable
internal fun SuccessState(
    wasLowSpeedTransfer: Boolean = false,
    deviceWasWiped: Boolean = false,
    factoryResetNotApplied: Boolean = false,
    factoryResetUnconfirmed: Boolean = false,
    onDone: () -> Unit,
) {
    val haptic = LocalHapticFeedback.current
    val openUrl = rememberOpenUrl()
    LaunchedEffect(Unit) { haptic.performHapticFeedback(HapticFeedbackType.LongPress) }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            MeshtasticIcons.CheckCircle,
            contentDescription = null,
            modifier = Modifier.size(100.dp),
            tint = MaterialTheme.colorScheme.primary,
        )
        Spacer(Modifier.height(24.dp))
        Text(
            FirmwareUpdateStage.Done.title().asString(),
            color = MaterialTheme.colorScheme.primaryText,
            style = MaterialTheme.typography.headlineLarge,
            textAlign = TextAlign.Center,
        )
        if (deviceWasWiped) {
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(Res.string.firmware_update_success_wiped),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        } else if (factoryResetNotApplied) {
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(Res.string.firmware_update_success_reset_not_applied),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        } else if (factoryResetUnconfirmed) {
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(Res.string.firmware_update_success_reset_unconfirmed),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
        // The just-finished transfer was MTU-capped (stock bootloader). Now that the device is back and it's safe to
        // leave the app, offer a one-time OTAFIX upgrade tip for faster future updates.
        if (wasLowSpeedTransfer) {
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(Res.string.firmware_update_slow_bootloader_hint),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
            TextButton(onClick = { openUrl(OTAFIX_BOOTLOADER_URL) }) { Text(stringResource(Res.string.learn_more)) }
        }
        Spacer(Modifier.height(32.dp))
        val largeHeight = ButtonDefaults.LargeContainerHeight
        Button(
            onClick = onDone,
            shapes = ButtonDefaults.shapesFor(largeHeight),
            modifier = Modifier.fillMaxWidth().height(largeHeight).mainActionShadow(CircleShape),
        ) {
            Text(stringResource(Res.string.firmware_update_done), style = ButtonDefaults.textStyleFor(largeHeight))
        }
    }
}

private const val CHOOSE_PORT_INFO_YELLOW = 0xFFF5C839
