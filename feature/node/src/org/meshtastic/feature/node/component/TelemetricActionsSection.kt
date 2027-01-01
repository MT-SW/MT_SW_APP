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
package org.meshtastic.feature.node.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.meshtastic.core.common.util.MeasurementSystem
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.TelemetryType
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.hint_request_now
import org.meshtastic.core.resources.hint_saved_history
import org.meshtastic.core.resources.ic_air
import org.meshtastic.core.resources.ic_person
import org.meshtastic.core.resources.ic_thermostat
import org.meshtastic.core.resources.ic_water_drop
import org.meshtastic.core.resources.request_air_quality_metrics
import org.meshtastic.core.resources.request_channel_tooltip_hint
import org.meshtastic.core.resources.request_on_channel
import org.meshtastic.core.resources.soil_water_metrics
import org.meshtastic.core.resources.telemetry
import org.meshtastic.core.resources.userinfo
import org.meshtastic.core.ui.component.ExpandMotion
import org.meshtastic.core.ui.component.FilledTonalIconButton
import org.meshtastic.core.ui.component.HintBubble
import org.meshtastic.core.ui.component.LabelTooltipIcon
import org.meshtastic.core.ui.component.TooltipBox
import org.meshtastic.core.ui.component.rowSlots
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Refresh
import org.meshtastic.feature.node.model.LogsType
import org.meshtastic.feature.node.model.NodeDetailAction
import org.meshtastic.feature.node.model.SecondaryChannel
import org.meshtastic.proto.Telemetry

/** The place one button of a row takes: its touch area. */
private val ACTION_SLOT = 48.dp

private data class TelemetricFeature(
    val titleRes: StringResource,
    val icon: DrawableResource,
    val requestAction: ((Node) -> NodeMenuAction)?,
    val channelRequestAction: ((Node, Int) -> NodeMenuAction)? = null,
    val logsType: LogsType? = null,
    val isVisible: (Node) -> Boolean = { true },
    val cooldownTimestamp: Long? = null,
    val cooldownDuration: Long = COOL_DOWN_TIME_MS,
    val content: @Composable ((Node, (NodeDetailAction) -> Unit) -> Unit)? = null,
    val hasContent: (Node) -> Boolean = { false },
)

@Composable
internal fun TelemetricActionsSection(
    node: Node,
    ourNode: Node?,
    availableLogs: Set<LogsType>,
    lastTracerouteTime: Long?,
    lastRequestNeighborsTime: Long?,
    displayUnits: MeasurementSystem,
    isFahrenheit: Boolean,
    onAction: (NodeDetailAction) -> Unit,
    isLocal: Boolean = false,
    airQualityHistory: List<Telemetry> = emptyList(),
    canRequestNeighborInfo: Boolean = false,
    secondaryChannels: List<SecondaryChannel> = emptyList(),
) {
    val features =
        rememberTelemetricFeatures(
            node,
            ourNode,
            lastTracerouteTime,
            lastRequestNeighborsTime,
            displayUnits,
            isFahrenheit,
            isLocal,
            airQualityHistory,
            canRequestNeighborInfo,
        )

    SectionCard(title = Res.string.telemetry) {
        features
            .filter { feature ->
                feature.isVisible(node) || (feature.logsType != null && availableLogs.contains(feature.logsType))
            }
            .forEachIndexed { index, feature ->
                // Keyed by the row's own title: rows appear above the position row as the logs are found, and without
                // a key they shift it down a slot, which tears down and rebuilds its map each time.
                key(feature.titleRes) {
                    if (index > 0) {
                        SectionDivider()
                    }
                    FeatureRow(
                        node = node,
                        feature = feature,
                        hasLogs = feature.logsType != null && availableLogs.contains(feature.logsType),
                        secondaryChannels = secondaryChannels,
                        onAction = onAction,
                    )
                }
            }
    }
}

