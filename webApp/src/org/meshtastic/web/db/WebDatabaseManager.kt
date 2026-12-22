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
package org.meshtastic.web.db

import kotlinx.browser.localStorage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.meshtastic.core.common.database.DatabaseManager
import org.meshtastic.core.database.DatabaseConstants
import org.meshtastic.core.database.DeviceDatabases
import org.meshtastic.core.database.MeshtasticDatabase
import org.meshtastic.core.database.SingleDatabaseProvider
import org.meshtastic.core.database.buildDbName

private const val ADDRESS_KEY = "mtsw-db:"
private const val NODE_KEY = "mtsw-node:"

/** The database a radio connected before there was one per radio keeps: the first address seen claims it. */
private const val FIRST_KEY = "mtsw-db-first"

/**
 * [DatabaseManager] over [SingleDatabaseProvider]: one database per radio, named after its address. The same radio
 * reached another way takes over its earlier database from the next connection on; nothing is merged.
 */
class WebDatabaseManager(private val provider: SingleDatabaseProvider) :
    DatabaseManager,
    DeviceDatabases {
    // Every radio's database is kept; nothing is evicted.
    override val cacheLimit: StateFlow<Int> = MutableStateFlow(DatabaseConstants.MAX_CACHE_LIMIT)

    override fun getCurrentCacheLimit(): Int = DatabaseConstants.MAX_CACHE_LIMIT

    override fun setCacheLimit(limit: Int) = Unit

    override suspend fun cachedDeviceDbCount(): Int = (0 until localStorage.length)
        .mapNotNull { localStorage.key(it) }
        .filter { it.startsWith(ADDRESS_KEY) }
        .mapNotNull { localStorage.getItem(it) }
        .distinct()
        .size
        .coerceAtLeast(1)

    override suspend fun switchActiveDatabase(address: String?) {
        val key = buildDbName(address)
        // Disconnecting keeps the last radio's data on screen.
        if (key == DatabaseConstants.DEFAULT_DB_NAME) return
        val name =
            localStorage.getItem(ADDRESS_KEY + key)
                ?: run {
                    val first = localStorage.getItem(FIRST_KEY)
                    val fresh = if (first == null) DatabaseConstants.DEFAULT_DB_NAME else key
                    if (first == null) localStorage.setItem(FIRST_KEY, key)
                    localStorage.setItem(ADDRESS_KEY + key, fresh)
                    fresh
                }
        provider.switchTo(name)
    }

    override suspend fun associateDevice(
        address: String,
        nodeNum: Int,
        deviceId: String?,
        isSessionActive: () -> Boolean,
    ) {
        if (!isSessionActive()) return
        val device = NODE_KEY + (deviceId?.takeIf { it.isNotBlank() } ?: nodeNum.toString())
        val claimed = localStorage.getItem(device)
        if (claimed == null) {
            localStorage.setItem(device, provider.currentName)
        } else if (claimed != provider.currentName) {
            localStorage.setItem(ADDRESS_KEY + buildDbName(address), claimed)
        }
    }

    @Suppress("ReturnCount")
    override suspend fun <T> withDeviceDb(
        address: String,
        includeActive: Boolean,
        createIfMissing: Boolean,
        block: suspend (MeshtasticDatabase) -> T,
    ): T? {
        val key = buildDbName(address)
        if (key == DatabaseConstants.DEFAULT_DB_NAME) return null
        // Only a radio that is shown takes over the database from before there was one per radio.
        val name =
            localStorage.getItem(ADDRESS_KEY + key)
                ?: key.takeIf { createIfMissing }?.also { localStorage.setItem(ADDRESS_KEY + key, it) }
        if (name == null || (!includeActive && name == provider.currentName)) return null
        return block(provider.database(name))
    }

    // Statistics are not copied between the databases in the browser, and no database is ever removed.
    override fun requestStatsSync(reason: String) = Unit

    override fun setProtectedAddresses(addresses: Set<String>) = Unit

    override fun hasDatabaseFor(address: String?): Boolean =
        localStorage.getItem(ADDRESS_KEY + buildDbName(address)) != null
}
