---
title: Jednotky, merania a jazyk
parent: Používateľská príručka
nav_order: 16
last_updated: 2026-10-21
description: Ako aplikácia formátuje teplotu, vzdialenosť, rýchlosť a ďalšie merania podľa jazyka a oblasti vášho zariadenia.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Jednotky, merania a jazyk

Aplikácia MT_SW automaticky zobrazuje teploty, vzdialenosti, rýchlosti a časy v jednotkách, ktoré má vaše zariadenie nastavené. Ak nastavenia zariadenia nedokážu vyjadriť jednotky, ktoré chcete, prepíše ich nastavenie **Jednotky** v aplikácii.

## Ako to funguje

Uzly v mesh sieti vždy vysielajú údaje v **metrických jednotkách** (metre, °C, m/s, hPa atď.). Keď aplikácia tieto údaje prijme, prevedie ich a zobrazí v jednotkovej sústave, ktorú určuje jazyk a oblasť vášho zariadenia.

Na Androide sa vaše nastavenia meraní určujú podľa systémových nastavení **Jazyk a oblasť**. Na počítači (JVM) aplikácia používa predvolený `Locale` JVM.

Jednotky sa riadia **oblasťou** vášho zariadenia, nie jazykom zobrazenia. Všeobecné jazyky — ako **English** v nastavení jazyka aplikácie alebo v jazyku pre aplikáciu v Androide — ponechajú oblasť, ktorú máte nastavenú v zariadení. Voľba, ktorá označuje vlastnú oblasť, napríklad **English (Canada)**, ju prepíše a prinesie jednotky tejto oblasti. Na Androide 16+ systémová predvoľba **Sústava meraní** prepíše oblasť pre vzdialenosť, rýchlosť a ďalšie merania — ale nie pre teplotu, ktorá naďalej nasleduje oblasť.

> 💡 **Tip:** Predvolene nie je čo nastavovať — zmeňte systémové predvoľby merania a každá obrazovka v MT_SW sa automaticky aktualizuje. Ak vaše zariadenie neponúka funkčné nastavenie oblasti alebo merania (niektoré zostavy od výrobcov ho nemajú), nastavte namiesto toho **Nastavenia → Jednotky** v aplikácii.

## Obrazovka uzla je oddelená

**Nastavenia → Konfigurácia zariadenia → Displej → Jednotky displeja** nastavuje obrazovku na uzle, nie aplikáciu. Nastavenie **12-hodinový čas** je rovnaké a platí len pre displej uzla. Teplota na tej obrazovke má vlastné nastavenie **Zobrazovať Fahrenheit** v module Telemetria uzla. Pozri [referenciu modulu Telemetria](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) na meshtastic.org.

