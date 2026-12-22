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
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.repository.HistorySource
import org.meshtastic.core.repository.HistorySourceType
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.nethistory_add
import org.meshtastic.core.resources.nethistory_address
import org.meshtastic.core.resources.nethistory_examples
import org.meshtastic.core.resources.nethistory_hours
import org.meshtastic.core.resources.nethistory_info
import org.meshtastic.core.resources.nethistory_mine
import org.meshtastic.core.resources.nethistory_none
import org.meshtastic.core.resources.nethistory_own
import org.meshtastic.core.resources.nethistory_remove
import org.meshtastic.core.resources.nethistory_title
import org.meshtastic.core.resources.netmqtt_info
import org.meshtastic.core.resources.netmqtt_text
import org.meshtastic.core.resources.netmqtt_title
import org.meshtastic.core.ui.component.AssistChip
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.MainAppBar
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.floatingBarEndPadding
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.feature.settings.di.FeatureSettingsCommonMainMtswAccessors

private val mqttHours = listOf(6, 12, 24, 48, 72)

private fun meshView(address: String) = HistorySource(HistorySourceType.MESHVIEW, address)

private fun loraStats(area: String) = HistorySource(HistorySourceType.LORASTATS, area)

/** Ours first, then lorastats.pl by area, and format.ovh closing the Polish ones. */
private val polish =
    listOf(meshView("meshview.mt-sw.pl")) +
        listOf("Kielce", "Warszawa", "ShortFast", "Rzeszów", "Lublin", "Gdańsk", "Zachód", "Szczecin", "Wschód")
            .map(::loraStats) +
        meshView("meshview.format.ovh")

private val worldwide =
    listOf(
        HistorySource(HistorySourceType.MESHMAP, "meshtastic.liamcottle.net"),
        HistorySource(HistorySourceType.POTATOMESH, "potatomesh.net"),
    )

private val byLanguage =
    mapOf(
        "en" to listOf("meshview.nyme.sh", "meshview.bayme.sh", "my.meshview.world/gb", "my.meshview.world/anz"),
        "de" to listOf("meshview.lsinfra.de"),
        "es" to listOf("my.meshview.world/argentina", "meshview.meshcolombia.co", "my.meshview.world/chile"),
        "hr" to listOf("map.cromesh.eu"),
        "fr" to listOf("mv.canadaverse.org"),
    )

/** The examples in the order that suits the language of the app: the near ones first, the rest after them. */
private fun examples(language: String): List<HistorySource> {
    val near = byLanguage[language].orEmpty().map(::meshView)
    val others = byLanguage.values.flatten().map(::meshView) - near.toSet()
    return if (language == "pl") polish + worldwide + others else near + worldwide + others + polish
}

/** The pages past channel messages are read from, when the person asks in a channel. */
@Composable
fun InternetHistoryScreen(onBack: () -> Unit) {
    val prefs = remember { graphAccessor<FeatureSettingsCommonMainMtswAccessors>().historySourcePrefs }
    val sources by prefs.sources.collectAsStateWithLifecycle()
    var type by rememberSaveable { mutableStateOf(HistorySourceType.MESHVIEW) }
    var address by rememberSaveable { mutableStateOf("") }
    val language = Locale.current.language
    Scaffold(
        topBar = {
            MainAppBar(
                title = stringResource(Res.string.nethistory_title),
                canNavigateUp = true,
                onNavigateUp = onBack,
                ourNode = null,
                showNodeChip = false,
                actions = { InfoButton(Res.string.nethistory_title, Res.string.nethistory_info) },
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
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Heading(stringResource(Res.string.nethistory_mine))
            if (sources.isEmpty()) {
                Text(stringResource(Res.string.nethistory_none), style = MaterialTheme.typography.bodyMedium)
            }
            for (source in sources) {
                SourceRow(source, stringResource(Res.string.nethistory_remove)) { prefs.remove(source) }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Heading(stringResource(Res.string.netmqtt_title))
                InfoButton(Res.string.netmqtt_title, Res.string.netmqtt_info)
            }
            Text(stringResource(Res.string.netmqtt_text), style = MaterialTheme.typography.bodyMedium)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                for (hours in mqttHours) {
                    val source = HistorySource(HistorySourceType.MQTT, hours.toString())
                    val name = stringResource(Res.string.nethistory_hours, hours)
                    AssistChip(
                        onClick = { prefs.add(source) },
                        label = { Text(if (source in sources) "✓ $name" else name) },
                    )
                }
            }
            Heading(stringResource(Res.string.nethistory_own))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                for (option in HistorySourceType.entries - HistorySourceType.LORASTATS - HistorySourceType.MQTT) {
                    val name = typeName(option)
                    AssistChip(
                        onClick = { type = option },
                        label = { Text(if (option == type) "✓ $name" else name) },
                    )
                }
            }
            OutlinedTextField(
                value = address,
                onValueChange = { address = it },
                label = { Text(stringResource(Res.string.nethistory_address)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
            Button(
                onClick = {
                    prefs.add(HistorySource(type, address.trim()))
                    address = ""
                },
                enabled = address.isNotBlank(),
            ) {
                Text(stringResource(Res.string.nethistory_add))
            }
            Heading(stringResource(Res.string.nethistory_examples))
            for (source in examples(language).filterNot { it in sources }) {
                SourceRow(source, stringResource(Res.string.nethistory_add)) { prefs.add(source) }
            }
        }
    }
}

private fun typeName(type: HistorySourceType): String = when (type) {
    HistorySourceType.MESHVIEW -> "MeshView"
    HistorySourceType.LORASTATS -> "lorastats.pl"
    HistorySourceType.MESHMAP -> "MeshMap"
    HistorySourceType.POTATOMESH -> "PotatoMesh"
    HistorySourceType.MQTT -> "MQTT"
}

@Composable
private fun Heading(text: String) {
    Text(text, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
}

@Composable
private fun SourceRow(source: HistorySource, action: String, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(source.label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
        OutlinedButton(onClick = onClick) { Text(action) }
    }
}
