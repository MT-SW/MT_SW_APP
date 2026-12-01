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
@file:Suppress("UseOrEmpty")

package org.meshtastic.feature.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.toLocalDateTime
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.meshtastic.core.common.util.UnitsOverride
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.navigation.DiscoveryRoute
import org.meshtastic.core.navigation.FirmwareRoute
import org.meshtastic.core.navigation.Route
import org.meshtastic.core.navigation.SettingsRoute
import org.meshtastic.core.navigation.WifiProvisionRoute
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.about
import org.meshtastic.core.resources.app_notifications
import org.meshtastic.core.resources.app_settings
import org.meshtastic.core.resources.bottom_nav_settings
import org.meshtastic.core.resources.device_links
import org.meshtastic.core.resources.discovery_local_mesh
import org.meshtastic.core.resources.export_configuration
import org.meshtastic.core.resources.fr_HT
import org.meshtastic.core.resources.help_and_documentation
import org.meshtastic.core.resources.import_configuration
import org.meshtastic.core.resources.info
import org.meshtastic.core.resources.intro_show
import org.meshtastic.core.resources.notification_settings_in_system
import org.meshtastic.core.resources.preferences_language
import org.meshtastic.core.resources.preferences_system_default
import org.meshtastic.core.resources.provide_location_to_mesh
import org.meshtastic.core.resources.pt_BR
import org.meshtastic.core.resources.supportedLocaleTags
import org.meshtastic.core.resources.theme
import org.meshtastic.core.resources.ui_scale
import org.meshtastic.core.resources.units
import org.meshtastic.core.resources.wifi_devices
import org.meshtastic.core.resources.zh_CN
import org.meshtastic.core.resources.zh_TW
import org.meshtastic.core.ui.component.FloatingBarUnderlap
import org.meshtastic.core.ui.component.ListItem
import org.meshtastic.core.ui.component.ListScrollbar
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.ScrollbarLazyColumn
import org.meshtastic.core.ui.component.SwitchListItem
import org.meshtastic.core.ui.component.floatingBarEndPadding
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.icon.ChevronRight
import org.meshtastic.core.ui.icon.Device
import org.meshtastic.core.ui.icon.Distance
import org.meshtastic.core.ui.icon.FormatPaint
import org.meshtastic.core.ui.icon.HelpOutline
import org.meshtastic.core.ui.icon.Info
import org.meshtastic.core.ui.icon.Language
import org.meshtastic.core.ui.icon.LocationOn
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Notifications
import org.meshtastic.core.ui.icon.PermScanWifi
import org.meshtastic.core.ui.icon.WavingHand
import org.meshtastic.core.ui.icon.Wifi
import org.meshtastic.core.ui.util.rememberOpenFileLauncher
import org.meshtastic.core.ui.util.rememberSaveFileLauncher
import org.meshtastic.feature.settings.component.AppVersionRows
import org.meshtastic.feature.settings.component.CacheLimitPreference
import org.meshtastic.feature.settings.component.ExpressiveSection
import org.meshtastic.feature.settings.component.FullMessageTimestampsSetting
import org.meshtastic.feature.settings.component.HomoglyphSetting
import org.meshtastic.feature.settings.component.NotificationSection
import org.meshtastic.feature.settings.component.NotificationTestSection
import org.meshtastic.feature.settings.component.RadioAdminAppBar
import org.meshtastic.feature.settings.component.ThemePickerDialog
import org.meshtastic.feature.settings.component.UiScalePickerDialog
import org.meshtastic.feature.settings.component.UnitsOption
import org.meshtastic.feature.settings.component.UnitsPickerDialog
import org.meshtastic.feature.settings.component.themeSummary
import org.meshtastic.feature.settings.component.uiScaleLabel
import org.meshtastic.feature.settings.navigation.ConfigRoute
import org.meshtastic.feature.settings.navigation.ModuleRoute
import org.meshtastic.feature.settings.radio.RadioConfigItemList
import org.meshtastic.feature.settings.radio.RadioConfigViewModel
import org.meshtastic.feature.settings.radio.component.EditDeviceProfileDialog
import org.meshtastic.feature.settings.radio.rememberDatabaseBackupActions
import org.meshtastic.feature.settings.search.SettingsSearchBar
import org.meshtastic.feature.settings.search.SettingsSearchResultsInline
import org.meshtastic.feature.settings.search.SettingsSearchViewModel
import org.meshtastic.proto.DeviceProfile
import kotlin.time.Instant.Companion.fromEpochMilliseconds

