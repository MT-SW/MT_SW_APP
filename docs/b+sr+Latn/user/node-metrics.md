---
title: Metrike čvora
parent: Uputstvo za korisnika
nav_order: 5
last_updated: 2026-12-26
description: Telemetry dashboards for each mesh node — device health, environment sensors, air quality, signal quality, power, traceroute, and position history.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Metrike čvora

Ekran detalja čvora pruža sveobuhvatnu telemetriju i metrike za svaki čvor u vašoj mreži.

## Pregled metrika

1. Idite na **Čvorovi**.
2. Dodirnite čvor koji želite da pregledate.
3. Pomerite se do odeljka **Telemetrija** i nađite kategoriju koju želite — **Kvalitet signala**, **Metrike uređaja**, **Metrike okoline**, **Metrike kvaliteta vazduha**, **Metrike snage**, **Položaj** i ostale.
4. Dodirnite dugme za osvežavanje u redu da biste od čvora zatražili novo očitavanje. Dugme grafikona pored njega otvara istoriju te kategorije i pojavljuje se kad čvor javi taj tip telemetrije.

![Detalji čvora — lokalni uređaj](../../assets/screenshots/nodes_detail_local.png)

Red **Položaj** se proširuje i prikazuje podatke o lokaciji za čvorove koji dele GPS:

![Sadržaj položaja u redu](../../assets/screenshots/nodes_position.png)

> ℹ️ **Napomena:** Metrike su dostupne samo kad ih je javio udaljeni čvor. Metrike se osvežavaju u intervalima podešenim u telemetrijskim podešavanjima svakog čvora.

## Metrike uređaja

Osnovne operativne informacije koje javlja svaki čvor:

| Metrika | Opis |
|--------|-------------|
| Nivo baterije | Trenutni procenat baterije |
| Napon | Očitavanje napona baterije |
| ChUtil | Procenat lokalnog vremena prenosa u upotrebi |
| AirUtil | Procenat poslednjeg sata u kojem je ovaj čvor prenosio |
| Vreme rada | Vreme od poslednjeg ponovnog pokretanja |

Metrike uređaja nemaju kartice na ekranu detalja čvora. Koristite dugme grafikona u njihovom redu da otvorite ekran Metrike uređaja, gde se nivo baterije, napon, ChUtil i AirUtil iscrtavaju tokom vremena, a svako očitavanje — uključujući vreme rada — navedeno je sa svojim vremenskim žigom ispod. Izaberite vremenski okvir na vrhu ekrana, a ikonicom za čuvanje u gornjoj traci izvezite vidljivu istoriju kao CSV.

Grafikoni, spisak i izvoz telemetrije pokrivaju najnovijih 10.000 očitavanja koje dnevnik paketa čuva za čvor. Preko toga, **All** to navodi ispod vremenskih opsega.

> 💡 **Tip:** Gde kategorija pokazuje kartice — Environment, Air Quality i Power — dodirnite i zadržite karticu da kopirate njenu vrednost u klipbord. Na ekranu grafikona priđite prstima da biste zumirali vremensku osu. Prekid u liniji znači da je čvor ćutao duže nego obično, a tačka je očitavanje sa prekidom sa obe strane.

## Metrike okoline

Podaci senzora okoline (potreban je kompatibilan hardver):

| Metrika | Primeri senzora |
|--------|-----------------|
| Temperatura | BME280, BME680, SHT31 |
| Vlažnost | BME280, BME680, SHT31 |
| Atmosferski pritisak | BME280, BMP280 |
| Otpor gasa | BME680 |
| IAQ (kvalitet vazduha) | BME680 |

Merenja okoline se prikazuju na grafikonu tokom vremena, po jedan grafikon za jedinicu, poređani jedan iznad drugog: temperatura, vlažnost, pritisak i svako drugo očitavanje koje čvor prijavljuje dobija svoj grafikon sa jedinicom na Y osi. Vlažnost i vlažnost zemljišta idu od 0 do 100%. Jedinica bez podataka nema grafikon. Otpor gasa je u kΩ i počinje isključen dok čvor prijavljuje IAQ, koji se iz njega izračunava. Dodirnite njegov čip da ga prikažete.

Indeks **IAQ (kvalitet vazduha u zatvorenom)** na BME680 je jedna vrednost od 0 do 500+ izvedena iz otpora gasa, prikazana na skali od sedam opsega. Svaki opseg ima boju i oznaku:

| IAQ | Oznaka |
|-----|-------|
| 0–50 | Odličan |
| 51–100 | Dobar |
| 101–150 | Blago zagađen |
| 151–200 | Umereno zagađen |
| 201–250 | Jako zagađen |
| 251–350 | Vrlo jako zagađen |
| 351 i više | Izuzetno zagađen |

