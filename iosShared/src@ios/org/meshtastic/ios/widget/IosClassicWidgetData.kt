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
package org.meshtastic.ios.widget

import org.jetbrains.compose.resources.StringResource
import org.meshtastic.core.common.util.LocaleUnitsProvider
import org.meshtastic.core.common.util.MetricFormatter
import org.meshtastic.core.common.util.TemperatureUnit
import org.meshtastic.core.model.Node
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.air_utilization
import org.meshtastic.core.resources.battery
import org.meshtastic.core.resources.channel_utilization
import org.meshtastic.core.resources.current
import org.meshtastic.core.resources.formatDurationSuspend
import org.meshtastic.core.resources.getStringSuspend
import org.meshtastic.core.resources.hops_away
import org.meshtastic.core.resources.humidity
import org.meshtastic.core.resources.iaq
import org.meshtastic.core.resources.node_sort_last_heard
import org.meshtastic.core.resources.nodes
import org.meshtastic.core.resources.pressure
import org.meshtastic.core.resources.rssi
import org.meshtastic.core.resources.snr
import org.meshtastic.core.resources.temperature
import org.meshtastic.core.resources.uptime
import org.meshtastic.core.resources.voltage
import org.meshtastic.core.resources.widget_packets_received
import org.meshtastic.core.resources.widget_packets_sent
import kotlin.time.Clock
import kotlin.time.DurationUnit

/** More nodes than this would only make the widget file slow to read. */
private const val MAX_WIDGET_NODES = 150

/** The device reports a battery above 100 % when it runs on external power. */
private const val FULL_BATTERY = 100

/**
 * The data of the widgets taken over from the original app (local stats, node tracker, telemetry) as one JSON object:
 * the lines of the connected radio and, for every node the widget can be set to, its lines. Written by the app so that
 * the words follow the language of the app.
 */
class IosClassicWidgetData(private val nodes: NodeRepository, private val units: LocaleUnitsProvider) {

    suspend fun json(): String {
        val db = nodes.nodeDBbyNum.value
        val our = nodes.ourNodeInfo.value
        val now = Clock.System.now().epochSeconds
        val shown =
            db.values
                .sortedWith(compareByDescending<Node> { it.isFavorite }.thenByDescending { it.lastHeard })
                .take(MAX_WIDGET_NODES)
        val cards = shown.map { card(it, now) }
        return "{\"local\":${lines(local(our, db.values))},\"our\":${our?.num?.let {
            jsonQuote(it.toString())
        } ?: "null"}," +
            "\"nodes\":[${cards.joinToString(",")}]}"
    }

    private suspend fun local(our: Node?, all: Collection<Node>): List<String> = buildList {
        if (our == null) return@buildList
        val stats = nodes.localStats.value
        our.batteryLevel?.let { add(line(Res.string.battery, battery(it))) }
        add(line(Res.string.channel_utilization, MetricFormatter.percent(stats.channel_utilization)))
        add(line(Res.string.air_utilization, MetricFormatter.percent(stats.air_util_tx)))
        add(line(Res.string.nodes, "${all.count { it.isOnline }}/${all.size}"))
        if (stats.uptime_seconds > 0) {
            val up = formatDurationSuspend(stats.uptime_seconds.toLong(), DurationUnit.MINUTES)
            add(line(Res.string.uptime, up))
        }
        add(line(Res.string.widget_packets_sent, stats.num_packets_tx.toString()))
        add(line(Res.string.widget_packets_received, stats.num_packets_rx.toString()))
    }

    private suspend fun card(node: Node, now: Long): String {
        val tracker = buildList {
            if (node.lastHeard > 0) {
                val ago = formatDurationSuspend((now - node.lastHeard).coerceAtLeast(0), DurationUnit.MINUTES)
                add(line(Res.string.node_sort_last_heard, ago))
            }
            node.batteryLevel?.let { add(line(Res.string.battery, battery(it))) }
            if (node.hopsAway >= 0) add(line(Res.string.hops_away, node.hopsAway.toString()))
            node.snrOrNull?.let { add(line(Res.string.snr, MetricFormatter.snr(it))) }
            node.rssiOrNull?.let { add(line(Res.string.rssi, MetricFormatter.rssi(it))) }
        }
        val fahrenheit = units.temperatureUnit.value == TemperatureUnit.FAHRENHEIT
        val telemetry = buildList {
            val env = node.environmentMetrics
            env.temperature
                ?.takeIf { it.isFinite() }
                ?.let {
                    add(line(Res.string.temperature, MetricFormatter.temperature(it, fahrenheit)))
                }
            env.relative_humidity
                ?.takeIf { it.isFinite() }
                ?.let {
                    add(line(Res.string.humidity, MetricFormatter.humidity(it)))
                }
            env.barometric_pressure
                ?.takeIf { it.isFinite() }
                ?.let {
                    add(line(Res.string.pressure, MetricFormatter.pressure(it)))
                }
            env.iaq?.let { add(line(Res.string.iaq, it.toString())) }
            node.voltage?.takeIf { it.isFinite() }?.let { add(line(Res.string.voltage, MetricFormatter.voltage(it))) }
            env.current?.takeIf { it.isFinite() }?.let { add(line(Res.string.current, MetricFormatter.current(it))) }
        }
        val (textColor, color) = node.colors
        return "{\"id\":${jsonQuote(node.num.toString())}," +
            "\"name\":${jsonQuote(node.user.long_name)},\"short\":${jsonQuote(node.user.short_name)}," +
            "\"color\":${color.toUInt()},\"textColor\":${textColor.toUInt()}," +
            "\"tracker\":${lines(tracker)},\"telemetry\":${lines(telemetry)}}"
    }

    private fun battery(level: Int): String = if (level > FULL_BATTERY) "USB" else MetricFormatter.percent(level)

    private suspend fun line(label: StringResource, value: String): String = "${getStringSuspend(label)}: $value"

    private fun lines(lines: List<String>): String = "[${lines.joinToString(",") { jsonQuote(it) }}]"
}
