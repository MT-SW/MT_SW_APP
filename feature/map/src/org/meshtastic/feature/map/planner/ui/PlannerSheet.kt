/*
 * Copyright (c) 2025-2026 Meshtastic LLC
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
@file:OptIn(ExperimentalMaterial3Api::class)
@file:Suppress("ViewModelForwarding", "UnnecessaryLaunchedEffect")

package org.meshtastic.feature.map.planner.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import dev.zacsweers.metrox.viewmodel.metroViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeoutOrNull
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.antenna.PlannerHandoff
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.planner_cancel
import org.meshtastic.core.resources.planner_close
import org.meshtastic.core.resources.planner_credits_button
import org.meshtastic.core.resources.planner_disclaimer
import org.meshtastic.core.resources.planner_pick_banner
import org.meshtastic.core.resources.planner_title
import org.meshtastic.core.resources.planner_title_by
import org.meshtastic.core.ui.component.BottomBarMotion
import org.meshtastic.core.ui.component.ButtonRow
import org.meshtastic.core.ui.component.ModalBottomSheet
import org.meshtastic.core.ui.component.SidedButtons
import org.meshtastic.core.ui.component.SidedRow
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.icon.Close
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.util.BestSiteRequest
import org.meshtastic.feature.map.planner.state.PlannerNodeOption
import org.meshtastic.feature.map.planner.state.PlannerSide
import org.meshtastic.feature.map.planner.state.PlannerUiState
import org.meshtastic.feature.map.planner.state.PlannerViewModel

private const val NODE_WAIT_MS = 3_000L
private val CONTENT_MAX_WIDTH = 720.dp

/**
 * Bridge between the planner and the host map (supplied by each map flavour).
 *
 * The planner asks the user to tap a point on the host map by setting [pickingSide]; the host map shows
 * [PlannerMapPickBanner], and forwards the next tap to [deliverTap].
 */
@Stable
class PlannerMapBridge(
    /** Latitude / longitude of the current map centre, or null. */
    val mapCenter: () -> Pair<Double, Double>?,
    val moveTo: (lat: Double, lon: Double) -> Unit,
    val addGeoJsonLayer: (name: String, geoJson: String) -> Unit,
) {
    /** Non-null while the planner waits for a tap on the host map. Observed by the map (hint banner, tap capture). */
    var pickingSide: PlannerSide? by mutableStateOf(null)

    private var pickHandler: ((PlannerSide, Double, Double) -> Unit)? = null

    /** Called by the host map when the user taps the map while [pickingSide] != null. */
    fun deliverTap(lat: Double, lon: Double) {
        val side = pickingSide ?: return
        pickingSide = null
        pickHandler?.invoke(side, lat, lon)
    }

    /** Abandons a pending pick (host back press, banner cancel button). */
    fun cancelPick() {
        pickingSide = null
    }

    internal fun registerPickHandler(handler: ((PlannerSide, Double, Double) -> Unit)?) {
        pickHandler = handler
    }
}

/**
 * "Tap a point on the map" banner for the host map; draws nothing unless [PlannerMapBridge.pickingSide] is set. Place
 * it on top of the map (for example aligned to the top centre).
 */
@Composable
fun PlannerMapPickBanner(bridge: PlannerMapBridge, modifier: Modifier = Modifier) {
    val picking = bridge.pickingSide
    // While the bar slides away it still shows the point it asked for.
    var last by remember { mutableStateOf(picking) }
    if (picking != null) last = picking
    BottomBarMotion(visible = picking != null, modifier = modifier) {
        last?.let { PickBar(bridge, it) }
    }
}

@Composable
private fun PickBar(bridge: PlannerMapBridge, side: PlannerSide) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.inverseSurface,
        contentColor = MaterialTheme.colorScheme.inverseOnSurface,
        shadowElevation = 6.dp,
    ) {
        Row(
            modifier = Modifier.padding(start = 16.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = stringResource(Res.string.planner_pick_banner, sideName(side)),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f, fill = false),
            )
            TextButton(onClick = { bridge.cancelPick() }) {
                Text(
                    text = stringResource(Res.string.planner_cancel),
                    color = MaterialTheme.colorScheme.inversePrimary,
                )
            }
        }
    }
}

/**
 * The MT_SW Planner as a full-height bottom sheet. While [PlannerMapBridge.pickingSide] is set the sheet is hidden (its
 * state lives in the [PlannerViewModel]) so the user can tap the map; the tap sets the point and the sheet returns.
 *
 * [nodeNum] names the node "find the best place" was asked around. The planner fills in no point by itself otherwise.
 */
