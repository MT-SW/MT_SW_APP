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
@file:Suppress("NestedBlockDepth", "TooManyFunctions")

package org.meshtastic.app

import android.app.ActivityManager
import android.app.PendingIntent
import android.app.TaskStackBuilder
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.nfc.NdefMessage
import android.nfc.NfcAdapter
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Process
import androidx.activity.compose.ReportDrawnWhen
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.core.content.IntentCompat
import androidx.core.net.toUri
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.currentStateAsState
import androidx.lifecycle.lifecycleScope
import co.touchlab.kermit.Logger
import com.eygraber.uri.toKmpUri
import dev.zacsweers.metrox.viewmodel.metroViewModel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.app.di.AndroidAppGraph
import org.meshtastic.app.di.AndroidAppMainAccessors
import org.meshtastic.app.di.AndroidAppMtswAccessors
import org.meshtastic.app.intro.AnalyticsIntro
import org.meshtastic.app.map.getHorizonPickMap
import org.meshtastic.app.map.getMapViewProvider
import org.meshtastic.app.node.component.InlineMap
import org.meshtastic.app.node.deviceModelArViewer
import org.meshtastic.app.node.metrics.getTracerouteMapOverlayInsets
import org.meshtastic.app.ui.MainScreen
import org.meshtastic.app.xr.AppSpatialShell
import org.meshtastic.core.barcode.analyzer.createBarcodeAnalyzer
import org.meshtastic.core.barcode.rememberBarcodeScanner
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.common.log.AppLogControls
import org.meshtastic.core.common.util.CommonUri
import org.meshtastic.core.common.util.PendingIntents
import org.meshtastic.core.model.DeviceAddress
import org.meshtastic.core.model.util.toChannelSet
import org.meshtastic.core.navigation.DEEP_LINK_BASE_URI
import org.meshtastic.core.network.update.PendingAppUpdate
import org.meshtastic.core.nfc.NfcEmulatorEffect
import org.meshtastic.core.nfc.NfcScannerEffect
import org.meshtastic.core.nfc.NfcWriterEffect
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.app_update_dialog_message
import org.meshtastic.core.resources.app_update_dialog_test_message
import org.meshtastic.core.resources.app_update_open_releases
import org.meshtastic.core.resources.app_update_title
import org.meshtastic.core.resources.channel_invalid
import org.meshtastic.core.resources.close
import org.meshtastic.core.resources.map_layer_formats
import org.meshtastic.core.resources.map_layer_open_failed
import org.meshtastic.core.resources.map_layer_too_large
import org.meshtastic.core.resources.tv_update_install
import org.meshtastic.core.service.MeshService
import org.meshtastic.core.service.ServiceStartTrigger
import org.meshtastic.core.service.startService
import org.meshtastic.core.ui.component.DataNoticeScreen
import org.meshtastic.core.ui.component.LinkQrDialog
import org.meshtastic.core.ui.component.LogFolderScreen
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.NarrowBandWarningDialog
import org.meshtastic.core.ui.component.RegionWarningDialog
import org.meshtastic.core.ui.component.logFolderMissing
import org.meshtastic.core.ui.di.MeshtasticDiRoot
import org.meshtastic.core.ui.theme.AppTheme
import org.meshtastic.core.ui.theme.EventTheme
import org.meshtastic.core.ui.theme.EventThemeToggle
import org.meshtastic.core.ui.theme.LocalEventTheme
import org.meshtastic.core.ui.theme.LocalEventThemeToggle
import org.meshtastic.core.ui.theme.MODE_DYNAMIC
import org.meshtastic.core.ui.theme.MODE_MONO_DARK
import org.meshtastic.core.ui.theme.MODE_MONO_LIGHT
import org.meshtastic.core.ui.theme.isMonochromeMode
import org.meshtastic.core.ui.theme.isVividDark
import org.meshtastic.core.ui.theme.isVividLight
import org.meshtastic.core.ui.theme.rememberScaledDensity
import org.meshtastic.core.ui.theme.saturationFor
import org.meshtastic.core.ui.util.LocalAnalyticsIntroProvider
import org.meshtastic.core.ui.util.LocalBarcodeScannerProvider
import org.meshtastic.core.ui.util.LocalBarcodeScannerSupported
import org.meshtastic.core.ui.util.LocalDeviceModelArViewer
import org.meshtastic.core.ui.util.LocalDiscoveryMapProvider
import org.meshtastic.core.ui.util.LocalEventBranding
import org.meshtastic.core.ui.util.LocalHorizonPickMapProvider
import org.meshtastic.core.ui.util.LocalInlineMapProvider
import org.meshtastic.core.ui.util.LocalMapMainScreenProvider
import org.meshtastic.core.ui.util.LocalMapViewProvider
import org.meshtastic.core.ui.util.LocalNeighborMapProvider
import org.meshtastic.core.ui.util.LocalNfcEmulationSupported
import org.meshtastic.core.ui.util.LocalNfcEmulatorProvider
import org.meshtastic.core.ui.util.LocalNfcScannerProvider
import org.meshtastic.core.ui.util.LocalNfcScannerSupported
import org.meshtastic.core.ui.util.LocalNfcWriterProvider
import org.meshtastic.core.ui.util.LocalNodeTrackMapProvider
import org.meshtastic.core.ui.util.LocalPlannerAvailable
import org.meshtastic.core.ui.util.LocalTerminateApplication
import org.meshtastic.core.ui.util.LocalTracerouteMapOverlayInsetsProvider
import org.meshtastic.core.ui.util.LocalTracerouteMapProvider
import org.meshtastic.core.ui.util.LocalTvMode
import org.meshtastic.core.ui.util.LocalWipeApplicationData
import org.meshtastic.core.ui.util.accentColorOrNull
import org.meshtastic.core.ui.util.brandHighlightOrNull
import org.meshtastic.core.ui.util.brandPalette
import org.meshtastic.core.ui.util.rememberMeshHudSupported
import org.meshtastic.core.ui.util.showToast
import org.meshtastic.core.ui.viewmodel.UIViewModel
import org.meshtastic.feature.intro.AppIntroductionScreen
import org.meshtastic.feature.intro.IntroViewModel
import org.meshtastic.feature.map.MapScreen
import org.meshtastic.feature.map.layers.PickedMapFile

