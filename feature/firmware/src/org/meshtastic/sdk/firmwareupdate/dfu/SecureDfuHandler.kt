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
@file:Suppress("AbstractClassCanBeInterface", "TooManyFunctions")

package org.meshtastic.sdk.firmwareupdate.dfu

import co.touchlab.kermit.Logger
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import org.meshtastic.core.repository.DfuReport
import org.meshtastic.core.repository.DfuTuning
import org.meshtastic.core.repository.FirmwareDfuPrefs
import org.meshtastic.core.repository.InMemoryFirmwareDfuPrefs
import org.meshtastic.feature.firmware.parsePlainBootloaderVersion
import org.meshtastic.sdk.LogSink
import org.meshtastic.sdk.firmwareupdate.BleScanTimings
import org.meshtastic.sdk.firmwareupdate.DfuSessionTimings
import org.meshtastic.sdk.firmwareupdate.FirmwareUpdateTimings
import org.meshtastic.sdk.firmwareupdate.MeshLink
import org.meshtastic.sdk.firmwareupdate.SecureDfuTimings
import org.meshtastic.sdk.firmwareupdate.UpdateEvent
import org.meshtastic.sdk.firmwareupdate.UpdateFailure
import org.meshtastic.sdk.firmwareupdate.UploadImage
import org.meshtastic.sdk.firmwareupdate.e
import org.meshtastic.sdk.firmwareupdate.i
import org.meshtastic.sdk.firmwareupdate.isBootloaderOf
import org.meshtastic.sdk.firmwareupdate.isUpdateModeCandidateOf
import org.meshtastic.sdk.firmwareupdate.link.FirmwareLink
import org.meshtastic.sdk.firmwareupdate.link.FirmwareScanStartException
import org.meshtastic.sdk.firmwareupdate.link.LinkPeripheral
import org.meshtastic.sdk.firmwareupdate.retryWithDelay
import org.meshtastic.sdk.firmwareupdate.scanForCandidates
import org.meshtastic.sdk.firmwareupdate.toFailedEvent
import org.meshtastic.sdk.firmwareupdate.updateModeAddresses
import org.meshtastic.sdk.firmwareupdate.w
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds
import kotlin.time.TimeSource
import kotlin.uuid.Uuid

private const val TAG = "SecureDfuHandler"

/**
 * Real upload attempts a confirmed Legacy primary is allowed before declaring failure. Legacy DFU has no resume, so a
 * failed upload requires a whole fresh session (new transport + reconnect + re-handshake). Stale-session cleanup cycles
 * do NOT consume this budget (see [MAX_LEGACY_STALE_RESETS]).
 */
const val LEGACY_SESSION_ATTEMPTS = 3

/**
 * Maximum number of stale-session cleanup cycles a Legacy run will perform. A [LegacyDfuException.StaleSessionReset]
 * surfaces when the bootloader rejects START_DFU with INVALID_STATE (a half-finished previous session is wedged in the
 * bootloader). The cleanup connects a fresh transport, RESETs, and waits for the bootloader to reboot into a clean OTA
 * session. This budget is separate from [LEGACY_SESSION_ATTEMPTS] so a run that legitimately needs to reset-prime more
 * than once (e.g. a mid-stream drop that left the bootloader wedged twice in a row) is not punished by losing an upload
 * attempt for a cleanup that did not actually try to upload.
 */
const val MAX_LEGACY_STALE_RESETS = 2

/** How many times the radio is asked to enter its bootloader before an unseen one is tried blind. */
private const val DETECT_ROUNDS = 9
private val WAIT_FOR_DEVICE = 10.minutes

/** Limited probe/fallback budget for inconclusive detection or alternate-protocol attempts. */
const val LIMITED_SESSION_ATTEMPTS = 1

/**
 * Two-stage session budget.
 *
 * [preEngagementAttempts] limits speculative connection attempts before the selected DFU service has been confirmed.
 * [engagedAttempts] applies after a connection to that protocol's DFU service succeeds. Engagement means the selected
 * protocol's DFU service was connected to; it does not by itself universally prevent fallback (see
 * [DfuFallbackCoordinator] for the fallback policy). Secure always carries [preEngagementAttempts] == [engagedAttempts]
 * so engagement never expands its budget.
 */
data class DfuAttemptBudget(val preEngagementAttempts: Int, val engagedAttempts: Int) {
    init {
        require(preEngagementAttempts in 1..engagedAttempts) {
            "preEngagementAttempts ($preEngagementAttempts) must be in 1..engagedAttempts ($engagedAttempts)"
        }
    }
}

/**
 * Transport-dispatch key: which [DfuUploadTransport] implementation ([SecureDfuTransport] or [LegacyDfuTransport]) to
 * use, and therefore which DFU service UUID its scan/connect is filtering on.
 */
enum class DfuProtocolKind {
    SECURE,
    LEGACY,
}

/**
 * Outcome of bootloader service detection. Unlike [DfuProtocolKind] (which is the transport-dispatch key), this type
 * keeps the "neither service observed" case representable instead of silently coercing it to one protocol.
 */
sealed class BootloaderDetection {
    /** Legacy DFU service (`1530`) was observed in the advertisement. Treat the bootloader as Legacy DFU. */
    data object LegacyObserved : BootloaderDetection()

    /** Secure DFU service (`FE59`) was observed in the advertisement. Treat the bootloader as Secure DFU. */
    data object SecureObserved : BootloaderDetection()

    /**
     * Neither DFU service was conclusively observed inside the detection window. Causes of an inconclusive scan include
     * advertisement-interval timing, Android scan duty-cycling, OS-level advertisement cache, and the bootloader not
     * having resumed advertising yet after the buttonless reboot.
     */
    data object Unknown : BootloaderDetection()
}

sealed class DfuUploadResult {
    data object Success : DfuUploadResult()

    data class Failure(val error: Throwable, val protocolEngaged: Boolean) : DfuUploadResult()
}

/**
 * Owns fallback ordering and retry budget policy. Whether an alternate protocol is tried after a primary failure
 * depends on the [detection] outcome and engagement state — see [shouldTryAlternateAfterFailure].
 */
