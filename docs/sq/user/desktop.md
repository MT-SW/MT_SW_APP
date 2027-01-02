---
title: Aplikacioni për kompjuter
parent: Udhëzuesi i përdoruesit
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

# Aplikacioni për kompjuter

Kjo faqe mbulon instalimin e aplikacionit MT_SW për kompjuter, lidhjen e një nyjeje, dhe si ndryshon nga Android. Aplikacioni për kompjuter e ndan bazën e kodit me Android përmes Kotlin Multiplatform, prandaj shumica e veçorive punojnë njësoj në Linux, macOS dhe Windows.

## Instalimi

### Linux

- Shkarkoni paketën `.deb`, `.rpm` ose `.AppImage` nga [faqja e publikimeve](https://github.com/meshtastic/Meshtastic-Android/releases). Secila vjen në një version x86_64 dhe një version arm64 (aarch64).
- `.deb` rekomandon paketën `fonts-noto-color-emoji`. Emoji vizatohen nga shkronjat e sistemit, prandaj në një desktop minimal pa shkronja emoji me ngjyra, si Raspberry Pi OS, instaloni paketën ose emoji do të dalin si kutiza. Rekomandon edhe `libnotify4`, të cilën e kërkojnë njoftimet e desktopit. `.rpm` dhe `.AppImage` nuk kanë asnjë rekomandim të tillë.
- Ose instaloni nga Flathub: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Ose ndërtoni nga burimi me `./kotlin run -m desktopApp`

### macOS

- Shkarkoni paketën `.dmg` nga [faqja e publikimeve](https://github.com/meshtastic/Meshtastic-Android/releases). Është ndërtuar vetëm për Apple silicon.
- Ose ndërtoni nga burimi

### Windows

- Shkarkoni instaluesin `.msi` ose `.exe` nga [faqja e publikimeve](https://github.com/meshtastic/Meshtastic-Android/releases). Të dy janë versione x64.
- Ose ndërtoni nga burimi

## Lidhja e nyjes suaj

Të tre transportet ndodhen te skeda **Lidh**, njëlloj si në Android. Zgjidhni një me përzgjedhësin e transportit. Shihni [Lidhjet](connections) për udhëzuesin e plotë.

### USB Serial (kryesore)

Mënyra më e besueshme e lidhjes në kompjuter:

Lidheni nyjen me USB, zgjidhni **USB** te përzgjedhësi i transportit, dhe klikoni portën serike të nyjes në listë. Lista rifreskohet vetvetiu kur portat shfaqen dhe zhduken.

### TCP/IP

Për nyje të lidhura me rrjetin, zgjidhni **Rrjeti** te përzgjedhësi i transportit, pastaj ose:

1. Ndizni **Kërko pajisje rrjeti** dhe klikoni një nyje që e gjen kërkimi, ose
2. Klikoni **Shto pajisje me dorë…** dhe shkruani adresën IP ose emrin e strehuesit të nyjes dhe portën (parazgjedhur: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy mbështetet në kompjuter përmes bibliotekës [Kable](https://github.com/JuulLabs/kable):

1. Sigurohuni që sistemi juaj ka një përshtatës Bluetooth, dhe zgjidhni **Bluetooth** te përzgjedhësi i transportit.
2. Klikoni **Kërko pajisje Bluetooth**, pastaj zgjidhni nyjen tuaj nga lista.

## Barazia e veçorive

| Veçoria | Android | Kompjuter | Shënime |
|---------|---------|---------|-------|
| Mesazhet | ✓ | ✓ | Barazi e plotë |
| Lista e nyjeve | ✓ | ✓ | Barazi e plotë |
| Harta | ✓ | ✓ | Hartë interaktive MapLibre, me zgjedhësit e hartës bazë dhe të mbivendosjeve dhe burime personale pllakash. Terreni jashtë linje (hijëzimi i reliefit dhe kurbat) mund të shkarkohet; paketat e hartës bazë jashtë linje dhe arkivat lokale `.mbtiles` nuk mund të shkarkohen |
| Shtresat e hartës (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | I njëjti depo shtresash dhe fletë si në Android; skedarët e importuar vizatohen në hartën e kompjuterit |
| Planifikuesi i vendit | ✓ | ✓ | Llogarit vlerësimin e mbulimit në aplikacion dhe e shton në hartë si shtresë, si në Android |
| Cilësimet | ✓ | ✓ | Barazi e plotë |
| Bluetooth (BLE) | ✓ | ✓ | Përmes Kable në kompjuter |
| Përditësimi i firmware-it | ✓ | ✓ | Përditësimi USB, BLE dhe Wi-Fi (ESP32) brenda aplikacionit punon njësoj si në Android. Rrjedha e mirëmbajtjes USB — fshirja e fabrikës dhe përmirësimi i bootloader-it për nRF52/RP2040 — është vetëm në Android |
| Njoftimet | ✓ | ✓ | Njoftimet vendase të sistemit operativ |
| Miniaplikacionet | ✓ | ✗ | Vetëm Android |
| Asistenti AI (Chirpy) | ✓* | ✗ | Vetëm Android me stilin Google |
| Funksionet e aplikacionit (AI e sistemit) | ✓† | ✗ | Vetëm Android me stilin Google |

*Chirpy AI kërkon Android 14+ në versionet me stilin Google, me harduer të mbështetur.

†Funksionet e aplikacionit ekspozojnë veprime të aplikacionit te AI-ja e sistemit Android në versionet me stilin Google. Shihni [Funksionet e aplikacionit](app-functions).

## Ndryshimet e ndërfaqes

Aplikacioni për kompjuter përdor të njëjtën ndërfaqe Compose Multiplatform si Android, me përshtatje për ekrane më të mëdha dhe ndërveprim me kompjuterin.

### Shkurtoret e tastierës

Shkurtoret përdorin **⌘** (Command) në macOS dhe **Ctrl** në Windows dhe Linux. (Tasti Super / Windows nuk është i lidhur me asgjë.)

| Shkurtorja | Veprimi |
|----------|--------|
| **⌘/Ctrl+Q** | Mbyll aplikacionin |
| **⌘/Ctrl+,** | Hap Cilësimet |
| **⌘/Ctrl+1** | Kalo te skeda Mesazhet |
| **⌘/Ctrl+2** | Kalo te skeda Nyjet |
| **⌘/Ctrl+3** | Kalo te skeda Harta |
| **⌘/Ctrl+4** | Kalo te skeda Lidh |
| **⌘/Ctrl+/** | Hap Rreth |

### Dritarja dhe shiriti i sistemit

- **Ndryshimi i madhësisë së dritares** — paraqitja e përgjegjshme përshtatet me përmasat e dritares
- **Shiriti i sistemit** — mbyllja e dritares e minimizon në shiritin e sistemit për punë mesh në sfond, me kusht që ikona e shiritit të mund të klikohet për ta kthyer dritaren. Në Linux kjo kërkon një mjedis desktopi me një shirit StatusNotifierItem. Aty ku nuk ka një shirit të tillë, mbyllja e mbyll aplikacionin
- **Menyja e shiritit** — klikoni me të djathtën ikonën e shiritit për **Shfaq MT_SW** ose **Mbyll**. Ndërsa një nyje është e lidhur, meny shfaq edhe emrin e saj, mesazhet e palexuara dhe nivelin e baterisë
- **Numërimi i palexuarve** — në macOS, ikona e Dock tregon sa mesazhe janë të palexuara
- **Më shumë dritare** — **Dritarja → Hap hartën në dritare të re** e hap hartën në një dritare të vet, dhe **Hap në panel** në krye të një bisede ose të detajeve të një nyjeje bën të njëjtën gjë për atë ekran
- **Dërrasat e fiksuara** — **Dritarja → Fikso dërrasën** e fikson **Telemetrinë**, **Gjurmuesin e nyjeve** ose **Rrugën e gjurmimit** si një dritare të vogël që qëndron mbi aplikacionet e tjera. Butonat përgjatë krye të saj e fikin **Gjithmonë lart**, e ulin errësirën deri në 40%, dhe e mbyllin
- **Paraqitja e mbajtur mend** — dritaret dhe dërrasat që janë hapur kur mbyllni aplikacionin kthehen në vendin e tyre në nisjen e radhës
- **Gjumi** — kompjuteri mbetet zgjuar gjatë një përditësimi firmware-i, dhe gjatë një kërkimi zbulimi mesh-i të vendosur të mbajë pajisjen zgjuar, për aq kohë sa ekrani i kërkimit mbetet i hapur
- **Ndërveprimi me miun** — gjendjet e kalimit të miut dhe navigimi standard i kompjuterit

### Preferencat e njoftimeve

Aplikacioni për kompjuter ofron ndërrues brenda aplikacionit për të kontrolluar cilat njoftime shfaqen. I gjeni te seksioni **Njoftimet e aplikacionit** të ekranit të Cilësimeve: **Njoftimet e mesazheve direkte**, **Njoftimet për nyje të reja**, **Njoftimet e baterisë së ulët**, **Njoftimet e reagimeve**, **Njoftimet e pikave**, **Roja e nyjes (një nyje është e heshtur)**, **Njoftimet e alarmeve** (mesazhet me zilen), **Njoftimet nga pajisja** dhe **Njoftimet e përditësimit**.

Në Windows dhe macOS njoftimet e mesazheve grupohen, një grup për çdo bisedë.

## Shfletuesi i dokumentacionit të integruar

Aplikacioni për kompjuter përfshin një shfletues dokumentacioni të integruar për qasje të shpejtë te përmbajtja e ndihmës pa dalë nga aplikacioni.

![Shfletuesi i dokumentacionit me tabelën e përmbajtjes](../../assets/screenshots/docs-browser_toc.png)

Shfletuesi kërkon te titujt e faqeve dhe fjalët kyçe në të gjithë dokumentacionin:

![Kërkimi në shfletuesin e dokumentacionit](../../assets/screenshots/docs-browser_search.png)

Faqet individuale të dokumentacionit shfaqen me formatim të plotë:

![Një faqe dokumentacioni](../../assets/screenshots/docs-browser_page.png)

## Ndërtimi nga burimi

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Kërkesat:
- Asgjë për të instaluar për JDK: mbështjellësi `./kotlin` shkarkon Kotlin Toolchain dhe përgatit JDK-në e vet
- Nuk nevojitet Android SDK për ndërtimet vetëm për kompjuter

## Kufizimet e njohura

- Shkarkimet e hartës bazë jashtë linje dhe arkivat lokale `.mbtiles` nuk janë të disponueshme në kompjuter. Terreni jashtë linje është — shihni [Harta dhe pikat e referimit](map-and-waypoints).
- Importimi i shtresave `.kml`/`.kmz`/GeoJSON punon — shihni
  [Harta dhe pikat e referimit](map-and-waypoints#shtresat-e-hartës). Burimet personale të pllakave të rrjetit punojnë
  gjithashtu — shihni [Harta dhe pikat e referimit](map-and-waypoints#shtimi-i-burimit-tuaj-të-pllakave)
- Rrjedha e mirëmbajtjes USB — fshirja e fabrikës dhe përmirësimi i bootloader-it për nRF52/RP2040 — është vetëm në Android, dhe
  aplikacioni për kompjuter nuk e ofron. Përdorni [Flasher-in në web](https://flasher.meshtastic.org) në vend të kësaj
- Disa veçori të Android-it (miniaplikacionet, kanale të caktuara njoftimesh) nuk janë të disponueshme
- Performanca mund të ndryshojë në harduer me specifikime të ulëta që punon me Compose Desktop. Aplikacioni mund të përdorë deri në 90% të RAM-it të makinës për heap-in e vet (modeli i asistentit dhe hartat kanë nevojë për hapësirë); JVM merr vetëm atë që përdor realisht
- Lidhja BLE (bonding) nuk mbështetet në kompjuter (çiftimi punon pa bonding)

## Nëse aplikacioni nuk niset

Çdo nisje shkruan një `startup.log` të ri në dosjen e të dhënave MT_SW (ajo ku aplikacioni mban të dhënat e veta). Ai liston versionin e aplikacionit, sistemin operativ dhe hapat e nisjes që aplikacioni arriti. Nëse një gabim e ndal aplikacionin, një mesazh tregon shkakun dhe skedarin.

Bashkëngjitni `startup.log` te raporti juaj në [gjurmuesin e problemeve](https://github.com/MT-SW/MT_SW_APP/issues). Kopjojeni përpara se ta nisni përsëri aplikacionin, sepse nisja e radhës e zëvendëson.

## Tema të lidhura

- [Lidhjet](connections) — përmbledhje e metodave të lidhjes
- [Përditësimet e firmware-it](firmware) — përditësimi USB, BLE dhe Wi-Fi brenda aplikacionit punojnë të gjitha njësoj si në Android
- [Harta dhe pikat e referimit](map-and-waypoints) — hartat bazë, shtresat, burimet personale të pllakave, dhe çfarë nuk bën harta e kompjuterit