/**
 * Desktop-specific top-level settings screen. Replaces the Android `SettingsScreen` which uses Android-specific APIs
 * (Activity, permissions, etc.).
 *
 * Shows radio configuration entry points that are fully shared in commonMain, plus app-level settings (theme,
 * homoglyph, DB cache limit) and an App Info section (About link, version easter egg).
 */
@Suppress("LongMethod")
@Composable
fun DesktopSettingsScreen(
    radioConfigViewModel: RadioConfigViewModel,
    settingsViewModel: SettingsViewModel,
    onNavigate: (Route) -> Unit,
    onBack: (() -> Unit)? = null,
    /** True on iPhone/iPad, where the phone's own position can be sent to the radio (as on Android). */
    showProvideLocation: Boolean = false,
    showNotificationSound: Boolean = false,
    /**
     * Set on iPhone/iPad: the notification switches live in the phone's own settings (Settings → MT_SW), like the
     * notification settings of Android, so a single row opens them instead of the in-app switches.
     */
    onOpenSystemNotificationSettings: (() -> Unit)? = null,
) {
    val provideLocation by settingsViewModel.provideLocation.collectAsStateWithLifecycle()
    val state by radioConfigViewModel.radioConfigState.collectAsStateWithLifecycle()
    val databaseBackup = rememberDatabaseBackupActions()
    val destNode by radioConfigViewModel.destNode.collectAsStateWithLifecycle()
    val localConfig by settingsViewModel.localConfig.collectAsStateWithLifecycle()
    val homoglyphEnabled by radioConfigViewModel.homoglyphEncodingEnabledFlow.collectAsStateWithLifecycle(false)
    val hiddenFeaturesUnlocked by settingsViewModel.hiddenFeaturesUnlocked.collectAsStateWithLifecycle()
    val cacheLimit by settingsViewModel.dbCacheLimit.collectAsStateWithLifecycle()
    val retentionDays by settingsViewModel.meshLogRetentionDays.collectAsStateWithLifecycle()
    val isOtaCapable by settingsViewModel.isOtaCapable.collectAsStateWithLifecycle()
    val showFullMessageTimestamps by settingsViewModel.showFullMessageTimestamps.collectAsStateWithLifecycle()

    var showThemePickerDialog by remember { mutableStateOf(false) }
    var showLanguagePickerDialog by remember { mutableStateOf(false) }
    var showUiScalePickerDialog by remember { mutableStateOf(false) }
    val uiScale by settingsViewModel.uiScale.collectAsStateWithLifecycle()
    val currentTheme by settingsViewModel.theme.collectAsStateWithLifecycle()
    if (showUiScalePickerDialog) {
        UiScalePickerDialog(
            current = uiScale,
            onClickScale = { settingsViewModel.setUiScale(it) },
            onDismiss = { showUiScalePickerDialog = false },
        )
    }
    var showUnitsPickerDialog by remember { mutableStateOf(false) }
    val unitsOverride = UnitsOverride.fromValue(settingsViewModel.unitsOverride.collectAsStateWithLifecycle().value)
    if (showUnitsPickerDialog) {
        UnitsPickerDialog(
            current = unitsOverride,
            onClickUnits = { settingsViewModel.setUnitsOverride(it) },
            onDismiss = { showUnitsPickerDialog = false },
        )
    }
    if (showThemePickerDialog) {
        ThemePickerDialog(
            currentMode = currentTheme,
            onClickTheme = { settingsViewModel.setTheme(it) },
            onDismiss = { showThemePickerDialog = false },
        )
    }

    if (showLanguagePickerDialog) {
        LanguagePickerDialog(
            onSelectLanguage = { tag -> settingsViewModel.setLocale(tag) },
            onDismiss = { showLanguagePickerDialog = false },
        )
    }

    var deviceProfile by remember { mutableStateOf<DeviceProfile?>(null) }
    var showEditDeviceProfileDialog by remember { mutableStateOf(false) }

    val openConfigLauncher = rememberOpenFileLauncher { uri ->
        uri?.let {
            radioConfigViewModel.importProfile(it) { profile ->
                deviceProfile = profile
                showEditDeviceProfileDialog = true
            }
        }
    }

    val saveConfigLauncher = rememberSaveFileLauncher { uri ->
        deviceProfile?.let { radioConfigViewModel.exportProfile(uri, it) }
    }

    if (showEditDeviceProfileDialog) {
        EditDeviceProfileDialog(
            title =
            if (deviceProfile != null) {
                stringResource(Res.string.import_configuration)
            } else {
                stringResource(Res.string.export_configuration)
            },
            deviceProfile = deviceProfile ?: radioConfigViewModel.currentDeviceProfile,
            onConfirm = {
                showEditDeviceProfileDialog = false
                if (deviceProfile != null) {
                    radioConfigViewModel.installProfile(it)
                } else {
                    deviceProfile = it
                    val nodeName = (it.short_name ?: "").ifBlank { "node" }
                    val dateStr =
                        fromEpochMilliseconds(nowMillis)
                            .toLocalDateTime(TimeZone.currentSystemDefault())
                            .format(
                                LocalDateTime.Format {
                                    year()
                                    monthNumber()
                                    day()
                                },
                            )
                    val fileName = "Meshtastic_${nodeName}_${dateStr}_nodeConfig.cfg"
                    saveConfigLauncher(fileName, "application/octet-stream")
                }
            },
            onDismiss = {
                showEditDeviceProfileDialog = false
                deviceProfile = null
            },
        )
    }

    Scaffold(
        topBar = {
            RadioAdminAppBar(
                title = stringResource(Res.string.bottom_nav_settings),
                isLocal = state.isLocal,
                destNode = destNode,
                onNavigateUp = { onBack?.invoke() },
                localSubtitle = null,
                // Back arrow when administering another node remotely (same as on the phone).
                canNavigateUp = onBack != null && !state.isLocal,
            )
        },
    ) { paddingValues ->
<<<<<<< ours
        val scrollState = rememberScrollState()
        // The page runs under the floating bar (shows through its glass) and ends above it.
        FloatingBarUnderlap()
        Box(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
            Column(
                modifier =
                Modifier
                    .verticalScrollWithBar(scrollState, sideMargin = 16.dp)
                    .fillMaxSize()
                    .padding(16.dp)
                    .floatingBarEndPadding(),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                val searchViewModel = koinViewModel<SettingsSearchViewModel>()
                SettingsSearchBar(
                    viewModel = searchViewModel,
                    // This phone's own settings are hidden below while administering another node; search hides them
                    // too.
                    includeAppLocal = state.isLocal,
                )
                val searching = searchViewModel.query.collectAsStateWithLifecycle().value.isNotBlank()
                if (searching) {
                    SettingsSearchResultsInline(viewModel = searchViewModel, onNavigate = onNavigate)
                } else {
                    RadioConfigItemList(
                        state = state,
                        isManaged = localConfig.security?.is_managed ?: false,
                        isOtaCapable = isOtaCapable,
                        onClearResponse = radioConfigViewModel::clearPacketResponse,
                        onRouteClick = { route ->
                            val navRoute =
                                when (route) {
                                    is ConfigRoute -> route.route
                                    is ModuleRoute -> route.route
                                    else -> null
                                }
                            navRoute?.let { onNavigate(it) }
                        },
                        databaseBackupAvailable = databaseBackup.available,
                        onBackupDatabase = databaseBackup.onBackup,
                        onRestoreDatabase = databaseBackup.onRestore,
                        onMergeDatabase = databaseBackup.onMerge,
                        onNavigate = onNavigate,
                        onImport = {
                            radioConfigViewModel.clearPacketResponse()
                            deviceProfile = null
                            openConfigLauncher("application/octet-stream")
                        },
                        onExport = {
                            radioConfigViewModel.clearPacketResponse()
                            deviceProfile = null
                            showEditDeviceProfileDialog = true
                        },
                        onSetSnifferEnabled = { radioConfigViewModel.setSnifferEnabled(it) },
                    )
||||||| base
        Column(
            modifier = Modifier.padding(paddingValues).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            SettingsSearchBar(
                viewModel = koinViewModel<SettingsSearchViewModel>(),
                onNavigate = onNavigate,
                // This phone's own settings are hidden below while administering another node; search hides them too.
                includeAppLocal = state.isLocal,
            )
=======
        val scrollState = rememberScrollState()
        Box(modifier = Modifier.padding(paddingValues)) {
            Column(
                modifier = Modifier.verticalScroll(scrollState).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                SettingsSearchBar(
                    viewModel = koinViewModel<SettingsSearchViewModel>(),
                    onNavigate = onNavigate,
                    // This phone's own settings are hidden below while administering another node; search hides them
                    // too.
                    includeAppLocal = state.isLocal,
                )
>>>>>>> up

<<<<<<< ours
                    // App-local settings are only relevant when configuring the local node
                    if (state.isLocal) {
                        ExpressiveSection(title = stringResource(Res.string.app_settings)) {
                            ListItem(
                                text = stringResource(Res.string.theme),
                                supportingText = themeSummary(currentTheme),
                                leadingIcon = MeshtasticIcons.FormatPaint,
                                trailingIcon = null,
                            ) {
                                showThemePickerDialog = true
                            }

                            ListItem(
                                text = stringResource(Res.string.preferences_language),
                                leadingIcon = MeshtasticIcons.Language,
                                trailingIcon = null,
                            ) {
                                showLanguagePickerDialog = true
                            }

                            ListItem(
                                text = stringResource(Res.string.ui_scale),
                                supportingText = uiScaleLabel(uiScale),
                                leadingIcon = MeshtasticIcons.FormatPaint,
                                trailingIcon = null,
                            ) {
                                showUiScalePickerDialog = true
                            }

                            ListItem(
                                text = stringResource(Res.string.units),
                                supportingText =
                                stringResource(UnitsOption.entries.first { it.override == unitsOverride }.label),
                                leadingIcon = MeshtasticIcons.Distance,
                                trailingIcon = null,
                            ) {
                                showUnitsPickerDialog = true
                            }

                            if (showProvideLocation) {
                                SwitchListItem(
                                    text = stringResource(Res.string.provide_location_to_mesh),
                                    leadingIcon = MeshtasticIcons.LocationOn,
                                    checked = provideLocation,
                                    onClick = { settingsViewModel.setProvideLocation(!provideLocation) },
                                )
                            }

                            FullMessageTimestampsSetting(
                                checked = showFullMessageTimestamps,
                                onCheckedChange = settingsViewModel::setShowFullMessageTimestamps,
                            )

                            HomoglyphSetting(
                                homoglyphEncodingEnabled = homoglyphEnabled,
                                onToggle = { radioConfigViewModel.toggleHomoglyphCharactersEncodingEnabled() },
                            )

                            CacheLimitPreference(
                                cacheLimit = cacheLimit,
                                onCheckEvictionCount = { settingsViewModel.cachedDeviceCountExceeding(it) },
                                onSetCacheLimit = { settingsViewModel.setDbCacheLimit(it) },
                                retentionDays = retentionDays,
                                onSetRetentionDays = { settingsViewModel.setMeshLogRetentionDays(it) },
                            )
||||||| base
            RadioConfigItemList(
                state = state,
                isManaged = localConfig.security?.is_managed ?: false,
                isOtaCapable = isOtaCapable,
                onRouteClick = { route ->
                    val navRoute =
                        when (route) {
                            is ConfigRoute -> route.route
                            is ModuleRoute -> route.route
                            else -> null
=======
                RadioConfigItemList(
                    state = state,
                    isManaged = localConfig.security?.is_managed ?: false,
                    isOtaCapable = isOtaCapable,
                    onRouteClick = { route ->
                        val navRoute =
                            when (route) {
                                is ConfigRoute -> route.route
                                is ModuleRoute -> route.route
                                else -> null
                            }
                        navRoute?.let { onNavigate(it) }
                    },
                    databaseBackupAvailable = databaseBackup.available,
                    onBackupDatabase = databaseBackup.onBackup,
                    onRestoreDatabase = databaseBackup.onRestore,
                    destNum = destNode?.num,
                    onNavigate = onNavigate,
                    onImport = profileTransfer.onImport,
                    onExport = profileTransfer.onExport,
                )

                // App-local settings are only relevant when configuring the local node
                if (state.isLocal) {
                    ExpressiveSection(title = stringResource(Res.string.app_settings)) {
                        ListItem(
                            text = stringResource(Res.string.theme),
                            leadingIcon = MeshtasticIcons.FormatPaint,
                            trailingIcon = null,
                        ) {
                            showThemePickerDialog = true
>>>>>>> up
                        }

<<<<<<< ours
                        ExpressiveSection(title = stringResource(Res.string.discovery_local_mesh)) {
                            ListItem(
                                text = stringResource(Res.string.discovery_local_mesh),
                                leadingIcon = MeshtasticIcons.PermScanWifi,
                            ) {
                                onNavigate(DiscoveryRoute.DiscoveryGraph)
                            }
                        }
||||||| base
            // App-local settings are only relevant when configuring the local node
            if (state.isLocal) {
                ExpressiveSection(title = stringResource(Res.string.app_settings)) {
                    ListItem(
                        text = stringResource(Res.string.theme),
                        leadingIcon = MeshtasticIcons.FormatPaint,
                        trailingIcon = null,
                    ) {
                        showThemePickerDialog = true
                    }
=======
                        ListItem(
                            text = stringResource(Res.string.preferences_language),
                            leadingIcon = MeshtasticIcons.Language,
                            trailingIcon = null,
                        ) {
                            showLanguagePickerDialog = true
                        }
>>>>>>> up

<<<<<<< ours
                        ExpressiveSection(title = stringResource(Res.string.device_links)) {
                            ListItem(
                                text = stringResource(Res.string.device_links),
                                leadingIcon = MeshtasticIcons.Device,
                            ) {
                                onNavigate(SettingsRoute.DeviceLinks)
                            }
                        }
||||||| base
                    ListItem(
                        text = stringResource(Res.string.preferences_language),
                        leadingIcon = MeshtasticIcons.Language,
                        trailingIcon = null,
                    ) {
                        showLanguagePickerDialog = true
                    }
=======
                        ListItem(
                            text = stringResource(Res.string.units),
                            supportingText =
                            stringResource(UnitsOption.entries.first { it.override == unitsOverride }.label),
                            leadingIcon = MeshtasticIcons.Distance,
                            trailingIcon = null,
                        ) {
                            showUnitsPickerDialog = true
                        }
>>>>>>> up

<<<<<<< ours
                        ExpressiveSection(title = stringResource(Res.string.wifi_devices)) {
                            ListItem(
                                text = stringResource(Res.string.wifi_devices),
                                leadingIcon = MeshtasticIcons.Wifi,
                            ) {
                                onNavigate(WifiProvisionRoute.WifiProvision())
                            }
                        }

                        if (onOpenSystemNotificationSettings != null) {
                            ExpressiveSection(title = stringResource(Res.string.app_notifications)) {
                                ListItem(
                                    text = stringResource(Res.string.notification_settings_in_system),
                                    leadingIcon = MeshtasticIcons.Notifications,
                                ) {
                                    onOpenSystemNotificationSettings()
                                }
                            }
                        } else {
                            NotificationSection(
                                messagesEnabled = settingsViewModel.messagesEnabled.collectAsStateWithLifecycle().value,
                                onToggleMessages = { settingsViewModel.setMessagesEnabled(it) },
                                nodeEventsEnabled =
                                settingsViewModel.nodeEventsEnabled.collectAsStateWithLifecycle().value,
                                onToggleNodeEvents = { settingsViewModel.setNodeEventsEnabled(it) },
                                lowBatteryEnabled =
                                settingsViewModel.lowBatteryEnabled.collectAsStateWithLifecycle().value,
                                onToggleLowBattery = { settingsViewModel.setLowBatteryEnabled(it) },
                                reactionsEnabled =
                                settingsViewModel.reactionsEnabled.collectAsStateWithLifecycle().value,
                                onToggleReactions = { settingsViewModel.setReactionsEnabled(it) },
                                newWaypointsEnabled =
                                settingsViewModel.newWaypointsEnabled.collectAsStateWithLifecycle().value,
                                onToggleNewWaypoints = { settingsViewModel.setNewWaypointsEnabled(it) },
                                alertsEnabled = settingsViewModel.alertsEnabled.collectAsStateWithLifecycle().value,
                                onToggleAlerts = { settingsViewModel.setAlertsEnabled(it) },
                                radioNoticesEnabled =
                                settingsViewModel.radioNoticesEnabled.collectAsStateWithLifecycle().value,
                                onToggleRadioNotices = { settingsViewModel.setRadioNoticesEnabled(it) },
                                updatesEnabled = settingsViewModel.updatesEnabled.collectAsStateWithLifecycle().value,
                                onToggleUpdates = { settingsViewModel.setUpdatesEnabled(it) },
                                nodeSilenceEnabled =
                                settingsViewModel.nodeSilenceEnabled.collectAsStateWithLifecycle().value,
                                onToggleNodeSilence = { settingsViewModel.setNodeSilenceEnabled(it) },
                                nodeActiveEnabled =
                                settingsViewModel.nodeActiveEnabled.collectAsStateWithLifecycle().value,
                                onToggleNodeActive = { settingsViewModel.setNodeActiveEnabled(it) },
                                showSoundWhileOpen = showNotificationSound,
                                soundWhileOpen =
                                settingsViewModel.notificationSoundWhileOpen.collectAsStateWithLifecycle().value,
                                onToggleSoundWhileOpen = { settingsViewModel.setNotificationSoundWhileOpen(it) },
                            )
                        }

                        NotificationTestSection()

                        ExpressiveSection(title = stringResource(Res.string.help_and_documentation)) {
                            ListItem(
                                text = stringResource(Res.string.help_and_documentation),
                                leadingIcon = MeshtasticIcons.HelpOutline,
                            ) {
                                onNavigate(SettingsRoute.HelpDocs)
                            }
                        }

                        DesktopAppInfoSection(
                            appVersionName = settingsViewModel.appVersionName,
                            hiddenFeaturesUnlocked = hiddenFeaturesUnlocked,
                            onUnlockHiddenFeatures = { settingsViewModel.unlockHiddenFeatures() },
                            onShowAppIntro = { settingsViewModel.showAppIntro() },
                            onNavigateToAbout = { onNavigate(SettingsRoute.About) },
                            onPlayChirpyHop = { onNavigate(FirmwareRoute.ChirpyHop) },
||||||| base
                    ListItem(
                        text = stringResource(Res.string.units),
                        supportingText =
                        stringResource(UnitsOption.entries.first { it.override == unitsOverride }.label),
                        leadingIcon = MeshtasticIcons.Distance,
                        trailingIcon = null,
                    ) {
                        showUnitsPickerDialog = true
                    }

                    FullMessageTimestampsSetting(
                        checked = showFullMessageTimestamps,
                        onCheckedChange = settingsViewModel::setShowFullMessageTimestamps,
                    )

                    HomoglyphSetting(
                        homoglyphEncodingEnabled = homoglyphEnabled,
                        onToggle = { radioConfigViewModel.toggleHomoglyphCharactersEncodingEnabled() },
                    )

                    if (settingsPlatform.databasePerDevice) {
                        CacheLimitPreference(
                            cacheLimit = cacheLimit,
                            onCheckEvictionCount = { settingsViewModel.cachedDeviceCountExceeding(it) },
                            onSetCacheLimit = { settingsViewModel.setDbCacheLimit(it) },
=======
                        FullMessageTimestampsSetting(
                            checked = showFullMessageTimestamps,
                            onCheckedChange = settingsViewModel::setShowFullMessageTimestamps,
>>>>>>> up
                        )
<<<<<<< ours
                    }
                }
||||||| base
                    }
                }

                ExpressiveSection(title = stringResource(Res.string.node_layout_section_title)) {
                    ListItem(
                        text = stringResource(Res.string.node_layout_section_title),
                        leadingIcon = MeshtasticIcons.List,
                    ) {
                        onNavigate(SettingsRoute.NodeList)
                    }
                }

                if (settingsPlatform.localMeshDiscovery) {
                    ExpressiveSection(title = stringResource(Res.string.discovery_local_mesh)) {
                        ListItem(
                            text = stringResource(Res.string.discovery_local_mesh),
                            leadingIcon = MeshtasticIcons.PermScanWifi,
                        ) {
                            onNavigate(DiscoveryRoute.DiscoveryGraph)
                        }
                    }
                }

                ExpressiveSection(title = stringResource(Res.string.device_links)) {
                    ListItem(text = stringResource(Res.string.device_links), leadingIcon = MeshtasticIcons.Device) {
                        onNavigate(SettingsRoute.DeviceLinks)
                    }
                }

                if (settingsPlatform.wifiProvisioning) {
                    ExpressiveSection(title = stringResource(Res.string.wifi_devices)) {
                        ListItem(text = stringResource(Res.string.wifi_devices), leadingIcon = MeshtasticIcons.Wifi) {
                            onNavigate(WifiProvisionRoute.WifiProvision())
                        }
                    }
                }

                NotificationSection(
                    messagesEnabled = settingsViewModel.messagesEnabled.collectAsStateWithLifecycle().value,
                    onToggleMessages = { settingsViewModel.setMessagesEnabled(it) },
                    nodeEventsEnabled = settingsViewModel.nodeEventsEnabled.collectAsStateWithLifecycle().value,
                    onToggleNodeEvents = { settingsViewModel.setNodeEventsEnabled(it) },
                    lowBatteryEnabled = settingsViewModel.lowBatteryEnabled.collectAsStateWithLifecycle().value,
                    onToggleLowBattery = { settingsViewModel.setLowBatteryEnabled(it) },
                    reactionsEnabled = settingsViewModel.reactionsEnabled.collectAsStateWithLifecycle().value,
                    onToggleReactions = { settingsViewModel.setReactionsEnabled(it) },
                    newWaypointsEnabled = settingsViewModel.newWaypointsEnabled.collectAsStateWithLifecycle().value,
                    onToggleNewWaypoints = { settingsViewModel.setNewWaypointsEnabled(it) },
                    permission = rememberNotificationPermissionState(),
                )

                if (settingsPlatform.helpDocs) {
                    ExpressiveSection(title = stringResource(Res.string.help_and_documentation)) {
                        ListItem(
                            text = stringResource(Res.string.help_and_documentation),
                            leadingIcon = MeshtasticIcons.HelpOutline,
                        ) {
                            onNavigate(SettingsRoute.HelpDocs)
                        }
                    }
                }

                DesktopAppInfoSection(
                    appVersionName = settingsViewModel.appVersionName,
                    hiddenFeaturesUnlocked = hiddenFeaturesUnlocked,
                    onUnlockHiddenFeatures = { settingsViewModel.unlockHiddenFeatures() },
                    onNavigateToAbout = { onNavigate(SettingsRoute.About) },
                    onPlayChirpyHop = { onNavigate(FirmwareRoute.ChirpyHop) },
                )
=======

                        HomoglyphSetting(
                            homoglyphEncodingEnabled = homoglyphEnabled,
                            onToggle = { radioConfigViewModel.toggleHomoglyphCharactersEncodingEnabled() },
                        )

                        if (settingsPlatform.databasePerDevice) {
                            CacheLimitPreference(
                                cacheLimit = cacheLimit,
                                onCheckEvictionCount = { settingsViewModel.cachedDeviceCountExceeding(it) },
                                onSetCacheLimit = { settingsViewModel.setDbCacheLimit(it) },
                            )
                        }
                    }

                    ExpressiveSection(title = stringResource(Res.string.node_layout_section_title)) {
                        ListItem(
                            text = stringResource(Res.string.node_layout_section_title),
                            leadingIcon = MeshtasticIcons.List,
                        ) {
                            onNavigate(SettingsRoute.NodeList)
                        }
                    }

                    if (settingsPlatform.localMeshDiscovery) {
                        ExpressiveSection(title = stringResource(Res.string.discovery_local_mesh)) {
                            ListItem(
                                text = stringResource(Res.string.discovery_local_mesh),
                                leadingIcon = MeshtasticIcons.PermScanWifi,
                            ) {
                                onNavigate(DiscoveryRoute.DiscoveryGraph)
                            }
                        }
                    }

                    ExpressiveSection(title = stringResource(Res.string.device_links)) {
                        ListItem(text = stringResource(Res.string.device_links), leadingIcon = MeshtasticIcons.Device) {
                            onNavigate(SettingsRoute.DeviceLinks)
                        }
                    }

                    if (settingsPlatform.wifiProvisioning) {
                        ExpressiveSection(title = stringResource(Res.string.wifi_devices)) {
                            ListItem(
                                text = stringResource(Res.string.wifi_devices),
                                leadingIcon = MeshtasticIcons.Wifi,
                            ) {
                                onNavigate(WifiProvisionRoute.WifiProvision())
                            }
                        }
                    }

                    NotificationSection(
                        messagesEnabled = settingsViewModel.messagesEnabled.collectAsStateWithLifecycle().value,
                        onToggleMessages = { settingsViewModel.setMessagesEnabled(it) },
                        nodeEventsEnabled = settingsViewModel.nodeEventsEnabled.collectAsStateWithLifecycle().value,
                        onToggleNodeEvents = { settingsViewModel.setNodeEventsEnabled(it) },
                        lowBatteryEnabled = settingsViewModel.lowBatteryEnabled.collectAsStateWithLifecycle().value,
                        onToggleLowBattery = { settingsViewModel.setLowBatteryEnabled(it) },
                        reactionsEnabled = settingsViewModel.reactionsEnabled.collectAsStateWithLifecycle().value,
                        onToggleReactions = { settingsViewModel.setReactionsEnabled(it) },
                        newWaypointsEnabled = settingsViewModel.newWaypointsEnabled.collectAsStateWithLifecycle().value,
                        onToggleNewWaypoints = { settingsViewModel.setNewWaypointsEnabled(it) },
                        permission = rememberNotificationPermissionState(),
                    )

                    if (settingsPlatform.helpDocs) {
                        ExpressiveSection(title = stringResource(Res.string.help_and_documentation)) {
                            ListItem(
                                text = stringResource(Res.string.help_and_documentation),
                                leadingIcon = MeshtasticIcons.HelpOutline,
                            ) {
                                onNavigate(SettingsRoute.HelpDocs)
                            }
                        }
                    }

                    DesktopAppInfoSection(
                        appVersionName = settingsViewModel.appVersionName,
                        hiddenFeaturesUnlocked = hiddenFeaturesUnlocked,
                        onUnlockHiddenFeatures = { settingsViewModel.unlockHiddenFeatures() },
                        onNavigateToAbout = { onNavigate(SettingsRoute.About) },
                        onPlayChirpyHop = { onNavigate(FirmwareRoute.ChirpyHop) },
                    )
                }
>>>>>>> up
            }
            ListScrollbar(scrollState)
        }
    }
}

/** Desktop App Info section: About link and version with hidden-features unlock easter egg. */
@Composable
private fun DesktopAppInfoSection(
    appVersionName: String,
    hiddenFeaturesUnlocked: Boolean,
    onUnlockHiddenFeatures: () -> Unit,
    onShowAppIntro: () -> Unit,
    onNavigateToAbout: () -> Unit,
    onPlayChirpyHop: () -> Unit,
) {
    ExpressiveSection(title = stringResource(Res.string.info)) {
        ListItem(
            text = stringResource(Res.string.intro_show),
            leadingIcon = MeshtasticIcons.WavingHand,
            trailingIcon = null,
        ) {
            onShowAppIntro()
        }

        ListItem(
            text = stringResource(Res.string.about),
            leadingIcon = MeshtasticIcons.Info,
            trailingIcon = MeshtasticIcons.ChevronRight,
        ) {
            onNavigateToAbout()
        }

        AppVersionRows(
            hiddenFeaturesUnlocked = hiddenFeaturesUnlocked,
            appVersionName = appVersionName,
            onUnlockHiddenFeatures = onUnlockHiddenFeatures,
            onPlayChirpyHop = onPlayChirpyHop,
        )
    }
}

/** Empty tag means system default; the rest are the shipped locales, each named in its own language. */
@Composable
private fun languageOptions(): List<Pair<String, String>> {
    val overrides =
        mapOf(
            "" to stringResource(Res.string.preferences_system_default),
            "ht" to stringResource(Res.string.fr_HT),
            "pt-BR" to stringResource(Res.string.pt_BR),
            "zh-CN" to stringResource(Res.string.zh_CN),
            "zh-TW" to stringResource(Res.string.zh_TW),
        )
    return (listOf("") + supportedLocaleTags).map { tag -> tag to (overrides[tag] ?: nativeLanguageName(tag)) }
}

@Composable
private fun LanguagePickerDialog(onSelectLanguage: (String) -> Unit, onDismiss: () -> Unit) {
    MeshtasticDialog(
        title = stringResource(Res.string.preferences_language),
        onDismiss = onDismiss,
        text = {
            val options = languageOptions()
            ScrollbarLazyColumn {
                items(options) { (tag, displayName) ->
                    ListItem(text = displayName, trailingIcon = null) {
                        onSelectLanguage(tag)
                        onDismiss()
                    }
                }
            }
        },
    )
}
