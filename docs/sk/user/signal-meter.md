---
title: Ako funguje signálový merač MT_SW
parent: Používateľská príručka
nav_order: 15
last_updated: 2026-10-21
description: Ako signálový merač hodnotí kvalitu podľa SNR vzhľadom na predvoľbu modemu LoRa — rozprestreté spektrum, predvoľby a čo stĺpce skutočne znamenajú.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Ako funguje signálový merač MT_SW

Signálový merač — stĺpce alebo farba stavu vedľa uzla — sa počíta inak ako stĺpce na mobilnom telefóne alebo na Wi-Fi routeri. Táto stránka vysvetľuje, čo meria a prečo môže rovnaký údaj znamenať niečo iné na inej predvoľbe.

## RSSI a SNR

Pri každom prijatí správy rádiom LoRa hlási dve merania:

- **RSSI (Received Signal Strength Indicator)** — surový výkon signálu, ktorý dopadá na anténu.
- **SNR (Signal-to-Noise Ratio)** — o koľko signál prevyšuje pozadie šumu.

> 💡 **Tip:** RSSI si predstavte ako to, ako nahlas kamarát hovorí, a SNR ako to, ako ľahko z ruchu v miestnosti rozoznáte jeho hlas. Kamarát, ktorý kričí na rockovom koncerte, môže byť hlasný (vysoké RSSI), no nezrozumiteľný (zlé SNR), kým šepot v tichej knižnici je slabý (nízke RSSI), no úplne zreteľný (výborné SNR).

## Dekódovanie pod úrovňou šumu

Štandardné rádiá, ako FM alebo Wi-Fi, stratia signál v šume, keď je pozadie hlasnejšie ako signál (záporné SNR). Modulácia rozprestretého spektra v LoRa umožňuje rádiu vytiahnuť signál z šumu aj vtedy, keď je šum hlasnejší, preto sú záporné hodnoty SNR na LoRa bežné a očakávané — napríklad −10 dB znamená, že signál je o 10 decibelov slabší ako pozadie šumu.

Každá predvoľba modemu má limit SNR: najnižšie SNR, pri ktorom ju ešte dokáže dekódovať správu. Pomalšie predvoľby znesú slabší a hlučnejší signál (záporný limit, väčší dosah); rýchlejšie predvoľby potrebujú silnejší signál (menej záporný limit, kratší dosah).

## Hodnotenie kvality signálu

Aplikácia hodnotí kvalitu signálu (žiadny, zlý, priemerný alebo dobrý) podľa SNR vzhľadom na limit SNR aktívnej predvoľby. Ak sú k dispozícii RSSI aj údaj o úrovni šumu, porovná aj rozdiel medzi nimi s týmto limitom a použije horšie hodnotenie. Inak použije len SNR.

Pri ručnej konfigurácii LoRa (bez predvoľby) sa úroveň odvodí z jej faktora rozprestretia (SF), rovnako ako pri predvoľbe s rovnakým SF. Úzke a odľahčené pásma majú vlastné limity (úzke od −3/−7/−12 dB pri SF7, odľahčené od −5/−10/−15 dB pri SF9), ktoré sa pri každom vyššom SF znížia o 2,5 dB.

Keďže hodnotenie je vzhľadom na predvoľbu, to isté SNR sa hodnotí inak na rôznych predvoľbách. SNR −16 dB je hodnotené ako dobré na Long Fast (limit SNR −17,5 dB), ale ako žiadne na Short Fast (limit SNR −7,5 dB). Nech `limit` je limit SNR aktívnej predvoľby:

| Úroveň | Stĺpce | Kritérium | Význam |
|-------|------|----------|---------|
| Dobrý | Plné | SNR nad `limit` | Pohodlne nad úrovňou demodulácie — zdravé spojenie. |
| Priemerný | 3 | menej ako 5,5 dB pod `limit` | Dá sa dekódovať, ale sa približuje k hranici. |
| Zlý | 2 | 5,5 dB až 7,5 dB pod `limit` | Na hrane toho, čo predvoľba dokáže zachrániť. |
| Žiadny | 1 | viac ako 7,5 dB pod `limit` | Ďaleko pod úrovňou predvoľby; ďalšie pakety z tohto uzla sa pravdepodobne stratia. |

Ikona nikdy nezostane prázdna, preto stĺpce počítajte pozorne: jeden stĺpec znamená žiadny, nie slabé, ale použiteľné spojenie, a dobrý je plný klin, nie sada stĺpcov. Sivá ikona s tromi stĺpcami označená ako Neznáme je ešte iný stav — paket neniesol žiadne meranie SNR, čo nie je to isté ako namerať ho a zistiť, že je príliš slabé.

> ℹ️ **Poznámka:** Farby SNR pri traceroute a informáciách o susedoch tiež používajú limity aktívnej predvoľby. Text RSSI má samostatné farby sily: zelená nad −115 dBm, žltá nad −120 dBm, oranžová nad −126 dBm a červená pri −126 dBm alebo menej.

## Diagnostika lokálneho rušenia

Veľmi dobré RSSI spojené s hodnotením jedného alebo dvoch stĺpcov (žiadny alebo zlý) ukazuje na lokálne rušenie, nie na vzdialenosť. Lacný napájací zdroj, hlučný počítač alebo blízky vysielač dokážu vytvoriť dostatok šumu, aby prehlušil inak silný signál.

## Kde sa zobrazujú údaje o signáli

V aplikácii sa údaje o signáli zobrazujú na viacerých miestach:

- **Zoznam uzlov** — ikona signálových stĺpcov, zobrazená len pri uzloch, ktoré váš uzol počul priamo cez LoRa. Uzol dosiahnutý cez prenášač namiesto toho zobrazí počet skokov, lebo SNR, ktoré nameral váš uzol, opisuje posledný skok, nie celú cestu
- **Detail uzla** — SNR, RSSI a slovo o kvalite v karte **Podrobnosti** na vrchu obrazovky
- **Traceroute** — kvalita signálu pre každý skok pri každom prenášači
- **Kvalita signálu** — historické údaje SNR a RSSI v grafoch metrík

![Položka v zozname uzlov s hodnotením dobrého signálu: SNR 12,5 dB, RSSI −42 dBm a zelená ikona sily signálu](../../assets/screenshots/nodes_signal_info.png)

## Súvisiace témy

- [Uzly](nodes) — kde sa signálové stĺpce zobrazujú v zozname uzlov
- [Metriky uzla](node-metrics) — história SNR/RSSI a referencia kvality signálu pre každý uzol
- [Nastavenia — Rádio a používateľ](settings-radio-user) — predvoľby modemu a ich limity SNR
