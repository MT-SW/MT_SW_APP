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

import ActivityKit
import Foundation

/// Keeps the Live Activity in step with the statistics the app writes for its widgets. It is shown while a radio is
/// connected, unless it is
/// switched off in the app (Settings, notifications) or in the system settings (Live Activities).
@MainActor
enum MeshActivity {
    static func refresh() {
        guard let folder = FileManager.default.containerURL(forSecurityApplicationGroupIdentifier: "group.pl.sw.mt"),
              let raw = try? Data(contentsOf: folder.appendingPathComponent("widget-stats.json")),
              let json = try? JSONSerialization.jsonObject(with: raw) as? [String: Any] else { return }
        let running = Activity<MeshActivityAttributes>.activities
        // The switch in the app settings (Notifications).
        let off = UserDefaults.standard.bool(forKey: "MTSWLiveActivityOff")
        guard !off, json["connected"] as? Bool == true else {
            for activity in running {
                Task { await activity.end(nil, dismissalPolicy: .immediate) }
            }
            return
        }
        let groups = json["groups"] as? [[String: Any]] ?? []
        let lines = groups.flatMap { $0["lines"] as? [String] ?? [] }
        let state = MeshActivityAttributes.ContentState(
            title: json["title"] as? String ?? "MT_SW",
            chip: json["chip"] as? String ?? "",
            lines: Array(lines.prefix(4)))
        // Without news for this long the system marks the numbers as old.
        let content = ActivityContent(state: state, staleDate: .now.addingTimeInterval(15 * 60))
        if running.isEmpty {
            // The system starts an activity only while the app is on screen; in the background this fails quietly.
            if ActivityAuthorizationInfo().areActivitiesEnabled {
                _ = try? Activity.request(attributes: MeshActivityAttributes(), content: content)
            }
        } else {
            for activity in running {
                Task { await activity.update(content) }
            }
        }
    }
}
