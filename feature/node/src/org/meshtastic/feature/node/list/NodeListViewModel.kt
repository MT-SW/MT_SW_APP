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
@file:Suppress("LoopWithTooManyJumpStatements", "ReturnCount", "InjectDispatcher", "UnusedPrivateProperty")

package org.meshtastic.feature.node.list

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Assisted
import dev.zacsweers.metro.AssistedFactory
import dev.zacsweers.metro.AssistedInject
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metrox.viewmodel.ViewModelAssistedFactory
import dev.zacsweers.metrox.viewmodel.ViewModelAssistedFactoryKey
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.transform
import kotlinx.coroutines.launch
import org.meshtastic.core.common.util.LocaleUnitsProvider
import org.meshtastic.core.common.util.MeasurementSystem
import org.meshtastic.core.common.util.TemperatureUnit
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.domain.usecase.settings.NodePresenceUseCase
import org.meshtastic.core.model.DeviceType
import org.meshtastic.core.model.MeshLog
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.NodeExtraMode
import org.meshtastic.core.model.NodeExtraStats
import org.meshtastic.core.model.NodeListDensity
import org.meshtastic.core.model.NodePresence
import org.meshtastic.core.model.NodePresenceState
import org.meshtastic.core.model.NodeSortOption
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.model.directMessageContactKey
import org.meshtastic.core.model.effectiveLongName
import org.meshtastic.core.model.noiseFloorOrNull
import org.meshtastic.core.model.util.LocalStatsExtended
import org.meshtastic.core.model.util.decodeLocalStatsExtended
import org.meshtastic.core.repository.AdminController
import org.meshtastic.core.repository.ConnectionStateProvider
import org.meshtastic.core.repository.DeviceHardwareRepository
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.core.repository.MessagingController
import org.meshtastic.core.repository.NodeManager
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.RadioInterfaceService
import org.meshtastic.core.repository.nodePresenceFlow
import org.meshtastic.core.ui.component.bundledDeviceImageName
import org.meshtastic.core.ui.component.unlistedDeviceHardware
import org.meshtastic.core.ui.viewmodel.safeLaunch
import org.meshtastic.core.ui.viewmodel.stateInWhileSubscribed
import org.meshtastic.feature.node.detail.NodeManagementActions
import org.meshtastic.feature.node.detail.NodeRequestActions
import org.meshtastic.feature.node.domain.usecase.GetFilteredNodesUseCase
import org.meshtastic.feature.node.health.calmed
import org.meshtastic.proto.LocalStats
import org.meshtastic.proto.NeighborInfo
import org.meshtastic.proto.PortNum
import org.meshtastic.proto.Telemetry

