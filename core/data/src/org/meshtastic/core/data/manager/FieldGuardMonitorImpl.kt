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
import org.meshtastic.sdk.ConnectionState

private const val CHECK_MS = 20_000L

/** A waiting message is given up after a week. */
private const val WAITING_SECONDS = 7 * 24 * 60 * 60

/** How far back in a chat the failed message is looked for. */
private const val RESEND_LOOKED_AT = 100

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

    override fun start(scope: CoroutineScope) {
        scope.launch {
            while (isActive) {
                safeCatching { checkPlan() }.onFailure { Logger.e(it) { "Return guard failed" } }
                safeCatching { sendWaiting() }.onFailure { Logger.e(it) { "Sending a waiting message failed" } }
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
            when {
                nowSeconds - message.queuedAt > WAITING_SECONDS -> prefs.remove(message.id)

                message.resendUuid != 0L -> resendWhenInRange(message)

                (nodeManager.nodeDBbyNodeNum[message.nodeNum]?.lastHeard ?: 0) > message.queuedAt &&
                    presence[message.nodeNum]?.state != NodePresenceState.OFFLINE -> {
                    Logger.i { "Waiting message: the node is heard again, sending" }
                    handled += message.id
                    sendMessage(message.text, message.contactKey)
                    prefs.remove(message.id)
                }
            }
        }
    }

    /** Sends a failed message once more, in its own place in the chat, when our radio hears anyone again. */
    private suspend fun resendWhenInRange(message: WaitingMessage) {
        val ours = nodeManager.myNodeNum.value
        val heardAnyone =
            // Only what our radio itself received: not our own packets and not what came over the internet.
            nodeManager.nodeDBbyNodeNum.values.any {
                it.num != ours && !it.viaMqtt && it.lastHeard > message.queuedAt
            }
        if (!heardAnyone) return
        // Once: a second failure is offered to the person again instead of being repeated by itself.
        handled += message.id
        val stillFailed =
            packetRepository
                .getMessagesFrom(message.contactKey, limit = RESEND_LOOKED_AT) { Node(num = 0) }
                .first()
                .any { it.uuid == message.resendUuid && it.status == MessageStatus.ERROR }
        Logger.i { "Waiting message: in range again, sending the failed one again: $stillFailed" }
        if (stillFailed) sendMessage.resend(message.resendUuid, message.contactKey)
        prefs.remove(message.id)
    }
}
