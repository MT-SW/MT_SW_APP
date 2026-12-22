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
package org.meshtastic.core.prefs.history

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.meshtastic.core.di.CoroutineDispatchers
import org.meshtastic.core.prefs.di.UiDataStore
import org.meshtastic.core.prefs.store.stringPrefsKey
import org.meshtastic.core.repository.GameScores

@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class GameScoresImpl(private val dataStore: UiDataStore, dispatchers: CoroutineDispatchers) : GameScores {
    private val scope = CoroutineScope(SupervisorJob() + dispatchers.default)

    override val best: StateFlow<Map<String, Int>> =
        dataStore.data.map { decode(it[KEY]) }.stateIn(scope, SharingStarted.Eagerly, emptyMap())

    override fun record(game: String, score: Int) {
        Logger.i { "Game $game: result $score" }
        scope.launch {
            dataStore.edit { prefs ->
                val all = decode(prefs[KEY])
                if (score > (all[game] ?: 0)) {
                    prefs[KEY] = (all + (game to score)).entries.joinToString(";") { "${it.key}=${it.value}" }
                }
            }
        }
    }

    override fun reset(game: String) {
        Logger.i { "Game $game: progress deleted" }
        scope.launch {
            dataStore.edit { prefs ->
                prefs[KEY] = (decode(prefs[KEY]) - game).entries.joinToString(";") { "${it.key}=${it.value}" }
            }
        }
    }

    private fun decode(text: String?): Map<String, Int> = text
        .orEmpty()
        .split(';')
        .mapNotNull { entry ->
            val value = entry.substringAfter('=', "").toIntOrNull()
            value?.let { entry.substringBefore('=') to it }
        }
        .toMap()

    private companion object {
        val KEY = stringPrefsKey("game_scores")
    }
}