@Suppress("LongParameterList", "TooManyFunctions")
@AssistedInject
class NodeListViewModel(
    @Assisted private val savedStateHandle: SavedStateHandle,
    private val nodeRepository: NodeRepository,
    connectionStateProvider: ConnectionStateProvider,
    private val adminController: AdminController,
    private val messagingController: MessagingController,
    private val radioInterfaceService: RadioInterfaceService,
    private val deviceHardwareRepository: DeviceHardwareRepository,
    private val meshLogRepository: MeshLogRepository,
    val nodeManagementActions: NodeManagementActions,
    private val nodeRequestActions: NodeRequestActions,
    private val getFilteredNodesUseCase: GetFilteredNodesUseCase,
    val nodeFilterPreferences: NodeFilterPreferences,
    private val nodeManager: NodeManager,
    private val nodePresenceUseCase: NodePresenceUseCase,
    localeUnitsProvider: LocaleUnitsProvider,
) : ViewModel() {
    @AssistedFactory
    @ViewModelAssistedFactoryKey(NodeListViewModel::class)
    @ContributesIntoMap(AppScope::class)
    fun interface Factory : ViewModelAssistedFactory {
        override fun create(extras: CreationExtras): NodeListViewModel = create(extras.createSavedStateHandle())

        fun create(savedStateHandle: SavedStateHandle): NodeListViewModel
    }

    val ourNodeInfo: StateFlow<Node?> = nodeRepository.ourNodeInfo

    val onlineNodeCount = nodeRepository.onlineNodeCount.stateInWhileSubscribed(initialValue = 0)

    val totalNodeCount = nodeRepository.totalNodeCount.stateInWhileSubscribed(initialValue = 0)

    /**
     * MT_SW: how many nodes report that someone is at them now; null while no node shares an activity status, so the
     * header does not show a useless "0".
     */
    val activeNodeCount: StateFlow<Int?> =
        combine(
            meshLogRepository.nodePresenceFlow(),
            nodeRepository.nodeDBbyNum,
            nodeFilterPreferences.uiOptions,
            ::activeCount,
        )
            .stateInWhileSubscribed(initialValue = null)

    private fun activeCount(presence: Map<Int, NodePresence>, nodes: Map<Int, Node>, options: Map<String, Int>): Int? {
        if (presence.isEmpty()) return null
        val steps = NodePresence.EXPIRY_STEPS_MINUTES
        val expiryMillis =
            steps[UiOptions(options)[UiOptions.PRESENCE_EXPIRY].coerceIn(0, steps.lastIndex)] * MILLIS_PER_MINUTE
        val now = nowMillis
        return presence.count { (num, status) ->
            status.effective(now, nodes[num]?.lastHeard ?: 0, expiryMillis) == NodePresenceState.ONLINE
        }
    }

    val connectionState = connectionStateProvider.connectionState

    val deviceType: StateFlow<DeviceType?> =
        radioInterfaceService.currentDeviceAddressFlow
            .map { address -> address?.let { DeviceType.fromAddress(it) } }
            .stateInWhileSubscribed(initialValue = null)

    val nodeListDensity: StateFlow<NodeListDensity> =
        nodeFilterPreferences.nodeListDensity
            .map { name -> NodeListDensity.fromName(name) }
            .stateInWhileSubscribed(initialValue = NodeListDensity.COMPLETE)

    val shouldShowPower = nodeFilterPreferences.shouldShowPower
    val shouldShowLastHeard = nodeFilterPreferences.shouldShowLastHeard
    val lastHeardIsRelative = nodeFilterPreferences.lastHeardIsRelative
    val shouldShowLocation = nodeFilterPreferences.shouldShowLocation
    val shouldShowHops = nodeFilterPreferences.shouldShowHops
    val shouldShowSignal = nodeFilterPreferences.shouldShowSignal
    val shouldShowChannel = nodeFilterPreferences.shouldShowChannel
    val shouldShowRole = nodeFilterPreferences.shouldShowRole
    val shouldShowTelemetry = nodeFilterPreferences.shouldShowTelemetry

    /** How the extra line of data under each node is shown: paged or all at once. */
    val nodeExtraMode: StateFlow<NodeExtraMode> =
        nodeFilterPreferences.nodeExtraMode
            .map { NodeExtraMode.fromName(it) }
            .stateInWhileSubscribed(initialValue = NodeExtraMode.ALL)

    /** The extra line shows only icons and values, no text labels. */
    val nodeExtraIconsOnly = nodeFilterPreferences.nodeExtraIconsOnly

    /** The extra line shows packet counters. */
    val nodeExtraPackets = nodeFilterPreferences.nodeExtraPackets

    /** The extra line shows the ether (channel utilization, air time, noise floor). */
    val nodeExtraEther = nodeFilterPreferences.nodeExtraEther
    val nodeExtraNeighbors = nodeFilterPreferences.nodeExtraNeighbors

    /** The extra line shows hardware data (CPU, memory, Wi-Fi signal). */
    val nodeExtraHardware = nodeFilterPreferences.nodeExtraHardware

    /**
     * The newest traffic and hardware readings of every node, exactly as the node sent them in its packets (nothing is
     * measured by the phone). Every reading comes from the newest packet that carried it, so a packet without the
     * hardware part does not blank it. Not read at all while both options are off. A broken or foreign packet is
     * skipped.
     */
    val nodeExtraStats: StateFlow<Map<Int, NodeExtraStats>> =
        combine(nodeExtraPackets, nodeExtraHardware, nodeExtraEther) { packets, hardware, ether ->
            packets || hardware || ether
        }
            .flatMapLatest<Boolean, Map<Int, NodeExtraStats>> { anyOn ->
                if (!anyOn) {
                    flowOf<Map<Int, NodeExtraStats>>(emptyMap())
                } else {
                    combine(
                        meshLogRepository
                            .getLogsByPortNumSinceSlim(
                                PortNum.TELEMETRY_APP.value,
                                nowMillis - EXTRA_STATS_WINDOW_MILLIS,
                            )
                            .calmed(),
                        nodeRepository.ourNodeInfo,
                        nodeRepository.localStatsExtended,
                    ) { logs, ourNode, localExt ->
                        val myNum = ourNode?.num
                        val result = HashMap<Int, NodeExtraStats>()
                        val decoded = HashMap<Int, Int>()
                        // Newest first: the first reading found for a node is its latest.
                        for (log in logs) {
                            val num = if (log.fromNum == 0 && myNum != null) myNum else log.fromNum
                            // Stop reading a node once it has everything, or after a generous number of packets:
                            // the Wi-Fi signal
                            // arrives rarely (about every few hours), far apart from the many packets in between.
                            if ((decoded[num] ?: 0) >= MAX_PACKETS_PER_NODE || result[num]?.isComplete == true) {
                                continue
                            }
                            val decodedPacket =
                                runCatching { log.fromRadio.packet?.decoded }.getOrNull() ?: continue
                            // Our own request for stats is logged too: it is empty and would read as all zeros.
                            if (decodedPacket.want_response == true) continue
                            val payload = decodedPacket.payload
                            val telemetry =
                                runCatching { Telemetry.ADAPTER.decode(payload) }.getOrNull() ?: continue
                            // The extended stats (CPU, flash, Wi-Fi) come in a telemetry packet of their own, apart
                            // from the normal local stats, so a packet may carry either one or both.
                            val stats = telemetry.local_stats
                            val ext = runCatching { telemetry.decodeLocalStatsExtended() }.getOrNull()
                            if (stats == null && ext == null) continue
                            decoded[num] = (decoded[num] ?: 0) + 1
                            val fresh = extraStatsOf(stats, ext)
                            result[num] = result[num]?.orElse(fresh) ?: fresh
                        }
                        // Our own radio: its newest hardware data is also kept apart from the log.
                        if (myNum != null) {
                            result[myNum] = (result[myNum] ?: NodeExtraStats()).withHardware(localExt)
                        }
                        result as Map<Int, NodeExtraStats>
                    }
                        .flowOn(Dispatchers.Default)
                }
            }
            .catch { co.touchlab.kermit.Logger.e(it) { "Node extra stats failed" } }
            .stateInWhileSubscribed(initialValue = emptyMap())

    private val nodeSortOption = nodeFilterPreferences.nodeSortOption

    private val _nodeFilterText = savedStateHandle.getStateFlow(KEY_FILTER_TEXT, "")

    /**
     * The unheard filter may only narrow the list once the firmware has proven it reports the field AND the handshake's
     * NodeInfo install has completed. Between setFirmwareVersion flipping the capability and that install landing,
     * cached rows can still carry a false from a previous session, and the filter would hide valid nodes until each was
     * rewritten.
     */
    private val unheardFilterAllowed: Flow<Boolean> =
        combine(nodeManager.reportsHeardOnCurrentLora, nodeManager.isNodeDbReady) { reportsHeard, dbReady ->
            reportsHeard && dbReady
        }

    // Three flows regardless of how many filters exist: the store hands back all of them as one value.
    private val nodeFilter: Flow<NodeFilterState> =
        combine(_nodeFilterText, nodeFilterPreferences.filters, unheardFilterAllowed) { text, prefs, unheardAllowed ->
            NodeFilterState(
                filterText = text,
                includeUnknown = prefs.includeUnknown,
                excludeInfrastructure = prefs.excludeInfrastructure,
                onlyOnline = prefs.onlyOnline,
                onlyDirect = prefs.onlyDirect,
                showIgnored = prefs.showIgnored,
                onlySigned = prefs.onlySigned,
                onlyEncrypted = prefs.onlyEncrypted,
                excludeMqtt = prefs.excludeMqtt,
                excludeUnheard = prefs.excludeUnheard && unheardAllowed,
                onlyActive = prefs.onlyActive,
            )
        }

    // Re-read on every locale change: this ViewModel survives the configuration change one triggers, so a value
    // snapshotted at construction would keep showing the old units until the screen is rebuilt.
    private val localeUnits: Flow<LocaleUnits> =
        combine(localeUnitsProvider.measurementSystem, localeUnitsProvider.temperatureUnit) { system, temperature ->
            LocaleUnits(distanceUnits = system, tempInFahrenheit = temperature == TemperatureUnit.FAHRENHEIT)
        }

    val nodesUiState: StateFlow<NodesUiState> =
        combine(nodeSortOption, nodeFilter, localeUnits) { sort, nodeFilter, units ->
            NodesUiState(
                sort = sort,
                filter = nodeFilter,
                distanceUnits = units.distanceUnits,
                tempInFahrenheit = units.tempInFahrenheit,
            )
        }
            .stateInWhileSubscribed(initialValue = NodesUiState())

    val nodeList: StateFlow<List<Node>> =
        combine(nodeFilter, nodeSortOption, ::Pair)
            .flatMapLatest { (filter, sort) -> withPresence(filter, sort).throttledByReorderDelay() }
            .heardWhileUnsupported()
            .stateInWhileSubscribed(initialValue = emptyList())

    /**
     * MT_SW: lets the list change places at most once per the chosen delay while packets keep coming in, so a node
     * moves in one smooth step and not in many jerks. The first list after a new filter or sort is shown at once.
     */
    private fun Flow<List<Node>>.throttledByReorderDelay(): Flow<List<Node>> = throttleLatest()

    private fun <T> Flow<T>.throttleLatest(): Flow<T> {
        val delays = UiOptions.LIST_REORDER_DELAYS_MS
        return conflate().transform { value ->
            emit(value)
            val index = UiOptions(nodeFilterPreferences.uiOptions.value)[UiOptions.LIST_REORDER_DELAY]
            val waitMs = delays[index.coerceIn(0, delays.lastIndex)]
            co.touchlab.kermit.Logger.d { "NodeList: change shown, next one after $waitMs ms" }
            if (waitMs > 0) delay(waitMs.toLong())
        }
    }

    /**
     * MT_SW: the list, with the activity status applied where the person asked for it: the "active only" filter, and
     * the sort by activity (favourites first, then active nodes, then the rest, each by last heard). The status is not
     * in the node database, so this is done here and not in the query.
     */
    private fun withPresence(filter: NodeFilterState, sort: NodeSortOption): Flow<List<Node>> {
        val base = getFilteredNodesUseCase.invoke(filter, sort)
        if (!filter.onlyActive && sort != NodeSortOption.PRESENCE) return base
        val presenceFlow = meshLogRepository.nodePresenceFlow()
        val optionsFlow = nodeFilterPreferences.uiOptions
        return combine(base, presenceFlow, optionsFlow) { nodes, presence, options ->
            applyPresence(nodes, presence, options, filter, sort)
        }
    }

    private fun applyPresence(
        nodes: List<Node>,
        presence: Map<Int, NodePresence>,
        options: Map<String, Int>,
        filter: NodeFilterState,
        sort: NodeSortOption,
    ): List<Node> {
        val expiryMillis =
            NodePresence.EXPIRY_STEPS_MINUTES[
                UiOptions(options)[UiOptions.PRESENCE_EXPIRY].coerceIn(
                    0,
                    NodePresence.EXPIRY_STEPS_MINUTES.lastIndex,
                ),
            ] * MILLIS_PER_MINUTE
        val now = nowMillis
        val active =
            nodes
                .filter { node ->
                    presence[node.num]?.effective(now, node.lastHeard, expiryMillis) == NodePresenceState.ONLINE
                }
                .map { it.num }
                .toSet()
        val shown = if (filter.onlyActive) nodes.filter { it.num in active } else nodes
        return if (sort == NodeSortOption.PRESENCE) {
            // Stable sort: inside each group the order of the query (last heard) stays.
            shown.sortedBy { node ->
                when {
                    node.isFavorite -> 0
                    node.num in active -> 1
                    else -> 2
                }
            }
        } else {
            shown
        }
    }

    val unfilteredNodeList: StateFlow<List<Node>> =
        nodeRepository.getNodes().heardWhileUnsupported().stateInWhileSubscribed(initialValue = emptyList())

    /**
     * Presents every node as heard while the firmware cannot report the field. The database is normalized
     * asynchronously when unsupported firmware connects; until that write lands, rows can still carry a false written
     * by a previous radio, and the marker, banner and removal offer would otherwise act on it.
     */
    private fun Flow<List<Node>>.heardWhileUnsupported(): Flow<List<Node>> =
        combine(this, nodeManager.reportsHeardOnCurrentLora) { nodes, reportsHeard ->
            if (reportsHeard) {
                nodes
            } else {
                nodes.map { if (it.heardOnCurrentLora) it else it.copy(heardOnCurrentLora = true) }
            }
        }

    /**
     * Maps each node's number to the raw relay-node ID from its most recent packet, decoded live from MeshLog rather
     * than a persisted column (matches the Network Health approach). Nodes with no relay on their latest packet (0, or
     * a non-packet log) are simply absent from the map.
     */
    val relayNodeIds: StateFlow<Map<Int, Int>> =
        meshLogRepository
            .getLatestLogPerNode()
            .map { logs ->
                logs
                    .mapNotNull { log ->
                        log.fromRadio.packet?.relay_node?.takeIf { it != 0 }?.let { log.fromNum to it }
                    }
                    .toMap()
            }
            .stateInWhileSubscribed(initialValue = emptyMap())

    private fun MeshLog.toNeighborReport(): NeighborReport? {
        val payload = fromRadio.packet?.decoded?.payload ?: return null
        val info = runCatching { NeighborInfo.ADAPTER.decode(payload) }.getOrNull() ?: return null
        return NeighborReport(
            received_date,
            // Zaślepka, którą aplikacja zapisuje dla własnego węzła bez zapisanej listy (numer 0), to nie sąsiad.
            info.neighbors.filter { it.node_id != 0 }.map { NeighborEntry(it.node_id, it.snr) },
            fromRadio.packet,
        )
    }

    /**
     * The last NeighborInfo list of our own node, read the way its details page reads it (our node's logs are kept
     * under a local number).
     */
    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    private val ownNeighborReport: Flow<NeighborReport?> =
        nodeRepository.ourNodeInfo.flatMapLatest { ours ->
            if (ours == null) {
                flowOf(null)
            } else {
                meshLogRepository.getLogsFromLimited(ours.num, PortNum.NEIGHBORINFO_APP.value, 1).map { logs ->
                    logs.firstNotNullOfOrNull { it.toNeighborReport() }
                }
            }
        }

    /**
     * Each node's last NeighborInfo list saved (absent when none was saved): what the neighbours icon counts and opens.
     * The count is the number of neighbours in that packet and nothing else.
     */
    val neighborReports: StateFlow<Map<Int, NeighborReport>> =
        combine(
            meshLogRepository.getLatestLogsByPortNumPerSender(PortNum.NEIGHBORINFO_APP.value),
            ownNeighborReport,
            nodeRepository.ourNodeInfo,
        ) { logs, own, ours ->
            val received =
                logs
                    .distinctBy { it.fromNum }
                    .mapNotNull { log -> log.toNeighborReport()?.let { log.fromNum to it } }
                    .toMap()
            if (own != null && ours != null) received + (ours.num to own) else received
        }
            .flowOn(Dispatchers.Default)
            .stateInWhileSubscribed(initialValue = emptyMap())

    /**
     * Each node's number of direct neighbours, from the last NeighborInfo list saved for it (absent when none was
     * saved).
     */
    val neighborCounts: StateFlow<Map<Int, Int>> =
        neighborReports
            .map { reports -> reports.mapValues { (_, report) -> report.neighbors.size } }
            .stateInWhileSubscribed(initialValue = emptyMap())

    /** The nodes the unheard banner offers for removal: see [selectRemovableUnheardNodes], less the ones kept. */
    val unheardBannerNodes: StateFlow<List<Node>> =
        combine(unfilteredNodeList, ourNodeInfo, nodeFilterPreferences.keptUnheardNodes) { nodes, ourNode, kept ->
            selectRemovableUnheardNodes(nodes, ourNode?.num).filterNot { it.num in kept }
        }
            .stateInWhileSubscribed(initialValue = emptyList())

    fun keepUnheardNodes(nodes: List<Node>) = nodeFilterPreferences.keepUnheardNodes(nodes.mapTo(HashSet()) { it.num })

    private val _deviceImageNames = MutableStateFlow<Map<Int, String>>(emptyMap())
    private val resolvedModels = HashSet<Int>()

    /** Maps hw_model int value → name of our bundled device picture. */
    val deviceImageNames: StateFlow<Map<Int, String>> = _deviceImageNames.asStateFlow()

    init {
        // Resolve device pictures as nodes arrive. Reads the shared node table: collecting nodeList here would keep
        // its sorted query running while another screen is showing.
        viewModelScope.launch {
            nodeRepository.getNodes().collect { nodes ->
                // Each model is asked for once, whether or not it has an image: models without one (unset, unknown)
                // were asked for again on every node update, which kept the database busy for nothing.
                val newModels = nodes.map { it.user.hw_model.value }.distinct().filter { resolvedModels.add(it) }
                for (hwModel in newModels) {
                    resolveDeviceImageName(hwModel)
                }
            }
        }
        // A kept node that is heard again leaves the kept set, so a later LoRa change offers it again. Reads the raw
        // rows, and only once they are authoritative: unfilteredNodeList shows every node heard until then.
        viewModelScope.launch {
            combine(
                nodeRepository.getNodes(),
                unheardFilterAllowed,
                nodeFilterPreferences.keptUnheardNodes,
                ::heardAgainNodes,
            )
                .collect { heardAgain ->
                    if (heardAgain.isNotEmpty()) nodeFilterPreferences.forgetKeptUnheardNodes(heardAgain)
                }
        }
    }

    private fun heardAgainNodes(nodes: List<Node>, authoritative: Boolean, kept: Set<Int>): Set<Int> =
        if (!authoritative || kept.isEmpty()) {
            emptySet()
        } else {
            nodes.filter { it.num in kept && it.heardOnCurrentLora }.mapTo(HashSet()) { it.num }
        }

    private suspend fun resolveDeviceImageName(hwModel: Int) {
        val hw =
            deviceHardwareRepository.getDeviceHardwareByModel(hwModel).getOrNull() ?: unlistedDeviceHardware(hwModel)
        val name = bundledDeviceImageName(hw) ?: return
        _deviceImageNames.value = _deviceImageNames.value + (hwModel to name)
    }

    var nodeFilterText: String
        get() = _nodeFilterText.value
        set(value) {
            savedStateHandle[KEY_FILTER_TEXT] = value
        }

    fun setSortOption(sort: NodeSortOption) = nodeFilterPreferences.setNodeSort(sort)

    fun favoriteNode(node: Node) = nodeManagementActions.requestFavoriteNode(viewModelScope, node)

    fun ignoreNode(node: Node) = nodeManagementActions.requestIgnoreNode(viewModelScope, node)

    fun setNodeDisplayName(nodeNum: Int, displayName: String) {
        safeLaunch(tag = "setNodeDisplayName") { nodeManagementActions.setNodeDisplayName(nodeNum, displayName) }
    }

    fun muteNode(node: Node) = nodeManagementActions.requestMuteNode(viewModelScope, node)

    fun removeNodes(nodes: List<Node>) = nodeManagementActions.requestRemoveNodes(viewModelScope, nodes)

    /** Manually adds a contact by node number and name to the locally-connected radio's node DB. */
    fun addManualContact(nodeNum: Int, longName: String, shortName: String) {
        viewModelScope.launch { messagingController.addManualContact(nodeNum, longName, shortName) }
    }

    /** Returns the contact key for navigating to a direct message conversation with this node. */
    fun getDirectMessageRoute(node: Node): String = node.directMessageContactKey(ourNodeInfo.value).value

    /** Start time of the last traceroute, shared with the detail buttons: firmware allows one per 30 s window. */
    val lastTracerouteTime: StateFlow<Long?> = nodeRequestActions.lastTracerouteTime

    /** MT_SW: asks the node for its activity status (its firmware version is checked first, see the use case). */
    fun askPresence(node: Node) {
        safeLaunch(tag = "askPresence") { nodePresenceUseCase.askNodes(listOf(node.num), forceVersionCheck = true) }
    }

    fun traceRoute(node: Node) {
        safeLaunch(tag = "requestTraceroute") { nodeRequestActions.requestTraceroute(node.num, node.effectiveLongName) }
    }

    companion object {
        private const val KEY_FILTER_TEXT = "filter_text"
        private const val MILLIS_PER_MINUTE = 60_000L
        private const val EXTRA_STATS_WINDOW_MILLIS = 3 * 24 * 60 * 60 * 1000L
        private const val MAX_PACKETS_PER_NODE = 200
    }
}

