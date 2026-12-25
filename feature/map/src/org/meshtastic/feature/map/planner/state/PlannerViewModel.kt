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
@file:Suppress(
    "ComplexCondition",
    "MagicNumber",
    "ReturnCount",
    "SwallowedException",
    "TooGenericExceptionCaught",
    "InjectDispatcher",
)

package org.meshtastic.feature.map.planner.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.binding
import dev.zacsweers.metrox.viewmodel.ViewModelKey
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.meshtastic.core.model.antenna.AntennaPatterns
import org.meshtastic.core.model.antenna.AntennaSetup
import org.meshtastic.core.model.antenna.FeederBuilder
import org.meshtastic.core.model.antenna.FeederConfig
import org.meshtastic.core.model.antenna.PatternKind
import org.meshtastic.feature.map.planner.BuildingsLayer
import org.meshtastic.feature.map.planner.CoverageLayer
import org.meshtastic.feature.map.planner.PlannerBands
import org.meshtastic.feature.map.planner.SiteCandidate
import org.meshtastic.feature.map.planner.SiteComparison
import org.meshtastic.feature.map.planner.SitePins
import org.meshtastic.feature.map.planner.data.ClutterHeights
import org.meshtastic.feature.map.planner.data.PlannerClutter
import org.meshtastic.feature.map.planner.data.PlannerClutterSource
import org.meshtastic.feature.map.planner.data.PlannerElevationException
import org.meshtastic.feature.map.planner.data.PlannerElevationFailure
import org.meshtastic.feature.map.planner.data.PlannerElevationSource
import org.meshtastic.feature.map.planner.data.PlannerWeatherSource
import org.meshtastic.feature.map.planner.export.PlannerCsv
import org.meshtastic.feature.map.planner.export.PlannerGeoJson
import org.meshtastic.feature.map.planner.export.PlannerJson
import org.meshtastic.feature.map.planner.export.PlannerKml
import org.meshtastic.feature.map.planner.export.PlannerPdf
import org.meshtastic.feature.map.planner.export.PlannerProfileImage
import org.meshtastic.feature.map.planner.export.PlannerReport
import org.meshtastic.feature.map.planner.plannerRadioFromPreset
import org.meshtastic.proto.Config.LoRaConfig.ModemPreset
import kotlin.math.max
import kotlin.math.roundToInt

/**
 * State holder of the native MT_SW Planner. Register scope: the host screen (Koin viewModel), so the state survives the
 * planner sheet being dismissed while the host stays.
 *
 * Usage: collect [uiState] and [nodesWithPosition]; call the setters; every change that affects the result triggers a
 * debounced recalculation ([DEBOUNCE_MS]). Coverage is computed on demand with [computeCoverage]. Exports are available
 * through [buildReport] and the `export*` functions.
 */
