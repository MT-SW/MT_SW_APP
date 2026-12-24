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
@file:Suppress("ReturnCount", "VarsWithoutStateBacking")

package org.meshtastic.feature.messaging

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.navigationevent.NavigationEventInfo
import androidx.navigationevent.compose.NavigationBackHandler
import androidx.navigationevent.compose.rememberNavigationEventState
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.itemContentType
import androidx.paging.compose.itemKey
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.launch
import org.meshtastic.core.common.util.isSameLocalDay
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.model.ContactKey
import org.meshtastic.core.model.Message
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.NodeAddress
import org.meshtastic.core.model.Reaction
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.model.hasDisplayName
import org.meshtastic.core.repository.WaitingMessage
import org.meshtastic.core.repository.isSenderMuted
import org.meshtastic.core.ui.component.MESSAGE_ARRIVE_MS
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.ScrollbarLazyColumn
import org.meshtastic.core.ui.component.arriveIn
import org.meshtastic.core.ui.component.motionItem
import org.meshtastic.core.ui.component.rememberMotionScale
import org.meshtastic.core.ui.component.smoothHeight
import org.meshtastic.feature.messaging.component.DateSeparator
import org.meshtastic.feature.messaging.component.MessageItem
import org.meshtastic.feature.messaging.component.MessageStatusDialog
import org.meshtastic.feature.messaging.component.ReactionDialog
import org.meshtastic.feature.messaging.component.UnreadMessagesDivider
import kotlin.math.abs
import kotlin.math.roundToInt
import kotlin.time.TimeSource

private const val WAITING_LOAD_MS = 1_500L

private const val HEX_RADIX = 16

/**
 * Messages merge into one visual group only when they are from the same sender AND close in time. The group header
 * carries the run's only timestamp, so a run must never span messages minutes apart from what the header shows.
 */
internal const val GROUPING_WINDOW_MILLIS = 10 * 60 * 1000L

// Gap measured on displayTime (mesh time), not receivedTime: a backlog sync after being offline delivers hours of
// conversation with near-identical receipt times, which would otherwise collapse into one block under a single header.
internal fun isSameGroup(older: Message, newer: Message): Boolean = older.fromLocal == newer.fromLocal &&
    (newer.fromLocal || older.node.num == newer.node.num) &&
    abs(newer.displayTime - older.displayTime) <= GROUPING_WINDOW_MILLIS

internal data class MessageListHandlers(
    val onRemoveWaiting: (Long) -> Unit = {},
    val onUnreadChanged: (Long, Long) -> Unit,
    val onSendReaction: (String, Int) -> Unit,
    val onClickChip: (Node) -> Unit,
    val onDeleteMessages: (List<Long>) -> Unit,
    /** Replaces a failed message with a fresh send of its text; the action decides whether sending is allowed. */
    val onResendMessage: (Message) -> Unit,
    val onReply: (Message?) -> Unit,
    val onTranslate: (Message) -> Unit = {},
    val onToggleTranslation: (Message) -> Unit = {},
    /** Mutes the message's sender on this conversation until the given time; 0 removes the mute. */
    val onMuteSender: (Message, Long) -> Unit = { _, _ -> },
)

internal data class MessageListPagedState(
    val nodes: List<Node>,
    val ourNode: Node?,
    val messages: LazyPagingItems<Message>,
    val selectedIds: MutableState<Set<Long>>,
    val contactKey: String,
    val firstUnreadMessageUuid: Long? = null,
    /** New messages held back to be let in one by one; null shows everything. */
    val reveal: MessageRevealState? = null,
    val hasUnreadMessages: Boolean = false,
    val filteredCount: Int = 0,
    val showFiltered: Boolean = false,
    val filteringDisabled: Boolean = false,
    val searchQuery: String = "",
    val translationAvailable: Boolean = false,
    val showFullMessageTimestamps: Boolean = false,
    /** False for an archived conversation: existing reactions still render, but none can be added. */
    val canReact: Boolean = true,
    /** False for an archived conversation: its channel is gone, so nothing can be sent or resent into it. */
    val canSend: Boolean = true,
    /** Active per-sender mutes (see SenderMutePrefs); keyed by conversation and sender. */
    val senderMutes: Map<String, Long> = emptyMap(),
    /** Messages of this conversation that wait to be sent; they stand below the newest one. */
    val waiting: List<WaitingMessage> = emptyList(),
)

