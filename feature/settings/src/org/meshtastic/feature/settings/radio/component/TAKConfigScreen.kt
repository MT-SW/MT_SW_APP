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
@file:Suppress("LongMethod", "ModifierMissing", "ParameterNaming")

package org.meshtastic.feature.settings.radio.component

import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.getColorFrom
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.schema_tak_role
import org.meshtastic.core.resources.schema_tak_team
import org.meshtastic.core.resources.tak
import org.meshtastic.core.resources.tak_config
import org.meshtastic.core.ui.component.DropDownPreference
import org.meshtastic.core.ui.component.TitledCard
import org.meshtastic.feature.settings.navigation.ModuleRoute
import org.meshtastic.feature.settings.radio.RadioConfigViewModel
import org.meshtastic.feature.settings.radio.RebootBehavior
import org.meshtastic.feature.settings.radio.ResponseState
import org.meshtastic.feature.settings.search.SettingsSearchCatalog
import org.meshtastic.proto.MemberRole
import org.meshtastic.proto.ModuleConfig
import org.meshtastic.proto.Team

// ── TAK Config Screen (Module Settings) ─────────────────────────────────────
// Shows only the firmware module config: team and role dropdowns.

@Composable
fun TAKConfigScreen(viewModel: RadioConfigViewModel, onBack: () -> Unit) {
    val state by viewModel.radioConfigState.collectAsStateWithLifecycle()
    val takConfig = state.moduleConfig.tak ?: ModuleConfig.TAKConfig.Builder().build()
    val formState = rememberConfigState(initialValue = takConfig)

    val effectiveResponseState =
        when (state.responseState) {
            is ResponseState.Loading -> ResponseState.Empty
            else -> state.responseState
        }

    RadioConfigScreenList(
        rebootBehavior = RebootBehavior.ALWAYS,
        title = stringResource(Res.string.tak),
        onBack = onBack,
        configState = formState,
        enabled = state.connected,
        responseState = effectiveResponseState,
        showConnectPrompt = state.connectPromptVisible,
        onDismissPacketResponse = viewModel::clearPacketResponse,
        onSave = {
            val config = ModuleConfig.Builder().also { wb -> wb.tak = it }.build()
            viewModel.setModuleConfig(config)
        },
    ) {
        fieldItem(SettingsSearchCatalog.fieldKeys(ModuleRoute.TAK.route)) {
            TakConfigCard(
                team = formState.value.team,
                role = formState.value.role,
                enabled = state.connected,
                onTeamSelected = { formState.value = formState.value.newBuilder().also { wb -> wb.team = it }.build() },
                onRoleSelected = { formState.value = formState.value.newBuilder().also { wb -> wb.role = it }.build() },
            )
        }
    }
}

/** Stateless TAK team/role config card — previewable without DI. */
@Composable
internal fun TakConfigCard(
    team: Team,
    role: MemberRole,
    enabled: Boolean,
    onTeamSelected: (Team) -> Unit,
    onRoleSelected: (MemberRole) -> Unit,
) {
    TitledCard(title = stringResource(Res.string.tak_config)) {
        DropDownPreference(
            title = stringResource(Res.string.schema_tak_team),
            modifier = Modifier.settingsField(Res.string.schema_tak_team),
            enabled = enabled,
            selectedItem = team,
            itemColor = { Color(getColorFrom(it)) },
            onItemSelected = onTeamSelected,
        )
        HorizontalDivider()
        DropDownPreference(
            title = stringResource(Res.string.schema_tak_role),
            modifier = Modifier.settingsField(Res.string.schema_tak_role),
            enabled = enabled,
            selectedItem = role,
            onItemSelected = onRoleSelected,
        )
    }
}