@Composable
fun PlannerSheet(
    visible: Boolean,
    nodeNum: Int?,
    bridge: PlannerMapBridge,
    onDismiss: () -> Unit,
    vm: PlannerViewModel = metroViewModel(),
) {
    val state by vm.uiState.collectAsState()
    val nodes by vm.nodesWithPosition.collectAsState()

    DisposableEffect(bridge, vm) {
        bridge.registerPickHandler { side, lat, lon ->
            vm.selectSide(side)
            vm.setPointFromMap(side, lat, lon)
        }
        onDispose {
            bridge.registerPickHandler(null)
            bridge.cancelPick()
        }
    }

    // An antenna the user sent from the calculator ("Use in the planner") goes to the end the user chose.
    LaunchedEffect(visible) {
        if (visible) {
            PlannerHandoff.consume()?.let { (setup, toB) ->
                val side = if (toB) PlannerSide.B else PlannerSide.A
                vm.selectSide(side)
                vm.applyAntennaSetup(side, setup)
            }
        }
    }

    LaunchedEffect(visible, nodeNum) {
        if (!visible) {
            bridge.cancelPick()
            return@LaunchedEffect
        }
        // The planner fills in no point by itself. Only "find the best place" around a node, which names it, does.
        val radius = BestSiteRequest.radiusKm.value
        if (nodeNum != null && radius != null) {
            BestSiteRequest.radiusKm.value = null
            val found =
                withTimeoutOrNull(NODE_WAIT_MS) { vm.nodesWithPosition.first { l -> l.any { it.num == nodeNum } } }
            vm.selectSide(PlannerSide.A)
            if (found != null) {
                vm.setPointFromNode(PlannerSide.A, nodeNum)
                vm.setCoverageSide(PlannerSide.A)
                vm.setSiteRadiusKm(radius)
                vm.findBestSites()
            }
        }
    }

    if (visible && bridge.pickingSide == null) {
        val sheetState =
            rememberBottomSheetState(
                initialValue = SheetValue.Hidden,
                enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
            )
        ModalBottomSheet(onDismissRequest = onDismiss, sheetState = sheetState, closeCross = false) {
            PlannerSheetContent(state = state, nodes = nodes, vm = vm, bridge = bridge, onDismiss = onDismiss)
        }
    }
}

@Composable
private fun PlannerSheetContent(
    state: PlannerUiState,
    nodes: List<PlannerNodeOption>,
    vm: PlannerViewModel,
    bridge: PlannerMapBridge,
    onDismiss: () -> Unit,
) {
    // The title row scrolls together with the content, so the window keeps one smooth background.
    val barScroll = rememberScrollState()
    Box(modifier = Modifier.fillMaxWidth().fillMaxHeight(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier =
            Modifier.widthIn(max = CONTENT_MAX_WIDTH)
                .fillMaxWidth()
                .verticalScrollWithBar(barScroll, sideMargin = 16.dp),
        ) {
            PlannerHeader(onClose = onDismiss)
            HorizontalDivider()
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                SideSelector(state = state, vm = vm)
                PointSection(state = state, nodes = nodes, vm = vm, bridge = bridge)
                StationSection(state = state, vm = vm)
                RadioSection(state = state, vm = vm)
                ResultSection(state = state)
                SnapshotSection(state = state, vm = vm)
                ProfileChartSection(state = state)
                CoverageSection(state = state, vm = vm, bridge = bridge, onShownOnMap = onDismiss)
                ExportSection(state = state, vm = vm, bridge = bridge, onShownOnMap = onDismiss)
                CreditsFooter()
            }
        }
    }
}

@Composable
private fun PlannerHeader(onClose: () -> Unit) {
    SidedRow(
        control = {
            SidedButtons(
                {
                    PlannerInfoButton(PlannerInfoTopic.GENERAL)
                },
                {
                    IconButton(onClick = onClose) {
                        Icon(MeshtasticIcons.Close, contentDescription = stringResource(Res.string.planner_close))
                    }
                },
            )
        },
        modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 4.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.Bottom,
        ) {
            Text(
                text = stringResource(Res.string.planner_title),
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.semantics { heading() },
            )
            Text(
                text = stringResource(Res.string.planner_title_by),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 3.dp),
            )
        }
    }
}

@Composable
private fun CreditsFooter() {
    var open by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = stringResource(Res.string.planner_disclaimer),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        ButtonRow {
            TextButton(onClick = { open = true }) { Text(stringResource(Res.string.planner_credits_button)) }
        }
    }
    if (open) PlannerInfoDialog(topic = PlannerInfoTopic.CREDITS, onDismiss = { open = false })
}
