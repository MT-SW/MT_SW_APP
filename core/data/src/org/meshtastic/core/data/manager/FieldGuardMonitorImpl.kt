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
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import org.meshtastic.core.common.util.DateFormatter
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.common.util.nowSeconds
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.model.ContactKey
import org.meshtastic.core.model.Message
import org.meshtastic.core.model.MessageStatus
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.NodePresence
import org.meshtastic.core.model.NodePresenceState
import org.meshtastic.core.repository.ConnectionStateProvider
import org.meshtastic.core.repository.FieldGuardMonitor
import org.meshtastic.core.repository.FieldGuardPrefs
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.core.repository.MeshNotificationManager
import org.meshtastic.core.repository.NodeManager
import org.meshtastic.core.repository.PacketRepository
import org.meshtastic.core.repository.ReturnPlan
import org.meshtastic.core.repository.ServiceRepository
import org.meshtastic.core.repository.SosController
import org.meshtastic.core.repository.SosPrefs
import org.meshtastic.core.repository.WaitingMessage
import org.meshtastic.core.repository.nodePresenceFlow
import org.meshtastic.core.repository.usecase.SendMessageUseCase
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.getStringSuspend
import org.meshtastic.core.resources.guard_message
import org.meshtastic.core.resources.guard_notify_due
import org.meshtastic.core.resources.guard_notify_expired
import org.meshtastic.core.resources.guard_notify_sent
import org.meshtastic.core.resources.guard_notify_soon
import org.meshtastic.core.resources.guard_title
import org.meshtastic.proto.Routing
import org.meshtastic.sdk.ConnectionState

private const val CHECK_MS = 20_000L

/** A waiting message is given up after a week. */
private const val WAITING_SECONDS = 7 * 24 * 60 * 60

/** How far back in a chat failed messages are looked for. */
private const val RESEND_LOOKED_AT = 20

/** A failed message with one of these did not reach anyone, which a later try in range can change. */
private val OUT_OF_RANGE_ERRORS =
    setOf(Routing.Error.MAX_RETRANSMIT.value, Routing.Error.NO_ROUTE.value, Routing.Error.TIMEOUT.value)

private const val RETRY_AGE_MS = 24 * 60 * 60 * 1000L

