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
@file:Suppress("LongMethod", "TooManyFunctions")

package org.meshtastic.feature.map.maplibre

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import co.touchlab.kermit.Logger
import org.maplibre.compose.MaplibreComposable
import org.maplibre.compose.camera.CameraPosition
import org.maplibre.compose.map.DefaultMapRuntime
import org.maplibre.compose.map.MapState
import org.maplibre.compose.map.rememberMapState
import org.maplibre.compose.style.BaseStyle

// ktfmt puts the two annotations on a line of their own, ktlint wants one space: the formatter wins.
@Suppress("ktlint:standard:function-type-modifier-spacing", "FunctionTypeModifierSpacing")
internal typealias MapContent =
    @Composable @MaplibreComposable
    () -> Unit

/**
 * MT_SW, iPhone only: the main map is kept after its screen is left, so going back does not build it again. Off the
 * screen it has no view and no layers: nothing is drawn or fetched for it. It is made when the map is first opened (not
 * with the app) and let go when the system runs short of memory.
 */
internal object KeptMap {
    private var state: MapState? = null
    private var onScreen = 0
    private var releaseWhenLeft = false
    private var drawn: MapState? = null
    private var watching = false

    /** What the map draws: always the newest from the screen, not what it was when the map was made. */
    var content by mutableStateOf<MapContent>({})

    fun take(baseStyle: BaseStyle, camera: CameraPosition): MapState {
        if (!watching) {
            watching = true
            watchLowMemory(::lowMemory)
        }
        state
            ?.takeUnless { it.isClosed }
            ?.let {
                Logger.withTag("MapDrawn").i { "map memory: the kept map is used" }
                return it
            }
        Logger.withTag("MapDrawn").i { "map memory: a new map is made" }
        return DefaultMapRuntime.instance
            .createMapState(baseStyle = baseStyle, cameraPosition = camera) { content() }
            .also { state = it }
    }

    fun entered() {
        onScreen++
    }

    fun left() {
        onScreen--
        if (onScreen <= 0 && releaseWhenLeft) release()
    }

    /** True once [map] is the kept one and has been shown: it comes back without a waiting circle. */
    fun wasShown(map: MapState): Boolean = drawn === map

    fun shown(map: MapState) {
        if (map === state) drawn = map
    }

    private fun lowMemory() {
        if (onScreen > 0) releaseWhenLeft = true else release()
    }

    private fun release() {
        val map = state ?: return
        Logger.withTag("MapDrawn").i { "map memory: released, the system is short of memory" }
        state = null
        drawn = null
        releaseWhenLeft = false
        content = {}
        map.close()
    }
}

/** The state of the main map: kept between visits on the iPhone, elsewhere as long as its screen. */
@Composable
internal fun rememberMainMapState(
    baseStyle: BaseStyle,
    initialCameraPosition: CameraPosition,
    content: MapContent,
): MapState {
    if (!mapUnderCover) {
        return key(mapRendererGeneration()) {
            rememberMapState(baseStyle = baseStyle, initialCameraPosition = initialCameraPosition, content = content)
        }
    }
    val map = remember { KeptMap.take(baseStyle, initialCameraPosition) }
    SideEffect {
        KeptMap.content = content
        map.style.asMutable?.baseStyle = baseStyle
    }
    DisposableEffect(map) {
        KeptMap.entered()
        onDispose { KeptMap.left() }
    }
    return map
}
