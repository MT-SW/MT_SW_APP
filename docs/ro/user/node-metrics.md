---
title: Metrici ai nodului
parent: Ghidul utilizatorului
nav_order: 5
last_updated: 2026-12-26
description: Telemetry dashboards for each mesh node — device health, environment sensors, air quality, signal quality, power, traceroute, and position history.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Metrici ai nodului

Ecranul de detalii al nodului oferă telemetrie și metrici complete pentru fiecare nod din mesh-ul dvs.

## Vizualizarea metricilor

1. Accesați **Noduri**.
2. Atingeți nodul pe care doriți să-l examinați.
3. Derulați până la secțiunea **Telemetrie** și găsiți categoria dorită — **Calitatea semnalului**, **Metrici ai dispozitivului**, **Metrici de mediu**, **Metrici ai calității aerului**, **Metrici de alimentare**, **Poziție** și celelalte.
4. Atingeți butonul de reîmprospătare de pe un rând pentru a cere nodului o citire nouă. Butonul de grafic de lângă el deschide istoricul categoriei și apare odată ce nodul a raportat acest tip de telemetrie.

![Detaliile nodului — dispozitiv local](../../assets/screenshots/nodes_detail_local.png)

Rândul **Poziție** se extinde pentru a arăta datele de locație ale nodurilor care partajează GPS:

![Conținutul extins al poziției](../../assets/screenshots/nodes_position.png)

> ℹ️ **Notă:** Metricile sunt disponibile doar când au fost raportate de nodul de la distanță. Metricile se actualizează la intervalele configurate în setările de telemetrie ale fiecărui nod.

## Metrici ai dispozitivului

Informații de bază despre funcționare, raportate de fiecare nod:

| Metrică | Descriere |
|--------|-------------|
| Nivelul bateriei | Procentul actual al bateriei |
| Tensiune | Citirea tensiunii bateriei |
| ChUtil | Procentul timpului de emisie local în uz |
| AirUtil | Procentul din ultima oră în care acest nod a emis |
| Timp de funcționare | Timpul de la ultima repornire |

Metricile dispozitivului nu au carduri pe ecranul de detalii al nodului. Folosiți butonul de grafic de pe rândul lor pentru a deschide ecranul Metrici ai dispozitivului, unde nivelul bateriei, tensiunea, ChUtil și AirUtil sunt reprezentate grafic în timp, iar fiecare citire — inclusiv timpul de funcționare — este listată dedesubt cu marca de timp. Alegeți un interval de timp în partea de sus a ecranului și folosiți pictograma de salvare din bara aplicației pentru a exporta istoricul vizibil în CSV.

Graficele, listele și exporturile de telemetrie acoperă cele mai noi 10 000 de citiri pe care jurnalul de pachete le păstrează pentru un nod. Peste această limită, **All** (Toate) o spune sub intervalele de timp.

> 💡 **Sfat:** acolo unde o categorie afișează carduri — Environment, Air Quality și Power — țineți apăsat pe un card ca să copiați valoarea în clipboard. Pe un ecran cu grafic, ciupiți pentru a mări axa timpului. O întrerupere a unei linii înseamnă că nodul a fost tăcut mai mult decât de obicei, iar un punct este o citire cu întrerupere pe ambele părți.

## Metrici de mediu

Date de la senzorii de mediu (necesită hardware compatibil):

| Metrică | Exemple de senzori |
|--------|-----------------|
| Temperatură | BME280, BME680, SHT31 |
| Umiditate | BME280, BME680, SHT31 |
| Presiune atmosferică | BME280, BMP280 |
| Rezistența la gaze | BME680 |
| IAQ (calitatea aerului interior) | BME680 |

Măsurătorile de mediu sunt reprezentate în timp, câte un grafic pe unitate, suprapuse: temperatura, umiditatea, presiunea, iar fiecare altă citire raportată de nod are graficul ei, cu unitatea pe axa Y. Umiditatea și umiditatea solului merg de la 0 la 100%. O unitate fără date nu are grafic. Rezistența la gaz este în kΩ și este oprită cât timp nodul raportează IAQ, care se calculează din ea. Atingeți cipul ei ca s-o afișați.

Indicele IAQ (calitatea aerului interior) al BME680 este o singură valoare între 0 și 500+, derivată din rezistența la gaze, afișată pe o scală cu șapte nivele. Fiecare nivel are o culoare și o etichetă:

| IAQ | Etichetă |
|-----|-------|
| 0–50 | Excelentă |
| 51–100 | Bună |
| 101–150 | Ușor poluată |
| 151–200 | Moderat poluată |
| 201–250 | Puternic poluată |
| 251–350 | Grav poluată |
| 351 și peste | Extrem de poluată |

