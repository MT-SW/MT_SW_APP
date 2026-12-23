---
title: Telemetri & sensorer
parent: Användarguide
nav_order: 9
last_updated: 2026-11-15
description: Sensordata på meshnätet — stödda miljö-, luftkvalitets- och effektsensorer, samt guider för konfiguration och visning.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetri & sensorer

Mesh-noder kan samla in och dela sensordata över meshnätet. Telemetri gör det möjligt för noder med sensorer att sända miljö-, effekt- och enhetshälsoinformation, som syns på nodens detaljskärm och loggas över tid.

## Enhetstelemetri

Alla mesh-noder rapporterar grundläggande enhetstelemetri:

| Mätvärde | Beskrivning | Typiskt intervall |
|--------|-------------|---------------|
| Batterinivå | Laddningsprocent | 0–100 % |
| Spänning | Batteriets spänning | 3,0–4,2 V (LiPo) |
| ChUtil | % av den lokala lufttiden som används | 0–100 % |
| AirUtil | % av den senaste timmen som noden har sänt | 0–100 % |
| Drifttid | Sekunder sedan senaste start | Varierar |

## Miljösensorer

Stödda miljösensorer:

### Temperatur & luftfuktighet

| Sensor | Temperatur | Luftfuktighet | Tryck | Anmärkning |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Rekommenderas, allt i ett |
| BME680 | ✓ | ✓ | ✓ | Lägger till gasmotstånd/IAQ |
| SHT31 | ✓ | ✓ | — | Hög noggrannhet |
| MCP9808 | ✓ | — | — | Precisionstemperatur |
| LPS22 | — | — | ✓ | Endast tryck |

### Luftkvalitet

