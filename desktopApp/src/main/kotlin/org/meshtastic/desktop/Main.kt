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
@file:Suppress("LongMethod", "TooManyFunctions")

package org.meshtastic.desktop

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.isAltPressed
import androidx.compose.ui.input.key.isCtrlPressed
import androidx.compose.ui.input.key.isMetaPressed
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.ApplicationScope
import androidx.compose.ui.window.FrameWindowScope
import androidx.compose.ui.window.LocalWindowExceptionHandlerFactory
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application
import androidx.compose.ui.window.isTraySupported
import androidx.compose.ui.window.rememberTrayState
import androidx.compose.ui.window.rememberWindowState
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import co.touchlab.kermit.Logger
import coil3.ImageLoader
import coil3.annotation.ExperimentalCoilApi
import coil3.compose.setSingletonImageLoaderFactory
import coil3.disk.DiskCache
import coil3.memory.MemoryCache
import coil3.network.DeDupeConcurrentRequestStrategy
import coil3.network.ktor3.KtorNetworkFetcherFactory
import coil3.request.crossfade
import coil3.serviceLoaderEnabled
import coil3.svg.SvgDecoder
import coil3.util.DebugLogger
import dev.zacsweers.metro.createGraph
import dev.zacsweers.metrox.viewmodel.metroViewModel
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import okio.Path.Companion.toPath
import org.jetbrains.compose.resources.decodeToSvgPainter
import org.jetbrains.compose.resources.stringResource
import org.maplibre.compose.map.ProvideDesktopMapPresentationHost
import org.maplibre.compose.map.rememberDesktopAwtMapPresentationHost
import org.meshtastic.appshell.MeshServiceLifecycle
import org.meshtastic.core.common.AppDataRoot
import org.meshtastic.core.common.background.AutostartControls
import org.meshtastic.core.common.background.SingleInstanceControls
import org.meshtastic.core.common.di.AppGraphHolder
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.common.log.AppLogControls
import org.meshtastic.core.common.log.RoomPoolTimeoutLog
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.common.profile.RadioClaimControls
import org.meshtastic.core.common.profile.RadioRelayControls
import org.meshtastic.core.common.state.LaunchOptions
import org.meshtastic.core.common.util.CommonUri
import org.meshtastic.core.common.util.createOwnerOnlyDirectories
import org.meshtastic.core.common.util.desktopDataDir
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.navigation.DEEP_LINK_BASE_URI
import org.meshtastic.core.navigation.MultiBackstack
import org.meshtastic.core.navigation.SettingsRoute
import org.meshtastic.core.navigation.TopLevelDestination
import org.meshtastic.core.navigation.rememberMultiBackstack
import org.meshtastic.core.prefs.ui.UiPrefsDefaults
import org.meshtastic.core.repository.ProfileStart
import org.meshtastic.core.repository.SosAlarmSounds
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.desktop_tray_tooltip
import org.meshtastic.core.ui.component.DataNoticeScreen
import org.meshtastic.core.ui.component.LogFolderScreen
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.component.logFolderMissing
import org.meshtastic.core.ui.di.MeshtasticDiRoot
import org.meshtastic.core.ui.image.CssInliningDecoderFactory
import org.meshtastic.core.ui.navigation.startDestination
import org.meshtastic.core.ui.theme.AppTheme
import org.meshtastic.core.ui.theme.MODE_MONO_DARK
import org.meshtastic.core.ui.theme.MODE_MONO_LIGHT
import org.meshtastic.core.ui.theme.MODE_VIVID
import org.meshtastic.core.ui.theme.isMonochromeMode
import org.meshtastic.core.ui.theme.isVividDark
import org.meshtastic.core.ui.theme.isVividLight
import org.meshtastic.core.ui.theme.rememberScaledDensity
import org.meshtastic.core.ui.theme.saturationFor
import org.meshtastic.core.ui.util.LocalDiscoveryMapProvider
import org.meshtastic.core.ui.util.LocalEventBranding
import org.meshtastic.core.ui.util.LocalHorizonPickMapProvider
import org.meshtastic.core.ui.util.LocalInlineMapProvider
import org.meshtastic.core.ui.util.LocalMapMainScreenProvider
import org.meshtastic.core.ui.util.LocalMapViewProvider
import org.meshtastic.core.ui.util.LocalNeighborMapProvider
import org.meshtastic.core.ui.util.LocalNodeTrackMapProvider
import org.meshtastic.core.ui.util.LocalPlannerAvailable
import org.meshtastic.core.ui.util.LocalScreenWakeLock
import org.meshtastic.core.ui.util.LocalTerminateApplication
import org.meshtastic.core.ui.util.LocalTracerouteMapOverlayInsetsProvider
import org.meshtastic.core.ui.util.LocalTracerouteMapProvider
import org.meshtastic.core.ui.util.LocalWipeApplicationData
import org.meshtastic.core.ui.util.TracerouteMapOverlayInsets
import org.meshtastic.core.ui.viewmodel.UIViewModel
import org.meshtastic.desktop.data.DesktopPreferencesDataSource
import org.meshtastic.desktop.di.DesktopAppAccessors
import org.meshtastic.desktop.di.DesktopAppGraph
import org.meshtastic.desktop.di.DesktopAppMtswAccessors
import org.meshtastic.desktop.map.desktopMapViewProvider
import org.meshtastic.desktop.mcp.DesktopMcpLifecycle
import org.meshtastic.desktop.notification.DesktopOS
import org.meshtastic.desktop.notification.DesktopSosAlarmSound
import org.meshtastic.desktop.notification.NotificationClicks
import org.meshtastic.desktop.power.DesktopScreenWakeLock
import org.meshtastic.desktop.tray.TRAY_ICON_DARK
import org.meshtastic.desktop.tray.canHideToTray
import org.meshtastic.desktop.tray.rememberTrayStatusLine
import org.meshtastic.desktop.ui.DesktopMainScreen
import org.meshtastic.desktop.windows.SideWindows
import org.meshtastic.desktop.windows.WindowMenu
import org.meshtastic.desktop.windows.rememberSideWindowsState
import org.meshtastic.feature.intro.DesktopWelcomeScreen
import org.meshtastic.feature.map.MapScreen
import org.meshtastic.feature.map.SharedMapViewModel
import org.meshtastic.feature.map.maplibre.MapLibreDiscoveryMap
import org.meshtastic.feature.map.maplibre.MapLibreHorizonPickMap
import org.meshtastic.feature.map.maplibre.MapLibreInlineMap
import org.meshtastic.feature.map.maplibre.MapLibreNeighborMap
import org.meshtastic.feature.map.maplibre.MapLibreNodeTrackMap
import org.meshtastic.feature.map.maplibre.MapLibreTracerouteMapSlot
import org.meshtastic.feature.map.maplibre.ProvideMapRendererCheck
import org.meshtastic.feature.settings.component.StorageFolderFirstRunDialog
import org.meshtastic.feature.settings.mtsw.BridgePairingDialog
import java.awt.Desktop
import java.io.File
import java.util.Locale
import kotlin.system.exitProcess
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.minutes
import coil3.util.Logger as CoilLogger

