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
@file:Suppress("ComposableParamOrder", "LongMethod")

package org.meshtastic.core.ui.component

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupPositionProvider
import androidx.compose.ui.window.PopupProperties
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.sos_button

/** Held shorter than this, the button counts as a tap and nothing big appears. */
internal const val SOS_HOLD_POPUP_DELAY_SECONDS = 0.15f

private const val PULSE_MS = 450
private const val PULSE_SCALE = 1.1f
private const val HALO_ALPHA = 0.35f

/** The middle of the window, wherever the button that opened it sits. */
private object WindowCenter : PopupPositionProvider {
    override fun calculatePosition(
        anchorBounds: IntRect,
        windowSize: IntSize,
        layoutDirection: LayoutDirection,
        popupContentSize: IntSize,
    ): IntOffset = IntOffset(
        (windowSize.width - popupContentSize.width) / 2,
        (windowSize.height - popupContentSize.height) / 2,
    )
}

/**
 * MT_SW: the big pulsing SOS button shown while the small one is held. It only shows: the finger stays on the button
 * that was pressed, and [progress] is the very value that one draws, so both lines close at the same moment.
 */
@Composable
internal fun SosHoldPopup(visible: Boolean, progress: () -> Float) {
    val position = remember { WindowCenter }
    PopupMotion(
        visible = visible,
        popup = {
            Popup(popupPositionProvider = position, properties = PopupProperties(focusable = false), content = it)
        },
    ) {
        SosHoldCard(progress)
    }
}

@Composable
private fun SosHoldCard(progress: () -> Float) {
    val pulse by
        rememberInfiniteTransition()
            .animateFloat(
                initialValue = 1f,
                targetValue = PULSE_SCALE,
                animationSpec = infiniteRepeatable(tween(PULSE_MS), RepeatMode.Reverse),
            )
    val corner = 40.dp
    val shape = RoundedCornerShape(corner)
    val look = nodeChipLook(SosRed, Color.White, shape).clip(shape)
    Box(
        modifier =
        Modifier.padding(24.dp)
            .graphicsLayer {
                scaleX = pulse
                scaleY = pulse
            }
            .background(SosRed.copy(alpha = HALO_ALPHA), RoundedCornerShape(corner + 14.dp))
            .padding(14.dp),
    ) {
        Box(
            modifier =
            look.size(width = 260.dp, height = 180.dp).drawWithContent {
                drawContent()
                drawSosRing(progress(), 10.dp.toPx(), corner.toPx())
            },
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = stringResource(Res.string.sos_button),
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
            )
        }
    }
}
