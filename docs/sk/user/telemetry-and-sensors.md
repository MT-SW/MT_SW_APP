---
title: Telemetria a senzory
parent: Používateľská príručka
nav_order: 9
last_updated: 2026-11-15
description: Údaje zo senzorov v mesh sieti — podporované senzory prostredia, kvality vzduchu a napájania, plus návody na nastavenie a zobrazenie.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetria a senzory

Uzly v mesh sieti môžu zbierať a zdieľať údaje zo senzorov v celej sieti. Telemetria umožňuje uzlom s senzormi vysielať údaje o prostredí, napájaní a stave zariadenia, ktoré sú viditeľné na obrazovke detailu uzla a zaznamenávajú sa v čase.

## Telemetria zariadenia

Všetky uzly v mesh sieti hlásia základnú telemetriu zariadenia:

| Metrika | Popis | Typický rozsah |
|--------|-------------|---------------|
| Úroveň batérie | Percento nabitia | 0–100 % |
| Napätie | Napätie batérie | 3,0–4,2 V (LiPo) |
| ChUtil | % lokálneho vysielacieho času v použití | 0–100 % |
| AirUtil | % poslednej hodiny, počas ktorej uzol vysielal | 0–100 % |
| Doba behu | Sekundy od posledného spustenia | Rôzne |

## Senzory prostredia

Podporované senzory prostredia:

### Teplota a vlhkosť

| Senzor | Teplota | Vlhkosť | Tlak | Poznámky |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Odporúčaný všestranný senzor |
| BME680 | ✓ | ✓ | ✓ | Pridáva odpor plynu/IAQ |
| SHT31 | ✓ | ✓ | — | Vysoká presnosť |
| MCP9808 | ✓ | — | — | Presná teplota |
| LPS22 | — | — | ✓ | Iba tlak |

### Kvalita vzduchu

