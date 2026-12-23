---
title: Enheter, måling og språk
parent: User Guide
nav_order: 16
last_updated: 2026-10-21
description: Hvordan appen formaterer temperatur, avstand, fart og andre målinger ut fra enhetens språk- og regioninnstillinger.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Enheter, måling og språk

MT_SW-appen viser automatisk temperaturer, avstander, farter og tider i enhetene enheten din er innstilt til. Hvis enhetens innstillinger ikke kan vise enhetene du vil ha, overstyrer en **Units**-innstilling i appen dem.

## Slik fungerer det

mesh-noder sender alltid data i **metriske enheter** (meter, °C, m/s, hPa osv.). Når appen mottar disse dataene, konverterer den dem og viser verdiene i det enhetssystemet enhetens språk- og regioninnstilling angir.

På Android bestemmes måleinnstillingene av systemets **Language & Region**-innstillinger. På desktop (JVM) bruker appen JVM-ens standard `Locale`.

Enheter følger enhetens **region**, ikke visningsspråket. Vanlige språk — som **English** i appens egen språkinnstilling eller Androids språk per app — beholder regionen enheten er satt til. Et valg som nevner en egen region, som **English (Canada)**, overstyrer den og tar med seg den regionens enheter. På Android 16+ overstyrer den systemomfattende innstillingen **Measurement system** regionen for avstand, fart og de andre målingene — men ikke for temperatur, som fortsatt følger regionen.

> 💡 **Tips:** Som standard er det ingenting å sette opp — endre systemets måleinnstillinger, så oppdateres alle skjermer i MT_SW automatisk. Hvis enheten din ikke tilbyr en fungerende region- eller måleinnstilling (noen produsenters versjoner gjør ikke det), sett i stedet **Settings → Units** i appen.

## Nodens egen skjerm er egen sak

**Settings → Device configuration → Display → Display Units** konfigurerer skjermen på noden, ikke appen. Innstillingen **12 Hour Clock** gjør det samme, og begge gjelder bare nodens skjerm. Temperatur på den skjermen har sin egen innstilling, **Display Fahrenheit**, i nodens Telemetry-modul. Se [Telemetry module reference](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) på meshtastic.org.