private fun MutableState<Set<Long>>.toggle(uuid: Long) {
    value =
        if (value.contains(uuid)) {
            value - uuid
        } else {
            value + uuid
        }
}

@Suppress("LongMethod")
@Composable
internal fun MessageListPaged(
    state: MessageListPagedState,
    handlers: MessageListHandlers,
    modifier: Modifier = Modifier,
    listState: LazyListState = rememberLazyListState(),
    quickEmojis: List<String> = emptyList(),
    itemAnimations: Boolean = true,
) {
    val haptics = LocalHapticFeedback.current
    val inSelectionMode by remember { derivedStateOf { state.selectedIds.value.isNotEmpty() } }

    // Optimization: Pre-calculate map for O(1) lookup in list items to avoid O(N) linear search during scrolling.
    val nodeMap = remember(state.nodes) { state.nodes.associateBy { it.num } }
    val isDirectMessageConversation =
        remember(state.contactKey) { ContactKey(state.contactKey).addressString != NodeAddress.ID_BROADCAST }

    var showStatusDialog by remember { mutableStateOf<Message?>(null) }
    showStatusDialog?.let { clicked ->
        // Read the live row so an ack landing while the dialog is open updates its status and relay.
        val message = state.messages.itemSnapshotList.items.firstOrNull { it.uuid == clicked.uuid } ?: clicked
        // One list for the window: the node that relayed it and the relays heard, each node once.
        val relayNodes =
            remember(nodeMap, message.relayNodes, message.relayNode) {
                (
                    listOfNotNull(relayNodeOf(message.relayNode, state.nodes, state.ourNode?.num)) +
                        resolveRelayNodes(message, nodeMap, state.ourNode)
                    )
                    .distinctBy { it.num }
            }
        MessageStatusDialog(
            message = message,
            isDirectMessage = isDirectMessageConversation,
            resendOption = message.isStatusRetryable(isDirectMessageConversation) && state.canSend,
            relayNodes = relayNodes,
            onResend = {
                handlers.onResendMessage(message)
                showStatusDialog = null
            },
            onDismiss = { showStatusDialog = null },
        )
    }

    val reactorNames =
        remember(state.nodes) { state.nodes.filter { it.hasDisplayName }.associate { it.user.id to it.displayName } }

    var showReactionDialog by remember { mutableStateOf<List<Reaction>?>(null) }
    showReactionDialog?.let { reactions ->
        ReactionDialog(
            reactions = reactions,
            myId = state.ourNode?.user?.id,
            reactorNames = reactorNames,
            resolveRelay = { relay -> relayNodeLabel(relay, state.nodes, state.ourNode?.num) },
            resolveRelayNode = { relay -> relayNodeOf(relay, state.nodes, state.ourNode?.num) },
            canReact = state.canReact,
            onDismiss = { showReactionDialog = null },
            onResend = { reaction ->
                handlers.onSendReaction(reaction.emoji, reaction.replyId)
                showReactionDialog = null
            },
        )
    }

    val coroutineScope = rememberCoroutineScope()

    // Disable auto-scroll when any dialog is open to prevent list jumping
    val hasDialogOpen = showStatusDialog != null || showReactionDialog != null

    // Track unread count based on scroll position
    UpdateUnreadCountPaged(
        listState = listState,
        messages = state.messages,
        onUnreadChange = handlers.onUnreadChanged,
        reveal = state.reveal,
    )

    // Auto-scroll to bottom when new messages arrive
    // With the gradual showing the queue moves the list itself.
    if (state.reveal == null) {
        AutoScrollToBottomPaged(
            listState = listState,
            messages = state.messages,
            hasUnreadMessages = state.hasUnreadMessages,
            hasDialogOpen = hasDialogOpen,
        )
    }

    MessageListPagedContent(
        listState = listState,
        state = state,
        nodeMap = nodeMap,
        handlers = handlers,
        inSelectionMode = inSelectionMode,
        coroutineScope = coroutineScope,
        haptics = haptics,
        isDirectMessageConversation = isDirectMessageConversation,
        onShowStatusDialog = { showStatusDialog = it },
        onShowReactions = { showReactionDialog = it },
        modifier = modifier,
        quickEmojis = quickEmojis,
        itemAnimations = itemAnimations,
    )
}

