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
    "LongMethod",
    "MagicNumber",
    "MutableStateAutoboxing",
    "ParameterNaming",
    "ReturnCount",
    "TooManyFunctions",
    "UnnecessaryLaunchedEffect",
)

package org.meshtastic.feature.map.horizon

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.NonRestartableComposable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.ImageShader
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import co.touchlab.kermit.Logger
import dev.zacsweers.metrox.viewmodel.metroViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.emptyFlow
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.common.util.isDesktopPlatform
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.close
import org.meshtastic.core.resources.latitude
import org.meshtastic.core.resources.longitude
import org.meshtastic.core.resources.mesh_hud_cardinal_east
import org.meshtastic.core.resources.mesh_hud_cardinal_north
import org.meshtastic.core.resources.mesh_hud_cardinal_south
import org.meshtastic.core.resources.mesh_hud_cardinal_west
import org.meshtastic.core.resources.navigate_back
import org.meshtastic.core.resources.retry
import org.meshtastic.core.resources.terrain_horizon_antenna
import org.meshtastic.core.resources.terrain_horizon_antenna_auto
import org.meshtastic.core.resources.terrain_horizon_apply
import org.meshtastic.core.resources.terrain_horizon_buildings
import org.meshtastic.core.resources.terrain_horizon_buildings_age
import org.meshtastic.core.resources.terrain_horizon_buildings_age_days
import org.meshtastic.core.resources.terrain_horizon_buildings_clear
import org.meshtastic.core.resources.terrain_horizon_buildings_hint
import org.meshtastic.core.resources.terrain_horizon_buildings_none_here
import org.meshtastic.core.resources.terrain_horizon_buildings_range
import org.meshtastic.core.resources.terrain_horizon_buildings_save
import org.meshtastic.core.resources.terrain_horizon_buildings_saved
import org.meshtastic.core.resources.terrain_horizon_buildings_saving
import org.meshtastic.core.resources.terrain_horizon_buildings_update
import org.meshtastic.core.resources.terrain_horizon_camera
import org.meshtastic.core.resources.terrain_horizon_compass
import org.meshtastic.core.resources.terrain_horizon_crest
import org.meshtastic.core.resources.terrain_horizon_favorites
import org.meshtastic.core.resources.terrain_horizon_fov
import org.meshtastic.core.resources.terrain_horizon_from
import org.meshtastic.core.resources.terrain_horizon_hint
import org.meshtastic.core.resources.terrain_horizon_in_sight
import org.meshtastic.core.resources.terrain_horizon_info_body
import org.meshtastic.core.resources.terrain_horizon_info_title
import org.meshtastic.core.resources.terrain_horizon_labels
import org.meshtastic.core.resources.terrain_horizon_loading
import org.meshtastic.core.resources.terrain_horizon_move
import org.meshtastic.core.resources.terrain_horizon_move_back
import org.meshtastic.core.resources.terrain_horizon_move_hint
import org.meshtastic.core.resources.terrain_horizon_network
import org.meshtastic.core.resources.terrain_horizon_no_position
import org.meshtastic.core.resources.terrain_horizon_node_range
import org.meshtastic.core.resources.terrain_horizon_none
import org.meshtastic.core.resources.terrain_horizon_observer_computer
import org.meshtastic.core.resources.terrain_horizon_observer_my_node
import org.meshtastic.core.resources.terrain_horizon_observer_node
import org.meshtastic.core.resources.terrain_horizon_observer_phone
import org.meshtastic.core.resources.terrain_horizon_observer_point
import org.meshtastic.core.resources.terrain_horizon_observer_title
import org.meshtastic.core.resources.terrain_horizon_offline
import org.meshtastic.core.resources.terrain_horizon_offline_hint
import org.meshtastic.core.resources.terrain_horizon_only_visible
import org.meshtastic.core.resources.terrain_horizon_options
import org.meshtastic.core.resources.terrain_horizon_precision
import org.meshtastic.core.resources.terrain_horizon_quality
import org.meshtastic.core.resources.terrain_horizon_quality_auto
import org.meshtastic.core.resources.terrain_horizon_quality_best
import org.meshtastic.core.resources.terrain_horizon_quality_good
import org.meshtastic.core.resources.terrain_horizon_quality_lowered
import org.meshtastic.core.resources.terrain_horizon_quality_very_good
import org.meshtastic.core.resources.terrain_horizon_range
import org.meshtastic.core.resources.terrain_horizon_refraction
import org.meshtastic.core.resources.terrain_horizon_save
import org.meshtastic.core.resources.terrain_horizon_save_clear
import org.meshtastic.core.resources.terrain_horizon_save_failed
import org.meshtastic.core.resources.terrain_horizon_save_range
import org.meshtastic.core.resources.terrain_horizon_saved
import org.meshtastic.core.resources.terrain_horizon_saving
import org.meshtastic.core.resources.terrain_horizon_target_antenna
import org.meshtastic.core.resources.terrain_horizon_texture
import org.meshtastic.core.resources.terrain_horizon_texture_off
import org.meshtastic.core.resources.terrain_horizon_texture_on
import org.meshtastic.core.resources.terrain_horizon_title
import org.meshtastic.core.resources.terrain_horizon_update
import org.meshtastic.core.ui.component.AlertDialog
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.ButtonRow
import org.meshtastic.core.ui.component.GlassChoiceChip
import org.meshtastic.core.ui.component.IndeterminateProgressLine
import org.meshtastic.core.ui.component.InfoWindow
import org.meshtastic.core.ui.component.InputFieldShape
import org.meshtastic.core.ui.component.ProgressLine
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.RadioButton
import org.meshtastic.core.ui.component.ScrollbarLazyColumn
import org.meshtastic.core.ui.component.SidedRow
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.component.Switch
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.component.buttonsOnLeft
import org.meshtastic.core.ui.component.inputFieldColors
import org.meshtastic.core.ui.component.nodeChipFillColors
import org.meshtastic.core.ui.component.nodeChipTextColor
import org.meshtastic.core.ui.component.rememberNodeChipStyle
import org.meshtastic.core.ui.component.rememberViewStyle
import org.meshtastic.core.ui.component.sharedDataDelete
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.icon.ArrowBack
import org.meshtastic.core.ui.icon.Close
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.Info
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.PhotoCamera
import org.meshtastic.core.ui.icon.Settings
import org.meshtastic.core.ui.util.HorizonMapNode
import org.meshtastic.core.ui.util.LocalHorizonPickMapProvider
import org.meshtastic.core.ui.util.LocalTvMode
import org.meshtastic.feature.map.di.FeatureMapCommonMainMtswAccessors
import org.meshtastic.feature.map.planner.Geodesy
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt
import kotlin.math.tan
import kotlin.time.Clock
import kotlin.time.TimeSource
import androidx.compose.ui.graphics.Canvas as GraphicsCanvas

private val Visible = Color(0xFF66BB6A)
private val Hidden = Color(0xFFEF5350)
private val BandShares = listOf(0.5f, 0.38f, 0.26f, 0.15f)
private val BuildingColor = Color(0xFF9AA5B1)

// MT_SW: glass look of the buildings (wall gradient, outline, sheen on the roof).

/** How far one press of a remote arrow turns the view. */
private const val REMOTE_TURN_DEG = 15

private const val BUILDING_GLASS_TOP = 0.22f
private const val BUILDING_GLASS_FOOT = 0.18f
private const val BUILDING_GLASS_RIM_ALPHA = 0.45f
private const val BUILDING_GLASS_RIM_PX = 1f
private const val BUILDING_GLASS_SHEEN_ALPHA = 0.18f
private const val BUILDING_BAND_BOOST = 0.2f

/** The vertical scale may be at most this many times the horizontal one, so mountains look like mountains. */
private const val MAX_VERTICAL_STRETCH = 4.5

/** How much taller than wide (against true proportions) a building may be drawn. */
private const val BUILDING_MAX_STRETCH = 2f
private const val BUILDING_SHADE_STEP = 0.05f
private const val BUILDING_SHADE_VARIANTS = 5
private const val BUILDING_SHADE_PRIME = 7
private const val ROOF_LIGHTEN = 0.28f
private const val WALL_DARKEN = 0.3f
private const val MIN_BUILDING_WIDTH_PX = 1.5f
private const val EDGE_DARKEN = 0.5f
private const val ROOF_DARKEN = 0.18f
private const val ROOF_STRIP_PX = 3f
private const val EDGE_WIDTH_PX = 1.5f
private const val CREST_TAP_DEG = 2.5
private const val NIGHT_SHADE = 0.4
private const val SUN_FULL_DEG = 30.0
private val HazeShares = listOf(0.0f, 0.1f, 0.25f, 0.45f)
private const val RELIEF_LIGHT = 0.12f
private const val RELIEF_DARK = 0.28f
private const val RIDGE_WIDTH_PX = 1.5f
private const val GLASS_EDGE_WIDTH_PX = 3.5f
private const val GLASS_EDGE_ALPHA = 0.3f
private const val GLASS_RIM_ALPHA = 0.8f
private const val GLASS_SHEEN_ALPHA = 0.22f
private const val GLASS_SHEEN_SHARE = 0.35f
private const val GLASS_FADE_PER_BAND = 0.09f
private const val GLASS_MIN_SHARE = 0.35f
private const val SHADE_DEPTH_PX = 64f
private const val SHADE_MAX = 0.5f
private const val SMOOTH_PASSES = 2
private const val GRAIN_TILE_W = 128
private const val GRAIN_TILE_H = 64
private const val GRAIN_CELL_BIG = 32
private const val GRAIN_CELL_MID = 16
private const val GRAIN_CELL_SMALL = 8
private const val SMOOTH_NOISE_COLUMNS = 8
private const val GRAIN_WEIGHT_BIG = 0.45f
private const val GRAIN_WEIGHT_MID = 0.3f
private const val GRAIN_WEIGHT_SMALL = 0.15f
private const val GRAIN_WEIGHT_SPECKLE = 0.1f
private const val LATTICE_ROW_PRIME = 977
private const val SMOOTH_A = 3f
private const val SMOOTH_B = 2f
private const val GRAIN_ALPHA = 0.10f
private const val GRAIN_FADE = 0.22f
private const val GOOD_QUALITY_BUILDINGS = 800
private const val NOTICE_MS = 4_000L
private const val LEVEL_BEST = 0
private const val LEVEL_GOOD = 2
private const val AUTO_WINDOW_FRAMES = 90
private const val AUTO_SLOW_FRAME_MS = 55
private const val AUTO_IDLE_GAP_MS = 250
private val PANORAMA_LEVELS =
    listOf(
        -1 to Res.string.terrain_horizon_quality_auto,
        0 to Res.string.terrain_horizon_quality_best,
        1 to Res.string.terrain_horizon_quality_very_good,
        2 to Res.string.terrain_horizon_quality_good,
    )
