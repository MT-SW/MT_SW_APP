---
title: Mazgo rodikliai
parent: Naudotojo vadovas
nav_order: 5
last_updated: 2026-12-26
description: Telemetry dashboards for each mesh node — device health, environment sensors, air quality, signal quality, power, traceroute, and position history.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Mazgo rodikliai

Mazgo informacijos ekrane pateikiama išsami kiekvieno jūsų mesh tinklo mazgo telemetrija ir rodikliai.

## Rodiklių peržiūra

1. Eikite į **Mazgai**.
2. Palieskite mazgą, kurį norite patikrinti.
3. Slinkite iki skilties **Telemetrija** ir raskite norimą kategoriją — **Signalo kokybė**, **Įrenginio rodikliai**, **Aplinkos rodikliai**, **Oro kokybės rodikliai**, **Galios rodikliai**, **Pozicija** ir kitas.
4. Palieskite eilutės atnaujinimo mygtuką, kad paprašytumėte mazgo naujo rodmens. Šalia esantis diagramos mygtukas atveria tos kategorijos istoriją ir pasirodo, kai mazgas pranešė tokio tipo telemetriją.

![Mazgo informacija — vietinis įrenginys](../../assets/screenshots/nodes_detail_local.png)

Eilutė **Pozicija** išsiskleidžia ir rodo vietos duomenis mazgams, kurie bendrina GPS:

![Pozicijos turinys eilutėje](../../assets/screenshots/nodes_position.png)

> ℹ️ **Pastaba:** rodikliai prieinami tik tada, kai nuotolinis mazgas juos pranešė. Rodikliai atsinaujina pagal kiekvieno mazgo telemetrijos nustatytus intervalus.

## Įrenginio rodikliai

Pagrindinė kiekvieno mazgo pranešama veikimo informacija:

| Rodiklis | Aprašymas |
|--------|-------------|
| Baterijos lygis | Dabartinis baterijos procentas |
| Įtampa | Baterijos įtampos rodmuo |
| ChUtil | Vietinio eterio laiko dalis, kuri naudojama |
| AirUtil | Paskutinės valandos dalis, kurią šis mazgas praleido perduodamas |
| Veikimo laikas | Laikas nuo paskutinio paleidimo iš naujo |

Įrenginio rodikliai mazgo informacijos ekrane kortelių neturi. Naudokite diagramos mygtuką jų eilutėje, kad atvertumėte Įrenginio rodiklių ekraną, kur baterijos lygis, įtampa, ChUtil ir AirUtil pavaizduoti laike, o kiekvienas rodmuo — įskaitant veikimo laiką — išvardytas su laiko žyma po jais. Ekrano viršuje pasirinkite laiko intervalą, o programos juostoje esančia įrašymo piktograma matomą istoriją eksportuokite kaip CSV.

Telemetrijos grafikai, sąrašai ir eksportai apima naujausius 10 000 rodmenų, kuriuos paketų žurnalas saugo mazgui. Daugiau nei tiek – **All** (Visi) apie tai praneša po laiko intervalais.

> 💡 **Patarimas:** kur kategorija rodo korteles (Environment, Air Quality ir Power), palaikykite kortelę, kad nukopijuotumėte jos reikšmę į iškarpinę. Grafiko ekrane spauskite dviem pirštais, kad priartintumėte laiko ašį. Linijos pertrauka reiškia, kad mazgas tylėjo ilgiau nei įprastai, o taškas – rodmuo, kurio abiejose pusėse yra pertrauka.

## Aplinkos rodikliai

Aplinkos jutiklių duomenys (reikia suderinamos aparatinės įrangos):

| Rodiklis | Jutiklių pavyzdžiai |
|--------|-----------------|
| Temperatūra | BME280, BME680, SHT31 |
| Drėgmė | BME280, BME680, SHT31 |
| Atmosferos slėgis | BME280, BMP280 |
| Dujų varža | BME680 |
| IAQ (oro kokybė) | BME680 |

