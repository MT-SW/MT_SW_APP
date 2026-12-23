---
title: Telemetrija i senzori
parent: Uputstvo za korisnika
nav_order: 9
last_updated: 2026-11-15
description: Sensor data on the mesh — supported environment, air quality, and power sensors, plus configuration and viewing guides.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetrija i senzori

Čvorovi mreže mogu prikupljati i deliti podatke sa senzora kroz mrežu. Telemetrija omogućava čvorovima opremljenim senzorima da emituju podatke o okolini, snazi i zdravlju uređaja, koji su vidljivi na ekranu detalja čvora i beleže se tokom vremena.

## Telemetrija uređaja

Svi čvorovi mreže javljaju osnovnu telemetriju uređaja:

| Metrika | Opis | Uobičajeni opseg |
|--------|-------------|---------------|
| Nivo baterije | Procenat napunjenosti | 0–100% |
| Napon | Napon baterije | 3,0–4,2 V (LiPo) |
| ChUtil | % lokalnog vremena prenosa u upotrebi | 0–100% |
| AirUtil | % poslednjeg sata u kojem je ovaj čvor prenosio | 0–100% |
| Vreme rada | Sekunde od poslednjeg pokretanja | Zavisi |

## Senzori okoline

Podržani senzori okoline:

### Temperatura i vlažnost

| Senzor | Temperatura | Vlažnost | Pritisak | Napomene |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Preporučen sve-u-jednom |
| BME680 | ✓ | ✓ | ✓ | Dodaje otpor gasa/IAQ |
| SHT31 | ✓ | ✓ | — | Visoka tačnost |
| MCP9808 | ✓ | — | — | Precizna temperatura |
| LPS22 | — | — | ✓ | Samo pritisak |

### Kvalitet vazduha

