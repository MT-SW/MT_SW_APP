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
@file:Suppress("MagicNumber", "InjectDispatcher", "UnusedPrivateProperty")
@file:OptIn(ExperimentalCoroutinesApi::class)

package org.meshtastic.feature.node.health

import androidx.lifecycle.ViewModel
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.binding
import dev.zacsweers.metrox.viewmodel.ViewModelKey
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.transformLatest
import kotlinx.coroutines.withContext
import org.meshtastic.core.common.util.MetricFormatter
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.model.HeardHour
import org.meshtastic.core.model.NodePresence
import org.meshtastic.core.model.NodePresenceLogs
import org.meshtastic.core.model.NodePresenceState
import org.meshtastic.core.model.PresenceChange
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.model.effectiveModemPreset
import org.meshtastic.core.model.swapBatteryPolarity
import org.meshtastic.core.model.util.ON_DEMAND_PORT_NUM
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.RadioConfigRepository
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.core.repository.nodePresenceFlow
import org.meshtastic.core.ui.component.Quality
import org.meshtastic.core.ui.component.determineSignalQuality
import org.meshtastic.core.ui.util.toPosition
import org.meshtastic.core.ui.util.tr
import org.meshtastic.core.ui.viewmodel.stateInWhileSubscribed
import org.meshtastic.feature.node.domain.usecase.positionSnrByTime
import org.meshtastic.feature.node.metrics.CoverageTrack
import org.meshtastic.feature.node.metrics.buildNetworkCoverageKml
import org.meshtastic.proto.Config.LoRaConfig.ModemPreset
import org.meshtastic.proto.NeighborInfo
import org.meshtastic.proto.PortNum
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.TimeSource

/** A node that needs attention; [template] and [args] are turned into the sentence only when it is shown. */
data class AttentionItem(val nodeName: String, val template: String, val args: List<String> = emptyList()) {
    val reason: String
        @Suppress("SpreadOperator")
        get() = tr(template, *args.toTypedArray())
}

data class UptimeLeader(val nodeName: String, val uptimeSeconds: Int)

data class QuietNode(val nodeName: String, val hoursSilent: Long)

/** MT_SW: one change of a node's activity status (for the history in the exported summary). */
data class ActivityChange(val nodeName: String, val active: Boolean, val sinceMillis: Long)

data class PositionSender(val nodeName: String, val positionCount: Int)

data class SignalLeader(val nodeName: String, val snr: Float)

data class ClosestNode(val nodeName: String, val distanceMeters: Int)

data class DataVolumeLeader(val nodeName: String, val packetCount: Int)

data class ChannelMessageCount(val channelIndex: Int, val weekCount: Int, val todayCount: Int)

data class MessageSender(val nodeName: String, val count: Int)

/** One row of the exported node list: who, how strong, how full the battery, when last heard and how far from us. */
data class NodeRow(
    val nodeName: String,
    val snr: Float?,
    val batteryPercent: Int?,
    val lastHeardSeconds: Int,
    val distanceMeters: Int?,
)

/** A node with a valid position, for the position sketch in the exported summary. */
data class MapPoint(val nodeName: String, val latitude: Double, val longitude: Double, val isMe: Boolean)

