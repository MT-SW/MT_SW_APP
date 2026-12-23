---
title: 翻譯應用程式
parent: 使用者指南
nav_order: 17
last_updated: 2026-10-21
description: How the app and its documentation are translated via Crowdin, and guidelines for contributing translations.
aliases:
  - translate
  - crowdin
  - localization
---

# 翻譯應用程式

應用程式及其內建文件都透過 Crowdin 進行翻譯——本頁說明如何參與貢獻。應用程式使用 [Crowdin](https://crowdin.com/) 來管理使用者介面與應用程式內文件的社群翻譯。

## 哪些內容會被翻譯

| 資源 | 來源位置 | 說明 |
|---|---|---|
| 介面字串 | `core/resources/composeResources/values/strings.xml` | 按鈕、標籤、訊息，以及所有使用者可見的文字 |
| 設定名稱 | `core/resources/composeResources/values/schema_strings.xml` | 節點設定的名稱與說明，由網狀網路 protobuf 產生 |
| 使用者指南頁面 | `docs/en/user/*.md` | 顯示於「說明與文件」中的應用程式內文件 |
| Fastlane 中繼資料 | `fastlane/metadata/android/en-US/` | Google Play 商店的標題、說明與更新紀錄 |

> ℹ️ **注意：** 開發者指南頁面僅有英文版。針對貢獻者的程式碼導向文件不予翻譯。

## 如何參與貢獻

1. **前往 Crowdin 專案。** 開啟[原始應用程式的 Crowdin 專案](https://crowdin.com/project/meshtastic-android)，並登入或建立免費帳號。
2. **選擇您的語言。** 選取現有的語言，或在 [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) 上的原始專案中開立 issue 來申請新語言（翻譯是在原始應用程式的專案中進行；若是 MT_SW 本身的問題，請回報給我們：設定 → 回報錯誤或建議）。
3. **翻譯字串。** Crowdin 會在左側顯示英文原文，右側為您的譯文。逐一翻譯每個字串並儲存。
4. **檢視上下文。** 許多字串附有截圖或上下文說明——請查看這些內容，以了解文字在應用程式中出現的位置。排程任務會從 Crowdin 抓取譯文並開啟 pull request；經維護者合併並發布新建置後，譯文才會上線。

> 💡 **提示：** 譯文請保持簡短。介面字串經常出現在按鈕、晶片或狹窄的欄位中。若譯文明顯比英文原文長，在不影響意思的前提下，可考慮縮寫。

## 新增語言

若您的語言未列在 Crowdin 上：

1. 在 [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) 上的原始專案中開立 issue，申請新的語系。
2. 維護者會將該語言加入 Crowdin 專案。
3. 加入後，您即可開始翻譯。應用程式會提供每個擁有字串資料夾的語言，因此帶入您語言的第一次同步，就會把它加入應用程式中。

## 翻譯檔如何組織

Android 應用程式使用 **Compose Multiplatform 資源**來處理所有使用者可見的字串：

```text
core/resources/composeResources/
├── values/              ← English (default)
│   └── strings.xml
├── values-de/           ← German
│   └── strings.xml
├── values-fr/           ← French
│   └── strings.xml
└── ...
```

應用程式內文件則在 `docs/` 下依循類似的模式：

```text
docs/
├── en/user/             ← English source (default)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← French
│   ├── onboarding.md
│   └── ...
├── de/user/             ← German
│   └── ...
└── ...
```

應用程式字串與文件頁面使用相同的語系名稱，因此 `values-de` 與 `docs/de` 存放的是同一種語言。多數語系僅使用語言代碼，涵蓋該語言的所有地區。少數語系需要指定地區或文字書寫系統：`pt-rBR`（葡萄牙文，巴西）、`zh-rTW`（繁體中文，若只寫 `zh` 則為簡體中文），以及 `b+sr+Latn`（拉丁字母的塞爾維亞文，若只寫 `sr` 則為西里爾字母）。拉丁字母塞爾維亞文的應用程式字串目前暫停；其文件頁面則照常翻譯。挪威文書面語為 `nb`。

應用程式會依循您手機的語言，除非您在應用程式的**語言**設定中另行選擇。

來自 Crowdin 的頁面會在應用程式中於標題下方標示為**社群翻譯**。若某頁沒有您語言的 Crowdin 譯文，Google 版 Android 建置會在顯示時即時機器翻譯英文原文，並改標示為**自動翻譯**；FOSS 與電腦版建置則會顯示英文頁面。您的 Crowdin 譯文一經上線，就會取代機器翻譯。

## 翻譯指引

- **請勿翻譯**「LoRa」、「MQTT」、「BLE」、「TAK」、「SNR」或「RSSI」等技術用語——這些是通用術語。
- **保留佔位符。** `%1$s` 或 `%d` 之類的字串會在執行時填入內容。除非您的語言文法需要，否則請勿移除或調換它們的順序。
- **語氣一致。** 應用程式採用親切、直接的語氣。請避免過於正式的用語。
- **可以的話請實際測試。** 切換手機語言並開啟應用程式，確認譯文在實際情境中的呈現效果。

## 有問題？

若您對某個字串的上下文有疑問，或需要協助入門，請在[原始專案的 GitHub Discussions](https://github.com/orgs/meshtastic/discussions) 頁面開啟討論。

感謝您協助擴大 MT_SW 的觸及範圍。

## 相關主題

- [單位與地區設定](units-and-locale)：應用程式如何依您的地區選擇數字、日期與單位格式
- [說明與文件](help-and-docs)：這些頁面所發布到的應用程式內文件瀏覽器
- [入門](onboarding)：新使用者首次接觸翻譯字串的地方
