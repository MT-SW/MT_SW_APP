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
@file:Suppress("MagicNumber", "LongMethod", "TooManyFunctions", "LongParameterList", "UnusedPrivateFunction")

package org.meshtastic.core.ui.component

import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.layout.SubcomposeLayout
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.meshtastic.core.common.util.MeasurementSystem
import org.meshtastic.core.common.util.MetricFormatter
import org.meshtastic.core.model.DeviceType
import org.meshtastic.core.model.ElementLook
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.model.effectiveLongName
import org.meshtastic.core.model.isUnmessageableRole
import org.meshtastic.core.model.util.toDistanceString
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.a11y_node_muted
import org.meshtastic.core.resources.air_utilization
import org.meshtastic.core.resources.channel_utilization
import org.meshtastic.core.resources.current
import org.meshtastic.core.resources.elevation_suffix
import org.meshtastic.core.resources.formatDuration
import org.meshtastic.core.resources.node_list_click_label
import org.meshtastic.core.resources.node_list_long_click_label
import org.meshtastic.core.resources.node_not_heard_on_current_lora
import org.meshtastic.core.resources.node_relay_via
import org.meshtastic.core.resources.signal_quality
import org.meshtastic.core.resources.unknown_username
import org.meshtastic.core.resources.unmessageable
import org.meshtastic.core.resources.voltage
import org.meshtastic.core.ui.icon.AirUtilization
import org.meshtastic.core.ui.icon.ChannelUtilization
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MapCompass
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Notes
import org.meshtastic.core.ui.icon.SignalOff
import org.meshtastic.core.ui.theme.StatusColors.StatusOnline
import org.meshtastic.core.ui.theme.StatusColors.StatusOrange
import org.meshtastic.core.ui.theme.StatusColors.StatusOrangeText
import org.meshtastic.core.ui.theme.rememberUiOptions
import org.meshtastic.core.ui.util.LocalLnaCorrection
import org.meshtastic.core.ui.util.LocalModemPreset
import org.meshtastic.core.ui.util.label
import org.meshtastic.sdk.ConnectionState

private const val GRID_COLUMNS = 3

/**
 * Hand-built "refresh" (circular-arrow) icon — this module has no Material Icons Extended dependency, same situation as
 * [rememberAddIcon] in MessageScreen.kt, so the vector is built directly instead of pulling in the library.
 */
@Composable
internal fun rememberRefreshIcon(): ImageVector = remember {
    ImageVector.Builder(
        name = "Refresh",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    )
        .apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(17.65f, 6.35f)
                curveTo(16.2f, 4.9f, 14.21f, 4f, 12f, 4f)
                curveTo(7.58f, 4f, 4.01f, 7.58f, 4.01f, 12f)
                curveTo(4.01f, 16.42f, 7.58f, 20f, 12f, 20f)
                curveTo(15.73f, 20f, 18.84f, 17.45f, 19.73f, 14f)
                lineTo(17.65f, 14f)
                curveTo(16.83f, 16.33f, 14.61f, 18f, 12f, 18f)
                curveTo(8.69f, 18f, 6f, 15.31f, 6f, 12f)
                curveTo(6f, 8.69f, 8.69f, 6f, 12f, 6f)
                curveTo(13.66f, 6f, 15.14f, 6.69f, 16.22f, 7.78f)
                lineTo(13f, 11f)
                lineTo(20f, 11f)
                lineTo(20f, 4f)
                lineTo(17.65f, 6.35f)
                close()
            }
        }
        .build()
}

const val NODE_ITEM_ELEVATION_TAG = "NodeItemElevation"

