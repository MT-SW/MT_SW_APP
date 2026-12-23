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

// A page cannot change the icon of the installed app, only the one of its tab; index.html puts it back after a reload.
actual fun applyAppIcon(style: String) {
    val flat = style.startsWith("flat-")
    val file =
        when (style.removePrefix("flat-")) {
            "standard" -> if (flat) "icon_flat" else "icon"
            "dark" -> if (flat) "icon_dark_flat" else "icon_dark"
            "clear" -> "icon_clear"
            "tinted" -> "icon_tinted"
            else -> null
        }
    setTabIcon(file?.let { "icons/$it.png" } ?: "favicon.svg")
}

@Suppress("UnusedParameter") // read by name inside the js() body
private fun setTabIcon(path: String): Unit =
    js(
        """{
        try { localStorage.setItem('mtsw-icon', path); } catch (e) {}
        const link = document.querySelector('link[rel="icon"]');
        if (link) { link.type = path.endsWith('.svg') ? 'image/svg+xml' : 'image/png'; link.href = path; }
    }""",
    )
