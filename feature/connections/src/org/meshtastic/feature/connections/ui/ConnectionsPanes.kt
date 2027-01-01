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
package org.meshtastic.feature.connections.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.movableContentOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.meshtastic.core.ui.component.AdaptiveTwoPane
import org.meshtastic.core.ui.component.LocalFloatingBarInset
import org.meshtastic.core.ui.component.isAdaptiveTwoPaneSplit
import org.meshtastic.core.ui.component.rememberShadowInset
import org.meshtastic.core.ui.component.verticalScrollWithBar

/**
 * Lays the connection [header] and the [deviceList] side by side in a wide window, and otherwise hands the header to
 * the list as its first item, so one scroll reaches everything at any font scale. Without the list ([listShown] false)
 * the header scrolls on its own.
 */
@Composable
internal fun ConnectionsPanes(
    paddingValues: PaddingValues,
    fabClearance: Dp,
    header: @Composable ColumnScope.() -> Unit,
    deviceList: @Composable (Modifier, PaddingValues, (@Composable () -> Unit)?) -> Unit,
    listShown: Boolean = true,
) {
    // Not movable: a list item composes at layout, too late to claim movable content, and Compose crashes when the
    // split pane that held it is already gone.
    val headerColumn: @Composable (Modifier) -> Unit = { headerModifier ->
        Column(modifier = headerModifier, verticalArrangement = Arrangement.spacedBy(HeaderItemSpacing)) { header() }
    }

    // Movable so the list's state survives a fold or resize across the breakpoint.
    val currentDeviceList by rememberUpdatedState(deviceList)
    val movableDeviceList = remember {
        movableContentOf<Modifier, PaddingValues, (@Composable () -> Unit)?> { listModifier, listPadding, listHeader ->
            currentDeviceList(listModifier, listPadding, listHeader)
        }
    }

    val barInset = LocalFloatingBarInset.current
    if (!listShown) {
        headerColumn(
            Modifier.fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .verticalScrollWithBar(rememberScrollState())
                .padding(top = 20.dp, bottom = barInset),
        )
    } else if (isAdaptiveTwoPaneSplit()) {
        // The room the shadows and the glow of the elements need at the sides of each pane; it is taken from the
        // empty margins, so the elements keep their width and place.
        val room = rememberShadowInset()
        Column(
            modifier =
            Modifier.fillMaxSize()
                .padding(paddingValues)
                .padding(start = (16.dp - room).coerceAtLeast(0.dp), end = (16.dp - room).coerceAtLeast(0.dp)),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Spacer(modifier = Modifier.height(4.dp))
            // Each pane scrolls on its own, so a tall header (large font scale) can't push its own actions
            // off screen.
            AdaptiveTwoPane(
                firstPaneSideRoom = room,
                first = {
                    // The pane is wider by the room for shadows (taken from the margin and the gap), and the content
                    // is inset by the same amount, so the buttons keep their width and place.
                    headerColumn(Modifier.verticalScrollWithBar(rememberScrollState()).padding(horizontal = room))
                },
                second = {
                    movableDeviceList(
                        Modifier.weight(1f).fillMaxWidth(),
                        PaddingValues(bottom = barInset + fabClearance),
                        null,
                    )
                },
            )
        }
    } else {
        val layoutDirection = LocalLayoutDirection.current
        movableDeviceList(
            Modifier.fillMaxSize().consumeWindowInsets(paddingValues),
            PaddingValues(
                start = paddingValues.calculateStartPadding(layoutDirection) + 16.dp,
                top = paddingValues.calculateTopPadding() + 20.dp,
                end = paddingValues.calculateEndPadding(layoutDirection) + 16.dp,
                bottom = paddingValues.calculateBottomPadding() + barInset + fabClearance,
            ),
        ) {
            headerColumn(Modifier)
        }
    }
}
