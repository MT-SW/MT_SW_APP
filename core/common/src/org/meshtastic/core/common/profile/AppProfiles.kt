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
package org.meshtastic.core.common.profile

import kotlinx.atomicfu.locks.SynchronizedObject
import kotlinx.atomicfu.locks.synchronized
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import okio.BufferedSink
import okio.BufferedSource

/**
 * MT_SW: the profile this window (computer) or browser tab runs in. The main one is [MAIN] and keeps its data where it
 * always was; the extra ones have their own settings and history. Phones have only the main one.
 */
object AppProfiles {
    const val MAIN = 0

    /** The highest profile number there can be. */
    const val LAST = 9

    /** Set once, before anything reads or writes data. */
    var current: Int = MAIN

    /** How this system opens a profile; null where it cannot (phones) and in the extra profiles themselves. */
    var windows: ProfileWindows? = null

    val isMain: Boolean
        get() = current == MAIN

    /** The profile of the window opened from the saved radio [slotId]. */
    fun forSlot(slotId: Int): Int = slotId + 1
}

/** Opening profiles in their own windows or tabs, and passing them what to start with. */
interface ProfileWindows {
    /** True when a profile opens in a browser tab rather than a window. */
    val opensTabs: Boolean

    /** True when the profile is open in a window or tab right now. */
    suspend fun isOpen(profile: Int): Boolean

    /**
     * Opens the window or tab of [profile]. Must be called straight from a click: a browser blocks a tab opened later.
     * The new window waits for [writeHandoff].
     */
    fun open(profile: Int)

    /** Closes this window or tab; a browser may refuse for a tab the user opened by hand. */
    fun close()

    /** True while the program of [profile] runs but may not have opened its data yet; false where it cannot tell. */
    fun isStarting(profile: Int): Boolean = false

    /** Asks the window or tab of [profile] to close, because the main one is about to erase all data. */
    suspend fun askToClose(profile: Int)

    /** Emits when the main window asked this one to close before erasing all data. */
    val closeRequests: Flow<Unit>

    /**
     * Ends this window because its data is about to be erased. A tab the browser will not close drops what it has open
     * and shows [message] instead.
     */
    fun closeErased(message: String) = close()

    /** Leaves for [profile] what it starts with. */
    suspend fun writeHandoff(profile: Int, write: suspend (BufferedSink) -> Unit)

    /** Reads and removes what was left for this profile; false when nothing was left. */
    suspend fun readHandoff(read: suspend (BufferedSource) -> Unit): Boolean
}

/**
 * MT_SW: one device is used by one window or tab at a time. A window holds the devices it is connected to or wants to
 * keep connected; the others see them as open elsewhere and offer no way to choose them. The system frees what a window
 * held when it ends, also after a crash. Phones have no [RadioClaimControls.current].
 */
interface RadioClaims {
    /** Takes the device for a connection of this window; true also when this window already has it. */
    suspend fun claim(address: String): Boolean

    /** The connection is closed. */
    fun release(address: String)

    /** The devices this window keeps for itself, also while they are out of range. */
    suspend fun hold(addresses: Set<String>)

    /** Looks again at what the other windows have. */
    suspend fun refresh()

    /** The devices other windows have, in the form of [RadioClaimControls.key]. */
    val elsewhere: StateFlow<Set<String>>

    /** Asks the window that has [address] to close; with [disconnect] it also lets go of the device first. */
    suspend fun ask(address: String, disconnect: Boolean)

    /** What other windows ask of this one. */
    val requests: Flow<RadioRequest>

    /** Says what the devices of this window are doing, by [RadioClaimControls.key], for the other windows to show. */
    fun publish(links: Map<String, RadioLink>)

    /** What the devices other windows have are doing, as far as those have said. */
    val links: StateFlow<Map<String, RadioLink>>

    /** In the main window: says which devices sit in which places, for the other windows to show. */
    fun publishPlaces(places: List<SharedPlace>)

    /** In the other windows: the places of the main one; empty in the main window and until it has said. */
    val places: StateFlow<List<SharedPlace>>
}

/** Which window shows the device of a place. */
enum class PlaceView {
    MainWindow,
    OtherWindow,
    None,
}