class DfuFallbackCoordinator(
    private val detection: BootloaderDetection,
    private val log: LogSink,
    private val timings: DfuSessionTimings = DfuSessionTimings(),
) {

    suspend fun execute(uploadWithRetry: suspend (DfuProtocolKind, DfuAttemptBudget) -> DfuUploadResult) {
        val orderedProtocols = detection.orderedProtocols()
        log.i(TAG) { "DFU: detection=$detection → protocols=$orderedProtocols" }

        var primaryError: Throwable? = null
        for ((index, protocol) in orderedProtocols.withIndex()) {
            val isPrimary = index == 0
            val hasAlternateProtocol = index < orderedProtocols.lastIndex
            val budget = budgetFor(protocol, isPrimary)
            if (isPrimary) {
                log.i(TAG) {
                    "DFU: primary protocol=$protocol " +
                        "(upload attempts pre=${budget.preEngagementAttempts}, engaged=${budget.engagedAttempts})"
                }
            } else {
                log.w(TAG) { "DFU: trying alternate protocol=$protocol (detection=$detection, budget=$budget)" }
            }

            when (val result = uploadWithRetry(protocol, budget)) {
                DfuUploadResult.Success -> return

                is DfuUploadResult.Failure -> {
                    if (isPrimary) {
                        primaryError = result.error
                    }
                    if (!hasAlternateProtocol || !shouldTryAlternateAfterFailure(isPrimary, result.protocolEngaged)) {
                        throw primaryError.withSuppressedAlternate(result.error)
                    }
                    log.w(TAG) {
                        "DFU: $protocol failed; trying alternate protocol (detection=$detection, " +
                            "protocolEngaged=${result.protocolEngaged}): ${result.error::class.simpleName}"
                    }
                }
            }
        }
        error("DFU fallback exhausted with non-empty protocol list (detection=$detection)")
    }

    /**
     * The ordered list of protocols to attempt for this detection outcome. The first element is the primary; the second
     * is the alternate. Whether the alternate is reached depends on [shouldTryAlternateAfterFailure], not ordering.
     */
    private fun BootloaderDetection.orderedProtocols(): List<DfuProtocolKind> = when (this) {
        BootloaderDetection.LegacyObserved -> listOf(DfuProtocolKind.LEGACY, DfuProtocolKind.SECURE)
        BootloaderDetection.SecureObserved -> listOf(DfuProtocolKind.SECURE, DfuProtocolKind.LEGACY)
        BootloaderDetection.Unknown -> listOf(DfuProtocolKind.LEGACY, DfuProtocolKind.SECURE)
    }

    /**
     * Two-stage upload-attempt budget for the given protocol in this detection context.
     * - Confirmed Legacy primary ([BootloaderDetection.LegacyObserved]): full [LEGACY_SESSION_ATTEMPTS] (3) budget
     *   before AND after engagement — the protocol was conclusively observed.
     * - Unknown Legacy primary: [LIMITED_SESSION_ATTEMPTS] (1) pre-engagement probe so Secure fallback stays timely,
     *   promoted to [LEGACY_SESSION_ATTEMPTS] (3) once Legacy engages and is conclusively identified.
     * - Legacy alternate (e.g. SecureObserved → Legacy fallback): same Unknown-style two-stage budget — pre-engagement
     *   probe of 1, full Legacy budget of 3 once engaged.
     * - Secure: 1/1 — never expanded by engagement, since the Secure recovery path is single-shot.
     */
    private fun budgetFor(protocol: DfuProtocolKind, isPrimary: Boolean): DfuAttemptBudget = when {
        protocol == DfuProtocolKind.SECURE ->
            DfuAttemptBudget(
                preEngagementAttempts = timings.secureSessionAttempts,
                engagedAttempts = timings.secureSessionAttempts,
            )

        protocol == DfuProtocolKind.LEGACY && isPrimary && detection == BootloaderDetection.LegacyObserved ->
            DfuAttemptBudget(
                preEngagementAttempts = timings.legacySessionAttempts,
                engagedAttempts = timings.legacySessionAttempts,
            )

        // Unknown Legacy primary and Legacy alternate: speculative probe that promotes on engagement.
        else ->
            DfuAttemptBudget(
                preEngagementAttempts = timings.limitedSessionAttempts,
                engagedAttempts = timings.legacySessionAttempts,
            )
    }

    private fun shouldTryAlternateAfterFailure(isPrimary: Boolean, protocolEngaged: Boolean): Boolean {
        if (!isPrimary) return false
        return when (detection) {
            // Unknown detection: Legacy is tried first, Secure fallback only if Legacy fails before engagement.
            BootloaderDetection.Unknown -> !protocolEngaged

            // Conclusive detection: a pre-engagement failure of the observed protocol does NOT immediately try the
            // opposite protocol. Alternate fallback is retained only after engagement failure — insurance against a
            // stale or misleading conclusive detection.
            BootloaderDetection.LegacyObserved,
            BootloaderDetection.SecureObserved,
            -> protocolEngaged
        }
    }

    private fun Throwable?.withSuppressedAlternate(alternateError: Throwable): Throwable {
        val primary = this ?: return alternateError
        if (primary !== alternateError) {
            primary.addSuppressed(alternateError)
        }
        return primary
    }
}

/** These timings with the user's attempts, retry delay and scan time; the default choices leave them unchanged. */
fun DfuSessionTimings.tunedBy(tuning: DfuTuning): DfuSessionTimings {
    val defaults = DfuTuning()
    return DfuSessionTimings(
        gattReleaseDelay = gattReleaseDelay,
        rebootWait = if (tuning.rebootSeconds == defaults.rebootSeconds) rebootWait else tuning.rebootSeconds.seconds,
        connectAttempts = connectAttempts,
        connectRetryDelay = connectRetryDelay,
        detectScanTimeout =
        if (tuning.scanSeconds == defaults.scanSeconds) detectScanTimeout else tuning.scanSeconds.seconds,
        sessionRetryDelay =
        if (tuning.retryDelaySeconds == defaults.retryDelaySeconds) {
            sessionRetryDelay
        } else {
            tuning.retryDelaySeconds.seconds
        },
        resetPrimeRebootWait = resetPrimeRebootWait,
        bootloaderSwapTimeout = bootloaderSwapTimeout,
        bootloaderSwapFirstScanDelay = bootloaderSwapFirstScanDelay,
        preStartBudget = preStartBudget,
        legacySessionAttempts = if (tuning.attempts == defaults.attempts) legacySessionAttempts else tuning.attempts,
        limitedSessionAttempts = limitedSessionAttempts,
        maxLegacyStaleResets = maxLegacyStaleResets,
        // Secure DFU resumes where it stopped; it gets more sessions only when the user asked for more attempts.
        secureSessionAttempts = if (tuning.attempts == defaults.attempts) secureSessionAttempts else tuning.attempts,
    )
}

/** Below this signal (dBm), measured in update mode, the update starts carefully. */
private const val WEAK_DFU_RSSI = -80
private const val MAX_SLOW_LEVEL = 3
private const val MILLIS_PER_SECOND = 1000L
private const val PERCENT = 100f

/** All timings with the user's choices applied; the default choices leave them unchanged. */
private fun FirmwareUpdateTimings.tunedBy(tuning: DfuTuning): FirmwareUpdateTimings = FirmwareUpdateTimings(
    scan = scan,
    dfu = dfu,
    secureDfu =
    if (tuning.dataDelayMillis == DfuTuning().dataDelayMillis) {
        secureDfu
    } else {
        SecureDfuTimings(
            buttonlessResponseTimeout = secureDfu.buttonlessResponseTimeout,
            triggerTimeout = secureDfu.triggerTimeout,
            retryDelay = secureDfu.retryDelay,
            firstChunkDelay = tuning.dataDelayMillis.milliseconds,
            objectRetryCount = secureDfu.objectRetryCount,
        )
    },
    legacyDfu = legacyDfu,
    dfuSession = dfuSession.tunedBy(tuning),
    bleOta = bleOta,
    esp32Ota = esp32Ota,
)

/** The DFU service UUID this protocol scans for, for diagnostic logging. Mirrors the transport's own scan filter. */
private fun DfuProtocolKind.serviceUuid(): Uuid = when (this) {
    DfuProtocolKind.LEGACY -> LegacyDfuUuids.SERVICE
    DfuProtocolKind.SECURE -> SecureDfuUuids.SERVICE
}

/**
 * The event for a [DfuUploadPhase] reported by the transport during the firmware transfer. PREPARING is a silent wait
 * the user would otherwise read as a hang, so it is its own phase rather than an "Uploading 0%" that never moves.
 */