Aplinkos matavimai braižomi laike, po vieną grafiką kiekvienam vienetui, vienas ant kito: temperatūra, drėgmė, slėgis ir kiekvienas kitas mazgo pateikiamas rodmuo gauna savo grafiką su vienetu Y ašyje. Drėgmė ir dirvos drėgnis eina nuo 0 iki 100%. Vienetas be duomenų grafiko neturi. Dujų varža matuojama kΩ ir išjungta, kol mazgas pateikia IAQ, kuris skaičiuojamas iš jos. Norėdami ją rodyti, paspauskite jos žymę.

BME680 **IAQ (oro kokybės patalpose)** indeksas yra viena 0–500+ vertė, apskaičiuota pagal dujų varžą, rodoma septynių juostų skalėje. Kiekviena juosta turi spalvą ir etiketę:

| IAQ | Etiketė |
|-----|-------|
| 0–50 | Puikus |
| 51–100 | Geras |
| 101–150 | Šiek tiek užterštas |
| 151–200 | Vidutiniškai užterštas |
| 201–250 | Stipriai užterštas |
| 251–350 | Labai stipriai užterštas |
| 351 ir daugiau | Ypač stipriai užterštas |

IAQ grafike šios juostos užtamsintos už linijos.

Mazgo informacijos ekrane **IAQ** plytelė pirmauja tarp aplinkos rodmenų. Ji rodo vertę su juostos etikete, pavyzdžiui, **120 (Šiek tiek užterštas)**, juostos spalva, o gradiento juosta parodo, kur vertė patenka skalėje. Palieskite ją, kad atvertumėte legendą.

