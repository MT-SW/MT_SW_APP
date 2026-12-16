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
@file:Suppress("ReturnCount")

package org.meshtastic.sdk.firmwareupdate

import co.touchlab.kermit.Logger
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.selects.select
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import okio.ByteString
import okio.ByteString.Companion.toByteString
import org.meshtastic.core.ble.BleConnectionFactory
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.model.util.isOtaStatusNotification
import org.meshtastic.proto.AdminMessage
import org.meshtastic.proto.ClientNotification
import org.meshtastic.proto.OTAMode
import org.meshtastic.sdk.AdminResult
import org.meshtastic.sdk.LogSink
import org.meshtastic.sdk.firmwareupdate.link.FirmwareLink
import kotlin.concurrent.Volatile

private const val TAG = "Esp32OtaUpdateHandler"

private const val REBOOT_MODE_BLE = 1
private const val REBOOT_MODE_WIFI = 2

/** Chunk sizes over Bluetooth: the fast one (capped by the link's write length) first, smaller ones after a failure. */
private const val BLE_MEDIUM_CHUNK_SIZE = 128
private const val BLE_SMALL_CHUNK_SIZE = 20
private val BLE_CHUNK_SIZE_STEPS =
    listOf(BleOtaTransport.RECOMMENDED_CHUNK_SIZE, BLE_MEDIUM_CHUNK_SIZE, BLE_SMALL_CHUNK_SIZE)

// Firmware emits one of these human-readable messages via meshtastic.ClientNotification before rebooting.
// "Rebooting to BLE OTA" / "Rebooting to WiFi OTA" -> success. Any other OTA status message -> rejection.
private const val OTA_CONFIRM_PREFIX = "Rebooting to"

// A BLE target is a 6-octet MAC (e.g. AA:BB:CC:DD:EE:FF). Matching the exact MAC shape — not merely "contains a colon"
// — keeps an IPv6 WiFi target (which also has colons) from being misrouted to the BLE path.
private val MAC_ADDRESS_REGEX = Regex("([0-9A-Fa-f]{2}:){5}[0-9A-Fa-f]{2}")

// An Apple BLE identifier is a CoreBluetooth UUID, never a MAC or an IP address.
private val BLE_UUID_REGEX = Regex("[0-9A-Fa-f]{8}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{12}")

private data class TransportFactoryResolution(
    val factory: () -> UnifiedOtaProtocol,
    val readinessAlreadyWaited: Boolean,
)

interface Esp32OtaUpdateEnvironment {
    val otaPreflightTimeoutMs: Long
    val otaTransportRetryDelayMs: Long
    val wifiOtaReadinessDelayMs: Long
    val gattReleaseDelayMs: Long
    val wifiDiscoveryEnabled: Boolean

    suspend fun delay(milliseconds: Long)

    fun createBleTransport(link: FirmwareLink, address: String, dispatcher: CoroutineDispatcher): UnifiedOtaProtocol

    fun createWifiTransport(deviceIp: String): UnifiedOtaProtocol

    suspend fun discoverWifiOtaDevice(expectedIp: String, nodeNum: Int?): String?
}

class DefaultEsp32OtaUpdateEnvironment(
    private val log: LogSink,
    private val ioDispatcher: CoroutineDispatcher,
    private val timings: FirmwareUpdateTimings = FirmwareUpdateTimings(),
) : Esp32OtaUpdateEnvironment {
    override val otaPreflightTimeoutMs: Long = timings.esp32Ota.preflightTimeout.inWholeMilliseconds
    override val otaTransportRetryDelayMs: Long = timings.esp32Ota.transportRetryDelay.inWholeMilliseconds
    override val wifiOtaReadinessDelayMs: Long = timings.esp32Ota.wifiReadinessDelay.inWholeMilliseconds
    override val gattReleaseDelayMs: Long = timings.esp32Ota.gattReleaseDelay.inWholeMilliseconds
    override val wifiDiscoveryEnabled: Boolean = true

    override suspend fun delay(milliseconds: Long) {
        kotlinx.coroutines.delay(milliseconds)
    }

    override fun createBleTransport(
        link: FirmwareLink,
        address: String,
        dispatcher: CoroutineDispatcher,
    ): UnifiedOtaProtocol = BleOtaTransport(link, address, dispatcher, log, timings)

    override fun createWifiTransport(deviceIp: String): UnifiedOtaProtocol =
        createWifiOtaTransport(deviceIp, log, ioDispatcher)

    override suspend fun discoverWifiOtaDevice(expectedIp: String, nodeNum: Int?): String? =
        discoverWifiOtaDeviceOnLan(expectedIp, nodeNum, log, ioDispatcher)
}

