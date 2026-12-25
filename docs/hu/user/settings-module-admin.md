---
title: Beállítások — Modulok és rendszergazdai funkciók
parent: Felhasználói útmutató
nav_order: 8
last_updated: 2026-11-20
description: Az opcionális funkciómodulok (MQTT, telemetria, előre megírt üzenetek, TAK és más) beállítása, valamint az eszköz kezelése.
aliases:
  - modules
  - module-config
  - administration
---

# Beállítások — Modulok és rendszergazdai funkciók

Az opcionális funkciómodulok beállítása és az eszköz kezelése. A modulok speciális képességekkel bővítik az MT_SW-t — mindegyik külön be- és kikapcsolható.

Csak a használt modulokat kapcsold be. A nem használt modulok kikapcsolása csökkenti a levegőidőt, kíméli az akkumulátort és egyszerűbbé teszi a beállítást. Ha egy modul nem látszik, amit várnál, három oka lehet: a csomópont szerepe nem engedi, a firmware régebbi annál a kiadásnál, amelyik bevezette, vagy a firmware-build kizárja ezt a hardvert.

A modulbeállítások kártyás elrendezést használnak, kapcsolókkal, legördülő listákkal, szövegmezőkkel és csúszkákkal:

![Bekapcsolt állású kapcsoló](../../assets/screenshots/settings_switch.png)

![Kinyitott legördülő beállítás a lehetőségek listájával](../../assets/screenshots/settings_dropdown.png)

![Szövegmező beállítás beírt értékkel](../../assets/screenshots/settings_text_field.png)

![Modulbeállítási kártya címmel és csoportosított vezérlőkkel](../../assets/screenshots/settings_titled_card.png)

## Modulkonfiguráció

Minden modul a **Beállítások → Modulkonfiguráció** alatt található.

A modulképernyő mentése újraindítja a csomópontot: a gomb **Mentés és újraindítás** feliratú, a csomópont pedig néhány másodpercig nem érhető el. A Külső értesítés és a Mesh Beacon kivétel: gombjuk **Mentés** feliratú. A Külső értesítés bizonyos módosításoknál még újraindíthatja a csomópontot, a Mesh Beacon módosítása viszont újraindítás nélkül lép életbe.

### MQTT modul

Az MQTT-közvetítőn keresztül a mesh-üzeneteket internetes MQTT-szerverhez köti, és onnan is fogadja őket. Így bővítheted a mesh-hálózatot a LoRa hatótávolságon túlra, vagy köthetsz hozzá otthoni automatizálási rendszereket.

| Beállítás | Leírás | Alapértelmezett |
|---------|-------------|---------|
| Cím | Az MQTT-szerver címe | `mqtt.meshtastic.org` |
| Titkosítás engedélyezése | A küldött csomagok a csatornakulccsal továbbra is titkosítva maradnak | Be |
| JSON-kimenet engedélyezése | Az MQTT-üzenetek küldése és fogadása JSON formátumban. Csak a 2.8-nál régebbi firmware-es csomópontnál látszik, amely eltávolította a JSON-támogatást, vagy ha a beállítás még be van kapcsolva | Ki |
| Térképes jelentés | A pozíció közzététele a nyilvános térképen — lásd a következő térképes jelentés kártyát | Ki |
| MQTT kliens proxy | A csatlakoztatott alkalmazás továbbítja a csomópont MQTT-forgalmát, ahelyett hogy a csomópont maga kapcsolódna a szerverhez | Ki |
| MQTT engedélyezve | Az MQTT-közvetítő bekapcsolása | Ki |
| MQTT proxy ebben az alkalmazásban | Az **MQTT kliens proxy** alkalmazás oldali fele: az alkalmazás ebben a szerepben közvetít-e. Megmutatja, fut-e a közvetítő, és csak akkor kapcsolható be, ha az **MQTT engedélyezve** és az **MQTT kliens proxy** is be van kapcsolva. Lásd [MQTT](mqtt) | — |
| Jelszó | Hitelesítési jelszó | A nyilvános szerveré |
| Gyökértéma | Az MQTT-témák alapútvonala | `msh` |
| TLS engedélyezve | Biztonságos kapcsolat használata | Ki |
| Felhasználónév | Hitelesítési felhasználónév | A nyilvános szerveré |

A **Térképes jelentés** bekapcsolása megjelenít egy hozzájárulási kártyát *Hozzájárulás a titkosítatlan csomóponti adatok MQTT-n keresztüli megosztásához* címmel, alatta egy **Egyetértek.** kapcsolóval. A kártya többi része addig nem látszik a képernyőn, amíg nem adsz hozzájárulást:

