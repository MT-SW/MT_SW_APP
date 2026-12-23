---
title: 帮助与应用内文档
parent: 使用文档
nav_order: 21
last_updated: 2026-10-21
description: Browse this documentation inside the app, search it, and ask Chirpy — the on-device AI assistant — questions about MT_SW.
aliases:
  - help
  - docs-browser
  - chirpy
  - assistant
---

# 帮助与应用内文档

这套用户文档同样随**应用内置**，因此您无需离开 MT_SW 即可离线阅读。在**设置 → 帮助与文档**中打开。

## 浏览

文档浏览器列出所有用户指南页面。点击某一页即可阅读；图片和页面间链接的使用方式与此处相同。

![应用内文档浏览器的目录](../../assets/screenshots/docs-browser_toc.png)

### 搜索

点击文档浏览器顶部的搜索框，即可打开全屏搜索界面。输入文字后，可按标题和关键词筛选页面，结果会随您的输入实时更新，并显示在同一搜索框下方。点击返回箭头或键盘上的搜索键即可关闭该界面。您向下滚动页面列表时搜索框会隐藏，向上滚动时重新出现。

![搜索应用内文档](../../assets/screenshots/docs-browser_search.png)

在浏览器中打开的一页：

![应用中显示的文档页面](../../assets/screenshots/docs-browser_page.png)

### 您语言的页面

当应用设置为英语以外的语言时，有社区翻译的页面会以该语言打开，并在标题下方标注**社区翻译**。在 Google 版 Android 构建中，若某页没有社区翻译，则先以英语打开，再由手机进行机器翻译，并标注**自动翻译**。FOSS 版和桌面版则以英语显示此类页面。

## Chirpy — AI 助手

**Chirpy** 以随附的文档为依据，用通俗的语言回答您关于 MT_SW 的问题。在文档浏览器中点击 Chirpy 按钮，输入问题，它会给出答案，并附上相关页面的链接。

![Chirpy AI 助手回答问题并附上页面链接](../../assets/screenshots/docs-browser_chirpy.png)

Chirpy 仅适用于 Google 版 Android。在 FOSS 版和桌面版中，助手按钮根本不会出现；手机硬件无法运行本地模型时也是如此。浏览和文档浏览器自带的搜索在所有平台上均正常工作。

> 🔒 **隐私：** 在受支持的手机上运行 Google 版构建时，Chirpy 使用 Gemini Nano 在**设备本地**运行，您的问题不会离开手机。首次使用时会下载一个小型模型。

## 相关主题

- [翻译应用](translate) — 这些页面如何被翻译成其他语言
- [应用功能](app-functions) — 独立的系统 AI 集成（与 Chirpy 不同）
