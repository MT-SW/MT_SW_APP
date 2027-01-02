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
@file:Suppress("TooManyFunctions")

package org.meshtastic.feature.map.maplibre

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.zacsweers.metrox.viewmodel.metroViewModel
import kotlinx.coroutines.launch
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import org.jetbrains.compose.resources.stringResource
import org.maplibre.compose.camera.CameraAnimation
import org.maplibre.compose.camera.CameraUpdate
import org.maplibre.compose.expression.dsl.asNumber
import org.maplibre.compose.expression.dsl.const
import org.maplibre.compose.expression.dsl.feature
import org.maplibre.compose.expression.dsl.interpolate
import org.maplibre.compose.expression.dsl.linear
import org.maplibre.compose.expression.value.LineCap
import org.maplibre.compose.expression.value.LineJoin
import org.maplibre.compose.interaction.ClickResult
import org.maplibre.compose.layer.CircleLayer
import org.maplibre.compose.layer.LineLayer
import org.maplibre.compose.source.GeoJsonOptions
import org.maplibre.spatialk.geojson.Feature
import org.maplibre.spatialk.geojson.FeatureCollection
import org.maplibre.spatialk.geojson.LineString
import org.maplibre.spatialk.geojson.Point
import org.meshtastic.core.common.util.nowSeconds
import org.meshtastic.core.model.Node
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.planner_site_hint
import org.meshtastic.core.resources.planner_site_radius
import org.meshtastic.core.resources.planner_sites_count
import org.meshtastic.core.ui.component.FadeMotion
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.theme.monoSafe
import org.meshtastic.core.ui.util.BestSiteRequest
import org.meshtastic.core.ui.util.LocalModemPreset
import org.meshtastic.core.ui.util.LocalTrackOverlay
import org.meshtastic.core.ui.util.SNR_UNKNOWN_RGB
import org.meshtastic.core.ui.util.snrLegend
import org.meshtastic.core.ui.util.snrRgb
import org.meshtastic.feature.map.LastHeardFilter
import org.meshtastic.feature.map.SharedMapViewModel
import org.meshtastic.feature.map.component.NodeTrackFilterMenu
import org.meshtastic.feature.map.includes
import org.meshtastic.feature.map.maplibre.component.TrackLegend
import org.meshtastic.feature.map.maplibre.component.TrackPointCard
import org.meshtastic.feature.map.maplibre.component.customRasterBasemaps
import org.meshtastic.feature.map.maplibre.component.mapCorner
import org.meshtastic.feature.map.maplibre.component.mapPadding
import org.meshtastic.feature.map.maplibre.component.rememberBasemapSelection
import org.meshtastic.feature.map.maplibre.geojson.NodeFeatureKeys
import org.meshtastic.feature.map.maplibre.geojson.featureValue
import org.meshtastic.feature.map.maplibre.geojson.lenientInt
import org.meshtastic.feature.map.maplibre.geojson.rememberFeatureSource
import org.meshtastic.feature.map.maplibre.geojson.toNodeChip
import org.meshtastic.feature.map.maplibre.layers.CustomLayers
import org.meshtastic.feature.map.maplibre.layers.NodeChipLayer
import org.meshtastic.feature.map.maplibre.layers.SitePinsLayer
import org.meshtastic.feature.map.maplibre.layers.TripStopsOnTrack
import org.meshtastic.feature.map.maplibre.layers.rememberImportedLayerSet
import org.meshtastic.feature.map.maplibre.style.Basemap
import org.meshtastic.feature.map.maplibre.style.MapColors
import org.meshtastic.feature.map.planner.ui.SitePinsButton
import org.meshtastic.feature.map.planner.ui.SitePinsOverlay
import org.meshtastic.feature.map.trackFadeAlpha
import org.meshtastic.feature.map.trackRecency
import org.meshtastic.proto.Config.LoRaConfig.ModemPreset
import org.meshtastic.sdk.PositionUtils
import org.maplibre.spatialk.geojson.Position as GeoPosition
import org.meshtastic.proto.Position as ProtoPosition

