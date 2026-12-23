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
package org.meshtastic.feature.map.maplibre

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.util.MetricFormatter
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.rssi
import org.meshtastic.core.resources.snr
import org.meshtastic.core.resources.unknown
import org.meshtastic.core.ui.component.Card
import org.meshtastic.core.ui.component.FadeMotion
import org.meshtastic.core.ui.component.popIn
import org.meshtastic.core.ui.util.DiscoveryMapNode

/** Name and signal for the discovered node the user tapped. Draws nothing when nothing is selected. */
@Composable
internal fun DiscoveryNodeCard(node: DiscoveryMapNode?, modifier: Modifier = Modifier) {
    FadeMotion(value = node, modifier = modifier) { DiscoveryNodeDetail(it) }
}

@Composable
private fun DiscoveryNodeDetail(node: DiscoveryMapNode) {
    Card(modifier = Modifier.popIn(node)) {
        Column(modifier = Modifier.padding(CARD_PADDING.dp)) {
            Text(
                text = node.longName ?: node.shortName ?: stringResource(Res.string.unknown),
                style = MaterialTheme.typography.labelLarge,
            )
            Text(
                text =
                stringResource(Res.string.snr) +
                    ": " +
                    MetricFormatter.snr(node.snr) +
                    "   " +
                    stringResource(Res.string.rssi) +
                    ": " +
                    MetricFormatter.rssi(node.rssi),
                style = MaterialTheme.typography.labelMedium,
            )
        }
    }
}

private const val CARD_PADDING = 8
