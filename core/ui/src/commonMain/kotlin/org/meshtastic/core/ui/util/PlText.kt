/*
 * Copyright (c) 2025-2026 Meshtastic LLC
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
package org.meshtastic.core.ui.util

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

/**
 * Texts that the code builds outside of a window (reports, lists of labels): the code keeps the Polish wording as the
 * key and [tr] gives the text in the language of the app. A screen fills the table with [ProvidePlTexts] while it is
 * shown; a text that is not in the table is returned as it is.
 */
object PlText {
    private var table: Map<String, String> = emptyMap()

    fun fill(texts: Map<String, String>) {
        if (texts.isNotEmpty()) table = table + texts
    }

    fun translate(key: String, args: Array<out Any?>): String {
        var text = table[key] ?: key
        args.forEachIndexed { index, value -> text = text.replace("%${index + 1}\$s", value.toString()) }
        return text
    }
}

/** The text for [key] (the Polish wording) in the language of the app, with %1$s, %2$s... replaced by [args]. */
fun tr(key: String, vararg args: Any?): String = PlText.translate(key, args)

/** Fills the table of [tr] for the screen that is shown, in the language that is on now. */
@Composable
fun ProvidePlTexts(entries: Map<String, StringResource>) {
    PlText.fill(entries.mapValues { (_, resource) -> stringResource(resource) })
}
