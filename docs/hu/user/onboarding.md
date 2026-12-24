---
title: Első lépések
parent: Felhasználói útmutató
nav_order: 1
last_updated: 2026-12-18
description: Az első indítás beállítása — engedélyek, bevezető folyamat és a következő lépések a csomópont csatlakoztatása után.
aliases:
  - first-launch
  - setup
  - intro
---

# Első lépések

Ez az oldal az MT_SW Android-alkalmazás első indítási folyamatát írja le, azt, hogy melyik engedély mire való, és hogyan térhetsz vissza hozzájuk később.

## Első indítás

Amikor először nyitod meg az alkalmazást, egy bemutató folyamat végigvezet, amely beállítja a legfontosabb engedélyeket és beállításokat. Minden lépést sorrendben végezz el, vagy hagyd ki — ez a rész nem egyszeri ajánlat. Minden engedélyt később is áttekinthetsz és megadhatsz az alkalmazás **Beállítások** képernyőjének **Engedélyek** részében.

### Üdvözlő képernyő

Az üdvözlő képernyő három funkciósorral mutatja be az MT_SW-t:

| | |
|---|---|
| **Maradj kapcsolatban bárhol** | Kommunikálj mobilhálózat nélkül is a barátaiddal és a közösségeddel. |
| **Hozz létre saját hálózatokat** | Könnyen beállíthatsz privát mesh-hálózatokat biztonságos és megbízható kommunikációhoz távoli területeken. |
| **Kövesd és oszd meg a helyzetet** | Oszd meg a helyzetedet valós időben, és tartsd összehangban a csoportodat a beépített GPS-funkciókkal. |

A beállítási folyamat folytatásához koppints a **Kezdés** gombra.

![Üdvözlő képernyő](../../assets/screenshots/onboarding_welcome.png)

## Engedélyek

Az alkalmazás a beállítás során több engedélyt kér. Mindegyiknek konkrét célja van, és néhány az alapvető működéshez szükséges.

### Bluetooth-engedély

A Bluetooth az elsődleges kapcsolódási mód a telefonod és egy mesh-csomópont között. A **Bluetooth** képernyő megmutatja, mit ad neked az engedély:
- **Felfedezés** — közeli MT_SW-eszközök megtalálása és azonosítása.
- **Konfigurálás** — az eszköz beállításainak és csatornáinak vezeték nélküli kezelése.

Android 12-es és újabb verziókon az Android egyszer kéri a **Közeli eszközök** engedélyt, és ez az egy engedély fedi a keresést és a kapcsolódást is. Enélkül USB- vagy TCP-kapcsolatot kell használnod. Olyan hardveren, amelyen nincs Bluetooth LE, a beállítás kihagyja ezt a képernyőt.

### Helyadat-engedély

> ℹ️ **Megjegyzés:** Android 12-es és újabb verziókon a Bluetoothhoz nem kell helyadat. **Android 11-es és régebbi verziókon** egy helylépés van, a Bluetooth képernyőn, nem kettő — ezek a kiadások a Bluetooth-keresést helyadat-képességnek tekintik, ezért az alkalmazás a „Közeli eszközök” helyett a Helyadatot kéri. Kétszeri kérés azt a pontot közelítené, ahol az Android már egyáltalán nem mutatja a párbeszédablakot (Android 11-en a második elutasítás után; Android 10-en és régebbin a „Ne kérdezd újra” jelölőnégyzetnél). Android 12-es és újabb verziókon a két engedély külön van: a „Közeli eszközök” `neverForLocation` jelöléssel van deklarálva, és ha elutasítod a helyadatot, attól még megtalálhatsz és csatlakozhatsz csomóponthoz.

Az MT_SW a helyadatodat ezekre is használja:
- A pozíciód megjelenítése a mesh-térképen
- Távolságok számítása más csomópontokig
- A GPS-koordinátáid megosztása más mesh-tagokkal (ha engedélyezve van)