@Suppress("LongMethod", "CyclomaticComplexMethod")
@Composable
private fun MessageListPagedContent(
    listState: LazyListState,
    state: MessageListPagedState,
    nodeMap: Map<Int, Node>,
    handlers: MessageListHandlers,
    inSelectionMode: Boolean,
    coroutineScope: CoroutineScope,
    haptics: HapticFeedback,
    isDirectMessageConversation: Boolean,
    onShowStatusDialog: (Message) -> Unit,
    onShowReactions: (List<Reaction>) -> Unit,
    modifier: Modifier = Modifier,
    quickEmojis: List<String>,
    itemAnimations: Boolean,
) {
    // Disable animations during scroll to prevent jank/stutter
    val listOpenedAt = remember { nowMillis }
    // Messages already let in (they must not grow again when scrolled back to), and how many are growing now.
    val arrived = remember { mutableSetOf<Long>() }
    var arriving by remember { mutableIntStateOf(0) }
    val enableAnimations by remember { derivedStateOf { !listState.isScrollInProgress } }
    val firstUnread = state.firstUnreadMessageUuid.takeIf { state.hasUnreadMessages }
    val divider = rememberNewMessagesDivider(firstUnread, arriving == 0)

    // Recomputes only when the loaded item count changes (a message arrives/loads) — same invalidation signal
    // as a message arriving.
    val splitReassembly =
        remember(state.messages.itemCount) { buildSplitReassembly(state.messages.itemSnapshotList.filterNotNull()) }

    // One bar at a time, owned above the rows: a row cannot see a tap that lands on another row or on the space
    // between them, and two rows owning their own state could both be open at once.
    var openReactionBarFor by remember { mutableStateOf<Long?>(null) }

    // Back closes it too: it is transient UI, and leaving it open would make Back look unresponsive.
    val reactionBarBackState = rememberNavigationEventState(NavigationEventInfo.None)
    NavigationBackHandler(
        state = reactionBarBackState,
        isBackEnabled = openReactionBarFor != null,
        onBackCompleted = { openReactionBarFor = null },
    )

    // A message just planned is shown at once. The ones planned earlier are read a moment after the conversation opens;
    // they must not pull the list away from the first unread message.
    val openedAt = remember(state.contactKey) { TimeSource.Monotonic.markNow() }
    var waitingCount by remember { mutableIntStateOf(state.waiting.size) }
    LaunchedEffect(state.waiting.size) {
        if (state.waiting.size > waitingCount && openedAt.elapsedNow().inWholeMilliseconds > WAITING_LOAD_MS) {
            listState.animateScrollToItem(0)
        }
        waitingCount = state.waiting.size
    }
    // The waiting ones hang under the newest message that is drawn, so the positions in the list stay as they are.
    val waitingUnder =
        if (state.waiting.isEmpty()) {
            -1
        } else {
            (0 until state.messages.itemCount).firstOrNull { index ->
                val shown = state.messages.peek(index)
                shown != null && state.reveal?.holds(shown) != true && shown.uuid !in splitReassembly.suppressed
            } ?: -1
        }
    val waitingBubbles: @Composable () -> Unit = {
        val own = state.ourNode?.colors?.second
        WaitingBubbles(
            waiting = state.waiting,
            nodeColor = own?.let { Color(it) } ?: MaterialTheme.colorScheme.primary,
            onRemove = handlers.onRemoveWaiting,
        )
    }

    Box(
        modifier =
        modifier.fillMaxSize().pointerInput(Unit) {
            // Only taps no row consumed reach here, so this closes on the background without stealing a tap meant
            // for a bubble or an emoji.
            detectTapGestures { openReactionBarFor = null }
        },
    ) {
        ScrollbarLazyColumn(
            modifier = Modifier.fillMaxSize(),
            state = listState,
            reverseLayout = true,
            contentPadding = PaddingValues(bottom = 24.dp),
        ) {
            // No message to hang under: the waiting ones are a row of their own.
            if (state.waiting.isNotEmpty() && waitingUnder < 0) {
                item(key = "waiting", contentType = "waiting") { waitingBubbles() }
            }
            items(
                count = state.messages.itemCount,
                key = state.messages.itemKey { it.uuid },
                contentType = state.messages.itemContentType { "message" },
            ) { index ->
                val rawMessage = state.messages[index]
                if (rawMessage != null && state.reveal?.holds(rawMessage) == true) return@items
                if (rawMessage != null && splitReassembly.suppressed.contains(rawMessage.uuid)) {
                    // A non-hosting chunk of a split message: its content already shows in the merged bubble
                    // rendered at the group's host chunk, so this row contributes nothing.
                    return@items
                }
                val splitInfo = rawMessage?.let { splitReassembly.groups[it.uuid] }
                val merged =
                    if (splitInfo != null) {
                        rawMessage.copy(
                            text = splitInfo.displayText(),
                            replyId = splitInfo.replyId,
                            originalMessage = splitInfo.originalMessage,
                            packetId = splitInfo.packetId,
                        )
                    } else {
                        rawMessage
                    }
                val message = merged?.let { shown ->
                    shown.originalMessage?.let { shown.copy(originalMessage = splitReassembly.quoted(it)) } ?: shown
                }

                // The neighbours are the rows that really show a bubble: the other chunks of a split message draw
                // nothing, and taking one of them as the neighbour made the merged bubble look like a continuation of
                // the previous sender's block (no name, joined corners, wrong colour).
                @Composable
                fun visibleNeighbour(from: Int, step: Int): Message? {
                    var i = from
                    while (i in 0 until state.messages.itemCount) {
                        val candidate = state.messages.peek(i) ?: return null
                        val shownNow = state.reveal?.holds(candidate) != true
                        if (shownNow && !splitReassembly.suppressed.contains(candidate.uuid)) {
                            val info = splitReassembly.groups[candidate.uuid]
                            return if (info != null) {
                                candidate.copy(text = info.displayText(), packetId = info.packetId)
                            } else {
                                candidate
                            }
                        }
                        i += step
                    }
                    return null
                }
                val visuallyPrevMessage = visibleNeighbour(index + 1, 1)
                val visuallyNextMessage = visibleNeighbour(index - 1, -1)

                val hasSamePrev =
                    message != null && visuallyPrevMessage != null && isSameGroup(visuallyPrevMessage, message)

                val hasSameNext =
                    message != null && visuallyNextMessage != null && isSameGroup(message, visuallyNextMessage)

                if (message != null) {
                    val isFirstUnread = message.uuid == (divider.messageId ?: firstUnread)
                    // A message that arrived after this list was opened rises in; the older ones stay as they are.
                    val isNewMessage =
                        message.receivedTime > (state.reveal?.startedAt ?: listOpenedAt) && message.uuid !in arrived
                    // While one grows, the others must follow it exactly, not with a movement of their own.
                    val moves = enableAnimations && itemAnimations && arriving == 0 && !divider.leaving && !isNewMessage
                    val baseModifier = if (moves) motionItem() else Modifier
                    // The message above changes its height when the next one of the same person lands (its time and
                    // marks move down); that happens gradually too, not in one frame. Only the bubble is eased this
                    // way: what stands above it in the same row moves on its own clock.
                    val bubbleModifier =
                        if (enableAnimations && itemAnimations && !isNewMessage) {
                            // Held by the top edge: a line that leaves the bubble above must not drop its text.
                            Modifier.smoothHeight(anchorBottom = false, withArrival = true)
                        } else {
                            Modifier
                        }
                    val itemModifier =
                        Modifier.arriveIn(isNewMessage, message.fromLocal, message.uuid) { running ->
                            arriving += if (running) 1 else -1
                            if (!running) arrived += message.uuid
                        }
                    // The separator belongs above the first message of each local day. At the top of the loaded
                    // range there is no older message to compare against, so only label it once paging has
                    // confirmed there is nothing older — otherwise the label would move as pages arrive.
                    val startsNewDay =
                        if (visuallyPrevMessage != null) {
                            !isSameLocalDay(visuallyPrevMessage.displayTime, message.displayTime)
                        } else {
                            state.messages.loadState.append.endOfPaginationReached
                        }

                    // Which message is the first unread one can be known a moment after its row is on the screen. The
                    // line then has to open its room gradually; put there at full height it made the older messages hop.
                    val drawnWithoutLine = remember { BooleanArray(1) }
                    SideEffect { if (!isFirstUnread) drawnWithoutLine[0] = true }

                    Column(modifier = baseModifier) {
                        Column(modifier = itemModifier) {
                            if (startsNewDay) DateSeparator(timestampMillis = message.displayTime)
                            if (isFirstUnread) {
                                // Already there with a message that comes in, so they move as one; it leaves slowly,
                                // and the messages close up only after it has faded.
                                val line = remember { MutableTransitionState(!drawnWithoutLine[0]) }
                                line.targetState = divider.visible
                                AnimatedVisibility(
                                    visibleState = line,
                                    enter =
                                    fadeIn(tween(divider.enterMillis, easing = FastOutSlowInEasing)) +
                                        expandVertically(tween(divider.enterMillis, easing = FastOutSlowInEasing)),
                                    exit =
                                    fadeOut(tween(divider.stepMillis)) +
                                        shrinkVertically(
                                            tween(divider.stepMillis, delayMillis = divider.stepMillis),
                                        ),
                                ) {
                                    UnreadMessagesDivider()
                                }
                            }
                            RenderPagedChatMessageRow(
                                splitReassembly = splitReassembly,
                                message = message,
                                state = state,
                                nodeMap = nodeMap,
                                handlers = handlers,
                                inSelectionMode = inSelectionMode,
                                coroutineScope = coroutineScope,
                                haptics = haptics,
                                isDirectMessageConversation = isDirectMessageConversation,
                                listState = listState,
                                onShowStatusDialog = onShowStatusDialog,
                                onShowReactions = onShowReactions,
                                modifier = bubbleModifier,
                                showUserName = !hasSamePrev,
                                hasSamePrev = hasSamePrev,
                                hasSameNext = hasSameNext,
                                quickEmojis = quickEmojis,
                                openReactionBarFor = openReactionBarFor,
                                onOpenReactionBarChange = { openReactionBarFor = it },
                            )
                        }
                        if (index == waitingUnder) waitingBubbles()
                    }
                }
            }

            // Loading indicator at the end (top when reversed) when loading more items
            state.messages.apply {
                when {
                    loadState.append is LoadState.Loading -> {
                        item(key = "append_loading", contentType = "loading") {
                            Box(
                                modifier = Modifier.fillMaxWidth().padding(16.dp),
                                contentAlignment = Alignment.Center,
                            ) {
                                ProgressSpinner()
                            }
                        }
                    }
                }
            }
        }
    }
}

