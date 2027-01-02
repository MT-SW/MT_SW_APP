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
@file:Suppress("LongMethod", "MagicNumber", "ModifierMissing", "ParameterNaming")

package org.meshtastic.feature.settings.radio.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import okio.ByteString
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.domain.usecase.settings.GenerateVanityKeyUseCase
import org.meshtastic.core.domain.usecase.settings.VanityKeyResult
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.close
import org.meshtastic.core.resources.node_chip_style_flat
import org.meshtastic.core.resources.node_chip_style_glass_3d
import org.meshtastic.core.resources.node_chip_style_standard
import org.meshtastic.core.resources.theme_very_vivid
import org.meshtastic.core.resources.theme_vivid
import org.meshtastic.core.resources.vanity_any_color
import org.meshtastic.core.resources.vanity_apply
import org.meshtastic.core.resources.vanity_brightness
import org.meshtastic.core.resources.vanity_chip_preview
import org.meshtastic.core.resources.vanity_chip_preview_hint
import org.meshtastic.core.resources.vanity_chosen
import org.meshtastic.core.resources.vanity_color_code
import org.meshtastic.core.resources.vanity_confirm
import org.meshtastic.core.resources.vanity_fast_hint
import org.meshtastic.core.resources.vanity_hue
import org.meshtastic.core.resources.vanity_mode
import org.meshtastic.core.resources.vanity_mode_fast
import org.meshtastic.core.resources.vanity_mode_precise
import org.meshtastic.core.resources.vanity_precise_hint
import org.meshtastic.core.resources.vanity_recent
import org.meshtastic.core.resources.vanity_result
import org.meshtastic.core.resources.vanity_saturation
import org.meshtastic.core.resources.vanity_searching
import org.meshtastic.core.resources.vanity_stop
import org.meshtastic.core.resources.vanity_theme_standard
import org.meshtastic.core.resources.vanity_timeout
import org.meshtastic.core.resources.vanity_title
import org.meshtastic.core.resources.vanity_update_message
import org.meshtastic.core.resources.vanity_update_title
import org.meshtastic.core.resources.wifi_pick_again
import org.meshtastic.core.ui.component.ExpandMotion
import org.meshtastic.core.ui.component.FilterChip
import org.meshtastic.core.ui.component.InputFieldShape
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.Slider
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.component.inputFieldColors
import org.meshtastic.core.ui.component.nodeChipLook
import org.meshtastic.core.ui.component.nodeChipTextColor
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.theme.SATURATION_VERY_VIVID
import org.meshtastic.core.ui.theme.SATURATION_VIVID
import org.meshtastic.core.ui.theme.saturated
import org.meshtastic.feature.settings.di.FeatureSettingsCommonMainMtswAccessors
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

private data class VanityColorOption(val name: String, val rgb: Int)

private val VANITY_COLOR_PALETTE =
    listOf(
        VanityColorOption("Crimson", 0xdc143c),
        VanityColorOption("Coral", 0xff7f50),
        VanityColorOption("Gold", 0xffd700),
        VanityColorOption("Lime", 0x32cd32),
        VanityColorOption("Teal", 0x008080),
        VanityColorOption("SkyBlue", 0x87ceeb),
        VanityColorOption("RoyalBlue", 0x4169e1),
        VanityColorOption("Indigo", 0x4b0082),
        VanityColorOption("Orchid", 0xda70d6),
        VanityColorOption("HotPink", 0xff69b4),
        VanityColorOption("Tomato", 0xff6347),
        VanityColorOption("Chocolate", 0xd2691e),
        VanityColorOption("Olive", 0x808000),
        VanityColorOption("SeaGreen", 0x2e8b57),
        VanityColorOption("Turquoise", 0x40e0d0),
        VanityColorOption("SlateBlue", 0x6a5acd),
        VanityColorOption("Plum", 0xdda0dd),
        VanityColorOption("Salmon", 0xfa8072),
        VanityColorOption("Khaki", 0xf0e68c),
        VanityColorOption("SteelBlue", 0x4682b4),
    )

/** Fast: any colour close enough, about 20 s at most. Precise: much closer match, but may take a few minutes. */
private const val FAST_TOLERANCE = 12
private const val PRECISE_TOLERANCE = 4
private const val FAST_TIMEOUT_MS = 20_000L
private const val PRECISE_TIMEOUT_MS = 180_000L
private const val MAX_RECENT = 8