| Beállítás | Leírás |
|---------|-------------|
| Egyetértek. | Kifejezett hozzájárulás ahhoz, hogy a csomópontod adatait — beleértve a hozzávetőleges pozíciót is — titkosítatlanul továbbítsa. Hozzájárulás nélkül a térképes jelentés nem indul el |
| Térképes közzétételi időköz | A jelentés gyakorisága. Legördülő lista rögzített időközökkel, 1 órától 72 óráig — rövidebb nem választható |
| Pontosság csúszka | A csúszkának nincs saját felirata. Azt állítja be, mennyire pontosan legyen közzétéve a pozíciód, 12-es és 15-ös érték között; az alatta lévő sor *±* jellel mutatja a kapott távolságot a saját mértékegységedben |

A titkosításról, az adatvédelemről és a szerver beállításáról részletes útmutatót a [MQTT](mqtt) oldalon találsz.

### Soros modul

Engedélyezi a soros port kommunikációt külső eszközös csatlakozásokhoz (GPS-modulok, érzékelők vagy egyedi hardver). Engedélyezve a csomópont soros portja protobuf vagy szöveges adatot küldhet és fogadhat, így külső mikrovezérlők vagy számítógépek kapcsolódhatnak a mesh-hez.

| Beállítás | Leírás | Alapértelmezett |
|---------|-------------|---------|
| Átviteli sebesség | A port sebessége, **110 Baud** és **921600 Baud** között | Alapértelmezett |
| Visszhang | Az általad küldött csomagok visszaküldése a soros porton | Ki |
| Mód | Milyen protokollt beszél a port: **Alapértelmezett**, **Egyszerű**, **Protobufs**, **Szöveges üzenet**, **NMEA pozíciók** vagy **CalTopo**, valamint a `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` és `LOGTEXT` a firmware nevükön | Alapértelmezett |
| Konzolos soros port felülírása | A hibakereső konzol által általában használt port átvétele | Ki |
| Adatfogadó (rxd) GPIO-láb / Adatküldő (txd) GPIO-láb | A soros kapcsolat GPIO-lábai | 0 |
| Soros kommunikáció engedélyezve | A soros kommunikáció bekapcsolása | Ki |
| Időtúllépés | Mennyit várjon a beérkezett adat teljes csomagként kezelése előtt. A 0 250 ms-ot jelent | 0 |

### Külső értesítés modul

A csomóponti hardver zümmögőjének, LED-jének vagy rezgésének vezérlése. Hasznos olyan eszközöknél, amelyeknek fizikailag kell jelezniük, ha üzenet érkezik — különösen felügyelet nélküli vagy kültéri telepítéseknél.

Két független kiváltó van — a bejövő **üzenet** és a fogadott **csengő** karakter —, és mindegyik külön vezérelheti a LED-et, a zümmögőt és a rezgőmotort, ami hat kapcsolót ad. A firmware bekapcsolja a modult, és kiválasztja a kimeneteket, ha a hardveren van zümmögő, rezgőmotor vagy értesítő LED; máshol minden kikapcsolva indul.

| Beállítás | Leírás |
|---------|-------------|
| Aktív | Azt adja meg, hogy a LED-láb magas vagy alacsony szinten aktív. A **Kimeneti láb GPIO** beállítása után látszik |
| Riasztás csengő fogadásakor / GPIO zümmögő riasztás csengő fogadásakor / GPIO rezgő riasztás csengő fogadásakor | Mely kimenetek aktiválódjanak fogadott csengő karakter esetén |
| Riasztás üzenet fogadásakor / GPIO zümmögő riasztás üzenet fogadásakor / Rezgő riasztás | Mely kimenetek aktiválódjanak bejövő üzenet esetén |
| Külső értesítés engedélyezve | A modul főkapcsolója |
| GPIO kimeneti időtartam | Egy riasztás meddig tartson |
| Ismétlési időkorlát | A riasztás ismétlése ennyi ideig, amíg nyugtázzák. A **Nincs beállítva** érték kikapcsolja az ismétlést |
| Kimeneti láb GPIO | Az a láb, amelyre a LED van kötve |
| Kimeneti láb zümmögő GPIO | Az a láb, amelyre a zümmögő van kötve |
| Kimeneti láb rezgő GPIO | Az a láb, amelyre a rezgőmotor van kötve |
| Csengőhang | A PWM-zümmögőn lejátszott hang, RTTTL formátumban. Fájlból is importálható |
| I2S használata zümmögőként | A riasztás helyett I2S hangkimeneten keresztül szólaljon meg |
| PWM zümmögő használata | A zümmögő PWM-mel vezérlése, ami hangmagasság-sorozatot is lehetővé tesz, nem csak egyetlen hangot. A **Kimeneti láb zümmögő GPIO** beállítása után látszik |

