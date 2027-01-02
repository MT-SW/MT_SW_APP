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

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import co.touchlab.kermit.Logger
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.model.DeviceVersion
import org.meshtastic.core.model.FirmwareRelease
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.asDeviceVersion
import org.meshtastic.core.model.effectiveLongName
import org.meshtastic.core.model.shortFirmwareVersion
import org.meshtastic.core.navigation.NodeDetailRoute
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.administration
import org.meshtastic.core.resources.close
import org.meshtastic.core.resources.connect_radio_for_remote_admin
import org.meshtastic.core.resources.establishing_session
import org.meshtastic.core.resources.firmware
import org.meshtastic.core.resources.firmware_edition
import org.meshtastic.core.resources.gpio
import org.meshtastic.core.resources.gpio_help_text
import org.meshtastic.core.resources.gpio_help_title
import org.meshtastic.core.resources.ic_terminal
import org.meshtastic.core.resources.installed_firmware_version
import org.meshtastic.core.resources.latest_alpha_firmware
import org.meshtastic.core.resources.latest_stable_firmware
import org.meshtastic.core.resources.on_demand_log_title
import org.meshtastic.core.resources.refresh_metadata
import org.meshtastic.core.resources.remote_admin
import org.meshtastic.core.resources.remote_lists_open
import org.meshtastic.core.resources.remote_lists_open_description
import org.meshtastic.core.resources.remote_shell_open
import org.meshtastic.core.resources.remote_shell_open_description
import org.meshtastic.core.resources.session_active
import org.meshtastic.core.resources.session_refresh_required
import org.meshtastic.core.ui.component.AssistChip
import org.meshtastic.core.ui.component.ExpandMotion
import org.meshtastic.core.ui.component.IndeterminateProgressLine
import org.meshtastic.core.ui.component.ListItem
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.ModalBottomSheet
import org.meshtastic.core.ui.component.ScrollWithBar
import org.meshtastic.core.ui.icon.ForkLeft
import org.meshtastic.core.ui.icon.Icecream
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.Info
import org.meshtastic.core.ui.icon.Memory
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.RemoteContacts
import org.meshtastic.core.ui.icon.Settings
import org.meshtastic.core.ui.theme.StatusColors.StatusGreen
import org.meshtastic.core.ui.theme.StatusColors.StatusOrange
import org.meshtastic.core.ui.theme.StatusColors.StatusRed
import org.meshtastic.core.ui.theme.StatusColors.StatusYellow
import org.meshtastic.feature.node.di.FeatureNodeCommonMainMtswAccessors
import org.meshtastic.feature.node.model.MetricsState
import org.meshtastic.feature.node.model.NodeDetailAction
import org.meshtastic.proto.FirmwareEdition
import org.meshtastic.proto.HardwareModel
import org.meshtastic.proto.RemoteHardwarePin
import org.meshtastic.sdk.AdminSessionStatus

