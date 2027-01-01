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
package org.meshtastic.feature.settings.radio.component

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import co.touchlab.kermit.Logger
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.position_config_set_fixed_from_device
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.util.PermissionStatus
import org.meshtastic.core.ui.util.rememberPreciseLocationPermissionState

// MT_SW: Android's own question, where the person picks precise or approximate location, instead of the system
// location button, which only ever shares the precise one.
@Composable
internal actual fun LocationRequestButton(enabled: Boolean, onClick: () -> Unit, modifier: Modifier) {
    val permission = rememberPreciseLocationPermissionState()
    val ask =
        rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { answers ->
            val granted = answers.values.any { it }
            Logger.i { "Stała pozycja: pytanie o lokalizację, zgoda $granted" }
            if (granted && enabled) onClick()
        }

    TextButton(
        onClick = {
            when {
                permission.isGranted -> onClick()

                permission.status == PermissionStatus.PERMANENTLY_DENIED -> permission.openAppSettings()

                else ->
                    ask.launch(
                        arrayOf(
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION,
                        ),
                    )
            }
        },
        modifier = modifier,
        enabled = enabled,
    ) {
        Text(text = stringResource(Res.string.position_config_set_fixed_from_device))
    }
}
