---
title: Desktopová aplikácia
parent: Používateľská príručka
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

# Desktopová aplikácia

Táto stránka popisuje inštaláciu desktopovej aplikácie MT_SW, pripojenie uzla a to, v čom sa líši od Androidu. Desktopová aplikácia zdieľa svoj základný kód s Androidom vďaka Kotlin Multiplatform, takže väčšina funkcií funguje rovnako v Linuxe, macOS a Windows.

## Inštalácia

### Linux

- Stiahnite balík `.deb`, `.rpm` alebo `.AppImage` zo [stránky vydaní](https://github.com/meshtastic/Meshtastic-Android/releases). Každý je dostupný ako zostavenie pre x86_64 aj arm64 (aarch64).
- Balík `.deb` odporúča balík `fonts-noto-color-emoji`. Emoji sa kreslia systémovými písmami, takže na minimálnej ploche bez farebného písma emoji, napríklad Raspberry Pi OS, ho nainštalujte, inak sa emoji zobrazia ako štvorčeky. Odporúča tiež `libnotify4`, ktorý potrebujú notifikácie na ploche. `.rpm` a `.AppImage` takéto odporúčania nemajú.
- Alebo nainštalujte z Flathubu: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Alebo zostavte zo zdrojového kódu pomocou `./kotlin run -m desktopApp`

### macOS

- Stiahnite balík `.dmg` zo [stránky vydaní](https://github.com/meshtastic/Meshtastic-Android/releases). Je zostavený iba pre Apple silicon.
- Alebo zostavte zo zdrojového kódu

### Windows

- Stiahnite inštalátor `.msi` alebo `.exe` zo [stránky vydaní](https://github.com/meshtastic/Meshtastic-Android/releases). Oba sú zostavenia pre x64.
- Alebo zostavte zo zdrojového kódu

## Pripojenie uzla

Všetky tri spôsoby prenosu sú na karte **Pripojiť**, rovnako ako na Androide. Vyberte jeden pomocou prepínača spôsobu prenosu. Podrobný postup nájdete v [Pripojeniach](connections).

### USB sériový port (hlavný)

Najspoľahlivejší spôsob pripojenia na počítači:

Pripojte uzol cez USB, v prepínači spôsobu prenosu vyberte **USB** a kliknite na sériový port uzla v zozname. Zoznam sa obnovuje sám, keď sa porty objavujú a miznú.

### TCP/IP

Pre uzly pripojené do siete vyberte v prepínači spôsobu prenosu **Sieť** a potom buď:

1. Zapnite **Hľadať sieťové zariadenia** a kliknite na uzol, ktorý sken nájde, alebo
2. Kliknite na **Pridať zariadenie ručne…** a zadajte IP adresu alebo názov hostiteľa uzla a port (predvolene: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy je na počítači podporovaný pomocou knižnice [Kable](https://github.com/JuulLabs/kable):

1. Uistite sa, že váš systém má Bluetooth adaptér, a v prepínači spôsobu prenosu vyberte **Bluetooth**.
2. Kliknite na **Hľadať Bluetooth zariadenia** a potom vyberte svoj uzol zo zoznamu.

## Paritné funkcie

| Funkcia | Android | Počítač | Poznámky |
|---------|---------|---------|-------|
| Správy | ✓ | ✓ | Úplná zhoda |
| Zoznam uzlov | ✓ | ✓ | Úplná zhoda |
| Mapa | ✓ | ✓ | Interaktívna mapa MapLibre s výberom podkladovej mapy a prekryvov a vlastnými zdrojmi dlaždíc. Offline terén (tieňovanie a vrstevnice) je možné stiahnuť; offline balíky podkladových máp a lokálne archívy `.mbtiles` nie |
| Vrstvy mapy (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Rovnaký úložisko vrstiev a panel ako na Androide; importované súbory sa kreslia na desktopovej mape |
| Plánovač lokality | ✓ | ✓ | Výpočet odhadu pokrytia prebieha v aplikácii a pridá sa na mapu ako vrstva, ako na Androide |
| Nastavenia | ✓ | ✓ | Úplná zhoda |
| Bluetooth (BLE) | ✓ | ✓ | Cez Kable na počítači |
| Aktualizácia firmvéru | ✓ | ✓ | Aktualizácia cez USB, BLE a Wi-Fi (ESP32) v aplikácii funguje rovnako ako na Androide. Postup údržby cez USB — výmaz do továrenského stavu a aktualizácia zavádzača pre nRF52/RP2040 — je iba na Androide |
| Upozornenia | ✓ | ✓ | Natívne upozornenia systému |
| Widgety | ✓ | ✗ | Iba Android |
| Asistent AI (Chirpy) | ✓* | ✗ | Iba Android, verzia Google |
| Funkcie aplikácie (systémová AI) | ✓† | ✗ | Iba Android, verzia Google |

*Chirpy AI vyžaduje Android 14+ vo verziách Google s podporovaným hardvérom.

†Funkcie aplikácie sprístupňujú akcie aplikácie systémovej AI Androidu vo verziách Google. Pozrite [Funkcie aplikácie](app-functions).

## Rozdiely v používateľskom rozhraní

Desktopová aplikácia používa rovnaké používateľské rozhranie Compose Multiplatform s úpravami pre väčšie obrazovky a ovládanie myšou a klávesnicou.

### Klávesové skratky

Skratky používajú **⌘** (Command) na macOS a **Ctrl** vo Windows a Linuxe. (Klávesa Super / Windows nie je priradená.)

| Skratka | Akcia |
|----------|--------|
| **⌘/Ctrl+Q** | Ukončiť aplikáciu |
| **⌘/Ctrl+,** | Otvoriť Nastavenia |
| **⌘/Ctrl+1** | Prepnúť na kartu Správy |
| **⌘/Ctrl+2** | Prepnúť na kartu Uzly |
| **⌘/Ctrl+3** | Prepnúť na kartu Mapa |
| **⌘/Ctrl+4** | Prepnúť na kartu Pripojiť |
| **⌘/Ctrl+/** | Otvoriť O aplikácii |

### Okno a systémová lišta

- **Zmena veľkosti okna** — responzívne rozloženie sa prispôsobuje rozmerom okna
- **Systémová lišta** — zatvorenie okna ho minimalizuje do systémovej lišty, aby mesh pokračoval na pozadí, pokiaľ sa ikonu v lište dá kliknúť a okno tak znovu otvoriť. V Linuxe to vyžaduje desktopové prostredie s lištou StatusNotifierItem. Kde takáto lišta nie je, zatvorenie aplikáciu ukončí
- **Ponuka lišty** — kliknutím pravým tlačidlom na ikonu v lište zobrazíte **Zobraziť MT_SW** alebo **Ukončiť**. Keď je pripojený uzol, ponuka zobrazuje aj jeho názov, neprečítané správy a stav batérie
- **Počet neprečítaných** — na macOS ikona v Docku ukazuje, koľko správ je neprečítaných
- **Ďalšie okná** — **Okno → Otvoriť mapu v novom okne** otvorí mapu vo vlastnom okne a **Otvoriť v paneli** na vrchu konverzácie alebo podrobností uzla urobí to isté pre danú obrazovku
- **Pripnuté panely** — **Okno → Pripnúť panel** pripne **Telemetriu**, **Sledovač uzlov** alebo **Trasu** ako malé okno, ktoré zostáva navrchu ostatných aplikácií. Tlačidlá na jeho vrchu vypnú **Vždy navrchu**, znížia nepriehľadnosť na 40 % a zatvoria ho
- **Zapamätané rozloženie** — okná a panely, ktoré sú otvorené pri ukončení, sa pri ďalšom spustení vrátia na svoje miesto
- **Spánok** — počítač zostáva zapnutý počas aktualizácie firmvéru a počas skenovania objavovania mesh siete, ktoré má nastavené na udržanie zariadenia v prevádzke, dokým je obrazovka skenovania otvorená
- **Interakcia myšou** — stavy pri prejdení kurzorom a štandardná navigácia desktopu

### Nastavenia upozornení

Desktopová aplikácia poskytuje prepínače v aplikácii na riadenie toho, ktoré upozornenia sa zobrazia. Nájdete ich v sekcii **Upozornenia aplikácie** na obrazovke Nastavenia: **Upozornenia na priame správy**, **Upozornenia na nové uzly**, **Upozornenia na nízku batériu**, **Upozornenia na reakcie**, **Upozornenia na body záujmu**, **Strážca uzla (uzol je ticho)**, **Upozornenia na alarm** (správy so zvoncom), **Oznámenia z rádia** a **Upozornenia na aktualizácie**.

Vo Windows a macOS sú upozornenia na správy zoskupené, každá konverzácia má svoju skupinu.

## Vstavaný prehliadač dokumentácie

Desktopová aplikácia obsahuje vstavaný prehliadač dokumentácie pre rýchly prístup k pomocnému obsahu bez opustenia aplikácie.

![Prehliadač dokumentácie s obsahom](../../assets/screenshots/docs-browser_toc.png)

Prehliadač hľadá v názvoch stránok a kľúčových slovách vo všetkej dokumentácii:

![Vyhľadávanie v prehliadači dokumentácie](../../assets/screenshots/docs-browser_search.png)

Jednotlivé stránky dokumentácie sa zobrazujú s plným formátovaním:

![Stránka dokumentácie](../../assets/screenshots/docs-browser_page.png)

## Zostavenie zo zdrojového kódu

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Požiadavky:
- Nič netreba inštalovať pre JDK: obal `./kotlin` stiahne Kotlin Toolchain a zabezpečí vlastné JDK
- Pre zostavenia iba pre počítač nie je potrebný Android SDK

## Známe obmedzenia

- Offline sťahovanie podkladových máp a lokálne archívy `.mbtiles` nie sú na počítači dostupné. Offline terén áno — pozrite [Mapa a body záujmu](map-and-waypoints).
- Import `.kml`/`.kmz`/GeoJSON vrstiev funguje — pozrite
  [Mapa a body záujmu](map-and-waypoints#vrstvy-mapy). Vlastné zdroje dlaždíc zo siete fungujú
  tiež — pozrite [Mapa a body záujmu](map-and-waypoints#pridanie-vlastného-zdroja-dlaždíc)
- Postup údržby cez USB — výmaz do továrenského stavu a aktualizácia zavádzača pre nRF52/RP2040 — je iba na Androide a desktopová
  aplikácia ho neponúka. Namiesto toho použite [webový flasher](https://flasher.meshtastic.org)
- Niektoré funkcie špecifické pre Android (widgety, niektoré kanály upozornení) nie sú dostupné
- Výkon sa môže líšiť na slabšom hardvéri s Compose Desktop. Aplikácia môže pre svoju haldu použiť až 90 % operačnej pamäte počítača (model asistenta a mapy potrebujú miesto); JVM berie iba to, čo skutočne používa
- Párovanie BLE nie je na počítači podporované (spárovanie funguje bez uloženia väzby)

## Ak sa aplikácia nespustí

Pri každom spustení sa do dátového priečinka MT_SW (kde aplikácia uchováva svoje dáta) zapíše nový `startup.log`. Obsahuje verziu aplikácie, operačný systém a kroky spustenia, ktoré aplikácia dosiahla. Ak chyba aplikáciu zastaví, správa uvedie príčinu a súbor.

Pripojte `startup.log` k svojmu hláseniu v [systéme na sledovanie problémov](https://github.com/MT-SW/MT_SW_APP/issues). Skopírujte ho skôr, než aplikáciu znova spustíte, lebo ďalšie spustenie ho nahradí.

## Súvisiace témy

- [Pripojenia](connections) — prehľad spôsobov pripojenia
- [Aktualizácie firmvéru](firmware) — aktualizácia cez USB, BLE a Wi-Fi v aplikácii funguje rovnako ako na Androide
- [Mapa a body záujmu](map-and-waypoints) — podkladové mapy, vrstvy, vlastné zdroje dlaždíc a to, čo desktopová mapa nerobí
