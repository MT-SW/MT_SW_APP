---
title: De app vertalen
parent: Gebruikershandleiding
nav_order: 17
last_updated: 2026-10-21
description: Hoe de app en zijn documentatie via Crowdin worden vertaald, en richtlijnen voor het bijdragen aan vertalingen.
aliases:
  - translate
  - crowdin
  - localization
---

# De app vertalen

De app en zijn documentatie in de app worden vertaald op Crowdin — deze pagina laat zien hoe je kunt bijdragen. De app gebruikt [Crowdin](https://crowdin.com/) om vertalingen van de gemeenschap te beheren voor zowel de gebruikersinterface als de documentatie in de app.

## Wat wordt vertaald

| Bron | Bronlocatie | Opmerkingen |
|---|---|---|
| UI-teksten | `core/resources/composeResources/values/strings.xml` | Knoppen, labels, berichten en alle tekst die de gebruiker ziet |
| Namen van instellingen | `core/resources/composeResources/values/schema_strings.xml` | Namen en beschrijvingen van de instellingen van de node, gegenereerd uit de mesh-protobufs |
| Pagina's van de gebruikershandleiding | `docs/en/user/*.md` | Documentatie in de app, getoond bij Help & documentatie |
| Fastlane-metadata | `fastlane/metadata/android/en-US/` | Titel, beschrijving en wijzigingslogboeken van de Google Play-vermelding |

> ℹ️ **Opmerking:** Pagina's van de ontwikkelaarshandleiding zijn alleen in het Engels. Code-georiënteerde documentatie voor bijdragers wordt niet vertaald.

## Hoe je bijdraagt

1. **Bezoek het Crowdin-project.** Open het [Crowdin-project van de oorspronkelijke app](https://crowdin.com/project/meshtastic-android) en log in of maak een gratis account aan.
2. **Kies je taal.** Selecteer een bestaande taal of vraag een nieuwe aan door een melding te openen in het oorspronkelijke project op [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) (vertalingen lopen in het project van de oorspronkelijke app; voor zaken die MT_SW zelf betreffen, meld het bij ons: Instellingen → Fout of idee melden).
3. **Vertaal de teksten.** Crowdin toont de Engelse bron links en jouw vertaling rechts. Vertaal elke tekst en sla hem op.
4. **Bekijk de context.** Veel teksten hebben schermafbeeldingen of opmerkingen bij de context — bekijk die om te begrijpen waar de tekst in de app verschijnt. Een geplande taak haalt vertalingen uit Crowdin op en opent een pull-verzoek; ze gaan pas live zodra een beheerder dat samenvoegt en er een nieuwe build uitgaat.

> 💡 **Tip:** Houd vertalingen kort. UI-teksten verschijnen vaak in knoppen, chips of smalle kolommen. Als een vertaling aanzienlijk langer is dan het Engelse origineel, overweeg dan om in te korten waar de betekenis duidelijk blijft.

## Een nieuwe taal toevoegen

Als je taal niet op Crowdin staat:

1. Open een melding in het oorspronkelijke project op [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) met het verzoek om de nieuwe taal.
2. Een beheerder voegt de taal toe aan het Crowdin-project.
3. Zodra die is toegevoegd, kun je met vertalen beginnen. De app biedt elke taal aan die een tekstmap heeft, dus de eerste synchronisatie die jouw taal binnenbrengt, voegt haar aan de app toe.

## Hoe vertalingen zijn ingedeeld

De Android-app gebruikt **Compose Multiplatform-bronnen** voor alle teksten die de gebruiker ziet:

```text
core/resources/composeResources/
├── values/              ← Engels (standaard)
│   └── strings.xml
├── values-de/           ← Duits
│   └── strings.xml
├── values-fr/           ← Frans
│   └── strings.xml
└── ...
```

Documentatie in de app volgt een vergelijkbaar patroon onder `docs/`:

```text
docs/
├── en/user/             ← Engelse bron (standaard)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← Frans
│   ├── onboarding.md
│   └── ...
├── de/user/             ← Duits
│   └── ...
└── ...
```

Apptekst en documentatiepagina's gebruiken dezelfde taalnamen, dus `values-de` en `docs/de` bevatten dezelfde taal. De meeste zijn een kale taalcode, die elke regio van die taal dekt. Een paar noemen een regio of schrift waar de taal dat nodig heeft: `pt-rBR` (Portugees, Brazilië), `zh-rTW` (Chinees, traditioneel, waar gewoon `zh` vereenvoudigd is) en `b+sr+Latn` voor Servisch in Latijns schrift, waar gewoon `sr` Cyrillisch is. Servisch Latijnse apptekst ligt voorlopig stil; de documentatiepagina's worden gewoon vertaald. Noors Bokmål is `nb`.

De app volgt de taal van je telefoon, tenzij je er een kiest onder **Taal** in de instellingen van de app.

Een pagina die van Crowdin komt, wordt onder de titel in de app aangeduid als **Door de gemeenschap vertaald**. Als een pagina geen Crowdin-vertaling voor jouw taal heeft, vertaalt de Google-versie van de Android-app de Engelse bron direct met machinevertaling en noemt die **Automatisch vertaald**; FOSS- en desktop-builds tonen de Engelse pagina. Jouw Crowdin-vertaling vervangt de machinevertaling zodra die er is.

## Vertaalrichtlijnen

- **Vertaal niet** technische termen zoals "LoRa", "MQTT", "BLE", "TAK", "SNR" of "RSSI" — die zijn universeel.
- **Houd plaatsaanduidingen intact.** Teksten zoals `%1$s` of `%d` worden tijdens het draaien ingevuld. Verwijder ze of verplaats ze niet, tenzij de grammatica van jouw taal dat vereist.
- **Houd de toon.** De app gebruikt een vriendelijke, directe toon. Vermijd al te formele taal.
- **Test als het kan.** Wissel de taal van je telefoon en open de app om te zien hoe vertalingen er in context uitzien.

## Vragen?

Als je vragen hebt over de context van een bepaalde tekst of hulp nodig hebt om te beginnen, open dan een discussie op de [GitHub Discussions van het oorspronkelijke project](https://github.com/orgs/meshtastic/discussions).

Bedankt dat je helpt om het bereik van MT_SW te vergroten.

## Gerelateerde onderwerpen

- [Eenheden & landinstelling](units-and-locale) — hoe de app getal-, datum- en eenheidsnotaties voor jouw regio kiest
- [Hulp & documentatie](help-and-docs) — de documentatiebrowser in de app waar deze pagina's worden gepubliceerd
- [Aan de slag](onboarding) — waar een nieuwe gebruiker voor het eerst de vertaalde teksten tegenkomt
