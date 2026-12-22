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
@file:Suppress("UnusedParameter") // read by name inside the js() body

package org.meshtastic.web.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.browser.localStorage
import org.meshtastic.core.ui.component.AlertDialog
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.feature.settings.LanguagePickerDialog

private const val ASKED_KEY = "mtsw-language-asked"
private const val DEFAULT_LANGUAGE = "pl"

/** The browser's first language, read before the app overrides it. */
internal fun browserLanguage(): String = js("(navigator.language || '')")

private fun nativeName(tag: String): String = js("new Intl.DisplayNames([tag], { type: 'language' }).of(tag)")

/**
 * The first visit's language question: Polish by default, the browser's language offered beside it, and the full list
 * behind "other". Shown once per browser; the choice can be changed in the settings.
 */
@Composable
internal fun FirstRunLanguage(browserTag: String, onChoose: (String) -> Unit) {
    var asked by remember { mutableStateOf(localStorage.getItem(ASKED_KEY) != null) }
    var showAll by remember { mutableStateOf(false) }
    if (asked) return
    val choose = { tag: String ->
        localStorage.setItem(ASKED_KEY, "yes")
        asked = true
        onChoose(tag)
    }
    val suggested = browserTag.substringBefore('-').takeIf { it.isNotEmpty() && it != DEFAULT_LANGUAGE }
    if (showAll) {
        LanguagePickerDialog(onSelectLanguage = choose, onDismiss = { showAll = false })
        return
    }
    AlertDialog(
        onDismissRequest = {},
        title = { Text("Język · Language") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { choose(DEFAULT_LANGUAGE) }, modifier = Modifier.fillMaxWidth()) { Text("Polski") }
                suggested?.let { tag ->
                    OutlinedButton(onClick = { choose(tag) }, modifier = Modifier.fillMaxWidth()) {
                        Text(nativeName(tag))
                    }
                }
                OutlinedButton(onClick = { showAll = true }, modifier = Modifier.fillMaxWidth()) {
                    Text("Inny · Other…")
                }
            }
        },
        confirmButton = {},
    )
}
