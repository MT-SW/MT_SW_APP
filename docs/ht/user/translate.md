---
title: Tradui aplikasyon an
parent: Gid Itilizatè
nav_order: 17
last_updated: 2026-10-21
description: Kijan aplikasyon an ak dokimantasyon li tradui atravè Crowdin, ak regleman pou kontribye tradiksyon.
aliases:
  - translate
  - crowdin
  - localization
---

# Tradui aplikasyon an

Aplikasyon an ak dokimantasyon andedan li tradui sou Crowdin — paj sa a montre kijan pou kontribye. Aplikasyon an sèvi ak [Crowdin](https://crowdin.com/) pou jere tradiksyon kominotè yo pou entèfas itilizatè a ak dokimantasyon andedan aplikasyon an.

## Sa ki tradui

| Resous | Kote sous la ye | Nòt |
|---|---|---|
| Tèks entèfas | `core/resources/composeResources/values/strings.xml` | Bouton, etikèt, mesaj, ak tout tèks ki vizib pou itilizatè a |
| Non paramèt yo | `core/resources/composeResources/values/schema_strings.xml` | Non ak deskripsyon paramèt nœud yo, ki jenere soti nan protobufs mesh yo |
| Paj Gid Itilizatè | `docs/en/user/*.md` | Dokimantasyon andedan aplikasyon an ki parèt nan Ed & Dokimantasyon |
| Metadone Fastlane | `fastlane/metadata/android/en-US/` | Tit, deskripsyon, ak chanjman Google Play |

> ℹ️ **Nòt:** Paj Gid Developè yo sèlman an angle. Dokimantasyon ki konsantre sou kòd pou kontribitè yo pa tradui.

## Ki jan kontribye

1. **Vizite pwojè Crowdin lan.** Louvri [pwojè Crowdin aplikasyon orijinal la](https://crowdin.com/project/meshtastic-android) epi konekte oswa kreye yon kont gratis.
2. **Chwazi lang ou.** Chwazi yon lang ki egziste deja oswa mande yon nouvo lang lè w louvri yon pwoblèm nan pwojè orijinal la sou [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) (tradiksyon yo kouri nan pwojè aplikasyon orijinal la; pou bagay ki konsène MT_SW li menm, rapòte bay nou: Paramèt → Rapòte yon erè oswa lide).
3. **Tradui tèks yo.** Crowdin montre sous angle a sou bò gòch epi tradiksyon ou a sou bò dwat. Tradui chak tèks epi sove.
4. **Revize kontèks la.** Anpil tèks gen imaj oswa kòmantè kontèks — gade yo pou konprann kote tèks la parèt nan aplikasyon an. Yon travay planifye rale tradiksyon yo soti nan Crowdin epi louvri yon pull request; yo pibliye yo yon fwa yon mentni fizyone l epi yon nouvo bild sòti.

> 💡 **Konsèy:** Kenbe tradiksyon yo kout. Tèks entèfas yo souvan parèt nan bouton, chip, oswa kolòn etwat. Si yon tradiksyon long anpil pase orijinal angle a, konsidere abreje l lè sans lan rete klè.

## Ajoute yon nouvo lang

Si lang ou pa nan lis Crowdin:

1. Louvri yon pwoblèm nan pwojè orijinal la sou [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) pou mande nouvo lokal la.
2. Yon mentni ajoute lang lan nan pwojè Crowdin lan.
3. Yon fwa li ajoute, ou ka kòmanse tradui. Aplikasyon an ofri chak lang ki gen yon dosye tèks, kidonk premye senkronizasyon ki pote pa ou a ajoute l nan aplikasyon an.

## Ki jan tradiksyon yo òganize

Aplikasyon Android a sèvi ak **resous Compose Multiplatform** pou tout tèks ki vizib pou itilizatè yo:

```text
core/resources/composeResources/
├── values/              ← Angle (default)
│   └── strings.xml
├── values-de/           ← Alman
│   └── strings.xml
├── values-fr/           ← Franse
│   └── strings.xml
└── ...
```

Dokimantasyon andedan aplikasyon an swiv yon modèl ki sanble anba `docs/`:

```text
docs/
├── en/user/             ← Sous angle (default)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← Franse
│   ├── onboarding.md
│   └── ...
├── de/user/             ← Alman
│   └── ...
└── ...
```

Tèks aplikasyon an ak paj dokimantasyon yo itilize menm non lokal yo, kidonk `values-de` ak `docs/de` kenbe menm lang lan. Pifò se yon kòd lang senp, ki kouvri tout rejyon lang sa a. Gen kèk ki nonmen yon rejyon oswa yon script kote lang lan bezwen l: `pt-rBR` (Pòtigè, Brezil), `zh-rTW` (Chinwa, tradisyonèl, kote `zh` senp se senplifye), ak `b+sr+Latn` pou Sèb ki ekri ak alfabè Latin, kote `sr` senp se kirilik. Tèks aplikasyon Sèb Latin yo ap tann pou kounye a; paj dokimantasyon yo tradui nòmalman. Nòvejyen Bokmål se `nb`.

Aplikasyon an swiv lang telefòn ou a sof si ou chwazi youn anba **Lang** nan paramèt aplikasyon an.

Yon paj ki soti nan Crowdin make **Tradui pa kominote a** anba tit li nan aplikasyon an. Si yon paj pa gen tradiksyon Crowdin pou lang ou, vèsyon Android Google la tradui sous angle a pa machin nan sou vòl epi make l **Tradui otomatikman** olye de sa; vèsyon FOSS ak òdinatè montre paj angle a. Tradiksyon Crowdin ou aranplase tradiksyon machin nan an menm tan li rive.

## Regleman tradiksyon

- **Pa tradui** tèm teknik tankou "LoRa", "MQTT", "BLE", "TAK", "SNR" oswa "RSSI" — yo inivèsèl.
- **Kenbe placeholder yo entak.** Tèks tankou `%1$s` oswa `%d` ranpli pandan aplikasyon an ap mache. Pa retire oswa chanje lòd yo sof si gramè lang ou a mande sa.
- **Matche ton lan.** Aplikasyon an sèvi ak yon vwa zanmi ak dirèk. Evite langaj twò fòmèl.
- **Teste si w kapab.** Chanje lang telefòn ou epi louvri aplikasyon an pou wè kijan tradiksyon yo parèt nan kontèks.

## Kesyon?

Si ou gen kesyon sou kontèks yon tèks espesifik oswa ou bezwen èd pou kòmanse, louvri yon diskisyon sou paj [GitHub Discussions](https://github.com/orgs/meshtastic/discussions) pwojè orijinal la.

Mèsi paske w ap ede gaye MT_SW pi lwen.

## Tèm ki gen rapò

- [Inite ak lokal](units-and-locale) — kijan aplikasyon an chwazi fòma nimewo, dat, ak inite pou rejyon ou
- [Ed & Dokimantasyon](help-and-docs) — navigatè dokimantasyon andedan aplikasyon an kote paj sa yo pibliye
- [Kòmanse](onboarding) — kote yon nouvo itilizatè premyèman rankontre tèks tradui yo
