---
title: Pomoć i dokumentacija u aplikaciji
parent: Korisnički priručnik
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

Ista ova korisnička dokumentacija isporučuje se **unutar aplikacije**, pa je možete čitati izvan mreže bez napuštanja MT_SW. Otvorite je iz **Postavke → Pomoć i dokumentacija**.

## Pregledavanje

Preglednik dokumentacije prikazuje svaku stranicu korisničkog vodiča. Dodirnite stranicu za čitanje; slike i unakrsne poveznice rade kao i ovdje.

![Sadržaj preglednika dokumentacije u aplikaciji](../../assets/screenshots/docs-browser_toc.png)

### Pretraga

Dodirnite polje za pretragu na vrhu preglednika dokumentacije za otvaranje pregleda pretrage preko cijelog zaslona. Upišite za filtriranje stranica po naslovu i ključnim riječima — rezultati se mijenjaju dok tipkate, ispod istog polja. Strelica natrag ili radnja pretrage na tipkovnici zatvaraju pregled. Polje se sakriva dok se krećete prema dolje po popisu stranica i vraća se kad se pomaknete prema gore.

![Pretraga dokumentacije u aplikaciji](../../assets/screenshots/docs-browser_search.png)

Stranica otvorena u pregledniku:

![Stranica dokumentacije prikazana u aplikaciji](../../assets/screenshots/docs-browser_page.png)

### Stranice na vašem jeziku

Kad je aplikacija postavljena na jezik različit od engleskog, stranica koja ima prijevod zajednice otvara se na tom jeziku, s oznakom **Prevela zajednica** ispod naslova. Na Android verziji s Google uslugama stranica bez prijevoda zajednice otvara se na engleskom, pa se zatim strojno prevodi na telefonu, s oznakom **Automatski preveden**. Verzije FOSS i za računalo takve stranice prikazuju na engleskom.

## Chirpy — AI asistent

**Chirpy** odgovara na pitanja o MT_SW običnim jezikom, a kao izvor koristi ovu ugrađenu dokumentaciju. Dodirnite gumb Chirpy u pregledniku dokumentacije, upišite pitanje, a on odgovara i navodi poveznice na odgovarajuće stranice.

![AI asistent Chirpy odgovara na pitanje s poveznicama na stranice](../../assets/screenshots/docs-browser_chirpy.png)

Chirpy postoji samo u Android verziji s Google uslugama. U verzijama FOSS i za računalo gumb asistenta uopće se ne pojavljuje — isto vrijedi i na telefonu čiji hardver ne može pokrenuti model na uređaju. Pregledavanje i vlastita pretraga preglednika dokumentacije rade normalno na svim platformama.

> 🔒 **Privatnost:** Na podržanim telefonima s verzijom za Google usluge Chirpy radi **na uređaju** koristeći Gemini Nano — vaša pitanja nikad ne napuštaju telefon. Mali model preuzima se pri prvoj upotrebi.

## Srodne teme

- [Prevođenje aplikacije](translate) — kako se ove stranice prevode na druge jezike
- [Funkcije aplikacije](app-functions) — zasebna integracija sa sustavnom AI (različita od Chirpyja)