@Suppress("LongParameterList", "LongMethod")
@Composable
private fun RenderPagedChatMessageRow(
    message: Message,
    state: MessageListPagedState,
    nodeMap: Map<Int, Node>,
    handlers: MessageListHandlers,
    inSelectionMode: Boolean,
    coroutineScope: CoroutineScope,
    haptics: HapticFeedback,
    isDirectMessageConversation: Boolean,
    listState: LazyListState,
    onShowStatusDialog: (Message) -> Unit,
    onShowReactions: (List<Reaction>) -> Unit,
    modifier: Modifier = Modifier,
    showUserName: Boolean,
    hasSamePrev: Boolean,
    hasSameNext: Boolean,
    openReactionBarFor: Long?,
    onOpenReactionBarChange: (Long?) -> Unit,
    quickEmojis: List<String>,
    splitReassembly: SplitReassembly,
) {
    val ourNode = state.ourNode ?: return
    val selected by
        remember(message.uuid, state.selectedIds.value) {
            derivedStateOf { state.selectedIds.value.contains(message.uuid) }
        }
    val node = nodeMap[message.node.num] ?: message.node

    // Resolve an @mention token ("!<hex>" = numeric node id) back to its node for live name + tap-to-open.
    val resolveMention: (String) -> Node? =
        remember(nodeMap) { { id -> id.removePrefix("!").toLongOrNull(HEX_RADIX)?.toInt()?.let { nodeMap[it] } } }
    val resolveRelay: (Int?) -> String? =
        remember(state.nodes, ourNode.num) { { relay -> relayNodeLabel(relay, state.nodes, ourNode.num) } }

    val relayNode: Node? = remember(nodeMap, message.relayNode) { resolveRelayNode(message, nodeMap, ourNode) }

    MessageItem(
        modifier = modifier,
        node = node,
        ourNode = ourNode,
        message = message,
        selected = selected,
        inSelectionMode = inSelectionMode,
        quickReactionsOpen = openReactionBarFor == message.uuid,
        onQuickReactionsOpenChange = { open -> onOpenReactionBarChange(if (open) message.uuid else null) },
        // A tap that closes another row's bar is spent doing just that, the same way the owning row swallows it.
        onClick = {
            when {
                openReactionBarFor != null -> onOpenReactionBarChange(null)
                inSelectionMode -> state.selectedIds.toggle(message.uuid)
            }
        },
        onLongClick = {
            if (inSelectionMode) {
                state.selectedIds.toggle(message.uuid)
            }
            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
        },
        onSelect = { state.selectedIds.toggle(message.uuid) },
        onDelete = { handlers.onDeleteMessages(listOf(message.uuid)) },
        onClickChip = handlers.onClickChip,
        resolveMention = resolveMention,
        relayNode = relayNode,
        onStatusClick = { onShowStatusDialog(message) },
        onReply = { handlers.onReply(message) },
        emojis = message.emojis,
        showUserName = showUserName,
        showFullMessageTimestamp = state.showFullMessageTimestamps,
        sendReaction = { emoji ->
            val hasReacted =
                message.emojis.any { reaction ->
                    (
                        reaction.user.id == ourNode.user.id ||
                            reaction.user.id == org.meshtastic.core.model.NodeAddress.ID_LOCAL
                        ) && reaction.emoji == emoji
                }
            if (!hasReacted) {
                handlers.onSendReaction(emoji, message.packetId)
            }
        },
        onShowReactions = { onShowReactions(message.emojis) },
        onNavigateToOriginalMessage = {
            coroutineScope.launch {
                // Note: With pagination, we can't guarantee the original message is loaded
                // Optimized: Use snapshot to find index to avoid side-effects during search
                // A split message is shown on the row of its newest part, whichever part was answered.
                val wanted = message.replyId?.let { splitReassembly.quotes[it]?.hostPacketId ?: it }
                val targetIndex =
                    state.messages.itemSnapshotList.indexOfFirst { it?.packetId == wanted }.takeIf { it != -1 }

                if (targetIndex != null) {
                    listState.animateScrollToItem(index = targetIndex)
                }
            }
        },
        hasSamePrev = hasSamePrev,
        hasSameNext = hasSameNext,
        quickEmojis = quickEmojis,
        canReact = state.canReact,
        canReply = state.canSend,
        searchQuery = state.searchQuery,
        translationAvailable = state.translationAvailable,
        isDirectMessage = isDirectMessageConversation,
        resolveRelay = resolveRelay,
        onTranslate = { handlers.onTranslate(message) },
        onToggleTranslation = { handlers.onToggleTranslation(message) },
        // Muting a device on a channel only makes sense for other people's channel messages.
        onMuteSender =
        if (!message.fromLocal && !isDirectMessageConversation) {
            { until -> handlers.onMuteSender(message, until) }
        } else {
            null
        },
        senderMuted = state.senderMutes.isSenderMuted(state.contactKey, node.num, nowMillis),
    )
}

