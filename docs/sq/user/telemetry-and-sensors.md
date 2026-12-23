---
title: Telemetria dhe sensorët
parent: Udhëzuesi i përdoruesit
nav_order: 9
last_updated: 2026-11-15
description: Të dhënat e sensorëve në rrjetin mesh — sensorët e mbështetur të mjedisit, cilësisë së ajrit dhe energjisë, plus udhëzues konfigurimi dhe shikimi.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetria dhe sensorët

Nyjat mesh mund të mbledhin dhe të ndajnë të dhëna sensorësh përmes rrjetit mesh. Telemetria lejon nyjat e pajisura me sensorë të transmetojnë informacion mjedisor, energjie dhe shëndeti të pajisjes, që shihet te ekrani i detajeve të nyjës dhe regjistrohet në kohë.

## Telemetria e pajisjes

Të gjitha nyjat mesh raportojnë telemetri bazë të pajisjes:

| Metrika | Përshkrimi | Diapazoni tipik |
|--------|-------------|---------------|
| Niveli i baterisë | Përqindja e karikimit | 0–100% |
| Tensioni | Tensioni i baterisë | 3.0–4.2V (LiPo) |
| ChUtil | % e kohës lokale në ajër që përdoret | 0–100% |
| AirUtil | % e orës së fundit që kjo nyjë e kaloi duke transmetuar | 0–100% |
| Koha e punës | Sekonda që nga nisja e fundit | Ndryshon |

## Sensorët e mjedisit

Sensorët mjedisorë të mbështetur:

### Temperatura dhe lagështia

| Sensori | Temperatura | Lagështia | Presioni | Shënime |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Më i rekomanduar, i plotë |
| BME680 | ✓ | ✓ | ✓ | Shton rezistencën e gazit/IAQ |
| SHT31 | ✓ | ✓ | — | Saktësi e lartë |
| MCP9808 | ✓ | — | — | Temperaturë me precizion |
| LPS22 | — | — | ✓ | Vetëm presion |

### Cilësia e ajrit

