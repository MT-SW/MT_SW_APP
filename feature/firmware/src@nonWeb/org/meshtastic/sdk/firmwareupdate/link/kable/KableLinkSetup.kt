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
package org.meshtastic.sdk.firmwareupdate.link.kable

import com.juul.kable.Peripheral
import com.juul.kable.PeripheralBuilder
import com.juul.kable.ScannerBuilder

/**
 * What the host application contributes to the firmware updater's Kable link: how its Kable scanners and peripherals
 * are built, and what it records about the connection that is open. Implement it once and pass it to
 * [createKableFirmwareUpdater]. The host owns one Kable setup, including its thread pool, so the link takes it from
 * here rather than building a second.
 */
public interface KableLinkSetup {
    /** Applies the host's scanner options and Kable logging to [builder]. */
    public fun configureScanner(builder: ScannerBuilder)

    /**
     * Applies the host's peripheral options, Kable logging and observation-failure handling to [builder]. [autoConnect]
     * is read when Kable connects, so the link can switch a peripheral from a direct connect to `autoConnect`.
     */
    public fun configurePeripheral(builder: PeripheralBuilder, address: String, autoConnect: () -> Boolean)

    /** A connection took ownership of [peripheral], which is connecting to [address]. */
    public fun connectionOpened(peripheral: Peripheral, address: String)

    /** False where the platform's own service filter drops or mismatches devices, so the link checks them itself. */
    val trustsServiceFilter: Boolean
        get() = true

    /** A connect to [address] failed; [reachedServices] when it got as far as service discovery. */
    fun connectionFailed(peripheral: Peripheral, address: String, reachedServices: Boolean) {}

    /** A connection released [peripheral]. A host that tracks a current peripheral clears it only if it is this one. */
    public fun connectionClosed(peripheral: Peripheral)

    /**
     * The failure to carry as the cause of the scan-start failure the update reports for a scan that could not start. A
     * host returns its own typed exception wrapping [cause], so its error reporting recognizes the failure.
     * [retryAfterMillis] is how long the platform asks to wait before scanning again, or null when it gave no time; it
     * is a plain `Long` so the function keeps its name on the JVM, where a `Duration` parameter is name-mangled.
     */
    public fun scanStartCause(reason: ScanStartReason, cause: Throwable, retryAfterMillis: Long?): Throwable

    /** [error] as the host's "this device has no Bluetooth LE" failure, or `null` when the host has no such type. */
    public fun bluetoothUnsupported(error: IllegalStateException): Throwable?
}

/** Why a scan could not start. */
public enum class ScanStartReason {
    /** The platform refused to register the scan application. */
    ApplicationRegistrationFailed,

    /** The scan permission is not granted. */
    MissingScanPermission,

    /** The platform's scan-start quota is spent. */
    ScanningTooFrequently,

    /** Bluetooth is switched off. */
    BluetoothDisabled,

    /** Location services are off, which the platform needs for scanning. */
    LocationServicesDisabled,
}
