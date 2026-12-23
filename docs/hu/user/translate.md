---
title: Az alkalmazás fordítása
parent: Felhasználói útmutató
nav_order: 17
last_updated: 2026-10-21
description: How the app and its documentation are translated via Crowdin, and guidelines for contributing translations.
aliases:
  - translate
  - crowdin
  - localization
---

# Az alkalmazás fordítása

Az alkalmazást és az alkalmazáson belüli súgót a Crowdinen fordítják — ez a lap mutatja meg, hogyan szállhatsz be. Az alkalmazás a [Crowdint](https://crowdin.com/) használja a közösségi fordítások kezelésére, mind a felhasználói felülethez, mind az alkalmazáson belüli dokumentációhoz.

## Mi kerül lefordításra

| Erőforrás | Forrás helye | Megjegyzés |
|---|---|---|
| Felhasználói felület szövegei | `core/resources/composeResources/values/strings.xml` | Gombok, címkék, üzenetek és minden felhasználónak látható szöveg |
| Beállítások nevei | `core/resources/composeResources/values/schema_strings.xml` | A csomópont beállításainak nevei és leírásai, a mesh-protobufokból generálva |
| Felhasználói útmutató oldalai | `docs/en/user/*.md` | A Súgóban és dokumentációban megjelenő, alkalmazáson belüli dokumentáció |
| Fastlane-metaadatok | `fastlane/metadata/android/en-US/` | A Google Play-lista címe, leírása és változásnaplója |

> ℹ️ **Megjegyzés:** A fejlesztői útmutató oldalai csak angolul vannak. A közreműködőknek szánt, kódközpontú dokumentáció nincs lefordítva.

## Hogyan segíthetsz

1. **Látogasd meg a Crowdin-projektet.** Nyisd meg az [eredeti alkalmazás Crowdin-projektjét](https://crowdin.com/project/meshtastic-android), és jelentkezz be, vagy hozz létre egy ingyenes fiókot.
2. **Válaszd ki a nyelvedet.** Válassz egy meglévő nyelvet, vagy kérj újat úgy, hogy hibajegyet nyitsz az eredeti projektben a [GitHubon](https://github.com/meshtastic/Meshtastic-Android/issues/new) (a fordítások az eredeti alkalmazás projektjében futnak; az MT_SW-t érintő dolgokat nekünk jelezd: Beállítások → Hiba vagy ötlet jelentése).
3. **Fordítsd a szövegeket.** A Crowdin bal oldalon mutatja az angol forrást, a jobb oldalon a fordításodat. Fordíts le minden szöveget, és mentsd.
4. **Nézd át a kontextust.** Sok szöveghez tartozik kép vagy kontextus-megjegyzés — ezeket nézd meg, hogy lásd, hol jelenik meg a szöveg az alkalmazásban. Egy ütemezett feladat lehúzza a fordításokat a Crowdinről, és nyit egy pull requestet; ezek akkor kerülnek ki, ha egy karbantartó összefésüli, és megjelenik egy új build.

> 💡 **Tipp:** Tartsd rövidnek a fordításokat. A felhasználói felület szövegei gyakran gombokban, chipekben vagy keskeny oszlopokban jelennek meg. Ha a fordítás lényegesen hosszabb az angol eredetinél, érdemes rövidíteni, ha a jelentés így is érthető marad.

## Új nyelv hozzáadása

Ha a nyelved nincs a Crowdinen:

1. Nyiss hibajegyet az eredeti projektben a [GitHubon](https://github.com/meshtastic/Meshtastic-Android/issues/new), és kérd az új nyelvet.
2. Egy karbantartó hozzáadja a nyelvet a Crowdin-projekthez.
3. Miután hozzáadták, elkezdheted a fordítást. Az alkalmazás minden olyan nyelvet kínál, amelynek van szövegmappája, így az első szinkronizálás, amely a tiedet behozza, hozzáadja az alkalmazáshoz.

## Hogyan vannak a fordítások rendezve

Az Android-alkalmazás a **Compose Multiplatform erőforrásait** használja minden felhasználónak látható szöveghez:

```text
core/resources/composeResources/
├── values/              ← English (default)
│   └── strings.xml
├── values-de/           ← German
│   └── strings.xml
├── values-fr/           ← French
│   └── strings.xml
└── ...
```

Az alkalmazáson belüli dokumentáció hasonló mintát követ a `docs/` alatt:

```text
docs/
├── en/user/             ← English source (default)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← French
│   ├── onboarding.md
│   └── ...
├── de/user/             ← German
│   └── ...
└── ...
```

Az alkalmazás- és dokumentációs oldalak ugyanazokat a nyelvkódokat használják, így a `values-de` és a `docs/de` ugyanazt a nyelvet tartalmazza. A legtöbb egyszerű nyelvkód, amely a nyelv minden régióját lefedi. Néhány régiót vagy írásmódot is megnevez, ahol a nyelvnek szüksége van rá: `pt-rBR` (portugál, Brazília), `zh-rTW` (kínai, hagyományos; a sima `zh` az egyszerűsített), és `b+sr+Latn` a latin írású szerbhez, ahol a sima `sr` cirill. A latin írású szerb alkalmazás-szövegek egyelőre szünetelnek; a dokumentációs oldalai a szokásos módon fordítódnak. A norvég bokmål a `nb`.

Az alkalmazás a telefonod nyelvét követi, hacsak nem választasz egyet az alkalmazás beállításainak **Nyelv** pontjában.

A Crowdinről érkező oldal címe alatt az alkalmazásban **Közösség fordította** felirat látszik. Ha egy oldalnak nincs Crowdin-fordítása a nyelvedhez, a Google-változatú Android-build az angol forrást menet közben gépileg lefordítja, és **Automatikusan fordítva** felirattal jelöli; a FOSS- és asztali buildek az angol oldalt mutatják. A Crowdin-fordításod felülírja a gépi fordítást, amint megérkezik.

## Fordítási irányelvek

- **Ne fordítsd** az olyan technikai kifejezéseket, mint a „LoRa”, „MQTT”, „BLE”, „TAK”, „SNR” vagy „RSSI” — ezek mindenütt ugyanúgy használatosak.
- **Hagyd érintetlenül a helyőrzőket.** Az olyan szövegekbe, mint a `%1$s` vagy a `%d`, futásidőben kerülnek be az értékek. Ne távolítsd el és ne cseréld fel őket, hacsak a nyelvtanod nem kívánja.
- **Igazodj a hangnemhez.** Az alkalmazás barátságos, közvetlen hangot használ. Kerüld a túl hivatalos nyelvezetet.
- **Teszteld, ha tudod.** Válts a telefonod nyelvére, és nyisd meg az alkalmazást, hogy lásd, hogyan néznek ki a fordítások a helyükön.

## Kérdésed van?

Ha kérdésed van egy konkrét szöveg kontextusáról, vagy segítség kell a kezdéshez, nyiss megbeszélést az [eredeti projekt GitHub Discussions](https://github.com/orgs/meshtastic/discussions) oldalán.

Köszönjük, hogy segítesz az MT_SW elérését bővíteni.

## Kapcsolódó témák

- [Mértékegységek és területi beállítások](units-and-locale) — hogyan választja ki az alkalmazás a szám-, dátum- és mértékegység-formátumot a régiódhoz
- [Súgó és dokumentáció](help-and-docs) — az alkalmazáson belüli dokumentációböngésző, ahová ezek az oldalak kerülnek
- [Első lépések](onboarding) — ahol egy új felhasználó először találkozik a lefordított szövegekkel
