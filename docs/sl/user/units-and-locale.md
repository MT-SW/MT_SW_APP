---
title: Enote, merjenje in jezikovna nastavitev
parent: Uporabniški priročnik
nav_order: 16
last_updated: 2026-10-21
description: How the app formats temperature, distance, speed, and other measurements based on your device locale.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Enote, merjenje in jezikovna nastavitev

Aplikacija MT_SW samodejno prikazuje temperature, razdalje, hitrosti in čase v enotah, ki jih uporablja vaša naprava. Če nastavitve naprave ne morejo izraziti želenih enot, jih preglasi nastavitev **Enote** v aplikaciji.

## Kako deluje

Mesh vozlišča vedno oddajajo podatke v **metričnih enotah** (metri, °C, m/s, hPa itd.). Ko aplikacija te podatke sprejme, jih pretvori in prikaže v sistemu enot, ki ga določa jezikovna nastavitev vaše naprave.

Na Androidu so vaše nastavitve merjenja določene z nastavitvami sistema **Jezik in regija**. Na namizju (JVM) aplikacija uporablja privzeto `Locale` JVM-ja.

Enote sledijo **regiji** vaše naprave, ne jeziku prikaza. Običajni jeziki — kot je **angleščina** v nastavitvi jezika aplikacije ali v jeziku aplikacije po Androidu — ohranijo regijo, ki jo ima vaša naprava. Izbira, ki pomeni svojo regijo, kot je **angleščina (Kanada)**, jo preglasi in s seboj prinese enote te regije. Na Androidu 16+ sistemska nastavitev **Sistem merjenja** preglasi regijo za razdaljo, hitrost in druge meritve — razen za temperaturo, ki še naprej sledi regiji.

> 💡 **Nasvet:** Privzeto ni ničesar nastavljati — spremenite sistemske nastavitve merjenja in vsak zaslon v MT_SW se samodejno posodobi. Če vaša naprava ne ponuja delujoče nastavitve regije ali merjenja (nekateri proizvajalčevi sistemi tega nimajo), nastavite **Nastavitve → Enote** v aplikaciji.

## Zaslon vozlišča je ločen

**Nastavitve → Konfiguracija naprave → Zaslon → Enote zaslona** nastavi zaslon na vozlišču, ne aplikacije. Nastavitev **12-urna ura** deluje enako in velja samo za zaslon vozlišča. Temperatura na tem zaslonu ima svojo nastavitev, **Prikaži Fahrenheit**, v modulu Telemetrija vozlišča. Glejte [referenco modula Telemetrija](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) na meshtastic.org.

