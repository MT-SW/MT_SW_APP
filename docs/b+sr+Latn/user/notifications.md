---
title: Obaveštenja
parent: Uputstvo za korisnika
nav_order: 18
last_updated: 2026-12-22
description: What each MT_SW notification is for, how to silence one kind without the others, and what you can do from a message notification or a watch.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Obaveštenja

MT_SW šalje obaveštenje kada nešto u mreži treba vas dok aplikacija nije na vidiku: poruka, novi čvor, slaba baterija ili napomena sa vašeg čvora. Svaka vrsta je svoja Android kategorija obaveštenja, pa možete isključiti jednu i zadržati ostala.

## Kategorije obaveštenja

Da vidite kategorije, dodirnite **Obaveštenja aplikacije** u odeljku **Informacije** u **Podešavanjima**. Otvara se Android podešavanje obaveštenja za MT_SW, gde su kategorije raspoređene u tri grupe.

Na iPhone/iPad uređajima ovaj red se zove **Obaveštenja (u podešavanjima iPhone-a)** i otvara stranicu aplikacije u podešavanjima iPhone-a. Tu su sistemska podešavanja obaveštenja (zvuk, baneri, značka, zaključani ekran) i prekidači za to koji događaji prikazuju obaveštenje: direktna poruka, novi čvorovi, slaba baterija, reakcije, tačke puta i zvuk dok je aplikacija otvorena. Promena u podešavanjima iPhone-a deluje odmah, a promene koje sama aplikacija napravi (na primer automatsko isključivanje obaveštenja o novim čvorovima na događaju) tamo se vide.

| Grupa | Kategorija | Šalje se za | Dodirom se otvara |
|---|---|---|---|
| Poruke | Obaveštenja o direktnim porukama | Poruka poslata direktno vama | Razgovor |
| Poruke | Obaveštenja o porukama za sve | Poruka na jednom od vaših kanala | Kanal |
| Poruke | Obaveštenja o reakcijama | Emotikon reakcija na poruku u jednom od vaših razgovora | Razgovor |
| Poruke | Obaveštenja o tačkama puta | Tačka puta podeljena u mreži, ili prelazak geoograde | Tačka puta na mapi |
| Poruke | Obaveštenja o upozorenjima | Kritično upozorenje sa čvora | Razgovor |
| Mreža | Obaveštenja o novim čvorovima | Čvor čuo prvi put | Podaci o čvoru, ili spisak čvorova kada ih je više novih |
| Mreža | Nadzor čvora | Čvor tih za duže od onoga što je podešeno za njega u nadzoru | Podaci o čvoru |
| Mreža | Obaveštenja o pozivnici u mrežu | Pozivnica za pridruživanje mreži u blizini | Otkrivanje mreža u blizini |
| Mreža | Obaveštenja o slaboj bateriji (omiljeni čvorovi) | Baterija omiljenog čvora je pri kraju | Podaci o čvoru |
| Uređaj | Obaveštenja usluge | Veza sa vašim čvorom dok aplikacija radi u pozadini | Aplikacija |
| Uređaj | Obaveštenja o slaboj bateriji | Baterija vašeg čvora je pri kraju | Podaci o čvoru |
| Uređaj | Obaveštenja uređaja | Napomene sa vašeg čvora, kao što su zahtevi za proveru ključeva i bezbednosna upozorenja | Aplikacija |
| Uređaj | Obaveštenja o ažuriranju i vezi | Ažuriranje firmvera za vaš čvor, ili problem pri ponovnom povezivanju sa njim | Ažuriranje firmvera, ili Povezivanje |

Podrazumevano, direktne poruke, upozorenja i napomene sa vašeg čvora iskaču na ekranu, pozivnice u mrežu i obaveštenje usluge stižu bez zvuka, a ostalo pravi zvuk. Android zadržava ono što promenite na kategoriji, a aplikacija to ne može vratiti.

