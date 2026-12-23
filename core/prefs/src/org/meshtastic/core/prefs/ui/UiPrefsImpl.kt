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
package org.meshtastic.core.prefs.ui

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.atomicfu.atomic
import kotlinx.collections.immutable.persistentMapOf
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.meshtastic.core.di.CoroutineDispatchers
import org.meshtastic.core.model.DeviceType
import org.meshtastic.core.prefs.cachedFlow
import org.meshtastic.core.prefs.di.UiDataStore
import org.meshtastic.core.prefs.store.PrefsSnapshot
import org.meshtastic.core.prefs.store.booleanPrefsKey
import org.meshtastic.core.prefs.store.intPrefsKey
import org.meshtastic.core.prefs.store.longPrefsKey
import org.meshtastic.core.prefs.store.stringPrefsKey
import org.meshtastic.core.prefs.store.stringSetPrefsKey
import org.meshtastic.core.repository.AppUpdatePrefs
import org.meshtastic.core.repository.AutoCleanNodesPolicy
import org.meshtastic.core.repository.DATA_NOTICE_VERSION
import org.meshtastic.core.repository.NodeFilterPrefs
import org.meshtastic.core.repository.UiPrefs

@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
@Suppress("TooManyFunctions")
class UiPrefsImpl(private val dataStore: UiDataStore, dispatchers: CoroutineDispatchers) : UiPrefs {
    private val scope = CoroutineScope(SupervisorJob() + dispatchers.default)

    // Maps nodeNum to a flow for the for the "provide-location-nodeNum" pref
    private val provideNodeLocationFlows = atomic(persistentMapOf<Int, Lazy<StateFlow<Boolean>>>())

