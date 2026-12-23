---
title: Appfunksjoner
parent: Brukerveiledning
nav_order: 19
last_updated: 2026-10-21
description: Gjør mesh-funksjoner tilgjengelige for Android-systemet og AI-assistenter på enheten, som Gemini, slik at de kan kjøre mesh-arbeidsflyter uten å åpne appen.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Appfunksjoner

Appfunksjoner gjør MT_SW-funksjoner tilgjengelige for Android-systemet og for AI-assistenter på enheten (som Gemini), gjennom Androids API for appfunksjoner. Når de er slått på, kan en assistent finne og utløse mesh-arbeidsflyter for deg — for eksempel sende en melding eller sjekke statusen til mesh-nettet — uten at du åpner appen. Appfunksjoner finnes **bare i Android-versjoner fra Google**.

> ℹ️ **Merk:** Dette er adskilt fra den innebygde assistenten **Chirpy** i appen. Appfunksjoner lar *system-AI-assistenten* handle på mesh-nettet ditt; Chirpy er en samtaleassistent inne i selve MT_SW-appen.

## Slå på appfunksjoner

Styr appfunksjoner under **Innstillinger → System-AI**. Skjermen har:

- En **hovedbryter** merket **«Tillat AI-tilgang»**, med undertittelen *«La system-AI-assistenter (f.eks. Gemini) finne og bruke mesh-funksjoner»*. Når den er av, vises ingen funksjoner for systemet.
- En **egen bryter for hver funksjon**, slik at du kan åpne bare de funksjonene du vil.

> ⚠️ **Viktig:** Appfunksjoner er slått på fra start. På en Android-versjon fra Google er hovedbryteren og hver enkelt funksjon, **Send melding** inkludert, på fra start — så en assistent kan lese mesh-dataene dine og sende meldinger til mesh-nettet ditt helt til du slår av **Tillat AI-tilgang**.

Funksjonene er gruppert i seksjonen **Skrivefunksjoner** (funksjoner som endrer noe eller sender data til mesh-nettet ditt) og seksjonen **Lesefunksjoner** (funksjoner som bare returnerer informasjon).

![Skjermen for appfunksjoner med hovedbryter og bryter for hver funksjon](../../assets/screenshots/app-functions_settings.png)

Skjermbildet har **Send melding** og **Hent nylige meldinger** slått av for å vise kontroll per funksjon; en ny installasjon viser alle bryterne på.

### Skrivefunksjoner

| Funksjon | Hva den gjør |
|----------|--------------|
| **Send melding** | Sender en tekstmelding til en kontakt (direktemelding) eller til en kanal. Den avviser tekst over 228 byte, og sender høyst fem meldinger i minuttet, så hold meldinger som assistenten skriver, korte. |

### Lesefunksjoner

| Funksjon | Hva den returnerer |
|----------|--------------------|
| **Hent mesh-status** | Om du er koblet til en node, og hvor mange noder som er på nett. |
| **Hent nodeliste** | Listen over noder i mesh-nettet ditt. |
| **Hent kanalinformasjon** | Informasjon om kanalene dine. |
| **Hent enhetsstatus** | Status for noden du er koblet til. |
| **Hent nodedetaljer** | Detaljert informasjon om en bestemt node. |
| **Hent mesh-målinger** | Telemetri og målinger fra mesh-nettet ditt. |
| **Hent nylige meldinger** | Nylige meldinger fra samtalene dine. |
| **Hent sammendrag av uleste** | Et sammendrag av uleste meldinger. |

## Personvern

> 🔒 **Personvern:** Funksjonen **Send melding** lar en assistent sende meldinger til mesh-nettet ditt på dine vegne, og lesefunksjonene gir den tilgang til node-, melding- og målingsdata. Fordi alle er slått på fra start, er valget du gjør her det du slår av, ikke det du slår på. Hver funksjon har sin egen bryter, og **Tillat AI-tilgang** slår alle av samtidig.

## Relaterte emner

- [Meldinger og kanaler](messages-and-channels) — sende meldinger direkte i appen
- [Noder](nodes) — nodelisten lesefunksjonene henter fra
- [Nodemålinger](node-metrics) — telemetrien bak Hent mesh-målinger
