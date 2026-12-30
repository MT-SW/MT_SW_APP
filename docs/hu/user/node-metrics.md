---
title: Csomóponti mérőszámok
parent: Felhasználói útmutató
nav_order: 5
last_updated: 2026-12-26
description: Telemetriai műszerfalak minden mesh-csomóponthoz — eszköz állapota, környezeti érzékelők, levegőminőség, jelminőség, teljesítmény, traceroute és pozícióelőzmények.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Csomóponti mérőszámok

A csomópont-részletező képernyő minden mesh-csomóponthoz átfogó telemetriai adatokat és mérőszámokat mutat.

## Mérőszámok megtekintése

1. Nyisd meg a **Csomópontok** képernyőt.
2. Koppints a megvizsgálni kívánt csomópontra.
3. Görgess a **Telemetria** részhez, és keresd meg a kívánt kategóriát — **Jelminőség**, **Eszközmérések**, **Környezeti mérések**, **Levegőminőségi mérések**, **Teljesítménymérések**, **Pozíció** és a többi.
4. Egy sor frissítés gombjára koppintva kérd el a csomóponttól a friss értéket. A mellette lévő diagram-gomb megnyitja az adott kategória előzményeit, és csak akkor jelenik meg, ha a csomópont már jelentett ilyen típusú telemetriát.

![Csomópont-részletek — helyi eszköz](../../assets/screenshots/nodes_detail_local.png)

A **Pozíció** sor kinyílik, és megmutatja a GPS-t megosztó csomópontok helyadatait:

![Pozíció beágyazott tartalma](../../assets/screenshots/nodes_position.png)

> ℹ️ **Megjegyzés:** A mérőszámok csak akkor érhetők el, ha a távoli csomópont jelentette őket. A mérőszámok a csomópont telemetriai beállításaiban megadott időközönként frissülnek.

## Eszközmérések

Minden csomópont által jelentett alapvető működési adatok:

| Mérőszám | Leírás |
|--------|-------------|
| Akkumulátor szintje | Az aktuális akkumulátor-töltöttség százalékban |
| Feszültség | Az akkumulátor feszültségének értéke |
| ChUtil | A helyi levegőidő hány százaléka van használatban |
| AirUtil | Az utolsó óra hány százalékában adott a csomópont |
| Üzemidő | Az utolsó újraindítás óta eltelt idő |

Az eszközmérések a csomópont-részletező képernyőn nem jelennek meg kártyaként. A sorában lévő diagram-gombbal nyisd meg az Eszközmérések képernyőt: itt az akkumulátor szintje, a feszültség, a ChUtil és az AirUtil időbeli grafikonon látszik, az összes érték — beleértve az üzemidőt is — pedig az időbélyegével együtt alatta listázva. A képernyő tetején válassz időkeretet, a címsor mentés ikonjával pedig a látható előzményeket CSV-fájlba exportálhatod.

A telemetria grafikonjai, listái és exportjai egy csomóponthoz a csomagnapló által tárolt legfrissebb 10 000 mérést fedik le. Ezen túl az **Összes** ezt jelzi az idősávok alatt.

> 💡 **Tipp:** Ahol egy kategória kártyákat mutat (Környezet, Levegőminőség és Energia), tartsa lenyomva a kártyát az értéke vágólapra másolásához. Egy grafikon képernyőn csippentéssel nagyíthatja az időtengelyt. A vonal megszakadása azt jelenti, hogy a csomópont szokásosnál hosszabb ideig volt csendben, a pont pedig olyan mérés, amelynek mindkét oldalán megszakadás van.

## Környezeti mérések

Környezeti érzékelők adatai (kompatibilis hardver szükséges):

| Mérőszám | Érzékelő példák |
|--------|-----------------|
| Hőmérséklet | BME280, BME680, SHT31 |
| Páratartalom | BME280, BME680, SHT31 |
| Légnyomás | BME280, BMP280 |
| Gázellenállás | BME680 |
| IAQ (levegőminőség) | BME680 |

