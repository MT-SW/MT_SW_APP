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

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.zacsweers.metrox.viewmodel.metroViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.common.profile.PlaceView
import org.meshtastic.core.common.profile.RadioClaimControls
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.connect
import org.meshtastic.core.resources.mtsw_profile_already
import org.meshtastic.core.resources.mtsw_profile_close_tab
import org.meshtastic.core.resources.mtsw_profile_close_window
import org.meshtastic.core.resources.mtsw_profile_copy
import org.meshtastic.core.resources.mtsw_profile_elsewhere_tab
import org.meshtastic.core.resources.mtsw_profile_elsewhere_window
import org.meshtastic.core.resources.mtsw_profile_info
import org.meshtastic.core.resources.mtsw_profile_main_tab
import org.meshtastic.core.resources.mtsw_profile_main_window
import org.meshtastic.core.resources.mtsw_profile_open_tab
import org.meshtastic.core.resources.mtsw_profile_open_window
import org.meshtastic.core.resources.mtsw_profile_other_tab
import org.meshtastic.core.resources.mtsw_profile_other_window
import org.meshtastic.core.resources.mtsw_profile_place_tab
import org.meshtastic.core.resources.mtsw_profile_place_window
import org.meshtastic.core.resources.mtsw_profile_question
import org.meshtastic.core.resources.mtsw_profile_start
import org.meshtastic.core.resources.mtsw_profile_title
import org.meshtastic.core.resources.radio_chooser_disconnect
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.viewmodel.RadioChoice
import org.meshtastic.feature.connections.ProfileWindowViewModel

/** True where a saved radio can have a window or tab of its own: the main window on a computer and in a browser. */
internal val offersProfileWindows: Boolean
    get() = AppProfiles.windows != null && AppProfiles.isMain

/** MT_SW: says in which window (or browser tab) the device of this place is shown right now. */
@Composable
internal fun ShownWhereText(view: PlaceView, modifier: Modifier = Modifier) {
    val tabs = AppProfiles.windows?.opensTabs == true
    val text =
        when {
            // In the main window every other one is a separate one.
            AppProfiles.isMain ->
                if (tabs) Res.string.mtsw_profile_elsewhere_tab else Res.string.mtsw_profile_elsewhere_window

            view == PlaceView.MainWindow ->
                if (tabs) Res.string.mtsw_profile_main_tab else Res.string.mtsw_profile_main_window

            else -> if (tabs) Res.string.mtsw_profile_other_tab else Res.string.mtsw_profile_other_window
        }
    Text(
        text = stringResource(text),
        modifier = modifier,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.primary,
        textAlign = TextAlign.Center,
    )
}

/** The yellow "i" of the separate windows. */
@Composable
internal fun ProfileWindowInfo(modifier: Modifier = Modifier) {
    InfoButton(
        Res.string.mtsw_profile_title,
        Res.string.mtsw_profile_info,
        modifier = modifier,
        tint = MaterialTheme.colorScheme.primary,
    )
}

/**
 * MT_SW: the long button on the card of a saved radio that opens it in a window or tab of its own. [onDisconnect] makes
 * this window let go of the radio. Draws nothing where there are no such windows.
 */
@Composable
fun ProfileWindowButton(slotId: Int, radio: RadioChoice?, onDisconnect: () -> Unit, modifier: Modifier = Modifier) {
    val windows = AppProfiles.windows ?: return
    if (radio == null || !offersProfileWindows) return
    val viewModel = metroViewModel<ProfileWindowViewModel>()
    // Null while no window is shown, else whether the profile is open already.
    var alreadyOpen by remember(slotId) { mutableStateOf<Boolean?>(null) }

    OutlinedButton(onClick = { viewModel.check(slotId) { alreadyOpen = it } }, modifier = modifier.fillMaxWidth()) {
        Text(
            stringResource(
                if (windows.opensTabs) Res.string.mtsw_profile_open_tab else Res.string.mtsw_profile_open_window,
            ),
        )
    }

    val open = alreadyOpen ?: return
    val start = stringResource(Res.string.mtsw_profile_start)
    val copy = stringResource(Res.string.mtsw_profile_copy)
    fun choose(copyFromMain: Boolean) {
        alreadyOpen = null
        // A device that was on comes back should the window not start.
        val takeBack = if (radio.off) null else radio.selected
        onDisconnect()
        viewModel.open(slotId, radio.address, radio.name, copyFromMain, takeBack)
    }
    MeshtasticDialog(
        titleRes = Res.string.mtsw_profile_title,
        messageRes = if (open) Res.string.mtsw_profile_already else Res.string.mtsw_profile_question,
        choices = if (open) emptyMap() else mapOf(start to { choose(false) }, copy to { choose(true) }),
        onDismiss = { alreadyOpen = null },
    )
}

/**
 * MT_SW: the two buttons on the card of a radio that another window or tab has: close that window, or disconnect the
 * radio there and close it.
 */
@Composable
fun ElsewhereWindowButtons(address: String, modifier: Modifier = Modifier) {
    val windows = AppProfiles.windows ?: return
    val claims = RadioClaimControls.current ?: return
    val viewModel = metroViewModel<ProfileWindowViewModel>()
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        CloseWindowButton(
            opensTabs = windows.opensTabs,
            onClick = { viewModel.ask(claims, address, disconnect = false) },
            modifier = Modifier.weight(1f),
        )
        DisconnectButton(
            onClick = { viewModel.ask(claims, address, disconnect = true) },
            modifier = Modifier.weight(1f),
            label = stringResource(Res.string.radio_chooser_disconnect),
        )
    }
}

/** How long a device let go of here has to be seen as let go of by the main window before this one ends. */
private const val LET_GO_MS = 4_000L

/**
 * MT_SW: the only two buttons of a separate window, on the card of its own device: close the window (the main one
 * takes the device back), or disconnect the device. [off] is true once it was disconnected. [onPick] is set in a browser
 * tab that needs the radio picked in the browser's own window before it can connect.
 */
@Composable
fun OwnWindowButtons(off: Boolean, onDisconnect: () -> Unit, onPick: (() -> Unit)?, modifier: Modifier = Modifier) {
    val windows = AppProfiles.windows ?: return
    val scope = rememberCoroutineScope()
    // Without spacing of its own, so a card with its own spacing does not part the buttons.
    Column(modifier = modifier.fillMaxWidth()) {
        if (onPick != null) {
            Button(onClick = onPick, modifier = Modifier.fillMaxWidth()) { Text(stringResource(Res.string.connect)) }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            CloseWindowButton(
                opensTabs = windows.opensTabs,
                onClick = {
                    scope.launch {
                        // Closing right after "Disconnect" must not read as closing a connected device.
                        if (off) delay(LET_GO_MS)
                        windows.close()
                    }
                },
                modifier = Modifier.weight(1f),
            )
            DisconnectButton(
                onClick = onDisconnect,
                modifier = Modifier.weight(1f),
                label = stringResource(Res.string.radio_chooser_disconnect),
            )
        }
    }
}

@Composable
private fun CloseWindowButton(opensTabs: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        modifier = modifier,
        colors =
        ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.error,
            contentColor = MaterialTheme.colorScheme.onError,
        ),
    ) {
        Text(
            text =
            stringResource(
                if (opensTabs) Res.string.mtsw_profile_close_tab else Res.string.mtsw_profile_close_window,
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}
