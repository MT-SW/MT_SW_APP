---
title: Aplikacija za računalo
parent: Korisnički priručnik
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

# Aplikacija za računalo

Ova stranica opisuje instaliranje aplikacije MT_SW za računalo, povezivanje čvora i u čemu se razlikuje od Androida. Aplikacija za računalo dijeli svoju osnovnu bazu koda s Androidom putem Kotlin Multiplatform, pa većina funkcija radi jednako na Linuxu, macOS-u i Windowsu.

## Instalacija

### Linux

- Preuzmite paket `.deb`, `.rpm` ili `.AppImage` sa [stranice izdanja](https://github.com/meshtastic/Meshtastic-Android/releases). Svaki dolazi u verziji x86_64 i arm64 (aarch64).
- `.deb` preporučuje paket `fonts-noto-color-emoji`. Emoji se crtaju iz sustavnih fontova, pa na minimalnoj radnoj površini bez fonta za emoji u boji, kao što je Raspberry Pi OS, instalirajte ga, inače se emoji prikazuju kao kvadratići. Također preporučuje `libnotify4`, koji trebaju obavijesti na radnoj površini. `.rpm` i `.AppImage` nemaju te preporuke.
- Ili instalirajte preko Flathuba: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Ili izgradite iz izvornog koda pomoću `./kotlin run -m desktopApp`

### macOS

- Preuzmite paket `.dmg` sa [stranice izdanja](https://github.com/meshtastic/Meshtastic-Android/releases). Izgrađen je samo za Apple silicon.
- Ili izgradite iz izvornog koda

### Windows

- Preuzmite instalater `.msi` ili `.exe` sa [stranice izdanja](https://github.com/meshtastic/Meshtastic-Android/releases). Oba su verzije x64.
- Ili izgradite iz izvornog koda

## Povezivanje čvora

Sva tri načina veze nalaze se na kartici **Poveži**, kao i na Androidu. Odaberite jedan pomoću izbornika načina veze. Potpuni opis pogledajte u [Vezama](connections).

### USB serijska veza (glavna)

Najpouzdaniji način veze na računalu:

Spojite čvor USB-om, u izborniku načina veze odaberite **USB** i kliknite serijski priključak čvora na popisu. Popis se sam osvježava kad se priključci pojave i nestanu.

### TCP/IP

Za čvorove spojene na mrežu odaberite **Mreža** u izborniku načina veze, zatim:

1. Uključite **Traži mrežne uređaje** i kliknite čvor koji skeniranje pronađe, ili
2. Kliknite **Dodaj uređaj ručno…** i upišite IP adresu ili ime računala čvora te port (zadano: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy na računalu podržan je putem biblioteke [Kable](https://github.com/JuulLabs/kable):

1. Provjerite ima li vaš sustav Bluetooth adapter, pa u izborniku načina veze odaberite **Bluetooth**.
2. Kliknite **Traži Bluetooth uređaje**, zatim odaberite svoj čvor s popisa.

## Istovjetnost funkcija

| Funkcija | Android | Računalo | Napomene |
|---------|---------|---------|-------|
| Poruke | ✓ | ✓ | Potpuna istovjetnost |
| Popis čvorova | ✓ | ✓ | Potpuna istovjetnost |
| Karta | ✓ | ✓ | Interaktivna MapLibre karta, s izbornicima osnovne karte i slojeva te prilagođenim izvorima pločica. Može se preuzeti izvanmrežni teren (sjenčanje reljefa i izohipse), ali se ne mogu preuzeti izvanmrežni paketi osnovne karte ni lokalni `.mbtiles` arhivi |
| Slojevi karte (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Ista spremište slojeva i list kao na Androidu; uvezene datoteke crtaju se na karti računala |
| Planer lokacija | ✓ | ✓ | Procjenu pokrivanja računa aplikacija i dodaje je na kartu kao sloj, kao na Androidu |
| Postavke | ✓ | ✓ | Potpuna istovjetnost |
| Bluetooth (BLE) | ✓ | ✓ | Putem Kablea na računalu |
| Ažuriranje firmvera | ✓ | ✓ | Ažuriranje u aplikaciji preko USB-a, BLE-a i Wi-Fi-ja (ESP32) radi jednako kao na Androidu. Tijek održavanja preko USB-a — tvorničko brisanje nRF52/RP2040 i nadogradnja bootloadera — samo je na Androidu |
| Obavijesti | ✓ | ✓ | Izvorne obavijesti operativnog sustava |
| Widgeti | ✓ | ✗ | Samo Android |
| AI asistent (Chirpy) | ✓* | ✗ | Samo Android verzija s Google uslugama |
| Funkcije aplikacije (sustavna AI) | ✓† | ✗ | Samo Android verzija s Google uslugama |

*Chirpy AI zahtijeva Android 14+ na verzijama s Google uslugama i podržanim hardverom.

†Funkcije aplikacije izlažu radnje aplikacije sustavnoj AI na Androidu u verzijama s Google uslugama. Pogledajte [Funkcije aplikacije](app-functions).

## Razlike u sučelju

Aplikacija za računalo koristi isto Compose Multiplatform sučelje, prilagođeno većim zaslonima i upravljanju mišem i tipkovnicom.

### Tipkovnički prečaci

Prečaci koriste **⌘** (Command) na macOS-u i **Ctrl** na Windowsu i Linuxu. (Tipka Super / Windows nije dodijeljena.)

| Prečac | Radnja |
|----------|--------|
| **⌘/Ctrl+Q** | Zatvori aplikaciju |
| **⌘/Ctrl+,** | Otvori Postavke |
| **⌘/Ctrl+1** | Prebaci na karticu Poruke |
| **⌘/Ctrl+2** | Prebaci na karticu Čvorovi |
| **⌘/Ctrl+3** | Prebaci na karticu Karta |
| **⌘/Ctrl+4** | Prebaci na karticu Poveži |
| **⌘/Ctrl+/** | Otvori O aplikaciji |

### Prozor i sistemska traka

- **Promjena veličine prozora** — prilagodljiv raspored prilagođava se dimenzijama prozora
- **Sistemska traka** — zatvaranje prozora smanjuje ga na sistemsku traku za rad mesh mreže u pozadini, pod uvjetom da se ikona u traci može kliknuti za vraćanje prozora. Na Linuxu je potrebno radno okruženje sa StatusNotifierItem trakom. Gdje takve trake nema, zatvaranje umjesto toga zatvara aplikaciju
- **Izbornik trake** — desnim klikom na ikonu u traci dobijete **Prikaži MT_SW** ili **Zatvori**. Dok je čvor povezan, izbornik također prikazuje njegovo ime, nepročitane poruke i razinu baterije
- **Broj nepročitanih** — na macOS-u ikona u Docku pokazuje koliko je poruka nepročitano
- **Dodatni prozori** — **Prozor → Otvori kartu u novom prozoru** otvara kartu u vlastitom prozoru, a **Otvori u panelu** na vrhu razgovora ili detalja čvora radi isto za taj zaslon
- **Prikvačene ploče** — **Prozor → Prikvači ploču** prikvačuje **Telemetriju**, **Praćenje čvora** ili **Praćenje rute** kao mali prozor koji ostaje iznad drugih aplikacija. Gumbi na njegovom vrhu isključuju **Uvijek na vrhu**, smanjuju prozirnost na 40% i zatvaraju ga
- **Zapamćen raspored** — prozori i ploče koji su otvoreni kad izađete vraćaju se na svoja mjesta pri sljedećem pokretanju
- **Spavanje** — računalo ostaje budno tijekom ažuriranja firmvera i tijekom skeniranja otkrivanja mesh mreže koje je postavljeno da drži uređaj budnim, dok god je zaslon skeniranja otvoren
- **Interakcija mišem** — stanja lebdenja i standardna navigacija za računalo

### Postavke obavijesti

Aplikacija za računalo ima prekidače u aplikaciji za upravljanje time koje obavijesti se prikazuju. Nalaze se u odjeljku **Obavijesti aplikacije** na zaslonu Postavke: **Obavijesti o izravnim porukama**, **Obavijesti o novim čvorovima**, **Obavijesti o niskoj bateriji**, **Obavijesti o reakcijama**, **Obavijesti o točkama**, **Nadzor čvora (čvor je tih)**, **Obavijesti o alarmu** (poruke sa zvonom), **Obavijesti s uređaja** i **Obavijesti o ažuriranju**.

U sustavima Windows i macOS obavijesti o porukama grupirane su, jedna grupa po razgovoru.

## Ugrađeni preglednik dokumentacije

Aplikacija za računalo uključuje ugrađeni preglednik dokumentacije za brzi pristup pomoći bez napuštanja aplikacije.

![Preglednik dokumentacije sa sadržajem](../../assets/screenshots/docs-browser_toc.png)

Preglednik pretražuje nazive stranica i ključne riječi kroz svu dokumentaciju:

![Pretraga preglednika dokumentacije](../../assets/screenshots/docs-browser_search.png)

Pojedine stranice dokumentacije prikazuju se s punim oblikovanjem:

![Stranica dokumentacije](../../assets/screenshots/docs-browser_page.png)

## Izgradnja iz izvornog koda

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Zahtjevi:
- Za JDK ništa ne instalirate: omotač `./kotlin` preuzima Kotlin Toolchain i sam priprema svoj JDK
- Za izgradnje samo za računalo nije potreban Android SDK

## Poznata ograničenja

- Preuzimanje izvanmrežnih paketa osnovne karte i lokalni `.mbtiles` arhivi nisu dostupni na računalu. Izvanmrežni teren jest — pogledajte [Karta i točke](map-and-waypoints).
- Uvoz `.kml`/`.kmz`/GeoJSON slojeva radi — pogledajte
  [Karta i točke](map-and-waypoints#slojevi-karte). Prilagođeni mrežni izvori pločica također rade —
  pogledajte [Karta i točke](map-and-waypoints#dodavanje-vlastitog-izvora-pločica)
- Tijek održavanja preko USB-a — tvorničko brisanje nRF52/RP2040 i nadogradnja bootloadera — samo je na Androidu, a
  aplikacija za računalo ga ne nudi. Umjesto toga koristite [Web Flasher](https://flasher.meshtastic.org)
- Neke funkcije specifične za Android (widgeti, određeni kanali obavijesti) nisu dostupne
- Performanse mogu varirati na slabijem hardveru koji pokreće Compose Desktop. Aplikacija može koristiti do 90% RAM-a računala za svoju memoriju (model asistenta i karte trebaju prostor); JVM uzima samo ono što stvarno koristi
- BLE uparivanje (bonding) nije podržano na računalu (uparivanje radi bez njega)

## Ako se aplikacija ne pokrene

Svako pokretanje zapisuje novi `startup.log` u mapu podataka MT_SW-a (onu u kojoj aplikacija čuva svoje podatke). Sadrži verziju aplikacije, operacijski sustav i korake pokretanja koje je aplikacija dosegla. Ako pogreška zaustavi aplikaciju, poruka navodi uzrok i datoteku.

Priložite `startup.log` svojoj prijavi na [popisu problema](https://github.com/MT-SW/MT_SW_APP/issues). Kopirajte ga prije ponovnog pokretanja aplikacije, jer će ga sljedeće pokretanje zamijeniti.

## Srodne teme

- [Veze](connections) — pregled načina veze
- [Ažuriranje firmvera](firmware) — ažuriranje u aplikaciji preko USB-a, BLE-a i Wi-Fi-ja radi jednako kao na Androidu
- [Karta i točke](map-and-waypoints) — osnovne karte, slojevi, prilagođeni izvori pločica i ono što karta na računalu ne radi
