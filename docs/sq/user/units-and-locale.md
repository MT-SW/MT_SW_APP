---
title: Njësitë, matjet dhe gjuha
parent: Udhëzuesi i përdoruesit
nav_order: 16
last_updated: 2026-10-21
description: Si e formaton aplikacioni temperaturën, distancën, shpejtësinë dhe matjet e tjera sipas gjuhës dhe rajonit të pajisjes suaj.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Njësitë, matjet dhe gjuha

Aplikacioni MT_SW shfaq automatikisht temperaturat, distancat, shpejtësitë dhe kohët në njësitë që përdor pajisja juaj. Nëse cilësimet e pajisjes sate nuk mund t'i shprehin njësitë që dëshironi, një cilësim **Njësitë** brenda aplikacionit i mbivendos ato.

## Si funksionon

Nyjat e rrjetit mesh transmetojnë gjithmonë të dhëna në **njësi metrike** (metra, °C, m/s, hPa, etj.). Kur aplikacioni i merr këto të dhëna, i konverton dhe i shfaq vlerat në sistemin e njësive që përcakton gjuha e pajisjes suaj.

Në Android, preferencat tuaja të matjes caktohen nga cilësimet e sistemit **Gjuha dhe rajoni**. Në kompjuter (JVM), aplikacioni përdor `Locale` parazgjedhur të JVM-së.

Njësitë ndjekin **rajonin** e pajisjes suaj, jo gjuhën e shfaqjes. Gjuhët e thjeshta — si **Anglisht** te cilësimi i gjuhës së vetë aplikacionit ose gjuha për aplikacion e Android — e mbajnë rajonin që keni vendosur në pajisje. Një zgjedhje që emëron një rajon të vetin, si **Anglisht (Kanada)**, e mbivendos atë dhe sjell me vete njësitë e atij rajoni. Në Android 16+, preferenca e sistemit **Sistemi i matjes** mbivendos rajonin për distancën, shpejtësinë dhe matjet e tjera — por jo për temperaturën, që vazhdon të ndjekë rajonin.

> 💡 **Këshillë:** Si parazgjedhje nuk ka asgjë për të konfiguruar — ndryshoni preferencat e matjes së sistemit dhe çdo ekran në MT_SW përditësohet automatikisht. Nëse pajisja juaj nuk ofron asnjë cilësim rajoni ose matjeje që funksionon (disa versione të prodhuesve nuk e kanë), vendosni **Cilësimet → Njësitë** brenda aplikacionit.

## Ekrani i vetë nyjës është i veçantë

**Cilësimet → Konfigurimi i pajisjes → Ekrani → Njësitë e ekranit** konfiguron ekranin e nyjës, jo të aplikacionit. Cilësimi **Orë 12-orëshe** bën të njëjtën gjë, dhe të dyja zbatohen vetëm për ekranin e nyjës. Temperatura në atë ekran ka cilësimin e vet, **Shfaq Fahrenheit**, te moduli i Telemetrisë së nyjës. Shih [referencën e modulit të telemetrisë](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) në meshtastic.org.

