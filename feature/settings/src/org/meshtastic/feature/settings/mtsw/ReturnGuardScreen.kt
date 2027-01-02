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
package org.meshtastic.feature.settings.mtsw

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.common.util.DateFormatter
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.repository.ReturnPlan
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.guard_add_hour
import org.meshtastic.core.resources.guard_add_minutes
import org.meshtastic.core.resources.guard_armed
import org.meshtastic.core.resources.guard_info
import org.meshtastic.core.resources.guard_note
import org.meshtastic.core.resources.guard_ok
import org.meshtastic.core.resources.guard_sent
import org.meshtastic.core.resources.guard_start
import org.meshtastic.core.resources.guard_sub_minutes
import org.meshtastic.core.resources.guard_title
import org.meshtastic.core.resources.guard_until
import org.meshtastic.core.resources.guard_who
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.ButtonRow
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.InputFieldShape
import org.meshtastic.core.ui.component.MainAppBar
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.component.inputFieldColors
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.feature.settings.di.FeatureSettingsCommonMainMtswAccessors

private const val STEP_MS = 15 * 60 * 1000L
private const val HOUR_MS = 4 * STEP_MS
private const val DEFAULT_AWAY_MS = 2 * HOUR_MS

/** "I will be back by": set the time, confirm on return; without that the SOS goes out by itself. */
@Composable
@Suppress("LongMethod", "ModifierMissing")
fun ReturnGuardScreen(onBack: () -> Unit) {
    val graph = remember { graphAccessor<FeatureSettingsCommonMainMtswAccessors>() }
    val plan by graph.fieldGuardPrefs.plan.collectAsStateWithLifecycle()
    val config by graph.sosPrefs.config.collectAsStateWithLifecycle()
    var until by rememberSaveable { mutableStateOf((nowMillis + DEFAULT_AWAY_MS) / STEP_MS * STEP_MS) }
    var note by rememberSaveable { mutableStateOf("") }
    val noTargets = config.channels.isEmpty() && config.nodes.isEmpty()
    Scaffold(
        topBar = {
            MainAppBar(
                title = stringResource(Res.string.guard_title),
                canNavigateUp = true,
                onNavigateUp = onBack,
                ourNode = null,
                showNodeChip = false,
                actions = { InfoButton(Res.string.guard_title, Res.string.guard_info) },
                onClickChip = {},
            )
        },
    ) { paddingValues ->
        Column(
            modifier =
            Modifier.padding(paddingValues)
                .verticalScrollWithBar(rememberScrollState(), sideMargin = 16.dp)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            val running = plan
            SwapMotion(running, contentKey = { it == null }) { shown ->
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    if (shown == null) {
                        Text(stringResource(Res.string.guard_until), style = MaterialTheme.typography.titleMedium)
                        Text(DateFormatter.formatDateTime(until), style = MaterialTheme.typography.headlineMedium)
                        Steps { change -> until = maxOf(until + change, nowMillis + STEP_MS) }
                        OutlinedTextField(
                            value = note,
                            onValueChange = { note = it },
                            label = { Text(stringResource(Res.string.guard_note)) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = InputFieldShape,
                            colors = inputFieldColors(),
                        )
                        Text(stringResource(Res.string.guard_who), style = MaterialTheme.typography.bodySmall)
                        Button(
                            onClick = {
                                graph.fieldGuardPrefs.setPlan(ReturnPlan(maxOf(until, nowMillis + STEP_MS), note))
                            },
                            enabled = !noTargets,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(stringResource(Res.string.guard_start))
                        }
                    } else {
                        Text(
                            stringResource(
                                if (shown.sent) Res.string.guard_sent else Res.string.guard_armed,
                                DateFormatter.formatDateTime(shown.deadline),
                            ),
                            style = MaterialTheme.typography.titleMedium,
                        )
                        if (!shown.sent) {
                            Steps { change ->
                                val deadline = maxOf(shown.deadline + change, nowMillis + STEP_MS)
                                graph.fieldGuardPrefs.setPlan(shown.copy(deadline = deadline, reminded = 0))
                            }
                        }
                        Button(
                            onClick = {
                                if (shown.sent) graph.sosController.cancel()
                                graph.fieldGuardPrefs.setPlan(null)
                            },
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(stringResource(Res.string.guard_ok))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun Steps(onChange: (Long) -> Unit) {
    ButtonRow {
        OutlinedButton(onClick = { onChange(-STEP_MS) }) { Text(stringResource(Res.string.guard_sub_minutes)) }
        OutlinedButton(onClick = { onChange(STEP_MS) }) { Text(stringResource(Res.string.guard_add_minutes)) }
        OutlinedButton(onClick = { onChange(HOUR_MS) }) { Text(stringResource(Res.string.guard_add_hour)) }
    }
}
