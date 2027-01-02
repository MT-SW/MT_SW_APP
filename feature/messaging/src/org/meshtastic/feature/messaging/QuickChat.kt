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
package org.meshtastic.feature.messaging

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusEvent
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.QuickChatAction
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.add
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.delete
import org.meshtastic.core.resources.message
import org.meshtastic.core.resources.name
import org.meshtastic.core.resources.quick_chat
import org.meshtastic.core.resources.quick_chat_append
import org.meshtastic.core.resources.quick_chat_edit
import org.meshtastic.core.resources.quick_chat_instant
import org.meshtastic.core.resources.quick_chat_new
import org.meshtastic.core.resources.save
import org.meshtastic.core.ui.component.Card
import org.meshtastic.core.ui.component.ExpandMotion
import org.meshtastic.core.ui.component.FloatingActionButton
import org.meshtastic.core.ui.component.FloatingBarUnderlap
import org.meshtastic.core.ui.component.InputFieldShape
import org.meshtastic.core.ui.component.LocalFloatingBarInset
import org.meshtastic.core.ui.component.MainAppBar
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.ScrollbarLazyColumn
import org.meshtastic.core.ui.component.SidedRow
import org.meshtastic.core.ui.component.SosBarScreen
import org.meshtastic.core.ui.component.Switch
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.component.buttonsOnLeft
import org.meshtastic.core.ui.component.dragContainer
import org.meshtastic.core.ui.component.dragDropItemsIndexed
import org.meshtastic.core.ui.component.fabCorner
import org.meshtastic.core.ui.component.inputFieldColors
import org.meshtastic.core.ui.component.rememberDragDropState
import org.meshtastic.core.ui.component.rowSlots
import org.meshtastic.core.ui.icon.Add
import org.meshtastic.core.ui.icon.DragHandle
import org.meshtastic.core.ui.icon.Edit
import org.meshtastic.core.ui.icon.FastForward
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons

@Composable
fun QuickChatScreen(modifier: Modifier = Modifier, viewModel: QuickChatViewModel, onNavigateUp: () -> Unit) {
    val actions by viewModel.quickChatActions.collectAsStateWithLifecycle()
    var showActionDialog by remember { mutableStateOf<QuickChatAction?>(null) }

    val listState = rememberLazyListState()
    val dragDropState =
        rememberDragDropState(listState) { fromIndex, toIndex ->
            val list = actions.toMutableList().apply { add(toIndex, removeAt(fromIndex)) }
            viewModel.updateActionPositions(list)
        }

    FloatingBarUnderlap()

    Scaffold(
        topBar = {
            MainAppBar(
                sosScreen = SosBarScreen.MESSAGES,
                title = stringResource(Res.string.quick_chat),
                ourNode = null,
                showNodeChip = false,
                canNavigateUp = true,
                onNavigateUp = onNavigateUp,
                actions = {},
                onClickChip = {},
            )
        },
    ) { innerPadding ->
        Box(modifier = modifier.fillMaxSize().padding(innerPadding)) {
            showActionDialog?.let {
                EditQuickChatDialog(
                    action = it,
                    onSave = viewModel::addQuickChatAction,
                    onDelete = viewModel::deleteQuickChatAction,
                ) {
                    showActionDialog = null
                }
            }

            ScrollbarLazyColumn(
                modifier = Modifier.dragContainer(dragDropState = dragDropState, haptics = LocalHapticFeedback.current),
                state = listState,
                contentPadding =
                PaddingValues(
                    start = 16.dp,
                    top = 16.dp,
                    end = 16.dp,
                    bottom = 16.dp + LocalFloatingBarInset.current,
                ),
            ) {
                dragDropItemsIndexed(items = actions, dragDropState = dragDropState, key = { _, item -> item.uuid }) {
                        _,
                        action,
                        isDragging,
                    ->
                    QuickChatItem(action = action, onEdit = { showActionDialog = it })
                }
            }

            FloatingActionButton(
                onClick = { showActionDialog = QuickChatAction(position = actions.size) },
                modifier = Modifier.align(fabCorner()).padding(16.dp),
            ) {
                Icon(imageVector = MeshtasticIcons.Add, contentDescription = stringResource(Res.string.add))
            }
        }
    }
}

