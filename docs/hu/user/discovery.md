---
title: Helyi mesh-felderítés
parent: Felhasználói útmutató
nav_order: 12
last_updated: 2026-11-20
description: Fedezd fel a mesh-hálózatodat — a Helyi mesh-felderítés szkennere, az útvonalak (traceroute), a szomszédtérképek és a csomópont-felderítő eszközök.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Helyi mesh-felderítés

A felderítő eszközök segítenek megérteni, **hogyan** kapcsolódik a mesh-hálózatod — mely csomópontok hallják egymást, milyen útvonalon mennek az üzenetek, és hol vannak szűk keresztmetszetek vagy gyenge kapcsolatok.

Az alkalmazás két egymást kiegészítő megközelítést kínál:

- **Helyi mesh-felderítés (szkenner)** — automatikus mód, amely a csatlakoztatott eszközt különböző LoRa-előbeállítások között váltogatja, mindegyiken figyel, és rangsorolja, melyik előbeállítás működik a legjobban a helyeden.
- **Kézi felfedezés** — traceroute, szomszéd-információ és a csomóponti lista, amelyeket bármikor használhatsz konkrét útvonalak és a topológia vizsgálatához.

## Helyi mesh-felderítés (szkenner)

A Helyi mesh-felderítés egy külön szkennelési mód, amely segít megtalálni a helyedhez legjobb LoRa-modem-előbeállítást, és megmutatja, mely csomópontok aktívak az egyes előbeállításokon. A csatlakoztatott eszközt a kiválasztott egy vagy több előbeállítás között váltogatja, mindegyiken egy beállított ideig figyel — hogy csomagokat gyűjtsön —, majd elemzi és rangsorolja az eredményeket.

Csatlakoztasd az eszközt, majd nyisd meg a **Beállítások → Speciális → Helyi mesh-felderítés** menüpontot. Androidon a **Speciális** rész csak helyileg csatlakoztatott csomópontnál látszik, soha nem távoli adminisztrációnál, és szürkén marad, amíg az alkalmazás be nem olvasta az eszköz konfigurációját. Felügyelt eszközön a bejegyzései le vannak tiltva, kivéve a **Hibakeresési panel**t, amely az alkalmazás helyi naplóit olvassa, és elérhető marad. Asztali gépen a Helyi mesh-felderítésnek saját bejegyzése van a Beállítások képernyőn, ilyen korlátozás nélkül.

A felderítés szkennelés közben megváltoztatja az eszköz LoRa-beállításait, majd a szkennelés végén visszaállítja az eredeti konfigurációt.

Minden előbeállítást a nyilvános mesh-en szkennel: az adott előbeállítás alapértelmezett frekvenciarésében, az alapértelmezett nyilvános csatornával dekódolva. Ha az eszközöd egyéni frekvenciarést használ, a szkennelés az alapértelmezett rést használja, majd a szkennelés végén visszaállítja a tiedet. Ha az elsődleges csatornád egyéni nevet vagy kulcsot használ, a szkennelés az első előbeállítás-váltás előtt az alapértelmezett nyilvános csatornára vált, és a szkennelés végén visszaállítja a csatornádat — akár befejeződött, akár leálltad, akár hibába futott. A csatornaváltás nem indítja újra az eszközt, ezért ez a szkennelés elején és végén azonnal megtörténik.

### Szkennelés beállítása

Indítás előtt állítsd be ezeket a vezérlőket:

| Vezérlő | Leírás |
|---------|-------------|
| **LoRa-előbeállítások** | Válassz ki egy vagy több szkennelendő előbeállítást. A felderítés sorban figyel minden kiválasztott előbeállításon. |
| **Figyelési idő** | Az idő, ameddig minden előbeállításon hallgat. Választhatsz 1, 5, 15, 30, 45, 60, 90, 120 vagy 180 perc közül. A hosszabb figyelési idő több csomagot gyűjt és tisztább képet ad, de tovább tart. |
| **Képernyő ébren tartása** | A kijelzőt bekapcsolva tartja a szkenneléshez. Maga a szkennelés egész futása alatt CPU-ébresztőzárat tart, és a **LoRa-előbeállítások szkennelése…** értesítést jeleníti meg, így a képernyő kikapcsolt állapotában vagy háttérben futó alkalmazással is gyűjt. |

A **Szkennelés indítása** gomb — a miértet magyarázó szöveggel — addig le van tiltva, amíg a szkennelés nem futhat. Gyakori okok, amiért le van tiltva:

- Az eszköz **nincs csatlakoztatva**.
- **Nincs előbeállítás** kiválasztva a szkenneléshez.
- A kiválasztott előbeállítás **2,4 GHz**-et használ, amit a hardvered nem támogat.

### Élő állapot

Szkennelés közben a felderítés megmutatja az aktuális szakaszt:

| Szakasz | Mi történik |
|-------|------------------|
| **Szkennelés előkészítése** | Elmented a jelenlegi LoRa-konfigurációt és az elsődleges csatornát, és felkészülsz a szkennelésre. |
| **Váltás erre: \<preset\>** | Az eszköz átváltása a következő tesztelendő előbeállításra. |
| **Újracsatlakozás erre: \<preset\>** | A kapcsolat újra felépítése az előbeállítás-váltás után. |
| **Figyelés erre: \<preset\>** | Hallgatás az aktuális előbeállításon csomagok gyűjtéséhez, visszaszámlálással a következő lépésig. |
| **Eredmények elemzése** | A gyűjtött csomagok feldolgozása és az előbeállítások rangsorolása. |
| **Kezdő előbeállítás visszaállítása** | Az eredeti LoRa-konfiguráció visszaállítása. |
| **Szkennelés megszakítása** | A **Szkennelés leállítása** gombot megnyomtad; a részeredmények mentésre kerülnek, mielőtt az eredeti előbeállítás visszaáll. |
| **Szkennelés sikertelen: \<reason\>** | A szkennelés nem tudott folytatódni — leggyakrabban azért, mert az eszköz nem tért vissza egy percen belül egy előbeállítás-váltás után. Az addig gyűjtött eredmények mentésre kerülnek, az eredeti előbeállítás pedig automatikusan visszaáll. |

![Visszaszámlálás a jelenlegi előbeállításon hátralévő idővel](../../assets/screenshots/discovery_dwell_progress.png)

Ha a szkennelés megszakad — az alkalmazás bezárul, vagy az eszköz eltűnik —, az alkalmazás legközelebb, amikor újracsatlakozik ahhoz az eszközhöz, visszaállítja az eredeti előbeállítást és az elsődleges csatornát, és szól, hogy ezt megtette. Csatlakoztasd újra ugyanazt az eszközt, hogy ez megtörténjen; addig az eszköz azon az előbeállításon és csatornán marad, amelyen a szkennelés hagyta.

### Az eredmények olvasása

Amikor a szkennelés befejeződik, a felderítés minden tesztelt előbeállításhoz egy eredménykártyát mutat, plusz egy összesítést.

![Előbeállítás-eredménykártya rangsorral és gyűjtött mérőszámokkal](../../assets/screenshots/discovery_preset_result.png)

A mérőszámok:

| Mérőszám | Mit mond el |
|--------|-------------------|
| RF-állapot | Az RF-környezet általános minősége azon az előbeállításon. |
| Csatornakihasználtság | Mennyire volt zsúfolt a levegő a figyelés alatt. |
| Levegőidő | A megfigyelt adási idő. |
| Közvetlen és továbbított csomópontok | Hány mesh-csomópontot hallottál közvetlenül, és hányat egy továbbítón keresztül. |
| Hibás / ismétlődő csomagok | Sérült és ismételt csomagok száma, ami torlódásra vagy interferenciára utal. |

További funkciók az eredményekből:

- **Szkennelési előzmények** — mentett munkamenetek, amelyeket újra megnyithatsz; a korábbi szkenneléseket megtekintheted vagy törölheted.
- **Felderítési térkép** — a szkennelés során talált csomópontok térképe.
- **Jelentés exportálása** — jelentés exportálása PDF-ként Androidon, más platformokon szövegként.

A **Google Play** verziókon a felderítés az eredményeidről eszközön futó MI-összefoglalót is készíthet (Gemini Nano). Az FOSS verziók mindig az algoritmikus összefoglalót használják, mert ez a változat nem tartalmazza a zárt ML Kit függőséget — így minden verzió érthető értelmezést ad a szkennelésről.

## Mesh Beacon

A Mesh Beacon lehetővé teszi, hogy a csomópontok meghívókat küldjenek másoknak, hogy csatlakozzanak a mesh-hálózatukhoz. Egy jelzőcsomópont időnként meghívót sugároz — opcionálisan csatornát, régiót és modem-előbeállítást hirdetve —, amelyet a közeli csomópontok akkor is hallanak, mielőtt megosztanák egymással a konfigurációt.