@Composable
fun AdministrationSection(
    node: Node,
    metricsState: MetricsState,
    onAction: (NodeDetailAction) -> Unit,
    onFirmwareSelect: (FirmwareRelease) -> Unit,
    sessionStatus: AdminSessionStatus,
    isEnsuringSession: Boolean,
    modifier: Modifier = Modifier,
    gpioPins: List<RemoteHardwarePin>? = null,
    gpioAdminSupported: Boolean = false,
    remoteAdminKnown: Boolean = false,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(24.dp)) {
        SectionCard(
            title = Res.string.administration,
            titleTrailing =
            if (metricsState.isLocal) {
                null
            } else {
                { SessionChip(node.num, sessionStatus, isEnsuringSession, onAction) }
            },
        ) {
            Column {
                // Local nodes don't need a session — they short-circuit straight to the settings screen.
                if (metricsState.isLocal) {
                    ListItem(
                        text = stringResource(Res.string.remote_admin),
                        leadingIcon = MeshtasticIcons.Settings,
                        onClick = { onAction(NodeDetailAction.OpenRemoteAdmin(node.num)) },
                    )
                } else {
                    RemoteAdminListItem(
                        nodeNum = node.num,
                        sessionStatus = sessionStatus,
                        isEnsuringSession = isEnsuringSession,
                        onAction = onAction,
                    )

                    // The node gates the shell on the same admin_key list as remote admin, so the row
                    // establishes that session first, as the remote-admin row does. Only meshtasticd builds the
                    // module, and the firmware advertises it nowhere else. A node not yet asked for its metadata
                    // still gets the row: the tap's session check fetches it, and an older node says so on OPEN.
                    val firmwareKnown = !node.metadata?.firmware_version.isNullOrEmpty()
                    val offersShell = !firmwareKnown || node.capabilities.supportsRemoteShell
                    if (node.user.hw_model == HardwareModel.PORTDUINO && offersShell) {
                        SectionDivider()

                        ListItem(
                            text = stringResource(Res.string.remote_shell_open),
                            leadingIcon = vectorResource(Res.drawable.ic_terminal),
                            supportingText = stringResource(Res.string.remote_shell_open_description),
                            enabled = !isEnsuringSession,
                            onClick = { onAction(NodeDetailAction.OpenRemoteShell(node.num)) },
                        )
                    }

                    SectionDivider()

                    ListItem(
                        text = stringResource(Res.string.refresh_metadata),
                        leadingIcon = MeshtasticIcons.Memory,
                        trailingIcon = null,
                        enabled = !isEnsuringSession,
                        onClick = { onAction(NodeDetailAction.RefreshMetadata(node.num, node.effectiveLongName)) },
                    )
                }

                SectionDivider()

                ListItem(
                    text = stringResource(Res.string.on_demand_log_title),
                    leadingIcon = MeshtasticIcons.Memory,
                    onClick = { onAction(NodeDetailAction.Navigate(NodeDetailRoute.OnDemandLog(node.num))) },
                )

                // Next to the on-demand diagnostics, and there for good once the device was confirmed as the user's
                // own.
                ExpandMotion(visible = !metricsState.isLocal && remoteAdminKnown) {
                    SectionDivider()
                    RemoteListsEntry(node = node, isEnsuringSession = isEnsuringSession, onAction = onAction)
                }
            }
        }

        GpioSection(node = node, onAction = onAction, pins = gpioPins, adminSupported = gpioAdminSupported)

        val firmwareVersion = node.metadata?.firmware_version
        val firmwareEdition = metricsState.firmwareEdition
        ExpandMotion(visible = firmwareVersion != null || (firmwareEdition != null && metricsState.isLocal)) {
            FirmwareSection(metricsState, firmwareEdition, firmwareVersion, onFirmwareSelect)
        }
    }
}

/**
 * MT_SW: the "Remote lists" entry. A tap opens a window (the same kind as the map's) with everything that changes the
 * favorites, the ignored list and the contacts of the remote device; the admin session is brought up at that moment, so
 * the window is ready to send.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RemoteListsEntry(node: Node, isEnsuringSession: Boolean, onAction: (NodeDetailAction) -> Unit) {
    var open by remember { mutableStateOf(false) }
    ListItem(
        text = stringResource(Res.string.remote_lists_open),
        leadingIcon = MeshtasticIcons.RemoteContacts,
        supportingText = stringResource(Res.string.remote_lists_open_description),
        onClick = {
            open = true
            onAction(NodeDetailAction.EnsureRemoteSession(node.num))
        },
    )
    if (open) {
        ModalBottomSheet(
            onDismissRequest = {
                Logger.i { "Zdalne listy: okno zamknięte" }
                open = false
            },
        ) {
            ScrollWithBar {
                RemoteNodeManagementPanel(
                    destNum = node.num,
                    isEnsuringSession = isEnsuringSession,
                    onAction = onAction,
                )
            }
        }
    }
}

/**
 * The session passkey freshness, not the metadata insert, is the real gate (see
 * `firmware/src/modules/AdminModule.cpp:1460-1481`). Every row in the card that needs it shares one session, so its
 * state sits in the card's title row as a [SessionChip], and this row shows inline progress while it is established.
 */
