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
package org.meshtastic.feature.node.domain.usecase

import dev.mokkery.MockMode
import dev.mokkery.answering.returns
import dev.mokkery.every
import dev.mokkery.mock
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import org.meshtastic.core.model.EventFirmwareEdition
import org.meshtastic.core.model.Node
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.core.testing.device.FakeDeviceHardwareRepository
import org.meshtastic.core.testing.device.FakeFirmwareReleaseRepository
import org.meshtastic.core.testing.node.FakeNodeRepository
import org.meshtastic.core.testing.packet.FakeMeshLogRepository
import org.meshtastic.core.testing.platform.FakeLocaleUnitsProvider
import org.meshtastic.core.testing.radio.FakeRadioConfigRepository
import org.meshtastic.feature.node.detail.NodeRequestActions
import org.meshtastic.proto.FirmwareEdition
import org.meshtastic.proto.MyNodeInfo
import kotlin.test.Test
import kotlin.test.assertEquals

/** The firmware edition row shows the event display name, and the enum name when no event metadata is known. */
class FirmwareEditionDisplayNameUseCaseTest {

    private val nodeRequestActions =
        mock<NodeRequestActions>(MockMode.autofill).also {
            every { it.lastTracerouteTime } returns MutableStateFlow(null)
            every { it.lastRequestNeighborTimes } returns MutableStateFlow(emptyMap())
        }

    private val eventFirmware =
        FixedEventFirmwareRepository(mapOf("DEFCON" to EventFirmwareEdition(displayName = EVENT_NAME)))

    private fun useCase(): CommonGetNodeDetailsUseCase {
        val meshLogs = FakeMeshLogRepository()
        val withEdition =
            object : MeshLogRepository by meshLogs {
                override fun getMyNodeInfo(): Flow<MyNodeInfo?> =
                    flowOf(MyNodeInfo.Builder().also { it.firmware_edition = FirmwareEdition.DEFCON }.build())
            }
        return CommonGetNodeDetailsUseCase(
            nodeRepository = FakeNodeRepository().apply { setOurNode(Node(num = 1)) },
            meshLogRepository = withEdition,
            radioConfigRepository = FakeRadioConfigRepository(),
            deviceHardwareRepository = FakeDeviceHardwareRepository(),
            deviceLinkRepository = mock(MockMode.autofill),
            deviceModelRepository = mock(MockMode.autofill),
            firmwareReleaseRepository = FakeFirmwareReleaseRepository(),
            nodeRequestActions = nodeRequestActions,
            localeUnitsProvider = FakeLocaleUnitsProvider(),
            eventFirmwareRepository = eventFirmware,
        )
    }

    @Test
    fun `the edition row follows the manifest and falls back to the enum name`() = runTest {
        // The use case computes on Dispatchers.Default, so wait for each value instead of advancing virtual time.
        val shown = MutableStateFlow<String?>(null)
        backgroundScope.launch {
            useCase().invoke(1).collect { shown.value = it.metricsState.firmwareEditionDisplayName }
        }
        // The enum name may show first, until the event metadata arrives.
        assertEquals(EVENT_NAME, shown.first { it == EVENT_NAME })

        eventFirmware.publish(emptyMap())

        assertEquals("DEFCON", shown.first { it != EVENT_NAME })
    }
}

private const val EVENT_NAME = "DEF CON 34"
