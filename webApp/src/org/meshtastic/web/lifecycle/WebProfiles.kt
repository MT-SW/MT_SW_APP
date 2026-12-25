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
@file:Suppress(
    // Every js("...") snippet references its Kotlin parameters inside the JS source, which detekt cannot see.
    "UnusedParameter",
    // The same snippets are one function each, so they are many.
    "TooManyFunctions",
)

package org.meshtastic.web.lifecycle

import co.touchlab.kermit.Logger
import kotlinx.coroutines.await
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow
import okio.Buffer
import okio.BufferedSink
import okio.BufferedSource
import okio.ByteString.Companion.decodeBase64
import okio.ByteString.Companion.toByteString
import org.khronos.webgl.ArrayBufferView
import org.khronos.webgl.Uint8Array
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.common.profile.LockedRadioClaims
import org.meshtastic.core.common.profile.ProfileWindows
import org.meshtastic.core.common.profile.RadioLink
import org.meshtastic.core.common.profile.RadioRelay
import org.meshtastic.core.common.profile.RadioRequest
import org.meshtastic.core.common.profile.RelayClient
import org.meshtastic.core.common.profile.RelayConnection
import org.meshtastic.core.common.util.copyBytes
import org.meshtastic.core.common.util.toUint8Array
import kotlin.js.Promise
import kotlin.random.Random

private const val WAIT_STEP_MS = 300L
private const val WAIT_STEPS = 2400

/**
 * Reads the profile of this tab from its address (`?profile=2`). Must be the first thing the page does: an extra
 * profile keeps every `localStorage` key under a prefix of its own, and its database and map data under names of their
 * own, so nothing of the main profile is read or changed.
 */
internal fun startWebProfile() {
    AppProfiles.current = readProfile()
    if (!AppProfiles.isMain) isolateStorage(AppProfiles.current)
    AppProfiles.windows = WebProfileWindows
}

private object WebProfileWindows : ProfileWindows {
    override val opensTabs = true

    override fun close() = closeTab()

    private val closing = Channel<Unit>(Channel.CONFLATED)
    override val closeRequests: Flow<Unit> = closing.receiveAsFlow()

    init {
        listenErase { number ->
            if (number.toString() == AppProfiles.current.toString()) closing.trySend(Unit)
        }
    }

    override suspend fun askToClose(profile: Int) = postErase(profile.toString())

    override fun closeErased(message: String) = closeOrShow(message)

    override suspend fun isOpen(profile: Int): Boolean = databaseHeld(profile).await<JsBoolean>().toBoolean()

    override fun open(profile: Int) {
        // Set before the tab opens, so it waits for the data this tab is about to write.
        setWaiting(profile)
        if (!openTab(profile)) Logger.w { "Profile $profile: the browser did not open the tab" }
    }

    override suspend fun writeHandoff(profile: Int, write: suspend (BufferedSink) -> Unit) {
        try {
            val buffer = Buffer()
            write(buffer)
            writeFile(handoffName(profile), buffer.readByteArray().toUint8Array()).await<JsAny?>()
        } finally {
            clearWaiting(profile)
        }
    }

    override suspend fun readHandoff(read: suspend (BufferedSource) -> Unit): Boolean {
        val profile = AppProfiles.current
        var steps = 0
        while (isWaiting(profile) && steps++ < WAIT_STEPS) delay(WAIT_STEP_MS)
        val data = takeFile(handoffName(profile)).await<JsAny?>() ?: return false
        read(Buffer().write(data.unsafeCast<ArrayBufferView>().copyBytes()))
        return true
    }

    private fun handoffName(profile: Int) = "mtsw-handoff-$profile"
}

/** A Web Lock per device: the browser frees it when the tab is closed, reloaded or crashes. */
internal object WebRadioClaims : LockedRadioClaims() {
    private val releases = mutableMapOf<String, JsAny>()
    private val asks = mutableListOf<RadioRequest>()
    private val said = mutableMapOf<String, RadioLink>()
    private var saidPlaces: String? = null

    init {
        listenPlaces { saidPlaces = it.toString() }
        listenLinks { message ->
            val text = message.toString()
            val link = RadioLink.entries.getOrNull(text.first().digitToInt())
            if (link != null) said[text.substring(1)] = link
        }
        listenAsks { message ->
            val text = message.toString()
            asks += RadioRequest(key = text.substring(1), disconnect = text.startsWith(DISCONNECT))
        }
    }

    override suspend fun writeLinks(links: Map<String, RadioLink>) {
        links.forEach { (key, link) -> postLink("${link.ordinal}$key") }
    }

    override suspend fun readLinks(keys: Set<String>): Map<String, RadioLink> = said.filterKeys { it in keys }

    override suspend fun writePlaces(text: String) = postPlaces(text)

    override suspend fun readPlaces(): String? = saidPlaces

    override suspend fun post(key: String, disconnect: Boolean) {
        postAsk((if (disconnect) DISCONNECT else CLOSE) + key)
    }

