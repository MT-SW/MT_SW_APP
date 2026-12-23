---
title: Mértékegységek, mérések és területi beállítások
parent: Felhasználói útmutató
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

# Mértékegységek, mérések és területi beállítások

Az MT_SW alkalmazás automatikusan abban a mértékegységben jeleníti meg a hőmérsékletet, a távolságokat, a sebességeket és az időt, amelyre a készüléked be van állítva. Ha a készülék beállításai nem tudják kifejezni a kívánt mértékegységeket, az alkalmazásban lévő **Mértékegységek** beállítás felülírja őket.

## Hogyan működik

A mesh-csomópontok mindig **metrikus egységekben** (méter, °C, m/s, hPa stb.) küldenek adatot. Amikor az alkalmazás megkapja ezeket, átszámolja és abban a mértékrendszerben jeleníti meg, amelyet a készüléked területi beállítása ír elő.

Androidon a mérési beállításaidat a rendszer **Nyelv és régió** beállításai határozzák meg. Asztali gépen (JVM) az alkalmazás a JVM alapértelmezett `Locale`-ját használja.

A mértékegységek a készülék **régiójához** igazodnak, nem a megjelenítési nyelvhez. Az egyszerű nyelvek — például az **angol** az alkalmazás saját nyelvbeállításában vagy az Android alkalmazásonkénti nyelvként — megtartják a készülékeden beállított régiót. Egy saját régiót nevező választás, például az **angol (Kanada)**, felülírja azt, és magával hozza annak a régiónak a mértékegységeit. Android 16-tól a rendszerszintű **Mértékrendszer** beállítás felülírja a régiót a távolság, a sebesség és a többi mérés esetében — de a hőmérsékletet nem, az továbbra is a régiót követi.

> 💡 **Tipp:** Alapesetben nincs mit beállítani — változtasd meg a rendszer mérési beállításait, és az MT_SW minden képernyője automatikusan frissül. Ha a készülékeden nincs működő régió- vagy mérési beállítás (egyes gyártói verziókban nincs), a **Beállítások → Mértékegységek** menüt állítsd be az alkalmazásban.

## A csomópont saját képernyője külön van

A **Beállítások → Eszközkonfiguráció → Kijelző → Kijelző mértékegységei** a csomóponton lévő képernyőt állítja be, nem az alkalmazást. A **12 órás óra** beállítás is ezt teszi, és mindkettő csak a csomópont kijelzőjére hat. A hőmérséklet ezen a képernyőn külön beállítása a **Fahrenheit kijelzése**, a csomópont Telemetria moduljában. Lásd a [Telemetria modul leírását](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) a meshtastic.org oldalon.

