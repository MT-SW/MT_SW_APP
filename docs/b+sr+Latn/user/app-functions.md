---
title: Funkcije aplikacije
parent: Uputstvo za korisnika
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

Funkcije aplikacije pokazuju mogućnosti MT_SW Android sistemu i AI asistentima na uređaju (kao što je Gemini) preko Android App Functions API-ja. Kada su uključene, asistent može umesto vas da pokrene tokove rada u mreži, na primer slanje poruke ili proveru stanja mreže, bez otvaranja aplikacije. Funkcije aplikacije su dostupne **samo u Android verzijama za Google**.

> ℹ️ **Napomena:** Ovo je posebno od asistenta **Chirpy** u samoj aplikaciji. Funkcije aplikacije omogućavaju _sistemskom_ AI asistentu da deluje u vašoj mreži; Chirpy je razgovorni asistent unutar same MT_SW aplikacije.

## Uključivanje funkcija aplikacije

Funkcije aplikacije se podešavaju u **Podešavanja → Sistemski AI**. Ekran sadrži:

- **Glavni prekidač** sa oznakom **„Dozvoli pristup AI-ju“**, uz podnaslov _„Dozvoli sistemskim AI asistentima (npr. Gemini) da otkrivaju i koriste funkcije mreže“_. Kada je isključen, nijedna funkcija se ne izlaže sistemu.
- **Pojedinačni prekidač za svaku funkciju**, pa možete da izložite samo one mogućnosti koje želite.

> ⚠️ **Važno:** Funkcije aplikacije su uključene od početka. Na Google verziji glavni prekidač i svaka pojedinačna funkcija, uključujući **Slanje poruke**, počinju uključene, pa asistent može da čita podatke vaše mreže i šalje poruke u nju sve dok ne isključite **Dozvoli pristup AI-ju**.

Funkcije su grupisane u odeljak **Funkcije za upis** (funkcije koje nešto menjaju ili šalju podatke u vašu mrežu) i odeljak **Funkcije za čitanje** (funkcije koje samo vraćaju podatke).

![Ekran funkcija aplikacije sa glavnim i pojedinačnim prekidačima](../../assets/screenshots/app-functions_settings.png)

Snimak ekrana ima isključene **Slanje poruke** i **Preuzmi nedavne poruke** da prikaže podešavanje po funkcijama; sveža instalacija prikazuje sve prekidače uključene.

### Funkcije za upis

| Funkcija | Šta radi |
|----------|--------------|
| **Slanje poruke** | Šalje tekstualnu poruku kontaktu (direktna poruka) ili kanalu. Odbija tekst duži od 228 bajtova i šalje najviše pet poruka u minutu, pa poruke koje sastavi asistent držite kratkim. |

### Funkcije za čitanje

| Funkcija | Šta vraća |
|----------|-----------------|
| **Preuzmi stanje mreže** | Da li ste povezani sa čvorom i koliko čvorova je na mreži. |
| **Preuzmi spisak čvorova** | Spisak čvorova u vašoj mreži. |
| **Preuzmi podatke o kanalima** | Podatke o vašim kanalima. |
| **Preuzmi stanje uređaja** | Stanje povezanog čvora. |
| **Preuzmi podatke o čvoru** | Detaljne podatke o određenom čvoru. |
| **Preuzmi metrike mreže** | Telemetriju i metrike iz vaše mreže. |
| **Preuzmi nedavne poruke** | Nedavne poruke iz vaših razgovora. |
| **Preuzmi sažetak nepročitanih** | Sažetak nepročitanih poruka. |

## Privatnost

> 🔒 **Privatnost:** Funkcija **Slanje poruke** omogućava asistentu da šalje poruke u vašu mrežu u vaše ime, a funkcije za čitanje mu otkrivaju podatke o čvorovima, porukama i metrikama. Pošto su sve počele uključene, izbor koji ovde pravite odnosi se na ono što treba isključiti, a ne na ono što treba uključiti. Svaka funkcija ima svoj prekidač, a **Dozvoli pristup AI-ju** ih sve isključuje odjednom.

## Povezane teme

- [Poruke i kanali](messages-and-channels) — slanje poruka direktno u aplikaciji
- [Čvorovi](nodes) — spisak čvorova iz kojeg čitaju funkcije za čitanje
- [Metrike čvorova](node-metrics) — telemetrija iza funkcije Preuzmi metrike mreže
