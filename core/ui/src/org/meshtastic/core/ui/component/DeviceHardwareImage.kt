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
package org.meshtastic.core.ui.component

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.center
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.toOffset
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import co.touchlab.kermit.Logger
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.request.ImageRequest
import coil3.size.Size
import coil3.svg.SvgDecoder
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.DeviceHardware
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.model.heroImageFile
import org.meshtastic.core.model.plainDeviceName
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.close
import org.meshtastic.core.resources.device_drawing_note
import org.meshtastic.core.ui.icon.Close
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.image.CssInliningDecoderFactory
import org.meshtastic.core.ui.theme.rememberUiOptions
import org.meshtastic.proto.HardwareModel

private const val UNKNOWN_DEVICE_IMAGE = "unknown"

/** The background of the whole-screen picture: the theme colour over black (dark theme: amber) or white. */
private const val AMBER = 0.43f
private const val TINT = 0.14f

private const val MAX_ZOOM = 8f

/** Longest side of the picture drawn for the viewer, so that it stays sharp when enlarged. */
private const val SHARP_PIXELS = 4096
private const val BUTTON_STEP = 1.5f
private const val WHEEL_STEP = 1.2f

/** MT_SW: drawings whose fuller version is only front and back, with nothing described; it is shown at once. */
private val FRONT_AND_BACK = setOf("heltec-t096", "heltec-wireless-paper-v1_0", "tlora-t3s3-epaper")

/** The picture arrives and the descriptions come and go in this time, by the card and window slider in Look. */
private const val PICTURE_ANIMATION_MS = 900
private const val PICTURE_GROW = 0.12f
private const val PICTURE_PREPARE_FRAMES = 2
private const val LABELS_GROW = 0.15f
private val NOTE_SIDE = 64.dp

/** MT_SW: our drawing for a model whose entry in the device list names a picture shared with other boards. */
private val OWN_DRAWING_BY_MODEL = mapOf(HardwareModel.MESHSTICK_1262.value to "meshstick-1262")

/** MT_SW: boards that keep the list entry of another one; the target the radio reports picks their own drawing. */
private val OWN_DRAWING_TARGETS = setOf("tlora-v3-3-0-tcxo", "t-connect-pro", "feather_diy", "rak_wismesh_dongle")

/** MT_SW: targets of the same board that share one drawing. */
private val DRAWING_OF_TARGET = mapOf("xiao_nrf54l15_lr2021" to "xiao_nrf54l15")

/**
 * MT_SW: the name of our bundled picture of [deviceHardware]: the one its image list names, else the one named after
 * its firmware target, else null when we have neither.
 */
fun bundledDeviceImageName(deviceHardware: DeviceHardware): String? = listOfNotNull(
    OWN_DRAWING_BY_MODEL[deviceHardware.hwModel],
    deviceHardware.platformioTarget.takeIf { it in OWN_DRAWING_TARGETS },
    deviceHardware.heroImageFile?.removeSuffix(".svg"),
    deviceHardware.platformioTarget,
    DRAWING_OF_TARGET[deviceHardware.platformioTarget],
    drawingSpelledLike(deviceHardware.platformioTarget),
    deviceHardware.pictureTarget,
)
    .firstOrNull { it in DEVICE_IMAGE_NAMES }

/** Our drawing whose name differs from [target] only in `-`, `_` or letter case, as firmware file names often do. */
private fun drawingSpelledLike(target: String): String? {
    val wanted = plainDeviceName(target)
    return DEVICE_IMAGE_NAMES.firstOrNull { wanted.isNotEmpty() && plainDeviceName(it) == wanted }
}

/**
 * MT_SW: a stand-in for a model the device list does not know, so that our drawing named after the model itself (for
 * example `heltec-sensor-hub` for HELTEC_SENSOR_HUB) is still shown. A drawing named after [reportedTarget], the
 * firmware target the radio reports, comes first (`pico2w` shares its model with the Pico 2). Without either drawing it
 * stays an unknown board.
 */
