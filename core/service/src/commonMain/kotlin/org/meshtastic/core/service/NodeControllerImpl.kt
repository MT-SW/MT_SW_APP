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
@file:Suppress("ReturnCount")

package org.meshtastic.core.service

import co.touchlab.kermit.Logger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import org.meshtastic.core.common.util.handledLaunch
import org.meshtastic.core.repository.MeshNotificationManager
import org.meshtastic.core.repository.NodeController
import org.meshtastic.core.repository.NodeManager
import org.meshtastic.core.repository.PacketRepository
import org.meshtastic.core.repository.RadioRequestRejectedException
import org.meshtastic.proto.Config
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
) : NodeController {

<<<<<<< ours
    override suspend fun setFavorite(nodeNum: Int, favorite: Boolean, destNum: Int?): Boolean {
        val myNum = nodeManager.myNodeNum.value ?: return false
        val target = destNum ?: myNum
        return if (target == myNum) {
            // Local radio: idempotent against our own node DB, mirrors previous behavior exactly.
            val node = nodeManager.nodeDBbyNodeNum[nodeNum]
            if (node != null && node.isFavorite != favorite) {
                commandSender.sendAdmin(myNum) {
                    if (favorite) {
                        AdminMessage.Builder().also { wb -> wb.set_favorite_node = node.num }.build()
                    } else {
                        AdminMessage.Builder().also { wb -> wb.remove_favorite_node = node.num }.build()
                    }
                }
                nodeManager.updateNode(node.num) { it.copy(isFavorite = favorite) }
                // Only favorites are warned about, so a warning left on an unfavorited node would never clear.
                if (!favorite && node.num != myNum) serviceNotifications.cancelLowBatteryNotification(node.num)
            }
            true
        } else {
            // Remote radio: fire the admin command over the mesh via the established admin session and wait for its
            // routing ACK/NAK. We have no visibility into the remote radio's own node DB (and the target node may not
            // even be in ours), so this is unconditional — no local idempotency check, no local DB update.
            if (favorite && nodeManager.nodeDBbyNodeNum[target]?.user?.role == Config.DeviceConfig.Role.CLIENT_BASE) {
                // MT_SW: a Client Base does not favorite a node when it learns its contact, and a favorite for a node
                // it does not know does nothing. So the contact goes first (with the key when we hold one) and the
                // favorite only after the device has confirmed it.
                val known = nodeManager.nodeDBbyNodeNum[nodeNum]
                val longName = known?.user?.long_name.orEmpty()
                val contact = buildRemoteContact(known, nodeNum, longName, known?.user?.short_name.orEmpty())
                val contactSent =
                    commandSender.sendAdminAndAwaitDelivery(target) {
                        AdminMessage.Builder().also { wb -> wb.add_contact = contact }.build()
                    }
                if (!contactSent) {
                    Logger.w { "Zdalne ulubione: urządzenie ${target.toUInt()} nie potwierdziło kontaktu, pominięto" }
                    return false
                }
            }
            commandSender.sendAdminAndAwaitDelivery(target) {
                if (favorite) {
                    AdminMessage.Builder().also { wb -> wb.set_favorite_node = nodeNum }.build()
                } else {
                    AdminMessage.Builder().also { wb -> wb.remove_favorite_node = nodeNum }.build()
                }
            }
||||||| base
    override suspend fun setFavorite(nodeNum: Int, favorite: Boolean) {
        val myNum = nodeManager.myNodeNum.value ?: return
        val node = nodeManager.nodeDBbyNodeNum[nodeNum] ?: return
        if (node.isFavorite != favorite) {
            commandSender.sendAdmin(myNum) {
                if (favorite) {
                    AdminMessage.Builder().also { wb -> wb.set_favorite_node = node.num }.build()
                } else {
                    AdminMessage.Builder().also { wb -> wb.remove_favorite_node = node.num }.build()
                }
            }
            nodeManager.updateNode(node.num) { it.copy(isFavorite = favorite) }
            // Only favorites are warned about, so a warning left on an unfavorited node would never clear.
            if (!favorite && node.num != myNum) serviceNotifications.cancelLowBatteryNotification(node.num)
=======
    override suspend fun setFavorite(nodeNum: Int, favorite: Boolean) {
        val myNum = nodeManager.myNodeNum.value ?: return
        val node = nodeManager.nodeDBbyNodeNum[nodeNum] ?: return
        if (node.isFavorite != favorite) {
            sessionAdmin.launch("Set favorite") { setFavorite(NodeId(node.num), favorite) }
            nodeManager.updateNode(node.num) { it.copy(isFavorite = favorite) }
            // Only favorites are warned about, so a warning left on an unfavorited node would never clear.
            if (!favorite && node.num != myNum) serviceNotifications.cancelLowBatteryNotification(node.num)
>>>>>>> up
        }
    }

<<<<<<< ours
    override suspend fun setIgnored(nodeNum: Int, ignored: Boolean, destNum: Int?): Boolean {
        val myNum = nodeManager.myNodeNum.value ?: return false
        val target = destNum ?: myNum
        return if (target == myNum) {
            val node = nodeManager.nodeDBbyNodeNum[nodeNum]
            if (node != null && node.isIgnored != ignored) {
                commandSender.sendAdmin(myNum) {
                    if (ignored) {
                        AdminMessage.Builder().also { wb -> wb.set_ignored_node = node.num }.build()
                    } else {
                        AdminMessage.Builder().also { wb -> wb.remove_ignored_node = node.num }.build()
                    }
                }
                nodeManager.updateNode(node.num) { it.copy(isIgnored = ignored) }
                scope.handledLaunch { packetRepository.value.updateFilteredBySender(node.user.id, ignored) }
            }
            true
        } else {
            commandSender.sendAdminAndAwaitDelivery(target) {
                if (ignored) {
                    AdminMessage.Builder().also { wb -> wb.set_ignored_node = nodeNum }.build()
                } else {
                    AdminMessage.Builder().also { wb -> wb.remove_ignored_node = nodeNum }.build()
                }
            }
||||||| base
    override suspend fun setIgnored(nodeNum: Int, ignored: Boolean) {
        val myNum = nodeManager.myNodeNum.value ?: return
        val node = nodeManager.nodeDBbyNodeNum[nodeNum] ?: return
        if (node.isIgnored != ignored) {
            commandSender.sendAdmin(myNum) {
                if (ignored) {
                    AdminMessage.Builder().also { wb -> wb.set_ignored_node = node.num }.build()
                } else {
                    AdminMessage.Builder().also { wb -> wb.remove_ignored_node = node.num }.build()
                }
            }
            nodeManager.updateNode(node.num) { it.copy(isIgnored = ignored) }
            scope.handledLaunch { packetRepository.value.updateFilteredBySender(node.user.id, ignored) }
=======
    override suspend fun setIgnored(nodeNum: Int, ignored: Boolean) {
        nodeManager.myNodeNum.value ?: return
        val node = nodeManager.nodeDBbyNodeNum[nodeNum] ?: return
        if (node.isIgnored != ignored) {
            sessionAdmin.launch("Set ignored") { setIgnored(NodeId(node.num), ignored) }
            nodeManager.updateNode(node.num) { it.copy(isIgnored = ignored) }
            scope.handledLaunch { packetRepository.value.updateFilteredBySender(node.user.id, ignored) }
>>>>>>> up
        }
    }

    override suspend fun toggleMuted(nodeNum: Int) {
        nodeManager.myNodeNum.value ?: return
        val node = nodeManager.nodeDBbyNodeNum[nodeNum] ?: return
        sessionAdmin.launch("Toggle muted") { toggleMuted(NodeId(node.num)) }
        nodeManager.updateNode(node.num) { it.copy(isMuted = !node.isMuted) }
    }

<<<<<<< ours
    override suspend fun removeRemoteNode(nodeNum: Int, destNum: Int): Boolean =
        commandSender.sendAdminAndAwaitDelivery(destNum) {
            AdminMessage.Builder().also { wb -> wb.remove_by_nodenum = nodeNum }.build()
        }

    override suspend fun removeByNodenum(packetId: Int, nodeNum: Int) {
||||||| base
    override suspend fun removeByNodenum(packetId: Int, nodeNum: Int) {
=======
    override suspend fun removeByNodenum(nodeNum: Int) {
>>>>>>> up
        nodeManager.removeByNodenum(nodeNum)
<<<<<<< ours
        val myNum = nodeManager.myNodeNum.value ?: return
        // The transport admits only a few writes at a time (Bluetooth especially), so a busy moment makes it reject the
        // command. Wait and retry instead of silently dropping it, or the radio keeps the node and it returns on the
        // next connect.
        repeat(REMOVE_ATTEMPTS) { attempt ->
            try {
                commandSender.sendAdmin(myNum, packetId) {
                    AdminMessage.Builder().also { wb -> wb.remove_by_nodenum = nodeNum }.build()
                }
                return
            } catch (e: PacketQueueRejectedException) {
                if (attempt == REMOVE_ATTEMPTS - 1) {
                    // Node removal has always been local-first and is allowed while disconnected. Preserve that
                    // contract when the connected transport cannot admit the best-effort radio cleanup command.
                    Logger.w(e) { "Remove-node admin command for $nodeNum was not admitted; local removal retained" }
                } else {
                    delay(REMOVE_RETRY_DELAY_MS)
                }
||||||| base
        val myNum = nodeManager.myNodeNum.value ?: return
        try {
            commandSender.sendAdmin(myNum, packetId) {
                AdminMessage.Builder().also { wb -> wb.remove_by_nodenum = nodeNum }.build()
=======
        nodeManager.myNodeNum.value ?: return
        try {
            sessionAdmin.launch(
                "Remove node",
                onResult = { result -> if (result !is AdminResult.Success) nodeManager.cancelPendingRemoval(nodeNum) },
            ) {
                removeNode(NodeId(nodeNum))
>>>>>>> up
            }
<<<<<<< ours
||||||| base
        } catch (e: PacketQueueRejectedException) {
            // Node removal has always been local-first and is allowed while disconnected. Preserve that contract when
            // the connected transport is transitioning and cannot admit the best-effort radio cleanup command.
            Logger.w(e) { "Remove-node admin command for $nodeNum was not admitted; local removal retained" }
=======
        } catch (e: RadioRequestRejectedException) {
            // Node removal has always been local-first and is allowed while disconnected; the radio cleanup is
            // best-effort.
            Logger.w(e) { "Remove-node admin command for $nodeNum was not admitted; local removal retained" }
>>>>>>> up
        }
    }
}

private const val REMOVE_ATTEMPTS = 8
private const val REMOVE_RETRY_DELAY_MS = 100L
