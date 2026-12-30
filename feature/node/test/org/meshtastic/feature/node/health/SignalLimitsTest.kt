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
package org.meshtastic.feature.node.health

import org.meshtastic.proto.Config.LoRaConfig.ModemPreset
import kotlin.test.Test
import kotlin.test.assertEquals

class SignalLimitsTest {
    @Test
    fun `the same snr is judged by the radio's preset`() {
        assertEquals(HealthLevel.GOOD, snrLevel(-10f, ModemPreset.LONG_FAST))
        assertEquals(HealthLevel.BAD, snrLevel(-14f, ModemPreset.SHORT_FAST))
        assertEquals(HealthLevel.CRITICAL, snrLevel(-16f, ModemPreset.SHORT_FAST))
    }

    @Test
    fun `no preset is judged as LongFast`() {
        assertEquals(snrLevel(-20f, ModemPreset.LONG_FAST), snrLevel(-20f, null))
    }

    @Test
    fun `the chart limits agree with the verdict, also on the limits themselves`() {
        val presets =
            listOf(ModemPreset.SHORT_FAST, ModemPreset.LONG_SLOW, ModemPreset.NARROW_FAST, ModemPreset.LITE_SLOW)
        presets.forEach { preset ->
            val scale = checkNotNull(scaleFor(NetworkHealthMetric.SIGNAL, "SNR", preset))
            listOf(scale.good, scale.medium, scale.bad, scale.bad - 1f, scale.good + 1f).forEach { snr ->
                assertEquals(snrLevel(snr, preset), scale.level(snr), "$preset at $snr")
            }
        }
    }

    @Test
    fun `the distribution counts each node once, by the preset`() {
        val snr = listOf(-5f, -12f, -14f, -30f)
        assertEquals(listOf(1, 1, 1, 1), snrBuckets(snr, ModemPreset.SHORT_FAST))
        assertEquals(listOf(3, 0, 0, 1), snrBuckets(snr, ModemPreset.LONG_FAST))
    }
}
