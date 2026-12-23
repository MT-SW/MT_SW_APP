---
title: Slik fungerer MT_SW-signalmåleren
parent: User Guide
nav_order: 15
last_updated: 2026-10-21
description: Hvordan signalmåleren vurderer kvalitet ut fra SNR i forhold til LoRa-modemets preset — spredt spektrum, presets, og hva stolpene egentlig betyr.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Slik fungerer MT_SW-signalmåleren

Signalmåleren — stolpene eller statusfargen ved siden av en node — beregnes annerledes enn stolpene på en mobiltelefon eller Wi-Fi-ruter. Denne siden forklarer hva den måler, og hvorfor den samme avlesningen kan bety noe annet på et annet preset.

## RSSI og SNR

Hver gang LoRa-radioen mottar en melding, rapporterer den to målinger:

- **RSSI (Received Signal Strength Indicator)** — den rå effekten som treffer antennen.
- **SNR (Signal-to-Noise Ratio)** — hvor mye signalet ligger over bakgrunnsstøyen.

> 💡 **Tips:** Tenk på RSSI som hvor høyt en venn snakker, og SNR som hvor lett du kan plukke ut stemmen hans fra støyen i rommet. En venn som roper på en rockekonsert kan være høylydt (høy RSSI) men uforståelig (dårlig SNR), mens en hvisking i et stille bibliotek er svak (lav RSSI) men helt klar (god SNR).

## Avkoding under støygulvet

Vanlige radioer som FM eller Wi-Fi mister et signal til statisk når bakgrunnsstøyen er høyere enn det (negativ SNR). LoRas spredt spektrum-modulasjon gjør at radioen kan hente ut et signal fra støyen selv når støyen er sterkere, så negative SNR-verdier er vanlige og forventede på LoRa — for eksempel betyr −10 dB at signalet er 10 desibel svakere enn bakgrunnsstøyen.

Hvert modem-preset har en SNR-grense: den laveste SNR der det presetet fortsatt kan avkode en melding. Tregere presets tåler et svakere, mer støyende signal (en mer negativ grense, lengre rekkevidde); raskere presets trenger et sterkere signal (en mindre negativ grense, kortere rekkevidde).

## Vurdering av signalkvalitet

Appen vurderer signalkvaliteten (None, Bad, Fair eller Good) ut fra SNR i forhold til den aktive presetets SNR-grense. Når både RSSI og en støygulv-avlesning er tilgjengelig, vurderer den også forskjellen mellom dem mot grensen og bruker den verste vurderingen. Ellers brukes bare SNR.

Med en manuell LoRa-konfigurasjon (uten preset) hentes gulvet fra konfigurasjonens spredningsfaktor (SF), på samme måte som for presetet med samme SF. De smale og lette båndene har egne grenser (smal fra -3/-7/-12 dB ved SF7, lett fra -5/-10/-15 dB ved SF9), som senkes med 2,5 dB for hver høyere SF.

Fordi vurderingen er relativ til presetet, vurderes samme SNR forskjellig på ulike presets. En SNR på −16 dB vurderes som Good på Long Fast (SNR-grense −17,5 dB), men None på Short Fast (SNR-grense −7,5 dB). La `limit` være den aktive presetets SNR-grense:

| Nivå | Stolper | Kriterium | Betydning |
|-------|---------|-----------|-----------|
| Good | Full | SNR over `limit` | Komfortabelt over demodulasjonsgulvet — en sunn forbindelse. |
| Fair | 3 | mindre enn 5,5 dB under `limit` | Kan avkodes, men nærmer seg gulvet. |
| Bad | 2 | 5,5 dB til 7,5 dB under `limit` | På kanten av det presetet kan gjenopprette. |
| None | 1 | mer enn 7,5 dB under `limit` | Langt under presetets gulv; flere pakker fra denne noden går sannsynligvis tapt. |

Ikonet blir aldri tomt, så tell stolpene nøye: én stolpe betyr None, ikke en svak men brukbar forbindelse, og Good er en solid kile i stedet for et sett med stolper. Et grått ikon med tre stolper merket Unknown er en annen tilstand igjen — pakken hadde ingen SNR-måling i det hele tatt, noe som ikke er det samme som å måle og finne at den er for svak.

> ℹ️ **Merk:** Traceroute- og naboinfo-farger for SNR bruker også den aktive presetets grenser. RSSI-teksten har egne styrkefarger: grønn over −115 dBm, gul over −120 dBm, oransje over −126 dBm, og rød ved eller under −126 dBm.

## Finne lokal interferens

En god RSSI kombinert med en vurdering på én eller to stolper (None eller Bad) peker mot lokal interferens, ikke avstand. En billig strømforsyning, en støyende datamaskin eller en sender i nærheten kan skape nok statisk til å drukne et ellers sterkt signal.

## Hvor signalinformasjon vises

I appen vises signaldata flere steder:

- **Nodeliste** — et signalstolpe-ikon, bare for noder din node hørte direkte over LoRa. En node nådd via en repeater viser i stedet antall hopp, fordi SNR-en din node målte, beskriver det siste hoppet, ikke hele veien
- **Nodedetaljer** — SNR, RSSI og kvalitetsordet i kortet **Details** øverst på skjermen
- **Traceroute** — signalkvalitet per hopp for hver repeater-node
- **Signal Quality** — historisk SNR- og RSSI-data i måledigrammene

![Node list entry showing a Good signal rating: 12.5 dB SNR, −42 dBm RSSI, and the green signal-strength icon](../../assets/screenshots/nodes_signal_info.png)

## Relaterte emner

- [Nodes](nodes) — der signalstolpene vises i nodelisten
- [Node Metrics](node-metrics) — SNR/RSSI-historikk og referanse for signalkvalitet per node
- [Settings — Radio & User](settings-radio-user) — modem-presets og deres SNR-grenser
