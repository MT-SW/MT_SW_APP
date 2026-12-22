/*
 * Copyright (c) 2025-2026 Meshtastic LLC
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
package org.meshtastic.feature.map.planner.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.planner_compare_empty
import org.meshtastic.core.resources.planner_compare_heard
import org.meshtastic.core.resources.planner_compare_hint
import org.meshtastic.core.resources.planner_compare_hops
import org.meshtastic.core.resources.planner_compare_predicted
import org.meshtastic.core.resources.planner_compare_summary
import org.meshtastic.core.resources.planner_compare_title
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.feature.map.planner.SiteComparison
import kotlin.math.roundToInt

private const val UNKNOWN = "—"

private fun decibels(value: Float?): String =
    value?.roundToInt()?.let { if (it > 0) "+$it dB" else "$it dB" } ?: UNKNOWN

/** The links to the nodes around: from the suggested place, from the starting point, and what was really received. */
@Composable
internal fun SiteComparisonDialog(comparison: SiteComparison, onDismiss: () -> Unit) {
    val links = comparison.links
    MeshtasticDialog(
        title = stringResource(Res.string.planner_compare_title, comparison.number),
        text = {
            Column(
                modifier = Modifier.fillMaxWidth().verticalScrollWithBar(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.Start,
            ) {
                if (links.isEmpty()) {
                    Text(stringResource(Res.string.planner_compare_empty))
                } else {
                    Text(
                        stringResource(
                            Res.string.planner_compare_summary,
                            links.count { (it.atSiteDb ?: -1f) >= 0f },
                            links.count { (it.atStartDb ?: -1f) >= 0f },
                            links.count { it.hopsAway == 0 },
                            links.size,
                        ),
                        style = MaterialTheme.typography.titleSmall,
                    )
                    Text(stringResource(Res.string.planner_compare_hint), style = MaterialTheme.typography.bodySmall)
                    links.forEach { link ->
                        val heard =
                            when {
                                link.hopsAway == 0 ->
                                    stringResource(Res.string.planner_compare_heard, decibels(link.heardSnrDb))

                                link.hopsAway > 0 -> stringResource(Res.string.planner_compare_hops, link.hopsAway)

                                else -> UNKNOWN
                            }
                        val predicted =
                            stringResource(
                                Res.string.planner_compare_predicted,
                                decibels(link.atSiteDb),
                                decibels(link.atStartDb),
                            )
                        Text("${link.name} · ${link.distanceM.roundToInt()} m\n$predicted\n$heard")
                    }
                }
            }
        },
        onDismiss = onDismiss,
    )
}
