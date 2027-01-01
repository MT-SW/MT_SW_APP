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
package org.meshtastic.feature.connections.ui.components

import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.repository.LinkAdmissionState
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.connect
import org.meshtastic.core.resources.connection_failed
import org.meshtastic.core.resources.connection_failure_bluetooth_unavailable
import org.meshtastic.core.resources.connection_failure_unknown
import org.meshtastic.core.resources.connection_phase_connecting
import org.meshtastic.core.resources.connection_phase_handshake_config
import org.meshtastic.core.resources.connection_phase_handshake_nodes
import org.meshtastic.core.resources.connection_phase_handshake_nodes_of
import org.meshtastic.core.resources.connection_phase_handshake_nodes_received
import org.meshtastic.core.resources.connection_progress_channels
import org.meshtastic.core.resources.connection_progress_channels_of
import org.meshtastic.core.resources.connection_progress_device_config
import org.meshtastic.core.resources.connection_progress_loading_nodes
import org.meshtastic.core.resources.connection_progress_module_config
import org.meshtastic.core.resources.connection_progress_nodes
import org.meshtastic.core.resources.connection_progress_requesting_config
import org.meshtastic.core.resources.connection_retry_in
import org.meshtastic.core.resources.connection_retry_now
import org.meshtastic.core.resources.connection_stopped_retrying_select
import org.meshtastic.core.resources.disconnect
import org.meshtastic.core.resources.reconnecting
import org.meshtastic.core.resources.stop_connecting
import org.meshtastic.core.ui.component.AppearMotion
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.SideMotion
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.icon.Check
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.util.bleScanRequiresLocationServices
import org.meshtastic.sdk.ConfigPhase
import org.meshtastic.sdk.ConnectionState
import org.meshtastic.sdk.HandshakeProgress
import kotlin.time.Clock
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

/**
 * Displays the currently connecting (or connected) device with its name, address and connection status. The status line
 * names the step in progress or the countdown to the next attempt, the line under it says why the last attempt failed,
 * and a client that stopped trying offers Connect next to the disconnect button. [deviceAddress] is display-only;
 * [selectionKey] carries the selected radio's unique full identity so the settle resets even between selections that
 * display the same address. [linkActivation] keeps Connect non-actionable while startup activation is pending or
 * failed. [linkAdmission] gates [connectPending] on the service's admission: a stale hold whose service admission is
 * stopped cannot keep hiding Connect, and an untracked admission keeps the hold visible.
 */