Grafikon IAQ zasenčuje ove opsege iza linije.

Na ekranu detalja čvora pločica **IAQ** prednjači među očitavanjima okoline. Prikazuje vrednost sa oznakom opsega, na primer **120 (Blago zagađen)**, u boji tog opsega, sa trakom prelaska koja pokazuje gde vrednost pada na skali. Dodirnite je da biste otvorili legendu.

![Legenda IAQ-a sa sedam opsega i njihovim bojama](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Savet:** Metrike okoline zahtevaju senzor povezan na udaljeni čvor. Ne javljaju svi čvorovi podatke o okolini. Vidite [Telemetrija i senzori](telemetry-and-sensors) za potpunu listu podržanih senzora.

## Metrike kvaliteta vazduha

Kvalitet vazduha je poseban prikaz metrika za čvorove opremljene senzorom čestica, indeksom gasova ili CO₂. On je **odvojen od očitavanja IAQ BME680** navedenog u Metrikama okoline — IAQ je jedan indeks izveden iz otpora gasa, dok prikaz Kvaliteta vazduha iscrtava merenja čestica, VOC-a, NOx-a i CO₂.

Indeksi idu prvi, zatim CO₂, pa sirova očitavanja čestica: AQI, VOC indeks, NOx indeks, CO₂, PM2.5, PM1.0, PM10.

| Metrika | Jedinica | Opis |
|--------|------|-------------|
| AQI | EPA indeks | EPA **NowCast** AQI izračunat iz poslednje istorije PM2.5 čvora, sa oznakom ozbiljnosti obojenom po bojama i trakom prelaska. Očitavanja se usrednjavaju po satu, kao što to radi EPA, a AQI se prikazuje dok 2 od poslednja 3 sata imaju očitavanje. |
| VOC indeks | 1–500 | Sensirion VOC indeks (SGP40, SGP41, SEN5x): **Normalno** do 100, **Umereno** do 250, **Visoko** do 400, **Vrlo visoko** iznad toga, sa trakom prelaska |
| NOx indeks | 1–500 | Sensirion NOx indeks (SGP41, SEN5x): **Normalno** do 20, **Umereno** do 150, **Visoko** do 300, **Vrlo visoko** iznad toga, sa trakom prelaska |
| CO₂ | ppm | Koncentracija ugljen-dioksida |
| PM2.5 | µg/m³ | Čestice do 2,5 mikrometara |
| PM1.0 | µg/m³ | Čestice do 1,0 mikrometar |
| PM10 | µg/m³ | Čestice do 10 mikrometara |
| Temperatura CO₂ | °C / °F | Temperatura koju javlja sam CO₂ senzor (npr. SCD4x) |
| Vlažnost CO₂ | % | Relativna vlažnost koju javlja CO₂ senzor |

Očitavanja CO₂ su obojena prema ozbiljnosti da biste kvalitet vazduha mogli da vidite odmah. Tamni režim koristi svetlije nijanse istih boja:

| Opseg | Opseg CO₂ (ppm) | Boja |
|------|-----------------|-------|
| Dobro | < 1000 | Zelena |
| Zagušeno | < 2000 | Žutonarandžasta |
| Loše | < 5000 | Narandžasta |
| Opasno | < 30000 | Crvena |
| Evakuisati | ≥ 30000 | Tamnocrvena |

![Očitavanja kvaliteta vazduha sa ozbiljnošću CO₂ obojenom po bojama](../../assets/screenshots/node-metrics_air_quality.png)

Red **Metrike kvaliteta vazduha** je uvek naveden na ekranu detalja čvora; njegovo dugme grafikona se pojavljuje kad čvor javi telemetriju kvaliteta vazduha. Sa prikaza Kvalitet vazduha možete:

- Izabrati **vremenski okvir** za grafikone. Očitavanja čestica dele jednu osu podešenu tako da nulta očitavanja ostanu vidljiva, a CO₂ ima svoju osu s desne strane da ne bi spljoštio ostale.
- Filtrirajte pomoću **metric chips** — prikazuju se samo merenja koja imaju podatke. Dok dnevnik ima AQI, grafikon počinje sa indeksima i CO₂, a očitavanja čestica ostaju van grafikona i van unosa dnevnika koji imaju AQI. Kada se samo AQI, VOC, NOx ili CO₂ crtaju, njihovi opsezi ozbiljnosti zasenčuju pozadinu. Čip koji uključite ili isključite ostaje takav i sledeći put kad otvorite prikaz; čipovi legende grafikona Environment rade na isti način.
- Dodirnuti pločicu **AQI**, **VOC indeks** ili **NOx indeks** na ekranu detalja čvora da biste otvorili njenu legendu.
- **Osveži / zatraži** najnoviju telemetriju kvaliteta vazduha.
- **Izvezi u CSV** za analizu u tabelarnom programu.

Vidite [Telemetrija i senzori](telemetry-and-sensors) za podržani hardver za kvalitet vazduha.

## Kvalitet signala

Informacije o kvalitetu radio-signala:

| Metrika | Opis |
|--------|-------------|
| SNR | Odnos signala i šuma (što veće, to bolje) |
| RSSI | Indikator jačine primljenog signala (bliže 0 je bolje) |
| Nivo šuma | Lokalni pozadinski RF šum u dBm (što negativnije, to tiše) |

### Referenca kvaliteta signala

Kvalitet signala ocenjuje se prema **SNR-u u odnosu na podlogu za demodulaciju aktivnog LoRa predseta modema**, a ne prema fiksnim pragovima — dati SNR znači različite stvari na različitim predsetima (na primer, −16 dB je ocenjeno kao Dobro na Long Fast, ali kao Nema na Short Fast). Kad su dostupni i RSSI i očitavanje nivoa šuma, aplikacija takođe ocenjuje njihovu razliku prema granici predseta i koristi lošiju ocenu. Inače je RSSI samo za prikaz. U tabeli, *granica* je granica SNR-a predseta.

| Kvalitet | Kriterijum |
|---------|----------|
| Dobar | SNR iznad granice predseta |
| Zadovoljavajući | manje od 5,5 dB ispod granice |
| Loš | od 5,5 dB do 7,5 dB ispod granice |
| Nema | više od 7,5 dB ispod granice |

Vidite [Kako merač signala radi](signal-meter) za potpuno objašnjenje.

Lokalne statistike sa povezanog čvora prikazuju se i u Signal Quality, kada su dostupne. Ovi dnevnici sadrže noise floor, brojače saobraćaja, brojače releja, broj čvorova na mreži i vreme rada. Grafikon noise floor-a koristi isprekidanu referentnu liniju na −85 dBm da bi pomogao da se prepozna zauzet RF prostor. Tamo gde se crta SNR, označene linije pokazuju gde počinju ocene Good, Fair i Bad za vaš LoRa preset.

- **Zatraži** — zatražite od povezanog čvora svež izveštaj o lokalnim statistikama
- **Obriši** — uklonite dnevnike lokalnih statistika za taj čvor
- **Sačuvaj** — izvezite vidljivu istoriju lokalnih statistika kao CSV

## Metrike snage

Telemetrija upravljanja napajanjem (potreban je INA senzor ili kompatibilan hardver):

| Metrika | Opis |
|--------|-------------|
| Napon | Očitavanje napona po kanalu |
| Struja | Potrošnja po kanalu, u miliamperima |

Ekran detalja čvora prikazuje karticu za svaki kanal koji je javio podatke, do osam, ispod naziva koje ste dali kanalu ili **Kanal** *N*. Kanal koji je javio samo napon ili samo struju prikazuje samo to očitavanje. Dugme grafikona u redu **Metrike snage** otvara ekran grafikona. On navodi čip za svaki kanal koji je javio podatke, do osam, i iscrtava onaj koji izaberete. Koristite polje za oznaku ispod čipova da kanalu date sopstveni naziv, na primer Solarni ili Baterija. Aplikacija ne izračunava snagu u vatima iz napona i struje.

## Trasiranje putanje

Trasiranje putanje prikazuje put koji poruka prelazi kroz mrežu:

1. U odeljku **Telemetrija** na ekranu detalja čvora dodirnite dugme za osvežavanje u redu **Trasiranje putanje**. Ne možete trasirati putanju svog čvora. Aplikacija šalje najviše jedno trasiranje putanje na svakih 10 sekundi, do bilo kog čvora, a **Trasiraj putanju** u meniju zadržavanja na spisku čvorova deli tu pauzu.
2. Aplikacija šalje zahtev za trasiranje putanje ciljnom čvoru. Zahtev piše **Čekanje odgovora** u istoriji dok se ne reši.
3. Rezultati prikazuju svaki skok sa njegovim SNR-om.

Prsten na dugmetu za trasiranje putanje pokazuje koliko sekundi preostaje do sledećeg dozvoljenog zahteva, a **Trasiraj putanju** na spisku čvorova glasi **Trasiraj putanju za** *N* **s** tokom istog čekanja.

### Čitanje rezultata trasiranja putanje

Trasiranje putanje je put u oba smera, pa svaki sačuvani rezultat sadrži broj skokova u svakom smeru, **Skokove ka odredištu** i **Skokove povratka**, plus vreme **Pune rute** u sekundama. Rezultat označen kao **Direktan** je stigao do cilja bez releja između. Dodirnite rezultat da biste pročitali put trasiran ka odredištu i put trasiran nazad do vas, sa SNR-om svakog skoka. Taj prikaz nudi **Prikaži na mapi**, koji iscrtava isti put sa putanjom ka odredištu punom, a putanjom nazad do vas isprekidano, sve dok su početni i odredišni čvorovi oba delili položaj.

Relej koji sebe nije upisao u rutu prikazuje se kao **Nepoznat skok**, a relej za koji vaš čvor nema zapis prikazuje se kao njegov ID čvora, na primer `!a1b2c3d4`. Skok čiji je čvor poslednji put čut preko MQTT-a označen je sa `(MQTT)`.

Istorija čuva i trasiranja putanje koja ova aplikacija nije pokrenula:

- **Posmatrano** označava odgovor sa ovog čvora na zahtev podnet na drugom mestu, na primer onaj pokrenut sa samog ekrana vašeg čvora. Ima brojeve skokova, ali nema vreme pune rute, a njegove tačke na grafikonu su šuplji prstenovi.
- **Trasirao** *čvor* označava trasiranje putanje koje je taj čvor izveo do vašeg. Prikazuje dolaznu rutu sa SNR-om svakog skoka, ali bez povratne rute, bez vremena pune rute i bez mape, i ostaje van grafikona.

Rezultat označen kao **Nema odgovora** znači da cilj nije odgovorio u roku od dva minuta, ili da je mreža javila da zahtev ne može da se isporuči. Cilj možda nije u dometu, spava ili je podešen da ne odgovara. Sačekajte da istekne 10-sekundna pauza i pokušajte ponovo; ako i dalje ne uspeva, prvo pošaljite direktnu poruku da biste potvrdili da je čvor uopšte dosežan.

Rezultat označen kao **Ograničeno učestalošću** znači da je vaš čvor odbio zahtev jer šalje jedno trasiranje putanje na svakih 10 sekundi. Sačekajte pauzu i pokušajte ponovo.

## Dnevnik položaja

Dugme grafikona u redu **Položaj** otvara istoriju položaja čvora: njegovu putanju na mapi i spisak svakog izveštaja o položaju sa geografskom širinom, geografskom dužinom, vidljivim satelitima, nadmorskom visinom, brzinom, smerom i vremenskim žigom. Iz gornje trake možete:

- **Izvezi GPX** da biste putanju sačuvali kao GPX datoteku. Izveštaji bez GPS očitavanja se izostavljaju.
- Sačuvati spisak kao CSV.
- **Obriši** snimljenu putanju, posle potvrde. Ovo se ne može poništiti.
- Zatražiti od udaljenog čvora svež položaj.

## Podaci o susedima

Prikazuje koje čvorove dati čvor može direktno da čuje, što je korisno za razumevanje topologije mreže. Red **Neighbor Info** se pojavljuje kad je lista suseda tog čvora stigla do aplikacije, ili dok je modul uključen za vaš povezani čvor. Njegov dnevnik iscrtava broj suseda i srednji SNR svakog izveštaja, i navodi svaki izveštaj i svaki zahtev na koji nije stigao odgovor. Vidite [Lokalno otkrivanje mreže](discovery#podaci-o-susedima) za uključivanje modula.

## Metrike domaćina

Čvorovi koji pokreću MT_SW na Linux domaćinu, kao što je Raspberry Pi, prijavljuju sopstveno stanje domaćina — slobodnu memoriju, slobodan prostor na disku, prosečna opterećenja za jedan, pet i petnaest minuta i koliko dugo domaćin radi. Traka opterećenja je puna pri opterećenju 1.00. Red **Host Metrics** je uvek na spisku; njegovo dugme za grafikon se pojavljuje čim čvor prvi put prijavi te podatke.

## PAX metrike

Čvor koji pokreće modul PAX brojača javlja koliko je Wi-Fi i Bluetooth uređaja video u blizini, kao procenu veličine gomile, i iscrtava dva broja zajedno sa njihovim zbirom. Red **PAX metrike** je uvek naveden; njegovo dugme grafikona se pojavljuje kad čvor javi te podatke. Brojevi se odnose na uređaje, a ne na ljude.

## Povezane teme

- [Čvorovi](nodes) — spisak čvorova, filtriranje i sortiranje
- [Telemetrija i senzori](telemetry-and-sensors) — podržani senzori i podešavanje
- [Merač signala](signal-meter) — kako se kvalitet signala izračunava iz SNR-a i RSSI-ja
- [Lokalno otkrivanje mreže](discovery) — detalji trasiranja putanje i podaci o susedima
- [Jedinice i lokalitet](units-and-locale) — formati prikaza temperature, rastojanja i brzine
