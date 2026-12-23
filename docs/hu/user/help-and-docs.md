---
title: Súgó és alkalmazáson belüli dokumentáció
parent: Felhasználói útmutató
nav_order: 21
last_updated: 2026-10-21
description: Browse this documentation inside the app, search it, and ask Chirpy — the on-device AI assistant — questions about MT_SW.
aliases:
  - help
  - docs-browser
  - chirpy
  - assistant
---

# Súgó és alkalmazáson belüli dokumentáció

Ez a felhasználói dokumentáció **az alkalmazáson belül** is megvan, így az MT_SW elhagyása nélkül, internet nélkül is olvashatod. Nyisd meg a **Beállítások → Súgó és dokumentáció** menüpontból.

## Böngészés

A dokumentációböngésző listázza az összes felhasználói útmutató-oldalt. Koppints egy oldalra az olvasáshoz; a képek és a kereszthivatkozások itt is úgy működnek, ahogy itt.

![Az alkalmazáson belüli dokumentációböngésző tartalomjegyzéke](../../assets/screenshots/docs-browser_toc.png)

### Keresés

Koppints a dokumentációböngésző tetején lévő keresőmezőre, hogy megnyisd a teljes képernyős keresőnézetet. Írj be, hogy az oldalakat cím és kulcsszavak szerint szűrd — az eredmények gépelés közben frissülnek, ugyanezen mező alatt. A vissza nyíl vagy a billentyűzet keresés gombja bezárja a nézetet. A mező elrejtőzik, amíg lefelé görgetsz az oldallistában, és újra megjelenik, amikor felfelé görgetsz.

![Keresés az alkalmazáson belüli dokumentációban](../../assets/screenshots/docs-browser_search.png)

Egy megnyitott oldal a böngészőben:

![Az alkalmazásban megjelenített dokumentációs oldal](../../assets/screenshots/docs-browser_page.png)

### Oldalak a te nyelveden

Ha az alkalmazás angoltól eltérő nyelvre van állítva, a közösségi fordítással rendelkező oldal azon a nyelven nyílik meg, a címe alatt **Közösség fordította** felirattal. A Google-változatú Android-buildeken az olyan oldal, amelyhez nincs közösségi fordítás, angolul nyílik meg, majd a telefonon gépileg lefordítódik, **Automatikusan fordítva** felirattal jelölve. A FOSS- és asztali buildek az ilyen oldalt angolul mutatják.

## Chirpy — az MI-asszisztens

A **Chirpy** egyszerű nyelven válaszol az MT_SW-ről szóló kérdéseidre, a beépített dokumentációt használva forrásként. Koppints a Chirpy gombra a dokumentációböngészőben, írd be a kérdésedet, és válaszol a kapcsolódó oldalak linkjeivel együtt.

![A Chirpy MI-asszisztens egy kérdésre oldalhivatkozásokkal válaszol](../../assets/screenshots/docs-browser_chirpy.png)

A Chirpy csak Google-változatú Androidon érhető el. FOSS- és asztali buildeken az asszisztens gomb egyáltalán nem jelenik meg — ugyanez igaz arra a telefonra is, amelynek a hardvere nem bírja a helyi modellt. A böngészés és a dokumentációböngésző saját keresése minden platformon rendben működik.

> 🔒 **Adatvédelem:** A támogatott telefonokon, a Google-változatú buildben a Chirpy **az eszközön** fut, Gemini Nano modellel — a kérdéseid soha nem hagyják el a telefont. Az első használatkor egy kis modell töltődik le.

## Kapcsolódó témák

- [Az alkalmazás fordítása](translate) — hogyan fordítják le ezeket az oldalakat más nyelvekre
- [Alkalmazásfunkciók](app-functions) — a különálló rendszer-MI-integráció (a Chirpytől eltérő)
