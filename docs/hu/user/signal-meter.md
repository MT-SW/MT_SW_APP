---
title: Hogyan működik az MT_SW jelerősség-mérője
parent: Felhasználói útmutató
nav_order: 15
last_updated: 2026-10-21
description: How the Signal Meter rates quality from SNR relative to the LoRa modem preset — spread spectrum, presets, and what the bars really mean.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Hogyan működik az MT_SW jelerősség-mérője

A jelerősség-mérő — a csomópont melletti sávok vagy állapotszín — másképp van számolva, mint a mobiltelefon vagy a Wi-Fi-router sávjai. Ez az oldal leírja, mit mér, és miért jelenthet ugyanaz az érték más előbeállításon mást.

## RSSI és SNR

Valahányszor a LoRa-rádió üzenetet vesz, két mérést jelent:

- **RSSI (Received Signal Strength Indicator)** — a nyers teljesítmény, amely az antennára érkezik.
- **SNR (Signal-to-Noise Ratio)** — mennyivel emelkedik a jel a háttérzaj fölé.

> 💡 **Tipp:** Gondolj az RSSI-re úgy, mint arra, mennyire hangos a barátod, az SNR-re pedig úgy, mennyire könnyen ki tudod hallani a hangját a szobában lévő zajból. Egy barát, aki egy rockkoncerten kiabál, lehet hangos (magas RSSI), mégis érthetetlen (rossz SNR), míg egy suttogás egy csendes könyvtárban halk (alacsony RSSI), mégis tökéletesen tiszta (kiváló SNR).

## Dekódolás a zajszint alatt

A szokásos rádiók, például az FM vagy a Wi-Fi, elvesztik a jelet a zajban, amint a háttérzaj hangosabb, mint a jel (negatív SNR). A LoRa szórt spektrumú modulációja a zajosabb háttérből is ki tudja húzni a jelet, ezért a negatív SNR-értékek LoRán gyakoriak és várhatók — például a −10 dB azt jelenti, hogy a jel 10 decibellel gyengébb a háttérzajnál.

Minden modem-előbeállításnak van SNR-korlátja: az a legalacsonyabb SNR, amelynél az előbeállítás még tud üzenetet dekódolni. A lassabb előbeállítások gyengébb, zajosabb jelet is elviselnek (negatívabb korlát, nagyobb hatótáv); a gyorsabbak erősebb jelet igényelnek (kevésbé negatív korlát, kisebb hatótáv).

## A jelminőség értékelése

Az alkalmazás az SNR-ből, az aktív előbeállítás SNR-korlátjához képest értékeli a jelminőséget (Nincs, Gyenge, Elfogadható vagy Jó). Ha az RSSI és a zajszint-érték is rendelkezésre áll, az eltérésüket is a korláthoz méri, és a rosszabb értékelést használja. Egyébként csak az SNR-t használja.

Kézi LoRa-konfigurációnál (előbeállítás nélkül) az alsó határt a konfiguráció szóródási tényezője (SF) adja, ahogy az azonos SF-es előbeállításnál is. A keskeny és a lite sávoknak saját korlátjaik vannak (a keskeny SF7-nél −3/−7/−12 dB, a lite SF9-nél −5/−10/−15 dB), és minden magasabb SF-nél 2,5 dB-lel csökkennek.

Mivel az értékelés az előbeállításhoz képest történik, ugyanaz az SNR más-más előbeállításon másként minősül. Egy −16 dB-es SNR Jónak minősül a Long Fast-on (SNR-korlát −17,5 dB), de Nincsnek a Short Fast-on (SNR-korlát −7,5 dB). Legyen `limit` az aktív előbeállítás SNR-korlátja:

| Szint | Sávok | Feltétel | Jelentés |
|-------|---------|----------|---------|
| Jó | Teli | SNR nagyobb, mint `limit` | Kényelmesen a demodulációs küszöb felett — egészséges kapcsolat. |
| Elfogadható | 3 | kevesebb, mint 5,5 dB-lel `limit` alatt | Dekódolható, de a küszöb felé közelít. |
| Gyenge | 2 | 5,5 dB és 7,5 dB között `limit` alatt | Az előbeállítás helyreállításának szélén. |
| Nincs | 1 | több, mint 7,5 dB-lel `limit` alatt | Messze az előbeállítás küszöbe alatt; ettől a csomóponttól a további csomagok valószínűleg elvesznek. |

Az ikon soha nem üres, ezért figyelmesen számold meg a sávokat: egyetlen sáv azt jelenti, hogy Nincs, nem egy gyenge, de használható kapcsolatot, és a Jó egy tömör ék, nem sávok halmaza. Az Ismeretlen feliratú szürke, háromsávos ikon külön állapot — a csomag egyáltalán nem hordozott SNR-mérést, ami nem ugyanaz, mint ha mérték volna, és gyengének találták volna.

> ℹ️ **Megjegyzés:** A traceroute és a szomszédinformáció SNR-színei is az aktív előbeállítás korlátjait használják. Az RSSI-szöveg külön erősség-színeket kap: zöld −115 dBm felett, sárga −120 dBm felett, narancs −126 dBm felett, és piros −126 dBm-en vagy alatta.

## Helyi zavar felismerése

Nagyszerű RSSI egy- vagy kétsávos értékeléssel (Nincs vagy Gyenge) párosulva helyi zavarra utal, nem távolságra. Egy olcsó tápegység, egy zajos számítógép vagy egy közeli adó elég zajt kelthet ahhoz, hogy elnyomja az egyébként erős jelet.

## Hol jelennek meg a jelinformációk

Az alkalmazásban a jeladatok több helyen jelennek meg:

- **Csomóponttábla** — jelsáv-ikon, csak azoknál a csomópontoknál, amelyeket a csomópontod közvetlenül LoRán hallott. Az átjátszón keresztül elért csomópont helyette az ugrásszámát mutatja, mert a csomópontod által mért SNR az utolsó ugrást írja le, nem a teljes utat
- **Csomópont részletei** — SNR, RSSI és a minőségi szó a képernyő tetején lévő **Részletek** kártyán
- **Traceroute** — ugrásonkénti jelminőség minden átjátszó csomóponthoz
- **Jelminőség** — történeti SNR- és RSSI-adatok a mérőszám-grafikonokon

![Csomóponttábla-bejegyzés Jó jelminősítéssel: 12,5 dB SNR, −42 dBm RSSI és a zöld jelerősség-ikon](../../assets/screenshots/nodes_signal_info.png)

## Kapcsolódó témák

- [Csomópontok](nodes) — hol jelennek meg a jelsávok a csomóponttáblában
- [Csomópont-mérőszámok](node-metrics) — SNR/RSSI-előzmények és a csomópontonkénti jelminőségi referencia
- [Beállítások — Eszköz és felhasználó](settings-radio-user) — modem-előbeállítások és SNR-korlátjaik
