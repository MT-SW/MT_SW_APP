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

import co.touchlab.kermit.Logger
import org.maplibre.compose.map.RenderBackend
import org.maplibre.compose.map.RenderOptions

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
    probeNativeRuntime { System.loadLibrary(MAPLIBRE_JNI_LIBRARY) }
        .also { loaded -> if (!loaded) Logger.e { "Mapa: nie wczytała się biblioteka $MAPLIBRE_JNI_LIBRARY" } }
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
