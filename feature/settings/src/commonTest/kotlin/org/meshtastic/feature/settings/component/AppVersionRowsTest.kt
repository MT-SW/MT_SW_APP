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
package org.meshtastic.feature.settings.component

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import org.meshtastic.core.common.state.HiddenFeaturesUnlock
import org.meshtastic.core.ui.theme.AppTheme
import org.meshtastic.core.ui.util.SnackbarManager
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class AppVersionRowsTest {

    @BeforeTest
    fun startKoinForToasts() {
        // On desktop the toast helper looks up the snackbar manager from Koin.
        startKoin {
            modules(
                module {
                    single { SnackbarManager() }
                    single { HiddenFeaturesUnlock() }
                },
            )
        }
    }

    @AfterTest
    fun stopKoinForToasts() {
        stopKoin()
    }

    @Test
<<<<<<< ours
    fun `Chirpy Hop is visible to everyone without any taps`() = runComposeUiTest {
||||||| base
    fun `five taps on the version row reveal Chirpy Hop below it`() = runComposeUiTest {
        var unlocked by mutableStateOf(false)
=======
    fun `Chirpy Hop plays from below the version row without unlocking hidden features`() = runComposeUiTest {
>>>>>>> up
        var played = false
        setContent {
            AppTheme {
<<<<<<< ours
                AppVersionRows(
                    hiddenFeaturesUnlocked = false,
                    appVersionName = "2.8.0",
                    onUnlockHiddenFeatures = {},
                    onPlayChirpyHop = { played = true },
                )
||||||| base
                AppVersionRows(
                    hiddenFeaturesUnlocked = unlocked,
                    appVersionName = "2.8.0",
                    onUnlockHiddenFeatures = { unlocked = true },
                    onPlayChirpyHop = { played = true },
                )
=======
                Column {
                    AppVersionRows(
                        hiddenFeaturesUnlocked = false,
                        appVersionName = "2.8.0",
                        onUnlockHiddenFeatures = {},
                        onPlayChirpyHop = { played = true },
                    )
                }
>>>>>>> up
            }
        }

        onNodeWithText("Chirpy Hop").performClick()
        assertTrue(played)
    }

    @Test
<<<<<<< ours
    fun `five taps on the version row still unlock the hidden features`() = runComposeUiTest {
||||||| base
    fun `four taps leave Chirpy Hop hidden`() = runComposeUiTest {
=======
    fun `the fifth quick tap on the version row unlocks hidden features`() = runComposeUiTest {
>>>>>>> up
        var unlocked by mutableStateOf(false)
        setContent {
            AppTheme {
<<<<<<< ours
                Column {
                    AppVersionRows(
                        hiddenFeaturesUnlocked = unlocked,
                        appVersionName = "2.8.0",
                        onUnlockHiddenFeatures = { unlocked = true },
                        onPlayChirpyHop = {},
                    )
                    if (unlocked) Text("odblokowane")
                }
||||||| base
                AppVersionRows(
                    hiddenFeaturesUnlocked = unlocked,
                    appVersionName = "2.8.0",
                    onUnlockHiddenFeatures = { unlocked = true },
                    onPlayChirpyHop = {},
                )
=======
                // The rows overlap without a column, and Chirpy Hop would take the version row's taps.
                Column {
                    AppVersionRows(
                        hiddenFeaturesUnlocked = unlocked,
                        appVersionName = "2.8.0",
                        onUnlockHiddenFeatures = { unlocked = true },
                        onPlayChirpyHop = {},
                    )
                }
>>>>>>> up
            }
        }
        onNodeWithText("odblokowane").assertDoesNotExist()

<<<<<<< ours
        repeat(5) { onNodeWithText("2.8.0").performClick() }
||||||| base
        repeat(4) { onNodeWithText("2.8.0").performClick() }
=======
        repeat(4) { onNodeWithText("2.8.0").performClick() }
        assertFalse(unlocked)
>>>>>>> up

<<<<<<< ours
        onNodeWithText("odblokowane").assertExists()
||||||| base
        onNodeWithText("Chirpy Hop").assertDoesNotExist()
=======
        onNodeWithText("2.8.0").performClick()
        assertTrue(unlocked)
>>>>>>> up
    }
}
