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
package org.meshtastic.core.data.repository

import androidx.room3.executeSQL
import androidx.room3.immediateTransaction
import androidx.room3.useWriterConnection
import androidx.sqlite.SQLiteException
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.transform
import kotlinx.coroutines.withContext
import kotlinx.coroutines.yield
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.common.util.validSecondsOrNull
import org.meshtastic.core.data.datasource.NodeInfoReadDataSource
import org.meshtastic.core.database.DatabaseProvider
import org.meshtastic.core.database.MeshtasticDatabase
import org.meshtastic.core.database.dao.MeshLogDao
import org.meshtastic.core.database.entity.MeshLogRow
import org.meshtastic.core.database.entity.asEntity
import org.meshtastic.core.database.entity.asExternalModel
import org.meshtastic.core.database.indexNames
import org.meshtastic.core.database.isCorruptIndexException
import org.meshtastic.core.di.CoroutineDispatchers
import org.meshtastic.core.model.HeardHour
import org.meshtastic.core.model.MeshLog
import org.meshtastic.core.model.ReceiveSession
import org.meshtastic.core.model.util.TELEMETRY_CHANNEL_COUNT
import org.meshtastic.core.model.util.TimeConstants
import org.meshtastic.core.model.util.adcVoltage
import org.meshtastic.core.model.util.oneWireTemperature
import org.meshtastic.core.model.util.rxTimeOrNull
import org.meshtastic.core.model.util.withAdcVoltage
import org.meshtastic.core.model.util.withLegacyOneWireTemperatures
import org.meshtastic.core.model.util.withOneWireTemperature
import org.meshtastic.core.repository.MeshLogPrefs
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.core.repository.MeshLogRepository.Companion.DEFAULT_MAX_LOGS
import org.meshtastic.core.repository.MeshLogRetention
import org.meshtastic.proto.EnvironmentMetrics
import org.meshtastic.proto.MeshPacket
import org.meshtastic.proto.MyNodeInfo
import org.meshtastic.proto.PortNum
import org.meshtastic.proto.Telemetry
import org.meshtastic.core.database.entity.MeshLog as MeshLogEntity

/**
 * Repository implementation for managing and retrieving logs from the local database.
 *
 * This repository provides methods for inserting, deleting, and querying logs, including specialized methods for
 * telemetry and traceroute data.
 */
