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
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.hops_away
import org.meshtastic.core.ui.icon.HopCount
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.theme.AppTheme

@Composable
fun HopsInfo(hops: Int, modifier: Modifier = Modifier, contentColor: Color = MaterialTheme.colorScheme.onSurface) {
    IconInfo(
        modifier = modifier,
        icon = MeshtasticIcons.HopCount,
        contentDescription = stringResource(Res.string.hops_away),
        label = stringResource(Res.string.hops_away),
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
 * has its own colour for every hop (green for one hop, through yellow and orange to red for seven). The other bars stay
 * grey.
 */
@Composable
fun HopsBars(hops: Int, modifier: Modifier = Modifier, contentColor: Color = MaterialTheme.colorScheme.onSurface) {
    val lit = hops.coerceIn(0, HOPS_BAR_COUNT)
    val off = secondaryContentColor(contentColor).copy(alpha = HOPS_BAR_OFF_ALPHA)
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
                    .background(if (isLit) HOP_COLORS[index] else off, RoundedCornerShape(HOPS_BAR_CORNER_DP.dp)),
            )
        }
    }
}

private val HOP_COLORS =
    listOf(
        Color(0xFF3DDC4A),
        Color(0xFF9BD93C),
        Color(0xFFD9C93A),
        Color(0xFFE8A13A),
        Color(0xFFE8782F),
        Color(0xFFE5532D),
        Color(0xFFD93636),
    )

private const val HOPS_BAR_COUNT = 7
private const val HOPS_BAR_OFF_ALPHA = 0.3f
private const val HOPS_BAR_GAP_DP = 2
private const val HOPS_BAR_WIDTH_DP = 4
private const val HOPS_BAR_HEIGHT_DP = 10
private const val HOPS_BAR_LIT_WIDTH_DP = 5
private const val HOPS_BAR_LIT_HEIGHT_DP = 14
private const val HOPS_BAR_CORNER_DP = 1
