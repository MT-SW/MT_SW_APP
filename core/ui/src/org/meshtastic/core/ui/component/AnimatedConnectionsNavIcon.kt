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
@file:Suppress("ModifierMissing")

package org.meshtastic.core.ui.component

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.conflate
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.DeviceType
import org.meshtastic.core.model.MeshActivity
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.node_list_help_activity_note
import org.meshtastic.core.resources.node_list_help_activity_receive
import org.meshtastic.core.resources.node_list_help_activity_transmit
import org.meshtastic.core.ui.theme.StatusColors.StatusReceive
import org.meshtastic.core.ui.theme.StatusColors.StatusTransmit
import org.meshtastic.sdk.ConnectionState

/**
 * A wrapper around [ConnectionsNavIcon] that adds a blinking glow effect when there is mesh activity (Send/Receive).
 */
@Composable
fun AnimatedConnectionsNavIcon(
    connectionState: ConnectionState,
    deviceType: DeviceType?,
    meshActivityFlow: Flow<MeshActivity>,
    modifier: Modifier = Modifier,
) {
    val colorScheme = androidx.compose.material3.MaterialTheme.colorScheme
    var currentGlowColor by remember { mutableStateOf(Color.Transparent) }
    val animatedGlowAlpha = remember { Animatable(0f) }

    val sendColor = colorScheme.StatusTransmit
    val receiveColor = colorScheme.StatusReceive

    LaunchedEffect(meshActivityFlow, colorScheme) {
        meshActivityFlow.conflate().collect { activity ->
            val newTargetColor =
                when (activity) {
                    is MeshActivity.Send -> sendColor
                    is MeshActivity.Receive -> receiveColor
                }

            currentGlowColor = newTargetColor

            // Suspend the collection until the animation finishes.
            // conflate() will drop any fast events that arrive during this 1-second animation.
            animatedGlowAlpha.stop()
            animatedGlowAlpha.snapTo(1.0f)
            animatedGlowAlpha.animateTo(
                targetValue = 0.0f,
                animationSpec = tween(durationMillis = 1000, easing = LinearEasing),
            )
        }
    }

    Box(
        modifier =
        modifier.graphicsLayer().drawWithCache {
            val glowRadius = size.minDimension
            val glowBrush =
                Brush.radialGradient(
                    colors =
                    listOf(
                        currentGlowColor.copy(alpha = 0.8f),
                        currentGlowColor.copy(alpha = 0.4f),
                        Color.Transparent,
                    ),
                    center = Offset(size.width / 2, size.height / 2),
                    radius = glowRadius,
                )
            onDrawWithContent {
                drawContent()
                val alpha = animatedGlowAlpha.value
                if (alpha > 0f) {
                    drawCircle(brush = glowBrush, radius = glowRadius, alpha = alpha, blendMode = BlendMode.Screen)
                }
            }
        },
    ) {
        val baseTint = getTint(connectionState)
        val blendedTint = lerp(baseTint, currentGlowColor, animatedGlowAlpha.value)

        ConnectionsNavIcon(connectionState = connectionState, deviceType = deviceType, tintOverride = blendedTint)
    }
}

/** Compact color-swatch + label row, matching [SecurityLegendItems]'s row shape but for a plain color, not a glyph. */
@Composable
private fun ActivityLegendRow(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(32.dp), contentAlignment = Alignment.Center) {
            Box(modifier = Modifier.size(16.dp).background(color, CircleShape))
        }
        Text(text = label, style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(start = 12.dp))
    }
}

/** The two mesh-activity glow colors [AnimatedConnectionsNavIcon] blinks briefly on — for the node list help sheet. */
@Composable
fun ConnectionActivityLegendItems() {
    val colorScheme = MaterialTheme.colorScheme
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        ActivityLegendRow(
            color = colorScheme.StatusTransmit,
            label = stringResource(Res.string.node_list_help_activity_transmit),
        )
        ActivityLegendRow(
            color = colorScheme.StatusReceive,
            label = stringResource(Res.string.node_list_help_activity_receive),
        )
        Text(
            text = stringResource(Res.string.node_list_help_activity_note),
            style = MaterialTheme.typography.bodySmall,
            color = colorScheme.onSurfaceVariant,
        )
    }
}
