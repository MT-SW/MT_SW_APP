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
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.close
import org.meshtastic.core.resources.nethistory_gap
import org.meshtastic.core.resources.nethistory_gap_info
import org.meshtastic.core.resources.nethistory_title
import org.meshtastic.core.ui.component.ButtonRow
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.SidedButtons
import org.meshtastic.core.ui.component.SidedRow
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.icon.Close
import org.meshtastic.core.ui.icon.MeshtasticIcons

private const val SEE_THROUGH = 0.85f

/** A see-through bar over a channel after the radio was away for hours; nothing is read until it is tapped. */
@Composable
internal fun InternetGapBar(hours: Int, onFill: () -> Unit, onDismiss: () -> Unit, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.padding(8.dp),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = SEE_THROUGH),
        contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        Column(Modifier.padding(start = 12.dp, bottom = 4.dp)) {
            SidedRow(
                control = {
                    SidedButtons(
                        {
                            InfoButton(Res.string.nethistory_title, Res.string.nethistory_gap_info)
                        },
                        {
                            IconButton(onClick = onDismiss) {
                                Icon(MeshtasticIcons.Close, contentDescription = stringResource(Res.string.close))
                            }
                        },
                    )
                },
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    stringResource(Res.string.nethistory_gap, hours),
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.weight(1f),
                )
            }
            ButtonRow(modifier = Modifier.padding(end = 8.dp)) {
                TextButton(onClick = onFill) { Text(stringResource(Res.string.nethistory_title)) }
            }
        }
    }
}