@Composable
@Suppress("LongMethod", "CyclomaticComplexMethod")
fun NodeItem(
    thisNode: Node?,
    thatNode: Node,
    distanceUnits: MeasurementSystem,
    tempInFahrenheit: Boolean,
    connectionState: ConnectionState,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    onLongClick: (() -> Unit)? = null,
    deviceType: DeviceType? = null,
    isActive: Boolean = false,
    showTelemetry: Boolean = true,
    deviceImageName: String? = null,
    relayNode: Node? = null,
    neighborCount: Int? = null,
) {
    val originalLongName = thatNode.effectiveLongName.ifEmpty { stringResource(Res.string.unknown_username) }
    val isMuted = remember(thatNode) { thatNode.isMuted }
    val isIgnored = thatNode.isIgnored
    val isFavorite = thatNode.isFavorite

    val isThisNode = remember(thisNode, thatNode) { thisNode?.num == thatNode.num }
    val system = distanceUnits
    val distance =
        remember(thisNode, thatNode, system) {
            thisNode?.distance(thatNode)?.takeIf { it > 0 }?.toDistanceString(system)
        }
    val bearingDegrees = remember(thisNode, thatNode) { thisNode?.bearing(thatNode) }

    val contentColor = MaterialTheme.colorScheme.onSurface
    val nodeColor =
        (if (isThisNode) thisNode?.colors?.second else thatNode.colors.second)?.let { Color(it) } ?: Color.Transparent
    // MT_SW: the look the person chose for the cards (plain, with depth or see-through).
    val cardLook = rememberUiOptions().element(UiOptions.GROUP_CARDS)
    val cardFade =
        if (cardLook.look == ElementLook.TRANSPARENT || cardLook.look == ElementLook.GLASS) {
            (1f - cardLook.strength / CARD_PERCENT).coerceIn(MIN_CARD_ALPHA, 1f)
        } else {
            1f
        }
    val cardColors = CardDefaults.cardColors(containerColor = nodeTintedContainer(nodeColor).copy(alpha = cardFade))
    val cardBorder = nodeBorderStroke(nodeColor, active = isActive)

    val style =
        if (thatNode.isUnknownUser) {
            FontStyle.Italic
        } else {
            FontStyle.Normal
        }

    val unmessageable = remember(thatNode) { thatNode.user.is_unmessagable ?: thatNode.user.role.isUnmessageableRole() }

    // Resolved out here, not inside the remember: stringResource is composable, and the description is built in a
    // plain lambda.
    val roleLabel = stringResource(thatNode.user.role.label)
    val a11yStrings = rememberNodeDescriptionStrings(hopsAway = thatNode.hopsAway)
    val modemPreset = LocalModemPreset.current
    val shownBattery = LocalLnaCorrection.current.batteryLevel(thatNode.num, thatNode.batteryLevel, thatNode.voltage)
    val badges =
        listOfNotNull(
            stringResource(Res.string.unmessageable).takeIf { unmessageable },
            stringResource(Res.string.a11y_node_muted).takeIf { isMuted && !isThisNode },
            stringResource(connectionState.label).takeIf { isThisNode },
        )
    val nodeDescription =
        remember(thatNode, distance, a11yStrings, modemPreset, roleLabel, shownBattery, badges) {
            buildNodeDescription(
                name = originalLongName,
                isOnline = thatNode.isOnline,
                isFavorite = isFavorite,
                lastHeard = thatNode.lastHeard,
                role = roleLabel,
                hopsAway = thatNode.hopsAway,
                batteryLevel = shownBattery,
                distance = distance,
                snr = thatNode.snrOrNull,
                viaMqtt = thatNode.viaMqtt,
                strings = a11yStrings,
                modemPreset = modemPreset,
                isUnknownUser = thatNode.isUnknownUser,
                badges = badges,
            )
        }

    Card(
        modifier =
        modifier
            .nodeCardGlow(lastHeard = thatNode.lastHeard, isThisNode = isThisNode)
            .fillMaxWidth()
            .pressSpring()
            .semantics(mergeDescendants = true) {
                contentDescription = nodeDescription
                role = Role.Button
            },
        colors = cardColors,
        border = cardBorder,
    ) {
        Column(
            modifier =
            Modifier.clip(CardDefaults.shape)
                .onRightClick(onLongClick)
                .combinedClickable(
                    onClickLabel = stringResource(Res.string.node_list_click_label),
                    onClick = onClick,
                    onLongClickLabel = stringResource(Res.string.node_list_long_click_label),
                    onLongClick = onLongClick,
                )
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            NodeItemHeader(
                thatNode = thatNode,
                isThisNode = isThisNode,
                longName = originalLongName,
                style = style,
                isIgnored = isIgnored,
                isFavorite = isFavorite,
                isMuted = isMuted,
                isUnmessageable = unmessageable,
                connectionState = connectionState,
                deviceType = deviceType,
                contentColor = contentColor,
                neighborCount = neighborCount,
                nodeNum = thatNode.num,
            )

            thatNode.nodeStatus?.let { status ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = MeshtasticIcons.Notes,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.outline,
                    )
                    Text(
                        text = status,
                        style = MaterialTheme.typography.bodyMedium,
                        color = contentColor,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            NodeBatteryPositionRow(
                thatNode = thatNode,
                distance = distance,
                bearingDegrees = bearingDegrees,
                system = system,
                contentColor = contentColor,
            )

            NodeSignalRow(
                thatNode = thatNode,
                isThisNode = isThisNode,
                contentColor = contentColor,
                relayNode = relayNode,
            )

            // The extra line carries the sensors (environment metrics switch) and the optional statistics.
            if (showTelemetry || LocalNodeExtraConfig.current.anyStats) {
                NodeExtraLine(
                    node = thatNode,
                    tempInFahrenheit = tempInFahrenheit,
                    distanceUnits = system,
                    isThisNode = isThisNode,
                    showEnvironment = showTelemetry,
                )
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))

            NodeItemFooter(thatNode = thatNode, contentColor = contentColor, deviceImageName = deviceImageName)
        }
    }
}