fun dfuUploadPhaseEvent(phase: DfuUploadPhase, image: UploadImage, lowSpeed: Boolean): UpdateEvent = when (phase) {
    DfuUploadPhase.PREPARING -> UpdateEvent.PreparingFlash

    DfuUploadPhase.STARTED,
    DfuUploadPhase.STREAMING,
    -> UpdateEvent.Streaming(image, lowSpeed)
}

/** A failure after which cleanup sends no RESET: the session is stale or the link already dropped. */
private val Throwable?.skipsAbort: Boolean
    get() = this is LegacyDfuException.StaleSessionReset || this is LegacyDfuException.MidStreamDisconnect

/**
 * Cleanup policy for a DFU upload session's transport. Extracted from [SecureDfuHandler.runUploadSession]'s finally
 * block so the skip-abort / always-close contract can be tested directly.
 *
 * Semantics:
 * - Executes in [NonCancellable] so close always runs even if the caller was cancelled.
 * - Skips [DfuUploadTransport.abort] after a completed session — nothing to abort.
 * - Skips [DfuUploadTransport.abort] after a [LegacyDfuException.StaleSessionReset] — some Legacy variants become
 *   unresponsive after INVALID_STATE, so the same-connection RESET may block or be ineffective; the fresh-connection
 *   reset-prime path owns recovery.
 * - Skips [DfuUploadTransport.abort] after a [LegacyDfuException.MidStreamDisconnect] — the link has already dropped,
 *   so there is no live connection over which to deliver an abort.
 * - Attempts [DfuUploadTransport.abort] after a [DfuException.ConnectionFailed] — [DfuException.ConnectionFailed] is
 *   produced by [connectWithRetry] for any exhausted connection or setup failure, including cases where a GATT
 *   connection was established but a subsequent step (e.g. unsupported bootloader version, profile setup) failed. A
 *   usable connection may still exist, so the bounded best-effort abort is attempted before close.
 * - Otherwise calls [DfuUploadTransport.abort], then [DfuUploadTransport.close] in a nested finally.
 * - [DfuUploadTransport.abort]'s own cancellation/Error propagation contract is preserved: the [NonCancellable] context
 *   prevents the outer coroutine cancellation from interrupting close, but an [Error] thrown by abort still propagates
 *   after close runs.
 *
 * @return False only when an abort was sent and its write failed, so the device never got it.
 */
suspend fun cleanupDfuSessionTransport(
    transport: DfuUploadTransport,
    completed: Boolean,
    sessionFailure: Throwable?,
): Boolean = withContext(NonCancellable) {
    val skipAbort = sessionFailure.skipsAbort
    try {
        completed || skipAbort || transport.abort()
    } finally {
        transport.close()
    }
}

/**
 * Per-run hooks on [SecureDfuHandler]'s upload session.
 *
 * @property beforeUpload Runs on the connected transport before anything is written; throwing
 *   [DfuException.BootloaderRefused] ends the run instead of retrying it.
 * @property reportSuccess False when the caller has more to do after this upload and reports the outcome itself.
 */
data class UploadSessionOptions(
    val beforeUpload: (suspend (DfuUploadTransport) -> Unit)? = null,
    val reportSuccess: Boolean = true,
    val image: UploadImage = UploadImage.Application,
)

/**
 * Refuses [asset] unless the bootloader's DIS names the board's `BLEDIS_MODEL` (or the stock bootloader that board
 * ships with) and the SoftDevice the package carries. A missing field refuses too: an app linked for the other
 * SoftDevice does not boot, and a bootloader for other hardware is recoverable only over SWD.
 */
fun requireBootloaderMatches(identity: BootloaderIdentity, asset: BootloaderTarget) {
    val expectedSoftDevice = asset.softDevice
    if (asset.forced) {
        Logger.w { "Bootloader chosen by hand: package for ${asset.bleModel}, the board reports ${identity.model}" }
        // A different SoftDevice still refuses, whenever the board says which one it has.
        if (identity.softDevice == null || identity.softDevice == expectedSoftDevice) return
    }
    if (identity.model !in asset.acceptedModels || identity.softDevice != expectedSoftDevice) {
        throw DfuException.BootloaderMismatch(identity, asset.bleModel, expectedSoftDevice)
    }
}

/**
 * Refuses [asset] when the bootloader already runs its own build at the package's version or newer. Another board's
 * stock build is never current, whatever its version.
 */
@Suppress("ReturnCount")
fun requireBootloaderOutdated(identity: BootloaderIdentity, asset: BootloaderTarget) {
    if (asset.chosen) return
    val installed = identity.version ?: return
    val packaged = asset.plainVersion ?: return
    if (identity.model == asset.bleModel && installed >= packaged) {
        throw DfuException.BootloaderAlreadyCurrent(installed.toString())
    }
}

/**
 * Why the bootloader [reported] after the swap does not count as [asset] installed, or null when it reports the
 * package's own build at the package's version.
 */
fun postSwapFailure(reported: BootloaderIdentity?, asset: BootloaderTarget): UpdateFailure? {
    val version = reported?.version
    val model = reported?.model
    // An own file or an old-style tag has no version to compare: the bootloader only has to answer.
    if (asset.chosen && parsePlainBootloaderVersion(asset.version) == null) {
        return if (model == null) UpdateFailure.BootloaderUnverified else null
    }
    return when {
        version == null || model == null -> UpdateFailure.BootloaderUnverified
        model != asset.bleModel -> UpdateFailure.BootloaderNotUpgraded("$model $version", asset.version)
        version.toString() != asset.version -> UpdateFailure.BootloaderNotUpgraded(version.toString(), asset.version)
        else -> null
    }
}

private suspend fun readIdentity(transport: DfuUploadTransport): BootloaderIdentity =
    (transport as? LegacyDfuTransport)?.readBootloaderIdentity() ?: BootloaderIdentity(null, null)

/**
 * Unbinds the mesh link and sends the buttonless DFU trigger, then gives the device time to reboot into its bootloader.
 * The trigger always uses [SecureDfuTransport]: it speaks both the Secure (FE59) and Legacy (1530) buttonless triggers.
 * A failed trigger is not fatal, since the device may already be in DFU mode. The caller waits out the reboot.
 *
 * @return The pre-START budget, which starts once the device has been asked to leave its application.
 */
private suspend fun enterDfuMode(
    log: LogSink,
    target: String,
    meshLink: MeshLink,
    link: FirmwareLink,
    defaultDispatcher: CoroutineDispatcher,
    timings: FirmwareUpdateTimings,
    run: DfuRun,
    onEvent: (UpdateEvent) -> Unit,
    releaseAppLink: Boolean = true,
): PreStartBudget {
    onEvent(UpdateEvent.EnablingDfu)
    // A device picked by hand has no link to the app: whatever the app is connected to stays as it is.
    if (releaseAppLink) {
        meshLink.release()
        delay(timings.dfuSession.gattReleaseDelay)
    }
    val triggerTransport = SecureDfuTransport(link, target, defaultDispatcher, log, timings)
    try {
        triggerTransport
            .triggerButtonlessDfu()
            .onSuccess {
                run.triggerAccepted = true
                run.triggerFailure = triggerTransport.triggerWriteFailure
            }
            .onFailure { e ->
                run.triggerFailure = e
                log.w(TAG, e) { "DFU: buttonless trigger failed; device may already be in DFU mode" }
            }
    } finally {
        withContext(NonCancellable) { triggerTransport.close() }
    }
    return PreStartBudget(timings.dfuSession.preStartBudget)
}

