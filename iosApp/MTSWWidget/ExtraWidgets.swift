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

// Messages, traceroute and node map widgets, and the Control Center buttons, modelled on Meshtastic-Apple (GPL-3.0).
// The app writes their content into the "extra" part of the widget file.

import AppIntents
import SwiftUI
import WidgetKit

struct ExtraMessage {
    var title: String
    var text: String
    var time: Date
    var unread: Int
}

struct ExtraHop {
    var name: String
    var color: UInt32
    var textColor: UInt32
    var snr: Double?
}

struct ExtraMapNode {
    var name: String
    var color: UInt32
    var east: Double
    var north: Double
}

struct ExtraData {
    var messages: [ExtraMessage] = []
    var towards: [ExtraHop] = []
    var back: [ExtraHop] = []
    var ourName: String = ""
    var nodes: [ExtraMapNode] = []
}

private func readExtra() -> ExtraData {
    guard let folder = FileManager.default.containerURL(forSecurityApplicationGroupIdentifier: appGroup),
          let raw = try? Data(contentsOf: folder.appendingPathComponent("widget-stats.json")),
          let json = try? JSONSerialization.jsonObject(with: raw) as? [String: Any],
          let extra = json["extra"] as? [String: Any] else { return ExtraData() }
    func list(_ key: String) -> [[String: Any]] { extra[key] as? [[String: Any]] ?? [] }
    func color(_ value: Any?) -> UInt32 { (value as? NSNumber)?.uint32Value ?? 0 }
    func number(_ value: Any?) -> Double { (value as? NSNumber)?.doubleValue ?? 0 }
    func hop(_ item: [String: Any]) -> ExtraHop {
        ExtraHop(name: item["name"] as? String ?? "?", color: color(item["color"]),
                 textColor: color(item["textColor"]), snr: (item["snr"] as? NSNumber)?.doubleValue)
    }
    return ExtraData(
        messages: list("messages").map {
            ExtraMessage(title: $0["title"] as? String ?? "", text: $0["text"] as? String ?? "",
                         time: Date(timeIntervalSince1970: number($0["time"])), unread: Int(number($0["unread"])))
        },
        towards: list("towards").map(hop),
        back: list("back").map(hop),
        ourName: extra["our"] as? String ?? "",
        nodes: list("nodes").map {
            ExtraMapNode(name: $0["name"] as? String ?? "", color: color($0["color"]),
                         east: number($0["e"]), north: number($0["n"]))
        })
}

struct ExtraEntry: TimelineEntry {
    let date: Date
    let data: ExtraData
}

struct ExtraProvider: TimelineProvider {
    func placeholder(in context: Context) -> ExtraEntry { ExtraEntry(date: .now, data: ExtraData()) }

    func getSnapshot(in context: Context, completion: @escaping (ExtraEntry) -> Void) {
        completion(ExtraEntry(date: .now, data: readExtra()))
    }

    func getTimeline(in context: Context, completion: @escaping (Timeline<ExtraEntry>) -> Void) {
        // The app asks for a refresh when it writes new content; this is only the fallback.
        completion(Timeline(entries: [ExtraEntry(date: .now, data: readExtra())],
                            policy: .after(.now.addingTimeInterval(15 * 60))))
    }
}

private func extraColor(_ value: UInt32) -> Color {
    Color(.sRGB, red: Double((value >> 16) & 0xFF) / 255, green: Double((value >> 8) & 0xFF) / 255,
          blue: Double(value & 0xFF) / 255, opacity: 1)
}

private struct ExtraFrame<Content: View>: View {
    let title: LocalizedStringKey
    let link: String
    @ViewBuilder let content: Content

    var body: some View {
        VStack(alignment: .leading, spacing: 4) {
            Text(title).font(.system(size: 13, weight: .bold)).foregroundStyle(gold)
            content
            Spacer(minLength: 0)
        }
        .frame(maxWidth: .infinity, alignment: .leading)
        .widgetURL(URL(string: "meshtastic://meshtastic/" + link))
        .containerBackground(.fill.tertiary, for: .widget)
    }
}

private struct MessagesView: View {
    @SwiftUI.Environment(\.widgetFamily) private var family
    let data: ExtraData

    var body: some View {
        ExtraFrame(title: "Wiadomości", link: "messages") {
            if data.messages.isEmpty {
                Text("Brak wiadomości").font(.caption).foregroundStyle(.secondary)
            }
            ForEach(Array(data.messages.prefix(family == .systemLarge ? 6 : 2).enumerated()), id: \.offset) { _, item in
                VStack(alignment: .leading, spacing: 0) {
                    HStack {
                        Text(item.unread > 0 ? "\(item.title) (\(item.unread))" : item.title)
                            .font(.caption.bold()).lineLimit(1)
                        Spacer()
                        Text(item.time, style: .time).font(.caption2).foregroundStyle(.secondary)
                    }
                    Text(item.text).font(.caption).foregroundStyle(.secondary)
                        .lineLimit(family == .systemLarge ? 2 : 1)
                }
                .privacySensitive()
            }
        }
    }
}

private struct TracerouteView: View {
    let data: ExtraData

    var body: some View {
        ExtraFrame(title: "Trasa", link: "nodes") {
            if data.towards.isEmpty {
                Text("Nie sprawdzono jeszcze żadnej trasy").font(.caption).foregroundStyle(.secondary)
            } else {
                row(data.towards)
                if !data.back.isEmpty {
                    Text("Powrót").font(.caption2).foregroundStyle(.secondary)
                    row(data.back)
                }
            }
        }
    }

