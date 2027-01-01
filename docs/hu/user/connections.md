---
title: Csatlakozások
parent: Felhasználói útmutató
nav_order: 2
last_updated: 2027-01-01
description: Connect your phone, desktop or browser to a mesh node over Bluetooth, USB, TCP/IP or WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Csatlakozások

Az MT_SW több átviteli módot támogat, hogy a telefonod vagy a számítógéped és egy csomópont között kommunikálhass.

## Bluetooth (BLE)

A Bluetooth Low Energy az alapértelmezett és leggyakoribb kapcsolódási mód Androidon.

### Eszköz párosítása

1. Kapcsold be a csomópontot. A legtöbb csomópont már az indulás után hirdetni kezdi magát Bluetoothon, ezért nincs külön párosító mód, amit be kellene állítani. A színes érintőképernyős csomópontokon Bluetooth ki van kapcsolva, ezért először a csomópont saját képernyős menüjéből kapcsold be.
2. Nyisd meg az alkalmazást, és lépj a **Csatlakozás** fülre.
3. Koppints a **Bluetooth-eszközök keresése** gombra. A közeli mesh-csomópontok megjelennek a listában.
4. Válaszd ki a csomópontodat a listából.
5. Az Android párosítást kér. Ha a csomópontodnak van képernyője, azon hatjegyű PIN-kód látszik. Ezt írd be az Android párbeszédablakba. Ha a csomópontnak nincs képernyője, a PIN-kód `123456`.

![Bluetooth-eszközök keresése, a listában egy megtalált csomóponttal](../../assets/screenshots/connections_bluetooth_scan.png)

### Csatlakozás QR-kódról vagy NFC-címkéről

Egyes csomópontok csatlakozási kóddal érkeznek, amely egy címkén van nyomtatva, vagy a csomópont képernyőjén jelenik meg. Olvasd be a telefon kamerájával, vagy nyisd meg a **Csatlakozás** fülön lévő lebegő gombot, koppints a **Csatlakozási kód QR-kódjának beolvasása** lehetőségre, és irányítsd a kamerát a kódra. Ugyanez a gomb a URL-ként beillesztett linket is elfogadja. A kód NFC-címkéről is jöhet: tartsd a telefont olyan címkéhez, amelyen a `meshtastic://meshtastic/connections` alakú link van, vagy a gombról előbb válaszd az **NFC-s csatlakozási kód beolvasása** lehetőséget. Az alkalmazás megkérdezi, csatlakozzon-e, és megmutatja a csomópont címét, valamint a párosító PIN-kódot, ha a kód tartalmazza. Koppints a **Csatlakozás** gombra, az alkalmazás átmásolja a PIN-kódot, és elvégzi a párosítást. Android 16-ig az alkalmazás maga írja be a PIN-kódot, és ha az Android ezt nem engedi, a párosító ablak kéri tőled; Android 17-en a párosító ablak kéri, és te illeszted be. MT_SW-beállítás: ha bekapcsoltad a felső sávban az importmenüt (Beállítások, MT_SW funkciók), ugyanez a menü a **Csatlakozás** fül tetején lévő plusz gomb lesz a lebegő gomb helyett. iPhone/iPad-en a menü kamerával olvas (az iOS kéri a kamera engedélyét), vagy URL-ként fogadja a linket; NFC-címkék ott nem érhetők el.

A beolvasott kód, ha nem mesh csatlakozási kód, vagy olyan címet tartalmaz, amelyet az alkalmazás nem tud használni, ezt írja ki: „Ez a kód nem mesh csatlakozási kód.”, és nem csatlakozik semmihez. Hálózati címhez kell a gazdagép, USB-címhez pedig a portnév. Az a PIN-kód a kódban, amely nem hatjegyű szám 100000 és 999999 között (így nem kezdődhet nullával), figyelmen kívül marad, és a párosítás a szokásos módon kéri majd.

