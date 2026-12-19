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
package org.meshtastic.core.domain.usecase.settings

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.withContext
import org.meshtastic.core.common.util.forEachInWindow
import org.meshtastic.core.model.Node
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.RadioController
import org.meshtastic.sdk.ConnectionState
import kotlin.time.Duration.Companion.days

/** Use case for cleaning up nodes from the database. */
@SingleIn(AppScope::class)
@Inject
open class CleanNodeDatabaseUseCase(
    private val nodeRepository: NodeRepository,
    private val radioController: RadioController,
    private val removalProgress: NodeRemovalProgress,
) {
    /** Identifies nodes that match the cleanup criteria. */
    open suspend fun getNodesToClean(
        olderThanDays: Float,
        onlyUnknownNodes: Boolean,
        currentTimeSeconds: Long,
    ): List<Node> {
        val sevenDaysAgoSeconds = currentTimeSeconds - 7.days.inWholeSeconds
        val olderThanTimestamp = currentTimeSeconds - olderThanDays.toInt().days.inWholeSeconds

        val nodesToConsider =
            if (onlyUnknownNodes) {
                val olderNodes = nodeRepository.getNodesOlderThan(olderThanTimestamp.toInt())
                val unknownNodes = nodeRepository.getUnknownNodes()
                olderNodes.filter { itNode -> unknownNodes.any { it.num == itNode.num } }
            } else {
                nodeRepository.getNodesOlderThan(olderThanTimestamp.toInt())
            }

        return nodesToConsider.filterNot { node ->
            (node.hasPKC && node.lastHeard >= sevenDaysAgoSeconds) || node.isIgnored || node.isFavorite
        }
    }

    /**
     * Every unknown node -- one that never introduced itself (no node info) and that we hold no public key for --
     * regardless of when it was last heard. Favorites and ignored nodes are always kept.
     */
    open suspend fun getAllUnknownNodesToClean(): List<Node> =
        nodeRepository.getUnknownNodes().filterNot { node -> node.hasPKC || node.isIgnored || node.isFavorite }

    /**
     * Empties the app's own node database (optionally keeping favorites) without touching the radio, so it works while
     * disconnected. A connected radio simply sends its nodes again on the next sync.
     */
    open suspend fun clearAppNodeDatabase(preserveFavorites: Boolean = true) {
        nodeRepository.clearNodeDB(preserveFavorites = preserveFavorites)
    }

    /**
     * Nodes whose public key no longer matches the one on file (the "key mismatch" security state), regardless of age.
     * Favorites, ignored nodes and our own node are always kept.
     */
    open suspend fun getMismatchedKeyNodesToClean(): List<Node> {
        val myNum = nodeRepository.myNodeInfo.value?.myNodeNum
        return nodeRepository.nodeDBbyNum.value.values.filter { node ->
            node.mismatchKey && !node.isIgnored && !node.isFavorite && node.num != myNum
        }
    }

    /** Performs the cleanup of specified nodes. */
    open suspend fun cleanNodes(nodeNums: List<Int>) {
        if (nodeNums.isEmpty()) return

        nodeRepository.deleteNodes(nodeNums)
        val state = radioController.connectionState.value
        Logger.i { "Clean nodes: removed ${nodeNums.size} node(s) from the app database, radio state=$state" }
        // The radio has to be told too, otherwise every node comes back from its own database on the next connect.
        // Run to the end even if the screen is closed meanwhile, and pace the commands: a Bluetooth link only accepts
        // a few queued writes at a time, so a burst of hundreds of removals would otherwise be mostly dropped.
        if (state != ConnectionState.Connected) {
            Logger.w { "Clean nodes: radio not connected ($state), removal is kept for the next connection" }
        }
        withContext(NonCancellable) {
            removalProgress.start(nodeNums.size)
            var done = 0
            // A few removals wait for the radio's answer at the same time: faster than one by one, and a radio that
            // answers slowly (Bluetooth) is not flooded.
            try {
                nodeNums.forEachInWindow(REMOVE_WINDOW) { nodeNum ->
                    radioController.removeByNodenum(nodeNum)
                    removalProgress.advance()
                    if (++done % PROGRESS_LOG_EVERY == 0) Logger.i { "Clean nodes: $done of ${nodeNums.size} done" }
                }
            } finally {
                removalProgress.finish()
            }
        }
        Logger.i { "Clean nodes: sent ${nodeNums.size} remove command(s) to the radio" }
    }

    private companion object {
        const val REMOVE_WINDOW = 4
        const val PROGRESS_LOG_EVERY = 50
    }
}