private const val FOREST_BANDS = 2
private const val FOREST_TOP_PX = 26f
private const val FOREST_GREEN = 0xFF2E4A32
private const val FOREST_TINT = 0.55f
private const val FOREST_ALPHA = 0.5f
private const val FOREST_GRAIN_ALPHA = 0.22f
private const val BUILDING_GRAIN_ALPHA = 0.14f
private const val BUILDING_GRAIN_MIN_PX = 8f
private const val GRAIN = 0.18f
private const val LOW_SUN_DEG = 15.0
private const val LOW_SUN_CONTRAST = 0.5f
private const val VALLEY_FOG_SHARE = 0.7f
private val WarmLight = Color(0xFFFFB86B)
private const val SHADE_SLOPE_PX = 10f
private const val EDGE_STEP_PX = 4f
private const val MIN_BUILDING_DEG = 0.02
private val BandEdges = listOf(0.0, 0.2, 0.45, 0.75, 1.0001)
private val FIELDS_OF_VIEW = listOf(60, 120, 240, 360)

private const val DEFAULT_FIELD_OF_VIEW = 120
private const val FULL_TURN = 360f
private const val MIN_ANGLE_FLOOR = -15.0
private const val MAX_ANGLE_CEIL = 30.0
private const val TAP_RADIUS_PX = 48f
private const val COLUMN_STEP_PX = 3

/** Half of the room between two rows of chips, so they do not run into each other. */
private const val CHIP_ROW_GAP_DP = 4
private const val LIST_HEIGHT_DP = 220

/** The options above the panorama scroll when they are taller than this. */
private const val OPTIONS_MAX_HEIGHT_DP = 320

/**
 * The terrain panorama: the skyline all round with the mesh's nodes placed against it, green where a node stands above
 * the ridge in front of it and red where a ridge hides it. It is the first view of the mesh view; the camera is the
 * second ([onOpenCamera]). It is looked from the connected radio (with its height) unless another place is picked.
 * [focusNodeNum] limits it to one node.
 */
@Composable
fun TerrainHorizonScreen(
    focusNodeNum: Int?,
    onNavigateUp: () -> Unit,
    onOpenCamera: () -> Unit,
    onOpenNode: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: TerrainHorizonViewModel = metroViewModel(),
) {
    LaunchedEffect(focusNodeNum) { viewModel.open(focusNodeNum) }
    val state by viewModel.state.collectAsStateWithLifecycle()
    val uiPrefs: UiPrefs = remember { graphAccessor<FeatureMapCommonMainMtswAccessors>().uiPrefs }
    val quality by uiPrefs.panoramaQuality.collectAsStateWithLifecycle()
    val textureOn by uiPrefs.panoramaTexture.collectAsStateWithLifecycle()
    var fieldOfView by rememberSaveable { mutableStateOf(DEFAULT_FIELD_OF_VIEW) }
    var onlyVisible by rememberSaveable { mutableStateOf(false) }
    var names by rememberSaveable { mutableStateOf(true) }
    var moreOptions by rememberSaveable { mutableStateOf(false) }
    var showInfo by rememberSaveable { mutableStateOf(false) }
    var picking by rememberSaveable { mutableStateOf(false) }
    var compass by rememberSaveable { mutableStateOf(true) }
    var moving by rememberSaveable { mutableStateOf(false) }
    val heading by (if (compass) viewModel.heading else emptyFlow()).collectAsStateWithLifecycle(initialValue = null)
    if (picking) {
        ObserverDialog(
            nodes = state.nodeChoices,
            onPick = {
                picking = false
                viewModel.setObserver(it)
            },
            onDismiss = { picking = false },
        )
    }
    if (showInfo) {
        InfoWindow(title = stringResource(Res.string.terrain_horizon_info_title), onDismiss = { showInfo = false }) {
            Text(stringResource(Res.string.terrain_horizon_info_body), fontSize = 13.sp)
        }
    }
    Column(modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).statusBarsPadding()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onNavigateUp) {
                Icon(
                    MeshtasticIcons.ArrowBack,
                    stringResource(Res.string.navigate_back),
                    tint = MaterialTheme.colorScheme.onBackground,
                )
            }
            Text(
                stringResource(Res.string.terrain_horizon_title),
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.weight(1f),
            )
            IconButton(onClick = { showInfo = true }) {
                Icon(
                    MeshtasticIcons.Info,
                    stringResource(Res.string.terrain_horizon_info_title),
                    tint = MaterialTheme.colorScheme.onBackground,
                )
            }
            IconButton(onClick = { moreOptions = !moreOptions }) {
                Icon(
                    MeshtasticIcons.Settings,
                    stringResource(Res.string.terrain_horizon_options),
                    tint =
                    if (moreOptions) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onBackground,
                )
            }
            IconButton(onClick = onOpenCamera) {
                Icon(
                    MeshtasticIcons.PhotoCamera,
                    stringResource(Res.string.terrain_horizon_camera),
                    tint = MaterialTheme.colorScheme.onBackground,
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = CHIP_ROW_GAP_DP.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            GlassChoiceChip(
                onClick = { picking = true },
                outline = MaterialTheme.colorScheme.primary,
                label = { Text(observerLabel(state)) },
                modifier = Modifier.weight(1f, fill = false),
            )
            BrandChip(
                selected = compass,
                onClick = { compass = !compass },
                label = { Text(stringResource(Res.string.terrain_horizon_compass)) },
            )
            BrandChip(
                selected = moving,
                onClick = { moving = !moving },
                label = { Text(stringResource(Res.string.terrain_horizon_move)) },
            )
        }
        ChipRow(stringResource(Res.string.terrain_horizon_range)) {
            HORIZON_RADII_KM.forEach { km ->
                BrandChip(
                    selected = state.radiusKm == km,
                    onClick = { viewModel.setRadius(km) },
                    label = { Text("$km km") },
                )
            }
        }
        ChipRow(stringResource(Res.string.terrain_horizon_node_range)) {
            HORIZON_NODE_RANGES_KM.forEach { km ->
                BrandChip(
                    selected = state.nodeRangeKm == km,
                    onClick = { viewModel.setNodeRange(km) },
                    label = { Text("$km km") },
                )
            }
        }
        ChipRow(stringResource(Res.string.terrain_horizon_antenna)) {
            state.autoAntennaM?.let { auto ->
                BrandChip(
                    selected = state.antennaAuto,
                    onClick = viewModel::setAntennaAuto,
                    label = { Text(stringResource(Res.string.terrain_horizon_antenna_auto) + " ($auto m)") },
                )
            }
            HORIZON_ANTENNAS_M.forEach { m ->
                BrandChip(
                    selected = !(state.antennaAuto && state.autoAntennaM != null) && state.antennaM == m,
                    onClick = { viewModel.setAntenna(m) },
                    label = { Text("$m m") },
                )
            }
        }
        if (moreOptions) {
            Column(Modifier.heightIn(max = OPTIONS_MAX_HEIGHT_DP.dp).verticalScrollWithBar(rememberScrollState())) {
                ChipRow(stringResource(Res.string.terrain_horizon_target_antenna)) {
                    HORIZON_ANTENNAS_M.forEach { m ->
                        BrandChip(
                            selected = state.targetAntennaM == m,
                            onClick = { viewModel.setTargetAntenna(m) },
                            label = { Text("$m m") },
                        )
                    }
                }
                ChipRow(stringResource(Res.string.terrain_horizon_refraction)) {
                    HORIZON_REFRACTIONS.forEach { k ->
                        BrandChip(
                            selected = state.refraction == k,
                            onClick = { viewModel.setRefraction(k) },
                            label = { Text(if (k == HorizonPanorama.DEFAULT_K) "4/3" else "1") },
                        )
                    }
                }
                ChipRow(stringResource(Res.string.terrain_horizon_fov)) {
                    FIELDS_OF_VIEW.forEach { deg ->
                        BrandChip(
                            selected = fieldOfView == deg,
                            onClick = { fieldOfView = deg },
                            label = { Text("$deg°") },
                        )
                    }
                }
                ChipRow(stringResource(Res.string.terrain_horizon_quality)) {
                    PANORAMA_LEVELS.forEach { (level, label) ->
                        BrandChip(
                            selected = quality == level,
                            onClick = { uiPrefs.setPanoramaQuality(level) },
                            label = { Text(stringResource(label)) },
                        )
                    }
                }
                ChipRow(stringResource(Res.string.terrain_horizon_texture)) {
                    BrandChip(
                        selected = !textureOn,
                        onClick = { uiPrefs.setPanoramaTexture(false) },
                        label = { Text(stringResource(Res.string.terrain_horizon_texture_off)) },
                    )
                    BrandChip(
                        selected = textureOn,
                        onClick = { uiPrefs.setPanoramaTexture(true) },
                        label = { Text(stringResource(Res.string.terrain_horizon_texture_on)) },
                    )
                }
                OfflineTerrain(
                    state = state,
                    onRadius = viewModel::setSaveRadius,
                    onAge = viewModel::setTerrainMaxAge,
                    onSave = viewModel::saveTerrain,
                    onClear = sharedDataDelete(viewModel::clearSavedTerrain),
                )
                OfflineBuildings(
                    state = state,
                    onToggle = viewModel::setBuildings,
                    onRadius = viewModel::setBuildingsRadius,
                    onAge = viewModel::setBuildingsMaxAge,
                    onSave = viewModel::saveBuildings,
                    onClear = sharedDataDelete(viewModel::clearSavedBuildings),
                )
                ChipRow(stringResource(Res.string.terrain_horizon_only_visible), isSwitch = true) {
                    Switch(checked = onlyVisible, onCheckedChange = { onlyVisible = it })
                }
                ChipRow(stringResource(Res.string.terrain_horizon_favorites), isSwitch = true) {
                    Switch(checked = state.onlyFavorites, onCheckedChange = viewModel::setOnlyFavorites)
                }
                ChipRow(stringResource(Res.string.terrain_horizon_precision), isSwitch = true) {
                    Switch(checked = state.precisionCircles, onCheckedChange = viewModel::setPrecisionCircles)
                }
                ChipRow(stringResource(Res.string.terrain_horizon_labels), isSwitch = true) {
                    Switch(checked = names, onCheckedChange = { names = it })
                }
            }
        }
        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            val profile = state.profile
            when {
                state.loading ->
                    Column(Modifier.align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally) {
                        ProgressSpinner()
                        Text(
                            stringResource(Res.string.terrain_horizon_loading),
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(top = 8.dp),
                        )
                    }

                state.failure != null ->
                    Column(
                        Modifier.align(Alignment.Center).padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            stringResource(
                                if (state.failure == TerrainHorizonFailure.NO_POSITION) {
                                    Res.string.terrain_horizon_no_position
                                } else {
                                    Res.string.terrain_horizon_network
                                },
                            ),
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Button(onClick = viewModel::retry, modifier = Modifier.padding(top = 12.dp)) {
                            Text(stringResource(Res.string.retry))
                        }
                    }

                profile != null ->
                    Panorama(
                        profile = profile,
                        groundProfile = state.groundProfile,
                        shapes = state.buildingShapes,
                        targets = if (onlyVisible) state.targets.filter { it.visible } else state.targets,
                        focusNodeNum = state.focusNodeNum,
                        fieldOfView = fieldOfView.toFloat(),
                        names = names,
                        markers = state.nodeChoices.associate { it.num to (Color(it.color) to Color(it.textColor)) },
                        precisions =
                        if (state.precisionCircles) {
                            state.nodeChoices.mapNotNull { c -> c.precisionM?.let { c.num to it } }.toMap()
                        } else {
                            emptyMap()
                        },
                        compass = compass,
                        heading = heading,
                        onManualTurn = { compass = false },
                        onOpenNode = onOpenNode,
                    )
            }
        }
        if (moving) {
            MoveMap(
                state = state,
                onMoved = { lat, lon -> viewModel.setObserver(HorizonObserver.Point(lat, lon)) },
                onReset = { viewModel.setObserver(HorizonObserver.MyNode) },
            )
        }
        Column(Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
            if (!state.loading && state.failure == null) {
                Text(
                    if (state.targets.isEmpty()) {
                        stringResource(Res.string.terrain_horizon_none)
                    } else {
                        stringResource(
                            Res.string.terrain_horizon_in_sight,
                            state.targets.count { it.visible },
                            state.targets.size,
                        )
                    },
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
            Text(
                stringResource(Res.string.terrain_horizon_hint),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 11.sp,
            )
        }
    }
}

