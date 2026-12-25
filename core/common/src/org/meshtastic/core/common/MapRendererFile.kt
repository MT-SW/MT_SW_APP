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

package org.meshtastic.core.common

/**
 * MT_SW, Android: the file with what the map's drawing trial found on this installation. It lives among the files the
 * system never backs up, and is not one of the settings, so no backup carries it to another device.
 */
const val MAP_RENDERER_FILE = "map-renderer.txt"

/** The state written over the file's content to have the trial run again, after "build|". */
const val MAP_RENDERER_AGAIN = "again"

/** What the map draws with in this run ("Vulkan" or "OpenGL"), null before a map was opened. Shown in the settings. */
var mapRendererInUse: String? = null