/** The locale-derived display units, re-read together whenever the OS reports a locale change. */
private data class LocaleUnits(val distanceUnits: MeasurementSystem, val tempInFahrenheit: Boolean)

data class NodesUiState(
    val sort: NodeSortOption = NodeSortOption.LAST_HEARD,
    val filter: NodeFilterState = NodeFilterState(),
    val distanceUnits: MeasurementSystem = MeasurementSystem.METRIC,
    val tempInFahrenheit: Boolean = false,
)

data class NodeFilterState(
    val filterText: String = "",
    val includeUnknown: Boolean = true,
    val excludeInfrastructure: Boolean = false,
    val onlyOnline: Boolean = false,
    val onlyDirect: Boolean = false,
    val showIgnored: Boolean = false,
    val onlySigned: Boolean = false,
    val onlyEncrypted: Boolean = false,
    val excludeMqtt: Boolean = false,
    val excludeUnheard: Boolean = false,
    val onlyActive: Boolean = false,
) {
    /** True if any user-applied filter is narrowing the visible node set. Unknown nodes are shown unless opted out. */
    val isActive: Boolean
        get() =
            !includeUnknown ||
                filterText.isNotEmpty() ||
                excludeInfrastructure ||
                onlyOnline ||
                onlyDirect ||
                onlySigned ||
                onlyEncrypted ||
                excludeMqtt ||
                excludeUnheard ||
                onlyActive
}

