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

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import co.touchlab.kermit.Logger
import kotlinx.coroutines.delay
import org.meshtastic.core.model.UiOptions
import kotlin.math.roundToInt
import kotlin.time.TimeSource

/**
 * False while the screen is still sliding in, true once the transition has run its course (at once when the screen
 * animations are off). A heavy screen draws its cards and charts only after this, so the first frames of the slide have
 * all the power to themselves instead of competing with the content being built.
 */
@Composable
fun rememberScreenSettled(fraction: Float = 1f): Boolean {
    val scale = rememberMotionScale(UiOptions.PAGE_MOTION_SCALE)
    var settled by remember { mutableStateOf(scale <= 0f) }
    LaunchedEffect(scale) {
        if (!settled) {
            val waitMs = (ENTER_MS * scale * fraction).roundToInt().toLong()
            delay(waitMs)
            settled = true
            ScreenFacts.settledAt = TimeSource.Monotonic.markNow()
            Logger.d { "Screen settled after $waitMs ms, the heavy parts are drawn now" }
        }
    }
    return settled
}
