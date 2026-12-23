---
title: 翻译应用
parent: 使用文档
nav_order: 17
last_updated: 2026-10-21
description: How the app and its documentation are translated via Crowdin, and guidelines for contributing translations.
aliases:
  - translate
  - crowdin
  - localization
---

# 翻译应用

应用及其应用内文档在 Crowdin 上进行翻译，本页说明如何参与。应用使用 [Crowdin](https://crowdin.com/) 管理用户界面和应用内文档的社区翻译。

## 翻译哪些内容

| 资源 | 源文件位置 | 说明 |
|---|---|---|
| 界面文字 | `core/resources/composeResources/values/strings.xml` | 按钮、标签、消息以及所有用户可见的文字 |
| 设置名称 | `core/resources/composeResources/values/schema_strings.xml` | 节点设置的名称和说明，由 mesh protobufs 生成 |
| 用户指南页面 | `docs/en/user/*.md` | 显示在“帮助与文档”中的应用内文档 |
| Fastlane 元数据 | `fastlane/metadata/android/en-US/` | Google Play 商店页面的标题、描述和更新日志 |

> ℹ️ **注意：** 开发者指南页面仅有英语版本。面向贡献者的代码类文档不予翻译。

## 如何参与

1. **访问 Crowdin 项目。** 打开[原版应用的 Crowdin 项目](https://crowdin.com/project/meshtastic-android)，登录或免费注册账号。
2. **选择您的语言。** 选择已有的语言，或在 [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) 上的原项目中提交 issue 申请新语言（翻译在原版应用的项目中进行；若问题与 MT_SW 本身有关，请通过以下途径反馈：设置 → 报告错误或建议）。
3. **翻译文字。** Crowdin 左侧显示英语原文，右侧填写您的译文。逐条翻译并保存。
4. **查看上下文。** 许多文字附有截图或上下文注释，请查看这些内容，以了解文字在应用中的显示位置。定时任务会从 Crowdin 拉取译文并提交一个拉取请求；维护者合并后，新版本发布时译文才会生效。

> 💡 **提示：** 译文尽量简短。界面文字常出现在按钮、标签或狭窄的栏目中。如果译文明显比英语原文长，且在意思清楚的前提下，可以考虑缩写。

## 添加新语言

如果您的语言未在 Crowdin 上列出：

1. 在 [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) 的原项目中提交 issue，申请新的语言区域。
2. 维护者会将该语言添加到 Crowdin 项目中。
3. 添加后，您即可开始翻译。应用会提供每个包含字符串文件夹的语言，因此首次同步时加入您的语言，它就会出现在应用中。

## 翻译文件的组织方式

Android 应用对所有用户可见的文字使用 **Compose Multiplatform 资源**：

```text
core/resources/composeResources/
├── values/              ← 英语（默认）
│   └── strings.xml
├── values-de/           ← 德语
│   └── strings.xml
├── values-fr/           ← 法语
│   └── strings.xml
└── ...
```

应用内文档在 `docs/` 下遵循类似的结构：

```text
docs/
├── en/user/             ← 英语源文件（默认）
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← 法语
│   ├── onboarding.md
│   └── ...
├── de/user/             ← 德语
│   └── ...
└── ...
```

应用文字和文档页面使用相同的语言代码，因此 `values-de` 与 `docs/de` 对应同一种语言。大多数语言使用单纯的语言代码，它涵盖该语言的所有地区。少数语言需要标明地区或文字系统：`pt-rBR`（巴西葡萄牙语）、`zh-rTW`（繁体中文；单纯的 `zh` 为简体中文），以及拉丁字母书写的塞尔维亚语 `b+sr+Latn`（单纯的 `sr` 为西里尔字母）。拉丁字母的塞尔维亚语应用文字目前暂缓；其文档页面则照常翻译。挪威语书面语为 `nb`。

应用会跟随您手机的语言，除非您在应用的**语言**设置中另行选择。

来自 Crowdin 的页面会在应用中标题下方标注**社区翻译**。如果某页没有您所用语言的 Crowdin 译文，Google 版 Android 构建会即时对英语原文进行机器翻译，并标注**自动翻译**；FOSS 版和桌面版则显示英语页面。Crowdin 译文一旦发布，便会取代机器翻译。

## 翻译指南

- **请勿翻译** “LoRa”、“MQTT”、“BLE”、“TAK”、“SNR” 或 “RSSI” 等技术术语，这些术语通用。
- **保持占位符完整。** 像 `%1$s` 或 `%d` 这样的字符串会在运行时被填入内容。除非您的语言语法需要，否则不要删除或调换它们的顺序。
- **语气一致。** 应用的语气友好、直接。请避免过于正式的措辞。
- **尽量测试。** 切换手机语言并打开应用，查看译文在实际界面中的效果。

## 有疑问？

如果您对某条文字的上下文有疑问，或需要帮助入门，请在[原项目的 GitHub Discussions](https://github.com/orgs/meshtastic/discussions) 页面发起讨论。

感谢您帮助 MT_SW 走向更多人。

## 相关主题

- [单位与区域设置](units-and-locale) — 应用如何根据您所在地区选择数字、日期和单位格式
- [帮助与文档](help-and-docs) — 这些页面所发布到的应用内文档浏览器
- [首次设置](onboarding) — 新用户首次接触已翻译文字的地方
