---
title: Kaip veikia MT_SW signalo matuoklis
parent: Naudotojo vadovas
nav_order: 15
last_updated: 2026-10-21
description: How the Signal Meter rates quality from SNR relative to the LoRa modem preset — spread spectrum, presets, and what the bars really mean.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Kaip veikia MT_SW signalo matuoklis

Signalo matuoklis — juostos ar būsenos spalva prie mazgo — skaičiuojamas kitaip nei juostos mobiliajame telefone ar Wi-Fi maršrutizatoriuje. Šis puslapis paaiškina, ką jis matuoja ir kodėl tas pats rodmuo skirtinguose profiliuose gali reikšti ką kita.

## RSSI ir SNR

Kiekvieną kartą, kai LoRa radijas priima žinutę, jis pateikia du matavimus:

- **RSSI (gauto signalo stiprumo indikatorius)** — neapdorota galia, pasiekianti anteną.
- **SNR (signalo ir triukšmo santykis)** — kiek signalas viršija foninį triukšmą.

> 💡 **Patarimas:** įsivaizduokite RSSI kaip tai, kaip garsiai kalba draugas, o SNR — kaip lengvai galite išgirsti jo balsą kambario triukšme. Draugas, rėkiantis roko koncerte, gali būti garsus (aukštas RSSI), bet nesuprantamas (prastas SNR), o šnabždesys tyloje bibliotekoje — silpnas (žemas RSSI), bet visiškai aiškus (puikus SNR).

## Dekodavimas žemiau triukšmo lygio

Įprasti radijai, pavyzdžiui, FM ar Wi-Fi, praranda signalą triukšmui, kai foninis triukšmas stipresnis už jį (neigiamas SNR). LoRa sklaidos spektro moduliacija leidžia radijui išgauti signalą iš triukšmo net tada, kai triukšmas stipresnis, todėl neigiamos SNR reikšmės LoRa yra įprastos ir tikėtinos — pavyzdžiui, −10 dB reiškia, kad signalas 10 decibelų silpnesnis už foninį triukšmą.

Kiekvienas modemo profilis turi SNR ribą: mažiausią SNR, kuriuo tas profilis dar gali dekoduoti žinutę. Lėtesni profiliai toleruoja silpnesnį, triukšmingesnį signalą (neigiamesnė riba, didesnis nuotolis); greitesniams profiliams reikia stipresnio signalo (mažiau neigiama riba, trumpesnis nuotolis).

## Signalo kokybės įvertinimas

Programa įvertina signalo kokybę (Nėra, Blogas, Patenkinamas arba Geras) pagal SNR, palyginus su aktyvaus profilio SNR riba. Kai yra ir RSSI, ir triukšmo lygio rodmuo, ji taip pat įvertina skirtumą tarp jų pagal tą ribą ir naudoja blogesnį įvertinimą. Kitu atveju naudoja vien SNR.

Rankinės LoRa konfigūracijos atveju (be profilio) riba priklauso nuo tos konfigūracijos sklaidos koeficiento (SF), kaip ir profiliui su tuo pačiu SF. Siauros ir lite juostos turi savo ribas (siaura nuo −3/−7/−12 dB esant SF7, lite nuo −5/−10/−15 dB esant SF9), kurios mažinamos 2,5 dB kiekvienam didesniam SF.

Kadangi įvertinimas priklauso nuo profilio, tas pats SNR skirtinguose profiliuose įvertinamas skirtingai. SNR −16 dB Long Fast profilyje (SNR riba −17,5 dB) įvertinamas kaip Geras, o Short Fast profilyje (SNR riba −7,5 dB) — kaip Nėra. Tarkime, `riba` yra aktyvaus profilio SNR riba:

| Lygis | Juostos | Kriterijai | Reikšmė |
|-------|------|----------|---------|
| Geras | Visos | SNR didesnis nei `riba` | Patogiai virš demoduliavimo ribos — sveikas ryšys. |
| Patenkinamas | 3 | mažiau nei 5,5 dB žemiau `riba` | Dekoduojama, bet artėja prie ribos. |
| Blogas | 2 | nuo 5,5 dB iki 7,5 dB žemiau `riba` | Ant profilio galimybių ribos. |
| Nėra | 1 | daugiau nei 7,5 dB žemiau `riba` | Gerokai žemiau profilio ribos; tolesni šio mazgo paketai greičiausiai prarasti. |

Piktograma niekada nebūna tuščia, todėl juostas skaičiuokite atidžiai: viena juosta reiškia Nėra, o ne silpną, bet tinkamą ryšį, o Geras — tai vientisas kylis, o ne juostų rinkinys. Pilka trijų juostų piktograma su užrašu Nežinoma yra kitokia būsena — paketas neturėjo jokio SNR matavimo, o tai nėra tas pats, kas išmatuoti ir rasti per silpną.

> ℹ️ **Pastaba:** maršruto sekimo ir kaimynų informacijos SNR spalvos taip pat naudoja aktyvaus profilio ribas. RSSI tekstas turi atskiras stiprumo spalvas: žalia virš −115 dBm, geltona virš −120 dBm, oranžinė virš −126 dBm, o raudona ties −126 dBm arba žemiau.

## Vietinių trikdžių diagnostika

Puikus RSSI kartu su vieno ar dviejų juostų įvertinimu (Nėra ar Blogas) rodo vietinius trikdžius, o ne atstumą. Pigus maitinimo šaltinis, triukšmingas kompiuteris ar netoliese esantis siųstuvas gali sukurti pakankamai trikdžių, kad nuslopintų kitaip stiprų signalą.

## Kur rodoma signalo informacija

Programoje signalo duomenys rodomi keliose vietose:

- **Mazgų sąrašas** — signalo juostų piktograma, rodoma tik mazgams, kuriuos jūsų mazgas girdi tiesiogiai per LoRa. Mazgas, pasiekiamas per tarpinį mazgą, vietoj to rodo savo šuolių skaičių, nes jūsų mazgo išmatuotas SNR aprašo paskutinį šuolį, o ne visą kelią
- **Mazgo informacija** — SNR, RSSI ir kokybės žodis kortelėje **Išsami informacija** ekrano viršuje
- **Maršruto sekimas** — kiekvieno šuolio signalo kokybė kiekvienam tarpiniam mazgui
- **Signalo kokybė** — istoriniai SNR ir RSSI duomenys rodiklių diagramose

![Mazgo sąrašo įrašas, rodantis gerą signalo įvertinimą: 12,5 dB SNR, −42 dBm RSSI ir žalią signalo stiprumo piktogramą](../../assets/screenshots/nodes_signal_info.png)

## Susijusios temos

- [Mazgai](nodes) — kur signalo juostos rodomos mazgų sąraše
- [Mazgo rodikliai](node-metrics) — SNR/RSSI istorija ir kiekvieno mazgo signalo kokybės nuoroda
- [Nustatymai — Įrenginys ir naudotojas](settings-radio-user) — modemo profiliai ir jų SNR ribos