Obaveštenja o upozorenjima puštaju alarm. Da ih propuštaju i kroz režim Ne uznemiravaj, otvorite kategoriju i dozvolite joj da nadjača režim Ne uznemiravaj, što je korak koji [Prvi koraci](onboarding#critical-alerts-permission) nude pri podešavanju.

Novi čvorovi dele jedno obaveštenje, koje ih broji i navodi najnovijih pet. Oglašava se najviše jednom na 15 minuta, a između toga se ažurira bez zvuka.

Obaveštenje usluge ostaje u zasenčenju dok je MT_SW povezan u pozadini. Prikazuje stanje veze, a takođe i napredak dok se izvršava ažuriranje firmvera ili skeniranje preseta. Na Android 16 i novijem možete ga pretvoriti u [adaptivno obaveštenje](connections#adaptive-notifications) koje u traci statusa prikazuje vašu mrežu ili jedan čvor.

Na TV uređaju aplikacija prekida vezu sa vašim čvorom kad ga napustite, kada završi svako ažuriranje firmvera ili skeniranje preseta, i ponovo se povezuje kada je otvorite.

> ℹ️ **Napomena:** Aplikacija za računar nema kategorije obaveštenja. Umesto toga uključuje i isključuje obaveštenja iz sopstvenih podešavanja, što je opisano u [Podešavanja obaveštenja](desktop#notification-preferences).

## Kada poruka šalje obaveštenje

Jedno obaveštenje skuplja nedavne poruke svakog razgovora. Da li nova poruka u njega ulazi zavisi od toga gde ste:

- **Čitate taj razgovor:** ništa se ne šalje, jer je poruka već na ekranu.
- **U aplikaciji, na drugom ekranu:** obaveštenje se ažurira bez zvuka.
- **Bilo gde drugde:** obaveštenje se ažurira i oglašava vas onako kako je podešena njegova kategorija.

Utišavanje razgovora ili kanala zaustavlja njegova obaveštenja, osim za poruku koja vas pominje. Utišavanje čvora zaustavlja njegova obaveštenja čak i kada vas pominje. Kako se utišava je u [Poruke i kanali](messages-and-channels). Kritično upozorenje vas i dalje oglašava dok čitate njegov razgovor, a samo utišavanje ga zaustavi. Kanal utišan na uređaju utišan je i na telefonu, osim za kritično upozorenje ili poruku koja vas pominje.

## Radnje iz obaveštenja

Obaveštenje o porukama ima tri radnje:

- **Odgovori** šalje poruku u taj razgovor bez otvaranja aplikacije. Obaveštenje se tada ažurira i prikazuje vaš odgovor.
- **Označi kao pročitano** briše broj nepročitanih u razgovoru i sklanja obaveštenje.
- **👍** reaguje na najnoviju poruku palcem gore.

Na Android 11 i novijem, obaveštenje o poruci može da se otvori i kao plutajući balon, što je opisano u [Baloni razgovora](messages-and-channels#conversation-bubbles).

## Na satu

Wear OS sat uparen sa telefonom prikazuje svako obaveštenje MT_SW-a osim obaveštenja usluge, koje Android zadržava na telefonu jer nikad ne nestaje. Obaveštenje o poruci zadržava svoje radnje i na satu, a **Odgovori** tamo može da ponudi predložene odgovore. Podešavanja obaveštenja samog sata odlučuju da li se MT_SW uopšte pojavljuje na njemu.

## Test obaveštenja

U Podešavanjima (računar i telefon) postoje tri dugmeta za proveru: „Test alarma (SOS)“, „Test napomene sa uređaja“ i „Test obaveštenja o novom čvoru“. Odmah pokazuju kako ta obaveštenja izgledaju i da li uopšte stižu, bez čekanja stvarnog događaja. Vrsta koja je isključena u podešavanjima ne stiže ni kao test. Test nadzora čvora je u podacima o čvoru.

## Povezane teme

- [Poruke i kanali](messages-and-channels) — utišavanje razgovora i čvorova, baloni i stanja poruka
- [Prvi koraci](onboarding) — koraci obaveštenja i kritičnih upozorenja pri podešavanju
- [Ažuriranja firmvera](firmware) — ekran koji otvara obaveštenje o ažuriranju
- [Otkrivanje mreža u blizini](discovery) — šta nudi pozivnica u mrežu
