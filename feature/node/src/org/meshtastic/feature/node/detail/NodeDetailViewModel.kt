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
@file:Suppress("TooManyFunctions", "UnusedPrivateProperty")

package org.meshtastic.feature.node.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Assisted
import dev.zacsweers.metro.AssistedFactory
import dev.zacsweers.metro.AssistedInject
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metrox.viewmodel.ViewModelAssistedFactory
import dev.zacsweers.metrox.viewmodel.ViewModelAssistedFactoryKey
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.StringResource
import org.meshtastic.core.domain.usecase.session.EnsureRemoteAdminSessionUseCase
import org.meshtastic.core.domain.usecase.session.EnsureSessionResult
import org.meshtastic.core.domain.usecase.session.ObserveRemoteAdminSessionStatusUseCase
import org.meshtastic.core.model.ContactKey
import org.meshtastic.core.model.DataPacket
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.NodeAddress
import org.meshtastic.core.model.RegionInfo
import org.meshtastic.core.model.effectiveBandwidthKHz
import org.meshtastic.core.model.effectiveLongName
import org.meshtastic.core.model.geofence.SwietokrzyskieRegion
import org.meshtastic.core.model.getMessageRoutingErrorDetailResFrom
import org.meshtastic.core.model.getStringResFrom
import org.meshtastic.core.model.isInPolishWideBand
import org.meshtastic.core.navigation.NodeDetailRoute
import org.meshtastic.core.navigation.Route
import org.meshtastic.core.navigation.SettingsRoute
import org.meshtastic.core.repository.LocalNodeUnavailableException
import org.meshtastic.core.repository.LocationService
import org.meshtastic.core.repository.PacketRepository
import org.meshtastic.core.repository.QueryController
import org.meshtastic.core.repository.RadioConfigRepository
import org.meshtastic.core.repository.RadioController
import org.meshtastic.core.repository.RadioRequestRejectedException
import org.meshtastic.core.repository.RemoteAdminKnownPrefs
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.UiText
import org.meshtastic.core.resources.connect_radio_for_remote_admin
import org.meshtastic.core.resources.delivery_confirmed
import org.meshtastic.core.resources.getStringSuspend
import org.meshtastic.core.resources.gpio_off
import org.meshtastic.core.resources.gpio_on
import org.meshtastic.core.resources.gpio_pins_none
import org.meshtastic.core.resources.gpio_read_result
import org.meshtastic.core.resources.quick_command_sent
import org.meshtastic.core.resources.remote_admin_unreachable
import org.meshtastic.core.resources.remote_command_no_response
import org.meshtastic.core.ui.util.SnackbarManager
import org.meshtastic.core.ui.viewmodel.safeLaunch
import org.meshtastic.core.ui.viewmodel.stateInWhileSubscribed
import org.meshtastic.feature.node.component.NodeMenuAction
import org.meshtastic.feature.node.domain.usecase.GetNodeDetailsUseCase
import org.meshtastic.feature.node.metrics.EnvironmentMetricsState
import org.meshtastic.feature.node.model.LogsType
import org.meshtastic.feature.node.model.MetricsState
import org.meshtastic.proto.LocalConfig
import org.meshtastic.proto.OnDemandType
import org.meshtastic.proto.RemoteHardwarePin
import org.meshtastic.feature.node.model.SecondaryChannel
import org.meshtastic.proto.Routing
import org.meshtastic.sdk.AdminSessionStatus

private const val RADIO_REJECTION_LOG_MESSAGE = "Node-detail request rejected by the radio session"
private const val LOCAL_NODE_UNAVAILABLE_LOG_MESSAGE =
    "Node-detail request deferred until local node identity is available"

internal fun remoteAdminRefusalText(error: Int): StringResource =
    if (error == Routing.Error.MAX_RETRANSMIT.value || error == Routing.Error.NO_ROUTE.value) {
        Res.string.remote_admin_unreachable
    } else {
        getMessageRoutingErrorDetailResFrom(error) ?: getStringResFrom(error)
    }

