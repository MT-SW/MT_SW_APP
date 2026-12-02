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
package org.meshtastic.core.service

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withTimeoutOrNull
import okio.ByteString
import okio.ByteString.Companion.toByteString
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.model.MeshLog
import org.meshtastic.core.model.NodeAddress
import org.meshtastic.core.model.util.ON_DEMAND_PORT_NUM
import org.meshtastic.core.model.util.privatePortNumUnknownFields
import org.meshtastic.core.repository.GpioReplies
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.core.repository.NodeManager
import org.meshtastic.core.repository.RadioConfigRepository
import org.meshtastic.core.repository.RadioInterfaceService
import org.meshtastic.core.repository.RadioRequestRejectedException
import org.meshtastic.proto.AdminMessage
import org.meshtastic.proto.Data
import org.meshtastic.proto.HardwareMessage
import org.meshtastic.proto.LocalStatsBroadcastConfig
import org.meshtastic.proto.MeshPacket
import org.meshtastic.proto.OnDemand
import org.meshtastic.proto.OnDemandRequest
import org.meshtastic.proto.OnDemandType
import org.meshtastic.proto.PortNum
import org.meshtastic.proto.PresenceConfig
import org.meshtastic.proto.RemoteHardwarePin
import org.meshtastic.sdk.AdminResult
import org.meshtastic.sdk.NodeId
import org.meshtastic.sdk.RadioClient
import org.meshtastic.sdk.SendOutcome

