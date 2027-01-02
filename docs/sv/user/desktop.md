---
title: Skrivbordsapp
parent: User Guide
nav_order: 14
last_updated: 2026-12-27
description: Installera och använd MT_SW-skrivbordsappen på Linux, macOS och Windows — anslutningar, funktionslikhet och kortkommandon.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# Skrivbordsapp

Den här sidan beskriver hur du installerar MT_SW-skrivbordsappen, ansluter en nod och hur den skiljer sig från Android. Skrivbordsappen delar sin kärnkod med Android via Kotlin Multiplatform, så de flesta funktioner fungerar likadant på Linux, macOS och Windows.

## Installation

### Linux

- Ladda ner paketet `.deb`, `.rpm` eller `.AppImage` från [sidan med versioner](https://github.com/meshtastic/Meshtastic-Android/releases). Varje finns i en version för x86_64 och en för arm64 (aarch64).
- `.deb` rekommenderar paketet `fonts-noto-color-emoji`. Emojis ritas med systemets typsnitt, så på ett minimalt skrivbord utan färgtypsnitt för emojis, till exempel Raspberry Pi OS, installera det, annars visas emojis som rutor. Den rekommenderar också `libnotify4`, som skrivbordsnotiser behöver. `.rpm` och `.AppImage` har inga sådana rekommendationer.
- Eller installera från Flathub: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Eller bygg från källkoden med `./kotlin run -m desktopApp`

### macOS

- Ladda ner paketet `.dmg` från [sidan med versioner](https://github.com/meshtastic/Meshtastic-Android/releases). Det är byggt endast för Apple-kisel.
- Eller bygg från källkoden

### Windows

- Ladda ner installationsprogrammet `.msi` eller `.exe` från [sidan med versioner](https://github.com/meshtastic/Meshtastic-Android/releases). Båda är versioner för x64.
- Eller bygg från källkoden

## Ansluta din nod

Alla tre anslutningssätten finns på fliken **Anslut**, precis som på Android. Välj ett med väljaren för anslutningssätt. Se [Anslutningar](connections) för hela genomgången.

### USB-serie (primär)

Det mest pålitliga anslutningssättet på skrivbordet:

Anslut din nod med USB, välj **USB** i väljaren för anslutningssätt och klicka på nodens seriella port i listan. Listan uppdateras av sig själv när portar dyker upp och försvinner.

### TCP/IP

För noder som är anslutna till nätverket väljer du **Nätverk** i väljaren för anslutningssätt och gör sedan något av följande:

1. Slå på **Sök efter nätverksenheter** och klicka på en nod som sökningen hittar, eller
2. Klicka på **Lägg till enhet manuellt…** och ange nodens IP-adress eller värdnamn och port (standard: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy stöds på skrivbordet via biblioteket [Kable](https://github.com/JuulLabs/kable):

1. Kontrollera att systemet har en Bluetooth-adapter och välj **Bluetooth** i väljaren för anslutningssätt.
2. Klicka på **Sök efter Bluetooth-enheter** och välj din nod i listan.

## Funktionslikhet

| Funktion | Android | Skrivbord | Anmärkningar |
|---------|---------|---------|-------|
| Meddelanden | ✓ | ✓ | Full likhet |
| Nodlista | ✓ | ✓ | Full likhet |
| Karta | ✓ | ✓ | Interaktiv MapLibre-karta, med väljare för grundkarta och överlägg samt egna kakelkällor. Offline-terräng (skuggning och höjdkurvor) kan laddas ner; offline-paket för grundkartan och lokala `.mbtiles`-arkiv kan inte det |
| Kartlager (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Samma lagerlager och panel som på Android; importerade filer ritas på skrivbordskartan |
| Platsplanerare | ✓ | ✓ | Beräknar täckningsuppskattningen i appen och lägger till den på kartan som ett lager, som på Android |
| Inställningar | ✓ | ✓ | Full likhet |
| Bluetooth (BLE) | ✓ | ✓ | Via Kable på skrivbordet |
| Uppdatering av firmware | ✓ | ✓ | Uppdatering i appen via USB, BLE och Wi-Fi (ESP32) fungerar likadant som på Android. Flödet för USB-underhåll — fabriksåterställning och uppgradering av bootloader för nRF52/RP2040 — finns bara på Android |
| Aviseringar | ✓ | ✓ | Operativsystemets egna aviseringar |
| Widgetar | ✓ | ✗ | Endast Android |
| AI-assistent (Chirpy) | ✓* | ✗ | Endast Android, Google-versionen |
| App-funktioner (systemets AI) | ✓† | ✗ | Endast Android, Google-versionen |

*Chirpy AI kräver Android 14 eller nyare i Google-versionen och stödd hårdvara.

†App-funktioner visar appens åtgärder för systemets AI på Android, i Google-versionen. Se [App-funktioner](app-functions).

## Gränssnittsskillnader

Skrivbordsappen använder samma Compose Multiplatform-gränssnitt som Android, anpassat för större skärmar och samspel med mus och tangentbord.

### Kortkommandon

Kortkommandona använder **⌘** (Command) på macOS och **Ctrl** på Windows och Linux. (Super-/Windows-tangenten är inte kopplad till något.)

| Kortkommando | Åtgärd |
|----------|--------|
| **⌘/Ctrl+Q** | Avsluta appen |
| **⌘/Ctrl+,** | Öppna inställningar |
| **⌘/Ctrl+1** | Byt till fliken Meddelanden |
| **⌘/Ctrl+2** | Byt till fliken Noder |
| **⌘/Ctrl+3** | Byt till fliken Karta |
| **⌘/Ctrl+4** | Byt till fliken Anslut |
| **⌘/Ctrl+/** | Öppna Om |

### Fönster och systemfält

- **Ändra fönstrets storlek** — det responsiva gränssnittet anpassar sig efter fönstrets mått
- **Systemfält** — när du stänger fönstret minimeras appen till systemfältet, så att mesh-nätet fungerar i bakgrunden, förutsatt att ikonen i fältet går att klicka på för att visa fönstret igen. På Linux krävs en skrivbordsmiljö med ett StatusNotifierItem-fält. Där det inte finns något sådant fält avslutas appen när du stänger den
- **Meny i systemfältet** — högerklicka på ikonen i systemfältet för **Visa MT_SW** eller **Avsluta**. När en nod är ansluten visar menyn även dess namn, olästa meddelanden och batterinivå
- **Antal olästa** — på macOS visar Dock-ikonen hur många meddelanden som är olästa
- **Fler fönster** — **Fönster → Öppna karta i nytt fönster** öppnar kartan i ett eget fönster, och **Öppna i panel** högst upp i en konversation eller i detaljerna för en nod gör detsamma för den skärmen
- **Fastnålade paneler** — **Fönster → Nåla fast panel** fäster **Telemetri**, **Nodspårare** eller **Spårväg** som ett litet fönster som ligger ovanpå andra appar. Knapparna högst upp på det tar bort **Alltid överst**, sänker opaciteten till 40 % och stänger fönstret
- **Ihågkommen layout** — fönster och paneler som är öppna när du avslutar appen visas på samma plats vid nästa start
- **Vakenhet** — datorn hålls vaken under en uppdatering av firmware och under en sökning i mesh-nätet som är inställd på att hålla enheten vaken, så länge skärmen för sökningen är öppen
- **Musinteraktion** — lägen för när muspekaren svävar över och vanlig skrivbordsnavigering

### Aviseringsinställningar

Skrivbordsappen har omkopplare i appen för att välja vilka aviseringar som visas. Du hittar dem i avsnittet **Aviseringar i appen** på sidan Inställningar: **Aviseringar för direktmeddelanden**, **Aviseringar om nya noder**, **Aviseringar om låg batterinivå**, **Aviseringar om reaktioner**, **Aviseringar om vägpunkter**, **Nodvakt (en nod är tyst)**, **Larmaviseringar** (meddelanden med klockan), **Meddelanden från radion** och **Aviseringar om uppdateringar**.

I Windows och macOS grupperas meddelandeaviseringar, en grupp per konversation.

## Inbyggd dokumentationsläsare

Skrivbordsappen har en inbyggd dokumentationsläsare, så att du snabbt kan komma åt hjälpen utan att lämna appen.

![Dokumentationsläsaren med innehållsförteckning](../../assets/screenshots/docs-browser_toc.png)

Läsaren söker bland sidtitlar och nyckelord i all dokumentation:

![Sökning i dokumentationsläsaren](../../assets/screenshots/docs-browser_search.png)

Enskilda dokumentationssidor visas med full formatering:

![En dokumentationssida](../../assets/screenshots/docs-browser_page.png)

## Bygga från källkoden

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Krav:
- Inget behöver installeras för JDK: wrapper-skriptet `./kotlin` laddar ner Kotlin Toolchain och skaffar sin egen JDK
- Inget Android SDK behövs för byggen som bara gäller skrivbordet

## Kända begränsningar

- Nedladdning av offline-grundkartor och lokala `.mbtiles`-arkiv finns inte på skrivbordet. Offline-terräng finns — se [Karta och vägpunkter](map-and-waypoints).
- Import av `.kml`/`.kmz`/GeoJSON-lager fungerar — se
  [Karta och vägpunkter](map-and-waypoints#kartlager). Egna nätverkskällor för kakel fungerar också — se
  [Karta och vägpunkter](map-and-waypoints#lägga-till-din-egen-kartkälla)
- Flödet för USB-underhåll — fabriksåterställning och uppgradering av bootloader för nRF52/RP2040 — finns bara på Android, och
  skrivbordsappen erbjuder det inte. Använd i stället [Web Flasher](https://flasher.meshtastic.org)
- Vissa Android-specifika funktioner (widgetar, vissa aviseringskanaler) finns inte
- Prestandan kan variera på svag hårdvara som kör Compose Desktop. Appen kan använda upp till 90 % av datorns RAM för sitt minne (assistentens modell och kartorna behöver utrymme); JVM tar bara det den faktiskt använder
- BLE-bindning stöds inte på skrivbordet (parkoppling fungerar utan bindning)

## Om appen inte startar

Varje start skriver en ny `startup.log` i MT_SW:s datamapp (den där appen sparar sina data). Den listar appens version, operativsystemet och de startsteg appen hann med. Om ett fel stoppar appen anger ett meddelande orsaken och filen.

Bifoga `startup.log` till din rapport i [ärendeloggen](https://github.com/MT-SW/MT_SW_APP/issues). Kopiera den innan du startar appen igen, eftersom nästa start ersätter den.

## Relaterade ämnen

- [Anslutningar](connections) — översikt över anslutningssätten
- [Uppdatering av firmware](firmware) — uppdatering via USB, BLE och Wi-Fi fungerar likadant som på Android
- [Karta och vägpunkter](map-and-waypoints) — grundkartor, lager, egna kakelkällor och vad skrivbordskartan inte kan
