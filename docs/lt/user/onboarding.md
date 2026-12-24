---
title: Pradžia
parent: Naudotojo vadovas
nav_order: 1
last_updated: 2026-12-18
description: First-launch setup — permissions, onboarding flow, and next steps after connecting your node.
aliases:
  - first-launch
  - setup
  - intro
---

# Pradžia

Šis puslapis aprašo MT_SW Android programos pirmo paleidimo eigą, kam reikalingas kiekvienas leidimas ir kaip vėliau į juos grįžti.

## Pirmas paleidimas

Kai pirmą kartą atidarote programą, ji veda per įvadinę eigą, kuri sukonfigūruoja pagrindinius leidimus ir nustatymus. Atlikite kiekvieną žingsnį eilės tvarka arba praleiskite jį — čia niekas nėra vienkartinis pasiūlymas. Kiekvieną leidimą galite peržiūrėti ir suteikti vėliau skiltyje **Leidimai** programos **Nustatymai**.

### Sveikinimo ekranas

Sveikinimo ekrane pristatoma MT_SW su trimis funkcijų eilutėmis:

| | |
|---|---|
| **Būkite ryšyje bet kur** | Bendraukite be mobiliojo ryšio tinklo su draugais ir bendruomene. |
| **Kurkite savo tinklus** | Lengvai sukurkite privačius mesh tinklus saugiam ir patikimam ryšiui atokiose vietovėse. |
| **Sekite ir dalykitės vietomis** | Dalykitės savo vieta realiuoju laiku ir koordinuokite grupę su integruotomis GPS funkcijomis. |

Palieskite **Pradėti**, kad pereitumėte per paruošimo eigą.

![Sveikinimo ekranas](../../assets/screenshots/onboarding_welcome.png)

## Leidimai

Programa paruošimo metu prašo kelių leidimų. Kiekvienas jų turi konkretų tikslą, o kai kurie būtini pagrindinei funkcijai.

### Bluetooth leidimas

Bluetooth yra pagrindinis ryšio būdas tarp jūsų telefono ir mesh mazgo. Ekrane **Bluetooth** parodoma, ką jums duoda šis leidimas:
- **Atradimas** — rasti ir atpažinti netoliese esančius MT_SW įrenginius.
- **Konfigūravimas** — belaidžiu būdu tvarkyti įrenginio nustatymus ir kanalus.

Android 12 ir naujesnėse versijose Android klausia vieną kartą, dėl **Įrenginiai netoliese**, ir šis vienas suteikimas apima ir paiešką, ir prisijungimą. Be jo reikės naudoti USB ar TCP ryšius. Aparatinėje įrangoje be Bluetooth LE paruošimas šį ekraną praleidžia.

### Vietos leidimas

> ℹ️ **Pastaba:** Android 12 ir naujesnėse versijose vieta Bluetooth veikimui nebūtina. **Android 11 ir senesnėse** versijose vietos žingsnis yra vienas, Bluetooth ekrane, o ne du — tos versijos Bluetooth paiešką laiko vietos funkcija, todėl programa prašo Vietos, o ne „Įrenginiai netoliese“. Prašymas du kartus priartintų prie taško, kai Android nebesiūlo dialogo visai (antras atsisakymas Android 11; žymimasis langelis „Daugiau neklausti“ Android 10 ir senesnėse). **Android 12 ir naujesnėje** abu leidimai atskiri: „Įrenginiai netoliese“ deklaruojami kaip `neverForLocation`, todėl atsisakius vietos vis tiek galite rasti mazgą ir prisijungti prie jo.

MT_SW vietą naudoja ir:
- Jūsų pozicijai rodyti mesh žemėlapyje
- Atstumams iki kitų mazgų skaičiuoti
- GPS koordinatėms bendrinti su kitais mesh nariais (jei įjungta)

Android 12 ir naujesnėje versijoje pasirinkite **Tiksli**, kad bendrintumėte savo poziciją su mesh tinklu: apytikslis leidimas jus vis tiek parodo žemėlapyje, bet pozicijos bendrinimui reikia tikslios vietos.

