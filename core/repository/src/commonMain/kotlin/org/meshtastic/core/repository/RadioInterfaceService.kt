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
package org.meshtastic.core.repository

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.isActive
import org.meshtastic.core.model.DeviceType
import org.meshtastic.core.model.InterfaceId
import org.meshtastic.core.model.MeshActivity
import org.meshtastic.proto.LockdownAuth
import org.meshtastic.proto.MeshPacket
import org.meshtastic.proto.MqttClientProxyMessage
import org.meshtastic.sdk.AdminApi
import org.meshtastic.sdk.AdminSessionStatus
import org.meshtastic.sdk.NodeId
import org.meshtastic.sdk.PacedMessageHandle
import org.meshtastic.sdk.RadioClient

/** Owns admission and revocation for work bound to one radio session. */
interface RadioSessionAuthority {
    /**
     * The radio session that still owns lifecycle completion, or null once teardown has joined its scope's work. The
     * session collector's inline handlers can still be finishing then; they are joined when the link closes.
     */
    val activeSession: StateFlow<RadioSessionContext?>

    /** Whether [session] still owns admission; false once teardown starts, while [activeSession] still holds it. */
    fun isSessionActive(session: RadioSessionContext): Boolean

    /**
     * The scope [session]'s work runs in while it owns admission, else null. Teardown cancels this scope and joins its
     * children before [activeSession] clears or a replacement session is admitted; a child that needs to finish (a
     * persistence unit) runs its body under `NonCancellable`.
     */
    fun sessionScope(session: RadioSessionContext): CoroutineScope?
}

/**
 * Runs [block] as a child of [session]'s scope and returns true, or false when the session is closed or closes first.
 * Teardown cancels [block]; the caller's cancellation cancels it too. A failure in [block] reaches the caller.
 */
@OptIn(ExperimentalCoroutinesApi::class)
suspend fun RadioSessionAuthority.runInSession(session: RadioSessionContext, block: suspend () -> Unit): Boolean {
    val scope = sessionScope(session) ?: return false
    val work =
        scope.async(start = CoroutineStart.UNDISPATCHED) {
            if (!isActive) return@async false
            block()
            true
        }
    // join, not a catch: detekt's SuspendFunSwallowedCancellation rejects returning from a CancellationException catch.
    try {
        work.join() // throws only for a cancelled caller
    } finally {
        work.cancel() // no-op once complete; a cancelled caller cancels the block
    }
    val failure = work.getCompletionExceptionOrNull()
    // The session closed under a caller that is still running: report it. A cancellation or failure the block raised
    // while the session is open reaches the caller.
    return when {
        failure is CancellationException && !scope.isActive -> false
        failure != null -> throw failure
        else -> work.await()
    }
}

/**
 * The selected radio and its SDK client: device selection, session admission and the per-session SDK clients.
 *
 * The SDK client owns connecting and reconnecting. This service builds one client per selected device, starts and stops
 * it, nudges it when the environment recovers, and derives [ServiceRepository.connectionState] from the client's
 * [org.meshtastic.sdk.ConnectionState] and the installed snapshot, which is what UI and features observe.
 */
@Suppress("TooManyFunctions")
interface RadioInterfaceService : RadioSessionAuthority {
    /** Captures the SDK admin API for a single active radio session. */
    fun adminForSession(session: RadioSessionContext): AdminApi? = clientForSession(session)?.admin

    /** Captures the SDK client for a single active radio session, or null once [session] no longer owns admission. */
    fun clientForSession(session: RadioSessionContext): RadioClient? = null

    /** Observes per-node admin status across radio session changes. */
    fun adminSessionStatus(node: NodeId): Flow<AdminSessionStatus> = flowOf(AdminSessionStatus.NoSession)

    /** Submits a mesh packet only while [session] owns transport admission. */
    fun sendPaced(session: RadioSessionContext, packet: MeshPacket): PacedMessageHandle? = null

    /** Queues authentication only while [session] owns the link. */
    fun tryLockdown(session: RadioSessionContext, auth: LockdownAuth): Boolean = false

    /** The device types supported by this platform's radio interface. */
    val supportedDeviceTypes: List<DeviceType>

    /** Queues a nodes-only refresh for the admitted SDK session. */
    fun requestNodeDbRefresh(session: RadioSessionContext): Boolean = false

    /** Flow of the current device address. */
    val currentDeviceAddressFlow: StateFlow<String?>

    /**
     * Monotonically increasing generation bumped on every app session, one per SDK session, a reconnect included.
     * Consumers use this to discard state retained from a previous session. Stub implementations expose a constant zero
     * flow.
     */
    val sessionGeneration: StateFlow<Long>

    /**
     * Whether the virtual demo transports may be offered and bound right now.
     *
     * @see RadioLinks.mockTransportEnabled
     */
    val mockTransportEnabled: StateFlow<Boolean>

    /**
     * Whether this build carries the packet capture the replay transport needs. False means selecting a replay address
     * would fall back to the plain mock, so callers offering a replay device must hide it.
     */
    val isReplayTransportAvailable: Boolean

    /** Flow of radio activity events. */
    val meshActivity: Flow<MeshActivity>

    /** Reports one frame received from the radio on [meshActivity]. */
    fun reportReceiveActivity() = Unit

    /** Reports one packet the app queued for the radio on [meshActivity]. */
    fun reportSendActivity() = Unit

    /** Hands a broker message to the active session's MQTT client proxy; false when no session can take it. */
    suspend fun deliverMqttProxy(message: MqttClientProxyMessage): Boolean = false

    /**
     * Connects the selected radio: starts its client, or asks a client waiting out a reconnect backoff to try now. A
     * client that failed or was disconnected is replaced by a fresh one.
     */
    fun connect()

