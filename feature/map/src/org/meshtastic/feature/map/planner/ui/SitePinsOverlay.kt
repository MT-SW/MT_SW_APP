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
package org.meshtastic.feature.map.planner.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.touchlab.kermit.Logger
import dev.zacsweers.metrox.viewmodel.metroViewModel
import kotlin.math.abs
import kotlin.math.roundToInt
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeoutOrNull
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.planner_cancel
import org.meshtastic.core.resources.planner_site_near_node
import org.meshtastic.core.resources.planner_sites_better
import org.meshtastic.core.resources.planner_sites_button
import org.meshtastic.core.resources.planner_sites_legend
import org.meshtastic.core.resources.planner_sites_none
import org.meshtastic.core.resources.planner_sites_remove
import org.meshtastic.core.resources.planner_sites_row
import org.meshtastic.core.resources.planner_sites_same
import org.meshtastic.core.resources.planner_sites_searching
import org.meshtastic.core.resources.planner_sites_title
import org.meshtastic.core.resources.planner_sites_worse
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.ProgressLine
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.PinDrop
import org.meshtastic.core.ui.util.BestSiteRequest
import org.meshtastic.feature.map.component.MapButton
import org.meshtastic.feature.map.planner.SiteCandidate
import org.meshtastic.feature.map.planner.SitePins
import org.meshtastic.feature.map.planner.state.PlannerSide
import org.meshtastic.feature.map.planner.state.PlannerViewModel

private const val NODE_WAIT_MS = 5_000L

/** One place in words: its number, how far and which way, what it reaches and how that compares with the start. */
@Composable
internal fun sitePlaceText(number: Int, site: SiteCandidate): String {
    val percent = (site.gain * 100).roundToInt()
    val compared =
        when {
            percent > 0 -> stringResource(Res.string.planner_sites_better, percent)
            percent < 0 -> stringResource(Res.string.planner_sites_worse, abs(percent))
            else -> stringResource(Res.string.planner_sites_same)
        }
    val row =
        stringResource(
            Res.string.planner_sites_row,
            number,
            site.distanceM.roundToInt(),
            site.bearingDeg.roundToInt(),
            (site.share * 100).roundToInt(),
        )
    return "$row\n$compared"
}

/**
 * What the map shows for the places asked from a node: the search itself (when [nodeNum] is set and a search is waiting),
 * its progress, and then a button that opens the numbered list, which is the legend of the pins.
 */
@Composable
fun SitePinsOverlay(
    nodeNum: Int?,
    onFocus: (lat: Double, lon: Double) -> Unit,
    modifier: Modifier = Modifier,
    /** Starts a search from this map; without it the button shows up only once there are places. */
    onSearch: (() -> Unit)? = null,
    vm: PlannerViewModel = metroViewModel(),
) {
    val state by vm.uiState.collectAsState()
    val allPins by SitePins.shown.collectAsState()
    val owner by SitePins.owner.collectAsState()
    val pins = if (owner == nodeNum) allPins else emptyList()
    val requested by BestSiteRequest.radiusKm.collectAsState()
    val listOpen by SitePins.listOpen.collectAsState()
    var asked by remember { mutableStateOf(false) }

    LaunchedEffect(nodeNum, requested) {
        val radius = BestSiteRequest.radiusKm.value
        if (nodeNum == null || radius == null || !BestSiteRequest.pinsOnly.value) return@LaunchedEffect
        BestSiteRequest.pinsOnly.value = false
        val found = withTimeoutOrNull(NODE_WAIT_MS) { vm.nodesWithPosition.first { l -> l.any { it.num == nodeNum } } }
        val node = found?.firstOrNull { it.num == nodeNum }
        if (node == null) {
            Logger.w { "Miejsca: brak pozycji węzła, nie szukam" }
            return@LaunchedEffect
        }
        vm.selectSide(PlannerSide.A)
        vm.setCoverageSide(PlannerSide.A)
        vm.setPointFromNode(PlannerSide.A, nodeNum)
        vm.setSiteRadiusKm(radius)
        vm.setSiteCount(BestSiteRequest.count.value)
        onFocus(node.lat, node.lon)
        asked = true
        vm.findBestSites(forNode = nodeNum)
        // Cleared last: it is a key of this effect.
        BestSiteRequest.radiusKm.value = null
    }

    val progress = state.siteProgress
    when {
        asked && progress != null ->
            Surface(modifier = modifier.widthIn(max = 320.dp), shape = MaterialTheme.shapes.large) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(stringResource(Res.string.planner_sites_searching))
                    ProgressLine(progress = progress, modifier = Modifier.fillMaxWidth())
                    OutlinedButton(onClick = { vm.cancelSiteSearch() }) {
                        Text(stringResource(Res.string.planner_cancel))
                    }
                }
            }

        pins.isNotEmpty() ->
            MapButton(
                icon = MeshtasticIcons.PinDrop,
                contentDescription = stringResource(Res.string.planner_sites_button, pins.size),
                onClick = { SitePins.listOpen.value = true },
                modifier = modifier,
                iconTint = MaterialTheme.colorScheme.primary,
            )

        asked && state.coverageError != null ->
            Surface(modifier = modifier.widthIn(max = 320.dp), shape = MaterialTheme.shapes.large) {
                Text(stringResource(Res.string.planner_sites_none), modifier = Modifier.padding(12.dp))
            }

        onSearch != null ->
            MapButton(
                icon = MeshtasticIcons.PinDrop,
                contentDescription = stringResource(Res.string.planner_site_near_node),
                onClick = onSearch,
                modifier = modifier,
            )
    }

    if (listOpen && pins.isNotEmpty()) {
        MeshtasticDialog(
            title = stringResource(Res.string.planner_sites_title),
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth().verticalScrollWithBar(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.Start,
                ) {
                    Text(stringResource(Res.string.planner_sites_legend), style = MaterialTheme.typography.bodySmall)
                    pins.forEachIndexed { index, site -> Text(sitePlaceText(index + 1, site)) }
                    OutlinedButton(
                        onClick = {
                            SitePins.listOpen.value = false
                            vm.clearSites()
                            SitePins.shown.value = emptyList()
                        },
                    ) {
                        Text(stringResource(Res.string.planner_sites_remove))
                    }
                }
            },
            onDismiss = { SitePins.listOpen.value = false },
        )
    }
}
