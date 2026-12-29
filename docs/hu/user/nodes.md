---
title: Csomópontok
parent: Felhasználói útmutató
nav_order: 4
last_updated: 2026-12-22
description: Browse, filter, and sort mesh nodes — view details, signal quality, roles, and quick actions.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Csomópontok

A Csomópontok képernyő felsorolja a meshen látható összes csomópontot.

## Csomópontlista

A csomópontlista minden csomópontot megmutat, amelyet a csomópontod hallott, többek között:
- **Csomópont neve** — a csomópont hosszú neve, vagy az a név, amelyet te adtál neki (lásd: [Megjelenített nevek](#megjelenített-nevek))
- **Rövid név** — 4 karakteres azonosító
- **Jelminőség** — SNR, RSSI és egy minőségi szó, csak azoknál a csomópontoknál, amelyeket a csomópontod közvetlenül hallott. A Teljes elrendezésben az átjátszón keresztül elért csomópont helyette az ugrásszámát mutatja; a csak MQTT-n hallott csomópont egyiket sem
- **Utoljára hallva** — az utolsó kommunikáció óta eltelt idő
- **Távolság** — becsült távolság (ha a pozíciók meg vannak osztva)
- **Magasság** — a csomópont utolsó pozíciójából származó magasság, csak akkor látszik, ha az a pozíció tartalmazza
- **Akkumulátor** — a távoli csomópont töltöttségi szintje (ha a telemetria be van kapcsolva)

### A lista tartalmának kiválasztása

A listának két sűrűsége van, a **Beállítások → Csomópont-elrendezés** menüben. A **Teljes** mindent megmutat, amit a csomópont jelentett, a nem jelentett mezőket elrejti. A **Tömör** több csomópontot fér ki a képernyőre, és a mezőket te választod ki: **Teljesítmény**, **Utoljára hallva időpontja**, **Utoljára hallva (relatív)**, **Távolság és irány**, **Ugrásszám**, **Jel (csak közvetlen)**, **Csatorna**, valamint **Eszköz és szerep**. A **Környezeti mérések** kapcsoló mindkét sűrűségnél működik. A kapcsolók fölötti előnézet megmutatja a hatást, mielőtt kilépsz a képernyőről.

### Extra adatok a csomópont alatt

A minden csomópont alatti extra sor három részből áll, ezeket a **Beállítások → Csomópont-elrendezés** menüben kapcsolhatod be:

- **Környezeti mérések** — feszültség és áram az érzékelőtől (a környezeti vagy teljesítmény-telemetriacsomagból; az akkumulátor százaléka melletti feszültség nem ismétlődik) a sor tetején, alatta pedig az összes időjárás-érzékelő (hőmérséklet, páratartalom, légnyomás, szél, eső, fény, UV és mások). Annyi sort foglal, amennyi kell.
- **Extra statisztika → Éter** — rövid címkékkel (ezek nélkül, ha az „Csak ikonok” be van kapcsolva). Az ugrásszámmal rendelkező csomópont ezeket csak ikonként mutatja, az „Ugrások” sor jobb oldaláról, külön sor nélkül: a csatornakihasználtságot és a levegőidőt (más csomópontoknál; a tiéd már feljebb megjelenik), valamint a zajszintet (LNA-korrekcióval, ha be van állítva).
- **Extra statisztika → Csomagok** — külön sor a jobb szélen: TX, RX, B (hibás), D (duplikált) és Tov. (továbbított).
- **Extra statisztika → Hardver** — külön sor a jobb szélen: CPU, használt memória (RAM), flash és PSRAM, valamint a csomópont Wi-Fi-jelerőssége.

Mindhárom statisztikai beállítás alapból be van kapcsolva. Csak a csomópont csomagjaiból származó legfrissebb adat látszik, előzmények és élő mérések nélkül; ha az utolsó csomag nem tartalmazott értéket, azt egy korábbiból veszik. A csomópont által nem küldött mezők el vannak rejtve.

Megjelenítés: **Oldalak** (egyszerre egy oldal; az oldalak maguktól váltanak, balra vagy jobbra húzva kézzel is lapozhatsz, és ilyenkor az automatikus váltás egy pillanatra szünetel) vagy **Mind egyszerre**. A **Csak ikonok (címkék nélkül)** kapcsoló az elrendezéstől függetlenül működik és a csomókártyáról is eltávolítja az ugrások és a csatorna címkéit (a teljes elrendezésben); mellette lévő (i) gomb magyarázza az ikonokat. Az előnézet a beállításokban egyszerre mutatja az összes kapcsoló hatását.

### Csomópont-állapotjelzők

| Jelző | Jelentés |
|-------|---------|
| Zöld utolsó hallás időpontja | A csomópont az elmúlt 2 órában hallatszott |
| Egyszerű utolsó hallás időpontja | A csomópont több mint 2 órája nem hallatszott |
| Narancs utolsó hallás időpontja, áthúzott jelikonnal | Azóta nem hallatszott, hogy az eszközöd LoRa-beállításai megváltoztak, így innen nem érhető el |
| Áthúzott név | Olyan csomópont, amelyet figyelmen kívül hagytál |
| ⭐ Kedvenc | Olyan csomópont, amelyet kedvencnek jelöltél. |

Nincs külön „távol” szint, de a narancs, elérhetetlen állapot megelőzi a zöldet: egy csomópont lehet online, és mégis elérhetetlen a jelenlegi beállításaiddal. A csak MQTT-n ismert csomópontok soha nem jelennek meg elérhetetlenként. A narancs állapothoz a csomópontodon 2.8.1-es vagy újabb firmware kell, ez az első kiadás, amely jelenti, mely csomópontokat hallotta a jelenlegi LoRa-beállításán.

### Akkumulátor-színek a listán

A csomópontlista akkumulátor-szintje színezett, hogy egy pillantással lásd az energiahelyzetet. A színek ugyanazok, mint az alkalmazás többi részén:

| Szín | Töltöttségi szint | Jelentés |
|-------|---------------|---------|
| Arany | 50% felett (és külső áram) | Jó |
| Piros | 20% és 49% között | Elfogadható: ideje gondolni a töltésre |
| Lila | 20% alatt | Alacsony: a csomópont hamarosan kieshet a hálózatból |

A külső áramforrásról (adapter, napelem) működő csomópont teljesen feltöltöttnek látszik.

### Hálózati állapot és színek

A **Hálózati állapot** képernyő egyszerre mutatja, hogy minden csomópont hogy van. Tetején egy gyűrű mutatja a jó állapotú csomópontok arányát, az egyes állapotokban lévő csomópontok számát, valamint azt, hány van online. Minden fül (Teljesítmény, Jel, Éter, Környezet, Erőforrások, Forgalom, Szomszédok) ikonja a fülön lévő legrosszabb csomópont színét viseli.

| Szín | Jelentés |
|-------|---------|
| Arany | Jó |
| Piros | Elfogadható |
| Lila | Gyenge |
| Fehér (világos témán fekete) | Nagyon gyenge |
| Szürke | Nincs adat az ítélethez |

Határértékek fülenként:

- **Teljesítmény**: jó: 50% vagy több, vagy külső áram; elfogadható: 20–49%; gyenge: 5–19%; nagyon gyenge: 5% alatt.
- **Jel**: a csomó színe a zajszintjét (noise floor) követi, az LNA-korrekció után, ha be van állítva: jó -100 dBm alatt; elfogadható -100 és -90 dBm között; gyenge -90 és -80 dBm között; nagyon gyenge -80 dBm felett. A listán látható nagy szám éppen ez a zajszint. Az SNR (a diagramokon, az összegzésben és a jelentésben) a csomólistán látottak szerint értékelődik, a rádió presetje és beállításai szerint, lásd: [Hogyan működik az MT_SW jelerősség-mérője](signal-meter).
- **Éter** (csatornakihasználtság): jó: 15% alatt; elfogadható: 15–25%; gyenge: 25–40%; nagyon gyenge: 40% és több.
- **Szomszédok**: jó: 3 vagy több; elfogadható: 2; gyenge: 1; nagyon gyenge: 0.
- **Környezet, Erőforrások, Forgalom**: nincs színes ítélet; a kártya azt mutatja, hány csomópont küld adatot.

A **Csak a problémások** gomb csak a gyengének vagy nagyon gyengének ítélt csomópontokat tartja meg. A felső sáv (i) gombja a kiválasztott fülhöz emlékeztet ezekre a színekre és határértékekre.

Egy csomópontra koppintva megnyílnak a részletei. Ott ugyanazokat az adatokat négyféleképpen láthatod: **Vonal** (színes zónákkal), **Mérőóra**, **Oszlopok** és **Hőtérkép**, az akkumulátornál, az SNR-nél és a csatornakihasználtságnál pedig még egy **Idő az egyes állapotokban** sávot. A felső sáv **Összefoglaló** ikonja megnyitja a teljes hálózati összefoglalót grafikonokkal; megoszthatod, vagy PDF, HTML-oldal, Markdown, szöveg vagy CSV formában mentheted.

### Csomópont-szerepek

A csomópontokat különböző szerepekre állíthatod, ezek befolyásolják a mesh-viselkedésüket:

| Szerep | Leírás |
|------|-------------|
| Client | Szokásos végfelhasználói csomópont |
| Client Base | A kedvencnek jelölt csomópontok forgalmát Router Late prioritással kezeli; minden más forgalmat Client-ként |
| Client Mute | Fogad, de nem továbbít |
| Client Hidden | Mint a Client Mute, plusz elrejti a csomóponttáblából |
| Router | Előnyben részesíti az üzenetek továbbítását; ébren marad az átjátszáshoz |
| Router Late | Infrastruktúra-csomópont, amely csak az összes többi mód után sugároz újra egyszer (kiegészítő lefedettséget ad) |
| ~~Router Client~~ | ⚠️ **Elavult** (a 2.3.15-ös firmware-ben eltávolították) — már nem választható; használd helyette a Routert vagy a Clientet |
| ~~Repeater~~ | ⚠️ **Elavult** (a 2.7.11-es firmware-ben eltávolították) — már nem választható; használd helyette a Routert |
| Tracker | Rendszeres időközönkénti pozícióküldésre optimalizálva |
| Sensor | Telemetria küldésére optimalizálva |
| TAK | Együttműködik a TAK-rendszerekkel (CoT-t küld és fogad) |
| TAK Tracker | Csak TAK-pozícióküldés |
| Lost and Found | Rendszeres időközönként elküldi a pozícióját az alapcsatornára szöveges üzenetként, hogy segítsen egy elveszett csomópont megtalálásában |

### Szerep kiválasztása

A legtöbb felhasználó maradjon az alapértelmezett **Client** szerepnél. Válassz másikat, ha:

- **Router** — rögzített, magas helyen, megbízható árammal van a csomópontod (tető, dombtető). A routerek folyamatosan ébren maradnak, hogy másoknak üzeneteket továbbítsanak, és elengedhetetlenek a mesh lefedettségének bővítéséhez. Ne használj Routert akkumulátoros, kézi csomóponton.
- **Router Late** — olyan infrastruktúra-csomópont, amely mindig egyszer újrasugároz csomagokat, de csak az összes többi útválasztási mód után. Kiegészítő lefedettséget ad a helyi csoportoknak anélkül, hogy a fő routerekkel versengene.
- **Client Base** — a kedvenc csomópontjaiddal be- és kimenő forgalmat Router Late prioritással kezeli (így ezek az üzenetek extra átjátszási lefedettséget kapnak), minden mást normál Clientként kezel.
- **Client Mute** — szeretnéd fogadni a mesh-forgalmat, de nem szeretnél részt venni az átjátszásban. Hasznos csak figyelő csomópontoknál, vagy sűrű területen a torlódás csökkentésére.
- **Tracker** — felügyelet nélküli csomópont, amelynek egyetlen célja a GPS-pozíciójának sugárzása (például jármű, háziállat vagy eszköz). A sugárzások között alszik, hogy kímélje az akkumulátort.
- **Sensor** — felügyelet nélküli csomópont, amely környezeti telemetriát (hőmérséklet, páratartalom, levegőminőség) jelent. Energiaprofilja hasonló a Trackeréhez.
- **TAK / TAK Tracker** — csak akkor kell, ha ATAK/WinTAK rendszerekkel működsz együtt. Részletekért lásd: [TAK-integráció](tak).

> 💡 **Tipp:** A mesh akkor működik a legjobban, ha a csomópontok többsége **Client** vagy **Router**. Túl sok Client Mute csökkenti a mesh ellenálló képességét; túl sok Router sűrű területen torlódást okozhat. Általános szabály: 5–10 Client-enként egy Router a környéken.

### Biztonsági jelzések

Minden csomópont egy biztonsági ikont visel a neve mellett a csomóponttáblában. Koppints rá, hogy elolvasd, mit jelent, a párbeszédablakban pedig a **Minden jelentés megmutatása** gombbal teljes jelmagyarázatot kapsz. A részletek képernyő ugyanezt az állapotot szavakkal mutatja, egy **Biztonság** sorként, amely ugyanazt a párbeszédablakot nyitja meg.

| Ikon | Jelentés | Megjelenik |
|------|-----------|-----------|
| Személy pajzzsal és pipával (zöld) | **Ellenőrzött kapcsolat** — a csomópont kulcsát személyesen ellenőrizted kapcsolat-QR-kódok cseréjével, így a személyazonossága megerősített. A listán ez a legerősebb bizalmi szint. A saját csatlakoztatott csomópontod is ezt viseli | Bármely firmware-verzió |
| Csomópontok ikonja pajzzsal és pipával (zöld) | **Aláírt csomópont** — ez a csomópont az identitáskulcsával írja alá a sugárzásait, így a személyazonossága idővel következetes, de te személyesen nem ellenőrizted. A 2.8-as firmware-en az ikon már csak a verzió alapján megjelenik, mielőtt bármilyen aláírt sugárzást hallottál volna | 2.8-as vagy újabb firmware, és minden olyan csomópont, amelynek aláírt sugárzását a csomópontod ellenőrizte |
| 🔒 Zárt lakat (zöld) | **Nyilvános kulcsú titkosítás**: nyilvános kulcs van eltárolva, és egyezik, így az ennek a csomópontnak küldött közvetlen üzenetek titkosítottak, hacsak a saját csomópontod nincs engedélyhez kötve | 2.8 előtti firmware, vagy nincs megadott verzió |
| 🔓 Nyitott lakat (sárga) | **Nincs nyilvános kulcs**: ehhez a csomóponthoz nem érkezett nyilvános kulcs, ezért nem lehet közvetlen üzenetet küldeni neki, hacsak a saját csomópontod nincs engedélyhez kötve. Egyet a csomópont részletei oldalon a **Felhasználói információ kérése** gombbal kérhetsz | 2.8 előtti firmware, vagy nincs megadott verzió |
| Áthúzott kulcs (piros) | **A nyilvános kulcs nem egyezik** — egy eltárolt kulcs után másik kulcs érkezett ehhez a csomóponthoz. Vizsgáld meg, mielőtt megbízol benne | Bármely firmware-verzió |

Minden 2.8-as vagy újabb firmware-es csomópont aláírja a sugárzásait, így ezen a firmware-en az aláírt állapot az alap, és a lakatok nem látszanak.

A közvetlen üzenetek nyilvános kulcsú titkosítást használnak, ezért a csomópontodnak szüksége van a másik csomópont nyilvános kulcsára, mielőtt küldhet egyet. Inkább megtagadja a küldést, mintsem csatornatitkosításra váltana. Az engedéllyel rendelkező (Ham) csomópontnak nincs szüksége kulcsra: soha nem titkosít, ezért közvetlen üzenetei titkosítatlanul mennek ki, és csak engedéllyel rendelkező csomópont fogadja el őket. A kulcsok a csomópont-információban érkeznek, ezért a nyitott lakat általában magától megszűnik, amint erről a csomópontról rendesen hallasz.

Az eltérés soha nem cseréli le a már birtokolt kulcsot. Az alkalmazás megtartja az első rögzített kulcsot, és elutasítja az újat, ahogy a firmware is teszi, így egy eltévedt vagy rosszindulatú csomópont-információ nem törheti meg csendben a titkosított üzenetküldést egy partnerrel. A csomópont részletei oldala mindkét kulcsot mutatja, **Tárolt nyilvános kulcs** és **Új nyilvános kulcs** néven; bármelyiken koppints és tartsd lenyomva a másoláshoz.

A 2.8-as firmware-en a csomópontszám a nyilvános kulcsból származik, de egy kiválasztott számot adó kulcsot könnyű előállítani, ezért az egyező szám semmit nem bizonyít. Ha mindkét kulcs ugyanazt a csomópontszámot adja, a figyelmeztetés ezt kimondja.

Mindkét kulcsot ellenőrizd a tulajdonossal, mielőtt bármelyikben megbíznál. Csak akkor, ha a tulajdonos megerősíti az új kulcsot (például egy 2.8 előtti firmware-es csomópont visszaállítása után), koppints és tartsd lenyomva a csomópontot, miközben csatlakozol az eszközödhöz, válaszd az **Eltávolítás** lehetőséget, és hagyd, hogy a két csomópont újra kicserélje a kulcsait. Ha ennél korábban törlöd, a csomópontod bármelyik kulcsban megbízik, amelyet először hall, és ez nem biztos, hogy a tulajdonosé.

## Gyors műveletek

A csomóponttáblából a következőket teheted:
- **Koppints** egy csomópontra, hogy megnézd a részletek oldalát
- **Koppints és tartsd lenyomva** a gyors műveletekhez:
  - **Üzenet**, közvetlen üzenet megnyitásához
  - **Megjelenített név beállítása**, hogy helyi [nevet](#megjelenített-nevek) adj a csomópontnak
  - **Hozzáadás a kedvencekhez** vagy **Eltávolítás a kedvencekből**
  - **Értesítések némítása** vagy **Némítás feloldása**, csak akkor látszik, ha a saját csomópontod 2.7.18-as vagy újabb firmware-t jelentett
  - **Útvonal követése**, amely így olvasható: **Útvonal követése ennyi után: N s**, és minden útvonalkérés után 10 másodpercig nem használható
  - **Iránytű megnyitása**, pozícióval rendelkező csomópontnál
  - **Mesh-nézet megnyitása**, pozícióval rendelkező csomópontnál, olyan telefonon, amely támogatja az [AR mesh-nézetet](map-and-waypoints#ar-mesh-nézet)
  - **Figyelmen kívül hagyás** vagy **Eltávolítás a figyelmen kívül hagyottak közül**
  - **Eltávolítás**

Míg egy csomópont figyelmen kívül van hagyva, a kedvenc, üzenet, útvonalkövetés és eltávolítás műveletei nem használhatók.

Ha ehelyett a **saját csomópontodon** koppintasz és tartod lenyomva, saját menüt kapsz, csak ezekkel a műveletekkel; mindegyik csak akkor látszik, ha a csomópont csatlakozva van:

- **Állapot frissítése** megnyitja a Felhasználói beállítások képernyőt, a kurzor már az Állapotüzenet mezőben van. Ehhez 2.7.20-as vagy újabb firmware kell, benne az Állapotüzenet modullal. A mezőről lásd: [Beállítások — Eszköz és felhasználó](settings-radio-user).
- **Név szerkesztése** megnyitja a [Beállítások — Eszköz és felhasználó](settings-radio-user) képernyőt, ahol megváltoztathatod azt a nevet, amelyet a csomópontod mindenkinek sugároz.
- **Kapcsolat megosztása** megnyitja a [kapcsolat-párbeszédablakot](#kapcsolat-megosztása), 2.6.8-as vagy újabb firmware-en.

## Kapcsolat megosztása

A csomópont részletei képernyőjén koppints a **Kapcsolat megosztása** gombra, hogy hivatkozást és QR-kódot kapj ahhoz a csomóponthoz. Ugyanebből a párbeszédablakból a **Hivatkozás megosztása** megnyitja az Android megosztó lapot, a QR-kód képként csatolva, így a címzett egy másik képernyőről be tudja olvasni (asztali gépen a **QR-kód mentése** PNG-ként menti a kódot); a **Írás NFC-címkére** egy írható NFC-címkére menti; a **Másolás** pedig a vágólapra teszi. Amíg ez a párbeszédablak nyitva van és előtted van, a telefon ugyanezt a hivatkozást bármely NFC-olvasónak is felajánlja, így valaki úgy is átveheti a kapcsolatot, hogy a telefonját a tiédhez érinti, címke nélkül.

A saját kapcsolatodat így megosztva személyesen ellenőrzöttnek jelölöd, így aki importálja, a **Ellenőrzött kapcsolat** ikont látja, nem az aláírtat. Más kapcsolatának továbbadásakor csak azt adod tovább, amit az alkalmazásod már tudott róla.

### Névkártya nyomtatása

Bluetooth-os Android telefonon ugyanebben a párbeszédablakban a **Címke nyomtatása** a kapcsolatot névkártyaként nyomtatja ki egy 12 mm-es vágott címkékkel töltött Niimbot D110 címkenyomtatón, vagy egy 50 mm széles vágott címkékkel töltött Niimbot B1-en. A kártya tartalmazza a kapcsolat QR-kódját, a rövid és hosszú nevét, valamint a csomópontazonosítóját. D110-en az egyetlen emotikonból álló rövid név tűként a jobb oldalon ül, a hosszú név pedig a nagy sor lesz.

A nyomtatási lap azt mutatja, hogyan fog kinyomtatódni a címke. Válaszd ki a **Címke hossza** értéket a tekercshez: D110-en 30 mm vagy 40 mm (a 40 mm címke fejléc-sávot ad hozzá), B1-en 30 mm, 50 mm kerek vagy 80 mm. A B1 a fejléc-sávval a teteje mentén nyomtat kártyát, a nevek és a csomópontazonosító balra, a QR-kód jobbra kerül; az 80 mm-es kártya ugyanez, csak nagyobb. A kerek címkén a sáv a teteje mentén fut, a rövid név a QR-kód fölött, a hosszú név és a csomópontazonosító alatta. A lap a D110-re rendezi el a címkét, amíg nincs csatlakoztatva B1, utána pedig az utoljára használt nyomtatóra. Kapcsold be a nyomtatót, zárd be a Niimbot alkalmazást, ha nyitva van, és koppints a nyomtatóra, amikor megjelenik a **Nyomtató** alatt, majd koppints a **Nyomtatás** gombra. Az alkalmazás megjegyzi a hosszt és a nyomtatót, és legközelebb, amikor a nyomtató be van kapcsolva és a lap nyitva van, újra csatlakozik hozzá. A nyomtatónak saját Bluetooth-kapcsolata van, így a csomópontod kapcsolata megmarad.

A hosszú név, amely túl sűrűvé tenné a QR-kódot az olvasáshoz, csak a kódon belül rövidül, a címkén nem. A címkére nem férő nevet három ponttal vágja le (…). Ha a nyomtató leáll, a lap megmondja az okát, például nyitott fedél vagy elfogyott címke.

Más kapcsolatának hozzáadásához használd a csomóponttábla importáló gombját, és válaszd a **Megosztott kapcsolat QR-kódjának beolvasása**, **Megosztott kapcsolat beolvasása NFC-n** vagy **Megosztott kapcsolat URL-jének megadása** lehetőséget. Az alkalmazás a **Megosztott kapcsolat importálása?** kérdéssel kéri a megerősítést, és figyelmeztet, ha a kapcsolat már nálad van.

## Megjelenített nevek

Bármelyik csomópontnak adhatsz helyi megjelenített nevet, amely a hosszú nevét felváltja a csomóponttáblában, a csomópont részleteiben, az üzenetekben, az értesítésekben, a térképeken és a csomópont-követő widgetben. Hosszú nyomással a csomópont menüjéből (**Megjelenített név beállítása**) vagy a csomópont részleteiben lévő **Megjelenített név** kártyáról állíthatod be. Üres név mentése törli. A nevek legfeljebb 36 bájt UTF-8 kódolásúak, ugyanaz a korlát, mint az Apple alkalmazásban.

Az avatár mindig a csomópont sugárzott rövid nevét mutatja. Amíg megjelenített név van beállítva, a csomópont részletei a sugárzott hosszú nevet mutatják a név alatti **Hosszú név** sorban, így a valódi név olvasható marad.

A megjelenített nevek csak ezen az eszközön tárolódnak. Soha nem küldik el a meshen, és nem adják át más alkalmazásnak, így a QR-kódok, a kapcsolatmegosztás, a pozíció megnyitása térképalkalmazásban, valamint az üzenet-, csomópontadatbázis- és GPX-exportok mind a csomópont valódi nevét használják. Az alkalmazás-biztonsági mentések tartalmazzák a megjelenített neveket, a jegyzetekhez hasonlóan. Csomópont eltávolításakor a megjelenített neve is törlődik.

A saját csomópontodnak is lehet megjelenített neve, a saját **Megjelenített név** kártyáján. A saját csomópontod hosszú nyomás menüjének **Név szerkesztése** eleme mást csinál: azt a nevet változtatja meg, amelyet a csomópontod mindenkinek sugároz.

## Szűrés és rendezés

### Szöveges keresés

Írj a **Szűrő** mezőbe, hogy hosszú név, rövid név, csomópontazonosító (hexadecimálisan vagy decimálisan) vagy állapotüzenet szerint szűrd a csomópontokat. A lista írás közben frissül, a mező feletti sor pedig megszámolja az online, a megjelenített és az összes csomópontot.

### Szűrőkapcsolók

A keresőmező végén lévő rendezés gomb menüt nyit: a **Rendezés** alatt a rendezési lehetőségekkel, a **Szűrés** alatt pedig ezekkel a kapcsolókkal.

| Szűrő | Leírás |
|--------|-------------|
| **Offline csomópontok elrejtése** | Csak az elmúlt 2 órában hallott csomópontokat mutatja |
| **Csak közvetlen csomópontok** | Csak azokat a csomópontokat mutatja, amelyeket a csomópontod közvetlenül, LoRán hallott, átjátszó nélkül. Az MQTT-n hallottak kimaradnak |
| **Ismeretlenek is** | Azokat a csomópontokat mutatja, amelyek még nem küldtek felhasználói információt. **Alapból be van kapcsolva**, így az információ megérkezése előtt hallott csomópont látszik maradni; ezek hiányosságot jelző jelvényt viselnek, és nem lehet nekik közvetlen üzenetet küldeni, amíg felhasználói információjuk nem hoz nyilvános kulcsot, hacsak a saját csomópontod nincs engedélyhez kötve; ekkor csak az engedéllyel rendelkező csomópont fogadja el az üzenetet |
| **Infrastruktúra kizárása** | Elrejti az infrastruktúra-szerepű csomópontokat (Router, Router Late, Client Base és a régi Repeater csomópontok), valamint minden olyan csomópontot, amelynek nem lehet üzenetet küldeni, bármilyen szerepe is van |
| **MQTT kizárása** | Elrejti azokat a csomópontokat, amelyeket csak az MQTT internet-hídon keresztül hallottak |
| **Nem hallott csomópontok elrejtése** | Elrejti azokat a csomópontokat, amelyeket a saját csomópontod azóta nem hallott, hogy LoRa-beállításai megváltoztak. Alapból ki van kapcsolva, és csak 2.8.1-es vagy újabb firmware-en tesz valamit |
| **Csak aláírt** | Csak azokat a csomópontokat mutatja, amelyek aláírt sugárzásait a csomópontod ténylegesen hallotta és ellenőrizte. Szigorúbb az ikonnál: a 2.8-as csomópont a firmware-verziója alapján aláírtnak látszik, mielőtt bármilyen aláírt sugárzás megérkezne, a régebbi firmware-en személyesen ellenőrzött kapcsolat pedig egyáltalán nem aláírt |
| **Csak titkosítható** | Olyan csomópontokat mutat, amelyekhez van megfelelő nyilvános kulcs tárolva, azaz a titkosított közvetlen üzenethez szükséges kulcs. A kulcs-eltérésű csomópont kimarad |
| **Csak a figyelmen kívül hagyott csomópontok** | A listát a figyelmen kívül hagyott csomópontjaiddal helyettesíti. Ez alatt minden más csomópont rejtve van, és egy szalag jelenik meg a lista tetején, amellyel visszatérhetsz |

### Csomópontok, amelyeket a jelenlegi beállításaid mellett nem hallottál

Ha a csomópontod LoRa-beállításai megváltoznak — másik előbeállítás, régió vagy frekvenciahely —, a régi beállítások mellett hallott csomópontok a listában maradnak, de már nem érhetők el. A 2.8.1-es vagy újabb firmware-en az alkalmazás narancs utolsó-hallás idővel és áthúzott jelikonnal jelöli meg őket, és egy szalagot mutat a lista tetején: **N csomópont nem hallatszott a jelenlegi LoRa-beállításaid mellett**. A szám nem számolja a kedvenceidet, a saját csomópontodat és a csak MQTT-n hallott csomópontokat.

A szalag két műveletet kínál:

- **Megtartás** elrejti a szalagot, és minden csomópont a helyén marad. Az alkalmazás minden ilyen csomópontnál megjegyzi a döntést, így a szalag csak azokért a csomópontokért tér vissza, amelyeket nem tartottál meg. Egy megtartott csomópont, amelyet a csomópontod újra hall, elfelejtődik, és egy későbbi beállítás-változáskor újra beleszámít.
- **Eltávolítás** megerősítést kér, majd törli a szalag által számolt összes csomópontot.

Az **Eltávolítás** tömeges törlés, visszavonni nem lehet, ezért használd a **Megtartás** lehetőséget, ha valószínű, hogy visszaváltasz a régi beállításokra. Az eltávolított csomópontok újra megjelennek, ha a csomópontod újra hallja őket.

A **Nem hallott csomópontok elrejtése** szűrő ugyanezt a rejtést végzi, törlés nélkül.

### Rendezési lehetőségek

| Rendezés | Leírás |
|------|-------------|
| **Utoljára hallva** | A legutóbb hallott csomópontok elöl |
| **A–Z** | Hosszú név szerint rendezve |
| **Távolság** | A legközelebbi csomópontok elöl (pozíciómegosztás szükséges) |
| **Ugrások száma** | A legkevesebb átjátszási ugrás elöl |
| **Csatorna** | Csatornaindex szerint csoportosítva |
| **MQTT-n keresztül** | MQTT szerint vagy csomópont által hallottként csoportosítva |
| **Kedvencen keresztül** (alapértelmezett) | Először a kedvencek, utána a többi |

## Csomópontok ugrásonként

A csomóponttábla fejlécében lévő ugrás-hisztogram ikonra koppintva megnyílik a **Csomópontok ugrásonként** nézet, egy oszlopdiagram arról, hány csomópont van az egyes ugrástávolságokon (0 = közvetlen, 1 = egy átjátszóval, és így tovább). A diagramot szűrheted az utoljára hallott időablakra — **Összes**, **1 óra**, **8 óra** vagy **24 óra** —, hogy összehasonlítsd az utolsó órát egy hosszabb időszakkal, és lásd, mennyire zsúfolt és széttagolt a helyi meshed.

## Csomópont részletei

Csomópontra koppintva megnyílik a részletes nézet. A mérőszámokról és a telemetriáról teljes leírást a [Csomópont-mérőszámok](node-metrics) oldalon találsz.

A jelminőséget a modem-előbeállításodhoz képest értékeli. Ugyanaz az SNR jó lehet egy nagy hatótávú előbeállításon, és gyenge egy gyorsabbon. A traceroute és a szomszédinformáció SNR-színei is ezt az előbeállítást használják. Az RSSI-szöveg saját erősség-színekkel rendelkezik; csak akkor befolyásolja a minőségi besorolást, ha zajszint-érték is rendelkezésre áll.

A Részletek kártya tartalmazza a csomópont rövid nevét, szerepét, állapotüzenetét, azonosítóit, az utoljára hallott idejét, ugrásszámát, üzemidejét, SNR-jét és RSSI-jét, azt az átvitelt, amelyen utoljára hallották, a **Biztonság** állapotát és nyilvános kulcsát:

![Csomópont-részletek szakasz](../../assets/screenshots/nodes_detail_section.png)

Beágyazott állapotjelzők mutatják a fontos mérőszámokat egy pillantásra:

| Jelző | Képernyőkép |
|-----------|------------|
| Jelminőség | ![Jel](../../assets/screenshots/nodes_signal_info.png) |
| Akkumulátor-szint | ![Akkumulátor](../../assets/screenshots/nodes_battery_info.png) |
| Ugrásszám | ![Ugrások](../../assets/screenshots/nodes_hops_info.png) |
| Utoljára hallva | ![Utoljára hallva](../../assets/screenshots/nodes_last_heard.png) |
| Távolság | ![Távolság](../../assets/screenshots/nodes_distance_info.png) |

### Hardver támogatási állapota

Ha a csomópont hardverét felismerik, a részletek nézet megnevezi az eszközt, és megjelöli a támogatási állapotát. Ezt az eredeti projekt eszközregiszteréből veszi, nem az alkalmazásból:

| Jelölés | Jelentés |
| --- | --- |
| Rozetta (zöld) | **Támogatott** — az eredeti projekt aktívan támogatott hardvere |
| Kulcs (égkék) | **Független készítő hardvere** — független készítő építette és tesztelte; saját fokozatként szerepel, akkor is, ha a projekt még nem emelte elő |
| Nem ellenőrzött (piros) | **Közösség által támogatott** — olyan hardver, amelyet a projekt nem támogat aktívan, beleértve a régi kártyákat is |

A címke mindig a jelölés mellett áll, így az állapotot soha nem csak a szín közvetíti.

### 3D-s eszközmodell

Ha a webes flasher rendelkezik a csomópont hardverének 3D-s modelljével, a részletek képernyőn az eszköz képén 3D-jelvény jelenik meg. Koppints rá, és a modell teljes képernyőn nyílik meg, ahol húzással forgatható. A Google Play-s verziókon a **Megnézés a saját terünkben** ARCore segítségével valós felületre, valós méretben helyezi el a modellt; Android 10-es és újabb rendszeren a rögzítő gomb a nézetet a Képek/MT_SW mappába menti. A FOSS- és asztali verziók a modellt AR-nézet nélkül mutatják.

A modell a böngészőben, valamint iPhone-on és iPaden is forgatható, szintén AR-nézet nélkül.

A banán gomb (**Banán méretarányhoz**) valós méretű banánt állít az eszköz mellé, a modellnézegetőben és az AR-nézetben. A banán 185 mm (7,3 hüvelyk) magas, így megmutatja, mekkora az eszköz. Minden alkalommal kikapcsolva indul, amikor megnyitod a modellt.

### Eszközlinkek („Ilyet szeretnék”)

Ha a csomópont hardverét felismerik, a részletek nézet egy összecsukható **„Ilyet szeretnék”** szakaszt mutat, amely arra az oldalra mutató linkeket tartalmazza, ahol megvásárolhatod az eszközt vagy többet megtudhatsz róla: a gyártó termékoldalát, a termékváltozatokat és a regionális piactéri hirdetéseket (például AliExpress, Amazon és támogatott kiskereskedők), az országodra szűrve. Minden link az `msh.to` átirányító szolgáltatáson keresztül nyílik meg. Az egyező linkkel nem rendelkező eszközöknél a szakasz nem jelenik meg.

Az összes link böngészhető teljes könyvtára a **Beállítások → Eszközlinkek** menüpontban is elérhető. Az elem el van rejtve, amíg távoli csomópont beállításai vannak megnyitva.

Ezek közül néhány társult (affiliate) link. Mindkét helyen fent megmondják: a termékhivatkozások lehetnek társult linkek, és a vásárlások jutalékot hozhatnak a Meshtastic projektnek.

### Távoli shell

Az **Adminisztráció** kártyán lévő **Terminál megnyitása** gomb a mesh-en keresztül átvitt shellt nyit meg egy `meshtasticd` 2.8.2-es vagy újabb verziót futtató Linux csomóponton. A csomópont csak olyan csomóponttól fogadja el, amelynek nyilvános kulcsa szerepel a **Biztonság → Admin kulcs** listáján — ugyanazon a listán, amelyet a távoli adminisztráció is használ. A shell alapból ki van kapcsolva, amíg a csomópont üzemeltetője be nem kapcsolja a `config.yaml` fájljában a `Security` alatt lévő `DMShell: true` beállítással. Ha még nincs admin-munkamenet, az alkalmazás előbb elindítja azt, a kártya címe pedig megmutatja, hogy aktív-e. A sor bármelyik `meshtasticd` csomóponton megjelenhet, mielőtt az alkalmazás ismeri a firmware-verzióját; a régebbi csomópont megnyitáskor elutasítja a shellt. A terminál az egész ablakot elfoglalja. Ha a csomópont sosem válaszol, a képernyő egy perc után megmondja; a kikapcsolt shellű csomópont semmire sem válaszol.

A mesh másodpercenként néhány száz bájtot visz, és a terminált ehhez igazították:

- Miután a csomópont visszaírta egy sor első karakterét, amit beírsz, az **aláhúzva** jelenik meg a kurzornál, amíg a csomópont vissza nem írja. Olyan promptnál, amely nem visszhangoz, például jelszónál, semmi sem látszik abból, amit beírsz; soros módban a parancsmező elrejti a szöveget, és kihagyja az előzményekből.
- Az alcím a mért oda-vissza időt mutatja. Ha a csomópont nem válaszol, a terminál tetején egy sor megmondja, mennyi ideje hallották utoljára.
- A két sor extra billentyű: **ESC**, **TAB**, nyilak, **HOME**, **END**, **PGUP** és **PGDN**. A **CTRL** és az **ALT** ragadós: egyszer koppintva a következő billentyűre hat, kétszer rögzül, harmadszor feloldódik. A **CTRL**, majd **c** megszakítja a futó parancsot. A hardveres billentyűzet Ctrl és Alt gombja a szokásos módon működik.
- A **Soros mód**, a **⋮** menüben parancsmezőt ad: minden parancs egy adásban megy ki, a **↑** és **↓** a korábbi parancsokat hívja elő anélkül, hogy a csomópontot kérdezné, a chipek pedig gyakori parancsokat kínálnak `meshtasticd` gazdagépekhez. Forgalmas meshen ez a legolcsóbb módja a shell használatának.
- A **⋮** menü a vágólapról is beilleszt, és a szöveg méretét is állítja.

A színek, a folyamatjelző sorok és a `clear` úgy jelennek meg, ahogy egy asztali terminálban. A teljes képernyős programok, például a `vi` vagy a `top`, minden billentyűre az egész képernyőt újrarajzolják, amit a mesh nem bír el, ezért a terminál erről értesítést mutat.

## Ha nem jelenik meg csomópont

A lista addig üres marad, amíg a csomópontod nem hall másik csomópontot.

- **Nincs eszköz csatlakoztatva** — az alkalmazás nincs csomóponthoz kapcsolva. Lásd: [Kapcsolatok](connections).
- **Csomópontok keresése** — a csomópont csatlakozik és hallgat, de még nem érkezett semmi. Ellenőrizd, hogy régiója és modem-előbeállítása egyezik-e a környékeden lévő meshsel, és hagyd bekapcsolva az **Ismeretlenek is** kapcsolót, hogy az a csomópont is megjelenjen, amely még nem küldte el a nevét. Lásd: [Beállítások — Eszköz és felhasználó](settings-radio-user).
- Egy várt csomópont hiányzik — ellenőrizd a szűrőkapcsolókat. A **Csak közvetlen csomópontok**, az **MQTT kizárása** és az **Infrastruktúra kizárása** egyenként egy egész csomópont-kategóriát rejt el.

## Kapcsolódó témák

- [Csomópont-mérőszámok](node-metrics) — részletes telemetria-műszerfalak minden csomóponthoz
- [Üzenetek és csatornák](messages-and-channels) — közvetlen üzenet küldése csomópontnak
- [Térkép és útpontok](map-and-waypoints) — csomópontok pozíciójának földrajzi megjelenítése
- [Helyi mesh-felfedezés](discovery) — traceroute és szomszédinformáció a topológia feltárásához
- [Jelerősség-mérő](signal-meter) — mit jelentenek a jelsávok