/** A place of the main window as the other windows show it. */
data class SharedPlace(
    val id: Int,
    val address: String,
    val name: String?,
    val shortName: String?,
    val nodeNum: Int?,
    val link: RadioLink,
    val view: PlaceView,
) {
    companion object {
        private const val FIELDS = 7
        private const val HEAD_FIELDS = 3

        fun encode(places: List<SharedPlace>): String = places.joinToString("\n") {
            listOf(
                it.id,
                it.link.name,
                it.view.name,
                it.nodeNum ?: "",
                oneField(it.shortName),
                oneField(it.address),
                oneField(it.name),
            )
                .joinToString("\t")
        }

        fun decode(text: String): List<SharedPlace> = text.split('\n').mapNotNull { line ->
            val parts = line.split('\t')
            val id = parts.first().toIntOrNull()
            val link = RadioLink.entries.firstOrNull { it.name == parts.getOrNull(1) }
            val view = PlaceView.entries.firstOrNull { it.name == parts.getOrNull(2) }
            if (parts.size != FIELDS || id == null || link == null || view == null) return@mapNotNull null
            val (nodeNum, shortName, address) = parts.drop(HEAD_FIELDS)
            val name = parts.last()
            SharedPlace(
                id = id,
                address = address,
                name = name.ifEmpty { null },
                shortName = shortName.ifEmpty { null },
                nodeNum = nodeNum.toIntOrNull(),
                link = link,
                view = view,
            )
        }

        private fun oneField(text: String?): String = text.orEmpty().replace('\t', ' ').replace('\n', ' ')
    }
}

enum class RadioLink {
    Connected,
    Connecting,
    Disconnected,
}

data class RadioRequest(val key: String, val disconnect: Boolean)

/** The bookkeeping of [RadioClaims]; a system only says how one lock is taken, freed and listed. */
@Suppress("TooManyFunctions") // All of [RadioClaims] and the few things a system fills in.
abstract class LockedRadioClaims : RadioClaims {
    private val order = Mutex()
    private val guard = SynchronizedObject()
    private val held = mutableSetOf<String>()
    private val connected = mutableSetOf<String>()
    private var wanted = emptySet<String>()
    private val others = MutableStateFlow<Set<String>>(emptySet())
    override val elsewhere: StateFlow<Set<String>> = others
    private val asked = Channel<RadioRequest>(Channel.BUFFERED)
    override val requests: Flow<RadioRequest> = asked.receiveAsFlow()

    /** Takes the lock of [key]; false when another window has it. */
    protected abstract suspend fun lock(key: String): Boolean

    protected abstract fun unlock(key: String)

    private val mine = MutableStateFlow<Map<String, RadioLink>>(emptyMap())
    private val theirs = MutableStateFlow<Map<String, RadioLink>>(emptyMap())
    override val links: StateFlow<Map<String, RadioLink>> = theirs

    override fun publish(links: Map<String, RadioLink>) {
        mine.value = links
    }

    private val minePlaces = MutableStateFlow<List<SharedPlace>?>(null)
    private val theirPlaces = MutableStateFlow<List<SharedPlace>>(emptyList())
    override val places: StateFlow<List<SharedPlace>> = theirPlaces

    override fun publishPlaces(places: List<SharedPlace>) {
        minePlaces.value = places
    }

    /** Leaves the places of the main window where the other windows look for them. */
    protected abstract suspend fun writePlaces(text: String)

    /** What the main window left, or null. */
    protected abstract suspend fun readPlaces(): String?

    /** Leaves what the held devices are doing where the other windows look for it. */
    protected abstract suspend fun writeLinks(links: Map<String, RadioLink>)

    /** What the windows holding [keys] have said. */
    protected abstract suspend fun readLinks(keys: Set<String>): Map<String, RadioLink>

    /** The locked keys that are not among [own]. */
    protected abstract suspend fun lockedByOthers(own: Set<String>): Set<String>

    /** Leaves a request where the window holding [key] looks for it. */
    protected abstract suspend fun post(key: String, disconnect: Boolean)

    /** The requests left for the devices among [own], each given once. */
    protected abstract suspend fun incoming(own: Set<String>): List<RadioRequest>

