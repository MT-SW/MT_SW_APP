---
title: 電腦版應用程式
parent: 使用者指南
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

# 電腦版應用程式

本頁說明如何安裝 MT_SW 電腦版應用程式、連接節點，以及它與 Android 版的差異。電腦版應用程式透過 Kotlin Multiplatform 與 Android 共用核心程式碼，因此大多數功能在 Linux、macOS 與 Windows 上的運作方式相同。

## 安裝

### Linux

- 從[發佈頁面](https://github.com/meshtastic/Meshtastic-Android/releases)下載 `.deb`、`.rpm` 或 `.AppImage` 套件。每種都有 x86_64 與 arm64（aarch64）版本。
- `.deb` 建議安裝 `fonts-noto-color-emoji` 套件。表情符號使用系統字型繪製，因此在沒有彩色表情字型的精簡桌面系統（例如 Raspberry Pi OS）上，請安裝該套件，否則表情符號會顯示為方框。它也建議安裝桌面通知所需的 `libnotify4`。`.rpm` 和 `.AppImage` 不包含這些建議。
- 或從 Flathub 安裝：`flatpak install flathub org.meshtastic.MeshtasticDesktop`
- 或使用 `./kotlin run -m desktopApp` 從原始碼建置

### macOS

- 從[發佈頁面](https://github.com/meshtastic/Meshtastic-Android/releases)下載 `.dmg` 套件。它僅為 Apple silicon 建置。
- 或從原始碼建置

### Windows

- 從[發佈頁面](https://github.com/meshtastic/Meshtastic-Android/releases)下載 `.msi` 或 `.exe` 安裝程式。兩者都是 x64 版本。
- 或從原始碼建置

## 連接您的節點

三種傳輸方式都位於**連線**分頁中，與 Android 相同。請使用傳輸選擇器選擇其中一種。完整說明請參閱[連線](connections)。

### USB 序列埠（主要）

電腦版上最可靠的連線方式：

用 USB 連接您的節點，在傳輸選擇器中選擇 **USB**，然後點按清單中節點的序列埠。當序列埠出現或消失時，清單會自動重新整理。

### TCP/IP

對於透過網路連線的節點，請在傳輸選擇器中選擇**網路**，然後執行下列其中一項：

1. 開啟**掃描網路裝置**，然後點按掃描找到的節點，或
2. 點按**手動新增裝置…**，輸入節點的 IP 位址或主機名稱與連接埠（預設：`4403`）。

### 藍牙（BLE）

電腦版透過 [Kable](https://github.com/JuulLabs/kable) 程式庫支援低功耗藍牙：

1. 請確認您的系統有藍牙轉接器，並在傳輸選擇器中選擇**藍牙**。
2. 點按**掃描藍牙裝置**，然後從清單中選擇您的節點。

## 功能對等

| 功能 | Android | 電腦版 | 說明 |
|---------|---------|---------|-------|
| 訊息 | ✓ | ✓ | 完全相同 |
| 節點清單 | ✓ | ✓ | 完全相同 |
| 地圖 | ✓ | ✓ | 互動式 MapLibre 地圖，附底圖與覆蓋層選擇器及自訂圖塊來源。可下載離線地形（山影與等高線）；離線底圖套件與本機 `.mbtiles` 壓縮檔則無法使用 |
| 地圖圖層（`.kml`/`.kmz`/GeoJSON） | ✓ | ✓ | 與 Android 使用相同的圖層儲存區與表單；匯入的檔案會繪製在電腦版地圖上 |
| 站點規劃工具 | ✓ | ✓ | 在應用程式內計算覆蓋範圍估算，並如 Android 一樣將其加入地圖作為圖層 |
| 設定 | ✓ | ✓ | 完全相同 |
| 藍牙（BLE） | ✓ | ✓ | 電腦版透過 Kable |
| 韌體更新 | ✓ | ✓ | 應用程式內的 USB、BLE 與 Wi-Fi（ESP32）更新與 Android 相同。USB 維護流程（nRF52/RP2040 原廠清除與開機載入程式升級）僅限 Android |
| 通知 | ✓ | ✓ | 原生作業系統通知 |
| 小工具 | ✓ | ✗ | 僅限 Android |
| AI 助理（Chirpy） | ✓* | ✗ | 僅限 Google 版 Android |
| 應用程式功能（系統 AI） | ✓† | ✗ | 僅限 Google 版 Android |

*Chirpy AI 需要 Google 版建置在支援的硬體上執行 Android 14 或更新版本。

†應用程式功能會在 Google 版建置上，將應用程式動作提供給 Android 系統 AI。請參閱[應用程式功能](app-functions)。

## 介面差異

電腦版應用程式使用相同的 Compose Multiplatform 介面，並針對較大的螢幕與桌面操作做了調整。

### 鍵盤快速鍵

快速鍵在 macOS 上使用 **⌘**（Command），在 Windows 與 Linux 上使用 **Ctrl**。（Super／Windows 鍵未設定任何功能。）

| 快速鍵 | 動作 |
|----------|--------|
| **⌘/Ctrl+Q** | 結束應用程式 |
| **⌘/Ctrl+,** | 開啟設定 |
| **⌘/Ctrl+1** | 切換到訊息分頁 |
| **⌘/Ctrl+2** | 切換到節點分頁 |
| **⌘/Ctrl+3** | 切換到地圖分頁 |
| **⌘/Ctrl+4** | 切換到連線分頁 |
| **⌘/Ctrl+/** | 開啟關於 |

### 視窗與系統匣

- **視窗縮放**：回應式版面會依視窗大小調整
- **系統匣**：關閉視窗會最小化到系統匣，讓網狀網路在背景持續運作，前提是可以點按匣中的圖示將視窗叫回。在 Linux 上，這需要具備 StatusNotifierItem 系統匣的桌面環境。若沒有此類系統匣，關閉視窗會直接結束應用程式
- **系統匣選單**：在系統匣圖示上按右鍵，可看到**顯示 MT_SW**或**結束**。當節點已連線時，選單也會顯示其名稱、未讀訊息數與電池電量
- **未讀數量**：在 macOS 上，Dock 圖示會顯示未讀訊息數量
- **更多視窗**：**視窗 → 在新視窗中開啟地圖**會在獨立視窗中開啟地圖；對話或節點詳細資料頂端的**在面板中開啟**，也會對該畫面執行相同的操作
- **釘選看板**：**視窗 → 釘選看板**會將**遙測**、**節點追蹤器**或**路由追蹤**釘選為一個小視窗，並保持在其他應用程式之上。其頂端的按鈕可關閉**總是在最上層**、將不透明度降至 40%，以及關閉它
- **記住版面**：退出應用程式時開啟的視窗與看板，會在下次啟動時回到原來的位置
- **保持喚醒**：在韌體更新期間，以及在設定為保持裝置喚醒的網狀探索掃描期間，只要掃描畫面保持開啟，電腦就會保持喚醒
- **滑鼠操作**：懸停狀態與標準的桌面導覽

### 通知偏好設定

電腦版應用程式提供應用程式內的開關，用來控制要顯示哪些通知。請在設定畫面的**應用程式通知**區段中找到它們：**私訊通知**、**新節點通知**、**低電量通知**、**表情反應通知**、**路標通知**、**節點監控（節點沉默）**、**警示通知**（帶有鈴聲的訊息）、**來自裝置的通知**與**更新通知**。

在 Windows 和 macOS 上，訊息通知依對話分組。

## 內建文件瀏覽器

電腦版應用程式內建文件瀏覽器，無需離開應用程式即可快速查閱說明內容。

![附有目錄的文件瀏覽器](../../assets/screenshots/docs-browser_toc.png)

瀏覽器會搜尋所有文件中的頁面標題與關鍵字：

![在文件瀏覽器中搜尋](../../assets/screenshots/docs-browser_search.png)

個別的文件頁面會完整呈現格式：

![文件頁面](../../assets/screenshots/docs-browser_page.png)

## 從原始碼建置

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

需求：
- JDK 不需安裝任何東西：`./kotlin` 包裝程式會下載 Kotlin Toolchain，並自行配置其 JDK
- 僅建置電腦版時，不需要 Android SDK

## 已知限制

- 電腦版不提供離線底圖下載與本機 `.mbtiles` 壓縮檔。離線地形則可用，請參閱[地圖與路標](map-and-waypoints)。
- `.kml`/`.kmz`/GeoJSON 圖層匯入可用，請參閱
  [地圖與路標](map-and-waypoints#地圖圖層)。自訂網路圖塊來源同樣可用，請參閱
  [地圖與路標](map-and-waypoints#新增您自己的圖塊來源)。
- USB 維護流程（nRF52/RP2040 原廠清除與開機載入程式升級）僅限 Android，電腦版不提供此功能。請改用[網頁燒錄工具](https://flasher.meshtastic.org)
- 部分 Android 專屬功能（小工具、特定的通知頻道）無法使用
- 在低規格硬體上執行 Compose Desktop 時，效能可能有所不同。應用程式的堆積最多可使用機器 RAM 的 90%（助理的模型與地圖需要空間）；JVM 只會取用它實際需要的部分
- 電腦版不支援 BLE 配對綁定（配對仍可進行，但不綁定）

## 如果應用程式無法啟動

每次啟動都會在 MT_SW 資料夾（應用程式儲存資料的位置）中寫入一個新的 `startup.log`。它列出應用程式版本、作業系統以及應用程式已完成的啟動步驟。如果某個錯誤導致應用程式停止，訊息會說明原因和該檔案。

請將 `startup.log` 附加到您在[問題追蹤器](https://github.com/MT-SW/MT_SW_APP/issues)上提交的報告中。在再次啟動應用程式之前先複製它，因為下一次啟動會取代該檔案。

## 相關主題

- [連線](connections)：連線方式總覽
- [韌體更新](firmware)：應用程式內的 USB、BLE 與 Wi-Fi 更新，與 Android 上的運作方式相同
- [地圖與路標](map-and-waypoints)：底圖、圖層、自訂圖塊來源，以及電腦版地圖不提供的功能
