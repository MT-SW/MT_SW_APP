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
@file:Suppress("TooManyFunctions") // The start of the web app: small js() snippets and the shell around the app.

package org.meshtastic.web

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.ComposeViewport
import co.touchlab.kermit.Logger
import co.touchlab.kermit.platformLogWriter
import dev.zacsweers.metro.createGraph
import dev.zacsweers.metrox.viewmodel.metroViewModel
import org.meshtastic.appshell.MeshServiceLifecycle
import org.meshtastic.core.common.di.AppGraphHolder
import org.meshtastic.core.common.log.AppLogControls
import org.meshtastic.core.common.log.InMemoryLogBuffer
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.common.profile.RadioClaimControls
import org.meshtastic.core.common.profile.RadioRelayControls
import org.meshtastic.core.common.util.CommonUri
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.database.WebDatabaseAccess
import org.meshtastic.core.database.webDatabaseAccess
import org.meshtastic.core.navigation.NotificationDeepLinks
import org.meshtastic.core.navigation.rememberMultiBackstack
import org.meshtastic.core.repository.ProfileStart
import org.meshtastic.core.repository.SosAlarmSounds
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.web_database_unavailable
import org.meshtastic.core.ui.component.DataNoticeScreen
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.di.MeshtasticDiRoot
import org.meshtastic.core.ui.navigation.startDestination
import org.meshtastic.core.ui.theme.AppTheme
import org.meshtastic.core.ui.theme.ProvideEventTheme
import org.meshtastic.core.ui.theme.isDarkTheme
import org.meshtastic.core.ui.theme.isMonochromeMode
import org.meshtastic.core.ui.theme.saturationFor
import org.meshtastic.core.ui.util.DiagnosticsConsent
import org.meshtastic.core.ui.util.LocalDiagnosticsConsent
import org.meshtastic.core.ui.util.LocalEmojiFontReady
import org.meshtastic.core.ui.util.LocalEventBranding
import org.meshtastic.core.ui.util.LocalWipeApplicationData
import org.meshtastic.core.ui.viewmodel.UIViewModel
import org.meshtastic.feature.intro.AppIntroGate
import org.meshtastic.feature.map.layers.restoreSavedMapData
import org.meshtastic.web.di.WebAppGraph
import org.meshtastic.web.lifecycle.TabHandoff
import org.meshtastic.web.lifecycle.WebRadioClaims
import org.meshtastic.web.lifecycle.WebRadioRelay
import org.meshtastic.web.lifecycle.showErasedNotice
import org.meshtastic.web.lifecycle.startWebProfile
import org.meshtastic.web.map.webMapProviders
import org.meshtastic.web.navigation.isWebDeepLink
import org.meshtastic.web.platform.NotificationClicks
import org.meshtastic.web.platform.SetUpWebImages
import org.meshtastic.web.platform.WebDiagnostics
import org.meshtastic.web.platform.WebLogControl
import org.meshtastic.web.platform.WebSosAlarmSound
import org.meshtastic.web.platform.WebStoredLog
import org.meshtastic.web.platform.cacheLoadedResources
import org.meshtastic.web.platform.requestPersistentStorage
import org.meshtastic.web.ui.DatabaseBusy
import org.meshtastic.web.ui.DatabaseUnavailable
import org.meshtastic.web.ui.DiagnosticsQuestion
import org.meshtastic.web.ui.FirmwareDevicePickDialog
import org.meshtastic.web.ui.FirstRunLanguage
import org.meshtastic.web.ui.MovedToAnotherTab
import org.meshtastic.web.ui.WebLoading
import org.meshtastic.web.ui.WebMainScreen
import org.meshtastic.web.ui.browserLanguage
import org.meshtastic.web.ui.rememberEmojiFontReady

/**
 * A DOMException the browser rejects a promise with from its own callback, as Web Bluetooth's `gatt.connect()` does,
 * has no `stack`. Kotlin/Wasm's `JsException.jsStack` reads it as non-null, so printing such an exception throws a
 * NullPointerException inside kotlinx.coroutines and wedges the coroutine that failed. An empty stack on the prototype
 * fills the gap; an exception's own stack still wins.
 */
private fun giveDomExceptionsAStack(): Unit = js(
    """{
        if (typeof DOMException !== 'undefined' && !Object.getOwnPropertyDescriptor(DOMException.prototype, 'stack')) {
            Object.defineProperty(DOMException.prototype, 'stack', { get() { return ''; }, configurable: true });
        }
    }""",
)

/**
 * Compose resolves resources and [androidx.compose.ui.text.intl.Locale.current] from `navigator.languages`, which a
 * page cannot set. This getter answers with the app's language while one is chosen ([chooseLanguage]) and with the
 * browser's otherwise, the override Compose Multiplatform's resource docs give for web.
 */
private fun installLanguageOverride(): Unit = js(
    """{
        const browser = Object.getOwnPropertyDescriptor(Navigator.prototype, 'languages');
        Object.defineProperty(Navigator.prototype, 'languages', {
            configurable: true,
            get() { return globalThis.__meshtasticLanguage ? [globalThis.__meshtasticLanguage] : browser.get.call(this); },
        });
    }""",
)

