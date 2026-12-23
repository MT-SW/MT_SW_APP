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

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.util.DateFormatter
import org.meshtastic.core.repository.ReturnPlan
import org.meshtastic.core.repository.WaitingMessage
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.guard_armed
import org.meshtastic.core.resources.guard_ok
import org.meshtastic.core.resources.guard_retry_auto_short
import org.meshtastic.core.resources.guard_retry_in_range
import org.meshtastic.core.resources.guard_wait_active
import org.meshtastic.core.resources.guard_wait_info_full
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

/** Which of the two "send later" buttons stand above the input, and what the first one says. */
internal data class LaterOffers(val queue: Boolean, val queueByActivity: Boolean, val resend: Boolean)

/**
 * Above the input of a chat: what waits, and the small buttons to leave the typed text waiting or to send a failed
 * message again once in range. [movementMillis] is how long the composer's own row takes to open, so both move as one.
 */
@Composable
internal fun WaitingMessages(
    waiting: List<WaitingMessage>,
    offers: LaterOffers,
    movementMillis: Int,
    onQueue: () -> Unit,
    onResend: () -> Unit,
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
        // What was on the buttons last stays on them while they are leaving.
        var shown by remember { mutableStateOf(offers) }
        val visible = offers.queue || offers.resend
        if (visible) shown = offers
        AnimatedVisibility(
            visible = visible,
            enter = expandVertically(tween(movementMillis), expandFrom = Alignment.Top) + fadeIn(tween(movementMillis)),
            exit =
            shrinkVertically(tween(movementMillis), shrinkTowards = Alignment.Top) + fadeOut(tween(movementMillis)),
        ) {
            ButtonRow {
                if (shown.queue) {
                    LaterButton(
                        if (shown.queueByActivity) Res.string.guard_wait_active else Res.string.guard_wait_send,
                        onQueue,
                    )
                }
                if (shown.resend) {
                    // The full name does not fit beside the other button on a phone.
                    val label =
                        if (shown.queue) Res.string.guard_retry_auto_short else Res.string.guard_retry_in_range
                    LaterButton(label, onResend)
                }
                InfoButton(Res.string.guard_wait_send, Res.string.guard_wait_info_full)
            }
        }
    }
}

@Composable
private fun LaterButton(label: StringResource, onClick: () -> Unit) {
    TextButton(
        onClick = onClick,
        modifier = Modifier.height(LATER_BUTTON_HEIGHT),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
    ) {
        Text(stringResource(label), style = MaterialTheme.typography.labelMedium, maxLines = 1)
    }
}

private val LATER_BUTTON_HEIGHT = 32.dp
