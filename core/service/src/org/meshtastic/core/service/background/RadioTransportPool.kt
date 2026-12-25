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
package org.meshtastic.core.service.background

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.binding
import kotlinx.atomicfu.locks.SynchronizedObject
import kotlinx.atomicfu.locks.synchronized
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import okio.ByteString.Companion.toByteString
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.common.profile.RadioClaimControls
import org.meshtastic.core.common.profile.RadioRelayControls
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.di.CoroutineDispatchers
import org.meshtastic.core.repository.RadioTransportSource
import org.meshtastic.core.repository.SharedForegroundTransport
import org.meshtastic.core.repository.SharedRadioTransports
import org.meshtastic.proto.ToRadio
import org.meshtastic.sdk.Frame
import org.meshtastic.sdk.RadioTransport
import org.meshtastic.sdk.TransportIdentity
import org.meshtastic.sdk.TransportState
import org.meshtastic.sdk.WireFraming
import kotlin.time.TimeSource

/** What the background collector hears from a pooled connection. Frames are the bare protobuf, without the header. */
interface PooledRadioListener {
    fun onConnect()

    fun onDisconnect(errorMessage: String?)

    fun handleFromRadio(bytes: ByteArray)
}

/** A separate window using a device through this one: it gets the radio's frames and hears when the link ends. */
class RelayEnd(val onFrame: (ByteArray) -> Unit, val onLost: () -> Unit)

/**
 * The pool of connections (MT_SW): exactly one transport per device address. The app view (the foreground, one device
 * at a time, driven by the SDK client) and the quiet background collector (every saved device) are only two consumers
 * of the same transport. Switching the device in use passes the already open transport from one consumer to the other,
 * so a device is never disconnected and connected again just because the app starts to show it, and two transports to
 * the same device never exist (BLE and TCP devices drop such a second connection).
 *
 * Frames go to the foreground consumer when there is one, otherwise to the background consumer. The pool never
 * reconnects by itself: a lost connection is reported, and whoever wants the device attaches again.
 */