Hvis nodelisten din viser miles mens nodens skjerm viser kilometer, er dette grunnen: de to er satt de to stedene. Å endre nodens innstilling endrer aldri det appen viser. Se [Display Config](https://meshtastic.org/docs/configuration/radio/display) på meshtastic.org for alternativene på nodesiden.

## Temperatur

Temperaturverdier fra miljøsensorer sendes som **°C** og vises ut fra enhetens temperaturinnstilling.

![Environment metrics with temperature](../../assets/screenshots/nodes_environment_metrics.png)

| Din innstilling | Du ser |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Dette påvirker alle temperaturvisninger i appen: miljøtelemetri for noden, jordtemperatur, duggpunkt og aksene i telemetridiagrammene.

Temperatur følger lokalets **temperaturinnstilling**, uavhengig av avstandssystemet. Lokaler som blander systemer fungerer riktig — en telefon i Storbritannia viser miles for avstand, men **°C** for temperatur. På Android 14+ overstyrer innstillingen **Temperature** under regionale innstillinger (Settings → System → Languages → Regional preferences) lokalets standard.

## Avstand og høyde

Avstander mellom noder og GPS-høyder sendes som **meter**, og skaleres og konverteres automatisk.

![Distance info display](../../assets/screenshots/nodes_distance_info.png)

| Din innstilling | Kort avstand | Lang avstand | Høyde |
|---|---|---|---|
| Metric | 350 m | 2,5 km | 1 200 m |
| Imperial (US) | 1 148 ft | 1,6 mi | 3 937 ft |

Appen bruker naturlig skalering — korte avstander blir værende i meter eller fot, mens lengre avstander går over til kilometer eller miles automatisk.

### Hvor disse vises

- **Nodeliste** — avstand og retning til hver node
- **Nodedetaljer** — høyde, avstand fra din posisjon
- **Kart** — avstander til veipunkter, avstander mellom hopp i traceroute
- **Kompass** — avstand til valgt node

## Fart

GPS-bakkefarten vises i lokalets foretrukne fartsenhet.

| Din innstilling | Du ser |
|---|---|
| Metric | 12 km/t |
| Imperial (US) | 7 mph |

## Vind

Vindhastighet, vindkast og vindstille sendes av sensoren som **m/s** og konverteres for visning — appen viser enheten værvarsler bruker i regionen din, ikke den rå sensorenheten.

| Din innstilling | Du ser |
|---|---|
| Metric | 18,0 km/t |
| Imperial (US) | 11,2 mph |

Alle tre vises i samme enhet der de dukker opp: miljøseksjonen i nodedetaljene, miljøtelemetri-loggen og diagrammene.

## Vekt

Målinger fra en tilkoblet vekt sendes i **kg** og konverteres for visning.

| Din innstilling | Du ser |
|---|---|
| Metric | 1,50 kg |
| Imperial (US) | 3,31 lb |

## Nedbør

Nedbørsmålinger (summer for siste time og siste 24 timer) sendes som **mm** og konverteres for visning.

| Din innstilling | Du ser |
|---|---|
| Metric | 12,0 mm |
| Imperial (US) | 0,47 in |

## Enheter som aldri endres

Noen enheter er internasjonale standarder og vises likt uansett språk- og regioninnstilling:

| Måling | Enhet | Hvorfor |
|---|---|---|
| Barometertrykk | hPa | Internasjonal meteorologisk standard |
| Kurs / peiling | ° (grader) | Universell navigasjonskonvensjon |
| Stråling | µR/h | Standard enhet for dosimetri |
| GPS-koordinater | desimale grader | Universell geografisk standard |
| Luftfuktighet, batteri, jordfuktighet | % | Universell |
| Datastørrelser og overføringshastigheter | B, kB, MB, GB (desimalt: 1 MB er 1 000 000 byte) | Samsvarer med lagringstallene Android viser; selve tallet følger lokalets tallformatering |

## Dato og tid

Alle tidsstempler i appen — sist hørt, meldingstider, telemetrilogger, diagramakser — følger enhetens innstillinger for dato og klokkeslett.

| Innstilling | Hva den styrer | Eksempel |
|---|---|---|
| **24-Hour Time** | Klokkeformat | 14:30 mot 2:30 PM |
| **Date Format** | Rekkefølge i datoen | 09/05/2026 mot 05/09/2026 |

Appen bruker også **relativ tid** der det gir mening — for eksempel «5 min siden» eller «2 timer siden» i nodelisten — som automatisk oversettes til enhetens språk.

## Endre målesystemet ditt

Som standard følger appen enheten din, og målesystemet ditt (metrisk eller imperisk) er knyttet til regioninnstillingen din:

1. Åpne **Android Settings → System → Language & Region**
2. Endre **Region**
3. Gå tilbake til MT_SW — verdiene oppdateres med en gang

På Android 16+ overstyrer den systemomfattende innstillingen **Measurement system** regionen for avstand, fart og de andre målingene — men ikke for temperatur. Temperatur behandles separat, og på Android 14+ overstyrer du den alene under **Regional preferences → Temperature**.

Ikke alle engelske regioner er fullt metriske. **English (United Kingdom)** bruker miles og fot for avstand, så nodelisten viser miles og høyde i fot. For metriske avstander, sett appens **Units**-innstilling til Metric (se [Overstyr enhetene i appen](#overstyr-enhetene-i-appen)), eller velg en helt metrisk region, som English (Canada), English (Ireland) eller English (New Zealand).

Noen telefoner tilbyr ikke menyen **Regional preferences** i det hele tatt, og viser bare English (United States). På disse enhetene bruker du appens **Units**-innstilling (se [Overstyr enhetene i appen](#overstyr-enhetene-i-appen)).

### Overstyr enhetene i appen

Ikke alle enheter kan uttrykke alle innstillinger — noen produsentversjoner har ingen regionale innstillinger i det hele tatt, noen tilbyr
bare én engelsk variant, og britiske regioner er imperiske for avstand selv om du heller vil lese høyde i
meter. For disse tilfellene har appen sin egen bryter:

1. I MT_SW åpner du **Settings → Units**
2. Velg **System default**, **Metric** eller **Imperial**
3. Alle skjermer oppdateres med en gang — ingen omstart nødvendig

**System default** følger telefonens eller datamaskinens region- og måleinnstillinger. Tvinger du **Metric** eller **Imperial**,
gjelder det for alt, også temperatur (metrisk → °C, imperisk → °F), selv der systemets egne regionale innstillinger sier noe annet.
Innstillingen finnes både på Android og på desktop.

## Relaterte emner

- [Node Metrics](node-metrics) — der temperatur, avstand og sensorverdier vises
- [Telemetry & Sensors](telemetry-and-sensors) — sensorene som gir disse målingene
- [Measurement & Formatting](../developer/measurement) — utviklerreferanse for formateringsverktøyene
- [Settings — Radio & User](settings-radio-user) — Display-konfigurasjonen som setter enheter på nodens egen skjerm
- [Display Config](https://meshtastic.org/docs/configuration/radio/display) — enheter, klokke og kompassinnstillinger for nodens egen skjerm, på meshtastic.org