/** MT_SW_APP — the first non-Android target for the shared KMP module graph. */
private const val MEMORY_CACHE_MAX_BYTES = 64L * 1024L * 1024L // 64 MiB
private const val DISK_CACHE_MAX_BYTES = 32L * 1024L * 1024L // 32 MiB

/** The window has its renderer a moment after it opens. */
private const val DRAWING_LOG_DELAY_MS = 3_000L

/** Debug builds only: apply a `connections` deep link from the command line without the trust dialog. */
private const val SKIP_CONNECT_CONFIRM_ARG = "--skip-connect-confirm"

/** Debug builds only: open on the main screen without onboarding, for this launch. */
private const val SKIP_ONBOARDING_ARG = "--skip-onboarding"

/** The window title, and the title the Linux tray item reports to its host. */
internal const val APP_WINDOW_TITLE = "MT_SW_APP"

/**
 * Loads an SVG from JVM classpath resources and returns a [Painter].
 *
 * Uses the CMP 1.11 `decodeToSvgPainter` extension which replaces the deprecated `useResource`/`loadSvgPainter` pair.
 * The SVG bytes are read from the classpath because CMP `composeResources/` only supports XML vector drawables and
 * raster images — not raw SVGs. Since the desktop module is a JVM-only host shell, classpath resource access is safe.
 */
@Composable
internal fun svgPainterResource(path: String, density: Density): Painter = remember(path, density) {
    val classLoader =
        requireNotNull(Thread.currentThread().contextClassLoader) {
            "Missing context class loader while loading resource: $path"
        }
    val bytes =
        requireNotNull(classLoader.getResourceAsStream(path)) { "Missing classpath resource: $path" }
            .use { it.readAllBytes() }
    bytes.decodeToSvgPainter(density)
}

/** True when the program was started at login with the wish to wait in the tray (see [DesktopAutostart]). */
private var startedMinimized = false

/**
 * MT_SW: on Windows the window is drawn with OpenGL. With the default (Direct3D) a tester's program crackled and the
 * pointer hitched; OpenGL worked properly. A choice made by hand (property or variable) stays; where OpenGL is missing
 * the drawing library falls back to the processor by itself. Linux already draws with OpenGL, a Mac needs Metal.
 */
private fun preferOpenGlOnWindows() {
    if (!System.getProperty("os.name").startsWith("Windows")) return
    if (System.getProperty("skiko.renderApi") == null && System.getenv("SKIKO_RENDER_API") == null) {
        System.setProperty("skiko.renderApi", "OPENGL")
    }
}

