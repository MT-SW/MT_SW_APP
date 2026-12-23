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
package org.meshtastic.core.ui.util

import android.content.ActivityNotFoundException
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import co.touchlab.kermit.Logger
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.tv_picker_missing

/**
 * Starts a system picker (files, folders, pictures, camera). Many TVs have none, and starting it there would close the
 * app: a short message is shown instead.
 */
@Composable
fun <I> ActivityResultLauncher<I>.orExplain(): (I) -> Unit {
    val context = LocalContext.current
    val message = stringResource(Res.string.tv_picker_missing)
    return remember(this, context, message) {
        { input ->
            try {
                launch(input)
            } catch (e: ActivityNotFoundException) {
                Logger.w(e) { "Picker: this device has no app for it" }
                Toast.makeText(context, message, Toast.LENGTH_LONG).show()
            }
        }
    }
}