Ak vám zoznam uzlov ukazuje míle, zatiaľ čo obrazovka uzla ukazuje kilometre, je to preto, lebo tieto dve veci sa nastavujú na rôznych miestach. Zmena nastavenia uzla nikdy nemení to, čo aplikácia zobrazuje. Možnosti na strane zariadenia nájdete v príručke [Konfigurácia displeja](https://meshtastic.org/docs/configuration/radio/display) na meshtastic.org.

## Teplota

Teplotné hodnoty zo senzorov prostredia sa vysielajú v **°C** a zobrazujú sa podľa predvoľby jednotky teploty vášho zariadenia.

![Metriky prostredia s teplotou](../../assets/screenshots/nodes_environment_metrics.png)

| Vaše nastavenie | Uvidíte |
|---|---|
| Celzius | 22°C |
| Fahrenheit | 72°F |

Toto ovplyvňuje všetky zobrazenia teploty v aplikácii: telemetriu prostredia uzla, teplotu pôdy, rosný bod a osi grafov telemetrie.

Teplota sa riadi predvoľbou **teploty** vašej oblasti, nezávisle od sústavy vzdialeností. Oblasti, ktoré kombinujú sústavy, fungujú správne — telefón v Británii zobrazí míle pre vzdialenosť, ale **°C** pre teplotu. Na Androide 14+ prepíše predvolenú hodnotu oblasti predvoľba **Teplota** (Nastavenia → Systém → Jazyky → Regionálne predvoľby).

## Vzdialenosť a nadmorská výška

Vzdialenosti medzi uzlami a nadmorské výšky GPS sa vysielajú v **metroch** a automaticky sa prepočítavajú a prevádzajú.

![Zobrazenie vzdialenosti](../../assets/screenshots/nodes_distance_info.png)

| Vaše nastavenie | Malá vzdialenosť | Veľká vzdialenosť | Nadmorská výška |
|---|---|---|---|
| Metrické | 350 m | 2,5 km | 1 200 m |
| Imperiálne (US) | 1 148 ft | 1,6 mi | 3 937 ft |

Aplikácia používa prirodzené škálovanie — krátke vzdialenosti zostávajú v metroch alebo stopách, dlhšie sa automaticky prepnú na kilometre alebo míle.

### Kde sa to zobrazuje

- **Zoznam uzlov** — vzdialenosť a smer ku každému uzlu
- **Detail uzla** — nadmorská výška, vzdialenosť od vašej polohy
- **Mapa** — vzdialenosti bodov záujmu, vzdialenosti skokov traceroute
- **Kompas** — vzdialenosť k vybranému uzlu

## Rýchlosť

Pozemná rýchlosť z GPS sa zobrazuje v prednostnej jednotke rýchlosti vašej oblasti.

| Vaše nastavenie | Uvidíte |
|---|---|
| Metrické | 12 km/h |
| Imperiálne (US) | 7 mph |

## Vietor

Rýchlosť vetra, náraz a útlm vysiela senzor v **m/s** a na zobrazenie sa prevádzajú — aplikácia zobrazuje jednotku, akú v vašom regióne používajú predpovede počasia, nie surovú jednotku senzora.

| Vaše nastavenie | Uvidíte |
|---|---|
| Metrické | 18,0 km/h |
| Imperiálne (US) | 11,2 mph |

Všetky tri sa zobrazujú v rovnakej jednotke, kdekoľvek sa objavia: v sekcii prostredia na detaile uzla, v zázname telemetrie prostredia a v grafoch.

## Hmotnosť

Údaje z pripojenej váhy sa vysielajú v **kg** a na zobrazenie sa prevádzajú.

| Vaše nastavenie | Uvidíte |
|---|---|
| Metrické | 1,50 kg |
| Imperiálne (US) | 3,31 lb |

## Zrážky

Údaje o zrážkach (súčty za 1 hodinu a 24 hodín) sa vysielajú v **mm** a na zobrazenie sa prevádzajú.

| Vaše nastavenie | Uvidíte |
|---|---|
| Metrické | 12,0 mm |
| Imperiálne (US) | 0,47 in |

## Jednotky, ktoré sa nikdy nemenia

Niektoré jednotky sú medzinárodné štandardy a zobrazujú sa rovnako bez ohľadu na vašu oblasť:

| Meranie | Jednotka | Prečo |
|---|---|---|
| Barometrický tlak | hPa | Medzinárodný meteorologický štandard |
| Smer / azimut | ° (stupne) | Univerzálna navigačná konvencia |
| Žiarenie | µR/h | Štandardná dozimetrická jednotka |
| GPS súradnice | desatinné stupne | Univerzálny geografický štandard |
| Vlhkosť, batéria, vlhkosť pôdy | % | Univerzálne |
| Veľkosti dát a prenosové rýchlosti | B, kB, MB, GB (desiatkovo: 1 MB je 1 000 000 bajtov) | Zodpovedá údajom o úložisku, ktoré zobrazuje Android; samotné číslo sa formátuje podľa formátovania vašej oblasti |

## Dátum a čas

Všetky časové údaje v aplikácii — naposledy počuté, časy správ, záznamy telemetrie, osi grafov — sa riadia predvoľbami dátumu a času vášho zariadenia.

| Nastavenie | Čo riadi | Príklad |
|---|---|---|
| **24-hodinový čas** | Formát hodín | 14:30 alebo 2:30 PM |
| **Formát dátumu** | Poradie dátumu | 09/05/2026 alebo 05/09/2026 |

Aplikácia tiež používa **relatívny čas** tam, kde to dáva zmysel — napríklad „pred 5 min“ alebo „pred 2 hodinami“ v zozname uzlov — čo sa automaticky lokalizuje do jazyka vášho zariadenia.

## Zmena sústavy meraní

Predvolene aplikácia nasleduje vaše zariadenie a sústava meraní (metrická alebo imperiálna) je viazaná na nastavenie oblasti:

1. Otvorte **Nastavenia Androidu → Systém → Jazyk a oblasť**
2. Zmeňte **Oblasť**
3. Vráťte sa do MT_SW — hodnoty sa hneď aktualizujú

Na Androide 16+ systémová predvoľba **Sústava meraní** prepíše oblasť pre vzdialenosť, rýchlosť a ďalšie merania — ale nie pre teplotu. Teplota sa určuje samostatne a na Androide 14+ ju môžete prepísať osobitne v **Regionálne predvoľby → Teplota**.

Nie každá anglická oblasť je úplne metrická. **English (United Kingdom)** používa míle a stopy pre vzdialenosť, takže zoznam uzlov zobrazuje míle a nadmorskú výšku v stopách. Pre metrické vzdialenosti nastavte v aplikácii **Jednotky** na Metrické (pozri [Prepísanie jednotiek v aplikácii](#prepísanie-jednotiek-v-aplikácii)), alebo zvoľte úplne metrickú oblasť, napríklad English (Canada), English (Ireland) alebo English (New Zealand).

Niektoré telefóny vôbec neponúkajú ponuku **Regionálne predvoľby** a uvádzajú len English (United States). Na takýchto zariadeniach použite nastavenie **Jednotky** v aplikácii (pozri [Prepísanie jednotiek v aplikácii](#prepísanie-jednotiek-v-aplikácii)).

### Prepísanie jednotiek v aplikácii

Nie každé zariadenie dokáže vyjadriť každú predvoľbu — niektoré zostavy od výrobcov nemajú žiadne regionálne predvoľby, niektoré ponúkajú len jednu anglickú variantu a britské oblasti používajú imperiálne jednotky pre vzdialenosť, aj keď by ste radšej čítali nadmorskú výšku v metroch. Pre tieto prípady má aplikácia vlastný prepínač:

1. V MT_SW otvorte **Nastavenia → Jednotky**
2. Zvoľte **Predvolené systémom**, **Metrické** alebo **Imperiálne**
3. Každá obrazovka sa hneď aktualizuje — reštart nie je potrebný

**Predvolené systémom** nasleduje oblasť a nastavenia merania vášho telefónu alebo počítača. Vynútenie **Metrické** alebo **Imperiálne** platí pre všetko vrátane teploty (metrické → °C, imperiálne → °F), aj keď systémové regionálne predvoľby hovoria niečo iné. Nastavenie existuje na Androide aj na počítači.

## Súvisiace témy

- [Metriky uzla](node-metrics) — kde sa zobrazujú teplota, vzdialenosť a hodnoty senzorov
- [Telemetria a senzory](telemetry-and-sensors) — senzory, ktoré tieto merania vytvárajú
- [Meranie a formátovanie](../developer/measurement) — referencia pre vývojárov k nástrojom formátovania
- [Nastavenia — Rádio a používateľ](settings-radio-user) — nastavenie displeja, ktoré určuje jednotky na vlastnej obrazovke uzla
- [Konfigurácia displeja](https://meshtastic.org/docs/configuration/radio/display) — jednotky, hodiny a nastavenia kompasu pre obrazovku uzla, na meshtastic.org
