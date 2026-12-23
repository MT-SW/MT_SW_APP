---
title: 說明與應用程式內文件
parent: 使用者指南
nav_order: 21
last_updated: 2026-10-21
description: Browse this documentation inside the app, search it, and ask Chirpy — the on-device AI assistant — questions about MT_SW.
aliases:
  - help
  - docs-browser
  - chirpy
  - assistant
---

# 說明與應用程式內文件

這份使用者文件同時內建於**應用程式內**，因此您無需離開 MT_SW 即可離線閱讀。請從**設定 → 說明與文件**開啟。

## 瀏覽

文件瀏覽器會列出每一頁使用者指南。點按某一頁即可閱讀；圖片與交叉連結的運作方式與此處相同。

![應用程式內文件瀏覽器的目錄](../../assets/screenshots/docs-browser_toc.png)

### 搜尋

點按文件瀏覽器頂端的搜尋欄位，即可開啟全螢幕搜尋畫面。輸入文字即可依標題與關鍵字篩選頁面，結果會在同一欄位下方即時更新。返回箭頭或鍵盤上的搜尋動作會關閉此畫面。當您向下捲動頁面清單時，搜尋欄位會隱藏；向上捲動時則會再次出現。

![在應用程式內搜尋說明文件](../../assets/screenshots/docs-browser_search.png)

瀏覽器中開啟的頁面：

![在應用程式中呈現的文件頁面](../../assets/screenshots/docs-browser_page.png)

### 您語言的頁面

當應用程式設定為英文以外的語言時，若某頁有社群翻譯，則會以該語言開啟，並在標題下方標示為**社群翻譯**。在 Google 版 Android 建置上，若某頁沒有社群翻譯，會先以英文開啟，接著在手機上進行機器翻譯，並標示為**自動翻譯**。FOSS 與電腦版建置會以英文顯示此類頁面。

## Chirpy — AI 助理

**Chirpy** 會以本應用程式內建的文件為來源，回答您關於 MT_SW 的白話問題。點按文件瀏覽器中的 Chirpy 按鈕，輸入問題，它就會回覆答案並附上相關頁面的連結。

![Chirpy AI 助理以頁面連結回答問題](../../assets/screenshots/docs-browser_chirpy.png)

Chirpy 僅限 Google 版 Android。在 FOSS 與電腦版建置上，助理按鈕完全不會出現；硬體無法執行裝置端模型的手機也是如此。瀏覽以及文件瀏覽器本身的搜尋，在所有平台上都能正常運作。

> 🔒 **隱私：** 在支援的手機上執行 Google 版建置時，Chirpy 會使用 Gemini Nano 在**裝置端**執行——您的問題不會離開您的手機。首次使用時會下載一個小型模型。

## 相關主題

- [翻譯應用程式](translate)：這些頁面如何被翻譯成其他語言
- [應用程式功能](app-functions)：與 Chirpy 分開的系統 AI 整合功能
