---
title: Telemeetria ja andurid
parent: Kasutusjuhend
nav_order: 9
last_updated: 2026-11-15
description: Sensor data on the mesh — supported environment, air quality, and power sensors, plus configuration and viewing guides.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemeetria ja andurid

Kärgvõrgu sõlmed saavad koguda ja jagada andurite andmeid kärgvõrgu üle. Telemeetria võimaldab anduritega varustatud sõlmedel edastada keskkonna-, toite- ja seadme tervise teavet, mis on nähtav sõlme üksikasjade ekraanil ja salvestatakse aja jooksul logisse.

## Seadme telemeetria

Kõik kärgvõrgu sõlmed edastavad põhilist seadme telemeetriat:

| Mõõdik | Kirjeldus | Tüüpiline vahemik |
|--------|-------------|---------------|
| Akutase | Laetuse protsent | 0–100% |
| Pinge | Aku pinge | 3,0–4,2 V (LiPo) |
| ChUtil | % kohalikust õhuajast, mis on kasutusel | 0–100% |
| AirUtil | % viimasest tunnist, mille see sõlm edastas | 0–100% |
| Tööaeg | Sekundid viimasest käivitusest | Erinev |

## Keskkonnaandurid

Toetatud keskkonnaandurid:

### Temperatuur ja õhuniiskus

| Andur | Temperatuur | Õhuniiskus | Rõhk | Märkused |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Soovitatav kõik-ühes |
| BME680 | ✓ | ✓ | ✓ | Lisab gaasitakistuse/IAQ |
| SHT31 | ✓ | ✓ | — | Kõrge täpsus |
| MCP9808 | ✓ | — | — | Täpne temperatuur |
| LPS22 | — | — | ✓ | Ainult rõhk |

### Õhukvaliteet

