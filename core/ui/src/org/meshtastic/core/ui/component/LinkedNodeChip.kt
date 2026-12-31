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
package org.meshtastic.core.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalViewConfiguration
import androidx.compose.ui.platform.ViewConfiguration
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import co.touchlab.kermit.Logger
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.Node
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.node_link_pick_text
import org.meshtastic.core.resources.node_link_pick_title
import org.meshtastic.core.ui.util.LocalNodeLinks

/**
 * MT_SW: a node plate that opens the details of its node, marked with a small dot. A tap counts only on the plate itself
 * (no 48 dp touch box), so tapping next to it still does what the card or message does. A plate of a node that is not
 * known is left as it was. With [fromRelayByte] the node is only a guess from the last byte of its number: when more
 * known nodes end in that byte, the person chooses. [onLeave] closes the window the plate is in.
 */
@Composable
fun LinkedNodeChip(
    node: Node,
    modifier: Modifier = Modifier,
    compact: Boolean = false,
    fromRelayByte: Boolean = false,
    onLeave: () -> Unit = {},
) {
    val links = LocalNodeLinks.current
    if (links == null || !links.isKnown(node.num)) {
        NodeChip(node = node, modifier = modifier, compact = compact)
        return
    }
    var choices by remember(node.num) { mutableStateOf<List<Node>>(emptyList()) }
    val open: (Node) -> Unit = { chosen ->
        choices = emptyList()
        onLeave()
        links.open(chosen.num)
    }
    val current = LocalViewConfiguration.current
    val exactTouch =
        remember(current) {
            object : ViewConfiguration by current {
                override val minimumTouchTargetSize: DpSize = DpSize.Zero
            }
        }
    CompositionLocalProvider(LocalViewConfiguration provides exactTouch) {
        NodeChip(
            node = node,
            modifier = modifier,
            compact = compact,
            linkMark = true,
            onClick = {
                val matches = if (fromRelayByte) links.sameRelayByte(node.num) else emptyList()
                Logger.i { "Node plate tapped: relayGuess=$fromRelayByte matches=${matches.size}" }
                if (matches.size > 1) choices = matches else open(node)
            },
        )
    }
    if (choices.isNotEmpty()) NodePickWindow(choices, onPick = open, onDismiss = { choices = emptyList() })
}

/** Several known nodes end in the byte a packet named: the person says which one to open. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun NodePickWindow(choices: List<Node>, onPick: (Node) -> Unit, onDismiss: () -> Unit) {
    InfoWindow(title = stringResource(Res.string.node_link_pick_title), onDismiss = onDismiss, compact = true) {
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = stringResource(Res.string.node_link_pick_text),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium,
            )
            FlowRow(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                choices.forEach { choice -> NodeChip(node = choice, onClick = onPick, linkMark = true) }
            }
        }
    }
}
