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

package org.meshtastic.core.ui.component

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.meshtastic.core.common.util.MetricFormatter
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.model.snrLimit
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.bad
import org.meshtastic.core.resources.fair
import org.meshtastic.core.resources.good
import org.meshtastic.core.resources.ic_signal_cellular_4_bar
import org.meshtastic.core.resources.ic_signal_cellular_alt
import org.meshtastic.core.resources.ic_signal_cellular_alt_1_bar
import org.meshtastic.core.resources.ic_signal_cellular_alt_2_bar
import org.meshtastic.core.resources.none_quality
import org.meshtastic.core.resources.rssi
import org.meshtastic.core.resources.signal
import org.meshtastic.core.resources.signal_quality
import org.meshtastic.core.resources.snr
import org.meshtastic.core.resources.unknown
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.theme.StatusColors.StatusConnecting
import org.meshtastic.core.ui.theme.StatusColors.StatusDisconnected
import org.meshtastic.core.ui.theme.StatusColors.StatusOnline
import org.meshtastic.core.ui.theme.StatusColors.StatusPurple
import org.meshtastic.core.ui.util.LocalModemPreset
import org.meshtastic.proto.Config.LoRaConfig.ModemPreset
import kotlin.math.roundToInt

// RSSI display bands match Apple's getRssiColor; quality needs SNR and a preset instead.
const val RSSI_GOOD_THRESHOLD = -115
const val RSSI_FAIR_THRESHOLD = -120
const val RSSI_BAD_THRESHOLD = -126

// Default SNR bands, relative to a preset's demodulation floor (as in the original app, matching Meshtastic-Apple's
// getSnrColor()): above the limit is GOOD, within 5.5 dB below is FAIR, within 7.5 dB below is BAD, further is NONE.
private const val SNR_FAIR_OFFSET = 5.5f
private const val SNR_BAD_OFFSET = 7.5f

/** Absolute SNR (dB) band edges: above [good] is GOOD, above [fair] is FAIR, at or above [bad] is BAD, else NONE. */
data class SnrBands(val good: Float, val fair: Float, val bad: Float)

// The narrow and lite presets are rated against bands chosen for our network, but still relative to the spreading
// factor like every other preset: GOOD starts a fixed margin above the preset's own demodulation floor, and the other
// edges follow at fixed steps. The margins reproduce the original bands at each family's fastest preset (narrow SF7:
// -3 / -7 / -12 dB, lite SF9: -5 / -10 / -15 dB); a slower preset, which demodulates 2.5 dB lower per step, gets
// bands that much lower.
private const val NARROW_GOOD_MARGIN_DB = 4.5f
private const val NARROW_FAIR_STEP_DB = 4f
private const val NARROW_BAD_STEP_DB = 9f
private const val LITE_GOOD_MARGIN_DB = 7.5f
private const val LITE_FAIR_STEP_DB = 5f
private const val LITE_BAD_STEP_DB = 10f

private fun bandsAboveFloor(floor: Float, goodMargin: Float, fairStep: Float, badStep: Float): SnrBands {
    val good = floor + goodMargin
    return SnrBands(good = good, fair = good - fairStep, bad = good - badStep)
}

fun ModemPreset?.snrBands(): SnrBands = when (this) {
    ModemPreset.NARROW_FAST,
    ModemPreset.NARROW_SLOW,
    ->
        bandsAboveFloor(snrLimit, NARROW_GOOD_MARGIN_DB, NARROW_FAIR_STEP_DB, NARROW_BAD_STEP_DB)

    ModemPreset.LITE_FAST,
    ModemPreset.LITE_SLOW,
    -> bandsAboveFloor(snrLimit, LITE_GOOD_MARGIN_DB, LITE_FAIR_STEP_DB, LITE_BAD_STEP_DB)

    else -> snrLimit.let { SnrBands(good = it, fair = it - SNR_FAIR_OFFSET, bad = it - SNR_BAD_OFFSET) }
}

@Stable
enum class Quality(
    @Stable val nameRes: StringResource,
    @Stable val icon: DrawableResource,
    @Stable val color: @Composable () -> Color,
) {
    // Colours match the connection-status palette: gold (connected / key OK), red (disconnected), purple, white.
    // NONE is white on a dark theme and black on a light one, where white would be invisible.
    NONE(
        Res.string.none_quality,
        Res.drawable.ic_signal_cellular_alt_1_bar,
        { colorScheme.StatusConnecting },
    ),
    BAD(Res.string.bad, Res.drawable.ic_signal_cellular_alt_2_bar, { colorScheme.StatusPurple }),
    FAIR(Res.string.fair, Res.drawable.ic_signal_cellular_alt, { colorScheme.StatusDisconnected }),
    GOOD(Res.string.good, Res.drawable.ic_signal_cellular_4_bar, { colorScheme.StatusOnline }),
}

/**
 * [Quality.color] for text. MT_SW keeps the icon colours: they are our palette, not the original's yellow and orange.
 */
val Quality.textColor: Color
    @Composable get() = color()

private const val SIZE_ICON_DP = 16
private const val SIGNAL_ICON_FADE_MS = 300

/**
 * Displays a human readable description and icon representing the signal quality.
 *
 * A null [snr] means the packet carried no measurement, which is rendered as "Unknown" in a neutral tint. It must not
 * fall through to [Quality.NONE] — that band means "measured, and too weak to demodulate", a different claim.
 */