### Tárolás és továbbítás modul

Átmenetileg offline csomópontoknak szánt üzeneteket tárol, majd amikor ezek a csomópontok újra csatlakoznak, lejátssza azokat. Elengedhetetlen olyan mesh-hálózatoknál, ahol a csomópontok rendszeresen kilépnek a hatótávolságból és vissza — így a rövid kapcsolatszakadások alatt sem vesznek el üzenetek. Szerverhez ESP32 PSRAM-mal vagy Linuxos `meshtasticd` csomópont kell. A Router vagy Router Late szerepű csomópont a szerver-beállítás kikapcsolt állapotában is szerverként működik.

| Beállítás | Leírás | Alapértelmezett |
|---------|-------------|---------|
| Visszaküldött üzenetek maximuma | Kérésenként legfeljebb ennyi tárolt üzenet kerül vissza. A 0 25-öt jelent | 0 |
| Visszaküldési időablak | Percben, hogy milyen régi tárolt üzenetek kerüljenek vissza. A 0 240-et jelent | 0 |
| Rekordok száma | Legfeljebb ennyi üzenet tárolható. A 0 a szabad PSRAM háromnegyedét jelenti | 0 |
| Életjel küldése | Rendszeresen bejelenti, hogy ez a csomópont tárolás-és-továbbítási szerver | Ki |
| Szerver | Tárolás-és-továbbítási szerverként működik a mesh-hálózatban | Ki |
| Tárolás és továbbítás engedélyezve | A tárolás és továbbítás bekapcsolása | Ki |

### Hatótávteszt modul

Automatikus hatótávteszt-eszköz két csomópont közötti kapcsolat minőségének méréséhez. Engedélyezve a csomópont időnként számlálóval ellátott teszt-üzenetet küld. Egy vevő csomópont naplózza ezeket az üzeneteket, így sétálva vagy vezetve eltávolodva utólag kiderítheted, milyen távolságnál szűntek meg az üzenetek.

A hatótávteszt csak biztonságos elsődleges csatornán működik. Amíg az elsődleges csatorna az alapértelmezett csatornakulcsot használja, az időköz- és CSV-vezérlők inaktívak maradnak — a már bekapcsolt modult továbbra is kikapcsolhatod —, mentéskor pedig a modul kényszerítetten kikapcsol, ha a csatorna nyilvánossá vált.

| Beállítás | Leírás | Alapértelmezett |
|---------|-------------|---------|
| Hatótávteszt engedélyezve | A hatótávteszt bekapcsolása | Ki |
| Mentés | A fogadott teszt-adatok naplózása CSV-fájlként a csomópont saját fájlrendszerén. Csak ESP32 csomópontoknál | Ki |
| Küldési időköz | A teszt-adások közötti idő, rögzített időközök legördülő listájából. A **Nincs beállítva** érték leállítja a küldést | Nincs beállítva |

### Telemetria modul

Szabályozza, milyen telemetriai adatokat oszt meg a csomópontod a mesh-hálózattal. A telemetria tartalmazza az eszköz állapotát (akkumulátor, üzemidő) és a környezeti érzékelők adatait (hőmérséklet, páratartalom, nyomás).

A négy mérőcsoportnak saját bekapcsoló kapcsolója és saját időköze van, így az akkumulátor állapotát gyakran, az érzékelőket ritkán is jelentheted. Az időközök 30 perctől 72 óráig terjednek.

| Beállítás | Leírás | Alapértelmezett |
|---------|-------------|---------|
| Levegőminőségi mérések engedélyezve | Részecske- és CO₂-érzékelő adatainak jelentése | Ki |
| Levegőminőségi mérések időköze | Milyen gyakran jelentse őket | — |
| Eszközmérések szórása | Az eszközmérések küldése a mesh-hálózatnak. Ha ki van kapcsolva, csak a csatlakoztatott kliensekhez mennek. Csak a 2.7.13-as és újabb firmware-en látszik | Ki |
| Eszközmérések időköze | Milyen gyakran jelentse az akkumulátort, az üzemidőt és a csatornakihasználtságot | — |
| Fahrenheit kijelzése | Az eszköz kijelzőjén °F használata. Ez csak a csomópont képernyőjére vonatkozik — az alkalmazás a telefonod nyelvi és területi beállítását követi, lásd [Mértékegységek és nyelvi beállítások](units-and-locale) | Ki |
| Környezeti mérések engedélyezve | A csatlakoztatott környezeti érzékelők jelentése | Ki |
| Környezeti mérések időköze | Milyen gyakran jelentse őket | — |
| Teljesítménymérés engedélyezve | Csatornánkénti feszültség- és áramerősség-értékek jelentése | Ki |
| Teljesítménymérések időköze | Milyen gyakran jelentse őket | — |
| Teljesítménykijelző | A teljesítményértékeket az eszköz kijelzőjén is megjeleníti | Ki |
| Levegőminőség mutatása az eszköz képernyőjén | A levegőminőségi értékeket az eszköz kijelzőjén is megjeleníti. A 2.7.18-as és újabb firmware-en látszik | Ki |
| Környezet mutatása az eszköz képernyőjén | A környezeti értékeket az eszköz kijelzőjén is megjeleníti | Ki |