@Composable
private fun observerLabel(state: TerrainHorizonState): String {
    val kind =
        when (state.observer) {
            HorizonObserver.MyNode -> stringResource(Res.string.terrain_horizon_observer_my_node)

            HorizonObserver.Phone -> thisDeviceLabel()

            is HorizonObserver.OtherNode ->
                state.observerName.ifBlank { stringResource(Res.string.terrain_horizon_observer_node) }

            is HorizonObserver.Point -> stringResource(Res.string.terrain_horizon_observer_point)
        }
    val name =
        if (state.observer == HorizonObserver.MyNode && state.observerName.isNotBlank()) {
            " (${state.observerName})"
        } else {
            ""
        }
    return stringResource(Res.string.terrain_horizon_from) + ": " + kind + name + " · " + state.usedAntennaM + " m"
}

/** The device the app runs on, by its kind. */
@Composable
private fun thisDeviceLabel(): String = stringResource(
    if (isDesktopPlatform) {
        Res.string.terrain_horizon_observer_computer
    } else {
        Res.string.terrain_horizon_observer_phone
    },
)

@Suppress("ContentSlotReused") // only one of the two places is ever used
@Composable
private fun ChipRow(
    label: String,
    /** True when [content] is a switch: it stands before the label for the left-handed. */
    isSwitch: Boolean = false,
    content: @Composable () -> Unit,
) {
    val switchFirst = isSwitch && buttonsOnLeft()
    Row(
        // The room above and below is inside the scroll, which cuts off what sticks out (the chips' shadows).
        modifier =
        Modifier.fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = CHIP_ROW_GAP_DP.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (switchFirst) content()
        Text(label, color = MaterialTheme.colorScheme.onBackground, fontSize = 13.sp)
        if (!switchFirst) content()
    }
}

