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
@file:Suppress("TooManyFunctions", "ComposableNaming", "LongParameterList")

package org.meshtastic.feature.messaging.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.semantics.isSensitiveData
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.CoroutineScope
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessorOrNull
import org.meshtastic.core.model.Message
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.NodeAddress
import org.meshtastic.core.model.QuickChatAction
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.alert_bell_text
import org.meshtastic.core.resources.auto_retry_about
import org.meshtastic.core.resources.auto_retry_title
import org.meshtastic.core.resources.auto_retry_turn_off
import org.meshtastic.core.resources.auto_retry_turn_on
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.cancel_reply
import org.meshtastic.core.resources.clear
import org.meshtastic.core.resources.clear_selection
import org.meshtastic.core.resources.copy
import org.meshtastic.core.resources.delete
import org.meshtastic.core.resources.delete_messages
import org.meshtastic.core.resources.delete_messages_title
import org.meshtastic.core.resources.download
import org.meshtastic.core.resources.filter_disable_for_contact
import org.meshtastic.core.resources.filter_enable_for_contact
import org.meshtastic.core.resources.filter_hide_count
import org.meshtastic.core.resources.filter_settings
import org.meshtastic.core.resources.filter_show_count
import org.meshtastic.core.resources.jump_to_latest_from
import org.meshtastic.core.resources.jump_to_latest_from_and_more
import org.meshtastic.core.resources.later_at_time
import org.meshtastic.core.resources.later_available
import org.meshtastic.core.resources.later_info_available
import org.meshtastic.core.resources.later_info_time
import org.meshtastic.core.resources.later_info_waiting
import org.meshtastic.core.resources.later_status
import org.meshtastic.core.resources.later_title
import org.meshtastic.core.resources.messages_read_all
import org.meshtastic.core.resources.messages_read_visible
import org.meshtastic.core.resources.messages_translate_all
import org.meshtastic.core.resources.messages_translate_visible
import org.meshtastic.core.resources.navigate_back
import org.meshtastic.core.resources.nethistory_title
import org.meshtastic.core.resources.new_messages_below
import org.meshtastic.core.resources.overflow_menu
import org.meshtastic.core.resources.quick_chat
import org.meshtastic.core.resources.quick_chat_hide
import org.meshtastic.core.resources.quick_chat_show
import org.meshtastic.core.resources.replying_to
import org.meshtastic.core.resources.scroll_to_bottom
import org.meshtastic.core.resources.search_messages
import org.meshtastic.core.resources.select_all
import org.meshtastic.core.resources.stop_reading
import org.meshtastic.core.resources.translation_download_message
import org.meshtastic.core.resources.translation_download_title
import org.meshtastic.core.resources.translation_downloading
import org.meshtastic.core.resources.unknown
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.DropdownMenu
import org.meshtastic.core.ui.component.DropdownMenuGroup
import org.meshtastic.core.ui.component.ExtendedFloatingActionButton
import org.meshtastic.core.ui.component.FadeMotion
import org.meshtastic.core.ui.component.FloatingActionButton
import org.meshtastic.core.ui.component.InfoWindow
import org.meshtastic.core.ui.component.LinkedNodeChip
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.MeshtasticTextDialog
import org.meshtastic.core.ui.component.NODE_TINT_EMPHASIZED
import org.meshtastic.core.ui.component.NodeKeyStatusIcon
import org.meshtastic.core.ui.component.OpenInPanelButton
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.SecurityIcon
import org.meshtastic.core.ui.component.SideMotion
import org.meshtastic.core.ui.component.SidedRow
import org.meshtastic.core.ui.component.SosBarAction
import org.meshtastic.core.ui.component.SosBarScreen
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.component.elementLook
import org.meshtastic.core.ui.component.fabCorner
import org.meshtastic.core.ui.component.nodeBorderStroke
import org.meshtastic.core.ui.component.nodeTintedContainer
import org.meshtastic.core.ui.component.rememberMotionScale
import org.meshtastic.core.ui.component.rememberScrollGlideMillis
import org.meshtastic.core.ui.component.smartScrollToIndex
import org.meshtastic.core.ui.icon.ArrowBack
import org.meshtastic.core.ui.icon.ArrowDownward
import org.meshtastic.core.ui.icon.ChatBubbleOutline
import org.meshtastic.core.ui.icon.Close
import org.meshtastic.core.ui.icon.CloudDownload
import org.meshtastic.core.ui.icon.Copy
import org.meshtastic.core.ui.icon.Delete
import org.meshtastic.core.ui.icon.FilterList
import org.meshtastic.core.ui.icon.FilterListOff
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.Info
import org.meshtastic.core.ui.icon.KeyboardArrowDown
import org.meshtastic.core.ui.icon.KeyboardArrowUp
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.More
import org.meshtastic.core.ui.icon.Muted
import org.meshtastic.core.ui.icon.Refresh
import org.meshtastic.core.ui.icon.Reply
import org.meshtastic.core.ui.icon.Search
import org.meshtastic.core.ui.icon.SelectAll
import org.meshtastic.core.ui.icon.Settings
import org.meshtastic.core.ui.icon.Translate
import org.meshtastic.core.ui.icon.Unmuted
import org.meshtastic.core.ui.icon.Visibility
import org.meshtastic.core.ui.icon.VisibilityOff
import org.meshtastic.core.ui.icon.VolumeUp
import org.meshtastic.core.ui.theme.primaryText
import org.meshtastic.feature.messaging.DeliveryInfo
import org.meshtastic.feature.messaging.InternetHeardButton
import org.meshtastic.feature.messaging.InternetHeardSection
import org.meshtastic.feature.messaging.TranslationDialogState
import org.meshtastic.feature.messaging.canCheckInternet
import org.meshtastic.feature.messaging.di.FeatureMessagingCommonMainMtswAccessors
import org.meshtastic.feature.messaging.rememberedGateways
import org.meshtastic.proto.ChannelSet
import kotlin.math.roundToInt

