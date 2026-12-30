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
package org.meshtastic.feature.node.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.DeviceHardware
import org.meshtastic.core.model.HardwareSupportTier
import org.meshtastic.core.model.supportTier
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.device_picture_enlarge
import org.meshtastic.core.resources.ic_unverified
import org.meshtastic.core.resources.supported
import org.meshtastic.core.resources.supported_by_community
import org.meshtastic.core.resources.supported_by_maker
import org.meshtastic.core.ui.component.DeviceHardwareImage
import org.meshtastic.core.ui.component.unlistedDeviceHardware
import org.meshtastic.core.ui.component.DeviceImageViewer
import org.meshtastic.core.ui.component.hasFullDeviceDrawing
import org.meshtastic.core.ui.component.mainActionShadow
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Verified
import org.meshtastic.core.ui.icon.Wrench
import org.meshtastic.core.ui.icon.ZoomIn
import org.meshtastic.core.ui.theme.StatusColors.StatusGreen
import org.meshtastic.core.ui.theme.StatusColors.StatusRed
import org.meshtastic.core.ui.theme.StatusColors.StatusSky

/**
 * Device "hero" section showing the hardware image, device name, and support status. Used as the top section of the
 * combined node identity card.
 */
@Composable
internal fun DeviceHeroSection(
    bgColor: Long,
    deviceHardware: DeviceHardware,
    reportedTarget: String?,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        var showPicture by remember(deviceHardware) { mutableStateOf(false) }
        DeviceAvatar(bgColor, deviceHardware, size = 80, onClick = { showPicture = true })
        if (showPicture) {
            DeviceImageViewer(deviceHardware, onDismiss = { showPicture = false })
        }

        Spacer(Modifier.width(16.dp))

        Column {
            val deviceText = reportedTarget?.let { "${deviceHardware.displayName} ($it)" } ?: deviceHardware.displayName
            Text(
                text = deviceText,
                style = MaterialTheme.typography.titleMediumEmphasized,
                color = colorScheme.onSurface,
            )
            Spacer(Modifier.height(4.dp))
            SupportStatusBadge(deviceHardware.supportTier)
        }
    }
}

/**
 * MT_SW: hardware that is not on the device list (a private or home-made radio): the drawing of its model if we have one,
 * else of an unknown board, with nothing to name. Only a drawing with a fuller version can be enlarged.
 */
@Composable
internal fun UnknownDeviceSection(
    bgColor: Long,
    hwModel: Int,
    reportedTarget: String?,
    modifier: Modifier = Modifier,
) {
    val hardware = remember(hwModel, reportedTarget) { unlistedDeviceHardware(hwModel, reportedTarget) }
    if (hasFullDeviceDrawing(hardware)) {
        var showPicture by remember(hardware) { mutableStateOf(false) }
        Box(modifier = modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
            DeviceAvatar(bgColor, hardware, size = 80, onClick = { showPicture = true })
        }
        if (showPicture) DeviceImageViewer(hardware, onDismiss = { showPicture = false })
        return
    }
    Box(
        modifier =
        modifier
            .padding(horizontal = 20.dp, vertical = 12.dp)
            .size(80.dp)
            .clip(CircleShape)
            .background(color = Color(bgColor).copy(alpha = .5f), shape = CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        DeviceHardwareImage(
            hardware,
            Modifier.fillMaxSize().padding(12.dp),
            contentScale = ContentScale.Inside,
        )
    }
}

/**
 * The device illustration in a round plate of the node's color, with a small magnifier button in the corner saying that
 * the picture can be enlarged. A tap on either does it.
 */
@Composable
private fun DeviceAvatar(bgColor: Long, deviceHardware: DeviceHardware, onClick: () -> Unit, size: Int = 64) {
    Box(modifier = Modifier.size(size.dp)) {
        Box(
            modifier =
            Modifier.fillMaxSize()
                .clip(CircleShape)
                .background(color = Color(bgColor).copy(alpha = .5f), shape = CircleShape)
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center,
        ) {
            DeviceHardwareImage(
                deviceHardware,
                Modifier.fillMaxSize().padding(12.dp),
                contentScale = ContentScale.Inside,
                contentDescription = deviceHardware.displayName,
            )
        }
        Icon(
            imageVector = MeshtasticIcons.ZoomIn,
            contentDescription = stringResource(Res.string.device_picture_enlarge),
            tint = colorScheme.onSurfaceVariant,
            modifier =
            Modifier.align(Alignment.BottomEnd)
                .size(28.dp)
                .mainActionShadow(CircleShape)
                .clip(CircleShape)
                .background(colorScheme.surfaceContainerHighest)
                .clickable(onClick = onClick)
                .padding(5.dp),
        )
    }
}

@Composable
private fun SupportStatusBadge(tier: HardwareSupportTier) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
        Icon(
            imageVector =
            when (tier) {
                HardwareSupportTier.SUPPORTED -> MeshtasticIcons.Verified

                HardwareSupportTier.MAKER -> MeshtasticIcons.Wrench

                HardwareSupportTier.COMMUNITY ->
                    org.jetbrains.compose.resources.vectorResource(Res.drawable.ic_unverified)
            },
            contentDescription = null,
            modifier = Modifier.size(14.dp),
            tint =
            when (tier) {
                HardwareSupportTier.SUPPORTED -> colorScheme.StatusGreen
                HardwareSupportTier.MAKER -> colorScheme.StatusSky
                HardwareSupportTier.COMMUNITY -> colorScheme.StatusRed
            },
        )
        Spacer(Modifier.width(4.dp))
        Text(
            text =
            when (tier) {
                HardwareSupportTier.SUPPORTED -> stringResource(Res.string.supported)
                HardwareSupportTier.MAKER -> stringResource(Res.string.supported_by_maker)
                HardwareSupportTier.COMMUNITY -> stringResource(Res.string.supported_by_community)
            },
            style = MaterialTheme.typography.labelSmall,
            color = colorScheme.onSurfaceVariant,
        )
    }
}