    override val appIntroCompleted: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_APP_INTRO_COMPLETED] ?: false }.stateIn(scope, SharingStarted.Eagerly, false)

    override fun setAppIntroCompleted(completed: Boolean) {
        scope.launch { dataStore.edit { it[KEY_APP_INTRO_COMPLETED] = completed } }
    }

    override val whatsNewSeenBuild: StateFlow<String?> =
        dataStore.data.map { it[KEY_WHATS_NEW_BUILD] ?: "" }.stateIn(scope, SharingStarted.Eagerly, null)

    override fun setWhatsNewSeenBuild(build: String) {
        scope.launch { dataStore.edit { it[KEY_WHATS_NEW_BUILD] = build } }
    }

    override val whatsNewSeenStable: StateFlow<Int> =
        dataStore.data.map { it[KEY_WHATS_NEW_STABLE] ?: 0 }.stateIn(scope, SharingStarted.Eagerly, 0)

    override fun setWhatsNewSeenStable(release: Int) {
        scope.launch { dataStore.edit { it[KEY_WHATS_NEW_STABLE] = release } }
    }

    override val whatsNewFull: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_WHATS_NEW_FULL] ?: false }.stateIn(scope, SharingStarted.Eagerly, false)

    override fun setWhatsNewFull(pending: Boolean) {
        scope.launch { dataStore.edit { it[KEY_WHATS_NEW_FULL] = pending } }
    }

    override val translationNoticeLanguage: StateFlow<String?> =
        dataStore.data.map { it[KEY_TRANSLATION_NOTICE_LANG] ?: "" }.stateIn(scope, SharingStarted.Eagerly, null)

    override fun setTranslationNoticeLanguage(language: String) {
        scope.launch { dataStore.edit { it[KEY_TRANSLATION_NOTICE_LANG] = language } }
    }

    override val esp32AutoBackup: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_ESP32_AUTO_BACKUP] ?: true }.stateIn(scope, SharingStarted.Eagerly, true)

    override fun setEsp32AutoBackup(enabled: Boolean) {
        scope.launch { dataStore.edit { it[KEY_ESP32_AUTO_BACKUP] = enabled } }
    }

    override val dataNoticeAcceptedAt: StateFlow<Long?> =
        dataStore.data
            .map { prefs ->
                // An acceptance of an older version of the text no longer counts.
                val outdated = (prefs[KEY_DATA_NOTICE_VERSION] ?: 0) < DATA_NOTICE_VERSION
                if (outdated) 0L else prefs[KEY_DATA_NOTICE_ACCEPTED_AT] ?: 0L
            }
            .stateIn(scope, SharingStarted.Eagerly, null)

    override fun setDataNoticeAcceptedAt(value: Long) {
        scope.launch {
            dataStore.edit {
                it[KEY_DATA_NOTICE_ACCEPTED_AT] = value
                it[KEY_DATA_NOTICE_VERSION] = if (value > 0L) DATA_NOTICE_VERSION else 0
            }
        }
    }

    // The default comes from the platform ([UiPrefsDefaults]): the system theme on Android, the saturated theme on
    // iPhone and computer, where the system gives no wallpaper colours.
    override val theme: StateFlow<Int> =
        dataStore.data
            .map { it[KEY_THEME] ?: UiPrefsDefaults.theme }
            .stateIn(scope, SharingStarted.Lazily, UiPrefsDefaults.theme)

    override fun setTheme(value: Int) {
        scope.launch { dataStore.edit { it[KEY_THEME] = value } }
    }

    // Once, on the first start of a version that has the saturated theme as the default: an installation that still
    // has the old "follow the system" value (or none) gets the default. Any other stored choice is kept, and so is a
    // later return to "follow the system" (the mark is set, so this does not run again).
    init {
        scope.launch {
            dataStore.edit { prefs ->
                if (prefs[KEY_THEME_DEFAULT_APPLIED] != true) {
                    if ((prefs[KEY_THEME] ?: -1) == -1) prefs[KEY_THEME] = UiPrefsDefaults.theme
                    prefs[KEY_THEME_DEFAULT_APPLIED] = true
                }
            }
        }
    }

    // Eagerly: the first frame already needs the scale, otherwise the UI would jump once after start.
    override val uiScale: StateFlow<Int> =
        dataStore.data.map { it[KEY_UI_SCALE] ?: 0 }.stateIn(scope, SharingStarted.Eagerly, 0)

    override fun setUiScale(value: Int) {
        scope.launch { dataStore.edit { it[KEY_UI_SCALE] = value } }
    }

    // Eagerly as well: the first frame already needs the typeface.
    override val fontFamily: StateFlow<String> =
        dataStore.data.map { it[KEY_FONT_FAMILY] ?: "" }.stateIn(scope, SharingStarted.Eagerly, "")

    override fun setFontFamily(value: String) {
        scope.launch { dataStore.edit { it[KEY_FONT_FAMILY] = value } }
    }

    override val fontWeightShift: StateFlow<Int> =
        dataStore.data.map { it[KEY_FONT_WEIGHT_SHIFT] ?: 0 }.stateIn(scope, SharingStarted.Eagerly, 0)

    override fun setFontWeightShift(value: Int) {
        scope.launch { dataStore.edit { it[KEY_FONT_WEIGHT_SHIFT] = value } }
    }

    override val fontEmphasizedFamily: StateFlow<String> =
        dataStore.data.map { it[KEY_FONT_EMPHASIZED_FAMILY] ?: "" }.stateIn(scope, SharingStarted.Eagerly, "")

    override fun setFontEmphasizedFamily(value: String) {
        scope.launch { dataStore.edit { it[KEY_FONT_EMPHASIZED_FAMILY] = value } }
    }

    override val fontEmphasizedWeightShift: StateFlow<Int> =
        dataStore.data.map { it[KEY_FONT_EMPHASIZED_WEIGHT_SHIFT] ?: 0 }.stateIn(scope, SharingStarted.Eagerly, 0)

    override fun setFontEmphasizedWeightShift(value: Int) {
        scope.launch { dataStore.edit { it[KEY_FONT_EMPHASIZED_WEIGHT_SHIFT] = value } }
    }

    override val fontSizePercent: StateFlow<Int> =
        dataStore.data.map { it[KEY_FONT_SIZE_PERCENT] ?: 0 }.stateIn(scope, SharingStarted.Eagerly, 0)

    override fun setFontSizePercent(value: Int) {
        scope.launch { dataStore.edit { it[KEY_FONT_SIZE_PERCENT] = value } }
    }

    override val appIconStyle: StateFlow<String> =
        dataStore.data.map { it[KEY_APP_ICON_STYLE] ?: "" }.stateIn(scope, SharingStarted.Eagerly, "")

    override fun setAppIconStyle(value: String) {
        scope.launch { dataStore.edit { it[KEY_APP_ICON_STYLE] = value } }
    }

    override val healthHeroLocked: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_HEALTH_HERO_LOCKED] ?: true }.stateIn(scope, SharingStarted.Lazily, true)

    override fun setHealthHeroLocked(value: Boolean) {
        scope.launch { dataStore.edit { it[KEY_HEALTH_HERO_LOCKED] = value } }
    }

    // Eagerly, unlike most prefs here: LocaleUnitsProvider folds this into every unit the app renders, so the window
    // in which a fresh process shows OS units to a user who overrode them should close as early as possible.
    override val unitsOverride: StateFlow<Int> =
        dataStore.data.map { it[KEY_UNITS_OVERRIDE] ?: 0 }.stateIn(scope, SharingStarted.Eagerly, 0)

    override fun setUnitsOverride(value: Int) {
        scope.launch { dataStore.edit { it[KEY_UNITS_OVERRIDE] = value } }
    }

    override val locale: StateFlow<String> =
        dataStore.data.map { it[KEY_LOCALE] ?: "" }.stateIn(scope, SharingStarted.Eagerly, "")

    override fun setLocale(languageTag: String) {
        scope.launch { dataStore.edit { it[KEY_LOCALE] = languageTag } }
    }

    override val nodeSort: StateFlow<Int> =
        dataStore.data.map { it[KEY_NODE_SORT] ?: -1 }.stateIn(scope, SharingStarted.Lazily, -1)

    override fun setNodeSort(value: Int) {
        scope.launch { dataStore.edit { it[KEY_NODE_SORT] = value } }
    }

    // Defaults on so nodes heard before their NodeInfo arrives stay visible and messageable (design#16).
    override val nodeFilters: StateFlow<NodeFilterPrefs> =
        dataStore.data.map { it.toNodeFilterPrefs() }.stateIn(scope, SharingStarted.Lazily, NodeFilterPrefs())

    override fun updateNodeFilters(transform: (NodeFilterPrefs) -> NodeFilterPrefs) {
        // Read-modify-write inside edit{}, which is transactional — the same lost-update guard updateHiddenLayerUrls
        // uses. Writing every key rather than the changed one keeps this a single pure transform.
        scope.launch { dataStore.edit { it.writeNodeFilterPrefs(transform(it.toNodeFilterPrefs())) } }
    }

    override val autoLoadChatImages: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_AUTO_LOAD_CHAT_IMAGES] ?: false }.stateIn(scope, SharingStarted.Lazily, false)

    override fun setAutoLoadChatImages(value: Boolean) {
        scope.launch { dataStore.edit { it[KEY_AUTO_LOAD_CHAT_IMAGES] = value } }
    }

    override val skipBadTimeChartPoints: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_SKIP_BAD_TIME_CHART_POINTS] ?: false }.stateIn(scope, SharingStarted.Lazily, false)

    override fun setSkipBadTimeChartPoints(value: Boolean) {
        scope.launch { dataStore.edit { it[KEY_SKIP_BAD_TIME_CHART_POINTS] = value } }
    }

    override val androidWidgetNode: StateFlow<Int> =
        dataStore.data.map { it[KEY_ANDROID_WIDGET_NODE] ?: 0 }.stateIn(scope, SharingStarted.Lazily, 0)

    override fun setAndroidWidgetNode(nodeNum: Int) {
        scope.launch { dataStore.edit { it[KEY_ANDROID_WIDGET_NODE] = nodeNum } }
    }

    override val androidWidgetSmall: StateFlow<Int> =
        dataStore.data.map { it[KEY_ANDROID_WIDGET_SMALL] ?: 0 }.stateIn(scope, SharingStarted.Lazily, 0)

    override fun setAndroidWidgetSmall(content: Int) {
        scope.launch { dataStore.edit { it[KEY_ANDROID_WIDGET_SMALL] = content } }
    }

    override val androidWidgetSecond: StateFlow<Int> =
        dataStore.data.map { it[KEY_ANDROID_WIDGET_SECOND] ?: 0 }.stateIn(scope, SharingStarted.Lazily, 0)

    override fun setAndroidWidgetSecond(content: Int) {
        scope.launch { dataStore.edit { it[KEY_ANDROID_WIDGET_SECOND] = content } }
    }

    override val liveActivity: StateFlow<Boolean?> =
        dataStore.data
            .map<Preferences, Boolean?> { it[KEY_LIVE_ACTIVITY] ?: true }
            .stateIn(scope, SharingStarted.Lazily, null)

    override fun setLiveActivity(enabled: Boolean) {
        scope.launch { dataStore.edit { it[KEY_LIVE_ACTIVITY] = enabled } }
    }

    override val widgetOthersLimit: StateFlow<Int> =
        dataStore.data.map { it[KEY_WIDGET_OTHERS_LIMIT] ?: 0 }.stateIn(scope, SharingStarted.Lazily, 0)

    override fun setWidgetOthersLimit(limit: Int) {
        scope.launch { dataStore.edit { it[KEY_WIDGET_OTHERS_LIMIT] = limit } }
    }

    override val panoramaQuality: StateFlow<Int> =
        dataStore.data.map { it[KEY_PANORAMA_QUALITY] ?: -1 }.stateIn(scope, SharingStarted.Lazily, -1)

    override fun setPanoramaQuality(quality: Int) {
        scope.launch { dataStore.edit { it[KEY_PANORAMA_QUALITY] = quality } }
    }

    override val panoramaTexture: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_PANORAMA_TEXTURE] ?: false }.stateIn(scope, SharingStarted.Lazily, false)

    override fun setPanoramaTexture(enabled: Boolean) {
        scope.launch { dataStore.edit { it[KEY_PANORAMA_TEXTURE] = enabled } }
    }

    override val widgetOthersPicked: StateFlow<Set<Int>> =
        dataStore.data
            .map { prefs ->
                prefs[KEY_WIDGET_OTHERS_PICKED].orEmpty().split(',').mapNotNull { it.toIntOrNull() }.toSet()
            }
            .stateIn(scope, SharingStarted.Lazily, emptySet())

    override fun setWidgetOthersPicked(nodeNums: Set<Int>) {
        scope.launch { dataStore.edit { it[KEY_WIDGET_OTHERS_PICKED] = nodeNums.joinToString(",") } }
    }

    override val importMenuInTopBar: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_IMPORT_MENU_IN_TOP_BAR] ?: false }.stateIn(scope, SharingStarted.Lazily, false)

    override fun setImportMenuInTopBar(value: Boolean) {
        scope.launch { dataStore.edit { it[KEY_IMPORT_MENU_IN_TOP_BAR] = value } }
    }

    override val floatingNavBar: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_FLOATING_NAV_BAR] ?: true }.stateIn(scope, SharingStarted.Eagerly, true)

    override fun setFloatingNavBar(value: Boolean) {
        scope.launch { dataStore.edit { it[KEY_FLOATING_NAV_BAR] = value } }
    }

    override val channelDescriptions: StateFlow<Map<String, String>> =
        dataStore.data
            .map { prefs ->
                prefs
                    .asMap()
                    .filterKeys { it.name.startsWith(CHANNEL_DESCRIPTION_PREFIX) }
                    .entries
                    .associate { (key, value) -> key.name.removePrefix(CHANNEL_DESCRIPTION_PREFIX) to value.toString() }
            }
            .stateIn(scope, SharingStarted.Eagerly, emptyMap())

    override fun setChannelDescription(oldKey: String?, key: String, text: String) {
        scope.launch {
            dataStore.edit { prefs ->
                if (oldKey != null && oldKey != key) {
                    prefs.remove(stringPrefsKey(CHANNEL_DESCRIPTION_PREFIX + oldKey))
                }
                val entry = stringPrefsKey(CHANNEL_DESCRIPTION_PREFIX + key)
                if (text.isBlank()) prefs.remove(entry) else prefs[entry] = text.trim()
            }
        }
    }

    override val uiOptions: StateFlow<Map<String, Int>> =
        dataStore.data
            .map { prefs ->
                prefs
                    .asMap()
                    .filterKeys { it.name.startsWith(UI_OPTION_PREFIX) }
                    .entries
                    .mapNotNull { (key, value) ->
                        (value as? Int)?.let { key.name.removePrefix(UI_OPTION_PREFIX) to it }
                    }
                    .toMap()
            }
            .stateIn(scope, SharingStarted.Eagerly, emptyMap())

    override fun setUiOption(key: String, value: Int) {
        scope.launch { dataStore.edit { it[intPrefsKey(UI_OPTION_PREFIX + key)] = value } }
    }

    override val translatorEnabled: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_TRANSLATOR_ENABLED] ?: false }.stateIn(scope, SharingStarted.Lazily, false)

    override fun setTranslatorEnabled(value: Boolean) {
        scope.launch { dataStore.edit { it[KEY_TRANSLATOR_ENABLED] = value } }
    }

    override val assistantEnabled: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_ASSISTANT_ENABLED] ?: false }.stateIn(scope, SharingStarted.Lazily, false)

    override fun setAssistantEnabled(value: Boolean) {
        scope.launch { dataStore.edit { it[KEY_ASSISTANT_ENABLED] = value } }
    }

    override val assistantInternetEnabled: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_ASSISTANT_INTERNET_ENABLED] ?: false }.stateIn(scope, SharingStarted.Lazily, false)

    override fun setAssistantInternetEnabled(value: Boolean) {
        scope.launch { dataStore.edit { it[KEY_ASSISTANT_INTERNET_ENABLED] = value } }
    }

    override val dictationExternalMic: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_DICTATION_EXTERNAL_MIC] ?: false }.stateIn(scope, SharingStarted.Lazily, false)

    override fun setDictationExternalMic(value: Boolean) {
        scope.launch { dataStore.edit { it[KEY_DICTATION_EXTERNAL_MIC] = value } }
    }

    override val dictationEnabled: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_DICTATION_ENABLED] ?: true }.stateIn(scope, SharingStarted.Lazily, true)

    override fun setDictationEnabled(value: Boolean) {
        scope.launch { dataStore.edit { it[KEY_DICTATION_ENABLED] = value } }
    }

    override val aiSkipNpu: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_AI_SKIP_NPU] ?: false }.stateIn(scope, SharingStarted.Lazily, false)

    override fun setAiSkipNpu(value: Boolean) {
        scope.launch { dataStore.edit { it[KEY_AI_SKIP_NPU] = value } }
    }

    override val assistantMemoryEnabled: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_ASSISTANT_MEMORY_ENABLED] ?: false }.stateIn(scope, SharingStarted.Lazily, false)

    override fun setAssistantMemoryEnabled(value: Boolean) {
        scope.launch { dataStore.edit { it[KEY_ASSISTANT_MEMORY_ENABLED] = value } }
    }

    override val assistantAutoScroll: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_ASSISTANT_AUTOSCROLL] ?: true }.stateIn(scope, SharingStarted.Lazily, true)

    override fun setAssistantAutoScroll(value: Boolean) {
        scope.launch { dataStore.edit { it[KEY_ASSISTANT_AUTOSCROLL] = value } }
    }

    override val assistantHeaderCollapse: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_ASSISTANT_HEADER_COLLAPSE] ?: true }.stateIn(scope, SharingStarted.Lazily, true)

    override fun setAssistantHeaderCollapse(value: Boolean) {
        scope.launch { dataStore.edit { it[KEY_ASSISTANT_HEADER_COLLAPSE] = value } }
    }

    override val aiCompatAsked: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_AI_COMPAT_ASKED] ?: false }.stateIn(scope, SharingStarted.Lazily, true)

    override fun setAiCompatAsked(value: Boolean) {
        scope.launch { dataStore.edit { it[KEY_AI_COMPAT_ASKED] = value } }
    }

    override val aiIdleUnloadMinutes: StateFlow<Int> =
        dataStore.data.map { it[KEY_AI_IDLE_UNLOAD_MINUTES] ?: 2 }.stateIn(scope, SharingStarted.Lazily, 2)

    override fun setAiIdleUnloadMinutes(value: Int) {
        scope.launch { dataStore.edit { it[KEY_AI_IDLE_UNLOAD_MINUTES] = value } }
    }

    override val antennaSetups: StateFlow<String> =
        dataStore.data.map { it[KEY_ANTENNA_SETUPS] ?: "" }.stateIn(scope, SharingStarted.Lazily, "")

    override fun setAntennaSetups(value: String) {
        scope.launch { dataStore.edit { it[KEY_ANTENNA_SETUPS] = value } }
    }

    override val translatorModelId: StateFlow<String> =
        dataStore.data
            .map { it[KEY_TRANSLATOR_MODEL_ID] ?: DEFAULT_TRANSLATOR_MODEL_ID }
            .stateIn(scope, SharingStarted.Lazily, DEFAULT_TRANSLATOR_MODEL_ID)

    override fun setTranslatorModelId(value: String) {
        scope.launch { dataStore.edit { it[KEY_TRANSLATOR_MODEL_ID] = value } }
    }

    override val assistantModelId: StateFlow<String> =
        dataStore.data
            .map { it[KEY_ASSISTANT_MODEL_ID] ?: DEFAULT_ASSISTANT_MODEL_ID }
            .stateIn(scope, SharingStarted.Lazily, DEFAULT_ASSISTANT_MODEL_ID)

    override fun setAssistantModelId(value: String) {
        scope.launch { dataStore.edit { it[KEY_ASSISTANT_MODEL_ID] = value } }
    }

    override val dictationModelId: StateFlow<String> =
        dataStore.data.map { it[KEY_DICTATION_MODEL_ID] ?: "" }.stateIn(scope, SharingStarted.Lazily, "")

    override fun setDictationModelId(value: String) {
        scope.launch { dataStore.edit { it[KEY_DICTATION_MODEL_ID] = value } }
    }

    override val hasShownNotPairedWarning: StateFlow<Boolean> =
        dataStore.data
            .map { it[KEY_HAS_SHOWN_NOT_PAIRED_WARNING_PREF] ?: false }
            .stateIn(scope, SharingStarted.Eagerly, false)

    override fun setHasShownNotPairedWarning(shown: Boolean) {
        scope.launch { dataStore.edit { it[KEY_HAS_SHOWN_NOT_PAIRED_WARNING_PREF] = shown } }
    }

    override val showQuickChat: StateFlow<Boolean> =
        dataStore.data
            .map { it[KEY_SHOW_QUICK_CHAT_PREF] ?: SHOW_QUICK_CHAT_BY_DEFAULT }
            .stateIn(scope, SharingStarted.Eagerly, SHOW_QUICK_CHAT_BY_DEFAULT)

    override fun toggleShowQuickChat() {
        scope.launch {
            dataStore.edit {
                it[KEY_SHOW_QUICK_CHAT_PREF] = !(it[KEY_SHOW_QUICK_CHAT_PREF] ?: SHOW_QUICK_CHAT_BY_DEFAULT)
            }
        }
    }

    override val quickChatDefaultsSeeded: StateFlow<Boolean> =
        dataStore.data
            .map { it[KEY_QUICK_CHAT_DEFAULTS_SEEDED_PREF] ?: false }
            .stateIn(scope, SharingStarted.Eagerly, false)

    override fun setQuickChatDefaultsSeeded(seeded: Boolean) {
        scope.launch { dataStore.edit { it[KEY_QUICK_CHAT_DEFAULTS_SEEDED_PREF] = seeded } }
    }

    override val showFullMessageTimestamps: StateFlow<Boolean> =
        dataStore.data
            .map { it[KEY_SHOW_FULL_MESSAGE_TIMESTAMPS] ?: false }
            .stateIn(scope, SharingStarted.Eagerly, false)

    override fun setShowFullMessageTimestamps(show: Boolean) {
        scope.launch { dataStore.edit { it[KEY_SHOW_FULL_MESSAGE_TIMESTAMPS] = show } }
    }

    override val chartSeriesChoices: StateFlow<Map<String, Map<String, Boolean>>> =
        dataStore.data
            .map { prefs -> parseChartSeriesChoices(prefs[KEY_CHART_SERIES_CHOICES].orEmpty()) }
            .stateIn(scope, SharingStarted.Eagerly, emptyMap())

    override fun setChartSeriesChoice(chart: String, series: String, shown: Boolean) {
        val prefix = "$chart$CHART_SEPARATOR$series$CHOICE_SEPARATOR"
        scope.launch {
            dataStore.edit { prefs ->
                val others = prefs[KEY_CHART_SERIES_CHOICES].orEmpty().filterNot { it.startsWith(prefix) }
                prefs[KEY_CHART_SERIES_CHOICES] = others.toSet() + "$prefix${if (shown) SHOWN else HIDDEN}"
            }
        }
    }

    override val radioSetupOfferedNodes: StateFlow<Set<Int>> =
        dataStore.data
            .map { prefs -> prefs[KEY_RADIO_SETUP_OFFERED].orEmpty().mapNotNull { it.toIntOrNull() }.toSet() }
            .stateIn(scope, SharingStarted.Eagerly, emptySet())

    override fun markRadioSetupOffered(nodeNum: Int) {
        scope.launch {
            dataStore.edit { it[KEY_RADIO_SETUP_OFFERED] = it[KEY_RADIO_SETUP_OFFERED].orEmpty() + nodeNum.toString() }
        }
    }

    override val eventThemeEnabled: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_EVENT_THEME_ENABLED] ?: true }.stateIn(scope, SharingStarted.Eagerly, true)

    override fun setEventThemeEnabled(enabled: Boolean) {
        scope.launch { dataStore.edit { it[KEY_EVENT_THEME_ENABLED] = enabled } }
    }

    override val bleAutoScan: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_BLE_AUTO_SCAN] ?: false }.stateIn(scope, SharingStarted.Eagerly, false)

    override fun setBleAutoScan(enabled: Boolean) {
        scope.launch { dataStore.edit { it[KEY_BLE_AUTO_SCAN] = enabled } }
    }

    override val networkAutoScan: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_NETWORK_AUTO_SCAN] ?: false }.stateIn(scope, SharingStarted.Eagerly, false)

    override fun setNetworkAutoScan(enabled: Boolean) {
        scope.launch { dataStore.edit { it[KEY_NETWORK_AUTO_SCAN] = enabled } }
    }

    override val selectedConnectionTransport: StateFlow<DeviceType?> =
        dataStore.data
            .map { preferences ->
                preferences[KEY_SELECTED_CONNECTION_TRANSPORT]?.let(::parseDeviceType)
                    ?: legacySelectedConnectionTransport(preferences)
            }
            .stateIn(scope, SharingStarted.Eagerly, null)

    override fun setSelectedConnectionTransport(type: DeviceType) {
        scope.launch { dataStore.edit { it[KEY_SELECTED_CONNECTION_TRANSPORT] = type.name } }
    }

    override val firmwareUpdateNotificationKeys: StateFlow<Set<String>> =
        dataStore.data
            .map { preferences ->
                preferences[KEY_FIRMWARE_UPDATE_NOTIFICATION_KEYS]?.split('|')?.filter(String::isNotBlank)?.toSet()
                    ?: emptySet()
            }
            .stateIn(scope, SharingStarted.Eagerly, emptySet())

    override fun recordFirmwareUpdateNotificationKey(key: String) {
        scope.launch {
            dataStore.edit { preferences ->
                val keys =
                    preferences[KEY_FIRMWARE_UPDATE_NOTIFICATION_KEYS]
                        ?.split('|')
                        ?.filter(String::isNotBlank)
                        ?.toMutableList() ?: mutableListOf()
                keys.remove(key)
                keys.add(key)
                preferences[KEY_FIRMWARE_UPDATE_NOTIFICATION_KEYS] =
                    keys.takeLast(MAX_FIRMWARE_UPDATE_NOTIFICATION_KEYS).joinToString("|")
            }
        }
    }

    override val keptUnheardNodes: StateFlow<Set<Int>> =
        dataStore.data
            .map { preferences -> parseNodeNums(preferences[KEY_KEPT_UNHEARD_NODES]).toSet() }
            .stateIn(scope, SharingStarted.Eagerly, emptySet())

    override fun keepUnheardNodes(nodeNums: Set<Int>) {
        scope.launch {
            dataStore.edit { preferences ->
                val kept = parseNodeNums(preferences[KEY_KEPT_UNHEARD_NODES]) - nodeNums + nodeNums
                preferences[KEY_KEPT_UNHEARD_NODES] = kept.takeLast(MAX_KEPT_UNHEARD_NODES).joinToString(",")
            }
        }
    }

    override fun forgetKeptUnheardNodes(nodeNums: Set<Int>) {
        scope.launch {
            dataStore.edit { preferences ->
                val kept = parseNodeNums(preferences[KEY_KEPT_UNHEARD_NODES]) - nodeNums
                preferences[KEY_KEPT_UNHEARD_NODES] = kept.joinToString(",")
            }
        }
    }

    override fun shouldProvideNodeLocation(nodeNum: Int): StateFlow<Boolean> =
        cachedFlow(provideNodeLocationFlows, nodeNum) {
            val key = booleanPrefsKey(provideLocationKey(nodeNum))
            dataStore.data.map { it[key] ?: false }.stateIn(scope, SharingStarted.Eagerly, false)
        }

    override fun setShouldProvideNodeLocation(nodeNum: Int, provide: Boolean) {
        scope.launch { dataStore.edit { it[booleanPrefsKey(provideLocationKey(nodeNum))] = provide } }
    }

    private fun provideLocationKey(nodeNum: Int) = "provide-location-$nodeNum"

    override val lnaGains: StateFlow<Map<Int, Int>> =
        dataStore.data.map { decodeLnaGains(it[KEY_LNA_GAINS]) }.stateIn(scope, SharingStarted.Eagerly, emptyMap())

    override fun setLnaGain(nodeNum: Int, gainDb: Int) {
        scope.launch {
            dataStore.edit { preferences ->
                val gains = decodeLnaGains(preferences[KEY_LNA_GAINS]).toMutableMap()
                if (gainDb == 0) gains.remove(nodeNum) else gains[nodeNum] = gainDb
                preferences[KEY_LNA_GAINS] = gains.entries.joinToString(";") { "${it.key}:${it.value}" }
            }
        }
    }

    override val currentInverted: StateFlow<Set<Int>> =
        dataStore.data
            .map { prefs ->
                prefs[KEY_CURRENT_INVERTED].orEmpty().split(';').mapNotNull { it.toIntOrNull() }.toSet()
            }
            .stateIn(scope, SharingStarted.Eagerly, emptySet())

    override fun setCurrentInverted(nodeNum: Int, inverted: Boolean) {
        scope.launch {
            dataStore.edit { preferences ->
                val nodes =
                    preferences[KEY_CURRENT_INVERTED]
                        .orEmpty()
                        .split(';')
                        .mapNotNull { it.toIntOrNull() }
                        .toMutableSet()
                if (inverted) nodes.add(nodeNum) else nodes.remove(nodeNum)
                preferences[KEY_CURRENT_INVERTED] = nodes.joinToString(";")
            }
        }
    }

    override val batteryInverted: StateFlow<Set<Int>> =
        dataStore.data
            .map { prefs -> prefs[KEY_BATTERY_INVERTED].orEmpty().split(';').mapNotNull { it.toIntOrNull() }.toSet() }
            .stateIn(scope, SharingStarted.Eagerly, emptySet())

    override fun setBatteryInverted(nodeNum: Int, inverted: Boolean) {
        scope.launch {
            dataStore.edit { preferences ->
                val nodes =
                    preferences[KEY_BATTERY_INVERTED]
                        .orEmpty()
                        .split(';')
                        .mapNotNull { it.toIntOrNull() }
                        .toMutableSet()
                if (inverted) nodes.add(nodeNum) else nodes.remove(nodeNum)
                preferences[KEY_BATTERY_INVERTED] = nodes.joinToString(";")
            }
        }
    }

    private fun decodeLnaGains(raw: String?): Map<Int, Int> = raw.orEmpty()
        .split(';')
        .mapNotNull { entry ->
            val parts = entry.split(':')
            val num = parts.getOrNull(0)?.toIntOrNull()
            val gain = parts.getOrNull(1)?.toIntOrNull()
            if (num != null && gain != null && gain != 0) num to gain else null
        }
        .toMap()

    // Node list layout preferences

    override val nodeListDensity: StateFlow<String> =
        dataStore.data
            .map { it[NodeListLayoutPreferences.KEY_DENSITY] ?: NodeListLayoutPreferences.DEFAULT_DENSITY }
            .stateIn(scope, SharingStarted.Eagerly, NodeListLayoutPreferences.DEFAULT_DENSITY)

    override fun setNodeListDensity(value: String) {
        scope.launch { dataStore.edit { it[NodeListLayoutPreferences.KEY_DENSITY] = value } }
    }

    override val shouldShowPower: StateFlow<Boolean> =
        dataStore.data
            .map { it[NodeListLayoutPreferences.KEY_SHOW_POWER] ?: true }
            .stateIn(scope, SharingStarted.Eagerly, true)

    override fun setShouldShowPower(value: Boolean) {
        scope.launch { dataStore.edit { it[NodeListLayoutPreferences.KEY_SHOW_POWER] = value } }
    }

    override val shouldShowLastHeard: StateFlow<Boolean> =
        dataStore.data
            .map { it[NodeListLayoutPreferences.KEY_SHOW_LAST_HEARD] ?: true }
            .stateIn(scope, SharingStarted.Eagerly, true)

    override fun setShouldShowLastHeard(value: Boolean) {
        scope.launch { dataStore.edit { it[NodeListLayoutPreferences.KEY_SHOW_LAST_HEARD] = value } }
    }

    override val lastHeardIsRelative: StateFlow<Boolean> =
        dataStore.data
            .map { it[NodeListLayoutPreferences.KEY_LAST_HEARD_RELATIVE] ?: false }
            .stateIn(scope, SharingStarted.Eagerly, false)

    override fun setLastHeardIsRelative(value: Boolean) {
        scope.launch { dataStore.edit { it[NodeListLayoutPreferences.KEY_LAST_HEARD_RELATIVE] = value } }
    }

    override val shouldShowLocation: StateFlow<Boolean> =
        dataStore.data
            .map { it[NodeListLayoutPreferences.KEY_SHOW_LOCATION] ?: true }
            .stateIn(scope, SharingStarted.Eagerly, true)

    override fun setShouldShowLocation(value: Boolean) {
        scope.launch { dataStore.edit { it[NodeListLayoutPreferences.KEY_SHOW_LOCATION] = value } }
    }

    override val shouldShowHops: StateFlow<Boolean> =
        dataStore.data
            .map { it[NodeListLayoutPreferences.KEY_SHOW_HOPS] ?: true }
            .stateIn(scope, SharingStarted.Eagerly, true)

    override fun setShouldShowHops(value: Boolean) {
        scope.launch { dataStore.edit { it[NodeListLayoutPreferences.KEY_SHOW_HOPS] = value } }
    }

    override val shouldShowSignal: StateFlow<Boolean> =
        dataStore.data
            .map { it[NodeListLayoutPreferences.KEY_SHOW_SIGNAL] ?: true }
            .stateIn(scope, SharingStarted.Eagerly, true)

    override fun setShouldShowSignal(value: Boolean) {
        scope.launch { dataStore.edit { it[NodeListLayoutPreferences.KEY_SHOW_SIGNAL] = value } }
    }

    override val shouldShowChannel: StateFlow<Boolean> =
        dataStore.data
            .map { it[NodeListLayoutPreferences.KEY_SHOW_CHANNEL] ?: true }
            .stateIn(scope, SharingStarted.Eagerly, true)

    override fun setShouldShowChannel(value: Boolean) {
        scope.launch { dataStore.edit { it[NodeListLayoutPreferences.KEY_SHOW_CHANNEL] = value } }
    }

    override val shouldShowRole: StateFlow<Boolean> =
        dataStore.data
            .map { it[NodeListLayoutPreferences.KEY_SHOW_ROLE] ?: true }
            .stateIn(scope, SharingStarted.Eagerly, true)

    override fun setShouldShowRole(value: Boolean) {
        scope.launch { dataStore.edit { it[NodeListLayoutPreferences.KEY_SHOW_ROLE] = value } }
    }

    override val shouldShowTelemetry: StateFlow<Boolean> =
        dataStore.data
            .map { it[NodeListLayoutPreferences.KEY_SHOW_TELEMETRY] ?: true }
            .stateIn(scope, SharingStarted.Eagerly, true)

    override fun setShouldShowTelemetry(value: Boolean) {
        scope.launch { dataStore.edit { it[NodeListLayoutPreferences.KEY_SHOW_TELEMETRY] = value } }
    }

    override val nodeExtraMode: StateFlow<String> =
        dataStore.data
            .map { it[NodeListLayoutPreferences.KEY_EXTRA_MODE] ?: "ALL" }
            .stateIn(scope, SharingStarted.Eagerly, "ALL")

    override fun setNodeExtraMode(value: String) {
        scope.launch { dataStore.edit { it[NodeListLayoutPreferences.KEY_EXTRA_MODE] = value } }
    }

    override val nodeExtraPackets: StateFlow<Boolean> =
        dataStore.data
            .map { it[NodeListLayoutPreferences.KEY_EXTRA_PACKETS] ?: true }
            .stateIn(scope, SharingStarted.Eagerly, true)

    override fun setNodeExtraPackets(value: Boolean) {
        scope.launch { dataStore.edit { it[NodeListLayoutPreferences.KEY_EXTRA_PACKETS] = value } }
    }

    override val nodeExtraEther: StateFlow<Boolean> =
        dataStore.data
            .map { it[NodeListLayoutPreferences.KEY_EXTRA_ETHER] ?: true }
            .stateIn(scope, SharingStarted.Eagerly, true)

    override fun setNodeExtraEther(value: Boolean) {
        scope.launch { dataStore.edit { it[NodeListLayoutPreferences.KEY_EXTRA_ETHER] = value } }
    }

    override val nodeExtraHardware: StateFlow<Boolean> =
        dataStore.data
            .map { it[NodeListLayoutPreferences.KEY_EXTRA_HARDWARE] ?: true }
            .stateIn(scope, SharingStarted.Eagerly, true)

    override fun setNodeExtraHardware(value: Boolean) {
        scope.launch { dataStore.edit { it[NodeListLayoutPreferences.KEY_EXTRA_HARDWARE] = value } }
    }

    override val nodeExtraNeighbors: StateFlow<Boolean> =
        dataStore.data
            .map { it[NodeListLayoutPreferences.KEY_EXTRA_NEIGHBORS] ?: true }
            .stateIn(scope, SharingStarted.Eagerly, true)

    override fun setNodeExtraNeighbors(value: Boolean) {
        scope.launch { dataStore.edit { it[NodeListLayoutPreferences.KEY_EXTRA_NEIGHBORS] = value } }
    }

    override val nodeExtraIconsOnly: StateFlow<Boolean> =
        dataStore.data
            .map { it[NodeListLayoutPreferences.KEY_EXTRA_ICONS_ONLY] ?: false }
            .stateIn(scope, SharingStarted.Eagerly, false)

    override fun setNodeExtraIconsOnly(value: Boolean) {
        scope.launch { dataStore.edit { it[NodeListLayoutPreferences.KEY_EXTRA_ICONS_ONLY] = value } }
    }

    override val lastNarrowBandWarningShownMillis: StateFlow<Long> =
        dataStore.data.map { it[KEY_LAST_NARROW_BAND_WARNING_SHOWN] ?: 0L }.stateIn(scope, SharingStarted.Eagerly, 0L)

    override fun setLastNarrowBandWarningShownMillis(millis: Long) {
        scope.launch { dataStore.edit { it[KEY_LAST_NARROW_BAND_WARNING_SHOWN] = millis } }
    }

    override suspend fun nextNarrowBandWarningMillis(): Long =
        dataStore.data.first()[KEY_NEXT_NARROW_BAND_WARNING] ?: 0L

    override suspend fun setNextNarrowBandWarningMillis(millis: Long) {
        dataStore.edit { it[KEY_NEXT_NARROW_BAND_WARNING] = millis }
    }

    override val wasInsideSwietokrzyskieRegion: StateFlow<Boolean> =
        dataStore.data
            .map { it[KEY_WAS_INSIDE_SWIETOKRZYSKIE_REGION] ?: false }
            .stateIn(scope, SharingStarted.Eagerly, false)

    override fun setWasInsideSwietokrzyskieRegion(inside: Boolean) {
        scope.launch { dataStore.edit { it[KEY_WAS_INSIDE_SWIETOKRZYSKIE_REGION] = inside } }
    }

    override val lastRegionWarningShownMillis: StateFlow<Long> =
        dataStore.data.map { it[KEY_LAST_REGION_WARNING_SHOWN] ?: 0L }.stateIn(scope, SharingStarted.Eagerly, 0L)

    override fun setLastRegionWarningShownMillis(millis: Long) {
        scope.launch { dataStore.edit { it[KEY_LAST_REGION_WARNING_SHOWN] = millis } }
    }

    override suspend fun nextRegionWarningMillis(): Long = dataStore.data.first()[KEY_NEXT_REGION_WARNING] ?: 0L

    override suspend fun setNextRegionWarningMillis(millis: Long) {
        dataStore.edit { it[KEY_NEXT_REGION_WARNING] = millis }
    }

    override val autoCleanNodesEnabled: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_AUTO_CLEAN_NODES_ENABLED] ?: false }.stateIn(scope, SharingStarted.Eagerly, false)

    override fun setAutoCleanNodesEnabled(enabled: Boolean) {
        scope.launch { dataStore.edit { it[KEY_AUTO_CLEAN_NODES_ENABLED] = enabled } }
    }

    override val autoCleanNodesInactivityDays: StateFlow<Int> =
        dataStore.data
            .map { it[KEY_AUTO_CLEAN_NODES_INACTIVITY_DAYS] ?: AutoCleanNodesPolicy.DEFAULT_INACTIVITY_DAYS }
            .stateIn(scope, SharingStarted.Eagerly, AutoCleanNodesPolicy.DEFAULT_INACTIVITY_DAYS)

    override fun setAutoCleanNodesInactivityDays(days: Int) {
        scope.launch { dataStore.edit { it[KEY_AUTO_CLEAN_NODES_INACTIVITY_DAYS] = days } }
    }

    override val autoCleanNodesCheckIntervalDays: StateFlow<Int> =
        dataStore.data
            .map { it[KEY_AUTO_CLEAN_NODES_CHECK_INTERVAL_DAYS] ?: AutoCleanNodesPolicy.DEFAULT_CHECK_INTERVAL_DAYS }
            .stateIn(scope, SharingStarted.Eagerly, AutoCleanNodesPolicy.DEFAULT_CHECK_INTERVAL_DAYS)

    override fun setAutoCleanNodesCheckIntervalDays(days: Int) {
        scope.launch { dataStore.edit { it[KEY_AUTO_CLEAN_NODES_CHECK_INTERVAL_DAYS] = days } }
    }

    override suspend fun awaitAutoCleanNodesPolicy(): AutoCleanNodesPolicy = dataStore.data.first().let { preferences ->
        AutoCleanNodesPolicy(
            enabled = preferences[KEY_AUTO_CLEAN_NODES_ENABLED] ?: false,
            inactivityDays =
            preferences[KEY_AUTO_CLEAN_NODES_INACTIVITY_DAYS] ?: AutoCleanNodesPolicy.DEFAULT_INACTIVITY_DAYS,
            checkIntervalDays =
            preferences[KEY_AUTO_CLEAN_NODES_CHECK_INTERVAL_DAYS]
                ?: AutoCleanNodesPolicy.DEFAULT_CHECK_INTERVAL_DAYS,
        )
    }

    override val autoCleanNodesLastRunMillis: StateFlow<Long> =
        dataStore.data.map { it[KEY_AUTO_CLEAN_NODES_LAST_RUN] ?: 0L }.stateIn(scope, SharingStarted.Eagerly, 0L)

    override fun setAutoCleanNodesLastRunMillis(millis: Long) {
        scope.launch { dataStore.edit { it[KEY_AUTO_CLEAN_NODES_LAST_RUN] = millis } }
    }

    override suspend fun pendingRadioRemovals(radioNodeNum: Int): Set<Int> =
        decodeNodeNums(dataStore.data.first()[stringPrefsKey(pendingRemovalsKey(radioNodeNum))])

    override suspend fun editPendingRadioRemovals(radioNodeNum: Int, edit: (Set<Int>) -> Set<Int>) {
        val key = stringPrefsKey(pendingRemovalsKey(radioNodeNum))
        dataStore.edit { prefs ->
            val updated = edit(decodeNodeNums(prefs[key]))
            if (updated.isEmpty()) prefs.remove(key) else prefs[key] = updated.joinToString(",")
        }
    }

    private fun pendingRemovalsKey(radioNodeNum: Int) = "pending-radio-removals-$radioNodeNum"

    private fun decodeNodeNums(text: String?): Set<Int> =
        text.orEmpty().split(',').mapNotNull { it.trim().toIntOrNull() }.toSet()

    override val chirpyHopBestScore: StateFlow<Int> =
        dataStore.data.map { it[KEY_CHIRPY_HOP_BEST_SCORE] ?: 0 }.stateIn(scope, SharingStarted.Eagerly, 0)

    override fun recordChirpyHopScore(score: Int) {
        scope.launch {
            dataStore.edit { prefs ->
                if (score > (prefs[KEY_CHIRPY_HOP_BEST_SCORE] ?: 0)) prefs[KEY_CHIRPY_HOP_BEST_SCORE] = score
            }
        }
    }

    override val appUpdateCheckEnabled: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_APP_UPDATE_CHECK] ?: true }.stateIn(scope, SharingStarted.Eagerly, true)

    override fun setAppUpdateCheckEnabled(enabled: Boolean) {
        scope.launch {
            dataStore.edit {
                it[KEY_APP_UPDATE_CHECK] = enabled
                it.forgetLastAppUpdateNotification()
            }
        }
    }

    override val appUpdateNotifyTests: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_APP_UPDATE_TESTS] ?: false }.stateIn(scope, SharingStarted.Eagerly, false)

    override fun setAppUpdateNotifyTests(enabled: Boolean) {
        scope.launch {
            dataStore.edit {
                it[KEY_APP_UPDATE_TESTS] = enabled
                it.forgetLastAppUpdateNotification()
            }
        }
    }

    override val appUpdateLastNotifiedTag: StateFlow<String> =
        dataStore.data.map { it[KEY_APP_UPDATE_LAST_TAG] ?: "" }.stateIn(scope, SharingStarted.Eagerly, "")

    override val appUpdateLastNotifiedMillis: StateFlow<Long> =
        dataStore.data.map { it[KEY_APP_UPDATE_LAST_MILLIS] ?: 0L }.stateIn(scope, SharingStarted.Eagerly, 0L)

    override fun setAppUpdateLastNotified(tag: String, millis: Long) {
        scope.launch {
            dataStore.edit {
                it[KEY_APP_UPDATE_LAST_TAG] = tag
                it[KEY_APP_UPDATE_LAST_MILLIS] = millis
            }
        }
    }

    // Changing an update switch starts over: the next check may notify at once instead of waiting out the reminder.
    private fun PrefsSnapshot.Editor.forgetLastAppUpdateNotification() {
        remove(KEY_APP_UPDATE_LAST_TAG)
        remove(KEY_APP_UPDATE_LAST_MILLIS)
    }

    override suspend fun loadAppUpdatePrefs(): AppUpdatePrefs {
        val prefs = dataStore.data.first()
        return AppUpdatePrefs(
            checkEnabled = prefs[KEY_APP_UPDATE_CHECK] ?: true,
            notifyTests = prefs[KEY_APP_UPDATE_TESTS] ?: false,
            lastNotifiedTag = prefs[KEY_APP_UPDATE_LAST_TAG] ?: "",
            lastNotifiedMillis = prefs[KEY_APP_UPDATE_LAST_MILLIS] ?: 0L,
        )
    }

    private fun PrefsSnapshot.toNodeFilterPrefs() = NodeFilterPrefs(
        includeUnknown = this[KEY_INCLUDE_UNKNOWN] ?: NodeFilterPrefs().includeUnknown,
        excludeInfrastructure = this[KEY_EXCLUDE_INFRASTRUCTURE] ?: false,
        onlyOnline = this[KEY_ONLY_ONLINE] ?: false,
        onlyDirect = this[KEY_ONLY_DIRECT] ?: false,
        showIgnored = this[KEY_SHOW_IGNORED] ?: false,
        onlySigned = this[KEY_ONLY_SIGNED] ?: false,
        onlyEncrypted = this[KEY_ONLY_ENCRYPTED] ?: false,
        excludeMqtt = this[KEY_EXCLUDE_MQTT] ?: false,
        excludeUnheard = this[KEY_EXCLUDE_UNHEARD] ?: false,
        onlyActive = this[KEY_ONLY_ACTIVE] ?: false,
    )

    private fun PrefsSnapshot.Editor.writeNodeFilterPrefs(prefs: NodeFilterPrefs) {
        this[KEY_INCLUDE_UNKNOWN] = prefs.includeUnknown
        this[KEY_EXCLUDE_INFRASTRUCTURE] = prefs.excludeInfrastructure
        this[KEY_ONLY_ONLINE] = prefs.onlyOnline
        this[KEY_ONLY_DIRECT] = prefs.onlyDirect
        this[KEY_SHOW_IGNORED] = prefs.showIgnored
        this[KEY_ONLY_SIGNED] = prefs.onlySigned
        this[KEY_ONLY_ENCRYPTED] = prefs.onlyEncrypted
        this[KEY_EXCLUDE_MQTT] = prefs.excludeMqtt
        this[KEY_EXCLUDE_UNHEARD] = prefs.excludeUnheard
        this[KEY_ONLY_ACTIVE] = prefs.onlyActive
    }

    companion object {
        val KEY_LNA_GAINS = stringPrefsKey("lna-gains-by-node")
        val KEY_CURRENT_INVERTED = stringPrefsKey("current-inverted-nodes")
        val KEY_BATTERY_INVERTED = stringPrefsKey("battery-inverted-nodes")
        val KEY_HAS_SHOWN_NOT_PAIRED_WARNING_PREF = booleanPrefsKey("has_shown_not_paired_warning")
        val KEY_SHOW_QUICK_CHAT_PREF = booleanPrefsKey("show-quick-chat")
        val KEY_QUICK_CHAT_DEFAULTS_SEEDED_PREF = booleanPrefsKey("quick-chat-defaults-seeded")
        val KEY_SHOW_FULL_MESSAGE_TIMESTAMPS = booleanPrefsKey("show-full-message-timestamps")
        val KEY_EVENT_THEME_ENABLED = booleanPrefsKey("event-theme-enabled")
        val KEY_RADIO_SETUP_OFFERED = stringSetPrefsKey("radio-setup-offered-nodes")

        // Each entry is "chart/series=1" (shown) or "chart/series=0" (hidden).
        val KEY_CHART_SERIES_CHOICES = stringSetPrefsKey("chart-series-choices")
        private const val CHART_SEPARATOR = '/'
        private const val CHOICE_SEPARATOR = '='
        private const val SHOWN = "1"
        private const val HIDDEN = "0"

        internal fun parseChartSeriesChoices(entries: Set<String>): Map<String, Map<String, Boolean>> = entries
            .mapNotNull { entry ->
                val key = entry.substringBeforeLast(CHOICE_SEPARATOR, missingDelimiterValue = "")
                val chart = key.substringBefore(CHART_SEPARATOR, missingDelimiterValue = "")
                val series = key.substringAfter(CHART_SEPARATOR, missingDelimiterValue = "")
                val shown =
                    when (entry.substringAfterLast(CHOICE_SEPARATOR)) {
                        SHOWN -> true
                        HIDDEN -> false
                        else -> null
                    }
                if (chart.isEmpty() || series.isEmpty() || shown == null) null else Triple(chart, series, shown)
            }
            .groupBy({ it.first }, { it.second to it.third })
            .mapValues { (_, choices) -> choices.toMap() }

        val KEY_APP_INTRO_COMPLETED = booleanPrefsKey("app_intro_completed")
        val KEY_WHATS_NEW_BUILD = stringPrefsKey("whats_new_seen_build")
        val KEY_WHATS_NEW_STABLE = intPrefsKey("whats_new_seen_stable")
        val KEY_ESP32_AUTO_BACKUP = booleanPrefsKey("esp32_auto_backup")
        val KEY_TRANSLATION_NOTICE_LANG = stringPrefsKey("translation_notice_language")
        val KEY_WHATS_NEW_FULL = booleanPrefsKey("whats_new_full_pending")
        val KEY_DATA_NOTICE_ACCEPTED_AT = longPrefsKey("data_notice_accepted_at")
        val KEY_DATA_NOTICE_VERSION = intPrefsKey("data_notice_version")
        val KEY_THEME = intPrefsKey("theme")
        val KEY_THEME_DEFAULT_APPLIED = booleanPrefsKey("theme_default_applied")
        val KEY_UI_SCALE = intPrefsKey("ui-scale")
        val KEY_FONT_FAMILY = stringPrefsKey("font-family-name")
        val KEY_FONT_WEIGHT_SHIFT = intPrefsKey("font-weight-shift")
        val KEY_FONT_EMPHASIZED_FAMILY = stringPrefsKey("font-emphasized-family-name")
        val KEY_FONT_EMPHASIZED_WEIGHT_SHIFT = intPrefsKey("font-emphasized-weight-shift")
        val KEY_FONT_SIZE_PERCENT = intPrefsKey("font-size-percent")
        val KEY_APP_ICON_STYLE = stringPrefsKey("app-icon-style")
        val KEY_HEALTH_HERO_LOCKED = booleanPrefsKey("health-hero-locked")
        private val KEY_UNITS_OVERRIDE = intPrefsKey("units_override")
        val KEY_LOCALE = stringPrefsKey("locale")
        val KEY_NODE_SORT = intPrefsKey("node-sort-option")
        val KEY_CHIRPY_HOP_BEST_SCORE = intPrefsKey("chirpy-hop-best-score")
        val KEY_APP_UPDATE_CHECK = booleanPrefsKey("app-update-check")
        val KEY_APP_UPDATE_TESTS = booleanPrefsKey("app-update-tests")
        val KEY_APP_UPDATE_LAST_TAG = stringPrefsKey("app-update-last-tag")
        val KEY_APP_UPDATE_LAST_MILLIS = longPrefsKey("app-update-last-millis")
        val KEY_INCLUDE_UNKNOWN = booleanPrefsKey("include-unknown")
        val KEY_EXCLUDE_INFRASTRUCTURE = booleanPrefsKey("exclude-infrastructure")
        val KEY_ONLY_ONLINE = booleanPrefsKey("only-online")
        val KEY_ONLY_DIRECT = booleanPrefsKey("only-direct")
        val KEY_ONLY_SIGNED = booleanPrefsKey("only-signed")
        val KEY_ONLY_ENCRYPTED = booleanPrefsKey("only-encrypted")
        val KEY_SHOW_IGNORED = booleanPrefsKey("show-ignored")
        val KEY_EXCLUDE_MQTT = booleanPrefsKey("exclude-mqtt")
        val KEY_EXCLUDE_UNHEARD = booleanPrefsKey("exclude-unheard")
        val KEY_ONLY_ACTIVE = booleanPrefsKey("only-active")
        val KEY_AUTO_LOAD_CHAT_IMAGES = booleanPrefsKey("auto-load-chat-images")
        val KEY_SKIP_BAD_TIME_CHART_POINTS = booleanPrefsKey("skip-bad-time-chart-points")
        val KEY_ANDROID_WIDGET_NODE = intPrefsKey("android-widget-node")
        val KEY_ANDROID_WIDGET_SMALL = intPrefsKey("android-widget-small")
        val KEY_ANDROID_WIDGET_SECOND = intPrefsKey("android-widget-second")
        val KEY_LIVE_ACTIVITY = booleanPreferencesKey("live-activity")
        val KEY_WIDGET_OTHERS_LIMIT = intPrefsKey("widget-others-limit")
        val KEY_PANORAMA_QUALITY = intPrefsKey("panorama-level")
        val KEY_PANORAMA_TEXTURE = booleanPrefsKey("panorama-texture")
        val KEY_WIDGET_OTHERS_PICKED = stringPrefsKey("widget-others-picked")
        val KEY_IMPORT_MENU_IN_TOP_BAR = booleanPrefsKey("import-menu-in-top-bar")
        val KEY_FLOATING_NAV_BAR = booleanPrefsKey("floating-nav-bar")
        const val CHANNEL_DESCRIPTION_PREFIX = "channel-description-"
        const val UI_OPTION_PREFIX = "ui-option-"
        val KEY_TRANSLATOR_ENABLED = booleanPrefsKey("translator-enabled")
        val KEY_ASSISTANT_ENABLED = booleanPrefsKey("assistant-enabled")
        val KEY_ASSISTANT_INTERNET_ENABLED = booleanPrefsKey("assistant-internet-enabled")
        val KEY_ASSISTANT_MEMORY_ENABLED = booleanPrefsKey("assistant-memory-enabled")
        val KEY_ASSISTANT_AUTOSCROLL = booleanPrefsKey("assistant-autoscroll")
        val KEY_ASSISTANT_HEADER_COLLAPSE = booleanPrefsKey("assistant-header-collapse")
        val KEY_AI_COMPAT_ASKED = booleanPrefsKey("ai-compat-asked")
        val KEY_AI_IDLE_UNLOAD_MINUTES = intPrefsKey("ai-idle-unload-minutes")
        val KEY_ANTENNA_SETUPS = stringPrefsKey("antenna-setups")
        val KEY_DICTATION_EXTERNAL_MIC = booleanPrefsKey("dictation-external-mic")
        val KEY_DICTATION_ENABLED = booleanPrefsKey("dictation-enabled")
        val KEY_AI_SKIP_NPU = booleanPrefsKey("ai-skip-npu")
        val KEY_TRANSLATOR_MODEL_ID = stringPrefsKey("translator-model-id")
        val KEY_ASSISTANT_MODEL_ID = stringPrefsKey("assistant-model-id")
        val KEY_DICTATION_MODEL_ID = stringPrefsKey("dictation-model-id")
        const val DEFAULT_TRANSLATOR_MODEL_ID = ""
        const val DEFAULT_ASSISTANT_MODEL_ID = ""
        val KEY_BLE_AUTO_SCAN = booleanPrefsKey("ble-auto-scan")
        val KEY_NETWORK_AUTO_SCAN = booleanPrefsKey("network-auto-scan")
        val KEY_SELECTED_CONNECTION_TRANSPORT = stringPrefsKey("selected-connection-transport")
        val KEY_FIRMWARE_UPDATE_NOTIFICATION_KEYS = stringPrefsKey("firmware-update-notification-keys")
        val KEY_LAST_NARROW_BAND_WARNING_SHOWN = longPrefsKey("last-narrow-band-warning-shown")
        val KEY_NEXT_NARROW_BAND_WARNING = longPrefsKey("next-narrow-band-warning")
        val KEY_NEXT_REGION_WARNING = longPrefsKey("next-region-warning")
        val KEY_WAS_INSIDE_SWIETOKRZYSKIE_REGION = booleanPrefsKey("was-inside-swietokrzyskie-region")
        val KEY_LAST_REGION_WARNING_SHOWN = longPrefsKey("last-region-warning-shown")
        val KEY_AUTO_CLEAN_NODES_ENABLED = booleanPrefsKey("auto-clean-nodes-enabled")
        val KEY_AUTO_CLEAN_NODES_INACTIVITY_DAYS = intPrefsKey("auto-clean-nodes-inactivity-days")
        val KEY_AUTO_CLEAN_NODES_CHECK_INTERVAL_DAYS = intPrefsKey("auto-clean-nodes-check-interval-days")
        val KEY_AUTO_CLEAN_NODES_LAST_RUN = longPrefsKey("auto-clean-nodes-last-run")
        val KEY_SHOW_BLE_TRANSPORT = booleanPrefsKey("show-ble-transport")
        val KEY_SHOW_NETWORK_TRANSPORT = booleanPrefsKey("show-network-transport")
        val KEY_SHOW_USB_TRANSPORT = booleanPrefsKey("show-usb-transport")
        val KEY_KEPT_UNHEARD_NODES = stringPrefsKey("kept-unheard-nodes")
        private const val MAX_FIRMWARE_UPDATE_NOTIFICATION_KEYS = 100

        // Kept nums leave only when heard again; this bounds the ones deleted from the DB while still kept.
        private const val MAX_KEPT_UNHEARD_NODES = 1000
        private const val SHOW_QUICK_CHAT_BY_DEFAULT = false

        private fun parseDeviceType(name: String): DeviceType? = DeviceType.entries.firstOrNull { it.name == name }

        private fun parseNodeNums(stored: String?): List<Int> =
            stored?.split(',')?.mapNotNull(String::toIntOrNull)?.distinct().orEmpty()

        private fun legacySelectedConnectionTransport(preferences: PrefsSnapshot): DeviceType? {
            val hasLegacyTransportPreference =
                KEY_SHOW_BLE_TRANSPORT in preferences ||
                    KEY_SHOW_NETWORK_TRANSPORT in preferences ||
                    KEY_SHOW_USB_TRANSPORT in preferences
            if (!hasLegacyTransportPreference) return null

            val selected =
                listOfNotNull(
                    DeviceType.BLE.takeIf { preferences[KEY_SHOW_BLE_TRANSPORT] ?: true },
                    DeviceType.TCP.takeIf { preferences[KEY_SHOW_NETWORK_TRANSPORT] ?: true },
                    DeviceType.USB.takeIf { preferences[KEY_SHOW_USB_TRANSPORT] ?: true },
                )
            return selected.firstOrNull()
        }
    }
}
