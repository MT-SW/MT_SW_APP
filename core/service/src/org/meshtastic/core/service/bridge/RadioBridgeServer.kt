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
package org.meshtastic.core.service.bridge

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import io.ktor.network.selector.SelectorManager
import io.ktor.network.sockets.InetSocketAddress
import io.ktor.network.sockets.Socket
import io.ktor.network.sockets.aSocket
import io.ktor.network.sockets.openReadChannel
import io.ktor.network.sockets.openWriteChannel
import io.ktor.utils.io.readAvailable
import io.ktor.utils.io.writeFully
import kotlinx.atomicfu.locks.SynchronizedObject
import kotlinx.atomicfu.locks.synchronized
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import okio.ByteString
import okio.ByteString.Companion.toByteString
import org.meshtastic.core.di.CoroutineDispatchers
import org.meshtastic.core.network.transport.StreamFrameCodec
import org.meshtastic.core.repository.BlePairingRequest
import org.meshtastic.core.repository.BleShareClient
import org.meshtastic.core.repository.BleShareProblem
import org.meshtastic.core.repository.RadioBridgeConfig
import org.meshtastic.core.repository.RadioBridgeMonitor
import org.meshtastic.core.repository.RadioBridgePrefs
import org.meshtastic.core.repository.RadioSlot
import org.meshtastic.core.repository.RadioSlotsPrefs
import org.meshtastic.core.service.background.RadioTransportPool
import org.meshtastic.proto.ToRadio
import kotlin.concurrent.Volatile

/**
 * The TCP bridges (MT_SW), written for this app: for every saved device that has its bridge switched on, a server on
 * the computer or phone that speaks the same stream protocol as the device's own TCP port, so other programs can
 * connect to that device through the app while the app keeps its single connection. Several devices can be shared at
 * the same time, each on its own port. What clients may see and send is decided by one [BridgeRouter] per device. The
 * frames of the device shown in the app come from the pool's tap; the frames of a device kept in the background come
 * from its quiet link. Both arrive in [onDeviceFrame]. Errors only go to the log. A server moves when its port, the
 * local-network access or its device changes, stops when its bridge is switched off, and takes the restrictions and the
 * number of clients live, without dropping anyone.
 *
 * The routers and the client lists are shared by the receive loops and the sockets, so every access goes through [lock]
 * (never held while suspending).
 */