@Composable
private fun NodeBatteryPositionRow(
    thatNode: Node,
    distance: String?,
    bearingDegrees: Int?,
    system: MeasurementSystem,
    contentColor: Color,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        val lna = LocalLnaCorrection.current
        val shownBattery = lna.batteryLevel(thatNode.num, thatNode.batteryLevel, thatNode.voltage)
        if ((shownBattery ?: 0) > 0) {
            MaterialBatteryInfo(
                level = shownBattery ?: 0,
                voltage = thatNode.voltage ?: 0f,
                contentColor = contentColor,
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            if (distance != null) {
                DistanceInfo(distance = distance, contentColor = contentColor)
            }
            if (bearingDegrees != null) {
                Icon(
                    imageVector = MeshtasticIcons.MapCompass,
                    contentDescription = "$bearingDegrees°",
                    modifier = Modifier.size(16.dp).rotate(bearingDegrees.toFloat()),
                    tint = contentColor,
                )
            }
            // An unset altitude is no reading, not sea level.
            thatNode.validPosition?.altitude?.let { altitude ->
                ElevationInfo(
                    modifier = Modifier.testTag(NODE_ITEM_ELEVATION_TAG),
                    altitude = altitude,
                    system = system,
                    suffix = stringResource(Res.string.elevation_suffix),
                    contentColor = contentColor,
                )
            }
        }
    }
}

