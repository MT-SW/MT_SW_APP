---
title: TAK-integráció
parent: Felhasználói útmutató
nav_order: 10
last_updated: 2026-11-15
description: Együttműködés az ATAK-kal és a WinTAK-kal — CoT pozíciómegosztás, TAK-szerepek és bővítménybeállítás.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# TAK-integráció

Az MT_SW integrálódik a Team Awareness Kit (TAK) ökoszisztémába, így a mesh-csomópontok együttműködhetnek az olyan TAK-alkalmazásokkal, mint az ATAK és a WinTAK.

## Áttekintés

A TAK-modul lehetővé teszi, hogy a mesh-csomópontok:
- pozícióadatot osszanak meg TAK-kompatibilis CoT (Cursor on Target) formátumban
- csapattagként jelenjenek meg a TAK-térképeken
- TAK PLI (Position Location Information) üzeneteket fogadjanak

## Beállítás

### Előfeltételek

- Telepítve legyen az ATAK (Android Team Awareness Kit), az iTAK vagy a WinTAK
- A csomópont **Eszközszerep** (Eszközkonfiguráció) beállítása **TAK** vagy **TAK Tracker** legyen — ettől jelenik meg egyáltalán a TAK-modul a Modulkonfigurációban
- A csomóponton 2.8.0-s vagy újabb firmware legyen. A korábbi firmware elfogad egy TAK-konfigurációs írást, de soha nem tárolja, ezért az alkalmazás az alábbi verzió alatt elrejti a TAK-modul bejegyzését akkor is, ha a szerep helyesen van beállítva. Lásd a [Firmware-frissítések](firmware) oldalt

> ⚠️ **Figyelem:** A **régi ATAK-bővítmény** már nem része ennek az útvonalnak, és nem működik.
> A cross-process AIDL API-n keresztül kapcsolódott, amelyet az alkalmazás 2.8.0-s verziójában eltávolítottak; a mesh-szolgáltatás csak folyamaton belül fut.
> Ne telepítsd.
> Az együttműködés az alkalmazás saját helyi TAK-szerverén és a Mesh–CoT átalakítón keresztül történik, az alábbi szakaszokban leírtak szerint, ugyanazon a telefonon futó standard ATAK-kal vagy ugyanazon a számítógépen futó WinTAK-kal.

### Konfiguráció

Nyisd meg a **Beállítások → Modulkonfiguráció → TAK (ATAK)** menüpontot. A modul saját beállításai a TAK-azonosságod — itt nincs külön be- és kikapcsoló, mert az Eszközkonfiguráció **Eszközszerep** beállítása kapcsolja be a TAK-ot. A csomópontod ezt az azonosságot sugározza, és ez jelenik meg a TAK-térképeken.

| Beállítás | Leírás | Alapértelmezett |
|---------|-------------|---------|
| Szerep | Az operatív szereped a csapatban: Csapattag, Csapatvezető, Főhadiszállás, Mesterlövész, Orvos, Előretolt megfigyelő, RTO vagy K9 | Alapértelmezett (Csapattag) |
| Csapat | A csapatszínöd a TAK-térképen, a 14 szabványos TAK-csapatszín egyike, például Kék, Piros, Cián vagy Zöld | Alapértelmezett (Cián) |

A TAK-hívójeled nem külön beállítás. A firmware a csomópontod hosszú nevét használja.

A csapatszínek a szabványos TAK-csapatszínek, ezért egyeztesd a csapatoddal a TAK-ban, hogy egységes csapatbeosztást használjatok.

### Helyi TAK-szerver

Az alkalmazás helyi **TAK-szervert** is futtathat, így az ATAK ugyanezen a **telefonon**, a WinTAK az alkalmazás asztali verzióját futtató számítógépen, vagy az ATAK/iTAK ugyanezen az iPhone-on vagy iPaden közvetlenül csatlakozhat távoli TAK-szerver nélkül. A szerver csak a localhost-hoz kötődik (`127.0.0.1:8089`), és TLS-t használ kölcsönös tanúsítvány-hitelesítéssel (mTLS), ezért más eszközökről a hálózaton nem érhető el.

Nyisd meg a **Beállítások → Speciális → TAK-szerver** menüpontot. Ezek az eszközön tárolt alkalmazásbeállítások, ezért vannak a **Firmware-frissítés** és a **Hibakeresési panel** mellett, nem a TAK-modul konfigurációjában — és ezért nincs szükség sem TAK-szerepre, sem 2.8.0-s firmware-re. Az Android 17-es és újabb verzióin a szerver bekapcsolásakor az alkalmazás kéri a helyi hálózati engedélyt, amelyre a socket megnyitásához van szükség, és ha egyszer már elutasítottad, előbb elmagyarázza, miért kell. Ha az Android nem kéri újra, az alkalmazás visszakapcsolja a szervert, és felajánlja az alkalmazás beállításainak megnyitását:

![Helyi TAK-szerver beállításai a be-/kikapcsoló kapcsolóval és az exportálás lehetőséggel](../../assets/screenshots/tak_server_enabled.png)

- **Helyi TAK-szerver engedélyezése** — elindítja a csak helyi (loopback) mTLS-szervert a **8089**-es porton az ugyanazon eszközről érkező ATAK-kapcsolatokhoz. A **Mesh–CoT átalakító**, a **TAK mesh-csatorna**, az **Exportálás** és a **Tanúsítványok újragenerálása** csak akkor látszik, ha a szerver be van kapcsolva.
- **Állapot** — a kapcsoló alatt: *Ki*, *TAK-szerver indítása*, *Figyel: 127.0.0.1:8089 — várakozás ATAK-ra*, a helyi kliens-kapcsolatok száma, *A TAK-szerver nem fut*, vagy *A TAK-szerver nem indítható. Kapcsold ki, majd be újra a próbálkozáshoz.* Ha egy kliens azért utasítódik el, mert a tanúsítványa nem ehhez a telepítéshez tartozik, az állapot alatt figyelmeztetés jelenik meg; exportáld újra a csomagot, és importáld az ATAK-ba.
- **Mesh–CoT átalakító** — alapértelmezetten ki van kapcsolva. Ha a szerver fut, minden csomóponthoz, amely az adatbázisodban van, szintetikus CoT-kontaktust hoz létre, így a sima mesh-csomópontok is megjelennek az ATAK-térképen kontaktusként. **Ez váltotta fel a régi bővítmény csomóponti láthatóságát** — enélkül csak a TAK-szerepű csomópontok jelennek meg. Ha a csatlakoztatott csomópont 2.8.0-nál régebbi firmware-t futtat, és a kapcsoló be van kapcsolva, a kapcsoló alatti értesítés jelzi, hogy csak a pozíció- és csevegőüzenetek kerülnek át az ATAK-ba.
- **TAK mesh-csatorna** — kiválasztja, melyik mesh-csatornán menjen ki a TAK-forgalom (alapértelmezetten az elsődleges csatorna, 0-s index). A bejövő TAK-forgalmat bármely csatornáról elfogadja. Megegyezik az iOS-en és a régi ATAK-bővítményben lévő megfelelő beállítással.
- **TAK-adatcsomag exportálása** — egy `.zip` adatcsomagot készít, amelyet az ATAK importálhat, hogy csatlakozzon ehhez a szerverhez. A felső sáv megosztás ikonja ugyanezt teszi. A csomagban lévő tanúsítványok egyediek ehhez a telepítéshez.
- **Tanúsítványok újragenerálása** — megerősítés után új szerver- és kliensazonosítót állít ki. Minden korábban exportált csomag megszűnik működni, ezért exportáld újra, és importáld újra az ATAK-ba.
## TAK-szerepek

A TAK-hoz kapcsolódó szerepekkel konfigurált csomópontok a szokásos kliensektől eltérően működnek:

| Szerep | Leírás |
|------|------|
| **TAK** | ATAK-eszközzel párosított csomópontnak. Kikapcsolja a sok rutin sugárzást, hogy a CoT-csomagfolyam kapjon elsőbbséget. |
| **TAK Tracker** | Automatikusan sugározza a TAK PLI-t a pozíciókonfiguráció szerinti időközzel, és kikapcsolja a sok rutin sugárzást. Felügyelet nélküli pozíciójelzőkhöz való, például járművekhez és felszerelésekhez. |

> 💡 **Tipp:** A **TAK Tracker** szerepet olyan eszközökön használd, amelyeknek csak a pozíciót kell jelenteniük (például járműbe szerelt csomópont). A **TAK** szerepet olyan eszközökön, ahol a felhasználók aktívan részt vesznek a TAK-műveletekben.

### CoT (Cursor on Target) formátum

A TAK-üzenetek a Cursor on Target XML-formátumot használják — ez egy katonai szabvány a helyzetfelismerési adatok megosztására. Az MT_SW a belső protobuf-üzeneteit CoT-formátumra alakítja át a TAK-rendszerek felé, így nincs szükség kézi formátumátalakításra.

## Adatformátum (V1 / V2)

Az MT_SW két TAK-adatformátumot támogat, amelyeket automatikusan a csatlakoztatott csomópont firmware-je alapján választ — nincs szükség kézi beállításra:

