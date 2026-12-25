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
package org.meshtastic.core.database

/** The database of every saved radio, also of one that is not shown (MT_SW): what background collection writes to. */
interface DeviceDatabases {
    /**
     * Runs [block] on the database of the radio [address]. Null when there is none ([createIfMissing] makes it), or
     * when it is the shown one and [includeActive] is false.
     */
    suspend fun <T> withDeviceDb(
        address: String,
        includeActive: Boolean = false,
        createIfMissing: Boolean = false,
        block: suspend (MeshtasticDatabase) -> T,
    ): T?

    /** The name of the database that keeps the data of the radio [address]. */
    suspend fun databaseNameFor(address: String): String = buildDbName(address)

    fun requestStatsSync(reason: String)

    /** Addresses of the saved radios, whose databases must not be removed. */
    fun setProtectedAddresses(addresses: Set<String>)
}