@OptIn(ExperimentalCoilApi::class)
fun main(args: Array<String>) {
    // Before any window, also the one of a data folder move: the renderer is chosen with the first one.
    preferOpenGlOnWindows()
    startedMinimized = DesktopAutostart.MINIMIZED_ARG in args
    // MT_SW: before anything reads or writes data.
    val profile = profileArgument(args)
    AppProfiles.current = profile
    if (profile != AppProfiles.MAIN) AppDataRoot.useProfile(profile)
    RadioClaimControls.current = DesktopRadioClaims
    RadioRelayControls.current = DesktopRadioRelay
    // A second copy asks the first one to show its window and ends here, unless the person allowed several copies.
    if (!SingleInstance.claim()) exitProcess(0)
    // The switches that belong to the program as a whole stay in the main window.
    if (AppProfiles.isMain) SingleInstanceControls.current = DesktopSingleInstanceControl
    AppProfiles.windows = DesktopProfileWindows
    // Before anything is opened: a requested move of the data folder is made now (with a progress window).
    prepareDataFolder()
    // Only now: the profile and a move of the data folder decide where the startup log goes. Resolving the data
    // directory also restricts the default location before any store writes into it.
    runWithStartupLog { startupLog ->
        installQuitHandler()
        val forcedWindowSize = if (DesktopBuildConfig.IS_DEBUG) windowSizeArg(args) else null
        DesktopWheelTail.install()
        if (AppProfiles.isMain) AutostartControls.current = DesktopAutostart.create()
        SosAlarmSounds.current = DesktopSosAlarmSound()
        // No wallpaper colours on a computer: the saturated theme is the default look.
        UiPrefsDefaults.theme = MODE_VIVID
        // exitProcessOnExit = false is what makes the shutdown block below reachable at all: with the default (true),
        // application() calls System.exit(0) itself as soon as the Compose loop ends, and control never returns here.
        // Do not "simplify" this back to a bare application {} — that silently disables every teardown that follows.
        //
        // MapLibre is not configured here: InstallMapRuntime does it before the first map.
        application(exitProcessOnExit = false) {
            val appGraph = remember {
                installDesktopLogging(isDebug = DesktopBuildConfig.IS_DEBUG)
                RoomPoolTimeoutLog.install()
                Logger.i { "MT_SW_APP — Starting" }
                DesktopUiWatchdog.start()
                createGraph<DesktopAppGraph>().also {
                    AppGraphHolder.graph = it
                    startupLog.step("services created")
                }
            }
            val accessors = remember {
                graphAccessor<DesktopAppAccessors>().also { graph ->
                    if (DesktopBuildConfig.IS_DEBUG) {
                        if (SKIP_CONNECT_CONFIRM_ARG in args) graph.launchOptions.skipDeepLinkConfirmation = true
                        if (SKIP_ONBOARDING_ARG in args) graph.launchOptions.skipOnboarding = true
                    }
                }
            }
            LaunchedEffect(Unit) { publishExitApplication(::exitApplication) }

            // Windows each own a ViewModelStore; app-wide ViewModels outlive them, so they get a root store cleared
            // when application() leaves the composition.
            val appViewModelStoreOwner = remember { AppViewModelStoreOwner() }
            DisposableEffect(appViewModelStoreOwner) { onDispose(appViewModelStoreOwner::clear) }
            CompositionLocalProvider(LocalViewModelStoreOwner provides appViewModelStoreOwner) {
                MeshtasticDiRoot(appGraph.metroViewModelFactory) {
                    DesktopShell(args, forcedWindowSize, accessors, startupLog)
                }
            }
        }

        // Runs on the main thread with the UI already gone. The native sender must be closed before the graph is
        // released,
        // because it owns libnotify's process-wide handle on Linux. Both guarded: a teardown failure must not turn a
        // clean quit into a non-zero exit.
        runCatching { (graphAccessor<DesktopAppAccessors>().nativeNotificationSender as? AutoCloseable)?.close() }
            .onFailure { Logger.w(it) { "Closing the native notification sender failed during shutdown" } }
        runCatching { AppGraphHolder.graph = null }
            .onFailure { Logger.w(it) { "Releasing the app graph failed during shutdown" } }
        Logger.i { "MT_SW_APP — Stopped" }
    }

    // Restores the exit application() no longer performs. Not optional: lingering non-daemon threads (coroutine
    // dispatchers, ktor pools, AWT stragglers) would otherwise keep the JVM alive after the last window closes,
    // turning "quit" into a hung background process.
    exitProcess(0)
}

private class AppViewModelStoreOwner : ViewModelStoreOwner {
    override val viewModelStore: ViewModelStore = ViewModelStore()

    fun clear() = viewModelStore.clear()
}

@Suppress("ViewModelForwarding")
@Composable
private fun ApplicationScope.DesktopShell(
    args: Array<String>,
    forcedWindowSize: DpSize?,
    accessors: DesktopAppAccessors,
    startupLog: StartupLog,
    uiViewModel: UIViewModel = metroViewModel(),
) {
    // MT_SW: an extra profile first takes what the main window left for it, before any service reads its data.
    var profileStart by remember { mutableStateOf<ProfileStart?>(null) }
    var profileReady by remember { mutableStateOf(AppProfiles.isMain) }
    val handoff = remember { graphAccessor<DesktopAppMtswAccessors>().profileHandoff }
    // An extra profile has no tray and, until it is prepared, no window: without a running effect application() would
    // take that for "nothing left" and quit before the first frame.
    LaunchedEffect(Unit) { awaitCancellation() }
    LaunchedEffect(Unit) {
        if (!profileReady) {
            profileStart =
                safeCatching { handoff.apply() }
                    .onFailure { Logger.w(it) { "The profile could not be prepared" } }
                    .getOrNull()
            profileReady = true
        }
    }
    if (!profileReady) return
    DeepLinkHandler(args, uiViewModel, accessors.launchOptions)
    MeshServiceLifecycle()
    LaunchedEffect(Unit) { profileStart?.let { handoff.connect(it) } }
    // The main window can ask this one to close.
    LaunchedEffect(Unit) {
        DesktopProfileWindows.exit = ::exitApplication
        handoff.obey()
    }
    NodeCleanupLifecycle()
    // One window checks for updates and serves the local tools, whose ports cannot be shared.
    if (AppProfiles.isMain) {
        AppUpdateLifecycle()
        DesktopMcpLifecycle()
    }
    ThemeAndLocaleProvider(uiViewModel, forcedWindowSize, accessors, startupLog)
}

