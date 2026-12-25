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
package org.meshtastic.core.prefs.radio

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
import org.meshtastic.core.common.util.normalizeAddress
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.di.CoroutineDispatchers
import org.meshtastic.core.prefs.di.RadioDataStore
import org.meshtastic.core.prefs.store.PrefsSnapshot
import org.meshtastic.core.prefs.store.intPrefsKey
import org.meshtastic.core.prefs.store.stringPrefsKey
import org.meshtastic.core.repository.RadioSlot
import org.meshtastic.core.repository.RadioSlotsPrefs

private const val PICK_MAX_MS = 60_000L

/**
 * Saved radios of the connection center. They are not part of the settings backup: an address is tied to the device
 * that reached the radio (a Bluetooth address on one phone means nothing on another), so a restored list would point
 * nowhere. The radio saved before this existed is read as radio 1 until the list is first written.
 */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class RadioSlotsPrefsImpl(private val dataStore: RadioDataStore, dispatchers: CoroutineDispatchers) : RadioSlotsPrefs {
    private val scope = CoroutineScope(SupervisorJob() + dispatchers.default)

    private val state: StateFlow<Pair<List<RadioSlot>, Int?>> =
        dataStore.data
            .map { prefs ->
                val slots = current(prefs)
                val selected = prefs[KEY_SELECTED]?.takeIf { id -> slots.any { it.id == id } }
                slots to (selected ?: slots.firstOrNull()?.id)
            }
            .stateIn(scope, SharingStarted.Eagerly, emptyList<RadioSlot>() to null)

    override val slots: StateFlow<List<RadioSlot>> =
        state.map { it.first }.stateIn(scope, SharingStarted.Eagerly, emptyList())

    override val selectedId: StateFlow<Int?> = state.map { it.second }.stateIn(scope, SharingStarted.Eagerly, null)

    override val offIds: StateFlow<Set<Int>> =
        dataStore.data.map { prefs -> decodeIds(prefs[KEY_OFF]) }.stateIn(scope, SharingStarted.Eagerly, emptySet())

    override suspend fun setOff(id: Int, off: Boolean) {
        dataStore.edit { prefs ->
            val next = decodeIds(prefs[KEY_OFF]).let { if (off) it + id else it - id }
            if (next.isEmpty()) prefs.remove(KEY_OFF) else prefs[KEY_OFF] = next.sorted().joinToString(",")
        }
    }

    // Kept in memory only: it counts for the pick that was just made.
    private var picked: Int? = null
    private var pickedAt = 0L

    override fun pickForNext(id: Int) {
        picked = id
        pickedAt = nowMillis
    }

    override fun nextPick(): Int? = picked?.takeIf { nowMillis - pickedAt <= PICK_MAX_MS }

    override fun clearNextPick() {
        picked = null
    }

    override suspend fun put(address: String, name: String?, id: Int?): Int? {
        var used: Int? = null
        dataStore.edit { prefs ->
            val current = current(prefs)
            val key = normalizeAddress(address)
            // The same device is found by its normalized address, so another way of writing it is still the same one.
            val target = id ?: current.firstOrNull { normalizeAddress(it.address) == key }?.id ?: freeId(current)
            if (target == null || target !in 1..RadioSlotsPrefs.MAX_SLOTS) return@edit
            // The device is saved once: when it sat in another place, it moves to [target] and that place is freed.
            val moved = current.filter { it.id != target && normalizeAddress(it.address) == key }.map { it.id }
            val replaced = current.firstOrNull { it.id == target }
            val next =
                (current.filterNot { it.id == target || it.id in moved } + RadioSlot(target, address, name)).sortedBy {
                    it.id
                }
            prefs[KEY_SLOTS] = RadioSlotsCodec.encode(next)
            if (moved.isNotEmpty()) {
                val off = decodeIds(prefs[KEY_OFF]) - moved.toSet()
                if (off.isEmpty()) prefs.remove(KEY_OFF) else prefs[KEY_OFF] = off.sorted().joinToString(",")
            }
            if (prefs[KEY_SELECTED] == null || current.isEmpty()) prefs[KEY_SELECTED] = target
            Logger.i {
                when {
                    replaced == null -> "Miejsca urządzeń: urządzenie zapisane w wolnym miejscu $target"
                    normalizeAddress(replaced.address) == key -> "Miejsca urządzeń: miejsce $target odświeżone"
                    else -> "Miejsca urządzeń: miejsce $target nadpisane nowym urządzeniem"
                } + if (moved.isNotEmpty()) ", urządzenie przeniesione z miejsca ${moved.joinToString()}" else ""
            }
            used = target
        }
        return used
    }

    override suspend fun remove(id: Int) {
        dataStore.edit { prefs ->
            val current = current(prefs)
            Logger.i { "Miejsca urządzeń: miejsce $id usunięte" }
            val next = current.filterNot { it.id == id }
            // Written even when empty, so an emptied list is not read as "never written" and migrated back.
            prefs[KEY_SLOTS] = RadioSlotsCodec.encode(next)
            val off = decodeIds(prefs[KEY_OFF]) - id
            if (off.isEmpty()) prefs.remove(KEY_OFF) else prefs[KEY_OFF] = off.sorted().joinToString(",")
            if (prefs[KEY_SELECTED] == id || next.none { it.id == prefs[KEY_SELECTED] }) {
                next.firstOrNull()?.let { prefs[KEY_SELECTED] = it.id } ?: prefs.remove(KEY_SELECTED)
            }
        }
    }

    override suspend fun select(id: Int) {
        dataStore.edit { prefs ->
            if (current(prefs).any { it.id == id }) prefs[KEY_SELECTED] = id
        }
    }

    private fun current(prefs: PrefsSnapshot): List<RadioSlot> {
        val stored = prefs[KEY_SLOTS]
        return if (stored != null) {
            RadioSlotsCodec.decode(stored)
        } else {
            RadioSlotsCodec.effective(
                stored = emptyList(),
                legacyAddress = prefs[RadioPrefsImpl.KEY_DEV_ADDR_PREF],
                legacyName = prefs[RadioPrefsImpl.KEY_DEV_NAME_PREF],
            )
        }
    }

    private fun decodeIds(text: String?): Set<Int> = text
        .orEmpty()
        .split(',')
        .mapNotNull { it.trim().toIntOrNull() }
        .filter { it in 1..RadioSlotsPrefs.MAX_SLOTS }
        .toSet()

    private fun freeId(slots: List<RadioSlot>): Int? =
        (1..RadioSlotsPrefs.MAX_SLOTS).firstOrNull { id -> slots.none { it.id == id } }

    companion object {
        val KEY_SLOTS = stringPrefsKey("radio-slots")
        val KEY_SELECTED = intPrefsKey("radio-slot-selected")
        val KEY_OFF = stringPrefsKey("radio-slots-off")
    }
}
