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
@file:Suppress("MagicNumber")

package org.meshtastic.feature.map.planner.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeoutOrNull
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.close
import org.meshtastic.core.resources.planner_cancel
import org.meshtastic.core.resources.planner_site_near_node
import org.meshtastic.core.resources.planner_sites_about
import org.meshtastic.core.resources.planner_sites_button
import org.meshtastic.core.resources.planner_sites_cover
import org.meshtastic.core.resources.planner_sites_item
import org.meshtastic.core.resources.planner_sites_less
import org.meshtastic.core.resources.planner_sites_more
import org.meshtastic.core.resources.planner_sites_none
import org.meshtastic.core.resources.planner_sites_remove
import org.meshtastic.core.resources.planner_sites_same
import org.meshtastic.core.resources.planner_sites_searching
import org.meshtastic.core.resources.planner_sites_title
import org.meshtastic.core.ui.component.IndeterminateProgressLine
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.ProgressLine
import org.meshtastic.core.ui.component.SidedButtons
import org.meshtastic.core.ui.component.SidedRow
import org.meshtastic.core.ui.component.StyledSurface
import org.meshtastic.core.ui.component.buttonsAlignment
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.icon.Close
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.PinDrop
import org.meshtastic.core.ui.util.BestSiteRequest
import org.meshtastic.feature.map.component.MapButton
import org.meshtastic.feature.map.planner.SiteCandidate
import org.meshtastic.feature.map.planner.SitePins
import org.meshtastic.feature.map.planner.state.PlannerSide
import org.meshtastic.feature.map.planner.state.PlannerViewModel
import kotlin.math.abs
import kotlin.math.roundToInt

private const val NODE_WAIT_MS = 5_000L

/** One place in words: how far and which way, what it reaches and how that compares with the start. */
@Composable
internal fun sitePlaceText(number: Int, site: SiteCandidate): String {
    val percent = (site.gain * 100).roundToInt()
    val compared =
        when {
            percent > 0 -> stringResource(Res.string.planner_sites_more, percent)
            percent < 0 -> stringResource(Res.string.planner_sites_less, abs(percent))
            else -> stringResource(Res.string.planner_sites_same)
        }
    val row =
        stringResource(Res.string.planner_sites_item, number, site.distanceM.roundToInt(), site.bearingDeg.roundToInt())
    val cover = stringResource(Res.string.planner_sites_cover, (site.share * 100).roundToInt())
    return "$row\n$cover, $compared"
}

/**
 * The places button of a map's top toolbar. With places found it opens their list; with none it starts a search
 * ([onSearch]) or, on a map without one, is not there at all.
 */
@Composable
fun SitePinsButton(nodeNum: Int?, onSearch: (() -> Unit)? = null) {
    val allPins by SitePins.shown.collectAsState()
    val owner by SitePins.owner.collectAsState()
    val count = if (owner == nodeNum) allPins.size else 0
    if (count == 0 && onSearch == null) return
    MapButton(
        icon = MeshtasticIcons.PinDrop,
        contentDescription =
        if (count > 0) {
            stringResource(Res.string.planner_sites_button, count)
        } else {
            stringResource(Res.string.planner_site_near_node)
        },
        onClick = {
            if (count > 0) {
                Logger.i { "Miejsca: lista ${if (SitePins.listOpen.value) "zamknięta" else "otwarta"}" }
                SitePins.listOpen.value = !SitePins.listOpen.value
            } else {
                onSearch?.invoke()
            }
        },
        iconTint = if (count > 0) MaterialTheme.colorScheme.primary else null,
    )
}

/**
 * What lies over the map for the places: the search asked from a node ([nodeNum]), its progress as a long bar at the
 * foot of the map, and the narrow numbered list at the right edge, which is the legend of the pins.
 */
@Composable
@Suppress("LambdaParameterInRestartableEffect")
fun SitePinsOverlay(
    nodeNum: Int?,
    onFocus: (lat: Double, lon: Double) -> Unit,
    modifier: Modifier = Modifier,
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
    Box(modifier = modifier.fillMaxWidth(), contentAlignment = Alignment.BottomEnd) {
        when {
            asked && progress != null -> SiteSearchBar(progress, onCancel = vm::cancelSiteSearch)

            listOpen && pins.isNotEmpty() ->
                SiteList(
                    pins = pins,
                    onFocus = onFocus,
                    onRemove = {
                        Logger.i { "Miejsca: pinezki usunięte" }
                        SitePins.listOpen.value = false
                        vm.clearSites()
                        SitePins.shown.value = emptyList()
                    },
                )

            asked && state.coverageError != null ->
                MapPane {
                    Text(stringResource(Res.string.planner_sites_none), modifier = Modifier.padding(12.dp))
                }
        }
    }
}

/** The search in progress: a long grey bar along the foot of the map. */
@Composable
private fun SiteSearchBar(progress: Float, onCancel: () -> Unit) {
    // The same pane as the map's buttons, so it reads as a part of the map.
    MapPane(modifier = Modifier.fillMaxWidth()) {
        SidedRow(
            control = {
                IconButton(onClick = onCancel) {
                    Icon(MeshtasticIcons.Close, contentDescription = stringResource(Res.string.planner_cancel))
                }
            },
            modifier = Modifier.padding(start = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(stringResource(Res.string.planner_sites_searching), style = MaterialTheme.typography.bodyMedium)
                // The terrain is fetched first and says nothing about how far it is: the bar slides until the
                // places start to be counted, then it fills.
                if (progress > 0f) {
                    ProgressLine(progress = progress, modifier = Modifier.fillMaxWidth())
                } else {
                    IndeterminateProgressLine(modifier = Modifier.fillMaxWidth())
                }
            }
        }
    }
}

@Composable
private fun MapPane(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    StyledSurface(
        group = UiOptions.GROUP_MAP,
        shape = MaterialTheme.shapes.large,
        modifier = modifier,
        baseColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        floating = true,
        content = content,
    )
}

@Composable
private fun SiteList(pins: List<SiteCandidate>, onFocus: (lat: Double, lon: Double) -> Unit, onRemove: () -> Unit) {
    MapPane(modifier = Modifier.widthIn(max = LIST_WIDTH.dp)) {
        Column(modifier = Modifier.padding(start = 12.dp, end = 4.dp, bottom = 8.dp)) {
            SidedRow(
                control = {
                    SidedButtons(
                        {
                            InfoButton(Res.string.planner_sites_title, Res.string.planner_sites_about)
                        },
                        {
                            IconButton(onClick = { SitePins.listOpen.value = false }) {
                                Icon(MeshtasticIcons.Close, contentDescription = stringResource(Res.string.close))
                            }
                        },
                    )
                },
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    stringResource(Res.string.planner_sites_title),
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleSmall,
                )
            }
            Column(
                modifier =
                Modifier.heightIn(max = LIST_HEIGHT.dp)
                    .verticalScrollWithBar(rememberScrollState())
                    .padding(end = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                pins.forEachIndexed { index, site ->
                    Text(
                        sitePlaceText(index + 1, site),
                        modifier = Modifier.fillMaxWidth().clickable { onFocus(site.point.lat, site.point.lon) },
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }
            OutlinedButton(
                onClick = onRemove,
                modifier = Modifier.align(buttonsAlignment()).padding(end = 8.dp, top = 8.dp),
            ) {
                Text(stringResource(Res.string.planner_sites_remove))
            }
        }
    }
}

private const val LIST_WIDTH = 260
private const val LIST_HEIGHT = 200