// region ── ScrollToBottomFab ──

/**
 * Jump-to-latest control for the message list.
 *
 * A bare count answers "how many" but not "from whom", which is what actually decides whether to scroll now or keep
 * reading — so when the newest unread message has a sender, the control widens to name them and keeps the count as the
 * overflow case.
 *
 * @param coroutineScope The coroutine scope for launching the scroll animation.
 * @param listState The [LazyListState] of the message list.
 * @param unreadCount The number of unread messages to display as a badge.
 * @param newestUnreadSender Display name of whoever sent the newest unread message, or null when there is none.
 */
@Composable
fun BoxScope.ScrollToBottomFab(
    coroutineScope: CoroutineScope,
    listState: LazyListState,
    unreadCount: Int,
    modifier: Modifier = Modifier,
    newestUnreadSender: String? = null,
) {
    val fabModifier = modifier.align(fabCorner()).padding(16.dp)
    // MT_SW: the calm glide of our lists. The plain animated scroll jumps close to the end first when it is far (after
    // a
    // search), which looked like a hard jerk.
    val glideMs = rememberScrollGlideMillis()
    val onClick: () -> Unit = { listState.smartScrollToIndex(coroutineScope, 0, glideMs) }
    val icon =
        @Composable {
            Icon(
                imageVector = MeshtasticIcons.ArrowDownward,
                contentDescription = stringResource(Res.string.scroll_to_bottom),
            )
        }

    SwapMotion(newestUnreadSender.takeIf { unreadCount > 0 }, modifier = fabModifier) { sender ->
        if (sender != null) {
            ExtendedFloatingActionButton(
                onClick = onClick,
                icon = icon,
                text = {
                    Text(
                        text =
                        if (unreadCount > 1) {
                            stringResource(Res.string.jump_to_latest_from_and_more, sender, unreadCount - 1)
                        } else {
                            stringResource(Res.string.jump_to_latest_from, sender)
                        },
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                },
            )
        } else {
            FloatingActionButton(onClick = onClick) {
                BadgedBox(
                    badge = {
                        FadeMotion(value = unreadCount.takeIf { it > 0 }) { count -> Badge { Text(count.toString()) } }
                    },
                ) {
                    icon()
                }
            }
        }
    }
}

// endregion

// region ── ReplySnippet ──

/**
 * The message being replied to, drawn like that person's bubble (their tint, outline and name plate), so that it is
 * seen at once who gets the answer.
 *
 * @param originalMessage The message being replied to, or null if not replying.
 * @param onClearReply Callback to clear the reply state.
 * @param ourNode The current user's node information, to display "You" if replying to self.
 */
@Composable
fun ReplySnippet(originalMessage: Message?, onClearReply: () -> Unit, ourNode: Node?, textLines: Int = 2) {
    // MT_SW: it slides up from behind the field and goes back down the same way. The last message is kept, so that the
    // card is still there while it leaves.
    var shown by remember { mutableStateOf(originalMessage) }
    if (originalMessage != null) shown = originalMessage
    val millis = (REPLY_SLIDE_MILLIS * rememberMotionScale(UiOptions.MESSAGE_MOTION_SCALE)).roundToInt()
    AnimatedVisibility(
        visible = originalMessage != null,
        enter = expandVertically(tween(millis), expandFrom = Alignment.Top) + fadeIn(tween(millis)),
        exit = shrinkVertically(tween(millis), shrinkTowards = Alignment.Top) + fadeOut(tween(millis)),
    ) {
        shown?.let { message ->
            val node = if (message.fromLocal) ourNode ?: message.node else message.node
            val nodeColor = Color(node.colors.second)
            val shape = RoundedCornerShape(REPLY_CORNER_DP.dp)
            val unknownUserText = stringResource(Res.string.unknown)

            Surface(
                modifier =
                Modifier.fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 4.dp)
                    .elementLook(UiOptions.GROUP_BUBBLES, shape),
                shape = shape,
                color = nodeTintedContainer(nodeColor, fraction = NODE_TINT_EMPHASIZED),
                contentColor = MaterialTheme.colorScheme.onSurface,
                border = nodeBorderStroke(nodeColor, active = true),
            ) {
                SidedRow(
                    control = {
                        IconButton(onClick = onClearReply) {
                            Icon(MeshtasticIcons.Close, contentDescription = stringResource(Res.string.cancel_reply))
                        }
                    },
                    modifier = Modifier.padding(start = 10.dp, top = 6.dp, bottom = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(
                                imageVector = MeshtasticIcons.Reply,
                                contentDescription =
                                stringResource(
                                    Res.string.replying_to,
                                    node.user.short_name.ifEmpty { unknownUserText },
                                ),
                                modifier = Modifier.size(16.dp),
                            )
                            LinkedNodeChip(node = node, compact = true)
                            Text(
                                text = node.user.long_name.ifEmpty { unknownUserText },
                                style = MaterialTheme.typography.labelMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        Text(
                            modifier = Modifier.semantics { isSensitiveData = true },
                            text = message.text.ellipsize(SNIPPET_CHARACTER_LIMIT),
                            style = MaterialTheme.typography.bodyMedium,
                            maxLines = textLines,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }
    }
}

private const val REPLY_CORNER_DP = 18
private const val REPLY_SLIDE_MILLIS = 260

// endregion

// region ── DeleteMessageDialog ──

/**
 * A dialog confirming the deletion of messages.
 *
 * @param count The number of messages to be deleted.
 * @param onConfirm Callback invoked when the user confirms the deletion.
 * @param onDismiss Callback invoked when the dialog is dismissed.
 */
@Composable
fun DeleteMessageDialog(count: Int, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    val deleteMessagesString = pluralStringResource(Res.plurals.delete_messages, count, count)

    MeshtasticTextDialog(
        titleRes = Res.string.delete_messages_title,
        message = deleteMessagesString,
        confirmTextRes = Res.string.delete,
        onConfirm = onConfirm,
        onDismiss = onDismiss,
    )
}

// endregion

// region ── TranslationModelDownloadDialog ──

/**
 * A dialog asking the user to confirm the one-time download of on-device translation models, then showing indeterminate
 * progress while they download. Rendered as nothing when [state] is [TranslationDialogState.Hidden].
 *
 * @param state The current dialog state from [org.meshtastic.feature.messaging.MessageViewModel].
 * @param onConfirm Callback invoked when the user confirms the model download.
 * @param onDismiss Callback invoked when the prompt is dismissed.
 */
@Composable
internal fun TranslationModelDownloadDialog(
    state: TranslationDialogState,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    when (state) {
        is TranslationDialogState.Hidden -> {}

        is TranslationDialogState.DownloadPrompt ->
            MeshtasticTextDialog(
                titleRes = Res.string.translation_download_title,
                message = stringResource(Res.string.translation_download_message, state.estimatedSizeMb),
                confirmTextRes = Res.string.download,
                dismissTextRes = Res.string.cancel,
                onConfirm = onConfirm,
                onDismiss = onDismiss,
            )

        is TranslationDialogState.Downloading ->
            MeshtasticDialog(
                titleRes = Res.string.translation_download_title,
                text = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        ProgressSpinner(size = 24.dp)
                        Text(stringResource(Res.string.translation_downloading))
                    }
                },
                dismissable = false,
            )
    }
}

// endregion

// region ── ActionModeTopBar & MessageMenuAction ──

/** Actions available in the message selection mode's top bar. */
sealed class MessageMenuAction {
    data object ClipboardCopy : MessageMenuAction()

    data object Delete : MessageMenuAction()

    data object Dismiss : MessageMenuAction()

    data object SelectAll : MessageMenuAction()
}

/**
 * The top app bar displayed when in message selection mode.
 *
 * @param selectedCount The number of currently selected messages.
 * @param onAction Callback for when a menu action is triggered.
 */
@Composable
fun ActionModeTopBar(selectedCount: Int, onAction: (MessageMenuAction) -> Unit, modifier: Modifier = Modifier) =
    TopAppBar(
        modifier = modifier,
        title = { Text(text = selectedCount.toString()) },
        navigationIcon = {
            IconButton(onClick = { onAction(MessageMenuAction.Dismiss) }) {
                Icon(
                    imageVector = MeshtasticIcons.ArrowBack,
                    contentDescription = stringResource(Res.string.clear_selection),
                )
            }
        },
        actions = {
            IconButton(onClick = { onAction(MessageMenuAction.ClipboardCopy) }) {
                Icon(imageVector = MeshtasticIcons.Copy, contentDescription = stringResource(Res.string.copy))
            }
            IconButton(onClick = { onAction(MessageMenuAction.Delete) }) {
                Icon(imageVector = MeshtasticIcons.Delete, contentDescription = stringResource(Res.string.delete))
            }
            IconButton(onClick = { onAction(MessageMenuAction.SelectAll) }) {
                Icon(
                    imageVector = MeshtasticIcons.SelectAll,
                    contentDescription = stringResource(Res.string.select_all),
                )
            }
        },
    )

// endregion

// region ── MessageTopBar ──

/**
 * The default top app bar for the message screen.
 *
 * @param title The title to display (contact or channel name).
 * @param channelIndex The index of the current channel, if applicable.
 * @param mismatchKey True if there's a key mismatch for the current PKC.
 * @param onNavigateBack Callback for the navigation icon.
 * @param channels The set of all ch
 * @param channelIndexParam The specific channel index for the [SecurityIcon].
 */
@Composable
fun MessageTopBar(
    title: String,
    channelIndex: Int?,
    mismatchKey: Boolean,
    onNavigateBack: () -> Unit,
    channels: ChannelSet?,
    channelIndexParam: Int?,
    showQuickChat: Boolean,
    onToggleQuickChat: () -> Unit,
    modifier: Modifier = Modifier,
    onNavigateToQuickChatOptions: () -> Unit = {},
    showFilterToggle: Boolean = true,
    filteringDisabled: Boolean = false,
    onToggleFilteringDisabled: () -> Unit = {},
    filteredCount: Int = 0,
    showFiltered: Boolean = false,
    onToggleShowFiltered: () -> Unit = {},
    onNavigateToFilterSettings: () -> Unit = {},
    onSearchClick: () -> Unit = {},
    onInternetHistory: (() -> Unit)? = null,
    bulk: BulkActions? = null,
    onOpenInPanel: (() -> Unit)? = null,
    directChat: Boolean = false,
    cramped: Boolean = false,
) = TopAppBar(
    modifier = modifier,
    title = {
        Row(verticalAlignment = Alignment.CenterVertically) {
            // MT_SW: cramped, the name is smaller and may take two lines, instead of being cut after a few letters.
            Text(
                text = title,
                modifier = Modifier.weight(1f, fill = false),
                style = if (cramped) MaterialTheme.typography.titleSmall else LocalTextStyle.current,
                maxLines = if (cramped) 2 else 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.width(10.dp))

            if (channels != null && channelIndexParam != null) {
                SecurityIcon(channels, channelIndexParam)
            }
        }
    },
    navigationIcon = {
        IconButton(onClick = onNavigateBack) {
            Icon(
                imageVector = MeshtasticIcons.ArrowBack,
                contentDescription = stringResource(Res.string.navigate_back),
            )
        }
    },
    actions = {
        SosBarAction(screen = SosBarScreen.MESSAGES)
        OpenInPanelButton(onOpenInPanel)
        onInternetHistory?.let {
            IconButton(onClick = it) {
                Icon(
                    imageVector = MeshtasticIcons.CloudDownload,
                    contentDescription = stringResource(Res.string.nethistory_title),
                )
            }
        }
        IconButton(onClick = onSearchClick) {
            Icon(
                imageVector = MeshtasticIcons.Search,
                contentDescription = stringResource(Res.string.search_messages),
            )
        }
        LaterInfoButton(directChat)
        MessageTopBarActions(
            showQuickChat = showQuickChat,
            onToggleQuickChat = onToggleQuickChat,
            onNavigateToQuickChatOptions = onNavigateToQuickChatOptions,
            channelIndex = channelIndex,
            mismatchKey = mismatchKey,
            showFilterToggle = showFilterToggle,
            filteringDisabled = filteringDisabled,
            onToggleFilteringDisabled = onToggleFilteringDisabled,
            filteredCount = filteredCount,
            showFiltered = showFiltered,
            onToggleShowFiltered = onToggleShowFiltered,
            onNavigateToFilterSettings = onNavigateToFilterSettings,
            bulk = bulk,
        )
    },
)

/** Read-aloud and translate for a whole conversation: what is on the screen, or everything. */
class BulkActions(
    val reading: Boolean,
    val translationAvailable: Boolean,
    val onReadVisible: () -> Unit,
    val onReadAll: () -> Unit,
    val onStopReading: () -> Unit,
    val onTranslateVisible: () -> Unit,
    val onTranslateAll: () -> Unit,
)

@Composable
private fun MessageTopBarActions(
    showQuickChat: Boolean,
    onToggleQuickChat: () -> Unit,
    onNavigateToQuickChatOptions: () -> Unit,
    channelIndex: Int?,
    mismatchKey: Boolean,
    showFilterToggle: Boolean,
    filteringDisabled: Boolean,
    onToggleFilteringDisabled: () -> Unit,
    filteredCount: Int,
    showFiltered: Boolean,
    onToggleShowFiltered: () -> Unit,
    onNavigateToFilterSettings: () -> Unit,
    bulk: BulkActions?,
) {
    if (channelIndex == NodeAddress.PKC_CHANNEL_INDEX) {
        NodeKeyStatusIcon(hasPKC = true, mismatchKey = mismatchKey)
    }
    var expanded by remember { mutableStateOf(false) }
    Box {
        // Yellow while failed messages are sent again by themselves.
        val retrying = autoRetryOn()
        IconButton(onClick = { expanded = true }, enabled = true) {
            Icon(
                imageVector = MeshtasticIcons.More,
                contentDescription = stringResource(Res.string.overflow_menu),
                tint = if (retrying) MaterialTheme.colorScheme.primary else LocalContentColor.current,
            )
        }
        OverFlowMenu(
            expanded = expanded,
            onDismiss = { expanded = false },
            showQuickChat = showQuickChat,
            onToggleQuickChat = onToggleQuickChat,
            onNavigateToQuickChatOptions = onNavigateToQuickChatOptions,
            showFilterToggle = showFilterToggle,
            filteringDisabled = filteringDisabled,
            onToggleFilteringDisabled = onToggleFilteringDisabled,
            filteredCount = filteredCount,
            showFiltered = showFiltered,
            onToggleShowFiltered = onToggleShowFiltered,
            onNavigateToFilterSettings = onNavigateToFilterSettings,
            bulk = bulk,
        )
    }
}

@Composable
private fun OverFlowMenu(
    expanded: Boolean,
    onDismiss: () -> Unit,
    showQuickChat: Boolean,
    onToggleQuickChat: () -> Unit,
    onNavigateToQuickChatOptions: () -> Unit,
    showFilterToggle: Boolean,
    filteringDisabled: Boolean,
    onToggleFilteringDisabled: () -> Unit,
    filteredCount: Int,
    showFiltered: Boolean,
    onToggleShowFiltered: () -> Unit,
    onNavigateToFilterSettings: () -> Unit,
    bulk: BulkActions?,
) {
    DropdownMenu(expanded = expanded, onDismissRequest = onDismiss) {
        if (bulk != null) BulkMenuGroup(bulk, onDismiss)
        DropdownMenuGroup(shapes = MenuDefaults.groupShapes()) {
            QuickChatToggleMenuItem(showQuickChat, onDismiss, onToggleQuickChat)
            QuickChatOptionsMenuItem(onDismiss, onNavigateToQuickChatOptions)
        }
        DropdownMenuGroup(shapes = MenuDefaults.groupShapes()) {
            if (filteredCount > 0 && !filteringDisabled) {
                FilteredMessagesMenuItem(showFiltered, filteredCount, onDismiss, onToggleShowFiltered)
            }
            if (showFilterToggle) {
                FilterToggleMenuItem(filteringDisabled, onDismiss, onToggleFilteringDisabled)
            }
            FilterSettingsMenuItem(onDismiss, onNavigateToFilterSettings)
        }
        AutoRetryMenuGroup(onDismiss)
    }
}

/** The "i" of the bar, grey like the other icons of it: what "send later" and the automatic retry do, part by part. */
@Composable
private fun LaterInfoButton(directChat: Boolean) {
    var open by rememberSaveable { mutableStateOf(false) }
    IconButton(onClick = { open = true }) {
        Icon(imageVector = MeshtasticIcons.Info, contentDescription = stringResource(Res.string.later_title))
    }
    if (open) {
        // No title over the window: the parts have their own headings.
        InfoWindow(title = "", onDismiss = { open = false }) {
            if (directChat) InfoPart(Res.string.later_available, Res.string.later_info_available)
            InfoPart(Res.string.later_at_time, Res.string.later_info_time)
            InfoPart(Res.string.later_status, Res.string.later_info_waiting)
            InfoPart(Res.string.auto_retry_title, Res.string.auto_retry_about)
        }
    }
}

@Composable
private fun InfoPart(heading: StringResource, body: StringResource) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(stringResource(heading), style = MaterialTheme.typography.titleSmall)
        Text(stringResource(body), style = MaterialTheme.typography.bodyMedium)
    }
}

/** Whether failed messages are sent again by themselves; false without the app graph (previews). */
@Composable
private fun autoRetryOn(): Boolean {
    val accessors = remember { graphAccessorOrNull<FeatureMessagingCommonMainMtswAccessors>() } ?: return false
    return accessors.fieldGuardPrefs.autoRetry.collectAsStateWithLifecycle().value
}

/** The lasting switch of sending failed messages again by themselves, like the other switches of this menu. */
@Composable
private fun AutoRetryMenuGroup(onDismiss: () -> Unit) {
    // No app graph (previews, screenshot tests): no switch.
    val accessors = remember { graphAccessorOrNull<FeatureMessagingCommonMainMtswAccessors>() } ?: return
    val prefs = remember { accessors.fieldGuardPrefs }
    val on by prefs.autoRetry.collectAsStateWithLifecycle()
    val title = stringResource(if (on) Res.string.auto_retry_turn_off else Res.string.auto_retry_turn_on)
    DropdownMenuGroup(shapes = MenuDefaults.groupShapes()) {
        DropdownMenuItem(
            text = { Text(title, color = if (on) MaterialTheme.colorScheme.primary else Color.Unspecified) },
            onClick = {
                onDismiss()
                prefs.setAutoRetry(!on)
            },
            leadingIcon = {
                Icon(
                    imageVector = MeshtasticIcons.Refresh,
                    contentDescription = null,
                    tint = if (on) MaterialTheme.colorScheme.primary else LocalContentColor.current,
                )
            },
        )
    }
}

@Composable
private fun BulkMenuGroup(bulk: BulkActions, onDismiss: () -> Unit) {
    @Composable
    fun item(text: StringResource, icon: ImageVector, action: () -> Unit) {
        val label = stringResource(text)
        DropdownMenuItem(
            text = { Text(label) },
            onClick = {
                onDismiss()
                action()
            },
            leadingIcon = { Icon(imageVector = icon, contentDescription = label) },
        )
    }
    DropdownMenuGroup(shapes = MenuDefaults.groupShapes()) {
        if (bulk.reading) {
            item(Res.string.stop_reading, MeshtasticIcons.VolumeUp, bulk.onStopReading)
        }
        item(Res.string.messages_read_visible, MeshtasticIcons.VolumeUp, bulk.onReadVisible)
        item(Res.string.messages_read_all, MeshtasticIcons.VolumeUp, bulk.onReadAll)
        if (bulk.translationAvailable) {
            item(Res.string.messages_translate_visible, MeshtasticIcons.Translate, bulk.onTranslateVisible)
            item(Res.string.messages_translate_all, MeshtasticIcons.Translate, bulk.onTranslateAll)
        }
    }
}

@Composable
private fun QuickChatToggleMenuItem(showQuickChat: Boolean, onDismiss: () -> Unit, onToggle: () -> Unit) {
    val title = stringResource(if (showQuickChat) Res.string.quick_chat_hide else Res.string.quick_chat_show)
    DropdownMenuItem(
        text = { Text(title) },
        onClick = {
            onDismiss()
            onToggle()
        },
        leadingIcon = {
            Icon(
                imageVector = if (showQuickChat) MeshtasticIcons.Muted else MeshtasticIcons.Unmuted,
                contentDescription = null,
            )
        },
    )
}

@Composable
private fun QuickChatOptionsMenuItem(onDismiss: () -> Unit, onNavigate: () -> Unit) {
    val title = stringResource(Res.string.quick_chat)
    DropdownMenuItem(
        text = { Text(title) },
        onClick = {
            onDismiss()
            onNavigate()
        },
        leadingIcon = { Icon(imageVector = MeshtasticIcons.ChatBubbleOutline, contentDescription = null) },
    )
}

@Composable
private fun FilteredMessagesMenuItem(showFiltered: Boolean, count: Int, onDismiss: () -> Unit, onToggle: () -> Unit) {
    val title = stringResource(if (showFiltered) Res.string.filter_hide_count else Res.string.filter_show_count, count)
    DropdownMenuItem(
        text = { Text(title) },
        onClick = {
            onDismiss()
            onToggle()
        },
        leadingIcon = {
            Icon(
                imageVector = if (showFiltered) MeshtasticIcons.VisibilityOff else MeshtasticIcons.Visibility,
                contentDescription = null,
            )
        },
    )
}

@Composable
private fun FilterToggleMenuItem(filteringDisabled: Boolean, onDismiss: () -> Unit, onToggle: () -> Unit) {
    val title =
        stringResource(
            if (filteringDisabled) Res.string.filter_enable_for_contact else Res.string.filter_disable_for_contact,
        )
    DropdownMenuItem(
        text = { Text(title) },
        onClick = {
            onDismiss()
            onToggle()
        },
        leadingIcon = {
            Icon(
                imageVector = if (filteringDisabled) MeshtasticIcons.FilterList else MeshtasticIcons.FilterListOff,
                contentDescription = null,
            )
        },
    )
}

@Composable
private fun FilterSettingsMenuItem(onDismiss: () -> Unit, onNavigate: () -> Unit) {
    val title = stringResource(Res.string.filter_settings)
    DropdownMenuItem(
        text = { Text(title) },
        onClick = {
            onDismiss()
            onNavigate()
        },
        leadingIcon = { Icon(imageVector = MeshtasticIcons.Settings, contentDescription = null) },
    )
}

// endregion

// region ── QuickChatRow ──

/**
 * A row of quick chat action buttons.
 *
 * @param enabled Whether the buttons should be enabled.
 * @param actions The list of [QuickChatAction]s to display.
 * @param onClick Callback when a quick chat button is clicked.
 */
@Composable
fun QuickChatRow(
    modifier: Modifier = Modifier,
    enabled: Boolean,
    actions: List<QuickChatAction>,
    onClick: (QuickChatAction) -> Unit,
) {
    val alertActionMessage = stringResource(Res.string.alert_bell_text)
    val alertAction =
        remember(alertActionMessage) {
            QuickChatAction(
                name = "🔔",
                message = "🔔 $alertActionMessage \u0007",
                mode = QuickChatAction.Mode.Append,
                position = -1,
            )
        }

    val allActions = remember(alertAction, actions) { listOf(alertAction) + actions }

    LazyRow(modifier = modifier.padding(vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        items(allActions, key = { it.uuid }) { action ->
            Button(onClick = { onClick(action) }, enabled = enabled) { Text(text = action.name) }
        }
    }
}

/**
 * Handles a quick chat action, either appending its message to the current text or sending it directly.
 *
 * @param action The [QuickChatAction] to handle.
 * @param currentText The current text in the message input.
 * @param onUpdateText Lambda to call when the text needs to be updated (for Append mode).
 * @param onSendMessage Lambda to call when a message needs to be sent (for Instant mode).
 */
fun handleQuickChatAction(
    action: QuickChatAction,
    currentText: String,
    onUpdateText: (String) -> Unit,
    onSendMessage: (String) -> Unit,
) {
    when (action.mode) {
        QuickChatAction.Mode.Append -> {
            if (!currentText.contains(action.message)) {
                val newText = buildString {
                    append(currentText)
                    if (currentText.isNotEmpty() && !currentText.endsWith(' ')) {
                        append(' ')
                    }
                    append(action.message)
                }
                    .limitBytes(MESSAGE_COMPOSER_MAX_BYTES)
                onUpdateText(newText)
            }
        }

        QuickChatAction.Mode.Instant -> {
            onSendMessage(action.message)
        }
    }
}

// endregion

// region ── UnreadMessagesDivider ──

@Composable
fun UnreadMessagesDivider(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        HorizontalDivider(modifier = Modifier.weight(1f))
        Text(
            text = stringResource(Res.string.new_messages_below),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primaryText,
        )
        HorizontalDivider(modifier = Modifier.weight(1f))
    }
}

// endregion

// region ── MessageStatusDialog ──

@Composable
fun MessageStatusDialog(
    message: Message,
    resendOption: Boolean,
    onResend: () -> Unit,
    onDismiss: () -> Unit,
    isDirectMessage: Boolean = false,
    relayNodes: List<Node> = emptyList(),
) {
    val (title, text) = message.getStatusStringRes(isDirectMessage)
    val checkInternet = !isDirectMessage && canCheckInternet()
    var asks by remember(message.packetId) { mutableIntStateOf(0) }
    DeliveryInfo(
        title = title,
        resendOption = resendOption,
        text = text,
        detail = message.getStatusDetailRes(),
        relays = message.relays,
        relayNodes = relayNodes,
        onConfirm = onResend,
        onDismiss = onDismiss,
        info = if (checkInternet) ({ InternetHeardButton(onClick = { asks++ }) }) else null,
        extra =
        if (checkInternet && (asks > 0 || rememberedGateways(message.packetId) != null)) {
            ({ InternetHeardSection(message.packetId, asks, onDismiss) })
        } else {
            null
        },
    )
}

// endregion

// region ── Utility Functions ──

/** The maximum number of characters to display in the reply snippet. */
internal const val SNIPPET_CHARACTER_LIMIT = 50

/** The maximum byte size of a single mesh packet a message chunk has to fit in. */
const val MESSAGE_CHARACTER_LIMIT_BYTES = 200

/**
 * The maximum byte size the composer accepts for one logical message. Text over [MESSAGE_CHARACTER_LIMIT_BYTES] is
 * split into several packets by [org.meshtastic.core.model.util.MessageSplitter] — this is the ceiling on that whole
 * (pre-split) message, not on a single packet.
 */
const val MESSAGE_COMPOSER_MAX_BYTES = 1400

/**
 * Ellipsizes a string if its length exceeds [maxLength].
 *
 * @param maxLength The maximum number of characters to display before adding "…".
 * @return The ellipsized string.
 * @receiver The string to ellipsize.
 */
fun String.ellipsize(maxLength: Int): String = if (length > maxLength) "${take(maxLength)}…" else this

/**
 * Truncates a string to ensure its UTF-8 byte representation does not exceed [maxBytes].
 *
 * @param maxBytes The maximum allowed byte length.
 * @return The truncated string, or the original string if it's within the byte limit.
 * @receiver The string to limit.
 */
fun String.limitBytes(maxBytes: Int): String {
    val bytes = this.encodeToByteArray()
    if (bytes.size <= maxBytes) {
        return this
    }

    var currentBytesSum = 0
    var validCharCount = 0
    for (charIndex in this.indices) {
        val charToTest = this[charIndex]
        val charBytes = charToTest.toString().encodeToByteArray().size
        if (currentBytesSum + charBytes > maxBytes) {
            break
        }
        currentBytesSum += charBytes
        validCharCount++
    }
    return this.substring(0, validCharCount)
}

// endregion

// region ── MessageSearchBar ──

/**
 * M3 contextual search bar that replaces the standard MessageTopBar when search is active. Follows the M3 "find in
 * page" pattern: back arrow + text field + "X of Y" counter + prev/next arrows + clear.
 *
 * This uses [TopAppBar] rather than [SearchBar] because we're filtering within an existing conversation (contextual
 * search), not performing primary app-level navigation search.
 */
@Composable
fun MessageSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onClose: () -> Unit,
    resultCount: Int,
    modifier: Modifier = Modifier,
    currentIndex: Int = 0,
    onPrevious: () -> Unit = {},
    onNext: () -> Unit = {},
    onSearch: () -> Unit = {},
) {
    TopAppBar(
        modifier = modifier,
        navigationIcon = {
            IconButton(onClick = onClose) {
                Icon(
                    imageVector = MeshtasticIcons.ArrowBack,
                    contentDescription = stringResource(Res.string.navigate_back),
                )
            }
        },
        title = {
            TextField(
                value = query,
                onValueChange = onQueryChange,
                modifier =
                Modifier.fillMaxWidth().onPreviewKeyEvent { event ->
                    val enter = event.key == Key.Enter || event.key == Key.NumPadEnter
                    if (enter && event.type == KeyEventType.KeyDown) onSearch()
                    enter
                },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { onSearch() }),
                placeholder = {
                    Text(text = stringResource(Res.string.search_messages), style = MaterialTheme.typography.bodyLarge)
                },
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyLarge,
                colors =
                TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                ),
            )
        },
        actions = {
            SideMotion(visible = query.isNotEmpty() && resultCount > 0) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "${currentIndex + 1} / $resultCount",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(end = 4.dp),
                    )
                    IconButton(onClick = onPrevious) {
                        Icon(
                            imageVector = MeshtasticIcons.KeyboardArrowUp,
                            contentDescription = stringResource(Res.string.search_messages),
                        )
                    }
                    IconButton(onClick = onNext) {
                        Icon(
                            imageVector = MeshtasticIcons.KeyboardArrowDown,
                            contentDescription = stringResource(Res.string.search_messages),
                        )
                    }
                }
            }
            SideMotion(visible = query.isNotEmpty()) {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(imageVector = MeshtasticIcons.Close, contentDescription = stringResource(Res.string.clear))
                }
            }
        },
    )
}

// endregion