@ViewModelKey
@ContributesIntoMap(AppScope::class, binding<ViewModel>())
@Suppress("TooManyFunctions")
class PlannerViewModel(
    elevation: PlannerElevationSource,
    weather: PlannerWeatherSource,
    nodeSource: PlannerNodeSource,
    private val clutter: PlannerClutterSource,
) : ViewModel() {

    /** Replaceable in tests (e.g. to change the compute dispatcher). */
    internal var computer: PlannerComputer = PlannerComputer(elevation, weather, clutter = clutter)

    /** Debounce before a recalculation starts; tests may lower it. */
    internal var debounceMs: Long = DEBOUNCE_MS

    private val _uiState = MutableStateFlow(normalize(PlannerUiState()))

    /** The whole planner state. */
    val uiState: StateFlow<PlannerUiState> = _uiState.asStateFlow()

    private val snapshotStore = PlanSnapshotStore()

    init {
        _uiState.update { it.copy(snapshots = snapshotStore.read()) }
    }

    /** Mesh nodes that have a position (for the node pickers); [PlannerNodeOption.isOurs] marks the connected node. */
    val nodesWithPosition: StateFlow<List<PlannerNodeOption>> =
        nodeSource.nodes.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    private var computeJob: Job? = null
    private var coverageJob: Job? = null

    init {
        viewModelScope.launch {
            computer.clutterProgress.collect { p -> _uiState.update { it.copy(clutterProgress = p) } }
        }
        // Keep the measured-vs-predicted comparison fresh when node data (SNR/RSSI) changes, without a full recompute.
        viewModelScope.launch {
            nodesWithPosition.collect { nodes ->
                _uiState.update { cur ->
                    val link = cur.link
                    if (link == null) cur else cur.copy(comparison = PlannerComputer.compareMeasured(cur, link, nodes))
                }
            }
        }
    }

    // ------------------------------------------------------------------ points

    /** Selects which side the UI edits (A/B tab). Does not recalculate. */
    fun selectSide(side: PlannerSide) = mutate(recompute = false) { it.copy(selectedSide = side) }

    /** Takes position and name from mesh node [nodeNum] (ignored when the node has no position). */
    fun setPointFromNode(side: PlannerSide, nodeNum: Int) {
        val node = nodesWithPosition.value.firstOrNull { it.num == nodeNum } ?: return
        mutate { st ->
            st.withEnd(
                side,
                placed(st.end(side), PlannerPointSource.Node(nodeNum), node.lat, node.lon, node.displayName)
                    .withMastFor(st.end(side), node),
            )
        }
    }

    /** Puts the connected node on B when B is empty or holds [nodeNum], the node that is now A. */
    fun useStationAsFarEnd(nodeNum: Int) {
        val b = _uiState.value.b
        val free = !b.isComplete || b.pointSource == PlannerPointSource.Node(nodeNum)
        if (free && nodesWithPosition.value.any { it.isOurs }) useStation(PlannerSide.B)
    }

    /** Sets a point picked on the map. */
    fun setPointFromMap(side: PlannerSide, lat: Double, lon: Double) = setPoint(side, PlannerPointSource.Map, lat, lon)

    /** Sets a point typed by the user. */
    fun setPointManual(side: PlannerSide, lat: Double, lon: Double) =
        setPoint(side, PlannerPointSource.Manual, lat, lon)

    /** Uses the connected node; marks [PlannerHint.STATION_NO_POSITION] when it has no position or is not connected. */
    fun useStation(side: PlannerSide) {
        val ours = nodesWithPosition.value.firstOrNull { it.isOurs }
        if (ours == null) {
            mutate(recompute = false) { st -> st.withEnd(side, st.end(side).copy(stationUnavailable = true)) }
            return
        }
        mutate { st ->
            st.withEnd(
                side,
                placed(st.end(side), PlannerPointSource.Station, ours.lat, ours.lon, ours.displayName)
                    .withMastFor(st.end(side), ours),
            )
        }
    }

    /** Removes the point of [side] (radio parameters of the end are kept). */
    fun clearPoint(side: PlannerSide) = mutate { st ->
        st.withEnd(
            side,
            st.end(side)
                .copy(
                    pointSource = PlannerPointSource.None,
                    lat = null,
                    lon = null,
                    name = "",
                    groundAltM = null,
                    groundAltManual = false,
                    stationUnavailable = false,
                ),
        )
    }

    fun setName(side: PlannerSide, name: String) =
        mutate(recompute = false) { st -> st.withEnd(side, st.end(side).copy(name = name)) }

    /** Manual ground height (m ASL); null returns to the terrain model value. */
    fun setGroundAlt(side: PlannerSide, meters: Double?) = mutate { st ->
        val e = st.end(side)
        st.withEnd(
            side,
            if (meters == null || meters.isNaN()) {
                e.copy(groundAltManual = false, groundAltM = null)
            } else {
                e.copy(groundAltManual = true, groundAltM = meters)
            },
        )
    }

    // ------------------------------------------------------------------ end parameters

    fun setAntennaHeight(side: PlannerSide, meters: Double) =
        editEnd(side, meters) { e, v -> e.copy(antennaHeightM = v.coerceIn(0.0, 2000.0)) }

    fun setTxPowerDbm(side: PlannerSide, dbm: Double) =
        editEnd(side, dbm) { e, v -> e.copy(txPowerDbm = v.coerceIn(-10.0, 50.0)) }

    /** Transmit power in watts (stored as dBm). */
    fun setTxPowerW(side: PlannerSide, watts: Double) =
        editEnd(side, watts) { e, v -> e.copy(txPowerDbm = PlannerEnd.wattsToDbm(v).coerceIn(-10.0, 50.0)) }

    fun setAntennaGain(side: PlannerSide, dbi: Double) =
        editEnd(side, dbi) { e, v -> e.copy(antennaGainDbi = v.coerceIn(-10.0, 60.0)) }

    /** Changes the kind of antenna; its typical gain is taken, and the typed beamwidth and back suppression dropped. */
    fun setPatternKind(side: PlannerSide, kind: PatternKind) = mutate { st ->
        val e = st.end(side)
        st.withEnd(
            side,
            e.copy(
                patternKind = kind,
                antennaGainDbi = AntennaPatterns.presetGainDbi(kind, e.patternElements),
                beamwidthManualDeg = null,
                frontToBackManualDb = null,
            ),
        )
    }

    /** Number of elements of a Yagi; its typical gain follows. */
    fun setPatternElements(side: PlannerSide, count: Int) = mutate { st ->
        val e = st.end(side)
        val n = count.coerceIn(AntennaPatterns.MIN_ELEMENTS, AntennaPatterns.MAX_ELEMENTS)
        st.withEnd(
            side,
            e.copy(
                patternElements = n,
                antennaGainDbi =
                if (e.patternKind == PatternKind.YAGI) {
                    AntennaPatterns.presetGainDbi(e.patternKind, n)
                } else {
                    e.antennaGainDbi
                },
                frontToBackManualDb = null,
            ),
        )
    }

    /** Typing a direction turns off "point at the other end", so the typed value is the one that counts. */
    fun setAzimuth(side: PlannerSide, deg: Double) =
        editEnd(side, deg) { e, v -> e.copy(azimuthDeg = ((v % 360.0) + 360.0) % 360.0, aimAtOther = false) }

    fun setBuildingsOnMap(on: Boolean) = mutate { st -> st.copy(buildingsOnMap = on) }

    fun setClutterReflections(on: Boolean) = mutate { st -> st.copy(clutterReflections = on, coverage = null) }

    fun setGroundReflection(on: Boolean) = mutate { st -> st.copy(groundReflection = on, coverage = null) }

    fun setTilt(side: PlannerSide, deg: Double) =
        editEnd(side, deg) { e, v -> e.copy(tiltDeg = v.coerceIn(-MAX_TILT_DEG, MAX_TILT_DEG)) }

    fun setAimAtOther(side: PlannerSide, on: Boolean) = mutate { st ->
        st.withEnd(side, st.end(side).copy(aimAtOther = on))
    }

    fun setBeamwidth(side: PlannerSide, deg: Double) =
        editEnd(side, deg) { e, v -> e.copy(beamwidthManualDeg = v.coerceIn(5.0, 360.0)) }

    fun setFrontToBack(side: PlannerSide, db: Double) =
        editEnd(side, db) { e, v -> e.copy(frontToBackManualDb = v.coerceIn(0.0, 60.0)) }

    /** Back to the typical beamwidth and back suppression of the kind. */
    fun resetPattern(side: PlannerSide) = mutate { st ->
        st.withEnd(side, st.end(side).copy(beamwidthManualDeg = null, frontToBackManualDb = null, tiltDeg = 0.0))
    }

    /** Simple feeder loss in dB. Does not change [PlannerEnd.feederPrecise]; the value is kept when switching modes. */
    fun setFeederManualDb(side: PlannerSide, db: Double) =
        editEnd(side, db) { e, v -> e.copy(feederManualDb = v.coerceIn(0.0, 100.0)) }

    /** Switches between the manual loss (false) and the connector/cable breakdown (true). */
    fun setFeederPrecise(side: PlannerSide, precise: Boolean) = mutate { st ->
        st.withEnd(side, st.end(side).copy(feederPrecise = precise))
    }

    /** Sets the detailed feeder and switches the end to precise mode. */
    fun setFeederConfig(side: PlannerSide, config: FeederConfig) = mutate { st ->
        st.withEnd(side, st.end(side).copy(feederConfig = config, feederPrecise = true))
    }

    /** Applies a [FeederBuilder.presets] entry by id (unknown ids are ignored) and switches to precise mode. */
    fun applyFeederPreset(side: PlannerSide, presetId: String) {
        val preset = FeederBuilder.presets.firstOrNull { it.id == presetId } ?: return
        setFeederConfig(side, preset.config)
    }

    /** Resizes the feeder to [connectorCount] connectors (see [FeederBuilder.resize]) and switches to precise mode. */
    fun resizeFeederConnectors(side: PlannerSide, connectorCount: Int) = mutate { st ->
        val e = st.end(side)
        st.withEnd(
            side,
            e.copy(feederConfig = FeederBuilder.resize(e.feederConfig, connectorCount), feederPrecise = true),
        )
    }

    /**
     * Takes power, gain and the whole feed line of an antenna saved in the calculator (the antenna height is not
     * touched).
     */
    fun applyAntennaSetup(side: PlannerSide, setup: AntennaSetup) = mutate { st ->
        st.withEnd(
            side,
            st.end(side)
                .copy(
                    txPowerDbm = setup.txDbm.coerceIn(-10.0, 50.0),
                    antennaGainDbi = setup.gainDbi.coerceIn(-10.0, 60.0),
                    patternKind = PatternKind.of(setup.input.type),
                    patternElements =
                    setup.input.elements.coerceIn(AntennaPatterns.MIN_ELEMENTS, AntennaPatterns.MAX_ELEMENTS),
                    beamwidthManualDeg = null,
                    frontToBackManualDb = null,
                    feederConfig = setup.feeder,
                    feederPrecise = true,
                ),
        )
    }

    /** Copies power, gain, height and the whole feeder (manual and precise) from A to B. Points are untouched. */
    fun copyAToB() = mutate { st ->
        val a = st.a
        st.copy(
            b =
            st.b.copy(
                txPowerDbm = a.txPowerDbm,
                antennaGainDbi = a.antennaGainDbi,
                patternKind = a.patternKind,
                patternElements = a.patternElements,
                azimuthDeg = a.azimuthDeg,
                tiltDeg = a.tiltDeg,
                aimAtOther = a.aimAtOther,
                beamwidthManualDeg = a.beamwidthManualDeg,
                frontToBackManualDb = a.frontToBackManualDb,
                antennaHeightM = a.antennaHeightM,
                feederManualDb = a.feederManualDb,
                feederPrecise = a.feederPrecise,
                feederConfig = a.feederConfig,
            ),
        )
    }

    /** Exchanges the two ends completely. */
    fun swapAB() = mutate { st -> st.copy(a = st.b, b = st.a, coverageSide = st.coverageSide.other, coverage = null) }

    // ------------------------------------------------------------------ radio

    /** Sets the frequency (20..20000 MHz); the band selection follows. */
    fun setFrequency(mHz: Double) {
        if (mHz.isNaN()) return
        mutate { st ->
            val f = PlannerBands.clampMHz(mHz)
            withBandRadio(st.copy(frequencyMHz = f, bandId = PlannerBands.idFor(f)), st.bandId)
        }
    }

    /** Picks a band: the frequency jumps to its centre, except for the free band which keeps the frequency. */
    fun setBand(bandId: String) {
        val band = PlannerBands.byId(bandId) ?: return
        mutate { st ->
            if (band.id == PlannerBands.FREE_ID) {
                st.copy(bandId = band.id)
            } else {
                // The band decides the effective bandwidth (2.4 GHz is wide LoRa), then the default frequency.
                val moved = withBandRadio(st.copy(bandId = band.id), st.bandId)
                moved.copy(frequencyMHz = PlannerBands.defaultFrequencyMHz(band.id, moved.bandwidthKhz))
            }
        }
    }

    /** Takes bandwidth and spreading factor from an app modem preset. */
    fun setRadioFromPreset(preset: ModemPreset?) {
        val base = plannerRadioFromPreset(preset)
        mutate { st ->
            val radio = base.copy(bandwidthKhz = base.bandwidthKhz * PlannerBands.bandwidthScale(st.bandId))
            // A frequency still sitting on the previous preset's default follows the new preset.
            val followsDefault =
                kotlin.math.abs(st.frequencyMHz - PlannerBands.defaultFrequencyMHz(st.bandId, st.bandwidthKhz)) < 1.0e-6
            st.copy(
                bandwidthKhz = radio.bandwidthKhz,
                spreadingFactor = radio.spreadingFactor,
                modemPreset = preset,
                radioOverride = false,
                frequencyMHz =
                if (followsDefault && st.bandId != PlannerBands.FREE_ID) {
                    PlannerBands.defaultFrequencyMHz(st.bandId, radio.bandwidthKhz)
                } else {
                    st.frequencyMHz
                },
            )
        }
    }

    /**
     * Keeps the preset's bandwidth in step with the band: entering or leaving 2.4 GHz rescales it (wide LoRa x3.25). A
     * hand-typed bandwidth ([PlannerUiState.radioOverride]) is left alone.
     */
    private fun withBandRadio(st: PlannerUiState, previousBandId: String): PlannerUiState {
        val preset = st.modemPreset
        if (st.radioOverride || preset == null || st.bandId == previousBandId) return st
        val base = plannerRadioFromPreset(preset)
        return st.copy(bandwidthKhz = base.bandwidthKhz * PlannerBands.bandwidthScale(st.bandId))
    }

    /** Manual bandwidth in kHz (sets [PlannerUiState.radioOverride]). */
    fun setBandwidthKhz(khz: Double) {
        if (khz.isNaN() || khz <= 0.0) return
        mutate { st -> st.copy(bandwidthKhz = khz.coerceIn(1.0, 2000.0), modemPreset = null, radioOverride = true) }
    }

    /** Manual spreading factor 5..12 (sets [PlannerUiState.radioOverride]). */
    fun setSpreadingFactor(sf: Int) = mutate { st ->
        st.copy(spreadingFactor = sf.coerceIn(5, 12), modemPreset = null, radioOverride = true)
    }

    fun setNoiseFigure(db: Double) {
        if (db.isNaN()) return
        mutate { st -> st.copy(noiseFigureDb = db.coerceIn(0.0, 30.0)) }
    }

    // ------------------------------------------------------------------ environment

    /** Turns the Open-Meteo input on/off. Off means standard atmosphere (k = 4/3, N0 = 301). */
    fun setUseWeather(on: Boolean) = mutate { st ->
        st.copy(
            useWeather = on,
            weather = if (on) st.weather else PlannerWeatherStatus.Idle,
            kFactor = if (on) st.kFactor else PlannerUiState.DEFAULT_K,
            surfaceRefractivity = if (on) st.surfaceRefractivity else PlannerUiState.DEFAULT_N0,
        )
    }

    /** Forces a new weather download and recalculates immediately. */
    fun refreshWeather() {
        computer.invalidateWeather()
        scheduleRecompute(immediate = true)
    }

    /** Manual extra loss in dB; the clutter preset becomes CUSTOM unless it already has this value. */
    fun setExtraLossDb(db: Double) {
        if (db.isNaN()) return
        mutate { st ->
            val v = db.coerceIn(0.0, 100.0)
            val keep = st.clutterPreset != PlannerClutterPreset.CUSTOM && st.clutterPreset.extraDb == v
            st.copy(extraLossDb = v, clutterPreset = if (keep) st.clutterPreset else PlannerClutterPreset.CUSTOM)
        }
    }

    /** Applies a clutter preset's extra loss; CUSTOM only marks the loss as hand-typed. */
    fun setClutterPreset(preset: PlannerClutterPreset) = mutate { st ->
        if (preset == PlannerClutterPreset.CUSTOM) {
            st.copy(clutterPreset = preset)
        } else {
            st.copy(clutterPreset = preset, extraLossDb = preset.extraDb)
        }
    }

    /** Switches the real buildings / forests (OpenStreetMap) on or off; off keeps the preset behaviour. */
    fun setPreciseTerrain(on: Boolean) = mutate { it.copy(preciseTerrain = on, clutter = PlannerClutterStatus.Idle) }

    fun setClutterRadius(km: Double) {
        if (km.isNaN()) return
        mutate {
            it.copy(
                clutterRadiusKm = km.coerceIn(1.0, PlannerClutter.MAX_AREA_RADIUS_KM),
                clutter = PlannerClutterStatus.Idle,
            )
        }
    }

    fun setForestHeight(m: Double) {
        if (m.isNaN()) return
        mutate { it.copy(forestHeightM = m.coerceIn(0.0, ClutterHeights.MAX_HEIGHT_M)) }
    }

    fun setBuildingHeight(m: Double) {
        if (m.isNaN()) return
        mutate { it.copy(buildingHeightM = m.coerceIn(0.0, ClutterHeights.MAX_HEIGHT_M)) }
    }

    // ------------------------------------------------------------------ computing

    /** Recalculates now (no debounce). Normally not needed: every setter schedules a debounced recalculation. */
    fun recompute() = scheduleRecompute(immediate = true)

    // ------------------------------------------------------------------ coverage

    fun setCoverageSide(side: PlannerSide) = mutate(recompute = false) { it.copy(coverageSide = side) }

    fun setCoverageMaxRangeKm(km: Double) {
        if (km.isNaN()) return
        mutate(recompute = false) { it.copy(coverageMaxRangeKm = km.coerceIn(1.0, 300.0)) }
    }

    fun setCoverageOpacity(value: Double) =
        mutate(recompute = false) { it.copy(coverageOpacity = value.coerceIn(0.15, 1.0)) }

    fun setCoverageRadials(count: Int) = mutate(recompute = false) { it.copy(coverageRadials = count.coerceIn(8, 360)) }

    fun setCoverageRxHeightM(meters: Double) {
        if (meters.isNaN()) return
        mutate(recompute = false) { it.copy(coverageRxHeightM = meters.coerceIn(0.0, 100.0)) }
    }

    fun setCoverageRxGainDbi(dbi: Double) {
        if (dbi.isNaN()) return
        mutate(recompute = false) { it.copy(coverageRxGainDbi = dbi.coerceIn(-10.0, 30.0)) }
    }

    /**
     * Starts the coverage calculation for [PlannerUiState.coverageSide] (progress in
     * [PlannerUiState.coverageProgress]).
     */
    fun computeCoverage() {
        val snapshot = _uiState.value
        if (!snapshot.end(snapshot.coverageSide).isComplete) {
            _uiState.update { it.copy(coverageError = PlannerError.COVERAGE_NEEDS_POINT) }
            return
        }
        coverageJob?.cancel()
        _uiState.update { it.copy(coverageComputing = true, coverageProgress = 0f, coverageError = null) }
        coverageJob = viewModelScope.launch {
            try {
                val result =
                    computer.computeCoverage(
                        snapshot,
                        onClutterFailure = { f, d ->
                            _uiState.update { it.copy(clutter = PlannerClutterStatus.Failed(f, d)) }
                        },
                    ) { p ->
                        _uiState.update { it.copy(coverageProgress = p) }
                    }
                _uiState.update { it.copy(coverage = result, coverageComputing = false, coverageProgress = 1f) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: PlannerElevationException) {
                val err =
                    if (e.failure == PlannerElevationFailure.NETWORK) {
                        PlannerError.ELEVATION_OFFLINE
                    } else {
                        PlannerError.ELEVATION_DECODE
                    }
                _uiState.update { it.copy(coverageComputing = false, coverageError = err) }
            } catch (e: Exception) {
                _uiState.update { it.copy(coverageComputing = false, coverageError = PlannerError.COMPUTE_FAILED) }
            } catch (e: Throwable) { // out of memory is not an Exception
                _uiState.update { it.copy(coverageComputing = false, coverageError = PlannerError.COMPUTE_FAILED) }
            }
        }
    }

    private var siteJob: Job? = null

    fun setSiteCount(count: Int) {
        SitePins.shown.value = emptyList()
        _uiState.update { it.copy(siteCount = count, sites = emptyList()) }
    }

    /** Takes the pins off the map together with the list of places. */
    fun clearSites() {
        siteJob?.cancel()
        SitePins.shown.value = emptyList()
        _uiState.update { it.copy(sites = emptyList(), siteProgress = null) }
    }

    private var compareJob: Job? = null

    /** Compares the links to the nodes around from place number [number] with those from the starting point. */
    fun compareSite(number: Int, site: SiteCandidate) {
        val snapshot = _uiState.value
        val start = snapshot.siteCenter ?: return
        compareJob?.cancel()
        _uiState.update { it.copy(comparing = true, siteComparison = null) }
        compareJob = viewModelScope.launch {
            try {
                val links = computer.compareSite(snapshot, site.point, start, nodesWithPosition.value)
                Logger.i { "Planner: compared ${links.size} links for a place" }
                _uiState.update { it.copy(comparing = false, siteComparison = SiteComparison(number, links)) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Throwable) { // out of memory is not an Exception
                Logger.w { "Planner: the comparison failed: ${e::class.simpleName}" }
                _uiState.update { it.copy(comparing = false, coverageError = PlannerError.COMPUTE_FAILED) }
            }
        }
    }

    fun closeComparison() {
        compareJob?.cancel()
        _uiState.update { it.copy(comparing = false, siteComparison = null) }
    }

    /** Puts the station in [site] and draws its coverage, keeping the list of places and their pins. */
    fun showSiteCoverage(site: SiteCandidate) {
        val kept = _uiState.value.sites
        setPointFromMap(_uiState.value.coverageSide, site.point.lat, site.point.lon)
        _uiState.update { it.copy(sites = kept) }
        computeCoverage()
    }

    fun setSiteRadiusKm(km: Double) {
        if (!km.isNaN()) {
            SitePins.shown.value = emptyList()
            _uiState.update { it.copy(siteRadiusKm = km.coerceIn(0.1, 20.0), sites = emptyList()) }
        }
    }

    /** Looks for better places around the point of the coverage side. */
    fun findBestSites(forNode: Int? = null) {
        SitePins.owner.value = forNode
        val snapshot = _uiState.value
        if (!snapshot.end(snapshot.coverageSide).isComplete) {
            _uiState.update { it.copy(coverageError = PlannerError.COVERAGE_NEEDS_POINT) }
            return
        }
        siteJob?.cancel()
        _uiState.update {
            it.copy(
                siteProgress = 0f,
                sites = emptyList(),
                coverageError = null,
                siteCenter = snapshot.end(snapshot.coverageSide).point,
                comparison = null,
            )
        }
        Logger.i { "Planner: looking for the best place within ${snapshot.siteRadiusKm} km" }
        siteJob = viewModelScope.launch {
            try {
                val sites = computer.findBestSites(snapshot) { p -> _uiState.update { it.copy(siteProgress = p) } }
                Logger.i { "Planner: ${sites.size} places found" }
                _uiState.update { it.copy(sites = sites, siteProgress = null) }
                SitePins.shown.value = sites
            } catch (e: CancellationException) {
                throw e
            } catch (e: PlannerElevationException) {
                Logger.w { "Planner: no terrain data for the place search: ${e.failure}" }
                val err =
                    if (e.failure == PlannerElevationFailure.NETWORK) {
                        PlannerError.ELEVATION_OFFLINE
                    } else {
                        PlannerError.ELEVATION_DECODE
                    }
                _uiState.update { it.copy(siteProgress = null, coverageError = err) }
            } catch (e: Throwable) { // out of memory is not an Exception
                Logger.w { "Planner: the place search failed: ${e::class.simpleName}" }
                _uiState.update { it.copy(siteProgress = null, coverageError = PlannerError.COMPUTE_FAILED) }
            }
        }
    }

    /** Looks around where the connected node is now. */
    fun findBestSitesAroundStation() {
        setCoverageSide(PlannerSide.A)
        useStation(PlannerSide.A)
        if (!_uiState.value.a.stationUnavailable) findBestSites()
    }

    fun cancelSiteSearch() {
        siteJob?.cancel()
        _uiState.update { it.copy(siteProgress = null) }
    }

    /** Cancels a running coverage calculation and drops the result. */
    fun clearCoverage() {
        coverageJob?.cancel()
        coverageJob = null
        _uiState.update {
            it.copy(coverage = null, coverageComputing = false, coverageProgress = 0f, coverageError = null)
        }
    }

    /** Back to defaults (keeps nothing). */
    fun reset() {
        siteJob?.cancel()
        SitePins.shown.value = emptyList()
        computeJob?.cancel()
        coverageJob?.cancel()
        siteJob?.cancel()
        _uiState.value = normalize(PlannerUiState())
    }

    // ------------------------------------------------------------------ export

    /** The export model for the current state; [strings] carries all texts. */
    fun buildReport(strings: PlannerReportStrings = PlannerReportStrings()): PlannerReport =
        PlannerReportBuilder.build(_uiState.value, strings)

    suspend fun exportPdf(strings: PlannerReportStrings): ByteArray {
        val report = buildReport(strings)
        return withContext(Dispatchers.Default) { PlannerPdf.render(report) }
    }

    /** `label;value` rows of all report sections. */
    suspend fun exportCsvSummary(strings: PlannerReportStrings): String {
        val report = buildReport(strings)
        return withContext(Dispatchers.Default) { PlannerCsv.summary(report) }
    }

    /** Terrain profile samples (distance, ground, LOS, Fresnel). Header only when there is no profile yet. */
    suspend fun exportCsvProfile(strings: PlannerReportStrings): String {
        val report = buildReport(strings)
        return withContext(Dispatchers.Default) { PlannerCsv.profile(report) }
    }

    suspend fun exportKml(strings: PlannerReportStrings): String {
        val report = buildReport(strings)
        return withContext(Dispatchers.Default) { PlannerKml.render(report) }
    }

    /** Everything of the report as plain data (sections, profile columns, points, coverage cells). */
    suspend fun exportJson(strings: PlannerReportStrings): String {
        val report = buildReport(strings)
        return withContext(Dispatchers.Default) { PlannerJson.render(report) }
    }

    suspend fun exportGeoJson(strings: PlannerReportStrings): String {
        val report = buildReport(strings)
        return withContext(Dispatchers.Default) { PlannerGeoJson.render(report) }
    }

    /** Map-layer GeoJSON (filled sectors, heat-map look) of the calculated coverage, or null when there is none. */
    suspend fun coverageLayerGeoJson(name: String): String? {
        val coverage = uiState.value.coverage ?: return null
        return withContext(Dispatchers.Default) { CoverageLayer.render(coverage, name, uiState.value.coverageOpacity) }
    }

    /**
     * Map-layer GeoJSON of the plan's buildings, when the option is on: for a link the buildings along the route (those
     * that reach into the line of sight apart), for a coverage the buildings within its range (only the tall ones from
     * 15 km). The flag tells a link layer (true) from a coverage layer (false).
     */
    @Suppress("TooGenericExceptionCaught")
    suspend fun buildingsLayers(): List<Pair<Boolean, String>> {
        val st = uiState.value
        if (!st.buildingsOnMap) return emptyList()
        val out = ArrayList<Pair<Boolean, String>>()
        val link = st.link
        val a = st.a.point
        val b = st.b.point
        if (link != null && a != null && b != null) {
            try {
                val polygons = clutter.forLink(a, b).polygons
                val zA = (st.a.groundAltM ?: link.profile.groundM.first()) + st.a.antennaHeightM
                val zB = (st.b.groundAltM ?: link.profile.groundM.last()) + st.b.antennaHeightM
                val json =
                    withContext(Dispatchers.Default) {
                        val found = BuildingsLayer.classify(polygons, a, b, zA, zB, link.profile, st.clutterHeights)
                        if (found.isEmpty()) null else BuildingsLayer.renderLink(found)
                    }
                if (json != null) out += true to json
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // No buildings for the route: the plan itself is still shown.
            }
        }
        val coverage = st.coverage
        if (coverage != null) {
            try {
                val radiusKm = (coverage.ringsM.lastOrNull() ?: 0.0) / METERS_PER_KM
                val polygons =
                    clutter.buildingsForArea(coverage.center, radiusKm, tallOnly = radiusKm > TALL_ONLY_KM).polygons
                if (polygons.isNotEmpty()) {
                    out += false to withContext(Dispatchers.Default) { BuildingsLayer.renderBackdrop(polygons) }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // Same: without buildings the coverage is still shown.
            }
        }
        return out
    }

    /** Remembers the current link result next to the earlier ones (the last [MAX_SNAPSHOTS] are kept). */
    fun saveSnapshot() {
        val st = _uiState.value
        val link = st.link ?: return
        val number = (st.snapshots.maxOfOrNull { it.label.removePrefix(SNAPSHOT_PREFIX).toIntOrNull() ?: 0 } ?: 0) + 1
        val shot =
            PlanSnapshot(
                label = SNAPSHOT_PREFIX + number,
                distanceM = link.distanceM,
                marginAToBDb = link.aToB.marginDb,
                marginBToADb = link.bToA.marginDb,
                spreadingFactor = st.spreadingFactor,
                frequencyMHz = st.frequencyMHz,
                heightAM = st.a.antennaHeightM,
                heightBM = st.b.antennaHeightM,
            )
        _uiState.update { it.copy(snapshots = (it.snapshots + shot).takeLast(MAX_SNAPSHOTS)) }
        snapshotStore.write(_uiState.value.snapshots)
    }

    fun clearSnapshots() {
        _uiState.update { it.copy(snapshots = emptyList()) }
        snapshotStore.write(emptyList())
    }

    /**
     * The ground reflection as a map layer: the two legs of the reflected ray (A to the reflection point, and on to B)
     * and the point itself, placed by the flat-ground two-ray geometry (closer to the lower antenna). Null when the
     * reflection is off or there is no link yet.
     */
    fun reflectionLayer(): String? {
        val st = uiState.value
        val link = st.link ?: return null
        val a = st.a.point ?: return null
        val b = st.b.point ?: return null
        if (!st.groundReflection) return null
        val hA = max(st.a.antennaHeightM, MIN_ANTENNA_M)
        val hB = max(st.b.antennaHeightM, MIN_ANTENNA_M)
        val t = hA / (hA + hB)
        val lat = a.lat + (b.lat - a.lat) * t
        val lon = a.lon + (b.lon - a.lon) * t
        val gain = link.groundReflectionDb
        val label = "${(gain * TENTH).roundToInt() / TENTH} dB"
        fun line(lat1: Double, lon1: Double, lat2: Double, lon2: Double) =
            "{\"type\":\"Feature\",\"properties\":{\"stroke\":\"#8e24aa\",\"stroke-width\":2," +
                "\"stroke-opacity\":0.9},\"geometry\":{\"type\":\"LineString\",\"coordinates\":" +
                "[[$lon1,$lat1],[$lon2,$lat2]]}}"
        val point =
            "{\"type\":\"Feature\",\"properties\":{\"marker-color\":\"#8e24aa\",\"title\":\"$label\"}," +
                "\"geometry\":{\"type\":\"Point\",\"coordinates\":[$lon,$lat]}}"
        return "{\"type\":\"FeatureCollection\",\"features\":[${line(a.lat, a.lon, lat, lon)}," +
            "${line(lat, lon, b.lat, b.lon)},$point]}"
    }

    /** PNG of the terrain profile chart, or null when no profile has been calculated. */
    suspend fun exportPng(strings: PlannerReportStrings): ByteArray? {
        val report = buildReport(strings)
        val profile = report.profile ?: return null
        return withContext(Dispatchers.Default) { PlannerProfileImage.render(profile) }
    }

    // ------------------------------------------------------------------ internals

    private fun setPoint(side: PlannerSide, source: PlannerPointSource, lat: Double, lon: Double) {
        if (lat.isNaN() || lon.isNaN() || lat < -90.0 || lat > 90.0 || lon < -180.0 || lon > 180.0) return
        mutate { st ->
            val e = st.end(side)
            val keepName =
                e.pointSource is PlannerPointSource.Map ||
                    e.pointSource is PlannerPointSource.Manual ||
                    e.pointSource is PlannerPointSource.None
            st.withEnd(side, placed(e, source, lat, lon, if (keepName) e.name else ""))
        }
    }

    private fun placed(e: PlannerEnd, source: PlannerPointSource, lat: Double, lon: Double, name: String): PlannerEnd =
        e.copy(
            pointSource = source,
            lat = lat,
            lon = lon,
            name = name,
            groundAltM = null,
            groundAltManual = false,
            stationUnavailable = false,
        )

    /**
     * A node reports no antenna height, so a router or a base is taken to stand on a mast and any other node low. Only
     * a height nobody changed is replaced, and only when the end moves to another point.
     */
    private fun PlannerEnd.withMastFor(before: PlannerEnd, node: PlannerNodeOption): PlannerEnd {
        val untouched =
            before.antennaHeightM == PlannerEnd.DEFAULT_HEIGHT_M || before.antennaHeightM == PlannerEnd.MAST_HEIGHT_M
        if (!untouched || (before.lat == node.lat && before.lon == node.lon)) return this
        val height = if (node.isInfrastructure) PlannerEnd.MAST_HEIGHT_M else PlannerEnd.DEFAULT_HEIGHT_M
        return copy(antennaHeightM = height)
    }

    private fun editEnd(side: PlannerSide, value: Double, f: (PlannerEnd, Double) -> PlannerEnd) {
        if (value.isNaN()) return
        mutate { st -> st.withEnd(side, f(st.end(side), value)) }
    }

    private fun mutate(recompute: Boolean = true, f: (PlannerUiState) -> PlannerUiState) {
        val before = _uiState.value.let { it.end(it.coverageSide).point }
        _uiState.update { normalize(f(it)) }
        // Places found around another point, or a search still running there, no longer apply.
        if (_uiState.value.let { it.end(it.coverageSide).point } != before) {
            siteJob?.cancel()
            _uiState.update { it.copy(sites = emptyList(), siteProgress = null) }
            SitePins.shown.value = emptyList()
        }
        if (recompute) scheduleRecompute()
    }

    private fun scheduleRecompute(immediate: Boolean = false) {
        computeJob?.cancel()
        computeJob = viewModelScope.launch {
            if (!immediate && debounceMs > 0) delay(debounceMs)
            runCompute()
        }
    }

    private suspend fun runCompute() {
        val snapshot = _uiState.value
        if (snapshot.isLinkReady) {
            _uiState.update {
                it.copy(
                    computing = true,
                    weather = if (it.useWeather) PlannerWeatherStatus.Loading else PlannerWeatherStatus.Idle,
                    clutter = if (it.preciseTerrain) PlannerClutterStatus.Loading else PlannerClutterStatus.Idle,
                )
            }
        } else {
            _uiState.update { it.copy(computing = false) }
        }
        val res = computer.compute(snapshot, nodesWithPosition.value)
        _uiState.update { cur ->
            normalize(
                cur.copy(
                    a = applyGround(cur.a, snapshot.a, res.groundAltA),
                    b = applyGround(cur.b, snapshot.b, res.groundAltB),
                    link = res.link,
                    series = res.series,
                    comparison = res.comparison,
                    error = res.error,
                    weather = if (cur.useWeather) res.weather else PlannerWeatherStatus.Idle,
                    clutter = if (cur.preciseTerrain) res.clutter else PlannerClutterStatus.Idle,
                    kFactor = res.kFactor,
                    surfaceRefractivity = res.surfaceRefractivity,
                    atmosphericLossDb = res.atmosphericLossDb,
                    computing = false,
                ),
            )
        }
    }

    /** Stores the terrain-model ground height unless the user typed one or the point changed meanwhile. */
    private fun applyGround(current: PlannerEnd, computedFor: PlannerEnd, auto: Double?): PlannerEnd {
        if (current.groundAltManual || auto == null) return current
        if (current.lat != computedFor.lat || current.lon != computedFor.lon) return current
        return current.copy(groundAltM = auto)
    }

    companion object {
        private const val METERS_PER_KM = 1000.0
        private const val MAX_SNAPSHOTS = 12
        private const val SNAPSHOT_PREFIX = "#"
        private const val MIN_ANTENNA_M = 0.5
        private const val TENTH = 10.0

        /** From this range of a coverage only the tall buildings are drawn as its backdrop. */
        private const val TALL_ONLY_KM = 15.0

        const val DEBOUNCE_MS = 300L

        /** Derived fields: feeder loss at the current frequency, per side hints. */
        internal fun normalize(s: PlannerUiState): PlannerUiState {
            val a = s.a.copy(feederResult = FeederBuilder.compute(s.a.feederConfig, s.frequencyMHz))
            val b = s.b.copy(feederResult = FeederBuilder.compute(s.b.feederConfig, s.frequencyMHz))
            return s.copy(
                a = a,
                b = b,
                hintsBySide = mapOf(PlannerSide.A to hintsOf(a), PlannerSide.B to hintsOf(b)),
            )
        }

        private fun hintsOf(e: PlannerEnd): List<PlannerHint> {
            val out = ArrayList<PlannerHint>()
            if (!e.isComplete) out.add(PlannerHint.POINT_MISSING)
            if (e.stationUnavailable) out.add(PlannerHint.STATION_NO_POSITION)
            return out
        }
    }
}

private const val MAX_TILT_DEG = 60.0