data class NetworkSummaryUiState(
    val onlineCount: Int = 0,
    val totalCount: Int = 0,
    /** MT_SW: nodes whose activity status says someone is at the node / is away; the rest do not share a status. */
    val presenceActiveCount: Int = 0,
    val presenceAwayCount: Int = 0,
    /** The last changes of the activity statuses of the week, newest first. */
    val presenceHistory: List<ActivityChange> = emptyList(),
    val quietestNodes: List<QuietNode> = emptyList(),
    val averageBatteryLevel: Int? = null,
    val lowBatteryCount: Int = 0,
    val mainsPoweredCount: Int = 0,
    val topSignalNodes: List<SignalLeader> = emptyList(),
    val weakSignalCount: Int = 0,
    val averageNoiseFloor: Int? = null,
    val averageChannelUtilization: Float? = null,
    val maxChannelUtilization: Float? = null,
    val averageAirUtilTx: Float? = null,
    val totalPacketsTx: Int = 0,
    val totalPacketsRx: Int = 0,
    val totalDupes: Int = 0,
    val totalBad: Int = 0,
    val topRelayNodeName: String? = null,
    val topRelayCount: Int = 0,
    val neighborReportingCount: Int = 0,
    val averageNeighborCount: Double? = null,
    val uptimeLeaders: List<UptimeLeader> = emptyList(),
    val topPositionSenders: List<PositionSender> = emptyList(),
    val closestNodes: List<ClosestNode> = emptyList(),
    val topTelemetryVolumeSenders: List<DataVolumeLeader> = emptyList(),
    val topAllPacketVolumeSenders: List<DataVolumeLeader> = emptyList(),
    val channelMessageCounts: List<ChannelMessageCount> = emptyList(),
    val totalMessagesWeek: Int = 0,
    val totalMessagesToday: Int = 0,
    val topMessageSendersWeek: List<MessageSender> = emptyList(),
    val topMessageSendersToday: List<MessageSender> = emptyList(),
    val attentionItems: List<AttentionItem> = emptyList(),
    /** Nodes per battery verdict: good, fair, poor, very poor, no data. */
    val batteryDistribution: List<Int> = listOf(0, 0, 0, 0, 0),
    /** Nodes per signal verdict: good, fair, poor, very poor, no data. */
    val snrDistribution: List<Int> = listOf(0, 0, 0, 0, 0),
    /** Text messages per day over the last 7 days, oldest first; the last one is the last 24 hours. */
    val messagesPerDay: List<Int> = List(DAYS_IN_WEEK) { 0 },
    /** Nodes for the exported list, the most recently heard first. */
    val nodeRows: List<NodeRow> = emptyList(),
    /** Nodes with a valid position, for the exported position sketch. */
    val mapPoints: List<MapPoint> = emptyList(),
    /** MT_SW: the chosen period of the traffic and devices cards. */
    val period: NodeMetricRange = NodeMetricRange.WEEK,
    /** MT_SW: the traffic our radio heard in the period; null while the history is being read. */
    val traffic: TrafficStats? = null,
    /** MT_SW: who was around in the period; null while the history is being read. */
    val presence: PresenceStats? = null,
    /** Names of the nodes listed in [presence]. */
    val presenceNames: Map<Int, String> = emptyMap(),
    /** False until everything, the history too, has been read once; the screen shows a loading indicator meanwhile. */
    val isLoaded: Boolean = false,
)

const val DAYS_IN_WEEK = 7

private const val MILLIS_PER_MINUTE = 60_000L

private const val MAX_REPORT_NODES = 300
private const val MAX_REPORT_POINTS = 500

/** How long a read history is shown again without reading the log anew. */
private const val HISTORY_FRESH_MILLIS = 2 * MILLIS_PER_MINUTE

/** What the summary reads from the log: our traffic counters back to [sinceMillis] and every heard hour. */
internal class SummaryHistory(
    val ownNum: Int?,
    val sinceMillis: Long,
    val readAtMillis: Long,
    val readings: List<TrafficReading>,
    val heard: List<HeardHour>,
) {
    fun covers(ownNum: Int?, sinceMillis: Long): Boolean = this.ownNum == ownNum && this.sinceMillis <= sinceMillis
}

/**
 * Keeps the last summary while the app runs, so coming back to the screen shows it at once and refreshes it in the
 * background.
 */
@Inject
@SingleIn(AppScope::class)
class NetworkSummaryCache {
    internal var history: SummaryHistory? = null
    internal var state: NetworkSummaryUiState? = null
    internal var ownNum: Int? = null

