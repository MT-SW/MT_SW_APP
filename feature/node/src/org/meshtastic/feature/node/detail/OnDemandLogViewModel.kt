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
@file:Suppress(
    "SuspendFunSwallowedCancellation",
    "TooManyFunctions",
    "UnsafeCallOnNullableType",
    "UnusedPrivateProperty",
)

package org.meshtastic.feature.node.detail

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Assisted
import dev.zacsweers.metro.AssistedFactory
import dev.zacsweers.metro.AssistedInject
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metrox.viewmodel.ManualViewModelAssistedFactory
import dev.zacsweers.metrox.viewmodel.ManualViewModelAssistedFactoryKey
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withTimeoutOrNull
import org.meshtastic.core.domain.usecase.settings.SnifferControlUseCase
import org.meshtastic.core.model.MeshLog
import org.meshtastic.core.model.util.ON_DEMAND_PORT_NUM
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.core.repository.NodeManager
import org.meshtastic.core.ui.viewmodel.safeLaunch
import org.meshtastic.core.ui.viewmodel.stateInWhileSubscribed
import org.meshtastic.proto.AirActivityEntry
import org.meshtastic.proto.ExchangeEntry
import org.meshtastic.proto.FwPlusVersion
import org.meshtastic.proto.LanStats
import org.meshtastic.proto.NodeEntry
import org.meshtastic.proto.NodeStats
import org.meshtastic.proto.OnDemand
import org.meshtastic.proto.OnDemandResponse
import org.meshtastic.proto.OnDemandType
import org.meshtastic.proto.Ping
import org.meshtastic.proto.PortCounterEntry
import org.meshtastic.proto.Presence
import org.meshtastic.proto.RoutingErrorEntry
import kotlin.concurrent.Volatile
import kotlin.time.Clock
import kotlin.time.Duration.Companion.seconds

/** UI state for the OnDemand diagnostics screen — one field per query type. */
data class OnDemandLogUiState(
    val nodeStats: NodeStats? = null,
    val pingResult: Ping? = null,
    val pingRoundTripMs: Long? = null,
    val pingAckResult: Ping? = null,
    val pingAckRoundTripMs: Long? = null,
    val nodesOnline: List<NodeEntry> = emptyList(),
    val routingErrors: List<RoutingErrorEntry> = emptyList(),
    val portCounterHistory: List<PortCounterEntry> = emptyList(),
    val airActivityHistory: List<AirActivityEntry> = emptyList(),
    val exchangeLog: List<ExchangeEntry> = emptyList(),
    val rxAvgTimeHistory: List<Int> = emptyList(),
    val rxPacketHistory: List<Int> = emptyList(),
    val fwPlusVersion: FwPlusVersion? = null,
    val lanStats: LanStats? = null,
    val presence: Presence? = null,
    val receivedAt: Map<OnDemandType, Long> = emptyMap(),
)

/**
 * ViewModel for the OnDemand diagnostics screen. Reads every response type live from [MeshLog] on port port 354
 * (ON_DEMAND_PORT_NUM; no PortNum constant exists for it, see PrivatePortNum.kt) — nothing new is persisted, matching
 * the app's Network Health/Traceroute precedent.
 *
 * Nodes Online arrives split across several packets ([OnDemand.packet_index]/[OnDemand.packet_total]);
 * [decodeNodesOnline] merges the newest copy received for each index. Best-effort — not yet verified against real
 * multi-segment traffic.
 *
 * Ping/Ping-Ack round-trip time is measured client-side: [requestPing]/[requestPingAck] stamp the tap time, and
 * [updateRoundTrip] attributes the next newer matching response's [MeshLog.received_date] to it once. Not request-id
 * correlated (OnDemand responses don't carry one) — acceptable for a manually-tapped diagnostics screen with one
 * request in flight at a time.
 */
