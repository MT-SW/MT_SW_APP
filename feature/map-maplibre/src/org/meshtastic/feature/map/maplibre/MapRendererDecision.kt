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

import kotlinx.coroutines.flow.MutableStateFlow
import org.meshtastic.core.common.MAP_RENDERER_AGAIN

/** How the Android map draws: [Trial] is Vulkan that has not proved itself on this installation yet. */
internal enum class MapRendererChoice {
    Trial,
    Vulkan,
    OpenGl,
}

/** What is written down between launches: which installed build it is about and how far it got. */
internal data class MapRendererRecord(val build: String, val state: String) {
    override fun toString() = "$build$SEPARATOR$state"

    companion object {
        const val TRYING = "trying"
        const val VULKAN = "vulkan"
        const val OPENGL = "opengl"
        const val AGAIN = MAP_RENDERER_AGAIN
        private const val SEPARATOR = '|'

        fun parse(text: String?): MapRendererRecord? = text
            ?.split(SEPARATOR)
            ?.takeIf { it.size == 2 }
            ?.let { (build, state) -> MapRendererRecord(build, state) }
    }
}

/**
 * The choice and why, for the log. [blocker] names a reason this device must not try Vulkan at all. A new build tries
 * again; a trial that was started and never finished means the app died during it. Anything unclear is OpenGL.
 */
internal fun decideMapRenderer(
    saved: MapRendererRecord?,
    build: String,
    blocker: String?,
): Pair<MapRendererChoice, String> = when {
    blocker != null -> MapRendererChoice.OpenGl to blocker
    saved == null || saved.build != build -> MapRendererChoice.Trial to "nowa wersja, próba Vulkana"
    saved.state == MapRendererRecord.AGAIN -> MapRendererChoice.Trial to "ponowna próba na życzenie"
    saved.state == MapRendererRecord.VULKAN -> MapRendererChoice.Vulkan to "Vulkan sprawdzony wcześniej"
    saved.state == MapRendererRecord.TRYING -> MapRendererChoice.OpenGl to "poprzednia próba Vulkana nie dobiegła końca"
    else -> MapRendererChoice.OpenGl to "wcześniejsza próba Vulkana się nie udała"
}

/** The graphics API the map was last set up with, where the app chooses it; named in the log's start times. */
internal var mapRendererUsed = "domyślny"

/** The latest error from the map library that speaks of its drawing, for the trial to act on. */
internal val mapDrawingErrors = MutableStateFlow<String?>(null)

internal fun isMapDrawingError(message: String): Boolean =
    listOf("vulkan", "cannot present", "android map surface").any { message.contains(it, ignoreCase = true) }