@Suppress("TooManyFunctions")
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class RadioBridgeServer(
    private val pool: RadioTransportPool,
    private val slotsPrefs: RadioSlotsPrefs,
    private val bridgePrefs: RadioBridgePrefs,
    private val dispatchers: CoroutineDispatchers,
    private val ble: BlePeripheral,
) : RadioBridgeMonitor {
    private val lock = SynchronizedObject()
    private val instances = LinkedHashMap<Int, Instance>()

    // The copy of the configuration of each device lives here, not in the server: it is recorded all the time (also
    // while no server listens), so a bridge that is switched on later hands out the copy at once and never has to
    // ask the radio (which would disturb the connection of the app).
    private val routers = HashMap<String, BridgeRouter>()

    private fun routerFor(address: String): BridgeRouter =
        synchronized(lock) { routers.getOrPut(address) { BridgeRouter() } }

    private var nextClientId = 1

    // The one device shared over Bluetooth and its centrals; guarded by [lock].
    private var bleSlot: RadioSlot? = null
    private val bleSessions = LinkedHashMap<String, BleShareSession>()

    // Clients allowed since the app started: one that gave up while waiting and comes back is not asked again.
    private val bleAllowed = HashSet<String>()
    private var bleHandshakeAsked = false
    private val bleClientsState = MutableStateFlow<List<BleShareClient>>(emptyList())

    override val bluetoothSupported: Boolean
        get() = ble.supported

    override val bluetoothClients: StateFlow<List<BleShareClient>> = bleClientsState

    private val bleProblemState = MutableStateFlow<BleShareProblem?>(null)
    override val bluetoothProblem: StateFlow<BleShareProblem?> = bleProblemState

    private val blePairingState = MutableStateFlow<BlePairingRequest?>(null)
    override val bluetoothPairing: StateFlow<BlePairingRequest?> = blePairingState

    override fun answerBluetoothPairing(id: String, accept: Boolean, pin: String?) {
        Logger.i { "Multiplexer: pairing ${if (accept) "accepted" else "rejected"} by the user" }
        blePairingState.value = null
        ble.answerPairing(id, accept, pin)
    }

    private val bleAdvertisingState = MutableStateFlow<Boolean?>(null)
    override val bluetoothAdvertising: StateFlow<Boolean?> = bleAdvertisingState
    private var bleName = ""
    private var blePassword = ""

    /** Where a server listens; a change of this moves the server, a change of anything else does not. */
    private data class Listen(val port: Int, val lanAccess: Boolean)

    /** The bridge of one saved device. */
    private inner class Instance(val slot: RadioSlot, var listen: Listen) {
        val router = routerFor(slot.address)
        val clients = LinkedHashMap<Int, Channel<ByteArray>>()

        @Volatile var serving = false

        // True from the moment the device was asked for its configuration again (to get one to hand out) until the
        // configuration is there.
        @Volatile var handshakeAsked = false
        val handshakeRequests = Channel<Unit>(Channel.CONFLATED)
        var job: Job? = null
    }

    override fun start(scope: CoroutineScope) {
        pool.setFrameTap("bridge") { address, payload -> onDeviceFrame(address, payload.toByteString()) }
        // A device the user disconnects stops being shared over Bluetooth. It is turned on again only by hand.
        scope.launch {
            var before = emptySet<Int>()
            slotsPrefs.offIds.collect { off ->
                (off - before).forEach { id ->
                    val config = bridgePrefs.configs.value[id]
                    if (config?.bluetooth == true) {
                        Logger.i { "Radio bridge: device $id disconnected, its Bluetooth sharing is turned off" }
                        bridgePrefs.setConfig(id, config.copy(bluetooth = false))
                    }
                }
                before = off
            }
        }
        scope.launch {
            combine(slotsPrefs.slots, bridgePrefs.configs, pool.connectedAddresses) { slots, all, connected ->
                slots.associateWith { slot -> all[slot.id] ?: RadioBridgeConfig() } to connected
            }
                .collect { (desired, connected) ->
                    reconcile(scope, desired)
                    // Bluetooth sharing exists only while its device is connected; a device that is gone loses it and
                    // it comes back only by hand (the switch is not offered to a device that is not connected).
                    desired
                        .filter { it.value.bluetooth && it.key.address !in connected }
                        .forEach { (slot, config) ->
                            Logger.i {
                                "Radio bridge: device ${slot.id} is not connected, its Bluetooth sharing is turned off"
                            }
                            bridgePrefs.setConfig(slot.id, config.copy(bluetooth = false))
                        }
                    reconcileBle(desired.filterKeys { it.address in connected })
                }
        }
    }

    /** Starts, moves or stops the servers so that they match the settings of the saved devices. */
    private fun reconcile(scope: CoroutineScope, desired: Map<RadioSlot, RadioBridgeConfig>) {
        val wanted = desired.filter { it.value.enabled }.mapKeys { it.key.id }
        val toStop = ArrayList<Instance>()
        synchronized(lock) {
            for ((id, instance) in instances.toList()) {
                val entry = wanted[id]
                val slot = desired.keys.firstOrNull { it.id == id }
                if (entry == null || slot == null || slot.address != instance.slot.address) {
                    instances.remove(id)
                    toStop.add(instance)
                }
            }
            // Restrictions and the number of clients apply at once. A new password closes the network clients: they
            // connect again and are asked for it.
            for ((id, instance) in instances) {
                val config = wanted[id] ?: continue
                if (instance.router.config.passwordHash != config.passwordHash) {
                    instance.clients.values.forEach { it.close() }
                }
                instance.router.config = config
            }
        }
        toStop.forEach { it.job?.cancel() }
        for ((slot, config) in desired.filter { it.value.enabled }) {
            val listen = Listen(config.portFor(slot.id), config.lanAccess)
            val running = synchronized(lock) { instances[slot.id] }
            if (running != null && running.listen == listen) continue
            // The old server of this device must be gone (its port free) before the new one binds.
            val previous = running?.job ?: toStop.firstOrNull { it.slot.id == slot.id }?.job
            running?.job?.cancel()
            val instance = Instance(slot, listen).also { it.router.config = config }
            synchronized(lock) { instances[slot.id] = instance }
            instance.job = scope.launch {
                try {
                    previous?.join()
                    serve(instance)
                } catch (e: CancellationException) {
                    throw e
                } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                    Logger.w(e) { "Radio bridge stopped: ${e.message}" }
                }
            }
        }
    }

    override fun onDeviceFrame(address: String, payload: ByteString) {
        val bytes = payload.toByteArray()
        // The device shared over Bluetooth has one path for all its clients, so the router sees a frame only once.
        if (deliverShared(address, bytes)) return
        val instance = synchronized(lock) { instances.values.firstOrNull { it.slot.address == address } }
        if (instance == null || !instance.serving) {
            // Nobody listens yet: only keep the configuration for later.
            val router = routerFor(address)
            synchronized(lock) { router.onFromRadio(bytes, emptySet()) }
            return
        }
        val outs =
            synchronized(lock) {
                val result = instance.router.onFromRadio(bytes, instance.clients.keys.toSet())
                if (instance.router.hasConfiguration) instance.handshakeAsked = false
                result
            }
        for (out in outs) send(instance, out)
    }

    private fun send(instance: Instance, out: BridgeOut) {
        val channel = synchronized(lock) { instance.clients[out.clientId] } ?: return
        // A client that cannot keep up is closed instead of being sent a stream with holes in it.
        if (!channel.trySend(frame(out.payload)).isSuccess) {
            Logger.w { "Radio bridge: client ${out.clientId} is too slow, closing it" }
            channel.close()
        }
    }

    @Suppress("LongMethod", "CyclomaticComplexMethod")
    private fun reconcileBle(desired: Map<RadioSlot, RadioBridgeConfig>) {
        val wanted = desired.entries.firstOrNull { it.value.bluetooth }
        val current = synchronized(lock) { bleSlot }
        if (wanted != null) {
            val router = routerFor(wanted.key.address)
            synchronized(lock) { router.config = wanted.value }
        }
        // Bluetooth clients cannot be closed, so they are told the new lock state instead.
        val password = wanted?.value?.passwordHash.orEmpty()
        if (current != null && current.address == wanted?.key?.address && password != blePassword) {
            val told =
                synchronized(lock) {
                    val router = routers[current.address] ?: return@synchronized emptyList()
                    bleSessions.values
                        .filter { it.allowed }
                        .mapNotNull { session ->
                            session.clear()
                            offerBle(router.lockStatus(session.clientId))
                        }
                }
            told.forEach(::notifyBle)
        }
        blePassword = password
        val name = wanted?.value?.bluetoothName?.trim().orEmpty().ifEmpty { RadioBridgeConfig.DEFAULT_BLUETOOTH_NAME }
        if (current?.address == wanted?.key?.address && (current == null || name == bleName)) return
        bleName = name
        bleAdvertisingState.value = null
        blePairingState.value = null
        bleProblemState.value = null
        if (current != null) {
            ble.stop()
            synchronized(lock) {
                bleSessions.values.forEach { routers[current.address]?.onClientGone(it.clientId) }
                bleSessions.clear()
                bleSlot = null
            }
            publishBleClients()
            Logger.i { "Multiplexer: Bluetooth sharing stopped" }
        }
        if (wanted == null) return
        synchronized(lock) {
            bleSlot = wanted.key
            bleHandshakeAsked = false
        }
        val started = ble.start(name, bleListener)
        if (!started) bleAdvertisingState.value = false
        Logger.i { "Multiplexer: Bluetooth sharing of device ${wanted.key.id}, started: $started" }
        if (!started) synchronized(lock) { bleSlot = null }
    }

    private val bleListener =
        object : BlePeripheralListener {
            override fun onAdvertising(ok: Boolean) {
                Logger.i { "Multiplexer: advertising works: $ok" }
                bleAdvertisingState.value = ok
                if (ok) bleProblemState.value = null
                if (!ok) blePairingState.value = null
            }

            override fun onProblem(problem: BleShareProblem) {
                Logger.i { "Multiplexer: sharing is not possible here: $problem" }
                bleProblemState.value = problem
            }

            override fun onPairing(id: String?, code: String?) {
                Logger.i { "Multiplexer: pairing ${if (id == null) "withdrawn" else "asked by the system"}" }
                blePairingState.value = id?.let { BlePairingRequest(it, code) }
            }

            override fun onCentral(id: String) {
                val added =
                    synchronized(lock) {
                        val slot = bleSlot ?: return
                        val max = routers[slot.address]?.config?.maxClients?.coerceAtLeast(1) ?: 1
                        val fits = id !in bleSessions && bleSessions.size < max
                        if (fits) {
                            bleSessions[id] = BleShareSession(nextClientId++).also { it.allowed = id in bleAllowed }
                        }
                        fits
                    }
                if (added) {
                    val known = synchronized(lock) { id in bleAllowed }
                    Logger.i { "Multiplexer: a Bluetooth client appeared, allowed before: $known" }
                    publishBleClients()
                }
            }

            override fun onRead(id: String): ByteArray {
                var progress: String? = null
                val frame =
                    synchronized(lock) {
                        val session = bleSessions[id]?.takeIf { it.allowed }
                        session?.poll()?.also { progress = session.progress(it) } ?: ByteArray(0)
                    }
                progress?.let { Logger.i { "Multiplexer: Bluetooth reading, $it" } }
                return frame
            }

            override fun onWrite(id: String, value: ByteArray) {
                onCentral(id)
                onBleFrame(id, value)
            }

            override fun onGone(id: String) {
                synchronized(lock) {
                    val session = bleSessions.remove(id) ?: return
                    bleSlot?.let { routers[it.address]?.onClientGone(session.clientId) }
                    Logger.i {
                        "Multiplexer: a Bluetooth client left, allowed=${session.allowed} " +
                            "frames queued=${session.number} taken=${session.taken}"
                    }
                }
                publishBleClients()
            }
        }

    @Suppress("ReturnCount") // Three early exits: no shared device, unknown client, client not allowed yet.
    private fun onBleFrame(id: String, value: ByteArray) {
        var toRadio: ByteArray? = null
        var ask = false
        val slot = synchronized(lock) { bleSlot } ?: return
        val router = routerFor(slot.address)
        synchronized(lock) {
            val session = bleSessions[id] ?: return
            if (!session.allowed) {
                if (runCatching { ToRadio.ADAPTER.decode(value).want_config_id }.getOrNull() != null) {
                    session.held = value
                }
                return
            }
            router.expireIfOlderThan(router.config.configMaxAgeMinutes * MINUTE_MS, router.monotonicNowMs())
            val result = router.onClientFrame(session.clientId, value)
            result.replies.forEach { offerBle(it) }
            if (result.replies.isNotEmpty()) {
                Logger.i { "Multiplexer: configuration queued for a client: ${result.replies.size} frames" }
            }
            toRadio = result.toRadio
            if (result.close) session.clear()
            if (router.waitingWithoutHandshake && !bleHandshakeAsked) {
                bleHandshakeAsked = true
                ask = true
            }
        }
        if (ask) askConfiguration(slot.address)
        toRadio?.let { toDeviceAt(slot.address, it) }
        notifyBle(id)
    }

    /**
     * Gives a frame of the device shared over Bluetooth to all its clients (Bluetooth and TCP). False when [address] is
     * not that device.
     */
    private fun deliverShared(address: String, bytes: ByteArray): Boolean {
        if (synchronized(lock) { bleSlot?.address != address }) return false
        val router = routerFor(address)
        val touched = LinkedHashSet<String>()
        val tcpOuts = ArrayList<BridgeOut>()
        val tcp =
            synchronized(lock) {
                val server = instances.values.firstOrNull { it.slot.address == address && it.serving }
                val bleIds = bleSessions.values.filter { it.allowed }.map { it.clientId }.toSet()
                for (out in router.onFromRadio(bytes, bleIds + server?.clients?.keys.orEmpty())) {
                    val id = offerBle(out)
                    if (id != null) touched.add(id) else tcpOuts.add(out)
                }
                if (router.hasConfiguration) {
                    bleHandshakeAsked = false
                    server?.handshakeAsked = false
                }
                server
            }
        if (tcp != null) tcpOuts.forEach { send(tcp, it) }
        touched.forEach(::notifyBle)
        return true
    }

    /** Queues [out] when it is for a Bluetooth client and returns that client; call only while holding [lock]. */
    private fun offerBle(out: BridgeOut): String? {
        val entry = bleSessions.entries.firstOrNull { it.value.clientId == out.clientId } ?: return null
        if (!entry.value.offer(out.payload)) {
            Logger.w { "Multiplexer: a Bluetooth client is too slow, its queue is dropped" }
            entry.value.clear()
        }
        return entry.key
    }

    private fun notifyBle(id: String) {
        val number = synchronized(lock) { bleSessions[id]?.number } ?: return
        ble.notify(id, number)
    }

    override fun setBluetoothClientAllowed(id: String, allowed: Boolean) {
        val held =
            synchronized(lock) {
                val session = bleSessions[id] ?: return
                session.allowed = allowed
                if (allowed) bleAllowed.add(id) else bleAllowed.remove(id)
                if (!allowed) session.clear()
                session.held.takeIf { allowed }?.also { session.held = null }
            }
        Logger.i { "Multiplexer: a Bluetooth client was ${if (allowed) "allowed" else "blocked"}" }
        publishBleClients()
        held?.let { onBleFrame(id, it) }
    }

    private fun publishBleClients() {
        bleClientsState.value =
            synchronized(lock) {
                val slotId = bleSlot?.id
                if (slotId == null) {
                    emptyList()
                } else {
                    bleSessions.map { BleShareClient(it.key, slotId, it.value.allowed) }
                }
            }
    }

    private fun toDeviceAt(address: String, bytes: ByteArray) {
        if (!pool.send(address, bytes)) {
            Logger.d { "Multiplexer: the device is not connected, a frame of a client was not sent" }
        }
    }

    /** Sends a frame of a client to the device of [instance], over the one connection the app has to it. */
    private fun toDevice(instance: Instance, bytes: ByteArray) {
        if (!pool.send(instance.slot.address, bytes)) {
            Logger.d { "Radio bridge: the device is not connected, a frame of a client was not sent" }
        }
    }

    /**
     * Makes the device send its configuration once more, so that one passes by and is kept for the clients. The app
     * stays connected: the answer reaches the copy of the bridge first, and the app itself ignores it (it is not in a
     * handshake).
     */
    private fun askConfiguration(address: String) {
        val request = ToRadio.Builder().also { it.want_config_id = (1..Int.MAX_VALUE).random() }.build().encode()
        if (!pool.send(address, request)) {
            Logger.d { "Radio bridge: the device is not connected, its configuration was not asked for" }
        }
    }

    override fun refreshConfiguration(address: String) {
        Logger.i { "Radio bridge: renewing the copy of the configuration on request" }
        askConfiguration(address)
    }

    private suspend fun serve(instance: Instance) = coroutineScope {
        val listen = instance.listen
        val selector = SelectorManager(dispatchers.io)
        val host = if (listen.lanAccess) "0.0.0.0" else "127.0.0.1"
        val server = aSocket(selector).tcp().bind(InetSocketAddress(host, listen.port))
        val scopeText = if (listen.lanAccess) "local network" else "this device only"
        val label = instance.slot.name?.takeIf { it.isNotBlank() } ?: "device ${instance.slot.id}"
        Logger.i { "Radio bridge ($label) listening on port ${listen.port} ($scopeText)" }
        instance.handshakeAsked = false
        instance.serving = true
        launch {
            while (true) {
                instance.handshakeRequests.receive()
                if (instance.handshakeAsked) continue
                instance.handshakeAsked = true
                Logger.i { "Radio bridge ($label): asking the device for its configuration for clients" }
                askConfiguration(instance.slot.address)
            }
        }
        try {
            while (true) {
                val socket = server.accept()
                val admitted =
                    synchronized(lock) { instance.clients.size < instance.router.config.maxClients.coerceAtLeast(1) }
                if (!admitted) {
                    Logger.i { "Radio bridge ($label): too many clients, refusing one" }
                    socket.close()
                    continue
                }
                launch { handleClient(instance, socket, label) }
            }
        } finally {
            instance.serving = false
            server.close()
            selector.close()
            synchronized(lock) {
                instance.clients.values.forEach { it.close() }
                instance.clients.clear()
            }
        }
    }

    private suspend fun handleClient(instance: Instance, socket: Socket, label: String) = coroutineScope {
        val outbox = Channel<ByteArray>(OUTBOX_CAPACITY)
        val id =
            synchronized(lock) {
                val newId = nextClientId++
                instance.clients[newId] = outbox
                newId
            }
        Logger.i { "Radio bridge ($label): client $id connected" }
        val output = socket.openWriteChannel(autoFlush = true)
        val input = socket.openReadChannel()
        val writer = launch {
            try {
                for (bytes in outbox) output.writeFully(bytes)
                // The outbox was closed (the client said goodbye, or was too slow): end the connection.
                closeQuietly(socket)
            } catch (e: CancellationException) {
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                Logger.d { "Radio bridge ($label): client $id write ended: ${e.message}" }
            }
        }
        val codec =
            StreamFrameCodec(
                onPacketReceived = { payload -> onClientFrame(instance, id, payload, outbox) },
                logTag = "Bridge",
            )
        try {
            val buffer = ByteArray(READ_BUFFER)
            while (true) {
                val n = input.readAvailable(buffer)
                if (n < 0) break
                for (i in 0 until n) codec.processInputByte(buffer[i])
            }
        } catch (e: CancellationException) {
            throw e
        } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
            Logger.d { "Radio bridge ($label): client $id read ended: ${e.message}" }
        } finally {
            synchronized(lock) {
                instance.clients.remove(id)
                instance.router.onClientGone(id)
            }
            outbox.close()
            writer.cancel()
            closeQuietly(socket)
            Logger.i { "Radio bridge ($label): client $id gone" }
        }
    }

    private fun onClientFrame(instance: Instance, id: Int, payload: ByteArray, outbox: Channel<ByteArray>) {
        val (result, needsHandshake) =
            synchronized(lock) {
                // A copy older than the chosen time is dropped, so this client waits for a fresh one.
                val maxAgeMs = instance.router.config.configMaxAgeMinutes * MINUTE_MS
                instance.router.expireIfOlderThan(maxAgeMs, instance.router.monotonicNowMs())
                instance.router.onClientFrame(id, payload) to instance.router.waitingWithoutHandshake
            }
        for (reply in result.replies) send(instance, reply)
        result.toRadio?.let { toDevice(instance, it) }
        if (result.close) outbox.close()
        if (needsHandshake) instance.handshakeRequests.trySend(Unit)
    }

    private fun frame(payload: ByteArray): ByteArray {
        val out = ByteArray(StreamFrameCodec.HEADER_SIZE + payload.size)
        out[0] = StreamFrameCodec.START1
        out[1] = StreamFrameCodec.START2
        out[2] = (payload.size shr Byte.SIZE_BITS).toByte()
        out[LENGTH_LOW_INDEX] = payload.size.toByte()
        payload.copyInto(out, StreamFrameCodec.HEADER_SIZE)
        return out
    }

    private companion object {
        const val LENGTH_LOW_INDEX = 3
        const val MINUTE_MS = 60_000L
        const val OUTBOX_CAPACITY = 256
        const val READ_BUFFER = 1024
    }
}

private fun closeQuietly(socket: Socket) {
    try {
        socket.close()
    } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
        Logger.d { "Radio bridge: closing a client socket failed: ${e.message}" }
    }
}
