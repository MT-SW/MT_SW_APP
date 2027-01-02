---
title: Firmware-frissítések
parent: Felhasználói útmutató
nav_order: 13
last_updated: 2026-12-18
description: Update your node's firmware over Bluetooth, Wi-Fi, or USB — OTA process, version channels, pre-flight checks, and recovery.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Firmware-frissítések

Tartsd naprakészen a mesh-csomópontodat a legfrissebb firmware-rel az új funkciókért, a hibajavításokért és a biztonsági fejlesztésekért.

## Frissítések keresése

1. Nyisd meg a csatlakoztatott csomópont **Beállítások** menüjét, és a **Speciális** alatt koppints a **Firmware-frissítés** pontra. A bejegyzés csak az OTA-képes csomópontoknál jelenik meg.
2. A képernyő egy kártyával nyílik meg az eszközödről: képe és neve, az általa futtatott firmware, és az, hogy a kiválasztott kiadás hogyan viszonyul hozzá: **Naprakész**, **A X verzió elérhető**, vagy **A X verzió régebbi, mint ez a firmware**, ha a telepítés visszaminősítené az eszközt. A kártyán a **Speciális** a PlatformIO-célt és az architektúrát mutatja, támogatási célra.
3. A kártya alatt válassz egy kiadási csatornát. A kiválasztott kiadás jegyzetei a **Frissítés** gomb alatt vannak. Az újabb verzió azonnal legfelül van és alapból ki van választva, az MT_SW_FIRMWARE-nél is, a kiadás új lapkái pedig az alkalmazás frissítése nélkül megjelennek a listában.

![Az eszközkártya, amelyen frissítés érhető el](../../assets/screenshots/firmware_radio_card.png)

Az alkalmazás azt is jelzi, ha a csatlakoztatott csomópont a legutóbbi stabil kiadás mögött jár. A **Csatlakozás** fülön egy **Firmware-frissítés érhető el** kártya jelenik meg, amely megnevezi a telepített és a stabil verziót, egy értesítés pedig csomópontonként és kiadásonként egyszer ugyanezt mondja. A gombja **Frissítés**, ha az alkalmazás a jelenlegi kapcsolaton keresztül tud frissíteni, és megnyitja a Firmware-frissítés képernyőt a kiválasztott stabil kiadással. Ha nem tud, a gomb **MT_SW_APP Flasher megnyitása** feliratú.

## Frissítési módszerek

A Firmware-frissítés képernyő a módszert a csomópont csatlakozási módjából választja ki. A **Frissítés** gombján a módszer ikonja látszik: Bluetooth, Wi-Fi vagy USB.

| Kapcsolat | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Hálózat | — | Wi-Fi OTA | — |
| USB | USB-fájlátvitel | — | USB-fájlátvitel |

