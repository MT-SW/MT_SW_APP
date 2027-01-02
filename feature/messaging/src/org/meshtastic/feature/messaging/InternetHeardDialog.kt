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
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import co.touchlab.kermit.Logger
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.common.di.graphAccessorOrNull
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.NodeAddress
import org.meshtastic.core.repository.tellsGateways
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.netcheck_info
import org.meshtastic.core.resources.netcheck_none
import org.meshtastic.core.resources.netcheck_received
import org.meshtastic.core.resources.netcheck_title
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.InfoWindow
import org.meshtastic.core.ui.component.LinkedNodeChip
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.icon.CloudDownload
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.feature.messaging.di.FeatureMessagingCommonMainMtswAccessors
import org.meshtastic.proto.User

private const val SHORT_ID = 4

/** Whether any of the person's pages can tell who received a message. */
@Composable
internal fun canCheckInternet(): Boolean {
    val prefs = remember { graphAccessorOrNull<FeatureMessagingCommonMainMtswAccessors>()?.historySourcePrefs }
    val sources = prefs?.sources?.collectAsStateWithLifecycle()?.value.orEmpty()
    return sources.any { it.type.tellsGateways }
}

/** The same answer in a window of its own, for a received message, which has no status window. */
@Composable
internal fun InternetHeardDialog(packetId: Int, onDismiss: () -> Unit) {
    // Like the status window of a sent message: nothing is fetched until the cloud is pressed.
    var asks by remember { mutableIntStateOf(0) }
    InfoWindow(
        title = stringResource(Res.string.netcheck_title),
        onDismiss = onDismiss,
        compact = true,
        info = { InternetHeardButton(onClick = { asks++ }) },
    ) {
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            if (asks > 0 || rememberedGateways(packetId) != null) Gateways(packetId, asks, onDismiss)
        }
    }
}

/** The cloud on the title line of a sent message's status window, next to the closing cross. */
@Composable
internal fun InternetHeardButton(onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(MeshtasticIcons.CloudDownload, contentDescription = stringResource(Res.string.netcheck_title))
    }
    InfoButton(Res.string.netcheck_title, Res.string.netcheck_info)
}

/** The gateways remembered for the message, or null when the pages have not found any yet. */
@Composable
internal fun rememberedGateways(packetId: Int): List<Int>? {
    val prefs = remember { graphAccessorOrNull<FeatureMessagingCommonMainMtswAccessors>()?.historySourcePrefs }
    return prefs?.heard?.collectAsStateWithLifecycle()?.value?.get(packetId)
}

/** Under the relays: at once when remembered, otherwise once the cloud was pressed ([asks] counts the presses). */
@Composable
internal fun InternetHeardSection(packetId: Int, asks: Int, onLeave: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Gateways(packetId, asks, onLeave)
    }
}

/**
 * Which gateways received this channel message. The answer is remembered; the person's pages are asked only on a press
 * of the cloud ([asks]). Known nodes show their own plates; an unknown one shows the last characters of its id.
 */
@Composable
private fun ColumnScope.Gateways(packetId: Int, asks: Int, onLeave: () -> Unit) {
    val graph = remember { graphAccessor<FeatureMessagingCommonMainMtswAccessors>() }
    val remembered = rememberedGateways(packetId)
    var answered by remember(packetId) { mutableStateOf<List<Int>?>(null) }
    LaunchedEffect(packetId, asks) {
        // Never by itself: only the person's own press asks the pages.
        if (asks == 0) return@LaunchedEffect
        val numbers = coroutineScope {
            graph.historySourcePrefs.sources.value
                .filter { it.type.tellsGateways }
                .map { async { graph.internetHistory.heardBy(it, packetId) } }
                .awaitAll()
                .flatten()
                .distinct()
        }
        Logger.i { "Who received: ${numbers.size} gateways found" }
        graph.historySourcePrefs.rememberHeard(packetId, numbers)
        answered = numbers
    }
    val known = graph.nodeRepository.nodeDBbyNum.value
    val found =
        (remembered ?: answered)?.map { num ->
            known[num]?.takeIf { it.user.short_name.isNotEmpty() }
                ?: Node(
                    num = num,
                    user =
                    User.Builder()
                        .also { it.short_name = NodeAddress.numToDefaultId(num).takeLast(SHORT_ID) }
                        .build(),
                )
        }
    // MT_SW: the spinner gives way to the answer in our motion, and the window grows with it instead of jumping.
    SwapMotion(found, contentAlignment = Alignment.TopCenter, contentKey = { it == null }) { shown ->
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            HeardBy(shown, onLeave)
        }
    }
}

@Composable
private fun ColumnScope.HeardBy(found: List<Node>?, onLeave: () -> Unit) {
    when {
        found == null -> ProgressSpinner()

        found.isEmpty() ->
            Text(
                stringResource(Res.string.netcheck_none),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium,
            )

        else -> {
            Text(
                stringResource(Res.string.netcheck_received, found.size),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium,
            )
            FlowRow(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                found.forEach { node -> LinkedNodeChip(node = node, onLeave = onLeave) }
            }
        }
    }
}
