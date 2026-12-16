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

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.font_default
import org.meshtastic.core.resources.font_emphasized_info
import org.meshtastic.core.resources.font_family
import org.meshtastic.core.resources.font_part_emphasized
import org.meshtastic.core.resources.font_part_text
import org.meshtastic.core.resources.font_preview
import org.meshtastic.core.resources.font_same_as_text
import org.meshtastic.core.resources.font_search
import org.meshtastic.core.resources.font_size
import org.meshtastic.core.resources.font_weight
import org.meshtastic.core.resources.font_weight_designed
import org.meshtastic.core.resources.ui_scale_follow_system
import org.meshtastic.core.ui.component.GlassChoiceChip
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.InfoWindow
import org.meshtastic.core.ui.component.ListItem
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.MeshtasticSearchBar
import org.meshtastic.core.ui.component.ScrollbarLazyColumn
import org.meshtastic.core.ui.component.Slider
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.icon.Abc
import org.meshtastic.core.ui.icon.Bold
import org.meshtastic.core.ui.icon.FormatPaint
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.theme.FONT_SIZE_OPTIONS
import org.meshtastic.core.ui.theme.FONT_WEIGHT_MAX
import org.meshtastic.core.ui.theme.FONT_WEIGHT_MIN
import org.meshtastic.core.ui.theme.FONT_WEIGHT_STEP
import org.meshtastic.core.ui.theme.systemFontFamily
import org.meshtastic.core.ui.theme.systemFontNames

private const val LIST_HEIGHT_DP = 360
private const val BASE_WEIGHT = 400
private const val INFO_YELLOW = 0xFFF5C839

@Composable
private fun fontSizeLabel(percent: Int): String =
    if (percent <= 0) stringResource(Res.string.ui_scale_follow_system) else "$percent%"

@Composable
private fun fontWeightLabel(shift: Int): String =
    if (shift == 0) stringResource(Res.string.font_weight_designed) else (if (shift > 0) "+$shift" else "$shift")

/** Searchable list of every font installed on this device; each name is shown in its own font. */
@Composable
private fun FontFamilyDialog(
    family: String,
    emphasizedFamily: String,
    onFamily: (String) -> Unit,
    onEmphasizedFamily: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    var emphasized by remember { mutableStateOf(false) }
    val current = if (emphasized) emphasizedFamily else family
    val onPick = if (emphasized) onEmphasizedFamily else onFamily
    val all = remember { systemFontNames() }
    var query by remember { mutableStateOf("") }
    val shown = remember(query, all) { all.filter { it.contains(query.trim(), ignoreCase = true) } }
    val defaultName = stringResource(if (emphasized) Res.string.font_same_as_text else Res.string.font_default)
    InfoWindow(
        title = stringResource(Res.string.font_family),
        onDismiss = onDismiss,
        scrolls = false,
        info = { FontInfo(Res.string.font_family) },
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                val half = Modifier.weight(1f)
                PartChoice(
                    MeshtasticIcons.Abc,
                    Res.string.font_part_text,
                    !emphasized,
                    { emphasized = false },
                    half,
                )
                PartChoice(
                    MeshtasticIcons.Bold,
                    Res.string.font_part_emphasized,
                    emphasized,
                    { emphasized = true },
                    half,
                )
            }
            MeshtasticSearchBar(
                query = query,
                onQueryChange = { query = it },
                placeholder = stringResource(Res.string.font_search),
                inline = true,
            )
            ScrollbarLazyColumn(Modifier.height(LIST_HEIGHT_DP.dp)) {
                if (query.isBlank()) {
                    item {
                        ListItem(text = defaultName + if (current.isEmpty()) "  ✓" else "", trailingIcon = null) {
                            onPick("")
                            onDismiss()
                        }
                    }
                }
                items(shown) { name ->
                    val itemFamily = remember(name) { systemFontFamily(name, BASE_WEIGHT) }
                    Text(
                        text = name + if (name == current) "  ✓" else "",
                        style = MaterialTheme.typography.bodyLarge.merge(TextStyle(fontFamily = itemFamily)),
                        modifier =
                        Modifier.fillMaxWidth()
                            .clickable {
                                onPick(name)
                                onDismiss()
                            }
                            .padding(vertical = 12.dp),
                    )
                }
            }
        }
    }
}

/** The yellow "i" of the font windows. */
@Composable
private fun FontInfo(title: StringResource) {
    InfoButton(title, Res.string.font_emphasized_info, tint = Color(INFO_YELLOW))
}

/** Which texts are being set: an icon over a short name in the app's glass choice button. */
@Composable
private fun PartChoice(
    icon: ImageVector,
    text: StringResource,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    GlassChoiceChip(onClick = onClick, modifier = modifier, selected = selected) {
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(imageVector = icon, contentDescription = null)
            Text(text = stringResource(text), textAlign = TextAlign.Center)
        }
    }
}

