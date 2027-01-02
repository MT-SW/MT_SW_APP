---
title: Desktopová aplikace
parent: Uživatelská příručka
nav_order: 14
last_updated: 2026-12-27
description: Instalace a použití desktopové aplikace MT_SW na Linuxu, macOS a Windows — připojení, shoda funkcí a klávesové zkratky.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# Desktopová aplikace

Tato stránka popisuje instalaci desktopové aplikace MT_SW, připojení uzlu a to, v čem se liší od Androidu. Desktopová aplikace sdílí základní kód s Androidem přes Kotlin Multiplatform, takže většina funkcí funguje stejně na Linuxu, macOS a Windows.

## Instalace

### Linux

- Stáhněte balíček `.deb`, `.rpm` nebo `.AppImage` ze [stránky vydání](https://github.com/meshtastic/Meshtastic-Android/releases). Každý existuje ve verzi x86_64 i arm64 (aarch64).
- Balíček `.deb` doporučuje balíček `fonts-noto-color-emoji`. Emoji se vykreslují ze systémových písem, takže na minimálním počítači bez barevného písma pro emoji, jako je Raspberry Pi OS, ho nainstalujte, jinak se emoji zobrazí jako čtverečky. Doporučuje také `libnotify4`, který potřebují oznámení na ploše. Balíčky `.rpm` a `.AppImage` tato doporučení nemají.
- Nebo nainstalujte z Flathubu: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Nebo sestavte ze zdrojů pomocí `./kotlin run -m desktopApp`

### macOS

- Stáhněte balíček `.dmg` ze [stránky vydání](https://github.com/meshtastic/Meshtastic-Android/releases). Je sestaven jen pro Apple silicon.
- Nebo sestavte ze zdrojů

### Windows

- Stáhněte instalátor `.msi` nebo `.exe` ze [stránky vydání](https://github.com/meshtastic/Meshtastic-Android/releases). Oba jsou sestavení pro x64.
- Nebo sestavte ze zdrojů

## Připojení uzlu

Všechny tři přenosy jsou na kartě **Připojit**, stejně jako na Androidu. Vyberte jeden pomocí přepínače přenosu. Podrobný postup najdete v [Připojení](connections).

### USB sériové (hlavní)

Nejspolehlivější způsob připojení na počítači:

Připojte uzel přes USB, v přepínači přenosu vyberte **USB** a klikněte na sériový port uzlu v seznamu. Seznam se obnovuje sám, jakmile se porty objeví a zmizí.

### TCP/IP

Pro uzly připojené do sítě vyberte v přepínači přenosu **Síť** a pak buď:

1. Zapněte **Hledat síťová zařízení** a klikněte na uzel, který hledání najde, nebo
2. Klikněte na **Přidat zařízení ručně…** a zadejte IP adresu nebo název hostitele uzlu a port (výchozí: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy na počítači podporuje knihovna [Kable](https://github.com/JuulLabs/kable):

1. Ujistěte se, že váš systém má Bluetooth adaptér, a v přepínači přenosu vyberte **Bluetooth**.
2. Klikněte na **Hledat Bluetooth zařízení** a pak vyberte svůj uzel ze seznamu.

## Shoda funkcí

| Funkce | Android | Počítač | Poznámky |
|---------|---------|---------|-------|
| Zprávy | ✓ | ✓ | Plná shoda |
| Seznam uzlů | ✓ | ✓ | Plná shoda |
| Mapa | ✓ | ✓ | Interaktivní mapa MapLibre s výběrem podkladové mapy a překryvů a s vlastními zdroji dlaždic. Offline terén (stínování a vrstevnice) lze stáhnout; offline balíčky podkladových map a místní archivy `.mbtiles` nelze |
| Vrstvy mapy (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Stejné úložiště vrstev a stejný list jako na Androidu; importované soubory se kreslí na desktopové mapě |
| Plánovač lokality | ✓ | ✓ | Výpočet odhadu pokrytí běží v aplikaci a přidá se na mapu jako vrstva, jako na Androidu |
| Nastavení | ✓ | ✓ | Plná shoda |
| Bluetooth (BLE) | ✓ | ✓ | Přes Kable na počítači |
| Aktualizace firmwaru | ✓ | ✓ | Aktualizace přes USB, BLE a Wi-Fi (ESP32) v aplikaci funguje stejně jako na Androidu. Postup údržby přes USB — výmaz továrního nastavení a aktualizace bootloaderu pro nRF52/RP2040 — je jen na Androidu |
| Oznámení | ✓ | ✓ | Nativní oznámení systému |
| Widgety | ✓ | ✗ | Jen Android |
| Asistent AI (Chirpy) | ✓* | ✗ | Jen Android, varianta Google |
| Funkce aplikace (systémová AI) | ✓† | ✗ | Jen Android, varianta Google |

*Chirpy AI vyžaduje Android 14+ ve verzi Google s podporovaným hardwarem.

†Funkce aplikace zpřístupňují akce aplikace systémové AI v Androidu ve verzi Google. Viz [Funkce aplikace](app-functions).

## Rozdíly v rozhraní

Desktopová aplikace používá stejné rozhraní Compose Multiplatform jako Android, upravené pro větší obrazovky a práci s myší a klávesnicí.

### Klávesové zkratky

Zkratky používají **⌘** (Command) na macOS a **Ctrl** na Windows a Linuxu. (Klávesa Super / Windows není přiřazena.)

| Zkratka | Akce |
|----------|--------|
| **⌘/Ctrl+Q** | Ukončit aplikaci |
| **⌘/Ctrl+,** | Otevřít Nastavení |
| **⌘/Ctrl+1** | Přepnout na kartu Zprávy |
| **⌘/Ctrl+2** | Přepnout na kartu Uzly |
| **⌘/Ctrl+3** | Přepnout na kartu Mapa |
| **⌘/Ctrl+4** | Přepnout na kartu Připojit |
| **⌘/Ctrl+/** | Otevřít O aplikaci |

### Okno a systémová lišta

- **Změna velikosti okna** — responzivní rozložení se přizpůsobuje rozměrům okna
- **Systémová lišta** — zavření okna ho minimalizuje do systémové lišty, takže síť mesh běží na pozadí, pokud lze na ikonu v liště kliknout a okno tak vrátit. Na Linuxu to vyžaduje desktopové prostředí s tray podle StatusNotifierItem. Kde takový tray není, zavření aplikaci ukončí
- **Nabídka lišty** — pravým tlačítkem na ikonu v liště otevřete **Zobrazit MT_SW** nebo **Ukončit**. Když je připojen uzel, nabídka ukazuje také jeho název, nepřečtené zprávy a stav baterie
- **Počet nepřečtených** — na macOS ikona v Docku ukazuje, kolik zpráv je nepřečtených
- **Další okna** — **Okno → Otevřít mapu v novém okně** otevře mapu v samostatném okně a **Otevřít v panelu** nahoře u konverzace nebo detailu uzlu udělá totéž pro danou obrazovku
- **Připnuté panely** — **Okno → Připnout panel** připne **Telemetrii**, **Sledování uzlů** nebo **Trasu** jako malé okno, které zůstane nad ostatními aplikacemi. Tlačítka nahoře vypnou **Vždy nahoře**, sníží průhlednost na 40 % a zavřou ho
- **Zapamatované rozložení** — okna a panely, které jsou otevřené při ukončení, se při dalším spuštění vrátí na své místo
- **Spánek** — počítač zůstává vzhůru během aktualizace firmwaru a během hledání v síti mesh, které je nastaveno tak, aby drželo zařízení vzhůru, a to tak dlouho, dokud je obrazovka hledání otevřená
- **Interakce myší** — stavy při najetí kurzorem a běžná desktopová navigace

### Předvolby oznámení

Desktopová aplikace nabízí přepínače v aplikaci, kterými řídíte, která oznámení se zobrazují. Najdete je v sekci **Oznámení aplikace** na obrazovce Nastavení: **Oznámení přímých zpráv**, **Oznámení nových uzlů**, **Oznámení nízké baterie**, **Oznámení reakcí**, **Oznámení bodů zájmu**, **Hlídač uzlu (uzel mlčí)**, **Oznámení alarmů** (zprávy se zvonkem), **Hlášení z rádia** a **Oznámení o aktualizacích**.

Ve Windows a macOS jsou oznámení o zprávách seskupena, každá konverzace má svou skupinu.

## Prohlížeč dokumentace

Desktopová aplikace obsahuje vestavěný prohlížeč dokumentace, který umožňuje rychlý přístup k nápovědě bez opuštění aplikace.

![Prohlížeč dokumentace s obsahem](../../assets/screenshots/docs-browser_toc.png)

Prohlížeč hledá v názvech stránek a klíčových slovech napříč veškerou dokumentací:

![Hledání v prohlížeči dokumentace](../../assets/screenshots/docs-browser_search.png)

Jednotlivé stránky dokumentace se zobrazují s plným formátováním:

![Stránka dokumentace](../../assets/screenshots/docs-browser_page.png)

## Sestavení ze zdrojů

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Požadavky:
- Nic není potřeba instalovat pro JDK: obálka `./kotlin` stáhne Kotlin Toolchain a zajistí vlastní JDK
- Pro sestavení jen pro počítač není potřeba Android SDK

## Známá omezení

- Stahování offline podkladových map a místní archivy `.mbtiles` na počítači nejsou k dispozici. Offline terén ano — viz [Mapa a body zájmu](map-and-waypoints).
- Import vrstev `.kml`/`.kmz`/GeoJSON funguje — viz
  [Mapa a body zájmu](map-and-waypoints#vrstvy-mapy). Vlastní síťové zdroje dlaždic fungují
  také — viz [Mapa a body zájmu](map-and-waypoints#přidání-vlastního-zdroje-dlaždic)
- Postup údržby přes USB — výmaz továrního nastavení a aktualizace bootloaderu pro nRF52/RP2040 — je jen na Androidu
  a desktopová aplikace ho nenabízí. Použijte místo něj [Web Flasher](https://flasher.meshtastic.org)
- Některé funkce specifické pro Android (widgety, konkrétní kanály oznámení) nejsou dostupné
- Výkon na slabším hardwaru s Compose Desktop může kolísat. Aplikace může pro svou haldu použít až 90 % operační paměti počítače (model asistenta a mapy potřebují místo); JVM si bere jen to, co skutečně použije
- Vázání BLE není na počítači podporováno (párování funguje bez vázání)

## Pokud se aplikace nespustí

Každé spuštění zapíše nový soubor `startup.log` do datové složky MT_SW (té, kde aplikace uchovává svá data). Uvádí verzi aplikace, operační systém a kroky spuštění, kterých aplikace dosáhla. Pokud chyba aplikaci zastaví, zpráva uvede příčinu a soubor.

Připojte `startup.log` ke svému hlášení v [seznamu problémů](https://github.com/MT-SW/MT_SW_APP/issues). Zkopírujte si ho, než aplikaci znovu spustíte, protože další spuštění ho nahradí.

## Související témata

- [Připojení](connections) — přehled způsobů připojení
- [Aktualizace firmwaru](firmware) — aktualizace přes USB, BLE a Wi-Fi fungují stejně jako na Androidu
- [Mapa a body zájmu](map-and-waypoints) — podkladové mapy, vrstvy, vlastní zdroje dlaždic a to, co desktopová mapa nedělá
