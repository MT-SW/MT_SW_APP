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
@file:Suppress("LongMethod", "MagicNumber", "MultipleEmitters", "SwallowedException")

package org.meshtastic.feature.messaging.ui.translator

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.common.util.DateFormatter
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.repository.TranslatorModelState
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.assistant_dictate
import org.meshtastic.core.resources.assistant_dictate_stop
import org.meshtastic.core.resources.assistant_dictate_working
import org.meshtastic.core.resources.assistant_save_done
import org.meshtastic.core.resources.assistant_save_failed
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.read_aloud
import org.meshtastic.core.resources.stop_reading
import org.meshtastic.core.resources.translator_action
import org.meshtastic.core.resources.translator_auto
import org.meshtastic.core.resources.translator_busy
import org.meshtastic.core.resources.translator_error_failed
import org.meshtastic.core.resources.translator_error_same
import org.meshtastic.core.resources.translator_error_unknown
import org.meshtastic.core.resources.translator_export_title
import org.meshtastic.core.resources.translator_from
import org.meshtastic.core.resources.translator_history_clear
import org.meshtastic.core.resources.translator_history_empty
import org.meshtastic.core.resources.translator_history_title
import org.meshtastic.core.resources.translator_info
import org.meshtastic.core.resources.translator_input_hint
import org.meshtastic.core.resources.translator_loading_hint
import org.meshtastic.core.resources.translator_long_warning
import org.meshtastic.core.resources.translator_model_missing
import org.meshtastic.core.resources.translator_off
import org.meshtastic.core.resources.translator_result
import org.meshtastic.core.resources.translator_save
import org.meshtastic.core.resources.translator_source_label
import org.meshtastic.core.resources.translator_swap
import org.meshtastic.core.resources.translator_test_title
import org.meshtastic.core.resources.translator_to
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.ButtonRow
import org.meshtastic.core.ui.component.Card
import org.meshtastic.core.ui.component.CopyIconButton
import org.meshtastic.core.ui.component.DropdownMenu
import org.meshtastic.core.ui.component.ExpandMotion
import org.meshtastic.core.ui.component.IndeterminateProgressLine
import org.meshtastic.core.ui.component.PickField
import org.meshtastic.core.ui.component.SidedRow
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.component.elementLook
import org.meshtastic.core.ui.component.inputFieldColors
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.util.rememberSaveFileLauncher
import org.meshtastic.feature.messaging.DictationPhase
import org.meshtastic.feature.messaging.di.FeatureMessagingCommonMainMtswAccessors
import org.meshtastic.feature.messaging.rememberDictation
import org.meshtastic.feature.messaging.rememberSpeaker
import org.meshtastic.feature.messaging.translation.TranslatorError
import org.meshtastic.feature.messaging.translation.TranslatorHistoryEntry
import org.meshtastic.feature.messaging.translation.TranslatorLanguages
import org.meshtastic.feature.messaging.translation.TranslatorViewModel