/** What one [SecureDfuHandler.update] run has done so far, for what a cancel or a failure owes the device. */
private class DfuRun {
    var detection: BootloaderDetection? = null

    /** An upload session connected; from then on its own cleanup sends the RESET. */
    var bootloaderConnected = false

    /**
     * A session ended without sending the RESET (a stale session or a dropped link) and no later RESET has gone out, so
     * a cancel before the next session connects must still send one.
     */
    var resetOwed = false

    /** A cancel must send the RESET itself: a bootloader may be waiting and no session is left to send it. */
    val owesCancelReset: Boolean
        get() = (triggerAccepted || bootloaderSeen) && (!bootloaderConnected || resetOwed)

    /** A firmware transfer began, so the device may be left without an application. */
    var writeStarted = false

    /**
     * The trigger reached the running firmware: it connected and nothing failed. A write that never ACKs counts, since
     * a radio that reboots never sends the ACK, so a stale bond that blocked the write looks the same.
     */
    var triggerAccepted = false

    /** The trigger's error: why it failed, or the write error a link drop made count as the reboot. */
    var triggerFailure: Throwable? = null

    /** The bootloader detection resolved, handed to every later session; also records applications it turned away. */
    val locator = DfuLocator()

    /** The radio's own application advertised a DFU service where a bootloader was expected. */
    var applicationSeen: Boolean
        get() = locator.applicationSeen
        set(value) {
            locator.applicationSeen = value
        }

    /** A session's connect failed for a reason other than finding no bootloader, such as a refused connection. */
    var connectFailedOtherwise = false

    /** A session's scan found the bootloader, even if the start budget then cut its connect short. */
    var sessionFoundBootloader = false

    /** A bootloader was seen in detection or by a session, or a session connected to it. */
    val bootloaderSeen: Boolean
        get() =
            (
                (detection == BootloaderDetection.LegacyObserved || detection == BootloaderDetection.SecureObserved) &&
                    !applicationSeen
                ) || sessionFoundBootloader || bootloaderConnected

    /** No bootloader was ever seen: the trigger landed with none showing, or the radio's own application answered. */
    val notInUpdateMode: Boolean
        get() = neverInUpdateMode || (applicationSeen && !bootloaderSeen)

    /**
     * The radio may be waiting in its bootloader: one was seen, or the trigger landed and it is not known to be
     * missing.
     */
    fun maybeInLoader(notInUpdateMode: Boolean): Boolean = bootloaderSeen || (triggerAccepted && !notInUpdateMode)

    /** Took the trigger, but no bootloader was seen in detection or by any session. */
    val neverInUpdateMode: Boolean
        get() =
            triggerAccepted &&
                detection == BootloaderDetection.Unknown &&
                !bootloaderConnected &&
                !connectFailedOtherwise &&
                !sessionFoundBootloader
}

/** Connects [transport] and sends RESET, then closes it; false when it did not connect or the RESET write failed. */
private suspend fun sendBootloaderReset(
    log: LogSink,
    transport: DfuUploadTransport,
    protocol: DfuProtocolKind,
): Boolean {
    try {
        return transport
            .connectToDfuMode()
            .onFailure { log.w(TAG, it) { "DFU: reset connect via $protocol failed: ${it.message}" } }
            .map { transport.abort() }
            .getOrDefault(false)
            .also { log.i(TAG) { "DFU: RESET via $protocol sent=$it; disconnecting" } }
    } finally {
        withContext(NonCancellable) { transport.close() }
    }
}

/**
 * Resets a bootloader no session has connected to, giving each protocol [timeout]. Legacy is tried first unless
 * detection saw Secure, then Secure unless detection saw Legacy.
 */
private suspend fun returnToApplication(
    log: LogSink,
    detection: BootloaderDetection?,
    timeout: Duration,
    reset: suspend (DfuProtocolKind) -> Boolean,
) {
    val protocols =
        when (detection) {
            BootloaderDetection.LegacyObserved -> listOf(DfuProtocolKind.LEGACY)

            BootloaderDetection.SecureObserved -> listOf(DfuProtocolKind.SECURE)

            BootloaderDetection.Unknown,
            null,
            -> listOf(DfuProtocolKind.LEGACY, DfuProtocolKind.SECURE)
        }
    log.i(TAG) { "DFU: cancelled before a session connected; resetting the bootloader via $protocols" }
    val resetVia = protocols.firstOrNull { withTimeoutOrNull(timeout) { reset(it) } == true }
    log.i(TAG) { "DFU: cancel reset ${resetVia?.let { "sent via $it" } ?: "not sent"}" }
}

private fun DfuUploadResult.throwOnFailure() {
    if (this is DfuUploadResult.Failure) throw error
}

/**
 * Updates nRF52 devices over BLE from a package the caller has already obtained.
 *
 * Despite its historical name, this handler now drives **both** Nordic Secure DFU (service `FE59`) and Nordic Legacy
 * DFU / Adafruit `BLEDfu` (service `1530`). After triggering the buttonless reboot it sniffs which DFU service the
 * bootloader exposes and dispatches to the matching [DfuUploadTransport] implementation.
 */