A **Beállítások → Modulkonfiguráció → Mesh Beacon** menüpontban állítsd be. A bejegyzés csak a 2.8.0-s vagy újabb firmware-t futtató csomópontokon látszik. A képernyő tetején egy csak olvasható **Régió** sor mutatja azt a régiót, amelyet a jelző hirdet: ez a régió és az előbeállítás mindig azok, amelyeket maga a csomópont használ, így a jelző nem tud olyan beállításokra meghívni valakit, amelyeket az eszközöd nem futtat.

- **Jelzések figyelése** — mások csomópontjai által sugárzott meghívók fogadása.
- **Jelző sugárzása** — a mesh rendszeres hirdetése a közeli csomópontoknak, opcionális **Üzenet** mezővel (legfeljebb 60 bájt), **Sugárzási időköz** beállítással, amelyet 1 és 72 óra közötti rögzített értékek közül választhatsz, és a **Felajánlott csatorna** választóval, amely a saját csomópontod csatornái közül választ. A felajánlott csatorna kötelező, alapértelmezetten az elsődleges csatorna. Távoli adminisztrációnál a választó csak az elsődleges csatornát kínálja.
- **Sugárzási célok** — ahová a jelző ténylegesen ad. A lista mindig legalább egy sort tartalmaz: az első a jelző saját adása, nem plusz. Minden sorban egy **Csatornát** és egy **Adó előbeállítást** választasz. A **Cél hozzáadása** új sort fűz hozzá, a **Cél eltávolítása** pedig töröl egyet — az utolsó sor törlése új alapértelmezett sorral helyettesíti, nem üresen hagyja a listát.

Két feltétel akadályozza a jelző beállítását:

- **A csomóponthoz nincs régió beállítva.** A képernyőn csak ez látszik: *Állítsd be az eszközöd régióját, mielőtt jelzőt állítanál be.* Először a **Beállítások → LoRa** menüpontban add meg a régiót.
- **A csomópont egyéni LoRa-beállításokat használ.** A jelző egy modem-előbeállítást hirdet, hogy mások csatlakozhassanak, ezért az a csomópont, amelynek az **Előbeállítás használata** ki van kapcsolva, nem kínál szabványos előbeállítást. Ebben az állapotban a **Jelző sugárzása** ki lehet kapcsolva, de be nem, a sugárzási beállítások pedig csak olvashatók. A jelzések figyelését ez nem érinti.

A fogadott meghívók a Felderítés képernyőn **Mesh-meghívók** kártyákon jelennek meg. Minden kártya megmutatja a küldő üzenetét, valamint a felajánlott csatornát, régiót, előbeállítást és jelminőséget, az alábbi műveletekkel:

- **Csatlakozás** — átváltás a felajánlott csatornára és előbeállításra (az eszközt átállítja, és újraindítja). Ha a felajánlás egyezik a jelenlegi frekvenciaréseddel, a **Csatorna hozzáadása** művelet újraindítás nélkül hozzáadja.
- **Felderítés** — a Felderítés szkennelés indítása a felajánlott előbeállítással, hogy a csatlakozás előtt felmérhesd azt a mesh-et (csak akkor látszik, ha a jelző előbeállítást ajánl).
- **Elvetés** — a meghívó figyelmen kívül hagyása.

A jelzők által hirdetett csatornák a szkennelés beállításánál **Jelzőcsatornák** néven is megjelennek — válassz egyet, hogy szkennelési célként szerepeljen.

Olyan mesh meghívója, amelyen a csomópontod már benne van, el van nyomva: nincs kártya, nincs értesítés, és nincs **Jelzőcsatornák** bejegyzés. Egy csatorna csak akkor számít olyannak, amelyet már ismersz, ha a neve és a kulcsa is egyezik a csomópontod egyik csatornájával — az ugyanolyan nevű, de más kulcsú csatorna egy másik mesh, ezért az ilyen meghívó eljut hozzád.

## Kézi felfedezés

Az alábbi eszközök bármikor elérhetők a csomóponti listából és a csomópont-részletező képernyőkről. Használd őket konkrét útvonalak vizsgálatára és a topológia felmérésére, a teljes szkennelés mellett vagy helyette.

### Traceroute

A Traceroute megmutatja, pontosan milyen úton megy egy üzenet a csomópontodtól a mesh bármely más csomópontjáig, ezért ez az első eszköz, amelyet kapcsolódási problémák hibakeresésekor használsz.

#### Traceroute futtatása

