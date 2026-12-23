---
title: Traducerea aplicației
parent: Ghidul utilizatorului
nav_order: 17
last_updated: 2026-10-21
description: How the app and its documentation are translated via Crowdin, and guidelines for contributing translations.
aliases:
  - translate
  - crowdin
  - localization
---

# Traducerea aplicației

Aplicația și documentația din aplicație se traduc pe Crowdin — această pagină arată cum puteți contribui. Aplicația folosește [Crowdin](https://crowdin.com/) pentru a gestiona traducerile făcute de comunitate, atât pentru interfața utilizatorului, cât și pentru documentația din aplicație.

## Ce se traduce

| Resursă | Locație sursă | Observații |
|---|---|---|
| Textele interfeței | `core/resources/composeResources/values/strings.xml` | Butoane, etichete, mesaje și tot textul vizibil pentru utilizator |
| Numele setărilor | `core/resources/composeResources/values/schema_strings.xml` | Numele și descrierile setărilor nodului, generate din protobuf-urile mesh |
| Pagini din ghidul utilizatorului | `docs/en/user/*.md` | Documentația din aplicație afișată în Ajutor și documentație |
| Metadatele Fastlane | `fastlane/metadata/android/en-US/` | Titlul, descrierea și noutățile din listarea Google Play |

> ℹ️ **Notă:** Paginile ghidului dezvoltatorului sunt doar în engleză. Documentația tehnică pentru contribuitori nu se traduce.

## Cum să contribuiți

1. **Vizitați proiectul Crowdin.** Deschideți [proiectul Crowdin al aplicației originale](https://crowdin.com/project/meshtastic-android), conectați-vă sau creați un cont gratuit.
2. **Alegeți limba.** Selectați o limbă existentă sau cereți una nouă deschizând o problemă în proiectul original de pe [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) (traducerile se fac în proiectul aplicației originale; pentru lucruri despre MT_SW înșiși, raportați-le la noi: Setări → Raportează o eroare sau o idee).
3. **Traduceți textele.** Crowdin arată sursa în engleză în stânga și traducerea dvs. în dreapta. Traduceți fiecare text și salvați.
4. **Verificați contextul.** Multe texte au capturi de ecran sau comentarii de context — uitați-vă la ele ca să înțelegeți unde apare textul în aplicație. Un job programat preia traducerile din Crowdin și deschide o cerere de includere; ele ajung în aplicație după ce un mentenant o acceptă și se lansează o versiune nouă.

> 💡 **Sfat:** Păstrați traducerile scurte. Textele interfeței apar adesea în butoane, cipuri sau coloane înguste. Dacă traducerea este mult mai lungă decât originalul în engleză, abreviați acolo unde sensul rămâne clar.

## Adăugarea unei limbi noi

Dacă limba dvs. nu este pe Crowdin:

1. Deschideți o problemă în proiectul original de pe [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) prin care cereți limba nouă.
2. Un mentenant adaugă limba în proiectul Crowdin.
3. Odată adăugată, puteți începe traducerea. Aplicația oferă fiecare limbă care are un dosar de texte, deci prima sincronizare care o aduce adaugă limba în aplicație.

## Cum sunt organizate traducerile

Aplicația Android folosește **resursele Compose Multiplatform** pentru toate textele vizibile utilizatorului:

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

Documentația din aplicație urmează un model asemănător sub `docs/`:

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

Textele aplicației și paginile de documentație folosesc aceleași nume de limbi, deci `values-de` și `docs/de` conțin aceeași limbă. Cele mai multe sunt un cod simplu de limbă, care acoperă toate regiunile acelei limbi. Câteva indică o regiune sau un script acolo unde limba o cere: `pt-rBR` (portugheza, Brazilia), `zh-rTW` (chineza tradițională, unde `zh` simplu este chineza simplificată) și `b+sr+Latn` pentru sârba în alfabet latin, unde `sr` simplu este chirilic. Textele aplicației în sârbă latină sunt deocamdată suspendate; paginile de documentație se traduc normal. Norvegiana bokmål este `nb`.

Aplicația urmează limba telefonului dvs., dacă nu alegeți alta la **Limbă** în setările aplicației.

O pagină venită de pe Crowdin este etichetată **Tradusă de comunitate** sub titlu în aplicație. Dacă o pagină nu are traducere Crowdin pentru limba dvs., compilația Android Google traduce automat sursa în engleză din mers și o etichetează **Tradusă automat**; compilațiile FOSS și desktop arată pagina în engleză. Traducerea dvs. din Crowdin înlocuiește traducerea automată imediat ce ajunge.

## Ghid de traducere

- **Nu traduceți** termeni tehnici precum „LoRa”, „MQTT”, „BLE”, „TAK”, „SNR” sau „RSSI” — sunt universali.
- **Păstrați intacți marcajele.** Textele precum `%1$s` sau `%d` sunt completate la rulare. Nu le eliminați și nu le reordonați decât dacă gramatica limbii dvs. o cere.
- **Respectați tonul.** Aplicația folosește un ton prietenos și direct. Evitați limbajul prea formal.
- **Testați, dacă se poate.** Schimbați limba telefonului și deschideți aplicația ca să vedeți cum arată traducerile în context.

## Întrebări?

Dacă aveți întrebări despre contextul unui anumit text sau aveți nevoie de ajutor la început, deschideți o discuție pe pagina [GitHub Discussions](https://github.com/orgs/meshtastic/discussions) a proiectului original.

Vă mulțumim că ajutați să ajungă MT_SW mai departe.

## Teme conexe

- [Unități și regiune](units-and-locale) — cum alege aplicația formatele numerelor, datelor și unităților pentru regiunea dvs.
- [Ajutor și documentație](help-and-docs) — browserul documentației din aplicație unde sunt publicate aceste pagini
- [Configurarea inițială](onboarding) — unde un utilizator nou întâlnește prima dată textele traduse