Ha a csomóponttáblában mérföldek szerepelnek, miközben a csomópont képernyőjén kilométerek, ennek ez az oka: a kettőt különböző helyen állítják be. A csomópont beállításának megváltoztatása soha nem változtatja meg azt, amit az alkalmazás megjelenít. Az eszközoldali lehetőségekért lásd a [Kijelző-konfiguráció](https://meshtastic.org/docs/configuration/radio/display) útmutatót a meshtastic.org oldalon.

## Hőmérséklet

A környezeti érzékelők hőmérsékleti értékei **°C**-ban érkeznek, és az eszközöd hőmérsékleti mértékegység-beállítása szerint jelennek meg.

![Környezeti mérések hőmérséklettel](../../assets/screenshots/nodes_environment_metrics.png)

| Beállításod | Ezt látod |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Ez az alkalmazás minden hőmérsékleti kijelzését érinti: a csomópont környezeti telemetriáját, a talajhőmérsékletet, a harmatpontot és a telemetriagrafikonok tengelyeit.

A hőmérséklet a területi **hőmérsékleti beállítást** követi, függetlenül a távolságrendszertől. A vegyes rendszereket használó területi beállítások is helyesen működnek — egy brit telefon távolságot mérföldben mutat, hőmérsékletet viszont **°C**-ban. Android 14-től a **Hőmérséklet** területi beállítás (Beállítások → Rendszer → Nyelvek → Területi beállítások) felülírja a területi alapértelmezést.

## Távolság és magasság

A csomópontok közötti távolságok és a GPS-magasságok **méterben** érkeznek, és automatikusan átszámolódnak és skálázódnak.

![Távolságkijelzés](../../assets/screenshots/nodes_distance_info.png)

| Beállításod | Rövid távolság | Nagy távolság | Magasság |
|---|---|---|---|
| Metrikus | 350 m | 2,5 km | 1 200 m |
| Imperiális (US) | 1 148 ft | 1,6 mi | 3 937 ft |

Az alkalmazás természetes skálázást használ: a rövid távolságok méterben vagy lábban maradnak, a hosszabbak automatikusan kilométerre vagy mérföldre váltanak.

### Hol jelennek meg

- **Csomóponttábla** — távolság és irány minden csomóponthoz
- **Csomópont részletei** — magasság, távolság a pozíciódtól
- **Térkép** — útpont-távolságok, traceroute-ugrástávolságok
- **Iránytű** — távolság a kiválasztott csomóponthoz

## Sebesség

A GPS-es talajsebesség a területi beállításod szerint preferált sebességegységben jelenik meg.

| Beállításod | Ezt látod |
|---|---|
| Metrikus | 12 km/h |
| Imperiális (US) | 7 mph |

## Szél

A szélsebességet, a széllökést és a szélcsendet az érzékelő **m/s**-ban adja, és megjelenítéskor átszámolódik — az alkalmazás azt az egységet mutatja, amelyet az időjárás-előrejelzések a régiódban használnak, nem a nyers érzékelői egységet.

| Beállításod | Ezt látod |
|---|---|
| Metrikus | 18,0 km/h |
| Imperiális (US) | 11,2 mph |

Mindhárom ugyanabban az egységben látszik mindenhol: a Csomópont részletei környezeti szakaszában, a Környezeti telemetria naplójában és a grafikonokon.

## Tömeg

Egy csatlakoztatott mérlegről érkező értékek **kg**-ban jönnek, és megjelenítéskor átszámolódnak.

| Beállításod | Ezt látod |
|---|---|
| Metrikus | 1,50 kg |
| Imperiális (US) | 3,31 lb |

## Csapadék

A csapadékmérések (1 órás és 24 órás összeg) **mm**-ben érkeznek, és megjelenítéskor átszámolódnak.

| Beállításod | Ezt látod |
|---|---|
| Metrikus | 12,0 mm |
| Imperiális (US) | 0,47 in |

## Változatlan mértékegységek

Néhány mértékegység nemzetközi szabvány, ezért területi beállítástól függetlenül ugyanúgy jelenik meg:

| Mennyiség | Egység | Miért |
|---|---|---|
| Légnyomás | hPa | Nemzetközi meteorológiai szabvány |
| Irány / csapágyszög | ° (fok) | Egyetemes navigációs szokás |
| Sugárzás | µR/h | Szabványos dózisegység |
| GPS-koordináták | tizedes fok | Egyetemes földrajzi szabvány |
| Páratartalom, akkumulátor, talajnedvesség | % | Egyetemes |
| Adatméretek és átviteli sebességek | B, kB, MB, GB (decimális: 1 MB = 1 000 000 bájt) | Megegyezik az Androidon látható tárhelyadatokkal; maga a szám a területi számformázást követi |

## Dátum és idő

Az alkalmazás minden időbélyege — utoljára hallva, üzenetidők, telemetriai naplók, grafikontengelyek — az eszközöd dátum- és időbeállításait követi.

| Beállítás | Mit szabályoz | Példa |
|---|---|---|
| **24 órás idő** | Órarendszer | 14:30 vagy 2:30 PM |
| **Dátumformátum** | Dátumsorrend | 09/05/2026 vagy 05/09/2026 |

Az alkalmazás ott használ **relatív időt**, ahol értelme van — például „5 perce” vagy „2 órája” a csomóponttáblában —, ami automatikusan lefordítódik az eszközöd nyelvére.

## A mérési rendszer megváltoztatása

Alapesetben az alkalmazás követi az eszközödet, és a mérési rendszer (metrikus vagy imperiális) a régióbeállításodhoz kötődik:

1. Nyisd meg az **Android-beállítások → Rendszer → Nyelv és régió** menüt
2. Változtasd meg a **Régiót**
3. Térj vissza az MT_SW-hez — az értékek azonnal frissülnek

Android 16-tól a rendszerszintű **Mértékrendszer** beállítás felülírja a régiót a távolság, a sebesség és a többi mérés esetében — de a hőmérsékletet nem. A hőmérsékletet külön oldják fel: Android 14-től a **Területi beállítások → Hőmérséklet** alatt önállóan felülírható.

Nem minden angol régió teljesen metrikus. Az **angol (Egyesült Királyság)** távolságban mérföldet és lábat használ, így a csomóponttáblában mérföld és láb magasság jelenik meg. Metrikus távolságokhoz állítsd az alkalmazás **Mértékegységek** beállítását metrikusra (lásd: [Mértékegységek felülírása az alkalmazásban](#mértékegységek-felülírása-az-alkalmazásban)), vagy válassz teljesen metrikus régiót, például az angol (Kanada), angol (Írország) vagy angol (Új-Zéland) lehetőséget.

Néhány telefon egyáltalán nem kínálja a **Területi beállítások** menüt, és csak az angol (Egyesült Államok) lehetőséget listázza. Ezeken használd az alkalmazás **Mértékegységek** beállítását (lásd: [Mértékegységek felülírása az alkalmazásban](#mértékegységek-felülírása-az-alkalmazásban)).

### Mértékegységek felülírása az alkalmazásban

Nem minden eszköz tud minden beállítást kifejezni — egyes gyártói verziók egyáltalán nem tartalmaznak területi beállításokat, mások csak egy angol változatot kínálnak, a brit régiók távolságban akkor is imperiálisak, ha inkább méterben olvasnád a magasságot. Ezekre az esetekre az alkalmazásnak saját kapcsolója van:

1. Az MT_SW-ben nyisd meg a **Beállítások → Mértékegységek** menüt
2. Válaszd a **Rendszer alapértelmezése**, a **Metrikus** vagy az **Imperiális** lehetőséget
3. Minden képernyő azonnal frissül — nincs szükség újraindításra

A **Rendszer alapértelmezése** a telefonod vagy számítógéped régió- és mérési beállításait követi. A **Metrikus** vagy **Imperiális** kényszerítése mindenre vonatkozik, a hőmérsékletre is (metrikus → °C, imperiális → °F), akkor is, ha a rendszer saját területi beállításai mást mondanának. A beállítás Androidon és asztali gépen egyaránt megvan.

## Kapcsolódó témák

- [Csomópont-mérőszámok](node-metrics) — hol jelennek meg a hőmérséklet, a távolság és az érzékelőértékek
- [Telemetria és érzékelők](telemetry-and-sensors) — az érzékelők, amelyek ezeket a méréseket adják
- [Mérés és formázás](../developer/measurement) — fejlesztői referencia a formázó segédfüggvényekhez
- [Beállítások — Eszköz és felhasználó](settings-radio-user) — a Kijelző-konfiguráció, amely a csomópont saját képernyőjén állítja a mértékegységeket
- [Kijelző-konfiguráció](https://meshtastic.org/docs/configuration/radio/display) — mértékegységek, óra és iránytű beállításai a csomópont saját képernyőjéhez, a meshtastic.org oldalon