@AssistedInject
class OnDemandLogViewModel(
    @Assisted private val destNum: Int,
    private val nodeRequestActions: NodeRequestActions,
    private val meshLogRepository: MeshLogRepository,
    private val nodeManager: NodeManager,
) : ViewModel() {
    @AssistedFactory
    @ManualViewModelAssistedFactoryKey
    @ContributesIntoMap(AppScope::class)
    fun interface Factory : ManualViewModelAssistedFactory {
        fun create(destNum: Int): OnDemandLogViewModel
    }

    private val longName: String
        get() = nodeManager.nodeDBbyNodeNum[destNum]?.user?.long_name.orEmpty()

    @Volatile private var pingSentAtMillis: Long? = null

    @Volatile private var pingAckSentAtMillis: Long? = null

    @Volatile private var lastPingRoundTripMs: Long? = null

    @Volatile private var lastPingAckRoundTripMs: Long? = null

    @Volatile private var lastAttributedPingReceivedDate: Long = 0L

    @Volatile private var lastAttributedPingAckReceivedDate: Long = 0L

    val uiState: StateFlow<OnDemandLogUiState> =
        meshLogRepository
            .getLogsFrom(destNum, ON_DEMAND_PORT_NUM)
            .map(::decodeState)
            .stateInWhileSubscribed(initialValue = OnDemandLogUiState())

    private fun decodeState(logs: List<MeshLog>): OnDemandLogUiState {
        val decoded = logs.mapNotNull { log ->
            log.fromRadio.packet
                ?.decoded
                ?.payload
                ?.let { payload -> runCatching { OnDemand.ADAPTER.decode(payload) }.getOrNull() }
                ?.let { it to log.received_date }
        }

        fun <T> latest(vararg types: OnDemandType, extract: (OnDemandResponse) -> T?): T? = decoded
            .filter { (od, _) -> od.response?.response_type in types }
            .maxByOrNull { it.second }
            ?.first
            ?.response
            ?.let(extract)

        return OnDemandLogUiState(
            nodeStats = latest(OnDemandType.RESPONSE_NODE_STATS) { it.node_stats },
            pingResult = latest(OnDemandType.RESPONSE_PING) { it.ping },
            pingRoundTripMs =
            updateRoundTrip(
                decoded = decoded,
                type = OnDemandType.RESPONSE_PING,
                sentAt = pingSentAtMillis,
                clearSentAt = { pingSentAtMillis = null },
                lastAttributed = lastAttributedPingReceivedDate,
                setLastAttributed = { lastAttributedPingReceivedDate = it },
                lastResult = lastPingRoundTripMs,
                setLastResult = { lastPingRoundTripMs = it },
            ),
            pingAckResult = latest(OnDemandType.RESPONSE_PING_ACK) { it.ping },
            pingAckRoundTripMs =
            updateRoundTrip(
                decoded = decoded,
                type = OnDemandType.RESPONSE_PING_ACK,
                sentAt = pingAckSentAtMillis,
                clearSentAt = { pingAckSentAtMillis = null },
                lastAttributed = lastAttributedPingAckReceivedDate,
                setLastAttributed = { lastAttributedPingAckReceivedDate = it },
                lastResult = lastPingAckRoundTripMs,
                setLastResult = { lastPingAckRoundTripMs = it },
            ),
            nodesOnline = decodeNodesOnline(decoded),
            routingErrors =
            latest(OnDemandType.RESPONSE_ROUTING_ERRORS) { it.routing_errors }?.routing_errors.orEmpty(),
            portCounterHistory =
            latest(OnDemandType.RESPONSE_PORT_COUNTER_HISTORY) { it.port_counter_history }
                ?.port_counter_history
                .orEmpty(),
            airActivityHistory =
            latest(OnDemandType.RESPONSE_AIR_ACTIVITY_HISTORY) { it.air_activity_history }
                ?.air_activity_history
                .orEmpty(),
            exchangeLog =
            latest(OnDemandType.RESPONSE_PACKET_EXCHANGE_HISTORY) { it.exchange_packet_log }
                ?.exchange_list
                .orEmpty(),
            rxAvgTimeHistory =
            latest(OnDemandType.RESPONSE_RX_AVG_TIME) { it.rx_avg_time_history }?.rx_avg_history.orEmpty(),
            rxPacketHistory =
            latest(OnDemandType.RESPONSE_PACKET_RX_HISTORY) { it.rx_packet_history }?.rx_packet_history.orEmpty(),
            fwPlusVersion = latest(OnDemandType.RESPONSE_FW_PLUS_VERSION) { it.fw_plus_version },
            lanStats = latest(OnDemandType.RESPONSE_LAN_STATS) { it.lan_stats },
            presence = latest(OnDemandType.RESPONSE_PRESENCE) { it.presence },
            receivedAt =
            decoded
                .mapNotNull { (od, ts) -> od.response?.response_type?.let { it to ts } }
                .groupBy({ it.first }, { it.second })
                .mapValues { (_, timestamps) -> timestamps.max() },
        )
    }

    /**
     * Attributes the most recent [type] response's timestamp to the pending request's send time, once, then remembers
     * that result until the next request overwrites it.
     */
    private fun updateRoundTrip(
        decoded: List<Pair<OnDemand, Long>>,
        type: OnDemandType,
        sentAt: Long?,
        clearSentAt: () -> Unit,
        lastAttributed: Long,
        setLastAttributed: (Long) -> Unit,
        lastResult: Long?,
        setLastResult: (Long?) -> Unit,
    ): Long? {
        val newest = decoded.filter { (od, _) -> od.response?.response_type == type }.maxByOrNull { it.second }
        if (newest != null && newest.second > lastAttributed) {
            setLastAttributed(newest.second)
            if (sentAt != null) {
                val computed = (newest.second - sentAt).coerceAtLeast(0)
                setLastResult(computed)
                clearSentAt()
                return computed
            }
        }
        return lastResult
    }

    /**
     * Merges Nodes Online segments: keeps the most recently received copy of each [OnDemand.packet_index], then
     * concatenates 1..packet_total in order. Best-effort — not yet verified against real multi-segment traffic.
     */
    private fun decodeNodesOnline(decoded: List<Pair<OnDemand, Long>>): List<NodeEntry> {
        val segments = decoded.mapNotNull { (od, ts) ->
            val response = od.response?.takeIf { it.response_type == OnDemandType.RESPONSE_NODES_ONLINE }
            val nodeList = response?.node_list ?: return@mapNotNull null
            val index = od.packet_index ?: 1
            val total = od.packet_total ?: 1
            Triple(index, total, nodeList.node_list) to ts
        }
        if (segments.isEmpty()) return emptyList()
        val latestPerIndex = segments.groupBy { it.first.first }.mapValues { (_, v) -> v.maxByOrNull { it.second }!! }
        val total = latestPerIndex.values.maxOf { it.first.second }
        return (1..total).flatMap { index -> latestPerIndex[index]?.first?.third.orEmpty() }
    }

    fun requestNodeStats() = requestOnDemand(OnDemandType.REQUEST_NODE_STATS)

    fun requestPing() {
        pingSentAtMillis = Clock.System.now().toEpochMilliseconds()
        requestOnDemand(OnDemandType.REQUEST_PING)
    }

    fun requestPingAck() {
        pingAckSentAtMillis = Clock.System.now().toEpochMilliseconds()
        requestOnDemand(OnDemandType.REQUEST_PING_ACK)
    }

    fun requestNodesOnline() = requestOnDemand(OnDemandType.REQUEST_NODES_ONLINE)

    fun requestRoutingErrors() = requestOnDemand(OnDemandType.REQUEST_ROUTING_ERRORS)

    fun requestPortCounterHistory() = requestOnDemand(OnDemandType.REQUEST_PORT_COUNTER_HISTORY)

    fun requestAirActivityHistory() = requestOnDemand(OnDemandType.REQUEST_AIR_ACTIVITY_HISTORY)

    fun requestExchangeLog() = requestOnDemand(OnDemandType.REQUEST_PACKET_EXCHANGE_HISTORY)

    fun requestRxAvgTimeHistory() = requestOnDemand(OnDemandType.REQUEST_RX_AVG_TIME)

    fun requestRxPacketHistory() = requestOnDemand(OnDemandType.REQUEST_PACKET_RX_HISTORY)

    fun requestFwPlusVersion() = requestOnDemand(OnDemandType.REQUEST_FW_PLUS_VERSION)

    fun requestLanStats() = requestOnDemand(OnDemandType.REQUEST_LAN_STATS)

    /** What the status query is doing now, for the card (null when it is not waiting for anything). */
    private val _presenceNote = MutableStateFlow<PresenceNote?>(null)
    val presenceNote: StateFlow<PresenceNote?> = _presenceNote.asStateFlow()

    /**
     * Asks the node for its activity status, but first for its firmware version (unless that is already known): a node
     * older than MT_SW_FIRMWARE v3 is not sent the status query at all.
     */
    fun requestPresence() = safeLaunch(tag = "requestPresence") {
        try {
            var version = uiState.value.fwPlusVersion?.version_number
            // Unknown, or known to be too old: the node may have been updated since, so it is asked again (this is
            // a manual query, so the version answer is not held back for a week as in the automatic asking).
            if (version == null || version < SnifferControlUseCase.MIN_FW_PLUS_VERSION_FOR_PRESENCE) {
                _presenceNote.value = PresenceNote.CheckingVersion
                nodeRequestActions.requestOnDemand(destNum, longName, OnDemandType.REQUEST_FW_PLUS_VERSION)
                val old = version
                version =
                    withTimeoutOrNull(PRESENCE_VERSION_WAIT) {
                        uiState
                            .map { it.fwPlusVersion?.version_number }
                            .filterNotNull()
                            .first { old == null || it >= SnifferControlUseCase.MIN_FW_PLUS_VERSION_FOR_PRESENCE }
                    } ?: old
            }
            when {
                version == null -> _presenceNote.value = PresenceNote.NoVersion

                version < SnifferControlUseCase.MIN_FW_PLUS_VERSION_FOR_PRESENCE ->
                    _presenceNote.value = PresenceNote.TooOld(version)

                else -> {
                    _presenceNote.value = PresenceNote.Asking
                    nodeRequestActions.requestOnDemand(destNum, longName, OnDemandType.REQUEST_PRESENCE)
                    _presenceNote.value = null
                }
            }
        } catch (e: CancellationException) {
            _presenceNote.value = null
            throw e
        }
    }

    private fun requestOnDemand(type: OnDemandType) =
        safeLaunch(tag = "requestOnDemand-${type.name}") { nodeRequestActions.requestOnDemand(destNum, longName, type) }
}

/** What the activity status query tells the person while it waits or when it did not send anything. */
sealed interface PresenceNote {
    /** The firmware version is not known yet, so it is asked for first. */
    data object CheckingVersion : PresenceNote

    /** The status itself is being asked for. */
    data object Asking : PresenceNote

    /** The node has an older firmware than the status needs, so nothing was sent. */
    data class TooOld(val version: Int) : PresenceNote

    /** The node did not tell its firmware version, so nothing was sent. */
    data object NoVersion : PresenceNote
}

private val PRESENCE_VERSION_WAIT = 20.seconds
