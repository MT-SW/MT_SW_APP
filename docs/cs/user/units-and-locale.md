---
title: Jednotky, měření a místní nastavení
parent: Průvodce uživatele
nav_order: 16
last_updated: 2026-10-21
description: Jak aplikace formátuje teplotu, vzdálenost, rychlost a další veličiny podle místního nastavení vašeho zařízení.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Jednotky, měření a místní nastavení

Aplikace MT_SW automaticky zobrazuje teploty, vzdálenosti, rychlosti a časy v jednotkách, které má vaše zařízení nastavené. Pokud nastavení vašeho zařízení nedokáže vyjádřit jednotky, které chcete, přepíše je nastavení **Jednotky** v aplikaci.

## Jak to funguje

Uzly mesh vždy přenášejí data v **metrických jednotkách** (metry, °C, m/s, hPa atd.). Když aplikace data přijme, převede je a zobrazí v jednotkovém systému, který určuje místní nastavení vašeho zařízení.

Na Androidu jsou předvolby měření určeny nastavením systému **Jazyk a oblast**. Na počítači (JVM) aplikace používá výchozí `Locale` JVM.

Jednotky se řídí **oblastí** vašeho zařízení, ne jazykem zobrazení. Prosté jazyky — například **English** v nastavení jazyka aplikace nebo v jazyce pro aplikaci v Androidu — ponechávají oblast, kterou máte v zařízení. Volba, která má vlastní oblast, například **English (Canada)**, ji přepíše a přinese s sebou jednotky té oblasti. Na Androidu 16+ systémová předvolba **Systém měření** přepíše oblast u vzdálenosti, rychlosti a dalších veličin — ale ne u teploty, ta se dál řídí oblastí.

> 💡 **Tip:** Ve výchozím stavu není co nastavovat — změníte-li systémové předvolby měření, každá obrazovka v MT_SW se aktualizuje automaticky. Pokud vaše zařízení nenabízí funkční nastavení oblasti nebo měření (některé verze od výrobců ho nemají), nastavte **Nastavení → Jednotky** v aplikaci.

## Obrazovka uzlu je oddělená

**Nastavení → Konfigurace zařízení → Displej → Jednotky displeje** nastavuje obrazovku na uzlu, ne aplikaci. Nastavení **12hodinový formát** také, a obě platí jen pro displej uzlu. Teplota na této obrazovce má vlastní nastavení **Zobrazit ve Fahrenheitech** v modulu Telemetrie uzlu. Viz [referenční příručka modulu Telemetrie](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) na meshtastic.org.