@Suppress("CyclomaticComplexMethod")
@Composable
private fun AutoScrollToBottomPaged(
    listState: LazyListState,
    messages: LazyPagingItems<Message>,
    hasUnreadMessages: Boolean,
    hasDialogOpen: Boolean = false,
    itemThreshold: Int = 3,
) = with(listState) {
    // Cache whether we were at the bottom - only update when not actively scrolling
    // This prevents stuttering while still tracking position for auto-scroll
    var cachedAtBottom by remember { mutableStateOf(true) }

    val isCurrentlyAtBottom by
        remember(hasUnreadMessages, hasDialogOpen) {
            derivedStateOf {
                if (hasDialogOpen) {
                    false
                } else {
                    val isAtBottom =
                        firstVisibleItemIndex == 0 &&
                            firstVisibleItemScrollOffset <= UnreadUiDefaults.AUTO_SCROLL_BOTTOM_OFFSET_TOLERANCE
                    val isNearBottom = firstVisibleItemIndex <= itemThreshold
                    isAtBottom || (!hasUnreadMessages && isNearBottom)
                }
            }
        }

    // Update cached position only when scroll is idle to prevent stuttering
    LaunchedEffect(isScrollInProgress) {
        if (!isScrollInProgress) {
            cachedAtBottom = isCurrentlyAtBottom
        }
    }

    // Consolidated scroll logic to prevent race conditions
    // Fixes issue where multiple scroll operations could trigger simultaneously
    // by unifying all scroll triggers into a single LaunchedEffect
    LaunchedEffect(messages.itemCount) {
        // Use cached position (captured when scroll was idle) to decide if we should auto-scroll
        // This prevents race conditions where new message renders before we check position
        if (cachedAtBottom && messages.itemCount > 0) {
            // Straight to the end: the new message starts with no height and slides the others up as it grows.
            scrollToItem(0)
            // Update cache immediately after scrolling
            cachedAtBottom = true
        }
    }
}

