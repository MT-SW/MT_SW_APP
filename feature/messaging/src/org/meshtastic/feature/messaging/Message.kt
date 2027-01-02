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
@file:Suppress("TooManyFunctions", "MagicNumber")

package org.meshtastic.feature.messaging

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.isShiftPressed
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import co.touchlab.kermit.Logger
import kotlinx.collections.immutable.ImmutableMap
import kotlinx.collections.immutable.persistentMapOf
import kotlinx.collections.immutable.toPersistentMap
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.common.util.HomoglyphCharacterStringTransformer
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.common.util.nowSeconds
import org.meshtastic.core.model.ContactKey
import org.meshtastic.core.model.ElementLook
import org.meshtastic.core.model.MENTION_TOKEN_REGEX
import org.meshtastic.core.model.Message
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.NodeAddress
import org.meshtastic.core.model.QuickChatAction
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.model.effectiveLongName
import org.meshtastic.core.model.util.MessageSplitter
import org.meshtastic.core.model.util.getChannel
import org.meshtastic.core.repository.WaitingMessage
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.archived_channel_read_only
import org.meshtastic.core.resources.assistant_dictate
import org.meshtastic.core.resources.assistant_dictate_stop
import org.meshtastic.core.resources.assistant_dictate_working
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.image_send_message
import org.meshtastic.core.resources.image_send_title
import org.meshtastic.core.resources.image_upload_cancel
import org.meshtastic.core.resources.image_upload_close
import org.meshtastic.core.resources.image_upload_failed
import org.meshtastic.core.resources.image_upload_retry
import org.meshtastic.core.resources.image_upload_sending
import org.meshtastic.core.resources.message_split_pending
import org.meshtastic.core.resources.msg_send_photo
import org.meshtastic.core.resources.msg_take_photo
import org.meshtastic.core.resources.send
import org.meshtastic.core.resources.transparent_mode_send_blocked
import org.meshtastic.core.resources.type_a_message
import org.meshtastic.core.resources.unknown_channel
import org.meshtastic.core.ui.component.AlertDialog
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.ButtonRow
import org.meshtastic.core.ui.component.ExpandMotion
import org.meshtastic.core.ui.component.FadeMotion
import org.meshtastic.core.ui.component.FloatingBarAbove
import org.meshtastic.core.ui.component.InlineStyle
import org.meshtastic.core.ui.component.InputFieldShape
import org.meshtastic.core.ui.component.MESSAGE_ARRIVE_MS
import org.meshtastic.core.ui.component.MOTION_CHANGE_MS
import org.meshtastic.core.ui.component.ProgressLine
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.ScrollMomentum
import org.meshtastic.core.ui.component.ShareContactDialog
import org.meshtastic.core.ui.component.SideMotion
import org.meshtastic.core.ui.component.SidedRow
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.component.SwitchMotion
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.component.elementLook
import org.meshtastic.core.ui.component.holdBuzz
import org.meshtastic.core.ui.component.rememberMotionScale
import org.meshtastic.core.ui.component.rememberScreenSettled
import org.meshtastic.core.ui.component.rememberScrollGlideMillis
import org.meshtastic.core.ui.component.scrollbarRoom
import org.meshtastic.core.ui.component.smoothHeight
import org.meshtastic.core.ui.component.steerToIndex
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.icon.History
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Mic
import org.meshtastic.core.ui.icon.PhotoCamera
import org.meshtastic.core.ui.icon.Send
import org.meshtastic.core.ui.icon.Warning
import org.meshtastic.core.ui.theme.AppTheme
import org.meshtastic.core.ui.theme.rememberUiOptions
import org.meshtastic.core.ui.util.ChatDraftRequest
import org.meshtastic.core.ui.util.LocalTvMode
import org.meshtastic.core.ui.util.createClipEntry
import org.meshtastic.core.ui.util.isFromSoftKeyboard
import org.meshtastic.core.ui.util.rememberCameraLauncher
import org.meshtastic.core.ui.util.saveAppPhoto
import org.meshtastic.feature.messaging.component.ActionModeTopBar
import org.meshtastic.feature.messaging.component.BulkActions
import org.meshtastic.feature.messaging.component.DeleteMessageDialog
import org.meshtastic.feature.messaging.component.FormattingToolbar
import org.meshtastic.feature.messaging.component.MESSAGE_COMPOSER_MAX_BYTES
import org.meshtastic.feature.messaging.component.MessageMenuAction
import org.meshtastic.feature.messaging.component.MessageSearchBar
import org.meshtastic.feature.messaging.component.MessageTopBar
import org.meshtastic.feature.messaging.component.OutgoingTranslateAction
import org.meshtastic.feature.messaging.component.QuickChatRow
import org.meshtastic.feature.messaging.component.ReplySnippet
import org.meshtastic.feature.messaging.component.ScrollToBottomFab
import org.meshtastic.feature.messaging.component.TranslationModelDownloadDialog
import org.meshtastic.feature.messaging.di.FeatureMessagingCommonMainMtswAccessors
import org.meshtastic.sdk.ConnectionState
import kotlin.math.roundToInt

internal const val RETIRED_CHANNEL_NOTICE_TAG = "retired_channel_notice"
internal const val TRANSPARENT_MODE_SEND_NOTICE_TAG = "transparent_mode_send_notice"

private const val MAX_LINES = 3

/** The width of the chat divided by the font scale, below which it counts as cramped. A usual phone has 360 or more. */
private const val CRAMPED_WIDTH_DP = 300

/** Room left under the message field, so it does not sit on the bottom edge. */
private val INPUT_BOTTOM_GAP = 20.dp

private val COMPOSER_ROW_MIN_HEIGHT = 44.dp

// The formatting toolbar appears with the first letter, together with the translate button.
private const val FORMATTING_TOOLBAR_MIN_CHARS = 1

// Byte counter appears only once the draft is within this much of the limit.
private const val COUNTER_VISIBLE_WITHIN_BYTES = 20

// The field's 4dp outer padding plus half of (56dp field - 48dp button) centres the button on a one-line field.

/**
 * The main screen for displaying and sending messages to a contact or channel.
 *
 * @param contactKey A unique key identifying the contact or channel.
 * @param message An optional message to pre-fill in the input field.
 * @param viewModel The [MessageViewModel] instance for handling business logic and state.
 * @param navigateToNodeDetails Callback to navigate to a node's detail screen.
 * @param navigateToQuickChatOptions Callback to navigate to the quick chat options screen.
 * @param navigateToFilterSettings Callback to navigate to the message filter settings screen.
 * @param onNavigateBack Callback to navigate back from this screen.
 * @param onOpenInPanel Opens this conversation beside the main window; null hides the action.
 */
@Composable
private fun rememberAddIcon(): ImageVector = remember {
    ImageVector.Builder(
        name = "Add",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    )
        .apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(19f, 13f)
                lineTo(13f, 13f)
                lineTo(13f, 19f)
                lineTo(11f, 19f)
                lineTo(11f, 13f)
                lineTo(5f, 13f)
                lineTo(5f, 11f)
                lineTo(11f, 11f)
                lineTo(11f, 5f)
                lineTo(13f, 5f)
                lineTo(13f, 11f)
                lineTo(19f, 11f)
                close()
            }
        }
        .build()
}

