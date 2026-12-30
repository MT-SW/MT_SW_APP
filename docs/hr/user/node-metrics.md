---
title: Mjerenja čvora
parent: Korisnički priručnik
nav_order: 5
last_updated: 2026-12-26
description: Telemetry dashboards for each mesh node — device health, environment sensors, air quality, signal quality, power, traceroute, and position history.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Mjerenja čvora

Zaslon pojedinosti čvora pruža sveobuhvatnu telemetriju i mjerenja za svaki čvor u Vašoj mreži.

## Pregled mjerenja

1. Idite na **Čvorovi**.
2. Dodirnite čvor koji želite pregledati.
3. Pomaknite se do odjeljka **Telemetrija** i pronađite kategoriju koja Vas zanima — **Kvaliteta signala**, **Mjerenja uređaja**, **Mjerenja okoline**, **Mjerenja kvalitete zraka**, **Mjerenja snage**, **Položaj** i ostale.
4. Dodirnite gumb za osvježavanje u retku da zatražite od čvora svježe očitanje. Gumb s grafikonom pored njega otvara povijest te kategorije i pojavljuje se tek kad je čvor javio tu vrstu telemetrije.

![Pojedinosti čvora — lokalni uređaj](../../assets/screenshots/nodes_detail_local.png)

Redak **Položaj** se proširuje i prikazuje podatke o lokaciji za čvorove koji dijele GPS:

![Sadržaj položaja u retku](../../assets/screenshots/nodes_position.png)

> ℹ️ **Napomena:** Mjerenja su dostupna samo kad ih je javio udaljeni čvor. Mjerenja se ažuriraju prema intervalima postavljenim u telemetrijskim postavkama svakog čvora.

## Mjerenja uređaja

Osnovne operativne informacije koje javlja svaki čvor:

| Mjerenje | Opis |
|--------|-------------|
| Razina baterije | Trenutačni postotak baterije |
| Napon | Očitanje napona baterije |
| ChUtil | Postotak lokalnog vremena u zraku koji se koristi |
| AirUtil | Postotak zadnjeg sata koji je čvor proveo odašiljajući |
| Vrijeme rada | Vrijeme od zadnjeg ponovnog pokretanja |

Mjerenja uređaja nemaju kartice na zaslonu pojedinosti čvora. Za otvaranje zaslona Mjerenja uređaja upotrijebite gumb s grafikonom u njegovom retku; tamo se razina baterije, napon, ChUtil i AirUtil crtaju kroz vrijeme, a svako očitanje — uključujući vrijeme rada — navedeno je s vremenskom oznakom ispod. Na vrhu zaslona odaberite vremenski okvir, a ikonom za spremanje na traci aplikacije izvezite vidljivu povijest kao CSV.

Grafovi, popisi i izvozi telemetrije obuhvaćaju najnovijih 10.000 očitanja koja zapisnik paketa čuva za čvor. Nakon toga **Sve** to kaže ispod vremenskih razdoblja.

> 💡 **Savjet:** Tamo gdje kategorija prikazuje kartice (Okoliš, Kvaliteta zraka i Snaga) dodirnite i držite karticu da biste kopirali njezinu vrijednost u međuspremnik. Na zaslonu grafa raširite prste za zumiranje vremenske osi. Prekid u liniji znači da je čvor bio tih duže nego obično, a točka je očitanje s prekidom s obje strane.

## Mjerenja okoline

Podaci senzora okoline (potreban kompatibilan hardver):

| Mjerenje | Primjeri senzora |
|--------|-----------------|
| Temperatura | BME280, BME680, SHT31 |
| Vlažnost | BME280, BME680, SHT31 |
| Atmosferski tlak | BME280, BMP280 |
| Otpor plina | BME680 |
| IAQ (kvaliteta zraka) | BME680 |

Mjerenja okoliša prikazuju se kroz vrijeme, jedan graf po mjernoj jedinici, složeno: temperatura, vlažnost, tlak i svako drugo očitanje koje čvor šalje dobivaju vlastiti graf s jedinicom na osi Y. Vlažnost i vlažnost tla kreću se od 0 do 100 %. Mjerna jedinica bez podataka nema graf. Otpor plina mjeri se u kΩ i isključen je dok čvor prijavljuje IAQ, koji se iz njega izvodi. Dodirnite njegov čip da ga prikažete.

Indeks **IAQ (kvaliteta zraka u zatvorenom)** na BME680 je jedna vrijednost od 0 do 500+, izvedena iz otpora plina, prikazana na ljestvici od sedam razina. Svaka razina ima boju i oznaku:

| IAQ | Oznaka |
|-----|-------|
| 0–50 | Odlično |
| 51–100 | Dobro |
| 101–150 | Blago onečišćeno |
| 151–200 | Umjereno onečišćeno |
| 201–250 | Jako onečišćeno |
| 251–350 | Ozbiljno onečišćeno |
| 351 i više | Izuzetno onečišćeno |

