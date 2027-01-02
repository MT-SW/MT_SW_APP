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
@file:Suppress("LongMethod", "CyclomaticComplexMethod", "LongParameterList")

package org.meshtastic.feature.node.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.touchlab.kermit.Logger
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.NodeAddress
import org.meshtastic.core.model.RemoteNodeListsState
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.model.remoteNodeListsFrom
import org.meshtastic.core.model.util.ON_DEMAND_PORT_NUM
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.remote_list_favorites
import org.meshtastic.core.resources.remote_list_ignored
import org.meshtastic.core.resources.remote_read_at
import org.meshtastic.core.resources.remote_read_get
import org.meshtastic.core.resources.remote_read_need_v3
import org.meshtastic.core.resources.remote_read_never
import org.meshtastic.core.resources.remote_read_no_favorites
import org.meshtastic.core.resources.remote_read_no_ignored
import org.meshtastic.core.resources.remote_read_part
import org.meshtastic.core.resources.remote_read_remove_favorites
import org.meshtastic.core.resources.remote_read_remove_ignored
import org.meshtastic.core.resources.remote_read_title
import org.meshtastic.core.resources.remote_read_unknown
import org.meshtastic.core.resources.remote_read_update
import org.meshtastic.core.resources.remote_read_waiting
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.Checkbox
import org.meshtastic.core.ui.component.ExpandMotion
import org.meshtastic.core.ui.component.NodeChip
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.styledControl
import org.meshtastic.core.ui.icon.DoDisturb
import org.meshtastic.core.ui.icon.Favorite
import org.meshtastic.core.ui.icon.ListDownload
import org.meshtastic.core.ui.icon.ListUpdate
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.RemoteContacts
import org.meshtastic.core.ui.theme.StatusColors.StatusPurple
import org.meshtastic.core.ui.theme.StatusColors.StatusYellow
import org.meshtastic.core.ui.util.formatAgo
import org.meshtastic.feature.node.di.FeatureNodeCommonMainMtswAccessors

private const val ROW_ALPHA = 0.30f
private const val ROW_SELECTED_ALPHA = 0.55f
private const val ROW_CORNER_DP = 16
private const val BORDER_ALPHA = 0.45f
private const val ANSWER_TIMEOUT_MS = 90_000L
private const val REREAD_DELAY_MS = 15_000L
private const val MILLIS_PER_SECOND = 1000L

private enum class ReadList(val label: StringResource, val empty: StringResource, val remove: StringResource) {
    FAVORITES(
        Res.string.remote_list_favorites,
        Res.string.remote_read_no_favorites,
        Res.string.remote_read_remove_favorites,
    ),
    IGNORED(
        Res.string.remote_list_ignored,
        Res.string.remote_read_no_ignored,
        Res.string.remote_read_remove_ignored,
    ),
}

@Composable
private fun ReadList.color(): Color = if (this == ReadList.FAVORITES) {
    MaterialTheme.colorScheme.StatusYellow
} else {
    MaterialTheme.colorScheme.StatusPurple
}

private val ReadList.icon: ImageVector
    @Composable get() = if (this == ReadList.FAVORITES) MeshtasticIcons.Favorite else MeshtasticIcons.DoDisturb

/**
 * MT_SW: what is on the favorite and ignored lists of the remote device [destNum] now (MT_SW_FIRMWARE v3). The answer
 * is kept with the other on-demand answers in the log, so the last reading is shown again when the window is reopened.
 * [changes] grows after each change sent from the window; the lists are then read again. [onRemove] takes a node off
 * one list on the remote device.
 */