    override suspend fun incoming(own: Set<String>): List<RadioRequest> {
        val mine = asks.filter { it.key in own }
        // A request for a device this tab does not have is not kept for later.
        asks.clear()
        return mine
    }

    override suspend fun lock(key: String): Boolean {
        // The lock is held until the returned function is called; null when another tab has it.
        val release = takeLock(LOCK_PREFIX + key).await<JsAny?>() ?: return false
        releases[key] = release
        return true
    }

    override fun unlock(key: String) {
        releases.remove(key)?.let(::callRelease)
    }

    override suspend fun lockedByOthers(own: Set<String>): Set<String> =
        heldLockNames(LOCK_PREFIX).await<JsString>().toString().split('\n').filter { it.isNotEmpty() }.toSet() - own

    private const val LOCK_PREFIX = "mtsw-radio:"
    private const val CLOSE = "c"
    private const val DISCONNECT = "d"
}

private fun readProfile(): Int = js(
    """{
    const fromUrl = parseInt(new URLSearchParams(window.location.search).get('profile'), 10);
    let profile = fromUrl >= 1 && fromUrl <= 9 ? fromUrl : 0;
    try {
        const reload = performance.getEntriesByType('navigation')[0]?.type === 'reload';
        if (!profile && reload) profile = parseInt(sessionStorage.getItem('mtsw-profile'), 10) || 0;
        sessionStorage.setItem('mtsw-profile', String(profile));
        if (profile && !fromUrl) {
            const url = new URL(window.location.href);
            url.searchParams.set('profile', String(profile));
            history.replaceState(history.state, '', url);
        }
    } catch (e) {}
    return profile;
}""",
)

private fun isolateStorage(profile: Int): Unit = js(
    """{
    const real = window.localStorage;
    const prefix = 'mtsw-p' + profile + ':';
    globalThis.__mtswRawStorage = real;
    const own = () => {
        const keys = [];
        for (let i = 0; i < real.length; i++) {
            const key = real.key(i);
            if (key.startsWith(prefix)) keys.push(key.slice(prefix.length));
        }
        return keys;
    };
    const storage = Object.create(Storage.prototype, {
        getItem: { value: (key) => real.getItem(prefix + key) },
        setItem: { value: (key, value) => real.setItem(prefix + key, value) },
        removeItem: { value: (key) => real.removeItem(prefix + key) },
        key: { value: (index) => own()[index] ?? null },
        length: { get: () => own().length },
        clear: { value: () => own().forEach((key) => real.removeItem(prefix + key)) },
    });
    Object.defineProperty(window, 'localStorage', { configurable: true, get: () => storage });
}""",
)

private fun setWaiting(profile: Int): Unit =
    js("{ (globalThis.__mtswRawStorage || localStorage).setItem('mtsw-handoff-wait:' + profile, '1'); }")

private fun clearWaiting(profile: Int): Unit =
    js("{ (globalThis.__mtswRawStorage || localStorage).removeItem('mtsw-handoff-wait:' + profile); }")

private fun isWaiting(profile: Int): Boolean =
    js("(globalThis.__mtswRawStorage || localStorage).getItem('mtsw-handoff-wait:' + profile) !== null")

private fun openTab(profile: Int): Boolean =
    js("window.open(window.location.pathname + '?profile=' + profile, 'mtsw-profile-' + profile) !== null")

private fun databaseHeld(profile: Int): Promise<JsBoolean> = js(
    """(navigator.locks
        ? navigator.locks.query().then((s) => s.held.some((l) => l.name === 'meshtastic-sqlite-p' + profile))
        : Promise.resolve(false))""",
)

private fun writeFile(name: String, bytes: Uint8Array): Promise<JsAny?> = js(
    """navigator.storage.getDirectory().then(async (root) => {
        const file = await root.getFileHandle(name, { create: true });
        const out = await file.createWritable();
        await out.write(bytes);
        await out.close();
        return null;
    })""",
)

private fun takeFile(name: String): Promise<JsAny?> = js(
    """navigator.storage.getDirectory().then(async (root) => {
        try {
            const file = await (await root.getFileHandle(name)).getFile();
            const bytes = new Uint8Array(await file.arrayBuffer());
            await root.removeEntry(name);
            return bytes;
        } catch (e) {
            return null;
        }
    })""",
)

private fun takeLock(name: String): Promise<JsAny?> = js(
    """(navigator.locks
        ? new Promise((resolve) => {
              navigator.locks.request(name, { ifAvailable: true }, (lock) => {
                  if (!lock) { resolve(null); return undefined; }
                  return new Promise((done) => resolve(done));
              });
          })
        : Promise.resolve(() => {}))""",
)

private fun callRelease(release: JsAny): Unit = js("{ release(); }")

private fun heldLockNames(prefix: String): Promise<JsString> = js(
    """(navigator.locks
        ? navigator.locks.query().then((s) => s.held
              .filter((l) => l.name.startsWith(prefix))
              .map((l) => l.name.slice(prefix.length))
              .join('\n'))
        : Promise.resolve(''))""",
)

