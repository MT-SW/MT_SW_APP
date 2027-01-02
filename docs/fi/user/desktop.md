---
title: Työpöytäsovellus
parent: Käyttöopas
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

# Työpöytäsovellus

Tämä sivu kertoo, miten MT_SW-työpöytäsovellus asennetaan, miten solmu yhdistetään ja miten se eroaa Androidista. Työpöytäsovellus jakaa ydinkoodinsa Androidin kanssa Kotlin Multiplatformin kautta, joten useimmat ominaisuudet toimivat samoin Linuxissa, macOS:ssä ja Windowsissa.

## Asennus

### Linux

- Lataa `.deb`-, `.rpm`- tai `.AppImage`-paketti [julkaisusivulta](https://github.com/meshtastic/Meshtastic-Android/releases). Kukin on saatavilla x86_64- ja arm64 (aarch64) -versiona.
- `.deb` suosittelee pakettia `fonts-noto-color-emoji`. Emojit piirretään järjestelmän fonteilla, joten minimaalisessa työpöytäympäristössä ilman värillistä emoji-fonttia, kuten Raspberry Pi OS:ssä, asenna se, muuten emojit näkyvät laatikoina. Se suosittelee myös `libnotify4`:ää, jota työpöytäilmoitukset tarvitsevat. `.rpm`- ja `.AppImage`-tiedostoissa ei ole näitä suosituksia.
- Tai asenna Flathubista: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Tai käännä lähdekoodista komennolla `./kotlin run -m desktopApp`

### macOS

- Lataa `.dmg`-paketti [julkaisusivulta](https://github.com/meshtastic/Meshtastic-Android/releases). Se on käännetty vain Apple-piirilevyille (Apple silicon).
- Tai käännä lähdekoodista

### Windows

- Lataa `.msi`- tai `.exe`-asennusohjelma [julkaisusivulta](https://github.com/meshtastic/Meshtastic-Android/releases). Molemmat ovat x64-versioita.
- Tai käännä lähdekoodista

## Solmun yhdistäminen

Kaikki kolme yhteystapaa ovat **Yhdistä**-välilehdellä, kuten Androidilla. Valitse yksi kuljetusvalitsimella. Täydellisen ohjeen löydät kohdasta [Yhteydet](connections).

### USB-sarjaliikenne (ensisijainen)

Luotettavin yhteystapa työpöydällä:

Yhdistä solmu USB:llä, valitse **USB** kuljetusvalitsimesta ja napsauta solmun sarjaporttia listassa. Lista päivittyy itsestään, kun portit ilmestyvät ja katoavat.

### TCP/IP

Verkkoon yhdistetyille solmuille valitse **Verkko** kuljetusvalitsimesta ja joko:

1. Kytke **Etsi verkkolaitteita** päälle ja napsauta haun löytämää solmua, tai
2. Napsauta **Lisää laite käsin…** ja syötä solmun IP-osoite tai isäntänimi sekä portti (oletus: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy on tuettu työpöydällä [Kable](https://github.com/JuulLabs/kable)-kirjaston kautta:

1. Varmista, että järjestelmässäsi on Bluetooth-sovitin, ja valitse **Bluetooth** kuljetusvalitsimesta.
2. Napsauta **Etsi Bluetooth-laitteita** ja valitse sitten solmusi listasta.

## Ominaisuuksien vastaavuus

| Ominaisuus | Android | Työpöytä | Huomiot |
|---------|---------|---------|-------|
| Viestit | ✓ | ✓ | Täysi vastaavuus |
| Solmulista | ✓ | ✓ | Täysi vastaavuus |
| Kartta | ✓ | ✓ | Interaktiivinen MapLibre-kartta, taustakartta- ja peitevalitsimilla sekä mukautetuilla karttalähteillä. Offline-maasto (varjostus ja korkeuskäyrät) voidaan ladata; offline-taustakarttapaketteja ja paikallisia `.mbtiles`-arkistoja ei voi |
| Karttatasot (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Sama tasovarasto ja -taulukko kuin Androidilla; tuodut tiedostot piirtyvät työpöytäkartalle |
| Site Planner | ✓ | ✓ | Laskee peittoarvion sovelluksessa ja lisää sen karttaan tasona, kuten Androidilla |
| Asetukset | ✓ | ✓ | Täysi vastaavuus |
| Bluetooth (BLE) | ✓ | ✓ | Kable-kirjaston kautta työpöydällä |
| Laiteohjelmiston päivitys | ✓ | ✓ | Sovelluksen sisäinen USB-, BLE- ja Wi-Fi (ESP32) -päivitys toimii samoin kuin Androidilla. USB-huoltotoiminto — nRF52/RP2040 tehdasasetusten palautus ja käynnistyslataajan päivitys — on vain Androidilla |
| Ilmoitukset | ✓ | ✓ | Järjestelmän omat ilmoitukset |
| Widgetit | ✓ | ✗ | Vain Android |
| AI-avustaja (Chirpy) | ✓* | ✗ | Vain Google-versio Androidilla |
| App Functions (järjestelmän tekoäly) | ✓† | ✗ | Vain Google-versio Androidilla |

*Chirpy AI vaatii Androidin 14 tai uudemman Google-versioissa tuetulla laitteistolla.

†App Functions tarjoaa sovelluksen toiminnot Android-järjestelmän tekoälylle Google-versioissa. Katso [App Functions](app-functions).

## Käyttöliittymän erot

Työpöytäsovellus käyttää samaa Compose Multiplatform -käyttöliittymää, joka on mukautettu suuremmille näytöille ja työpöydän käyttötavalle.

### Pikanäppäimet

Pikanäppäimet käyttävät **⌘**-näppäintä (Command) macOS:ssä ja **Ctrl**-näppäintä Windowsissa ja Linuxissa. (Super- / Windows-näppäintä ei ole sidottu mihinkään.)

| Pikanäppäin | Toiminto |
|----------|--------|
| **⌘/Ctrl+Q** | Sulje sovellus |
| **⌘/Ctrl+,** | Avaa asetukset |
| **⌘/Ctrl+1** | Siirry Viestit-välilehdelle |
| **⌘/Ctrl+2** | Siirry Solmut-välilehdelle |
| **⌘/Ctrl+3** | Siirry Kartta-välilehdelle |
| **⌘/Ctrl+4** | Siirry Yhdistä-välilehdelle |
| **⌘/Ctrl+/** | Avaa Tietoja |

### Ikkuna ja ilmoitusalue

- **Ikkunan koon muuttaminen** — responsiivinen asettelu mukautuu ikkunan mittoihin
- **Ilmoitusalue** — ikkunan sulkeminen pienentää sovelluksen ilmoitusalueelle, jotta verkko toimii taustalla, edellyttäen että ilmoitusalueen kuvakkeen napsauttamalla voi palauttaa ikkunan. Linuxissa tarvitaan työpöytäympäristö, jossa on StatusNotifierItem-ilmoitusalue. Jos sellaista ei ole, sulkeminen sulkee sovelluksen
- **Ilmoitusalueen valikko** — napsauta oikealla ilmoitusalueen kuvaketta nähdäksesi **Näytä MT_SW** tai **Sulje**. Kun solmu on yhdistettynä, valikko näyttää lisäksi sen nimen, lukemattomat viestit ja akkutason
- **Lukemattomien määrä** — macOS:ssä Dock-kuvake näyttää, kuinka monta viestiä on lukematta
- **Lisää ikkunoita** — **Ikkuna → Avaa kartta uudessa ikkunassa** avaa kartan omaan ikkunaansa, ja keskustelun tai solmun tietojen yläreunassa oleva **Avaa paneelissa** tekee saman kyseiselle näkymälle
- **Kiinnitetyt taulut** — **Ikkuna → Kiinnitä taulu** kiinnittää **Telemetrian**, **Solmuseurannan** tai **Reitityksen** pieneksi ikkunaksi, joka pysyy muiden sovellusten päällä. Sen yläreunan painikkeet kytkevät **Pysy päällimmäisenä** pois, laskevat läpinäkyvyyden 40 prosenttiin ja sulkevat sen
- **Muistettu asettelu** — ikkunat ja taulut, jotka ovat auki sovelluksesta poistuessa, palautuvat paikoilleen seuraavassa käynnistyksessä
- **Uni** — tietokone pysyy hereillä laiteohjelmiston päivityksen ajan ja verkon löytöskannauksen aikana, jos se on asetettu pitämään laitteen hereillä, niin kauan kuin skannausnäkymä on auki
- **Hiiren käyttö** — kohdistimen tilat ja tavallinen työpöytänavigointi

### Ilmoitusasetukset

Työpöytäsovellus tarjoaa sovelluksen sisäiset kytkimet sen hallitsemiseen, mitkä ilmoitukset näytetään. Löydät ne Asetukset-näytön osiosta **Sovelluksen ilmoitukset**: **Yksityisviestien ilmoitukset**, **Uuden solmun ilmoitukset**, **Heikon akun ilmoitukset**, **Reaktioiden ilmoitukset**, **Reittipisteiden ilmoitukset**, **Solmuvahti (solmu on hiljaa)**, **Hälytysilmoitukset** (kellolla varustetut viestit), **Radion ilmoitukset** ja **Päivitysilmoitukset**.

Windowsissa ja macOS:ssä viesti-ilmoitukset ryhmitellään keskusteluittain.

## Sisäänrakennettu dokumentaatioselain

Työpöytäsovellus sisältää dokumentaatioselaimen, jolla saat ohjeet nopeasti avattua poistumatta sovelluksesta.

![Dokumentaatioselain sisällysluettelolla](../../assets/screenshots/docs-browser_toc.png)

Selain etsii sivujen otsikoita ja avainsanoja kaikista dokumenteista:

![Dokumentaatioselaimen haku](../../assets/screenshots/docs-browser_search.png)

Yksittäiset ohjesivut näkyvät täydellä muotoilulla:

![Dokumentaatiosivu](../../assets/screenshots/docs-browser_page.png)

## Lähdekoodista kääntäminen

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Vaatimukset:
- Ei tarvitse asentaa JDK:ta: `./kotlin`-kääreohjelma lataa Kotlin Toolchainin ja hankkii oman JDK:nsa
- Android SDK:ta ei tarvita pelkkiin työpöytäkäännöksiin

## Tunnetut rajoitukset

- Offline-taustakarttojen lataukset ja paikalliset `.mbtiles`-arkistot eivät ole käytettävissä työpöydällä. Offline-maasto on — katso [Kartta ja reittipisteet](map-and-waypoints).
- `.kml`/`.kmz`/GeoJSON-tasojen tuonti toimii — katso [Kartta ja reittipisteet](map-and-waypoints#karttatasot). Mukautetut verkon laattalähteet toimivat myös — katso [Kartta ja reittipisteet](map-and-waypoints#oman-karttalähteen-lisääminen)
- USB-huoltotoiminto — nRF52/RP2040 tehdasasetusten palautus ja käynnistyslataajan päivitys — on vain Androidilla, eikä työpöytäsovellus tarjoa sitä. Käytä sen sijaan [Web-asentajaa](https://flasher.meshtastic.org)
- Jotkin Androidille ominaiset toiminnot (widgetit, tietyt ilmoituskanavat) eivät ole käytettävissä
- Suorituskyky voi vaihdella heikkotehoisilla laitteilla, joissa Compose Desktop ajetaan. Sovellus voi käyttää jopa 90 prosenttia koneen RAM-muistista kasaansa varten (avustajan malli ja kartat tarvitsevat tilaa); JVM ottaa vain sen, mitä se oikeasti käyttää
- BLE-parinmuodostus (bonding) ei ole tuettu työpöydällä (pariliitos toimii ilman bondausta)

## Jos sovellus ei käynnisty

Jokainen käynnistys kirjoittaa uuden `startup.log`-tiedoston MT_SW:n datakansioon (kansioon, johon sovellus tallentaa tietonsa). Siinä on sovelluksen versio, käyttöjärjestelmä ja ne käynnistysvaiheet, joihin sovellus pääsi. Jos virhe pysäyttää sovelluksen, viesti kertoo syyn ja tiedoston.

Liitä `startup.log` ilmoitukseesi [ongelmaseurantaan](https://github.com/MT-SW/MT_SW_APP/issues). Kopioi se ennen sovelluksen uudelleenkäynnistämistä, sillä seuraava käynnistys korvaa sen.

## Aiheeseen liittyvää

- [Yhteydet](connections) — yhteystapojen yleiskatsaus
- [Laiteohjelmiston päivitykset](firmware) — sovelluksen sisäinen USB-, BLE- ja Wi-Fi-päivitys toimii kaikki samoin kuin Androidilla
- [Kartta ja reittipisteet](map-and-waypoints) — taustakartat, tasot, mukautetut karttalähteet ja se, mitä työpöydän kartta ei tee
