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
@file:Suppress("TooManyFunctions", "SwallowedException")

package org.meshtastic.core.service.background

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import okio.ByteString.Companion.toByteString
import org.meshtastic.core.common.profile.RadioClaimControls
import org.meshtastic.core.common.util.isValidDeviceAddress
import org.meshtastic.core.common.util.normalizeAddress
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.database.DeviceDatabases
import org.meshtastic.core.database.entity.MeshLog
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.repository.DeviceBadge
import org.meshtastic.core.repository.DeviceHistoryRecorder
import org.meshtastic.core.repository.DeviceSnapshot
import org.meshtastic.core.repository.MeshNotificationManager
import org.meshtastic.core.repository.MessageFilter
import org.meshtastic.core.repository.RadioBackgroundMonitor
import org.meshtastic.core.repository.RadioBridgeMonitor
import org.meshtastic.core.repository.RadioLinks
import org.meshtastic.core.repository.RadioPrefs
import org.meshtastic.core.repository.RadioSlotsPrefs
import org.meshtastic.core.repository.SenderMutePrefs
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.core.repository.badgeFor
import org.meshtastic.proto.Heartbeat
import org.meshtastic.proto.ToRadio

/**
 * Background collection (MT_SW). While the mesh service runs and the option is on, every saved device that is not
 * switched off is kept connected through the [RadioTransportPool]; there is exactly one connection per device. While a
 * device is not the one shown in the app, the packets it hears are written through [BackgroundRadioLink] to the
 * database of that device, so its history, charts and statistics keep growing. When the app shows a device, the pool
 * hands the already open connection over, and back again afterwards, without any disconnect. A link that drops is tried
 * again after a pause. Errors only go to the log.
 */