@Suppress("TooManyFunctions")
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
open class MeshLogRepositoryImpl(
    private val dbManager: DatabaseProvider,
    private val dispatchers: CoroutineDispatchers,
    private val meshLogPrefs: MeshLogPrefs,
    private val nodeInfoReadDataSource: NodeInfoReadDataSource,
) : MeshLogRepository {

    /**
     * These queries read much of the log, and every received packet asks for them again. The first result comes at
     * once; the next one is read after a short pause, with everything written in between, so a busy mesh does not keep
     * the database and the processor working without a break.
     */
    private fun <T> Flow<T>.pacedByLogWrites(): Flow<T> = transform {
        emit(it)
        delay(LOG_QUERY_PAUSE_MS)
    }

    /** Retrieves all [MeshLog]s in the database, up to [maxItem]. */
    override fun getAllLogs(maxItem: Int): Flow<List<MeshLog>> = dbManager
        .observeCurrentDb("MeshLogRepository.getAllLogs") { db ->
            val sessions = SessionReader(db.meshLogDao())
            db.meshLogDao().getAllLogs(maxItem).map { list -> sessions.withSessions(list) }
        }
        .flowOn(dispatchers.io)

    /**
     * Names the session of each log read. There is one session per connection, so they are all read at once, and again
     * only when a log names one not read yet.
     */
    private class SessionReader(private val dao: MeshLogDao) {
        private var sessions = emptyMap<Long, ReceiveSession>()

        suspend fun withSessions(logs: List<MeshLogEntity>): List<MeshLog> {
            if (logs.any { it.sessionId != null && it.sessionId !in sessions }) {
                sessions = dao.getSessions().associate { it.id to it.asExternalModel() }
            }
            return logs.map { it.asExternalModel(it.sessionId?.let(sessions::get)) }
        }
    }

    override fun readAllLogsInReceiveOrder(): Flow<MeshLog> = pagedLogs(start = Long.MIN_VALUE) { date, rowId ->
        getLogsInReceiveOrderAfter(date, rowId, RECEIVE_ORDER_PAGE_SIZE)
    }

    override fun readAllLogsNewestFirst(): Flow<MeshLog> = pagedLogs(start = Long.MAX_VALUE) { date, rowId ->
        getLogsNewestFirstBefore(date, rowId, RECEIVE_ORDER_PAGE_SIZE)
    }

    /**
     * Pages through one database under a single read lease, so the logs all come from the same device. [readPage] takes
     * the received date and rowid of the last log read, both [start] for the first page.
     */
    private fun pagedLogs(
        start: Long,
        readPage: suspend MeshLogDao.(receivedDate: Long, rowId: Long) -> List<MeshLogRow>,
    ): Flow<MeshLog> = channelFlow {
        dbManager.withReadDb { db ->
            val dao = db.meshLogDao()
            val sessions = SessionReader(dao)
            var receivedDate = start
            var rowId = start
            do {
                val page = dao.readPage(receivedDate, rowId)
                sessions.withSessions(page.map { it.log }).forEach { send(it) }
                page.lastOrNull()?.let { last ->
                    receivedDate = last.log.received_date
                    rowId = last.rowId
                }
            } while (page.size == RECEIVE_ORDER_PAGE_SIZE)
        }
    }
        .flowOn(dispatchers.io)

    /** Retrieves all [MeshLog]s for a given [portNum], across every sender. */
    override fun getLogsByPortNum(portNum: Int, maxItem: Int): Flow<List<MeshLog>> = dbManager.currentDb
        .flatMapLatest { it.meshLogDao().getLogsByPortNum(portNum, maxItem) }
        .map { list -> list.map { it.asExternalModel() } }
        .flowOn(dispatchers.io)

    /** Retrieves all [MeshLog]s for a given [portNum] since [sinceTimestamp], across every sender, uncapped. */
    override fun getLogsByPortNumSince(portNum: Int, sinceTimestamp: Long): Flow<List<MeshLog>> = dbManager.currentDb
        .flatMapLatest { it.meshLogDao().getLogsByPortNumSince(portNum, sinceTimestamp).pacedByLogWrites() }
        .map { list -> list.map { it.asExternalModel() } }
        .flowOn(dispatchers.io)

    /** Retrieves all [MeshLog]s from a single [nodeNum] since [sinceTimestamp], across every port. */
    override fun getLogsFromNodeSince(nodeNum: Int, sinceTimestamp: Long): Flow<List<MeshLog>> = dbManager.currentDb
        .flatMapLatest { it.meshLogDao().getLogsFromNodeSince(nodeNum, sinceTimestamp) }
        .map { list -> list.map { it.asExternalModel() } }
        .flowOn(dispatchers.io)

    override suspend fun getHeardHours(sinceTimestamp: Long): List<HeardHour> = withContext(dispatchers.io) {
        dbManager
            .withDb { db -> db.meshLogDao().getHeardHours(sinceTimestamp).map { HeardHour(it.nodeNum, it.hour) } }
            .orEmpty()
    }

    override suspend fun getLogsPage(
        nodeNum: Int,
        portNum: Int,
        beforeReceivedDate: Long?,
        beforeUuid: String?,
        pageSize: Int,
    ): List<MeshLog> = withContext(dispatchers.io) {
        dbManager
            .withDb { db ->
                db.meshLogDao()
                    .getLogsSnapshotPage(nodeNum, portNum, beforeReceivedDate, beforeUuid, pageSize)
                    .map { it.asExternalModel() }
            }
            .orEmpty()
    }

    override fun getAllLogsSinceSlim(sinceTimestamp: Long): Flow<List<MeshLog>> = dbManager.currentDb
        .flatMapLatest { it.meshLogDao().getAllLogsSinceSlim(sinceTimestamp).pacedByLogWrites() }
        .map { list -> list.map { it.asExternalModel() } }
        .flowOn(dispatchers.io)

    override fun getLogsByPortNumSinceSlim(portNum: Int, sinceTimestamp: Long): Flow<List<MeshLog>> =
        dbManager.currentDb
            .flatMapLatest { it.meshLogDao().getLogsByPortNumSinceSlim(portNum, sinceTimestamp).pacedByLogWrites() }
            .map { list -> list.map { it.asExternalModel() } }
            .flowOn(dispatchers.io)

    override fun getLogsFromNodeSinceSlim(nodeNum: Int, sinceTimestamp: Long): Flow<List<MeshLog>> = dbManager.currentDb
        .flatMapLatest { it.meshLogDao().getLogsFromNodeSinceSlim(nodeNum, sinceTimestamp) }
        .map { list -> list.map { it.asExternalModel() } }
        .flowOn(dispatchers.io)

    override fun getReceivedTimesFromNodeSince(nodeNum: Int, sinceTimestamp: Long): Flow<List<Long>> =
        dbManager.currentDb
            .flatMapLatest { it.meshLogDao().getReceivedTimesFromNodeSince(nodeNum, sinceTimestamp) }
            .flowOn(dispatchers.io)

    /** The newest [MeshLog] of [portNum] from every sender. */
    override fun getLatestLogsByPortNumPerSender(portNum: Int): Flow<List<MeshLog>> = dbManager.currentDb
        .flatMapLatest { it.meshLogDao().getLatestLogsByPortNumPerSender(portNum).pacedByLogWrites() }
        .map { list -> list.map { it.asExternalModel() } }
        .flowOn(dispatchers.io)

    /** Retrieves all [MeshLog]s across every sender and port since [sinceTimestamp]. */
    override fun getAllLogsSince(sinceTimestamp: Long): Flow<List<MeshLog>> = dbManager.currentDb
        .flatMapLatest { it.meshLogDao().getAllLogsSince(sinceTimestamp).pacedByLogWrites() }
        .map { list -> list.map { it.asExternalModel() } }
        .flowOn(dispatchers.io)

    /**
     * Retrieves all [MeshLog]s associated with a specific [nodeNum] and [portNum], automatically remapping the locally
     * connected node's number to [MeshLog.NODE_NUM_LOCAL] — see [effectiveLogId].
     */
    override fun getLogsFrom(nodeNum: Int, portNum: Int): Flow<List<MeshLog>> =
        getLogsFromLimited(nodeNum, portNum, DEFAULT_MAX_LOGS)

    override fun getLogsFromLimited(nodeNum: Int, portNum: Int, maxItem: Int): Flow<List<MeshLog>> =
        effectiveLogId(nodeNum)
            .flatMapLatest { logId ->
                dbManager.observeCurrentDb("MeshLogRepository.getLogsFromLimited") {
                    // A specific port has its own query so the database can seek instead of walking all of the rows.
                    if (portNum == ANY_PORT) {
                        it.meshLogDao().getLogsFrom(logId, portNum, maxItem)
                    } else {
                        it.meshLogDao().getLogsFromPort(logId, portNum, maxItem)
                    }
                }
            }
            .map { list -> list.map { it.asExternalModel() } }
            .distinctUntilChanged()
            .flowOn(dispatchers.io)

    /** The single most recent [MeshLog] per distinct sender, across every port. */
    override fun getLatestLogPerNode(): Flow<List<MeshLog>> = dbManager
        .observeCurrentDb("MeshLogRepository.getLatestLogPerNode") {
            it.meshLogDao().getLatestLogPerNode().pacedByLogWrites()
        }
        .map { list -> list.map { it.asExternalModel() } }
        .flowOn(dispatchers.io)

    /** Retrieves all [MeshLog]s containing [MeshPacket]s for a specific [nodeNum]. */
    override fun getMeshPacketsFrom(nodeNum: Int, portNum: Int): Flow<List<MeshPacket>> =
        getMeshPacketsFromLimited(nodeNum, portNum, DEFAULT_MAX_LOGS)

    override fun getMeshPacketsFromLimited(nodeNum: Int, portNum: Int, maxItem: Int): Flow<List<MeshPacket>> =
        getLogsFromLimited(nodeNum, portNum, maxItem)
            // MT_SW: the radio can hand the same packet over many times and the log keeps every copy.
            .map { list -> list.mapNotNull { it.fromRadio.packet }.distinct() }
            .flowOn(dispatchers.io)

    override fun getTelemetryFromLimited(nodeNum: Int, maxItem: Int): Flow<List<Telemetry>> =
        getTelemetryFrom(nodeNum, maxItem)

    override fun getTelemetryFrom(nodeNum: Int, maxItem: Int): Flow<List<Telemetry>> = effectiveLogId(nodeNum)
        .flatMapLatest { logId ->
            dbManager.observeCurrentDb("MeshLogRepository.getTelemetryFrom") { db ->
                val history = TelemetryHistory(db.meshLogDao(), logId, maxItem, ::parseTelemetryLog)
                db.meshLogDao()
                    .observeExtent(logId, PortNum.TELEMETRY_APP.value)
                    .distinctUntilChanged()
                    .conflate()
                    .map(history::follow)
                    // MT_SW: the same reading is often logged many times; repeats broke the chart lines into dots.
                    .map { it.distinct() }
            }
        }
        .distinctUntilChanged()
        .flowOn(dispatchers.io)

    /**
     * Retrieves all outgoing request logs for a specific [targetNodeNum] and [portNum].
     *
     * A request log is defined as an outgoing packet (`fromNum = 0`) where `want_response` is true.
     */
    override fun getRequestLogs(targetNodeNum: Int, portNum: PortNum): Flow<List<MeshLog>> =
        getRequestLogsLimited(targetNodeNum, portNum, DEFAULT_MAX_LOGS)

    override fun getRequestLogsLimited(targetNodeNum: Int, portNum: PortNum, maxItem: Int): Flow<List<MeshLog>> =
        dbManager
            .observeCurrentDb("MeshLogRepository.getRequestLogsLimited") {
                it.meshLogDao().getLogsFromPort(MeshLog.NODE_NUM_LOCAL, portNum.value, maxItem)
            }
            .map { list ->
                list
                    .map { it.asExternalModel() }
                    .filter { log ->
                        val packet = log.fromRadio.packet ?: return@filter false
                        log.fromNum == MeshLog.NODE_NUM_LOCAL &&
                            packet.to == targetNodeNum &&
                            packet.decoded?.want_response == true
                    }
                    // Sniffer mode's firmware hook can deliver a second echo of our own just-sent request packet
                    // (same packet.id, different MeshLog row) — collapse to one entry per request.
                    .distinctBy { it.fromRadio.packet?.id }
            }
            .distinctUntilChanged()
            .conflate()

    override fun getInboundRequestLogs(portNum: PortNum): Flow<List<MeshLog>> = dbManager
        .observeCurrentDb("MeshLogRepository.getInboundRequestLogs") {
            it.meshLogDao().getLogsOnPort(portNum.value, MeshLog.NODE_NUM_LOCAL, DEFAULT_MAX_LOGS)
        }
        .map { list ->
            list.map { it.asExternalModel() }.filter { it.fromRadio.packet?.decoded?.want_response == true }
        }
        .distinctUntilChanged()
        .flowOn(dispatchers.io)

    private fun parseTelemetryLog(log: MeshLog): Telemetry? = runCatching {
        val decoded = log.fromRadio.packet?.decoded ?: return@runCatching null
        // Requests for telemetry (want_response = true) should not be logged as data points.
        if (decoded.want_response == true) return@runCatching null

        val telemetry = Telemetry.ADAPTER.decode(decoded.payload)
        telemetry
            .newBuilder()
            .also { wb ->
                val fallbackTime = (log.received_date / TimeConstants.MS_PER_SEC).toInt()
                val telemetryTime = validSecondsOrNull(telemetry.time, maxValidTime = fallbackTime)
                val packetTime = validSecondsOrNull(log.fromRadio.packet?.rxTimeOrNull(), maxValidTime = fallbackTime)
                wb.time = telemetryTime ?: packetTime ?: fallbackTime
                wb.environment_metrics = telemetry.environment_metrics?.withSentinelsForAbsentReadings()
            }
            .build()
    }
        .getOrNull()

    /** Returns a flow that maps a [nodeNum] to [MeshLog.NODE_NUM_LOCAL] if it is the locally connected node. */
    private fun effectiveLogId(nodeNum: Int): Flow<Int> = nodeInfoReadDataSource
        .myNodeInfoFlow()
        .map { info -> if (nodeNum == info?.myNodeNum) MeshLog.NODE_NUM_LOCAL else nodeNum }
        .distinctUntilChanged()

    /** Returns the cached [MyNodeInfo] from the system logs. */
    override fun getMyNodeInfo(): Flow<MyNodeInfo?> = dbManager
        .observeCurrentDb("MeshLogRepository.getMyNodeInfo") { db ->
            db.meshLogDao().getLatestOfType(MeshLog.TYPE_MY_INFO)
        }
        .mapLatest { log -> log?.asExternalModel()?.myNodeInfo }
        .distinctUntilChanged()
        .flowOn(dispatchers.io)

    // Writes go through withDb so they register with the cross-transport merge drain barrier (see DatabaseProvider).

    private class LogEntry(val log: MeshLog) {
        /** Why this entry was not stored when others of its batch may have been. */
        var failure: SQLiteException? = null
    }

    private val writer = GroupCommit(LOG_INSERT_BATCH_SIZE, ::commit)

    /** Persists a new log entry to the database if logging is enabled in preferences. */
    override suspend fun insert(log: MeshLog) {
        val entry = LogEntry(log)
        withContext(dispatchers.io) { if (meshLogPrefs.loggingEnabled.value) writer.write(entry) }
        entry.failure?.let { throw it }
    }

    /**
     * After an SQLite error the entries are stored one by one, so one that cannot be stored costs no other. All tries
     * belong to one [DatabaseProvider.withDb] call, so a switch to another radio cannot come between them. A timeout of
     * that call is not retried: its write may still land, and a second one would fail on its rows.
     */
    private suspend fun commit(entries: List<LogEntry>) {
        dbManager.withDb { db ->
            try {
                db.insertLogs(entries)
            } catch (e: SQLiteException) {
                Logger.w(e) { "Writing ${entries.size} log entries one by one" }
                entries.forEach { db.insertAlone(it) }
            }
        }
    }

    private suspend fun MeshtasticDatabase.insertAlone(entry: LogEntry) {
        try {
            insertLogs(listOf(entry))
        } catch (e: SQLiteException) {
            entry.failure = e
        }
    }

    /**
     * Writes the batch in one transaction. The preference is read while holding it: read any earlier, an insert could
     * land after the clear that follows turning logging off. Each session is looked up here too, once per batch, so a
     * clear or a retention pass between two batches of one connection costs the later rows nothing: their session is
     * stored again.
     */
    private suspend fun MeshtasticDatabase.insertLogs(entries: List<LogEntry>) {
        useWriterConnection { connection ->
            connection.immediateTransaction { if (meshLogPrefs.loggingEnabled.value) storeWithSessions(entries) }
        }
    }

    private suspend fun MeshtasticDatabase.storeWithSessions(entries: List<LogEntry>) {
        val dao = meshLogDao()
        val ids = entries.mapNotNull { it.log.session }.distinct().associateWith { dao.sessionIdOf(it.asEntity()) }
        val rows = entries.map { entry -> entry.log.asEntity(entry.log.session?.let(ids::get)) }
        dao.insertAll(dao.withoutRepeats(rows))
    }

    /**
     * MT_SW: the radio can hand the same packet over again, for example after every reconnect. A report about a node
     * (position, telemetry and the like) is stored once; a packet heard anew differs in its reception time, so it is
     * still stored. Messages and the other kinds of the log are stored as they come.
     */
    private suspend fun MeshLogDao.withoutRepeats(rows: List<MeshLogEntity>): List<MeshLogEntity> {
        val kept = mutableListOf<MeshLogEntity>()
        for (row in rows) {
            val packet = row.fromRadio.packet
            val repeatable =
                row.portNum in REPORT_PORTS && packet != null && packet.id != 0 && packet.rxTimeOrNull() != null
            val repeated =
                repeatable &&
                    (
                        kept.any {
                            it.fromNum == row.fromNum && it.portNum == row.portNum && it.fromRadio == row.fromRadio
                        } || hasFrame(row.fromNum, row.portNum, row.fromRadio)
                        )
            if (!repeated) kept.add(row)
        }
        return kept
    }

    /** Clears all logs from the database. */
    override suspend fun deleteAll() {
        withContext(dispatchers.io) { dbManager.withDb { it.meshLogDao().deleteAll() } }
    }

    override suspend fun deleteAllOfEveryRadio() {
        val upTo = safeCatching {
            meshLogPrefs.awaitCleanupPolicy().unfinishedClearUpTo
        }
            .onFailure { Logger.w(it) { "Clearing the logs without reading the stored request" } }
            .getOrNull()
        clearEveryRadio(upTo, clearOpen = { deleteAll() }, clearOther = { it.meshLogDao().deleteAll() })
    }

    /** Deletes in batches, so a log too large for one pass still shrinks with each. */
    override suspend fun finishClear(upTo: Long) = withContext(dispatchers.io) {
        val cutoffTime = upTo + 1
        clearEveryRadio(
            upTo,
            clearOpen = { deleteOlderThanRepairingIndices(cutoffTime) },
            clearOther = { db ->
                do {
                    val deleted = db.meshLogDao().deleteOlderThan(cutoffTime, RETENTION_DELETE_BATCH_SIZE)
                    yield()
                } while (deleted == RETENTION_DELETE_BATCH_SIZE)
                db.meshLogDao().deleteUnusedSessions()
            },
        )
    }

    private suspend fun clearEveryRadio(
        upTo: Long?,
        clearOpen: suspend () -> Unit,
        clearOther: suspend (MeshtasticDatabase) -> Unit,
    ) {
        val open = dbManager.currentDb.value
        var switched = false
        clearOpen()
        val reachedOthers = dbManager.withEachOtherDb { db ->
            if (db === open) switched = true
            clearOther(db)
        }
        // A radio selected meanwhile is in neither step, even when the first one is selected again by now.
        if (upTo != null && reachedOthers && !switched && dbManager.currentDb.value === open) {
            meshLogPrefs.setClearFinished(upTo)
        }
    }

    /** Deletes a specific log entry by its [uuid]. */
    override suspend fun deleteLog(uuid: String) {
        withContext(dispatchers.io) { dbManager.withDb { it.meshLogDao().deleteLogsByUuid(listOf(uuid)) } }
    }

    /** Deletes all logs associated with a specific [nodeNum] and [portNum]. */
    override suspend fun deleteLogs(nodeNum: Int, portNum: Int) = withContext(dispatchers.io) {
        val myNodeNum = nodeInfoReadDataSource.myNodeInfoFlow().firstOrNull()?.myNodeNum
        val logId = if (nodeNum == myNodeNum) MeshLog.NODE_NUM_LOCAL else nodeNum
        dbManager.withDb { it.meshLogDao().deleteLogs(logId, portNum) }
        Unit
    }

    /** Matches on the parsed value, so [telemetry] must come from [getTelemetryFrom] for the same [nodeNum]. */
    override suspend fun deleteTelemetryLog(nodeNum: Int, telemetry: Telemetry) = withContext(dispatchers.io) {
        val myNodeNum = nodeInfoReadDataSource.myNodeInfoFlow().firstOrNull()?.myNodeNum
        val logId = if (nodeNum == myNodeNum) MeshLog.NODE_NUM_LOCAL else nodeNum
        dbManager.withDb { selectedDb ->
            var last: MeshLogRow? = null
            do {
                val page =
                    selectedDb
                        .meshLogDao()
                        .getPortLogsBefore(logId, PortNum.TELEMETRY_APP.value, last, TELEMETRY_SNAPSHOT_PAGE_SIZE)
                // MT_SW: every copy of the reading goes, or the deleted one would come back from another copy.
                val matches = page.filter { parseTelemetryLog(it.log.asExternalModel()) == telemetry }
                if (matches.isNotEmpty()) selectedDb.meshLogDao().deleteLogsByUuid(matches.map { it.log.uuid })
                last = page.lastOrNull()
            } while (page.size == TELEMETRY_SNAPSHOT_PAGE_SIZE)
        }
        Unit
    }

    /**
     * Deletes only local stats telemetry logs for [nodeNum], preserving other telemetry types. The bounded keyset scan
     * and atomic deletion remain under one manager-tracked database lease, while protobuf parsing runs on the compute
     * dispatcher.
     */
    override suspend fun deleteLocalStatsLogs(nodeNum: Int) = withContext(dispatchers.io) {
        val myNodeNum = nodeInfoReadDataSource.myNodeInfoFlow().firstOrNull()?.myNodeNum
        val logId = if (nodeNum == myNodeNum) MeshLog.NODE_NUM_LOCAL else nodeNum
        dbManager.withDb { selectedDb ->
            val dao = selectedDb.meshLogDao()
            val uuidsToDelete = mutableListOf<String>()
            var beforeReceivedDate: Long? = null
            var beforeUuid: String? = null
            do {
                val page =
                    dao.getLogsSnapshotPage(
                        fromNum = logId,
                        portNum = PortNum.TELEMETRY_APP.value,
                        beforeReceivedDate = beforeReceivedDate,
                        beforeUuid = beforeUuid,
                        pageSize = TELEMETRY_SNAPSHOT_PAGE_SIZE,
                    )
                uuidsToDelete +=
                    withContext(dispatchers.default) {
                        page
                            .asSequence()
                            .map { it.asExternalModel() }
                            .filter { parseTelemetryLog(it)?.local_stats != null }
                            .map { it.uuid }
                            .toList()
                    }
                page.lastOrNull()?.let { last ->
                    beforeReceivedDate = last.received_date
                    beforeUuid = last.uuid
                }
            } while (page.size == TELEMETRY_SNAPSHOT_PAGE_SIZE)

            if (uuidsToDelete.isNotEmpty()) {
                dao.deleteLogsByUuidAtomic(uuidsToDelete)
            }
        }
        Unit
    }

    /**
     * Prunes the log database based on the configured [retentionDays]. The sentinel values are resolved by
     * [MeshLogRetention], so "never delete" is a no-op and "1 hour" trims to the last hour rather than scaling the
     * sentinel by days.
     *
     * Each batch is its own [DatabaseProvider.withDb] call and write transaction, so writers queued on the database run
     * between batches and cancellation stops the pass at a batch boundary.
     */
    override suspend fun deleteLogsOlderThan(retentionDays: Int) = withContext(dispatchers.io) {
        val window = MeshLogRetention.windowOrNull(retentionDays) ?: return@withContext
        deleteOlderThanRepairingIndices(nowMillis - window.inWholeMilliseconds)
    }

    private suspend fun deleteOlderThanRepairingIndices(cutoffTime: Long) {
        try {
            deleteOlderThan(cutoffTime)
        } catch (e: SQLiteException) {
            if (!isCorruptIndexException(e)) throw e
            Logger.w(e) { "Rebuilding the log indices after a retention delete found one corrupt" }
            reindexRetentionTables()
            deleteOlderThan(cutoffTime)
        }
    }

    /**
     * Rebuilds every index a retention delete writes: those of `log`, of the table its rows cascade into and of its
     * sessions. Each index is its own write, so no single rebuild holds the database for the whole pass, and one that
     * fails does not keep the rest from being rebuilt.
     */
    private suspend fun reindexRetentionTables() {
        val indices = dbManager.withReadDb { it.indexNames(LOG_TABLE, TRACEROUTE_POSITION_TABLE, SESSION_TABLE) }
        val failures = indices.mapNotNull { index ->
            safeCatching { dbManager.withDb { db -> db.useWriterConnection { it.executeSQL("REINDEX `$index`") } } }
                .exceptionOrNull()
        }
        failures.firstOrNull()?.let { throw it }
    }

    private suspend fun deleteOlderThan(cutoffTime: Long) {
        do {
            val deleted =
                dbManager.withDb { db ->
                    db.meshLogDao().deleteOlderThan(cutoffTime, RETENTION_DELETE_BATCH_SIZE).also {
                        if (it < RETENTION_DELETE_BATCH_SIZE) db.meshLogDao().deleteUnusedSessions()
                    }
                } ?: 0
            yield()
        } while (deleted == RETENTION_DELETE_BATCH_SIZE)
    }

    companion object {
        /** Log rows per insert transaction, which bounds how long a node list or a replay holds the write lock. */
        internal const val LOG_INSERT_BATCH_SIZE = 100

        private const val TELEMETRY_SNAPSHOT_PAGE_SIZE = 512

        /** The `portNum` that asks for a node's logs on every port. */
        private const val ANY_PORT = -1

        /** MT_SW: what nodes report about themselves (the ports the statistics sync carries); stored once. */
        private val REPORT_PORTS =
            listOf(
                PortNum.POSITION_APP,
                PortNum.PAXCOUNTER_APP,
                PortNum.TELEMETRY_APP,
                PortNum.TRACEROUTE_APP,
                PortNum.NEIGHBORINFO_APP,
                PortNum.MAP_REPORT_APP,
            )
                .map { it.value }

        /**
         * Rows per retention delete transaction. Each deleted row also dirties roughly one random page of the uuid
         * primary-key index, and this size is chosen to keep one batch's WAL writes under SQLite's default 1000-page
         * auto-checkpoint.
         */
        internal const val RETENTION_DELETE_BATCH_SIZE = 500

        private const val LOG_TABLE = "log"
        private const val TRACEROUTE_POSITION_TABLE = "traceroute_node_position"
        private const val SESSION_TABLE = "rx_session"

        internal const val RECEIVE_ORDER_PAGE_SIZE = 500

        /** Shortest time between two reads of one of the heavy log queries. */
        private const val LOG_QUERY_PAUSE_MS = 2_000L
    }
}

