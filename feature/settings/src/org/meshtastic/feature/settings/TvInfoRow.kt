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
package org.meshtastic.feature.settings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.close
import org.meshtastic.core.resources.tv_info_body
import org.meshtastic.core.resources.tv_info_summary
import org.meshtastic.core.resources.tv_info_title
import org.meshtastic.core.ui.component.ListItem
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.StyledCard
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.QrCode
import org.meshtastic.core.ui.util.LocalTvMode

/** Shown on a TV only: what a TV does not allow, or does differently, in plain words. */
@Composable
internal fun TvInfoRow() {
    if (!LocalTvMode.current) return
    var open by remember { mutableStateOf(false) }
    StyledCard {
        ListItem(
            text = stringResource(Res.string.tv_info_title),
            supportingText = stringResource(Res.string.tv_info_summary),
            leadingIcon = MeshtasticIcons.QrCode,
            onClick = { open = true },
        )
    }
    if (open) {
        MeshtasticDialog(
            title = stringResource(Res.string.tv_info_title),
            message = stringResource(Res.string.tv_info_body),
            dismissText = stringResource(Res.string.close),
            onDismiss = { open = false },
        )
    }
}
