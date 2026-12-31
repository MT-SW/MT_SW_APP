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
package org.meshtastic.core.database.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Transaction
import kotlinx.coroutines.flow.Flow
import org.meshtastic.core.database.DatabaseConstants.SQLITE_MAX_BIND_PARAMETERS
import org.meshtastic.core.database.entity.MeshLog
import org.meshtastic.core.database.entity.MeshLogRow
import org.meshtastic.core.database.entity.RxSessionEntity
import org.meshtastic.proto.FromRadio

/** A row of [MeshLogDao.getHeardHours]. */
data class HeardHourRow(val nodeNum: Int, val hour: Long)

/** See [MeshLogDao.observeExtent]. */
data class LogExtent(val count: Int, val newest: Long?)

@Dao
@Suppress("TooManyFunctions")
interface MeshLogDao {

    companion object {
        /** Shared SQL for querying logs by from_num and port_num, used by both Flow and snapshot variants. */
        private const val LOGS_FROM_QUERY =
            """
            SELECT * FROM log
            WHERE from_num = :fromNum AND (:portNum = -1 OR port_num = :portNum)
            ORDER BY received_date DESC LIMIT :maxItem
            """
    }

    /** How many rows the packet history holds, for the log only. */
    @Query("SELECT COUNT(*) FROM log")
    suspend fun countLogs(): Int

    @Query("SELECT * FROM log ORDER BY received_date DESC LIMIT :maxItem")
    fun getAllLogs(maxItem: Int): Flow<List<MeshLog>>

    /**
     * All logs for a given port across every sender, newest first — used for cross-node summaries (e.g. Neighbor Info).
     */
    @Query("SELECT * FROM log WHERE port_num = :portNum ORDER BY received_date DESC LIMIT :maxItem")
    fun getLogsByPortNum(portNum: Int, maxItem: Int): Flow<List<MeshLog>>

    /**
     * All logs for a given port across every sender since [sinceTimestamp] — unlike [getLogsByPortNum], this has no
     * count cap, so a busy mesh's frequent packets from one node can never crowd out a rarer variant from another.
     */
    @Query(
        "SELECT * FROM log WHERE port_num = :portNum AND received_date >= :sinceTimestamp ORDER BY received_date DESC",
    )
    fun getLogsByPortNumSince(portNum: Int, sinceTimestamp: Long): Flow<List<MeshLog>>

    /**
     * All logs from a single node since [sinceTimestamp], across every port — hop count lives in every packet's header,
     * not just telemetry, so this is used as a fallback source when a metric like SNR/RSSI has no direct-signal data
     * for a node that's only ever heard via relay.
     */
    @Query(
        "SELECT * FROM log WHERE from_num = :nodeNum AND received_date >= :sinceTimestamp ORDER BY received_date ASC",
    )
    fun getLogsFromNodeSince(nodeNum: Int, sinceTimestamp: Long): Flow<List<MeshLog>>

    /**
     * The newest log of [portNum] from every sender — exactly what summaries that only look at each node's latest
     * report (e.g. Neighbor Info) need, without reading the whole history of that port. Without the bulky text copy of
     * the packet (`message`), which these screens never use.
     */
    @Query(
        """
        SELECT uuid, type, received_date, '' AS message, from_num, port_num, from_radio FROM log
        WHERE rowid IN (
            SELECT rowid FROM (SELECT rowid, MAX(received_date) FROM log WHERE port_num = :portNum GROUP BY from_num)
        )
        ORDER BY received_date DESC
        """,
    )
    fun getLatestLogsByPortNumPerSender(portNum: Int): Flow<List<MeshLog>>

    /**
     * Like [getAllLogsSince], without the bulky text copy of each packet (`message`) the health screens never use, and
     * without the on-demand / sniffer port (354): its payloads are not telemetry and are not needed for health.
     */
    @Query(
        "SELECT uuid, type, received_date, '' AS message, from_num, port_num, from_radio FROM log " +
            "WHERE received_date >= :sinceTimestamp AND port_num != 354 ORDER BY received_date ASC",
    )
    fun getAllLogsSinceSlim(sinceTimestamp: Long): Flow<List<MeshLog>>