// ----- Deep link handling -----

/** Processes deep-link URIs from CLI arguments and OS-level URI handlers. */
@Composable
private fun ApplicationScope.DeepLinkHandler(
    args: Array<String>,
    uiViewModel: UIViewModel,
    launchOptions: LaunchOptions,
) {
    LaunchedEffect(args) {
        args.forEach { arg ->
            if (
                arg.startsWith("meshtastic://") ||
                arg.startsWith("http://meshtastic.org") ||
                arg.startsWith("https://meshtastic.org")
            ) {
                uiViewModel.handleDeepLink(CommonUri.parse(arg)) {
                    Logger.e { "Invalid Meshtastic URI passed via args: $arg" }
                }
            }
        }
    }

    // A tap on a notification opens the conversation it came from and brings the window forward.
    LaunchedEffect(Unit) {
        NotificationClicks.links.collect { link ->
            uiViewModel.handleDeepLink(CommonUri.parse(link)) { Logger.e { "Invalid link from a notification: $link" } }
            NotificationClicks.consumed()
            bringWindowToFront()
        }
    }

    LaunchedEffect(Unit) {
        if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.APP_OPEN_URI)) {
            Desktop.getDesktop().setOpenURIHandler { event ->
                // The launch switch covers the links this process was started with, never one the OS hands over later.
                launchOptions.skipDeepLinkConfirmation = false
                val uriStr = event.uri.toString()
                uiViewModel.handleDeepLink(CommonUri.parse(uriStr)) { Logger.e { "Invalid URI from OS: $uriStr" } }
            }
        }
    }
}

/** Resource file of the icon for a saved style; null (automatic) keeps the usual window icon. */
private fun appIconFile(style: String): String? = when (style.removePrefix("flat-")) {
    "standard" -> if (style.startsWith("flat-")) "icon_flat.png" else "icon.png"
    "dark" -> if (style.startsWith("flat-")) "icon_dark_flat.png" else "icon_dark.png"
    "clear" -> "icon_clear.png"
    "tinted" -> "icon_tinted.png"
    else -> null
}

/** Sets the Dock / taskbar icon where the system allows it (macOS Dock, most Windows and Linux desktops). */
private fun setTaskbarIcon(file: String?) {
    if (file == null) return
    runCatching {
        if (java.awt.Taskbar.isTaskbarSupported()) {
            val taskbar = java.awt.Taskbar.getTaskbar()
            if (taskbar.isSupported(java.awt.Taskbar.Feature.ICON_IMAGE)) {
                val stream = object {}.javaClass.getResourceAsStream("/$file") ?: return
                taskbar.iconImage = stream.use { javax.imageio.ImageIO.read(it) }
            }
        }
    }
        .onFailure { Logger.w(it) { "Could not set the taskbar icon" } }
}

/** Restores and raises the app window (it may be minimized or behind others when a notification is tapped). */
private fun bringWindowToFront() {
    java.awt.EventQueue.invokeLater {
        java.awt.Window.getWindows()
            .filterIsInstance<java.awt.Frame>()
            .filter { it.isDisplayable }
            .forEach { frame ->
                frame.extendedState = frame.extendedState and java.awt.Frame.ICONIFIED.inv()
                frame.toFront()
                frame.requestFocus()
            }
    }
}

// ----- Mesh service lifecycle -----

private val NODE_CLEANUP_CHECK_INTERVAL = 1.hours
private val NODE_CLEANUP_START_DELAY = 1.minutes

/**
 * Runs the periodic node-database auto-clean check for the lifetime of the composition. There is no WorkManager on the
 * JVM, so this simply checks — and, if due, runs — the cleanup once an hour while the app is open.
 */
@Composable
private fun NodeCleanupLifecycle() {
    val scheduler = remember { graphAccessor<DesktopAppMtswAccessors>().desktopNodeCleanupScheduler }
    LaunchedEffect(Unit) {
        // Not while the app is still opening: it reads every node, and the database serves one query at a time.
        delay(NODE_CLEANUP_START_DELAY)
        while (isActive) {
            scheduler.runIfDue()
            delay(NODE_CLEANUP_CHECK_INTERVAL)
        }
    }
}

// ----- Theme, locale, and application shell -----

/** Resolves the user's theme/locale preferences and renders the full application UI. */
@Suppress("ViewModelForwarding")
@Composable
@OptIn(ExperimentalCoilApi::class)
private fun ApplicationScope.ThemeAndLocaleProvider(
    uiViewModel: UIViewModel,
    forcedWindowSize: DpSize?,
    accessors: DesktopAppAccessors,
    startupLog: StartupLog,
) {
    val systemLocale = remember { Locale.getDefault() }
    val uiPrefs = remember { graphAccessor<DesktopAppAccessors>().uiPrefs }
    val themePref by uiPrefs.theme.collectAsState(initial = UiPrefsDefaults.theme)
    val localePref by uiPrefs.locale.collectAsState(initial = "")
    Locale.setDefault(resolveLocale(localePref, systemLocale))

    val isDarkTheme =
        when (themePref) {
            1,
            MODE_MONO_LIGHT,
            -> false

            2,
            MODE_MONO_DARK,
            -> true

            else -> isVividDark(themePref) || (!isVividLight(themePref) && isSystemInDarkTheme())
        }

    MeshtasticDesktopApp(
        uiViewModel = uiViewModel,
        isDarkTheme = isDarkTheme,
        monochrome = isMonochromeMode(themePref),
        saturation = saturationFor(themePref),
        forcedWindowSize = forcedWindowSize,
        accessors = accessors,
        startupLog = startupLog,
    )
}

