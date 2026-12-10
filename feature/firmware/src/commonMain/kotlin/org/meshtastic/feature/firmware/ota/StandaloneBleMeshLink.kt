/*
 * Copyright (c) 2025-2026 Meshtastic LLC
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
package org.meshtastic.feature.firmware.ota

import co.touchlab.kermit.Logger
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import okio.ByteString.Companion.toByteString
import org.meshtastic.core.ble.BleCharacteristic
import org.meshtastic.core.ble.BleConnectionFactory
import org.meshtastic.core.ble.BleConnectionState
import org.meshtastic.core.ble.BleService
import org.meshtastic.core.ble.BleWriteType
import org.meshtastic.core.ble.MeshtasticBleConstants
import org.meshtastic.core.ble.MeshtasticBleDevice
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.model.util.anonymize
import org.meshtastic.proto.AdminMessage
import org.meshtastic.proto.ClientNotification
import org.meshtastic.proto.Data
import org.meshtastic.proto.FromRadio
import org.meshtastic.proto.MeshPacket
import org.meshtastic.proto.OTAMode
import org.meshtastic.proto.PortNum
import org.meshtastic.proto.ToRadio
import kotlin.concurrent.Volatile
import kotlin.time.Duration.Companion.seconds
import kotlin.uuid.Uuid

private val TO_RADIO = Uuid.parse("f75c76d2-129e-4dad-a1dd-7866124401e7")
private val FROM_RADIO = Uuid.parse("2c55e69e-4993-11ed-b878-0242ac120002")
private const val POLL_DELAY_MS = 150L
private const val NODE_NUM_WAIT_SECONDS = 15
private const val CONNECT_TIMEOUT_SECONDS = 20
private const val CONFIG_ID = 69420
private const val ADMIN_HOP_LIMIT = 0
private const val NOTIFICATION_BUFFER = 8

/**
 * A [MeshLink] straight to a working ESP32 over Bluetooth, with no connection to the app: it connects to the device,
 * asks for the configuration only to learn the node number, and sends the OTA request to that node itself. The device
 * answers with a client notification, which is how the update learns whether it has an OTA partition.
 */
class StandaloneBleMeshLink(
    private val address: String,
    connectionFactory: BleConnectionFactory,
    dispatcher: CoroutineDispatcher,
) : MeshLink {
    private val scope = CoroutineScope(SupervisorJob() + dispatcher)
    private val connection = connectionFactory.create(scope, "Standalone OTA")
    private val toRadio = BleCharacteristic(TO_RADIO)
    private val fromRadio = BleCharacteristic(FROM_RADIO)
    // No replay: a collector sees only the notifications that arrive after it starts, as MeshLink asks.
    private val received = MutableSharedFlow<ClientNotification>(extraBufferCapacity = NOTIFICATION_BUFFER)

    @Volatile private var learnedNodeNum: Int? = null

    @Volatile private var service: BleService? = null
    private var pollJob: Job? = null

    override val notifications: Flow<ClientNotification>
        get() = received

    override val nodeNum: Int?
        get() = learnedNodeNum

    /** Nothing else listens on this link, so there is nothing to redirect. */
    override suspend fun <T> withOtaPreflight(block: suspend () -> T): T = block()

    override suspend fun prepare() {
        Logger.i { "Standalone OTA: connecting to ${address.anonymize()} to learn the node number" }
        val state = connection.connectAndAwait(MeshtasticBleDevice(address), CONNECT_TIMEOUT_SECONDS.seconds)
        if (state is BleConnectionState.Disconnected) {
            Logger.w { "Standalone OTA: connection failed (state=$state)" }
            throw OtaProtocolException.ConnectionFailed(
                "Could not connect to the device over Bluetooth. Bring it closer and check it is on.",
            )
        }
        connection.profile(MeshtasticBleConstants.SERVICE_UUID) { svc ->
            service = svc
            val request = ToRadio.Builder().also { it.want_config_id = CONFIG_ID }.build()
            svc.write(toRadio, request.encode(), BleWriteType.WITH_RESPONSE)
            Logger.i { "Standalone OTA: configuration requested" }
            pollJob = launch {
                while (isActive) {
                    val bytes = safeCatching { svc.read(fromRadio) }.getOrDefault(ByteArray(0))
                    if (bytes.isEmpty()) delay(POLL_DELAY_MS) else handleFrame(bytes)
                }
            }
        }
        val known =
            withTimeoutOrNull(NODE_NUM_WAIT_SECONDS.seconds) {
                while (learnedNodeNum == null) delay(POLL_DELAY_MS)
                true
            }
        if (known == null) {
            Logger.w { "Standalone OTA: no node number received from the device" }
            release()
            throw OtaProtocolException.ConnectionFailed(
                "The device did not answer over Bluetooth, so the update mode cannot be started.",
            )
        }
        Logger.i { "Standalone OTA: node number learned" }
    }

    private fun handleFrame(bytes: ByteArray) {
        val frame = runCatching { FromRadio.ADAPTER.decode(bytes) }.getOrNull() ?: return
        frame.my_info?.let { learnedNodeNum = it.my_node_num }
        frame.clientNotification?.let {
            Logger.i { "Standalone OTA: the device sent a notification" }
            received.tryEmit(it)
        }
    }

    override suspend fun requestOtaReboot(mode: Int, hash: ByteArray?) {
        val num = learnedNodeNum ?: return
        val svc = service ?: return
        val event =
            AdminMessage.OTAEvent.Builder()
                .also {
                    it.reboot_ota_mode = OTAMode.fromValue(mode) ?: OTAMode.NO_REBOOT_OTA
                    it.ota_hash = (hash ?: ByteArray(0)).toByteString()
                }
                .build()
        val admin = AdminMessage.Builder().also { it.ota_request = event }.build()
        val data =
            Data.Builder()
                .also {
                    it.portnum = PortNum.ADMIN_APP
                    it.payload = admin.encode().toByteString()
                    it.want_response = true
                }
                .build()
        val packet =
            MeshPacket.Builder()
                .also {
                    it.to = num
                    it.want_ack = true
                    it.hop_limit = ADMIN_HOP_LIMIT
                    it.id = (1..Int.MAX_VALUE).random()
                    it.decoded = data
                }
                .build()
        Logger.i { "Standalone OTA: sending the OTA request straight to the device (mode=$mode)" }
        svc.write(toRadio, ToRadio.Builder().also { it.packet = packet }.build().encode(), BleWriteType.WITH_RESPONSE)
    }

    override suspend fun release() {
        Logger.i { "Standalone OTA: closing the Bluetooth link" }
        pollJob?.cancel()
        pollJob = null
        safeCatching { connection.disconnect() }
        service = null
        scope.cancel()
    }
}
