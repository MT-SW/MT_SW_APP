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
package org.meshtastic.core.common.util

// A browser on a computer behaves like the desktop app (mouse, wide window); on a phone or tablet it does not. iPadOS
// Safari calls itself a Mac, so touch support settles that case.
actual val isDesktopPlatform: Boolean = runsOnComputer()

private fun runsOnComputer(): Boolean = js(
    "typeof navigator !== 'undefined' && !/Android|iPhone|iPad|iPod|Mobile/i.test(navigator.userAgent) && " +
        "!(/Macintosh/.test(navigator.userAgent) && navigator.maxTouchPoints > 1)",
)
