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
package org.meshtastic.feature.firmware

import org.meshtastic.core.model.FirmwareRelease
import org.meshtastic.core.model.asDeviceVersion

/** The newer of the saved release and the first one of the fresh list; the fresh one when the versions are equal. */
internal fun newestRelease(saved: FirmwareRelease?, listed: FirmwareRelease?): FirmwareRelease? = when {
    listed == null -> saved
    saved == null -> listed
    saved.asDeviceVersion() > listed.asDeviceVersion() -> saved
    else -> listed
}
