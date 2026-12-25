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
package org.meshtastic.core.repository

/** What an extra profile has to do with its device once the app is up. */
data class ProfileStart(val address: String, val name: String?)

/** MT_SW: passes a device, and optionally the main profile's settings and history, to an extra profile. */
interface ProfileHandoffOperations {
    /** In the main profile: leaves for [profile] the device and, with [copyFromMain], the settings and history. */
    suspend fun prepare(profile: Int, address: String, name: String?, copyFromMain: Boolean)

    /**
     * In the main profile: connects the device again when its window ended or did not start; [shown] also shows it,
     * [read] marks its waiting messages as read, because the window had a copy of them.
     */
    suspend fun takeBack(address: String, shown: Boolean, read: Boolean)

    /** In the extra profile, before anything is shown: brings in what was left. Null when nothing was. */
    suspend fun apply(): ProfileStart?

    /** In the extra profile, after the app is up: saves and connects the device. */
    suspend fun connect(start: ProfileStart)

    /** In an extra profile, does what the main window asks: close, or disconnect and close. Never returns there. */
    suspend fun obey()
}
