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

// The content of the Live Activity (lock screen and Dynamic Island), modelled on Meshtastic-Apple (GPL-3.0).

import ActivityKit

struct MeshActivityAttributes: ActivityAttributes {
    struct ContentState: Codable, Hashable {
        /// The same title, node count and lines as the statistics widget, already in the language of the app.
        var title: String
        var chip: String
        var lines: [String]
    }
}
