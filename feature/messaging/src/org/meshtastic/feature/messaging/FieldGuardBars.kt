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

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.util.DateFormatter
import org.meshtastic.core.repository.ReturnPlan
import org.meshtastic.core.repository.WaitingMessage
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.guard_armed
import org.meshtastic.core.resources.guard_ok
import org.meshtastic.core.resources.later_available
import org.meshtastic.core.resources.later_in_range
import org.meshtastic.core.resources.later_status
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.SidedRow
import org.meshtastic.core.ui.component.nodeBorderStroke
import org.meshtastic.core.ui.component.nodeTintedContainer
import org.meshtastic.core.ui.icon.Close
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.MessageEnroute
import org.meshtastic.feature.messaging.component.getMessageBubbleShape

/** Over a chat once the return time is near: one tap says all is well. */
@Composable
internal fun ReturnDueBar(plan: ReturnPlan, onConfirm: () -> Unit, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.padding(8.dp),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.errorContainer,
        contentColor = MaterialTheme.colorScheme.onErrorContainer,
    ) {
        SidedRow(
            control = {
                Button(onClick = onConfirm) { Text(stringResource(Res.string.guard_ok)) }
            },
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                stringResource(Res.string.guard_armed, DateFormatter.formatDateTime(plan.deadline)),
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.weight(1f).padding(end = 8.dp),
            )
        }
    }
}

/**
 * The messages of a chat that wait to be sent, drawn as the person's own bubbles below the newest message, each with
 * when it goes out and a way to cancel it.
 */
@Composable
internal fun WaitingBubbles(waiting: List<WaitingMessage>, nodeColor: Color, onRemove: (Long) -> Unit) {
    Column(
        Modifier.fillMaxWidth().padding(horizontal = 12.dp),
        horizontalAlignment = Alignment.End,
    ) {
        // Those with a time stand in its order, those that wait for somebody at the very bottom.
        for (message in waiting.sortedBy { if (it.sendAt > 0) it.sendAt else Long.MAX_VALUE }) {
            val moment =
                when {
                    message.sendAt > 0 -> DateFormatter.formatDateTime(message.sendAt * MILLIS_PER_SECOND)
                    message.nodeNum == 0 -> stringResource(Res.string.later_in_range)
                    else -> stringResource(Res.string.later_available)
                }
            val shape = getMessageBubbleShape(18.dp, isSender = true, hasSamePrev = false, hasSameNext = false)
            Surface(
                modifier = Modifier.padding(start = 48.dp, top = 6.dp),
                shape = shape,
                color = nodeTintedContainer(nodeColor),
                border = nodeBorderStroke(nodeColor, active = false),
            ) {
                Column(Modifier.padding(start = 12.dp, end = 4.dp, top = 8.dp)) {
                    Text(
                        message.text,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(end = 8.dp),
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            MeshtasticIcons.MessageEnroute,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp),
                            tint = MaterialTheme.colorScheme.primary,
                        )
                        Text(
                            stringResource(Res.string.later_status) + " · " + moment,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(start = 4.dp).weight(1f, fill = false),
                        )
                        IconButton(onClick = { onRemove(message.id) }) {
                            Icon(MeshtasticIcons.Close, contentDescription = stringResource(Res.string.cancel))
                        }
                    }
                }
            }
        }
    }
}

private const val MILLIS_PER_SECOND = 1000L
