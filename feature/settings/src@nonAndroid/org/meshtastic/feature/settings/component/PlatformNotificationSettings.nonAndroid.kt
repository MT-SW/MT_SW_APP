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
package org.meshtastic.feature.settings.component

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.app_notifications
import org.meshtastic.core.resources.notification_settings_in_system
import org.meshtastic.core.ui.component.ListItem
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Notifications
import org.meshtastic.core.ui.util.rememberOpenAppSettings
import org.meshtastic.feature.settings.settingsPlatform

@Composable
internal actual fun PlatformNotificationSettings() {
    // iPhone/iPad keep the switches in the phone's own settings, so one row opens them; the others show the switches.
    if (!settingsPlatform.notificationToggles) {
        val openAppSettings = rememberOpenAppSettings()
        ExpressiveSection(title = stringResource(Res.string.app_notifications)) {
            ListItem(
                text = stringResource(Res.string.notification_settings_in_system),
                leadingIcon = MeshtasticIcons.Notifications,
            ) {
                openAppSettings()
            }
        }
    }
    NotificationTestSection()
}
