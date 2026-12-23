---
title: Telemetrija i senzori
parent: Korisnički priručnik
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

Čvorovi mreže mogu prikupljati i dijeliti podatke senzora kroz mrežu. Telemetrija omogućuje čvorovima opremljenim senzorima da emitiraju informacije o okolini, snazi i zdravlju uređaja, vidljive na zaslonu pojedinosti čvora i zabilježene kroz vrijeme.

## Telemetrija uređaja

Svi čvorovi mreže javljaju osnovnu telemetriju uređaja:

| Mjerenje | Opis | Uobičajeni raspon |
|--------|-------------|---------------|
| Razina baterije | Postotak napunjenosti | 0–100% |
| Napon | Napon baterije | 3,0–4,2 V (LiPo) |
| ChUtil | % lokalnog vremena u zraku koje se koristi | 0–100% |
| AirUtil | % zadnjeg sata koji je čvor proveo odašiljajući | 0–100% |
| Vrijeme rada | Sekunde od zadnjeg pokretanja | Ovisi |

## Senzori okoline

Podržani senzori okoline:

### Temperatura i vlažnost

| Senzor | Temperatura | Vlažnost | Tlak | Napomene |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Preporučen sve-u-jednom |
| BME680 | ✓ | ✓ | ✓ | Dodaje otpor plina/IAQ |
| SHT31 | ✓ | ✓ | — | Visoka točnost |
| MCP9808 | ✓ | — | — | Precizna temperatura |
| LPS22 | — | — | ✓ | Samo tlak |

### Kvaliteta zraka