// signalChip is assigned once while the list is built, in the same composition that reads it.
@Suppress("CyclomaticComplexMethod", "LongMethod", "VarsWithoutStateBacking")
@Composable
private fun NodeSignalRow(thatNode: Node, isThisNode: Boolean, contentColor: Color, relayNode: Node? = null) {
    // The signal pill bundles SNR + RSSI + quality into one row. It's wider than a 1/3 grid cell, so it renders on
    // its own line at natural width; the short metrics flow in the grid.
    var signalChip: (@Composable () -> Unit)? = null
    // Ether readings (channel use, air time, noise): icons only on the right of the hops line when there is one,
    // otherwise with short labels (on our own node in the grid, on a direct node on a line of their own).
    val inHopsLine = !isThisNode && thatNode.hopsAway > 0
    val etherItems = etherInlineItems(thatNode, isThisNode, forceIconsOnly = inHopsLine)
    // MT_SW: "same icons" also takes the words off the hops and the channel.
    val iconsOnly = LocalNodeExtraConfig.current.iconsOnly
    val items =
        buildList<@Composable () -> Unit> {
            if (isThisNode) {
                add {
                    IconInfo(
                        icon = MeshtasticIcons.ChannelUtilization,
                        contentDescription = stringResource(Res.string.channel_utilization),
                        label = stringResource(Res.string.channel_utilization),
                        text = MetricFormatter.percent(thatNode.deviceMetrics.channel_utilization ?: 0f),
                        contentColor = contentColor,
                    )
                }
                add {
                    IconInfo(
                        icon = MeshtasticIcons.AirUtilization,
                        contentDescription = stringResource(Res.string.air_utilization),
                        label = stringResource(Res.string.air_utilization),
                        text = MetricFormatter.percent(thatNode.deviceMetrics.air_util_tx ?: 0f),
                        contentColor = contentColor,
                    )
                }
            } else {
                // A relayed node has its hops and channel in the hops line below, not in the grid.
                if (thatNode.hopsAway == 0 && !thatNode.viaMqtt) {
                    val snr = thatNode.snrOrNull
                    val rssi = thatNode.rssiOrNull
                    if (snr != null || rssi != null) {
                        signalChip = {
                            // Full-width row: SNR left, RSSI center, quality right.
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Snr(snr)
                                Rssi(rssi, displayOffset = LocalLnaCorrection.current.localGain)
                                if (snr != null) {
                                    val quality = determineSignalQuality(snr, LocalModemPreset.current)
                                    IconInfo(
                                        icon = vectorResource(quality.icon),
                                        contentDescription = stringResource(Res.string.signal_quality),
                                        contentColor = quality.textColor,
                                        text = stringResource(quality.nameRes),
                                    )
                                }
                            }
                        }
                    }
                }
                if (thatNode.channel > 0 && !inHopsLine) {
                    add { ChannelInfo(channel = thatNode.channel, contentColor = contentColor, showText = !iconsOnly) }
                }
            }
            if (isThisNode) addAll(etherItems)
        }

    val hopsLine: @Composable (Modifier) -> Unit = { lineModifier ->
        HopsChannelLine(thatNode, relayNode, contentColor, iconsOnly, lineModifier)
    }
    if (signalChip != null || inHopsLine || items.isNotEmpty() || etherItems.isNotEmpty()) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            signalChip?.invoke()
            if (inHopsLine) {
                if (etherItems.isNotEmpty()) {
                    HopsEtherRow(left = { hopsLine(Modifier) }, right = etherItems)
                } else {
                    hopsLine(Modifier.fillMaxWidth())
                }
            } else {
                if (items.isNotEmpty()) MetricsGrid(items)
                if (!isThisNode && etherItems.isNotEmpty()) EtherLine(etherItems)
            }
        }
    }
}

/**
 * MT_SW: the hops, the relay plate and the channel on one line. When they do not fit (a narrow phone, a bigger font, a
 * longer language) the words "hops" and "channel" go first and only the icons stay; if even that is too wide, the line
 * wraps, so that nothing is ever squeezed away.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HopsChannelLine(
    node: Node,
    relayNode: Node?,
    contentColor: Color,
    iconsOnly: Boolean,
    modifier: Modifier = Modifier,
) {
    val line: @Composable (Boolean) -> Unit = { words ->
        FlowRow(
            modifier = modifier,
            horizontalArrangement = SpacedOrApart,
            verticalArrangement = Arrangement.spacedBy(10.dp),
            itemVerticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(HOPS_BARS_GAP_DP.dp),
            ) {
                HopsInfo(hops = node.hopsAway, contentColor = contentColor, showLabel = words)
                HopsBars(hops = node.hopsAway, contentColor = contentColor)
                relayNode?.let { relay -> RelayedByLabel(relayNode = relay, color = contentColor) }
            }
            if (node.channel > 0) ChannelInfo(channel = node.channel, contentColor = contentColor, showText = words)
        }
    }
    SubcomposeLayout { constraints ->
        var chosen = subcompose(true) { line(!iconsOnly) }.first()
        if (!iconsOnly && chosen.maxIntrinsicWidth(Constraints.Infinity) > constraints.maxWidth) {
            chosen = subcompose(false) { line(false) }.first()
        }
        val placeable = chosen.measure(constraints)
        layout(placeable.width, placeable.height) { placeable.place(0, 0) }
    }
}

/** Items spread over the whole width of a filled line, and at least [HOPS_CHANNEL_GAP_DP] apart in any line. */
private val SpacedOrApart =
    object : Arrangement.Horizontal {
        override val spacing = HOPS_CHANNEL_GAP_DP.dp

        override fun Density.arrange(
            totalSize: Int,
            sizes: IntArray,
            layoutDirection: LayoutDirection,
            outPositions: IntArray,
        ) = with(Arrangement.SpaceBetween) { arrange(totalSize, sizes, layoutDirection, outPositions) }
    }