@Suppress("LongMethod", "CyclomaticComplexMethod")
@Composable
fun MessageScreen(
    contactKey: String,
    message: String,
    viewModel: MessageViewModel,
    navigateToNodeDetails: (Int) -> Unit,
    navigateToQuickChatOptions: () -> Unit,
    navigateToFilterSettings: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    onOpenInPanel: (() -> Unit)? = null,
) {
    // The message field stands above the floating bar from the start of the change of screens.
    FloatingBarAbove()
    val coroutineScope = rememberCoroutineScope()
    val clipboardManager = LocalClipboard.current
    val focusManager = LocalFocusManager.current

    val nodes by viewModel.nodeList.collectAsStateWithLifecycle()
    val mentionCandidates by remember {
        derivedStateOf {
            nodes
                .associate { it.user.id to MentionCandidate(it.user.id, it.effectiveLongName, it.user.short_name) }
                .toPersistentMap()
        }
    }
    val ourNode by viewModel.ourNodeInfo.collectAsStateWithLifecycle()
    val connectionState by viewModel.connectionState.collectAsStateWithLifecycle()
    val sendBlockedByTransparentMode by viewModel.sendBlockedByTransparentMode.collectAsStateWithLifecycle()
    val channels by viewModel.channels.collectAsStateWithLifecycle()
    val quickChatActions by viewModel.quickChatActions.collectAsStateWithLifecycle(initialValue = emptyList())
    val pagedMessages = viewModel.getMessagesFromPaged(contactKey).collectAsLazyPagingItems()
    val senderMutePrefs = remember { graphAccessor<FeatureMessagingCommonMainMtswAccessors>().senderMutePrefs }
    val historySourcePrefs = remember { graphAccessor<FeatureMessagingCommonMainMtswAccessors>().historySourcePrefs }
    val historySources by historySourcePrefs.sources.collectAsStateWithLifecycle()
    var showInternetHistory by remember { mutableStateOf(false) }
    val senderMutes by senderMutePrefs.mutes.collectAsStateWithLifecycle()
    val contactSettings by viewModel.contactSettings.collectAsStateWithLifecycle(initialValue = emptyMap())
    val homoglyphEncodingEnabled by viewModel.homoglyphEncodingEnabled.collectAsStateWithLifecycle(initialValue = false)

    // UI State managed within this Composable
    var replyingToPacketId by rememberSaveable { mutableStateOf<Int?>(null) }
    var showDeleteDialog by rememberSaveable { mutableStateOf(false) }
    var sharedContact by rememberSaveable { mutableStateOf<Node?>(null) }
    val selectedMessageIds = rememberSaveable { mutableStateOf(emptySet<Long>()) }
    val messageInputState = rememberTextFieldState(message)
    val showQuickChat by viewModel.showQuickChat.collectAsStateWithLifecycle()
    val showFullMessageTimestamps by viewModel.showFullMessageTimestamps.collectAsStateWithLifecycle()
    val filteredCount by viewModel.filteredCount.collectAsStateWithLifecycle()
    val showFiltered by viewModel.showFiltered.collectAsStateWithLifecycle()
    val filteringDisabled = contactSettings[contactKey]?.filteringDisabled ?: false
    val messageFilterEnabled by viewModel.messageFilterEnabled.collectAsStateWithLifecycle()
    val isSearchActive by viewModel.isSearchActive.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val searchResults by viewModel.searchResults.collectAsStateWithLifecycle()
    val searchResultIndex by viewModel.searchResultIndex.collectAsStateWithLifecycle()
    val searchSubmitted by viewModel.searchSubmitted.collectAsStateWithLifecycle()
    val currentSearchResult by viewModel.currentSearchResult.collectAsStateWithLifecycle()
    val translationAvailable by viewModel.translationAvailable.collectAsStateWithLifecycle()
    val translationDialogState by viewModel.translationDialogState.collectAsStateWithLifecycle()

    LaunchedEffect(contactKey) { Logger.i { "Wiadomości: otwarta rozmowa (${ContactKey(contactKey).logLabel})" } }

    // Read the stored draft before wiring the composer up, so its initial empty value cannot erase one.
    LaunchedEffect(contactKey) { viewModel.loadDraft(contactKey) }

    val storedDraft by viewModel.draftMessage.collectAsStateWithLifecycle()

    // Seed the composer once the draft arrives, unless the screen was opened with a message to prefill.
    LaunchedEffect(storedDraft) {
        val draft = storedDraft
        if (!draft.isNullOrEmpty() && messageInputState.text.isEmpty()) {
            messageInputState.setTextAndPlaceCursorAtEnd(draft)
        }
    }

    // MT_SW: the link of a shared hike waits for the next conversation that opens.
    LaunchedEffect(messageInputState) {
        ChatDraftRequest.text.value?.let { text ->
            messageInputState.setTextAndPlaceCursorAtEnd(text)
            ChatDraftRequest.text.value = null
        }
    }

    // Sync text field changes back to ViewModel draft
    LaunchedEffect(messageInputState) {
        snapshotFlow { messageInputState.text.toString() }.collect { text -> viewModel.setDraftMessage(text) }
    }

    // Prevent the message TextField from stealing focus when the screen opens
    SideEffect(contactKey) { focusManager.clearFocus() }

    // Tell the notification path this conversation is on screen, so an arriving message for it is not announced twice.
    LifecycleResumeEffect(contactKey) {
        viewModel.onConversationVisible(contactKey)
        onPauseOrDispose { viewModel.onConversationHidden(contactKey) }
    }

    // Derived state, memoized for performance
    val isRetiredChannel = remember(contactKey) { ContactKey(contactKey).isRetired }
    val channelInfo =
        remember(contactKey, channels) {
            val parsedKey = ContactKey(contactKey)
            val index = parsedKey.channelOrNull
            val id = parsedKey.addressString
            val name = index?.let { channels.getChannel(it)?.name } // channels can be null initially
            Triple(index, id, name)
        }
    val (channelIndex, nodeId, rawChannelName) = channelInfo
    val unknownChannelText = stringResource(Res.string.unknown_channel)
    // A retired channel has no slot to look a name up in — its own stored label is all that is left of it.
    val retiredName = contactSettings[contactKey]?.displayName.orEmpty()
    val channelName = rawChannelName ?: retiredName.ifEmpty { unknownChannelText }
    val isChannelChat =
        channelIndex != null &&
            channelIndex != NodeAddress.PKC_CHANNEL_INDEX &&
            nodeId == NodeAddress.ID_BROADCAST &&
            rawChannelName != null

    val fieldGuard = remember { graphAccessor<FeatureMessagingCommonMainMtswAccessors>().fieldGuardPrefs }
    val returnPlan by fieldGuard.plan.collectAsStateWithLifecycle()
    val allWaiting by fieldGuard.waiting.collectAsStateWithLifecycle()
    var scheduling by remember { mutableStateOf(false) }
    // Only a direct chat has a node to wait for.
    val directNode = if (nodeId == NodeAddress.ID_BROADCAST) null else nodes.firstOrNull { it.user.id == nodeId }

    val title =
        remember(nodeId, channelName, viewModel, nodes) {
            when (nodeId) {
                NodeAddress.ID_BROADCAST -> channelName
                else -> viewModel.getLongName(nodeId)
            }
        }

    val isMismatchKey =
        remember(channelIndex, nodeId, viewModel) {
            channelIndex == NodeAddress.PKC_CHANNEL_INDEX && viewModel.getNode(nodeId).mismatchKey
        }

    val inSelectionMode by remember { derivedStateOf { selectedMessageIds.value.isNotEmpty() } }

    // No cache window here: this pane renders inside ThreePaneScaffold's LookaheadScope, where a
    // prefetched item can reach the main placement pass before the lookahead pass has measured it.
    val listState = rememberLazyListState()

    // Read aloud / translate a whole conversation, from the menu with the three dots: what is on the screen or all.
    val speaker = rememberSpeaker()
    var readingAloud by remember { mutableStateOf(false) }
    val visibleMessages: () -> List<Message> = {
        val byId = pagedMessages.itemSnapshotList.items.associateBy { it.uuid }
        listState.layoutInfo.visibleItemsInfo.mapNotNull { byId[it.key] }.sortedBy { it.receivedTime }
    }
    val readAloud: (List<Message>) -> Unit = { list ->
        val text =
            list
                .filter { it.text.isNotBlank() }
                .joinToString("\n") { m ->
                    val shown = if (m.showTranslated) m.translatedText ?: m.text else m.text
                    val who = m.node.user.long_name.ifBlank { m.node.user.short_name }
                    if (who.isBlank()) shown else "$who: $shown"
                }
        if (text.isNotBlank()) {
            speaker.speak(text)
            readingAloud = true
        }
    }

    // Track unread messages using lightweight metadata queries
    val hasUnreadMessages by viewModel.hasUnreadMessages.collectAsStateWithLifecycle()
    val unreadCount by viewModel.unreadCount.collectAsStateWithLifecycle()
    val firstUnreadMessageUuid by viewModel.firstUnreadMessageUuid.collectAsStateWithLifecycle()

    var hasPerformedInitialScroll by rememberSaveable(contactKey) { mutableStateOf(false) }

    // The list of messages is drawn only when the screen has slid in; until then the place stays empty,
    // while the messages already load in the background. The first scroll waits for the list too.
    val screenSettled = rememberScreenSettled(MESSAGES_SHOWN_AT)

    // The list is shown (fades in) once it has scrolled to its place, so nothing jumps in front of the person. The
    // rows do not animate on their own until then. A pause is the fallback if the scroll never finishes.
    var showAnyway by remember { mutableStateOf(false) }
    LaunchedEffect(screenSettled) {
        if (screenSettled) {
            delay(LIST_SHOW_FALLBACK_MS)
            showAnyway = true
        }
    }
    val listReady = hasPerformedInitialScroll || showAnyway
    // An empty conversation has nothing to scroll to, so the field does not wait for the fallback pause.
    val nothingToShow =
        screenSettled && pagedMessages.itemCount == 0 && pagedMessages.loadState.refresh is LoadState.NotLoading
    // Only once the whole screen has slid in, not at the part of it where the list starts to be built: the rise
    // then ran behind the screen change and the messages seemed to just appear.
    val screenShown = rememberScreenSettled()
    val chatEntrance = rememberChatEntrance(contactKey, screenShown && (listReady || nothingToShow))

    val gradualMessages = rememberUiOptions()[UiOptions.MESSAGE_REVEAL] == UiOptions.MESSAGE_REVEAL_GRADUAL
    val reveal =
        rememberMessageReveal(
            contactKey = contactKey,
            enabled = gradualMessages,
            listState = listState,
            messages = pagedMessages,
            hasUnread = hasUnreadMessages,
            // The waiting messages come in only after the conversation itself has risen.
            listReady = listReady && chatEntrance.risen,
            emptyAtOpen = nothingToShow,
        )
    val pendingCount by remember(reveal) { derivedStateOf { reveal?.held(pagedMessages)?.size ?: 0 } }

    // The number on the pill counts received messages only; one's own can wait in the queue between them.
    val pendingReceived by
        remember(reveal) { derivedStateOf { reveal?.held(pagedMessages)?.count { !it.fromLocal } ?: 0 } }

    // The button to scroll down shows only once the list has stayed away from the bottom a moment, so it does not
    // flash while a new message slides into view by itself.
    // MT_SW: while the waiting messages slide in, the ones still held stand below as rows of no height, so the list
    // could be scrolled "further": that is not being away from the bottom, and no arrow is wanted then.
    val slidingIn = reveal?.following == true && pendingCount > 0
    val awayFromBottom = listState.canScrollBackward && !slidingIn
    var showScrollFab by remember { mutableStateOf(false) }
    LaunchedEffect(awayFromBottom) {
        if (awayFromBottom) delay(SCROLL_FAB_DELAY_MS)
        showScrollFab = awayFromBottom
    }

    // Find the index of the first unread message in the paged list
    val firstUnreadIndex by
        remember(pagedMessages.itemCount, firstUnreadMessageUuid) {
            derivedStateOf {
                firstUnreadMessageUuid?.let { uuid ->
                    pagedMessages.itemSnapshotList.indexOfFirst { it?.uuid == uuid }.takeIf { it != -1 }
                }
            }
        }

    // Scroll to first unread message on initial load
    LaunchedEffect(
        screenSettled,
        hasPerformedInitialScroll,
        firstUnreadIndex,
        pagedMessages.itemCount,
        hasUnreadMessages,
        firstUnreadMessageUuid,
    ) {
        if (!screenSettled || hasPerformedInitialScroll || pagedMessages.itemCount == 0) return@LaunchedEffect
        if (hasUnreadMessages == null) return@LaunchedEffect // Wait for DB state to initialize

        if (hasUnreadMessages == true) {
            if (firstUnreadMessageUuid == null) return@LaunchedEffect // Wait for UUID query

            val index = firstUnreadIndex
            val sliding = if (gradualMessages) oldestSlidingIndex(pagedMessages.itemSnapshotList.items) else null
            if (sliding != null) {
                // Sliding in starts just before the oldest waiting message. At once, not as a glide: the list is about
                // to be shown and must stand still until the first one slides in.
                listState.scrollToItem((sliding + 1).coerceAtMost(pagedMessages.itemCount - 1))
                hasPerformedInitialScroll = true
            } else if (index != null) {
                // The old way shows some unread ones right away.
                coroutineScope.launch { listState.scrollToFirstUnread(index) }
                hasPerformedInitialScroll = true
            } else {
                // The first unread message is deeper than the currently loaded pages.
                // Scroll to the end of the loaded items to trigger the next page load.
                // This will re-trigger this LaunchedEffect until we find the message.
                listState.scrollToItem(pagedMessages.itemCount - 1)
            }
        } else {
            // If no unread messages, just scroll to bottom (most recent)
            listState.scrollToItem(0)
            hasPerformedInitialScroll = true
        }
    }

    // Scroll to the current search result when navigating prev/next
    val searchGlideMs = rememberScrollGlideMillis()
    val searchMomentum = remember { ScrollMomentum() }
    val searchDensity = LocalDensity.current.density
    LaunchedEffect(currentSearchResult) {
        val targetUuid = currentSearchResult?.uuid ?: return@LaunchedEffect
        // MT_SW: the search looks through the whole history, the list holds only its newest part.
        val index = pagedMessages.loadUpTo(targetUuid)
        // MT_SW: a calm ride without the jump close first; the next result bends the ride instead of stopping it.
        if (index != -1) {
            // A page just read is in the data before the list has laid it out, and the list does not scroll to a row
            // it does not know yet: the oldest result, at the end of a new page, stayed out of view.
            val laidOut =
                withTimeoutOrNull(PAGE_WAIT_MS) {
                    snapshotFlow { listState.layoutInfo.totalItemsCount > index }.first { it }
                }
            if (laidOut == null) Logger.w { "Wyszukiwanie: lista nie doszła do pozycji $index" }
            listState.steerToIndex(index, searchMomentum, searchGlideMs, searchDensity)
        }
    }

    // Who sent the newest unread message, for the jump-to-latest pill. Own messages are never unread, so this is
    // simply the newest loaded message that did not come from this device.
    val newestUnreadSender by
        remember(pagedMessages.itemCount, unreadCount) {
            derivedStateOf {
                if (unreadCount == 0) {
                    null
                } else {
                    pagedMessages.itemSnapshotList
                        .firstOrNull { it != null && !it.fromLocal && !it.read }
                        ?.node
                        // Blank, not just empty: a name of only spaces would render an empty pill.
                        ?.let { node ->
                            node.effectiveLongName.takeIf { it.isNotBlank() }
                                ?: node.user.short_name.takeIf { it.isNotBlank() }
                        }
                }
            }
        }

    val onEvent: (MessageScreenEvent) -> Unit =
        remember(viewModel, contactKey, messageInputState, ourNode) {
            fun handle(event: MessageScreenEvent) {
                when (event) {
                    is MessageScreenEvent.SendMessage -> {
                        viewModel.sendMessage(event.text, contactKey, event.replyingToPacketId)
                        if (event.replyingToPacketId != null) replyingToPacketId = null
                        messageInputState.clearText()
                        viewModel.clearDraftMessage()
                    }

                    is MessageScreenEvent.SendReaction ->
                        viewModel.sendReaction(event.emoji, event.messageId, contactKey)

                    is MessageScreenEvent.DeleteMessages -> {
                        viewModel.deleteMessages(event.ids)
                        selectedMessageIds.value = emptySet()
                        showDeleteDialog = false
                    }

                    is MessageScreenEvent.ClearUnreadCount ->
                        viewModel.clearUnreadCount(contactKey, event.messageUuid, event.lastReadTimestamp)

                    is MessageScreenEvent.NodeDetails -> navigateToNodeDetails(event.node.num)

                    is MessageScreenEvent.SetTitle -> viewModel.setTitle(event.title)

                    is MessageScreenEvent.NavigateToNodeDetails -> navigateToNodeDetails(event.nodeNum)

                    MessageScreenEvent.NavigateBack -> onNavigateBack()

                    is MessageScreenEvent.CopyToClipboard -> {
                        coroutineScope.launch { clipboardManager.setClipEntry(createClipEntry(event.text, event.text)) }
                        selectedMessageIds.value = emptySet()
                    }

                    is MessageScreenEvent.TranslateMessage -> viewModel.translateMessage(event.message)

                    is MessageScreenEvent.ToggleShowTranslated -> viewModel.toggleShowTranslated(event.message)
                }
            }

            ::handle
        }

    if (showInternetHistory && channelIndex != null) {
        InternetHistoryDialog(
            channelIndex = channelIndex,
            channelName = channelName,
            onDismiss = { showInternetHistory = false },
        )
    }

    if (showDeleteDialog) {
        DeleteMessageDialog(
            count = selectedMessageIds.value.size,
            onConfirm = { onEvent(MessageScreenEvent.DeleteMessages(selectedMessageIds.value.toList())) },
            onDismiss = { showDeleteDialog = false },
        )
    }

    TranslationModelDownloadDialog(
        state = translationDialogState,
        onConfirm = viewModel::confirmTranslationModelDownload,
        onDismiss = viewModel::dismissTranslationDialog,
    )

    sharedContact?.let { contact -> ShareContactDialog(contact = contact, onDismiss = { sharedContact = null }) }

    val originalMessage by
        remember(replyingToPacketId, pagedMessages.itemCount) {
            derivedStateOf {
                replyingToPacketId?.let { id -> pagedMessages.itemSnapshotList.firstOrNull { it?.packetId == id } }
            }
        }

    if (scheduling) {
        val plan = { sendAt: Long ->
            val text = messageInputState.text.toString().trim()
            if (text.isNotEmpty()) {
                fieldGuard.add(
                    WaitingMessage(
                        id = nowMillis,
                        contactKey = contactKey,
                        nodeNum = directNode?.num ?: 0,
                        text = text,
                        queuedAt = nowSeconds.toInt(),
                        sendAt = sendAt,
                    ),
                )
                messageInputState.clearText()
            }
            scheduling = false
        }
        ScheduleSendWindow(
            directChat = directNode != null,
            onWhenAvailable = { plan(0L) },
            onTime = plan,
            onDismiss = { scheduling = false },
        )
    }

    // MT_SW: with a very large interface or font the chat has little room for text. Then, and only then, some things
    // take less of it, so that nothing lies on anything else.
    var chatWidth by remember { mutableIntStateOf(0) }
    val density = LocalDensity.current
    val cramped = chatWidth > 0 && chatWidth / density.density / density.fontScale < CRAMPED_WIDTH_DP

    Scaffold(
        modifier = modifier.fillMaxSize().onSizeChanged { chatWidth = it.width },
        topBar = {
            val barKind =
                if (inSelectionMode) {
                    BAR_SELECTION
                } else if (isSearchActive) {
                    BAR_SEARCH
                } else {
                    BAR_TITLE
                }
            SwitchMotion(targetState = barKind, baseMs = MOTION_CHANGE_MS) { bar ->
                if (bar == BAR_SELECTION) {
                    ActionModeTopBar(
                        selectedCount = selectedMessageIds.value.size,
                        onAction = { action ->
                            when (action) {
                                MessageMenuAction.ClipboardCopy -> {
                                    val copiedText =
                                        (0 until pagedMessages.itemCount)
                                            .mapNotNull { pagedMessages[it] }
                                            .filter { it.uuid in selectedMessageIds.value }
                                            .joinToString("\n") {
                                                // Copy what the bubble displays (matches the sheet's Copy action)
                                                it.displayedText(searching = isSearchActive && searchQuery.isNotEmpty())
                                            }
                                    onEvent(MessageScreenEvent.CopyToClipboard(copiedText))
                                }

                                MessageMenuAction.Delete -> showDeleteDialog = true

                                MessageMenuAction.Dismiss -> selectedMessageIds.value = emptySet()

                                MessageMenuAction.SelectAll -> {
                                    // Note: Select All is disabled with pagination since we don't have
                                    // access to the full message list. This would need to be reworked
                                    // to select all currently loaded items instead.
                                    selectedMessageIds.value =
                                        if (selectedMessageIds.value.size == pagedMessages.itemCount) {
                                            emptySet()
                                        } else {
                                            (0 until pagedMessages.itemCount)
                                                .mapNotNull { pagedMessages[it]?.uuid }
                                                .toSet()
                                        }
                                }
                            }
                        },
                    )
                } else if (bar == BAR_SEARCH) {
                    MessageSearchBar(
                        query = searchQuery,
                        onQueryChange = viewModel::setSearchQuery,
                        onClose = viewModel::closeSearch,
                        // The counter and the arrows come once the search is confirmed with Enter.
                        resultCount = if (searchSubmitted) searchResults.size else 0,
                        onSearch = viewModel::submitSearch,
                        currentIndex = searchResultIndex,
                        onPrevious = viewModel::navigateToPreviousResult,
                        onNext = viewModel::navigateToNextResult,
                    )
                } else {
                    MessageTopBar(
                        title = title,
                        directChat = directNode != null,
                        channelIndex = channelIndex,
                        mismatchKey = isMismatchKey,
                        onNavigateBack = {
                            // The back arrow also hides the keyboard, so the way out is one tap.
                            focusManager.clearFocus()
                            onEvent(MessageScreenEvent.NavigateBack)
                        },
                        onOpenInPanel = onOpenInPanel,
                        channels = channels,
                        channelIndexParam = channelIndex,
                        showQuickChat = showQuickChat,
                        onToggleQuickChat = viewModel::toggleShowQuickChat,
                        onNavigateToQuickChatOptions = navigateToQuickChatOptions,
                        showFilterToggle = messageFilterEnabled,
                        filteringDisabled = filteringDisabled,
                        onToggleFilteringDisabled = {
                            viewModel.setContactFilteringDisabled(contactKey, !filteringDisabled)
                        },
                        filteredCount = filteredCount,
                        showFiltered = showFiltered,
                        onToggleShowFiltered = viewModel::toggleShowFiltered,
                        onNavigateToFilterSettings = navigateToFilterSettings,
                        onSearchClick = viewModel::toggleSearch,
                        cramped = cramped,
                        onInternetHistory =
                        if (historySources.isNotEmpty() && isChannelChat) {
                            ({ showInternetHistory = true })
                        } else {
                            null
                        },
                        bulk =
                        BulkActions(
                            reading = readingAloud,
                            translationAvailable = translationAvailable,
                            onReadVisible = { readAloud(visibleMessages()) },
                            onReadAll = { coroutineScope.launch { readAloud(viewModel.allMessages(contactKey)) } },
                            onStopReading = {
                                speaker.stop()
                                readingAloud = false
                            },
                            onTranslateVisible = { viewModel.translateMessages(visibleMessages()) },
                            onTranslateAll = {
                                coroutineScope.launch {
                                    viewModel.translateMessages(viewModel.allMessages(contactKey))
                                }
                            },
                        ),
                    )
                }
            }
        },
        bottomBar = {
            Box(Modifier.chatBar(chatEntrance).padding(end = scrollbarRoom)) {
                ComposerOrNotice(
                    isRetiredChannel = isRetiredChannel,
                    sendBlockedByTransparentMode = sendBlockedByTransparentMode,
                ) {
                    Column {
                        // MT_SW: cramped, the quick buttons make way for the reply card until it is closed.
                        AnimatedVisibility(visible = showQuickChat && !(cramped && originalMessage != null)) {
                            QuickChatRow(
                                enabled = connectionState is ConnectionState.Connected,
                                actions = quickChatActions,
                                onClick = { action ->
                                    handleQuickChatAction(
                                        action = action,
                                        messageInputState = messageInputState,
                                        onSendMessage = { text -> onEvent(MessageScreenEvent.SendMessage(text)) },
                                    )
                                },
                            )
                        }
                        ReplySnippet(
                            originalMessage = originalMessage?.let { SplitReassembly().quoted(it) },
                            onClearReply = { replyingToPacketId = null },
                            ourNode = ourNode,
                            textLines = if (cramped) 1 else 2,
                        )
                        MessageInput(
                            newestMessageId = if (pagedMessages.itemCount > 0) pagedMessages.peek(0)?.uuid else null,
                            isEnabled = connectionState is ConnectionState.Connected,
                            isHomoglyphEncodingEnabled = homoglyphEncodingEnabled,
                            textFieldState = messageInputState,
                            mentionCandidates = mentionCandidates,
                            onSchedule = { scheduling = true },
                            onSendMessage = {
                                val messageText = messageInputState.text.toString().trim { it.isWhitespace() }
                                if (messageText.isNotEmpty()) {
                                    onEvent(MessageScreenEvent.SendMessage(messageText, replyingToPacketId))
                                }
                            },
                        )
                    }
                }
            }
        },
    ) { paddingValues ->
        // MT_SW: the field, the reply card and the rows above it float over the messages, with no strip of their own,
        // so
        // the list keeps the bottom padding inside (as room to scroll) instead of ending above them.
        val layoutDirection = LocalLayoutDirection.current
        val bottomInset = paddingValues.calculateBottomPadding()
        // On a TV this catch-all focus target would swallow the D-pad before it reaches a message.
        val listFocus = if (LocalTvMode.current) Modifier else Modifier.focusable()
        Box(
            Modifier.fillMaxSize()
                .padding(
                    start = paddingValues.calculateStartPadding(layoutDirection),
                    top = paddingValues.calculateTopPadding(),
                    end = paddingValues.calculateEndPadding(layoutDirection),
                )
                // Any touch on the messages (tap, also on a message, or drag) hides the keyboard; nothing is consumed.
                .pointerInput(Unit) {
                    awaitEachGesture {
                        awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                        focusManager.clearFocus()
                    }
                }
                .then(listFocus),
        ) {
            if (screenSettled) {
                // The list and the field below it rise together; only what is on the screen is drawn.
                MessageListPaged(
                    modifier = Modifier.fillMaxSize().chatList(chatEntrance),
                    itemAnimations = listReady,
                    listState = listState,
                    state =
                    MessageListPagedState(
                        nodes = nodes,
                        ourNode = ourNode,
                        messages = pagedMessages,
                        selectedIds = selectedMessageIds,
                        contactKey = contactKey,
                        firstUnreadMessageUuid = firstUnreadMessageUuid,
                        hasUnreadMessages = hasUnreadMessages == true,
                        bottomInset = bottomInset,
                        filteredCount = filteredCount,
                        showFiltered = showFiltered,
                        filteringDisabled = filteringDisabled,
                        searchQuery = if (isSearchActive) searchQuery else "",
                        translationAvailable = translationAvailable,
                        showFullMessageTimestamps = showFullMessageTimestamps,
                        canReact = !isRetiredChannel && !sendBlockedByTransparentMode,
                        canSend = !isRetiredChannel && !sendBlockedByTransparentMode,
                        senderMutes = senderMutes,
                        waiting = allWaiting.filter { it.contactKey == contactKey },
                        reveal = reveal,
                    ),
                    handlers =
                    MessageListHandlers(
                        onRemoveWaiting = fieldGuard::remove,
                        onUnreadChanged = { messageUuid, timestamp ->
                            onEvent(MessageScreenEvent.ClearUnreadCount(messageUuid, timestamp))
                        },
                        // A retired conversation is read-only; the send path refuses these anyway, so do not offer
                        // them.
                        onSendReaction =
                        if (isRetiredChannel) {
                            { _, _ -> }
                        } else {
                            { emoji, id -> onEvent(MessageScreenEvent.SendReaction(emoji, id)) }
                        },
                        onClickChip = { onEvent(MessageScreenEvent.NodeDetails(it)) },
                        onDeleteMessages = { viewModel.deleteMessages(it) },
                        onResendMessage = { message ->
                            viewModel.resendMessage(message.uuid, contactKey)
                        },
                        onReply = { message -> if (!isRetiredChannel) replyingToPacketId = message?.packetId },
                        onTranslate = { onEvent(MessageScreenEvent.TranslateMessage(it)) },
                        onToggleTranslation = { onEvent(MessageScreenEvent.ToggleShowTranslated(it)) },
                        onMuteSender = { message, until ->
                            senderMutePrefs.setMuteUntil(contactKey, message.node.num, until)
                        },
                    ),
                    quickEmojis = viewModel.frequentEmojis,
                )
            }
            FadeMotion(
                value = returnPlan?.takeIf { !it.sent && it.isDue(nowMillis) },
                modifier = Modifier.align(Alignment.TopCenter),
            ) { plan ->
                ReturnDueBar(plan = plan, onConfirm = { fieldGuard.setPlan(null) })
            }
            // Show FAB if we can scroll towards the newest messages (index 0).
            // MT_SW: a handful of new messages slides in by itself; only a bigger number is worth announcing.
            val showPill = reveal != null && pendingReceived >= NEW_MESSAGES_NOTICE_FROM && !reveal.following
            FadeMotion(
                value = pendingReceived.takeIf { showPill },
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = bottomInset + 8.dp),
            ) { count ->
                PendingMessagesPill(
                    count = count,
                    onClick = { coroutineScope.launch { reveal?.resume(listState, pagedMessages) } },
                )
            }
            FadeMotion(
                visible = !showPill && showScrollFab,
                modifier = Modifier.matchParentSize(),
            ) {
                Box(modifier = Modifier.fillMaxSize().padding(end = scrollbarRoom, bottom = bottomInset)) {
                    ScrollToBottomFab(
                        coroutineScope = coroutineScope,
                        listState = listState,
                        // Fewer than that: just the arrow down, without the number and the name.
                        unreadCount = unreadCount.takeIf { it >= NEW_MESSAGES_NOTICE_FROM } ?: 0,
                        newestUnreadSender = newestUnreadSender,
                    )
                }
            }
        }
    }
}

