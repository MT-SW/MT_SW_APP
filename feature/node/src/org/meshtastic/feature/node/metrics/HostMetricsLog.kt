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
@file:Suppress("MagicNumber", "LongMethod")

package org.meshtastic.feature.node.metrics

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.util.DateFormatter
import org.meshtastic.core.common.util.MetricFormatter
import org.meshtastic.core.common.util.formatByteSize
import org.meshtastic.core.common.util.formatString
import org.meshtastic.core.model.TelemetryType
import org.meshtastic.core.model.effectiveLongName
import org.meshtastic.core.model.util.LocalStatsExtended
import org.meshtastic.core.model.util.TimeConstants.MS_PER_SEC
import org.meshtastic.core.model.util.decodeLocalStatsExtended
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.delete
import org.meshtastic.core.resources.disk_free_indexed
import org.meshtastic.core.resources.formatDuration
import org.meshtastic.core.resources.free_memory
import org.meshtastic.core.resources.host_metrics_log
import org.meshtastic.core.resources.load_indexed
import org.meshtastic.core.resources.local_stats_cpu
import org.meshtastic.core.resources.local_stats_flash
import org.meshtastic.core.resources.local_stats_heap
import org.meshtastic.core.resources.local_stats_psram
import org.meshtastic.core.resources.uptime
import org.meshtastic.core.resources.user_string
import org.meshtastic.core.ui.component.Card
import org.meshtastic.core.ui.component.DropdownMenu
import org.meshtastic.core.ui.component.LocalFloatingBarInset
import org.meshtastic.core.ui.component.ProgressLine
import org.meshtastic.core.ui.component.ScrollbarLazyColumn
import org.meshtastic.core.ui.theme.GraphColors
import org.meshtastic.core.ui.util.rememberSaveFileLauncher
import org.meshtastic.feature.node.domain.usecase.NodeLogSource
import org.meshtastic.proto.Telemetry

/**
 * Full-screen host metrics log with chart and card list, built on [BaseMetricScreen]. Shows load averages and free
 * memory over time with time-frame filtering, chart expand/collapse, and card-to-chart synchronisation.
 */