Nëse lista juaj e nyjave tregon milje ndërsa ekrani i nyjës tregon kilometra, kjo është arsyeja: të dyja vendosen në vende të ndryshme. Ndryshimi i cilësimit të nyjës nuk e ndryshon kurrë atë që shfaq aplikacioni. Shih udhëzuesin [Konfigurimi i ekranit](https://meshtastic.org/docs/configuration/radio/display) në meshtastic.org për opsionet në anën e pajisjes.

## Temperatura

Vlerat e temperaturës nga sensorët e mjedisit transmetohen si **°C** dhe shfaqen sipas preferencës së njësisë së temperaturës të pajisjes suaj.

![Metrikat e mjedisit me temperaturë](../../assets/screenshots/nodes_environment_metrics.png)

| Cilësimi juaj | Çfarë shihni |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Kjo prek të gjitha shfaqjet e temperaturës në aplikacion: telemetrinë mjedisore të nyjës, temperaturën e tokës, pikën e vesës dhe boshtet e grafikëve të telemetrisë.

Temperatura ndjek **preferencën e temperaturës** të gjuhës suaj, e pavarur nga sistemi i distancës. Gjuhët që përzierin sisteme funksionojnë saktë — një telefon në Britani tregon milje për distancën, por **°C** për temperaturën. Në Android 14+, preferenca rajonale **Temperatura** (Cilësimet → Sistemi → Gjuhët → Preferencat rajonale) mbivendos parazgjedhjen e gjuhës.

## Distanca dhe lartësia

Distancat midis nyjave dhe lartësitë GPS transmetohen si **metra** dhe shkallëzohen e konvertohen automatikisht.

![Shfaqja e informacionit të distancës](../../assets/screenshots/nodes_distance_info.png)

| Cilësimi juaj | Distancë e shkurtër | Distancë e gjatë | Lartësia |
|---|---|---|---|
| Metrike | 350 m | 2.5 km | 1,200 m |
| Imperiale (SHBA) | 1,148 ft | 1.6 mi | 3,937 ft |

Aplikacioni përdor shkallëzim natyral — distancat e shkurtra mbeten në metra ose këmbë, ndërsa ato më të gjata kalojnë automatikisht në kilometra ose milje.

### Ku shfaqen këto

- **Lista e nyjave** — distanca dhe drejtimi për çdo nyjë
- **Detajet e nyjës** — lartësia, distanca nga pozicioni juaj
- **Harta** — distancat e pikave referuese, distancat e hop-eve të traceroute
- **Busulla** — distanca deri te nyja e zgjedhur

## Shpejtësia

Shpejtësia GPS mbi tokë shfaqet në njësinë e shpejtësisë së preferuar të gjuhës suaj.

| Cilësimi juaj | Çfarë shihni |
|---|---|
| Metrike | 12 km/h |
| Imperiale (SHBA) | 7 mph |

## Era

Shpejtësia e erës, rrebesha dhe qetësia transmetohen nga sensori si **m/s** dhe konvertohen për shfaqje — aplikacioni tregon njësinë që përdoren parashikimet e motit në rajonin tuaj, jo njësinë e papërpunuar të sensorit.

| Cilësimi juaj | Çfarë shihni |
|---|---|
| Metrike | 18.0 km/h |
| Imperiale (SHBA) | 11.2 mph |

Të tre lexohen në të njëjtën njësi kudo që shfaqen: te seksioni i mjedisit të Detajeve të nyjës, te regjistri i telemetrisë së mjedisit dhe te grafikët.

## Pesha

Leximet nga një peshore e lidhur transmetohen në **kg** dhe konvertohen për shfaqje.

| Cilësimi juaj | Çfarë shihni |
|---|---|
| Metrike | 1.50 kg |
| Imperiale (SHBA) | 3.31 lb |

## Reshjet

Matjet e reshjeve (totalet 1-orëshe dhe 24-orëshe) transmetohen si **mm** dhe konvertohen për shfaqje.

| Cilësimi juaj | Çfarë shihni |
|---|---|
| Metrike | 12.0 mm |
| Imperiale (SHBA) | 0.47 in |

## Njësi që nuk ndryshojnë kurrë

Disa njësi janë standarde ndërkombëtare dhe shfaqen njësoj pavarësisht nga gjuha juaj:

| Matja | Njësia | Pse |
|---|---|---|
| Presioni atmosferik | hPa | Standard ndërkombëtar meteorologjik |
| Drejtimi / azimuti | ° (shkallë) | Konvencion universal i navigimit |
| Rrezatimi | µR/h | Njësi standarde dozimetrie |
| Koordinatat GPS | shkallë dhjetore | Standard universal gjeografik |
| Lagështia, bateria, lagështia e tokës | % | Universale |
| Madhësia e të dhënave dhe shpejtësia e transferimit | B, kB, MB, GB (dhjetore: 1 MB është 1,000,000 bajt) | Përputhet me shifrat e hapësirës që tregon Android; vetë numri ndjek formatimin e gjuhës suaj |

## Data dhe ora

Të gjitha vulat kohore në aplikacion — koha e fundit e dëgjimit, kohët e mesazheve, regjistrat e telemetrisë, boshtet e grafikëve — ndjekin preferencat e datës dhe orës së pajisjes suaj.

| Cilësimi | Çfarë kontrollon | Shembull |
|---|---|---|
| **Orë 24-orëshe** | Formati i orës | 14:30 kundrejt 2:30 PM |
| **Formati i datës** | Renditja e datës | 09/05/2026 kundrejt 05/09/2026 |

Aplikacioni përdor gjithashtu **kohë relative** aty ku ka kuptim — për shembull, "para 5 min" ose "para 2 orësh" te lista e nyjave — e cila lokalizohet automatikisht në gjuhën e pajisjes suaj.

## Ndryshimi i sistemit të matjes

Si parazgjedhje, aplikacioni ndjek pajisjen tuaj, dhe sistemi juaj i matjes (metrik kundrejt imperial) është i lidhur me cilësimin e rajonit:

1. Hapni **Cilësimet e Android → Sistemi → Gjuha dhe rajoni**
2. Ndryshoni **Rajonin** tuaj
3. Kthehuni te MT_SW — vlerat përditësohen menjëherë

Në Android 16+, preferenca e sistemit **Sistemi i matjes** mbivendos rajonin për distancën, shpejtësinë dhe matjet e tjera — por jo për temperaturën. Temperatura caktohet veçmas, dhe në Android 14+ e mbivendosni vetë te **Preferencat rajonale → Temperatura**.

Jo çdo rajon anglisht është plotësisht metrik. **Anglisht (Mbretëria e Bashkuar)** përdor milje dhe këmbë për distancën, kështu që lista e nyjave tregon milje dhe lartësinë në këmbë. Për distanca metrike, vendosni cilësimin **Njësitë** të aplikacionit në Metrike (shih [Mbivendosja e njësive në aplikacion](#mbivendosja-e-njësive-në-aplikacion)), ose zgjidhni një rajon plotësisht metrik, si Anglisht (Kanada), Anglisht (Irlandë) ose Anglisht (Zelanda e Re).

Disa telefona nuk ofrojnë aspak menunë **Preferencat rajonale** dhe listojnë vetëm Anglisht (Shtetet e Bashkuara). Në ato pajisje, përdorni cilësimin **Njësitë** të aplikacionit (shih [Mbivendosja e njësive në aplikacion](#mbivendosja-e-njësive-në-aplikacion)).

### Mbivendosja e njësive në aplikacion

Jo çdo pajisje mund t'i shprehë çdo preferencë — disa versione të prodhuesve nuk kanë fare preferenca rajonale, disa ofrojnë vetëm një variant anglisht, dhe rajonet e Britanisë janë imperiale për distancën edhe nëse dëshironi ta lexoni lartësinë në metra. Për këto raste, aplikacioni ka ndërrimin e vet:

1. Në MT_SW, hapni **Cilësimet → Njësitë**
2. Zgjidhni **Parazgjedhja e sistemit**, **Metrike**, ose **Imperiale**
3. Çdo ekran përditësohet menjëherë — nuk nevojitet rinisje

**Parazgjedhja e sistemit** ndjek cilësimet e rajonit dhe të matjes të telefonit ose kompjuterit tuaj. Zgjedhja e detyruar **Metrike** ose **Imperiale** zbatohet për gjithçka, përfshi temperaturën (metrike → °C, imperiale → °F), edhe kur preferencat rajonale të sistemit thonë ndryshe. Cilësimi ekziston si në Android ashtu edhe në kompjuter.

## Tema të lidhura

- [Metrikat e nyjës](node-metrics) — ku shfaqen vlerat e temperaturës, distancës dhe sensorëve
- [Telemetria dhe sensorët](telemetry-and-sensors) — sensorët që prodhojnë këto matje
- [Matja dhe formatimi](../developer/measurement) — referencë për zhvilluesit mbi mjetet e formatimit
- [Cilësimet — Pajisja dhe përdoruesi](settings-radio-user) — Konfigurimi i ekranit që vendos njësitë në ekranin e vetë nyjës
- [Konfigurimi i ekranit](https://meshtastic.org/docs/configuration/radio/display) — cilësimet e njësive, orës dhe busullës për ekranin e vetë nyjës, në meshtastic.org