fun unlistedDeviceHardware(hwModel: Int, reportedTarget: String? = null): DeviceHardware = DeviceHardware(
    hwModel = hwModel,
    platformioTarget =
    reportedTarget?.let { DRAWING_OF_TARGET[it] ?: it }?.takeIf { it in DEVICE_IMAGE_NAMES }
        ?: HardwareModel.fromValue(hwModel)?.name?.lowercase()?.replace('_', '-').orEmpty(),
)

/** MT_SW: whether our picture of [deviceHardware] also has a fuller drawing, worth opening on the whole screen. */
fun hasFullDeviceDrawing(deviceHardware: DeviceHardware): Boolean =
    bundledDeviceImageName(deviceHardware)?.let { "$it-duzy" in DEVICE_IMAGE_NAMES } == true

/**
 * MT_SW: of the two drawings of one device, the cased one or the bare board ([boardOnly]); [name] itself when we have
 * only one.
 */
internal fun chosenDeviceDrawing(name: String, boardOnly: Boolean): String {
    val board = name.removeSuffix("-case").removeSuffix("_case")
    val wanted = if (boardOnly) listOf(board) else listOf("$board-case", "${board}_case")
    return wanted.firstOrNull { it in DEVICE_IMAGE_NAMES } ?: name
}

/**
 * MT_SW: what the picture loader is given for our picture [name]: the bytes bundled in the app, so nothing is fetched
 * from the internet, the same way on every platform. Null without a name and while the file is being read.
 * [sharpWhenZoomed] draws it large ([SHARP_PIXELS]) instead of at the size shown, so that it stays sharp when the
 * viewer enlarges it. It stays a bitmap: drawn as lines, Android places the picture relative to the whole screen and it
 * runs off the bottom right corner.
 */
@Composable
fun rememberDeviceImageModel(name: String?, sharpWhenZoomed: Boolean = false): ImageRequest? {
    val context = LocalPlatformContext.current
    val bytes by
        produceState<ByteArray?>(initialValue = null, name) {
            value = name?.let { Res.readBytes("files/devices/$it.svg") }
        }
    return remember(bytes) {
        bytes?.let {
            val request = ImageRequest.Builder(context).data(it)
            if (sharpWhenZoomed) {
                request
                    .decoderFactory(CssInliningDecoderFactory(SvgDecoder.Factory()))
                    .size(Size(SHARP_PIXELS, SHARP_PIXELS))
                    .memoryCacheKey("mtsw-device-$name-large")
            } else {
                request.memoryCacheKey("mtsw-device-$name")
            }
            request.build()
        }
    }
}

/**
 * MT_SW: like [rememberDeviceImageModel], for a small picture known only by its [name] (the node list): the case or
 * bare board switch of the settings is applied to it, as on the node's details.
 */
@Composable
internal fun rememberChosenDeviceImageModel(name: String): ImageRequest? {
    val boardOnly = rememberUiOptions()[UiOptions.DEVICE_PICTURE] == UiOptions.DEVICE_PICTURE_BOARD
    return rememberDeviceImageModel(chosenDeviceDrawing(name, boardOnly))
}

/**
 * Our drawing of [deviceHardware], or of an unknown board when there is none. [full] takes the fuller drawing (front
 * and back) where one exists. Pass a [contentDescription] only where the radio is not already named beside the picture.
 */
@Composable
fun DeviceHardwareImage(
    deviceHardware: DeviceHardware,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Fit,
    contentDescription: String? = null,
    full: Boolean = false,
    sharpWhenZoomed: Boolean = false,
    onLoaded: () -> Unit = {},
) {
    val boardOnly = rememberUiOptions()[UiOptions.DEVICE_PICTURE] == UiOptions.DEVICE_PICTURE_BOARD
    val name =
        bundledDeviceImageName(deviceHardware)?.let { chosenDeviceDrawing(it, boardOnly) } ?: UNKNOWN_DEVICE_IMAGE
    AsyncImage(
        model =
        rememberDeviceImageModel(
            "$name-duzy".takeIf { full && it in DEVICE_IMAGE_NAMES } ?: name,
            sharpWhenZoomed,
        ),
        contentScale = contentScale,
        contentDescription = contentDescription,
        modifier = modifier,
        onSuccess = { onLoaded() },
        onError = { onLoaded() },
    )
}

