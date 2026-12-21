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
package org.meshtastic.desktop

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.window.ApplicationScope
import androidx.compose.ui.window.Tray
import androidx.compose.ui.window.TrayState
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.desktop_tray_quit
import org.meshtastic.core.resources.desktop_tray_show
import org.meshtastic.desktop.notification.DesktopOS
import org.meshtastic.desktop.tray.ROOT_ID
import org.meshtastic.desktop.tray.SniTrayEffect
import org.meshtastic.desktop.tray.TRAY_ICON_DARK
import org.meshtastic.desktop.tray.TRAY_ICON_LIGHT
import org.meshtastic.desktop.tray.TrayMenuItem

/**
 * The tray menu rows, one model for both tray backends so they cannot drift apart between platforms. MT_SW: the update
 * check is our own (AppUpdateService), so there is no update row here; [onSos] opens the SOS screen.
 */
@Composable
internal fun rememberTrayMenuItems(
    statusLine: String?,
    onShow: () -> Unit,
    onSos: () -> Unit,
    onQuit: () -> Unit,
): List<TrayMenuItem> {
    val showLabel = stringResource(Res.string.desktop_tray_show)
    val quitLabel = stringResource(Res.string.desktop_tray_quit)
    return buildList {
        if (statusLine != null) add(TrayMenuItem(statusLine, TRAY_STATUS_ID, onShow))
        add(TrayMenuItem(showLabel, TRAY_SHOW_ID, onShow))
        // The alarm itself is sent by holding the button on that screen. "SOS" needs no translation.
        add(TrayMenuItem("SOS", TRAY_SOS_ID, onSos))
        add(TrayMenuItem(quitLabel, TRAY_QUIT_ID, onQuit))
    }
}

private const val TRAY_STATUS_ID = ROOT_ID + 1
private const val TRAY_SOS_ID = ROOT_ID + 2
private const val TRAY_SHOW_ID = ROOT_ID + 3
private const val TRAY_QUIT_ID = ROOT_ID + 4

/** The tray icon: StatusNotifierItem on Linux, Compose's AWT tray elsewhere. */
@Composable
internal fun ApplicationScope.DesktopTray(
    trayState: TrayState,
    tooltip: String,
    menuItems: List<TrayMenuItem>,
    onShow: () -> Unit,
    onSniRegistrationChange: (Boolean) -> Unit,
) {
    if (DesktopOS.current() == DesktopOS.Linux) {
        // AWT's tray is XEmbed, which GNOME and Plasma only proxy — and the proxy drops clicks. Speak
        // StatusNotifierItem directly instead; Compose's Tray would just plant an inert icon here.
        SniTrayEffect(
            isDarkTheme = isSystemInDarkTheme(),
            title = APP_WINDOW_TITLE,
            tooltip = tooltip,
            menuItems = menuItems,
            onActivate = onShow,
            onRegistrationChange = onSniRegistrationChange,
        )
    } else {
        val icon = if (isSystemInDarkTheme()) TRAY_ICON_LIGHT else TRAY_ICON_DARK
        Tray(
            state = trayState,
            icon = svgPainterResource(icon, LocalDensity.current),
            tooltip = tooltip,
            onAction = onShow,
            menu = { menuItems.forEach { item -> Item(item.label, onClick = item.onClick) } },
        )
    }
}
