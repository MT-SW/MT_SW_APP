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

// Local stats, node tracker and telemetry widgets, modelled on the widgets of the original app and of
// Meshtastic-Apple (GPL-3.0). The app writes their lines into the "classic" part of the widget file.

import AppIntents
import SwiftUI
import WidgetKit

struct ClassicNode {
    var id: String
    var name: String
    var short: String
    var color: UInt32
    var textColor: UInt32
    var tracker: [String]
    var telemetry: [String]
}

struct ClassicData {
    var local: [String]
    var ourId: String?
    var nodes: [ClassicNode]

    /// The node the widget was set to; without a choice the first one of the list (favorites come first).
    func node(_ id: String?) -> ClassicNode? {
        if let id { return nodes.first { $0.id == id } }
        return nodes.first { $0.id != ourId } ?? nodes.first
    }
}

private func readClassic() -> ClassicData? {
    guard let folder = FileManager.default.containerURL(forSecurityApplicationGroupIdentifier: appGroup),
          let raw = try? Data(contentsOf: folder.appendingPathComponent("widget-stats.json")),
          let json = try? JSONSerialization.jsonObject(with: raw) as? [String: Any],
          let classic = json["classic"] as? [String: Any] else { return nil }
    let nodes = (classic["nodes"] as? [[String: Any]] ?? []).map {
        ClassicNode(id: $0["id"] as? String ?? "", name: $0["name"] as? String ?? "",
                    short: $0["short"] as? String ?? "",
                    color: (($0["color"] as? NSNumber)?.uint32Value) ?? 0,
                    textColor: (($0["textColor"] as? NSNumber)?.uint32Value) ?? 0,
                    tracker: $0["tracker"] as? [String] ?? [], telemetry: $0["telemetry"] as? [String] ?? [])
    }
    return ClassicData(local: classic["local"] as? [String] ?? [], ourId: classic["our"] as? String, nodes: nodes)
}

// MARK: - Node choice

struct MTSWNodeEntity: AppEntity {
    static var typeDisplayRepresentation: TypeDisplayRepresentation { "Węzeł" }
    static var defaultQuery = MTSWNodeQuery()

    var id: String
    var name: String

    var displayRepresentation: DisplayRepresentation { DisplayRepresentation(title: "\(name)") }
}

struct MTSWNodeQuery: EntityQuery {
    private func all() -> [MTSWNodeEntity] {
        (readClassic()?.nodes ?? []).map { MTSWNodeEntity(id: $0.id, name: $0.name.isEmpty ? $0.short : $0.name) }
    }

    func entities(for identifiers: [String]) async throws -> [MTSWNodeEntity] {
        all().filter { identifiers.contains($0.id) }
    }

    func suggestedEntities() async throws -> [MTSWNodeEntity] { all() }
}

struct MTSWNodeIntent: WidgetConfigurationIntent {
    static var title: LocalizedStringResource { "Węzeł" }

    @Parameter(title: "Węzeł")
    var node: MTSWNodeEntity?

    init() {}
}

// MARK: - Timelines

struct ClassicEntry: TimelineEntry {
    let date: Date
    let data: ClassicData?
    var nodeId: String?
}

private let classicRefresh: TimeInterval = 15 * 60

struct LocalStatsProvider: TimelineProvider {
    func placeholder(in context: Context) -> ClassicEntry { ClassicEntry(date: .now, data: nil) }
    func getSnapshot(in context: Context, completion: @escaping (ClassicEntry) -> Void) {
        completion(ClassicEntry(date: .now, data: readClassic()))
    }
    func getTimeline(in context: Context, completion: @escaping (Timeline<ClassicEntry>) -> Void) {
        completion(Timeline(entries: [ClassicEntry(date: .now, data: readClassic())],
                            policy: .after(.now.addingTimeInterval(classicRefresh))))
    }
}

struct NodeProvider: AppIntentTimelineProvider {
    func placeholder(in context: Context) -> ClassicEntry { ClassicEntry(date: .now, data: nil) }
    func snapshot(for configuration: MTSWNodeIntent, in context: Context) async -> ClassicEntry {
        ClassicEntry(date: .now, data: readClassic(), nodeId: configuration.node?.id)
    }
    func timeline(for configuration: MTSWNodeIntent, in context: Context) async -> Timeline<ClassicEntry> {
        let entry = ClassicEntry(date: .now, data: readClassic(), nodeId: configuration.node?.id)
        return Timeline(entries: [entry], policy: .after(.now.addingTimeInterval(classicRefresh)))
    }
}