@Suppress("LongMethod")
@Composable
private fun rememberTelemetricFeatures(
    node: Node,
    ourNode: Node?,
    lastTracerouteTime: Long?,
    lastRequestNeighborsTime: Long?,
    displayUnits: MeasurementSystem,
    isFahrenheit: Boolean,
    isLocal: Boolean,
    airQualityHistory: List<Telemetry>,
    canRequestNeighborInfo: Boolean,
): List<TelemetricFeature> = remember(
    node,
    ourNode,
    lastTracerouteTime,
    lastRequestNeighborsTime,
    displayUnits,
    isFahrenheit,
    isLocal,
    airQualityHistory,
    canRequestNeighborInfo,
) {
    listOf(
        TelemetricFeature(
            titleRes = Res.string.userinfo,
            icon = Res.drawable.ic_person,
            requestAction = { NodeMenuAction.RequestUserInfo(it) },
            channelRequestAction = { n, ch -> NodeMenuAction.RequestUserInfo(n, ch) },
            isVisible = { !isLocal },
        ),
        TelemetricFeature(
            titleRes = LogsType.TRACEROUTE.titleRes,
            icon = LogsType.TRACEROUTE.icon,
            requestAction = if (isLocal) null else { n -> NodeMenuAction.TraceRoute(n) },
            channelRequestAction = if (isLocal) null else { n, ch -> NodeMenuAction.TraceRoute(n, ch) },
            logsType = LogsType.TRACEROUTE,
            cooldownTimestamp = lastTracerouteTime,
            isVisible = { !isLocal },
        ),
        TelemetricFeature(
            titleRes = LogsType.NEIGHBOR_INFO.titleRes,
            icon = LogsType.NEIGHBOR_INFO.icon,
            requestAction = if (canRequestNeighborInfo) { n -> NodeMenuAction.RequestNeighborInfo(n) } else null,
            logsType = LogsType.NEIGHBOR_INFO,
            isVisible = { canRequestNeighborInfo },
            cooldownTimestamp = lastRequestNeighborsTime,
            cooldownDuration = REQUEST_NEIGHBORS_COOL_DOWN_TIME_MS,
        ),
        TelemetricFeature(
            titleRes = LogsType.SIGNAL.titleRes,
            icon = LogsType.SIGNAL.icon,
            requestAction = { NodeMenuAction.RequestTelemetry(it, TelemetryType.LOCAL_STATS) },
            logsType = LogsType.SIGNAL,
        ),
        TelemetricFeature(
            titleRes = LogsType.DEVICE.titleRes,
            icon = LogsType.DEVICE.icon,
            requestAction = { NodeMenuAction.RequestTelemetry(it, TelemetryType.DEVICE) },
            logsType = LogsType.DEVICE,
        ),
        TelemetricFeature(
            titleRes = LogsType.ENVIRONMENT.titleRes,
            icon = Res.drawable.ic_thermostat,
            requestAction = { NodeMenuAction.RequestTelemetry(it, TelemetryType.ENVIRONMENT) },
            logsType = LogsType.ENVIRONMENT,
            content = { node, _ -> EnvironmentMetrics(node, displayUnits, isFahrenheit) },
            hasContent = { it.hasEnvironmentMetrics },
        ),
        TelemetricFeature(
            titleRes = Res.string.request_air_quality_metrics,
            icon = Res.drawable.ic_air,
            requestAction = { NodeMenuAction.RequestTelemetry(it, TelemetryType.AIR_QUALITY) },
            logsType = LogsType.AIR_QUALITY,
            content = { node, _ -> AirQualityInfoCards(node, airQualityHistory, isFahrenheit) },
            hasContent = { it.hasAirQualityMetrics },
        ),
        // Soil-water telemetry has no log screen and no on-demand request yet, so the row is cards only and appears
        // only once the node has reported some.
        TelemetricFeature(
            titleRes = Res.string.soil_water_metrics,
            icon = Res.drawable.ic_water_drop,
            requestAction = null,
            isVisible = { it.hasSoilWaterMetrics },
            content = { node, _ -> SoilWaterMetrics(node) },
            hasContent = { it.hasSoilWaterMetrics },
        ),
        TelemetricFeature(
            titleRes = LogsType.POWER.titleRes,
            icon = LogsType.POWER.icon,
            requestAction = { NodeMenuAction.RequestTelemetry(it, TelemetryType.POWER) },
            logsType = LogsType.POWER,
            content = { node, _ -> PowerMetrics(node) },
            hasContent = { it.hasPowerMetrics },
        ),
        TelemetricFeature(
            titleRes = LogsType.HOST.titleRes,
            icon = LogsType.HOST.icon,
            requestAction = { NodeMenuAction.RequestTelemetry(it, TelemetryType.HOST) },
            logsType = LogsType.HOST,
        ),
        TelemetricFeature(
            titleRes = LogsType.PAX.titleRes,
            icon = LogsType.PAX.icon,
            requestAction = { NodeMenuAction.RequestTelemetry(it, TelemetryType.PAX) },
            logsType = LogsType.PAX,
        ),
        TelemetricFeature(
            titleRes = LogsType.POSITIONS.titleRes,
            icon = LogsType.POSITIONS.icon,
            requestAction = if (isLocal) null else { n -> NodeMenuAction.RequestPosition(n) },
            channelRequestAction = if (isLocal) null else { n, ch -> NodeMenuAction.RequestPosition(n, ch) },
            logsType = LogsType.POSITIONS,
            content = { node, action -> PositionInlineContent(node, ourNode, displayUnits, action) },
            hasContent = { it.latitude != 0.0 || it.longitude != 0.0 },
        ),
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Suppress("LongMethod")
@Composable
private fun FeatureRow(
    node: Node,
    feature: TelemetricFeature,
    hasLogs: Boolean,
    secondaryChannels: List<SecondaryChannel>,
    onAction: (NodeDetailAction) -> Unit,
) {
    val showContent = feature.content != null && feature.hasContent(node)
    val description = stringResource(feature.titleRes)
    val logsDescription = stringResource(Res.string.hint_saved_history, description)
    val requestDescription = stringResource(Res.string.hint_request_now, description)

    Column {
        val slots =
            rowSlots(
                control = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // MT_SW: each button has its own place, empty or not, so they stand in two straight
                        // columns down the card.
                        Box(modifier = Modifier.size(ACTION_SLOT), contentAlignment = Alignment.Center) {
                            androidx.compose.animation.AnimatedVisibility(visible = hasLogs) {
                                TooltipBox(
                                    positionProvider =
                                    TooltipDefaults.rememberTooltipPositionProvider(TooltipAnchorPosition.Above),
                                    tooltip = { HintBubble(logsDescription) },
                                    state = rememberTooltipState(),
                                ) {
                                    FilledTonalIconButton(
                                        onClick = {
                                            feature.logsType?.let {
                                                onAction(NodeDetailAction.Navigate(it.routeFactory(node.num)))
                                            }
                                        },
                                    ) {
                                        Icon(
                                            imageVector = vectorResource(feature.logsType?.icon ?: feature.icon),
                                            modifier = Modifier.size(24.dp),
                                            contentDescription = logsDescription,
                                            tint = MaterialTheme.colorScheme.primary,
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Box(modifier = Modifier.size(ACTION_SLOT), contentAlignment = Alignment.Center) {
                            if (feature.requestAction != null) {
                                RequestButton(
                                    node = node,
                                    feature = feature,
                                    requestDescription = requestDescription,
                                    secondaryChannels = secondaryChannels,
                                    onAction = onAction,
                                )
                            }
                        }
                    }
                },
                icon = {
                    Icon(
                        imageVector = vectorResource(feature.icon),
                        contentDescription = null,
                        // MT_SW: one size for every row; the position pin is drawn larger and pushed its title aside.
                        modifier = Modifier.size(24.dp),
                        tint = MaterialTheme.colorScheme.primary,
                    )
                },
            )
        ListItem(
            colors = ListItemDefaults.colors(containerColor = Color.Transparent),
            leadingContent = slots.leading,
            content = {
                Text(
                    text = stringResource(feature.titleRes),
                    style = MaterialTheme.typography.bodyLargeEmphasized,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            },
            trailingContent = slots.trailing,
        )

        ExpandMotion(visible = showContent) {
            // MT_SW: centred and as wide as the card (the minimap and its buttons), not indented under the row's icon.
            Column(modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 12.dp)) {
                feature.content?.invoke(node, onAction)
            }
        }
    }
}

/**
 * The refresh button of a row. With secondary channels a long press (or right click) asks on a chosen channel; the hint
 * then shows only under the mouse, so that the long press reaches the button.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RequestButton(
    node: Node,
    feature: TelemetricFeature,
    requestDescription: String,
    secondaryChannels: List<SecondaryChannel>,
    onAction: (NodeDetailAction) -> Unit,
) {
    val requestAction = feature.requestAction ?: return
    val onClick = { onAction(NodeDetailAction.HandleNodeMenuAction(requestAction(node))) }
    val channelAction = feature.channelRequestAction
    if (channelAction == null || secondaryChannels.isEmpty()) {
        TooltipBox(
            positionProvider = TooltipDefaults.rememberTooltipPositionProvider(TooltipAnchorPosition.Above),
            tooltip = { HintBubble(requestDescription) },
            state = rememberTooltipState(),
        ) {
            CooldownOutlinedIconButton(
                onClick = onClick,
                label = requestDescription,
                cooldownTimestamp = feature.cooldownTimestamp,
                cooldownDuration = feature.cooldownDuration,
            ) {
                Icon(
                    imageVector = MeshtasticIcons.Refresh,
                    contentDescription = requestDescription,
                    tint = MaterialTheme.colorScheme.primary,
                )
            }
        }
        return
    }
    var channelMenuExpanded by remember { mutableStateOf(false) }
    Box {
        CooldownOutlinedIconButton(
            onClick = onClick,
            label = requestDescription,
            cooldownTimestamp = feature.cooldownTimestamp,
            cooldownDuration = feature.cooldownDuration,
            onLongClick = { channelMenuExpanded = true },
            onLongClickLabel = stringResource(Res.string.request_on_channel),
        ) {
            LabelTooltipIcon(
                imageVector = MeshtasticIcons.Refresh,
                text = requestDescription,
                tint = MaterialTheme.colorScheme.primary,
                tooltipText = stringResource(Res.string.request_channel_tooltip_hint, requestDescription),
                hoverOnly = true,
            )
        }
        RequestChannelDropdownMenu(
            expanded = channelMenuExpanded,
            secondaryChannels = secondaryChannels,
            onSelectChannel = { onAction(NodeDetailAction.HandleNodeMenuAction(channelAction(node, it))) },
            onDismiss = { channelMenuExpanded = false },
        )
    }
}
