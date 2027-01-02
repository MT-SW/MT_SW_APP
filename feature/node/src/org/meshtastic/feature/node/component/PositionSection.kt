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
@file:Suppress("LongMethod")

package org.meshtastic.feature.node.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import co.touchlab.kermit.Logger
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessorOrNull
import org.meshtastic.core.common.util.MeasurementSystem
import org.meshtastic.core.common.util.isDesktopPlatform
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.util.toDistanceString
import org.meshtastic.core.navigation.MapRoute
import org.meshtastic.core.navigation.NodeDetailRoute
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.mesh_hud_open
import org.meshtastic.core.resources.node_show_on_map
import org.meshtastic.core.resources.open_compass
import org.meshtastic.core.resources.planner_site_hint
import org.meshtastic.core.resources.planner_site_near_node
import org.meshtastic.core.resources.planner_site_radius
import org.meshtastic.core.resources.planner_sites_count
import org.meshtastic.core.resources.planner_title
import org.meshtastic.core.resources.trips_title
import org.meshtastic.core.ui.component.ExpandMotion
import org.meshtastic.core.ui.component.FilledTonalButton
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.icon.CellTower
import org.meshtastic.core.ui.icon.CenterFocusStrong
import org.meshtastic.core.ui.icon.Compass
import org.meshtastic.core.ui.icon.Distance
import org.meshtastic.core.ui.icon.Hiking
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.Map
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.PinDrop
import org.meshtastic.core.ui.util.BestSiteRequest
import org.meshtastic.core.ui.util.HikeImportRequest
import org.meshtastic.core.ui.util.HikeImporter
import org.meshtastic.core.ui.util.LocalInlineMapProvider
import org.meshtastic.core.ui.util.LocalPlannerAvailable
import org.meshtastic.core.ui.util.TripsWindowRequest
import org.meshtastic.core.ui.util.rememberMeshHudSupported
import org.meshtastic.feature.node.di.FeatureNodeCommonMainMtswAccessors
import org.meshtastic.feature.node.model.NodeDetailAction

private const val MAP_HEIGHT_DP = 200
private const val MAP_START_DELAY_MILLIS = 350L

/**
 * Inline position content shown beneath the Position row in the Telemetry section. Displays the inline map with
 * distance badge, linked coordinates, and compass button.
 */
