---
title: 앱 번역하기
parent: 사용자 가이드
nav_order: 17
last_updated: 2026-10-21
description: How the app and its documentation are translated via Crowdin, and guidelines for contributing translations.
aliases:
  - translate
  - crowdin
  - localization
---

# 앱 번역하기

앱과 앱 안의 문서는 Crowdin에서 번역됩니다. 이 페이지에서는 번역에 참여하는 방법을 설명합니다. 앱은 사용자 화면과 앱 안 문서의 커뮤니티 번역을 관리하기 위해 [Crowdin](https://crowdin.com/)을 사용합니다.

## 번역되는 내용

| 자원 | 원본 위치 | 설명 |
|---|---|---|
| 화면 문자열 | `core/resources/composeResources/values/strings.xml` | 버튼, 라벨, 메시지, 사용자에게 보이는 모든 글 |
| 설정 이름 | `core/resources/composeResources/values/schema_strings.xml` | 노드 설정의 이름과 설명. 메시 프로토버프에서 생성됩니다 |
| 사용자 가이드 페이지 | `docs/en/user/*.md` | 도움말 및 문서에 표시되는 앱 안 문서 |
| Fastlane 메타데이터 | `fastlane/metadata/android/en-US/` | Google Play 목록의 제목, 설명, 변경 기록 |

> ℹ️ **참고:** 개발자 가이드 페이지는 영어로만 제공됩니다. 기여자를 대상으로 한 코드 중심 문서는 번역되지 않습니다.

## 참여 방법

1. **Crowdin 프로젝트를 방문하세요.** [원본 앱의 Crowdin 프로젝트](https://crowdin.com/project/meshtastic-android)를 열고 로그인하거나, 무료 계정을 만드세요.
2. **언어를 고르세요.** 기존 언어를 고르거나, [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new)에서 원본 프로젝트에 이슈를 열어 새 언어를 요청하세요. (번역은 원본 앱의 프로젝트에서 진행되며, MT_SW 자체에 대한 내용은 우리에게 알려 주세요: 설정 → 버그 또는 아이디어 신고.)
3. **문자열을 번역하세요.** Crowdin은 왼쪽에 영어 원문을, 오른쪽에 번역을 보여 줍니다. 각 문자열을 번역하고 저장하세요.
4. **맥락을 확인하세요.** 많은 문자열에는 스크린샷이나 맥락 설명이 있습니다. 이를 확인해 그 글이 앱의 어디에 나오는지 이해하세요. 예약된 작업이 Crowdin에서 번역을 가져와 풀 리퀘스트를 열며, 유지 관리자가 이를 병합하고 새 빌드가 나간 뒤에 적용됩니다.

> 💡 **팁:** 번역은 짧게 유지하세요. 화면 문자열은 버튼, 칩, 좁은 칸에 자주 나타납니다. 번역이 영어 원문보다 훨씬 길다면, 의미가 분명하게 남는 선에서 줄이는 것을 고려하세요.

## 새 언어 추가하기

내 언어가 Crowdin에 없다면:

1. [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new)에서 원본 프로젝트에 이슈를 열어 새 로케일을 요청하세요.
2. 유지 관리자가 Crowdin 프로젝트에 그 언어를 추가합니다.
3. 추가되면 번역을 시작할 수 있습니다. 앱은 문자열 폴더가 있는 모든 언어를 제공하므로, 내 언어를 가져오는 첫 동기화에서 앱에 그 언어가 추가됩니다.

## 번역 파일의 구성

Android 앱은 사용자에게 보이는 모든 문자열에 **Compose Multiplatform 자원**을 사용합니다:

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

앱 안 문서도 `docs/` 아래에서 비슷한 방식을 따릅니다:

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

앱 문자열과 문서 페이지는 같은 로케일 이름을 쓰므로, `values-de`와 `docs/de`는 같은 언어를 담습니다. 대부분은 지역이 없는 언어 코드이며, 이는 그 언어의 모든 지역을 포함합니다. 일부는 언어에 필요한 경우 지역이나 문자 체계를 명시합니다: `pt-rBR`(브라질 포르투갈어), `zh-rTW`(중국어 번체. 그냥 `zh`는 간체입니다), 그리고 라틴 문자 세르비아어인 `b+sr+Latn`(그냥 `sr`은 키릴 문자입니다). 세르비아어 라틴 문자 앱 문자열은 현재 보류 중이며, 그 문서 페이지는 평소처럼 번역됩니다. 노르웨이어 보크몰은 `nb`입니다.

앱은 설정 중 **언어**에서 고르지 않는 한 휴대폰의 언어를 따릅니다.

Crowdin에서 온 페이지는 앱에서 제목 아래에 **커뮤니티 번역**이라고 표시됩니다. 페이지에 내 언어의 Crowdin 번역이 없으면, Google 버전 Android 빌드는 영어 원문을 즉시 기계 번역하고 대신 **자동 번역**이라고 표시합니다. FOSS와 데스크톱 빌드는 영어 페이지를 보여 줍니다. Crowdin 번역이 올라오면 즉시 기계 번역을 대신합니다.

## 번역 지침

- **번역하지 마세요.** "LoRa", "MQTT", "BLE", "TAK", "SNR", "RSSI" 같은 기술 용어는 어디서나 쓰이므로 그대로 두세요.
- **자리 표시자를 그대로 두세요.** `%1$s`나 `%d` 같은 문자열은 실행할 때 채워집니다. 문법상 필요하지 않다면 지우거나 순서를 바꾸지 마세요.
- **어조를 맞추세요.** 앱은 친근하고 직접적인 말투를 씁니다. 지나치게 격식 있는 표현은 피하세요.
- **가능하면 확인하세요.** 휴대폰의 언어를 바꾸고 앱을 열어, 번역이 실제 화면에서 어떻게 보이는지 확인하세요.

## 질문이 있나요?

특정 문자열의 맥락이 궁금하거나 시작하는 데 도움이 필요하다면, [원본 프로젝트의 GitHub Discussions](https://github.com/orgs/meshtastic/discussions) 페이지에서 토론을 여세요.

MT_SW가 더 많은 사람에게 닿을 수 있도록 도와주셔서 감사합니다.

## 관련 주제

- [단위와 지역 설정](units-and-locale) — 앱이 지역에 맞게 숫자, 날짜, 단위 형식을 고르는 방법
- [도움말 및 문서](help-and-docs) — 이 페이지들이 게시되는 앱 안 문서 보기
- [온보딩](onboarding) — 새 사용자가 번역된 문자열을 처음 만나는 곳
