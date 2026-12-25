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
package org.meshtastic.feature.connections.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.zacsweers.metrox.viewmodel.metroViewModel
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.mtsw_profile_already
import org.meshtastic.core.resources.mtsw_profile_copy
import org.meshtastic.core.resources.mtsw_profile_held
import org.meshtastic.core.resources.mtsw_profile_info
import org.meshtastic.core.resources.mtsw_profile_open_tab
import org.meshtastic.core.resources.mtsw_profile_open_window
import org.meshtastic.core.resources.mtsw_profile_question
import org.meshtastic.core.resources.mtsw_profile_start
import org.meshtastic.core.resources.mtsw_profile_title
import org.meshtastic.core.ui.component.ButtonRow
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.viewmodel.RadioChoice
import org.meshtastic.feature.connections.ProfileWindowViewModel

/**
 * MT_SW: under the card of a saved radio, opens it in a window or tab of its own (main window on a computer and in a
 * browser only), and says when another window is using it. [onDisconnect] makes this window let go of the radio.
 */
@Composable
fun ProfileWindowBar(slotId: Int, radio: RadioChoice?, onDisconnect: () -> Unit, modifier: Modifier = Modifier) {
    // A phone has no profiles and no other window.
    if (radio == null || (AppProfiles.windows == null && AppProfiles.isMain)) return
    val viewModel = metroViewModel<ProfileWindowViewModel>()
    val held by viewModel.heldElsewhere.collectAsStateWithLifecycle()
    // Null while no window is shown, else whether the profile is open already.
    var alreadyOpen by remember(slotId) { mutableStateOf<Boolean?>(null) }

    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        if (!radio.off && radio.address in held) {
            Text(
                text = stringResource(Res.string.mtsw_profile_held),
                modifier = Modifier.padding(8.dp),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center,
            )
        }
        val windows = AppProfiles.windows
        if (windows != null && AppProfiles.isMain) {
            ButtonRow {
                OutlinedButton(onClick = { viewModel.check(slotId) { alreadyOpen = it } }) {
                    Text(
                        stringResource(
                            if (windows.opensTabs) {
                                Res.string.mtsw_profile_open_tab
                            } else {
                                Res.string.mtsw_profile_open_window
                            },
                        ),
                    )
                }
                InfoButton(Res.string.mtsw_profile_title, Res.string.mtsw_profile_info)
            }
        }
    }

    val open = alreadyOpen ?: return
    val start = stringResource(Res.string.mtsw_profile_start)
    val copy = stringResource(Res.string.mtsw_profile_copy)
    fun choose(copyFromMain: Boolean) {
        alreadyOpen = null
        onDisconnect()
        viewModel.open(slotId, radio.address, radio.name, copyFromMain)
    }
    MeshtasticDialog(
        titleRes = Res.string.mtsw_profile_title,
        messageRes = if (open) Res.string.mtsw_profile_already else Res.string.mtsw_profile_question,
        choices = if (open) emptyMap() else mapOf(start to { choose(false) }, copy to { choose(true) }),
        onDismiss = { alreadyOpen = null },
    )
}
