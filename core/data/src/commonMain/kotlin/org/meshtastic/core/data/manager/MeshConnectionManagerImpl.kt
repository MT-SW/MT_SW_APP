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
package org.meshtastic.core.data.manager

import co.touchlab.kermit.Logger
import kotlinx.atomicfu.atomic
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.distinctUntilChangedBy
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.koin.core.annotation.Single
import org.meshtastic.core.common.di.ServiceScope
import org.meshtastic.core.common.util.handledLaunch
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.model.DeviceType
import org.meshtastic.core.model.InterfaceId
import org.meshtastic.core.model.TelemetryType
import org.meshtastic.core.model.util.decodeLocalStatsExtended
import org.meshtastic.core.repository.AppWidgetUpdater
import org.meshtastic.core.repository.DataPair
import org.meshtastic.core.repository.HistoryManager
import org.meshtastic.core.repository.LocalNodeUnavailableException
import org.meshtastic.core.repository.MeshConnectionManager
import org.meshtastic.core.repository.MeshLocationManager
import org.meshtastic.core.repository.MeshNotificationManager
import org.meshtastic.core.repository.MeshWorkerManager
import org.meshtastic.core.repository.MqttManager
import org.meshtastic.core.repository.NodeManager
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.NodeRestartTracker
import org.meshtastic.core.repository.PacketHandler
import org.meshtastic.core.repository.PacketRepository
import org.meshtastic.core.repository.PlatformAnalytics
import org.meshtastic.core.repository.RadioConfigRepository
import org.meshtastic.core.repository.RadioInterfaceService
import org.meshtastic.core.repository.RadioRequestRejectedException
import org.meshtastic.core.repository.RadioSessionContext
import org.meshtastic.core.repository.ServiceRepository
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.proto.LocalStats
import org.meshtastic.proto.MeshPacket
import org.meshtastic.proto.PortNum
import org.meshtastic.proto.Position
import org.meshtastic.proto.Telemetry
import org.meshtastic.sdk.AdminResult
import org.meshtastic.sdk.ConnectionState
import org.meshtastic.sdk.MeshtasticException
import org.meshtastic.sdk.NodeId
import org.meshtastic.sdk.RadioClient
import org.meshtastic.sdk.send
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds
import kotlin.time.DurationUnit