/** The place to look from: the radio, the phone, another node from a list, or a point typed in. */
@Composable
private fun ObserverDialog(nodes: List<HorizonNodeChoice>, onPick: (HorizonObserver) -> Unit, onDismiss: () -> Unit) {
    var step by rememberSaveable { mutableStateOf(0) }
    var lat by rememberSaveable { mutableStateOf("") }
    var lon by rememberSaveable { mutableStateOf("") }
    val point =
        lat.replace(',', '.')
            .toDoubleOrNull()
            ?.takeIf { it in -90.0..90.0 }
            ?.let { la ->
                lon.replace(',', '.')
                    .toDoubleOrNull()
                    ?.takeIf { it in -180.0..180.0 }
                    ?.let { lo -> HorizonObserver.Point(la, lo) }
            }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(stringResource(Res.string.terrain_horizon_observer_title), modifier = Modifier.weight(1f))
                IconButton(onClick = onDismiss) {
                    Icon(MeshtasticIcons.Close, contentDescription = stringResource(Res.string.close))
                }
            }
        },
        text = {
            Column {
                @Composable
                fun Choice(text: String, onClick: () -> Unit) {
                    Row(
                        Modifier.fillMaxWidth().clickable(onClick = onClick),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        RadioButton(selected = false, onClick = onClick)
                        Text(text)
                    }
                }
                SwapMotion(step, modifier = Modifier.fillMaxWidth()) { shownStep ->
                    Column {
                        when (shownStep) {
                            1 ->
                                ScrollbarLazyColumn(Modifier.heightIn(max = LIST_HEIGHT_DP.dp)) {
                                    items(nodes, key = { it.num }) { node ->
                                        Choice(node.name) { onPick(HorizonObserver.OtherNode(node.num)) }
                                    }
                                }

                            2 -> {
                                OutlinedTextField(
                                    value = lat,
                                    onValueChange = { lat = it },
                                    label = { Text(stringResource(Res.string.latitude)) },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                    shape = InputFieldShape,
                                    colors = inputFieldColors(),
                                )
                                OutlinedTextField(
                                    value = lon,
                                    onValueChange = { lon = it },
                                    label = { Text(stringResource(Res.string.longitude)) },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                    modifier = Modifier.padding(top = 8.dp),
                                    shape = InputFieldShape,
                                    colors = inputFieldColors(),
                                )
                            }

                            else -> {
                                Choice(stringResource(Res.string.terrain_horizon_observer_my_node)) {
                                    onPick(HorizonObserver.MyNode)
                                }
                                Choice(thisDeviceLabel()) {
                                    onPick(HorizonObserver.Phone)
                                }
                                Choice(stringResource(Res.string.terrain_horizon_observer_node)) { step = 1 }
                                Choice(stringResource(Res.string.terrain_horizon_observer_point)) { step = 2 }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            if (step == 2) {
                Button(onClick = { point?.let(onPick) }, enabled = point != null) {
                    Text(stringResource(Res.string.terrain_horizon_apply))
                }
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(stringResource(Res.string.cancel)) } },
    )
}

@Suppress("LongParameterList")
@Composable
private fun Panorama(
    profile: HorizonProfile,
    groundProfile: HorizonProfile?,
    shapes: List<HorizonBuilding>,
    targets: List<HorizonTarget>,
    focusNodeNum: Int?,
    fieldOfView: Float,
    names: Boolean,
    markers: Map<Int, Pair<Color, Color>>,
    precisions: Map<Int, Double>,
    compass: Boolean,
    heading: Float?,
    onManualTurn: () -> Unit,
    onOpenNode: (Int) -> Unit,
) {
    val chipStyle = rememberNodeChipStyle()
    var centre by rememberSaveable { mutableFloatStateOf(0f) }
    // Opened for one node: the view starts turned to it.
    LaunchedEffect(focusNodeNum, targets) {
        if (focusNodeNum != null) {
            targets.firstOrNull { it.nodeNum == focusNodeNum }?.let { centre = it.bearingDeg.toFloat() }
        }
    }
    // The phone turning turns the view; a finger on the picture takes the turning over until the compass is switched on
    // again.
    LaunchedEffect(compass, heading) { if (compass && heading != null) centre = heading }
    val range = remember(profile, targets) { angleRange(profile, targets) }
    val sky = MaterialTheme.colorScheme.background
    val primary = MaterialTheme.colorScheme.primary
    val bands = remember(sky, primary) { BandShares.map { lerp(sky, primary, it) } }
    val uiPrefs: UiPrefs = remember { graphAccessor<FeatureMapCommonMainMtswAccessors>().uiPrefs }
    val quality by uiPrefs.panoramaQuality.collectAsStateWithLifecycle()
    val texture by uiPrefs.panoramaTexture.collectAsStateWithLifecycle()
    // Automatic starts at the best level and only steps down, when the picture stutters while it is being turned.
    val auto = rememberAutoLevel(quality) { centre }
    val level = if (quality < 0) auto.level else quality
    // Buildings in their own colour, so they read as something standing on the ground and not as more ground.
    // The buildings sorted into their distance bands once, far to near, not on every frame.
    val shapesByBand =
        remember(shapes, profile.radiusM, level) {
            val usable = if (level < LEVEL_GOOD) shapes else shapes.take(GOOD_QUALITY_BUILDINGS)
            List(BandEdges.size - 1) { band ->
                val from = BandEdges[band] * profile.radiusM
                val to = BandEdges[band + 1] * profile.radiusM
                usable.filter { it.distanceM >= from && it.distanceM < to }.sortedByDescending { it.distanceM }
            }
        }
    val buildingBands = remember(sky) { BandShares.map { lerp(sky, BuildingColor, it + BUILDING_BAND_BOOST) } }
    // Light comes from where the sun is now at the station (the real position, a minute-old at most), and the far bands
    // are veiled by haze.
    val sun =
        remember(profile) { HorizonSun.at(profile.centre.lat, profile.centre.lon, Clock.System.now().epochSeconds) }
    // Very good (0) has the rock texture and forests; good keeps the shapes and the light but not the textures.
    val grain = remember(level, texture) { if (texture && level < LEVEL_GOOD) rockGrain() else null }
    val viewStyle = rememberViewStyle()
    val light =
        remember(sky, sun, grain, level, texture, viewStyle) {
            ReliefLight(sky, HazeShares, sun, grain, texture && level == LEVEL_BEST, viewStyle)
        }
    var crest by remember(profile) { mutableStateOf<CrestInfo?>(null) }
    val currentProfile by rememberUpdatedState(profile)
    val measurer = rememberTextMeasurer()
    val cardinals =
        listOf(
            stringResource(Res.string.mesh_hud_cardinal_north),
            stringResource(Res.string.mesh_hud_cardinal_east),
            stringResource(Res.string.mesh_hud_cardinal_south),
            stringResource(Res.string.mesh_hud_cardinal_west),
        )
    val currentCentre by rememberUpdatedState(centre)
    val currentTargets by rememberUpdatedState(targets)
    val currentFov by rememberUpdatedState(fieldOfView)
    Box(Modifier.fillMaxSize()) {
        if (auto.lowered) {
            Text(
                text = stringResource(Res.string.terrain_horizon_quality_lowered),
                style = MaterialTheme.typography.labelMedium,
                modifier =
                Modifier.align(Alignment.TopCenter)
                    .padding(top = 8.dp)
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.85f), MaterialTheme.shapes.small)
                    .padding(horizontal = 10.dp, vertical = 4.dp),
            )
        }
        // A remote: with the view focused, Left and Right turn it; Up and Down leave it.
        val tv = LocalTvMode.current
        var viewFocused by remember { mutableStateOf(false) }
        val remote =
            if (tv) {
                Modifier.onFocusChanged { viewFocused = it.isFocused }
                    .onKeyEvent { event ->
                        val turn =
                            when (event.key) {
                                Key.DirectionLeft -> -REMOTE_TURN_DEG
                                Key.DirectionRight -> REMOTE_TURN_DEG
                                else -> return@onKeyEvent false
                            }
                        if (event.type == KeyEventType.KeyDown) {
                            onManualTurn()
                            centre = ((currentCentre + turn) % FULL_TURN + FULL_TURN) % FULL_TURN
                        }
                        true
                    }
                    .focusable()
                    .border(2.dp, if (viewFocused) MaterialTheme.colorScheme.primary else Color.Transparent)
            } else {
                Modifier
            }
        Canvas(
            modifier =
            Modifier.fillMaxSize()
                .then(remote)
                .pointerInput(Unit) {
                    detectHorizontalDragGestures { _, dx ->
                        onManualTurn()
                        val perDeg = size.width / currentFov
                        centre = ((currentCentre - dx / perDeg) % FULL_TURN + FULL_TURN) % FULL_TURN
                    }
                }
                .pointerInput(Unit) {
                    detectTapGestures { tap ->
                        val perDeg = size.width / currentFov
                        currentTargets
                            .map {
                                it to
                                    Offset(
                                        xOf(it.bearingDeg, currentCentre, perDeg, size.width.toFloat()),
                                        yOf(
                                            it.angleDeg,
                                            fitRange(range, size.height.toFloat(), perDeg),
                                            size.height.toFloat(),
                                        ),
                                    )
                            }
                            .minByOrNull { (_, at) -> (at - tap).getDistance() }
                            ?.takeIf { (_, at) -> (at - tap).getDistance() <= TAP_RADIUS_PX }
                            ?.let { (target, _) -> onOpenNode(target.nodeNum) }
                            ?: run {
                                crest =
                                    crestAt(
                                        currentProfile,
                                        tap,
                                        size.width.toFloat(),
                                        size.height.toFloat(),
                                        currentCentre,
                                        perDeg,
                                        fitRange(range, size.height.toFloat(), perDeg),
                                    )
                            }
                    }
                },
        ) {
            val perDeg = size.width / fieldOfView
            val shown = fitRange(range, size.height, perDeg)
            drawBands(profile, groundProfile, shapesByBand, light, bands, buildingBands, centre, perDeg, shown)
            drawGuides(measurer, centre, perDeg, fieldOfView, shown, cardinals)
            drawTargets(measurer, targets, markers, precisions, centre, perDeg, shown, focusNodeNum, names, chipStyle)
        }
        crest?.let {
            Text(
                stringResource(Res.string.terrain_horizon_crest, it.distanceKm, it.altitudeM, it.angleDeg),
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.align(Alignment.BottomCenter).padding(8.dp),
            )
        }
    }
}

/**
 * A ridge the finger touched: its distance (km, one decimal), height above sea level (m) and angle above the horizon.
 */
private class CrestInfo(val distanceKm: String, val altitudeM: Int, val angleDeg: String)

/** The ridge of the skyline nearest to a tap, or null when none is within a couple of degrees of it. */
private fun crestAt(
    profile: HorizonProfile,
    tap: Offset,
    width: Float,
    height: Float,
    centre: Float,
    perDeg: Float,
    range: ClosedFloatingPointRange<Double>,
): CrestInfo? {
    val bearing = centre + (tap.x - width / 2) / perDeg
    val tapped = range.start + (1.0 - tap.y / height) * (range.endInclusive - range.start)
    val point = profile.at(bearing.toDouble())
    val best = (point.crests + HorizonCrest(point.angleDeg, point.distanceM)).minByOrNull { abs(it.angleDeg - tapped) }
    if (best == null || abs(best.angleDeg - tapped) > CREST_TAP_DEG) return null
    val d = best.distanceM
    val effective = Geodesy.EARTH_RADIUS_M * HorizonPanorama.DEFAULT_K
    val z = profile.observerM + d * tan(best.angleDeg * PI / 180.0) + d * d / (2 * effective)
    return CrestInfo(
        ((d / 100.0).roundToInt() / 10.0).toString(),
        z.roundToInt(),
        ((best.angleDeg * 10).roundToInt() / 10.0).toString(),
    )
}

/**
 * The vertical range of the picture in degrees above the horizontal: the whole skyline and every node, never less than
 * a few degrees.
 */
private fun angleRange(profile: HorizonProfile, targets: List<HorizonTarget>): ClosedFloatingPointRange<Double> {
    val skyline = profile.points.map { it.angleDeg }
    val low = max(MIN_ANGLE_FLOOR, min(-3.0, (skyline.minOrNull() ?: 0.0) - 1.0))
    var high = max(4.0, (skyline.maxOrNull() ?: 0.0) + 2.0)
    targets.forEach { high = max(high, it.angleDeg + 1.0) }
    return low..min(MAX_ANGLE_CEIL, high)
}

/**
 * The vertical range actually drawn: [range] widened (around the horizon line) when it would stretch the picture more
 * than [MAX_VERTICAL_STRETCH] times its horizontal scale, which is what turned hills into needles.
 */
private fun fitRange(
    range: ClosedFloatingPointRange<Double>,
    height: Float,
    perDeg: Float,
): ClosedFloatingPointRange<Double> {
    val span = range.endInclusive - range.start
    val wanted = height / (perDeg * MAX_VERTICAL_STRETCH)
    if (wanted <= span) return range
    val zeroShare = -range.start / span
    return (-zeroShare * wanted)..((1.0 - zeroShare) * wanted)
}

private fun yOf(angleDeg: Double, range: ClosedFloatingPointRange<Double>, height: Float): Float {
    val share = ((angleDeg - range.start) / (range.endInclusive - range.start)).coerceIn(0.0, 1.0)
    return (height * (1.0 - share)).toFloat()
}

/** Where a bearing falls across the view; a bearing outside the field of view lands outside the width. */
private fun xOf(bearingDeg: Double, centre: Float, perDeg: Float, width: Float): Float {
    var delta = ((bearingDeg - centre) % FULL_TURN + FULL_TURN) % FULL_TURN
    if (delta > FULL_TURN / 2) delta -= FULL_TURN
    return width / 2 + delta.toFloat() * perDeg
}

/**
 * The ridges, far ones light and near ones dark, each drawn over the one behind it. With [ground] given, [profile] is
 * the skyline with buildings and [ground] the bare earth: in every distance band the buildings are drawn first in
 * [buildingBands] and the ground over them, so what sticks out above the ground is the buildings, in their own colour.
 */
private fun DrawScope.drawBands(
    profile: HorizonProfile,
    ground: HorizonProfile?,
    shapesByBand: List<List<HorizonBuilding>>,
    light: ReliefLight,
    bands: List<Color>,
    buildingBands: List<Color>,
    centre: Float,
    perDeg: Float,
    range: ClosedFloatingPointRange<Double>,
) {
    for (band in bands.indices) {
        val index = bands.lastIndex - band
        if (ground != null) {
            drawRelief(ground, index, bands[index], light, centre, perDeg, range)
            if (shapesByBand.all { it.isEmpty() }) {
                drawBuildingSolids(profile, ground, index, buildingBands[index], centre, perDeg, range)
            } else {
                val grain = light.grain.takeIf { index < 2 && light.extras }
                val shapes = shapesByBand[index]
                drawBuildingShapes(shapes, buildingBands[index], grain, centre, perDeg, range, light.viewStyle)
            }
        } else {
            drawRelief(profile, index, bands[index], light, centre, perDeg, range)
        }
    }
}

/**
 * One distance band of the terrain with depth: a gradient from a lit ridge down to a darker foot, every slope shaded by
 * which way it faces (light comes from the left, so a slope rising to the right is lit and one falling is in shadow,
 * the steeper the stronger) with the shade fading out below the ridge, and a light line along the crest. Together they
 * make the ridges read as hills with a lit and a dark side and not as flat cut-outs.
 */
private fun DrawScope.drawRelief(
    profile: HorizonProfile,
    band: Int,
    colour: Color,
    light: ReliefLight,
    centre: Float,
    perDeg: Float,
    range: ClosedFloatingPointRange<Double>,
) {
    val h = size.height
    val outline = bandOutline(profile, band, centre, perDeg, range)
    val path = bandPath(outline)
    val top = path.getBounds().top.coerceIn(0f, h)
    drawPath(
        path,
        Brush.verticalGradient(
            listOf(lerp(colour, Color.White, RELIEF_LIGHT), colour, lerp(colour, Color.Black, RELIEF_DARK)),
            startY = top,
            endY = h,
        ),
    )
    val ridge = drawSlopeShading(outline, band, light, centre, perDeg)
    // The rock itself: a fine grain with vertical streaks (gullies), strongest on near ridges, fading with distance.
    light.grain?.let { texture ->
        clipPath(path) { drawRect(texture, alpha = (GRAIN_ALPHA * (1f - band * GRAIN_FADE)).coerceAtLeast(0f)) }
    }
    if (band < FOREST_BANDS && light.extras) drawForest(path, outline, band, colour, light.grain)
    // MT_SW: the glass look. A pale sheen across the upper part of the ridge, then its outline: a thin dark edge with a
    // bright rim line on it. Near ridges get them stronger, far ones fainter.
    val glass = (1f - band * GLASS_FADE_PER_BAND).coerceAtLeast(GLASS_MIN_SHARE)
    val glassLook = light.viewStyle == UiOptions.VIEW_STYLE_GLASS
    if (glassLook) {
        clipPath(path) {
            drawRect(
                Brush.verticalGradient(
                    listOf(Color.White.copy(alpha = GLASS_SHEEN_ALPHA * glass), Color.Transparent),
                    startY = top,
                    endY = top + (h - top) * GLASS_SHEEN_SHARE,
                ),
            )
        }
        drawPath(
            ridge,
            Color.Black.copy(alpha = GLASS_EDGE_ALPHA * glass),
            style = Stroke(width = GLASS_EDGE_WIDTH_PX),
        )
    }
    // Standard: only the thin light outline of the ridge; flat: none.
    if (light.viewStyle != UiOptions.VIEW_STYLE_FLAT) {
        drawPath(
            ridge,
            Color.White.copy(alpha = GLASS_RIM_ALPHA * glass),
            style = Stroke(width = RIDGE_WIDTH_PX, cap = StrokeCap.Round, join = StrokeJoin.Round),
        )
    }
    // Haze: the farther the band, the more its lower part dissolves into the colour of the sky near the horizon.
    val haze = light.haze[band.coerceIn(0, light.haze.lastIndex)]
    if (haze > 0f) {
        val zero = yOf(0.0, range, h)
        clipPath(path) {
            drawRect(
                Brush.verticalGradient(
                    listOf(light.sky.copy(alpha = 0f), light.sky.copy(alpha = haze)),
                    startY = top,
                    endY = max(top + 1f, zero),
                ),
            )
        }
    }
    // Mist lying low in the valleys of the farther bands: the foot of the band dissolves into the colour of the sky.
    if (band > 0 && haze > 0f) {
        clipPath(path) {
            drawRect(
                Brush.verticalGradient(
                    listOf(light.sky.copy(alpha = 0f), light.sky.copy(alpha = haze * VALLEY_FOG_SHARE)),
                    startY = h * 0.5f,
                    endY = h,
                ),
            )
        }
    }
}

/** The automatic quality level of the panorama: it starts at the best and only steps down, never up. */
private class AutoLevel {
    var level by mutableIntStateOf(LEVEL_BEST)
    var lowered by mutableStateOf(false)
    private var frames = 0
    private var slow = 0

    /** Takes the time (ms) between two pictures and, after a window of them, steps down when most were slow. */
    fun record(gapMs: Long) {
        frames++
        if (gapMs > AUTO_SLOW_FRAME_MS) slow++
        if (frames < AUTO_WINDOW_FRAMES) return
        Logger.i { "Panorama: klatek $frames, wolnych $slow, poziom $level" }
        if (slow * 10 > frames * 7 && level < LEVEL_GOOD) {
            level++
            lowered = true
        }
        frames = 0
        slow = 0
    }
}

@Composable
private fun rememberAutoLevel(quality: Int, centre: () -> Float): AutoLevel {
    val auto = remember { AutoLevel() }
    val currentCentre by rememberUpdatedState(centre)
    LaunchedEffect(auto.lowered) {
        if (auto.lowered) {
            delay(NOTICE_MS)
            auto.lowered = false
        }
    }
    LaunchedEffect(quality) {
        if (quality >= 0) return@LaunchedEffect
        // Time between two successive pictures while the view is being turned (pauses are not counted).
        var mark = TimeSource.Monotonic.markNow()
        snapshotFlow { currentCentre() }
            .collect {
                val gap = mark.elapsedNow().inWholeMilliseconds
                mark = TimeSource.Monotonic.markNow()
                if (gap < AUTO_IDLE_GAP_MS) auto.record(gap)
            }
    }
    return auto
}

/**
 * Shades every slope of one band by which way it faces the sun, with a grain that varies column by column (gullies and
 * ribs), and returns the line of the crest.
 */
private fun DrawScope.drawSlopeShading(
    outline: FloatArray,
    band: Int,
    light: ReliefLight,
    centre: Float,
    perDeg: Float,
): Path {
    val w = size.width
    val h = size.height
    val lit = Brush.verticalGradient(listOf(light.litColour(), Color.Transparent), startY = 0f, endY = SHADE_DEPTH_PX)
    val shade = Brush.verticalGradient(listOf(Color.Black, Color.Transparent), startY = 0f, endY = SHADE_DEPTH_PX)
    val ridge = Path()
    var previous = Float.NaN
    for (i in outline.indices) {
        val x = (i * COLUMN_STEP_PX).toFloat()
        val y = outline[i]
        if (!y.isNaN()) {
            if (previous.isNaN()) ridge.moveTo(x, y) else ridge.lineTo(x, y)
            if (!previous.isNaN()) {
                val bearing = (centre + (x - w / 2) / perDeg).toDouble()
                val rise = previous - y
                // A slope rising to the right faces left, one falling faces right; the sun lights what faces it.
                val sunny = light.sunFacing(if (rise > 0f) bearing - 90.0 else bearing + 90.0)
                val grain = 1f - GRAIN + 2f * GRAIN * smoothNoise(i, band)
                val slope = min(SHADE_MAX, abs(rise) / SHADE_SLOPE_PX)
                val strength = slope * abs(sunny).toFloat() * grain * light.contrast()
                if (strength > 0.02f && y < h) {
                    translate(left = x, top = y) {
                        drawRect(
                            if (sunny > 0.0) lit else shade,
                            size = Size(COLUMN_STEP_PX.toFloat(), min(SHADE_DEPTH_PX, h - y)),
                            alpha = strength,
                        )
                    }
                }
            }
        }
        previous = y
    }
    return ridge
}

/** Forest on the lower slopes of a near band: dark speckled ground that starts a little below the crest. */
private fun DrawScope.drawForest(path: Path, outline: FloatArray, band: Int, colour: Color, grain: Brush?) {
    val h = size.height
    val forest = Path()
    forest.moveTo(0f, h)
    for (i in outline.indices) {
        val crest = outline[i]
        val drop = FOREST_TOP_PX * (0.5f + smoothNoise(i, band + 7))
        forest.lineTo((i * COLUMN_STEP_PX).toFloat(), if (crest.isNaN()) h else (crest + drop).coerceAtMost(h))
    }
    forest.lineTo((outline.size * COLUMN_STEP_PX).toFloat(), h)
    forest.close()
    clipPath(path) {
        drawPath(forest, lerp(colour, Color(FOREST_GREEN), FOREST_TINT), alpha = FOREST_ALPHA * (1f - band * 0.4f))
        grain?.let { drawPath(forest, it, alpha = FOREST_GRAIN_ALPHA) }
    }
}

/**
 * A small tile of light and dark specks, repeated over the terrain as its texture. Whole columns are lighter or darker
 * than their neighbours, which reads as gullies and ribs running down a slope, with a finer grain on top. It is drawn
 * once and then only repeated, so it costs nothing per frame.
 */
private fun rockGrain(): Brush {
    val image = ImageBitmap(GRAIN_TILE_W, GRAIN_TILE_H)
    val canvas = GraphicsCanvas(image)
    val paint = Paint()
    for (x in 0 until GRAIN_TILE_W) {
        for (y in 0 until GRAIN_TILE_H) {
            // Three scales of soft, wrapping noise plus a fine speckle: blotches like rock, scree and moss, with no
            // direction to them, so nothing reads as stripes.
            val tone =
                GRAIN_WEIGHT_BIG * tileNoise(x, y, GRAIN_CELL_BIG) +
                    GRAIN_WEIGHT_MID * tileNoise(x, y, GRAIN_CELL_MID) +
                    GRAIN_WEIGHT_SMALL * tileNoise(x, y, GRAIN_CELL_SMALL) +
                    GRAIN_WEIGHT_SPECKLE * columnNoise(x * GRAIN_TILE_H + y, 2)
            val strength = abs(tone - 0.5f) * 2f
            paint.color = (if (tone < 0.5f) Color.Black else Color.White).copy(alpha = strength)
            canvas.drawRect(x.toFloat(), y.toFloat(), x + 1f, y + 1f, paint)
        }
    }
    return ShaderBrush(ImageShader(image, TileMode.Repeated, TileMode.Repeated))
}

/** Soft value noise that wraps at the tile's edges, with lattice cells of [cell] pixels. */
private fun tileNoise(x: Int, y: Int, cell: Int): Float {
    val cols = GRAIN_TILE_W / cell
    val rows = GRAIN_TILE_H / cell
    val fx = x.toFloat() / cell
    val fy = y.toFloat() / cell
    val x0 = fx.toInt()
    val y0 = fy.toInt()
    val tx = smoothStep(fx - x0)
    val ty = smoothStep(fy - y0)
    fun at(cx: Int, cy: Int) = columnNoise((cx % cols) * LATTICE_ROW_PRIME + (cy % rows), cell)
    val top = at(x0, y0) + (at(x0 + 1, y0) - at(x0, y0)) * tx
    val bottom = at(x0, y0 + 1) + (at(x0 + 1, y0 + 1) - at(x0, y0 + 1)) * tx
    return top + (bottom - top) * ty
}

private fun smoothStep(t: Float): Float = t * t * (SMOOTH_A - SMOOTH_B * t)

/** Noise along the columns of a band that changes gently from one column to the next, so it never shows as bars. */
private fun smoothNoise(column: Int, band: Int): Float {
    val f = column.toFloat() / SMOOTH_NOISE_COLUMNS
    val c0 = f.toInt()
    val t = smoothStep(f - c0)
    val a = columnNoise(c0, band)
    return a + (columnNoise(c0 + 1, band) - a) * t
}

/** A repeatable pseudo-random value from 0 to 1 for a column of a band (the same every frame: no flicker). */
private fun columnNoise(column: Int, band: Int): Float {
    var h = column * 73856093 xor band * 19349663
    h = h xor (h ushr 13)
    h *= 1274126177
    return ((h ushr 8) and 0xFFFF) / 65535f
}

/** How the terrain is lit and veiled: the colour of the sky, the haze of every band, and where the sun is. */
private class ReliefLight(
    val sky: Color,
    val haze: List<Float>,
    val sun: SunPosition?,
    val grain: Brush? = null,
    /** Forests and the texture of buildings: only at the best level. */
    val extras: Boolean = true,
    /** One of `UiOptions.VIEW_STYLE_*`: the glass look is the default, the others are plainer. */
    val viewStyle: Int = UiOptions.VIEW_STYLE_GLASS,
) {
    /** How low the sun is, from 0 (high or unknown) to 1 (on the horizon): sunrise and sunset light. */
    private fun lowSun(): Float {
        val e = sun?.elevationDeg ?: return 0f
        return if (e <= 0.0 || e >= LOW_SUN_DEG) 0f else (1.0 - e / LOW_SUN_DEG).toFloat()
    }

    /** The colour of lit slopes: white, turning warm when the sun is low. */
    fun litColour(): Color = lerp(Color.White, WarmLight, lowSun())

    /** A low sun throws stronger light and shadow on the slopes. */
    fun contrast(): Float = 1f + LOW_SUN_CONTRAST * lowSun()

    /** How much a slope facing [azimuthDeg] is lit: 1 straight at the sun, -1 away; at night everything is dim. */
    fun sunFacing(azimuthDeg: Double): Double {
        val s = sun ?: return if (azimuthDeg % FULL_TURN < FULL_TURN / 2) 1.0 else -1.0
        if (s.elevationDeg <= 0.0) return -NIGHT_SHADE
        val up = (s.elevationDeg / SUN_FULL_DEG).coerceIn(0.3, 1.0)
        return cos((azimuthDeg - s.azimuthDeg) * PI / 180.0) * up
    }
}

/**
 * The buildings of one distance band as solid blocks: where they stand above the ground, each column is a wall in the
 * band's building colour, shaded darker toward the foot, with a lighter strip for the roof along the top and a dark
 * edge where the height steps, so a building reads as a body with sides and a roof and not as a flat band. The farther
 * the band, the more the colour has faded toward the sky, which is the distance fade.
 */
private fun DrawScope.drawBuildingSolids(
    profile: HorizonProfile,
    ground: HorizonProfile,
    band: Int,
    colour: Color,
    centre: Float,
    perDeg: Float,
    range: ClosedFloatingPointRange<Double>,
) {
    val w = size.width
    val h = size.height
    val roof = lerp(colour, Color.White, ROOF_LIGHTEN)
    val foot = lerp(colour, Color.Black, WALL_DARKEN)
    val edge = lerp(colour, Color.Black, EDGE_DARKEN)
    var previousTop: Float? = null
    var x = 0f
    while (x <= w + COLUMN_STEP_PX) {
        val bearing = (centre + (x - w / 2) / perDeg).toDouble()
        val building = bandAngle(profile, band, bearing)
        val bare = bandAngle(ground, band, bearing)
        val top = building?.takeIf { bare == null || it > bare + MIN_BUILDING_DEG }?.let { yOf(it, range, h) }
        if (top != null) {
            val bottom = if (bare == null) h else yOf(bare, range, h)
            val height = bottom - top
            if (height > 0f) {
                drawRect(
                    brush = Brush.verticalGradient(listOf(colour, foot), startY = top, endY = bottom),
                    topLeft = Offset(x, top),
                    size = Size(COLUMN_STEP_PX.toFloat(), height),
                )
                drawRect(roof, Offset(x, top), Size(COLUMN_STEP_PX.toFloat(), min(ROOF_STRIP_PX, height)))
            }
            val before = previousTop
            if (before == null || abs(before - top) > EDGE_STEP_PX) {
                drawRect(edge, Offset(x, top), Size(EDGE_WIDTH_PX, max(1f, bottom - top)))
            }
        } else if (previousTop != null) {
            drawRect(edge, Offset(x - EDGE_WIDTH_PX, previousTop), Size(EDGE_WIDTH_PX, h - previousTop))
        }
        previousTop = top
        x += COLUMN_STEP_PX
    }
}

/**
 * The buildings of one distance band as real bodies: every wall that faces the viewer is a quadrilateral from the foot
 * to the roof line of its two corners (so a wall seen at an angle is narrower and darker, one seen face-on is wide and
 * light), then the roof is drawn over them and the outline with a thin dark line. Far buildings are drawn first, so
 * near ones cover them. [radiusM] is the radius of the picture, to place a building in its band.
 */
@Suppress("LoopWithTooManyJumpStatements")
private fun DrawScope.drawBuildingShapes(
    shapes: List<HorizonBuilding>,
    colour: Color,
    grain: Brush?,
    centre: Float,
    perDeg: Float,
    range: ClosedFloatingPointRange<Double>,
    viewStyle: Int,
) {
    val glassLook = viewStyle == UiOptions.VIEW_STYLE_GLASS
    val rimLook = viewStyle != UiOptions.VIEW_STYLE_FLAT
    val w = size.width
    val h = size.height
    val path = Path()
    // The picture is stretched upwards to fit the terrain; a building is stretched only up to a point, so its height
    // stays in proportion to its width however tall the picture is.
    val vertical = h / (range.endInclusive - range.start).toFloat()
    val stretch = vertical / perDeg
    val scale = (BUILDING_MAX_STRETCH / stretch).coerceAtMost(1f)
    // [shapes] is this band's, far to near: only the buildings of one band are walked, not all of them.
    for (i in shapes.indices) {
        val b = shapes[i]
        // Every building a little lighter or darker than its neighbours, so a town is not one flat colour.
        val step = (i * BUILDING_SHADE_PRIME) % BUILDING_SHADE_VARIANTS - BUILDING_SHADE_VARIANTS / 2
        val shade = step * BUILDING_SHADE_STEP
        val base = if (shade >= 0f) lerp(colour, Color.White, shade) else lerp(colour, Color.Black, -shade)
        val n = b.bearingsDeg.size
        var minX = Float.MAX_VALUE
        var maxX = -Float.MAX_VALUE
        val xs = FloatArray(n)
        for (k in 0 until n) {
            xs[k] = xOf(b.bearingsDeg[k], centre, perDeg, w)
            if (xs[k] < minX) minX = xs[k]
            if (xs[k] > maxX) maxX = xs[k]
        }
        // Off the picture, spread over more than the picture (a wrapped outline), or too thin to be seen: skipped.
        if (maxX < 0f || minX > w || maxX - minX > w || maxX - minX < MIN_BUILDING_WIDTH_PX) continue
        // Texture only on buildings wide enough to show it, so a town in the distance costs nothing extra.
        val texture = grain?.takeIf { maxX - minX > BUILDING_GRAIN_MIN_PX }
        val darkWall = lerp(base, Color.Black, WALL_DARKEN)
        for (k in 0 until n) {
            val facing = b.facing[k]
            if (facing <= 0f) continue
            val m = (k + 1) % n
            path.reset()
            path.moveTo(xs[k], yOf(b.footDeg[k], range, h))
            path.lineTo(xs[m], yOf(b.footDeg[m], range, h))
            path.lineTo(xs[m], yOf(b.roofOf(m, scale), range, h))
            path.lineTo(xs[k], yOf(b.roofOf(k, scale), range, h))
            path.close()
            // MT_SW: glass wall, lighter at the roof and darker at the foot, with a thin light outline.
            val wallColour = lerp(darkWall, base, facing)
            val wallTop = min(yOf(b.roofOf(k, scale), range, h), yOf(b.roofOf(m, scale), range, h))
            val wallBottom = max(yOf(b.footDeg[k], range, h), yOf(b.footDeg[m], range, h))
            if (glassLook && wallBottom > wallTop) {
                val glass =
                    Brush.verticalGradient(
                        listOf(
                            lerp(wallColour, Color.White, BUILDING_GLASS_TOP),
                            lerp(wallColour, Color.Black, BUILDING_GLASS_FOOT),
                        ),
                        startY = wallTop,
                        endY = wallBottom,
                    )
                drawPath(path, glass)
            } else {
                drawPath(path, wallColour)
            }
            texture?.let { drawPath(path, it, alpha = BUILDING_GRAIN_ALPHA) }
            if (rimLook) {
                val rim = Color.White.copy(alpha = BUILDING_GLASS_RIM_ALPHA)
                drawPath(path, rim, style = Stroke(BUILDING_GLASS_RIM_PX))
            }
        }
        path.reset()
        path.moveTo(xs[0], yOf(b.roofOf(0, scale), range, h))
        for (k in 1 until n) path.lineTo(xs[k], yOf(b.roofOf(k, scale), range, h))
        path.close()
        drawPath(path, lerp(base, Color.Black, ROOF_DARKEN))
        // The glass sheen over the roof and a lighter outline round the whole building.
        if (glassLook) drawPath(path, Color.White.copy(alpha = BUILDING_GLASS_SHEEN_ALPHA))
        texture?.let { drawPath(path, it, alpha = BUILDING_GRAIN_ALPHA) }
        if (rimLook) {
            val rim = Color.White.copy(alpha = BUILDING_GLASS_RIM_ALPHA * 1.4f)
            drawPath(path, rim, style = Stroke(BUILDING_GLASS_RIM_PX))
        }
    }
}

/** The roof angle of corner [k], its height above the foot scaled by [scale]. */
private fun HorizonBuilding.roofOf(k: Int, scale: Float): Double = footDeg[k] + (roofDeg[k] - footDeg[k]) * scale

/** The highest crest of [profile] in distance band [band] (0 is the nearest) at [bearing], or null when it has none. */
private fun bandAngle(profile: HorizonProfile, band: Int, bearing: Double): Double? {
    val from = BandEdges[band] * profile.radiusM
    val to = BandEdges[band + 1] * profile.radiusM
    var best: Double? = null
    // A plain loop: this runs for every column of every band on every frame, so it must not allocate.
    for (crest in profile.at(bearing).crests) {
        if (crest.distanceM >= from && crest.distanceM < to && (best == null || crest.angleDeg > best)) {
            best = crest.angleDeg
        }
    }
    return best
}

/**
 * The crest of one distance band as a height (pixels from the top) for every picture column, or NaN where the band has
 * no terrain. It is worked out once per band and lightly smoothed, so a ridge flows like a real one and not like the
 * steps of the elevation data.
 */
private fun DrawScope.bandOutline(
    profile: HorizonProfile,
    band: Int,
    centre: Float,
    perDeg: Float,
    range: ClosedFloatingPointRange<Double>,
): FloatArray {
    val w = size.width
    val h = size.height
    val count = (w / COLUMN_STEP_PX).toInt() + 2
    val raw =
        FloatArray(count) { i ->
            val bearing = centre + (i * COLUMN_STEP_PX - w / 2) / perDeg
            bandAngle(profile, band, bearing.toDouble())?.let { yOf(it, range, h) } ?: Float.NaN
        }
    var current = raw
    repeat(SMOOTH_PASSES) {
        val source = current
        current =
            FloatArray(count) { i ->
                val here = source[i]
                val before = source.getOrElse(i - 1) { Float.NaN }
                val after = source.getOrElse(i + 1) { Float.NaN }
                // Only between two neighbours that exist: the edge of a band is left as it is.
                if (here.isNaN() || before.isNaN() || after.isNaN()) here else (before + 2f * here + after) / 4f
            }
    }
    return current
}

/** The outline of one distance band (0 is the nearest), closed along the bottom of the picture. */
private fun DrawScope.bandPath(outline: FloatArray): Path {
    val h = size.height
    val path = Path()
    path.moveTo(0f, h)
    for (i in outline.indices) {
        path.lineTo((i * COLUMN_STEP_PX).toFloat(), if (outline[i].isNaN()) h else outline[i])
    }
    path.lineTo(((outline.size) * COLUMN_STEP_PX).toFloat(), h)
    path.close()
    return path
}

/** The horizontal and the bearings across the top: the compass letters and a mark every 15°. */
private fun DrawScope.drawGuides(
    measurer: TextMeasurer,
    centre: Float,
    perDeg: Float,
    fieldOfView: Float,
    range: ClosedFloatingPointRange<Double>,
    cardinals: List<String>,
) {
    val w = size.width
    val zero = yOf(0.0, range, size.height)
    drawLine(Color(0x88FFFFFF), Offset(0f, zero), Offset(w, zero), strokeWidth = 1f)
    val first = ((centre - fieldOfView / 2) / 15f).toInt() - 1
    val last = ((centre + fieldOfView / 2) / 15f).toInt() + 1
    for (step in first..last) {
        val bearing = ((step * 15f) % FULL_TURN + FULL_TURN) % FULL_TURN
        val x = xOf(bearing.toDouble(), centre, perDeg, w)
        if (x < 0f || x > w) continue
        val label =
            if (bearing % 90f == 0f) {
                cardinals[(bearing / 90f).toInt() % 4]
            } else if (bearing % 45f == 0f) {
                "${bearing.roundToInt()}°"
            } else {
                ""
            }
        drawLine(Color(0x44FFFFFF), Offset(x, 0f), Offset(x, if (label.isEmpty()) 10f else 18f), strokeWidth = 1f)
        if (label.isNotEmpty()) {
            val layout = measurer.measure(label, TextStyle(color = Color.White, fontSize = 12.sp))
            drawText(layout, topLeft = Offset(x - layout.size.width / 2f, 20f))
        }
    }
}

private fun DrawScope.drawTargets(
    measurer: TextMeasurer,
    targets: List<HorizonTarget>,
    markers: Map<Int, Pair<Color, Color>>,
    precisions: Map<Int, Double>,
    centre: Float,
    perDeg: Float,
    range: ClosedFloatingPointRange<Double>,
    focusNodeNum: Int?,
    names: Boolean,
    chipStyle: Int,
) {
    val w = size.width
    // The hidden ones first, so a node in sight is never covered by one that is not.
    for (target in targets.sortedBy { it.visible }) {
        val x = xOf(target.bearingDeg, centre, perDeg, w)
        if (x < -20f || x > w + 20f) continue
        val y = yOf(target.angleDeg, range, size.height)
        val focus = target.nodeNum == focusNodeNum
        val (background, text) = markers[target.nodeNum] ?: (Color.DarkGray to Color.White)
        val ring = if (target.visible) Visible else Hidden
        // The doubt about where the node stands, as the angle its radius subtends from here, across and up.
        precisions[target.nodeNum]?.let { r ->
            val half = kotlin.math.atan(r / target.distanceM) * 180.0 / kotlin.math.PI
            val rx = (half * perDeg).toFloat()
            val ry = abs(yOf(target.angleDeg + half, range, size.height) - y)
            if (rx >= PRECISION_MIN_PX) {
                val topLeft = Offset(x - rx, y - ry)
                val oval = androidx.compose.ui.geometry.Size(2 * rx, 2 * ry)
                drawOval(background.copy(alpha = PRECISION_FILL_ALPHA), topLeft, oval)
                drawOval(background.copy(alpha = PRECISION_LINE_ALPHA), topLeft, oval, style = Stroke(1.5f))
            }
        }
        drawNodeMarker(
            measurer,
            if (names || focus) target.name else null,
            Offset(x, y),
            background,
            text,
            ring,
            focus,
            chipStyle,
        )
    }
}

private const val METRES_PER_DEGREE = 111_320.0
private const val MAP_HEIGHT_DP = 220
private const val NODE_DOT_PX = 5f

/**
 * A map from above, centred on the place the panorama is looked from, with the nodes on it. Dragging it carries the
 * place to look from to any point; letting go draws the panorama from there.
 */
@Composable
private fun MoveMap(state: TerrainHorizonState, onMoved: (Double, Double) -> Unit, onReset: () -> Unit) {
    val chipStyle = rememberNodeChipStyle()
    val lat0 = state.observerLat ?: return
    val lon0 = state.observerLon ?: return
    val pickMap = LocalHorizonPickMapProvider.current
    if (pickMap != null) {
        // The same map as the main one, with the nodes drawn as there; a cross in the middle marks the place.
        val mapNodes =
            remember(state.nodeChoices, state.precisionCircles, state.onlyFavorites) {
                state.nodeChoices
                    .filter { c -> !state.onlyFavorites || c.favorite }
                    .map {
                        HorizonMapNode(
                            it.lat,
                            it.lon,
                            it.shortName,
                            it.color,
                            it.textColor,
                            it.precisionM.takeIf { _ -> state.precisionCircles },
                        )
                    }
            }
        Column(Modifier.fillMaxWidth().padding(horizontal = 12.dp)) {
            SidedRow(
                control = {
                    TextButton(onClick = onReset) { Text(stringResource(Res.string.terrain_horizon_move_back)) }
                },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    stringResource(Res.string.terrain_horizon_move_hint),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 11.sp,
                    modifier = Modifier.weight(1f),
                )
            }
            pickMap(
                lat0,
                lon0,
                state.radiusKm,
                mapNodes,
                onMoved,
                Modifier.fillMaxWidth().height(PICK_MAP_HEIGHT_DP.dp),
            )
        }
        return
    }
    val cosLat = kotlin.math.cos(lat0 * kotlin.math.PI / HALF_TURN_DEG).coerceAtLeast(MIN_COS_LAT)
    var dx by remember(lat0, lon0) { mutableFloatStateOf(0f) }
    var dy by remember(lat0, lon0) { mutableFloatStateOf(0f) }
    val measurer = rememberTextMeasurer()
    val accent = MaterialTheme.colorScheme.primary
    val halfSpanM = state.radiusKm * MAP_METRES_PER_KM
    Column(Modifier.fillMaxWidth().padding(horizontal = 12.dp)) {
        SidedRow(
            control = {
                TextButton(onClick = onReset) { Text(stringResource(Res.string.terrain_horizon_move_back)) }
            },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                stringResource(Res.string.terrain_horizon_move_hint),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 11.sp,
                modifier = Modifier.weight(1f),
            )
        }
        Canvas(
            modifier =
            Modifier.fillMaxWidth()
                .heightIn(max = MAP_HEIGHT_DP.dp)
                .height(MAP_HEIGHT_DP.dp)
                .background(MaterialTheme.colorScheme.surfaceContainer)
                .pointerInput(lat0, lon0, state.radiusKm) {
                    val metresPerPx = halfSpanM / (minOf(size.width, size.height) / 2f)
                    detectDragGestures(
                        onDragEnd = {
                            // The map follows the finger, so the place to look from goes the other way.
                            val eastM = -dx * metresPerPx
                            val northM = dy * metresPerPx
                            if (dx != 0f || dy != 0f) {
                                onMoved(
                                    (lat0 + northM / METRES_PER_DEGREE).coerceIn(-MAX_LAT, MAX_LAT),
                                    lon0 + eastM / (METRES_PER_DEGREE * cosLat),
                                )
                            }
                        },
                    ) { change, drag ->
                        change.consume()
                        dx += drag.x
                        dy += drag.y
                    }
                },
        ) {
            val centre = Offset(size.width / 2f, size.height / 2f)
            val radiusPx = minOf(size.width, size.height) / 2f
            val metresPerPx = halfSpanM / radiusPx
            drawCircle(Color(0x33FFFFFF), radius = radiusPx, center = centre, style = Stroke(1f))
            drawCircle(Color(0x22FFFFFF), radius = radiusPx / 2f, center = centre, style = Stroke(1f))
            val shift = Offset(dx, dy)
            state.nodeChoices.forEach { node ->
                val east = (node.lon - lon0) * METRES_PER_DEGREE * cosLat
                val north = (node.lat - lat0) * METRES_PER_DEGREE
                val at = centre + shift + Offset((east / metresPerPx).toFloat(), (-north / metresPerPx).toFloat())
                if (at.x in 0f..size.width && at.y in 0f..size.height) {
                    drawNodeMarker(
                        measurer,
                        node.shortName.ifBlank { null },
                        at,
                        Color(node.color),
                        Color(node.textColor),
                        Color.White,
                        false,
                        chipStyle,
                    )
                }
            }
            // Where the panorama is drawn from now (hollow) and where the finger is taking it (the cross).
            drawCircle(Color.White, radius = NODE_DOT_PX * 1.6f, center = centre + shift, style = Stroke(2f))
            drawLine(accent, centre - Offset(12f, 0f), centre + Offset(12f, 0f), strokeWidth = 3f)
            drawLine(accent, centre - Offset(0f, 12f), centre + Offset(0f, 12f), strokeWidth = 3f)
        }
    }
}

