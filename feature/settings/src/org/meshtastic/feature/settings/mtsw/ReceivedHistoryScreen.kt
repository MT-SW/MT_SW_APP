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

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.common.util.DateFormatter
import org.meshtastic.core.navigation.DEEP_LINK_BASE_URI
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.journal_channel
import org.meshtastic.core.resources.journal_clear
import org.meshtastic.core.resources.journal_direct
import org.meshtastic.core.resources.journal_empty
import org.meshtastic.core.resources.journal_info
import org.meshtastic.core.resources.journal_title
import org.meshtastic.core.resources.sos_alarm_open
import org.meshtastic.core.ui.assistant.AssistantLinks
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.MainAppBar
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.component.floatingBarEndPadding
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.feature.settings.di.FeatureSettingsCommonMainMtswAccessors

/** The messages received in the last day, newest first, as they came from the radio. */
@Composable
fun ReceivedHistoryScreen(onBack: () -> Unit) {
    val journal = remember { graphAccessor<FeatureSettingsCommonMainMtswAccessors>().receivedJournal }
    val entries by journal.entries.collectAsStateWithLifecycle()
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
        ) {
            if (entries.isEmpty()) {
                Text(stringResource(Res.string.journal_empty), style = MaterialTheme.typography.bodyMedium)
            }
            for (entry in entries) {
                Column(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                    Text(entry.senderName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    val kind = if (entry.direct) Res.string.journal_direct else Res.string.journal_channel
                    Text(
                        "${DateFormatter.formatDateTime(entry.time)} · ${stringResource(kind)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(entry.text, style = MaterialTheme.typography.bodyMedium)
                    TextButton(onClick = { AssistantLinks.open("$DEEP_LINK_BASE_URI/messages/${entry.contactKey}") }) {
                        Text(stringResource(Res.string.sos_alarm_open))
                    }
                }
            }
            if (entries.isNotEmpty()) {
                TextButton(onClick = journal::clear) { Text(stringResource(Res.string.journal_clear)) }
            }
        }
    }
}
