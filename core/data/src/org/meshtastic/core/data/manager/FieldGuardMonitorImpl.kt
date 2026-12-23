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

/** A packet heard this soon after a message was sent says nothing new about the range. */
private const val SETTLE_SECONDS = 90
private const val MILLIS_PER_SECOND = 1000L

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
) : FieldGuardMonitor {
    /** Ids already handed to the radio; the store removes them a moment later. */
    private val handled = mutableSetOf<Long>()

    /** The newest packet of the mesh that the automatic retry has already answered. */
    private var retriedUpTo = 0

    override fun start(scope: CoroutineScope) {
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
        return nodeManager.nodeDBbyNodeNum.values
            .filter { it.num != ours && !it.viaMqtt }
            .maxOfOrNull { it.lastHeard } ?: 0
    }

    /**
     * With the automatic retry on: once our radio hears the mesh after a message has failed to get out, it is sent once
     * more, in its own place in the chat. Never more than once, and never a message older than a day.
     */
    private suspend fun retryFailed() {
        if (!prefs.autoRetry.value || connection.connectionState.value !is ConnectionState.Connected) return
        val heard = newestHeardByRadio()
        // Nothing new over the air since the last look: there is no reason to read the chats again.
        if (heard <= retriedUpTo) return
        retriedUpTo = heard
        for (contact in packetRepository.getContacts().first().keys) {
            val failed =
                packetRepository
                    .getMessagesFrom(contact, limit = RESEND_LOOKED_AT) { Node(num = 0) }
                    .first()
                    .filter { it.fromLocal && it.status == MessageStatus.ERROR }
                    .filter { it.routingError in OUT_OF_RANGE_ERRORS && it.uuid !in prefs.retried.value }
                    .filter { nowMillis - it.receivedTime < RETRY_AGE_MS }
                    .filter { heard > it.receivedTime / MILLIS_PER_SECOND + SETTLE_SECONDS }
            for (message in failed.reversed()) {
                Logger.i { "Automatic retry: the mesh is heard again, sending a failed message once more" }
                prefs.markRetried(message.uuid)
                sendMessage.resend(message.uuid, contact)
            }
        }
    }
}
