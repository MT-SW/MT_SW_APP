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
@file:Suppress("ParameterNaming")

package org.meshtastic.core.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.model.schemaLabelRes
import org.meshtastic.core.ui.assistant.assistantHighlight
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.theme.AppTheme
import org.meshtastic.core.ui.util.LocalTvMode
import org.meshtastic.core.ui.util.verticalDpadMovesFocus
import kotlin.enums.enumEntries
import kotlin.jvm.JvmName

// Reified so the entries come from enumEntries, which every target has; reading them off an instance takes JVM
// reflection, which Kotlin/Wasm and Kotlin/Native lack.
@Suppress("ParameterNaming") // onItemSelected is the name every call site and the other overloads use
@Composable
inline fun <reified T : Enum<T>> DropDownPreference(
    title: String,
    enabled: Boolean,
    selectedItem: T,
    noinline onItemSelected: (T) -> Unit,
    modifier: Modifier = Modifier,
    summary: String? = null,
    noinline itemIcon: @Composable ((T) -> ImageVector)? = null,
    noinline itemColor: @Composable ((T) -> Color)? = null,
    noinline itemLabel: @Composable ((T) -> String)? = null,
    excludedItems: Set<T> = emptySet(),
) {
    EnumDropDownPreference(
        title = title,
        enabled = enabled,
        entries = enumEntries<T>(),
        selectedItem = selectedItem,
        onItemSelected = onItemSelected,
        modifier = modifier,
        summary = summary,
        itemIcon = itemIcon,
        itemColor = itemColor,
        itemLabel = itemLabel,
        excludedItems = excludedItems,
    )
}

@PublishedApi
@Composable
@Suppress("LongParameterList")
internal fun <T : Enum<T>> EnumDropDownPreference(
    title: String,
    enabled: Boolean,
    entries: List<T>,
    selectedItem: T,
    onItemSelected: (T) -> Unit,
    modifier: Modifier = Modifier,
    summary: String? = null,
    itemIcon: @Composable ((T) -> ImageVector)? = null,
    itemColor: @Composable ((T) -> Color)? = null,
    itemLabel: @Composable ((T) -> String)? = null,
    excludedItems: Set<T> = emptySet(),
) {
    // A deprecated value the radio currently holds stays on the list: dropping it leaves the field showing nothing and
    // writes a different value on the next save.
    val enumConstants =
        remember(entries, selectedItem, excludedItems) {
            entries.filter {
                it.name != "UNRECOGNIZED" &&
                    (it == selectedItem || (!it.isDeprecatedEnumEntry() && it !in excludedItems))
            }
        }

    val items = enumConstants.map {
        val label = itemLabel?.invoke(it) ?: it.schemaLabel()
        val icon = itemIcon?.invoke(it)
        val color = itemColor?.invoke(it)
        DropDownItem(it, label, icon, color)
    }

    DropDownPreference(
        title = title,
        enabled = enabled,
        items = items,
        selectedItem = selectedItem,
        onItemSelected = onItemSelected,
        modifier = modifier,
        summary = summary,
    )
}

data class DropDownItem<T>(
    val value: T,
    val label: String,
    val icon: ImageVector? = null,
    val color: Color? = null,
    /** When false, the item is shown greyed-out and cannot be selected. */
    val enabled: Boolean = true,
    /** Optional stable semantics tag for automated tests. */
    val testTag: String? = null,
)

