---
title: Obavijesti
parent: Korisnički priručnik
nav_order: 18
last_updated: 2026-12-22
description: What each MT_SW notification is for, how to silence one kind without the others, and what you can do from a message notification or a watch.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Obavijesti

MT_SW šalje obavijest kad nešto na mesh mreži treba vašu pažnju dok aplikacija nije u vidokrugu: poruku, novi čvor, nisku bateriju ili obavijest s vašeg čvora. Svaka vrsta je zasebna Android kategorija obavijesti, pa jednu možete utišati, a ostale zadržati.

## Kategorije obavijesti

Da vidite kategorije, dodirnite **Obavijesti aplikacije** u odjeljku **Informacije** u **Postavkama**. Otvara se Androidove postavke obavijesti za MT_SW, gdje su kategorije raspoređene u tri skupine.

Na iPhoneu/iPadu ovaj redak se zove **Obavijesti (u postavkama iPhonea)** i otvara stranicu aplikacije u postavkama iPhonea. Tu su sistemske postavke obavijesti (zvuk, natpisi, oznaka, zaključani zaslon) i prekidači za to koji događaji prikazuju obavijest: izravna poruka, novi čvorovi, niska baterija, reakcije, točke i zvuk dok je aplikacija otvorena. Promjena u postavkama iPhonea radi odmah, a promjene koje napravi sama aplikacija (na primjer automatsko isključivanje obavijesti o novim čvorovima na događaju) vide se tamo.

| Skupina | Kategorija | Šalje se za | Dodirom se otvara |
|---|---|---|---|
| Poruke | Obavijesti o izravnim porukama | Poruku poslanu izravno vama | Razgovor |
| Poruke | Obavijesti o porukama kanala | Poruku na jednom od vaših kanala | Kanal |
| Poruke | Obavijesti o reakcijama | Emoji reakciju na poruku u jednom od vaših razgovora | Razgovor |
| Poruke | Obavijesti o točkama | Točku podijeljenu na mesh mreži ili prelazak geografske ograde | Točku na karti |
| Poruke | Obavijesti o upozorenjima | Kritično upozorenje s čvora | Razgovor |
| Mesh | Obavijesti o novim čvorovima | Čvor čuo prvi put | Detalje čvora, ili popis čvorova kad je novih više |
| Mesh | Nadzor čvora | Čvor tiši od vremena postavljenog za njega u nadzoru | Detalje čvora |
| Mesh | Obavijesti o pozivnicama u mesh | Pozivnicu za pridruživanje obližnjoj mreži | Otkrivanje lokalne mreže |
| Mesh | Obavijesti o niskoj bateriji (omiljeni čvorovi) | Baterija omiljenog čvora je na izmaku | Detalje čvora |
| Uređaj | Obavijesti usluge | Veza s vašim čvorom dok aplikacija radi u pozadini | Aplikaciju |
| Uređaj | Obavijesti o niskoj bateriji | Baterija vašeg čvora je na izmaku | Detalje čvora |
| Uređaj | Obavijesti uređaja | Obavijesti s vašeg čvora, poput zahtjeva za provjeru ključa i sigurnosnih upozorenja | Aplikaciju |
| Uređaj | Obavijesti o ažuriranju i vezi | Ažuriranje firmvera za vaš čvor, ili problem s ponovnim povezivanjem | Ažuriranje firmvera, ili Veze |

Prema zadanom, izravne poruke, upozorenja i obavijesti s vašeg čvora iskaču na zaslonu, pozivnice u mesh mrežu i obavijest usluge stižu bez zvuka, a ostale proizvode zvuk. Android zadržava sve što promijenite na kategoriji, a aplikacija to ne može vratiti.

