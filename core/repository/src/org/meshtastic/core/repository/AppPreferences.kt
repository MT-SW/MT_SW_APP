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
@file:Suppress("MagicNumber")

package org.meshtastic.core.repository

import kotlinx.coroutines.flow.StateFlow
import org.meshtastic.core.model.DeviceAddress
import org.meshtastic.core.model.DeviceType
import org.meshtastic.core.model.InterfaceId

/** Reactive interface for analytics-related preferences. */
interface AnalyticsPrefs {
    val analyticsAllowed: StateFlow<Boolean>

    /** Flips the stored value, not [analyticsAllowed]'s snapshot, which lags a pending write. */
    fun toggleAnalyticsAllowed()

    val installId: StateFlow<String>
}

/** Reactive interface for homoglyph encoding preferences. */
interface HomoglyphPrefs {
    val homoglyphEncodingEnabled: StateFlow<Boolean>

    /** Flips the stored value, not [homoglyphEncodingEnabled]'s snapshot, which lags a pending write. */
    fun toggleHomoglyphEncodingEnabled()
}

/** Reactive interface for message filtering preferences. */
interface FilterPrefs {
    val filterEnabled: StateFlow<Boolean>

    fun setFilterEnabled(enabled: Boolean)

    val filterWords: StateFlow<Set<String>>

    fun setFilterWords(words: Set<String>)
}

/** Persisted policy used by background mesh-log cleanup. */
data class MeshLogCleanupPolicy(
    val loggingEnabled: Boolean,
    val retentionDays: Int,
    /** Not every radio's log is cleared yet of what was received up to this time, in epoch millis. */
    val unfinishedClearUpTo: Long? = null,
)

/** Reactive interface for mesh log preferences. */
interface MeshLogPrefs {
    val retentionDays: StateFlow<Int>

    fun setRetentionDays(days: Int)

    val loggingEnabled: StateFlow<Boolean>

    /** Turning logging off also does what [requestClear] does, in the same write. */
    fun setLoggingEnabled(enabled: Boolean)

    /**
     * Stores that every radio's log is to be cleared of what was received up to now, and returns once that is written.
     */
    suspend fun requestClear()

    /** Every radio's log is cleared up to [upTo]. A clear requested after that one stays unfinished. */
    suspend fun setClearFinished(upTo: Long)

    /** The cleanup settings from one persisted snapshot; suspends until the store's initial load completes. */
    suspend fun awaitCleanupPolicy(): MeshLogCleanupPolicy

    companion object {
        const val DEFAULT_RETENTION_DAYS = 60

        /** The lowest selectable setting is the one-hour sentinel, not a day count. */
        const val MIN_RETENTION_DAYS = MeshLogRetention.ONE_HOUR
        const val MAX_RETENTION_DAYS = 365
    }
}

/** Reactive interface for emoji preferences. */
interface CustomEmojiPrefs {
    val customEmojiFrequency: StateFlow<String?>
    val preferredSkinToneIndex: StateFlow<Int>

    fun setCustomEmojiFrequency(frequency: String?)

    fun setPreferredSkinToneIndex(index: Int)
}

/** Persisted policy used by background node-database inactivity cleanup. */
data class AutoCleanNodesPolicy(val enabled: Boolean, val inactivityDays: Int, val checkIntervalDays: Int) {
    companion object {
        const val MIN_INACTIVITY_DAYS = 1
        const val MAX_INACTIVITY_DAYS = 90
        const val DEFAULT_INACTIVITY_DAYS = 30
        const val MIN_CHECK_INTERVAL_DAYS = 1
        const val MAX_CHECK_INTERVAL_DAYS = 30
        const val DEFAULT_CHECK_INTERVAL_DAYS = 1
    }
}

/** Version of the terms-of-use text. Raise it whenever the text changes so everybody is asked to accept it again. */
const val DATA_NOTICE_VERSION = 2

/** Reactive interface for general UI preferences. */
@Suppress("TooManyFunctions")
interface UiPrefs {
    val appIntroCompleted: StateFlow<Boolean>

    fun setAppIntroCompleted(completed: Boolean)

    /** The build (see `WhatsNew.buildKey`) whose "what's new" list was last shown; null while not read yet. */
    val whatsNewSeenBuild: StateFlow<String?>

    fun setWhatsNewSeenBuild(build: String)

    /** The number of the last stable release whose list was shown; 0 when none. */
    val whatsNewSeenStable: StateFlow<Int>

    fun setWhatsNewSeenStable(release: Int)

    /** True from the end of the first-run introduction until the full "what's new" list has been shown. */
    val whatsNewFull: StateFlow<Boolean>

    fun setWhatsNewFull(pending: Boolean)

    /** The language the app was last seen in (for the machine translation notice); null while not read yet. */
    val translationNoticeLanguage: StateFlow<String?>

    fun setTranslationNoticeLanguage(language: String)

    /** Whether the device's settings partitions are saved to a file before an ESP32 is flashed over USB. */
    val esp32AutoBackup: StateFlow<Boolean>

    fun setEsp32AutoBackup(enabled: Boolean)

    /** When the user accepted the terms and data notice (epoch millis); 0 = not accepted; null = not read yet. */
    val dataNoticeAcceptedAt: StateFlow<Long?>

    fun setDataNoticeAcceptedAt(value: Long)

    /** Node numbers of the radios the radio setup has already opened for on its own. */
    val radioSetupOfferedNodes: StateFlow<Set<Int>>

    fun markRadioSetupOffered(nodeNum: Int)

    val theme: StateFlow<Int>

    fun setTheme(value: Int)

    /** In-app scale in percent (text and elements together); 0 follows the phone's own size settings. */
    val uiScale: StateFlow<Int>

    fun setUiScale(value: Int)

    /** Name of the installed font used in the whole app; empty keeps the design's own. */
    val fontFamily: StateFlow<String>

