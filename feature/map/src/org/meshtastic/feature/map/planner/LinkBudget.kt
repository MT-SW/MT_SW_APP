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
@file:Suppress("MagicNumber")

package org.meshtastic.feature.map.planner

import kotlin.math.log10
import kotlin.math.min

data class LinkEnd(
    val point: GeoPoint,
    val groundAltM: Double,
    val antennaHeightM: Double,
    val txPowerDbm: Double,
    val antennaGainDbi: Double,
    val feederLossDb: Double,
    /** How many dB less than the full gain the antenna radiates towards the other end (a directional antenna). */
    val patternLossDb: Double = 0.0,
)

data class LinkInput(
    val a: LinkEnd,
    val b: LinkEnd,
    val frequencyMHz: Double,
    val bandwidthKhz: Double,
    val spreadingFactor: Int,
    val noiseFigureDb: Double = 6.0,
    val kFactor: Double = 4.0 / 3.0,
    val surfaceRefractivity: Double = 301.0,
    /** Clutter, gas, rain etc. */
    val extraLossDb: Double = 0.0,
    /** Adds the effect of the ground reflection (see [GroundReflection]). */
    val groundReflection: Boolean = false,
    val timePct: Double = 50.0,
    val locationPct: Double = 50.0,
    val situationPct: Double = 50.0,
    val fadeMarginDb: Double = 0.0,
)

/** Margin >= 20 dB, >= 10, >= 3, >= 0, otherwise NO_LINK. */
enum class LinkVerdict {
    EXCELLENT,
    GOOD,
    MARGINAL,
    WEAK,
    NO_LINK,
    ;

    companion object {
        fun fromMargin(marginDb: Double): LinkVerdict = when {
            marginDb.isNaN() -> NO_LINK
            marginDb >= 20.0 -> EXCELLENT
            marginDb >= 10.0 -> GOOD
            marginDb >= 3.0 -> MARGINAL
            marginDb >= 0.0 -> WEAK
            else -> NO_LINK
        }
    }
}

data class DirectionResult(val rxPowerDbm: Double, val marginDb: Double, val verdict: LinkVerdict)

@Suppress("ArrayInDataClass")
data class LinkResult(
    val distanceM: Double,
    val bearingAToBDeg: Double,
    val bearingBToADeg: Double,
    val elevationAAngleDeg: Double,
    val elevationBAngleDeg: Double,
    val freeSpaceLossDb: Double,
    val itmLossDb: Double,
    /** itm + extra */
    val totalPathLossDb: Double,
    val sensitivityDbm: Double,
    val aToB: DirectionResult,
    val bToA: DirectionResult,
    val itmMode: ItmMode,
    val itmWarnings: Int,
    val lineOfSightClear: Boolean,
    val worstFresnelClearanceM: Double,
    /** clearance / first Fresnel radius at the worst point; < 0 means blocked. */
    val worstFresnelRatio: Double,
    val profile: PathProfile,
    /** Gain from the ground reflection (dB, 0 when off). */
    val groundReflectionDb: Double = 0.0,
    /** Loss from antenna directivity at end A / B (dB, 0 for omni or aimed). */
    val patternLossADb: Double = 0.0,
    val patternLossBDb: Double = 0.0,
)

/** Chart data: ground with earth bulge (relative to the ground chord), LOS line and first Fresnel zone. */
@Suppress("ArrayInDataClass")
class ProfileSeries(
    val distancesM: DoubleArray,
    val groundM: DoubleArray,
    val losM: DoubleArray,
    val fresnelUpperM: DoubleArray,
    val fresnelLowerM: DoubleArray,
)

/**
 * What can be told about a link with no terrain data. Losses are those of an open path, so the margins are the best the
 * link could have.
 */
data class BasicLink(
    val distanceM: Double,
    val bearingAToBDeg: Double,
    val bearingBToADeg: Double,
    val freeSpaceLossDb: Double,
    val aToB: DirectionResult,
    val bToA: DirectionResult,
    /** Radius of the first Fresnel zone and height of the earth bulge half way. */
    val fresnelMidRadiusM: Double,
    val bulgeMidM: Double,
)

