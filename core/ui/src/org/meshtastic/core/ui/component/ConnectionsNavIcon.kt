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
@file:Suppress("ModifierMissing")

package org.meshtastic.core.ui.component

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.DeviceType
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.connected
import org.meshtastic.core.resources.connected_sleeping
import org.meshtastic.core.resources.connecting
import org.meshtastic.core.resources.disconnected
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshRadio
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.NoDevice
import org.meshtastic.core.ui.theme.StatusColors.StatusConnecting
import org.meshtastic.core.ui.theme.StatusColors.StatusDisconnected
import org.meshtastic.core.ui.theme.StatusColors.StatusOnline
import org.meshtastic.core.ui.theme.StatusColors.StatusPurple
import org.meshtastic.sdk.ConnectionState
import kotlin.time.Instant

@Composable
fun ConnectionsNavIcon(
    modifier: Modifier = Modifier,
    connectionState: ConnectionState,
    @Suppress("UNUSED_PARAMETER", "UnusedParameter") deviceType: DeviceType?,
    contentDescription: String? = null,
    tintOverride: Color? = null,
) {
    val tint = tintOverride ?: getTint(connectionState)

    Crossfade(
        targetState = connectionIcon(connectionState),
        animationSpec = motionSpec(),
        label = "ConnectionIcon",
    ) {
        Icon(imageVector = it, contentDescription = contentDescription, tint = tint, modifier = modifier)
    }
}

@Composable
fun getTint(connectionState: ConnectionState): Color = when (connectionState) {
    is ConnectionState.Connecting,
    is ConnectionState.Configuring,
    is ConnectionState.Reconnecting,
    ConnectionState.Disconnecting,
    -> colorScheme.StatusConnecting

    is ConnectionState.Failed,
    ConnectionState.Disconnected,
    -> colorScheme.StatusDisconnected

    is ConnectionState.DeviceSleeping -> colorScheme.StatusPurple

    ConnectionState.Connected -> colorScheme.StatusOnline
}

/** Our radio, with no badges on it: the tint tells the state apart, and a missing connection crosses it out. */
@Composable
private fun connectionIcon(connectionState: ConnectionState): ImageVector = when (connectionState) {
    is ConnectionState.Failed,
    ConnectionState.Disconnected,
    -> MeshtasticIcons.NoDevice

    else -> MeshtasticIcons.MeshRadio
}

/** The connection states the icon can show, compact and description-free like [SecurityLegendItems]. */
private val CONNECTION_STATUS_ORDER =
    listOf(
        ConnectionState.Connected to Res.string.connected,
        ConnectionState.Connecting(attempt = 1) to Res.string.connecting,
        ConnectionState.DeviceSleeping(Instant.fromEpochMilliseconds(0), expectedWakeSeconds = 0) to
            Res.string.connected_sleeping,
        ConnectionState.Disconnected to Res.string.disconnected,
    )

/** Every state [ConnectionsNavIcon] can show, one compact row per state — for the node list help sheet. */
@Composable
fun ConnectionStatusLegendItems() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        CONNECTION_STATUS_ORDER.forEach { (state, labelRes) ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = androidx.compose.ui.Modifier.size(32.dp), contentAlignment = Alignment.Center) {
                    ConnectionsNavIcon(
                        connectionState = state,
                        deviceType = null,
                        modifier = androidx.compose.ui.Modifier.size(24.dp),
                    )
                }
                Text(
                    text = stringResource(labelRes),
                    style = MaterialTheme.typography.titleSmall,
                    modifier = androidx.compose.ui.Modifier.padding(start = 12.dp),
                )
            }
        }
    }
}
