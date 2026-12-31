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
package org.meshtastic.feature.messaging

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.Node
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.relays
import org.meshtastic.core.resources.resend
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.InfoWindow
import org.meshtastic.core.ui.component.LinkedNodeChip

@Composable
fun DeliveryInfo(
    title: StringResource,
    resendOption: Boolean,
    text: StringResource? = null,
    detail: StringResource? = null,
    relays: Int = 0,
    /** MT_SW: the nodes that relayed the message, shown as plates with their short names and colours. */
    relayNodes: List<Node> = emptyList(),
    onConfirm: (() -> Unit) = {},
    onDismiss: () -> Unit = {},
    /** MT_SW: shown under the relays, above the resend button. */
    extra: (@Composable () -> Unit)? = null,
    /** MT_SW: buttons on the title line, next to the closing cross. */
    info: (@Composable () -> Unit)? = null,
    /** MT_SW: closes what is under this window as well, when a plate leads to its node. */
    onLeave: () -> Unit = {},
) = InfoWindow(title = stringResource(title), onDismiss = onDismiss, compact = true, info = info) {
    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        text?.let {
            Text(
                text = stringResource(it),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
        detail?.let {
            Text(
                text = stringResource(it),
                modifier = Modifier.padding(top = 8.dp),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
        if (relays != 0 || relayNodes.isNotEmpty()) {
            if (relays != 0) {
                Text(
                    text = pluralStringResource(Res.plurals.relays, relays, relays),
                    modifier = Modifier.padding(top = 8.dp),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
            if (relayNodes.isNotEmpty()) {
                FlowRow(
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    relayNodes.forEach { node ->
                        LinkedNodeChip(
                            node = node,
                            fromRelayByte = true,
                            onLeave = {
                                onDismiss()
                                onLeave()
                            },
                        )
                    }
                }
            }
        }
        extra?.invoke()
        if (resendOption) {
            Button(onClick = onConfirm, modifier = Modifier.padding(top = 16.dp)) {
                Text(stringResource(Res.string.resend))
            }
        }
    }
}
