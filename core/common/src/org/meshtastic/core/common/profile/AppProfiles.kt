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
package org.meshtastic.core.common.profile

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import okio.BufferedSink
import okio.BufferedSource

/**
 * MT_SW: the profile this window (computer) or browser tab runs in. The main one is [MAIN] and keeps its data where it
 * always was; the extra ones have their own settings and history. Phones have only the main one.
 */
object AppProfiles {
    const val MAIN = 0

    /** Set once, before anything reads or writes data. */
    var current: Int = MAIN

    /** How this system opens a profile; null where it cannot (phones) and in the extra profiles themselves. */
    var windows: ProfileWindows? = null

    val isMain: Boolean
        get() = current == MAIN

    /** The profile of the window opened from the saved radio [slotId]. */
    fun forSlot(slotId: Int): Int = slotId + 1
}

/** Opening profiles in their own windows or tabs, and passing them what to start with. */
interface ProfileWindows {
    /** True when a profile opens in a browser tab rather than a window. */
    val opensTabs: Boolean

    /** True when the profile is open in a window or tab right now. */
    suspend fun isOpen(profile: Int): Boolean

    /**
     * Opens the window or tab of [profile]. Must be called straight from a click: a browser blocks a tab opened later.
     * The new window waits for [writeHandoff].
     */
    fun open(profile: Int)

    /** Leaves for [profile] what it starts with. */
    suspend fun writeHandoff(profile: Int, write: suspend (BufferedSink) -> Unit)

    /** Reads and removes what was left for this profile; false when nothing was left. */
    suspend fun readHandoff(read: suspend (BufferedSource) -> Unit): Boolean
}

/**
 * MT_SW: one device is used by one window or tab at a time. Phones have no [RadioClaimControls.current] and every claim
 * succeeds.
 */
interface RadioClaims {
    /** Takes the device for this window; true also when this window already has it. */
    suspend fun claim(address: String): Boolean

    fun release(address: String)

    /** The devices this window asked for and could not get, because another one has them. */
    val heldElsewhere: StateFlow<Set<String>>
}

object RadioClaimControls {
    var current: RadioClaims? = null

    val none: StateFlow<Set<String>> = MutableStateFlow(emptySet())
}
