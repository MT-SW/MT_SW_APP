---
title: Üzenetek és csatornák
parent: Felhasználói útmutató
nav_order: 3
last_updated: 2026-12-30
description: Send and receive messages, manage channels, configure encryption, search conversations, and use quick chat, reactions, and message actions.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Üzenetek és csatornák

Az MT_SW két kommunikációs módot támogat: **csatornai üzeneteket** és **közvetlen üzeneteket**.

## Csatornák

A csatornák megosztott beszélgetési csoportok. Minden csomópont, amelyet ugyanazzal a csatornakulccsal állítottak be, olvashatja és küldhet üzenetet azon a csatornán.

### Alapértelmezett csatorna

Minden háló-csomópontnak van egy alapértelmezett **LongFast** csatornája. Egy jól ismert alapértelmezett kulccsal van titkosítva, így bárki olvashatja, aki ugyanazon a beállításon van.

### Csatornabiztonság

Minden csatornán van egy lakat ikon, amely mutatja, mennyire védett. Koppints az ikonra, hogy ugyanazt a magyarázatot lásd az alkalmazáson belül.

| Ikon | Jelentése |
|------|---------------|
| Zöld zárt lakat | A csatorna biztonságosan titkosított, 128 bites vagy 256 bites AES-kulccsal. |
| Sárga nyitott lakat | A csatorna nincs biztonságosan titkosítva — nincs rajta kulcs, vagy egy jól ismert egy bájtos kulcs van rajta —, és nem továbbít pontos helyzetet. |
| Piros nyitott lakat | Nincs biztonságosan titkosítva, és a csatorna pontos helyzeti adatokat továbbít. |
| Piros nyitott lakat figyelmeztető jelvénnyel | Nincs biztonságosan titkosítva, pontos helyzeti adatokat továbbít, és ezeket az adatokat MQTT-n keresztül feltölti az internetre. |

Önmagában a kulcshossz nem változtatja meg az ikont: a 128 bites és a 256 bites kulcs is a zöld lakatot mutatja.

> 🔒 **Biztonság:** Privát kommunikációhoz mindig állíts be egyedi PSK-t. Az alapértelmezett csatorna szándékosan nyitott, hogy az új felhasználók megtalálhassák a hálót — de minden érzékeny dologhoz hozz létre külön, titkosított csatornát.

### Csatorna hozzáadása

