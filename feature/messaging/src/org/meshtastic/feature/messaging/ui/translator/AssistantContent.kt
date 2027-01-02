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
@file:Suppress("CyclomaticComplexMethod", "LongMethod", "MagicNumber", "SwallowedException")

package org.meshtastic.feature.messaging.ui.translator

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.isShiftPressed
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.common.util.DateFormatter
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.assistant_ai_label
import org.meshtastic.core.resources.assistant_copy_all
import org.meshtastic.core.resources.assistant_copy_assistant
import org.meshtastic.core.resources.assistant_copy_you
import org.meshtastic.core.resources.assistant_dictate
import org.meshtastic.core.resources.assistant_dictate_stop
import org.meshtastic.core.resources.assistant_dictate_working
import org.meshtastic.core.resources.assistant_disclaimer
import org.meshtastic.core.resources.assistant_disclaimer_web
import org.meshtastic.core.resources.assistant_empty_hint
import org.meshtastic.core.resources.assistant_error
import org.meshtastic.core.resources.assistant_export_title
import org.meshtastic.core.resources.assistant_go_to
import org.meshtastic.core.resources.assistant_greeting
import org.meshtastic.core.resources.assistant_input_hint
import org.meshtastic.core.resources.assistant_memory_notice
import org.meshtastic.core.resources.assistant_model_missing
import org.meshtastic.core.resources.assistant_new
import org.meshtastic.core.resources.assistant_off
import org.meshtastic.core.resources.assistant_save
import org.meshtastic.core.resources.assistant_save_done
import org.meshtastic.core.resources.assistant_save_failed
import org.meshtastic.core.resources.assistant_send
import org.meshtastic.core.resources.assistant_stop
import org.meshtastic.core.resources.assistant_suggest_1
import org.meshtastic.core.resources.assistant_suggest_2
import org.meshtastic.core.resources.assistant_suggest_3
import org.meshtastic.core.resources.assistant_suggest_4
import org.meshtastic.core.resources.assistant_web_searched
import org.meshtastic.core.resources.assistant_web_sources
import org.meshtastic.core.resources.assistant_web_used
import org.meshtastic.core.resources.copy
import org.meshtastic.core.resources.read_aloud
import org.meshtastic.core.resources.resend
import org.meshtastic.core.resources.stop_reading
import org.meshtastic.core.ui.assistant.AssistantLinks
import org.meshtastic.core.ui.assistant.SettingHighlight
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.ButtonRow
import org.meshtastic.core.ui.component.DropdownMenu
import org.meshtastic.core.ui.component.MOTION_CHANGE_MS
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.ScrollbarLazyColumn
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.component.SwitchMotion
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.component.buttonsArrangement
import org.meshtastic.core.ui.component.elementLook
import org.meshtastic.core.ui.component.inputFieldColors
import org.meshtastic.core.ui.component.popIn
import org.meshtastic.core.ui.theme.StatusColors.StatusBlue
import org.meshtastic.core.ui.util.createClipEntry
import org.meshtastic.core.ui.util.isDesktopPlatform
import org.meshtastic.core.ui.util.rememberSaveFileLauncher
import org.meshtastic.feature.messaging.DictationPhase
import org.meshtastic.feature.messaging.di.FeatureMessagingCommonMainMtswAccessors
import org.meshtastic.feature.messaging.rememberDictation
import org.meshtastic.feature.messaging.rememberSpeaker
import org.meshtastic.feature.messaging.translation.AssistantActions
import org.meshtastic.feature.messaging.translation.AssistantClock
import org.meshtastic.feature.messaging.translation.AssistantViewModel

/** How far a finger has to move in one step before the header folds or unfolds (a small shake does not count). */
private const val HEADER_SWIPE_PX = 6f

private val BubbleShape = RoundedCornerShape(20.dp)
private val UserBubbleShape =
    RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomStart = 20.dp, bottomEnd = 4.dp)
private val AssistantBubbleShape =
    RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomStart = 4.dp, bottomEnd = 20.dp)

