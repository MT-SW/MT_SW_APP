---
title: Programos vertimas
parent: Naudotojo vadovas
nav_order: 17
last_updated: 2026-10-21
description: How the app and its documentation are translated via Crowdin, and guidelines for contributing translations.
aliases:
  - translate
  - crowdin
  - localization
---

# Programos vertimas

Programa ir jos dokumentacija verčiami per Crowdin – šis puslapis parodo, kaip prisidėti. Programa naudoja [Crowdin](https://crowdin.com/), kad tvarkytų bendruomenės vertimus ir vartotojo sąsajai, ir programos dokumentacijai.

## Kas verčiama

| Išteklius | Šaltinio vieta | Pastabos |
|---|---|---|
| Sąsajos tekstai | `core/resources/composeResources/values/strings.xml` | Mygtukai, etiketės, pranešimai ir visas naudotojui matomas tekstas |
| Nustatymų pavadinimai | `core/resources/composeResources/values/schema_strings.xml` | Mazgo nustatymų pavadinimai ir aprašymai, sugeneruoti iš mesh protobuf |
| Naudotojo vadovo puslapiai | `docs/en/user/*.md` | Programos dokumentacija, rodoma skyriuje Pagalba ir dokumentacija |
| Fastlane metaduomenys | `fastlane/metadata/android/en-US/` | Google Play įrašo pavadinimas, aprašymas ir pakeitimų žurnalai |

> ℹ️ **Pastaba:** Kūrėjo vadovo puslapiai yra tik anglų kalba. Kodui skirta dokumentacija, skirta prisidedantiems, nėra verčiama.

## Kaip prisidėti

1. **Apsilankykite Crowdin projekte.** Atverkite [pirminės programos Crowdin projektą](https://crowdin.com/project/meshtastic-android) ir prisijunkite arba sukurkite nemokamą paskyrą.
2. **Pasirinkite savo kalbą.** Pasirinkite esamą kalbą arba paprašykite naujos atidarydami problemą pirminiame projekte [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) (vertimai vykdomi pirminės programos projekte; dėl pačios MT_SW praneškite mums: Nustatymai → Pranešti apie klaidą ar idėją).
3. **Išverskite tekstus.** Crowdin kairėje rodo anglišką šaltinį, o dešinėje – jūsų vertimą. Išverskite kiekvieną tekstą ir išsaugokite.
4. **Peržiūrėkite kontekstą.** Daugelyje tekstų yra ekrano nuotraukų arba konteksto komentarų – pažiūrėkite juos, kad suprastumėte, kur tekstas rodomas programoje. Suplanuota užduotis atsisiunčia vertimus iš Crowdin ir atidaro pull request; jie pasirodo, kai pagrindinis kūrėjas jį sujungia ir išleidžiama nauja versija.

> 💡 **Patarimas:** Vertimus laikykite trumpus. Sąsajos tekstai dažnai rodomi mygtukuose, žymose ar siauruose stulpeliuose. Jei vertimas gerokai ilgesnis nei anglų originalas, apsvarstykite galimybę sutrumpinti, jei prasmė lieka aiški.

## Naujos kalbos pridėjimas

Jei jūsų kalbos nėra Crowdin:

1. Atidarykite problemą pirminiame projekte [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) ir paprašykite naujos lokalės.
2. Pagrindinis kūrėjas prideda kalbą prie Crowdin projekto.
3. Kai kalba pridėta, galite pradėti versti. Programa siūlo kiekvieną kalbą, turinčią tekstų aplanką, todėl pirmasis sinchronizavimas, į kurį įtraukiama jūsų kalba, ją įtraukia ir į programą.

## Kaip organizuojami vertimai

Android programa visiems naudotojui matomiems tekstams naudoja **Compose Multiplatform išteklius**:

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

Programos dokumentacija laikosi panašaus modelio aplanke `docs/`:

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

Programos tekstai ir dokumentacijos puslapiai naudoja tuos pačius lokalių pavadinimus, todėl `values-de` ir `docs/de` yra ta pati kalba. Dauguma jų yra tik kalbos kodas, kuris apima visus tos kalbos regionus. Kai kuriose kalbose reikia nurodyti regioną arba raštą: `pt-rBR` (portugalų, Brazilija), `zh-rTW` (kinų, tradicinė; paprastas `zh` yra supaprastinta) ir `b+sr+Latn` serbų lotyniškam raštui, kai paprastas `sr` yra kirilica. Serbų lotyniškų raštų programos tekstai kol kas sustabdyti; jos dokumentacijos puslapiai verčiami įprastai. Norvegų bokmål yra `nb`.

Programa seka jūsų telefono kalbą, nebent pasirinksite kitą skyriuje **Kalba** programos nustatymuose.

Puslapis, gautas iš Crowdin, žymimas **Bendruomenės vertimas** po pavadinimu programoje. Jei puslapis neturi Crowdin vertimo jūsų kalba, Android versija su Google (Google variantas) anglišką šaltinį išverčia automatiškai ir žymi **Automatinis vertimas**; FOSS ir kompiuterio versijose rodomas anglų puslapis. Jūsų Crowdin vertimas pakeičia mašininį, kai tik jis pasirodo.

## Vertimo gairės

- **Neverskite** techninių terminų, tokių kaip „LoRa“, „MQTT“, „BLE“, „TAK“, „SNR“ ar „RSSI“ – jie visur vienodi.
- **Išsaugokite žymeklius.** Tekstai, tokie kaip `%1$s` ar `%d`, užpildomi veikimo metu. Nepašalinkite jų ir nekeiskite jų tvarkos, nebent to reikalauja jūsų kalbos gramatika.
- **Laikykitės tono.** Programa kalba draugiškai ir tiesiai. Venkite pernelyg oficialios kalbos.
- **Išbandykite, jei įmanoma.** Pakeiskite savo telefono kalbą ir atidarykite programą, kad pamatytumėte, kaip vertimai atrodo kontekste.

## Klausimai?

Jei turite klausimų apie konkretaus teksto kontekstą arba reikia pagalbos pradedant, atidarykite diskusiją pirminio projekto [GitHub Discussions](https://github.com/orgs/meshtastic/discussions) puslapyje.

Ačiū, kad padedate plėsti MT_SW pasiekiamumą.

## Susijusios temos

- [Vienetai ir vietovė](units-and-locale) – kaip programa parenka skaičių, datos ir vienetų formatus jūsų regionui
- [Pagalba ir dokumentacija](help-and-docs) – programos dokumentacijos naršyklė, kurioje skelbiami šie puslapiai
- [Pradžia](onboarding) – kur naujas naudotojas pirmą kartą susiduria su išverstais tekstais