@Composable
private fun RemoteAdminListItem(
    nodeNum: Int,
    sessionStatus: AdminSessionStatus,
    isEnsuringSession: Boolean,
    onAction: (NodeDetailAction) -> Unit,
) {
    val supportingTextRes =
        when (sessionStatus) {
            AdminSessionStatus.NoSession -> Res.string.connect_radio_for_remote_admin
            is AdminSessionStatus.Active -> null
            is AdminSessionStatus.Stale -> Res.string.session_refresh_required
        }

    Column {
        ListItem(
            text = stringResource(Res.string.remote_admin),
            leadingIcon = MeshtasticIcons.Settings,
            supportingText = supportingTextRes?.let { stringResource(it) },
            enabled = !isEnsuringSession,
            onClick = { onAction(NodeDetailAction.OpenRemoteAdmin(nodeNum)) },
        )
        AnimatedVisibility(visible = isEnsuringSession) {
            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp)) {
                IndeterminateProgressLine(modifier = Modifier.fillMaxWidth())
                androidx.compose.material3.Text(
                    text = stringResource(Res.string.establishing_session),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
        }
    }
}

/** The GPIO card: its title row has an info icon that opens a short setup guide. */
@Composable
private fun GpioSection(
    node: Node,
    onAction: (NodeDetailAction) -> Unit,
    pins: List<RemoteHardwarePin>?,
    adminSupported: Boolean,
) {
    var showHelp by remember { mutableStateOf(false) }
    if (showHelp) {
        MeshtasticDialog(
            titleRes = Res.string.gpio_help_title,
            messageRes = Res.string.gpio_help_text,
            dismissTextRes = Res.string.close,
            onDismiss = { showHelp = false },
        )
    }
    SectionCard(
        title = Res.string.gpio,
        titleTrailing = {
            IconButton(onClick = { showHelp = true }) {
                Icon(
                    imageVector = MeshtasticIcons.Info,
                    contentDescription = stringResource(Res.string.gpio_help_title),
                    tint = MaterialTheme.colorScheme.primary,
                )
            }
        },
    ) {
        Column {
            GpioPanel(node = node, onAction = onAction, pins = pins, adminSupported = adminSupported)
            SectionDivider()
            QuickCommandsPanel(node = node, onAction = onAction)
        }
    }
}

/** Substring the Świętokrzyskie firmware build appends to its version string (e.g. "2.7.11.abc12345-MTSW"). */
private const val MT_SW_VERSION_MARKER = "MTSW"

/** Name shown in the UI for a build carrying [MT_SW_VERSION_MARKER]. */
private const val MT_SW_DISPLAY_NAME = "MT_SW_FIRMWARE"

/** Nothing to show before a session exists; the remote-admin row's supporting text covers that case. */
@Composable
private fun SessionChip(
    nodeNum: Int,
    sessionStatus: AdminSessionStatus,
    isEnsuringSession: Boolean,
    onAction: (NodeDetailAction) -> Unit,
) {
    val labelRes =
        when (sessionStatus) {
            AdminSessionStatus.NoSession -> return
            is AdminSessionStatus.Active -> Res.string.session_active
            is AdminSessionStatus.Stale -> Res.string.session_refresh_required
        }
    AssistChip(
        onClick = { onAction(NodeDetailAction.OpenRemoteAdmin(nodeNum)) },
        label = { androidx.compose.material3.Text(stringResource(labelRes)) },
        enabled = !isEnsuringSession,
        colors =
        if (sessionStatus is AdminSessionStatus.Active) {
            AssistChipDefaults.assistChipColors(
                labelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                containerColor = MaterialTheme.colorScheme.primaryContainer,
            )
        } else {
            AssistChipDefaults.assistChipColors()
        },
    )
}

