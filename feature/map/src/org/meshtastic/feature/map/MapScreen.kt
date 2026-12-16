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
package org.meshtastic.feature.map

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.zacsweers.metrox.viewmodel.metroViewModel
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.map
import org.meshtastic.core.ui.component.FloatingBarDarker
import org.meshtastic.core.ui.component.FloatingBarUnderlap
import org.meshtastic.core.ui.component.MainAppBar
import org.meshtastic.core.ui.component.SosBarScreen
import org.meshtastic.core.ui.util.LocalMapViewProvider
import org.meshtastic.feature.map.component.LocalOpenMeshHud

@Composable
fun MapScreen(
    onClickNodeChip: (Int) -> Unit,
    navigateToNodeDetails: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SharedMapViewModel = metroViewModel(),
    waypointId: Int? = null,
    plannerNodeNum: Int? = null,
    focusNodeNum: Int? = null,
    /** Null hides the mesh view button, for platforms with no camera. */
    onOpenMeshHud: (() -> Unit)? = null,
) {
    val ourNodeInfo by viewModel.ourNodeInfo.collectAsStateWithLifecycle()
    val isConnected by viewModel.isConnected.collectAsStateWithLifecycle()

    @Suppress("ViewModelForwarding")
    Scaffold(
        modifier = modifier,
        topBar = {
            MainAppBar(
                sosScreen = SosBarScreen.MAP,
                title = stringResource(Res.string.map),
                ourNode = ourNodeInfo,
                showNodeChip = ourNodeInfo != null && isConnected,
                canNavigateUp = false,
                onNavigateUp = {},
                actions = {},
                onClickChip = { onClickNodeChip(it.num) },
            )
        },
    ) { paddingValues ->
        // The map runs under the floating bar (shows through its glass); its bottom controls sit above the bar.
        FloatingBarUnderlap()
        FloatingBarDarker()
        CompositionLocalProvider(LocalOpenMeshHud provides onOpenMeshHud) {
            LocalMapViewProvider.current?.MapView(
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                navigateToNodeDetails = navigateToNodeDetails,
                waypointId = waypointId,
                plannerNodeNum = plannerNodeNum,
                focusNodeNum = focusNodeNum,
            )
        }
    }
}
