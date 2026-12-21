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
package org.meshtastic.feature.map.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import org.meshtastic.core.navigation.MapRoute
import org.meshtastic.core.navigation.NodesRoute
import org.meshtastic.core.navigation.PanelOpener
import org.meshtastic.core.navigation.PanelTarget
import org.meshtastic.core.ui.component.OpenInPanelButton
import org.meshtastic.core.ui.component.openAction
import org.meshtastic.feature.map.horizon.TerrainHorizonScreen
import org.meshtastic.feature.map.hud.MeshHudScreen

fun EntryProviderScope<NavKey>.mapGraph(backStack: NavBackStack<NavKey>, panelOpener: PanelOpener? = null) {
    entry<MapRoute.Map> { args ->
        val mapScreen = org.meshtastic.core.ui.util.LocalMapMainScreenProvider.current
        Box(Modifier.fillMaxSize()) {
            mapScreen(
                { id -> backStack.add(NodesRoute.NodeDetail(id)) }, // onClickNodeChip
                { id -> backStack.add(NodesRoute.NodeDetail(id)) }, // navigateToNodeDetails
                args.waypointId,
                args.plannerNodeNum,
                args.focusNodeNum,
                { backStack.add(MapRoute.MeshHud()) }, // onOpenMeshHud
            )
            // Each platform's map draws its own toolbars, so the action floats over the top edge's center.
            OpenInPanelButton(
                panelOpener.openAction(PanelTarget.Map),
                Modifier.align(Alignment.TopCenter).statusBarsPadding(),
            )
        }
    }
    meshHudEntry(backStack)
}

/**
 * The mesh view (terrain panorama and camera). Shared by the phone's and the desktop's navigation graph, since a deep
 * link can open it on either; [onOpenNode] says where a tapped node's details open.
 */
fun EntryProviderScope<NavKey>.meshHudEntry(
    backStack: NavBackStack<NavKey>,
    onOpenNode: (Int) -> Unit = { num -> backStack.add(NodesRoute.NodeDetail(num)) },
) {
    // No pane metadata: the view takes the whole window. The terrain panorama opens first and the camera is one tap
    // away; a traceroute or a track is drawn in the air, so those open straight in the camera.
    entry<MapRoute.MeshHud> { args ->
        val needsCamera = args.tracerouteDestNum != null || args.trackNodeNum != null
        var camera by rememberSaveable { mutableStateOf(needsCamera) }
        if (!camera) {
            TerrainHorizonScreen(
                focusNodeNum = args.focusNodeNum,
                onNavigateUp = dropUnlessResumed { backStack.removeLastOrNull() },
                onOpenCamera = { camera = true },
                onOpenNode = onOpenNode,
            )
            return@entry
        }
        MeshHudScreen(
            focusNodeNum = args.focusNodeNum,
            onNavigateUp = dropUnlessResumed { if (needsCamera) backStack.removeLastOrNull() else camera = false },
            onOpenNode = onOpenNode,
            tracerouteDestNum = args.tracerouteDestNum,
            tracerouteRequestId = args.tracerouteRequestId,
            tracerouteLogUuid = args.tracerouteLogUuid,
            trackNodeNum = args.trackNodeNum,
            // The map opens the waypoint's own dialog, whose edit has the pickers. The map replaces this view and
            // the map it was opened from, so back does not pass through either again.
            onEditWaypoint = { id ->
                val below = backStack.getOrNull(backStack.lastIndex - 1)
                backStack.add(MapRoute.Map(waypointId = id))
                backStack.removeAt(backStack.lastIndex - 1)
                if (below is MapRoute.Map) backStack.removeAt(backStack.lastIndex - 1)
            },
        )
    }
}
