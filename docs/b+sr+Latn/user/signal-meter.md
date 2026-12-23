---
title: Kako merač signala MT_SW radi
parent: Uputstvo za korisnika
nav_order: 15
last_updated: 2026-10-21
description: How the Signal Meter rates quality from SNR relative to the LoRa modem preset — spread spectrum, presets, and what the bars really mean.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Kako merač signala MT_SW radi

Merač signala — stubići ili boja statusa pored čvora — izračunava se drugačije od stubića na mobilnom telefonu ili Wi-Fi ruteru. Ova stranica objašnjava šta meri i zašto isto očitavanje može značiti nešto drugo na drugom predsetu.

## RSSI i SNR

Svaki put kad LoRa radio primi poruku, javlja dva merenja:

- **RSSI (indikator jačine primljenog signala)** — sira snaga koja stiže do antene.
- **SNR (odnos signala i šuma)** — koliko signal stoji iznad pozadinskog šuma.

> 💡 **Savet:** Zamislite RSSI kao koliko glasno vam prijatelj priča, a SNR kao koliko lako iz buke u prostoriji možete da prepoznate njegov glas. Prijatelj koji viče na rok koncertu može biti glasan (visok RSSI), a ipak nerazumljiv (loš SNR), dok je šapat u tihoj biblioteci slab (nizak RSSI), a savršeno jasan (odličan SNR).

## Dekodiranje ispod nivoa šuma

Standardni radio-uređaji, kao FM ili Wi-Fi, gube signal u šumu čim pozadinski šum postane glasniji od njega (negativan SNR). LoRa-ina modulacija sa širenjem spektra omogućava radio-uređaju da izvuče signal iz šuma čak i kad je šum glasniji, pa su negativne SNR vrednosti na LoRa-i česte i očekivane — na primer, −10 dB znači da je signal 10 decibela slabiji od pozadinskog šuma.

Svaki predset modema ima granicu SNR-a: najniži SNR pri kojem taj predset i dalje može da dekodira poruku. Sporiji predseti podnose slabiji, bučniji signal (negativnija granica, veći domet); brži predseti zahtevaju jači signal (manje negativna granica, kraći domet).

## Ocena kvaliteta signala

Aplikacija ocenjuje kvalitet signala (Nema, Loš, Zadovoljavajući ili Dobar) prema SNR-u u odnosu na granicu SNR-a aktivnog predseta. Kad su dostupni i RSSI i očitavanje nivoa šuma, ocenjuje i razliku između njih u odnosu na tu granicu i koristi lošiju ocenu. Inače koristi samo SNR.

Pri ručnoj LoRa konfiguraciji (bez predseta) podloga dolazi iz faktora širenja (SF) te konfiguracije, kao za predset sa istim SF-om. Uski i laki opsezi imaju svoje granice (uski od −3/−7/−12 dB pri SF7, laki od −5/−10/−15 dB pri SF9), snižene za 2,5 dB za svaki viši SF.

Pošto je ocena vezana za predset, isti SNR se različito ocenjuje na različitim predsetima. SNR od −16 dB ocenjuje se kao Dobar na Long Fast (granica SNR-a −17,5 dB), a kao Nema na Short Fast (granica SNR-a −7,5 dB). Neka `limit` bude granica SNR-a aktivnog predseta:

| Nivo | Stubići | Kriterijum | Značenje |
|-------|------|----------|---------|
| Dobar | Puno | SNR iznad `limit` | Udobno iznad podloge za demodulaciju — zdrava veza. |
| Zadovoljavajući | 3 | manje od 5,5 dB ispod `limit` | Može da se dekodira, ali se približava podlozi. |
| Loš | 2 | od 5,5 dB do 7,5 dB ispod `limit` | Na ivici onoga što predset može da povrati. |
| Nema | 1 | više od 7,5 dB ispod `limit` | Daleko ispod podloge predseta; dalji paketi sa ovog čvora verovatno se gube. |

Ikona nikad nije prazna, pa pažljivo brojte stubiće: jedan stubić znači Nema, a ne slaba ali upotrebljiva veza, a Dobar je pun klin, a ne niz stubića. Siva ikona sa tri stubića označena kao Nepoznato je posebno stanje — paket nije nosio nikakvo merenje SNR-a, što nije isto kao kad ga izmerite i nađete da je previše slab.

> ℹ️ **Napomena:** Boje SNR-a u trasiranju putanje i podacima o susedima takođe koriste granice aktivnog predseta. RSSI tekst ima zasebne boje jačine: zelena iznad −115 dBm, žuta iznad −120 dBm, narandžasta iznad −126 dBm, a crvena na −126 dBm ili niže.

## Otkrivanje lokalnih smetnji

Odličan RSSI uz ocenu sa jednim ili dva stubića (Nema ili Loš) ukazuje na lokalnu smetnju, a ne na udaljenost. Jeftino napajanje, bučan računar ili obližnji predajnik mogu stvoriti dovoljno šuma da zagluše inače jak signal.

## Gde se pojavljuju podaci o signalu

U aplikaciji se podaci o signalu pojavljuju na nekoliko mesta:

- **Spisak čvorova** — ikona stubića signala, prikazana samo za čvorove koje je vaš čvor čuo direktno preko LoRa-e. Čvor do kojeg se dolazi preko releja umesto toga prikazuje svoj broj skokova, jer SNR koji je izmerio vaš čvor opisuje poslednji skok, a ne ceo put
- **Detalji čvora** — SNR, RSSI i reč o kvalitetu u kartici **Detalji** na vrhu ekrana
- **Trasiranje putanje** — kvalitet signala po skoku za svaki prosleđujući čvor
- **Kvalitet signala** — istorijski podaci o SNR-u i RSSI-ju u grafikonima metrika

![Stavka na spisku čvorova sa ocenom Dobar signal: SNR 12,5 dB, RSSI −42 dBm i zelena ikona jačine signala](../../assets/screenshots/nodes_signal_info.png)

## Povezane teme

- [Čvorovi](nodes) — gde se stubići signala pojavljuju na spisku čvorova
- [Metrike čvora](node-metrics) — istorija SNR/RSSI i referenca kvaliteta signala po čvoru
- [Podešavanja — Uređaj i korisnik](settings-radio-user) — predseti modema i njihove granice SNR-a