/**
 * The position of the message in the list, reading older pages until it is among them; -1 when it is not there at all.
 * The list does not move while they are read.
 */
private suspend fun LazyPagingItems<Message>.loadUpTo(uuid: Long): Int {
    while (true) {
        val index = itemSnapshotList.indexOfFirst { it?.uuid == uuid }
        val count = itemCount
        if (index != -1 || count == 0 || loadState.append.endOfPaginationReached) return index
        // Reading the last row is what makes the pager fetch the next page.
        get(count - 1)
        val more =
            withTimeoutOrNull(PAGE_WAIT_MS) {
                snapshotFlow { itemCount > count || loadState.append.endOfPaginationReached }.first { it }
            }
        if (more == null) {
            Logger.w { "Wyszukiwanie: starsze wiadomości się nie wczytały, wczytanych $count" }
            return -1
        }
    }
}

private const val PAGE_WAIT_MS = 3000L

/**
 * Handles a quick chat action, either appending its message to the input field or sending it directly.
 *
 * @param action The [QuickChatAction] to handle.
 * @param messageInputState The [TextFieldState] of the message input field.
 * @param onSendMessage Lambda to call when a message needs to be sent.
 */
private fun handleQuickChatAction(
    action: QuickChatAction,
    messageInputState: TextFieldState,
    onSendMessage: (String) -> Unit,
) {
    org.meshtastic.feature.messaging.component.handleQuickChatAction(
        action = action,
        currentText = messageInputState.text.toString(),
        onUpdateText = { newText -> messageInputState.setTextAndPlaceCursorAtEnd(newText) },
        onSendMessage = onSendMessage,
    )
}