/** The humidity to show on a node tile: [relativeHumidity] if reported, else [co2Humidity], never NaN or missing. */
internal fun reportedHumidity(relativeHumidity: Float?, co2Humidity: Float? = null): Float? =
    relativeHumidity?.takeIf { !it.isNaN() } ?: co2Humidity?.takeIf { !it.isNaN() }

@Suppress("LongMethod", "CyclomaticComplexMethod")
private fun gatherSensors(node: Node, tempInFahrenheit: Boolean, contentColor: Color): List<@Composable () -> Unit> {
    val items = mutableListOf<@Composable () -> Unit>()
    val env = node.environmentMetrics
    val aq = node.airQualityMetrics
    val pax = node.paxcounter

    if (pax.ble != 0 || pax.wifi != 0) {
        items.add { PaxcountInfo(pax = "B:${pax.ble} W:${pax.wifi}", contentColor = contentColor) }
    }

    // Temperature carries presence, so `null` already means "no sensor" — testing against 0 hid an ordinary 0 °C
    // reading, which the temperature chart plots. Prefer the environment sensor, then the SCD4x CO₂ sensor's own.
    (env.temperature ?: aq.co2_temperature)?.let { temperature ->
        val temp = MetricFormatter.temperature(temperature, tempInFahrenheit)
        items.add { TemperatureInfo(temp = temp, contentColor = contentColor) }
    }

    // A reported 0% RH is a reading, like the humidity chart; only a missing (null) or NaN value is hidden. The
    // environment sensor wins, then the SCD4x CO₂ sensor's own.
    reportedHumidity(env.relative_humidity, aq.co2_humidity)?.let { humidity ->
        items.add { HumidityInfo(humidity = MetricFormatter.humidity(humidity), contentColor = contentColor) }
    }

    if ((env.barometric_pressure ?: 0f) != 0f) {
        items.add {
            PressureInfo(
                pressure = MetricFormatter.pressure(env.barometric_pressure ?: 0f),
                contentColor = contentColor,
            )
        }
    }
    // Soil temperature, moisture, voltage and current all carry presence: `null` is "no sensor", 0 is a real reading.
    env.soil_temperature?.let { soilTemperature ->
        val temp = MetricFormatter.temperature(soilTemperature, tempInFahrenheit)
        items.add { SoilTemperatureInfo(temp = temp, contentColor = contentColor) }
    }
    // Range-checked to match Node.getTelemetryStrings — a sensor fault reporting 101% is not a reading.
    val soilMoistureRange = 0..100
    env.soil_moisture
        ?.takeIf { it in soilMoistureRange }
        ?.let { soilMoisture ->
            items.add {
                SoilMoistureInfo(moisture = MetricFormatter.percent(soilMoisture), contentColor = contentColor)
            }
        }
    env.voltage?.let { voltage ->
        items.add {
            PowerInfo(
                value = MetricFormatter.voltage(voltage),
                label = stringResource(Res.string.voltage),
                contentColor = contentColor,
            )
        }
    }
    env.current?.let { current ->
        items.add {
            PowerInfo(
                value = MetricFormatter.current(LocalLnaCorrection.current.current(node.num, current)),
                label = stringResource(Res.string.current),
                contentColor = contentColor,
            )
        }
    }
    if ((env.iaq ?: 0) != 0) {
        items.add { AirQualityInfo(iaq = "${env.iaq}", contentColor = contentColor) }
    }

    return items
}

