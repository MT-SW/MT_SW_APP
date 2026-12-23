---
title: Telemetrija ir jutikliai
parent: Naudotojo vadovas
nav_order: 9
last_updated: 2026-11-15
description: Sensor data on the mesh — supported environment, air quality, and power sensors, plus configuration and viewing guides.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetrija ir jutikliai

mesh mazgai gali rinkti ir bendrinti jutiklių duomenis per mesh tinklą. Telemetrija leidžia mazgams su jutikliais transliuoti aplinkos, energijos ir įrenginio būklės informaciją, kuri matoma mazgo informacijos ekrane ir kaupiama laike.

## Įrenginio telemetrija

Visi mesh mazgai pateikia pagrindinę įrenginio telemetriją:

| Rodiklis | Aprašymas | Įprastas intervalas |
|--------|-------------|---------------|
| Baterijos lygis | Įkrovos procentas | 0–100% |
| Įtampa | Baterijos įtampa | 3,0–4,2 V (LiPo) |
| ChUtil | % vietinio eterio laiko, kuris naudojamas | 0–100% |
| AirUtil | % paskutinės valandos, kurią šis mazgas praleido perduodamas | 0–100% |
| Veikimo laikas | Sekundės nuo paskutinio paleidimo | Kinta |

## Aplinkos jutikliai

Palaikomi aplinkos jutikliai:

### Temperatūra ir drėgmė

| Jutiklis | Temperatūra | Drėgmė | Slėgis | Pastabos |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Rekomenduojamas viskas viename |
| BME680 | ✓ | ✓ | ✓ | Prideda dujų varžą / IAQ |
| SHT31 | ✓ | ✓ | — | Didelis tikslumas |
| MCP9808 | ✓ | — | — | Tiksli temperatūra |
| LPS22 | — | — | ✓ | Tik slėgis |

### Oro kokybė

