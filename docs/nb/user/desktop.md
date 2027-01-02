---
title: Skrivebordsappen
parent: Brukerveiledning
nav_order: 14
last_updated: 2026-12-27
description: Installer og bruk MT_SW-skrivebordsappen på Linux, macOS og Windows — tilkoblinger, funksjonslikhet og tastatursnarveier.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# Skrivebordsappen

Denne siden dekker installasjon av MT_SW-skrivebordsappen, tilkobling av en node, og hvordan den skiller seg fra Android. Skrivebordsappen deler kjernekoden sin med Android gjennom Kotlin Multiplatform, så de fleste funksjoner fungerer likt på Linux, macOS og Windows.

## Installasjon

### Linux

- Last ned `.deb`-, `.rpm`- eller `.AppImage`-pakken fra [utgivelsessiden](https://github.com/meshtastic/Meshtastic-Android/releases). Hver kommer i en x86_64- og en arm64 (aarch64)-versjon.
- `.deb` anbefaler pakken `fonts-noto-color-emoji`. Emojier tegnes med systemets skrifter, så på et minimalt skrivebord uten fargeemoji-skrift, for eksempel Raspberry Pi OS, må du installere den, ellers vises emojier som bokser. Den anbefaler også `libnotify4`, som skrivebordsvarsler trenger. `.rpm` og `.AppImage` har ingen slike anbefalinger.
- Eller installer fra Flathub: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Eller bygg fra kildekode med `./kotlin run -m desktopApp`

### macOS

- Last ned `.dmg`-pakken fra [utgivelsessiden](https://github.com/meshtastic/Meshtastic-Android/releases). Den er bygget bare for Apple-silisium.
- Eller bygg fra kildekode

### Windows

- Last ned `.msi`- eller `.exe`-installasjonsprogrammet fra [utgivelsessiden](https://github.com/meshtastic/Meshtastic-Android/releases). Begge er x64-versjoner.
- Eller bygg fra kildekode

## Koble til noden din

Alle tre transportene ligger på fanen **Koble til**, akkurat som på Android. Velg en med transportvelgeren. Se [Tilkoblinger](connections) for hele gjennomgangen.

### USB-seriell (primær)

Den mest pålitelige tilkoblingsmetoden på skrivebord:

Koble noden til med USB, velg **USB** i transportvelgeren, og klikk på nodens seriellport i listen. Listen oppdateres selv etter hvert som porter dukker opp og forsvinner.

### TCP/IP

For noder tilkoblet nettverket, velg **Nettverk** i transportvelgeren, og gjør deretter ett av følgende:

1. Slå på **Søk etter nettverksenheter** og klikk på en node søket finner, eller
2. Klikk på **Legg til enhet manuelt…** og skriv inn nodens IP-adresse eller vertsnavn og port (standard: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy støttes på skrivebord via [Kable](https://github.com/JuulLabs/kable)-biblioteket:

1. Sørg for at systemet har en Bluetooth-adapter, og velg **Bluetooth** i transportvelgeren.
2. Klikk på **Søk etter Bluetooth-enheter**, og velg deretter noden din fra listen.

## Funksjonslikhet

| Funksjon | Android | Skrivebord | Merknader |
|---------|---------|---------|-------|
| Meldinger | ✓ | ✓ | Full likhet |
| Nodeliste | ✓ | ✓ | Full likhet |
| Kart | ✓ | ✓ | Interaktivt MapLibre-kart, med velgere for grunnkart og overlegg og egendefinerte flisekilder. Offline terreng (skyggerelieff og høydekurver) kan lastes ned; offline grunnkartpakker og lokale `.mbtiles`-arkiver kan ikke |
| Kartlag (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Samme lagbutikk og ark som på Android; importerte filer tegnes på skrivebordskartet |
| Områdeplanlegger | ✓ | ✓ | Beregner dekningsestimatet i appen og legger det til kartet som et lag, som på Android |
| Innstillinger | ✓ | ✓ | Full likhet |
| Bluetooth (BLE) | ✓ | ✓ | Via Kable på skrivebord |
| Fastvareoppdatering | ✓ | ✓ | Oppdatering i appen via USB, BLE og Wi-Fi (ESP32) fungerer likt som på Android. USB-vedlikeholdsflyten — nRF52/RP2040-fabrikkslett og oppgradering av oppstartslaster — er bare på Android |
| Varsler | ✓ | ✓ | Egne systemvarsler |
| Miniprogrammer | ✓ | ✗ | Bare Android |
| AI-assistent (Chirpy) | ✓* | ✗ | Bare Android Google-versjonen |
| Appfunksjoner (system-AI) | ✓† | ✗ | Bare Android Google-versjonen |

*Chirpy AI krever Android 14+ på Google-versjonen og støttet maskinvare.

†Appfunksjoner viser apphandlinger for Android-systemets AI på Google-versjonen. Se [Appfunksjoner](app-functions).

## Brukergrensesnittforskjeller

Skrivebordsappen bruker det samme Compose Multiplatform-brukergrensesnittet, med tilpasninger for større skjermer og skrivebordsinteraksjon.

### Tastatursnarveier

Snarveier bruker **⌘** (Command) på macOS og **Ctrl** på Windows og Linux. (Super- / Windows-tasten er ikke tildelt.)

| Snarvei | Handling |
|----------|--------|
| **⌘/Ctrl+Q** | Avslutt appen |
| **⌘/Ctrl+,** | Åpne Innstillinger |
| **⌘/Ctrl+1** | Gå til fanen Meldinger |
| **⌘/Ctrl+2** | Gå til fanen Noder |
| **⌘/Ctrl+3** | Gå til fanen Kart |
| **⌘/Ctrl+4** | Gå til fanen Koble til |
| **⌘/Ctrl+/** | Åpne Om |

### Vindu og systemstatusfelt

- **Endring av vindusstørrelse** — det responsive oppsettet tilpasser seg vindusstørrelsen
- **Systemstatusfelt** — å lukke vinduet minimerer det til systemstatusfeltet for at mesh-driften skal fortsette i bakgrunnen, forutsatt at ikonet i statusfeltet kan klikkes for å hente vinduet igjen. På Linux krever det et skrivebordsmiljø med et StatusNotifierItem-statusfelt. Der det ikke finnes et slikt, avslutter lukking appen
- **Statusfeltmeny** — høyreklikk på statusfeltikonet for **Vis MT_SW** eller **Avslutt**. Mens en node er tilkoblet, viser menyen også navnet, uleste meldinger og batterinivået
- **Antall uleste** — på macOS viser Dock-ikonet hvor mange meldinger som er uleste
- **Flere vinduer** — **Vindu → Åpne kart i nytt vindu** åpner kartet i et eget vindu, og **Åpne i panel** øverst i en samtale eller en nodes detaljer gjør det samme for den skjermen
- **Festede brett** — **Vindu → Fest brett** fester **Telemetri**, **Nodesporer** eller **Rutesporing** som et lite vindu som ligger over andre apper. Knapper langs toppen slår av **Alltid øverst**, senker opasiteten til 40 %, og lukker det
- **Husket oppsett** — vinduer og brett som er åpne når du avslutter, kommer tilbake der de var ved neste start
- **Søvn** — datamaskinen forblir våken under en fastvareoppdatering, og under et mesh-oppdagelsessøk som er satt til å holde enheten våken, så lenge søkeskjermen er åpen
- **Musinteraksjon** — svevetilstander og vanlig skrivebordsnavigasjon

### Varselinnstillinger

Skrivebordsappen har bryterne i appen for å styre hvilke varsler som vises. Finn dem i delen **App-varsler** på Innstillinger-skjermen: **Varsler for direktemeldinger**, **Varsler for nye noder**, **Varsler for lavt batteri**, **Varsler for reaksjoner**, **Varsler for veipunkter**, **Nodevakthund (en node er stille)**, **Alarmvarsler** (meldinger med klokken), **Meldinger fra radioen** og **Oppdateringsvarsler**.

På Windows og macOS grupperes meldingsvarsler, én gruppe per samtale.

## Innebygd dokumentasjonsleser

Skrivebordsappen har en innebygd dokumentasjonsleser for rask tilgang til hjelpeinnhold uten å forlate appen.

![Dokumentasjonsleser med innholdsfortegnelse](../../assets/screenshots/docs-browser_toc.png)

Leseren søker i sidetitler og nøkkelord på tvers av all dokumentasjon:

![Søk i dokumentasjonsleseren](../../assets/screenshots/docs-browser_search.png)

Enkelte dokumentasjonssider vises med full formatering:

![En dokumentasjonsside](../../assets/screenshots/docs-browser_page.png)

## Bygge fra kildekode

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Krav:
- Ingenting å installere for JDK: `./kotlin`-wrapperen laster ned Kotlin Toolchain og skaffer sin egen JDK
- Ingen Android SDK kreves for bygg bare for skrivebord

## Kjente begrensninger

- Nedlasting av offline grunnkart og lokale `.mbtiles`-arkiver er ikke tilgjengelig på skrivebord. Offline terreng er det — se [Kart og veipunkter](map-and-waypoints).
- Import av `.kml`/`.kmz`/GeoJSON-lag fungerer — se [Kart og veipunkter](map-and-waypoints#kartlag). Egendefinerte nettverksflisekilder fungerer også — se [Kart og veipunkter](map-and-waypoints#legge-til-en-egen-flisekilde)
- USB-vedlikeholdsflyten — nRF52/RP2040-fabrikkslett og oppgradering av oppstartslaster — er bare på Android, og skrivebordsappen tilbyr den ikke. Bruk [Web Flasher](https://flasher.meshtastic.org) i stedet
- Noen Android-spesifikke funksjoner (miniprogrammer, bestemte varselkanaler) er ikke tilgjengelige
- Ytelsen kan variere på maskinvare med lav spesifikasjon som kjører Compose Desktop. Appen kan bruke opptil 90 % av maskinens RAM til heapen (assistentens modell og kartene trenger plass); JVM tar bare det den faktisk bruker
- BLE-binding støttes ikke på skrivebord (paring fungerer uten binding)

## Hvis appen ikke starter

Hver oppstart skriver en ny `startup.log` til MT_SW-datamappen (der appen lagrer dataene sine). Den lister appversjonen, operativsystemet og oppstartstrinnene appen nådde. Hvis en feil stopper appen, nevner en melding årsaken og filen.

Legg ved `startup.log` i rapporten din i [saksregisteret](https://github.com/MT-SW/MT_SW_APP/issues). Kopier den før du starter appen på nytt, fordi neste oppstart erstatter den.

## Relaterte emner

- [Tilkoblinger](connections) — oversikt over tilkoblingsmetoder
- [Fastvareoppdateringer](firmware) — oppdatering i appen via USB, BLE og Wi-Fi fungerer likt som på Android
- [Kart og veipunkter](map-and-waypoints) — grunnkart, lag, egendefinerte flisekilder, og hva skrivebordskartet ikke gjør
