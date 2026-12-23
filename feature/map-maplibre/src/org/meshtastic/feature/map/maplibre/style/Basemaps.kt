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
package org.meshtastic.feature.map.maplibre.style

import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import kotlinx.serialization.json.putJsonObject
import org.maplibre.compose.style.BaseStyle
import org.meshtastic.feature.map.tiles.MapTileCatalogue
import org.meshtastic.feature.map.tiles.RasterTileSpec

/**
 * A selectable basemap. Vector entries hand MapLibre a style URL; raster entries are rendered as a background plus a
 * single raster layer over an empty style, so both kinds compose identically.
 */
sealed interface Basemap {
    val id: String

    /** Menu label. Every one is a proper noun, so these are deliberately not translated. */
    val label: String

    /** Vector style served as a MapLibre style document. */
    data class Vector(override val id: String, override val label: String, val styleUri: String) : Basemap

    /** Classic XYZ raster tiles — everything the OSMdroid map used to serve. */
    data class Raster(override val id: String, override val label: String, val spec: RasterTileSpec) : Basemap
}

/**
 * Basemaps offered by the MapLibre map, in menu order.
 *
 * The three vector styles come from OpenFreeMap, which requires no API key, no registration and imposes no request
 * limits. Only `liberty` is actively maintained upstream; `positron` and `dark` descend from the abandoned OpenMapTiles
 * style set, so if either rots the fix is to vendor its style JSON rather than chase the URL.
 *
 * The raster entries are a 1:1 carry-over of the OSMdroid tile sources so nothing a user had selected disappears in the
 * swap.
 */
object Basemaps {
    val Liberty =
        Basemap.Vector(id = "liberty", label = "Liberty", styleUri = "https://tiles.openfreemap.org/styles/liberty")

    val Positron =
        Basemap.Vector(id = "positron", label = "Positron", styleUri = "https://tiles.openfreemap.org/styles/positron")

    val Dark = Basemap.Vector(id = "dark", label = "Dark", styleUri = "https://tiles.openfreemap.org/styles/dark")

    /**
     * Our default map drawn dark: the same tiles, their brightness turned over while drawing. It is a choice of its own
     * in the list, so nothing changes until the person picks it.
     */
    val OpenStreetMapDark =
        Basemap.Raster(id = "osm-dark", label = "OpenStreetMap Dark", spec = MapTileCatalogue.OpenStreetMap.spec)

    /**
     * The default map in a dark theme: drawn on the device, so its names stay sharp, dark blue-grey with roads and
     * names that can be read (the plain "Dark" style is nearly black). OpenStreetMap data and fonts as the others.
     */
    val Fiord =
        Basemap.Vector(id = "fiord", label = "Fiord", styleUri = "https://tiles.openfreemap.org/styles/fiord")

    /** The shared catalogue's rasters, as basemaps this renderer can draw. */
    private val catalogueRasters: List<Basemap.Raster> =
        MapTileCatalogue.basemaps.map { Basemap.Raster(id = it.id, label = it.label, spec = it.spec) }

    /**
     * Menu order: vector styles first, then the raster carry-overs, with the default (OSM) moved to the front — a
     * never-set style preference resolves to index 0, so that slot has to be the one we want shown by default.
     */
    val all: List<Basemap> =
        (listOf(Liberty, Positron, Dark) + catalogueRasters).sortedByDescending {
            it.id == MapTileCatalogue.OpenStreetMap.id
        } +
            // Last on purpose: the chosen map is remembered by its place in this list, so the places never move. The menu
            // shows its own order, see [inMenuOrder].
            OpenStreetMapDark +
            Fiord

    /** The order in the menu: the two dark maps stand right under our default one. */
    val inMenuOrder: List<Basemap> =
        listOf(all.first(), Fiord, OpenStreetMapDark) +
            all.drop(1).filterNot { it.id == Fiord.id || it.id == OpenStreetMapDark.id }

    val default: Basemap = all.first { it.id == MapTileCatalogue.OpenStreetMap.id }

