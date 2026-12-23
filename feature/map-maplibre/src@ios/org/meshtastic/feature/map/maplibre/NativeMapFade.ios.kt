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

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.graphics.CompositingStrategy
import kotlinx.cinterop.ExperimentalForeignApi
import org.maplibre.compose.map.MapState
import org.maplibre.compose.map.MaplibreMapView
import platform.UIKit.UIApplication
import platform.UIKit.UIColor
import platform.UIKit.UIView
import platform.UIKit.UIWindow
import platform.UIKit.UIWindowScene

/*
 * On the iPhone the map is a view of the system lying under the app's own drawing, seen through a hole cut in it. With
 * the usual way of fading, the box is first drawn aside and the hole stays in that copy: the map was not there at all
 * until the fade ended, and then jumped in. So the drawing fades piece by piece, and the map view is faded by itself,
 * with the same value.
 */
internal actual val mapFadeStrategy: CompositingStrategy = CompositingStrategy.ModulateAlpha

/** A screen still fading in covers the hole the same way, so the map starts after it. */
internal actual val mapFadeWaitsForScreen: Boolean = true

@OptIn(ExperimentalForeignApi::class)
@Composable
internal actual fun NativeMapFade(mapState: MapState, alpha: () -> Float) {
    // The same colour as the ground with the waiting circle (MapStage): with another one the fade went darker halfway.
    val background = MaterialTheme.colorScheme.surfaceContainer
    val behind by
        rememberUpdatedState(
            UIColor(
                red = background.red.toDouble(),
                green = background.green.toDouble(),
                blue = background.blue.toDouble(),
                alpha = 1.0,
            ),
        )
    LaunchedEffect(mapState) {
        var views = emptyList<UIView>()
        do {
            withFrameNanos {}
            val value = alpha()
            // The view appears a little after the screen, so it is looked for until it is there.
            if (views.isEmpty() || views.any { it.window == null }) views = mapViews()
            views.forEach { view ->
                view.superview?.backgroundColor = behind
                view.alpha = value.toDouble()
            }
        } while (value < 1f || views.isEmpty())
    }
}

private fun mapViews(): List<UIView> {
    val found = mutableListOf<UIView>()
    fun search(view: UIView) {
        if (view is MaplibreMapView) found += view else view.subviews.forEach { search(it as UIView) }
    }
    UIApplication.sharedApplication.connectedScenes
        .filterIsInstance<UIWindowScene>()
        .flatMap { it.windows }
        .forEach { search(it as UIWindow) }
    return found
}