| Andur | Mõõdik | Märkused |
|--------|--------|-------|
| BME680 | Gaasitakistus / IAQ | Lenduvad orgaanilised ühendid |
| PMSA003I | PM1.0, PM2.5, PM10 | Vt [Õhukvaliteedi mõõdikud](#õhukvaliteedi-mõõdikud) |
| SEN55 | PM, VOC, NOx, temperatuur, õhuniiskus | Mitme anduriga. Tema VOC ja NOx indeksid kuvatakse kaartidena ja graafiku sarjadena |
| SEN6x | PM, CO₂, temperatuur, õhuniiskus | Tema olekuregister eksporditakse alati; kui see teatab veast (ventilaator, RH&T, gaas, CO₂, HCHO või PM), ilmuvad vea nimed kaardina Anduri olek ja iga õhukvaliteedi logikirje juures |

### Pinnas

| Mõõdik | Ühik | Märkused |
|--------|------|-------|
| Pinnase temperatuur | °C / °F | Edastatakse koos pinnase niiskusega pinnasesondide poolt |
| Pinnase niiskus | % | Mahuline veesisaldus |

Mõlemad ilmuvad sõlme üksikasjade ekraanil infokaartidena teiste keskkonnanäitude kõrval.

Pinnasesondi ja veekvaliteedi sondi keemia (pH, juhtivus, soolsus, NPK, lahustunud hapnik, ORP, hägusus, nitraat, ammoonium, hapnikuvajadus, päikesekiirgus) ilmub sõlme üksikasjade ekraanil infokaartide reana **Pinnas ja vesi**, kui sõlm mõnda neist edastab, ning see on kaasatud sõlmede andmebaasi ekspordisse. Sellel real pole graafikut ega logiekraani ja real pole päringunuppu.

### Valgus ja UV

| Andur | Mõõdik |
|--------|--------|
| OPT3001 | Ümbritsev valgus (luksid) |
| VEML7700 | Ümbritsev valgus (luksid) |
| LTR390 | UV indeks |

### Ilm ja muud näidud

| Mõõdik | Ühik | Kus see ilmub |
|--------|------|------------------|
| Tuule kiirus | km/h või mph | Kaart ja graafik. Andurid edastavad meetrit sekundis; rakendus teisendab selle vastavalt sinu ühikuseadele ning graafik kasutab sama ühikut mis kaart |
| Tuule suund, puhang ja vaikus | kraadid, km/h või mph | Loetletud iga näiduga keskkonnamõõdikute ekraanil; graafikut pole |
| Sademed, viimane tund ja viimased 24 tundi | mm või in | Loetletud iga näiduga keskkonnamõõdikute ekraanil; graafikut pole |
| Välk, löögid viimasel tunnil ja torni kaugus | arv, km või mi | Kaart ja loetletud iga näiduga keskkonnamõõdikute ekraanil; graafikut pole. AS3935 detektorilt. Torni kaugus on alati km või mi, sest detektor eristab ainult täiskilomeetreid |
| Kiirgus | µR/h | Kaart ja graafik |
| Kaal | kg või lb | Ainult kaart — koormusandurid, näiteks mesilakaal |
| Kaugus | mm või in | Ainult kaart — veetase kaugusanduriga |
| Kastepunkt | °C või °F | Ainult kaart — arvutatud temperatuuri ja õhuniiskuse järgi |
| 1-Wire temperatuur | °C või °F | Kaart ja graafik, kuni kaheksa DS18B20-tüüpi sondi |
| ADC pinge | V | Kaart ja graafik, kuni kaheksa toorest analoogkanalit |

## Toitemõõdikud

INA-sarja toiteanduritega sõlmed võivad edastada:

| Mõõdik | Kirjeldus |
|--------|-------------|
| Pinge | Kanali kaupa pingenäit |
| Vool | Kanali kaupa voolutarve milliamprites |

Sõlme üksikasjade ekraan näitab kirjutuskaitstud kaarte iga kanali kohta, mis on andmeid edastanud, kuni kaheksa. Graafikunupp real **Toitemõõdikud** avab graafiku ekraani, mis loetleb valiku iga andmeid edastanud kanali kohta — kuni kaheksa — ja joonistab valitud kanali. Nimeta kanal seal ümber, valikute all olevas sildiväljas, näiteks Päike või Aku. Eraldi vattide näit puudub; rakendus joonistab pinge ja voolu graafikut ega arvuta neist võimsust.

Kasulik kaugsõlmedel päikeselaadimise või aku tervise jälgimiseks.

## Telemeetria seadistamine

1. Ava **Seaded → Mooduli seadistus → Telemeetria**.
2. Igal mõõdikurühmal on oma sisselülitamise lüliti ja oma intervall:
   - **Seadme mõõdikud** — aku, pinge, tööaeg, ChUtil ja AirUtil. Selle lüliti **Edasta seadme mõõdikud** ilmub ainult püsivaral 2.7.13 ja uuematel. Väljalülitatuna sõlm lõpetab nende mõõdikute edastamise kärgvõrku, kuid saadab need ikka ühendatud rakendusele; vanemal püsivaral saab intervalli muuta, kuid edastust peatada mitte
   - **Keskkonnamõõdikud** — temperatuur, õhuniiskus, rõhk ja muud anduri näidud
   - **Õhukvaliteedi mõõdikud** — tahkete osakeste ja CO₂ näidud
   - **Toitemõõdikud** — kanalite kaupa pinge- ja voolunäidud

   Keskkonnal on lisalüliti **Näita seadme ekraanil**, et näidata selle näite sõlme enda ekraanil, ja **Kuva Fahrenheit**, et näidata seal temperatuure Fahrenheitis. Toitel on sama eesmärgi jaoks **Toite ekraan**.

### Intervalli valimine

Need on ligikaudsed väärtused, mitte kindlad ajakavad. Tihedas kärgvõrgus taandab püsivara automaatselt pikemate intervallide poole sõltuvalt sellest, mitu sõlme on võrgus, seega ei pea neid kärgvõrgu suuruse järgi käsitsi reguleerima. Pikenda neid tahtlikult ainult aku säästmiseks.


## Õhukvaliteedi mõõdikud

Tahkete osakeste või CO₂ anduritega sõlmed edastavad õhukvaliteedi andmeid:

| Mõõdik | Ühik | Kirjeldus |
|--------|------|-------------|
| PM1.0 | µg/m³ | Ülipeened tahked osakesed |
| PM2.5 | µg/m³ | Peenosakesed |
| PM10 | µg/m³ | Jämedad tahked osakesed |
| VOC indeks | 1–500 | Lenduvad orgaanilised ühendid, Sensirion SGP40, SGP41 või SEN5x anduritest |
| NOx indeks | 1–500 | Lämmastikoksiidid, Sensirion SGP41 või SEN5x anduritest |
| CO₂ | ppm | Süsinikdioksiidi kontsentratsioon |

CO₂ andurid nagu SCD4x edastavad ka oma temperatuuri ja õhuniiskuse, mis ilmuvad ülaltoodud näitude kõrval. PM2.5 ajaloost tuletab rakendus lisaks väärtuse **EPA NowCast AQI**.

CO₂ näit on raskusastme järgi värvikoodiga (Hea → Umbne → Halb → Ohtlik → Evakueeru). Täpsed ppm-vahemikud, värvid ja AQI üksikasjad leiad lehelt [Sõlme mõõdikud — Õhukvaliteet](node-metrics#õhukvaliteedi-mõõdikud).

Õhukvaliteedi andmeid saab vaadata sõlme üksikasjade ekraanil infokaartidena, jälgida aja jooksul graafikul ja eksportida CSV-na.

## Telemeetria vaatamine

1. Ava **Sõlmed** ja vali sõlm.
2. Jaotis **Telemeetria** loetleb rea iga mõõdikutüübi kohta — Seade, Keskkond, Õhukvaliteet, Toide, Host, PAX ja ülejäänud — olenemata sellest, kas see sõlm on seda edastanud. Rida täitub näitudega ja saab graafikunupu, kui sõlm on seda tüüpi telemeetria saatnud. Tühi rida tähendab, et midagi pole saabunud, mitte et andur puudub. **Pinnas ja vesi** on erand: selle rida ilmub ainult siis, kui sõlm edastab pinnase- või veenäitusid.
3. Kasuta rea graafikunuppu, et avada selle mõõdiku ajalugu ja valida ajavahemik. Seadme, keskkonna, õhukvaliteedi, toite, signaali kvaliteedi ja asukoha ekraanid eksportivad oma näidud samuti CSV-na.

![Sõlme üksikasjade ekraan telemeetria graafikute tegevusmenüüga](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Tõrkeotsing

- **Keskkonnaandmeid ei kuvata?** Kaugsõlmega peab olema ühendatud füüsiline andur (nt BME280 I2C-l). Seadme telemeetria (aku, tööaeg) on alati saadaval, kuid keskkonnamõõdikud nõuavad riistvara.
- **Vanad näidud?** Kontrolli edastamise intervalli — väga pikad intervallid (7200 s+) tähendavad, et andmed uuenevad harva. Kontrolli ka, et kaugsõlm on endiselt võrgus.
- **Anduri konflikt I2C-siinil?** Mõned andurid jagavad I2C-aadresse. Kui sama siini peal on mitu andurit, kontrolli sõlme jadasilumise väljundist aadressikonflikte.

## Seotud teemad

- [Sõlme mõõdikud](node-metrics) — telemeetria andmete vaatamine sõlme üksikasjade ekraanil
- [Seaded — Moodulid ja admin](settings-module-admin) — telemeetria mooduli seadistus
- [Ühikud ja lokaat](units-and-locale) — temperatuuri ja rõhu kuvamise ühikud