Graf IAQ-a zasjenjuje ove pojaseve iza linije.

Na zaslonu pojedinosti čvora pločica **IAQ** prethodi očitanjima okoline. Prikazuje vrijednost s oznakom razine, kao **120 (Blago onečišćeno)**, u boji te razine, uz gradijentnu traku koja pokazuje gdje vrijednost pada na ljestvici. Dodirnite je da otvorite legendu.

![Legenda IAQ-a s popisom sedam razina i njihovim bojama](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Savjet:** Mjerenja okoline zahtijevaju senzor spojen na udaljeni čvor. Ne javljaju svi čvorovi podatke o okolini. Za cijeli popis podržanih senzora pogledajte [Telemetrija i senzori](telemetry-and-sensors).

## Mjerenja kvalitete zraka

Kvaliteta zraka je zaseban prikaz mjerenja za čvorove opremljene senzorom čestica, indeksom plina ili CO₂. Odvojen je **od očitanja IAQ BME680** navedenog pod Mjerenja okoline — IAQ je jedan indeks izveden iz otpora plina, a prikaz kvalitete zraka crta mjerenja čestica, VOC-a, NOx-a i CO₂.

Indeksi dolaze prvi, zatim CO₂, zatim sirova očitanja čestica: AQI, VOC indeks, NOx indeks, CO₂, PM2.5, PM1.0, PM10.

| Mjerenje | Jedinica | Opis |
|--------|------|-------------|
| AQI | EPA indeks | EPA **NowCast** AQI izračunat iz nedavne povijesti PM2.5 čvora, s oznakom ozbiljnosti u boji i gradijentnom trakom. Očitanja se, kao i kod EPA-e, usrednjuju po satu, a AQI se prikazuje dok 2 od zadnja 3 sata imaju očitanje. |
| VOC indeks | 1–500 | Sensirion VOC indeks (SGP40, SGP41, SEN5x): **Normalno** do 100, **Umjereno** do 250, **Visoko** do 400, **Vrlo visoko** iznad, s gradijentnom trakom |
| NOx indeks | 1–500 | Sensirion NOx indeks (SGP41, SEN5x): **Normalno** do 20, **Umjereno** do 150, **Visoko** do 300, **Vrlo visoko** iznad, s gradijentnom trakom |
| CO₂ | ppm | Koncentracija ugljikovog dioksida |
| PM2.5 | µg/m³ | Čestice veličine do 2,5 mikrometra |
| PM1.0 | µg/m³ | Čestice veličine do 1,0 mikrometar |
| PM10 | µg/m³ | Čestice veličine do 10 mikrometara |
| Temperatura CO₂ | °C / °F | Temperatura koju javlja sam CO₂ senzor (npr. SCD4x) |
| Vlažnost CO₂ | % | Relativna vlažnost koju javlja CO₂ senzor |

Očitanja CO₂ obojena su prema ozbiljnosti da biste kvalitetu zraka mogli očitati na prvi pogled. Tamni način koristi svjetlije nijanse istih boja:

| Razina | Raspon CO₂ (ppm) | Boja |
|------|-----------------|-------|
| Dobro | < 1000 | Zelena |
| Zagušljivo | < 2000 | Jantarna |
| Loše | < 5000 | Narančasta |
| Nesigurno | < 30000 | Crvena |
| Evakuirati | ≥ 30000 | Tamnocrvena |

![Očitanja kvalitete zraka s bojama ozbiljnosti CO₂](../../assets/screenshots/node-metrics_air_quality.png)

Redak **Mjerenja kvalitete zraka** uvijek je naveden na zaslonu pojedinosti čvora; njegov gumb s grafikonom pojavljuje se tek kad čvor javi telemetriju kvalitete zraka. Iz prikaza kvalitete zraka možete:

- Odabrati **vremenski okvir** za grafikone. Očitanja čestica dijele jednu os podešenu tako da nulta očitanja ostanu vidljiva, a CO₂ ima vlastitu os desno da ih ne ravna.
- Filtrirajte **čipovima mjerenja** — prikazuju se samo mjerenja koja imaju podatke. Dok zapisnik ima AQI, graf počinje s indeksima i CO₂, a očitanja čestica ostaju izvan grafa i izvan unosa zapisnika koji imaju AQI. Kada su sami AQI, VOC, NOx ili CO₂ na grafu, njihovi pojasevi ozbiljnosti zasjenjuju pozadinu. Čip koji uključite ili isključite ostaje takav i sljedeći put kad otvorite prikaz; čipovi legende na grafu okoliša rade na isti način.
- Dodirnuti pločicu **AQI**, **VOC indeks** ili **NOx indeks** na zaslonu pojedinosti čvora da otvorite njezinu legendu.
- **Osvježiti / zatražiti** najnoviju telemetriju kvalitete zraka.
- **Izvesti u CSV** za analizu u tablici.

Pogledajte [Telemetrija i senzori](telemetry-and-sensors) za podržani hardver za kvalitetu zraka.

## Kvaliteta signala

Podaci o kvaliteti radijskog signala:

| Mjerenje | Opis |
|--------|-------------|
| SNR | Odnos signala i šuma (veći je bolji) |
| RSSI | Indikator jačine primljenog signala (bliže 0 je bolje) |
| Razina šuma | Lokalni pozadinski RF šum u dBm (negativnije je tiše) |

### Referenca kvalitete signala

Kvaliteta signala ocjenjuje se prema **SNR-u u odnosu na donju granicu demodulacije aktivnog LoRa modemskog preseta**, a ne prema fiksnim pragovima — dani SNR znači različite stvari na različitim presetima (na primjer, −16 dB se ocjenjuje kao Dobro na Long Fast, ali kao Nema na Short Fast). Kad su dostupni i RSSI i očitanje razine šuma, aplikacija također ocjenjuje njihovu razliku prema ograničenju preseta i koristi lošiju ocjenu. Inače je RSSI samo za prikaz. U tablici, *ograničenje* je SNR ograničenje preseta.

| Kvaliteta | Kriteriji |
|---------|----------|
| Dobra | SNR iznad ograničenja preseta |
| Zadovoljavajuća | manje od 5,5 dB ispod ograničenja |
| Loša | od 5,5 dB do 7,5 dB ispod ograničenja |
| Nema | više od 7,5 dB ispod ograničenja |

Za cjelovito objašnjenje pogledajte [Kako radi mjerač signala](signal-meter).

Lokalna statistika s vašeg povezanog čvora prikazuje se i u Kvaliteti signala kad je dostupna. Ti zapisnici uključuju razinu šuma, brojače prometa, brojače releja, broj čvorova na mreži i vrijeme rada. Graf razine šuma koristi isprekidanu referentnu liniju na −85 dBm koja pomaže prepoznati zauzeto RF okruženje. Gdje se prikazuje SNR, označene linije pokazuju gdje počinju ocjene Dobro, Osrednje i Loše za vaš LoRa preset.

- **Zatraži** — zatražite od povezanog čvora svjež izvještaj telemetrije Lokalne statistike
- **Očisti** — uklanja dnevnike Lokalne statistike za taj čvor
- **Spremi** — izvozi vidljivu povijest Lokalne statistike kao CSV

## Mjerenja snage

Telemetrija upravljanja napajanjem (potreban INA senzor ili kompatibilan hardver):

| Mjerenje | Opis |
|--------|-------------|
| Napon | Očitanje napona po kanalu |
| Struja | Potrošnja po kanalu, u miliamperima |

Zaslon pojedinosti čvora prikazuje karticu za svaki kanal koji je javio podatke, do osam, pod nazivom koji ste dali kanalu ili **Kanal** *N*. Kanal koji je javio samo napon ili samo struju prikazuje samo to očitanje. Gumb s grafikonom na retku **Mjerenja snage** otvara zaslon grafikona. Tu se prikazuje čip za svaki kanal koji je javio podatke, do osam, i crta se onaj koji odaberete. Upotrijebite polje za oznaku ispod čipova da kanalu dodijelite vlastiti naziv, kao što su Solar ili Baterija. Aplikacija ne izračunava snagu u vatima iz napona i struje.

## Praćenje rute

Praćenje rute pokazuje putanju koju poruka prolazi kroz mrežu:

1. U odjeljku **Telemetrija** na zaslonu pojedinosti čvora dodirnite gumb za osvježavanje u retku **Praćenje rute**. Ne možete pratiti rutu do vlastitog čvora. Aplikacija šalje najviše jedno praćenje rute svakih 10 sekundi, bilo kojem čvoru, a **Praćenje rute** u izborniku dugog dodira na popisu čvorova dijeli to čekanje.
2. Aplikacija šalje zahtjev za praćenjem rute ciljnom čvoru. Zahtjev u povijesti glasi **Čeka se odgovor** dok se ne riješi.
3. Rezultati prikazuju svaki skok sa svojim SNR-om.

Prsten na gumbu za praćenje rute pokazuje koliko je sekundi preostalo do sljedećeg dopuštenog zahtjeva, a **Praćenje rute** na popisu čvorova glasi **Praćenje rute za** *N* **s** tijekom istog čekanja.

### Čitanje rezultata praćenja rute

Praćenje rute je put tam i natrag, pa svaki spremljeni rezultat nosi broj skokova u svakom smjeru, **Skokovi naprijed** i **Skokovi natrag**, te vrijeme **Put tam i natrag** u sekundama. Rezultat označen s **Izravno** došao je do cilja bez posrednika. Dodirnite rezultat da pročitate rutu praćenu prema odredištu i rutu praćenu natrag do Vas, sa SNR-om svakog skoka. Taj prikaz nudi **Prikaži na karti**, koji crta istu putanju s rutom prema odredištu punom linijom, a rutom natrag do Vas crtkano, pod uvjetom da su početni i odredišni čvor oboje dijelili položaj.

Posrednik koji se nije zabilježio u ruti prikazuje se kao **Nepoznat skok**, a posrednik za koji Vaš čvor nema zapis prikazuje se kao njegov ID čvora, kao `!a1b2c3d4`. Skok čiji je čvor zadnji put čut preko MQTT-a označen je s `(MQTT)`.

Povijest čuva i praćenja rute koja ova aplikacija nije zatražila:

- **Promatrano** označava odgovor ovog čvora na zahtjev poslan negdje drugdje, kao onaj pokrenut sa zaslona Vašeg čvora. Ima brojeve skokova, ali nema vrijeme put tam i natrag, a njegove točke na grafikonu su šuplji prstenovi.
- **Pratio** *čvor* označava praćenje rute koje je taj čvor pokrenuo prema Vašem. Prikazuje dolaznu rutu sa SNR-om svakog skoka, ali nema povratnu rutu, vrijeme put tam i natrag ni kartu, i ostaje izvan grafikona.

Rezultat označen s **Nema odgovora** znači da cilj nije odgovorio u roku od dvije minute ili da je mreža javila da zahtjev nije mogao biti isporučen. Cilj može biti izvan dometa, u stanju mirovanja ili podešen da ne odgovara. Pričekajte da istekne 10-sekundno čekanje i pokušajte ponovno; ako i dalje ne uspijeva, najprije pošaljite izravnu poruku da potvrdite je li čvor uopće dostupan.

Rezultat označen s **Ograničeno brzinom** znači da je Vaš čvor odbio zahtjev jer šalje jedno praćenje rute svakih 10 sekundi. Pričekajte čekanje i pokušajte ponovno.

## Dnevnik položaja

Gumb s grafikonom na retku **Položaj** otvara povijest položaja čvora: njegov trag na karti i popis svakog izvještaja o položaju s geografskom širinom, dužinom, vidljivim satelitima, nadmorskom visinom, brzinom, smjerom i vremenskom oznakom. Na traci aplikacije možete:

- **Izvesti GPX** da spremite trag kao GPX datoteku. Izvještaji bez GPS očitanja se izostavljaju.
- Spremiti popis kao CSV.
- **Očistiti** zabilježeni trag, nakon potvrde. To se ne može poništiti.
- Zatražiti od udaljenog čvora svjež položaj.

## Informacije o susjedima

Prikazuje koje čvorove dani čvor može izravno čuti, što je korisno za razumijevanje topologije mreže. Redak **Informacije o susjedima** pojavljuje se kad je popis susjeda tog čvora stigao do aplikacije ili dok je modul uključen za Vaš povezani čvor. Njegov dnevnik crta broj susjeda i prosječni SNR svakog izvještaja te navodi svaki izvještaj i svaki zahtjev na koji nije bilo odgovora. Pogledajte [Otkrivanje lokalne mreže](discovery#informacije-o-susjedima) za uključivanje modula.

## Mjerenja hosta

Čvorovi koji rade MT_SW na Linux domaćinu, poput Raspberry Pi-ja, prijavljuju vlastito stanje domaćina: slobodnu memoriju, slobodni prostor na disku, prosječno opterećenje u jednoj, pet i petnaest minuta te koliko je dugo domaćin u radu. Traka opterećenja puna je pri opterećenju 1,00. Redak **Metrike domaćina** uvijek je na popisu; njegov gumb za graf pojavljuje se kad čvor prijavi podatke.

## PAX mjerenja

Čvor koji pokreće modul brojača PAX javlja koliko je Wi-Fi i Bluetooth uređaja vidio u blizini, kao procjenu veličine gomile, i crta dva broja zajedno s njihovim zbrojem. Redak **PAX mjerenja** uvijek je naveden; njegov gumb s grafikonom pojavljuje se kad čvor javi te podatke. Brojevi se odnose na uređaje, ne na ljude.

## Povezane teme

- [Čvorovi](nodes) — popis čvorova, filtriranje i razvrstavanje
- [Telemetrija i senzori](telemetry-and-sensors) — podržani senzori i konfiguracija
- [Mjerač signala](signal-meter) — kako se kvaliteta signala računa iz SNR-a i RSSI-ja
- [Otkrivanje lokalne mreže](discovery) — pojedinosti o praćenju rute i informacije o susjedima
- [Jedinice i jezična postavka](units-and-locale) — formati prikaza temperature, udaljenosti i brzine
