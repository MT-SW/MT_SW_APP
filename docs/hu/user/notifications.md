---
title: Értesítések
parent: Felhasználói útmutató
nav_order: 18
last_updated: 2026-12-22
description: What each MT_SW notification is for, how to silence one kind without the others, and what you can do from a message notification or a watch.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Értesítések

Az MT_SW értesítést küld, ha a meshen valami rád szorul, miközben az alkalmazás nincs látótávolságon belül: üzenet, új csomópont, alacsony akkumulátor vagy értesítés a csomópontodtól. Minden típus külön Android-értesítési kategória, így az egyiket elnémíthatod, a többit megtartva.

## Értesítési kategóriák

A kategóriák megtekintéséhez koppints az **Alkalmazás-értesítések** sorra a **Beállítások** **Információ** szakaszában. Ez megnyitja az Android értesítési beállításait az MT_SW-hez, ahol a kategóriák három csoportban találhatók.

iPhone/iPad-en ez a sor **Értesítések (iPhone-beállításokban)** néven szerepel, és megnyitja az alkalmazás oldalát az iPhone Beállításaiban. Itt van a rendszer értesítési beállítása (hang, bannerek, jelvény, zárolási képernyő), valamint a kapcsolók, amelyek megadják, mely események jelenjenek meg értesítésként: közvetlen üzenet, új csomópontok, alacsony akkumulátor, reakciók, útpontok és a hang, amikor az alkalmazás nyitva van. Az iPhone-beállításokban tett változtatás azonnal érvényesül, és az alkalmazás saját változtatásai (például az új csomópont-értesítések automatikus kikapcsolása egy eseménynél) is ott jelennek meg.

| Csoport | Kategória | Ezért küldjük | Koppintásra ez nyílik meg |
|---|---|---|---|
| Üzenetek | Közvetlen üzenet értesítések | Neked közvetlenül küldött üzenet | A beszélgetés |
| Üzenetek | Általános üzenet értesítések | Az egyik csatornád üzenete | A csatorna |
| Üzenetek | Reakció értesítések | Egy üzenetre adott emoji-reakció valamelyik beszélgetésedben | A beszélgetés |
| Üzenetek | Útpont értesítések | Megosztott útpont a meshen, vagy geokerítés-átlépés | Az útpont a térképen |
| Üzenetek | Riasztás értesítések | Kritikus riasztás egy csomóponttól | A beszélgetés |
| Mesh | Új csomópont értesítések | Először hallott csomópont | A csomópont részletei, vagy a csomóponti lista, ha több új van |
| Mesh | Csomópont-őr | Csomópont, amely hosszabb ideig néma, mint az őrben beállított idő | A csomópont részletei |
| Mesh | Mesh-meghívó értesítések | Meghívás egy közeli meshbe | Helyi mesh-felfedezés |
| Mesh | Alacsony akkumulátor értesítések (kedvenc csomópontok) | Egy kedvenc csomópont akkumulátora fogy | A csomópont részletei |
| Eszköz | Szolgáltatási értesítések | A csomópontoddal fennálló kapcsolat, amíg az alkalmazás a háttérben fut | Az alkalmazás |
| Eszköz | Alacsony akkumulátor értesítések | A csomópontod akkumulátora fogy | A csomópont részletei |
| Eszköz | Eszközértesítések | Értesítések a csomópontodtól, például kulcs-ellenőrzési kérések és biztonsági figyelmeztetések | Az alkalmazás |
| Eszköz | Frissítési és kapcsolati értesítések | Firmware-frissítés a csomópontodhoz, vagy újracsatlakozási probléma | Firmware-frissítés, vagy Csatlakozások |

Alapból a közvetlen üzenetek, a riasztások és a csomópontodtól érkező értesítések felugranak a képernyőn, a mesh-meghívók és a szolgáltatási értesítés hang nélkül érkezik, a többi pedig hangot ad. Az Android megjegyzi, amit egy kategórián változtatsz, az alkalmazás pedig nem tudja visszaállítani.