/** The hops line: hops (and the relay) from the left, the ether icons from the right; wraps only if they do not fit. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HopsEtherRow(left: @Composable () -> Unit, right: List<@Composable () -> Unit>) {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        left()
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            right.forEach { item -> item() }
        }
    }
}

/** The ether readings of a direct node on a line of their own, spread over the full width like the signal row above. */
@Composable
private fun EtherLine(items: List<@Composable () -> Unit>) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        items.forEach { item -> item() }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MetricsGrid(items: List<@Composable () -> Unit>) {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        maxItemsInEachRow = GRID_COLUMNS,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        val remainder = items.size % GRID_COLUMNS
        items.forEachIndexed { index, item ->
            val columnIndex = index % GRID_COLUMNS
            val alignment =
                when (columnIndex) {
                    GRID_COLUMNS - 1 -> Alignment.CenterEnd
                    0 -> Alignment.CenterStart
                    else -> Alignment.Center
                }
            Box(Modifier.weight(1f), contentAlignment = alignment) { item() }
        }
        if (remainder != 0) {
            repeat(GRID_COLUMNS - remainder) { Spacer(Modifier.weight(1f)) }
        }
    }
}

/**
 * [LastHeardInfo] tinted StatusGreen when [online] — the "online" affordance — rendered plain otherwise. Shared by the
 * complete and compact node rows.
 *
 * When [heardOnCurrentLora] is false the radio has not heard this node on the LoRa configuration it is using now, so it
 * cannot be reached from here. That is a different claim from "offline" and takes precedence: an online node can still
 * be unreachable, and the online tint would say the opposite. Callers pass Node.isUnheardOnCurrentLora inverted, not
 * the raw flag, so MQTT-only nodes are not presented as unreachable.
 */
@Composable
internal fun StatusAwareLastHeard(
    lastHeard: Int,
    online: Boolean,
    contentColor: Color,
    relative: Boolean = true,
    heardOnCurrentLora: Boolean = true,
) {
    if (!heardOnCurrentLora) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            Icon(
                imageVector = MeshtasticIcons.SignalOff,
                contentDescription = stringResource(Res.string.node_not_heard_on_current_lora),
                tint = MaterialTheme.colorScheme.StatusOrange,
                modifier = Modifier.size(14.dp),
            )
            LastHeardInfo(
                lastHeard = lastHeard,
                showLabel = false,
                relative = relative,
                contentColor = MaterialTheme.colorScheme.StatusOrangeText,
            )
        }
        return
    }
    LastHeardInfo(
        lastHeard = lastHeard,
        showLabel = false,
        relative = relative,
        contentColor = if (online) MaterialTheme.colorScheme.StatusOnline else contentColor,
    )
}

/**
 * The node's one security indicator (design#149) — verification state on 2.8, the PKI locks below it, always
 * status-colored. [isThisNode] marks the connected radio, which reads as verified.
 */
@Composable
fun NodeSecurityIcons(
    thatNode: Node,
    modifier: Modifier = Modifier,
    iconSize: Dp = 20.dp,
    isThisNode: Boolean = false,
) {
    // iconSize sizes the glyph, not the button: sizing the IconButton would shrink the touch target below 44dp.
    NodeSecurityIcon(node = thatNode, modifier = modifier, iconSize = iconSize, isOwnNode = isThisNode)
}

