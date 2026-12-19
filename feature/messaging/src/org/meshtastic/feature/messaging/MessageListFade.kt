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

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp

/** The message list shows up with a fade and a short rise (a fixed time), once it is in its place. */
@Composable
internal fun Modifier.quickFadeIn(ready: Boolean): Modifier {
    val fade = remember { Animatable(0f) }
    LaunchedEffect(ready) {
        if (ready) fade.animateTo(1f, tween(QUICK_FADE_MS, easing = FastOutSlowInEasing))
    }
    return graphicsLayer {
        alpha = fade.value
        translationY = (1f - fade.value) * RISE_DP.dp.toPx()
    }
}

private const val QUICK_FADE_MS = 380
private const val RISE_DP = 28
