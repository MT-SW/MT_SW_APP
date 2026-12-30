---
title: Nodemålinger
parent: Brukerveiledning
nav_order: 5
last_updated: 2026-12-26
description: Telemetri-paneler for hver mesh-node — enhetshelse, miljøsensorer, luftkvalitet, signalkvalitet, strøm, rutesporing og posisjonshistorikk.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Nodemålinger

Detaljskjermen for en node gir omfattende telemetri og målinger for hver node i meshnettet ditt.

## Vise målinger

1. Gå til **Noder**.
2. Trykk på noden du vil undersøke.
3. Scroll til seksjonen **Telemetri** og finn kategorien du vil ha — **Signalkvalitet**, **Enhetsmålinger**, **Miljømålinger**, **Luftkvalitetsmålinger**, **Strømmålinger**, **Posisjon**, og resten.
4. Trykk på oppdateringsknappen på en rad for å be noden om en fersk avlesning. Diagramknappen ved siden av åpner historikken for den kategorien, og vises når noden har rapportert den typen telemetri.

![Nodedetaljer — lokal enhet](../../assets/screenshots/nodes_detail_local.png)

Raden **Posisjon** utvides og viser posisjonsdata for noder som deler GPS:

![Innebygd posisjonsinnhold](../../assets/screenshots/nodes_position.png)

> ℹ️ **Merk:** Målinger er bare tilgjengelige når de er rapportert av den eksterne noden. Målinger oppdateres med intervallene som er satt i hver nodes telemetriinnstillinger.

## Enhetsmålinger

Grunnleggende driftsinformasjon rapportert av hver node:

| Måling | Beskrivelse |
|--------|-------------|
| Batterinivå | Gjeldende batteriprosent |
| Spenning | Batterispenningsavlesning |
| ChUtil | Prosentandel av lokal luftetid i bruk |
| AirUtil | Prosentandel av den siste timen som denne noden brukte til sending |
| Oppetid | Tid siden siste omstart |

Enhetsmålinger har ingen kort på nodedetaljskjermen. Bruk diagramknappen på raden for å åpne skjermen Enhetsmålinger, der batterinivå, spenning, ChUtil og AirUtil tegnes over tid, og hver avlesning — oppetid inkludert — vises i en liste med tidsstempel under. Velg et tidsrom øverst på skjermen, og bruk lagreikonet i topplinjen for å eksportere den synlige historikken som CSV.

Diagrammer, lister og eksporter av telemetri omfatter de nyeste 10 000 målingene pakkeloggen har for en node. Utover det sier **All** (Alle) fra om det under tidsrammene.

> 💡 **Tips:** Der en kategori viser kort — Environment, Air Quality og Power — trykk og hold på et kort for å kopiere verdien til utklippstavlen. På et diagramskjerm kan du klype for å zoome tidsaksen. Et brudd i en linje betyr at noden var stille lenger enn vanlig, og en prikk er en måling med brudd på begge sider.

## Miljømålinger

Data fra miljøsensorer (krever kompatibel maskinvare):

| Måling | Eksempler på sensorer |
|--------|-----------------------|
| Temperatur | BME280, BME680, SHT31 |
| Luftfuktighet | BME280, BME680, SHT31 |
| Lufttrykk | BME280, BMP280 |
| Gassmotstand | BME680 |
| IAQ (luftkvalitet) | BME680 |

Miljømålinger vises over tid, ett diagram per enhet, stablet: temperatur, luftfuktighet, trykk, og hver annen måling noden rapporterer, får sitt eget diagram med enheten på Y-aksen. Luftfuktighet og jordfuktighet går fra 0 til 100 %. En enhet uten data får ikke diagram. Gassmotstand er i kΩ og er av mens noden rapporterer IAQ, som beregnes av den. Trykk på brikken for å vise den.

BME680-indeksen **IAQ (innendørs luftkvalitet)** er en enkelt verdi på 0–500+ utledet fra gassmotstand, vist mot en skala med sju bånd. Hvert bånd har en farge og en etikett:

| IAQ | Etikett |
|-----|---------|
| 0–50 | Utmerket |
| 51–100 | Bra |
| 101–150 | Lett forurenset |
| 151–200 | Moderat forurenset |
| 201–250 | Sterkt forurenset |
| 251–350 | Svært forurenset |
| 351 og over | Ekstremt forurenset |