@Composable
private fun NodeItemHeader(
    thatNode: Node,
    isThisNode: Boolean,
    longName: String,
    style: FontStyle,
    isIgnored: Boolean,
    isFavorite: Boolean,
    isMuted: Boolean,
    isUnmessageable: Boolean,
    connectionState: ConnectionState,
    deviceType: DeviceType?,
    contentColor: Color,
    neighborCount: Int?,
    nodeNum: Int,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        NodeChip(node = thatNode)
        NodeSecurityIcons(thatNode, isThisNode = isThisNode)

        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = longName,
                    style = MaterialTheme.typography.titleMediumEmphasized.copy(fontStyle = style),
                    textDecoration = TextDecoration.LineThrough.takeIf { isIgnored },
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                TransportIcon(
                    transport = thatNode.lastTransport,
                    viaMqtt = thatNode.viaMqtt,
                    modifier = Modifier.size(16.dp),
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                StatusAwareLastHeard(
                    lastHeard = thatNode.lastHeard,
                    online = thatNode.isOnline,
                    contentColor = contentColor,
                    heardOnCurrentLora = isThisNode || !thatNode.isUnheardOnCurrentLora,
                )
                thatNode.deviceMetrics.uptime_seconds
                    ?.takeIf { it > 0 }
                    ?.let { uptime ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp),
                        ) {
                            Icon(
                                imageVector = rememberRefreshIcon(),
                                contentDescription = null,
                                modifier = Modifier.size(12.dp),
                                tint = contentColor,
                            )
                            Text(
                                text = formatDuration(uptime.toLong()),
                                style = MaterialTheme.typography.labelSmall,
                                color = contentColor,
                            )
                        }
                    }
                // The neighbour badge sits in the middle of the free space between the time and the status icons.
                if (neighborCount != null && LocalNodeExtraConfig.current.neighbors) {
                    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                        val onNeighborsClick = LocalNeighborsClick.current
                        NeighborCountBadge(
                            count = neighborCount,
                            iconSize = 22.dp,
                            onClick = onNeighborsClick?.let { click -> { click(nodeNum) } },
                        )
                    }
                }
            }
        }

        Box {
            NodeStatusIcons(
                isThisNode = isThisNode,
                isFavorite = isFavorite,
                isMuted = isMuted,
                isUnmessageable = isUnmessageable,
                connectionState = connectionState,
                deviceType = deviceType,
                contentColor = contentColor,
                isUnknownUser = thatNode.isUnknownUser,
                nodeNum = nodeNum,
                lastHeardSeconds = thatNode.lastHeard,
            )
        }
    }
}

@Composable
private fun NodeItemFooter(thatNode: Node, contentColor: Color, deviceImageName: String?) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        HardwareInfo(
            hwModel = thatNode.user.hw_model.name,
            deviceImageName = deviceImageName,
            contentColor = contentColor,
        )
        RoleInfo(role = thatNode.user.role, contentColor = contentColor)
        NodeIdInfo(id = thatNode.user.id.ifEmpty { "???" }, contentColor = contentColor)
    }
}

private const val CARD_PERCENT = 100f
private const val MIN_CARD_ALPHA = 0.12f

private const val RELAY_MARK = "\u0001"

/**
 * MT_SW: "Via" (the device the last packet came through) with the relaying device drawn as a small plate in its own
 * colour and with its short name (instead of plain text that blends into the line). The words around the name come from
 * the same translated text as before, so every language keeps its own word order.
 */
@Composable
fun RelayedByLabel(relayNode: Node, color: Color, modifier: Modifier = Modifier) {
    val parts = stringResource(Res.string.node_relay_via, RELAY_MARK).split(RELAY_MARK, limit = 2)
    val before = parts.getOrNull(0).orEmpty().trim()
    val after = parts.getOrNull(1).orEmpty().trim()
    val grey = secondaryContentColor(color)
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(RELAY_GAP_DP.dp),
    ) {
        if (before.isNotEmpty()) Text(text = before, style = MaterialTheme.typography.labelSmall, color = grey)
        LinkedNodeChip(node = relayNode, compact = true, fromRelayByte = true)
        if (after.isNotEmpty()) Text(text = after, style = MaterialTheme.typography.labelSmall, color = grey)
    }
}

private const val RELAY_GAP_DP = 4
private const val HOPS_BARS_GAP_DP = 4
private const val HOPS_CHANNEL_GAP_DP = 14
