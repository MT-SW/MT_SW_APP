---
title: Telemetrija in senzorji
parent: Uporabniški priročnik
nav_order: 9
last_updated: 2026-11-15
description: Sensor data on the mesh — supported environment, air quality, and power sensors, plus configuration and viewing guides.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetrija in senzorji

Vozlišča mesh lahko zbirajo in delijo podatke senzorjev prek omrežja mesh. Telemetrija omogoča vozliščem, opremljenim s senzorji, da oddajajo podatke o okolju, moči in zdravju naprave, ki so vidni na zaslonu s podrobnostmi vozlišča in se beležijo skozi čas.

## Telemetrija naprave

Vsa vozlišča mesh poročajo osnovno telemetrijo naprave:

| Meritev | Opis | Običajno območje |
|---------|------|------------------|
| Stopnja baterije | Odstotek napolnjenosti | 0–100 % |
| Napetost | Napetost baterije | 3,0–4,2 V (LiPo) |
| ChUtil | % lokalnega časa v etru, ki je v uporabi | 0–100 % |
| AirUtil | % zadnje ure, ki jo je vozlišče preživelo v oddajanju | 0–100 % |
| Čas delovanja | Sekunde od zadnjega zagona | Različno |

## Okoljski senzorji

Podprti okoljski senzorji:

### Temperatura in vlažnost

| Senzor | Temperatura | Vlažnost | Tlak | Opombe |
|--------|-------------|----------|------|--------|
| BME280 | ✓ | ✓ | ✓ | Priporočen vsestranski senzor |
| BME680 | ✓ | ✓ | ✓ | Doda uporovnost plina/IAQ |
| SHT31 | ✓ | ✓ | — | Visoka natančnost |
| MCP9808 | ✓ | — | — | Natančna temperatura |
| LPS22 | — | — | ✓ | Samo tlak |

### Kakovost zraka

