---
title: Kako deluje merilnik signala MT_SW
parent: Uporabniški priročnik
nav_order: 15
last_updated: 2026-10-21
description: Kako merilnik signala oceni kakovost po razmerju SNR glede na LoRa modemski profil — razpršeni spekter, profili in kaj stolpici res pomenijo.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Kako deluje merilnik signala MT_SW

Merilnik signala — stolpici ali barva stanja ob vozlišču — se izračuna drugače kot stolpici na mobilnem telefonu ali Wi-Fi usmerjevalniku. Ta stran pojasnjuje, kaj meri in zakaj isti podatek na drugem profilu lahko pomeni nekaj drugega.

## RSSI in SNR

Vsakič, ko LoRa radio sprejme sporočilo, sporoči dve meritvi:

- **RSSI (Received Signal Strength Indicator)** — surova moč, ki pride do antene.
- **SNR (Signal-to-Noise Ratio)** — za koliko je signal nad ozadjem šuma.

> 💡 **Nasvet:** RSSI si predstavljaj kot to, kako glasno prijatelj govori, SNR pa kot to, kako lahko v sobi razločiš njegov glas od hrupa. Prijatelj, ki vpije na koncertu, je lahko glasen (visok RSSI), a nerazumljiv (slab SNR), medtem ko je šepet v tihi knjižnici tih (nizek RSSI), a povsem jasen (odličen SNR).

## Dekodiranje pod ravnjo šuma

Standardni radii, kot sta FM ali Wi-Fi, izgubijo signal v statiki, ko je šum glasnejši od njega (negativen SNR). Razpršeni spekter modulacije LoRa omogoča, da radio izlušči signal iz šuma tudi takrat, ko je ta glasnejši, zato so negativne vrednosti SNR pri LoRi pogoste in pričakovane — na primer −10 dB pomeni, da je signal 10 decibelov šibkejši od ozadnega šuma.

Vsak modemski profil ima mejo SNR: najnižji SNR, pri katerem lahko ta profil še dekodira sporočilo. Počasnejši profili prenesejo šibkejši, bolj zašumljen signal (bolj negativna meja, večji doseg); hitrejši profili potrebujejo močnejši signal (manj negativna meja, krajši doseg).

## Ocenjevanje kakovosti signala

Aplikacija oceni kakovost signala (Brez, Slaba, Zadovoljiva ali Dobra) iz SNR glede na mejo SNR aktivnega profila. Kadar sta na voljo RSSI in podatek o ravni šuma, oceni tudi razliko med njima glede na to mejo in upošteva slabšo oceno. Sicer uporabi samo SNR.

Pri ročni LoRa konfiguraciji (brez profila) prag izhaja iz faktorja razpršitve (SF) te konfiguracije, enako kot pri profilu z istim SF. Ozka in lahka pasova imata svoje meje (ozek od −3/−7/−12 dB pri SF7, lahek od −5/−10/−15 dB pri SF9), ki se za vsak višji SF znižajo za 2,5 dB.

Ker je ocena odvisna od profila, isti SNR pri različnih profilih dobi različno oceno. SNR −16 dB dobi oceno Dobra pri Long Fast (meja SNR −17,5 dB), pri Short Fast pa Brez (meja SNR −7,5 dB). Naj bo `limit` meja SNR aktivnega profila:

| Stopnja | Stolpiči | Merilo | Pomen |
|-------|------|----------|---------|
| Dobra | Polni | SNR nad `limit` | Zanesljivo nad ravnjo demodulacije — zdrava povezava. |
| Zadovoljiva | 3 | manj kot 5,5 dB pod `limit` | Še dekodirljivo, a se približuje meji. |
| Slaba | 2 | 5,5 dB do 7,5 dB pod `limit` | Na robu tistega, kar profil še lahko popravi. |
| Brez | 1 | več kot 7,5 dB pod `limit` | Daleč pod ravnjo profila; nadaljnji paketi s tega vozlišča se verjetno izgubijo. |

Ikona nikoli ne ostane prazna, zato stolpiče preštej natančno: en stolpič pomeni Brez, ne šibke, a uporabne povezave, Dobra pa je poln klin, ne niz stolpičev. Siva ikona s tremi stolpiči z oznako Neznano je drugo stanje — paket ni imel nobene meritve SNR, kar ni enako temu, da bi jo izmerili in ugotovili, da je pretešen.

> ℹ️ **Opomba:** Barve SNR pri sledenju poti (traceroute) in pri podatkih o sosedih prav tako uporabljajo meje aktivnega profila. Besedilo RSSI ima ločene barve moči: zelena nad −115 dBm, rumena nad −120 dBm, oranžna nad −126 dBm, rdeča pri −126 dBm ali manj.

## Odkrivanje lokalnih motenj

Odlična vrednost RSSI v paru z oceno z enim ali dvema stolpičema (Brez ali Slaba) kaže na lokalne motnje, ne na razdaljo. Poceni napajalnik, hrupen računalnik ali bližnji oddajnik lahko ustvarijo dovolj statike, da prekrije sicer močen signal.

## Kje so podatki o signalu

V aplikaciji se podatki o signalu pojavljajo na več mestih:

- **Seznam vozlišč** — ikona signalnih stolpičev, prikazana samo pri vozliščih, ki jih je vaše vozlišče slišalo neposredno prek LoRe. Vozlišče, do katerega se pride prek posrednika, prikaže število skokov, ker SNR, ki ga izmeri vaše vozlišče, velja za zadnji skok, ne za celotno pot.
- **Podrobnosti vozlišča** — SNR, RSSI in beseda o kakovosti v kartici **Podrobnosti** na vrhu zaslona.
- **Sledenje poti (traceroute)** — kakovost signala za vsak skok po posameznih posrednikih.
- **Kakovost signala** — zgodovinski podatki SNR in RSSI v grafih meritev.

![Vnos na seznamu vozlišč z oceno signala Dobra: SNR 12,5 dB, RSSI −42 dBm in zelena ikona moči signala](../../assets/screenshots/nodes_signal_info.png)

## Sorodne teme

- [Vozlišča](nodes) — kje so signalni stolpiči na seznamu vozlišč
- [Meritve vozlišča](node-metrics) — zgodovina SNR/RSSI in referenca kakovosti signala za posamezno vozlišče
- [Nastavitve — radio in uporabnik](settings-radio-user) — modemski profili in njihove meje SNR
