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
package org.meshtastic.core.ui.theme

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.platform.Typeface
import org.jetbrains.skia.FontMgr
import org.jetbrains.skia.FontSlant
import org.jetbrains.skia.FontStyle
import org.jetbrains.skia.FontWeight
import org.jetbrains.skia.FontWidth

actual fun systemFontNames(): List<String> = FontMgr.default
    .let { mgr -> (0 until mgr.familiesCount).map { mgr.getFamilyName(it) } }
    .filter { it.isNotBlank() && !it.startsWith(".") }
    .distinct()
    .sorted()

actual fun systemFontFamily(name: String, weight: Int): FontFamily? =
    FontMgr.default.matchFamilyStyle(name, FontStyle(FontWeight(weight), FontWidth.NORMAL, FontSlant.UPRIGHT))?.let {
        FontFamily(Typeface(it))
    }
