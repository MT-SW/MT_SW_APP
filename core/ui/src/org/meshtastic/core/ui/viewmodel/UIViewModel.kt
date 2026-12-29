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
@file:Suppress("ReturnCount", "UnusedPrivateProperty")

package org.meshtastic.core.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation3.runtime.NavKey
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.binding
import dev.zacsweers.metrox.viewmodel.ViewModelKey
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.mapNotNull
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.jetbrains.compose.resources.StringResource
import org.meshtastic.core.common.util.CommonUri
import org.meshtastic.core.common.util.LocaleUnitsProvider
import org.meshtastic.core.common.util.MeasurementSystem
import org.meshtastic.core.common.util.currentLocaleCode
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.model.ContactKey
import org.meshtastic.core.model.EventFirmwareEdition
import org.meshtastic.core.model.MeshActivity
import org.meshtastic.core.model.MyNodeInfo
import org.meshtastic.core.model.NodePresence
import org.meshtastic.core.model.RegionInfo
import org.meshtastic.core.model.TracerouteMapAvailability
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.model.asDeviceVersion
import org.meshtastic.core.model.effectiveBandwidthKHz
import org.meshtastic.core.model.evaluateTracerouteMapAvailability
import org.meshtastic.core.model.geofence.GeofencePolygon
import org.meshtastic.core.model.geofence.SwietokrzyskieRegion
import org.meshtastic.core.model.isInPolishWideBand
import org.meshtastic.core.model.noiseFloorOrNull
import org.meshtastic.core.model.service.TracerouteResponse
import org.meshtastic.core.model.util.MESHTASTIC_HOST
import org.meshtastic.core.model.util.dispatchMeshtasticUri
import org.meshtastic.core.model.util.isOtaStatusNotification
import org.meshtastic.core.navigation.ContactsRoute
import org.meshtastic.core.navigation.DEEP_LINK_BASE_URI
import org.meshtastic.core.navigation.DeepLinkRouter
import org.meshtastic.core.navigation.TopLevelDestination
import org.meshtastic.core.repository.DeviceSwitcher
import org.meshtastic.core.repository.EventFirmwareRepository
import org.meshtastic.core.repository.FirmwareReleaseRepository
import org.meshtastic.core.repository.FirmwareUpdateStatusRepository
import org.meshtastic.core.repository.LocationService
import org.meshtastic.core.repository.LockdownCoordinator
import org.meshtastic.core.repository.LockdownPassphraseStore
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.core.repository.MeshNotificationManager
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.NodeRestartTracker
import org.meshtastic.core.repository.PacketRepository
import org.meshtastic.core.repository.RadioConfigRepository
import org.meshtastic.core.repository.RadioController
import org.meshtastic.core.repository.RadioInterfaceService
import org.meshtastic.core.repository.ServiceRepository
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.core.repository.nodePresenceFlow
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.client_notification
import org.meshtastic.core.resources.compromised_keys
import org.meshtastic.core.resources.getStringSuspend
import org.meshtastic.core.resources.import_pending_contact_connect
import org.meshtastic.core.ui.component.ScrollToTopEvent
import org.meshtastic.core.ui.theme.AppFontSettings
import org.meshtastic.core.ui.theme.AppUiOptions
import org.meshtastic.core.ui.theme.FontSettings
import org.meshtastic.core.ui.util.AlertManager
import org.meshtastic.core.ui.util.ComposableContent
import org.meshtastic.core.ui.util.SnackbarManager
import org.meshtastic.core.ui.util.TabRepress
import org.meshtastic.proto.ChannelSet
import org.meshtastic.proto.ClientNotification
import org.meshtastic.proto.Config
import org.meshtastic.proto.Config.LoRaConfig.ModemPreset
import org.meshtastic.proto.LocalConfig
import org.meshtastic.proto.SharedContact
import org.meshtastic.sdk.ConnectionState
import kotlin.random.Random

private const val TAB_OPENED_EVENT_DELAY_MS = 150L

/**
 * The preset to rate signal quality against. With a manual (non-preset) configuration `modem_preset` is only a leftover
 * default, so the bandwidth decides: up to 62.5 kHz is rated as Narrow, up to 125 kHz as Lite, the fast or slow one by
 * its spreading factor (the slow one from SF8 / SF10 up). A wider manual configuration is rated as the standard preset
 * with the same spreading factor ([presetForSpreadingFactor]), since the demodulation floor depends on it alone.
 */
internal fun Config.LoRaConfig.effectiveModemPreset(): Config.LoRaConfig.ModemPreset = when {
    use_preset -> modem_preset

    bandwidth in 1..NARROW_MAX_BANDWIDTH_KHZ ->
        if (spread_factor in 1..NARROW_FAST_SPREADING_FACTOR) {
            Config.LoRaConfig.ModemPreset.NARROW_FAST
        } else {
            Config.LoRaConfig.ModemPreset.NARROW_SLOW
        }

    bandwidth in 1..LITE_MAX_BANDWIDTH_KHZ ->
        if (spread_factor in 1..LITE_FAST_SPREADING_FACTOR) {
            Config.LoRaConfig.ModemPreset.LITE_FAST
        } else {
            Config.LoRaConfig.ModemPreset.LITE_SLOW
        }

    else -> presetForSpreadingFactor(spread_factor)
}

/**
 * The standard preset that runs [spreadingFactor], as firmware picks it: 5 through 12, anything else as 11. SF5 and SF6
 * have no standard preset and are rated as SF7, the nearest one.
 */
