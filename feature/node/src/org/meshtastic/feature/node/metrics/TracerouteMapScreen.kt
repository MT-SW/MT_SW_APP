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
package org.meshtastic.feature.node.metrics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.flowOf
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.TracerouteOverlay
import org.meshtastic.core.model.effectiveLongName
import org.meshtastic.core.model.fullRouteDiscovery
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.mesh_hud_open
import org.meshtastic.core.resources.traceroute
import org.meshtastic.core.resources.traceroute_showing_nodes
import org.meshtastic.core.ui.component.Card
import org.meshtastic.core.ui.component.MainAppBar
import org.meshtastic.core.ui.component.Quality
import org.meshtastic.core.ui.component.SosBarScreen
import org.meshtastic.core.ui.component.WindowKind
import org.meshtastic.core.ui.component.rememberWindowMotion
import org.meshtastic.core.ui.icon.CenterFocusStrong
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Route
import org.meshtastic.core.ui.util.LocalTracerouteMapOverlayInsetsProvider
import org.meshtastic.core.ui.util.LocalTracerouteMapProvider
import org.meshtastic.feature.node.domain.usecase.NodeLogSource
import org.meshtastic.proto.Position

@Composable
fun TracerouteMapScreen(
    metricsViewModel: MetricsViewModel,
    requestId: Int,
    logUuid: String? = null,
    /** Null hides the mesh view button, for platforms with no camera. */
    onOpenMeshHud: (() -> Unit)? = null,
    onNavigateUp: () -> Unit,
) {
    // Only the kinds of data this screen shows are read in full (the rest as the newest entries).
    remember(metricsViewModel) { metricsViewModel.useSources(setOf(NodeLogSource.TRACEROUTE)) }
    val state by metricsViewModel.state.collectAsStateWithLifecycle()
    val snapshotPositions by
        remember(logUuid) {
            logUuid?.let(metricsViewModel::tracerouteSnapshotPositions) ?: flowOf(emptyMap<Int, Position>())
        }
            .collectAsStateWithLifecycle(emptyMap<Int, Position>())
    val tracerouteResult =
        if (logUuid != null) {
            state.tracerouteResults.find { it.uuid == logUuid }
        } else {
            state.tracerouteResults.find { it.fromRadio.packet?.decoded?.request_id == requestId }
        }
    val routeDiscovery = tracerouteResult?.fromRadio?.packet?.fullRouteDiscovery
    val overlayFromLogs =
        remember(routeDiscovery, requestId) {
            routeDiscovery?.let { TracerouteOverlay(requestId, it.route, it.route_back, it.snr_towards, it.snr_back) }
        }
    val overlayFromService = remember(requestId) { metricsViewModel.getTracerouteOverlay(requestId) }
    val overlay = overlayFromLogs ?: overlayFromService
    LaunchedEffect(Unit) { metricsViewModel.clearTracerouteResponse() }

    TracerouteMapScaffold(
        title = state.node?.effectiveLongName ?: stringResource(Res.string.traceroute),
        overlay = overlay,
        snapshotPositions = snapshotPositions,
        onNavigateUp = onNavigateUp,
        onOpenMeshHud = onOpenMeshHud,
    )
}

@Composable
private fun TracerouteMapScaffold(
    title: String,
    overlay: TracerouteOverlay?,
    snapshotPositions: Map<Int, Position>,
    onNavigateUp: () -> Unit,
    onOpenMeshHud: (() -> Unit)?,
    modifier: Modifier = Modifier,
) {
    var tracerouteNodesShown by remember { mutableStateOf(0) }
    var tracerouteNodesTotal by remember { mutableStateOf(0) }
    val insets = LocalTracerouteMapOverlayInsetsProvider.current
    // MT_SW: the map with its legend slides in from the bottom instead of appearing at once.
    val motion = rememberWindowMotion(WindowKind.BOTTOM)
    LaunchedEffect(motion) { motion.open() }
    Scaffold(
        modifier = modifier,
        topBar = {
            MainAppBar(
                sosScreen = SosBarScreen.NODES,
                title = title,
                ourNode = null,
                showNodeChip = false,
                canNavigateUp = true,
                onNavigateUp = onNavigateUp,
                actions = {
                    onOpenMeshHud?.let { onClick ->
                        IconButton(onClick = onClick) {
                            Icon(
                                MeshtasticIcons.CenterFocusStrong,
                                contentDescription = stringResource(Res.string.mesh_hud_open),
                            )
                        }
                    }
                },
                onClickChip = {},
            )
        },
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues).then(motion.modifier)) {
            LocalTracerouteMapProvider.current(
                overlay,
                snapshotPositions,
                { shown: Int, total: Int ->
                    tracerouteNodesShown = shown
                    tracerouteNodesTotal = total
                },
                Modifier.fillMaxSize(),
            )
            Column(
                modifier = Modifier.align(insets.overlayAlignment).padding(insets.overlayPadding),
                horizontalAlignment = insets.contentHorizontalAlignment,
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                TracerouteNodeCount(shown = tracerouteNodesShown, total = tracerouteNodesTotal)
                TracerouteLegend()
            }
        }
    }
}

@Composable
private fun TracerouteLegend(modifier: Modifier = Modifier) {
    // Every hop is coloured by the quality its SNR rates, the same palette as the signal indicators in the app.
    Card(modifier = modifier) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Quality.entries.reversed().forEach { quality ->
                LegendRow(color = quality.color.invoke(), label = stringResource(quality.nameRes))
            }
        }
    }
}

@Composable
private fun TracerouteNodeCount(modifier: Modifier = Modifier, shown: Int, total: Int) {
    Card(modifier = modifier) {
        Text(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            text = stringResource(Res.string.traceroute_showing_nodes, shown, total),
            style = MaterialTheme.typography.labelMedium,
        )
    }
}

@Composable
private fun LegendRow(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = MeshtasticIcons.Route,
            contentDescription = null,
            tint = color,
            modifier = Modifier.padding(end = 8.dp).size(18.dp),
        )
        Text(text = label, style = MaterialTheme.typography.labelMedium)
    }
}