A környezeti mérések időben, mértékegységenként külön, egymásra helyezett grafikonon jelennek meg: a hőmérséklet, a páratartalom, a nyomás és a csomópont által jelentett minden más érték saját grafikont kap, a mértékegységgel az Y tengelyen. A páratartalom és a talajnedvesség 0 és 100% között van. Adat nélküli mértékegységnek nincs grafikonja. A gázellenállás kΩ-ban mérhető, és ki van kapcsolva, amíg a csomópont az ebből számított IAQ-t jelenti. Koppintson a chipjére a megjelenítéséhez.

A BME680 **IAQ (beltéri levegőminőség)** index egyetlen, 0–500+ közötti érték, amelyet a gázellenállásból számolnak, és hétsávos skálán mutatnak. Minden sávnak van színe és felirata:

| IAQ | Felirat |
|-----|-------|
| 0–50 | Kiváló |
| 51–100 | Jó |
| 101–150 | Enyhén szennyezett |
| 151–200 | Mérsékelten szennyezett |
| 201–250 | Erősen szennyezett |
| 251–350 | Súlyosan szennyezett |
| 351 és felette | Rendkívül szennyezett |

Az IAQ-grafikon ezeket a sávokat árnyékolja a vonal mögött.

A csomópont-részletező képernyőn az **IAQ** csempe vezeti a környezeti értékeket. Megmutatja az értéket a sávjának feliratával, például **120 (Enyhén szennyezett)** formában, a sáv színében, és egy színátmenetes sáv jelöli, hol helyezkedik el az érték a skálán. Koppints rá a jelmagyarázat megnyitásához.

