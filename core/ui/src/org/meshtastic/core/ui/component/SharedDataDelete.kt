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
package org.meshtastic.core.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.delete
import org.meshtastic.core.resources.mtsw_shared_delete_text
import org.meshtastic.core.resources.mtsw_shared_delete_title

/**
 * MT_SW: deleting data that every window uses (AI models, terrain, buildings). In a separate window it asks first; in
 * the main one and on a phone [delete] runs at once, as before.
 */
@Composable
fun sharedDataDelete(delete: () -> Unit): () -> Unit {
    var asking by remember { mutableStateOf(false) }
    if (asking) {
        MeshtasticDialog(
            titleRes = Res.string.mtsw_shared_delete_title,
            messageRes = Res.string.mtsw_shared_delete_text,
            confirmTextRes = Res.string.delete,
            onConfirm = {
                asking = false
                delete()
            },
            onDismiss = { asking = false },
        )
    }
    return { if (AppProfiles.isMain) delete() else asking = true }
}
