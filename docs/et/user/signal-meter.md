---
title: Kuidas MT_SW signaalimõõtja töötab
parent: Kasutusjuhend
nav_order: 15
last_updated: 2026-10-21
description: How the Signal Meter rates quality from SNR relative to the LoRa modem preset — spread spectrum, presets, and what the bars really mean.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Kuidas MT_SW signaalimõõtja töötab

Signaalimõõtja — sõlme kõrval olevad ribad või olekuvärv — arvutatakse teisiti kui mobiiltelefoni või WiFi-ruuteri ribad. See leht selgitab, mida see mõõdab ja miks sama näit võib teisel eelseadel tähendada midagi muud.

## RSSI ja SNR

Iga kord, kui LoRa raadio sõnumi vastu võtab, annab see kaks mõõtmist:

- **RSSI (Received Signal Strength Indicator)** — antennile jõudev toorvõimsus.
- **SNR (Signal-to-Noise Ratio)** — kui palju signaal ületab taustamüra.

> 💡 **Nipp:** Mõtle RSSI-le kui sellele, kui valjult sõber räägib, ja SNR-ile kui sellele, kui kergesti eristad tema häält ruumi mürast. Sõber rokkkontserdil võib olla vali (kõrge RSSI), kuid arusaamatu (halb SNR), samas kui vaikses raamatukogus sosistatu on nõrk (madal RSSI), kuid täiesti selge (väga hea SNR).

## Dekodeerimine alla müratasemi

Tavalised raadiod, näiteks FM või WiFi, kaotavad signaali mürasse, kui taustamüra on sellest valjem (negatiivne SNR). LoRa hajusspektri modulatsioon laseb raadiol signaali müra seest välja tõmmata isegi siis, kui müra on valjem, seega negatiivsed SNR-i väärtused on LoRa puhul tavalised ja oodatud — näiteks −10 dB tähendab, et signaal on taustamürast 10 detsibelli nõrgem.

Igal modemi eelseadel on SNR-i piir: madalaim SNR, mille juures see eelseade veel sõnumi dekodeerida suudab. Aeglasemad eelseaded talusid nõrgemat ja mürarikkamat signaali (negatiivsem piir, pikem ulatus); kiiremad eelseaded vajavad tugevamat signaali (vähem negatiivne piir, lühem ulatus).

## Signaali kvaliteedi hindamine

Rakendus hindab signaali kvaliteeti (Puudub, Halb, Rahuldav või Hea) SNR-i järgi võrreldes aktiivse eelseade SNR-i piiriga. Kui RSSI ja müratasemi näit on mõlemad kättesaadavad, hindab ta ka nende vahet selle piiri suhtes ja kasutab halvemat hinnangut. Vastasel juhul kasutab ta ainult SNR-i.

Käsitsi LoRa seadistusega (ilma eelseadeta) tuleb põhipiir sellest seadistuse hajutustegurist (SF), nagu sama SF-iga eelseadele. Kitsad ja lite-ribad on omad piirid (kitsas −3/−7/−12 dB SF7 juures, lite −5/−10/−15 dB SF9 juures), mida langetatakse iga kõrgema SF puhul 2,5 dB võrra.

Kuna hinnang on seotud eelseadega, hinnatakse sama SNR-i eri eelseadetel erinevalt. SNR −16 dB saab Long Fast'il (SNR-i piir −17,5 dB) hinnanguks Hea, kuid Short Fast'il (SNR-i piir −7,5 dB) Puudub. Olgu `limit` aktiivse eelseade SNR-i piir:

| Tase | Ribad | Kriteerium | Tähendus |
|-------|------|----------|---------|
| Hea | Täis | SNR on üle `limit` | Mugavalt demodulatsioonipiirist kõrgemal — terve ühendus. |
| Rahuldav | 3 | vähem kui 5,5 dB allpool `limit`'it | Dekodeeritav, kuid läheneb piirile. |
| Halb | 2 | 5,5 dB kuni 7,5 dB allpool `limit`'it | Eelseade saab hädapäraselt veel tuvastada. |
| Puudub | 1 | rohkem kui 7,5 dB allpool `limit`'it | Kaugel eelseade piirist allpool; sellelt sõlmelt tulevad edasised paketid tõenäoliselt kaduma. |

Ikoon ei jää kunagi tühjaks, seega loe ribasid hoolikalt: üks riba tähendab Puudub, mitte nõrka, kuid kasutatavat ühendust, ja Hea on tugev kiil, mitte hulk ribasid. Hall kolmeribaline ikoon sildiga Teadmata on veel eraldi olek — pakett ei kandnud üldse SNR-i mõõtmist, mis ei ole sama mis mõõta ja leida, et see on liiga nõrk.

> ℹ️ **Märkus:** Marsruudi jälgimise ja naabriinfo SNR-i värvid kasutavad samuti aktiivse eelseade piire. RSSI tekstil on eraldi tugevusvärvid: roheline üle −115 dBm, kollane üle −120 dBm, oranž üle −126 dBm ning punane −126 dBm või madalam.

## Kohaliku häire diagnoosimine

Suur RSSI koos ühe- või kahe ribaga hinnanguga (Puudub või Halb) viitab kohalikule häirele, mitte kaugusele. Odav toiteallikas, müraga arvuti või lähedal asuv saatja võivad tekitada piisavalt müra, et uputada muidu tugeva signaali.

## Kus signaaliandmed ilmuvad

Rakenduses ilmuvad signaaliandmed mitmes kohas:

- **Sõlmede loend** — signaalriba ikoon, näidatakse ainult sõlmedele, mida sinu sõlm kuulis otse LoRa kaudu. Edastaja kaudu jõudnud sõlm näitab selle asemel oma hüpete arvu, sest sinu sõlme mõõdetud SNR kirjeldab viimast hüpet, mitte kogu teed
- **Sõlme üksikasjad** — SNR, RSSI ja kvaliteedisõna kaardil **Üksikasjad** ekraani ülaosas
- **Marsruudi jälgimine** — iga hüppe signaali kvaliteet iga edastaja sõlme kohta
- **Signaali kvaliteet** — ajaloolised SNR- ja RSSI-andmed mõõdikute graafikutel

![Sõlmede loendi kirje, mis näitab head signaali hinnangut: 12,5 dB SNR, −42 dBm RSSI ja rohelist signaalitugevuse ikooni](../../assets/screenshots/nodes_signal_info.png)

## Seotud teemad

- [Sõlmed](nodes) — kus signaaliribad sõlmede loendis ilmuvad
- [Sõlme mõõdikud](node-metrics) — SNR/RSSI ajalugu ja sõlmepõhine signaali kvaliteedi viide
- [Seaded — Seade ja kasutaja](settings-radio-user) — modemi eelseaded ja nende SNR-i piirid