// ----- Application chrome (tray, window, navigation) -----

/** Composes the system tray, window, and Coil image loader. */
@Suppress("ViewModelForwarding")
@Composable
@OptIn(ExperimentalCoilApi::class, ExperimentalComposeUiApi::class)
private fun ApplicationScope.MeshtasticDesktopApp(
    uiViewModel: UIViewModel,
    isDarkTheme: Boolean,
    monochrome: Boolean,
    saturation: Int,
    forcedWindowSize: DpSize?,
    accessors: DesktopAppAccessors,
    startupLog: StartupLog,
) {
    var isAppVisible by remember { mutableStateOf(!startedMinimized) }
    var isWindowReady by remember { mutableStateOf(false) }
    // A second start of the program shows this window again instead of opening a new copy.
    LaunchedEffect(Unit) {
        SingleInstance.showRequests.collect {
            isAppVisible = true
            bringWindowToFront()
        }
    }
    // An SOS that arrives brings the window forward, even from the tray.
    val sosAlarm = remember { graphAccessor<DesktopAppMtswAccessors>().sosAlarmCenter }
    LaunchedEffect(Unit) {
        sosAlarm.alert.collect {
            if (it != null) {
                isAppVisible = true
                bringWindowToFront()
            }
        }
    }
    val trayState = rememberTrayState()
    val density = LocalDensity.current
    // The window icon follows the style picked in Funkcje MT_SW → Ikona aplikacji; automatic keeps the usual one.
    val iconStyle by remember { graphAccessor<DesktopAppAccessors>().uiPrefs }.appIconStyle.collectAsState()
    val iconFile = appIconFile(iconStyle)

    @Suppress("DEPRECATION") // painterResource(ścieżka): ikona okna z wybranego pliku / window icon from a chosen file
    val appIcon = if (iconFile == null) svgPainterResource(TRAY_ICON_DARK, density) else painterResource(iconFile)
    LaunchedEffect(iconFile) { setTaskbarIcon(iconFile) }

    val notificationManager = accessors.desktopNotificationManager
    val desktopPrefs = accessors.desktopPreferencesDataSource
    val windowState = rememberWindowState()

    LaunchedEffect(Unit) {
        notificationManager.fallbackNotifications.collect { notification -> trayState.sendNotification(notification) }
    }

    WindowBoundsManager(desktopPrefs, windowState, forcedWindowSize) { isWindowReady = true }

    // Window changes go to the log (shown only when the file log is on), so a crash after a minimise or a resize can be
    // traced.
    LaunchedEffect(windowState) {
        snapshotFlow {
            "minimized=${windowState.isMinimized} placement=${windowState.placement} " +
                "size=${windowState.size.width}x${windowState.size.height}"
        }
            .collect { Logger.d(tag = "Window") { it } }
    }

    val sideWindows = rememberSideWindowsState(accessors.desktopWindowStore)
    val statusLine = rememberTrayStatusLine(accessors)
    val trayMenuItems =
        rememberTrayMenuItems(
            statusLine = statusLine,
            onShow = { isAppVisible = true },
            onSos = {
                isAppVisible = true
                uiViewModel.handleDeepLink(CommonUri.parse("$DEEP_LINK_BASE_URI/sos")) {
                    Logger.e { "The SOS screen link was not accepted" }
                }
            },
            onQuit = ::exitApplication,
        )
    var isSniTrayRegistered by remember { mutableStateOf(false) }

    // An extra profile has no tray icon of its own: closing its window ends it.
    if (AppProfiles.isMain) {
        DesktopTray(
            trayState = trayState,
            tooltip = statusLine ?: stringResource(Res.string.desktop_tray_tooltip),
            menuItems = trayMenuItems,
            onShow = { isAppVisible = true },
            onSniRegistrationChange = { registered ->
                isSniTrayRegistered = registered
                // Losing the tray while hidden strands the window just as hiding into no tray would — a panel
                // crash or a disabled extension gets there after the fact. Bring the window back so close quits.
                if (!registered) isAppVisible = true
            },
        )
    }

    // A start in the tray needs a tray that can bring the window back: when none shows up the window opens after all.
    LaunchedEffect(Unit) {
        if (startedMinimized) {
            delay(TRAY_WAIT_MS)
            if (!canHideToTray(awtTraySupported = isTraySupported, sniTrayRegistered = isSniTrayRegistered)) {
                isAppVisible = true
            }
        }
    }

    if (isWindowReady) {
        // Hide via `visible` rather than dropping the Window from composition so the UI tree
        // (navigation backstack, scroll positions) survives a hide-to-tray round trip.
        MeshtasticWindow(
            uiViewModel,
            isDarkTheme,
            monochrome,
            saturation,
            appIcon,
            windowState,
            visible = isAppVisible,
            accessors = accessors,
            startupLog = startupLog,
        ) {
            // Minimize to the tray on close — but only where the tray icon can actually be clicked
            // back. Where it cannot, there is nowhere to minimize to, so quit instead; otherwise the
            // process is stranded with no window, no reachable tray menu and no key handler either.
            if (
                AppProfiles.isMain &&
                canHideToTray(awtTraySupported = isTraySupported, sniTrayRegistered = isSniTrayRegistered)
            ) {
                isAppVisible = false
            } else {
                exitApplication()
            }
        }
        val panelErrors = remember { WindowErrors() }
        CompositionLocalProvider(LocalWindowExceptionHandlerFactory provides panelErrors) {
            SideWindows(
                state = sideWindows,
                store = accessors.desktopWindowStore,
                icon = appIcon,
                appTitle =
                if (AppProfiles.isMain) APP_WINDOW_TITLE else "$APP_WINDOW_TITLE (${AppProfiles.current - 1})",
                visible = isAppVisible,
            ) { content ->
                MeshtasticWindowContent(
                    uiViewModel,
                    isDarkTheme,
                    monochrome,
                    saturation,
                    accessors,
                    ::exitApplication,
                    content,
                )
            }
        }
    }
}

