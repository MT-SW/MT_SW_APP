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
@file:Suppress("MagicNumber", "MatchingDeclarationName", "ReturnCount")

package org.meshtastic.feature.node.health

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.Node
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.network_health_info_ether
import org.meshtastic.core.resources.network_health_info_neighbors
import org.meshtastic.core.resources.network_health_info_none
import org.meshtastic.core.resources.network_health_info_power
import org.meshtastic.core.resources.network_health_info_signal_preset
import org.meshtastic.core.resources.network_health_level_bad
import org.meshtastic.core.resources.network_health_level_critical
import org.meshtastic.core.resources.network_health_level_good
import org.meshtastic.core.resources.network_health_level_medium
import org.meshtastic.core.resources.network_health_level_unknown
import org.meshtastic.core.resources.traffic_info_body
import org.meshtastic.core.ui.component.Quality
import org.meshtastic.core.ui.component.determineSignalQuality
import org.meshtastic.core.ui.theme.StatusColors.StatusConnecting
import org.meshtastic.core.ui.theme.StatusColors.StatusDisconnected
import org.meshtastic.core.ui.theme.StatusColors.StatusOnline
import org.meshtastic.core.ui.theme.StatusColors.StatusPurple
import org.meshtastic.proto.Config.LoRaConfig.ModemPreset

/** Heard by this radio itself: over LoRa, with no relay in between. */
internal val Node.isHeardDirectly: Boolean
    get() = hopsAway == 0 && !viaMqtt

/** The SNR of this node's own signal, or null when it only arrives through relays or the internet. */
internal val Node.directSnr: Float?
    get() = snr.takeIf { isHeardDirectly && it != Float.MAX_VALUE }

/**
 * How one node is doing in one metric tab. The order is from best to worst; [UNKNOWN] comes last and means "no verdict"
 * (no data, or a metric without a single good/bad limit).
 */
enum class HealthLevel {
    GOOD,
    MEDIUM,
    BAD,
    CRITICAL,
    UNKNOWN,
    ;

    /** True for the two worst verdicts: what the "problems only" filter keeps. */
    val isProblem: Boolean
        get() = this == BAD || this == CRITICAL
}

/** The worst verdict in [levels], ignoring [HealthLevel.UNKNOWN]; [HealthLevel.UNKNOWN] when nothing has a verdict. */
internal fun worstLevel(levels: Iterable<HealthLevel>): HealthLevel =
    levels.filter { it != HealthLevel.UNKNOWN }.maxByOrNull { it.ordinal } ?: HealthLevel.UNKNOWN

// Battery, in percent. Anything above 100 is how the firmware reports external power.
private const val BATTERY_GOOD = 50
private const val BATTERY_MEDIUM = 20
private const val BATTERY_BAD = 5

// Channel utilization, in percent.
private const val ETHER_GOOD = 15f
private const val ETHER_MEDIUM = 25f
private const val ETHER_BAD = 40f

// Number of neighbors a node reports hearing.
private const val NEIGHBORS_GOOD = 3
private const val NEIGHBORS_MEDIUM = 2

/** This node's verdict in this metric tab; [HealthLevel.UNKNOWN] for tabs without a good/bad limit. */
internal fun NetworkHealthMetric.levelFor(node: NodeHealthInfo): HealthLevel = when (this) {
    NetworkHealthMetric.POWER -> powerLevel(node)

    // The signal tab shows the noise floor, so the verdict follows that same number; a node that reports none is
    // judged by its SNR instead.
    NetworkHealthMetric.SIGNAL -> node.noiseFloor?.let(::noiseFloorLevel) ?: HealthLevel.UNKNOWN

    NetworkHealthMetric.ETHER -> node.channelUtilization?.let(::etherLevel) ?: HealthLevel.UNKNOWN

    NetworkHealthMetric.NEIGHBORS -> node.neighborCount?.let(::neighborLevel) ?: HealthLevel.UNKNOWN

    // These tabs have no good / bad limit: a node that reports anything counts as "has data" (shown as GOOD), one
    // that
    // reports nothing is "no data".
    NetworkHealthMetric.ENVIRONMENT,
    NetworkHealthMetric.RESOURCES,
    NetworkHealthMetric.TRAFFIC,
    -> if (this in node.dataTabs) HealthLevel.GOOD else HealthLevel.UNKNOWN
}

private fun powerLevel(node: NodeHealthInfo): HealthLevel {
    if (node.isPowered) return HealthLevel.GOOD
    val battery = node.batteryLevel ?: return HealthLevel.UNKNOWN
    return when {
        battery > 100 || battery >= BATTERY_GOOD -> HealthLevel.GOOD
        battery >= BATTERY_MEDIUM -> HealthLevel.MEDIUM
        battery >= BATTERY_BAD -> HealthLevel.BAD
        else -> HealthLevel.CRITICAL
    }
}

