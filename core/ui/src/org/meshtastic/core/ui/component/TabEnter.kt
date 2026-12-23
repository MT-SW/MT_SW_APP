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
package org.meshtastic.core.ui.component

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import org.meshtastic.core.model.UiOptions
import kotlin.math.roundToInt

/**
 * What a row of tabs switches comes in from the side of the chosen tab, fading in, instead of being swapped in one
 * frame. Nothing moves when the screen is first shown.
 */
@Composable
fun Modifier.tabEnter(index: Int): Modifier {
    val scale = rememberMotionScale(UiOptions.PAGE_MOTION_SCALE)
    val last = remember { LastTab(index) }
    // Made together with the new content, so there is no frame where it stands in place before it starts to move.
    val progress = remember(index) { Animatable(if (last.index == index) 1f else 0f) }
    val side = remember(index) { if (index >= last.index) 1f else -1f }
    LaunchedEffect(progress) {
        last.index = index
        progress.animateTo(1f, tween((TAB_MS * scale).roundToInt(), easing = FastOutSlowInEasing))
    }
    return graphicsLayer {
        alpha = progress.value
        translationX = (1f - progress.value) * side * TAB_SHIFT.toPx()
    }
}

private class LastTab(var index: Int)

private const val TAB_MS = 320
private val TAB_SHIFT = 48.dp