private const val TRACK_POINT_KEY = "positionTime"

/** A point's opacity along the track's time fade, from the shared [trackFadeAlpha]. */
private const val TRACK_ALPHA_KEY = "alpha"

/** A point's received SNR in dB, for the coverage colouring. [NO_SNR] stands in where nothing was measured. */
private const val TRACK_SNR_KEY = "snr"
private const val NO_SNR = -99f

/** Below any real SNR, so the grey stops of an unmeasured point never blend into the weakest colour. */
private const val UNMEASURED_EDGE = -30.0

/** A timestamped point on a node's position track. */
private typealias TrackPoint = Pair<GeoPosition, Int>

/**
 * Historic position track for one node, with tap-to-select synchronised to the caller's list.
 *
 * Carries its own controls. The Google flavor reaches this screen through the main map's own composable, so the track
 * map inherits the full toolbar — including the age filter, which is a separate preference from the main map's. Here
 * the track map is its own composable, so the toolbar has to be asked for explicitly.
 *
 * @param customBasemaps The host's own tile sources, for the basemap menu. Supplied by the host because reaching them
 *   means reaching the FOSS flavor's tile-provider repository, which the desktop host has no equivalent of.
 */
@Composable
@Suppress("LongMethod")
fun MapLibreNodeTrackMap(
    destNum: Int,
    positions: List<ProtoPosition>,
    modifier: Modifier = Modifier,
    selectedPositionTime: Int? = null,
    onPositionSelect: ((Int) -> Unit)? = null,
    showAttribution: Boolean = true,
    customBasemaps: @Composable () -> List<Basemap.Raster> = { customRasterBasemaps() },
    viewModel: SharedMapViewModel = metroViewModel(),
) {
    // Oldest first, as the Google flavor sorts its own track. Everything downstream reads order as age: the gradient
    // runs from the start of the line, the fade runs from index 0, and the chip goes on the last point. The view model
    // hands these over newest-first for its list, so an unsorted track drew the whole thing backwards.
    val allPoints = remember(positions) { positions.mapNotNull { it.toTrackPoint() }.sortedBy { it.second } }

    // The basemap is a shared preference, so a track opens on whatever the main map is set to. The OSMdroid track map
    // resolved the same preference; hardcoding the default meant picking Dark on the main map and getting Liberty here.
    // Null for the one frame before the preference has loaded from disk; see rememberBasemapSelection.
    val basemaps = rememberBasemapSelection(customBasemaps()) ?: return

    val filterState by viewModel.mapFilterStateFlow.collectAsStateWithLifecycle()
    val nodes by viewModel.nodes.collectAsStateWithLifecycle()
    val displayUnits by viewModel.displayUnits.collectAsStateWithLifecycle()

    val node = remember(nodes, destNum) { nodes.firstOrNull { it.num == destNum } }
    val trackFilter = filterState.lastHeardTrackFilter
    val points = remember(allPoints, trackFilter) { allPoints.olderThanCutoffRemoved(trackFilter) }

    // What the position-log screen asked to add: the SNR colouring and the second track to compare against.
    val overlay = LocalTrackOverlay.current
    val snrByTime = overlay.snrByTime.takeIf { overlay.colorBySnr && it.isNotEmpty() }
    val compare = overlay.compare
    val compareAll =
        remember(compare) { compare?.positions?.mapNotNull { it.toTrackPoint() }?.sortedBy { it.second }.orEmpty() }
    val comparePoints = remember(compareAll, trackFilter) { compareAll.olderThanCutoffRemoved(trackFilter) }
    val compareNode = remember(nodes, compare) { compare?.let { c -> nodes.firstOrNull { it.num == c.nodeNum } } }

    if (allPoints.isEmpty()) return

    var chooseRadius by remember { mutableStateOf(false) }
    var chosenRadius by remember { mutableStateOf<Int?>(null) }

    // The colour the rest of the app draws this node in. The track used to be a flat blue, which said nothing about
    // whose track it was — the Google flavor fades the node's own colour along it, and so does this now.
    val trackColor = node?.let { Color(it.colors.second).monoSafe() } ?: MapColors.Slate

    // A compared track must be told apart from this one: the other node's own colour, unless it matches.
    val compareColor =
        compareNode?.let { Color(it.colors.second).monoSafe() }?.takeIf { it != trackColor } ?: MapColors.Highlight

    val scope = rememberCoroutineScope()
    val imported = rememberImportedLayerSet()
    val mapState =
        rememberSecondaryMapState(basemaps) {
            // Imported layers go under the track or the route, so they never hide it.
            CustomLayers(imported.layers, imported.opacity)
            // A LineString needs two coordinates; a filter tight enough to leave one point would otherwise throw.
            if (points.size > 1) TrackLineLayer(points = points, color = trackColor, snrByTime = snrByTime)
            // MT_SW: the pictures of the hikes that went along this track.
            TripStopsOnTrack(allPoints)
            SitePinsLayer(ofNode = destNum)
            if (comparePoints.size > 1) CompareTrackLayer(points = comparePoints, color = compareColor)
            if (points.isNotEmpty()) {
                TrackPointLayer(
                    points = points,
                    color = trackColor,
                    snrByTime = snrByTime,
                    onPositionSelect = onPositionSelect,
                )
                selectedPositionTime?.let { selected ->
                    SelectedTrackPointLayer(points = points, selectedTime = selected)
                }
                // The newest position gets the node's chip, as it does on the Google map: the head of the track is
                // where the node is now, and that is the one point worth naming.
                if (node != null) NewestPositionChip(node = node, newest = points.last())
            }
            if (compareNode != null && comparePoints.isNotEmpty()) {
                NewestPositionChip(node = compareNode, newest = comparePoints.last(), id = "compare-head")
            }
        }

    // Frame the whole track, not just its midpoint: a fixed zoom on the centre cropped long tracks at both ends. Keyed
    // on the *unfiltered* track, so tightening the age filter does not yank the camera around under the user.
    // A compared track is framed with it, so choosing one brings both routes into view.
    // The same slow glide as the opening of the main map.
    FitBoundsOnceVisible(mapState = mapState, key = allPoints to compareAll, duration = OPENING_FRAME_DURATION) {
        positionsBoundingBox((allPoints + compareAll).map { it.first })
    }

    // The map and its toolbar stay up even when the filter empties the track — otherwise the control that emptied it
    // disappears along with the points, leaving no way back.
    Box(modifier = modifier) {
        SecondaryMapSurface(mapState = mapState, basemaps = basemaps, showAttribution = showAttribution)
        SecondaryMapChrome(
            mapState = mapState,
            sitesContent = { SitePinsButton(nodeNum = destNum, onSearch = { chooseRadius = true }) },
            basemaps = basemaps,
            filterMenu = { expanded, onDismissRequest ->
                NodeTrackFilterMenu(
                    expanded = expanded,
                    onDismissRequest = onDismissRequest,
                    selected = filterState.lastHeardTrackFilter,
                    onSelect = viewModel::setLastHeardTrackFilter,
                )
            },
        )

        SitePinsOverlay(
            nodeNum = destNum,
            onFocus = { lat, lon ->
                scope.launch {
                    mapState.animateCamera(
                        CameraUpdate(center = GeoPosition(longitude = lon, latitude = lat), zoom = PLACES_ZOOM),
                        CameraAnimation.Ease.Standard,
                    )
                }
            },
            modifier =
            Modifier.align(Alignment.BottomCenter)
                .mapPadding(start = CARD_INSET.dp, end = PLACES_END.dp, bottom = ORNAMENT_CLEARANCE.dp),
        )

        if (chooseRadius) {
            // Around a node the search stays close by; wider areas are for the planner itself.
            MeshtasticDialog(
                title = stringResource(Res.string.planner_site_radius),
                message = stringResource(Res.string.planner_site_hint),
                choices = NEARBY_RADII_M.associate { meters -> "$meters m" to { chosenRadius = meters } },
                onDismiss = { chooseRadius = false },
            )
        }
        chosenRadius?.let { meters ->
            MeshtasticDialog(
                title = stringResource(Res.string.planner_sites_count),
                choices =
                BestSiteRequest.COUNTS.associate { count ->
                    "$count" to
                        {
                            BestSiteRequest.count.value = count
                            BestSiteRequest.pinsOnly.value = true
                            BestSiteRequest.radiusKm.value = meters / METERS_PER_KM
                        }
                },
                onDismiss = { chosenRadius = null },
            )
        }

        FadeMotion(
            visible = snrByTime != null || compare != null,
            modifier = Modifier.align(mapCorner(Alignment.TopStart)).mapPadding(CARD_INSET.dp),
        ) {
            TrackLegend(
                showSnr = snrByTime != null,
                mainName = node?.user?.long_name.orEmpty(),
                mainColor = trackColor,
                compareName = compare?.label,
                compareColor = compareColor,
            )
        }

        // What the Google flavor puts in a marker info window. MapLibre draws markers as layer features, which have no
        // info window, so the detail for the selected point goes at the foot of the map instead.
        TrackPointCard(
            // Guarded on the selection rather than compared straight through: a position whose `time` is absent is
            // also null, so an unselected map matched it and the card appeared for a point nobody tapped.
            //
            // Resolved against the filtered track, not the whole list: tightening the age filter takes the selected
            // point off the map, and the card describing it was outliving the dot it belonged to.
            position =
            selectedPositionTime
                ?.takeIf { selected -> points.any { it.second == selected } }
                ?.let { selected -> positions.firstOrNull { it.time == selected } },
            displayUnits = displayUnits,
            // Clear of the wordmark and attribution button along the bottom edge, which every map shows.
            // See meshMapOrnaments.
            modifier =
            Modifier.align(mapCorner(Alignment.BottomStart))
                .mapPadding(start = CARD_INSET.dp, end = CARD_INSET.dp, bottom = ORNAMENT_CLEARANCE.dp),
        )
    }
}