1. Nyisd meg a **Csomópontok** képernyőt, és koppints a követni kívánt csomópontra.
2. A csomópont-részletező képernyőn keresd meg a **Traceroute** sort a **Telemetria** részben, és koppints a kérés gombjára. Amint eredmény érkezik, ugyanazon a soron egy második gomb megnyitja a traceroute-naplót, ahol minden ugrás fel van sorolva a jelminőségével együtt.

#### Az eredmények olvasása

Egy traceroute-eredmény így néz ki:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Minden `⇊` sor két csomópont között egy továbbítási ugrás, és az ezen a soron lévő SNR csak az adott szakasz minőségét mutatja. Az alkalmazás ezt a használt előbeállítás demodulációs küszöbéhez képest színezi, nem egy rögzített számhoz: zöld a küszöb felett, sárga a küszöb alatt legfeljebb 5,5 dB-lel, narancs legfeljebb 7,5 dB-lel, és piros ennél távolabb. A küszöb a Short Fast-on −7,5 dB, és spreading-factor lépésenként 2,5 dB-lel javul, így a Long Fast-on −17,5 dB — ugyanaz az SNR más előbeállításon mást jelent. Lásd a [Jelerősségmérő](signal-meter) oldalt. Ha a kérésre válasz is érkezik, egy második blokk jelenik meg **Az útvonal visszafelé, hozzánk:** címmel.

| Mire figyelj | Mit jelent |
|------------------|---------------|
| Minden ugrás jó SNR-t mutat (zöld) | Egészséges útvonal — az üzenetek megbízhatóan áramlanak |
| Egy ugrás gyenge SNR-t mutat (narancs vagy piros) | Gyenge láncszem — ez a továbbítási szakasz törékeny |
| Sok ugrás (4+) | Hosszú útvonal — érdemes egy csomópontot úgy áthelyezni, hogy rövidüljön |
| Más útvonal újrapróbálkozáskor | A mesh alkalmazkodik — több útvonal van, ami redundanciát jelez |

Futtasd a traceroute-ot többször néhány perc alatt, megvárva a kérések közötti 10 másodperces várakozást. Ha az útvonal megváltozik, a mesh-nek vannak redundáns útvonalai, ami jól összekötött hálózatra utal. Ha egy továbbító nem rögzítette magát az útvonalban, az **Ismeretlen ugrás** néven jelenik meg.

#### Hibaelhárítás a Traceroute-tal

- **Nincs válasz** — A traceroute semmit nem kapott vissza. A célcsomópont lehet offline, hatótávon kívül, vagy másik csatornán. Ellenőrizd, hogy mindkét csomópont legalább egy csatornát közösen használ-e ugyanazzal a titkosítási kulccsal.
- **Sebességkorlát** — Az eszköz visszautasította a kérést, mert 10 másodpercenként csak egy traceroute-ot küld. A traceroute-gomb gyűrűje visszaszámol a következő engedélyezett kérésig.
- **A traceroute időtúllépés miatt megszakad** — Az útvonal túl hosszú lehet (meghaladja az ugrási korlátot), vagy egy továbbító csomópont torlódik. Próbáld meg növelni az ugrási korlátot a **Beállítások → LoRa** menüpontban.
- **A traceroute-térkép nem jeleníthető meg, mert a kiindulási vagy a célcsomópontnak nincs pozícióadata** — Az útvonal követve lett, de a végpontok valamelyike még soha nem osztott meg pozíciót.
- **Aszimmetrikus útvonalak** — Az A→B traceroute más útvonalon mehet, mint a B→A. Ez normális — a jelterjedés nem mindig szimmetrikus.

### Szomszéd-információ

A szomszéd-információ modul lehetővé teszi, hogy minden csomópont elküldje azoknak a csomópontoknak a listáját, amelyeket **közvetlenül hall** (egy ugrásra). Ha több csomópont megosztja a szomszédlistáját, összeállítható a teljes mesh topológiai térképe.

#### A szomszéd-információ bekapcsolása

1. Nyisd meg a **Beállítások → Modulkonfiguráció → Szomszéd-információ** menüpontot.
2. Kapcsold be a modult.
3. Állítsd be a **Frissítési időköz** értéket. Az alkalmazás elfogadja, amit beírsz; a firmware a saját minimumát érvényesíti, és az ennél kisebb értéket visszaállítja.
4. Kapcsold be az **Adás LoRa-n keresztül** beállítást. Ennek hiányában a szomszédlistád csak MQTT-re és ebbe az alkalmazásba megy, soha nem LoRa-n.

