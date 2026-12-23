---
title: Telemetria és érzékelők
parent: Felhasználói útmutató
nav_order: 9
last_updated: 2026-11-15
description: Érzékelőadatok a mesh-en — támogatott környezeti, levegőminőségi és teljesítményérzékelők, valamint beállítási és megtekintési útmutatók.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetria és érzékelők

A mesh-csomópontok érzékelőadatokat gyűjthetnek és oszthatnak meg a mesh-hálózaton. A telemetria lehetővé teszi, hogy az érzékelőkkel felszerelt csomópontok környezeti, teljesítmény- és eszközállapot-információkat sugározzanak, amelyek a csomópont-részletező képernyőn láthatók és idővel naplózódnak.

## Eszköz telemetria

Minden mesh-csomópont jelent alapvető eszköz-telemetriát:

| Mérőszám | Leírás | Jellemző tartomány |
|--------|-------------|---------------|
| Akkumulátor szintje | Töltöttség százalékban | 0–100% |
| Feszültség | Akkumulátor-feszültség | 3,0–4,2 V (LiPo) |
| ChUtil | A helyi levegőidő hány százaléka van használatban | 0–100% |
| AirUtil | Az utolsó óra hány százalékában adott ez a csomópont | 0–100% |
| Üzemidő | Másodpercek az utolsó indítás óta | Változó |

## Környezeti érzékelők

Támogatott környezeti érzékelők:

### Hőmérséklet és páratartalom

| Érzékelő | Hőmérséklet | Páratartalom | Nyomás | Megjegyzés |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Ajánlott, mindent egyben tartalmaz |
| BME680 | ✓ | ✓ | ✓ | Gázellenállást/IAQ-t is ad |
| SHT31 | ✓ | ✓ | — | Nagy pontosság |
| MCP9808 | ✓ | — | — | Precíz hőmérséklet |
| LPS22 | — | — | ✓ | Csak nyomás |

### Levegőminőség

