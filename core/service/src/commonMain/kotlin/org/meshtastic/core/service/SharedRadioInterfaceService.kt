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
package org.meshtastic.core.service

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.coroutineScope
import co.touchlab.kermit.Logger
import kotlinx.atomicfu.atomic
import kotlinx.atomicfu.locks.SynchronizedObject
import kotlinx.atomicfu.locks.synchronized
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.isActive
import kotlinx.coroutines.job
import kotlinx.coroutines.launch
import kotlinx.coroutines.plus
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import org.koin.core.annotation.Named
import org.koin.core.annotation.Single
import org.meshtastic.core.common.di.PROCESS_LIFECYCLE
import org.meshtastic.core.common.state.RadioOperation
import org.meshtastic.core.common.state.RadioOperationLock
import org.meshtastic.core.common.util.handledLaunch
import org.meshtastic.core.common.util.ignoreExceptionSuspend
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.di.CoroutineDispatchers
import org.meshtastic.core.model.DeviceType
import org.meshtastic.core.model.InterfaceId
import org.meshtastic.core.model.MeshActivity
import org.meshtastic.core.model.util.anonymize
import org.meshtastic.core.repository.PlatformAnalytics
import org.meshtastic.core.repository.RadioInterfaceService
import org.meshtastic.core.repository.RadioLinks
import org.meshtastic.core.repository.RadioPrefs
import org.meshtastic.core.repository.RadioSessionContext
import org.meshtastic.core.repository.RadioSessionHost
import org.meshtastic.core.repository.ServiceStateWriter
import org.meshtastic.core.repository.TransportDisconnectReason
import org.meshtastic.core.service.background.RadioTransportPool
import org.meshtastic.proto.LockdownAuth
import org.meshtastic.proto.MeshPacket
import org.meshtastic.proto.MqttClientProxyMessage
import org.meshtastic.sdk.AdminSessionStatus
import org.meshtastic.sdk.ConfigPhase
import org.meshtastic.sdk.ConnectionState
import org.meshtastic.sdk.MeshtasticException
import org.meshtastic.sdk.NodeId
import org.meshtastic.sdk.PacedMessageHandle
import org.meshtastic.sdk.RadioClient
import kotlin.concurrent.Volatile
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

/**
 * The admitted app session and the scope its work runs in. Cancelling the scope closes admission; joining it drains.
 */
private class OpenSession(val active: ActiveRadioSession, val scope: CoroutineScope)

/**
 * The selected radio's SDK client and the app sessions it carries.
 *
 * The SDK client owns connecting, backoff and reconnecting. This service builds one client per selected device through
 * the platform's [RadioLinks], connects and disconnects it, asks it to retry at once when Bluetooth, the network or the
 * selected USB device comes back, keeps it off the radio while a [RadioOperation] needs the port, and publishes its
 * [ConnectionState] to [ServiceStateWriter]. [ConnectionState.Connected] shows only once the app holds the session's
 * config and nodes.
 */