// MARK: - Views

private struct ClassicLines: View {
    @Environment(\.widgetFamily) private var family
    let title: String
    var node: ClassicNode?
    let lines: [String]

    private var limit: Int {
        switch family {
        case .accessoryRectangular: return 2
        case .systemLarge: return 14
        default: return 6
        }
    }

    private var columns: [GridItem] {
        let column = GridItem(.flexible(), alignment: .topLeading)
        return family == .systemMedium ? [column, column] : [column]
    }

    var body: some View {
        VStack(alignment: .leading, spacing: 3) {
            HStack(spacing: 4) {
                Text(title).font(.system(size: 13, weight: .bold)).foregroundStyle(gold).lineLimit(1)
                Spacer(minLength: 2)
                if let node { NodeChip(short: node.short, color: node.color, textColor: node.textColor) }
            }
            LazyVGrid(columns: columns, alignment: .leading, spacing: 1) {
                let shown = family == .systemMedium ? limit * 2 : limit
                ForEach(Array(lines.prefix(shown).enumerated()), id: \.offset) { _, line in
                    Text(line).font(.system(size: 12)).lineLimit(1).minimumScaleFactor(0.6)
                }
            }
            Spacer(minLength: 0)
        }
    }
}

private struct ClassicHint: View {
    var body: some View {
        Text(String(localized: "Otwórz aplikację MT_SW, aby zobaczyć statystyki."))
            .font(.system(size: 12)).foregroundStyle(.secondary)
    }
}

struct LocalStatsView: View {
    let entry: ClassicEntry

    var body: some View {
        if let data = entry.data, !data.local.isEmpty {
            ClassicLines(title: "MT_SW", node: data.nodes.first { $0.id == data.ourId }, lines: data.local)
        } else {
            ClassicHint()
        }
    }
}

struct NodeLinesView: View {
    let entry: ClassicEntry
    let telemetry: Bool

    var body: some View {
        if let node = entry.data?.node(entry.nodeId) {
            let lines = telemetry ? node.telemetry : node.tracker
            ClassicLines(title: node.name, node: node,
                         lines: lines.isEmpty ? [String(localized: "Brak danych z tego węzła.")] : lines)
        } else {
            ClassicHint()
        }
    }
}

// MARK: - Widgets

struct MTSWLocalStatsWidget: Widget {
    var body: some WidgetConfiguration {
        StaticConfiguration(kind: "MTSWLocalStatsWidget", provider: LocalStatsProvider()) { entry in
            LocalStatsView(entry: entry).containerBackground(.fill.tertiary, for: .widget)
        }
        .configurationDisplayName("Statystyki lokalne")
        .description(LocalizedStringResource("Użycie kanału, bateria, węzły online i czas pracy podłączonego urządzenia."))
        .supportedFamilies([.systemSmall, .systemMedium, .systemLarge, .accessoryRectangular])
    }
}

struct MTSWNodeTrackerWidget: Widget {
    var body: some WidgetConfiguration {
        AppIntentConfiguration(kind: "MTSWNodeTrackerWidget", intent: MTSWNodeIntent.self, provider: NodeProvider()) { entry in
            NodeLinesView(entry: entry, telemetry: false).containerBackground(.fill.tertiary, for: .widget)
        }
        .configurationDisplayName("Śledzenie węzła")
        .description(LocalizedStringResource("Bateria, sygnał i ostatnia aktywność wybranego węzła."))
        .supportedFamilies([.systemSmall, .systemMedium, .accessoryRectangular])
    }
}

struct MTSWTelemetryWidget: Widget {
    var body: some WidgetConfiguration {
        AppIntentConfiguration(kind: "MTSWTelemetryWidget", intent: MTSWNodeIntent.self, provider: NodeProvider()) { entry in
            NodeLinesView(entry: entry, telemetry: true).containerBackground(.fill.tertiary, for: .widget)
        }
        .configurationDisplayName("Telemetria")
        .description(LocalizedStringResource("Odczyty otoczenia, jakości powietrza i zasilania z jednego węzła."))
        .supportedFamilies([.systemSmall, .systemMedium, .systemLarge])
    }
}
