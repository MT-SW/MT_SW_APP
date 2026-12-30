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
package org.meshtastic.sdk.firmwareupdate.dfu

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.runTest
import org.meshtastic.sdk.LogSink
import org.meshtastic.sdk.firmwareupdate.link.FakeFirmwareLink
import org.meshtastic.sdk.firmwareupdate.link.FakeLinkPeripheral
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

/** The DFU connect keeps its first link, and clears the platform's service cache only once setup on it has failed. */
internal class DfuServiceCacheRefreshTest {

    private val address = "AA:BB:CC:DD:EE:F0"
    private val dfuAddress = "AA:BB:CC:DD:EE:F1"
    private val link = FakeFirmwareLink()
    private val connection = link.connection.apply { invalidateServiceCacheResult = true }
    private val transport = LegacyDfuTransport(link, address, Dispatchers.Unconfined, log = LogSink.Silent)

    @Test
    fun `uses the first link to a bootloader at the radio address`() = runTest {
        // Android 17 holds a dropped link for 4 s, and a reconnect inside that window fails its second MTU exchange.
        link.emitDevice(FakeLinkPeripheral(address))

        transport.connectToDfuMode().getOrThrow()

        assertEquals(listOf("connect", "profile"), connection.calls)
    }

    @Test
    fun `clears the service cache while still connected when setup fails at the radio address`() = runTest {
        // The scan reports the address in another case than the radio's.
        link.emitDevice(FakeLinkPeripheral(address.lowercase()))
        connection.missingServices += LegacyDfuUuids.SERVICE

        assertTrue(transport.connectToDfuMode().isFailure)

        assertEquals(listOf("connect", "profile", "invalidate", "disconnect"), connection.calls)
    }

    @Test
    fun `connects again on the attempt after a failed setup`() = runTest {
        link.emitDevice(FakeLinkPeripheral(address))
        connection.missingServices += LegacyDfuUuids.SERVICE
        connection.onDisconnect = { connection.missingServices.clear() }

        assertTrue(transport.connectToDfuMode().isFailure)
        transport.connectToDfuMode().getOrThrow()

        assertEquals(1, connection.invalidateServiceCacheCalls)
        assertEquals(2, connection.connectAndAwaitCalls)
    }

    @Test
    fun `leaves the service cache alone when setup fails at MAC plus one`() = runTest {
        link.emitDevice(FakeLinkPeripheral(dfuAddress))
        connection.missingServices += LegacyDfuUuids.SERVICE

        assertTrue(transport.connectToDfuMode().isFailure)

        assertEquals(0, connection.invalidateServiceCacheCalls)
    }

    @Test
    fun `does not subscribe to the control point of the radio's application`() = runTest {
        // Bluefruit's BLEDfu, the application side, reports DFU revision 1.
        link.emitDevice(FakeLinkPeripheral(address))
        connection.service.enqueueRead(LEGACY_DFU_VERSION_UUID, byteArrayOf(0x01, 0x00))
        val subscriptionFailure = IllegalStateException("subscribed")
        connection.service.observeBeforeSubscriptionExceptionByCharacteristic[LegacyDfuUuids.CONTROL_POINT] =
            subscriptionFailure

        assertIs<LegacyDfuException.UnsupportedBootloader>(transport.connectToDfuMode().exceptionOrNull())
    }
}
