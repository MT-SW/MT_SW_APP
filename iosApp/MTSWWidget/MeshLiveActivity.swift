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

// The Live Activity of a connected radio, modelled on Meshtastic-Apple (GPL-3.0).

import ActivityKit
import SwiftUI
import WidgetKit

struct MTSWLiveActivity: Widget {
    var body: some WidgetConfiguration {
        ActivityConfiguration(for: MeshActivityAttributes.self) { context in
            VStack(alignment: .leading, spacing: 3) {
                HStack {
                    Text(context.state.title).font(.system(size: 14, weight: .bold)).foregroundStyle(gold)
                        .lineLimit(1)
                    Spacer()
                    Text(context.state.chip).font(.caption.bold())
                }
                ForEach(context.state.lines, id: \.self) { line in
                    Text(line).font(.caption).lineLimit(1)
                }
            }
            .opacity(context.isStale ? 0.5 : 1)
            .padding(12)
            .widgetURL(URL(string: "meshtastic://meshtastic/connections"))
        } dynamicIsland: { context in
            DynamicIsland {
                DynamicIslandExpandedRegion(.leading) {
                    Image(systemName: "antenna.radiowaves.left.and.right").foregroundStyle(gold)
                }
                DynamicIslandExpandedRegion(.trailing) { Text(context.state.chip).font(.caption.bold()) }
                DynamicIslandExpandedRegion(.bottom) {
                    VStack(alignment: .leading, spacing: 2) {
                        Text(context.state.title).font(.caption.bold()).lineLimit(1)
                        ForEach(context.state.lines.prefix(2), id: \.self) { Text($0).font(.caption2).lineLimit(1) }
                    }
                }
            } compactLeading: {
                Image(systemName: "antenna.radiowaves.left.and.right").foregroundStyle(gold)
            } compactTrailing: {
                Text(context.state.chip).font(.caption2.bold())
            } minimal: {
                Image(systemName: "antenna.radiowaves.left.and.right").foregroundStyle(gold)
            }
        }
    }
}