/** Room left at the right edge for the zoom buttons. */
private const val PLACES_END = 64
private const val PLACES_ZOOM = 15.0
private const val METERS_PER_KM = 1000.0

@Suppress("MagicNumber")
private val NEARBY_RADII_M = listOf(100, 200, 300, 500, 750, 1000)

private fun ProtoPosition.toTrackPoint(): TrackPoint? {
    // Both axes required — one absent ordinate substituted as 0 dragged the track to the equator or the prime
    // meridian and drew a leg there that the node never travelled.
    val latitudeI = latitude_i
    val longitudeI = longitude_i
    if (latitudeI == null || longitudeI == null) return null
    val latitude = latitudeI * DEG_SCALE
    val longitude = longitudeI * DEG_SCALE
    return if (latitude == 0.0 && longitude == 0.0) {
        null
    } else {
        // A missing time arrives as 0 and is kept deliberately: RTC-less nodes report positions with no usable
        // time, and dropping those points would erase real tracks. Zero sorts them oldest; the card's guard keeps
        // an unselected map from matching them.
        GeoPosition(longitude = longitude, latitude = latitude) to time
    }
}

/** Drops points recorded longer ago than [filter] allows. */
private fun List<TrackPoint>.olderThanCutoffRemoved(filter: LastHeardFilter): List<TrackPoint> = filter { (_, time) ->
    filter.includes(time, nowSeconds)
}