Graficul IAQ umbrește aceste benzi în spatele liniei.

Pe ecranul de detalii al nodului, cardul **IAQ** începe citirile de mediu. Afișează valoarea cu eticheta nivelului, de exemplu **120 (Ușor poluată)**, în culoarea nivelului, cu o bară de gradient care arată unde se află valoarea pe scală. Atingeți-l pentru a deschide legenda.

![Legenda IAQ cu cele șapte niveluri și culorile lor](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Sfat:** Metricile de mediu necesită un senzor conectat la nodul de la distanță. Nu toate nodurile raportează date de mediu. Consultați [Telemetrie și senzori](telemetry-and-sensors) pentru lista completă a senzorilor acceptați.

## Metrici ai calității aerului

Calitatea aerului este o vizualizare dedicată a metricilor pentru nodurile echipate cu un senzor de particule, de indice de gaze sau de CO₂. Este **separată de citirea IAQ a BME680** listată la Metrici de mediu — IAQ este un singur indice derivat din rezistența la gaze, în timp ce vizualizarea calității aerului reprezintă grafic măsurătorile de particule, VOC, NOx și CO₂.

Indicii vin primii, apoi CO₂, apoi citirile brute de particule: AQI, Indicele VOC, Indicele NOx, CO₂, PM2.5, PM1.0, PM10.

| Metrică | Unitate | Descriere |
|--------|-------|-------------|
| AQI | Indice EPA | AQI **NowCast** al EPA, calculat din istoricul recent PM2.5 al nodului, cu o etichetă de gravitate colorată și o bară de gradient. Citirile sunt mediate pe fiecare oră calendaristică, așa cum face EPA, iar AQI se afișează cât timp 2 din ultimele 3 ore calendaristice au o citire. |
| Indicele VOC | 1–500 | Indicele VOC Sensirion (SGP40, SGP41, SEN5x): **Normal** până la 100, **Moderat** până la 250, **Ridicat** până la 400, **Foarte ridicat** peste, cu o bară de gradient |
| Indicele NOx | 1–500 | Indicele NOx Sensirion (SGP41, SEN5x): **Normal** până la 20, **Moderat** până la 150, **Ridicat** până la 300, **Foarte ridicat** peste, cu o bară de gradient |
| CO₂ | ppm | Concentrația de dioxid de carbon |
| PM2.5 | µg/m³ | Particule de până la 2,5 microni |
| PM1.0 | µg/m³ | Particule de până la 1,0 micron |
| PM10 | µg/m³ | Particule de până la 10 microni |
| Temperatura CO₂ | °C / °F | Temperatura raportată de senzorul de CO₂ (de exemplu SCD4x) |
| Umiditatea CO₂ | % | Umiditatea relativă raportată de senzorul de CO₂ |

Citirile CO₂ sunt colorate după gravitate, ca să puteți citi calitatea aerului dintr-o privire. Modul întunecat folosește nuanțe mai deschise ale acelorași culori:

| Nivel | Interval CO₂ (ppm) | Culoare |
|------|-----------------|-------|
| Bună | < 1000 | Verde |
| Închisă | < 2000 | Chihlimbariu |
| Slabă | < 5000 | Portocaliu |
| Nesigură | < 30000 | Roșu |
| Evacuați | ≥ 30000 | Roșu închis |

![Citiri ale calității aerului cu gravitatea CO₂ colorată](../../assets/screenshots/node-metrics_air_quality.png)

Rândul **Metrici ai calității aerului** este mereu listat pe ecranul de detalii al nodului; butonul său de grafic apare odată ce nodul a raportat telemetria calității aerului. Din vizualizarea calității aerului puteți:

- Alege un **interval de timp** pentru grafice. Citirile de particule au o axă comună, scalată astfel încât valorile zero să rămână vizibile, iar CO₂ are propria axă, în dreapta, ca să nu le aplatizeze.
- Filtrați cu **cipuri de indicatori** — se afișează doar indicatorii care au date. Cât timp jurnalul are un AQI, graficul pornește de la indici și CO₂, iar citirile de particule rămân în afara graficului și din intrările de jurnal care au AQI. Cu AQI, VOC, NOx sau CO₂ singure în grafic, benzile lor de gravitate umbresc fundalul. Un cip pe care îl activați sau dezactivați rămâne așa la următoarea deschidere a vizualizării; cipurile din legenda graficului Environment funcționează la fel.
- Atinge cardul **AQI**, **Indicele VOC** sau **Indicele NOx** de pe ecranul de detalii al nodului pentru a deschide legenda sa.
- **Reîmprospătați / solicitați** cea mai recentă telemetrie a calității aerului.
- **Exportați în CSV** pentru analiză într-o foaie de calcul.

Consultați [Telemetrie și senzori](telemetry-and-sensors) pentru hardware-ul compatibil al calității aerului.

## Calitatea semnalului

Informații despre calitatea semnalului radio:

| Metrică | Descriere |
|--------|-------------|
| SNR | Raportul semnal-zgomot (cu cât mai mare, cu atât mai bine) |
| RSSI | Indicatorul puterii semnalului recepționat (cu cât mai aproape de 0, cu atât mai bine) |
| Nivelul zgomotului | Zgomotul RF de fond local, în dBm (cu cât mai negativ, cu atât mai liniștit) |

### Referința calității semnalului

Calitatea semnalului este evaluată după **SNR față de pragul de demodulare al prefixului modemului LoRa activ**, nu după praguri fixe — un anumit SNR înseamnă lucruri diferite pe prefixe diferite (de exemplu, −16 dB este evaluat Bun pe Long Fast, dar Niciun pe Short Fast). Când sunt disponibile atât RSSI, cât și o citire a nivelului zgomotului, aplicația evaluează și diferența lor față de limita prefixului și folosește evaluarea mai slabă. În caz contrar, RSSI este doar informativ. În tabel, *limita* este limita SNR a prefixului.

| Calitate | Criterii |
|---------|---------|
| Bună | SNR peste limita prefixului |
| Acceptabilă | cu mai puțin de 5,5 dB sub limită |
| Slabă | între 5,5 dB și 7,5 dB sub limită |
| Niciuna | cu mai mult de 7,5 dB sub limită |

Consultați [Înțelegerea indicatorului de semnal](signal-meter) pentru explicația completă.

Statisticile locale ale nodului conectat se afișează și în Signal Quality, când sunt disponibile. Aceste jurnale includ nivelul de zgomot, contoare de trafic, contoare de releu, numărul nodurilor online și timpul de funcționare. Graficul nivelului de zgomot folosește o linie de referință punctată la −85 dBm, ca să ajute la identificarea unui mediu RF aglomerat. Acolo unde se reprezintă SNR, liniile etichetate marchează unde încep evaluările Good, Fair și Bad pentru presetarea dvs. LoRa.

- **Solicitați** — cereți nodului conectat un raport nou de telemetrie cu statisticile locale
- **Ștergeți** — eliminați jurnalele statisticilor locale pentru acel nod
- **Salvați** — exportați istoricul vizibil al statisticilor locale în CSV

## Metrici de alimentare

Telemetrie de gestionare a energiei (necesită senzor INA sau hardware compatibil):

| Metrică | Descriere |
|--------|-------------|
| Tensiune | Citirea tensiunii pe canal |
| Curent | Consumul pe canal, în miliamperi |

Ecranul de detalii al nodului arată un card pentru fiecare canal care a raportat date, până la opt, sub numele pe care i l-ați dat canalului sau sub **Canalul** *N*. Un canal care a raportat doar tensiune sau doar curent arată doar acea citire. Pictograma de grafic de pe rândul **Metrici de alimentare** deschide ecranul cu grafice. Acesta listează un cip pentru fiecare canal care a raportat date, până la opt, și afișează grafic canalul selectat. Folosiți câmpul de etichetă de sub cipuri pentru a da unui canal un nume propriu, de exemplu Solar sau Baterie. Aplicația nu calculează o valoare în wați din tensiune și curent.

## Traceroute

Traceroute arată drumul pe care îl parcurge un mesaj prin mesh:

1. Din secțiunea **Telemetrie** a ecranului de detalii al nodului, atingeți butonul de reîmprospătare de pe rândul **Traceroute**. Nu puteți face traceroute către propriul nod. Aplicația trimite cel mult un traceroute la fiecare 10 secunde, către orice nod, iar **Trasează ruta** din meniul de ținere apăsată al listei de noduri folosește aceeași pauză.
2. Aplicația trimite o cerere de traceroute către nodul-țintă. Cererea afișează **Se așteaptă răspunsul** în istoric până se încheie.
3. Rezultatele arată fiecare hop cu SNR-ul său.

Inelul de pe butonul de traceroute arată câte secunde mai sunt până la următoarea cerere permisă, iar **Trasează ruta** din lista de noduri afișează **Trasează ruta în** *N* **s** pe durata aceleiași așteptări.

### Citirea rezultatelor traceroute

Un traceroute este o dus-întors, deci fiecare rezultat salvat are un număr de hop-uri în fiecare direcție, **Hop-uri înainte** și **Hop-uri înapoi**, plus timpul **Dus-întors** în secunde. Un rezultat marcat **Direct** a ajuns la nodul-țintă fără niciun releu între ele. Atingeți un rezultat pentru a citi ruta trasată spre destinație și ruta trasată înapoi spre dvs., cu SNR-ul fiecărui hop. Această vizualizare oferă **Vizualizare pe hartă**, care desenează același drum, cu ruta spre destinație continuă și ruta înapoi spre dvs. punctată, atât timp cât nodurile de start și de destinație au partajat o poziție.

Un releu care nu și-a înregistrat singur numele în rută apare ca **Hop necunoscut**, iar un releu despre care nodul dvs. nu are nicio evidență apare cu ID-ul nodului, de exemplu `!a1b2c3d4`. Un hop al cărui nod a fost auzit ultima dată prin MQTT este marcat `(MQTT)`.

Istoricul păstrează și traceroute-urile pe care aplicația aceasta nu le-a cerut:

- **Observat** marchează un răspuns de la acest nod la o cerere făcută în altă parte, de exemplu una pornită de pe ecranul propriu al nodului dvs. Are numărul de hop-uri, dar nu timp dus-întors, iar punctele sale de pe grafic sunt inele goale.
- **Trasat de** *nod* marchează un traceroute pe care nodul respectiv l-a făcut către al dvs. Arată ruta de intrare cu SNR-ul fiecărui hop, dar fără ruta de întoarcere, fără timp dus-întors și fără hartă, și nu apare pe grafic.

Un rezultat marcat **Fără răspuns** înseamnă că nodul-țintă nu a răspuns în două minute sau că mesh-ul a raportat că cererea nu a putut fi livrată. Nodul-țintă poate fi în afara razei, adormit sau configurat să nu răspundă. Așteptați să treacă pauza de 10 secunde și reîncercați; dacă eșuează în continuare, trimiteți mai întâi un mesaj direct, pentru a confirma că nodul poate fi accesat.

Un rezultat marcat **Limitat de frecvență** înseamnă că nodul dvs. a refuzat cererea, deoarece trimite un traceroute la fiecare 10 secunde. Așteptați pauza și reîncercați.

## Jurnalul poziției

Pictograma de grafic de pe rândul **Poziție** deschide istoricul poziției nodului: traseul său pe hartă și o listă cu fiecare raport de poziție, cu latitudine, longitudine, sateliții în vedere, altitudine, viteză, direcție și marcă de timp. Din bara aplicației puteți:

- **Exportați GPX** pentru a salva traseul ca fișier GPX. Rapoartele fără fix GPS sunt excluse.
- Salvați lista în CSV.
- **Ștergeți** traseul înregistrat, după confirmare. Aceasta nu poate fi anulată.
- Cereți unui nod de la distanță o poziție nouă.

## Informații despre vecini

Arată ce noduri poate auzi direct un anumit nod, util pentru înțelegerea topologiei mesh-ului. Rândul **Informații despre vecini** apare odată ce lista de vecini a nodului respectiv a ajuns la aplicație sau cât timp modulul este activat pentru nodul dvs. conectat. Jurnalul său reprezintă grafic numărul de vecini și SNR-ul mediu din fiecare raport și listează fiecare raport, precum și fiecare cerere care nu a primit răspuns. Consultați [Descoperirea locală a mesh-ului](discovery#informații-despre-vecini) pentru activarea modulului.

## Metrici ai gazdei

Nodurile care rulează MT_SW pe o gazdă Linux, cum este un Raspberry Pi, raportează starea gazdei — memoria liberă, spațiul liber pe disc, mediile de încărcare pe unu, cinci și cincisprezece minute și de cât timp funcționează gazda. O bară de încărcare este plină la o încărcare de 1,00. Rândul **Host Metrics** este mereu listat; butonul lui de grafic apare după ce nodul le-a raportat.

## Metrici PAX

Un nod care rulează modulul contor PAX raportează câte dispozitive Wi-Fi și Bluetooth a văzut în apropiere, ca estimare a mărimii mulțimii, și reprezintă grafic cele două numărări alături de totalul lor. Rândul **Metrici PAX** este mereu listat; butonul său de grafic apare odată ce un nod le-a raportat. Numărările se referă la dispozitive, nu la persoane.

## Subiecte înrudite

- [Noduri](nodes) — lista de noduri, filtrarea și sortarea
- [Telemetrie și senzori](telemetry-and-sensors) — senzorii acceptați și configurarea
- [Indicatorul de semnal](signal-meter) — cum se calculează calitatea semnalului din SNR și RSSI
- [Descoperirea locală a mesh-ului](discovery) — detalii despre traceroute și informațiile despre vecini
- [Unități și regiune](units-and-locale) — formatele de afișare a temperaturii, distanței și vitezei