/**
 * Brings the message at [index] to the top of this reversed list, so reading starts there and continues down. Stops at
 * the newest message when everything from [index] on fits. Showing a message marks every older one read, so [index]
 * must not end up above the screen.
 */
internal suspend fun LazyListState.scrollToFirstUnread(index: Int) {
    scrollToItem(index)
    val item = layoutInfo.visibleItemsInfo.firstOrNull { it.index == index } ?: return
    animateScrollToItem(index, scrollOffset = item.size - layoutInfo.viewportEndOffset)
}

private fun findFirstVisibleUnreadMessage(
    messages: LazyPagingItems<Message>,
    visibleIndex: Int,
    reveal: MessageRevealState?,
): Message? {
    val snapshot = messages.itemSnapshotList
    if (visibleIndex >= snapshot.size) return null
    val firstVisibleUnreadIndex =
        (visibleIndex until snapshot.size).firstOrNull { i ->
            val msg = snapshot[i]
            msg != null && !msg.read && !msg.fromLocal && reveal?.holds(msg) != true
        }
    return firstVisibleUnreadIndex?.let { snapshot[it] }
}

private fun findLastUnreadMessageIndex(messages: LazyPagingItems<Message>, reveal: MessageRevealState?): Int? {
    val snapshot = messages.itemSnapshotList
    return (0 until snapshot.size).lastOrNull { i ->
        val msg = snapshot[i]
        msg != null && !msg.read && !msg.fromLocal && reveal?.holds(msg) != true
    }
}

