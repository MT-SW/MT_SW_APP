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

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import co.touchlab.kermit.Logger
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.common.util.DateFormatter
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.model.Channel
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.NodeAddress
import org.meshtastic.core.repository.HistoryHours
import org.meshtastic.core.repository.HistoryMessage
import org.meshtastic.core.repository.HistorySource
import org.meshtastic.core.repository.HistorySourceType
import org.meshtastic.core.repository.SosMarker
import org.meshtastic.core.repository.addFromInternet
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.close
import org.meshtastic.core.resources.nethistory_added
import org.meshtastic.core.resources.nethistory_count
import org.meshtastic.core.resources.nethistory_days
import org.meshtastic.core.resources.nethistory_fetch
import org.meshtastic.core.resources.nethistory_hours
import org.meshtastic.core.resources.nethistory_how_far
import org.meshtastic.core.resources.nethistory_nothing
import org.meshtastic.core.resources.nethistory_pick
import org.meshtastic.core.resources.nethistory_sos
import org.meshtastic.core.resources.nethistory_title
import org.meshtastic.core.ui.component.GlassChoiceChip
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.StyledCard
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.feature.messaging.di.FeatureMessagingCommonMainMtswAccessors

private const val HOUR_MS = 60 * 60 * 1000L
private const val DAY_HOURS = 24
private const val NAME_PROBES = 20

/**
 * Asks how far back, reads the chosen pages once, lists every channel they have and puts the picked one into the open
 * conversation. [channelName] puts the channel of the same name at the top.
 */
@Composable
@Suppress("ModifierMissing")
fun InternetHistoryDialog(channelIndex: Int, channelName: String, onDismiss: () -> Unit) {
    val graph = remember { graphAccessor<FeatureMessagingCommonMainMtswAccessors>() }
    val scope = rememberCoroutineScope()
    var hours by remember { mutableStateOf(graph.historySourcePrefs.fillHours.value) }
    var busy by remember { mutableStateOf(false) }
    var found by remember { mutableStateOf<List<HistoryMessage>?>(null) }
    var added by remember { mutableStateOf<List<HistoryMessage>?>(null) }
    // lorastats.pl numbers its channels; the names come from packets seen elsewhere too.
    var names by remember { mutableStateOf<Map<Pair<HistorySource, String>, String>>(emptyMap()) }

    fun since() = nowMillis - hours * HOUR_MS

    fun load() = scope.launch {
        busy = true
        val from = since()
        found = coroutineScope {
            graph.historySourcePrefs.sources.value
                .map { async { graph.internetHistory.fetch(it, from) } }
                .awaitAll()
                .flatten()
        }
        names = channelNames(graph, found.orEmpty())
        busy = false
    }

    fun take(channel: List<HistoryMessage>) = scope.launch {
        busy = true
        val first = channel.first()
        // This page answers with the newest of all channels; asked for one, it reaches much further back.
        val messages =
            if (first.source.type == HistorySourceType.MESHMAP) {
                graph.internetHistory.fetch(first.source, since(), first.channel).ifEmpty { channel }
            } else {
                channel
            }
        val myNodeNum = graph.nodeRepository.myNodeInfo.value?.myNodeNum ?: 0
        added = graph.packetRepository.addFromInternet(messages, channelIndex, myNodeNum)
        Logger.i { "Internet history: ${messages.size} read, ${added?.size} added" }
        busy = false
    }

    val list = found
    MeshtasticDialog(
        title = stringResource(Res.string.nethistory_title),
        dismissText = stringResource(if (added == null) Res.string.cancel else Res.string.close),
        onDismiss = onDismiss,
        confirmText = if (list == null && !busy) stringResource(Res.string.nethistory_fetch) else null,
        onConfirm = if (list == null && !busy) ({ load() }) else null,
        text = {
            Column(
                // The room below is inside the scroll, which cuts what sticks out of it: the shadow of the last card.
                modifier =
                Modifier.heightIn(max = 420.dp)
                    .verticalScrollWithBar(rememberScrollState())
                    .padding(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                val result = added
                SwapMotion(
                    Triple(busy, result, list),
                    contentKey = { Triple(it.first, it.second != null, it.third?.size) },
                ) { (busy, result, list) ->
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        when {
                            busy -> ProgressSpinner()

                            result != null -> {
                                Text(stringResource(Res.string.nethistory_added, result.size))
                                SosFound(result, graph.nodeRepository.nodeDBbyNum.value)
                            }

                            list == null -> {
                                Text(stringResource(Res.string.nethistory_how_far))
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    for (option in HistoryHours.FILL) {
                                        val name =
                                            if (option > DAY_HOURS) {
                                                stringResource(Res.string.nethistory_days, option / DAY_HOURS)
                                            } else {
                                                stringResource(Res.string.nethistory_hours, option)
                                            }
                                        GlassChoiceChip(onClick = { hours = option }, selected = option == hours) {
                                            Text(name)
                                        }
                                    }
                                }
                            }

                            list.isEmpty() -> Text(stringResource(Res.string.nethistory_nothing))

                            else -> ChannelList(list, names, channelName) { take(it) }
                        }
                    }
                }
            }
        },
    )
}