    fun setFontFamily(value: String)

    /** Weight of all text relative to the design, in steps of 50 (-300..+300); 0 as designed. */
    val fontWeightShift: StateFlow<Int>

    fun setFontWeightShift(value: Int)

    /** Font of the emphasized texts (mostly titles); empty means the same as [fontFamily]. */
    val fontEmphasizedFamily: StateFlow<String>

    fun setFontEmphasizedFamily(value: String)

    /** Weight of the emphasized texts relative to the plain ones, in steps of 50; 0 makes them equal. */
    val fontEmphasizedWeightShift: StateFlow<Int>

    fun setFontEmphasizedWeightShift(value: Int)

    /** Size of the text only (not the elements) in percent; 0 follows the phone. */
    val fontSizePercent: StateFlow<Int>

    fun setFontSizePercent(value: Int)

    /** App icon style: empty is automatic (on iPhone it follows the style set in the system), else a style key. */
    val appIconStyle: StateFlow<String>

    fun setAppIconStyle(value: String)

    /** Network health: when true (default) the summary card stays put instead of folding away on scroll. */
    val healthHeroLocked: StateFlow<Boolean>

    fun setHealthHeroLocked(value: Boolean)

    /** The in-app units choice as a [org.meshtastic.core.common.util.UnitsOverride] value; 0 follows the OS locale. */
    val unitsOverride: StateFlow<Int>

    fun setUnitsOverride(value: Int)

    val locale: StateFlow<String>

    fun setLocale(languageTag: String)

    val nodeSort: StateFlow<Int>

    fun setNodeSort(value: Int)

    /**
     * Every node-list filter, as one value.
     *
     * One flow rather than one per toggle: the store already holds them together, and splitting them apart only to
     * recombine them downstream costs a `combine` argument per filter — a cap the typed overloads hit at five.
     */
    val nodeFilters: StateFlow<NodeFilterPrefs>

    /** Applies [transform] to the stored filters. Read-modify-write happens inside the store's own transaction. */
    fun updateNodeFilters(transform: (NodeFilterPrefs) -> NodeFilterPrefs)

    /**
     * Whether image URLs found in chat messages are automatically loaded as inline previews. Off by default — fetching
     * an external image reveals your IP address and the moment you read the message to whoever hosts it.
     */
    val autoLoadChatImages: StateFlow<Boolean>

    /**
     * MT_SW: node charts leave out readings with a wrong time (a node with a wrong clock): more than 30 days in the
     * future, more than a year older than the newest one, and repeats of the same moment. Off by default.
     */
    val skipBadTimeChartPoints: StateFlow<Boolean>

    fun setSkipBadTimeChartPoints(value: Boolean)

    /**
     * MT_SW: what the Android widget shows, chosen apart from the notification: 0 is the whole mesh, any other number
     * is the node to track.
     */
    val androidWidgetNode: StateFlow<Int>

    fun setAndroidWidgetNode(nodeNum: Int)

    /** MT_SW: what the smallest (4x2) Android widget shows: 0 our node, 1 favorites in turn, 2 the whole network. */
    val androidWidgetSmall: StateFlow<Int>

    fun setAndroidWidgetSmall(content: Int)

    /** MT_SW: the second area of the bigger Android widgets: 0 favorites in turn, 1 the whole network in turn. */
    val androidWidgetSecond: StateFlow<Int>

    fun setAndroidWidgetSecond(content: Int)

    /**
     * MT_SW: iPhone/iPad show the card of a connected radio (lock screen, notification centre, Dynamic Island). Null
     * until read.
     */
    val liveActivity: StateFlow<Boolean?>

    fun setLiveActivity(enabled: Boolean)

    /** MT_SW: how many other nodes the widgets rotate through: 0 is all of them, any other number is the latest N. */
    val widgetOthersLimit: StateFlow<Int>

    fun setWidgetOthersLimit(limit: Int)

    /**
     * MT_SW: quality of the terrain panorama: -1 is automatic (the default: starts at the best and steps down by itself
     * when the picture stutters), 0 best, 1 very good, 2 good.
     */
    val panoramaQuality: StateFlow<Int>

    fun setPanoramaQuality(quality: Int)

    /**
     * MT_SW: whether the terrain panorama draws the rock grain and the forest on the slopes (off by default; the ridges
     * keep their glass gradient and outline either way).
     */
    val panoramaTexture: StateFlow<Boolean>

    fun setPanoramaTexture(enabled: Boolean)

    /** MT_SW: when not empty, the widgets show only these other nodes (chosen by hand) and ignore the limit. */
    val widgetOthersPicked: StateFlow<Set<Int>>

    fun setWidgetOthersPicked(nodeNums: Set<Int>)

    /** MT_SW: the import / share / add-contact button sits in the top bar instead of floating over the list. */
    val importMenuInTopBar: StateFlow<Boolean>

    fun setImportMenuInTopBar(value: Boolean)

    /**
     * MT_SW: the bottom navigation is a floating rounded bar (on, the default; on a computer and a tablet it replaces
     * the side bar too) or the classic bottom bar / side bar (off).
     */
    val floatingNavBar: StateFlow<Boolean>

    fun setFloatingNavBar(value: Boolean)

    /** MT_SW: the saved "look of the elements" options by key (see `UiOptions`); a missing key is its default. */
    val uiOptions: StateFlow<Map<String, Int>>

    fun setUiOption(key: String, value: Int)

    /** MT_SW: private channel descriptions, by `ChannelSettings.descriptionKey()`. They stay on this phone. */
    val channelDescriptions: StateFlow<Map<String, String>>

    /** Saves (or, for a blank [text], removes) the description of a channel; [oldKey] is dropped when it differs. */
    fun setChannelDescription(oldKey: String?, key: String, text: String)

    fun setAutoLoadChatImages(value: Boolean)

