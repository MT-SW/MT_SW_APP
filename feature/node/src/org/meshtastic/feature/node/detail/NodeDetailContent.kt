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
@file:Suppress("LongMethod")

package org.meshtastic.feature.node.detail

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.FirmwareRelease
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.loading
import org.meshtastic.core.ui.component.FloatingBarUnderlap
import org.meshtastic.core.ui.component.LocalCardGroup
import org.meshtastic.core.ui.component.LocalFloatingBarInset
import org.meshtastic.core.ui.component.MOTION_APPEAR_MS
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.ScrollbarLazyColumn
import org.meshtastic.core.ui.component.motionSpec
import org.meshtastic.core.ui.component.rememberScreenSettled
import org.meshtastic.feature.node.component.ActiveAlertSection
import org.meshtastic.feature.node.component.AdministrationSection
import org.meshtastic.feature.node.component.AvailabilityHistorySection
import org.meshtastic.feature.node.component.DeviceActions
import org.meshtastic.feature.node.component.DeviceLinksSection
import org.meshtastic.feature.node.component.DisplayNameSection
import org.meshtastic.feature.node.component.NodeDetailsSection
import org.meshtastic.feature.node.component.NodeMenuAction
import org.meshtastic.feature.node.component.NotesSection
import org.meshtastic.feature.node.component.SilenceAlertSection
import org.meshtastic.feature.node.model.NodeDetailAction

/**
 * Shared content composable for node details, usable from both Android and Desktop.
 *
 * Renders a [Crossfade] between a loading spinner and the full [NodeDetailList] when the node is present. This
 * composable contains no Android-specific APIs — overlays (compass, bottom sheets, permission launchers) are handled by
 * the platform-specific screen wrapper.
 */
@Composable
fun NodeDetailContent(
    uiState: NodeDetailUiState,
    onAction: (NodeDetailAction) -> Unit,
    onFirmwareSelect: (FirmwareRelease) -> Unit,
    onSaveNotes: (Int, String) -> Unit,
    onSaveDisplayName: (Int, String) -> Unit,
    modifier: Modifier = Modifier,
    listState: LazyListState = rememberLazyListState(),
    trackedInLiveUpdate: Boolean? = null,
) {
    Crossfade(targetState = uiState.node != null, label = "NodeDetailContent", modifier = modifier) { isNodePresent ->
        if (isNodePresent && uiState.node != null) {
            // The cards of the node's details follow their own look (see the look of the elements).
            CompositionLocalProvider(LocalCardGroup provides UiOptions.GROUP_DETAILS) {
                NodeDetailList(
                    node = uiState.node,
                    ourNode = uiState.ourNode,
                    uiState = uiState,
                    listState = listState,
                    onAction = onAction,
                    onFirmwareSelect = onFirmwareSelect,
                    onSaveNotes = onSaveNotes,
                    onSaveDisplayName = onSaveDisplayName,
                    trackedInLiveUpdate = trackedInLiveUpdate,
                )
            }
        } else {
            val loadingDescription = stringResource(Res.string.loading)
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                ProgressSpinner(modifier = Modifier.semantics { contentDescription = loadingDescription })
            }
        }
    }
}

/**
 * Scrollable list of node detail sections: identity, device actions (including telemetry and position), hardware
 * details, notes, and administration.
 */
