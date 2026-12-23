---
title: Alkalmazásfunkciók
parent: Felhasználói útmutató
nav_order: 19
last_updated: 2026-10-21
description: Expose mesh capabilities to the Android system and on-device AI assistants such as Gemini, so they can run mesh workflows without opening the app.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Alkalmazásfunkciók

Az alkalmazásfunkciók az MT_SW képességeit elérhetővé teszik az Android-rendszer és az eszközön futó MI-asszisztensek (például a Gemini) számára az Android App Functions API-n keresztül. Ha be vannak kapcsolva, egy asszisztens felfedezheti és elindíthatja helyetted a mesh-munkafolyamatokat — például üzenet küldését vagy a mesh-állapot lekérdezését —, anélkül hogy meg kellene nyitnod az alkalmazást. Az alkalmazásfunkciók **csak a Google-változatú Android-buildeken** érhetők el.

> ℹ️ **Megjegyzés:** Ez különbözik az alkalmazáson belüli **Chirpy** asszisztenstől. Az alkalmazásfunkciók azt engedik, hogy a *rendszer* MI-asszisztense a meshedet kezelje; a Chirpy az MT_SW alkalmazáson belüli beszélgető asszisztens.

## Alkalmazásfunkciók bekapcsolása

Az alkalmazásfunkciókat a **Beállítások → Rendszer MI** menüpontból kezeled. A képernyőn ez van:

- Egy **fő kapcsoló** **„MI-hozzáférés engedélyezése”** felirattal, alatta az alcímmel: *„Rendszerszintű MI-asszisztensek (például Gemini) felfedezhetik és használhatják a mesh-funkciókat”*. Kikapcsolt állapotban semmi nem érhető el a rendszer számára.
- Egy **külön kapcsoló minden funkcióhoz**, így csak azokat a képességeket teszed elérhetővé, amelyeket akarsz.

> ⚠️ **Fontos:** Az alkalmazásfunkciók bekapcsolva érkeznek. Google-változatú buildeken a fő kapcsoló és minden egyes funkció, beleértve az **Üzenet küldése** funkciót is, alapból be van kapcsolva — így egy asszisztens olvashatja a mesh-adataidat és üzeneteket küldhet a meshedbe, amíg ki nem kapcsolod az **MI-hozzáférés engedélyezése** opciót.

A funkciók két csoportba vannak rendezve: az **Írási funkciók** szakasz (amelyek valamit megváltoztatnak vagy adatot küldenek a meshedbe), és az **Olvasási funkciók** szakasz (amelyek csak információt adnak vissza).

![Alkalmazásfunkciók képernyő a fő és a funkciónkénti kapcsolókkal](../../assets/screenshots/app-functions_settings.png)

A képernyőképen az **Üzenet küldése** és a **Legutóbbi üzenetek lekérése** ki van kapcsolva, hogy a funkciónkénti vezérlést szemléltesse; friss telepítésnél minden kapcsoló be van kapcsolva.

### Írási funkciók

| Funkció | Mit csinál |
|----------|--------------|
| **Üzenet küldése** | Szöveges üzenetet küld egy partnernek (közvetlen üzenet) vagy egy csatornára. A 228 bájtnál hosszabb szöveget visszautasítja, és percenként legfeljebb öt üzenetet küld, ezért az asszisztens által írt üzenetek legyenek rövidek. |

### Olvasási funkciók

| Funkció | Mit ad vissza |
|----------|-----------------|
| **Mesh-állapot lekérése** | Hogy csatlakozva vagy-e csomóponthoz, és hány csomópont van online. |
| **Csomóponti lista lekérése** | A meshedben lévő csomópontok listája. |
| **Csatorna-információ lekérése** | Információ a csatornáidról. |
| **Eszköz állapotának lekérése** | A csatlakoztatott csomópontod állapota. |
| **Csomópont részleteinek lekérése** | Részletes információ egy adott csomópontról. |
| **Mesh-mérések lekérése** | Telemetria és mérések a meshedből. |
| **Legutóbbi üzenetek lekérése** | A beszélgetéseidből származó legutóbbi üzenetek. |
| **Olvasatlan összesítő lekérése** | Az olvasatlan üzenetek összefoglalója. |

## Adatvédelem

> 🔒 **Adatvédelem:** Az **Üzenet küldése** funkció lehetővé teszi, hogy egy asszisztens a nevedben üzeneteket küldjön a meshedbe, az olvasási funkciók pedig csomópont-, üzenet- és mérési adatokat tesznek elérhetővé számára. Mivel mindegyik alapból be van kapcsolva, itt azt kell kikapcsolnod, amit nem akarsz, nem pedig bekapcsolnod, amit akarsz. Minden funkciónak saját kapcsolója van, az **MI-hozzáférés engedélyezése** pedig mindet egyszerre kikapcsolja.

## Kapcsolódó témák

- [Üzenetek és csatornák](messages-and-channels) — üzenetek küldése közvetlenül az alkalmazásban
- [Csomópontok](nodes) — a csomóponti lista, amelyből az olvasási funkciók dolgoznak
- [Csomópont-mérések](node-metrics) — a telemetria, amelyen a Mesh-mérések lekérése alapul