| Senzor | Meritev | Opombe |
|--------|---------|--------|
| BME680 | Uporovnost plina / IAQ | Hlapne organske spojine |
| PMSA003I | PM1.0, PM2.5, PM10 | Glejte [Meritve kakovosti zraka](#air-quality-metrics) |
| SEN55 | PM, VOC, NOx, temperatura, vlažnost | Večsenzorski. Njegova indeksa VOC in NOx se prikazujeta kot kartici in serije grafikona |
| SEN6x | PM, CO₂, temperatura, vlažnost | Njegov statusni register se vedno izvozi; ko poroča napako (ventilator, RH&T, plin, CO₂, HCHO ali PM), se imena napak prikažejo kot kartica Stanje senzorja in na vsakem vnosu dnevnika kakovosti zraka |

### Tla

| Meritev | Enota | Opombe |
|---------|-------|--------|
| Temperatura tal | °C / °F | Poročajo jo sonde za tla skupaj z vlažnostjo tal |
| Vlažnost tal | % | Volumska vsebnost vode |

Obe se prikažeta kot informativni kartici na zaslonu s podrobnostmi vozlišča, poleg drugih okoljskih odčitkov.

Kemija sond za tla in vodnih sond (pH, prevodnost, slanost, NPK, raztopljeni kisik, ORP, motnost, nitrat, amonij, potreba po kisiku, sončno obsevanje) se prikaže kot vrstica informativnih kartic **Tla in voda** na zaslonu s podrobnostmi vozlišča, takoj ko vozlišče poroča katerikoli od teh podatkov, in je vključena v izvoz baze vozlišč. Nima zaslona z grafikonom ali dnevnikom, vrstica pa nima gumba za zahtevo.

### Svetloba in UV

| Senzor | Meritev |
|--------|---------|
| OPT3001 | Svetloba iz okolice (luks) |
| VEML7700 | Svetloba iz okolice (luks) |
| LTR390 | UV indeks |

### Vreme in druge odčitke

| Meritev | Enota | Kje se prikaže |
|---------|-------|----------------|
| Hitrost vetra | km/h ali mph | Kartica in grafikon. Senzorji poročajo v metrih na sekundo; aplikacija pretvori v vašo nastavljeno enoto, grafikon pa uporablja isto enoto kot kartica |
| Smer vetra, sunki in sunki v nasprotni smeri | stopinje, km/h ali mph | Našteto pri vsakem odčitku na zaslonu Meritve okolja; ni na grafikonu |
| Padavine, zadnja ura in zadnjih 24 ur | mm ali in | Našteto pri vsakem odčitku na zaslonu Meritve okolja; ni na grafikonu |
| Strele, udari v zadnji uri in razdalja nevihte | število, km ali mi | Kartica in našteto pri vsakem odčitku na zaslonu Meritve okolja; ni na grafikonu. Iz detektorja AS3935. Razdalja nevihte je vedno v km ali mi, saj detektor loči samo cele kilometre |
| Sevanje | µR/h | Kartica in grafikon |
| Teža | kg ali lb | Samo kartica — merilne celice, na primer tehtnica za čebelji panj |
| Razdalja | mm ali in | Samo kartica — nivo vode, iz senzorja razdalje |
| Rosišče | °C ali °F | Samo kartica — izračunano iz temperature in vlažnosti |
| Temperatura 1-Wire | °C ali °F | Kartica in grafikon, do osem sond tipa DS18B20 |
| Napetost ADC | V | Kartica in grafikon, do osem surovih analognih kanalov |

## Meritve moči

Vozlišča s senzorji moči serije INA lahko poročajo:

| Meritev | Opis |
|---------|------|
| Napetost | Odčitek napetosti po kanalu |
| Tok | Tok po kanalu v mA |

Zaslon s podrobnostmi vozlišča prikaže kartice samo za branje za vsak kanal, ki je poročal podatke, do osem. Za odprtje zaslona z grafikoni uporabite gumb z grafikonom na vrstici **Meritve moči**, ki prikaže čip za vsak kanal, ki je poročal podatke — do osem — in riše tistega, ki ga izberete. Kanal tam preimenujte v polju za oznako pod čipi, npr. v Sončna ali Baterija. Ločenega odčitka moči v vatih ni; aplikacija riše napetost in tok ter moči iz njiju ne izračunava.

Uporabno za spremljanje polnjenja s sončnimi celicami ali zdravja baterij na oddaljenih vozliščih.

## Nastavitev telemetrije

1. Pojdite na **Nastavitve → Konfiguracija modulov → Telemetrija**.
2. Vsaka skupina meritev ima svoje stikalo za vklop in svoj interval:
   - **Meritve naprave** — baterija, napetost, čas delovanja, ChUtil in AirUtil. Njeno stikalo, **Oddajaj meritve naprave**, se prikaže samo pri programski opremi 2.7.13 in novejši. Ko je izklopljeno, vozlišče preneha oddajati te meritve mesh, vendar jih še vedno pošilja povezani aplikaciji; pri starejši programski opremi lahko spremenite interval, ne pa ustavite oddajanja
   - **Meritve okolja** — temperatura, vlažnost, tlak in drugi odčitki senzorjev
   - **Meritve kakovosti zraka** — odčitki delcev in CO₂
   - **Meritve moči** — odčitki napetosti in toka po posameznem kanalu

   Okolje ima dodatno stikalo, **Prikaži na zaslonu naprave**, ki prikaže njegove odčitke na lastnem zaslonu vozlišča, in **Prikaži Fahrenheit**, da se njegove temperature tam prikažejo v Fahrenheitih. Pri moči je za enak namen **Zaslon moči**.

### Izbira intervala

To so nominalne vrednosti, ne trdni urniki. Pri zasičenem meshu programska oprema samodejno prilagodi daljše intervale glede na število vozlišč na povezavi, zato jih ni treba ročno prilagajati glede na velikost mesha. Podaljšajte jih premišljeno, samo da prihranite baterijo.


## Air Quality Metrics

Vozlišča s senzorji delcev ali CO₂ poročajo podatke o kakovosti zraka:

| Meritev | Enota | Opis |
|---------|-------|------|
| PM1.0 | µg/m³ | Ultrafini delci |
| PM2.5 | µg/m³ | Fini delci |
| PM10 | µg/m³ | Grobi delci |
| VOC indeks | 1–500 | Hlapne organske spojine, iz Sensirion SGP40, SGP41 ali SEN5x |
| NOx indeks | 1–500 | Dušikovi oksidi, iz Sensirion SGP41 ali SEN5x |
| CO₂ | ppm | Koncentracija ogljikovega dioksida |

Senzorji CO₂, kot je SCD4x, poročajo tudi svojo temperaturo in vlažnost, ki se prikažeta skupaj z zgornjimi odčitki. Iz zgodovine PM2.5 aplikacija dodatno izpelje vrednost **EPA NowCast AQI**.

Odčitek CO₂ je barvno označen glede na resnost (Dobro → Zatohlo → Slabo → Nevarno → Evakuiraj). Za natančna območja ppm, barve in podrobnosti AQI glejte [Meritve vozlišč — Kakovost zraka](node-metrics#air-quality-metrics).

Podatke o kakovosti zraka si lahko ogledate kot informativne kartice na zaslonu s podrobnostmi vozlišča, jih rišete skozi čas in izvozite v CSV.

## Ogled telemetrije

1. Pojdite na **Vozlišča** in izberite vozlišče.
2. Razdelek **Telemetrija** prikaže vrstico za vsako vrsto meritev — Naprava, Okolje, Kakovost zraka, Moč, Gostitelj, PAX in ostale — ne glede na to, ali je vozlišče to meritev poslalo. Vrstica se napolni z odčitki in dobi gumb z grafikonom, ko je vozlišče poslalo to vrsto telemetrije. Prazna vrstica pomeni, da nič ni prispelo, ne pa da senzor manjka. **Tla in voda** je izjema: njena vrstica se prikaže samo, ko vozlišče poroča odčitke tal ali vode.
3. Z gumbom z grafikonom na vrstici odprite zgodovino te meritve, kjer lahko izberete časovno obdobje. Zasloni Naprava, Okolje, Kakovost zraka, Moč, Kakovost signala in Položaj svoje odčitke izvozijo tudi v CSV.

![Zaslon s podrobnostmi vozlišča z odprtim menijem dejanj za telemetrijski grafikon](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Odpravljanje težav

- **Ni prikazanih podatkov okolja?** Oddaljeno vozlišče potrebuje priključen fizični senzor (npr. BME280 na I2C). Telemetrija naprave (baterija, čas delovanja) je vedno na voljo, meritve okolja pa potrebujejo strojno opremo.
- **Zastareli odčitki?** Preverite interval poročanja — zelo dolgi intervali (7200 s ali več) pomenijo, da se podatki posodabljajo redko. Preverite tudi, ali je oddaljeno vozlišče še vedno na povezavi.
- **Konflikt senzorjev na sabnici I2C?** Nekateri senzorji delijo naslove I2C. Če imate na isti sabnici več senzorjev, preverite trke naslovov v serijskem izpisu za odpravljanje napak vozlišča.

## Sorodne teme

- [Meritve vozlišč](node-metrics) — ogled telemetrijskih podatkov na zaslonu s podrobnostmi vozlišča
- [Nastavitve — moduli in skrbništvo](settings-module-admin) — konfiguracija modula telemetrije
- [Enote in jezik](units-and-locale) — enote za prikaz temperature in tlaka
