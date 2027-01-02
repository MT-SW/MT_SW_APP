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
package org.meshtastic.feature.settings.debugging

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.toList
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.debug_clear
import org.meshtastic.core.resources.debug_decoded_payload
import org.meshtastic.core.resources.debug_info_body
import org.meshtastic.core.resources.debug_info_title
import org.meshtastic.core.resources.debug_logs_export
import org.meshtastic.core.resources.debug_logs_export_warning
import org.meshtastic.core.resources.debug_panel
import org.meshtastic.core.resources.debug_tab_app_logs
import org.meshtastic.core.resources.debug_tab_device_logs
import org.meshtastic.core.resources.debug_tab_mirror
import org.meshtastic.core.resources.debug_tab_packets
import org.meshtastic.core.ui.component.Card
import org.meshtastic.core.ui.component.CopyIconButton
import org.meshtastic.core.ui.component.ExpandMotion
import org.meshtastic.core.ui.component.FloatingBarUnderlap
import org.meshtastic.core.ui.component.LocalFloatingBarInset
import org.meshtastic.core.ui.component.MainAppBar
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.MeshtasticResourceDialog
import org.meshtastic.core.ui.component.ScrollbarLazyColumn
import org.meshtastic.core.ui.component.SosBarScreen
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.icon.Delete
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.Info
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.theme.AnnotationColor
import org.meshtastic.core.ui.theme.LocalMonospaceFontFamily
import org.meshtastic.core.ui.theme.primaryText
import org.meshtastic.feature.settings.component.LogRetentionPreference
import org.meshtastic.feature.settings.debugging.DebugViewModel.UiMeshLog

// No end-of-line anchor: Wire's toString is single-line, so annotations land mid-line
// (`from=-1897181963 (!8ee6c775), to=…`), not at line ends as protobuf-java's format did.
private val REGEX_ANNOTATED_NODE_ID = Regex("\\(![0-9a-fA-F]{8}\\)")

