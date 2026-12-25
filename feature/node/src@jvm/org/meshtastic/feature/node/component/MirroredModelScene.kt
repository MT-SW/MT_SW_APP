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
package org.meshtastic.feature.node.component

import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import co.touchlab.kermit.Logger
import dev.romainguy.kotlin.math.Float3
import io.github.erkko68.filament.Engine
import io.github.erkko68.filament.MaterialInstance
import io.github.erkko68.filament.Texture
import io.github.erkko68.filament.TextureSampler
import io.github.erkko68.filament.compose.FilamentSceneView
import io.github.erkko68.filament.compose.rememberFilamentEngine
import io.github.erkko68.filament.compose.scene.Direction
import io.github.erkko68.filament.compose.scene.DirectionalLight
import io.github.erkko68.filament.compose.scene.Environment
import io.github.erkko68.filament.compose.scene.GltfInstance
import io.github.erkko68.filament.compose.scene.LightIntensity
import io.github.erkko68.filament.compose.scene.Position
import io.github.erkko68.filament.compose.scene.ShadowConfig
import io.github.erkko68.filament.compose.scene.Shadows
import io.github.erkko68.filament.compose.scene.rememberGltfAsset
import io.github.erkko68.filament.compose.scene.rememberHdrEnvironment
import io.github.sceneview.compose.CameraState
import io.github.sceneview.compose.Lighting
import io.github.sceneview.compose.rememberCameraState
import org.meshtastic.core.model.ScreenColors
import org.meshtastic.feature.node.model.GlbBounds
import org.meshtastic.feature.node.model.ScreenGlb
import org.meshtastic.sdk.DisplayImage
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import io.github.erkko68.filament.compose.scene.CameraState as FilamentCameraState
import io.github.erkko68.filament.compose.scene.rememberCameraState as rememberFilamentCameraState

private const val ENVIRONMENT_INTENSITY = 30_000f
private const val DEGREES_PER_PIXEL = 0.3f
private const val SCROLL_ZOOM = 0.05f
private const val DEGREES_TO_RADIANS = (PI / 180.0).toFloat()

/**
 * [SceneViewerModelScene] with the live screen on the glass. SceneViewer gives no hold on its materials, so this is its
 * desktop scene declared again (same camera, gestures, lights and probe) plus the screen's quad, whose texture follows
 * [frame].
 */
@Composable
@Suppress("LongParameterList", "LongMethod")
internal fun MirroredModelScene(
    glb: ByteArray,
    bounds: GlbBounds,
    screen: GlbBounds,
    frame: DisplayImage?,
    colors: ScreenColors?,
    onError: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val engine = rememberFilamentEngine()
    val center = bounds.center
    val camera =
        key(bounds) {
            rememberCameraState(
                target = Float3(center[0], center[1], center[2]),
                distance = bounds.extent * CAMERA_DISTANCE_PER_EXTENT,
                azimuth = CAMERA_AZIMUTH_DEGREES,
                elevation = CAMERA_ELEVATION_DEGREES,
            )
        }
    val filamentCamera = rememberFilamentCameraState()
    SideEffect { orbit(camera, filamentCamera) }
    val lighting = remember { Lighting(intensity = SUN_LUX) }
    val currentOnError by rememberUpdatedState(onError)
    val quad = remember(screen) { ScreenGlb.quad(screen) }
    val model = rememberGltfAsset(key = glb, engine = engine, onError = { currentOnError() }) { glb }
    val glass =
        rememberGltfAsset(
            key = screen,
            engine = engine,
            onError = { Logger.w { "3D model: the screen's quad did not load: ${it.message}" } },
        ) {
            quad
        }

    FilamentSceneView(
        modifier = modifier.orbitInput(camera, filamentCamera),
        engine = engine,
        cameraState = filamentCamera,
        shadows = if (lighting.castShadows) Shadows.Pcf else null,
        transparent = true,
    ) {
        val hdr =
            rememberHdrEnvironment(key = STUDIO_LIGHT_PROBE, onError = { currentOnError() }) {
                resourceBytes(STUDIO_LIGHT_PROBE)
            }
        Environment(
            environment = hdr,
            intensity = ENVIRONMENT_INTENSITY * lighting.ambientIntensity,
            skyboxEnabled = false,
        )
        DirectionalLight(
            direction = Direction(lighting.direction.x, lighting.direction.y, lighting.direction.z),
            intensity = LightIntensity.LuminousPower(lighting.intensity),
            shadow = if (lighting.castShadows) ShadowConfig() else null,
        )
        GltfInstance(asset = model)
        var material by remember(glass) { mutableStateOf<MaterialInstance?>(null) }
        GltfInstance(
            asset = glass,
            castShadows = false,
            receiveShadows = false,
            onCreate = { material = instance.materialInstances.firstOrNull() },
        )
        material?.let { ScreenTexture(engine, it, frame, colors) }
    }
}