@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class FieldGuardMonitorImpl(
    private val prefs: FieldGuardPrefs,
    private val sos: SosController,
    private val sosPrefs: SosPrefs,
    private val sendMessage: SendMessageUseCase,
    private val nodeManager: NodeManager,
    private val connection: ConnectionStateProvider,
    private val notifications: MeshNotificationManager,
    private val meshLogRepository: MeshLogRepository,
    private val packetRepository: PacketRepository,
    private val serviceRepository: ServiceRepository,
) : FieldGuardMonitor {
    /** Ids already handed to the radio; the store removes them a moment later. */
    private val handled = mutableSetOf<Long>()

    private val backoff = RetryBackoff()

    /** The message sent again whose outcome is awaited, and how often each one was sent in this run of the app. */
    private var inFlight: Long? = null
    private val attempts = mutableMapOf<Long, Int>()

    override fun start(scope: CoroutineScope) {
        scope.launch {
            serviceRepository.meshPacketFlow.collect { packet ->
                // Only what our radio received from someone else: that says the mesh is in range.
                val ours = nodeManager.myNodeNum.value
                if (packet.from != 0 && packet.from != ours && packet.via_mqtt != true) backoff.packetHeard()
            }
        }
        scope.launch {
            while (isActive) {
                safeCatching { checkPlan() }.onFailure { Logger.e(it) { "Return guard failed" } }
                safeCatching { sendWaiting() }.onFailure { Logger.e(it) { "Sending a waiting message failed" } }
                safeCatching { retryFailed() }.onFailure { Logger.e(it) { "Automatic retry failed" } }
                delay(CHECK_MS)
            }
        }
    }

    @Suppress("ReturnCount")
    private suspend fun checkPlan() {
        val plan = prefs.plan.value ?: return
        if (plan.sent) return
        val now = nowMillis
        when {
            now >= plan.deadline + ReturnPlan.EXPIRE_MS -> {
                Logger.w { "Return guard: expired while the app could not act" }
                prefs.setPlan(null)
                notify(getStringSuspend(Res.string.guard_notify_expired))
            }

            // The SOS needs the radio; without it this waits and tries again.
            now >= plan.deadline + ReturnPlan.GRACE_MS -> {
                if (connection.connectionState.value !is ConnectionState.Connected || sos.state.value.running) return
                Logger.w { "Return guard: no confirmation, sending SOS" }
                val time = DateFormatter.formatDateTime(plan.deadline)
                val text = getStringSuspend(Res.string.guard_message, time) + " " + plan.note
                sos.start(
                    sosPrefs.config.value.copy(
                        message = text.trim(),
                        includePosition = true,
                        targetMessages = emptyMap(),
                    ),
                )
                prefs.setPlan(plan.copy(sent = true))
                notify(getStringSuspend(Res.string.guard_notify_sent))
            }

            now >= plan.deadline && plan.reminded < 2 -> {
                prefs.setPlan(plan.copy(reminded = 2))
                notify(getStringSuspend(Res.string.guard_notify_due))
            }

            plan.isDue(now) && plan.reminded < 1 -> {
                prefs.setPlan(plan.copy(reminded = 1))
                notify(getStringSuspend(Res.string.guard_notify_soon))
            }
        }
    }

    private suspend fun notify(text: String) {
        val config = sosPrefs.config.value
        notifications.showAlertNotification(
            contactKey = ContactKey.broadcast(config.channels.firstOrNull() ?: 0).value,
            name = getStringSuspend(Res.string.guard_title),
            alert = text,
        )
    }

    private suspend fun sendWaiting() {
        val waiting = prefs.waiting.value
        if (waiting.isEmpty() || connection.connectionState.value !is ConnectionState.Connected) return
        // The activity status the nodes share; empty when none does.
        val presence = meshLogRepository.nodePresenceFlow().first()
        for (message in waiting) {
            if (message.id in handled) continue
            val since = maxOf(message.queuedAt.toLong(), message.sendAt)
            when {
                nowSeconds - since > WAITING_SECONDS -> prefs.remove(message.id)

                isDue(message, presence) -> {
                    Logger.i { "Waiting message: its moment has come (timed: ${message.sendAt > 0}), sending" }
                    handled += message.id
                    sendMessage(message.text, message.contactKey)
                    prefs.remove(message.id)
                }
            }
        }
    }

    private fun isDue(message: WaitingMessage, presence: Map<Int, NodePresence>): Boolean = when {
        message.sendAt > 0 -> nowSeconds >= message.sendAt

        message.nodeNum == 0 -> newestHeardByRadio() > message.queuedAt

        else -> {
            val heard = nodeManager.nodeDBbyNodeNum[message.nodeNum]?.lastHeard ?: 0
            heard > message.queuedAt && presence[message.nodeNum]?.state != NodePresenceState.OFFLINE
        }
    }

    /** When our radio itself last heard someone else: not our own packets and not what came over the internet. */
    private fun newestHeardByRadio(): Int {
        val ours = nodeManager.myNodeNum.value
        return nodeManager.nodeDBbyNodeNum.values.filter { it.num != ours && !it.viaMqtt }.maxOfOrNull { it.lastHeard }
            ?: 0
    }

    /**
     * With the automatic retry on: failed messages are sent once more, one at a time, at the pace of [RetryBackoff].
     * Never a message older than a day.
     */
    private suspend fun retryFailed() {
        if (!prefs.autoRetry.value || connection.connectionState.value !is ConnectionState.Connected) return
        val failed = failedMessages()
        // One at a time: nothing more goes out until the last one has an outcome.
        when {
            inFlight != null -> Unit
            failed.isEmpty() -> backoff.reset()
            else -> retryOne(failed)
        }
    }

    /** The failed messages of the last day, after taking in how the one sent last has ended. */
    private suspend fun failedMessages(): List<Pair<String, Message>> {
        val failed = mutableListOf<Pair<String, Message>>()
        var found = false
        for (contact in packetRepository.getContacts().first().keys) {
            val own =
                packetRepository
                    .getMessagesFrom(contact, limit = RESEND_LOOKED_AT) { Node(num = 0) }
                    .first()
                    .filter { it.fromLocal }
            val awaited = own.firstOrNull { it.uuid == inFlight }
            if (awaited != null) found = true
            when (awaited?.status) {
                MessageStatus.DELIVERED,
                MessageStatus.RECEIVED,
                -> {
                    Logger.i { "Automatic retry: it got through, starting over" }
                    backoff.reset()
                    inFlight = null
                }

                MessageStatus.ERROR -> inFlight = null

                else -> Unit
            }
            own.filter { it.status == MessageStatus.ERROR && it.routingError in OUT_OF_RANGE_ERRORS }
                .filter { nowMillis - it.receivedTime < RETRY_AGE_MS }
                .forEach { failed += contact to it }
        }
        // A message deleted in the meantime has no outcome to wait for.
        if (!found) inFlight = null
        return failed
    }

    private suspend fun retryOne(failed: List<Pair<String, Message>>) {
        backoff.failed()
        if (!backoff.isDue()) return
        // The one tried least often first, then the oldest: one that cannot get through does not hold back the rest.
        val (contact, message) =
            failed.minWith(
                compareBy<Pair<String, Message>> { attempts[it.second.uuid] ?: 0 }.thenBy { it.second.receivedTime },
            )
        Logger.i { "Automatic retry: sending one failed message again (${failed.size} waiting)" }
        backoff.sent()
        attempts[message.uuid] = (attempts[message.uuid] ?: 0) + 1
        inFlight = message.uuid
        sendMessage.resend(message.uuid, contact)
    }
}