private fun List<TrackPoint>.recency(): List<Float> = trackRecency(map { it.second.toLong() })

private fun pointFeatures(
    points: List<TrackPoint>,
    snrByTime: Map<Int, Float>? = null,
): FeatureCollection<Point, JsonObject?> {
    val recency = points.recency()
    return FeatureCollection(
        points.mapIndexed { index, (position, time) ->
            Feature<Point, JsonObject?>(
                geometry = Point(position),
                properties =
                buildJsonObject {
                    put(TRACK_POINT_KEY, time)
                    put(TRACK_ALPHA_KEY, trackFadeAlpha(recency[index]))
                    if (snrByTime != null) put(TRACK_SNR_KEY, snrByTime[time] ?: NO_SNR)
                },
            )
        },
    )
}

/**
 * The line's fade as `line-progress` stops. Line progress runs by distance, so each vertex sits at its share of the
 * track's length and carries its fix's alpha. The inputs must strictly ascend, so a vertex that adds no length replaces
 * the stop before it, the newer fix winning.
 */
internal fun trackLineStops(points: List<GeoPosition>, recency: List<Float>): List<Pair<Double, Float>> {
    val along = DoubleArray(points.size)
    for (i in 1 until points.size) {
        val (a, b) = points[i - 1] to points[i]
        along[i] = along[i - 1] + PositionUtils.distance(a.latitude, a.longitude, b.latitude, b.longitude)
    }
    val total = along.lastOrNull() ?: 0.0
    val stops = mutableListOf<Pair<Double, Float>>()
    points.indices.forEach { i ->
        val progress = if (total > 0) along[i] / total else 0.0
        val stop = progress to trackFadeAlpha(recency[i])
        if (stops.isNotEmpty() && progress <= stops.last().first) stops[stops.lastIndex] = stop else stops += stop
    }
    return stops
}

