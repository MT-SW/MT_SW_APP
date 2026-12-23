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
package org.meshtastic.core.ui.component

import kotlin.native.runtime.GC
import kotlin.native.runtime.NativeRuntimeApi

private const val BYTES_PER_MB = 1024L * 1024L

// The objects of the app as they stood after the last cleaning, and how many cleanings there have been.
@OptIn(NativeRuntimeApi::class, ExperimentalStdlibApi::class)
internal actual fun memorySnapshot(): MemorySnapshot? {
    val info = GC.lastGCInfo
    val heap = info?.memoryUsageAfter?.get("heap")?.totalObjectsSizeBytes
    return if (info == null || heap == null) null else MemorySnapshot(heap / BYTES_PER_MB, info.epoch)
}