| Senzor | Metrika | Napomene |
|--------|--------|-------|
| BME680 | Otpor gasa / IAQ | Isparljiva organska jedinjenja |
| PMSA003I | PM1.0, PM2.5, PM10 | Vidite [Metrike kvaliteta vazduha](#metrike-kvaliteta-vazduha) |
| SEN55 | PM, VOC, NOx, temperatura, vlažnost | Više senzora u jednom. Njegovi VOC i NOx indeksi se prikazuju kao kartice i serije grafikona |
| SEN6x | PM, CO₂, temperatura, vlažnost | Njegov registar statusa se uvek izvozi; kad javi kvar (ventilator, RH&T, gas, CO₂, HCHO ili PM), nazivi kvara se pojavljuju kao kartica Status senzora i uz svaki unos dnevnika kvaliteta vazduha |

### Zemljište

| Metrika | Jedinica | Napomene |
|--------|------|-------|
| Temperatura zemljišta | °C / °F | Javljaju je sonde za zemljište zajedno sa vlagom zemljišta |
| Vlažnost zemljišta | % | Zapreminska količina vode |

Obe se pojavljuju kao informativne kartice na ekranu detalja čvora, uz ostala očitavanja okoline.

Hemijski podaci sondi za zemljište i sondi za kvalitet vode (pH, provodljivost, slanost, NPK, rastvoreni kiseonik, ORP, mutnoća, nitrati, amonijum, potrošnja kiseonika, solarno zračenje) pojavljuju se kao red **Zemljište i voda** informativnih kartica na ekranu detalja čvora čim čvor javi bilo šta od toga, i uključeni su u izvoz baze čvorova. Nema ekran grafikona ili dnevnika, a red nema dugme za zahtev.

### Svetlost i UV

| Senzor | Metrika |
|--------|--------|
| OPT3001 | Ambijentalna svetlost (lux) |
| VEML7700 | Ambijentalna svetlost (lux) |
| LTR390 | UV indeks |

### Vremenske i druge vrednosti

| Metrika | Jedinica | Gde se pojavljuje |
|--------|------|------------------|
| Brzina vetra | km/h ili mph | Kartica i grafikon. Senzori javljaju metre u sekundi; aplikacija pretvara u jedinicu vašeg podešavanja, a grafikon koristi istu jedinicu kao kartica |
| Smer vetra, nalet i zatišje | stepeni, km/h ili mph | Navedeno uz svako očitavanje na ekranu Metrike okoline; nije na grafikonu |
| Padavine, poslednji sat i poslednjih 24 sata | mm ili in | Navedeno uz svako očitavanje na ekranu Metrike okoline; nije na grafikonu |
| Munje, udari u poslednjem satu i udaljenost oluje | broj, km ili mi | Kartica i navedeno uz svako očitavanje na ekranu Metrike okoline; nije na grafikonu. Sa AS3935 detektora. Udaljenost oluje je uvek u km ili mi, jer detektor razlikuje samo cele kilometre |
| Zračenje | µR/h | Kartica i grafikon |
| Težina | kg ili lb | Samo kartica — ćelije opterećenja, kao vaga za košnice |
| Rastojanje | mm ili in | Samo kartica — nivo vode, sa senzora rastojanja |
| Tačka rose | °C ili °F | Samo kartica — izračunava se iz temperature i vlažnosti |
| 1-Wire temperatura | °C ili °F | Kartica i grafikon, do osam sondi tipa DS18B20 |
| ADC napon | V | Kartica i grafikon, do osam sirovih analognih kanala |

## Metrike snage

Čvorovi sa senzorima snage serije INA mogu javiti:

| Metrika | Opis |
|--------|-------------|
| Napon | Očitavanje napona po kanalu |
| Struja | Potrošnja struje po kanalu, u mA |

Ekran detalja čvora prikazuje kartice samo za čitanje za svaki kanal koji je javio podatke, do osam. Koristite dugme grafikona u redu **Metrike snage** da otvorite ekran grafikona, koji navodi čip za svaki kanal koji je javio podatke — do osam — i iscrtava onaj koji izaberete. Preimenujte kanal tamo, u polju za oznaku ispod čipova, na nešto kao Solarni ili Baterija. Ne postoji posebno očitavanje u vatima; aplikacija iscrtava napon i struju, i ne računa snagu iz njih.

Korisno za praćenje punjenja solarnih panela ili zdravlja baterije na udaljenim čvorovima.

## Podešavanje telemetrije

1. Idite na **Podešavanja → Konfiguracija modula → Telemetry**.
2. Svaka grupa metrika ima svoj prekidač za uključivanje i svoj interval:
   - **Metrike uređaja** — baterija, napon, vreme rada, ChUtil i AirUtil. Njen prekidač, **Emituj metrike uređaja**, pojavljuje se samo na firmveru 2.7.13 i novijem. Kad je isključen, čvor prestaje da emituje ove metrike mreži, ali ih i dalje šalje povezanoj aplikaciji; na starijem firmveru možete menjati interval, ali ne i zaustaviti emitovanje
   - **Metrike okoline** — temperatura, vlažnost, pritisak i ostala očitavanja senzora
   - **Metrike kvaliteta vazduha** — očitavanja čestica i CO₂
   - **Metrike snage** — očitavanja napona i struje po kanalu

   Okolina ima dodatni prekidač, **Prikaži na ekranu uređaja**, za prikaz njenih očitavanja na ekranu samog čvora, i **Prikaz u Farenhajtu** za prikaz njenih temperatura u Farenhajtima na tom ekranu. Snaga ima **Ekran snage** u istu svrhu.

### Izbor intervala

Ovo su nominalne vrednosti, a ne čvrsti rasporedi. Na zagušenoj mreži firmver automatski usporava na duže intervale u zavisnosti od toga koliko je čvorova na mreži, pa ih ne morate ručno podešavati za veličinu mreže. Produžavajte ih namerno samo da biste uštedeli bateriju.


## Metrike kvaliteta vazduha

Čvorovi sa senzorima čestica ili CO₂ javljaju podatke o kvalitetu vazduha:

| Metrika | Jedinica | Opis |
|--------|------|-------------|
| PM1.0 | µg/m³ | Ultrafine čestice |
| PM2.5 | µg/m³ | Fine čestice |
| PM10 | µg/m³ | Grube čestice |
| VOC indeks | 1–500 | Isparljiva organska jedinjenja, sa Sensirion SGP40, SGP41 ili SEN5x |
| NOx indeks | 1–500 | Azotni oksidi, sa Sensirion SGP41 ili SEN5x |
| CO₂ | ppm | Koncentracija ugljen-dioksida |

CO₂ senzori kao SCD4x takođe javljaju sopstvenu temperaturu i vlažnost, koje se pojavljuju uz očitavanja iznad. Iz istorije PM2.5 aplikacija dodatno izračunava vrednost **EPA NowCast AQI**.

Očitavanje CO₂ je obojeno prema ozbiljnosti (Dobro → Zagušeno → Loše → Opasno → Evakuisati). Vidite [Metrike čvora — Kvalitet vazduha](node-metrics#metrike-kvaliteta-vazduha) za tačne ppm opsege, boje i detalje AQI-ja.

Podaci o kvalitetu vazduha mogu se videti kao informativne kartice na ekranu detalja čvora, iscrtati tokom vremena i izvesti u CSV.

## Pregled telemetrije

1. Idite na **Čvorovi** i izaberite čvor.
2. Odeljak **Telemetrija** prikazuje red za svaku vrstu metrike — Uređaj, Okolina, Kvalitet vazduha, Snaga, Domaćin, PAX i ostale — bez obzira na to da li ga je ovaj čvor javio. Red se popunjava očitavanjima i dobija dugme grafikona čim taj čvor pošalje taj tip telemetrije. Prazan red znači da ništa nije stiglo, a ne da senzor nedostaje. **Zemljište i voda** je izuzetak: njegov red se pojavljuje tek kad čvor javi očitavanja zemljišta ili vode.
3. Koristite dugme grafikona u redu da otvorite istoriju te metrike, gde možete izabrati vremenski okvir. Ekrani Uređaj, Okolina, Kvalitet vazduha, Snaga, Kvalitet signala i Položaj takođe izvoze svoja očitavanja u CSV.

![Ekran detalja čvora sa otvorenim menijem radnji grafikona telemetrije](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Rešavanje problema

- **Ne prikazuju se podaci o okolini?** Udaljeni čvor mora imati fizički povezan senzor (npr. BME280 na I2C). Telemetrija uređaja (baterija, vreme rada) je uvek dostupna, ali metrike okoline zahtevaju hardver.
- **Zastarela očitavanja?** Proverite interval javljanja — vrlo dugi intervali (7200 s i više) znače da se podaci retko osvežavaju. Proverite i da je udaljeni čvor još uvek na mreži.
- **Sukob senzora na I2C magistrali?** Neki senzori dele I2C adrese. Ako imate više senzora na istoj magistrali, proverite da li ima sukoba adresa u serijskom izlazu za otklanjanje grešaka čvora.

## Povezane teme

- [Metrike čvora](node-metrics) — pregledajte podatke telemetrije na ekranu detalja čvora
- [Podešavanja — Moduli i administracija](settings-module-admin) — konfiguracija modula telemetrije
- [Jedinice i lokalitet](units-and-locale) — jedinice prikaza temperature i pritiska
