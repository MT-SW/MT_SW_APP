---
title: Pranešimai
parent: Naudotojo vadovas
nav_order: 18
last_updated: 2026-12-22
description: What each MT_SW notification is for, how to silence one kind without the others, and what you can do from a message notification or a watch.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Pranešimai

MT_SW rodo pranešimą, kai mesh tinkle kažkas reikalauja jūsų dėmesio, o programa nematoma: žinutė, naujas mazgas, mažas akumuliatoriaus lygis arba pranešimas iš jūsų mazgo. Kiekviena rūšis turi savo Android pranešimų kategoriją, todėl galite nutildyti vieną ir palikti kitas.

## Pranešimų kategorijos

Norėdami pamatyti kategorijas, **Nustatymuose** skyriuje **Informacija** palieskite **Programos pranešimai**. Atsidarys Android MT_SW pranešimų nustatymai, kur kategorijos išdėstytos trijose grupėse.

iPhone/iPad įrenginiuose ši eilutė vadinasi **Pranešimai (iPhone nustatymuose)** ir atveria programos puslapį iPhone nustatymuose. Ten yra sistemos pranešimų nustatymai (garsas, baneriai, ženklelis, užrakinimo ekranas) ir jungikliai, kurie įvykiai rodo pranešimą: tiesioginė žinutė, nauji mazgai, mažas akumuliatoriaus lygis, reakcijos, žymės ir garsas, kai programa atidaryta. Pakeitimas iPhone nustatymuose veikia iš karto, o pačios programos atlikti pakeitimai (pavyzdžiui, automatinis naujų mazgų pranešimų išjungimas renginio metu) ten rodomi.

| Grupė | Kategorija | Rodoma, kai | Palietus atveriama |
|---|---|---|---|
| Žinutės | Tiesioginių žinučių pranešimai | Žinutė, išsiųsta tiesiogiai jums | Pokalbis |
| Žinutės | Transliacijos žinučių pranešimai | Žinutė jūsų kanale | Kanalas |
| Žinutės | Reakcijų pranešimai | Emodzi reakcija į žinutę jūsų pokalbiuose | Pokalbis |
| Žinutės | Žymių pranešimai | Mesh tinkle bendrinama žymė arba geofence kirtimas | Žymė žemėlapyje |
| Žinutės | Signalo pranešimai | Kritinis signalas iš mazgo | Pokalbis |
| Mesh | Naujų mazgų pranešimai | Pirmą kartą girdimas mazgas | Mazgo duomenys arba mazgų sąrašas, kai naujų keli |
| Mesh | Mazgo stebėjimas | Mazgas tyli ilgiau, nei nustatyta stebėjimui | Mazgo duomenys |
| Mesh | Mesh kvietimo pranešimai | Kvietimas prisijungti prie netoliese esančio mesh | Vietinis Mesh aptikimas |
| Mesh | Mažo akumuliatoriaus pranešimai (mėgstami mazgai) | Mėgstamo mazgo akumuliatorius senka | Mazgo duomenys |
| Įrenginys | Tarnybos pranešimai | Ryšys su jūsų mazgu, kol programa veikia fone | Programa |
| Įrenginys | Mažo akumuliatoriaus pranešimai | Jūsų mazgo akumuliatorius senka | Mazgo duomenys |
| Įrenginys | Įrenginio pranešimai | Pranešimai iš jūsų mazgo, pavyzdžiui, raktų patvirtinimo užklausos ir saugumo įspėjimai | Programa |
| Įrenginys | Atnaujinimo ir ryšio pranešimai | Programinės įrangos atnaujinimas jūsų mazgui arba problema prisijungiant iš naujo | Programinės įrangos atnaujinimas arba Ryšiai |

Pagal numatytuosius nustatymus tiesioginės žinutės, signalai ir pranešimai iš jūsų mazgo iššoka ekrane, mesh kvietimai ir tarnybos pranešimas ateina be garso, o likę skleidžia garsą. Android išsaugo tai, ką pakeičiate kategorijoje, o programa to atstatyti negali.