@Suppress("LongParameterList")
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class BackgroundRadioCollector(
    private val slotsPrefs: RadioSlotsPrefs,
    private val uiPrefs: UiPrefs,
    private val radioLinks: RadioLinks,
    private val pool: RadioTransportPool,
    private val databaseManager: DeviceDatabases,
    private val notifier: MeshNotificationManager,
    private val bridge: RadioBridgeMonitor,
    private val senderMutePrefs: SenderMutePrefs,
    private val messageFilter: MessageFilter,
    private val historyRecorder: DeviceHistoryRecorder,
    private val radioPrefs: RadioPrefs,
) : RadioBackgroundMonitor {
    override val connectedAddresses: StateFlow<Set<String>> = pool.connectedAddresses

    private val badgeMap = MutableStateFlow<Map<String, DeviceBadge>>(emptyMap())

    override val badges: StateFlow<Map<String, DeviceBadge>> = badgeMap

    private val unread = MutableStateFlow<Map<String, Int>>(emptyMap())

    override val unreadByAddress: StateFlow<Map<String, Int>> = unread

    private val progress = MutableStateFlow<Map<String, String>>(emptyMap())

    override val progressByAddress: StateFlow<Map<String, String>> = progress

    private val statuses = MutableStateFlow<Map<String, org.meshtastic.sdk.ConnectionState>>(emptyMap())

    override val statusByAddress: StateFlow<Map<String, org.meshtastic.sdk.ConnectionState>> = statuses

    /** Devices left alone for a while; each hold ends by itself, so a failed update does not stop the collection. */
    private val held = MutableStateFlow<Set<String>>(emptySet())
    private var holdTimer: Job? = null
    private var holdScope: CoroutineScope? = null

    override fun hold(address: String) {
        Logger.i { "Background collection: ${anonymize(address)} is left alone (firmware work)" }
        held.update { it + normalizeAddress(address) }
        holdTimer?.cancel()
        holdTimer = holdScope?.launch {
            // Over when the app takes the device again, or after a while when the work never ends well.
            val key = normalizeAddress(address)
            withTimeoutOrNull(HOLD_MS) {
                radioPrefs.devAddr.first { it == null || normalizeAddress(it) != key }
                radioPrefs.devAddr.first { it != null && normalizeAddress(it) == key }
            }
            releaseHolds()
        }
    }

    private fun releaseHolds() {
        if (held.value.isEmpty()) return
        Logger.i { "Background collection: the pause for firmware work is over" }
        held.value = emptySet()
    }

    override fun clearUnread(address: String) {
        unread.update { it - address }
    }

    @Suppress("LongMethod") // The collector's subscriptions, set up in one place.
    override fun start(scope: CoroutineScope) {
        holdScope = scope
        // Statistics are synchronized when a device kept in the background connects or disconnects.
        scope.launch {
            pool.connectedAddresses.drop(1).collect {
                databaseManager.requestStatsSync("background device connected or disconnected")
            }
        }
        // The plates are read from the database of each saved device; the device in use is left as it was (the app
        // writes to that database itself and draws its own plate).
        scope.launch {
            // The databases of the saved devices are never removed by the cache limit.
            slotsPrefs.slots.collect { slots ->
                databaseManager.setProtectedAddresses(slots.map { it.address }.filter(::isValidDeviceAddress).toSet())
            }
        }
        scope.launch {
            slotsPrefs.slots.collectLatest { slots ->
                while (true) {
                    slots.forEach { slot -> readBadge(slot.address) }
                    delay(BADGE_MS)
                }
            }
        }
        // The history of the device comparison grows by itself, whether or not its window is ever opened.
        scope.launch {
            slotsPrefs.slots.collectLatest { slots ->
                delay(HISTORY_FIRST_MS)
                while (true) {
                    slots.forEach { slot ->
                        try {
                            readSnapshot(slot.address)?.let { historyRecorder.store(slot.address, it, nowMillis) }
                        } catch (e: CancellationException) {
                            throw e
                        } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                            Logger.w { "Historia urządzeń: odczyt w tle nie udał się: ${e.message}" }
                        }
                    }
                    delay(HISTORY_EVERY_MS)
                }
            }
        }
        // MT_SW: on a computer and in a browser this window keeps its devices for itself and watches the others'.
        RadioClaimControls.current?.let { claims ->
            scope.launch {
                combine(radioPrefs.devAddr, slotsPrefs.slots, slotsPrefs.offIds, uiPrefs.uiOptions) {
                        shown,
                        slots,
                        off,
                        options,
                    ->
                    val background =
                        if (UiOptions(options)[UiOptions.RADIO_BACKGROUND] == 1) {
                            slots.filter { it.id !in off }.map { it.address }
                        } else {
                            emptyList()
                        }
                    (background + listOfNotNull(shown)).filter(::isValidDeviceAddress).toSet()
                }
                    .distinctUntilChanged()
                    .collect { claims.hold(it) }
            }
            scope.launch {
                while (true) {
                    claims.refresh()
                    delay(CLAIMS_MS)
                }
            }
        }
        // MT_SW: messages of a device open elsewhere are read there, so nothing waits for them here.
        scope.launch {
            RadioClaimControls.elsewhere.collect { keys ->
                unread.update { waiting -> waiting.filterKeys { RadioClaimControls.key(it) !in keys } }
            }
        }
        scope.launch {
            val own =
                combine(slotsPrefs.slots, RadioClaimControls.elsewhere) { slots, elsewhere ->
                    // One a window uses through this one stays connected here too.
                    val relayed = RadioClaimControls.relayed.value
                    slots.filter {
                        RadioClaimControls.key(it.address).let { key -> key !in elsewhere || key in relayed }
                    }
                }
            combine(own, slotsPrefs.offIds, uiPrefs.uiOptions, held) { slots, off, options, paused ->
                if (UiOptions(options)[UiOptions.RADIO_BACKGROUND] != 1) {
                    return@combine emptySet<String>()
                }
                slots
                    .filter { it.id !in off }
                    .map { it.address }
                    .filter { isValidDeviceAddress(it) && radioLinks.isAddressValid(it) }
                    .filter { normalizeAddress(it) !in paused }
                    .toSet()
            }
                .distinctUntilChanged()
                .collect { wanted ->
                    // Only the devices that were added or removed are touched; the others keep their connection.
                    (workers.keys - wanted).forEach { workers.remove(it)?.cancel() }
                    (wanted - workers.keys).forEach { address ->
                        workers[address] = scope.launch { keepCollecting(address) }
                    }
                }
        }
    }

    private val workers = mutableMapOf<String, Job>()

    override suspend fun readSnapshot(address: String): DeviceSnapshot? {
        val key = normalizeAddress(address)
        return try {
            databaseManager
                .withDeviceDb(address, includeActive = true) { db ->
                    val dao = db.nodeInfoDao()
                    val mine = dao.getMyNodeEntity() ?: return@withDeviceDb null
                    val nodes = dao.getAllNodesSnapshot()
                    val own = nodes.firstOrNull { it.num == mine.myNodeNum }
                    val metrics = own?.deviceMetrics
                    DeviceSnapshot(
                        nodeNum = mine.myNodeNum,
                        shortName = own?.user?.short_name.orEmpty(),
                        batteryLevel = metrics?.battery_level,
                        voltage = metrics?.voltage,
                        channelUtilization = metrics?.channel_utilization,
                        airUtilTx = metrics?.air_util_tx,
                        uptimeSeconds = metrics?.uptime_seconds,
                        nodeCount = nodes.size,
                        onlineCount = nodes.count { it.isOnline },
                    )
                }
                .also { Logger.d { "Porównanie urządzeń: ${anonymize(key)} odczytane = ${it != null}" } }
        } catch (e: CancellationException) {
            throw e
        } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
            Logger.d { "Porównanie urządzeń: ${anonymize(key)} nie dało się odczytać: ${e.message}" }
            null
        }
    }

    override suspend fun readBadge(address: String) {
        val key = normalizeAddress(address)
        val badge =
            try {
                databaseManager.withDeviceDb(address, includeActive = true) { db ->
                    val mine = db.nodeInfoDao().getMyNodeEntity()
                    if (mine == null) {
                        Logger.d { "Plate ${anonymize(key)}: the database has no own node yet" }
                        return@withDeviceDb null
                    }
                    val node = db.nodeInfoDao().getNodeEntitiesByNums(listOf(mine.myNodeNum)).firstOrNull()
                    val name = node?.user?.short_name.orEmpty()
                    if (name.isBlank()) {
                        Logger.d { "Plate ${anonymize(key)}: the own node is there but has no short name yet" }
                    }
                    DeviceBadge(mine.myNodeNum, name)
                }
                    ?: run {
                        Logger.d { "Plate ${anonymize(key)}: no database found for this device" }
                        null
                    }
            } catch (e: CancellationException) {
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                Logger.d { "Plate ${anonymize(key)}: could not be read: ${e.message}" }
                null
            }
        if (badge != null) publishBadge(key, badge)
    }

    /**
     * Keeps [badges] up to date. A plate with a name is never replaced by one without a name (the own node is stored
     * before its short name arrives); the same device with a new node number gets the new plate.
     */
    private fun publishBadge(key: String, badge: DeviceBadge) {
        badgeMap.update { current ->
            val old = current[key]
            when {
                badge.shortName.isNotBlank() -> current + (key to badge)
                old != null && old.shortName.isNotBlank() -> current
                else -> current + (key to badge)
            }
        }
    }

    /** The plate of a device is also known the moment its start handshake ends (not only on the slow round). */
    internal fun badgeOf(address: String): DeviceBadge? = badgeMap.value.badgeFor(address)

    private fun anonymize(key: String): String = key.takeLast(ADDRESS_TAIL).let { "…$it" }

    private suspend fun keepCollecting(address: String) {
        // A short pause first: a radio that has just been in use may still be closing its connection.
        delay(START_DELAY_MS)
        var failures = 0
        while (true) {
            var lived = 0L
            try {
                lived = collectOnce(address)
            } catch (e: CancellationException) {
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                Logger.w(e) { "Background collection from a device failed: ${e.message}" }
            }
            // A device that does not answer (hung, out of range, a busy Bluetooth adapter) must not be hammered with a
            // new attempt every minute for hours: every attempt that did not hold a minute makes the pause twice as
            // long, up to a limit. A connection that held resets it.
            failures = if (lived >= STABLE_MS) 0 else minOf(failures + 1, MAX_BACKOFF_STEPS)
            val pause = RETRY_MS shl (failures - 1).coerceAtLeast(0)
            Logger.i {
                "Background collection: next try for ${anonymize(address)} in ${pause / MS_PER_SECOND} s " +
                    "(link held ${lived / MS_PER_SECOND} s, $failures short in a row)"
            }
            delay(pause.coerceAtMost(MAX_RETRY_MS))
        }
    }

    /** One connection: until the device goes away or this is cancelled. */
    private suspend fun collectOnce(address: String): Long {
        val link = BackgroundRadioLink { bytes -> bridge.onDeviceFrame(address, bytes.toByteString()) }
        link.attach { bytes -> pool.sendFromBackground(address, bytes) }
        pool.awaitReopenGap(address)
        if (!pool.attachBackground(address, link)) {
            // No transport could be made (for example Bluetooth is not ready): try again after the usual pause.
            Logger.w { "Background collection: no connection could be prepared for ${anonymize(address)}, will retry" }
            return 0L
        }
        try {
            return supervisorScope {
                val writer = launch { writeLogs(address, link) }
                // Never ends by itself: it has to be cancelled, or this connection never returns and is not retried.
                val follower = launch {
                    followWhile(link.lastStatus, link.ended) { status ->
                        statuses.update { if (status == null) it - address else it + (address to status) }
                    }
                }
                val processor = launch { processPackets(address, link) }
                val store = launch {
                    BackgroundDeviceStore(
                        address,
                        databaseManager,
                        onProgress = { text ->
                            progress.update { if (text == null) it - address else it + (address to text) }
                            if (text == null) statuses.update { it - address }
                        },
                        onPhase = { state -> link.lastStatus.value = state },
                    )
                        .run(link.setup)
                    readBadge(address)
                }
                val beat = launch {
                    val heartbeat = ToRadio.Builder().also { it.heartbeat = Heartbeat.Builder().build() }.build()
                    while (true) {
                        delay(HEARTBEAT_MS)
                        link.send(heartbeat.encode())
                    }
                }
                link.ended.await()
                val lived = link.connectedForMs()
                beat.cancel()
                link.logs.close()
                link.packets.close()
                link.setup.close()
                writer.join()
                processor.join()
                store.join()
                follower.join()
                Logger.i { "Background collection: connection over for ${anonymize(address)}, will reconnect" }
                lived
            }
        } finally {
            withContext(NonCancellable) {
                progress.update { it - address }
                statuses.update { it - address }
                pool.detachBackground(address, link)
            }
        }
    }

    private fun shownElsewhere(address: String) = RadioClaimControls.key(address) in RadioClaimControls.elsewhere.value

    /** Hands the packets of a background device to the processor: messages, notifications, node data. */
    private suspend fun processPackets(address: String, link: BackgroundRadioLink) {
        val processor =
            BackgroundPacketProcessor(
                address = address,
                databaseManager = databaseManager,
                notifier = notifier,
                // Only the short name of the device's own node, nothing else.
                deviceName = { badgeMap.value.badgeFor(address)?.shortName.orEmpty() },
                onMessage = {
                    if (!shownElsewhere(address)) unread.update { it + (address to ((it[address] ?: 0) + 1)) }
                },
                // MT_SW: its window notifies; here the message is only kept.
                quiet = { shownElsewhere(address) },
                senderMutes = { senderMutePrefs.mutes.value },
                isFiltered = messageFilter::shouldFilter,
            )
        for (item in link.packets) processor.process(item.myNodeNum, item.packet)
    }

    /** Writes the waiting log entries to the radio's own database in small batches. */
    private suspend fun writeLogs(address: String, link: BackgroundRadioLink) {
        val batch = ArrayList<MeshLog>()
        suspend fun flush() {
            if (batch.isEmpty()) return
            val toWrite = batch.toList()
            batch.clear()
            val written =
                databaseManager.withDeviceDb(address, includeActive = true, createIfMissing = true) {
                    it.meshLogDao().insertIgnore(toWrite)
                }
            if (written == null) Logger.d { "Background collection: this device has no database yet, packets dropped" }
        }
        while (true) {
            val first = link.logs.receiveCatching().getOrNull() ?: break
            batch.add(first)
            // Gather what else is waiting, but write at the latest after a short pause or a full batch.
            var waited = 0L
            while (batch.size < BATCH_SIZE && waited < FLUSH_MS) {
                val next = link.logs.tryReceive().getOrNull()
                if (next != null) {
                    batch.add(next)
                } else {
                    delay(POLL_MS)
                    waited += POLL_MS
                }
            }
            flush()
        }
        flush()
    }

    private companion object {
        const val MS_PER_SECOND = 1_000L
        const val BADGE_MS = 60_000L
        const val HISTORY_FIRST_MS = 60_000L
        const val HISTORY_EVERY_MS = 10 * 60_000L
        const val ADDRESS_TAIL = 4
        const val START_DELAY_MS = 2_000L
        const val RETRY_MS = 10_000L
        const val STABLE_MS = 60_000L
        const val MAX_BACKOFF_STEPS = 6
        const val MAX_RETRY_MS = 5 * 60_000L
        const val HOLD_MS = 10 * 60_000L
        const val CLAIMS_MS = 2_000L
        const val HEARTBEAT_MS = 30 * 1_000L
        const val BATCH_SIZE = 100
        const val FLUSH_MS = 5_000L
        const val POLL_MS = 250L
    }
}

/** Passes on the values of [values] until [end] completes, then returns. */
internal suspend fun <T> followWhile(values: StateFlow<T>, end: Deferred<Unit>, onValue: (T) -> Unit) {
    coroutineScope {
        val collecting = launch { values.collect { onValue(it) } }
        end.await()
        collecting.cancel()
    }
}
