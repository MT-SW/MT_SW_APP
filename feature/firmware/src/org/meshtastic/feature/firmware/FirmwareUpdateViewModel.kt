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

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.binding
import dev.zacsweers.metrox.viewmodel.ViewModelKey
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import org.jetbrains.compose.resources.StringResource
import org.meshtastic.core.ble.BluetoothRepository
import org.meshtastic.core.ble.addressOnlyBleDevice
import org.meshtastic.core.common.di.ApplicationCoroutineScope
import org.meshtastic.core.common.state.HiddenFeaturesUnlock
import org.meshtastic.core.common.state.OperationLease
import org.meshtastic.core.common.state.RadioOperation
import org.meshtastic.core.common.state.RadioOperationLock
import org.meshtastic.core.common.util.CommonUri
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.datastore.model.PendingFirmwareRecovery
import org.meshtastic.core.model.DeviceAddress
import org.meshtastic.core.model.DeviceHardware
import org.meshtastic.core.model.FirmwareRelease
import org.meshtastic.core.model.FirmwareReleaseType
import org.meshtastic.core.model.InterfaceId
import org.meshtastic.core.model.MaintenanceUf2Manifest
import org.meshtastic.core.model.MyNodeInfo
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.model.asDeviceVersion
import org.meshtastic.core.model.util.anonymize
import org.meshtastic.core.repository.ConnectionIdentity
import org.meshtastic.core.repository.DeviceHardwareRepository
import org.meshtastic.core.repository.FirmwareReleaseRepository
import org.meshtastic.core.repository.FirmwareUpdateAuthorization
import org.meshtastic.core.repository.FirmwareUpdateStatusRepository
import org.meshtastic.core.repository.MaintenanceUf2Repository
import org.meshtastic.core.repository.NodeManager
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.NodeRestartTracker
import org.meshtastic.core.repository.PlatformAnalytics
import org.meshtastic.core.repository.RadioConfigRepository
import org.meshtastic.core.repository.RadioController
import org.meshtastic.core.repository.RadioOwnership
import org.meshtastic.core.repository.RadioPrefs
import org.meshtastic.core.repository.RadioSessionContext
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.core.repository.isBle
import org.meshtastic.core.repository.isSerial
import org.meshtastic.core.repository.isTcp
import org.meshtastic.core.repository.selectedDevice
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.UiText
import org.meshtastic.core.resources.firmware_maintenance_cdc_unblock_failed
import org.meshtastic.core.resources.firmware_maintenance_copy_failed
import org.meshtastic.core.resources.firmware_maintenance_wrong_destination
import org.meshtastic.core.resources.firmware_recovery_ble_usb
import org.meshtastic.core.resources.firmware_update_archive_missing_target
import org.meshtastic.core.resources.firmware_update_battery_low
import org.meshtastic.core.resources.firmware_update_bootloader_already_current
import org.meshtastic.core.resources.firmware_update_context_changed
import org.meshtastic.core.resources.firmware_update_copying
import org.meshtastic.core.resources.firmware_update_extracting
import org.meshtastic.core.resources.firmware_update_failed
import org.meshtastic.core.resources.firmware_update_filename_unavailable
import org.meshtastic.core.resources.firmware_update_flashing
import org.meshtastic.core.resources.firmware_update_invalid_local_file_detail
import org.meshtastic.core.resources.firmware_update_method_ble
import org.meshtastic.core.resources.firmware_update_method_esp_usb
import org.meshtastic.core.resources.firmware_update_method_usb
import org.meshtastic.core.resources.firmware_update_method_wifi
import org.meshtastic.core.resources.firmware_update_missing_target
import org.meshtastic.core.resources.firmware_update_no_device
import org.meshtastic.core.resources.firmware_update_requires_bin
import org.meshtastic.core.resources.firmware_update_requires_ota_zip
import org.meshtastic.core.resources.firmware_update_requires_uf2
import org.meshtastic.core.resources.firmware_update_retrieval_failed
import org.meshtastic.core.resources.firmware_update_stopping
import org.meshtastic.core.resources.firmware_update_unidentified_device
import org.meshtastic.core.resources.firmware_update_unknown_error
import org.meshtastic.core.resources.firmware_update_unsupported_update_method
import org.meshtastic.core.resources.getStringSuspend
import org.meshtastic.core.resources.unknown
import org.meshtastic.core.ui.theme.AppUiOptions
import org.meshtastic.feature.firmware.backup.DeviceSettingsBackup
import org.meshtastic.proto.Config
import org.meshtastic.sdk.AdminResult
import org.meshtastic.sdk.ConnectionState
import org.meshtastic.sdk.LogSink
import org.meshtastic.sdk.firmwareupdate.dfu.parseDfuZipEntries
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds

// Bench measurement (Wio Tracker L1, 2 MB UF2): consume + reboot can outlast 30 s by a hair.
private val DEVICE_DETACH_TIMEOUT = 60.seconds

private val NRF_REBOOT_DELAY = 5.seconds

/** How long the post-update permission preflight waits for the updated firmware to enumerate. */
private const val USB_REATTACH_PERMISSION_WAIT = 30_000L

// A weak BLE link may need several connect attempts plus the full handshake before the node reports back.
private val VERIFY_TIMEOUT = 2.minutes

// A stock bootloader before 0.10.0 can hang after the upload until the firmware's 90 s watchdog resets the radio.
private val SLOW_BOOTLOADER_VERIFY_TIMEOUT = 4.minutes
private val VERIFY_DELAY = 2.seconds
private const val BLE_ADDRESS_PREFIX = "x"
private const val MIN_BATTERY_LEVEL = 10
private const val LOCAL_RELEASE_ID = "local"

/**
 * ViewModel driving the firmware update screen. Coordinates release checking, file retrieval, transport-specific update
 * execution, and post-update device verification.
 */
private const val VERSIONS_KEEP_MS = 5_000L

