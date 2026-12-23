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
@file:Suppress("MagicNumber")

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
import org.meshtastic.core.prefs.store.booleanPrefsKey
import org.meshtastic.core.prefs.store.stringPrefsKey
import org.meshtastic.core.repository.FieldGuardPrefs
import org.meshtastic.core.repository.ReturnPlan
import org.meshtastic.core.repository.WaitingMessage

private const val FIELD = '\u001F'
private const val ROW = '\u001E'
private const val PLAN_FIELDS = 4
private const val RETRIED_KEPT = 200
private const val MESSAGE_FIELDS = 5

/** With the time to send at, which rows saved before this did not have. */
private const val MESSAGE_FIELDS_MAX = 6

@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class FieldGuardPrefsImpl(private val dataStore: UiDataStore, dispatchers: CoroutineDispatchers) : FieldGuardPrefs {
    private val scope = CoroutineScope(SupervisorJob() + dispatchers.default)

    override val plan: StateFlow<ReturnPlan?> =
        dataStore.data.map { decodePlan(it[PLAN]) }.stateIn(scope, SharingStarted.Eagerly, null)

    override val waiting: StateFlow<List<WaitingMessage>> =
        dataStore.data.map { decodeWaiting(it[WAITING]) }.stateIn(scope, SharingStarted.Eagerly, emptyList())

    override val autoRetry: StateFlow<Boolean> =
        dataStore.data.map { it[AUTO_RETRY] ?: false }.stateIn(scope, SharingStarted.Eagerly, false)

    override fun setAutoRetry(on: Boolean) {
        Logger.i { "Automatic retry: ${if (on) "on" else "off"}" }
        scope.launch { dataStore.edit { it[AUTO_RETRY] = on } }
    }

    override val retried: StateFlow<Set<Long>> =
        dataStore.data.map { decodeRetried(it[RETRIED]).toSet() }.stateIn(scope, SharingStarted.Eagerly, emptySet())

    override fun markRetried(uuid: Long) {
        scope.launch {
            dataStore.edit { prefs ->
                prefs[RETRIED] = (decodeRetried(prefs[RETRIED]) + uuid).takeLast(RETRIED_KEPT).joinToString(",")
            }
        }
    }

    private fun decodeRetried(text: String?): List<Long> = text.orEmpty().split(",").mapNotNull { it.toLongOrNull() }

    override fun setPlan(plan: ReturnPlan?) {
        // Times and steps only: the note is the user's own.
        Logger.i {
            if (plan == null) {
                "Return guard: off"
            } else {
                "Return guard: deadline ${plan.deadline}, reminded ${plan.reminded}, sent ${plan.sent}"
            }
        }
        scope.launch {
            dataStore.edit { prefs ->
                prefs[PLAN] =
                    plan
                        ?.let {
                            listOf(it.deadline, it.reminded, if (it.sent) 1 else 0, it.note.filterNot(::isSeparator))
                                .joinToString("$FIELD")
                        }
                        .orEmpty()
            }
        }
    }

    override fun add(message: WaitingMessage) = change {
        Logger.i { "Waiting messages: one added, ${it.size + 1} waiting" }
        it + message
    }

    override fun remove(id: Long) = change { all ->
        all.filterNot { it.id == id }.also { Logger.i { "Waiting messages: ${it.size} left" } }
    }

    private fun change(transform: (List<WaitingMessage>) -> List<WaitingMessage>) {
        scope.launch {
            dataStore.edit { prefs ->
                prefs[WAITING] =
                    transform(decodeWaiting(prefs[WAITING])).joinToString("$ROW") {
                        listOf(
                            it.id,
                            it.contactKey,
                            it.nodeNum,
                            it.queuedAt,
                            it.text.filterNot(::isSeparator),
                            it.sendAt,
                        )
                            .joinToString("$FIELD")
                    }
            }
        }
    }

    private fun isSeparator(c: Char) = c == FIELD || c == ROW

    private fun decodePlan(text: String?): ReturnPlan? {
        val parts = text.orEmpty().split(FIELD, limit = PLAN_FIELDS)
        val deadline = parts.firstOrNull()?.toLongOrNull()
        if (parts.size < PLAN_FIELDS || deadline == null) return null
        return ReturnPlan(deadline, parts[3], parts[1].toIntOrNull() ?: 0, parts[2] == "1")
    }

    private fun decodeWaiting(text: String?): List<WaitingMessage> = text.orEmpty().split(ROW).mapNotNull { row ->
        val parts = row.split(FIELD, limit = MESSAGE_FIELDS_MAX)
        if (parts.size < MESSAGE_FIELDS) return@mapNotNull null
        WaitingMessage(
            id = parts[0].toLongOrNull() ?: return@mapNotNull null,
            contactKey = parts[1],
            nodeNum = parts[2].toIntOrNull() ?: return@mapNotNull null,
            queuedAt = parts[3].toIntOrNull() ?: return@mapNotNull null,
            text = parts[4],
            sendAt = parts.getOrNull(MESSAGE_FIELDS)?.toLongOrNull() ?: 0,
        )
    }

    private companion object {
        val PLAN = stringPrefsKey("field_return_plan")
        val WAITING = stringPrefsKey("field_waiting_messages")

        // A setting of the person, so it is in the backups; the list of what was retried is not.
        val AUTO_RETRY = booleanPrefsKey("auto-retry-failed")
        val RETRIED = stringPrefsKey("field_retried_messages")
    }
}
