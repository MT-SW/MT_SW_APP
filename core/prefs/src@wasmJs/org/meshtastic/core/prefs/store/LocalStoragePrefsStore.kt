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
package org.meshtastic.core.prefs.store

import kotlinx.browser.localStorage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

/**
 * Backed by the browser's `localStorage` — a synchronous, built-in key-value string store, so (unlike core:database's
 * OPFS story) no Worker or npm dependency is needed here at all.
 *
 * Every domain's store gets its own [namespace] prefix on every localStorage key, matching the file-per-domain
 * isolation the real `DataStore<Preferences>` instances get on android/jvm/iOS (one file per domain, named in
 * `PrefsDomains`).
 *
 * Reads are live: [LocalStorageSnapshot] holds no cached state, it re-reads `localStorage` on every
 * [PrefsSnapshot.get]/[PrefsSnapshot.contains] call. [revision] exists purely to give [data] a *new* emission after
 * every [edit] — `LocalStorageSnapshot` has no `equals` override, so each freshly-constructed instance is unequal by
 * reference to the last, which is exactly what [MutableStateFlow] needs to avoid conflating the update away.
 *
 * Same-tab writes are reflected immediately. A write from another browser tab is not observed: [data] does not listen
 * for `storage` events.
 */
internal class LocalStoragePrefsStore(private val namespace: String) : PrefsStore {
    private val revision = MutableStateFlow(LocalStorageSnapshot(namespace))

    override val data: Flow<PrefsSnapshot> = revision

    override suspend fun edit(transform: (PrefsSnapshot.Editor) -> Unit) {
        transform(LocalStorageEditor(namespace))
        revision.value = LocalStorageSnapshot(namespace)
    }
}

private class LocalStorageSnapshot(private val namespace: String) : PrefsSnapshot {
    override fun <T> get(key: PrefsKey<T>): T? = decode(localStorage.getItem(storageKey(namespace, key)), key.type)

    override fun contains(key: PrefsKey<*>): Boolean = localStorage.getItem(storageKey(namespace, key)) != null

    override fun asMap(): Map<PrefsKey<*>, Any> = readAll(namespace)
}

private class LocalStorageEditor(private val namespace: String) : PrefsSnapshot.Editor {
    override fun <T> get(key: PrefsKey<T>): T? = decode(localStorage.getItem(storageKey(namespace, key)), key.type)

    override fun contains(key: PrefsKey<*>): Boolean = localStorage.getItem(storageKey(namespace, key)) != null

    override fun <T> set(key: PrefsKey<T>, value: T) {
        localStorage.setItem(storageKey(namespace, key), encode(value, key.type))
        localStorage.setItem(typeKey(namespace, key.name), key.type.name)
    }

    override fun <T> remove(key: PrefsKey<T>) {
        localStorage.removeItem(storageKey(namespace, key))
        localStorage.removeItem(typeKey(namespace, key.name))
    }

    override fun asMap(): Map<PrefsKey<*>, Any> = readAll(namespace)
}

private fun storageKey(namespace: String, key: PrefsKey<*>): String = "$namespace:${key.name}"

// localStorage holds only text, so each value's type is kept beside it for [readAll] (settings backups, key families).
private fun typeKey(namespace: String, name: String): String = "type!$namespace:$name"

private fun readAll(namespace: String): Map<PrefsKey<*>, Any> {
    val prefix = "$namespace:"
    val names = (0 until localStorage.length).mapNotNull { localStorage.key(it) }.filter { it.startsWith(prefix) }
    return buildMap {
        for (stored in names) {
            val name = stored.removePrefix(prefix)
            val saved = localStorage.getItem(typeKey(namespace, name))
            val type = PrefsKeyType.entries.firstOrNull { it.name == saved } ?: PrefsKeyType.STRING
            val key = PrefsKey<Any>(name, type)
            val value: Any? = decode(localStorage.getItem(stored), type)
            if (value != null) put(key, value)
        }
    }
}

// Matches the '|'-joined convention UiPrefsImpl's own firmwareUpdateNotificationKeys already uses for a
// Set<String>-shaped preference — reusing it here rather than inventing a new serialization format. As there, a set
// element containing '|' itself would corrupt round-tripping; no current preference stores one.
private const val SET_DELIMITER = "|"

// A value that fails to parse as its key's type reads as absent.
@Suppress("UNCHECKED_CAST")
private fun <T> decode(raw: String?, type: PrefsKeyType): T? {
    if (raw == null) return null
    val value: Any? =
        when (type) {
            PrefsKeyType.BOOLEAN -> raw.toBooleanStrictOrNull()
            PrefsKeyType.INT -> raw.toIntOrNull()
            PrefsKeyType.LONG -> raw.toLongOrNull()
            PrefsKeyType.DOUBLE -> raw.toDoubleOrNull()
            PrefsKeyType.STRING -> raw
            PrefsKeyType.STRING_SET -> raw.split(SET_DELIMITER).filter(String::isNotEmpty).toSet()
        }
    return value as T?
}

@Suppress("UNCHECKED_CAST")
private fun <T> encode(value: T, type: PrefsKeyType): String = when (type) {
    PrefsKeyType.STRING_SET -> (value as Set<String>).joinToString(SET_DELIMITER)
    else -> value.toString()
}