/**
 * MT_SW: the picture of [deviceHardware] alone on the whole screen. It is enlarged with the buttons, two fingers or the
 * mouse wheel and moved by dragging; only the cross, Back or Esc closes it. Where the fuller drawing describes the pins
 * and parts, the device is shown alone first and the list button brings the descriptions up.
 */
@Composable
fun DeviceImageViewer(deviceHardware: DeviceHardware, onDismiss: () -> Unit) {
    var zoom by remember { mutableFloatStateOf(1f) }
    var shift by remember { mutableStateOf(Offset.Zero) }
    var area by remember { mutableStateOf(IntSize.Zero) }
    var labels by remember { mutableStateOf(false) }
    val boardOnly = rememberUiOptions()[UiOptions.DEVICE_PICTURE] == UiOptions.DEVICE_PICTURE_BOARD
    val name = bundledDeviceImageName(deviceHardware)?.let { chosenDeviceDrawing(it, boardOnly) }
    // A cased device is described on its bare board, where we have drawn one.
    val described = name?.let { chosenDeviceDrawing(it, boardOnly = true) }
    val hasLabels = described != null && "$described-duzy" in DEVICE_IMAGE_NAMES && described !in FRONT_AND_BACK

    val scope = rememberCoroutineScope()
    val resetMs = rememberMotionMillis(PICTURE_ANIMATION_MS, UiOptions.POP_MOTION_SCALE)

    fun toggleLabels() {
        labels = !labels
        // An enlarged or moved picture goes back to its place on the way, not in a jump.
        val fromZoom = zoom
        val fromShift = shift
        scope.launch {
            animate(0f, 1f, animationSpec = tween(resetMs, easing = FastOutSlowInEasing)) { t, _ ->
                zoom = fromZoom + (1f - fromZoom) * t
                shift = fromShift * (1f - t)
            }
        }
        Logger.i { "Device picture: descriptions ${if (labels) "shown" else "hidden"}" }
    }

    // [around] is measured from the middle of the picture; the point under it stays there while the size changes.
    fun move(factor: Float, around: Offset = Offset.Zero, pan: Offset = Offset.Zero) {
        val next = (zoom * factor).coerceIn(1f, MAX_ZOOM)
        val moved = around - (around - shift) * (next / zoom) + pan
        val maxX = area.width * (next - 1f) / 2f
        val maxY = area.height * (next - 1f) / 2f
        zoom = next
        shift = Offset(moved.x.coerceIn(-maxX, maxX), moved.y.coerceIn(-maxY, maxY))
    }

    LaunchedEffect(Unit) { Logger.i { "Device picture: ${deviceHardware.platformioTarget} on the whole screen" } }
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false, dismissOnClickOutside = false),
    ) {
        val fade = rememberWindowFade()
        Surface(
            modifier = Modifier.fillMaxSize().safeDrawingPadding().then(fade.modifier),
            shape = MaterialTheme.shapes.large,
            // A delicate touch of the theme colour (our gold): on plain grey the buttons were hard to see.
            color =
            if (isDarkSurface()) {
                MaterialTheme.colorScheme.primaryContainer.copy(alpha = AMBER).compositeOver(Color.Black)
            } else {
                MaterialTheme.colorScheme.primary.copy(alpha = TINT).compositeOver(Color.White)
            },
            contentColor = MaterialTheme.colorScheme.onSurface,
        ) {
            Box(Modifier.fillMaxSize()) {
                // The enlarged picture takes the whole window; the margin belongs to the picture, so it grows with it.
                Box(
                    Modifier.fillMaxSize().clipToBounds().onSizeChanged { area = it }.zoomGestures(::move),
                ) {
                    ViewedPicture(
                        deviceHardware,
                        described.takeIf { hasLabels },
                        labels,
                        Modifier.fillMaxSize()
                            .graphicsLayer {
                                scaleX = zoom
                                scaleY = zoom
                                translationX = shift.x
                                translationY = shift.y
                            }
                            .padding(start = 16.dp, end = 16.dp, top = 64.dp, bottom = 16.dp),
                    )
                }
                IconButton(
                    onClick = { fade.close(onDismiss) },
                    modifier = Modifier.align(Alignment.TopEnd).padding(4.dp),
                ) {
                    Icon(MeshtasticIcons.Close, contentDescription = stringResource(Res.string.close))
                }
                // The very + and - of the maps, in the corner where the maps have them.
                MapZoomControls(
                    onZoomIn = { move(BUTTON_STEP) },
                    onZoomOut = { move(1f / BUTTON_STEP) },
                    shadow = false,
                    onToggleLabels = if (hasLabels) ::toggleLabels else null,
                    labelsShown = labels,
                    modifier =
                    Modifier.align(if (buttonsOnLeft()) Alignment.BottomStart else Alignment.BottomEnd)
                        .padding(horizontal = 20.dp, vertical = 24.dp),
                )
            }
        }
    }
}

