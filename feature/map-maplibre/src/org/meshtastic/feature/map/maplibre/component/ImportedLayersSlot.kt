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
package org.meshtastic.feature.map.maplibre.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.zacsweers.metrox.viewmodel.metroViewModel
import org.meshtastic.core.ui.component.crossRoom
import org.meshtastic.feature.map.component.CustomMapLayersSheet
import org.meshtastic.feature.map.layers.MapLayersViewModel
import org.meshtastic.feature.map.layers.rememberMapLayerPicker

/**
 * The imported-layers manager, wired to the shared store and the platform's own file picker.
 *
 * One composable for every MapLibre host — the FOSS map and the desktop map both mount this in their layers sheet,
 * which is what makes "import a KML on desktop" the same feature rather than a port of one.
 */
@Composable
fun ImportedLayersSlot(modifier: Modifier = Modifier, viewModel: MapLayersViewModel = metroViewModel()) {
    val layers by viewModel.mapLayers.collectAsStateWithLifecycle()
    val opacity by viewModel.layerOpacity.collectAsStateWithLifecycle()
    val picker = rememberMapLayerPicker(onPick = viewModel::addMapLayer)

    // Bounded here so a long list of imported layers never pushes the parts below it off the sheet.
    Box(modifier = modifier.fillMaxWidth().heightIn(max = 420.dp)) {
        CustomMapLayersSheet(
            firstLineModifier = Modifier.crossRoom(44.dp),
            mapLayers = layers,
            onToggleVisibility = viewModel::toggleLayerVisibility,
            onRemoveLayer = viewModel::removeMapLayer,
            onAddLayerClicked = picker::pick,
            onRefreshLayer = viewModel::refreshMapLayer,
            onAddNetworkLayer = viewModel::addNetworkMapLayer,
            opacity = opacity,
            onOpacityChange = viewModel::setOpacity,
        )
    }
}