class MainActivity : AppCompatActivity() {
    override val defaultViewModelProviderFactory: ViewModelProvider.Factory
        get() =
            if (isSupportedDevice) {
                graph.metroViewModelFactory
            } else {
                super.defaultViewModelProviderFactory
            }

    private val model: UIViewModel by viewModels()

    private val graph: AndroidAppGraph
        get() = checkNotNull((application as MeshUtilApplication).graph) { "The app graph is not created" }

    private val accessors: AndroidAppMainAccessors
        get() = graph

    private val usbRepository by lazy { accessors.usbRepository }
    private val mapLayersManager by lazy { accessors.mapLayersManager }
    private val launchOptions by lazy { accessors.launchOptions }
    private val dispatchers by lazy { accessors.coroutineDispatchers }

    /** The graph is never created when this is false, so nothing that reads it may run. */
    private val isSupportedDevice: Boolean
        get() = (application as? MeshUtilApplication)?.isSupportedDevice != false

    private val isTv by lazy { packageManager.hasSystemFeature(PackageManager.FEATURE_LEANBACK) }

    /** The web link chosen on a TV, shown as a QR code until it is dismissed. */
    private var tvLink by mutableStateOf<String?>(null)

    /** Every link in the app ends here, those inside dialogs included, where Compose resets `LocalUriHandler`. */
    override fun startActivity(intent: Intent, options: Bundle?) {
        val url =
            if (isTv) {
                browserUrl(
                    action = intent.action,
                    data = intent.dataString,
                    targetsApp = intent.component != null || intent.`package` != null,
                )
            } else {
                null
            }
        if (url != null) tvLink = url else super.startActivity(intent, options)
    }