/**
 * MT_SW: the picture of the viewer: the device alone, and with a [described] drawing also that one, which grows in over
 * it when [labels] is on. Both are loaded from the start, so that the change does not wait.
 */
@Composable
private fun ViewedPicture(
    deviceHardware: DeviceHardware,
    described: String?,
    labels: Boolean,
    modifier: Modifier = Modifier,
) {
    val ms = rememberMotionMillis(PICTURE_ANIMATION_MS, UiOptions.POP_MOTION_SCALE)
    val shown by animateFloatAsState(if (labels) 1f else 0f, tween(ms, easing = FastOutSlowInEasing))
    // The picture is read and drawn after the window is already there: it grows in then, instead of popping up.
    var ready by remember { mutableStateOf(false) }
    val arrival = remember { Animatable(0f) }
    LaunchedEffect(ready) {
        if (ready) {
            repeat(PICTURE_PREPARE_FRAMES) { withFrameNanos {} }
            arrival.animateTo(1f, tween(ms, easing = FastOutSlowInEasing))
        }
    }
    Box(
        modifier.graphicsLayer {
            alpha = arrival.value
            scaleX = 1f - PICTURE_GROW * (1f - arrival.value)
            scaleY = scaleX
        },
    ) {
        DeviceHardwareImage(
            deviceHardware,
            Modifier.fillMaxSize().graphicsLayer {
                alpha = 1f - shown
                scaleX = 1f - LABELS_GROW * shown
                scaleY = scaleX
            },
            contentDescription = deviceHardware.displayName,
            full = described == null,
            sharpWhenZoomed = true,
            onLoaded = { ready = true },
        )
        if (described != null) {
            // The note stands under the described drawing and grows with it.
            Column(
                Modifier.fillMaxSize().graphicsLayer {
                    alpha = shown
                    scaleX = 1f - LABELS_GROW * (1f - shown)
                    scaleY = scaleX
                    translationY = size.height * LABELS_GROW * (1f - shown)
                },
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                AsyncImage(
                    model = rememberDeviceImageModel("$described-duzy", sharpWhenZoomed = true),
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                )
                // Room at the sides for the + and - buttons in the lower corner.
                Text(
                    text = stringResource(Res.string.device_drawing_note),
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(start = NOTE_SIDE, end = NOTE_SIDE, top = 8.dp),
                )
            }
        }
    }
}

/** Two fingers or a drag (also with the mouse) and the mouse wheel; [move] gets points from the middle. */
private fun Modifier.zoomGestures(move: (factor: Float, around: Offset, pan: Offset) -> Unit): Modifier =
    pointerInput(Unit) {
        detectTransformGestures { centroid, pan, factor, _ -> move(factor, centroid - size.center.toOffset(), pan) }
    }
        .pointerInput(Unit) {
            awaitPointerEventScope {
                while (true) {
                    val event = awaitPointerEvent()
                    val change = event.changes.firstOrNull()
                    val turn = change?.scrollDelta?.y ?: 0f
                    if (event.type == PointerEventType.Scroll && change != null && turn != 0f) {
                        val factor = if (turn < 0f) WHEEL_STEP else 1f / WHEEL_STEP
                        move(factor, change.position - size.center.toOffset(), Offset.Zero)
                        change.consume()
                    }
                }
            }
        }