Signalų pranešimai groja signalinį garsą. Kad jie praeitų ir per Netrikdyti, atverkite kategoriją ir leiskite jai perrašyti Netrikdyti – tai žingsnis, kurį [Pradžia](onboarding#critical-alerts-permission) siūlo sąrankos metu.

Nauji mazgai turi vieną pranešimą, kuris juos suskaičiuoja ir išvardija penkis naujausius. Jis įspėja ne dažniau kaip kartą per 15 minučių, o tarp tų kartų atsinaujina be garso.

Tarnybos pranešimas lieka pranešimų skydelyje, kol MT_SW prijungta fone. Jame rodoma ryšio būsena, o vykstant programinės įrangos atnaujinimui arba išankstinių nustatymų nuskaitymui – ir eiga. Android 16 ir naujesnėse versijose galite jį paversti [adaptyviu pranešimu](connections#adaptive-notifications), kuris būsenos juostoje rodo jūsų mesh arba vieną mazgą.

Televizoriuje programa atsijungia nuo jūsų mazgo, kai ją palikote, kai baigiasi bet koks programinės įrangos atnaujinimas ar išankstinių nustatymų nuskaitymas, ir vėl prisijungia, kai ją atidarote.

> ℹ️ **Pastaba:** Darbalaukio programoje nėra pranešimų kategorijų. Ji pranešimus jungia savo nustatymuose, aprašytuose [Pranešimų nuostatos](desktop#notification-preferences).

## Kada žinutė jums praneša

Vienas pranešimas surenka kiekvieno pokalbio naujausias žinutes. Ar nauja žinutė jį papildo, priklauso nuo to, kur esate:

- **Skaitote tą pokalbį:** nieko nerodoma, nes žinutė jau ekrane.
- **Programoje, kitame ekrane:** pranešimas atsinaujina be garso.
- **Bet kur kitur:** pranešimas atsinaujina ir įspėja pagal tos kategorijos nustatymą.

Pokalbio ar kanalo nutildymas sustabdo jo pranešimus, išskyrus žinutę, kurioje jus paminėjo. Mazgo nutildymas sustabdo jo pranešimus net tada, kai jis jus mini. Kaip nutildyti, rasite [Žinutės ir kanalai](messages-and-channels) puslapyje. Kritinis signalas jus įspėja net tada, kai skaitote jo pokalbį, ir jį nutildo tik nutildymas. Įrenginyje nutildytas kanalas telefone taip pat tylimas, išskyrus kritinį signalą ar žinutę, kurioje jus paminėjo.

## Veiksmai iš pranešimo

Žinutės pranešimas turi tris veiksmus:

- **Atsakyti** išsiunčia žinutę tam pokalbiui neatidarius programos. Tada pranešimas atsinaujina ir rodo jūsų atsakymą.
- **Pažymėti kaip perskaitytą** panaikina pokalbio neskaitytų žinučių skaičių ir paslepia pranešimą.
- **👍** reaguoja į naujausią žinutę pakeltu nykščiu.

Android 11 ir naujesnėse versijose žinutės pranešimas taip pat gali atsidaryti kaip plaukiojantis burbulas, aprašytas [Pokalbių burbuluose](messages-and-channels#conversation-bubbles).

## Laikrodyje

Su telefonu susietas Wear OS laikrodis rodo visus MT_SW pranešimus, išskyrus tarnybos pranešimą, kurį Android palieka telefone, nes jis niekada nedingsta. Žinutės pranešimas laikrodyje išlaiko savo veiksmus, o **Atsakyti** čia gali siūlyti pasiūlytus atsakymus. Laikrodžio paties pranešimų nustatymai lemia, ar MT_SW apskritai į jį patenka.

## Bandomieji pranešimai

Nustatymuose (darbalaukyje ir telefone) yra trys bandymo mygtukai: „Bandomasis signalas (SOS)“, „Bandomasis pranešimas iš įrenginio“ ir „Bandomasis naujo mazgo pranešimas“. Jie iš karto parodo, kaip šie pranešimai atrodo ir ar apskritai ateina, nelaukiant tikro įvykio. Rūšis, išjungta nustatymuose, bandomojo pranešimo taip pat negauna. Mazgo stebėjimo bandymas yra mazgo duomenyse.

## Susijusios temos

- [Žinutės ir kanalai](messages-and-channels) – pokalbių ir mazgų nutildymas, burbulai ir žinučių būsenos
- [Pradžia](onboarding) – pranešimų ir kritinių signalų žingsniai sąrankoje
- [Programinės įrangos atnaujinimai](firmware) – ekranas, kurį atveria atnaujinimo pranešimas
- [Vietinis Mesh aptikimas](discovery) – ką siūlo mesh kvietimas