object LinkBudget {
    /** Loss reported when ITM fails (error return code). */
    const val ITM_ERROR_LOSS_DB = 999.0

    fun freeSpaceLossDb(distanceM: Double, fMHz: Double): Double {
        if (distanceM <= 0.0) return 0.0
        return 32.44 + 20.0 * log10(distanceM / 1000.0) + 20.0 * log10(fMHz)
    }

    /**
     * Analyse a link over [profile]. Antenna heights are taken above the profile's terrain at each end (the profile is
     * authoritative for ground elevation; [LinkEnd.groundAltM] is informational). ITM loss is reciprocal.
     */
    @Suppress("LongMethod")
    fun analyze(input: LinkInput, profile: PathProfile): LinkResult {
        val a = input.a
        val b = input.b
        val dist = profile.distanceM
        val fsl = freeSpaceLossDb(dist, input.frequencyMHz)

        val itm =
            Itm.pointToPoint(
                elevationsM = profile.groundM,
                stepM = profile.stepM,
                txHeightM = a.antennaHeightM,
                rxHeightM = b.antennaHeightM,
                frequencyMHz = input.frequencyMHz,
                surfaceRefractivityNUnits = input.surfaceRefractivity,
                timePct = input.timePct,
                locationPct = input.locationPct,
                situationPct = input.situationPct,
            )
        val itmOk = itm.returnCode <= 1 && !itm.lossDb.isNaN()
        val itmLoss = if (itmOk) itm.lossDb else ITM_ERROR_LOSS_DB
        val reflection =
            if (input.groundReflection && itmOk) {
                GroundReflection.gainDb(
                    dist,
                    a.antennaHeightM,
                    b.antennaHeightM,
                    input.frequencyMHz,
                    GroundReflection.DEFAULT_COEFFICIENT,
                )
            } else {
                0.0
            }
        val total = itmLoss + input.extraLossDb - reflection
        val sens = Sensitivity.dbm(input.bandwidthKhz, input.spreadingFactor, input.noiseFigureDb)

        fun dir(tx: LinkEnd, rx: LinkEnd): DirectionResult {
            val rxP =
                tx.txPowerDbm + tx.antennaGainDbi - tx.patternLossDb - tx.feederLossDb - total + rx.antennaGainDbi -
                    rx.patternLossDb -
                    rx.feederLossDb
            val margin = rxP - sens - input.fadeMarginDb
            return DirectionResult(rxP, margin, if (itmOk) LinkVerdict.fromMargin(margin) else LinkVerdict.NO_LINK)
        }

        // Line of sight and first Fresnel zone with earth bulge.
        val g = profile.groundM
        val n = profile.intervals
        val zA = g[0] + a.antennaHeightM
        val zB = g[n] + b.antennaHeightM
        var worstClear = min(a.antennaHeightM, b.antennaHeightM)
        var worstRatio = 99.0
        var minClear = Double.MAX_VALUE
        for (i in 1 until n) {
            val d1 = profile.distanceAt(i)
            val d2 = dist - d1
            val los = profile.losHeightM(i, zA, zB)
            val clear = los - (g[i] + profile.bulgeM(i, input.kFactor))
            val r1 = fresnelRadiusM(1, d1, d2, input.frequencyMHz)
            val ratio = if (r1 > 0) clear / r1 else 99.0
            if (clear < minClear) minClear = clear
            if (ratio < worstRatio) {
                worstRatio = ratio
                worstClear = clear
            }
        }
        val clearLos = n < 2 || minClear > 0.0

        val altA = zA
        val altB = zB
        return LinkResult(
            distanceM = dist,
            bearingAToBDeg = Geodesy.bearingDeg(a.point, b.point),
            bearingBToADeg = Geodesy.bearingDeg(b.point, a.point),
            elevationAAngleDeg = Geodesy.elevationAngleDeg(altA, altB, dist, input.kFactor),
            elevationBAngleDeg = Geodesy.elevationAngleDeg(altB, altA, dist, input.kFactor),
            freeSpaceLossDb = fsl,
            itmLossDb = itmLoss,
            totalPathLossDb = total,
            sensitivityDbm = sens,
            aToB = dir(a, b),
            bToA = dir(b, a),
            itmMode = itm.mode,
            itmWarnings = itm.warnings,
            lineOfSightClear = clearLos,
            worstFresnelClearanceM = worstClear,
            worstFresnelRatio = worstRatio,
            profile = profile,
            groundReflectionDb = reflection,
            patternLossADb = a.patternLossDb,
            patternLossBDb = b.patternLossDb,
        )
    }