| Formátum | Kompatibilitás | Funkciók |
|--------|--------------|----------|
| V1 (régi) | 2.7.x és régebbi firmware | Nyers protobuf-kódolás a 72-es porton. Csak pozíciómegosztást (PLI) és csevegést (GeoChat) támogat — az alakzatok, jelölők, útvonalak és más típusos CoT-események elvesznek |
| V2 (jelenlegi) | 2.8.0+ firmware | Tömör, zstd-tömörített kódolás a 78-as porton. A V1 összes funkciója mellett alakzatokat, jelölőket, útvonalakat, repülőgépeket, casevac-, vészhelyzeti és feladat-CoT-típusokat ad hozzá |

A csomópont a régebbi csomópontok régi V1-csomagjait továbbra is továbbítja akkor is, ha maga V2-t futtat, így a vegyes firmware-es mesh-hálózatok is működnek.

## Használat ATAK-kal

Beállítás után:
- a mesh-csomópontok jelölőként jelennek meg az ATAK-térképen, hívójellel
- a csevegőüzenetek átjuthatnak a mesh- és a TAK-hálózat között
- a pozíciófrissítések kétirányúan áramlanak az MT_SW és a TAK között
- a TAK Tracker csomópontok automatikusan sugározzák a PLI-t — pozíciójuk az ATAK-térképen látszik, ATAK-oldali beállítás nélkül
- Androidon a meshből érkező útvonalak `.zip` adatcsomagként is mentődnek a **Letöltések** mappába; az ATAK-ba importálva hozzáadják az útvonalat. A küldő által lerövidített útvonal neve „(incomplete)” jelzést kap, az érvénytelen koordinátájú ponttal vagy 64-nél több ponttal rendelkező útvonal pedig nem mentődik. Ugyanazon útvonal frissítése felülírja a fájlját, nem készít másolatot. Az alkalmazás újratelepítése után az útvonal első frissítése egy átnevezett másolatot ment, a későbbi frissítések pedig ezt írják felül. Android 9-es és régebbi verzióin a fájl helyette az alkalmazás saját mappájába, az `Android/data` alá kerül. Az asztali alkalmazás nem ment útvonalfájlokat

> ℹ️ **Megjegyzés:** A TAK-integrációhoz meghatározott csomópontszerepek szükségesek. A szokásos kliens-csomópontok nem vesznek automatikusan részt a TAK-műveletekben — bár a **Mesh–CoT átalakító** bekapcsolásával kontaktusként még megjelennek az ATAK-térképen.

## Hibaelhárítás

| Probléma | Ok | Megoldás |
|---------|-------------|---------|
| A csomópont nem jelenik meg az ATAK-térképen | Rossz Eszközszerep-beállítás, vagy a Mesh–CoT átalakító ki van kapcsolva | Állítsd a csomópont **Eszközszerep**-ét TAK-ra vagy TAK Trackerre. Hogy a sima (nem TAK-szerepű) csomópontok is megjelenjenek, kapcsold be a **Mesh–CoT átalakító**t a **Beállítások → Speciális → TAK-szerver** alatt |
| A pozíciófrissítések elavultak | A GPS-jel elveszett, vagy az időköz túl hosszú | Ellenőrizd a GPS állapotát; csökkentsd a pozíciósugárzási időközt a Pozíciókonfigurációban |
| Az ATAK „nincs kapcsolatban”-ot mutat | A helyi TAK-szerver ki van kapcsolva, vagy az ATAK máshová mutat | Ellenőrizd, hogy a **Helyi TAK-szerver engedélyezése** be van-e kapcsolva, és az ATAK a `127.0.0.1:8089`-hez csatlakozik-e — ha nem vagy biztos, importáld újra az exportált adatcsomagot |
| Alakzatok, jelölők vagy útvonalak nem jutnak át | A küldő csomópont régi V1-en (2.7.x vagy régebbi firmware) fut | Frissítsd a küldő csomópont firmware-ét 2.8.0+-ra a V2 adatformátumhoz |
| A CoT-adatok nem áramlanak | Csatornaeltérés | Minden TAK-csomópontnak ugyanazon a csatornán kell lennie, egyező titkosítással |

## Biztonsági szempontok

> 🔒 **Adatvédelem:** A TAK-adatok megosztják a pozíciódat és a hívójeled.
> A TAK-modul ugyanazt a csatornatitkosítást használja, mint a többi mesh-üzenet —
> érzékeny környezetben használj nem alapértelmezett kulcsú csatornát.

## Kapcsolódó témák

- [Beállítások — Modulok és rendszergazdai funkciók](settings-module-admin) — a TAK-modul konfigurációja
- [Csomópontok](nodes) — a TAK és a TAK Tracker szerepek a csomóponti listában
- [Térkép és útpontok](map-and-waypoints) — a csomópontok pozíciói a térképen