    @Suppress("LongMethod")
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()

        super.onCreate(savedInstanceState)

        if (!isSupportedDevice) {
            setContent { UnsupportedDeviceScreen() }
            return
        }

        if (intent.automationSwitch(EXTRA_SKIP_ONBOARDING)) {
            launchOptions.skipOnboarding = true
            model.onAppIntroCompleted()
        }
        launchOptions.skipDeepLinkConfirmation = intent.automationSwitch(EXTRA_SKIP_CONNECT_CONFIRM)

        // Transparent bars, cutout mode ALWAYS and no contrast scrim, which Play's edge-to-edge checks expect.
        WindowCompat.enableEdgeToEdge(window)

        setContent {
            MeshtasticDiRoot(graph.metroViewModelFactory) {
                val theme by model.theme.collectAsStateWithLifecycle()
                val dynamic = theme == MODE_DYNAMIC
                val monochrome = isMonochromeMode(theme)
                val dark =
                    when (theme) {
                        AppCompatDelegate.MODE_NIGHT_YES,
                        MODE_MONO_DARK,
                        -> true

                        AppCompatDelegate.MODE_NIGHT_NO,
                        MODE_MONO_LIGHT,
                        -> false

                        else -> isVividDark(theme) || (!isVividLight(theme) && isSystemInDarkTheme())
                    }

                // Update system bar style when theme changes
                androidx.compose.runtime.SideEffect {
                    WindowCompat.getInsetsController(window, window.decorView).apply {
                        isAppearanceLightStatusBars = !dark
                        isAppearanceLightNavigationBars = !dark
                    }
                }

                AppCompositionLocals {
                    AppTheme(
                        dynamicColor = dynamic,
                        darkTheme = dark,
                        monochrome = monochrome,
                        saturation = saturationFor(theme),
                    ) {
                        val appIntroCompleted by model.appIntroCompleted.collectAsStateWithLifecycle()
                        val dataNoticeAcceptedAt by model.dataNoticeAcceptedAt.collectAsStateWithLifecycle()

                        // Signal to the system that the initial UI is "fully drawn"
                        // once we've decided whether to show the intro or the main screen.
                        ReportDrawnWhen { true }

                        // Shows test tags, such as each screen's `screen:` tag, to UI Automator as resource ids.
                        Box(Modifier.semantics { testTagsAsResourceId = true }, propagateMinConstraints = true) {
                            if (!launchOptions.skipOnboarding && dataNoticeAcceptedAt == null) {
                                // Still reading the stored consent: show nothing rather than flash the notice.
                            } else if (!launchOptions.skipOnboarding && dataNoticeAcceptedAt == 0L) {
                                DataNoticeScreen(onAccept = { model.onDataNoticeAccepted() })
                            } else if (!launchOptions.skipOnboarding && logFolderMissing(AppLogControls.current)) {
                                // The folder for the logs must be chosen first (every system).
                                AppLogControls.current?.let { LogFolderScreen(it) }
                            } else if (appIntroCompleted || launchOptions.skipOnboarding) {
                                AppSpatialShell { MainScreen() }
                                if (isTv) TvUpdateDialog()

                                val showNarrowBandWarning by model.showNarrowBandWarning.collectAsStateWithLifecycle()
                                if (showNarrowBandWarning) {
                                    NarrowBandWarningDialog(onClose = { model.dismissNarrowBandWarning() })
                                }

                                val showRegionWarning by model.showRegionWarning.collectAsStateWithLifecycle()
                                if (showRegionWarning) {
                                    RegionWarningDialog(onClose = { model.dismissRegionWarning() })
                                }
                            } else {
                                val introViewModel = metroViewModel<IntroViewModel>()
                                AppIntroductionScreen(
                                    onDone = { model.onAppIntroCompleted() },
                                    viewModel = introViewModel,
                                )
                            }
                            tvLink?.let { LinkQrDialog(url = it, onDismiss = { tvLink = null }) }
                        }
                    }
                }
            }
        }