A riasztás értesítések riasztóhangot játszanak. Ha a „Ne zavarjanak” módban is át akarod engedni őket, nyisd meg a kategóriát, és engedélyezd, hogy felülírja a „Ne zavarjanak” módot — ezt a lépést a beállításnál a [Első lépések](onboarding#kritikus-riasztások-engedélye) ajánlja fel.

Az új csomópontok egyetlen közös értesítést kapnak, amely megszámolja őket, és az legfrissebb ötöt listázza. Legfeljebb 15 percenként egyszer riaszt, a köztes frissítések hang nélkül jönnek.

A szolgáltatási értesítés a sávban marad, amíg az MT_SW a háttérben csatlakoztatva van. Mutatja a kapcsolat állapotát, és a folyamatot is, amíg firmware-frissítés vagy előbeállítás-keresés fut. Android 16-tól kezdve [adaptív értesítéssé](connections#adaptív-értesítések) alakíthatod, amely a meshedet vagy egy csomópontot mutatja az állapotsávban.

TV-n az alkalmazás kilépéskor lekapcsolódik a csomópontodról, miután bármilyen firmware-frissítés vagy előbeállítás-keresés befejeződött, és amikor újra megnyitod, újracsatlakozik.

> ℹ️ **Megjegyzés:** Az asztali alkalmazásnak nincsenek értesítési kategóriái. Helyette a saját beállításaiból kapcsolja az értesítéseket, amit a [Értesítési beállítások](desktop#értesítési-beállítások) fejezet ír le.

## Amikor egy üzenet értesít

Egy értesítés gyűjti össze minden beszélgetés legutóbbi üzeneteit. Az, hogy egy új üzenet hozzáadódik-e, attól függ, hol vagy:

- **Azt a beszélgetést olvasod:** semmi nem jelenik meg, mert az üzenet már a képernyődön van.
- **Az alkalmazásban, más képernyőn:** az értesítés hang nélkül frissül.
- **Bárhol máshol:** az értesítés frissül, és értesít, a kategóriája beállítása szerint.

Egy beszélgetés vagy csatorna némítása megszünteti az értesítéseit, kivéve, ha az üzenet megemlít téged. Egy csomópont némítása akkor is megszünteti az értesítéseit, ha megemlít téged. A némítás módját a [Üzenetek és csatornák](messages-and-channels) fejezet írja le. A kritikus riasztás akkor is értesít, ha éppen azt a beszélgetést olvasod; csak a némítás hallgattatja el. Az eszközön némított csatorna a telefonon is néma, kivéve a kritikus riasztást vagy azt az üzenetet, amely megemlít téged.

## Műveletek egy értesítésből

Az üzenetértesítésnek három művelete van:

- **Válasz** üzenetet küld abba a beszélgetésbe anélkül, hogy megnyitnád az alkalmazást. Az értesítés ezután frissül, és megmutatja a válaszodat.
- **Olvasottnak jelölés** törli a beszélgetés olvasatlan számlálóját, és elveti az értesítést.
- **👍** a legújabb üzenetre hüvelykujjas reakciót ad.

Android 11-től kezdve egy üzenetértesítés lebegő buborékként is megnyitható, amelyet a [Beszélgetési buborékok](messages-and-channels#beszélgetési-buborékok) ír le.

## Órán

A telefonoddal párosított Wear OS óra az összes MT_SW-értesítést megjeleníti, kivéve a szolgáltatási értesítést, amelyet az Android a telefonon tart, mert soha nem tűnik el. Az üzenetértesítés műveletei az órán is megmaradnak, és az órán a **Válasz** felajánlhat javasolt válaszokat. Az óra saját értesítési beállításai döntik el, hogy egyáltalán megjelenik-e rajta az MT_SW.

## Tesztértesítések

A Beállításokban (asztali gépen és telefonon) három tesztgomb van: „Riasztás tesztelése (SOS)”, „Értesítés tesztelése az eszköztől” és „Új csomópont értesítésének tesztelése”. Ezek azonnal megmutatják, hogyan néznek ki az értesítések, és hogy egyáltalán megérkeznek-e, anélkül, hogy valódi eseményre várnál. A beállításokban kikapcsolt típus tesztként sem érkezik meg. A csomópont-őr tesztje a csomópont részleteiben van.

## Kapcsolódó témák

- [Üzenetek és csatornák](messages-and-channels) — beszélgetések és csomópontok némítása, buborékok és üzenetállapotok
- [Első lépések](onboarding) — az értesítési és kritikus riasztási lépések a beállításnál
- [Firmware-frissítések](firmware) — a képernyő, amelyet egy frissítési értesítés megnyit
- [Helyi mesh-felfedezés](discovery) — mit kínál egy mesh-meghívás
