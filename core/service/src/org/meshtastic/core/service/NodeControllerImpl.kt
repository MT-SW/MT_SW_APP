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

import co.touchlab.kermit.Logger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import org.meshtastic.core.common.util.forEachInWindow
import org.meshtastic.core.common.util.handledLaunch
import org.meshtastic.core.repository.MeshNotificationManager
import org.meshtastic.core.repository.NodeController
import org.meshtastic.core.repository.NodeManager
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.PacketRepository
import org.meshtastic.core.repository.RadioRequestRejectedException
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.proto.Config
import org.meshtastic.sdk.AdminApi
import org.meshtastic.sdk.AdminResult
import org.meshtastic.sdk.NodeId

/**
 * [NodeController] implementation: favorite, ignore, mute, and remove nodes.
 *
 * Focused collaborator of [RadioControllerImpl]. Commands go to the local node through the session's SDK admin API
 * without waiting for its answer, and the local node DB is updated optimistically. Favorite/ignore are idempotent
 * (no-op when already in the requested state).
 */
internal class NodeControllerImpl(
    private val sessionAdmin: SessionAdmin,
    private val nodeManager: NodeManager,
    private val serviceNotifications: MeshNotificationManager,
    private val packetRepository: Lazy<PacketRepository>,
    private val scope: CoroutineScope,
    private val nodeRepository: NodeRepository,
    private val uiPrefs: UiPrefs,
) : NodeController {

    init {
        // MT_SW: removals the radio has not confirmed (the link dropped first) go out again after every connect.
        scope.launch {
            sessionAdmin.activeSession.collectLatest { session -> if (session != null) resumePendingRemovals() }
        }
    }

    private suspend fun resumePendingRemovals() {
        delay(RESUME_SETTLE_MS)
        val myNum = withTimeoutOrNull(RESUME_WAIT_MS) { nodeManager.myNodeNum.filterNotNull().first() } ?: return
        val pending = uiPrefs.pendingRadioRemovals(myNum)
        if (pending.isEmpty()) return
        Logger.i { "Pending node removals: sending ${pending.size} remove command(s) to the radio again" }
        nodeRepository.deleteNodes(pending.toList())
        pending.toList().forEachInWindow(REMOVE_WINDOW) { removeByNodenum(it) }
        Logger.i { "Pending node removals: ${pending.size} command(s) sent, waiting for the radio to confirm" }
    }

    @Suppress("ReturnCount")
    override suspend fun setFavorite(nodeNum: Int, favorite: Boolean, destNum: Int?): Boolean {
        val myNum = nodeManager.myNodeNum.value ?: return false
        val target = destNum ?: myNum
        if (target != myNum) return setRemoteFavorite(target, nodeNum, favorite)
        val node = nodeManager.nodeDBbyNodeNum[nodeNum]
        if (node != null && node.isFavorite != favorite) {
            sessionAdmin.launch("Set favorite") { setFavorite(NodeId(node.num), favorite) }
            nodeManager.updateNode(node.num) { it.copy(isFavorite = favorite) }
            // Only favorites are warned about, so a warning left on an unfavorited node would never clear.
            if (!favorite && node.num != myNum) serviceNotifications.cancelLowBatteryNotification(node.num)
        }
        return true
    }

    /** The node list of another radio is not known here, so the command is sent and only its answer counts. */
    private suspend fun setRemoteFavorite(target: Int, nodeNum: Int, favorite: Boolean): Boolean {
        if (favorite && nodeManager.nodeDBbyNodeNum[target]?.user?.role == Config.DeviceConfig.Role.CLIENT_BASE) {
            // MT_SW: a Client Base does not favorite a node when it learns its contact, and a favorite for a node it
            // does not know does nothing. So the contact goes first and the favorite only after it is confirmed.
            val known = nodeManager.nodeDBbyNodeNum[nodeNum]
            val longName = known?.user?.long_name.orEmpty()
            val contact = buildRemoteContact(known, nodeNum, longName, known?.user?.short_name.orEmpty())
            if (!onRemote(target) { addContact(contact) }) {
                Logger.w { "Zdalne ulubione: urządzenie ${target.toUInt()} nie potwierdziło kontaktu, pominięto" }
                return false
            }
        }
        return onRemote(target) { setFavorite(NodeId(nodeNum), favorite) }
    }

    private suspend fun onRemote(target: Int, command: suspend AdminApi.() -> AdminResult<*>): Boolean {
        val result = sessionAdmin.run { forNode(NodeId(target)).command() }
        val delivered = result is AdminResult.Success
        Logger.i { "Zdalna lista węzłów urządzenia ${target.toUInt()}: potwierdzone=$delivered" }
        return delivered
    }

    @Suppress("ReturnCount")
    override suspend fun setIgnored(nodeNum: Int, ignored: Boolean, destNum: Int?): Boolean {
        val myNum = nodeManager.myNodeNum.value ?: return false
        val target = destNum ?: myNum
        if (target != myNum) return onRemote(target) { setIgnored(NodeId(nodeNum), ignored) }
        val node = nodeManager.nodeDBbyNodeNum[nodeNum]
        if (node != null && node.isIgnored != ignored) {
            sessionAdmin.launch("Set ignored") { setIgnored(NodeId(node.num), ignored) }
            nodeManager.updateNode(node.num) { it.copy(isIgnored = ignored) }
            scope.handledLaunch { packetRepository.value.updateFilteredBySender(node.user.id, ignored) }
        }
        return true
    }

    override suspend fun removeRemoteNode(nodeNum: Int, destNum: Int): Boolean =
        onRemote(destNum) { removeNode(NodeId(nodeNum)) }

    override suspend fun toggleMuted(nodeNum: Int) {
        nodeManager.myNodeNum.value ?: return
        val node = nodeManager.nodeDBbyNodeNum[nodeNum] ?: return
        sessionAdmin.launch("Toggle muted") { toggleMuted(NodeId(node.num)) }
        nodeManager.updateNode(node.num) { it.copy(isMuted = !node.isMuted) }
    }

    override suspend fun removeByNodenum(nodeNum: Int) {
        nodeManager.removeByNodenum(nodeNum)
        val myNum = nodeManager.myNodeNum.value ?: return
        // Written down first: the radio answers slowly over Bluetooth, and a link that drops before it has handled
        // the command must not bring the node back. Cleared again when the radio confirms.
        uiPrefs.editPendingRadioRemovals(myNum) { it + nodeNum }
        if (sessionAdmin.activeSession.value == null) {
            Logger.i { "Node removal for $nodeNum kept for the next connection (no radio session)" }
        } else {
            sendRemoval(myNum, nodeNum)
        }
    }

    /**
     * A busy moment can make the radio link refuse the command; wait and try again, or the radio keeps the node and it
     * returns on the next connect. The call returns when the radio has answered (or after a timeout, when the removal
     * stays on the pending list), so callers can keep a few removals in flight at once.
     */
    private suspend fun sendRemoval(myNum: Int, nodeNum: Int) {
        repeat(REMOVE_ATTEMPTS) { attempt ->
            try {
                val result =
                    withTimeoutOrNull(REMOVE_CONFIRM_TIMEOUT_MS) {
                        sessionAdmin.await("Remove node") { removeNode(NodeId(nodeNum)) }
                    }
                when (result) {
                    is AdminResult.Success -> uiPrefs.editPendingRadioRemovals(myNum) { it - nodeNum }

                    null -> Logger.w { "Node removal for $nodeNum: no answer from the radio in time, kept as pending" }

                    else -> {
                        Logger.w { "Node removal for $nodeNum was not applied: $result" }
                        nodeManager.cancelPendingRemoval(nodeNum)
                    }
                }
                return
            } catch (e: RadioRequestRejectedException) {
                // Node removal has always been local-first and is allowed while disconnected.
                if (attempt == REMOVE_ATTEMPTS - 1) {
                    Logger.w(e) { "Remove-node admin command for $nodeNum was not admitted; local removal retained" }
                } else {
                    delay(REMOVE_RETRY_DELAY_MS)
                }
            }
        }
    }
}

private const val REMOVE_ATTEMPTS = 8
private const val REMOVE_RETRY_DELAY_MS = 100L
private const val RESUME_SETTLE_MS = 8_000L
private const val RESUME_WAIT_MS = 30_000L
private const val REMOVE_CONFIRM_TIMEOUT_MS = 10_000L
private const val REMOVE_WINDOW = 4