    /**
     * Whether the optional offline translator is switched on. Off by default: it needs a large model and lots of RAM.
     */
    val translatorEnabled: StateFlow<Boolean>

    fun setTranslatorEnabled(value: Boolean)

    /**
     * Whether the optional offline assistant is switched on. Off by default: it needs a large model and lots of RAM.
     */
    val assistantEnabled: StateFlow<Boolean>

    fun setAssistantEnabled(value: Boolean)

    /**
     * Whether the assistant may use the internet (web search, reading a page, and keeping its knowledge about the app
     * up to date). Off by default: with it off the assistant is fully offline and only model downloads started by the
     * user touch the network.
     */
    val assistantInternetEnabled: StateFlow<Boolean>

    fun setAssistantInternetEnabled(value: Boolean)

    /**
     * Whether dictation records from a connected headset's microphone (Bluetooth, wired, USB) instead of the built-in
     * one.
     */
    val dictationExternalMic: StateFlow<Boolean>
        get() = kotlinx.coroutines.flow.MutableStateFlow(false)

    fun setDictationExternalMic(value: Boolean) {}

    /** Whether dictation is switched on. On by default, so people who already had a dictation model keep it working. */
    val dictationEnabled: StateFlow<Boolean>
        get() = kotlinx.coroutines.flow.MutableStateFlow(true)

    fun setDictationEnabled(value: Boolean) {}

    /** Hidden setting for tests: skip every NPU, so the model goes straight to the graphics card. Off by default. */
    val aiSkipNpu: StateFlow<Boolean>
        get() = kotlinx.coroutines.flow.MutableStateFlow(false)

    fun setAiSkipNpu(value: Boolean) {}

    /**
     * Whether the assistant keeps short notes and remembers some information between conversations (off by default
     * until the user switches it on).
     */
    val assistantMemoryEnabled: StateFlow<Boolean>

    fun setAssistantMemoryEnabled(value: Boolean)

    /**
     * Whether the assistant's chat scrolls by itself to new messages (on by default); off lets the user keep reading
     * where they are.
     */
    val assistantAutoScroll: StateFlow<Boolean>
        get() = kotlinx.coroutines.flow.MutableStateFlow(true)

    fun setAssistantAutoScroll(value: Boolean) {}

    /**
     * Whether the header of the assistant's chat (the notice and the copy/save buttons) folds away when the chat is
     * scrolled with a finger and comes back on the opposite swipe (on by default); useful on a strongly enlarged
     * screen.
     */
    val assistantHeaderCollapse: StateFlow<Boolean>
        get() = kotlinx.coroutines.flow.MutableStateFlow(true)

    fun setAssistantHeaderCollapse(value: Boolean) {}

    /**
     * True once the person has answered the offer of the configuration test of the assistant (shown once, then only on
     * request).
     */
    val aiCompatAsked: StateFlow<Boolean>
        get() = kotlinx.coroutines.flow.MutableStateFlow(true)

    fun setAiCompatAsked(value: Boolean) {}

    /** After how many minutes without use a language or speech model is freed from memory; 0 = never (default 2). */
    val aiIdleUnloadMinutes: StateFlow<Int>
        get() = kotlinx.coroutines.flow.MutableStateFlow(2)

    fun setAiIdleUnloadMinutes(value: Int) {}

    /** The saved antennas of the antenna calculator as JSON (see AntennaSetups); empty when none. */
    val antennaSetups: StateFlow<String>
        get() = kotlinx.coroutines.flow.MutableStateFlow("")

    fun setAntennaSetups(value: String) {}

    /** Id of the downloaded model the translator uses (see AiModels). */
    val translatorModelId: StateFlow<String>

    fun setTranslatorModelId(value: String)

    /** Id of the downloaded model the assistant uses (see AiModels). */
    val assistantModelId: StateFlow<String>

    fun setAssistantModelId(value: String)

    /** Id of the downloaded model dictation uses (see AiModels); empty until the user picks one. */
    val dictationModelId: StateFlow<String>
        get() = kotlinx.coroutines.flow.MutableStateFlow("")

    fun setDictationModelId(value: String) {}

    val hasShownNotPairedWarning: StateFlow<Boolean>

    fun setHasShownNotPairedWarning(shown: Boolean)

    val showQuickChat: StateFlow<Boolean>

    /** Flips the stored value, not [showQuickChat]'s snapshot, which lags a pending write. */
    fun toggleShowQuickChat()

    val quickChatDefaultsSeeded: StateFlow<Boolean>

    fun setQuickChatDefaultsSeeded(seeded: Boolean)

    /**
     * Metrics chart series the user turned on or off, by chart key then series id. A series with no entry shows its
     * chart's default, so only choices are stored, never defaults.
     */
    val chartSeriesChoices: StateFlow<Map<String, Map<String, Boolean>>>

    fun setChartSeriesChoice(chart: String, series: String, shown: Boolean)

    /** Whether conversation message headers and actions always show both the date and time. */
    val showFullMessageTimestamps: StateFlow<Boolean>

    fun setShowFullMessageTimestamps(show: Boolean)

    /**
     * Whether to apply an event edition's ambient theme (accent wash + custom typeface) app-wide (opt-out; default on).
     */
    val eventThemeEnabled: StateFlow<Boolean>

    fun setEventThemeEnabled(enabled: Boolean)

    /** Whether BLE scanning should auto-start when the Connections screen is opened. */
    val bleAutoScan: StateFlow<Boolean>

    fun setBleAutoScan(enabled: Boolean)

    /** Whether NSD network scanning should auto-start when the Connections screen is opened. */
    val networkAutoScan: StateFlow<Boolean>

    fun setNetworkAutoScan(enabled: Boolean)

    /** User-selected Connections transport pane, or null when the screen should derive a default. */
    val selectedConnectionTransport: StateFlow<DeviceType?>

    fun setSelectedConnectionTransport(type: DeviceType)