    fun byId(id: String?): Basemap = all.firstOrNull { it.id == id } ?: default
}

/** Vector basemaps arrive as a style document; raster ones draw over a bare one that still declares its fonts. */
internal fun Basemap.toBaseStyle(): BaseStyle = when (this) {
    is Basemap.Vector -> BaseStyle.Uri(styleUri)
    is Basemap.Raster -> RasterBaseStyle
}

/**
 * Where a style gets its font glyphs. The vector styles above declare this same endpoint themselves; it is keyless and
 * unmetered, which is why the basemaps use OpenFreeMap in the first place.
 */
private const val GLYPHS_URL = "https://tiles.openfreemap.org/fonts/{fontstack}/{range}.pbf"

/**
 * The style a raster basemap draws its tiles over.
 *
 * Deliberately not `BaseStyle.Empty`, which is what this used to be. That document declares no `glyphs`, so a style
 * built on it can load no font at all, and a symbol layer carrying text has nothing to render with. The three vector
 * styles bring their own glyph endpoint, which is why the same layers drew there and nowhere else.
 *
 * The cost was not limited to the text. Confirmed by running the desktop app against the same camera on both: with
 * `BaseStyle.Empty` a raster basemap drew its tiles and **no mesh data at all** — not the node chips, and not even the
 * cluster bubbles, which are plain circles with no text in them. The first text layer to fail is `waypoint-label`,
 * composed ahead of the node layers, and everything added after it is lost with it.
 *
 * No sources or layers of its own — the basemap itself is added at runtime as a raster layer over the top of this.
 */
private val RasterBaseStyle: BaseStyle = BaseStyle.Json {
    put("version", STYLE_SPEC_VERSION)
    put("name", "Meshtastic raster basemap")
    put("glyphs", GLYPHS_URL)
    putJsonObject("sources") {}
    putJsonArray("layers") {}
}

/** The MapLibre/Mapbox style specification version every style document here declares. */
private const val STYLE_SPEC_VERSION = 8

/**
 * The zoom levels this basemap actually has data for.
 *
 * The OSMdroid map took these from the tile source itself, so the map would not let you zoom past what the server could
 * serve. Several of these sources stop well short of the map's default ceiling — USGS and Esri at 16, OSM at 19 — and
 * zooming beyond that gets blank or stretched tiles.
 *
 * Vector styles carry their own zoom handling and overzoom cleanly, so they keep the map's default range.
 */
internal fun Basemap.zoomRange(): ClosedFloatingPointRange<Float> = when (this) {
    is Basemap.Vector -> DEFAULT_MIN_ZOOM..DEFAULT_MAX_ZOOM
    is Basemap.Raster -> spec.minZoom.toFloat()..spec.maxZoom.toFloat()
}

/** MaplibreMap's own default zoom range. */
internal const val DEFAULT_MIN_ZOOM = 0f
internal const val DEFAULT_MAX_ZOOM = 20f

/**
 * A complete style document for a raster basemap, for MapLibre's offline manager.
 *
 * An offline pack is defined against a style and downloads the tiles of the sources that style declares. The live map
 * draws a raster basemap over [RasterBaseStyle] and adds the tile source at runtime, so it has no style of its own to
 * pack; this declares the same source (the very same tile URL template, which is what the offline cache is keyed by)
 * and one raster layer over it. Tiles fetched for the pack are then served to the live map from the offline database.
 */
internal fun Basemap.Raster.offlineStyleJson(): String = buildJsonObject {
    put("version", STYLE_SPEC_VERSION)
    put("name", "Offline $label")
    putJsonObject("sources") {
        putJsonObject("basemap") {
            put("type", "raster")
            putJsonArray("tiles") { spec.tiles.forEach { add(JsonPrimitive(it)) } }
            put("tileSize", spec.tileSize)
            put("minzoom", spec.minZoom)
            put("maxzoom", spec.maxZoom)
        }
    }
    putJsonArray("layers") {
        add(
            buildJsonObject {
                put("id", "basemap")
                put("type", "raster")
                put("source", "basemap")
            },
        )
    }
}
    .toString()
