---
title: Térkép és útpontok
parent: Felhasználói útmutató
nav_order: 6
last_updated: 2026-12-22
description: View node positions on the map, create and share waypoints, manage map layers, Site Planner and signal surveys, and control position sharing and privacy.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Térkép és útpontok

A Térkép képernyő a háló csomópontjainak földrajzi helyzetét mutatja, a megosztott útpontokkal együtt.

A webalkalmazásban a térkép, a csomóponttérképek, a nyomvonalak, az ugrásútvonal-térkép és a felderítési térkép MapLibre-on működik, és a [Helyszíntervező](#helyszíntervező) és a [térképrétegek](#térképrétegek) is ott működnek. Az importált fájlok és a lefedettség-becslések addig maradnak meg, amíg újra nem töltöd vagy be nem zárod a böngészőlapot, a `.kmz` fájlokat pedig nem lehet importálni. Az offline térképek és a terep-letöltések csak az Android- és az asztali alkalmazásban érhetők el.

## Térképnézet

A térkép megjeleníti:
- **Csomópontok helyzete** — színes jelölők minden csomópontnak, amely jelent helyzetet
- **Útpontok** — megosztott érdekes helyek
- **A te helyzeted** — a jelenlegi GPS-helyzeted

### Csomópont-jelölők

Minden csomópont, amely helyzetet jelent, a csomópont rövid nevét mutató **csomópont-chipként** jelenik meg. A chip a csomópont saját azonosító színében van (a csomópontszámból származó, állandó szín) — ugyanaz a chip, mint a csomópontlistában, így a csomópont mindenhol ugyanúgy néz ki. A jelölő színe **nem** jelzi, hogy a csomópont online vagy offline. Ha egy csomópont helyzete élőben frissül, a jelölője röviden pulzál. A chipre koppintva megnyílnak a csomópont részletei.

### Térkép-vezérlők

- **Nagyítás** — csippentéssel vagy a +/- gombokkal
- **Mozgatás** — húzd az oldal felfedezéséhez
- **Középre** — koppints a helymeghatározó gombra, hogy kövesse a helyzetedet
- **Csomópont-koppintás** — koppints egy csomópont-jelölőre a részletek megtekintéséhez

A lebegő eszköztár gyors elérést ad az iránytűhöz, a térkép- és rétegválasztóhoz, a csomópontszűrőkhöz, a Helyszíntervezőhöz és a helykövetéshez. Koppints az iránytűre, hogy visszaállítsd az észak felfelé állást, vagy a helymeghatározó gombra, hogy kövesse a jelenlegi helyzetedet. Amíg a térkép követ téged, az iránytű a fejirány-zárat kapcsolja be és ki, így a térkép a telefonnal együtt fordul. A **Google Play** verzióban, ha hálózati réteg látszik, egy frissítés gomb is csatlakozik az eszköztárhoz; a **FOSS** és az **asztali** verzióban a hálózati réteget a rétegek lapján, a saját sorából frissítsd.

![Térkép lebegő eszköztára az iránytűvel, a szűrővel, a frissítéssel és a helymeghatározó vezérlőkkel](../../assets/screenshots/map_controls_overlay.png)

### A térkép szűrése

Koppints a lebegő eszköztár szűrő gombjára a **Térkép szűrése** megnyitásához. A **Megjelenítés** szabályozza, mi rajzolódjon ki: **Csak kedvencek**, **Útpontok mutatása**, **Pontossági körök mutatása**, valamint egy csúszka, amely elrejti azokat a csomópontokat, amelyekről régen nem érkezett hír. A **Csomópont-szerepek** szerepenként egy chipet kínál, plusz az **Összes** chipet, hogy minden szerep látszódjon; a kiválasztott chip azt jelenti, hogy az a szerep látszik. A **Csomópontok** tovább szűkíti a készletet: **Offline csomópontok elrejtése**, **Csak közvetlen csomópontok mutatása**, **Csak aláírtak**, **Csak titkosítottak**, **MQTT kizárása**, **Figyelmen kívül hagyott csomópontok mutatása** és **Ismeretlenek hozzáadása** — ugyanazok a szabályok, mint a csomópontlista [szűrőkapcsolói](nodes).

A szűrő gombon lévő pont azt jelzi, hogy legalább egy szűrő elrejt csomópontokat — nézd meg, mielőtt azt gondolnád, hogy a háló csendes. Ha az **Útpontok mutatása** kikapcsolt, minden útpont eltűnik, a sajátod is. A **Figyelmen kívül hagyott csomópontok mutatása** hozzáadja őket a térképhez, nem csak őket mutatja — ellentétben a csomópontlista **Csak figyelmen kívül hagyott csomópontok** kapcsolójával.

## AR mesh-nézet

A mesh-nézet a csomópontokat és az útpontokat a telefon kamerája fölé rajzolja, mindegyiket abban az irányban és abban a magasságban, ahol áll, a távolságával és a helyzete korával együtt. Hátsó kamera és tájolásérzékelő kell hozzá, ezért csak olyan Android-telefonokon jelenik meg, amelyeken mindkettő megvan, a Google Play és a FOSS verzióban egyaránt. Asztali gépen nem érhető el. Megnyitáskor először a kamera-hozzáférést kéri, utána a helymeghatározást.

Koppints a térkép gombjai közül a mesh-nézet gombra (**Mesh-nézet megnyitása**), a tervező mellett, hogy lásd a teljes hálózatot. A nézet először **terrain-panorámaként** nyílik meg: a látóhatár körben, ahogyan az a csomópontod helyéről látszik (a helyzetéből és a magasságából), a csomópontokkal rajta. A helyet a „Honnan” gombbal változtathatod meg: a csomópontod (az alapértelmezett), ez a telefon, bármelyik másik, helyzettel rendelkező csomópont, vagy egy kézzel beírt helyzet. Az antenna magasságát alapértelmezetten a csomópont magasságából számolja ki a program („Csomópontból”), de kézzel is beállíthatod (2, 5, 10, 20, 30 m). A csomópontokat úgy rajzolja, mint a térképen (színes jelvény a rövid nevükkel): **zöld** körvonallal, ha az előttük lévő gerinc fölé emelkednek, és **pirossal**, ha egy gerinc takarja őket. Húzással forgathatod a nézetet, kiválaszthatod a terep sugarát (2, 5, 15, 25, 40, 80 vagy 100 km; csak a terepet tölti be), és külön a „Csomópontok eddig” értéket (25, 50, 100, 200, 500 vagy 1000 km; alapértelmezetten 100 km). A terep sugarán túli csomópontok is megjelennek, és csak a betöltött terepen belüli dombok takarják el őket. Koppints egy csomópontra a részleteinek megnyitásához. A „Lehetőségek” beállítja a megjelenített csomópontok antennáinak magasságát, a rádióhorizont-tényezőt (4/3, vagy 1 a tisztán geometriai számításhoz), a látómezőt (60°–360°), valamint azt, hogy csak a látótávolságban lévő csomópontok és a nevek látszódjanak. A „Lehetőségek”-ben be is kapcsolhatod az **Épületek** opciót (alapból ki): ilyenkor az OpenStreetMap épületei emelik a látóhatárt. Egyszer letöltöd őket („Épületek letöltése”, a csatlakoztatott eszközöd körül: minden épület 15 km-ig, csak a magasak — nyolc emelet vagy 20 m és magasabbak — 25, 50 vagy 100 km-ig), és az eszközről olvassa be őket, így a panoráma megnyitása gyors marad; az „Mentett épületek törlése” eltávolítja őket. Ez csak geometria: egy látható csomópont attól még lehet rádiótávolságon kívül, amit a tervező kapcsolati profilja dönt el. A terep ugyanabból a forrásból jön, mint a tervezőé (internet kell), a módszer pedig a MeshRF Horizon nézetéből származik (GPL-3.0). A tetején lévő kamera-ikon a lent leírt kameranézetre vált, a kameranézetből visszalépve pedig újra a panorámához jutsz. Nyomvonal vagy ugrásútvonal egyenesen a kameranézetben nyílik meg. A nézetet ugyanaz a **Térkép szűrése** beállítás szűri, mint a térképet. A csomóponttlista érintés-és-tartás menüje, egy csomópont részletoldala, iránytű-lapja, helyzetnaplója és egy ugrásútvonal-térkép is megnyitja a nézetet. Csomópontból megnyitva csak azt a csomópontot mutatja, plusz azt a nyomvonalat vagy útvonalat, ahonnan jöttél. A panoráma a telefonnal együtt fordul (**Iránytű** gomb; a nézet érintése kikapcsolja az iránytűt, hogy kézzel körülnézhess). A **Mozgatás** gomb ugyanazt a térképet mutatja, mint a fő térkép (alaptérkép, nagyítás, csomópontok színes jelvényekkel), középen egy kereszttel: mozgasd, majd engedd el, és a panoráma az új helyről rajzolódik újra, a terület bármely pontjáról (a **Vissza a csomópontomhoz** visszaállítja az alapértelmezett helyet). A „Lehetőségek” **Csak kedvencek** kapcsolója csak a kedvenc csomópontokat mutatja. Azok a csomópontok, amelyek nem pontos helyzetet jelentenek, **pontossági köröket** kapnak: földi kört a mozgató térképen, a bizonytalanság méretének megfelelő ovált a panorámán; a „Lehetőségek”-ben ki lehet kapcsolni. A tartomány, az antennamagasságok, a rádióhorizont-tényező és a csomópont-tartomány megmarad. A nézet ugyanazokat a színeket használja, mint az alkalmazás többi része. A „Lehetőségek” tartalmazza az **Offline terep** részt is: a „Terep mentése” gomb az eszközön menti azt a terepet, amelyet onnan látsz, ahol állsz, a „Mennyi terepet mentsek” beállításban kiválasztott sugárig (2, 5, 15, 25, 40, 80 vagy 100 km; alapból 100 km) (nagyjából tíz és néhány tucat MB közötti méret, a méret ki van írva). A mentett terep internet nélkül is működik, a panoráma és a kapcsolattervező is ezt használja; a „Mentett terep törlése” eltávolítja. A terep kinézetét (simított gerincek, völgyi köd, sziklatextúra, erdők, meleg, alacsony napfény) a „Továbbiak” alatti **Panoráma minősége** beállítás határozza meg: _Automatikus_ (alapértelmezett: a legjobbal indul, és magától lép lejjebb, ha akadozik a kép), _Legjobb_, _Nagyon jó_ vagy _Jó_ (könnyű). Kézi választás kikapcsolja az automatikus módot. A gerincek üveges átmenetet kapnak, világos körvonallal; a szikla- és erdőtextúrát (szemcsézettség és sötét erdő a lejtőkön) külön a **Szikla- és erdőtextúra** beállítás kapcsolja be (alapból ki).

- **Koppints** egy csomópontra a részletes oldalának megnyitásához, vagy egy útpontra az adatainak megnyitásához.
- **Érintsd és tartsd** egy csomópontot vagy útpontot, hogy megtaláld. A nézet megmondja, merre és mennyit fordulj, és dönts, a telefon kattan, ahogy közelebb fordulsz, és egyszer megpulzál, amint célba értél.
- Az a csomópont, amelynek helyzetbizonytalansága lefedi a saját helyedet, nem ad értelmes irányt, ezért a lenti radaron jelenik meg. Tartsd a telefont lefelé, hogy a radar nagyobb legyen.
- Az útpont-geokerítések körvonallal vannak jelölve, a nézet pedig jelzi, ha egy ilyen területen belül vagy.
- A térképen látszó [jelerősség-felmérési](#jelerősség-felmérés) munkamenetek a körülötted lévő talajra vannak festve, ugyanazokkal a színekkel, kb. 300 m-ig. Amíg egy felmérés rögzít, a nézet ezt az olvasások számával jelzi, így végigsétálhatsz egy útvonalon, és nézheted, ahogy a lefedettség kitöltődik.

Ha a telefonod helyzetének nincs magassága, a célok vízszintesen állnak veled szemben, és a nézet jelzi, hogy a magasság csak megközelítő. Kamera-hozzáférés nélkül, vagy ha a telefon túl meleg, a nézet iránytűként működik tovább.

## Útpontok

Az útpontok megosztott érdekes helyek, a háló minden tagja látja őket.

### Útpont létrehozása

A csomópontodnak csatlakozva kell lennie — a térkép figyelmen kívül hagyja az érintés-és-tartást, ha nincs csatlakozás, mert az útpont mentése azt jelenti, hogy szétküldöd.

1. Érintsd és tartsd a térképet a kívánt helyen.
2. Add meg a nevet és a nem kötelező leírást.
3. Válassz ikont vagy emodzsit az útpontnak.
4. Koppints a **Küldés** gombra, hogy megoszd a hálóval.

Az útpontok mindig a teljes hálóba mennek ki, az elsődleges csatornán. Az üzenettel ellentétben egy útpont nem címezhető egyetlen csatornára, és nem küldhető közvetlen üzenetként.

### Az útpont tulajdonságai

| Tulajdonság | Leírás |
|----------|-------------|
| Név | Rövid azonosító (legfeljebb 29 karakter) |
| Leírás | Nem kötelező, hosszabb leírás |
| Ikon | Vizuális jelölő emodzsi a térképen |
| Zárolt | Zárolt állapotban csak a létrehozó szerkesztheti vagy törölheti |
| Lejárat | Nem kötelező automatikus törlési dátum és időpont |
| Geokerítés | Nem kötelező belépési/kilépési riasztási terület — lásd [Útpont-geokerítések](#útpont-geokerítések) |

### Az útpont lejárata

Az útpont addig marad, amíg törölik, hacsak az útpontszerkesztőben be nem kapcsolod a **Lejár** opciót. A kapcsoló a lejáratot nyolc órával később kezdi; a **Dátum** és az **Idő** választóval módosíthatod. Ha az idő letelik, az útpont eltávolításra kerül — ez jó ideiglenes jelölőknek, például gyülekezési pontoknak, veszélyeknek vagy találkozóhelyeknek.

A lejárt útpontok automatikusan rejtve maradnak a térképen, hogy ne zsúfolják a képet. A lejárati visszaszámlálás a te kiválasztott abszolút időpontodon alapul, nem egy olyan időtartamon, amely az útpont létrehozásától vagy vételétől számít.

### Útpont-geokerítések

Bármelyik útpont definiálhat **geokerítést** is — egy riasztási területet —, így te vagy mások értesítést kaptok, amikor egy csomópont belép vagy kilép belőle:

1. Állíts be egy **geokerítés-sugarat** a előre beállított chipekből (vagy a **Ki** értéket, hogy letiltsd), vagy koppints a **Terület beállítása a térképen** gombra, majd a térképen arra a helyre, ahová a tű körüli körnek el kell érnie (saját sugár).
2. Ha a terület be van állítva, kapcsold be a **Értesítés belépéskor** és/vagy a **Értesítés kilépéskor** opciót.
3. Nem kötelező: kapcsold be a **Csak kedvencek** opciót, hogy a riasztások csak a kedvenc csomópontjaidra korlátozódjanak.

Mivel az útpontok (és a geokerítéseik) a teljes hálóba mennek, alapértelmezetten csak a **létrehozó** kap riasztást. Ha valaki más megoszt veled egy geokerítéses útpontot, annak részletnézete kínál egy **Értesítés a átlépésekről** hozzájárulást, hogy te is kaphass belépési/kilépési riasztásokat.

### Útpontok kezelése

- Koppints egy útpontra a nevének, leírásának és geokerítés-sugarának megtekintéséhez. Az **Google Play** verzióban az első koppintás a jelölő információs buborékját nyitja meg — koppints a buborékra magának az útpontnak a megnyitásához.
- A **zárolt útpontokat** a hálón csak az a csomópont módosíthatja, amelyik zárolta őket.
- A nem zárolt útpontokat bármelyik hálótag szerkesztheti, amíg csatlakozva van egy csomóponthoz — a mentés újra szétküldi az útpontot.
- Az törlés megerősítése csak a te példányodat távolítja el. Ha a többi ember térképéről is el akarod távolítani, válaszd a **Törlés mindenkitől** lehetőséget a törlési párbeszédablakban; ez a jelölőnégyzet csak olyan útpontnál jelenik meg, amelyet módosíthatsz (nem zárolt, vagy te zároltad), és csak akkor, ha csatlakozva vagy.

## Térképrétegek

Koppints a térkép rétegek ikonjára a **Térkép rétegeinek kezelése** megnyitásához. Importálhatod a saját rétegeidet `.kml`, `.kmz` vagy GeoJSON formátumban, beleértve a KMZ föld feletti rétegeket is (georeferált képek, például exportált topográfiai vagy légi csempék), amelyek a megadott határaikra vetülnek. Hozzáadni úgy lehet, hogy a **Réteg hozzáadása** gombbal fájlt választasz, az MT_SW-ben fájlt nyitsz, vagy egy másik alkalmazásból megosztod az alkalmazásba. Az így megnyitott vagy megosztott fájlt az alkalmazás elutasítja, ha nagyobb 50 MB-nál (GeoJSON esetén 10 MB-nál). A **Hálózati réteg hozzáadása** ehelyett nevet és egy KML- vagy GeoJSON-fájlra mutató `https://` URL-t kér (a `http://` is működik asztali gépen, de Androidon csak a `localhost` esetén); az ilyen réteg a lapon saját frissítés gombbal rendelkezik. A lap egy oldalként görgethető, így a rétegek listája a letöltött régiók hosszú listája alatt is elérhető marad. A **Google Play** verzióban az eszköztár frissítés gombja egyszerre tölti újra az összes látható hálózati réteget.

A rétegek mérete korlátozott a memória védelmében: a 10 MB-nál nagyobb GeoJSON-réteget és a 50 MB-nál nagyobb KML- vagy KMZ-réteget az importálás elutasítja, és nem rajzolódik ki, a nem GeoJSON-tartalmú `.json` fájlt pedig szintén elutasítja. A **Google Play** verzióban az olyan réteg, amelynek több a részlete, mint amennyi a térképen kirajzolható, kirajzolatlan marad, és egy üzenet megnevezi a réteget.

Az importált rétegek listája mindegyikhez kapcsolót ad a megjelenítéshez/elrejtéshez, és lehetőséget az eltávolításhoz. Minden réteg — az importált vagy a beépített átfedés — saját átlátszatlanság-csúszkával rendelkezik, amíg be van kapcsolva, így egy átfedés el is halványítható, nem csak kikapcsolható. Ez működik a Google Play verzióban, a FOSS verzióban és az **asztali** alkalmazásban is, amely ugyanazt a rétegtárat és fájlválasztót használja.

### Helyszíntervező

A **Helyszíntervező** a jeladó rádiólefedettségét becsüli meg, és színkódolt átfedésként rajzolja a térképre. A térképeszköztár Helyszíntervező gombjával nyisd meg, vagy egy csomópont részletoldaláról az **Lefedettség becslése** gombbal (csak az ismert helyzetű csomópontoknál látszik). Az űrlap négy részből áll:

- **Helyszín / Adó**: név, szélességi és hosszúsági fok, **Adóteljesítmény (W)**, **Frekvencia (MHz)**, **Antenna magassága (m)** és **Antenna nyereség (dBi)**. Olyan chipek, mint a **Jelenlegi csomópont helyének használata** és a **Térképközép használata**, kitöltik a koordinátákat.
- **Vevő**: **Vevőérzékenység (dBm)** és **Vevő magassága (m)**.
- **Szimulációs beállítások**: **Maximális hatótáv (km)**, 1 és 150 között.
- **Megjelenítés**: **Színpaletta**.

Az **Lefedettség becslése** gombra koppintva fut le. Az alkalmazás maga számolja ki a becslést az ITU-R P.1812 terjedési modellel, a Mapterhorn terepadatai felett, egyaránt a Google Play, a FOSS, az asztali és a webalkalmazásban. A terep egy terület első becslésekor töltődik le, így ehhez a lépéshez hálózati kapcsolat kell; ha ez nem sikerül, az űrlap visszatér egy megjegyzéssel, hogy ellenőrizd a kapcsolatot. A kész becslés a **Térképrétegek kezelése** alatt a lefedettség-becslés rétegként kerül be, és a térkép odaugrik.

### Jelerősség-felmérés

A Helyszíntervező előre jelzi a lefedettséget; a **jelerősség-felmérés** megméri azt. Kapcsold be a **Rögzítés** kapcsolót a rétegek lapjának alján, majd sétálj vagy vezess az eszközöddel. A rádió minden csomagját, amelyet a LoRa-n hall, a jelerősségével (RSSI és SNR) és a telefonod akkori helyzetével naplózza. A felmérés csak figyel: semmit nem küld a hálóra.

![A jelerősség-felmérés vezérlői egy munkamenetet rögzítenek, a színmagyarázattal, a hőtérkép-kapcsolóval és két listázott munkamenettel](../../assets/screenshots/map_signal_survey.png)

Minden alkalommal, amikor bekapcsolod a **Rögzítés** kapcsolót, új munkamenet indul, és kikapcsolása lezárja. A munkamenet a térképen rögzítés közben rajzolódik ki: színes négyzetek az útvonaladon, mindegyik a bennük készült legtisztább olvasatot képviseli. Az utcaszinten a négyzetek nagyjából 50 m szélesek, és a kicsinyítéssel nőnek, így a felmérés városi méretben is látható marad.

- A **színek** a négyzet legjobb SNR-értékét a munkamenet rögzítésekor használt modemprofilhoz mérik, ugyanazzal az értékeléssel, amelyet a jelerősség-mérő használ: a zöld a jó, a sárga a megfelelő, a narancs a gyenge, a piros pedig túl gyenge ahhoz, hogy számítani lehessen rá. Lásd: [Így működik a jelerősség-mérő](signal-meter).
- **Koppints egy négyzetre** az SNR- és RSSI-értékekért, azért, hogy hány olvasatot tartalmaz, hány csomópontot hallottak ott, és mikor érkezett az utolsó. Vonalak mennek a négyzettől az ott közvetlenül hallott csomópontokig, az adott csomópont jelének színében, így látszik, melyik csomópont melyik utcát fedi le. A vonal ott ér véget, ahol a csomópont megadja a helyzetét, a megosztott pontossággal; az a csomópont, amely nem oszt meg helyzetet, nem kap vonalat.
- A **Hőtérképként mutatja** a négyzeteket a színeikkel azonos, sima fényre cseréli. Minden szín ott izzik, ahol az útvonal az adott besorolású négyzeteken haladt át, így az a hely, ahol sokáig álltál, nem izzik erősebben, mint az, amelyen csak elhajtottál. Hőtérkép közben a négyzetekre nem lehet koppintani.
- A **mesh-nézet** (lásd [AR mesh-nézet](#ar-mesh-nézet)) a látható munkamenetek a körülötted lévő talajra festve látszanak.
- A **munkamenetek** a kapcsoló alatt listázódnak, a legújabb legelöl. A szem ikon megjeleníti vagy elrejti a munkamenetet a térképen, a letöltés gomb az olvasatokat CSV-fájlba exportálja egy általad választott helyre, a kuka pedig törli.

A rögzítés addig ki van kapcsolva, amíg be nem kapcsolod, és addig marad bekapcsolva, amíg ki nem kapcsolod vagy az alkalmazás be nem zárul, így háttérben is használja a helyzetet, amíg az alkalmazás fut. Az olvasatok eszközönként vannak tárolva. Az eszközödön maradnak, hacsak nem exportálod őket, és benne vannak az adatbázis-mentésben. Egy olvasat ott kerül rögzítésre, ahol a rádió van: a rádió saját GPS-ével, amíg az utolsó helymeghatározása 15 másodpercnél frissebb, különben a telefonod helymeghatározásával, ha az 15 másodpercnél frissebb és 50 m pontos, vagy nincs pontosságot jelentve. A rögzített helyzetű rádiót, vagy azt, amelynek a GPS-e mozdulatlanságot jelez, az adott helyzetben rögzíti. Hálózaton csatlakozó rádió esetén a telefon helyzetét csak akkor használja, ha a rádió nem jelent saját helyzetet, mert a rádió máshol is lehet. Ha egyik sincs, semmi nem naplózódik; a **Rögzítés** alatti sor megmondja, mi hiányzik, egy gombbal a hozzáférés megadásához vagy a helybeállítások megnyitásához. A rögzítés szünetel akkor is, ha nincs csatlakoztatott rádió, és az első 15 másodpercben csatlakozás után. A jelerősség-felmérés Androidon, iPhone/iPad-en és asztali gépen működik. A számítógépnek nincs saját helyzete, ezért csak a csatlakoztatott rádió GPS-helyzetét használja; amíg a rádió nem jelentett egyet, a **Rögzítés** alatti sor azt mutatja, hogy erre vár.

## Helyzetmegosztás

### A helyzetmegosztás bekapcsolása

A csomópontod a GPS-helyzetét a következők alapján osztja meg:
- **Közzétételi időköz** — a helyzet megosztása fix időzítővel
- **Okos helyzet** — csak akkor oszt meg, ha eléggé elmozdultál; a **Minimális időköz** adja meg a két közzététel közötti legrövidebb időt, a **Minimális távolság** pedig azt, hogy mennyit kell mozdulnod
- **Rögzített helyzet** — egy kézzel megadott szélességi fok, hosszúsági fok és magasság közzététele a GPS-leolvasás helyett
- **GPS-mód** — **Engedélyezve**, **Letiltva** vagy **Nincs jelen ezen a hardveren**; csak akkor kínálja, ha a **Rögzített helyzet** ki van kapcsolva

A helyzet viselkedését a **Beállítások → Eszközkonfiguráció → Helyzet** menüben állítsd be; a mentés újraindítja a csomópontot. Kapcsolat nélkül a képernyő csak olvasható módban nyílik meg, egy kérdéssel, hogy csatlakozz, mielőtt bármit módosítasz. A teljes mezőlistáért lásd: [Beállítások — Rádió és felhasználó](settings-radio-user).

### Adatvédelmi szempontok

> 🔒 **Adatvédelem:** A helyzeti adatok minden csomópontnak elmennek a csatornádon. Ha nem akarod megosztani a helyzetedet, állítsd a **GPS-módot** **Letiltva** értékre, vagy használj egy **Rögzített helyzetet** máshol. Ha úgy akarsz helyzetet megosztani, hogy nem jelölöd meg magad pontosan, szerkeszd a csatornát a **Beállítások → Csatornák** menüben, kapcsold ki a **Pontos helymeghatározás** opciót, és állítsd be alatta a csúszkát — a csatorna ekkor egy megközelítő területet tesz közzé, ±távolságként mutatva, nem pedig egy pontos helyet. Olyan csatornán, amely nincs biztonságosan titkosítva (egy bájtos kulcs, az alapértelmezett kulcs, vagy nincs kulcs az elsődleges csatornán, vagy egy másodlagos csatornán, amelynek az elsődlegese ilyen), nem lehet pontos helyzetet küldeni: a kapcsoló le van tiltva, ezzel a szöveggel: „Nem érhető el olyan csatornán, amely nincs biztonságosan titkosítva”, a csúszka pedig 15 bitnél megáll.

## Térképforrások

Minden verzió kínál alaptérkép-választót a térképeszköztárról. A **Google Play** verziók Google saját térképtípusaival nyílnak meg; a **FOSS** és az **asztali** verziók a MapLibre vektoros stílusaival. Lejjebb az alaptérkép-választóban mindhárom ugyanazokat a raszteres alaptérképeket kínálja:

| Alaptérkép | Megjegyzés |
| --- | --- |
| Normál / Műhold / Terep / Hibrid | Csak Google Play — Google saját térképtípusai |
| Liberty | Alapértelmezett a FOSS és az asztali verzión. Vektoros utcatérkép |
| Positron | Csak FOSS és asztali. Alacsony kontrasztú vektoros térkép; rajta is olvashatóak a csomópont-jelölők |
| Dark | Csak FOSS és asztali. Sötét témákhoz illő vektoros térkép |
| OpenStreetMap | Klasszikus raszteres utcai csempék |
| OpenTopoMap | Raszteres topográfiai |
| USGS Topo / USGS Imagery | Csak az USA-ban érhető el |
| Esri Topo / Esri Imagery | Topográfiai és műholdképek |

Az átfedések bármelyik alaptérkép fölé kapcsolhatók a rétegek lapjáról:

- **Időjárási radar** — NOAA NEXRAD reflektivitás (az USA-ban)
- **Domborzati árnyékolás (hillshade)** — terepdombormű egy online csempeforrásból, csak a **FOSS** és az **asztali** verzión; a Google Play a domborzati árnyékolást a letöltött offline terepből rajzolja. Hasznos annak megértéséhez, miért bukik el egy kapcsolat, mert a LoRa-hatótávot a terep korlátozza

### Saját csempeforrás hozzáadása

Bármely XYZ-csempevégpont alaptérképként hozzáadható, minden verzión és az asztali gépen. Nyisd meg a **Saját csempeforrások kezelése** részt az alaptérkép-választó alján, és illessz be egy URL-sablont, amely `{z}`, `{x}` és `{y}` helyőrzőket használ — plusz `{s}`-t, ha a szolgáltató váltakozó aldomaint használ. Például egy nemzeti térképszolgáltatás:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

Androidon a sablonnak `https://`-t kell használnia; a sima `http://` csak a `localhost` esetén működik.

A csempék a lemezen gyorsítótárba kerülnek, így a mozgatás nem tölti le újra azt, amit éppen néztél.

Androidon ugyanezen a képernyőn egy helyi `.mbtiles` archívum is importálható a teljesen offline használathoz.

A **FOSS** buildeken előbb válassz egy vektoros alaptérképet — Liberty, Positron vagy Dark —, mert a letöltés egy vektoros stílushoz van kötve, és a **Letöltés indítása** raszteres stílus fölött letiltva marad. Állítsd be a képernyőn a kívánt területet, majd koppints a **Letöltés indítása** gombra a rétegek lap **Gyorsítótár-kezelő** részében: ez egy szüneteltetett csomagot hoz létre, amely a jelenlegi nagyítást és még két szinttel mélyebbet fed le. A csomag során lévő lejátszás gombbal indítsd a letöltést. Amíg az offline adatbázis megnyílik, a rész egy folyamatjelzőt mutat. Ha nem nyitható meg, a rész ezt írja: **Offline térképek nem érhetők el ezen az eszközön**, és a **Letöltés indítása** letiltva marad. Ha a területet nem lehet elmenteni, a rész ezt írja: **Ezt a területet nem lehet offline használatra menteni**.

A **Google Play** verzióban a rétegek lapjának **Offline-kezelő** része saját offline régiókat tölt le — vizeket, utakat és közigazgatási határokat, amelyeket a nyilvános Protomaps alaptérkép-adatkészletből nyernek ki, és közvetlenül térképalakzatként rajzolnak, nem raszteres csempeként. Állítsd be a kívánt területet, koppints a **Letöltés indítása** gombra, és amint befejeződött, kapcsold be a **Megjelenítés a térképen** kapcsolót a kirajzoláshoz. A kapcsoló alapból ki van kapcsolva, így a letöltés sosem takarja el az élő térképet kérés nélkül. Hálózat nélkül a látható helyek és vizek nevét is megadja. Az **asztali** verzióban nincsenek offline alaptérkép-letöltések, de a következő szakaszban leírt offline terep ott működik.

### Offline terep

A domborzati árnyékolás és a szintvonalak szintén letölthetők offline használatra, így egy letöltött terület hálózat nélkül is megmutatja, miért bukik el egy kapcsolat. A terepadatok a Mapterhorntól származnak, és a térképen fel vannak tüntetve. A **Google Play** verzióban minden letöltött régió mellett, az **Offline-kezelő** listájában van egy **Terep letöltése** gomb. A terep ehhez a régióhoz kapcsolódik, és ugyanazt a tárhelykorlátot osztja, a túl nagy területre pedig a rendszer felkéri, hogy nagyíts rá, vagy válassz kisebb régiót. Miután a terep letöltődött, a gomb helyét a **Domborzati árnyékolás** és a **Szintvonalak** kapcsolók veszik át, mindkettő ki van kapcsolva, amíg be nem kapcsolod. A domborzati árnyékolás teljes erővel rajzolódik egy szinttel a letöltött terep legmélyebb szintje után ugyanarra a helyre, két szinttel később félerővel halványodik, és három szintnél eltűnik; a szintvonalak továbbra is rajzolódnak. A **Google Play** verzióban a **Domborzati árnyékolás** bekapcsolása felkínálja a **Völgyek árnyékolása** opciót is, alapból kikapcsolva, amely a völgyeket és szurdokokat sötétíti aszerint, hogy mennyi égboltot látnak, bármelyik irányba néznek is a fény felé. A **FOSS** és az **asztali** verzióban a rétegek lapján külön **Offline terep** rész van: állítsd be a területet, koppints a **Letöltés indítása** gombra, és a domborzati árnyékolás és a szintvonalak onnantól automatikusan megjelennek, valahányszor a letöltött terület látszik.

### Offline működés

Az **Offline — gyorsítótárazott térképadatok megjelenítése** felirat a térkép fölött jelenik meg, valahányszor az eszköznek nincs hálózati kapcsolata. A **Google Play** verzióban, ha importáltál egy helyi `.mbtiles` archívumot, a térkép a hálózat megszakadásának pillanatában automatikusan arra vált — nincs emlékezni való kapcsoló —, és újra visszavált, amint újracsatlakozol, feltéve, hogy közben nem választottál másik alaptérképet. A **FOSS** verzióban a letöltött offline terület a saját maga által tovább rajzolódik; a felirat ott csak tájékoztató. Az **asztali** verzió offline terepet tölt le, de alaptérkép-csomagokat nem, így a felirat ott is csak tájékoztató.

## Kapcsolódó témák

- [Csomópontok](nodes) — a csomópontlista megtekintése és szűrése
- [Csomóponti mérőszámok](node-metrics) — egyes csomópontok jelminősége és helyzettörténete
- [Helyi háló-felderítés](discovery) — ugrásútvonal és szomszédinformáció a háló szerkezetének megértéséhez
- [Mértékegységek és területi beállítások](units-and-locale) — távolság- és koordinátamegjelenítési formátumok

## Terjedési réteg

A térképrétegek beállításai között van egy **Terjedés (időjárás-előrejelzés)** rész: egy színes réteg mutatja, hol bővíti az időjárás a rádiósávod hatótávját. Van benne típusválasztás, átlátszóság-csúszka, óracsúszka (24 órás előrejelzés) és automatikus frissítés. Leírás: [MT_SW funkciók](mt-sw-features). Adatok: Open-Meteo.com (CC BY 4.0). Az előrejelzés **területekre** töltődik le: több is hozzáadható (legfeljebb 8), kisebbek, nagyobbak, többé vagy kevésbé részletesek (**Terület hozzáadása ehhez a nézethez**, a részletesség választásával: normál, részletes, nagyon részletes). A területek átfedhetnek; ahol átfednek, a finomabb rácsú rajzolódik felül. Minden terület nevet kaphat (név mező a hozzáadáskor; a névtelenek „1. terület, 2…” néven szerepelnek), és ha több van belőlük, a körvonalaik ki vannak rajzolva a térképen. Minden területet külön, a kuka gombjával lehet eltávolítani, a **Minden terület frissítése** pedig mindet egyszerre tölti le, mindegyiket a saját határain belül. A területek az eszközön mentődnek; az automatikus frissítés mindet együtt frissíti, amint a legrégebbi előrejelzés néhány órás lesz.