/** Chat with the offline assistant. Everything runs on this device. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AssistantContent(viewModel: AssistantViewModel, modifier: Modifier = Modifier) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val enabled by viewModel.enabled.collectAsStateWithLifecycle()
    val modelReady by viewModel.modelReady.collectAsStateWithLifecycle()
    val speaker = rememberSpeaker()
    val dictation = rememberDictation { text ->
        viewModel.setInput((viewModel.state.value.input + " " + text).trim())
    }

    Column(modifier = modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SwapMotion(enabled to modelReady, contentKey = { it.first && it.second }) { (on, ready) ->
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (!on || !ready) {
                    Text(
                        text =
                        stringResource(if (!on) Res.string.assistant_off else Res.string.assistant_model_missing),
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(vertical = 16.dp),
                    )
                } else {
                    val listState = rememberLazyListState()
                    val internetOn by remember {
                        graphAccessor<FeatureMessagingCommonMainMtswAccessors>().uiPrefs
                    }
                        .assistantInternetEnabled
                        .collectAsStateWithLifecycle()
                    val lastLength = state.lines.lastOrNull()?.text?.length ?: 0
                    // Follows the end of the answer while it is written (a long answer is taller than the screen). With
                    // the switch in the info window off, only the user's own message scrolls the chat (so it stays in
                    // sight); the answer comes in below and the user keeps reading where they are.
                    val autoScroll by remember {
                        graphAccessor<FeatureMessagingCommonMainMtswAccessors>().uiPrefs
                    }
                        .assistantAutoScroll
                        .collectAsStateWithLifecycle()
                    LaunchedEffect(state.lines.size, lastLength, autoScroll) {
                        if (state.lines.isNotEmpty() && (autoScroll || state.lines.last().fromUser)) {
                            listState.scrollToItem(state.lines.lastIndex, FOLLOW_END_OFFSET)
                        }
                    }

                    // The header (the notice and the copy/save buttons) folds away when the chat is scrolled with a
                    // finger and comes back on the opposite swipe, so that on a strongly enlarged screen it does not
                    // take
                    // the whole chat. The switch is in the info window; only a swipe of the user counts, not the chat
                    // following a new answer by itself.
                    val collapsible by remember {
                        graphAccessor<FeatureMessagingCommonMainMtswAccessors>().uiPrefs
                    }
                        .assistantHeaderCollapse
                        .collectAsStateWithLifecycle()
                    var headerFolded by rememberSaveable { mutableStateOf(false) }
                    val collapsibleNow by rememberUpdatedState(collapsible)
                    val headerShown = !(collapsible && headerFolded)
                    val swipeToFold = remember {
                        object : NestedScrollConnection {
                            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                                if (collapsibleNow && source == NestedScrollSource.UserInput) {
                                    if (available.y < -HEADER_SWIPE_PX) {
                                        headerFolded = true
                                    } else if (available.y > HEADER_SWIPE_PX) {
                                        headerFolded = false
                                    }
                                }
                                return Offset.Zero
                            }
                        }
                    }

                    AnimatedVisibility(visible = headerShown) {
                        Column {
                            Text(
                                text =
                                stringResource(
                                    if (internetOn) {
                                        Res.string.assistant_disclaimer_web
                                    } else {
                                        Res.string.assistant_disclaimer
                                    },
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                // With the internet switched on the line warns about it, so it is red like a warning.
                                color =
                                if (internetOn) {
                                    MaterialTheme.colorScheme.error
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                modifier = Modifier.padding(top = 8.dp),
                            )
                            val memoryOn by remember {
                                graphAccessor<FeatureMessagingCommonMainMtswAccessors>().uiPrefs
                            }
                                .assistantMemoryEnabled
                                .collectAsStateWithLifecycle()
                            if (memoryOn) {
                                Text(
                                    text = stringResource(Res.string.assistant_memory_notice),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(top = 4.dp, bottom = 4.dp),
                                )
                            }
                        }
                    }

                    AnimatedVisibility(visible = headerShown && state.lines.isNotEmpty()) {
                        Column {
                            val clipboard = LocalClipboard.current
                            val exportScope = rememberCoroutineScope()
                            val fileService = remember {
                                graphAccessor<FeatureMessagingCommonMainMtswAccessors>().fileService
                            }
                            val you = stringResource(Res.string.assistant_copy_you)
                            val assistant = stringResource(Res.string.assistant_copy_assistant)
                            val title = stringResource(Res.string.assistant_export_title)
                            val savedText = stringResource(Res.string.assistant_save_done)
                            val failedText = stringResource(Res.string.assistant_save_failed)
                            var saveMenu by remember { mutableStateOf(false) }
                            var saveResult by remember { mutableStateOf<String?>(null) }
                            var pendingBytes by remember { mutableStateOf<ByteArray?>(null) }
                            val saveLauncher = rememberSaveFileLauncher { uri ->
                                val bytes = pendingBytes
                                if (bytes != null) {
                                    exportScope.launch {
                                        val ok =
                                            try {
                                                fileService.write(uri) { sink -> sink.write(bytes) }
                                            } catch (e: CancellationException) {
                                                throw e
                                            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                                                false
                                            }
                                        saveResult = if (ok) savedText else failedText
                                        pendingBytes = null
                                    }
                                }
                            }
                            ButtonRow {
                                TextButton(
                                    onClick = {
                                        val whole =
                                            AssistantExport.text(AssistantExport.entries(state.lines), you, assistant)
                                        exportScope.launch { clipboard.setClipEntry(createClipEntry(whole, "")) }
                                    },
                                ) {
                                    Text(stringResource(Res.string.assistant_copy_all))
                                }
                                Box {
                                    TextButton(onClick = { saveMenu = true }) {
                                        Text(stringResource(Res.string.assistant_save))
                                    }
                                    DropdownMenu(expanded = saveMenu, onDismissRequest = { saveMenu = false }) {
                                        ExportFormat.entries.forEach { format ->
                                            DropdownMenuItem(
                                                text = { Text(format.label) },
                                                onClick = {
                                                    saveMenu = false
                                                    val entries = AssistantExport.entries(state.lines)
                                                    val stamp = DateFormatter.formatDateTime(nowMillis)
                                                    val bytes =
                                                        when (format) {
                                                            ExportFormat.PDF ->
                                                                AssistantExport.pdf(
                                                                    entries,
                                                                    title,
                                                                    stamp,
                                                                    you,
                                                                    assistant,
                                                                )

                                                            ExportFormat.MARKDOWN ->
                                                                AssistantExport.markdown(
                                                                    entries,
                                                                    title,
                                                                    stamp,
                                                                    you,
                                                                    assistant,
                                                                )
                                                                    .encodeToByteArray()

                                                            ExportFormat.TEXT ->
                                                                AssistantExport.text(entries, you, assistant)
                                                                    .encodeToByteArray()

                                                            ExportFormat.HTML ->
                                                                AssistantExport.html(
                                                                    entries,
                                                                    title,
                                                                    stamp,
                                                                    you,
                                                                    assistant,
                                                                )
                                                                    .encodeToByteArray()

                                                            ExportFormat.JSON ->
                                                                AssistantExport.json(entries, title, stamp)
                                                                    .encodeToByteArray()
                                                        }
                                                    pendingBytes = bytes
                                                    saveResult = null
                                                    saveLauncher(
                                                        "mt_sw_assistant_" + nowMillis / 1000 + format.extension,
                                                        format.mime,
                                                    )
                                                },
                                            )
                                        }
                                    }
                                }
                            }
                            saveResult?.let {
                                Text(
                                    text = it,
                                    modifier = Modifier.popIn(it),
                                    style = MaterialTheme.typography.bodySmall,
                                )
                            }
                        }
                    }

                    ScrollbarLazyColumn(
                        state = listState,
                        modifier = Modifier.nestedScroll(swipeToFold).weight(1f).fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        if (state.lines.isEmpty()) {
                            item {
                                Bubble(fromUser = false, text = "", canRetry = false, onRetry = {}) {
                                    Text(
                                        text = stringResource(Res.string.assistant_greeting),
                                        style = MaterialTheme.typography.bodyLarge,
                                    )
                                }
                            }
                            item {
                                val suggestions =
                                    listOf(
                                        stringResource(Res.string.assistant_suggest_1),
                                        stringResource(Res.string.assistant_suggest_2),
                                        stringResource(Res.string.assistant_suggest_3),
                                        stringResource(Res.string.assistant_suggest_4),
                                    )
                                // MT_SW: own tiles instead of the library chip: after the update the chips drew over
                                // each
                                // other. Each tile grows with its text and the rows keep a fixed gap.
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    suggestions.forEach { text ->
                                        SuggestionTile(
                                            text = text,
                                            onClick = {
                                                viewModel.setInput(text)
                                                viewModel.send()
                                            },
                                        )
                                    }
                                }
                            }
                            item {
                                Text(
                                    text = stringResource(Res.string.assistant_empty_hint),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(vertical = 8.dp),
                                )
                            }
                        }
                        itemsIndexed(state.lines) { index, line ->
                            val (shown, actions) = remember(line.text) { AssistantActions.parse(line.text) }
                            val web = remember(line.text) { AssistantActions.web(line.text) }
                            Bubble(
                                modifier = Modifier.popIn(),
                                fromUser = line.fromUser,
                                text = shown,
                                canRetry = !state.busy && line.text.isNotEmpty(),
                                onRetry = { viewModel.retry(index) },
                                onReadAloud =
                                if (!line.fromUser && shown.isNotBlank()) ({ speaker.speak(shown) }) else null,
                                onStopReading =
                                if (!line.fromUser && shown.isNotBlank()) ({ speaker.stop() }) else null,
                            ) {
                                if (line.text.isEmpty()) {
                                    TypingDots()
                                } else {
                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        if (shown.isNotBlank()) {
                                            Text(text = shown, style = MaterialTheme.typography.bodyLarge)
                                        }
                                        if (!line.fromUser && shown.isNotBlank()) {
                                            // Google Play and EU rules: AI-made text must be marked as such.
                                            Text(
                                                text = stringResource(Res.string.assistant_ai_label),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.StatusBlue,
                                            )
                                        }
                                        if (web != null) {
                                            // A small red note, like a warning: this answer used the internet.
                                            val details =
                                                listOfNotNull(
                                                    web.queries
                                                        .takeIf { it.isNotBlank() }
                                                        ?.let { stringResource(Res.string.assistant_web_searched, it) },
                                                    web.sources
                                                        .takeIf { it.isNotBlank() }
                                                        ?.let { stringResource(Res.string.assistant_web_sources, it) },
                                                )
                                            Text(
                                                text =
                                                web.note.ifBlank {
                                                    (
                                                        listOf(stringResource(Res.string.assistant_web_used)) +
                                                            details
                                                        )
                                                        .joinToString(" · ")
                                                },
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.error,
                                            )
                                        }
                                        if (actions.isNotEmpty()) {
                                            FlowRow(
                                                horizontalArrangement = buttonsArrangement(8.dp),
                                                modifier = Modifier.fillMaxWidth(),
                                            ) {
                                                actions.forEach { action ->
                                                    TextButton(
                                                        onClick = {
                                                            SettingHighlight.show(action.highlight)
                                                            AssistantLinks.open(action.uri)
                                                        },
                                                    ) {
                                                        Text(
                                                            action.caption.ifBlank {
                                                                stringResource(Res.string.assistant_go_to, action.label)
                                                            },
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                        val stamp =
                                            AssistantClock.stamp(line.at, if (line.fromUser) 0L else line.tookMs)
                                        if (stamp.isNotBlank()) {
                                            Text(
                                                text = stamp,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    AnimatedVisibility(
                        visible = state.failed,
                        enter = fadeIn() + expandVertically(),
                        exit = fadeOut() + shrinkVertically(),
                    ) {
                        Text(
                            text = stringResource(Res.string.assistant_error),
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }

                    OutlinedTextField(
                        value = state.input,
                        onValueChange = viewModel::setInput,
                        placeholder = { Text(stringResource(Res.string.assistant_input_hint)) },
                        minLines = 1,
                        maxLines = 4,
                        shape = BubbleShape,
                        colors = inputFieldColors(),
                        modifier =
                        Modifier.fillMaxWidth()
                            .elementLook(UiOptions.GROUP_INPUT, BubbleShape)
                            .onPreviewKeyEvent { event ->
                                // Computers: Enter sends, Shift+Enter makes a new line. The phone keeps its normal
                                // behaviour.
                                if (isDesktopPlatform && event.key == Key.Enter && !event.isShiftPressed) {
                                    if (event.type == KeyEventType.KeyDown && !state.busy && state.input.isNotBlank()) {
                                        viewModel.send()
                                    }
                                    true
                                } else {
                                    false
                                }
                            },
                    )
                    // The buttons start from the right edge: "send" is the last one, right under the thumb.
                    Row(
                        horizontalArrangement = buttonsArrangement(),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    ) {
                        AnimatedVisibility(
                            visible = state.lines.isNotEmpty() && !state.busy,
                            enter = fadeIn() + expandHorizontally(),
                            exit = fadeOut() + shrinkHorizontally(),
                        ) {
                            TextButton(onClick = viewModel::startNew) { Text(stringResource(Res.string.assistant_new)) }
                        }
                        if (dictation.available && !state.busy) {
                            TextButton(
                                onClick = dictation.toggle,
                                enabled = dictation.phase != DictationPhase.WORKING,
                            ) {
                                Text(
                                    stringResource(
                                        when (dictation.phase) {
                                            DictationPhase.IDLE -> Res.string.assistant_dictate
                                            DictationPhase.LISTENING -> Res.string.assistant_dictate_stop
                                            DictationPhase.WORKING -> Res.string.assistant_dictate_working
                                        },
                                    ),
                                )
                            }
                        }
                        SwitchMotion(targetState = state.busy, baseMs = MOTION_CHANGE_MS) { busy ->
                            if (busy) {
                                OutlinedButton(onClick = viewModel::stop) {
                                    Text(stringResource(Res.string.assistant_stop))
                                }
                            } else {
                                Button(onClick = viewModel::send, enabled = state.input.isNotBlank()) {
                                    Text(stringResource(Res.string.assistant_send))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/** Scroll offset larger than any bubble: the list stops at its real end, so the newest words stay in view. */