@Suppress("TooManyFunctions")
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class, binding = binding<SharedRadioTransports>())
class RadioTransportPool(private val source: RadioTransportSource, private val dispatchers: CoroutineDispatchers) :
    SharedRadioTransports {
    /** How long a just-closed device waits before it is opened again; tests set it to 0 (their clock is virtual). */
    internal var reopenGapMs: Long = REOPEN_GAP_MS
    internal var silenceLimitMs: Long = SILENCE_LIMIT_MS

    private val lock = SynchronizedObject()
    private val poolScope = CoroutineScope(SupervisorJob() + dispatchers.io)
    private val entries = mutableMapOf<String, Entry>()
    private val live = MutableStateFlow<Set<String>>(emptySet())

    /** When (monotonic, ms) the transport of an address was closed last. */
    private val closedAt = mutableMapOf<String, Long>()

    private val frameTaps = mutableMapOf<String, (String, ByteArray) -> Unit>()

    override fun setFrameTap(key: String, tap: (address: String, payload: ByteArray) -> Unit) {
        synchronized(lock) { frameTaps[key] = tap }
    }

    /** Addresses of devices whose transport is connected right now (shown or in the background). */
    val connectedAddresses: StateFlow<Set<String>> = live

    private inner class Entry(val address: String, val transport: RadioTransport) {
        val scope = CoroutineScope(SupervisorJob() + dispatchers.io)
        val mirror = RadioStateMirror()
        var foreground: Foreground? = null
        var background: PooledRadioListener? = null
        val relays = mutableListOf<RelayEnd>()
        var connected = false
        var opening: CompletableDeferred<Unit>? = null
        var sendFailures = 0

        /** One writer at a time: two frames written together damage the buffer of the stream and end the link. */
        val writing = Mutex()

        /** How many frames the radio has sent over this transport; told in the log when the link ends. */
        var framesHeard = 0

        // Silence check of a background connection: when the radio was last heard and what was sent since then.
        var heardAt = 0L
        var unanswered = 0
    }

    private fun publish() {
        live.value = synchronized(lock) { entries.values.filter { it.connected }.map { it.address }.toSet() }
    }

    /** Gives the radio a moment after its connection was closed before the same device is opened again. */
    suspend fun awaitReopenGap(address: String) {
        val wait =
            synchronized(lock) {
                if (entries.containsKey(address)) return
                val closed = closedAt[address] ?: return
                reopenGapMs - (monotonicMillis() - closed)
            }
        if (wait > 0) {
            Logger.i { "Waiting $wait ms before opening the same device again" }
            delay(wait)
        }
    }

    /** The entry of [address], made when there is none. Created under the lock so a device never has two. */
    private fun entryFor(address: String): Entry? = synchronized(lock) {
        entries[address]
            ?: transportFor(address)?.let { Entry(address, it).also { e -> entries[address] = e } }
    }

    /** A separate window reaches its device through the main one, never by a link of its own. */
    private fun transportFor(address: String): RadioTransport? {
        val relay = RadioRelayControls.current?.takeUnless { AppProfiles.isMain }
        return if (relay != null) RelayRadioTransport(relay, address) else source.transportFor(address)
    }

    /** Connects the transport of [entry] once; later callers wait for the same attempt. */
    @Suppress("SuspendFunSwallowedCancellation") // The launched connect passes the cancellation on and rethrows it.
    private suspend fun open(entry: Entry, timeoutMs: Long? = null) {
        var mine = false
        val attempt =
            synchronized(lock) {
                if (entry.connected) return
                entry.opening
                    ?: CompletableDeferred<Unit>().also {
                        entry.opening = it
                        mine = true
                    }
            }
        if (mine) {
            entry.scope.launch {
                try {
                    // iPhone and iPad: the pending Bluetooth request must stay with the system, with no time limit,
                    // because only it wakes the suspended app when the device comes back.
                    if (timeoutMs != null) source.awaitBackgroundReady(entry.address)
                    // MT_SW: a device open in another window or browser tab is left to it.
                    if (RadioClaimControls.current?.claim(entry.address) == false) {
                        error("This device is open in another window")
                    }
                    if (timeoutMs == null) {
                        entry.transport.connect()
                    } else {
                        // A Bluetooth connect to a device that is asleep or out of range may wait forever: end it.
                        val done = withTimeoutOrNull(timeoutMs) { entry.transport.connect() }
                        if (done == null) {
                            Logger.w { "Pooled connection: no answer within $timeoutMs ms, giving up this attempt" }
                            error("Connecting took longer than $timeoutMs ms")
                        }
                    }
                    synchronized(lock) {
                        entry.connected = true
                        entry.heardAt = monotonicMillis()
                        entry.unanswered = 0
                    }
                    publish()
                    Logger.i { "Pooled connection open" }
                    listen(entry)
                    attempt.complete(Unit)
                    val listener = synchronized(lock) { entry.background.takeIf { entry.foreground == null } }
                    listener?.onConnect()
                } catch (e: CancellationException) {
                    if (!currentCoroutineContext().isActive) {
                        attempt.cancel(e)
                        throw e
                    }
                    // The transport cancelled its own attempt: that is a failure, or the entry would wait forever.
                    Logger.w(e) { "Pooled connection: the attempt was cancelled by the transport" }
                    attempt.completeExceptionally(IllegalStateException("Connection attempt cancelled", e))
                    drop(entry, e)
                } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                    Logger.w(e) { "Pooled connection failed to open" }
                    attempt.completeExceptionally(e)
                    drop(entry, e)
                }
            }
        }
        attempt.await()
    }

    private fun listen(entry: Entry) {
        entry.scope.launch {
            try {
                entry.transport.frames().collect { frame -> deliver(entry, frame) }
                drop(entry, null)
            } catch (e: CancellationException) {
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                drop(entry, e)
            }
        }
        entry.scope.launch {
            val ended = entry.transport.state.first { it is TransportState.Error || it is TransportState.Disconnected }
            drop(entry, (ended as? TransportState.Error)?.cause)
        }
    }

    private fun deliver(entry: Entry, frame: Frame) {
        val payload = frame.bytes.substring(WireFraming.HEADER_SIZE).toByteArray()
        val first =
            synchronized(lock) {
                entry.heardAt = monotonicMillis()
                entry.unanswered = 0
                entry.framesHeard++ == 0
            }
        if (first) Logger.i { "Pooled connection: first frame from the radio" }
        entry.mirror.onFromRadio(payload)
        synchronized(lock) { entry.relays.toList() }.forEach { it.onFrame(payload) }
        val (front, back) = synchronized(lock) { entry.foreground to entry.background }
        if (front == null) {
            back?.handleFromRadio(payload)
        } else {
            front.frames.trySend(frame)
            synchronized(lock) { frameTaps.values.toList() }
                .forEach { tap ->
                    safeCatching { tap(entry.address, payload) }
                        .onFailure { Logger.w(it) { "A frame tap could not take a frame" } }
                }
        }
    }

    /** The connection of [entry] is gone: both consumers hear about it and the transport is closed. */
    private fun drop(entry: Entry, cause: Throwable?) {
        var front: Foreground? = null
        var back: PooledRadioListener? = null
        var relays = emptyList<RelayEnd>()
        synchronized(lock) {
            if (entries[entry.address] !== entry) return
            entries.remove(entry.address)
            closedAt[entry.address] = monotonicMillis()
            entry.connected = false
            front = entry.foreground
            back = entry.background
            entry.foreground = null
            entry.background = null
            relays = entry.relays.toList()
            entry.relays.clear()
        }
        Logger.i { "Pooled connection ended (error=${cause != null}, frames heard=${entry.framesHeard})" }
        entry.mirror.reset()
        publish()
        front?.lost(cause)
        back?.onDisconnect(cause?.message)
        relays.forEach { it.onLost() }
        poolScope.launch { shutDown(entry) }
    }

    private suspend fun shutDown(entry: Entry) {
        Logger.i { "Pooled connection: closing, frames heard=${entry.framesHeard}" }
        withContext(NonCancellable) {
            try {
                entry.transport.disconnect()
            } catch (e: CancellationException) {
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                Logger.w(e) { "Closing a transport failed" }
            }
            entry.scope.cancel()
            // Only when the same device has not been opened again in the meantime.
            synchronized(lock) {
                if (!entries.containsKey(entry.address)) RadioClaimControls.current?.release(entry.address)
            }
        }
    }

    /** The background collector listens to [address] while the device is not in use. */
    fun attachBackground(address: String, listener: PooledRadioListener): Boolean {
        val entry = entryFor(address) ?: return false
        val alreadyOpen =
            synchronized(lock) {
                entry.background = listener
                entry.connected && entry.foreground == null
            }
        if (alreadyOpen) {
            listener.onConnect()
        } else {
            poolScope.launch {
                // A failed attempt has already been reported to the listener by drop().
                safeCatching { open(entry, BACKGROUND_CONNECT_TIMEOUT_MS) }
            }
        }
        return true
    }

    /**
     * The background collector sends through here. Its request for the configuration is not passed to a radio that is
     * already configured: a Wi-Fi radio does not answer a second request on the same connection.
     */
    fun sendFromBackground(address: String, bytes: ByteArray): Boolean {
        val entry = synchronized(lock) { entries[address] } ?: return false
        val answeredByTheCopy = entry.mirror.isComplete && wantedConfiguration(bytes) != 0
        return answeredByTheCopy || send(address, bytes)
    }

    /** Queues the bare protobuf [bytes] on the connection of [address]; false when it is not connected. */
    @Suppress("ReturnCount")
    fun send(address: String, bytes: ByteArray): Boolean {
        val entry = synchronized(lock) { entries[address]?.takeIf { it.connected } } ?: return false
        if (bytes.size > WireFraming.MAX_PAYLOAD_SIZE) return false
        entry.scope.launch {
            try {
                write(entry, frameOf(bytes))
                synchronized(lock) { entry.sendFailures = 0 }
                dropIfSilent(entry)
            } catch (e: CancellationException) {
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                val (failures, quiet) =
                    synchronized(lock) {
                        entry.sendFailures += 1
                        entry.sendFailures to (entry.foreground == null)
                    }
                Logger.w(e) { "Sending through a pooled connection failed ($failures in a row)" }
                // A link that died without saying so: only the failed sends (the heartbeat) show it.
                if (quiet && failures >= MAX_SEND_FAILURES) {
                    Logger.w { "Pooled connection: treated as lost after $failures failed sends" }
                    drop(entry, e)
                }
            }
        }
        return true
    }

    private suspend fun write(entry: Entry, frame: Frame) = entry.writing.withLock { entry.transport.send(frame) }

    /**
     * A radio answers the heartbeat, so a link that takes several sends and gives nothing back is dead even though
     * sending still succeeds. Counted per send and not by a timer: a suspended app sends nothing, so waking up does not
     * look like silence. The connection in use has its own check.
     */
    private fun dropIfSilent(entry: Entry) {
        val silentMs =
            synchronized(lock) {
                if (entry.foreground != null || entry.background == null) return
                entry.unanswered += 1
                val silent = monotonicMillis() - entry.heardAt
                if (entry.unanswered < MIN_UNANSWERED_SENDS || silent < silenceLimitMs) return
                silent
            }
        Logger.w { "Pooled connection: nothing heard for ${silentMs / MS_PER_SECOND} s, treated as lost" }
        drop(entry, IllegalStateException("No data from the device"))
    }

    /** The background collector no longer wants [address]. The transport is closed unless the app view uses it. */
    suspend fun detachBackground(address: String, listener: PooledRadioListener) {
        val toClose =
            synchronized(lock) {
                val entry = entries[address] ?: return
                if (entry.background === listener) entry.background = null
                removeIfUnusedLocked(entry)
            }
        toClose?.let {
            publish()
            shutDown(it)
        }
    }

    private fun removeIfUnusedLocked(entry: Entry): Entry? {
        if (!entry.isUnused()) return null
        entries.remove(entry.address)
        closedAt[entry.address] = monotonicMillis()
        return entry
    }

    /** A separate window starts using [address]; opens it when nothing else has. Throws when it cannot be opened. */
    suspend fun attachRelay(address: String, end: RelayEnd): Boolean {
        val entry = entryFor(address) ?: return false
        synchronized(lock) { entry.relays += end }
        open(entry, BACKGROUND_CONNECT_TIMEOUT_MS)
        return true
    }

    /**
     * The separate window is gone; the link stays for whoever else uses it. With nobody else it is kept a moment, because
     * a window that only reopens its channel must not make the radio disconnect.
     */
    fun detachRelay(address: String, end: RelayEnd) {
        synchronized(lock) {
            val entry = entries[address] ?: return
            if (entry.relays.remove(end) && entry.isUnused()) scheduleOrphanCheck(entry, RELAY_GRACE_MS)
        }
    }

    /** Closes [address] at once when nothing uses it: it was disconnected on purpose. */
    suspend fun closeIfUnused(address: String) {
        val toClose = synchronized(lock) { entries[address]?.let(::removeIfUnusedLocked) }
        toClose?.let {
            publish()
            shutDown(it)
        }
    }

    private fun Entry.isUnused() = foreground == null && background == null && relays.isEmpty()

    /**
     * A frame of a separate window. Like [Foreground], it answers a request for the configuration from the live copy
     * through [reply] and never passes on a goodbye.
     */
    fun sendFromRelay(address: String, bytes: ByteArray, reply: (ByteArray) -> Unit) {
        val entry = synchronized(lock) { entries[address] } ?: return
        val message = runCatching { ToRadio.ADAPTER.decode(bytes) }.getOrNull()
        if (message?.disconnect == true) return
        val nonce = message?.want_config_id ?: 0
        val copy = if (nonce != 0) entry.mirror.replay(nonce) else null
        if (copy == null) {
            send(address, bytes)
        } else {
            entry.scope.launch {
                delay(REPLAY_DELAY_MS)
                copy.forEach(reply)
            }
        }
    }

    /** What the app view hands to the SDK client instead of the raw transport of [address]. */
    override fun foreground(address: String, identity: TransportIdentity): Foreground = Foreground(address, identity)

    inner class Foreground(private val address: String, override val identity: TransportIdentity) :
        SharedForegroundTransport {
        internal var frames = Channel<Frame>(Channel.UNLIMITED)
        private val status = MutableStateFlow<TransportState>(TransportState.Disconnected)
        override val state: StateFlow<TransportState> = status
        private var keepForBackground = false

        /**
         * Call before disconnecting for a switch of device: the next [disconnect] then leaves the connection open for
         * the background collector, and the goodbye the client sends is not passed to the radio.
         */
        override fun handOverOnDisconnect() {
            keepForBackground = true
        }

        override suspend fun connect() {
            status.value = TransportState.Connecting
            keepForBackground = false
            frames = Channel(Channel.UNLIMITED)
            awaitReopenGap(address)
            val entry = entryFor(address) ?: error("This device cannot be opened here")
            synchronized(lock) { entry.foreground = this }
            open(entry)
            status.value = TransportState.Connected
        }

        override fun frames(): Flow<Frame> = flow { emitAll(frames.receiveAsFlow()) }

        override suspend fun send(frame: Frame) {
            val entry = synchronized(lock) { entries[address] } ?: error("Not connected")
            val bytes = frame.bytes.substring(WireFraming.HEADER_SIZE).toByteArray()
            val message = runCatching { ToRadio.ADAPTER.decode(bytes) }.getOrNull()
            if (keepForBackground && message?.disconnect == true) return
            // A radio that is already open and known is not asked for its configuration again: the request is answered
            // from the live copy, so switching between devices never negotiates with the radio.
            val nonce = message?.want_config_id ?: 0
            val copy = if (nonce != 0) entry.mirror.replay(nonce) else null
            if (nonce != 0) {
                Logger.i {
                    "Pooled connection: configuration asked (from the copy=${copy != null}, " +
                        "frames heard=${entry.framesHeard})"
                }
            }
            if (copy == null) {
                write(entry, frame)
            } else {
                entry.scope.launch {
                    delay(REPLAY_DELAY_MS)
                    copy.forEach { frames.trySend(frameOf(it)) }
                }
            }
        }

        override suspend fun disconnect() {
            var toClose: Entry? = null
            var background: PooledRadioListener? = null
            var takeOver: PooledRadioListener? = null
            synchronized(lock) {
                val entry = entries[address]?.takeIf { it.foreground === this }
                entry?.foreground = null
                toClose =
                    when {
                        entry == null -> null

                        keepForBackground -> {
                            // Kept open even when the collector does not listen yet; closed if nobody takes it over.
                            takeOver = entry.background?.takeIf { entry.connected }
                            if (entry.background == null) scheduleOrphanCheck(entry)
                            null
                        }

                        else -> {
                            background = entry.background
                            entry.background = null
                            removeIfUnusedLocked(entry)
                        }
                    }
            }
            frames.close()
            status.value = TransportState.Disconnected
            takeOver?.onConnect()
            if (toClose != null) {
                publish()
                shutDown(toClose)
                background?.onDisconnect(null)
            }
        }

        internal fun lost(cause: Throwable?) {
            val error = cause ?: IllegalStateException("Connection closed")
            status.value = TransportState.Error(error, recoverable = true)
            frames.close(error)
        }
    }

    /** A transport handed over with nobody listening is closed after a while, so it never stays open for nothing. */
    private fun scheduleOrphanCheck(entry: Entry, waitMs: Long = ORPHAN_GRACE_MS) {
        poolScope.launch {
            delay(waitMs)
            val toClose =
                synchronized(lock) { if (entries[entry.address] === entry) removeIfUnusedLocked(entry) else null }
            toClose?.let {
                publish()
                shutDown(it)
            }
        }
    }
}

