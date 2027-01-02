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
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.common.util.DateFormatter
import org.meshtastic.core.model.Node
import org.meshtastic.core.navigation.DEEP_LINK_BASE_URI
import org.meshtastic.core.navigation.NotificationDeepLinks
import org.meshtastic.core.repository.ReceivedJournalEntry
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.journal_channel
import org.meshtastic.core.resources.journal_clear
import org.meshtastic.core.resources.journal_direct
import org.meshtastic.core.resources.journal_empty
import org.meshtastic.core.resources.journal_filter_all
import org.meshtastic.core.resources.journal_filter_channel
import org.meshtastic.core.resources.journal_filter_private
import org.meshtastic.core.resources.journal_info
import org.meshtastic.core.resources.journal_title
import org.meshtastic.core.resources.sos_alarm_open
import org.meshtastic.core.ui.assistant.AssistantLinks
import org.meshtastic.core.ui.component.EmptyState
import org.meshtastic.core.ui.component.GlassChoiceChip
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.InsetDivider
import org.meshtastic.core.ui.component.LinkedNodeChip
import org.meshtastic.core.ui.component.MainAppBar
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.StyledCard
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.component.buttonsAlignment
import org.meshtastic.core.ui.component.floatingBarEndPadding
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Message
import org.meshtastic.feature.settings.di.FeatureSettingsCommonMainMtswAccessors

private enum class JournalFilter(val label: StringResource) {
    ALL(Res.string.journal_filter_all),
    PRIVATE(Res.string.journal_filter_private),
    CHANNELS(Res.string.journal_filter_channel),
}

/** What came in during the last day, one card for a message. */
@Composable
@Suppress("ModifierMissing")
fun ReceivedHistoryScreen(onBack: () -> Unit) {
    val graph = remember { graphAccessor<FeatureSettingsCommonMainMtswAccessors>() }
    val entries by graph.receivedJournal.entries.collectAsStateWithLifecycle()
    val nodes by graph.nodeRepository.nodeDBbyNum.collectAsStateWithLifecycle()
    var filter by rememberSaveable { mutableStateOf(JournalFilter.ALL) }
    val byId = remember(nodes) { nodes.values.associateBy { it.user.id } }
    val shown = entries.filter {
        when (filter) {
            JournalFilter.ALL -> true
            JournalFilter.PRIVATE -> it.direct
            JournalFilter.CHANNELS -> !it.direct
        }
    }
    Scaffold(
        topBar = {
            MainAppBar(
                title = stringResource(Res.string.journal_title),
                canNavigateUp = true,
                onNavigateUp = onBack,
                ourNode = null,
                showNodeChip = false,
                actions = { InfoButton(Res.string.journal_title, Res.string.journal_info) },
                onClickChip = {},
            )
        },
    ) { paddingValues ->
        Column(
            modifier =
            Modifier.padding(paddingValues)
                .verticalScrollWithBar(rememberScrollState(), sideMargin = 16.dp)
                .padding(16.dp)
                .floatingBarEndPadding(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            SwapMotion(entries, contentKey = { it.isEmpty() }) { entries ->
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    if (entries.isEmpty()) {
                        EmptyState(
                            icon = MeshtasticIcons.Message,
                            title = stringResource(Res.string.journal_empty),
                            modifier = Modifier.fillMaxWidth(),
                        )
                    } else {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            for (option in JournalFilter.entries) {
                                GlassChoiceChip(onClick = { filter = option }, selected = option == filter) {
                                    Text(stringResource(option.label))
                                }
                            }
                        }
                        for (entry in shown) {
                            EntryCard(entry, byId[entry.from])
                        }
                        OutlinedButton(onClick = graph.receivedJournal::clear, modifier = Modifier.fillMaxWidth()) {
                            Text(stringResource(Res.string.journal_clear))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EntryCard(entry: ReceivedJournalEntry, node: Node?) {
    StyledCard(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (node != null) LinkedNodeChip(node = node)
                Column(Modifier.weight(1f)) {
                    Text(entry.senderName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    val kind = if (entry.direct) Res.string.journal_direct else Res.string.journal_channel
                    Text(
                        "${DateFormatter.formatDateTime(entry.time)} · ${stringResource(kind)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            InsetDivider(inset = 0.dp)
            Text(entry.text, style = MaterialTheme.typography.bodyLarge)
            OutlinedButton(
                onClick = {
                    AssistantLinks.open("$DEEP_LINK_BASE_URI/${NotificationDeepLinks.conversation(entry.contactKey)}")
                },
                modifier = Modifier.align(buttonsAlignment()),
            ) {
                Text(stringResource(Res.string.sos_alarm_open))
            }
        }
    }
}
