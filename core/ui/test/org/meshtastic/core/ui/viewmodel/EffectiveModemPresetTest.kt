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
package org.meshtastic.core.ui.viewmodel

import org.meshtastic.core.model.effectiveModemPreset
import org.meshtastic.core.model.snrLimit
import org.meshtastic.proto.Config.LoRaConfig
import org.meshtastic.proto.Config.LoRaConfig.ModemPreset
import kotlin.test.Test
import kotlin.test.assertEquals

class EffectiveModemPresetTest {
    private fun manual(bandwidth: Int, spreadFactor: Int) = LoRaConfig.Builder()
        .also {
            it.use_preset = false
            it.bandwidth = bandwidth
            it.spread_factor = spreadFactor
        }
        .build()

    @Test
    fun manualWideConfig_isRatedBySpreadingFactor() {
        assertEquals(ModemPreset.SHORT_SLOW, manual(250, 8).effectiveModemPreset())
        assertEquals(ModemPreset.MEDIUM_SLOW, manual(250, 10).effectiveModemPreset())
        assertEquals(ModemPreset.LONG_SLOW, manual(250, 12).effectiveModemPreset())
        assertEquals(-20f, manual(250, 12).effectiveModemPreset().snrLimit)
    }

    @Test
    fun manualConfigWithUnusableSpreadingFactor_isRatedAsFirmwareRunsIt() {
        assertEquals(ModemPreset.LONG_FAST, manual(250, 0).effectiveModemPreset())
        assertEquals(ModemPreset.LONG_FAST, manual(250, 13).effectiveModemPreset())
    }

    @Test
    fun manualNarrowAndLiteConfig_areRatedAsTheirFastOrSlowPreset() {
        assertEquals(ModemPreset.NARROW_FAST, manual(62, 7).effectiveModemPreset())
        assertEquals(ModemPreset.NARROW_SLOW, manual(62, 9).effectiveModemPreset())
        assertEquals(ModemPreset.LITE_FAST, manual(125, 9).effectiveModemPreset())
        assertEquals(ModemPreset.LITE_SLOW, manual(125, 11).effectiveModemPreset())
    }
}
