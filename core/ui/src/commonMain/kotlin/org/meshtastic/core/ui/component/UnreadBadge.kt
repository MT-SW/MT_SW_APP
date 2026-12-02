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

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.ui.theme.StatusColors.StatusDisconnected
import org.meshtastic.core.ui.theme.rememberUiOptions

private const val UNREAD_BADGE_MAX = 99
private const val UNREAD_BADGE_SIZE_DP = 16
private const val UNREAD_BADGE_TEXT_SP = 9
private const val UNREAD_BADGE_LONG_TEXT_SP = 7
private const val UNREAD_BADGE_OUTLINE_DP = 1f
private const val UNREAD_BADGE_GLOW = 0.5f
private const val UNREAD_BADGE_TEXT_MIX = 0.25f

/**
 * MT_SW: the small circle with the number of unread messages, in the red of the app and in the look of the buttons
 * chosen in "Look" (the default: a thin outline on glass with a soft glow; glass: filled glossy red; classic: plain
 * red). A solid pane lies under it, so an icon below does not shine through. Over [max] it shows "[max]+".
 */
@Composable
fun UnreadBadge(count: Int, modifier: Modifier = Modifier, max: Int = UNREAD_BADGE_MAX) {
    val scheme = MaterialTheme.colorScheme
    val red = scheme.StatusDisconnected
    val style = rememberUiOptions()[UiOptions.BUTTON_STYLE]
    val text = if (count > max) "$max+" else count.toString()
    val look =
        when (style) {
            UiOptions.BUTTON_STYLE_OUTLINE_GLASS ->
                Modifier.background(scheme.surface, CircleShape)
                    .outlineGlassSurface(
                        CircleShape,
                        FilledDecor(
                            outline =
                            OutlineGlassLook(
                                accent = red,
                                active = true,
                                text = lerp(red, scheme.onSurface, UNREAD_BADGE_TEXT_MIX),
                                disabledText = scheme.onSurface,
                            ),
                            outlineWidthDp = UNREAD_BADGE_OUTLINE_DP,
                            glow = UNREAD_BADGE_GLOW,
                        ),
                    )

            UiOptions.BUTTON_STYLE_GLASS -> Modifier.glassSurface(CircleShape, red)

            else -> Modifier.background(red, CircleShape)
        }
    val textColor =
        if (style == UiOptions.BUTTON_STYLE_OUTLINE_GLASS) {
            lerp(red, scheme.onSurface, UNREAD_BADGE_TEXT_MIX)
        } else {
            Color.White
        }
    // A fixed square, so it is always a circle; the text has no line padding, so it cannot make it taller.
    val fontSize = if (text.length > 2) UNREAD_BADGE_LONG_TEXT_SP else UNREAD_BADGE_TEXT_SP
    Box(modifier = modifier.size(UNREAD_BADGE_SIZE_DP.dp).then(look), contentAlignment = Alignment.Center) {
        Text(
            text = text,
            style =
            TextStyle(
                fontSize = fontSize.sp,
                lineHeight = fontSize.sp,
                fontWeight = FontWeight.Bold,
                color = textColor,
                lineHeightStyle = LineHeightStyle(LineHeightStyle.Alignment.Center, LineHeightStyle.Trim.Both),
            ),
            maxLines = 1,
            softWrap = false,
        )
    }
}
