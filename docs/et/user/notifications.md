---
title: Teavitused
parent: Kasutusjuhend
nav_order: 18
last_updated: 2026-12-22
description: What each MT_SW notification is for, how to silence one kind without the others, and what you can do from a message notification or a watch.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Teavitused

MT_SW saadab teavituse, kui mesh-is midagi vajab sinu tähelepanu, kuigi rakendus pole silmapiiril: sõnum, uus sõlm, madal aku või teade sinu sõlmelt. Iga liik on oma Androidi teavituskategooria, nii et võid ühe vaigistada ja ülejäänud jätta.

## Teavituskategooriad

Kategooriate nägemiseks puuduta **Seaded** jaotises **Teave** nuppu **Rakenduse teated**. See avab MT_SW Androidi teavitusseaded, kus kategooriad on kolmes rühmas.

iPhone/iPadis on see rida nimega **Teavitused (iPhone'i seadetes)** ning avab rakenduse lehe iPhone'i seadetes. Seal on süsteemsed teavitusseaded (heli, bännerid, märgis, lukustuskuva) ning lülitid, mis sündmused teavitust näitavad: otsesõnum, uued sõlmed, madal aku, reaktsioonid, teekonnapunktid ja heli rakenduse avatuna olles. Muudatus iPhone'i seadetes mõjub kohe ja rakenduse enda muudatused (näiteks uute sõlmede teavituste automaatne väljalülitamine sündmusel) ilmuvad seal.

| Rühm | Kategooria | Saadetud | Puudutamisel avaneb |
|---|---|---|---|
| Sõnumid | Otsesõnumi teavitused | Sulle otse saadetud sõnum | Vestlus |
| Sõnumid | Üldsõnumi teavitused | Sõnum ühel sinu kanalil | Kanal |
| Sõnumid | Reaktsioonide teavitused | Emoji-reaktsioon ühe sinu vestluse sõnumile | Vestlus |
| Sõnumid | Teekonnapunkti teavitused | Mesh-is jagatud teekonnapunkt või geoaia ületamine | Teekonnapunkt kaardil |
| Sõnumid | Hoiatusteavitused | Kriitiline hoiatus sõlmelt | Vestlus |
| Mesh | Uue sõlme teavitused | Sõlm, mida kuuldi esimest korda | Sõlme üksikasjad või sõlmede loend, kui neid on mitu uut |
| Mesh | Sõlme valvur | Sõlm, mis on vaikinud kauem kui valvuris sellele seatud aeg | Sõlme üksikasjad |
| Mesh | Mesh-i kutse teavitused | Kutse liituda lähedal oleva mesh-iga | Kohalik mesh-i avastamine |
| Mesh | Madala aku teavitused (lemmiksõlmed) | Lemmiksõlme aku hakkab otsa saama | Sõlme üksikasjad |
| Seade | Teenuseteavitused | Ühendus sinu sõlmega, kui rakendus töötab taustal | Rakendus |
| Seade | Madala aku teavitused | Sinu sõlme aku hakkab otsa saama | Sõlme üksikasjad |
| Seade | Seadme teavitused | Teated sinu sõlmelt, näiteks võtmete kinnitamise nõuded ja turvahoiatused | Rakendus |
| Seade | Uuenduse ja ühenduse teavitused | Sinu sõlme püsivara uuendus või probleem sellega uuesti ühenduse loomisel | Püsivara uuendus või Ühendus |

Vaikimisi ilmuvad otsesõnumid, hoiatused ja teated sinu sõlmelt ekraanile, mesh-i kutsed ja teenuseteavitus tulevad ilma helita ning ülejäänud teevad heli. Androidi salvestab kõik, mida kategooria kohta muudad, ja rakendus ei saa seda tagasi muuta.

Hoiatusteavitused mängivad alarmi heli. Selleks, et need läbiksid ka režiimi Mitte segada, ava kategooria ja luba tal režiim Mitte segada tühistada — seda sammu pakub [Alustamine](onboarding#critical-alerts-permission) seadistuse ajal.

Uued sõlmed jagavad ühte teavitust, mis loeb neid ja loetleb viis uuemat. See hoiatab kõige rohkem kord 15 minuti jooksul ja uueneb vahepeal ilma helita.

Teenuseteavitus jääb teavituspaneeli, kui MT_SW on taustal ühendatud. See näitab ühenduse olekut ning näitab edenemist püsivara uuendamise või eelseadistuse skaneerimise ajal. Androidi 16 ja uuemal saad selle muuta [kohanduvaks teavituseks](connections#adaptive-notifications), mis näitab olekuribal sinu mesh-i või ühte sõlme.

Teleris lahutab rakendus sinu sõlmest ühenduse, kui lahkud, kui püsivara uuendus või eelseadistuse skaneerimine on lõppenud, ja loob ühenduse uuesti, kui rakenduse uuesti avad.

> ℹ️ **Märkus:** Töölaua rakendusel pole teavituskategooriaid. Selle asemel lülitab ta teavitusi oma seadetest, nagu kirjeldatud jaotises [Teavituste eelistused](desktop#notification-preferences).

## Millal sõnum sind teavitab

Üks teavitus koondab iga vestluse hiljutised sõnumid. Kas uus sõnum sellele lisandub, sõltub sellest, kus sa oled:

- **Loed seda vestlust:** midagi ei saadeta, sest sõnum on juba ekraanil.
- **Rakenduses, teisel ekraanil:** teavitus uueneb ilma helita.
- **Mujal:** teavitus uueneb ja hoiatab sind nii, nagu selle kategooria on seatud.

Vestluse või kanali vaigistamine peatab selle teavitused, välja arvatud sõnum, mis sind mainib. Sõlme vaigistamine peatab selle teavitused isegi siis, kui see sind mainib. Kuidas vaigistada, on kirjeldatud jaotises [Sõnumid ja kanalid](messages-and-channels). Kriitiline hoiatus hoiatab sind ka siis, kui loed selle vestlust, ja ainult vaigistamine seda vaigistab. Kanal, mis on seadmes vaigistatud, vaigistatakse ka telefonis, välja arvatud kriitiline hoiatus või sõnum, mis sind mainib.

## Tegutsemine teavitusest

Sõnumi teavitusel on kolm tegevust:

- **Vasta** saadab sõnumi sellesse vestlusse ilma rakendust avamata. Teavitus uueneb ja näitab sinu vastust.
- **Märgi loetuks** tühjendab vestluse lugemata arvu ja sulgeb teavituse.
- **👍** reageerib uusimale sõnumile pöidla üles.

Androidi 11 ja uuemal võib sõnumi teavitus avaneda ka ujuva mullina, mida kirjeldatakse jaotises [Vestluse mullid](messages-and-channels#conversation-bubbles).

## Kellas

Wear OS-i kell, mis on telefoniga seotud, näitab kõiki MT_SW teavitusi, välja arvatud teenuseteavitust, mida Android hoiab telefonis, sest see ei kao kunagi. Sõnumi teavitus säilitab oma tegevused kellal ning **Vasta** seal võib pakkuda soovitatud vastuseid. Kas MT_SW kellal üldse ilmub, otsustavad kella enda teavitusseaded.

## Katseteavitused

Seadetes (töölaual ja telefonis) on kolm katsenuppu: "Testi alarm (SOS)", "Testi teade seadmelt" ja "Testi uue sõlme teavitus". Need näitavad kohe, kuidas need teavitused välja näevad ja kas need üldse kohale jõuavad, ilma et peaksid ootama päris sündmust. Liik, mis seadetes on välja lülitatud, ei jõua kohale ka katsena. Sõlme valvuri test on sõlme üksikasjades.

## Seotud teemad

- [Sõnumid ja kanalid](messages-and-channels) — vestluste ja sõlmede vaigistamine, mullid ja sõnumite olekud
- [Alustamine](onboarding) — teavituste ja kriitiliste hoiatuste sammud seadistuses
- [Püsivara uuendused](firmware) — ekraan, mida uuenduse teavitus avab
- [Kohalik mesh-i avastamine](discovery) — mida mesh-i kutse pakub
