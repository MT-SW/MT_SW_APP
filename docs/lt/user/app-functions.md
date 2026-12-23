---
title: Programos funkcijos
parent: Naudotojo vadovas
nav_order: 19
last_updated: 2026-10-21
description: Expose mesh capabilities to the Android system and on-device AI assistants such as Gemini, so they can run mesh workflows without opening the app.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Programos funkcijos

App Functions (programos funkcijos) atveria MT_SW galimybes Android sistemai ir įrenginyje veikiantiems DI asistentams (pvz., Gemini) per Android App Functions API. Įjungus jas, asistentas gali jums rasti ir paleisti mesh darbo eigas – pavyzdžiui, išsiųsti žinutę arba patikrinti jūsų mesh būseną – be to, kad atidarytumėte programą. App Functions galima naudoti **tik Android versijose su Google (Google variantas)**.

> ℹ️ **Pastaba:** Tai nesusiję su programos viduje esančiu asistentu **Chirpy**. App Functions leidžia *sistemos* DI asistentui veikti su jūsų mesh tinklu; Chirpy yra pokalbių asistentas pačioje MT_SW programoje.

## Programos funkcijų įjungimas

Programos funkcijomis valdykite per **Nustatymai → Sistemos DI**. Ekrane yra:

- Bendras jungiklis su užrašu **„Leisti DI prieigą“**, su antraštine eilute *„Leisti sistemos DI asistentams (pvz., Gemini) rasti ir naudoti mesh funkcijas“*. Kai jis išjungtas, sistemai nieko neatveriama.
- Atskiras jungiklis kiekvienai funkcijai, kad galėtumėte atverti tik tas galimybes, kurių norite.

> ⚠️ **Svarbu:** App Functions įjungtos iš karto. Google variante bendras jungiklis ir kiekviena funkcija, įskaitant **Siųsti žinutę**, įjungiamos iš karto – todėl asistentas gali skaityti jūsų mesh duomenis ir siųsti žinutes į jūsų mesh tinklą, kol neišjungsite **Leisti DI prieigą**.

Funkcijos suskirstytos į skyrių **Rašymo funkcijos** (funkcijos, kurios ką nors pakeičia arba siunčia duomenis į jūsų mesh tinklą) ir skyrių **Skaitymo funkcijos** (funkcijos, kurios tik grąžina informaciją).

![Programos funkcijų ekranas su bendru ir atskirų funkcijų jungikliais](../../assets/screenshots/app-functions_settings.png)

Ekrane parodyta, kad **Siųsti žinutę** ir **Gauti naujausias žinutes** išjungtos, kad būtų aiškiau matyti valdymą kiekvienai funkcijai; švieži įdiegimai rodo visus jungiklius įjungtus.

### Rašymo funkcijos

| Funkcija | Ką daro |
|----------|---------|
| **Siųsti žinutę** | Išsiunčia tekstinę žinutę kontaktui (tiesioginė žinutė) arba kanalui. Atsisako tekstų, didesnių nei 228 baitai, ir siunčia ne daugiau kaip penkias žinutes per minutę, todėl asistento parašytos žinutės turi būti trumpos. |

### Skaitymo funkcijos

| Funkcija | Ką grąžina |
|----------|------------|
| **Gauti mesh būseną** | Ar esate prisijungę prie mazgo ir kiek mazgų prisijungę. |
| **Gauti mazgų sąrašą** | Jūsų mesh tinklo mazgų sąrašą. |
| **Gauti kanalo informaciją** | Informaciją apie jūsų kanalus. |
| **Gauti įrenginio būseną** | Prijungto mazgo būseną. |
| **Gauti mazgo duomenis** | Išsamią informaciją apie konkretų mazgą. |
| **Gauti mesh metrikas** | Telemetriją ir metrikas iš jūsų mesh tinklo. |
| **Gauti naujausias žinutes** | Naujausias žinutes iš jūsų pokalbių. |
| **Gauti neskaitytų žinučių santrauką** | Neskaitytų žinučių santrauką. |

## Privatumas

> 🔒 **Privatumas:** Funkcija **Siųsti žinutę** leidžia asistentui siųsti žinutes į jūsų mesh tinklą jūsų vardu, o skaitymo funkcijos jam atskleidžia mazgų, žinučių ir metrikų duomenis. Kadangi visos jos įjungiamos iš karto, čia svarbiau yra tai, ką išjungti, o ne tai, ką įjungti. Kiekviena funkcija turi savo jungiklį, o **Leisti DI prieigą** išjungia visas iš karto.

## Susijusios temos

- [Žinutės ir kanalai](messages-and-channels) – tiesioginis žinučių siuntimas programoje
- [Mazgai](nodes) – mazgų sąrašas, iš kurio semiasi skaitymo funkcijos
- [Mazgų metrikos](node-metrics) – telemetrija, į kurią remiasi Gauti mesh metrikas
