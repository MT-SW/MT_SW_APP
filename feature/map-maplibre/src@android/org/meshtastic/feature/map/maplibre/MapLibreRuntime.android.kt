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

import android.os.Build
import android.os.Process
import co.touchlab.kermit.Logger
import org.maplibre.compose.map.RenderBackend
import org.maplibre.compose.map.RenderOptions
import kotlin.time.TimeSource

/**
 * The JNI shim MapLibre Compose loads before its first frame.
 *
 * The name `org.maplibre.nativeffi.internal.c.Jni` loads, and the `jni/` entry of
 * `org.maplibre.nativeffi:maplibre-native-ffi-android`. It is the shim rather than the 13 MB engine because the shim's
 * `DT_NEEDED` pulls the engine in behind it, so one load answers for both. **Re-check this name when maplibre-compose
 * is bumped** — a rename upstream would make the probe fail closed and hide the map on every device.
 */
private const val MAPLIBRE_JNI_LIBRARY = "maplibre-native-ffi-jni"

private val runtimeAvailable: Boolean by lazy {
    // System.loadLibrary is process-wide and idempotent, so MapLibre's own load later finds this one already done.
    val start = TimeSource.Monotonic.markNow()
    probeNativeRuntime { System.loadLibrary(MAPLIBRE_JNI_LIBRARY) }
        .also { loaded ->
            if (!loaded) Logger.e { "Mapa: nie wczytała się biblioteka $MAPLIBRE_JNI_LIBRARY" }
            // An x86 device running the ARM engine through translation shows here: the first ABI the device names
            // differs from the architecture the process runs as.
            Logger.i {
                "Mapa: silnik wczytany w ${start.elapsedNow().inWholeMilliseconds} ms, urządzenie " +
                    "${Build.SUPPORTED_ABIS.joinToString()}, proces ${System.getProperty("os.arch")}, " +
                    "64-bit ${Process.is64Bit()}"
            }
        }
}

internal actual fun isMapLibreRuntimeAvailable(): Boolean = runtimeAvailable

/**
 * MT_SW: OpenGL ES on every Android device. The library would pick Vulkan wherever the system claims to have it, and
 * does not fall back: on an emulator that claims it without a usable GPU the map stayed black ("No Vulkan compatible
 * GPU").
 */
internal actual fun mapRenderOptions(maximumFps: Int): RenderOptions = RenderOptions {
    this.maximumFps = maximumFps
    renderBackend = RenderBackend.OpenGl
}

internal actual val mapBuiltAfterScreen: Boolean = true