/** The MT_SW commands the SDK has no API for: OnDemand queries and Remote Hardware (GPIO) control. */
@Suppress("TooManyFunctions")
@SingleIn(AppScope::class)
@Inject
class MtswCommands(
    private val radio: RadioInterfaceService,
    private val nodeManager: NodeManager,
    private val radioConfigRepository: RadioConfigRepository,
    private val meshLogRepository: MeshLogRepository,
    private val gpioReplies: GpioReplies,
) {
    private fun client(operation: String): RadioClient =
        radio.activeSession.value?.let(radio::clientForSession) ?: throw RadioRequestRejectedException(operation)

    suspend fun requestOnDemand(destNum: Int, requestType: OnDemandType) {
        sendOnDemand(destNum, OnDemand(request = OnDemandRequest(request_type = requestType)))
    }

    /**
     * Asks [destNum] for its favorite and ignored nodes. The firmware answers only a node holding one of its admin
     * keys, so the request goes the encrypted way of remote admin messages, not on the node's channel.
     */
    suspend fun requestRemoteNodeLists(destNum: Int) {
        val request = OnDemandRequest(request_type = OnDemandType.REQUEST_FAVORITE_IGNORED_NODES)
        sendOnDemand(destNum, OnDemand(request = request), adminChannelIndex(destNum))
    }

    suspend fun setLocalStatsBroadcastConfig(destNum: Int, config: LocalStatsBroadcastConfig) {
        sendOnDemand(
            destNum,
            OnDemand(
                request =
                OnDemandRequest(
                    request_type = OnDemandType.REQUEST_SET_LOCAL_STATS_BROADCAST_CONFIG,
                    local_stats_broadcast_config = config,
                ),
            ),
            setChannel(destNum),
        )
    }

    suspend fun setPresenceConfig(destNum: Int, config: PresenceConfig) {
        sendOnDemand(
            destNum,
            OnDemand(
                request =
                OnDemandRequest(
                    request_type = OnDemandType.REQUEST_SET_PRESENCE_CONFIG,
                    presence_config = config,
                ),
            ),
            setChannel(destNum),
        )
    }

    /**
     * The firmware takes a settings change only from the attached phone or from a node holding one of its admin keys,
     * so a change for a remote node goes the encrypted way of remote admin messages. Our own node is left as it was.
     */
    private fun setChannel(destNum: Int): Int? =
        if (destNum == nodeManager.myNodeNum.value) null else adminChannelIndex(destNum)

    private suspend fun sendOnDemand(destNum: Int, onDemand: OnDemand, onChannel: Int? = null) {
        val client = client("OnDemand request")
        Logger.i { "OnDemand: ${onDemand.request?.request_type} -> ${destNum.toUInt()}, channel $onChannel" }
        val data =
            Data.Builder()
                .also { wb ->
                    wb.payload = onDemand.encode().toByteString()
                    wb.want_response = true
                    // No PortNum constant exists for 354 (OnDemand/Sniffer) -- see PrivatePortNum.kt.
                    wb.addUnknownFields(privatePortNumUnknownFields(ON_DEMAND_PORT_NUM))
                }
                .build()
        val channel = onChannel ?: nodeManager.nodeDBbyNodeNum[destNum]?.channel ?: 0
        client.send(packet(destNum, channel, wantAck = false, data))
    }

    suspend fun writeGpio(destNum: Int, gpioMask: Long, gpioValue: Long): Boolean {
        val hw =
            HardwareMessage.Builder()
                .also { wb ->
                    wb.type = HardwareMessage.Type.WRITE_GPIOS
                    wb.gpio_mask = gpioMask
                    wb.gpio_value = gpioValue
                }
                .build()
        // Older firmware takes these on the "gpio" channel, newer like a remote admin message (gpioChannelFor).
        val channel = gpioChannelFor(destNum)
        val data =
            Data.Builder()
                .also { wb ->
                    wb.portnum = PortNum.REMOTE_HARDWARE_APP
                    wb.payload = hw.encode().toByteString()
                }
                .build()
        val handle = client("GPIO write").send(packet(destNum, channel, wantAck = true, data))
        val confirmed = withTimeoutOrNull(ACK_TIMEOUT_MS) { handle.await() } is SendOutcome.Success
        Logger.i { "GPIO: zapis do węzła ${destNum.toUInt()}, potwierdzony: $confirmed" }
        return confirmed
    }

    suspend fun readGpio(destNum: Int, gpioMask: Long): Long? {
        val hw =
            HardwareMessage.Builder()
                .also { wb ->
                    wb.type = HardwareMessage.Type.READ_GPIOS
                    wb.gpio_mask = gpioMask
                }
                .build()
        val channel = gpioChannelFor(destNum)
        val data =
            Data.Builder()
                .also { wb ->
                    wb.portnum = PortNum.REMOTE_HARDWARE_APP
                    wb.payload = hw.encode().toByteString()
                    wb.want_response = true
                }
                .build()
        return gpioReplies.await(destNum) {
            client("GPIO read").send(packet(destNum, channel, wantAck = true, data))
        }
    }

    /** When the firmware version of a node was last asked for because of GPIO control (ms), per node. */
    private val gpioVersionAskedAt = mutableMapOf<Int, Long>()

    /** The newest firmware version number (and when it was received) the node has told us, from the log. */
    private suspend fun knownFwPlusVersion(destNum: Int): Pair<Int, Long>? =
        meshLogRepository.getLogsFrom(destNum, ON_DEMAND_PORT_NUM).map(::latestFwPlusVersion).first()

    /** The newest firmware version number (and when it was received) found in the on-demand [logs]. */
    private fun latestFwPlusVersion(logs: List<MeshLog>): Pair<Int, Long>? = logs
        .mapNotNull { log ->
            log.fromRadio.packet
                ?.decoded
                ?.payload
                ?.let { payload -> runCatching { OnDemand.ADAPTER.decode(payload) }.getOrNull() }
                ?.response
                ?.takeIf { it.response_type == OnDemandType.RESPONSE_FW_PLUS_VERSION }
                ?.fw_plus_version
                ?.version_number
                ?.let { version -> version to log.received_date }
        }
        .maxByOrNull { it.second }

    /**
     * Which channel the Remote Hardware (GPIO) command goes out on. A node that told us it runs MT_SW_FIRMWARE v3 or
     * newer is controlled without the "gpio" channel, through the remote admin (the admin keys), so the same encrypted
     * way as other remote admin messages is used. For any other node the "gpio" channel is used. A node that has not
     * told its version (or runs an older one) is asked again at most once a week, not on every command.
     */
    private suspend fun gpioChannelFor(destNum: Int): Int {
        val known = knownFwPlusVersion(destNum)
        var version = known?.first
        val lastCheck = maxOf(known?.second ?: 0L, gpioVersionAskedAt[destNum] ?: 0L)
        if (
            (version == null || version < MIN_FW_PLUS_VERSION_FOR_GPIO_ADMIN) &&
            nowMillis - lastCheck > GPIO_VERSION_RECHECK_MS
        ) {
            gpioVersionAskedAt[destNum] = nowMillis
            Logger.i { "GPIO: pytam węzeł ${destNum.toUInt()} o wersję firmware (znana: $version)" }
            safeCatching { requestOnDemand(destNum, OnDemandType.REQUEST_FW_PLUS_VERSION) }
            val fresh =
                withTimeoutOrNull(GPIO_VERSION_WAIT_MS) {
                    meshLogRepository
                        .getLogsFrom(destNum, ON_DEMAND_PORT_NUM)
                        .map { knownFwPlusVersion(destNum) }
                        .first { it != null && (known == null || it.second > known.second) }
                }
            version = fresh?.first ?: version
        }
        val admin = version != null && version >= MIN_FW_PLUS_VERSION_FOR_GPIO_ADMIN
        val channel = if (admin) adminChannelIndex(destNum) else GPIO_CHANNEL_INDEX
        Logger.i {
            "GPIO: węzeł ${destNum.toUInt()}, wersja firmware $version, " +
                (if (admin) "przez zdalnego admina (bez kanału gpio)" else "kanałem gpio") +
                ", kanał $channel"
        }
        return channel
    }

    suspend fun requestGpioPins(destNum: Int): List<RemoteHardwarePin>? {
        Logger.i { "GPIO: pytam węzeł ${destNum.toUInt()} o listę pinów przez zdalnego admina" }
        val result = safeCatching {
            client("GPIO pins")
                .admin
                .forNode(NodeId(destNum))
                .getModuleConfig(AdminMessage.ModuleConfigType.REMOTEHARDWARE_CONFIG)
        }
            .getOrNull()
        val pins = (result as? AdminResult.Success)?.value?.remote_hardware?.available_pins
        Logger.i { "GPIO: lista pinów z węzła ${destNum.toUInt()}: ${pins?.size ?: "brak odpowiedzi"}" }
        return pins
    }

    fun gpioAdminSupportedFlow(destNum: Int): Flow<Boolean> =
        meshLogRepository.getLogsFrom(destNum, ON_DEMAND_PORT_NUM).map { logs ->
            (latestFwPlusVersion(logs)?.first ?: 0) >= MIN_FW_PLUS_VERSION_FOR_GPIO_ADMIN
        }

    suspend fun checkGpioVersion(destNum: Int) {
        if (destNum == nodeManager.myNodeNum.value) return
        gpioChannelFor(destNum)
    }

    private fun adminChannelIndex(toNum: Int): Int {
        val myNum = nodeManager.myNodeNum.value ?: return 0
        val both =
            nodeManager.nodeDBbyNodeNum[myNum]?.hasPKC == true && nodeManager.nodeDBbyNodeNum[toNum]?.hasPKC == true
        return if (myNum != toNum && both) NodeAddress.PKC_CHANNEL_INDEX else 0
    }

    private suspend fun packet(to: Int, channel: Int, wantAck: Boolean, data: Data): MeshPacket {
        val configured = radioConfigRepository.localConfigFlow.firstOrNull()?.lora?.hop_limit ?: 0
        val hops = configured.takeIf { it > 0 } ?: DEFAULT_HOP_LIMIT
        val pki = channel == NodeAddress.PKC_CHANNEL_INDEX
        val node = nodeManager.nodeDBbyNodeNum[to]
        val key = node?.let { it.publicKey ?: it.user.public_key } ?: ByteString.EMPTY
        return MeshPacket.Builder()
            .also { wb ->
                wb.to = to
                wb.want_ack = wantAck
                wb.hop_limit = hops
                wb.hop_start = hops
                wb.channel = if (pki) 0 else channel
                if (pki) {
                    wb.pki_encrypted = true
                    wb.public_key = key
                }
                wb.decoded = data
            }
            .build()
    }

    private companion object {
        const val DEFAULT_HOP_LIMIT = 3
        const val ACK_TIMEOUT_MS = 30_000L

        /** Index of the dedicated "gpio" channel, per Remote Hardware setup convention. */
        const val GPIO_CHANNEL_INDEX = 1

        /** The firmware version number (MT_SW_FIRMWARE v3) from which GPIO control goes through the remote admin. */
        const val MIN_FW_PLUS_VERSION_FOR_GPIO_ADMIN = 3

        /** A node with an unknown or older firmware version is asked for it again at most once a week. */
        const val GPIO_VERSION_RECHECK_MS = 7L * 24 * 60 * 60 * 1000
        const val GPIO_VERSION_WAIT_MS = 10_000L
    }
}