@Suppress("MagicNumber")
private fun getMessageName(message: String): String = if (message.length <= 3) {
    message.uppercase()
} else {
    buildString {
        append(message.first().uppercase())
        append(message[message.length / 2].uppercase())
        append(message.last().uppercase())
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Suppress("LongMethod")
@Composable
internal fun EditQuickChatDialog(
    action: QuickChatAction,
    onSave: (QuickChatAction) -> Unit,
    onDelete: (QuickChatAction) -> Unit,
    onDismiss: () -> Unit,
) {
    var actionInput by remember { mutableStateOf(action) }
    val newQuickChat = remember { action.uuid == 0L }
    val isInstant = actionInput.mode == QuickChatAction.Mode.Instant
    val title = if (newQuickChat) Res.string.quick_chat_new else Res.string.quick_chat_edit

    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(Unit) {
        if (newQuickChat) {
            focusRequester.requestFocus()
        }
    }

    MeshtasticDialog(
        onDismiss = onDismiss,
        title = stringResource(title),
        confirmText = stringResource(Res.string.save),
        onConfirm = {
            onSave(actionInput)
            onDismiss()
        },
        dismissText = stringResource(Res.string.cancel),
        text = {
            Column(modifier = Modifier.fillMaxWidth()) {
                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextFieldWithCounter(
                    label = stringResource(Res.string.name),
                    value = actionInput.name,
                    maxSize = 5,
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    actionInput = actionInput.copy(name = it.uppercase())
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextFieldWithCounter(
                    label = stringResource(Res.string.message),
                    value = actionInput.message,
                    maxSize = 200,
                    getSize = { it.encodeToByteArray().size + 1 },
                    modifier = Modifier.fillMaxWidth().focusRequester(focusRequester),
                ) {
                    actionInput = actionInput.copy(message = it)
                    if (newQuickChat) {
                        actionInput = actionInput.copy(name = getMessageName(it))
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                val (text, icon) =
                    if (isInstant) {
                        Res.string.quick_chat_instant to MeshtasticIcons.FastForward
                    } else {
                        Res.string.quick_chat_append to MeshtasticIcons.Add
                    }

                SidedRow(
                    control = {
                        Switch(
                            checked = isInstant,
                            onCheckedChange = null,
                            modifier = Modifier.minimumInteractiveComponentSize(),
                        )
                    },
                    modifier =
                    Modifier.toggleable(value = isInstant, role = Role.Switch) { checked ->
                        actionInput =
                            actionInput.copy(
                                mode =
                                when (checked) {
                                    true -> QuickChatAction.Mode.Instant
                                    false -> QuickChatAction.Mode.Append
                                },
                            )
                    },
                    verticalAlignment = Alignment.CenterVertically,
                    leftGap = 12.dp,
                ) {
                    if (isInstant) {
                        Icon(imageVector = icon, contentDescription = null)
                        Spacer(Modifier.width(12.dp))
                    }

                    Text(text = stringResource(text), modifier = Modifier.weight(1f))
                }

                if (!newQuickChat) {
                    Spacer(modifier = Modifier.height(16.dp))
                    TextButton(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            onDelete(actionInput)
                            onDismiss()
                        },
                        colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error),
                    ) {
                        Text(text = stringResource(Res.string.delete))
                    }
                }
            }
        },
    )
}

@Composable
private fun OutlinedTextFieldWithCounter(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    singleLine: Boolean = false,
    maxSize: Int,
    getSize: (String) -> Int = { it.length },
    onValueChange: (String) -> Unit = {},
) = Column(modifier) {
    var isFocused by remember { mutableStateOf(false) }
    OutlinedTextField(
        value = value,
        onValueChange = {
            if (getSize(it) <= maxSize) {
                onValueChange(it)
            }
        },
        modifier = Modifier.onFocusEvent { isFocused = it.isFocused },
        label = { Text(text = label) },
        singleLine = singleLine,
        shape = InputFieldShape,
        colors = inputFieldColors(),
    )
    ExpandMotion(visible = isFocused, modifier = Modifier.align(Alignment.End)) {
        Text(
            text = "${getSize(value)}/$maxSize",
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(top = 4.dp, end = 16.dp),
        )
    }
}

@Composable
internal fun QuickChatItem(
    action: QuickChatAction,
    modifier: Modifier = Modifier,
    onEdit: (QuickChatAction) -> Unit = {},
) {
    Card(modifier = modifier.fillMaxWidth().padding(8.dp)) {
        val left = buttonsOnLeft()
        val edit: @Composable () -> Unit = {
            IconButton(onClick = { onEdit(action) }) {
                Icon(
                    imageVector = MeshtasticIcons.Edit,
                    contentDescription = stringResource(Res.string.quick_chat_edit),
                )
            }
        }
        val mark: @Composable () -> Unit = {
            if (action.mode == QuickChatAction.Mode.Instant) {
                Icon(
                    imageVector = MeshtasticIcons.FastForward,
                    contentDescription = stringResource(Res.string.quick_chat_instant),
                )
            }
        }
        ListItem(
            leadingContent = if (left) rowSlots(edit, mark).leading else mark,
            content = { Text(text = action.name) },
            supportingContent = { Text(text = action.message) },
            trailingContent = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (!left) edit()
                    Icon(
                        imageVector = MeshtasticIcons.DragHandle,
                        contentDescription = stringResource(Res.string.quick_chat),
                    )
                }
            },
        )
    }
}