/** SNR of a direct reception, rated exactly as on the node list: against the limits of the radio's [preset]. */
internal fun snrLevel(snr: Float, preset: ModemPreset?): HealthLevel = when (determineSignalQuality(snr, preset)) {
    Quality.GOOD -> HealthLevel.GOOD
    Quality.FAIR -> HealthLevel.MEDIUM
    Quality.BAD -> HealthLevel.BAD
    Quality.NONE -> HealthLevel.CRITICAL
}

/**
 * Noise floor in dBm, after the LNA correction like everywhere else: the further below zero, the quieter the band. The
 * limits are the ones of the "Signal quality" screen (below -100 gold, to -90 red, to -80 purple, above white).
 */
internal fun noiseFloorLevel(dbm: Float): HealthLevel = when {
    dbm < NOISE_GOOD -> HealthLevel.GOOD
    dbm < NOISE_MEDIUM -> HealthLevel.MEDIUM
    dbm < NOISE_BAD -> HealthLevel.BAD
    else -> HealthLevel.CRITICAL
}

private const val NOISE_GOOD = -100f
private const val NOISE_MEDIUM = -90f
private const val NOISE_BAD = -80f

internal fun etherLevel(utilization: Float): HealthLevel = when {
    utilization < ETHER_GOOD -> HealthLevel.GOOD
    utilization < ETHER_MEDIUM -> HealthLevel.MEDIUM
    utilization < ETHER_BAD -> HealthLevel.BAD
    else -> HealthLevel.CRITICAL
}

private fun neighborLevel(count: Int): HealthLevel = when {
    count >= NEIGHBORS_GOOD -> HealthLevel.GOOD
    count == NEIGHBORS_MEDIUM -> HealthLevel.MEDIUM
    count == 1 -> HealthLevel.BAD
    else -> HealthLevel.CRITICAL
}

/**
 * Fill colour of this level: the palette the signal-quality indicator already uses — gold, red, purple, and white on a
 * dark theme / black on a light one (where white would be invisible).
 */
@Composable
internal fun HealthLevel.color(): Color = when (this) {
    HealthLevel.GOOD -> MaterialTheme.colorScheme.StatusOnline
    HealthLevel.MEDIUM -> MaterialTheme.colorScheme.StatusDisconnected
    HealthLevel.BAD -> MaterialTheme.colorScheme.StatusPurple
    HealthLevel.CRITICAL -> MaterialTheme.colorScheme.StatusConnecting
    HealthLevel.UNKNOWN -> NO_DATA_BLUE
}

/** Tabs that rate a value good / bad at all; on the others "no verdict" is normal, so it stays neutral grey. */
internal fun NetworkHealthMetric.hasVerdict(): Boolean = this in
    setOf(
        NetworkHealthMetric.POWER,
        NetworkHealthMetric.SIGNAL,
        NetworkHealthMetric.ETHER,
        NetworkHealthMetric.NEIGHBORS,
    )

/** The word next to the colour; tabs without limits say "ma dane" instead of "dobrze". */
@Composable
internal fun HealthLevel.labelFor(metric: NetworkHealthMetric): String =
    if (this == HealthLevel.GOOD && !metric.hasVerdict()) "ma dane" else stringResource(labelRes)

/** "No data" — blue, so it is never mistaken for any of the four verdicts. */
private val NO_DATA_BLUE = Color(0xFF4DA3FF)

/** The word shown next to the colour, so colour is never the only signal. */
internal val HealthLevel.labelRes: StringResource
    get() =
        when (this) {
            HealthLevel.GOOD -> Res.string.network_health_level_good
            HealthLevel.MEDIUM -> Res.string.network_health_level_medium
            HealthLevel.BAD -> Res.string.network_health_level_bad
            HealthLevel.CRITICAL -> Res.string.network_health_level_critical
            HealthLevel.UNKNOWN -> Res.string.network_health_level_unknown
        }

/** The explanation of this tab's colour limits, shown in the info dialog. */
internal val NetworkHealthMetric.infoRes: StringResource
    get() =
        when (this) {
            NetworkHealthMetric.POWER -> Res.string.network_health_info_power

            NetworkHealthMetric.SIGNAL -> Res.string.network_health_info_signal_preset

            NetworkHealthMetric.ETHER -> Res.string.network_health_info_ether

            NetworkHealthMetric.NEIGHBORS -> Res.string.network_health_info_neighbors

            NetworkHealthMetric.ENVIRONMENT,
            NetworkHealthMetric.RESOURCES,
            -> Res.string.network_health_info_none

            NetworkHealthMetric.TRAFFIC -> Res.string.traffic_info_body
        }