    /** Like [getLogsByPortNumSince], without the bulky text copy of each packet (`message`). */
    @Query(
        "SELECT uuid, type, received_date, '' AS message, from_num, port_num, from_radio FROM log " +
            "WHERE port_num = :portNum AND received_date >= :sinceTimestamp ORDER BY received_date DESC",
    )
    fun getLogsByPortNumSinceSlim(portNum: Int, sinceTimestamp: Long): Flow<List<MeshLog>>

    /** Like [getLogsFromNodeSince], without the bulky text copy of each packet (`message`). */
    @Query(
        "SELECT uuid, type, received_date, '' AS message, from_num, port_num, from_radio FROM log " +
            "WHERE from_num = :nodeNum AND received_date >= :sinceTimestamp ORDER BY received_date ASC",
    )
    fun getLogsFromNodeSinceSlim(nodeNum: Int, sinceTimestamp: Long): Flow<List<MeshLog>>

    /**
     * MT_SW: who was heard in which hour, from the mesh packets only. One row per node and hour, so even weeks of logs
     * stay small; no content is read.
     */
    @Query(
        "SELECT from_num AS nodeNum, received_date / 3600000 AS hour FROM log " +
            "WHERE type = 'Packet' AND received_date >= :sinceTimestamp GROUP BY from_num, received_date / 3600000",
    )
    suspend fun getHeardHours(sinceTimestamp: Long): List<HeardHourRow>

    /** Only the receive times (epoch ms) of the packets from [nodeNum] since [sinceTimestamp], oldest first. */
    @Query(
        "SELECT received_date FROM log WHERE from_num = :nodeNum AND received_date >= :sinceTimestamp " +
            "ORDER BY received_date ASC",
    )
    fun getReceivedTimesFromNodeSince(nodeNum: Int, sinceTimestamp: Long): Flow<List<Long>>

    /**
     * All logs across every sender and every port since [sinceTimestamp] — used to derive SNR/RSSI history, since that
     * data lives in every packet's header, not just telemetry packets.
     */
    @Query("SELECT * FROM log WHERE received_date >= :sinceTimestamp ORDER BY received_date ASC")
    fun getAllLogsSince(sinceTimestamp: Long): Flow<List<MeshLog>>

    /**
     * Returns up to [pageSize] logs after ([afterReceivedDate], [afterRowId]), oldest first. Equal received dates stay
     * in rowid order, which is the order a scan of the received_date index returns. Start from [Long.MIN_VALUE] for
     * both and continue from the last row returned.
     */
    @Query(
        """
        SELECT rowid AS log_rowid, * FROM log
        WHERE (received_date, rowid) > (:afterReceivedDate, :afterRowId)
        ORDER BY received_date ASC, rowid ASC
        LIMIT :pageSize
        """,
    )
    suspend fun getLogsInReceiveOrderAfter(afterReceivedDate: Long, afterRowId: Long, pageSize: Int): List<MeshLogRow>

    /** [getLogsInReceiveOrderAfter] walked backwards, newest first. Start from [Long.MAX_VALUE] for both cursors. */
    @Query(
        """
        SELECT rowid AS log_rowid, * FROM log
        WHERE (received_date, rowid) < (:beforeReceivedDate, :beforeRowId)
        ORDER BY received_date DESC, rowid DESC
        LIMIT :pageSize
        """,
    )
    suspend fun getLogsNewestFirstBefore(beforeReceivedDate: Long, beforeRowId: Long, pageSize: Int): List<MeshLogRow>

    /**
     * Retrieves [MeshLog]s matching 'from_num' (nodeNum) and 'port_num' (PortNum).
     *
     * @param portNum If -1, returns all logs regardless of port. If 0, returns logs with port 0.
     */
    @Query(LOGS_FROM_QUERY)
    fun getLogsFrom(fromNum: Int, portNum: Int, maxItem: Int): Flow<List<MeshLog>>

    /**
     * Same as [getLogsFrom] for one specific port. Without the `OR` on the port, the database can seek straight to the
     * newest rows through the (port, sender, date) index instead of walking every row of the sender.
     */
    @Query(
        "SELECT * FROM log WHERE port_num = :portNum AND from_num = :fromNum " +
            "ORDER BY received_date DESC LIMIT :maxItem",
    )
    fun getLogsFromPort(fromNum: Int, portNum: Int, maxItem: Int): Flow<List<MeshLog>>