| Senzor | Mjerenje | Napomene |
|--------|--------|-------|
| BME680 | Otpor plina / IAQ | Hlapljivi organski spojevi |
| PMSA003I | PM1.0, PM2.5, PM10 | Pogledajte [Mjerenja kvalitete zraka](#mjerenja-kvalitete-zraka) |
| SEN55 | PM, VOC, NOx, temperatura, vlažnost | Višesenzorski. Njegovi indeksi VOC i NOx prikazuju se kao kartice i serije grafikona |
| SEN6x | PM, CO₂, temperatura, vlažnost | Njegov registar statusa uvijek se izvozi; kad javi kvar (ventilator, RH&T, plin, CO₂, HCHO ili PM), nazivi kvarova pojavljuju se kao kartica Status senzora i uz svaki zapis dnevnika kvalitete zraka |

### Tlo

| Mjerenje | Jedinica | Napomene |
|--------|------|-------|
| Temperatura tla | °C / °F | Javlja se uz vlagu tla sa sondi za tlo |
| Vlaga tla | % | Volumni udio vode |

Oba se prikazuju kao informativne kartice na zaslonu pojedinosti čvora, uz ostala očitanja okoline.

Kemijski podaci sonde za tlo i sonde za kvalitetu vode (pH, vodljivost, salinitet, NPK, otopljeni kisik, ORP, mutnoća, nitrat, amonij, potražnja za kisikom, solarno zračenje) pojavljuju se kao redak **Tlo i voda** s informativnim karticama na zaslonu pojedinosti čvora čim čvor javi bilo koje od njih, a uključeni su i u izvoz baze čvorova. Nemaju zaslon grafikona ili dnevnika, a redak nema gumb za zahtjev.

### Svjetlo i UV

| Senzor | Mjerenje |
|--------|--------|
| OPT3001 | Ambijentalno svjetlo (lux) |
| VEML7700 | Ambijentalno svjetlo (lux) |
| LTR390 | UV indeks |

### Vremenski i ostali podaci

| Mjerenje | Jedinica | Gdje se pojavljuje |
|--------|------|------------------|
| Brzina vjetra | km/h ili mph | Kartica i grafikon. Senzori javljaju metre u sekundi; aplikacija pretvara prema postavci jedinica, a grafikon koristi istu jedinicu kao kartica |
| Smjer vjetra, udar i zatišje | stupnjevi, km/h ili mph | Navedeno uz svako očitanje na zaslonu Mjerenja okoline; nije na grafikonu |
| Oborine, zadnji sat i zadnja 24 sata | mm ili in | Navedeno uz svako očitanje na zaslonu Mjerenja okoline; nije na grafikonu |
| Munje, udari u zadnjih sat vremena i udaljenost oluje | broj, km ili mi | Kartica i navedeno uz svako očitanje na zaslonu Mjerenja okoline; nije na grafikonu. Dolazi s detektora AS3935. Udaljenost oluje uvijek je u km ili mi, jer detektor razlikuje samo cijele kilometre |
| Zračenje | µR/h | Kartica i grafikon |
| Težina | kg ili lb | Samo kartica — mjerni članci, poput vage za košnicu |
| Udaljenost | mm ili in | Samo kartica — razina vode, s senzorom udaljenosti |
| Točka rosišta | °C ili °F | Samo kartica — izračunava se iz temperature i vlažnosti |
| Temperatura 1-Wire | °C ili °F | Kartica i grafikon, do osam sondi tipa DS18B20 |
| ADC napon | V | Kartica i grafikon, do osam sirovih analognih kanala |

## Mjerenja snage

Čvorovi sa senzorima snage serije INA mogu javljati:

| Mjerenje | Opis |
|--------|-------------|
| Napon | Očitanje napona po kanalu |
| Struja | Potrošnja struje po kanalu, u mA |

Zaslon pojedinosti čvora prikazuje kartice samo za čitanje za svaki kanal koji je javio podatke, do osam. Gumb s grafikonom na retku **Mjerenja snage** otvara zaslon grafikona, koji prikazuje čip za svaki kanal koji je javio podatke — do osam — i crta onaj koji odaberete. Kanal tamo preimenujte, u polju za oznaku ispod čipova, u nešto poput Solar ili Baterija. Zasebnog očitanja u vatima nema; aplikacija crta napon i struju i ne računa snagu iz njih.

Korisno za praćenje punjenja solarnim panelima ili zdravlja baterije na udaljenim čvorovima.

## Podešavanje telemetrije

1. Idite na **Postavke → Konfiguracija modula → Telemetrija**.
2. Svaka skupina mjerenja ima vlastiti prekidač za uključivanje i vlastiti interval:
   - **Mjerenja uređaja** — baterija, napon, vrijeme rada, ChUtil i AirUtil. Njegov prekidač, **Emitiraj mjerenja uređaja**, pojavljuje se samo na firmwareu 2.7.13 i novijem. Kad je isključen, čvor prestaje emitirati ta mjerenja mreži, ali ih i dalje šalje povezanoj aplikaciji; na starijem firmwareu možete mijenjati interval, ali ne i zaustaviti emitiranje
   - **Mjerenja okoline** — temperatura, vlažnost, tlak i ostala očitanja senzora
   - **Mjerenja kvalitete zraka** — očitanja čestica i CO₂
   - **Mjerenja snage** — očitanja napona i struje po kanalu

   Okolina ima dodatni prekidač, **Prikaži na zaslonu uređaja**, za prikaz njezinih očitanja na vlastitom zaslonu čvora, te **Prikaz u Fahrenheitima** za prikaz temperatura u Fahrenheitima. Snaga ima **Zaslon snage** u istu svrhu.

### Odabir intervala

Ovo su nazivne vrijednosti, a ne čvrsti rasporedi. Na zakrčenoj mreži firmware sam prelazi na dulje intervale ovisno o tome koliko je čvorova na mreži, pa ih ne morate ručno podešavati prema veličini mreže. Produljite ih namjerno samo radi uštede baterije.


## Mjerenja kvalitete zraka

Čvorovi sa senzorima čestica ili CO₂ javljaju podatke o kvaliteti zraka:

| Mjerenje | Jedinica | Opis |
|--------|------|-------------|
| PM1.0 | µg/m³ | Ultrafine čestice |
| PM2.5 | µg/m³ | Fine čestice |
| PM10 | µg/m³ | Grube čestice |
| VOC indeks | 1–500 | Hlapljivi organski spojevi, sa Sensirion SGP40, SGP41 ili SEN5x |
| NOx indeks | 1–500 | Dušikovi oksidi, sa Sensirion SGP41 ili SEN5x |
| CO₂ | ppm | Koncentracija ugljikovog dioksida |

CO₂ senzori poput SCD4x također javljaju vlastitu temperaturu i vlažnost, koji se pojavljuju uz gore navedena očitanja. Iz povijesti PM2.5 aplikacija dodatno izvodi vrijednost **EPA NowCast AQI**.

Očitanje CO₂ obojeno je prema ozbiljnosti (Dobro → Zagušljivo → Loše → Nesigurno → Evakuirati). Za točne pojaseve ppm, boje i detalje AQI-a pogledajte [Mjerenja čvora — Kvaliteta zraka](node-metrics#mjerenja-kvalitete-zraka).

Podaci o kvaliteti zraka mogu se pregledavati kao informativne kartice na zaslonu pojedinosti čvora, crtati kroz vrijeme i izvoziti u CSV.

## Pregled telemetrije

1. Idite na **Čvorovi** i odaberite čvor.
2. Odjeljak **Telemetrija** navodi redak za svaku vrstu mjerenja — Uređaj, Okolina, Kvaliteta zraka, Snaga, Domaćin, PAX i ostale — bez obzira je li ih ovaj čvor javio. Redak se popunjava očitanjima i dobiva gumb s grafikonom čim taj čvor pošalje tu vrstu telemetrije. Prazan redak znači da ništa nije stiglo, a ne da senzor nedostaje. **Tlo i voda** je iznimka: njezin se redak pojavljuje tek nakon što čvor javi očitanja tla ili vode.
3. Gumbom s grafikonom na retku otvorite povijest tog mjerenja, gdje možete odabrati vremenski okvir. Zasloni Uređaj, Okolina, Kvaliteta zraka, Snaga, Kvaliteta signala i Položaj također izvoze svoja očitanja u CSV.

![Zaslon pojedinosti čvora s otvorenim izbornikom radnji grafikona telemetrije](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Rješavanje problema

- **Ne prikazuju se podaci okoline?** Udaljeni čvor treba fizički spojen senzor (npr. BME280 na I2C). Telemetrija uređaja (baterija, vrijeme rada) uvijek je dostupna, ali mjerenja okoline zahtijevaju hardver.
- **Zastarjela očitanja?** Provjerite interval javljanja — vrlo dugi intervali (7200 s i više) znače da se podaci rijetko ažuriraju. Provjerite je li udaljeni čvor još na mreži.
- **Sukob senzora na I2C sabirnici?** Neki senzori dijele I2C adrese. Ako imate više senzora na istoj sabirnici, provjerite sukobe adresa u serijskom ispisu za otklanjanje grešaka čvora.

## Povezane teme

- [Mjerenja čvora](node-metrics) — pregled podataka telemetrije na zaslonu pojedinosti čvora
- [Postavke — Moduli i administracija](settings-module-admin) — konfiguracija telemetrijskog modula
- [Jedinice i jezična postavka](units-and-locale) — jedinice prikaza temperature i tlaka