/** Colours used earlier in this session (newest first), so they can be picked again quickly. */
private val recentColors = mutableStateListOf<Int>()

private fun rgbToHsv(rgb: Int): FloatArray {
    val r = ((rgb shr 16) and 0xFF) / 255f
    val g = ((rgb shr 8) and 0xFF) / 255f
    val b = (rgb and 0xFF) / 255f
    val hi = max(r, max(g, b))
    val lo = min(r, min(g, b))
    val d = hi - lo
    val h =
        when {
            d == 0f -> 0f
            hi == r -> 60f * (((g - b) / d) % 6f)
            hi == g -> 60f * ((b - r) / d + 2f)
            else -> 60f * ((r - g) / d + 4f)
        }
    return floatArrayOf(if (h < 0f) h + 360f else h, if (hi == 0f) 0f else d / hi, hi)
}

private fun hsvToRgb(h: Float, s: Float, v: Float): Int = Color.hsv(h, s, v).let {
    ((it.red * 255f).roundToInt() shl 16) or ((it.green * 255f).roundToInt() shl 8) or (it.blue * 255f).roundToInt()
}

private fun hexOf(rgb: Int): String = (rgb and 0xFFFFFF).toString(16).padStart(6, '0').uppercase()

private sealed interface VanityGrindStatus {
    data object Idle : VanityGrindStatus

    data object Grinding : VanityGrindStatus

    data class Found(val result: VanityKeyResult) : VanityGrindStatus

    data object TimedOut : VanityGrindStatus

    data object FirmwareTooOld : VanityGrindStatus
}

/**
 * MT_SW: how the chosen colour looks as a node chip (the plate with a short name) in the three kinds of theme: the
 * standard one and the two saturated ones, whose stronger colours also strengthen the colour of a node chip.
 */
@Composable
private fun ThemeChipSamples(rgb: Int) {
    val base = Color(0xFF000000.toInt() or rgb)
    val samples =
        listOf(
            stringResource(Res.string.vanity_theme_standard) to base,
            stringResource(Res.string.theme_vivid) to base.saturated(SATURATION_VIVID / 100.0),
            stringResource(Res.string.theme_very_vivid) to base.saturated(SATURATION_VERY_VIVID / 100.0),
        )
    val styles =
        listOf(
            stringResource(Res.string.node_chip_style_standard) to UiOptions.NODE_CHIP_STANDARD,
            stringResource(Res.string.node_chip_style_glass_3d) to UiOptions.NODE_CHIP_GLASS_3D,
            stringResource(Res.string.node_chip_style_flat) to UiOptions.NODE_CHIP_FLAT,
        )
    Column {
        Text(
            text = stringResource(Res.string.vanity_chip_preview),
            modifier = Modifier.padding(top = 16.dp),
            style = MaterialTheme.typography.titleSmall,
        )
        // One row per chip style, one column per kind of theme.
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            samples.forEach { (name, _) ->
                Text(
                    text = name,
                    style = MaterialTheme.typography.labelSmall,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f),
                )
            }
        }
        styles.forEach { (styleName, style) ->
            Text(
                text = styleName,
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp),
            )
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                samples.forEach { (_, color) ->
                    val textColor = if (color.luminance() > 0.5f) Color.Black else Color.White
                    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                        Box(
                            modifier =
                            Modifier.width(64.dp)
                                .then(nodeChipLook(color, textColor, MaterialTheme.shapes.small, style))
                                .clip(MaterialTheme.shapes.small)
                                .padding(horizontal = 8.dp, vertical = 5.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "SW01",
                                color = nodeChipTextColor(style, textColor),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Medium,
                                maxLines = 1,
                            )
                        }
                    }
                }
            }
        }
        Text(
            text = stringResource(Res.string.vanity_chip_preview_hint),
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(top = 4.dp),
        )
    }
}

@Composable
private fun ColorPreview(label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier =
            Modifier.size(48.dp)
                .clip(CircleShape)
                .background(color)
                .border(1.dp, MaterialTheme.colorScheme.outline, CircleShape),
        )
        Text(text = label, modifier = Modifier.padding(top = 4.dp))
    }
}