private const val MENTION_SUGGESTION_LIMIT = 5

/** An in-progress `@name` the user is typing (before selection completes it into a `@!<hex>` token). */
internal data class MentionQuery(val start: Int, val end: Int, val query: String)

/**
 * Detects an active @mention query: an `@` at the caret that starts a word and is followed only by non-whitespace.
 * Returns null when there is nothing to autocomplete (already-completed tokens include a trailing space, so they fail
 * the no-whitespace check).
 */
@Suppress("ReturnCount") // Guard clauses read more clearly than a single nested expression here.
internal fun currentMentionQuery(text: String, selection: TextRange): MentionQuery? {
    if (!selection.collapsed) return null
    val cursor = selection.start
    if (cursor == 0) return null
    val at = text.lastIndexOf('@', cursor - 1)
    if (at < 0) return null
    if (at > 0 && !text[at - 1].isWhitespace()) return null
    val query = text.substring(at + 1, cursor)
    if (query.any { it.isWhitespace() }) return null
    return MentionQuery(at, cursor, query)
}

/**
 * Lightweight mention target — contains only fields that affect composer presentation. A telemetry-only [Node] change
 * leaves a [MentionCandidate] unchanged so the composable's recomposition scope stays narrow. Normalized fields are
 * cached once so matching does not allocate three lowercase strings per candidate on every keystroke.
 */