/**
 * The coverage line's colour stops: each vertex at its share of the track's length, in the colour of the SNR it was
 * heard with (grey where none was measured). Same rules as [trackLineStops] — strictly ascending progress, the newer
 * vertex winning when one adds no length.
 */
internal fun trackSignalStops(
    points: List<GeoPosition>,
    snr: List<Float?>,
    preset: ModemPreset?,
): List<Pair<Double, Int>> {
    val along = DoubleArray(points.size)
    for (i in 1 until points.size) {
        val (a, b) = points[i - 1] to points[i]
        along[i] = along[i - 1] + PositionUtils.distance(a.latitude, a.longitude, b.latitude, b.longitude)
    }
    val total = along.lastOrNull() ?: 0.0
    val stops = mutableListOf<Pair<Double, Int>>()
    points.indices.forEach { i ->
        val progress = if (total > 0) along[i] / total else 0.0
        val stop = progress to snrRgb(snr[i], preset)
        if (stops.isNotEmpty() && progress <= stops.last().first) stops[stops.lastIndex] = stop else stops += stop
    }
    return stops
}

private const val OPAQUE = 0xFF000000.toInt()

/**
 * The track itself, fading from faint at the oldest end to solid at the newest.
 *
 * `line-gradient` needs the source to compute line-distance metrics, which is what `lineMetrics` turns on; without it
 * the gradient is silently ignored and the line draws in its base colour.
 */
@Suppress("SpreadOperator") // interpolate() only takes its stops as varargs
@Composable
private fun TrackLineLayer(points: List<TrackPoint>, color: Color, snrByTime: Map<Int, Float>?) {
    val source =
        rememberFeatureSource(points, options = GeoJsonOptions { lineMetrics = true }) {
            FeatureCollection(
                listOf(
                    Feature<LineString, JsonObject?>(geometry = LineString(points.map { it.first }), properties = null),
                ),
            )
        }
    val preset = LocalModemPreset.current
    val stops =
        remember(points, snrByTime, preset) {
            if (snrByTime == null) {
                trackLineStops(points.map { it.first }, points.recency()).map { (progress, alpha) ->
                    progress to color.copy(alpha = alpha)
                }
            } else {
                val snr = points.map { snrByTime[it.second] }
                trackSignalStops(points.map { it.first }, snr, preset).map { (progress, rgb) ->
                    progress to Color(OPAQUE or rgb)
                }
            }
        }
    LineLayer(id = "track-line", source = source) {
        cap = const(LineCap.Round)
        join = const(LineJoin.Round)
        width = const(3.dp)
        gradient =
            interpolate(
                linear(),
                feature.lineProgress(),
                *stops.map { (progress, stopColor) -> progress to const(stopColor) }.toTypedArray(),
            )
    }
}

