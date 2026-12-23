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
package org.meshtastic.core.ui.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

/** The camera view needs a camera and motion sensors: offered on touch devices, not on a computer. */
@Composable actual fun rememberMeshHudSupported(): Boolean = remember { hasCameraAndSensors() }

private fun hasCameraAndSensors(): Boolean = js(
    "!!(navigator.mediaDevices && navigator.mediaDevices.getUserMedia) && " +
        "typeof DeviceOrientationEvent !== 'undefined' && navigator.maxTouchPoints > 0",
)
