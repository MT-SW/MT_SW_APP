---
title: MQTT
parent: Felhasználói útmutató
nav_order: 11
last_updated: 2026-12-26
description: Bridge your mesh to the internet — MQTT broker setup, encryption layers, and map reporting.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

Az MQTT a mesh-hálózatot az internethez köti, így a rádiós hatótávon túl is lehet kommunikálni.

## Áttekintés

Az MQTT-modul a csomópontodat egy MQTT-brókerhez köti, ami lehetővé teszi:
- Üzenetek eljutását más fizikai meshen lévő csomópontokhoz az interneten keresztül
- Integrációt otthoni automatizálási és megfigyelő rendszerekkel
- Csomópont-pozíciók közzétételét a nyilvános mesh-térképen
- Egyedi adatfolyamokat naplózáshoz és riasztáshoz

## Hogyan működik

```text
[Your Node] → Radio → [Gateway Node with Wi-Fi] → MQTT Broker → [Remote Gateway] → Radio → [Remote Node]
```

Az internet-hozzáféréssel (Wi-Fi vagy Ethernet) rendelkező átjáró csomópont a mesh-üzeneteket egy MQTT-témába teszi közzé. A távoli átjárók, amelyek ugyanerre a témára iratkoznak fel, ezeket az üzeneteket beillesztik a saját helyi meshükbe.

## Konfiguráció

### Az MQTT bekapcsolása

1. Menj a **Beállítások → Modulkonfiguráció → MQTT** menübe.
2. Kapcsold be az **MQTT engedélyezve** kapcsolót.
3. Állítsd be a brókerkapcsolatot:

| Beállítás | Leírás | Alapérték |
|---------|-------------|---------|
| **Cím** | MQTT-bróker hosztneve. Üresen a nyilvános brókert jelenti | mqtt.meshtastic.org |
| **Felhasználónév** | Bróker-hitelesítés | meshdev |
| **Jelszó** | Bróker-hitelesítés | large4cats |
| **Titkosítás engedélyezve** | A csatornakulccsal továbbra is titkosított csomagok közzététele | Engedélyezve |
| **JSON-kimenet engedélyezve** | Csak 2.8-nál régebbi firmware-es csomóponton látszik, vagy amíg a beállítás még be van kapcsolva. Lásd: [Üzenetformátumok](#üzenetformátumok) | Letiltva |
| **TLS engedélyezve** | Biztonságos kapcsolat a brókerhez | Letiltva |
| **Gyökértéma** | Az üzenetek alaptémája. Bármely írásrendszer betűi elfogadottak. Üres mező esetén a firmware alapértelmezését használja | `msh`, amelyet a csomópont `msh/<REGION>`-ra ír át, amikor régiót állítasz be, miközben a nyilvános brókert használja |
| **MQTT-kliens proxy** | Az MQTT továbbítása a csatlakoztatott alkalmazáson keresztül | Letiltva |
| **Térképjelentés** | Pozíció jelentése a nyilvános térképre | Letiltva |

Olyan gyökértéma, amelyet a csomópont elutasítana, pirosra színezi a mezőt, és blokkolja a **Mentés** gombot: szóköz vagy vezérlőkarakter, `+` vagy `#`, záró perjel, két egymás utáni perjel, vagy utolsó szegmensként `2`. A mező legfeljebb 31 bájtot fogad el (az æ, ø és å kettőnek számít), a túl hosszú bevitelt pedig figyelmen kívül hagyja.

### Kapcsolat állapota és kapcsolatteszt

Az MQTT-beállítások képernyő tetején az alkalmazás által futtatott átjátszás állapota látszik: **Csatlakoztatva**, **Csatlakozás…**, **Újracsatlakozás…**, **Lecsatlakoztatva** vagy **Inaktív**. Az **Inaktív** felirat mindig látszik, amikor az alkalmazás nem továbbít — ez a normális eset, ha a csomópont a saját Wi-Fi-jén vagy Ethernetjén éri el a brókert. A csomópont saját brókerkapcsolatáról itt nem érkezik jelentés.

Ha a bróker elfogadja a kapcsolatot, de megtagad egy feliratkozást, az állapot megnevezi a megtagadott témákat és a bróker indokát: *Csatlakoztatva, de a bróker minden témát megtagadott*, ha semmi nem jött át, vagy *Csatlakoztatva, de a bróker megtagadta*, a témákkal együtt, ha csak egyeseket. A bróker hozzáférés-vezérlési listája a szokásos ok.

A **Kapcsolat tesztelése** a beállítások csomópontra mentése előtt ellenőrzi a brókert, és megkülönbözteti a hibamódokat: a hosztnév feloldhatatlansága, a TCP-kapcsolat elutasítása, a TLS hibája, az időtúllépés, vagy az, hogy a bróker indokkal együtt elutasítja a hitelesítő adataidat.

Asztali gépen az a bróker, amelynek tanúsítványa privát tanúsítványkiadótól származik, akkor működik, ha az operációs rendszer megbízik ebben a kiadóban. A kiadó hozzáadása után indítsd újra az alkalmazást.

A webalkalmazásban a böngésző csak WebSocketen keresztül éri el a brókert. Csupasz brókercímmel — az alapértelmezett `mqtt.meshtastic.org` is beleértve — a **Kapcsolat tesztelése** és a **Témák keresése a közelben** ezzel a hibával áll meg: „A böngésző az MQTT-t csak WebSocketen keresztül éri el. Állítsd be a bróker címét a wss:// URL-re.”. Ugyanez áll meg az állapot is, ha az **MQTT-kliens proxy** az alkalmazáson keresztül továbbít; enélkül az állapot **Inaktív** marad. Ez csak arra vonatkozik, amihez maga az alkalmazás kapcsolódik; a csomópont saját Wi-Fi-n át elért brókerére nincs hatása.

### Témák keresése a közelben

A régió témája (`msh/US`) minden átjárót hordoz a régióban. A **Témák keresése a közelben** gomb, a gyökértéma-mező alatt, egy percig figyeli a brókert, és felsorolja a környéken használt, szűkebb gyökereket, mindegyiken a hallott csomópontok számával.

- A **Közel hozzád** felsorolja a régiót, majd az országot, ha a bróker használatban mutatja (`msh/EU_868/DE`), majd a megyédet vagy államodat és a városodat, a csomópont pozíciója vagy hiányában a telefon vagy számítógép helye alapján elnevezve. A helynevek a készülék geokódolójától származnak, ahol van ilyen (Android), és ezek online kereshetők; maga a hely soha nem jut el a brókerhez. A közösségi gyökerek, amelyek neve nem mondja meg, hol vannak (`msh/US/DMV`), akkor követnek, ha a te területedet szolgálják ki, egy könyvtárból, amelyet az alkalmazás a Meshtastic API-ból frissít.
- Az **Aktív témák** felsorolja a többi hallott gyökeret. Az állapotodban vagy városodban lévő gyökerek jönnek elöl, utána a szomszédos államok gyökerei, majd a többi.
- Az **Egyéni téma** bármely elfogadható gyökeret megenged: legfeljebb 31 bájt (az æ, ø és å betűk kettőnek számítanak), záró perjel nélkül, `+` és `#` nélkül. A javaslatok megtartják a helyed saját betűit, így például az `msh/EU_868/NO/Østlandet` gyökér felajánlódik, és úgy mentődik, ahogy le van írva.

A kereső csak feliratkozik, és semmit nem küld. Témára kattintva kitöltődik a gyökértéma-mező, és semmi nem jut el a csomópontra, amíg nem mentesz. A LoRa-régiót be kell állítani hozzá. Helyadat nélkül vagy asztali gépen is kilistázza a régiót és minden hallott gyökeret.

### MQTT-proxy az alkalmazásban

Ha a csomópontodnak nincs saját internet-hozzáférése, az alkalmazást használhatja MQTT-átjáróként. Kapcsold be az **MQTT engedélyezve** és az **MQTT-kliens proxy** kapcsolót a modulkonfigurációban. Az alkalmazás ezután az MQTT-forgalmat a csomópont és a bróker között továbbítja a telefonod vagy számítógéped internetkapcsolatán keresztül.

Az MQTT-beállítások képernyő tetején lévő **MQTT-proxy ebben az alkalmazásban** kapcsoló mutatja, hogy fut-e ez az átjátszás, és azonnal leállíthatod (vagy újraindíthatod), anélkül hogy a csomópont MQTT-konfigurációját szerkesztenéd és újra mentenéd. Ha a gyökértéma `+` vagy `#` jelet tartalmaz, az átjátszás ezzel az üzenettel áll le: **MQTT leállítva: a gyökértéma + vagy # jelet tartalmaz. Távolítsd el az MQTT-beállításokban.** Távolítsd el a karaktert, mentsd az MQTT-beállításokat, és amikor a csomópont újracsatlakozik, kapcsold vissza az átjátszást.

Androidon az alkalmazás ébren tartja a telefont, amíg a továbbító csatlakozik a brókerhez, így az üzenetek a kijelző kikapcsolt állapotában is tovább közvetítődnek. Ez több akkumulátort használ. Kapcsolja ki a kapcsolót, ha nincs szüksége a továbbítóra.

### Alapértelmezett nyilvános bróker

A közösség a `mqtt.meshtastic.org` címen nyilvános brókert tart fenn. Ez általános használatra és tesztelésre szolgál.

Amikor ez az alkalmazás MQTT-t továbbít a csomópontnak, a kapcsolatok erre a brókerre mindig TLS-sel, a 8883-as porton mennek, akkor is, ha a **TLS engedélyezve** ki van kapcsolva. Ezt a frissítést az alkalmazás maga végzi, és a kapcsoló ezt mondja ki. Egy csomópont, amely a saját Wi-Fi-jén vagy Ethernetjén éri el a brókert, semmit nem kényszerít: a tárolt **TLS engedélyezve** beállítást használja, ezért kapcsold be magad, különben a csomópont titkosítatlanul, az 1883-as porton csatlakozik. Bármely más brókernél a kapcsoló mindkét esetben dönt. Ha a címben van port, például `broker.example.com:8884`, az megmarad; ha nincs, a TLS a 8883-as portot, a sima kapcsolat az 1883-as portot használja.

> 🔒 **Adatvédelem:** A nyilvános brókeren az üzeneteket bárki olvashatja, aki feliratkozik. Privát kommunikációhoz mindig használj csatornatitkosítást.

### Privát bróker

A nagyobb adatvédelem és irányítás érdekében saját MQTT-brókert is futtathatsz:
- Mosquitto (könnyű, nyílt forráskódú)
- HiveMQ
- EMQX

Állítsd be a csomópontot úgy, hogy a privát brókeredre mutasson, a megfelelő hitelesítő adatokkal.

## Térképjelentés

Ha a **Térképjelentés** be van kapcsolva, a csomópontod időnként térképjelentést tesz közzé a brókeren. A jelentés titkosítatlanul megy ki, bármilyen kulcsot is használnak a csatornáid, és tartalmazza a csomópontazonosítódat, a hosszú és rövid nevedet, a hozzávetőleges helyedet, a hardvermodellt, a szerepet, a firmware-verziót, a LoRa-régiót, a modem-előbeállítást és az elsődleges csatorna nevét.

A bekapcsolás egy hozzájárulási kártyát nyit meg. Kapcsold be az **Egyetértek.** kapcsolót, és válassz egy legalább egy órás **Térképközzététel időközét** — a képernyő addig nem ment, amíg ezt meg nem teszed. Egy csúszka, saját címke nélkül, állítja a pozíció pontosságát 12-től 15-ig, és az alkalmazás az eredményt ± távolságként mutatja, így hozzávetőleges helyet tehetsz közzé pontos helyett.

A jelentések a [meshmap.net](https://meshmap.net) oldalon és hasonló közösségi térképszolgáltatásokon jelennek meg.

> 🔒 **Adatvédelem:** A térképjelentést bárki olvashatja, aki feliratkozik a brókerre. Hagyd kikapcsolva a **Térképjelentés**t, ha nem szeretnéd, hogy a hozzávetőleges helyed közzétételre kerüljön.

## Feltöltés és letöltés

| Irány | Leírás |
|-----------|-------------|
| **Feltöltés** | Üzenetek a meshből → MQTT-bróker |
| **Letöltés** | Üzenetek az MQTT-brókerből → mesh |

A feltöltés és a letöltés csatornánként állítható, nem az MQTT-modul beállításai. Nyisd meg a **Beállítások → Csatornák** menüt, koppints a csatornára, és használd az **MQTT-feltöltés engedélyezve** és az **MQTT-letöltés engedélyezve** kapcsolókat. Minden csatornának, amelyet ki akarsz hidalni, be kell kapcsolva lennie a feltöltésnek, és minden csatornának, amelybe MQTT-forgalmat akarsz juttatni, a letöltésnek.

## Üzenetformátumok

Az átjárók bináris mesh-protobufként küldik a csomagokat a `/2/e/` témán, amelyet a csomópontok közötti mesh-hidalás használ.

A 2.7-es és régebbi firmware emberek által olvasható JSON-t is tud közzétenni a `/2/json/` témán a mesh-en kívüli fogyasztóknak, például műszerfalaknak és otthoni automatizálásnak, ha a `json_enabled` be van kapcsolva. A 2.8-as firmware megszüntette a JSON-támogatást, és figyelmen kívül hagyja a mezőt. Az alkalmazás a **JSON-kimenet engedélyezve** kapcsolót csak régebbi firmware-es csomóponton mutatja, vagy amíg be van kapcsolva; bekapcsolt állapotban az alkalmazás saját MQTT-proxyja is feliratkozik a `/2/json/` témára, és dekódolja ezeket a csomagokat.

## Titkosítás és adatvédelem

A rétegzett titkosítási modell:

1. **Csatornatitkosítás** a meshen történik, *mielőtt* az MQTT-re kerülne. Ha a csatornádnak van PSK-ja, az MQTT-payload már titkosított — a bróker és bármely feliratkozó csak a titkosított szöveget látja.
2. Az **Titkosítás engedélyezve** (a modulbeállítás) azt dönti el, hogy az átjáró a csomag melyik példányát teszi közzé — nem extra réteg. Ha bekapcsolva hagyod, a bróker a csatornakulccsal még titkosítva kapja a csomagot. Kikapcsolva az átjáró a visszafejtett csomagot teszi közzé, így a témára feliratkozó bárki tisztán olvassa az üzeneteidet. Csak akkor kapcsold ki, ha a brókert te üzemelteted, és egyszerű payloadot akarsz egy műszerfalhoz.
3. A **TLS** titkosítja magának a brókerhez vezető TCP-kapcsolatot, megakadályozva a hálózati szintű lehallgatást.

> 🔒 **Biztonság:** Az alapértelmezett nyilvános csatornának ismert kulcsa van. Az alapértelmezett csatornán MQTT-n küldött üzenetek gyakorlatilag **titkosítatlanok** — bárki visszafejtheti őket. Privát kommunikációhoz mindig használj egyéni PSK-t.

## Ajánlott gyakorlatok

- Használj csatornaszintű titkosítást (PSK) azokon a csatornákon, amelyek MQTT-re hidalnak
- Ne kapcsold be az MQTT-t olyan csomóponton, amelynek nincs saját internet-hozzáférése, hacsak az **MQTT-kliens proxy** nincs bekapcsolva (a csomópont sorba állítja az üzeneteket, amelyeket nem tud elküldeni, és memóriát pazarol)
- Érzékeny telepítéseknél használj privát brókert
- Légy tekintettel a levegőidőre, amikor forgalmas MQTT-témákból küldesz letöltött üzeneteket — minden letöltött üzenet levegőidőt fogyaszt a helyi meshedben
- Fontold meg csak feltöltéses mód bekapcsolását, ha csak távolról akarod figyelni a meshedet, és nem akarsz üzeneteket visszajuttatni

## Hibaelhárítás

### Az MQTT nem kapcsolódik

- **Ellenőrizd a Wi-Fi-t** — az átjáró csomópontnak aktív internetkapcsolattal kell rendelkeznie (Wi-Fi vagy Ethernet). Az MQTT maga a LoRa-rádiós kapcsolaton keresztül nem működik.
- **Ellenőrizd a hitelesítő adatokat** — hibás adatoknál a legtöbb bróker csendben elutasít — figyelj a szó végi szóközökre.
- **Tűzfal** — az 1883-as (MQTT) vagy a 8883-as (MQTT TLS-en) portnak elérhetőnek kell lennie. Egyes hálózatok csak a webforgalmat engedik át (80-as és 443-as port).
- **DNS-feloldás** — egyéni bróker-hosztnév használatakor ellenőrizd, hogy a csomópont fel tudja-e oldani. Próbáld közvetlenül a bróker IP-címét.

### Az üzenetek nem hidalódnak

- **Ellenőrizd a feltöltés/letöltés beállításokat** — ha csak a feltöltés van bekapcsolva, az üzenetek a meshből az MQTT-re mennek, de vissza nem. Kapcsold be a letöltést a fogadó átjárón.
- **Csatornaeltérés** — mindkét átjárónak ugyanazon a csatornán kell lennie, azonos PSK-val. Eltérés esetén az üzenetek eltérő kulccsal vannak titkosítva, és értelmetlennek látszanak.
- **Témaeltérés** — mindkét átjárónak pontosan ugyanazt a gyökértémát kell használnia. A nyilvános brókeren a régió beállítása az alapértelmezett gyökeret `msh/<REGION>`-ra írja át (például `msh/US`), így a különböző régiókban lévő átjárók addig nem találkoznak, amíg mindkettőnek ugyanazt a kifejezett gyökeret nem adod. A 2.8.0-s és régebbi firmware privát brókernél is átírja az `msh`-val kezdődő gyökeret.
- **Az Ignore MQTT be van kapcsolva** — munkaciklus-korlátos régióban a csomópont a régió beállításakor bekapcsolja az **Ignore MQTT**-t (LoRa-konfiguráció, **Speciális**), és ezután eldob minden csomagot, amely MQTT-n érkezett hozzá. A fogadó csomópontokon kapcsold ki, nem csak az átjárón.
- **Az OK to MQTT ki van kapcsolva** — nyilvános brókeren az átjáró csak akkor tölti fel mások csomagjait, ha a küldő csomóponton be van kapcsolva az **OK to MQTT** (LoRa-konfiguráció, **Speciális**). A saját forgalmad mindenképpen hidalódik; a szomszédoké addig nem, amíg ők be nem kapcsolják.

## Kapcsolódó témák

- [Beállítások — Modulok és adminisztráció](settings-module-admin) — az MQTT-modul konfigurációs referenciája
- [Üzenetek és csatornák](messages-and-channels) — csatornatitkosítás és PSK-beállítás
- [MQTT-integrációs útmutató](https://meshtastic.org/docs/software/integrations/mqtt) — részletes MQTT-dokumentáció a meshtastic.org oldalon
