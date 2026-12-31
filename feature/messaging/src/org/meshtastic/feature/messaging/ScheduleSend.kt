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
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TimeInput
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.LocalTime
import kotlinx.datetime.TimeZoneContext
import kotlinx.datetime.TransitionHandler
import kotlinx.datetime.plus
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.util.DateFormatter
import org.meshtastic.core.common.util.nowInstant
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.later_at_time
import org.meshtastic.core.resources.later_available
import org.meshtastic.core.resources.later_chip
import org.meshtastic.core.resources.later_schedule
import org.meshtastic.core.resources.later_title
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.GlassChoiceChip
import org.meshtastic.core.ui.component.InfoWindow
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.buttonsAlignment
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.MessageEnroute

/** How many days ahead a message can be planned, today included. */
private const val DAYS_AHEAD = 7

/** The clock chip beside the translate chip: the same look and the same way in. */
@Composable
internal fun ScheduleChip(visible: Boolean, onClick: () -> Unit) {
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + expandHorizontally(expandFrom = Alignment.Start) + slideInVertically { it / 2 },
        // No movement of its own on the way out: it leaves together with the row.
        exit = fadeOut(),
    ) {
        GlassChoiceChip(onClick = onClick, modifier = Modifier.padding(start = 4.dp, top = 4.dp, bottom = 4.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Icon(MeshtasticIcons.MessageEnroute, contentDescription = null, modifier = Modifier.size(16.dp))
                Text(stringResource(Res.string.later_chip), style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

/**
 * The small window of "send later": at a chosen day and hour and, in a direct chat, when the person can be reached.
 * [onTime] gets epoch seconds.
 */
@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
internal fun ScheduleSendWindow(
    directChat: Boolean,
    onWhenAvailable: () -> Unit,
    onTime: (Long) -> Unit,
    onDismiss: () -> Unit,
) {
    val zone = remember { TimeZoneContext.System.currentTimeZone() }
    val opened = remember { nowInstant.toLocalDateTime(zone) }
    // The next full hour of a late evening is tomorrow.
    var day by rememberSaveable { mutableIntStateOf(if (opened.hour == LAST_HOUR) 1 else 0) }
    val time = rememberTimePickerState(initialHour = (opened.hour + 1) % HOURS, initialMinute = 0)
    val chosen =
        LocalDateTime(opened.date.plus(DatePeriod(days = day)), LocalTime(time.hour, time.minute))
            .toInstant(zone, TransitionHandler.USE_OFFSET_BEFORE)

    InfoWindow(
        title = stringResource(Res.string.later_title),
        onDismiss = onDismiss,
        compact = true,
    ) {
        Text(stringResource(Res.string.later_at_time), style = MaterialTheme.typography.titleSmall)
        // Room between the rows too: the chips have no touch box of their own and would sit on each other.
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            repeat(DAYS_AHEAD) { ahead ->
                val at =
                    LocalDateTime(opened.date.plus(DatePeriod(days = ahead)), opened.time)
                        .toInstant(zone, TransitionHandler.USE_OFFSET_BEFORE)
                GlassChoiceChip(onClick = { day = ahead }, selected = day == ahead) {
                    Text(DateFormatter.formatDayMonth(at.toEpochMilliseconds(), withYear = false))
                }
            }
        }
        TimeInput(state = time, modifier = Modifier.align(Alignment.CenterHorizontally))
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, buttonsAlignment()),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            // A channel has no one person to wait for, so there only a time can be chosen.
            if (directChat) {
                OutlinedButton(onClick = onWhenAvailable) { Text(stringResource(Res.string.later_available)) }
            }
            // A window left open can fall behind the clock; a time already gone is not planned.
            Button(onClick = { if (chosen > nowInstant) onTime(chosen.epochSeconds) }, enabled = chosen > nowInstant) {
                Text(stringResource(Res.string.later_schedule))
            }
        }
    }
}

private const val LAST_HOUR = 23
private const val HOURS = 24
