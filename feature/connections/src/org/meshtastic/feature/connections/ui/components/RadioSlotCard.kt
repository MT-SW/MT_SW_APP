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
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.common.profile.PlaceView
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.mtsw_profile_background
import org.meshtastic.core.resources.mtsw_profile_opening_tab
import org.meshtastic.core.resources.mtsw_profile_opening_window
import org.meshtastic.core.resources.mtsw_profile_place_tab
import org.meshtastic.core.resources.mtsw_profile_place_window
import org.meshtastic.core.resources.radio_chooser_connect
import org.meshtastic.core.resources.radio_chooser_disconnect
import org.meshtastic.core.resources.radio_chooser_remove
import org.meshtastic.core.resources.radio_slot_background
import org.meshtastic.core.resources.radio_slot_empty
import org.meshtastic.core.resources.radio_slot_position
import org.meshtastic.core.resources.radio_slot_use
import org.meshtastic.core.resources.radio_status_connecting
import org.meshtastic.core.resources.radio_status_disconnected
import org.meshtastic.core.ui.component.AppearMotion
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.RadioPlate
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshRadio
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.viewmodel.RadioChoice
import org.meshtastic.core.ui.viewmodel.RadioStatus

/**
 * The page of one saved-radio place of the connection card that is not the radio in use: an empty place (the next
 * device picked from the list is saved here), or a saved radio that is connected in the background or disconnected.
 * Connecting a radio here makes it the one in use; the radio that was in use stays connected in the background.
 */
@Suppress("LongMethod") // One card from top to bottom; its parts read in the order they are drawn.
@Composable
fun RadioSlotCard(
    slotId: Int,
    slotCount: Int,
    radio: RadioChoice?,
    onUse: () -> Unit,
    onDisconnect: () -> Unit,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier,
    minHeight: Dp = 100.dp,
    /** MT_SW: the button that opens the radio in its own window, under the other two; draws nothing on a phone. */
    windowButton: @Composable () -> Unit = {},
    /** MT_SW: the buttons of a radio that another window has; null where this window cannot ask it anything. */
    elsewhereButtons: (@Composable () -> Unit)? = null,
    /** MT_SW: the buttons of a separate window for its own device; no others are shown with them. */
    ownButtons: (@Composable () -> Unit)? = null,
) {
    Column(
        modifier = modifier.fillMaxWidth().heightIn(min = minHeight).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Text(
                text = stringResource(Res.string.radio_slot_position, slotId, slotCount),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.outline,
            )
            AppearMotion(
                visible = radio != null && offersProfileWindows,
                modifier = Modifier.align(Alignment.CenterEnd),
            ) {
                ProfileWindowInfo()
            }
        }
        Icon(
            imageVector = MeshtasticIcons.MeshRadio,
            contentDescription = null,
            modifier = Modifier.size(40.dp),
            tint = MaterialTheme.colorScheme.outlineVariant,
        )
        SwapMotion(
            SlotBody(radio, elsewhereButtons, ownButtons),
            modifier = Modifier.fillMaxWidth(),
            // A line of progress that only counts up is not a new set of things.
            contentKey = { it.key },
        ) { (radio, elsewhereButtons, ownButtons) ->
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                if (radio == null) {
                    Text(
                        text =
                        stringResource(
                            when {
                                AppProfiles.isMain -> Res.string.radio_slot_empty
                                AppProfiles.windows?.opensTabs == true -> Res.string.mtsw_profile_place_tab
                                else -> Res.string.mtsw_profile_place_window
                            },
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.outline,
                    )
                    return@Column
                }
                RadioPlate(radio)
                // Nothing here chooses or connects a device another window has; it can only be closed there.
                if (radio.openElsewhere) {
                    val shown = radio.shownIn != PlaceView.None && radio.status != RadioStatus.Disconnected
                    // Connected and shown somewhere says it all in one line; connected and shown nowhere reads as
                    // below.
                    if (!shown || radio.status != RadioStatus.Connected) RadioStateText(radio)
                    if (shown) ShownWhereText(radio.shownIn)
                    elsewhereButtons?.invoke()
                    return@Column
                }
                // MT_SW: the device stays connected here while its window gets ready; nothing to press meanwhile.
                if (radio.opening) {
                    Text(
                        text =
                        stringResource(
                            if (AppProfiles.windows?.opensTabs == true) {
                                Res.string.mtsw_profile_opening_tab
                            } else {
                                Res.string.mtsw_profile_opening_window
                            },
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Center,
                    )
                    return@Column
                }
                RadioStateText(radio)
                if (ownButtons != null) {
                    ownButtons()
                    return@Column
                }
                RadioSlotButtons(
                    radio.status,
                    onUse = onUse,
                    onDisconnect = onDisconnect,
                    onRemove = onRemove,
                    windowButton = windowButton,
                )
            }
        }
    }
}

/** MT_SW: what a card shows under its picture; the buttons go with it so that they fade out as they were. */
private data class SlotBody(
    val radio: RadioChoice?,
    val elsewhereButtons: (@Composable () -> Unit)?,
    val ownButtons: (@Composable () -> Unit)?,
) {
    val key: List<Any?>
        get() =
            listOf(
                radio?.address,
                radio?.name,
                radio?.shortName,
                radio?.nodeNum,
                radio?.progress != null,
                radio?.status,
                radio?.openElsewhere,
                radio?.shownIn,
                radio?.opening,
                elsewhereButtons != null,
                ownButtons != null,
            )
}

@Composable
private fun RadioSlotButtons(
    status: RadioStatus,
    onUse: () -> Unit,
    onDisconnect: () -> Unit,
    onRemove: () -> Unit,
    windowButton: @Composable () -> Unit,
) {
    // One column without spacing of its own: our buttons bring the usual gap with them.
    Column(modifier = Modifier.fillMaxWidth()) {
        // The buttons share the width of the card (never wider than it), whatever the size of the window.
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Button(onClick = onUse, modifier = Modifier.weight(1f)) {
                Text(
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    text =
                    stringResource(
                        if (status == RadioStatus.Connected) {
                            Res.string.radio_slot_use
                        } else {
                            Res.string.radio_chooser_connect
                        },
                    ),
                )
            }
            if (status != RadioStatus.Disconnected) {
                DisconnectButton(
                    onClick = onDisconnect,
                    modifier = Modifier.weight(1f),
                    label = stringResource(Res.string.radio_chooser_disconnect),
                )
            } else {
                TextButton(onClick = onRemove, modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(Res.string.radio_chooser_remove),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
        windowButton()
    }
}

@Composable
private fun RadioStateText(radio: RadioChoice) {
    // MT_SW: where there are separate windows, a connected device that none of them shows works in the background.
    val background = radio.status == RadioStatus.Connected && radio.progress == null && AppProfiles.windows != null
    val line =
        radio.progress
            ?: when (radio.status) {
                RadioStatus.Connected ->
                    stringResource(
                        if (background) Res.string.mtsw_profile_background else Res.string.radio_slot_background,
                    )

                RadioStatus.Connecting -> stringResource(Res.string.radio_status_connecting)

                RadioStatus.Disconnected -> stringResource(Res.string.radio_status_disconnected)
            }
    // A step that only counts up is drawn at once; a new one fades in.
    SwapMotion(
        line,
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.TopCenter,
        contentKey = { it.filterNot(Char::isDigit) },
    ) {
        Text(
            text = it,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyMedium,
            color = if (background) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