Pokud váš seznam uzlů ukazuje míle, zatímco obrazovka uzlu ukazuje kilometry, je to proto: obě hodnoty se nastavují na různých místech. Změna nastavení uzlu nikdy nemění to, co aplikace zobrazuje. Možnosti na straně zařízení najdete v příručce [Konfigurace displeje](https://meshtastic.org/docs/configuration/radio/display) na meshtastic.org.

## Teplota

Hodnoty teploty z environmentálních senzorů se přenášejí jako **°C** a zobrazují se podle předvolby jednotky teploty vašeho zařízení.

![Metriky prostředí s teplotou](../../assets/screenshots/nodes_environment_metrics.png)

| Vaše nastavení | Uvidíte |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Ovlivňuje to všechna zobrazení teploty v aplikaci: telemetrii prostředí uzlu, teplotu půdy, rosný bod a osy grafů telemetrie.

Teplota se řídí předvolbou **teploty** vašeho místního nastavení nezávisle na soustavě vzdáleností. Místní nastavení, která kombinují soustavy, fungují správně — telefon ve Spojeném království ukazuje míle pro vzdálenost, ale **°C** pro teplotu. Na Androidu 14+ předvolba **Teplota** (Nastavení → Systém → Jazyky → Regionální předvolby) přepíše výchozí nastavení místa.

## Vzdálenost a nadmořská výška

Vzdálenosti mezi uzly a výšky GPS se přenášejí jako **metry** a automaticky se přepočítávají a převádějí.

![Zobrazení informací o vzdálenosti](../../assets/screenshots/nodes_distance_info.png)

| Vaše nastavení | Malá vzdálenost | Velká vzdálenost | Nadmořská výška |
|---|---|---|---|
| Metrické | 350 m | 2,5 km | 1 200 m |
| Imperiální (USA) | 1 148 ft | 1,6 mi | 3 937 ft |

Aplikace používá přirozené škálování — krátké vzdálenosti zůstávají v metrech nebo stopách, delší se automaticky přepnou na kilometry nebo míle.

### Kde se zobrazují

- **Seznam uzlů** — vzdálenost a směr ke každému uzlu
- **Detail uzlu** — nadmořská výška, vzdálenost od vaší polohy
- **Mapa** — vzdálenosti k bodům zájmu, vzdálenosti jednotlivých skoků trasování
- **Kompas** — vzdálenost k vybranému uzlu

## Rychlost

Pozemní rychlost z GPS se zobrazuje v jednotce rychlosti, kterou preferuje vaše místní nastavení.

| Vaše nastavení | Uvidíte |
|---|---|
| Metrické | 12 km/h |
| Imperiální (USA) | 7 mph |

## Vítr

Rychlost větru, nárazy a utišení senzor přenáší v **m/s** a aplikace je převádí pro zobrazení — ukazuje jednotku, kterou v dané oblasti používají předpovědi počasí, ne surovou jednotku senzoru.

| Vaše nastavení | Uvidíte |
|---|---|
| Metrické | 18,0 km/h |
| Imperiální (USA) | 11,2 mph |

Všechny tři se zobrazují ve stejné jednotce všude: v sekci prostředí na detailu uzlu, v záznamu telemetrie prostředí a v grafech.

## Hmotnost

Údaje z připojené váhy se přenášejí v **kg** a pro zobrazení se převádějí.

| Vaše nastavení | Uvidíte |
|---|---|
| Metrické | 1,50 kg |
| Imperiální (USA) | 3,31 lb |

## Srážky

Měření srážek (součty za 1 hodinu a 24 hodin) se přenášejí v **mm** a pro zobrazení se převádějí.

| Vaše nastavení | Uvidíte |
|---|---|
| Metrické | 12,0 mm |
| Imperiální (USA) | 0,47 in |

## Jednotky, které se nikdy nemění

Některé jednotky jsou mezinárodní standardy a zobrazují se stejně bez ohledu na místní nastavení:

| Veličina | Jednotka | Proč |
|---|---|---|
| Tlak vzduchu | hPa | Mezinárodní meteorologický standard |
| Směr / azimut | ° (stupně) | Univerzální navigační konvence |
| Záření | µR/h | Standardní jednotka dozimetrie |
| Souřadnice GPS | desetinné stupně | Univerzální zeměpisný standard |
| Vlhkost, baterie, vlhkost půdy | % | Univerzální |
| Velikosti dat a přenosové rychlosti | B, kB, MB, GB (desítkově: 1 MB je 1 000 000 bajtů) | Odpovídá údajům o úložišti, které zobrazuje Android; samotné číslo se formátuje podle místního nastavení |

## Datum a čas

Všechny časové údaje v aplikaci — naposledy slyšeno, časy zpráv, záznamy telemetrie, osy grafů — se řídí předvolbami data a času vašeho zařízení.

| Nastavení | Co řídí | Příklad |
|---|---|---|
| **24hodinový čas** | Formát času | 14:30 nebo 2:30 PM |
| **Formát data** | Pořadí dne a měsíce | 09.05.2026 nebo 05.09.2026 |

Aplikace tam, kde to dává smysl, používá také **relativní čas** — například „před 5 min“ nebo „před 2 hodinami“ v seznamu uzlů — a ten se automaticky přeloží do jazyka vašeho zařízení.

## Změna soustavy měření

Ve výchozím stavu aplikace sleduje vaše zařízení a soustava měření (metrická nebo imperiální) je navázaná na nastavení oblasti:

1. Otevřete **Nastavení Androidu → Systém → Jazyk a oblast**
2. Změňte **Oblast**
3. Vraťte se do MT_SW — hodnoty se ihned aktualizují

Na Androidu 16+ systémová předvolba **Systém měření** přepíše oblast u vzdálenosti, rychlosti a dalších veličin — ale ne u teploty. Teplota se řeší zvlášť a na Androidu 14+ ji přepíšete samostatně v **Regionální předvolby → Teplota**.

Ne každá anglická oblast je zcela metrická. **English (United Kingdom)** používá pro vzdálenosti míle a stopy, takže seznam uzlů ukazuje míle a nadmořskou výšku ve stopách. Pro metrické vzdálenosti nastavte v aplikaci **Jednotky** na Metrické (viz [Přepsání jednotek v aplikaci](#overriding-the-units-in-the-app)), nebo zvolte plně metrickou oblast, například English (Canada), English (Ireland) nebo English (New Zealand).

Některé telefony nenabízejí nabídku **Regionální předvolby** vůbec a uvádějí jen English (United States). Na těchto zařízeních použijte nastavení **Jednotky** v aplikaci (viz [Přepsání jednotek v aplikaci](#overriding-the-units-in-the-app)).

### Přepsání jednotek v aplikaci

Ne každé zařízení dokáže vyjádřit každou předvolbu — některé verze od výrobců žádné regionální předvolby nemají, některé nabízejí jen jednu
anglickou variantu a oblasti Spojeného království jsou pro vzdálenosti imperiální, i když byste raději četli nadmořskou výšku
v metrech. Pro tyto případy má aplikace vlastní přepínač:

1. V MT_SW otevřete **Nastavení → Jednotky**
2. Zvolte **Výchozí systému**, **Metrické**, nebo **Imperiální**
3. Každá obrazovka se ihned aktualizuje — restart není potřeba

**Výchozí systému** sleduje oblast a nastavení měření vašeho telefonu nebo počítače. Vynucené **Metrické** nebo **Imperiální** platí pro
všechno včetně teploty (metrické → °C, imperiální → °F), i tam, kde systémové regionální předvolby říkají jinak.
Nastavení existuje na Androidu i na počítači.

## Související témata

- [Metriky uzlu](node-metrics) — kde se zobrazují teplota, vzdálenost a hodnoty senzorů
- [Telemetrie a senzory](telemetry-and-sensors) — senzory, které tato měření vytvářejí
- [Měření a formátování](../developer/measurement) — referenční dokumentace pro vývojáře k formátovacím nástrojům
- [Nastavení — Rádio a uživatel](settings-radio-user) — nastavení Displeje, které určuje jednotky na obrazovce uzlu
- [Konfigurace displeje](https://meshtastic.org/docs/configuration/radio/display) — jednotky, hodiny a nastavení kompasu pro obrazovku uzlu, na meshtastic.org