private const val TRAY_WAIT_MS = 10_000L

// ----- Update discovery -----

private val APP_UPDATE_CHECK_INTERVAL = 12.hours
private val APP_UPDATE_START_DELAY = 1.minutes

/**
 * Checks GitHub for a newer MT_SW_APP release at startup and then twice a day while the app is open (Android does the
 * same with a background job). The notification rules and the on/off settings live in `AppUpdateService`. Flatpak
 * installs (FLATPAK_ID is set inside the sandbox; they update through Flathub) are left out.
 */
@Composable
private fun AppUpdateLifecycle() {
    val service = remember { graphAccessor<DesktopAppMtswAccessors>().appUpdateService }
    LaunchedEffect(Unit) {
        if (System.getenv("FLATPAK_ID") != null) return@LaunchedEffect
        launch { service.checkWhenSettingsChange() }
        // A minute after the start, so the app is up and the radio is connecting before the first check.
        delay(APP_UPDATE_START_DELAY)
        while (isActive) {
            service.checkAndNotify()
            delay(APP_UPDATE_CHECK_INTERVAL)
        }
    }
}

// ----- Window bounds persistence -----

/**
 * Restores window geometry from preferences and persists changes via [snapshotFlow]. A [forcedSize] replaces the
 * restored size for this launch only, so nothing is persisted while it is set.
 */
@Composable
private fun WindowBoundsManager(
    desktopPrefs: DesktopPreferencesDataSource,
    windowState: WindowState,
    forcedSize: DpSize?,
    onReady: () -> Unit,
) {
    val currentOnReady by rememberUpdatedState(onReady)
    LaunchedEffect(Unit) {
        val saved = desktopPrefs.savedWindowBounds()

        windowState.size = forcedSize ?: DpSize(saved.width.dp, saved.height.dp)
        windowState.position =
            if (!saved.x.isNaN() && !saved.y.isNaN()) {
                WindowPosition(saved.x.dp, saved.y.dp)
            } else {
                WindowPosition(Alignment.Center)
            }

        currentOnReady()

        // snapshotFlow emits its first value at once, so collecting here would save the forced size straight away.
        if (forcedSize != null) return@LaunchedEffect

        snapshotFlow {
            val x = if (windowState.position.isSpecified) windowState.position.x.value else Float.NaN
            val y = if (windowState.position.isSpecified) windowState.position.y.value else Float.NaN
            listOf(windowState.size.width.value, windowState.size.height.value, x, y)
        }
            .collect { bounds ->
                desktopPrefs.setWindowBounds(width = bounds[0], height = bounds[1], x = bounds[2], y = bounds[3])
            }
    }
}

// ----- Main window with keyboard shortcuts and Coil -----

