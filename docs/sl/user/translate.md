---
title: Prevod aplikacije
parent: Uporabniški priročnik
nav_order: 17
last_updated: 2026-10-21
description: Kako se aplikacija in njena dokumentacija prevajata prek Crowdina ter smernice za prispevanje prevodov.
aliases:
  - translate
  - crowdin
  - localization
---

# Prevod aplikacije

Aplikacija in dokumentacija v aplikaciji se prevajata na Crowdinu – ta stran prikazuje, kako lahko prispevate. Aplikacija uporablja [Crowdin](https://crowdin.com/) za upravljanje skupnostnih prevodov tako uporabniškega vmesnika kot dokumentacije v aplikaciji.

## Kaj se prevaja

| Vir | Mesto vira | Opombe |
|---|---|---|
| Besedila vmesnika | `core/resources/composeResources/values/strings.xml` | Gumbi, oznake, sporočila in vse besedilo, vidno uporabniku |
| Imena nastavitev | `core/resources/composeResources/values/schema_strings.xml` | Imena in opisi nastavitev vozlišča, ustvarjeni iz mesh protobufov |
| Strani uporabniškega vodnika | `docs/en/user/*.md` | Dokumentacija v aplikaciji, prikazana v Pomoč in dokumentacija |
| Metapodatki za Fastlane | `fastlane/metadata/android/en-US/` | Naslov, opis in dnevniki sprememb na seznamu Google Play |

> ℹ️ **Opomba:** Strani razvijalskega vodnika so samo v angleščini. Dokumentacija za sodelavce, ki je namenjena programiranju, se ne prevaja.

## Kako prispevati

1. **Obiščite projekt na Crowdinu.** Odprite [Crowdin projekt izvirne aplikacije](https://crowdin.com/project/meshtastic-android) in se prijavite ali ustvarite brezplačen račun.
2. **Izberite svoj jezik.** Izberite obstoječ jezik ali zaprosite za novega tako, da na [GitHubu](https://github.com/meshtastic/Meshtastic-Android/issues/new) odprete prijavo v izvirnem projektu (prevodi se vodijo v Crowdin projektu izvirne aplikacije; za stvari, ki se tičejo samega MT_SW, nam sporočite: Nastavitve → Prijavi napako ali idejo).
3. **Prevajajte besedila.** Crowdin na levi prikazuje angleški izvirnik, na desni pa vaš prevod. Prevedite vsako besedilo in shranite.
4. **Preglejte kontekst.** Mnoga besedila imajo slike ali komentarje s kontekstom – preverite jih, da razumete, kje se besedilo pojavi v aplikaciji. Načrtovano opravilo prevzame prevode s Crowdina in odpre zahtevek za združitev; prevodi gredo v izdajo, ko ga vzdrževalec združi in izide nova različica.

> 💡 **Nasvet:** Prevode ohranite kratke. Besedila vmesnika se pogosto pojavijo v gumbih, značkah ali ozkih stolpcih. Če je prevod bistveno daljši od angleškega izvirnika, ga po možnosti skrajšajte, a pomen naj ostane jasen.

## Dodajanje novega jezika

Če vašega jezika ni na Crowdinu:

1. Na [GitHubu](https://github.com/meshtastic/Meshtastic-Android/issues/new) v izvirnem projektu odprite prijavo, s katero zaprosite za nov jezik.
2. Vzdrževalec doda jezik v projekt Crowdin.
3. Ko je jezik dodan, lahko začnete prevajati. Aplikacija ponuja vsak jezik, ki ima mapo z besedili, zato prva sinhronizacija, ki prinese vaš jezik, doda jezik tudi v aplikacijo.

## Kako so prevodi urejeni

Aplikacija za Android uporablja **Compose Multiplatform vire** za vsa besedila, vidna uporabniku:

```text
core/resources/composeResources/
├── values/              ← angleščina (privzeta)
│   └── strings.xml
├── values-de/           ← nemščina
│   └── strings.xml
├── values-fr/           ← francoščina
│   └── strings.xml
└── ...
```

Dokumentacija v aplikaciji sledi podobnemu vzorcu pod `docs/`:

```text
docs/
├── en/user/             ← angleški izvirnik (privzeti)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← francoščina
│   ├── onboarding.md
│   └── ...
├── de/user/             ← nemščina
│   └── ...
└── ...
```

Besedila aplikacije in strani dokumentacije uporabljajo enake oznake jezikov, zato `values-de` in `docs/de` vsebujeta isti jezik. Večina oznak je samo koda jezika, ki zajema vse regije tega jezika. Nekatere navajajo regijo ali pisavo, kjer jezik to potrebuje: `pt-rBR` (portugalščina, Brazilija), `zh-rTW` (kitajščina, tradicionalna; navadni `zh` je poenostavljena), in `b+sr+Latn` za srbščino v latinici, kjer je navadni `sr` cirilica. Besedila aplikacije v srbski latinici so zaenkrat na čakanju; njene strani dokumentacije se prevajajo kot običajno. Norveška bokmål je `nb`.

Aplikacija sledi jeziku vašega telefona, razen če izberete drugega pod **Jezik** v nastavitvah aplikacije.

Stran, ki prihaja s Crowdina, je pod naslovom označena z **Prevod skupnosti**. Če stran nima prevoda za vaš jezik, gradnja za Google različico Androida strani v angleščini samodejno prevede strojno in jo označi z **Samodejni prevod**; gradnje FOSS in namizne prikažejo angleško stran. Vaš prevod na Crowdinu nadomesti strojnega, takoj ko je objavljen.

## Smernice za prevajanje

- **Ne prevajajte** tehničnih izrazov, kot so "LoRa", "MQTT", "BLE", "TAK", "SNR" ali "RSSI" – ti so univerzalni.
- **Ohranite nadomestne znake.** Nizi, kot so `%1$s` ali `%d`, se napolnijo med delovanjem. Ne odstranjujte jih in ne spreminjajte njihovega vrstnega reda, razen če to zahteva slovnica vašega jezika.
- **Ujemite ton.** Aplikacija uporablja prijazen in neposreden ton. Izogibajte se preveč uradnemu jeziku.
- **Preizkusite, če je mogoče.** Spremenite jezik telefona in odprite aplikacijo, da vidite, kako prevodi izgledajo v kontekstu.

## Vprašanja?

Če imate vprašanja o kontekstu določenega besedila ali potrebujete pomoč pri začetku, odprite razpravo na strani [GitHub Discussions](https://github.com/orgs/meshtastic/discussions) izvirnega projekta.

Hvala, ker pomagate širiti doseg MT_SW.

## Sorodne teme

- [Enote in jezik](units-and-locale) – kako aplikacija izbere format števil, datumov in enot za vašo regijo
- [Pomoč in dokumentacija](help-and-docs) – brskalnik dokumentacije v aplikaciji, kjer so te strani objavljene
- [Uvod](onboarding) – kje novi uporabnik prvič sreča prevedena besedila
