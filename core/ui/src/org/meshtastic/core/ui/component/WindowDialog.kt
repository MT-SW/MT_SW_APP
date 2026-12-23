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

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties

/**
 * A window of the system whose dimming of what lies under it follows [shown] (0 to 1). Left to itself the dimming is
 * there at once, while the window is still invisible, which looks like a sudden jump before the window appears.
 */
@Composable
internal expect fun DimmedDialog(
    onDismissRequest: () -> Unit,
    properties: DialogProperties,
    shown: () -> Float,
    content: @Composable () -> Unit,
)

/** A window that comes and goes with [motion], its dimming together with it. */
@Composable
internal fun WindowDialog(
    motion: WindowMotion,
    onDismissRequest: () -> Unit,
    properties: DialogProperties = DialogProperties(),
    content: @Composable () -> Unit,
) {
    DimmedDialog(onDismissRequest, properties, { motion.progress.value.coerceIn(0f, 1f) }) {
        // Started inside the window: started outside, its first moments passed before the window was on the screen.
        LaunchedEffect(motion) { motion.open() }
        content()
    }
}

/** [WindowDialog] with the width limits of a small window, in place of the Material `BasicAlertDialog`. */
@Composable
internal fun AlertWindow(
    motion: WindowMotion,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    properties: DialogProperties = DialogProperties(),
    content: @Composable () -> Unit,
) {
    WindowDialog(motion, onDismissRequest, properties) {
        Box(modifier = modifier.sizeIn(minWidth = 280.dp, maxWidth = 560.dp), propagateMinConstraints = true) {
            content()
        }
    }
}