Ahol a táblázatban nincs módszer, a képernyő azt mondja, hogy ezen a kapcsolaton nem támogatott a firmware-frissítés. Csatlakozz másképp, vagy használd a [webes flasher](https://flasher.meshtastic.org) eszközt.

### OTA (levegőn keresztüli frissítés) Bluetoothon

Ez a leggyakoribb frissítési mód Android-felhasználóknak:

> ⚠️ **Figyelmeztetés:** A firmware-frissítés megszakítása azt okozhatja, hogy a csomópont nem tud elindulni. Tartsd közel a telefont vagy a számítógépet, és mindkét eszköz legyen áramellátás alatt, amíg a frissítés be nem fejeződik.

1. Győződj meg róla, hogy a csomópont Bluetoothon csatlakozik.
2. Lépj a Firmware-frissítés képernyőre.
3. Válaszd a **Stabil**, **Alfa**, **Éjszakai** vagy **Helyi fájl** lehetőséget, majd a kívánt firmware-verziót.
4. Nézd meg a **Frissítés előtt győződj meg róla, hogy:** listát a gomb felett: az eszköz töltve van vagy csatlakoztatva van a hálózatra, a telefon vagy a számítógép közel marad hozzá, és az alkalmazás nyitva marad, amíg be nem fejeződik. Wi-Fi-n a második sor ezt mondja: „a telefon vagy a számítógép és az eszköz ugyanazon a hálózaton marad”, USB-n: „a kábel csatlakoztatva marad”.
5. Koppints a **Frissítés** gombra. A frissítés azonnal elindul. Ha az **Eszköz törlése frissítés közben** be van kapcsolva, előbb a **Törlés és frissítés?** kérdés jön. A **Helyi fájl** esetében a gomb **Helyi fájl kiválasztása** lesz, és megnyitja a fájlválasztót.
6. Várd meg a frissítés befejezését. A képernyő megnevezi az aktuális lépést: **Az eszköz előkészítése**, **Firmware küldése**, majd **Az eszköz újraindítása**. Amíg az alkalmazás az eszközzel beszél, a **Részletek** megmutatja, mit csinál éppen.

![A frissítés gomb feletti ellenőrzőlista](../../assets/screenshots/firmware_checklist.png)

![Firmware küldése, az átvitel előrehaladásával](../../assets/screenshots/firmware_sending.png)

Amíg a frissítés letöltődik, feldolgozódik, feltöltődik vagy ellenőrződik, a képernyő bekapcsolva marad. Frissítés közben, a bootloader-ellenőrzést is beleértve, a rendszer vissza gombja vagy gesztusa, valamint a felső sávban lévő nyíl **Leállítod a frissítést?** kérdést tesz fel, a **Leállítás** és a **Folytatás** gombokkal. A frissítés közben lévő csomópont frissítési módban marad, amíg be nem fejezed vagy helyre nem állítod. A **Chirpy Hop lejátszása** gombra is koppinthatsz, hogy elindíts egy rövid futós játékot: koppintásra ugrasz, lefelé húzva guggolsz. A frissítés folyamata látszik a játék fölött, a vissza gombbal pedig a frissítési képernyőre térsz vissza. Amikor a frissítés befejeződik vagy hibázik, a játék leáll, és felajánlja a **Vissza a frissítéshez** gombot. A legjobb pontszámod ezen az eszközön marad meg.

![Firmware-frissítések keresése](../../assets/screenshots/firmware_checking.png)

Egyes kártyák olyan bootloader-rel érkeznek, amely nem tud Bluetooth-frissítést fogadni. Ezeknél a képernyő indulás előtt figyelmeztető kártyát mutat, és ahol van, tippet ad a kártyához. A **Ne mutassa újra ehhez az eszközhöz** ezt a csomópontra elrejti. Ha egy eredeti nRF bootloader korlátozza a feltöltés sebességét, a képernyő ezt feltöltés közben, és a sikeres képernyőn is megmondja, egy linkkel a Meshtastic nRF52 Bootloaderhez, amely a Bluetooth-frissítéseket sokkal gyorsabbá teszi.

#### Eszköz törlése frissítés közben

Ahol az alkalmazás felajánlja, az **Eszköz törlése frissítés közben** kapcsoló a frissítés gomb fölött jelenik meg. Ez frissítésenként külön bekapcsolandó, és sosem jegyzi meg.

| Módszer | Mit csinál a törlés |
|---|---|
| BLE / Wi-Fi OTA | Gyári állapotba állítja az eszközt, miután a frissítés ellenőrzése megtörtént. Minden beállítás és a Bluetooth-párosítás törlődik. |
| USB | Teljesen törli az eszköz flash-memóriáját, majd a kiválasztott firmware-t nulláról telepíti. |

Helyi firmware-fájlhoz vagy helyreállító frissítéshez nem kínálják; az USB-törlés az alábbi karbantartási sorrendet futtatja (Androidon és asztali gépen). USB-n csak nRF52- és RP2040-csomópontoknál kínálják, és ha az alkalmazás nem tud biztonságosan törölni, a kapcsoló letiltott állapotban, az okkal együtt látszik. Utána az eszközt újra be kell állítani — és újra párosítani.

### Ismeretlen hardver: a típus kiválasztása

Ha az alkalmazás nem tudja megállapítani, milyen hardverről van szó (házi készítésű kártya / PRIVATE_HW, vagy kapcsolat nélkül választott port vagy eszköz), a frissítési képernyő **ESP32**, **nRF52** és **RP2040** gombokat mutat. A választás dönti el, melyik telepítőt használja; utána a saját fájlodat választod ki. Az a típus, amelyet a jelenlegi kapcsolaton nem lehet flashelni, szürke. Minden verzió (kábellel, ahol a rendszer támogatja). Kapcsolat nélkül a gombok csak akkor jelennek meg, ha a modelllista végén a **Nincs a listán (házi készítésű vagy más)** lehetőséget választod. A kérdés és ez a bejegyzés csak a helyi fájllal jelenik meg, mert egy ilyen kártyához nincs letölthető semmi.

### ESP32 Bluetoothon, kapcsolat nélkül az alkalmazással

Egy működő ESP32, amely nincs csatlakoztatva az alkalmazáshoz, kiválasztható a Bluetooth-eszközlistában („Más eszköz” fül), megadható a modellje, és fájllal flashelhető. Az alkalmazás ekkor közvetlenül elküldi az eszköznek az OTA-mód parancsot, és a fájlt Bluetoothon írja ki.

Ez csak akkor működik, ha az eszközön már van OTA-partíció (ez azon múlik, hogyan telepítették; az alkalmazás ezt nem tudja megváltoztatni). Enélkül az eszköz elutasítja, és semmi nem változik. Felügyelt módban lévő eszközön sem működik. Ha nincs OTA-partíció, csatlakoztasd az eszközt kábellel, és végezz teljes telepítést az alkalmazásban (gyári / teljes fájl, vagy a saját teljes fájlod a terjesztésünkből). A teljes telepítés törli a beállításokat, a csatornákat és a kulcsokat, ezért előbb készíts mentést az adataidról. Utána az OTA-partíció megvan.

### OTA Wi-Fi-n (hálózatra csatlakoztatott ESP32)

Ha egy ESP32-csomópont Bluetooth helyett hálózaton van csatlakoztatva, az alkalmazás a **Wi-Fi OTA** lehetőséget kínálja, amely ugyanazt a frissítést TCP-n küldi:

1. Csatlakozz a csomóponthoz hálózaton keresztül (lásd: [Csatlakozások](connections)).
2. Nyisd meg a Firmware-frissítés képernyőt, és válassz egy verziót.
3. Koppints a **Frissítés** gombra. Tartsd a csomópontot és a telefont vagy számítógépet ugyanazon a hálózaton az egész átvitel alatt.

A Wi-Fi OTA az ESP32 alkalmazás-képet, vagyis egy `.bin` fájlt telepít, nem az USB-frissítés által használt `.uf2`-t. Az alkalmazás a kiadásból automatikusan kiválasztja a megfelelő fájlt.

#### Első alkalom ESP32-n MT_SW firmware-rel: a teljes fájl (`-full.bin`)

Az alkalmazásból a levegőn keresztüli (OTA) frissítés ESP32-n csak akkor működik, miután egyszer egy speciális teljes fájlt (`-full.bin`) flasheltél.

- Ezt a fájlt egy weboldalról flashelted: az eredeti webes flasherrel vagy egy másikkal. Az alkalmazásból való flashelés nem fog működni.
- **Figyelmeztetés:** a fájl törli az eszköz összes beállítását. Előbb készíts biztonsági másolatot a beállításokról, utána flashelj, majd állítsd vissza a beállításokat.
- Ezután minden következő Wi-Fi-s frissítés működik az alkalmazásból.
- Ha már flasheltél eredeti firmware-t a webes flasherrel, és használtad a törlés opciót, ez meg van oldva, és azonnal frissíthetsz.
- Ha szükséged van egy `-full.bin` fájlra az eszközödhöz, kérdezd meg az MT_SW csapatát, és mondd meg, milyen hardvered van.

Ugyanez az információ a Firmware-frissítés képernyőn is megjelenik, amikor ESP32-höz a **Helyi fájl** lehetőséget választod.

### ESP32 USB-n (Android és asztali gép)

**Választás és eszközök:** „Szoftverfrissítés” vagy „Teljes telepítés”; a speciális beállítások a fogaskerék mögött vannak.

**ESP32-eszközök (Android és asztali gép).** Automatikus beállítás-mentés a flashelés előtt (kikapcsolható), annak ellenőrzése, hogy a fájl ráfér-e a partícióra, teljes memória-mentés fájlba, chipinformáció és soros monitor. Eszközön még nem próbálták ki. A mentések az eszköz kulcsait tartalmazzák, ne oszd meg őket.

**További ESP32 USB-opciók.** Az ESP32 fogaskerék mögött: tömörített feltöltés (alapból bekapcsolva), sebesség akár 921600-ig, előre megadott címek további fájlokhoz, és memória-törlés megerősítéssel. A flash mérete a chipből olvasódik. Eszközön még nem próbálták ki.

**Tiszta telepítés kiadásból USB-n.** Ha a teljes telepítés be van kapcsolva, az alkalmazás maga tölti le az eszköz .factory.bin fájlját. Eszközön még nem próbálták ki.

Csatlakoztasd az eszközt kábellel, és csatlakozz hozzá USB-n. Egy sima alkalmazásfájl csak az alkalmazást írja. A gyári és a teljes fájlokhoz a „Teljes telepítés” kell. A haladó mód címet, további fájlokat, a flash törlését (csak teljes telepítésnél) és gyorsabb írást enged. iPhone/iPad nem engedi ezt.

### Frissítés USB-n az alkalmazásban

Ha az nRF52- vagy RP2040-csomópontod **USB/soros** kapcsolaton (nem Bluetoothon) csatlakozik, a Firmware-frissítés képernyő felajánlja az **USB-fájlátvitel** lehetőséget. Az alkalmazás frissítési módba indítja az eszközt, majd számozott lépésekben mutatja az **Frissítés USB-n** folyamatot: az első, az eszköz frissítési módba helyezése, már kész, a **Meghajtó kiválasztása** pedig kéri az eszköz meghajtóját, majd az alkalmazás ráírja a `.uf2` fájlt. Asztali gépen ez a lépés **Firmware mentése** feliratú, és fájlválasztón keresztül menti a fájlt. Ez a lehetőség csak USB/soros kapcsolaton jelenik meg. Bluetoothon nem érhető el, az ESP32-csomópontoknak pedig nincs USB-frissítési útjuk az alkalmazásban.

![Frissítés USB-n számozott lépésekben, ahogy az asztali gép mutatja](../../assets/screenshots/firmware_usb_steps.png)

A webalkalmazás ugyanezt a frissítést Web Serialon keresztül futtatja: az eszközt DFU-módba indítja újra, és a `.uf2` fájlt a böngésző mentési párbeszédablakán keresztül menti; ott válaszd ki a csomópont DFU meghajtóját. Ahol a böngészőnek nincs mentési párbeszédablaka, a fájl letöltésként érkezik, és a frissítés csak akkor fejeződik be, ha a meghajtóra másolod. Ez az egyetlen frissítés, amelyet a webalkalmazás kínál; a Bluetooth-frissítésekhez és az ESP32-csomópontokhoz az Android- vagy asztali alkalmazás kell, vagy a [webes flasher](https://flasher.meshtastic.org). A kiadáslista csak olyan oldalakról tölt le, amelyeket a firmware-tárhely engedélyez, ezért a webalkalmazás saját, helyi másolata helyi fájlból frissít.

A `.zip` formátumban kapott gyártói nRF bootloadert (például RAK WisBlock RAK4631) nem lehet a meghajtóra másolni. Használd az alkalmazás bootloader-frissítését, vagy flasheld a `.zip` fájlt soros DFU-eszközzel, például `adafruit-nrfutil`-lal. Az `update-....uf2` formában kapott bootloadert **lehet** a meghajtóra másolással telepíteni; az alkalmazás saját bootloader-frissítése is ezt csinálja. Az alkalmazás tippet jelenít meg, ha csak a soros út érvényes.

### Gyári törlés és bootloader-frissítés

**USB/soros** kapcsolaton az nRF52- és RP2040-eszközök a frissítés részeként törölhetők — ez az az **Eszköz törlése frissítés közben** bekapcsolható opció, amelyet korábban ezen az oldalon leírtunk. Az nRF52-eszközök emellett a **Bootloader frissítése** lehetőséget is kínálják, ha a kártyához közzétettek frissített bootloadert; az RP2040-eszközök nem használnak Adafruit bootloadert, ezért nekik ez soha nem jelenik meg. A frissítés a kártyán megnevezett [Meshtastic nRF52 Bootloader](https://github.com/meshtastic/nRF52_Bootloader) kiadást telepíti.

Mindkettő működik Androidon és asztali gépen (asztali gépen az eszköz meghajtómappáját válaszod ki). iPhone/iPad-en nincs meg — számítógépen használd a [webes flasher](https://flasher.meshtastic.org) eszközt.

Mindkettő előtt válassz firmware-verziót: az alkalmazás addig elrejti mindkettőt, amíg nincs kiadás kiválasztva, mert a firmware az eszköz törlése vagy az új bootloader írása után újra települ.

Az USB-törlés és a bootloader-frissítés egyaránt két fájlt ír egymás után, ezért kétszer kell kiválasztanod az eszköz frissítési meghajtóját: egyszer a törlési vagy bootloader-képhez, majd még egyszer a firmware-hez. Minden menet a számozott lépéseit mutatja. A törlés azonnal elindul, amint a **Meghajtó kiválasztása** gombra koppintasz és kiválasztod a meghajtót; a bootloader-frissítés előbb megmutatja a telepített és a legújabb verziót, és semmi nem íródik addig, amíg meg nem nyomod a **Bootloader telepítése** gombot. A **Kihagyás** a bootloader nélkül telepíti újra a firmware-t.

Az alkalmazás a kiválasztott meghajtón lévő `INFO_UF2.TXT` fájlt olvassa, hogy megerősítse: valóban az eszköz frissítési meghajtója, és hogy még az írás előtt azonosítsa a kártyát.

Bootloader-frissítésnél az alkalmazás az `INFO_UF2.TXT` fájlból a telepített bootloader verzióját is kiolvassa, és az írás előtt a legújabb kiadás mellé mutatja. Ha a futó firmware nem jelenti a bootloaderét, a telepített verzió csak akkor jelenik meg, amikor az eszköz frissítési módba indult újra. Ha a kettő egyezik, a bootloader marad, ahogy van: koppints a **Következő** gombra a firmware újratelepítéséhez. Különben válaszd a **Bootloader telepítése** gombot az íráshoz, vagy a **Kihagyás** gombot a firmware újratelepítéséhez a bootloader módosítása nélkül.

![A telepített és a legújabb bootloader, mielőtt bármi íródna](../../assets/screenshots/firmware_bootloader_review.png)

nRF52-n az alkalmazásnak előre tudnia kell, melyik Bluetooth-vermet használja az eszközöd, mielőtt elindul, mert a bootloadert csak az eszköz újraindulása után tudja olvasni. Ha nem tudja megerősíteni a vermet, nem töröl, és a [webes flasher](https://flasher.meshtastic.org) felé irányít. A webes flasherben a rossz Bluetooth-verem választása azt okozhatja, hogy a csomópontot csak hardveres programozóval lehet visszahozni.

Amint a meghajtó olvasható, az nRF52-eszköz törlése a bootloadertől függ:

- **Az újabb bootloaderek maguktól törölnek.** Az a bootloader, amely az `INFO_UF2.TXT` fájlban jelzi a gyári törlés támogatását (OTAFIX 2.4 és újabb), egyetlen, kártyától független törlőfájlt fogad el. A bootloader törli a beállításaidat, a csatornáidat, a kulcsaidat és a tárolt csomóponti listát, a telepített firmware-t magán hagyja, és a firmware-fájlhoz egy-két másodperccel később frissítési meghajtóként tér vissza. Ezen az úton nincs Bluetooth-verem-választás, amit el lehetne rontani.
- **A régebbi bootladerek Bluetooth-verem-specifikus törlést igényelnek.** Ezeknél az alkalmazás az eszköz Bluetooth-veremének megfelelő kis törlőprogramot ír, majd a soros porton elindítja. Ha a meghajtó más vermet jelez, mint amit vártunk, az alkalmazás nem tippel, hanem megtagadja.

Az utat az alapján választja ki az alkalmazás, amit a meghajtó jelez; te nem választasz.

Bluetoothon is ugyanúgy: az **Bootloader frissítése** először megkérdezi, melyik bootloadert telepítse (lásd lent), és mit tegyen vissza: **a saját .uf2 fájlodat** vagy a hivatalos kiadást, amelyet csak akkor ír, ha te választod, egy figyelmeztetés után.

### Bootloader-verzió és frissítés Bluetoothon

Az nRF52-csomópont, amely jelenti a bootloadere verzióját, futás közben ezt mutatja. A firmware-képernyő eszközkártyáján ekkor egy **Bootloader** sor látszik, mellette a legújabb kiadással, bármilyen kapcsolaton. A 2.6.0 előtti bootloaderek mind ugyanazt az értéket jelentik, ezért ezek a **Bootloader: 2.6.0 előtti** feliratot mutatják. Az a csomópont, amely nem jelent verziót, nem mutat sort.

A képernyő Bluetooth-os **Bootloader frissítése** gombot kínál, ha mindez teljesül:

- a csomópont Bluetoothon csatlakozik

A gombra koppintás után kiválasztod, **melyik bootloadert** telepítsd:

- **Legújabb verzió** (alapértelmezett). Ha az eszközön már ez van, semmi nem íródik.
- **Más verzió**, a régebbiek is, a kiadáslistából, amelyet az internetről olvas be; a letöltés ellenőrző összegét ellenőrzi.
- **Saját bootloader-fájl**: `.zip` Bluetoothon, `.uf2` USB-n.

Az utoljára letöltött bootloader-csomag az alkalmazásban marad: ugyanaz újra telepíthető internet nélkül, és az utolsó letöltés verzió-listája elérhető marad. Az eredeti firmware továbbra is az internetről töltődik le.

A frissítési képernyőn a **Mentett bootloaderek** legfeljebb 5 modellhez tart meg csomagokat (modellenként egy verzió), olyan helyeken, ahol nincs internet. A mentett csomag automatikusan használatba kerül. Amikor új verzió jelenik meg, a **Frissítés** letölti a mentett modellekhez, a **Csere** egyik modellt másikra cseréli, a **Törlés** pedig helyet szabadít fel. A saját firmware-fájlodat is hozd magaddal.

Mentéskor a **modellt és verziót** választod ki. Amikor új verzió jelenik meg, a frissítési képernyő megkérdezi, hogy letöltse-e az összes mentett modellhez, csak egyhez, vagy most nem. A **Bootloader kézzel** (házi készítésű nRF52-kártya vagy ismert modell nélküli) lehetővé teszi, hogy modellt és verziót válassz, egyszer töltsd le vagy mentsd, és a saját firmware-fájloddal telepítsd. A modellnevet ekkor nem ellenőrzi: a rossz választás tönkreteheti az eszközt.

**nRF kábelen** (Android és asztali gép): nRF52-eszköznél, amely csatlakozik vagy a listából van kiválasztva, a frissítési képernyő a **Bootloader frissítése** és a **Törlés** (csak törlés, vagy törlés és firmware-telepítés) gombot kínálja. Az alkalmazás az eszközt magától frissítési módba indítja (csatlakozva, vagy a portlistából kiválasztva); ha nem jelenik meg meghajtó, nyomd meg kétszer a RESET gombot. Utána válaszd ki a meghajtót. Bluetoothon a bootloader olyan eszközre is telepíthető, amelyet kapcsolat nélkül választottál ki (**Bootloader frissítése**).

**nRF52 törlése Bluetoothon (minden verzió).** A **Törlés** gomb Bluetoothon is működik, iPhone/iPad-en és internet nélkül is: az alkalmazás a saját kis programját küldi el, amely nRF52840-en törli a beállításokat, a csatornákat, a kulcsokat, a csomóponti listát és a párosításokat, majd telepíti a firmware-t, vagy az eszközt frissítési módban hagyja. A bootloadert nem érinti; a külső memória nem törlődik. Bármilyen törlés előtt (kábellel is) az alkalmazás másodszor is megkérdez, és be kell pipálnod egy négyzetet. Eszközön még nem próbálták ki.

Frissítés: a meghajtóra írás közben újraindult eszköz már nem számít hibának; tipp figyelmeztet, hogy bootloader-frissítés közben húzd ki az USB-t. Levegőminőség: VOC- és NOx-indexek.

Legfeljebb 5 hivatalos firmware-kiadás menthető terepi használatra a frissítési képernyő fogaskereke alatt; kábelen az alkalmazás felajánlja, hogy a bootloader után a firmware-t is telepítse.

A törlőfájlok a bootloaderekkel együtt, a fogaskerék alatt mentődnek.

A képernyőn egy **Bootloader frissítése** gomb van; a modell és verzió kézi kiválasztása a saját ablakából nyílik meg (Bluetoothon azonnal). A **Törlés** szürke, ha nem használható.

Bluetoothon a **Bootloader frissítése** gomb magától frissítési módba indítja az eszközt (minden verzió).

A mentett bootloaderek a frissítési képernyő felső sávjában lévő **fogaskerékből** nyílnak meg, bármilyen eszközzel (az ESP32-vel is) vagy eszköz nélkül.

**Figyelmeztetés:** egy rossz, sérült vagy régebbi bootloader véglegesen tönkreteheti az eszközt. Másik verzióhoz vagy saját fájlhoz a „Megértem a kockázatot” megerősítés kell. Az alkalmazás nem tudja ellenőrizni, hogy a saját fájlod illik-e a kártyához.

Az alkalmazás azt is megkérdezi, mit telepítsen a bootloader után: **a saját OTA .zip fájlodat** vagy az eredeti kiadást. Az eredetit csak akkor telepíti, ha te választod, egy figyelmeztetés után, hogy más firmware (például MT_SW_FIRMWARE) elveszítene néhány funkciót. Ha az eszköz a hivatalosnál újabb firmware-t futtat, csak a saját fájlod kínálják.

A bootloader-frissítés előtt húzd ki az USB-kábelt. Ha a kábel csatlakoztatva van, az új bootloader frissítési meghajtóként jelenik meg, nem Bluetoothon, és az alkalmazás nem tudja elküldeni a firmware-t.

Az alkalmazás Bluetoothon küldi el az új bootloadert, majd telepíti a saját fájlodat vagy az eredeti kiadást, mert a bootloader írása törli azt. Az egész frissítés körülbelül 10 percig tart. Utána a **Bootloader** sor a legújabb kiadást mutatja.

Írás előtt az alkalmazás ellenőrzi a letöltést, és a bootloaderből kiolvassa a kártya nevét. Ha a csomag ellenőrzése nem sikerül, semmi nem íródik. Bluetoothon a frissítés csak Legacy DFU-t használó bootloaderen működik. Másnál a frissítés leáll, semmi nem íródik, és az alkalmazás megpróbálja visszaállítani a csomópontot a firmware-re. Ha frissítési módban marad, lásd: [Frissítés elakadt](#frissítés-elakadt). Ha a bootloader más kártyát nevez meg, vagy nem nevez meg semmit, semmi nem íródik, és a csomópont a firmware-jével indul újra.

Ha a csomópont a bootloader írása után nem jön vissza Bluetoothon, mindkét úton befejezhető: telepítsd a firmware-t a frissítési meghajtójáról USB-n, vagy húzd ki, indítsd újra, és a **Csatlakozás** fülön használd a **Firmware-frissítés folytatása** lehetőséget.

### Mit csinál az nRF52 bootloader

A Meshtastic nRF52 Bootloader 2.6.0-s és újabb verziója a következőket teszi, amíg a frissítési meghajtó fel van:

- **Mentés.** A meghajtón lévő `CURRENT.UF2` a telepített firmware másolata. Másold le biztonsági mentésnek, vagy másold vissza a meghajtóra az újratelepítéshez.
- **Képernyő.** Egy képernyővel rendelkező csomóponton a cím BOOTLOADER, ERASE, WRONG FILE vagy NO FIRMWARE, a másolást pedig folyamatjelző mutatja.
- **Hibajelentés.** Hiba után a bootloader egyszer rögzíti azt, és az alkalmazás az USB-frissítés során először olvassa a meghajtót, megmutatja az **A bootloader hibát jelentett:** üzenetet az `id`, `pc` és `info` értékekkel.
- **Rossz fájl.** A tábla által el nem fogadható firmware-fájl WRONG FILE üzenettel el lesz utasítva.
- **Megszakított másolás.** Ha másolás közben kihúzzák a kábelt, a csomópontnak nincs firmware-je. Dugd be újra, és másold fel a firmware-t még egyszer.
- **Tétlenség.** 6 perc frissítési tevékenység nélkül után a firmware-es csomópont elindítja a firmware-t. A firmware nélküli csomópont tovább vár.
- **Egygombos kártyák.** A T1000-E és a MeshTracker X1 nem rendelkezik RESET gombbal. A csomópont bekapcsolásakor tartsd lenyomva a gombot körülbelül 3 másodpercig a frissítési módba lépéshez. Másolás nélkül a számítógépről az eszközt kiadhatod. Az alkalmazás USB-frissítéséhez nincs szükség gombra.

### Egyéb flashelési lehetőségek

Helyreállításhoz, vagy ha sem OTA, sem az alkalmazásbeli USB-frissítés nem elérhető:
- Használd a [Meshtastic webes flasher](https://flasher.meshtastic.org) eszközt
- Vagy a [Meshtastic CLI eszközt](https://meshtastic.org/docs/getting-started/flashing-firmware) asztali gépen

## Frissítési csatornák

| Csatorna | Leírás |
|---------|-------------|
| Stabil | Legtöbb felhasználónak ajánlott; tesztelt kiadások |
| Alfa | Előzetes kiadások; hibákat tartalmazhatnak |
| Helyi fájl | Egy általad kiválasztott firmware-fájl flashelése, a letöltött kiadás helyett. A gomb **Helyi fájl kiválasztása**, az alkalmazás a flashelés előtt megkéri, hogy erősítsd meg a fájlnevet |

## Frissítés előtti ellenőrzőlista

Frissítés előtt:
- [ ] Az akkumulátor 50% felett van, ez ajánlott. Az alkalmazás csak akkor nem indít el frissítést, ha a csomópont 10% vagy annál kevesebbet jelent
- [ ] Stabil kapcsolat azon a módon, amellyel frissítesz: Bluetooth, Wi-Fi vagy USB
- [ ] Jegyezd fel a jelenlegi beállításaidat (főverzió-váltásnál visszaállhatnak)
- [ ] Nézd meg a kiadási jegyzeteket a törő változtatásokért
- [ ] Frissítsd magát az MT_SW alkalmazást, a firmware-frissítés előtt vagy vele együtt, a kompatibilitás érdekében

## Frissítés utáni teendők

Miután a firmware íródott, az alkalmazás ellenőrzi a frissítést, és megvárja, hogy az eszköz újra online legyen:

![Eszköz újraindítása, miközben az alkalmazás várja, hogy újra csatlakozzon](../../assets/screenshots/firmware_verifying.png)

Sikeres frissítés után:
- A csomópont automatikusan újraindul
- A Bluetooth-kapcsolat újra létrejön
- Ellenőrizd, hogy a beállításaid épek
- Erősítsd meg az új verziót a Firmware-frissítés képernyő tetején lévő eszközkártyán — a csomópont részletes oldalán és a Csatlakozások képernyőn is látszik

![Sikeres firmware-frissítés](../../assets/screenshots/firmware_success.png)

## Hibaelhárítás

### Frissítés elakadt

Ha úgy tűnik, a frissítés lefagyott:
- Adj neki egy percet. A kép írása után az alkalmazás legfeljebb **60 másodpercet** vár, hogy a csomópont visszatérjen és jelentse az új verzióját, ezért a szünet az ellenőrző lépésnél várható.
- Ha ezután is elakad, kapcsold ki-be a csomópontot.
- Próbáld meg újra a frissítést.

A **Az ellenőrzés időtúllépést szenvedett. Az eszköz nem csatlakozott vissza időben.** üzenet azt jelenti, hogy a kép íródott, de a csomópont nem tért vissza ezen az időablakon belül. A **Próbáld újra** gomb újra megvárja a csomópontot, de nem ír semmit, a **Kész** pedig kilép a képernyőről. Ha a csomópont még mindig nem tér vissza, kapcsold ki-be, majd nyisd meg újra a Firmware-frissítés képernyőt, és a frissítés újbóli indítása előtt ellenőrizd a verziót az eszközkártyán.

### A frissítés nem fejeződött be

Amikor egy frissítés megáll, a képernyő ezt írja: **A frissítés nem fejeződött be**, a teendőkkel. Ha az egyetlen magyarázat egy technikai hiba, azt írja, hogy a frissítés a befejezése előtt leállt, a **Részletek** pedig megmutatja ezt a hibát. A **Próbáld újra** ellenőrzi a csomópontot újra; ha egy Bluetooth-frissítés frissítési módban hagyta várakozni, a képernyő a helyreállító frissítést kínálja.

![Firmware-frissítési hiba](../../assets/screenshots/firmware_error.png)

### A eszköz nem lépett frissítési módba

A 2.6.0-nál régebbi bootloaderen lévő nRF52-es eszköz gyakran közvetlenül visszaindul a firmware-jébe, amikor egy Bluetooth-frissítés azt kéri, hogy frissítési módban várjon. A képernyő ezt akkor mondja, ha mindez teljesül: a eszköz fogadta a Bluetooth-frissítés újraindítási kérését, egyik keresés sem találta frissítési módban, a bootloadere 2.6.0-nál régebbi vagy nincs megjelölve, és az alkalmazásnak van újabb bootloadere ehhez a kártyához. Frissítsd a bootloadert USB-n, majd próbáld újra a Bluetooth-frissítést: Androidon csatlakoztasd a eszközt kábellel az alkalmazáshoz, és a **Firmware-frissítések** képernyőn koppints a **Bootloader frissítése** gombra; számítógépen kövesd az [nRF52 bootloader frissítése](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/) útmutatót, amelyet a **További információ** megnyit. Ha a bootloader már naprakész, felejtsd el a eszközt a telefon Bluetooth-beállításaiban, párosítsd újra, és próbáld meg újra: a régi párosítás is megakadályozhatja, hogy frissítési módba lépjen.

### A eszköz nem indul el frissítés után

Egy Bluetooth-frissítés, amely félúton leáll, a csomópontot bootloader-módban várakozni hagyhatja. Amíg az alkalmazás nincs csatlakoztatva, a **Csatlakozás** fülön ekkor egy **Frissítés befejezése** kártya jelenik meg, amely megnevezi a csomópontot. Koppints a **Firmware-frissítés folytatása** gombra, és tartsd a csomópontot a közelben, hogy az alkalmazás újra flashelhesse, vagy vedd le a kártyát, ha a frissítést nem lehet a telefonról befejezni.

Ha az alkalmazás azt mondta, hogy a Bluetooth-frissítést nem lehet befejezni, kövesd az utasítását: csatlakoztasd a csomópontot USB-n, és mentsd a firmware-t a frissítési meghajtójára. Egy soros DFU-eszköz, például az `adafruit-nrfutil` számítógépről is működik. Egy gyári nRF bootloader nem tudja megbízhatóan befejezni a megszakadt levegőn keresztüli frissítést.

A Meshtastic nRF52 Bootloader 2.6.0-s és újabb verzióján egy megszakadt Bluetooth-frissítés újrakezdhető, és attól függ, hol várakozik a csomópont, hogy mennyi áramot kap:

- Akkumulátorról működve a Bluetooth-frissítésre vár, így a **Firmware-frissítés folytatása** eléri.
- Számítógéphez csatlakoztatva a NO FIRMWARE üzenetet mutatja, és frissítési meghajtóként jelenik meg, nem Bluetoothon. Másold a kártyád firmware `.uf2` fájlját a meghajtóra, vagy használd a [webes flasher](https://flasher.meshtastic.org) eszközt. Húzd ki, hogy Bluetoothon folytatódjon. Az alkalmazás USB-frissítése itt nem indulhat el.

Különben, ha a csomópont nem indul el:
1. Próbálj meg USB-n csatlakozni egy számítógéphez
2. Használd a webes flasher-t recovery/DFU módban
3. Flasheld vissza egy ismert jó firmware-verzióra
4. Nézd meg az eredeti projekt Discord-szerverét az eszközspecifikus helyreállítási lépésekért

### Kompatibilitási figyelmeztetések

Csatlakozáskor az alkalmazás a csomópont firmware-jét két küszöbértékhez hasonlítja, és mindkettőre másként reagál:

| Firmware-verzió | Amit látsz | Mi történik |
|---|---|---|
| **2.3.15** alatt | **Firmware-frissítés szükséges.** | Az alkalmazás lecsatlakozik a csomópontról. Ilyen régi firmware-rel nem dolgozik. |
| **2.3.15** és **2.5.14** között (a 2.5.14-et nem beleértve) | **Firmware-frissítés szükséges** | A csomópont csatlakozva marad, de a párbeszédablak blokkolja az alkalmazás többi részét, amíg a firmware nincs frissítve. Megnevezi a telepített, a minimális és a legújabb stabil verziót. A **Firmware frissítése** megnyitja a Firmware-frissítés képernyőt; a **Lecsatlakozás** lecsatlakoztatja a csomópontot. |
| **2.5.14** vagy újabb | Semmi | — |

Az a verziószöveg, amelyet az alkalmazás nem tud értelmezni, figyelmen kívül marad, és nem számít túl régi verziónak, így egy átmeneti olvasási hiba sem csatlakoztat le egy működő csomópontot.

## Kapcsolódó témák

- [Csatlakozások](connections) — újracsatlakozás firmware-frissítés után
- [Firmware-flashelési útmutató](https://meshtastic.org/docs/getting-started/flashing-firmware) — a teljes firmware-flashelési útmutató a meshtastic.org oldalon
- [Támogatott eszközök](https://meshtastic.org/docs/hardware/devices) — firmware-kompatibilitás eszközönként
- [GYIK](https://meshtastic.org/docs/faq/) — gyakori kérdések a meshtastic.org oldalon