| Sensori | Metrika | Shënime |
|--------|--------|-------|
| BME680 | Rezistenca e gazit / IAQ | Përbërës organikë të paqëndrueshëm |
| PMSA003I | PM1.0, PM2.5, PM10 | Shih [Metrikat e cilësisë së ajrit](#metrikat-e-cilësisë-së-ajrit) |
| SEN55 | PM, VOC, NOx, Temp, Lagështia | Sensor me shumë funksione. Indekset e tij VOC dhe NOx shfaqen si kartela dhe seri grafiku |
| SEN6x | PM, CO₂, Temp, Lagështia | Regjistri i tij i statusit eksportohet gjithmonë; kur raporton një defekt (ventilatori, RH&T, gazi, CO₂, HCHO ose PM), emrat e defekteve shfaqen si kartelë Statusi i sensorit dhe te çdo hyrje e regjistrit të Cilësisë së ajrit |

### Toka

| Metrika | Njësia | Shënime |
|--------|------|-------|
| Temperatura e tokës | °C / °F | Raportohet së bashku me lagështinë e tokës nga sondat e tokës |
| Lagështia e tokës | % | Përmbajtja volumetrike e ujit |

Të dyja shfaqen si kartela informacioni te ekrani i detajeve të nyjës, pranë leximeve të tjera të mjedisit.

Kimia e sondës së tokës dhe e sondës së cilësisë së ujit (pH, përçueshmëria, kripësia, NPK, oksigjeni i tretur, ORP, turbiditeti, nitrati, amoniaku, kërkesa për oksigjen, rrezatimi diellor) shfaqet si një rresht **Toka dhe uji** me kartela informacioni te ekrani i detajeve të nyjës, sapo një nyjë raporton ndonjë prej tyre, dhe përfshihet në eksportin e bazës së të dhënave të nyjave. Nuk ka ekran grafiku apo regjistri, dhe rreshti nuk ka buton kërkese.

### Drita dhe UV

| Sensori | Metrika |
|--------|--------|
| OPT3001 | Drita e ambientit (lux) |
| VEML7700 | Drita e ambientit (lux) |
| LTR390 | Indeksi UV |

### Moti dhe lexime të tjera

| Metrika | Njësia | Ku shfaqet |
|--------|--------|------------------|
| Shpejtësia e erës | km/h ose mph | Kartelë dhe grafik. Sensorët raportojnë metra në sekondë; aplikacioni konverton që të përputhet me cilësimin tuaj të njësisë, dhe grafiku përdor të njëjtën njësi si kartela |
| Drejtimi i erës, rrebeshi dhe qetësia | shkallë, km/h ose mph | Listohen me çdo lexim te ekrani i Metrikave të mjedisit; nuk vizatohen në grafik |
| Reshjet, e fundit ora dhe 24 orët e fundit | mm ose in | Listohen me çdo lexim te ekrani i Metrikave të mjedisit; nuk vizatohen në grafik |
| Rrufetë, goditjet në orën e fundit dhe distanca e stuhisë | numër, km ose mi | Kartelë dhe listohen me çdo lexim te ekrani i Metrikave të mjedisit; nuk vizatohen në grafik. Nga një detektor AS3935. Distanca e stuhisë është gjithmonë në km ose mi, sepse detektori tregon kilometra të plotë |
| Rrezatimi | µR/h | Kartelë dhe grafik |
| Pesha | kg ose lb | Vetëm kartelë — qeliza ngarkese, si një peshore për koshere |
| Distanca | mm ose in | Vetëm kartelë — niveli i ujit, nga një sensor distance |
| Pika e vesës | °C ose °F | Vetëm kartelë — llogaritet nga temperatura dhe lagështia |
| Temperatura 1-Wire | °C ose °F | Kartelë dhe grafik, deri në tetë sonda të tipit DS18B20 |
| Tensioni ADC | V | Kartelë dhe grafik, deri në tetë kanale analoge të papërpunuara |

## Metrikat e energjisë

Nyjat me sensorë energjie të serisë INA mund të raportojnë:

| Metrika | Përshkrimi |
|--------|-------------|
| Tensioni | Leximi i tensionit për çdo kanal |
| Rryma | Konsumi i rrymës për çdo kanal, në mA |

Ekrani i detajeve të nyjës shfaq kartela vetëm për lexim për çdo kanal që raportoi të dhëna, deri në tetë. Përdorni butonin e grafikut te rreshti **Metrikat e energjisë** për të hapur ekranin e grafikut, që liston një çip për çdo kanal që raportoi të dhëna — deri në tetë — dhe vizaton atë që zgjidhni. Riemërojeni kanalin atje, te fusha e etiketës nën çipa, me diçka si Dielli ose Bateria. Nuk ka lexim të veçantë vatësh; aplikacioni vizaton tensionin dhe rrymën, dhe nuk e llogarit energjinë prej tyre.

E dobishme për monitorimin e karikimit me diell ose të shëndetit të baterisë në nyje të largëta.

## Konfigurimi i telemetrisë

1. Shkoni te **Cilësimet → Konfigurimi i moduleve → Telemetria**.
2. Çdo grup metrikash ka ndërruesin e vet të aktivizimit dhe intervalin e vet:
   - **Metrikat e pajisjes** — bateria, tensioni, koha e punës, ChUtil dhe AirUtil. Ndërruesi i saj, **Transmeto metrikat e pajisjes**, shfaqet vetëm në firmware 2.7.13 dhe më të ri. Kur është i fikur, nyja pushon së transmetuari këto metrika në rrjet, por vazhdon t'ia dërgojë aplikacionit të lidhur; në firmware më të vjetër mund ta ndryshoni intervalin, por jo ta ndaloni transmetimin
   - **Metrikat e mjedisit** — temperatura, lagështia, presioni dhe leximet e tjera të sensorëve
   - **Metrikat e cilësisë së ajrit** — leximet e grimcave dhe të CO₂
   - **Metrikat e energjisë** — leximet e tensionit dhe të rrymës për çdo kanal

   Mjedisi ka një ndërrues shtesë, **Shfaq në ekranin e pajisjes**, për t'i shfaqur leximet e veta në ekranin e vetë nyjës, dhe **Shfaq Fahrenheit** për t'i shfaqur temperaturat aty në Fahrenheit. Energjia ka **Ekranin e energjisë** për të njëjtin qëllim.

### Zgjedhja e një intervali

Këto janë vlera nominale, jo orare të ngurta. Në një rrjet mesh të ngarkuar, firmware-i zvogëlon automatikisht shpejtësinë dhe kalon në intervale më të gjata sipas numrit të nyjave në linjë, prandaj nuk keni nevojë t'i rregulloni me dorë sipas madhësisë së rrjetit. Zgjatini me vetëdije vetëm për të kursyer baterinë.


## Metrikat e cilësisë së ajrit

Nyjat me sensorë të lëndës grimcore ose CO₂ raportojnë të dhëna të cilësisë së ajrit:

| Metrika | Njësia | Përshkrimi |
|--------|------|-------------|
| PM1.0 | µg/m³ | Lëndë grimcore ultra-e imët |
| PM2.5 | µg/m³ | Lëndë grimcore e imët |
| PM10 | µg/m³ | Lëndë grimcore e trashë |
| Indeksi VOC | 1–500 | Përbërës organikë të paqëndrueshëm, nga një Sensirion SGP40, SGP41 ose SEN5x |
| Indeksi NOx | 1–500 | Oksidet e azotit, nga një Sensirion SGP41 ose SEN5x |
| CO₂ | ppm | Përqendrimi i dioksidit të karbonit |

Sensorët e CO₂ si SCD4x raportojnë edhe temperaturën dhe lagështinë e tyre, që shfaqen pranë leximeve më sipër. Nga historiku i PM2.5 aplikacioni nxjerr edhe një vlerë **EPA NowCast AQI**.

Leximi i CO₂ ka ngjyra sipas ashpërsisë (Mirë → I mbyllur → I dobët → I pasigurt → Evakuo). Shih [Metrikat e nyjës — Cilësia e ajrit](node-metrics#metrikat-e-cilësisë-së-ajrit) për brezat e saktë të ppm, ngjyrat dhe detajet e AQI.

Të dhënat e cilësisë së ajrit mund të shikohen si kartela informacioni te ekrani i detajeve të nyjës, të vizatohen në kohë dhe të eksportohen në CSV.

## Shikimi i telemetrisë

1. Shkoni te **Nyjat** dhe zgjidhni një nyjë.
2. Seksioni **Telemetria** liston një rresht për çdo lloj metrike — Pajisja, Mjedisi, Cilësia e ajrit, Energjia, Hosti, PAX, dhe të tjerat — qoftë se kjo nyjë e ka raportuar apo jo. Një rresht plotësohet me lexime dhe merr një buton grafiku, sapo ajo nyjë të ketë dërguar atë lloj telemetrie. Një rresht bosh do të thotë që nuk ka mbërritur asgjë, jo që sensori mungon. **Toka dhe uji** është përjashtimi: rreshti i tij shfaqet vetëm pasi nyja të raportojë lexime të tokës ose të ujit.
3. Përdorni butonin e grafikut në një rresht për të hapur historikun e asaj metrike, ku mund të zgjidhni një periudhë kohore. Ekranet e Pajisjes, Mjedisit, Cilësisë së ajrit, Energjisë, Cilësisë së sinjalit dhe Pozicionit eksportojnë gjithashtu leximet e tyre si CSV.

![Ekrani i detajeve të nyjës me menunë e veprimeve të grafikut të telemetrisë të hapur](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Zgjidhja e problemeve

- **Nuk shfaqen të dhëna mjedisi?** Nyja e largët ka nevojë për një sensor fizik të lidhur (p.sh. BME280 në I2C). Telemetria e pajisjes (bateria, koha e punës) është gjithmonë e disponueshme, por metrikat e mjedisit kërkojnë harduer.
- **Lexime të vjetruara?** Kontrolloni intervalin e raportimit — intervalet shumë të gjata (7200s+) do të thonë që të dhënat përditësohen rrallë. Verifikoni gjithashtu që nyja e largët është ende në linjë.
- **Konflikt sensorësh në shtegun I2C?** Disa sensorë ndajnë adresa I2C. Nëse keni disa sensorë në të njëjtin shteg, kontrolloni për përplasje adresash në daljen serike të korrigjimit të nyjës.

## Tema të lidhura

- [Metrikat e nyjës](node-metrics) — shikoni të dhënat e telemetrisë te ekrani i detajeve të nyjës
- [Cilësimet — Modulet dhe administrimi](settings-module-admin) — konfigurimi i modulit të telemetrisë
- [Njësitë dhe gjuha](units-and-locale) — njësitë e shfaqjes së temperaturës dhe presionit
