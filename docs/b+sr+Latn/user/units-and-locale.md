---
title: Jedinice, mere i lokalitet
parent: Uputstvo za korisnika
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

# Jedinice, mere i lokalitet

Aplikacija MT_SW automatski prikazuje temperature, rastojanja, brzine i vreme u jedinicama koje je vaš uređaj podešen da koristi. Ako podešavanja vašeg uređaja ne mogu da izraze jedinice koje želite, podešavanje **Jedinice** u aplikaciji ih prepisuje.

## Kako radi

Čvorovi mreže uvek šalju podatke u **metričkim jedinicama** (metri, °C, m/s, hPa itd.). Kada aplikacija primi te podatke, pretvara ih i prikazuje vrednosti u sistemu jedinica koji određuje lokalitet vašeg uređaja.

Na Android-u, vaša podešavanja mera određuju sistemska podešavanja **Jezik i region**. Na računaru (JVM) aplikacija koristi podrazumevani `Locale` JVM-a.

Jedinice prate **region** vašeg uređaja, a ne jezik prikaza. Obični jezici — kao **engleski** u podešavanju jezika same aplikacije ili u Android-ovom jeziku po aplikaciji — zadržavaju region koji je podešen na uređaju. Izbor koji imenuje sopstveni region, kao **engleski (Kanada)**, ga prepisuje i donosi jedinice tog regiona. Na Android-u 16+, sistemsko podešavanje **Sistem mera** prepisuje region za rastojanje, brzinu i ostale mere — ali ne za temperaturu, koja i dalje prati region.

> 💡 **Savet:** Podrazumevano nema šta da se podešava — promenite sistemska podešavanja mera i svaki ekran u MT_SW se sam ažurira. Ako vaš uređaj ne nudi ispravno podešavanje regiona ili mera (neke verzije proizvođača to nemaju), podesite **Podešavanja → Jedinice** u aplikaciji.

## Ekran samog čvora je poseban

**Podešavanja → Konfiguracija uređaja → Prikaz → Jedinice prikaza** podešava ekran na čvoru, a ne aplikaciju. **Sat od 12 sati** radi isto, i oba važe samo za prikaz na čvoru. Temperatura na tom ekranu ima svoje podešavanje, **Prikaz u Farenhajtu**, u modulu Telemetrija čvora. Vidite [referencu modula Telemetrija](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) na meshtastic.org.

