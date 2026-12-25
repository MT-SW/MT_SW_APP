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

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.paging.compose.LazyPagingItems
import co.touchlab.kermit.Logger
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.model.Message
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.messages_pending
import org.meshtastic.core.ui.component.popupRim
import org.meshtastic.core.ui.icon.ArrowDownward
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import kotlin.math.max
import kotlin.time.TimeMark
import kotlin.time.TimeSource

/** The list settles on its first place before scrolls count as the person's own. */
private const val SETTLE_MS = 600L

/** The pause between two messages: shorter when more are waiting, so a long queue does not take for ever. */
private const val QUEUE_TIME_MS = 6_000L
private const val MIN_STEP_MS = 150L
private const val MAX_STEP_MS = 550L

/** With more waiting than this, the older ones are shown at once and only the newest slide in. */
private const val MAX_ONE_BY_ONE = 30

private const val PILL_ALPHA = 0.82f

/**
 * The oldest message that slides in when a conversation is opened, as a position in the list (0 is the newest), or null
 * while the pages do not reach far enough to tell. Everything unread slides in; of a very long backlog only the newest.
 *
 * @param firstUnreadIndex where the first unread message stands, or -1 when it is not among the [loaded] ones.
 */
internal fun oldestSlidingIndex(firstUnreadIndex: Int, loaded: Int): Int? = when {
    firstUnreadIndex in 0 until MAX_ONE_BY_ONE -> firstUnreadIndex
    firstUnreadIndex >= MAX_ONE_BY_ONE || loaded >= MAX_ONE_BY_ONE -> MAX_ONE_BY_ONE - 1
    else -> null
}

/**
 * MT_SW: new messages of an open conversation do not appear all at once (nor wait behind an arrow): they are held back
 * and let in one after another from the bottom, only while the app is in front of the person and the list is at its
 * end. Somebody reading older messages is left alone; a small pill then says how many are waiting.
 */
@Stable
class MessageRevealState {
    /** Received messages newer than this moment are still held back; null holds nothing. */
    var cutoff by mutableStateOf<Long?>(null)

    /** Where the queue began, so the messages let in animate like the ones that just arrived. */
    var startedAt: Long? = null

    /** False once the person scrolls away from the end; true again when they come back to it. */
    var following by mutableStateOf(true)

    internal var scrollingItself = false

    /** The wait after opening the conversation is over; coming back to the end does not wait again. */
    internal var settled = false

    /** When the last message was let in: only the next one of a queue waits for its turn. */
    internal var lastShown: TimeMark? = null

    fun holds(message: Message): Boolean = cutoff?.let { !message.fromLocal && message.receivedTime > it } ?: false

    fun held(messages: LazyPagingItems<Message>): List<Message> = messages.itemSnapshotList.items.filter { holds(it) }

    /** Goes back to the last message shown; from there the waiting ones slide in one by one. */
    suspend fun resume(listState: LazyListState, messages: LazyPagingItems<Message>) {
        scrollingItself = true
        try {
            listState.scrollToItem(held(messages).size)
        } finally {
            scrollingItself = false
        }
        following = true
    }

    /** At the end of what is shown: the held rows take no room, so the end is at or before the last of them. */
    internal fun atEnd(listState: LazyListState, messages: LazyPagingItems<Message>): Boolean {
        val held = held(messages).size
        val first = listState.firstVisibleItemIndex
        return first < held ||
            (
                first == held &&
                    listState.firstVisibleItemScrollOffset <= UnreadUiDefaults.AUTO_SCROLL_BOTTOM_OFFSET_TOLERANCE
                )
    }

    /** Lets everything in at once and goes to the end. */
    suspend fun showAll(listState: LazyListState, messages: LazyPagingItems<Message>) {
        cutoff = messages.itemSnapshotList.items.maxOfOrNull { it.receivedTime } ?: cutoff
        following = true
        listState.scrollToItem(0)
    }
}