    /** The link with no terrain: geometry and the link budget over an open path. */
    fun withoutTerrain(input: LinkInput): BasicLink {
        val a = input.a
        val b = input.b
        val dist = Geodesy.distanceM(a.point, b.point)
        val fsl = freeSpaceLossDb(dist, input.frequencyMHz)
        val sens = Sensitivity.dbm(input.bandwidthKhz, input.spreadingFactor, input.noiseFigureDb)

        fun dir(tx: LinkEnd, rx: LinkEnd): DirectionResult {
            val rxP =
                tx.txPowerDbm + tx.antennaGainDbi - tx.patternLossDb - tx.feederLossDb - fsl - input.extraLossDb +
                    rx.antennaGainDbi - rx.patternLossDb - rx.feederLossDb
            val margin = rxP - sens - input.fadeMarginDb
            return DirectionResult(rxP, margin, LinkVerdict.fromMargin(margin))
        }
        val half = dist / 2.0
        return BasicLink(
            distanceM = dist,
            bearingAToBDeg = Geodesy.bearingDeg(a.point, b.point),
            bearingBToADeg = Geodesy.bearingDeg(b.point, a.point),
            freeSpaceLossDb = fsl,
            aToB = dir(a, b),
            bToA = dir(b, a),
            fresnelMidRadiusM = fresnelRadiusM(1, half, half, input.frequencyMHz),
            bulgeMidM = half * half / (2.0 * input.kFactor * Geodesy.EARTH_RADIUS_M),
        )
    }

    /** Series for the profile chart. */
    fun series(input: LinkInput, profile: PathProfile): ProfileSeries {
        val n = profile.intervals
        val g = profile.groundM
        val zA = g[0] + input.a.antennaHeightM
        val zB = g[n] + input.b.antennaHeightM
        val dist = profile.distanceM
        val ground = DoubleArray(n + 1)
        val los = DoubleArray(n + 1)
        val up = DoubleArray(n + 1)
        val lo = DoubleArray(n + 1)
        val d = DoubleArray(n + 1)
        for (i in 0..n) {
            d[i] = profile.distanceAt(i)
            ground[i] = g[i] + profile.bulgeM(i, input.kFactor)
            los[i] = profile.losHeightM(i, zA, zB)
            val r = fresnelRadiusM(1, d[i], dist - d[i], input.frequencyMHz)
            up[i] = los[i] + r
            lo[i] = los[i] - r
        }
        return ProfileSeries(d, ground, los, up, lo)
    }
}

/** What the terrain does to the sight between two antennas, in the order it gets worse. */
enum class SightState {
    CLEAR,
    PARTIAL,
    BLOCKED,
}

/** The share of the first Fresnel zone that should stay free. */
private const val FREE_FRESNEL_SHARE = 0.6

/** The state at one point: [clearanceM] from the ground to the line of sight, in a zone of radius [fresnelRadiusM]. */
fun sightState(clearanceM: Double, fresnelRadiusM: Double): SightState = when {
    clearanceM <= 0.0 -> SightState.BLOCKED
    clearanceM < FREE_FRESNEL_SHARE * fresnelRadiusM -> SightState.PARTIAL
    else -> SightState.CLEAR
}

/** The state of the whole link, from its tightest point. */
val LinkResult.sight: SightState
    get() =
        when {
            !lineOfSightClear -> SightState.BLOCKED
            worstFresnelRatio < FREE_FRESNEL_SHARE -> SightState.PARTIAL
            else -> SightState.CLEAR
        }