internal data class MentionCandidate(val id: String, val longName: String, val shortName: String) {
    private val normalizedId = id.lowercase()
    private val normalizedLongName = longName.lowercase()
    private val normalizedShortName = shortName.lowercase()

    fun matchesNormalizedQuery(query: String): Boolean =
        normalizedLongName.contains(query) || normalizedShortName.contains(query) || normalizedId.contains(query)
}

internal fun matchingMentionCandidates(
    candidates: Collection<MentionCandidate>,
    query: String,
    limit: Int = MENTION_SUGGESTION_LIMIT,
): List<MentionCandidate> = when {
    limit <= 0 -> emptyList()

    query.isEmpty() -> candidates.take(limit)

    else -> {
        val normalizedQuery = query.lowercase()
        candidates.asSequence().filter { it.matchesNormalizedQuery(normalizedQuery) }.take(limit).toList()
    }
}

/** Regex-backed inline-markdown style ranges for the live TextField path — avoids the IntelliJ GFM parser. */
private val LIVE_BOLD = Regex("\\*\\*([^*]+)\\*\\*")
private val LIVE_ITALIC = Regex("(?<!\\*)\\*([^*]+)\\*(?!\\*)") // single *, not part of **
private val LIVE_STRIKE = Regex("~~([^~]+)~~")
private val LIVE_CODE = Regex("`([^`]+)`")

internal data class LiveStyleSpan(val range: IntRange, val style: InlineStyle)

// Common Kotlin has no MatchGroup.range; every LIVE_* match is its group wrapped in fixed-width delimiters.
private fun MatchResult.innerRange(delimiterWidth: Int) = (range.first + delimiterWidth)..(range.last - delimiterWidth)

/**
 * Detects live-markdown spans in [source] using simple regex patterns instead of a full GFM AST parser.
 *
 * The live composer intentionally previews only asterisk emphasis, strikethrough, and inline code. Underscore emphasis
 * remains raw while editing, but the sent message still uses the full Markdown renderer.
 */
internal fun liveInlineMarkdownStyleRanges(source: String): List<LiveStyleSpan> {
    if (!source.any { it in LIVE_STYLE_DELIMITER_SET }) return emptyList()
    val codeMatches = LIVE_CODE.findAll(source).toList()
    // Returns true when either delimiter boundary of this match falls inside a code span. Markdown entirely inside
    // code, or malformed markdown crossing a code boundary, must not add styling. A code span nested inside outer
    // emphasis is still allowed, so outer bold text can retain both its bold span and an inner code span.
    val isBlockedByCodeSpan: (MatchResult) -> Boolean = { match ->
        codeMatches.any { codeMatch -> match.range.first in codeMatch.range || match.range.last in codeMatch.range }
    }
    return buildList {
        LIVE_BOLD.findAll(source).filterNot(isBlockedByCodeSpan).forEach {
            add(LiveStyleSpan(it.innerRange(2), InlineStyle.Bold))
        }
        LIVE_ITALIC.findAll(source).filterNot(isBlockedByCodeSpan).forEach {
            add(LiveStyleSpan(it.innerRange(1), InlineStyle.Italic))
        }
        LIVE_STRIKE.findAll(source).filterNot(isBlockedByCodeSpan).forEach {
            add(LiveStyleSpan(it.innerRange(2), InlineStyle.Strikethrough))
        }
        codeMatches.forEach { add(LiveStyleSpan(it.innerRange(1), InlineStyle.Code)) }
    }
        .sortedWith(compareBy<LiveStyleSpan>({ it.range.first }, { it.range.last }, { it.style.ordinal }))
}

private val LIVE_STYLE_DELIMITER_SET = setOf('*', '~', '`')

internal data class MentionReplacement(val range: IntRange, val text: String)

internal data class MentionOutputPlan(val replacements: List<MentionReplacement>, val styleSpans: List<LiveStyleSpan>)

/**
 * Builds presentation edits from the immutable source buffer. Markdown is parsed before friendly-name replacement so
 * display names containing `*`, `~`, or backticks cannot introduce formatting that was not present in the stored text.
 */
internal fun mentionOutputPlan(source: String, candidatesById: Map<String, MentionCandidate>): MentionOutputPlan {
    val replacements =
        MENTION_TOKEN_REGEX.findAll(source)
            .mapNotNull { match ->
                val candidate = candidatesById[match.groupValues[1]] ?: return@mapNotNull null
                MentionReplacement(match.range, "@" + candidate.longName.ifEmpty { candidate.shortName })
            }
            .toList()
    val styleSpans = remapStyleSpans(liveInlineMarkdownStyleRanges(source), replacements)
    return MentionOutputPlan(replacements, styleSpans)
}

/** Remaps source-buffer style ranges through non-overlapping mention replacements. */
internal fun remapStyleSpans(spans: List<LiveStyleSpan>, replacements: List<MentionReplacement>): List<LiveStyleSpan> {
    if (spans.isEmpty() || replacements.isEmpty()) return spans
    val sortedReplacements = replacements.sortedBy { it.range.first }
    return spans.mapNotNull { span ->
        val start = remapBoundary(span.range.first, sortedReplacements, preferReplacementEnd = false)
        val endExclusive = remapBoundary(span.range.last + 1, sortedReplacements, preferReplacementEnd = true)
        if (start >= endExclusive) null else span.copy(range = start until endExclusive)
    }
}