private const val PICK_MAP_HEIGHT_DP = 340
private const val HALF_TURN_DEG = 180.0
private const val MIN_COS_LAT = 0.01
private const val MAX_LAT = 89.9

/** A choice chip in the app's glass look: the chosen one has the yellow outline and a faint yellow tint. */
@Composable
@NonRestartableComposable
private fun BrandChip(selected: Boolean, onClick: () -> Unit, label: @Composable () -> Unit) {
    GlassChoiceChip(onClick = onClick, selected = selected, label = label)
}

/**
 * A node exactly as the main map draws it: its dot (the node's colour, white ring) on the node's point, and above it,
 * after a small gap, the node-coloured chip with the short name and a little tail pointing down (a plain dot when
 * [label] is null). The chip carries a thin [ring] border, which the panorama uses to tell what stands above the ridge.
 */
private fun DrawScope.drawNodeMarker(
    measurer: TextMeasurer,
    label: String?,
    at: Offset,
    background: Color,
    text: Color,
    ring: Color,
    focus: Boolean,
    chipStyle: Int,
) {
    val dot = CHIP_DOT_DP.dp.toPx()
    drawCircle(background, radius = dot, center = at)
    // A dot alone (no name shown) takes the ring colour, so what stands above the ridge can still be told.
    drawCircle(
        if (label == null) ring else Color.White,
        radius = dot,
        center = at,
        style = Stroke(CHIP_DOT_RING_DP.dp.toPx()),
    )
    if (label == null) return
    val layout = measurer.measure(label, TextStyle(color = nodeChipTextColor(chipStyle, text), fontSize = 11.sp))
    val width = max(CHIP_MIN_WIDTH_DP.dp.toPx(), layout.size.width + 2 * CHIP_PAD_DP.dp.toPx())
    val bodyH = CHIP_HEIGHT_DP.dp.toPx()
    val tailH = CHIP_TAIL_HEIGHT_DP.dp.toPx()
    val tailHalf = CHIP_TAIL_WIDTH_DP.dp.toPx() / 2f
    // MT_SW: the plain (flat) style keeps the tail attached to the chip, the others set it apart.
    val detach = if (chipStyle == UiOptions.NODE_CHIP_FLAT) 0f else CHIP_TAIL_DETACH_DP.dp.toPx()
    val bodyBottom = at.y - CHIP_GAP_DP.dp.toPx() - tailH - detach
    val top = Offset(at.x - width / 2f, max(0f, bodyBottom - bodyH))
    val corner = CornerRadius(CHIP_CORNER_DP.dp.toPx())
    // MT_SW: glass look, the same as the chip on the main map: a gradient fill, the ring as the outline, and the tail
    // a separate outlined triangle a little below the body.
    val fillColors = nodeChipFillColors(chipStyle, background)
    val fill = Brush.verticalGradient(fillColors, startY = top.y, endY = top.y + bodyH)
    drawRoundRect(fill, top, Size(width, bodyH), corner)
    val border = (if (focus) CHIP_FOCUS_RING_DP else CHIP_RING_DP).dp.toPx()
    drawRoundRect(
        ring,
        Offset(top.x + border / 2f, top.y + border / 2f),
        Size(width - border, bodyH - border),
        corner,
        style = Stroke(border),
    )
    val tailTop = top.y + bodyH + detach
    val tail =
        Path().apply {
            moveTo(at.x - tailHalf, tailTop)
            lineTo(at.x + tailHalf, tailTop)
            lineTo(at.x, tailTop + tailH)
            close()
        }
    drawPath(tail, Brush.verticalGradient(fillColors, startY = tailTop, endY = tailTop + tailH))
    drawPath(tail, ring, style = Stroke(CHIP_RING_DP.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
    drawText(
        layout,
        topLeft = Offset(top.x + (width - layout.size.width) / 2f, top.y + (bodyH - layout.size.height) / 2f),
    )
}

// The main map's chip, in dp: Material's small corner, a body 20 tall and at least 44 wide, a 6 x 8 tail, 8 of gap and
// a
// dot of 4 with a 2 ring.
private const val CHIP_DOT_DP = 4
private const val CHIP_DOT_RING_DP = 2
private const val CHIP_MIN_WIDTH_DP = 44
private const val CHIP_PAD_DP = 6
private const val CHIP_HEIGHT_DP = 20
private const val CHIP_CORNER_DP = 6
private const val CHIP_TAIL_HEIGHT_DP = 6
private const val CHIP_TAIL_WIDTH_DP = 8
private const val CHIP_GAP_DP = 8
private const val CHIP_TAIL_DETACH_DP = 3
private const val CHIP_RING_DP = 1.5f
private const val PRECISION_MIN_PX = 3f
private const val PRECISION_FILL_ALPHA = 0.18f
private const val PRECISION_LINE_ALPHA = 0.7f
private const val CHIP_FOCUS_RING_DP = 3f
private const val MAP_METRES_PER_KM = 1_000.0

/** Saving the terrain on the device, so the planner and the panorama work there without the internet. */
@Composable
private fun OfflineTerrain(
    state: TerrainHorizonState,
    onRadius: (Int) -> Unit,
    onAge: (Int) -> Unit,
    onSave: () -> Unit,
    onClear: () -> Unit,
) {
    Column(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp)) {
        Text(
            stringResource(Res.string.terrain_horizon_offline),
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 13.sp,
        )
        Text(
            stringResource(Res.string.terrain_horizon_offline_hint),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 11.sp,
        )
        ChipRow(stringResource(Res.string.terrain_horizon_save_range)) {
            HORIZON_RADII_KM.forEach { km ->
                BrandChip(selected = state.saveRadiusKm == km, onClick = { onRadius(km) }, label = { Text("$km km") })
            }
        }
        ChipRow(stringResource(Res.string.terrain_horizon_buildings_age)) {
            HORIZON_BUILDING_AGES_DAYS.forEach { days ->
                BrandChip(
                    selected = state.terrainMaxAgeDays == days,
                    onClick = { onAge(days) },
                    label = { Text(stringResource(Res.string.terrain_horizon_buildings_age_days, days)) },
                )
            }
        }
        ButtonRow {
            Button(onClick = onSave, enabled = !state.saving && state.observerLat != null) {
                Text(
                    stringResource(
                        if (state.savedBytes > 0L) {
                            Res.string.terrain_horizon_update
                        } else {
                            Res.string.terrain_horizon_save
                        },
                        state.saveRadiusKm,
                    ),
                )
            }
            if (state.savedBytes > 0L && !state.saving) {
                TextButton(onClick = onClear) { Text(stringResource(Res.string.terrain_horizon_save_clear)) }
            }
        }
        when {
            state.saving ->
                Text(
                    stringResource(Res.string.terrain_horizon_saving, state.saveDone, state.saveTotal),
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 12.sp,
                )

            state.saveOk == false ->
                Text(
                    stringResource(Res.string.terrain_horizon_save_failed),
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 12.sp,
                )

            state.savedBytes > 0L ->
                Text(
                    stringResource(Res.string.terrain_horizon_saved, megabytes(state.savedBytes)),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 12.sp,
                )
        }
    }
}

/** The buildings of OpenStreetMap, downloaded once and read from the device, so opening the panorama stays quick. */
@Composable
private fun OfflineBuildings(
    state: TerrainHorizonState,
    onToggle: (Boolean) -> Unit,
    onRadius: (Int) -> Unit,
    onAge: (Int) -> Unit,
    onSave: () -> Unit,
    onClear: () -> Unit,
) {
    Column(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp)) {
        ChipRow(stringResource(Res.string.terrain_horizon_buildings), isSwitch = true) {
            Switch(checked = state.buildings, onCheckedChange = onToggle)
        }
        Text(
            stringResource(Res.string.terrain_horizon_buildings_hint),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 11.sp,
        )
        ChipRow(stringResource(Res.string.terrain_horizon_buildings_range)) {
            HORIZON_BUILDING_RADII_KM.forEach { km ->
                BrandChip(
                    selected = state.buildingsRadiusKm == km,
                    onClick = { onRadius(km) },
                    label = { Text("$km km") },
                )
            }
        }
        ChipRow(stringResource(Res.string.terrain_horizon_buildings_age)) {
            HORIZON_BUILDING_AGES_DAYS.forEach { days ->
                BrandChip(
                    selected = state.buildingsMaxAgeDays == days,
                    onClick = { onAge(days) },
                    label = { Text(stringResource(Res.string.terrain_horizon_buildings_age_days, days)) },
                )
            }
        }
        ButtonRow {
            Button(onClick = onSave, enabled = !state.buildingsSaving) {
                Text(
                    stringResource(
                        if (state.buildingsBytes > 0L) {
                            Res.string.terrain_horizon_buildings_update
                        } else {
                            Res.string.terrain_horizon_buildings_save
                        },
                        state.buildingsRadiusKm,
                    ),
                )
            }
            if (state.buildingsBytes > 0L && !state.buildingsSaving) {
                TextButton(onClick = onClear) { Text(stringResource(Res.string.terrain_horizon_buildings_clear)) }
            }
        }
        when {
            state.buildingsSaving -> {
                val progress = state.buildingsProgress
                Text(
                    stringResource(Res.string.terrain_horizon_buildings_saving) +
                        progress?.let { " ${it.done} / ${it.total}" }.orEmpty(),
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 12.sp,
                )
                if (progress != null && progress.total > 0) {
                    ProgressLine(
                        progress = progress.done.toFloat() / progress.total,
                        modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                    )
                } else {
                    IndeterminateProgressLine(modifier = Modifier.fillMaxWidth().padding(top = 4.dp))
                }
            }

            state.buildings && !state.buildingsHere ->
                Text(
                    stringResource(Res.string.terrain_horizon_buildings_none_here),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 12.sp,
                )

            state.buildingsBytes > 0L ->
                Text(
                    stringResource(Res.string.terrain_horizon_buildings_saved, megabytes(state.buildingsBytes)),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 12.sp,
                )
        }
    }
}

private const val BYTES_PER_MB = 1_000_000L
private const val TENTHS = 10L

private fun megabytes(bytes: Long): String {
    val tenths = bytes * TENTHS / BYTES_PER_MB
    return "${tenths / TENTHS}.${tenths % TENTHS}"
}
