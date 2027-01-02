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
@file:Suppress("CyclomaticComplexMethod", "LongMethod", "MagicNumber", "MultipleEmitters")

package org.meshtastic.feature.settings.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.SecondaryScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.repository.AiModelInfo
import org.meshtastic.core.repository.AiModels
import org.meshtastic.core.repository.AiRole
import org.meshtastic.core.repository.TranslatorModelState
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.ai_assistant_summary
import org.meshtastic.core.resources.ai_assistant_title
import org.meshtastic.core.resources.ai_assistant_unavailable
import org.meshtastic.core.resources.ai_clear_attempts_done
import org.meshtastic.core.resources.ai_clear_attempts_summary
import org.meshtastic.core.resources.ai_clear_attempts_title
import org.meshtastic.core.resources.ai_desc_01
import org.meshtastic.core.resources.ai_desc_02
import org.meshtastic.core.resources.ai_desc_03
import org.meshtastic.core.resources.ai_desc_04
import org.meshtastic.core.resources.ai_desc_05
import org.meshtastic.core.resources.ai_desc_06
import org.meshtastic.core.resources.ai_desc_07
import org.meshtastic.core.resources.ai_desc_08
import org.meshtastic.core.resources.ai_desc_09
import org.meshtastic.core.resources.ai_desc_10
import org.meshtastic.core.resources.ai_desc_11
import org.meshtastic.core.resources.ai_desc_12
import org.meshtastic.core.resources.ai_desc_13
import org.meshtastic.core.resources.ai_desc_14
import org.meshtastic.core.resources.ai_desc_15
import org.meshtastic.core.resources.ai_desc_16
import org.meshtastic.core.resources.ai_desc_17
import org.meshtastic.core.resources.ai_desc_18
import org.meshtastic.core.resources.ai_desc_19
import org.meshtastic.core.resources.ai_desc_20
import org.meshtastic.core.resources.ai_dictation_note
import org.meshtastic.core.resources.ai_experimental_body
import org.meshtastic.core.resources.ai_experimental_report
import org.meshtastic.core.resources.ai_experimental_title
import org.meshtastic.core.resources.ai_family_other
import org.meshtastic.core.resources.ai_idle_unload_minutes
import org.meshtastic.core.resources.ai_idle_unload_never
import org.meshtastic.core.resources.ai_idle_unload_summary
import org.meshtastic.core.resources.ai_idle_unload_title
import org.meshtastic.core.resources.ai_internet_enable
import org.meshtastic.core.resources.ai_internet_on_indicator
import org.meshtastic.core.resources.ai_internet_summary
import org.meshtastic.core.resources.ai_internet_title
import org.meshtastic.core.resources.ai_internet_warning_body
import org.meshtastic.core.resources.ai_internet_warning_title
import org.meshtastic.core.resources.ai_legacy_freed
import org.meshtastic.core.resources.ai_model_alternative
import org.meshtastic.core.resources.ai_model_cancel
import org.meshtastic.core.resources.ai_model_choose_downloading
import org.meshtastic.core.resources.ai_model_choose_red
import org.meshtastic.core.resources.ai_model_delete
import org.meshtastic.core.resources.ai_model_download
import org.meshtastic.core.resources.ai_model_failed
import org.meshtastic.core.resources.ai_model_hearing
import org.meshtastic.core.resources.ai_model_in_use
import org.meshtastic.core.resources.ai_model_license_line
import org.meshtastic.core.resources.ai_model_page
import org.meshtastic.core.resources.ai_model_recommended
import org.meshtastic.core.resources.ai_model_soon
import org.meshtastic.core.resources.ai_model_specs
import org.meshtastic.core.resources.ai_model_web_limit
import org.meshtastic.core.resources.ai_models_advice_assistant
import org.meshtastic.core.resources.ai_models_advice_assistant_warning
import org.meshtastic.core.resources.ai_models_advice_dictation
import org.meshtastic.core.resources.ai_models_empty
import org.meshtastic.core.resources.ai_models_hint
import org.meshtastic.core.resources.ai_models_other_note
import org.meshtastic.core.resources.ai_models_tab_assistant
import org.meshtastic.core.resources.ai_models_tab_dictation
import org.meshtastic.core.resources.ai_models_tab_translator
import org.meshtastic.core.resources.ai_models_title
import org.meshtastic.core.resources.ai_privacy
import org.meshtastic.core.resources.ai_skip_npu_summary
import org.meshtastic.core.resources.ai_skip_npu_title
import org.meshtastic.core.resources.ai_unload_loaded
import org.meshtastic.core.resources.ai_unload_none
import org.meshtastic.core.resources.ai_unload_title
import org.meshtastic.core.resources.dictation_enabled_summary
import org.meshtastic.core.resources.dictation_enabled_title
import org.meshtastic.core.resources.dictation_external_mic_summary
import org.meshtastic.core.resources.dictation_external_mic_title
import org.meshtastic.core.resources.info
import org.meshtastic.core.resources.mtsw_shared_delete_title
import org.meshtastic.core.resources.mtsw_shared_model_in_use
import org.meshtastic.core.resources.translator_cancel
import org.meshtastic.core.resources.translator_downloading
import org.meshtastic.core.resources.translator_ready
import org.meshtastic.core.resources.translator_summary
import org.meshtastic.core.resources.translator_title
import org.meshtastic.core.ui.component.AlertDialog
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.ButtonRow
import org.meshtastic.core.ui.component.DropDownPreference
import org.meshtastic.core.ui.component.ExpandMotion
import org.meshtastic.core.ui.component.InfoWindow
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.ProgressLine
import org.meshtastic.core.ui.component.RadioButton
import org.meshtastic.core.ui.component.ReportIssuesDialog
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.component.SwitchPreference
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.component.sharedDataDelete
import org.meshtastic.feature.settings.di.FeatureSettingsCommonMainMtswAccessors