/**
 * Lets the user pick a target node color and grinds a matching X25519 private key on-device (see
 * [GenerateVanityKeyUseCase]). Always openable regardless of firmware version — [supported] only gates what happens
 * when "Zatwierdź" is pressed: on firmware without nodeNum-from-public-key (pre-2.8.0) the found key would never
 * actually paint that color once connected, so we explain that instead of grinding.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VanityColorPickerDialog(supported: Boolean, onKeyFound: (ByteString) -> Unit, onDismiss: () -> Unit) {
    val grinder: GenerateVanityKeyUseCase = remember {
        graphAccessor<FeatureSettingsCommonMainMtswAccessors>().generateVanityKeyUseCase
    }
    val scope = rememberCoroutineScope()

    var selectedColor by remember { mutableStateOf(VANITY_COLOR_PALETTE.first().rgb) }
    var precise by remember { mutableStateOf(false) }
    var hexText by remember { mutableStateOf(hexOf(VANITY_COLOR_PALETTE.first().rgb)) }
    var seconds by remember { mutableIntStateOf(0) }
    var grindJob by remember { mutableStateOf<Job?>(null) }
    var status by remember { mutableStateOf<VanityGrindStatus>(VanityGrindStatus.Idle) }

    LaunchedEffect(status) {
        seconds = 0
        while (status is VanityGrindStatus.Grinding) {
            delay(1000)
            seconds++
        }
    }

    fun choose(rgb: Int) {
        selectedColor = rgb and 0xFFFFFF
        hexText = hexOf(selectedColor)
        status = VanityGrindStatus.Idle
    }

    if (status is VanityGrindStatus.FirmwareTooOld) {
        MeshtasticDialog(
            title = stringResource(Res.string.vanity_update_title),
            message = stringResource(Res.string.vanity_update_message),
            dismissText = stringResource(Res.string.close),
            onDismiss = onDismiss,
        )
        return
    }

    MeshtasticDialog(
        title = stringResource(Res.string.vanity_title),
        dismissText = stringResource(Res.string.cancel),
        dismissable = status !is VanityGrindStatus.Grinding,
        onDismiss = {
            grindJob?.cancel()
            onDismiss()
        },
        text = {
            Column(modifier = Modifier.verticalScrollWithBar(rememberScrollState())) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    VANITY_COLOR_PALETTE.forEach { option ->
                        val swatchColor = Color(0xFF000000.toInt() or option.rgb)
                        Box(
                            modifier =
                            Modifier.size(40.dp)
                                .clip(CircleShape)
                                .background(swatchColor)
                                .border(
                                    width = if (option.rgb == selectedColor) 3.dp else 1.dp,
                                    color =
                                    if (option.rgb == selectedColor) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.outline
                                    },
                                    shape = CircleShape,
                                )
                                .clickable(enabled = status !is VanityGrindStatus.Grinding) { choose(option.rgb) },
                        )
                    }
                }

                ThemeChipSamples(selectedColor)

                val editable = status !is VanityGrindStatus.Grinding
                val hsv = rgbToHsv(selectedColor)
                Text(text = stringResource(Res.string.vanity_any_color), modifier = Modifier.padding(top = 16.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Box(
                        modifier =
                        Modifier.size(48.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF000000.toInt() or selectedColor))
                            .border(1.dp, MaterialTheme.colorScheme.outline, CircleShape),
                    )
                    OutlinedTextField(
                        value = hexText,
                        onValueChange = { input ->
                            val clean = input.removePrefix("#").filter { it.isLetterOrDigit() }.take(6).uppercase()
                            hexText = clean
                            if (clean.length == 6) {
                                clean.toIntOrNull(16)?.let {
                                    selectedColor = it
                                    status = VanityGrindStatus.Idle
                                }
                            }
                        },
                        label = { Text(stringResource(Res.string.vanity_color_code)) },
                        singleLine = true,
                        enabled = editable,
                        modifier = Modifier.weight(1f),
                        shape = InputFieldShape,
                        colors = inputFieldColors(),
                    )
                }
                Text(text = stringResource(Res.string.vanity_hue))
                Slider(
                    value = hsv[0],
                    onValueChange = { choose(hsvToRgb(it, hsv[1], hsv[2])) },
                    enabled = editable,
                    valueRange = 0f..359f,
                )
                Text(text = stringResource(Res.string.vanity_saturation))
                Slider(
                    value = hsv[1],
                    onValueChange = { choose(hsvToRgb(hsv[0], it, hsv[2])) },
                    enabled = editable,
                    valueRange = 0f..1f,
                )
                Text(text = stringResource(Res.string.vanity_brightness))
                Slider(
                    value = hsv[2],
                    onValueChange = { choose(hsvToRgb(hsv[0], hsv[1], it)) },
                    enabled = editable,
                    valueRange = 0f..1f,
                )

                ExpandMotion(visible = recentColors.isNotEmpty()) {
                    Text(text = stringResource(Res.string.vanity_recent), modifier = Modifier.padding(top = 8.dp))
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        recentColors.forEach { rgb ->
                            Box(
                                modifier =
                                Modifier.size(32.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF000000.toInt() or rgb))
                                    .border(1.dp, MaterialTheme.colorScheme.outline, CircleShape)
                                    .clickable(enabled = editable) { choose(rgb) },
                            )
                        }
                    }
                }

                Text(text = stringResource(Res.string.vanity_mode), modifier = Modifier.padding(top = 16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = !precise,
                        onClick = { precise = false },
                        enabled = editable,
                        label = { Text(stringResource(Res.string.vanity_mode_fast)) },
                    )
                    FilterChip(
                        selected = precise,
                        onClick = { precise = true },
                        enabled = editable,
                        label = { Text(stringResource(Res.string.vanity_mode_precise)) },
                    )
                }
                Text(
                    text =
                    if (precise) {
                        stringResource(Res.string.vanity_precise_hint)
                    } else {
                        stringResource(Res.string.vanity_fast_hint)
                    },
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 4.dp),
                )

                when (val current = status) {
                    is VanityGrindStatus.Grinding -> {
                        Row(modifier = Modifier.padding(top = 16.dp)) {
                            ProgressSpinner(size = 20.dp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = stringResource(Res.string.vanity_searching, seconds))
                        }
                        TextButton(
                            onClick = {
                                grindJob?.cancel()
                                status = VanityGrindStatus.Idle
                            },
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(text = stringResource(Res.string.vanity_stop))
                        }
                    }

                    is VanityGrindStatus.Found -> {
                        Row(
                            modifier = Modifier.padding(top = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(24.dp),
                        ) {
                            ColorPreview(
                                label = stringResource(Res.string.vanity_chosen),
                                color = Color(0xFF000000.toInt() or selectedColor),
                            )
                            ColorPreview(
                                label = stringResource(Res.string.vanity_result),
                                color = Color(current.result.nodeColor),
                            )
                        }
                        ThemeChipSamples(current.result.nodeColor and 0xFFFFFF)
                        Row(modifier = Modifier.fillMaxWidth().padding(top = 16.dp)) {
                            TextButton(onClick = { status = VanityGrindStatus.Idle }, modifier = Modifier.weight(1f)) {
                                Text(text = stringResource(Res.string.wifi_pick_again))
                            }
                            TextButton(
                                onClick = { onKeyFound(current.result.privateKey) },
                                modifier = Modifier.weight(1f),
                            ) {
                                Text(text = stringResource(Res.string.vanity_apply))
                            }
                        }
                    }

                    is VanityGrindStatus.TimedOut -> {
                        Text(
                            text = stringResource(Res.string.vanity_timeout),
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(top = 16.dp),
                        )
                    }

                    else -> Unit
                }

                if (status !is VanityGrindStatus.Found) {
                    TextButton(
                        onClick = {
                            if (!supported) {
                                status = VanityGrindStatus.FirmwareTooOld
                                return@TextButton
                            }
                            status = VanityGrindStatus.Grinding
                            grindJob = scope.launch {
                                val result =
                                    grinder(
                                        selectedColor,
                                        if (precise) PRECISE_TOLERANCE else FAST_TOLERANCE,
                                        if (precise) PRECISE_TIMEOUT_MS else FAST_TIMEOUT_MS,
                                    )
                                status =
                                    if (result != null) {
                                        recentColors.remove(selectedColor)
                                        recentColors.add(0, selectedColor)
                                        while (recentColors.size > MAX_RECENT) {
                                            recentColors.removeAt(recentColors.lastIndex)
                                        }
                                        VanityGrindStatus.Found(result)
                                    } else {
                                        VanityGrindStatus.TimedOut
                                    }
                            }
                        },
                        enabled = status !is VanityGrindStatus.Grinding,
                        colors =
                        if (supported) {
                            ButtonDefaults.textButtonColors()
                        } else {
                            ButtonDefaults.textButtonColors(
                                contentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f),
                            )
                        },
                        modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                    ) {
                        Text(text = stringResource(Res.string.vanity_confirm))
                    }
                }
            }
        },
    )
}