internal fun presetForSpreadingFactor(spreadingFactor: Int): Config.LoRaConfig.ModemPreset = when (spreadingFactor) {
    in SF_LOWEST..SF_SHORT_FAST -> Config.LoRaConfig.ModemPreset.SHORT_FAST
    SF_SHORT_SLOW -> Config.LoRaConfig.ModemPreset.SHORT_SLOW
    SF_MEDIUM_FAST -> Config.LoRaConfig.ModemPreset.MEDIUM_FAST
    SF_MEDIUM_SLOW -> Config.LoRaConfig.ModemPreset.MEDIUM_SLOW
    SF_LONG_SLOW -> Config.LoRaConfig.ModemPreset.LONG_SLOW
    else -> Config.LoRaConfig.ModemPreset.LONG_FAST
}

private const val SF_LOWEST = 5
private const val SF_SHORT_FAST = 7
private const val SF_SHORT_SLOW = 8
private const val SF_MEDIUM_FAST = 9
private const val SF_MEDIUM_SLOW = 10
private const val SF_LONG_SLOW = 12
private const val NARROW_FAST_SPREADING_FACTOR = SF_SHORT_FAST
private const val LITE_FAST_SPREADING_FACTOR = SF_MEDIUM_FAST
private const val NARROW_MAX_BANDWIDTH_KHZ = 64
private const val LITE_MAX_BANDWIDTH_KHZ = 130

/**
 * Shared base for the application-level ViewModel.
 *
 * Contains all platform-independent state and actions (themes, alerts, connection state, firmware checks, traceroute,
 * shared contacts, channel sets, unread counts, etc.).
 */