@JvmName("DropDownPreferencePairs")
@Composable
fun <T> DropDownPreference(
    title: String,
    enabled: Boolean,
    items: List<Pair<T, String>>,
    selectedItem: T,
    onItemSelected: (T) -> Unit,
    modifier: Modifier = Modifier,
    summary: String? = null,
    /** MT_SW: the look of the message field (rounded corners, shadow). */
    likeInput: Boolean = false,
) {
    DropDownPreference(
        title = title,
        enabled = enabled,
        items = items.map { DropDownItem(it.first, it.second) },
        selectedItem = selectedItem,
        onItemSelected = onItemSelected,
        modifier = modifier,
        summary = summary,
        likeInput = likeInput,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Suppress("LongMethod")
fun <T> DropDownPreference(
    title: String,
    enabled: Boolean,
    items: List<DropDownItem<T>>,
    selectedItem: T,
    onItemSelected: (T) -> Unit,
    modifier: Modifier = Modifier,
    summary: String? = null,
    /** MT_SW: the look of the message field (rounded corners, shadow). */
    likeInput: Boolean = false,
) {
    var expanded by remember { mutableStateOf(false) }

    // The assistant can point at a drop-down setting too (for example the LoRa region): the row then blinks.
    Column(modifier = modifier.assistantHighlight(title).fillMaxWidth().padding(8.dp)) {
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = {
                if (enabled) {
                    expanded = !expanded
                }
            },
        ) {
            val currentItem = items.firstOrNull { it.value == selectedItem }
            OutlinedTextField(
                // MT_SW: with the look of the message field there is no label on the border (it left a shadowed strip
                // above the field); the title is written inside, before the value.
                label = if (likeInput) null else ({ Text(text = title) }),
                modifier =
                Modifier.fillMaxWidth()
                    .then(if (likeInput) Modifier.elementLook(UiOptions.GROUP_INPUT, InputFieldShape) else Modifier)
                    .verticalDpadMovesFocus(LocalTvMode.current, LocalFocusManager.current)
                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, enabled),
                readOnly = true,
                value = currentItem?.label?.let { if (likeInput) "$title: $it" else it }.orEmpty(),
                onValueChange = {},
                leadingIcon =
                currentItem?.icon?.let { { Icon(imageVector = it, contentDescription = null) } }
                    ?: currentItem?.color?.let {
                        {
                            Icon(
                                painter = ColorPainter(it),
                                contentDescription = null,
                                tint = Color.Unspecified,
                            )
                        }
                    },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                colors = if (likeInput) inputFieldColors() else ExposedDropdownMenuDefaults.textFieldColors(),
                shape = if (likeInput) InputFieldShape else OutlinedTextFieldDefaults.shape,
                enabled = enabled,
                supportingText =
                if (summary != null) {
                    { Text(text = summary) }
                } else {
                    null
                },
            )
            val appDensity = LocalDensity.current
            ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                ProvideAppDensity(appDensity) {
                    items.forEach { selectionOption ->
                        DropdownMenuItem(
                            modifier = selectionOption.testTag?.let { Modifier.testTag(it) } ?: Modifier,
                            text = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    if (selectionOption.icon != null) {
                                        Icon(
                                            imageVector = selectionOption.icon,
                                            contentDescription = null,
                                            modifier = Modifier.size(24.dp),
                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                    } else if (selectionOption.color != null) {
                                        Icon(
                                            painter = ColorPainter(selectionOption.color),
                                            contentDescription = null,
                                            modifier = Modifier.size(24.dp),
                                            tint = Color.Unspecified,
                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                    }
                                    Text(selectionOption.label)
                                }
                            },
                            enabled = selectionOption.enabled,
                            onClick = {
                                onItemSelected(selectionOption.value)
                                expanded = false
                            },
                        )
                    }
                }
            }
        }
    }
}

internal expect fun Enum<*>.isDeprecatedEnumEntry(): Boolean

/** The label the schema gives this value, falling back to the constant's name where the schema does not name it. */
@Composable private fun Enum<*>.schemaLabel(): String = schemaLabelRes()?.let { stringResource(it) } ?: name

@Preview(showBackground = true)
@Composable
fun DropDownPreferencePreview() {
    AppTheme {
        DropDownPreference(
            title = "Settings",
            summary = "Lorem ipsum dolor sit amet",
            enabled = true,
            items = listOf(DropDownItem("TEST1", "text1"), DropDownItem("TEST2", "text2")),
            selectedItem = "TEST2",
            onItemSelected = {},
        )
    }
}