    /**
     * Revokes app session admission and disconnects the selected radio's client after its session work drains. Safe to
     * call with nothing connected. Suspends until teardown completes.
     */
    suspend fun disconnect()

    /**
<<<<<<< ours
     * Like [disconnect], for switching to another device: the open connection is not closed and no goodbye is sent, it
     * is passed on to the background collection of that device. Implementations without that keep [disconnect].
     */
    suspend fun disconnectForSwitch() = disconnect()

    /**
     * Silent in-place transport restart for handshake stalls: tears down the active transport and re-establishes it in
     * place, without touching the connection-request gate or the selected device address.
     *
     * Both transport families use this recovery path but with different trigger timings: TCP/USB reach it through the
     * fast-path watchdog (~12s after the last meaningful handshake packet), while BLE reaches it after the
     * retry-exhausted path (~30s/60s watchdog plus a ~15s retry window). In both cases the symptom is identical: the
     * transport itself may still be physically [ConnectionState.Connected] (e.g. a TCP socket whose radio firmware has
     * stopped responding to `want_config_id`, or a BLE link whose GATT peer has stalled), so flipping app-level state
     * to [ConnectionState.Disconnected] alone leaves a split-brain: transport Connected + `connectionRequested=true` +
     * a live `RadioTransport` handle, which then blocks same-node reconnect via [setDeviceAddress]'s fast-path. This
     * method breaks that deadlock by cycling the transport in place.
     *
     * Contract:
     * - Preserves the selected device address (does not modify [currentDeviceAddressFlow]).
     * - Preserves the `connectionRequested` gate; **MUST NOT** clear it. Safe to call concurrently with an explicit
     *   [disconnect] — the internal gate check makes it a no-op in that case.
     * - Safe to call when no transport is running — implementations must no-op.
     * - Does **NOT** bypass selected-device validation; the replacement transport is built from the same bonded address
     *   via the normal start path.
     * - Emits ordinary transport-level transitions through the existing [RadioTransportCallback] surface, so observers
     *   see the transient [ConnectionState.DeviceSleep] state followed by [ConnectionState.Connected] when the
     *   replacement transport connects. (No [ConnectionState.Connecting] is emitted at the transport layer — that is an
     *   app-level state set by [MeshConnectionManager], not a transport callback.)
     *
     * Suspends until the teardown/restart cycle completes.
     */
    suspend fun restartTransport()

    /**
     * Requests that the next BLE transport connection invalidates Android's GATT service cache before service
     * discovery. Used after OTA firmware updates where the device reboots with a potentially different BLE service
     * table on the same MAC address.
     *
     * The flag is one-shot: consumed on the first connect after being set.
||||||| base
     * Silent in-place transport restart for handshake stalls: tears down the active transport and re-establishes it in
     * place, without touching the connection-request gate or the selected device address.
     *
     * Both transport families use this recovery path but with different trigger timings: TCP/USB reach it through the
     * fast-path watchdog (~12s after the last meaningful handshake packet), while BLE reaches it after the
     * retry-exhausted path (~30s/60s watchdog plus a ~15s retry window). In both cases the symptom is identical: the
     * transport itself may still be physically [ConnectionState.Connected] (e.g. a TCP socket whose radio firmware has
     * stopped responding to `want_config_id`, or a BLE link whose GATT peer has stalled), so flipping app-level state
     * to [ConnectionState.Disconnected] alone leaves a split-brain: transport Connected + `connectionRequested=true` +
     * a live `RadioTransport` handle, which then blocks same-node reconnect via [setDeviceAddress]'s fast-path. This
     * method breaks that deadlock by cycling the transport in place.
     *
     * Contract:
     * - Preserves the selected device address (does not modify [currentDeviceAddressFlow]).
     * - Preserves the `connectionRequested` gate; **MUST NOT** clear it. Safe to call concurrently with an explicit
     *   [disconnect] — the internal gate check makes it a no-op in that case.
     * - Safe to call when no transport is running — implementations must no-op.
     * - Does **NOT** bypass selected-device validation; the replacement transport is built from the same bonded address
     *   via the normal start path.
     * - Emits ordinary transport-level transitions through the existing [RadioTransportCallback] surface, so observers
     *   see the transient [ConnectionState.DeviceSleep] state followed by [ConnectionState.Connected] when the
     *   replacement transport connects. (No [ConnectionState.Connecting] is emitted at the transport layer — that is an
     *   app-level state set by [MeshConnectionManager], not a transport callback.)
     *
     * Suspends until the teardown/restart cycle completes.
     */
    suspend fun restartTransport()

    /**
     * Requests that the next BLE transport connection invalidates Android's GATT service cache before service
     * discovery. Used after OTA firmware updates where the device reboots with a potentially different BLE service
     * table on the same MAC address.
     *
     * The flag is one-shot: consumed on the first connect after being set.
=======
     * Requests that the next Bluetooth connection refreshes Android's GATT service cache before service discovery,
     * after a firmware update that may have changed the radio's service table on the same address. Cleared by
     * [disconnect] and by selecting a different radio.
>>>>>>> up
     */
    fun requestGattCacheInvalidationOnNextConnect()

    /** Returns the current device address. */
    fun getDeviceAddress(): String?

    /** Sets the device address to connect to. */
    fun setDeviceAddress(deviceAddr: String?): Boolean

    /** Constructs a full radio address for the specific interface type. */
    fun toInterfaceAddress(interfaceId: InterfaceId, rest: String): String

    /** Flow of user-facing connection error messages (e.g. a radio that gave its slot to another client). */
    val connectionError: Flow<String>
}
