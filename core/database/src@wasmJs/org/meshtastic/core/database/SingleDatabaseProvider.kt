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

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.binding
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest

/**
 * wasmJs [DatabaseProvider]: one OPFS-backed database per radio, switched by the web `DatabaseManager`. There is no
 * cross-transport merge or eviction: `DatabaseManager` of the other platforms is built on `DataStore<Preferences>`,
 * which has no wasmJs variant. A database once opened stays open, so a write still running on it is never cut off.
 *
 * A database opens on first access, not when the graph constructs this singleton.
 */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class, binding = binding<DatabaseProvider>())
class SingleDatabaseProvider : DatabaseProvider {

    private val opened = mutableMapOf<String, MeshtasticDatabase>()

    /** The name of the database in [currentDb]. */
    var currentName: String = DatabaseConstants.DEFAULT_DB_NAME
        private set

    private val current: MutableStateFlow<MeshtasticDatabase> by lazy { MutableStateFlow(open(currentName)) }

    override val currentDb: StateFlow<MeshtasticDatabase>
        get() = current

    private fun open(name: String): MeshtasticDatabase = opened.getOrPut(name) { getDatabaseBuilder(name).build() }

    /** The database [name], opened when needed, whether or not it is the shown one. */
    fun database(name: String): MeshtasticDatabase = open(name)

    fun switchTo(name: String) {
        if (name == currentName) return
        currentName = name
        current.value = open(name)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun <T> observeCurrentDb(name: String?, query: (MeshtasticDatabase) -> Flow<T>): Flow<T> =
        current.flatMapLatest(query)

    override suspend fun <T> withReadDb(block: suspend (MeshtasticDatabase) -> T): T = block(current.value)

    override suspend fun <T> withDb(block: suspend (MeshtasticDatabase) -> T): T? = block(current.value)
}
