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
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.zacsweers.metrox.viewmodel.metroViewModel
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.manage_map_layers
import org.meshtastic.core.ui.component.ModalBottomSheet
import org.meshtastic.core.ui.component.crossRoom
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.icon.Layers
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.feature.map.component.MapButton
import org.meshtastic.feature.map.component.RasterOverlayToggles
import org.meshtastic.feature.map.di.FeatureMapMaplibreCommonMainMtswAccessors
import org.meshtastic.feature.map.layers.MapLayersManager
import org.meshtastic.feature.map.layers.MapLayersViewModel
import org.meshtastic.feature.map.maplibre.style.MapOverlay
import org.meshtastic.feature.map.maplibre.style.MapOverlays
import org.meshtastic.feature.map.tiles.MapTileCatalogue

/**
 * The layers control: a button that opens a sheet, matching the Google flavor, which opens a modal sheet rather than a
 * dropdown for the same button.
 *
 * The sheet holds three things: the built-in raster overlays, offline downloads, and whatever layer management the host
 * contributes — on Android that is the imported GeoJSON/KML manager, which lives in the app because adding a layer
 * needs a file picker.
 *
 * Offline downloads are shown only where [offlineMapsSupported]. MapLibre's offline API compiles on every target, and
 * on desktop it will happily create a pack and report it — but the pack never downloads a tile, so the section would
 * offer a control that quietly does nothing. Better to not offer it.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun MapLayersButton(
    overlays: List<MapOverlay>,
    onOverlaysChange: (List<MapOverlay>) -> Unit,
    offlineTarget: OfflineMapTarget,
    offlineMapsSupported: Boolean,
    viewModel: MapLayersViewModel = metroViewModel(),
    extra: (@Composable () -> Unit)?,
) {
    // Saveable: the sheet hosts the file picker, whose result must find it again after the activity is recreated.
    var sheetVisible by rememberSaveable { mutableStateOf(false) }
    val opacity by viewModel.layerOpacity.collectAsStateWithLifecycle()

    val layersManager: MapLayersManager = remember {
        graphAccessor<FeatureMapMaplibreCommonMainMtswAccessors>().mapLayersManager
    }
    val mapLayers by layersManager.mapLayers.collectAsStateWithLifecycle()
    val layerCount = mapLayers.size

    // The count badge only exists while at least one layer does; otherwise this is the plain button.
    BadgedBox(
        badge = {
            if (layerCount > 0) {
                Badge { Text(layerCount.toString()) }
            }
        },
    ) {
        MapButton(
            icon = MeshtasticIcons.Layers,
            contentDescription = stringResource(Res.string.manage_map_layers),
            onClick = { sheetVisible = true },
        )
    }

    if (sheetVisible) {
        ModalBottomSheet(
            onDismissRequest = { sheetVisible = false },
            sheetState =
            rememberBottomSheetState(
                initialValue = SheetValue.Hidden,
                enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
            ),
        ) {
            MapLayersSheet(
                overlays = overlays,
                onOverlaysChange = onOverlaysChange,
                opacity = opacity,
                onOpacityChange = viewModel::setOpacity,
                offlineTarget = offlineTarget,
                offlineMapsSupported = offlineMapsSupported,
                onDismiss = { sheetVisible = false },
                extra = extra,
            )
        }
    }
}

@Composable
private fun MapLayersSheet(
    overlays: List<MapOverlay>,
    onOverlaysChange: (List<MapOverlay>) -> Unit,
    opacity: Map<String, Float>,
    onOpacityChange: (String, Float) -> Unit,
    offlineTarget: OfflineMapTarget,
    offlineMapsSupported: Boolean,
    onDismiss: () -> Unit,
    extra: (@Composable () -> Unit)?,
) {
    // The whole sheet scrolls, and the imported layers (with their add buttons) come first with their own bounded
    // height, so they are never pushed off the bottom of a full-screen sheet.
    val barScroll = rememberScrollState()
    Box {
        Column(modifier = Modifier.fillMaxWidth().verticalScrollWithBar(barScroll, sideMargin = 16.dp)) {
            // A column, not a box: the slot can bring several parts (imported layers, signal survey) and a box would
            // draw
            // them on top of each other.
            Column(modifier = Modifier.fillMaxWidth()) { extra?.invoke() }

            HorizontalDivider()

            // MT_SW: with nothing above it (the browser) this row is the one beside the cross.
            TripsEntry(if (extra == null) Modifier.crossRoom() else Modifier)

            HorizontalDivider()

            Text(
                text = stringResource(Res.string.manage_map_layers),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            )

            RasterOverlayToggles(
                available = MapTileCatalogue.overlays,
                enabledIds = overlays.mapTo(mutableSetOf()) { it.id },
                onToggle = { id -> MapOverlays.byId(id)?.let { onOverlaysChange(overlays.toggling(it)) } },
                opacity = opacity,
                onOpacityChange = onOpacityChange,
            )

            HorizontalDivider()

            PropagationSection(target = offlineTarget, opacity = opacity, onOpacityChange = onOpacityChange)

            HorizontalDivider()

            CoverageSection(opacity = opacity, onOpacityChange = onOpacityChange)

            if (offlineMapsSupported) {
                HorizontalDivider()

                OfflineMapsSection(
                    target = offlineTarget,
                    onShowRegion = { bounds ->
                        onDismiss()
                        offlineTarget.showRegion(bounds)
                    },
                )
            }

            HorizontalDivider()

            // Not offlineMapsSupported-gated — see OfflineTerrainSection's own doc comment for why terrain downloads
            // work on both Android and Desktop even though the base map's own offline packs don't.
            OfflineTerrainSection(
                target = offlineTarget,
                onShowRegion = { bounds ->
                    onDismiss()
                    offlineTarget.showRegion(bounds)
                },
            )
        }
    }
}

private fun List<MapOverlay>.toggling(overlay: MapOverlay): List<MapOverlay> =
    if (any { it.id == overlay.id }) filterNot { it.id == overlay.id } else this + overlay