@Suppress("LongParameterList", "TooManyFunctions")
@Single
class MeshConnectionManagerImpl(
    private val radioInterfaceService: RadioInterfaceService,
    private val serviceRepository: ServiceRepository,
    private val serviceNotifications: MeshNotificationManager,
    private val uiPrefs: UiPrefs,
    private val packetHandler: PacketHandler,
    private val nodeRepository: NodeRepository,
    private val locationManager: MeshLocationManager,
    private val mqttManager: MqttManager,
    private val historyManager: HistoryManager,
    private val radioConfigRepository: RadioConfigRepository,
    private val nodeManager: NodeManager,
    private val analytics: PlatformAnalytics,
    private val packetRepository: PacketRepository,
    private val workerManager: MeshWorkerManager,
    private val appWidgetUpdater: AppWidgetUpdater,
    private val scope: ServiceScope,
    private val nodeRestartTracker: NodeRestartTracker,
) : MeshConnectionManager {
    /**
     * Serializes [onLinkPhase] to prevent TOCTOU races when multiple coroutines emit state transitions concurrently
     * (e.g. flow collector vs. sleep-timeout coroutine).
     */
    private val connectionMutex = Mutex()

    private var locationRequestsJob: Job? = null
    private var postHandshakeRequestsJob: Job? = null
    private val locationRejectionLogged = atomic(false)

<<<<<<< ours
    /** Armed stage guard: stage, budget, and a generation so a stale re-arm racing a stage change always loses. */
    private data class StageGuardSpec(val stage: Int, val timeout: Duration, val generation: Long)

    private val armedStageGuard = atomic<StageGuardSpec?>(null)
    private val stageGuardGeneration = atomic(0L)

    /** Clears [armedStageGuard] once a stage has run for 10x its budget, ending re-arms from trickle progress. */
    private val stageCapJob = atomic<Job?>(null)

    /** Progress signals seen since the current stage was armed; 0 in a stall report means total silence. */
    private val stageProgressSignals = atomic(0)

    /**
     * Consecutive handshake-recovery failure count for [runSiblingHandshakeRecovery].
     *
     * Incremented atomically on each recovery attempt. Reset to 0 by [onHandshakeComplete] (a successful handshake
     * breaks the failure streak) and also reset when the cap is reached and a sticky error is surfaced (so a manual
     * user retry starts fresh). When this reaches [MAX_CONSECUTIVE_RECOVERY_FAILURES], recovery stops and the sticky
     * error is surfaced instead of silently retrying indefinitely.
     */
    private val consecutiveRecoveryFailures = atomic(0)

    /** Device of the last handshake. Every device has its own failure streak, so a new device starts from zero. */
    private val lastHandshakeAddress = atomic<String?>(null)

||||||| base
    /** Armed stage guard: stage, budget, and a generation so a stale re-arm racing a stage change always loses. */
    private data class StageGuardSpec(val stage: Int, val timeout: Duration, val generation: Long)

    private val armedStageGuard = atomic<StageGuardSpec?>(null)
    private val stageGuardGeneration = atomic(0L)

    /** Clears [armedStageGuard] once a stage has run for 10x its budget, ending re-arms from trickle progress. */
    private val stageCapJob = atomic<Job?>(null)

    /** Progress signals seen since the current stage was armed; 0 in a stall report means total silence. */
    private val stageProgressSignals = atomic(0)

    /**
     * Consecutive handshake-recovery failure count for [runSiblingHandshakeRecovery].
     *
     * Incremented atomically on each recovery attempt. Reset to 0 by [onHandshakeComplete] (a successful handshake
     * breaks the failure streak) and also reset when the cap is reached and a sticky error is surfaced (so a manual
     * user retry starts fresh). When this reaches [MAX_CONSECUTIVE_RECOVERY_FAILURES], recovery stops and the sticky
     * error is surfaced instead of silently retrying indefinitely.
     */
    private val consecutiveRecoveryFailures = atomic(0)

=======
>>>>>>> up
    private var connectTimeMsec = 0L
    private var connectionRestored = false

    init {
        // The radio service publishes the SDK client's state; this ends what a session started when its link goes down.
        // Guarded per-emission: one uncaught throw here would kill the collector for the rest of the process.
        serviceRepository.connectionState
            .map { it.linkPhase() }
            .distinctUntilChanged()
            // The state the process starts in ended no session.
            .drop(1)
            .onEach { phase ->
                safeCatching { onLinkPhase(phase) }
                    .onFailure { Logger.e(it) { "Connection teardown failed for $phase; collector kept alive" } }
            }
            .launchIn(scope)

        // Ensure notification title and content stay in sync with state changes
        serviceRepository.connectionState
            .distinctUntilChangedBy { it::class }
            .onEach { updateStatusNotification() }
            .launchIn(scope)

        // An expected node restart ends when the post-reboot config handshake completes.
        serviceRepository.connectionState
            .onEach { if (it == ConnectionState.Connected) nodeRestartTracker.onConnected() }
            .launchIn(scope)

        scope.launch {
            try {
                appWidgetUpdater.updateAll()
            } catch (e: CancellationException) {
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                Logger.e(e) { "Failed to kickstart the widgets" }
            }
        }

        nodeRepository.myNodeInfo
            .onEach { myNodeEntity ->
                locationRequestsJob?.cancel()
                locationRejectionLogged.value = false
                if (myNodeEntity != null) {
                    locationRequestsJob =
                        uiPrefs
                            .shouldProvideNodeLocation(myNodeEntity.myNodeNum)
                            .onEach { shouldProvide ->
                                if (shouldProvide) {
                                    locationManager.start(scope) { pos ->
                                        val failure = safeCatching { sendOwnPosition(pos) }.exceptionOrNull()
                                        when (failure) {
                                            null -> locationRejectionLogged.value = false

                                            is RadioRequestRejectedException ->
                                                logLocationSendFailure(
                                                    failure,
                                                    "Location update was rejected by the radio session",
                                                )

                                            is LocalNodeUnavailableException ->
                                                logLocationSendFailure(
                                                    failure,
                                                    "Location update is waiting for local node identity",
                                                )

                                            else ->
                                                Logger.e(failure) {
                                                    "Location update failed unexpectedly; collector kept alive"
                                                }
                                        }
                                        failure == null
                                    }
                                } else {
                                    locationRejectionLogged.value = false
                                    locationManager.stop()
                                }
                            }
                            .launchIn(scope)
                }
            }
            .launchIn(scope)
    }

    private suspend fun onLinkPhase(phase: LinkPhase) = connectionMutex.withLock {
        when (phase) {
            LinkPhase.Asleep -> handleDeviceSleep()

            LinkPhase.Down -> handleDisconnected()

            LinkPhase.Pending,
            LinkPhase.Up,
            -> Unit
        }
<<<<<<< ours

    private fun handleConnected() {
        // Track whether this connection was restored from device sleep (vs. a fresh connect),
        // matching Apple's "connectionRestored" attribute for cross-platform DataDog parity.
        connectionRestored = serviceRepository.connectionState.value is ConnectionState.DeviceSleep
        // The service state remains 'Connecting' until config is fully loaded
        if (serviceRepository.connectionState.value != ConnectionState.Connected) {
            serviceRepository.setConnectionState(ConnectionState.Connecting)
        }
        connectTimeMsec = nowMillis
        // Another device than before: failures of the previous one must not count against this one.
        val address = radioInterfaceService.getDeviceAddress()
        if (lastHandshakeAddress.getAndSet(address) != address) consecutiveRecoveryFailures.value = 0
        // A fresh handshake is starting — clear the completion latch so progress signals during
        // this handshake can re-arm the fast watchdog. The latch is set by onHandshakeComplete()
        // and only matters in the window between Stage 2 completion and the subsequent Connected
        // transition; without this reset, a recovery-restarted handshake would have its progress
        // signals ignored (latch left set from the prior failed cycle). This covers both initial
        // user-initiated connects and transport-restart recovery siblings.
        handshakeCompleteLatch.value = false
        // Fresh handshake: drop the stale stage-guard spec so early progress cannot re-arm the old stage.
        armedStageGuard.value = null
        lockdownCoordinator.onConnect()
        // Send a wake-up heartbeat before the config request. The firmware may be in a
        // power-saving state where the NimBLE callback context needs warming up. The 100ms
        // delay ensures the heartbeat BLE write is enqueued before the want_config_id
        // (sendToRadio is fire-and-forget through async coroutine launches).
        preHandshakeJob = scope.handledLaunch {
            heartbeatSender.sendHeartbeat("pre-handshake")
            delay(PRE_HANDSHAKE_SETTLE_MS)
            Logger.i { "Starting mesh handshake (Stage 1)" }
            startConfigOnly()
        }
    }

    private fun armStageGuard(stage: Int, timeout: Duration) {
        val spec = StageGuardSpec(stage, timeout, stageGuardGeneration.incrementAndGet())
        armedStageGuard.value = spec
        // Hard ceiling: after 10x the budget of continuous re-arms, clear the spec so trickle
        // progress can no longer extend this stage; the pending guard then expires on schedule.
        stageCapJob
            .getAndSet(
                scope.handledLaunch {
                    delay(timeout * STAGE_GUARD_TOTAL_CAP_FACTOR)
                    armedStageGuard.compareAndSet(spec, null)
                },
            )
            ?.cancel()
        scheduleStallGuard(spec)
    }

    private fun rearmStageGuardOnProgress() {
        while (true) {
            val spec = armedStageGuard.value ?: return
            scheduleStallGuard(spec)
            // A newer stage can arm mid-swap; loop so the newest spec owns the pending guard job.
            if (armedStageGuard.value === spec) return
        }
    }

    private fun scheduleStallGuard(spec: StageGuardSpec) {
        val stage = spec.stage
        val fastTransport = isFastRecoveryTransport()
        // On TCP/USB the firmware handshake completes in roughly 1s when healthy (logs show),
        // while a wedged socket takes the full ~30s transport read timeout without any further
        // progress. The aggressive 12s fast timeout recovers a stuck session quickly; BLE keeps
        // the original generous budget because its GATT latency is high and variable.
        val effectiveTimeout = if (fastTransport) FAST_HANDSHAKE_TIMEOUT else spec.timeout
        val transportLabel = transportLabel()
        // Collapse cancel+reassign into one atomic swap so a concurrent re-arm cannot orphan a
        // job in the gap between cancel and reassign.
        handshakeTimeout
            .getAndSet(
                scope.handledLaunch {
                    delay(effectiveTimeout)
                    if (serviceRepository.connectionState.value !is ConnectionState.Connecting) {
                        return@handledLaunch
                    }
                    // A clean transport restart is the ONLY safe stall recovery on every transport.
                    // The previous BLE branch re-sent want_config mid-session via action() here;
                    // that re-send is now deliberately removed because firmware's handleStartConfig()
                    // has no in-flight guard, so a second want_config on the same session re-enters
                    // it and crashes the firmware (reproduced on T-Beam v2.7.25.104df5f in QA). The
                    // firmware per-write dedup that was supposed to drop the retry is single-slot
                    // (memcmp vs the previous write only), and interleaved heartbeats mean the re-sent
                    // nonce is not byte-identical to the prior write — so it slips past dedup and
                    // re-enters handleStartConfig(). A clean transport restart creates a fresh
                    // session and re-enters the handshake naturally, which is both safer and more
                    // deterministic than a same-session retry.
                    // connectTimeMsec is 0 until the first transport Connected (e.g. reboot re-handshake).
                    val sinceConnectMs = connectTimeMsec.takeIf { it > 0 }?.let { nowMillis - it } ?: -1
                    Logger.e {
                        "Handshake stall detected at Stage $stage on $transportLabel after " +
                            "${effectiveTimeout.inWholeSeconds}s without progress " +
                            "(progressSignals=${stageProgressSignals.value}, sinceConnectMs=$sinceConnectMs); " +
                            "requesting forced transport restart"
                    }
                    runSiblingHandshakeRecovery()
                },
            )
            ?.cancel()
    }

    /**
     * Launches the deterministic two-phase stall-recovery sibling used by [scheduleStallGuard] on every transport.
     *
     * Phase 1 flips the app-level state from Connecting to Disconnected first, guarded by the connection mutex so a
     * just-completed handshake cannot be torn down after winning the race. Phase 2 then calls
     * [RadioInterfaceService.restartTransport], whose emissions (DeviceSleep → Connected) now arrive from app-level
     * Disconnected, bypass the redundant-Connecting guard in [onConnectionChanged], and re-enter [handleConnected] to
     * restart the handshake cleanly.
     *
     * We MUST NOT call [onConnectionChanged] from the [handshakeTimeout] coroutine after launching the sibling:
     * [onConnectionChanged] cancels handshakeTimeout (the very job running this code), and any work chained after the
     * launch is not guaranteed to run. We MUST ALSO NOT leave the explicit Disconnected call in this coroutine after
     * the sibling launch — otherwise the sibling's restart emissions (DeviceSleep, then Connected) can arrive while the
     * app-level state is still Connecting, causing [onConnectionChanged]'s redundant-Connected-while-Connecting guard
     * to ignore the fresh Connected emission. That leaves the app Disconnected while transport is Connected — the same
     * split-brain this restart path is meant to break.
     *
     * By the time the sibling runs, handshakeTimeout has already completed naturally (it launched the sibling and
     * returned), so the cancellation [onConnectionChanged] would attempt is a no-op on an already-completed job — and
     * because the sibling is parented to `scope`, not to handshakeTimeout, it survives independently.
     *
     * Concurrent-recovery protection is layered across three independent mechanisms, each sufficient on its own:
     * 1. The [connectionMutex] serializes the [onConnectionChanged]`(Disconnected, fromState=Connecting)` call inside
     *    the sibling. If a concurrent sibling already transitioned the app state to Disconnected, a second caller's
     *    `fromState=Connecting` precondition fails and [onConnectionChanged] returns `false`, so the `if (disconnected
     *    && ...)` gate skips `restartTransport()`.
     * 2. The transport-level `isRestarting` CAS inside `SharedRadioInterfaceService.restartTransport()` provides
     *    authoritative dedup at the layer that actually tears down and re-creates the transport, independent of the
     *    app-level state machine above it.
     * 3. The atomic [consecutiveRecoveryFailures]`getAndIncrement()` ensures each concurrent caller observes a unique
     *    `priorFailures` slot, so the give-up decision (and the backoff duration) is race-free even if two siblings
     *    race the same stall window.
     *
     * Backoff and give-up cap: each call atomically increments [consecutiveRecoveryFailures]. Prior failures trigger an
     * exponential [delay] (2 s base, doubling each failure, capped at 30 s) before the transport restart so a node that
     * keeps crashing under handshake re-entry is not re-driven in a tight loop. After
     * [MAX_CONSECUTIVE_RECOVERY_FAILURES] consecutive failed recoveries, recovery stops and a sticky user-facing error
     * is surfaced (Disconnected + error message) instead of silently retrying indefinitely; the user must manually
     * re-select the node to retry, which resets the streak. The streak is also reset to 0 by [onHandshakeComplete] (a
     * successful handshake).
     */
    private fun runSiblingHandshakeRecovery() {
        // Atomically claim a failure slot. getAndIncrement guarantees each concurrent caller
        // observes a unique priorFailures value, so the give-up decision is race-free.
        val priorFailures = consecutiveRecoveryFailures.getAndIncrement()
        scope.handledLaunch {
            // Exponential backoff before the next attempt: 2 s base, doubling for each prior
            // failure, hard-capped at 30 s. Skipped on the first attempt (no prior failures).
            // The delay is parented to `scope`, so it is cancelled cleanly if the user
            // disconnects, navigates away, or the service shuts down (structured concurrency).
            if (priorFailures > 0) {
                // MT_SW: after MAX_CONSECUTIVE_RECOVERY_FAILURES failures the app does not give up with an error that
                // needs a manual retry: it keeps trying on its own, every RECOVERY_BACKOFF_CAP_SECONDS.
                val backoffSeconds =
                    if (priorFailures >= MAX_CONSECUTIVE_RECOVERY_FAILURES) {
                        RECOVERY_BACKOFF_CAP_SECONDS
                    } else {
                        (RECOVERY_BACKOFF_BASE_SECONDS shl (priorFailures - 1)).coerceAtMost(
                            RECOVERY_BACKOFF_CAP_SECONDS,
                        )
                    }
                Logger.w {
                    "Handshake recovery backoff: waiting ${backoffSeconds}s before retry (attempt ${priorFailures + 1})"
                }
                delay(backoffSeconds.seconds)
            }
            // Re-check state after backoff: the user may have disconnected during the delay.
            if (serviceRepository.connectionState.value !is ConnectionState.Connecting) return@handledLaunch
            // Surface the forced-recovery progress to the UI before the app-level Disconnected
            // transition lands, so the user sees "Reconnecting…" rather than a stale
            // "Loading node list" while the transport is being torn down and re-established.
            //
            // This progress is intentionally NOT cleared on the recovery's Disconnected window
            // (i.e. NOT in handleDisconnected or this sibling). If recovery fails permanently,
            // "Reconnecting…" may persist on the Disconnected screen until the user retries or
            // navigates away. That leak is acceptable UX: the transport restart has been
            // requested and may still be in flight (restartTransport is one-shot — if the fresh
            // transport also fails, nothing here retries automatically; transport-level
            // network-recovery listeners may independently re-bring-up the transport, and the
            // user can manually retry). Clearing it here would race the deliberate UX signal:
            // handleDisconnected runs synchronously after this call inside the same
            // onConnectionChanged transition, so any clear there would clobber the signal before
            // restartTransport runs. Stale progress is instead cleared at the first downstream
            // setConnectionProgress call during the recovery handshake (e.g. "Device config
            // received" or "Loading node list"), not by handleConnected itself — and at the
            // ViewModel level the Connecting state already dominates progress (the CONNECTING
            // status ignores the progress string), so the UI is correct regardless.
            serviceRepository.setConnectionProgress(ServiceRepository.RECONNECTING_PROGRESS_TEXT)
            val disconnected = onConnectionChanged(ConnectionState.Disconnected, fromState = ConnectionState.Connecting)
            if (disconnected && serviceRepository.connectionState.value is ConnectionState.Disconnected) {
                radioInterfaceService.restartTransport()
            }
        }
    }

    override fun recoverPostHandshakeFailure() {
        Logger.w { "Recovering from post-handshake failure by restarting transport" }
        runSiblingHandshakeRecovery()
||||||| base

    private fun handleConnected() {
        // Track whether this connection was restored from device sleep (vs. a fresh connect),
        // matching Apple's "connectionRestored" attribute for cross-platform DataDog parity.
        connectionRestored = serviceRepository.connectionState.value is ConnectionState.DeviceSleep
        // The service state remains 'Connecting' until config is fully loaded
        if (serviceRepository.connectionState.value != ConnectionState.Connected) {
            serviceRepository.setConnectionState(ConnectionState.Connecting)
        }
        connectTimeMsec = nowMillis
        // A fresh handshake is starting — clear the completion latch so progress signals during
        // this handshake can re-arm the fast watchdog. The latch is set by onHandshakeComplete()
        // and only matters in the window between Stage 2 completion and the subsequent Connected
        // transition; without this reset, a recovery-restarted handshake would have its progress
        // signals ignored (latch left set from the prior failed cycle). This covers both initial
        // user-initiated connects and transport-restart recovery siblings.
        handshakeCompleteLatch.value = false
        // Fresh handshake: drop the stale stage-guard spec so early progress cannot re-arm the old stage.
        armedStageGuard.value = null
        lockdownCoordinator.onConnect()
        // Send a wake-up heartbeat before the config request. The firmware may be in a
        // power-saving state where the NimBLE callback context needs warming up. The 100ms
        // delay ensures the heartbeat BLE write is enqueued before the want_config_id
        // (sendToRadio is fire-and-forget through async coroutine launches).
        preHandshakeJob = scope.handledLaunch {
            heartbeatSender.sendHeartbeat("pre-handshake")
            delay(PRE_HANDSHAKE_SETTLE_MS)
            Logger.i { "Starting mesh handshake (Stage 1)" }
            startConfigOnly()
        }
    }

    private fun armStageGuard(stage: Int, timeout: Duration) {
        val spec = StageGuardSpec(stage, timeout, stageGuardGeneration.incrementAndGet())
        armedStageGuard.value = spec
        // Hard ceiling: after 10x the budget of continuous re-arms, clear the spec so trickle
        // progress can no longer extend this stage; the pending guard then expires on schedule.
        stageCapJob
            .getAndSet(
                scope.handledLaunch {
                    delay(timeout * STAGE_GUARD_TOTAL_CAP_FACTOR)
                    armedStageGuard.compareAndSet(spec, null)
                },
            )
            ?.cancel()
        scheduleStallGuard(spec)
    }

    private fun rearmStageGuardOnProgress() {
        while (true) {
            val spec = armedStageGuard.value ?: return
            scheduleStallGuard(spec)
            // A newer stage can arm mid-swap; loop so the newest spec owns the pending guard job.
            if (armedStageGuard.value === spec) return
        }
    }

    private fun scheduleStallGuard(spec: StageGuardSpec) {
        val stage = spec.stage
        val fastTransport = isFastRecoveryTransport()
        // On TCP/USB the firmware handshake completes in roughly 1s when healthy (logs show),
        // while a wedged socket takes the full ~30s transport read timeout without any further
        // progress. The aggressive 12s fast timeout recovers a stuck session quickly; BLE keeps
        // the original generous budget because its GATT latency is high and variable.
        val effectiveTimeout = if (fastTransport) FAST_HANDSHAKE_TIMEOUT else spec.timeout
        val transportLabel = transportLabel()
        // Collapse cancel+reassign into one atomic swap so a concurrent re-arm cannot orphan a
        // job in the gap between cancel and reassign.
        handshakeTimeout
            .getAndSet(
                scope.handledLaunch {
                    delay(effectiveTimeout)
                    if (serviceRepository.connectionState.value !is ConnectionState.Connecting) {
                        return@handledLaunch
                    }
                    // A clean transport restart is the ONLY safe stall recovery on every transport.
                    // The previous BLE branch re-sent want_config mid-session via action() here;
                    // that re-send is now deliberately removed because firmware's handleStartConfig()
                    // has no in-flight guard, so a second want_config on the same session re-enters
                    // it and crashes the firmware (reproduced on T-Beam v2.7.25.104df5f in QA). The
                    // firmware per-write dedup that was supposed to drop the retry is single-slot
                    // (memcmp vs the previous write only), and interleaved heartbeats mean the re-sent
                    // nonce is not byte-identical to the prior write — so it slips past dedup and
                    // re-enters handleStartConfig(). A clean transport restart creates a fresh
                    // session and re-enters the handshake naturally, which is both safer and more
                    // deterministic than a same-session retry.
                    // connectTimeMsec is 0 until the first transport Connected (e.g. reboot re-handshake).
                    val sinceConnectMs = connectTimeMsec.takeIf { it > 0 }?.let { nowMillis - it } ?: -1
                    Logger.e {
                        "Handshake stall detected at Stage $stage on $transportLabel after " +
                            "${effectiveTimeout.inWholeSeconds}s without progress " +
                            "(progressSignals=${stageProgressSignals.value}, sinceConnectMs=$sinceConnectMs); " +
                            "requesting forced transport restart"
                    }
                    runSiblingHandshakeRecovery()
                },
            )
            ?.cancel()
    }

    /**
     * Launches the deterministic two-phase stall-recovery sibling used by [scheduleStallGuard] on every transport.
     *
     * Phase 1 flips the app-level state from Connecting to Disconnected first, guarded by the connection mutex so a
     * just-completed handshake cannot be torn down after winning the race. Phase 2 then calls
     * [RadioInterfaceService.restartTransport], whose emissions (DeviceSleep → Connected) now arrive from app-level
     * Disconnected, bypass the redundant-Connecting guard in [onConnectionChanged], and re-enter [handleConnected] to
     * restart the handshake cleanly.
     *
     * We MUST NOT call [onConnectionChanged] from the [handshakeTimeout] coroutine after launching the sibling:
     * [onConnectionChanged] cancels handshakeTimeout (the very job running this code), and any work chained after the
     * launch is not guaranteed to run. We MUST ALSO NOT leave the explicit Disconnected call in this coroutine after
     * the sibling launch — otherwise the sibling's restart emissions (DeviceSleep, then Connected) can arrive while the
     * app-level state is still Connecting, causing [onConnectionChanged]'s redundant-Connected-while-Connecting guard
     * to ignore the fresh Connected emission. That leaves the app Disconnected while transport is Connected — the same
     * split-brain this restart path is meant to break.
     *
     * By the time the sibling runs, handshakeTimeout has already completed naturally (it launched the sibling and
     * returned), so the cancellation [onConnectionChanged] would attempt is a no-op on an already-completed job — and
     * because the sibling is parented to `scope`, not to handshakeTimeout, it survives independently.
     *
     * Concurrent-recovery protection is layered across three independent mechanisms, each sufficient on its own:
     * 1. The [connectionMutex] serializes the [onConnectionChanged]`(Disconnected, fromState=Connecting)` call inside
     *    the sibling. If a concurrent sibling already transitioned the app state to Disconnected, a second caller's
     *    `fromState=Connecting` precondition fails and [onConnectionChanged] returns `false`, so the `if (disconnected
     *    && ...)` gate skips `restartTransport()`.
     * 2. The transport-level `isRestarting` CAS inside `SharedRadioInterfaceService.restartTransport()` provides
     *    authoritative dedup at the layer that actually tears down and re-creates the transport, independent of the
     *    app-level state machine above it.
     * 3. The atomic [consecutiveRecoveryFailures]`getAndIncrement()` ensures each concurrent caller observes a unique
     *    `priorFailures` slot, so the give-up decision (and the backoff duration) is race-free even if two siblings
     *    race the same stall window.
     *
     * Backoff and give-up cap: each call atomically increments [consecutiveRecoveryFailures]. Prior failures trigger an
     * exponential [delay] (2 s base, doubling each failure, capped at 30 s) before the transport restart so a node that
     * keeps crashing under handshake re-entry is not re-driven in a tight loop. After
     * [MAX_CONSECUTIVE_RECOVERY_FAILURES] consecutive failed recoveries, recovery stops and a sticky user-facing error
     * is surfaced (Disconnected + error message) instead of silently retrying indefinitely; the user must manually
     * re-select the node to retry, which resets the streak. The streak is also reset to 0 by [onHandshakeComplete] (a
     * successful handshake).
     */
    private fun runSiblingHandshakeRecovery() {
        // Atomically claim a failure slot. getAndIncrement guarantees each concurrent caller
        // observes a unique priorFailures value, so the give-up decision is race-free.
        val priorFailures = consecutiveRecoveryFailures.getAndIncrement()
        scope.handledLaunch {
            // After MAX_CONSECUTIVE_RECOVERY_FAILURES consecutive failed recoveries, stop retrying
            // and surface a sticky error. A node that keeps failing the handshake is likely
            // crashing firmware under re-entry (reproduced on T-Beam v2.7.25.104df5f), and
            // re-driving it indefinitely only makes things worse. Reset the counter here so a
            // manual retry from the user starts a fresh streak.
            if (priorFailures >= MAX_CONSECUTIVE_RECOVERY_FAILURES) {
                Logger.e {
                    "Handshake recovery exhausted after $MAX_CONSECUTIVE_RECOVERY_FAILURES consecutive " +
                        "failures; surfacing sticky error"
                }
                consecutiveRecoveryFailures.value = 0
                serviceRepository.setConnectionProgress("")
                onConnectionChanged(ConnectionState.Disconnected, fromState = ConnectionState.Connecting)
                // safeCatchingAll swallows Skiko ExceptionInInitializerError on headless JVM tests
                // where compose-resources can't load native libs. Production resolves the localized
                // string normally; tests fall back to empty and setErrorMessage is still called.
                val errorMessage = safeCatchingAll {
                    getStringSuspend(Res.string.error_recovery_exhausted)
                }
                    .getOrDefault("")
                serviceRepository.setErrorMessage(errorMessage, Severity.Error)
                return@handledLaunch
            }
            // Exponential backoff before the next attempt: 2 s base, doubling for each prior
            // failure, hard-capped at 30 s. Skipped on the first attempt (no prior failures).
            // The delay is parented to `scope`, so it is cancelled cleanly if the user
            // disconnects, navigates away, or the service shuts down (structured concurrency).
            if (priorFailures > 0) {
                val backoffSeconds =
                    (RECOVERY_BACKOFF_BASE_SECONDS shl (priorFailures - 1)).coerceAtMost(RECOVERY_BACKOFF_CAP_SECONDS)
                Logger.w {
                    "Handshake recovery backoff: waiting ${backoffSeconds}s before retry (attempt ${priorFailures + 1})"
                }
                delay(backoffSeconds.seconds)
            }
            // Re-check state after backoff: the user may have disconnected during the delay.
            if (serviceRepository.connectionState.value !is ConnectionState.Connecting) return@handledLaunch
            // Surface the forced-recovery progress to the UI before the app-level Disconnected
            // transition lands, so the user sees "Reconnecting…" rather than a stale
            // "Loading node list" while the transport is being torn down and re-established.
            //
            // This progress is intentionally NOT cleared on the recovery's Disconnected window
            // (i.e. NOT in handleDisconnected or this sibling). If recovery fails permanently,
            // "Reconnecting…" may persist on the Disconnected screen until the user retries or
            // navigates away. That leak is acceptable UX: the transport restart has been
            // requested and may still be in flight (restartTransport is one-shot — if the fresh
            // transport also fails, nothing here retries automatically; transport-level
            // network-recovery listeners may independently re-bring-up the transport, and the
            // user can manually retry). Clearing it here would race the deliberate UX signal:
            // handleDisconnected runs synchronously after this call inside the same
            // onConnectionChanged transition, so any clear there would clobber the signal before
            // restartTransport runs. Stale progress is instead cleared at the first downstream
            // setConnectionProgress call during the recovery handshake (e.g. "Device config
            // received" or "Loading node list"), not by handleConnected itself — and at the
            // ViewModel level the Connecting state already dominates progress (the CONNECTING
            // status ignores the progress string), so the UI is correct regardless.
            serviceRepository.setConnectionProgress(ServiceRepository.RECONNECTING_PROGRESS_TEXT)
            val disconnected = onConnectionChanged(ConnectionState.Disconnected, fromState = ConnectionState.Connecting)
            if (disconnected && serviceRepository.connectionState.value is ConnectionState.Disconnected) {
                radioInterfaceService.restartTransport()
            }
        }
    }

    override fun recoverPostHandshakeFailure() {
        Logger.w { "Recovering from post-handshake failure by restarting transport" }
        runSiblingHandshakeRecovery()
=======
>>>>>>> up
    }

    private fun tearDownConnection() {
        postHandshakeRequestsJob?.cancel()
        postHandshakeRequestsJob = null
        locationManager.stop()
        mqttManager.stop()
    }

    private fun handleDeviceSleep() {
        connectionRestored = true
        tearDownConnection()

        if (connectTimeMsec != 0L) {
            val now = nowMillis
            val duration = now - connectTimeMsec
            connectTimeMsec = 0L
            analytics.track(
                EVENT_CONNECTED_SECONDS,
                DataPair(EVENT_CONNECTED_SECONDS, duration.milliseconds.toDouble(DurationUnit.SECONDS)),
            )
        }
    }

    private fun handleDisconnected() {
        connectionRestored = false
        connectTimeMsec = 0L
        tearDownConnection()
        // A different radio may connect next, and localStats only overwrites on a fresh local_stats telemetry
        // packet - without this, signal-quality rating would silently blend the *previous* radio's noise floor into
        // the new one's readings until it gets around to reporting its own. Clearing back to "no reading yet" makes
        // that gap an explicit SNR-only fallback (design#15) instead of a stale, wrong number.
        nodeRepository.updateLocalStats(LocalStats.Builder().build())

        analytics.track(
            EVENT_MESH_DISCONNECT,
            DataPair(KEY_NUM_NODES, nodeManager.nodeDBbyNodeNum.size),
            DataPair(KEY_NUM_ONLINE, nodeManager.nodeDBbyNodeNum.values.count { it.isOnline }),
        )
        analytics.track(EVENT_NUM_NODES, DataPair(KEY_NUM_NODES, nodeManager.nodeDBbyNodeNum.size))
    }

    override fun clearRadioConfig() {
        scope.handledLaunch {
            radioConfigRepository.clearLocalConfig()
            radioConfigRepository.clearChannelSet()
            radioConfigRepository.clearLocalModuleConfig()
        }
    }

    override fun onRadioConfigLoaded() {
        packetHandler.rearmSendAckTimeouts()
        scope.handledLaunch {
            val queuedPackets = packetRepository.getQueuedPackets()
            queuedPackets.forEach { packet ->
                try {
                    workerManager.enqueueSendMessage(packet.id)
                } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                    Logger.e(e) { "Failed to enqueue queued packet worker" }
                }
            }
        }
    }

    override suspend fun onNodeDbReady() {
        connectTimeMsec = nowMillis
        schedulePostHandshakeRequests()

        // Start MQTT if enabled
        scope.handledLaunch {
            val moduleConfig = radioConfigRepository.moduleConfigFlow.first()
            mqttManager.startProxy(
                moduleConfig.mqtt?.enabled == true,
                moduleConfig.mqtt?.proxy_to_client_enabled == true,
            )
        }

        reportConnection()
    }

    private suspend fun schedulePostHandshakeRequests() = connectionMutex.withLock {
        postHandshakeRequestsJob?.cancelAndJoin()
        postHandshakeRequestsJob = null
        val myNodeNum = nodeManager.myNodeNum.value
        val session = radioInterfaceService.activeSession.value
        if (myNodeNum == null || session == null) {
            Logger.w { "Skipping post-handshake requests because the connected local-node state is unavailable" }
            return@withLock
        }
        postHandshakeRequestsJob = scope.handledLaunch {
            // The requests are independent. One unexpected request failure must not cancel the others, and
            // teardown serializes with this job publication through connectionMutex.
            supervisorScope {
                listOf(TelemetryType.LOCAL_STATS, TelemetryType.DEVICE).forEach { type ->
                    launch {
                        retryPostHandshakeRequest(
                            label = "$type telemetry request",
                            myNodeNum = myNodeNum,
                            session = session,
                        ) {
                            requestLocalTelemetry(type, myNodeNum, session)
                        }
                    }
                }
                launch {
                    val config = radioConfigRepository.moduleConfigFlow.first().store_forward ?: return@launch
                    retryPostHandshakeRequest(
                        label = "History replay",
                        myNodeNum = myNodeNum,
                        session = session,
                    ) {
                        historyManager.requestHistoryReplay(
                            trigger = "onNodeDbReady",
                            myNodeNum = myNodeNum,
                            storeForwardConfig = config,
                            transport = "Unknown",
                            session = session,
                        )
                    }
                }
            }
        }
    }

    private fun logLocationSendFailure(failure: Throwable, warning: String) {
        if (locationRejectionLogged.compareAndSet(expect = false, update = true)) {
            Logger.w(failure) { warning }
        } else {
            Logger.d { "$warning (still pending)" }
        }
    }

    /** The client of [session], or of the active session when none is given, while that session is active. */
    private fun activeClient(operation: String, session: RadioSessionContext? = null): RadioClient {
        val target = session ?: radioInterfaceService.activeSession.value
        return target?.let(radioInterfaceService::clientForSession) ?: throw RadioRequestRejectedException(operation)
    }

    /** Sends the phone's fix to our own node with the send builder, so its time and precision survive. */
    private suspend fun sendOwnPosition(pos: Position) {
        val myNum = nodeManager.myNodeNum.value ?: throw LocalNodeUnavailableException("Position update")
        val client = activeClient("Position update")
        try {
            client.send {
                data(PortNum.POSITION_APP, pos.encode())
                to(NodeId(myNum))
                priority(MeshPacket.Priority.BACKGROUND)
            }
        } catch (e: MeshtasticException) {
            throw RadioRequestRejectedException("Position update").apply { addSuppressed(e) }
        }
        if (radioConfigRepository.localConfigFlow.first().position?.fixed_position != true) {
            nodeManager.handleReceivedPosition(myNum, myNum, pos, nowMillis)
        }
    }

    /** Asks our own node for [type] telemetry, only while [session] is still active. */
    private suspend fun requestLocalTelemetry(type: TelemetryType, myNodeNum: Int, session: RadioSessionContext) {
        val operation = "$type telemetry request"
        val telemetry = activeClient(operation, session).telemetry
        val local = type == TelemetryType.LOCAL_STATS
        val result =
            try {
                if (local) telemetry.requestLocalStats() else telemetry.requestDevice(NodeId(myNodeNum))
            } catch (e: MeshtasticException) {
                throw RadioRequestRejectedException(operation).apply { addSuppressed(e) }
            }
        // An unanswered request retries like a refused one, within the same attempt cap.
        if (result !is AdminResult.Success) throw RadioRequestRejectedException(operation)
    }

    private fun ownsPostHandshakeRequests(myNodeNum: Int, session: RadioSessionContext): Boolean =
        radioInterfaceService.isSessionActive(session) && nodeManager.myNodeNum.value == myNodeNum

    private suspend fun retryPostHandshakeRequest(
        label: String,
        myNodeNum: Int,
        session: RadioSessionContext,
        send: suspend () -> Unit,
    ) {
        var rejectionCount = 0
        var rejectionLogged = false
        var complete = false
        while (!complete && ownsPostHandshakeRequests(myNodeNum, session)) {
            try {
                send()
                complete = true
            } catch (e: RadioRequestRejectedException) {
                rejectionCount++
                val exhausted = rejectionCount >= MAX_POST_HANDSHAKE_ADMISSION_ATTEMPTS
                if (exhausted) {
                    Logger.w(e) { "$label abandoned after $rejectionCount radio rejections" }
                } else {
                    if (!rejectionLogged) {
                        Logger.w(e) { "$label rejected; waiting for the radio session to accept it" }
                        rejectionLogged = true
                    } else {
                        Logger.d { "$label still waiting for the radio session to accept it" }
                    }
                    delay(postHandshakeAdmissionRetryDelay(rejectionCount))
                }
                complete = exhausted
            } catch (e: LocalNodeUnavailableException) {
                Logger.w(e) { "$label stopped because the local node became unavailable" }
                complete = true
            } catch (e: CancellationException) {
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                Logger.w(e) { "$label failed after the handshake" }
                complete = true
            }
        }
    }

    private fun reportConnection() {
        val myNode = nodeManager.getMyNodeInfo()
        val radioModel = DataPair(KEY_RADIO_MODEL, myNode?.model ?: "unknown")
        analytics.track(
            EVENT_MESH_CONNECT,
            DataPair(KEY_NUM_NODES, nodeManager.nodeDBbyNodeNum.size),
            DataPair(KEY_NUM_ONLINE, nodeManager.nodeDBbyNodeNum.values.count { it.isOnline }),
            radioModel,
        )

        // DataDog RUM custom action matching Apple's "connect" event for cross-platform analytics.
        val transportType = currentDeviceType()?.name ?: currentVirtualInterface()?.name
        analytics.trackConnect(
            firmwareVersion = myNode?.firmwareVersion,
            transportType = transportType,
            hardwareModel = myNode?.model,
            nodes = nodeManager.nodeDBbyNodeNum.size,
            connectionRestored = connectionRestored,
        )
    }

    override fun updateTelemetry(t: Telemetry) {
        t.local_stats?.let { nodeRepository.updateLocalStats(it) }
        t.decodeLocalStatsExtended()?.let { nodeRepository.updateLocalStatsExtended(it) }

        updateStatusNotification(t)
    }

    private fun currentDeviceType(): DeviceType? =
        radioInterfaceService.getDeviceAddress()?.let { DeviceType.fromAddress(it) }

    private fun currentVirtualInterface(): InterfaceId? =
        radioInterfaceService.getDeviceAddress()?.firstOrNull()?.let(InterfaceId::forIdChar)?.takeIf { it.isVirtual }

    override fun updateStatusNotification(telemetry: Telemetry?) {
        val state = serviceRepository.connectionState.value
        // During an expected node restart the disconnect is transient; keep the persistent notification on the
        // connecting presentation instead of flashing "disconnected".
        val presented =
            if (state.linkPhase() == LinkPhase.Down && nodeRestartTracker.restartExpected.value) {
                ConnectionState.Connecting(attempt = 1)
            } else {
                state
            }
        serviceNotifications.updateServiceStateNotification(presented, telemetry = telemetry)
    }

    companion object {
        internal const val MAX_POST_HANDSHAKE_ADMISSION_ATTEMPTS = 8
        private val POST_HANDSHAKE_ADMISSION_INITIAL_RETRY_DELAY = 1.seconds
        private const val POST_HANDSHAKE_ADMISSION_MAX_BACKOFF_EXPONENT = 3

        internal fun postHandshakeAdmissionRetryDelay(rejectionCount: Int): Duration {
            require(rejectionCount > 0) { "rejectionCount must be positive" }
            val exponent = (rejectionCount - 1).coerceAtMost(POST_HANDSHAKE_ADMISSION_MAX_BACKOFF_EXPONENT)
            return POST_HANDSHAKE_ADMISSION_INITIAL_RETRY_DELAY * (1 shl exponent)
        }

        private const val EVENT_CONNECTED_SECONDS = "connected_seconds"
        private const val EVENT_MESH_DISCONNECT = "mesh_disconnect"
        private const val EVENT_NUM_NODES = "num_nodes"
        private const val EVENT_MESH_CONNECT = "mesh_connect"

        private const val KEY_NUM_NODES = "num_nodes"
        private const val KEY_NUM_ONLINE = "num_online"
        private const val KEY_RADIO_MODEL = "radio_model"
    }
}

/** What a connection state means for the work a session started. */
private enum class LinkPhase {
    Up,
    Asleep,
    Down,
    Pending,
}

private fun ConnectionState.linkPhase(): LinkPhase = when (this) {
    ConnectionState.Connected -> LinkPhase.Up

    is ConnectionState.DeviceSleeping -> LinkPhase.Asleep

    ConnectionState.Disconnected,
    ConnectionState.Disconnecting,
    is ConnectionState.Failed,
    is ConnectionState.Reconnecting,
    -> LinkPhase.Down

    is ConnectionState.Connecting,
    is ConnectionState.Configuring,
    -> LinkPhase.Pending
}
