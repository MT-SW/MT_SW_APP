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
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onSizeChanged
import co.touchlab.kermit.Logger
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.ui.component.rememberMotionScale
import kotlin.math.roundToInt

/**
 * The entrance of a conversation: the message field and the list are one body. Both rise by the same distance (the
 * height of the field) at the same time, so they never move against each other.
 */
@Stable
internal class ChatEntrance(val progress: Animatable<Float, AnimationVector1D>) {
    var distance by mutableIntStateOf(0)

    /** True once the conversation stands in its place. */
    val risen by derivedStateOf { progress.value >= 1f }
}

@Composable
internal fun rememberChatEntrance(conversation: String, ready: Boolean): ChatEntrance {
    val scale = rememberMotionScale(UiOptions.POP_MOTION_SCALE)
    // Each conversation rises anew, also when the same screen only switches to another one (a wide window).
    val entrance = remember(conversation) { ChatEntrance(Animatable(0f)) }
    LaunchedEffect(entrance, ready) {
        if (!ready) return@LaunchedEffect
        // Building the bubbles takes the first frames; a clock started with them would skip part of the movement.
        repeat(PREPARE_FRAMES) { withFrameNanos {} }
        Logger.i { "Wiadomości: rozmowa unosi się, czas ${(ENTRANCE_MS * scale).roundToInt()} ms" }
        entrance.progress.animateTo(1f, tween((ENTRANCE_MS * scale).roundToInt(), easing = FastOutSlowInEasing))
    }
    return entrance
}

internal fun Modifier.chatBar(entrance: ChatEntrance): Modifier = onSizeChanged {
    entrance.distance = it.height
}
    .chatList(entrance)

internal fun Modifier.chatList(entrance: ChatEntrance): Modifier = graphicsLayer {
    alpha = entrance.progress.value
    translationY = (1f - entrance.progress.value) * entrance.distance * RISE_SHARE
}

private const val ENTRANCE_MS = 500

/** How far below its place the conversation starts, in heights of the message field. */
private const val RISE_SHARE = 2f
private const val PREPARE_FRAMES = 2