IAQ-diagrammet skraverer disse båndene bak linjen.

På en nodes detaljskjerm går flisen **IAQ** foran miljøavlesningene. Den viser verdien med båndetiketten, for eksempel **120 (Lett forurenset)**, i båndets farge, med en gradientlinje som viser hvor verdien ligger på skalaen. Trykk på den for å åpne forklaringen.

![IAQ-forklaring som viser de sju båndene med farger](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Tips:** Miljømålinger krever en sensor koblet til den eksterne noden. Ikke alle noder rapporterer miljødata. Se [Telemetri og sensorer](telemetry-and-sensors) for en fullstendig liste over støttede sensorer.

## Luftkvalitetsmålinger

Luftkvalitet er en egen målevisning for noder utstyrt med en sensor for partikler, gassindeks eller CO₂. Den er **atskilt fra BME680-IAQ-avlesningen** oppført under Miljømålinger — IAQ er en enkelt indeks utledet fra gassmotstand, mens visningen Luftkvalitet tegner partikkel-, VOC-, NOx- og CO₂-målingene.

Indeksene kommer først, deretter CO₂, deretter de rå partikkelavlesningene: AQI, VOC-indeks, NOx-indeks, CO₂, PM2.5, PM1.0, PM10.

| Måling | Enhet | Beskrivelse |
|--------|-------|-------------|
| AQI | EPA-indeks | EPA **NowCast**-AQI beregnet fra nodens nylige PM2.5-historikk, med en fargekodet alvorlighetsetikett og en gradientlinje. Avlesninger gjennomsnittes per klokketime, slik EPA gjør, og AQI vises mens 2 av de siste 3 klokketimene har en avlesning |
| VOC-indeks | 1–500 | Sensirion VOC-indeks (SGP40, SGP41, SEN5x): **Normal** opptil 100, **Moderat** opptil 250, **Høy** opptil 400, **Svært høy** over det, med en gradientlinje |
| NOx-indeks | 1–500 | Sensirion NOx-indeks (SGP41, SEN5x): **Normal** opptil 20, **Moderat** opptil 150, **Høy** opptil 300, **Svært høy** over det, med en gradientlinje |
| CO₂ | ppm | Konsentrasjon av karbondioksid |
| PM2.5 | µg/m³ | Partikler opptil 2,5 mikrometer |
| PM1.0 | µg/m³ | Partikler opptil 1,0 mikrometer |
| PM10 | µg/m³ | Partikler opptil 10 mikrometer |
| CO₂-temperatur | °C / °F | Temperatur rapportert av CO₂-sensoren selv (f.eks. SCD4x) |
| CO₂-luftfuktighet | % | Relativ luftfuktighet rapportert av CO₂-sensoren |

CO₂-målinger er fargekodet etter alvorlighetsgrad, slik at du kan lese luftkvaliteten med et blikk. Mørk modus bruker lysere nyanser av de samme fargene:

| Bånd | CO₂-område (ppm) | Farge |
|------|-----------------|-------|
| Bra | < 1000 | Grønn |
| Tett | < 2000 | Gul |
| Dårlig | < 5000 | Oransje |
| Utrygt | < 30000 | Rød |
| Evakuer | ≥ 30000 | Mørk rød |

![Luftkvalitetsavlesninger med fargekodet CO₂-alvorlighet](../../assets/screenshots/node-metrics_air_quality.png)

Raden **Luftkvalitetsmålinger** står alltid på nodedetaljskjermen; diagramknappen vises når noden har rapportert luftkvalitetstelemetri. Fra visningen Luftkvalitet kan du:

- Velge et **tidsrom** for diagrammene. Partikkelavlesninger deler én akse skalert slik at nullavlesninger forblir synlige, og CO₂ har sin egen akse til høyre, så den ikke flater ut de andre.
- Filtrer med **målebrikker** — bare mål som har data vises. Når loggen har en AQI, starter diagrammet med indeksene og CO₂, og partikkelmålingene holdes utenfor diagrammet og utenfor loggoppføringene som har en AQI. Med AQI, VOC, NOx eller CO₂ alene i diagrammet skraverer alvorlighetsbåndene bakgrunnen. En brikke du slår på eller av, forblir slik neste gang du åpner visningen; brikkene i Environment-diagrammets forklaring fungerer på samme måte.
- Trykke på flisen **AQI**, **VOC-indeks** eller **NOx-indeks** på nodens detaljskjerm for å åpne forklaringen.
- **Oppdater / be om** den nyeste luftkvalitetstelemetrien.
- **Eksporter til CSV** for analyse i et regneark.

Se [Telemetri og sensorer](telemetry-and-sensors) for støttet luftkvalitetsmaskinvare.

## Signalkvalitet

Informasjon om radiosignalkvalitet:

| Måling | Beskrivelse |
|--------|-------------|
| SNR | Signal-til-støy-forhold (høyere er bedre) |
| RSSI | Mottatt signalstyrkeindikator (nærmere 0 er bedre) |
| Støygulv | Lokal bakgrunnsstøy i RF i dBm (mer negativ er roligere) |

### Referanse for signalkvalitet

Signalkvaliteten vurderes ut fra **SNR i forhold til den aktive LoRa-modemforhåndsinnstillingens demoduleringsgulv**, ikke ut fra faste grenser — en gitt SNR betyr ulike ting på ulike forhåndsinnstillinger (for eksempel rangeres −16 dB som Bra på Long Fast, men Ingen på Short Fast). Når både RSSI og en avlesning av støygulvet er tilgjengelig, vurderer appen også forskjellen mellom dem mot forhåndsinnstillingens grense og bruker den dårligste vurderingen. Ellers er RSSI bare visning. I tabellen er *grense* forhåndsinnstillingens SNR-grense.

| Kvalitet | Kriterium |
|---------|----------|
| Bra | SNR over forhåndsinnstillingens grense |
| Greit | mindre enn 5,5 dB under grensen |
| Dårlig | 5,5 dB til 7,5 dB under grensen |
| Ingen | mer enn 7,5 dB under grensen |

Se [Forstå signalmåleren](signal-meter) for den fullstendige forklaringen.

Lokal statistikk fra den tilkoblede noden vises også i Signal Quality når den finnes. Disse loggene inkluderer støygulv, trafikkteller, relételler, antall noder på nett og oppetid. Støygulvdiagrammet bruker en stiplet referanselinje ved −85 dBm for å avgjøre om RF-miljøet er travelt. Der SNR vises i diagram, markerer merkede linjer hvor vurderingene Good, Fair og Bad starter for din LoRa-forhåndsinnstilling.

- **Be om** — be den tilkoblede noden om en fersk telemetrirapport for lokal statistikk
- **Tøm** — fjern loggene for lokal statistikk for den noden
- **Lagre** — eksporter den synlige historikken for lokal statistikk som CSV

## Strømmålinger

Telemetri for strømstyring (krever INA-sensor eller kompatibel maskinvare):

| Måling | Beskrivelse |
|--------|-------------|
| Spenning | Spenningsavlesning per kanal |
| Strøm | Trekk per kanal, i milliampere |

Nodedetaljskjermen viser et kort for hver kanal som har rapportert data, opptil åtte, under navnet du ga kanalen eller **Kanal** *N*. En kanal som bare har rapportert spenning eller bare strøm, viser bare den avlesningen. Diagramknappen på raden **Strømmålinger** åpner diagramskjermen. Den lister en brikke for hver kanal som har rapportert data, opptil åtte, og tegner den du velger. Bruk feltet for etikett under brikkene for å gi en kanal et eget navn, for eksempel Sol eller Batteri. Appen regner ikke ut en wattverdi fra spenning og strøm.

## Rutesporing

Rutesporing viser veien en melding tar gjennom meshnettet:

1. Fra seksjonen **Telemetri** på nodedetaljskjermen trykker du på oppdateringsknappen på raden **Rutesporing**. Du kan ikke spore din egen node. Appen sender høyst én rutesporing hvert 10. sekund, til en hvilken som helst node, og **Ruteporing** i nodelistens meny ved langt trykk deler den nedkjølingen.
2. Appen sender en rutesporingsforespørsel til målnoden. Forespørselen viser **Venter på svar** i historikken til den er avgjort.
3. Resultater viser hvert hopp med SNR.

Ringen på rutesporingsknappen viser sekundene igjen til neste forespørsel er tillatt, og **Ruteporing** i nodelisten viser **Ruteporing om** *N* **s** over den samme ventetiden.

### Lese resultater fra rutesporing

En rutesporing er en rundtur, så hvert lagret resultat har et antall hopp i hver retning, **Hopp videre** og **Hopp tilbake**, pluss tiden for **Rundtur** i sekunder. Et resultat merket **Direkte** nådde målet uten noen repeater imellom. Trykk på et resultat for å lese ruten sporet mot målet og ruten sporet tilbake til deg, med SNR for hvert hopp. Visningen tilbyr **Vis på kart**, som tegner samme vei med ruten mot målet heltrukket og ruten tilbake til deg stiplet, så lenge start- og målnoden begge har delt en posisjon.

En repeater som ikke registrerte seg selv i ruten, vises som **Ukjent hopp**, og en repeater din node ikke har noen oversikt over, vises som nodeID-en sin, for eksempel `!a1b2c3d4`. Et hopp der noden sist ble hørt over MQTT er merket `(MQTT)`.

Historikken beholder også rutesporinger som denne appen ikke ba om:

- **Observert** markerer et svar fra denne noden på en forespørsel gjort et annet sted, for eksempel startet fra din egen nodes skjerm. Den har antall hopp, men ingen rundturstid, og punktene i diagrammet er hule ringer.
- **Sporet av** *node* markerer en rutesporing den noden kjørte til din. Den viser innkommende rute med SNR for hvert hopp, men ingen rute tilbake, ingen rundtursttid og ingen kart, og den er utenfor diagrammet.

Et resultat merket **Ingen svar** betyr at målet ikke svarte innen to minutter, eller at meshnettet rapporterte at forespørselen ikke kunne leveres. Målet kan være utenfor rekkevidde, sovende eller konfigurert til ikke å svare. Vent til nedkjølingen på 10 sekunder er over og prøv igjen; hvis det fortsatt mislykkes, send først en direktemelding for å bekrefte at noden i det hele tatt kan nås.

Et resultat merket **Begrenset (rate limited)** betyr at noden din avslo forespørselen, fordi den sender én rutesporing hvert 10. sekund. Vent ut nedkjølingen og prøv igjen.

## Posisjonslogg

Diagramknappen på raden **Posisjon** åpner nodens posisjonshistorikk: sporet på et kart, og en liste over hver posisjonsrapport med breddegrad, lengdegrad, satellitter i sikte, høyde, fart, retning og tidsstempel. Fra topplinjen kan du:

- **Eksporter GPX** for å lagre sporet som en GPX-fil. Rapporter uten GPS-fiks utelates.
- Lagre listen som CSV.
- **Tøm** det registrerte sporet, etter bekreftelse. Dette kan ikke angres.
- Be en ekstern node om en fersk posisjon.

## Naboinfo

Viser hvilke noder en gitt node kan høre direkte, nyttig for å forstå meshtopologien. Raden **Naboinfo** vises når nodens nabolisten har nådd appen, eller mens modulen er på for din tilkoblede node. Loggen tegner antall naboer og gjennomsnittlig SNR for hver rapport, og lister hver rapport og hver forespørsel som ikke fikk svar. Se [Lokal meshoppdagelse](discovery#naboinfo) for å slå på modulen.

## Vertsmålinger

Noder som kjører MT_SW på en Linux-vert, for eksempel en Raspberry Pi, rapporterer vertens egen helse — ledig minne, ledig diskplass, belastningsgjennomsnitt for ett, fem og femten minutter, og hvor lenge verten har vært oppe. En belastningsstolpe er full ved en belastning på 1,00. Raden **Host Metrics** står alltid i listen; diagramknappen vises når noden har rapportert dem.

## PAX-målinger

En node som kjører PAX-tellermodulen rapporterer hvor mange Wi-Fi- og Bluetooth-enheter den så i nærheten, som et anslag på folkemengden, og tegner de to tallene sammen med summen av dem. Raden **PAX-målinger** står alltid oppført; diagramknappen vises når en node har rapportert dem. Tallene gjelder enheter, ikke personer.

## Relaterte emner

- [Noder](nodes) — nodeliste, filtrering og sortering
- [Telemetri og sensorer](telemetry-and-sensors) — støttede sensorer og konfigurasjon
- [Signalmåler](signal-meter) — hvordan signalkvalitet beregnes fra SNR og RSSI
- [Lokal meshoppdagelse](discovery) — detaljer om rutesporing og naboinfo
- [Enheter og språk](units-and-locale) — visningsformater for temperatur, avstand og fart