@Suppress("LongParameterList", "TooManyFunctions", "LargeClass")
@ViewModelKey
@ContributesIntoMap(AppScope::class, binding<ViewModel>())
class FirmwareUpdateViewModel(
    private val firmwareReleaseRepository: FirmwareReleaseRepository,
    private val deviceHardwareRepository: DeviceHardwareRepository,
    private val maintenanceUf2Repository: MaintenanceUf2Repository,
    private val nodeRepository: NodeRepository,
    private val radioController: RadioController,
    private val radioPrefs: RadioPrefs,
    private val bootloaderWarningDataSource: BootloaderWarningSource,
    private val firmwareRecoveryDataSource: FirmwareRecoverySource,
    private val firmwareUpdateManager: FirmwareUpdateManager,
    private val usbManager: FirmwareUsbManager,
    private val fileHandler: FirmwareFileHandler,
    private val firmwareRetriever: FirmwareRetriever,
    private val radioOperationLock: RadioOperationLock,
    private val applicationScope: ApplicationCoroutineScope,
    private val hiddenFeaturesUnlock: HiddenFeaturesUnlock,
    private val analytics: PlatformAnalytics,
    private val nodeRestartTracker: NodeRestartTracker,
    private val bluetoothRepository: BluetoothRepository,
    private val firmwareUpdateStatusRepository: FirmwareUpdateStatusRepository,
    private val uiPrefs: UiPrefs,
    private val radioConfigRepository: RadioConfigRepository,
    private val deviceBackup: DeviceSettingsBackup,
    private val nodeManager: NodeManager,
) : ViewModel() {

    /** The USB maintenance sequence's hold on the radio. Spans several passes, so it cannot use `withOperation`. */
    private var maintenanceLease: OperationLease? = null

    val state: StateFlow<FirmwareUpdateState>
        field: MutableStateFlow<FirmwareUpdateState> = MutableStateFlow(FirmwareUpdateState.Idle)

    val connectionState = radioController.connectionState

    val nightlyUnlocked: StateFlow<Boolean> = hiddenFeaturesUnlock.unlocked

    val chirpyHopBestScore: StateFlow<Int> = uiPrefs.chirpyHopBestScore

    fun recordChirpyHopScore(score: Int) = uiPrefs.recordChirpyHopScore(score)

    val selectedReleaseType: StateFlow<FirmwareReleaseType>
        field: MutableStateFlow<FirmwareReleaseType> =
        MutableStateFlow(
            // The source chosen last time stays.
            if (AppUiOptions.state.value[UiOptions.FIRMWARE_SOURCE_MTSW] == 1) {
                FirmwareReleaseType.MTSW
            } else {
                FirmwareReleaseType.STABLE
            },
        )

    /** Every version of the chosen channel, newest first, to take another one than the newest. */
    @OptIn(ExperimentalCoroutinesApi::class)
    val channelReleases: StateFlow<List<FirmwareRelease>> =
        selectedReleaseType
            .mapLatest { type ->
                // Next to the own file every version is offered: the original ones and ours.
                val types =
                    if (type == FirmwareReleaseType.LOCAL) {
                        listOf(FirmwareReleaseType.STABLE, FirmwareReleaseType.ALPHA, FirmwareReleaseType.MTSW)
                    } else {
                        listOf(type)
                    }
                types
                    .flatMap { safeCatching { firmwareReleaseRepository.listReleases(it) }.getOrNull().orEmpty() }
                    .distinctBy { it.id }
                    // Ours stay as GitHub lists them, newest first: V3 may be built on the same base as V2.
                    .let { all ->
                        if (type == FirmwareReleaseType.MTSW) all else all.sortedByDescending { it.asDeviceVersion() }
                    }
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(VERSIONS_KEEP_MS), emptyList())

    val selectedRelease: StateFlow<FirmwareRelease?>
        field: MutableStateFlow<FirmwareRelease?> = MutableStateFlow(null)

    val deviceHardware: StateFlow<DeviceHardware?>
        field: MutableStateFlow<DeviceHardware?> = MutableStateFlow(null)

    val currentFirmwareVersion: StateFlow<String?>
        field: MutableStateFlow<String?> = MutableStateFlow(null)

    /**
     * The `Last-Fault:` a drive reported during the current USB maintenance sequence. The bootloader prints the record
     * once, so the first one read is kept for the rest of the sequence, past the reboot that drops it from the drive.
     */
    val bootloaderFault: StateFlow<BootloaderFault?>
        field: MutableStateFlow<BootloaderFault?> = MutableStateFlow(null)

    /**
     * True where the USB firmware pass is written by picking the device's drive, so `INFO_UF2.TXT` is read and the
     * drive vetted first. Elsewhere the image is saved through a file picker, which grants access to that file only.
     */
    val picksUsbVolume: Boolean
        get() = usbManager.picksDriveForUpdate

    val pendingLocalFirmwareFile: StateFlow<PendingLocalFirmwareFile?>
        field: MutableStateFlow<PendingLocalFirmwareFile?> = MutableStateFlow(null)

    private var updateJob: Job? = null
    private var prepareJob: Job? = null
    private var tempFirmwareFile: FirmwareArtifact? = null
    private var pendingLocalFirmwareArtifact: FirmwareArtifact? = null
    private var originalDeviceAddress: String? = null

    /** The model and release the user picks for a device that is not connected; null for a connected device. */
    val standaloneChoice: StateFlow<StandaloneChoice?>
        field = MutableStateFlow<StandaloneChoice?>(null)

    /** True while an update of a port chosen by hand runs: there is no connected device to back up or verify with. */
    private var standaloneUpdate = false
    private var transferStarted = false

    /** The screen state an own-file update started from, null for a release from the list. */
    private var ownFileUpdate: FirmwareUpdateState.Ready? = null

    /** The firmware version verification waits for, from the release being installed; null for a local file. */
    private var expectedFirmwareVersion: String? = null

    /** Set when [checkForUpdates] enters recovery mode (disconnected + a saved record); consumed by [startUpdate]. */
    private var pendingRecovery: PendingFirmwareRecovery? = null

    /** True while the running update job started on a device already stranded in its bootloader. */
    private var runStrandedBefore = false

    /** True once the running update job persisted its own recovery record, so only it may retire one. */
    private var runPersistedRecord = false

    /** Shown in place of Success once the device verifies: the firmware was put back, the bootloader check failed. */
    private var errorOnceVerified: FirmwareUpdateState.Error? = null

    /** The wait for a cancelled run to stop; a second cancel during it must not release the radio early. */
    private var stopping: Job? = null

    /** Remaining legs of an in-flight USB maintenance sequence, head first. Empty outside a maintenance flow. */
    private var pendingUsbPasses: List<UsbFileSavePass> = emptyList()

    /** Hardware the running maintenance sequence targets; needed to choose images once a volume is read. */
    private var maintenanceHardware: DeviceHardware? = null

    /**
     * The in-flight USB write to a picked drive (a maintenance pass or a plain update), which runs on its own job
     * rather than [updateJob].
     *
     * Tracked so cancellation can stop the write before the hold on the radio is handed back — releasing while the
     * write is still running would re-enable transport recovery mid-write.
     */
    private var maintenanceWriteJob: Job? = null

    /** The drive read for [FirmwareUpdateState.ReviewingBootloader], written to if the user confirms the upgrade. */
    private var reviewedVolume: CommonUri? = null

    /**
     * True once an erase or bootloader image has been written, which is the point the device stops having a working
     * application. From then on failures re-offer the pass instead of surfacing a dead end.
     */
    private var destructiveWriteDone = false

    /**
     * Set by [startUpdate] when the user opted into a wipe on a transport that cannot erase flash (BLE/WiFi). Consumed
     * by [verifyUpdateResult]: the factory reset is only sent once the updated firmware is back up and verified — a
     * device we cannot confirm updated is never wiped.
     */
    private var pendingFactoryResetAfterUpdate = false

    /**
     * The visible outcome of this update's opted-in factory reset, or null when this update did not opt in. Consumed
     * from [pendingFactoryResetAfterUpdate] at verification start and preserved across retries, so an undelivered reset
     * stays reported as not applied and a dispatched or ambiguous reset is never attempted again.
     */
    private var postUpdateFactoryResetOutcome: PostUpdateFactoryResetResult? = null

    /** Identifies the current verification attempt so a superseded attempt cannot publish state or outcome changes. */
    private var verificationAttempt = 0L

    /** The update attempt being reported to analytics; finished once its first outcome is sent. */
    private var flashAttempt: FlashAttempt? = null

    // Declared before init: checkForUpdates resets them and can run from there.

    /** A saved release chosen on the screen; it stands in for the channel's latest one. */
    private var pickedSavedRelease: FirmwareRelease? = null

    /** A model taken by hand in place of the connected one's, to get its files from the internet. */
    private var pickedModel: DeviceHardware? = null

    /** The models a connected device can be given by hand: only of its own architecture, so the installer fits. */
    @OptIn(ExperimentalCoroutinesApi::class)
    val connectedModels: StateFlow<List<DeviceHardware>> by lazy {
        combine(deviceHardware.map { it?.architecture }.distinctUntilChanged(), channelReleases) { arch, releases ->
            arch to releases.filter { it.releaseType == FirmwareReleaseType.MTSW }
        }
            .distinctUntilChanged()
            .mapLatest { (architecture, ours) ->
                safeCatching { deviceHardwareRepository.listAll() }
                    .getOrNull()
                    .orEmpty()
                    .withReleaseTargets(ours, connectedArchitecture = architecture)
                    .filter { it.architecture == architecture && it.displayName.isNotBlank() }
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(VERSIONS_KEEP_MS), emptyList())
    }

    val nrfDriveToolState: StateFlow<NrfDriveToolState>
        field: MutableStateFlow<NrfDriveToolState> = MutableStateFlow(NrfDriveToolState.Idle)

    /** Firmware to put back after an erase, held between the two drive picks. */
    private var nrfToolFirmware: FirmwareArtifact? = null
    private var nrfToolKey: String? = null
    private var nrfToolLease: OperationLease? = null

    /** What the prepared firmware follows: an erase, otherwise the bootloader. */
    private var nrfToolErase = true

    fun setNrfToolErase(erase: Boolean) {
        nrfToolErase = erase
    }

    init {
        // Cleanup potential leftovers
        viewModelScope.launch {
            tempFirmwareFile = cleanupTemporaryFiles(fileHandler, tempFirmwareFile)
            checkForUpdates()
        }
        // One observer of every state write, so the foreground-service notification can follow a flash the user has
        // backgrounded without any write site having to remember to publish.
        viewModelScope.launch {
            state
                .map { it.toUpdateProgress() }
                .distinctUntilChanged()
                .collect(firmwareUpdateStatusRepository::publishProgress)
        }
        viewModelScope.launch { state.collect(::recordFlashOutcome) }
    }

    /** Success and failure follow from the state; cancels are reported where the user cancels. */
    private fun recordFlashOutcome(state: FirmwareUpdateState) {
        val attempt = flashAttempt ?: return
        when (state) {
            is FirmwareUpdateState.Updating -> attempt.recordProgress(state.progressState.progress)

            // A transfer the radio confirmed, or a file the drive consumed; verification is a separate wait.
            is FirmwareUpdateState.Success,
            FirmwareUpdateState.Verifying,
            -> attempt.succeeded()

            is FirmwareUpdateState.Error ->
                if ((state.error as? UiText.Resource)?.res == Res.string.firmware_update_bootloader_already_current) {
                    attempt.notNeeded(state.error.flashErrorClass())
                } else {
                    val failure = state.reportedFailure()
                    attempt.failed(failure.flashErrorClass(), failure.flashErrorMessage())
                }

            else -> Unit
        }
    }

    private fun beginFlashAttempt(
        ready: FirmwareUpdateState.Ready,
        method: FlashMethod?,
        releaseId: String?,
        channel: FirmwareReleaseType = selectedReleaseType.value,
        cleanInstall: Boolean = false,
    ) {
        flashAttempt?.cancelled()
        flashAttempt = method?.let {
            FlashAttempt.start(analytics, it, ready.deviceHardware, releaseId, channel, cleanInstall)
        }
    }

    /**
     * Opens a new attempt when the user retries a USB write whose last try was already reported as failed. A retry of
     * the firmware pass after an erase or bootloader image landed only reinstalls the firmware, so it reports as `uf2`.
     */
    private fun retryFlashAttemptIfFinished(step: UsbFileSaveStep = UsbFileSaveStep.Firmware) {
        val method = if (step == UsbFileSaveStep.Firmware) FlashMethod.Uf2 else null
        flashAttempt = flashAttempt?.let { if (it.isFinished) it.next(method ?: it.method) else it }
    }

    @OptIn(DelicateCoroutinesApi::class)
    override fun onCleared() {
        super.onCleared()
        prepareJob?.cancel()
        prepareJob = null
        // A maintenance sequence's lock must not outlive this ViewModel: the user may abandon the flow between
        // passes (e.g. navigating away after the erase leg but before picking the firmware save location), and a
        // leaked lock would permanently suppress the radio transport's auto-reconnect for the rest of the app
        // session — see startUsbMaintenance/advancePastPass. A no-op if no sequence was in flight.
        releaseMaintenanceLease()
        radioOperationLock.release(nrfToolLease)
        flashAttempt?.cancelled()
        firmwareUpdateStatusRepository.publishProgress(null)
        // viewModelScope is already cancelled when onCleared() runs, so launch cleanup on the
        // application-wide scope (SupervisorJob + ioDispatcher). ATOMIC start + NonCancellable
        // context keeps cleanup running even if something tries to cancel it mid-flight.
        val pendingArtifact = pendingLocalFirmwareArtifact
        pendingLocalFirmwareArtifact = null
        applicationScope.launch(start = CoroutineStart.ATOMIC) {
            withContext(NonCancellable) {
                tempFirmwareFile = cleanupTemporaryFiles(fileHandler, tempFirmwareFile)
                if (pendingArtifact != null && pendingArtifact != tempFirmwareFile) {
                    cleanupTemporaryFiles(fileHandler, pendingArtifact)
                }
                safeCatching { fileHandler.cleanupAllTemporaryFiles() }
                    .onFailure { Logger.w(it) { "Failed to cleanup remaining temp files" } }
            }
        }
    }

    fun setReleaseType(type: FirmwareReleaseType) {
        pickedSavedRelease = null
        uiPrefs.setUiOption(UiOptions.FIRMWARE_SOURCE_MTSW, if (type == FirmwareReleaseType.MTSW) 1 else 0)
        selectedReleaseType.value = type
        if (standaloneUpdate) {
            Logger.i { "Firmware update: channel $type chosen for a device with no connection" }
            // Our releases may carry boards the catalogue lacks, so the model list depends on the source.
            viewModelScope.launch {
                loadStandaloneModels()
                loadStandaloneReleases()
            }
            return
        }
        checkForUpdates()
    }

    fun cancelUpdate() {
        if (stopping?.isActive == true) return
        resetPostUpdateFactoryResetForNewAttempt()
        // First, so a handler that unwinds into Error as it is cancelled cannot report the cancel as a failure.
        flashAttempt?.cancelled()
        // Still downloading means the device never left its application, so no recovery record is owed.
        val retireRecord = !runStrandedBefore && runPersistedRecord && state.value is FirmwareUpdateState.Downloading
        val running = updateJob?.takeIf { !it.isCompleted }
        updateJob?.cancel()
        // This function finishes the cancel, so the cancelled job leaves the shared state alone.
        updateJob = null
        if (retireRecord) viewModelScope.launch { retireRecoveryRecord() }
        val write = maintenanceWriteJob
        if (write?.isActive == true) {
            // A pass is mid-write on its own job, which updateJob?.cancel() does not reach. Cancelling it is what
            // stops the write; its own cleanup releases the hold. Releasing here would re-enable transport recovery
            // while the USB write is still going.
            write.cancel()
        } else {
            // Nothing is writing — typically parked at AwaitingFileSave, where the job has already completed, so
            // cancelling it releases nothing and the hold would otherwise survive until onCleared().
            endMaintenanceSequence()
        }
        clearPendingLocalFirmwareFile()
        bootloaderFault.value = null
        if (running == null) {
            state.value = FirmwareUpdateState.Idle
            checkForUpdates()
            return
        }
        // A BLE DFU run cancelled in the bootloader sends a RESET first; nothing else may reach the radio until then.
        state.value =
            FirmwareUpdateState.Processing(
                ProgressState(UiText.Resource(Res.string.firmware_update_stopping)),
                FirmwareUpdateStage.Stopping,
            )
        stopping = viewModelScope.launch {
            running.join()
            if (updateJob == null) {
                state.value = FirmwareUpdateState.Idle
                checkForUpdates()
            }
        }
    }

    /**
     * Holds the screen at "Stopping" while a cancelled flash still has the radio, as a BLE run resetting the bootloader
     * does. Stop leaves the screen, so that run can belong to a view model already gone.
     */
    private suspend fun awaitFlashStopped() {
        val flashing = { holders: Map<Long, RadioOperation> -> RadioOperation.FirmwareUpdate in holders.values }
        if (!flashing(radioOperationLock.holders.value)) return
        state.value =
            FirmwareUpdateState.Processing(
                ProgressState(UiText.Resource(Res.string.firmware_update_stopping)),
                FirmwareUpdateStage.Stopping,
            )
        radioOperationLock.holders.first { !flashing(it) }
    }

    /** Drops a USB maintenance sequence and the hold it owns. Idempotent. */
    private fun endMaintenanceSequence() {
        maintenanceWriteJob = null
        pendingUsbPasses = emptyList()
        reviewedVolume = null
        destructiveWriteDone = false
        maintenanceHardware = null
        releaseMaintenanceLease()
    }

    /** The kind of an unknown connected board as the user said it: device address to architecture. */
    private var chosenKind: Pair<String, String>? = null

    /** The user said what the hardware is ("esp32", "nrf52" or "rp2040"), so that the right installer is used. */
    fun selectHardwareKind(architecture: String) {
        val ready = state.value as? FirmwareUpdateState.Ready ?: return
        Logger.i { "Firmware update: hardware kind $architecture chosen by hand, standalone=$standaloneUpdate" }
        resetNrfDriveTool()
        if (!standaloneUpdate) {
            chosenKind = radioPrefs.selectedDevice?.identity?.let { it to architecture }
            checkForUpdates()
            return
        }
        val hardware = DeviceHardware(displayName = ready.deviceHardware.displayName, architecture = architecture)
        pickedSavedRelease = null
        deviceHardware.value = hardware
        selectedReleaseType.value = FirmwareReleaseType.LOCAL
        editChoice { it.copy(model = null, releases = emptyList(), release = null) }
        state.value =
            ready.copy(
                release = null,
                deviceHardware = hardware,
                customFile = true,
                updateMethod =
                when {
                    standaloneDfuAddress(ready.address) != null -> FirmwareUpdateMethod.Ble
                    hardware.isEsp32Arc -> FirmwareUpdateMethod.EspUsb
                    else -> FirmwareUpdateMethod.Usb
                },
            )
    }

    @Suppress("LongMethod")
    fun checkForUpdates() {
        pickedModel = null
        resetNrfDriveTool()
        manualBootloader = null
        pickedSavedRelease = null
        standaloneUpdate = false
        standaloneChoice.value = null
        flashAttempt?.cancelled()
        resetPostUpdateFactoryResetForNewAttempt()
        updateJob?.cancel()
        clearPendingLocalFirmwareFile()
        updateJob = viewModelScope.launch {
            awaitFlashStopped()
            state.value = FirmwareUpdateState.Checking
            safeCatching {
                val ourNode = nodeRepository.myNodeInfo.value
                val address = radioPrefs.selectedDevice?.identity
                connectedDeviceAvailable = address != null && ourNode != null
                if (address == null || ourNode == null) {
                    // Not connected: offer to re-flash a device stranded in bootloader mode if we saved a
                    // recovery record when its (now-interrupted) update was triggered. Otherwise, no device.
                    enterRecoveryModeOrError()
                    return@launch
                }
                val found = getDeviceHardware(ourNode)
                // A board the app does not know takes the kind the user chose for it, which decides the installer.
                val kind = chosenKind?.takeIf { found.isUnidentified && it.first == address }?.second
                val deviceHardware = if (kind != null) found.copy(architecture = kind) else found
                this@FirmwareUpdateViewModel.deviceHardware.value = deviceHardware
                // A device the catalogue does not know has no online releases: it can only take the user's own file.
                if (found.isUnidentified) selectedReleaseType.value = FirmwareReleaseType.LOCAL
                currentFirmwareVersion.value = ourNode.firmwareVersion
                // Best-effort, once per check — not per release-flow emission below. A failed fetch, or one
                // carrying no images at all, leaves the cache/seed untouched, so this never regresses the
                // maintenance gate.
                // Never awaited: with a poor connection (common on desktop) it can take minutes, and the screen
                // would sit on "Checking" even though a local file needs no server. The cached/bundled snapshot
                // below is what the maintenance gate uses; a fresh fetch applies on the next check.
                viewModelScope.launch { maintenanceUf2Repository.reconcile() }
                val maintenanceUf2Manifest = maintenanceUf2Repository.getSnapshot()
                // Metadata is persisted after the handshake, so the first read can still be the previous session's.
                val bootloaderVersionFlow =
                    nodeRepository.ourNodeInfo.map { it?.metadata?.bootloader_version ?: 0 }.distinctUntilChanged()

                val selectedType = selectedReleaseType.value
                val releaseFlow =
                    if (selectedType == FirmwareReleaseType.LOCAL) {
                        flowOf(null)
                    } else {
                        // The default is the newest of the saved release and the list just fetched from the network.
                        combine(firmwareReleaseRepository.getReleaseFlow(selectedType), channelReleases) { saved, all ->
                            newestRelease(saved, all.firstOrNull { it.releaseType == selectedType })
                        }
                            .distinctUntilChanged()
                    }
                // A BLE bootloader upgrade puts back the running release from whichever channel lists it. The nightly
                // flow is read only when selected: locked users never fetch from the nightly host.
                val offersBleBootloader = deviceHardware.isNrf52Arc && radioPrefs.isBle()
                fun otherChannel(type: FirmwareReleaseType): Flow<FirmwareRelease?> =
                    if (!offersBleBootloader || type == selectedType) {
                        flowOf(null)
                    } else {
                        firmwareReleaseRepository.getReleaseFlow(type).catch { emit(null) }
                    }
                // nRF52 firmware puts its DFU service behind MITM in every pairing mode, so a No PIN bond can't
                // trigger a BLE update. An unset or unknown mode doesn't block.
                val pairingNeedsPinFlow =
                    if (offersBleBootloader) {
                        radioConfigRepository.localConfigFlow
                            .map { it.bluetooth?.mode == Config.BluetoothConfig.PairingMode.NO_PIN }
                            .distinctUntilChanged()
                    } else {
                        flowOf(false)
                    }
                combine(
                    releaseFlow,
                    bootloaderVersionFlow,
                    otherChannel(FirmwareReleaseType.STABLE),
                    otherChannel(FirmwareReleaseType.ALPHA),
                    pairingNeedsPinFlow,
                ) { release, bootloaderVersion, stable, alpha, pairingNeedsPin ->
                    fun channel(type: FirmwareReleaseType, other: FirmwareRelease?) =
                        if (type == selectedType) release else other
                    val reinstall =
                        bleBootloaderReinstall(
                            running = ourNode.firmwareVersion,
                            stable = channel(FirmwareReleaseType.STABLE, stable),
                            alpha = channel(FirmwareReleaseType.ALPHA, alpha),
                            nightly = release.takeIf { selectedType == FirmwareReleaseType.NIGHTLY },
                        )
                    ReleaseInputs(release, bootloaderVersion, reinstall, pairingNeedsPin)
                }
                    .collectLatest { inputs ->
                        val (latest, bootloaderVersion, reinstall) = inputs
                        val release = pickedSavedRelease ?: latest
                        val pairingNeedsPin = inputs.blePairingNeedsPin
                        selectedRelease.value = release
                        val bootloader = bootloaderStatus(bootloaderVersion, maintenanceUf2Manifest)

                        val dismissed = bootloaderWarningDataSource.isDismissed(address)
                        Logger.i {
                            "Firmware update: bootloader notice, needed for this board=" +
                                "${deviceHardware.requiresBootloaderUpgradeForOta == true}, hidden by the user=" +
                                "$dismissed, bluetooth=${radioPrefs.isBle()}"
                        }
                        val firmwareUpdateMethod =
                            when {
                                radioPrefs.isSerial() -> {
                                    when {
                                        !deviceHardware.isEsp32Arc -> FirmwareUpdateMethod.Usb
                                        usbManager.supportsEsp32Usb -> FirmwareUpdateMethod.EspUsb
                                        else -> FirmwareUpdateMethod.Unknown
                                    }
                                }

                                // A saved BLE address restored onto hardware with no Bluetooth LE has no BLE path.
                                radioPrefs.isBle() -> {
                                    if (
                                        bluetoothRepository.isSupported &&
                                        bluetoothFirmwareUpdateSupported &&
                                        !deviceHardware.isRp2040Arc
                                    ) {
                                        FirmwareUpdateMethod.Ble
                                    } else {
                                        FirmwareUpdateMethod.Unknown
                                    }
                                }

                                radioPrefs.isTcp() -> {
                                    // WiFi OTA is ESP32-only; nRF52/RP2040 have no TCP update path.
                                    if (deviceHardware.isEsp32Arc || deviceHardware.isUnidentified) {
                                        FirmwareUpdateMethod.Wifi
                                    } else {
                                        FirmwareUpdateMethod.Unknown
                                    }
                                }

                                else -> FirmwareUpdateMethod.Unknown
                            }
                        state.value =
                            FirmwareUpdateState.Ready(
                                release = release,
                                deviceHardware = pickedModel ?: deviceHardware,
                                address = address,
                                showBootloaderWarning =
                                deviceHardware.requiresBootloaderUpgradeForOta == true &&
                                    !dismissed &&
                                    radioPrefs.isBle() &&
                                    bootloader?.isCurrent != true,
                                updateMethod = firmwareUpdateMethod,
                                currentFirmwareVersion = ourNode.firmwareVersion,
                                customFile = found.isUnidentified,
                                hardwareKindChoosable = found.isUnidentified,
                                maintenance =
                                usbMaintenanceGate(
                                    manifest = maintenanceUf2Manifest,
                                    hardware = deviceHardware,
                                    updateMethod = firmwareUpdateMethod,
                                    hasRelease = release != null,
                                    platformSupportsMaintenance = usbManager.supportsUf2Maintenance,
                                    bootloader = bootloader,
                                ),
                                bootloader = bootloader,
                                usbBootloaderOwnFile =
                                usbMaintenanceGate(
                                    manifest = maintenanceUf2Manifest,
                                    hardware = deviceHardware,
                                    updateMethod = firmwareUpdateMethod,
                                    hasRelease = true,
                                    platformSupportsMaintenance = usbManager.supportsUf2Maintenance,
                                    bootloader = bootloader,
                                )
                                    .showBootloaderUpgrade,
                                bleBootloaderUpgrade =
                                bleBootloaderUpgradeFor(
                                    manifest = maintenanceUf2Manifest,
                                    hardware = deviceHardware,
                                    updateMethod = firmwareUpdateMethod,
                                    reinstall = reinstall,
                                )
                                    .takeUnless { pairingNeedsPin },
                                blePairingNeedsPin = pairingNeedsPin,
                                bleBootloaderAdvice =
                                bleBootloaderAdviceFor(
                                    manifest = maintenanceUf2Manifest,
                                    hardware = deviceHardware,
                                    updateMethod = firmwareUpdateMethod,
                                    bootloader = bootloader,
                                ),
                            )
                    }
            }
                .onFailure { e ->
                    Logger.e(e) { "Error checking for updates" }
                    val unknownError = UiText.Resource(Res.string.firmware_update_unknown_error)
                    state.value =
                        FirmwareUpdateState.Error(unknownError, details = e.message?.let { UiText.DynamicString(it) })
                }
        }
    }

    /**
     * No device connected and nothing to recover: where a cable update is possible, offers the serial ports so that a
     * device can be flashed whatever it holds now (a blank or half-flashed board has no mesh link to connect to).
     */
    private suspend fun showPortChoice() {
        val cable = usbManager.supportsEsp32Usb
        if (!cable && !bluetoothRepository.isSupported) {
            state.value = FirmwareUpdateState.Error(UiText.Resource(Res.string.firmware_update_no_device))
            return
        }
        val ports =
            if (cable) safeCatching { usbManager.serialPortChoices() }.getOrDefault(emptyList()) else emptyList()
        Logger.i {
            "Firmware update: no device connected, ${ports.size} serial port(s) offered, cable=$cable, " +
                "bluetooth=${bluetoothRepository.isSupported}"
        }
        state.value = FirmwareUpdateState.ChoosePort(ports, cableSupported = cable)
    }

    /** True while a device is connected to the app, so the screen can offer to return to it from "other device". */
    var connectedDeviceAvailable: Boolean = false
        private set

    /** Whether another device can be picked here: by cable, or over Bluetooth (the only way on iPhone and iPad). */
    val otherDeviceAvailable: Boolean
        get() = usbManager.supportsEsp32Usb || bluetoothRepository.isSupported

    /**
     * The user wants to update a different device than the connected one (for example one not yet in the network), by
     * cable or over Bluetooth. The connected device stays as it is; only this screen moves to the choice of port.
     */
    fun openOtherDeviceChoice() {
        Logger.i { "Firmware update: another device than the connected one chosen" }
        pickedSavedRelease = null
        resetNrfDriveTool()
        updateJob?.cancel()
        clearPendingLocalFirmwareFile()
        viewModelScope.launch { showPortChoice() }
    }

    /** Looks for serial ports again (a cable plugged in after the screen was opened). */
    fun refreshPorts() {
        val current = state.value as? FirmwareUpdateState.ChoosePort ?: return
        state.value = current.copy(refreshing = true)
        viewModelScope.launch { showPortChoice() }
    }

    /**
     * The user picked a device over Bluetooth, one waiting in its update mode or one that works as usual: an own file
     * or a chosen release goes to it, with no connection to the app. A working device is paired with this one first
     * where it is not yet.
     */
    fun selectStandaloneDfuDevice(device: DfuDeviceChoice) {
        resetNrfDriveTool()
        Logger.i { "Firmware update: device chosen over Bluetooth, inUpdateMode=${device.inUpdateMode}, no connection" }
        standaloneUpdate = true
        // A device waiting in its update mode over Bluetooth is an nRF one; a working one may be either.
        val hardware =
            DeviceHardware(displayName = device.name, architecture = if (device.inUpdateMode) "nrf52" else "")
        deviceHardware.value = hardware
        currentFirmwareVersion.value = null
        standaloneChoice.value = StandaloneChoice(loading = true)
        selectedReleaseType.value = FirmwareReleaseType.LOCAL
        viewModelScope.launch {
            if (!device.inUpdateMode && !bluetoothRepository.isBonded(device.address)) {
                Logger.i { "Firmware update: pairing with the chosen device" }
                safeCatching { bluetoothRepository.bond(addressOnlyBleDevice(device.address)) }
                    .onFailure { Logger.w(it) { "Firmware update: pairing failed, going on without it" } }
            }
            loadStandaloneModels()
        }
        state.value =
            FirmwareUpdateState.Ready(
                release = null,
                deviceHardware = hardware,
                address = (if (device.inUpdateMode) STANDALONE_DFU_PREFIX else STANDALONE_BLE_PREFIX) + device.address,
                showBootloaderWarning = false,
                updateMethod = FirmwareUpdateMethod.Ble,
                customFile = true,
                hardwareKindChoosable = true,
            )
    }

    /** The user picked [port]: from here on the update is a normal own-file one over the cable, with no connection. */
    fun selectStandalonePort(port: SerialPortChoice) {
        resetNrfDriveTool()
        Logger.i { "Firmware update: serial port chosen by hand, no device connected" }
        standaloneUpdate = true
        val hardware = DeviceHardware(displayName = port.label)
        deviceHardware.value = hardware
        currentFirmwareVersion.value = null
        standaloneChoice.value = StandaloneChoice(loading = true)
        selectedReleaseType.value = FirmwareReleaseType.LOCAL
        viewModelScope.launch { loadStandaloneModels() }
        state.value =
            FirmwareUpdateState.Ready(
                release = null,
                deviceHardware = hardware,
                address = STANDALONE_PORT_PREFIX + port.key,
                showBootloaderWarning = false,
                updateMethod = FirmwareUpdateMethod.EspUsb,
                customFile = true,
                hardwareKindChoosable = true,
            )
    }

    private fun editChoice(transform: (StandaloneChoice) -> StandaloneChoice) {
        standaloneChoice.value = transform(standaloneChoice.value ?: StandaloneChoice())
    }

    private fun updateStandaloneReady(transform: (FirmwareUpdateState.Ready) -> FirmwareUpdateState.Ready) {
        val ready = state.value as? FirmwareUpdateState.Ready ?: return
        state.value = transform(ready)
    }

    private suspend fun loadStandaloneModels() {
        val models = safeCatching {
            deviceHardwareRepository.listAll()
        }
            .getOrDefault(emptyList())
            .withReleaseTargets(ownReleases())
            .filter {
                val address = (state.value as? FirmwareUpdateState.Ready)?.address.orEmpty()
                if (standaloneDfuAddress(address) != null) {
                    // A device in its update mode is an nRF one; a working one may also be an ESP32 with an OTA
                    // partition.
                    it.isNrf52Arc || (it.isEsp32Arc && !standaloneInUpdateMode(address))
                } else {
                    it.isEsp32Arc || it.isNrf52Arc || it.isRp2040Arc
                }
            }
        Logger.i { "Firmware update: ${models.size} device models to choose from" }
        editChoice { it.copy(models = models, loading = false) }
    }

    private suspend fun ownReleases(): List<FirmwareRelease> =
        if (selectedReleaseType.value == FirmwareReleaseType.MTSW) {
            safeCatching { firmwareReleaseRepository.listReleases(FirmwareReleaseType.MTSW) }.getOrDefault(emptyList())
        } else {
            emptyList()
        }

    /** The board is not on the model list (home-made or other): its kind is asked for, then an own file is used. */
    fun selectStandaloneDiy() {
        if (!standaloneUpdate) return
        val ready = state.value as? FirmwareUpdateState.Ready ?: return
        Logger.i { "Firmware update: board not on the model list chosen, no connection" }
        resetNrfDriveTool()
        pickedSavedRelease = null
        // Waiting in its update mode over Bluetooth, it can only be an nRF one.
        val architecture = if (standaloneInUpdateMode(ready.address)) "nrf52" else ""
        val hardware = DeviceHardware(displayName = ready.deviceHardware.displayName, architecture = architecture)
        deviceHardware.value = hardware
        selectedReleaseType.value = FirmwareReleaseType.LOCAL
        editChoice { it.copy(diy = true, model = null, releases = emptyList(), release = null) }
        state.value = ready.copy(release = null, deviceHardware = hardware, customFile = true)
    }

    /** The user picked the model of the device on the cable; its channel and version list follow. */
    fun selectStandaloneModel(model: DeviceHardware) {
        if (!standaloneUpdate) {
            val ready = state.value as? FirmwareUpdateState.Ready ?: return
            resetNrfDriveTool()
            Logger.i { "Firmware update: model chosen by hand (${model.platformioTarget})" }
            pickedModel = model
            deviceHardware.value = model
            state.value = ready.copy(deviceHardware = model, customFile = false)
            return
        }
        resetNrfDriveTool()
        pickedSavedRelease = null
        Logger.i { "Firmware update: model chosen for a device with no connection (${model.platformioTarget})" }
        deviceHardware.value = model
        editChoice { it.copy(model = model, diy = false) }
        updateStandaloneReady {
            it.copy(
                deviceHardware = model,
                updateMethod =
                when {
                    standaloneDfuAddress(it.address) != null -> FirmwareUpdateMethod.Ble
                    model.isEsp32Arc -> FirmwareUpdateMethod.EspUsb
                    else -> FirmwareUpdateMethod.Usb
                },
                customFile = false,
            )
        }
        viewModelScope.launch { loadStandaloneReleases() }
    }

    /** The versions of the chosen channel, as the web flasher lists them, for the chosen model. */
    private suspend fun loadStandaloneReleases() {
        val type = selectedReleaseType.value
        val model = standaloneChoice.value?.model
        if (type == FirmwareReleaseType.LOCAL || model == null) {
            editChoice { it.copy(releases = emptyList(), release = null, loading = false) }
            updateStandaloneReady { it.copy(release = null) }
            return
        }
        editChoice { it.copy(loading = true) }
        val all = safeCatching { firmwareReleaseRepository.listReleases(type) }.getOrDefault(emptyList())
        val releases = all
        Logger.i { "Firmware update: ${releases.size} $type versions to choose from" }
        val first = releases.firstOrNull()
        editChoice { it.copy(releases = releases, release = first, loading = false) }
        updateStandaloneReady { it.copy(release = first) }
    }

    fun selectStandaloneRelease(release: FirmwareRelease) {
        if (!standaloneUpdate) {
            val ready = state.value as? FirmwareUpdateState.Ready ?: return
            resetNrfDriveTool()
            Logger.i { "Firmware update: version ${release.id} chosen by hand" }
            pickedSavedRelease = release
            selectedReleaseType.value = release.releaseType
            selectedRelease.value = release
            state.value = ready.copy(release = release, customFile = false)
            return
        }
        Logger.i { "Firmware update: version ${release.id} chosen for a device with no connection" }
        editChoice { it.copy(release = release) }
        updateStandaloneReady { it.copy(release = release) }
    }

    /**
     * Disconnected entry point: if a firmware update was interrupted and left a device stranded in bootloader mode,
     * rebuild a recovery-flavored [FirmwareUpdateState.Ready] from the saved record so the user can re-flash it without
     * first reconnecting (the bootloader exposes no mesh service to connect to). No record ⇒ the usual "no device".
     */
    private suspend fun enterRecoveryModeOrError() {
        // Recovery re-flashes over BLE only; without Bluetooth LE the record is kept but not offered.
        val recovery = firmwareRecoveryDataSource.pending.first()?.takeIf { bluetoothRepository.isSupported }
        if (recovery == null) {
            clearDeviceMetadata()
            showPortChoice()
            return
        }
        pendingRecovery = recovery
        // A model the catalogue lacks (self-built firmware on an unlisted board) is not a dead end: the placeholder
        // still lets the user re-flash the stranded device with their own file.
        val hardware =
            safeCatching {
                deviceHardwareRepository.getDeviceHardwareByModel(recovery.hwModel, recovery.pioEnv).getOrNull()
            }
                .getOrNull()
                ?: DeviceHardware(
                    displayName = recovery.deviceName,
                    hwModel = recovery.hwModel,
                    platformioTarget = recovery.pioEnv,
                )

        deviceHardware.value = hardware
        currentFirmwareVersion.value = null
        val type = runCatching {
            FirmwareReleaseType.valueOf(recovery.releaseType)
        }
            .getOrDefault(FirmwareReleaseType.STABLE)
        if (type == FirmwareReleaseType.NIGHTLY) {
            hiddenFeaturesUnlock.unlock()
        }
        selectedReleaseType.value = type

        firmwareReleaseRepository.getReleaseFlow(type).collectLatest { release ->
            selectedRelease.value = release
            state.value =
                FirmwareUpdateState.Ready(
                    release = release,
                    deviceHardware = hardware,
                    address = recovery.fullAddress.drop(1),
                    showBootloaderWarning = false,
                    updateMethod = FirmwareUpdateMethod.Ble,
                    currentFirmwareVersion = null,
                    isRecovery = true,
                )
        }
    }

    /**
     * Emitted from every path that begins a flash, so the RUM action counts local-file sideloads alongside release
     * updates. The method label is mapped explicitly because [FirmwareUpdateMethod] is obfuscated in release builds.
     */
    private fun trackUpdateStart(state: FirmwareUpdateState.Ready, releaseId: String, wipeDevice: Boolean = false) {
        val updateMethod =
            when (state.updateMethod) {
                FirmwareUpdateMethod.Usb -> "usb"
                FirmwareUpdateMethod.EspUsb -> "esp-usb"
                FirmwareUpdateMethod.Ble -> "ble"
                FirmwareUpdateMethod.Wifi -> "wifi"
                FirmwareUpdateMethod.Unknown -> "unknown"
            }
        analytics.trackAction(
            "firmware_update_start",
            mapOf(
                "update_method" to updateMethod,
                "is_recovery" to state.isRecovery,
                "release_version" to releaseId,
                "wipe_device" to wipeDevice,
            ),
        )
    }

    fun startUpdate(wipeDevice: Boolean = false) {
        val currentState = (state.value as? FirmwareUpdateState.Ready)?.takeUnless { it.blePairingNeedsPin } ?: return
        val release = currentState.release ?: return
        // Every update starts from a clean slate: an opt-in from an earlier, failed attempt must not carry over.
        resetPostUpdateFactoryResetForNewAttempt()
        bootloaderFault.value = null
        trackUpdateStart(currentState, release.id, wipeDevice)
        val method =
            when {
                currentState.isRecovery -> FlashMethod.NrfDfu

                wipeDevice && currentState.updateMethod is FirmwareUpdateMethod.Usb ->
                    currentState.deviceHardware.factoryEraseMethod()

                else -> currentState.flashMethod()
            }
        beginFlashAttempt(currentState, method, release.id, cleanInstall = wipeDevice)
        when {
            currentState.isRecovery -> startRecoveryUpdate(currentState, release)

            // Over USB a wipe is a physical flash erase: route into the maintenance sequence, which
            // erases via the UF2 image and then installs this release as its terminal pass.
            wipeDevice && currentState.updateMethod is FirmwareUpdateMethod.Usb ->
                startUsbMaintenance(UsbMaintenanceRequest.FactoryErase)

            // BLE/WiFi cannot touch flash directly; the equivalent is a factory reset issued once the
            // updated firmware is back up and verified.
            wipeDevice -> {
                pendingFactoryResetAfterUpdate = true
                startNormalUpdate(currentState, release)
            }

            else -> startNormalUpdate(currentState, release)
        }
    }

    val bootloaderPicker: StateFlow<BootloaderPickerState>
        field: MutableStateFlow<BootloaderPickerState> = MutableStateFlow(BootloaderPickerState())

    private var bootloaderPick: BootloaderPick = BootloaderPick.Latest
    private var bootloaderReleases: List<BootloaderRelease> = emptyList()

    private val savedStore = SavedBootloaderStore(fileHandler)

    val savedBootloaders: StateFlow<SavedBootloadersState>
        field: MutableStateFlow<SavedBootloadersState> = MutableStateFlow(SavedBootloadersState())

    /** A bootloader picked by hand for a board without a known model; used by the next own-file upgrade only. */
    private var manualBootloader: ModelBootloader? = null

    fun loadSavedBootloaders() {
        // Not awaited: with a poor connection it can take minutes, and the kept manifest is enough meanwhile.
        viewModelScope.launch {
            safeCatching { maintenanceUf2Repository.reconcile() }
                .onFailure { Logger.w(it) { "Saved bootloaders: could not refresh the manifest" } }
        }
        changeSavedBootloaders {}
    }

    /** Reads which releases have a package for [target]. */
    fun loadModelVersions(target: String) {
        savedBootloaders.value = savedBootloaders.value.copy(versionsFor = target, versions = emptyList())
        viewModelScope.launch {
            val manifest = maintenanceUf2Repository.getSnapshot()
            bootloaderReleases = fetchBootloaderReleases(fileHandler)
            val tags = bootloaderDfuZipFor(manifest, target, null)?.let { bootloaderReleases.tagsFor(it) }.orEmpty()
            val versions = (listOf(manifest.otafixReleaseTag) + tags).distinct()
            if (savedBootloaders.value.versionsFor == target) {
                savedBootloaders.value = savedBootloaders.value.copy(versions = versions)
            }
        }
    }

    /** Downloads release [tag] for [target], into a free place or instead of [replacing]. */
    fun saveBootloader(target: String, tag: String, replacing: String?) = changeSavedBootloaders { manifest ->
        val name = savedBootloaders.value.models.firstOrNull { it.first == target }?.second ?: target
        savedStore.save(manifest, target, name, fetchBootloaderReleases(fileHandler), tag, replacing)
    }

    fun removeSavedBootloader(target: String) = changeSavedBootloaders { savedStore.remove(target) }

    /** Downloads the newer version for [target], or for every saved model that has an older one when it is `null`. */
    fun updateSavedBootloaders(target: String?) = changeSavedBootloaders { manifest ->
        val outdated = savedBootloaders.value.outdated.filter { target == null || it.target == target }
        Logger.i { "Saved bootloaders: updating ${outdated.size} model(s)" }
        val releases = fetchBootloaderReleases(fileHandler)
        outdated.forEach {
            savedStore.save(manifest, it.target, it.name, releases, manifest.otafixReleaseTag)
        }
    }

    private val savedFirmwareStore = SavedFirmwareStore(fileHandler, firmwareRetriever)

    val savedFirmware: StateFlow<SavedFirmwareState>
        field: MutableStateFlow<SavedFirmwareState> = MutableStateFlow(SavedFirmwareState())

    fun loadSavedFirmware() = changeSavedFirmware {}

    fun saveFirmware(model: DeviceHardware, release: FirmwareRelease) = changeSavedFirmware {
        savedFirmwareStore.save(model, release)
    }

    fun removeSavedFirmware(item: SavedFirmware) = changeSavedFirmware { savedFirmwareStore.remove(item) }

    /** Reads the official releases to choose from. */
    fun loadFirmwareToSave() {
        viewModelScope.launch {
            val releases =
                listOf(
                    FirmwareReleaseType.STABLE,
                    FirmwareReleaseType.ALPHA,
                    FirmwareReleaseType.MTSW,
                )
                    .flatMap { type ->
                        safeCatching { firmwareReleaseRepository.listReleases(type) }.getOrDefault(emptyList())
                    }
            Logger.i { "Saved firmware: ${releases.size} release(s) to choose from" }
            savedFirmware.value = savedFirmware.value.copy(releases = releases)
        }
    }

    /** Takes a saved release for the device on the screen. */
    fun useSavedFirmware(item: SavedFirmware) {
        val ready = state.value as? FirmwareUpdateState.Ready ?: return
        if (ready.deviceHardware.platformioTarget != item.target) return
        resetNrfDriveTool()
        val release = item.toRelease()
        Logger.i { "Saved firmware: ${item.version} chosen on the update screen" }
        pickedSavedRelease = release
        selectedReleaseType.value = item.releaseType
        selectedRelease.value = release
        if (standaloneUpdate) editChoice { it.copy(release = release) }
        state.value = ready.copy(release = release, customFile = false)
    }

    private fun changeSavedFirmware(change: suspend () -> Unit) {
        if (savedFirmware.value.busy) return
        savedFirmware.value = savedFirmware.value.copy(busy = true)
        viewModelScope.launch {
            safeCatching { change() }.onFailure { Logger.w(it) { "Saved firmware: change failed" } }
            val models = safeCatching {
                deviceHardwareRepository.listAll()
            }
                .getOrDefault(emptyList())
                .filter { it.isEsp32Arc || it.isNrf52Arc || it.isRp2040Arc }
            savedFirmware.value =
                savedFirmware.value.copy(saved = savedFirmwareStore.load(), models = models, busy = false)
        }
    }

    /** The cable tools need a platform that can reach the update drive. */
    val supportsNrfDriveTools: Boolean
        get() = usbManager.supportsUf2Maintenance

    fun resetNrfDriveTool() {
        if (nrfDriveToolState.value == NrfDriveToolState.Working) return
        endNrfTool()
        nrfDriveToolState.value = NrfDriveToolState.Idle
    }

    private fun endNrfTool() {
        radioOperationLock.release(nrfToolLease)
        nrfToolLease = null
        cleanupPendingLocalFirmwareArtifact(nrfToolFirmware)
        nrfToolFirmware = null
        nrfToolKey = null
    }

    private fun nrfToolKeyOf(ready: FirmwareUpdateState.Ready) =
        "${ready.address}|${ready.deviceHardware.platformioTarget}|${ready.release?.id}|${selectedReleaseType.value}"

    /**
     * Gets the firmware before anything is erased: the release chosen on the screen, or [ownFile] when the user brings
     * their own.
     */
    @Suppress("LongMethod", "ReturnCount", "CyclomaticComplexMethod")
    fun prepareNrfToolFirmware(ownFile: CommonUri? = null) {
        val ready = state.value as? FirmwareUpdateState.Ready ?: return
        if (nrfDriveToolState.value == NrfDriveToolState.Working) return
        resetNrfDriveTool()
        val overBluetooth = ready.updateMethod is FirmwareUpdateMethod.Ble
        if (overBluetooth && ownFile == null) {
            startBleErase(withFirmware = true)
            return
        }
        nrfDriveToolState.value = NrfDriveToolState.Working
        viewModelScope.launch {
            val artifact = safeCatching {
                if (ownFile == null) {
                    ready.release?.let { firmwareRetriever.retrieveUsbFirmware(it, ready.deviceHardware) {} }
                } else {
                    fileHandler.getDisplayName(ownFile)?.let { name ->
                        val checked = if (overBluetooth) ready else ready.copy(updateMethod = FirmwareUpdateMethod.Usb)
                        val resolved = resolveLocalFirmwareFile(ownFile, name, checked)
                        (resolved as? LocalFirmwareResolution.Resolved)?.let {
                            it.temporaryArtifact ?: FirmwareArtifact(it.uri, it.fileName)
                        }
                    }
                }
            }
                .onFailure { Logger.e(it) { "nRF drive tool: firmware not prepared" } }
                .getOrNull()
            Logger.i { "nRF drive tool: firmware ready=${artifact != null}, ownFile=${ownFile != null}" }
            if (overBluetooth && artifact != null) {
                startBleErase(withFirmware = true, ownFile = artifact)
                return@launch
            }
            nrfToolFirmware = artifact
            nrfToolKey = nrfToolKeyOf(ready)
            if (artifact == null) {
                nrfDriveToolState.value = NrfDriveToolState.Failed
            } else {
                enterNrfUpdateMode()
                nrfDriveToolState.value =
                    if (nrfToolErase) NrfDriveToolState.PickEraseDrive else NrfDriveToolState.PickBootloaderDrive
            }
        }
    }

    /** Erase alone or bootloader: gets the device ready, then waits for its drive to be picked. */
    fun startNrfDriveTool(erase: Boolean) {
        if (nrfDriveToolState.value == NrfDriveToolState.Working) return
        resetNrfDriveTool()
        nrfDriveToolState.value = NrfDriveToolState.Working
        viewModelScope.launch {
            enterNrfUpdateMode()
            nrfDriveToolState.value =
                if (erase) NrfDriveToolState.PickEraseDrive else NrfDriveToolState.PickBootloaderDrive
        }
    }

    /** A device picked by its serial port gets the same restart request straight over that port. */
    private suspend fun restartPickedNrfByCable() {
        val ready = state.value as? FirmwareUpdateState.Ready ?: return
        restartByCableIfPicked(ready.address, ready.deviceHardware)
    }

    private suspend fun restartByCableIfPicked(address: String, hardware: DeviceHardware) {
        val key = standalonePortKey(address) ?: return
        if (hardware.isNrf52Arc) usbManager.restartIntoUpdateMode(key)
    }

    /**
     * The connected node is asked to restart into its update mode, as an ordinary cable update does. If the request
     * does not get through, the user presses RESET twice.
     */
    private suspend fun enterNrfUpdateMode() {
        val nodeNum = nodeRepository.myNodeInfo.value?.myNodeNum
        if (standaloneUpdate || nodeNum == null) {
            restartPickedNrfByCable()
            return
        }
        safeCatching { deviceBackup.beforeUpdate(mayRestore = false) }
            .onFailure { Logger.w(it) { "nRF drive tool: backup before the restart failed" } }
        nrfToolLease = radioOperationLock.acquire(RadioOperation.FirmwareMaintenance)
        Logger.i { "nRF drive tool: asking the connected node to restart into update mode" }
        safeCatching { radioController.rebootToDfu(nodeNum) }
            .onFailure { Logger.w(it) { "nRF drive tool: restart request failed" } }
        delay(NRF_REBOOT_DELAY)
    }

    /**
     * Writes a bootloader or the erase image to an nRF52 update drive picked by the user, who has put the device in
     * update mode. The drive names the board, so no app connection is needed.
     */
    fun runNrfDriveTool(erase: Boolean, treeUri: CommonUri) {
        if (nrfDriveToolState.value == NrfDriveToolState.Working || maintenanceWriteJob?.isActive == true) return
        val ready = state.value as? FirmwareUpdateState.Ready
        if (nrfToolFirmware != null && ready?.let(::nrfToolKeyOf) != nrfToolKey) {
            Logger.w { "nRF drive tool: the choice on the screen changed, nothing written" }
            resetNrfDriveTool()
            return
        }
        manualBootloader = null
        bootloaderPick = BootloaderPick.Latest
        val request = if (erase) UsbMaintenanceRequest.FactoryErase else UsbMaintenanceRequest.BootloaderUpgrade
        val step = if (erase) UsbFileSaveStep.FactoryErase else UsbFileSaveStep.BootloaderUpgrade
        writeNrfDrive(UsbFileSavePass.FromVolume(step = step, request = request), treeUri) { written ->
            when {
                !written -> NrfDriveToolState.Failed
                nrfToolFirmware != null -> NrfDriveToolState.PickFirmwareDrive
                else -> NrfDriveToolState.Done
            }
        }
    }

    /** The second step after an erase: the firmware prepared earlier goes to the drive. */
    @Suppress("ReturnCount")
    fun writeNrfToolFirmware(treeUri: CommonUri) {
        val artifact = nrfToolFirmware ?: return
        val fileName = artifact.fileName ?: return
        if (nrfDriveToolState.value == NrfDriveToolState.Working) return
        writeNrfDrive(UsbFileSavePass.Prepared(UsbFileSaveStep.Firmware, artifact, fileName), treeUri) { written ->
            // A failed write keeps the firmware, so the drive can be picked again.
            if (written) NrfDriveToolState.Done else NrfDriveToolState.PickFirmwareDrive
        }
    }

    private fun writeNrfDrive(pass: UsbFileSavePass, treeUri: CommonUri, next: (Boolean) -> NrfDriveToolState) {
        nrfDriveToolState.value = NrfDriveToolState.Working
        viewModelScope.launch {
            Logger.i { "nRF drive tool: writing ${pass.step}" }
            // Held until the last step, so the radio transport does not grab the erase image's port.
            if (nrfToolLease == null) {
                nrfToolLease = radioOperationLock.acquire(RadioOperation.FirmwareMaintenance)
            }
            val result = safeCatching {
                usbPassWriter(usbManager.serialPortKeys()).write(
                    pass,
                    treeUri,
                    DeviceHardware(architecture = "nrf52"),
                ) {}
            }
                .onFailure { Logger.e(it) { "nRF drive tool: failed" } }
                .getOrNull()
            Logger.i { "nRF drive tool: ${pass.step} result=$result" }
            val after = next(result == UsbPassResult.Written)
            if (after != NrfDriveToolState.PickFirmwareDrive) endNrfTool()
            nrfDriveToolState.value = after
        }
    }

    /** Takes release [tag] of [target]'s bootloader for the upgrade whose firmware file is picked next. */
    fun chooseManualBootloader(target: String, tag: String) {
        chooseBootloaderVersion(null)
        viewModelScope.launch {
            val manifest = maintenanceUf2Repository.getSnapshot()
            val chosen = bootloaderForModel(manifest, bootloaderReleases, target, tag)
            manualBootloader = chosen?.let { it.copy(zip = it.zip.copy(chosen = true, forced = true)) }
            Logger.i {
                "Bootloader by hand: $target $tag, found=${chosen != null}, drive image=${chosen?.uf2 != null}"
            }
        }
    }

    private fun changeSavedBootloaders(change: suspend (MaintenanceUf2Manifest) -> Unit) {
        if (savedBootloaders.value.busy) return
        savedBootloaders.value = savedBootloaders.value.copy(busy = true)
        viewModelScope.launch {
            val manifest = maintenanceUf2Repository.getSnapshot()
            safeCatching { change(manifest) }.onFailure { Logger.w(it) { "Saved bootloaders: change failed" } }
            val catalogue = safeCatching { deviceHardwareRepository.listAll() }.getOrDefault(emptyList())
            val before = savedBootloaders.value
            savedBootloaders.value =
                SavedBootloadersState(
                    versionsFor = before.versionsFor,
                    versions = before.versions,
                    saved = savedStore.load(),
                    models = savedStore.models(manifest, catalogue),
                    latest = manifest.otafixReleaseTag,
                )
        }
    }

    /** A board without a known model takes a hand-picked bootloader as the nRF52 the user says it is. */
    private fun FirmwareUpdateState.Ready.forManualBootloader(): FirmwareUpdateState.Ready =
        if (manualBootloader != null && deviceHardware.isUnidentified) {
            copy(deviceHardware = deviceHardware.copy(architecture = "nrf52"), customFile = true)
        } else {
            this
        }

    /** Reads the list of bootloader releases for the choice dialog. A failure only goes to the log. */
    fun loadBootloaderVersions() {
        if (bootloaderPicker.value.loading) return
        val offer = (state.value as? FirmwareUpdateState.Ready)?.bleBootloaderUpgrade
        bootloaderPicker.value = bootloaderPicker.value.copy(loading = true)
        viewModelScope.launch {
            bootloaderReleases = fetchBootloaderReleases(fileHandler)
            val tags = offer?.let { bootloaderReleases.tagsFor(it.asset) } ?: bootloaderReleases.map { it.tag }
            Logger.i { "Bootloader choice: ${tags.size} version(s) listed, over BLE=${offer != null}" }
            bootloaderPicker.value = bootloaderPicker.value.copy(versions = tags, loading = false)
        }
    }

    /** Chooses release [tag], or the latest bootloader when it is `null`. */
    fun chooseBootloaderVersion(tag: String?) {
        manualBootloader = null
        Logger.i { "Bootloader choice: version=${tag ?: "latest"}" }
        bootloaderPick = tag?.let { BootloaderPick.Version(it) } ?: BootloaderPick.Latest
        bootloaderPicker.value = bootloaderPicker.value.copy(version = tag, ownFileName = null)
    }

    /** Takes the user's own bootloader file: a .zip package over Bluetooth, a .uf2 image over USB. */
    fun chooseOwnBootloaderFile(uri: CommonUri) {
        val method = (state.value as? FirmwareUpdateState.Ready)?.updateMethod ?: return
        val extension = if (method is FirmwareUpdateMethod.Usb) ".uf2" else ".zip"
        viewModelScope.launch {
            val name = safeCatching { fileHandler.getDisplayName(uri) }.getOrNull()
            if (name == null || !name.endsWith(extension, ignoreCase = true)) {
                Logger.w { "Bootloader choice: own file refused, a $extension file is needed" }
                return@launch
            }
            Logger.i { "Bootloader choice: own $extension file" }
            bootloaderPick = BootloaderPick.OwnFile(uri, name)
            bootloaderPicker.value = bootloaderPicker.value.copy(version = null, ownFileName = name)
        }
    }

    /** The package for the current choice, or `null` after reporting that there is none. */
    private fun chosenDfuZip(base: BootloaderDfuZip): BootloaderDfuZip? {
        val asset = bootloaderReleases.dfuZipFor(base, bootloaderPick)
        if (asset == null) {
            Logger.e { "Bootloader choice: the chosen version has no package for this board" }
            state.value = FirmwareUpdateState.Error(UiText.Resource(Res.string.firmware_update_failed))
        }
        return asset
    }

    /**
     * Erases an nRF52 over Bluetooth, then installs the release on the screen or [ownFile]; without [withFirmware] the
     * device is left waiting in its update mode.
     */
    @Suppress("LongMethod")
    fun startBleErase(withFirmware: Boolean, ownFile: FirmwareArtifact? = null) {
        val currentState = (state.value as? FirmwareUpdateState.Ready)?.takeUnless { it.blePairingNeedsPin }
        val localRelease = FirmwareRelease(id = LOCAL_RELEASE_ID, zipUrl = "", releaseNotes = "")
        val release =
            if (ownFile != null || !withFirmware) currentState?.release ?: localRelease else currentState?.release
        if (currentState == null || release == null) {
            Logger.w { "Erase over Bluetooth: no device or no release, nothing done" }
            cleanupPendingLocalFirmwareArtifact(ownFile)
            nrfDriveToolState.value = NrfDriveToolState.Failed
            return
        }
        Logger.i { "Erase over Bluetooth: starting, firmware=$withFirmware, ownFile=${ownFile != null}" }
        nrfDriveToolState.value = NrfDriveToolState.Idle
        pendingFactoryResetAfterUpdate = false
        bootloaderFault.value = null
        val channel = if (ownFile != null) FirmwareReleaseType.LOCAL else selectedReleaseType.value
        val releaseId = if (ownFile != null) LOCAL_RELEASE_ID else release.id
        trackUpdateStart(currentState, releaseId, wipeDevice = true)
        beginFlashAttempt(currentState, FlashMethod.NrfDfu, releaseId, channel, cleanInstall = true)
        ownFileUpdate = if (ownFile != null) currentState else null
        originalDeviceAddress = radioPrefs.devAddr.value
        expectedFirmwareVersion = null
        viewModelScope.launch {
            if (!checkBatteryLevel()) {
                cleanupPendingLocalFirmwareArtifact(ownFile)
                return@launch
            }
            if (!standaloneUpdate) deviceBackup.beforeUpdate(mayRestore = false)
            launchUpdateJob(
                mapError = currentState::withBootloaderAdvice,
                onSuccess = { finishBleErase(currentState, withFirmware, it) },
            ) { authorization ->
                tempFirmwareFile = ownFile
                if (!standaloneUpdate) runPersistedRecord = maybeRecordRecovery(currentState, channel)
                val artifact =
                    firmwareUpdateManager.eraseOverBle(
                        release = release,
                        hardware = currentState.deviceHardware,
                        address = currentState.address,
                        withFirmware = withFirmware,
                        updateState = { state.value = it },
                        firmwareUri = ownFile?.uri,
                        authorization = authorization,
                    )
                artifact?.takeIf { it.isTemporary } ?: ownFile
            }
        }
    }

    /** An erased device has a new pairing and no region, so there is no version to wait for. */
    private suspend fun finishBleErase(
        before: FirmwareUpdateState.Ready,
        withFirmware: Boolean,
        authorization: FirmwareUpdateAuthorization?,
    ) {
        Logger.i { "Erase over Bluetooth: done, firmware=$withFirmware" }
        tempFirmwareFile = cleanupTemporaryFiles(fileHandler, tempFirmwareFile)
        if (!withFirmware) {
            // The recovery record stays: the device has no firmware until one is installed.
            state.value = before
            nrfDriveToolState.value = NrfDriveToolState.ErasedOnly
            return
        }
        if (!standaloneUpdate) {
            if (runPersistedRecord) retireRecoveryRecord()
            // A radio the user chose meanwhile stays selected.
            if (!restoreSelectionAfterFlash(originalDeviceAddress, authorization)) {
                Logger.i { "Erase over Bluetooth: another radio is selected, it stays" }
            }
        }
        state.value = FirmwareUpdateState.Success(deviceWasWiped = true, verified = true)
    }

    /** Upgrades the bootloader over BLE with the Ready state's offer, then puts back the offer's release. */
    @Suppress("ReturnCount")
    fun startBleBootloaderUpgrade() {
        val currentState = state.value as? FirmwareUpdateState.Ready ?: return
        val offer = currentState.bleBootloaderUpgrade ?: return
        val release = offer.reinstall ?: return
        val bootloader = chosenDfuZip(offer.asset) ?: return
        resetPostUpdateFactoryResetForNewAttempt()
        bootloaderFault.value = null
        trackUpdateStart(currentState, release.id, wipeDevice = false)
        beginFlashAttempt(currentState, FlashMethod.NrfDfuBootloader, release.id, channel = release.releaseType)
        startNormalUpdate(currentState, release, recoveryChannel = release.releaseType) { authorization ->
            firmwareUpdateManager.upgradeBootloaderOverBle(
                release = release,
                hardware = currentState.deviceHardware,
                address = currentState.address,
                bootloader = bootloader,
                updateState = { state.value = it },
                authorization = authorization,
            )
        }
    }

    private fun startNormalUpdate(
        currentState: FirmwareUpdateState.Ready,
        release: FirmwareRelease,
        recoveryChannel: FirmwareReleaseType = selectedReleaseType.value,
        runUpdate: suspend (FirmwareUpdateAuthorization?) -> FirmwareArtifact? = { authorization ->
            restartByCableIfPicked(currentState.address, currentState.deviceHardware)
            firmwareUpdateManager.startUpdate(
                release = release,
                hardware = currentState.deviceHardware,
                address = currentState.address,
                updateState = { state.value = it },
                authorization = authorization,
            )
        },
    ) {
        ownFileUpdate = null
        originalDeviceAddress = radioPrefs.devAddr.value
        expectedFirmwareVersion = release.reportedVersion()
        viewModelScope.launch {
            if (!checkBatteryLevel()) return@launch
            if (!standaloneUpdate) deviceBackup.beforeUpdate(mayRestore = !pendingFactoryResetAfterUpdate)
            launchUpdateJob(mapError = currentState::withBootloaderAdvice) { authorization ->
                // Persist a recovery record before flashing so a stranded bootloader (interrupted upload, app closed,
                // missed reconnect) can be re-flashed later while disconnected.
                runPersistedRecord = maybeRecordRecovery(currentState, recoveryChannel)
                runUpdate(authorization)
            }
        }
    }

    /**
     * Runs [runUpdate] as the update job, then carries on from the state the handler ended in: verify a flashed device,
     * wait at a USB save, or show the error.
     *
     * @param mapError Rewrites a handler's error, for flows whose guidance differs (recovery).
     * @param strandedBefore True when the device was already in its bootloader before this run, so an error that wrote
     *   nothing still leaves it stranded and its recovery record must stay.
     */
    @Suppress("SuspendFunSwallowedCancellation") // cancellation resets the UI state, then is rethrown
    private fun launchUpdateJob(
        mapError: (FirmwareUpdateState.Error) -> FirmwareUpdateState.Error = { it },
        strandedBefore: Boolean = false,
        // Takes the place of the usual verification of a flashed device.
        onSuccess: (suspend (FirmwareUpdateAuthorization?) -> Unit)? = null,
        runUpdate: suspend (FirmwareUpdateAuthorization?) -> FirmwareArtifact?,
    ) {
        updateJob?.cancel()
        runStrandedBefore = strandedBefore
        runPersistedRecord = false
        errorOnceVerified = null
        updateJob = viewModelScope.launch {
            var authorization: FirmwareUpdateAuthorization? = null
            val failed = FirmwareUpdateState.Error(UiText.Resource(Res.string.firmware_update_failed))
            // Watches whether any firmware went across, for the USB hint after a failure.
            transferStarted = false
            val transferWatch = launch {
                state.first { it is FirmwareUpdateState.Updating }
                transferStarted = true
            }
            val endFailed: suspend (FirmwareUpdateState.Error) -> Unit = {
                endFailedUpdate(mapError(it), strandedBefore, authorization)
            }
            try {
                authorization =
                    originalDeviceAddress
                        ?.takeUnless { standaloneUpdate || isSerialInterfaceAddress(it) }
                        ?.let {
                            radioController.beginFirmwareUpdate(it)
                        }
                tempFirmwareFile = runUpdate(authorization)
                when (val finalState = state.value) {
                    is FirmwareUpdateState.Success ->
                        if (onSuccess != null) {
                            onSuccess(authorization)
                        } else {
                            verifyUpdateResult(originalDeviceAddress, finalState.wasLowSpeedTransfer, authorization)
                        }

                    // The USB path pauses for the user to pick a save location; saveDfuFile() resumes it.
                    is FirmwareUpdateState.AwaitingFileSave -> Unit

                    is FirmwareUpdateState.Error ->
                        if (finalState.firmwareReinstalled) {
                            verifyThenShow(finalState, authorization)
                        } else {
                            endFailed(finalState)
                        }

                    else -> {
                        Logger.w { "Firmware update returned without terminal state: $finalState" }
                        endFailed(failed)
                    }
                }
            } catch (e: CancellationException) {
                Logger.w(e) { "Firmware update cancelled" }
                // A run that a newer one replaced must not touch the shared state or the newer run's record.
                val self = coroutineContext[Job]
                if (updateJob === self) {
                    if (!strandedBefore && runPersistedRecord && state.value is FirmwareUpdateState.Downloading) {
                        withContext(NonCancellable) { retireRecoveryRecord() }
                    }
                    // Retiring the record suspends, so ownership is checked again before the shared-state writes.
                    if (updateJob === self) {
                        state.value = FirmwareUpdateState.Idle
                        checkForUpdates()
                    }
                }
                throw e
            } catch (e: Exception) {
                Logger.e(e) { "Firmware update failed" }
                endFailed(failed)
            } finally {
                transferWatch.cancel()
            }
        }
    }

    /**
     * Shows [error] and drops the update's files. A device that was never written to, and was running its application
     * before ([strandedBefore] false), boots it as before, so its recovery record is retired and the radio is bound to
     * it again.
     */
    private suspend fun endFailedUpdate(
        error: FirmwareUpdateState.Error,
        strandedBefore: Boolean,
        authorization: FirmwareUpdateAuthorization?,
    ) {
        val own = ownFileUpdate
        val offerUsb =
            !transferStarted &&
                (own != null || selectedRelease.value != null) &&
                (own?.deviceHardware ?: deviceHardware.value)?.isNrf52Arc == true &&
                originalDeviceAddress?.startsWith(BLE_ADDRESS_PREFIX) == true
        if (offerUsb) Logger.i { "Firmware update: BLE start failed, suggesting USB" }
        val errorWithResetOutcome =
            error.copy(
                usbHint = offerUsb,
                usbNeedsOwnFile = offerUsb && own != null,
                factoryResetNotApplied = consumePostUpdateFactoryResetOnFailure(),
            )
        state.value = errorWithResetOutcome
        tempFirmwareFile = cleanupTemporaryFiles(fileHandler, tempFirmwareFile)
        if (!errorWithResetOutcome.nothingWritten || strandedBefore) return
        // Only a record this run wrote is its own to retire; another device's record stays.
        if (runPersistedRecord) retireRecoveryRecord()
        originalDeviceAddress
            ?.takeUnless { standaloneUpdate }
            ?.let { target ->
                if (!radioController.restoreAfterFirmwareUpdate(target, authorization, refreshGattCache = false)) {
                    Logger.w { "Post-update cleanup left a newer radio selection in place" }
                }
            }
    }

    /**
     * The firmware was put back and only the bootloader check failed: verify the device like a completed update, which
     * retires the recovery record and binds the radio again, then show [error]. A device that does not come back stays
     * at [FirmwareUpdateState.VerificationFailed] with its record.
     */
    private suspend fun verifyThenShow(error: FirmwareUpdateState.Error, authorization: FirmwareUpdateAuthorization?) {
        tempFirmwareFile = cleanupTemporaryFiles(fileHandler, tempFirmwareFile)
        currentCoroutineContext().ensureActive()
        errorOnceVerified = error
        verifyUpdateResult(originalDeviceAddress, authorization = authorization)
    }

    private suspend fun retireRecoveryRecord() {
        pendingRecovery = null
        firmwareRecoveryDataSource.clear()
    }

    /**
     * "Retry" after a failed update. An ESP32 has usually booted its normal firmware again by then, but the update
     * released the link, so reconnect to it first.
     */
    fun retryAfterError() {
        val address = originalDeviceAddress
        val reconnect =
            deviceHardware.value?.isEsp32Arc == true && address != null && address != radioPrefs.devAddr.value
        if (!reconnect) {
            checkForUpdates()
            return
        }
        updateJob?.cancel()
        updateJob = viewModelScope.launch {
            state.value = FirmwareUpdateState.Checking
            Logger.i { "Firmware update: retry, reconnecting to the radio first" }
            radioController.setDeviceAddress(address)
            val back = withTimeoutOrNull(VERIFY_TIMEOUT) { radioPrefs.devAddr.first { it == address } }
            if (back == null) Logger.w { "Firmware update: retry, radio address was not restored in time" }
            checkForUpdates()
        }
    }

    /**
     * "Update over USB instead" after a Bluetooth update that never started: downloads the release's `.uf2` and shows
     * the save step. The user puts the radio into its update mode, since there is no link to ask it over.
     */
    @Suppress("ReturnCount") // preconditions
    fun updateOverUsbInstead() {
        val failed = state.value as? FirmwareUpdateState.Error ?: return
        val release = selectedRelease.value ?: return
        val hardware = deviceHardware.value ?: return
        updateJob?.cancel()
        updateJob = viewModelScope.launch {
            Logger.i { "Firmware update: switching to USB after a failed Bluetooth start" }
            val artifact = safeCatching {
                downloadWithProgress({ state.value = it }) { progress ->
                    firmwareRetriever.retrieveUsbFirmware(release, hardware, progress)
                }
            }
                .onFailure { Logger.w(it) { "Firmware update: USB image download failed" } }
                .getOrNull()
            if (artifact == null) {
                Logger.w { "Firmware update: no USB image for this release" }
                state.value = failed.copy(usbHint = false)
                return@launch
            }
            tempFirmwareFile = artifact
            state.value = FirmwareUpdateState.AwaitingFileSave(artifact, artifact.fileName ?: "firmware.uf2")
        }
    }

    /** The own-file form of [updateOverUsbInstead]: the user picks the `.uf2`, checked like any own file. */
    fun updateOverUsbFromFile(uri: CommonUri) {
        val failed = state.value as? FirmwareUpdateState.Error ?: return
        val own = ownFileUpdate ?: return
        updateJob?.cancel()
        updateJob = viewModelScope.launch {
            val fileName = safeCatching {
                fileHandler.getDisplayName(uri)
            }
                .onFailure { Logger.w(it) { "Firmware update: could not read the picked file name" } }
                .getOrNull()
                ?.takeIf { it.isNotBlank() }
            if (fileName == null) {
                state.value = failed.copy(error = UiText.Resource(Res.string.firmware_update_filename_unavailable))
                return@launch
            }
            // The same checks as any own file for a USB radio, including unpacking the `.uf2` from a bundle.
            val usb = own.copy(updateMethod = FirmwareUpdateMethod.Usb)
            when (val resolution = resolveLocalFirmwareFile(uri, fileName, usb)) {
                is LocalFirmwareResolution.Invalid -> {
                    Logger.w { "Firmware update: picked USB file refused (${resolution.reason})" }
                    // The button stays, so another file can be picked.
                    state.value =
                        failed.copy(error = localFirmwareValidationError(resolution.reason, resolution.fileName, usb))
                }

                is LocalFirmwareResolution.Resolved -> {
                    Logger.i { "Firmware update: continuing over USB with the user's own file" }
                    tempFirmwareFile = resolution.temporaryArtifact
                    val artifact = resolution.temporaryArtifact ?: FirmwareArtifact(resolution.uri, resolution.fileName)
                    state.value = FirmwareUpdateState.AwaitingFileSave(artifact, resolution.fileName)
                }
            }
        }
    }

    /** Waits again for a flashed device to come back after [FirmwareUpdateState.VerificationFailed]. */
    fun retryVerification() {
        if (state.value !is FirmwareUpdateState.VerificationFailed) return
        updateJob?.cancel()
        updateJob = viewModelScope.launch { verifyUpdateResult(originalDeviceAddress) }
    }

    /**
     * Persist a [PendingFirmwareRecovery] for the current BLE nRF-DFU update, so an interrupted flash that strands the
     * device in bootloader mode can be recovered later. Scoped to BLE + non-ESP32 + a re-fetchable release channel
     * (STABLE/ALPHA/NIGHTLY); ESP32 OTA and local-file flashes are intentionally not recoverable in this flow. A
     * NIGHTLY record keeps the nightly channel available on recovery (see [enterRecoveryModeOrError]).
     *
     * @return True when a record was persisted.
     */
    private suspend fun maybeRecordRecovery(
        state: FirmwareUpdateState.Ready,
        type: FirmwareReleaseType = selectedReleaseType.value,
    ): Boolean {
        val recoverable = state.updateMethod is FirmwareUpdateMethod.Ble && !state.deviceHardware.isEsp32Arc
        val fullAddress = radioPrefs.devAddr.value
        if (!recoverable || fullAddress == null) return false
        // An unlisted device may report no environment name; recovery then runs on the model number alone.
        val pioEnv = nodeRepository.myNodeInfo.value?.pioEnv.orEmpty()
        firmwareRecoveryDataSource.set(
            PendingFirmwareRecovery(
                fullAddress = fullAddress,
                hwModel = state.deviceHardware.hwModel,
                pioEnv = pioEnv,
                releaseType = type.name,
                deviceName = radioPrefs.devName.value ?: state.deviceHardware.displayName,
            ),
        )
        return true
    }

    /**
     * Re-flash a device stranded in bootloader mode. Routes straight to BLE DFU (the device is disconnected, so the
     * connection-type dispatch can't run) and reuses the same verify/cleanup tail as a normal update.
     */
    private fun startRecoveryUpdate(currentState: FirmwareUpdateState.Ready, release: FirmwareRelease) {
        originalDeviceAddress = pendingRecovery?.fullAddress
        expectedFirmwareVersion = release.reportedVersion()
        // A failed BLE re-flash of a stranded device points at USB serial-DFU recovery instead of the low-level
        // error; an error that wrote nothing keeps its own message.
        launchUpdateJob(
            mapError = {
                if (it.nothingWritten && !it.rawFailure) {
                    it
                } else {
                    FirmwareUpdateState.Error(UiText.Resource(Res.string.firmware_recovery_ble_usb))
                }
            },
            strandedBefore = true,
        ) { authorization ->
            firmwareUpdateManager.recoverDfuDevice(
                release = release,
                hardware = currentState.deviceHardware,
                address = currentState.address,
                updateState = { state.value = it },
                authorization = authorization,
            )
        }
    }

    // ── USB maintenance (factory erase / bootloader upgrade) ────────────────────────────────────────
    // Factory erase has no standalone entry point: it is reached through startUpdate(wipeDevice = true)
    // on the USB path, so a wipe always ends with this release installed.

    fun startBootloaderUpgrade() {
        val currentState = state.value as? FirmwareUpdateState.Ready ?: return
        val release = currentState.release ?: return
        beginFlashAttempt(currentState, FlashMethod.NrfBootloader, release.id)
        startUsbMaintenance(UsbMaintenanceRequest.BootloaderUpgrade)
    }

    @Suppress("ReturnCount", "LongMethod") // preconditions; each missing one must abort before the device is rebooted
    private fun startUsbMaintenance(request: UsbMaintenanceRequest, ownFirmware: FirmwareArtifact? = null) {
        val currentState = (state.value as? FirmwareUpdateState.Ready)?.forManualBootloader() ?: return
        val release =
            if (ownFirmware == null) {
                currentState.release ?: return
            } else {
                FirmwareRelease(id = LOCAL_RELEASE_ID, zipUrl = "", releaseNotes = "")
            }

        // Defence in depth: the screen already disables a refused erase and hides an unmapped bootloader upgrade,
        // but never reboot a device into DFU for a request the gate would not have offered — that costs the user a
        // pointless reboot cycle before the write-time check in chooseMaintenanceImage refuses it anyway.
        val gate = currentState.maintenance
        // A hidden gate carries no refusal (show=false, eraseRefusal=null), so the per-request checks below
        // would sail past it — refuse outright before anything can reboot the device.
        // An own file needs no selected release, which the gate otherwise asks for.
        val byHand = manualBootloader?.uf2 != null
        if (!gate.show && !(ownFirmware != null && (currentState.usbBootloaderOwnFile || byHand))) {
            state.value =
                FirmwareUpdateState.Error(usbMaintenanceRefusalMessage(UsbMaintenanceRefusal.UnsupportedArchitecture))
            return
        }
        when (request) {
            UsbMaintenanceRequest.FactoryErase ->
                gate.eraseRefusal?.let {
                    state.value = FirmwareUpdateState.Error(usbMaintenanceRefusalMessage(it))
                    return
                }

            UsbMaintenanceRequest.BootloaderUpgrade ->
                if (!gate.showBootloaderUpgrade && !currentState.usbBootloaderOwnFile && !byHand) {
                    state.value =
                        FirmwareUpdateState.Error(usbMaintenanceRefusalMessage(UsbMaintenanceRefusal.UnknownBoardId))
                    return
                }
        }

        ownFileUpdate = null
        originalDeviceAddress = radioPrefs.devAddr.value
        expectedFirmwareVersion = release.takeIf { ownFirmware == null }?.reportedVersion()
        maintenanceHardware = currentState.deviceHardware
        destructiveWriteDone = false
        // A maintenance run is a new flow: it owns no record, whatever an earlier run left in these flags.
        runStrandedBefore = false
        runPersistedRecord = false
        resetPostUpdateFactoryResetForNewAttempt()
        bootloaderFault.value = null

        viewModelScope.launch {
            // Battery check comes first: an abort here has touched nothing, and acquiring before it would leak
            // the lock (nothing on this path releases it), suppressing transport recovery until the screen closes.
            if (!checkBatteryLevel()) return@launch
            if (!standaloneUpdate) deviceBackup.beforeUpdate(mayRestore = false)
            // Held until the sequence finishes or fails. Without it the environmental-recovery listeners restart
            // the radio transport mid-sequence and bind it to the erase firmware's bare CDC port.
            maintenanceLease = radioOperationLock.acquire(RadioOperation.FirmwareMaintenance)
            updateJob?.cancel()
            updateJob = viewModelScope.launch {
                try {
                    // A device picked by hand is restarted over its own port, never through the connected node.
                    if (standaloneUpdate) restartByCableIfPicked(currentState.address, currentState.deviceHardware)
                    pendingUsbPasses =
                        performUsbMaintenance(
                            askNodeToReboot = !standaloneUpdate,
                            request = request,
                            release = release,
                            hardware = currentState.deviceHardware,
                            radioController = radioController,
                            nodeRepository = nodeRepository,
                            updateState = { state.value = it },
                            retrieveUsbFirmware = { wanted, hardware, onProgress ->
                                ownFirmware ?: firmwareRetriever.retrieveUsbFirmware(wanted, hardware, onProgress)
                            },
                        )
                    // The firmware image is the last pass, so it is also what must be cleaned up if the flow dies.
                    tempFirmwareFile =
                        pendingUsbPasses.filterIsInstance<UsbFileSavePass.Prepared>().lastOrNull()?.artifact
                } catch (e: CancellationException) {
                    throw e
                } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                    Logger.e(e) { "USB maintenance preparation failed" }
                    state.value = FirmwareUpdateState.Error(UiText.Resource(Res.string.firmware_update_failed))
                } finally {
                    // Preparation that produced no passes never reached the device; hand the transport back.
                    if (pendingUsbPasses.isEmpty()) releaseMaintenanceLease()
                }
            }
        }
    }

    /** Writes the pending USB pass to the drive the user picked: the next maintenance pass, or a plain update. */
    fun writeToVolume(treeUri: CommonUri) {
        val currentState = state.value as? FirmwareUpdateState.AwaitingFileSave ?: return
        if (pendingUsbPasses.isEmpty()) writeFirmwareToVolume(currentState, treeUri) else writeMaintenancePass(treeUri)
    }

    /**
     * The plain single-pass USB update, written through [UsbPassWriter] so the drive is vetted and its `INFO_UF2.TXT`
     * read before anything is copied. Nothing destructive has happened yet, so a refused drive re-offers the pick.
     */
    @Suppress("ReturnCount") // preconditions guarding a write to the device
    private fun writeFirmwareToVolume(currentState: FirmwareUpdateState.AwaitingFileSave, treeUri: CommonUri) {
        val artifact = currentState.uf2Artifact ?: return
        val hardware = deviceHardware.value ?: return
        val pass = UsbFileSavePass.Prepared(UsbFileSaveStep.Firmware, artifact, currentState.fileName ?: "firmware.uf2")
        retryFlashAttemptIfFinished()

        // Tracked so cancelUpdate() stops the write; the hold is released only once it has.
        maintenanceWriteJob = viewModelScope.launch {
            // The same hold saveDfuFile takes: the copy, the flash and the detach wait need the foreground service.
            radioOperationLock.withOperation(RadioOperation.FirmwareUpdate) {
                try {
                    val result =
                        usbPassWriter(portsBefore = emptySet()).write(pass, treeUri, hardware) {
                            state.value = it
                        }
                    val failure = result.failureMessage()
                    if (failure != null) {
                        flashAttempt?.failed(failure.flashErrorClass())
                        state.value = currentState.copy(retryMessage = failure)
                        return@withOperation
                    }
                    verifyUpdateResult(originalDeviceAddress)
                } catch (e: CancellationException) {
                    throw e
                } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                    Logger.e(e) { "Writing the firmware to the update drive failed" }
                    state.value = FirmwareUpdateState.Error(UiText.Resource(Res.string.firmware_update_failed))
                } finally {
                    // A re-offered pick still needs the firmware; any other end, cancellation included, does not.
                    if (state.value !is FirmwareUpdateState.AwaitingFileSave) {
                        withContext(NonCancellable) {
                            tempFirmwareFile = cleanupTemporaryFiles(fileHandler, tempFirmwareFile)
                        }
                    }
                }
            }
        }
    }

    /**
     * Resumes a maintenance sequence once the user has pointed at the device's UF2 volume.
     *
     * Distinct from [saveDfuFile] because the URI kinds differ: this takes a *tree* URI, which grants the sibling
     * access needed to read `INFO_UF2.TXT` and vet the volume before writing. Each pass re-picks, because the device
     * re-enumerates between passes and the previous grant no longer refers to the mounted volume.
     */
    @Suppress("ReturnCount") // preconditions guarding a destructive write
    fun writeMaintenancePass(treeUri: CommonUri) {
        val currentState = state.value as? FirmwareUpdateState.AwaitingFileSave ?: return
        val pass = pendingUsbPasses.firstOrNull() ?: return
        if (pass.step != currentState.step) return
        val hardware = maintenanceHardware ?: return
        retryFlashAttemptIfFinished(pass.step)

        if (pass.step == UsbFileSaveStep.BootloaderUpgrade) {
            reviewBootloaderPass(pass, treeUri)
        } else {
            launchPassWrite(pass, treeUri, hardware)
        }
    }

    /** Writes the reviewed bootloader upgrade to the drive the review read. */
    @Suppress("ReturnCount") // preconditions guarding a destructive write
    fun confirmBootloaderUpgrade() {
        if (state.value !is FirmwareUpdateState.ReviewingBootloader) return
        val pass = pendingUsbPasses.firstOrNull()?.takeIf { it.step == UsbFileSaveStep.BootloaderUpgrade } ?: return
        val treeUri = reviewedVolume ?: return
        val hardware = maintenanceHardware ?: return
        reviewedVolume = null
        launchPassWrite(pass, treeUri, hardware)
    }

    /** Moves on to reinstalling the firmware without writing the bootloader, so nothing destructive has happened. */
    fun skipBootloaderUpgrade() {
        if (state.value !is FirmwareUpdateState.ReviewingBootloader) return
        val pass = pendingUsbPasses.firstOrNull()?.takeIf { it.step == UsbFileSaveStep.BootloaderUpgrade } ?: return
        reviewedVolume = null
        // The bootloader install is abandoned; what follows only reinstalls the firmware.
        flashAttempt?.let {
            it.cancelled()
            flashAttempt = it.next(FlashMethod.Uf2)
        }
        viewModelScope.launch { advancePastPass(pass, written = false) }
    }

    @Suppress("SuspendFunSwallowedCancellation") // cancellation hands the device back, then is rethrown
    private fun reviewBootloaderPass(pass: UsbFileSavePass, treeUri: CommonUri) {
        maintenanceWriteJob = viewModelScope.launch {
            try {
                when (val review = usbPassWriter(portsBefore = emptySet()).review(treeUri)) {
                    is BootloaderReview.Refused -> reofferOrFail(pass, usbMaintenanceRefusalMessage(review.reason))

                    is BootloaderReview.Ready -> {
                        val byHand = manualBootloader
                        val versions =
                            if (byHand != null) {
                                review.versions.copy(available = byHand.zip.version, chosen = true)
                            } else {
                                when (val pick = bootloaderPick) {
                                    BootloaderPick.Latest -> review.versions

                                    is BootloaderPick.Version ->
                                        review.versions.copy(available = pick.tag, chosen = true)

                                    is BootloaderPick.OwnFile ->
                                        review.versions.copy(available = pick.fileName, chosen = true)
                                }
                            }
                        flashAttempt?.addDetail(KEY_BOOTLOADER_VERSION, versions.available)
                        reviewedVolume = treeUri
                        state.value = FirmwareUpdateState.ReviewingBootloader(versions)
                    }
                }
            } catch (e: CancellationException) {
                endMaintenanceSequence()
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                Logger.w(e) { "Reading the bootloader drive failed" }
                reofferOrFail(pass, UiText.Resource(Res.string.firmware_update_failed))
            }
        }
    }

    @Suppress("SuspendFunSwallowedCancellation") // cancellation hands the device back, then is rethrown
    private fun launchPassWrite(pass: UsbFileSavePass, treeUri: CommonUri, hardware: DeviceHardware) {
        maintenanceWriteJob = viewModelScope.launch {
            try {
                // Capture the ports present before the write so the erase image's port can be told from
                // pre-existing
                // ones.
                val portsBefore = usbManager.serialPortKeys()
                val result = usbPassWriter(portsBefore).write(pass, treeUri, hardware) { state.value = it }
                handlePassResult(pass, result)
            } catch (e: CancellationException) {
                // The write has stopped, so the device can be handed back. Doing this here rather than in
                // cancelUpdate() is the point: the sequence keeps the radio until the write actually ends.
                endMaintenanceSequence()
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                Logger.e(e) { "Writing ${pass.step} failed" }
                reofferOrFail(pass, UiText.Resource(Res.string.firmware_update_failed))
            }
        }
    }

    private suspend fun handlePassResult(pass: UsbFileSavePass, result: UsbPassResult) {
        val failure = result.failureMessage()
        if (failure == null) advancePastPass(pass) else reofferOrFail(pass, failure)
    }

    private suspend fun advancePastPass(pass: UsbFileSavePass, written: Boolean = true) {
        if (written && pass.step.isDestructive) destructiveWriteDone = true
        pendingUsbPasses = pendingUsbPasses.drop(1)

        val next = pendingUsbPasses.firstOrNull()
        if (next == null) {
            // Sequence complete: hand the device back before verifying, so the normal reconnect can run.
            releaseMaintenanceLease()
            maintenanceHardware = null
            verifyUpdateResult(originalDeviceAddress)
            tempFirmwareFile = cleanupTemporaryFiles(fileHandler, tempFirmwareFile)
        } else {
            state.value = next.toAwaitingFileSave()
        }
    }

    /**
     * Re-offers the same pass with an explanation, or fails outright when nothing destructive has happened yet.
     *
     * Once an erase or bootloader image has been written the device may have no application (a bootloader-driven erase
     * keeps it, the SoftDevice sketch and OTAFIX do not), so dropping the user on an error screen is the worst
     * available outcome — the flow keeps offering the pass until it succeeds or they leave deliberately.
     */
    private fun reofferOrFail(pass: UsbFileSavePass, message: UiText) {
        if (destructiveWriteDone) {
            // Still mid-sequence — hold the lock, the user is being asked to retry this pass.
            flashAttempt?.failed(message.flashErrorClass())
            state.value = pass.toAwaitingFileSave(retryMessage = message)
        } else {
            releaseMaintenanceLease()
            state.value = FirmwareUpdateState.Error(message)
        }
    }

    private fun usbPassWriter(portsBefore: Set<String>) = UsbPassWriter(
        fileHandler = fileHandler,
        maintenanceUf2Repository = maintenanceUf2Repository,
        forcedBootloader = { manualBootloader?.uf2 },
        retrieveMaintenanceUf2 = { asset, onProgress ->
            val manifest = maintenanceUf2Repository.getSnapshot()
            bootloaderReleases.uf2For(manifest, asset, bootloaderPick)?.let {
                firmwareRetriever.retrieveMaintenanceUf2(it, onProgress)
            }
        },
        awaitDeviceDetach = { timeout ->
            withTimeoutOrNull(timeout) { usbManager.deviceDetachFlow().firstOrNull() } != null
        },
        unblockCdc = { wait, hold -> usbManager.unblockCdcPort(portsBefore, wait, hold) },
        onVolumeRead = ::onUpdateVolumeRead,
        onImageChosen = { flashAttempt?.addDetail(KEY_UF2_FILE, it.fileName) },
    )

    private fun onUpdateVolumeRead(volume: MaintenanceVolume) {
        flashAttempt?.addDetail(KEY_BOARD_ID, volume.boardId)
        latchBootloaderFault(volume)
        bootloaderFault.value?.let { flashAttempt?.addDetail(KEY_BOOTLOADER_FAULT, it.toString()) }
    }

    private fun latchBootloaderFault(volume: MaintenanceVolume) {
        val fault = volume.lastFault ?: return
        if (bootloaderFault.value != null) return
        bootloaderFault.value = fault
        Logger.w { "Bootloader ${volume.bootloaderVersion} on ${volume.boardId} reported Last-Fault: $fault" }
    }

    fun saveDfuFile(uri: CommonUri) {
        val currentState = state.value as? FirmwareUpdateState.AwaitingFileSave ?: return
        // A maintenance pass carries no artifact — it goes through writeMaintenancePass with a tree URI instead.
        val firmwareArtifact = currentState.uf2Artifact ?: return

        // Tracked so cancelUpdate() stops the copy and the detach wait instead of letting them overwrite Idle.
        maintenanceWriteJob = viewModelScope.launch {
            // The plain single-pass USB write happens here, not in FirmwareUpdateManager.startUpdate — that returned
            // at AwaitingFileSave so the UI could open the file picker, releasing its lease. Without a hold of its own
            // the copy, the flash and the detach wait run with no foreground service and no wake lock.
            radioOperationLock.withOperation(RadioOperation.FirmwareUpdate) {
                try {
                    state.value =
                        FirmwareUpdateState.Processing(
                            ProgressState(UiText.Resource(Res.string.firmware_update_copying)),
                            FirmwareUpdateStage.Sending,
                        )
                    fileHandler.copyToUri(firmwareArtifact, uri)

                    state.value =
                        FirmwareUpdateState.Processing(
                            ProgressState(UiText.Resource(Res.string.firmware_update_flashing)),
                            FirmwareUpdateStage.Restarting,
                        )
                    withTimeoutOrNull(DEVICE_DETACH_TIMEOUT) { usbManager.volumeDetachFlow(uri).firstOrNull() }
                        ?: Logger.w { "Timed out waiting for device to detach, assuming success" }

                    // All writes are done once the device detached. Release before verifying: for serial,
                    // verification relies on the radio's link reopening, which is exactly what the lock
                    // suppresses. (The release in finally is a no-op then.)
                    releaseMaintenanceLease()
                    verifyUpdateResult(originalDeviceAddress)
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    Logger.e(e) { "Error saving DFU file" }
                    state.value = FirmwareUpdateState.Error(UiText.Resource(Res.string.firmware_update_failed))
                } finally {
                    cleanupTemporaryFiles(fileHandler, tempFirmwareFile)
                    // This is also the terminal pass of a USB maintenance sequence when the FromVolume leg has already
                    // completed: the Prepared firmware artifact is saved through this pre-existing single-pass path
                    // rather than writeMaintenancePass/advancePastPass, so releasing here is the only place that
                    // sequence's lock gets freed. A no-op for a plain single-pass update, which never acquires the
                    // lock.
                    releaseMaintenanceLease()
                    pendingUsbPasses = emptyList()
                    maintenanceHardware = null
                }
            }
        }
    }

    fun prepareLocalFirmwareFile(uri: CommonUri, afterBootloader: Boolean = false) {
        val currentState = state.value as? FirmwareUpdateState.Ready ?: return
        // A plain file update never uses a bootloader picked by hand.
        if (!afterBootloader) manualBootloader = null
        val offered =
            currentState.bleBootloaderUpgrade != null || currentState.usbBootloaderOwnFile || manualBootloader != null
        if (afterBootloader && !offered) return
        clearPendingLocalFirmwareFile()
        prepareJob = viewModelScope.launch {
            try {
                val fileName = safeCatching {
                    fileHandler.getDisplayName(uri)?.takeIf { it.isNotBlank() }
                }
                    .getOrElse { e ->
                        Logger.w(e) { "Failed to resolve local firmware filename" }
                        null
                    }

                // State may have changed during the suspend call (e.g. cancelUpdate, checkForUpdates).
                // Do not write errors or reopen the confirmation dialog for a stale selection.
                when {
                    state.value != currentState -> Unit

                    fileName == null ->
                        state.value =
                            FirmwareUpdateState.Error(UiText.Resource(Res.string.firmware_update_filename_unavailable))

                    else -> {
                        // The device may run unlisted firmware: only the file's kind is checked then.
                        val checkedAs = if (afterBootloader) currentState.copy(customFile = true) else currentState
                        val resolution = resolveLocalFirmwareFile(uri, fileName, checkedAs)
                        if (state.value != currentState) {
                            cleanupResolvedLocalFirmwareFile(resolution)
                        } else {
                            applyLocalFirmwareResolution(resolution, currentState, afterBootloader)
                        }
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Logger.e(e) { "Error preparing local firmware file" }
                if (state.value == currentState) {
                    state.value = FirmwareUpdateState.Error(UiText.Resource(Res.string.firmware_update_failed))
                }
            }
        }
    }

    fun confirmLocalFirmwareFile() {
        val pendingSelection = pendingLocalFirmwareFile.value ?: return
        val pendingArtifact = pendingLocalFirmwareArtifact
        pendingLocalFirmwareFile.value = null
        pendingLocalFirmwareArtifact = null
        // The pairing mode can turn No PIN while the confirmation is open.
        val currentState = (state.value as? FirmwareUpdateState.Ready)?.takeUnless { it.blePairingNeedsPin }
        if (currentState != null) {
            val validation =
                validatePendingLocalFirmwareFile(
                    pendingSelection,
                    if (pendingSelection.afterBootloader) currentState.copy(customFile = true) else currentState,
                )
            if (validation is LocalFirmwareFileValidation.Invalid) {
                state.value =
                    FirmwareUpdateState.Error(
                        localFirmwareValidationError(validation.reason, pendingSelection.fileName, currentState),
                    )
                cleanupPendingLocalFirmwareArtifact(pendingArtifact)
            } else if (pendingSelection.afterBootloader && currentState.updateMethod is FirmwareUpdateMethod.Usb) {
                Logger.i { "Bootloader upgrade over USB with own file: starting" }
                beginFlashAttempt(currentState, FlashMethod.NrfBootloader, releaseId = null, FirmwareReleaseType.LOCAL)
                startUsbMaintenance(
                    UsbMaintenanceRequest.BootloaderUpgrade,
                    pendingArtifact ?: FirmwareArtifact(pendingSelection.uri, pendingSelection.fileName),
                )
            } else if (pendingSelection.afterBootloader) {
                startBleBootloaderUpgradeWithFile(
                    pendingSelection.uri,
                    pendingArtifact,
                    currentState.forManualBootloader(),
                )
            } else {
                startUpdateFromFile(pendingSelection.uri, pendingArtifact, pendingSelection.fileName)
            }
        } else {
            cleanupPendingLocalFirmwareArtifact(pendingArtifact)
        }
    }

    fun dismissLocalFirmwareFile() {
        manualBootloader = null
        clearPendingLocalFirmwareFile()
    }

    private suspend fun resolveLocalFirmwareFile(
        uri: CommonUri,
        fileName: String,
        state: FirmwareUpdateState.Ready,
    ): LocalFirmwareResolution {
        val lenient = state.lenientLocalFile
        val validation = validateLocalFirmwareFileName(fileName, state.deviceHardware, state.updateMethod, lenient)
        return when (validation) {
            LocalFirmwareFileValidation.Valid -> LocalFirmwareResolution.Resolved(uri = uri, fileName = fileName)

            is LocalFirmwareFileValidation.Invalid ->
                // An own file is taken as it is; only a named, catalogue-matched file may be unpacked from a bundle.
                if (!lenient && shouldTryLocalFirmwareBundle(fileName, validation.reason)) {
                    resolveLocalFirmwareBundle(uri, fileName, state, validation.reason)
                } else {
                    LocalFirmwareResolution.Invalid(reason = validation.reason, fileName = fileName)
                }
        }
    }

    private suspend fun resolveLocalFirmwareBundle(
        uri: CommonUri,
        fileName: String,
        state: FirmwareUpdateState.Ready,
        fallbackReason: LocalFirmwareFileValidationReason,
    ): LocalFirmwareResolution {
        val payloadExtension = localFirmwarePayloadExtension(state.deviceHardware, state.updateMethod)
        return if (payloadExtension == null) {
            LocalFirmwareResolution.Invalid(reason = fallbackReason, fileName = fileName)
        } else {
            val extractingState =
                FirmwareUpdateState.Processing(
                    ProgressState(UiText.Resource(Res.string.firmware_update_extracting)),
                    FirmwareUpdateStage.CheckingFile,
                    beforeConfirmation = true,
                )
            this.state.value = extractingState
            try {
                val extractedArtifact = extractLocalFirmwareArchive(uri, fileName, state, payloadExtension)
                if (extractedArtifact == null) {
                    // A package built for this very device (own build) is a Nordic DFU zip itself: not a bundle with
                    // the device's firmware inside, and not named like a release file.
                    if (payloadExtension == ".zip" && isNordicDfuPackage(uri, fileName)) {
                        Logger.i { "Firmware update: the chosen zip is a DFU package itself, taken as it is" }
                        LocalFirmwareResolution.Resolved(uri = uri, fileName = fileName)
                    } else {
                        LocalFirmwareResolution.Invalid(
                            reason = LocalFirmwareFileValidationReason.MissingArchiveFirmware,
                            fileName = fileName,
                        )
                    }
                } else {
                    validateExtractedLocalFirmware(extractedArtifact, fileName, state)
                }
            } finally {
                if (this.state.value == extractingState) {
                    this.state.value = state
                }
            }
        }
    }

    /** True when [uri] is a Nordic DFU package: a zip with a `manifest.json` that declares an application image. */
    private suspend fun isNordicDfuPackage(uri: CommonUri, fileName: String): Boolean = safeCatching {
        val entries = fileHandler.extractZipEntries(FirmwareArtifact(uri, fileName))
        parseDfuZipEntries(entries, LogSink.Silent)
        true
    }
        .onFailure { e -> Logger.i { "Firmware update: the chosen zip is not a DFU package (${e::class.simpleName})" } }
        .getOrDefault(false)

    private suspend fun extractLocalFirmwareArchive(
        uri: CommonUri,
        fileName: String,
        state: FirmwareUpdateState.Ready,
        payloadExtension: String,
    ): FirmwareArtifact? {
        val preferredFilenames =
            preferredLocalFirmwareArchiveFilenames(fileName, state.deviceHardware, state.updateMethod)
        for (preferredFilename in preferredFilenames) {
            safeCatching { fileHandler.extractFirmware(uri, state.deviceHardware, payloadExtension, preferredFilename) }
                .onFailure { e -> Logger.w(e) { "Failed to extract preferred local firmware $preferredFilename" } }
                .getOrNull()
                ?.let {
                    return it
                }
        }
        return safeCatching { fileHandler.extractFirmware(uri, state.deviceHardware, payloadExtension) }
            .getOrElse { e ->
                Logger.w(e) { "Failed to extract local firmware archive" }
                null
            }
    }

    private fun validateExtractedLocalFirmware(
        extractedArtifact: FirmwareArtifact,
        fallbackFileName: String,
        state: FirmwareUpdateState.Ready,
    ): LocalFirmwareResolution {
        val extractedFileName = extractedArtifact.fileName
        val extractedValidation =
            extractedFileName?.let { validateLocalFirmwareFileName(it, state.deviceHardware, state.updateMethod) }
                ?: LocalFirmwareFileValidation.Invalid(LocalFirmwareFileValidationReason.MissingArchiveFirmware)
        return if (extractedValidation == LocalFirmwareFileValidation.Valid && extractedFileName != null) {
            LocalFirmwareResolution.Resolved(
                uri = extractedArtifact.uri,
                fileName = extractedFileName,
                temporaryArtifact = extractedArtifact.takeIf { it.isTemporary },
            )
        } else {
            cleanupPendingLocalFirmwareArtifact(extractedArtifact)
            LocalFirmwareResolution.Invalid(
                reason = (extractedValidation as LocalFirmwareFileValidation.Invalid).reason,
                fileName = extractedFileName ?: fallbackFileName,
            )
        }
    }

    private fun applyLocalFirmwareResolution(
        resolution: LocalFirmwareResolution,
        state: FirmwareUpdateState.Ready,
        afterBootloader: Boolean,
    ) {
        when (resolution) {
            is LocalFirmwareResolution.Invalid -> {
                Logger.w {
                    "Firmware update: file refused, reason=${resolution.reason}, ownFileSwitch=${state.customFile}, " +
                        "unidentified=${state.deviceHardware.isUnidentified}, method=${state.updateMethod}"
                }
                this.state.value =
                    FirmwareUpdateState.Error(
                        localFirmwareValidationError(resolution.reason, resolution.fileName, state),
                    )
            }

            is LocalFirmwareResolution.Resolved -> {
                pendingLocalFirmwareArtifact = resolution.temporaryArtifact
                pendingLocalFirmwareFile.value =
                    PendingLocalFirmwareFile(
                        uri = resolution.uri,
                        fileName = resolution.fileName,
                        deviceName = state.deviceHardware.displayName,
                        platformioTarget = state.deviceHardware.effectiveTarget,
                        updateMethod = state.updateMethod,
                        address = state.address,
                        ownFile = afterBootloader || state.lenientLocalFile,
                        afterBootloader = afterBootloader,
                    )
            }
        }
    }

    private fun cleanupResolvedLocalFirmwareFile(resolution: LocalFirmwareResolution) {
        if (resolution is LocalFirmwareResolution.Resolved) {
            cleanupPendingLocalFirmwareArtifact(resolution.temporaryArtifact)
        }
    }

    private fun clearPendingLocalFirmwareFile() {
        prepareJob?.cancel()
        prepareJob = null
        val artifact = pendingLocalFirmwareArtifact
        pendingLocalFirmwareFile.value = null
        pendingLocalFirmwareArtifact = null
        cleanupPendingLocalFirmwareArtifact(artifact)
    }

    private fun cleanupPendingLocalFirmwareArtifact(artifact: FirmwareArtifact?) {
        artifact
            ?.takeIf { it.isTemporary }
            ?.let {
                viewModelScope.launch {
                    safeCatching { fileHandler.deleteFile(it) }
                        .onFailure { e -> Logger.w(e) { "Failed to cleanup pending local firmware file" } }
                }
            }
    }

    /** Upgrades the bootloader over BLE, then puts back the user's own file instead of a release. */
    private fun startBleBootloaderUpgradeWithFile(
        uri: CommonUri,
        pendingArtifact: FirmwareArtifact?,
        currentState: FirmwareUpdateState.Ready,
    ) {
        val offer = currentState.bleBootloaderUpgrade
        val manual = manualBootloader
        if (offer == null && manual == null) {
            Logger.w { "Bootloader upgrade with own file: no longer offered, nothing done" }
            cleanupPendingLocalFirmwareArtifact(pendingArtifact)
            return
        }
        val bootloader = manual?.zip ?: offer?.let { chosenDfuZip(it.asset) }
        if (bootloader == null) {
            cleanupPendingLocalFirmwareArtifact(pendingArtifact)
            return
        }
        Logger.i { "Bootloader upgrade with own file: starting, official release offered=${offer?.reinstall != null}" }
        pendingFactoryResetAfterUpdate = false
        bootloaderFault.value = null
        trackUpdateStart(currentState, LOCAL_RELEASE_ID, wipeDevice = false)
        beginFlashAttempt(currentState, FlashMethod.NrfDfuBootloader, releaseId = null, FirmwareReleaseType.LOCAL)
        originalDeviceAddress = radioPrefs.devAddr.value
        expectedFirmwareVersion = null
        ownFileUpdate = currentState
        val localRelease = FirmwareRelease(id = LOCAL_RELEASE_ID, zipUrl = "", releaseNotes = "")
        viewModelScope.launch {
            if (!checkBatteryLevel()) {
                cleanupPendingLocalFirmwareArtifact(pendingArtifact)
                return@launch
            }
            if (!standaloneUpdate) deviceBackup.beforeUpdate(mayRestore = true)
            // Recorded as an own file, so a recovery never puts the official release back by itself.
            if (!standaloneUpdate) maybeRecordRecovery(currentState, FirmwareReleaseType.LOCAL)
            launchUpdateJob(mapError = currentState::withBootloaderAdvice) { authorization ->
                tempFirmwareFile = pendingArtifact
                val updateArtifact =
                    firmwareUpdateManager.upgradeBootloaderOverBle(
                        release = localRelease,
                        hardware = currentState.deviceHardware,
                        address = currentState.address,
                        bootloader = bootloader,
                        updateState = { state.value = it },
                        firmwareUri = uri,
                        authorization = authorization,
                    )
                val kept = updateArtifact?.takeIf { it.isTemporary } ?: pendingArtifact
                if (pendingArtifact != null && pendingArtifact != kept) {
                    cleanupTemporaryFiles(fileHandler, pendingArtifact)
                }
                kept
            }
        }
    }

    private fun startUpdateFromFile(
        uri: CommonUri,
        pendingArtifact: FirmwareArtifact? = null,
        fileName: String? = null,
    ) {
        val currentState = state.value as? FirmwareUpdateState.Ready ?: return
        // Local-file installs never wipe; drop any opt-in and reset outcome left over from an earlier attempt.
        resetPostUpdateFactoryResetForNewAttempt()
        bootloaderFault.value = null
        if (
            currentState.updateMethod is FirmwareUpdateMethod.Ble &&
            !isValidBluetoothAddress(standaloneDfuAddress(currentState.address) ?: currentState.address)
        ) {
            Logger.w { "Firmware update: no usable Bluetooth address for the device, update refused" }
            state.value = FirmwareUpdateState.Error(UiText.Resource(Res.string.firmware_update_no_device))
            cleanupPendingLocalFirmwareArtifact(pendingArtifact)
            return
        }
        trackUpdateStart(currentState, LOCAL_RELEASE_ID)
        beginFlashAttempt(currentState, currentState.flashMethod(), releaseId = null, FirmwareReleaseType.LOCAL)
        originalDeviceAddress = if (currentState.isRecovery) pendingRecovery?.fullAddress else radioPrefs.devAddr.value
        expectedFirmwareVersion = null
        val hardware = currentState.deviceHardware.forOwnFile(fileName)
        ownFileUpdate = currentState.copy(deviceHardware = hardware)
        val localRelease = FirmwareRelease(id = LOCAL_RELEASE_ID, zipUrl = "", releaseNotes = "")

        viewModelScope.launch {
            if (!checkBatteryLevel()) {
                cleanupPendingLocalFirmwareArtifact(pendingArtifact)
                return@launch
            }
            if (!standaloneUpdate) deviceBackup.beforeUpdate(mayRestore = true)
            // Remember the attempt, so a flash that strands the device in bootloader mode can be re-done later
            // with the same kind of own file while disconnected -- see enterRecoveryModeOrError.
            if (!currentState.isRecovery && !standaloneUpdate) {
                maybeRecordRecovery(currentState.copy(deviceHardware = hardware))
            }
            launchUpdateJob(mapError = currentState::withBootloaderAdvice) { authorization ->
                // Owned before the handler runs, so a throw still cleans it up.
                tempFirmwareFile = pendingArtifact
                val updateArtifact =
                    if (currentState.isRecovery) {
                        // Disconnected: there is no live connection to route by, so go straight to BLE DFU.
                        firmwareUpdateManager.recoverDfuDevice(
                            release = localRelease,
                            hardware = hardware,
                            address = currentState.address,
                            updateState = { state.value = it },
                            firmwareUri = uri,
                            authorization = authorization,
                        )
                    } else {
                        restartByCableIfPicked(currentState.address, hardware)
                        firmwareUpdateManager.startUpdate(
                            release = localRelease,
                            hardware = hardware,
                            address = currentState.address,
                            updateState = { state.value = it },
                            firmwareUri = uri,
                            authorization = authorization,
                        )
                    }
                val kept = updateArtifact?.takeIf { it.isTemporary } ?: pendingArtifact
                // The handler made its own temp copy (e.g. ESP32 importFromUri), so the extracted bundle goes.
                if (pendingArtifact != null && pendingArtifact != kept) {
                    cleanupTemporaryFiles(fileHandler, pendingArtifact)
                }
                kept
            }
        }
    }

    private fun localFirmwareValidationError(
        reason: LocalFirmwareFileValidationReason,
        fileName: String,
        state: FirmwareUpdateState.Ready,
    ): UiText = when (reason) {
        LocalFirmwareFileValidationReason.MissingArchiveFirmware ->
            UiText.Resource(
                Res.string.firmware_update_archive_missing_target,
                fileName,
                state.deviceHardware.displayName,
                state.deviceHardware.effectiveTarget,
            )

        LocalFirmwareFileValidationReason.MissingTarget ->
            UiText.Resource(Res.string.firmware_update_missing_target)

        LocalFirmwareFileValidationReason.UnsupportedUpdateMethod ->
            UiText.Resource(Res.string.firmware_update_unsupported_update_method)

        LocalFirmwareFileValidationReason.RequiresOtaZip ->
            UiText.Resource(Res.string.firmware_update_requires_ota_zip, state.deviceHardware.displayName)

        LocalFirmwareFileValidationReason.RequiresBin ->
            UiText.Resource(Res.string.firmware_update_requires_bin, state.deviceHardware.displayName)

        LocalFirmwareFileValidationReason.RequiresUf2 ->
            UiText.Resource(Res.string.firmware_update_requires_uf2, state.deviceHardware.displayName)

        LocalFirmwareFileValidationReason.ConfirmationContextChanged ->
            UiText.Resource(Res.string.firmware_update_context_changed)

        LocalFirmwareFileValidationReason.TargetMismatch ->
            UiText.Resource(
                Res.string.firmware_update_invalid_local_file_detail,
                fileName,
                state.deviceHardware.displayName,
                state.deviceHardware.effectiveTarget,
            )
    }

    fun dismissBootloaderWarningForCurrentDevice() {
        val currentState = state.value as? FirmwareUpdateState.Ready ?: return
        viewModelScope.launch {
            bootloaderWarningDataSource.dismiss(currentState.address)
            state.value = currentState.copy(showBootloaderWarning = false)
        }
    }

    /** Ends the USB maintenance hold. Idempotent — several failure paths call it. */
    private fun releaseMaintenanceLease() {
        radioOperationLock.release(maintenanceLease)
        maintenanceLease = null
    }

    private fun resetPostUpdateFactoryResetForNewAttempt() {
        pendingFactoryResetAfterUpdate = false
        postUpdateFactoryResetOutcome = null
        errorOnceVerified = null
        verificationAttempt++
    }

    /** Consumes a still-armed wipe opt-in into a reported refusal so no later path can dispatch it. */
    private fun consumePostUpdateFactoryResetOnFailure(): Boolean {
        if (pendingFactoryResetAfterUpdate) {
            pendingFactoryResetAfterUpdate = false
            postUpdateFactoryResetOutcome = PostUpdateFactoryResetResult.NotApplied
        }
        return postUpdateFactoryResetOutcome == PostUpdateFactoryResetResult.NotApplied
    }

    private fun isCurrentVerification(attempt: Long): Boolean = attempt == verificationAttempt

    private fun verificationFailedState(restoreRefused: Boolean = false) = FirmwareUpdateState.VerificationFailed(
        restoreRefused = restoreRefused,
        factoryResetNotApplied = postUpdateFactoryResetOutcome == PostUpdateFactoryResetResult.NotApplied,
    )

    /**
     * Verifies the update, holding the radio operation for the whole wait.
     *
     * The device reboots into the new firmware here and the app waits for it to come back — over USB that is a ~20s
     * re-enumeration. It is the most fragile stretch of an update and it runs after the flash returns, so without its
     * own hold the process would lose the foreground service and wake lock exactly when the device is mid-reboot.
     */
    private suspend fun verifyUpdateResult(
        address: String?,
        wasLowSpeedTransfer: Boolean = false,
        authorization: FirmwareUpdateAuthorization? = null,
    ) {
        val attempt = ++verificationAttempt
        val pendingError = errorOnceVerified
        // Consume the wipe opt-in into a per-update outcome: whatever this verification concludes, it must never leak
        // into a later update flow or be silently re-armed by a retry, and a reset that never dispatched must remain
        // visible as not applied when verification succeeds later.
        val factoryResetAfterVerify = pendingFactoryResetAfterUpdate
        pendingFactoryResetAfterUpdate = false
        if (standaloneUpdate) {
            // A port chosen by hand has no connection to wait for: the file is written, which is all that is known.
            Logger.i { "Firmware update: written to a port chosen by hand, nothing to verify against" }
            state.value = FirmwareUpdateState.Success(verified = true)
            return
        }
        if (factoryResetAfterVerify) {
            postUpdateFactoryResetOutcome = PostUpdateFactoryResetResult.NotApplied
        }
        radioOperationLock.withOperation(RadioOperation.FirmwareUpdate) {
            if (!isCurrentVerification(attempt)) return@withOperation
            state.value = FirmwareUpdateState.Verifying
            if (address != null && !restoreSelectionAfterFlash(address, authorization)) {
                Logger.w {
                    "Post-update: the restore was refused, leaving the live selection in place; verification skipped"
                }
                if (!isCurrentVerification(attempt)) return@withOperation
                state.value = verificationFailedState(restoreRefused = true)
                return@withOperation
            }
            performUpdateVerification(attempt, address, wasLowSpeedTransfer, factoryResetAfterVerify, pendingError)
        }
    }

    /**
     * Restores the selection the firmware manager released for the flash under the controller's switch mutex. The
     * BLE/TCP arm and reselect run without cancellation so a cancel during verification cannot leave the radio
     * deselected; the serial (USB) preflight and reconnect are cancellable and are not retried on cancellation. A newer
     * live selection is left untouched and no refresh is armed for it. Returns false when the target was not selected.
     */
    private suspend fun restoreSelectionAfterFlash(
        address: String?,
        authorization: FirmwareUpdateAuthorization?,
    ): Boolean {
        if (address == null) return true
        return if (isSerialInterfaceAddress(address)) {
            restoreSerialSelectionAfterFlash(address, authorization)
        } else {
            restoreWirelessSelectionAfterFlash(address, authorization)
        }
    }

    /**
     * The serial (USB) post-flash reconnect. Unlike the BLE/TCP restore, this preflight and reconnect are cancellable:
     * a cancellation is not turned into a restore (see [restoreSelectionAfterFlash]).
     */
    private suspend fun restoreSerialSelectionAfterFlash(
        address: String,
        authorization: FirmwareUpdateAuthorization?,
    ): Boolean {
        Logger.i { "Post-update: preflighting the USB permission grant for ${address.anonymize}" }
        // The reboot gave the device a new USB identity, and Android scopes permission grants to the
        // identity, so the link cannot reopen the port without a fresh grant. Ask now, while the user is
        // still watching, then reconnect at once: the device is enumerated and the grant is held, so the
        // one-shot setDeviceAddress cannot land in the enumeration gap the bare-USB path avoids.
        if (!usbManager.ensureSerialPermission(USB_REATTACH_PERMISSION_WAIT)) {
            Logger.w { "Post-update USB permission preflight did not complete; relying on auto-recovery" }
            return true
        }
        Logger.i { "Post-update: USB permission confirmed, reconnecting explicitly to ${address.anonymize}" }
        return radioController.restoreAfterFirmwareUpdate(address, authorization, refreshGattCache = false)
    }

    /** The BLE/TCP post-flash reconnect; the only part of the restore that runs without cancellation. */
    private suspend fun restoreWirelessSelectionAfterFlash(
        address: String,
        authorization: FirmwareUpdateAuthorization?,
    ): Boolean = withContext(NonCancellable) {
        Logger.i { "Post-update: Requesting MeshService to reconnect to ${address.anonymize}" }
        // GATT cache invalidation is only needed for BLE reconnects — the device
        // reboots into a different GATT profile on the same MAC address. TCP/USB
        // don't have this problem, and leaving a stale BLE-only request around
        // could trigger an unnecessary refresh on a later BLE connection.
        radioController.restoreAfterFirmwareUpdate(
            address,
            authorization,
            refreshGattCache = isBluetoothInterfaceAddress(address),
        )
    }

    private data class VerifiedNode(val session: RadioSessionContext, val nodeNum: Int, val firmwareVersion: String?)

    /** The verified flashed session, or a terminal loss of the selected radio while waiting for it. */
    private sealed interface VerifiedWait {
        data class Verified(val node: VerifiedNode) : VerifiedWait

        data object Lost : VerifiedWait
    }

    private data class VerifiedAdmission(val verified: VerifiedNode, val ownership: RadioOwnership)

    private suspend fun performUpdateVerification(
        attempt: Long,
        address: String?,
        wasLowSpeedTransfer: Boolean,
        factoryResetAfterVerify: Boolean,
        pendingError: FirmwareUpdateState.Error?,
    ) {
        if (!isCurrentVerification(attempt)) return
        if (address == null) {
            Logger.w { "Post-update verification skipped: no target radio address" }
            state.value = verificationFailedState()
            return
        }
        performVerifiedUpdateCompletion(attempt, address, wasLowSpeedTransfer, factoryResetAfterVerify, pendingError)
    }

    /** Verifies the flashed node, binds the app to it, and reports the verified outcome or a refused reset. */
    private suspend fun performVerifiedUpdateCompletion(
        attempt: Long,
        address: String,
        wasLowSpeedTransfer: Boolean,
        factoryResetAfterVerify: Boolean,
        pendingError: FirmwareUpdateState.Error?,
    ) {
        val expected = expectedFirmwareVersion
        var admission: VerifiedAdmission? = null
        var selectionLost = false
        try {
            withTimeoutOrNull(if (wasLowSpeedTransfer) SLOW_BOOTLOADER_VERIFY_TIMEOUT else VERIFY_TIMEOUT) {
                var step = awaitVerifiedSession(address, expected)
                // Lock acquisition and the session ownership check share the single verification deadline. A
                // same-address replacement in the settle-to-admit gap loops back to reacquire and re-verify it.
                while (step is VerifiedWait.Verified && admission == null) {
                    val ownership = radioController.admitRadioOwnership(address, step.node.session.generation)
                    if (ownership != null) {
                        admission = VerifiedAdmission(step.node, ownership)
                    } else {
                        Logger.d { "Post-update check: the radio could not be taken over yet, checking again" }
                        step = awaitVerifiedSession(address, expected)
                    }
                }
                selectionLost = step is VerifiedWait.Lost && admission == null
            }
            val admitted = admission
            when {
                admitted != null ->
                    completeVerifiedUpdate(
                        attempt,
                        admitted,
                        wasLowSpeedTransfer,
                        factoryResetAfterVerify,
                        pendingError,
                    )

                isCurrentVerification(attempt) -> {
                    Logger.w {
                        "Post-update verification did not confirm ${address.anonymize()} (expected=$expected, " +
                            "reported=${nodeRepository.myNodeInfo.value?.firmwareVersion})"
                    }
                    // A selection lost during the wait or the admission shows the selection instruction, not the
                    // timeout text: the deadline did not expire, the flashed radio is simply no longer the selected
                    // one. A genuine deadline expiry keeps the timeout message.
                    state.value = verificationFailedState(restoreRefused = selectionLost)
                }
            }
        } finally {
            // Covers timeout/cancellation discarding the timeout result after lease capture and cleanup failures.
            admission?.ownership?.release()
        }
    }

    /** Cleans up the verified session's recovery record, reports a refused reset, or completes the update. */
    private suspend fun completeVerifiedUpdate(
        attempt: Long,
        admitted: VerifiedAdmission,
        wasLowSpeedTransfer: Boolean,
        factoryResetAfterVerify: Boolean,
        pendingError: FirmwareUpdateState.Error?,
    ) {
        // External cancellation between admission and the first cleanup step must not start completion.
        currentCoroutineContext().ensureActive()
        if (!isCurrentVerification(attempt)) return
        // Recovery completion, node-DB clearing and the opted-in reset all use the verified session's fresh
        // handshake identity, never a DB-backed cached node number that may belong to a previous session.
        val verified = admitted.verified
        val nodeNum = verified.nodeNum
        verified.firmwareVersion?.let { currentFirmwareVersion.value = it }
        pendingRecovery = null
        firmwareRecoveryDataSource.clear()
        if (!isCurrentVerification(attempt)) return
        if (pendingError != null) {
            // A failed bootloader check after the firmware was put back is verified only to clear its recovery
            // record and bind the radio. The failed update must never dispatch the opted-in factory reset or clear
            // the node database, and its failure screen reports that the reset was not applied.
            state.value =
                pendingError.copy(
                    factoryResetNotApplied = postUpdateFactoryResetOutcome == PostUpdateFactoryResetResult.NotApplied,
                )
            if (isCurrentVerification(attempt)) errorOnceVerified = null
        } else {
            if (!factoryResetAfterVerify || dispatchPostUpdateFactoryReset(attempt, verified.session, nodeNum)) {
                state.value =
                    FirmwareUpdateState.Success(
                        wasLowSpeedTransfer,
                        deviceWasWiped = postUpdateFactoryResetOutcome == PostUpdateFactoryResetResult.Wiped,
                        verified = true,
                        factoryResetNotApplied =
                        postUpdateFactoryResetOutcome == PostUpdateFactoryResetResult.NotApplied,
                        factoryResetUnconfirmed =
                        postUpdateFactoryResetOutcome == PostUpdateFactoryResetResult.Unconfirmed,
                    )
            }
        }
    }

    private suspend fun dispatchPostUpdateFactoryReset(
        attempt: Long,
        session: RadioSessionContext,
        nodeNum: Int,
    ): Boolean {
        if (!isCurrentVerification(attempt)) return false
        // Consume the permission into an unconfirmed outcome before the dispatch so cancellation or a link loss during
        // the reset can never lead a later attempt to dispatch it again.
        postUpdateFactoryResetOutcome = PostUpdateFactoryResetResult.Unconfirmed
        val result = sendPostUpdateFactoryReset(session, nodeNum)
        if (isCurrentVerification(attempt)) postUpdateFactoryResetOutcome = result
        return isCurrentVerification(attempt)
    }

    /**
     * Waits out one flashed session's post-update handshake, returning the verified session or [VerifiedWait.Lost] when
     * the selection changes away from the flashed radio before verification completes. A dropped or replaced
     * same-address session resumes from [awaitConnectedTarget] inside the caller's single verification deadline; only a
     * selection change is terminal.
     */
    private suspend fun awaitVerifiedSession(address: String, expected: String?): VerifiedWait {
        var attempt: TargetWait = TargetWait.Reacquire
        while (attempt is TargetWait.Reacquire) {
            attempt = awaitSessionAttempt(address, expected)
        }
        return when (val value = (attempt as? TargetWait.Ready)?.value) {
            is VerifiedNode -> VerifiedWait.Verified(value)
            else -> VerifiedWait.Lost
        }
    }

    /** One settle attempt for a connected flashed session; [TargetWait.Reacquire] re-runs the whole attempt. */
    @Suppress("ReturnCount")
    private suspend fun awaitSessionAttempt(address: String, expected: String?): TargetWait {
        val connected = awaitConnectedTarget(address)
        val session =
            when (connected) {
                is TargetWait.Ready -> connected.value as RadioSessionContext
                TargetWait.Lost -> return TargetWait.Lost
                else -> return TargetWait.Reacquire
            }
        Logger.d { "Post-update check: connected, session ${session.generation}; waiting for its version report" }

        // A reconnect alone can be the old firmware still running; wait for a fresh handshake report for this exact
        // session and release, never a cached node row from the previous session.
        val identityWait =
            awaitTargetNode(address, session, nodeManager.connectionIdentity) { identity ->
                identity != null &&
                    identity.sessionGeneration == session.generation &&
                    identity.address == address &&
                    identity.nodeNum != 0 &&
                    (expected == null || identity.firmwareVersion == expected)
            }
        val identity =
            when (identityWait) {
                is TargetWait.Ready -> identityWait.value as? ConnectionIdentity ?: return TargetWait.Reacquire
                TargetWait.Lost -> return TargetWait.Lost
                else -> return TargetWait.Reacquire
            }
        Logger.d { "Post-update check: version ${identity.firmwareVersion} reported; waiting for our node" }
        // The fresh report's node number must also be the local node installed in both repository views; a cached
        // replacement identity with a matching version alone never verifies or supplies the reset target.
        val ourNode = awaitTargetNode(address, session, nodeRepository.ourNodeInfo) { it?.num == identity.nodeNum }
        if (ourNode == TargetWait.Lost) return TargetWait.Lost
        if (ourNode !is TargetWait.Ready) return TargetWait.Reacquire
        val localNode =
            awaitTargetNode(address, session, nodeRepository.myNodeInfo) {
                it?.myNodeNum == identity.nodeNum
            }
        Logger.d { "Post-update check: our node ready=${localNode is TargetWait.Ready}" }
        return when {
            localNode == TargetWait.Lost -> TargetWait.Lost

            localNode !is TargetWait.Ready -> TargetWait.Reacquire

            else ->
                when (val settled = awaitTargetOwnedFor(address, session, VERIFY_DELAY)) {
                    TargetWait.Lost -> TargetWait.Lost

                    is TargetWait.Ready ->
                        TargetWait.Ready(VerifiedNode(session, identity.nodeNum, identity.firmwareVersion))

                    else -> TargetWait.Reacquire
                }
        }
    }

    /** Waits for [target] to be the selected radio and its session to be connected; loses on selection change. */
    private suspend fun awaitConnectedTarget(target: String): TargetWait = combine(
        radioController.connectionState,
        radioController.currentDeviceAddressFlow,
        radioController.activeSession,
    ) { state, selected, session ->
        when {
            selected != target -> TargetWait.Lost

            state is ConnectionState.Connected && session != null && session.address == target ->
                TargetWait.Ready(session)

            else -> TargetWait.Waiting
        }
    }
        .first { it != TargetWait.Waiting }

    /**
     * Waits for an [source] value while [target]'s [session] still owns the selection; loses on a selection change and
     * reacquires when the same-address session drops or is replaced.
     */
    private suspend fun <T> awaitTargetNode(
        target: String,
        session: RadioSessionContext,
        source: Flow<T>,
        accept: (T) -> Boolean,
    ): TargetWait = combine(
        source,
        radioController.connectionState,
        radioController.currentDeviceAddressFlow,
        radioController.activeSession,
    ) { value, state, selected, active ->
        when {
            selected != target -> TargetWait.Lost
            active != session || state !is ConnectionState.Connected -> TargetWait.Reacquire
            accept(value) -> TargetWait.Ready(value)
            else -> TargetWait.Waiting
        }
    }
        .first { it != TargetWait.Waiting }

    /**
     * Returns [TargetWait.Ready] when [target]'s [session] stays selected and connected for [duration],
     * [TargetWait.Lost] when the selection changes, and [TargetWait.Reacquire] when the session drops or is replaced.
     */
    private suspend fun awaitTargetOwnedFor(
        target: String,
        session: RadioSessionContext,
        duration: kotlin.time.Duration,
    ): TargetWait = withTimeoutOrNull(duration) {
        combine(
            radioController.currentDeviceAddressFlow,
            radioController.activeSession,
            radioController.connectionState,
        ) { selected, active, state ->
            when {
                selected != target -> TargetWait.Lost
                active != session || state !is ConnectionState.Connected -> TargetWait.Reacquire
                else -> TargetWait.Waiting
            }
        }
            .first { it != TargetWait.Waiting }
    } ?: TargetWait.Ready()

    /**
     * Outcome of the opted-in post-update factory reset.
     *
     * [Wiped] means the reset was sent and the local node database was cleared. [NotApplied] means the reset was
     * refused or rejected without being applied. [Unconfirmed] means the dispatch or local cleanup could not be
     * confirmed, so neither a wipe nor a refusal is claimed.
     */
    private enum class PostUpdateFactoryResetResult {
        Wiped,
        NotApplied,
        Unconfirmed,
    }

    /**
     * Sends the factory reset the user opted into alongside a BLE/WiFi update, once the updated firmware is verified.
     * It runs outside the verification deadline under the caller's device-switch ownership lease, so the deadline can
     * never cancel a started reset and a user cancellation still can.
     *
     * @return the dispatch and local-clear outcome; only [PostUpdateFactoryResetResult.Wiped] claims a wipe in the
     *   Success state, [PostUpdateFactoryResetResult.NotApplied] reports a requested reset that was not applied, and
     *   [PostUpdateFactoryResetResult.Unconfirmed] leaves both claims unset.
     */
    @Suppress("ReturnCount", "TooGenericExceptionCaught")
    private suspend fun sendPostUpdateFactoryReset(
        session: RadioSessionContext,
        nodeNum: Int?,
    ): PostUpdateFactoryResetResult {
        if (nodeNum == null) {
            Logger.w { "Post-update factory reset skipped: local node number unknown after reconnect" }
            return PostUpdateFactoryResetResult.NotApplied
        }
        // The reset reboots the device and drops the transport; mark it expected before the dispatch so
        // the UI shows "restarting" instead of a surprise disconnect (same treatment as the settings
        // reset). A dispatch that did not apply the reset reboots nothing, so its window closes again
        // and a later disconnect still reads as one.
        val restartWindow = nodeRestartTracker.expectRestart()
        val result =
            try {
                radioController.factoryResetOn(session, nodeNum)
            } catch (e: CancellationException) {
                // The dispatch may already have reached the device, so its reboot can still follow; leave
                // the window open over it.
                throw e
            } catch (e: Exception) {
                Logger.e(e) { "Post-update factory reset failed" }
                return PostUpdateFactoryResetResult.Unconfirmed
            }
        if (result == AdminResult.Timeout) {
            Logger.w { "Post-update factory reset outcome unconfirmed: $result" }
            return PostUpdateFactoryResetResult.Unconfirmed
        }
        if (result !is AdminResult.Success) {
            Logger.w { "Post-update factory reset was not applied: $result" }
            restartWindow.cancel()
            return PostUpdateFactoryResetResult.NotApplied
        }
        // The reset was dispatched, so the reboot's disconnect stays expected even if the clear below
        // fails.
        return try {
            // The phone-side node DB describes a configuration that no longer exists.
            nodeRepository.clearNodeDB()
            PostUpdateFactoryResetResult.Wiped
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Logger.e(e) { "Post-update factory reset cleared the radio but not the local node database" }
            PostUpdateFactoryResetResult.Unconfirmed
        }
    }

    private fun checkBatteryLevel(): Boolean {
        val node = nodeRepository.ourNodeInfo.value ?: return true
        val level = node.batteryLevel ?: 1
        val isBatteryLow = level in 1..MIN_BATTERY_LEVEL

        if (isBatteryLow) {
            state.value = FirmwareUpdateState.Error(UiText.Resource(Res.string.firmware_update_battery_low, level))
        }
        return !isBatteryLow
    }

    /**
     * Never null: a model the catalogue lacks (or a lookup that failed offline) yields a placeholder with no
     * architecture, which the screen treats as "own file only" -- see [isUnidentified]. This is what lets self-built
     * firmware for unlisted boards be flashed, and it no longer leaves the screen hanging on "Checking" when the lookup
     * comes back empty.
     */
    private suspend fun getDeviceHardware(ourNode: MyNodeInfo): DeviceHardware {
        val nodeInfo = nodeRepository.ourNodeInfo.value
        val hwModelInt = nodeInfo?.user?.hw_model?.value
        val target = ourNode.pioEnv

        val known = hwModelInt?.let {
            safeCatching { deviceHardwareRepository.getDeviceHardwareByModel(it, target).getOrNull() }.getOrNull()
        }
        return known
            ?: DeviceHardware(
                displayName =
                nodeInfo?.user?.long_name?.takeIf { it.isNotBlank() }
                    ?: safeCatching { getStringSuspend(Res.string.firmware_update_unidentified_device) }
                        .getOrDefault("Unknown device"),
                hwModel = hwModelInt ?: 0,
                platformioTarget = target.orEmpty(),
            )
    }

    /** Lets a self-built file be flashed under any name; unlisted devices are always in this mode. */
    fun setCustomFileMode(enabled: Boolean) {
        val current = state.value as? FirmwareUpdateState.Ready ?: return
        Logger.i { "Firmware update: own-file switch ${if (enabled) "on" else "off"}" }
        state.value = current.copy(customFile = enabled)
    }

    private fun clearDeviceMetadata() {
        selectedRelease.value = null
        deviceHardware.value = null
        currentFirmwareVersion.value = null
    }
}

private sealed interface TargetWait {
    data object Waiting : TargetWait

    /** The selection moved away from the target; verification is terminal. */
    data object Lost : TargetWait

    /** The same-address session dropped or was replaced; reacquire it inside the same verification timeout. */
    data object Reacquire : TargetWait

    data class Ready(val value: Any? = null) : TargetWait
}

private sealed interface LocalFirmwareResolution {
    data class Resolved(val uri: CommonUri, val fileName: String, val temporaryArtifact: FirmwareArtifact? = null) :
        LocalFirmwareResolution

    data class Invalid(val reason: LocalFirmwareFileValidationReason, val fileName: String) : LocalFirmwareResolution
}

/**
 * For a device the catalogue could not identify, the file type decides the update path: `.bin` is an ESP32 image, any
 * other own file is treated as an nRF52 DFU package. Known hardware is left as it is.
 */
private fun DeviceHardware.forOwnFile(fileName: String?): DeviceHardware = when {
    !isUnidentified -> this
    fileName?.lowercase()?.endsWith(".bin") == true -> copy(architecture = "esp32")
    else -> copy(architecture = "nrf52")
}

private val REPORTED_VERSION = Regex("""\d+\.\d+\.\d+\.[0-9a-f]+""")

/**
 * The `firmware_version` a device reports once it runs this release (`v2.8.2.d5f1619` reports `2.8.2.d5f1619`), or null
 * when the id has no such form and verification cannot check it.
 */
internal fun FirmwareRelease.reportedVersion(): String? = id.removePrefix("v").takeIf { REPORTED_VERSION.matches(it) }

private fun shouldTryLocalFirmwareBundle(fileName: String, reason: LocalFirmwareFileValidationReason): Boolean {
    val normalizedFileName = fileName.substringAfterLast('/').substringAfterLast('\\').lowercase()
    return normalizedFileName.endsWith(".zip") &&
        when (reason) {
            LocalFirmwareFileValidationReason.RequiresOtaZip,
            LocalFirmwareFileValidationReason.RequiresBin,
            LocalFirmwareFileValidationReason.RequiresUf2,
            -> true

            LocalFirmwareFileValidationReason.MissingArchiveFirmware,
            LocalFirmwareFileValidationReason.MissingTarget,
            LocalFirmwareFileValidationReason.TargetMismatch,
            LocalFirmwareFileValidationReason.ConfirmationContextChanged,
            LocalFirmwareFileValidationReason.UnsupportedUpdateMethod,
            -> false
        }
}

/** Why a USB pass did not write, for the re-offered pick; `null` when it did. */
private fun UsbPassResult.failureMessage(): UiText? = when (this) {
    UsbPassResult.Written -> null
    is UsbPassResult.Refused -> usbMaintenanceRefusalMessage(reason)
    UsbPassResult.ImageDownloadFailed -> UiText.Resource(Res.string.firmware_update_retrieval_failed)
    UsbPassResult.CopyFailed -> UiText.Resource(Res.string.firmware_maintenance_copy_failed)
    UsbPassResult.WriteDidNotLand -> UiText.Resource(Res.string.firmware_maintenance_wrong_destination)
    UsbPassResult.CdcUnblockFailed -> UiText.Resource(Res.string.firmware_maintenance_cdc_unblock_failed)
}

private suspend fun cleanupTemporaryFiles(
    fileHandler: FirmwareFileHandler,
    tempFirmwareFile: FirmwareArtifact?,
): FirmwareArtifact? {
    safeCatching { tempFirmwareFile?.takeIf { it.isTemporary }?.let { fileHandler.deleteFile(it) } }
        .onFailure { e -> Logger.w(e) { "Failed to cleanup temp files" } }
    return null
}

/**
 * A Bluetooth device is addressed by a MAC on Android and desktop, but by an app-only identifier (a UUID) on iPhone and
 * iPad, which never see the MAC, and by a bus path on Linux. Any of them is usable: the update finds the device in its
 * update mode by scanning for it.
 */
private fun isValidBluetoothAddress(address: String?): Boolean = address != null && address.isNotBlank()

private fun isBluetoothInterfaceAddress(address: String): Boolean =
    DeviceAddress.parse(address)?.interfaceId == InterfaceId.BLUETOOTH

private fun isSerialInterfaceAddress(address: String): Boolean =
    DeviceAddress.parse(address)?.interfaceId == InterfaceId.SERIAL

private fun FirmwareReleaseRepository.getReleaseFlow(type: FirmwareReleaseType): Flow<FirmwareRelease?> = when (type) {
    FirmwareReleaseType.STABLE -> stableRelease
    FirmwareReleaseType.ALPHA -> alphaRelease
    FirmwareReleaseType.NIGHTLY -> nightlyRelease
    FirmwareReleaseType.LOCAL -> flowOf(null)
    FirmwareReleaseType.MTSW -> mtswRelease
}

/** The transport mechanism used to deliver firmware to the device, determined by the active radio connection. */
sealed class FirmwareUpdateMethod(val description: StringResource) {
    data object Usb : FirmwareUpdateMethod(Res.string.firmware_update_method_usb)

    data object EspUsb : FirmwareUpdateMethod(Res.string.firmware_update_method_esp_usb)

    data object Ble : FirmwareUpdateMethod(Res.string.firmware_update_method_ble)

    data object Wifi : FirmwareUpdateMethod(Res.string.firmware_update_method_wifi)

    data object Unknown : FirmwareUpdateMethod(Res.string.unknown)
}

private data class ReleaseInputs(
    val release: FirmwareRelease?,
    val bootloaderVersion: Int,
    val reinstall: FirmwareRelease?,
    val blePairingNeedsPin: Boolean,
)