    override suspend fun ask(address: String, disconnect: Boolean) = post(RadioClaimControls.key(address), disconnect)

    private suspend fun take(key: String): Boolean {
        if (synchronized(guard) { key in held }) return true
        // A separate window locks nothing: the main one has the link, and this only remembers what was asked for.
        val taken = !AppProfiles.isMain || lock(key)
        if (taken) synchronized(guard) { held += key }
        return taken
    }

    private fun dropIfUnused(key: String) {
        synchronized(guard) {
            if (key !in connected && key !in wanted && held.remove(key)) unlock(key)
        }
    }

    override suspend fun claim(address: String): Boolean = order.withLock {
        val key = RadioClaimControls.key(address)
        // Marked first, so a release running at the same time does not drop the lock being taken.
        synchronized(guard) { connected += key }
        val taken = take(key)
        if (taken) {
            if (key !in RadioClaimControls.relayed.value) others.update { it - key }
        } else {
            synchronized(guard) { connected -= key }
            others.update { it + key }
        }
        taken
    }

    override fun release(address: String) {
        val key = RadioClaimControls.key(address)
        synchronized(guard) { connected -= key }
        dropIfUnused(key)
    }

    override suspend fun hold(addresses: Set<String>) = order.withLock {
        val keys = addresses.map { RadioClaimControls.key(it) }.toSet()
        synchronized(guard) { wanted = keys }
        synchronized(guard) { held.toList() }.forEach { dropIfUnused(it) }
        keys.forEach { take(it) }
    }

    override suspend fun refresh() = order.withLock {
        // What was busy before may be free now.
        synchronized(guard) { wanted.toList() }.forEach { take(it) }
        val own = synchronized(guard) { held.toSet() }
        val relayed = RadioClaimControls.relayed.value
        val taken = if (AppProfiles.isMain) lockedByOthers(own) + relayed.keys else emptySet()
        writeLinks(mine.value.filterKeys { it in own })
        theirs.value = readLinks(taken) + relayed
        others.value = taken
        if (AppProfiles.isMain) {
            minePlaces.value?.let { writePlaces(SharedPlace.encode(it)) }
        } else {
            readPlaces()?.let { theirPlaces.value = SharedPlace.decode(it) }
        }
        incoming(own).forEach { asked.trySend(it) }
    }
}

private const val CLOSE_POLL_MS = 500L
private const val CLOSE_POLLS = 40

/** The extra profiles that have a window or tab open. */
suspend fun ProfileWindows.openProfiles(): List<Int> = (1..AppProfiles.LAST).filter { isOpen(it) }

/** Asks [profiles] to close and waits until they have; false when one is still open after a while. */
suspend fun ProfileWindows.closeAll(profiles: List<Int>): Boolean {
    profiles.forEach { askToClose(it) }
    repeat(CLOSE_POLLS) {
        delay(CLOSE_POLL_MS)
        if (profiles.none { isOpen(it) }) return true
    }
    return false
}

object RadioClaimControls {
    var current: RadioClaims? = null

    val none: StateFlow<Set<String>> = MutableStateFlow(emptySet())

    /** The devices other windows have; empty on a phone. */
    val elsewhere: StateFlow<Set<String>>
        get() = current?.elsewhere ?: none

    /**
     * In the main window: the devices separate windows are using through this one, with what each link is doing. They
     * read as open elsewhere.
     */
    val relayed = MutableStateFlow<Map<String, RadioLink>>(emptyMap())

    val noLinks: StateFlow<Map<String, RadioLink>> = MutableStateFlow(emptyMap())

    val noPlaces: StateFlow<List<SharedPlace>> = MutableStateFlow(emptyList())

    /** In a separate window: true for a device that sits in a place of the main window. */
    fun isMainPlace(address: String): Boolean = current?.places?.value.orEmpty().any { key(it.address) == key(address) }

    /** In the main window: the devices a window is being opened for; the card says so until that one has the device. */
    val opening = MutableStateFlow<Set<String>>(emptySet())

    /** In a separate window: set when the device was disconnected in a way that does not switch its place off. */
    val leaving = MutableStateFlow(false)

    fun key(address: String): String = address.uppercase()

    fun isElsewhere(address: String): Boolean = key(address) in elsewhere.value
}
