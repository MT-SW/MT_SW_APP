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
@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)

package org.meshtastic.feature.map.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.MAP_FILTER_NO_HOP_LIMIT
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.map_filter_all_roles
import org.meshtastic.core.resources.map_filter_display_title
import org.meshtastic.core.resources.map_filter_distance_km
import org.meshtastic.core.resources.map_filter_max_distance_summary
import org.meshtastic.core.resources.map_filter_max_distance_title
import org.meshtastic.core.resources.map_filter_max_hops_summary
import org.meshtastic.core.resources.map_filter_max_hops_title
import org.meshtastic.core.resources.map_filter_no_limit
import org.meshtastic.core.resources.map_filter_nodes_title
import org.meshtastic.core.resources.map_filter_roles_title
import org.meshtastic.core.resources.map_filter_show_ignored
import org.meshtastic.core.resources.map_filter_title
import org.meshtastic.core.resources.node_filter_exclude_mqtt
import org.meshtastic.core.resources.node_filter_include_unknown
import org.meshtastic.core.resources.node_filter_only_active
import org.meshtastic.core.resources.node_filter_only_direct
import org.meshtastic.core.resources.node_filter_only_encrypted
import org.meshtastic.core.resources.node_filter_only_online
import org.meshtastic.core.resources.node_filter_only_signed
import org.meshtastic.core.resources.only_favorites
import org.meshtastic.core.resources.show_node_links
import org.meshtastic.core.resources.show_node_links_summary
import org.meshtastic.core.resources.show_precision_circle
import org.meshtastic.core.resources.show_waypoints
import org.meshtastic.core.ui.component.Checkbox
import org.meshtastic.core.ui.component.FilterChip
import org.meshtastic.core.ui.component.ModalBottomSheet
import org.meshtastic.core.ui.component.crossRoom
import org.meshtastic.core.ui.component.label
import org.meshtastic.core.ui.component.rowSlots
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.icon.Distance
import org.meshtastic.core.ui.icon.Favorite
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.Lens
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.PinDrop
import org.meshtastic.core.ui.icon.role
import org.meshtastic.core.ui.theme.primaryText
import org.meshtastic.feature.map.BaseMapViewModel
import org.meshtastic.proto.Config

/** The tag the chip for one role carries, so a test can pick out a single role. */
fun roleFilterChipTestTag(role: Config.DeviceConfig.Role): String = "role-filter-${role.name}"

/**
 * The main map's filters.
 *
 * A sheet rather than the dropdown this replaces: eleven controls and a role chip for every device role is more than a
 * menu should hold, and the layers button on the same screen already opens a sheet.
 *
 * State in, actions out, exactly as the dropdown was — neither engine keeps its own copy, and the Google flavour mounts
 * this same composable.
 */
@Composable
fun MapFilterSheet(
    onDismissRequest: () -> Unit,
    filterState: BaseMapViewModel.MapFilterState,
    actions: MapFilterActions,
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState =
        rememberBottomSheetState(
            initialValue = SheetValue.Hidden,
            enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
        ),
    ) {
        MapFilterSheetContent(filterState = filterState, actions = actions)
    }
}

/** The sheet's body, separate from the sheet itself so it can be tested without a window manager to host a modal. */
@Composable
internal fun MapFilterSheetContent(filterState: BaseMapViewModel.MapFilterState, actions: MapFilterActions) {
    val scroll = rememberScrollState()
    Box {
        Column(modifier = Modifier.fillMaxWidth().verticalScrollWithBar(scroll, sideMargin = 16.dp)) {
            Text(
                text = stringResource(Res.string.map_filter_title),
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.crossRoom(44.dp).padding(horizontal = 16.dp, vertical = 8.dp),
            )

            SectionTitle(stringResource(Res.string.map_filter_display_title))
            FilterToggle(
                label = stringResource(Res.string.only_favorites),
                icon = MeshtasticIcons.Favorite,
                checked = filterState.onlyFavorites,
                onToggle = actions.onToggleOnlyFavorites,
            )
            FilterToggle(
                label = stringResource(Res.string.show_waypoints),
                icon = MeshtasticIcons.PinDrop,
                checked = filterState.showWaypoints,
                onToggle = actions.onToggleShowWaypoints,
            )
            FilterToggle(
                label = stringResource(Res.string.show_precision_circle),
                icon = MeshtasticIcons.Lens,
                checked = filterState.showPrecisionCircle,
                onToggle = actions.onToggleShowPrecisionCircle,
            )
            FilterToggle(
                label = stringResource(Res.string.show_node_links),
                icon = MeshtasticIcons.Distance,
                checked = filterState.showLinks,
                onToggle = actions.onToggleShowLinks,
                supporting = stringResource(Res.string.show_node_links_summary),
            )
            LastHeardSlider(selected = filterState.lastHeardFilter, onSelect = actions.onSelectLastHeard)

            HorizontalDivider()

            SectionTitle(stringResource(Res.string.map_filter_roles_title))
            RoleFilterChips(
                excluded = filterState.excludedRoles,
                onToggle = actions.onToggleRoleExcluded,
                onClear = actions.onClearExcludedRoles,
            )

            HorizontalDivider()

            SectionTitle(stringResource(Res.string.map_filter_nodes_title))
            NodeFilterToggles(filterState = filterState, actions = actions)

            HorizontalDivider()

            SectionTitle(stringResource(Res.string.map_filter_max_hops_title))
            SectionSummary(stringResource(Res.string.map_filter_max_hops_summary))
            LimitChips(
                options = HOP_LIMITS,
                selected = filterState.maxHops,
                noLimitValue = MAP_FILTER_NO_HOP_LIMIT,
                label = { it.toString() },
                onSelect = actions.onSelectMaxHops,
            )

            SectionTitle(stringResource(Res.string.map_filter_max_distance_title))
            SectionSummary(stringResource(Res.string.map_filter_max_distance_summary))
            LimitChips(
                options = DISTANCE_LIMITS_KM.map { it * METERS_PER_KM },
                selected = filterState.maxDistanceMeters,
                noLimitValue = 0,
                label = { stringResource(Res.string.map_filter_distance_km, it / METERS_PER_KM) },
                onSelect = actions.onSelectMaxDistance,
            )
        }
    }
}

