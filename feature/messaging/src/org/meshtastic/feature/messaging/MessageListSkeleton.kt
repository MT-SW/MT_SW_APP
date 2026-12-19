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
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import co.touchlab.kermit.Logger

/**
 * Soft placeholder bubbles shown while a conversation slides in, in place of the message list that is drawn once the
 * screen has settled. They breathe slowly, line up at the bottom like the real messages and cost almost nothing.
 */
@Composable
internal fun MessageListSkeleton(modifier: Modifier = Modifier) {
    LaunchedEffect(Unit) { Logger.d { "Messages: skeleton shown while the screen slides in" } }
    val pulse =
        rememberInfiniteTransition(label = "messageSkeleton")
            .animateFloat(
                initialValue = SKELETON_ALPHA_LOW,
                targetValue = SKELETON_ALPHA_HIGH,
                animationSpec = infiniteRepeatable(tween(SKELETON_PULSE_MS, easing = LinearEasing), RepeatMode.Reverse),
                label = "messageSkeletonPulse",
            )
    val color = MaterialTheme.colorScheme.onSurface
    Column(
        modifier = modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.Bottom),
    ) {
        SKELETON_WIDTHS.forEachIndexed { index, share ->
            val fromMe = index % 2 == 1
            Box(Modifier.fillMaxWidth()) {
                Box(
                    Modifier.fillMaxWidth(share)
                        .height(SKELETON_BUBBLE_DP.dp)
                        .align(if (fromMe) Alignment.CenterEnd else Alignment.CenterStart)
                        .alpha(pulse.value)
                        .background(color, RoundedCornerShape(SKELETON_CORNER_DP.dp)),
                )
            }
        }
    }
}

private val SKELETON_WIDTHS = listOf(0.55f, 0.7f, 0.4f, 0.65f, 0.5f, 0.6f)
private const val SKELETON_ALPHA_LOW = 0.10f
private const val SKELETON_ALPHA_HIGH = 0.20f
private const val SKELETON_PULSE_MS = 900
private const val SKELETON_BUBBLE_DP = 44
private const val SKELETON_CORNER_DP = 18

/** The message list shows up with a fade and a short rise (a fixed time), so the messages are there as soon as the screen stops. */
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
