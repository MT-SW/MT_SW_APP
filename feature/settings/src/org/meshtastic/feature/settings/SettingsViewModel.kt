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
package org.meshtastic.feature.settings

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.binding
import dev.zacsweers.metrox.viewmodel.ViewModelKey
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import okio.BufferedSink
import org.meshtastic.core.common.BuildConfigProvider
import org.meshtastic.core.common.database.DatabaseManager
import org.meshtastic.core.common.state.HiddenFeaturesUnlock
import org.meshtastic.core.common.util.CommonUri
import org.meshtastic.core.common.util.UnitsOverride
import org.meshtastic.core.domain.usecase.settings.ExportDataUseCase
import org.meshtastic.core.domain.usecase.settings.ExportNodeDatabaseUseCase
import org.meshtastic.core.domain.usecase.settings.IsOtaCapableUseCase
import org.meshtastic.core.domain.usecase.settings.SetMeshLogSettingsUseCase
import org.meshtastic.core.model.MyNodeInfo
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.NodeExtraMode
import org.meshtastic.core.model.NodeListDensity
import org.meshtastic.core.model.util.RANGE_TEST_PORT
import org.meshtastic.core.repository.FileService
import org.meshtastic.core.repository.MeshLogPrefs
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.NotificationPrefs
import org.meshtastic.core.repository.RadioConfigRepository
import org.meshtastic.core.repository.RadioController
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.core.ui.viewmodel.safeLaunch
import org.meshtastic.core.ui.viewmodel.stateInWhileSubscribed
import org.meshtastic.proto.LocalConfig
import org.meshtastic.sdk.ConnectionState