| Érzékelő | Mérőszám | Megjegyzés |
|--------|--------|-------|
| BME680 | Gázellenállás / IAQ | Illékony szerves vegyületek |
| PMSA003I | PM1.0, PM2.5, PM10 | Lásd a [Levegőminőségi mérések](#levegőminőségi-mérések) |
| SEN55 | PM, VOC, NOx, hőmérséklet, páratartalom | Többérzékelős. VOC- és NOx-indexei kártyaként és grafikonsorozatként jelennek meg |
| SEN6x | PM, CO₂, hőmérséklet, páratartalom | Állapotregisztere mindig exportálódik; ha hibát jelez (ventilátor, RH&T, gáz, CO₂, HCHO vagy PM), a hibák nevei egy Érzékelő-állapot kártyaként és minden Levegőminőségi napló-bejegyzésen megjelennek |

### Talaj

| Mérőszám | Mértékegység | Megjegyzés |
|--------|------|-------|
| Talajhőmérséklet | °C / °F | A talajnedvesség-mérő szondák a talajnedvességgel együtt jelentik |
| Talajnedvesség | % | Térfogati víztartalom |

Mindkettő információs kártyaként jelenik meg a csomópont-részletező képernyőn, a többi környezeti érték mellett.

A talajszonda és a vízminőség-szonda kémiai adatai (pH, vezetőképesség, sótartalom, NPK, oldott oxigén, ORP, zavarosság, nitrát, ammónium, oxigénigény, napsugárzás) egy **Talaj és víz** sor információs kártyáiként jelennek meg a csomópont-részletező képernyőn, amint a csomópont bármelyiket jelenti, és benne van a csomóponti adatbázis exportjában. Nincs hozzá diagram- vagy naplóképernyő, és a sornak nincs kérés gombja.

### Fény és UV

| Érzékelő | Mérőszám |
|--------|--------|
| OPT3001 | Környezeti fény (lux) |
| VEML7700 | Környezeti fény (lux) |
| LTR390 | UV-index |

### Időjárás és egyéb mérések

| Mérőszám | Mértékegység | Hol jelenik meg |
|--------|------------------|------------------|
| Szélsebesség | km/h vagy mph | Kártya és grafikon. Az érzékelők métert másodpercenként jelentenek; az alkalmazás a mértékegység-beállításodhoz igazítja, a grafikon pedig ugyanazt a mértékegységet használja, mint a kártya |
| Szélirány, széllökés és szélcsend | fok, km/h vagy mph | Minden olvasattal együtt, a Környezeti mérések képernyőn; nincs grafikon |
| Csapadék, utolsó óra és utolsó 24 óra | mm vagy in | Minden olvasattal együtt, a Környezeti mérések képernyőn; nincs grafikon |
| Villámlás, az elmúlt óra villámcsapásai és a vihar távolsága | darab, km vagy mi | Kártya, és minden olvasattal együtt felsorolva a Környezeti mérések képernyőn; nincs grafikon. AS3935 detektorból származik. A vihar távolsága mindig km-ben vagy mi-ben jelenik meg, mert a detektor egész kilométerekben mér |
| Sugárzás | µR/h | Kártya és grafikon |
| Tömeg | kg vagy lb | Csak kártya — cellás mérlegek, például méhkaptár-mérleg |
| Távolság | mm vagy in | Csak kártya — vízszint, távolságérzékelőből |
| Harmatpont | °C vagy °F | Csak kártya — hőmérsékletből és páratartalomból számolva |
| 1-Wire hőmérséklet | °C vagy °F | Kártya és grafikon, legfeljebb nyolc DS18B20-jellegű szondából |
| ADC-feszültség | V | Kártya és grafikon, legfeljebb nyolc nyers analóg csatornából |

## Teljesítménymérések

Az INA-sorozatú teljesítményérzékelővel rendelkező csomópontok a következőket jelenthetik:

| Mérőszám | Leírás |
|--------|-------------|
| Feszültség | Csatornánkénti feszültségérték |
| Áramerősség | Csatornánkénti áramfelvétel, mA-ban |

A csomópont-részletező képernyő minden olyan csatornához csak olvasható kártyát mutat, amely adatot jelentett, legfeljebb nyolcat. A **Teljesítménymérések** sorának diagram-gombjával nyisd meg a grafikon-képernyőt, amely minden adatot jelentő csatornához egy chipet mutat — legfeljebb nyolcat —, és a kiválasztottat ábrázolja. Nevezd át a csatornát ott, a chipek alatti címke-mezőben, például Napelem vagy Akkumulátor névre. Nincs külön wattértékű olvasat; az alkalmazás a feszültséget és az áramerősséget ábrázolja, a teljesítményt nem számolja ki belőlük.

Hasznos napelemes töltés vagy akkumulátor-állapot figyelésére távoli csomópontokon.

## Telemetria beállítása

1. Nyisd meg a **Beállítások → Modulkonfiguráció → Telemetria** menüpontot.
2. Minden mérőcsoportnak saját be-/kikapcsolója és saját időköze van:
   - **Eszközmérések** — akkumulátor, feszültség, üzemidő, ChUtil és AirUtil. Kapcsolója, az **Eszközmérések szórása**, csak a 2.7.13-as és újabb firmware-en látszik. Kikapcsolva a csomópont nem sugározza tovább ezeket a méréseket a mesh-nek, de továbbra is elküldi a csatlakoztatott alkalmazásnak; régebbi firmware-en az időközt lehet módosítani, a sugárzást leállítani nem.
   - **Környezeti mérések** — hőmérséklet, páratartalom, nyomás és a többi érzékelőérték
   - **Levegőminőségi mérések** — részecske- és CO₂-értékek
   - **Teljesítménymérések** — a csatornánkénti feszültség- és áramerősség-értékek

   A környezeti méréseknél van egy további kapcsoló, a **Mutatás az eszköz képernyőjén**, amely a csomópont saját képernyőjén is megmutatja az értékeket, és a **Fahrenheit kijelzése**, amely a hőmérsékletet Fahrenheitben mutatja ott. A teljesítménymérésnél ugyanerre szolgál a **Teljesítménykijelző**.

### Időköz megválasztása

Ezek névleges értékek, nem kötött menetrendek. Zsúfolt mesh-en a firmware automatikusan hosszabb időközökre vált vissza az online csomópontok számától függően, így nem kell kézzel hangolnod őket a mesh mérete szerint. Csak akkumulátorkímélés miatt növeld őket szándékosan.


## Levegőminőségi mérések

A részecske- vagy CO₂-érzékelővel rendelkező csomópontok levegőminőségi adatokat jelentenek:

| Mérőszám | Mértékegység | Leírás |
|--------|------|-------------|
| PM1.0 | µg/m³ | Ultrafinom részecskék |
| PM2.5 | µg/m³ | Finom részecskék |
| PM10 | µg/m³ | Durva részecskék |
| VOC-index | 1–500 | Illékony szerves vegyületek, Sensirion SGP40, SGP41 vagy SEN5x érzékelőből |
| NOx-index | 1–500 | Nitrogén-oxidok, Sensirion SGP41 vagy SEN5x érzékelőből |
| CO₂ | ppm | Szén-dioxid-koncentráció |

Az SCD4x-hez hasonló CO₂-érzékelők saját hőmérsékletet és páratartalmat is jelentenek, ezek a fenti értékek mellett jelennek meg. A PM2.5-előzményekből az alkalmazás ezen felül egy **EPA NowCast AQI** értéket is származtat.

A CO₂-értéket súlyosság szerint színezzük (Jó → Dohos → Rossz → Veszélyes → Evakuálás). A pontos ppm-sávokért, színekért és az AQI-részletekért lásd a [Csomóponti mérőszámok — Levegőminőség](node-metrics#levegőminőségi-mérések) oldalt.

A levegőminőségi adatok információs kártyaként tekinthetők meg a csomópont-részletező képernyőn, időben ábrázolhatók, és CSV-be exportálhatók.

## Telemetria megtekintése

1. Nyisd meg a **Csomópontok** képernyőt, és válassz ki egy csomópontot.
2. A **Telemetria** rész minden mérőtípushoz sort mutat — Eszköz, Környezeti, Levegőminőség, Teljesítmény, Gazdagép, PAX és a többi —, függetlenül attól, hogy ez a csomópont jelentette-e már. A sor értékekkel töltődik fel, és diagram-gombot kap, amint a csomópont elküldte az adott típusú telemetriát. Az üres sor azt jelenti, hogy még semmi nem érkezett, nem azt, hogy hiányzik az érzékelő. A **Talaj és víz** kivétel: sora csak akkor jelenik meg, amikor a csomópont talaj- vagy vízértéket jelentett.
3. A sor diagram-gombjával nyisd meg az adott mérőszám előzményeit, ahol kiválaszthatod az időkeretet. Az Eszköz-, Környezeti-, Levegőminőségi-, Teljesítmény-, Jelminőség- és Pozíció-képernyők az értékeiket CSV-be is exportálják.

![Csomópont-részletező képernyő a telemetriai diagram-műveletek menüjével](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Hibaelhárítás

- **Nem látszanak környezeti adatok?** A távoli csomópontra fizikai érzékelőnek kell csatlakoznia (például BME280 az I2C-n). Az eszköz-telemetria (akkumulátor, üzemidő) mindig elérhető, de a környezeti mérésekhez hardver kell.
- **Elavult értékek?** Ellenőrizd a jelentési időközt — a nagyon hosszú időközök (7200 s+) ritka frissítést jelentenek. Ellenőrizd azt is, hogy a távoli csomópont még online van-e.
- **Érzékelőütközés az I2C-buszon?** Egyes érzékelők ugyanazt az I2C-címet használják. Ha több érzékelő van ugyanazon a buszon, a csomópont soros hibakeresési kimenetében keresd a címütközéseket.

## Kapcsolódó témák

- [Csomóponti mérőszámok](node-metrics) — telemetriai adatok megtekintése a csomópont-részletező képernyőn
- [Beállítások — Modulok és rendszergazdai funkciók](settings-module-admin) — a telemetria-modul beállítása
- [Mértékegységek és nyelvi beállítások](units-and-locale) — hőmérséklet- és nyomásmértékegységek megjelenítése