/**
 * Replaces absent optional readings with the sentinel the graphing layer filters on, so every field reaches the charts
 * through one representation.
 *
 * Only presence is normalized: a reported `0` is a real reading on every field here and is preserved. Historical logs
 * predating firmware 2.8 carry 1-Wire temperatures in the deprecated repeated field, so those are lifted onto the
 * per-channel fields first — see [withLegacyOneWireTemperatures].
 */
private fun EnvironmentMetrics.withSentinelsForAbsentReadings(): EnvironmentMetrics =
    withLegacyOneWireTemperatures().withScalarSentinels().withChannelSentinels()

private fun EnvironmentMetrics.withScalarSentinels(): EnvironmentMetrics = this.newBuilder()
    .also { wb ->
        wb.temperature = temperature ?: Float.NaN
        wb.relative_humidity = relative_humidity ?: Float.NaN
        wb.soil_temperature = soil_temperature ?: Float.NaN
        wb.barometric_pressure = barometric_pressure ?: Float.NaN
        wb.gas_resistance = gas_resistance ?: Float.NaN
        wb.voltage = voltage ?: Float.NaN
        wb.current = current ?: Float.NaN
        wb.lux = lux ?: Float.NaN
        wb.uv_lux = uv_lux ?: Float.NaN
        wb.iaq = iaq ?: Int.MIN_VALUE
        wb.soil_moisture = soil_moisture ?: Int.MIN_VALUE
    }
    .build()

private fun EnvironmentMetrics.withChannelSentinels(): EnvironmentMetrics =
    (0 until TELEMETRY_CHANNEL_COUNT).fold(this) { metrics, channel ->
        metrics
            .withOneWireTemperature(channel, metrics.oneWireTemperature(channel) ?: Float.NaN)
            .withAdcVoltage(channel, metrics.adcVoltage(channel) ?: Float.NaN)
    }
