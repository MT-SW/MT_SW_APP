---
title: Så fungerar MT_SW:s signalmätare
parent: Användarguide
nav_order: 15
last_updated: 2026-10-21
description: Hur signalmätaren bedömer kvaliteten utifrån SNR i förhållande till LoRa-modemets preset — spridspektrum, presets och vad staplarna verkligen betyder.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Så fungerar MT_SW:s signalmätare

Signalmätaren — stapplarna eller statusfärgen bredvid en nod — beräknas på ett annat sätt än staplarna i en mobiltelefon eller Wi-Fi-router. Den här sidan förklarar vad den mäter och varför samma avläsning kan betyda något annat på ett annat preset.

## RSSI och SNR

Varje gång LoRa-radion tar emot ett meddelande rapporterar den två mätvärden:

- **RSSI (Received Signal Strength Indicator)** — den råa effekten som träffar antennen.
- **SNR (Signal-to-Noise Ratio)** — hur mycket signalen ligger över bakgrundsbruset.

> 💡 **Tips:** Tänk på RSSI som hur högt en vän pratar och på SNR som hur lätt du kan urskilja hans röst i bruset i rummet. En vän som skriker på en rockkonsert kan vara högljudd (hög RSSI) men obegriplig (dålig SNR), medan en viskning i ett tyst bibliotek är svag (låg RSSI) men helt tydlig (utmärkt SNR).

## Avkodning under brusgolvet

Vanliga radioapparater som FM eller Wi-Fi förlorar signalen i brus när bakgrundsbruset är högre än den (ett negativt SNR). LoRas spridspektrummodulering gör att radion kan plocka fram en signal ur bruset även när bruset är högre, så negativa SNR-värden är vanliga och väntade på LoRa — till exempel betyder −10 dB att signalen är 10 decibel svagare än bakgrundsbruset.

Varje modem-preset har en SNR-gräns: det lägsta SNR vid vilket det presetet fortfarande kan avkoda ett meddelande. Långsammare preset tål en svagare, brusigare signal (en mer negativ gräns, längre räckvidd); snabbare preset kräver en starkare signal (en mindre negativ gräns, kortare räckvidd).

## Bedöma signalkvalitet

Appen bedömer signalkvaliteten (Ingen, Dålig, Godkänd eller Bra) utifrån SNR i förhållande till det aktiva presetets SNR-gräns. När både RSSI och en avläsning av brusgolvet finns, bedömer den även skillnaden mellan dem mot gränsen och använder den sämre bedömningen. Annars används enbart SNR.

Med en manuell LoRa-konfiguration (utan preset) hämtas golvet från den konfigurationens spridningsfaktor (SF), som för presetet med samma SF. De smala och lätta banden har egna gränser (smalt från -3/-7/-12 dB vid SF7, lätt från -5/-10/-15 dB vid SF9), sänkta med 2,5 dB för varje högre SF.

Eftersom bedömningen är relativ till presetet bedöms samma SNR olika på olika preset. Ett SNR på −16 dB bedöms som Bra på Long Fast (SNR-gräns −17,5 dB) men som Ingen på Short Fast (SNR-gräns −7,5 dB). Låt `gräns` vara det aktiva presetets SNR-gräns:

| Nivå | Staplar | Kriterium | Betydelse |
|-------|---------|----------|---------|
| Bra | Full | SNR över `gräns` | Klart över avkodningsgolvet — en frisk anslutning. |
| Godkänd | 3 | mindre än 5,5 dB under `gräns` | Går att avkoda, men närmar sig golvet. |
| Dålig | 2 | 5,5 dB till 7,5 dB under `gräns` | På gränsen till vad presetet kan återhämta sig från. |
| Ingen | 1 | mer än 7,5 dB under `gräns` | Långt under presetets golv; ytterligare paket från den här noden kommer sannolikt att förloras. |

Ikonen blir aldrig tom, så räkna stapplarna noga: en enda stapel betyder Ingen, inte en svag men användbar länk, och Bra är en solid kil i stället för en uppsättning staplar. En grå ikon med tre staplar och etiketten Okänd är ett annat läge igen — paketet bar inget SNR-mätvärde alls, vilket inte är detsamma som att ha mätt och funnit det för svagt.

> ℹ️ **Obs:** Färgerna för SNR i spårvägar och grannInfo använder också det aktiva presetets gränser. RSSI-texten har separata styrkefärger: grön över −115 dBm, gul över −120 dBm, orange över −126 dBm, och röd vid eller under −126 dBm.

## Diagnostisera lokal störning

En bra RSSI kombinerad med en bedömning på en eller två staplar (Ingen eller Dålig) pekar på lokal störning, inte avstånd. En billig nätdel, en bullrig dator eller en närliggande sändare kan skapa tillräckligt med brus för att dränka en annars stark signal.

## Var signalinformation visas

I appen visas signaldata på flera ställen:

- **Nodlista** — en ikon med signalstaplar, visas bara för noder som din nod hörde direkt över LoRa. En nod som nås via en relä visar i stället sitt antal hopp, eftersom SNR som din nod mätte beskriver det sista hoppet, inte hela vägen
- **Nodens detaljer** — SNR, RSSI och kvalitetsordet i kortet **Detaljer** överst på skärmen
- **Spårväg** — signalkvalitet per hopp för varje relänod
- **Signalkvalitet** — historiskt SNR- och RSSI-data i mätvärdesdiagrammen

![Post i nodlistan som visar signalbedömningen Bra: 12,5 dB SNR, −42 dBm RSSI och den gröna signalstyrkeikonen](../../assets/screenshots/nodes_signal_info.png)

## Relaterade ämnen

- [Noder](nodes) — där signalstaplarna visas i nodlistan
- [Nodmätvärden](node-metrics) — SNR/RSSI-historik och referens för signalkvalitet per nod
- [Inställningar — Radio & användare](settings-radio-user) — modem-presets och deras SNR-gränser