@OptIn(FlowPreview::class)
@Composable
private fun UpdateUnreadCountPaged(
    listState: LazyListState,
    messages: LazyPagingItems<Message>,
    onUnreadChange: (Long, Long) -> Unit,
    reveal: MessageRevealState?,
) {
    val currentOnUnreadChange by rememberUpdatedState(onUnreadChange)
    var isResumed by remember { mutableStateOf(false) }

    // Track lifecycle state changes
    LifecycleResumeEffect(Unit) {
        isResumed = true
        onPauseOrDispose { isResumed = false }
    }

    // Track remote message count to restart effect when remote messages change
    // This fixes race condition when sending/receiving messages during debounce period
    // Optimized: Use itemSnapshotList instead of iterating through indices
    val remoteMessageCount by
        remember(messages.itemCount) { derivedStateOf { messages.itemSnapshotList.items.count { !it.fromLocal } } }

    // Mark messages as read after debounce period
    // Handles both scrolling cases and when all unread messages are visible without scrolling
    // Effect restarts when isResumed changes, so returning from background will restart the debounce
    LaunchedEffect(remoteMessageCount, listState, isResumed, reveal?.cutoff) {
        snapshotFlow {
            // Emit when scroll stops OR when at initial position (covers no-scroll case)
            // Include isResumed in the snapshot so lifecycle changes trigger new emissions
            if (listState.isScrollInProgress || !isResumed) {
                null // Scrolling in progress or not resumed, don't emit
            } else {
                listState.firstVisibleItemIndex // Emit current position when not scrolling and resumed
            }
        }
            .debounce(timeoutMillis = UnreadUiDefaults.SCROLL_DEBOUNCE_MILLIS)
            .collectLatest { index ->
                // Only mark messages as read if we have a valid index (screen is visible and not scrolling)
                if (index != null) {
                    val lastUnreadIndex = findLastUnreadMessageIndex(messages, reveal)
                    // If we're at/past the oldest unread, mark the first visible unread message
                    // Since newer messages have HIGHER timestamps, marking a newer message's timestamp
                    // will batch-mark all older messages via SQL: WHERE received_time <= timestamp
                    if (lastUnreadIndex != null && index <= lastUnreadIndex) {
                        val firstVisibleUnread = findFirstVisibleUnreadMessage(messages, index, reveal)
                        firstVisibleUnread?.let { currentOnUnreadChange(it.uuid, it.receivedTime) }
                    }
                }
            }
    }
}

