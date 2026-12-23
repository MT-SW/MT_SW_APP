---
title: Jedinice, mjerenja i jezična postavka
parent: Korisnički priručnik
nav_order: 16
last_updated: 2026-10-21
description: How the app formats temperature, distance, speed, and other measurements based on your device locale.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Jedinice, mjerenja i jezična postavka

Aplikacija MT_SW automatski prikazuje temperature, udaljenosti, brzine i vremena u jedinicama koje je Vaš uređaj postavljen da koristi. Ako postavke Vašeg uređaja ne mogu prikazati jedinice koje želite, postavka **Jedinice** u aplikaciji ih nadjačava.

## Kako radi

Čvorovi mreže uvijek šalju podatke u **metričkim jedinicama** (metri, °C, m/s, hPa itd.). Kad aplikacija primi te podatke, pretvara ih i prikazuje u sustavu jedinica koji određuje jezična postavka Vašeg uređaja.

Na Androidu se Vaše postavke mjerenja određuju prema sustavnim postavkama **Jezik i regija**. Na računalu (JVM) aplikacija koristi zadanu `Locale` vrijednost JVM-a.

Jedinice slijede **regiju** Vašeg uređaja, a ne jezik prikaza. Jednostavni jezici — kao **Engleski** u postavci jezika same aplikacije ili u jeziku po aplikaciji na Androidu — zadržavaju regiju koju je postavio Vaš uređaj. Izbor koji ima vlastitu regiju, kao **Engleski (Kanada)**, nadjačava je i donosi jedinice te regije sa sobom. Na Androidu 16+ sustavna postavka **Sustav mjera** nadjačava regiju za udaljenost, brzinu i ostala mjerenja — ali ne za temperaturu, koja i dalje slijedi regiju.

> 💡 **Savjet:** Zadano ništa ne treba podešavati — promijenite sustavne postavke mjera i svaki zaslon u MT_SW se sam ažurira. Ako Vaš uređaj nema ispravnu postavku regije ili mjera (neke izvedbe proizvođača je nemaju), u aplikaciji postavite **Postavke → Jedinice**.

## Zaslon čvora je zaseban

**Postavke → Konfiguracija uređaja → Zaslon → Jedinice zaslona** konfigurira zaslon na čvoru, a ne aplikaciju. Postavka **12-satni sat** također to radi, i obje vrijede samo za zaslon čvora. Temperatura na tom zaslonu ima vlastitu postavku, **Prikaz u Fahrenheitima**, na modulu Telemetrija čvora. Pogledajte [referencu modula Telemetrija](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) na meshtastic.org.