@Suppress("LongMethod")
@Composable
fun HostMetricsLogScreen(viewModel: MetricsViewModel, onNavigateUp: () -> Unit, modifier: Modifier = Modifier) {
    // Only the kinds of data this screen shows are read in full (the rest as the newest entries).
    remember(viewModel) { viewModel.useSources(setOf(NodeLogSource.TELEMETRY)) }
    val state by viewModel.state.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val timeFrame by viewModel.timeFrame.collectAsStateWithLifecycle()
    val availableTimeFrames by viewModel.availableTimeFrames.collectAsStateWithLifecycle()

    val threshold = timeFrame.timeThreshold()
    val filteredData =
        remember(state.hostMetrics, threshold) { state.hostMetrics.filter { it.time.toLong() >= threshold } }
    val exportLauncher = rememberSaveFileLauncher { uri -> viewModel.saveHostMetricsCSV(uri, filteredData) }

    BaseMetricScreen(
        isLoading = isLoading,
        onNavigateUp = onNavigateUp,
        modifier = modifier,
        telemetryType = TelemetryType.HOST,
        titleRes = Res.string.host_metrics_log,
        nodeName = state.node?.effectiveLongName.orEmpty(),
        data = filteredData,
        timeProvider = { it.time.toDouble() },
        infoData = HOST_METRICS_INFO_DATA,
        onRequestTelemetry = { viewModel.requestTelemetry(TelemetryType.HOST) },
        onExportCsv = { format -> exportLauncher(viewModel.exportAs(format, "host_metrics"), format.mime) },
        controlPart = {
            TimeFrameSelector(
                selectedTimeFrame = timeFrame,
                availableTimeFrames = availableTimeFrames,
                onTimeFrameSelected = viewModel::setTimeFrame,
                isTelemetryCut = state.isTelemetryCut,
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        },
        chartPart = { chartModifier, selectedX, vicoScrollState, onPointSelected ->
            HostMetricsChart(
                modifier = chartModifier,
                data = filteredData.reversed(),
                vicoScrollState = vicoScrollState,
                selectedX = selectedX,
                onPointSelected = onPointSelected,
            )
        },
        listPart = { listModifier, selectedX, lazyListState, onCardClick ->
            // fw+ sends local_stats (heap) and local_stats_extended (CPU/flash/PSRAM) as separate packets in the
            // same telemetry cycle, sharing the same second-resolution `time` — group them into one card.
            val groupedData = remember(filteredData) { filteredData.groupBy { it.time }.values.toList() }
            ScrollbarLazyColumn(
                modifier = listModifier.fillMaxSize(),
                state = lazyListState,
                contentPadding = PaddingValues(bottom = LocalFloatingBarInset.current),
            ) {
                itemsIndexed(groupedData, key = { index, group -> "${group.first().time}_$index" }) { _, group ->
                    HostMetricsCard(
                        telemetryGroup = group,
                        isSelected = group.first().time.toDouble() == selectedX,
                        onClick = { onCardClick(group.first().time.toDouble()) },
                        onDelete = { group.forEach(viewModel::deleteTelemetry) },
                    )
                }
            }
        },
    )
}

/** A selectable card summarising a single host metrics telemetry snapshot. */
@Composable
internal fun HostMetricsCard(
    telemetryGroup: List<Telemetry>,
    isSelected: Boolean,
    onClick: () -> Unit,
    onDelete: () -> Unit,
) {
    val hostMetrics = telemetryGroup.firstNotNullOfOrNull { it.host_metrics }
    val localStatsExtended = telemetryGroup.firstNotNullOfOrNull { it.decodeLocalStatsExtended() }
    val localStats = telemetryGroup.firstNotNullOfOrNull { it.local_stats }
    val heapFreeBytes = localStats?.heap_free_bytes
    val heapTotalBytes = localStats?.heap_total_bytes
    val time = DateFormatter.formatDateTime(telemetryGroup.first().time.toLong() * MS_PER_SEC)
    var expanded by remember { mutableStateOf(false) }

    Box {
        Card(
            modifier =
            Modifier.fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp)
                .clip(CardDefaults.shape)
                .combinedClickable(
                    onClick = onClick,
                    onLongClick = { expanded = true },
                    onLongClickLabel = stringResource(Res.string.delete),
                )
                .semantics { selected = isSelected },
            border = if (isSelected) BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null,
            colors =
            CardDefaults.cardColors(
                containerColor =
                if (isSelected) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.surfaceVariant
                },
            ),
        ) {
            HostMetricsCardContent(
                time = time,
                hostMetrics = hostMetrics,
                localStatsExtended = localStatsExtended,
                heapFreeBytes = heapFreeBytes,
                heapTotalBytes = heapTotalBytes,
            )
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }, matchAnchorWidth = false) {
            DeleteItem {
                onDelete()
                expanded = false
            }
        }
    }
}