private const val FOLLOW_END_OFFSET = 100_000

/** A chat bubble: yours on the right, the assistant's on the left. Press and hold for copy and ask-again. */
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun Bubble(
    fromUser: Boolean,
    text: String,
    canRetry: Boolean,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
    onReadAloud: (() -> Unit)? = null,
    onStopReading: (() -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    var menuOpen by remember { mutableStateOf(false) }
    val clipboard = LocalClipboard.current
    val scope = rememberCoroutineScope()
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = if (fromUser) Arrangement.End else Arrangement.Start,
    ) {
        // Wide bubbles: a long answer takes less height; yours and the assistant's may overlap in width.
        Box(modifier = Modifier.widthIn(max = 900.dp).fillMaxWidth(if (fromUser) 0.9f else 0.97f)) {
            Surface(
                shape = if (fromUser) UserBubbleShape else AssistantBubbleShape,
                color =
                if (fromUser) {
                    MaterialTheme.colorScheme.secondaryContainer
                } else {
                    MaterialTheme.colorScheme.surfaceVariant
                },
                modifier =
                Modifier.fillMaxWidth()
                    .combinedClickable(onClick = {}, onLongClick = { if (text.isNotEmpty()) menuOpen = true }),
            ) {
                Box(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) { content() }
            }
            DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }, matchAnchorWidth = false) {
                DropdownMenuItem(
                    text = { Text(stringResource(Res.string.copy)) },
                    onClick = {
                        menuOpen = false
                        scope.launch { clipboard.setClipEntry(createClipEntry(text, "")) }
                    },
                )
                if (onReadAloud != null) {
                    DropdownMenuItem(
                        text = { Text(stringResource(Res.string.read_aloud)) },
                        onClick = {
                            menuOpen = false
                            onReadAloud()
                        },
                    )
                }
                if (onStopReading != null) {
                    DropdownMenuItem(
                        text = { Text(stringResource(Res.string.stop_reading)) },
                        onClick = {
                            menuOpen = false
                            onStopReading()
                        },
                    )
                }
                if (canRetry) {
                    DropdownMenuItem(
                        text = { Text(stringResource(Res.string.resend)) },
                        onClick = {
                            menuOpen = false
                            onRetry()
                        },
                    )
                }
            }
        }
    }
}