Ako popis čvorova u Vašoj aplikaciji prikazuje milje, a zaslon čvora kilometre, razlog je to što se te dvije stvari postavljaju na različitim mjestima. Promjena postavke čvora nikad ne mijenja ono što aplikacija prikazuje. Za mogućnosti na strani uređaja pogledajte vodič [Konfiguracija zaslona](https://meshtastic.org/docs/configuration/radio/display) na meshtastic.org.

## Temperatura

Vrijednosti temperature sa senzora okoline šalju se kao **°C** i prikazuju se prema postavci jedinice temperature Vašeg uređaja.

![Mjerenja okoline s temperaturom](../../assets/screenshots/nodes_environment_metrics.png)

| Vaša postavka | Vi vidite |
|---|---|
| Celzijus | 22°C |
| Fahrenheit | 72°F |

Ovo utječe na sve prikaze temperature u aplikaciji: telemetriju okoline čvora, temperaturu tla, rosište i osi grafikona telemetrije.

Temperatura slijedi **postavku temperature** Vaše jezične postavke, neovisno o sustavu udaljenosti. Jezične postavke koje miješaju sustave rade ispravno — telefon u Velikoj Britaniji prikazuje milje za udaljenost, ali **°C** za temperaturu. Na Androidu 14+ postavka **Temperatura** u regionalnim postavkama (Postavke → Sustav → Jezici → Regionalne postavke) nadjačava zadanu vrijednost jezične postavke.

## Udaljenost i nadmorska visina

Udaljenosti između čvorova i GPS nadmorske visine šalju se kao **metri** i automatski se skaliraju i pretvaraju.

![Prikaz podataka o udaljenosti](../../assets/screenshots/nodes_distance_info.png)

| Vaša postavka | Kratka udaljenost | Velika udaljenost | Nadmorska visina |
|---|---|---|---|
| Metrički | 350 m | 2,5 km | 1.200 m |
| Imperijalni (SAD) | 1.148 ft | 1,6 mi | 3.937 ft |

Aplikacija koristi prirodno skaliranje — kratke udaljenosti ostaju u metrima ili stopama, a dulje se automatski prebacuju na kilometre ili milje.

### Gdje se ovo prikazuje

- **Popis čvorova** — udaljenost i smjer do svakog čvora
- **Pojedinosti čvora** — nadmorska visina, udaljenost od Vašeg položaja
- **Karta** — udaljenosti do točaka, udaljenosti skokova praćenja rute
- **Kompas** — udaljenost do odabranog čvora

## Brzina

Brzina GPS-a po tlu prikazuje se u jedinici brzine koju preferira Vaša jezična postavka.

| Vaša postavka | Vi vidite |
|---|---|
| Metrički | 12 km/h |
| Imperijalni (SAD) | 7 mph |

## Vjetar

Brzinu vjetra, udare i zatišja senzor šalje kao **m/s**, a za prikaz se pretvaraju — aplikacija prikazuje jedinicu koju vremenske prognoze koriste u Vašoj regiji, a ne sirovu jedinicu senzora.

| Vaša postavka | Vi vidite |
|---|---|
| Metrički | 18,0 km/h |
| Imperijalni (SAD) | 11,2 mph |

Sve tri vrijednosti prikazuju se u istoj jedinici gdje god se pojave: u odjeljku okoline na Pojedinostima čvora, u dnevniku telemetrije okoline i na grafikonima.

## Težina

Očitanja s povezane vage šalju se u **kg** i pretvaraju se za prikaz.

| Vaša postavka | Vi vidite |
|---|---|
| Metrički | 1,50 kg |
| Imperijalni (SAD) | 3,31 lb |

## Oborine

Mjerenja oborina (zbroji za 1 sat i 24 sata) šalju se kao **mm** i pretvaraju se za prikaz.

| Vaša postavka | Vi vidite |
|---|---|
| Metrički | 12,0 mm |
| Imperijalni (SAD) | 0,47 in |

## Jedinice koje se nikad ne mijenjaju

Neke jedinice su međunarodni standardi i prikazuju se jednako bez obzira na jezičnu postavku:

| Mjerenje | Jedinica | Zašto |
|---|---|---|
| Atmosferski tlak | hPa | Međunarodni meteorološki standard |
| Smjer / azimut | ° (stupnjevi) | Univerzalna navigacijska konvencija |
| Zračenje | µR/h | Standardna jedinica dozimetrije |
| GPS koordinate | decimalni stupnjevi | Univerzalni geografski standard |
| Vlažnost, baterija, vlaga tla | % | Univerzalno |
| Veličine podataka i brzine prijenosa | B, kB, MB, GB (decimalno: 1 MB je 1.000.000 bajtova) | Odgovara brojkama pohrane koje Android prikazuje; sam broj slijedi formatiranje Vaše jezične postavke |

## Datum i vrijeme

Sve vremenske oznake u aplikaciji — zadnje viđen, vremena poruka, dnevnici telemetrije, osi grafikona — slijede postavke datuma i vremena Vašeg uređaja.

| Postavka | Što kontrolira | Primjer |
|---|---|---|
| **24-satno vrijeme** | Oblik sata | 14:30 naspram 2:30 PM |
| **Format datuma** | Redoslijed datuma | 09.05.2026 naspram 05.09.2026 |

Aplikacija također koristi **relativno vrijeme** gdje ima smisla — na primjer „prije 5 min” ili „prije 2 sata” na popisu čvorova — što se automatski prilagođava jeziku Vašeg uređaja.

## Promjena sustava mjera

Zadano aplikacija slijedi Vaš uređaj, a Vaš sustav mjera (metrički ili imperijalni) vezan je uz postavku regije:

1. Otvorite **Postavke Androida → Sustav → Jezik i regija**
2. Promijenite **Regiju**
3. Vratite se u MT_SW — vrijednosti se odmah ažuriraju

Na Androidu 16+ sustavna postavka **Sustav mjera** nadjačava regiju za udaljenost, brzinu i ostala mjerenja — ali ne za temperaturu. Temperatura se određuje zasebno, a na Androidu 14+ je možete nadjačati samostalno pod **Regionalne postavke → Temperatura**.

Nisu sve engleske regije u potpunosti metričke. **Engleski (Ujedinjeno Kraljevstvo)** za udaljenost koristi milje i stope, pa popis čvorova prikazuje milje, a nadmorsku visinu u stopama. Za metričke udaljenosti postavite postavku **Jedinice** u aplikaciji na Metrički (pogledajte [Nadjačavanje jedinica u aplikaciji](#nadjačavanje-jedinica-u-aplikaciji)), ili odaberite potpuno metričku regiju kao Engleski (Kanada), Engleski (Irska) ili Engleski (Novi Zeland).

Neki telefoni uopće ne nude izbornik **Regionalne postavke** i navode samo engleski (Sjedinjene Američke Države). Na takvim uređajima koristite postavku **Jedinice** u aplikaciji (pogledajte [Nadjačavanje jedinica u aplikaciji](#nadjačavanje-jedinica-u-aplikaciji)).

### Nadjačavanje jedinica u aplikaciji

Nisu svi uređaji u stanju prikazati svaku postavku — neke izvedbe proizvođača uopće nemaju regionalne postavke, neke nude samo jednu englesku varijantu, a regije Velike Britanije su imperijalne za udaljenost, čak i ako biste radije nadmorsku visinu čitali u metrima. Za te slučajeve aplikacija ima vlastiti prekidač:

1. U MT_SW otvorite **Postavke → Jedinice**
2. Odaberite **Zadano u sustavu**, **Metrički** ili **Imperijalni**
3. Svaki zaslon se odmah ažurira — nije potrebno ponovno pokretanje

**Zadano u sustavu** slijedi regiju i postavke mjera Vašeg telefona ili računala. Prisilno **Metrički** ili **Imperijalni** primjenjuje se na sve, uključujući temperaturu (metrički → °C, imperijalni → °F), čak i kad sustavne regionalne postavke kažu drugačije. Postavka postoji i na Androidu i na računalu.

## Povezane teme

- [Mjerenja čvora](node-metrics) — gdje se prikazuju temperatura, udaljenost i vrijednosti senzora
- [Telemetrija i senzori](telemetry-and-sensors) — senzori koji proizvode ova mjerenja
- [Mjerenja i oblikovanje](../developer/measurement) — referenca za programere o uslužnim funkcijama oblikovanja
- [Postavke — Uređaj i korisnik](settings-radio-user) — konfiguracija zaslona koja postavlja jedinice na zaslonu čvora
- [Konfiguracija zaslona](https://meshtastic.org/docs/configuration/radio/display) — jedinice, sat i postavke kompasa za zaslon čvora, na meshtastic.org