/** The translator itself: type a text, pick the languages, translate and copy. Works fully offline. */
@Composable
fun TranslatorContent(viewModel: TranslatorViewModel, modifier: Modifier = Modifier) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val enabled by viewModel.enabled.collectAsStateWithLifecycle()
    val modelState by viewModel.modelState.collectAsStateWithLifecycle()
    val speaker = rememberSpeaker()
    var reading by remember(state.output) { mutableStateOf(false) }
    val dictation =
        rememberDictation(translator = true) { text ->
            viewModel.setInput((viewModel.state.value.input + " " + text).trim())
        }

    Column(
        modifier = modifier.verticalScrollWithBar(rememberScrollState(), sideMargin = 16.dp).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        SwapMotion(enabled to (modelState == TranslatorModelState.Ready)) { (on, ready) ->
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                when {
                    !on ->
                        Text(
                            stringResource(Res.string.translator_off),
                            style = MaterialTheme.typography.bodyMedium,
                        )

                    !ready ->
                        Text(
                            stringResource(Res.string.translator_model_missing),
                            style = MaterialTheme.typography.bodyMedium,
                        )

                    else -> {
                        Text(
                            text = stringResource(Res.string.translator_info),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                            LanguagePicker(
                                label = stringResource(Res.string.translator_from),
                                selected = state.sourceNllb,
                                allowAuto = true,
                                onSelect = viewModel::setSource,
                                modifier = Modifier.weight(1f),
                            )
                            LanguagePicker(
                                label = stringResource(Res.string.translator_to),
                                selected = state.targetNllb,
                                allowAuto = false,
                                onSelect = { it?.let(viewModel::setTarget) },
                                modifier = Modifier.weight(1f),
                            )
                        }
                        ButtonRow {
                            SmallButton(
                                onClick = viewModel::swapLanguages,
                                label = stringResource(Res.string.translator_swap),
                            )
                            TranslatorSaveButton(state.history)
                        }

                        OutlinedTextField(
                            value = state.input,
                            onValueChange = viewModel::setInput,
                            placeholder = { Text(stringResource(Res.string.translator_input_hint)) },
                            minLines = 3,
                            shape = TranslatorInputShape,
                            colors = inputFieldColors(),
                            modifier = Modifier.fillMaxWidth().elementLook(UiOptions.GROUP_INPUT, TranslatorInputShape),
                        )
                        // Buttons from the chosen edge: the main action is last, right under the thumb.
                        ButtonRow {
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
                            Button(onClick = viewModel::translate, enabled = !state.busy && state.input.isNotBlank()) {
                                Text(
                                    stringResource(
                                        if (state.busy) Res.string.translator_busy else Res.string.translator_action,
                                    ),
                                )
                            }
                        }

                        AnimatedVisibility(
                            visible = state.busy,
                            enter = fadeIn() + expandVertically(),
                            exit = fadeOut() + shrinkVertically(),
                        ) {
                            Column {
                                IndeterminateProgressLine(modifier = Modifier.fillMaxWidth())
                                Text(
                                    text = stringResource(Res.string.translator_loading_hint),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }

                        ExpandMotion(value = state.error) { error ->
                            Text(
                                text =
                                stringResource(
                                    when (error) {
                                        TranslatorError.UnknownLanguage -> Res.string.translator_error_unknown
                                        TranslatorError.SameLanguage -> Res.string.translator_error_same
                                        TranslatorError.ModelMissing -> Res.string.translator_model_missing
                                        TranslatorError.Failed -> Res.string.translator_error_failed
                                    },
                                ),
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodyMedium,
                            )
                        }

                        AnimatedVisibility(
                            visible = state.testLines.isNotEmpty() || state.testing,
                            enter = fadeIn() + expandVertically(),
                            exit = fadeOut() + shrinkVertically(),
                        ) {
                            // The translation test (the /tłumacz command): every sentence with its translation, check
                            // and
                            // time.
                            Card(modifier = Modifier.fillMaxWidth()) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    SidedRow(
                                        control = {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                if (state.testing) {
                                                    TextButton(onClick = viewModel::cancelTest) {
                                                        Text(stringResource(Res.string.cancel))
                                                    }
                                                }
                                                CopyIconButton(
                                                    valueToCopy =
                                                    state.testLines.joinToString("\n\n") {
                                                        "${it.source}\n${it.result}\n(${it.tookMs / 1000.0} s)"
                                                    },
                                                )
                                            }
                                        },
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Text(
                                            text =
                                            stringResource(Res.string.translator_test_title) +
                                                " (${state.testLines.size})",
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.primary,
                                        )
                                    }
                                    state.testLines.forEach { line ->
                                        Column {
                                            Text(
                                                text = line.source,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            )
                                            Text(text = line.result, style = MaterialTheme.typography.bodyMedium)
                                            Text(
                                                text = "${line.tookMs / 100 / 10.0} s",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        AnimatedVisibility(
                            visible = state.output.isNotBlank(),
                            enter = fadeIn() + expandVertically(),
                            exit = fadeOut() + shrinkVertically(),
                        ) {
                            Card(modifier = Modifier.fillMaxWidth()) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    SidedRow(
                                        control = {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                TextButton(
                                                    onClick = {
                                                        if (reading) speaker.stop() else speaker.speak(state.output)
                                                        reading = !reading
                                                    },
                                                ) {
                                                    Text(
                                                        stringResource(
                                                            if (reading) {
                                                                Res.string.stop_reading
                                                            } else {
                                                                Res.string.read_aloud
                                                            },
                                                        ),
                                                    )
                                                }
                                                CopyIconButton(valueToCopy = state.output)
                                            }
                                        },
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                    ) {
                                        Text(
                                            text = stringResource(Res.string.translator_result),
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.primary,
                                        )
                                    }
                                    Text(text = state.output, style = MaterialTheme.typography.bodyLarge)
                                    if (viewModel.isTooLongForOnePacket(state.output)) {
                                        Text(
                                            text = stringResource(Res.string.translator_long_warning),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                }
                            }
                        }

                        TranslatorHistory(state.history, onClear = viewModel::clearHistory)
                    }
                }
            }
        }
    }
}

/** The button that saves the translations of this session as a file (grey while there is nothing to save). */
@Composable
private fun TranslatorSaveButton(history: List<TranslatorHistoryEntry>) {
    val scope = rememberCoroutineScope()
    val fileService = remember { graphAccessor<FeatureMessagingCommonMainMtswAccessors>().fileService }
    val sourceLabel = stringResource(Res.string.translator_source_label)
    val resultLabel = stringResource(Res.string.translator_result)
    val title = stringResource(Res.string.translator_export_title)
    val savedText = stringResource(Res.string.assistant_save_done)
    val failedText = stringResource(Res.string.assistant_save_failed)
    var saveMenu by remember { mutableStateOf(false) }
    var saveResult by remember { mutableStateOf<String?>(null) }
    var pendingBytes by remember { mutableStateOf<ByteArray?>(null) }
    val saveLauncher = rememberSaveFileLauncher { uri ->
        val bytes = pendingBytes
        if (bytes != null) {
            scope.launch {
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
    Box {
        SmallButton(
            onClick = { saveMenu = true },
            label = stringResource(Res.string.translator_save),
            enabled = history.isNotEmpty(),
        )
        DropdownMenu(expanded = saveMenu, onDismissRequest = { saveMenu = false }) {
            ExportFormat.entries.forEach { format ->
                DropdownMenuItem(
                    text = { Text(format.label) },
                    onClick = {
                        saveMenu = false
                        val entries = history.flatMap {
                            listOf(
                                ExportEntry(
                                    fromUser = true,
                                    text = it.source,
                                    note = null,
                                    buttons = emptyList(),
                                    at = it.at,
                                ),
                                ExportEntry(
                                    fromUser = false,
                                    text = it.result,
                                    note = null,
                                    buttons = emptyList(),
                                    at = it.at,
                                ),
                            )
                        }
                        val stamp = DateFormatter.formatDateTime(nowMillis)
                        pendingBytes =
                            when (format) {
                                ExportFormat.PDF -> AssistantExport.pdf(entries, title, stamp, sourceLabel, resultLabel)

                                ExportFormat.MARKDOWN ->
                                    AssistantExport.markdown(entries, title, stamp, sourceLabel, resultLabel)
                                        .encodeToByteArray()

                                ExportFormat.TEXT ->
                                    AssistantExport.text(entries, sourceLabel, resultLabel).encodeToByteArray()

                                ExportFormat.HTML ->
                                    AssistantExport.html(entries, title, stamp, sourceLabel, resultLabel)
                                        .encodeToByteArray()

                                ExportFormat.JSON -> AssistantExport.json(entries, title, stamp).encodeToByteArray()
                            }
                        saveResult = null
                        saveLauncher("mt_sw_translator_" + nowMillis / 1000 + format.extension, format.mime)
                    },
                )
            }
        }
    }
    saveResult?.let { Text(text = it, style = MaterialTheme.typography.bodySmall) }
}

/** The translations of this session, always shown (with a hint while empty), and a button that clears them. */
@Composable
private fun TranslatorHistory(history: List<TranslatorHistoryEntry>, onClear: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = stringResource(Res.string.translator_history_title) + " (${history.size})",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
            )
            ExpandMotion(visible = history.isEmpty()) {
                Text(
                    text = stringResource(Res.string.translator_history_empty),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            history.takeLast(HISTORY_SHOWN).forEach { entry ->
                Column {
                    Text(
                        text = entry.source,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(text = entry.result, style = MaterialTheme.typography.bodyMedium)
                }
            }
            ExpandMotion(visible = history.isNotEmpty()) {
                ButtonRow {
                    TextButton(onClick = onClear) { Text(stringResource(Res.string.translator_history_clear)) }
                }
            }
        }
    }
}

private const val HISTORY_SHOWN = 20

@Composable
private fun LanguagePicker(
    label: String,
    selected: String?,
    allowAuto: Boolean,
    onSelect: (String?) -> Unit,
    modifier: Modifier = Modifier,
) {
    var open by remember { mutableStateOf(false) }
    val name =
        selected?.let { TranslatorLanguages.fromNllb(it)?.polishName } ?: stringResource(Res.string.translator_auto)
    Box(modifier = modifier) {
        PickField(label = label, value = name, onClick = { open = true })
        DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
            if (allowAuto) {
                DropdownMenuItem(
                    text = { Text(stringResource(Res.string.translator_auto)) },
                    onClick = {
                        open = false
                        onSelect(null)
                    },
                )
            }
            TranslatorLanguages.all.forEach { language ->
                DropdownMenuItem(
                    text = { Text(language.polishName) },
                    onClick = {
                        open = false
                        onSelect(language.nllb)
                    },
                )
            }
        }
    }
}

/** A small secondary button, for the side actions of the translator. */
@Composable
private fun SmallButton(onClick: () -> Unit, label: String, enabled: Boolean = true) {
    TextButton(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier.height(SMALL_BUTTON_DP.dp),
        contentPadding = PaddingValues(horizontal = 10.dp),
    ) {
        Text(label, style = MaterialTheme.typography.labelSmall)
    }
}

private const val SMALL_BUTTON_DP = 28

/** The softly rounded input field, like the message field of the chats. */
private val TranslatorInputShape = RoundedCornerShape(20.dp)
