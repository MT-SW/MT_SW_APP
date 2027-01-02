---
title: Töölaua rakendus
parent: Kasutusjuhend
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

# Töölaua rakendus

See leht käsitleb MT_SW töölaua rakenduse paigaldamist, sõlme ühendamist ja seda, kuidas see erineb Androidist. Töölaua rakendus jagab oma tuumkoodi Androidiga Kotlin Multiplatformi kaudu, seega enamik funktsioone töötab Linuxis, macOS-is ja Windowsis ühtemoodi.

## Paigaldamine

### Linux

- Laadi alla `.deb`-, `.rpm`- või `.AppImage`-pakett [väljalasete lehelt](https://github.com/meshtastic/Meshtastic-Android/releases). Igaüks on saadaval x86_64 ja arm64 (aarch64) versioonis.
- `.deb` soovitab paketti `fonts-noto-color-emoji`. Emojid joonistatakse süsteemi fontidega, seega minimaalses töölauas ilma värvilise emoji-fondita, näiteks Raspberry Pi OS-is, installige see, muidu kuvatakse emojid kastidena. Samuti soovitab see `libnotify4`, mida töölaua teatised vajavad. `.rpm` ja `.AppImage` neid soovitusi ei sisalda.
- Või paigalda Flathubist: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Või ehita lähtekoodist käsuga `./kotlin run -m desktopApp`

### macOS

- Laadi alla `.dmg`-pakett [väljalasete lehelt](https://github.com/meshtastic/Meshtastic-Android/releases). See on ehitatud ainult Apple silicon'ile.
- Või ehita lähtekoodist

### Windows

- Laadi alla `.msi`- või `.exe`-paigaldaja [väljalasete lehelt](https://github.com/meshtastic/Meshtastic-Android/releases). Mõlemad on x64 versioonid.
- Või ehita lähtekoodist

## Sõlme ühendamine

Kõik kolm edastusviisi asuvad vahekaardil **Ühendused**, nagu Androidis. Vali üks edastusvalijaga. Täieliku juhendi leiad lehelt [Ühendus](connections).

### USB-jadaühendus (peamine)

Töölaua kõige usaldusväärsem ühendusviis:

Ühenda sõlm USB-ga, vali edastusvalijas **USB** ja klõpsa sõlme jadaporti loendis. Loend uueneb ise, kui pordid ilmuvad ja kaovad.

### TCP/IP

Võrku ühendatud sõlmede jaoks vali edastusvalijas **Võrk** ja tee siis üks järgmistest:

1. Lülita sisse **Otsi võrguseadmeid** ja klõpsa skaneerimise leitud sõlmel, või
2. Klõpsa **Lisa seade käsitsi…** ja sisesta sõlme IP-aadress või hostinimi ning port (vaikimisi: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy töötab töölaual [Kable](https://github.com/JuulLabs/kable) teegi kaudu:

1. Veendu, et süsteemil on Bluetooth-adapter, ja vali edastusvalijas **Bluetooth**.
2. Klõpsa **Otsi Bluetooth-seadmeid** ja vali loendist oma sõlm.

## Funktsioonide vastavus

| Funktsioon | Android | Töölaud | Märkused |
|---------|---------|---------|-------|
| Sõnumid | ✓ | ✓ | Täielik vastavus |
| Sõlmede loend | ✓ | ✓ | Täielik vastavus |
| Kaart | ✓ | ✓ | Interaktiivne MapLibre kaart koos taustkaardi ja kattekihtide valijatega ning kohandatud plaadiallikatega. Võrguvaline maastik (varjutus ja kontuurid) saab alla laadida; võrguvalisi taustkaardi pakette ja kohalikke `.mbtiles`-arhiive ei saa |
| Kaardikihid (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Sama kihisalvestus ja paneel mis Androidis; imporditud failid joonistuvad töölaua kaardile |
| Asukohaplaneerija | ✓ | ✓ | Arvutab levihinnangu rakenduses ja lisab selle kaardile kihina, nagu Androidis |
| Seaded | ✓ | ✓ | Täielik vastavus |
| Bluetooth (BLE) | ✓ | ✓ | Töölaual Kable kaudu |
| Püsivara uuendus | ✓ | ✓ | Rakendusesisene USB, BLE ja Wi-Fi (ESP32) uuendus toimivad nagu Androidis. USB hooldusvoog — nRF52/RP2040 tehase kustutus ja käivituslaaduri uuendus — on ainult Androidis |
| Teavitused | ✓ | ✓ | Operatsioonisüsteemi enda teavitused |
| Vidinad | ✓ | ✗ | Ainult Android |
| AI assistent (Chirpy) | ✓* | ✗ | Ainult Google-versiooni Android |
| Rakenduse funktsioonid (süsteemi AI) | ✓† | ✗ | Ainult Google-versiooni Android |

*Chirpy AI nõuab Androidi 14+ Google-versioonis ja toetatud riistvaral.

†Rakenduse funktsioonid avavad rakenduse tegevused Android-süsteemi AI-le Google-versioonides. Vt [Rakenduse funktsioonid](app-functions).

## Kasutajaliidese erinevused

Töölaua rakendus kasutab sama Compose Multiplatformi kasutajaliidest, kohandatud suurematele ekraanidele ja töölaua suhtlusele.

### Klaviatuurikäsud

Kiirklahvid kasutavad macOS-is **⌘** (Command) klahvi ja Windowsis ning Linuxis **Ctrl** klahvi. (Super / Windowsi klahvi pole seotud.)

| Kiirklahv | Tegevus |
|----------|--------|
| **⌘/Ctrl+Q** | Sulge rakendus |
| **⌘/Ctrl+,** | Ava Seaded |
| **⌘/Ctrl+1** | Lülitu vahekaardile Sõnumid |
| **⌘/Ctrl+2** | Lülitu vahekaardile Sõlmed |
| **⌘/Ctrl+3** | Lülitu vahekaardile Kaart |
| **⌘/Ctrl+4** | Lülitu vahekaardile Ühenda |
| **⌘/Ctrl+/** | Ava Teave |

### Aken ja süsteemisalv

- **Akna suuruse muutmine** — reageeriv paigutus kohandub akna mõõtmetega
- **Süsteemisalv** — akna sulgemine minimeerib selle süsteemisalve, et mesh töötaks taustal, eeldusel et salve ikooni saab klõpsates akna tagasi tuua. Linuxis on selleks vaja töölauakeskkonda StatusNotifierItem-salvega. Kui sellist salve pole, sulgeb sulgemine hoopis rakenduse
- **Salve menüü** — paremklõps salve ikoonil annab **Näita MT_SW**- või **Sulge**-valiku. Kui sõlm on ühendatud, näitab menüü ka selle nime, lugemata sõnumeid ja aku taset
- **Lugemata arv** — macOS-is näitab Docki ikoon, mitu sõnumit on lugemata
- **Rohkem aknaid** — **Aken → Ava kaart uues aknas** avab kaardi omaette aknas ning **Ava paneelis** vestluse või sõlme üksikasjade ülaosas teeb sama selle ekraani jaoks
- **Kinnitatud paneelid** — **Aken → Kinnita paneel** kinnitab **Telemeetria**, **Sõlme jälgija** või **Marsruudi jälgimine** väikese aknana, mis jääb teiste rakenduste peale. Selle ülaosas olevad nupud lülitavad **Alati peal** välja, vähendavad läbipaistmatust 40%-ni ja sulgevad selle
- **Meeldejääv paigutus** — aknad ja paneelid, mis on lahti, kui lahkud, ilmuvad järgmisel käivitamisel samasse kohta tagasi
- **Uni** — arvuti jääb ärkvel püsivara uuenduse ajal ja mesh-i avastamise skaneerimise ajal, mis on seadistatud seadet ärkvel hoidma, nii kaua kui skaneerimise ekraan on lahti
- **Hiire kasutamine** — hõljumise olekud ja tavaline töölaua navigeerimine

### Teavituste eelistused

Töölaua rakendus pakub rakendusesiseseid lüliteid selle juhtimiseks, milliseid teavitusi näidatakse. Leiad need ekraani Seaded jaotisest **Rakenduse teated**: **Otsesõnumite teavitused**, **Uute sõlmede teavitused**, **Madala aku teavitused**, **Reaktsioonide teavitused**, **Teekonnapunktide teavitused**, **Sõlme valvur (sõlm on vaikne)**, **Hoiatusteavitused** (sõnumid kellaga), **Teated seadmelt** ja **Uuenduste teavitused**.

Windowsis ja macOS-is on sõnumite teavitused rühmitatud, iga vestlus eraldi.

## Sisseehitatud dokumentatsiooni sirvija

Töölaua rakendus sisaldab sisseehitatud dokumentatsiooni sirvijat, et abisisu kiiresti avada ilma rakendusest lahkumata.

![Dokumentatsiooni sirvija sisukorraga](../../assets/screenshots/docs-browser_toc.png)

Sirvija otsib lehtede pealkirju ja märksõnu kogu dokumentatsioonist:

![Otsing dokumentatsiooni sirvijas](../../assets/screenshots/docs-browser_search.png)

Üksikud dokumentatsioonilehed kuvatakse täieliku vormindusega:

![Dokumentatsioonileht](../../assets/screenshots/docs-browser_page.png)

## Ehitamine lähtekoodist

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Nõuded:
- JDK-d pole vaja eraldi paigaldada: `./kotlin` wrapper laadib alla Kotlin Toolchaini ja hangib sellele oma JDK
- Ainult töölauale mõeldud ehituste jaoks pole Androidi SDK vajalik

## Teadaolevad piirangud

- Võrguvabad taustkaardi allalaadimised ja kohalikud `.mbtiles`-arhiivid pole töölaual saadaval. Võrguvaline maastik on — vt [Kaart ja teekonnapunktid](map-and-waypoints).
- `.kml`/`.kmz`/GeoJSON kihtide import töötab — vt
  [Kaart ja teekonnapunktid](map-and-waypoints#kaardikihid). Kohandatud võrgu plaadiallikad töötavad
  samuti — vt [Kaart ja teekonnapunktid](map-and-waypoints#oma-plaadiallika-lisamine)
- USB hooldusvoog — nRF52/RP2040 tehase kustutus ja käivituslaaduri uuendus — on ainult Androidis ega ole töölaual pakutav. Kasuta selle asemel [veebikirjutajat](https://flasher.meshtastic.org)
- Mõned Androidile omased funktsioonid (vidinad, teatud teavituskanalid) pole saadaval
- Jõudlus võib erineda madala tasemega riistvaral, mis käitab Compose Desktopi. Rakendus võib kasutada kuni 90% masina RAM-ist oma mälu jaoks (assistendi mudelile ja kaartidele on vaja ruumi); JVM võtab ainult selle, mida tegelikult kasutab
- BLE sidumine (bonding) ei ole töölaual toetatud (sidumine töötab ilma bonding'uta)

## Kui rakendus ei käivitu

Iga käivitus kirjutab MT_SW andmekausta (kausta, kuhu rakendus oma andmed hoiab) uue `startup.log`. See loetleb rakenduse versiooni, operatsioonisüsteemi ja käivitusetapid, mille rakendus läbis. Kui viga rakenduse peatab, nimetab teade põhjuse ja faili.

Lisage `startup.log` oma teatele [probleemide jälgijas](https://github.com/MT-SW/MT_SW_APP/issues). Kopeerige see enne rakenduse uuesti käivitamist, sest järgmine käivitus asendab selle.

## Seotud teemad

- [Ühendus](connections) — ühendusviiside ülevaade
- [Püsivara uuendused](firmware) — rakendusesisene USB, BLE ja Wi-Fi uuendus töötavad kõik nagu Androidis
- [Kaart ja teekonnapunktid](map-and-waypoints) — taustkaardid, kihid, kohandatud plaadiallikad ja see, mida töölaua kaart ei tee
