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
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.ui.theme.rememberUiOptions

/**
 * What a row of tabs at the top switches comes in exactly like a tab of the bottom bar: the same style, pace and
 * distances from the screen transition settings (see [tabEnterMotion]). Nothing moves when the screen is first shown.
 */
@Composable
fun Modifier.tabEnter(index: Int): Modifier {
    val options = rememberUiOptions()
    val motion =
        tabEnterMotion(options[UiOptions.PAGE_MOTION_STYLE], options[UiOptions.PAGE_MOTION_SCALE]) ?: return this
    val last = remember { LastTab(index) }
    // Made together with the new content, so there is no frame where it stands in place before it starts to move.
    val progress = remember(index) { Animatable(if (last.index == index) 1f else 0f) }
    LaunchedEffect(progress) {
        last.index = index
        progress.animateTo(1f, tween(motion.millis, motion.delayMillis, motion.easing))
    }
    return graphicsLayer {
        val left = 1f - progress.value
        alpha = progress.value
        translationY = size.height * motion.rise * left
        scaleX = 1f - motion.shrink * left
        scaleY = 1f - motion.shrink * left
    }
}

private class LastTab(var index: Int)
