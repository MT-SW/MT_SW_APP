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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.hops_away
import org.meshtastic.core.ui.icon.HopCount
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.theme.AppTheme
import org.meshtastic.core.ui.theme.StatusColors.StatusOrange
import org.meshtastic.core.ui.theme.StatusColors.StatusPurple
import org.meshtastic.core.ui.theme.StatusColors.StatusRed
import org.meshtastic.core.ui.theme.StatusColors.StatusYellow

@Composable
fun HopsInfo(
    hops: Int,
    modifier: Modifier = Modifier,
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
    showLabel: Boolean = true,
) {
    IconInfo(
        modifier = modifier,
        icon = MeshtasticIcons.HopCount,
        contentDescription = stringResource(Res.string.hops_away),
        label = if (showLabel) stringResource(Res.string.hops_away) else null,
        text = hops.toString(),
        contentColor = contentColor,
    )
}

@PreviewLightDark
@Composable
fun HopsInfoPreview() {
    AppTheme { HopsInfo(hops = 3) }
}

/**
 * MT_SW: the hop count as a row of seven narrow bars. Only the bar with the node's hop number is lit: it is taller and
 * has its own colour for every hop, taken from the app's status colours: yellow (1), orange (3), red (5) and purple
 * (7), with the hops in between mixed from their neighbours. The other bars stay grey.
 */
@Composable
fun HopsBars(hops: Int, modifier: Modifier = Modifier, contentColor: Color = MaterialTheme.colorScheme.onSurface) {
    val lit = hops.coerceIn(0, HOPS_BAR_COUNT)
    val off = secondaryContentColor(contentColor).copy(alpha = HOPS_BAR_OFF_ALPHA)
    val scheme = MaterialTheme.colorScheme
    val anchors = listOf(scheme.StatusYellow, scheme.StatusOrange, scheme.StatusRed, scheme.StatusPurple)
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(HOPS_BAR_GAP_DP.dp),
    ) {
        repeat(HOPS_BAR_COUNT) { index ->
            val isLit = index + 1 == lit
            Box(
                Modifier.size(
                    width = if (isLit) HOPS_BAR_LIT_WIDTH_DP.dp else HOPS_BAR_WIDTH_DP.dp,
                    height = if (isLit) HOPS_BAR_LIT_HEIGHT_DP.dp else HOPS_BAR_HEIGHT_DP.dp,
                )
                    .background(
                        if (isLit) hopColor(anchors, index) else off,
                        RoundedCornerShape(HOPS_BAR_CORNER_DP.dp),
                    ),
            )
        }
    }
}

/** Colour of the bar at [index] (0..6): the four anchors sit on bars 1, 3, 5 and 7, the others are mixed halfway. */
private fun hopColor(anchors: List<Color>, index: Int): Color {
    val position = index * (anchors.size - 1) / (HOPS_BAR_COUNT - 1).toFloat()
    val lower = position.toInt().coerceAtMost(anchors.size - 2)
    return lerp(anchors[lower], anchors[lower + 1], position - lower)
}

private const val HOPS_BAR_COUNT = 7
private const val HOPS_BAR_OFF_ALPHA = 0.3f
private const val HOPS_BAR_GAP_DP = 2
private const val HOPS_BAR_WIDTH_DP = 4
private const val HOPS_BAR_HEIGHT_DP = 10
private const val HOPS_BAR_LIT_WIDTH_DP = 5
private const val HOPS_BAR_LIT_HEIGHT_DP = 14
private const val HOPS_BAR_CORNER_DP = 1
