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
package org.meshtastic.feature.node.list

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import dev.mokkery.MockMode
import dev.mokkery.answering.returns
import dev.mokkery.every
import dev.mokkery.matcher.any
import dev.mokkery.mock
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.meshtastic.core.common.di.AppGraphHolder
import org.meshtastic.core.model.Node
import org.meshtastic.core.repository.ConnectionStateProvider
import org.meshtastic.core.repository.NodeManager
import org.meshtastic.core.repository.RadioConfigRepository
import org.meshtastic.core.testing.FakeDeviceHardwareRepository
import org.meshtastic.core.testing.FakeLocaleUnitsProvider
import org.meshtastic.core.testing.FakeMeshLogRepository
import org.meshtastic.core.testing.FakeNodeRepository
import org.meshtastic.core.testing.FakeRadioController
import org.meshtastic.core.testing.FakeRadioInterfaceService
import org.meshtastic.core.testing.FakeUiPrefs
import org.meshtastic.core.ui.theme.AppTheme
import org.meshtastic.feature.node.component.NODE_FILTER_SEARCH_BAR_INPUT_FIELD_TAG
import org.meshtastic.feature.node.detail.NodeManagementActions
import org.meshtastic.feature.node.detail.NodeRequestActions
import org.meshtastic.feature.node.di.FeatureNodeCommonMainMtswAccessors
import org.meshtastic.feature.node.domain.usecase.GetFilteredNodesUseCase
import org.meshtastic.proto.LocalConfig
import org.meshtastic.proto.User
import org.meshtastic.sdk.ConnectionState
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalTestApi::class, ExperimentalCoroutinesApi::class)
class NodeListSearchTest {

    private lateinit var viewModel: NodeListViewModel

    private fun node(num: Int, longName: String, shortName: String) = Node(
        num = num,
        user =
        User.Builder()
            .also {
                it.id = "!%08x".format(num)
                it.long_name = longName
                it.short_name = shortName
            }
            .build(),
    )

    private val ours = node(num = 1, longName = "Base Station", shortName = "BASE")
    private val remote = node(num = 42, longName = "Ridge Runner", shortName = "RDGE")

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        // MT_SW: the list screen reads the "import menu in the top bar" option from the graph.
        val accessors = mock<FeatureNodeCommonMainMtswAccessors>(MockMode.autofill)
        every { accessors.uiPrefs } returns FakeUiPrefs()
        AppGraphHolder.setTestOverride(FeatureNodeCommonMainMtswAccessors::class, accessors)
        val radioConfigRepository: RadioConfigRepository = mock(MockMode.autofill)
        every { radioConfigRepository.localConfigFlow } returns MutableStateFlow(LocalConfig.Builder().build())
        val connectionStateProvider: ConnectionStateProvider = mock(MockMode.autofill)
        every { connectionStateProvider.connectionState } returns MutableStateFlow(ConnectionState.Connected)
        val nodeManager: NodeManager = mock(MockMode.autofill)
        every { nodeManager.reportsHeardOnCurrentLora } returns MutableStateFlow(true)
        every { nodeManager.isNodeDbReady } returns MutableStateFlow(true)
        val nodeRequestActions: NodeRequestActions = mock(MockMode.autofill)
        every { nodeRequestActions.lastTracerouteTime } returns MutableStateFlow(null)
        val getFilteredNodes: GetFilteredNodesUseCase = mock(MockMode.autofill)
        every { getFilteredNodes(any(), any()) } returns MutableStateFlow(listOf(remote))

        viewModel =
            NodeListViewModel(
                savedStateHandle = SavedStateHandle(),
                nodeRepository =
                FakeNodeRepository().apply {
                    setOurNode(ours)
                    setNodes(listOf(ours, remote))
                },
                radioConfigRepository = radioConfigRepository,
                connectionStateProvider = connectionStateProvider,
                adminController = FakeRadioController(),
                messagingController = FakeRadioController(),
                radioInterfaceService = FakeRadioInterfaceService(),
                deviceHardwareRepository = FakeDeviceHardwareRepository(),
                meshLogRepository = FakeMeshLogRepository(),
                nodeManagementActions = mock<NodeManagementActions>(MockMode.autofill),
                nodeRequestActions = nodeRequestActions,
                getFilteredNodesUseCase = getFilteredNodes,
                nodeFilterPreferences = NodeFilterPreferences(FakeUiPrefs()),
                nodeManager = nodeManager,
                nodePresenceUseCase = mock(MockMode.autofill),
                localeUnitsProvider = FakeLocaleUnitsProvider(),
            )
    }

    @AfterTest
    fun tearDown() {
        viewModel.viewModelScope.cancel()
        Dispatchers.resetMain()
        AppGraphHolder.clearTestOverrides()
    }

    @Test
    fun openingANodeFromTheListNavigatesToItsDetails() = runComposeUiTest {
        var opened: Int? = null
        setContent { AppTheme { NodeListScreen(navigateToNodeDetails = { opened = it }, viewModel = viewModel) } }

        // MT_SW: the search field is an inline one that filters the list in place, so there is no overlay to close.
        onNodeWithTag(NODE_FILTER_SEARCH_BAR_INPUT_FIELD_TAG).assertExists()
        onAllNodes(hasText("Ridge Runner") and hasClickAction()).onFirst().performClick()
        waitForIdle()

        assertEquals(42, opened)
    }
}
