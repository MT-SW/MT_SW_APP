---
title: Pomoć i dokumentacija u aplikaciji
parent: Uputstvo za korisnika
nav_order: 21
last_updated: 2026-10-21
description: Browse this documentation inside the app, search it, and ask Chirpy — the on-device AI assistant — questions about MT_SW.
aliases:
  - help
  - docs-browser
  - chirpy
  - assistant
---

# Pomoć i dokumentacija u aplikaciji

Ova ista dokumentacija za korisnike dolazi **unutar aplikacije**, pa je možete čitati van mreže bez napuštanja MT_SW-a. Otvorite je iz **Podešavanja → Pomoć i dokumentacija**.

## Pregledanje

Pregledač dokumentacije navodi svaku stranicu uputstva za korisnike. Dodirnite stranicu da je pročitate; slike i unakrsne veze rade kao i ovde.

![Sadržaj pregledača dokumentacije u aplikaciji](../../assets/screenshots/docs-browser_toc.png)

### Pretraga

Dodirnite polje za pretragu na vrhu pregledača dokumentacije da otvorite prikaz pretrage na celom ekranu. Ukucajte da filtrirate stranice po naslovu i ključnim rečima — rezultati se ažuriraju dok kucate, ispod istog polja. Strelica nazad ili radnja pretrage na tastaturi zatvaraju prikaz. Polje se sakriva dok se lista stranica pomera naniže i vraća se kada se pomerite nagore.

![Pretraga dokumentacije u aplikaciji](../../assets/screenshots/docs-browser_search.png)

Stranica otvorena u pregledaču:

![Stranica dokumentacije prikazana u aplikaciji](../../assets/screenshots/docs-browser_page.png)

### Stranice na vašem jeziku

Kada je aplikacija postavljena na drugi jezik osim engleskog, stranica koja ima zajednički prevod otvara se na tom jeziku, sa oznakom **Prevod zajednice** ispod naslova. Na Google verziji za Android stranica bez prevoda zajednice otvara se na engleskom, a zatim se prevodi mašinom na telefonu, uz oznaku **Automatski prevod**. FOSS i verzije za računar prikazuju takvu stranicu na engleskom.

## Chirpy — AI asistent

**Chirpy** odgovara na pitanja o MT_SW-u običnim jezikom, a za izvor koristi ovu ugrađenu dokumentaciju. Dodirnite dugme Chirpy u pregledaču dokumentacije, ukucajte pitanje, a on odgovara odgovorom i vezama do odgovarajućih stranica.

![AI asistent Chirpy koji odgovara na pitanje sa vezama na stranice](../../assets/screenshots/docs-browser_chirpy.png)

Chirpy je samo na Android Google verziji. Na FOSS i verzijama za računar dugme za asistenta se uopšte ne pojavljuje — isto važi i za telefon čiji hardver ne može da pokrene model na uređaju. Pregledanje i sama pretraga pregledača dokumentacije rade normalno na svakoj platformi.

> 🔒 **Privatnost:** Na podržanim telefonima sa Google verzijom, Chirpy radi **na uređaju** koristeći Gemini Nano — vaša pitanja nikad ne napuštaju telefon. Mali model se preuzima pri prvom korišćenju.

## Povezane teme

- [Prevođenje aplikacije](translate) — kako se ove stranice prevode na druge jezike
- [Funkcije aplikacije](app-functions) — posebna integracija sa sistemskim AI-jem (različita od Chirpy-ja)
