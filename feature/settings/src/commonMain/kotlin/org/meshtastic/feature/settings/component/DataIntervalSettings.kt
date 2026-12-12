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
package org.meshtastic.feature.settings.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import co.touchlab.kermit.Logger
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.own_interval_chart
import org.meshtastic.core.resources.own_interval_every
import org.meshtastic.core.resources.own_interval_info_1
import org.meshtastic.core.resources.own_interval_info_2
import org.meshtastic.core.resources.own_interval_info_title
import org.meshtastic.core.resources.own_interval_one
import org.meshtastic.core.resources.own_interval_save
import org.meshtastic.core.resources.own_interval_summary
import org.meshtastic.core.ui.component.DropDownPreference
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.icon.LineAxis
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Save
import org.meshtastic.core.ui.theme.StatusColors.StatusYellow

/** MT_SW: how often readings are shown on charts and how often those of our own device are written down. */
@Composable
fun DataIntervalSettings(options: UiOptions, onChange: (String, Int) -> Unit, modifier: Modifier = Modifier) {
    val items =
        UiOptions.INTERVAL_MINUTES.map { minutes ->
            minutes to
                if (minutes == 1) {
                    stringResource(Res.string.own_interval_one)
                } else {
                    stringResource(Res.string.own_interval_every, minutes)
                }
        }
    Column(modifier = modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(start = 16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = stringResource(Res.string.own_interval_summary),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f),
            )
            InfoButton(
                Res.string.own_interval_info_title,
                Res.string.own_interval_info_1,
                Res.string.own_interval_info_2,
                tint = MaterialTheme.colorScheme.StatusYellow,
            )
        }
        IntervalRow(
            icon = MeshtasticIcons.LineAxis,
            title = stringResource(Res.string.own_interval_chart),
            items = items,
            selected = options[UiOptions.CHART_INTERVAL],
        ) {
            Logger.i { "Setting: chart readings every $it min" }
            onChange(UiOptions.CHART_INTERVAL, it)
        }
        IntervalRow(
            icon = MeshtasticIcons.Save,
            title = stringResource(Res.string.own_interval_save),
            items = items,
            selected = options[UiOptions.OWN_SAVE_INTERVAL],
        ) {
            Logger.i { "Setting: own telemetry written every $it min" }
            onChange(UiOptions.OWN_SAVE_INTERVAL, it)
        }
    }
}

@Composable
private fun IntervalRow(
    icon: ImageVector,
    title: String,
    items: List<Pair<Int, String>>,
    selected: Int,
    onSelect: (Int) -> Unit,
) {
    Row(modifier = Modifier.padding(start = 16.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(imageVector = icon, contentDescription = null)
        DropDownPreference(
            title = title,
            enabled = true,
            items = items,
            selectedItem = selected,
            onItemSelected = onSelect,
            modifier = Modifier.weight(1f),
        )
    }
}