@Composable
fun LoraSignalIndicator(
    snr: Float?,
    modifier: Modifier = Modifier,
    modemPreset: ModemPreset? = LocalModemPreset.current,
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
) {
    val quality = snr?.let { determineSignalQuality(it, modemPreset) }
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize().padding(8.dp),
    ) {
        val signalTint = rememberAnimatedColor(quality?.color?.invoke() ?: MaterialTheme.colorScheme.onSurfaceVariant)
        val signalIcon = quality?.icon ?: Res.drawable.ic_signal_cellular_alt
        // The old icon fades into the new one when the quality changes (the person's value slider; off = at once).
        val fadeMs = (SIGNAL_ICON_FADE_MS * rememberMotionScale(UiOptions.VALUE_MOTION_SCALE)).roundToInt()
        Crossfade(targetState = signalIcon, animationSpec = tween(fadeMs), label = "signalIcon") { icon ->
            Icon(
                modifier = Modifier.size(SIZE_ICON_DP.dp),
                imageVector = vectorResource(icon),
                contentDescription = stringResource(Res.string.signal_quality),
                tint = signalTint,
            )
        }
        Text(
            text = "${stringResource(Res.string.signal)} " + stringResource(quality?.nameRes ?: Res.string.unknown),
            style = MaterialTheme.typography.labelSmall,
            color = contentColor,
        )
    }
}

/** Renders nothing when [snr] is absent — 0 dB is a real reading, so it must not stand in for "no reading". */
@Composable
fun Snr(snr: Float?, modifier: Modifier = Modifier, modemPreset: ModemPreset? = LocalModemPreset.current) {
    if (snr == null) return
    val color: Color = rememberAnimatedColor(determineSignalQuality(snr, modemPreset).color.invoke())

    Text(
        modifier = modifier.valueChange(snr),
        text = "${stringResource(Res.string.snr)} ${MetricFormatter.snr(snr, decimalPlaces = 2)}",
        color = color,
        style = MaterialTheme.typography.labelSmall,
    )
}

/** Formats a threshold for the help text: "-3" for whole numbers, "-7.5" otherwise. */
fun formatThreshold(value: Float): String {
    val rounded = kotlin.math.round(value * 10f) / 10f
    return if (rounded == kotlin.math.round(rounded)) rounded.toInt().toString() else rounded.toString()
}

/** Rates a single (already LNA-corrected) RSSI value by its own bands, independent of SNR. */
fun determineRssiQuality(rssi: Int): Quality = when {
    rssi > RSSI_GOOD_THRESHOLD -> Quality.GOOD
    rssi > RSSI_FAIR_THRESHOLD -> Quality.FAIR
    rssi > RSSI_BAD_THRESHOLD -> Quality.BAD
    else -> Quality.NONE
}

/**
 * [displayOffset] (LNA gain, dB) is subtracted from [rssi]; the shown text and its colour both use the corrected value.
 *
 * Renders nothing when [rssi] is absent — 0 dBm is a real reading, so it must not stand in for "no reading".
 */
@Composable
fun Rssi(
    rssi: Int?,
    modifier: Modifier = Modifier,
    label: String = stringResource(Res.string.rssi),
    displayOffset: Int = 0,
) {
    if (rssi == null) return
    val shown = rssi - displayOffset
    val color: Color = determineRssiQuality(shown).color.invoke()
    Text(
        modifier = modifier.valueChange(shown),
        text = "$label ${MetricFormatter.rssi(shown)}",
        color = color,
        style = MaterialTheme.typography.labelSmall,
    )
}

/**
 * Rates link quality from SNR relative to the active modem preset's demodulation floor ([ModemPreset.snrLimit]). A
 * given SNR means different things per preset, so the bands are preset-relative: above the limit is GOOD, within 5.5 dB
 * below is FAIR, within 7.5 dB below is BAD, further down is NONE. The narrow presets use fixed bands of -3 / -7 / -12
 * dB and the lite presets -5 / -10 / -15 dB.
 *
 * RSSI joins the rating only when the noise floor is also known: `(rssi - noiseFloor)` is an SNR-like value rated
 * against the same bands and the *worse* of the two tiers wins — a strong SNR reading over a noisy channel is still a
 * bad link. With either missing, the rating is SNR-only. A null preset falls back to the LongFast default limit.
 */
fun determineSignalQuality(snr: Float, modemPreset: ModemPreset?, rssi: Int? = null, noiseFloor: Int? = null): Quality {
    val bands = modemPreset.snrBands()
    val effective = if (rssi != null && noiseFloor != null) minOf(snr, (rssi - noiseFloor).toFloat()) else snr
    return when {
        effective > bands.good -> Quality.GOOD
        effective > bands.fair -> Quality.FAIR
        effective >= bands.bad -> Quality.BAD
        else -> Quality.NONE
    }
}

/** The lowest SNR rated this quality on [modemPreset], or null for [Quality.NONE]. */
fun Quality.minSnr(modemPreset: ModemPreset?): Float? {
    val bands = modemPreset.snrBands()
    return when (this) {
        Quality.GOOD -> bands.good
        Quality.FAIR -> bands.fair
        Quality.BAD -> bands.bad
        Quality.NONE -> null
    }
}