@Composable
private fun FirmwareSection(
    metricsState: MetricsState,
    firmwareEdition: FirmwareEdition?,
    firmwareVersion: String?,
    onFirmwareSelect: (FirmwareRelease) -> Unit,
) {
    // `firmwareEdition` comes from MyNodeInfo, which only ever describes the locally connected radio — showing it on
    // a remote node's screen would label that node with our own firmware. The version-string marker travels in
    // DeviceMetadata, so it *is* per-node and stays valid for remote nodes.
    val isMtSwBuild = firmwareVersion?.contains(MT_SW_VERSION_MARKER, ignoreCase = true) == true
    val edition = firmwareEdition?.takeIf { metricsState.isLocal }
    val showEdition = edition != null || isMtSwBuild

    SectionCard(title = Res.string.firmware) {
        Column {
            if (showEdition) {
                val eventFirmwareRepository = remember {
                    graphAccessor<FeatureNodeCommonMainMtswAccessors>().eventFirmwareRepository
                }
                val icon =
                    when {
                        isMtSwBuild -> MeshtasticIcons.ForkLeft
                        edition == FirmwareEdition.VANILLA -> MeshtasticIcons.Icecream
                        else -> MeshtasticIcons.ForkLeft
                    }
                val displayName by
                    produceState(edition?.name ?: MT_SW_DISPLAY_NAME, edition, isMtSwBuild) {
                        value =
                            when {
                                isMtSwBuild || edition == FirmwareEdition.DIY_EDITION -> MT_SW_DISPLAY_NAME
                                edition == null -> MT_SW_DISPLAY_NAME
                                edition == FirmwareEdition.VANILLA -> edition.name
                                else -> eventFirmwareRepository.getEdition(edition.name)?.displayName ?: edition.name
                            }
                    }
                ListItem(
                    text = stringResource(Res.string.firmware_edition),
                    leadingIcon = icon,
                    supportingText = displayName,
                    copyable = true,
                    trailingIcon = null,
                )
            }

            firmwareVersion?.let { version ->
                FirmwareVersionItems(metricsState, version, showEdition, onFirmwareSelect)
            }
        }
    }
}

@Composable
private fun FirmwareVersionItems(
    metricsState: MetricsState,
    version: String,
    hasEdition: Boolean,
    onFirmwareSelect: (FirmwareRelease) -> Unit,
) {
    val latestStable = metricsState.latestStableFirmware
    val latestAlpha = metricsState.latestAlphaFirmware

    val deviceVersion = DeviceVersion(version)
    val statusColor = deviceVersion.determineFirmwareStatusColor(latestStable, latestAlpha)

    if (hasEdition) SectionDivider()

    ListItem(
        text = stringResource(Res.string.installed_firmware_version),
        leadingIcon = MeshtasticIcons.Memory,
        supportingText = version.shortFirmwareVersion(),
        copyable = true,
        leadingIconTint = statusColor,
        trailingIcon = null,
    )

    SectionDivider()

    ListItem(
        text = stringResource(Res.string.latest_stable_firmware),
        leadingIcon = MeshtasticIcons.Memory,
        supportingText = latestStable.id.removePrefix("v").shortFirmwareVersion(),
        copyable = true,
        leadingIconTint = MaterialTheme.colorScheme.StatusGreen,
        trailingIcon = null,
        onClick = { onFirmwareSelect(latestStable) },
    )

    SectionDivider()

    ListItem(
        text = stringResource(Res.string.latest_alpha_firmware),
        leadingIcon = MeshtasticIcons.Memory,
        supportingText = latestAlpha.id.removePrefix("v").shortFirmwareVersion(),
        copyable = true,
        leadingIconTint = MaterialTheme.colorScheme.StatusYellow,
        trailingIcon = null,
        onClick = { onFirmwareSelect(latestAlpha) },
    )
}

@Composable
@ReadOnlyComposable
private fun DeviceVersion.determineFirmwareStatusColor(
    latestStable: FirmwareRelease,
    latestAlpha: FirmwareRelease,
): Color {
    val stableVersion = latestStable.asDeviceVersion()
    val alphaVersion = latestAlpha.asDeviceVersion()
    return when {
        this < stableVersion -> MaterialTheme.colorScheme.StatusRed
        this == stableVersion -> MaterialTheme.colorScheme.StatusGreen
        this in stableVersion..alphaVersion -> MaterialTheme.colorScheme.StatusYellow
        this > alphaVersion -> MaterialTheme.colorScheme.StatusOrange
        else -> MaterialTheme.colorScheme.onSurface
    }
}
