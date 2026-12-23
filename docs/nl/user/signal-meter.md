---
title: Hoe de MT_SW-signaalmeter werkt
parent: Gebruikershandleiding
nav_order: 15
last_updated: 2026-10-21
description: Hoe de signaalmeter de kwaliteit beoordeelt op basis van SNR ten opzichte van de LoRa-modemvoorinstelling — spread spectrum, voorinstellingen en wat de balkjes werkelijk betekenen.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Hoe de MT_SW-signaalmeter werkt

De signaalmeter — de balkjes of statuskleur naast een knooppunt — wordt anders berekend dan de balkjes op een mobiele telefoon of wifi-router. Deze pagina legt uit wat hij meet en waarom dezelfde waarde op een andere voorinstelling iets anders kan betekenen.

## RSSI en SNR

Telkens wanneer de LoRa-radio een bericht ontvangt, meet hij twee waarden:

- **RSSI (Received Signal Strength Indicator)** — het ruwe vermogen dat de antenne bereikt.
- **SNR (Signal-to-Noise Ratio)** — hoeveel het signaal boven de achtergrondruis uitsteekt.

> 💡 **Tip:** Zie RSSI als hoe hard een vriend praat en SNR als hoe makkelijk je zijn stem uit het lawaai in de kamer haalt. Een vriend die op een rockconcert schreeuwt kan luid zijn (hoge RSSI) maar onverstaanbaar (slechte SNR), terwijl een gefluister in een stille bibliotheek zwak is (lage RSSI) maar glashelder (uitstekende SNR).

## Decoderen onder de ruisvloer

Standaardradio's zoals FM of wifi verliezen een signaal in de ruis zodra de achtergrondruis luider is dan het signaal (een negatieve SNR). De spread-spectrummodulatie van LoRa laat de radio een signaal uit de ruis halen, zelfs wanneer de ruis luider is. Negatieve SNR-waarden zijn daarom gewoon en verwacht op LoRa — bijvoorbeeld betekent −10 dB dat het signaal 10 decibel zwakker is dan de achtergrondruis.

Elke modemvoorinstelling heeft een SNR-grens: de laagste SNR waarbij die voorinstelling een bericht nog kan decoderen. Langzamere voorinstellingen verdragen een zwakker, ruisiger signaal (een negatievere grens, groter bereik); snellere voorinstellingen hebben een sterker signaal nodig (een minder negatieve grens, kleiner bereik).

## Signaalkwaliteit beoordelen

De app beoordeelt de signaalkwaliteit (Geen, Slecht, Matig of Goed) op basis van de SNR ten opzichte van de SNR-grens van de actieve voorinstelling. Zijn RSSI en een ruisvloermeting beide beschikbaar, dan beoordeelt hij ook het verschil daartussen ten opzichte van die grens en gebruikt hij de slechtste beoordeling. Anders gebruikt hij alleen de SNR.

Bij een handmatige LoRa-configuratie (zonder voorinstelling) komt de vloer van de spreidingsfactor (SF) van die configuratie, net als bij de voorinstelling met dezelfde SF. De smalle en lite-banden hebben hun eigen grenzen (smal van -3/-7/-12 dB bij SF7, lite van -5/-10/-15 dB bij SF9), die met 2,5 dB worden verlaagd voor elke hogere SF.

Omdat de beoordeling relatief is aan de voorinstelling, wordt dezelfde SNR op verschillende voorinstellingen anders beoordeeld. Een SNR van −16 dB krijgt Goed op Long Fast (SNR-grens −17,5 dB) maar Geen op Short Fast (SNR-grens −7,5 dB). Laat `limit` de SNR-grens van de actieve voorinstelling zijn:

| Niveau | Balkjes | Criterium | Betekenis |
|-------|---------|----------|---------|
| Goed | Vol | SNR boven `limit` | Ruim boven de demodulatiedrempel — een gezonde verbinding. |
| Matig | 3 | minder dan 5,5 dB onder `limit` | Decodeerbaar, maar nadert de drempel. |
| Slecht | 2 | 5,5 dB tot 7,5 dB onder `limit` | Aan de rand van wat de voorinstelling nog kan herstellen. |
| Geen | 1 | meer dan 7,5 dB onder `limit` | Ver onder de drempel van de voorinstelling; verdere pakketten van dit knooppunt gaan waarschijnlijk verloren. |

Het pictogram wordt nooit leeg, dus tel de balkjes goed: één balkje betekent Geen, niet een zwakke maar bruikbare verbinding, en Goed is een volle wig en geen reeks balkjes. Een grijs driebalkspictogram met het label Onbekend is weer een andere toestand — het pakket droeg helemaal geen SNR-meting, wat iets anders is dan een meting die te zwak bleek.

> ℹ️ **Opmerking:** De SNR-kleuren bij traceroute en buurinformatie gebruiken ook de grenzen van de actieve voorinstelling. RSSI-tekst heeft aparte sterktekleuren: groen boven −115 dBm, geel boven −120 dBm, oranje boven −126 dBm, en rood bij of onder −126 dBm.

## Lokale storing diagnosticeren

Een goede RSSI in combinatie met een beoordeling van één of twee balkjes (Geen of Slecht) wijst op lokale storing, niet op afstand. Een goedkope voeding, een lawaaierige computer of een zender in de buurt kan genoeg ruis maken om een anders sterk signaal te overstemmen.

## Waar signaalinformatie verschijnt

In de app verschijnen signaalgegevens op verschillende plaatsen:

- **Knooppuntlijst** — een signaalbalkpictogram, alleen getoond voor knooppunten die je knooppunt rechtstreeks via LoRa heeft gehoord. Een knooppunt dat via een relais wordt bereikt, toont in plaats daarvan het aantal hops, omdat de SNR die je knooppunt heeft gemeten de laatste hop beschrijft, niet het hele pad.
- **Knooppuntdetail** — SNR, RSSI en het kwaliteitswoord in de kaart **Details** bovenaan het scherm
- **Traceroute** — signaalkwaliteit per hop voor elk relaisknooppunt
- **Signaalkwaliteit** — historische SNR- en RSSI-gegevens in de metingsgrafieken

![Vermelding in de knooppuntlijst met een Goede signaalbeoordeling: 12,5 dB SNR, −42 dBm RSSI en het groene signaalsterktepictogram](../../assets/screenshots/nodes_signal_info.png)

## Gerelateerde onderwerpen

- [Knooppunten](nodes) — waar signaalbalkjes in de knooppuntlijst verschijnen
- [Knooppuntmetingen](node-metrics) — SNR/RSSI-geschiedenis en de signaalkwaliteitsreferentie per knooppunt
- [Instellingen — Radio & gebruiker](settings-radio-user) — modemvoorinstellingen en hun SNR-grenzen
