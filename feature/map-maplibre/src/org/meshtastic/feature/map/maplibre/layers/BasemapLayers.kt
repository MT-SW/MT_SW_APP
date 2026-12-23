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
package org.meshtastic.feature.map.maplibre.layers

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import org.maplibre.compose.expression.dsl.const
import org.maplibre.compose.layer.HillshadeLayer
import org.maplibre.compose.layer.RasterLayer
import org.maplibre.compose.source.RasterDemEncoding
import org.maplibre.compose.source.TileSetOptions
import org.maplibre.compose.source.rememberRasterDemTileSource
import org.maplibre.compose.source.rememberRasterTileSource
import org.meshtastic.core.ui.theme.LocalMonochrome
import org.meshtastic.feature.map.layers.opacityOf
import org.meshtastic.feature.map.maplibre.component.rememberHasPictureMaps
import org.meshtastic.feature.map.maplibre.style.Basemap
import org.meshtastic.feature.map.maplibre.style.Basemaps
import org.meshtastic.feature.map.maplibre.style.MapOverlay
import org.meshtastic.feature.map.tiles.DemEncoding
import org.meshtastic.feature.map.tiles.MapTileCatalogue
import org.meshtastic.feature.map.tiles.RasterTileSpec

internal fun RasterTileSpec.toTileSetOptions(): TileSetOptions {
    val spec = this
    return TileSetOptions {
        minZoom = spec.minZoom
        maxZoom = spec.maxZoom
        attributionHtml = spec.attributionHtml
    }
}

/**
 * Renders a raster basemap.
 *
 * Vector basemaps are handed to MapLibre as a style URL and need nothing here; raster ones are drawn as an ordinary
 * layer over the empty style, which keeps both kinds interchangeable from the caller's point of view.
 */
@Composable
internal fun RasterBasemapLayer(basemap: Basemap.Raster) {
    // Null for a moment while the downloaded maps are read: the source must not be made twice.
    val tileSize = tileSizeFor(basemap) ?: return
    val source =
        rememberRasterTileSource(
            tiles = basemap.spec.tiles,
            from = basemap.spec.toTileSetOptions(),
            // TileSetOptions itself has no tileSize field — MapLibre defaults raster sources to 512px tiles
            // unless told otherwise here, so a 256px source (OSM and most XYZ tile servers) rendered stretched
            // and blurry without this.
            tileSize = tileSize,
        )
    val dimmed = basemap.id == Basemaps.OpenStreetMapDark.id
    // In the black-and-white themes the map tiles lose their colour too (-1 = fully desaturated).
    val monochrome = LocalMonochrome.current
    RasterLayer(id = "basemap-${basemap.id}", source = source) {
        saturation = const(if (monochrome) -1f else 0f)
        // The darker map: light and dark swap places and the colours are turned back to their own side.
        brightnessMin = const(if (dimmed) DIM_DARKEST else 0f)
        brightnessMax = const(if (dimmed) DIM_LIGHTEST else 1f)
        hueRotate = const(if (dimmed) HALF_TURN else 0f)
    }
}

/**
 * OpenStreetMap has 256 px pictures only; on a dense screen each was blown up about three times, names and all. There
 * the map takes pictures from between the levels (on average about half a level deeper): sharper, names somewhat
 * smaller but still readable, about twice as many pictures. Maps downloaded for use without network hold the usual
 * levels, so whoever has them keeps the usual size.
 */
@Composable
private fun tileSizeFor(basemap: Basemap.Raster): Int? {
    val dense = LocalDensity.current.density >= DENSE_SCREEN
    if (basemap.spec != MapTileCatalogue.OpenStreetMap.spec || !dense) return basemap.spec.tileSize
    return when (rememberHasPictureMaps()) {
        null -> null
        true -> basemap.spec.tileSize
        false -> SHARP_TILE_SIZE
    }
}

private const val DENSE_SCREEN = 2f
private const val SHARP_TILE_SIZE = 181

// With these the lowest brightness is higher than the highest one, which turns the picture's brightness over.
private const val DIM_DARKEST = 1f
private const val DIM_LIGHTEST = 0.08f
private const val HALF_TURN = 180f

/**
 * Renders the toggled overlays, in registry order, above the basemap and below the mesh data.
 *
 * @param layerOpacities per-overlay opacity, keyed by [MapOverlay.id]. See
 *   [org.meshtastic.core.repository.MapPrefs.layerOpacity].
 */
@Composable
internal fun MapOverlayLayers(overlays: List<MapOverlay>, layerOpacities: Map<String, Float>) {
    overlays.forEach { overlay ->
        val layerOpacity = layerOpacities.opacityOf(overlay.id)
        when (overlay) {
            is MapOverlay.Hillshade -> HillshadeOverlayLayer(overlay, layerOpacity)

            is MapOverlay.Raster -> {
                val source =
                    rememberRasterTileSource(
                        tiles = overlay.spec.tiles,
                        from = overlay.spec.toTileSetOptions(),
                        tileSize = overlay.spec.tileSize,
                    )
                val monochrome = LocalMonochrome.current
                RasterLayer(id = "overlay-${overlay.id}", source = source) {
                    opacity = const(layerOpacity)
                    saturation = const(if (monochrome) -1f else 0f)
                }
            }
        }
    }
}

/**
 * Terrain shading, faded through its own colours.
 *
 * The style spec gives hillshade no opacity property — those colours *are* what gets composited, so scaling their alpha
 * is the fade. The three values restated here are the spec's own defaults; naming them is the only way to reach their
 * alpha.
 */
@Composable
private fun HillshadeOverlayLayer(overlay: MapOverlay.Hillshade, opacity: Float) {
    val source =
        rememberRasterDemTileSource(
            tiles = overlay.spec.tiles,
            from = overlay.spec.toTileSetOptions(),
            tileSize = overlay.spec.tileSize,
            // Not the default. MapLibre assumes Mapbox Terrain-RGB; every keyless public DEM is
            // Terrarium, and the mismatch is silent — shading looks plausible but is wrong.
            encoding =
            when (overlay.encoding) {
                DemEncoding.TERRARIUM -> RasterDemEncoding.Terrarium
                DemEncoding.MAPBOX -> RasterDemEncoding.Mapbox
            },
        )
    HillshadeLayer(id = "overlay-${overlay.id}", source = source) {
        shadowColor = const(Color.Black.copy(alpha = opacity))
        highlightColor = const(Color.White.copy(alpha = opacity))
        accentColor = const(Color.Black.copy(alpha = opacity))
    }
}