    /** Keys for firmware-update notifications already scheduled on this device. */
    val firmwareUpdateNotificationKeys: StateFlow<Set<String>>

    /** Records a notification key after the platform notification has been scheduled successfully. */
    fun recordFirmwareUpdateNotificationKey(key: String)

    /** Node nums the user chose to keep from the node list's unheard banner, so it stops offering them. */
    val keptUnheardNodes: StateFlow<Set<Int>>

    fun keepUnheardNodes(nodeNums: Set<Int>)

    /** Drops [nodeNums] from [keptUnheardNodes], so the banner offers them again if they go unheard later. */
    fun forgetKeptUnheardNodes(nodeNums: Set<Int>)

    fun shouldProvideNodeLocation(nodeNum: Int): StateFlow<Boolean>

    fun setShouldProvideNodeLocation(nodeNum: Int, provide: Boolean)

    /**
     * LNA gain correction in dB, per node number (0 = none, entry absent). The local device's entry corrects its noise
     * floor and the RSSI of every packet it receives; a remote node's entry corrects only that node's noise floor.
     * Displayed value = raw value - gain. Raw data in the database is never modified.
     */
    val lnaGains: StateFlow<Map<Int, Int>>

    /** Sets the LNA gain for [nodeNum]; 0 removes the correction. */
    fun setLnaGain(nodeNum: Int, gainDb: Int)

    /**
     * Nodes whose displayed current (mA) has its sign flipped, for sensors wired backwards. Display-only: charging
     * detection and every other value are untouched.
     */
    val currentInverted: StateFlow<Set<Int>>

    /** Turns the sign flip of the displayed current on or off for [nodeNum]. */
    fun setCurrentInverted(nodeNum: Int, inverted: Boolean)

    /**
     * Nodes whose "powered / battery percent" indication is swapped, for power monitors wired backwards. Display only;
     * the current sign has its own switch ([currentInverted]).
     */
    val batteryInverted: StateFlow<Set<Int>>

    /** Turns the swap of the powered/battery indication on or off for [nodeNum]. */
    fun setBatteryInverted(nodeNum: Int, inverted: Boolean)

    // Node list layout preferences

    /** Active density mode stored as the enum name (e.g. "COMPLETE", "COMPACT"). */
    val nodeListDensity: StateFlow<String>

    fun setNodeListDensity(value: String)

    val shouldShowPower: StateFlow<Boolean>

    fun setShouldShowPower(value: Boolean)

    val shouldShowLastHeard: StateFlow<Boolean>

    fun setShouldShowLastHeard(value: Boolean)

    val lastHeardIsRelative: StateFlow<Boolean>

    fun setLastHeardIsRelative(value: Boolean)

    val shouldShowLocation: StateFlow<Boolean>

    fun setShouldShowLocation(value: Boolean)

    val shouldShowHops: StateFlow<Boolean>

    fun setShouldShowHops(value: Boolean)

    val shouldShowSignal: StateFlow<Boolean>

    fun setShouldShowSignal(value: Boolean)

    val shouldShowChannel: StateFlow<Boolean>

    fun setShouldShowChannel(value: Boolean)

    val shouldShowRole: StateFlow<Boolean>

    fun setShouldShowRole(value: Boolean)

    val shouldShowTelemetry: StateFlow<Boolean>

    fun setShouldShowTelemetry(value: Boolean)

    /** Extra line of data on the node list: the [org.meshtastic.core.model.NodeExtraMode] name (PAGED / ALL). */
    val nodeExtraMode: StateFlow<String>

    fun setNodeExtraMode(value: String)

    /** Extra line shows packet counters (TX, RX, ...). */
    val nodeExtraPackets: StateFlow<Boolean>

    fun setNodeExtraPackets(value: Boolean)

    /** Extra line shows the ether: channel utilization, air time and noise floor. */
    val nodeExtraEther: StateFlow<Boolean>

    fun setNodeExtraEther(value: Boolean)

    /** Extra line shows hardware data (CPU, memory, Wi-Fi signal). */
    val nodeExtraHardware: StateFlow<Boolean>

    fun setNodeExtraHardware(value: Boolean)

    /** The node card shows the neighbours icon with the count from the last saved list. */
    val nodeExtraNeighbors: StateFlow<Boolean>

    fun setNodeExtraNeighbors(value: Boolean)

    /** Extra line shows only icons and values, without text labels. */
    val nodeExtraIconsOnly: StateFlow<Boolean>

    fun setNodeExtraIconsOnly(value: Boolean)

    /**
     * Epoch millis of the last time the narrow-band (>200 kHz) LoRa channel warning was shown from a foreground
     * app-open/resume check. Used to throttle that check to a couple of times per day; does not affect the unthrottled
     * warning shown every time remote admin is opened.
     */
    val lastNarrowBandWarningShownMillis: StateFlow<Long>

    fun setLastNarrowBandWarningShownMillis(millis: Long)

    /**
     * Epoch millis from which the general NarrowFast notice may be shown again, or 0 when none is scheduled yet (a
     * fresh install). Read from storage rather than from a [StateFlow] so the very first read after a start never sees
     * the not-yet-loaded default and schedules over a stored value.
     */
    suspend fun nextNarrowBandWarningMillis(): Long

    suspend fun setNextNarrowBandWarningMillis(millis: Long)

    /**
     * Whether the phone's own location was inside the Świętokrzyskie region geofence as of the last foreground check.
     * Used only to detect the edge (was outside, now inside) that triggers an immediate, unthrottled warning — separate
     * from [lastRegionWarningShownMillis], which throttles the repeat reminder while still inside.
     */
    val wasInsideSwietokrzyskieRegion: StateFlow<Boolean>

    fun setWasInsideSwietokrzyskieRegion(inside: Boolean)