Ha be van kapcsolva és LoRa-n is adja, a csomópontod rendszeresen sugározza a szomszédlistáját. A szomszéd-információt engedélyező többi csomópont is ugyanezt teszi.

#### Szomszédadatok megtekintése

- Nyisd meg egy csomópont részletező képernyőjét, és keresd meg a **Szomszéd-információ** sort a **Telemetria** részben. A sor akkor jelenik meg, amikor az alkalmazás megkapta azon csomópont szomszédlistáját, vagy amikor a modul be van kapcsolva a csatlakoztatott csomópontodon. A kérés gombja friss listát kér a csomóponttól, és csak akkor látszik, ha a csatlakoztatott csomópontodon be van kapcsolva a modul, mert a firmware eldobja a szomszéd-információt olyan csomóponton, ahol ki van kapcsolva. A naplógomb a csomópont [Szomszéd-információ naplóját](node-metrics#szomszéd-információ) nyitja meg.
- Minden szomszédbejegyzés megmutatja a közvetlenül hallott csomópontot és annak jelminőségét.
- Több csomópont szomszédadatait összevetve értheted meg a teljes mesh topológiáját.

> ℹ️ **Megjegyzés:** A szomszéd-információ növeli a levegőidő-használatot, mert minden engedélyezett csomópont rendszeresen sugározza a szomszédlistáját. A firmware ezért nem fogad el 14400 másodpercnél (4 óra) rövidebb időközt; forgalmas mesh-eken hagyd az alapértelmezett 21600 másodperces értéken, vagy emeld ennél is magasabbra.

### A csomóponti lista mint felderítő eszköz

A csomóponti lista szűrése és rendezése önmagában is felderítő eszköz.

#### Új csomópontok keresése

- Rendezd **Utoljára hallva** szerint, hogy a legutóbb aktív csomópontok kerüljenek felülre.
- Kapcsold be az **Ismeretlenek mutatása** opciót, hogy lásd azokat a csomópontokat, amelyek megjelentek a mesh-en, de még nem küldték el a felhasználói adataikat — ezek gyakran újonnan bekapcsolt csomópontok.

#### Kapcsolat felmérése

- Rendezd **Ugrás távolság** szerint, hogy lásd, mely csomópontok érhetők el közvetlenül (0 ugrás), és melyek továbbítón keresztül.
- Rendezd **Távolság** szerint, hogy megtaláld a közeli csomópontokat, és ellenőrizd, elérhetők-e.
- Használd az **MQTT kizárása** opciót, hogy azokra a csomópontokra koncentrálj, amelyek LoRa-n érhetők el (nem internetes hídon keresztül).

#### Infrastruktúra-ellenőrzés

- Kapcsold ki az **Infrastruktúra kizárása** opciót, hogy lásd a Router, Router Late és Client Base csomópontokat.
- Ellenőrizd a jelminőségüket és az utoljára hallott idejüket, hogy lásd, egészségesek-e az infrastruktúra-csomópontjaid.

A szűrési és rendezési lehetőségek teljes leírását lásd a [Csomópontok](nodes) oldalon.

## Tippek a mesh-hálózat felfedezéséhez

- **Kezdd a traceroute-tal** — azonnali, gyakorlati információt ad egy konkrét útvonalról.
- **Kapcsold be a szomszéd-információt a kulcsfontosságú csomópontokon** — különösen a routereken, hogy képet kapj a gerinchálózatról.
- **Nézd meg a térképet** — a csomópontok pozíciója a [Térkép és útpontok](map-and-waypoints) oldalon, a jeladatokkal együtt segít megérteni, miért erősek egyes kapcsolatok, és miért gyengék mások.
- **Hasonlítsd össze a jelet időben** — a [Jelerősségmérő](signal-meter) útmutatóval értelmezd helyesen az SNR- és RSSI-értékeket.

## Kapcsolódó témák

- [Csomópontok](nodes) — a csomóponti lista, amelyet ezek a szkennelések töltenek fel
- [Térkép és útpontok](map-and-waypoints) — a felfedezett csomópontok földrajzi megjelenítése
- [Jelerősségmérő](signal-meter) — a szkennelés által jelentett SNR és RSSI értelmezése
- [Beállítások — Modulok és rendszergazdai funkciók](settings-module-admin) — a Mesh Beacon és a Szomszéd-információ modul beállítása
- [Üzenetek és csatornák](messages-and-channels) — egy talált mesh-hez való csatlakozás és a beszélgetés kezdése
