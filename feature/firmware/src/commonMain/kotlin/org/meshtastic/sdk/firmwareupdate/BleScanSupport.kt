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
@file:Suppress("TooManyFunctions")

package org.meshtastic.sdk.firmwareupdate

import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.withTimeoutOrNull
import org.meshtastic.sdk.LogSink
import org.meshtastic.sdk.firmwareupdate.link.FirmwareLink
import org.meshtastic.sdk.firmwareupdate.link.LinkConnection
import org.meshtastic.sdk.firmwareupdate.link.LinkPeripheral
import org.meshtastic.sdk.firmwareupdate.link.LinkState
import org.meshtastic.sdk.firmwareupdate.link.bootloaderAddress
import org.meshtastic.sdk.firmwareupdate.link.isColonMac
import org.meshtastic.sdk.firmwareupdate.link.normalizeAddress
import kotlin.time.Duration

private const val TAG = "BleScanSupport"

/**
 * Increment the last byte of a BLE MAC address by one.
 *
 * Both ESP32 (OTA) and nRF52 (DFU) devices advertise with the original MAC + 1 after rebooting into their respective
 * firmware-update modes.
 */
fun calculateMacPlusOne(macAddress: String): String = bootloaderAddress(macAddress)

/**
 * The normalized addresses a device at [address] can advertise from in update mode: its own and MAC+1. Normalizing
 * first lets a BlueZ object path or a lower-case MAC match, and lets MAC+1 be computed from it.
 */
fun updateModeAddresses(address: String): Set<String> =
    normalizeAddress(address).let { setOf(it, calculateMacPlusOne(it)) }

/** True when this device is at one of [addresses], as [updateModeAddresses] returns them. */
fun LinkPeripheral.isAtAny(addresses: Set<String>): Boolean = normalizeAddress(address) in addresses

/**
 * True when this device is a Nordic bootloader of the radio at [target], not the radio's own application, which also
 * exposes the DFU services for buttonless entry. The application advertises from [target] under its own name. The
 * bootloader advertises from MAC+1, or from [target] when it takes the bond; either way its name ends in `DFU`
 * (`AdaDFU`, `<board>_DFU`: `DEVICE_NAME` in `nRF52_Bootloader`'s `dfu_transport_ble.c` and the board makefiles).
 */
fun LinkPeripheral.isBootloaderOf(target: String): Boolean {
    val own = normalizeAddress(target)
    return if (isColonMac(own)) isBootloaderOfMacTarget(own) else isBootloaderOfPlatformIdTarget()
}

/**
 * Android, desktop: the radio's MAC is known, so the bootloader is the device at MAC+1, or at the same MAC when it took
 * the bond and its name ends in `DFU`.
 */
private fun LinkPeripheral.isBootloaderOfMacTarget(own: String): Boolean {
    val seen = normalizeAddress(address)
    return seen == calculateMacPlusOne(own) || (seen == own && hasDfuName())
}

/**
 * iPhone/iPad: a platform that identifies peripherals by a per-host id (CoreBluetooth) gives the bootloader a new id,
 * and its name may be cached or custom, so nothing tells it from another device in update mode. The scan is already
 * limited to the update service, so every result counts; with several in reach, the ranking by signal strength in
 * [scanForCandidates] decides, and the log lists them all.
 */
@Suppress("FunctionOnlyReturningConstant") // Kept as its own rule so the two platforms' rules read side by side.
private fun LinkPeripheral.isBootloaderOfPlatformIdTarget(): Boolean = true

/** One scan result for the log: a shortened address and signal strength only, no name. */
private fun LinkPeripheral.describeForLog(bootloaderShaped: Boolean): String {
    val signal = rssi.takeIf { it != Int.MIN_VALUE }?.toString() ?: "?"
    return "${address.redacted()} rssi=$signal${if (bootloaderShaped) " (bootloader-shaped)" else ""}"
}

private fun LinkPeripheral.hasDfuName(): Boolean = name?.endsWith("DFU", ignoreCase = true) == true

/**
 * True when this device may be the update-mode device of the radio at [target]: at one of [addresses] for a MAC target,
 * and any device the filtered scan found for a platform-identifier target, which the bootloader does not keep.
 */
fun LinkPeripheral.isUpdateModeCandidateOf(target: String, addresses: Set<String>): Boolean =
    if (isColonMac(target)) isAtAny(addresses) else isBootloaderOf(target)

/**
 * Scans like [scanForBleDevice] but collects every device [accept] takes instead of the first, since a platform can
 * replay a cached entry for the radio's application before the bootloader's. Candidates are ranked: [preferred] ones
 * first, then those with a signal strength, in scan order otherwise. Collecting ends with the scan, at
 * [BleScanTimings.timeout], [BleScanTimings.candidateSettle] after the first candidate, or at once on a [preferred] one
 * with a signal strength. Empty when no scan attempt found one.
 */