    /**
     * Epoch millis of the last time the Świętokrzyskie region warning was shown from a foreground app-open/resume
     * check, whether triggered by a border crossing or by the periodic reminder. Used to throttle the periodic reminder
     * to a couple of times per day.
     */
    val lastRegionWarningShownMillis: StateFlow<Long>

    fun setLastRegionWarningShownMillis(millis: Long)

    /**
     * Epoch millis from which the repeat region reminder may be shown again, or 0 when none is scheduled yet. Read from
     * storage rather than from a [StateFlow] for the same reason as [nextNarrowBandWarningMillis].
     */
    suspend fun nextRegionWarningMillis(): Long

    suspend fun setNextRegionWarningMillis(millis: Long)

    /** Whether inactive nodes are automatically deleted from the local database after a period of inactivity. */
    val autoCleanNodesEnabled: StateFlow<Boolean>

    fun setAutoCleanNodesEnabled(enabled: Boolean)

    /** Inactivity threshold, in days, after which a node becomes eligible for automatic deletion. */
    val autoCleanNodesInactivityDays: StateFlow<Int>

    fun setAutoCleanNodesInactivityDays(days: Int)

    /** How often, in days, the background auto-clean check runs. Only relevant while auto-clean is enabled. */
    val autoCleanNodesCheckIntervalDays: StateFlow<Int>

    fun setAutoCleanNodesCheckIntervalDays(days: Int)

    /** All auto-clean settings from one persisted snapshot; suspends until the store's initial load completes. */
    suspend fun awaitAutoCleanNodesPolicy(): AutoCleanNodesPolicy

    /**
     * Epoch millis of the last successful auto-clean run. Used on platforms with no OS-level job scheduler (Desktop) to
     * space runs roughly [AutoCleanNodesPolicy.checkIntervalDays] apart across app restarts.
     */
    val autoCleanNodesLastRunMillis: StateFlow<Long>

    fun setAutoCleanNodesLastRunMillis(millis: Long)

    /**
     * MT_SW: node numbers the user removed in the app but whose removal the radio [radioNodeNum] has not confirmed yet.
     * Kept on disk so a link that drops before the radio has handled every command does not bring the nodes back.
     */
    suspend fun pendingRadioRemovals(radioNodeNum: Int): Set<Int>

    /** Changes the set of [pendingRadioRemovals] of the radio [radioNodeNum]. */
    suspend fun editPendingRadioRemovals(radioNodeNum: Int, edit: (Set<Int>) -> Set<Int>)

    /** Highest Chirpy Hop score reached on this device. */
    val chirpyHopBestScore: StateFlow<Int>

    /** Stores [score] if it beats [chirpyHopBestScore]; lower scores are ignored. */
    fun recordChirpyHopScore(score: Int)

    /** Whether the app checks GitHub for a newer MT_SW_APP release and notifies about it (on by default). */
    val appUpdateCheckEnabled: StateFlow<Boolean>

    fun setAppUpdateCheckEnabled(enabled: Boolean)

    /** Whether the update notifications also cover test (pre-release) versions (off by default). */
    val appUpdateNotifyTests: StateFlow<Boolean>

    fun setAppUpdateNotifyTests(enabled: Boolean)

    /** Tag of the release the last update notification was about, empty when none was shown yet. */
    val appUpdateLastNotifiedTag: StateFlow<String>

    /** Epoch millis of the last update notification. */
    val appUpdateLastNotifiedMillis: StateFlow<Long>

    fun setAppUpdateLastNotified(tag: String, millis: Long)

    /**
     * The stored update settings, read from disk. Unlike the flows above (which start with their default until the
     * storage has loaded), this waits for the real values, so a check right at app start sees what the user chose.
     */
    suspend fun loadAppUpdatePrefs(): AppUpdatePrefs
}

/** A snapshot of the update-notification settings, see [UiPrefs.loadAppUpdatePrefs]. */
data class AppUpdatePrefs(
    val checkEnabled: Boolean,
    val notifyTests: Boolean,
    val lastNotifiedTag: String,
    val lastNotifiedMillis: Long,
)

/** Reactive interface for notification preferences. */
@Suppress("TooManyFunctions")
interface NotificationPrefs {
    val messagesEnabled: StateFlow<Boolean>

    fun setMessagesEnabled(enabled: Boolean)

    val nodeEventsEnabled: StateFlow<Boolean>

    fun setNodeEventsEnabled(enabled: Boolean)

    val nodeEventsAutoDisabledForEvent: StateFlow<Boolean>

    /**
     * Applies the node-event notification default for the connected firmware, as a single atomic update.
     *
     * The decision reads both [nodeEventsEnabled] and [nodeEventsAutoDisabledForEvent] and conditionally writes both,
     * so it cannot be expressed as separate reads and setter calls: the setters are asynchronous and the StateFlows lag
     * them, so a caller doing it by hand can read stale values or clobber a concurrent user toggle.
     *
     * On event firmware, node events are disabled and the restore is claimed — but only if they were actually on, so a
     * user who had already turned them off is not re-enabled later. On vanilla firmware, a previously claimed restore
     * is honored and released.
     */
    fun applyEventFirmwareNodeEventDefault(isEventFirmware: Boolean)

    fun setNodeEventsAutoDisabledForEvent(disabled: Boolean)

    val lowBatteryEnabled: StateFlow<Boolean>

    fun setLowBatteryEnabled(enabled: Boolean)

    /**
     * iPhone and iPad: play the notification sound also while the app is open on another screen. Off by default: with
     * the app open the notification is posted quietly.
     */
    val soundWhileOpen: StateFlow<Boolean>

    fun setSoundWhileOpen(enabled: Boolean)

    /** Desktop opt-in for emoji reaction notifications; Android uses the system channel setting instead. */
    val reactionsEnabled: StateFlow<Boolean>

    fun setReactionsEnabled(enabled: Boolean)