Če seznam vozlišč prikazuje milje, zaslon vozlišča pa kilometre, je razlog ta: obe nastavitvi sta nastavljeni na različnih mestih. Sprememba nastavitve vozlišča nikoli ne spremeni tega, kar aplikacija prikazuje. Za možnosti na strani naprave glejte vodnik [Konfiguracija zaslona](https://meshtastic.org/docs/configuration/radio/display) na meshtastic.org.

## Temperatura

Vrednosti temperature z okoljskih senzorjev se oddajajo v **°C** in prikazujejo glede na nastavitev enote temperature vaše naprave.

![Okoljske meritve s temperaturo](../../assets/screenshots/nodes_environment_metrics.png)

| Vaša nastavitev | Kar vidite |
|---|---|
| Celzij | 22°C |
| Fahrenheit | 72°F |

To vpliva na vse prikaze temperature v aplikaciji: okoljska telemetrija vozlišča, temperatura tal, rosišče in oznake osi grafikonov telemetrije.

Temperatura sledi **nastavitvi temperature** vaše jezikovne nastavitve, neodvisno od sistema razdalje. Jezikovne nastavitve, ki mešajo sisteme, delujejo pravilno — telefon v Veliki Britaniji prikazuje milje za razdaljo, vendar **°C** za temperaturo. Na Androidu 14+ **Temperatura** med regijskimi nastavitvami (Nastavitve → Sistem → Jeziki → Regijske nastavitve) preglasi privzeto za jezikovno nastavitev.

## Razdalja in nadmorska višina

Razdalje med vozlišči in nadmorske višine GPS se oddajajo v **metrih** in se samodejno skalirajo ter pretvorijo.

![Prikaz informacij o razdalji](../../assets/screenshots/nodes_distance_info.png)

| Vaša nastavitev | Kratka razdalja | Velika razdalja | Nadmorska višina |
|---|---|---|---|
| Metrično | 350 m | 2,5 km | 1.200 m |
| Imperialno (ZDA) | 1.148 ft | 1,6 mi | 3.937 ft |

Aplikacija uporablja naravno skaliranje — kratke razdalje ostanejo v metrih ali čevljih, daljše pa se samodejno preklopijo na kilometre ali milje.

### Kje se to prikazuje

- **Seznam vozlišč** — razdalja in smer do vsakega vozlišča
- **Podrobnosti vozlišča** — nadmorska višina, razdalja od vašega položaja
- **Zemljevid** — razdalje do točk poti, razdalje skokov sledenja poti
- **Kompas** — razdalja do izbranega vozlišča

## Hitrost

Hitrost GPS nad tlemi je prikazana v hitrostni enoti, ki jo določa vaša jezikovna nastavitev.

| Vaša nastavitev | Kar vidite |
|---|---|
| Metrično | 12 km/h |
| Imperialno (ZDA) | 7 mph |

## Veter

Hitrost vetra, sunki in umirjanje senzor oddaja v **m/s** in se pretvorijo za prikaz — aplikacija prikaže enoto, ki jo vremenske napovedi uporabljajo v vaši regiji, ne surove enote senzorja.

| Vaša nastavitev | Kar vidite |
|---|---|
| Metrično | 18,0 km/h |
| Imperialno (ZDA) | 11,2 mph |

Vse tri so prikazane v isti enoti, kjerkoli se pojavijo: v razdelku okolja na podrobnostih vozlišča, v dnevniku okoljske telemetrije in na grafikonih.

## Teža

Odčitki s povezane tehtnice se oddajajo v **kg** in pretvorijo za prikaz.

| Vaša nastavitev | Kar vidite |
|---|---|
| Metrično | 1,50 kg |
| Imperialno (ZDA) | 3,31 lb |

## Padavine

Meritve padavin (vsote v 1 uri in 24 urah) se oddajajo v **mm** in pretvorijo za prikaz.

| Vaša nastavitev | Kar vidite |
|---|---|
| Metrično | 12,0 mm |
| Imperialno (ZDA) | 0,47 in |

## Enote, ki se nikoli ne spremenijo

Nekatere enote so mednarodni standardi in se prikažejo enako, ne glede na jezikovno nastavitev:

| Merilo | Enota | Zakaj |
|---|---|---|
| Zračni tlak | hPa | Mednarodni meteorološki standard |
| Smer / azimut | ° (stopinje) | Splošna navigacijska konvencija |
| Sevanje | µR/h | Standardna dozimetrična enota |
| Zemljepisne koordinate | decimalne stopinje | Splošen geografski standard |
| Vlažnost, baterija, vlaga v tleh | % | Splošno |
| Velikosti podatkov in hitrosti prenosa | B, kB, MB, GB (decimalno: 1 MB je 1.000.000 bajtov) | Ujema se s podatki o shrambi, ki jih prikaže Android; sama številka sledi oblikovanju številk vaše jezikovne nastavitve |

## Datum in čas

Vse časovne oznake v aplikaciji — nazadnje slišano, časi sporočil, dnevniki telemetrije, osi grafikonov — sledijo nastavitvam datuma in časa vaše naprave.

| Nastavitev | Kaj nadzoruje | Primer |
|---|---|---|
| **24-urni čas** | Oblika ure | 14:30 namesto 2:30 PM |
| **Oblika datuma** | Vrstni red datuma | 09/05/2026 namesto 05/09/2026 |

Aplikacija tam, kjer ima to smisel, uporablja tudi **relativni čas** — na primer »pred 5 min« ali »pred 2 urama« na seznamu vozlišč — kar se samodejno prevede v jezik vaše naprave.

## Sprememba sistema merjenja

Privzeto aplikacija sledi vaši napravi, sistem merjenja (metrični ali imperialni) pa je vezan na nastavitev regije:

1. Odprite **Nastavitve Androida → Sistem → Jezik in regija**
2. Spremenite **Regijo**
3. Vrnite se v MT_SW — vrednosti se takoj posodobijo

Na Androidu 16+ sistemska nastavitev **Sistem merjenja** preglasi regijo za razdaljo, hitrost in druge meritve — razen za temperaturo. Temperatura se določi ločeno, na Androidu 14+ pa jo preglasite samo pod **Regijske nastavitve → Temperatura**.

Ne sledi vsaka angleška regija popolnoma metričnemu sistemu. **Angleščina (Združeno kraljestvo)** za razdaljo uporablja milje in čevlje, zato seznam vozlišč prikaže milje, nadmorska višina pa je v čevljih. Za metrične razdalje nastavite nastavitev **Enote** v aplikaciji na Metrično (glejte [Preglasitev enot v aplikaciji](#overriding-the-units-in-the-app)) ali izberite popolnoma metrično regijo, kot so angleščina (Kanada), angleščina (Irska) ali angleščina (Nova Zelandija).

Nekateri telefoni ne ponujajo menija **Regijske nastavitve** sploh in navajajo samo angleščino (Združene države). Na teh napravah uporabite nastavitev **Enote** v aplikaciji (glejte [Preglasitev enot v aplikaciji](#overriding-the-units-in-the-app)).

### Preglasitev enot v aplikaciji

Vsaka naprava ne zna izraziti vsake nastavitve — nekateri proizvajalčevi sistemi sploh nimajo regijskih nastavitev, nekateri ponujajo samo eno angleško različico, britanske regije pa so za razdaljo imperialne, tudi če bi raje brali nadmorsko višino v metrih. Za te primere ima aplikacija svoje stikalo:

1. V MT_SW odprite **Nastavitve → Enote**
2. Izberite **Privzeto za sistem**, **Metrično** ali **Imperialno**
3. Vsak zaslon se takoj posodobi — ponovni zagon ni potreben

**Privzeto za sistem** sledi regiji in nastavitvam merjenja vašega telefona ali računalnika. Vsiljena izbira **Metrično** ali **Imperialno** velja za vse, vključno s temperaturo (metrično → °C, imperialno → °F), tudi kjer bi sistemske regijske nastavitve rekle drugače. Nastavitev obstaja tako na Androidu kot na namizju.

## Sorodne teme

- [Meritve vozlišča](node-metrics) — kjer so prikazane temperatura, razdalja in vrednosti senzorjev
- [Telemetrija in senzorji](telemetry-and-sensors) — senzorji, ki proizvajajo te meritve
- [Merjenje in oblikovanje](../developer/measurement) — referenca za razvijalce o pripomočkih za oblikovanje
- [Nastavitve — Radio in uporabnik](settings-radio-user) — konfiguracija zaslona, ki nastavi enote na zaslonu vozlišča
- [Konfiguracija zaslona](https://meshtastic.org/docs/configuration/radio/display) — enote, ura in nastavitve kompasa za zaslon vozlišča, na meshtastic.org