/** [payload] with the stream header the SDK transports expect. */
internal fun frameOf(payload: ByteArray): Frame {
    val header =
        byteArrayOf(
            WireFraming.MAGIC_0,
            WireFraming.MAGIC_1,
            (payload.size shr Byte.SIZE_BITS).toByte(),
            payload.size.toByte(),
        )
    return Frame((header + payload).toByteString())
}

/** The number in a request for the configuration (`want_config_id`), 0 for any other message to the radio. */
private fun wantedConfiguration(bytes: ByteArray): Int =
    runCatching { ToRadio.ADAPTER.decode(bytes).want_config_id }.getOrNull() ?: 0

private const val ORPHAN_GRACE_MS = 60_000L
private const val RELAY_GRACE_MS = 8_000L

/** This many failed sends in a row end a quiet link, so that it is opened again. */
private const val MAX_SEND_FAILURES = 3

// With a heartbeat every 30 s: the radio has missed several in a row.
private const val SILENCE_LIMIT_MS = 120_000L

private const val MIN_UNANSWERED_SENDS = 3

private const val MS_PER_SECOND = 1_000L

/** A quiet link that has not connected after this long is closed and tried again by the collector. */
private const val BACKGROUND_CONNECT_TIMEOUT_MS = 45_000L

/** The pause before a request for the configuration is answered from the copy, like a radio's answer takes. */
private const val REPLAY_DELAY_MS = 30L

/** Pause between closing a connection and opening the same device again. */
private const val REOPEN_GAP_MS = 3_000L

private val monotonicStart = TimeSource.Monotonic.markNow()

private fun monotonicMillis(): Long = monotonicStart.elapsedNow().inWholeMilliseconds