// Suppressions match this screen's pre-existing detekt baseline entries; editing the body reset the baseline hashes.
@Suppress("LongMethod", "ViewModelForwarding", "ModifierMissing")
@Composable
fun DebugScreen(onNavigateUp: () -> Unit, viewModel: DebugViewModel) {
    val listState = rememberLazyListState()
    val logs by viewModel.meshLog.collectAsStateWithLifecycle()
    val searchState by viewModel.searchState.collectAsStateWithLifecycle()
    val filterTexts by viewModel.filterTexts.collectAsStateWithLifecycle()
    val selectedLogId by viewModel.selectedLogId.collectAsStateWithLifecycle()
    val searchTerms = remember(searchState.searchText) { compileSearchTerms(searchState.searchText) }

    var filterMode by remember { mutableStateOf(FilterMode.OR) }

    val filteredLogsState by
        remember(logs, filterTexts, filterMode) {
            derivedStateOf { viewModel.filterManager.filterLogs(logs, filterTexts, filterMode).toImmutableList() }
        }
    val filteredLogs = filteredLogsState

    SideEffect(filteredLogs) { viewModel.updateFilteredLogs(filteredLogs) }

    val shouldAutoScroll by remember { derivedStateOf { listState.firstVisibleItemIndex < 3 } }
    if (shouldAutoScroll) {
        LaunchedEffect(filteredLogs) {
            if (!listState.isScrollInProgress) {
                listState.animateScrollToItem(0)
            }
        }
    }
    // Handle search result navigation
    LaunchedEffect(searchState) {
        if (searchState.currentMatchIndex >= 0 && searchState.currentMatchIndex < searchState.allMatches.size) {
            listState.requestScrollToItem(searchState.allMatches[searchState.currentMatchIndex].logIndex)
        }
    }
    // Prepare a document creator for exporting logs
    val exportTextLauncher = rememberLogStreamExporter {
        val logs = viewModel.logsForExport()
        if (logs.firstOrNull() == null) null else { sink -> sink.writeLogs(logs) }
    }
    val exportJsonLauncher =
        rememberLogExporters(text = { "" }, json = { logsToJson(viewModel.logsForExport().toList()) }).json
    val exportLogsLauncher = LogExporters(exportTextLauncher, exportJsonLauncher)
    var showExportFormat by rememberSaveable { mutableStateOf(false) }
    // The export exists so users can attach it to a public issue, so state what it contains before writing it.
    var showExportWarning by rememberSaveable { mutableStateOf(false) }
    if (showExportWarning) {
        MeshtasticResourceDialog(
            titleRes = Res.string.debug_logs_export,
            messageRes = Res.string.debug_logs_export_warning,
            onConfirm = {
                showExportWarning = false
                showExportFormat = true
            },
            onDismiss = { showExportWarning = false },
        )
    }
    if (showExportFormat) {
        LogFormatDialog(
            onText = {
                showExportFormat = false
                exportLogsLauncher.text(timestampedExportName("meshtastic_debug"))
            },
            onJson = {
                showExportFormat = false
                exportLogsLauncher.json(timestampedExportName("meshtastic_debug", ".json"))
            },
            onDismiss = { showExportFormat = false },
        )
    }

    var showSettings by remember { mutableStateOf(false) }
    var showInfo by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableIntStateOf(0) }

    FloatingBarUnderlap()

    Scaffold(
        topBar = {
            MainAppBar(
                sosScreen = SosBarScreen.SETTINGS,
                title = stringResource(Res.string.debug_panel),
                ourNode = null,
                showNodeChip = false,
                canNavigateUp = true,
                onNavigateUp = onNavigateUp,
                actions = {
                    IconButton(onClick = { showInfo = true }) {
                        Icon(
                            imageVector = MeshtasticIcons.Info,
                            contentDescription = stringResource(Res.string.debug_info_title),
                        )
                    }
                    // The settings and delete actions apply to the Packets (MeshLog) list only.
                    if (selectedTab == 0) {
                        DebugSettingsToggle(checked = showSettings, onCheckedChange = { showSettings = it })
                        DebugMenuActions(deleteLogs = { viewModel.requestDeleteAllLogs() })
                    }
                },
                onClickChip = {},
            )
        },
    ) { paddingValues ->
        if (showInfo) {
            MeshtasticDialog(
                titleRes = Res.string.debug_info_title,
                messageRes = Res.string.debug_info_body,
                onDismiss = { showInfo = false },
            )
        }
        Column(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
            PrimaryTabRow(selectedTabIndex = selectedTab) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text(stringResource(Res.string.debug_tab_packets)) },
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text(stringResource(Res.string.debug_tab_app_logs)) },
                )
                Tab(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    text = { Text(stringResource(Res.string.debug_tab_device_logs)) },
                )
                Tab(
                    selected = selectedTab == 3,
                    onClick = { selectedTab = 3 },
                    text = { Text(stringResource(Res.string.debug_tab_mirror)) },
                )
            }
            SwapMotion(selectedTab) { tab ->
                Column(modifier = Modifier.fillMaxSize()) {
                    when (tab) {
                        1 -> LogcatContent(modifier = Modifier.fillMaxSize())

                        2 -> DeviceLogsContent(logs = logs, modifier = Modifier.fillMaxSize())

                        3 -> DisplayMirrorContent(modifier = Modifier.fillMaxSize())

                        else -> {
                            Box(modifier = Modifier.fillMaxSize()) {
                                ScrollbarLazyColumn(
                                    modifier = Modifier.fillMaxSize(),
                                    state = listState,
                                    contentPadding =
                                    androidx.compose.foundation.layout.PaddingValues(
                                        bottom = LocalFloatingBarInset.current,
                                    ),
                                ) {
                                    stickyHeader {
                                        val animatedAlpha by
                                            animateFloatAsState(
                                                targetValue = if (!listState.isScrollInProgress) 1.0f else 0f,
                                                label = "alpha",
                                            )
                                        DebugSearchStateWithViewModel(
                                            viewModel = viewModel,
                                            modifier = Modifier.graphicsLayer(alpha = animatedAlpha),
                                            searchState = searchState,
                                            filterTexts = filterTexts,
                                            presetFilters = viewModel.presetFilters,
                                            logs = logs,
                                            filterMode = filterMode,
                                            onFilterModeChange = { filterMode = it },
                                            onExportLogs = { showExportWarning = true },
                                        )
                                        ExpandMotion(visible = showSettings) {
                                            DebugLogSettings(viewModel = viewModel)
                                        }
                                    }
                                    items(filteredLogs, key = { it.uuid }) { log ->
                                        DebugItem(
                                            modifier = Modifier.animateItem(),
                                            log = log,
                                            searchTerms = searchTerms,
                                            isSelected = selectedLogId == log.uuid,
                                            onLogClick = {
                                                viewModel.setSelectedLogId(
                                                    if (selectedLogId == log.uuid) null else log.uuid,
                                                )
                                            },
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DebugLogSettings(viewModel: DebugViewModel) {
    val retentionDays = viewModel.retentionDays.collectAsStateWithLifecycle().value
    val loggingEnabled = viewModel.loggingEnabled.collectAsStateWithLifecycle().value

    Column(
        modifier =
        Modifier.fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        LogRetentionPreference(
            retentionDays = retentionDays,
            loggingEnabled = loggingEnabled,
            onOff = { viewModel.requestLoggingOff() },
            onSelected = { viewModel.setRetentionDays(it) },
        )
    }
}

@Composable
internal fun DebugItem(
    log: UiMeshLog,
    modifier: Modifier = Modifier,
    searchTerms: List<Regex> = emptyList(),
    isSelected: Boolean = false,
    onLogClick: () -> Unit = {},
) {
    val colorScheme = MaterialTheme.colorScheme

    Card(
        onClick = onLogClick,
        modifier = modifier.fillMaxWidth().padding(4.dp).semantics { selected = isSelected },
        colors =
        CardDefaults.cardColors(
            containerColor =
            if (isSelected) {
                colorScheme.primary.copy(alpha = 0.1f)
            } else {
                colorScheme.surface
            },
        ),
        border =
        if (isSelected) {
            BorderStroke(2.dp, colorScheme.primary)
        } else {
            null
        },
    ) {
        SelectionContainer {
            Column(modifier = Modifier.padding(if (isSelected) 12.dp else 8.dp).fillMaxWidth()) {
                DebugItemHeader(log = log, searchTerms = searchTerms, isSelected = isSelected, theme = colorScheme)
                DebugItemConnection(log = log, isSelected = isSelected)
                val messageAnnotatedString = rememberAnnotatedLogMessage(log, searchTerms)
                Text(
                    text = messageAnnotatedString,
                    style =
                    TextStyle(
                        fontSize = if (isSelected) 12.sp else 9.sp,
                        fontFamily = LocalMonospaceFontFamily.current,
                        color = colorScheme.onSurface,
                    ),
                )
                // Show decoded payload if available, with search highlighting
                if (!log.decodedPayload.isNullOrBlank()) {
                    DecodedPayloadBlock(
                        decodedPayload = log.decodedPayload,
                        isSelected = isSelected,
                        colorScheme = colorScheme,
                        searchTerms = searchTerms,
                        modifier = Modifier,
                    )
                }
            }
        }
    }
}

@Composable
private fun DebugItemHeader(log: UiMeshLog, searchTerms: List<Regex>, isSelected: Boolean, theme: ColorScheme) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(bottom = if (isSelected) 12.dp else 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        val typeAnnotatedString = rememberAnnotatedString(text = log.messageType, searchTerms = searchTerms)
        Text(
            text = typeAnnotatedString,
            modifier = Modifier.weight(1f),
            color = theme.onSurface,
            style =
            if (isSelected) {
                MaterialTheme.typography.bodyLargeEmphasized
            } else {
                MaterialTheme.typography.bodyMediumEmphasized
            },
        )
        // Sanitised exactly like the file export — this text gets pasted into public issue trackers just as often, so
        // it must not carry key material either. Marked sensitive so the OS does not surface it in a paste preview.
        val fullLogText = remember(log.logMessage, log.decodedPayload) { formatLogEntryForCopy(log) }
        CopyIconButton(valueToCopy = fullLogText, modifier = Modifier.padding(start = 8.dp), sensitive = true)
        val dateAnnotatedString = rememberAnnotatedString(text = log.formattedReceivedDate, searchTerms = searchTerms)
        Text(
            text = dateAnnotatedString,
            color = theme.onSurface,
            style =
            if (isSelected) {
                MaterialTheme.typography.bodyMediumEmphasized
            } else {
                MaterialTheme.typography.bodySmallEmphasized
            },
        )
    }
}

@Composable
private fun rememberAnnotatedString(text: String, searchTerms: List<Regex>): AnnotatedString {
    val theme = MaterialTheme.colorScheme
    val highlightStyle = SpanStyle(background = theme.primary.copy(alpha = 0.3f), color = theme.onSurface)

    return remember(text, searchTerms) {
        buildAnnotatedString {
            append(text)
            highlightMatches(text, searchTerms, highlightStyle)
        }
    }
}

/**
 * Compiles each search term once per query, so every log row shares the same patterns instead of compiling its own.
 * Blank terms are dropped: an empty pattern matches at every index.
 */
internal fun compileSearchTerms(searchText: String): List<Regex> =
    searchText.split(" ").filter { it.isNotEmpty() }.map { Regex(Regex.escape(it), RegexOption.IGNORE_CASE) }

private fun AnnotatedString.Builder.highlightMatches(text: String, searchTerms: List<Regex>, style: SpanStyle) {
    searchTerms.forEach { term ->
        term.findAll(text).forEach { match ->
            addStyle(style = style, start = match.range.first, end = match.range.last + 1)
        }
    }
}

@Composable
private fun rememberAnnotatedLogMessage(log: UiMeshLog, searchTerms: List<Regex>): AnnotatedString {
    val theme = MaterialTheme.colorScheme
    val style = SpanStyle(color = AnnotationColor, fontStyle = FontStyle.Italic)
    val highlightStyle = SpanStyle(background = theme.primary.copy(alpha = 0.3f), color = theme.onSurface)

    return remember(log.uuid, searchTerms) {
        buildAnnotatedString {
            append(log.logMessage)

            // Add node ID annotations
            REGEX_ANNOTATED_NODE_ID.findAll(log.logMessage).toList().reversed().forEach {
                addStyle(style = style, start = it.range.first, end = it.range.last + 1)
            }

            highlightMatches(log.logMessage, searchTerms, highlightStyle)
        }
    }
}

@Composable
fun DebugMenuActions(deleteLogs: () -> Unit, modifier: Modifier = Modifier) {
    IconButton(onClick = deleteLogs, modifier = modifier.padding(4.dp)) {
        Icon(imageVector = MeshtasticIcons.Delete, contentDescription = stringResource(Res.string.debug_clear))
    }
}

@Composable
private fun DecodedPayloadBlock(
    decodedPayload: String,
    isSelected: Boolean,
    colorScheme: ColorScheme,
    searchTerms: List<Regex> = emptyList(),
    modifier: Modifier = Modifier,
) {
    val commonTextStyle =
        TextStyle(
            fontSize =
            if (isSelected) {
                10.sp
            } else {
                8.sp
            },
            fontWeight = FontWeight.Bold,
            color = colorScheme.primaryText,
        )

    Column(modifier = modifier) {
        Text(
            text = stringResource(Res.string.debug_decoded_payload),
            style = commonTextStyle,
            modifier = Modifier.padding(top = 8.dp, bottom = 4.dp),
        )
        Text(text = "{", style = commonTextStyle, modifier = Modifier.padding(start = 8.dp, bottom = 2.dp))
        val annotatedPayload = rememberAnnotatedDecodedPayload(decodedPayload, searchTerms, colorScheme)
        Text(
            text = annotatedPayload,
            softWrap = true,
            style =
            TextStyle(
                fontSize = if (isSelected) 10.sp else 8.sp,
                fontFamily = LocalMonospaceFontFamily.current,
                color = colorScheme.onSurface.copy(alpha = 0.8f),
            ),
            modifier = Modifier.padding(start = 16.dp, bottom = 0.dp),
        )
        Text(text = "}", style = commonTextStyle, modifier = Modifier.padding(start = 8.dp, bottom = 4.dp))
    }
}

@Composable
private fun rememberAnnotatedDecodedPayload(
    decodedPayload: String,
    searchTerms: List<Regex>,
    colorScheme: ColorScheme,
): AnnotatedString {
    val highlightStyle = SpanStyle(background = colorScheme.primary.copy(alpha = 0.3f), color = colorScheme.onSurface)
    return remember(decodedPayload, searchTerms) {
        buildAnnotatedString {
            append(decodedPayload)
            highlightMatches(decodedPayload, searchTerms, highlightStyle)
        }
    }
}