private fun remapBoundary(
    sourceOffset: Int,
    replacements: List<MentionReplacement>,
    preferReplacementEnd: Boolean,
): Int {
    var delta = 0
    var mappedOffset: Int? = null
    val iterator = replacements.iterator()
    while (iterator.hasNext() && mappedOffset == null) {
        val replacement = iterator.next()
        val sourceStart = replacement.range.first
        val sourceEndExclusive = replacement.range.last + 1
        mappedOffset =
            when {
                sourceOffset <= sourceStart -> sourceOffset + delta

                sourceOffset < sourceEndExclusive ->
                    sourceStart + delta + if (preferReplacementEnd) replacement.text.length else 0

                else -> {
                    delta += replacement.text.length - (sourceEndExclusive - sourceStart)
                    null
                }
            }
    }
    return mappedOffset ?: sourceOffset + delta
}

/**
 * Displays `@!<hex>` tokens as `@FriendlyName` and applies live inline-markdown styling (bold/italic/strikethrough/
 * code) while typing. Both are presentation-only via [OutputTransformation]: the stored buffer keeps the hex wire form
 * and the raw markdown delimiters, so the bytes sent are unchanged.
 *
 * [candidatesById] is read on every transform, so the caller can hand the field one long-lived instance and still feed
 * it the latest node names. A fresh instance while the field is focused restarts the IME session, which on Android
 * hides and re-shows the keyboard.
 */
private fun mentionOutputTransformation(candidatesById: () -> Map<String, MentionCandidate>) = OutputTransformation {
    val source = toString()
    // Fast path: plain text with no mention tokens or markdown delimiters — skip all scanning.
    val hasMention = source.indexOf('@') >= 0
    val needsStyle = hasMention || source.any { it in LIVE_STYLE_DELIMITER_SET }
    if (!needsStyle) return@OutputTransformation

    val plan = mentionOutputPlan(source, candidatesById())
    for (replacement in plan.replacements.asReversed()) {
        replace(replacement.range.first, replacement.range.last + 1, replacement.text)
    }
    for (span in plan.styleSpans) {
        val spanStyle =
            when (span.style) {
                InlineStyle.Bold -> SpanStyle(fontWeight = FontWeight.Bold)
                InlineStyle.Italic -> SpanStyle(fontStyle = FontStyle.Italic)
                InlineStyle.Strikethrough -> SpanStyle(textDecoration = TextDecoration.LineThrough)
                InlineStyle.Code -> SpanStyle(fontFamily = FontFamily.Monospace)
                InlineStyle.Link -> continue
            }
        addStyle(spanStyle, span.range.first, span.range.last + 1)
    }
}

/**
 * Replaces the composer for a conversation whose channel has left the radio's channel set.
 *
 * The history is kept and still searchable, but there is no slot left to send on, so the affordance is removed rather
 * than disabled — a greyed-out composer reads as "not connected yet", which this is not.
 */
@Composable
internal fun RetiredChannelNotice(modifier: Modifier = Modifier) {
    ComposerNotice(
        icon = MeshtasticIcons.History,
        text = stringResource(Res.string.archived_channel_read_only),
        modifier = modifier.testTag(RETIRED_CHANNEL_NOTICE_TAG),
    )
}

/**
 * The composer, or the notice that replaces it outright where nothing can be sent. A retired channel wins over
 * transparent mode: it stays read-only once the mode is off.
 */
@Composable
internal fun ComposerOrNotice(
    isRetiredChannel: Boolean,
    sendBlockedByTransparentMode: Boolean,
    composer: @Composable () -> Unit,
) {
    SwapMotion(isRetiredChannel to sendBlockedByTransparentMode) { (retired, blocked) ->
        Column {
            when {
                retired -> RetiredChannelNotice()
                blocked -> TransparentModeSendNotice()
                else -> composer()
            }
        }
    }
}

/**
 * Replaces the composer while the connected node is in transparent mode: the node drops whatever the app sends, so the
 * affordance is removed and the reason takes its place.
 */
@Composable
internal fun TransparentModeSendNotice(modifier: Modifier = Modifier) {
    ComposerNotice(
        icon = MeshtasticIcons.Warning,
        text = stringResource(Res.string.transparent_mode_send_blocked),
        modifier = modifier.testTag(TRANSPARENT_MODE_SEND_NOTICE_TAG),
    )
}

