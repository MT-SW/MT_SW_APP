---
title: Telemetri og sensorer
parent: User Guide
nav_order: 9
last_updated: 2026-11-15
description: Sensordata på mesh-nettet — støttede miljø-, luftkvalitets- og strømsensorer, samt veiledninger for oppsett og visning.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetri og sensorer

mesh-noder kan samle inn og dele sensordata på tvers av mesh-nettet. Telemetri gjør at noder med sensorer kan kringkaste miljø-, strøm- og enhetshelseinformasjon, som vises på nodedetaljskjermen og loggføres over tid.

## Enhetstelemetri

Alle mesh-noder rapporterer grunnleggende enhetstelemetri:

| Måling | Beskrivelse | Typisk område |
|--------|-------------|---------------|
| Battery Level | Ladeprosent | 0–100 % |
| Voltage | Batterispenning | 3,0–4,2 V (LiPo) |
| ChUtil | % av lokal lufttid i bruk | 0–100 % |
| AirUtil | % av den siste timen denne noden har sendt | 0–100 % |
| Uptime | Sekunder siden siste oppstart | Varierer |

## Miljøsensorer

Støttede miljøsensorer:

### Temperatur og luftfuktighet

| Sensor | Temperatur | Luftfuktighet | Trykk | Merknader |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Anbefalt, alt-i-ett |
| BME680 | ✓ | ✓ | ✓ | Legger til gassmotstand/IAQ |
| SHT31 | ✓ | ✓ | — | Høy nøyaktighet |
| MCP9808 | ✓ | — | — | Presis temperatur |
| LPS22 | — | — | ✓ | Bare trykk |

### Luftkvalitet