    /** The persisted [reactionsEnabled] value; unlike the StateFlow it never reports the pre-load default. */
    suspend fun loadReactionsEnabled(): Boolean

    /** Desktop opt-in for new waypoint notifications; Android uses the system channel setting instead. */
    val newWaypointsEnabled: StateFlow<Boolean>

    fun setNewWaypointsEnabled(enabled: Boolean)

    /** The persisted [newWaypointsEnabled] value; unlike the StateFlow it never reports the pre-load default. */
    suspend fun loadNewWaypointsEnabled(): Boolean

    /**
     * Desktop and iPhone/iPad opt-out for alarm notifications (messages with the alert bell, such as an SOS from a
     * neighbour); Android uses the system channel setting instead. On by default.
     */
    val alertsEnabled: StateFlow<Boolean>

    fun setAlertsEnabled(enabled: Boolean)

    /** Desktop and iPhone/iPad opt-out for notices sent by the radio itself; Android uses the system channel. */
    val radioNoticesEnabled: StateFlow<Boolean>

    fun setRadioNoticesEnabled(enabled: Boolean)

    /** Desktop and iPhone/iPad opt-out for update notices (the app and the radio software); on by default. */
    val updatesEnabled: StateFlow<Boolean>

    fun setUpdatesEnabled(enabled: Boolean)

    /**
     * Desktop and iPhone/iPad opt-out for the node watchdog alerts (a node has been silent); Android uses the system
     * channel. Independent of [nodeEventsEnabled], so the alerts do not vanish with the new-node ones. On by default.
     */
    val nodeSilenceEnabled: StateFlow<Boolean>

    fun setNodeSilenceEnabled(enabled: Boolean)

    /**
     * MT_SW: desktop and iPhone/iPad opt-in for the "node is active" alerts; Android uses the system channel, which is
     * created switched off. OFF by default, like nothing else is switched on that the person did not ask for.
     */
    val nodeActiveEnabled: StateFlow<Boolean>

    fun setNodeActiveEnabled(enabled: Boolean)

    /**
     * Waypoint ids of foreign (not locally-created) geofences the user has opted in to receiving crossing alerts for.
     * Geofences are mesh-broadcast, so by default only the creator is alerted; this is the per-geofence opt-in.
     */
    val geofenceAlertOptIns: StateFlow<Set<Int>>

    fun setGeofenceAlertOptIn(waypointId: Int, enabled: Boolean)

    /**
     * The "node silence alert" of every node that has one: node number → minutes without a signal after which the app
     * raises a notification. A node that is not in the map has no alert. Set per node in the node details.
     */
    val nodeSilenceAlerts: StateFlow<Map<Int, Int>>

    /** Sets the silence alert of [nodeNum] to [minutes] without a signal, or removes it when [minutes] is null. */
    fun setNodeSilenceAlert(nodeNum: Int, minutes: Int?)

    /**
     * Nodes whose silence alert also counts a packet that merely passed through them (they relayed it) as a sign of
     * life, not only the packets they sent themselves. A node that is not in the set counts only its own packets.
     */
    val nodeSilenceCountRelayed: StateFlow<Set<Int>>

    /** Turns the counting of packets relayed by [nodeNum] on or off for its silence alert. */
    fun setNodeSilenceCountRelayed(nodeNum: Int, enabled: Boolean)

    /**
     * Quiet hours of all silence alerts, or null when there are none. An alert that comes due inside them is held back
     * and raised when they end, if the node is still silent.
     */
    val nodeSilenceQuietHours: StateFlow<QuietHours?>

    fun setNodeSilenceQuietHours(hours: QuietHours?)

    /**
     * MT_SW: nodes with an "active" alert: the app raises a notification when the activity status the node shares
     * changes to active. A node that is not in the set has no such alert. Set per node in the node details.
     */
    val nodeActiveAlerts: StateFlow<Set<Int>>

    /** Turns the "active" alert of [nodeNum] on or off. */
    fun setNodeActiveAlert(nodeNum: Int, enabled: Boolean)

    /** MT_SW: nodes whose "active" alert also fires when the node reports that it is away. */
    val nodeAwayAlerts: StateFlow<Set<Int>>

    /** Turns the "away" part of the alert of [nodeNum] on or off. */
    fun setNodeAwayAlert(nodeNum: Int, enabled: Boolean)
}

/** Reactive interface for general map preferences. */
@Suppress("TooManyFunctions")
interface MapPrefs {
    val mapStyle: StateFlow<Int>

    fun setMapStyle(style: Int)

    /**
     * Persisted [mapStyle]; suspends for the first disk load to avoid a cold-start default.
     *
     * [mapStyle] is shared eagerly and starts at `0` before the first disk read completes, same as [hiddenLayerUrls]'s
     * empty-set default. A caller that renders a basemap from the eager value before this resolves can render the wrong
     * one and then swap moments later — which, for a MapLibre style, means tearing down and rebuilding the whole style
     * subcomposition out from under sources still attaching to it.
     */
    suspend fun awaitMapStyle(): Int

    /**
     * Every map filter, as one value — the same shape, and for the same reason, as [UiPrefs.nodeFilters]. The map keeps
     * its own copy of the node-list vocabulary: filtering the map to routers is not a statement about the contact list.
     */
    val mapFilters: StateFlow<MapFilterPrefs>

    /** Applies [transform] to the stored filters. Read-modify-write happens inside the store's own transaction. */
    fun updateMapFilters(transform: (MapFilterPrefs) -> MapFilterPrefs)

    /** URIs of imported map layers the user has toggled off; a layer is visible unless its URI is in this set. */
    val hiddenLayerUrls: StateFlow<Set<String>>

    /** Atomically mutate [hiddenLayerUrls]; [transform] runs against the persisted value, avoiding lost updates. */
    fun updateHiddenLayerUrls(transform: (Set<String>) -> Set<String>)

