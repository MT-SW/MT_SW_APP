---
title: 데스크톱 앱
parent: 사용자 가이드
nav_order: 14
last_updated: 2026-12-22
description: Install and use the MT_SW Desktop app on Linux, macOS, and Windows — connections, feature parity, and keyboard shortcuts.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# 데스크톱 앱

이 페이지에서는 MT_SW 데스크톱 앱을 설치하고, 노드를 연결하는 방법, 그리고 Android와 어떻게 다른지 설명합니다. 데스크톱 앱은 Kotlin Multiplatform을 통해 Android와 핵심 코드를 공유하므로, 대부분의 기능이 Linux, macOS, Windows에서 똑같이 작동합니다.

## 설치

### Linux

- [릴리스 페이지](https://github.com/meshtastic/Meshtastic-Android/releases)에서 `.deb`, `.rpm`, 또는 `.AppImage` 패키지를 내려받으세요. 각각 x86_64와 arm64(aarch64) 빌드가 있습니다.
- `.deb`는 `fonts-noto-color-emoji` 패키지를 권장합니다. 이모지는 시스템 글꼴로 그려지므로, 컬러 이모지 글꼴이 없는 최소 데스크톱(예: Raspberry Pi OS)에서는 이 패키지를 설치하세요. 그렇지 않으면 이모지가 네모로 보입니다. `.rpm`과 `.AppImage`에는 이런 권장 사항이 없습니다.
- AppImage에는 자체 업데이트 정보가 들어 있으므로, AppImageUpdate와 다른 zsync 기반 업데이터로 최신 정식 릴리스로 바로 업데이트할 수 있습니다.
- 또는 Flathub에서 설치하세요: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- 또는 `./kotlin run -m desktopApp`을 사용해 소스에서 빌드하세요

### macOS

- [릴리스 페이지](https://github.com/meshtastic/Meshtastic-Android/releases)에서 `.dmg` 패키지를 내려받으세요. Apple 실리콘용으로만 빌드됩니다.
- 또는 소스에서 빌드하세요

### Windows

- [릴리스 페이지](https://github.com/meshtastic/Meshtastic-Android/releases)에서 `.msi` 또는 `.exe` 설치 프로그램을 내려받으세요. 둘 다 x64 빌드입니다.
- 또는 소스에서 빌드하세요

## 노드 연결하기

세 가지 연결 방식은 모두 Android와 같이 **연결** 탭에 있습니다. 전송 방식 선택기로 하나를 고르세요. 자세한 설명은 [연결](connections)을 참고하세요.

### USB 시리얼 (기본)

데스크톱에서 가장 안정적인 연결 방법입니다:

노드를 USB로 연결하고, 전송 방식 선택기에서 **USB**를 고른 뒤, 목록에서 노드의 시리얼 포트를 클릭하세요. 포트가 나타나거나 사라지면 목록이 자동으로 새로고침됩니다.

### TCP/IP

네트워크에 연결된 노드는 전송 방식 선택기에서 **네트워크**를 고른 뒤 다음 중 하나를 하세요:

1. **네트워크 기기 검색**을 켜고, 검색으로 찾은 노드를 클릭하세요. 또는
2. **기기 수동 추가…**를 클릭하고, 노드의 IP 주소나 호스트 이름, 포트(기본값: `4403`)를 입력하세요.

### 블루투스 (BLE)

블루투스 저에너지는 [Kable](https://github.com/JuulLabs/kable) 라이브러리를 통해 데스크톱에서 지원됩니다:

1. 시스템에 블루투스 어댑터가 있는지 확인하고, 전송 방식 선택기에서 **블루투스**를 고르세요.
2. **블루투스 기기 검색**을 클릭한 뒤, 목록에서 내 노드를 고르세요.

## 기능 비교

| 기능 | Android | 데스크톱 | 설명 |
|------|---------|----------|------|
| 메시지 | ✓ | ✓ | 완전히 같음 |
| 노드 목록 | ✓ | ✓ | 완전히 같음 |
| 지도 | ✓ | ✓ | 기본 지도 및 오버레이 선택기와 사용자 타일 출처를 갖춘 대화형 MapLibre 지도. 오프라인 지형(음영 기복도와 등고선)은 내려받을 수 있지만, 오프라인 기본 지도 팩과 로컬 `.mbtiles` 아카이브는 불가능 |
| 지도 레이어 (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Android와 같은 레이어 저장소와 시트를 씁니다. 가져온 파일은 데스크톱 지도에 그려짐 |
| 사이트 플래너 | ✓ | ✓ | 앱 안에서 커버리지 추정을 계산하고, Android와 마찬가지로 그 결과를 지도에 레이어로 추가 |
| 설정 | ✓ | ✓ | 완전히 같음 |
| 블루투스 (BLE) | ✓ | ✓ | 데스크톱에서는 Kable을 통해 작동 |
| 펌웨어 업데이트 | ✓ | ✓ | 앱 안의 USB, BLE, Wi-Fi(ESP32) 업데이트는 Android와 같음. nRF52/RP2040 공장 초기화와 부트로더 업그레이드를 포함한 USB 점검 절차는 Android에서만 가능 |
| 알림 | ✓ | ✓ | 운영체제의 기본 알림 |
| 위젯 | ✓ | ✗ | Android 전용 |
| AI 도우미 (Chirpy) | ✓* | ✗ | Google 버전 Android 전용 |
| 앱 기능 (시스템 AI) | ✓† | ✗ | Google 버전 Android 전용 |

*Chirpy AI는 지원되는 하드웨어를 갖춘 Google 버전 빌드에서 Android 14 이상이 필요합니다.

†앱 기능은 Google 버전 빌드에서 앱의 작업을 Android 시스템 AI에 노출합니다. [앱 기능](app-functions)을 참고하세요.

## 화면 차이

데스크톱 앱은 같은 Compose Multiplatform 화면을 쓰되, 큰 화면과 데스크톱 조작에 맞게 조정되어 있습니다.

### 키보드 단축키

단축키는 macOS에서 **⌘**(Command), Windows와 Linux에서 **Ctrl**을 씁니다. (Super / Windows 키는 지정되어 있지 않습니다.)

| 단축키 | 동작 |
|--------|------|
| **⌘/Ctrl+Q** | 앱 종료 |
| **⌘/Ctrl+,** | 설정 열기 |
| **⌘/Ctrl+1** | 메시지 탭으로 이동 |
| **⌘/Ctrl+2** | 노드 탭으로 이동 |
| **⌘/Ctrl+3** | 지도 탭으로 이동 |
| **⌘/Ctrl+4** | 연결 탭으로 이동 |
| **⌘/Ctrl+/** | 정보 열기 |

### 창과 시스템 트레이

- **창 크기 조절** — 반응형 화면이 창 크기에 맞춰 바뀝니다
- **시스템 트레이** — 창을 닫으면 백그라운드에서 메시를 계속 운영하도록 시스템 트레이로 최소화됩니다. 단, 트레이 아이콘을 클릭해 창을 다시 열 수 있을 때만 해당합니다. Linux에서는 StatusNotifierItem 트레이를 갖춘 데스크톱 환경이 필요합니다. 그런 트레이가 없으면 창을 닫을 때 앱이 종료됩니다
- **트레이 메뉴** — 트레이 아이콘을 우클릭하면 **MT_SW 표시** 또는 **종료**가 나타납니다. 노드가 연결되어 있으면 메뉴에 노드 이름, 읽지 않은 메시지, 배터리 잔량도 함께 표시됩니다
- **읽지 않은 개수** — macOS에서는 Dock 아이콘에 읽지 않은 메시지 수가 표시됩니다
- **추가 창** — **창 → 새 창에서 지도 열기**는 지도를 별도의 창으로 엽니다. 대화나 노드 상세 정보 맨 위의 **패널에서 열기**도 그 화면을 같은 방식으로 엽니다
- **고정 보드** — **창 → 보드 고정**은 **텔레메트리**, **노드 추적기**, **트레이스 경로**를 다른 앱 위에 항상 떠 있는 작은 창으로 고정합니다. 창 위쪽 버튼으로 **항상 위에**를 끄고, 불투명도를 40%까지 낮추고, 닫을 수 있습니다
- **기억된 배치** — 종료할 때 열려 있던 창과 보드는 다음 실행 때 있던 자리에 다시 나타납니다
- **절전 방지** — 펌웨어 업데이트 중에는, 그리고 기기를 깨어 있게 설정한 메시 탐색 검색 중에는, 검색 화면이 열려 있는 동안 컴퓨터가 깨어 있습니다
- **마우스 조작** — 마우스를 올렸을 때의 상태와 표준 데스크톱 탐색을 지원합니다

### 알림 설정

데스크톱 앱에는 어떤 알림을 표시할지 정하는 앱 안의 스위치가 있습니다. 설정 화면의 **앱 알림** 섹션에서 찾을 수 있습니다: **개인 메시지 알림**, **새 노드 알림**, **배터리 부족 알림**, **반응 알림**, **웨이포인트 알림**, **노드 감시 (노드가 조용함)**, **경고 알림**(벨이 있는 메시지), **기기의 알림**, **업데이트 알림**.

## 내장 문서 보기

데스크톱 앱에는 앱을 떠나지 않고도 도움말을 빠르게 볼 수 있는 내장 문서 보기가 있습니다.

![목차가 있는 문서 보기](../../assets/screenshots/docs-browser_toc.png)

문서 보기는 모든 문서의 페이지 제목과 키워드를 검색합니다:

![문서 보기에서 검색하기](../../assets/screenshots/docs-browser_search.png)

각 문서 페이지는 모든 서식을 갖춘 채 표시됩니다:

![문서 페이지](../../assets/screenshots/docs-browser_page.png)

## 소스에서 빌드하기

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

요구 사항:
- JDK는 따로 설치할 것이 없습니다. `./kotlin` 래퍼가 Kotlin Toolchain을 내려받고, 그 JDK를 직접 준비합니다
- 데스크톱 전용 빌드에는 Android SDK가 필요하지 않습니다

## 알려진 제한 사항

- 데스크톱에서는 오프라인 기본 지도 내려받기와 로컬 `.mbtiles` 아카이브를 사용할 수 없습니다. 오프라인 지형은 사용할 수 있습니다. [지도 및 웨이포인트](map-and-waypoints)를 참고하세요.
- `.kml`/`.kmz`/GeoJSON 레이어 가져오기는 작동합니다. 자세한 내용은 [지도 및 웨이포인트](map-and-waypoints#map-layers)를 참고하세요. 사용자 네트워크 타일 출처도 작동합니다. 자세한 내용은 [지도 및 웨이포인트](map-and-waypoints#adding-your-own-tile-source)를 참고하세요.
- nRF52/RP2040 공장 초기화와 부트로더 업그레이드를 포함한 USB 점검 절차는 Android에서만 가능하며, 데스크톱 앱은 이를 제공하지 않습니다. 대신 [웹 플래셔](https://flasher.meshtastic.org)를 사용하세요
- 위젯이나 특정 알림 채널과 같은 일부 Android 전용 기능은 사용할 수 없습니다
- 사양이 낮은 하드웨어에서 Compose Desktop을 실행하면 성능이 달라질 수 있습니다. 앱은 힙 메모리로 컴퓨터 RAM의 최대 90%까지 쓸 수 있습니다(AI 도우미의 모델과 지도에 공간이 필요합니다). JVM은 실제로 쓰는 만큼만 가져갑니다
- 데스크톱에서는 BLE 본딩을 지원하지 않습니다(본딩 없이 페어링은 가능합니다)

## 관련 주제

- [연결](connections) — 연결 방법 개요
- [펌웨어 업데이트](firmware) — 앱 안의 USB, BLE, Wi-Fi 업데이트는 모두 Android와 같이 작동합니다
- [지도 및 웨이포인트](map-and-waypoints) — 기본 지도, 레이어, 사용자 타일 출처, 그리고 데스크톱 지도가 하지 않는 일
