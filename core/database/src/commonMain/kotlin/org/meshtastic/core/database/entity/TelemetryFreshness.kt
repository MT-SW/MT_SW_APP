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
package org.meshtastic.core.database.entity

import org.meshtastic.proto.AirQualityMetrics
import org.meshtastic.proto.DeviceMetrics
import org.meshtastic.proto.EnvironmentMetrics
import org.meshtastic.proto.PowerMetrics
import org.meshtastic.proto.SoilWaterMetrics
import org.meshtastic.proto.Telemetry

/**
 * Which of two stored readings of one kind to keep. [other] wins only when it is provably newer than [own]. A reading
 * of unknown time (0) that has values is never replaced this way: it may well be the fresher one.
 */
fun newerTelemetry(own: Telemetry, other: Telemetry): Telemetry =
    if (other.time > own.time && (own.time > 0 || !own.hasReadings())) other else own

private fun Telemetry.hasReadings(): Boolean = device_metrics.differsFrom(DeviceMetrics.Builder().build()) ||
    environment_metrics.differsFrom(EnvironmentMetrics.Builder().build()) ||
    power_metrics.differsFrom(PowerMetrics.Builder().build()) ||
    air_quality_metrics.differsFrom(AirQualityMetrics.Builder().build()) ||
    soil_water_metrics.differsFrom(SoilWaterMetrics.Builder().build())

private fun <T : Any> T?.differsFrom(empty: T): Boolean = this != null && this != empty

/** Keeps every reading of [stored] that is newer than the one about to be written. Returns how many were kept. */
fun NodeEntity.keepNewerTelemetry(stored: NodeEntity): Int {
    var kept = 0
    fun pick(own: Telemetry, other: Telemetry): Telemetry = newerTelemetry(own, other).also { if (it !== own) kept++ }
    deviceTelemetry = pick(deviceTelemetry, stored.deviceTelemetry)
    environmentTelemetry = pick(environmentTelemetry, stored.environmentTelemetry)
    powerTelemetry = pick(powerTelemetry, stored.powerTelemetry)
    airQualityTelemetry = pick(airQualityTelemetry, stored.airQualityTelemetry)
    soilWaterTelemetry = pick(soilWaterTelemetry, stored.soilWaterTelemetry)
    return kept
}