        // Listen for new intents (e.g. deep links, NFC) without overriding onNewIntent
        addOnNewIntentListener { intent ->
            // The switch covers the launch it came with, so a link that arrives later without it still asks.
            launchOptions.skipDeepLinkConfirmation = intent.automationSwitch(EXTRA_SKIP_CONNECT_CONFIRM)
            handleIntent(intent)
        }

        // A recreated activity gets its launch intent back; acting on it again would re-import or re-open it.
        handleIntent(intent, recreated = savedInstanceState != null)
    }

    override fun onStart() {
        super.onStart()
        if (!isSupportedDevice) return
        MeshService.startService(this, ServiceStartTrigger.UserInterface)
    }

    override fun onResume() {
        super.onResume()
        if (!isSupportedDevice) return
        // Belt-and-suspenders for the Android 12+ attach-intent quirk: if the activity is
        // resumed while a USB device is already attached (e.g. process restart, returning
        // from another app), the manifest-declared attach intent may have already fired
        // before UsbRepository was constructed. Re-poll deviceList here so the UI reflects
        // reality without requiring the user to physically replug.
        usbRepository.refreshState()
        // Foreground-only, throttled check for a wide (>200 kHz) LoRa channel — see UIViewModel.
        model.checkNarrowBandWarningThrottled()
        // Foreground-only check for entering the Świętokrzyskie region on a wide LoRa channel — see UIViewModel.
        model.checkRegionWarningThrottled()
        // Keeps re-checking the region every few minutes while in the foreground, in case the app is left open
        // across an actual border crossing without ever triggering another onResume.
        model.startPeriodicRegionCheck()
    }

    override fun onPause() {
        super.onPause()
        model.stopPeriodicRegionCheck()
    }

    /** A TV shows no notifications, so a new version is announced in a window when the app opens. */
    @Composable
    private fun TvUpdateDialog() {
        var update by remember { mutableStateOf<PendingAppUpdate?>(null) }
        LaunchedEffect(Unit) { update = graphAccessor<AndroidAppMtswAccessors>().appUpdateService.findUpdate() }
        val pending = update ?: return
        val message =
            if (pending.isTest) Res.string.app_update_dialog_test_message else Res.string.app_update_dialog_message
        MeshtasticDialog(
            title = stringResource(Res.string.app_update_title),
            message = stringResource(message, pending.tag) + "\n\n" + stringResource(Res.string.tv_update_install),
            confirmText = stringResource(Res.string.app_update_open_releases),
            onConfirm = {
                update = null
                // On a TV every web link ends as a QR code for the phone (see startActivity).
                startActivity(Intent(Intent.ACTION_VIEW, pending.url.toUri()))
            },
            dismissText = stringResource(Res.string.close),
            onDismiss = { update = null },
        )
    }

    @Suppress("LongMethod")
    @Composable
    private fun AppCompositionLocals(content: @Composable () -> Unit) {
        val eventEdition by model.eventEdition.collectAsStateWithLifecycle()
        val eventThemeEnabled by model.eventThemeEnabled.collectAsStateWithLifecycle()
        val eventFontResolver = remember { accessors.eventFontResolver }
        // Resolve the ambient event theme once per edition: an accent wash and brand palette (any flavor) and/or
        // downloadable fonts (Google flavor only). Applied app-wide only while on event firmware and not opted out.
        val eventAccent = eventEdition?.accentColorOrNull()
        val eventHighlight = eventEdition?.brandHighlightOrNull()
        val eventPalette = remember(eventEdition) { eventEdition?.brandPalette().orEmpty() }
        val resolvedEventFonts =
            remember(eventEdition, eventFontResolver) { eventFontResolver.resolve(eventEdition?.theme?.fonts) }
        val uiScale by model.uiScale.collectAsStateWithLifecycle()
        // The phone's own default density (before "display size" was enlarged), so 100% looks the same everywhere.
        val stableDensity =
            android.util.DisplayMetrics.DENSITY_DEVICE_STABLE.toFloat() / android.util.DisplayMetrics.DENSITY_DEFAULT
        val scaledDensity = rememberScaledDensity(percent = uiScale, baseDensity = stableDensity)
        // A TV usually has no camera, and a Scan QR action there would open a scanner with nothing to see.
        val hasCamera = remember { !isTv || packageManager.hasSystemFeature(PackageManager.FEATURE_CAMERA_ANY) }
        CompositionLocalProvider(
            LocalDensity provides scaledDensity,
            LocalTvMode provides isTv,
            LocalEventBranding provides eventEdition,
            LocalEventTheme provides
                if (eventThemeEnabled && eventEdition != null) {
                    EventTheme(
                        accent = eventAccent,
                        highlight = eventHighlight,
                        palette = eventPalette,
                        fonts = resolvedEventFonts,
                    )
                } else {
                    null
                },
            LocalEventThemeToggle provides
                EventThemeToggle(enabled = eventThemeEnabled, onChange = model::setEventThemeEnabled),
            LocalBarcodeScannerProvider provides
                { onResult ->
                    rememberBarcodeScanner(::createBarcodeAnalyzer, onResult)
                },
            LocalNfcScannerProvider provides { onResult, onDisabled -> NfcScannerEffect(onResult, onDisabled) },
            LocalNfcWriterProvider provides { url, onResult, onDisabled -> NfcWriterEffect(url, onResult, onDisabled) },
            LocalBarcodeScannerSupported provides hasCamera,
            LocalTerminateApplication provides ::terminateApplication,
            LocalWipeApplicationData provides ::wipeApplicationData,
            // Was a constant true, so the NFC affordance appeared on phones with no NFC radio and
            // failed when used. uses-feature declares nfc as not required, so such devices do install.
            LocalNfcScannerSupported provides packageManager.hasSystemFeature(PackageManager.FEATURE_NFC),
            // Arm card emulation only while the app is actually in the foreground. A share dialog left open behind a
            // home-press stays composed, and a channel URL carries the channel PSK. This reads the activity's own
            // lifecycle, not LocalLifecycleOwner: the effect is composed inside a Dialog, whose own lifecycle stays
            // RESUMED when the activity is backgrounded.
            LocalNfcEmulatorProvider provides
                { url ->
                    val lifecycleState by lifecycle.currentStateAsState()
                    if (lifecycleState.isAtLeast(Lifecycle.State.RESUMED)) NfcEmulatorEffect(url)
                },
            LocalNfcEmulationSupported provides
                packageManager.hasSystemFeature(PackageManager.FEATURE_NFC_HOST_CARD_EMULATION),
            LocalAnalyticsIntroProvider provides { AnalyticsIntro() },
            LocalMapViewProvider provides getMapViewProvider(),
            LocalHorizonPickMapProvider provides getHorizonPickMap(),
            LocalPlannerAvailable provides true,
            LocalDeviceModelArViewer provides deviceModelArViewer,
            LocalInlineMapProvider provides { node, modifier -> InlineMap(node, modifier) },
            LocalNodeTrackMapProvider provides
                { destNum, positions, modifier, selectedPositionTime, onPositionSelected, showAttribution ->
                    org.meshtastic.app.map.node.NodeTrackMap(
                        destNum,
                        positions,
                        modifier,
                        selectedPositionTime,
                        onPositionSelected,
                        showAttribution,
                    )
                },
            LocalNeighborMapProvider provides
                { centerNum, neighbors, nodeLookup, modifier ->
                    org.meshtastic.app.map.node.NeighborMap(centerNum, neighbors, nodeLookup, modifier)
                },
            LocalTracerouteMapOverlayInsetsProvider provides getTracerouteMapOverlayInsets(),
            LocalTracerouteMapProvider provides
                { overlay, nodePositions, onMappableCountChanged, modifier ->
                    org.meshtastic.app.map.traceroute.TracerouteMap(
                        tracerouteOverlay = overlay,
                        tracerouteNodePositions = nodePositions,
                        onMappableCountChange = onMappableCountChanged,
                        modifier = modifier,
                    )
                },
            LocalDiscoveryMapProvider provides
                { userLat, userLon, nodes, modifier ->
                    org.meshtastic.app.map.discovery.DiscoveryMap(userLat, userLon, nodes, modifier)
                },
            LocalMapMainScreenProvider provides
                { onClickNodeChip, navigateToNodeDetails, waypointId, plannerNodeNum, focusNodeNum, onOpenMeshHud ->
                    MapScreen(
                        onClickNodeChip = onClickNodeChip,
                        navigateToNodeDetails = navigateToNodeDetails,
                        waypointId = waypointId,
                        plannerNodeNum = plannerNodeNum,
                        focusNodeNum = focusNodeNum,
                        onOpenMeshHud = onOpenMeshHud.takeIf { rememberMeshHudSupported() },
                    )
                },
            content = content,
        )
    }

    /**
     * "Force stop" from inside the app: stops the mesh service (which disconnects the radio and drops its notification)
     * and then kills the whole process, so nothing keeps reconnecting to a device that is switched off. The kill is
     * posted a moment later to give the service time to be stopped first.
     */
    @Suppress("NestedBlockDepth")
    private fun terminateApplication() {
        stopService(MeshService.createIntent(this))
        finishAndRemoveTask()
        Handler(Looper.getMainLooper()).postDelayed({ Process.killProcess(Process.myPid()) }, TERMINATE_DELAY_MS)
    }

    /** Erases all app data (the system also ends the process); falls back to a plain close if the system refuses. */
    private fun wipeApplicationData() {
        stopService(MeshService.createIntent(this))
        val cleared = (getSystemService(ACTIVITY_SERVICE) as ActivityManager).clearApplicationUserData()
        if (!cleared) terminateApplication()
    }

    private fun handleIntent(intent: Intent, recreated: Boolean = false) {
        when (val action = routeLaunchIntent(intent.toLaunchSpec(), recreated)) {
            is LaunchAction.ImportMapFile -> importMapFile(action.uri.toUri())

            is LaunchAction.OpenMeshtasticUri -> handleMeshtasticUri(action.uri.toUri())

            is LaunchAction.ComposeMessage -> createShareIntent(action.text).send()

            LaunchAction.UsbAttached -> {
                Logger.d { "USB device attached" }
                // Android 12+ delivers ACTION_USB_DEVICE_ATTACHED only to manifest-declared
                // receivers, so the runtime-registered UsbBroadcastReceiver inside UsbRepository
                // never sees this event. Forward it explicitly so the serialDevices StateFlow
                // refreshes and the device shows up in the Connect → Serial tab.
                usbRepository.refreshState()
                showConnectionsPageIfNoDeviceSelected()
            }

            is LaunchAction.Unexpected -> Logger.w { "Unexpected action ${action.action}" }

            LaunchAction.None -> {}
        }
    }

    private fun handleMeshtasticUri(uri: Uri) {
        Logger.d { "Handling Meshtastic URI: $uri" }

        model.handleDeepLink(uri.toKmpUri()) { lifecycleScope.launch { showToast(Res.string.channel_invalid) } }
    }

    /**
     * Import a map file received via an OS "Open in / Send to Meshtastic" intent — an external planner's "Send to App"
     * share among them — then bring the Map tab forward so the overlay is visible.
     *
     * Handed to the layer store directly rather than through a one-slot bus for the map to drain. The store is common
     * code now, so both flavours import a shared file; the bus only ever reached the Google map, which meant the same
     * share silently did nothing on FOSS. The file is read here, in this activity's scope, because the read grant on
     * [uri] lives only as long as the activity; the Map tab opens once the read succeeds.
     */
    private fun importMapFile(uri: Uri) {
        Logger.d { "Importing shared map file: $uri" }
        lifecycleScope.launch {
            when (val load = withContext(dispatchers.io) { contentResolver.loadSharedMapFile(uri) }) {
                is SharedMapFileLoad.Refused -> {
                    Logger.w { "Refusing shared map file: ${load.reason}" }
                    when (load.reason) {
                        SharedMapFileRejection.UNSUPPORTED_TYPE -> showToast(Res.string.map_layer_formats)

                        SharedMapFileRejection.TOO_LARGE ->
                            showToast(Res.string.map_layer_too_large, MAX_SHARED_MAP_FILE_MB)

                        SharedMapFileRejection.NOT_CONTENT_URI,
                        SharedMapFileRejection.UNREADABLE,
                        -> showToast(Res.string.map_layer_open_failed)
                    }
                }

                is SharedMapFileLoad.Loaded -> {
                    mapLayersManager.addMapLayer(
                        PickedMapFile(
                            displayName = load.file.displayName,
                            extensionOrMime = load.file.extensionOrMime,
                            read = { load.bytes },
                        ),
                    )
                    handleMeshtasticUri("$DEEP_LINK_BASE_URI/map".toUri())
                }
            }
        }
    }

    private fun createShareIntent(message: String): PendingIntent {
        val spec = shareCallbackSpec(message)
        val startActivityIntent =
            Intent(spec.action, spec.data.toUri(), this, MainActivity::class.java).apply { flags = spec.flags }

        return TaskStackBuilder.create(this).run {
            addNextIntentWithParentStack(startActivityIntent)
            PendingIntents.taskStack(this, 0)
        }
    }

    private fun showConnectionsPageIfNoDeviceSelected() {
        if (DeviceAddress.parse(model.currentDeviceAddressFlow.value) != null) return

        handleMeshtasticUri("$DEEP_LINK_BASE_URI/connections".toUri())
    }

    private companion object {
        const val EXTRA_SKIP_ONBOARDING = "skip_onboarding"
        const val EXTRA_SKIP_CONNECT_CONFIRM = "skip_connect_confirm"

        /** Time given to the stopped service before the process is killed. */
        const val TERMINATE_DELAY_MS = 400L
    }
}