/** Every recorded position, oldest faintest. Tapping one reports it so the caller's list can follow along. */
@Suppress("SpreadOperator") // interpolate() only takes its stops as varargs
@Composable
private fun TrackPointLayer(
    points: List<TrackPoint>,
    color: Color,
    snrByTime: Map<Int, Float>?,
    onPositionSelect: ((Int) -> Unit)?,
) {
    val source = rememberFeatureSource(points, snrByTime) { pointFeatures(points, snrByTime) }
    val preset = LocalModemPreset.current
    CircleLayer(id = "track-points", source = source) {
        this.color =
            if (snrByTime == null) {
                const(color)
            } else {
                interpolate(linear(), feature[TRACK_SNR_KEY].asNumber(), *snrColorStops(preset))
            }
        radius = const(5.dp)
        strokeColor = const(Color.White)
        strokeWidth = const(2.dp)
        opacity = if (snrByTime == null) feature[TRACK_ALPHA_KEY].asNumber() else const(1f)
        interactions {
            // Where points overlap the newest one wins, rather than whichever the query happened to return first —
            // the same reason the node chips resolve a stacked tap by rank instead of by query order.
            onClick { event ->
                event.hits
                    .mapNotNull { it.feature.properties?.get(TRACK_POINT_KEY).lenientInt() }
                    .maxOrNull()
                    ?.let { time ->
                        onPositionSelect?.invoke(time)
                        ClickResult.Consume
                    } ?: ClickResult.Pass
            }
        }
    }
}

/** The colour ramp of a point by its SNR: the legend's steps, with a grey tail for points nobody measured. */
private fun snrColorStops(preset: ModemPreset?) = (
    listOf(NO_SNR.toDouble() to SNR_UNKNOWN_RGB, UNMEASURED_EDGE to SNR_UNKNOWN_RGB) +
        snrLegend(preset).map { (snr, rgb) -> snr.toDouble() to rgb }
    )
    .map { (snr, rgb) -> snr to const(Color(OPAQUE or rgb)) }
    .toTypedArray()

/** The second track: a plain line in the other node's colour, with a dot at every fix. */
@Composable
private fun CompareTrackLayer(points: List<TrackPoint>, color: Color) {
    val lineSource =
        rememberFeatureSource(points) {
            FeatureCollection(
                listOf(
                    Feature<LineString, JsonObject?>(geometry = LineString(points.map { it.first }), properties = null),
                ),
            )
        }
    LineLayer(id = "compare-line", source = lineSource) {
        cap = const(LineCap.Round)
        join = const(LineJoin.Round)
        this.color = const(color)
        width = const(3.dp)
    }
    val pointSource = rememberFeatureSource(points, "compare") { pointFeatures(points) }
    CircleLayer(id = "compare-points", source = pointSource) {
        this.color = const(color)
        radius = const(4.dp)
        strokeColor = const(Color.White)
        strokeWidth = const(1.dp)
    }
}

@Composable
private fun SelectedTrackPointLayer(points: List<TrackPoint>, selectedTime: Int) {
    val source =
        rememberFeatureSource(points, selectedTime) { pointFeatures(points.filter { it.second == selectedTime }) }
    CircleLayer(id = "track-selected", source = source) {
        color = const(MapColors.Highlight)
        radius = const(8.dp)
        strokeColor = const(Color.White)
        strokeWidth = const(2.dp)
    }
}

/** The node's own chip, at the head of the track. */
@Composable
private fun NewestPositionChip(node: Node, newest: TrackPoint, id: String = "track-head") {
    val source =
        rememberFeatureSource(node, newest) {
            FeatureCollection(
                listOf(
                    Feature<Point, JsonObject?>(
                        geometry = Point(newest.first),
                        properties =
                        buildJsonObject {
                            put(NodeFeatureKeys.NODE_NUM, node.num)
                            put(NodeFeatureKeys.CHIP, node.toNodeChip().featureValue())
                        },
                    ),
                ),
            )
        }
    NodeChipLayer(id = id, source = source, nodes = listOf(node))
}