fun isBleMacAddress(target: String): Boolean = MAC_ADDRESS_REGEX.matches(target)

/**
 * KMP handler for ESP32 firmware updates using the Unified OTA protocol. Supports both BLE and WiFi/TCP transports via
 * [UnifiedOtaProtocol]. The caller obtains the firmware image.
 */
@Suppress("TooManyFunctions", "LongParameterList")
class Esp32OtaUpdateHandler(
    private val meshLink: MeshLink,
    private val environment: Esp32OtaUpdateEnvironment,
    private val link: FirmwareLink,
    private val ioDispatcher: CoroutineDispatcher,
    private val defaultDispatcher: CoroutineDispatcher,
    private val log: LogSink,
    private val timings: FirmwareUpdateTimings = FirmwareUpdateTimings(),
    /** Opens the link to a device picked by hand, which the app is not connected to. */
    private val bleConnectionFactory: BleConnectionFactory? = null,
) {

    @Volatile private var activeLink: MeshLink = meshLink

    private var wifiTarget: Pair<String, Int?> = "" to null

    /**
     * Set once a firmware write may have reached the radio, so any later failure reports
     * [UpdateEvent.Failed.writeStarted].
     */
    private var writeStarted = false

    /** Sends [firmware] to [target]: over BLE when it is a MAC address, otherwise over WiFi. */
    suspend fun startUpdate(firmware: ByteArray, target: String, onEvent: (UpdateEvent) -> Unit) {
        writeStarted = false
        if (BLE_UUID_REGEX.matches(target)) {
            // Reported before any reboot request: reading it as a Wi-Fi address would reboot the radio into a loader
            // this target can never reach.
            onEvent(
                UpdateEvent.Failed(
                    UpdateFailure.Other(
                        "ESP32 BLE OTA needs the radio's MAC address; '$target' is an Apple BLE identifier",
                    ),
                    nothingWritten = true,
                ),
            )
            return
        }
        if (isBleMacAddress(target)) {
            startBleUpdate(firmware, target, onEvent)
        } else {
            startWifiUpdate(firmware, target, onEvent)
        }
    }

    /**
     * Sends [firmware] to a working device over Bluetooth with no connection to the app: the OTA request goes straight
     * to the device over its own link. It works only where the device has an OTA partition.
     */
    suspend fun startStandaloneUpdate(firmware: ByteArray, address: String, onEvent: (UpdateEvent) -> Unit) {
        Logger.i { "ESP32 OTA: device with no app connection, request sent straight over Bluetooth" }
        activeLink = StandaloneBleMeshLink(address, requireNotNull(bleConnectionFactory), defaultDispatcher)
        try {
            startBleUpdate(firmware, address, onEvent)
        } finally {
            safeCatching { activeLink.release() }
            activeLink = meshLink
        }
    }

    private suspend fun startBleUpdate(firmware: ByteArray, address: String, onEvent: (UpdateEvent) -> Unit) =
        performUpdate(
            firmware = firmware,
            onEvent = onEvent,
            transportFactory = {
                environment.createBleTransport(link, address, defaultDispatcher)
            },
            rebootMode = REBOOT_MODE_BLE,
            connectionAttempts = timings.esp32Ota.bleConnectAttempts,
            postConfirmReadinessDelayMs = 0L,
        )

    private suspend fun startWifiUpdate(firmware: ByteArray, deviceIp: String, onEvent: (UpdateEvent) -> Unit) =
        performUpdate(
            firmware = firmware,
            onEvent = onEvent,
            transportFactory = { environment.createWifiTransport(deviceIp) },
            rebootMode = REBOOT_MODE_WIFI,
            wifiIp = deviceIp,
            connectionAttempts = timings.esp32Ota.wifiConnectAttempts,
            postConfirmReadinessDelayMs = environment.wifiOtaReadinessDelayMs,
        )

    private suspend fun performUpdate(
        firmware: ByteArray,
        onEvent: (UpdateEvent) -> Unit,
        transportFactory: () -> UnifiedOtaProtocol,
        rebootMode: Int,
        connectionAttempts: Int,
        postConfirmReadinessDelayMs: Long,
        wifiIp: String = "",
    ) {
        // Read before the link is released, to recognise this radio's discovery broadcast later.
        val nodeNum = activeLink.nodeNum
        wifiTarget = wifiIp to nodeNum
        try {
            withContext(ioDispatcher) {
                performUpdateFlow(
                    firmware,
                    onEvent,
                    transportFactory,
                    rebootMode,
                    connectionAttempts,
                    postConfirmReadinessDelayMs,
                )
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: OtaProtocolException.HashRejected) {
            log.e(TAG, e) { "ESP32 OTA: Hash rejected by device" }
            onEvent(UpdateEvent.Failed(UpdateFailure.HashRejected))
        } catch (e: OtaProtocolException) {
            log.e(TAG, e) { "ESP32 OTA: Protocol error" }
            onEvent(UpdateEvent.Failed(UpdateFailure.Other(e.message.orEmpty()), writeStarted = writeStarted))
        } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
            log.e(TAG, e) { "ESP32 OTA: Unexpected error" }
            onEvent(UpdateEvent.Failed(UpdateFailure.Other(e.message.orEmpty()), writeStarted = writeStarted))
        } finally {
            // A refused request never releases the link, so the preflight is closed here.
            activeLink.endRequest()
        }
    }

    // Extracted from performUpdate to stay under detekt LongMethod threshold (60). Single linear OTA flow:
    // hash → preflight (subscribe + trigger + runOtaPreflight) → connect → execute.
    private suspend fun performUpdateFlow(
        firmwareBytes: ByteArray,
        onEvent: (UpdateEvent) -> Unit,
        transportFactory: () -> UnifiedOtaProtocol,
        rebootMode: Int,
        connectionAttempts: Int,
        postConfirmReadinessDelayMs: Long,
    ) {
        activeLink.prepare()
        val sha256Bytes = FirmwareHashUtil.calculateSha256Bytes(firmwareBytes)
        val sha256Hash = FirmwareHashUtil.bytesToHex(sha256Bytes)
        log.i(TAG) { "ESP32 OTA: Firmware hash: $sha256Hash (${firmwareBytes.size} bytes)" }

        val continueToOtaTransport = coroutineScope {
            // Subscribe before the request so the firmware's answer cannot arrive unobserved.
            val inbox = Channel<ClientNotification>(Channel.UNLIMITED)
            val subscription =
                launch(start = CoroutineStart.UNDISPATCHED) { activeLink.notifications.collect { inbox.send(it) } }
            var request: Job? = null
            try {
                val requestRefused = CompletableDeferred<AdminResult<Unit>>()
                request = triggerRebootOta(rebootMode, sha256Bytes, requestRefused)

                // Step 3: Preflight — wait for the firmware to confirm OTA entry BEFORE tearing down the mesh
                // transport. The mesh ACK only confirms packet delivery; it does NOT mean the device's OTA
                // loader supports the requested transport. The firmware surfaces loader-capability failures
                // as a meshtastic.ClientNotification warning ("OTA Loader does not support <mode>", etc.)
                // emitted before its scheduled reboot, so we race that signal against a bounded timeout. On
                // rejection we fail fast and leave the mesh connection intact. On timeout we preserve legacy
                // behavior by releasing the mesh transport and trying the OTA path; older firmware may be
                // silent.
                runOtaPreflight(rebootMode, inbox, requestRefused, onEvent).continueToOtaTransport
            } finally {
                request?.cancel()
                subscription.cancel()
            }
        }
        if (!continueToOtaTransport) return

        val transport =
            connectToDevice(
                transportFactory = transportFactory,
                attempts = connectionAttempts,
                rebootMode = rebootMode,
                postConfirmReadinessDelayMs = postConfirmReadinessDelayMs,
                onEvent = onEvent,
            )

        runOtaWithFallback(
            firstTransport = transport,
            transportFactory = transportFactory,
            firmwareData = firmwareBytes,
            sha256Hash = sha256Hash,
            rebootMode = rebootMode,
            connectionAttempts = connectionAttempts,
            onEvent = onEvent,
        )
    }

    /**
     * Runs the OTA sequence and, over Bluetooth, tries again with smaller chunks when a transfer fails: the fast size
     * stays the first and normal choice, the smaller ones come only after a failure, over a fresh connection. A failure
     * that more attempts cannot change (a rejected hash, a failed verification, a refused command) ends the run at
     * once. When the last step fails too, or the device cannot be reached again, the first failure is the one reported,
     * since it is the cause.
     */
    @Suppress("LongParameterList", "ThrowsCount", "TooGenericExceptionCaught")
    private suspend fun runOtaWithFallback(
        firstTransport: UnifiedOtaProtocol,
        transportFactory: () -> UnifiedOtaProtocol,
        firmwareData: ByteArray,
        sha256Hash: String,
        rebootMode: Int,
        connectionAttempts: Int,
        onEvent: (UpdateEvent) -> Unit,
    ) {
        val steps = chunkSizeSteps(rebootMode)
        var current = firstTransport
        var open = true
        var firstFailure: OtaProtocolException? = null
        try {
            for ((step, chunkSize) in steps.withIndex()) {
                try {
                    executeOtaSequence(current, firmwareData, sha256Hash, chunkSize, onEvent)
                    return
                } catch (e: OtaProtocolException) {
                    val first = firstFailure ?: e.also { firstFailure = it }
                    if (step == steps.lastIndex || !e.isWorthTryingSmaller()) throw first
                    log.w(TAG, e) {
                        "ESP32 OTA: transfer failed with chunk size $chunkSize, trying again with ${steps[step + 1]}"
                    }
                    open = false
                    closeFailedTransport(current)
                    current =
                        try {
                            runTransportConnectRetries(transportFactory, connectionAttempts, rebootMode, onEvent)
                        } catch (reconnect: CancellationException) {
                            throw reconnect
                        } catch (reconnect: Exception) {
                            log.w(TAG, reconnect) { "ESP32 OTA: no connection for the smaller chunk size" }
                            throw first
                        }
                    open = true
                }
            }
        } finally {
            if (open) current.close()
        }
    }

    /** A transport-level failure may be cured by a slower attempt; a refusal or a bad image may not. */
    private fun OtaProtocolException.isWorthTryingSmaller(): Boolean = this is OtaProtocolException.Timeout ||
        this is OtaProtocolException.TransferFailed ||
        this is OtaProtocolException.ConnectionFailed

    /** The chunk sizes to try in turn: over Bluetooth the fast one first, then smaller ones; one size otherwise. */
    private fun chunkSizeSteps(rebootMode: Int): List<Int> =
        if (rebootMode == REBOOT_MODE_BLE) BLE_CHUNK_SIZE_STEPS else listOf(WIFI_OTA_CHUNK_SIZE)

    /**
     * Sends the OTA request without waiting for its result, so the confirmation wait starts at once. A result that is
     * neither success, [AdminResult.Timeout] nor [AdminResult.NodeUnreachable] completes [requestRefused].
     */
    private fun CoroutineScope.triggerRebootOta(
        mode: Int,
        hash: ByteArray?,
        requestRefused: CompletableDeferred<AdminResult<Unit>>,
    ): Job {
        log.i(TAG) { "ESP32 OTA: Triggering reboot OTA mode $mode with hash" }
        val event =
            AdminMessage.OTAEvent.Builder()
                .also { wb ->
                    wb.reboot_ota_mode = OTAMode.fromValue(mode) ?: OTAMode.NO_REBOOT_OTA
                    wb.ota_hash = hash?.toByteString() ?: ByteString.EMPTY
                }
                .build()
        return launch {
            when (val result = activeLink.requestOta(event)) {
                is AdminResult.Success -> Unit

                // A radio that reboots may never acknowledge, or report itself unreachable while it does, so only its
                // notification or the preflight bound decides.
                is AdminResult.Timeout,
                is AdminResult.NodeUnreachable,
                -> log.w(TAG) { "ESP32 OTA: OTA request was not acknowledged ($result)" }

                else -> requestRefused.complete(result)
            }
        }
    }

    /** Disconnect the mesh service BLE connection to free up the GATT for OTA. */
    private suspend fun disconnectMeshService() {
        log.i(TAG) { "ESP32 OTA: Disconnecting mesh service for OTA" }
        activeLink.release()
    }

    private suspend fun connectToDevice(
        transportFactory: () -> UnifiedOtaProtocol,
        attempts: Int,
        rebootMode: Int,
        postConfirmReadinessDelayMs: Long,
        onEvent: (UpdateEvent) -> Unit,
    ): UnifiedOtaProtocol {
        onEvent(UpdateEvent.WaitingForReboot)

        val resolution = resolvePostConfirmTransportFactory(rebootMode, transportFactory, onEvent)
        waitForPostConfirmReadiness(rebootMode, postConfirmReadinessDelayMs, resolution.readinessAlreadyWaited)

        return runTransportConnectRetries(resolution.factory, attempts, rebootMode, onEvent)
    }

    private suspend fun resolvePostConfirmTransportFactory(
        rebootMode: Int,
        transportFactory: () -> UnifiedOtaProtocol,
        onEvent: (UpdateEvent) -> Unit,
    ): TransportFactoryResolution {
        // In WiFi mode the device may have picked up a different DHCP lease after rebooting into the OTA loader. Listen
        // for the loader's UDP discovery broadcast and, if one arrives, redirect the TCP transport at the discovered
        // IP.
        if (rebootMode != REBOOT_MODE_WIFI || !environment.wifiDiscoveryEnabled) {
            return TransportFactoryResolution(factory = transportFactory, readinessAlreadyWaited = false)
        }

        onEvent(UpdateEvent.SearchingDevice)
        val discoveredIp = environment.discoverWifiOtaDevice(wifiTarget.first, wifiTarget.second)
        val factory: () -> UnifiedOtaProtocol =
            if (discoveredIp != null) {
                val discoveredFactory: () -> UnifiedOtaProtocol = { environment.createWifiTransport(discoveredIp) }
                log.i(TAG) { "ESP32 OTA: Using UDP-discovered OTA device for TCP transport" }
                discoveredFactory
            } else {
                log.i(TAG) { "ESP32 OTA: No UDP discovery broadcast received; falling back to configured device IP" }
                transportFactory
            }
        // Only treat the readiness window as already-spent when discovery actually resolved a device — its bounded
        // listening window covers the loader's reboot+DHCP+TCP-server bring-up. On a null result (timeout / bind
        // failure) the device has not yet been heard from, so the caller's 8 s readiness margin still applies.
        return TransportFactoryResolution(factory = factory, readinessAlreadyWaited = discoveredIp != null)
    }

    private suspend fun waitForPostConfirmReadiness(rebootMode: Int, delayMs: Long, readinessAlreadyWaited: Boolean) {
        if (delayMs <= 0L || readinessAlreadyWaited) return
        log.i(TAG) { "ESP32 OTA: Waiting ${delayMs}ms for ${otaModeName(rebootMode)} OTA service" }
        environment.delay(delayMs)
    }

    private suspend fun runTransportConnectRetries(
        transportFactory: () -> UnifiedOtaProtocol,
        attempts: Int,
        rebootMode: Int,
        onEvent: (UpdateEvent) -> Unit,
    ): UnifiedOtaProtocol {
        var connectedTransport: UnifiedOtaProtocol? = null
        val result =
            retryWithDelay(
                attempts = attempts,
                retryDelayMillis = environment.otaTransportRetryDelayMs,
                onAttempt = { i -> onEvent(UpdateEvent.Connecting(i, attempts)) },
            ) {
                val transport = transportFactory()
                val connectResult = connectTransportAttempt(transport, rebootMode)
                connectResult.onSuccess { connectedTransport = transport }
            }

        result.getOrElse { cause -> throw postConfirmConnectionFailed(rebootMode, attempts, cause) }
        return connectedTransport ?: throw postConfirmConnectionFailed(rebootMode, attempts, null)
    }

    @Suppress("SuspendFunSwallowedCancellation") // cancellation closes the attempt's transport, then is rethrown
    private suspend fun connectTransportAttempt(transport: UnifiedOtaProtocol, rebootMode: Int): Result<Unit> {
        val connectResult =
            try {
                transport.connect()
            } catch (e: CancellationException) {
                closeFailedTransport(transport)
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                Result.failure(e)
            }

        val error = connectResult.exceptionOrNull() ?: return connectResult
        if (error is CancellationException) {
            closeFailedTransport(transport)
            throw error
        }
        log.w(TAG, error) {
            "ESP32 OTA: ${otaModeName(rebootMode)} connection attempt failed; closing transport before retry"
        }
        closeFailedTransport(transport)
        return Result.failure(error)
    }

    @Suppress("SuspendFunSwallowedCancellation") // the close runs under NonCancellable, so no cancellation reaches it
    private suspend fun closeFailedTransport(transport: UnifiedOtaProtocol) {
        withContext(NonCancellable) {
            try {
                transport.close()
            } catch (@Suppress("TooGenericExceptionCaught") e: Throwable) {
                log.w(TAG, e) { "ESP32 OTA: Failed to close failed transport attempt" }
            }
        }
    }

    private fun postConfirmConnectionFailed(
        rebootMode: Int,
        attempts: Int,
        cause: Throwable?,
    ): OtaProtocolException.ConnectionFailed {
        val modeName = otaModeName(rebootMode)
        return OtaProtocolException.ConnectionFailed(
            "Device confirmed $modeName OTA mode, but the OTA service was not reachable after $attempts attempts. " +
                connectionRecoveryHint(rebootMode),
            cause,
        )
    }

    private fun connectionRecoveryHint(rebootMode: Int): String = when (rebootMode) {
        REBOOT_MODE_WIFI -> "Make sure the phone and device are on the same network and try again."
        REBOOT_MODE_BLE -> "Keep the device nearby and try again."
        else -> "Try again."
    }

    @Suppress("LongMethod")
    private suspend fun executeOtaSequence(
        transport: UnifiedOtaProtocol,
        firmwareData: ByteArray,
        sha256Hash: String,
        chunkSize: Int,
        onEvent: (UpdateEvent) -> Unit,
    ) {
        val fileSize = firmwareData.size.toLong()
        // Start OTA handshake
        onEvent(UpdateEvent.StartingOta)
        transport
            .startOta(sizeBytes = fileSize, sha256Hash = sha256Hash) { status ->
                when (status) {
                    OtaHandshakeStatus.Erasing -> {
                        onEvent(UpdateEvent.Erasing)
                    }
                }
            }
            .getOrThrow()

        // Stream firmware data
        onEvent(UpdateEvent.Streaming(UploadImage.Application, lowSpeed = false))
        // Set before the first write: a chunk can reach the radio even when its acknowledgment is lost.
        writeStarted = true
        transport
            .streamFirmware(
                data = firmwareData,
                chunkSize = chunkSize,
                onProgress = { progress -> onEvent(UpdateEvent.Progress(progress, firmwareData.size)) },
            )
            .getOrThrow()
        log.i(TAG) { "ESP32 OTA: Firmware stream completed" }

        onEvent(UpdateEvent.Completed(lowSpeed = false))
    }

    /**
     * Outcome of waiting for the device to confirm OTA entry after [triggerRebootOta]. The firmware emits a single
     * [org.meshtastic.proto.ClientNotification] before its scheduled reboot covering all cases: success ("Rebooting to
     * <BLE|WiFi> OTA") or rejection (any other OTA status message — partition missing, loader incompatible, switch
     * failed). Older firmware may be silent, which falls back to the previous disconnect/reconnect path.
     */
    private sealed interface OtaPreflightResult {
        val continueToOtaTransport: Boolean

        /** Firmware confirmed it is rebooting into the OTA loader. */
        data object Confirmed : OtaPreflightResult {
            override val continueToOtaTransport = true
        }

        /** Firmware rejected the OTA request; [message] is the verbatim rejection reason. */
        data class Rejected(val message: String) : OtaPreflightResult {
            override val continueToOtaTransport = false
        }

        /** No ClientNotification arrived within the bound; continue with the legacy fixed-delay path. */
        data object LegacyFallback : OtaPreflightResult {
            override val continueToOtaTransport = true
        }
    }

    /**
     * Run the OTA preflight gate. On [OtaPreflightResult.Confirmed] this releases the mesh transport (with the GATT
     * release delay) and returns Confirmed. On rejection it emits [UpdateEvent.Failed] and returns the failure result
     * so the caller can abort while preserving the cleanup artifact and mesh transport. On legacy fallback it releases
     * the mesh transport and continues to the OTA connection attempts just as older app versions did.
     */
    private suspend fun runOtaPreflight(
        rebootMode: Int,
        notifications: ReceiveChannel<ClientNotification>,
        requestRefused: CompletableDeferred<AdminResult<Unit>>,
        onEvent: (UpdateEvent) -> Unit,
    ): OtaPreflightResult = when (
        val preflight =
            awaitOtaConfirmation(environment.otaPreflightTimeoutMs, rebootMode, notifications, requestRefused)
    ) {
        is OtaPreflightResult.Confirmed -> {
            log.i(TAG) { "ESP32 OTA: Preflight confirmed; releasing mesh transport for OTA" }
            releaseMeshTransportForOta()
            preflight
        }

        is OtaPreflightResult.Rejected -> {
            log.w(TAG) { "ESP32 OTA: Firmware rejected OTA entry (${preflight.message}); mesh transport preserved" }
            onEvent(UpdateEvent.Failed(UpdateFailure.DeviceRefused(preflight.message)))
            preflight
        }

        is OtaPreflightResult.LegacyFallback -> {
            log.w(TAG) {
                "ESP32 OTA: No firmware confirmation within ${environment.otaPreflightTimeoutMs}ms; " +
                    "using legacy OTA reconnect"
            }
            releaseMeshTransportForOta()
            preflight
        }
    }

    private suspend fun releaseMeshTransportForOta() {
        disconnectMeshService()
        // Give BLE stack time to fully release the GATT connection.
        environment.delay(environment.gattReleaseDelayMs)
    }

    /**
     * Race the firmware's OTA-entry ClientNotification against [timeoutMs]. [notifications] is subscribed by the caller
     * BEFORE the OTA trigger is sent, so only the response to this request can match.
     */
    private suspend fun awaitOtaConfirmation(
        timeoutMs: Long,
        rebootMode: Int,
        notifications: ReceiveChannel<ClientNotification>,
        requestRefused: CompletableDeferred<AdminResult<Unit>>,
    ): OtaPreflightResult {
        val modeName = otaModeName(rebootMode)
        var refused: AdminResult<Unit>? = null
        val matched =
            withTimeoutOrNull(timeoutMs) {
                var match: ClientNotification? = null
                while (match == null && refused == null) {
                    select<Unit> {
                        notifications.onReceive { if (it.isOtaStatusNotification()) match = it }
                        requestRefused.onAwait { refused = it }
                    }
                }
                match
            }
        refused?.let {
            return OtaPreflightResult.Rejected("The radio did not accept the OTA request ($it)")
        }
        matched ?: return OtaPreflightResult.LegacyFallback

        return when {
            // Defense-in-depth: require both the canonical "Rebooting to" prefix AND the requested mode name in the
            // message. Firmware is consistent today, but this guards against a future firmware bug that acks the wrong
            // mode — a wrong-mode confirmation would route the host to a transport the device did not enter.
            matched.message.startsWith(OTA_CONFIRM_PREFIX, ignoreCase = true) &&
                matched.message.contains(modeName, ignoreCase = true) -> {
                log.i(TAG) { "ESP32 OTA: Firmware confirmed $modeName OTA entry: ${matched.message}" }
                OtaPreflightResult.Confirmed
            }

            else -> OtaPreflightResult.Rejected(matched.message)
        }
    }

    // Matched against the firmware's ClientNotification text ("Rebooting to WiFi OTA"), so the
    // spelling must stay the firmware's — never "Wi-Fi".
    private fun otaModeName(rebootMode: Int): String = when (rebootMode) {
        REBOOT_MODE_BLE -> "BLE"
        REBOOT_MODE_WIFI -> "WiFi"
        else -> rebootMode.toString()
    }
}