| Senzor | Metrika | Poznámky |
|--------|-------|-------|
| BME680 | Odpor plynu / IAQ | Prchavé organické látky |
| PMSA003I | PM1.0, PM2.5, PM10 | Pozri [Metriky kvality vzduchu](#metriky-kvality-vzduchu) |
| SEN55 | PM, VOC, NOx, teplota, vlhkosť | Viacsenzorový. Jeho indexy VOC a NOx sa zobrazujú ako karty a série v grafe |
| SEN6x | PM, CO₂, teplota, vlhkosť | Jeho stavový register sa vždy exportuje; ak nahlási chybu (ventilátor, RH&T, plyn, CO₂, HCHO alebo PM), názvy chýb sa zobrazia ako karta Stav senzora a pri každom zázname kvality vzduchu |

### Pôda

| Metrika | Jednotka | Poznámky |
|--------|------|-------|
| Teplota pôdy | °C / °F | Hlásia ju sondy pôdy spolu s vlhkosťou pôdy |
| Vlhkosť pôdy | % | Objemový obsah vody |

Obe sa zobrazujú ako informačné karty na obrazovke detailu uzla, vedľa ostatných údajov o prostredí.

Chémia sond pôdy a sond kvality vody (pH, vodivosť, slanosť, NPK, rozpustený kyslík, ORP, zákal, dusičnany, amónium, potreba kyslíka, solárne ožiarenie) sa zobrazuje ako riadok informačných kariet **Pôda a voda** na obrazovke detailu uzla, akonáhle uzol niektorú z týchto hodnôt nahlási, a je zahrnutá aj v exporte databázy uzlov. Nemá graf ani obrazovku záznamov a riadok nemá tlačidlo na vyžiadanie.

### Svetlo a UV

| Senzor | Metrika |
|--------|--------|
| OPT3001 | Okolité svetlo (lux) |
| VEML7700 | Okolité svetlo (lux) |
| LTR390 | UV index |

### Počasie a ďalšie hodnoty

| Metrika | Jednotka | Kde sa zobrazuje |
|--------|--------|------------------|
| Rýchlosť vetra | km/h alebo mph | Karta a graf. Senzory hlásia metre za sekundu; aplikácia prevádza na vašu jednotku, a graf používa rovnakú jednotku ako karta |
| Smer vetra, náraz a útlm | stupne, km/h alebo mph | Uvedené pri každom údaji na obrazovke Metriky prostredia; nie sú v grafe |
| Zrážky, posledná hodina a posledných 24 hodín | mm alebo in | Uvedené pri každom údaji na obrazovke Metriky prostredia; nie sú v grafe |
| Blesky, údery za poslednú hodinu a vzdialenosť búrky | počet, km alebo mi | Karta a uvedené pri každom údaji na obrazovke Metriky prostredia; nie sú v grafe. Z detektora AS3935. Vzdialenosť búrky je vždy v km alebo mi, pretože detektor rozlišuje celé kilometre |
| Žiarenie | µR/h | Karta a graf |
| Hmotnosť | kg alebo lb | Iba karta — záťažové snímače, napríklad váha úľa |
| Vzdialenosť | mm alebo in | Iba karta — výška hladiny vody, z senzora vzdialenosti |
| Rosný bod | °C alebo °F | Iba karta — vypočítaný z teploty a vlhkosti |
| Teplota 1-Wire | °C alebo °F | Karta a graf, až osem sond typu DS18B20 |
| Napätie ADC | V | Karta a graf, až osem surových analógových kanálov |

## Metriky napájania

Uzly so senzormi napájania rady INA môžu hlásiť:

| Metrika | Popis |
|--------|-------------|
| Napätie | Údaj o napätí pre každý kanál |
| Prúd | Odber prúdu pre každý kanál v mA |

Obrazovka detailu uzla zobrazuje karty len na čítanie pre každý kanál, ktorý nahlásil údaje, až osem. Tlačidlo grafu na riadku **Metriky napájania** otvorí obrazovku grafu, ktorá zobrazí čip pre každý kanál, ktorý nahlásil údaje — až osem — a vykreslí ten, ktorý vyberiete. Kanál tam premenujete v poli s názvom pod čipmi, napríklad na Solár alebo Batéria. Samostatný údaj o výkone (vo wattoch) neexistuje; aplikácia kreslí napätie a prúd a výkon z nich nevypočítava.

Užitočné na sledovanie nabíjania zo solárnych panelov alebo stavu batérie na vzdialených uzloch.

## Nastavenie telemetrie

1. Prejdite na **Nastavenia → Konfigurácia modulov → Telemetria**.
2. Každá skupina metrík má vlastný prepínač zapnutia a vlastný interval:
   - **Metriky zariadenia** — batéria, napätie, doba behu, ChUtil a AirUtil. Jeho prepínač **Vysielať metriky zariadenia** sa zobrazí len vo firmvéri 2.7.13 a novšom. Ak je vypnutý, uzol prestane tieto metriky vysielať do siete, ale stále ich posiela pripojenej aplikácii; na staršom firmvéri môžete zmeniť interval, ale nie zastaviť vysielanie
   - **Metriky prostredia** — teplota, vlhkosť, tlak a ďalšie údaje zo senzorov
   - **Metriky kvality vzduchu** — údaje o prachových časticiach a CO₂
   - **Metriky napájania** — údaje o napätí a prúde pre každý kanál

   Prostredie má dodatočný prepínač **Zobraziť na obrazovke zariadenia**, ktorý zobrazí jeho údaje na vlastnej obrazovke uzla,
   a **Zobrazovať Fahrenheit**, ktorý tam zobrazí teploty vo Fahrenheitoch. Napájanie má na ten istý účel **Obrazovka napájania**.

### Výber intervalu

Tieto hodnoty sú menovité, nie pevné časové plány. V preplnenej sieti firmvér automaticky predlžuje intervaly podľa počtu uzlov online, takže ich nemusíte ručne ladiť podľa veľkosti siete. Predlžujte ich zámerne, len aby ste ušetrili batériu.


## Metriky kvality vzduchu

Uzly so senzormi prachových častíc alebo CO₂ hlásia údaje o kvalite vzduchu:

| Metrika | Jednotka | Popis |
|--------|------|-------------|
| PM1.0 | µg/m³ | Ultrajemné prachové častice |
| PM2.5 | µg/m³ | Jemné prachové častice |
| PM10 | µg/m³ | Hrubé prachové častice |
| Index VOC | 1–500 | Prchavé organické látky, zo senzora Sensirion SGP40, SGP41 alebo SEN5x |
| Index NOx | 1–500 | Oxidy dusíka, zo senzora Sensirion SGP41 alebo SEN5x |
| CO₂ | ppm | Koncentrácia oxidu uhličitého |

Senzory CO₂ ako SCD4x hlásia aj vlastnú teplotu a vlhkosť, ktoré sa zobrazujú spolu s údajmi vyššie. Z histórie PM2.5 aplikácia navyše odvodí hodnotu **EPA NowCast AQI**.

Údaj CO₂ je farebne odlíšený podľa závažnosti (Dobré → Dusno → Zlé → Nebezpečné → Evakuovať). Presné pásma ppm, farby a podrobnosti o AQI pozri v [Metriky uzla — Kvalita vzduchu](node-metrics#metriky-kvality-vzduchu).

Údaje o kvalite vzduchu možno zobraziť ako informačné karty na obrazovke detailu uzla, vykresliť v čase a exportovať do CSV.

## Zobrazenie telemetrie

1. Prejdite na **Uzly** a vyberte uzol.
2. Sekcia **Telemetria** obsahuje riadok pre každý typ metrík — Zariadenie, Prostredie, Kvalita vzduchu, Napájanie, Hostiteľ, PAX a ďalšie — bez ohľadu na to, či tento uzol daný údaj nahlásil. Riadok sa naplní údajmi a získa tlačidlo grafu, akonáhle uzol pošle daný druh telemetrie. Prázdny riadok znamená, že nič neprišlo, nie že senzor chýba. **Pôda a voda** je výnimka: jej riadok sa zobrazí, až keď uzol nahlási údaje o pôde alebo vode.
3. Tlačidlo grafu na riadku otvorí históriu danej metriky, kde môžete vybrať časový rámec. Obrazovky Zariadenie, Prostredie, Kvalita vzduchu, Napájanie, Kvalita signálu a Poloha tiež exportujú svoje údaje do CSV.

![Obrazovka detailu uzla s otvoreným ponukou akcií grafu telemetrie](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Riešenie problémov

- **Nezobrazujú sa údaje o prostredí?** Vzdialený uzol potrebuje pripojený fyzický senzor (napr. BME280 na I2C). Telemetria zariadenia (batéria, doba behu) je vždy dostupná, ale údaje o prostredí vyžadujú hardvér.
- **Zastarané hodnoty?** Skontrolujte interval hlásenia — veľmi dlhé intervaly (7200 s a viac) znamenajú, že údaje sa aktualizujú zriedka. Overte tiež, že vzdialený uzol je stále online.
- **Konflikt senzorov na zbernici I2C?** Niektoré senzory zdieľajú adresy I2C. Ak máte na jednej zbernici viac senzorov, skontrolujte v sériovom ladiacom výstupe uzla, či nedochádza ku kolízii adries.

## Súvisiace témy

- [Metriky uzla](node-metrics) — zobrazenie telemetrických údajov na obrazovke detailu uzla
- [Nastavenia — Moduly a správca](settings-module-admin) — konfigurácia modulu telemetrie
- [Jednotky a jazyk](units-and-locale) — zobrazovacie jednotky teploty a tlaku
