---
title: Funkcije aplikacije
parent: Korisnički priručnik
nav_order: 19
last_updated: 2026-10-21
description: Expose mesh capabilities to the Android system and on-device AI assistants such as Gemini, so they can run mesh workflows without opening the app.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Funkcije aplikacije

Funkcije aplikacije izlažu mogućnosti MT_SW Android sustavu i AI asistentima na uređaju (kao što je Gemini) putem Android App Functions API-ja. Kad su uključene, asistent može za vas otkriti i pokrenuti mesh tijekove — na primjer slanje poruke ili provjeru stanja vaše mesh mreže — bez otvaranja aplikacije. Funkcije aplikacije dostupne su **samo u Android verziji s Google uslugama**.

> ℹ️ **Napomena:** Ovo je odvojeno od asistenta **Chirpy** unutar aplikacije. Funkcije aplikacije omogućuju *sustavnom* AI asistentu da djeluje na vašoj mesh mreži; Chirpy je razgovorni asistent unutar same aplikacije MT_SW.

## Uključivanje funkcija aplikacije

Funkcijama aplikacije upravljate u **Postavke → Sustavna AI**. Zaslon ima:

- **Glavni prekidač** s oznakom **"Dopusti pristup AI-u"**, s podnaslovom *"Neka sustavni AI asistenti (npr. Gemini) otkrivaju i koriste mesh funkcije"*. Kad je isključen, nijedna funkcija se ne izlaže sustavu.
- **Pojedinačni prekidač za svaku funkciju**, da izložite samo mogućnosti koje želite.

> ⚠️ **Važno:** Funkcije aplikacije isporučuju se uključene. Na verziji s Google uslugama glavni prekidač i svaka pojedinačna funkcija, **uključujući Pošalji poruku**, počinju uključeni — pa asistent može čitati podatke vaše mesh mreže i slati poruke na nju dok ne isključite **Dopusti pristup AI-u**.

Funkcije su grupirane u odjeljak **Funkcije pisanja** (funkcije koje nešto mijenjaju ili šalju podatke na vašu mesh mrežu) i odjeljak **Funkcije čitanja** (funkcije koje samo vraćaju podatke).

![Zaslon funkcija aplikacije s glavnim i pojedinačnim prekidačima](../../assets/screenshots/app-functions_settings.png)

Na slici su **Pošalji poruku** i **Dohvati nedavne poruke** isključene da prikažu upravljanje po funkciji; svježa instalacija prikazuje sve prekidače uključene.

### Funkcije pisanja

| Funkcija | Što radi |
|----------|--------------|
| **Pošalji poruku** | Šalje tekstualnu poruku kontaktu (izravna poruka) ili kanalu. Odbija tekst veći od 228 bajtova i šalje najviše pet poruka u minuti, pa neka poruke koje sastavlja asistent budu kratke. |

### Funkcije čitanja

| Funkcija | Što vraća |
|----------|-----------------|
| **Dohvati stanje mesh mreže** | Jeste li povezani s čvorom i koliko je čvorova na mreži. |
| **Dohvati popis čvorova** | Popis čvorova na vašoj mesh mreži. |
| **Dohvati podatke o kanalima** | Podatke o vašim kanalima. |
| **Dohvati stanje uređaja** | Stanje vašeg povezanog čvora. |
| **Dohvati detalje čvora** | Detaljne podatke o određenom čvoru. |
| **Dohvati mjerenja mesh mreže** | Telemetriju i mjerenja s vaše mesh mreže. |
| **Dohvati nedavne poruke** | Nedavne poruke iz vaših razgovora. |
| **Dohvati sažetak nepročitanih** | Sažetak nepročitanih poruka. |

## Privatnost

> 🔒 **Privatnost:** Funkcija **Pošalji poruku** omogućuje asistentu da šalje poruke na vašu mesh mrežu u vaše ime, a funkcije čitanja izlažu podatke o čvorovima, porukama i mjerenjima. Budući da su sve uključene od početka, ono što ovdje birate je što treba isključiti, a ne što uključiti. Svaka funkcija ima vlastiti prekidač, a **Dopusti pristup AI-u** isključuje sve odjednom.

## Srodne teme

- [Poruke i kanali](messages-and-channels) — slanje poruka izravno u aplikaciji
- [Čvorovi](nodes) — popis čvorova iz kojeg čitaju funkcije čitanja
- [Mjerenja čvora](node-metrics) — telemetrija iza funkcije Dohvati mjerenja mesh mreže
