---
title: Telemetrie și senzori
parent: Ghidul utilizatorului
nav_order: 9
last_updated: 2026-11-15
description: Sensor data on the mesh — supported environment, air quality, and power sensors, plus configuration and viewing guides.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetrie și senzori

Nodurile mesh pot colecta și partaja date de la senzori în rețeaua mesh. Telemetria permite nodurilor echipate cu senzori să transmită informații despre mediu, alimentare și starea dispozitivului, vizibile pe ecranul de detalii al nodului și înregistrate în timp.

## Telemetria dispozitivului

Toate nodurile mesh raportează telemetria de bază a dispozitivului:

| Metrică | Descriere | Interval tipic |
|--------|-------------|---------------|
| Nivelul bateriei | Procentul de încărcare | 0–100% |
| Tensiune | Tensiunea bateriei | 3,0–4,2 V (LiPo) |
| ChUtil | % din timpul de emisie local în uz | 0–100% |
| AirUtil | % din ultima oră în care acest nod a emis | 0–100% |
| Timp de funcționare | Secunde de la ultima pornire | Variabil |

## Senzori de mediu

Senzori de mediu acceptați:

### Temperatură și umiditate

| Senzor | Temperatură | Umiditate | Presiune | Observații |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Recomandat, toate în unul |
| BME680 | ✓ | ✓ | ✓ | Adaugă rezistența la gaze/IAQ |
| SHT31 | ✓ | ✓ | — | Precizie ridicată |
| MCP9808 | ✓ | — | — | Temperatură de precizie |
| LPS22 | — | — | ✓ | Doar presiune |

### Calitatea aerului

