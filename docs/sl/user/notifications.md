---
title: Obvestila
parent: Uporabniški priročnik
nav_order: 18
last_updated: 2026-12-22
description: What each MT_SW notification is for, how to silence one kind without the others, and what you can do from a message notification or a watch.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Obvestila

MT_SW pošlje obvestilo, kadar nekaj na mesh potrebuje vašo pozornost, medtem ko aplikacija ni v vidnem polju: sporočilo, novo vozlišče, nizko baterijo ali obvestilo od vašega vozlišča. Vsaka vrsta je svoja kategorija obvestil v Androidu, zato lahko eno utišate in ostale pustite.

## Kategorije obvestil

Da vidite kategorije, tapnite **Obvestila aplikacije** v razdelku **Informacije** v **Nastavitvah**. Odpre se sistemska nastavitev obvestil za MT_SW, kjer so kategorije razvrščene v tri skupine.

Na iPhone/iPad se ta vrstica imenuje **Obvestila (v nastavitvah iPhone)** in odpre stran aplikacije v nastavitvah iPhone. Ima sistemske nastavitve obvestil (zvok, pasice, značko, zaklenjen zaslon) ter stikala, kateri dogodki prikažejo obvestilo: neposredno sporočilo, nova vozlišča, nizka baterija, odzivi, točke poti in zvok, medtem ko je aplikacija odprta. Sprememba v nastavitvah iPhone deluje takoj, spremembe, ki jih naredi sama aplikacija (na primer samodejni izklop obvestil o novih vozliščih na dogodku), pa se tam pokažejo.

| Skupina | Kategorija | Pošlje se za | Tapnitev odpre |
|---|---|---|---|
| Sporočila | Obvestila o neposrednih sporočilih | Sporočilo, poslano neposredno vam | Pogovor |
| Sporočila | Obvestila o oddajnih sporočilih | Sporočilo na enem od vaših kanalov | Kanal |
| Sporočila | Obvestila o odzivih | Čustveni odziv na sporočilo v enem od vaših pogovorov | Pogovor |
| Sporočila | Obvestila o točkah poti | Točka poti, deljena na mesh, ali prehod ograje | Točko poti na zemljevidu |
| Sporočila | Obvestila o opozorilih | Kritično opozorilo z vozlišča | Pogovor |
| Mesh | Obvestila o novih vozliščih | Vozlišče, slišano prvič | Podrobnosti vozlišča ali seznam vozlišč, kadar je novih več |
| Mesh | Nadzornik vozlišč | Vozlišče tiho dlje, kot je nastavljeno zanj v nadzorniku | Podrobnosti vozlišča |
| Mesh | Obvestila o vabilih v mesh | Vabilo za pridružitev bližnji mreži | Lokalno odkrivanje mesha |
| Mesh | Obvestila o nizki bateriji (priljubljena vozlišča) | Baterija priljubljenega vozlišča ponestaja | Podrobnosti vozlišča |
| Naprava | Storitvena obvestila | Povezava z vašim vozliščem, medtem ko aplikacija deluje v ozadju | Aplikacijo |
| Naprava | Obvestila o nizki bateriji | Baterija vašega vozlišča ponestaja | Podrobnosti vozlišča |
| Naprava | Obvestila radia | Obvestila od vašega vozlišča, na primer zahteve za preverjanje ključev in varnostna opozorila | Aplikacijo |
| Naprava | Obvestila o posodobitvah in povezavi | Posodobitev firmwarea za vaše vozlišče ali težava pri ponovni povezavi | Posodobitev firmwarea ali Povezave |

Privzeto se neposredna sporočila, opozorila in obvestila od vašega vozlišča prikažejo na zaslonu, vabila v mesh in storitveno obvestilo pridejo brez zvoka, ostale pa zvenijo. Android ohrani, kar spremenite pri kategoriji, aplikacija pa tega ne more povrniti.

