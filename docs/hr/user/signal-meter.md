---
title: Kako radi mjerač signala MT_SW
parent: Korisnički priručnik
nav_order: 15
last_updated: 2026-10-21
description: How the Signal Meter rates quality from SNR relative to the LoRa modem preset — spread spectrum, presets, and what the bars really mean.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Kako radi mjerač signala MT_SW

Mjerač signala — stupići ili boja statusa uz čvor — računa se drukčije nego stupići na mobitelu ili Wi-Fi usmjerniku. Ova stranica objašnjava što mjeri i zašto isto očitanje može značiti nešto drugo na drugom presetu.

## RSSI i SNR

Svaki put kad LoRa modul primi poruku, javlja dva mjerenja:

- **RSSI (Received Signal Strength Indicator)** — sirova snaga koja stiže na antenu.
- **SNR (Signal-to-Noise Ratio)** — koliko signal nadilazi pozadinski šum.

> 💡 **Savjet:** Zamislite RSSI kao koliko glasno prijatelj govori, a SNR kao koliko lako možete izdvojiti njegov glas iz buke u prostoriji. Prijatelj koji viče na koncertu može biti glasan (visok RSSI), ali nerazumljiv (loš SNR), dok je šapat u tihoj knjižnici slab (nizak RSSI), ali savršeno jasan (odličan SNR).

## Dekodiranje ispod razine šuma

Standardni radiji poput FM-a ili Wi-Fija gube signal u šumu kad je pozadinski šum glasniji od njega (negativan SNR). LoRa-ino modulacija raširenog spektra omogućuje radiju da izvuče signal iz šuma i kad je šum glasniji, pa su negativne vrijednosti SNR-a na LoRa-i česte i očekivane — na primjer, −10 dB znači da je signal 10 decibela slabiji od pozadinskog šuma.

Svaki modemski preset ima SNR ograničenje: najniži SNR na kojem taj preset još može dekodirati poruku. Sporiji presetovi podnose slabiji, bučniji signal (negativnije ograničenje, veći domet); brži presetovi trebaju jači signal (manje negativno ograničenje, kraći domet).

## Ocjenjivanje kvalitete signala

Aplikacija ocjenjuje kvalitetu signala (Nema, Loša, Zadovoljavajuća ili Dobra) prema SNR-u u odnosu na SNR ograničenje aktivnog preseta. Kad su dostupni i RSSI i očitanje razine šuma, ona također ocjenjuje razliku između njih u odnosu na to ograničenje i koristi lošiju ocjenu. Inače koristi samo SNR.

S ručnom LoRa konfiguracijom (bez preseta) donja granica dolazi iz faktora raspršenja (SF) te konfiguracije, kao za preset s istim SF-om. Uski i lite pojasevi imaju vlastita ograničenja (uski od -3/-7/-12 dB pri SF7, lite od -5/-10/-15 dB pri SF9), snižena za 2,5 dB za svaki viši SF.

Budući da je ocjena u odnosu na preset, isti SNR se različito ocjenjuje na različitim presetima. SNR od −16 dB ocjenjuje se kao Dobar na Long Fast (SNR ograničenje −17,5 dB), ali kao Nema na Short Fast (SNR ograničenje −7,5 dB). Neka `limit` bude SNR ograničenje aktivnog preseta:

| Razina | Stupići | Kriterij | Značenje |
|-------|------|----------|---------|
| Dobra | Puni | SNR iznad `limit` | Udobno iznad donje granice demodulacije — zdrava veza. |
| Zadovoljavajuća | 3 | manje od 5,5 dB ispod `limit` | Može se dekodirati, ali se približava granici. |
| Loša | 2 | od 5,5 dB do 7,5 dB ispod `limit` | Na rubu onoga što preset može oporaviti. |
| Nema | 1 | više od 7,5 dB ispod `limit` | Daleko ispod donje granice preseta; daljnji paketi s ovog čvora vjerojatno će se izgubiti. |

Ikona nikad nije prazna, pa pažljivo brojite stupiće: jedan stupić znači Nema, a ne slabu ali upotrebljivu vezu, a Dobra je puni klin, a ne skup stupića. Siva ikona s tri stupića s oznakom Nepoznato je zasebno stanje — paket nije nosio nikakvo mjerenje SNR-a, što nije isto kao izmjeriti ga i naći preslab.

> ℹ️ **Napomena:** Boje SNR-a za praćenje rute i informacije o susjedima također koriste ograničenja aktivnog preseta. RSSI tekst ima zasebne boje jačine: zelena iznad −115 dBm, žuta iznad −120 dBm, narančasta iznad −126 dBm, a crvena na −126 dBm ili niže.

## Otkrivanje lokalnih smetnji

Odličan RSSI uz ocjenu s jednim ili dva stupića (Nema ili Loša) upućuje na lokalne smetnje, a ne na udaljenost. Jeftino napajanje, bučno računalo ili obližnji odašiljač mogu stvoriti dovoljno šuma da nadjača inače jak signal.

## Gdje se prikazuju podaci o signalu

U aplikaciji se podaci o signalu pojavljuju na nekoliko mjesta:

- **Popis čvorova** — ikona stupića signala, prikazana samo za čvorove koje je Vaš čvor čuo izravno preko LoRa-e. Čvor do kojeg se dolazi preko posrednika umjesto toga prikazuje broj skokova, jer SNR koji je izmjerio Vaš čvor opisuje zadnji skok, a ne cijelu putanju
- **Pojedinosti čvora** — SNR, RSSI i riječ o kvaliteti u kartici **Pojedinosti** na vrhu zaslona
- **Praćenje rute** — kvaliteta signala po skoku za svaki posrednički čvor
- **Kvaliteta signala** — povijesni podaci o SNR-u i RSSI-ju na grafikonima mjerenja

![Unos na popisu čvorova s ocjenom signala Dobar: SNR 12,5 dB, RSSI −42 dBm i zelena ikona jačine signala](../../assets/screenshots/nodes_signal_info.png)

## Povezane teme

- [Čvorovi](nodes) — gdje se stupići signala prikazuju na popisu čvorova
- [Mjerenja čvora](node-metrics) — povijest SNR-a/RSSI-ja i referenca kvalitete signala za svaki čvor
- [Postavke — Uređaj i korisnik](settings-radio-user) — modemski presetovi i njihova SNR ograničenja