Suteikite **„Naudojant programą“**. Programa nekreipiasi dėl vietos fone — `ACCESS_BACKGROUND_LOCATION` jos manifeste nėra — todėl Android nesiūlo parinkties „Visada“, o pozicijos atnaujinamos, kol programa veikia priekiniame plane arba vykdo savo priekinio plano tarnybą.

Atsisakius likusi programos dalis veikia toliau: Android 12 ir naujesnėje versijoje Bluetooth nepaveikiamas, o išjungiami tik žemėlapio pozicija ir pozicijos bendrinimas. Android 11 ir senesnėje versijoje sustoja ir Bluetooth paieška, nes būtent nuo šio leidimo ji priklauso — be to, kad paieška ką nors grąžintų, sistemoje turi būti įjungtos **Vietos paslaugos**.

### Pranešimų leidimas

Pranešimai jus įspėja apie:
- Gaunamas žinutes iš kanalų ir tiesiogines žinutes
- Naujus mazgus, prisijungiančius prie mesh tinklo
- Žemą baterijos lygį nuotoliniame mazge

Pranešimų nuostatas vėliau galima smulkiai sureguliuoti Android sistemos nustatymuose — programa sukuria atskirą pranešimų kanalą kiekvienai kategorijai (ir keletą vidinių, pavyzdžiui, fono tarnybai), todėl galite juos įjungti ar nutildyti atskirai.

### Kritinių įspėjimų leidimas

Kritiniai įspėjimai yra aukšto prioriteto pranešimai, kurie pralaužia režimą Netrukdyti — skirti skubiems mesh įspėjimams ir pilnoms žinutėms.

Šis žingsnis nėra vykdymo metu rodomas leidimo klausimas. Nėra suteikimo ar atsisakymo dialogo: mygtukas atveria Android sistemos nustatymų puslapį programos kanalui **Įspėjimo pranešimai**, kur patys įjungiate pralaužimo elgseną. Palieskite **Konfigūruoti kritinius įspėjimus**, kad atvertumėte tą puslapį, arba **Praleisti**, kad pereitumėte toliau — tą patį puslapį vėliau galite pasiekti per Android pranešimų nustatymus MT_SW. Šis žingsnis rodomas tik tada, kai ankstesniame ekrane suteikėte pranešimus; jei juos praleidžiate ar atsisakote, paruošimas tuo ir baigiasi.

### Leidimų peržiūra vėliau

Skiltis **Leidimai** programos **Nustatymai** apibendrina, kokia kiekvieno vykdymo metu prašomo leidimo būklė. Android 12 ir naujesnėje versijoje ji išvardija penkis: **Leidimas įrenginiams netoliese** (Bluetooth), **Vietos leidimas**, **Programos pranešimai**, **Kameros leidimas** (kanalų, kontaktų ir prisijungimo kodų QR nuskaitymui) ir **Vietinio tinklo leidimas** (mazgų paieškai ir pasiekimui jūsų Wi-Fi tinkle). Aparatinėje įrangoje be Bluetooth LE eilutė **Leidimas įrenginiams netoliese** praleidžiama. Android 11 ir senesnėje versijoje viena eilutė **Vietos leidimas** apima ir Bluetooth, ir vietą, todėl jų yra keturios. Paskutiniai du paruošimo metu niekada neprašomi — tik tada, kai funkcija juos pirmą kartą reikalauja.

Skiltis rodo *Visi leidimai suteikti*, kai suteikti visi leidimai, *Nieko nereikia jūsų dėmesio*, kai kai kurie niekada nebuvo prašyti, ir nurodo skaičių, kai kuris nors atsisakytas — tada ji pati išsiskleidžia. Eilutę bet kada galite išskleisti arba suskleisti paliesdami ją:

| Būsena | Ką daro eilutės palietimas |
|---|---|
| **Suteikta** | Atveria sistemos puslapį, kad galėtumėte peržiūrėti ar atšaukti |
| **Dar neprašyta** | Prašo jo |
| **Atsisakyta — palieskite, kad leistumėte** | Paaiškina, kam reikalingas leidimas, ir paklausia dar kartą, jei sutinkate |
| **Užblokuota — palieskite, kad atvertumėte sistemos nustatymus** | Android neberodo savo dialogo, todėl atveriamas puslapis, kuriame galite jį vėl įjungti |
| **Šioje Android versijoje nereikalinga** | Nieko — leidimo jūsų įrenginyje nėra |
| **Tik apytikslė** | Rodoma vietos eilutėje, kol įjungtas pozicijos bendrinimas, o Android suteikia tik apytikslę vietą. Bendrinimui reikia tikslios vietos |

Tai svarbiausia pranešimams. Jei paruošimo metu juos atsisakėte, ši eilutė yra kelias atgal: Android nebeberodo dialogo, kai tvirtai atsisakėte (antras atsisakymas), ir tada ši eilutė persijungia į **Užblokuota** ir nukreipia į sistemos nustatymų puslapį. Pranešimų klausimas egzistuoja tik Android 13 ir naujesnėse versijose — senesnėse versijose pranešimai pagal numatymą įjungti ir valdomi Android nustatymais.

## Po paruošimo

Suteikus leidimus, programa atveria pagrindinę sąsają. Pirmas veiksmas turėtų būti prisijungimas prie mesh mazgo — išsamias instrukcijas žr. [Ryšiai](connections). Mazgas, kuriam dar nenustatytas LoRa regionas, pirmą kartą prisijungus atveria vedamąjį paruošimą — žr. [Po pirmo prisijungimo](connections#po-pirmo-prisijungimo).

> 💡 **Patarimas:** jei paruošimo metu praleidote kai kuriuos leidimus, programoje atverkite skiltį **Leidimai** programos **Nustatymai**. Ten išvardytas kiekvienas vykdymo metu prašomas leidimas su dabartine būkle ir keliu atgal — įskaitant pranešimus, dėl kurių sistema pati daugiau neklaus.

Funkcijos klausia ir kontekste. Skirtuke **Prisijungti** kortelė virš įrenginių sąrašo paaiškina, kam reikalingas Bluetooth leidimas, ir siūlo **Suteikti leidimą**; kai Android nebeklausia, šis mygtukas tampa **Atverti nustatymus**.

## Google TV

> Televizoriaus versijos kol kas neleidžiame.

Programa įdiegiama Google TV ir veikia tik su nuotolinio valdymo pultu. Paruošimas baigiasi po Bluetooth žingsnio. Fokusas rodomas žiedu, o mazgų ir kontaktų sąrašai atsiveria pirmoje eilutėje; **Atgal** iš ekrano turinio perkelia į aktyvų skirtuką, o antras **Atgal** grąžina į pradžią. Žemėlapyje **Pasirinkti** pradeda slinkti nuotolinio valdymo rodyklėmis, dar kartą **Pasirinkti** priartina, palaikymas nutolina, o **Atgal** išeina. Skiltyje **Kanalai** prie kiekvieno kanalo yra **Perkelti aukštyn**, **Perkelti žemyn** ir **Ištrinti**.

Pirmą kartą su mesh tinklais? Svetainės meshtastic.org [pradžios vadovas](https://meshtastic.org/docs/getting-started) aprašo aparatinės įrangos pasirinkimą, pradinę mazgo konfigūraciją ir pirmą mesh tinklo sąranką.

## Susijusios temos

- [Ryšiai](connections) — susiekite pirmą mazgą
- [Žinutės ir kanalai](messages-and-channels) — išsiųskite pirmą žinutę
- [Mazgai](nodes) — pamatykite, kas dar yra jūsų mesh tinkle
- [Žemėlapis ir taškai](map-and-waypoints) — žiūrėkite mazgų pozicijas
- [Nustatymai — Įrenginys ir naudotojas](settings-radio-user) — sukonfigūruokite savo mazgą ir naudotojo profilį