@Suppress("LongParameterList", "TooManyFunctions")
@Single
class SharedRadioInterfaceService(
    private val dispatchers: CoroutineDispatchers,
    private val environment: LinkEnvironmentObserver,
    @Named(PROCESS_LIFECYCLE) private val processLifecycle: Lifecycle,
    private val radioPrefs: RadioPrefs,
<<<<<<< ours
    private val transportFactory: RadioTransportFactory,
    private val pool: RadioTransportPool,
||||||| base
    private val transportFactory: RadioTransportFactory,
=======
    private val links: RadioLinks,
>>>>>>> up
    private val analytics: PlatformAnalytics,
    private val radioOperationLock: RadioOperationLock,
    private val serviceStateWriter: ServiceStateWriter,
) : RadioInterfaceService {

    override val supportedDeviceTypes: List<DeviceType>
        get() = links.supportedDeviceTypes

    override val currentDeviceAddressFlow: StateFlow<String?>
        field: MutableStateFlow<String?> = MutableStateFlow(radioPrefs.devAddr.value)

    private val selectionLock = SynchronizedObject()

    /** Set by the first [setDeviceAddress]; from then on this process owns the selection, not the prefs mirror. */
    private var selectionPublished = false

    private val sessionGenerationCounter = atomic(0L)
    override val sessionGeneration: StateFlow<Long>
        field: MutableStateFlow<Long> = MutableStateFlow(0L)

    override val activeSession: StateFlow<RadioSessionContext?>
        field: MutableStateFlow<RadioSessionContext?> = MutableStateFlow(null)

    /**
     * The session that owns lifecycle completion. [revokeSession] cancels its scope first (admission closes), joins the
     * work already admitted, then clears this token.
     */
    @Volatile private var activeRadioSession: OpenSession? = null

    private val activeLink = MutableStateFlow<ActiveLink?>(null)

    /** Shown when no link is open: Disconnected, or Failed for a selected radio whose link could not open. */
    private val idleState = MutableStateFlow<ConnectionState>(ConnectionState.Disconnected)

    /** The generation whose handshake snapshot the app has installed. */
    private val installedGeneration = MutableStateFlow<Long?>(null)

    /**
<<<<<<< ours
     * Closes admission for [session], waits for its existing suspend operations, then publishes lifecycle completion.
     * The closed gate rejects queued callbacks and new operations immediately; the retained session token prevents a
     * replacement generation from overlapping an admitted database commit.
     */
    private suspend fun revokeTransportSession(session: RadioTransportSession?) {
        if (session == null) return
        withContext(NonCancellable) {
            val drainWaiter =
                synchronized(sessionCallbackLock) {
                    if (activeTransportSession !== session) return@synchronized null
                    sessionAdmissionOpen = false
                    val state = sessionOperationStates[session.generation]
                    if (state == null) {
                        Logger.e { "Session generation ${session.generation} has no operation state at revocation" }
                        null
                    } else if (state.admittedOperations == 0) {
                        null
                    } else {
                        state.drainWaiter ?: CompletableDeferred<Unit>().also { state.drainWaiter = it }
                    }
                }
            if (drainWaiter != null) {
                // The drain must complete before a replacement generation is admitted (DB-atomicity contract), so we
                // keep waiting — but never silently. A lease stuck past the handler timeout means a handler ignored
                // cancellation; these error-level reports are the observability surface for that wedge (this wait
                // previously blocked disconnect()/restart forever with no telemetry at all).
                var waitedMillis = 0L
                while (withTimeoutOrNull(DRAIN_WAIT_LOG_INTERVAL_MILLIS) { drainWaiter.await() } == null) {
                    waitedMillis += DRAIN_WAIT_LOG_INTERVAL_MILLIS
                    val outstanding =
                        synchronized(sessionCallbackLock) {
                            sessionOperationStates[session.generation]?.admittedOperations ?: 0
                        }
                    Logger.e {
                        "Transport teardown blocked ${waitedMillis}ms waiting for $outstanding admitted session " +
                            "operation(s) to release (generation=${session.generation})"
                    }
                }
            }
            val retainedDrainWaiter =
                synchronized(sessionCallbackLock) {
                    if (activeTransportSession === session) {
                        val waiter = removeDrainedSessionStateLocked(session)
                        activeTransportSession = null
                        _activeSession.value = null
                        waiter
                    } else {
                        null
                    }
                }
            retainedDrainWaiter?.complete(Unit)
        }
    }

    // A Channel preserves strict FIFO delivery of incoming radio bytes, which the firmware
    // handshake depends on (initial config packet ordering). A SharedFlow with `launch { emit() }`
    // per packet reorders under concurrent dispatch and breaks config load. trySend never
    // suspends, so handleFromRadio can remain a non-suspend synchronous callback.
    //
    // Bounded rather than UNLIMITED: inbound frames arrive faster than they can be processed under
    // sustained traffic, and an unbounded queue grows with no drop policy at all. At the cap
    // trySend fails and the newest frame is dropped, which keeps the already-queued (earlier)
    // frames and so preserves the ordering the handshake relies on.
    private val _receivedData = Channel<ReceivedRadioFrame>(RECEIVE_QUEUE_CAPACITY)
    override val receivedData: Flow<ReceivedRadioFrame> = _receivedData.receiveAsFlow()

    /** Running count of frames dropped because the queue was full. Diagnostic only; see [enqueueReceivedData]. */
    private var droppedFrameCount = 0L

    private val _meshActivity =
        MutableSharedFlow<MeshActivity>(extraBufferCapacity = 64, onBufferOverflow = BufferOverflow.DROP_OLDEST)
    override val meshActivity: Flow<MeshActivity> = _meshActivity.asFlow()

    private val _connectionError = MutableSharedFlow<String>(extraBufferCapacity = 64)
    override val connectionError: Flow<String> = _connectionError.asFlow()

    private val _transportStatus = MutableStateFlow<TransportStatus?>(null)
    override val transportStatus: StateFlow<TransportStatus?> = _transportStatus.asStateFlow()

    override val serviceScope: CoroutineScope
        get() = _serviceScope

    private var _serviceScope = CoroutineScope(dispatchers.io + SupervisorJob())

    @Volatile private var radioTransport: RadioTransport? = null

    /** Set while the device in use is being switched: the open transport is passed on to the background, not closed. */
    @Volatile private var handOverOnNextStop = false
    private var runningTransportId: InterfaceId? = null
    private var isStarted = false

    /**
     * True while an explicit connection lifecycle is active (set by [connect]/[setDeviceAddress], cleared by
     * [disconnect]). The hardware ([bluetoothRepository.state]) and network ([networkRepository.networkAvailable])
     * listeners and the [checkLiveness] zombie-recovery path consult this to avoid starting a transport the user has
     * torn down — without it, BT/network recovery emissions can wake a transport after explicit disconnect, leaving the
     * app "connected" with no orchestrator collector and an unloaded NodeDB/channels.
     *
     * Guarded by [transportMutex]; every read/write site holds the lock. The @Volatile keeps diagnostic reads honest.
||||||| base
     * Closes admission for [session], waits for its existing suspend operations, then publishes lifecycle completion.
     * The closed gate rejects queued callbacks and new operations immediately; the retained session token prevents a
     * replacement generation from overlapping an admitted database commit.
     */
    private suspend fun revokeTransportSession(session: RadioTransportSession?) {
        if (session == null) return
        withContext(NonCancellable) {
            val drainWaiter =
                synchronized(sessionCallbackLock) {
                    if (activeTransportSession !== session) return@synchronized null
                    sessionAdmissionOpen = false
                    val state = sessionOperationStates[session.generation]
                    if (state == null) {
                        Logger.e { "Session generation ${session.generation} has no operation state at revocation" }
                        null
                    } else if (state.admittedOperations == 0) {
                        null
                    } else {
                        state.drainWaiter ?: CompletableDeferred<Unit>().also { state.drainWaiter = it }
                    }
                }
            if (drainWaiter != null) {
                // The drain must complete before a replacement generation is admitted (DB-atomicity contract), so we
                // keep waiting — but never silently. A lease stuck past the handler timeout means a handler ignored
                // cancellation; these error-level reports are the observability surface for that wedge (this wait
                // previously blocked disconnect()/restart forever with no telemetry at all).
                var waitedMillis = 0L
                while (withTimeoutOrNull(DRAIN_WAIT_LOG_INTERVAL_MILLIS) { drainWaiter.await() } == null) {
                    waitedMillis += DRAIN_WAIT_LOG_INTERVAL_MILLIS
                    val outstanding =
                        synchronized(sessionCallbackLock) {
                            sessionOperationStates[session.generation]?.admittedOperations ?: 0
                        }
                    Logger.e {
                        "Transport teardown blocked ${waitedMillis}ms waiting for $outstanding admitted session " +
                            "operation(s) to release (generation=${session.generation})"
                    }
                }
            }
            val retainedDrainWaiter =
                synchronized(sessionCallbackLock) {
                    if (activeTransportSession === session) {
                        val waiter = removeDrainedSessionStateLocked(session)
                        activeTransportSession = null
                        _activeSession.value = null
                        waiter
                    } else {
                        null
                    }
                }
            retainedDrainWaiter?.complete(Unit)
        }
    }

    // A Channel preserves strict FIFO delivery of incoming radio bytes, which the firmware
    // handshake depends on (initial config packet ordering). A SharedFlow with `launch { emit() }`
    // per packet reorders under concurrent dispatch and breaks config load. trySend never
    // suspends, so handleFromRadio can remain a non-suspend synchronous callback.
    //
    // Bounded rather than UNLIMITED: inbound frames arrive faster than they can be processed under
    // sustained traffic, and an unbounded queue grows with no drop policy at all. At the cap
    // trySend fails and the newest frame is dropped, which keeps the already-queued (earlier)
    // frames and so preserves the ordering the handshake relies on.
    private val _receivedData = Channel<ReceivedRadioFrame>(RECEIVE_QUEUE_CAPACITY)
    override val receivedData: Flow<ReceivedRadioFrame> = _receivedData.receiveAsFlow()

    /** Running count of frames dropped because the queue was full. Diagnostic only; see [enqueueReceivedData]. */
    private var droppedFrameCount = 0L

    private val _meshActivity =
        MutableSharedFlow<MeshActivity>(extraBufferCapacity = 64, onBufferOverflow = BufferOverflow.DROP_OLDEST)
    override val meshActivity: Flow<MeshActivity> = _meshActivity.asFlow()

    private val _connectionError = MutableSharedFlow<String>(extraBufferCapacity = 64)
    override val connectionError: Flow<String> = _connectionError.asFlow()

    private val _transportStatus = MutableStateFlow<TransportStatus?>(null)
    override val transportStatus: StateFlow<TransportStatus?> = _transportStatus.asStateFlow()

    override val serviceScope: CoroutineScope
        get() = _serviceScope

    private var _serviceScope = CoroutineScope(dispatchers.io + SupervisorJob())

    @Volatile private var radioTransport: RadioTransport? = null
    private var runningTransportId: InterfaceId? = null
    private var isStarted = false

    /**
     * True while an explicit connection lifecycle is active (set by [connect]/[setDeviceAddress], cleared by
     * [disconnect]). The hardware ([bluetoothRepository.state]) and network ([networkRepository.networkAvailable])
     * listeners and the [checkLiveness] zombie-recovery path consult this to avoid starting a transport the user has
     * torn down — without it, BT/network recovery emissions can wake a transport after explicit disconnect, leaving the
     * app "connected" with no orchestrator collector and an unloaded NodeDB/channels.
     *
     * Guarded by [transportMutex]; every read/write site holds the lock. The @Volatile keeps diagnostic reads honest.
=======
     * True while the user wants the selected radio connected: set by [connect] and by selecting a radio, cleared by
     * [disconnect] and by deselecting. Guarded by [linkMutex].
>>>>>>> up
     */
    @Volatile private var connectionRequested = false

    /** A firmware update asked for the next Bluetooth link to refresh its GATT cache. */
    private val gattRefreshPending = atomic(false)

    private val linkMutex = Mutex()

    override val meshActivity: Flow<MeshActivity>
        field: MutableSharedFlow<MeshActivity> =
        MutableSharedFlow(extraBufferCapacity = 64, onBufferOverflow = BufferOverflow.DROP_OLDEST)

    override val connectionError: Flow<String>
        field: MutableSharedFlow<String> = MutableSharedFlow(extraBufferCapacity = 64)

    // Text lookup suspends, so one consumer keeps the errors in the order their states arrived.
    // Each reason travels with the address of the link that failed, which some messages name.
    private val connectionErrorReasons = Channel<Pair<TransportDisconnectReason, String>>(Channel.UNLIMITED)

    companion object {
        /** How often [revokeSession] reports a session drain that has not completed. */
        private val DRAIN_WAIT_LOG_INTERVAL = 15.seconds

        /** The handshake stage a link failed at when the app could not install its snapshot. */
        private const val SNAPSHOT_INSTALL_STAGE = "snapshot install"

        private val APP_CONFIGURING = ConnectionState.Configuring(ConfigPhase.Stage2, 1f)
    }

    init {
        publishConnectionState()

        // Mirrors the saved selection so observers (MeshServiceOrchestrator switches the database) see it before any
        // link opens. It stops at the first setDeviceAddress(): prefs commit asynchronously, so a later emission can
        // carry an older selection than the one already published.
        radioPrefs.devAddr
            .onEach { addr ->
                synchronized(selectionLock) { if (!selectionPublished) currentDeviceAddressFlow.value = addr }
            }
            .catch { Logger.e(it) { "radioPrefs.devAddr address-sync flow crashed" } }
            .launchIn(processLifecycle.coroutineScope)
        processLifecycle.coroutineScope.launch(dispatchers.default) {
            for ((reason, address) in connectionErrorReasons) {
                connectionError.emit(connectionErrorText(reason, address))
            }
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun publishConnectionState() {
        combine(
            activeLink.flatMapLatest { it?.link?.connection ?: idleState },
            installedGeneration,
            activeSession,
        ) { sdk, installed, session ->
            // The SDK's Connected is the app's only once the app holds this session's snapshot.
            if (sdk is ConnectionState.Connected && (session == null || installed != session.generation)) {
                APP_CONFIGURING
            } else {
                sdk
            }
        }
            .distinctUntilChanged()
            .onEach { serviceStateWriter.setConnectionState(it) }
            .catch { Logger.e(it) { "Connection state publication failed" } }
            .launchIn(processLifecycle.coroutineScope)
    }

    // ── Session admission ───────────────────────────────────────────────────

    private fun openFor(session: RadioSessionContext): OpenSession? = activeRadioSession?.takeIf {
        it.active.context == session && it.scope.isActive
    }

    override fun isSessionActive(session: RadioSessionContext): Boolean = openFor(session) != null

    override fun sessionScope(session: RadioSessionContext): CoroutineScope? = openFor(session)?.scope

    /** Admits a new session for [active], or null once [active] is no longer the selected radio's open link. */
    private fun admitSession(active: ActiveLink): RadioSessionContext? {
        if (activeLink.value !== active || active.closing) return null
        check(activeRadioSession == null) { "Cannot admit a session while the previous one is still draining" }
        val session = ActiveRadioSession(sessionGenerationCounter.incrementAndGet(), active.address)
        // Derived from the link's scope, so the session's work is a child of the link and ends with it.
        val scope = active.scope + (dispatchers.default + SupervisorJob(active.scope.coroutineContext.job))
        activeRadioSession = OpenSession(session, scope)
        activeSession.value = session.context
        sessionGeneration.value = session.generation
        Logger.i { "Admitted session ${session.generation} for ${active.address.anonymize}" }
        return session.context
    }

    /**
     * Closes admission for [open] by cancelling its scope, joins the operations already admitted, then publishes
     * lifecycle completion. The retained session token prevents a replacement session from overlapping an admitted
     * database commit.
     */
    private suspend fun revokeSession(open: OpenSession?) {
        if (open == null) return
        withContext(NonCancellable) {
            val job = open.scope.coroutineContext.job
            job.cancel()
            // The drain must finish before a replacement session is admitted, so keep waiting, but never silently: a
            // block stuck past the handler timeout means a handler ignored cancellation.
            var waited = Duration.ZERO
            while (withTimeoutOrNull(DRAIN_WAIT_LOG_INTERVAL) { job.join() } == null) {
                waited += DRAIN_WAIT_LOG_INTERVAL
                Logger.e {
                    "Session teardown blocked $waited waiting for ${job.children.count()} admitted session " +
                        "operation(s) to release (generation=${open.active.generation})"
                }
            }
            if (activeRadioSession === open) {
                activeRadioSession = null
                activeSession.value = null
            }
        }
    }

    private fun sessionFor(context: RadioSessionContext): OpenSession? = activeRadioSession?.takeIf {
        it.active.context == context
    }

    /** The host one link's pipeline admits its sessions through; it stops admitting once that link closes. */
    private inner class LinkHost(private val active: ActiveLink) :
        RadioSessionHost,
        RadioInterfaceService by this@SharedRadioInterfaceService {
        override fun openSession(): RadioSessionContext? = admitSession(active)

        override suspend fun closeSession(session: RadioSessionContext) {
            revokeSession(sessionFor(session))
        }

        override fun onSnapshotInstalled(session: RadioSessionContext) {
            installedGeneration.value = session.generation
        }

        // The pipeline cannot close the link it runs on, so the close runs beside it.
        override fun onSnapshotInstallFailed(session: RadioSessionContext) {
            processLifecycle.coroutineScope.launch {
                linkMutex.withLock {
                    if (activeLink.value !== active) return@withLock
                    ignoreExceptionSuspend { closeLinkLocked() }
                    idleState.value =
                        ConnectionState.Failed(MeshtasticException.HandshakeTimeout(SNAPSHOT_INSTALL_STAGE))
                    connectionErrorReasons.trySend(
                        TransportDisconnectReason.HandshakeRecoveryExhausted to active.address,
                    )
                }
            }
        }
    }

    // ── The selected radio's link ───────────────────────────────────────────

    private fun onLinkState(active: ActiveLink, state: ConnectionState) {
        if (state is ConnectionState.Connected) {
            active.connected = true
            active.shownReason = null
        }
        val reason = active.failureReason(state) ?: return
        if (reason == active.shownReason) return
        active.shownReason = reason
        connectionErrorReasons.trySend(reason to active.address)
    }

    /** Opens the selected radio's link and starts its client. Must be called under [linkMutex]. */
    private fun openLinkLocked() {
        val address = getBondedDeviceAddress()
        when {
            activeLink.value != null -> Unit
            radioOperationLock.suppressesTransport -> Logger.d { "No link while an operation holds the port" }
            address == null -> Logger.d { "No valid address to connect to" }
            else -> openLink(address)
        }
    }

    private fun openLink(address: String) {
        val scope = CoroutineScope(dispatchers.io + SupervisorJob())
        val link = safeCatching {
            links.open(address, scope)
        }
            .onFailure { Logger.w(it) { "Could not open a link for ${address.anonymize}" } }
            .getOrNull()
        if (link == null) {
            scope.cancel()
            idleState.value =
                ConnectionState.Failed(MeshtasticException.Transport("No link could be opened for the selected radio"))
            return
        }
        if (gattRefreshPending.value && link.refreshGattCacheOnNextConnect()) gattRefreshPending.value = false
        val active = ActiveLink(address, link, scope)
        activeLink.value = active
        Logger.i { "Opened the link for ${address.anonymize}" }
        active.pipeline = scope.handledLaunch { link.run(LinkHost(active)) }
        link.connection
            .onEach { onLinkState(active, it) }
            .catch { Logger.e(it) { "Link state handling failed for ${address.anonymize}" } }
            .launchIn(scope)
        active.connect = scope.launch {
            // With auto-reconnect on, connect() returns at the first Connected and throws only on Failed, which
            // the state already shows.
            safeCatching { link.connect() }.onFailure { Logger.w { "Connect ended: ${it::class.simpleName}" } }
        }
    }

    /** Drains the open link's session, disconnects its client and releases it. Must be called under [linkMutex]. */
    private suspend fun closeLinkLocked() = withContext(NonCancellable) {
        val active = activeLink.value
        if (active == null) {
            // A link that never opened, or one closed after its install failed, left Failed with nothing to close.
            idleState.value = ConnectionState.Disconnected
            return@withContext
        }
        active.closing = true
        revokeSession(activeRadioSession)
        try {
            active.link.disconnect()
        } finally {
            // The session collector's inline handlers stop here, before a caller switches the database.
            active.pipeline?.cancelAndJoin()
            idleState.value = ConnectionState.Disconnected
            activeLink.value = null
            ignoreExceptionSuspend { active.link.close() }
            active.scope.cancel("link closed")
            Logger.i { "Closed the link for ${active.address.anonymize}" }
        }
    }

    private fun retryNow() {
        activeLink.value?.link?.retryNow()
    }

    private fun initStateListeners() {
        environment.start(currentDeviceAddressFlow, ::retryNow) { suppressed ->
            linkMutex.withLock {
                if (suppressed) {
                    ignoreExceptionSuspend { closeLinkLocked() }
                } else if (connectionRequested) {
                    openLinkLocked()
                }
            }
        }
    }

    override fun connect() {
        processLifecycle.coroutineScope.launch {
            linkMutex.withLock {
                connectionRequested = true
                val active = activeLink.value
                val state = active?.link?.connection?.value
                val stopped =
                    state is ConnectionState.Failed ||
                        (state is ConnectionState.Disconnected && active.connect?.isCompleted == true)
                when {
                    active == null -> openLinkLocked()

                    // A client that failed or stopped gets replaced: its session stream ended with it.
                    stopped -> {
                        ignoreExceptionSuspend { closeLinkLocked() }
                        openLinkLocked()
                    }

                    else -> active.link.retryNow()
                }
            }
        }
        initStateListeners()
    }

    override suspend fun disconnect() {
        linkMutex.withLock {
            connectionRequested = false
<<<<<<< ours
            gattCacheInvalidationRequested.value = false
            ignoreExceptionSuspend { stopTransportLocked() }
        }
    }

    override suspend fun disconnectForSwitch() {
        transportMutex.withLock {
            connectionRequested = false
            gattCacheInvalidationRequested.value = false
            handOverOnNextStop = true
            try {
                ignoreExceptionSuspend { stopTransportLocked() }
            } finally {
                handOverOnNextStop = false
            }
        }
    }

    override suspend fun restartTransport() {
        // CAS BEFORE the mutex, mirroring checkLiveness()'s coordination structure: both
        // restart paths CAS synchronously, one wins, one loses immediately. Performing the
        // CAS inside transportMutex.withLock races checkLiveness's outer
        // `finally { isRestarting = false }` (which runs AFTER mutex release): a queued
        // restartTransport that resumes from mutex.wait can observe isRestarting == false,
        // win the CAS, and produce an extra transport cycle (3 instead of 2) under the JVM's
        // real dispatcher. The loser here observes isRestarting == true and defers to the
        // in-flight cycle. startTransportLocked() is idempotent w.r.t. an existing transport,
        // but the CAS also prevents a double stop/stop race on the teardown side.
        if (!isRestarting.compareAndSet(expect = false, update = true)) {
            Logger.d { "restartTransport: skipped, concurrent restart in progress" }
            return
        }
        try {
            transportMutex.withLock {
                // Silent recovery for app-level handshake stalls. The transport may still be physically
                // up (TCP socket alive, firmware unresponsive to want_config_id), so cycling it in place
                // WITHOUT clearing connectionRequested avoids the split-brain where setDeviceAddress's
                // fast-path would otherwise block same-node reconnect. The caller (MeshConnectionManager)
                // is responsible for the app-level Disconnected flip; this method only cycles the
                // transport and emits the transport-level DeviceSleep -> Connected transitions via
                // callbacks (no Connecting — that is an app-level state, not a transport emission).
                if (!connectionRequested) {
                    Logger.d { "restartTransport: skipped-not-requested" }
                    return@withLock
                }
                if (getBondedDeviceAddress() == null) {
                    Logger.d { "restartTransport: skipped-no-address" }
                    return@withLock
                }
                // Honor the documented "safe no-op when no transport running" contract: environmental
                // stops (network unavailable, BLE disabled) intentionally preserve
                // connectionRequested=true so the recovery listeners above can re-bring-up the
                // transport later. A stale restart job running after such a stop must NOT bypass that
                // recovery path by creating a transport directly via startTransportLocked().
                if (radioTransport == null) {
                    Logger.d { "restartTransport: skipped-no-transport" }
                    return@withLock
                }
                Logger.w { "restartTransport: restarting transport for ${getDeviceAddress()?.anonymize}" }
                // Mirror checkLiveness()'s coordination contract: emit a transport-level
                // Connected -> DeviceSleep transition before the stop/start cycle so
                // transport-level observers see a full DeviceSleep -> Connected cycle when
                // the fresh transport's onConnect() fires and can re-trigger their onConnected
                // logic. The caller (runSiblingHandshakeRecovery) flips the app-level state to
                // Disconnected before invoking restartTransport(), so this emission exists for
                // transport-level coordination, not for app-level StateFlow dedupe. Silent:
                // transient DeviceSleep, not a permanent Disconnected.
                onDisconnect(isPermanent = false)
                // notifyPermanent=false below (no user-facing Disconnected modal — the app-level
                // state machine drives that separately) and sendPoliteDisconnect=false (firmware
                // is unresponsive, writing a goodbye frame into a dead link only delays teardown).
                ignoreExceptionSuspend { stopTransportLocked(notifyPermanent = false, sendPoliteDisconnect = false) }
                // Defense-in-depth mirroring the liveness recovery gate; today all
                // connectionRequested mutators (connect/disconnect/setDeviceAddress) hold
                // transportMutex so this re-check is unreachable, but it guards against future
                // refactors that mutate the gate without serialization.
                if (!connectionRequested) {
                    Logger.d { "restartTransport: aborted, disconnect requested during stop" }
                    return@withLock
                }
                // Drop whatever the dead session left queued before admitting the replacement. The consumer discards
                // stale-generation frames on dequeue, but they still occupy slots until then — and now that the queue
                // is bounded, a backlog carried across the cycle can make the fresh session's handshake frames fail
                // trySend. `MeshServiceOrchestrator.start()` drains for its own stop/start path, but a transport-level
                // restart does not go through it, so the drain has to happen here too.
                resetReceivedBuffer()
                // startTransportLocked() re-validates the selected address (no-op if null) and emits
                // Connected through the transport callbacks (via the new transport's onConnect) once
                // the fresh transport comes up — there is no Connecting emission at the transport
                // layer (that is an app-level state owned by MeshConnectionManager).
                startTransportLocked()
                Logger.i { "restartTransport: completed" }
            }
        } finally {
            isRestarting.value = false
||||||| base
            gattCacheInvalidationRequested.value = false
            ignoreExceptionSuspend { stopTransportLocked() }
        }
    }

    override suspend fun restartTransport() {
        // CAS BEFORE the mutex, mirroring checkLiveness()'s coordination structure: both
        // restart paths CAS synchronously, one wins, one loses immediately. Performing the
        // CAS inside transportMutex.withLock races checkLiveness's outer
        // `finally { isRestarting = false }` (which runs AFTER mutex release): a queued
        // restartTransport that resumes from mutex.wait can observe isRestarting == false,
        // win the CAS, and produce an extra transport cycle (3 instead of 2) under the JVM's
        // real dispatcher. The loser here observes isRestarting == true and defers to the
        // in-flight cycle. startTransportLocked() is idempotent w.r.t. an existing transport,
        // but the CAS also prevents a double stop/stop race on the teardown side.
        if (!isRestarting.compareAndSet(expect = false, update = true)) {
            Logger.d { "restartTransport: skipped, concurrent restart in progress" }
            return
        }
        try {
            transportMutex.withLock {
                // Silent recovery for app-level handshake stalls. The transport may still be physically
                // up (TCP socket alive, firmware unresponsive to want_config_id), so cycling it in place
                // WITHOUT clearing connectionRequested avoids the split-brain where setDeviceAddress's
                // fast-path would otherwise block same-node reconnect. The caller (MeshConnectionManager)
                // is responsible for the app-level Disconnected flip; this method only cycles the
                // transport and emits the transport-level DeviceSleep -> Connected transitions via
                // callbacks (no Connecting — that is an app-level state, not a transport emission).
                if (!connectionRequested) {
                    Logger.d { "restartTransport: skipped-not-requested" }
                    return@withLock
                }
                if (getBondedDeviceAddress() == null) {
                    Logger.d { "restartTransport: skipped-no-address" }
                    return@withLock
                }
                // Honor the documented "safe no-op when no transport running" contract: environmental
                // stops (network unavailable, BLE disabled) intentionally preserve
                // connectionRequested=true so the recovery listeners above can re-bring-up the
                // transport later. A stale restart job running after such a stop must NOT bypass that
                // recovery path by creating a transport directly via startTransportLocked().
                if (radioTransport == null) {
                    Logger.d { "restartTransport: skipped-no-transport" }
                    return@withLock
                }
                Logger.w { "restartTransport: restarting transport for ${getDeviceAddress()?.anonymize}" }
                // Mirror checkLiveness()'s coordination contract: emit a transport-level
                // Connected -> DeviceSleep transition before the stop/start cycle so
                // transport-level observers see a full DeviceSleep -> Connected cycle when
                // the fresh transport's onConnect() fires and can re-trigger their onConnected
                // logic. The caller (runSiblingHandshakeRecovery) flips the app-level state to
                // Disconnected before invoking restartTransport(), so this emission exists for
                // transport-level coordination, not for app-level StateFlow dedupe. Silent:
                // transient DeviceSleep, not a permanent Disconnected.
                onDisconnect(isPermanent = false)
                // notifyPermanent=false below (no user-facing Disconnected modal — the app-level
                // state machine drives that separately) and sendPoliteDisconnect=false (firmware
                // is unresponsive, writing a goodbye frame into a dead link only delays teardown).
                ignoreExceptionSuspend { stopTransportLocked(notifyPermanent = false, sendPoliteDisconnect = false) }
                // Defense-in-depth mirroring the liveness recovery gate; today all
                // connectionRequested mutators (connect/disconnect/setDeviceAddress) hold
                // transportMutex so this re-check is unreachable, but it guards against future
                // refactors that mutate the gate without serialization.
                if (!connectionRequested) {
                    Logger.d { "restartTransport: aborted, disconnect requested during stop" }
                    return@withLock
                }
                // Drop whatever the dead session left queued before admitting the replacement. The consumer discards
                // stale-generation frames on dequeue, but they still occupy slots until then — and now that the queue
                // is bounded, a backlog carried across the cycle can make the fresh session's handshake frames fail
                // trySend. `MeshServiceOrchestrator.start()` drains for its own stop/start path, but a transport-level
                // restart does not go through it, so the drain has to happen here too.
                resetReceivedBuffer()
                // startTransportLocked() re-validates the selected address (no-op if null) and emits
                // Connected through the transport callbacks (via the new transport's onConnect) once
                // the fresh transport comes up — there is no Connecting emission at the transport
                // layer (that is an app-level state owned by MeshConnectionManager).
                startTransportLocked()
                Logger.i { "restartTransport: completed" }
            }
        } finally {
            isRestarting.value = false
=======
            gattRefreshPending.value = false
            ignoreExceptionSuspend { closeLinkLocked() }
>>>>>>> up
        }
    }

    override fun requestGattCacheInvalidationOnNextConnect() {
        val applied = activeLink.value?.link?.refreshGattCacheOnNextConnect() == true
        gattRefreshPending.value = !applied
        Logger.d { "GATT cache refresh requested for the next Bluetooth connect" }
    }

    override val mockTransportEnabled: StateFlow<Boolean>
        get() = links.mockTransportEnabled

    override val isReplayTransportAvailable: Boolean
        get() = links.isReplayTransportAvailable

    override fun toInterfaceAddress(interfaceId: InterfaceId, rest: String): String =
        links.toInterfaceAddress(interfaceId, rest)

    override fun getDeviceAddress(): String? = currentDeviceAddressFlow.value

    private fun getBondedDeviceAddress(): String? = getDeviceAddress()?.takeIf(links::isAddressValid)

    override fun setDeviceAddress(deviceAddr: String?): Boolean {
        val sanitized = if (deviceAddr == "n" || deviceAddr.isNullOrBlank()) null else deviceAddr

        val active = activeLink.value
        if (
            active != null && active.address == sanitized && active.link.connection.value is ConnectionState.Connected
        ) {
            Logger.w { "Ignoring setBondedDevice ${active.address.anonymize}, already using that device" }
            return false
        }

        val previousAddress = getBondedDeviceAddress()
        analytics.track("mesh_bond")
        Logger.d { "Setting bonded device to ${sanitized?.anonymize}" }
        radioPrefs.setDevAddr(sanitized)
        synchronized(selectionLock) {
            selectionPublished = true
            currentDeviceAddressFlow.value = sanitized
        }

        processLifecycle.coroutineScope.launch {
            linkMutex.withLock {
                // A real address arms the connection, so environment observers cannot race the switch into a down
                // state; a deselect clears it, so nothing can bring back a radio the user put away.
                connectionRequested = sanitized != null
                if (sanitized != null && previousAddress != null && sanitized != previousAddress) {
<<<<<<< ours
                    gattCacheInvalidationRequested.value = false
                }
                // Switching to another device hands the open connection to the background; a plain deselect closes it.
                handOverOnNextStop = sanitized != null && previousAddress != sanitized
                ignoreExceptionSuspend { stopTransportLocked() }
                handOverOnNextStop = false
                if (sanitized != null) {
                    // setDeviceAddress() is fire-and-forget. startTransportLocked() has already rolled back any
                    // partially admitted session, so contain a recoverable factory failure instead of crashing the
                    // process-lifecycle scope. Explicit suspend restart callers still receive their failures.
                    ignoreExceptionSuspend { startTransportLocked() }
||||||| base
                    gattCacheInvalidationRequested.value = false
                }
                ignoreExceptionSuspend { stopTransportLocked() }
                if (sanitized != null) {
                    // setDeviceAddress() is fire-and-forget. startTransportLocked() has already rolled back any
                    // partially admitted session, so contain a recoverable factory failure instead of crashing the
                    // process-lifecycle scope. Explicit suspend restart callers still receive their failures.
                    ignoreExceptionSuspend { startTransportLocked() }
=======
                    gattRefreshPending.value = false
>>>>>>> up
                }
                ignoreExceptionSuspend { closeLinkLocked() }
                if (sanitized != null) openLinkLocked()
            }
        }
        initStateListeners()
        return true
    }

<<<<<<< ours
    /**
     * Waits out the pause before the same device is opened again and attaches the app view to its transport. A failed
     * factory call consumed a generation that may already have reached observers. Keep the generation monotonic, but
     * revoke the admitted session and every transport-lifecycle field before rethrowing the original failure. A later
     * retry will receive a strictly newer generation.
     */
    @Suppress("TooGenericExceptionCaught", "SuspendFunSwallowedCancellation")
    private suspend fun attachOrRevoke(
        address: String,
        session: RadioTransportSession,
        service: RadioInterfaceService,
        stateBeforeStart: ConnectionState,
    ): RadioTransportPool.PooledRadioTransport {
        suspend fun abandonAdmission() {
            revokeTransportSession(session)
            radioTransport = null
            runningTransportId = null
            isStarted = false
            _connectionState.value = stateBeforeStart
        }
        try {
            pool.awaitReopenGap(address)
            return pool.attachForeground(address, service)
        } catch (failure: Throwable) {
            // Every failure, a cancellation included, is rethrown as it is after the admission is given back.
            abandonAdmission()
            throw failure
        }
    }

    /** Must be called under [transportMutex]. */
    @Suppress("TooGenericExceptionCaught")
    private suspend fun startTransportLocked() {
        if (radioTransport != null) return
||||||| base
    /** Must be called under [transportMutex]. */
    @Suppress("TooGenericExceptionCaught")
    private suspend fun startTransportLocked() {
        if (radioTransport != null) return
=======
    // ── Session-bound client access ─────────────────────────────────────────
>>>>>>> up

    override fun clientForSession(session: RadioSessionContext): RadioClient? =
        if (isSessionActive(session)) activeLink.value?.link?.client else null

<<<<<<< ours
        if (address == null) {
            Logger.d { "No valid address to connect to" }
            return
        }

        // Build a fresh per-instance session and admit it BEFORE constructing the transport so the wrapper captures
        // the new session. Bumping the public generation also signals downstream consumers (e.g.
        // RadioControllerImpl)
        // to invalidate session-scoped state from any previous transport instance.
        val generation = sessionGenerationCounter.incrementAndGet()
        val session = RadioTransportSession(generation = generation, address = address)
        synchronized(sessionCallbackLock) {
            check(activeTransportSession == null && sessionOperationStates.isEmpty()) {
                "Cannot admit a transport while the previous session is still draining"
            }
            sessionOperationStates[generation] = SessionOperationState()
            activeTransportSession = session
            sessionAdmissionOpen = true
            _activeSession.value = session.context
            _sessionGeneration.value = generation
        }
        val sessionBoundService = SessionBoundRadioInterfaceService(session)
        val connectionStateBeforeStart = _connectionState.value

        Logger.i { "Starting radio transport for ${address.anonymize} (generation=$generation)" }
        val newTransport = attachOrRevoke(address, session, sessionBoundService, connectionStateBeforeStart)
        val published =
            synchronized(sessionCallbackLock) {
                if (activeTransportSession !== session || !sessionAdmissionOpen) {
                    // A replaced or cleared token has no revoker left to reclaim this generation's operation state.
                    // A closed gate with a matching token means revokeTransportSession is mid-flight; it owns removal
                    // inside its NonCancellable block, so do not remove the entry here.
                    if (activeTransportSession !== session) sessionOperationStates.remove(generation)
                    false
                } else {
                    radioTransport = newTransport
                    true
                }
            }
        if (!published) {
            // Revocation already closed this session's admission and owns the canonical lifecycle rollback. Do not
            // restore connectionStateBeforeStart here; that would overwrite the newer teardown state.
            val publicationFailure =
                IllegalStateException("Transport session was revoked before its transport could be published")
            try {
                withContext(NonCancellable) { newTransport.close() }
            } catch (closeFailure: Exception) {
                if (closeFailure is CancellationException) currentCoroutineContext().ensureActive()
                publicationFailure.addSuppressed(closeFailure)
            }
            throw publicationFailure
        }
        runningTransportId = DeviceAddress.parse(address)?.interfaceId
        isStarted = true
        startHeartbeat()
        // A transport taken over from the background is already connected: the app is told now that it holds it.
        newTransport.announceIfConnected()
||||||| base
        if (address == null) {
            Logger.d { "No valid address to connect to" }
            return
        }

        // Build a fresh per-instance session and admit it BEFORE constructing the transport so the wrapper captures
        // the new session. Bumping the public generation also signals downstream consumers (e.g.
        // RadioControllerImpl)
        // to invalidate session-scoped state from any previous transport instance.
        val generation = sessionGenerationCounter.incrementAndGet()
        val session = RadioTransportSession(generation = generation, address = address)
        synchronized(sessionCallbackLock) {
            check(activeTransportSession == null && sessionOperationStates.isEmpty()) {
                "Cannot admit a transport while the previous session is still draining"
            }
            sessionOperationStates[generation] = SessionOperationState()
            activeTransportSession = session
            sessionAdmissionOpen = true
            _activeSession.value = session.context
            _sessionGeneration.value = generation
        }
        val sessionBoundService = SessionBoundRadioInterfaceService(session)
        val connectionStateBeforeStart = _connectionState.value

        Logger.i { "Starting radio transport for ${address.anonymize} (generation=$generation)" }
        val newTransport =
            try {
                transportFactory.createTransport(address, sessionBoundService)
            } catch (failure: Throwable) {
                // A failed factory call consumed a generation that may already have reached observers. Keep the
                // generation monotonic, but revoke the admitted session and every transport-lifecycle field before
                // rethrowing the original failure. A later retry will receive a strictly newer generation.
                revokeTransportSession(session)
                radioTransport = null
                runningTransportId = null
                isStarted = false
                _connectionState.value = connectionStateBeforeStart
                throw failure
            }
        val published =
            synchronized(sessionCallbackLock) {
                if (activeTransportSession !== session || !sessionAdmissionOpen) {
                    // A replaced or cleared token has no revoker left to reclaim this generation's operation state.
                    // A closed gate with a matching token means revokeTransportSession is mid-flight; it owns removal
                    // inside its NonCancellable block, so do not remove the entry here.
                    if (activeTransportSession !== session) sessionOperationStates.remove(generation)
                    false
                } else {
                    radioTransport = newTransport
                    true
                }
            }
        if (!published) {
            // Revocation already closed this session's admission and owns the canonical lifecycle rollback. Do not
            // restore connectionStateBeforeStart here; that would overwrite the newer teardown state.
            val publicationFailure =
                IllegalStateException("Transport session was revoked before its transport could be published")
            try {
                withContext(NonCancellable) { newTransport.close() }
            } catch (closeFailure: Exception) {
                if (closeFailure is CancellationException) currentCoroutineContext().ensureActive()
                publicationFailure.addSuppressed(closeFailure)
            }
            throw publicationFailure
        }
        runningTransportId = DeviceAddress.parse(address)?.interfaceId
        isStarted = true
        startHeartbeat()
=======
    @OptIn(ExperimentalCoroutinesApi::class)
    override fun adminSessionStatus(node: NodeId): Flow<AdminSessionStatus> = activeLink.flatMapLatest {
        it?.link?.client?.adminSessionStatus(node) ?: flowOf(AdminSessionStatus.NoSession)
>>>>>>> up
    }

    override fun requestNodeDbRefresh(session: RadioSessionContext): Boolean =
        clientForSession(session)?.requestNodeDbRefresh() == true

<<<<<<< ours
    /** Completes teardown after admission closes, even if its requester is cancelled while leases drain. */
    private suspend fun finishTransportTeardown(notifyPermanent: Boolean, sendPoliteDisconnect: Boolean) {
        val currentTransport = radioTransport
        val currentSession = synchronized(sessionCallbackLock) { activeTransportSession }
        // Reject queued callbacks and new suspend work immediately, then drain existing leases before admitting a
        // replacement generation or closing the old transport.
        revokeTransportSession(currentSession)
        heartbeatJob?.cancel()
        heartbeatJob = null
        Logger.i { "Stopping transport $currentTransport" }
        // Best-effort polite goodbye: tell the firmware we're disconnecting on purpose so it can
        // tear down its side of the link cleanly instead of relying on timeouts / hardware events.
        // Session admission is already revoked, so normal packets cannot race behind this direct transport write.
        // Skip only when already Disconnected; firmware can still consume the goodbye while handshaking or sleeping,
        // so it's worth sending in every other state. The send is fire-and-forget through the
        // transport's own scope; the drain delay gives async transports a window to flush before
        // close() cancels their write scope. BLE's retry path backs off 500ms, so this window
        // also covers one retry on flaky GATT links.
        val pooled = currentTransport as? RadioTransportPool.PooledRadioTransport
        // Switching to another device keeps this one connected: the background collector takes the open transport over
        // (it may only start listening a moment later, the pool keeps the connection open for that).
        val handOverTo = pooled.takeIf { handOverOnNextStop }
        val handOver = handOverTo != null
        if (handOver) Logger.i { "Switching device: the connection stays open and goes to the background" }
        try {
            if (
                sendPoliteDisconnect &&
                !handOver &&
                currentTransport != null &&
                _connectionState.value != ConnectionState.Disconnected
            ) {
                ignoreExceptionSuspend {
                    currentTransport.handleSendToRadio(
                        ToRadio.Builder().also { wb -> wb.disconnect = true }.build().encode(),
                    )
                    delay(POLITE_DISCONNECT_DRAIN_MS)
                }
            }
        } finally {
            isStarted = false
            radioTransport = null
            runningTransportId = null
            // Admission is already revoked, so no late status from the stopped transport can land after this.
            _transportStatus.value = null
            try {
                if (handOverTo != null) handOverTo.release(handOver = true) else currentTransport?.close()
            } finally {
                _serviceScope.cancel("stopping transport")
                _serviceScope = CoroutineScope(dispatchers.io + SupervisorJob())

                if (notifyPermanent && currentTransport != null) {
                    onDisconnect(isPermanent = true)
                }
            }
        }
||||||| base
    /** Completes teardown after admission closes, even if its requester is cancelled while leases drain. */
    private suspend fun finishTransportTeardown(notifyPermanent: Boolean, sendPoliteDisconnect: Boolean) {
        val currentTransport = radioTransport
        val currentSession = synchronized(sessionCallbackLock) { activeTransportSession }
        // Reject queued callbacks and new suspend work immediately, then drain existing leases before admitting a
        // replacement generation or closing the old transport.
        revokeTransportSession(currentSession)
        heartbeatJob?.cancel()
        heartbeatJob = null
        Logger.i { "Stopping transport $currentTransport" }
        // Best-effort polite goodbye: tell the firmware we're disconnecting on purpose so it can
        // tear down its side of the link cleanly instead of relying on timeouts / hardware events.
        // Session admission is already revoked, so normal packets cannot race behind this direct transport write.
        // Skip only when already Disconnected; firmware can still consume the goodbye while handshaking or sleeping,
        // so it's worth sending in every other state. The send is fire-and-forget through the
        // transport's own scope; the drain delay gives async transports a window to flush before
        // close() cancels their write scope. BLE's retry path backs off 500ms, so this window
        // also covers one retry on flaky GATT links.
        try {
            if (
                sendPoliteDisconnect &&
                currentTransport != null &&
                _connectionState.value != ConnectionState.Disconnected
            ) {
                ignoreExceptionSuspend {
                    currentTransport.handleSendToRadio(
                        ToRadio.Builder().also { wb -> wb.disconnect = true }.build().encode(),
                    )
                    delay(POLITE_DISCONNECT_DRAIN_MS)
                }
            }
        } finally {
            isStarted = false
            radioTransport = null
            runningTransportId = null
            // Admission is already revoked, so no late status from the stopped transport can land after this.
            _transportStatus.value = null
            try {
                currentTransport?.close()
            } finally {
                _serviceScope.cancel("stopping transport")
                _serviceScope = CoroutineScope(dispatchers.io + SupervisorJob())

                if (notifyPermanent && currentTransport != null) {
                    onDisconnect(isPermanent = true)
                }
            }
        }
=======
    /** Runs [send] on [session]'s client while that session owns admission; teardown does not wait for the handoff. */
    private inline fun <T> withAdmittedClient(session: RadioSessionContext?, send: (ActiveLink) -> T?): T? {
        val open = activeRadioSession?.takeIf { it.scope.isActive && (session == null || it.active.context == session) }
        val link = activeLink.value
        if (open == null || link == null) return null
        return safeCatching { send(link) }.onFailure { Logger.w(it) { "Active session handoff failed" } }.getOrNull()
>>>>>>> up
    }

    override fun sendPaced(session: RadioSessionContext, packet: MeshPacket): PacedMessageHandle? =
        withAdmittedClient(session) { it.link.client.sendPaced(packet) }

    override fun tryLockdown(session: RadioSessionContext, auth: LockdownAuth): Boolean {
        val sent = withAdmittedClient(session) { it.link.client.tryLockdown(auth) } == true
        if (sent) meshActivity.tryEmit(MeshActivity.Send)
        return sent
    }

    override suspend fun deliverMqttProxy(message: MqttClientProxyMessage): Boolean {
        val sent = withAdmittedClient(null) { it.link.client.mqttProxy.deliver(message) } == true
        if (sent) meshActivity.tryEmit(MeshActivity.Send)
        return sent
    }

    override fun reportReceiveActivity() {
        meshActivity.tryEmit(MeshActivity.Receive)
    }

    override fun reportSendActivity() {
        meshActivity.tryEmit(MeshActivity.Send)
    }
}
