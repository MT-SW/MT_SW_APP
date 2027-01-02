---
title: Asztali alkalmazás
parent: Felhasználói útmutató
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

# Asztali alkalmazás

Ez a lap az MT_SW asztali alkalmazás telepítését, egy csomópont csatlakoztatását és azt írja le, miben tér el az Androidtól. Az asztali alkalmazás az alapkódját a Kotlin Multiplatformon keresztül osztja meg az Androiddal, így a legtöbb funkció Linuxon, macOS-en és Windowsban ugyanúgy működik.

## Telepítés

### Linux

- Töltsd le a `.deb`, `.rpm` vagy `.AppImage` csomagot a [kiadások oldaláról](https://github.com/meshtastic/Meshtastic-Android/releases). Mindegyik x86_64 és arm64 (aarch64) változatban érhető el.
- A `.deb` a `fonts-noto-color-emoji` csomagot ajánlja. Az emodzsikat a rendszer betűkészletei rajzolják ki, ezért minimális asztalon, színes emodzsi-betűkészlet nélkül, például Raspberry Pi OS-en telepítse, különben az emodzsik dobozokként jelennek meg. Ajánlja a `libnotify4` csomagot is, amelyre az asztali értesítések szükségesek. A `.rpm` és az `.AppImage` nem tartalmaz ilyen ajánlásokat.
- Vagy telepítsd a Flathubról: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Vagy építsd forrásból a `./kotlin run -m desktopApp` paranccsal

### macOS

- Töltsd le a `.dmg` csomagot a [kiadások oldaláról](https://github.com/meshtastic/Meshtastic-Android/releases). Csak Apple szilíciumra készült.
- Vagy építsd forrásból

### Windows

- Töltsd le a `.msi` vagy `.exe` telepítőt a [kiadások oldaláról](https://github.com/meshtastic/Meshtastic-Android/releases). Mindkettő x64 változat.
- Vagy építsd forrásból

## A csomópontod csatlakoztatása

Mindhárom átviteli mód a **Csatlakozás** lapon található, ugyanúgy, mint Androidon. Az átviteli választóval válassz egyet. A teljes útmutatóért lásd: [Kapcsolatok](connections).

### USB soros (elsődleges)

A legmegbízhatóbb kapcsolódási mód asztali gépen:

Csatlakoztasd a csomópontodat USB-n, válaszd az **USB**-t az átviteli választóban, majd kattints a csomópont soros portjára a listában. A lista magától frissül, ahogy portok jelennek meg és tűnnek el.

### TCP/IP

Hálózatra kötött csomópontokhoz válaszd a **Hálózat**ot az átviteli választóban, majd tedd az egyiket:

1. Kapcsold be a **Hálózati eszközök keresése** opciót, és kattints a keresés által talált csomópontra, vagy
2. Kattints az **Eszköz kézi hozzáadása…** gombra, és add meg a csomópont IP-címét vagy hosztnevét és portját (alapértelmezett: `4403`).

### Bluetooth (BLE)

A Bluetooth Low Energy asztali gépen a [Kable](https://github.com/JuulLabs/kable) könyvtárral támogatott:

1. Győződj meg róla, hogy a rendszerben van Bluetooth-adapter, és válaszd a **Bluetooth**-t az átviteli választóban.
2. Kattints a **Bluetooth-eszközök keresése** gombra, majd válaszd ki a csomópontodat a listából.

## Funkciók egyezése

| Funkció | Android | Asztali | Megjegyzések |
|---------|---------|---------|-------|
| Üzenetküldés | ✓ | ✓ | Teljes egyezés |
| Csomópontlista | ✓ | ✓ | Teljes egyezés |
| Térkép | ✓ | ✓ | Interaktív MapLibre-térkép, alaptérkép- és átfedésválasztóval, valamint egyéni csempeforrásokkal. Az offline terep (domborzati árnyékolás és szintvonalak) letölthető; offline alaptérkép-csomagok és helyi `.mbtiles` archívumok nem |
| Térképrétegek (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Ugyanaz a rétegtár és lap, mint Androidon; az importált fájlok az asztali térképen is megjelennek |
| Site Planner | ✓ | ✓ | A lefedettség-becslést az alkalmazás számolja ki, és rétegként a térképre teszi, mint Androidon |
| Beállítások | ✓ | ✓ | Teljes egyezés |
| Bluetooth (BLE) | ✓ | ✓ | Asztali gépen a Kable-lel |
| Firmware-frissítés | ✓ | ✓ | Az alkalmazáson belüli USB-, BLE- és Wi-Fi- (ESP32) frissítés ugyanúgy működik, mint Androidon. Az USB-karbantartási folyamat — nRF52/RP2040 gyári törlés és rendszerbetöltő-frissítés — csak Androidon érhető el |
| Értesítések | ✓ | ✓ | Natív operációs rendszer-értesítések |
| Widgetek | ✓ | ✗ | Csak Androidon |
| MI-asszisztens (Chirpy) | ✓* | ✗ | Csak Google-változatú Androidon |
| Alkalmazásfunkciók (rendszer-MI) | ✓† | ✗ | Csak Google-változatú Androidon |

*A Chirpy MI-hez Android 14 vagy újabb kell a Google-változatú buildeken, támogatott hardveren.

†Az alkalmazásfunkciók alkalmazásműveleteket tesznek elérhetővé az Android rendszer-MI-jének a Google-változatú buildeken. Lásd: [Alkalmazásfunkciók](app-functions).

## Felületi különbségek

Az asztali alkalmazás ugyanazt a Compose Multiplatform felületet használja, nagyobb képernyőkre és asztali kezelésre igazítva.

### Billentyűparancsok

A parancsok macOS-en a **⌘** (Command) billentyűt, Windowson és Linuxon a **Ctrl** billentyűt használják. (A Super / Windows billentyű nincs hozzárendelve.)

| Billentyűparancs | Művelet |
|----------|--------|
| **⌘/Ctrl+Q** | Kilépés az alkalmazásból |
| **⌘/Ctrl+,** | Beállítások megnyitása |
| **⌘/Ctrl+1** | Váltás az Üzenetek lapra |
| **⌘/Ctrl+2** | Váltás a Csomópontok lapra |
| **⌘/Ctrl+3** | Váltás a Térkép lapra |
| **⌘/Ctrl+4** | Váltás a Csatlakozás lapra |
| **⌘/Ctrl+/** | Névjegy megnyitása |

### Ablak és rendszertálca

- **Ablakméretezés** — az alkalmazkodó elrendezés követi az ablak méretét
- **Rendszertálca** — az ablak bezárása a rendszertálcára kicsinyíti, hogy a háló a háttérben működjön, feltéve, hogy a tálcaikonra kattintva vissza lehet hozni az ablakot. Linuxon ehhez olyan asztali környezet kell, amelynek van StatusNotifierItem tálcája. Ahol nincs ilyen tálca, a bezárás kilépteti az alkalmazást
- **Tálcamenü** — jobb gombbal kattints a tálcaikonra: **MT_SW megjelenítése** vagy **Kilépés**. Amíg csomópont csatlakozik, a menü a nevét, az olvasatlan üzeneteket és az akkumulátorszintet is mutatja
- **Olvasatlan-szám** — macOS-en a Dock-ikon mutatja, hány üzenet olvasatlan
- **További ablakok** — az **Ablak → Térkép megnyitása új ablakban** a térképet saját ablakában nyitja meg, a beszélgetés vagy egy csomópont részletei tetején lévő **Megnyitás panelben** pedig ugyanezt teszi az adott képernyőre
- **Rögzített táblák** — az **Ablak → Tábla rögzítése** a **Telemetria**, a **Csomópont-követő** vagy az **Útvonalkövetés** táblát kis ablakként rögzíti, amely más alkalmazások fölött marad. Az ablak tetején lévő gombok kikapcsolják a **Mindig felül** beállítást, az átlátszatlanságot 40%-ra csökkentik, és bezárják
- **Megjegyzett elrendezés** — a kilépéskor nyitva lévő ablakok és táblák a következő indításkor ugyanott jelennek meg, ahol voltak
- **Alvás** — a számítógép ébren marad firmware-frissítés közben, és egy hálózati felderítő keresés alatt is, ha az úgy van beállítva, hogy ébren tartsa az eszközt, amíg a keresési képernyő nyitva van
- **Egérkezelés** — kurzorra reagáló állapotok és szokásos asztali navigáció

### Értesítési beállítások

Az asztali alkalmazás alkalmazáson belüli kapcsolókat ad, amelyekkel szabályozhatod, mely értesítések jelenjenek meg. Az **Alkalmazás-értesítések** részben találod a Beállítások képernyőn: **Közvetlen üzenet értesítések**, **Új csomópont értesítések**, **Alacsony akkumulátor-értesítések**, **Reakció-értesítések**, **Útpont-értesítések**, **Csomópont-őrző (egy csomópont néma)**, **Riasztás-értesítések** (a harangos üzenetek), **Értesítések az eszköztől** és **Frissítés-értesítések**.

Windowson és macOS-en az üzenetértesítések beszélgetésenként csoportosulnak.

## Beépített dokumentációböngésző

Az asztali alkalmazás beépített dokumentációböngészőt tartalmaz, hogy a súgótartalmat az alkalmazás elhagyása nélkül érd el.

![Dokumentációböngésző tartalomjegyzékkel](../../assets/screenshots/docs-browser_toc.png)

A böngésző az összes dokumentáció oldalcímeit és kulcsszavait keresi:

![Keresés a dokumentációböngészőben](../../assets/screenshots/docs-browser_search.png)

Az egyes dokumentációs oldalak teljes formázással jelennek meg:

![Egy dokumentációs oldal](../../assets/screenshots/docs-browser_page.png)

## Építés forrásból

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Követelmények:
- A JDK-hoz nem kell semmit telepíteni: a `./kotlin` burkoló letölti a Kotlin Toolchaint, és saját JDK-t biztosít
- Csak asztali buildhez nincs szükség Android SDK-ra

## Ismert korlátok

- Az offline alaptérkép-letöltések és a helyi `.mbtiles` archívumok nem érhetők el asztali gépen. Az offline terep igen — lásd: [Térkép és útpontok](map-and-waypoints).
- A `.kml`/`.kmz`/GeoJSON rétegimport működik — lásd
  [Térkép és útpontok](map-and-waypoints#térképrétegek). Az egyéni hálózati csempeforrások is működnek — lásd
  [Térkép és útpontok](map-and-waypoints#saját-csempeforrás-hozzáadása)
- Az USB-karbantartási folyamat — nRF52/RP2040 gyári törlés és rendszerbetöltő-frissítés — csak Androidon érhető el, az asztali alkalmazás nem kínálja. Helyette használd a [webes flasher](https://flasher.meshtastic.org) eszközt
- Néhány Android-specifikus funkció (widgetek, bizonyos értesítési csatornák) nem érhető el
- A teljesítmény gyengébb hardveren eltérő lehet a Compose Desktopon. Az alkalmazás a gép RAM-jának akár 90%-át használhatja a memóriahalmához (az asszisztens modelljének és a térképeknek hely kell); a JVM csak azt veszi igénybe, amit ténylegesen használ
- A BLE-kötés (bonding) nem támogatott asztali gépen (a párosítás kötés nélkül működik)

## Ha az alkalmazás nem indul el

Minden indításkor új `startup.log` fájl íródik az MT_SW adatmappájába (abba, ahol az alkalmazás az adatait tárolja). Tartalmazza az alkalmazás verzióját, az operációs rendszert és az indítási lépéseket, amelyeket az alkalmazás elért. Ha egy hiba leállítja az alkalmazást, egy üzenet megnevezi az okot és a fájlt.

Csatolja a `startup.log` fájlt a [hibakövetőben](https://github.com/MT-SW/MT_SW_APP/issues) küldött jelentéséhez. Másolja ki, mielőtt újraindítja az alkalmazást, mert a következő indítás felülírja.

## Kapcsolódó témák

- [Kapcsolatok](connections) — a kapcsolódási módok áttekintése
- [Firmware-frissítések](firmware) — az alkalmazáson belüli USB-, BLE- és Wi-Fi-frissítés ugyanúgy működik, mint Androidon
- [Térkép és útpontok](map-and-waypoints) — alaptérképek, rétegek, egyéni csempeforrások, és az, amit az asztali térkép nem tud