@Composable
private fun ComposerNotice(icon: ImageVector, text: String, modifier: Modifier = Modifier) {
    Surface(modifier = modifier.fillMaxWidth(), color = MaterialTheme.colorScheme.surfaceContainerHigh) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/**
 * The text input field for composing messages.
 *
 * @param isEnabled Whether the input field should be enabled.
 * @param textFieldState The [TextFieldState] managing the input's text.
 * @param mentionCandidates Identity-stable node-id → mention entry. Only changes when a node's id or display name
 *   changes — telemetry-only updates leave this map structurally identical, preventing recomposition churn. A change is
 *   fed to the field's [OutputTransformation] through a state holder, never by replacing the transformation.
 * @param modifier The modifier for this composable.
 * @param maxByteSize The maximum allowed size of the message in bytes.
 * @param onSendMessage Callback invoked when the send button is pressed, or Ctrl+Enter is pressed on desktop.
 */
@Suppress("LongMethod", "CyclomaticComplexMethod") // Due to multiple parts of the OutlinedTextField
@Composable
internal fun MessageInput(
    isEnabled: Boolean,
    isHomoglyphEncodingEnabled: Boolean,
    textFieldState: TextFieldState,
    mentionCandidates: ImmutableMap<String, MentionCandidate>,
    onSendMessage: () -> Unit,
    modifier: Modifier = Modifier,
    maxByteSize: Int = MESSAGE_COMPOSER_MAX_BYTES,
    newestMessageId: Long? = null,
    onSchedule: (() -> Unit)? = null,
) {
    // MT_SW: sending empties the box at once, but the message reaches the list a moment later. Closing the room above
    // and in the box at once moved the bubbles down first and up after. So the room is held until the message is there
    // and then given back together with its entrance.
    var holding by remember { mutableStateOf(false) }
    var followSend by remember { mutableStateOf(false) }
    var sentOver by remember { mutableStateOf<Long?>(null) }
    var fieldHeight by remember { mutableIntStateOf(0) }
    var rowHeight by remember { mutableIntStateOf(0) }
    val send: () -> Unit = {
        sentOver = newestMessageId
        holding = true
        followSend = true
        onSendMessage()
    }
    LaunchedEffect(holding, newestMessageId) {
        if (!holding) return@LaunchedEffect
        // Nothing may arrive (the message waits or was refused): the room is not held for ever.
        if (newestMessageId == sentOver) delay(SEND_HOLD_MS)
        Logger.i { "Wiadomości: po wysłaniu zwalniam miejsce, w liście: ${newestMessageId != sentOver}" }
        holding = false
    }
    val typing = textFieldState.text.isNotBlank()
    LaunchedEffect(typing) {
        if (typing) {
            holding = false
            followSend = false
        }
    }

    val currentTextRaw = textFieldState.text.toString()

    val currentText =
        if (isHomoglyphEncodingEnabled) {
            HomoglyphCharacterStringTransformer.optimizeUtf8StringWithHomoglyphs(currentTextRaw)
        } else {
            currentTextRaw
        }

    val currentByteLength =
        remember(currentText) {
            // Recalculate only when text changes
            currentText.encodeToByteArray().size
        }

    // >1 as soon as the text no longer fits one mesh packet — MessageSplitter itself decides the real threshold
    // (MESSAGE_CHARACTER_LIMIT_BYTES), which is well below this field's own maxByteSize ceiling.
    val splitChunkCount = remember(currentText) { MessageSplitter.splitForMesh(currentText).size }

    val isOverLimit = currentByteLength > maxByteSize
    val canSend = !isOverLimit && currentText.isNotEmpty() && isEnabled

    // One transformation for the field's whole life: a new instance replaces the transformed state and restarts the
    // IME session, so the latest candidates are read through this holder instead.
    val candidates = rememberUpdatedState(mentionCandidates)
    val mentionOutput = remember { mentionOutputTransformation { candidates.value } }
    val mentionQuery by
        remember(textFieldState) {
            derivedStateOf { currentMentionQuery(textFieldState.text.toString(), textFieldState.selection) }
        }
    val suggestions =
        remember(mentionQuery, mentionCandidates) {
            val query = mentionQuery?.query ?: return@remember emptyList<MentionCandidate>()
            matchingMentionCandidates(mentionCandidates.values, query)
        }

    // While the mention popup is open, Enter / send completes the top suggestion instead of sending a raw @query.
    val mentionActive = mentionQuery != null && suggestions.isNotEmpty()
    fun insertMention(candidate: MentionCandidate) {
        val q = mentionQuery ?: return
        textFieldState.edit {
            val insert = "@${candidate.id} "
            replace(q.start, q.end, insert)
            selection = TextRange(q.start + insert.length)
        }
    }
    // Dictation: the recognized text is added at the cursor (or replaces the selection), then a space follows.
    val dictation = rememberDictation { spoken ->
        val current = textFieldState.text
        val start = textFieldState.selection.min
        val before = if (start > 0 && !current[start - 1].isWhitespace()) " " else ""
        textFieldState.edit {
            replace(selection.min, selection.max, before + spoken.trim() + " ")
        }
    }
    val onSendAction: () -> Unit = {
        if (mentionActive) {
            insertMention(suggestions.first())
        } else if (canSend) {
            send()
        }
    }

    var isFocused by remember { mutableStateOf(false) }
    val addIcon = rememberAddIcon()
    var pendingImageBytes by remember { mutableStateOf<ByteArray?>(null) }
    var pendingImageMimeType by remember { mutableStateOf("image/jpeg") }
    val launchImagePicker = rememberImagePickerLauncher { bytes, mimeType ->
        pendingImageBytes = bytes
        pendingImageMimeType = mimeType
    }

    val launchCamera = rememberCameraLauncher { bytes, mimeType ->
        saveAppPhoto(bytes)
        pendingImageBytes = bytes
        pendingImageMimeType = mimeType
    }

    DisposableEffect(Unit) { onDispose { Logger.i { "Zdjęcie: pole wiadomości zamknięte" } } }

    pendingImageBytes?.let { bytesToSend ->
        LaunchedEffect(bytesToSend) { Logger.i { "Zdjęcie: pytanie o wysłanie na ekranie" } }
        AlertDialog(
            onDismissRequest = { pendingImageBytes = null },
            title = { Text(stringResource(Res.string.image_send_title)) },
            text = {
                // Our own window with a long text: it scrolls, so nothing is cut off on a small screen.
                Text(
                    stringResource(Res.string.image_send_message),
                    modifier = Modifier.verticalScrollWithBar(rememberScrollState()),
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        pendingImageBytes = null
                        val mime = pendingImageMimeType
                        // The sending lives apart from this screen (it goes on when the conversation is left) and shows
                        // its progress in the bar above the field.
                        ChatImageUploader.start(bytesToSend, mime) { url ->
                            textFieldState.setTextAndPlaceCursorAtEnd(url)
                            send()
                        }
                    },
                ) {
                    Text(stringResource(Res.string.send))
                }
            },
            dismissButton = {
                TextButton(onClick = { pendingImageBytes = null }) { Text(stringResource(Res.string.cancel)) }
            },
        )
    }

    val sendButton: @Composable () -> Unit = {
        // Colour, not just enablement, carries "this will send" — a greyed-out icon reads as broken rather
        // than as waiting for input.
        val sendEnabled = isEnabled && (canSend || mentionActive)
        IconButton(onClick = onSendAction, enabled = sendEnabled) {
            Icon(
                imageVector = MeshtasticIcons.Send,
                contentDescription = stringResource(Res.string.send),
                tint =
                if (sendEnabled) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
            )
        }
    }
    // D-pad focus search looks beyond the focused field's edge, so a trailing icon inside the field is unreachable.
    val tvMode = LocalTvMode.current

    Column(modifier = modifier.fillMaxWidth()) {
        val imageUpload by ChatImageUploader.state.collectAsState()
        SwitchMotion(targetState = imageUpload, contentKey = { it::class }) { ImageUploadBar(it) }
        ExpandMotion(value = suggestions.takeIf { mentionActive }) { shown ->
            MentionSuggestions(suggestions = shown, onPick = ::insertMention)
        }
        // One row above the field: the translate chip on the left, the formatting buttons on the right edge.
        // The row takes no room while the field is empty. It opens and closes by its height, so the messages above
        // move with it in one movement, down as well as up.
        val showTools = isEnabled && isFocused && currentText.length >= FORMATTING_TOOLBAR_MIN_CHARS
        val showRow = isEnabled && (textFieldState.text.isNotBlank() || splitChunkCount > 1 || showTools || holding)
        val motion = rememberMotionScale(UiOptions.MESSAGE_MOTION_SCALE)
        val rowMillis = (COMPOSER_ROW_MILLIS * motion).roundToInt()
        // After sending, the row closes with the timing of the arriving message, so both are one movement.
        val closeMillis = if (followSend) (MESSAGE_ARRIVE_MS * motion).roundToInt() else rowMillis
        val closing = tween<IntSize>(closeMillis, if (followSend) FOLLOW_DELAY_MS else 0, easing = FastOutSlowInEasing)
        AnimatedVisibility(
            visible = showRow,
            enter = expandVertically(tween(rowMillis), expandFrom = Alignment.Top) + fadeIn(tween(rowMillis)),
            exit = shrinkVertically(closing, shrinkTowards = Alignment.Top) + fadeOut(tween(closeMillis)),
        ) {
            Row(
                // While held after sending, the row keeps the height it had: its icons fade away first, and without
                // this it dropped by the difference to the smallest height in one frame.
                modifier =
                Modifier.fillMaxWidth()
                    .heightIn(
                        min =
                        if (holding) {
                            maxOf(COMPOSER_ROW_MIN_HEIGHT, with(LocalDensity.current) { rowHeight.toDp() })
                        } else {
                            COMPOSER_ROW_MIN_HEIGHT
                        },
                    )
                    .onSizeChanged { if (!holding) rowHeight = it.height },
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OutgoingTranslateAction(
                    textFieldState = textFieldState,
                    isEnabled = isEnabled,
                    onSendMessage = send,
                )
                if (onSchedule != null) {
                    ScheduleChip(visible = textFieldState.text.isNotBlank(), onClick = onSchedule)
                }
                // MT_SW: the hint that the message will go out as several packets sits between the two.
                Box(modifier = Modifier.weight(1f)) {
                    FadeMotion(visible = isEnabled && splitChunkCount > 1, modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = stringResource(Res.string.message_split_pending, splitChunkCount),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier =
                            Modifier.fillMaxWidth()
                                .padding(horizontal = 8.dp)
                                .background(MaterialTheme.colorScheme.surfaceContainerHigh, CircleShape),
                        )
                    }
                }
                // Markdown formatting toolbar — shown once the field is focused and holds enough text to format.
                AnimatedVisibility(
                    visible = showTools,
                    enter = fadeIn() + expandHorizontally(expandFrom = Alignment.End) + slideInVertically { it / 2 },
                    // No movement of its own on the way out: it leaves together with the row.
                    exit = fadeOut(tween(rowMillis)),
                ) {
                    FormattingToolbar(
                        state = textFieldState,
                        modifier =
                        Modifier.padding(horizontal = 8.dp)
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh, CircleShape)
                            .padding(horizontal = 4.dp)
                            // Too wide for the row (a very large interface): it slides instead of squashing.
                            .horizontalScroll(rememberScrollState()),
                    )
                }
            }
        }
        // MT_SW: the look the person chose for the message box (plain, with depth, see-through or glass).
        val inputLook = rememberUiOptions().element(UiOptions.GROUP_INPUT)
        val inputFade =
            if (inputLook.look == ElementLook.TRANSPARENT || inputLook.look == ElementLook.GLASS) {
                (1f - inputLook.strength / INPUT_PERCENT).coerceIn(INPUT_MIN_ALPHA, 1f)
            } else {
                1f
            }
        val inputContainer =
            if (inputLook.look == ElementLook.FLAT) {
                Color.Transparent
            } else {
                MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = inputFade)
            }
        // MT_SW: while writing, a see-through box turns nearly matte, so the text reads better.
        val writingContainer =
            if (inputLook.look == ElementLook.FLAT) {
                Color.Transparent
            } else {
                inputContainer.copy(alpha = inputFade + (1f - inputFade) * WRITING_OPAQUE_SHARE)
            }
        // MT_SW: the counter lives inside the field (next to the buttons), not in a strip under it.
        val showCounter = isEnabled && currentByteLength >= maxByteSize - COUNTER_VISIBLE_WITHIN_BYTES
        OutlinedTextField(
            colors =
            OutlinedTextFieldDefaults.colors(
                focusedContainerColor = writingContainer,
                unfocusedContainerColor = inputContainer,
                disabledContainerColor = inputContainer,
            ),
            // A new line of a long message opens gradually, so the messages above do not hop.
            modifier =
            Modifier.smoothHeight(withArrival = followSend)
                .heightIn(min = if (holding) with(LocalDensity.current) { fieldHeight.toDp() } else 0.dp)
                .onSizeChanged { if (!holding) fieldHeight = it.height }
                .fillMaxWidth()
                .padding(start = 8.dp, end = 8.dp, top = 4.dp, bottom = INPUT_BOTTOM_GAP)
                .elementLook(UiOptions.GROUP_INPUT, InputFieldShape)
                .onFocusChanged { isFocused = it.isFocused }
                // Tunnel phase, not bubble: a multi-line field consumes Enter to insert its newline, so an
                // Enter-to-send shortcut has to claim the event before the field ever sees it.
                .onPreviewKeyEvent { keyEvent ->
                    // Enter-to-send is a physical-keyboard shortcut, reached past with Shift. An on-screen keyboard
                    // has no Shift, so its Enter is left alone to insert the newline it is labelled with.
                    val isEnterNoShift =
                        keyEvent.key == Key.Enter && !keyEvent.isShiftPressed && !keyEvent.isFromSoftKeyboard()
                    if (isEnterNoShift) {
                        // On the press: a browser's text field never passes the release on to Compose.
                        if (keyEvent.type == KeyEventType.KeyDown) onSendAction()
                        true // consume both KeyDown and KeyUp so Ctrl+Enter doesn't also add a newline
                    } else {
                        false
                    }
                },
            state = textFieldState,
            outputTransformation = mentionOutput,
            lineLimits = TextFieldLineLimits.MultiLine(1, MAX_LINES),
            enabled = isEnabled,
            shape = InputFieldShape,
            isError = isOverLimit,
            placeholder = {
                // One line: a wrapped hint made the field taller than the room held for it.
                Text(stringResource(Res.string.type_a_message), maxLines = 1, overflow = TextOverflow.Ellipsis)
            },
            // A multi-line field must keep its Enter key: Compose only sets IME_FLAG_NO_ENTER_ACTION for
            // ImeAction.Default, and without it an IME may swap Enter for the action, leaving no way to type a newline.
            keyboardOptions =
            KeyboardOptions(capitalization = KeyboardCapitalization.Sentences, imeAction = ImeAction.Default),
            // Direct byte limiting via inputTransformation in TextFieldState is complex.
            // The current approach (show error, disable send) is generally preferred for UX.
            // If strict real-time byte trimming is required, it needs careful handling of
            // cursor position and multi-byte characters, likely outside simple inputTransformation.
            leadingIcon = {
                Row {
                    IconButton(onClick = launchImagePicker, enabled = isEnabled) {
                        Icon(imageVector = addIcon, contentDescription = stringResource(Res.string.msg_send_photo))
                    }
                    launchCamera?.let { camera ->
                        IconButton(onClick = camera, enabled = isEnabled) {
                            Icon(
                                imageVector = MeshtasticIcons.PhotoCamera,
                                contentDescription = stringResource(Res.string.msg_take_photo),
                            )
                        }
                    }
                }
            },
            trailingIcon = {
                // Colour, not just enablement, carries "this will send" — a greyed-out icon reads as broken rather
                // than as waiting for input.
                val sendEnabled = isEnabled && (canSend || mentionActive)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    SideMotion(visible = showCounter) {
                        Text(
                            text = "$currentByteLength/$maxByteSize",
                            style = MaterialTheme.typography.bodySmall,
                            color =
                            if (isOverLimit) {
                                MaterialTheme.colorScheme.error
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                        )
                    }
                    if (dictation.available) DictationButton(dictation = dictation, enabled = isEnabled)
                    IconButton(
                        onClick = onSendAction,
                        enabled = sendEnabled,
                        modifier = Modifier.holdBuzz(sendEnabled),
                    ) {
                        Icon(
                            imageVector = MeshtasticIcons.Send,
                            contentDescription = stringResource(Res.string.send),
                            tint =
                            if (sendEnabled) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                        )
                    }
                }
            },
        )
        // On a TV the remote cannot reach a button inside the field, so Send is repeated under it.
        if (tvMode) Box(modifier = Modifier.align(Alignment.End).padding(end = 8.dp)) { sendButton() }
    }
}