    /**
     * The single most recent [MeshLog] per distinct sender, across every port — used for live per-node reads (e.g.
     * relay-node display) without a persisted column.
     *
     * MT_SW: jumps from sender to sender along the (from_num, received_date) index, so its cost follows the number of
     * nodes, not the size of the history (hundreds of thousands of rows after weeks of use).
     */
    @Query(
        """
        WITH RECURSIVE senders(num) AS (
            SELECT MIN(from_num) FROM log
            UNION ALL
            SELECT (SELECT MIN(from_num) FROM log WHERE from_num > senders.num) FROM senders
            WHERE senders.num IS NOT NULL
        )
        SELECT l.* FROM senders
        INNER JOIN log l ON l.from_num = senders.num
            AND l.received_date = (SELECT MAX(received_date) FROM log WHERE from_num = senders.num)
        """,
    )
    fun getLatestLogPerNode(): Flow<List<MeshLog>>

    /** How many logs a node has on a port and when the newest arrived; both come from the index alone. */
    @Query(
        """
        SELECT COUNT(*) AS count, MAX(received_date) AS newest FROM log
        WHERE from_num = :fromNum AND port_num = :portNum
        """,
    )
    fun observeExtent(fromNum: Int, portNum: Int): Flow<LogExtent>

    /** One page of a node's logs on a port, newest first and in index order, so no page sorts the history. */
    @Query(
        """
        SELECT rowid AS log_rowid, * FROM log
        WHERE from_num = :fromNum AND port_num = :portNum
            AND (received_date, rowid) < (:beforeReceivedDate, :beforeRowId)
        ORDER BY received_date DESC, rowid DESC LIMIT :pageSize
        """,
    )
    suspend fun getPortLogsBefore(
        fromNum: Int,
        portNum: Int,
        beforeReceivedDate: Long,
        beforeRowId: Long,
        pageSize: Int,
    ): List<MeshLogRow>

    /** The page after [last], or the first one. */
    suspend fun getPortLogsBefore(fromNum: Int, portNum: Int, last: MeshLogRow?, pageSize: Int): List<MeshLogRow> =
        getPortLogsBefore(
            fromNum,
            portNum,
            last?.log?.received_date ?: Long.MAX_VALUE,
            last?.rowId ?: Long.MAX_VALUE,
            pageSize,
        )

    /** The newest log of [type], or null. Re-runs on every log write, so it reads one row through its index. */
    @Query("SELECT * FROM log WHERE type = :type ORDER BY received_date DESC LIMIT 1")
    fun getLatestOfType(type: String): Flow<MeshLog?>

    /** Retrieves [MeshLog]s on 'port_num' (PortNum) from any node except [excludeFromNum]. */
    @Query(
        """
        SELECT * FROM log
        WHERE port_num = :portNum AND from_num != :excludeFromNum
        ORDER BY received_date DESC LIMIT :maxItem
        """,
    )
    fun getLogsOnPort(portNum: Int, excludeFromNum: Int, maxItem: Int): Flow<List<MeshLog>>

    @Insert suspend fun insert(log: MeshLog)

    /** MT_SW: whether this very frame from this node is already stored. */
    @Query(
        "SELECT EXISTS(SELECT 1 FROM log " +
            "WHERE port_num = :portNum AND from_num = :fromNum AND from_radio = :fromRadio)",
    )
    suspend fun hasFrame(fromNum: Int, portNum: Int, fromRadio: FromRadio): Boolean

    @Insert suspend fun insertAll(logs: List<MeshLog>)

    /**
     * Snapshot + IGNORE-insert used by DatabaseMerger to carry telemetry/position/traceroute history across transports.
     * uuid is a unique string per row, so IGNORE is just belt-and-suspenders against a rare clash.
     */
    @Query("SELECT * FROM log")
    suspend fun getAllLogsSnapshot(): List<MeshLog>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertIgnore(logs: List<MeshLog>)

    /** The packets of the given nodes on the given ports (telemetry, position, ...), for the statistics sync. */
    @Query("SELECT * FROM log WHERE from_num IN (:nodeNums) AND port_num IN (:portNums)")
    suspend fun getLogsFromNodesOnPorts(nodeNums: List<Int>, portNums: List<Int>): List<MeshLog>

