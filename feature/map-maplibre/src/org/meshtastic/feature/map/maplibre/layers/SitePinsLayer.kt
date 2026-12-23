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
@file:Suppress("MagicNumber")

package org.meshtastic.feature.map.maplibre.layers

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import org.maplibre.compose.expression.dsl.asString
import org.maplibre.compose.expression.dsl.branch
import org.maplibre.compose.expression.dsl.const
import org.maplibre.compose.expression.dsl.feature
import org.maplibre.compose.expression.dsl.image
import org.maplibre.compose.expression.dsl.match
import org.maplibre.compose.expression.value.SymbolAnchor
import org.maplibre.compose.interaction.ClickResult
import org.maplibre.compose.layer.SymbolLayer
import org.maplibre.spatialk.geojson.Feature
import org.maplibre.spatialk.geojson.FeatureCollection
import org.maplibre.spatialk.geojson.Point
import org.maplibre.spatialk.geojson.Position
import org.meshtastic.feature.map.maplibre.geojson.rememberFeatureSource
import org.meshtastic.feature.map.planner.SitePins

private const val NUMBER = "number"
private val PIN_SIZE = DpSize(34.dp, 46.dp)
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
    if (sites.isEmpty()) return
    val measurer = rememberTextMeasurer()
    val pins = remember(sites.size, measurer) { List(sites.size) { PinPainter("${it + 1}", measurer) } }
    SymbolLayer(id = "site-pins", source = source) {
        iconImage =
            match(
                input = feature[NUMBER].asString(const("")),
                branches = pins.mapIndexed { index, pin -> branch("${index + 1}", image(pin, size = PIN_SIZE)) },
                fallback = image(pins.first(), size = PIN_SIZE),
            )
        // The tip of the pin is the place.
        iconAnchor = const(SymbolAnchor.Bottom)
        iconAllowOverlap = const(true)
        interactions {
            onClick {
                SitePins.listOpen.value = true
                ClickResult.Consume
            }
        }
    }
}

/** A map pin with the number of the place in its head. */
private class PinPainter(private val number: String, private val measurer: TextMeasurer) : Painter() {
    override val intrinsicSize: Size = Size.Unspecified

    override fun DrawScope.onDraw() {
        val radius = size.width * 0.42f
        val head = Offset(size.width / 2, radius + size.width * 0.06f)
        val tip = Offset(size.width / 2, size.height)
        val drop =
            Path().apply {
                moveTo(tip.x, tip.y)
                cubicTo(
                    head.x - radius * 0.2f,
                    tip.y - radius,
                    head.x - radius,
                    head.y + radius * 0.8f,
                    head.x - radius,
                    head.y,
                )
                arcTo(Rect(head, radius), startAngleDegrees = 180f, sweepAngleDegrees = 180f, forceMoveTo = false)
                cubicTo(head.x + radius, head.y + radius * 0.8f, head.x + radius * 0.2f, tip.y - radius, tip.x, tip.y)
                close()
            }
        drawPath(drop, PIN_COLOR)
        drawPath(drop, Color.White, style = Stroke(size.width * 0.07f))
        drawCircle(Color.White, radius = radius * 0.62f, center = head)
        val text = measurer.measure(number, TextStyle(PIN_COLOR, (radius * 0.85f).toSp(), FontWeight.Bold))
        drawText(text, topLeft = head - Offset(text.size.width / 2f, text.size.height / 2f))
    }
}