/** Three softly pulsing dots shown while the assistant is still thinking. */
@Composable
private fun TypingDots() {
    val transition = rememberInfiniteTransition()
    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 6.dp),
    ) {
        repeat(3) { index ->
            val alpha by
                transition.animateFloat(
                    initialValue = 0.25f,
                    targetValue = 0.25f,
                    animationSpec =
                    infiniteRepeatable(
                        animation =
                        keyframes {
                            durationMillis = 1200
                            0.25f at 0
                            1f at 300
                            0.25f at 600
                        },
                        repeatMode = RepeatMode.Restart,
                        initialStartOffset = androidx.compose.animation.core.StartOffset(index * 200),
                    ),
                )
            Box(
                modifier =
                Modifier.size(9.dp)
                    .alpha(alpha)
                    .background(MaterialTheme.colorScheme.onSurfaceVariant, CircleShape),
            )
        }
    }
}

/** One suggested question: a rounded tile with an outline, as high as its text needs (never a fixed height). */
@Composable
private fun SuggestionTile(text: String, onClick: () -> Unit) {
    val shape = RoundedCornerShape(SUGGESTION_TILE_CORNER_DP.dp)
    // Without this the clickable surface sits in an invisible 48 dp touch box, and the shadow is drawn around that box
    // instead of around the tile: empty fields above and below it.
    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
        Surface(
            onClick = onClick,
            shape = shape,
            color = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onSurface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.elementLook(UiOptions.GROUP_ASSISTANT, shape),
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            )
        }
    }
}

private const val SUGGESTION_TILE_CORNER_DP = 8