@Suppress("LongMethod", "LongParameterList")
@Composable
fun ConnectingDeviceInfo(
    deviceName: String,
    deviceAddress: String,
    selectionKey: String,
    connectionState: ConnectionState,
    onClickDisconnect: () -> Unit,
    modifier: Modifier = Modifier,
    handshakeProgress: HandshakeProgress? = null,
    restartExpected: Boolean = false,
    linkActivation: LinkActivation = LinkActivation.Ready,
    isBluetooth: Boolean = false,
    connectPending: Boolean = false,
    linkAdmission: LinkAdmissionState? = null,
    onClickConnect: () -> Unit = {},
    progress: String? = null,
    /** MT_SW: the yellow "i" in the top corner of the card. */
    corner: (@Composable () -> Unit)? = null,
    /** MT_SW: the buttons of a separate window, in place of "Connect" and "Disconnect". */
    ownButtons: (@Composable () -> Unit)? = null,
    /** MT_SW: what sits right under "Disconnect", with no more room than between two buttons. */
    belowDisconnect: @Composable () -> Unit = {},
) {
    // A stale pending flag cannot hide Connect once the service admission is stopped.
    val connectPendingForSelection = connectPending && linkAdmission != LinkAdmissionState.Stopped
    val waitingToRetry = (connectionState as? ConnectionState.Reconnecting)?.retryAt != null
    val now by
        produceState(Clock.System.now(), connectionState) {
            while (waitingToRetry) {
                value = Clock.System.now()
                delay(1.seconds)
            }
        }
    val detail =
        rememberSettledStop(
            connectionState = connectionState,
            selectionKey = selectionKey,
            detail =
            connectionState
                .toConnectionStatusDetail(
                    now,
                    handshakeProgress,
                    restartExpected,
                    isBluetooth,
                    bleScanRequiresLocationServices,
                    connectPendingForSelection,
                )
                .forLinkActivation(linkActivation, connectionState),
        )
    // MT_SW: the handshake texts of a background device are written in English; the card shows them in Polish.
    val localized = localizedProgress(progress)

    // A session that is up, asleep by design, or stopped trying is put away; only an attempt in progress is stopped.
    val waitingForBluetooth =
        linkActivation == LinkActivation.BluetoothOff && connectionState is ConnectionState.Disconnected
    val disconnectLabel =
        when {
            detail.canConnect ||
                waitingForBluetooth ||
                linkActivation == LinkActivation.Failed ||
                connectionState is ConnectionState.Connected ||
                connectionState is ConnectionState.DeviceSleeping -> stringResource(Res.string.disconnect)

            else -> stringResource(Res.string.stop_connecting)
        }

    Column(modifier = modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            SideMotion(
                visible = !detail.canConnect && !waitingForBluetooth && linkActivation != LinkActivation.Failed,
            ) {
                ProgressSpinner(size = 40.dp)
            }

            Column(modifier = Modifier.weight(1f)) {
                SwapMotion(deviceName) { Text(text = it, style = MaterialTheme.typography.headlineSmall) }
                Text(text = deviceAddress, style = MaterialTheme.typography.bodyLarge)
                val retry = detail.retry
                val statusLabel =
                    rememberSettledPhase(detail.status, selectionKey)?.let { phaseLabel(it, detail.nodes) }.orEmpty()
                val primaryLabel =
                    when {
                        retry == null -> statusLabel

                        retry.seconds > 0 ->
                            pluralStringResource(
                                Res.plurals.connection_retry_in,
                                retry.seconds,
                                retry.seconds,
                                retry.attempt,
                            )

                        else -> stringResource(Res.string.connection_retry_now, retry.attempt)
                    }
                // The countdown ticks in place; a new step fades in.
                SwapMotion(primaryLabel, contentKey = { if (retry == null) it else retry.attempt }) {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
                AppearMotion(value = localized) { line ->
                    SwapMotion(line, contentKey = { it.filterNot(Char::isDigit) }) {
                        Text(text = it, style = MaterialTheme.typography.bodyMedium)
                    }
                }
                AppearMotion(value = detail.failure) { failure ->
                    Text(
                        text = stringResource(failure),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error,
                    )
                }
                AppearMotion(visible = detail.canConnect) {
                    Text(
                        text = stringResource(Res.string.connection_stopped_retrying_select),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
            AppearMotion(value = corner, modifier = Modifier.align(Alignment.Top)) { CardCorner(it) }
        }

        // MT_SW: the steps of this attempt as a short list, finished ones ticked.
        ConnectionSteps(connectionState)

        SwapMotion(ownButtons, contentKey = { it != null }) { own ->
            if (own != null) {
                own()
            } else {
                Column {
                    AppearMotion(visible = detail.canConnect, modifier = Modifier.fillMaxWidth()) {
                        Button(onClick = onClickConnect, modifier = Modifier.fillMaxWidth()) {
                            Text(stringResource(Res.string.connect))
                        }
                    }
                    SwapMotion(disconnectLabel) { DisconnectButton(onClick = onClickDisconnect, label = it) }
                    belowDisconnect()
                }
            }
        }
    }
}

/** The handshake text the service wrote ("Nodes (3)"), in the app's language; any other text is shown as it is. */
@Composable
private fun localizedProgress(text: String?): String? {
    if (text == null) return null
    fun numbers(pattern: Regex) = pattern.matchEntire(text)?.groupValues?.drop(1)?.map { it.toInt() }
    val channelsOf = numbers(CHANNELS_OF_PATTERN)
    val channels = numbers(CHANNELS_PATTERN)
    val nodes = numbers(NODES_PATTERN)
    return when {
        text == "Requesting config\u2026" || text == "Requesting config..." ->
            stringResource(Res.string.connection_progress_requesting_config)

        text == "Device config received" -> stringResource(Res.string.connection_progress_device_config)

        text == "Module config received" -> stringResource(Res.string.connection_progress_module_config)

        text == "Loading node list" -> stringResource(Res.string.connection_progress_loading_nodes)

        text == "Reconnecting\u2026" -> stringResource(Res.string.reconnecting)

        channelsOf != null -> stringResource(Res.string.connection_progress_channels_of, channelsOf[0], channelsOf[1])

        channels != null -> stringResource(Res.string.connection_progress_channels, channels[0])

        nodes != null -> stringResource(Res.string.connection_progress_nodes, nodes[0])

        else -> text
    }
}

private val CHANNELS_OF_PATTERN = Regex("Channels \\((\\d+) / (\\d+)\\)")
private val CHANNELS_PATTERN = Regex("Channels \\((\\d+)\\)")
private val NODES_PATTERN = Regex("Nodes \\((\\d+)\\)")

/** [phase] in words, with the running node count while it is the node list that loads. */
@Composable
private fun phaseLabel(phase: StringResource, nodes: NodeListProgress?): String {
    if (nodes == null || phase != Res.string.connection_phase_handshake_nodes) return stringResource(phase)
    return if (nodes.expected == null) {
        stringResource(Res.string.connection_phase_handshake_nodes_received, nodes.received)
    } else {
        stringResource(Res.string.connection_phase_handshake_nodes_of, nodes.received, nodes.expected)
    }
}

/** Non-actionable activation states: pending reads as connecting, failed names the failure without offering Connect. */
private fun ConnectionStatusDetail.forLinkActivation(
    activation: LinkActivation,
    connectionState: ConnectionState,
): ConnectionStatusDetail = when (activation) {
    LinkActivation.Ready -> this

    LinkActivation.BluetoothOff ->
        if (connectionState is ConnectionState.Disconnected) {
            copy(status = Res.string.connection_failure_bluetooth_unavailable, canConnect = false)
        } else {
            this
        }

    LinkActivation.Pending ->
        copy(
            status =
            if (connectionState is ConnectionState.Disconnected) {
                Res.string.connection_phase_connecting
            } else {
                status
            },
            canConnect = false,
        )

    LinkActivation.Failed ->
        copy(
            status = Res.string.connection_failed,
            failure = failure ?: Res.string.connection_failure_unknown,
            canConnect = false,
        )
}

/** How long a phase must last before the card names it, so a fast connect does not flicker through every step. */
private val PHASE_SETTLE_TIME = 400.milliseconds

/**
 * [detail] with a just-seen Disconnected shown as an attempt in progress. Selecting a radio updates the selection
 * before its link reports Connecting, so offering Connect at once would flash the stopped card on every normal connect.
 * Once Disconnected has held for [PHASE_SETTLE_TIME], it becomes the actionable stopped state. The settle keys on
 * [selectionKey], the selected radio's unique identity, because the displayed address can repeat between selections:
 * the virtual Mock and Replay radios both show a blank address, so a stop settled on one must not carry to the other.
 */
@Composable
private fun rememberSettledStop(
    connectionState: ConnectionState,
    selectionKey: String,
    detail: ConnectionStatusDetail,
): ConnectionStatusDetail {
    val settles = connectionState is ConnectionState.Disconnected && detail.canConnect
    var settled by remember(selectionKey) { mutableStateOf(false) }
    LaunchedEffect(connectionState, selectionKey, settles) {
        if (settles) {
            delay(PHASE_SETTLE_TIME)
            settled = true
        } else {
            settled = false
        }
    }
    return if (settles && !settled) detail.copy(canConnect = false) else detail
}

/**
 * [phase] once it has held for [PHASE_SETTLE_TIME]; until then the phase shown before it. The first phase and the end
 * of the phases (null, a retry countdown or a connected link) show at once. A selection change ([selectionKey]) starts
 * from the new selection's phase so the previous radio's phase is not carried across. Failures are a separate line and
 * are never held back.
 */
@Composable
private fun rememberSettledPhase(phase: StringResource?, selectionKey: String): StringResource? {
    var shown by remember(selectionKey) { mutableStateOf(phase) }
    LaunchedEffect(phase, selectionKey) {
        if (phase != null && shown != null) delay(PHASE_SETTLE_TIME)
        shown = phase
    }
    return shown
}

/**
 * The steps the connection attempt has gone through so far, in the order they happened: finished ones carry a tick, the
 * one in progress a small spinner. The list starts again with each new attempt.
 */
@Composable
private fun ConnectionSteps(state: ConnectionState) {
    val phase = state.stepLabel()
    var steps by remember { mutableStateOf(emptyList<StringResource>()) }
    // The body does not suspend, so it is a plain side effect (it gives the same list again when nothing changed).
    SideEffect {
        steps =
            when {
                state is ConnectionState.Connected -> steps
                phase == null -> emptyList()
                phase in steps -> steps
                else -> steps + phase
            }
    }
    if (steps.isEmpty()) return
    val inProgress = steps.last().takeIf { state !is ConnectionState.Connected }
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        steps.forEach { step ->
            key(step) {
                // Each step opens as it is reached.
                val opened = remember { MutableTransitionState(false) }.apply { targetState = true }
                AppearMotion(state = opened) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        SwapMotion(step == inProgress) { running ->
                            if (running) {
                                ProgressSpinner(size = 16.dp)
                            } else {
                                Icon(
                                    imageVector = MeshtasticIcons.Check,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                    tint = MaterialTheme.colorScheme.primary,
                                )
                            }
                        }
                        Text(text = stringResource(step), style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

private fun ConnectionState.stepLabel(): StringResource? = when (this) {
    is ConnectionState.Connecting -> Res.string.connection_phase_connecting

    is ConnectionState.Configuring ->
        if (phase == ConfigPhase.Stage2) {
            Res.string.connection_phase_handshake_nodes
        } else {
            Res.string.connection_phase_handshake_config
        }

    else -> null
}