A támogatott érzékelőkről és a beállítási ajánlásokról lásd a [Telemetria és érzékelők](telemetry-and-sensors) oldalt.

### Előre megírt üzenet modul

Előre beállított üzenetek, amelyek a csomópont fizikai gombjairól érhetők el (forgatógombos, billentyűzetes vagy hasonló beviteli hardverrel rendelkező csomópontokhoz). Határozz meg gyorsan küldhető üzenetek listáját, amelyek telefon csatlakoztatása nélkül is elküldhetők — ideális terepi használatra.

| Beállítás | Leírás | Alapértelmezett |
|---------|-------------|---------|
| Óramutató járásával egyező forgatás / Óramutató járásával ellentétes forgatás / Gombnyomás esemény | Melyik billentyűesemény keletkezik az egyes gombos műveleteknél: **Nincs**, **Fel**, **Le**, **Balra**, **Jobbra**, **Kiválasztás**, **Vissza** vagy **Mégse** | Nincs |
| Üzenetek | Sortöréssel elválasztott üzenetlista | Üres |
| A láb / B láb / Nyomógomb láb | A három láb, amelyre a forgatógomb csatlakozik | 0 |
| Forgatógomb | Forgatógomb használata beviteli eszközként | Ki |
| Csengő küldése | Csengő karakter küldése az üzenettel együtt, hogy a fogadó csomópont Külső értesítés modulja megszólalhasson | Ki |
| Fel/Le/Kiválasztás bevitel | Külön, egyszerűbb beviteli séma fel/le/kiválasztás gombokkal, forgatógomb helyett | Ki |

Néhány beépített gombokkal vagy billentyűkkel rendelkező kártyán a beviteli beállítások már ki vannak töltve. Két régebbi mező, az **Előre megírt üzenet engedélyezve** és a **Bemeneti forrás engedélyezése**, csak a 2.7-nél régebbi firmware-es csomópontnál látszik, vagy ha még van bennük érték.

### Hang modul

Codec2 hangtámogatás alacsony sávszélességű hangüzenetekhez a mesh-hálózaton. Ez egy **kísérleti** funkció, amely a hangot a Codec2 kodekkel nagyon kis adatcsomagokba kódolja. Speciális hardver kell hozzá, I2S mikrofon és hangszóró, a hangminőség pedig alacsony.

| Beállítás | Leírás | Alapértelmezett |
|---------|-------------|---------|
| Bitráta | A Codec2 bitrátája, **450 bps** és **3200 bps** között. Az alacsonyabb értékek kevesebb sávszélességet használnak, de gyengébb a hang | Alapértelmezett |
| Codec2 engedélyezve | A hang modul bekapcsolása | Ki |
| I2S órajel-láb | A GPIO-láb az I2S bitórajelhez | 0 |
| I2S adatbemeneti láb | GPIO-láb az I2S adatbemenetéhez | 0 |
| I2S adatkimeneti láb | GPIO-láb az I2S adatkimenetéhez | 0 |
| I2S szóválasztó láb | GPIO-láb az I2S szóválasztóhoz | 0 |
| PTT láb | A beszédgomb (nyomva beszélés) GPIO-lába. A 0 a GPIO 39-et használja | 0 |

### Távoli hardver modul

GPIO-vezérlés a mesh-hálózaton keresztül. Lehetővé teszi, hogy egy távoli csomópont olvassa vagy írja egy másik csomópont GPIO-lábait — hasznos relék kapcsolására, kapcsolók olvasására vagy külső hardver távoli vezérlésére.

> ⚠️ **Figyelem:** Az **Nem definiált lábak elérésének engedélyezése** bekapcsolása minden GPIO-lábhoz hozzáférést ad a távoli csomópontoknak, ami zavarhatja a csomópont saját hardverét. Csak dedikált GPIO-csomópontokon kapcsold be.

| Beállítás | Leírás | Alapértelmezett |
|---------|-------------|---------|
| Nem definiált lábak elérésének engedélyezése | Hozzáférés bármelyik GPIO-lábhoz (biztonsági kockázat) | Ki |
| Elérhető lábak | Legfeljebb 4 GPIO-láb, amelyet ez a csomópont távoli olvasásra/írásra tesz elérhetővé | Nincs |
| Távoli hardver engedélyezve | A távoli GPIO-elérés bekapcsolása | Ki |