/** Sets the app's language as a BCP 47 tag, or the browser's with a blank one. */
@Suppress("UnusedParameter") // read by name inside the js() body
private fun chooseLanguage(tag: String): Unit = js("{ globalThis.__meshtasticLanguage = tag || null; }")

private var firstBrowserLanguage = ""

/**
 * Erases settings, the database files, saved terrain and map data and cached resources of this site, then loads the
 * page afresh.
 */
private fun wipeSiteData() {
    if (AppProfiles.isMain) wipeAllSiteData() else wipeProfileData(AppProfiles.current)
}

/** An extra profile removes only its own keys, database and map data. */
@Suppress("UnusedParameter") // read by name inside the js() body
private fun wipeProfileData(profile: Int): Unit =
    js(
        """{
        localStorage.clear();
        indexedDB.deleteDatabase('mtsw-mapdata-p' + profile);
        navigator.storage.getDirectory()
            .then((root) => root.removeEntry('.opfs-sahpool-p' + profile, { recursive: true }))
            .catch(() => {})
            .finally(() => location.reload());
    }""",
    )

private fun wipeAllSiteData(): Unit = js(
    """{
        localStorage.clear();
        // Not awaited: the browser deletes it once the reload closes this page's connection.
        indexedDB.deleteDatabase('mtsw-terrain');
        indexedDB.deleteDatabase('mtsw-mapdata');
        for (let p = 1; p <= 9; p++) indexedDB.deleteDatabase('mtsw-mapdata-p' + p);
        const files = navigator.storage.getDirectory().then(async (root) => {
            for await (const name of root.keys()) await root.removeEntry(name, { recursive: true }).catch(() => {});
        });
        const cached = caches.keys().then((keys) => Promise.all(keys.map((key) => caches.delete(key))));
        Promise.allSettled([files, cached]).then(() => location.reload());
    }""",
)

private fun removeStaticLoader(): Unit =
    js("{ const loader = document.getElementById('loading'); if (loader) loader.remove(); }")

/** The wasmJs entry point. `webApp` is the `<div>` id in `index.html` and the webpack output name. */
@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    if (showErasedNotice()) return
    // MT_SW: before anything reads localStorage, which an extra profile keeps apart.
    startWebProfile()
    RadioClaimControls.current = WebRadioClaims
    RadioRelayControls.current = WebRadioRelay
    giveDomExceptionsAStack()
    val browserTag = browserLanguage()
    installLanguageOverride()
    firstBrowserLanguage = browserTag
    // Before Compose: the navigation shell rewrites the address, and a notification may have opened this page.
    NotificationClicks.start()
    val appGraph = createGraph<WebAppGraph>()
    AppGraphHolder.graph = appGraph
    // The console, the buffer the Debug screen views and exports, and the copy kept across reloads.
    WebStoredLog.start()
    AppLogControls.current = WebLogControl
    SosAlarmSounds.current = WebSosAlarmSound
    Logger.setLogWriters(listOf(platformLogWriter(), InMemoryLogBuffer, WebStoredLog, WebDiagnostics))
    WebDiagnostics.start()
    Logger.i { "Meshtastic Web — Starting" }

    ComposeViewport("webApp") {
        SetUpWebImages()
        MeshtasticDiRoot(appGraph.metroViewModelFactory) {
            // Compose has drawn by the time effects run, so index.html's static spinner can go.
            LaunchedEffect(Unit) { removeStaticLoader() }
            // Reading webDatabaseAccess starts the worker that queues for the database, so a tab that just gave the
            // database away does not read it until the user takes the database back.
            var waitingForUser by remember { mutableStateOf(TabHandoff.movedAway) }
            var asked by remember { mutableStateOf(false) }
            if (waitingForUser) {
                MovedToAnotherTab(
                    onUseHere = {
                        waitingForUser = false
                        asked = true
                        TabHandoff.requestRelease()
                    },
                )
            } else {
                DatabaseGate(appGraph, askedForDatabase = asked)
            }
        }
    }
}

@Composable
private fun DatabaseGate(appGraph: WebAppGraph, askedForDatabase: Boolean) {
    val access by webDatabaseAccess.collectAsState()
    when (access) {
        WebDatabaseAccess.Ready -> {
            DisposableEffect(Unit) {
                val handoff = TabHandoff.honorReleaseRequests()
                onDispose { handoff.stop() }
            }
            // Saved hikes, buildings, propagation areas, planner results and device history must be back before any
            // screen
            // or service reads them.
            var profileStart by remember { mutableStateOf<ProfileStart?>(null) }
            val mapDataRestored by
                produceState(initialValue = false) {
                    restoreSavedMapData()
                    // An extra profile takes what the main tab left for it, before any service reads its data.
                    if (!AppProfiles.isMain) {
                        profileStart =
                            safeCatching { appGraph.profileHandoff.apply() }
                                .onFailure { Logger.w(it) { "The profile could not be prepared" } }
                                .getOrNull()
                    }
                    value = true
                }
            if (mapDataRestored) {
                WebShell()
                LaunchedEffect(Unit) { profileStart?.let { appGraph.profileHandoff.connect(it) } }
                // The main tab can ask this one to close.
                LaunchedEffect(Unit) { appGraph.profileHandoff.obey() }
            } else {
                WebLoading()
            }
        }

        WebDatabaseAccess.Busy -> DatabaseBusy(alreadyAsked = askedForDatabase, onUseHere = TabHandoff::requestRelease)

        WebDatabaseAccess.Failed -> DatabaseUnavailable(Res.string.web_database_unavailable)

        WebDatabaseAccess.Starting -> WebLoading()
    }
}