@Suppress("LongParameterList")
suspend fun scanForCandidates(
    link: FirmwareLink,
    log: LogSink,
    tag: String,
    serviceUuid: kotlin.uuid.Uuid,
    timings: BleScanTimings = BleScanTimings(),
    accept: (LinkPeripheral) -> Boolean,
    preferred: (LinkPeripheral) -> Boolean,
): List<LinkPeripheral> {
    repeat(timings.retryCount) { attempt ->
        log.d(TAG) { "$tag: Candidate scan attempt ${attempt + 1}/${timings.retryCount}" }
        val hits = mutableListOf<LinkPeripheral>()
        // The window is virtual-time friendly: both the scan's own bound and the settle run on the caller's scheduler.
        withTimeoutOrNull(timings.timeout) {
            coroutineScope {
                var collector: Job? = null
                var settle: Job? = null
                val scope = this
                collector = launch {
                    link.scan(timeout = timings.timeout, serviceUuid = serviceUuid).collect { d ->
                        if (accept(d) && hits.none { normalizeAddress(it.address) == normalizeAddress(d.address) }) {
                            hits += d
                            when {
                                // Nothing outranks a bootloader-shaped hit that has a signal strength.
                                preferred(d) && d.rssi != Int.MIN_VALUE -> collector?.cancel()

                                hits.size == 1 -> settle = scope.launch {
                                    delay(timings.candidateSettle)
                                    collector?.cancel()
                                }
                            }
                        }
                    }
                }
                // The settle timer is the collector's sibling, so a scan that ends on its own does not wait it out.
                collector.join()
                settle?.cancel()
            }
        }
        if (hits.isNotEmpty()) {
            log.i(TAG) {
                "$tag: ${hits.size} candidate(s), ${hits.count(preferred)} bootloader-shaped: " +
                    hits.joinToString { it.describeForLog(preferred(it)) }
            }
            return hits.sortedWith(
                compareByDescending<LinkPeripheral> { preferred(it) }.thenByDescending { it.rssi != Int.MIN_VALUE },
            )
        }
        if (attempt < timings.retryCount - 1) delay(timings.retryDelay)
    }
    return emptyList()
}

/**
 * Scan for a BLE device matching [predicate] with retry logic.
 *
 * Shared by both [BleOtaTransport] and [SecureDfuTransport][org.meshtastic.sdk.firmwareupdate.dfu.SecureDfuTransport].
 */
suspend fun scanForBleDevice(
    link: FirmwareLink,
    log: LogSink,
    tag: String,
    serviceUuid: kotlin.uuid.Uuid?,
    timings: BleScanTimings = BleScanTimings(),
    predicate: (LinkPeripheral) -> Boolean,
): LinkPeripheral? {
    val retryCount = timings.retryCount
    repeat(retryCount) { attempt ->
        log.d(TAG) { "$tag: Scan attempt ${attempt + 1}/$retryCount" }
        val foundDevices = mutableSetOf<String>()
        val device =
            link
                .scan(timeout = timings.timeout, serviceUuid = serviceUuid)
                .onEach { d ->
                    if (foundDevices.add(d.address)) {
                        log.d(TAG) { "$tag: Scan found candidate device (name=${d.name})" }
                    }
                }
                .firstOrNull(predicate)
        if (device != null) {
            log.i(TAG) { "$tag: Found target device" }
            return device
        }
        log.w(TAG) { "$tag: Target not in ${foundDevices.size} devices found" }
        if (attempt < retryCount - 1) delay(timings.retryDelay)
    }
    return null
}

/**
 * Receives a single element from this channel within [timeout], translating a [withTimeout] timeout into the
 * transport-specific exception supplied by [onTimeout] (e.g. `OtaProtocolException.Timeout` vs `DfuException.Timeout`).
 *
 * Shared by the response-wait paths of [BleOtaTransport] and
 * [SecureDfuTransport][org.meshtastic.sdk.firmwareupdate.dfu.SecureDfuTransport]. The Legacy DFU transport keeps its
 * own drain-and-filter loops (a single timeout bounds the whole drain), so it deliberately does not use this helper.
 */
suspend fun <T> Channel<T>.receiveWithin(timeout: Duration, onTimeout: () -> Throwable): T = try {
    withTimeout(timeout) { receive() }
} catch (@Suppress("SwallowedException") e: TimeoutCancellationException) {
    currentCoroutineContext().ensureActive()
    throw onTimeout()
}

/**
 * Runs [block] while a watcher waits for the BLE link to drop. If [connectionState][LinkConnection.connectionState]
 * reaches [Disconnected][LinkState.Disconnected] mid-[block], the watcher throws the result of [onDrop], cancelling
 * [block] and surfacing the drop immediately instead of blocking on a write that will never complete.
 *
 * A failure [block] throws first, before the state catches up, goes through [onFailure], which can replace it.
 *
 * Shared by the firmware-streaming paths of the Secure and Legacy DFU transports.
 */
suspend fun <T> LinkConnection.withDisconnectTripwire(
    onDrop: (LinkState) -> Throwable,
    onFailure: (Throwable) -> Throwable = { it },
    block: suspend () -> T,
): T = coroutineScope {
    val watcher = launch {
        val state = connectionState.first { it is LinkState.Disconnected }
        throw onDrop(state)
    }
    try {
        otaCatching { block() }.getOrElse { throw onFailure(it) }
    } finally {
        watcher.cancel()
    }
}