| Senzor | Metrică | Observații |
|--------|--------|-------|
| BME680 | Rezistența la gaze / IAQ | Compuși organici volatili |
| PMSA003I | PM1.0, PM2.5, PM10 | Consultați [Metricile calității aerului](#metricile-calității-aerului) |
| SEN55 | PM, VOC, NOx, temperatură, umiditate | Senzor multiplu. Indicii săi VOC și NOx apar ca carduri și serii de grafic |
| SEN6x | PM, CO₂, temperatură, umiditate | Registrul său de stare este exportat mereu; când raportează o defecțiune (ventilator, RH&T, gaz, CO₂, HCHO sau PM), numele defecțiunilor apar ca un card Starea senzorului și la fiecare înregistrare a calității aerului |

### Sol

| Metrică | Unitate | Observații |
|--------|---------|-------|
| Temperatura solului | °C / °F | Raportată împreună cu umiditatea solului de sondele pentru sol |
| Umiditatea solului | % | Conținutul volumetric de apă |

Ambele apar ca carduri de informații pe ecranul de detalii al nodului, lângă celelalte citiri de mediu.

Chimia sondelor pentru sol și a sondelor de calitate a apei (pH, conductivitate, salinitate, NPK, oxigen dizolvat, ORP, turbiditate, nitrat, amoniu, cerere de oxigen, iradiere solară) apare ca un rând **Sol și apă** de carduri de informații pe ecranul de detalii al nodului, de îndată ce un nod raportează vreuna dintre ele, și este inclusă în exportul bazei de date a nodurilor. Nu are ecran de grafic sau de jurnal, iar rândul nu are buton de solicitare.

### Lumină și UV

| Senzor | Metrică |
|--------|--------|
| OPT3001 | Lumina ambientală (lux) |
| VEML7700 | Lumina ambientală (lux) |
| LTR390 | Indicele UV |

### Vreme și alte citiri

| Metrică | Unitate | Unde apare |
|--------|---------|------------------|
| Viteza vântului | km/h sau mph | Card și grafic. Senzorii raportează metri pe secundă; aplicația convertește după setarea dvs. de unitate, iar graficul folosește aceeași unitate ca cardul |
| Direcția vântului, rafala și calmul | grade, km/h sau mph | Listate cu fiecare citire pe ecranul Metrici de mediu; fără grafic |
| Precipitații, ultima oră și ultimele 24 de ore | mm sau in | Listate cu fiecare citire pe ecranul Metrici de mediu; fără grafic |
| Fulgere, lovituri în ultima oră și distanța furtunii | număr, km sau mi | Card și listate cu fiecare citire pe ecranul Metrici de mediu; fără grafic. De la un detector AS3935. Distanța furtunii este mereu în km sau mi, deoarece detectorul măsoară în kilometri întregi |
| Radiații | µR/h | Card și grafic |
| Greutate | kg sau lb | Doar card — celule de sarcină, de exemplu un cântar de stupi |
| Distanță | mm sau in | Doar card — nivelul apei, de la un senzor de distanță |
| Punctul de rouă | °C sau °F | Doar card — calculat din temperatură și umiditate |
| Temperatură 1-Wire | °C sau °F | Card și grafic, până la opt sonde de tip DS18B20 |
| Tensiune ADC | V | Card și grafic, până la opt canale analogice brute |

## Metrici de alimentare

Nodurile cu senzori de putere din seria INA pot raporta:

| Metrică | Descriere |
|--------|-------------|
| Tensiune | Citirea tensiunii pe canal |
| Curent | Consumul de curent pe canal, în mA |

Ecranul de detalii al nodului arată carduri doar pentru citire pentru fiecare canal care a raportat date, până la opt. Folosiți butonul de grafic de pe rândul **Metrici de alimentare** pentru a deschide ecranul cu grafice, care listează un cip pentru fiecare canal care a raportat date — până la opt — și afișează grafic canalul selectat. Redenumiți un canal acolo, în câmpul de etichetă de sub cipuri, cu ceva de genul Solar sau Baterie. Nu există o citire separată a puterii în wați; aplicația afișează grafic tensiunea și curentul și nu calculează puterea din acestea.

Util pentru monitorizarea încărcării solare sau a stării bateriei pe noduri îndepărtate.

## Configurarea telemetriei

1. Accesați **Setări → Configurare modul → Telemetrie**.
2. Fiecare grup de metrici are propriul comutator de activare și propriul interval:
   - **Metrici ai dispozitivului** — bateria, tensiunea, timpul de funcționare, ChUtil și AirUtil. Comutatorul său, **Transmite metricile dispozitivului**, apare doar pe firmware 2.7.13 și mai nou. Dezactivat, nodul încetează să transmită aceste metrici în rețeaua mesh, dar le trimite în continuare aplicației conectate; pe firmware mai vechi puteți schimba intervalul, dar nu puteți opri transmisia
   - **Metrici de mediu** — temperatura, umiditatea, presiunea și celelalte citiri ale senzorilor
   - **Metrici ai calității aerului** — citirile de particule și CO₂
   - **Metrici de alimentare** — citirile de tensiune și curent pe canal

   Mediul are un comutator suplimentar, **Afișează pe ecranul dispozitivului**, pentru a afișa citirile pe ecranul propriu al nodului, și **Afișează în Fahrenheit** pentru a afișa acolo temperaturile în Fahrenheit. Alimentarea are **Ecranul de putere** cu același scop.

### Alegerea intervalului

Acestea sunt valori orientative, nu programe fixe. Pe un mesh aglomerat, firmware-ul trece automat la intervale mai lungi în funcție de numărul de noduri online, deci nu trebuie să le reglați manual după mărimea mesh-ului. Prelungiți-le deliberat doar pentru a economisi bateria.


## Metricile calității aerului

Nodurile cu senzori de particule sau de CO₂ raportează date despre calitatea aerului:

| Metrică | Unitate | Descriere |
|--------|---------|-------------|
| PM1.0 | µg/m³ | Particule ultrafine |
| PM2.5 | µg/m³ | Particule fine |
| PM10 | µg/m³ | Particule grosiere |
| Indicele VOC | 1–500 | Compuși organici volatili, de la un Sensirion SGP40, SGP41 sau SEN5x |
| Indicele NOx | 1–500 | Oxizi de azot, de la un Sensirion SGP41 sau SEN5x |
| CO₂ | ppm | Concentrația de dioxid de carbon |

Senzorii de CO₂, precum SCD4x, raportează și propria temperatură și umiditate, care apar alături de citirile de mai sus. Din istoricul PM2.5, aplicația derivă în plus o valoare **EPA NowCast AQI**.

Citirea CO₂ este colorată în funcție de gravitate (Bună → Închisă → Slabă → Nesigură → Evacuați). Consultați [Metrici ai nodului — Calitatea aerului](node-metrics#metrici-ai-calității-aerului) pentru intervalele exacte în ppm, culorile și detaliile AQI.

Datele despre calitatea aerului pot fi vizualizate ca cartonașe de informații pe ecranul de detalii al nodului, afișate grafic în timp și exportate în CSV.

## Vizualizarea telemetriei

1. Accesați **Noduri** și selectați un nod.
2. Secțiunea **Telemetrie** listează un rând pentru fiecare tip de metrică — Dispozitiv, Mediu, Calitatea aerului, Alimentare, Host, PAX și celelalte — indiferent dacă acest nod le-a raportat sau nu. Un rând se completează cu citiri și primește un buton de grafic, odată ce nodul a trimis acel tip de telemetrie. Un rând gol înseamnă că nu a sosit nimic, nu că senzorul lipsește. **Sol și apă** este excepția: rândul său apare doar după ce nodul raportează citiri de sol sau de apă.
3. Folosiți butonul de grafic de pe un rând pentru a deschide istoricul acelei metrici, unde puteți alege un interval de timp. Ecranele Dispozitiv, Mediu, Calitatea aerului, Alimentare, Calitatea semnalului și Poziție își exportă și ele citirile în CSV.

![Ecranul de detalii al nodului cu meniul de acțiuni al graficului de telemetrie deschis](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Depanare

- **Nu apar date de mediu?** Nodul îndepărtat trebuie să aibă un senzor fizic conectat (de exemplu BME280 pe I2C). Telemetria dispozitivului (bateria, timpul de funcționare) este mereu disponibilă, dar metricile de mediu necesită hardware.
- **Citiri vechi?** Verificați intervalul de raportare — intervalele foarte lungi (7200 s sau mai mult) înseamnă că datele se actualizează rar. Verificați și că nodul îndepărtat este încă online.
- **Conflict de senzori pe magistrala I2C?** Unii senzori au aceleași adrese I2C. Dacă aveți mai mulți senzori pe aceeași magistrală, verificați coliziunile de adrese în ieșirea de depanare serială a nodului.

## Subiecte înrudite

- [Metrici ai nodului](node-metrics) — vizualizați datele de telemetrie pe ecranul de detalii al nodului
- [Setări — Module și administrare](settings-module-admin) — configurarea modulului de telemetrie
- [Unități și regiune](units-and-locale) — unitățile de afișare a temperaturii și presiunii
