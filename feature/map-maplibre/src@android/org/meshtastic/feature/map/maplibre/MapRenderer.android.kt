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

package org.meshtastic.feature.map.maplibre

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import co.touchlab.kermit.Logger
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import org.maplibre.compose.map.MapEvent
import org.maplibre.compose.map.MapState
import org.maplibre.compose.map.RenderBackend
import org.maplibre.compose.map.RenderOptions
import org.meshtastic.core.common.MAP_RENDERER_FILE
import java.io.File

/**
 * MT_SW: Vulkan where it has proved itself, OpenGL ES otherwise. The library would take Vulkan wherever the system
 * claims to have it and does not fall back: on an emulator that claims it without a usable GPU the map stayed black.
 * So the first map of an installed build is a trial, noted on disk before it starts.
 */
private object MapRenderer {
    var choice by mutableStateOf<MapRendererChoice?>(null)
        private set

    var generation by mutableIntStateOf(0)
        private set

    var drewAFrame = false

    private var file: File? = null
    private var build = ""

    fun resolve(context: Context): MapRendererChoice {
        choice?.let {
            return it
        }
        build = installedBuild(context)
        val target = File(context.noBackupFilesDir, MAP_RENDERER_FILE)
        file = target
        val saved = MapRendererRecord.parse(runCatching { target.readText() }.getOrNull())
        var (decided, why) = decideMapRenderer(saved, build, vulkanBlocker(context))
        // The note must be on disk before Vulkan is touched; without it a crash would repeat for ever.
        if (decided == MapRendererChoice.Trial && !save(MapRendererRecord.TRYING)) {
            decided = MapRendererChoice.OpenGl
            why = "nie da się zapisać przebiegu próby"
        }
        Logger.i { "Mapa: rysowanie ${if (decided == MapRendererChoice.OpenGl) "OpenGL" else "Vulkan"}: $why" }
        choice = decided
        return decided
    }

    fun passed() {
        save(MapRendererRecord.VULKAN)
        Logger.i { "Mapa: próba Vulkana udana, zostaje" }
        choice = MapRendererChoice.Vulkan
    }

    fun failed(why: String) {
        if (choice == MapRendererChoice.OpenGl) return
        save(MapRendererRecord.OPENGL)
        Logger.w { "Mapa: rysowanie przełączone na OpenGL: $why" }
        choice = MapRendererChoice.OpenGl
        generation++
    }

    /** Flushed to the storage itself, so that it survives the process dying right after. */
    private fun save(state: String): Boolean = runCatching {
        checkNotNull(file).outputStream().use { out ->
            out.write(MapRendererRecord(build, state).toString().encodeToByteArray())
            out.fd.sync()
        }
    }
        .isSuccess
}

/** Changes with every installation and update, also of the same version. */
private fun installedBuild(context: Context): String {
    val info = context.packageManager.getPackageInfo(context.packageName, 0)
    val code = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) info.longVersionCode else 0L
    return "$code-${info.lastUpdateTime}"
}

/** Why this device must not try Vulkan, or null when it may. */
private fun vulkanBlocker(context: Context): String? {
    val features = context.packageManager
    return when {
        Build.VERSION.SDK_INT < Build.VERSION_CODES.P -> "Android starszy niż 9"
        // Phones are ARM; an x86 ABI means an emulator or a PC, whose Vulkan is not to be trusted.
        Build.SUPPORTED_ABIS.any { it.startsWith("x86") } -> "emulator lub komputer (x86)"
        Build.HARDWARE == "goldfish" || Build.HARDWARE == "ranchu" -> "emulator"
        !features.hasSystemFeature(PackageManager.FEATURE_VULKAN_HARDWARE_VERSION, VULKAN_1_1) ->
            "system nie zgłasza Vulkana 1.1"
        !features.hasSystemFeature(PackageManager.FEATURE_VULKAN_HARDWARE_LEVEL) -> "brak urządzenia Vulkan"
        else -> null
    }
}

@Composable
internal actual fun rememberMapRenderOptions(primary: Boolean): RenderOptions {
    val context = LocalContext.current
    // Only the primary map resolves, and so starts a trial: the others take Vulkan once it has passed.
    val choice = if (primary) MapRenderer.resolve(context) else MapRenderer.choice
    val vulkan = choice == MapRendererChoice.Vulkan || (primary && choice == MapRendererChoice.Trial)
    if (primary) mapRendererUsed = if (vulkan) "Vulkan" else "OpenGL"
    return remember(vulkan) {
        RenderOptions {
            maximumFps = MAP_MAXIMUM_FPS
            renderBackend = if (vulkan) RenderBackend.Vulkan else RenderBackend.OpenGl
        }
    }
}

/**
 * The trial passes when the map draws a frame in time and the app then lives on for a while. No frame, or an error
 * about drawing from the library, gives Vulkan up. Time only counts while the app is in front.
 */
@Composable
internal actual fun MapRendererTrial(mapState: MapState) {
    val choice = MapRenderer.choice
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    LaunchedEffect(mapState, choice) {
        if (choice == null || choice == MapRendererChoice.OpenGl) return@LaunchedEffect
        launch { MapRenderer.failed(mapDrawingErrors.filterNotNull().first()) }
        if (choice != MapRendererChoice.Trial) return@LaunchedEffect
        lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            if (!MapRenderer.drewAFrame) {
                val frame =
                    withTimeoutOrNull(FIRST_FRAME_MS) { mapState.events.first { it is MapEvent.FrameRendered } }
                if (frame == null) {
                    MapRenderer.failed("brak pierwszej klatki przez ${FIRST_FRAME_MS / MILLIS} s")
                    return@repeatOnLifecycle
                }
                MapRenderer.drewAFrame = true
            }
            delay(SURVIVE_MS)
            MapRenderer.passed()
        }
    }
}

@Composable internal actual fun mapRendererGeneration(): Int = MapRenderer.generation

private const val VULKAN_1_1 = 0x401000
private const val FIRST_FRAME_MS = 10_000L
private const val SURVIVE_MS = 10_000L
private const val MILLIS = 1000L
