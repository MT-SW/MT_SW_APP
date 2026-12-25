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
@file:Suppress("TooManyFunctions")

package org.meshtastic.core.ui.component

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.meshtastic.core.model.UiOptions

/**
 * MT_SW: the hint over a button, shown inside a `TooltipBox`: a golden bar like the message bar instead of the white
 * label of the Material library. It grows out of the button under it.
 */
@Composable
fun HintBubble(text: String, modifier: Modifier = Modifier) {
    val scheme = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(CORNER_DP.dp)
    val decor = rememberDecorFor(scheme.primary, scheme.primary, enabled = true)
    val ms = rememberMotionMillis(GROW_MS, UiOptions.POP_MOTION_SCALE)
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) { if (ms <= 0) progress.snapTo(1f) else progress.animateTo(1f, tween(ms)) }
    Box(
        modifier
            .graphicsLayer {
                val p = progress.value
                val scale = START_SCALE + (1f - START_SCALE) * p
                scaleX = scale
                scaleY = scale
                alpha = p
                translationY = (1f - p) * RISE_DP.dp.toPx()
                // From the middle of the lower edge, where the button is.
                transformOrigin = TransformOrigin(MIDDLE, 1f)
            }
            .padding(ROOM_DP.dp)
            // The same surface as the message bar at the foot of the screen, so both are as see-through as each other.
            .then(
                if (decor.custom) {
                    Modifier.floatingBacking(shape, decor).decorated(decor, shape)
                } else {
                    Modifier.background(scheme.surface, shape).border(EDGE_DP.dp, scheme.primary, shape)
                },
            ),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = decor.outline?.text ?: scheme.primary,
            textAlign = TextAlign.Center,
            modifier = Modifier.widthIn(max = MAX_WIDTH_DP.dp).padding(horizontal = 14.dp, vertical = 8.dp),
        )
    }
}

private const val MIDDLE = 0.5f
private const val CORNER_DP = 16
private const val GROW_MS = 450
private const val START_SCALE = 0.35f
private const val RISE_DP = 14
private const val ROOM_DP = 4
private const val EDGE_DP = 1.5f
private const val MAX_WIDTH_DP = 260