class SecureDfuHandler(
    private val meshLink: MeshLink,
    private val link: FirmwareLink,
    private val ioDispatcher: CoroutineDispatcher,
    private val defaultDispatcher: CoroutineDispatcher,
    private val log: LogSink,
    private val timings: FirmwareUpdateTimings = FirmwareUpdateTimings(),
    private val dfuPrefs: FirmwareDfuPrefs = InMemoryFirmwareDfuPrefs(),
    private val library: NordicDfuLibrary = UnavailableNordicDfuLibrary,
) {
    // The user's choices, read once per update; updates are serialised by the radio operation lock.
    private var tuning = DfuTuning()
    private var sessionTimings = timings.dfuSession
    private var runTimings = timings
    private var signal: Int? = null
    private var slowLevel = 0
    private var drops = 0
    private var bytesPerSecond = 0

    /** True when the user chose Nordic's library and this platform has it. */
    val usesLibrary: Boolean
        get() = library.isAvailable && dfuPrefs.tuning.value.useNordic

    /** Installs the package at [zipUri] with Nordic's library, which enters update mode and retries by itself. */
    suspend fun updateWithLibrary(zipUri: String, size: Int, target: String, onEvent: (UpdateEvent) -> Unit) {
        val choice = dfuPrefs.tuning.value
        Logger.i { "Nordic DFU: start, settings $choice" }
        dfuPrefs.setReport(null)
        val started = TimeSource.Monotonic.markNow()
        var speed = 0
        var streaming = false
        try {
            meshLink.release()
            delay(timings.dfuSession.gattReleaseDelay)
            library.flash(NordicDfuRequest(zipUri, target, choice)).collect { event ->
                when (event) {
                    NordicDfuEvent.Connecting -> onEvent(UpdateEvent.Connecting(1, choice.attempts))

                    NordicDfuEvent.EnteringDfu -> onEvent(UpdateEvent.EnablingDfu)

                    is NordicDfuEvent.Progress -> {
                        if (!streaming) onEvent(UpdateEvent.Streaming(UploadImage.Application, lowSpeed = false))
                        streaming = true
                        speed = event.bytesPerSecond
                        onEvent(UpdateEvent.Progress(event.percent / PERCENT, size))
                    }

                    NordicDfuEvent.Validating -> onEvent(UpdateEvent.Validating)

                    NordicDfuEvent.Completed -> {
                        val seconds = started.elapsedNow().inWholeSeconds.toInt()
                        Logger.i { "Nordic DFU: done in $seconds s, $speed B/s" }
                        dfuPrefs.setReport(DfuReport(seconds, speed, 0, null))
                        onEvent(UpdateEvent.Completed(lowSpeed = false))
                    }

                    is NordicDfuEvent.Failed -> {
                        Logger.w { "Nordic DFU: failed: ${event.message}" }
                        onEvent(UpdateEvent.Failed(UpdateFailure.Other(event.message)))
                    }
                }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
            Logger.e(e) { "Nordic DFU: failed" }
            onEvent(e.toFailedEvent())
        }
    }

    /** Installs [job] on the radio at [target]. */
    @Suppress("LongMethod")
    suspend fun update(
        job: DfuJob,
        target: String,
        alreadyInUpdateMode: Boolean = false,
        releaseAppLink: Boolean = true,
        onEvent: (UpdateEvent) -> Unit,
    ) {
        tuning = dfuPrefs.tuning.value
        runTimings = timings.tunedBy(tuning)
        sessionTimings = runTimings.dfuSession
        Logger.i { "DFU: settings $tuning" }
        signal = null
        slowLevel = 0
        drops = 0
        bytesPerSecond = 0
        dfuPrefs.setReport(null)
        val started = TimeSource.Monotonic.markNow()
        val run = DfuRun()
        try {
            withContext(ioDispatcher) {
                // A device found in its update mode has no application to trigger: nothing to send, nothing to wait
                // for.
                var preStart =
                    if (alreadyInUpdateMode) {
                        Logger.i { "DFU: the device is already in its update mode, no trigger sent" }
                        PreStartBudget(sessionTimings.preStartBudget)
                    } else {
                        enterDfuMode(
                            log,
                            target,
                            meshLink,
                            link,
                            defaultDispatcher,
                            runTimings,
                            run,
                            onEvent,
                            releaseAppLink,
                        )
                    }
                if (!alreadyInUpdateMode) delay(sessionTimings.rebootWait)
                var detection = detectBootloaderProtocol(target, run, onEvent)
                // The radio may have missed the trigger or come up late: send it again and look again.
                var round = 1
                while (
                    job !is DfuJob.BootloaderUpgrade &&
                    !alreadyInUpdateMode &&
                    detection == BootloaderDetection.Unknown &&
                    round < DETECT_ROUNDS
                ) {
                    round++
                    Logger.w { "DFU: bootloader not seen, triggering and scanning again ($round/$DETECT_ROUNDS)" }
                    onEvent(UpdateEvent.RetryScheduled(round, DETECT_ROUNDS))
                    enterDfuMode(
                        log,
                        target,
                        meshLink,
                        link,
                        defaultDispatcher,
                        runTimings,
                        run,
                        onEvent,
                        releaseAppLink,
                    )
                    delay(sessionTimings.rebootWait)
                    detection = detectBootloaderProtocol(target, run, onEvent)
                }
                val mayWait = job !is DfuJob.BootloaderUpgrade && tuning.waitForDevice
                if (mayWait && detection == BootloaderDetection.Unknown) {
                    detection = waitForBootloader(target, run, onEvent)
                    // The wait must not eat the time allowed before START.
                    preStart = PreStartBudget(sessionTimings.preStartBudget)
                }
                run.detection = detection
                // A failed trigger leaves the radio in its application unless a bootloader is already advertising.
                if (!run.triggerAccepted && detection == BootloaderDetection.Unknown) {
                    throw DfuException.NoBootloaderAfterFailedTrigger(run.triggerFailure)
                }
                when (job) {
                    is DfuJob.Application -> runApplication(detection, job.pkg, target, preStart, run, onEvent)
                    is DfuJob.BootloaderUpgrade -> runBootloaderUpgrade(detection, job, target, preStart, run, onEvent)
                    is DfuJob.Erase -> runErase(detection, job, target, preStart, run, onEvent)
                }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
            log.e(TAG, e) { if (job is DfuJob.BootloaderUpgrade) "Bootloader DFU: failed" else "DFU: update failed" }
            val notInUpdateMode = job !is DfuJob.BootloaderUpgrade && run.notInUpdateMode
            // On BlueZ a good trigger's write also fails as the link drops, so with no bootloader ever seen the write
            // error is reported beside the session error, not instead of it.
            val writeFailure = run.triggerFailure?.takeIf { notInUpdateMode && run.triggerAccepted }
            val reported = writeFailure?.let { DfuException.NoBootloaderAfterTriggerWriteFailed(it, e) } ?: e
            onEvent(
                reported.toFailedEvent(
                    writeStarted = run.writeStarted,
                    triggered = run.maybeInLoader(notInUpdateMode),
                    notInUpdateMode = notInUpdateMode,
                ),
            )
        } finally {
            // Before a session connects there is no cleanup to send the RESET, so a cancel would leave the device
            // waiting out its bootloader's own timeout.
            if (!currentCoroutineContext().isActive && run.owesCancelReset) {
                withContext(NonCancellable) {
                    returnToApplication(log, run.detection, sessionTimings.cancelResetTimeout) {
                        sendBootloaderReset(log, createTransport(it, target, locator = run.locator), it)
                    }
                }
            }
        }
        publishReport(started.elapsedNow())
    }

    /** Scans again and again, for at most [WAIT_FOR_DEVICE], until the device shows up in update mode. */
    private suspend fun waitForBootloader(
        target: String,
        run: DfuRun,
        onEvent: (UpdateEvent) -> Unit,
    ): BootloaderDetection {
        Logger.i { "DFU: waiting for the device to show up, up to $WAIT_FOR_DEVICE" }
        val deadline = TimeSource.Monotonic.markNow() + WAIT_FOR_DEVICE
        var detection: BootloaderDetection = BootloaderDetection.Unknown
        while (detection == BootloaderDetection.Unknown && deadline.hasNotPassedNow()) {
            detection = detectBootloaderProtocol(target, run, onEvent)
        }
        Logger.i { "DFU: waiting ended, result=$detection" }
        return detection
    }

    private fun publishReport(elapsed: Duration) {
        val report = DfuReport(elapsed.inWholeSeconds.toInt(), bytesPerSecond, drops, signal)
        Logger.i { "DFU: summary $report" }
        dfuPrefs.setReport(report)
    }

    /** Remembers the signal the bootloader was seen with, before anything is sent. */
    private fun measured(rssi: Int?) {
        signal = rssi
        val weak = rssi != null && rssi < WEAK_DFU_RSSI
        if (weak && tuning.adaptive) slowLevel = 1
        Logger.i { "DFU: bootloader signal $rssi dBm, weak=$weak, slow level $slowLevel" }
    }

    @Suppress("LongParameterList")
    private suspend fun runApplication(
        detection: BootloaderDetection,
        pkg: DfuZipPackage,
        target: String,
        preStart: PreStartBudget,
        run: DfuRun,
        onEvent: (UpdateEvent) -> Unit,
    ) {
        log.i(TAG) { "DFU: Bootloader detection = $detection" }

        // The bond is never removed here. Bootloaders before 2.6.3 read the firmware's peer data at the wrong offsets
        // and advertise openly at address+1 (meshtastic/nRF52_Bootloader#115); from 2.6.3 a bootloader that takes the
        // bond advertises at the radio's own address. Both addresses are matched.

        // Legacy DFU has no resume, so a confirmed Legacy session is retried whole (fresh transport +
        // reconnect + re-handshake), mirroring Nordic's DFU library ("the Legacy DFU will start again"). A
        // stock bootloader that leaves the first session's control-point handshake unanswered often responds
        // after a clean reconnect. Secure DFU resumes in place, so it runs a single session.
        // DfuFallbackCoordinator resolves the detection into an ordered protocol list; whether the alternate
        // is tried depends on detection-specific engagement rules (shouldTryAlternateAfterFailure).
        DfuFallbackCoordinator(detection, log, sessionTimings).execute { protocol, budget ->
            runDfuUploadWithRetry(protocol, target, pkg, budget, preStart, run, onEvent)
        }
    }

    /**
     * Installs [job]'s bootloader package over Legacy DFU, waits out the bootloader's own swap, then reinstalls the
     * application, which staging the new images erased. Nothing is written unless the bootloader's DIS reports the
     * board and SoftDevice the package was built for.
     */
    @Suppress("LongMethod", "ThrowsCount", "LongParameterList")
    private suspend fun runBootloaderUpgrade(
        detection: BootloaderDetection,
        job: DfuJob.BootloaderUpgrade,
        target: String,
        preStart: PreStartBudget,
        run: DfuRun,
        onEvent: (UpdateEvent) -> Unit,
    ) {
        if (detection == BootloaderDetection.SecureObserved) {
            // Nothing was written; reset it back to its application instead of leaving it in DFU mode. If the
            // reset could not be sent the board may still be in its bootloader, so the failure keeps its
            // record.
            if (!resetStaleBootloader(DfuProtocolKind.SECURE, target, preStart)) {
                throw DfuException.TransferFailed(
                    "Bootloader speaks Secure DFU and could not be reset back to its application",
                )
            }
            throw DfuException.BootloaderNotLegacy()
        }
        val budget = DfuAttemptBudget(sessionTimings.legacySessionAttempts, sessionTimings.legacySessionAttempts)
        runDfuUploadWithRetry(
            protocol = DfuProtocolKind.LEGACY,
            target = target,
            pkg = job.images.bootloader,
            budget = budget,
            preStart = preStart,
            run = run,
            onEvent = onEvent,
            session =
            UploadSessionOptions(
                beforeUpload = { transport ->
                    val identity = readIdentity(transport)
                    requireBootloaderMatches(identity, job.target)
                    requireBootloaderOutdated(identity, job.target)
                },
                reportSuccess = false,
                image = UploadImage.Bootloader,
            ),
        )
            .throwOnFailure()

        onEvent(UpdateEvent.BootloaderInstalling)
        if (!awaitBootloaderAfterSwap(target, run.locator)) throw DfuException.BootloaderSwapTimeout()

        var after: BootloaderIdentity? = null
        var lowSpeed = false
        runDfuUploadWithRetry(
            protocol = DfuProtocolKind.LEGACY,
            target = target,
            pkg = job.images.application,
            budget = budget,
            preStart = PreStartBudget(sessionTimings.preStartBudget),
            run = run,
            // The bootloader version, and with it the pace, is known only once the transfer starts.
            onEvent = { event ->
                if (event is UpdateEvent.Streaming) lowSpeed = event.lowSpeed
                onEvent(event)
            },
            session =
            UploadSessionOptions(
                beforeUpload = { transport ->
                    after = readIdentity(transport)
                },
                reportSuccess = false,
                image = UploadImage.ApplicationAfterBootloader,
            ),
        )
            .throwOnFailure()

        val reported = after
        log.i(TAG) { "Bootloader DFU: after upgrade the bootloader reports $reported" }
        val failure = postSwapFailure(reported, job.target)
        if (failure == null) {
            onEvent(UpdateEvent.Completed(lowSpeed))
        } else {
            onEvent(UpdateEvent.Failed(failure, writeStarted = true, firmwareReinstalled = true))
        }
    }

    /**
     * Sends the eraser, waits for the device to come back in its update mode and then sends the application, if the job
     * has one. Without one the device stays in the update mode with no firmware.
     */
    @Suppress("LongParameterList", "ThrowsCount")
    private suspend fun runErase(
        detection: BootloaderDetection,
        job: DfuJob.Erase,
        target: String,
        preStart: PreStartBudget,
        run: DfuRun,
        onEvent: (UpdateEvent) -> Unit,
    ) {
        if (detection == BootloaderDetection.SecureObserved) {
            if (!resetStaleBootloader(DfuProtocolKind.SECURE, target, preStart)) {
                throw DfuException.TransferFailed(
                    "Bootloader speaks Secure DFU and could not be reset back to its application",
                )
            }
            throw DfuException.BootloaderNotLegacy()
        }
        val reportedSoftDevice = probeSoftDevice(target)
        val softDevice = reportedSoftDevice ?: job.softDeviceHint
        val eraser = softDevice?.let { job.erasers[it] }
        Logger.i {
            "Erase: SoftDevice reported=$reportedSoftDevice, from the list=${job.softDeviceHint}, " +
                "eraser found=${eraser != null}, firmware follows=${job.application != null}"
        }
        if (eraser == null) {
            // Nothing was written, so the device goes back to its application.
            resetStaleBootloader(DfuProtocolKind.LEGACY, target, preStart)
            throw DfuException.TransferFailed("No eraser for SoftDevice $softDevice")
        }
        val budget = DfuAttemptBudget(sessionTimings.legacySessionAttempts, sessionTimings.legacySessionAttempts)
        runDfuUploadWithRetry(
            protocol = DfuProtocolKind.LEGACY,
            target = target,
            pkg = eraser,
            budget = budget,
            preStart = preStart,
            run = run,
            onEvent = onEvent,
            session =
            UploadSessionOptions(
                reportSuccess = false,
                image = UploadImage.Eraser,
            ),
        )
            .throwOnFailure()

        onEvent(UpdateEvent.Erasing)
        if (!awaitBootloaderAfterSwap(target, run.locator)) {
            throw DfuException.TransferFailed("No update mode after the erase")
        }
        Logger.i { "Erase: the device is back in its update mode" }

        val application = job.application
        if (application == null) {
            onEvent(UpdateEvent.Completed(lowSpeed = false))
            return
        }
        runDfuUploadWithRetry(
            protocol = DfuProtocolKind.LEGACY,
            target = target,
            pkg = application,
            budget = budget,
            preStart = PreStartBudget(sessionTimings.preStartBudget),
            run = run,
            onEvent = onEvent,
            session = UploadSessionOptions(image = UploadImage.ApplicationAfterErase),
        )
            .throwOnFailure()
    }

    /** Asks the bootloader which SoftDevice it runs, on a connection of its own; null when it cannot be read. */
    private suspend fun probeSoftDevice(target: String): String? {
        val transport = createTransport(DfuProtocolKind.LEGACY, target)
        val softDevice =
            try {
                if (transport.connectToDfuMode().isSuccess) readIdentity(transport).softDevice else null
            } finally {
                withContext(NonCancellable) { transport.close() }
            }
        delay(sessionTimings.sessionRetryDelay)
        return softDevice
    }

    /**
     * Scans for the Legacy DFU service at [target] or MAC+1 until the bootloader re-advertises after activating a new
     * SoftDevice and bootloader. It copies both images into place before it advertises again, which takes minutes.
     */
    private suspend fun awaitBootloaderAfterSwap(target: String, locator: DfuLocator): Boolean {
        val deadline = TimeSource.Monotonic.markNow() + sessionTimings.bootloaderSwapTimeout
        delay(sessionTimings.bootloaderSwapFirstScanDelay)
        while (deadline.hasNotPassedNow()) {
            val hit =
                scanForBleDeviceTolerant(
                    tag = "Bootloader DFU swap",
                    serviceUuid = LegacyDfuUuids.SERVICE,
                    target = target,
                    predicate = { it.isBootloaderOf(target) },
                )
            if (hit != null) {
                locator.resolved(hit, LegacyDfuUuids.SERVICE)
                return true
            }
        }
        return false
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    /**
     * Detect which DFU service the bootloader advertises by scanning first for the Legacy (`1530`) service UUID. If
     * Legacy is observed, return immediately; otherwise scan for the Secure (`FE59`) service UUID. The scans run
     * sequentially because BLE scan is a shared OS resource and parallel scans are unreliable across Android versions.
     *
     * Returns a [BootloaderDetection] that keeps the inconclusive case (`Unknown`) *representable* instead of silently
     * coercing a missed Legacy scan into a Secure-DFU verdict. The fallback coordinator resolves a detection into an
     * ordered list of protocols to attempt, so a `Unknown` result no longer locks the handler into a single transport —
     * both protocols are tried (Legacy first) before the update is declared failed. `Unknown` means neither service was
     * observed in the detection windows.
     */
    private suspend fun detectBootloaderProtocol(
        target: String,
        run: DfuRun,
        onEvent: (UpdateEvent) -> Unit,
    ): BootloaderDetection {
        onEvent(UpdateEvent.WaitingForReboot)
        log.i(TAG) { "DFU: detect — predicate matches original MAC and MAC+1" }
        // The application exposes the DFU services too, and a platform may replay its cached entry before the
        // bootloader's. A hit counts only if it is a bootloader; the application at the radio's own address is recorded
        // and ignored.
        val targetAddresses = updateModeAddresses(target)
        val isBootloader: (LinkPeripheral) -> Boolean = { peripheral ->
            when {
                !peripheral.isUpdateModeCandidateOf(target, targetAddresses) -> false

                run.triggerAccepted || peripheral.isBootloaderOf(target) -> true

                else -> {
                    run.applicationSeen = true
                    false
                }
            }
        }

        log.i(TAG) { "DFU: detect — scanning for Legacy DFU service (${LegacyDfuUuids.SERVICE})" }
        val legacyHit =
            scanForBleDeviceTolerant(
                tag = "DFU detect (legacy)",
                serviceUuid = LegacyDfuUuids.SERVICE,
                target = target,
                predicate = isBootloader,
            )

        if (legacyHit != null) {
            measured(legacyHit.rssi.takeIf { it != Int.MIN_VALUE })
            run.locator.resolved(legacyHit, LegacyDfuUuids.SERVICE)
            log.i(TAG) {
                "DFU: detect — Legacy service observed; skipping Secure DFU scan (Legacy wins per orderedProtocols)"
            }
            return BootloaderDetection.LegacyObserved
        }

        log.i(TAG) { "DFU: detect — scanning for Secure DFU service (${SecureDfuUuids.SERVICE})" }
        val secureHit =
            scanForBleDeviceTolerant(
                tag = "DFU detect (secure)",
                serviceUuid = SecureDfuUuids.SERVICE,
                target = target,
                predicate = isBootloader,
            )

        secureHit?.let { measured(it.rssi.takeIf { value -> value != Int.MIN_VALUE }) }
        secureHit?.let { run.locator.resolved(it, SecureDfuUuids.SERVICE) }
        val detection = if (secureHit != null) BootloaderDetection.SecureObserved else BootloaderDetection.Unknown
        log.i(TAG) { "DFU: detect — secureHit=${secureHit != null}, result=$detection" }
        return detection
    }

    /**
     * [scanForBleDevice] with `retryCount = 1`, `timeout = detectScanTimeout` — detection's fixed shape — but tolerant
     * of Android's BLE scan-start quota: with no internal retry budget of its own, a throttled scan here would
     * otherwise propagate straight out of [detectBootloaderProtocol] and abort the whole DFU attempt before a single
     * reconnect attempt ran. Waits the reported cooldown (or the same detect timeout, if the failure carried none) and
     * tries once more; if that also can't start a scan, returns null so detection degrades to
     * [BootloaderDetection.Unknown] rather than crashing — the fallback coordinator still tries both protocols from
     * there, now via [retryWithDelay]'s own scan-start-aware backoff.
     */
    private suspend fun scanForBleDeviceTolerant(
        tag: String,
        serviceUuid: Uuid,
        target: String,
        predicate: (LinkPeripheral) -> Boolean,
    ): LinkPeripheral? {
        repeat(2) { pass ->
            try {
                val candidates =
                    scanForCandidates(
                        link = link,
                        log = log,
                        tag = tag,
                        serviceUuid = serviceUuid,
                        timings =
                        BleScanTimings(
                            retryCount = 1,
                            retryDelay = Duration.ZERO,
                            timeout = sessionTimings.detectScanTimeout,
                        ),
                        accept = predicate,
                        preferred = { it.isBootloaderOf(target) },
                    )
                return candidates.firstOrNull()
            } catch (e: FirmwareScanStartException) {
                log.w(TAG, e) { "$tag: scan could not start (${e.reason}), pass ${pass + 1}/2" }
                if (pass == 0) delay(e.retryAfter ?: sessionTimings.detectScanTimeout)
            }
        }
        return null
    }

    /**
     * Run the connect + init + firmware upload, retrying within the [DfuFallbackCoordinator] budget. Delegates the
     * bounded retry logic to [runDfuRetryLoop] (testable without bringing up the full BLE stack); the lambdas here
     * supply the real [runUploadSession] and [resetStaleBootloader] implementations.
     */
    @Suppress("LongParameterList")
    private suspend fun runDfuUploadWithRetry(
        protocol: DfuProtocolKind,
        target: String,
        pkg: DfuZipPackage,
        budget: DfuAttemptBudget,
        preStart: PreStartBudget,
        run: DfuRun,
        onEvent: (UpdateEvent) -> Unit,
        session: UploadSessionOptions = UploadSessionOptions(),
    ): DfuUploadResult = runDfuRetryLoop(
        log = log,
        protocol = protocol,
        budget = budget,
        maxStaleResets = sessionTimings.maxLegacyStaleResets,
        runUploadSession = { profile ->
            runUploadSession(protocol, target, pkg, profile, preStart, run, onEvent, session)
        },
        resetStaleBootloader = { resetStaleBootloader(protocol, target, preStart, run) },
        interAttemptDelay = { delay(sessionTimings.sessionRetryDelay * if (tuning.adaptive) 1 + slowLevel else 1) },
        onRetryScheduled = { next, total -> onEvent(UpdateEvent.RetryScheduled(next, total)) },
    )

    private fun createTransport(
        protocol: DfuProtocolKind,
        target: String,
        legacyProfile: LegacyDfuStreamProfile = LegacyDfuStreamProfile.NORMAL,
        image: DfuImage = DfuImage.Application,
        locator: DfuLocator? = null,
    ): DfuUploadTransport =
        createTransport(protocol, target, legacyProfile, image, tuning.slowedDown(slowLevel), locator)

    private fun createTransport(
        protocol: DfuProtocolKind,
        target: String,
        legacyProfile: LegacyDfuStreamProfile,
        image: DfuImage,
        choice: DfuTuning,
        locator: DfuLocator? = null,
    ): DfuUploadTransport = when (protocol) {
        // Legacy transport receives the selected stream profile; default NORMAL keeps prior behavior for any caller
        // that does not pass an explicit profile (e.g. reset-prime, which is a control-point operation only).
        DfuProtocolKind.LEGACY ->
            LegacyDfuTransport(
                link,
                target,
                defaultDispatcher,
                legacyProfile,
                image,
                log,
                runTimings,
                receiptIntervalLimit = choice.receiptInterval,
                forceSmallPackets = choice.smallPackets,
                startDelayMillis = choice.startDelayMillis,
                locator = locator,
            )

        DfuProtocolKind.SECURE ->
            SecureDfuTransport(
                link,
                target,
                defaultDispatcher,
                log,
                runTimings,
                receiptIntervalChoice = choice.receiptInterval,
                forceSmallPackets = choice.smallPackets,
                locator = locator,
            )
    }

    /**
     * Reboot a bootloader wedged in a stale DFU session. Connects a fresh transport (which is responsive before any
     * START) and issues RESET (0x06) via the bounded [DfuUploadTransport.abort], then closes the connection and waits
     * for the configured [DfuSessionTimings.resetPrimeRebootWait] reboot/re-advertisement interval. Operational
     * [Exception]s during abort are best-effort (swallowed by [DfuUploadTransport.abort]); structured-concurrency
     * cancellation and [Error] subtypes propagate per the abort contract.
     */
    private suspend fun resetStaleBootloader(
        protocol: DfuProtocolKind,
        target: String,
        preStart: PreStartBudget,
        run: DfuRun? = null,
    ): Boolean {
        var resetSent = false
        log.i(TAG) { "DFU: reset-priming stale bootloader before retry" }
        preStart.bounded {
            resetSent = sendBootloaderReset(log, createTransport(protocol, target, locator = run?.locator), protocol)
        }
        if (resetSent) run?.resetOwed = false
        delay(sessionTimings.resetPrimeRebootWait)
        return resetSent
    }

    /** A single connect + init-packet + firmware-upload session over a fresh transport; always cleans up. */
    @Suppress("LongParameterList", "CyclomaticComplexMethod", "ThrowsCount")
    private suspend fun runUploadSession(
        protocol: DfuProtocolKind,
        target: String,
        pkg: DfuZipPackage,
        legacyProfile: LegacyDfuStreamProfile,
        preStart: PreStartBudget,
        run: DfuRun,
        onEvent: (UpdateEvent) -> Unit,
        session: UploadSessionOptions = UploadSessionOptions(),
    ): DfuUploadResult {
        val transport: DfuUploadTransport =
            createTransport(protocol, target, legacyProfile, pkg.image, locator = run.locator)
        var completed = false
        var protocolEngaged = false
        var sessionFailure: Throwable? = null
        var cleanedUp = false
        try {
            try {
                preStart.bounded { connectWithRetry(transport, protocol, run, onEvent) }
            } finally {
                if (transport.bootloaderFound) run.sessionFoundBootloader = true
            }
            protocolEngaged = true
            run.bootloaderConnected = true
            run.resetOwed = false
            session.beforeUpload?.let { check -> preStart.bounded { check(transport) } }

            onEvent(UpdateEvent.StartingDfu)
            log.i(TAG) {
                "DFU: Sending init packet (${pkg.initPacket.size} bytes) and firmware " +
                    "(${pkg.firmware.size} bytes) via $protocol"
            }
            transport.transferInitPacket(pkg.initPacket).getOrThrow()

            onEvent(UpdateEvent.Streaming(session.image, transport.isLowSpeedTransfer, signal))
            val streamStarted = TimeSource.Monotonic.markNow()

            val firmwareSize = pkg.firmware.size
            run.writeStarted = true
            transport
                .transferFirmware(
                    pkg.firmware,
                    onPhase = { phase ->
                        // PREPARING is reported just before START is sent, after the DIS read spent more of the budget.
                        if (phase == DfuUploadPhase.PREPARING) preStart.check() else preStart.markStarted()
                        onEvent(dfuUploadPhaseEvent(phase, session.image, transport.isLowSpeedTransfer))
                    },
                ) { progress ->
                    // Secure DFU reports no phases; its first progress callback comes after the bootloader accepted
                    // the start.
                    preStart.markStarted()
                    onEvent(UpdateEvent.Progress(progress, firmwareSize))
                }
                .getOrThrow()

            onEvent(UpdateEvent.Validating)
            val millis = streamStarted.elapsedNow().inWholeMilliseconds.coerceAtLeast(1)
            bytesPerSecond = (firmwareSize * MILLIS_PER_SECOND / millis).toInt()

            completed = true
            if (session.reportSuccess) {
                onEvent(UpdateEvent.Completed(transport.isLowSpeedTransfer))
            }
            return DfuUploadResult.Success
        } catch (e: CancellationException) {
            throw e
        } catch (e: DfuException.BootloaderRefused) {
            // Nothing was written; cleanup's RESET returns the board to its application. A retry would read the same.
            sessionFailure = e
            cleanedUp = true
            val resetLanded = cleanupDfuSessionTransport(transport, completed = false, sessionFailure = e)
            throw if (resetLanded) e else e.afterFailedReset()
        } catch (e: DfuException.StartTimedOut) {
            // Ends the whole run, not just this session: no retry or alternate protocol can reach the board now.
            sessionFailure = e
            throw e
        } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
            sessionFailure = e
            drops++
            if (tuning.adaptive) slowLevel = (slowLevel + 1).coerceAtMost(MAX_SLOW_LEVEL)
            Logger.w { "DFU: failed session $drops, slow level now $slowLevel" }
            return DfuUploadResult.Failure(e, protocolEngaged)
        } finally {
            if (!cleanedUp) cleanupDfuSessionTransport(transport, completed, sessionFailure)
            if (sessionFailure.skipsAbort) run.resetOwed = true
        }
    }

    private suspend fun connectWithRetry(
        transport: DfuUploadTransport,
        protocol: DfuProtocolKind,
        run: DfuRun,
        onEvent: (UpdateEvent) -> Unit,
    ) {
        val serviceUuid = protocol.serviceUuid()
        val attempts = sessionTimings.connectAttempts
        retryWithDelay(
            attempts = attempts,
            retryDelayMillis = sessionTimings.connectRetryDelay.inWholeMilliseconds,
            onAttempt = { attempt -> onEvent(UpdateEvent.Connecting(attempt, attempts)) },
            block = { attempt ->
                log.i(TAG) {
                    "DFU: Connect attempt $attempt/$attempts via $protocol (scan service=$serviceUuid)"
                }
                transport.connectToDfuMode().onFailure {
                    log.w(TAG, it) {
                        "DFU: Connect attempt $attempt/$attempts via $protocol failed: ${it.message}"
                    }
                    if ((it as? DfuException.ConnectionFailed)?.deviceFound != false) {
                        run.connectFailedOtherwise = true
                    }
                }
            },
        )
            .getOrElse {
                throw DfuException.ConnectionFailed(
                    "Failed to connect to DFU device via $protocol after $attempts attempts",
                    it,
                )
            }
    }
}