| Sensor | Måling | Merknader |
|--------|--------|-----------|
| BME680 | Gassmotstand / IAQ | Flyktige organiske forbindelser |
| PMSA003I | PM1.0, PM2.5, PM10 | Se [Luftkvalitetsmålinger](#luftkvalitetsmålinger) |
| SEN55 | PM, VOC, NOx, temperatur, luftfuktighet | Flersensor. Dens VOC- og NOx-indekser vises som kort og diagramserier |
| SEN6x | PM, CO₂, temperatur, luftfuktighet | Statusregisteret eksporteres alltid; når det melder en feil (vifte, RH&T, gass, CO₂, HCHO eller PM), vises feilnavnene som et Sensor Status-kort og på hver luftkvalitetslogg-linje |

### Jord

| Måling | Enhet | Merknader |
|--------|-------|-----------|
| Soil Temp | °C / °F | Rapporteres sammen med jordfuktighet fra jordsonder |
| Soil Moist | % | Volumetrisk vanninnhold |

Begge vises som infokort på nodedetaljskjermen, ved siden av de andre miljøavlesningene.

Jordsonde- og vannkvalitetssonde-kjemi (pH, konduktivitet, saltholdighet, NPK, oppløst oksygen, ORP, turbiditet, nitrat, ammonium, oksygenbehov, solinnstråling) vises som en rad med **Soil & Water**-infokort på nodedetaljskjermen så snart en node rapporterer noe av det, og er tatt med i eksporten av nodedatabasen. Den har ingen diagram- eller loggskjerm, og raden har ingen knapp for å be om data.

### Lys og UV

| Sensor | Måling |
|--------|--------|
| OPT3001 | Omgivende lys (lux) |
| VEML7700 | Omgivende lys (lux) |
| LTR390 | UV-indeks |

### Vær og andre avlesninger

| Måling | Enhet | Hvor den vises |
|--------|-------|----------------|
| Vindhastighet | km/t eller mph | Kort og diagram. Sensorer rapporterer meter per sekund; appen konverterer til enheten du har valgt, og diagrammet bruker samme enhet som kortet |
| Vindretning, vindkast og vindstille | grader, km/t eller mph | Listet med hver avlesning på skjermen Environment Metrics; ikke i diagram |
| Nedbør, siste time og siste 24 timer | mm eller in | Listet med hver avlesning på skjermen Environment Metrics; ikke i diagram |
| Lyn, slag siste time og stormavstand | antall, km eller mi | Kort og listet med hver avlesning på skjermen Environment Metrics; ikke i diagram. Fra en AS3935-detektor. Stormavstand er alltid i km eller mi, siden detektoren oppgir hele kilometer |
| Stråling | µR/h | Kort og diagram |
| Vekt | kg eller lb | Bare kort — lastceller, for eksempel en bikubevekt |
| Avstand | mm eller in | Bare kort — vannstand, fra en avstandssensor |
| Duggpunkt | °C eller °F | Bare kort — beregnet fra temperatur og luftfuktighet |
| 1-Wire-temperatur | °C eller °F | Kort og diagram, opptil åtte DS18B20-lignende prober |
| ADC-spenning | V | Kort og diagram, opptil åtte rå analoge kanaler |

## Strømmålinger

Noder med INA-serie strømsensorer kan rapportere:

| Måling | Beskrivelse |
|--------|-------------|
| Voltage | Spenningsavlesning per kanal |
| Current | Strømtrekk per kanal, i mA |

Nodedetaljskjermen viser skrivebeskyttede kort for hver kanal som har rapportert data, opptil åtte. Bruk diagramknappen på raden **Power Metrics** for å åpne diagramskjermen, som viser en brikke for hver kanal som har rapportert data — opptil åtte — og tegner den du velger. Gi kanalen nytt navn der, i etikettfeltet under brikkene, til noe som Solar eller Battery. Det finnes ingen egen wattavlesning; appen tegner spenning og strøm, og beregner ikke effekt fra dem.

Nyttig for å overvåke solladning eller batterihelse på fjerntliggende noder.

## Konfigurere telemetri

1. Gå til **Settings → Module configuration → Telemetry**.
2. Hver måle-gruppe har sin egen bryter og sitt eget intervall:
   - **Device Metrics** — batteri, spenning, oppetid, ChUtil og AirUtil. Bryteren **Broadcast Device Metrics** vises bare på fastvare 2.7.13 og nyere. Når den er av, slutter noden å kringkaste disse målingene til mesh-nettet, men sender dem fortsatt til den tilkoblede appen; på eldre fastvare kan du endre intervallet, men ikke stoppe kringkastingen
   - **Environment Metrics** — temperatur, luftfuktighet, trykk og de andre sensoravlesningene
   - **Air Quality Metrics** — partikkel- og CO₂-avlesninger
   - **Power Metrics** — spennings- og strømavlesninger per kanal

   Environment har en ekstra bryter, **Show on device screen**, for å vise avlesningene på nodens egen
   skjerm, og **Display Fahrenheit** for å vise temperaturene der i Fahrenheit. Power har
   **Power Screen** til samme formål.

### Velge intervall

Dette er veiledende verdier, ikke faste tidsplaner. På et overbelastet mesh-nett går fastvaren automatisk over til lengre
intervaller basert på hvor mange noder som er på nett, så du trenger ikke å justere dem manuelt etter nettstørrelse.
Forleng dem bevisst bare for å spare batteri.


## Luftkvalitetsmålinger

Noder med partikkel- eller CO₂-sensorer rapporterer luftkvalitetsdata:

| Måling | Enhet | Beskrivelse |
|--------|-------|-------------|
| PM1.0 | µg/m³ | Ultrafine partikler |
| PM2.5 | µg/m³ | Fine partikler |
| PM10 | µg/m³ | Grove partikler |
| VOC Index | 1–500 | Flyktige organiske forbindelser, fra en Sensirion SGP40, SGP41 eller SEN5x |
| NOx Index | 1–500 | Nitrogenoksider, fra en Sensirion SGP41 eller SEN5x |
| CO₂ | ppm | Karbondioksidkonsentrasjon |

CO₂-sensorer som SCD4x rapporterer også sin egen temperatur og luftfuktighet, som vises sammen med avlesningene over. Fra PM2.5-historikken utleder appen i tillegg en **EPA NowCast AQI**-verdi.

CO₂-avlesningen er fargekodet etter alvorlighet (Good → Stuffy → Poor → Unsafe → Evacuate). Se [Node Metrics — Air Quality](node-metrics#luftkvalitetsmålinger) for de nøyaktige ppm-områdene, fargene og AQI-detaljene.

Luftkvalitetsdata kan vises som infokort på nodedetaljskjermen, tegnes over tid og eksporteres til CSV.

## Vise telemetri

1. Gå til **Nodes** og velg en node.
2. Seksjonen **Telemetry** viser en rad for hver måletype — Device, Environment, Air Quality, Power, Host, PAX og resten — enten noden har rapportert den eller ikke. En rad fylles med avlesninger og får en diagramknapp når noden har sendt den typen telemetri. En tom rad betyr at ingenting har kommet, ikke at sensoren mangler. **Soil & Water** er unntaket: raden vises bare etter at noden har rapportert jord- eller vannavlesninger.
3. Bruk diagramknappen på en rad for å åpne historikken for den måletypen, der du kan velge tidsramme. Skjermene Device, Environment, Air Quality, Power, Signal Quality og Position eksporterer også avlesningene sine til CSV.

![Node detail screen with the telemetry chart action menu open](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Feilsøking

- **Ingen miljødata vises?** Fjernnoden må ha en fysisk sensor koblet til (f.eks. BME280 på I2C). Enhetstelemetri (batteri, oppetid) er alltid tilgjengelig, men miljømålinger krever maskinvare.
- **Utdaterte avlesninger?** Sjekk rapporteringsintervallet — svært lange intervaller (7200 s og mer) betyr at data oppdateres sjelden. Kontroller også at fjernnoden fortsatt er på nett.
- **Sensorkonflikt på I2C-bussen?** Noen sensorer deler I2C-adresser. Hvis du har flere sensorer på samme buss, sjekk om adressene kolliderer i nodens serielle feilsøkingsutdata.

## Relaterte emner

- [Node Metrics](node-metrics) — vis telemetridata på nodedetaljskjermen
- [Settings — Modules & Admin](settings-module-admin) — konfigurasjon av telemetrimodulen
- [Units & Locale](units-and-locale) — visningsenheter for temperatur og trykk
