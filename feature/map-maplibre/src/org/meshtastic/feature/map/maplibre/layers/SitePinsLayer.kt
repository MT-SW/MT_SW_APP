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
package org.meshtastic.feature.map.maplibre.layers

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import org.maplibre.compose.expressions.dsl.asString
import org.maplibre.compose.expressions.dsl.const
import org.maplibre.compose.expressions.dsl.feature
import org.maplibre.compose.interaction.ClickResult
import org.maplibre.compose.layers.CircleLayer
import org.maplibre.compose.layers.SymbolLayer
import org.maplibre.spatialk.geojson.Feature
import org.maplibre.spatialk.geojson.FeatureCollection
import org.maplibre.spatialk.geojson.Point
import org.maplibre.spatialk.geojson.Position
import org.meshtastic.feature.map.maplibre.geojson.rememberFeatureSource
import org.meshtastic.feature.map.planner.SitePins

private const val NUMBER = "number"
private const val PIN_RADIUS_DP = 14
private const val PIN_RIM_DP = 3
private val PIN_COLOR = Color(0xFFD32F2F)

/** The numbered pins of the suggested places; a tap on one opens their list. */
@Composable
internal fun SitePinsLayer(ofNode: Int? = null) {
    val all by SitePins.shown.collectAsState()
    val owner by SitePins.owner.collectAsState()
    val sites = if (owner == ofNode) all else emptyList()
    val source =
        rememberFeatureSource(sites) {
            FeatureCollection(
                sites.mapIndexed { index, site ->
                    Feature(
                        geometry = Point(Position(longitude = site.point.lon, latitude = site.point.lat)),
                        properties = buildJsonObject { put(NUMBER, "${index + 1}") },
                    )
                },
            )
        }
    CircleLayer(
        id = "site-pins",
        source = source,
        color = const(PIN_COLOR),
        radius = const(PIN_RADIUS_DP.dp),
        strokeColor = const(Color.White),
        strokeWidth = const(PIN_RIM_DP.dp),
        onClick = {
            SitePins.listOpen.value = true
            ClickResult.Consume
        },
    )
    SymbolLayer(
        id = "site-pins-number",
        source = source,
        textField = feature[NUMBER].asString(),
        textColor = const(Color.White),
        textFont = const(listOf("Noto Sans Regular")),
        textAllowOverlap = const(true),
        textIgnorePlacement = const(true),
    )
}