Obavijesti o upozorenjima puštaju alarmni zvuk. Da ih pusti kroz način Ne ometaj, otvorite kategoriju i dopustite joj da nadjača način Ne ometaj; to je korak koji [Početak rada](onboarding#dopuštenje-za-kritična-upozorenja) nudi tijekom postavljanja.

Nove čvorove dijele jednu obavijest, koja ih broji i navodi pet najnovijih. Oglašava se najviše jednom svakih 15 minuta, a između toga se osvježava bez zvuka.

Obavijest usluge ostaje u sjeni dok je MT_SW povezan u pozadini. Prikazuje stanje veze, a također napredak dok traje ažuriranje firmvera ili skeniranje unaprijed postavki. Na Androidu 16 i novijem možete je pretvoriti u [prilagodljivu obavijest](connections#prilagodljive-obavijesti) koja u statusnoj traci prikazuje vašu mesh mrežu ili jedan čvor.

Na televizoru aplikacija se odspaja od čvora kad ga napustite, nakon što završi ažuriranje firmvera ili skeniranje unaprijed postavki, i ponovno se povezuje kad je ponovno otvorite.

> ℹ️ **Napomena:** Aplikacija za računalo nema kategorije obavijesti. Umjesto toga uključuje i isključuje obavijesti iz vlastitih postavki, opisanih u [Postavke obavijesti](desktop#postavke-obavijesti).

## Kad vas poruka obavijesti

Jedna obavijest skuplja nedavne poruke svakog razgovora. Hoće li nova poruka dodati u nju ovisi o tome gdje ste:

- **Čitate taj razgovor:** ništa se ne šalje, jer je poruka već na zaslonu.
- **U aplikaciji, na drugom zaslonu:** obavijest se osvježava bez zvuka.
- **Bilo gdje drugdje:** obavijest se osvježava i oglašava se prema postavci svoje kategorije.

Utišavanje razgovora ili kanala zaustavlja njihove obavijesti, osim poruke koja vas spominje. Utišavanje čvora zaustavlja njegove obavijesti čak i kad vas spominje. Kako utišati, opisano je u [Poruke i kanali](messages-and-channels). Kritično upozorenje vas i dalje obavještava dok čitate njegov razgovor, a samo ga utišavanje ušutka. Kanal utišan na uređaju utišan je i na telefonu, osim kritičnog upozorenja ili poruke koja vas spominje.

## Radnje iz obavijesti

Obavijest o poruci ima tri radnje:

- **Odgovori** šalje poruku u taj razgovor bez otvaranja aplikacije. Obavijest se zatim osvježava i prikazuje vaš odgovor.
- **Označi kao pročitano** briše broj nepročitanih u razgovoru i zatvara obavijest.
- **👍** reagira na najnoviju poruku palcem gore.

Na Androidu 11 i novijem obavijest o poruci može se otvoriti i kao plutajući balončić, opisan u [Balončići razgovora](messages-and-channels#balončići-razgovora).

## Na satu

Wear OS sat uparen s telefonom prikazuje svaku obavijest MT_SW osim obavijesti usluge, koju Android zadržava na telefonu jer nikad ne nestaje. Obavijest o poruci na satu zadržava svoje radnje, a **Odgovori** tamo može ponuditi predložene odgovore. Vlastite postavke obavijesti sata odlučuju hoće li se MT_SW uopće pojaviti na njemu.

## Probne obavijesti

U Postavkama (računalo i telefon) postoje tri probna gumba: "Probni alarm (SOS)", "Probna obavijest s uređaja" i "Probna obavijest o novom čvoru". Odmah pokazuju kako te obavijesti izgledaju i stižu li uopće, bez čekanja na pravi događaj. Vrsta koja je isključena u postavkama ne stiže ni kao proba. Proba nadzora čvora nalazi se u detaljima čvora.

## Srodne teme

- [Poruke i kanali](messages-and-channels) — utišavanje razgovora i čvorova, balončići i stanja poruka
- [Početak rada](onboarding) — koraci obavijesti i kritičnih upozorenja u postavljanju
- [Ažuriranje firmvera](firmware) — zaslon koji otvara obavijest o ažuriranju
- [Lokalno otkrivanje mreže](discovery) — što ponuda pozivnice nudi