/** Binds a texture to [material] and fills it with each frame; a frame of a new size gets a new texture. */
@Composable
private fun ScreenTexture(engine: Engine, material: MaterialInstance, frame: DisplayImage?, colors: ScreenColors?) {
    if (frame == null) return
    val rgba = remember(frame, colors) { frame.screenRgba(colors) } ?: return
    val texture =
        remember(material, frame.width, frame.height) {
            Texture.Builder()
                .width(frame.width)
                .height(frame.height)
                .levels(1)
                .format(Texture.InternalFormat.SRGB8_A8)
                .build(engine)
        }
    DisposableEffect(texture) { onDispose { engine.destroy(texture) } }
    DisposableEffect(texture, rgba) {
        texture.setImage(
            engine,
            0,
            Texture.PixelBufferDescriptor(rgba, rgba.size, Texture.Format.RGBA, Texture.Type.UBYTE),
        )
        material.setParameter(
            "baseColorMap",
            texture,
            TextureSampler(
                TextureSampler.MinFilter.LINEAR,
                TextureSampler.MagFilter.LINEAR,
                TextureSampler.WrapMode.CLAMP_TO_EDGE,
            ),
        )
        onDispose {}
    }
}

private fun orbit(camera: CameraState, filament: FilamentCameraState) {
    val azimuth = camera.azimuth * DEGREES_TO_RADIANS
    val elevation = camera.elevation * DEGREES_TO_RADIANS
    val horizontal = camera.distance * cos(elevation)
    val target = camera.target
    filament.eye =
        Position(
            target.x + horizontal * sin(azimuth),
            target.y + camera.distance * sin(elevation),
            target.z + horizontal * cos(azimuth),
        )
    filament.target = Position(target.x, target.y, target.z)
}

/** Drag to turn, scroll to zoom, as SceneViewer does it. */
private fun Modifier.orbitInput(camera: CameraState, filament: FilamentCameraState): Modifier =
    this.pointerInput(camera) {
        detectDragGestures { _, drag ->
            camera.azimuth -= drag.x * DEGREES_PER_PIXEL
            camera.elevation += drag.y * DEGREES_PER_PIXEL
            orbit(camera, filament)
        }
    }
        .pointerInput(camera) {
            awaitPointerEventScope {
                while (true) {
                    val scroll = awaitPointerEvent().changes.firstOrNull()?.scrollDelta ?: continue
                    if (scroll.y != 0f) {
                        camera.distance *= 1f + scroll.y * SCROLL_ZOOM
                        orbit(camera, filament)
                    }
                }
            }
        }

private fun resourceBytes(path: String): ByteArray {
    val loader = Thread.currentThread().contextClassLoader ?: ScreenGlb::class.java.classLoader
    return requireNotNull(loader.getResourceAsStream(path)) { "Missing resource: $path" }.use { it.readBytes() }
}