![IAQ-jelmagyarázat a hét sávval és azok színeivel](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Tipp:** A környezeti mérésekhez érzékelőnek kell csatlakoznia a távoli csomóponthoz. Nem minden csomópont jelent környezeti adatot. A támogatott érzékelők teljes listájáért lásd a [Telemetria és érzékelők](telemetry-and-sensors) oldalt.

## Levegőminőségi mérések

A levegőminőség a részecske-, gázindex- vagy CO₂-érzékelővel felszerelt csomópontok külön mérőszámnézete. Ez **különbözik** a Környezeti mérések alatt felsorolt BME680 IAQ-értéktől — az IAQ egyetlen gázellenállásból származó index, a levegőminőségi nézet pedig a részecske-, VOC-, NOx- és CO₂-méréseket ábrázolja.

Az indexek jönnek először, utána a CO₂, majd a nyers részecskeértékek: AQI, VOC-index, NOx-index, CO₂, PM2.5, PM1.0, PM10.

| Mérőszám | Mértékegység | Leírás |
|--------|------|-------------|
| AQI | EPA-index | Az EPA **NowCast** AQI a csomópont legutóbbi PM2.5-előzményeiből számolva, súlyossági színes felirattal és színátmenetes sávval. Az értékek óránként átlagolódnak, ahogy az EPA teszi, és az AQI akkor látszik, ha az utolsó 3 óra közül 2-ben van adat |
| VOC-index | 1–500 | Sensirion VOC-index (SGP40, SGP41, SEN5x): **Normális** 100-ig, **Mérsékelt** 250-ig, **Magas** 400-ig, e fölött **Nagyon magas**, színátmenetes sávval |
| NOx-index | 1–500 | Sensirion NOx-index (SGP41, SEN5x): **Normális** 20-ig, **Mérsékelt** 150-ig, **Magas** 300-ig, e fölött **Nagyon magas**, színátmenetes sávval |
| CO₂ | ppm | Szén-dioxid-koncentráció |
| PM2.5 | µg/m³ | 2,5 mikronnál kisebb részecskék |
| PM1.0 | µg/m³ | 1,0 mikronnál kisebb részecskék |
| PM10 | µg/m³ | 10 mikronnál kisebb részecskék |
| CO₂ hőmérséklete | °C / °F | A CO₂-érzékelő saját hőmérséklete (pl. SCD4x) |
| CO₂ páratartalma | % | A CO₂-érzékelő által jelentett relatív páratartalom |

A CO₂-értékek súlyosság szerint színezettek, így a levegőminőség egy pillantással leolvasható. A sötét mód ugyanezeknek a színeknek a világosabb árnyalatait használja:

| Sáv | CO₂-tartomány (ppm) | Szín |
|------|-----------------|-------|
| Jó | < 1000 | Zöld |
| Dohos | < 2000 | Borostyán |
| Rossz | < 5000 | Narancs |
| Veszélyes | < 30000 | Piros |
| Evakuálás | ≥ 30000 | Sötétpiros |

![Levegőminőségi értékek színkódolt CO₂-súlyossággal](../../assets/screenshots/node-metrics_air_quality.png)

A **Levegőminőségi mérések** sor mindig szerepel a csomópont-részletező képernyőn; diagram-gombja akkor jelenik meg, amint a csomópont levegőminőségi telemetriát jelentett. A levegőminőségi nézetből a következőket teheted:

- Válassz **időkeretet** a grafikonokhoz. A részecske-értékek közös tengelyen vannak, amelyet úgy skálázunk, hogy a nulla értékek látszanak maradjanak, a CO₂-nak pedig saját tengelye van jobbra, hogy ne lapítsa le őket.
- Szűrés a **mérőchipekkel** — csak az adattal rendelkező mérések jelennek meg. Amíg a naplóban van AQI, a grafikon az indexekkel és a CO₂-val indul, a részecskeértékek pedig kimaradnak a grafikonból és az AQI-val rendelkező naplóbejegyzésekből. Ha csak az AQI, a VOC, a NOx vagy a CO₂ van a grafikonon, a súlyossági sávjai árnyékolják a hátteret. A be- vagy kikapcsolt chip a nézet következő megnyitásakor is megmarad; a Környezet grafikon jelmagyarázó chipjei ugyanígy működnek.
- Koppints a csomópont részletező képernyőjén lévő **AQI**, **VOC-index** vagy **NOx-index** csempére a jelmagyarázat megnyitásához.
- **Frissítés / kérés** a legfrissebb levegőminőségi telemetriáért.
- **Exportálás CSV-be** táblázatkezelőben való elemzéshez.

A támogatott levegőminőségi hardverekről lásd a [Telemetria és érzékelők](telemetry-and-sensors) oldalt.

## Jelminőség

LoRa-jelminőségi információk:

| Mérőszám | Leírás |
|--------|-------------|
| SNR | Jel-zaj viszony (minél magasabb, annál jobb) |
| RSSI | Vett jelerősség-jelzés (minél közelebb 0-hoz, annál jobb) |
| Zajszint | Helyi háttér-RF-zaj dBm-ben (minél negatívabb, annál csendesebb) |

### A jelminőség viszonyítási alapja

A jelminőséget az **SNR az aktív LoRa-modem-előbeállítás demodulációs küszöbéhez képest** adja, nem rögzített határértékek alapján — egy adott SNR más-más jelent az előbeállítások között (például a −16 dB Jó a Long Fast-on, de Nincs a Short Fast-on). Ha az RSSI és egy zajszint-érték is rendelkezésre áll, az alkalmazás a különbségüket is értékeli az előbeállítás határához képest, és a rosszabb értékelést használja. Egyébként az RSSI csak megjelenítésre szolgál. A táblázatban a *határ* az előbeállítás SNR-határát jelenti.

| Minőség | Feltétel |
|---------|----------|
| Jó | Az SNR az előbeállítás határa felett van |
| Megfelelő | Legfeljebb 5,5 dB-lel a határ alatt |
| Rossz | 5,5 dB-től 7,5 dB-ig a határ alatt |
| Nincs | Több mint 7,5 dB-lel a határ alatt |

A teljes magyarázatért lásd a [Jelerősségmérő megértése](signal-meter) oldalt.

A csatlakoztatott csomópont helyi statisztikái a Jelminőségben is megjelennek, ha elérhetők. Ezek a naplók tartalmazzák a zajszintet, a forgalmi számlálókat, a továbbítási számlálókat, az online csomópontok számát és az üzemidőt. A zajszint-grafikon szaggatott referenciavonalat használ −85 dBm-nél, hogy segítsen azonosítani a zsúfolt RF-környezetet. Ahol az SNR-t ábrázolják, a feliratozott vonalak jelzik, hol kezdődnek a Jó, Közepes és Gyenge minősítések az Ön LoRa-beállításához.

- **Kérés** — friss Helyi statisztika telemetriai jelentés kérése a csatlakoztatott csomóponttól
- **Törlés** — az adott csomóponthoz tartozó Helyi statisztika-naplók eltávolítása
- **Mentés** — a látható Helyi statisztika-előzmények exportálása CSV-be

## Teljesítménymérések

Teljesítménykezelési telemetria (INA-érzékelő vagy kompatibilis hardver szükséges):

| Mérőszám | Leírás |
|--------|-------------|
| Feszültség | Csatornánkénti feszültségérték |
| Áramerősség | Csatornánkénti áramfelvétel milliamperben |

A csomópont-részletező képernyő minden olyan csatornához mutat egy kártyát, amely jelentett adatot, legfeljebb nyolcat, a csatornának adott néven vagy **Csatorna** *N* névvel. Ha egy csatorna csak feszültséget vagy csak áramerősséget jelentett, csak az az érték látszik. A **Teljesítménymérések** sorának diagram-gombja a grafikon-képernyőt nyitja meg. Itt minden adatot jelentő csatornához egy chip tartozik, legfeljebb nyolc, és a kiválasztott csatornát ábrázolja. A chipek alatti címke-mezővel adhatsz a csatornának saját nevet, például Napelem vagy Akkumulátor. Az alkalmazás feszültségből és áramerősségből nem számol wattértéket.

## Traceroute

A traceroute megmutatja, milyen úton megy egy üzenet a mesh-en keresztül:

1. A csomópont-részletező képernyő **Telemetria** részében koppints a **Traceroute** sor frissítés gombjára. Saját csomópontodra nem indíthatsz traceroute-ot. Az alkalmazás legfeljebb 10 másodpercenként egy traceroute-ot küld, bármely csomópontra, és a csomóponti lista érintéssel-tartásos menüjében lévő **Útvonal követése** ugyanezt a várakozást használja.
2. Az alkalmazás traceroute-kérést küld a célcsomópontnak. A kérés előzményeiben **Várakozás válaszra** felirat látszik, amíg le nem zárul.
3. Az eredmények minden ugrást megmutatnak a saját SNR-ével.

A traceroute-gomb gyűrűje megmutatja, hány másodperc van hátra a következő kérés engedélyezéséig, a csomóponti lista **Útvonal követése** felirata pedig **Útvonal követése ennyi múlva: N s** szöveget mutat ugyanerre a várakozásra.

### A traceroute-eredmények olvasása

A traceroute oda-vissza út, ezért minden mentett eredmény tartalmaz irányonkénti ugrásszámot, **Előre ugrások** és **Vissza ugrások** néven, valamint az **Oda-vissza idő** másodpercben. A **Közvetlen** jelölésű eredmény a célt továbbító nélkül érte el. Koppints egy eredményre, hogy elolvasd a célnak küldött és a hozzád visszaküldött útvonalat, minden ugrás SNR-ével. Ez a nézet a **Megjelenítés a térképen** gombot kínálja, amely ugyanezt az utat rajzolja ki: a célig tartó útvonal folytonos, a visszaút szaggatott vonallal, feltéve, hogy a kiindulási és a célcsomópont mindkettő megosztott már pozíciót.

Ha egy továbbító nem rögzítette magát az útvonalban, **Ismeretlen ugrás** néven jelenik meg, ha pedig a csomópontodnak nincs róla bejegyzése, a csomópont azonosítójaként, például `!a1b2c3d4` alakban. Az olyan ugrás, amelynek csomópontját utoljára MQTT-n keresztül hallották, `(MQTT)` jelölést kap.

Az előzmények azokat a traceroute-okat is megőrzik, amelyeket ez az alkalmazás nem kért:

- A **Megfigyelt** jelölés azt jelenti, hogy ez a csomópont válaszolt egy máshol indított kérésre, például a saját csomópontod képernyőjéről indítottra. Van ugrásszáma, de oda-vissza ideje nincs, és a grafikonon a pontjai üres gyűrűk.
- A **Követte: *csomópont*** jelölés azt jelenti, hogy az a csomópont futtatott traceroute-ot a tiédhez. Megmutatja a bejövő útvonalat minden ugrás SNR-ével, de visszaútvonalat, oda-vissza időt és térképet nem, és nem kerül a grafikonra.

A **Nincs válasz** jelölésű eredmény azt jelenti, hogy a cél két percen belül nem válaszolt, vagy a mesh jelezte, hogy a kérés nem kézbesíthető. A cél lehet hatótávon kívül, alvó állapotban, vagy úgy beállítva, hogy ne válaszoljon. Várd meg, amíg lejár a 10 másodperces várakozás, és próbáld újra; ha tartósan nem sikerül, előbb küldj közvetlen üzenetet, hogy kiderüljön, egyáltalán elérhető-e a csomópont.

A **Sebességkorlát** jelölésű eredmény azt jelenti, hogy a csomópontod visszautasította a kérést, mert 10 másodpercenként csak egy traceroute-ot küld. Várj a várakozás lejártáig, és próbáld újra.

## Pozíciónapló

A **Pozíció** sor diagram-gombja a csomópont pozícióelőzményeit nyitja meg: a nyomvonalát a térképen, és minden pozícióbejelentés listáját a szélességi és hosszúsági fokkal, a látható műholdak számával, a magassággal, a sebességgel, az iránnyal és az időbélyeggel. A címsorból teheted:

- **GPX exportálása** a nyomvonal GPX-fájlba mentéséhez. A GPS-jel nélküli bejelentések kimaradnak.
- A lista mentése CSV-be.
- A rögzített nyomvonal **Törlése**, megerősítés után. Ez nem vonható vissza.
- Friss pozíció kérése egy távoli csomóponttól.

## Szomszéd-információ

Megmutatja, mely csomópontokat hallhatja közvetlenül egy adott csomópont, ami hasznos a mesh topológiájának megértéséhez. A **Szomszéd-információ** sor akkor jelenik meg, amikor az adott csomópont szomszédlistája eljutott az alkalmazáshoz, vagy amikor a modul be van kapcsolva a csatlakoztatott csomópontodon. Naplója jelentésenként ábrázolja a szomszédok számát és az átlagos SNR-t, és felsorolja minden jelentést, valamint minden olyan kérést, amelyre nem érkezett válasz. A modul bekapcsolásáról lásd a [Helyi mesh-felderítés](discovery#szomszéd-információ) oldalt.

## Gazdagép-mérések

A Raspberry Pi-hez hasonló Linux-gépen MT_SW-t futtató csomópontok a gép saját állapotát jelentik: szabad memória, szabad lemezterület, az egy, öt és tizenöt perces terhelési átlagok, valamint a gép üzemideje. A terhelési sáv 1,00-s terhelésnél telik meg. Az **Gépmutatók** sor mindig szerepel a listában; grafikon gombja akkor jelenik meg, amint a csomópont jelentette őket.

## PAX-mérések

A PAX-számláló modult futtató csomópont jelenti, hány Wi-Fi- és Bluetooth-eszközt látott a közelben, tömegnagyság-becslésként, és a két számot a főösszeggel együtt ábrázolja. A **PAX-mérések** sor mindig szerepel; diagram-gombja akkor jelenik meg, amikor a csomópont jelentette ezeket. A számok eszközökre vonatkoznak, nem emberekre.

## Kapcsolódó témák

- [Csomópontok](nodes) — csomóponti lista, szűrés és rendezés
- [Telemetria és érzékelők](telemetry-and-sensors) — támogatott érzékelők és beállítás
- [Jelerősségmérő](signal-meter) — hogyan számolódik a jelminőség az SNR-ből és az RSSI-ből
- [Helyi mesh-felderítés](discovery) — a traceroute részletei és a szomszéd-információ
- [Mértékegységek és nyelvi beállítások](units-and-locale) — hőmérséklet, távolság és sebesség megjelenítési formátumai