@Suppress("ViewModelForwarding")
@Composable
private fun WebShell(uiViewModel: UIViewModel = metroViewModel()) {
    MeshServiceLifecycle()
    AppShellServices(uiViewModel)
    ThemeAndContent(uiViewModel)
}

/**
 * The installed-app side of the shell, once the database is open: keeps the origin's storage from eviction, hands the
 * service worker what this page loaded, and opens notification clicks.
 */
@Suppress("ViewModelForwarding")
@Composable
private fun AppShellServices(uiViewModel: UIViewModel) {
    LaunchedEffect(Unit) {
        requestPersistentStorage()
        cacheLoadedResources()
    }
    LaunchedEffect(uiViewModel) {
        NotificationClicks.deepLinks.collect { deepLink ->
            if (isWebDeepLink(deepLink)) {
                uiViewModel.handleDeepLink(CommonUri.parse(NotificationDeepLinks.uri(deepLink)))
            } else {
                Logger.i { "Notification destination has no web screen: ${deepLink.substringBefore('/')}" }
            }
        }
    }
}

/** Applies the theme and language preferences and renders [WebMainScreen]. */
@Suppress("ViewModelForwarding")
@Composable
private fun ThemeAndContent(uiViewModel: UIViewModel) {
    val themePref by uiViewModel.theme.collectAsState()
    val languagePref by uiViewModel.locale.collectAsState()
    val eventEdition by uiViewModel.eventEdition.collectAsState()
    val eventThemeEnabled by uiViewModel.eventThemeEnabled.collectAsState()
    chooseLanguage(languagePref)

    val diagnosticsAnswer by WebDiagnostics.answer.collectAsState()
    val myNodeInfo by uiViewModel.myNodeInfo.collectAsState()
    LaunchedEffect(myNodeInfo?.model, myNodeInfo?.firmwareVersion, diagnosticsAnswer) {
        WebDiagnostics.describe(WebBuildConfig.VERSION_NAME, myNodeInfo?.model, myNodeInfo?.firmwareVersion)
    }

    val multiBackstack = rememberMultiBackstack(startDestination(uiViewModel.currentDeviceAddressFlow.value))

    val emojiFontReady = rememberEmojiFontReady()

    // Compose reads the language when it resolves a resource, not as state, so a new language recomposes from here.
    // The back stack is kept above it.
    key(languagePref) {
        CompositionLocalProvider(
            *webMapProviders(),
            LocalEmojiFontReady provides emojiFontReady,
            LocalEventBranding provides eventEdition,
            LocalWipeApplicationData provides ::wipeSiteData,
            LocalDiagnosticsConsent provides DiagnosticsConsent(diagnosticsAnswer == true, WebDiagnostics::choose),
        ) {
            ProvideEventTheme(eventEdition, eventThemeEnabled, uiViewModel::setEventThemeEnabled) {
                // The same choices as on the computer: black and white, and the strength of the colours.
                AppTheme(
                    darkTheme = isDarkTheme(themePref),
                    monochrome = isMonochromeMode(themePref),
                    saturation = saturationFor(themePref),
                ) {
                    val dataNoticeAcceptedAt by uiViewModel.dataNoticeAcceptedAt.collectAsState()
                    // Ahead of the notice, so the notice is read in the chosen language.
                    FirstRunLanguage(firstBrowserLanguage, uiViewModel::setLocale)
                    SwapMotion(
                        dataNoticeAcceptedAt,
                        modifier = Modifier.fillMaxSize(),
                        contentKey = { (it == null) to (it == 0L) },
                    ) { acceptedAt ->
                        Box(modifier = Modifier.fillMaxSize()) {
                            when (acceptedAt) {
                                // Still reading the stored consent: show nothing rather than flash the notice.
                                null -> Unit

                                0L -> DataNoticeScreen(onAccept = { uiViewModel.onDataNoticeAccepted() })

                                else -> {
                                    val introDone by uiViewModel.appIntroCompleted.collectAsState()
                                    AppIntroGate(introDone, uiViewModel::onAppIntroCompleted) {
                                        WebMainScreen(uiViewModel, multiBackstack)
                                    }
                                    FirmwareDevicePickDialog()
                                    if (diagnosticsAnswer == null) {
                                        DiagnosticsQuestion(onAnswer = WebDiagnostics::choose)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
