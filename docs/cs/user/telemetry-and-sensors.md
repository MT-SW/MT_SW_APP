---
title: Telemetrie a senzory
parent: Průvodce uživatele
nav_order: 9
last_updated: 2026-11-15
description: Data ze senzorů v meshi — podporované environmentální, kvalitativní a senzory napájení, plus návody na nastavení a zobrazení.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetrie a senzory

Uzly mesh mohou sbírat a sdílet data ze senzorů napříč meshovou sítí. Telemetrie umožňuje uzlům s senzory vysílat informace o prostředí, napájení a stavu zařízení, které jsou vidět na obrazovce detailu uzlu a zaznamenávají se v čase.

## Telemetrie zařízení

Všechny uzly mesh hlásí základní telemetrii zařízení:

| Metrika | Popis | Typický rozsah |
|--------|-------------|---------------|
| Úroveň baterie | Procento nabití | 0–100 % |
| Napětí | Napětí baterie | 3,0–4,2 V (LiPo) |
| ChUtil | % lokálního vysílacího času v používání | 0–100 % |
| AirUtil | % poslední hodiny, během kterých uzel vysílal | 0–100 % |
| Doba běhu | Sekundy od posledního spuštění | Podle situace |

## Environmentální senzory

Podporované environmentální senzory:

### Teplota a vlhkost

| Senzor | Teplota | Vlhkost | Tlak | Poznámky |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Doporučený všestranný |
| BME680 | ✓ | ✓ | ✓ | Přidává odpor plynu/IAQ |
| SHT31 | ✓ | ✓ | — | Vysoká přesnost |
| MCP9808 | ✓ | — | — | Přesná teplota |
| LPS22 | — | — | ✓ | Pouze tlak |

### Kvalita vzduchu