| Sensor | Mätvärde | Anmärkning |
|--------|--------|-------|
| BME680 | Gasmotstånd / IAQ | Flyktiga organiska ämnen |
| PMSA003I | PM1.0, PM2.5, PM10 | Se [Mätvärden för luftkvalitet](#mätvärden-för-luftkvalitet) |
| SEN55 | PM, VOC, NOx, temp, luftfuktighet | Flersensor. Dess index för VOC och NOx visas som kort och diagramserier |
| SEN6x | PM, CO₂, temp, luftfuktighet | Dess statusregister exporteras alltid; när det rapporterar ett fel (fläkt, RH&T, gas, CO₂, HCHO eller PM) visas felnamnen som ett kort för Sensorstatus och på varje loggpost för luftkvalitet |

### Mark

| Mätvärde | Enhet | Anmärkning |
|--------|------|-------|
| Markens temperatur | °C / °F | Rapporteras tillsammans med markfuktighet av markprober |
| Markfuktighet | % | Volymetrisk vatteninnehåll |

Båda visas som informationskort på nodens detaljskärm, bredvid de övriga miljövärdena.

Kemiska värden från markprober och vattenkvalitetssonder (pH, konduktivitet, salthalt, NPK, löst syre, ORP, grumlighet, nitrat, ammonium, syrebehov, solinstrålning) visas som en rad **Mark & vatten** med informationskort på nodens detaljskärm så snart en nod rapporterar något av dem, och ingår i exporten av noddatabasen. Det finns ingen diagram- eller loggskärm för dem, och raden har ingen begärningsknapp.

### Ljus & UV

| Sensor | Mätvärde |
|--------|--------|
| OPT3001 | Omgivande ljus (lux) |
| VEML7700 | Omgivande ljus (lux) |
| LTR390 | UV-index |

### Väder och övriga avläsningar

| Mätvärde | Enhet | Var det visas |
|--------|--------|------------------|
| Vindhastighet | km/h eller mph | Kort och diagram. Sensorer rapporterar meter per sekund; appen omvandlar för att matcha din enhetsinställning, och diagrammet använder samma enhet som kortet |
| Vindriktning, byar och lägsta vind | grader, km/h eller mph | Listas med varje avläsning på skärmen Miljömätvärden; ingen diagram |
| Nederbörd, senaste timmen och senaste 24 timmarna | mm eller in | Listas med varje avläsning på skärmen Miljömätvärden; ingen diagram |
| Blixtar, slag senaste timmen och åskavståndet | antal, km eller mi | Kort och listas med varje avläsning på skärmen Miljömätvärden; ingen diagram. Från en AS3935-detektor. Åskavståndet anges alltid i km eller mi, eftersom detektorn upplöser hela kilometer |
| Strålning | µR/h | Kort och diagram |
| Vikt | kg eller lb | Endast kort — lastceller, till exempel en bikupsvåg |
| Avstånd | mm eller in | Endast kort — vattennivå, från en avståndssensor |
| Daggpunkt | °C eller °F | Endast kort — beräknad från temperatur och luftfuktighet |
| 1-Wire-temperatur | °C eller °F | Kort och diagram, upp till åtta DS18B20-liknande prober |
| ADC-spänning | V | Kort och diagram, upp till åtta råa analoga kanaler |

## Effektmätvärden

Noder med INA-serien av effektsensorer kan rapportera:

| Mätvärde | Beskrivning |
|--------|-------------|
| Spänning | Spänningsavläsning per kanal |
| Ström | Strömuttag per kanal, i mA |

Nodens detaljskärm visar skrivskyddade kort för varje kanal som rapporterat data, upp till åtta. Använd diagramknappen på raden **Effektmätvärden** för att öppna diagramskärmen, som visar en bricka för varje kanal som rapporterat data — upp till åtta — och ritar diagram för den du väljer. Byt namn på en kanal där, i etikettfältet under brickorna, till något som Sol eller Batteri. Det finns ingen separat effektavläsning i watt; appen ritar spänning och ström, och beräknar inte effekt utifrån dem.

Användbart för att övervaka solladdning eller batteriets hälsa på avlägsna noder.

## Konfigurera telemetri

1. Gå till **Inställningar → Modulkonfiguration → Telemetri**.
2. Varje mätvärdesgrupp har sin egen omkopplare för aktivering och sitt eget intervall:
   - **Enhetsmätvärden** — batteri, spänning, drifttid, ChUtil och AirUtil. Dess omkopplare, **Sänd enhetsmätvärden**, visas bara på firmware 2.7.13 och senare. När den är av slutar noden sända dessa mätvärden till meshnätet men skickar dem fortfarande till den anslutna appen; på äldre firmware kan du ändra intervallet men inte stoppa sändningen
   - **Miljömätvärden** — temperatur, luftfuktighet, tryck och de övriga sensoravläsningarna
   - **Mätvärden för luftkvalitet** — partikel- och CO₂-avläsningar
   - **Effektmätvärden** — spänning och ström per kanal

   Miljö har en extra omkopplare, **Visa på enhetens skärm**, för att visa sina värden på nodens egen
   skärm, och **Visa Fahrenheit** för att visa dess temperaturer där i Fahrenheit. Effekt har
   **Effektskärm** för samma syfte.

### Välja ett intervall

Dessa är nominella värden, inte hårda scheman. I ett trängt mesh backar firmware automatiskt till längre intervall
baserat på hur många noder som är online, så du behöver inte justera dem för hand efter meshets storlek.
Förläng dem medvetet bara för att spara batteri.


## Mätvärden för luftkvalitet

Noder med partikel- eller CO₂-sensorer rapporterar data om luftkvalitet:

| Mätvärde | Enhet | Beskrivning |
|--------|------|-------------|
| PM1.0 | µg/m³ | Ultrafina partiklar |
| PM2.5 | µg/m³ | Fina partiklar |
| PM10 | µg/m³ | Grova partiklar |
| VOC-index | 1–500 | Flyktiga organiska ämnen, från en Sensirion SGP40, SGP41 eller SEN5x |
| NOx-index | 1–500 | Kväveoxider, från en Sensirion SGP41 eller SEN5x |
| CO₂ | ppm | Koldioxidkoncentration |

CO₂-sensorer som SCD4x rapporterar också sin egen temperatur och luftfuktighet, som visas bredvid avläsningarna ovan. Från historik för PM2.5 härleder appen dessutom ett värde för **EPA NowCast AQI**.

CO₂-avläsningen färgkodas efter allvarlighetsgrad (Bra → Instängt → Dåligt → Osäkert → Utrymm). Se [Nodmätvärden — Luftkvalitet](node-metrics#luftkvalitetsmätvärden) för de exakta ppm-intervallen, färgerna och AQI-detaljerna.

Luftkvalitetsdata kan visas som informationskort på nodens detaljskärm, ritas som diagram över tid och exporteras till CSV.

## Visa telemetri

1. Gå till **Noder** och välj en nod.
2. Avsnittet **Telemetri** listar en rad för varje mätvärdestyp — Enhet, Miljö, Luftkvalitet, Effekt, Värd, PAX och de övriga — oavsett om noden har rapporterat den eller inte. En rad fylls med avläsningar och får en diagramknapp när noden har skickat den sortens telemetri. En tom rad betyder att ingenting har kommit, inte att sensorn saknas. **Mark & vatten** är undantaget: dess rad visas först när noden rapporterar mark- eller vattenvärden.
3. Använd diagramknappen på en rad för att öppna den mätvärdets historik, där du kan välja en tidsram. Skärmarna för Enhet, Miljö, Luftkvalitet, Effekt, Signalkvalitet och Position exporterar också sina avläsningar som CSV.

![Nodens detaljskärm med menyn för telemetridiagram öppen](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Felsökning

- **Ingen miljödata visas?** Fjärrnoden behöver en fysisk sensor ansluten (t.ex. BME280 på I2C). Enhetstelemetri (batteri, drifttid) finns alltid tillgänglig, men miljömätvärden kräver hårdvara.
- **Gamla avläsningar?** Kontrollera rapporteringsintervallet — mycket långa intervall (7200 s+) betyder att data uppdateras sällan. Kontrollera också att fjärrnoden fortfarande är online.
- **Sensorkonflikt på I2C-bussen?** Vissa sensorer delar I2C-adresser. Om du har flera sensorer på samma buss, kontrollera om adresserna krockar i nodens seriella felsökningsutdata.

## Relaterade ämnen

- [Nodmätvärden](node-metrics) — visa telemetridata på nodens detaljskärm
- [Inställningar — Moduler & administration](settings-module-admin) — konfiguration av telemetrimodulen
- [Enheter & språkinställning](units-and-locale) — visningsenheter för temperatur och tryck
