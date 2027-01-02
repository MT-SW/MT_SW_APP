---
title: 桌面应用
parent: 使用文档
nav_order: 14
last_updated: 2026-12-27
description: Install and use the MT_SW Desktop app on Linux, macOS, and Windows — connections, feature parity, and keyboard shortcuts.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# 桌面应用

本页说明如何安装 MT_SW 桌面应用、连接节点，以及它与 Android 版的区别。桌面应用通过 Kotlin Multiplatform 与 Android 共用核心代码，因此大多数功能在 Linux、macOS 和 Windows 上的表现完全一致。

## 安装

### Linux

- 从[发布页面](https://github.com/meshtastic/Meshtastic-Android/releases)下载 `.deb`、`.rpm` 或 `.AppImage` 安装包。每种格式都提供 x86_64 和 arm64（aarch64）两个版本。
- `.deb` 推荐安装 `fonts-noto-color-emoji` 软件包。表情符号使用系统字体绘制，因此在没有彩色表情字体的精简桌面系统（例如 Raspberry Pi OS）上，请安装该包，否则表情符号会显示为方框。它还推荐安装桌面通知所需的 `libnotify4`。`.rpm` 和 `.AppImage` 不包含这些推荐项。
- 或者从 Flathub 安装：`flatpak install flathub org.meshtastic.MeshtasticDesktop`
- 或者使用 `./kotlin run -m desktopApp` 从源代码构建。

### macOS

- 从[发布页面](https://github.com/meshtastic/Meshtastic-Android/releases)下载 `.dmg` 安装包。它仅针对 Apple 芯片构建。
- 或者从源代码构建。

### Windows

- 从[发布页面](https://github.com/meshtastic/Meshtastic-Android/releases)下载 `.msi` 或 `.exe` 安装程序。两者均为 x64 版本。
- 或者从源代码构建。

## 连接您的节点

三种连接方式都位于**连接**标签页中，与 Android 相同。使用传输方式选择器选择其中一种。完整步骤请参阅[连接](connections)。

### USB 串口（首选）

桌面端最可靠的连接方式：

用 USB 线连接您的节点，在传输方式选择器中选择 **USB**，然后在列表中点击节点的串口。端口出现或消失时，列表会自动刷新。

### TCP/IP

对于通过网络连接的节点，在传输方式选择器中选择**网络**，然后执行以下任一操作：

1. 打开**扫描网络设备**，然后点击扫描到的节点，或
2. 点击**手动添加设备…**，输入节点的 IP 地址或主机名以及端口（默认：`4403`）。

### 蓝牙（BLE）

桌面端通过 [Kable](https://github.com/JuulLabs/kable) 库支持低功耗蓝牙（BLE）：

1. 确保您的系统有蓝牙适配器，然后在传输方式选择器中选择**蓝牙**。
2. 点击**扫描蓝牙设备**，然后从列表中选择您的节点。

## 功能对比

| 功能 | Android | 桌面 | 说明 |
|---------|---------|---------|-------|
| 消息 | ✓ | ✓ | 功能完全一致 |
| 节点列表 | ✓ | ✓ | 功能完全一致 |
| 地图 | ✓ | ✓ | 可交互的 MapLibre 地图，带底图和叠加层选择器以及自定义瓦片源。可下载离线地形（山体阴影和等高线）；离线底图包和本地 `.mbtiles` 归档则不可用 |
| 地图图层（`.kml`/`.kmz`/GeoJSON） | ✓ | ✓ | 与 Android 使用相同的图层存储和面板；导入的文件会显示在桌面地图上 |
| 站点规划器 | ✓ | ✓ | 与 Android 一样，在应用内计算覆盖范围估算并将其作为图层添加到地图上 |
| 设置 | ✓ | ✓ | 功能完全一致 |
| 蓝牙（BLE） | ✓ | ✓ | 桌面端通过 Kable 实现 |
| 固件更新 | ✓ | ✓ | 应用内的 USB、BLE 和 Wi-Fi（ESP32）更新与 Android 相同。USB 维护流程（nRF52/RP2040 出厂擦除和引导程序升级）仅限 Android |
| 通知 | ✓ | ✓ | 系统原生通知 |
| 小组件 | ✓ | ✗ | 仅限 Android |
| AI 助手（Chirpy） | ✓* | ✗ | 仅限 Google 版 Android |
| 应用功能（系统 AI） | ✓† | ✗ | 仅限 Google 版 Android |

*Chirpy AI 要求 Google 版构建在 Android 14 及以上并具备受支持的硬件。

†应用功能会在 Google 版构建中向 Android 系统 AI 开放应用操作。请参阅[应用功能](app-functions)。

## 界面差异

桌面应用使用相同的 Compose Multiplatform 界面，并针对更大的屏幕和桌面操作进行了调整。

### 键盘快捷键

快捷键在 macOS 上使用 **⌘**（Command），在 Windows 和 Linux 上使用 **Ctrl**。（Super / Windows 键未绑定任何功能。）

| 快捷键 | 操作 |
|----------|--------|
| **⌘/Ctrl+Q** | 退出应用 |
| **⌘/Ctrl+,** | 打开设置 |
| **⌘/Ctrl+1** | 切换到消息标签页 |
| **⌘/Ctrl+2** | 切换到节点标签页 |
| **⌘/Ctrl+3** | 切换到地图标签页 |
| **⌘/Ctrl+4** | 切换到连接标签页 |
| **⌘/Ctrl+/** | 打开关于 |

### 窗口与系统托盘

- **调整窗口大小** — 响应式布局会随窗口尺寸自动调整
- **系统托盘** — 关闭窗口时会最小化到系统托盘，以便在后台运行 mesh 网络，前提是可以点击托盘图标将窗口调回。在 Linux 上，这需要桌面环境支持 StatusNotifierItem 托盘。若没有此类托盘，关闭窗口则会直接退出应用
- **托盘菜单** — 右键点击托盘图标，可选择**显示 MT_SW**或**退出**。连接节点时，菜单还会显示该节点的名称、未读消息数和电池电量
- **未读数量** — 在 macOS 上，程序坞图标会显示未读消息的数量
- **更多窗口** — **窗口 → 在新窗口中打开地图** 会将地图放入独立窗口；在某个会话或节点详情顶部的**在面板中打开**，对该界面执行同样的操作
- **固定面板** — **窗口 → 固定面板** 可将**遥测**、**节点追踪器**或**路由追踪**固定为一个悬浮于其他应用之上的小窗口。其顶部的按钮可关闭**始终置顶**、将不透明度降至 40%，以及关闭该窗口
- **记住布局** — 退出时处于打开状态的窗口和面板，会在下次启动时回到原来的位置
- **休眠** — 固件更新期间，以及设置为保持设备唤醒的 mesh 发现扫描期间，只要扫描界面保持打开，计算机就会保持唤醒状态
- **鼠标操作** — 悬停效果和标准的桌面导航

### 通知设置

桌面应用提供应用内开关，用于控制显示哪些通知。请在设置页面的**应用通知**部分找到它们：**直接消息通知**、**新节点通知**、**低电量通知**、**表情回应通知**、**航点通知**、**节点看门狗（节点静默）**、**提醒通知**（带铃铛的消息）、**来自设备的通知**以及**更新通知**。

在 Windows 和 macOS 上，消息通知按会话分组。

## 内置文档浏览器

桌面应用内置了文档浏览器，无需离开应用即可快速查阅帮助内容。

![带目录的文档浏览器](../../assets/screenshots/docs-browser_toc.png)

浏览器会搜索所有文档的页面标题和关键词：

![在文档浏览器中搜索](../../assets/screenshots/docs-browser_search.png)

单个文档页面会以完整的格式显示：

![一个文档页面](../../assets/screenshots/docs-browser_page.png)

## 从源代码构建

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

要求：
- 无需单独安装 JDK：`./kotlin` 包装器会下载 Kotlin Toolchain 并自行配置 JDK
- 仅构建桌面版时无需 Android SDK

## 已知限制

- 桌面端不提供离线底图下载和本地 `.mbtiles` 归档。离线地形可用，请参阅[地图与航点](map-and-waypoints)。
- `.kml`/`.kmz`/GeoJSON 图层导入可用，请参阅
  [地图与航点](map-and-waypoints#地图图层)。自定义网络瓦片源也可用，请参阅
  [地图与航点](map-and-waypoints#添加您自己的瓦片源)
- USB 维护流程（nRF52/RP2040 出厂擦除和引导程序升级）仅限 Android，桌面应用不提供该功能。
  请改用 [Web Flasher](https://flasher.meshtastic.org)
- 部分 Android 专属功能（小组件、特定通知渠道）不可用
- 在配置较低的硬件上运行 Compose Desktop 时，性能可能有所差异。应用的堆内存最多可使用计算机内存的 90%（助手的模型和地图需要空间）；JVM 只占用其实际使用的部分
- 桌面端不支持 BLE 绑定（配对可以进行，但不绑定）

## 如果应用无法启动

每次启动都会在 MT_SW 数据文件夹（应用保存数据的位置）中写入一个新的 `startup.log`。它列出应用版本、操作系统以及应用已完成的启动步骤。如果某个错误导致应用停止，消息会说明原因和该文件。

请将 `startup.log` 附加到您在[问题跟踪器](https://github.com/MT-SW/MT_SW_APP/issues)上提交的报告中。在再次启动应用之前先复制它，因为下一次启动会替换该文件。

## 相关主题

- [连接](connections) — 连接方式概览
- [固件更新](firmware) — 应用内的 USB、BLE 和 Wi-Fi 更新与 Android 上的完全相同
- [地图与航点](map-and-waypoints) — 底图、图层、自定义瓦片源，以及桌面地图不支持的功能
