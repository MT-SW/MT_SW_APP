---
title: Beállítások — Eszköz és felhasználó
parent: Felhasználói útmutató
nav_order: 7
last_updated: 2026-12-18
description: Configure your node hardware, LoRa presets, user profile, position sharing, power management, and security.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Beállítások — Eszköz és felhasználó

Állítsd be a csomópontod felhasználói azonosítóját, régióját és LoRa-paramétereit, a pozíció- és energiaviselkedését, a hálózati és Bluetooth-kapcsolatát, valamint a biztonsági beállításokat.

## Hogyan működnek ezek a képernyők

Minden a **Beállítások** képernyőn van. A **Felhasználó**, **LoRa**, **Csatornák** és **Biztonság** itt közvetlenül látszik, a **Konfiguráció** alatt. Az **Eszköz**, **Pozíció**, **Energia**, **Hálózat**, **Kijelző** és **Bluetooth** eggyel lejjebb van, a **Beállítások → Eszközkonfiguráció** alatt. A **Hálózat** csak Wi-Fi-s vagy Ethernetes csomóponton, a **Bluetooth** pedig csak Bluetooth-os csomóponton jelenik meg.

A **Beállítások keresése** mező a **Beállítások** képernyő tetején egy beállítást a neve, a leírása vagy egy kapcsolódó kifejezés alapján talál meg, például a *ttl* kifejezés az **Ugrásszám** (Hop Limit) beállítást. Egy találatra koppintva megnyílik a beállítást tartalmazó képernyő, odagörget hozzá, és egy pillanatra kiemeli. Távoli csomópont adminisztrálásakor a találatok kihagyják ennek a telefonnak az alkalmazásbeállításait.

Ha nincs csomópont csatlakoztatva, a képernyők akkor is megnyílnak, és a saját csomópontodtól utoljára beolvasott beállításokat mutatják a *Csatlakozz eszközhöz a beállítások módosításához.* sor alatt. A vezérlők addig le vannak tiltva, amíg csomópont nem csatlakozik.

A beállítások a szokásos vezérlőelemeket használják — legördülő listákat, kapcsolókat és csúszkákat:

| Vezérlő | Képernyőkép |
|---------|------------|
| Legördülő lista | ![Legördülő beállítás, kinyitva a lehetőségek listájával](../../assets/screenshots/settings_dropdown.png) |
| Kapcsoló | ![Kapcsoló beállítás bekapcsolt állapotban](../../assets/screenshots/settings_switch.png) |
| Csúszka | ![Csúszka beállítás az aktuális számértékkel](../../assets/screenshots/settings_slider.png) |

## Felhasználói beállítások

### Felhasználói profil

A **Beállítások → Felhasználó** menüben. A képernyő a csak olvasható **Csomópontazonosítót** és a **Hardvermodellt** is mutatja.