    /** Clears the log and the sessions its rows named. */
    @Transaction
    suspend fun deleteAll() {
        deleteAllLogs()
        deleteAllSessions()
    }

    @Query("DELETE FROM log")
    suspend fun deleteAllLogs()

    @Query("DELETE FROM rx_session")
    suspend fun deleteAllSessions()

    @Insert suspend fun insertSession(session: RxSessionEntity): Long

    /** The stored row of a session. A clear or a retention pass may have deleted it mid-connection. */
    @Query(
        """
        SELECT id FROM rx_session
        WHERE started_at = :startedAt AND my_node_num = :myNodeNum AND link IS :link LIMIT 1
        """,
    )
    suspend fun findSession(startedAt: Long, myNodeNum: Int, link: String?): Long?

    /** The id [session] has in this database, storing it first when it is not here. Its own id is ignored. */
    suspend fun sessionIdOf(session: RxSessionEntity): Long =
        findSession(session.startedAt, session.myNodeNum, session.link) ?: insertSession(session.copy(id = 0))

    @Query("SELECT * FROM rx_session ORDER BY id")
    suspend fun getSessions(): List<RxSessionEntity>

    /** Deletes the sessions no log names. `log` has no index on its session, so this reads the whole table once. */
    @Query("DELETE FROM rx_session WHERE id NOT IN (SELECT session_id FROM log WHERE session_id IS NOT NULL)")
    suspend fun deleteUnusedSessions()

    @Query("DELETE FROM log WHERE uuid IN (:uuids)")
    suspend fun deleteLogsByUuid(uuids: List<String>)

    @Query("DELETE FROM log WHERE from_num = :fromNum AND port_num = :portNum")
    suspend fun deleteLogs(fromNum: Int, portNum: Int)

    /**
     * Deletes at most [limit] logs received before [cutoffTimestamp] and returns how many it removed. Callers repeat it
     * until it removes fewer than [limit], so a retention pass never holds the write lock for the whole backlog.
     */
    @Query(
        """
        DELETE FROM log WHERE rowid IN (
            SELECT rowid FROM log WHERE received_date < :cutoffTimestamp LIMIT :limit
        )
        """,
    )
    suspend fun deleteOlderThan(cutoffTimestamp: Long, limit: Int): Int

    /**
     * Suspend snapshot variant of [getLogsFrom] for one-shot reads (no Flow observer overhead). Used when a caller
     * needs to read-then-process-then-delete in two steps — the selection requires Kotlin parsing so it stays outside
     * the delete transaction, but the delete itself is atomic (see [deleteLogsByUuidAtomic]).
     */
    @Query(LOGS_FROM_QUERY)
    suspend fun getLogsSnapshot(fromNum: Int, portNum: Int, maxItem: Int): List<MeshLog>

    /**
     * Returns one deterministic keyset page for bounded snapshot processing. [beforeReceivedDate] and [beforeUuid]
     * identify the last row of the previous page; null values start from the newest row.
     */
    @Query(
        """
        SELECT * FROM log
        WHERE from_num = :fromNum
          AND (:portNum = -1 OR port_num = :portNum)
          AND (
            :beforeReceivedDate IS NULL
            OR (received_date, uuid) < (:beforeReceivedDate, :beforeUuid)
          )
        ORDER BY received_date DESC, uuid DESC
        LIMIT :pageSize
        """,
    )
    suspend fun getLogsSnapshotPage(
        fromNum: Int,
        portNum: Int,
        beforeReceivedDate: Long?,
        beforeUuid: String?,
        pageSize: Int,
    ): List<MeshLog>

    /**
     * Atomically deletes all logs matching [uuids], chunking internally to stay under SQLite's bind-parameter limit.
     * The entire batch is all-or-nothing: a failure rolls back every chunk.
     */
    @Transaction
    suspend fun deleteLogsByUuidAtomic(uuids: List<String>) {
        if (uuids.isEmpty()) return
        for (chunk in uuids.chunked(SQLITE_MAX_BIND_PARAMETERS)) {
            deleteLogsByUuid(chunk)
        }
    }
}