@Composable
fun NodeDetailList(
    node: Node,
    ourNode: Node?,
    uiState: NodeDetailUiState,
    listState: LazyListState,
    onAction: (NodeDetailAction) -> Unit,
    onFirmwareSelect: (FirmwareRelease) -> Unit,
    onSaveNotes: (Int, String) -> Unit,
    onSaveDisplayName: (Int, String) -> Unit,
    modifier: Modifier = Modifier,
    trackedInLiveUpdate: Boolean? = null,
) {
    // The details run under the floating bar (it shows through), so the list ends with the height of the bar.
    FloatingBarUnderlap()
    // The heavy cards (readings, charts, administration) are drawn only when the screen has slid in, and then grow in
    // gently; until then a plain space of about their height keeps the list from jumping.
    val settled = rememberScreenSettled(DETAILS_SHOWN_AT)
    // The cards that wait for the screen come in from nothing, all together and only once (not again while scrolling).
    val appear by animateFloatAsState(if (settled) 1f else 0f, motionSpec(MOTION_APPEAR_MS), label = "details")
    val appearing = Modifier.graphicsLayer { alpha = appear }
    Box(modifier = modifier.fillMaxSize()) {
        ScrollbarLazyColumn(
            modifier = Modifier.fillMaxSize(),
            state = listState,
            contentPadding =
            PaddingValues(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 16.dp + LocalFloatingBarInset.current),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            item {
                NodeDetailsSection(
                    node = node,
                    deviceHardware = uiState.metricsState.deviceHardware,
                    reportedTarget = uiState.metricsState.reportedTarget,
                    relayNodeName = uiState.relayNodeName,
                    isLocal = uiState.metricsState.isLocal,
                    onRequestUserInfo = {
                        onAction(NodeDetailAction.HandleNodeMenuAction(NodeMenuAction.RequestUserInfo(node)))
                    },
                    hasDeviceModel = uiState.metricsState.hasDeviceModel,
                    onOpenDeviceModel = { onAction(NodeDetailAction.OpenDeviceModel(it)) },
                )
            }
            if (uiState.metricsState.deviceLinks.isNotEmpty()) {
                item { DeviceLinksSection(links = uiState.metricsState.deviceLinks) }
            }
            item {
                if (!settled) {
                    Spacer(Modifier.height(DEVICE_ACTIONS_PLACEHOLDER_DP.dp))
                    return@item
                }
                Box(appearing) {
                    DeviceActions(
                        node = node,
                        ourNode = ourNode,
                        lastTracerouteTime = uiState.lastTracerouteTime,
                        lastRequestNeighborsTime = uiState.lastRequestNeighborsTime,
                        canRequestNeighborInfo = uiState.metricsState.canRequestNeighborInfo,
                        availableLogs = uiState.availableLogs,
                        onAction = onAction,
                        displayUnits = uiState.metricsState.displayUnits,
                        isFahrenheit = uiState.metricsState.isFahrenheit,
                        isLocal = uiState.metricsState.isLocal,
                        hasConversation = uiState.hasConversation,
                        airQualityHistory = uiState.metricsState.airQualityMetrics,
                        trackedInLiveUpdate = trackedInLiveUpdate,
                    )
                }
            }
            if (!settled) return@ScrollbarLazyColumn
            item { Column(appearing) { DisplayNameSection(node = node, onSaveDisplayName = onSaveDisplayName) } }
            item { Column(appearing) { NotesSection(node = node, onSaveNotes = onSaveNotes) } }
            // Our own node is always "heard", so the alert makes sense only for the other nodes.
            if (!uiState.metricsState.isLocal) {
                item { Column(appearing) { SilenceAlertSection(nodeNum = node.num) } }
                item { Column(appearing) { ActiveAlertSection(nodeNum = node.num) } }
                item { Column(appearing) { AvailabilityHistorySection(nodeNum = node.num) } }
            }
            if (!uiState.metricsState.isManaged) {
                item {
                    Column(appearing) {
                        AdministrationSection(
                            node = node,
                            metricsState = uiState.metricsState,
                            onAction = onAction,
                            onFirmwareSelect = onFirmwareSelect,
                            sessionStatus = uiState.sessionStatus,
                            isEnsuringSession = uiState.isEnsuringSession,
                            gpioPins = uiState.gpioPins,
                            gpioAdminSupported = uiState.gpioAdminSupported,
                            remoteAdminKnown = uiState.remoteAdminKnown,
                        )
                    }
                }
            }
        }
    }
}

/** About the height of the node's cards of readings and actions, held as an empty space while the screen slides in. */
private const val DEVICE_ACTIONS_PLACEHOLDER_DP = 520

/** The part of the screen's entrance after which the rest of the cards starts to show. */
private const val DETAILS_SHOWN_AT = 0.5f