Android 12-es és újabb verziókon a pozíció mesh-megosztásához válaszd a **Pontos** lehetőséget: a hozzávetőleges engedély is megmutat a térképen, de a pozíciómegosztáshoz pontos helyadat kell.

Add meg a **„Csak az alkalmazás használata közben”** engedélyt. Az alkalmazás nem kér háttérben futó helyadatot — az `ACCESS_BACKGROUND_LOCATION` nincs a manifestjében —, ezért az Android nem kínál „Mindig” lehetőséget, és a pozíció-frissítések akkor történnek, amikor az alkalmazás előtérben fut, vagy előtérszolgáltatást futtat.

Ha elutasítod, a többi funkció továbbra is működik: Android 12-es és újabb verziókon a Bluetooth nem érintett, csak a térképes pozíció és a pozíciómegosztás tiltott le. Android 11-es és régebbi verziókon a Bluetooth-keresés is leáll, mert ehhez az engedélyhez van kötve az Android — és a kereséshez be kell kapcsolni a rendszer **Helymeghatározási szolgáltatásait** is.

### Értesítések engedélye

Az értesítések figyelmeztetnek:
- Bejövő üzenetekre csatornákról és közvetlen üzenetekből
- Új csomópontok csatlakozására a mesh-hez
- Alacsony akkumulátorszintre egy távoli csomóponton

Az értesítési beállítások később finomhangolhatók az Android rendszerbeállításaiban — az alkalmazás kategóriánként külön értesítési csatornát hoz létre (plusz néhány belső csatornát, például a háttérszolgáltatásét), így egyenként is engedélyezheted vagy elnémíthatod őket.

### Kritikus riasztások engedélye

A kritikus riasztások nagy prioritású értesítések, amelyek átütnek a Ne zavarjanak módon — vészhelyzeti mesh-riasztásokhoz és sürgős üzenetekhez.

Ez a lépés nem futásidejű engedélykérés. Nincs engedélyező vagy elutasító párbeszédablak: a gomb az alkalmazás **Riasztási értesítések** csatornájának Android-beállítási oldalát nyitja meg, ahol te magad kapcsolod be az áttörést. Koppints a **Kritikus riasztások beállítása** gombra ennek az oldalnak a megnyitásához, vagy a **Kihagyás** gombra a továbblépéshez — ugyanez az oldal később is elérhető az Android értesítési beállításaiból, az MT_SW-nél. Ez a lépés csak akkor jelenik meg, ha az előző képernyőn megadtad az értesítéseket; ha kihagyod vagy elutasítod őket, a beállítás ott véget ér.

### Engedélyek utólagos áttekintése

A **Beállítások** képernyő **Engedélyek** része összefoglalja, hogy az egyes futásidejű engedélyek hol állnak. Android 12-es és újabb verziókon öt sort mutat: **Közeli eszközök engedély** (Bluetooth), **Helyadat-engedély**, **Alkalmazás-értesítések**, **Kamera-engedély** (csatorna-, kontaktus- és csatlakozókód-QR-kódok beolvasásához) és **Helyi hálózati engedély** (a csomópontok megtalálásához és eléréséhez a Wi-Fi-hálózatodon). Olyan hardveren, amelyen nincs Bluetooth LE, a **Közeli eszközök engedély** sor kimarad. Android 11-es és régebbi verziókon egyetlen **Helyadat-engedély** sor fedi a Bluetooth-t és a helyadatot, így négy sor van. Az utolsó kettőt a beállítás során soha nem kérik, csak akkor, amikor egy funkció először igényli őket.

A rész *Minden engedélyezve* feliratot mutat, ha minden engedély megvan, *Nincs teendőd* feliratot, ha van olyan, amelyet még soha nem kértek, és egy számot, ha valamelyik megtagadott — ilyenkor a rész magától kinyílik. A sor koppintásával bármikor kinyithatod vagy becsukhatod:

