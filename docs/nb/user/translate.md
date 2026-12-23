---
title: Oversett appen
parent: Brukerveiledning
nav_order: 17
last_updated: 2026-10-21
description: Hvordan appen og dokumentasjonen oversettes via Crowdin, og retningslinjer for å bidra med oversettelser.
aliases:
  - translate
  - crowdin
  - localization
---

# Oversett appen

Appen og dokumentasjonen i appen oversettes på Crowdin — denne siden viser hvordan du bidrar. Appen bruker [Crowdin](https://crowdin.com/) til å administrere fellesskapsoversettelser for både brukergrensesnittet og dokumentasjonen i appen.

## Hva som oversettes

| Ressurs | Kildeplassering | Merknader |
|---|---|---|
| Grensesnittstrenger | `core/resources/composeResources/values/strings.xml` | Knapper, etiketter, meldinger og all tekst som brukere ser |
| Innstillingsnavn | `core/resources/composeResources/values/schema_strings.xml` | Navn og beskrivelser av nodens innstillinger, generert fra mesh-protobufene |
| Brukerveiledningssider | `docs/en/user/*.md` | Dokumentasjon i appen som vises under Hjelp og dokumentasjon |
| Fastlane-metadata | `fastlane/metadata/android/en-US/` | Tittel, beskrivelse og endringslogger for Google Play-oppføringen |

> ℹ️ **Merk:** Utviklerveiledningssider finnes bare på engelsk. Kodefokusert dokumentasjon for bidragsytere oversettes ikke.

## Slik bidrar du

1. **Besøk Crowdin-prosjektet.** Åpne [Crowdin-prosjektet til den opprinnelige appen](https://crowdin.com/project/meshtastic-android) og logg inn eller opprett en gratis konto.
2. **Velg språket ditt.** Velg et eksisterende språk, eller be om et nytt ved å åpne en sak i det opprinnelige prosjektet på [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) (oversettelser kjøres i den opprinnelige appens prosjekt; for ting som gjelder MT_SW selv, meld fra til oss: Innstillinger → Meld feil eller idé).
3. **Oversett strenger.** Crowdin viser den engelske kilden til venstre og din oversettelse til høyre. Oversett hver streng og lagre.
4. **Gå gjennom konteksten.** Mange strenger har skjermbilder eller kommentarer med kontekst — sjekk disse for å forstå hvor teksten vises i appen. En planlagt jobb henter oversettelser fra Crowdin og åpner en pull request; de blir utgitt når en vedlikeholder slår den sammen og en ny utgave går ut.

> 💡 **Tips:** Hold oversettelsene korte. Grensesnittstrenger vises ofte i knapper, brikker eller smale kolonner. Hvis en oversettelse er betydelig lengre enn den engelske originalen, vurder å forkorte der meningen fortsatt er klar.

## Legge til et nytt språk

Hvis språket ditt ikke står på Crowdin:

1. Åpne en sak i det opprinnelige prosjektet på [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) og be om den nye lokalen.
2. En vedlikeholder legger språket til i Crowdin-prosjektet.
3. Når det er lagt til, kan du begynne å oversette. Appen tilbyr hvert språk som har en strengmappe, så den første synkroniseringen som henter inn ditt språk, legger det til i appen.

## Hvordan oversettelser er organisert

Android-appen bruker **Compose Multiplatform-ressurser** for all tekst som brukere ser:

```text
core/resources/composeResources/
├── values/              ← Engelsk (standard)
│   └── strings.xml
├── values-de/           ← Tysk
│   └── strings.xml
├── values-fr/           ← Fransk
│   └── strings.xml
└── ...
```

Dokumentasjon i appen følger et lignende mønster under `docs/`:

```text
docs/
├── en/user/             ← Engelsk kilde (standard)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← Fransk
│   ├── onboarding.md
│   └── ...
├── de/user/             ← Tysk
│   └── ...
└── ...
```

Appstrenger og dokumentasjonssider bruker de samme lokalnavnene, så `values-de` og `docs/de` holder samme språk. De fleste er en ren språkkode, som dekker alle regioner av det språket. Noen få navngir en region eller et skriftsystem der språket trenger det: `pt-rBR` (portugisisk, Brasil), `zh-rTW` (kinesisk, tradisjonell, der vanlig `zh` er forenklet), og `b+sr+Latn` for serbisk med latinsk skrift, der vanlig `sr` er kyrillisk. Serbisk latinske appstrenger er på vent foreløpig; dets dokumentasjonssider oversettes som vanlig. Norsk bokmål er `nb`.

Appen følger telefonens språk, med mindre du velger et under **Språk** i appens innstillinger.

En side som kommer fra Crowdin er merket **Oversatt av fellesskapet** under tittelen i appen. Hvis en side ikke har en Crowdin-oversettelse for språket ditt, oversetter Google-versjonens Android-bygg den engelske kilden maskinelt mens den vises, og merker den **Maskinoversatt**; FOSS- og skrivebordsbygg viser den engelske siden. Crowdin-oversettelsen din erstatter den maskinelle så snart den er klar.

## Retningslinjer for oversettelse

- **Ikke oversett** tekniske begreper som «LoRa», «MQTT», «BLE», «TAK», «SNR» eller «RSSI» — disse er universelle.
- **Behold plassholdere.** Strenger som `%1$s` eller `%d` fylles inn under kjøring. Ikke fjern eller endre rekkefølgen på dem med mindre grammatikken i språket ditt krever det.
- **Hold tonen.** Appen bruker en vennlig, direkte tone. Unngå altfor formelt språk.
- **Test om mulig.** Bytt telefonens språk og åpne appen for å se hvordan oversettelsene ser ut i sammenheng.

## Spørsmål?

Hvis du har spørsmål om konteksten til en bestemt streng eller trenger hjelp til å komme i gang, åpne en diskusjon på [det opprinnelige prosjektets GitHub Discussions](https://github.com/orgs/meshtastic/discussions)-side.

Takk for at du hjelper med å utvide rekkevidden til MT_SW.

## Relaterte emner

- [Enheter og språk](units-and-locale) — hvordan appen velger tall-, dato- og enhetsformater for din region
- [Hjelp og dokumentasjon](help-and-docs) — dokumentasjonsleseren i appen som disse sidene publiseres til
- [Komme i gang](onboarding) — der en ny bruker først møter de oversatte strengene