### Szomszéd-információ modul

A közvetlenül hallott szomszédokról küld információt, így feltérképezhető a mesh-hálózat topológiája. Minden engedélyezett csomópont időnként megosztja a többi csomópont listáját, amelyet hallani tud, és azok jelerősségét.

| Beállítás | Leírás | Alapértelmezett |
|---------|-------------|---------|
| Szomszéd-információ engedélyezve | A szomszédok adásának bekapcsolása | Ki |
| Adás LoRa-n keresztül | A szomszéd-információ LoRa-n is adása, nem csak MQTT-n és a csatlakoztatott alkalmazáson. Az alapértelmezett kulcsú és nevű csatornán nem érhető el | Ki |
| Frissítési időköz | Milyen gyakran adja le a szomszédlistát, másodpercben. Legalább 4 óra | 0 (firmware-alapértelmezés) |

Arról, hogyan használhatod a szomszédadatokat a mesh-topológia feltérképezéséhez, lásd a [Helyi mesh-felderítés](discovery) oldalt.

### Környezeti világítás modul

A támogatott hardveren lévő beépített NeoPixel vagy más címezhető RGB LED-ek vezérlése. Használható állapotjelzőként, értesítő fényként vagy díszítő effektusként.

A színt a minta **Előre beállított színek** sorával vagy a **Piros**, **Zöld** és **Kék** csúszkákkal válaszd ki. A **Speciális** gomb ugyanezt a három értéket számmezőkben nyitja meg.

| Beállítás | Leírás | Alapértelmezett |
|---------|-------------|---------|
| Áram | A LED meghajtóáramának értéke, 0 és 31 között | 10 |
| LED állapota | A LED be- vagy kikapcsolása | Ki |
| Piros / Zöld / Kék | Az egyes színcsatornák értéke, 0 és 255 között | A csomópont számából származik |

### Érzékelő modul

A csomópontodból mozgás- vagy ajtóérzékelő riasztórendszert csinálhatsz. Amikor egy GPIO-láb állapotváltozást érzékel (mozgás, kinyílt ajtó), a csomópont riasztóüzenetet küld a mesh-hálózaton.

| Beállítás | Leírás | Alapértelmezett |
|---------|-------------|---------|
| Érzékelő engedélyezve | Az érzékelő bekapcsolása. Ahhoz is be kell lennie kapcsolva, hogy a riasztásait fogadó csomópontok vagy a naplóját ábrázoló csomópontok működjenek | Ki |
| Figyelt GPIO-láb | Az érzékelőre kötött GPIO-láb. A 0 kikapcsolja a modult | 0 |
| Legrövidebb idő két érzékelési üzenet között | A riasztóüzenetek közötti legrövidebb idő | 0, amit a firmware 1 órának vesz (Router szerepnél 12 óra) |
| Név | Az érzékelő egyedi neve, az üzenetekben használva | Üres |
| Csengő küldése | Csengő karakter csatolása a riasztásokhoz | Ki |
| Állapotjelentés időköze | Milyen gyakran küldje el az érzékelő állapotát, akkor is, ha nem érzékelt semmit. A **Nincs beállítva** érték csak érzékeléskor küld | Nincs beállítva |
| Kiváltó típusa | Hogyan feleltetődik meg a láb állapota az érzékelési eseménynek: **Magas**, **Alacsony**, **Felfutó él**, **Lefutó él**, **Mindkét él magas** vagy **Mindkét él alacsony** | Magas |
| Belső felhúzó ellenállás használata | A láb belső felhúzó ellenállásának bekapcsolása | Ki |

### Paxcounter modul

Emberszámláló Wi-Fi és BLE próbakérések alapján. A közeli eszközöket úgy számolja, hogy passzívan figyeli azokat a próbakéréseket, amelyeket a telefonok és laptopok a hálózatok keresésekor küldenek. Csak ESP32 eszközökön érhető el. A számok közelítőek, mert egy ember több eszközt is hordhat magánál, ezért a modul leginkább gyalogos forgalom becslésére alkalmas, például túraútvonalakon vagy rendezvényhelyszíneken.

| Beállítás | Leírás | Alapértelmezett |
|---------|-------------|---------|
| BLE-küszöb (dBm) | Ugyanaz a határérték a BLE-hirdetésekre | 0, amit a firmware −80 dBm-nek vesz |
| PAX számláló engedélyezve | Az emberszámlálás bekapcsolása. A működéshez a csomóponton a Wi-Fi-nek és a Bluetooth-nak is ki kell lennie kapcsolva | Ki |
| Frissítési időköz | Milyen gyakran jelentse a számokat | — |
| Wi-Fi-küszöb (dBm) | Az ennél gyengébb Wi-Fi-próbakéréseket figyelmen kívül hagyja, így a távoli eszközök nem számítanak bele | 0, amit a firmware −80 dBm-nek vesz |

