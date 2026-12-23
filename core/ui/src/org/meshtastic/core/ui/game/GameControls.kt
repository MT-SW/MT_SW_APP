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
package org.meshtastic.core.ui.game

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.pointer.AwaitPointerEventScope
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.PointerInputScope
import androidx.compose.ui.input.pointer.changedToUp
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChanged
import androidx.compose.ui.unit.dp
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.OutlinedButton

/** The keys a TV remote confirms with; its play/pause button starts and stops a game too. */
internal fun Key.isRemoteOk(): Boolean =
    this == Key.DirectionCenter || this == Key.Enter || this == Key.NumPadEnter || this == Key.MediaPlayPause

/** The widest the row of buttons under a board gets, so on a big screen they stay near each other. */
internal val GameButtonsWidth = 420.dp

/**
 * A button under a game board: it acts the moment a finger lands on it, not when the finger is lifted, and the finger
 * stays with it (the page under it does not scroll away). [onHold] tells when it is pressed and let go.
 */
@Composable
internal fun GameButton(
    onPress: () -> Unit,
    modifier: Modifier = Modifier,
    main: Boolean = false,
    enabled: Boolean = true,
    onHold: (Boolean) -> Unit = {},
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    content: @Composable RowScope.() -> Unit,
) {
    val press by rememberUpdatedState(onPress)
    val held by rememberUpdatedState(onHold)
    val touch =
        modifier.pointerInput(enabled) {
            if (!enabled) return@pointerInput
            awaitEachGesture {
                val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                held(true)
                press()
                try {
                    // Taking the lift too keeps the button's own click from acting a second time.
                    followFinger(down, PointerEventPass.Initial) {}
                } finally {
                    held(false)
                }
            }
        }
    // The click itself is left for a keyboard, a remote and a screen reader.
    if (main) {
        Button(
            onClick = onPress,
            modifier = touch,
            enabled = enabled,
            contentPadding = contentPadding,
            content = content,
        )
    } else {
        OutlinedButton(
            onClick = onPress,
            modifier = touch,
            enabled = enabled,
            contentPadding = contentPadding,
            content = content,
        )
    }
}

/**
 * A game board under a finger: [onDown] at once where it lands, then [onMove] while it moves. The finger belongs to the
 * board until it is lifted, so the page does not scroll away with it.
 */
internal suspend fun PointerInputScope.boardTouch(onDown: (Offset) -> Unit, onMove: (Offset) -> Unit = {}) {
    awaitEachGesture {
        val down = awaitFirstDown(requireUnconsumed = false)
        onDown(down.position)
        followFinger(down, PointerEventPass.Main) { onMove(it.position) }
    }
}

private suspend fun AwaitPointerEventScope.followFinger(
    down: PointerInputChange,
    pass: PointerEventPass,
    onMove: (PointerInputChange) -> Unit,
) {
    do {
        val change = awaitPointerEvent(pass).changes.firstOrNull { it.id == down.id } ?: return
        if (change.positionChanged()) {
            onMove(change)
            change.consume()
        } else if (change.changedToUp()) {
            change.consume()
        }
    } while (change.pressed)
}
