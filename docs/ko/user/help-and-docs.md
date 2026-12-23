---
title: 도움말 및 앱 내 문서
parent: 사용자 가이드
nav_order: 21
last_updated: 2026-10-21
description: Browse this documentation inside the app, search it, and ask Chirpy — the on-device AI assistant — questions about MT_SW.
aliases:
  - help
  - docs-browser
  - chirpy
  - assistant
---

# 도움말 및 앱 내 문서

이 사용자 문서는 **앱 안에** 함께 들어 있으므로, MT_SW를 떠나지 않고 오프라인에서도 읽을 수 있습니다. **설정 → 도움말 및 문서**에서 열 수 있습니다.

## 둘러보기

문서 보기에는 모든 사용자 가이드 페이지가 나열됩니다. 페이지를 누르면 읽을 수 있으며, 이미지와 교차 링크도 여기서처럼 작동합니다.

![앱 안 문서 보기의 목차](../../assets/screenshots/docs-browser_toc.png)

### 검색

문서 보기 맨 위의 검색 칸을 누르면 전체 화면 검색 화면이 열립니다. 입력하면 페이지 제목과 키워드로 페이지가 걸러지며, 결과는 입력하는 동안 같은 칸 아래에서 바뀝니다. 뒤로 화살표나 키보드의 검색 키를 누르면 검색 화면이 닫힙니다. 페이지 목록을 아래로 스크롤하면 검색 칸이 숨겨지고, 위로 스크롤하면 다시 나타납니다.

![앱 안 문서 검색](../../assets/screenshots/docs-browser_search.png)

문서 보기에서 연 페이지:

![앱 안에서 표시된 문서 페이지](../../assets/screenshots/docs-browser_page.png)

### 내 언어로 된 페이지

앱 언어를 영어가 아닌 다른 언어로 설정하면, 커뮤니티 번역이 있는 페이지는 그 언어로 열리며, 제목 아래에 **커뮤니티 번역**이라고 표시됩니다. Google 버전 Android 빌드에서는 커뮤니티 번역이 없는 페이지가 영어로 열린 뒤 휴대폰에서 기계 번역되며, **자동 번역**이라고 표시됩니다. FOSS와 데스크톱 빌드에서는 이런 페이지가 영어로 표시됩니다.

## Chirpy — AI 도우미

**Chirpy**는 이 내장 문서를 근거로 MT_SW에 대한 질문에 쉬운 말로 답합니다. 문서 보기의 Chirpy 버튼을 누르고 질문을 입력하면, 답변과 관련 페이지 링크를 보여 줍니다.

![페이지 링크와 함께 답하는 Chirpy AI 도우미](../../assets/screenshots/docs-browser_chirpy.png)

Chirpy는 Google 버전 Android에서만 작동합니다. FOSS와 데스크톱 빌드에서는 도우미 버튼이 아예 나타나지 않으며, 기기 하드웨어가 기기 안의 모델을 실행할 수 없는 휴대폰에서도 마찬가지입니다. 둘러보기와 문서 보기 자체의 검색은 모든 플랫폼에서 정상적으로 작동합니다.

> 🔒 **개인정보:** Google 버전 빌드를 지원하는 휴대폰에서 Chirpy는 Gemini Nano를 사용해 **기기 안에서** 실행됩니다. 질문은 휴대폰을 떠나지 않습니다. 작은 모델은 처음 사용할 때 내려받습니다.

## 관련 주제

- [앱 번역하기](translate) — 이 페이지들이 다른 언어로 번역되는 방법
- [앱 기능](app-functions) — 시스템 AI와의 별도 연동(Chirpy와는 다릅니다)
