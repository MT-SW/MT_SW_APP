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
@file:Suppress("ReturnCount", "UnusedPrivateProperty")

package org.meshtastic.core.model

import org.meshtastic.proto.Config.LoRaConfig
import org.meshtastic.proto.Config.LoRaConfig.ModemPreset

/**
 * The preset to rate signal quality against. With a manual (non-preset) configuration `modem_preset` is only a leftover
 * default, so the bandwidth decides: up to 62.5 kHz is rated as Narrow, up to 125 kHz as Lite, the fast or slow one by
 * its spreading factor (the slow one from SF8 / SF10 up). A wider manual configuration is rated as the standard preset
 * with the same spreading factor ([presetForSpreadingFactor]), since the demodulation floor depends on it alone.
 */
fun LoRaConfig.effectiveModemPreset(): ModemPreset = when {
    use_preset -> modem_preset

    bandwidth in 1..NARROW_MAX_BANDWIDTH_KHZ ->
        if (spread_factor in 1..NARROW_FAST_SPREADING_FACTOR) {
            ModemPreset.NARROW_FAST
        } else {
            ModemPreset.NARROW_SLOW
        }

    bandwidth in 1..LITE_MAX_BANDWIDTH_KHZ ->
        if (spread_factor in 1..LITE_FAST_SPREADING_FACTOR) {
            ModemPreset.LITE_FAST
        } else {
            ModemPreset.LITE_SLOW
        }

    else -> presetForSpreadingFactor(spread_factor)
}

/**
 * The standard preset that runs [spreadingFactor], as firmware picks it: 5 through 12, anything else as 11. SF5 and SF6
 * have no standard preset and are rated as SF7, the nearest one.
 */
internal fun presetForSpreadingFactor(spreadingFactor: Int): ModemPreset = when (spreadingFactor) {
    in SF_LOWEST..SF_SHORT_FAST -> ModemPreset.SHORT_FAST
    SF_SHORT_SLOW -> ModemPreset.SHORT_SLOW
    SF_MEDIUM_FAST -> ModemPreset.MEDIUM_FAST
    SF_MEDIUM_SLOW -> ModemPreset.MEDIUM_SLOW
    SF_LONG_SLOW -> ModemPreset.LONG_SLOW
    else -> ModemPreset.LONG_FAST
}

private const val SF_LOWEST = 5
private const val SF_SHORT_FAST = 7
private const val SF_SHORT_SLOW = 8
private const val SF_MEDIUM_FAST = 9
private const val SF_MEDIUM_SLOW = 10
private const val SF_LONG_SLOW = 12
private const val NARROW_FAST_SPREADING_FACTOR = SF_SHORT_FAST
private const val LITE_FAST_SPREADING_FACTOR = SF_MEDIUM_FAST
private const val NARROW_MAX_BANDWIDTH_KHZ = 64
private const val LITE_MAX_BANDWIDTH_KHZ = 130
