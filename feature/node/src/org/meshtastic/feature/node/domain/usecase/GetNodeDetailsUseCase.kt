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
package org.meshtastic.feature.node.domain.usecase

import kotlinx.coroutines.flow.Flow
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.feature.node.detail.NodeDetailUiState

/** Use case for retrieving comprehensive details for a specific node. */
interface GetNodeDetailsUseCase {
    /**
     * The full history of the node. Used by the statistics screens; it arrives only when everything is read.
     * [maxTelemetry] is how many of the node's newest telemetry readings the metrics lists reach back.
     */
    operator fun invoke(nodeId: Int, maxTelemetry: Int = MeshLogRepository.DEFAULT_MAX_LOGS): Flow<NodeDetailUiState>

    /**
     * Like [invoke], but reads the full history only of the [sources] a screen shows; the other kinds are read as the
     * newest few entries only.
     */
    fun forSources(
        nodeId: Int,
        sources: Set<NodeLogSource>,
        maxTelemetry: Int = MeshLogRepository.DEFAULT_MAX_LOGS,
    ): Flow<NodeDetailUiState> = invoke(nodeId, maxTelemetry)

    /** Only the newest entries: enough to know which statistics exist, and ready at once. For the detail screen. */
    fun summary(nodeId: Int): Flow<NodeDetailUiState>
}