Ako spisak čvorova u aplikaciji prikazuje milje, a ekran čvora prikazuje kilometre, razlog je u tome što se dva podešavaju na različitim mestima. Promena podešavanja čvora nikad ne menja ono što aplikacija prikazuje. Vidite vodič [Konfiguracija prikaza](https://meshtastic.org/docs/configuration/radio/display) na meshtastic.org za opcije na strani uređaja.

## Temperatura

Vrednosti temperature sa senzora okoline šalju se kao **°C** i prikazuju se prema podešavanju temperaturne jedinice vašeg uređaja.

![Metrike okoline sa temperaturom](../../assets/screenshots/nodes_environment_metrics.png)

| Vaše podešavanje | Vidite |
|---|---|
| Celzijus | 22°C |
| Farenhajt | 72°F |

Ovo utiče na sve prikaze temperature u aplikaciji: telemetriju okoline čvora, temperaturu zemljišta, tačku rose i ose grafikona telemetrije.

Temperatura prati **podešavanje temperature** vašeg lokaliteta, nezavisno od sistema rastojanja. Lokaliteti koji mešaju sisteme rade ispravno — telefon iz Velike Britanije prikazuje milje za rastojanje, ali **°C** za temperaturu. Na Android-u 14+, regionalno podešavanje **Temperatura** (Podešavanja → Sistem → Jezici → Regionalna podešavanja) prepisuje podrazumevano za lokalitet.

## Rastojanje i nadmorska visina

Rastojanja između čvorova i GPS visine šalju se kao **metri** i automatski se skaliraju i pretvaraju.

![Prikaz informacija o rastojanju](../../assets/screenshots/nodes_distance_info.png)

| Vaše podešavanje | Malo rastojanje | Veliko rastojanje | Nadmorska visina |
|---|---|---|---|
| Metričke | 350 m | 2,5 km | 1.200 m |
| Imperijalne (SAD) | 1.148 ft | 1,6 mi | 3.937 ft |

Aplikacija koristi prirodno skaliranje — kratka rastojanja ostaju u metrima ili stopama, a duža automatski prelaze na kilometre ili milje.

### Gde se ovo pojavljuje

- **Spisak čvorova** — rastojanje i smer do svakog čvora
- **Detalji čvora** — nadmorska visina, rastojanje od vašeg položaja
- **Mapa** — rastojanja do tačaka, rastojanja skokova pri trasiranju putanje
- **Kompas** — rastojanje do izabranog čvora

## Brzina

Brzina GPS-a po zemlji prikazuje se u brzinskoj jedinici koju lokalitet preferira.

| Vaše podešavanje | Vidite |
|---|---|
| Metričke | 12 km/h |
| Imperijalne (SAD) | 7 mph |

## Vetar

Brzina vetra, nalet i zatišje šalju se sa senzora kao **m/s** i pretvaraju se za prikaz — aplikacija pokazuje jedinicu koju vremenske prognoze koriste u vašem regionu, a ne sirovu jedinicu senzora.

| Vaše podešavanje | Vidite |
|---|---|
| Metričke | 18,0 km/h |
| Imperijalne (SAD) | 11,2 mph |

Sve tri se čitaju u istoj jedinici gde god se pojave: u odeljku okoline na detaljima čvora, u dnevniku telemetrije okoline i na grafikonima.

## Težina

Očitavanja sa povezane vage šalju se u **kg** i pretvaraju se za prikaz.

| Vaše podešavanje | Vidite |
|---|---|
| Metričke | 1,50 kg |
| Imperijalne (SAD) | 3,31 lb |

## Padavine

Merenja padavina (zbirovi za 1 sat i 24 sata) šalju se kao **mm** i pretvaraju se za prikaz.

| Vaše podešavanje | Vidite |
|---|---|
| Metričke | 12,0 mm |
| Imperijalne (SAD) | 0,47 in |

## Jedinice koje se nikad ne menjaju

Neke jedinice su međunarodni standardi i prikazuju se jednako bez obzira na lokalitet:

| Mera | Jedinica | Zašto |
|---|---|---|
| Atmosferski pritisak | hPa | Međunarodni meteorološki standard |
| Smer / pravac | ° (stepeni) | Opšta navigacijska konvencija |
| Zračenje | µR/h | Standardna jedinica dozimetrije |
| GPS koordinate | decimalni stepeni | Opšti geografski standard |
| Vlažnost, baterija, vlažnost zemljišta | % | Opšta |
| Veličine podataka i brzine prenosa | B, kB, MB, GB (dekadno: 1 MB je 1.000.000 bajtova) | Odgovara količinama memorije koje prikazuje Android; sam broj prati formatiranje lokaliteta |

## Datum i vreme

Svi vremenski žigovi u aplikaciji — poslednji prijem, vremena poruka, dnevnici telemetrije, ose grafikona — prate podešavanja datuma i vremena vašeg uređaja.

| Podešavanje | Šta kontroliše | Primer |
|---|---|---|
| **24-časovno vreme** | Format sata | 14:30 naspram 2:30 PM |
| **Format datuma** | Redosled datuma | 09/05/2026 naspram 05/09/2026 |

Aplikacija takođe koristi **relativno vreme** gde ima smisla — na primer „pre 5 min." ili „pre 2 sata" na spisku čvorova — što se automatski prilagođava jeziku vašeg uređaja.

## Promena sistema mera

Podrazumevano aplikacija prati vaš uređaj, a sistem mera (metrički ili imperijalni) vezan je za podešavanje regiona:

1. Otvorite **Android podešavanja → Sistem → Jezik i region**
2. Promenite **Region**
3. Vratite se u MT_SW — vrednosti se odmah ažuriraju

Na Android-u 16+, sistemsko podešavanje **Sistem mera** prepisuje region za rastojanje, brzinu i ostale mere — ali ne za temperaturu. Temperatura se razrešava posebno, a na Android-u 14+ je prepisujete sami pod **Regionalna podešavanja → Temperatura**.

Nije svaki engleski region u potpunosti metričan. **Engleski (Ujedinjeno Kraljevstvo)** koristi milje i stope za rastojanje, pa spisak čvorova prikazuje milje, a nadmorsku visinu u stopama. Za metrička rastojanja podesite u aplikaciji **Jedinice** na Metričke (vidite [Prepisivanje jedinica u aplikaciji](#prepisivanje-jedinica-u-aplikaciji)), ili izaberite potpuno metrički region kao engleski (Kanada), engleski (Irska) ili engleski (Novi Zeland).

Neki telefoni uopšte ne nude meni **Regionalna podešavanja** i navode samo engleski (Sjedinjene Države). Na tim uređajima koristite podešavanje **Jedinice** u aplikaciji (vidite [Prepisivanje jedinica u aplikaciji](#prepisivanje-jedinica-u-aplikaciji)).

### Prepisivanje jedinica u aplikaciji

Ne može svaki uređaj da izrazi svaku preferenciju — neke verzije proizvođača uopšte nemaju regionalna podešavanja, neke nude samo jednu englesku varijantu, a regioni Velike Britanije su imperijalni za rastojanje čak i ako biste radije nadmorsku visinu čitali u metrima. Za te slučajeve aplikacija ima sopstveni prekidač:

1. U MT_SW otvorite **Podešavanja → Jedinice**
2. Izaberite **Podrazumevano iz sistema**, **Metričke** ili **Imperijalne**
3. Svaki ekran se odmah ažurira — nije potrebno ponovno pokretanje

**Podrazumevano iz sistema** prati podešavanja regiona i mera vašeg telefona ili računara. Prinudno **Metričke** ili **Imperijalne** primenjuje se na
sve, uključujući temperaturu (metričke → °C, imperijalne → °F), čak i tamo gde sistemska regionalna podešavanja kažu drugačije. Podešavanje postoji i na Android-u i na računaru.

## Povezane teme

- [Metrike čvora](node-metrics) — gde se prikazuju temperatura, rastojanje i vrednosti senzora
- [Telemetrija i senzori](telemetry-and-sensors) — senzori koji daju ova merenja
- [Merenje i formatiranje](../developer/measurement) — referenca za programere o alatkama za formatiranje
- [Podešavanja — Uređaj i korisnik](settings-radio-user) — konfiguracija prikaza koja postavlja jedinice na ekranu samog čvora
- [Konfiguracija prikaza](https://meshtastic.org/docs/configuration/radio/display) — jedinice, sat i podešavanja kompasa za ekran samog čvora, na meshtastic.org