/** Card body showing timestamp, load averages with progress bars, memory, disk, and uptime. */
@Composable
internal fun HostMetricsCardContent(
    time: String,
    hostMetrics: org.meshtastic.proto.HostMetrics?,
    localStatsExtended: LocalStatsExtended? = null,
    heapFreeBytes: Int? = null,
    heapTotalBytes: Int? = null,
) {
    Column(modifier = Modifier.padding(12.dp)) {
        Text(text = time, style = MaterialTheme.typography.titleMediumEmphasized)
        Spacer(modifier = Modifier.height(8.dp))

        hostMetrics?.uptime_seconds?.let {
            LogLine(label = stringResource(Res.string.uptime), value = formatDuration(it.toLong()))
        }
        hostMetrics?.freemem_bytes?.let {
            LogLine(label = stringResource(Res.string.free_memory), value = formatByteSize(it))
        }

        // Disk free rows
        hostMetrics?.diskfree1_bytes?.let {
            LogLine(label = stringResource(Res.string.disk_free_indexed, 1), value = formatByteSize(it))
        }
        hostMetrics?.diskfree2_bytes?.let {
            LogLine(label = stringResource(Res.string.disk_free_indexed, 2), value = formatByteSize(it))
        }
        hostMetrics?.diskfree3_bytes?.let {
            LogLine(label = stringResource(Res.string.disk_free_indexed, 3), value = formatByteSize(it))
        }

        // Load averages with coloured indicators and progress bars
        hostMetrics?.load1?.let {
            LoadRow(label = stringResource(Res.string.load_indexed, 1), value = it, color = GraphColors.Blue)
        }
        hostMetrics?.load5?.let {
            LoadRow(label = stringResource(Res.string.load_indexed, 5), value = it, color = GraphColors.Green)
        }
        hostMetrics?.load15?.let {
            LoadRow(label = stringResource(Res.string.load_indexed, 15), value = it, color = GraphColors.Orange)
        }

        if (heapTotalBytes != null && heapTotalBytes > 0) {
            Spacer(modifier = Modifier.height(4.dp))
            LogLine(
                label = stringResource(Res.string.local_stats_heap),
                value =
                "${formatByteSize(
                    (heapTotalBytes - (heapFreeBytes ?: 0)).coerceAtLeast(0).toLong(),
                )} / ${formatByteSize(
                    heapTotalBytes.toLong(),
                )} (${MetricFormatter.usedPercent(
                    (heapTotalBytes - (heapFreeBytes ?: 0)).toLong(),
                    heapTotalBytes.toLong(),
                )})",
            )
        }

        localStatsExtended?.let { ext ->
            Spacer(modifier = Modifier.height(4.dp))
            LogLine(label = stringResource(Res.string.local_stats_cpu), value = "${ext.cpuUsagePercent}%")
            if (ext.flashTotalBytes > 0) {
                LogLine(
                    label = stringResource(Res.string.local_stats_flash),
                    value =
                    "${formatByteSize(
                        ext.flashUsedBytes.toLong(),
                    )} / ${formatByteSize(
                        ext.flashTotalBytes.toLong(),
                    )} (${MetricFormatter.usedPercent(ext.flashUsedBytes.toLong(), ext.flashTotalBytes.toLong())})",
                )
            }
            if (ext.memoryPsramTotal > 0) {
                LogLine(
                    label = stringResource(Res.string.local_stats_psram),
                    value =
                    "${formatByteSize(
                        (ext.memoryPsramTotal - ext.memoryPsramFree).coerceAtLeast(0).toLong(),
                    )} / ${formatByteSize(
                        ext.memoryPsramTotal.toLong(),
                    )} (${MetricFormatter.usedPercent(
                        (ext.memoryPsramTotal - ext.memoryPsramFree).toLong(),
                        ext.memoryPsramTotal.toLong(),
                    )})",
                )
            }
        }

        hostMetrics?.user_string?.let {
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = stringResource(Res.string.user_string), style = MaterialTheme.typography.bodyMedium)
            Text(text = it, style = MaterialTheme.typography.bodySmall)
        }
    }
}

/** Loads arrive in 1/100ths. */
private const val LOAD_SCALE = 100f

/** A load average row. Hosts don't report how many cores they have, so the bar is full at 1.00 on any of them. */
@Composable
private fun LoadRow(label: String, value: Int, color: androidx.compose.ui.graphics.Color) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
        MetricIndicator(color)
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = formatString("%s: %.2f", label, value / LOAD_SCALE),
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.weight(1f),
        )
    }
    ProgressLine(
        progress = (value / LOAD_SCALE).coerceIn(0f, 1f),
        modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp),
        color = color,
    )
}

@Composable
fun LogLine(modifier: Modifier = Modifier, label: String, value: String) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(text = label)
        Text(text = value)
    }
}