@Composable
internal fun PositionInlineContent(
    node: Node,
    ourNode: Node?,
    displayUnits: MeasurementSystem,
    onAction: (NodeDetailAction) -> Unit,
) {
    val distance = ourNode?.distance(node)?.takeIf { it > 0 }?.toDistanceString(displayUnits)

    PositionMap(node, distance)
    LinkedCoordinatesItem(node = node, displayUnits = displayUnits)
    Spacer(Modifier.height(8.dp))
    FilledTonalButton(
        onClick = { onAction(NodeDetailAction.OpenCompass(node, displayUnits)) },
        modifier = Modifier.fillMaxWidth(),
    ) {
        Icon(MeshtasticIcons.Compass, null, Modifier.size(ButtonDefaults.IconSize))
        Spacer(Modifier.width(6.dp))
        Text(
            text = stringResource(Res.string.open_compass),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
    ExpandMotion(visible = rememberMeshHudSupported() && node.validPosition != null) {
        Spacer(Modifier.height(8.dp))
        FilledTonalButton(
            onClick = { onAction(NodeDetailAction.Navigate(MapRoute.MeshHud(focusNodeNum = node.num))) },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Icon(MeshtasticIcons.CenterFocusStrong, null, Modifier.size(ButtonDefaults.IconSize))
            Spacer(Modifier.width(6.dp))
            Text(
                text = stringResource(Res.string.mesh_hud_open),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
    // Centre the main map on this node and draw it above any others standing on the same spot.
    ExpandMotion(visible = node.validPosition != null) {
        Spacer(Modifier.height(8.dp))
        FilledTonalButton(
            onClick = { onAction(NodeDetailAction.Navigate(MapRoute.Map(focusNodeNum = node.num))) },
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
        ) {
            Icon(MeshtasticIcons.Map, null, Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
            Text(
                text = stringResource(Res.string.node_show_on_map),
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
    // MT_SW: the hikes (own route with pictures) belong to this device's own node only.
    ExpandMotion(visible = ourNode != null && ourNode.num == node.num) {
        Spacer(Modifier.height(8.dp))
        FilledTonalButton(
            onClick = {
                Logger.i { "Wędrówki: otwarcie z szczegółów własnego węzła" }
                TripsWindowRequest.requested.value = true
                onAction(NodeDetailAction.Navigate(MapRoute.Map()))
            },
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
        ) {
            Icon(MeshtasticIcons.Hiking, null, Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
            Text(
                text = stringResource(Res.string.trips_title),
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
    // MT_SW: a hike that this node sent to us. The button is grey until the node has sent one.
    val importer: HikeImporter? = remember { graphAccessorOrNull<FeatureNodeCommonMainMtswAccessors>()?.hikeImporter }
    ExpandMotion(value = importer?.takeIf { ourNode == null || ourNode.num != node.num }) { importer ->
        val received by importer.receivedFrom.collectAsStateWithLifecycle()
        val hikeId = received[node.num]
        Spacer(Modifier.height(8.dp))
        FilledTonalButton(
            onClick = {
                Logger.i { "Wędrówki: otwarcie wędrówki odebranej od węzła" }
                HikeImportRequest.pendingReplay.value = hikeId
                onAction(NodeDetailAction.Navigate(MapRoute.Map()))
            },
            enabled = hikeId != null,
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
        ) {
            Icon(MeshtasticIcons.Hiking, null, Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
            Text(
                text = stringResource(Res.string.trips_title),
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
    // Open the native MT_SW Planner for this node (position-gated).
    ExpandMotion(visible = LocalPlannerAvailable.current && node.validPosition != null) {
        Spacer(Modifier.height(8.dp))
        FilledTonalButton(
            onClick = { onAction(NodeDetailAction.Navigate(MapRoute.Map(plannerNodeNum = node.num))) },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Icon(MeshtasticIcons.CellTower, null, Modifier.size(ButtonDefaults.IconSize))
            Spacer(Modifier.width(6.dp))
            Text(
                text = stringResource(Res.string.planner_title),
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Spacer(Modifier.height(8.dp))
        var chooseRadius by remember { mutableStateOf(false) }
        var chosenRadius by remember { mutableStateOf<Int?>(null) }
        if (chooseRadius) {
            // Around a node the search stays close by; wider areas are for the planner itself.
            MeshtasticDialog(
                title = stringResource(Res.string.planner_site_radius),
                message = stringResource(Res.string.planner_site_hint),
                choices =
                NEARBY_RADII_M.associate { meters ->
                    "$meters m" to
                        {
                            chosenRadius = meters
                        }
                },
                onDismiss = { chooseRadius = false },
            )
        }
        chosenRadius?.let { meters ->
            MeshtasticDialog(
                title = stringResource(Res.string.planner_sites_count),
                choices =
                BestSiteRequest.COUNTS.associate { count ->
                    "$count" to
                        {
                            BestSiteRequest.radiusKm.value = meters / METERS_PER_KM
                            BestSiteRequest.count.value = count
                            BestSiteRequest.pinsOnly.value = true
                            // The places are shown on this node's own map, next to where its positions are kept.
                            onAction(NodeDetailAction.Navigate(NodeDetailRoute.PositionLog(node.num)))
                        }
                },
                onDismiss = { chosenRadius = null },
            )
        }
        FilledTonalButton(
            onClick = { chooseRadius = true },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Icon(MeshtasticIcons.PinDrop, null, Modifier.size(ButtonDefaults.IconSize))
            Spacer(Modifier.width(6.dp))
            Text(
                text = stringResource(Res.string.planner_site_near_node),
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

private const val METERS_PER_KM = 1000.0

@Suppress("MagicNumber")
private val NEARBY_RADII_M = listOf(100, 200, 300, 500, 750, 1000)

@Composable
private fun PositionMap(node: Node, distance: String?) {
    Box(modifier = Modifier.padding(vertical = 4.dp)) {
        // The map engine is heavy to start; letting the rest of the details appear first keeps opening them smooth.
        // Only on the desktop: the phone opens the map with the rest of the screen, as it always did.
        var mapReady by remember { mutableStateOf(!isDesktopPlatform) }
        LaunchedEffect(Unit) {
            if (!mapReady) {
                delay(MAP_START_DELAY_MILLIS)
                mapReady = true
            }
        }
        Surface(
            shape = MaterialTheme.shapes.large,
            color =
            if (isDesktopPlatform) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface,
            modifier = Modifier.fillMaxWidth().height(MAP_HEIGHT_DP.dp),
        ) {
            if (mapReady) LocalInlineMapProvider.current(node, Modifier.fillMaxSize())
        }
        if (distance != null && distance.isNotEmpty()) {
            Surface(
                modifier = Modifier.padding(12.dp).align(Alignment.TopEnd),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.9f),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(MeshtasticIcons.Distance, null, Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(distance, style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}
