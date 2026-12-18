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

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import co.touchlab.kermit.Logger
import org.maplibre.compose.expressions.dsl.const
import org.maplibre.compose.layers.CircleLayer
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.common.util.nowSeconds
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.NodeAddress
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.ui.component.rememberMotionScale
import org.meshtastic.feature.map.di.FeatureMapMaplibreCommonMainMtswAccessors
import org.meshtastic.feature.map.heardJustNow
import org.meshtastic.feature.map.maplibre.geojson.nodesToFeatureCollection
import org.meshtastic.feature.map.maplibre.geojson.rememberFeatureSource
import org.meshtastic.feature.map.maplibre.style.MapColors
import kotlin.math.roundToInt

/**
 * A one-second halo under any node heard in the last few seconds.
 *
 * The Google flavor's `PulsingNodeChip` flashes white over the chip itself, which it can do because each marker there
 * is a composable. MapLibre draws markers as layer features, so the same idea becomes a circle that grows and fades
 * underneath — the shape a map usually uses to say "this one just spoke", and legible at a glance on either a light or
 * a dark basemap.
 *
 * Unclustered nodes only, matching Google: a halo under a cluster bubble would say nothing about which of its members
 * was heard.
 *
 * No ticking clock. Which nodes count as just-heard is decided whenever [nodes] changes, and a packet arriving is
 * exactly what changes it. Once the animation finishes the layer draws nothing, so a membership list going stale
 * between packets is invisible.
 */
@Composable
internal fun NodePulseLayer(nodes: List<Node>, unclustered: List<Node>) {
    // Which unclustered nodes were just heard. Only this small list reaches the pulse's own source, so a packet no
    // longer republishes (and re-clusters) the whole mesh just to flash one halo.
    val heardJustNow =
        remember(nodes, unclustered) {
            val visible = unclustered.mapTo(HashSet()) { it.num }
            nodes.heardJustNow(nowSeconds).filter { it.num in visible }
        }
    val source = rememberFeatureSource(heardJustNow) { nodesToFeatureCollection(heardJustNow) }

    val progress = remember { Animatable(PULSE_FINISHED) }
    LaunchedEffect(heardJustNow) {
        if (heardJustNow.isNotEmpty()) {
            progress.snapTo(0f)
            progress.animateTo(PULSE_FINISHED, animationSpec = tween(PULSE_MILLIS, easing = LinearEasing))
        }
    }

    // The halo moves in PULSE_STEPS notches instead of every frame: each change is a style update on the map thread,
    // and the eye cannot tell fifteen from sixty on a one-second fade, but the map can.
    val step by remember { derivedStateOf { (progress.value * PULSE_STEPS).roundToInt() } }
    val fraction = step.toFloat() / PULSE_STEPS
    val idle = heardJustNow.isEmpty() || step >= PULSE_STEPS

    // The layer stays mounted and idles at zero opacity rather than existing only while a pulse runs. Layer addition
    // is queued onto the map thread, so a layer that lives for a single second can be removed again before it is ever
    // added — which is what the first attempt did, and why nothing drew at all.
    CircleLayer(
        id = "node-pulse",
        source = source,
        color = const(MapColors.Highlight),
        opacity = const(if (idle) 0f else (PULSE_FINISHED - fraction) * PULSE_PEAK_OPACITY),
        radius = const(lerp(PULSE_START_DP.dp, PULSE_END_DP.dp, fraction)),
    )
}

/**
 * The nodes a pulse is for: those heard within [RECENTLY_HEARD_SECONDS] of [now].
 *
 * Takes [now] rather than reading the clock so it can be tested. A node whose `lastHeard` is ahead of the clock counts
 * as just-heard: device clocks drift, and a node reporting a time slightly in the future has still just been heard
 * from.
 */
internal fun List<Node>.heardJustNow(now: Long): List<Node> = filter { heardJustNow(it.lastHeard, now) }

/** How long one pulse takes to grow and fade, in milliseconds. The membership window is [RECENTLY_HEARD_SECONDS]. */
private const val PULSE_MILLIS = 1000
private const val PULSE_FINISHED = 1f
private const val PULSE_STEPS = 15

/**
 * Starts just inside the node chip and grows well past it, so the halo emerges from behind the chip rather than being
 * swallowed by it. A chip is 64x28dp, so its half-diagonal is about 35dp — the range has to clear that to be seen.
 */
private const val PULSE_START_DP = 18
private const val PULSE_END_DP = 48
private const val PULSE_PEAK_OPACITY = 0.6f

/**
 * A ring that grows around a node on the map that has just sent a message (a text in a channel or a direct one), so a
 * new message can be seen on the map. The scale slider in Look sets its length; at 0 nothing is drawn. Our own messages
 * and the first load of the conversations never ring.
 */
@Composable
internal fun MessagePulseLayer(unclustered: List<Node>) {
    val scale = rememberMotionScale(UiOptions.MESSAGE_PULSE_SCALE)
    val packets = remember { graphAccessor<FeatureMapMaplibreCommonMainMtswAccessors>().packetRepository }
    var senders by remember { mutableStateOf<Set<String>>(emptySet()) }
    LaunchedEffect(packets) {
        val seen = HashSet<Pair<String, Int>>()
        var first = true
        packets.getContacts().collect { contacts ->
            val fresh = HashSet<String>()
            contacts.values.forEach { packet ->
                val from = packet.from ?: return@forEach
                if (from == NodeAddress.ID_LOCAL) return@forEach
                if (seen.add(from to packet.id) && !first && nowMillis - packet.time <= MESSAGE_FRESH_MILLIS) {
                    fresh.add(from)
                }
            }
            first = false
            if (fresh.isNotEmpty()) {
                Logger.d { "Message ring: ${fresh.size} node(s) just sent a message" }
                senders = fresh
            }
        }
    }
    val ringed = remember(senders, unclustered) { unclustered.filter { it.user.id in senders } }
    val source = rememberFeatureSource(ringed) { nodesToFeatureCollection(ringed) }

    val progress = remember { Animatable(PULSE_FINISHED) }
    LaunchedEffect(ringed, scale) {
        if (ringed.isNotEmpty() && scale > 0f) {
            progress.snapTo(0f)
            progress.animateTo(
                PULSE_FINISHED,
                animationSpec =
                tween((MESSAGE_PULSE_MILLIS * scale).roundToInt().coerceAtLeast(1), easing = LinearEasing),
            )
        }
    }
    val step by remember { derivedStateOf { (progress.value * PULSE_STEPS).roundToInt() } }
    val fraction = step.toFloat() / PULSE_STEPS
    val idle = ringed.isEmpty() || scale <= 0f || step >= PULSE_STEPS

    CircleLayer(
        id = "message-pulse",
        source = source,
        color = const(Color.Transparent),
        strokeColor = const(MESSAGE_RING_COLOR),
        strokeWidth = const(3.dp),
        opacity = const(if (idle) 0f else (PULSE_FINISHED - fraction)),
        strokeOpacity = const(if (idle) 0f else (PULSE_FINISHED - fraction)),
        radius = const(lerp(PULSE_START_DP.dp, MESSAGE_END_DP.dp, fraction)),
    )
}

private const val MESSAGE_PULSE_MILLIS = 1600
private const val MESSAGE_FRESH_MILLIS = 5000L
private const val MESSAGE_END_DP = 64
private val MESSAGE_RING_COLOR = Color(0xFF2196F3)
