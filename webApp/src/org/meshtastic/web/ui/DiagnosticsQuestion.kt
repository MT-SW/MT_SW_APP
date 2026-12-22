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
package org.meshtastic.web.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.web_diag_body
import org.meshtastic.core.resources.web_diag_no
import org.meshtastic.core.resources.web_diag_title
import org.meshtastic.core.resources.web_diag_yes
import org.meshtastic.core.ui.component.AlertDialog
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.OutlinedButton

/** Asked once; the answer can be changed in the privacy settings. */
@Composable
internal fun DiagnosticsQuestion(onAnswer: (Boolean) -> Unit) {
    AlertDialog(
        onDismissRequest = {},
        title = { Text(stringResource(Res.string.web_diag_title)) },
        text = { Text(stringResource(Res.string.web_diag_body)) },
        confirmButton = { Button(onClick = { onAnswer(true) }) { Text(stringResource(Res.string.web_diag_yes)) } },
        dismissButton = {
            OutlinedButton(onClick = { onAnswer(false) }) { Text(stringResource(Res.string.web_diag_no)) }
        },
    )
}