private const val PERCENT = 100f

private fun extraStatsOf(stats: LocalStats?, ext: LocalStatsExtended?): NodeExtraStats {
    val base =
        if (stats == null) {
            NodeExtraStats()
        } else {
            val heapTotal = stats.heap_total_bytes
            val heapFree = stats.heap_free_bytes
            NodeExtraStats(
                packetsTx = stats.num_packets_tx,
                packetsRx = stats.num_packets_rx,
                packetsRxBad = stats.num_packets_rx_bad,
                rxDupe = stats.num_rx_dupe,
                txRelay = stats.num_tx_relay,
                heapUsedPercent =
                if (heapTotal > 0) (heapTotal - heapFree).coerceAtLeast(0) * PERCENT / heapTotal else null,
                noiseFloor = stats.noiseFloorOrNull,
            )
        }
    return base.withHardware(ext)
}

/** Fills in the hardware part from a packet's extended stats; whatever the packet did not report stays as it was. */
private fun NodeExtraStats.withHardware(ext: LocalStatsExtended?): NodeExtraStats {
    if (ext == null) return this
    val reportsCpu = ext.cpuUsagePercent > 0 || ext.memoryTotal > 0 || ext.flashTotalBytes > 0
    val reportsLink = ext.wifiRssi != 0 || ext.bleRssi != 0
    return copy(
        cpuPercent = if (reportsCpu) ext.cpuUsagePercent else cpuPercent,
        flashUsedPercent =
        ext.takeIf { it.flashTotalBytes > 0 }?.let { it.flashUsedBytes * PERCENT / it.flashTotalBytes }
            ?: flashUsedPercent,
        psramUsedPercent =
        ext.takeIf { it.memoryPsramTotal > 0 }
            ?.let { (it.memoryPsramTotal - it.memoryPsramFree).coerceAtLeast(0) * PERCENT / it.memoryPsramTotal }
            ?: psramUsedPercent,
        // A packet with either link signal replaces both old readings (WiFi and Bluetooth swap places).
        wifiRssi = if (reportsLink) ext.wifiRssi.takeIf { it != 0 } else wifiRssi,
        bleRssi = if (reportsLink) ext.bleRssi.takeIf { it != 0 } else bleRssi,
    )
}

/** One neighbour of a NeighborInfo list: the node and the SNR it was heard with. */
data class NeighborEntry(val nodeNum: Int, val snr: Float)

/** A node's last NeighborInfo list (at most ten neighbours, as the packet holds) and when it was received. */
data class NeighborReport(
    val receivedMillis: Long,
    val neighbors: List<NeighborEntry>,
    val packet: org.meshtastic.proto.MeshPacket? = null,
)

/** The neighbour report held in a NeighborInfo packet (without the placeholder entry the app keeps for our node). */
internal fun org.meshtastic.proto.MeshPacket.toNeighborReport(): NeighborReport? {
    val payload = decoded?.payload ?: return null
    val info = runCatching { NeighborInfo.ADAPTER.decode(payload) }.getOrNull() ?: return null
    return NeighborReport(
        receivedMillis = (rx_time ?: 0) * MILLIS_PER_SECOND,
        neighbors = info.neighbors.filter { it.node_id != 0 }.map { NeighborEntry(it.node_id, it.snr) },
        packet = this,
    )
}

private const val MILLIS_PER_SECOND = 1000L
