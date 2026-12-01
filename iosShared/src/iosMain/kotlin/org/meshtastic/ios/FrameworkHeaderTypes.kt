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
package org.meshtastic.ios

import org.meshtastic.proto.AdminMessage

/**
 * Puts [AdminMessage] into the framework header. The SDK's admin calls, reachable from the public radio links, name
 * only its nested types, and Swift cannot place `AdminMessage.ConfigType` and the like without the outer class
 * (the "could not be mapped" warnings of the Xcode build). Nothing calls this.
 */
fun frameworkHeaderAdminMessage(message: AdminMessage): AdminMessage = message