private fun Intent.toLaunchSpec(): LaunchIntentSpec = LaunchIntentSpec(
    action = action,
    data = data?.toString(),
    streamUri =
    if (action == Intent.ACTION_SEND) {
        IntentCompat.getParcelableExtra(this, Intent.EXTRA_STREAM, Uri::class.java)?.toString()
    } else {
        null
    },
    text = if (action == Intent.ACTION_SEND) getStringExtra(Intent.EXTRA_TEXT) else null,
    ndefFirstRecordUri =
    if (action == NfcAdapter.ACTION_NDEF_DISCOVERED) {
        IntentCompat.getParcelableArrayExtra(this, NfcAdapter.EXTRA_NDEF_MESSAGES, NdefMessage::class.java)
            ?.firstOrNull()
            ?.let { it as NdefMessage }
            ?.records
            ?.firstOrNull()
            ?.toUri()
            ?.toString()
    } else {
        null
    },
)

/** The DUMP-guarded alias in the debug manifest. */
private const val AUTOMATION_LAUNCHER = "org.meshtastic.app.AutomationLauncher"

// MainActivity is exported, so any app can send these extras; only the shell can start the debug alias.
private fun Intent.automationSwitch(extra: String): Boolean =
    BuildConfig.DEBUG && component?.className == AUTOMATION_LAUNCHER && getBooleanExtra(extra, false)

/**
 * Shared text that is a channel link, and nothing else, goes to the channel import like a tapped link; any other text,
 * including a channel link inside a sentence, stays a message to send.
 */
internal fun sharedChannelUrl(text: String): CommonUri? {
    val candidate = text.trim()
    // The URI parser accepts leading words before a channel link, so whitespace is checked here.
    if (candidate.any { it.isWhitespace() }) return null
    val uri = CommonUri.parse(candidate)
    return uri.takeIf { runCatching { it.toChannelSet() }.isSuccess }
}
