---
title: Home Screen Widget
parent: User Guide
nav_order: 20
last_updated: 2026-11-16
description: Add the MT_SW statistics, SOS, local stats, node tracker and telemetry widgets to your home screen to see your node and the mesh at a glance.
aliases:
  - widget
  - home-screen-widget
  - mesh-status-widget
  - sos-widget
---

# Home Screen Widget

On Android, iPhone and iPad, MT_SW provides home screen **widgets**:

- **MT_SW statistics** shows the same statistics as the permanent notification: the state of the whole mesh, or one tracked node.
- **SOS** sends the alarm after a few quick taps in a row.
- **Local stats** (from the original app): battery, channel and airtime use, nodes online, uptime and packets of the connected radio.
- **Node tracker** (from the original app): one chosen node — last heard, battery, hops and signal.
- **Telemetry** (from the original app): environment, air quality and power readings of one node.
- **Messages**: the latest conversations and unread counts.
- **Traceroute**: the latest traced route there and back, with signal.
- **Node map**: the nearest nodes around your position (no map background), north at the top.

Add the **Messages** and **Map** tiles in Android quick settings, and the **Messages**, **Connect** and **Map** buttons in the iPhone Control Center (iOS 18). On iPhone a connected radio is also shown on the lock screen (Live Activity; turn it off in the iPhone settings of the app).

For the last two you choose the node when adding the widget (on iPhone with "Edit Widget"). On iPhone and iPad they are simpler than on Android: they show a list of readings.

The statistics widget shows readings the app has already saved, so it works with no radio connected, and it never sends anything over the mesh.

## MT_SW statistics

The widget shows the nodes online, unread messages, battery, uptime, channel load, traffic and the rest of what your radio reports. What it shows (the whole mesh or one chosen node) is set in the adaptive display on the **Connections** screen. When it follows the whole mesh, it switches between the nodes every minute.

## SOS

The alarm is sent by several quick taps on the widget in a row (at most 2.5 s between taps). A hold does not work, because the launcher then starts editing the widget. Set the number of taps in the **SOS** screen, section "Home-screen widget": from 3 (default 3), so a pocket cannot send the alarm by accident. While counting, the widget shows "Tap N more", and "Sent" after the alarm went out; a tap then opens the SOS screen with the answers. See [SOS](mt-sw-features) for the message, channels and nodes. On iPhone/iPad the last tap opens the app, which sends the alarm.

## Adding a Widget

1. Touch & hold an empty area of your Android home screen.
2. Tap **Widgets**, then find **MT_SW** in the list.
3. Drag the widget you want to your home screen.
4. Resize it as needed — the layout adapts to the available space.

> ℹ️ **Note:** On iPhone and iPad widgets are added from the home screen's **+** button. On the desktop the statistics are in the tray icon and the main window.

## Related Topics

- [Nodes](nodes) — favorites, last heard, and node details
- [Connections](connections) — connect to a node so the widget has data to show
- [Local Mesh Discovery](discovery) — channel and airtime utilization across the mesh
