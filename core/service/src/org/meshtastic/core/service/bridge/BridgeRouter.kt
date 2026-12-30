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
import org.meshtastic.core.repository.BridgePassword
import org.meshtastic.core.repository.RadioBridgeConfig
import org.meshtastic.core.service.background.HandshakeConstants
import org.meshtastic.proto.AdminMessage
import org.meshtastic.proto.Config
import org.meshtastic.proto.DeviceMetadata
import org.meshtastic.proto.FromRadio
import org.meshtastic.proto.LockdownAuth
import org.meshtastic.proto.LockdownStatus
import org.meshtastic.proto.MyNodeInfo
import org.meshtastic.proto.PortNum
import org.meshtastic.proto.QueueStatus
import org.meshtastic.proto.ToRadio
import kotlin.time.TimeSource

/** A frame (without the stream header) for one client of the bridge. */
class BridgeOut(val clientId: Int, val payload: ByteArray)

/** What to do after a client sent a frame: answers for clients, a frame for the radio, whether to close the client. */
class BridgeClientResult(
    val replies: List<BridgeOut> = emptyList(),
    val toRadio: ByteArray? = null,
    val close: Boolean = false,
)

/**
 * The rules of the bridge, without any socket (so they can be tested): what a client gets from the radio and what it
 * may send to it. The app already holds the one connection to the radio, so a client never talks to the radio's
 * configuration stream: it is given the copy the app received itself.
 *
 * - **Configuration.** Every frame from the start of a handshake (the radio's `my_info`) up to its `config_complete_id`
 *   is kept. A client that asks for the configuration (`want_config_id`) gets the copy, closed with its own number; the
 *   request is never passed to the radio, which would disturb the app's own session.
 * - **Live data.** Packets heard by the radio go to every client. Extras meant for the app (file transfer, MQTT proxy)
 *   do not.
 * - **Remote administration.** An answer to a packet a client sent (its `request_id`) goes back to that client only. An
 *   administration packet that is not an answer to a client is never shown to clients.
 * - **Restrictions** of [config] (all off by default) limit what clients may send.
 * - **Password** (off by default). The bridge behaves like a radio in lockdown mode: a client gets only the node number
 *   and `lockdown_status` LOCKED, and nothing else in either direction until it sends the password in `lockdown_auth`.
 *   Nothing of that exchange reaches the radio.
 */
@Suppress("TooManyFunctions")
class BridgeRouter(config: RadioBridgeConfig = RadioBridgeConfig()) {
    var config: RadioBridgeConfig = config
        set(value) {
            // A new password: everybody has to give it again.
            if (value.passwordHash != field.passwordHash) {
                authorized.clear()
                failures = 0
                blockedUntilMs = 0
            }
            field = value
        }

    // Clients that gave the right password, and the wrong attempts in a row (shared, so reconnecting does not help).
    private val authorized = HashSet<Int>()
    private var failures = 0
    private var blockedUntilMs = 0L

    private val locked: Boolean
        get() = config.passwordHash.isNotEmpty()

    private fun isOpenTo(clientId: Int) = !locked || clientId in authorized

    // The configuration without the nodes (as the radio sends it for the first stage) and the nodes (the second stage).
    private val configFrames = ArrayList<ByteArray>()
    private val nodeFrames = LinkedHashMap<Int, ByteArray>()
    private var configComplete = false
    private var completedAtMs = 0L

    // Packet id -> the client that sent it; the oldest are forgotten first.
    private val owners = LinkedHashMap<Int, Int>()

    // Clients that asked for the configuration before it was complete: client -> the number to close it with.
    private val waiting = LinkedHashMap<Int, Int>()

    /** Whether the radio's configuration is complete, so a client can be given it. */
    val hasConfiguration: Boolean
        get() = configComplete

    /** True when a client waits for a configuration and no handshake of the app with the radio has been seen. */
    val waitingWithoutHandshake: Boolean
        get() = waiting.isNotEmpty() && !configComplete && configFrames.isEmpty() && nodeFrames.isEmpty()

    /**
     * Drops the copy of the configuration (it is built again at the next handshake); clients then wait for a new one.
     */
    fun invalidate() {
        configFrames.clear()
        nodeFrames.clear()
        configComplete = false
    }

    /** Drops the copy when it is older than [maxAgeMs] (0 = never). True when it was dropped. */
    fun expireIfOlderThan(maxAgeMs: Long, nowMs: Long): Boolean {
        if (maxAgeMs <= 0 || !configComplete || nowMs - completedAtMs <= maxAgeMs) return false
        invalidate()
        return true
    }

    /** Forgets everything kept so far (the bridge starts again). */
    fun reset() {
        configFrames.clear()
        nodeFrames.clear()
        configComplete = false
        owners.clear()
        waiting.clear()
        authorized.clear()
    }

