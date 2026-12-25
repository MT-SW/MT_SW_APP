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

import android.app.ActivityManager
import android.app.ApplicationExitInfo
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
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
import org.meshtastic.core.common.mapRendererInUse
import java.io.File
import kotlin.time.TimeSource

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

    /** When the running trial began, for the times in the log. */
    private var started = TimeSource.Monotonic.markNow()

    fun sinceStart() = started.elapsedNow().inWholeMilliseconds

    private var file: File? = null
    private var build = ""

    /** Reads only: asking must not note a trial as running, no map may follow. */
    fun provenVulkan(context: Context): Boolean {
        choice?.let {
            return it == MapRendererChoice.Vulkan
        }
        val target = File(context.noBackupFilesDir, MAP_RENDERER_FILE)
        val saved = MapRendererRecord.parse(runCatching { target.readText() }.getOrNull())
        return saved?.state == MapRendererRecord.VULKAN && saved.build == installedBuild(context)
    }

    fun resolve(context: Context): MapRendererChoice {
        choice?.let {
            return it
        }
        build = installedBuild(context)
        val target = File(context.noBackupFilesDir, MAP_RENDERER_FILE)
        file = target
        val saved = MapRendererRecord.parse(runCatching { target.readText() }.getOrNull())
        Logger.i {
            "Mapa: sprawdzenie rysowania: ${deviceFacts(context)}; zapisany wynik ${saved?.state ?: "brak"}, " +
                "z tej samej instalacji ${saved?.build == build}"
        }
        if (saved?.build == build && saved.state == MapRendererRecord.TRYING) logLastExit(context)
        var (decided, why) = decideMapRenderer(saved, build, vulkanBlocker(context))
        // The note must be on disk before Vulkan is touched; without it a crash would repeat for ever.
        if (decided == MapRendererChoice.Trial && !save(MapRendererRecord.TRYING)) {
            decided = MapRendererChoice.OpenGl
            why = "nie da się zapisać przebiegu próby"
        }
        Logger.i { "Mapa: rysowanie ${if (decided == MapRendererChoice.OpenGl) "OpenGL" else "Vulkan"}: $why" }
        started = TimeSource.Monotonic.markNow()
        choice = decided
        return decided
    }

    fun passed() {
        save(MapRendererRecord.VULKAN)
        Logger.i { "Mapa: próba Vulkana udana po ${sinceStart()} ms, zostaje" }
        choice = MapRendererChoice.Vulkan
    }

    fun failed(why: String) {
        if (choice == MapRendererChoice.OpenGl) return
        save(MapRendererRecord.OPENGL)
        Logger.w { "Mapa: rysowanie przełączone na OpenGL po ${sinceStart()} ms: $why" }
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

/** What the choice is made from, and the graphics the system declares; nothing about the person. */
private fun deviceFacts(context: Context): String {
    val manager = context.packageManager
    val vulkan =
        manager.systemAvailableFeatures
            .firstOrNull { it.name == PackageManager.FEATURE_VULKAN_HARDWARE_VERSION }
            ?.version ?: 0
    return "Android ${Build.VERSION.SDK_INT}, ${Build.MANUFACTURER} ${Build.MODEL}, układ ${Build.HARDWARE}, " +
        "ABI ${Build.SUPPORTED_ABIS.joinToString()}, Vulkan ${vulkan shr MAJOR_SHIFT}." +
        "${(vulkan shr MINOR_SHIFT) and MINOR_MASK}, urządzenie Vulkan " +
        "${manager.hasSystemFeature(PackageManager.FEATURE_VULKAN_HARDWARE_LEVEL)}"
}

/** How the process that was trying ended, where the system says (Android 11 and newer). */
private fun logLastExit(context: Context) {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) return
    runCatching {
        val manager = context.getSystemService(ActivityManager::class.java)
        manager.getHistoricalProcessExitReasons(context.packageName, 0, 1).firstOrNull()?.let { exit ->
            val kind =
                when (exit.reason) {
                    ApplicationExitInfo.REASON_ANR -> "nie odpowiadała (ANR)"
                    ApplicationExitInfo.REASON_CRASH -> "wysypanie"
                    ApplicationExitInfo.REASON_CRASH_NATIVE -> "wysypanie w części natywnej"
                    ApplicationExitInfo.REASON_LOW_MEMORY -> "brak pamięci"
                    ApplicationExitInfo.REASON_USER_REQUESTED -> "zamknięta przez użytkownika"
                    else -> "inny powód"
                }
            Logger.w { "Mapa: aplikacja skończyła się w trakcie próby: $kind (kod ${exit.reason})" }
        }
    }.onFailure { Logger.w(it) { "Mapa: nie udało się odczytać, jak skończyła się aplikacja" } }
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
internal actual fun rememberMapUsesProvenVulkan(): Boolean {
    val context = LocalContext.current
    return remember { MapRenderer.provenVulkan(context) }
}

@Composable
internal actual fun rememberMapRenderOptions(primary: Boolean): RenderOptions {
    val context = LocalContext.current
    // Only the primary map resolves, and so starts a trial: the others take Vulkan once it has passed.
    val choice = if (primary) MapRenderer.resolve(context) else MapRenderer.choice
    val vulkan = choice == MapRendererChoice.Vulkan || (primary && choice == MapRendererChoice.Trial)
    if (primary) mapRendererUsed = if (vulkan) "Vulkan" else "OpenGL"
    // A small map alone must not say what the main one draws with, unless no main map has been open.
    if (primary || mapRendererInUse == null) mapRendererInUse = if (vulkan) "Vulkan" else "OpenGL"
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
    DisposableEffect(mapState) {
        onDispose {
            if (MapRenderer.choice == MapRendererChoice.Trial) {
                Logger.i { "Mapa: mapa zamknięta przed końcem próby Vulkana, próba będzie dokończona" }
            }
        }
    }
    LaunchedEffect(mapState, choice) {
        if (choice == null || choice == MapRendererChoice.OpenGl) return@LaunchedEffect
        launch { MapRenderer.failed(mapDrawingErrors.filterNotNull().first().take(ERROR_LENGTH)) }
        if (choice != MapRendererChoice.Trial) return@LaunchedEffect
        lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            Logger.i { "Mapa: próba Vulkana trwa, pierwsza klatka już była: ${MapRenderer.drewAFrame}" }
            if (!MapRenderer.drewAFrame) {
                val frame =
                    withTimeoutOrNull(FIRST_FRAME_MS) { mapState.events.first { it is MapEvent.FrameRendered } }
                if (frame == null) {
                    MapRenderer.failed("brak pierwszej klatki przez ${FIRST_FRAME_MS / MILLIS} s")
                    return@repeatOnLifecycle
                }
                MapRenderer.drewAFrame = true
                Logger.i { "Mapa: próba Vulkana, pierwsza klatka po ${MapRenderer.sinceStart()} ms" }
            }
            delay(SURVIVE_MS)
            MapRenderer.passed()
        }
    }
}

@Composable internal actual fun mapRendererGeneration(): Int = MapRenderer.generation

private const val VULKAN_1_1 = 0x401000
private const val MAJOR_SHIFT = 22
private const val MINOR_SHIFT = 12
private const val MINOR_MASK = 0x3ff
private const val ERROR_LENGTH = 300
private const val FIRST_FRAME_MS = 10_000L
private const val SURVIVE_MS = 10_000L
private const val MILLIS = 1000L