/** Where the "new messages below" line stands. */
@Stable
private class NewMessagesDivider {
    var messageId by mutableStateOf<Long?>(null)
    var shown by mutableStateOf(true)
    var stepMillis by mutableIntStateOf(0)

    /** As long as an arriving message takes, so the line and the message move together. */
    var enterMillis by mutableIntStateOf(0)

    val visible: Boolean
        get() = messageId == null || shown

    val leaving: Boolean
        get() = messageId != null && !shown
}

/**
 * The line appears with the first unread message and used to vanish the moment that message counted as read, about half
 * a second later: too quick to read, and the list hopped by its height. Now it stays a while after the message has come
 * in, then fades, then the room closes.
 *
 * [firstUnread] is null when everything is read; [still] is false while a message is coming in.
 */
@Composable
private fun rememberNewMessagesDivider(firstUnread: Long?, still: Boolean): NewMessagesDivider {
    val divider = remember { NewMessagesDivider() }
    val scale = rememberMotionScale(UiOptions.PAGE_MOTION_SCALE)
    divider.stepMillis = (DIVIDER_STEP_MS * scale).roundToInt()
    divider.enterMillis = (MESSAGE_ARRIVE_MS * rememberMotionScale(UiOptions.MESSAGE_MOTION_SCALE)).roundToInt()
    LaunchedEffect(firstUnread, still) {
        if (firstUnread != null) {
            // While the line is on the screen it stays where it is, above the first of a batch.
            if (divider.messageId == null || !divider.shown) divider.messageId = firstUnread
            divider.shown = true
        } else if (divider.messageId != null && still) {
            delay(DIVIDER_LINGER_MS)
            divider.shown = false
            delay(2L * divider.stepMillis)
            divider.messageId = null
            divider.shown = true
        }
    }
    return divider
}

/** How long the line stays after it has been read, and how long each step of its leaving takes at normal speed. */
private const val DIVIDER_LINGER_MS = 2_500L
private const val DIVIDER_STEP_MS = 450