### Állapotüzenet modul

Az állapotüzenetnek nincs modulképernyője. A csomópont többi azonosítójával együtt szerkesztheted, a [Beállítások — Eszköz és felhasználó](settings-radio-user#felhasználói-profil) oldalon.

### Mesh Beacon modul

Meghívót küld a mesh-hálózatodba, és másoktól is fogad meghívókat. A bejegyzés csak a 2.8.0-s vagy újabb firmware-t futtató csomópontokon látszik. A teljes útmutatóért lásd a [Helyi mesh-felderítés](discovery) oldalt.

### TAK modul

A Team Awareness Kit integrációja az ATAK és a WinTAK alkalmazásokkal való együttműködéshez. A bejegyzés címkéje **TAK (ATAK)**. Két feltételnek kell teljesülnie, mielőtt megjelenik a modulok listájában: a csomóponton 2.8.0-s vagy újabb firmware fut, és a **Beállítások → Eszközkonfiguráció → Eszköz** menüpontban az **Eszközszerep** **TAK** vagy **TAK Tracker** értékre van állítva. A részletes beállításért és használatért lásd a [TAK-integráció](tak) oldalt.

## Rendszergazdai funkciók

### Távoli adminisztráció

A távoli adminisztráció egy másik csomópont beállításait módosítja a mesh-hálózaton keresztül. A célcsomópontnak fel kell sorolnia a te csomópontod nyilvános kulcsát az egyik **Rendszergazdai kulcs** bejegyzésében, amelyet a **Beállítások → Biztonság** képernyőn kell megadni.

1. Koppints a célcsomópontra a csomóponti listában, hogy megnyisd a részletező képernyőjét.
2. Az **Adminisztráció** kártyán koppints a **Távoli adminisztráció** gombra. Az alkalmazás először munkamenetet hoz létre a csomóponttal, ezt a *Távoli munkamenet létrehozása…* felirat jelzi, majd megnyitja annak **Beállítások** képernyőjét.
3. Módosítsd a konfigurációt.
4. Koppints a **Mentés** vagy a **Mentés és újraindítás** gombra. A módosítások a mesh-hálózaton keresztül kerülnek elküldésre.

### Eszközműveletek

A **Beállítások → Adminisztráció** egyszeri műveleteket tartalmaz, mindegyik megerősítő párbeszédablak mögött:

| Művelet | Mit csinál |
|---|---|
| Idő beállítása | Elküldi a telefonod óráját a csomópontnak |
| Újraindítás | Újraindítja a csomópontot |
| Újraindítás DFU módba | Az nRF52 csomópontot a rendszerbetöltőjébe indítja, ahol mindaddig nincs a mesh-hálózaton, amíg új firmware-t nem töltenek fel, vagy nem állítják vissza. A 2.6.0-s és újabb rendszerbetöltőn 6 perc után, frissítési tevékenység nélkül a telepített firmware indul el. Csak nRF52 csomópontoknál látszik |
| Leállítás | Kikapcsolja a csomópontot |
| Gyári visszaállítás | Minden beállítást visszaállít a gyári alapértelmezésre |
| Csomóponti adatbázis törlése | Törli a csomóponti adatbázist. Ez a párbeszédablak egy **Kedvencek megőrzése?** kapcsolót tartalmaz |

> ⚠️ **Figyelem:** A gyári visszaállítás minden beállítást, csatornát és kulcsot töröl, és nem vonható vissza. Visszaállítás előtt használd a **Konfiguráció exportálása** funkciót a csomópont beállításainak mentéséhez, és a Biztonság képernyőn a **Kulcsok mentése** gombot a kulcsok mentéséhez, hogy utána mindkettőt vissza tudd állítani.

### Mentés és visszaállítás

A **Beállítások → Mentés és visszaállítás** menüpontban a **Konfiguráció exportálása** gombbal a csatlakoztatott csomópont teljes konfigurációját fájlba írhatod, a **Konfiguráció importálása** gombbal pedig egy mentett fájlt olvashatsz vissza. A forgalomkezelési beállításokat exportálja, de importáláskor nem alkalmazza őket. Exportálj gyári visszaállítás előtt, vagy ha egy csomópont beállítását át akarod másolni egy másikra. Ez a rész csak a saját csomópontodnál látszik, távoli adminisztrációnál nem.

Ugyanez a rész az alkalmazás saját adatainak mentését is kezeli az adott csomóponthoz: az alkalmazásban tárolt üzeneteket és csomópontokat, nem a csomópont beállításait.

- Az **Alkalmazásadatok mentése** az adatokat a csomópont nevét és a dátumot tartalmazó fájlba menti. A mentett túrákat is tartalmazza a fényképeikkel, a megjegyzett tervezőeredményeket, az eszközelőzményeket, a mentett terjedési területeket, az importált térképrétegeket, valamint az asszisztens beszélgetéseit és memóriáját. A visszaállítás hozzáadja őket, és nem törli a többit (a tervezőeredmények listáját és ugyanazon eszköz előzményeit a mentésből veszi). A letöltött térképek, a domborzat, az épületek és a modellek nem részei a mentésnek.
- Az **Alkalmazásadatok visszaállítása** megerősítés után lecseréli az adott csomópont üzeneteit és csomópontjait a mentés tartalmára. Csak sérülésmentes mentést fogad el, amelyet azonos adatbázis-verziójú alkalmazás készített. A visszaállítás az alkalmazás újraindítása és a csomóponthoz való újracsatlakozás után lép életbe.

Mindkettő a kérdezés után először bontja a csomópont kapcsolatát, és a csatlakoztatott csomópont adatain dolgozik. Ha nincs csatlakoztatott csomópont, a legutoljára csatlakoztatott csomóponton működnek. Amíg az alkalmazás nem tárolt adatot egyetlen csomóponthoz sem, letiltva maradnak, a *Csatlakozz először eszközhöz. Még nincs mentendő vagy visszaállítandó alkalmazásadat.* sorral.

### Speciális

A **Beállítások → Speciális** menüpont a helyi állapotot olvasó vagy átíró eszközöket gyűjti össze, és szintén csak a saját csomópontodnál látszik: **Firmware-frissítés** OTA-képes hardveren, **Csomóponti adatbázis tisztítása**, **TAK-szerver**, **Helyi mesh-felderítés** és a **Hibakeresési panel**.

#### Csomóponti adatbázis tisztítása

Eltávolítja a csomópontokat a csomóponti adatbázisból — az alkalmazás másolatából *és* a csomópont saját adatbázisából is, így ez nem csak megjelenítési tisztítás. A két szűrő együtt hat, nem külön-külön; a képernyő úgy fogalmaz, hogy *a kijelölések összeadódnak*.

- **Törlés az N napnál régebben utoljára látott csomópontoknál** — mindig érvényes. A csúszka 7 és 365 nap között fut, 30-nál indul; ha a **Csak ismeretlen csomópontok törlése** be van kapcsolva, az alsó határ 0-ra csökken.
- **Csak az ismeretlen csomópontok törlése** — ugyanezt a törlést arra szűkíti, amelyek soha nem küldték el a felhasználói adataikat. Az időkorlát ezen felül továbbra is érvényes.

A képernyő a szűrők állítása közben felsorolja a törlésre kijelölt csomópontokat. A **Tisztítás most** gomb egy újabb megerősítés után végrehajtja a törlést, és ez nem vonható vissza. A kedvencnek jelölt csomópontok, a figyelmen kívül hagyott csomópontok és az elmúlt hét napban hallott nyilvános kulcsú csomópontok a szűrőktől függetlenül soha nem kerülnek törlésre — ezért lehet a törlésre kijelölt lista rövidebb, mint vártad.

#### Hibakeresési panel

Megnyitja a **Csomagok** és az **Alkalmazásnaplók** füleket a diagnosztikai kimenet megtekintéséhez, szűréséhez és exportálásához. A teljes útmutatót lásd a [Hibakereső naplók](debug-logs) oldalon.

### Alkalmazás beállításai

A **Beállítások** képernyő **Alkalmazás** része az alkalmazást konfigurálja, nem a csomópontot, és csak akkor látszik, ha a saját csomópontod van kiválasztva. Ebben, sorrendben, ezek vannak:

- **Elemzés és összeomlásjelentés engedélyezése.** — be- vagy kijelentkezés a diagnosztikától. Csak a Google Play verzióban.
- **Telefon helyzetének megosztása a mesh-hálózattal** — a telefonod pozíciójának megosztása, ha a csomópontnak nincs GPS-jele. Pontos helyadat kell hozzá: ha a hozzávetőleges helyzet engedélyezett, a bekapcsoláskor pontosat kér. Amíg a telefon nyugton van, a GPS pihen: ha ugyanabban a körzetben egymás után három jelzést kapott, a csomópont megosztási pontosságával, az alkalmazás addig nem kér helyadatot, amíg a telefon nem mozdul, a csomópont pedig az utolsó pozíciót sugározza tovább. A GPS bekapcsolva marad, ha egyik csatorna sem oszt meg pozíciót, teljes pontossággal, a Lost and Found szerepnél, vagy mozgásérzékelő nélküli telefonon.
- **Cirill betűk tömörített kódolása** — a nevekben lévő, egymásra hasonlító karakterek kezelése.
- **Nyelv**, **Téma** és **Mértékegységek**. A világos, sötét és dinamikus témák mellett a **Téma** két **fekete-fehér** témát is tartalmaz (világos: fehér háttér és sötét szöveg, sötét: fekete háttér és világos szöveg). Ezekben az alkalmazás belseje szürke árnyalatokban jelenik meg, beleértve a jelerősséget, a diagramokat, a csomópontszíneket és a térképet. Párbeszédablakok és menük még mutathatnak néhány színt. A **Mértékegységek** lehet metrikus, angolszász vagy a rendszert követő, és a [Mértékegységek és nyelvi beállítások](units-and-locale) oldalra visz.
- **Teljes üzenetidőbélyegek mutatása**.
- **Eszközadatbázis-gyorsítótár korlátja**, amely megadja, mennyi előzmény marad meg.
- **Hatótávteszt-csomagok**, **Összes csomag** és **Csomóponti adatbázis** exportálása.
- **Csomóponti elrendezés** — mennyi részletet mutasson a csomóponti lista minden sora.
- **Wi-Fi beállítás mPWRD-OS-hez** — lásd a [Csatlakozások](connections) oldalt.
- **Üzenetszűrő** — elrejti azokat a bejövő üzeneteket, amelyek általad megadott szavakat tartalmaznak. Szavak megadása nélkül nem csinál semmit.
- **Rendszer-MI** — csak ott jelenik meg, ahol az alkalmazás-funkciók elérhetők; lásd az [Alkalmazásfunkciók](app-functions) oldalt.

Az **Engedélyek** rész az **Alkalmazás** fölött áll, így aki a bevezetés során kihagyott egy engedélyt, vissza tud térni hozzá. Az **Információk** alatta van, benne a **Bemutató megjelenítése**, az **Alkalmazás értesítései**, a **Rendszerbeállítások**, a **Névjegy**, az alkalmazás verziója és a **Chirpy Hop** nevű futójáték. A **Súgó és dokumentáció** zárja a képernyőt.

### Névjegy

A **Beállítások → Névjegy** menüpont az alkalmazás saját azonosságát mutatja, nem a csomópontét, három részben:

- **Mi az MT_SW?** — a projekt rövid leírása.
- **Alkalmazások** — a **Hardverre van szükséged?** szöveggel nyílik, ez egy körbeforduló körhinta a népszerű eszközökről, amely a vásárlás helyére visz. Felsorolja a GitHub-tárolót is, a futó alkalmazásverziót és a **Köszönetnyilvánítás** részt (lásd a következő szakaszt).
- **Projektinformáció** — linkek a weboldalhoz, ehhez a dokumentációhoz és a GNU GPL v3 licenchez, amely alatt az alkalmazás megjelent.

A lábléc megadja a szerzői jogi tudnivalókat, és azt, hogy az alkalmazás szabad szoftver, garancia nélkül, amelyet ugyanazon licenc alatt tovább terjeszthetsz.

### Köszönetnyilvánítás

A **Névjegy** oldalról érhető el. Felsorolja az alkalmazásban szereplő összes nyílt forráskódú könyvtárat a licencükkel együtt, amelyet az AboutLibraries állít elő fordításkor.

### Távoli adminisztráció hibaelhárítása

- **„Nem érhető el a csomópont — próbáld újra, vagy menj közelebb.”** A célcsomópont lehet hatótávon kívül vagy offline, vagy nem sorolja fel a te csomópontod nyilvános kulcsát rendszergazdai kulcsként. Ellenőrizd a célcsomóponton a **Rendszergazdai kulcs** bejegyzéseket.
- **„Csatlakozz egy eszközhöz a távoli csomópontok adminisztrálásához.”** A saját csomópontod nincs csatlakoztatva. Csatlakoztasd újra a [Csatlakozások](connections) képernyőről.
- **A változások nem érvényesülnek** — néhány beállításhoz újraindítás kell. Mentés után próbáld ki az Újraindítás műveletet.

## Kapcsolódó témák

- [Beállítások — Eszköz és felhasználó](settings-radio-user) — a csomópont és a felhasználói profil alapbeállításai
- [Modulkonfiguráció referenciája](https://meshtastic.org/docs/configuration/module) — részletes modul-dokumentáció a meshtastic.org oldalon
- [GYIK](https://meshtastic.org/docs/faq/) — gyakori kérdések a meshtastic.org oldalon