1. Csatlakozz a csomópontodhoz. A **Csatornák** sor szürke marad, amíg az alkalmazásnak nincs kapcsolata — lásd: [Kapcsolatok](connections).
2. Menj a **Beállítások** menübe, majd koppints a **Csatornák** pontra a **Konfiguráció** alatt.
3. Koppints a **+** gombra egy csatorna hozzáadásához. A szerkesztő az új bejegyzésen nyílik meg.
4. Add meg a csatorna nevét és a **PSK**-t, és döntsd el, hogy a csatorna használjon-e MQTT-felmenő és -lemenő adatforgalmat. Az új csatorna elnevezése automatikusan generál neked egy friss 256 bites kulcsot; a **PSK** melletti frissítés ikon másikat generál.
5. Koppints a **Mentés** gombra a szerkesztő bezárásához. A változás még csak a telefonodon van.
6. Koppints a csatornalista alján lévő **Küldés** gombra, hogy a változásokat a csomópontra írd. A **Mégse** gomb, vagy a képernyő elhagyása a **Küldés** gomb megnyomása nélkül, eldobja őket.
7. Nem kötelező: oszd meg a csatornákat azokkal, akiknek hozzáférésre van szükségük — lásd: [Csatornák megosztása és importálása](#csatornák-megosztása-és-importálása).

A meglévő csatornára koppintva ugyanez a szerkesztő nyílik meg, ahol megváltoztathatod a nevet, a PSK-t, az MQTT-felmenő és -lemenő adatforgalmat, valamint a helyzet pontosságát. Olyan csatornán, amely nincs biztonságosan titkosítva, a **Pontos helymeghatározás** le van tiltva, a pontosság csúszka pedig 15 bitnél áll meg. A 2.7.13-as vagy újabb firmware-en a szerkesztőben van egy **Némítás az eszközön** opció is, a saját csomópontodra és távoli adminisztrációnál. Ez elnémítja a csatorna hangjelzését, LED-jét és képernyőjelzéseit a rádión, valamint az értesítéseit minden hozzá csatlakozó alkalmazásban — a kritikus riasztás vagy a téged megemlítő üzenet kivételével. A harangkaraktert tartalmazó üzenet továbbra is megszólaltatja a rádió harangjelzéseit, ha azok be vannak kapcsolva. Az **Üzenetek** lapon egy ilyen csatorna a némítás ikont mutatja, az **Értesítések némítása** párbeszédablaka pedig azt írja, hogy a rádión némítva van. A megosztott csatornakód soha nem hordoz némítást, az importálás pedig megtartja azokat a némításokat, amelyeket az alkalmazás utoljára a csomópontodról olvasott be. A képernyő minden szerkesztése — hozzáadás, szerkesztés, törlés vagy a csatorna új sorrendbe húzása — a **Küldés** gombra vár, ugyanúgy.

### Csatornák megosztása és importálása

A **Csatornák** képernyőn koppints a **Csatornák megosztása** gombra, hogy QR-kódot és hivatkozást lásd a csomópontodon lévő csatornákhoz. Androidon a hivatkozás megosztása a QR-kódot képként is csatolja. Asztali gépen a **QR-kód mentése** PNG-ként menti a kódot, ahogyan egy olyan böngészőben is, amely nem tud szöveget megosztani. Mielőtt átadod, döntsd el, mit csináljon a kód a másik személy csomópontján:

- A **Csere** minden csatornát felülír az ő csomópontján a tiedekkel, és alkalmazza a te LoRa-beállításaidat.
- A **Hozzáadás** megtartja az ő csatornáit és LoRa-beállításait, és hozzáfűzi a tieidet.

Bluetooth-os Android-telefonon a párbeszédablak **Címke nyomtatása** gombja a kódot csatornacímkeként nyomtatja ki egy Niimbot D110 vagy B1 címkenyomtatón, ugyanúgy, ahogy a [kontakt névcímkeként nyomtatódik](nodes#névkártya-nyomtatása). A címke megnevezi az első csatornát, annak régióját és beállítását, és azt mondja, hogy a beolvasás hozzáad-e csatornákat vagy felülírja azokat. Azt a csatornakészletet, amelynek QR-kódja túl sűrű ahhoz, hogy a címkéről be lehessen olvasni, nem nyomtatja ki; kevesebb csatorna megosztásával nyomtathatsz.

Mások csatornáinak átvételéhez használd az importálás gombot ugyanazon a képernyőn: **Megosztott csatorna QR-kódjának beolvasása**, **Megosztott csatorna URL-jének megadása**, vagy NFC-s telefonon **Megosztott csatornák beolvasása NFC-n**. A **Csatornák importálása** párbeszédablak listázza a beérkező csatornákat. A **Csere** módban készült kód a **Csere** opcióval nyílik meg, a **Hozzáadás** módban készült kód csak a **Hozzáadás** opciót kínálja, és a **Csere** és **Hozzáadás** vezérlő csak a módot választja ki: a csomópontodon semmi nem változik, amíg meg nem koppintasz a **Csatornák cseréje** vagy a **Csatornák hozzáadása** gombra. Az a csatorna, amely üzeneteket továbbít MQTT-re vagy onnan, vagy megosztja a helyzetedet, ezt a saját sorában jelzi.

- A **Csere** eltávolítja a csatornákat a csomópontodról, majd felsorolja az összes LoRa-beállítást, amely változni fog. A küldést és fogadást érintő változások, például az adás kikapcsolása, az első helyen állnak, külön csoportban.
- A **Hozzáadás** megtartja a csomópontod csatornáit és LoRa-beállításait, engedi kiválasztani a beérkező csatornákat, és megmutatja, hány csatornahely van használatban. Ha a kiválasztás nem fér el, egy sor megmondja, hány új csatornát kell kivenned a kijelölésből. Csak akkor vehetsz ki a csomópontodon már meglévő csatornát a helyfelszabadításhoz, ha a csomópontod tele van, és ilyenkor egy piros sor mondja meg, hány csatornádat távolítják el. Az a beérkező csatorna, amelynek ugyanaz a neve, mint az egyik sajátodé, de más kulcsa van, a sorában meg van jelölve.

A cím, valamint a **Mégse** és a megerősítő gombok a lista görgetése közben is láthatók maradnak. Ha az importálás nem sikerül, például mert a csomópont lecsatlakozott, egy üzenet ezt megmondja, és van egy **Újra** gomb. Amíg az alkalmazás nem olvasta be a csomópontod csatornáit, a párbeszédablak ezt jelzi, és egyik megerősítő gomb sem nyomható meg.

Egy másik alkalmazásból az MT_SW-be megosztott csatornahivatkozás önmagában ugyanazt a **Csatornák importálása** párbeszédablakot nyitja meg. Minden más megosztott szöveg üzenetként nyílik meg, amelyet elküldhetsz.

### Archivált csatornák

A beszélgetés ahhoz a csatornához tartozik, amelyen folyt, nem ahhoz a helyhez, amelyet az a csatorna elfoglalt. Amikor egy csatorna kikerül a csomópontodról — újra beolvasol egy másik csatorna QR-kódját, lecseréled egy csatorna kulcsát, vagy megváltoztatod a modem-beállítást —, a beszélgetése **archiválódik**, nem törlődik, és nem olvad bele abba, ami a helyét átveszi.

Egy archivált beszélgetés:

- a **Csatornák** listában marad, azzal a névvel, amelyet a csatorna korábban viselt, a csomópontodon lévő csatornák alatt, egy előzmény ikonnal jelölve;
- megtartja a teljes üzenettörténetét, szokás szerint kereshetően;
- csak olvasható — nem küldhetsz, nem válaszolhatsz és nem reagálhatsz, mert a csatorna már nincs a csomóponton, amelyen küldeni lehetne, és nem kínálják megosztási célként;
- automatikusan visszatér, ha ugyanazt a csatornát újra hozzáadod, és az üzeneteit visszaviszi az élő helyre.

A modem-beállítás megváltoztatása szintén archiválja a csatornát: a beállítás része az alapértelmezett csatorna azonosságának, így a **LongFast** és a **MediumFast** különböző csatornák, bár sem a név, sem a kulcs nem változott. A régió megváltoztatása nem archivál semmit.

Archivált beszélgetés végleges törléséhez húzd balra a beszélgetéslistában, vagy érintsd és tartsd, majd töröld a műveletsávról.

## Közvetlen üzenetek

A közvetlen üzenetek (DM-ek) egy meghatározott csomópontnak mennek. Ha mindkét csomópont ismeri egymás nyilvános kulcsát, a csomópontod a másik csomópont nyilvános kulcsával titkosítja az üzenetet, így a hálón senki más nem olvashatja — még az sem, aki ugyanazon a csatornán van. Egy amatőr (Ham) csomópont sosem titkosít: a közvetlen üzenetei titkosítatlanul mennek ki, bárki olvashatja a hatótávolságon belül, és csak egy amatőr csomópont fogadja el őket.

Ha a csomópontod nem amatőr, már rendelkeznie kell a másik csomópont nyilvános kulcsával, mielőtt DM-et küldhet. A kulcsok a csomópontinformációban utaznak, amelyet a csomópontok rendszeresen közzétesznek, így a kulcs általában magától megérkezik, miután hallottál arról a csomópontról. Addig a csomópont, amelynek saját kulcspárja van — az alapértelmezett —, megtagadja a küldést ahelyett, hogy visszaesne csatornatitkosításra, és az üzenet a **Címzett kulcsa nem elérhető** feliratot mutatja.

A nyilvános kulcsos beszélgetés a felső sávjában titkosítás ikont visel. A zöld zárt lakat azt jelenti, hogy a közvetlen üzenetet nyilvános kulcsos titkosítás védi; a piros áthúzott kulcs azt jelenti, hogy a csomópont nyilvános kulcsa megváltozott, és már nem egyezik azzal, amelyet a csomópontod tárolt. Koppints az ikonra a részletekért. Ez az ikon a beszélgetés titkosítását írja le, ezért minden firmware-verzióban megtartja a lakatokat, és nem mutatja a csomóponttlistából ismert aláírt vagy ellenőrzött jelvényeket. Ha egy válasz csatornakulccsal érkezik nyilvános kulcsos titkosítás helyett, az ugyanabban a beszélgetésben marad, és a jelerősség-részletei mellett sárga nyitott lakat látszik; bárki, akinek megvan az a csatornakulcs, olvashatja. A részletekért nyomd meg hosszan az üzenetet.

### Közvetlen üzenet küldése

1. Nyisd meg az **Üzenetek** lapot, és válassz ki egy beszélgetést, vagy érintsd és tartsd a csomópontot a csomópontlistában, majd válaszd az **Üzenet** pontot.
2. Írd meg az üzenetet, és koppints a **Küldés** gombra.

Hardveres billentyűzeten az Enter elküldi az üzenetet, a Shift+Enter pedig új sort kezd. A képernyőn lévő billentyűzet Enter gombja mindig új sort kezd.

### A beszélgetéslista kezelése

Az **Üzenetek** lap listázza a beszélgetéseidet. Minden sor egy pillantásra mutatja, amit tudnod kell, és közvetlenül lehet vele dolgozni:

- **A nem elküldött piszkozatok megmaradnak.** Írj egy beszélgetésbe, és lépj ki küldés nélkül: a szöveg ott lesz, amikor visszatérsz. A sor az utolsó üzenet helyett `Piszkozat: …` feliratot mutat — a nem elküldött piszkozat az, amire a sor *téged* vár.
- **Olvasatlan jelvény.** Egy szám látszik a soron, amíg meg nem nyitod a beszélgetést.
- **Jobbra húzva némítasz** (újra húzva visszakapcsolod) és **balra húzva törölsz**. A húzással való némítás addig tart, amíg vissza nem kapcsolod. A törlés előbb megerősítést kér; a némítás egy **Visszavonás** gombos értesítést mutat. Ezek a némítások a telefon saját beállításai; a csomóponton némított csatorna a **Némítás az eszközön** kikapcsolásáig némítva marad a [csatorna-szerkesztőben](#csatorna-hozzáadása).
- **Érintsd és tartsd a kijelöléshez** egy vagy több beszélgetést, majd a műveletsávon használd a **Rögzítés**, **Olvasatlannak jelölés**, a némítás vagy a törlés gombot, hogy együtt kezeld őket. A műveletsáv némítása az **Értesítések némítása** ablakot nyitja meg, ahol **8 óra**, **1 hét** vagy **Mindig** közül választhatsz, vagy a **Némítás feloldása** lehetőséget. Ha a kijelölt beszélgetések mind már rögzítettek, a **Rögzítés** **Rögzítés feloldása** lesz. A rögzített beszélgetések rögzítő jelet viselnek, és a **saját szakaszuk** tetejére kerülnek.
- **Az (i) ikon a lista tetején** rövid útmutatót nyit: mit csinál a koppintás, az érintés-és-tartás és a húzás, hogyan kell némítani, és mit jelentenek a kézbesítési feliratok.
- **A némítási idők mindenhol azonosak:** 1 óra, 24 óra, 2 nap, 1 hét, 2 hét, 1 hónap vagy mindig (privát csevegések, csatornák és csatornán lévő eszköz). A régebbi 8 órás némítások addig működnek, amíg le nem járnak. A némított üzenetek is mentődnek; csak az értesítések és a hang kikapcsolt.
- **A lista Csatornákra és Közvetlen üzenetekre van bontva**, mindkettő összecsukható fejléccel és külön rendezve — így a rögzített közvetlen üzenet a saját szakaszán belül kerül feljebb, nem a Csatornák szakasz fölé.

### Beszélgetési buborékok

Android 11-től kezdve egy üzenetértesítés lebegő **buborékként** nyitható meg, amely bármi fölött megmarad, amit éppen csinálsz. Koppints az értesítés buborék ikonjára egy beszélgetés kiemeléséhez; az Android beszélgetésenként megjegyzi a döntést, a rendszer buborék-beállításai pedig azt szabályozzák, hogy egyáltalán felajánlják-e.

### Üzenetállapotok

Állapotcímke csak **a saját** küldött üzeneteid alatt jelenik meg (a mástól érkezett üzenetek nem mutatnak állapotcímkét):

| Állapot | Jelentése |
|-------|---------|
| Küldés… | Sorba állítva, vagy már átadva a csomópontodnak, de még nem dőlt el, sikerült-e. A két szakasz ugyanazt a szöveget használja, de az ikon és a szín változik a haladással — sárga feltöltő felhő, amíg sorban áll, kék nyíl, amint a csomópontod megkapta |
| Megérkezett a címzetthez | Visszaigazolás érkezett egy közvetlen üzenetre |
| Megérkezett a címzetthez · igazolt | A legerősebb megerősítés. A visszaigazolás olyan bizonyítékot hordozott, amelyet csak a címzett tudott előállítani. 2.8.1-es vagy újabb firmware kell hozzá |
| A kézbesítési bizonyíték sikertelen | Valami visszaigazolta az üzenetet a kulcs nélkül, amelyet csak a címzett birtokol, így a visszaigazolás nem mutatja, hogy a címzett megkapta |
| Eljutott a hálóhoz | Csatornai adásnál az üzenet eljutott a hálóhoz (az adásoknak nincs címzettenkénti visszaigazolásuk) |
| Továbbítva, a címzett nem erősítette meg | Közvetlen üzenetnél, figyelmeztető színnel jelölve — az üzenetet továbbították, de még nem érkezett vissza visszaigazolás |
| Útvonal az SF++ láncon… | Az Store & Forward Plus Plus lánc továbbítja/pufferelja |
| Megerősítve az SF++ láncon | Az SF++ láncon keresztül megerősített kézbesítés |
| Hiba | A kézbesítés sikertelen — koppints az állapotra a konkrét okért (lásd: [Kézbesítési hibák](#kézbesítési-hibák)) |

Koppints a saját küldött üzenet alatti állapotra a kézbesítési részletek megnyitásához. Sikertelen üzenetnél, vagy olyan közvetlen üzenetnél, amely a **Továbbítva, a címzett nem erősítette meg** állapotot kapta, válaszd az **Újraküldés** lehetőséget, hogy újra elküldd. Az üzenet megtartja a helyét a beszélgetésben, az állapota pedig újraindul. Az **Újraküldés** nem kínálkozik a **Csatorna/kulcs eltérés** vagy az **Az üzenet túl nagy a küldéshez** hibánál, amelyeket egy második próbálkozás nem javít, és archivált beszélgetésben sem.

Ugyanez a párbeszédablak megnevezi a továbbító csomópontot: csatornaüzenetnél azt a csomópontot, amely továbbította, közvetlen üzenetnél pedig azt, amely a visszaigazolást küldte vissza, például **Visszaigazolást továbbította Ridge (0x5A)**. A csomag a továbbító csomópont azonosítójának csak az utolsó bájtját hordozza, így a név az alkalmazás legjobb egyezése az általa ismert csomópontok között, és tévedhet. Nincs sor, ha nem rögzítettek továbbítót, ha a visszaigazolás egyenesen a címzettől érkezett vissza, vagy ha a csomópontod MQTT-n kapta meg. Az a visszaigazolás, amely egy MQTT-hídon ment át, majd LoRa-n jutott a csomópontodhoz, az utolsó LoRa-továbbítóját nevezi meg, ha a csomópontod 2.7.5-ös vagy újabb firmware-t futtat.

### Kézbesítési hibák

Ha egy üzenet nem kézbesíthető, a hibajelző megmutatja, mi történt:

| Hiba | Jelentése | Mit tegyél |
|-------|---------|------------|
| Nincs útvonal | Nincs út a célcsomópontig | A címzett lehet offline, vagy a háló hatótávolságán kívül. Próbáld később, vagy közelebb menj. |
| Nincs rádióinterfész | Nincs elérhető rádióinterfész a küldéshez | Ellenőrizd, hogy a csomópontod csatlakozva és elérhető. |
| Nem sikerült a hálóhoz kézbesíteni | Az újrapróbálkozások elfogytak. Ugyanaz a címke három mögöttes okot takar — a továbbító elutasítja (NAK), egyszerű időtúllépés, és az újraküldések elfogyása. Az az üzenet, amelyet egy továbbító már visszaigazolt, megtartja az **Eljutott a hálóhoz** vagy a **Továbbítva, a címzett nem erősítette meg** állapotot, amikor az újraküldések elfogynak | Menj közelebb, javítsd a jelet, vagy várj, amíg a körülmények javulnak. Koppints a hibára a konkrét okért. |
| Sebességkorlátozva | A háló lefojtja a küldést, mert túl gyorsan küldesz | Várj, mielőtt újra küldesz. |
| Nincs engedély | A címzett elutasította a kérést | Ellenőrizd, hogy a megfelelő csatornád és kulcsaid vannak-e ahhoz a csomóponthoz. |
| A címzettnek szüksége van a kulcsodra | A közvetlen üzenet titkosítása nem fejeződhetett be, mert a másik csomópontnak még nincs meg a nyilvános kulcsod | Cseréljetek csomópontinformációt — a kulcs ezzel utazik. Gyakori az első DM egy új kapcsolatnak. |
| A címzett kulcsa nem elérhető | Nincs meg a címzett nyilvános kulcsa | Várd meg, amíg megérkezik a csomópontinformációja, vagy kérd meg, hogy közzétegye. |
| Nem sikerült titkosított üzenetet küldeni | A titkosítás sikertelen volt ehhez a közvetlen üzenethez | Ellenőrizd, hogy mindkét csomópont kicserélte a kulcsokat, és kompatibilis firmware-en vannak. |
| A rendszergazdai munkamenet lejárt | Egy távoli adminisztrációs munkamenet időtúllépést kapott | Nyisd meg újra a távoli csomópont beállításait egy új munkamenet indításához. |
| A rendszergazdai kulcs nincs engedélyezve | A célcsomópont nem fogadja el az adminisztrátori kulcsodat | Ellenőrizd, hogy az adminisztrátori kulcs mindkét csomóponton egyezik. |
| Csatorna/kulcs eltérés | A célcsatorna/kulcs nem egyezik | Ellenőrizd, hogy mindkét csomópont ugyanazt a csatornát és PSK-t használja. |
| Az üzenet túl nagy a küldéshez | Az üzenet meghaladja a maximális adatméretet | Rövidítsd le az üzenetet, és próbáld újra. |
| Nincs válasz az alkalmazástól | Az alkalmazás vagy a bővítmény nem válaszolt a kérésre | Próbáld újra, vagy ellenőrizd a célalkalmazás vagy modul állapotát. |
| Adási ciklus korlát | Elérte a régiós adásidő-korlátot | Várd meg, amíg az adási ciklus ablaka visszaáll. |
| Érvénytelen kérés | Hibás vagy érvénytelen kérés | Próbáld újra az alkalmazás frissítése vagy újraindítása után, ha ez megmarad. |

> 💡 **Tipp:** A legtöbb kézbesítési hiba magától megoldódik. Ha egy csomópont időnként elérhető, a háló újrapróbálkozik. Tartós **Nincs útvonal** hibánál ellenőrizd, hogy a köztes útválasztó csomópontok elérhetők-e.

## Üzenetfunkciók

### Gyorscsevegés

Előre beállított üzenetek a gyors kommunikációhoz, akkor hasznosak, ha a gépelés nehézkes (kesztyű, kis képernyő, sürgős helyzet):

- A gyorscsevegés sor addig el van rejtve, amíg be nem kapcsolod. Nyiss meg egy beszélgetést, koppints a felső sáv túlcsordulás menüjére, majd koppints a **Gyorscsevegés menü megjelenítése** lehetőségre. A **Gyorscsevegés menü elrejtése** újra eltünteti a sort.
- A sor egy beépített bejegyzést tartalmaz: a 🔔 riasztó harangot. Ez egy riasztóüzenetet fűz hozzá, amelyben harangkarakter van, és a támogató kliensek riasztásként jelölik meg. A sor minden más gombját te hoztad létre.
- A saját bejegyzéseidet ugyanabból a túlcsordulás menüből adhatod hozzá, szerkesztheted, átrendezheted és törölheted — koppints a **Gyorscsevegés beállításai** pontra.

![Gyorscsevegés beállítás](../../assets/screenshots/messages_quick_chat.png)

Minden gyorscsevegés-bejegyzésnek van egy **Név** mezője — a gomb felirata, legfeljebb öt karakter, nagybetűs, és a szövegből automatikusan kitöltődik — és az **Üzenet**, amelyet hordoz. Egy kapcsoló dönti el, mit csinál a gomb koppintása. Az új bejegyzés a **Azonnali küldés** állapotból indul, így a koppintás azonnal elküldi az üzenetet; kapcsold ki a kapcsolót, és a felirat **Hozzáfűzés az üzenethez** lesz, ami a szöveget a beviteli mezőbe teszi, hogy előbb szerkeszthesd.

![Új gyorscsevegés párbeszédablak névvel, üzenettel és azonnali küldés kapcsolóval](../../assets/screenshots/messages_edit_quick_chat.png)

### Üzenetek keresése

A keresés egy beszélgetés teljes előzményére kiterjed, a csevegőképernyőről:

1. Nyiss meg egy beszélgetést (csatornát vagy közvetlen üzenetet).
2. Koppints a **keresés ikonra** a felső sávban.
3. Írj az **Üzenetek keresése…** mezőbe. A keresés gépelés közben fut, az adott beszélgetés összes mentett üzenetében.
4. A **N / M** találatszámlálóval és az **előző / következő nyilakkal** ugorj a találatok között, amelyek ki vannak emelve a beszélgetésben.

![Üzenetkereső sáv találatszámlálóval és előző/következő nyilakkal](../../assets/screenshots/messages_search_bar.png)

A keresés azon a beszélgetésen belül marad, amelyből megnyitottad, és nem ér el más csatornákat vagy kapcsolatokat. A telefonodon tárolt üzenetekben keres, így offline is működik.

### Üzenetszűrő

A beszélgetés túlcsordulás menüjéből elérhető az üzenetszűrő is, amely elrejti azokat az üzeneteket, amelyek a megadott szavakat tartalmazzák. Az **Üzenetszűrő** megnyitja a beállításait, a **Megjelenítés (N szűrt)** megmutatja, mit rejtett el ebben a beszélgetésben, a **Szűrő kikapcsolása itt** pedig csak ebben a beszélgetésben kapcsolja ki. A szólista beállításához lásd: [Beállítások — Modulok és adminisztráció](settings-module-admin).

### Üzenetbuborékok

Az üzenetek csevegési buborékokban jelennek meg — az elküldött üzenetek jobbra, a fogadottak balra. Minden buborékon látszik a feladó, az időbélyeg és a kézbesítési állapot. A válaszokat tartalmazó üzenetek a válasz fölött az eredeti üzenet idézett előnézetét mutatják.

### Szöveg formázása

Az üzenetek támogatják az egyszerű, soron belüli **Markdown** formázást. A fogadott üzenetek a stílust a szintaxis-karakterek nélkül jelenítik meg:

| Típus | Szintaxis | Így jelenik meg |
|------|------------|------------|
| Félkövér | `**bold**` | **félkövér** |
| Dőlt | `*italic*` | *dőlt* |
| Áthúzott | `~~strike~~` | ~~áthúzott~~ |
| Soron belüli kód | `` `code` `` | fix szélességű `kód` |
| Hivatkozás | `[label](https://example.com)` | koppintható **címke** |

Írás közben fókuszálj az üzenetmezőre, és írj be legalább három karaktert, hogy a beviteli mező alatt megjelenjen a **formázó eszköztár**. Jelölj ki szöveget, és koppints egy stílusra a köré tekeréséhez (újra koppintva eltávolítod); kijelölés nélkül a stílus egy üres párt szúr be, a kurzorral a jelölők között. A hivatkozás gomb egy URL megadására szolgáló párbeszédablakot nyit. Gépelés közben a mező a formázott szöveget mutatja, de a küldött üzenet továbbra is tartalmazza a Markdown karaktereit.

A formázás szó szerinti karakterként utazik a hálón, ugyanazokkal a bájtokkal, amelyeket az Apple-kliens küld. A Markdownt nem támogató kliensek (régebbi alkalmazások, sima firmware-kliensek) a nyers `**`/`~~` karaktereket mutatják. Az URL-ek, e-mail-címek és telefonszámok akkor is automatikusan hivatkozássá válnak, ha nem használsz Markdownt.

### Megemlítések

Írás közben írj `@`-t egy csomópont megemlítéséhez — a választó a beírás közben egyező kapcsolatokat javasol. Egy fogadott üzenetben a megemlítés kiemelt chipként látszik a csomópont nevével; koppints rá, hogy egyenesen a csomópont részletoldalára ugorj.

### Reakciók

Emodzsival reagálj az üzenetekre:
- **Érintsd és tartsd** az üzenetet — vagy kétszer koppints rá —, hogy a buborék fölé gyors reakciósáv emelkedjen. A sáv megnyitása nem küld semmit.
- A sáv balról ezeket tartalmazza: **További üzenetműveletek** (a három pont), **További reakciók** (hozzáadás), majd a leggyakrabban használt emodzsik, a leggyakrabban használt a hozzáadás gomb mellett.
- Koppints egy emodzsira a sávban az elküldéshez; a **További reakciók** gomb a teljes választót nyitja meg, vagy a sávon kívülre koppintva elveted az elküldés nélkül. A reakció valódi hálócsomag, így csak akkor megy ki, amikor kiválasztasz egy emodzsit.
- A reakciók a buborék alatt jelennek meg
- Több felhasználó is reagálhat ugyanarra az üzenetre
- Reagálhatsz a saját üzeneteidre vagy másokéra is
- Tartsd nyomva a reakciójelvényt ugyanennek a sávnak a megnyitásához
- Koppints a reakciójelvényre, hogy lásd, ki reagált. A fogadott reakció megnevezi a továbbító csomópontot, a saját reakciód kézbesítési részletei pedig ugyanúgy nevezik meg a továbbítót, ahogyan az elküldött üzenetnél

![Emodzsi-reakciójelvények egy üzenet alatt](../../assets/screenshots/messages_reaction.png)

A reakciók kevesebb hálósávszélességet használnak, mint a teljes szöveges üzenetek.

### Válaszadás

**Húzd az üzenetet jobbra**, hogy válaszolj rá — a szerkesztő az üzenet idézésével nyílik meg.
A válaszküszöb átlépésekor a művelet aktiválódik; ha előtte engeded el, visszapattan, és semmi nem megy el.
A válasz a műveletlapon is megvan, amelyet úgy érsz el, hogy érintesz és tartasz, majd megkoppintod a **További üzenetműveletek** pontot.

### Napelválasztók

Az üzenetek napokra vannak csoportosítva. Minden nap első üzenete fölötti elválasztó a két legutóbbi napra **Ma** vagy **Tegnap** feliratot, a régebbiekre pedig a dátumot írja ki.

### Ugrás a legújabbhoz

Ha visszagörgetsz egy beszélgetésben, megjelenik egy ugrás-a-legújabbhoz vezérlő. Amikor üzenetek érkeznek, miközben felfelé görgetsz, a legutóbbi feladó nevét mutatja, és hozzáadja a többi olvasatlan üzenet számát. Ez a szám üzenetek számát jelenti, nem embereket — egy embertől érkező öt olvasatlan üzenet **+4** formában jelenik meg a neve mellett.

### Üzenetműveletek

Érintsd és tartsd vagy kétszer koppints egy üzenetre a gyors reakciósáv megnyitásához, majd koppints a **További üzenetműveletek** pontra (a sáv túlcsordulás ikonja), hogy megnyisd a műveletlapot. Az emodzsisor a lap tetején fut végig — ott vannak a reakciók. Alatta az **Aláírva · ellenőrizve** jelenik meg azon az üzeneten, amelynek aláírását a csomópontod a feladó kulcsával ellenőrizte, a **Kézbesítés igazolva**, a **Kézbesítési bizonyíték sikertelen** vagy a **Kézbesítési bizonyíték nincs ellenőrizve** pedig akkor, ha a te üzenetedre érkezett visszaigazolás kézbesítési bizonyítékot hordozott. Ezt követi az üzenet időbélyege és kézbesítési állapota, a fogadott üzenetnél pedig az a csomópont, amely hozzád továbbította, például **Továbbította: Ridge (0x5A)**. Nincs továbbító, ha az üzenetet közvetlenül a feladótól hallottad, vagy ha a csomópontod MQTT-n kapta. Az MQTT-hídon átment, majd LoRa-n a csomópontodhoz érkezett üzenet az utolsó LoRa-továbbítóját mutatja, ha a csomópontod 2.7.5-ös vagy újabb firmware-t futtat. Ezután ezek a műveletek érhetők el:

- **Válasz** — idézd az üzenetet a válaszodban
- **Másolás** — az üzenet szövegének másolása a vágólapra
- **Fordítás** — egy fogadott üzenet fordítása az eszköz nyelvére, és váltás az eredeti és a lefordított szöveg között (csak a Google Play buildben; eszközi fordítást használ). Az első fordítás egy adott nyelvre egyszeri nyelvi modell letöltését kéri, és megmondja a méretét; a letöltés befejezése után fordít. Ha a letöltés nem sikerül, vagy az üzenet már a te nyelveden van, az alkalmazás ezt megmondja, ahelyett hogy fordítana
- **Kijelölés** — többes kijelölés indítása, hogy több üzenettel együtt dolgozhass
- **Ennek az eszköznek az üzeneteinek némítása ezen a csatornán** — (csak csatornákon, nem a saját üzeneteiden) válassz egy némítási időt a listából. Az üzenetek továbbra is mentődnek és láthatók; csak az értesítések és a hang kikapcsolt, és csak azon az egy csatornán. A némított eszköz neve mellett egy kis hangszóró-ikon jelenik meg, a menüpont pedig **Ennek az eszköznek a némításának feloldása ezen a csatornán** lesz. A némítás túléli az alkalmazás újraindítását
- **Törlés** — az üzenet eltávolítása erről a telefonról. A beszélgetés bármely üzenetén működik, a sajátodon vagy másén is, és nem törli azt mások csomópontjáról vagy telefonjáról

### Üzenetprioritás

Az alkalmazás minden általad írt üzenetet ugyanazzal az alapértelmezett prioritással küld — nincs vészhelyzeti vagy riasztási szint, amit választhatnál, és az alkalmazásban semmi nem emeli a közvetlen üzenetet a csatornai adás fölé. A kettő közötti sorrendet a firmware dönti el, nem itt. (Az alkalmazás a saját belső forgalmának egy részét, például az adminisztrációs és útvonalkövetési csomagokat megbízhatónak vagy háttérforgalomnak jelöli, de ezt nem te szabályozod az üzenetszerkesztőben.)

### Üzenetkorlátok

- **Maximális hossz:** 200 bájt (ASCII szövegnél nagyjából 200 karakter)
- A 200 bájtos korlát az alkalmazáson belüli szerkesztőre vonatkozik — maga a háló adatkorlátja 233 bájt, így más feladóktól érkező üzenetek (például App Functions) kissé hosszabbak lehetnek
- **Sebességkorlátozás:** A háló biztosítja az adásidő igazságosságát; nagy üzenetmennyiség lefojtható
- **Kézbesítés:** Az üzenetek automatikusan újraküldésre kerülnek, ha nem érkezik visszaigazolás

## Bevált gyakorlatok

- Csoportos egyeztetéshez használj csatornákat
- Személyes, privát kommunikációhoz használj közvetlen üzeneteket
- Tartsd rövidre az üzeneteket — a háló sávszélessége korlátozott
- Állíts be titkosítást az érzékeny kommunikációhoz

## Kapcsolódó témák

- [Csomópontok](nodes) — koppints egy csomópontra közvetlen üzenet indításához
- [Beállítások — Rádió és felhasználó](settings-radio-user) — csatornatitkosítás és beállítások konfigurálása
- [MQTT](mqtt) — csatornaüzenetek összekötése az internettel
- [Csatornakonfiguráció](https://meshtastic.org/docs/configuration/radio/channels) — részletes csatornabeállítások a meshtastic.org oldalon
