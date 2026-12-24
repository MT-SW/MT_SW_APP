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

import androidx.compose.foundation.lazy.LazyListLayoutInfo
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import co.touchlab.kermit.Logger
import kotlin.math.abs

/** A message that moves this far between two frames has hopped; a smooth movement makes much smaller steps. */
private val HOP = 24.dp

/**
 * MT_SW: writes to the log every hop of the message list that no finger caused: how far, what changed its height and in
 * what state the list was. Only numbers, nothing of the messages themselves.
 */
@Composable
internal fun LogMessageJumps(listState: LazyListState, context: () -> String) {
    val hopPx = with(LocalDensity.current) { HOP.roundToPx() }
    val describe by rememberUpdatedState(context)
    LaunchedEffect(listState, hopPx) {
        var before: LazyListLayoutInfo? = null
        snapshotFlow { listState.layoutInfo }
            .collect { now ->
                val old = before
                before = now
                if (old == null || listState.isScrollInProgress) return@collect
                val previous = old.visibleItemsInfo.associateBy { it.key }
                val hop =
                    now.visibleItemsInfo
                        .mapNotNull { item -> previous[item.key]?.let { item.offset - it.offset } }
                        .maxByOrNull { abs(it) } ?: 0
                val window = now.viewportSize.height - old.viewportSize.height
                if (abs(hop) < hopPx && abs(window) < hopPx) return@collect
                val heights =
                    now.visibleItemsInfo.mapNotNull { item ->
                        val was = previous[item.key]?.size
                        if (was == item.size) null else "${item.index}:${was ?: "nowy"}>${item.size}"
                    }
                Logger.i {
                    "Wiadomości: skok listy o $hop px, okno listy $window px, wysokości $heights, " +
                        "lista ${listState.firstVisibleItemIndex}/${listState.firstVisibleItemScrollOffset}, " +
                        describe()
                }
            }
    }
}
