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
@file:Suppress("SuspendFunSwallowedCancellation")

package org.meshtastic.core.data.manager

import co.touchlab.kermit.Logger
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withTimeoutOrNull
import okio.ByteString
import org.koin.core.annotation.Single
import org.meshtastic.core.common.di.ServiceScope
import org.meshtastic.core.common.util.handledLaunch
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.database.DatabaseProvider
import org.meshtastic.core.database.MeshtasticDatabase
import org.meshtastic.core.model.DataPacket
import org.meshtastic.core.model.MessageStatus
import org.meshtastic.core.model.NodeAddress
import org.meshtastic.core.model.util.effectivePortNum
import org.meshtastic.core.model.util.isWithinSizeLimit
import org.meshtastic.core.repository.ConnectionStateProvider
import org.meshtastic.core.repository.NodeManager
import org.meshtastic.core.repository.PacketHandler
import org.meshtastic.core.repository.PacketRepository
import org.meshtastic.core.repository.PersistedPacketId
import org.meshtastic.core.repository.PersistedReactionId
import org.meshtastic.core.repository.RadioInterfaceService
import org.meshtastic.core.repository.RadioRequestRejectedException
import org.meshtastic.core.repository.RadioSessionContext
import org.meshtastic.proto.Constants
import org.meshtastic.proto.Data
import org.meshtastic.proto.MeshPacket
import org.meshtastic.proto.PortNum
import org.meshtastic.proto.RemoteHardwarePin
import org.meshtastic.proto.Routing
import org.meshtastic.sdk.ConnectionState
import org.meshtastic.sdk.PacedMessageHandle
import org.meshtastic.sdk.QueueReceipt
import org.meshtastic.sdk.RadioClient
import org.meshtastic.sdk.SendFailure
import org.meshtastic.sdk.SendOutcome
import kotlin.random.Random
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds

@Suppress("TooManyFunctions")
@Single
class PacketHandlerImpl(
    private val packetRepository: Lazy<PacketRepository>,
    private val databaseProvider: DatabaseProvider,
    private val radioInterfaceService: RadioInterfaceService,
    private val connectionStateProvider: ConnectionStateProvider,
    private val nodeManager: NodeManager,
    private val scope: ServiceScope,
) : PacketHandler {

    companion object {
        /** How long a status waits for its row, which the sender writes after queueing and a busy database delays. */
        private val PERSISTED_STATUS_WAIT = 30.seconds
        internal val PERSISTED_STATUS_RETRY_DELAY = 100.milliseconds

        /**
         * Grace period after which a sent packet still [MessageStatus.ENROUTE] is stamped [Routing.Error.TIMEOUT]
         * (retryable) instead of showing as sending forever. Generous — well past the radio's retransmit window — and
         * matches iOS's sendAckTimeout so both apps time out alike.
         */
        internal val SEND_ACK_TIMEOUT = 5.minutes

        /**
         * Minimum re-arm delay on reconnect: the firmware's phone-queue backlog may still deliver the missing ACK/NAK
         * just after the config handshake, so give it a moment before stamping a timeout.
         */
        internal val REARM_GRACE = 30.seconds

<<<<<<< ours
        /**
         * Budget for an end-to-end mesh routing ACK, not just local queue acceptance — LoRa is slow and multi-hop
         * delivery genuinely takes longer than [TIMEOUT]. A `false` result here means "no confirmation within the
         * window", not necessarily "delivery failed" — the ACK may still arrive late.
         */
        private val ROUTING_ACK_TIMEOUT = 30.seconds

        /** Budget for a Remote Hardware READ_GPIOS_REPLY — a plain mesh data packet round trip, not a routed ACK. */
        private val GPIO_REPLY_TIMEOUT = 15.seconds

        /**
         * Firmware-internal `ErrorCode` (MeshTypes.h `ERRNO_SHOULD_RELEASE`) leaked into `QueueStatus.res`: "no error,
         * but the packet should still be released". Firmware 2.8+ returns it for self-addressed packets, which are
         * delivered through the synchronous local loopback instead of the TX queue — a success. Note it numerically
         * collides with `Routing.Error.PKI_UNKNOWN_PUBKEY` (35); `QueueStatus.res` carries ErrorCode semantics, not
         * Routing.Error.
         */
        private const val ERRNO_SHOULD_RELEASE = 35
||||||| base
        /**
         * Firmware-internal `ErrorCode` (MeshTypes.h `ERRNO_SHOULD_RELEASE`) leaked into `QueueStatus.res`: "no error,
         * but the packet should still be released". Firmware 2.8+ returns it for self-addressed packets, which are
         * delivered through the synchronous local loopback instead of the TX queue — a success. Note it numerically
         * collides with `Routing.Error.PKI_UNKNOWN_PUBKEY` (35); `QueueStatus.res` carries ErrorCode semantics, not
         * Routing.Error.
         */
        private const val ERRNO_SHOULD_RELEASE = 35
=======
        /** Firmware's `HOP_RELIABLE`, used when the radio's LoRa config sets no hop limit. */
        private const val DEFAULT_HOP_LIMIT = 3
>>>>>>> up
    }

    private fun activeClient(): RadioClient? =
        radioInterfaceService.activeSession.value?.let(radioInterfaceService::clientForSession)

    // With no client the ID names no wire packet, so any non-zero value serves.
    override fun generatePacketId(): Int = activeClient()?.nextPacketId()?.raw ?: Random.nextInt(1, Int.MAX_VALUE)

    private enum class StatusPersistence {
        DATA_PACKET,
        REACTION,
    }

    private data class PacketStatusTarget(val packet: MeshPacket, val persistence: StatusPersistence)

    private sealed interface PersistedStatusTarget {
        data class DataPacket(val id: PersistedPacketId) : PersistedStatusTarget

        data class Reaction(val id: PersistedReactionId) : PersistedStatusTarget
    }

<<<<<<< ours
    private class PendingResponse(val packet: MeshPacket, val persistence: StatusPersistence?, awaitRouting: Boolean) {
        val queueDeferred = CompletableDeferred<AwaitedSendStatus>()
        val routingDeferred = CompletableDeferred<AwaitedSendStatus>().takeIf { awaitRouting }
        val dispatchAccepted = CompletableDeferred<Boolean>()
        private val dispatchResolved = atomic(false)
        private val dispatchDepartureEpoch = atomic<Long?>(null)
        private val queueStatus = atomic<AwaitedSendStatus?>(null)
        private val routingStatus = atomic<AwaitedSendStatus?>(null)

        val wasDispatched: Boolean
            get() = dispatchDepartureEpoch.value != null

        val departureEpochAtDispatch: Long?
            get() = dispatchDepartureEpoch.value

        val terminalStatus: AwaitedSendStatus?
            get() = routingStatus.value ?: queueStatus.value

        val isTerminal: Boolean
            get() = queueDeferred.isCompleted && (routingDeferred?.isCompleted != false)

        fun recordDispatch(accepted: Boolean, departureEpoch: Long) {
            if (!dispatchResolved.compareAndSet(expect = false, update = true)) return
            if (accepted) dispatchDepartureEpoch.value = departureEpoch
            dispatchAccepted.complete(accepted)
        }

        fun completeQueue(status: AwaitedSendStatus, routingTerminal: Boolean = status != AwaitedSendStatus.ACCEPTED) {
            if (queueDeferred.complete(status)) queueStatus.compareAndSet(null, status)
            if (routingTerminal) completeRouting(status)
        }

        fun completeRouting(status: AwaitedSendStatus) {
            val deferred = routingDeferred ?: return
            if (deferred.complete(status)) routingStatus.compareAndSet(null, status)
        }

        fun completeAll(status: AwaitedSendStatus) {
            if (dispatchResolved.compareAndSet(expect = false, update = true)) dispatchAccepted.complete(false)
            completeQueue(status, routingTerminal = true)
        }

        fun sendFailureStatus(): AwaitedSendStatus =
            if (wasDispatched) AwaitedSendStatus.TRANSPORT_STOPPED else AwaitedSendStatus.SEND_FAILED
    }

    private sealed interface QueueAdmission {
        data class Admitted(val pending: PendingResponse) : QueueAdmission

        data object DuplicateId : QueueAdmission

        data object ScopeInactive : QueueAdmission

        data object TransportUnavailable : QueueAdmission
    }

    private val queueResponse = mutableMapOf<Int, PendingResponse>()

    // Independent, out-of-band response correlation maps — unrelated to the queue-admission system above.
    private val routingAckResponse = mutableMapOf<Int, CompletableDeferred<Boolean>>()
    private val gpioReplyResponse = mutableMapOf<Int, CompletableDeferred<Long?>>()
    private val gpioPinsResponse = mutableMapOf<Int, CompletableDeferred<List<RemoteHardwarePin>?>>()

||||||| base
    private class PendingResponse(val packet: MeshPacket, val persistence: StatusPersistence?, awaitRouting: Boolean) {
        val queueDeferred = CompletableDeferred<AwaitedSendStatus>()
        val routingDeferred = CompletableDeferred<AwaitedSendStatus>().takeIf { awaitRouting }
        val dispatchAccepted = CompletableDeferred<Boolean>()
        private val dispatchResolved = atomic(false)
        private val dispatchDepartureEpoch = atomic<Long?>(null)
        private val queueStatus = atomic<AwaitedSendStatus?>(null)
        private val routingStatus = atomic<AwaitedSendStatus?>(null)

        val wasDispatched: Boolean
            get() = dispatchDepartureEpoch.value != null

        val departureEpochAtDispatch: Long?
            get() = dispatchDepartureEpoch.value

        val terminalStatus: AwaitedSendStatus?
            get() = routingStatus.value ?: queueStatus.value

        val isTerminal: Boolean
            get() = queueDeferred.isCompleted && (routingDeferred?.isCompleted != false)

        fun recordDispatch(accepted: Boolean, departureEpoch: Long) {
            if (!dispatchResolved.compareAndSet(expect = false, update = true)) return
            if (accepted) dispatchDepartureEpoch.value = departureEpoch
            dispatchAccepted.complete(accepted)
        }

        fun completeQueue(status: AwaitedSendStatus, routingTerminal: Boolean = status != AwaitedSendStatus.ACCEPTED) {
            if (queueDeferred.complete(status)) queueStatus.compareAndSet(null, status)
            if (routingTerminal) completeRouting(status)
        }

        fun completeRouting(status: AwaitedSendStatus) {
            val deferred = routingDeferred ?: return
            if (deferred.complete(status)) routingStatus.compareAndSet(null, status)
        }

        fun completeAll(status: AwaitedSendStatus) {
            if (dispatchResolved.compareAndSet(expect = false, update = true)) dispatchAccepted.complete(false)
            completeQueue(status, routingTerminal = true)
        }

        fun sendFailureStatus(): AwaitedSendStatus =
            if (wasDispatched) AwaitedSendStatus.TRANSPORT_STOPPED else AwaitedSendStatus.SEND_FAILED
    }

    private sealed interface QueueAdmission {
        data class Admitted(val pending: PendingResponse) : QueueAdmission

        data object DuplicateId : QueueAdmission

        data object ScopeInactive : QueueAdmission

        data object TransportUnavailable : QueueAdmission
    }

    private val queueResponse = mutableMapOf<Int, PendingResponse>()

=======
>>>>>>> up
    private val timeoutMutex = Mutex()
    private val sendAckTimeoutJobs = mutableMapOf<PersistedStatusTarget, Job>()

    override suspend fun sendData(p: DataPacket) {
        if (p.id == 0) p.id = generatePacketId()
        require(p.dataType != 0) { "Port numbers must be non-zero!" }
        val data =
            Data.Builder()
                .also { wb ->
                    wb.portnum = PortNum.fromValue(p.dataType) ?: PortNum.UNKNOWN_APP
                    wb.payload = p.bytes ?: ByteString.EMPTY
                    wb.reply_id = p.replyId ?: 0
                    wb.emoji = p.emoji
                }
                .build()
        if (!Data.ADAPTER.isWithinSizeLimit(data, Constants.DATA_PAYLOAD_LEN.value)) {
            p.status = MessageStatus.ERROR
            error("Message too long: ${Data.ADAPTER.encodedSize(data)} bytes")
        }
        p.status = MessageStatus.QUEUED
        val packet = meshPacketFor(p, data)
        if (packet == null || !sendToRadio(packet)) {
            p.status = MessageStatus.ERROR
            // Persistence owners treat a normal return as successful admission; throw so they can requeue or fail it.
            throw RadioRequestRejectedException("Data packet")
        }
        p.time = nowMillis
    }

<<<<<<< ours
    override fun trySendToRadio(p: ToRadio): Boolean = dispatchToRadio(p)

    private fun dispatchToRadio(p: ToRadio): Boolean {
        Logger.d { "Sending to radio ${p.toPIIString()}" }
        val dispatched = radioInterfaceService.trySendToRadio(p.encode())
        if (!dispatched) return false

        p.packet?.let { changeStatus(it, MessageStatus.ENROUTE) }
        val packet = p.packet
        if (packet?.decoded != null) {
            val loggedPacket = packet.redactedForLog()
            val packetToSave =
                MeshLog(
                    uuid = Uuid.random().toString(),
                    message_type = "Packet",
                    received_date = nowMillis,
                    raw_message = loggedPacket.toString(),
                    fromNum = MeshLog.NODE_NUM_LOCAL,
                    portNum = packet.decoded?.effectivePortNum() ?: 0,
                    fromRadio = FromRadio.Builder().also { wb -> wb.packet = loggedPacket }.build(),
                )
            insertMeshLog(packetToSave)
        }
        return true
||||||| base
    override fun trySendToRadio(p: ToRadio): Boolean = dispatchToRadio(p)

    private fun dispatchToRadio(p: ToRadio): Boolean {
        Logger.d { "Sending to radio ${p.toPIIString()}" }
        val dispatched = radioInterfaceService.trySendToRadio(p.encode())
        if (!dispatched) return false

        p.packet?.let { changeStatus(it, MessageStatus.ENROUTE) }
        val packet = p.packet
        if (packet?.decoded != null) {
            val loggedPacket = packet.redactedForLog()
            val packetToSave =
                MeshLog(
                    uuid = Uuid.random().toString(),
                    message_type = "Packet",
                    received_date = nowMillis,
                    raw_message = loggedPacket.toString(),
                    fromNum = MeshLog.NODE_NUM_LOCAL,
                    portNum = packet.decoded?.portnum?.value ?: 0,
                    fromRadio = FromRadio.Builder().also { wb -> wb.packet = loggedPacket }.build(),
                )
            insertMeshLog(packetToSave)
        }
        return true
=======
    /** The wire form of [p] under its persisted ID, which the SDK's paced send takes as a built [MeshPacket]. */
    private fun meshPacketFor(p: DataPacket, data: Data): MeshPacket? {
        val client = activeClient() ?: return null
        val to = resolveNodeNum(NodeAddress.fromString(p.to))
        val pki = p.channel == NodeAddress.PKC_CHANNEL_INDEX
        // Firmware raises a zero hop limit only on a want_ack packet, so a zero would go out unrelayed.
        val hopLimit =
            p.hopLimit.takeIf { it > 0 }
                ?: client.configBundle.value?.configs?.firstNotNullOfOrNull { it.lora }?.hop_limit?.takeIf { it > 0 }
                ?: DEFAULT_HOP_LIMIT
        return MeshPacket.Builder()
            .also { wb ->
                // The stored row's sender is our node; queue receipts find it by from, to and ID.
                wb.from = nodeManager.myNodeNum.value ?: 0
                wb.to = to
                wb.id = p.id
                wb.want_ack = p.wantAck
                wb.hop_limit = hopLimit
                wb.channel = if (pki) 0 else p.channel
                if (pki) {
                    wb.pki_encrypted = true
                    wb.public_key = publicKeyOf(to)
                }
                wb.decoded = data
            }
            .build()
>>>>>>> up
    }

    /** The key [Node.hasPKC][org.meshtastic.core.model.Node.hasPKC] reads: the stored key, else the user's. */
    private fun publicKeyOf(nodeNum: Int): ByteString {
        val node = nodeManager.nodeDBbyNodeNum[nodeNum]
        val key = node?.let { it.publicKey ?: it.user.public_key } ?: ByteString.EMPTY
        if (key.size == 0) Logger.w { "No public key for node ${nodeNum.toUInt()}, PKI encryption will fail" }
        return key
    }

    private fun resolveNodeNum(address: NodeAddress): Int = when (address) {
        NodeAddress.Broadcast -> NodeAddress.NODENUM_BROADCAST

        NodeAddress.Local -> nodeManager.myNodeNum.value ?: 0

        is NodeAddress.ByNum -> address.num

        is NodeAddress.ById ->
            nodeManager.getNodeById(address.id)?.num
                ?: throw IllegalArgumentException("Unknown node ID ${address.id}")
    }

    /** Queues [packet] and returns whether the SDK admitted it; a duplicate ID still in flight is refused. */
    internal suspend fun sendToRadio(packet: MeshPacket): Boolean {
        if (packet.id == 0) return false
        return safeCatching { submit(packet)?.awaitAdmission() == true }
            .onFailure { Logger.w(it) { "SDK send submission failed for packet ${packet.id.toUInt()}" } }
            .getOrDefault(false)
    }

    private fun isSelected(database: MeshtasticDatabase): Boolean = databaseProvider.currentDb.value === database

    private fun mayWrite(session: RadioSessionContext, database: MeshtasticDatabase): Boolean =
        radioInterfaceService.isSessionActive(session) || isSelected(database)

    @Suppress("ReturnCount")
    private fun submit(packet: MeshPacket): PacedMessageHandle? {
        if (!scope.isActive) return null
        val database = databaseProvider.currentDb.value
        val session = radioInterfaceService.activeSession.value ?: return null
        if (connectionStateProvider.connectionState.value != ConnectionState.Connected) return null

        val handle = radioInterfaceService.sendPaced(session, packet) ?: return null
        scope.handledLaunch { projectSend(session, database, packet, handle) }
        return handle
    }

    @Suppress("ReturnCount")
    private suspend fun projectSend(
        session: RadioSessionContext,
        database: MeshtasticDatabase,
        packet: MeshPacket,
        handle: PacedMessageHandle,
    ) {
        if (!handle.awaitAdmission()) return
        if (!handle.awaitDispatch()) {
            projectStatus(session, database, packet, MessageStatus.ERROR)
            return
        }
        val target = projectStatus(session, database, packet, MessageStatus.ENROUTE)

<<<<<<< ours
    // Cancellation settles the pending waiters under NonCancellable before it is rethrown.
    @Suppress("TooGenericExceptionCaught", "SuspendFunSwallowedCancellation")
    private suspend fun awaitAdmittedPacket(packet: MeshPacket, pending: PendingResponse): AwaitedSendResult {
        val routing = checkNotNull(pending.routingDeferred) { "awaited packet must reserve a routing response" }
        return try {
            awaitPendingOrServiceStop(pending.dispatchAccepted)
            val status = awaitPendingOrServiceStop(routing)
            AwaitedSendResult(status = status, departureEpochAtDispatch = pending.departureEpochAtDispatch)
        } catch (e: CancellationException) {
            throw e // Caller cancellation does not release queue or response ownership.
        } catch (e: Exception) {
            Logger.w(e) { "sendToRadioAndAwait packet id=${packet.id.toUInt()} failed" }
            val failureStatus = pending.sendFailureStatus()
            responseMutex.withLock {
                pending.completeRouting(failureStatus)
                removePendingIfTerminalLocked(packet.id, pending)
||||||| base
    @Suppress("TooGenericExceptionCaught")
    private suspend fun awaitAdmittedPacket(packet: MeshPacket, pending: PendingResponse): AwaitedSendResult {
        val routing = checkNotNull(pending.routingDeferred) { "awaited packet must reserve a routing response" }
        return try {
            awaitPendingOrServiceStop(pending.dispatchAccepted)
            val status = awaitPendingOrServiceStop(routing)
            AwaitedSendResult(status = status, departureEpochAtDispatch = pending.departureEpochAtDispatch)
        } catch (e: CancellationException) {
            throw e // Caller cancellation does not release queue or response ownership.
        } catch (e: Exception) {
            Logger.w(e) { "sendToRadioAndAwait packet id=${packet.id.toUInt()} failed" }
            val failureStatus = pending.sendFailureStatus()
            responseMutex.withLock {
                pending.completeRouting(failureStatus)
                removePendingIfTerminalLocked(packet.id, pending)
=======
        val receipt = handle.awaitQueueReceipt()
        when (receipt) {
            QueueReceipt.Rejected -> {
                projectStatus(session, database, packet, MessageStatus.ERROR)
                return
>>>>>>> up
            }

            QueueReceipt.LocalDelivery -> {
                projectStatus(session, database, packet, MessageStatus.DELIVERED)
                return
            }

            QueueReceipt.NotDispatched -> return

            QueueReceipt.Accepted,
            QueueReceipt.Unconfirmed,
            -> Unit
        }
        settleAfterSend(session, database, packet, handle, receipt, target)
    }

    // The SDK ends the ACK wait at SEND_ACK_TIMEOUT; routing NAKs and ACKs settle the row elsewhere.
    private suspend fun settleAfterSend(
        session: RadioSessionContext,
        database: MeshtasticDatabase,
        packet: MeshPacket,
        handle: PacedMessageHandle,
        receipt: QueueReceipt,
        target: PersistedStatusTarget?,
    ) {
        when ((handle.message.await() as? SendOutcome.Failure)?.reason) {
            SendFailure.AckTimeout -> target?.let { scheduleSendAckTimeout(session, database, it, Duration.ZERO) }

            SendFailure.Disconnected ->
                if (receipt == QueueReceipt.Unconfirmed) {
                    projectStatus(session, database, packet, MessageStatus.ERROR)
                } else {
                    target?.let { scheduleSendAckTimeout(session, database, it) }
                }

            is SendFailure.QueueRejected -> projectStatus(session, database, packet, MessageStatus.ERROR)

            else -> Unit
        }
    }

    private suspend fun projectStatus(
        session: RadioSessionContext,
        database: MeshtasticDatabase,
        packet: MeshPacket,
        status: MessageStatus,
    ): PersistedStatusTarget? {
        val persistence = packet.statusPersistence() ?: return null
        val target = PacketStatusTarget(packet, persistence)
        return withTimeoutOrNull(PERSISTED_STATUS_WAIT) {
            var applied: PersistedStatusTarget? = null
            while (mayWrite(session, database) && applied == null) {
                applied = applyQueueStatus(target, status)
                if (applied == null) delay(PERSISTED_STATUS_RETRY_DELAY)
            }
            applied
        }
<<<<<<< ours
        if (serviceStopped) {
            withContext(NonCancellable) {
                val failedPacketIds = queueMutex.withLock {
                    if (!deferred.isCompleted) stopAndDrainPacketQueueLocked() else emptyList()
                }
                changeStatusesNow(failedPacketIds, MessageStatus.ERROR, PERSISTED_STATUS_SHUTDOWN_WAIT)
            }
        }
        return deferred.await()
    }

    // Independent response paths, unrelated to the queue-admission system above — correlate by packet/node ID only.

    @Suppress("TooGenericExceptionCaught", "SwallowedException")
    override suspend fun sendToRadioAndAwaitRoutingAck(packet: MeshPacket): Boolean {
        val deferred = CompletableDeferred<Boolean>()
        responseMutex.withLock { routingAckResponse[packet.id] = deferred }
        val accepted = sendToRadio(packet)
        if (!accepted) {
            responseMutex.withLock { routingAckResponse.remove(packet.id) }
            return false
        }
        return try {
            withTimeout(ROUTING_ACK_TIMEOUT) { deferred.await() }
        } catch (e: TimeoutCancellationException) {
            Logger.d { "sendToRadioAndAwaitRoutingAck packet id=${packet.id.toUInt()} timeout" }
            false
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Logger.d { "sendToRadioAndAwaitRoutingAck packet id=${packet.id.toUInt()} failed: ${e.message}" }
            false
        } finally {
            responseMutex.withLock { routingAckResponse.remove(packet.id) }
        }
    }

    override suspend fun completeRoutingAck(requestId: Int, isAck: Boolean) {
        responseMutex.withLock { routingAckResponse[requestId]?.let { if (!it.isCompleted) it.complete(isAck) } }
    }

    @Suppress("TooGenericExceptionCaught", "SwallowedException")
    override suspend fun awaitGpioReply(fromNum: Int): Long? {
        val deferred = CompletableDeferred<Long?>()
        responseMutex.withLock { gpioReplyResponse[fromNum] = deferred }
        return try {
            withTimeout(GPIO_REPLY_TIMEOUT) { deferred.await() }
        } catch (e: TimeoutCancellationException) {
            null
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            null
        } finally {
            responseMutex.withLock { gpioReplyResponse.remove(fromNum) }
        }
    }

    override suspend fun completeGpioReply(fromNum: Int, gpioValue: Long) {
        responseMutex.withLock { gpioReplyResponse[fromNum]?.let { if (!it.isCompleted) it.complete(gpioValue) } }
    }

    @Suppress("TooGenericExceptionCaught", "SwallowedException")
    override suspend fun awaitGpioPins(fromNum: Int): List<RemoteHardwarePin>? {
        val deferred = CompletableDeferred<List<RemoteHardwarePin>?>()
        responseMutex.withLock { gpioPinsResponse[fromNum] = deferred }
        return try {
            withTimeout(GPIO_REPLY_TIMEOUT) { deferred.await() }
        } catch (e: TimeoutCancellationException) {
            null
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            null
        } finally {
            responseMutex.withLock { gpioPinsResponse.remove(fromNum) }
        }
    }

    override suspend fun completeGpioPins(fromNum: Int, pins: List<RemoteHardwarePin>) {
        responseMutex.withLock { gpioPinsResponse[fromNum]?.let { if (!it.isCompleted) it.complete(pins) } }
    }

    override fun stopPacketQueue() {
        // Run async so callers (non-suspend) don't block, but all mutations are
        // serialized under the same mutexes used by the queue processor and senders.
        scope.handledLaunch {
            Logger.i { "Stopping packet queueJob" }
            withContext(NonCancellable) {
                val failedPacketIds = queueMutex.withLock {
                    queueStopped = true
                    queueJob?.cancel()
                    queueJob = null
                    queueGeneration++
                    queuedPackets.clear()
                    completePendingResponses(AwaitedSendStatus.TRANSPORT_STOPPED)
                }
                responseMutex.withLock {
                    routingAckResponse.values.forEach { if (!it.isCompleted) it.complete(false) }
                    routingAckResponse.clear()
                    gpioReplyResponse.values.forEach { if (!it.isCompleted) it.complete(null) }
                    gpioReplyResponse.clear()
                    gpioPinsResponse.values.forEach { if (!it.isCompleted) it.complete(null) }
                    gpioPinsResponse.clear()
                }
                changeStatusesNow(failedPacketIds, MessageStatus.ERROR, PERSISTED_STATUS_SHUTDOWN_WAIT)
            }
        }
    }

    override fun handleQueueStatus(queueStatus: QueueStatus) {
        Logger.d { "[queueStatus] ${queueStatus.toOneLineString()}" }
        val (success, isFull, requestId) =
            with(queueStatus) { Triple(res == 0 || res == ERRNO_SHOULD_RELEASE, free == 0, mesh_packet_id) }
        // Only plain res==0 "accepted, now full" is an advisory echo. ERRNO_SHOULD_RELEASE is synchronous local
        // delivery and therefore completes both the firmware-queue stage and any strict routing waiter.
        if (queueStatus.res == 0 && isFull && requestId == 0) return

        scope.handledLaunch {
            responseMutex.withLock {
                val entry =
                    if (requestId != 0) {
                        queueResponse[requestId]?.let { requestId to it }
                    } else {
                        // Firmware can omit mesh_packet_id for the active queue entry. Strict routing waiters whose
                        // queue stage already completed remain in the map, so correlate only an unfinished queue stage.
                        queueResponse.entries
                            .firstOrNull { (_, pending) -> pending.wasDispatched && !pending.queueDeferred.isCompleted }
                            ?.let { it.key to it.value }
                    }
                val (packetId, pending) = entry ?: return@withLock
                if (!pending.wasDispatched) return@withLock

                val status = success.toAwaitedSendStatus()
                pending.completeQueue(status, routingTerminal = !success || queueStatus.res == ERRNO_SHOULD_RELEASE)
                removePendingIfTerminalLocked(packetId, pending)
            }
        }
    }

    override suspend fun completeDispatchedResponse(dataRequestId: Int, complete: Boolean, from: Int?) {
        responseMutex.withLock {
            val pending = queueResponse[dataRequestId]?.takeIf { it.wasDispatched } ?: return@withLock
            val to = pending.packet.to
            if (complete && from != null && from != to && to != NodeAddress.NODENUM_BROADCAST) return@withLock
            pending.completeRouting(complete.toAwaitedSendStatus())
            removePendingIfTerminalLocked(dataRequestId, pending)
        }
    }

    /**
     * Starts the packet queue processor. Must be called while holding [queueMutex] to ensure the check-then-start is
     * atomic — preventing two concurrent callers from launching duplicate processors.
     */
    private fun startPacketQueueLocked() {
        check(queueMutex.isLocked) { "Packet queue workers must start while queueMutex is held" }
        if (queueStopped || queueJob?.isActive == true) return

        val generation = ++queueGeneration
        // Install cleanup before admission releases queueMutex so cancellation cannot bypass the worker's finally.
        // UNDISPATCHED enters immediately, then suspends on queueMutex until enqueuePacket releases the admission
        // lock; this closes the cancellation gap without running queue mutation inside the caller's critical section.
        queueJob =
            scope.handledLaunch(start = CoroutineStart.UNDISPATCHED) {
                try {
                    while (connectionStateProvider.connectionState.value == ConnectionState.Connected) {
                        val queuedPacket = queueMutex.withLock { queuedPackets.removeFirstOrNull() } ?: break
                        processQueuedPacket(queuedPacket)
                    }
                } finally {
                    finishPacketQueueGeneration(generation)
                }
            }
    }

    @Suppress("TooGenericExceptionCaught")
    private suspend fun processQueuedPacket(queuedPacket: QueuedPacket) {
        val (packet, pending, expectedConnectionVersion) = queuedPacket
        try {
            val response = sendPacket(packet, pending, expectedConnectionVersion)
            Logger.d { "queueJob packet id=${packet.id.toUInt()} waiting for QueueStatus" }
            val status = withTimeout(RESPONSE_TIMEOUT) { response.await() }
            Logger.d { "queueJob packet id=${packet.id.toUInt()} queue status $status" }
            if (status != AwaitedSendStatus.ACCEPTED) changeStatus(packet, MessageStatus.ERROR)
            removePendingIfTerminal(packet.id, pending)
        } catch (_: TimeoutCancellationException) {
            Logger.d { "queueJob packet id=${packet.id.toUInt()} queue response timeout" }
            responseMutex.withLock {
                // QueueStatus is a bounded, lossy phone-side signal in firmware. A timeout after transport dispatch is
                // therefore inconclusive: release the local queue stage, but keep any strict routing waiter alive.
                pending.completeQueue(AwaitedSendStatus.TIMED_OUT, routingTerminal = false)
                removePendingIfTerminalLocked(packet.id, pending)
            }
        } catch (e: CancellationException) {
            withContext(NonCancellable) {
                responseMutex.withLock {
                    pending.completeAll(AwaitedSendStatus.TRANSPORT_STOPPED)
                    removePendingIfTerminalLocked(packet.id, pending)
                }
                if (pending.terminalStatus != AwaitedSendStatus.ACCEPTED) {
                    changeStatusNow(packet, MessageStatus.ERROR, PERSISTED_STATUS_SHUTDOWN_WAIT)
                }
            }
            throw e // Preserve structured concurrency cancellation propagation.
        } catch (e: Exception) {
            Logger.w(e) { "queueJob packet id=${packet.id.toUInt()} failed" }
            responseMutex.withLock {
                pending.completeAll(pending.sendFailureStatus())
                removePendingIfTerminalLocked(packet.id, pending)
            }
            if (pending.terminalStatus != AwaitedSendStatus.ACCEPTED) changeStatus(packet, MessageStatus.ERROR)
        }
    }

    private suspend fun finishPacketQueueGeneration(generation: Long) = withContext(NonCancellable) {
        // Keep completion, replacement, and disconnect draining atomic with new admissions. queueGeneration
        // advances only under queueMutex: stopPacketQueue() drains every pending response, while
        // startPacketQueueLocked() advances it only after the previous queueJob is inactive. Therefore a stale
        // worker has already lost ownership to a path that drained or replaced it and must not clear its successor.
        val failedPacketIds = queueMutex.withLock {
            if (generation != queueGeneration) return@withLock emptyList()
            queueJob = null
            when {
                queueStopped || !scope.isActive -> stopAndDrainPacketQueueLocked()

                connectionStateProvider.connectionState.value != ConnectionState.Connected ->
                    stopAndDrainPacketQueueLocked()

                queuedPackets.isNotEmpty() -> {
                    startPacketQueueLocked()
                    emptyList()
                }

                else -> emptyList() // Strict routing waiters may remain after their QueueStatus completed.
            }
        }
        changeStatusesNow(failedPacketIds, MessageStatus.ERROR, PERSISTED_STATUS_SHUTDOWN_WAIT)
    }

    private suspend fun stopAndDrainPacketQueueLocked(): List<PacketStatusTarget> {
        queueStopped = true
        queuedPackets.clear()
        return completePendingResponses(AwaitedSendStatus.TRANSPORT_STOPPED)
||||||| base
        if (serviceStopped) {
            withContext(NonCancellable) {
                val failedPacketIds = queueMutex.withLock {
                    if (!deferred.isCompleted) stopAndDrainPacketQueueLocked() else emptyList()
                }
                changeStatusesNow(failedPacketIds, MessageStatus.ERROR, PERSISTED_STATUS_SHUTDOWN_WAIT)
            }
        }
        return deferred.await()
    }

    override fun stopPacketQueue() {
        // Run async so callers (non-suspend) don't block, but all mutations are
        // serialized under the same mutexes used by the queue processor and senders.
        scope.handledLaunch {
            Logger.i { "Stopping packet queueJob" }
            withContext(NonCancellable) {
                val failedPacketIds = queueMutex.withLock {
                    queueStopped = true
                    queueJob?.cancel()
                    queueJob = null
                    queueGeneration++
                    queuedPackets.clear()
                    completePendingResponses(AwaitedSendStatus.TRANSPORT_STOPPED)
                }
                changeStatusesNow(failedPacketIds, MessageStatus.ERROR, PERSISTED_STATUS_SHUTDOWN_WAIT)
            }
        }
    }

    override fun handleQueueStatus(queueStatus: QueueStatus) {
        Logger.d { "[queueStatus] ${queueStatus.toOneLineString()}" }
        val (success, isFull, requestId) =
            with(queueStatus) { Triple(res == 0 || res == ERRNO_SHOULD_RELEASE, free == 0, mesh_packet_id) }
        // Only plain res==0 "accepted, now full" is an advisory echo. ERRNO_SHOULD_RELEASE is synchronous local
        // delivery and therefore completes both the firmware-queue stage and any strict routing waiter.
        if (queueStatus.res == 0 && isFull && requestId == 0) return

        scope.handledLaunch {
            responseMutex.withLock {
                val entry =
                    if (requestId != 0) {
                        queueResponse[requestId]?.let { requestId to it }
                    } else {
                        // Firmware can omit mesh_packet_id for the active queue entry. Strict routing waiters whose
                        // queue stage already completed remain in the map, so correlate only an unfinished queue stage.
                        queueResponse.entries
                            .firstOrNull { (_, pending) -> pending.wasDispatched && !pending.queueDeferred.isCompleted }
                            ?.let { it.key to it.value }
                    }
                val (packetId, pending) = entry ?: return@withLock
                if (!pending.wasDispatched) return@withLock

                val status = success.toAwaitedSendStatus()
                pending.completeQueue(status, routingTerminal = !success || queueStatus.res == ERRNO_SHOULD_RELEASE)
                removePendingIfTerminalLocked(packetId, pending)
            }
        }
    }

    override suspend fun completeDispatchedResponse(dataRequestId: Int, complete: Boolean, from: Int?) {
        responseMutex.withLock {
            val pending = queueResponse[dataRequestId]?.takeIf { it.wasDispatched } ?: return@withLock
            val to = pending.packet.to
            if (complete && from != null && from != to && to != NodeAddress.NODENUM_BROADCAST) return@withLock
            pending.completeRouting(complete.toAwaitedSendStatus())
            removePendingIfTerminalLocked(dataRequestId, pending)
        }
    }

    /**
     * Starts the packet queue processor. Must be called while holding [queueMutex] to ensure the check-then-start is
     * atomic — preventing two concurrent callers from launching duplicate processors.
     */
    private fun startPacketQueueLocked() {
        check(queueMutex.isLocked) { "Packet queue workers must start while queueMutex is held" }
        if (queueStopped || queueJob?.isActive == true) return

        val generation = ++queueGeneration
        // Install cleanup before admission releases queueMutex so cancellation cannot bypass the worker's finally.
        // UNDISPATCHED enters immediately, then suspends on queueMutex until enqueuePacket releases the admission
        // lock; this closes the cancellation gap without running queue mutation inside the caller's critical section.
        queueJob =
            scope.handledLaunch(start = CoroutineStart.UNDISPATCHED) {
                try {
                    while (connectionStateProvider.connectionState.value == ConnectionState.Connected) {
                        val queuedPacket = queueMutex.withLock { queuedPackets.removeFirstOrNull() } ?: break
                        processQueuedPacket(queuedPacket)
                    }
                } finally {
                    finishPacketQueueGeneration(generation)
                }
            }
    }

    // Cancellation settles the pending waiters under NonCancellable before it is rethrown.
    @Suppress("TooGenericExceptionCaught", "SuspendFunSwallowedCancellation")
    private suspend fun processQueuedPacket(queuedPacket: QueuedPacket) {
        val (packet, pending, expectedConnectionVersion) = queuedPacket
        try {
            val response = sendPacket(packet, pending, expectedConnectionVersion)
            Logger.d { "queueJob packet id=${packet.id.toUInt()} waiting for QueueStatus" }
            val status = withTimeout(RESPONSE_TIMEOUT) { response.await() }
            Logger.d { "queueJob packet id=${packet.id.toUInt()} queue status $status" }
            if (status != AwaitedSendStatus.ACCEPTED) changeStatus(packet, MessageStatus.ERROR)
            removePendingIfTerminal(packet.id, pending)
        } catch (_: TimeoutCancellationException) {
            Logger.d { "queueJob packet id=${packet.id.toUInt()} queue response timeout" }
            responseMutex.withLock {
                // QueueStatus is a bounded, lossy phone-side signal in firmware. A timeout after transport dispatch is
                // therefore inconclusive: release the local queue stage, but keep any strict routing waiter alive.
                pending.completeQueue(AwaitedSendStatus.TIMED_OUT, routingTerminal = false)
                removePendingIfTerminalLocked(packet.id, pending)
            }
        } catch (e: CancellationException) {
            withContext(NonCancellable) {
                responseMutex.withLock {
                    pending.completeAll(AwaitedSendStatus.TRANSPORT_STOPPED)
                    removePendingIfTerminalLocked(packet.id, pending)
                }
                if (pending.terminalStatus != AwaitedSendStatus.ACCEPTED) {
                    changeStatusNow(packet, MessageStatus.ERROR, PERSISTED_STATUS_SHUTDOWN_WAIT)
                }
            }
            throw e // Preserve structured concurrency cancellation propagation.
        } catch (e: Exception) {
            Logger.w(e) { "queueJob packet id=${packet.id.toUInt()} failed" }
            responseMutex.withLock {
                pending.completeAll(pending.sendFailureStatus())
                removePendingIfTerminalLocked(packet.id, pending)
            }
            if (pending.terminalStatus != AwaitedSendStatus.ACCEPTED) changeStatus(packet, MessageStatus.ERROR)
        }
    }

    private suspend fun finishPacketQueueGeneration(generation: Long) = withContext(NonCancellable) {
        // Keep completion, replacement, and disconnect draining atomic with new admissions. queueGeneration
        // advances only under queueMutex: stopPacketQueue() drains every pending response, while
        // startPacketQueueLocked() advances it only after the previous queueJob is inactive. Therefore a stale
        // worker has already lost ownership to a path that drained or replaced it and must not clear its successor.
        val failedPacketIds = queueMutex.withLock {
            if (generation != queueGeneration) return@withLock emptyList()
            queueJob = null
            when {
                queueStopped || !scope.isActive -> stopAndDrainPacketQueueLocked()

                connectionStateProvider.connectionState.value != ConnectionState.Connected ->
                    stopAndDrainPacketQueueLocked()

                queuedPackets.isNotEmpty() -> {
                    startPacketQueueLocked()
                    emptyList()
                }

                else -> emptyList() // Strict routing waiters may remain after their QueueStatus completed.
            }
        }
        changeStatusesNow(failedPacketIds, MessageStatus.ERROR, PERSISTED_STATUS_SHUTDOWN_WAIT)
    }

    private suspend fun stopAndDrainPacketQueueLocked(): List<PacketStatusTarget> {
        queueStopped = true
        queuedPackets.clear()
        return completePendingResponses(AwaitedSendStatus.TRANSPORT_STOPPED)
=======
>>>>>>> up
    }

    override fun rearmSendAckTimeouts() {
        val session = radioInterfaceService.activeSession.value ?: return
        radioInterfaceService.launchSessionWork(scope, session) {
            val database = databaseProvider.currentDb.value
            packetRepository.value.getEnroutePackets().forEach { persisted ->
                val remaining = persisted.packet.time + SEND_ACK_TIMEOUT.inWholeMilliseconds - nowMillis
                scheduleSendAckTimeout(
                    session,
                    database,
                    PersistedStatusTarget.DataPacket(persisted.id),
                    remaining.milliseconds.coerceAtLeast(REARM_GRACE),
                )
            }
            packetRepository.value.getEnrouteReactions().forEach { persisted ->
                val remaining = persisted.reaction.timestamp + SEND_ACK_TIMEOUT.inWholeMilliseconds - nowMillis
                scheduleSendAckTimeout(
                    session,
                    database,
                    PersistedStatusTarget.Reaction(persisted.id),
                    remaining.milliseconds.coerceAtLeast(REARM_GRACE),
                )
            }
        }
    }

    /**
     * A send whose routing ACK/NAK never reaches the app (typically because it was disconnected when the radio's
     * response arrived) would stay ENROUTE — "Sending…" — forever. Stamp it as a retryable timeout instead; a late ACK
     * still upgrades it via handleAckNak.
     *
     * Timers survive disconnects. One fires while [session] is still active or [database], the one selected when it was
     * armed, is still selected; reconnecting re-arms the selected database's rows.
     */
    private suspend fun scheduleSendAckTimeout(
        session: RadioSessionContext,
        database: MeshtasticDatabase,
        target: PersistedStatusTarget,
        delayFor: Duration = SEND_ACK_TIMEOUT,
    ) {
        timeoutMutex.withLock {
            sendAckTimeoutJobs.remove(target)?.cancel()
            sendAckTimeoutJobs.values.removeAll { it.isCompleted }
            sendAckTimeoutJobs[target] = scope.handledLaunch {
                delay(delayFor)
                // Any settlement that lands before the conditional transaction wins.
                if (mayWrite(session, database)) {
                    when (target) {
                        is PersistedStatusTarget.DataPacket ->
                            packetRepository.value.timeOutEnroutePacket(target.id, Routing.Error.TIMEOUT.value)

                        is PersistedStatusTarget.Reaction ->
                            packetRepository.value.timeOutEnrouteReaction(target.id, Routing.Error.TIMEOUT.value)
                    }
                }
            }
        }
    }

    private suspend fun applyQueueStatus(target: PacketStatusTarget, status: MessageStatus): PersistedStatusTarget? =
        when (target.persistence) {
            StatusPersistence.DATA_PACKET ->
                packetRepository.value.applyOutgoingQueueStatus(target.packet, status)?.let {
                    PersistedStatusTarget.DataPacket(it.id)
                }

            StatusPersistence.REACTION ->
                packetRepository.value.applyOutgoingReactionQueueStatus(target.packet.id, status)?.let {
                    PersistedStatusTarget.Reaction(it.id)
                }
        }

    private fun MeshPacket.statusPersistence(): StatusPersistence? {
        val data = decoded ?: return null
        return when {
            data.isReaction() -> StatusPersistence.REACTION
            data.portnum.value in PERSISTED_DATA_PORT_NUMBERS -> StatusPersistence.DATA_PACKET
            else -> null
        }
    }
<<<<<<< ours

    @Suppress("TooGenericExceptionCaught")
    private suspend fun sendPacket(
        packet: MeshPacket,
        pending: PendingResponse,
        expectedConnectionVersion: Long?,
    ): Deferred<AwaitedSendStatus> {
        try {
            // Publish the dispatch epoch under the response mutex so an immediate QueueStatus/Routing response cannot
            // complete this packet before transport ownership is visible.
            responseMutex.withLock {
                val lifecycle = connectionStateProvider.connectionLifecycle.value
                if (
                    lifecycle.state !is ConnectionState.Connected ||
                    (expectedConnectionVersion != null && lifecycle.version != expectedConnectionVersion)
                ) {
                    throw RadioNotConnectedException()
                }
                val departureEpoch = lifecycle.epochs.departures
                val accepted = dispatchToRadio(ToRadio.Builder().also { wb -> wb.packet = packet }.build())
                pending.recordDispatch(accepted = accepted, departureEpoch = departureEpoch)
                if (!accepted) pending.completeAll(AwaitedSendStatus.SEND_FAILED)
            }
            if (pending.wasDispatched && pending.routingDeferred != null) {
                scheduleRoutingResponseExpiry(packet.id, pending)
            } else if (!pending.wasDispatched) {
                Logger.w { "sendToRadio dropped: no active transport accepted id=${packet.id.toUInt()}" }
            }
        } catch (ex: RadioNotConnectedException) {
            Logger.w(ex) { "sendToRadio skipped: Not connected to radio" }
            responseMutex.withLock { pending.completeAll(AwaitedSendStatus.TRANSPORT_STOPPED) }
        } catch (ex: CancellationException) {
            throw ex
        } catch (ex: Exception) {
            Logger.e(ex) { "sendToRadio error: ${ex.message}" }
            responseMutex.withLock { pending.completeAll(pending.sendFailureStatus()) }
        }
        return pending.queueDeferred
    }

    /**
     * Owns strict-routing expiry from service scope so caller cancellation cannot strand a packet-ID reservation. Queue
     * rejection, routing completion, disconnect, and service shutdown can all finish the pending response first; the
     * identity check in [removePendingIfTerminalLocked] keeps a late expiry from touching a reused ID.
     */
    private fun scheduleRoutingResponseExpiry(packetId: Int, pending: PendingResponse) {
        scope.handledLaunch {
            delay(ROUTING_RESPONSE_TIMEOUT)
            responseMutex.withLock {
                pending.completeRouting(AwaitedSendStatus.TIMED_OUT)
                removePendingIfTerminalLocked(packetId, pending)
            }
        }
    }

    private suspend fun removePendingIfTerminal(packetId: Int, pending: PendingResponse) =
        withContext(NonCancellable) { responseMutex.withLock { removePendingIfTerminalLocked(packetId, pending) } }

    private fun removePendingIfTerminalLocked(packetId: Int, pending: PendingResponse) {
        if (pending.isTerminal && queueResponse[packetId] === pending) queueResponse.remove(packetId)
    }

    private fun Boolean.toAwaitedSendStatus(): AwaitedSendStatus =
        if (this) AwaitedSendStatus.ACCEPTED else AwaitedSendStatus.RADIO_REJECTED

    private suspend fun completePendingResponses(status: AwaitedSendStatus): List<PacketStatusTarget> =
        responseMutex.withLock {
            val completedPackets = queueResponse.mapNotNull { (_, pending) ->
                pending.completeAll(status)
                PacketStatusTarget(pending.packet, pending.persistence).takeIf {
                    pending.terminalStatus != AwaitedSendStatus.ACCEPTED
                }
            }
            queueResponse.clear()
            completedPackets
        }

    private fun insertMeshLog(packetToSave: MeshLog) {
        scope.handledLaunch {
            Logger.d {
                // Never the packet itself: it carries message texts and positions.
                "insert: ${packetToSave.message_type} port=${packetToSave.portNum} from=${packetToSave.fromNum}"
            }
            meshLogRepository.value.insert(packetToSave)
        }
    }
||||||| base

    @Suppress("TooGenericExceptionCaught")
    private suspend fun sendPacket(
        packet: MeshPacket,
        pending: PendingResponse,
        expectedConnectionVersion: Long?,
    ): Deferred<AwaitedSendStatus> {
        try {
            // Publish the dispatch epoch under the response mutex so an immediate QueueStatus/Routing response cannot
            // complete this packet before transport ownership is visible.
            responseMutex.withLock {
                val lifecycle = connectionStateProvider.connectionLifecycle.value
                if (
                    lifecycle.state !is ConnectionState.Connected ||
                    (expectedConnectionVersion != null && lifecycle.version != expectedConnectionVersion)
                ) {
                    throw RadioNotConnectedException()
                }
                val departureEpoch = lifecycle.epochs.departures
                val accepted = dispatchToRadio(ToRadio.Builder().also { wb -> wb.packet = packet }.build())
                pending.recordDispatch(accepted = accepted, departureEpoch = departureEpoch)
                if (!accepted) pending.completeAll(AwaitedSendStatus.SEND_FAILED)
            }
            if (pending.wasDispatched && pending.routingDeferred != null) {
                scheduleRoutingResponseExpiry(packet.id, pending)
            } else if (!pending.wasDispatched) {
                Logger.w { "sendToRadio dropped: no active transport accepted id=${packet.id.toUInt()}" }
            }
        } catch (ex: RadioNotConnectedException) {
            Logger.w(ex) { "sendToRadio skipped: Not connected to radio" }
            responseMutex.withLock { pending.completeAll(AwaitedSendStatus.TRANSPORT_STOPPED) }
        } catch (ex: CancellationException) {
            throw ex
        } catch (ex: Exception) {
            Logger.e(ex) { "sendToRadio error: ${ex.message}" }
            responseMutex.withLock { pending.completeAll(pending.sendFailureStatus()) }
        }
        return pending.queueDeferred
    }

    /**
     * Owns strict-routing expiry from service scope so caller cancellation cannot strand a packet-ID reservation. Queue
     * rejection, routing completion, disconnect, and service shutdown can all finish the pending response first; the
     * identity check in [removePendingIfTerminalLocked] keeps a late expiry from touching a reused ID.
     */
    private fun scheduleRoutingResponseExpiry(packetId: Int, pending: PendingResponse) {
        scope.handledLaunch {
            delay(ROUTING_RESPONSE_TIMEOUT)
            responseMutex.withLock {
                pending.completeRouting(AwaitedSendStatus.TIMED_OUT)
                removePendingIfTerminalLocked(packetId, pending)
            }
        }
    }

    private suspend fun removePendingIfTerminal(packetId: Int, pending: PendingResponse) =
        withContext(NonCancellable) { responseMutex.withLock { removePendingIfTerminalLocked(packetId, pending) } }

    private fun removePendingIfTerminalLocked(packetId: Int, pending: PendingResponse) {
        if (pending.isTerminal && queueResponse[packetId] === pending) queueResponse.remove(packetId)
    }

    private fun Boolean.toAwaitedSendStatus(): AwaitedSendStatus =
        if (this) AwaitedSendStatus.ACCEPTED else AwaitedSendStatus.RADIO_REJECTED

    private suspend fun completePendingResponses(status: AwaitedSendStatus): List<PacketStatusTarget> =
        responseMutex.withLock {
            val completedPackets = queueResponse.mapNotNull { (_, pending) ->
                pending.completeAll(status)
                PacketStatusTarget(pending.packet, pending.persistence).takeIf {
                    pending.terminalStatus != AwaitedSendStatus.ACCEPTED
                }
            }
            queueResponse.clear()
            completedPackets
        }

    private fun insertMeshLog(packetToSave: MeshLog) {
        scope.handledLaunch {
            Logger.d {
                "insert: ${packetToSave.message_type} = " +
                    "${packetToSave.raw_message.toOneLineString()} from=${packetToSave.fromNum}"
            }
            meshLogRepository.value.insert(packetToSave)
        }
    }
=======
>>>>>>> up
}
