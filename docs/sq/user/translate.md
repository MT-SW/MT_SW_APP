---
title: Përkthimi i aplikacionit
parent: Udhëzuesi i përdoruesit
nav_order: 17
last_updated: 2026-10-21
description: How the app and its documentation are translated via Crowdin, and guidelines for contributing translations.
aliases:
  - translate
  - crowdin
  - localization
---

# Përkthimi i aplikacionit

Aplikacioni dhe dokumentacioni i tij brenda aplikacionit përkthehen në Crowdin — kjo faqe tregon si të kontribuoni në përkthim. Aplikacioni përdor [Crowdin](https://crowdin.com/) për të menaxhuar përkthimet e komunitetit për ndërfaqen e përdoruesit dhe dokumentacionin brenda aplikacionit.

## Çfarë përkthehet

| Burimi | Vendndodhja e burimit | Shënime |
|---|---|---|
| Tekstet e ndërfaqes | `core/resources/composeResources/values/strings.xml` | Butona, etiketa, mesazhe dhe çdo tekst i dukshëm për përdoruesin |
| Emrat e cilësimeve | `core/resources/composeResources/values/schema_strings.xml` | Emrat dhe përshkrimet e cilësimeve të nyjes, të krijuara nga protobufet e mesh-it |
| Faqet e Udhëzuesit për përdoruesit | `docs/en/user/*.md` | Dokumentacioni brenda aplikacionit që shfaqet te Ndihma dhe dokumentacioni |
| Metadatat e Fastlane | `fastlane/metadata/android/en-US/` | Titulli, përshkrimi dhe ndryshimet e listimit në Google Play |

> ℹ️ **Shënim:** Faqet e Udhëzuesit për zhvilluesit janë vetëm në anglisht. Dokumentacioni me theks në kod për kontribuuesit nuk përkthehet.

## Si të kontribuoni

1. **Vizitoni projektin në Crowdin.** Hapni [projektin Crowdin të aplikacionit origjinal](https://crowdin.com/project/meshtastic-android) dhe hyni ose krijoni një llogari falas.
2. **Zgjidhni gjuhën tuaj.** Zgjidhni një gjuhë ekzistuese ose kërkoni një të re duke hapur një çështje në projektin origjinal në [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) (përkthimet bëhen në projektin e aplikacionit origjinal; për gjërat që lidhen vetë me MT_SW, raportojeni te ne: Cilësimet → Raporto një gabim ose ide).
3. **Përktheni tekstet.** Crowdin shfaq burimin anglisht në të majtë dhe përkthimin tuaj në të djathtë. Përktheni çdo tekst dhe ruajeni.
4. **Shqyrtoni kontekstin.** Shumë tekste kanë imazhe ose koment konteksti — kontrolloni këto për të kuptuar ku shfaqet teksti në aplikacion. Një punë e planifikuar merr përkthimet nga Crowdin dhe hap një kërkesë për ndryshim; ato dalin në përdorim kur një mirëmbajtës e bashkon atë dhe del një version i ri.

> 💡 **Këshillë:** Mbajini përkthimet të shkurtra. Tekstet e ndërfaqes shfaqen shpesh në butona, çipa ose kolona të ngushta. Nëse një përkthim është dukshëm më i gjatë se origjinali anglisht, shkurtoni aty ku kuptimi mbetet i qartë.

## Shtimi i një gjuhe të re

Nëse gjuha juaj nuk është në Crowdin:

1. Hapni një çështje në projektin origjinal në [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) duke kërkuar gjuhën e re.
2. Një mirëmbajtës e shton gjuhën në projektin Crowdin.
3. Pasi të shtohet, mund të filloni të përktheni. Aplikacioni ofron çdo gjuhë që ka një dosje tekstesh, prandaj sinkronizimi i parë që sjell tuajën e shton atë në aplikacion.

## Si janë organizuar përkthimet

Aplikacioni Android përdor **burimet e Compose Multiplatform** për të gjitha tekstet e dukshme për përdoruesin:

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

Dokumentacioni brenda aplikacionit ndjek një model të ngjashëm nën `docs/`:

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

Tekstet e aplikacionit dhe faqet e dokumentacionit përdorin të njëjtat emra gjuhësh, prandaj `values-de` dhe `docs/de` mbajnë të njëjtën gjuhë. Shumica janë vetëm kodi i gjuhës, që mbulon çdo rajon të asaj gjuhe. Disa emërtojnë një rajon ose shkrim aty ku gjuha e kërkon këtë: `pt-rBR` (portugalishtja, Brazil), `zh-rTW` (kinezishtja, tradicionale, ku `zh` i thjeshtë është e thjeshtuara), dhe `b+sr+Latn` për serbishten me alfabet latin, ku `sr` i thjeshtë është cirilik. Tekstet e aplikacionit në serbishten latine janë në pritje për momentin; faqet e dokumentacionit të saj përkthehen si zakonisht. Norvegjishtja Bokmål është `nb`.

Aplikacioni ndjek gjuhën e telefonit tuaj, përveç nëse zgjidhni një tjetër te **Gjuha** në cilësimet e aplikacionit.

Një faqe që vjen nga Crowdin shënohet me **Përkthyer nga komuniteti** nën titull në aplikacion. Nëse një faqe nuk ka përkthim në Crowdin për gjuhën tuaj, versioni Android me stilin Google e përkthen me makinë burimin anglisht gjatë shfaqjes dhe e shënon me **Përkthyer automatikisht**; versionet FOSS dhe për kompjuter shfaqin faqen anglisht. Përkthimi juaj në Crowdin zëvendëson atë të makinës sapo të dalë.

## Udhëzimet e përkthimit

- **Mos përktheni** terme teknike si "LoRa", "MQTT", "BLE", "TAK", "SNR" ose "RSSI" — këto janë universale.
- **Ruani vendmbajtësit të paprekur.** Tekstet si `%1$s` ose `%d` plotësohen gjatë ekzekutimit. Mos i hiqni ose renditni ato përveç nëse gramatika e gjuhës suaj e kërkon.
- **Përputhuni me tonin.** Aplikacioni përdor një zë miqësor dhe të drejtpërdrejtë. Shmangni gjuhën tepër zyrtare.
- **Testoni nëse është e mundur.** Ndryshoni gjuhën e telefonit tuaj dhe hapni aplikacionin për të parë si duken përkthimet në kontekst.

## Pyetje?

Nëse keni pyetje për kontekstin e një teksti të caktuar ose keni nevojë për ndihmë për të filluar, hapni një diskutim në faqen e [GitHub Discussions të projektit origjinal](https://github.com/orgs/meshtastic/discussions).

Faleminderit që ndihmoni të zgjerohet arritja e MT_SW.

## Tema të lidhura

- [Njësitë dhe gjuha](units-and-locale) — si zgjedh aplikacioni formatet e numrave, datave dhe njësive për rajonin tuaj
- [Ndihma dhe dokumentacioni](help-and-docs) — shfletuesi i dokumentacionit brenda aplikacionit ku publikohen këto faqe
- [Fillimi](onboarding) — ku takon përdoruesi i ri për herë të parë tekstet e përkthyera
