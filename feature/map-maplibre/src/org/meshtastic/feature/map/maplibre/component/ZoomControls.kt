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

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import co.touchlab.kermit.Logger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.maplibre.compose.camera.CameraAnimation
import org.maplibre.compose.camera.CameraUpdate
import org.maplibre.compose.map.MapState
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.mirror_key_down
import org.meshtastic.core.resources.mirror_key_left
import org.meshtastic.core.resources.mirror_key_right
import org.meshtastic.core.resources.mirror_key_up
import org.meshtastic.core.ui.component.LocalFloatingBarInset
import org.meshtastic.core.ui.icon.KeyboardArrowDown
import org.meshtastic.core.ui.icon.KeyboardArrowLeft
import org.meshtastic.core.ui.icon.KeyboardArrowRight
import org.meshtastic.core.ui.icon.KeyboardArrowUp
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.util.LocalTvMode
import org.meshtastic.feature.map.component.MapButton
import org.meshtastic.feature.map.component.MapZoomControls
import org.meshtastic.feature.map.maplibre.ZOOM_STEP
import org.meshtastic.feature.map.maplibre.style.Basemap
import org.meshtastic.feature.map.maplibre.style.zoomRange
import org.meshtastic.feature.map.maplibre.zoomBy

/** Inset from the trailing edge, matching the toolbar's own inset from the top. */
private const val ZOOM_INSET = 8

/**
 * Lift above the credit strip (up to three lines) and the attribution button, which share this corner; the propagation
 * legend is lifted by the same amount. More than the cards need on the other side, where only the 23dp wordmark sits.
 *
 * The button is there either way — the small maps only collapse its credit, see [CollapsedAttributionOrnaments] — so
 * this clears it whether it is expanded or not.
 */
internal const val ZOOM_BOTTOM_INSET = 88

/** The pitch the 2D/3D button tilts the map to (the original iPhone app uses the same). */
private const val TILT_3D_DEGREES = 55.0

/** Above this pitch the map counts as tilted, so the button offers the way back to flat. */
private const val TILTED_ABOVE_DEGREES = 1.0

/**
 * MT_SW: a map button may still be on screen after the map under it was closed (a black map on an emulator), and moving
 * a closed map throws, which closed the app.
 */
internal fun CoroutineScope.onOpenMap(mapState: MapState, action: suspend MapState.() -> Unit) {
    launch {
        if (mapState.isClosed) {
            Logger.w { "Mapa: przycisk pominięty, mapa jest już zamknięta" }
        } else {
            mapState.action()
        }
    }
}

/**
 * Zoom controls in the lower trailing corner of a map, where Google Maps draws its own.
 *
 * Every MapLibre surface calls this, so the control sits in the same place on all of them. Written as a [BoxScope]
 * extension because the placement is the point: a caller that had to align it itself would eventually align it
 * somewhere else.
 *
 * [centered] is for a map too short for the lifted corner (see [MapZoom] callers). Lifted clear of the wordmark and
 * attribution button along the bottom edge, which every map shows. See [meshMapOrnaments] for why the main map carries
 * the credit outright and the small maps behind the button.
 */
@Composable
internal fun BoxScope.MapZoom(
    mapState: MapState,
    basemap: Basemap,
    centered: Boolean = false,
    tiltSwitch: Boolean = false,
) {
    val scope = rememberCoroutineScope()
    val zoomRange = basemap.zoomRange()
    // derivedStateOf: the buttons change only when the map goes between flat and tilted, not on every frame.
    val tilted by remember(mapState) { derivedStateOf { mapState.cameraPosition.pitch > TILTED_ABOVE_DEGREES } }

    // A remote cannot drag the map: arrows next to the zoom buttons move it.
    if (LocalTvMode.current && !centered) MapPanButtons(mapState)

    MapZoomControls(
        compact = centered,
        onZoomIn = { scope.onOpenMap(mapState) { zoomBy(ZOOM_STEP, zoomRange) } },
        onZoomOut = { scope.onOpenMap(mapState) { zoomBy(-ZOOM_STEP, zoomRange) } },
        onToggleTilt =
        if (tiltSwitch) {
            {
                val target = if (tilted) 0.0 else TILT_3D_DEGREES
                Logger.i { "Mapa: przycisk widoku 3D, pochylenie ${mapState.cameraPosition.pitch} -> $target" }
                scope.onOpenMap(mapState) {
                    animateCamera(CameraUpdate(pitch = target), CameraAnimation.Ease.Standard)
                }
            }
        } else {
            null
        },
        tilted = tilted,
        modifier =
        if (centered) {
            // A map too short for the lifted corner (the thumbnail in the node details): a smaller pair in the
            // middle of the
            // trailing edge: small enough to clear the scale (top corner) and the credit button (bottom corner).
            Modifier.align(mapCorner(Alignment.CenterEnd)).mapPadding(end = ZOOM_INSET.dp)
        } else {
            Modifier.align(mapCorner(Alignment.BottomEnd))
                .mapPadding(end = ZOOM_INSET.dp, bottom = ZOOM_BOTTOM_INSET.dp + LocalFloatingBarInset.current)
        },
    )
}

/** How far one press of an arrow moves the map, as a part of what is shown. */
private const val PAN_PART = 0.3f

/** Inset of the arrows from the trailing edge: left of the zoom buttons. */
private const val PAN_END_INSET = 72

@Composable
private fun BoxScope.MapPanButtons(mapState: MapState) {
    val scope = rememberCoroutineScope()

    fun move(right: Float, down: Float) {
        val viewport = mapState.viewport ?: return
        val shown = viewport.size
        val spot =
            DpOffset(
                shown.width * (HALF + right * PAN_PART),
                shown.height * (HALF + down * PAN_PART),
            )
        val target = viewport.positionFromScreenLocation(spot) ?: return
        scope.onOpenMap(mapState) { animateCamera(CameraUpdate(center = target), CameraAnimation.Ease.Standard) }
    }

    Row(
        modifier =
        Modifier.align(mapCorner(Alignment.BottomEnd))
            .mapPadding(end = PAN_END_INSET.dp, bottom = ZOOM_BOTTOM_INSET.dp + LocalFloatingBarInset.current),
        // Left and right pan the map the same way in every language, so their order and arrows do not mirror.
        horizontalArrangement = Arrangement.Absolute.spacedBy(4.dp),
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            MapButton(MeshtasticIcons.KeyboardArrowLeft, stringResource(Res.string.mirror_key_left), { move(-1f, 0f) })
            MapButton(MeshtasticIcons.KeyboardArrowUp, stringResource(Res.string.mirror_key_up), { move(0f, -1f) })
            MapButton(MeshtasticIcons.KeyboardArrowDown, stringResource(Res.string.mirror_key_down), { move(0f, 1f) })
            MapButton(MeshtasticIcons.KeyboardArrowRight, stringResource(Res.string.mirror_key_right), { move(1f, 0f) })
        }
    }
}

private const val HALF = 0.5f
