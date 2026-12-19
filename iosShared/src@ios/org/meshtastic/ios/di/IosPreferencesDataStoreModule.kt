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
package org.meshtastic.ios.di

import androidx.datastore.core.DataStore
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.emptyPreferences
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import okio.FileSystem
import okio.Path
import okio.Path.Companion.toPath
import org.meshtastic.core.database.iosDataDir
import org.meshtastic.core.datastore.di.CorePreferencesDataStore
import org.meshtastic.core.datastore.di.DataStoreScope
import org.meshtastic.core.datastore.di.ProtoStorePaths
import org.meshtastic.core.datastore.di.asCorePreferencesDataStore
import org.meshtastic.core.prefs.di.PrefsNames
import org.meshtastic.core.prefs.di.PrefsStoreFactory
import org.meshtastic.core.prefs.store.PrefsStore
import org.meshtastic.core.prefs.store.asPrefsStore

private fun datastoreDir(): String {
    val dir = iosDataDir() + "/datastore"
    FileSystem.SYSTEM.createDirectories(dir.toPath())
    return dir
}

/**
 * iPhone/iPad [PrefsStoreFactory]: one `<name>.preferences_pb` file per preference domain under the data directory.
 * The file names are on-disk identities (the same stems the shared [PrefsNames] keeps for desktop): changing one
 * orphans existing user data.
 */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class IosPrefsStoreFactory(private val scope: DataStoreScope) : PrefsStoreFactory {
    override fun create(names: PrefsNames): PrefsStore = prefsStore(names.desktop, scope).asPrefsStore()
}

/** iPhone/iPad [ProtoStorePaths]: the proto files (`local_config.pb` and the others) under the data directory. */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class IosProtoStorePaths : ProtoStorePaths {
    override fun pathFor(fileName: String): Path = "${datastoreDir()}/$fileName".toPath()
}

/** The preferences store the shared core keeps on every platform, in `core_preferences.preferences_pb`. */
@ContributesTo(AppScope::class)
@BindingContainer
object IosPreferencesDataStoreModule {
    @Provides
    @SingleIn(AppScope::class)
    fun corePreferencesDataStore(scope: DataStoreScope): CorePreferencesDataStore =
        prefsStore("core_preferences", scope).asCorePreferencesDataStore()
}

/** [name] is an on-disk identity — changing it orphans existing user data. */
private fun prefsStore(name: String, scope: DataStoreScope): DataStore<Preferences> =
    PreferenceDataStoreFactory.createWithPath(
        corruptionHandler = ReplaceFileCorruptionHandler(produceNewData = { emptyPreferences() }),
        scope = scope,
        produceFile = { "${datastoreDir()}/$name.preferences_pb".toPath() },
    )
