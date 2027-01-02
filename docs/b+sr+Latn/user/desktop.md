---
title: Aplikacija za računar
parent: Uputstvo za korisnika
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

# Aplikacija za računar

Ova stranica opisuje instalaciju MT_SW aplikacije za računar, povezivanje čvora i to po čemu se razlikuje od Android-a. Aplikacija za računar deli osnovni kod sa Android-om preko Kotlin Multiplatform-a, pa većina funkcija radi jednako na Linux-u, macOS-u i Windows-u.

## Instalacija

### Linux

- Preuzmite `.deb`, `.rpm` ili `.AppImage` paket sa [stranice izdanja](https://github.com/meshtastic/Meshtastic-Android/releases). Svaki dolazi kao x86_64 i arm64 (aarch64) verzija.
- `.deb` preporučuje paket `fonts-noto-color-emoji`. Emodžiji se crtaju sistemskim fontovima, pa na minimalnoj radnoj površini bez fonta za boje, kao što je Raspberry Pi OS, instalirajte ga ili će emodžiji biti prikazani kao kvadrati. Preporučuje i `libnotify4`, koji su potrebni obaveštenjima na radnoj površini. `.rpm` i `.AppImage` nemaju te preporuke.
- Ili instalirajte preko Flathub-a: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Ili napravite iz izvornog koda pomoću `./kotlin run -m desktopApp`

### macOS

- Preuzmite `.dmg` paket sa [stranice izdanja](https://github.com/meshtastic/Meshtastic-Android/releases). Napravljen je samo za Apple silicon.
- Ili napravite iz izvornog koda

### Windows

- Preuzmite `.msi` ili `.exe` instalater sa [stranice izdanja](https://github.com/meshtastic/Meshtastic-Android/releases). Oba su x64 verzije.
- Ili napravite iz izvornog koda

## Povezivanje vašeg čvora

Sva tri prenosa nalaze se na kartici **Poveži**, isto kao na Android-u. Jedan izaberite biračem prenosa. Za ceo postupak pogledajte [Povezivanje](connections).

### USB Serial (glavni)

Najpouzdaniji način povezivanja na računaru:

Povežite čvor preko USB-a, izaberite **USB** u biraču prenosa i kliknite na serial port čvora na spisku. Spisak se sam osvežava kada se portovi pojavljuju i nestaju.

### TCP/IP

Za čvorove povezane na mrežu izaberite **Mreža** u biraču prenosa, pa ili:

1. Uključite **Traži mrežne uređaje** i kliknite na čvor koji traženje pronađe, ili
2. Kliknite **Dodaj uređaj ručno…** i unesite IP adresu ili naziv domaćina čvora i port (podrazumevano: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy se na računaru podržava preko biblioteke [Kable](https://github.com/JuulLabs/kable):

1. Uverite se da sistem ima Bluetooth adapter i izaberite **Bluetooth** u biraču prenosa.
2. Kliknite **Traži Bluetooth uređaje**, pa izaberite svoj čvor sa spiska.

## Jednakost funkcija

| Funkcija | Android | Računar | Napomene |
|---------|---------|---------|-------|
| Dopisivanje | ✓ | ✓ | Potpuna jednakost |
| Spisak čvorova | ✓ | ✓ | Potpuna jednakost |
| Mapa | ✓ | ✓ | Interaktivna MapLibre mapa, sa biračima osnovne mape i preklapanja i prilagođenim izvorima pločica. Van mreže se može preuzeti teren (senčenje i izohipse), ali paketi osnovne mape van mreže i lokalne `.mbtiles` arhive ne mogu |
| Slojevi mape (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Isto spremište slojeva i list kao na Android-u; uvezene datoteke se iscrtavaju na mapi računara |
| Planer lokacije | ✓ | ✓ | Izračunava procenu pokrivenosti u aplikaciji i dodaje je na mapu kao sloj, kao na Android-u |
| Podešavanja | ✓ | ✓ | Potpuna jednakost |
| Bluetooth (BLE) | ✓ | ✓ | Preko Kable-a na računaru |
| Ažuriranje firmvera | ✓ | ✓ | Ažuriranje u aplikaciji preko USB-a, BLE-a i Wi-Fi-ja (ESP32) radi isto kao na Android-u. USB tok održavanja — fabričko brisanje nRF52/RP2040 i ažuriranje pokretača — je samo na Android-u |
| Obaveštenja | ✓ | ✓ | Izvorna obaveštenja operativnog sistema |
| Vidžeti | ✓ | ✗ | Samo Android |
| AI asistent (Chirpy) | ✓* | ✗ | Samo Android Google verzija |
| Funkcije aplikacije (sistemski AI) | ✓† | ✗ | Samo Android Google verzija |

*Chirpy AI zahteva Android 14+ na Google verzijama sa podržanim hardverom.

†Funkcije aplikacije pokazuju radnje aplikacije sistemskom AI na Android Google verzijama. Pogledajte [Funkcije aplikacije](app-functions).

## Razlike u korisničkom interfejsu

Aplikacija za računar koristi isti Compose Multiplatform interfejs kao i Android, prilagođen većim ekranima i radu mišem.

### Prečice na tastaturi

Prečice koriste **⌘** (Command) na macOS-u i **Ctrl** na Windows-u i Linux-u. (Taster Super / Windows nije dodeljen.)

| Prečica | Radnja |
|----------|--------|
| **⌘/Ctrl+Q** | Zatvara aplikaciju |
| **⌘/Ctrl+,** | Otvara Podešavanja |
| **⌘/Ctrl+1** | Prelazi na karticu Poruke |
| **⌘/Ctrl+2** | Prelazi na karticu Čvorovi |
| **⌘/Ctrl+3** | Prelazi na karticu Mapa |
| **⌘/Ctrl+4** | Prelazi na karticu Poveži |
| **⌘/Ctrl+/** | Otvara O aplikaciji |

### Prozor i sistemska paleta

- **Promena veličine prozora** — raspored koji se prilagođava menja se sa dimenzijama prozora
- **Sistemska paleta** — zatvaranje prozora ga smanjuje u sistemsku paletu za rad mreže u pozadini, pod uslovom da se ikonica u paleti može kliknuti da bi se prozor vratio. Na Linux-u je za to potrebno radno okruženje sa StatusNotifierItem paletom. Gde takve palete nema, zatvaranje umesto toga gasi aplikaciju
- **Meni palete** — kliknite desnim tasterom na ikonicu palete za **Prikaži MT_SW** ili **Zatvori**. Dok je čvor povezan, meni takođe prikazuje njegov naziv, nepročitane poruke i nivo baterije
- **Broj nepročitanih** — na macOS-u ikonica u Dock-u pokazuje koliko poruka nije pročitano
- **Još prozora** — **Prozor → Otvori mapu u novom prozoru** otvara mapu u sopstvenom prozoru, a **Otvori u panelu** na vrhu razgovora ili detalja čvora čini isto za taj ekran
- **Zakačene table** — **Prozor → Zakači tablu** zakači **Telemetriju**, **Praćenje čvora** ili **Praćenje rute** kao mali prozor koji ostaje iznad drugih aplikacija. Dugmad na njegovom vrhu isključuju **Uvek iznad**, smanjuju providnost na 40% i zatvaraju ga
- **Zapamćen raspored** — prozori i table koji su otvoreni kad zatvorite aplikaciju vraćaju se na svoje mesto pri sledećem pokretanju
- **Spavanje** — računar ostaje budan tokom ažuriranja firmvera i tokom skeniranja otkrivanja mreže koje je podešeno da drži uređaj budnim, dok god je ekran skeniranja otvoren
- **Interakcija mišem** — stanja pri zadržavanju pokazivača i standardna navigacija za računar

### Podešavanja obaveštenja

Aplikacija za računar ima prekidače u aplikaciji za to koja obaveštenja se prikazuju. Nalaze se u odeljku **Obaveštenja aplikacije** na ekranu Podešavanja: **Obaveštenja o direktnim porukama**, **Obaveštenja o novim čvorovima**, **Obaveštenja o slaboj bateriji**, **Obaveštenja o reakcijama**, **Obaveštenja o tačkama puta**, **Nadzor čvora (čvor je tih)**, **Obaveštenja o upozorenjima** (poruke sa zvonikom), **Napomene sa uređaja** i **Obaveštenja o ažuriranju**.

Na sistemima Windows i macOS obaveštenja o porukama su grupisana, po jedna grupa za svaki razgovor.

## Ugrađeni pregledač dokumentacije

Aplikacija za računar uključuje ugrađeni pregledač dokumentacije za brz pristup sadržaju pomoći bez napuštanja aplikacije.

![Pregledač dokumentacije sa sadržajem](../../assets/screenshots/docs-browser_toc.png)

Pregledač pretražuje naslove stranica i ključne reči kroz svu dokumentaciju:

![Pretraga u pregledaču dokumentacije](../../assets/screenshots/docs-browser_search.png)

Pojedinačne stranice dokumentacije prikazuju se sa punim oblikovanjem:

![Stranica dokumentacije](../../assets/screenshots/docs-browser_page.png)

## Pravljenje iz izvornog koda

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Zahtevi:
- Ništa za instaliranje za JDK: omotač `./kotlin` preuzima Kotlin Toolchain i sam nabavlja svoj JDK
- Nije potreban Android SDK za izgradnje samo za računar

## Poznate ograničenja

- Van mreže preuzimanja osnovne mape i lokalne `.mbtiles` arhive nisu dostupni na računaru. Teren van mreže jeste — vidite [Mapa i tačke puta](map-and-waypoints).
- Uvoz `.kml`/`.kmz`/GeoJSON slojeva radi — vidite
  [Mapa i tačke puta](map-and-waypoints#slojevi-mape). Prilagođeni mrežni izvori pločica takođe
  rade — vidite [Mapa i tačke puta](map-and-waypoints#dodavanje-sopstvenog-izvora-pločica)
- USB tok održavanja — fabričko brisanje nRF52/RP2040 i ažuriranje pokretača — je samo na Android-u, a
  aplikacija za računar ga ne nudi. Umesto toga koristite [veb Flasher](https://flasher.meshtastic.org)
- Neke funkcije specifične za Android (vidžeti, određeni kanali obaveštenja) nisu dostupne
- Performanse mogu varirati na slabom hardveru sa Compose Desktop-om. Aplikacija može koristiti do 90% RAM-a mašine za svoju memoriju (model asistenta i mape treba da imaju prostora); JVM uzima samo ono što stvarno koristi
- BLE vezivanje nije podržano na računaru (uparivanje radi bez vezivanja)

## Ako aplikacija ne počinje

Svako pokretanje piše novi `startup.log` u fascikli podataka MT_SW (u kojoj aplikacija čuva svoje podatke). On navodi verziju aplikacije, operativni sistem i korake pokretanja koje je aplikacija stigla da izvrši. Ako greška zaustavi aplikaciju, poruka navodi uzrok i fajl.

Priložite `startup.log` uz svoj izveštaj na [pratiocu problema](https://github.com/MT-SW/MT_SW_APP/issues). Kopirajte ga pre nego što ponovo pokrenete aplikaciju, jer sledeće pokretanje ga zamenjuje.

## Povezane teme

- [Povezivanje](connections) — pregled načina povezivanja
- [Ažuriranja firmvera](firmware) — ažuriranje preko USB-a, BLE-a i Wi-Fi-ja u aplikaciji radi isto kao na Android-u
- [Mapa i tačke puta](map-and-waypoints) — osnovne mape, slojevi, prilagođeni izvori pločica i ono što mapa na računaru ne radi