    /** Persisted [hiddenLayerUrls]; suspends for the first disk load to avoid a cold-start empty default. */
    suspend fun awaitHiddenLayerUrls(): Set<String>

    /**
     * Per-layer opacity, each entry encoded as `key|:|opacity`. A layer absent from the set is fully opaque.
     *
     * One set spans both kinds of layer: a built-in overlay keyed by its catalogue id, an imported one by its URI — the
     * same key [hiddenLayerUrls] uses, and for the same reason (a file-backed layer's id is regenerated on load).
     */
    val layerOpacity: StateFlow<Set<String>>

    /** Atomically mutate [layerOpacity]; [transform] runs against the persisted value, avoiding lost updates. */
    fun updateLayerOpacity(transform: (Set<String>) -> Set<String>)

    /** Persisted network (URL-backed) map layers, each encoded as `id|:|name|:|uri`. */
    val networkMapLayers: StateFlow<Set<String>>

    /** Atomically mutate [networkMapLayers]; [transform] runs against the persisted value, avoiding lost updates. */
    fun updateNetworkMapLayers(transform: (Set<String>) -> Set<String>)

    /** Persisted [networkMapLayers]; suspends for the first disk load to avoid a cold-start empty default. */
    suspend fun awaitNetworkMapLayers(): Set<String>

    /** Persist the FOSS map camera as one atomic preference update. */
    fun setCameraPosition(position: MapCameraPosition)

    /** Load the complete persisted camera, or null before the map has ever been positioned. */
    suspend fun awaitCameraPosition(): MapCameraPosition?

    /** True once the user has dismissed the mesh view's first-run coaching. */
    val meshHudCoachSeen: StateFlow<Boolean>

    fun setMeshHudCoachSeen(seen: Boolean)

    /** The terrain panorama's saved settings, loaded once when the panorama opens. */
    suspend fun awaitHorizonPrefs(): HorizonPrefs

    /** Applies [transform] to the terrain panorama's saved settings. */
    fun updateHorizonPrefs(transform: (HorizonPrefs) -> HorizonPrefs)

    /** The propagation map layer's saved settings. */
    suspend fun awaitPropagationPrefs(): PropagationPrefs = PropagationPrefs()

    /** Applies [transform] to the propagation layer's saved settings. */
    fun updatePropagationPrefs(transform: (PropagationPrefs) -> PropagationPrefs) {}

    /** Whether the coverage layer of the main map was left on. */
    suspend fun awaitCoverageEnabled(): Boolean = false

    /** Remembers whether the coverage layer of the main map is on. */
    fun setCoverageEnabled(on: Boolean) {}

    /** The saved period of the coverage filter in days (0: all). */
    suspend fun awaitCoverageDays(): Int = 0

    /** The saved node of the coverage filter, null when all nodes are shown. */
    suspend fun awaitCoverageNode(): Int? = null

    /** Remembers the coverage filter: the period in [days] (0: all) and the [nodeNum] (null: all nodes). */
    fun setCoverageFilter(days: Int, nodeNum: Int?) {}

    /** The saved distance of the coverage layer, in kilometres. */
    suspend fun awaitCoverageRangeKm(): Int = 20

    /** Remembers the distance of the coverage layer, in kilometres. */
    fun setCoverageRangeKm(km: Int) {}
}

/** What the propagation map layer remembers: on/off, the kind of picture and how often it refreshes on its own. */
data class PropagationPrefs(val enabled: Boolean = false, val kind: Int = 0, val autoRefresh: Boolean = true)

/** What the terrain panorama remembers between visits: the range, the antenna heights and the radio-horizon factor. */
data class HorizonPrefs(
    val radiusKm: Int = 15,
    val nodeRangeKm: Int = 100,
    val precisionCircles: Boolean = true,
    val onlyFavorites: Boolean = false,
    val antennaAuto: Boolean = true,
    val antennaM: Int = 2,
    val targetAntennaM: Int = 2,
    val refraction: Double = 4.0 / 3.0,
    val buildings: Boolean = false,
    val buildingsRadiusKm: Int = 5,
    val buildingsMaxAgeDays: Int = 30,
    val terrainMaxAgeDays: Int = 30,
)

data class MapCameraPosition(val latitude: Double, val longitude: Double, val zoom: Double)

/** Reactive interface for map consent. */
interface MapConsentPrefs {
    fun shouldReportLocation(nodeNum: Int?): StateFlow<Boolean>

    fun setShouldReportLocation(nodeNum: Int?, report: Boolean)
}

/** Reactive interface for map tile provider settings. */
interface MapTileProviderPrefs {
    val customTileProviders: StateFlow<String?>
    val selectedCustomTileProviderId: StateFlow<String?>

    suspend fun awaitCustomTileProviders(): String?

    suspend fun awaitSelectedCustomTileProviderId(): String?

    suspend fun setCustomTileProviders(providers: String?)

    suspend fun setSelectedCustomTileProviderId(providerId: String?)
}

/** Reactive interface for radio settings. */
interface RadioPrefs {
    val devAddr: StateFlow<String?>

    /** The saved address once the store has loaded; [devAddr] reads null until then. */
    suspend fun awaitDevAddr(): String?

    /** The persisted user-visible name of the connected device (e.g. "Meshtastic_1234"). */
    val devName: StateFlow<String?>

    fun setDevAddr(address: String?)

    fun setDevName(name: String?)
}

/** The saved selection, parsed; `null` when nothing is selected. */
val RadioPrefs.selectedDevice: DeviceAddress?
    get() = DeviceAddress.parse(devAddr.value)

fun RadioPrefs.isBle() = selectedDevice?.interfaceId == InterfaceId.BLUETOOTH

fun RadioPrefs.isSerial() = selectedDevice?.interfaceId == InterfaceId.SERIAL

fun RadioPrefs.isMock() = selectedDevice?.interfaceId == InterfaceId.MOCK