/** Lets the waiting messages in, the oldest first, for as long as the person stays at the end. */
@Suppress("LoopWithTooManyJumpStatements")
private suspend fun revealOneByOne(
    state: MessageRevealState,
    listState: LazyListState,
    messages: LazyPagingItems<Message>,
) {
    while (true) {
        val waiting = snapshotFlow { state.held(messages).takeIf { it.isNotEmpty() } }.filterNotNull().first()
        val oldestFirst = waiting.sortedBy { it.receivedTime }
        val next = oldestFirst[max(0, oldestFirst.size - MAX_ONE_BY_ONE)]
        val step = (QUEUE_TIME_MS / waiting.size).coerceIn(MIN_STEP_MS, MAX_STEP_MS)
        val sinceLast = state.lastShown?.elapsedNow()?.inWholeMilliseconds ?: step
        if (sinceLast < step) delay(step - sinceLast)
        if (listState.isScrollInProgress) {
            // Wait until the list is still. Going round again at once never gives up the UI thread, so the scroll
            // could not end either: the desktop app froze for good with one core busy.
            Logger.i { "Wiadomości: czekam z wpuszczeniem, lista się przewija (czeka ${waiting.size})" }
            snapshotFlow { listState.isScrollInProgress }.first { !it }
            continue
        }
        state.cutoff = next.receivedTime
        state.lastShown = TimeSource.Monotonic.markNow()
        val index = messages.itemSnapshotList.indexOfFirst { it?.uuid == next.uuid }
        if (index < 0) continue
        state.scrollingItself = true
        try {
            // Straight there: the message itself grows in and pushes the older ones up.
            listState.scrollToItem(index)
            Logger.i {
                "Wiadomości: wpuszczam nową, czekało ${waiting.size}, pozycja $index, lista na " +
                    "${listState.firstVisibleItemIndex}/${listState.firstVisibleItemScrollOffset}"
            }
        } catch (e: CancellationException) {
            // A finger on the list stops the slide; the queue waits until the person is back at the end.
            currentCoroutineContext().ensureActive()
            Logger.d { "Wiadomości: wsuwanie przerwane przewinięciem: ${e::class.simpleName}" }
            state.following = false
        } finally {
            state.scrollingItself = false
        }
    }
}

/** Null when the person chose the old way (the arrow to the new messages). */
@Suppress("LongParameterList", "CyclomaticComplexMethod")
@Composable
internal fun rememberMessageReveal(
    contactKey: String,
    enabled: Boolean,
    listState: LazyListState,
    messages: LazyPagingItems<Message>,
    hasUnread: Boolean?,
    firstUnreadUuid: Long?,
    listReady: Boolean,
    emptyAtOpen: Boolean,
): MessageRevealState? {
    val state = remember(contactKey) { MessageRevealState() }
    var resumed by remember { mutableStateOf(false) }
    LifecycleResumeEffect(Unit) {
        resumed = true
        onPauseOrDispose { resumed = false }
    }

    // Where to start: just before the first unread message, or after everything there is when all was read.
    LaunchedEffect(state, enabled, messages.itemCount, hasUnread, firstUnreadUuid, emptyAtOpen) {
        // An empty conversation: whatever comes from now on is new, so the first message slides in like the others.
        // Taken from that message itself, it counted as an old one and just appeared.
        if (enabled && emptyAtOpen && state.cutoff == null) {
            val now = nowMillis
            state.cutoff = now
            state.startedAt = now
        }
        if (!enabled || state.cutoff != null || messages.itemCount == 0 || hasUnread == null) return@LaunchedEffect
        val items = messages.itemSnapshotList.items
        val start =
            if (hasUnread) {
                val index = items.indexOfFirst { it.uuid == firstUnreadUuid }
                oldestSlidingIndex(index, items.size)?.let { items[it].receivedTime - 1 }
            } else {
                items.maxOfOrNull { it.receivedTime }
            }
        state.cutoff = start
        state.startedAt = start
    }

    // A message of one's own is never held: sending also means wanting to see the end. The newest message of either
    // side is remembered, so the first own one after a received one is followed too (it used to stay below the screen).
    var lastNewest by remember(contactKey) { mutableStateOf<Long?>(null) }
    LaunchedEffect(state, messages.itemCount, listReady) {
        if (!enabled || messages.itemCount == 0) return@LaunchedEffect
        val newest = messages.peek(0) ?: return@LaunchedEffect
        if (listReady && newest.fromLocal && lastNewest != null && lastNewest != newest.uuid) {
            state.showAll(listState, messages)
        }
        lastNewest = newest.uuid
    }

    LaunchedEffect(state, enabled, listReady) {
        if (!enabled || !listReady) return@LaunchedEffect
        delay(SETTLE_MS)
        snapshotFlow { listState.isScrollInProgress }
            .collect { scrolling ->
                if (state.scrollingItself) return@collect
                state.following = !scrolling && state.atEnd(listState, messages)
            }
    }

    LaunchedEffect(state, enabled, listReady, resumed, state.following) {
        if (!enabled || !listReady || !resumed || !state.following) return@LaunchedEffect
        if (!state.settled) {
            delay(SETTLE_MS)
            state.settled = true
        }
        revealOneByOne(state, listState, messages)
    }

    return state.takeIf { enabled }
}

/** The see-through pill with the number of messages still waiting; a tap goes to where they slide in. */
@Composable
internal fun PendingMessagesPill(count: Int, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Surface(
        onClick = onClick,
        modifier = modifier.popupRim(CircleShape),
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = PILL_ALPHA),
        contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(MeshtasticIcons.ArrowDownward, contentDescription = null, modifier = Modifier.size(16.dp))
            Text(stringResource(Res.string.messages_pending, count), style = MaterialTheme.typography.labelLarge)
        }
    }
}
