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
@file:Suppress("TooManyFunctions")

package org.meshtastic.core.domain.usecase.settings

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withTimeoutOrNull
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.model.MeshLog
import org.meshtastic.core.model.util.ON_DEMAND_PORT_NUM
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.core.repository.RadioController
import org.meshtastic.proto.LocalStatsBroadcastConfig
import org.meshtastic.proto.OnDemand
import org.meshtastic.proto.OnDemandType
import org.meshtastic.proto.PresenceConfig
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.seconds

/**
 * Use case for the Sniffer module's enable/disable/state protocol.
 *
 * Sniffer used to be a [org.meshtastic.proto.ModuleConfig] section (`nodemodadmin`) synced and saved like any other
 * module config. The protocol this now follows (matching the "original" protobufs, replacing our team's abandoned fork)
 * instead uses three OnDemand requests on port 354 (see PrivatePortNum.kt) -- [OnDemandType.REQUEST_SNIFFER_ENABLE] /
 * [OnDemandType.REQUEST_SNIFFER_DISABLE] / [OnDemandType.REQUEST_SNIFFER_STATE] -- answered by
 * [OnDemandType.RESPONSE_SNIFFER_STATE]. Firmware keeps this state in RAM only (it is never written to ModuleConfig),
 * so the app does not persist it either: [snifferEnabledFlow] always reflects the most recently logged response for
 * that node, the same way OnDemand diagnostics already work (see OnDemandLogViewModel).
 */