    private func row(_ hops: [ExtraHop]) -> some View {
        LazyVGrid(columns: [GridItem(.adaptive(minimum: 58), spacing: 4)], alignment: .leading, spacing: 3) {
            ForEach(Array(hops.enumerated()), id: \.offset) { _, hop in
                VStack(spacing: 0) {
                    NodeChip(short: hop.name, color: hop.color, textColor: hop.textColor)
                    if let snr = hop.snr {
                        Text("\(snr, specifier: "%.1f") dB").font(.system(size: 9)).foregroundStyle(.secondary)
                    }
                }
            }
        }
    }
}

private struct NodeMapView: View {
    let data: ExtraData

    var body: some View {
        ExtraFrame(title: "Mapa węzłów", link: "map") {
            if data.nodes.isEmpty {
                Text("Brak pozycji węzłów").font(.caption).foregroundStyle(.secondary)
            } else {
                Canvas { context, size in draw(&context, size) }
            }
        }
    }

    /// Our node in the middle, the others around it, north at the top; the outer ring says how far the edge is.
    private func draw(_ context: inout GraphicsContext, _ size: CGSize) {
        let center = CGPoint(x: size.width / 2, y: size.height / 2)
        let radius = min(center.x, center.y) * 0.86
        let range = max(100, data.nodes.map { max(abs($0.east), abs($0.north)) }.max() ?? 0)
        for ring in [radius, radius / 2] {
            let box = CGRect(x: center.x - ring, y: center.y - ring, width: ring * 2, height: ring * 2)
            context.stroke(Path(ellipseIn: box), with: .color(.gray.opacity(0.5)), lineWidth: 1)
        }
        for node in data.nodes.reversed() {
            let point = CGPoint(x: center.x + node.east / range * radius, y: center.y - node.north / range * radius)
            context.fill(Path(ellipseIn: CGRect(x: point.x - 4, y: point.y - 4, width: 8, height: 8)),
                         with: .color(extraColor(node.color)))
            context.draw(Text(node.name).font(.system(size: 9)), at: CGPoint(x: point.x, y: point.y - 10))
        }
        context.fill(Path(ellipseIn: CGRect(x: center.x - 6, y: center.y - 6, width: 12, height: 12)),
                     with: .color(gold))
        context.draw(Text(data.ourName).font(.system(size: 10, weight: .bold)),
                     at: CGPoint(x: center.x, y: center.y + 14))
        let label = range >= 1000 ? String(format: "%.1f km", range / 1000) : String(format: "%.0f m", range)
        context.draw(Text(label).font(.system(size: 9)), at: CGPoint(x: 18, y: size.height - 6))
    }
}

struct MTSWMessagesWidget: Widget {
    var body: some WidgetConfiguration {
        StaticConfiguration(kind: "MTSWMessages", provider: ExtraProvider()) { MessagesView(data: $0.data) }
            .configurationDisplayName("Wiadomości")
            .description("Ostatnie wiadomości z Twoich rozmów")
            .supportedFamilies([.systemMedium, .systemLarge])
    }
}

struct MTSWTracerouteWidget: Widget {
    var body: some WidgetConfiguration {
        StaticConfiguration(kind: "MTSWTraceroute", provider: ExtraProvider()) { TracerouteView(data: $0.data) }
            .configurationDisplayName("Trasa")
            .description("Ostatnia sprawdzona trasa do węzła")
            .supportedFamilies([.systemMedium, .systemLarge])
    }
}

struct MTSWNodeMapWidget: Widget {
    var body: some WidgetConfiguration {
        StaticConfiguration(kind: "MTSWNodeMap", provider: ExtraProvider()) { NodeMapView(data: $0.data) }
            .configurationDisplayName("Mapa węzłów")
            .description("Węzły wokół Ciebie z odległością")
            .supportedFamilies([.systemSmall, .systemMedium, .systemLarge])
    }
}

// MARK: - Control Center, Lock Screen and Action button (iOS 18)

@available(iOS 18.0, *)
struct MTSWMessagesControl: ControlWidget {
    var body: some ControlWidgetConfiguration {
        StaticControlConfiguration(kind: "MTSWOpenMessages") {
            ControlWidgetButton(action: OpenMessagesIntent()) { Label("Wiadomości", systemImage: "message.fill") }
        }
        .displayName("Wiadomości")
        .description("Otwiera wiadomości w MT_SW")
    }
}

@available(iOS 18.0, *)
struct MTSWConnectControl: ControlWidget {
    var body: some ControlWidgetConfiguration {
        StaticControlConfiguration(kind: "MTSWOpenConnect") {
            ControlWidgetButton(action: OpenConnectionsIntent()) {
                Label("Połącz", systemImage: "antenna.radiowaves.left.and.right")
            }
        }
        .displayName("Połącz")
        .description("Otwiera połączenia w MT_SW")
    }
}

@available(iOS 18.0, *)
struct MTSWMapControl: ControlWidget {
    var body: some ControlWidgetConfiguration {
        StaticControlConfiguration(kind: "MTSWOpenMap") {
            ControlWidgetButton(action: OpenMapIntent()) { Label("Mapa", systemImage: "map.fill") }
        }
        .displayName("Mapa")
        .description("Otwiera mapę w MT_SW")
    }
}