| Senzor | Metrika | Poznámky |
|--------|--------|-------|
| BME680 | Odpor plynu / IAQ | Těkavé organické látky |
| PMSA003I | PM1.0, PM2.5, PM10 | Viz [Metriky kvality vzduchu](#metriky-kvality-vzduchu) |
| SEN55 | PM, VOC, NOx, teplota, vlhkost | Více senzorů v jednom. Jeho indexy VOC a NOx se zobrazují jako karty a série v grafech |
| SEN6x | PM, CO₂, teplota, vlhkost | Jeho stavový registr se vždy exportuje; když hlásí chybu (ventilátor, RH&T, plyn, CO₂, HCHO nebo PM), názvy chyb se zobrazí jako karta Stav senzoru a u každého záznamu kvality vzduchu |

### Půda

| Metrika | Jednotka | Poznámky |
|--------|------|-------|
| Teplota půdy | °C / °F | Hlášeno spolu s vlhkostí půdy sondami pro půdu |
| Vlhkost půdy | % | Objemový obsah vody |

Obě se zobrazují jako informační karty na obrazovce detailu uzlu, vedle ostatních údajů prostředí.

Chemické údaje sond pro půdu a sond pro kvalitu vody (pH, vodivost, slanost, NPK, rozpuštěný kyslík, ORP, zákal, dusičnany, amonné ionty, potřeba kyslíku, sluneční záření) se objeví jako řádek informačních karet **Půda a voda** na obrazovce detailu uzlu, jakmile uzel některý z nich nahlásí, a jsou zahrnuty v exportu databáze uzlů. Nemá graf ani obrazovku záznamu a řádek nemá tlačítko pro vyžádání dat.

### Světlo a UV

| Senzor | Metrika |
|--------|--------|
| OPT3001 | Okolní světlo (lux) |
| VEML7700 | Okolní světlo (lux) |
| LTR390 | UV index |

### Počasí a další údaje

| Metrika | Jednotka | Kde se zobrazuje |
|--------|------|------------------|
| Rychlost větru | km/h nebo mph | Karta a graf. Senzory hlásí metry za sekundu; aplikace převádí podle vašeho nastavení jednotek a graf používá stejnou jednotku jako karta |
| Směr větru, náraz a utišení | stupně, km/h nebo mph | Uvedeno u každého údaje na obrazovce Metriky prostředí; nekreslí se do grafu |
| Srážky za poslední hodinu a za posledních 24 hodin | mm nebo in | Uvedeno u každého údaje na obrazovce Metriky prostředí; nekreslí se do grafu |
| Blesky, údery za poslední hodinu a vzdálenost bouře | počet, km nebo mi | Karta a uvedeno u každého údaje na obrazovce Metriky prostředí; nekreslí se do grafu. Z detektoru AS3935. Vzdálenost bouře je vždy v km nebo mi, protože detektor určuje celé kilometry |
| Záření | µR/h | Karta a graf |
| Hmotnost | kg nebo lb | Jen karta — tenzometrické snímače, například váha pro úl |
| Vzdálenost | mm nebo in | Jen karta — výška hladiny, z senzoru vzdálenosti |
| Rosný bod | °C nebo °F | Jen karta — počítá se z teploty a vlhkosti |
| Teplota 1-Wire | °C nebo °F | Karta a graf, až osm sond typu DS18B20 |
| Napětí ADC | V | Karta a graf, až osm surových analogových kanálů |

## Metriky napájení

Uzly se senzory napájení řady INA mohou hlásit:

| Metrika | Popis |
|--------|-------------|
| Napětí | Napětí na jednotlivém kanálu |
| Proud | Odběr proudu jednotlivého kanálu, v mA |

Obrazovka detailu uzlu zobrazuje karty jen pro čtení pro každý kanál, který nahlásil data, až osm. Tlačítko grafu u řádku **Metriky napájení** otevře obrazovku grafu, která zobrazuje čip pro každý kanál, který nahlásil data — až osm — a vykreslí zvolený. Kanál tam přejmenujete v popisku pod čipy na něco jako Solár nebo Baterie. Samostatný údaj o výkonu ve wattech neexistuje; aplikace kreslí napětí a proud a výkon z nich nepočítá.

Užitečné pro sledování nabíjení solárem nebo stavu baterie na vzdálených uzlech.

## Nastavení telemetrie

1. Přejděte na **Nastavení → Konfigurace modulů → Telemetrie**.
2. Každá skupina metrik má vlastní přepínač zapnutí a vlastní interval:
   - **Metriky zařízení** — baterie, napětí, doba běhu, ChUtil a AirUtil. Jeho přepínač **Vysílat metriky zařízení** se zobrazuje jen u firmwaru 2.7.13 a novějšího. Po vypnutí uzel přestane tyto metriky vysílat do meshe, ale stále je posílá připojené aplikaci; na starším firmwaru lze změnit interval, ale vysílání zastavit nelze
   - **Metriky prostředí** — teplota, vlhkost, tlak a další údaje senzorů
   - **Metriky kvality vzduchu** — údaje o částicích a CO₂
   - **Metriky napájení** — údaje o napětí a proudu pro jednotlivé kanály

   U prostředí je navíc přepínač **Zobrazit na obrazovce zařízení**, který ukáže jeho údaje na obrazovce uzlu, a
   **Zobrazit ve Fahrenheitech**, který tam zobrazí teploty ve Fahrenheitech. U napájení slouží k témuž účelu
   **Obrazovka napájení**.

### Výběr intervalu

Tyto hodnoty jsou jmenovité, nejsou to pevné rozvrhy. Na přeplněném meshi firmware automaticky prodlouží intervaly
podle počtu uzlů online, takže je nemusíte ručně ladit podle velikosti meshe.
Prodlužujte je záměrně, jen abyste ušetřili baterii.


## Metriky kvality vzduchu

Uzly se senzory částic nebo CO₂ hlásí data o kvalitě vzduchu:

| Metrika | Jednotka | Popis |
|--------|------|-------------|
| PM1.0 | µg/m³ | Ultrajemné částice |
| PM2.5 | µg/m³ | Jemné částice |
| PM10 | µg/m³ | Hrubé částice |
| Index VOC | 1–500 | Těkavé organické látky, ze senzoru Sensirion SGP40, SGP41 nebo SEN5x |
| Index NOx | 1–500 | Oxidy dusíku, ze senzoru Sensirion SGP41 nebo SEN5x |
| CO₂ | ppm | Koncentrace oxidu uhličitého |

Senzory CO₂, jako SCD4x, také hlásí svou vlastní teplotu a vlhkost, které se zobrazují vedle výše uvedených údajů. Z historie PM2.5 aplikace navíc odvozuje hodnotu **EPA NowCast AQI**.

Údaj CO₂ je barevně odstupňován podle závažnosti (Dobré → Dusno → Špatné → Nebezpečné → Evakuovat). Přesné hranice ppm, barvy a podrobnosti AQI najdete v [Metriky uzlu — Kvalita vzduchu](node-metrics#metriky-kvality-vzduchu).

Data o kvalitě vzduchu lze zobrazit jako informační karty na obrazovce detailu uzlu, vykreslit v čase do grafu a exportovat do CSV.

## Zobrazení telemetrie

1. Přejděte na **Uzly** a vyberte uzel.
2. Sekce **Telemetrie** vypisuje řádek pro každý typ metriky — Zařízení, Prostředí, Kvalita vzduchu, Napájení, Host, PAX a další — ať už tento uzel nahlásil cokoli, nebo ne. Řádek se naplní údaji a získá tlačítko grafu, jakmile uzel odešle daný druh telemetrie. Prázdný řádek znamená, že nic nedorazilo, ne že senzor chybí. Výjimkou je **Půda a voda**: jeho řádek se objeví, až uzel nahlásí údaje o půdě nebo vodě.
3. Tlačítkem grafu na řádku otevřete historii dané metriky, kde můžete zvolit časové období. Obrazovky Zařízení, Prostředí, Kvalita vzduchu, Napájení, Kvalita signálu a Poloha také exportují své údaje do CSV.

![Obrazovka detailu uzlu s otevřenou nabídkou akcí telemetrického grafu](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Řešení potíží

- **Nezobrazují se údaje o prostředí?** Vzdálený uzel potřebuje připojený fyzický senzor (např. BME280 na I2C). Telemetrie zařízení (baterie, doba běhu) je vždy k dispozici, ale metriky prostředí vyžadují hardware.
- **Zastaralé hodnoty?** Zkontrolujte interval hlášení — velmi dlouhé intervaly (7200 s a více) znamenají, že se data aktualizují zřídka. Ověřte také, že vzdálený uzel je stále online.
- **Konflikt senzorů na sběrnici I2C?** Některé senzory sdílejí adresy I2C. Pokud máte na jedné sběrnici více senzorů, zkontrolujte kolize adres v sériovém ladicím výstupu uzlu.

## Související témata

- [Metriky uzlu](node-metrics) — zobrazení telemetrie na obrazovce detailu uzlu
- [Nastavení — Moduly a správa](settings-module-admin) — konfigurace modulu telemetrie
- [Jednotky a místní nastavení](units-and-locale) — zobrazovací jednotky teploty a tlaku