Obvestila o opozorilih predvajajo alarmni zvok. Če jih želite spustiti skozi način Ne moti, odprite kategorijo in dovolite prekrivanje načina Ne moti, to je korak, ki ga med nastavitvijo ponudi [Začetek](onboarding#dovoljenje-za-kritična-opozorila).

Nova vozlišča delijo eno obvestilo, ki jih šteje in navede pet najnovejših. Opozori največ enkrat na 15 minut, vmes pa se posodablja brez zvoka.

Storitveno obvestilo ostane v senci, medtem ko je MT_SW povezan v ozadju. Prikaže stanje povezave in tudi napredek med posodobitvijo firmwarea ali iskanjem prednastavitve. Na Androidu 16 in novejših ga lahko spremenite v [prilagodljivo obvestilo](connections#prilagodljiva-obvestila), ki v vrstici stanja prikaže vaš mesh ali eno vozlišče.

Na televizorju aplikacija ob odhodu prekine povezavo z vozliščem, ko je končana morebitna posodobitev firmwarea ali iskanje prednastavitve, in se znova poveže, ko jo spet odprete.

> ℹ️ **Opomba:** Namizna aplikacija nima kategorij obvestil. Obvestila preklaplja iz svojih nastavitev, opisanih v [Nastavitve obvestil](desktop#nastavitve-obvestil).

## Kdaj vas sporočilo obvesti

Eno obvestilo zbira nedavna sporočila vsakega pogovora. Ali novo sporočilo doda k njemu, je odvisno od tega, kje ste:

- **Berete ta pogovor:** nič se ne objavi, ker je sporočilo že na zaslonu.
- **V aplikaciji, na drugem zaslonu:** obvestilo se posodobi brez zvoka.
- **Kjerkoli drugje:** obvestilo se posodobi in vas opozori, kot je nastavljena njegova kategorija.

Utišanje pogovora ali kanala ustavi njegova obvestila, razen sporočila, ki vas omeni. Utišanje vozlišča ustavi njegova obvestila tudi takrat, ko vas omeni. Kako utišati, je opisano v [Sporočila in kanali](messages-and-channels). Kritično opozorilo vas še vedno opozori, medtem ko berete njegov pogovor, utiša ga samo utišanje. Kanal, utišan na radiu, je utišan tudi na telefonu, razen kritičnega opozorila ali sporočila, ki vas omeni.

## Ukrepanje iz obvestila

Obvestilo o sporočilu ima tri dejanja:

- **Odgovori** pošlje sporočilo v ta pogovor, ne da bi odprli aplikacijo. Obvestilo se nato posodobi in pokaže vaš odgovor.
- **Označi kot prebrano** počisti število neprebranih v pogovoru in odstrani obvestilo.
- **👍** odzove se na najnovejše sporočilo s palcem gor.

Na Androidu 11 in novejšem se obvestilo o sporočilu lahko odpre tudi kot lebdeči balonček, opisan v [Balončki pogovorov](messages-and-channels#mehurčki-pogovorov).

## Na uri

Ura Wear OS, seznanjena s telefonom, prikaže vsa obvestila MT_SW, razen storitvenega obvestila, ki ga Android ohrani na telefonu, ker nikoli ne izgine. Obvestilo o sporočilu na uri ohrani svoja dejanja, **Odgovori** na uri pa lahko ponudi predlagane odgovore. Lastne nastavitve obvestil ure določajo, ali se MT_SW sploh pojavi na njej.

## Preizkusna obvestila

V **Nastavitvah** (računalnik in telefon) so tri preizkusne tipke: „Preizkusni alarm (SOS)“, „Preizkusno obvestilo radia“ in „Preizkusno obvestilo o novem vozlišču“. Takoj pokažejo, kako ta obvestila izgledajo in ali sploh pridejo, brez čakanja na pravi dogodek. Vrsta, ki je v nastavitvah izklopljena, se kot preizkus ne pojavi. Preizkus nadzornika vozlišč je v podrobnostih vozlišča.

## Sorodne teme

- [Sporočila in kanali](messages-and-channels) — utišanje pogovorov in vozlišč, balončki in stanja sporočil
- [Začetek](onboarding) — koraka obvestil in kritičnih opozoril pri nastavitvi
- [Posodobitve firmwarea](firmware) — zaslon, ki ga odpre obvestilo o posodobitvi
- [Lokalno odkrivanje mesha](discovery) — kaj ponuja vabilo v mesh