/**
 * The node-level filters, in the node list's own words — all but one of these labels are its string resources, so a
 * user who has met them there does not have to learn them twice.
 */
@Composable
private fun NodeFilterToggles(filterState: BaseMapViewModel.MapFilterState, actions: MapFilterActions) = Column {
    FilterToggle(
        label = stringResource(Res.string.node_filter_only_online),
        checked = filterState.onlyOnline,
        onToggle = actions.onToggleOnlyOnline,
    )
    FilterToggle(
        label = stringResource(Res.string.node_filter_only_direct),
        checked = filterState.onlyDirect,
        onToggle = actions.onToggleOnlyDirect,
    )
    FilterToggle(
        label = stringResource(Res.string.node_filter_only_active),
        checked = filterState.onlyActive,
        onToggle = actions.onToggleOnlyActive,
    )
    FilterToggle(
        label = stringResource(Res.string.node_filter_only_signed),
        checked = filterState.onlySigned,
        onToggle = actions.onToggleOnlySigned,
    )
    FilterToggle(
        label = stringResource(Res.string.node_filter_only_encrypted),
        checked = filterState.onlyEncrypted,
        onToggle = actions.onToggleOnlyEncrypted,
    )
    FilterToggle(
        label = stringResource(Res.string.node_filter_exclude_mqtt),
        checked = filterState.excludeMqtt,
        onToggle = actions.onToggleExcludeMqtt,
    )
    // The one exception is ours: the list's `node_filter_show_ignored` reads "Only show ignored Nodes", which is what
    // the list does and the opposite of what this does.
    FilterToggle(
        label = stringResource(Res.string.map_filter_show_ignored),
        checked = filterState.showIgnored,
        onToggle = actions.onToggleShowIgnored,
    )
    FilterToggle(
        label = stringResource(Res.string.node_filter_include_unknown),
        checked = filterState.includeUnknown,
        onToggle = actions.onToggleIncludeUnknown,
    )
}

/**
 * One chip per device role, plus an "All" chip that clears the lot.
 *
 * Selected means shown, which is the way round a user reads a chip row — the state behind it is the complement, a set
 * of *excluded* roles, so that a role introduced by later firmware appears instead of silently vanishing.
 */
@Composable
private fun RoleFilterChips(
    excluded: Set<Config.DeviceConfig.Role>,
    onToggle: (Config.DeviceConfig.Role) -> Unit,
    onClear: () -> Unit,
) {
    FlowRow(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        FilterChip(
            selected = excluded.isEmpty(),
            onClick = onClear,
            label = { Text(stringResource(Res.string.map_filter_all_roles)) },
        )
        // Deprecated slots are still values on the wire, so a node can report one and has to be filterable.
        @Suppress("DEPRECATION")
        Config.DeviceConfig.Role.entries.forEach { role ->
            FilterChip(
                selected = role !in excluded,
                onClick = { onToggle(role) },
                label = { Text(stringResource(role.label)) },
                leadingIcon = { Icon(imageVector = MeshtasticIcons.role(role), contentDescription = null) },
                modifier = Modifier.testTag(roleFilterChipTestTag(role)),
            )
        }
    }
}

private val HOP_LIMITS = (0..7).toList()
private val DISTANCE_LIMITS_KM = listOf(1, 2, 5, 10, 25, 50, 100, 250)
private const val METERS_PER_KM = 1000

/** A row of chips: "no limit" first, then one per value. Selected means that is the limit in force. */
@Composable
private fun LimitChips(
    options: List<Int>,
    selected: Int,
    noLimitValue: Int,
    label: @Composable (Int) -> String,
    onSelect: (Int) -> Unit,
) {
    FlowRow(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        FilterChip(
            selected = selected == noLimitValue,
            onClick = { onSelect(noLimitValue) },
            label = { Text(stringResource(Res.string.map_filter_no_limit)) },
        )
        options.forEach { value ->
            FilterChip(
                selected = selected == value,
                onClick = { onSelect(value) },
                label = { Text(label(value)) },
            )
        }
    }
}

@Composable
private fun SectionSummary(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 4.dp),
    )
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.primaryText,
        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 4.dp),
    )
}

@Composable
private fun FilterToggle(
    label: String,
    checked: Boolean,
    onToggle: () -> Unit,
    icon: ImageVector? = null,
    supporting: String? = null,
) {
    val slots =
        rowSlots(
            control = {
                Checkbox(
                    checked = checked,
                    onCheckedChange = null,
                    modifier = Modifier.minimumInteractiveComponentSize(),
                )
            },
            icon = icon?.let { { Icon(imageVector = it, contentDescription = null) } },
        )
    ListItem(
        content = { Text(label) },
        supportingContent = supporting?.let { { Text(it) } },
        modifier = Modifier.toggleable(value = checked, role = Role.Checkbox, onValueChange = { onToggle() }),
        leadingContent = slots.leading,
        trailingContent = slots.trailing,
    )
}