fun RadioPrefs.isTcp() = selectedDevice?.interfaceId == InterfaceId.TCP

/** Reactive interface for mesh connection settings. */
interface MeshPrefs {
    val deviceAddress: StateFlow<String?>

    fun setDeviceAddress(address: String?)

    /** Persisted selected-device address; suspends for the first disk load instead of returning the flow's default. */
    suspend fun awaitDeviceAddress(): String?

    fun getStoreForwardLastRequest(address: String?): StateFlow<Int>

    fun setStoreForwardLastRequest(address: String?, timestamp: Int)
}

/** Reactive interface for TAK server settings. */
interface TakPrefs {
    val isTakServerEnabled: StateFlow<Boolean>

    fun setTakServerEnabled(enabled: Boolean)

    /**
     * Whether mesh nodes are synthesized into CoT contacts for connected TAK clients. Opt-in and default off; only
     * takes effect while [isTakServerEnabled] is also true.
     */
    val isMeshToCotEnabled: StateFlow<Boolean>

    fun setMeshToCotEnabled(enabled: Boolean)

    /**
     * Meshtastic channel index used for outbound TAK traffic (TAK client -> mesh). Parity with iOS's `takServerChannel`
     * setting and the legacy ATAK plugin's channel option. Defaults to 0 (the primary channel).
     */
    val takServerChannel: StateFlow<Int>

    fun setTakServerChannel(index: Int)
}

/** One App Functions switch: the master toggle or a single function's. */
enum class AppFunctionsSetting {
    MASTER,
    SEND_MESSAGE,
    GET_MESH_STATUS,
    GET_NODE_LIST,
    GET_CHANNEL_INFO,
    GET_DEVICE_STATUS,
    GET_NODE_DETAILS,
    GET_MESH_METRICS,
    GET_RECENT_MESSAGES,
    GET_UNREAD_SUMMARY,
}

/** Reactive interface for App Functions (system AI integration) preferences. */
interface AppFunctionsPrefs {
    val masterEnabled: StateFlow<Boolean>
    val sendMessageEnabled: StateFlow<Boolean>
    val getMeshStatusEnabled: StateFlow<Boolean>
    val getNodeListEnabled: StateFlow<Boolean>
    val getChannelInfoEnabled: StateFlow<Boolean>
    val getDeviceStatusEnabled: StateFlow<Boolean>
    val getNodeDetailsEnabled: StateFlow<Boolean>
    val getMeshMetricsEnabled: StateFlow<Boolean>
    val getRecentMessagesEnabled: StateFlow<Boolean>
    val getUnreadSummaryEnabled: StateFlow<Boolean>

    /** Flips [setting]'s stored value, not its flow's snapshot, which lags a pending write. */
    fun toggle(setting: AppFunctionsSetting)
}

/** Consolidated interface for all application preferences. */
interface AppPreferences {
    val analytics: AnalyticsPrefs
    val appFunctions: AppFunctionsPrefs
    val homoglyph: HomoglyphPrefs
    val filter: FilterPrefs
    val meshLog: MeshLogPrefs
    val emoji: CustomEmojiPrefs
    val ui: UiPrefs
    val map: MapPrefs
    val mapConsent: MapConsentPrefs
    val mapTileProvider: MapTileProviderPrefs
    val radio: RadioPrefs
    val mesh: MeshPrefs
    val tak: TakPrefs
    val discovery: DiscoveryPrefs
}

/** Reactive interface for Local Mesh Discovery scan preferences. */
interface DiscoveryPrefs {
    val dwellMinutes: StateFlow<Int>

    fun setDwellMinutes(minutes: Int)

    val selectedPresets: StateFlow<Set<String>>

    fun setSelectedPresets(presets: Set<String>)

    val aiEnabled: StateFlow<Boolean>

    fun setAiEnabled(enabled: Boolean)

    val topologyOverlayEnabled: StateFlow<Boolean>

    fun setTopologyOverlayEnabled(enabled: Boolean)

    companion object {
        /**
         * Minutes to dwell on each preset by default.
         *
         * Deliberately short. The dwell is per preset, so this multiplies: at the previous default of 15 a three-preset
         * sweep ran for 45 minutes, which outlived the wake lock that keeps the CPU up for it. Longer dwells hear more,
         * so every previous option is still offered in the picker — this only changes what an untouched first scan
         * costs.
         */
        const val DEFAULT_DWELL_MINUTES = 5
    }
}

/**
 * Reactive persistence for received Mesh Beacon invitations. Records are opaque, self-describing strings (see
 * `MeshBeaconOffer.encode`) so this prefs layer stays free of proto/model types.
 */
interface MeshBeaconPrefs {
    val storedBeacons: StateFlow<List<String>>

    fun setStoredBeacons(records: List<String>)
}

/**
 * A daily span of whole hours, [startHour] inclusive to [endHour] exclusive, both 0..23. It may cross midnight (22 to
 * 7). Equal hours mean the whole day.
 */
data class QuietHours(val startHour: Int, val endHour: Int) {
    /** Whether [hour] (0..23) falls inside. */
    fun contains(hour: Int): Boolean = when {
        startHour == endHour -> true
        startHour < endHour -> hour in startHour until endHour
        else -> hour >= startHour || hour < endHour
    }
}

/** What the label print sheet remembers between uses. */
interface LabelPrintPrefs {
    /** Length of the die-cut labels loaded, in millimeters. */
    val labelLengthMm: StateFlow<Int>

    fun setLabelLengthMm(millimeters: Int)

    /** Address of the printer used last, or null before one was picked. */
    val printerAddress: StateFlow<String?>

    fun setPrinterAddress(address: String?)

    /** Advertised name of the printer used last, which says what model it is, or null before one was picked. */
    val printerName: StateFlow<String?>

    fun setPrinterName(name: String?)

    companion object {
        const val DEFAULT_LABEL_LENGTH_MM = 40
    }
}
