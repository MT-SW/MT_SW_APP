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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.util.DateFormatter
import org.meshtastic.core.repository.ReturnPlan
import org.meshtastic.core.repository.WaitingMessage
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.guard_armed
import org.meshtastic.core.resources.guard_ok
import org.meshtastic.core.resources.guard_wait_info
import org.meshtastic.core.resources.guard_wait_item
import org.meshtastic.core.resources.guard_wait_send
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.ButtonRow
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.icon.Close
import org.meshtastic.core.ui.icon.MeshtasticIcons

/** Over a chat once the return time is near: one tap says all is well. */
@Composable
internal fun ReturnDueBar(plan: ReturnPlan, onConfirm: () -> Unit, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.padding(8.dp),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.errorContainer,
        contentColor = MaterialTheme.colorScheme.onErrorContainer,
    ) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(
                stringResource(Res.string.guard_armed, DateFormatter.formatDateTime(plan.deadline)),
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.weight(1f).padding(end = 8.dp),
            )
            Button(onClick = onConfirm) { Text(stringResource(Res.string.guard_ok)) }
        }
    }
}

/** Above the input of a direct chat: what waits for this node, and the button to leave the typed text waiting. */
@Composable
internal fun WaitingMessages(
    waiting: List<WaitingMessage>,
    canQueue: Boolean,
    onQueue: () -> Unit,
    onRemove: (Long) -> Unit,
) {
    Column(Modifier.fillMaxWidth().padding(horizontal = 8.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
        for (message in waiting) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    stringResource(Res.string.guard_wait_item, message.text),
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                IconButton(onClick = { onRemove(message.id) }) {
                    Icon(MeshtasticIcons.Close, contentDescription = stringResource(Res.string.cancel))
                }
            }
        }
        if (canQueue) {
            ButtonRow {
                TextButton(onClick = onQueue) { Text(stringResource(Res.string.guard_wait_send)) }
                InfoButton(Res.string.guard_wait_send, Res.string.guard_wait_info)
            }
        }
    }
}