    internal fun stateFor(nodeNum: Int?): NetworkSummaryUiState? = state?.takeIf { ownNum == nodeNum }
}

private class PeriodData(val period: NodeMetricRange, val traffic: TrafficStats?, val presence: PresenceStats?)

@ViewModelKey
@ContributesIntoMap(AppScope::class, binding<ViewModel>())
class NetworkSummaryViewModel(
    private val nodeRepository: NodeRepository,
    private val meshLogRepository: MeshLogRepository,
    private val uiPrefs: UiPrefs,
    private val radioConfigRepository: RadioConfigRepository,
    private val cache: NetworkSummaryCache,
) : ViewModel() {

    private val cached = cache.stateFor(nodeRepository.myNodeInfo.value?.myNodeNum)

    /** The preset the signal is rated with, the same as on the node list. */
    private val modemPreset = radioConfigRepository.localConfigFlow.map { it.lora?.effectiveModemPreset() }

    /**
     * The measured signal of every node's positions as KML (see buildNetworkCoverageKml), or null when nothing was
     * measured. Reads each node's stored position packets, so it is done on request, not with the summary.
     */
    suspend fun coverageKml(): ByteArray? = withContext(Dispatchers.Default) {
        val tracks =
            nodeRepository.nodeDBbyNum.value.values
                .filter { it.lastHeard != 0 }
                .mapNotNull { node ->
                    val packets = meshLogRepository.getMeshPacketsFrom(node.num, PortNum.POSITION_APP.value).first()
                    val snr = positionSnrByTime(packets)
                    if (snr.isEmpty()) return@mapNotNull null
                    CoverageTrack(
                        name = node.user.long_name.ifBlank { node.user.short_name },
                        positions = packets.mapNotNull { it.toPosition() },
                        snrByTime = snr,
                    )
                }
        if (tracks.isEmpty()) {
            null
        } else {
            buildNetworkCoverageKml(tracks, "SNR", modemPreset.first()).encodeToByteArray()
        }
    }

    private val periodFlow = MutableStateFlow(cached?.period ?: NodeMetricRange.WEEK)

    // Read for the connected radio and only as far back as the chosen period: weeks of logs are too much to read
    // again with every new packet, or on every return to the screen.
    private val historyFlow =
        combine(meshLogRepository.getMyNodeInfo().map { it?.my_node_num }, periodFlow) { ownNum, period ->
            ownNum to period.since(nowMillis)
        }
            .distinctUntilChanged { old, new -> old.first == new.first && new.second >= old.second }
            .transformLatest<Pair<Int?, Long>, SummaryHistory?> { (ownNum, since) ->
                val kept = cache.history?.takeIf { it.covers(ownNum, since) }
                emit(kept)
                if (kept == null || nowMillis - kept.readAtMillis > HISTORY_FRESH_MILLIS) {
                    emit(readHistory(ownNum, kept?.sinceMillis ?: since))
                }
            }

    private suspend fun readHistory(ownNum: Int?, since: Long): SummaryHistory {
        val began = TimeSource.Monotonic.markNow()
        return runCatching {
            SummaryHistory(
                ownNum = ownNum,
                sinceMillis = since,
                readAtMillis = nowMillis,
                readings = meshLogRepository.ownTrafficHistory(since),
                heard = meshLogRepository.getHeardHours(0L),
            )
                .also {
                    cache.history = it
                    Logger.i {
                        "Network summary: ${it.readings.size} traffic readings, ${it.heard.size} heard hours " +
                            "read in ${began.elapsedNow().inWholeMilliseconds} ms"
                    }
                }
        }
            .getOrElse {
                if (it is CancellationException) throw it
                Logger.w(it) { "Summary history could not be read" }
                // An empty history: the rest of the summary still shows instead of a spinner that never ends.
                SummaryHistory(ownNum, since, nowMillis, emptyList(), emptyList())
            }
    }

    private val periodDataFlow =
        combine(historyFlow, periodFlow) { history, period ->
            val now = nowMillis
            val since = period.since(now)
            // A history read for a shorter period says nothing about a longer one.
            val usable = history?.takeIf { it.covers(it.ownNum, since + HISTORY_FRESH_MILLIS) }
            PeriodData(
                period = period,
                traffic = usable?.let { trafficStats(it.readings, now, since) },
                presence = usable?.let { presenceStats(it.heard, it.ownNum, since, now) },
            )
        }
            .flowOn(Dispatchers.Default)

    fun setPeriod(period: NodeMetricRange) {
        periodFlow.value = period
    }

    private var loadedOnce = cached?.isLoaded == true

    val uiState: StateFlow<NetworkSummaryUiState> =
        combine(
            nodeRepository.getNodes(),
            // One read of the last 24 hours; telemetry, neighbours and positions are filtered out of it below.
            meshLogRepository.getAllLogsSinceSlim(nowMillis - HISTORY_WINDOW_MILLIS).calmed(),
            meshLogRepository
                .getLogsByPortNumSinceSlim(PortNum.TEXT_MESSAGE_APP.value, nowMillis - WEEK_WINDOW_MILLIS)
                .calmed(),
            meshLogRepository.getMyNodeInfo(),
            // MT_SW: the activity status the nodes share (port 354) and how long an "active" report holds.
            meshLogRepository.nodePresenceFlow(),
            uiPrefs.uiOptions,
            // MT_SW: the changes of the activity statuses over the week (port 354).
            meshLogRepository
                .getLogsByPortNumSince(ON_DEMAND_PORT_NUM, nowMillis - WEEK_WINDOW_MILLIS)
                .calmed()
                .map { NodePresenceLogs.history(it) },
            modemPreset.distinctUntilChanged(),
            periodDataFlow,
        ) { values ->
            @Suppress("UNCHECKED_CAST")
            val nodes = values[0] as List<org.meshtastic.core.model.Node>

            @Suppress("UNCHECKED_CAST")
            val allLogs = values[1] as List<org.meshtastic.core.model.MeshLog>

            @Suppress("UNCHECKED_CAST")
            val messageLogsWeek = values[2] as List<org.meshtastic.core.model.MeshLog>
            val myNodeInfo = values[3] as org.meshtastic.proto.MyNodeInfo?

            @Suppress("UNCHECKED_CAST")
            val presence = values[4] as Map<Int, NodePresence>

            @Suppress("UNCHECKED_CAST")
            val options = UiOptions(values[5] as Map<String, Int>)
            val presenceExpiryMillis =
                NodePresence.EXPIRY_STEPS_MINUTES[
                    options[UiOptions.PRESENCE_EXPIRY].coerceIn(0, NodePresence.EXPIRY_STEPS_MINUTES.lastIndex),
                ] * MILLIS_PER_MINUTE

            @Suppress("UNCHECKED_CAST")
            val presenceChanges = values[6] as List<PresenceChange>
            val preset = values[7] as ModemPreset?
            val periodData = values[8] as PeriodData
            val presenceNow = nowMillis
            val presenceStates = nodes.mapNotNull { node ->
                presence[node.num]?.effective(presenceNow, node.lastHeard, presenceExpiryMillis)
            }
            val telemetryLogs = allLogs.filter { it.portNum == PortNum.TELEMETRY_APP.value }
            // Newest first: only each node's latest report counts below.
            val neighborLogs = allLogs.filter { it.portNum == PortNum.NEIGHBORINFO_APP.value }.asReversed()
            val positionLogs = allLogs.filter { it.portNum == PortNum.POSITION_APP.value }

            val myNodeNum = myNodeInfo?.my_node_num
            fun remapLocal(num: Int): Int = if (myNodeNum != null && num == 0) myNodeNum else num

            val nameByNum = nodes.associate { it.num to it.user.long_name.ifBlank { it.user.short_name } }
            val history = telemetryLogs.mapNotNull {
                it.toHistoryEntry()?.let { entry -> entry.copy(num = remapLocal(entry.num)) }
            }
            val historyByNode = history.groupBy { it.num }
            val latestPerNode = historyByNode.mapValues { (_, entries) -> entries.maxByOrNull { it.timestamp } }

            // Nodes whose powered/battery indication is swapped (monitor wired backwards) show the other way round.
            val batteryInverted = uiPrefs.batteryInverted.value
            val shownBattery: (org.meshtastic.core.model.Node) -> Int? = { node ->
                val level = node.deviceMetrics.battery_level
                if (node.num in batteryInverted) swapBatteryPolarity(level, node.deviceMetrics.voltage) else level
            }
            val batteryLevels = nodes.mapNotNull(shownBattery)
            val lowBatteryNodes = nodes.filter { (shownBattery(it) ?: 100) < LOW_BATTERY_THRESHOLD }
            val mainsPowered = nodes.count { (shownBattery(it) ?: 0) > MAINS_POWERED_THRESHOLD }

            val snrByNode = nodes.filter { it.directSnr != null }
            val topSignalNodes =
                snrByNode
                    .sortedByDescending { it.snr }
                    .take(TOP_LIST_COUNT)
                    .map { SignalLeader(nameByNum[it.num] ?: "?", it.snr) }
            // Weak is what the node list shows below "fair" for this preset.
            val weakSignalNodes = snrByNode.filter { determineSignalQuality(it.snr, preset) <= Quality.BAD }

            // Noise floors shown with each node's LNA gain correction (display-only). Local logs may carry node 0
            // (see remapLocal).
            val lnaGains = uiPrefs.lnaGains.value
            val noiseFloors = latestPerNode.mapNotNull { (num, entry) ->
                entry?.noiseFloor?.let { it - (lnaGains[remapLocal(num)] ?: 0) }
            }
            val channelUtils = latestPerNode.values.mapNotNull { it?.channelUtilization }
            val airUtils = latestPerNode.values.mapNotNull { it?.airUtilTx }

            val totalTx = latestPerNode.values.sumOf { it?.packetsTx ?: 0 }
            val totalRx = latestPerNode.values.sumOf { it?.packetsRx ?: 0 }
            val totalDupes = latestPerNode.values.sumOf { it?.rxDupe ?: 0 }
            val totalBad = latestPerNode.values.sumOf { it?.packetsRxBad ?: 0 }
            val topRelay =
                latestPerNode.entries.filter { (it.value?.txRelay ?: 0) > 0 }.maxByOrNull { it.value?.txRelay ?: 0 }

            val neighborCounts =
                neighborLogs
                    .distinctBy { it.fromNum }
                    .mapNotNull { log ->
                        val payload = log.fromRadio.packet?.decoded?.payload ?: return@mapNotNull null
                        val info =
                            runCatching { NeighborInfo.ADAPTER.decode(payload) }.getOrNull()
                                ?: return@mapNotNull null
                        info.neighbors.size
                    }

            val uptimeLeaders =
                historyByNode
                    .mapNotNull { (num, entries) ->
                        // Pick the most recent entry that actually reports uptime (only local_stats packets do),
                        // not just this node's overall-latest telemetry packet — that could be a device_metrics or
                        // environment_metrics packet with no uptime field, wrongly excluding a long-running node.
                        entries
                            .filter { it.uptimeSeconds != null }
                            .maxByOrNull { it.timestamp }
                            ?.uptimeSeconds
                            ?.let { uptime -> num to uptime }
                    }
                    .sortedByDescending { it.second }
                    .take(TOP_LIST_COUNT)
                    .map { (num, uptime) -> UptimeLeader(nameByNum[num] ?: "?", uptime) }

            val quietestNodes =
                nodes
                    .filter { it.lastHeard != 0 }
                    .sortedBy { it.lastHeard }
                    .take(TOP_LIST_COUNT)
                    .map { node ->
                        val hours = ((nowMillis / MILLIS_PER_SEC) - node.lastHeard) / SECONDS_PER_HOUR
                        QuietNode(nameByNum[node.num] ?: "?", hours)
                    }

            val topPositionSenders =
                positionLogs
                    .map { remapLocal(it.fromNum) }
                    .filter { myNodeNum == null || it != myNodeNum }
                    .groupingBy { it }
                    .eachCount()
                    .entries
                    .sortedByDescending { it.value }
                    .take(TOP_LIST_COUNT)
                    .map { (num, count) -> PositionSender(nameByNum[num] ?: "?", count) }

            val myNode = nodes.firstOrNull { it.num == myNodeNum }
            val closestNodes =
                myNode
                    ?.let { me ->
                        nodes
                            .filter { it.num != me.num }
                            .mapNotNull { other -> me.distance(other)?.let { other to it } }
                            .sortedBy { it.second }
                            .take(TOP_LIST_COUNT)
                            .map { (node, distance) -> ClosestNode(nameByNum[node.num] ?: "?", distance) }
                    }
                    .orEmpty()

            // "Own data" leaderboards: telemetry-only volume, and every packet type combined.
            val topTelemetryVolumeSenders =
                history
                    .filter { myNodeNum == null || it.num != myNodeNum }
                    .groupingBy { it.num }
                    .eachCount()
                    .entries
                    .sortedByDescending { it.value }
                    .take(TOP_LIST_COUNT)
                    .map { (num, count) -> DataVolumeLeader(nameByNum[num] ?: "?", count) }
            val topAllPacketVolumeSenders =
                allLogs
                    .map { remapLocal(it.fromNum) }
                    // The locally-connected device logs a lot of internal phone↔radio traffic (link-status
                    // heartbeats, etc.) that isn't comparable to real mesh transmission volume from other nodes
                    // — excluded entirely from this ranking rather than trying to filter out every such port type.
                    .filter { myNodeNum == null || it != myNodeNum }
                    .groupingBy { it }
                    .eachCount()
                    .entries
                    .sortedByDescending { it.value }
                    .take(TOP_LIST_COUNT)
                    .map { (num, count) -> DataVolumeLeader(nameByNum[num] ?: "?", count) }

            // Messages: "today" is the last 24h, a subset of the already-fetched 7-day window.
            val todayCutoff = nowMillis - HISTORY_WINDOW_MILLIS
            val messageLogsToday = messageLogsWeek.filter { it.received_date >= todayCutoff }

            val channelMessageCounts =
                messageLogsWeek
                    .mapNotNull { it.meshPacket?.channel }
                    .groupingBy { it }
                    .eachCount()
                    .keys
                    .sorted()
                    .map { channelIndex ->
                        val week = messageLogsWeek.count { it.meshPacket?.channel == channelIndex }
                        val today = messageLogsToday.count { it.meshPacket?.channel == channelIndex }
                        ChannelMessageCount(channelIndex, week, today)
                    }

            val topMessageSendersWeek =
                messageLogsWeek
                    .map { remapLocal(it.fromNum) }
                    .groupingBy { it }
                    .eachCount()
                    .entries
                    .sortedByDescending { it.value }
                    .take(TOP_LIST_COUNT)
                    .map { (num, count) -> MessageSender(nameByNum[num] ?: "?", count) }
            val topMessageSendersToday =
                messageLogsToday
                    .map { remapLocal(it.fromNum) }
                    .groupingBy { it }
                    .eachCount()
                    .entries
                    .sortedByDescending { it.value }
                    .take(TOP_LIST_COUNT)
                    .map { (num, count) -> MessageSender(nameByNum[num] ?: "?", count) }

            val nodeRows =
                nodes
                    .sortedByDescending { it.lastHeard }
                    .take(MAX_REPORT_NODES)
                    .map { node ->
                        NodeRow(
                            nodeName = nameByNum[node.num] ?: "?",
                            snr = node.directSnr,
                            batteryPercent = shownBattery(node),
                            lastHeardSeconds = node.lastHeard,
                            distanceMeters = myNode?.takeIf { it.num != node.num }?.distance(node),
                        )
                    }
            val mapPoints =
                nodes
                    .filter { it.validPosition != null }
                    .take(MAX_REPORT_POINTS)
                    .map { MapPoint(nameByNum[it.num] ?: "?", it.latitude, it.longitude, it.num == myNodeNum) }

            val attentionItems = buildList {
                lowBatteryNodes.forEach {
                    add(
                        AttentionItem(
                            nameByNum[it.num] ?: "?",
                            "Bateria %1\$s%",
                            listOf(shownBattery(it).toString()),
                        ),
                    )
                }
                weakSignalNodes.forEach {
                    add(
                        AttentionItem(
                            nameByNum[it.num] ?: "?",
                            "Słaby sygnał: %1\$s",
                            listOf(MetricFormatter.snr(it.snr)),
                        ),
                    )
                }
                latestPerNode.entries
                    .filter { (it.value?.channelUtilization ?: 0f) > HIGH_CHANNEL_UTIL_THRESHOLD }
                    .forEach { (num, entry) ->
                        add(
                            AttentionItem(
                                nameByNum[num] ?: "?",
                                "Wysokie zajęcie kanału: %1\$s",
                                listOf(MetricFormatter.percent(entry?.channelUtilization ?: 0f)),
                            ),
                        )
                    }
            }

            // The fifth number is the nodes with no reading at all, so every bar adds up to all nodes.
            val batteryRated =
                bucketize(batteryLevels.map { it.toFloat() }, BATTERY_GOOD, BATTERY_MEDIUM, BATTERY_BAD)
            val batteryDistribution = batteryRated + (nodes.size - batteryRated.sum()).coerceAtLeast(0)
            val snrRated = snrBuckets(snrByNode.map { it.snr }, preset)
            val snrDistribution = snrRated + (nodes.size - snrRated.sum()).coerceAtLeast(0)
            val messagesPerDay =
                (DAYS_IN_WEEK - 1 downTo 0).map { daysAgo ->
                    messageLogsWeek.count {
                        ((nowMillis - it.received_date) / HISTORY_WINDOW_MILLIS).toInt() == daysAgo
                    }
                }

            loadedOnce = loadedOnce || periodData.traffic != null
            NetworkSummaryUiState(
                isLoaded = loadedOnce,
                period = periodData.period,
                traffic = periodData.traffic,
                presence = periodData.presence,
                presenceNames =
                periodData.presence
                    ?.let { it.regulars + it.visitors }
                    ?.associate {
                        it.nodeNum to (nameByNum[it.nodeNum] ?: "!${it.nodeNum.toUInt().toString(16)}")
                    }
                    .orEmpty(),
                presenceActiveCount = presenceStates.count { it == NodePresenceState.ONLINE },
                presenceAwayCount = presenceStates.count { it == NodePresenceState.OFFLINE },
                presenceHistory =
                presenceChanges.take(PRESENCE_HISTORY_LIMIT).map {
                    ActivityChange(
                        nodeName = nameByNum[it.nodeNum] ?: "?",
                        active = it.state == NodePresenceState.ONLINE,
                        sinceMillis = it.sinceMillis,
                    )
                },
                onlineCount = nodes.count { it.isOnline },
                totalCount = nodes.size,
                quietestNodes = quietestNodes,
                averageBatteryLevel = if (batteryLevels.isEmpty()) null else batteryLevels.average().toInt(),
                lowBatteryCount = lowBatteryNodes.size,
                mainsPoweredCount = mainsPowered,
                topSignalNodes = topSignalNodes,
                weakSignalCount = weakSignalNodes.size,
                averageNoiseFloor = if (noiseFloors.isEmpty()) null else noiseFloors.average().toInt(),
                averageChannelUtilization = if (channelUtils.isEmpty()) null else channelUtils.average().toFloat(),
                maxChannelUtilization = channelUtils.maxOrNull(),
                averageAirUtilTx = if (airUtils.isEmpty()) null else airUtils.average().toFloat(),
                totalPacketsTx = totalTx,
                totalPacketsRx = totalRx,
                totalDupes = totalDupes,
                totalBad = totalBad,
                topRelayNodeName = topRelay?.key?.let { nameByNum[it] },
                topRelayCount = topRelay?.value?.txRelay ?: 0,
                neighborReportingCount = neighborCounts.size,
                averageNeighborCount = if (neighborCounts.isEmpty()) null else neighborCounts.average(),
                uptimeLeaders = uptimeLeaders,
                topPositionSenders = topPositionSenders,
                closestNodes = closestNodes,
                topTelemetryVolumeSenders = topTelemetryVolumeSenders,
                topAllPacketVolumeSenders = topAllPacketVolumeSenders,
                channelMessageCounts = channelMessageCounts,
                totalMessagesWeek = messageLogsWeek.size,
                totalMessagesToday = messageLogsToday.size,
                topMessageSendersWeek = topMessageSendersWeek,
                topMessageSendersToday = topMessageSendersToday,
                attentionItems = attentionItems,
                nodeRows = nodeRows,
                mapPoints = mapPoints,
                batteryDistribution = batteryDistribution,
                snrDistribution = snrDistribution,
                messagesPerDay = messagesPerDay,
            )
        }
            // The calculations are heavy; never on the main thread.
            .flowOn(Dispatchers.Default)
            .onEach {
                // Only a complete state is kept: one with sections still being read would show them empty again.
                if (it.isLoaded && it.traffic != null) {
                    cache.state = it
                    cache.ownNum = nodeRepository.myNodeInfo.value?.myNodeNum
                }
            }
            .catch { Logger.e(it) { "Network summary failed" } }
            .stateInWhileSubscribed(initialValue = cached ?: NetworkSummaryUiState())

    fun setTrafficUnit(unit: Int) {
        uiPrefs.setUiOption(UiOptions.TRAFFIC_UNIT, unit)
    }

    /** Counts values per verdict: at or above [good], [medium], [bad], or below all three. */
    private fun bucketize(values: List<Float>, good: Float, medium: Float, bad: Float): List<Int> = listOf(
        values.count { it >= good },
        values.count { it >= medium && it < good },
        values.count { it >= bad && it < medium },
        values.count { it < bad },
    )

    companion object {
        private const val BATTERY_GOOD = 50f
        private const val BATTERY_MEDIUM = 20f
        private const val BATTERY_BAD = 5f
        private const val HISTORY_WINDOW_MILLIS = 24 * 60 * 60 * 1000L
        private const val WEEK_WINDOW_MILLIS = 7 * 24 * 60 * 60 * 1000L
        private const val PRESENCE_HISTORY_LIMIT = 300
        private const val LOW_BATTERY_THRESHOLD = 20
        private const val MAINS_POWERED_THRESHOLD = 100
        private const val HIGH_CHANNEL_UTIL_THRESHOLD = 25f
        private const val TOP_LIST_COUNT = 3
        private const val MILLIS_PER_SEC = 1000L
        private const val SECONDS_PER_HOUR = 3600L
    }
}

/** How many [values] the node list would rate good, fair, bad and none on [preset], in this order. */
internal fun snrBuckets(values: List<Float>, preset: ModemPreset?): List<Int> {
    val rated = values.groupingBy { determineSignalQuality(it, preset) }.eachCount()
    return listOf(Quality.GOOD, Quality.FAIR, Quality.BAD, Quality.NONE).map { rated[it] ?: 0 }
}