| Állapot | Mit csinál a sor koppintása |
|---|---|
| **Engedélyezve** | Megnyitja a rendszeroldalt, hogy megnézhesd vagy visszavonhasd |
| **Még nem kérdezték** | Kéri az engedélyt |
| **Megtagadva — koppints az engedélyezéshez** | Elmagyarázza, mire való az engedély, majd újra kérdez, ha egyetértesz |
| **Letiltva — koppints a rendszerbeállítások megnyitásához** | Az Android már nem mutatja a párbeszédablakát, ezért ez a rendszeroldalt nyitja meg, ahol visszakapcsolhatod |
| **Ezen az Android-verzión nincs szükség rá** | Semmi — ez az engedély nem létezik a telefonodon |
| **Csak hozzávetőleges** | A helyadat sorában látszik, amikor a pozíciómegosztás be van kapcsolva, az Android pedig csak hozzávetőleges helyadatot ad. A megosztáshoz pontos helyadat kell |

Ez leginkább az értesítéseknél fontos. Ha a beállítás során elutasítod őket, ez a sor az út vissza: az Android azután már nem mutatja a párbeszédablakot, hogy határozottan elutasítottad (másodszor), és ekkor a sor **Letiltva** állapotba vált, és a rendszerbeállítások oldalára visz. Az értesítési kérés csak Android 13-as és újabb verziókon létezik — régebbi verziókon az értesítések alapértelmezetten be vannak kapcsolva, és az Android saját beállításaiban kezelhetők.

## A beállítás után

Az engedélyek megadása után az alkalmazás megnyitja a fő felületet. Az első lépésed legyen mesh-csomópont csatlakoztatása — részletes útmutatóért lásd a [Csatlakozások](connections) oldalt. Az a csomópont, amelynek még nincs LoRa-régiója, az első csatlakozáskor vezetett beállítást indít — lásd az [Első csatlakozás után](connections#az-első-csatlakozás-után) részt.

> 💡 **Tipp:** Ha a beállítás során kihagytál engedélyeket, nyisd meg az alkalmazás **Beállítások** képernyőjének **Engedélyek** részét. Minden futásidejű engedély ott van felsorolva az aktuális állapotával és egy visszaút-lehetőséggel — beleértve az értesítéseket is, amelyekre a rendszer nem kérdez rá magától másodszor.

A funkciók a szükség pillanatában is kérnek engedélyt. A **Csatlakozás** fülön a listában lévő eszközök fölötti kártya elmagyarázza, mire való a Bluetooth-engedély, és felajánlja az **Engedély megadása** gombot; amint az Android már nem kérdez, ez a gomb **Beállítások megnyitása** lesz.

## Google TV-n

> A tévés változatot egyelőre nem adjuk ki.

Az alkalmazás telepíthető Google TV-re, és csak a távirányítóval is működik. A beállítás a Bluetooth-lépés után véget ér. A fókusz gyűrűként látszik, a csomópont- és a kontaktuslista az első sorukon nyílik meg, a képernyő tartalmából a **Vissza** az aktív fülre visz, a második **Vissza** pedig a főképernyőre. A térképen a **Kiválasztás** a D-pad-del való mozgatást indítja, újabb **Kiválasztás** nagyít, nyomva tartva kicsinyít, a **Vissza** pedig kilép. A **Csatornák** képernyőn minden csatornánál ott van a **Mozgatás felfelé**, a **Mozgatás lefelé** és a **Törlés** gomb.

Új vagy a mesh-hálózatokban? A meshtastic.org [kezdő útmutatója](https://meshtastic.org/docs/getting-started) a hardverválasztásról, a csomópont kezdeti beállításáról és az első mesh-hálózatodról szól.

## Kapcsolódó témák

- [Csatlakozások](connections) — az első csomópont párosítása
- [Üzenetek és csatornák](messages-and-channels) — az első üzenet elküldése
- [Csomópontok](nodes) — ki más van a mesh-hálózatodon
- [Térkép és útpontok](map-and-waypoints) — a csomópontok pozíciójának megtekintése
- [Beállítások — Eszköz és felhasználó](settings-radio-user) — a csomópont és a felhasználói profil beállítása