/** One weight slider with its title, value and a sample line that shows the result. */
@Composable
private fun FontWeightSlider(title: StringResource, sample: TextStyle, current: Int, onChange: (Int) -> Unit) {
    var value by remember { mutableIntStateOf(current) }
    val steps = (FONT_WEIGHT_MAX - FONT_WEIGHT_MIN) / FONT_WEIGHT_STEP - 1
    Column {
        Text(
            stringResource(title) + ": " + fontWeightLabel(value),
            style = MaterialTheme.typography.titleMedium,
        )
        Slider(
            value = value.toFloat(),
            onValueChange = {
                value = it.toInt()
                onChange(value)
            },
            valueRange = FONT_WEIGHT_MIN.toFloat()..FONT_WEIGHT_MAX.toFloat(),
            steps = steps,
        )
        Text(stringResource(Res.string.font_preview), style = sample)
    }
}

/** Sliders that change the weight of the plain and of the emphasized texts live. */
@Composable
private fun FontWeightDialog(
    weight: Int,
    emphasizedWeight: Int,
    onWeight: (Int) -> Unit,
    onEmphasizedWeight: (Int) -> Unit,
    onDismiss: () -> Unit,
) {
    InfoWindow(
        title = stringResource(Res.string.font_weight),
        onDismiss = onDismiss,
        info = { FontInfo(Res.string.font_weight) },
    ) {
        FontWeightSlider(Res.string.font_part_text, MaterialTheme.typography.bodyLarge, weight, onWeight)
        Spacer(Modifier.height(8.dp))
        FontWeightSlider(
            Res.string.font_part_emphasized,
            MaterialTheme.typography.bodyLargeEmphasized,
            emphasizedWeight,
            onEmphasizedWeight,
        )
    }
}

@Composable
private fun FontSizeDialog(current: Int, onPick: (Int) -> Unit, onDismiss: () -> Unit) {
    MeshtasticDialog(
        title = stringResource(Res.string.font_size),
        onDismiss = onDismiss,
        text = {
            Column(Modifier.verticalScrollWithBar(rememberScrollState())) {
                FONT_SIZE_OPTIONS.forEach { percent ->
                    ListItem(
                        text = fontSizeLabel(percent) + if (percent == current) "  ✓" else "",
                        trailingIcon = null,
                    ) {
                        onPick(percent)
                        onDismiss()
                    }
                }
            }
        },
    )
}

private enum class FontDialogKind {
    None,
    Family,
    Weight,
    Size,
}

/** Three rows (font, weight, text size) with their pickers; they apply to the whole app on every platform. */
@Composable
fun FontSettingsItems(
    family: String,
    weight: Int,
    size: Int,
    onFamily: (String) -> Unit,
    onWeight: (Int) -> Unit,
    onSize: (Int) -> Unit,
    emphasizedFamily: String,
    emphasizedWeight: Int,
    onEmphasizedFamily: (String) -> Unit,
    onEmphasizedWeight: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    var open by remember { mutableStateOf(FontDialogKind.None) }
    val close = { open = FontDialogKind.None }

    Column(modifier) {
        when (open) {
            FontDialogKind.Family -> FontFamilyDialog(family, emphasizedFamily, onFamily, onEmphasizedFamily, close)
            FontDialogKind.Weight -> FontWeightDialog(weight, emphasizedWeight, onWeight, onEmphasizedWeight, close)
            FontDialogKind.Size -> FontSizeDialog(size, onSize, close)
            FontDialogKind.None -> Unit
        }
        ListItem(
            text = stringResource(Res.string.font_family),
            supportingText =
            family.ifEmpty { stringResource(Res.string.font_default) } +
                if (emphasizedFamily.isEmpty()) {
                    ""
                } else {
                    " · " + stringResource(Res.string.font_part_emphasized) + ": " + emphasizedFamily
                },
            leadingIcon = MeshtasticIcons.Abc,
        ) {
            open = FontDialogKind.Family
        }
        ListItem(
            text = stringResource(Res.string.font_weight),
            supportingText =
            stringResource(Res.string.font_part_text) +
                ": " +
                fontWeightLabel(weight) +
                " · " +
                stringResource(Res.string.font_part_emphasized) +
                ": " +
                fontWeightLabel(emphasizedWeight),
            leadingIcon = MeshtasticIcons.Bold,
        ) {
            open = FontDialogKind.Weight
        }
        ListItem(
            text = stringResource(Res.string.font_size),
            supportingText = fontSizeLabel(size),
            leadingIcon = MeshtasticIcons.FormatPaint,
        ) {
            open = FontDialogKind.Size
        }
    }
}