| Beállítás | Leírás | Alapérték |
|---------|-------------|---------|
| Engedélyezett rádióamatőr (Ham) | Kapcsold be, ha van rádióamatőr engedélyed. A bekapcsolás megerősítő párbeszédablak mögött áll, mert az engedélyezett mód eltávolítja a csatornatitkosítási kulcsokat, és minden forgalmat egyszerű szövegként küld. Az aláírást támogató firmware-en az összefoglaló hozzáteszi, hogy az aláírt NodeInfo a hívójelet a csomópont kulcsához köti anélkül, hogy bizonyítaná az engedély birtoklását, és hogy az aláírás a változásokat észleli, de nem teszi privátté a forgalmat, és nem állítja meg az ismétlést (replay). A saját csomópontodon ezután a **Hosszú név** címkét **Hívójel**re (legfeljebb 7 karakter) írja át, és egy külön, opcionális **Hosszú név** mezőt ad hozzá, amely a hívójel után kerül. Távoli adminisztrációnál a mező **Hosszú név** marad | Ki |
| Hosszú név | A név, amelyet a csomópontod sugároz. 2.8-as vagy újabb firmware-en legfeljebb 24 bájt, régebbi firmware-en 39. Más csomópont átnevezéséhez csak ezen az eszközön lásd: [Megjelenített nevek](nodes#megjelenített-nevek) | A firmware állítja be |
| Rövid név | Legfeljebb négy karakter | A firmware állítja be |
| Állapotüzenet | Rövid, nyilvános szabad szöveges állapot, amelyet más csomópontok a csomópontod mellett mutatnak, legfeljebb 80 bájt, a mezőben lévő **✕** gombbal törölhető. A csomópont akkor sugározza a meshen, amikor megváltoztatod, és 12 óránként újra. 2.7.20-as vagy újabb firmware kell hozzá, régebbi firmware-en nincs | Üres |
| Nem üzenhető | Megjelöli a csomópontot felügyelet nélkülinek vagy infrastruktúrának, akinek senki ne próbáljon üzenni. Az alkalmazás ezt ikonnal mutatja a csomóponttáblában. A módosításhoz 2.6.9-es vagy újabb firmware kell | Ki |

### Módosítások alkalmazása

A lábléc, amint változtatsz valamit, megjelenik. Az **Elvetés** eldobja a változtatást, a másik gomb pedig kiírja a csomópontra: a firmware újraindítással alkalmazza, ezeken a képernyőkön **Mentés és újraindítás** felirat áll — ilyen a Pozíció, Hálózat, Bluetooth, Biztonság és a legtöbb modulképernyő —, minden másnál **Mentés**.

Az állapotüzenetet ugyanazzal a **Mentés** gombbal mented, de sosem indítja újra a csomópontot — és, mint ennek a képernyőnek a többi része, távolról is szerkeszthető, ha távoli csomópontot adminisztrálsz. A saját csomópontodhoz van egy parancsikon, amíg csatlakozva van: a [csomóponttáblában](nodes.md) tartsd lenyomva a csomópontodat, és válaszd az **Állapot frissítése** lehetőséget. A régebbi firmware-nél és a nem csatlakoztatott csomópontnál nincs parancsikon — a mező maga az út.

## Eszköz-konfiguráció

A **Beállítások → Eszközkonfiguráció → Eszköz** menüben. Ezek a beállítások határozzák meg a csomópont szerepét a meshen és a helyi hardver működését.

| Beállítás | Leírás | Alapérték |
|---------|-------------|---------|
| Gomb GPIO / Hangjelző GPIO | Haladó: mely lábakra van kötve a felhasználói gomb és a PWM-hangjelző | 0 (kártya alapértelmezett) |
| Eszközszerep | A csomópont viselkedése: **Client**, **Client Mute**, **Client Hidden**, **Client Base**, **Router**, **Router Late**, **Tracker**, **Sensor**, **TAK**, **TAK Tracker** vagy **Lost and Found**. A kiválasztott szerep leírása a mező alatt jelenik meg. A **Router** vagy **Router Late** választásakor párbeszédablak nyílik, ahol megerősíted, hogy elolvastad az eszközszerep-útmutatót, mielőtt az **Elfogadás** aktív lesz | Client |
| LED-es életjel letiltása | Az állapot-LED villogásának vezérlése. A címke ellenére a kapcsoló akkor van bekapcsolva, amikor a LED villog | Bekapcsolva (a LED villog) |
| Dupla koppintás gombként | Támogatott gyorsulásmérőn a dupla koppintást gombnyomásnak tekinti | Ki |
| Csomópont-információ sugárzási időköze | Milyen gyakran jelenti be újra magát a csomópont. Rögzített időközök legördülő listája: **Nincs beállítva**, majd 3–72 óra | 3 óra |
| Továbbküldési mód | Mely csomagokat továbbítja a csomópont: **Mind**, **Mind, dekódolás nélkül**, **Csak helyi**, **Csak ismert**, **Egyik sem** vagy **Csak alap portnumok**. A kiválasztott mód leírása a mező alatt jelenik meg. Az **Egyik sem** nem engedélyezett a Router szerepekkel | Mind |
| Időzóna | POSIX-időzóna-szöveg a csomópont képernyőjén és naplójában lévő dátumokhoz. Az **Ezen eszköz időzónájának használata** a futtató telefonról vagy számítógépről tölti ki, a **✕** törli | Üres |
| Hármas kattintásos ad hoc ping | Pozíció küldése az elsődleges csatornán, amikor a felhasználói gombot háromszor megnyomják | Bekapcsolva |

## LoRa-konfiguráció

A **Beállítások → LoRa** menüben. Ezek döntik el, hogy a csomópont hol és hogyan ad. A régió, az előbeállítás és a kézi modem-beállítások az **Opciók** kártyán vannak. A többi a **Speciális** alatt található.

> ⚠️ **Fontos:** A helytelen régió használata sértheti a helyi rádiós szabályokat. Részletekért lásd a [régióbeállítási útmutatót](https://meshtastic.org/docs/getting-started/initial-config) a meshtastic.org oldalon.

| Beállítás | Leírás | Alapérték |
|---------|-------------|---------|
| Sávszélesség (kHz) | Csak kézi mód: a csatorna sávszélessége kHz-ben, közvetlenül beírva. A 2,4 GHz-es régióban az alkalmazás ehelyett a csomópont által támogatott sávszélességek listáját kínálja, élén **Alapértelmezett (812,5 kHz)**. A listán nem szereplő tárolt érték *Nem támogatott* jelzést kap, és blokkolja a mentést, amíg nem választasz támogatottat | Az előbeállításból |
| Kódolási arány | Csak kézi mód: 5 és 8 között, a 4/n nevezője. A nagyobb redundancia több levegőidőbe kerül | Az előbeállításból |
| Kódolási arány felülbírálása | Csak előbeállítás-módban, 2.7.18-as vagy újabb firmware-en: megemeli az előbeállítás kódolási arányát a jobb hibajavítás érdekében, miközben sávszélességét és szóródási tényezőjét megtartja. Csak az előbeállításénál magasabb arányok érhetők el, a már 4/8-as előbeállításnál pedig nincs ilyen. Az ugyanazon előbeállításon lévő csomópontok továbbra is hallják egymást, de minden csomag tovább tart a levegőn, és többet használ a munkaciklusból. Ha olyan előbeállításra váltasz, amely már kielégíti a felülbírálást, az visszaáll az előbeállítás alapértékére | Előbeállítás alapértéke |
| Frekvencia-felülbírálás | Közvetlenül felülírja a kiszámított működési frekvenciát MHz-ben. Nem a kiszámított érték eltolása. Amíg 0, a mező mellett az **Auto** felirattal a kiszámított frekvenciát mutatja | 0 (kiszámított használata) |
| Frekvenciahely | Melyik hely használható a régió sávján belül. 0-nál a régió választ, általában az elsődleges csatorna neve alapján, és a mező mellett az **Auto** felirattal mutatja a helyet | 0 (automatikus) |
| Ugrásszám | Hányszor ismételhető meg egy üzenet, mielőtt már nem továbbítják, 0 és 7 között | 3 |
| MQTT figyelmen kívül hagyása | Eldobja azokat a csomagokat, amelyek MQTT-n érkeztek, nem levegőn. A firmware ezt automatikusan bekapcsolja, amikor olyan régiót állítasz be, amelynek van munkaciklus-korlátja — az EU-sávok, Thaiföld és Ukrajna 433 | Ki, amíg munkaciklus-korlátos régiót nem állítasz be |
| MQTT-re rendben | Engedélyezi, hogy az átjárók továbbítsák a csomagjaidat MQTT-re | Ki |
| Munkaciklus felülbírálása | Figyelmen kívül hagyja a régió munkaciklus-korlátját. A legtöbb régióban tilos; csak ott kapcsold be, ahol az engedélyed megengedi | Ki |
| PA-ventilátor letiltva | Kikapcsolja a teljesítményerősítő ventilátorát. Csak olyan hardveren jelenik meg, amelyen van ilyen | Ki |
| Előbeállítások | Sebesség és hatótávolság közötti kompromisszum, teljes nevükön, például **Long Range - Fast**. Lásd: [Modem-előbeállítások](#modem-előbeállítások) | Long Fast. Amikor egy 2.8-as vagy újabb firmware-es csomópontot először az Egyesült Államok régiójára állítasz, az alkalmazás a Long Turbo-t választja |
| Régió | A frekvenciasávok szabályozási régiója. Adás előtt be kell állítanod. 2.8-as vagy újabb firmware-en az első beállított régió létrehozza a csomópont identitáskulcsát, és új csomópontszámot ad neki | Nincs beállítva (be kell állítani) |
| RX-erősítés (boosted) | Extra vételi erősítés SX126x rádión; kis áramfelvétellel jár | Bekapcsolva |
| Szóródási tényező | Csak kézi mód: 5 és 12 között. A magasabb érték messzebbre visz, de lassabban. SX127x (RF95) rádión a firmware nem fogadja el az 5-öt és a 6-ot, helyette 11-et használ | Az előbeállításból |
| Adás engedélyezve | Kikapcsolva a csomópont csak vesz | Bekapcsolva |
| Adóteljesítmény | dBm-ben. A 0 a régióban legális legnagyobb teljesítményt használja, ez a legtöbb csomópontnak megfelel | 0 (régió maximuma) |
| Átlátszó mód | A csomópontot nyers LoRa-modemmé teszi egy másik program, például a meshtasticd számára. Bekapcsolás előtt az alkalmazás megerősítést kér, mert bekapcsolva az üzenetküldés, a pozíciók, a csomópont-frissítések és a távoli adminisztráció leáll az alkalmazásból. Csak a csatlakoztatott csomóponton módosíthatod; a bekapcsolt állapotú távoli csomópont csak olvashatóan látszik, mert a távoli adminisztráció nem ér el átlátszó módban lévő csomópontot. Az át nem támogató firmware figyelmen kívül hagyja a beállítást, és a mentés ezt megmondja. Lásd: [Átlátszó mód](connections#átlátszó-mód) | Ki |
| Előbeállítás használata | Kikapcsolva a **Szóródási tényező**, a **Kódolási arány** és a **Sávszélesség** kézzel állítható, nem az előbeállításból veszi őket | Bekapcsolva |

Az előbeállítások listáját szintén arra szűri, amit a régiód jogilag megenged, így az egyik régióban engedélyezett előbeállítás nem jelenik meg egy másikban. A régió váltása így hagyhatja a jelenlegi előbeállítást illegálisan — az alkalmazás ezt megjavítja: a régió saját alapértelmezettjére vált, és nem hagy használhatatlan beállítást. A régiók listáját is a firmware támogatása szűri, így a 2.8-ban hozzáadott régiók csak 2.8-on vagy újabbon jelennek meg, a csomóponton már beállított régióval együtt.

Néhány régió amatőr rádiós kiosztás, amelynek előbeállításait csak engedéllyel rendelkező üzemeltetők használhatják. A 2.8-as vagy újabb firmware-en az alkalmazás tudja, mely régiók ezek, és az egész **Előbeállítások** listát szürkére színezi, amíg a konfigurált csomópontodon be nincs kapcsolva az **Engedélyezett rádióamatőr (Ham)**; a mező alatti szöveg ilyenkor ezt megmondja.

### Modem-előbeállítások

A Lite, Narrow, Medium Turbo és Tiny előbeállításokhoz 2.8-as vagy újabb firmware kell — az alkalmazás régebbi csomópontokon elrejti őket.

Ez a táblázat a rövid neveket használja. Az **Előbeállítások** legördülő lista mindegyiket kiírja, például **Long Range - Fast**, **Short Range - Turbo** és **Lite - Slow**.

Az **SNR-korlát** értékei szándékosan negatívak. A LoRa a zajszint *alatti* jeleket is dekódolhat, ezért a negatívabb korlát azt jelenti, hogy az előbeállítás gyengébb, zajosabb jelet is elvisel (nagyobb hatótáv). A teljes magyarázatért lásd: [Hogyan működik a jelerősség-mérő](signal-meter).

| Előbeállítás | Hatótáv | Sebesség | SNR-korlát | Legjobb erre |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Sűrű városi, látóvonalas terület; adatigényes alkalmazások |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Városi környékek; néhány háztömbnyi épület |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Külvárosi rövid hatótáv; közepes épületsűrűség |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Külvárosi területek; közepes épületsűrűség |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Külváros/vidék; közepes hatótáv, lassabb sebesség |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | A Long Fast-hoz hasonló hatótáv, de 500 kHz sávszélességgel; gyorsabb átvitel |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Általános használat (alapértelmezett)** — kiegyensúlyozott hatótáv és sebesség |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Vidék, némi domborzattal; alkalmi használat |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | EU 866 MHz SRD-sáv (125 kHz sávszélesség); hasonló a Medium Fast-hoz |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | EU 866 MHz SRD-sáv (125 kHz sávszélesség); hasonló a Long Fast-hoz |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | EU 868 MHz-sáv (62,5 kHz sávszélesség); elkerüli más eszközök zavarását |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | EU 868 MHz-sáv (62,5 kHz sávszélesség); hasonló a Long Fast-hoz |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Mint a Medium Fast, de 500 kHz sávszélességgel; nem minden régióban engedélyezett. 2.8-as vagy újabb firmware kell |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | Olyan amatőr sávok, amelyek korlátozzák a foglalt sávszélességet; ezek az előbeállítások 15,6 kHz-et használnak. 2.8-as vagy újabb firmware, SX126x vagy SX127x rádió és legalább ±5 ppm pontosságú TCXO kell |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | Ugyanazok a sávkorlátozások, mint a Tiny Fast, nagyobb hatótávval. Ugyanaz a firmware-, csomópont- és TCXO-követelmény |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Elavult. Még kiválasztható, de egy későbbi firmware-kiadásban eltávolíthatják |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Elavult. A 2.6.5-ös és újabb firmware már nem támogatja |

#### Modem-előbeállítás kiválasztása

A modem-előbeállítás a **hatótáv** és az **adatsebesség** közötti alapvető kompromisszumot szabályozza:

- **A lassabb előbeállítások** több szóródást használnak, ezért gyengébb jelszinten is dekódolhatók (alacsonyabb SNR-korlát). Ez nagyobb hatótávot, de kevesebb bájtot jelent másodpercenként.
- **A gyorsabb előbeállítások** több adatot visznek egy adásban, de a dekódoláshoz erősebb jel kell.

**Gyakorlati tanácsok:**

- **Városi mesh (sok csomópont, rövid távolságok):** használd a **Long Fast**-ot (alapértelmezett) vagy a **Short Fast**-ot. A nagyobb sebesség kevesebb levegőidő-torlódást jelent, amikor sok csomópont osztozik a csatornán.
- **Vidéki/ritka mesh (kevés csomópont, nagy távolságok):** használd a **Long Moderate**-ot. Ha a csomópontok messze vannak egymástól, a hatótáv fontosabb a sebességnél.
- **EU 866/868 MHz szabályozási megfelelés:** használd a **Lite Fast**-ot, a **Lite Slow**-t, a **Narrow Fast**-ot vagy a **Narrow Slow**-t — ezek az EU SRD/868 MHz sávokra vannak optimalizálva, keskenyebb sávszélességgel.
- **Rögzített infrastruktúra-kapcsolatok:** használd a **Short Turbo**-t vagy a **Long Turbo**-t dedikált pont-pont kapcsolatokhoz, jó antennákkal és látóvonallal.
- **Vegyes környezetek:** maradj a **Long Fast**-nál — ez a közösség alapértelmezettje, és a környéken lévőkkel való kompatibilitást biztosítja.

Minden azonos csatornán lévő csomópontnak ugyanazt a modem-előbeállítást kell használnia. Az eltérő előbeállítású csomópontok nem tudnak kommunikálni, még ha ugyanazt a frekvenciát és titkosítási kulcsot használják is.

A [Modem-előbeállítások](#modem-előbeállítások) táblázat hatótáv-becslései sík terepet és szerény antennákat feltételeznek. A magassági előny (dombtető, tető) jelentősen megnöveli a hatékony hatótávot. Egy jól elhelyezett Router Long Fast-tal gyakran felülmúlja a talajszinti Long Slow csomópontot.

## Kijelző-konfiguráció

A **Beállítások → Eszközkonfiguráció → Kijelző** menüben. Ezek a **csomópont saját képernyőjét** vezérlik, nem az alkalmazásét.

| Beállítás | Leírás | Alapérték |
|---------|-------------|---------|
| 12 órás óra | A csomópont óráját 12 órás, nem 24 órás formátumban mutatja | Ki |
| Mindig észak felé mutat | Csak 2.7.1-nél régebbi firmware-es csomóponton látszik, vagy amíg a beállítás még be van kapcsolva. A 2.7.1-es és újabb firmware figyelmen kívül hagyja: az iránytű stílusát a csomóponton, az **Iránytű** menüben választod ki | Ki |
| Félkövér fejléc | A képernyő fejlécszövegét félkövéren rajzolja | Ki |
| Körforgás időköze | Milyen gyakran lép a csomópont magától a következő képernyőre: **Nincs beállítva** (soha), vagy 15 másodperctől 15 percig | Nincs beállítva |
| Iránytű tájolása | Forgatási eltolás az iránytű-rózsához: **0°**, **90°**, **180°** vagy **270°**, mindegyik **Fordított** változattal | 0° |
| Kijelzőmód | A képernyő elrendezése: **Alapértelmezett 128x64 képernyő-elrendezés**, **2 színes kijelzőre optimalizálva**, **Fordított felső sáv 2 színes kijelzőhöz** vagy **TFT teljes színű kijelzők** | Alapértelmezett, vagy színes képernyős csomóponton szín |
| Kijelző mértékegységei | **Metrikus** vagy **Imperiális** a csomópont képernyőjén | Metrikus |
| Kép forgatása | A kijelző megfordítása fordított beszerelésnél | Ki |
| Hosszú csomópontnevek | A teljes csomópontnevek megjelenítése a rövid nevek helyett a csomópont képernyőjén. 2.7.13-as és újabb firmware-en látszik | Ki |
| Üzenetbuborékok | Az üzenetek buborékként való rajzolása a csomópont képernyőjén. 2.7.19-es és újabb firmware-en látszik | Bekapcsolva 200 pixel vagy nagyobb színes képernyőn, egyébként ki |
| OLED típusa | Felülírja az automatikus OLED-felismerést: **Automatikus felismerés**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** vagy **SH1107 forgatott** | Automatikus felismerés |
| Képernyő bekapcsolva marad | Mennyi ideig világít a kijelző egy gombnyomás vagy egy fogadott üzenet után: 15 másodperctől 1 óráig, vagy **Mindig bekapcsolva** | 10 perc |
| Képernyő ébresztése koppintásra vagy mozgásra | A csomópont megkoppintásakor vagy mozgatásakor kigyullad a képernyő. Gyorsulásmérő kell hozzá | Ki |

## Pozíció-konfiguráció

A **Beállítások → Eszközkonfiguráció → Pozíció** menüben. Ezek döntik el, honnan jön a csomópont pozíciója, és milyen gyakran osztja meg.

| Beállítás | Leírás | Alapérték |
|---------|-------------|---------|
| Sugárzási időköz | A leghosszabb idő, amíg a csomópont nem sugározza a pozícióját: **Nincs beállítva**, vagy 1 perctől 72 óráig | 1 óra |
| Rögzített pozíció | Kézzel megadott **szélesség**, **hosszúság** és **magasság** sugárzása élő GPS-pozíció helyett. A **Beállítás ennek az eszköznek a helyzetéből** a futtató telefonról vagy böngészőből tölti ki őket. Androidon, ha az alkalmazásnak nincs hozzáférése a pontos helyhez, először engedélyt kér, és Ön választja a pontos vagy a hozzávetőleges helyet. A rögzített pozíciót a helyzetéből beállító gomb mostantól számítógépen is működik. | Ki |
| GPS-engedélyező GPIO / GPS-vevő GPIO / GPS-adó GPIO | Haladó: a lábak, amelyekre egy bővítő GPS-modul van kötve. A gyártó által bekötött GPS-es kártyákon rejtve van, hacsak egy láb már nem kapott értéket | 0 |
| GPS-mód | **Engedélyezett**, **Letiltott** vagy **Nincs jelen**. Rejtve, amíg a **Rögzített pozíció** be van kapcsolva | A hardvertől függ |
| Minimális távolság | Méterben. Az **Okos pozíció** bekapcsolva azt mutatja, mennyit kell elmozdulnod, mielőtt a sugárzás számít | 100 m |
| Minimális időköz | Az **Okos pozíció** bekapcsolva a legrövidebb időköz a sugárzások között, miután a távolság teljesült | 5 perc |
| Pozíciójelzők | Jelölőnégyzetek csoportja: melyik mezők utazzanak a pozícióval, például magasság, hivatkozás és pontosság, látható műholdak és időbélyeg | **Magasság**, **A magasság tengerszint feletti**, **Jármű sebessége**, **Jármű iránya**, **DOP**, **Műholdak száma** |
| Okos pozíció | A sugárzás mozgás alapján történik, nem pusztán az órától függően | Bekapcsolva |
| Frissítési időköz | Milyen gyakran kéri a csomópont a GPS-étől a pozíciót. A **Rögzített pozíció** bekapcsolva rejtve | 2 perc |

## Energia-konfiguráció

A **Beállítások → Eszközkonfiguráció → Energia** menüben. Ezek a beállítások cserélik az akkumulátor-üzemidőt és az elérhetőséget.

| Beállítás | Leírás | Alapérték |
|---------|-------------|---------|
| ADC-szorzó felülírása | Kézi korrekció bekapcsolása az akkumulátorfeszültség-mérésekhez | Ki |
| ADC-felülírás | Maga a korrekciós tényező, csak a felülírás bekapcsolt állapotában látszik | — |
| Akkumulátor INA_2XX I2C-címe | Külső INA-sorozatú teljesítményérzékelő címe, ha van beszerelve | 0 |
| Minimális ébrenléti idő | A legrövidebb idő, amíg a csomópont ébren marad, miután felébredt | 10 másodperc |
| Energiatakarékos mód | Lehetőleg mindent alszik. A Tracker és Sensor szerepeknél ez a LoRa-rádiót is magában foglalja. Nem olyan csomópontra való, amelyet az alkalmazással használsz, vagy amelyiken nincs felhasználói gomb | Ki |
| Leállítás áramkimaradáskor | Mennyi idővel azután kapcsol ki a csomópont, hogy a külső áramot eltávolították. A **Nincs beállítva** kikapcsolja, a 30 másodpercnél rövidebb értékek pedig 30-ra nőnek | Nincs beállítva |
| Szuper mély alvás időtartama | Mennyi ideig tart a legmélyebb alvási állapot | — |
| Bluetooth-várakozási idő | Mennyit vár arra, hogy telefon csatlakozzon, mielőtt elalszik | 1 perc |

## Hálózat-konfiguráció

A **Beállítások → Eszközkonfiguráció → Hálózat** menüben, Wi-Fi-s vagy Ethernetes csomóponton. Ha a csomópont hálózaton van, a tetején lévő **Jelenlegi kapcsolatok:** kártya mutatja a **Wi-Fi IP:** vagy az **Ethernet IP:** címét.

> ⚠️ **Figyelem:** A **Wi-Fi engedélyezve** vagy az **Ethernet engedélyezve** bekapcsolása megszakítja a Bluetooth-kapcsolatot a telefonod és a csomópont között. Utána a [Kapcsolatok](connections) képernyőről csatlakozz újra a hálózaton, vagy kapcsold ki újra a Wi-Fi-t a csomópont saját képernyőjéről vagy USB-n keresztül. Ennek a képernyőnek a mentése mindig újraindítja a csomópontot is.

| Beállítás | Leírás | Alapérték |
|---------|-------------|---------|
| Címmód | **DHCP**, vagy **Statikus** a következő négy címmezővel | DHCP |
| Ethernet engedélyezve | Vezetékes kapcsolat használata. Csak Ethernetes hardveren látszik | Ki |
| IP / Átjáró / Alhálózat / DNS | A statikus cím, csak akkor látszik, ha a **Címmód** **Statikus** | — |
| NTP-szerver | Időszinkronizációs szerver | `meshtastic.pool.ntp.org` |
| Jelszó | Hálózati jelszó. Csak a **Wi-Fi engedélyezve** bekapcsolása után jelenik meg | — |
| Rsyslog-szerver | Távoli naplózó szerver | — |
| SSID | A csatlakozni kívánt hálózat neve. Csak a **Wi-Fi engedélyezve** bekapcsolása után jelenik meg. A **Wi-Fi-hálózat kiválasztása a listából** a telefon vagy számítógép környékén lévő 2,4 GHz-es hálózatokat mutatja (az aktuális hálózat a tetején, a lakat jelöli a jelszavasakat). Jelszavas hálózat kiválasztása után egy külön ablak kéri a jelszót, és a **Csatlakozás** után a rádió azonnal megkapja a hálózatot és a jelszót, és csatlakozik (mint a **Küldés** esetén); jelszó nélküli hálózathoz azonnal kapcsolódik. Az alkalmazás soha nem olvassa ki a telefon mentett jelszavait. A **Wi-Fi QR-kód beolvasása** egy szabványos Wi-Fi QR-kódból kitölti az **SSID**-t és a **Jelszót**; Androidon, ha ez a képernyő nyitva van, a telefont egy Wi-Fi NFC-címkéhez tartva ugyanígy kitöltődnek, és az alkalmazás felajánlja a rendszerbeállítások megnyitását, ha az NFC ki van kapcsolva | — |
| UDP-szórás | A mesh-forgalom megosztása más csomópontokkal a helyi hálózaton | Ki |
| Wi-Fi engedélyezve | A csomópont Wi-Fi-hez csatlakoztatása | Ki |

![Hálózat-konfiguráció megadott statikus IPv4-címmel](../../assets/screenshots/settings_ipv4_field.png)

## Bluetooth-konfiguráció

A **Beállítások → Eszközkonfiguráció → Bluetooth** menüben, Bluetooth-os csomópontokon.

| Beállítás | Leírás | Alapérték |
|---------|-------------|---------|
| Bluetooth engedélyezve | A csomópont Bluetooth-ját be- vagy kikapcsolja | Bekapcsolva, kivéve néhány színes kijelzős csomópontot |
| Rögzített PIN-kód | Párosítási PIN-kód, a **Rögzített PIN** móddal használva. Hat számjegy kell, 100000 és 999999 között, így vezető nulla nem megengedett. A mező pirosra vált, és a **Mentés** letiltódik, ha érvénytelenre szerkesztetted a PIN-t, vagy ha a **Párosítási mód** **Rögzített PIN**, és a PIN érvénytelen | 123456 |
| Párosítási mód | **Véletlen PIN**, **Rögzített PIN** vagy **Nincs PIN (Just Works)** | **Véletlen PIN** kijelzős csomópontokon, **Rögzített PIN** kijelző nélkülieken |

## Biztonsági konfiguráció

A **Beállítások → Biztonság** menüben. A képernyő kártyákba van csoportosítva: **Csomagok hitelessége**, **Közvetlen üzenet kulcsa** (a csomópontod kulcspárja), **Adminkulcsok**, **Naplók** és **Adminisztráció**.

| Beállítás | Leírás | Alapérték |
|---------|-------------|---------|
| Adminkulcs | Nyilvános kulcsok, amelyek távolról adminisztrálhatják ezt a csomópontot, legfeljebb háromig | Nincs |
| Biztonsági mentési kulcsok | A csomópont kulcsainak titkosított mentése ezen a telefonon. Csak a saját csomópontodhoz, és nem az asztali alkalmazásban | — |
| Hibakeresési naplók | Élő hibakeresési naplózás kimenete soros porton, valamint a pozícióval kitakart csomópontnaplók megtekintése és exportja Bluetooth-on | Ki |
| Kulcsmentés törlése | A tárolt kulcsmentés eltávolítása erről a telefonról | — |
| Felügyelt eszköz | A teljes Konfiguráció-listát zárolja, nem csak a csatornákat — a csomóponton minden beállítás csak olvasható, és csak egy adminisztrátor változtathat bármit. Csak akkor választható, ha egy **Adminkulcs** 32 bájtos kulcsot tartalmaz, és ha olyan mentés történik, amelyben már nincs 32 bájtos adminkulcs, kikapcsol. Az alkalmazás csak a hosszt ellenőrzi, ezért bekapcsolás előtt győződj meg róla, hogy egy adminisztrátor-eszköz birtokolja a hozzá tartozó privát kulcsot. Ha minden adminkulcsot elveszítesz, az egyetlen visszaállítás a csomópont törlése a [webes flasherrel](https://flasher.meshtastic.org) | Ki |
| Privát kulcs | A csomópontod privát kulcsa (óvatosan kezeld). Távoli adminisztrációval másik csomópontot nézve kitakarva látszik — a firmware nem küldi el | A csomópont generálja |
| Védelmi szint | Hogyan kezelik az aláíratlan csomagokat: **Szigorú — hitelesítés kötelező**, **Kiegyensúlyozott — a hitelesítettet részesíti előnyben** vagy **Kompatibilis — az aláíratlant is elfogadja**. Csomagaláírást támogató firmware kell; a **Szigorú** megerősítést kér | Kompatibilis |
| Nyilvános kulcs | A csomópontod nyilvános kulcsa (csak olvasható) | A privát kulcsból származik |
| Privát kulcs újragenerálása | Új kulcspárt állít ki a csomóponthoz, megerősítés után. Minden társnak, aki ismerte a régi kulcsodat, meg kell tanulnia az újat | — |
| Kulcsok visszaállítása | A biztonsági mentett kulcsok visszaírása a csomópontra (csak ha van mentés) | — |
| Soros konzol | Soros konzol a Stream API-n keresztül | Bekapcsolva |

### Lezárási mód

A lezárás titkosítja az eszköz tárolóját, és kapcsolatonként jelmondatot kér. Támogató firmware kell hozzá; különben a sor nem jelenik meg.

> ⚠️ **Figyelem:** A jelmondat nem állítható vissza. Elvesztése azt jelenti, hogy az eszközt törölni kell a visszaszerzéséhez, ami megsemmisíti a kulcsait, csatornáit és beállításait.

A bekapcsoláskor be kell állítanod és meg kell erősítened egy jelmondatot, és el kell fogadnod, hogy **ez lezárja a hibakereső (SWD) portot azon a hardveren, ahol a zárolás érvénybe lép**. Ez a rész az alkalmazásból nem visszafordítható. A lezárás később történő kikapcsolása visszafejti a tárolódat és újraindítja az eszközt, de a port zárva marad. Újranyitása teljes chip-törléssel jár hibakereső-szondával, ami mindent megsemmisít az eszközön.

A jelmondat mellett beállítod azokat a korlátokat, amelyek automatikusan lezárják a munkamenetet:

| Mező | Mit csinál |
|---|---|
| Hátralévő indítások | Hány eszközindításon marad túl a feloldott állapot. 50-től indul |
| Lejáratig hátralévő órák | A feloldott állapot falióra szerinti élettartama |
| Munkamenet-korlát (perc) | Indításonkénti üzemidő-korlát a feloldott állapotra. A 0, az alapérték, nincs korlát |

Aktív állapotban a sor *Aktív — tárolás titkosítva, ez a kapcsolat hitelesítve* feliratot mutat, ha fel van oldva, vagy *Aktív — add meg a jelmondatot a kapcsolat feloldásához*, ha nincs. A **Zárolás most** azonnal véget vet a jelenlegi munkamenetnek. A többszöri hibás jelmondatot az alkalmazás visszatartási idővel korlátozza, mielőtt újra próbálhatnál.

## Kapcsolódó témák

- [Beállítások — Modulok és adminisztráció](settings-module-admin) — opcionális funkciómodulok és eszközadminisztráció
- [Jelerősség-mérő](signal-meter) — hogyan befolyásolják a modem-előbeállítások a jelminőségi küszöböket
- [LoRa-konfiguráció](https://meshtastic.org/docs/configuration/radio/lora) — részletes LoRa-beállítási referencia a meshtastic.org oldalon
- [Kezdeti konfiguráció](https://meshtastic.org/docs/getting-started/initial-config) — régióbeállítási útmutató a meshtastic.org oldalon