/** UI state for the Node Details screen. */
@androidx.compose.runtime.Stable
data class NodeDetailUiState(
    val node: Node? = null,
    val nodeName: UiText = UiText.DynamicString(""),
    val ourNode: Node? = null,
    val metricsState: MetricsState = MetricsState.Empty,
    val environmentState: EnvironmentMetricsState = EnvironmentMetricsState(),
    val availableLogs: Set<LogsType> = emptySet(),
    val lastTracerouteTime: Long? = null,
    val lastRequestNeighborsTime: Long? = null,
    val relayNodeName: String? = null,
    val sessionStatus: AdminSessionStatus = AdminSessionStatus.NoSession,
    val isEnsuringSession: Boolean = false,
    /** The device was once confirmed as the user's own through remote management (kept for good). */
    val remoteAdminKnown: Boolean = false,
    val showNarrowBandWarning: Boolean = false,
    /**
     * Contact key of an existing direct-message thread with this node, or null. Held as the key rather than a flag: the
     * computed route uses [Node.channel] when the node has no public key, which would open a different, empty
     * conversation instead of the thread the message action was kept visible for.
     */
    val existingContactKey: String? = null,
    /** The pins the node's Remote Hardware module may control, once the GPIO card has asked for them. */
    val gpioPins: List<RemoteHardwarePin>? = null,
    /** True when the node is known to run MT_SW_FIRMWARE v3 or newer (the GPIO list of pins can be asked for). */
    val gpioAdminSupported: Boolean = false,
    /** Enabled secondary channels (index 1..7) available for channel-encrypted node requests. */
    val secondaryChannels: List<SecondaryChannel> = emptyList(),
) {
    /** True when a direct-message thread with this node already exists, keyed either legacy or PKI. */
    val hasConversation: Boolean
        get() = existingContactKey != null
}

/**
 * ViewModel for the Node Details screen, coordinating data from the node database, mesh logs, and radio configuration.
 */