    /** A frame from the radio. [clients] are the connected clients. */
    @Suppress("ReturnCount", "CyclomaticComplexMethod")
    fun onFromRadio(payload: ByteArray, clients: Set<Int>): List<BridgeOut> {
        val frame = runCatching { FromRadio.ADAPTER.decode(payload) }.getOrNull() ?: return emptyList()
        if (frame.my_info != null) {
            // A new handshake of the app with the radio: the copy starts again.
            configFrames.clear()
            nodeFrames.clear()
            configComplete = false
        }
        val node = frame.node_info
        if (node != null && (!configComplete || nodeFrames.containsKey(node.num))) {
            // The list of nodes: kept (and kept fresh) for the second stage; before the copy is whole nothing is shown.
            if (nodeFrames.size < MAX_CONFIG_FRAMES) nodeFrames[node.num] = payload
            if (!configComplete) return emptyList()
        }
        if (!configComplete) {
            val done = frame.config_complete_id ?: 0
            // The end of the first stage (configuration without nodes) does not make the copy whole: the nodes follow.
            if (done == HandshakeConstants.CONFIG_NONCE) return emptyList()
            if (done != 0) {
                configComplete = true
                completedAtMs = monotonicNowMs()
                return waiting.keys
                    .toList()
                    .filter { it in clients }
                    .flatMap { replay(it, waiting.getValue(it)) }
                    .also { waiting.clear() }
            }
            if (configFrames.size < MAX_CONFIG_FRAMES) configFrames.add(payload)
            return emptyList()
        }
        if (frame.xmodemPacket != null || frame.mqttClientProxyMessage != null) return emptyList()
        // With a password, the lock state the clients see is the bridge's own, not the radio's.
        if (locked && frame.lockdown_status != null) return emptyList()
        val open = clients.filterTo(LinkedHashSet()) { isOpenTo(it) }
        val data = frame.packet?.decoded
        val requestId = data?.request_id ?: 0
        val owner = if (requestId != 0) owners[requestId] else null
        return when {
            owner != null -> if (owner in open) listOf(BridgeOut(owner, payload)) else emptyList()
            data?.portnum == PortNum.ADMIN_APP -> emptyList()
            else -> open.map { BridgeOut(it, payload) }
        }
    }

    /** A frame from the client [clientId]. */
    @Suppress("ReturnCount", "CyclomaticComplexMethod")
    fun onClientFrame(clientId: Int, payload: ByteArray): BridgeClientResult {
        val frame = runCatching { ToRadio.ADAPTER.decode(payload) }.getOrNull() ?: return BridgeClientResult()
        if (frame.disconnect == true) return BridgeClientResult(close = true)
        if (locked) {
            val auth = lockdownAuthIn(frame)
            if (auth != null) return BridgeClientResult(replies = listOf(answer(clientId, auth)))
            // Like the radio: before the password only the configuration request and the heartbeat are answered.
            if (!isOpenTo(clientId) && (frame.want_config_id ?: 0) == 0) {
                val alive = if (frame.heartbeat != null) listOf(queueStatus(clientId)) else emptyList()
                return BridgeClientResult(replies = alive)
            }
        }
        val nonce = frame.want_config_id ?: 0
        if (nonce != 0) {
            return if (configComplete) {
                BridgeClientResult(replies = replay(clientId, nonce))
            } else {
                waiting[clientId] = nonce
                BridgeClientResult()
            }
        }
        val packet = frame.packet ?: return BridgeClientResult()
        val portnum = packet.decoded?.portnum
        val blocked =
            config.readOnly ||
                (config.blockAdmin && portnum == PortNum.ADMIN_APP) ||
                (config.blockMessages && portnum == PortNum.TEXT_MESSAGE_APP)
        if (blocked) return BridgeClientResult()
        if (packet.id != 0) {
            owners[packet.id] = clientId
            if (owners.size > MAX_OWNERS) owners.remove(owners.keys.first())
        }
        return BridgeClientResult(toRadio = payload)
    }

    /** The client [clientId] is gone: nothing more is kept for it. */
    fun onClientGone(clientId: Int) {
        waiting.remove(clientId)
        authorized.remove(clientId)
        owners.entries.removeAll { it.value == clientId }
    }

    /** The lock state as the bridge tells it to [clientId], for when the password was changed under its feet. */
    fun lockStatus(clientId: Int): BridgeOut = if (locked) {
        status(clientId, LockdownStatus.State.LOCKED, reason = NEEDS_AUTH)
    } else {
        status(clientId, LockdownStatus.State.DISABLED)
    }

    private fun lockdownAuthIn(frame: ToRadio): LockdownAuth? {
        val data = frame.packet?.decoded?.takeIf { it.portnum == PortNum.ADMIN_APP } ?: return null
        return runCatching { AdminMessage.ADAPTER.decode(data.payload).lockdown_auth }.getOrNull()
    }