private fun closeTab(): Unit = js("{ window.close(); }")

private fun listenAsks(onAsk: (JsString) -> Unit): Unit =
    js("{ new BroadcastChannel('mtsw-radio-ask').onmessage = (e) => onAsk(e.data); }")

private fun postAsk(message: String): Unit =
    js("{ const c = new BroadcastChannel('mtsw-radio-ask'); c.postMessage(message); c.close(); }")

private fun listenErase(onAsk: (JsString) -> Unit): Unit =
    js("{ new BroadcastChannel('mtsw-erase').onmessage = (e) => onAsk(e.data); }")

private fun postErase(profile: String): Unit =
    js("{ const c = new BroadcastChannel('mtsw-erase'); c.postMessage(profile); c.close(); }")

// Reloading drops the database, the device and the locks; main() then only shows the message.
private fun closeOrShow(message: String): Unit = js(
    """{
        window.close();
        setTimeout(() => {
            sessionStorage.setItem('mtsw-erased', message);
            location.reload();
        }, 500);
    }""",
)

/** True when this load only says that the data was erased; the app is not started then. */
internal fun showErasedNotice(): Boolean = js(
    """{
        const message = sessionStorage.getItem('mtsw-erased');
        if (message === null) return false;
        sessionStorage.removeItem('mtsw-erased');
        const text = document.createElement('p');
        text.textContent = message;
        text.style.cssText = 'font-family: sans-serif; text-align: center; margin: 20vh 16px 0';
        document.body.replaceChildren(text);
        return true;
    }""",
)

private fun listenLinks(onLink: (JsString) -> Unit): Unit =
    js("{ new BroadcastChannel('mtsw-radio-link').onmessage = (e) => onLink(e.data); }")

private fun postLink(message: String): Unit =
    js("{ const c = new BroadcastChannel('mtsw-radio-link'); c.postMessage(message); c.close(); }")

private fun listenPlaces(onPlaces: (JsString) -> Unit): Unit =
    js("{ new BroadcastChannel('mtsw-radio-places').onmessage = (e) => onPlaces(e.data); }")

private fun postPlaces(text: String): Unit =
    js("{ const c = new BroadcastChannel('mtsw-radio-places'); c.postMessage(text); c.close(); }")

/**
 * The channels between the main tab and the others, over one BroadcastChannel of this browser. A message says who it is
 * for, which channel it belongs to, what it is (open, data, close) and carries its bytes as Base64.
 */
internal object WebRadioRelay : RadioRelay {
    private val channels = mutableMapOf<String, TabRelay>()
    private val asking = Channel<RelayClient>(Channel.BUFFERED)
    private var listening = false
    private var number = 0

    override val clients: Flow<RelayClient>
        get() {
            listen()
            return asking.receiveAsFlow()
        }

    override suspend fun connect(address: String): RelayConnection {
        listen()
        number++
        val id = "${AppProfiles.current}.${Random.nextInt()}.$number"
        val channel = TabRelay(id, to = TO_MAIN).also { channels[id] = it }
        postRelay("$TO_MAIN|$id|$OPEN|${AppProfiles.current}\n$address")
        return channel
    }

    private fun listen() {
        if (listening) return
        listening = true
        listenRelay { take(it.toString()) }
    }

    private fun take(message: String) {
        val parts = message.split('|', limit = PARTS)
        val side = if (AppProfiles.isMain) TO_MAIN else TO_WINDOW
        if (parts.size != PARTS || parts.first() != side) return
        val (_, id, kind) = parts
        val body = parts.last()
        when (kind) {
            OPEN ->
                body.substringBefore('\n').toIntOrNull()?.let { profile ->
                    val channel = TabRelay(id, to = TO_WINDOW).also { channels[id] = it }
                    asking.trySend(RelayClient(profile, body.substringAfter('\n'), channel))
                }

            DATA -> body.decodeBase64()?.let { channels[id]?.received?.trySend(it.toByteArray()) }

            CLOSE -> channels.remove(id)?.received?.close()
        }
    }

    private class TabRelay(private val id: String, private val to: String) : RelayConnection {
        val received = Channel<ByteArray>(Channel.UNLIMITED)

        override val incoming: Flow<ByteArray> = received.receiveAsFlow()

        override suspend fun send(message: ByteArray) = postRelay("$to|$id|$DATA|${message.toByteString().base64()}")

        override fun close() {
            if (channels.remove(id) == null) return
            postRelay("$to|$id|$CLOSE|")
            received.close()
        }
    }

    private const val TO_MAIN = "m"
    private const val TO_WINDOW = "w"
    private const val OPEN = "o"
    private const val DATA = "d"
    private const val CLOSE = "c"
    private const val PARTS = 4
}

private fun listenRelay(onMessage: (JsString) -> Unit): Unit =
    js("{ new BroadcastChannel('mtsw-relay').onmessage = (e) => onMessage(e.data); }")

private fun postRelay(message: String): Unit =
    js("{ const c = new BroadcastChannel('mtsw-relay'); c.postMessage(message); c.close(); }")
