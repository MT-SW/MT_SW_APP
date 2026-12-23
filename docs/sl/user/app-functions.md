---
title: Funkcije aplikacije
parent: Uporabniški priročnik
nav_order: 19
last_updated: 2026-10-21
description: Izpostavi zmožnosti mreže sistemu Android in pomočnikom umetne inteligence na napravi, kot je Gemini, da lahko poteke dela v mreži opravijo brez odpiranja aplikacije.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Funkcije aplikacije

Funkcije aplikacije izpostavijo zmožnosti MT_SW sistemu Android in pomočnikom umetne inteligence na napravi (na primer Gemini) prek vmesnika Android App Functions API. Ko so omogočene, lahko pomočnik za vas odkrije in sproži poteke dela v mreži, na primer pošiljanje sporočila ali preverjanje stanja mreže, brez da odprete aplikacijo. Funkcije aplikacije so na voljo **samo v Android gradnjah za Google**.

> ℹ️ **Opomba:** To je ločeno od pomočnika **Chirpy** v aplikaciji. Funkcije aplikacije omogočajo, da *sistemski* pomočnik umetne inteligence deluje z vašo mrežo; Chirpy je pogovorni pomočnik znotraj same aplikacije MT_SW.

## Vklop funkcij aplikacije

Funkcije aplikacije upravljate v **Nastavitve → Sistemska umetna inteligenca**. Zaslon ima:

- **glavno stikalo** z oznako **»Dovoli dostop umetne inteligence«** in podnaslovom *»Naj sistemski pomočniki umetne inteligence (npr. Gemini) odkrijejo in uporabljajo funkcije mreže«*. Ko je izklopljeno, sistemu ni izpostavljena nobena funkcija;
- **posamezno stikalo za vsako funkcijo**, tako da izpostavite samo tiste zmožnosti, ki jih želite.

> ⚠️ **Pomembno:** Funkcije aplikacije so ob namestitvi vklopljene. V gradnji za Google sta glavno stikalo in vsaka posamezna funkcija, vključno s **Pošlji sporočilo**, privzeto vklopljeni. To pomeni, da lahko pomočnik bere podatke vaše mreže in pošilja sporočila v vašo mrežo, dokler ne izklopite **Dovoli dostop umetne inteligence**.

Funkcije so razvrščene v razdelek **Funkcije pisanja** (funkcije, ki kaj spremenijo ali pošljejo podatke v vašo mrežo) in razdelek **Funkcije branja** (funkcije, ki samo vrnejo podatke).

![Zaslon funkcij aplikacije z glavnim in posameznimi stikali](../../assets/screenshots/app-functions_settings.png)

Na posnetku zaslona sta stikali **Pošlji sporočilo** in **Pridobi nedavna sporočila** izklopljeni, da prikažemo nadzor po posameznih funkcijah; na novi namestitvi so vsa stikala vklopljena.

### Funkcije pisanja

| Funkcija | Kaj naredi |
|----------|--------------|
| **Pošlji sporočilo** | Pošlje besedilno sporočilo stiku (neposredno sporočilo) ali kanalu. Zavrne besedilo, daljše od 228 bajtov, in pošlje največ pet sporočil na minuto, zato naj bodo sporočila, ki jih sestavi pomočnik, kratka. |

### Funkcije branja

| Funkcija | Kaj vrne |
|----------|-----------------|
| **Pridobi stanje mreže** | Ali ste povezani z vozliščem in koliko vozlišč je na spletu. |
| **Pridobi seznam vozlišč** | Seznam vozlišč v vaši mreži. |
| **Pridobi podatke o kanalih** | Podatke o vaših kanalih. |
| **Pridobi stanje naprave** | Stanje povezanega vozlišča. |
| **Pridobi podrobnosti vozlišča** | Podrobne podatke o določenem vozlišču. |
| **Pridobi meritve mreže** | Telemetrijo in meritve iz vaše mreže. |
| **Pridobi nedavna sporočila** | Nedavna sporočila iz vaših pogovorov. |
| **Pridobi povzetek neprebranih** | Povzetek neprebranih sporočil. |

## Zasebnost

> 🔒 **Zasebnost:** Funkcija **Pošlji sporočilo** omogoča pomočniku, da v vaše ime pošilja sporočila v vašo mrežo, funkcije branja pa mu razkrijejo podatke o vozliščih, sporočilih in meritvah. Ker so vse privzeto vklopljene, je izbira, ki jo tukaj naredite, to, kaj izklopiti, ne pa kaj vklopiti. Vsaka funkcija ima svoje stikalo, **Dovoli dostop umetne inteligence** pa izklopi vse hkrati.

## Povezane teme

- [Sporočila in kanali](messages-and-channels) — neposredno pošiljanje sporočil v aplikaciji
- [Vozlišča](nodes) — seznam vozlišč, iz katerega berejo funkcije branja
- [Meritve vozlišč](node-metrics) — telemetrija, na kateri temelji funkcija Pridobi meritve mreže