/**
 * A small round button with a microphone: tap to start speaking, tap again to put the spoken text into the field. The
 * circle is filled while recording and shows a small progress ring while the speech is turned into text.
 */
@Composable
private fun DictationButton(dictation: Dictation, enabled: Boolean) {
    val listening = dictation.phase == DictationPhase.LISTENING
    val working = dictation.phase == DictationPhase.WORKING
    val label =
        stringResource(
            when (dictation.phase) {
                DictationPhase.IDLE -> Res.string.assistant_dictate
                DictationPhase.LISTENING -> Res.string.assistant_dictate_stop
                DictationPhase.WORKING -> Res.string.assistant_dictate_working
            },
        )
    Box(
        modifier =
        Modifier.padding(end = 4.dp)
            .size(32.dp)
            .clip(CircleShape)
            .background(
                if (listening) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)
                },
            )
            .clickable(enabled = enabled && !working, onClick = dictation.toggle),
        contentAlignment = Alignment.Center,
    ) {
        if (working) {
            ProgressSpinner(size = 18.dp)
        } else {
            Icon(
                imageVector = MeshtasticIcons.Mic,
                contentDescription = label,
                modifier = Modifier.size(18.dp),
                tint = if (listening) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.primary,
            )
        }
    }
}

@Composable
private fun MentionSuggestions(suggestions: List<MentionCandidate>, onPick: (MentionCandidate) -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
        tonalElevation = 3.dp,
        shape = MaterialTheme.shapes.medium,
    ) {
        Column {
            suggestions.forEach { candidate ->
                Row(
                    modifier =
                    Modifier.fillMaxWidth()
                        .clickable(role = Role.Button) { onPick(candidate) }
                        .minimumInteractiveComponentSize()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = candidate.shortName,
                        style = MaterialTheme.typography.labelLargeEmphasized,
                    )
                    Text(
                        text = candidate.longName,
                        style = MaterialTheme.typography.bodyMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

/**
 * The composer a live channel gets, above the notice that replaces it once that channel leaves the radio. Shown
 * together because the point is the swap: the affordance is removed, not greyed out.
 */
@PreviewLightDark
@Composable
fun RetiredChannelNoticePreview() {
    AppTheme {
        Surface {
            Column(modifier = Modifier.padding(8.dp)) {
                MessageInput(
                    isEnabled = true,
                    isHomoglyphEncodingEnabled = false,
                    mentionCandidates = persistentMapOf(),
                    textFieldState = rememberTextFieldState("Still on the air"),
                    onSendMessage = {},
                )
                Spacer(Modifier.size(16.dp))
                RetiredChannelNotice()
            }
        }
    }
}

@PreviewLightDark
@Composable
fun MessageInputPreview() {
    val mentionCandidates = persistentMapOf<String, MentionCandidate>()
    AppTheme {
        Surface {
            Column(modifier = Modifier.padding(8.dp)) {
                MessageInput(
                    isEnabled = true,
                    isHomoglyphEncodingEnabled = false,
                    mentionCandidates = mentionCandidates,
                    textFieldState = rememberTextFieldState("Hello"),
                    onSendMessage = {},
                )
                Spacer(Modifier.size(16.dp))
                MessageInput(
                    isEnabled = false,
                    isHomoglyphEncodingEnabled = false,
                    mentionCandidates = mentionCandidates,
                    textFieldState = rememberTextFieldState("Disabled"),
                    onSendMessage = {},
                )
                Spacer(Modifier.size(16.dp))
                MessageInput(
                    isEnabled = true,
                    isHomoglyphEncodingEnabled = false,
                    mentionCandidates = mentionCandidates,
                    textFieldState =
                    rememberTextFieldState(
                        "A very long message that might exceed the byte limit " +
                            "and cause an error state display for the user to see clearly.",
                    ),
                    onSendMessage = {},
                    maxByteSize = 50, // Test with a smaller limit
                )
                Spacer(Modifier.size(16.dp))
                // Test Japanese characters (multi-byte)
                MessageInput(
                    isEnabled = true,
                    isHomoglyphEncodingEnabled = false,
                    mentionCandidates = mentionCandidates,
                    textFieldState = rememberTextFieldState("こんにちは世界"), // Hello World in Japanese
                    onSendMessage = {},
                    maxByteSize = 10,
                    // Each char is 3 bytes, so "こん" (6 bytes) is ok, "こんに" (9 bytes) is ok, "こんにち"
                    // (12 bytes) is over
                )
            }
        }
    }
}

/** The bar above the message field while a picture is made smaller, sent, or failed to send. */
@Composable
private fun ImageUploadBar(state: ImageUploadState) {
    when (state) {
        ImageUploadState.Idle -> Unit

        is ImageUploadState.Uploading ->
            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp)) {
                SidedRow(
                    control = {
                        TextButton(onClick = ChatImageUploader::cancel) {
                            Text(stringResource(Res.string.image_upload_cancel))
                        }
                    },
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        stringResource(Res.string.image_upload_sending) +
                            " ${state.percent}%" +
                            if (state.attempt > 1) " (${state.attempt}/3)" else "",
                        modifier = Modifier.weight(1f),
                    )
                }
                ProgressLine(progress = state.percent / 100f, modifier = Modifier.fillMaxWidth())
            }

        is ImageUploadState.Failed ->
            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp)) {
                Text(
                    stringResource(Res.string.image_upload_failed, state.reason),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                )
                ButtonRow {
                    TextButton(onClick = ChatImageUploader::retry) {
                        Text(stringResource(Res.string.image_upload_retry))
                    }
                    TextButton(onClick = ChatImageUploader::dismiss) {
                        Text(stringResource(Res.string.image_upload_close))
                    }
                }
            }
    }
}

private const val BAR_TITLE = 0
private const val BAR_SEARCH = 1
private const val BAR_SELECTION = 2
private const val INPUT_PERCENT = 100f
private const val INPUT_MIN_ALPHA = 0.12f

/** How much of its see-through part the message box loses while it is written in. */
private const val WRITING_OPAQUE_SHARE = 0.9f

/** The part of the screen's entrance after which the messages start to show (the screen is mostly in by then). */
private const val MESSAGES_SHOWN_AT = 0.4f
private const val LIST_SHOW_FALLBACK_MS = 1200L

/** How long the row of tools above the field takes to open or close, at the normal message animation speed. */
private const val COMPOSER_ROW_MILLIS = 220

/** The longest the room is held after sending, when the message does not show up in the list. */
private const val SEND_HOLD_MS = 700L

/** About the two frames an arriving message waits before it moves. */
private const val FOLLOW_DELAY_MS = 32
private const val SCROLL_FAB_DELAY_MS = 450L

/** From this many new messages on, the button at the bottom says that they are there. */
private const val NEW_MESSAGES_NOTICE_FROM = 10