@Composable
@Suppress("UnnecessaryLaunchedEffect")
internal fun RemoteListsReadSection(
    destNum: Int,
    nodeDb: Map<Int, Node>,
    changes: Int,
    enabled: Boolean,
    onRemove: (nodeNum: Int, fromFavorites: Boolean) -> Unit,
) {
    val options by remember { graphAccessor<FeatureNodeCommonMainMtswAccessors>().uiPrefs }.uiOptions.collectAsState()
    val view = UiOptions(options)[UiOptions.REMOTE_LISTS_VIEW]
    if (view == UiOptions.REMOTE_LISTS_VIEW_OFF) return

    val logs = remember { graphAccessor<FeatureNodeCommonMainMtswAccessors>().meshLogRepository }
    val radio = remember { graphAccessor<FeatureNodeCommonMainMtswAccessors>().radioController }
    val scope = rememberCoroutineScope()
    val state by
        remember(destNum) { logs.getLogsFrom(destNum, ON_DEMAND_PORT_NUM).map(::remoteNodeListsFrom) }
            .collectAsState(RemoteNodeListsState())
    val supported by remember(destNum) { radio.gpioAdminSupportedFlow(destNum) }.collectAsState(false)
    var requestedAt by remember(destNum) { mutableStateOf<Long?>(null) }
    var ownChanges by remember(destNum) { mutableIntStateOf(0) }
    var shownList by remember { mutableStateOf(ReadList.FAVORITES) }
    val marked = remember(destNum) { mutableStateListOf<Pair<ReadList, Int>>() }

    val lists = state.lists
    val asked = requestedAt
    val waiting = asked != null && (lists == null || lists.receivedAtMillis < asked)

    fun fetch(reason: String) {
        Logger.i { "Zdalne listy: odczyt z węzła ${destNum.toUInt()} ($reason)" }
        requestedAt = nowMillis
        scope.launch {
            safeCatching { radio.requestRemoteNodeLists(destNum) }
                .onFailure { Logger.w(it) { "Zdalne listy: nie udało się wysłać zapytania o listy" } }
        }
    }

    // The version of the remote device is asked for at most once a week (the same check as for the GPIO pins).
    LaunchedEffect(destNum) {
        safeCatching { radio.checkGpioVersion(destNum) }
            .onFailure { Logger.w(it) { "Zdalne listy: nie udało się sprawdzić wersji węzła" } }
    }
    val latestFetch by rememberUpdatedState(::fetch)
    LaunchedEffect(changes, ownChanges) {
        if ((changes > 0 || ownChanges > 0) && supported) {
            delay(REREAD_DELAY_MS)
            latestFetch("po zmianie na liście")
        }
    }
    val stillWaiting by rememberUpdatedState(waiting)
    LaunchedEffect(asked) {
        if (asked != null) {
            delay(ANSWER_TIMEOUT_MS)
            if (stillWaiting) Logger.w { "Zdalne listy: brak pełnej odpowiedzi od węzła ${destNum.toUInt()}" }
            requestedAt = null
        }
    }
    LaunchedEffect(lists?.receivedAtMillis) {
        if (lists != null) {
            marked.clear()
            Logger.i {
                "Zdalne listy: odczyt z węzła ${destNum.toUInt()}, ulubionych ${lists.favorites.size}, " +
                    "ignorowanych ${lists.ignored.size}"
            }
        }
    }

    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        PanelHeader(
            icon = MeshtasticIcons.RemoteContacts,
            title = stringResource(Res.string.remote_read_title),
            hint =
            when {
                waiting && state.total > 0 -> stringResource(Res.string.remote_read_part, state.parts, state.total)

                waiting -> stringResource(Res.string.remote_read_waiting)

                lists != null -> {
                    val ago = formatAgo((lists.receivedAtMillis / MILLIS_PER_SECOND).toInt())
                    stringResource(Res.string.remote_read_at, ago)
                }

                else -> stringResource(Res.string.remote_read_never)
            },
            accent = MaterialTheme.colorScheme.StatusYellow,
        )
        OutlinedButton(
            onClick = { fetch("przycisk") },
            enabled = enabled && supported && !waiting,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Icon(
                if (lists == null) MeshtasticIcons.ListDownload else MeshtasticIcons.ListUpdate,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
            )
            Text(
                text = stringResource(if (lists == null) Res.string.remote_read_get else Res.string.remote_read_update),
                modifier = Modifier.padding(start = 8.dp),
            )
        }
        if (!supported) {
            Text(
                text = stringResource(Res.string.remote_read_need_v3),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        // MT_SW: the lists read from the node open with our motion. The empty first item is the gap above them.
        ExpandMotion(value = lists, spacing = 10.dp) { read ->
            Spacer(Modifier)
            fun numsOf(list: ReadList) = if (list == ReadList.FAVORITES) read.favorites else read.ignored
            val compact = view == UiOptions.REMOTE_LISTS_VIEW_COMPACT
            if (!compact) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    ReadList.entries.forEach { list ->
                        CountTile(
                            list = list,
                            count = numsOf(list).size,
                            selected = shownList == list,
                            onClick = { shownList = list },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
            val visible = if (compact) ReadList.entries else listOf(shownList)
            visible.forEach { list ->
                val nums = numsOf(list)
                if (compact) {
                    Text(
                        text = "${stringResource(list.label)} (${nums.size})",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = list.color(),
                    )
                }
                if (nums.isEmpty()) {
                    Text(
                        text = stringResource(list.empty),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                nums.forEach { num ->
                    val key = list to num
                    ReadRow(
                        num = num,
                        node = nodeDb[num],
                        list = list,
                        alsoOn = ReadList.entries.filter { it != list && num in numsOf(it) },
                        checked = key in marked,
                        compact = compact,
                        onToggle = { if (!marked.remove(key)) marked.add(key) },
                    )
                }
                val chosen = marked.filter { it.first == list }
                if (chosen.isNotEmpty()) {
                    Button(
                        onClick = {
                            Logger.i { "Zdalne listy: usuwam ${chosen.size} węzłów z listy ${list.name}" }
                            chosen.forEach { onRemove(it.second, list == ReadList.FAVORITES) }
                            marked.removeAll(chosen)
                            ownChanges++
                        },
                        enabled = enabled,
                        colors = ButtonDefaults.buttonColors(containerColor = list.color(), contentColor = Color.Black),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(stringResource(list.remove, chosen.size))
                    }
                }
            }
        }
    }
}

/**
 * A button of the app (so it follows the chosen look: gradient, glass...) in the colour of its list, with the number of
 * nodes on it. The shown list is a filled button, the other one an outlined one.
 */
@Composable
private fun CountTile(
    list: ReadList,
    count: Int,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val color = list.color()
    val content: @Composable RowScope.() -> Unit = {
        Icon(list.icon, contentDescription = null, modifier = Modifier.size(18.dp))
        Text(
            text = "${stringResource(list.label)}  $count",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 6.dp),
        )
    }
    if (selected) {
        Button(
            onClick = onClick,
            modifier = modifier,
            colors = ButtonDefaults.buttonColors(containerColor = color, contentColor = Color.Black),
            content = content,
        )
    } else {
        OutlinedButton(
            onClick = onClick,
            modifier = modifier,
            colors = ButtonDefaults.outlinedButtonColors(contentColor = color),
            border = BorderStroke(1.dp, color),
            content = content,
        )
    }
}

/** One node of a list: its chip (or only its ID when we do not know it), when we heard it, and its list marks. */
@Composable
private fun ReadRow(
    num: Int,
    node: Node?,
    list: ReadList,
    alsoOn: List<ReadList>,
    checked: Boolean,
    compact: Boolean,
    onToggle: () -> Unit,
) {
    val color = list.color()
    val base = MaterialTheme.colorScheme.surfaceContainerHigh
    val shape = RoundedCornerShape(ROW_CORNER_DP.dp)
    Surface(
        onClick = onToggle,
        modifier = Modifier.fillMaxWidth().styledControl(shape),
        shape = shape,
        color = color.copy(alpha = if (checked) ROW_SELECTED_ALPHA else ROW_ALPHA).compositeOver(base),
        border = BorderStroke(1.dp, color.copy(alpha = BORDER_ALPHA)),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = if (compact) 2.dp else 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Checkbox(
                checked = checked,
                onCheckedChange = { onToggle() },
                colors = CheckboxDefaults.colors(checkedColor = color, checkmarkColor = Color.Black),
            )
            if (node != null) {
                NodeChip(node = node, onClick = { onToggle() })
            } else {
                Text(NodeAddress.numToDefaultId(num), style = MaterialTheme.typography.labelLarge)
            }
            Text(
                text =
                when {
                    node == null -> stringResource(Res.string.remote_read_unknown)
                    node.lastHeard > 0 -> formatAgo(node.lastHeard)
                    else -> ""
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f),
            )
            (listOf(list) + alsoOn).forEach { mark ->
                Icon(
                    imageVector = mark.icon,
                    contentDescription = stringResource(mark.label),
                    tint = mark.color(),
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    }
}
