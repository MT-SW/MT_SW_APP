---
title: Namizna aplikacija
parent: Uporabniški priročnik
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

# Namizna aplikacija

Ta stran opisuje namestitev namizne aplikacije MT_SW, povezavo vozlišča in razlike od Androida. Namizna aplikacija deli osnovno kodo z Androidom prek Kotlin Multiplatform, zato večina funkcij deluje enako v Linuxu, macOS in Windows.

## Namestitev

### Linux

- Prenesite paket `.deb`, `.rpm` ali `.AppImage` s [strani izdaj](https://github.com/meshtastic/Meshtastic-Android/releases). Vsak je na voljo v gradnji za x86_64 in za arm64 (aarch64).
- Paket `.deb` priporoča paket `fonts-noto-color-emoji`. Emoji se rišejo s sistemskimi pisavami, zato ga na minimalnem namizju brez barvne pisave za emoji, kot je Raspberry Pi OS, namestite, sicer se emoji prikažejo kot kvadratki. Priporoča tudi `libnotify4`, ki ga potrebujejo namizna obvestila. `.rpm` in `.AppImage` takšnih priporočil nimata.
- Ali namestite iz Flathuba: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Ali zgradite iz izvorne kode z ukazom `./kotlin run -m desktopApp`

### macOS

- Prenesite paket `.dmg` s [strani izdaj](https://github.com/meshtastic/Meshtastic-Android/releases). Zgrajen je samo za Apple silicon.
- Ali zgradite iz izvorne kode

### Windows

- Prenesite namestitveni program `.msi` ali `.exe` s [strani izdaj](https://github.com/meshtastic/Meshtastic-Android/releases). Oba sta gradnji za x64.
- Ali zgradite iz izvorne kode

## Povezava vašega vozlišča

Vse tri prenosne poti so na zavihku **Poveži**, enako kot na Androidu. Izberete jo z izbirnikom prenosa. Podroben potek je opisan na strani [Povezave](connections).

### USB serijski (glavni)

Najzanesljivejši način povezave na namizju:

Povežite vozlišče prek USB, v izbirniku prenosa izberite **USB** in kliknite serijska vrata vozlišča v seznamu. Seznam se sam osveži, ko se vrata pojavijo ali izginejo.

### TCP/IP

Za vozlišča, povezana prek omrežja, v izbirniku prenosa izberite **Omrežje**, nato:

1. Vklopite **Išči omrežne naprave** in kliknite vozlišče, ki ga najde iskanje, ali
2. kliknite **Ročno dodaj napravo…** in vnesite IP naslov ali ime gostitelja vozlišča ter vrata (privzeto: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy je na namizju podprt prek knjižnice [Kable](https://github.com/JuulLabs/kable):

1. Preverite, ali ima vaš sistem Bluetooth adapter, in v izbirniku prenosa izberite **Bluetooth**.
2. Kliknite **Išči Bluetooth naprave**, nato v seznamu izberite svoje vozlišče.

## Enakost funkcij

| Funkcija | Android | Namizje | Opombe |
|---------|---------|---------|-------|
| Sporočila | ✓ | ✓ | Popolna enakost |
| Seznam vozlišč | ✓ | ✓ | Popolna enakost |
| Zemljevid | ✓ | ✓ | Interaktivni zemljevid MapLibre z izbirnikoma osnovnega zemljevida in prekrivnih plasti ter z lastnimi viri ploščic. Brezpovezavni teren (senčenje reliefa in višinske črte) je mogoče prenesti; brezpovezavnih paketov osnovnih zemljevidov in lokalnih arhivov `.mbtiles` ni mogoče prenesti |
| Plasti zemljevida (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Ista shramba plasti in list kot na Androidu; uvožene datoteke se rišejo na namiznem zemljevidu |
| Načrtovalnik postaj | ✓ | ✓ | Oceno pokritosti izračuna aplikacija sama in jo kot plast doda na zemljevid, kot na Androidu |
| Nastavitve | ✓ | ✓ | Popolna enakost |
| Bluetooth (BLE) | ✓ | ✓ | Prek knjižnice Kable na namizju |
| Posodobitev vdelane programske opreme | ✓ | ✓ | Posodobitve v aplikaciji prek USB, BLE in Wi-Fi (ESP32) delujejo enako kot na Androidu. Postopek vzdrževanja prek USB — tovarniško brisanje nRF52/RP2040 in nadgradnja zagonskega nalagalnika — je samo na Androidu |
| Obvestila | ✓ | ✓ | Sistemska obvestila operacijskega sistema |
| Pripomočki | ✓ | ✗ | Samo Android |
| Pomočnik AI (Chirpy) | ✓* | ✗ | Samo Android, gradnja Google |
| Funkcije aplikacije (sistemska AI) | ✓† | ✗ | Samo Android, gradnja Google |

*Chirpy AI na gradnjah Google zahteva Android 14 ali novejši in podprto strojno opremo.

†Funkcije aplikacije izpostavijo dejanja aplikacije sistemski umetni inteligenci Androida na gradnjah Google. Glejte [Funkcije aplikacije](app-functions).

## Razlike v vmesniku

Namizna aplikacija uporablja isti vmesnik Compose Multiplatform, prilagojen večjim zaslonom in delu z miško ter tipkovnico.

### Bližnjice na tipkovnici

Bližnjice uporabljajo **⌘** (Command) na macOS in **Ctrl** na Windows in Linuxu. (Tipka Super / Windows ni dodeljena.)

| Bližnjica | Dejanje |
|----------|--------|
| **⌘/Ctrl+Q** | Zapri aplikacijo |
| **⌘/Ctrl+,** | Odpri nastavitve |
| **⌘/Ctrl+1** | Preklop na zavihek Sporočila |
| **⌘/Ctrl+2** | Preklop na zavihek Vozlišča |
| **⌘/Ctrl+3** | Preklop na zavihek Zemljevid |
| **⌘/Ctrl+4** | Preklop na zavihek Poveži |
| **⌘/Ctrl+/** | Odpri O aplikaciji |

### Okno in sistemska vrstica

- **Spreminjanje velikosti okna** — odzivna postavitev se prilagaja velikosti okna
- **Sistemska vrstica** — zapiranje okna ga skrije v sistemsko vrstico za delovanje mreže v ozadju, če je mogoče ikono v vrstici kliknuti in okno vrniti. Na Linuxu je za to potrebno namizno okolje z vrstico StatusNotifierItem. Kjer take vrstice ni, zapiranje namesto tega zapre aplikacijo
- **Meni sistemske vrstice** — z desnim klikom na ikono v vrstici izberite **Pokaži MT_SW** ali **Zapri**. Med povezavo z vozliščem meni prikaže tudi njegovo ime, neprebrana sporočila in raven baterije
- **Število neprebranih** — na macOS ikona v Doku pokaže, koliko sporočil je neprebranih
- **Več oken** — **Okno → Odpri zemljevid v novem oknu** odpre zemljevid v lastnem oknu, **Odpri v plošči** na vrhu pogovora ali podrobnosti vozlišča pa stori enako za ta zaslon
- **Pripete table** — **Okno → Pripni tablo** pripne **Telemetrijo**, **Sledilnik vozlišč** ali **Usmerjevalnik poti** kot majhno okno, ki ostane nad drugimi aplikacijami. Gumbi ob vrhu izklopijo **Vedno na vrhu**, zmanjšajo prosojnost na 40 % in tablo zaprejo
- **Zapomnjena postavitev** — okna in table, ki so odprti ob zaprtju aplikacije, se ob naslednjem zagonu vrnejo na svoje mesto
- **Spanje** — računalnik ostane buden med posodobitvijo vdelane programske opreme in med iskanjem odkrivanja mreže, nastavljenim na ohranjanje naprave budne, dokler je zaslon iskanja odprt
- **Delo z miško** — stanja ob lebdenju kazalca in običajna namizna navigacija

### Nastavitve obvestil

Namizna aplikacija ponuja preklopnike v aplikaciji, s katerimi nadzorujete, katera obvestila se prikazujejo. Najdete jih v razdelku **Obvestila aplikacije** na zaslonu Nastavitve: **Obvestila o neposrednih sporočilih**, **Obvestila o novih vozliščih**, **Obvestila o nizki bateriji**, **Obvestila o odzivih**, **Obvestila o točkah poti**, **Nadzornik vozlišča (vozlišče molči)**, **Alarmna obvestila** (sporočila z zvoncem), **Obvestila z radia** in **Obvestila o posodobitvah**.

V sistemih Windows in macOS so obvestila o sporočilih združena v skupine po pogovorih.

## Vgrajeni brskalnik dokumentacije

Namizna aplikacija vključuje vgrajen brskalnik dokumentacije za hiter dostop do pomoči, ne da bi zapustili aplikacijo.

![Brskalnik dokumentacije s kazalom](../../assets/screenshots/docs-browser_toc.png)

Brskalnik išče po naslovih strani in ključnih besedah v vsej dokumentaciji:

![Iskanje v brskalniku dokumentacije](../../assets/screenshots/docs-browser_search.png)

Posamezne strani dokumentacije so prikazane s polnim oblikovanjem:

![Stran dokumentacije](../../assets/screenshots/docs-browser_page.png)

## Gradnja iz izvorne kode

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Zahteve:
- Za JDK ni treba ničesar nameščati: ovojnica `./kotlin` prenese Kotlin Toolchain in sama pripravi svoj JDK
- Za gradnje samo za namizje Android SDK ni potreben

## Znane omejitve

- Prenosi brezpovezavnih osnovnih zemljevidov in lokalni arhivi `.mbtiles` na namizju niso na voljo. Brezpovezavni teren je na voljo — glejte [Zemljevid in točke poti](map-and-waypoints).
- Uvoz plasti `.kml`/`.kmz`/GeoJSON deluje — glejte
  [Zemljevid in točke poti](map-and-waypoints#plasti-zemljevida). Lastni omrežni viri ploščic delujejo
  prav tako — glejte [Zemljevid in točke poti](map-and-waypoints#dodajanje-lastnega-vira-ploščic)
- Postopek vzdrževanja prek USB — tovarniško brisanje nRF52/RP2040 in nadgradnja zagonskega nalagalnika — je samo na Androidu, namizna aplikacija ga ne ponuja. Namesto tega uporabite [spletni flasher](https://flasher.meshtastic.org)
- Nekatere funkcije, značilne za Android (pripomočki, posebni kanali obvestil), niso na voljo
- Zmogljivost je lahko na šibkejši strojni opremi s Compose Desktop drugačna. Aplikacija lahko za svoj heap porabi do 90 % pomnilnika RAM računalnika (model pomočnika in zemljevidi potrebujejo prostor); JVM vzame samo tisto, kar dejansko uporablja
- Povezovanje BLE z vezavo (bonding) na namizju ni podprto (seznanjanje deluje brez vezave)

## Če se aplikacija ne zažene

Ob vsakem zagonu se v podatkovno mapo MT_SW (kjer aplikacija hrani svoje podatke) zapiše nova datoteka `startup.log`. Vsebuje različico aplikacije, operacijski sistem in zagonske korake, ki jih je aplikacija dosegla. Če napaka aplikacijo ustavi, sporočilo navede vzrok in datoteko.

Datoteko `startup.log` priložite svojemu poročilu v [sledilniku težav](https://github.com/MT-SW/MT_SW_APP/issues). Kopirajte jo, preden aplikacijo znova zaženete, ker jo naslednji zagon nadomesti.

## Sorodne teme

- [Povezave](connections) — pregled načinov povezave
- [Posodobitve vdelane programske opreme](firmware) — posodobitve prek USB, BLE in Wi-Fi delujejo enako kot na Androidu
- [Zemljevid in točke poti](map-and-waypoints) — osnovni zemljevidi, plasti, lastni viri ploščic in kaj namizni zemljevid ne zmore
