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

import co.touchlab.kermit.Logger
import kotlinx.browser.localStorage
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.meshtastic.core.common.database.DatabaseManager
import org.meshtastic.core.common.di.ApplicationCoroutineScope
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.common.util.safeCatchingAll
import org.meshtastic.core.database.DatabaseConstants
import org.meshtastic.core.database.DatabaseStatsSync
import org.meshtastic.core.database.DeviceDatabases
import org.meshtastic.core.database.MeshtasticDatabase
import org.meshtastic.core.database.SingleDatabaseProvider
import org.meshtastic.core.database.buildDbName

private const val ADDRESS_KEY = "mtsw-db:"
private const val STATS_SYNC_KEY = "mtsw_db_stats_sync"
private const val STATS_SYNC_DELAY_MS = 10_000L
private const val NODE_KEY = "mtsw-node:"

/** The database a radio connected before there was one per radio keeps: the first address seen claims it. */
private const val FIRST_KEY = "mtsw-db-first"

/**
 * [DatabaseManager] over [SingleDatabaseProvider]: one database per radio, named after its address. The same radio
 * reached another way takes over its earlier database from the next connection on; nothing is merged.
 */
@Suppress("TooManyFunctions") // Both database interfaces of the app.
class WebDatabaseManager(private val provider: SingleDatabaseProvider, private val scope: ApplicationCoroutineScope) :
    DatabaseManager,
    DeviceDatabases {
    // Every radio's database is kept; nothing is evicted.
    override val cacheLimit: StateFlow<Int> = MutableStateFlow(DatabaseConstants.MAX_CACHE_LIMIT)

    private val readyAddressState = MutableStateFlow<String?>(null)
    override val readyAddress: StateFlow<String?> = readyAddressState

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
        readyAddressState.value = null
        // Disconnecting keeps the last radio's data on screen.
        if (key != DatabaseConstants.DEFAULT_DB_NAME) provider.switchTo(claimName(key))
        readyAddressState.value = address
    }

    override suspend fun databaseNameFor(address: String): String {
        val key = buildDbName(address)
        return if (key == DatabaseConstants.DEFAULT_DB_NAME) key else claimName(key)
    }

    private fun claimName(key: String): String = localStorage.getItem(ADDRESS_KEY + key)
        ?: run {
            // An extra profile has no database from before, and the unnamed one may already be open there.
            val first = localStorage.getItem(FIRST_KEY) ?: key.takeUnless { AppProfiles.isMain }
            val fresh = if (first == null) DatabaseConstants.DEFAULT_DB_NAME else key
            if (first == null) localStorage.setItem(FIRST_KEY, key)
            localStorage.setItem(ADDRESS_KEY + key, fresh)
            fresh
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

    private val statsSync = MutableStateFlow(localStorage.getItem(STATS_SYNC_KEY) != "false")
    override val statsSyncEnabled: StateFlow<Boolean> = statsSync

    override fun setStatsSyncEnabled(enabled: Boolean) {
        localStorage.setItem(STATS_SYNC_KEY, enabled.toString())
        statsSync.value = enabled
    }

    /** One statistics sync at a time. */
    private val statsSyncRun = Mutex()
    private var statsSyncWaiting: Job? = null

    override fun requestStatsSync(reason: String) {
        // Only the wait is cancelled by a newer request.
        statsSyncWaiting?.cancel()
        statsSyncWaiting = scope.launch {
            delay(STATS_SYNC_DELAY_MS)
            if (!statsSync.value) return@launch
            Logger.i { "Statistics sync: $reason" }
            scope.launch {
                safeCatchingAll { syncSharedNodeStats() }
                    .onFailure { Logger.w { "Statistics sync failed: ${it::class.simpleName}" } }
            }
        }
    }

    override suspend fun syncSharedNodeStats(): Int = statsSyncRun.withLock {
        val databases =
            (0 until localStorage.length)
                .mapNotNull { localStorage.key(it) }
                .filter { it.startsWith(ADDRESS_KEY) }
                .mapNotNull { localStorage.getItem(it) }
                .distinct()
                .map { provider.database(it) }
        var written = 0
        for (i in databases.indices) {
            for (j in i + 1 until databases.size) {
                written += DatabaseStatsSync.sync(databases[i], databases[j], requireSameRadioSettings = true)
            }
        }
        written
    }

    override fun setProtectedAddresses(addresses: Set<String>) = Unit

    override fun hasDatabaseFor(address: String?): Boolean =
        localStorage.getItem(ADDRESS_KEY + buildDbName(address)) != null
}