/** SOS calls among the added messages: they came in without an alarm, so they are named here, in red. */
@Composable
@Suppress("MultipleEmitters")
private fun SosFound(added: List<HistoryMessage>, nodes: Map<Int, Node>) {
    val calls = added.filter { SosMarker.isSos(it.text) }
    if (calls.isEmpty()) return
    val red = MaterialTheme.colorScheme.error
    Text(
        stringResource(Res.string.nethistory_sos, calls.size),
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = red,
    )
    for (call in calls) {
        val who = nodes[call.from]?.user?.long_name?.ifEmpty { null } ?: NodeAddress.numToDefaultId(call.from)
        Text("$who · ${DateFormatter.formatDateTime(call.time)}", color = red, fontWeight = FontWeight.Bold)
        Text(SosMarker.clean(call.text), style = MaterialTheme.typography.bodySmall)
    }
}

/**
 * The names of channels a page only numbers: a packet of such a channel found under a name at another page, or in the
 * conversations here, gives the name to the whole channel.
 */
private suspend fun channelNames(
    graph: FeatureMessagingCommonMainMtswAccessors,
    messages: List<HistoryMessage>,
): Map<Pair<HistorySource, String>, String> {
    val (numbered, named) = messages.partition { it.source.type == HistorySourceType.LORASTATS }
    val byPacket = named.associate { it.packetId to it.channel }
    val mine = graph.radioConfigRepository.channelSetFlow.first()
    val myNames = mine.settings.map { Channel(it, mine.lora_config ?: Channel.default.loraConfig).name }
    return numbered
        .groupBy { it.source to it.channel }
        .mapNotNull { (key, channel) ->
            val newest = channel.sortedByDescending { it.time }.take(NAME_PROBES)
            val name =
                newest.firstNotNullOfOrNull { byPacket[it.packetId] }
                    ?: newest.firstNotNullOfOrNull { message ->
                        graph.packetRepository.findPacketsWithId(message.packetId).firstOrNull()?.let {
                            myNames.getOrNull(it.channel)
                        }
                    }
            name?.let { key to it }
        }
        .toMap()
}

@Composable
@Suppress("MultipleEmitters")
private fun ChannelList(
    messages: List<HistoryMessage>,
    names: Map<Pair<HistorySource, String>, String>,
    current: String,
    onPick: (List<HistoryMessage>) -> Unit,
) {
    fun nameOf(message: HistoryMessage) = names[message.source to message.channel] ?: message.channel
    val channels =
        remember(messages, names, current) {
            messages
                .groupBy { it.source to it.channel }
                .values
                .sortedWith(
                    compareByDescending<List<HistoryMessage>> { nameOf(it.first()).equals(current, true) }
                        .thenByDescending { it.size },
                )
        }
    Text(stringResource(Res.string.nethistory_pick))
    for (channel in channels) {
        val newest = channel.maxBy { it.time }
        StyledCard(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.fillMaxWidth().clickable { onPick(channel) }.padding(12.dp)) {
                Text(
                    "${nameOf(newest)} · ${stringResource(Res.string.nethistory_count, channel.size)}",
                    style = MaterialTheme.typography.titleSmall,
                )
                Text(newest.source.label, style = MaterialTheme.typography.bodySmall)
                Text(
                    newest.text,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
