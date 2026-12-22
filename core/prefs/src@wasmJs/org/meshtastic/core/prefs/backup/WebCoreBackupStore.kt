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
package org.meshtastic.core.prefs.backup

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.flow.first
import org.meshtastic.core.datastore.CoreValues

/** The browser's core values, in the same place of the backup file as the core store elsewhere. */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class WebCoreBackupStore(private val store: CoreValues) : CoreBackupStore {
    override suspend fun read(): Map<String, Any> = store.values.first()

    // Nothing here belongs to the look, so there is never anything to remove first.
    override suspend fun write(removeWhen: ((String) -> Boolean)?, values: Map<String, Any>) = store.putAll(values)
}