![IAQ legenda su septyniomis juostomis ir jų spalvomis](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Patarimas:** aplinkos rodikliams reikia nuotoliniam mazgui prijungto jutiklio. Ne visi mazgai pateikia aplinkos duomenis. Pilną palaikomų jutiklių sąrašą žr. [Telemetrija ir jutikliai](telemetry-and-sensors).

## Oro kokybės rodikliai

Oro kokybė yra atskiras rodiklių rodinys mazgams, turintiems kietųjų dalelių, dujų indekso ar CO₂ jutiklį. Jis **atskiras nuo BME680 IAQ rodmens**, išvardyto Aplinkos rodikliuose — IAQ yra viena iš dujų varžos išvesta indeksas, o Oro kokybės rodinys braižo kietąsias daleles, LOJ, NOx ir CO₂ matavimus.

Pirmiausia rodomi indeksai, po jų CO₂, o tada neapdoroti kietųjų dalelių rodmenys: AQI, LOJ indeksas, NOx indeksas, CO₂, PM2.5, PM1.0, PM10.

| Rodiklis | Vienetas | Aprašymas |
|--------|------|-------------|
| AQI | EPA indeksas | EPA **NowCast** AQI, apskaičiuotas pagal mazgo neseniai užfiksuotą PM2.5 istoriją, su spalva pažymėta rimtumo etikete ir gradiento juosta. Rodmenys vidurkinami pagal valandą, kaip daro EPA, o AQI rodomas, kai paskutinėse 3 valandose yra rodmuo bent 2 valandoms |
| LOJ indeksas | 1–500 | Sensirion LOJ indeksas (SGP40, SGP41, SEN5x): **Normalus** iki 100, **Vidutinis** iki 250, **Aukštas** iki 400, o daugiau — **Labai aukštas**, su gradiento juosta |
| NOx indeksas | 1–500 | Sensirion NOx indeksas (SGP41, SEN5x): **Normalus** iki 20, **Vidutinis** iki 150, **Aukštas** iki 300, o daugiau — **Labai aukštas**, su gradiento juosta |
| CO₂ | ppm | Anglies dvideginio koncentracija |
| PM2.5 | µg/m³ | Kietosios dalelės iki 2,5 mikrono |
| PM1.0 | µg/m³ | Kietosios dalelės iki 1,0 mikrono |
| PM10 | µg/m³ | Kietosios dalelės iki 10 mikronų |
| CO₂ temperatūra | °C / °F | CO₂ jutiklio pačio pranešama temperatūra (pvz., SCD4x) |
| CO₂ drėgmė | % | CO₂ jutiklio pranešama santykinė drėgmė |

CO₂ rodmenys nuspalvinti pagal pavojingumą, kad oro kokybę būtų galima įvertinti iš karto. Tamsus režimas naudoja šviesesnius tų pačių spalvų atspalvius:

| Juosta | CO₂ intervalas (ppm) | Spalva |
|------|-----------------|-------|
| Geras | < 1000 | Žalia |
| Sunkus oras | < 2000 | Gintarinė |
| Prastas | < 5000 | Oranžinė |
| Nesaugus | < 30000 | Raudona |
| Evakuotis | ≥ 30000 | Tamsiai raudona |

![Oro kokybės rodmenys su CO₂ rimtumu, nuspalvintu pagal spalvas](../../assets/screenshots/node-metrics_air_quality.png)

Eilutė **Oro kokybės rodikliai** visada rodoma mazgo informacijos ekrane; jos diagramos mygtukas pasirodo, kai mazgas pranešė oro kokybės telemetriją. Iš Oro kokybės rodinio galite:

- Pasirinkti diagramų **laiko intervalą**. Kietųjų dalelių rodmenys dalijasi viena ašimi, mastelis parenkamas taip, kad nuliniai rodmenys liktų matomi, o CO₂ turi savo ašį dešinėje, todėl jos nesuplokština kitų.
- Filtruokite **rodiklių žymėmis** — rodomi tik tie rodikliai, kuriems yra duomenų. Kai žurnale yra AQI, grafikas prasideda nuo indeksų ir CO₂, o dalelių rodmenys nerodomi grafike ir AQI turinčių įrašų žurnale. Kai grafike rodomi tik AQI, VOC, NOx ar CO₂, jų pavojingumo juostos užtamsina foną. Žymė, kurią įjungiate ar išjungiate, išlieka tokia kitą kartą atidarius rodinį; Environment grafiko legendos žymės veikia taip pat.
- Palieskite plytelę **AQI**, **LOJ indeksas** ar **NOx indeksas** mazgo informacijos ekrane, kad atvertumėte jos legendą.
- **Atnaujinti / paprašyti** naujausios oro kokybės telemetrijos.
- **Eksportuoti į CSV**, kad analizuotumėte skaičiuoklėje.

Palaikomą oro kokybės aparatinę įrangą žr. [Telemetrija ir jutikliai](telemetry-and-sensors).

## Signalo kokybė

Radijo signalo kokybės informacija:

| Rodiklis | Aprašymas |
|--------|-------------|
| SNR | Signalo ir triukšmo santykis (kuo didesnis, tuo geriau) |
| RSSI | Gauto signalo stiprumo indikatorius (kuo arčiau 0, tuo geriau) |
| Triukšmo lygis | Vietinis foninis RF triukšmas dBm (kuo neigiamesnis, tuo tyliau) |

### Signalo kokybės nuoroda

Signalo kokybė įvertinama pagal **SNR, palyginus su aktyvaus LoRa modemo profilio demoduliavimo riba**, o ne pagal fiksuotas ribas — tas pats SNR skirtinguose profiliuose reiškia skirtingus dalykus (pavyzdžiui, −16 dB Long Fast profilyje įvertinamas kaip Geras, o Short Fast — kaip Nėra). Kai yra ir RSSI, ir triukšmo lygio rodmuo, programa taip pat įvertina jų skirtumą pagal profilio ribą ir naudoja blogesnį įvertinimą. Kitu atveju RSSI yra tik rodmuo. Lentelėje *riba* yra profilio SNR riba.

| Kokybė | Kriterijai |
|---------|----------|
| Geras | SNR didesnis nei profilio riba |
| Patenkinamas | mažiau nei 5,5 dB žemiau ribos |
| Blogas | nuo 5,5 dB iki 7,5 dB žemiau ribos |
| Nėra | daugiau nei 7,5 dB žemiau ribos |

Visą paaiškinimą žr. [Signalo matuoklio veikimas](signal-meter).

Prijungto mazgo vietinė statistika taip pat rodoma Signal Quality, jei yra. Šiuose žurnaluose yra triukšmo lygis, srauto skaitikliai, retransliavimo skaitikliai, prisijungusių mazgų skaičius ir veikimo laikas. Triukšmo lygio grafike punktyrinė linija prie −85 dBm padeda nustatyti užimtą RF aplinką. Ten, kur braižomas SNR, pažymėtose linijose matyti, kur jūsų LoRa nustatymui prasideda Good, Fair ir Bad įvertinimai.

- **Paprašyti** — paprašyti prijungto mazgo naujos vietinės statistikos telemetrijos ataskaitos
- **Išvalyti** — pašalinti to mazgo vietinės statistikos žurnalus
- **Įrašyti** — eksportuoti matomą vietinės statistikos istoriją kaip CSV

## Galios rodikliai

Galios valdymo telemetrija (reikia INA jutiklio ar suderinamos aparatinės įrangos):

| Rodiklis | Aprašymas |
|--------|-------------|
| Įtampa | Kiekvieno kanalo įtampos rodmuo |
| Srovė | Kiekvieno kanalo sunaudojama srovė miliamperais |

Mazgo informacijos ekrane rodoma kortelė kiekvienam kanalui, kuris pranešė duomenis, iki aštuonių, pavadinimu, kurį suteikėte kanalui, arba **Kanalas** *N*. Kanalas, pranešęs tik įtampą ar tik srovę, rodo tik tą rodmenį. Diagramos mygtukas eilutėje **Galios rodikliai** atveria diagramų ekraną. Jame išvardytas žymos kiekvienam kanalui, pranešusiam duomenis, iki aštuonių, ir braižomas pasirinktas. Naudokite žymų apačioje esantį etikečių lauką, kad kanalui suteiktumėte savo pavadinimą, pavyzdžiui, Saulė ar Baterija. Programa iš įtampos ir srovės vatų neskaičiuoja.

## Maršruto sekimas

Maršruto sekimas parodo kelią, kuriuo žinutė keliauja per mesh tinklą:

1. Mazgo informacijos ekrano skiltyje **Telemetrija** palieskite eilutės **Maršruto sekimas** atnaujinimo mygtuką. Savo mazgo maršruto sekti negalima. Programa siunčia daugiausia vieną maršruto sekimą kas 10 sekundžių bet kuriam mazgui, o mazgų sąrašo meniu, palietus ir laikant, **Maršruto sekimas** naudoja tą patį atšilimo laiką.
2. Programa siunčia maršruto sekimo užklausą tiksliniam mazgui. Užklausa istorijoje rodo **Laukiama atsakymo**, kol nusistovi.
3. Rezultatuose rodomas kiekvienas šuolis su savo SNR.

Maršruto sekimo mygtuko žiedas rodo sekundes iki kitos leidžiamos užklausos, o mazgų sąrašo **Maršruto sekimas** rodo **Maršruto sekimas po** *N* **s** per tą patį laukimą.

### Maršruto sekimo rezultatų skaitymas

Maršruto sekimas yra gražinimo kelionė, todėl kiekviename išsaugotame rezultate yra šuolių skaičius kiekviena kryptimi, **Pirmyn šuoliai** ir **Atgal šuoliai**, ir **Gražinimo laikas** sekundėmis. Rezultatas, pažymėtas **Tiesioginis**, pasiekė tikslą be tarpinio mazgo. Palieskite rezultatą, kad perskaitytumėte maršrutą, sekamą link paskirties, ir maršrutą, sekamą atgal iki jūsų, su kiekvieno šuolio SNR. Šiame rodinyje yra **Rodyti žemėlapyje**, kuris nubraižo tą patį kelią: maršrutas link paskirties nubrėžiamas ištisine linija, o maršrutas atgal iki jūsų — brūkšnine, jei pradžios ir paskirties mazgai abu bendrino poziciją.

Tarpinis mazgas, kuris maršrute neįrašė savęs, rodomas kaip **Nežinomas šuolis**, o tarpinis mazgas, apie kurį jūsų mazgas neturi įrašo, rodomas kaip jo mazgo ID, pavyzdžiui, `!a1b2c3d4`. Šuolis, kurio mazgas paskutinį kartą girdėtas per MQTT, pažymimas `(MQTT)`.

Istorijoje taip pat išsaugomi maršrutų sekimai, kurių ši programa neužsakė:

- **Stebėta** pažymi šio mazgo atsakymą į užklausą, pateiktą kitur, pavyzdžiui, pradėtą iš jūsų mazgo ekrano. Jame yra šuolių skaičiai, bet nėra gražinimo laiko, o taškai diagramoje rodomi kaip tuščiaviduriai žiedai.
- **Sekė** *mazgas* pažymi maršrutą, kurį tas mazgas nusekė iki jūsų. Rodomas gaunamasis maršrutas su kiekvieno šuolio SNR, bet nėra grįžtamojo maršruto, gražinimo laiko ir žemėlapio, ir jis nerodomas diagramoje.

Rezultatas, pažymėtas **Nėra atsakymo**, reiškia, kad tikslas neatsakė per dvi minutes arba mesh tinklas pranešė, kad užklausos nepavyko pristatyti. Tikslinis mazgas gali būti už ryšio ribų, miegantis ar sukonfigūruotas neatsakyti. Palaukite, kol pasibaigs 10 sekundžių atšilimas, ir bandykite dar kartą; jei vis nepavyksta, pirmiausia išsiųskite tiesioginę žinutę, kad patikrintumėte, ar mazgas apskritai pasiekiamas.

Rezultatas, pažymėtas **Užklausų riba**, reiškia, kad jūsų mazgas atsisakė užklausos, nes siunčia vieną maršruto sekimą kas 10 sekundžių. Palaukite atšilimo ir bandykite dar kartą.

## Pozicijos žurnalas

Diagramos mygtukas eilutėje **Pozicija** atveria mazgo pozicijos istoriją: jo trajektoriją žemėlapyje ir kiekvieno pozicijos pranešimo sąrašą su platuma, ilguma, matomais palydovais, aukščiu, greičiu, kryptimi ir laiko žyma. Programos juostoje galite:

- **Eksportuoti GPX**, kad trajektoriją išsaugotumėte kaip GPX failą. Pranešimai be GPS nustatymo praleidžiami.
- Išsaugoti sąrašą kaip CSV.
- **Išvalyti** įrašytą trajektoriją po patvirtinimo. To neįmanoma atšaukti.
- Paprašyti nuotolinio mazgo naujos pozicijos.

## Kaimynų informacija

Rodo, kuriuos mazgus konkretus mazgas gali tiesiogiai girdėti — naudinga suprasti mesh topologiją. Eilutė **Kaimynų informacija** atsiranda, kai to mazgo kaimynų sąrašas pasiekė programą, arba kol modulis įjungtas jūsų prijungtam mazgui. Jos žurnale braižomas kiekvieno pranešimo kaimynų skaičius ir vidutinis SNR, o taip pat išvardijamas kiekvienas pranešimas ir kiekviena užklausa, į kurią neatsakyta. Modulio įjungimą žr. [Vietinio mesh tinklo atradimas](discovery#kaimynų-informacija).

## Pagrindinio kompiuterio rodikliai

Mazgai, veikiantys su MT_SW Linux sistemoje, pavyzdžiui Raspberry Pi, praneša apie pačios sistemos būklę – laisvą atmintį, laisvą diskų vietą, vienos, penkių ir penkiolikos minučių vidutinę apkrovą ir kiek laiko sistema veikia. Apkrovos juosta pilna esant 1,00 apkrovai. Eilutė **Host Metrics** visada rodoma sąraše; jos grafiko mygtukas atsiranda, kai mazgas tokius duomenis pateikia.

## PAX rodikliai

Mazgas, veikiantis su PAX skaitiklio moduliu, praneša, kiek Wi-Fi ir Bluetooth įrenginių matė netoliese, kaip minios dydžio įvertinimą, ir braižo abu skaičius kartu su jų suma. Eilutė **PAX rodikliai** visada rodoma; jos diagramos mygtukas atsiranda, kai mazgas juos pranešė. Skaičiai — tai įrenginių, o ne žmonių skaičius.

## Susijusios temos

- [Mazgai](nodes) — mazgų sąrašas, filtravimas ir rūšiavimas
- [Telemetrija ir jutikliai](telemetry-and-sensors) — palaikomi jutikliai ir konfigūravimas
- [Signalo matuoklis](signal-meter) — kaip signalo kokybė apskaičiuojama iš SNR ir RSSI
- [Vietinio mesh tinklo atradimas](discovery) — maršruto sekimo detalės ir kaimynų informacija
- [Vienetai ir vietovė](units-and-locale) — temperatūros, atstumo ir greičio rodymo formatai