/** Renders the main application window with keyboard shortcuts, Coil image loading, and the Compose UI tree. */
@Suppress("ViewModelForwarding")
@Composable
@OptIn(ExperimentalCoilApi::class, ExperimentalComposeUiApi::class)
private fun ApplicationScope.MeshtasticWindow(
    uiViewModel: UIViewModel,
    isDarkTheme: Boolean,
    monochrome: Boolean,
    saturation: Int,
    appIcon: Painter,
    windowState: WindowState,
    visible: Boolean,
    accessors: DesktopAppAccessors,
    startupLog: StartupLog,
    onCloseRequest: () -> Unit,
) {
    val multiBackstack = rememberMultiBackstack(startDestination(uiViewModel.currentDeviceAddressFlow.value))
    val windowTitle = if (AppProfiles.isMain) APP_WINDOW_TITLE else "$APP_WINDOW_TITLE (${AppProfiles.current - 1})"

    // MT_SW: after a drawing error the window is built anew; the screens opened in it stay (the back stack is above).
    var generation by remember { mutableIntStateOf(0) }
    val errors = remember { WindowErrors { generation++ } }
    CompositionLocalProvider(LocalWindowExceptionHandlerFactory provides errors) {
        key(generation) {
            Window(
                onCloseRequest = onCloseRequest,
                title = windowTitle,
                icon = appIcon,
                state = windowState,
                visible = visible,
                onPreviewKeyEvent = { event -> handleKeyboardShortcut(event, multiBackstack, ::exitApplication) },
            ) {
                LaunchedEffect(Unit) {
                    startupLog.step("window open, renderer ${window.renderApi}")
                    // The graphics driver is first used by a drawn frame: the second callback means one has been.
                    repeat(2) { withFrameNanos {} }
                    startupLog.step("window drawn, renderer ${window.renderApi}")
                }
                WindowMenu()
                // Which way the window is drawn: needed to trace stutter on somebody else's computer.
                LaunchedEffect(Unit) {
                    delay(DRAWING_LOG_DELAY_MS)
                    val hz = window.graphicsConfiguration?.device?.displayMode?.refreshRate
                    Logger.i { "Okno: rysowanie ${window.renderApi}, ekran $hz Hz" }
                }
                MeshtasticWindowContent(
                    uiViewModel,
                    isDarkTheme,
                    monochrome,
                    saturation,
                    accessors,
                    ::exitApplication,
                ) {
                    // First start: show the welcome screen once, then the app.
                    val introCompleted by uiViewModel.appIntroCompleted.collectAsState()
                    val dataNoticeAcceptedAt by uiViewModel.dataNoticeAcceptedAt.collectAsState()
                    SwapMotion(
                        Triple(dataNoticeAcceptedAt == null, dataNoticeAcceptedAt == 0L, introCompleted),
                        modifier = Modifier.fillMaxSize(),
                    ) { (reading, notice, introDone) ->
                        Box(modifier = Modifier.fillMaxSize()) {
                            if (reading) {
                                // Still reading the stored consent: show nothing rather than flash the notice.
                            } else if (notice) {
                                DataNoticeScreen(onAccept = { uiViewModel.onDataNoticeAccepted() })
                            } else if (logFolderMissing(AppLogControls.current)) {
                                // The folder for the logs must be chosen first (every system).
                                AppLogControls.current?.let { LogFolderScreen(it) }
                            } else if (introDone || accessors.launchOptions.skipOnboarding) {
                                DesktopMainScreen(uiViewModel, multiBackstack)
                                AppUpdateDialog()
                                BridgePairingDialog()
                                StorageFolderFirstRunDialog()
                            } else {
                                DesktopWelcomeScreen(onDone = { uiViewModel.onAppIntroCompleted() })
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * What every window wraps its content in: theme, wake lock, Coil, the map providers and its own map presentation host
 * (the main window and every panel window use it, so they look and behave the same).
 */
@Suppress("ViewModelForwarding")
@Composable
@OptIn(ExperimentalCoilApi::class)
private fun FrameWindowScope.MeshtasticWindowContent(
    uiViewModel: UIViewModel,
    isDarkTheme: Boolean,
    monochrome: Boolean,
    saturation: Int,
    accessors: DesktopAppAccessors,
    onTerminate: () -> Unit,
    content: @Composable () -> Unit,
) {
    val eventEdition by uiViewModel.eventEdition.collectAsStateWithLifecycle()
    val screenWakeLock = remember { DesktopScreenWakeLock() }

    CoilImageLoaderSetup(accessors)
    RedrawOnReturn(window)
    // Provided ahead of any map, so no map attaches to a renderer its host can't use.
    ProvideMapRendererCheck(window) {
        // Each window hands MapLibre its own GPU context; the map composites into Compose from there.
        ProvideDesktopMapPresentationHost(host = rememberDesktopAwtMapPresentationHost(window)) {
            CompositionLocalProvider(
                LocalEventBranding provides eventEdition,
                LocalTerminateApplication provides onTerminate,
                LocalWipeApplicationData provides
                    {
                        val _ = runCatching { File(desktopDataDir()).deleteRecursively() }
                        exitProcess(0)
                    },
                // Compose's keepScreenOn does nothing on desktop, so screens that keep awake hold the OS here.
                LocalScreenWakeLock provides screenWakeLock,
                LocalMapViewProvider provides desktopMapViewProvider(),
                LocalPlannerAvailable provides true,
                // mapGraph renders the Map tab through this seam, not through LocalMapViewProvider
                // directly; without it the tab falls back to the "Map" placeholder.
                LocalMapMainScreenProvider provides
                    { onClickNodeChip, navigateToNodeDetails, waypointId, plannerNodeNum, focusNodeNum, onOpenMeshHud ->
                        MapScreen(
                            viewModel = metroViewModel<SharedMapViewModel>(),
                            onClickNodeChip = onClickNodeChip,
                            navigateToNodeDetails = navigateToNodeDetails,
                            waypointId = waypointId,
                            plannerNodeNum = plannerNodeNum,
                            focusNodeNum = focusNodeNum,
                            onOpenMeshHud = onOpenMeshHud,
                        )
                    },
                LocalInlineMapProvider provides { node, modifier -> MapLibreInlineMap(node, modifier) },
                LocalNodeTrackMapProvider provides
                    { destNum, positions, modifier, selectedPositionTime, onPositionSelect, showAttribution ->
                        MapLibreNodeTrackMap(
                            destNum = destNum,
                            positions = positions,
                            modifier = modifier,
                            selectedPositionTime = selectedPositionTime,
                            onPositionSelect = onPositionSelect,
                            showAttribution = showAttribution,
                        )
                    },
                LocalNeighborMapProvider provides
                    { centerNum, neighbors, nodeLookup, modifier ->
                        MapLibreNeighborMap(centerNum, neighbors, nodeLookup, modifier)
                    },
                LocalHorizonPickMapProvider provides
                    { lat, lon, radiusKm, nodes, onCenterChanged, modifier ->
                        MapLibreHorizonPickMap(lat, lon, radiusKm, nodes, onCenterChanged, modifier)
                    },
                LocalDiscoveryMapProvider provides
                    { userLatitude, userLongitude, nodes, modifier ->
                        MapLibreDiscoveryMap(userLatitude, userLongitude, nodes, modifier)
                    },
                LocalTracerouteMapProvider provides
                    { overlay, nodePositions, onMappableCountChanged, modifier ->
                        MapLibreTracerouteMapSlot(overlay, nodePositions, onMappableCountChanged, modifier)
                    },
                // Clear of the MapLibre logo and attribution row along the bottom edge.
                LocalTracerouteMapOverlayInsetsProvider provides
                    TracerouteMapOverlayInsets(overlayPadding = PaddingValues(bottom = 48.dp)),
            ) {
                val uiScale by uiViewModel.uiScale.collectAsState()
                CompositionLocalProvider(LocalDensity provides rememberScaledDensity(percent = uiScale)) {
                    AppTheme(darkTheme = isDarkTheme, monochrome = monochrome, saturation = saturation) {
                        content()
                    }
                }
            }
        }
    }
}

/** Configures the Coil singleton [ImageLoader] with Ktor networking, SVG decoding, and caching. */
@Composable
@ReadOnlyComposable
@OptIn(ExperimentalCoilApi::class)
private fun CoilImageLoaderSetup(accessors: DesktopAppAccessors) {
    val httpClient = accessors.httpClient
    val buildConfigProvider = accessors.buildConfigProvider

    setSingletonImageLoaderFactory { context ->
        // Coil serves disk hits without revalidating; bump the suffix when served images change in place.
        val cacheDir = desktopDataDir() + "/image_cache_v4"
        createOwnerOnlyDirectories(File(cacheDir))
        ImageLoader.Builder(context)
            // Every component is added below; release ProGuard strips the classes coil's service files name.
            .serviceLoaderEnabled(false)
            .components {
                add(
                    KtorNetworkFetcherFactory(
                        httpClient = httpClient,
                        concurrentRequestStrategy = DeDupeConcurrentRequestStrategy(),
                    ),
                )
                // Render SVGs to a bitmap on Desktop to avoid Skiko vector rendering artifacts
                // that show up as solid/black hardware images.
                add(CssInliningDecoderFactory(SvgDecoder.Factory(renderToBitmap = true)))
            }
            .memoryCache { MemoryCache.Builder().maxSizeBytes(MEMORY_CACHE_MAX_BYTES).build() }
            .diskCache { DiskCache.Builder().directory(cacheDir.toPath()).maxSizeBytes(DISK_CACHE_MAX_BYTES).build() }
            .logger(if (buildConfigProvider.isDebug) DebugLogger(minLevel = CoilLogger.Level.Verbose) else null)
            .crossfade(true)
            .build()
    }
}

// ----- Keyboard shortcuts -----

private val isMacOS = DesktopOS.current() == DesktopOS.MacOS

/**
 * Platform-conventional shortcut modifier: Cmd on macOS, Ctrl on Windows/Linux. Alt must be up on the Ctrl path because
 * Windows reports AltGr as Ctrl+Alt — otherwise typing AltGr characters (e.g. @ on German layouts, which is AltGr+Q)
 * would trigger shortcuts like quit.
 */
private val KeyEvent.isShortcutModifierPressed: Boolean
    get() = if (isMacOS) isMetaPressed else isCtrlPressed && !isAltPressed

/** Handles Cmd/Ctrl-key shortcuts. Returns `true` if the event was consumed. */
private fun handleKeyboardShortcut(
    event: KeyEvent,
    multiBackstack: MultiBackstack,
    exitApplication: () -> Unit,
): Boolean {
    if (event.type != KeyEventType.KeyDown || !event.isShortcutModifierPressed) return false
    val backStack = multiBackstack.activeBackStack
    return when (event.key) {
        Key.Q -> {
            exitApplication()
            true
        }

        Key.Comma -> {
            if (TopLevelDestination.Settings != TopLevelDestination.fromNavKey(backStack.lastOrNull())) {
                multiBackstack.navigateTopLevel(TopLevelDestination.Settings.route)
            }
            true
        }

        Key.One -> {
            multiBackstack.navigateTopLevel(TopLevelDestination.Messages.route)
            true
        }

        Key.Two -> {
            multiBackstack.navigateTopLevel(TopLevelDestination.Nodes.route)
            true
        }

        Key.Three -> {
            multiBackstack.navigateTopLevel(TopLevelDestination.Map.route)
            true
        }

        Key.Four -> {
            multiBackstack.navigateTopLevel(TopLevelDestination.Connect.route)
            true
        }

        Key.Slash -> {
            backStack.add(SettingsRoute.About)
            true
        }

        else -> false
    }
}