| Jutiklis | Rodiklis | Pastabos |
|--------|--------|-------|
| BME680 | Dujų varža / IAQ | Lakieji organiniai junginiai |
| PMSA003I | PM1.0, PM2.5, PM10 | Žr. [Oro kokybės rodikliai](#oro-kokybės-rodikliai) |
| SEN55 | PM, LOJ, NOx, temperatūra, drėgmė | Daugiajutiklis. Jo LOJ ir NOx indeksai rodomi kaip kortelės ir diagramų serijos |
| SEN6x | PM, CO₂, temperatūra, drėgmė | Jo būsenos registras visada eksportuojamas; kai praneša gedimą (ventiliatorius, RH&T, dujos, CO₂, HCHO ar PM), gedimų pavadinimai rodomi kaip Jutiklio būsenos kortelė ir kiekviename Oro kokybės žurnalo įraše |

### Dirva

| Rodiklis | Vienetas | Pastabos |
|--------|------|-------|
| Dirvos temperatūra | °C / °F | Pranešama kartu su dirvos drėgme dirvos zondais |
| Dirvos drėgmė | % | Tūrinis vandens kiekis |

Abu rodomi kaip informacijos kortelės mazgo informacijos ekrane, šalia kitų aplinkos rodmenų.

Dirvos zondo ir vandens kokybės zondo cheminiai rodikliai (pH, laidumas, druskingumas, NPK, ištirpęs deguonis, ORP, drumstumas, nitratas, amonis, deguonies paklausa, saulės spinduliuotė) rodomi kaip **Dirva ir vanduo** informacijos kortelių eilutė mazgo informacijos ekrane, kai mazgas pateikia bent vieną iš jų, ir įtraukiami į mazgų duomenų bazės eksportą. Diagramos ar žurnalo ekrano jai nėra, o eilutė neturi užklausos mygtuko.

### Šviesa ir UV

| Jutiklis | Rodiklis |
|--------|--------|
| OPT3001 | Aplinkos šviesa (liuksai) |
| VEML7700 | Aplinkos šviesa (liuksai) |
| LTR390 | UV indeksas |

### Orai ir kiti rodmenys

| Rodiklis | Vienetas | Kur rodoma |
|--------|------|------------------|
| Vėjo greitis | km/h arba mph | Kortelė ir diagrama. Jutikliai pateikia metrus per sekundę; programa konvertuoja pagal jūsų vienetų nustatymą, o diagrama naudoja tą patį vienetą kaip kortelė |
| Vėjo kryptis, gūsis ir rimtis | laipsniai, km/h arba mph | Išvardyta su kiekvienu rodmeniu Aplinkos rodiklių ekrane; diagramoje nebraižoma |
| Krituliai, paskutinė valanda ir paskutinės 24 valandos | mm arba in | Išvardyta su kiekvienu rodmeniu Aplinkos rodiklių ekrane; diagramoje nebraižoma |
| Perkūnija, smūgiai per paskutinę valandą ir audros atstumas | skaičius, km arba mi | Kortelė ir išvardyta su kiekvienu rodmeniu Aplinkos rodiklių ekrane; diagramoje nebraižoma. Iš AS3935 detektoriaus. Audros atstumas visada km arba mi, nes detektorius išskiria tik visus kilometrus |
| Spinduliuotė | µR/h | Kortelė ir diagrama |
| Svoris | kg arba lb | Tik kortelė — apkrovos davikliai, pavyzdžiui, bitininkystės svarstyklės |
| Atstumas | mm arba in | Tik kortelė — vandens lygis, iš atstumo jutiklio |
| Rasos taškas | °C arba °F | Tik kortelė — apskaičiuojamas iš temperatūros ir drėgmės |
| 1-Wire temperatūra | °C arba °F | Kortelė ir diagrama, iki aštuonių DS18B20 tipo zondų |
| ADC įtampa | V | Kortelė ir diagrama, iki aštuonių neapdorotų analoginių kanalų |

## Galios rodikliai

Mazgai su INA serijos galios jutikliais gali pranešti:

| Rodiklis | Aprašymas |
|--------|-------------|
| Įtampa | Kiekvieno kanalo įtampos rodmuo |
| Srovė | Kiekvieno kanalo sunaudojama srovė, mA |

Mazgo informacijos ekrane rodomos tik skaitomos kortelės kiekvienam kanalui, kuris pranešė duomenis, iki aštuonių. Diagramos mygtukas eilutėje **Galios rodikliai** atveria diagramų ekraną, kuriame išvardytas žymas kiekvienam kanalui, pranešusiam duomenis — iki aštuonių — ir braižomas pasirinktas. Kanalą čia pervadinkite, žymų apačioje esančiame etikečių lauke, į kažką panašaus į Saulė ar Baterija. Atskiro vatų rodmens nėra; programa braižo įtampą ir srovę ir pagal jas galios neskaičiuoja.

Naudinga stebėti saulės įkrovimą ar baterijos būklę nuotoliniuose mazguose.

## Telemetrijos konfigūravimas

1. Eikite į **Nustatymai → Modulių konfigūracija → Telemetrija**.
2. Kiekviena rodiklių grupė turi savo įjungimo jungiklį ir savo intervalą:
   - **Įrenginio rodikliai** — baterija, įtampa, veikimo laikas, ChUtil ir AirUtil. Jo jungiklis, **Transliuoti įrenginio rodiklius**, rodomas tik programinėje įrangoje 2.7.13 ir naujesnėje. Išjungus, mazgas nebetransliuoja šių rodiklių mesh tinklui, bet vis tiek siunčia juos prijungtai programai; senesnėje programinėje įrangoje galite keisti intervalą, bet negalite sustabdyti transliacijos
   - **Aplinkos rodikliai** — temperatūra, drėgmė, slėgis ir kiti jutiklių rodmenys
   - **Oro kokybės rodikliai** — kietųjų dalelių ir CO₂ rodmenys
   - **Galios rodikliai** — kiekvieno kanalo įtampos ir srovės rodmenys

   Aplinkos grupėje yra papildomas jungiklis **Rodyti įrenginio ekrane**, kad jos rodmenys būtų rodomi paties mazgo ekrane, ir **Rodyti Farenheitą**, kad temperatūros ten būtų rodomos Farenheitais. Galios grupėje tam pačiam tikslui yra **Galios ekranas**.

### Intervalo pasirinkimas

Tai nominalios reikšmės, o ne griežti tvarkaraščiai. Perkrautame mesh tinkle programinė įranga automatiškai pereina prie ilgesnių intervalų, priklausomai nuo to, kiek mazgų prisijungę, todėl jų rankiniu būdu derinti pagal tinklo dydį nereikia. Pailginkite juos sąmoningai tik tada, kai norite taupyti bateriją.


## Oro kokybės rodikliai

Mazgai su kietųjų dalelių ar CO₂ jutikliais pateikia oro kokybės duomenis:

| Rodiklis | Vienetas | Aprašymas |
|--------|------|-------------|
| PM1.0 | µg/m³ | Itin smulkios kietosios dalelės |
| PM2.5 | µg/m³ | Smulkios kietosios dalelės |
| PM10 | µg/m³ | Stambios kietosios dalelės |
| LOJ indeksas | 1–500 | Lakieji organiniai junginiai, iš Sensirion SGP40, SGP41 ar SEN5x |
| NOx indeksas | 1–500 | Azoto oksidai, iš Sensirion SGP41 ar SEN5x |
| CO₂ | ppm | Anglies dvideginio koncentracija |

CO₂ jutikliai, pavyzdžiui, SCD4x, taip pat pateikia savo temperatūrą ir drėgmę, kurie rodomi kartu su aukščiau nurodytais rodmenimis. Pagal PM2.5 istoriją programa papildomai apskaičiuoja **EPA NowCast AQI** vertę.

CO₂ rodmuo nuspalvintas pagal rimtumą (Geras → Sunkus oras → Prastas → Nesaugus → Evakuotis). Tikslius ppm intervalus, spalvas ir AQI informaciją žr. [Mazgo rodikliai — Oro kokybė](node-metrics#oro-kokybės-rodikliai).

Oro kokybės duomenis galima peržiūrėti kaip informacijos korteles mazgo informacijos ekrane, braižyti laike ir eksportuoti į CSV.

## Telemetrijos peržiūra

1. Eikite į **Mazgai** ir pasirinkite mazgą.
2. Skiltyje **Telemetrija** kiekvienam rodiklio tipui rodoma eilutė — Įrenginys, Aplinka, Oro kokybė, Galia, Pagrindinis kompiuteris, PAX ir kitos — nepriklausomai nuo to, ar šis mazgas tai pranešė. Eilutė užsipildo rodmenimis ir įgauna diagramos mygtuką, kai mazgas tokio tipo telemetriją atsiuntė. Tuščia eilutė reiškia, kad nieko neatėjo, o ne tai, kad jutiklio nėra. **Dirva ir vanduo** yra išimtis: jos eilutė atsiranda tik tada, kai mazgas pateikia dirvos ar vandens rodmenis.
3. Eilutės diagramos mygtuku atverkite to rodiklio istoriją, kur galite pasirinkti laiko intervalą. Įrenginio, Aplinkos, Oro kokybės, Galios, Signalo kokybės ir Pozicijos ekranai taip pat savo rodmenis gali eksportuoti kaip CSV.

![Mazgo informacijos ekranas su atidarytu telemetrijos diagramos veiksmų meniu](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Trikčių šalinimas

- **Nerodomi aplinkos duomenys?** Nuotoliniam mazgui reikia prijungto fizinio jutiklio (pvz., BME280 per I2C). Įrenginio telemetrija (baterija, veikimo laikas) visada prieinama, bet aplinkos rodikliams reikia aparatinės įrangos.
- **Pasenę rodmenys?** Patikrinkite pranešimo intervalą — labai ilgi intervalai (7200 s ir daugiau) reiškia, kad duomenys atsinaujina retai. Taip pat patikrinkite, ar nuotolinis mazgas vis dar prisijungęs.
- **Jutiklių konfliktas I2C magistralėje?** Kai kurie jutikliai naudoja tuos pačius I2C adresus. Jei ta pačia magistrale prijungta keli jutikliai, patikrinkite adresų susidūrimus mazgo nuosekliojo derinimo išvestyje.

## Susijusios temos

- [Mazgo rodikliai](node-metrics) — telemetrijos duomenų peržiūra mazgo informacijos ekrane
- [Nustatymai — Moduliai ir administravimas](settings-module-admin) — telemetrijos modulio konfigūracija
- [Vienetai ir vietovė](units-and-locale) — temperatūros ir slėgio rodymo vienetai