/**
 * The offline translator and assistant: two independent switches, and below them the models, one tab per function
 * (assistant, translator, dictation). Nothing is downloaded by itself: after a function is switched on, a small red
 * text asks for a model until one is installed.
 */
@Composable
internal fun AiSettings() {
    val uiPrefs = remember { graphAccessor<FeatureSettingsCommonMainMtswAccessors>().uiPrefs }
    val store = remember { graphAccessor<FeatureSettingsCommonMainMtswAccessors>().aiModelStore }
    val appScope = remember { graphAccessor<FeatureSettingsCommonMainMtswAccessors>().applicationCoroutineScope }
    val hiddenUnlock = remember { graphAccessor<FeatureSettingsCommonMainMtswAccessors>().hiddenFeaturesUnlock }
    val hiddenOn by hiddenUnlock.unlocked.collectAsStateWithLifecycle()
    val dictationOn by uiPrefs.dictationEnabled.collectAsStateWithLifecycle()
    val skipNpu by uiPrefs.aiSkipNpu.collectAsStateWithLifecycle()
    var clearedNotice by remember { mutableStateOf(false) }
    val translatorOn by uiPrefs.translatorEnabled.collectAsStateWithLifecycle()
    val assistantOn by uiPrefs.assistantEnabled.collectAsStateWithLifecycle()
    val translatorModelId by uiPrefs.translatorModelId.collectAsStateWithLifecycle()
    val assistantModelId by uiPrefs.assistantModelId.collectAsStateWithLifecycle()
    val dictationModelId by uiPrefs.dictationModelId.collectAsStateWithLifecycle()
    val states by store.states.collectAsStateWithLifecycle()
    val freedMb by store.legacyFreedMb.collectAsStateWithLifecycle()
    val internetOn by uiPrefs.assistantInternetEnabled.collectAsStateWithLifecycle()
    var askInternet by remember { mutableStateOf(false) }
    var modelBusy by remember { mutableStateOf(false) }
    if (modelBusy) {
        MeshtasticDialog(
            titleRes = Res.string.mtsw_shared_delete_title,
            messageRes = Res.string.mtsw_shared_model_in_use,
            onDismiss = { modelBusy = false },
        )
    }
    var tab by rememberSaveable { mutableIntStateOf(0) }
    var freedNoticeShown by remember { mutableStateOf(true) }

    fun isReady(id: String) = states[id] == TranslatorModelState.Ready

    fun readyFor(role: AiRole) = AiModels.forRole(role).filter { it.offeredFor(role) && isReady(it.id) }

    fun downloadingFor(role: AiRole) = AiModels.forRole(role).any { states[it.id] is TranslatorModelState.Downloading }

    val assistantPossible = AiModels.ASSISTANT_SCREEN_READY && AiModels.forRole(AiRole.ASSISTANT).isNotEmpty()

    // False where no model that can hear may be taken (the browser version).
    val dictationPossible = AiModels.forRole(AiRole.DICTATION).any { it.offeredFor(AiRole.DICTATION) }

    // The model in use for a function: the stored choice when it is installed, otherwise the first installed one.
    fun effectiveFor(role: AiRole, stored: String): AiModelInfo? {
        val ready = readyFor(role)
        return ready.firstOrNull { it.id == stored } ?: ready.firstOrNull()
    }

    val effAssistant = effectiveFor(AiRole.ASSISTANT, assistantModelId)
    val effTranslator = effectiveFor(AiRole.TRANSLATOR, translatorModelId)
    val effDictation = effectiveFor(AiRole.DICTATION, dictationModelId)
    // A download on a computer asks first when the disk would be left almost full (and waits while a move is pending).
    val startDownload = rememberDownloadGuard { id -> appScope.launch { store.download(id) } }
    if (freedMb > 0 && freedNoticeShown) {
        InfoWindow(title = stringResource(Res.string.info), onDismiss = { freedNoticeShown = false }) {
            Text(stringResource(Res.string.ai_legacy_freed, freedMb))
        }
    }

    // Everything here is still being developed: people are asked to try the models and tell us how each one works.
    var reportOpen by remember { mutableStateOf(false) }
    if (reportOpen) ReportIssuesDialog(onDismiss = { reportOpen = false })
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
        Text(
            text = stringResource(Res.string.ai_experimental_title),
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
            text = stringResource(Res.string.ai_experimental_body),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        ButtonRow {
            TextButton(onClick = { reportOpen = true }) { Text(stringResource(Res.string.ai_experimental_report)) }
        }
    }

    SwitchPreference(
        title = stringResource(Res.string.translator_title),
        summary = stringResource(Res.string.translator_summary),
        checked = translatorOn,
        enabled = true,
        onCheckedChange = { uiPrefs.setTranslatorEnabled(it) },
    )
    ExpandMotion(visible = translatorOn && effTranslator == null) {
        ChooseModelHint(downloading = downloadingFor(AiRole.TRANSLATOR)) { tab = 1 }
    }

    SwitchPreference(
        title = stringResource(Res.string.ai_assistant_title),
        summary =
        if (assistantPossible) {
            stringResource(Res.string.ai_assistant_summary)
        } else {
            stringResource(Res.string.ai_assistant_unavailable)
        },
        checked = assistantOn && assistantPossible,
        enabled = assistantPossible,
        onCheckedChange = { uiPrefs.setAssistantEnabled(it) },
    )
    ExpandMotion(visible = assistantOn && assistantPossible && effAssistant == null) {
        ChooseModelHint(downloading = downloadingFor(AiRole.ASSISTANT)) { tab = 0 }
    }

    ExpandMotion(visible = assistantOn && assistantPossible) {
        SwitchPreference(
            title = stringResource(Res.string.ai_internet_title),
            summary = stringResource(Res.string.ai_internet_summary),
            checked = internetOn,
            enabled = true,
            onCheckedChange = { on -> if (on) askInternet = true else uiPrefs.setAssistantInternetEnabled(false) },
        )
        ExpandMotion(visible = internetOn) {
            Text(
                text = stringResource(Res.string.ai_internet_on_indicator),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
            )
        }
        AssistantMemorySettings()
    }

    // The model leaves the memory after a time without use (any function): the choice is here, 2 minutes by default.
    val idleMinutes by uiPrefs.aiIdleUnloadMinutes.collectAsStateWithLifecycle()
    ExpandMotion(visible = assistantOn || translatorOn || dictationOn) {
        val minuteChoices =
            listOf(1, 2, 5, 10, 30, 60).map { it to stringResource(Res.string.ai_idle_unload_minutes, it) }
        DropDownPreference(
            title = stringResource(Res.string.ai_idle_unload_title),
            enabled = true,
            items = listOf(0 to stringResource(Res.string.ai_idle_unload_never)) + minuteChoices,
            selectedItem = idleMinutes,
            onItemSelected = { uiPrefs.setAiIdleUnloadMinutes(it) },
            summary = stringResource(Res.string.ai_idle_unload_summary),
        )
    }

    if (askInternet) {
        AlertDialog(
            onDismissRequest = { askInternet = false },
            title = { Text(stringResource(Res.string.ai_internet_warning_title)) },
            text = { Text(stringResource(Res.string.ai_internet_warning_body)) },
            confirmButton = {
                Button(
                    onClick = {
                        askInternet = false
                        uiPrefs.setAssistantInternetEnabled(true)
                    },
                ) {
                    Text(stringResource(Res.string.ai_internet_enable))
                }
            },
            dismissButton = {
                TextButton(onClick = { askInternet = false }) { Text(stringResource(Res.string.translator_cancel)) }
            },
        )
    }

    // The model that is running right now and a way to switch it off at once (otherwise it stays while it is used and
    // is swapped as soon as another model is chosen, or freed when its function is switched off).
    val loaded by store.loadedModels.collectAsStateWithLifecycle()
    val loadedNames = loaded.map { id -> AiModels.byId(id)?.name ?: id }.sorted().joinToString(", ")
    // Title on top, grey description below (the shared row component puts them side by side, which squeezed the title).
    Column(
        modifier =
        Modifier.fillMaxWidth()
            .clickable(enabled = loaded.isNotEmpty()) { appScope.launch { store.unloadModels() } }
            .padding(horizontal = 16.dp, vertical = 12.dp),
    ) {
        Text(text = stringResource(Res.string.ai_unload_title), style = MaterialTheme.typography.bodyLarge)
        Text(
            text =
            if (loaded.isEmpty()) {
                stringResource(Res.string.ai_unload_none)
            } else {
                stringResource(Res.string.ai_unload_loaded, loadedNames)
            },
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }

    // Shown by default only on a computer with an NPU that our engine can use (and when the hidden settings are
    // unlocked); hidden on phones.
    if (store.npuAvailable || hiddenOn) {
        SwitchPreference(
            title = stringResource(Res.string.ai_skip_npu_title),
            summary = stringResource(Res.string.ai_skip_npu_summary),
            checked = skipNpu,
            enabled = true,
            onCheckedChange = { uiPrefs.setAiSkipNpu(it) },
        )
        Column(
            modifier =
            Modifier.fillMaxWidth()
                .clickable {
                    appScope.launch { store.clearFailedAttempts() }
                    clearedNotice = true
                }
                .padding(horizontal = 16.dp, vertical = 12.dp),
        ) {
            Text(text = stringResource(Res.string.ai_clear_attempts_title), style = MaterialTheme.typography.bodyLarge)
            Text(
                text =
                stringResource(
                    if (clearedNotice) Res.string.ai_clear_attempts_done else Res.string.ai_clear_attempts_summary,
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }

    SectionLabel(stringResource(Res.string.ai_models_title))
    val tabs =
        listOf(
            AiRole.ASSISTANT to stringResource(Res.string.ai_models_tab_assistant),
            AiRole.TRANSLATOR to stringResource(Res.string.ai_models_tab_translator),
            AiRole.DICTATION to stringResource(Res.string.ai_models_tab_dictation),
        )
    // Tab 0 = assistant, 1 = translator, 2 = dictation.
    PrimaryTabRow(selectedTabIndex = tab) {
        tabs.forEachIndexed { index, (_, title) ->
            Tab(selected = tab == index, onClick = { tab = index }, text = { Text(title) })
        }
    }
    val role = tabs[tab].first
    val (current, onChoose) =
        when (role) {
            AiRole.ASSISTANT -> effAssistant to { id: String -> uiPrefs.setAssistantModelId(id) }
            AiRole.TRANSLATOR -> effTranslator to { id: String -> uiPrefs.setTranslatorModelId(id) }
            AiRole.DICTATION -> effDictation to { id: String -> uiPrefs.setDictationModelId(id) }
        }
    if (role == AiRole.DICTATION) {
        Text(
            text = stringResource(Res.string.ai_dictation_note),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
        )
        SwitchPreference(
            title = stringResource(Res.string.dictation_enabled_title),
            summary =
            stringResource(
                if (dictationPossible) Res.string.dictation_enabled_summary else Res.string.ai_model_web_limit,
            ),
            checked = dictationOn && dictationPossible,
            enabled = dictationPossible,
            onCheckedChange = { uiPrefs.setDictationEnabled(it) },
        )
        val externalMic by uiPrefs.dictationExternalMic.collectAsStateWithLifecycle()
        SwitchPreference(
            title = stringResource(Res.string.dictation_external_mic_title),
            summary = stringResource(Res.string.dictation_external_mic_summary),
            checked = externalMic,
            enabled = dictationPossible,
            onCheckedChange = { uiPrefs.setDictationExternalMic(it) },
        )
    }
    val advice =
        when (role) {
            AiRole.ASSISTANT -> Res.string.ai_models_advice_assistant
            AiRole.DICTATION -> Res.string.ai_models_advice_dictation
            AiRole.TRANSLATOR -> null
        }
    if (advice != null) {
        Text(
            text = stringResource(advice),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        )
    }
    val models = AiModels.forRole(role)
    if (models.isEmpty()) {
        Text(
            text = stringResource(Res.string.ai_models_empty),
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        )
    }
    // A second, smaller row of tabs: one per model family (Gemma, Qwen, Bielik, ...), so only one family is on screen.
    // The family of the recommended model first (Whisper for dictation), then Gemma (and TranslateGemma), the other
    // families in the order of the list, "Other" always last.
    val families =
        models
            .map { it.family }
            .distinct()
            .sortedBy { family ->
                when {
                    models.any { it.family == family && role in it.recommendedFor } -> 0
                    family.contains("Gemma") -> 1
                    family == AiModels.OTHER_FAMILY -> 3
                    else -> 2
                }
            }
    var familyIndex by rememberSaveable(role) { mutableIntStateOf(0) }
    val shownIndex = familyIndex.coerceIn(0, (families.size - 1).coerceAtLeast(0))
    if (families.size > 1) {
        SecondaryScrollableTabRow(selectedTabIndex = shownIndex, edgePadding = 0.dp) {
            families.forEachIndexed { index, family ->
                // A dot marks the family of the model that is in use.
                val name = if (family == AiModels.OTHER_FAMILY) stringResource(Res.string.ai_family_other) else family
                val label = if (current?.family == family) "$name •" else name
                Tab(selected = shownIndex == index, onClick = { familyIndex = index }, text = { Text(label) })
            }
        }
    }
    if (role == AiRole.ASSISTANT && families.getOrNull(shownIndex)?.startsWith("Gemma") == false) {
        Text(
            text = stringResource(Res.string.ai_models_advice_assistant_warning),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.error,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
        )
    }
    if (families.getOrNull(shownIndex) == AiModels.OTHER_FAMILY) {
        Text(
            text = stringResource(Res.string.ai_models_other_note),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
        )
    }
    families.getOrNull(shownIndex)?.let { family ->
        // Within a family: from the smallest to the biggest.
        models
            .filter { it.family == family }
            .sortedBy { it.sizeMb }
            .forEach { model ->
                ModelRow(
                    model = model,
                    role = role,
                    state = states[model.id] ?: TranslatorModelState.NotDownloaded,
                    inUse = current?.id == model.id,
                    onUse = { onChoose(model.id) },
                    onDownload = {
                        // The model a person chooses to download becomes the one in use when none is installed yet.
                        if (current == null) onChoose(model.id)
                        startDownload(model.id)
                    },
                    onCancel = { store.cancelDownload(model.id) },
                    onDelete =
                    sharedDataDelete {
                        appScope.launch {
                            if (store.usedElsewhere(model.id)) modelBusy = true else store.delete(model.id)
                        }
                    },
                )
            }
    }
    Text(
        text = stringResource(Res.string.ai_models_hint),
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
    )

    Text(
        text = stringResource(Res.string.ai_privacy),
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
    )
}

/** The small red text under a switch: a function is on, but no model for it is installed yet. */
@Composable
private fun ChooseModelHint(downloading: Boolean, onClick: () -> Unit) {
    Text(
        text =
        stringResource(if (downloading) Res.string.ai_model_choose_downloading else Res.string.ai_model_choose_red),
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.error,
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick).padding(horizontal = 16.dp, vertical = 2.dp),
    )
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 4.dp),
    )
}

/** Descriptions of the models in every language of the app, found by the Polish text of the model. */
@Suppress("MaxLineLength", "ktlint:standard:max-line-length")
private val aiDescriptions: Map<String, StringResource> =
    mapOf(
        "Mały model Google (wersja QAT od Google): tłumaczy, odpowiada i rozumie mowę. Szybki, nawet na samym procesorze." to
            Res.string.ai_desc_01,
        "Dobry początek: lepsze odpowiedzi niż E2B, rozumie mowę. Na komputery od 8 GB RAM." to Res.string.ai_desc_02,
        "Mocniejszy model Google. Zmieści się częściowo na karcie graficznej, resztę weźmie procesor." to
            Res.string.ai_desc_03,
        "Bardzo duży model, ale w trakcie pracy używa tylko części (4 mld parametrów), więc jest szybszy niż wielkość sugeruje. Wymaga dużo RAM." to
            Res.string.ai_desc_04,
        "Najmniejszy i najszybszy model: do bardzo prostych pytań i najsłabszych telefonów. Odpowiada krótko, polski prosty." to
            Res.string.ai_desc_05,
        "Bardzo mały model do prostych zadań i do słabszych komputerów." to Res.string.ai_desc_06,
        "Mały model dobrze radzący sobie z narzędziami i rozumowaniem; polski słabszy niż w modelach Google i Bielik." to
            Res.string.ai_desc_07,
        "Średni model z dobrym korzystaniem z narzędzi aplikacji." to Res.string.ai_desc_08,
        "Bardzo duży model, który w trakcie pracy używa tylko części (3 mld parametrów). Tylko dla komputerów z dużą ilością RAM." to
            Res.string.ai_desc_09,
        "Duży model Qwen. Wymaga dużo pamięci (około 20 GB)." to Res.string.ai_desc_10,
        "Najmniejszy polski model od SpeakLeash: lekki, dobrze radzi sobie z polskim w prostych rozmowach." to
            Res.string.ai_desc_11,
        "Polski model od SpeakLeash, mały; bardzo dobra polszczyzna." to Res.string.ai_desc_12,
        "Polski model od SpeakLeash, odchudzona wersja 11B: dobra polszczyzna, mniejsze wymagania." to
            Res.string.ai_desc_13,
        "Polski model od SpeakLeash, najlepsza polszczyzna w tej liście." to Res.string.ai_desc_14,
        "Polski model (polskie ministerstwo cyfryzacji i uczelnie): dobry język urzędowy i ogólny. Plik pochodzi od osoby trzeciej (mradermacher)." to
            Res.string.ai_desc_15,
        "Otwarty model od OpenAI. Ciekawostka do własnych testów: zajmuje dużo pamięci i długo myśli przed odpowiedzią." to
            Res.string.ai_desc_16,
        "Model od IBM. Ciekawostka do własnych testów: słabszy po polsku niż Gemma." to Res.string.ai_desc_17,
        "Mały model od Microsoftu. Ciekawostka do własnych testów: szybki, ale słaby po polsku." to
            Res.string.ai_desc_18,
        "Duży model od Mistral AI. Ciekawostka do własnych testów: wymaga dużo pamięci." to Res.string.ai_desc_19,
        "Model od Allen AI, który w trakcie pracy używa tylko części siebie (1 mld z 7 mld parametrów). Ciekawostka do własnych testów: sprawdzony na NPU Snapdragona, słaby po polsku." to
            Res.string.ai_desc_20,
    )

private const val NOT_OFFERED_ALPHA = 0.5f

@Composable
private fun ModelRow(
    model: AiModelInfo,
    role: AiRole,
    state: TranslatorModelState,
    inUse: Boolean,
    onUse: () -> Unit,
    onDownload: () -> Unit,
    onCancel: () -> Unit,
    onDelete: () -> Unit,
) {
    val uriHandler = LocalUriHandler.current
    val polish = LocalLocale.current.language == "pl"
    val translated = aiDescriptions[model.descriptionPl]
    val description =
        if (translated != null) {
            stringResource(translated)
        } else if (polish) {
            model.descriptionPl.ifBlank { model.descriptionEn }
        } else {
            model.descriptionEn.ifBlank { model.descriptionPl }
        }
    Column(
        modifier =
        Modifier.fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .alpha(if (model.offeredFor(role)) 1f else NOT_OFFERED_ALPHA),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (state == TranslatorModelState.Ready && model.offeredFor(role)) {
                RadioButton(selected = inUse, onClick = onUse)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(text = model.name, style = MaterialTheme.typography.bodyLarge)
                Text(
                    text =
                    stringResource(
                        if (role in model.recommendedFor) {
                            Res.string.ai_model_recommended
                        } else {
                            Res.string.ai_model_alternative
                        },
                    ) +
                        if (model.hearing && role == AiRole.DICTATION) {
                            " · " + stringResource(Res.string.ai_model_hearing)
                        } else {
                            ""
                        },
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
            if (inUse && state == TranslatorModelState.Ready) {
                Text(stringResource(Res.string.ai_model_in_use), style = MaterialTheme.typography.labelMedium)
            }
        }
        if (description.isNotBlank()) Text(text = description, style = MaterialTheme.typography.bodySmall)
        Text(
            text = stringResource(Res.string.ai_model_specs, model.sizeMb, model.ramMb, model.minDeviceRamGb),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = stringResource(Res.string.ai_model_license_line, model.license.label),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        if (model.pageUrl.isNotBlank()) {
            ButtonRow {
                TextButton(onClick = { uriHandler.openUri(model.pageUrl) }) {
                    Text(stringResource(Res.string.ai_model_page))
                }
            }
        }
        when {
            !model.offeredFor(role) ->
                Text(stringResource(Res.string.ai_model_web_limit), style = MaterialTheme.typography.bodySmall)

            !model.engineReady ->
                Text(stringResource(Res.string.ai_model_soon), style = MaterialTheme.typography.bodySmall)

            else ->
                SwapMotion(state, modifier = Modifier.fillMaxWidth(), contentKey = { it::class }) { shownState ->
                    Column {
                        when (shownState) {
                            TranslatorModelState.NotDownloaded ->
                                ButtonRow {
                                    TextButton(onClick = onDownload) {
                                        Text(stringResource(Res.string.ai_model_download))
                                    }
                                }

                            is TranslatorModelState.Downloading -> {
                                Text(
                                    text =
                                    stringResource(
                                        Res.string.translator_downloading,
                                        (shownState.progress * 100).toInt(),
                                    ),
                                    style = MaterialTheme.typography.bodySmall,
                                )
                                ProgressLine(progress = shownState.progress, modifier = Modifier.fillMaxWidth())
                                ButtonRow {
                                    TextButton(onClick = onCancel) { Text(stringResource(Res.string.ai_model_cancel)) }
                                }
                            }

                            TranslatorModelState.Ready -> {
                                Text(
                                    stringResource(Res.string.translator_ready),
                                    style = MaterialTheme.typography.bodySmall,
                                )
                                ButtonRow {
                                    TextButton(onClick = onDelete) { Text(stringResource(Res.string.ai_model_delete)) }
                                }
                            }

                            is TranslatorModelState.Failed -> {
                                Text(
                                    stringResource(Res.string.ai_model_failed),
                                    style = MaterialTheme.typography.bodySmall,
                                )
                                ButtonRow {
                                    TextButton(onClick = onDownload) {
                                        Text(stringResource(Res.string.ai_model_download))
                                    }
                                }
                            }
                        }
                    }
                }
        }
    }
}