@ViewModelKey
@ContributesIntoMap(AppScope::class, binding<ViewModel>())
@OptIn(ExperimentalCoroutinesApi::class)
@Suppress("LongParameterList", "TooManyFunctions")
class UIViewModel(
    private val nodeDB: NodeRepository,
    protected val serviceRepository: ServiceRepository,
    private val radioController: RadioController,
    private val deviceSwitcher: DeviceSwitcher,
    private val lockdownCoordinator: LockdownCoordinator,
    radioInterfaceService: RadioInterfaceService,
    meshLogRepository: MeshLogRepository,
    firmwareReleaseRepository: FirmwareReleaseRepository,
    eventFirmwareRepository: EventFirmwareRepository,
    private val firmwareUpdateStatusRepository: FirmwareUpdateStatusRepository,
    private val uiPrefs: UiPrefs,
    private val serviceNotifications: MeshNotificationManager,
    private val radioConfigRepository: RadioConfigRepository,
    private val locationService: LocationService,
    packetRepository: PacketRepository,
    val alertManager: AlertManager,
    val snackbarManager: SnackbarManager,
    nodeRestartTracker: NodeRestartTracker,
    localeUnitsProvider: LocaleUnitsProvider,
    private val pendingRequests: PendingAppRequests,
) : ViewModel() {

    /** True while the connected node is expected to be mid-restart (reboot-applying config save or reboot command). */
    val nodeRestartExpected: StateFlow<Boolean> = nodeRestartTracker.restartExpected

    val navigationDeepLink: SharedFlow<List<NavKey>> = pendingRequests.navigation

    /**
     * Clears the buffered deep link once its collector has applied it to the backstack.
     *
     * [navigationDeepLink] replays its last value so a deep link emitted before the collector subscribes (e.g. on cold
     * start) isn't lost. But the pending request is held app-wide and outlives configuration changes, while the
     * collecting `LaunchedEffect` does not — without this, a device rotation after a deep link re-subscribes and
     * replays the same value, duplicate-appending it onto [MultiBackstack]'s current tab.
     */
    fun onDeepLinkHandled() {
        pendingRequests.clearNavigation()
    }

    /**
     * Unified handler for all Meshtastic deep links and OS intents.
     *
     * This method orchestrates two distinct types of URI handling:
     * 1. **Navigation:** First attempts to parse the URI into a typed [NavKey] backstack via [DeepLinkRouter]. If
     *    successful, navigates the user to the target screen.
     * 2. **Data Import:** If navigation fails, falls back to legacy contact/channel parsing via
     *    [dispatchMeshtasticUri]. This triggers import dialogs for shared nodes or channel configurations.
     */
    fun handleDeepLink(uri: CommonUri, onInvalid: () -> Unit = {}) {
        // A notification from a device kept in the background carries that device: the app switches to it first.
        uri.getQueryParameter("device")?.takeIf { it.isNotBlank() }?.let { deviceSwitcher.switchTo(it) }
        // Try navigation routing first
        val navKeys = DeepLinkRouter.route(uri)
        if (navKeys != null) {
            val chat = navKeys.filterIsInstance<ContactsRoute.Messages>().lastOrNull()
            Logger.i {
                "Link: ${navKeys.last()::class.simpleName}" +
                    chat?.let { " (${ContactKey(it.contactKey).logLabel})" }.orEmpty()
            }
            pendingRequests.navigate(navKeys)
            return
        }

        // Fallback to channel/contact importing
        uri.dispatchMeshtasticUri(
            onContact = { setSharedContactRequested(it) },
            onChannel = { setRequestChannelSet(it) },
            onInvalid = {
                Logger.w { "Import URI rejected: ${uri.toSanitizedImportSummary()}" }
                onInvalid()
            },
        )
    }

    val theme: StateFlow<Int> = uiPrefs.theme

    val uiScale: StateFlow<Int> = uiPrefs.uiScale

    // The typeface settings reach the theme through one shared holder, so no platform entry point needs to pass them.
    @Suppress("unused")
    private val fontSync =
        combine(
            uiPrefs.fontFamily,
            uiPrefs.fontWeightShift,
            uiPrefs.fontSizePercent,
            uiPrefs.fontEmphasizedFamily,
            uiPrefs.fontEmphasizedWeightShift,
        ) { family, weight, size, strongFamily, strongWeight ->
            Logger.i {
                "Czcionki: zwykłe waga $weight, wyróżnione waga $strongWeight, " +
                    "osobna czcionka wyróżnionych: ${strongFamily.isNotBlank()}, rozmiar $size"
            }
            FontSettings(family, weight, size, strongFamily, strongWeight)
        }
            .onEach { AppFontSettings.state.value = it }
            .launchIn(viewModelScope)

    // The look-of-the-elements options reach every screen through one shared holder, like the typeface settings.
    @Suppress("unused")
    private val optionsSync =
        uiPrefs.uiOptions.map { UiOptions(it) }.onEach { AppUiOptions.state.value = it }.launchIn(viewModelScope)

    // The settings in effect are written to the log at start and at every change, so a report shows the state the app
    // was in. Only the values of the look and feature switches are written, never anything of the person.
    @Suppress("unused")
    private val settingsLog =
        combine(
            combine(uiPrefs.theme, uiPrefs.uiScale, uiPrefs.fontFamily, uiPrefs.fontSizePercent) { a, b, c, d ->
                "theme=$a scale=$b font=$c fontSize=$d"
            },
            combine(uiPrefs.floatingNavBar, uiPrefs.translatorEnabled, uiPrefs.assistantEnabled) { a, b, c ->
                "floatingNavBar=$a translator=$b assistant=$c"
            },
        ) { a, b ->
            "$a $b"
        }
            .distinctUntilChanged()
            .onEach { Logger.i(tag = "Settings") { "Settings in effect: $it" } }
            .launchIn(viewModelScope)

    /** Whether the bottom navigation is the floating rounded bar (the default) or the classic bar. */
    val floatingNavBar: StateFlow<Boolean> = uiPrefs.floatingNavBar

    /** Whether the offline translator is on; with [assistantEnabled] it decides whether the AI tab is shown. */
    val translatorEnabled: StateFlow<Boolean> = uiPrefs.translatorEnabled

    val assistantEnabled: StateFlow<Boolean> = uiPrefs.assistantEnabled

    val locale: StateFlow<String> = uiPrefs.locale

    fun setLocale(languageTag: String) = uiPrefs.setLocale(languageTag)

    val measurementSystem: StateFlow<MeasurementSystem> = localeUnitsProvider.measurementSystem

    /** The connected device's active modem preset; distinct so it only changes when the preset itself does. */
    val modemPreset: StateFlow<ModemPreset?> =
        radioConfigRepository.localConfigFlow
            .map { it.lora?.effectiveModemPreset() }
            .distinctUntilChanged()
            .stateInWhileSubscribed(initialValue = null)

    /** The connected device's own noise floor in dBm, null until it reports one. */
    val noiseFloor: StateFlow<Int?> =
        nodeDB.localStats.map { it.noiseFloorOrNull }.distinctUntilChanged().stateInWhileSubscribed(initialValue = null)

    /** Opt-out for applying an event edition's ambient theme (accent + typeface) app-wide. */
    val eventThemeEnabled: StateFlow<Boolean> = uiPrefs.eventThemeEnabled

    fun setEventThemeEnabled(enabled: Boolean) = uiPrefs.setEventThemeEnabled(enabled)

    val firmwareEdition = meshLogRepository.getMyNodeInfo().map { nodeInfo -> nodeInfo?.firmware_edition }

    val eventEdition: StateFlow<EventFirmwareEdition?> =
        combine(firmwareEdition, connectionState) { edition, state ->
            edition?.name?.takeIf { state is ConnectionState.Connected }
        }
            .distinctUntilChanged()
            // Observe rather than read once, so a manifest refresh that lands after connecting reaches the branding
            // already on screen instead of waiting for a reconnect.
            .flatMapLatest { editionName ->
                editionName?.let { eventFirmwareRepository.observeEdition(it) } ?: flowOf(null)
            }
            .stateInWhileSubscribed(initialValue = null)

    val clientNotification: StateFlow<ClientNotification?> = serviceRepository.clientNotification

    fun clearClientNotification(notification: ClientNotification) {
        serviceRepository.clearClientNotification()
        serviceNotifications.clearClientNotification(notification)
    }

    val lockdownState = serviceRepository.lockdownState
    val lockdownTokenInfo = serviceRepository.lockdownTokenInfo

    fun sendLockdownUnlock(
        passphrase: String,
        bootTtl: Int = DEFAULT_BOOT_TTL,
        hourTtl: Int = 0,
        maxSessionSeconds: Int = 0,
        disable: Boolean = false,
    ): Boolean = lockdownCoordinator.submitPassphrase(passphrase, bootTtl, hourTtl, maxSessionSeconds, disable)

    fun sendLockNow(): Boolean = lockdownCoordinator.lockNow()

    fun clearLockdownState() {
        serviceRepository.clearLockdownState()
    }

    /** Emits events for mesh network send/receive activity. */
    val meshActivity: Flow<MeshActivity> = radioInterfaceService.meshActivity

    /**
     * MT_SW: the last activity status of every node that shares one, read from the logged answers; empty while the icon
     * is switched off. Provided to the node list as LocalNodePresence.
     */
    val nodePresence: StateFlow<Map<Int, NodePresence>> =
        uiPrefs.uiOptions
            .map { UiOptions(it).flag(UiOptions.PRESENCE_SHOW) }
            .distinctUntilChanged()
            .flatMapLatest { show ->
                if (!show) {
                    flowOf(emptyMap())
                } else {
                    meshLogRepository.nodePresenceFlow()
                }
            }
            .distinctUntilChanged()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyMap())

    val currentDeviceAddressFlow: StateFlow<String?> = radioInterfaceService.currentDeviceAddressFlow

    val scrollToTopEventFlow: Flow<ScrollToTopEvent>
        field: MutableSharedFlow<ScrollToTopEvent> =
        MutableSharedFlow(extraBufferCapacity = 1, onBufferOverflow = BufferOverflow.DROP_OLDEST)

    fun emitScrollToTopEvent(event: ScrollToTopEvent) {
        scrollToTopEventFlow.tryEmit(event)
    }

    /**
     * The button of the already open tab was pressed again; [delayed] when its first screen has to be rebuilt first.
     */
    fun emitTabRepress(destination: TopLevelDestination, delayed: Boolean) {
        if (!delayed) {
            TabRepress.events.tryEmit(destination)
            return
        }
        viewModelScope.launch {
            delay(TAB_OPENED_EVENT_DELAY_MS)
            TabRepress.events.tryEmit(destination)
        }
    }

    /** Same, but after the screen of a tab that was just opened has had time to start listening. */
    fun emitScrollToTopEventDelayed(event: ScrollToTopEvent) {
        viewModelScope.launch {
            delay(TAB_OPENED_EVENT_DELAY_MS)
            scrollToTopEventFlow.tryEmit(event)
        }
    }

    fun tracerouteMapAvailability(forwardRoute: List<Int>, returnRoute: List<Int>): TracerouteMapAvailability =
        evaluateTracerouteMapAvailability(
            forwardRoute = forwardRoute,
            returnRoute = returnRoute,
            positionedNodeNums =
            nodeDB.nodeDBbyNum.value.values.filter { it.validPosition != null }.map { it.num }.toSet(),
        )

    fun showAlert(
        title: String? = null,
        titleRes: StringResource? = null,
        message: String? = null,
        messageRes: StringResource? = null,
        composableMessage: ComposableContent? = null,
        html: String? = null,
        onConfirm: (() -> Unit)? = {},
        onDismiss: (() -> Unit)? = null,
        confirmText: String? = null,
        confirmTextRes: StringResource? = null,
        dismissText: String? = null,
        dismissTextRes: StringResource? = null,
        choices: Map<String, () -> Unit> = emptyMap(),
        compact: Boolean = false,
    ) {
        alertManager.showAlert(
            title = title,
            titleRes = titleRes,
            message = message,
            messageRes = messageRes,
            composableMessage = composableMessage,
            html = html,
            onConfirm = onConfirm,
            onDismiss = onDismiss,
            confirmText = confirmText,
            confirmTextRes = confirmTextRes,
            dismissText = dismissText,
            dismissTextRes = dismissTextRes,
            choices = choices,
            compact = compact,
        )
    }

    fun dismissAlert() {
        alertManager.dismissAlert()
    }

    fun showSnackbar(message: String, actionLabel: String? = null, onAction: (() -> Unit)? = null) {
        snackbarManager.showSnackbar(message = message, actionLabel = actionLabel, onAction = onAction)
    }

    fun setDeviceAddress(address: String) {
        safeLaunch(tag = "setDeviceAddress") { radioController.setDeviceAddress(address) }
    }

    val unreadMessageCount =
        packetRepository.getUnreadCountTotal().map { it.coerceAtLeast(0) }.stateInWhileSubscribed(initialValue = 0)

    // hardware info about our local device (can be null)
    val myNodeInfo: StateFlow<MyNodeInfo?>
        get() = nodeDB.myNodeInfo

    init {
        serviceRepository.errorMessage
            .filterNotNull()
            .onEach {
                showAlert(
                    titleRes = Res.string.client_notification,
                    message = it,
                    onConfirm = { serviceRepository.clearErrorMessage() },
                )
            }
            .launchIn(viewModelScope)

        serviceRepository.clientNotification
            .filterNotNull()
            .onEach { notification ->
                val firmwareUpdateStatus = firmwareUpdateStatusRepository.status.value
                if (notification.isOtaStatusNotification() && firmwareUpdateStatus.isOtaUpdateActive) {
                    Logger.i { "Suppressing OTA status ClientNotification generic alert during firmware update" }
                    if (!firmwareUpdateStatus.isAwaitingOtaStatus) {
                        clearClientNotification(notification)
                    }
                    return@onEach
                }
                val isCompromised = notification.low_entropy_key != null || notification.duplicated_public_key != null
                showAlert(
                    titleRes = Res.string.client_notification,
                    message =
                    if (isCompromised) getStringSuspend(Res.string.compromised_keys) else notification.message,
                    onConfirm = {
                        // Action for compromised keys should be handled via a callback or event
                        clearClientNotification(notification)
                    },
                    onDismiss = { clearClientNotification(notification) },
                )
            }
            .launchIn(viewModelScope)

        Logger.d { "UIViewModel created" }
    }

    val sharedContactRequested: StateFlow<SharedContact?> = pendingRequests.sharedContact

    fun setSharedContactRequested(contact: SharedContact?) {
        pendingRequests.setSharedContact(contact)
        if (contact != null) notifyImportPendingIfNotConnected(Res.string.import_pending_contact_connect)
    }

    /**
     * The import dialogs in `SharedDialogs` only render while [ConnectionState.Connected], so a QR scanned while
     * disconnected would otherwise queue silently with no feedback.
     */
    private fun notifyImportPendingIfNotConnected(messageRes: StringResource) {
        if (connectionState.value is ConnectionState.Connected) return
        safeLaunch(tag = "notifyImportPending") { snackbarManager.showSnackbar(message = getStringSuspend(messageRes)) }
    }

    /** Clears the pending shared contact request. */
    fun clearSharedContactRequested() {
        pendingRequests.setSharedContact(null)
    }

    /** Canonical app-level connection state, sourced from [ServiceRepository.connectionState]. */
    val connectionState
        get() = serviceRepository.connectionState

    val requestChannelSet: StateFlow<ChannelSet?> = pendingRequests.channelSet

    /** Identifies the pending channel request, distinct even when the same link arrives twice. */
    val requestChannelId: StateFlow<Int> = pendingRequests.channelRequestId

    fun setRequestChannelSet(channelSet: ChannelSet?) {
        pendingRequests.setChannelSet(channelSet)
    }

    val latestStableFirmwareRelease = firmwareReleaseRepository.stableRelease.mapNotNull { it?.asDeviceVersion() }

    /** Clears the pending channel set import request. */
    fun clearRequestChannelUrl() {
        pendingRequests.setChannelSet(null)
    }

    override fun onCleared() {
        super.onCleared()
        Logger.d { "UIViewModel cleared" }
    }

    val tracerouteResponse: Flow<TracerouteResponse?>
        get() = serviceRepository.tracerouteResponse

    fun clearTracerouteResponse() {
        serviceRepository.clearTracerouteResponse()
    }

    val neighborInfoResponse: StateFlow<String?> = serviceRepository.neighborInfoResponse

    fun clearNeighborInfoResponse() {
        serviceRepository.clearNeighborInfoResponse()
    }

    /** False until the node table's first load, which an empty table also completes. */
    val nodesLoaded: StateFlow<Boolean> = nodeDB.getNodes().map { true }.stateInWhileSubscribed(initialValue = false)

    val appIntroCompleted: StateFlow<Boolean> = uiPrefs.appIntroCompleted

    fun onAppIntroCompleted() {
        // A new installation gets the whole list of what the app has over the original, once the person has finished
        // the first setup (see WhatsNewHost).
        if (!uiPrefs.appIntroCompleted.value) uiPrefs.setWhatsNewFull(true)
        uiPrefs.setAppIntroCompleted(true)
    }

    /** Prefs behind the one-time notice about machine translation. */
    val translationNoticeLanguage: StateFlow<String?> = uiPrefs.translationNoticeLanguage

    /** The language chosen in the app settings (empty: the language of the system). */
    val chosenLanguage: StateFlow<String> = uiPrefs.locale

    fun onTranslationNoticeLanguage(language: String) = uiPrefs.setTranslationNoticeLanguage(language)

    /** Prefs behind the "what's new" list. */
    val whatsNewSeenBuild: StateFlow<String?> = uiPrefs.whatsNewSeenBuild
    val whatsNewSeenStable: StateFlow<Int> = uiPrefs.whatsNewSeenStable
    val whatsNewFull: StateFlow<Boolean> = uiPrefs.whatsNewFull

    /** The list was shown (and closed): the person is not shown it again for this build. */
    fun onWhatsNewShown(buildKey: String, stableRelease: Int?) {
        uiPrefs.setWhatsNewSeenBuild(buildKey)
        if (stableRelease != null) uiPrefs.setWhatsNewSeenStable(stableRelease)
        uiPrefs.setWhatsNewFull(false)
    }

    /** Null while the stored value is still being read; 0 when the terms were never accepted. */
    val dataNoticeAcceptedAt: StateFlow<Long?> = uiPrefs.dataNoticeAcceptedAt

    fun onDataNoticeAccepted() {
        uiPrefs.setDataNoticeAcceptedAt(nowMillis)
    }

    /**
     * Snapshot of the locally-connected radio's config, used to check its LoRa channel bandwidth. Started eagerly (not
     * `stateInWhileSubscribed`) since [checkNarrowBandWarningThrottled] only ever reads [StateFlow.value] directly and
     * never collects it — a lazily-started, subscriber-gated flow would never actually receive an update.
     */
    private val localConfig: StateFlow<LocalConfig> =
        radioConfigRepository.localConfigFlow.stateIn(
            viewModelScope,
            SharingStarted.Eagerly,
            LocalConfig.Builder().build(),
        )

    private val narrowBandWarningFlow = MutableStateFlow(false)

    /** True when the narrow-band LoRa channel warning dialog should be shown. */
    val showNarrowBandWarning: StateFlow<Boolean> = narrowBandWarningFlow.asStateFlow()

    /**
     * Checks, on a foreground app-open/resume, whether this general NarrowFast/NarrowSlow notice should be shown: the
     * locally-connected radio's LoRa channel must be wide (>[NARROW_BAND_WARNING_THRESHOLD_KHZ]), its region must be
     * [RegionInfo.EU_868] or [RegionInfo.EU_N_868] (the presets this notice talks about), and EITHER the app's language
     * is Polish OR the phone is physically within [POLAND_REGION] — checked in that order so a Polish-language user
     * never pays for a location fetch.
     *
     * Shown at random, not on a clock: a due time is stored, and each time the notice is shown (and on the very first
     * run after install, when nothing is stored yet) the next one is set a random
     * [NARROW_BAND_WARNING_MIN_GAP_MILLIS]..[NARROW_BAND_WARNING_MAX_GAP_MILLIS] ahead, so it comes up at an
     * unpredictable hour. The next time is stored only when the dialog is closed, so if the due time passes while the
     * app is closed (or the dialog is still open when it is killed), it appears on the next launch. Foreground-only by
     * design — no background/WorkManager check. Unrelated to the separate notice shown when remote admin is opened from
     * Node Details.
     */
    fun checkNarrowBandWarningThrottled() {
        viewModelScope.launch { performNarrowBandCheck() }
    }

    private val narrowBandScheduleLock = Mutex()

    /** Stores when the general notice may next appear: a random gap from [now]. */
    private suspend fun scheduleNextNarrowBandWarning(now: Long) {
        val gap = Random.nextLong(NARROW_BAND_WARNING_MIN_GAP_MILLIS, NARROW_BAND_WARNING_MAX_GAP_MILLIS + 1)
        uiPrefs.setNextNarrowBandWarningMillis(now + gap)
    }

    private suspend fun performNarrowBandCheck() = narrowBandScheduleLock.withLock {
        val now = nowMillis
        val due = uiPrefs.nextNarrowBandWarningMillis()
        if (due == 0L) {
            // First run after install: start the clock now, so nothing appears straight after the first launch.
            scheduleNextNarrowBandWarning(now)
            return@withLock
        }
        if (now < due) return@withLock

        showNarrowBandWarningIfApplicable(now)
    }

    private suspend fun showNarrowBandWarningIfApplicable(now: Long) {
        val lora = localConfig.value.lora ?: return
        val regionInfo = RegionInfo.fromRegionCode(lora.region)
        if (lora.effectiveBandwidthKHz(regionInfo) <= NARROW_BAND_WARNING_THRESHOLD_KHZ) return
        if (!lora.isInPolishWideBand()) return

        val isPolishLanguage = currentLocaleCode() == "pl"
        val isInPoland =
            isPolishLanguage ||
                run {
                    val location = locationService.getCurrentLocation() ?: return
                    POLAND_REGION.contains(location.latitude, location.longitude)
                }
        if (!isInPoland) return

        // The next time is scheduled when the dialog is closed (see [dismissNarrowBandWarning]), not here.
        uiPrefs.setLastNarrowBandWarningShownMillis(now)
        narrowBandWarningFlow.value = true
    }

    /** Dismisses the narrow-band warning dialog after its close button becomes enabled. */
    fun dismissNarrowBandWarning() {
        narrowBandWarningFlow.value = false
        viewModelScope.launch { narrowBandScheduleLock.withLock { scheduleNextNarrowBandWarning(nowMillis) } }
    }

    private val regionWarningFlow = MutableStateFlow(false)

    /** True when the Świętokrzyskie region warning dialog should be shown. */
    val showRegionWarning: StateFlow<Boolean> = regionWarningFlow.asStateFlow()

    /**
     * Checks (on a foreground app-open/resume) whether the phone is physically within the Świętokrzyskie region while
     * the locally-connected radio's LoRa channel is wide (>200 kHz). Fires immediately, unthrottled, the moment a
     * border crossing is detected (was outside, now inside); otherwise repeats at a random hour, offset by
     * [REGION_WARNING_OFFSET_FROM_NARROW_BAND_MILLIS] from the NarrowFast dialog's own schedule so the two don't show
     * back-to-back. On trigger, navigates to the LoRa settings screen first so the preset picker is already on screen
     * when the dialog appears.
     */
    fun checkRegionWarningThrottled() {
        viewModelScope.launch { performRegionCheck() }
    }

    private val regionWarningLock = Mutex()

    /** Stores when the repeat reminder may next appear, at an unpredictable hour. */
    private suspend fun scheduleNextRegionWarning(now: Long) {
        val gap = Random.nextLong(REGION_WARNING_MIN_GAP_MILLIS, REGION_WARNING_MAX_GAP_MILLIS + 1)
        uiPrefs.setNextRegionWarningMillis(now + gap)
    }

    private suspend fun performRegionCheck() = regionWarningLock.withLock {
        val lora = localConfig.value.lora ?: return@withLock
        val regionInfo = RegionInfo.fromRegionCode(lora.region)
        if (lora.effectiveBandwidthKHz(regionInfo) <= NARROW_BAND_WARNING_THRESHOLD_KHZ) return@withLock
        if (!lora.isInPolishWideBand()) {
            Logger.d { "Channel notice skipped: radio outside the 869.4-869.65 MHz band" }
            return@withLock
        }

        val location = locationService.getCurrentLocation() ?: return@withLock
        val isInside = SwietokrzyskieRegion.polygon.contains(location.latitude, location.longitude)
        val wasInside = uiPrefs.wasInsideSwietokrzyskieRegion.value
        if (isInside != wasInside) uiPrefs.setWasInsideSwietokrzyskieRegion(isInside)
        if (!isInside) return@withLock

        val now = nowMillis
        val justCrossed = !wasInside
        val periodicDue = now >= uiPrefs.nextRegionWarningMillis()
        val clearOfNarrowBand =
            now - uiPrefs.lastNarrowBandWarningShownMillis.value >= REGION_WARNING_OFFSET_FROM_NARROW_BAND_MILLIS

        if (justCrossed || (periodicDue && clearOfNarrowBand)) {
            // Stays due until the dialog is closed, so a crossing or a due reminder is not lost if the app is killed
            // while the dialog is open; [dismissRegionWarning] schedules the next one.
            uiPrefs.setNextRegionWarningMillis(now)
            uiPrefs.setLastRegionWarningShownMillis(now)
            handleDeepLink(CommonUri.parse("$DEEP_LINK_BASE_URI/lora"))
            regionWarningFlow.value = true
        }
    }

    /** Dismisses the region warning dialog after its close button becomes enabled. */
    fun dismissRegionWarning() {
        regionWarningFlow.value = false
        viewModelScope.launch { regionWarningLock.withLock { scheduleNextRegionWarning(nowMillis) } }
    }

    private var periodicRegionCheckJob: Job? = null

    /**
     * Starts re-checking the region every [REGION_CHECK_INTERVAL_MILLIS] while the app is in the foreground, so a
     * border crossing is caught even if the user never leaves/reopens the app (i.e. no `onResume` ever fires again on
     * its own). Call from `onResume`/`onStart`; pair with [stopPeriodicRegionCheck] on pause/stop so this never runs
     * while backgrounded.
     */
    fun startPeriodicRegionCheck() {
        if (periodicRegionCheckJob?.isActive == true) return
        periodicRegionCheckJob = viewModelScope.launch {
            while (isActive) {
                performRegionCheck()
                delay(REGION_CHECK_INTERVAL_MILLIS)
            }
        }
    }

    /** Stops the periodic foreground re-check; call when the app leaves the foreground. */
    fun stopPeriodicRegionCheck() {
        periodicRegionCheckJob?.cancel()
        periodicRegionCheckJob = null
    }

    companion object {
        private const val DEFAULT_BOOT_TTL = LockdownPassphraseStore.DEFAULT_BOOTS
        private const val NARROW_BAND_WARNING_THRESHOLD_KHZ = 200f

        /** Shortest gap before the general notice comes back... */
        private const val NARROW_BAND_WARNING_MIN_GAP_MILLIS = 21 * 24 * 60 * 60 * 1000L

        /** ...and the longest. */
        private const val NARROW_BAND_WARNING_MAX_GAP_MILLIS = 35 * 24 * 60 * 60 * 1000L

        /**
         * Simplified national border for Poland (214 vertices, simplified union of all 16 voivodeship polygons from the
         * ppatrzyk/polska-geojson dataset) — (lat, lon) pairs, connects back to the first vertex. Used by the general
         * NarrowFast notice, which fires nationwide rather than only inside Świętokrzyskie.
         */
        @Suppress("MagicNumber", "LargeClass")
        private val POLAND_REGION =
            GeofencePolygon(
                listOf(
                    49.6134 to 19.466,
                    49.5361 to 19.3624,
                    49.5312 to 19.2607,
                    49.4111 to 19.1916,
                    49.3952 to 18.9799,
                    49.5043 to 18.9716,
                    49.5236 to 18.8373,
                    49.5507 to 18.8592,
                    49.6768 to 18.807,
                    49.7224 to 18.6252,
                    49.8292 to 18.5689,
                    49.8616 to 18.6057,
                    49.8807 to 18.5657,
                    49.9212 to 18.5737,
                    49.8995 to 18.524,
                    49.9487 to 18.3331,
                    49.9157 to 18.3179,
                    50.066 to 18.0336,
                    50.0378 to 18.0043,
                    50.0051 to 18.0455,
                    49.9725 to 17.8686,
                    50.1127 to 17.7078,
                    50.1116 to 17.6491,
                    50.1696 to 17.6012,
                    50.2082 to 17.759,
                    50.2567 to 17.725,
                    50.2995 to 17.7521,
                    50.3226 to 17.713,
                    50.266 to 17.6121,
                    50.2637 to 17.3507,
                    50.3283 to 17.3487,
                    50.3189 to 17.2825,
                    50.3861 to 17.2038,
                    50.4477 to 16.8985,
                    50.4077 to 16.8603,
                    50.3021 to 17.0026,
                    50.23 to 17.0283,
                    50.2073 to 16.8469,
                    50.0985 to 16.6893,
                    50.1425 to 16.5801,
                    50.2204 to 16.5573,
                    50.3288 to 16.3832,
                    50.3795 to 16.3608,
                    50.3675 to 16.2792,
                    50.4321 to 16.1957,
                    50.5796 to 16.4449,
                    50.6615 to 16.3431,
                    50.6717 to 16.2357,
                    50.6272 to 16.1842,
                    50.6634 to 16.1037,
                    50.5986 to 16.0248,
                    50.6135 to 15.9864,
                    50.6302 to 16.0218,
                    50.6831 to 15.9912,
                    50.6744 to 15.861,
                    50.7553 to 15.8162,
                    50.7373 to 15.7057,
                    50.8091 to 15.4388,
                    50.7776 to 15.3748,
                    50.8381 to 15.3672,
                    50.891 to 15.2771,
                    50.9795 to 15.2741,
                    50.983 to 15.1799,
                    51.02 to 15.1718,
                    50.9903 to 15.1304,
                    51.0108 to 14.9854,
                    50.99 to 14.9682,
                    50.9671 to 15.0217,
                    50.869 to 15.0021,
                    50.8709 to 14.8227,
                    51.0501 to 14.9647,
                    51.2742 to 15.0418,
                    51.3618 to 14.965,
                    51.4713 to 14.9491,
                    51.5314 to 14.7291,
                    51.6615 to 14.7576,
                    51.821 to 14.5901,
                    51.9021 to 14.6944,
                    52.0657 to 14.7591,
                    52.1166 to 14.6816,
                    52.2355 to 14.716,
                    52.2886 to 14.5758,
                    52.395 to 14.5344,
                    52.4923 to 14.6345,
                    52.5313 to 14.6039,
                    52.573 to 14.6391,
                    52.7515 to 14.351,
                    52.8361 to 14.1234,
                    52.8881 to 14.1616,
                    52.9614 to 14.1437,
                    53.0547 to 14.3486,
                    53.2018 to 14.3773,
                    53.2623 to 14.4506,
                    53.5534 to 14.3026,
                    53.7723 to 14.2836,
                    53.9141 to 14.1853,
                    53.9162 to 14.3934,
                    54.1475 to 15.2839,
                    54.2709 to 16.0885,
                    54.5407 to 16.5299,
                    54.5917 to 16.89,
                    54.7317 to 17.2507,
                    54.8323 to 17.9678,
                    54.8353 to 18.3294,
                    54.6819 to 18.7332,
                    54.6018 to 18.8254,
                    54.7805 to 18.4496,
                    54.7464 to 18.3964,
                    54.6946 to 18.473,
                    54.6337 to 18.4689,
                    54.6362 to 18.5155,
                    54.4383 to 18.58,
                    54.3485 to 18.876,
                    54.3667 to 19.3314,
                    54.4592 to 19.6377,
                    54.3182 to 21.4461,
                    54.3542 to 22.65,
                    54.4095 to 22.8834,
                    54.3828 to 23.0102,
                    54.3124 to 23.051,
                    54.2517 to 23.3375,
                    54.1634 to 23.4755,
                    54.0658 to 23.5286,
                    53.9988 to 23.4812,
                    53.8507 to 23.552,
                    53.7678 to 23.5491,
                    53.2742 to 23.799,
                    53.1576 to 23.9183,
                    53.0841 to 23.8719,
                    52.9587 to 23.9463,
                    52.9388 to 23.9165,
                    52.7129 to 23.9386,
                    52.616 to 23.7609,
                    52.5494 to 23.4666,
                    52.2831 to 23.1783,
                    52.2266 to 23.2037,
                    52.1789 to 23.5012,
                    52.1516 to 23.4882,
                    52.0738 to 23.6529,
                    51.9919 to 23.689,
                    51.9511 to 23.6276,
                    51.8405 to 23.6001,
                    51.8004 to 23.6414,
                    51.7298 to 23.527,
                    51.6984 to 23.5604,
                    51.5344 to 23.5651,
                    51.4825 to 23.6703,
                    51.4463 to 23.6494,
                    51.4192 to 23.7028,
                    51.2918 to 23.646,
                    51.2914 to 23.6953,
                    51.2117 to 23.7396,
                    51.1506 to 23.8689,
                    51.0995 to 23.8572,
                    51.0742 to 23.9114,
                    51.0073 to 23.915,
                    50.9509 to 23.9697,
                    50.8649 to 24.1455,
                    50.8375 to 23.9896,
                    50.7951 to 23.9577,
                    50.7662 to 24.0238,
                    50.7229 to 24.017,
                    50.7206 to 24.072,
                    50.6374 to 24.0982,
                    50.4448 to 24.0345,
                    50.4121 to 23.9975,
                    50.388 to 23.727,
                    50.3316 to 23.6863,
                    50.1005 to 23.2801,
                    49.53 to 22.6408,
                    49.4951 to 22.6967,
                    49.3599 to 22.7468,
                    49.2265 to 22.7149,
                    49.2159 to 22.7477,
                    49.1748 to 22.7075,
                    49.1825 to 22.7563,
                    49.1581 to 22.7389,
                    49.0946 to 22.8928,
                    49.0667 to 22.8647,
                    49.0077 to 22.8916,
                    49.1525 to 22.2257,
                    49.1845 to 22.2225,
                    49.2252 to 22.0304,
                    49.278 to 22.0343,
                    49.3491 to 21.961,
                    49.3917 to 21.8376,
                    49.356 to 21.778,
                    49.4473 to 21.6309,
                    49.4123 to 21.4341,
                    49.4609 to 21.2775,
                    49.401 to 21.1921,
                    49.4366 to 21.124,
                    49.4183 to 21.0475,
                    49.3651 to 21.0941,
                    49.2961 to 20.9256,
                    49.3476 to 20.8653,
                    49.3438 to 20.7965,
                    49.4164 to 20.7397,
                    49.4178 to 20.6149,
                    49.3762 to 20.5762,
                    49.418 to 20.4348,
                    49.4017 to 20.3221,
                    49.3435 to 20.3142,
                    49.318 to 20.146,
                    49.1797 to 20.0882,
                    49.2365 to 19.9322,
                    49.1993 to 19.7843,
                    49.2366 to 19.7668,
                    49.2768 to 19.8228,
                    49.4107 to 19.7906,
                    49.4088 to 19.6317,
                    49.4576 to 19.6411,
                    49.4554 to 19.5815,
                    49.573 to 19.5293,
                ),
            )

        /** Gap range for the repeat region reminder. */
        private const val REGION_WARNING_MIN_GAP_MILLIS = 5 * 24 * 60 * 60 * 1000L
        private const val REGION_WARNING_MAX_GAP_MILLIS = 7 * 24 * 60 * 60 * 1000L

        /** Minimum gap kept between the NarrowFast dialog and the periodic region reminder (not the crossing one). */
        private const val REGION_WARNING_OFFSET_FROM_NARROW_BAND_MILLIS = 90 * 60 * 1000L // 1.5h

        /** How often the region is re-checked while the app stays in the foreground without a resume/pause cycle. */
        private const val REGION_CHECK_INTERVAL_MILLIS = 5 * 60 * 1000L // 5 minutes
    }
}

internal fun CommonUri.toSanitizedImportSummary(): String {
    val fragmentLength = fragment?.length ?: 0
    val hasFragment = !fragment.isNullOrBlank()
    // getQueryParameterNames throws on opaque URIs such as mailto:x
    val queryParameterCount = if (isOpaque) 0 else getQueryParameterNames().size
    // pathSegments values are not logged: a malformed channel URL can still leak structure (e.g.
    // a malformed "/e/" path). pathSegmentCount is enough to diagnose routing without exposing it.
    val schemeLength = scheme?.length ?: 0
    val meshtasticHost = host?.removePrefix("www.").equals(MESHTASTIC_HOST, ignoreCase = true)
    return "rawLength=${toString().length} schemeLength=$schemeLength " +
        "meshtasticHost=$meshtasticHost hostLength=${host?.length ?: 0} " +
        "pathSegmentCount=${pathSegments.size} hasFragment=$hasFragment " +
        "fragmentLength=$fragmentLength queryParameterCount=$queryParameterCount"
}