A csatlakozott csomóponthoz tartozó kapcsolódási kód létrehozásához koppintson a kapcsolati kártyán a **Címke nyomtatása** gombra. A Niimbot D110 vagy B1 címkenyomtatón kapcsolódási címkét nyomtat, ugyanúgy, ahogy egy [kapcsolat névkártyaként nyomtatódik](nodes#printing-a-name-tag), a csomópont nevei a kód mellett, a SCAN TO CONNECT sáv alatt, minden címkehosszon. Az alsó sor megmutatja, hogyan jön létre a kapcsolat beolvasással (Bluetooth, Wi-Fi vagy Ethernet, ha a kód tartalmaz PIN-t, a „PIN” jelzéssel), és ahol elfér, hozzáadja a csomópont azonosítóját; a B1 kártyáján a csomópont azonosítója külön sorban áll, 70 mm-es címkéje pedig a rövid név alatt mutatja, hogyan jön létre a kapcsolat beolvasással, a csomópont azonosítója pedig az alsó sávban van. A gomb Bluetooth-os Android telefonon jelenik meg, Bluetooth-on vagy hálózaton csatlakozott csomóponthoz; az USB-kapcsolathoz nincs megosztható kód.

> 🔒 **Biztonság:** Ha a csomópont Bluetoothon van csatlakoztatva, és rögzített, 100000 és 999999 közötti PIN-kóddal párosít, a kód tartalmazza ezt a PIN-kódot, és bárki, aki beolvassa a címkét, párosíthat a csomóponttal. A nyomtatási lapon kapcsold ki az **PIN-kód nyomtatása** lehetőséget, ha csak a címet akarod kinyomtatni. A PIN-kódot sosem nyomtatjuk ki szövegként, és az alkalmazás sosem állítja be és nem változtatja meg. Hálózaton csatlakoztatott csomóponthoz, vagy olyanhoz, amely véletlen PIN-kóddal vagy PIN-kód nélkül párosít, PIN-kód nélküli kód készül.

A párosítási mód megváltoztatásához, vagy ha be szeretnéd kapcsolni a Bluetootht olyan csomóponton, amelyen kikapcsolva érkezett, nyisd meg a **Beállítások → Eszközkonfiguráció → Bluetooth** menüpontot. Lásd: [Beállítások — Eszköz és felhasználó](settings-radio-user). További információ: [Bluetooth-konfiguráció](https://meshtastic.org/docs/configuration/radio/bluetooth) a meshtastic.org oldalon.

Az átviteli-választóval, vagyis a kapcsolatkártya alatti szegmentált gombsorral válts a Bluetooth, a Hálózat és az USB átvitel között (egyszerre mindig csak egy aktív):

![Csatlakozások képernyő az átviteli-választóval: Bluetooth, Hálózat és USB](../../assets/screenshots/connections_transport_filters.png)

Olyan hardveren, amelyen nincs Bluetooth LE, a választóból hiányzik a **Bluetooth**, és olyan hardveren, amelyen nincs USB-gazda, hiányzik az **USB**. Ha a **Hálózat** az egyetlen megmaradt átviteli mód, a választó el van rejtve.

> 💡 **Tipp:** Ha a csomópontod nem jelenik meg, ellenőrizd, hogy nincs-e már csatlakoztatva másik telefonhoz, vagy hatótávolságon kívül van-e.

A képernyő megnevezi azt, ami az alkalmazás oldalán blokkolja a keresést, és mellé írja a megoldást:

| Amit látsz | Mit jelent |
|---|---|
| Kártya, amely a **Közeli eszközök** engedélyét kéri | Az engedély nincs megadva. A **Engedély megadása** gomb kéri; ha az Android már nem kérdez, a gomb **Beállítások megnyitása** lesz. |
| **A Bluetooth ki van kapcsolva** | Az adapter le van tiltva — a kártya megnyitja a Bluetooth-beállításokat. |
| **A Bluetooth-keresés helyszolgáltatást is igényel** | Csak Android 11 és régebbi verziókon: az engedély megvan, de a rendszer helyszolgáltatás kapcsoló ki van kapcsolva. |
| Nincs kártya, és a fejléc alatt **Nem láttunk Bluetooth-eszközt** | Az alkalmazás oldalán semmi sem blokkolja a keresést. A csomópont hatótávolságon kívül van, ki van kapcsolva, vagy már másik helyen csatlakozik. |

A magyarázat a kártyán van, nem a keresés gombján: ha egyszer már elutasítottad, a **Bluetooth-eszközök keresése** gombra koppintva az Android újra közvetlenül kérdez.

### Kapcsolat állapota

A **Csatlakozás** fül ikonja a navigációs sávban színnel mutatja a kapcsolat állapotát:

| Ikon | Állapot | Leírás |
|------|---------|--------|
| 🟢 | Csatlakoztatva | Aktív kapcsolat a csomóponttal. A jelvény mutatja a használt átvitelt: Bluetooth, Wi-Fi vagy USB |
| 🟠 | Csatlakozás folyamatban | Csatlakozás, a csomópont konfigurációjának és csomóponti listájának betöltése, vagy újracsatlakozás megszakadás után, visszaszámlálással a következő próbálkozásig |
| 🔴 | Nincs csatlakoztatva | Nincs aktív kapcsolat, vagy az alkalmazás hiba után abbahagyta a próbálkozást. Koppints a **Csatlakozás** gombra az újrapróbálkozáshoz |
| 🟡 | Eszköz alszik | Az energiatakarékos csomópont elaludt, és megszakította a Bluetooth-kapcsolatát. Az alkalmazás vár, hogy felébredjen és újracsatlakozzon, ez nem hiba |

Ez a négy állapot, amelyet az alkalmazás kezel. Az „Eszköz alszik” állapot energiatakarékos beállításoknál normális, és nem igényel beavatkozást.

Csatlakozás közben a státuszjelző mutatja az aktuális állapotot — a kísérlet félbeszakításához koppints a **Csatlakozás megszakítása** gombra:

![Csatlakozási állapot](../../assets/screenshots/connections_connecting.png)

Az állapotsor azt mondja meg, melyik lépés tart éppen: csatlakozás az eszközhöz, majd a konfigurációja és csomóponti listája betöltése. Az fél másodpercnél rövidebb lépés kimarad, és nem villan fel. Megszakadás után visszaszámlál a következő próbálkozásig. A **Kapcsolódásra vár** azt jelenti, hogy az alkalmazás más része használja a kapcsolatot, például firmware-frissítés USB-n keresztül; a kapcsolat akkor indul, amikor ez befejeződik. Ha egy próbálkozás nem sikerül, alatta egy sor megmondja, miért:

| Üzenet | Mit tegyél |
|---|---|
| Eszköz nem található | Kapcsold be a csomópontot, és menj közelebb. |
| Nem sikerült csatlakozni | Válaszd le a csomópontot minden más alkalmazásról és eszközről. Ellenkező esetben menj közelebb, vagy felejtsd el a csomópontot a Bluetooth-beállításokban, és párosítsd újra. |
| Az eszköz párosítást igényel | Párosíts, amikor a rendszer kéri, a csomópont képernyőjén látható PIN-kóddal, vagy rögzített PIN-kóddal, ha van beállítva. |
| Az eszköz megtagadta a kapcsolatot | Általában hiányzó párosítás: próbáld újra, és amikor kéri, add meg a PIN-kódot. |
| A párosítás nem sikerült | Ellenőrizd a PIN-kódot, és párosíts újra. |
| A kapcsolat megszakadt | Menj közelebb. Az alkalmazás folyamatosan újrapróbálkozik. |
| A Bluetooth ki van kapcsolva | Kapcsold be. Android 11 és régebbi verziókon az üzenet a helyszolgáltatásra is utal, mert a keresés ott ehhez kötött. |

A platform saját hibaszövege az alkalmazás naplójába kerül, nem a kártyára.

Csatlakozás után a kapcsolatkártya mutatja a csomópont nevét és firmware-verzióját, a Bluetooth-os jelerősségét, valamint a LoRa-modempréset és a régiót, például „Long Range - Fast · United States”. Egyedi modembeállítás esetén a préset helyett az **Egyedi** látszik. A préset sorára koppintva megnyílik a LoRa képernyő.

Ha még nincs csomópont kiválasztva, a kapcsolatkártya ezt írja: **Nincs kiválasztott eszköz**. Ahol nincs mit listázni, a fejléc alatt ez áll, egy tippel:

| Panel | Mit mutat |
|---|---|
| Bluetooth | **Nem láttunk Bluetooth-eszközt**, és az „Ellenőrizd, hogy az eszköz hatótávolságon belül van.” Keresést a fejlécből indíthatsz. |
| Hálózat | **Nem láttunk hálózati eszközt**, és az „Ellenőrizd, hogy ugyanahhoz a hálózathoz csatlakozol-e, mint az eszköz.” Csak akkor látszik, ha még semmi nem került felfedezésre, és a **Legutóbbi hálózati eszközök** üres. Alatta marad az **Eszköz hozzáadása kézzel…** gomb. |
| USB | **Nem találtunk USB-eszközt**, és a „Csatlakoztass eszközt USB-adatkábellel a soros használathoz.” Böngészőben: **Nincs soros eszköz hozzáadva**, a **Soros eszköz hozzáadása…** gombra mutatva. |

### Bluetooth hibaelhárítás

- **A csomópont nem található:** Kapcsold ki, majd vissza a Bluetootht. Android 11 és régebbi verziókon ellenőrizd azt is, hogy a rendszer helyszolgáltatása be van-e kapcsolva. Ezek a verziók ezek nélkül nem adnak keresési eredményt.
- **A Bluetooth-keresés nem tudott elindulni:** Próbáld újra, és ha megismétlődik, kapcsold ki, majd be a Bluetootht.
- **A kapcsolat megszakad:** Menj közelebb a csomóponthoz, és nézd meg, nincs-e interferencia.
- **A párosítás nem sikerült, vagy nem fejeződött be:** Ellenőrizd, hogy meg van-e adva a **Közeli eszközök** engedély, majd párosíts újra.
- **A párosítást elutasították:** Felejtsd el az eszközt az Android Bluetooth-beállításaiban, és próbáld újra.
- **Ismételt próbálkozás után sem sikerül stabil kapcsolatot létrehozni:** Az alkalmazás három sikertelen kézfogás után abbahagyta az újrapróbálkozást. Az a csomópont, amely itt folyamatosan hibázik, általában újracsatlakozáskor összeomlik. Kapcsold ki és be a csomópontot, majd a **Csatlakozás** fülön koppints rá, hogy új próbálkozást indíts.

## USB soros

Az USB-kapcsolat vezetékes alternatíva, asztali géphez hasznos, vagy ha a Bluetooth nem elérhető.

### Beállítás

1. Csatlakoztasd a csomópontot a telefonhoz USB-adatkábellel. A csak töltő kábelekben nincsenek adatvezetékek, és az ilyen kábelen lévő csomópont soha nem jelenik meg a listában.
2. Az alkalmazás USB-engedélyt kér. Koppints az **Engedélyezés** gombra.
3. A kapcsolat automatikusan létrejön.

> ℹ️ **Megjegyzés:** Az USB-kapcsolathoz Android-eszközön OTG-támogatás szükséges.

### USB hibaelhárítás

- **Az USB-engedélyt megtagadták:** Húzd ki a csomópontot, majd dugd vissza. Újracsatlakozáskor az Android újra kérdez.
- **Nincs csomópont a listában:** Ellenőrizd, hogy a kábel adatot visz-e, nem csak áramot, és hogy a telefon támogatja-e az OTG-t.

## TCP/IP (hálózat)

Egyes mesh-csomópontok támogatják a Wi-Fi/Ethernet kapcsolatot, így TCP-alapú kapcsolat jöhet létre a helyi hálózaton. Először a csomópontot kell a hálózatodra kötni. Csatlakozz hozzá Bluetoothon vagy USB-n, nyisd meg a **Beállítások → Eszközkonfiguráció → Hálózat** menüpontot, és a **Wi-Fi-beállítások** alatt kapcsold be a **WiFi engedélyezése** opciót, majd add meg az **SSID**-t és a **Jelszó** mezőt. A Hálózat képernyő csak olyan csomópontoknál jelenik meg, amelyek hardvere támogatja a Wi-Fi-t vagy az Ethernetet. Amint a csomópontnak van címe, térj vissza, és csatlakozz hozzá hálózaton keresztül.

### Csatlakozás hálózaton keresztül

1. Ellenőrizd, hogy a csomópont ugyanazon a helyi hálózaton van-e, mint a telefonod vagy a számítógéped.
2. A **Csatlakozás** fülön válaszd a **Hálózat** lehetőséget az átviteli-választóban.
3. Válaszd ki a csomópontot kétféleképpen:
   - **Hálózati eszközök keresése**: kapcsold be, hogy automatikusan megtalálja azokat a csomópontokat, amelyek magukat hirdetik a helyi hálózaton (mDNS / `_meshtastic._tcp`). A talált eszközök megjelennek a listában; koppints rá a csatlakozáshoz.
   - **Eszköz hozzáadása kézzel…**: add meg a csomópont IP-címét (vagy gazdagépnevét) és portját (alapértelmezett: `4403`), vagy egy `ws://` vagy `wss://` URL-t a WebSocketen keresztüli eléréshez (lásd lent).
4. A korábban használt hálózati címek a **Legutóbbi hálózati eszközök** alatt maradnak az újracsatlakozáshoz (tartsd lenyomva egy címet az eltávolításhoz).

### WebSocket

Az a csomópont, amelynek firmware-je kiszolgálja a WebSocket telefonos API-t, a `/api/v1/ws` címen válaszol. A kiadott firmware ezt még nem szolgálja ki. Add meg a címét URL-ként, például `ws://192.168.1.50` vagy `wss://meshtastic.local:9443`. Az útvonal alapértelmezetten `/api/v1/ws`, a portot pedig az URL tartalmazza, ezért a portmező nem használt. A csomópontok önaláírt tanúsítványt használnak, amelyet az alkalmazás nem fogad el megbízhatónak, ezért Androidon és asztali gépen `ws://`-sel csatlakozz.

Ha a csomópontnál a `/api/v1/ws` címen nincs semmi, az alkalmazás azt írja, hogy a firmware még nem támogatja a WebSocket-kapcsolatokat, és frissíteni kell a firmware-t, vagy TCP-n kell csatlakozni. Ha más okból utasítja el a kapcsolatot, vagy a címnek más az útvonala, az alkalmazás azt írja, hogy ellenőrizd, az útvonal `/api/v1/ws`-e, és hogy a csomópont firmware-jében van-e WebSocket API. Az alkalmazás nem fogad el WebSocket-címet a `4403` porton, a csomópont TCP API-ján, és nem fogad el olyan címet sem, amelynek a séma nem illik a porthoz: `ws://` a `443` vagy `9443` porton, ahol a firmware TLS-t szolgál ki. Azok a címek, amelyek csak a séma vagy a gazdagép betűinek nagyságában térnek el, vagy alapértelmezett portban (`80` a `ws://`-hez, `443` a `wss://`-hez), ugyanarra az eszközre mutatnak.

A hálózati felfedezés mDNS-t használ, amely csak akkor működik, ha a telefon és a csomópont ugyanazon az alhálózaton van. Ha a telefon egyáltalán nincs Wi-Fi-n, az alkalmazás figyelmeztet, hogy a hálózati keresés nem talál semmit. Android 17-től kezdve az alkalmazásnak a **Helyi hálózati engedély** kell ahhoz, hogy elérje a csomópontot a saját Wi-Fi-d hálózatán, nem csak a felfedezéshez, így a cím kézi beírása nem kerüli meg a megtagadott engedélyt. Ezt a Hálózat panel kártyájáról vagy a **Beállítások** **Engedélyek** részéből add meg. Nyilvános címen lévő vagy VPN-en át elért csomóponthoz nincs szükség engedélyre.

### Mikor használd a TCP-t

- A csomópont ugyanazon a helyi hálózaton van
- Szimulált csomóponttal való teszteléshez
- Olyan környezetben, ahol a Bluetooth interferencia-problémákkal küzd

### Wi-Fi-beállítás mPWRD-OS-hez

A **Beállítások → Wi-Fi-beállítás mPWRD-OS-hez** egy külön, szűkebb eszköz. Wi-Fi-hitelesítő adatokat küld Bluetoothon, kizárólag **mPWRD-OS** eszközöknek, a saját protokolljukon keresztül. Hétköznapi mesh-csomópont Wi-Fi-jét nem állítja be. Androidon, asztali gépen és weben érhető el.

1. Nyisd meg a képernyőt, és várj, amíg az alkalmazás Bluetoothon keres, majd koppints az eszközödre a listában. Minden sor mutatja az eszköz nevét és jelerősségét, valamint a Bluetooth-címét, ha a platform megadja (Android, és Linux-on az asztali gép). macOS-en, iOS-en és böngészőben a platform elrejti a címet, ezért névvel válassz. Koppints az **Újrakeresés** gombra, ha az eszköz nem szerepel a listában. Böngészőben az **Eszköz kiválasztása** megnyitja a böngésző saját listáját.
2. Ha a link címmel nevez meg egy eszközt, a címet és először a **Csatlakozás** és **Mégse** gombokat mutatja. Hasonlítsd össze a címet az eszközön lévővel, majd koppints a **Csatlakozás** gombra. Ha a platform nem ad meg címeket, a link nem használható: a képernyő ezt megmondja, és neked kell kiválasztanod az eszközt.
3. Koppints a **Hálózatok keresése** gombra, majd válassz egy hálózatot az **Elérhető hálózatok** közül, vagy kapcsold be a **Rejtett hálózat** opciót, és írd be a nevet a **Hálózat neve (SSID)** mezőbe.
4. Add meg a **Jelszó** mezőt, és koppints az **Alkalmazás** gombra.
Amikor az eszköz csatlakozik a hálózathoz, a képernyő megjeleníti az **Eszköz csatlakoztatva** üzenetet az **IP-címével** (**IP nem elérhető**, ha nem jelentett címet), valamint egy **Eszköz beállításának befejezése** kártyát az alapértelmezett bejelentkezési adatokkal és egy **SSH-kliens megnyitása** gombbal. SSH-n jelentkezz be, ha meg szeretnéd változtatni az alapértelmezett felhasználónevet és jelszót.

Ha a keresés a **Nem találtunk hálózatot** üzenettel áll le, vagy teljesen meghiúsul, menj közelebb az eszközhöz, és keress újra. Ha a **Wi-Fi-konfiguráció alkalmazása sikertelen** üzenet jön, ellenőrizd a jelszót, és próbáld újra.

## Az első csatlakozás után

A csatlakoztatottság nem egyenlő azzal, hogy tudsz adást küldeni.

A csomópont gyárilag nincs LoRa-régióhoz rendelve, és addig nem ad, amíg nem állítasz be egyet. Amikor először csatlakozol egy ilyen csomóponthoz, az alkalmazás vezetett beállítást nyit, a **Csatlakozás** fülön pedig az **Állítsd be a régiót** kártya látszik, amely ismét megnyitja. A beállítás egy bevezetővel indul (**Tovább**, vagy **Most nem** a kilépéshez), és négy választáson visz végig, mielőtt összefoglalót kapsz:

1. **Régió.** Keress a listában arra a régióra, ahol vagy. Az alkalmazás azt javasolja, amely a nyelvi és régió-beállításaidnak megfelel; erősítsd meg, vagy válassz másikat. A **Tovább** addig nem érhető el, amíg nincs régió kiválasztva.
2. **Préset.** A modemprofil határozza meg a mesh hatótávolságát és sebességét, és mindenki ugyanazt használja a meshen. A **Mentés** egyszerre írja ki a régiót és a presetet. 2.8-nál régebbi firmware-nél a csomópont mentés után újraindul, és a beállítás attól folytatódik, hogy újra csatlakozik.
3. **Név.** Add meg azokat a neveket, amelyeket mások látnak a csomóponti listáikban és a térképeiken. Ha a firmware támogatja, az oldalon megjelenik egy **Állapotüzenet** is. A **Mentés** a neveket írja ki, a **Kihagyás** mentés nélkül tovább visz. Engedéllyel rendelkező operátorok kihagyják ezt az oldalt.
4. **Közeli meshek.** A [Mesh-jeladó](discovery#mesh-beacon) modullal rendelkező csomóponton kapcsold be a **Jeladók figyelése** opciót, hogy meghívókat kapj a közeli meshektől, majd koppints a **Csatlakozás** vagy a **Csatorna hozzáadása** gombra arra, amelyről hallottál.

A beállítás csak a csatlakoztatott csomópontra ír, és csak amíg a kapcsolat fennáll. Ha bezárod a beállítást, az alkalmazás nem nyitja meg újra magától ugyanannak a csomópontnak. Miután a régió be van állítva, a kártya már nem látszik. A **Beállítások** képernyőn a saját csomópontodhoz tartozó sor a régió beállításáig **Eszköz beállítása**, utána **Eszköz-beállítások szerkesztése** feliratot mutat.

Ha a régió be van állítva, a fül akkor is figyelmeztet, ha a csomópont csak fogadásra képes: egy **Adás letiltva** kártya jelenik meg, ezen ez áll: „Ez az eszköz tud fogadni, de LoRa-n nem küld semmit.” Koppints rá, hogy megnyisd a LoRa képernyőt, és újra kapcsold be az **Adás engedélyezése** opciót. A be nem állított régió már önmagában leállítja az adást, ezért az alkalmazás ezt említi először, és a régió beállításáig visszatartja az adás-kártyát.

Ezek a kártyák csak azon csomópontnál jelennek meg, amelyhez éppen csatlakozol, ha az nincs felügyelt módban, és a beállításai írhatók.

További információ: [Beállítások — Eszköz és felhasználó](settings-radio-user#lora-konfiguráció).

### Átlátszó mód

Az átlátszó módban lévő csomópont egy másik program, például a meshtasticd eszközja. Nyers LoRa-kereteket ad át annak a programnak, és mást nem csinál, ezért az üzenetküldés, a pozíciók, a csomópont-frissítések és a távoli adminisztráció nem működnek az alkalmazásból.

Ha olyan csomóponthoz csatlakozol, amelyen az átlátszó mód be van kapcsolva, az alkalmazás egy értesítést mutat két lehetőséggel:

- **Kikapcsolás** törli az átlátszó módot, és minden más LoRa-beállítást úgy hagy, ahogy volt. Ezzel leáll minden gazdagép, amely a csomópontot eszközként használja. Az alkalmazás sikert jelent, amint a csomópont visszaigazolja, hogy a beállítás ki van kapcsolva. Ha a csomópont még mindig bekapcsoltként jelzi, vagy nem válaszol, az értesítés ezt megmondja, és felajánlja az **Újrapróbálkozás** gombot.
- **Bekapcsolva hagyás** bezárja az értesítést. Az **Az átlátszó mód be van kapcsolva** kártya a **Kapcsolatok** fülön marad a kapcsolat teljes ideje alatt; koppints rá, hogy újra megnyisd az értesítést. Az értesítés legközelebb is megjelenik, amikor csatlakozol a csomóponthoz.

Amíg az átlátszó mód be van kapcsolva, az üzenetszerkesztő helyén egy sor áll, amely szerint a küldés ki van kapcsolva, és az újraküldés vagy reakció ugyanezzel az indokkal el van utasítva. Az értesítésben beírt válasz is el van utasítva, és az értesítés megmondja az okát.

A beállítást a **Beállítások → LoRa** képernyőn is megváltoztathatod, a **Haladó** kártyán, a csatlakoztatott csomópontnál. Ott is ugyanúgy megerősítődik a kikapcsolás: az értesítés visszaolvassa a beállítást, és jelzi az eredményt. A bekapcsolás is megerősítődik: a mentés akkor fejeződik be, amikor a csomópont jelzi, hogy az átlátszó mód be van kapcsolva. Az átlátszó módot nem támogató firmware figyelmen kívül hagyja a beállítást, és a mentés ezt megmondja.

A csatornák cseréje hivatkozásból vagy QR-kódból, illetve konfigurációs fájl importálása a csomóponton hagyja az átlátszó módot úgy, ahogy van.

## Adaptív értesítések

Android 16-tól kezdve a **Beállítások**-ban közvetlenül az információs szakasz felett van egy **Adaptív értesítések** sor (az alkalmazás értesítéskezelése mellett). Ez egyetlen általad választott dolgot tesz az állapotsávba és a szolgáltatási értesítésbe:

- **Mesh-állapot:** mindent a csomópontodról — a kapcsolatot, hány csomópont van online, az olvasatlan üzeneteket, az akkumulátort, az üzemidőt, a csatorna terhelését és az adásidőt, a forgalmat (küldött, fogadott, hibás, duplikált, továbbított), a zajszintet, valamint a hardver terhelését: processzor (CPU), RAM, flash, PSRAM és a Wi-Fi jelerősségét (amit a csomópont jelent). Az állapotsáv az online csomópontokat mutatja, például `5/12`.
- **Csomópont követése:** a kiválasztott csomópont akkumulátorát, jelét, szerepét, csatornaterhelését és adásidejét, forgalmát, valamint processzor- és memóriaterhelését (amit az a csomópont legutoljára küldött), azt, mikor hallottad utoljára, az ugrásainak számát és a csomóponttól mért távolságát. Az állapotsáv a csomópont akkumulátorát mutatja, vagy azt, hogy mennyi ideje hallottad, ha nem jelent akkumulátort. A csomópontot listából választhatod ki, előbb a kedvencek, utána a legutóbb hallottak szerint, vagy név szerint kereshetsz.

Koppints a sorra, hogy elindítsd az egyik módot, átválts a másikra, vagy leállítsd. Egyszerre csak egy fut, és alapból ki van kapcsolva, amíg el nem indítod. A csomópont részleteiben a **Követés az adaptív értesítésekben** azonnal elkezdi a csomópont követését.

Amíg fut, a sor leírja, mit mutat, és van egy **Leállítás** gombja. A szolgáltatási értesítésen is van egy **Adaptív értesítések leállítása** művelet. Bármelyik leállítja, és a eszköz csatlakoztatva marad; az értesítés visszatér a szokásos kapcsolati állapotra és mesh-statisztikára.

Megszakadt kapcsolat esetén a követés tovább fut, és a csomópont visszatérésig a kapcsolat állapotát mutatja. A kapcsolat bontása, a csomópont váltása, valamint a követett csomópont törlése vagy figyelmen kívül hagyása leállítja. Ha a sor azt mondja, hogy az adaptív értesítések ki vannak kapcsolva az alkalmazásnál, az Android hagyományos értesítésként mutatja, amíg a rendszerbeállításokban engedélyezed.

## Újracsatlakozás

Az alkalmazás indításkor az utoljára kiválasztott csomóponthoz csatlakozik újra. Átviteli módot bármikor válthatsz a **Csatlakozás** fülön.

Egy csomópont egyszerre csak egy WebSocket-kapcsolatot szolgál ki. Ha egy másik alkalmazás átveszi („Egy másik alkalmazás átvette ennek a eszköznek a WebSocket-kapcsolatát”), vagy a csomópont túl nagy üzenet miatt zárja le, az alkalmazás nem csatlakozik újra magától, még akkor sem, ha a hálózat visszatér. Ha vissza szeretnéd venni, csatlakozz újra a **Csatlakozás** fülről.

A kapcsolat bontásához koppints a **Csatlakozás** fülön lévő bontás gombra:

![Kapcsolat bontása a csomópontról](../../assets/screenshots/connections_disconnect.png)

## Gyorsbeállítások csempe

Androidon hozzáadhatsz egy **MT_SW_APP** csempét a Gyorsbeállításokhoz: húzd le az értesítési sávot, koppints a szerkesztés (ceruza) gombra, és húzd a csempét a helyére.

- **Csatlakoztatva** — a csempe be van kapcsolva, és a csomópont rövid nevét mutatja. Koppints rá a bontáshoz, ugyanúgy, mint a **Csatlakozás** fül bontás gombja.
- **Csatlakozás folyamatban** — a csempe be van kapcsolva, és ezt írja: „Csatlakozás”. Koppints rá a megszakításhoz.
- **Nincs csatlakoztatva** vagy **Eszköz alszik** — a csempe ki van kapcsolva. Koppints rá, hogy újracsatlakozz az utoljára kiválasztott csomóponthoz.
- **Nincs kiválasztott eszköz** — koppints a csempére, hogy megnyisd a **Csatlakozás** fület, és válassz egy csomópontot.

A bontás elfelejti a kiválasztott csomópontot, ezért bontás után a csempe a **Csatlakozás** fület nyitja meg. Ha az Android nem engedi, hogy az alkalmazás a háttérben csatlakozzon újra, a csempe helyette megnyitja az alkalmazást, és onnan indul a kapcsolat. Zárolt telefonon a csempe előbb kéri a feloldást.

## Asztali csatlakozások

Asztali gépen (Linux/macOS/Windows) az alkalmazás támogatja:
- **Bluetooth (BLE)** — a Kable könyvtáron keresztül; működik macOS-en, Linuxon és Windowson
- **USB soros** — az elsődleges vezetékes kapcsolat
- **TCP/IP** — hálózatra csatlakoztatott csomópontokhoz, vagy [WebSocket](#websocket) `ws://` URL-lel

Platformspecifikus részletekért és billentyűparancsokért lásd: [Asztali alkalmazás](desktop).

## Webes csatlakozások

A webalkalmazás a böngésző saját Bluetooth- és soros API-ján, valamint hálózaton a [WebSocket](#websocket) felett éri el az eszközt, ezért a kínálat a böngészőtől függ:

| Átvitel | Működik ezekben |
|---|---|
| Bluetooth | Chrome, Edge és Opera Windowson, macOS-en, ChromeOS-en és Androidon. Linuxon a Chrome-hoz a `chrome://flags/#enable-experimental-web-platform-features` kell. |
| USB soros | Chrome, Edge és Opera számítógépen. |
| Hálózat | Minden böngészőben, olyan csomóponthoz, amely kiszolgálja a WebSocket telefonos API-t. A böngésző nem tud TCP-kapcsolatot nyitni a `4403` porton. |

A választó csak azokat az átviteli módokat mutatja, amelyek ebben a böngészőben elérhetők, és egy kártya megnevezi, mi hiányzik, és melyik böngésző támogatja. A Firefoxnak és a Safarinak nincs Bluetoothja és soros portja, ezért csak a **Hálózat** lehetőséget kínálják.

- **Bluetooth:** a **Bluetooth-eszközök keresése** megnyitja a böngésző eszközválasztóját. Ha ott egy csomópontot választasz, az a kiválasztás, és az alkalmazás azonnal csatlakozik. Ha a csomópont párosítást igényel, a rendszer kéri a PIN-kódját: a csomópont képernyőjén lévőt vagy a rögzített PIN-kódot.
- **USB soros:** a böngésző csak azokat a portokat listázza, amelyeket ennek a webhelynek engedélyeztél, ezért a csatlakoztatott csomópont magától nem jelenik meg. A **Soros eszköz hozzáadása…** megnyitja a böngésző portválasztóját, szűrve azokra az USB-soros chipekre és kártyákra, amelyeket a mesh-csomópontok használnak, és a kiválasztott portra csatlakozik. A **Összes soros port megjelenítése…** szűrés nélkül nyitja meg. Az ismert kártya névvel jelenik meg, például RAK4631, a többi portot chipje vagy USB-azonosítója alapján mutatja.
- **Hálózat:** az **Eszköz hozzáadása kézzel…** `ws://` vagy `wss://` URL-t vagy csupasz gazdagépet fogad el. A csupasz gazdagép a `443` vagy `9443` porton (amelyeken a firmware TLS-t szolgál ki) `wss://`-sel, a `80` porton `ws://`-sel csatlakozik; minden más porton `wss://`-et használ, ha maga az oldal `https://`-en lett megnyitva, és egyébként `ws://`-et. A meshtasticd-n a `9443` portot használd: a sima `HTTPPort` csak magán a csomóponton hallgat, hacsak nincs beállítva a `HTTPBindAll`. Az IPv6-cím szögletes zárójelbe kerül, például `[fd00::1]`. Böngészőben nincs hálózati keresés. Egy `wss://` címhez előbb el kell fogadni a csomópont tanúsítványát: nyisd meg egy fülön a `https://`-t és a csomópont címét és portját, például `https://192.168.1.50:9443`, és fogadd el a figyelmeztetést. A Chrome először kérdezi, hogy engedélyezed-e a helyi hálózati hozzáférést, amikor `https://`-en megnyitott oldal először ér el egy csomópontot; egyes böngészők ilyen oldalról blokkolják a `ws://` címet, ezért ott használj `wss://`-et. A böngésző nem mondja meg az oldalnak, miért nem sikerült a WebSocket, ezért az alkalmazás üzenete felsorolja, mit ellenőrizz a megpróbált címhez.

## Kapcsolódó témák

- [Első lépések](onboarding) — az első indítás beállítása és engedélyei
- [Beállítások — Eszköz és felhasználó](settings-radio-user) — Bluetooth-, régió- és hálózati konfiguráció
- [Üzenetek és csatornák](messages-and-channels) — első üzenet küldése, amint a csomópont csatlakozott
- [Csomópontok](nodes) — lásd, ki más van a meshedben
- [Asztali alkalmazás](desktop) — asztali csatlakozási részletek
- [Támogatott eszközök](https://meshtastic.org/docs/hardware/devices) — a kompatibilis csomópontok teljes listája a meshtastic.org oldalon