@ViewModelKey
@ContributesIntoMap(AppScope::class, binding<ViewModel>())
@Suppress("LongParameterList", "TooManyFunctions")
class SettingsViewModel(
    radioConfigRepository: RadioConfigRepository,
    private val radioController: RadioController,
    nodeRepository: NodeRepository,
    private val uiPrefs: UiPrefs,
    private val buildConfigProvider: BuildConfigProvider,
    private val databaseManager: DatabaseManager,
    private val meshLogPrefs: MeshLogPrefs,
    private val notificationPrefs: NotificationPrefs,
    private val setMeshLogSettingsUseCase: SetMeshLogSettingsUseCase,
    private val exportDataUseCase: ExportDataUseCase,
    private val exportNodeDatabaseUseCase: ExportNodeDatabaseUseCase,
    isOtaCapableUseCase: IsOtaCapableUseCase,
    private val fileService: FileService,
    private val hiddenFeaturesUnlock: HiddenFeaturesUnlock,
) : ViewModel() {
    val myNodeInfo: StateFlow<MyNodeInfo?> = nodeRepository.myNodeInfo

    val myNodeNum
        get() = myNodeInfo.value?.myNodeNum

    val ourNodeInfo: StateFlow<Node?> = nodeRepository.ourNodeInfo

    val isConnected =
        radioController.connectionState
            .map { it is ConnectionState.Connected }
            .stateInWhileSubscribed(initialValue = false)

    val localConfig: StateFlow<LocalConfig> =
        radioConfigRepository.localConfigFlow.stateInWhileSubscribed(initialValue = LocalConfig.Builder().build())

    val provideLocation: StateFlow<Boolean> =
        myNodeInfo
            .flatMapLatest { myNodeEntity ->
                // When myNodeInfo changes, set up emissions for the "provide-location-nodeNum" pref.
                if (myNodeEntity == null) {
                    flowOf(false)
                } else {
                    uiPrefs.shouldProvideNodeLocation(myNodeEntity.myNodeNum)
                }
            }
            .stateInWhileSubscribed(initialValue = false)

    fun startProvidingLocation() {
        radioController.startProvideLocation()
    }

    fun stopProvidingLocation() {
        radioController.stopProvideLocation()
    }

    // Process-scoped shared state so other features (e.g. the nightly firmware channel) see the same unlock.
    val hiddenFeaturesUnlocked: StateFlow<Boolean> = hiddenFeaturesUnlock.unlocked

    /** The release as named on GitHub (`v4(2.8.4).test.1`), from the numbers kept in MtswRelease. */
    val appVersionName
        get() = org.meshtastic.core.model.MtswRelease.displayName(buildConfigProvider.versionName)

    val isOtaCapable: StateFlow<Boolean> = isOtaCapableUseCase().stateInWhileSubscribed(initialValue = false)

    // Device DB cache limit (bounded by DatabaseConstants)
    val dbCacheLimit: StateFlow<Int> = databaseManager.cacheLimit

    fun setDbCacheLimit(limit: Int) {
        databaseManager.setCacheLimit(limit)
    }

    /** Automatic sync of the statistics of nodes that several device databases share. */
    val dbStatsSyncEnabled: StateFlow<Boolean> = databaseManager.statsSyncEnabled

    fun setDbStatsSyncEnabled(enabled: Boolean) {
        databaseManager.setStatsSyncEnabled(enabled)
    }

    /** Synchronizes now; returns how many entries were written. */
    suspend fun syncDbStatsNow(): Int = databaseManager.syncSharedNodeStats()

    /** How many currently-cached device databases would be evicted if the cache limit were lowered to [limit]. */
    suspend fun cachedDeviceCountExceeding(limit: Int): Int =
        (databaseManager.cachedDeviceDbCount() - limit).coerceAtLeast(0)

    // Notifications
    val messagesEnabled = notificationPrefs.messagesEnabled
    val nodeEventsEnabled = notificationPrefs.nodeEventsEnabled
    val lowBatteryEnabled = notificationPrefs.lowBatteryEnabled
    val reactionsEnabled = notificationPrefs.reactionsEnabled
    val newWaypointsEnabled = notificationPrefs.newWaypointsEnabled
    val alertsEnabled = notificationPrefs.alertsEnabled
    val radioNoticesEnabled = notificationPrefs.radioNoticesEnabled
    val updatesEnabled = notificationPrefs.updatesEnabled
    val nodeSilenceEnabled = notificationPrefs.nodeSilenceEnabled
    val nodeActiveEnabled = notificationPrefs.nodeActiveEnabled
    val notificationSoundWhileOpen = notificationPrefs.soundWhileOpen

    fun setMessagesEnabled(enabled: Boolean) = notificationPrefs.setMessagesEnabled(enabled)

    fun setAlertsEnabled(enabled: Boolean) = notificationPrefs.setAlertsEnabled(enabled)

    fun setRadioNoticesEnabled(enabled: Boolean) = notificationPrefs.setRadioNoticesEnabled(enabled)

    fun setUpdatesEnabled(enabled: Boolean) = notificationPrefs.setUpdatesEnabled(enabled)

    fun setNodeSilenceEnabled(enabled: Boolean) = notificationPrefs.setNodeSilenceEnabled(enabled)

    fun setNodeActiveEnabled(enabled: Boolean) = notificationPrefs.setNodeActiveEnabled(enabled)

    fun setNotificationSoundWhileOpen(enabled: Boolean) = notificationPrefs.setSoundWhileOpen(enabled)

    fun setNodeEventsEnabled(enabled: Boolean) = notificationPrefs.setNodeEventsEnabled(enabled)

    fun setLowBatteryEnabled(enabled: Boolean) = notificationPrefs.setLowBatteryEnabled(enabled)

    fun setReactionsEnabled(enabled: Boolean) = notificationPrefs.setReactionsEnabled(enabled)

    fun setNewWaypointsEnabled(enabled: Boolean) = notificationPrefs.setNewWaypointsEnabled(enabled)

    // MeshLog retention period (bounded by MeshLogPrefsImpl constants)
    val meshLogRetentionDays: StateFlow<Int>
        field: MutableStateFlow<Int> = MutableStateFlow(meshLogPrefs.retentionDays.value)

    val meshLogLoggingEnabled: StateFlow<Boolean>
        field: MutableStateFlow<Boolean> = MutableStateFlow(meshLogPrefs.loggingEnabled.value)

    fun setMeshLogRetentionDays(days: Int) {
        setMeshLogSettingsUseCase.setRetentionDays(days)
        meshLogRetentionDays.value = days.coerceIn(MeshLogPrefs.MIN_RETENTION_DAYS, MeshLogPrefs.MAX_RETENTION_DAYS)
    }

    fun setMeshLogLoggingEnabled(enabled: Boolean) {
        setMeshLogSettingsUseCase.setLoggingEnabled(enabled)
        meshLogLoggingEnabled.value = enabled
    }

    fun setProvideLocation(value: Boolean) {
        myNodeNum?.let { uiPrefs.setShouldProvideNodeLocation(it, value) }
    }

    fun setTheme(theme: Int) {
        uiPrefs.setTheme(theme)
    }

    val uiScale = uiPrefs.uiScale

    /** The theme in use (the picker marks it). */
    val theme = uiPrefs.theme

    fun setUiScale(percent: Int) {
        uiPrefs.setUiScale(percent)
    }

    val fontFamily = uiPrefs.fontFamily
    val fontWeightShift = uiPrefs.fontWeightShift
    val fontSizePercent = uiPrefs.fontSizePercent
    val fontEmphasizedFamily = uiPrefs.fontEmphasizedFamily
    val fontEmphasizedWeightShift = uiPrefs.fontEmphasizedWeightShift

    fun setFontEmphasizedFamily(value: String) = uiPrefs.setFontEmphasizedFamily(value)

    fun setFontEmphasizedWeightShift(value: Int) = uiPrefs.setFontEmphasizedWeightShift(value)

    fun setFontFamily(value: String) = uiPrefs.setFontFamily(value)

    fun setFontWeightShift(value: Int) = uiPrefs.setFontWeightShift(value)

    fun setFontSizePercent(value: Int) = uiPrefs.setFontSizePercent(value)

    val appIconStyle = uiPrefs.appIconStyle

    /** Saves the icon style and puts the matching icon on the home screen (Android, iPhone) or in the window. */
    fun setAppIconStyle(value: String) {
        uiPrefs.setAppIconStyle(value)
        applyAppIcon(value)
    }

    val unitsOverride = uiPrefs.unitsOverride

    fun setUnitsOverride(override: UnitsOverride) {
        uiPrefs.setUnitsOverride(override.value)
    }

    val showFullMessageTimestamps = uiPrefs.showFullMessageTimestamps

    fun setShowFullMessageTimestamps(show: Boolean) {
        uiPrefs.setShowFullMessageTimestamps(show)
    }

    /** Set the application locale. Empty string means system default. */
    fun setLocale(languageTag: String) {
        uiPrefs.setLocale(languageTag)
    }

    val autoLoadChatImages = uiPrefs.autoLoadChatImages

    val skipBadTimeChartPoints = uiPrefs.skipBadTimeChartPoints

    fun setSkipBadTimeChartPoints(value: Boolean) = uiPrefs.setSkipBadTimeChartPoints(value)

    val importMenuInTopBar = uiPrefs.importMenuInTopBar

    fun setImportMenuInTopBar(value: Boolean) {
        uiPrefs.setImportMenuInTopBar(value)
    }

    val uiOptions = uiPrefs.uiOptions

    fun setUiOption(key: String, value: Int) {
        uiPrefs.setUiOption(key, value)
    }

    val floatingNavBar = uiPrefs.floatingNavBar

    fun setFloatingNavBar(value: Boolean) {
        uiPrefs.setFloatingNavBar(value)
    }

    fun setAutoLoadChatImages(value: Boolean) {
        uiPrefs.setAutoLoadChatImages(value)
    }

    val dataNoticeAcceptedAt: StateFlow<Long?> = uiPrefs.dataNoticeAcceptedAt

    fun showAppIntro() {
        uiPrefs.setAppIntroCompleted(false)
    }

    fun unlockHiddenFeatures() {
        hiddenFeaturesUnlock.unlock()
    }

    /**
     * Export all persisted packet data to a CSV file at the given URI.
     *
     * @param uri The destination URI for the CSV file.
     * @param filterPortnum If provided, only packets with this port number will be exported.
     */
    fun saveDataCsv(uri: CommonUri, filterPortnum: Int? = null) {
        safeLaunch(tag = "saveDataCsv") {
            fileService.write(uri) { writer -> performDataExport(writer, filterPortnum) }
        }
    }

    /** Export only Range Test packets, from radios older than 2.8 that still run the module. */
    fun saveRangeTestCsv(uri: CommonUri) = saveDataCsv(uri, filterPortnum = RANGE_TEST_PORT.value)

    private suspend fun performDataExport(writer: BufferedSink, filterPortnum: Int?) {
        val myNodeNum = myNodeNum ?: return
        exportDataUseCase(writer, myNodeNum, filterPortnum)
    }

    /** Export the current device's node database as a JSON file at the given URI. */
    fun saveNodeDbJson(uri: CommonUri) {
        safeLaunch(tag = "saveNodeDbJson") { fileService.write(uri) { sink -> exportNodeDatabaseUseCase(sink) } }
    }

    // Node list layout preferences
    val nodeListDensity = uiPrefs.nodeListDensity
    val shouldShowPower = uiPrefs.shouldShowPower
    val shouldShowLastHeard = uiPrefs.shouldShowLastHeard
    val lastHeardIsRelative = uiPrefs.lastHeardIsRelative
    val shouldShowLocation = uiPrefs.shouldShowLocation
    val shouldShowHops = uiPrefs.shouldShowHops
    val shouldShowSignal = uiPrefs.shouldShowSignal
    val shouldShowChannel = uiPrefs.shouldShowChannel
    val shouldShowRole = uiPrefs.shouldShowRole
    val shouldShowTelemetry = uiPrefs.shouldShowTelemetry
    val nodeExtraMode = uiPrefs.nodeExtraMode
    val nodeExtraIconsOnly = uiPrefs.nodeExtraIconsOnly
    val nodeExtraNeighbors = uiPrefs.nodeExtraNeighbors
    val nodeExtraPackets = uiPrefs.nodeExtraPackets
    val nodeExtraHardware = uiPrefs.nodeExtraHardware
    val nodeExtraEther = uiPrefs.nodeExtraEther

    fun setNodeListDensity(value: String) = uiPrefs.setNodeListDensity(value)

    fun setShouldShowPower(value: Boolean) = uiPrefs.setShouldShowPower(value)

    fun setShouldShowLastHeard(value: Boolean) = uiPrefs.setShouldShowLastHeard(value)

    fun setLastHeardIsRelative(value: Boolean) = uiPrefs.setLastHeardIsRelative(value)

    fun setShouldShowLocation(value: Boolean) = uiPrefs.setShouldShowLocation(value)

    fun setShouldShowHops(value: Boolean) = uiPrefs.setShouldShowHops(value)

    fun setShouldShowSignal(value: Boolean) = uiPrefs.setShouldShowSignal(value)

    fun setShouldShowChannel(value: Boolean) = uiPrefs.setShouldShowChannel(value)

    fun setShouldShowRole(value: Boolean) = uiPrefs.setShouldShowRole(value)

    fun setShouldShowTelemetry(value: Boolean) = uiPrefs.setShouldShowTelemetry(value)

    fun setNodeExtraMode(value: String) = uiPrefs.setNodeExtraMode(value)

    fun setNodeExtraIconsOnly(value: Boolean) = uiPrefs.setNodeExtraIconsOnly(value)

    fun setNodeExtraNeighbors(value: Boolean) = uiPrefs.setNodeExtraNeighbors(value)

    fun setNodeExtraPackets(value: Boolean) = uiPrefs.setNodeExtraPackets(value)

    fun setNodeExtraHardware(value: Boolean) = uiPrefs.setNodeExtraHardware(value)

    fun setNodeExtraEther(value: Boolean) = uiPrefs.setNodeExtraEther(value)

    // Aggregated node list settings — nested combines because typed overloads max at 5 args
    val nodeListSettings =
        combine(
            combine(
                nodeListDensity,
                shouldShowPower,
                shouldShowLastHeard,
                lastHeardIsRelative,
                shouldShowLocation,
            ) { density, power, lastHeard, heardRelative, location ->
                NodeListSettingsState(
                    density = NodeListDensity.fromName(density),
                    showPower = power,
                    showLastHeard = lastHeard,
                    lastHeardIsRelative = heardRelative,
                    showLocation = location,
                )
            },
            combine(shouldShowHops, shouldShowSignal, shouldShowChannel, shouldShowRole, shouldShowTelemetry) {
                    hops,
                    signal,
                    channel,
                    role,
                    telemetry,
                ->
                NodeListSettingsState(
                    showHops = hops,
                    showSignal = signal,
                    showChannel = channel,
                    showRole = role,
                    showTelemetry = telemetry,
                )
            },
        ) { first, second ->
            first.copy(
                showHops = second.showHops,
                showSignal = second.showSignal,
                showChannel = second.showChannel,
                showRole = second.showRole,
                showTelemetry = second.showTelemetry,
            )
        }
            .combine(nodeExtraMode) { state, mode -> state.copy(extraMode = NodeExtraMode.fromName(mode)) }
            .combine(nodeExtraIconsOnly) { state, iconsOnly -> state.copy(extraIconsOnly = iconsOnly) }
            .combine(nodeExtraNeighbors) { state, on -> state.copy(extraNeighbors = on) }
            .combine(nodeExtraPackets) { state, on -> state.copy(extraPackets = on) }
            .combine(nodeExtraHardware) { state, on -> state.copy(extraHardware = on) }
            .combine(nodeExtraEther) { state, on -> state.copy(extraEther = on) }
            .stateInWhileSubscribed(initialValue = NodeListSettingsState())
}

/** Aggregated state for node list display settings to reduce recomposition overhead. */
data class NodeListSettingsState(
    val density: NodeListDensity = NodeListDensity.COMPLETE,
    val showPower: Boolean = false,
    val showLastHeard: Boolean = false,
    val lastHeardIsRelative: Boolean = false,
    val showLocation: Boolean = false,
    val showHops: Boolean = false,
    val showSignal: Boolean = false,
    val showChannel: Boolean = false,
    val showRole: Boolean = false,
    val showTelemetry: Boolean = false,
    val extraMode: NodeExtraMode = NodeExtraMode.ALL,
    val extraIconsOnly: Boolean = false,
    val extraPackets: Boolean = true,
    val extraHardware: Boolean = true,
    val extraEther: Boolean = true,
    val extraNeighbors: Boolean = true,
)
