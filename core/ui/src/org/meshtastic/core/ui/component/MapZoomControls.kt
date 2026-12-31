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
package org.meshtastic.core.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingToolbarDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.VerticalFloatingToolbar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.ElementLook
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.device_labels_hide
import org.meshtastic.core.resources.device_labels_show
import org.meshtastic.core.resources.map_view_3d
import org.meshtastic.core.resources.map_view_flat
import org.meshtastic.core.resources.zoom_in
import org.meshtastic.core.resources.zoom_out
import org.meshtastic.core.ui.icon.Add
import org.meshtastic.core.ui.icon.List
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Remove
import org.meshtastic.core.ui.icon.View3d
import org.meshtastic.core.ui.theme.monochromeLayer
import org.meshtastic.core.ui.theme.rememberUiOptions

/**
 * Zoom in and out, stacked, for the corner of a map.
 *
 * Where Google Maps puts its own: `MapUiSettings(zoomControlsEnabled = true)` draws a vertical pair against the lower
 * trailing edge, clear of the top of the map, and every Google-flavor map surface in this app turns it on. MapLibre
 * publishes no zoom ornament at all, so its maps draw this instead — placed the same way, so the two flavors feel alike
 * and the reachable half of a phone screen is where the frequent control lives.
 *
 * Separate from the map's controls overlay on purpose. That toolbar holds the occasional controls — filter, basemap,
 * layers — and belongs at the top; zoom belongs where the thumb is.
 */
@Composable
fun MapZoomControls(
    onZoomIn: () -> Unit,
    onZoomOut: () -> Unit,
    modifier: Modifier = Modifier,
    compact: Boolean = false,
    onToggleTilt: (() -> Unit)? = null,
    tilted: Boolean = false,
    /** MT_SW: false where the pair must cast no shadow or glow at all (the device picture on the whole screen). */
    shadow: Boolean = true,
    /** MT_SW: the button of the descriptions, above the pair (the device picture on the whole screen). */
    onToggleLabels: (() -> Unit)? = null,
    labelsShown: Boolean = false,
) {
    val style = rememberUiOptions().element(UiOptions.GROUP_MAP)
    // The small thumbnail map is short: a smaller pair leaves its credit strip free.
    val buttonDp = if (compact) COMPACT_ZOOM_BUTTON_DP else ZOOM_BUTTON_DP
    val buttons: @Composable () -> Unit = {
        // MT_SW: the 2D/3D switch above the zoom pair; only the maps that can be tilted pass it.
        if (onToggleTilt != null) {
            MapButton(
                icon = MeshtasticIcons.View3d,
                contentDescription = stringResource(if (tilted) Res.string.map_view_flat else Res.string.map_view_3d),
                onClick = onToggleTilt,
                modifier = if (style.look == ElementLook.FLAT) Modifier else Modifier.size(buttonDp.dp),
            )
        }
        if (onToggleLabels != null) {
            MapButton(
                icon = MeshtasticIcons.List,
                contentDescription =
                stringResource(if (labelsShown) Res.string.device_labels_hide else Res.string.device_labels_show),
                onClick = onToggleLabels,
                modifier = if (style.look == ElementLook.FLAT) Modifier else Modifier.size(buttonDp.dp),
            )
        }
        MapButton(
            icon = MeshtasticIcons.Add,
            contentDescription = stringResource(Res.string.zoom_in),
            onClick = onZoomIn,
            modifier = if (style.look == ElementLook.FLAT) Modifier else Modifier.size(buttonDp.dp),
        )
        MapButton(
            icon = MeshtasticIcons.Remove,
            contentDescription = stringResource(Res.string.zoom_out),
            onClick = onZoomOut,
            modifier = if (style.look == ElementLook.FLAT) Modifier else Modifier.size(buttonDp.dp),
        )
    }
    // The toolbar of the plain look and the depth look both bring a shadow of their own.
    if (style.look == ElementLook.FLAT && shadow) {
        VerticalFloatingToolbar(
            expanded = true,
            // Grey in the black-and-white themes, like the other buttons over the map.
            modifier = modifier.monochromeLayer(),
            colors = FloatingToolbarDefaults.standardFloatingToolbarColors(),
        ) {
            buttons()
        }
    } else {
        // Same see-through look as the toolbar at the top (the map must show through, so no solid plate).
        StyledSurface(
            style = if (!shadow && style.look == ElementLook.DEPTH) style.copy(look = ElementLook.FLAT) else style,
            shape = CircleShape,
            modifier = if (style.look == ElementLook.FLAT) modifier.monochromeLayer() else modifier,
            baseColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            floating = true,
            castShadow = shadow,
            fallbackMinAlpha = MAP_GLASS_MIN_ALPHA,
        ) {
            Column(
                modifier = Modifier.padding(ZOOM_PADDING_DP.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                CompositionLocalProvider(LocalMapButtonInToolbar provides true) { buttons() }
            }
        }
    }
}

/** Size of one zoom button and the room around the pair (bigger than a toolbar icon: it is pressed often, by thumb). */
private const val ZOOM_BUTTON_DP = 52
private const val ZOOM_PADDING_DP = 4

/** Size of one button in the pair on a small thumbnail map. */
private const val COMPACT_ZOOM_BUTTON_DP = 32
