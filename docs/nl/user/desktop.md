---
title: Desktop-app
parent: Gebruikershandleiding
nav_order: 14
last_updated: 2026-12-27
description: Installeer en gebruik de MT_SW-desktop-app op Linux, macOS en Windows — verbindingen, functiegelijkheid en sneltoetsen.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# Desktop-app

Deze pagina beschrijft het installeren van de MT_SW-desktop-app, het verbinden van een node, en hoe hij verschilt van Android. De desktop-app deelt zijn kernbroncode met Android via Kotlin Multiplatform, dus de meeste functies werken hetzelfde op Linux, macOS en Windows.

## Installatie

### Linux

- Download het `.deb`-, `.rpm`- of `.AppImage`-pakket van de [releasepagina](https://github.com/meshtastic/Meshtastic-Android/releases). Elk komt in een x86_64- en een arm64 (aarch64)-versie.
- Het `.deb`-pakket beveelt het pakket `fonts-noto-color-emoji` aan. Emoji worden met de lettertypen van het systeem getekend, dus op een minimaal bureaublad zonder kleuren-emojilettertype, zoals Raspberry Pi OS, installeer je het, anders verschijnen emoji als vierkantjes. Het beveelt ook `libnotify4` aan, dat bureaubladmeldingen nodig hebben. `.rpm` en `.AppImage` hebben zulke aanbevelingen niet.
- Of installeer via Flathub: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Of bouw vanuit de broncode met `./kotlin run -m desktopApp`

### macOS

- Download het `.dmg`-pakket van de [releasepagina](https://github.com/meshtastic/Meshtastic-Android/releases). Het is alleen gebouwd voor Apple silicon.
- Of bouw vanuit de broncode

### Windows

- Download het `.msi`- of `.exe`-installatiebestand van de [releasepagina](https://github.com/meshtastic/Meshtastic-Android/releases). Beide zijn x64-versies.
- Of bouw vanuit de broncode

## Je node verbinden

Alle drie de transporten staan op het tabblad **Verbinden**, net als op Android. Kies er een met de transportkiezer. Zie [Verbindingen](connections) voor de volledige uitleg.

### USB-serieel (primair)

De betrouwbaarste verbindingsmethode op de desktop:

Verbind je node via USB, kies **USB** in de transportkiezer en klik op de seriële poort van de node in de lijst. De lijst ververst zichzelf zodra poorten verschijnen en verdwijnen.

### TCP/IP

Voor nodes die via het netwerk zijn verbonden, kies **Netwerk** in de transportkiezer en kies daarna:

1. Zet **Zoeken naar netwerkapparaten** aan en klik op een node die de zoekactie vindt, of
2. Klik op **Handmatig apparaat toevoegen…** en voer het IP-adres of de hostnaam en de poort van de node in (standaard: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy wordt op de desktop ondersteund via de bibliotheek [Kable](https://github.com/JuulLabs/kable):

1. Controleer of je systeem een Bluetooth-adapter heeft, en kies **Bluetooth** in de transportkiezer.
2. Klik op **Zoeken naar Bluetooth-apparaten** en kies daarna je node uit de lijst.

## Functiegelijkheid

| Functie | Android | Desktop | Opmerkingen |
|---------|---------|---------|-------|
| Berichten | ✓ | ✓ | Volledige gelijkheid |
| Nodelijst | ✓ | ✓ | Volledige gelijkheid |
| Kaart | ✓ | ✓ | Interactieve MapLibre-kaart, met keuzes voor basiskaart en overlays en eigen tegelbronnen. Offline terrein (arcering en hoogtelijnen) kan worden gedownload; offline basiskaartpakketten en lokale `.mbtiles`-archieven kunnen dat niet |
| Kaartlagen (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Dezelfde laagopslag en hetzelfde paneel als op Android; geïmporteerde bestanden worden op de desktopkaart getekend |
| Zendmastplanner | ✓ | ✓ | Berekent de dekkingsschatting in de app en voegt die als laag aan de kaart toe, zoals op Android |
| Instellingen | ✓ | ✓ | Volledige gelijkheid |
| Bluetooth (BLE) | ✓ | ✓ | Via Kable op de desktop |
| Firmware-update | ✓ | ✓ | Firmware-updates via USB, BLE en Wi-Fi (ESP32) in de app werken hetzelfde als op Android. De USB-onderhoudsstroom — nRF52/RP2040 fabriekswissing en bootloader-upgrade — is alleen op Android |
| Meldingen | ✓ | ✓ | Systeemeigen besturingssysteemmeldingen |
| Widgets | ✓ | ✗ | Alleen Android |
| AI-assistent (Chirpy) | ✓* | ✗ | Alleen Android-Google-versie |
| App-functies (AI van het systeem) | ✓† | ✗ | Alleen Android-Google-versie |

*Chirpy AI vereist Android 14+ op Google-builds met ondersteunde hardware.

†App-functies stellen app-acties beschikbaar aan de AI van het Android-systeem op Google-builds. Zie [App-functies](app-functions).

## UI-verschillen

De desktop-app gebruikt dezelfde Compose Multiplatform-UI, met aanpassingen voor grotere schermen en desktop-interactie.

### Sneltoetsen

Sneltoetsen gebruiken **⌘** (Command) op macOS en **Ctrl** op Windows en Linux. (De Super-/Windows-toets is niet toegewezen.)

| Sneltoets | Actie |
|----------|--------|
| **⌘/Ctrl+Q** | De app afsluiten |
| **⌘/Ctrl+,** | Instellingen openen |
| **⌘/Ctrl+1** | Naar het tabblad Berichten gaan |
| **⌘/Ctrl+2** | Naar het tabblad Nodes gaan |
| **⌘/Ctrl+3** | Naar het tabblad Kaart gaan |
| **⌘/Ctrl+4** | Naar het tabblad Verbinden gaan |
| **⌘/Ctrl+/** | Over openen |

### Venster & systeemvak

- **Venster aanpassen** — de responsieve indeling past zich aan de afmetingen van het venster aan
- **Systeemvak** — het venster sluiten minimaliseert het naar het systeemvak voor achtergrondwerking van het mesh, mits het pictogram in het vak kan worden aangeklikt om het venster terug te halen. Op Linux heeft dat een bureaublad-omgeving met een StatusNotifierItem-vak nodig. Waar zo'n vak ontbreekt, sluit het afsluiten de app af
- **Menu van het vak** — klik met de rechtermuisknop op het pictogram in het vak voor **MT_SW tonen** of **Afsluiten**. Zolang een node is verbonden, toont het menu ook zijn naam, ongelezen berichten en batterijniveau
- **Aantal ongelezen** — op macOS toont het Dock-pictogram hoeveel berichten ongelezen zijn
- **Meer vensters** — **Venster → Kaart in nieuw venster openen** opent de kaart in een eigen venster, en **In paneel openen** bovenaan een gesprek of de details van een node doet hetzelfde voor dat scherm
- **Vastgezette borden** — **Venster → Bord vastzetten** zet **Telemetrie**, **Node-tracker** of **Traceroute** vast als een klein venster dat boven andere apps blijft. Knoppen langs de bovenkant zetten **Altijd bovenaan** uit, verlagen de dekking tot 40% en sluiten het
- **Onthouden indeling** — vensters en borden die open staan wanneer je afsluit, komen bij de volgende start terug op dezelfde plek
- **Slaapstand** — de computer blijft wakker tijdens een firmware-update, en tijdens een zoekopdracht naar mesh-apparaten die is ingesteld om het apparaat wakker te houden, zolang het zoekscherm open blijft
- **Muisinteractie** — hover-statussen en gebruikelijke bureaubladnavigatie

### Voorkeuren voor meldingen

De desktop-app biedt schakelaars in de app om te bepalen welke meldingen worden getoond. Je vindt ze in het gedeelte **Meldingen van de app** op het scherm Instellingen: **Meldingen voor directe berichten**, **Meldingen voor nieuwe node**, **Meldingen voor lage batterij**, **Meldingen voor reacties**, **Meldingen voor waypoints**, **Nodebewaking (een node is stil)**, **Alarmmeldingen** (berichten met de bel), **Mededelingen van de radio** en **Updatemeldingen**.

Op Windows en macOS worden berichtmeldingen gegroepeerd, één groep per gesprek.

## Ingebouwde documentatiebrowser

De desktop-app bevat een ingebouwde documentatiebrowser voor snelle toegang tot hulpinhoud zonder de app te verlaten.

![Documentatiebrowser met inhoudsopgave](../../assets/screenshots/docs-browser_toc.png)

De browser doorzoekt paginatitels en trefwoorden in alle documentatie:

![Zoeken in de documentatiebrowser](../../assets/screenshots/docs-browser_search.png)

Afzonderlijke documentatiepagina's worden met volledige opmaak weergegeven:

![Een documentatiepagina](../../assets/screenshots/docs-browser_page.png)

## Bouwen vanuit de broncode

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Vereisten:
- Niets te installeren voor de JDK: de `./kotlin`-wrapper downloadt de Kotlin Toolchain en zorgt zelf voor zijn JDK
- Geen Android SDK nodig voor builds die alleen voor de desktop zijn

## Bekende beperkingen

- Offline downloads van de basiskaart en lokale `.mbtiles`-archieven zijn op de desktop niet beschikbaar. Offline
terrein wel — zie [Kaart & waypoints](map-and-waypoints). - Import van `.kml`/`.kmz`/GeoJSON-lagen werkt — zie  
[Kaart & waypoints](map-and-waypoints#kaartlagen). Aangepaste tegelbronnen op het netwerk werken ook —   zie [Kaart & waypoints](map-and-waypoints#je-eigen-tilebron-toevoegen)
- De USB-onderhoudsstroom — nRF52/RP2040 fabriekswissing en bootloader-upgrade — is alleen op Android, en de desktop-app
biedt die niet aan. Gebruik in plaats daarvan de [Web Flasher](https://flasher.meshtastic.org) - Sommige Android-specifieke functies (widgets,
specifieke meldingskanalen) zijn niet beschikbaar - De prestaties kunnen verschillen op hardware met weinig capaciteit die
Compose Desktop draait. De app mag tot 90% van het RAM van de machine voor zijn heap
gebruiken (het model van de assistent en de kaarten hebben ruimte nodig); de JVM neemt alleen
wat hij werkelijk gebruikt - BLE-koppelingsbinding wordt op de desktop niet ondersteund (koppelen werkt zonder binding)

## Als de app niet start

Bij elke start wordt een nieuw `startup.log` geschreven in de MT_SW-datamap (de map waarin de app haar gegevens bewaart). Het bevat de appversie, het besturingssysteem en de opstartstappen die de app heeft bereikt. Als een fout de app stopt, noemt een melding de oorzaak en het bestand.

Voeg `startup.log` toe aan je melding op de [issuetracker](https://github.com/MT-SW/MT_SW_APP/issues). Kopieer het voordat je de app opnieuw start, omdat de volgende start het vervangt.

## Gerelateerde onderwerpen

- [Verbindingen](connections) — overzicht van verbindingsmethoden
- [Firmware-updates](firmware) — updates via USB, BLE en Wi-Fi werken allemaal hetzelfde als op Android
- [Kaart & waypoints](map-and-waypoints) — basiskaarten, lagen, eigen tegelbronnen en wat de desktopkaart niet kan