@OptIn(ExperimentalCoroutinesApi::class)
@AssistedInject
@Suppress("LongParameterList")
class NodeDetailViewModel(
    @Assisted savedStateHandle: SavedStateHandle,
    private val nodeManagementActions: NodeManagementActions,
    private val nodeRequestActions: NodeRequestActions,
    private val queryController: QueryController,
    private val radioController: RadioController,
    private val getNodeDetailsUseCase: GetNodeDetailsUseCase,
    private val packetRepository: PacketRepository,
    private val ensureRemoteAdminSession: EnsureRemoteAdminSessionUseCase,
    observeRemoteAdminSessionStatus: ObserveRemoteAdminSessionStatusUseCase,
    private val snackbarManager: SnackbarManager,
    private val radioConfigRepository: RadioConfigRepository,
    private val locationService: LocationService,
    private val remoteAdminKnown: RemoteAdminKnownPrefs,
    private val resolveUiText: suspend (UiText) -> String = { it.resolve() },
) : ViewModel() {
    @AssistedFactory
    @ViewModelAssistedFactoryKey(NodeDetailViewModel::class)
    @ContributesIntoMap(AppScope::class)
    fun interface Factory : ViewModelAssistedFactory {
        override fun create(extras: CreationExtras): NodeDetailViewModel = create(extras.createSavedStateHandle())

        fun create(savedStateHandle: SavedStateHandle): NodeDetailViewModel
    }

    private val nodeIdFromRoute: Int? = savedStateHandle.get<Int>("destNum")

    private val manualNodeId = MutableStateFlow<Int?>(null)
    private val activeNodeId =
        combine(MutableStateFlow(nodeIdFromRoute), manualNodeId) { fromRoute, manual -> manual ?: fromRoute }
            .distinctUntilChanged()

    private val isEnsuringSession = MutableStateFlow(false)

    /**
     * Snapshot of the locally-connected radio's config, used to check its LoRa channel bandwidth. Started eagerly (not
     * `stateInWhileSubscribed`) since [checkNarrowBandWarning] only ever reads [StateFlow.value] directly and never
     * collects it — a lazily-started, subscriber-gated flow would never actually receive an update.
     */
    private val localConfig: StateFlow<LocalConfig> =
        radioConfigRepository.localConfigFlow.stateIn(
            viewModelScope,
            SharingStarted.Eagerly,
            LocalConfig.Builder().build(),
        )

    private val narrowBandWarningFlow = MutableStateFlow(false)

    private val sessionStatusFlow = activeNodeId.flatMapLatest { nodeId ->
        if (nodeId == null) flowOf(AdminSessionStatus.NoSession) else observeRemoteAdminSessionStatus(nodeId)
    }

    /** One-shot navigation events from session-bearing actions (e.g. successful remote-admin opens). */
    private val _navigationEvents = Channel<Route>(capacity = Channel.BUFFERED)
    val navigationEvents: Flow<Route> = _navigationEvents.receiveAsFlow()

    /**
     * Contact key of an existing DM thread with [nodeId], or null. A conversation can be keyed the legacy way (bare
     * node id) or with the PKI channel prefix, so match on the address rather than a single key spelling, and take the
     * most recently used key when a node has both.
     */
    private fun existingContactKeyFlow(nodeId: Int): Flow<String?> {
        val nodeIdString = NodeAddress.numToDefaultId(nodeId)
        return packetRepository.getContacts().map { contacts ->
            contacts.entries
                .filter { ContactKey(it.key).addressString == nodeIdString }
                .maxByOrNull { it.value.time }
                ?.key
        }
    }

    /** Primary UI state stream, combining identity, metrics, and global device metadata. */
    val uiState: StateFlow<NodeDetailUiState> =
        activeNodeId
            .flatMapLatest { nodeId ->
                if (nodeId == null) {
                    flowOf(NodeDetailUiState())
                } else {
                    combine(
                        combine(
                            getNodeDetailsUseCase.summary(nodeId),
                            sessionStatusFlow,
                            isEnsuringSession,
                            narrowBandWarningFlow,
                            // The contact list is a heavy read; the screen must not wait for it before showing
                            // anything.
                            existingContactKeyFlow(nodeId).onStart { emit(null) },
                        ) { base, sessionStatus, ensuring, showNarrowBandWarning, existingContactKey ->
                            base.copy(
                                sessionStatus = sessionStatus,
                                isEnsuringSession = ensuring,
                                showNarrowBandWarning = showNarrowBandWarning,
                                existingContactKey = existingContactKey,
                            )
                        },
                        gpioPinsByNode.map { it[nodeId] },
                        queryController.gpioAdminSupportedFlow(nodeId).onStart { emit(false) },
                        remoteAdminKnown.known.map { nodeId in it },
                    ) { state, pins, gpioSupported, known ->
                        // An active session is itself the confirmation, so it counts at once.
                        val confirmed = known || state.sessionStatus is AdminSessionStatus.Active
                        state.copy(gpioPins = pins, gpioAdminSupported = gpioSupported, remoteAdminKnown = confirmed)
                    }
                }
            }
            .stateInWhileSubscribed(initialValue = NodeDetailUiState())

    /** The pins each node told us its Remote Hardware module may control (asked for from the GPIO card). */
    private val gpioPinsByNode = MutableStateFlow<Map<Int, List<RemoteHardwarePin>>>(emptyMap())

    fun start(nodeId: Int) {
        if (manualNodeId.value != nodeId) {
            manualNodeId.value = nodeId
        }
    }

    /**
     * Sets favorite status for [targetNodeNum] on the remote radio [destNum] over the admin session already established
     * for this screen — not the locally-connected radio, and regardless of whether [targetNodeNum] is in the local node
     * DB.
     */
    fun setRemoteFavorite(destNum: Int, targetNodeNum: Int, favorite: Boolean) {
        viewModelScope.launch {
            val delivered = nodeManagementActions.setFavorite(targetNodeNum, favorite, destNum)
            showRemoteCommandResult(delivered)
        }
    }

    /**
     * Sets ignore status for [targetNodeNum] on the remote radio [destNum] over the admin session already established
     * for this screen — not the locally-connected radio.
     */
    fun setRemoteIgnored(destNum: Int, targetNodeNum: Int, ignored: Boolean) {
        viewModelScope.launch {
            val delivered = nodeManagementActions.setIgnored(targetNodeNum, ignored, destNum)
            showRemoteCommandResult(delivered)
        }
    }

    /**
     * Manually adds a contact ([targetNodeNum] with [longName]/[shortName]) to the remote radio [destNum]'s node DB
     * over the admin session already established for this screen — not the locally-connected radio.
     */
    fun addRemoteContact(destNum: Int, targetNodeNum: Int, longName: String, shortName: String) {
        viewModelScope.launch {
            val delivered = radioController.addManualContact(targetNodeNum, longName, shortName, destNum)
            showRemoteCommandResult(delivered)
        }
    }

    /**
     * Removes [targetNodeNum] from the node database of the remote radio [destNum] over the admin session already
     * established for this screen — not from the locally-connected radio and not from our own node list.
     */
    fun removeRemoteNode(destNum: Int, targetNodeNum: Int) {
        viewModelScope.launch {
            val delivered = radioController.removeRemoteNode(targetNodeNum, destNum)
            Logger.i {
                "Zdalne listy: usunięcie węzła ${targetNodeNum.toUInt()} z listy urządzenia ${destNum.toUInt()}, " +
                    "potwierdzone: $delivered"
            }
            showRemoteCommandResult(delivered)
        }
    }

    /**
     * Sets the GPIO pins in [gpioMask] on [destNum] to [gpioValue] via the Remote Hardware module and shows whether the
     * target confirmed delivery.
     */
    fun writeGpio(destNum: Int, gpioMask: Long, gpioValue: Long) = safeLaunch(tag = "writeGpio") {
        try {
            showRemoteCommandResult(queryController.writeGpio(destNum, gpioMask, gpioValue))
        } catch (e: RadioRequestRejectedException) {
            showNodeRequestFailure(e, RADIO_REJECTION_LOG_MESSAGE, snackbarManager, resolveUiText)
        } catch (e: LocalNodeUnavailableException) {
            showNodeRequestFailure(e, LOCAL_NODE_UNAVAILABLE_LOG_MESSAGE, snackbarManager, resolveUiText)
        }
    }

    /** Finds out the firmware version of [destNum] for the GPIO card; it is asked for at most once a week. */
    fun checkGpioVersion(destNum: Int) =
        safeLaunch(tag = "checkGpioVersion") { queryController.checkGpioVersion(destNum) }

    /**
     * Asks [destNum] over the remote admin for the pins its Remote Hardware module may control and keeps the answer.
     */
    fun requestGpioPins(destNum: Int) = safeLaunch(tag = "requestGpioPins") {
        try {
            val pins = queryController.requestGpioPins(destNum)
            if (pins == null) {
                snackbarManager.showSnackbar(getStringSuspend(Res.string.remote_command_no_response))
            } else {
                gpioPinsByNode.value = gpioPinsByNode.value + (destNum to pins)
                if (pins.isEmpty()) snackbarManager.showSnackbar(getStringSuspend(Res.string.gpio_pins_none))
            }
        } catch (e: RadioRequestRejectedException) {
            showNodeRequestFailure(e, RADIO_REJECTION_LOG_MESSAGE, snackbarManager, resolveUiText)
        } catch (e: LocalNodeUnavailableException) {
            showNodeRequestFailure(e, LOCAL_NODE_UNAVAILABLE_LOG_MESSAGE, snackbarManager, resolveUiText)
        }
    }

    /** Reads the GPIO pins in [gpioMask] on [destNum] via the Remote Hardware module and shows the result. */
    fun readGpio(destNum: Int, gpioMask: Long) {
        viewModelScope.launch {
            val value = radioController.readGpio(destNum, gpioMask)
            val resultText =
                when {
                    value == null -> getStringSuspend(Res.string.remote_command_no_response)
                    (value and gpioMask) == gpioMask -> getStringSuspend(Res.string.gpio_on)
                    else -> getStringSuspend(Res.string.gpio_off)
                }
            snackbarManager.showSnackbar(getStringSuspend(Res.string.gpio_read_result, resultText))
        }
    }

    /**
     * Sends a preset quick command (e.g. "/ping") as a private message to [node]. Prefers the PKI-encrypted channel
     * when we've exchanged a valid public key with [node] ([Node.hasPKC] && ![Node.mismatchKey]); otherwise falls back
     * to [node]'s regular channel.
     */
    fun sendQuickMessage(node: Node, text: String) = safeLaunch(tag = "sendQuickMessage") {
        val channel = if (node.hasPKC && !node.mismatchKey) NodeAddress.PKC_CHANNEL_INDEX else node.channel
        try {
            radioController.sendMessage(DataPacket(to = node.user.id, channel = channel, text = text))
            snackbarManager.showSnackbar(getStringSuspend(Res.string.quick_command_sent))
        } catch (e: RadioRequestRejectedException) {
            showNodeRequestFailure(e, RADIO_REJECTION_LOG_MESSAGE, snackbarManager, resolveUiText)
        } catch (e: LocalNodeUnavailableException) {
            showNodeRequestFailure(e, LOCAL_NODE_UNAVAILABLE_LOG_MESSAGE, snackbarManager, resolveUiText)
        }
    }

    /** Sends an OnDemand diagnostics query (e.g. node stats) to [destNum]. */
    fun requestOnDemand(destNum: Int, longName: String, requestType: OnDemandType) =
        safeLaunch(tag = "requestOnDemand") { nodeRequestActions.requestOnDemand(destNum, longName, requestType) }

    /** Shows a snackbar confirming (or not) mesh delivery for a remote favorite/ignore command. */
    private suspend fun showRemoteCommandResult(delivered: Boolean) {
        val messageRes = if (delivered) Res.string.delivery_confirmed else Res.string.remote_command_no_response
        snackbarManager.showSnackbar(getStringSuspend(messageRes))
    }

    /** Dispatches high-level node management actions like removal, muting, or favoriting. */
    fun handleNodeMenuAction(action: NodeMenuAction, onAfterRemove: () -> Unit = {}) {
        when (action) {
            is NodeMenuAction.Remove ->
                nodeManagementActions.requestRemoveNode(viewModelScope, action.node, onAfterRemove)

            is NodeMenuAction.Ignore -> nodeManagementActions.requestIgnoreNode(viewModelScope, action.node)

            is NodeMenuAction.Mute -> nodeManagementActions.requestMuteNode(viewModelScope, action.node)

            is NodeMenuAction.Favorite -> nodeManagementActions.requestFavoriteNode(viewModelScope, action.node)

            is NodeMenuAction.RequestUserInfo ->
                safeLaunch(tag = "requestUserInfo") {
                    nodeRequestActions.requestUserInfo(
                        action.node.num,
                        action.node.effectiveLongName,
                        action.channelIndex,
                    )
                }

            is NodeMenuAction.RequestNeighborInfo ->
                safeLaunch(tag = "requestNeighborInfo") {
                    nodeRequestActions.requestNeighborInfo(action.node.num, action.node.effectiveLongName)
                }

            is NodeMenuAction.RequestPosition ->
                safeLaunch(tag = "requestPosition") {
                    nodeRequestActions.requestPosition(
                        action.node.num,
                        action.node.effectiveLongName,
                        channelIndex = action.channelIndex,
                    )
                }

            is NodeMenuAction.RequestTelemetry ->
                safeLaunch(tag = "requestTelemetry") {
                    nodeRequestActions.requestTelemetry(action.node.num, action.node.effectiveLongName, action.type)
                }

            is NodeMenuAction.TraceRoute ->
                safeLaunch(tag = "requestTraceroute") {
                    nodeRequestActions.requestTraceroute(
                        action.node.num,
                        action.node.effectiveLongName,
                        action.channelIndex,
                    )
                }

            else -> {}
        }
    }

    /**
     * Re-fetch device metadata (firmware/edition/role) for [destNum]. Refreshes the session passkey as a side effect.
     */
    fun refreshMetadata(destNum: Int, longName: String) = safeLaunch(tag = "refreshMetadata") {
        nodeRequestActions.refreshMetadata(destNum, longName)
    }

    /**
     * Ensure a remote-admin session passkey is fresh, then request navigation to the remote-admin screen. Surfaces a
     * snackbar with the appropriate guidance on [EnsureSessionResult.Disconnected], [EnsureSessionResult.Timeout] or
     * [EnsureSessionResult.Rejected].
     */
    fun openRemoteAdmin(destNum: Int) {
        checkNarrowBandWarning(destNum)
        ensureSessionThenNavigate(destNum, "openRemoteAdmin") { SettingsRoute.Settings(destNum) }
    }

    /**
     * The shell is gated by the node's `security.admin_key` list, the same list the admin passkey exchange goes
     * through, so it needs the identical session check - just a different destination.
     */
    fun openRemoteShell(destNum: Int) =
        ensureSessionThenNavigate(destNum, "openRemoteShell") { NodeDetailRoute.RemoteShell(destNum) }

    /**
     * Opens the "Remote lists" window: the admin session is brought up (or found already up) and nothing is navigated
     * to, so the window can send its commands over it.
     */
    fun ensureRemoteSession(destNum: Int) {
        Logger.i { "Zdalne listy: okno otwarte dla urządzenia ${destNum.toUInt()}, sprawdzam sesję" }
        ensureSessionThenNavigate(destNum, "ensureRemoteSession") { null }
    }

    private fun ensureSessionThenNavigate(destNum: Int, tag: String, destination: () -> Route?) {
        // Atomic check-and-flip prevents a double-tap from queuing two passkey exchanges + two navigation events.
        if (!isEnsuringSession.compareAndSet(expect = false, update = true)) return
        safeLaunch(tag = tag) {
            try {
                when (val result = ensureRemoteAdminSession(destNum)) {
                    EnsureSessionResult.AlreadyActive,
                    EnsureSessionResult.Refreshed,
                    -> {
                        // The device answered the passkey exchange, so it is the user's own: remember it for good.
                        remoteAdminKnown.markKnown(destNum)
                        destination()?.let { _navigationEvents.trySend(it) }
                    }

                    EnsureSessionResult.Disconnected -> {
                        val text = Res.string.connect_radio_for_remote_admin
                        snackbarManager.showSnackbar(resolveUiText(UiText.Resource(text)))
                    }

                    EnsureSessionResult.Timeout ->
                        snackbarManager.showSnackbar(
                            resolveUiText(UiText.Resource(Res.string.remote_admin_unreachable)),
                        )

                    is EnsureSessionResult.Rejected ->
                        snackbarManager.showSnackbar(
                            resolveUiText(UiText.Resource(remoteAdminRefusalText(result.routingError))),
                        )
                }
            } catch (e: RadioRequestRejectedException) {
                showNodeRequestFailure(e, RADIO_REJECTION_LOG_MESSAGE, snackbarManager, resolveUiText)
            } catch (e: LocalNodeUnavailableException) {
                showNodeRequestFailure(e, LOCAL_NODE_UNAVAILABLE_LOG_MESSAGE, snackbarManager, resolveUiText)
            } finally {
                isEnsuringSession.value = false
            }
        }
    }

    /**
     * Shows [NodeDetailUiState.showNarrowBandWarning] when remote admin is opened on [destNum] and the
     * locally-connected radio's LoRa channel is wider than [NARROW_BAND_WARNING_THRESHOLD_KHZ] — but only inside
     * Świętokrzyskie: either the node being configured has a position there, or this phone is there. The node is
     * checked first so the phone's location is only fetched when it is needed. Unthrottled: shown every time remote
     * admin is opened in the region. Separate from the general notice shown at random by the main screen.
     */
    private fun checkNarrowBandWarning(destNum: Int) {
        val lora = localConfig.value.lora ?: return
        val regionInfo = RegionInfo.fromRegionCode(lora.region)
        val wide = lora.effectiveBandwidthKHz(regionInfo) > NARROW_BAND_WARNING_THRESHOLD_KHZ
        if (!wide || !lora.isInPolishWideBand()) return

        safeLaunch(tag = "checkNarrowBandWarning") {
            val node = getNodeDetailsUseCase(destNum).first().node
            val nodeInside =
                node?.validPosition != null && SwietokrzyskieRegion.polygon.contains(node.latitude, node.longitude)
            val inside =
                nodeInside ||
                    locationService.getCurrentLocation()?.let {
                        SwietokrzyskieRegion.polygon.contains(it.latitude, it.longitude)
                    } == true
            if (inside) narrowBandWarningFlow.value = true
        }
    }

    /** Dismisses the narrow-band warning dialog after its close button becomes enabled. */
    fun dismissNarrowBandWarning() {
        narrowBandWarningFlow.value = false
    }

    fun setNodeNotes(nodeNum: Int, notes: String) {
        safeLaunch(tag = "setNodeNotes") { nodeManagementActions.setNodeNotes(nodeNum, notes) }
    }

    fun setNodeDisplayName(nodeNum: Int, displayName: String) {
        safeLaunch(tag = "setNodeDisplayName") { nodeManagementActions.setNodeDisplayName(nodeNum, displayName) }
    }

    /** Returns the type-safe navigation route for a direct message to this node. */
    fun getDirectMessageRoute(node: Node, ourNode: Node?): String {
        val hasPKC = ourNode?.hasPKC == true && node.hasPKC
        val channel = if (hasPKC) NodeAddress.PKC_CHANNEL_INDEX else node.channel
        return "${channel}${node.user.id}"
    }

    private companion object {
        /** LoRa channel bandwidths above this are considered "wide" (the 250 kHz Long/Medium/Short presets). */
        const val NARROW_BAND_WARNING_THRESHOLD_KHZ = 200f
    }
}