    @Suppress("ReturnCount")
    private fun answer(clientId: Int, auth: LockdownAuth): BridgeOut {
        if (auth.lock_now) {
            authorized.remove(clientId)
            return status(clientId, LockdownStatus.State.LOCKED, reason = NEEDS_AUTH)
        }
        val now = monotonicNowMs()
        if (now < blockedUntilMs) {
            val left = ((blockedUntilMs - now) / SECOND_MS).toInt() + 1
            return status(clientId, LockdownStatus.State.UNLOCK_FAILED, backoff = left)
        }
        if (!BridgePassword.matches(config.passwordHash, auth.passphrase)) {
            failures++
            val backoff =
                if (failures < FREE_ATTEMPTS) {
                    0
                } else {
                    minOf(FIRST_BACKOFF_S shl minOf(failures - FREE_ATTEMPTS, BACKOFF_DOUBLINGS), MAX_BACKOFF_S)
                }
            blockedUntilMs = now + backoff * SECOND_MS
            Logger.i { "Multiplexer: a client gave a wrong password ($failures in a row)" }
            return status(clientId, LockdownStatus.State.UNLOCK_FAILED, backoff = backoff)
        }
        failures = 0
        authorized.add(clientId)
        Logger.i { "Multiplexer: a client gave the right password" }
        // "Turn the lock off" from a client changes nothing: the password is set in this app only.
        return status(clientId, LockdownStatus.State.UNLOCKED)
    }

    private fun status(clientId: Int, state: LockdownStatus.State, reason: String = "", backoff: Int = 0): BridgeOut {
        val status =
            LockdownStatus.Builder()
                .also {
                    it.state = state
                    it.lock_reason = reason
                    it.backoff_seconds = backoff
                }
                .build()
        return BridgeOut(clientId, FromRadio.Builder().also { it.lockdown_status = status }.build().encode())
    }

    private fun queueStatus(clientId: Int): BridgeOut {
        val queue =
            QueueStatus.Builder()
                .also {
                    it.free = QUEUE_SIZE
                    it.maxlen = QUEUE_SIZE
                }
                .build()
        return BridgeOut(clientId, FromRadio.Builder().also { it.queueStatus = queue }.build().encode())
    }

    /**
     * What a client without the password is given, as a radio in lockdown does: the node number (needed to address the
     * password) and the public radio settings, then the lock state. No channels, keys, nodes or messages.
     */
    private fun lockedReplay(clientId: Int, nonce: Int, done: ByteArray): List<BridgeOut> {
        val frames = ArrayList<ByteArray>()
        if (nonce != HandshakeConstants.NODE_INFO_NONCE) {
            val decoded = configFrames.mapNotNull { runCatching { FromRadio.ADAPTER.decode(it) }.getOrNull() }
            decoded
                .firstNotNullOfOrNull { it.my_info }
                ?.let { info ->
                    val own = MyNodeInfo.Builder().also { it.my_node_num = info.my_node_num }.build()
                    frames.add(FromRadio.Builder().also { it.my_info = own }.build().encode())
                }
            frames.add(FromRadio.Builder().also { it.metadata = DeviceMetadata.Builder().build() }.build().encode())
            decoded
                .firstNotNullOfOrNull { it.config?.lora }
                ?.let { lora ->
                    val public =
                        Config.LoRaConfig.Builder()
                            .also {
                                it.use_preset = lora.use_preset
                                it.modem_preset = lora.modem_preset
                                it.region = lora.region
                                it.channel_num = lora.channel_num
                                it.hop_limit = lora.hop_limit
                            }
                            .build()
                    val config = Config.Builder().also { it.lora = public }.build()
                    frames.add(FromRadio.Builder().also { it.config = config }.build().encode())
                }
        }
        return (frames + done).map { BridgeOut(clientId, it) } +
            status(clientId, LockdownStatus.State.LOCKED, reason = NEEDS_AUTH)
    }

    private fun replay(clientId: Int, nonce: Int): List<BridgeOut> {
        val done = FromRadio.Builder().also { it.config_complete_id = nonce }.build().encode()
        if (!isOpenTo(clientId)) return lockedReplay(clientId, nonce, done)
        // Like the radio: the first stage is the configuration only, the second stage the nodes only, any other
        // number gets both. A client in the first stage must never be given the nodes, nor one in the second stage the
        // configuration (it would start its handshake again and never finish).
        val frames =
            when (nonce) {
                HandshakeConstants.CONFIG_NONCE -> configFrames.toList()
                HandshakeConstants.NODE_INFO_NONCE -> nodeFrames.values.toList()
                else -> configFrames + nodeFrames.values
            }
        return frames.map { BridgeOut(clientId, it) } + BridgeOut(clientId, done)
    }

    internal fun monotonicNowMs(): Long = clockStart.elapsedNow().inWholeMilliseconds

    private companion object {
        val clockStart = TimeSource.Monotonic.markNow()
        const val MAX_CONFIG_FRAMES = 5_000
        const val MAX_OWNERS = 512
        const val QUEUE_SIZE = 16
        const val NEEDS_AUTH = "needs_auth"
        const val SECOND_MS = 1_000L
        const val FREE_ATTEMPTS = 3
        const val FIRST_BACKOFF_S = 5
        const val BACKOFF_DOUBLINGS = 6
        const val MAX_BACKOFF_S = 300
    }
}