@SingleIn(AppScope::class)
@Inject
open class SnifferControlUseCase(
    private val radioController: RadioController,
    private val meshLogRepository: MeshLogRepository,
) {
    /** Node number → when we last asked it for its firmware version (see [requestPresenceChecked]). */
    private val versionAskedAt = mutableMapOf<Int, Long>()

    /** Sends REQUEST_SNIFFER_STATE to [destNum]; the answer arrives asynchronously via [snifferEnabledFlow]. */
    open suspend fun requestState(destNum: Int) {
        radioController.requestOnDemand(destNum, OnDemandType.REQUEST_SNIFFER_STATE)
    }

    /** Sends REQUEST_SNIFFER_ENABLE or REQUEST_SNIFFER_DISABLE to [destNum]. */
    open suspend fun setEnabled(destNum: Int, enabled: Boolean) {
        val type = if (enabled) OnDemandType.REQUEST_SNIFFER_ENABLE else OnDemandType.REQUEST_SNIFFER_DISABLE
        radioController.requestOnDemand(destNum, type)
    }

    /**
     * The most recently logged RESPONSE_SNIFFER_STATE for [destNum], or `null` when none has been received yet --
     * either it hasn't been queried this session, or the connected firmware doesn't implement the Sniffer OnDemand
     * protocol at all.
     */
    open fun snifferEnabledFlow(destNum: Int): Flow<Boolean?> = snifferEnabledFlow(destNum, sinceMillis = 0L)

    /**
     * Like [snifferEnabledFlow], but only considers responses logged at or after [sinceMillis]. Used right after a
     * (re)connect so an answer stored during an earlier connection can't be shown as the radio's current state: the
     * panel stays empty until the radio really answers this connection's request.
     */
    open fun snifferEnabledFlow(destNum: Int, sinceMillis: Long): Flow<Boolean?> =
        meshLogRepository.getLogsFrom(destNum, ON_DEMAND_PORT_NUM).map { decodeLatestSnifferState(it, sinceMillis) }

    private fun decodeLatestSnifferState(logs: List<MeshLog>, sinceMillis: Long): Boolean? = logs
        .filter { it.received_date >= sinceMillis }
        .mapNotNull { log ->
            log.fromRadio.packet
                ?.decoded
                ?.payload
                ?.let { payload -> runCatching { OnDemand.ADAPTER.decode(payload) }.getOrNull() }
                ?.response
                ?.takeIf { it.response_type == OnDemandType.RESPONSE_SNIFFER_STATE }
                ?.sniffer_state
                ?.enabled
                ?.let { enabled -> enabled to log.received_date }
        }
        .maxByOrNull { it.second }
        ?.first

    /**
     * Sends REQUEST_FW_PLUS_VERSION to [destNum]; the answer arrives asynchronously via [fwPlusVersionFlow]. This is a
     * custom "firmware edition" version number (see `FwPlusVersion` in ondemand.proto) maintained by this fork's own
     * firmware, distinct from official Meshtastic semver -- other firmware never answers it.
     */
    open suspend fun requestFwPlusVersion(destNum: Int) {
        radioController.requestOnDemand(destNum, OnDemandType.REQUEST_FW_PLUS_VERSION)
    }

    /**
     * The most recently logged RESPONSE_FW_PLUS_VERSION's `version_number` for [destNum], or `null` when none has been
     * received yet -- either it hasn't been queried this session, or the connected firmware doesn't implement fw+
     * versioning at all (official Meshtastic firmware, or an fw+ build predating this query).
     */
    open fun fwPlusVersionFlow(destNum: Int): Flow<Int?> = fwPlusVersionStampedFlow(destNum).map { it?.first }

    /** Like [fwPlusVersionFlow], with the time (ms) the answer was received at. */
    open fun fwPlusVersionStampedFlow(destNum: Int): Flow<Pair<Int, Long>?> =
        meshLogRepository.getLogsFrom(destNum, ON_DEMAND_PORT_NUM).map(::decodeLatestFwPlusVersion)

    private fun decodeLatestFwPlusVersion(logs: List<MeshLog>): Pair<Int, Long>? = logs
        .mapNotNull { log ->
            log.fromRadio.packet
                ?.decoded
                ?.payload
                ?.let { payload -> runCatching { OnDemand.ADAPTER.decode(payload) }.getOrNull() }
                ?.response
                ?.takeIf { it.response_type == OnDemandType.RESPONSE_FW_PLUS_VERSION }
                ?.fw_plus_version
                ?.version_number
                ?.let { versionNumber -> versionNumber to log.received_date }
        }
        .maxByOrNull { it.second }

    /** Sends REQUEST_LOCAL_STATS_BROADCAST_CONFIG to [destNum]; the answer arrives via [localStatsConfigFlow]. */
    open suspend fun requestLocalStatsConfig(destNum: Int) {
        radioController.requestOnDemand(destNum, OnDemandType.REQUEST_LOCAL_STATS_BROADCAST_CONFIG)
    }

    /**
     * Sets both local stats broadcast options (basic and extended, with intervals) on [destNum] at once. The radio
     * answers with the state it ended up with, after it corrected the intervals -- see [localStatsConfigFlow]. To
     * change one option only, the caller sends the other one's current value unchanged.
     */
    open suspend fun setLocalStatsConfig(destNum: Int, config: LocalStatsBroadcastConfig) {
        radioController.setLocalStatsBroadcastConfig(destNum, config)
    }

    /**
     * The most recent RESPONSE_LOCAL_STATS_BROADCAST_CONFIG logged for [destNum] at or after [sinceMillis], or `null`
     * when none has arrived (not asked yet, or the firmware is older than fw+ version
     * [MIN_FW_PLUS_VERSION_FOR_LOCAL_STATS]).
     */
    open fun localStatsConfigFlow(destNum: Int, sinceMillis: Long): Flow<LocalStatsBroadcastConfig?> =
        meshLogRepository.getLogsFrom(destNum, ON_DEMAND_PORT_NUM).map { decodeLatestLocalStats(it, sinceMillis) }

    private fun decodeLatestLocalStats(logs: List<MeshLog>, sinceMillis: Long): LocalStatsBroadcastConfig? = logs
        .filter { it.received_date >= sinceMillis }
        .mapNotNull { log ->
            log.fromRadio.packet
                ?.decoded
                ?.payload
                ?.let { payload -> runCatching { OnDemand.ADAPTER.decode(payload) }.getOrNull() }
                ?.response
                ?.takeIf { it.response_type == OnDemandType.RESPONSE_LOCAL_STATS_BROADCAST_CONFIG }
                ?.local_stats_broadcast_config
                ?.let { config -> config to log.received_date }
        }
        .maxByOrNull { it.second }
        ?.first

    /**
     * Asks [destNum] for its activity status, but first for its firmware version unless that is already known: a node
     * older than [MIN_FW_PLUS_VERSION_FOR_PRESENCE] (or one that never tells its version) is not sent the status query.
     * The answer arrives as RESPONSE_PRESENCE in the log.
     */
    open suspend fun requestPresenceChecked(destNum: Int, forceVersionCheck: Boolean = false): Boolean {
        val known = fwPlusVersionStampedFlow(destNum).first()
        var version = known?.first
        // A version below the minimum (or none at all) is asked about again once a week, not on every attempt: the node
        // may have been updated since, but a node that never answers is not pestered either.
        val lastCheck = maxOf(known?.second ?: 0L, versionAskedAt[destNum] ?: 0L)
        val due = forceVersionCheck || nowMillis - lastCheck > VERSION_RECHECK_MILLIS
        if ((version == null || version < MIN_FW_PLUS_VERSION_FOR_PRESENCE) && due) {
            versionAskedAt[destNum] = nowMillis
            requestFwPlusVersion(destNum)
            val fresh =
                withTimeoutOrNull(PRESENCE_VERSION_WAIT) {
                    fwPlusVersionStampedFlow(destNum).filterNotNull().first {
                        known == null || it.second > known.second
                    }
                }
            version = fresh?.first ?: version
        }
        if (version == null || version < MIN_FW_PLUS_VERSION_FOR_PRESENCE) return false
        radioController.requestOnDemand(destNum, OnDemandType.REQUEST_PRESENCE)
        return true
    }

    /** Sends REQUEST_PRESENCE_CONFIG to [destNum]; the answer arrives via [presenceConfigFlow]. */
    open suspend fun requestPresenceConfig(destNum: Int) {
        radioController.requestOnDemand(destNum, OnDemandType.REQUEST_PRESENCE_CONFIG)
    }

    /** Switches the activity status (presence) broadcasts on [destNum]; the radio answers with what it stored. */
    open suspend fun setPresenceConfig(destNum: Int, config: PresenceConfig) {
        radioController.setPresenceConfig(destNum, config)
    }

    /**
     * The most recent RESPONSE_PRESENCE_CONFIG logged for [destNum] at or after [sinceMillis], or `null` when none has
     * arrived (not asked yet, or the firmware is older than fw+ version [MIN_FW_PLUS_VERSION_FOR_PRESENCE]).
     */
    open fun presenceConfigFlow(destNum: Int, sinceMillis: Long): Flow<PresenceConfig?> =
        meshLogRepository.getLogsFrom(destNum, ON_DEMAND_PORT_NUM).map { decodeLatestPresenceConfig(it, sinceMillis) }

    private fun decodeLatestPresenceConfig(logs: List<MeshLog>, sinceMillis: Long): PresenceConfig? = logs
        .filter { it.received_date >= sinceMillis }
        .mapNotNull { log ->
            log.fromRadio.packet
                ?.decoded
                ?.payload
                ?.let { payload -> runCatching { OnDemand.ADAPTER.decode(payload) }.getOrNull() }
                ?.response
                ?.takeIf { it.response_type == OnDemandType.RESPONSE_PRESENCE_CONFIG }
                ?.presence_config
                ?.let { config -> config to log.received_date }
        }
        .maxByOrNull { it.second }
        ?.first

    companion object {
        /**
         * Minimum fw+ `version_number` that has the activity status (presence), OnDemand requests 35-39. It comes in
         * the same firmware release as the local stats settings (MT_SW_FIRMWARE v3).
         */
        const val MIN_FW_PLUS_VERSION_FOR_PRESENCE = 3

        /** Minimum fw+ `version_number` that has the local stats broadcast settings (OnDemand requests 30-32). */
        const val MIN_FW_PLUS_VERSION_FOR_LOCAL_STATS = 3

        /**
         * Minimum fw+ `version_number` (see [requestFwPlusVersion]/[fwPlusVersionFlow]) at which Sniffer is considered
         * supported -- agreed with firmware at 2 (not the originally-discussed 3), to preserve release-numbering
         * continuity.
         */
        const val MIN_FW_PLUS_VERSION_FOR_SNIFFER = 2
    }
}

private val PRESENCE_VERSION_WAIT = 20.seconds

/** How long an answer (or a missing one) about a node's firmware version holds before it is asked about again. */
private val VERSION_RECHECK_MILLIS = 7.days.inWholeMilliseconds
