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

// The actions of the Control Center buttons, modelled on Meshtastic-Apple (GPL-3.0). This file belongs to both the app
// and the widget extension: an intent that opens the app has to be known to both.

import AppIntents
import Foundation

/// Leaves the address to open in the shared folder and tells a running app to read it.
private func openInApp(_ path: String) {
    if let folder = FileManager.default.containerURL(forSecurityApplicationGroupIdentifier: "group.pl.sw.mt") {
        try? ("meshtastic://meshtastic/" + path).write(
            to: folder.appendingPathComponent("pending-link.txt"), atomically: true, encoding: .utf8)
    }
    NotificationCenter.default.post(name: Notification.Name("MTSWOpenPendingLink"), object: nil)
}

struct OpenMessagesIntent: AppIntent {
    static var title: LocalizedStringResource = "Wiadomości"
    static var openAppWhenRun: Bool = true

    @MainActor
    func perform() async throws -> some IntentResult {
        openInApp("messages")
        return .result()
    }
}

struct OpenConnectionsIntent: AppIntent {
    static var title: LocalizedStringResource = "Połącz"
    static var openAppWhenRun: Bool = true

    @MainActor
    func perform() async throws -> some IntentResult {
        openInApp("connections")
        return .result()
    }
}

struct OpenMapIntent: AppIntent {
    static var title: LocalizedStringResource = "Mapa"
    static var openAppWhenRun: Bool = true

    @MainActor
    func perform() async throws -> some IntentResult {
        openInApp("map")
        return .result()
    }
}
