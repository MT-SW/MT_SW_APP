---
title: Varsler
parent: Brukerveiledning
nav_order: 18
last_updated: 2026-12-22
description: Hva hvert MT_SW-varsel er til, hvordan du kan dempe én type uten de andre, og hva du kan gjøre fra et meldingsvarsel eller en klokke.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Varsler

MT_SW sender et varsel når noe i mesh-nettet trenger deg mens appen ikke er i synsfeltet: en melding, en ny node, lavt batteri, eller en beskjed fra noden din. Hver type er en egen Android-varselkategori, så du kan dempe én og beholde resten.

## Varselkategorier

For å se kategoriene trykker du **Appvarsler** under **Informasjon** i **Innstillinger**. Da åpnes Androids varselinnstillinger for MT_SW, der kategoriene står i tre grupper.

På iPhone/iPad heter raden **Varsler (i iPhone-innstillingene)**, og den åpner appens side i iPhone-innstillingene. Der finnes systemets varselinnstillinger (lyd, bannere, merke, låseskjerm) og bryterne for hvilke hendelser som viser et varsel: direktemelding, nye noder, lavt batteri, reaksjoner, veipunkter og lyden mens appen er åpen. En endring i iPhone-innstillingene virker med en gang, og endringer appen gjør selv (for eksempel at varsler om nye noder slås av automatisk på et arrangement) vises der.

| Gruppe | Kategori | Sendes for | Å trykke på den åpner |
|---|---|---|---|
| Meldinger | Varsler for direktemeldinger | En melding sendt direkte til deg | Samtalen |
| Meldinger | Varsler for kringkastingsmeldinger | En melding på en av kanalene dine | Kanalen |
| Meldinger | Reaksjonsvarsler | En emoji-reaksjon på en melding i en av samtalene dine | Samtalen |
| Meldinger | Veipunktvarsler | Et veipunkt delt på mesh-nettet, eller en kryssing av et geografisk gjerde | Veipunktet på kartet |
| Meldinger | Varsler for alarm | Et kritisk varsel fra en node | Samtalen |
| Mesh | Varsler for nye noder | En node hørt for første gang | Nodens detaljer, eller nodelisten når flere er nye |
| Mesh | Nodevakthund | En node stille lengre enn det som er satt for den i vakthunden | Nodens detaljer |
| Mesh | Varsler om mesh-invitasjon | En invitasjon til å bli med i et mesh-nett i nærheten | Lokal mesh-oppdagelse |
| Mesh | Varsler om lavt batteri (favorittnoder) | Et favorittnodes batteri som er i ferd med å gå tomt | Nodens detaljer |
| Enhet | Tjenestevarsler | Forbindelsen til noden din mens appen kjører i bakgrunnen | Appen |
| Enhet | Varsler om lavt batteri | Batteriet på noden din er i ferd med å gå tomt | Nodens detaljer |
| Enhet | Radiovarsler | Beskjeder fra noden din, for eksempel forespørsler om nøkkelverifisering og sikkerhetsadvarsler | Appen |
| Enhet | Oppdaterings- og tilkoblingsvarsler | En fastvareoppdatering for noden din, eller et problem med å koble til igjen | Fastvareoppdatering, eller Tilkoblinger |

Som standard vises direktemeldinger, alarmer og beskjeder fra noden din på skjermen, mesh-invitasjoner og tjenestevarselet kommer uten lyd, og resten lager en lyd. Android beholder det du endrer på en kategori, og appen kan ikke tilbakestille det.

Alarmvarsler spiller en alarmlyd. Vil du at de også skal slippe gjennom Ikke forstyrr, åpner du kategorien og tillater at den overstyrer Ikke forstyrr — det er steget [Kom i gang](onboarding#critical-alerts-permission) tilbyr under oppsettet.

Nye noder deler ett varsel, som teller dem og lister de fem nyeste. Det varsler høyst én gang hvert 15. minutt og oppdateres uten lyd mellom dem.

Tjenestevarselet blir liggende i varselpanelet mens MT_SW er tilkoblet i bakgrunnen. Det viser tilkoblingsstatus, og viser også fremdrift mens en fastvareoppdatering eller en forhåndsvalgsskanning kjører. På Android 16 og nyer kan du gjøre det om til et [adaptivt varsel](connections#adaptive-notifications) som viser mesh-nettet ditt eller én node i statuslinjen.

På en TV kobler appen fra noden din når du forlater den, når eventuell fastvareoppdatering eller forhåndsvalgsskanning er ferdig, og kobler til igjen når du åpner den.

> ℹ️ **Merk:** Skrivebordsappen har ingen varselkategorier. Den slår varsler av og på fra sine egne innstillinger i stedet, beskrevet i [Varselinnstillinger](desktop#notification-preferences).

## Når en melding varsler deg

Ett varsel samler de siste meldingene i hver samtale. Om en ny melding legger seg til der, avhenger av hvor du er:

- **Leser du den samtalen:** ingenting vises, siden meldingen allerede er på skjermen.
- **I appen, på en annen skjerm:** varselet oppdateres uten lyd.
- **Andre steder:** varselet oppdateres og varsler deg slik kategorien er satt.

Å dempe en samtale eller en kanal stanser varslene fra den, unntatt en melding som nevner deg. Å dempe en node stanser varslene fra den, selv når den nevner deg. Hvordan du demper, står i [Meldinger og kanaler](messages-and-channels). Et kritisk varsel varsler deg fortsatt mens du leser samtalen, og bare demping stanser det. En kanal dempet på radioen er også stille på telefonen, unntatt et kritisk varsel eller en melding som nevner deg.

## Handle fra et varsel

Et meldingsvarsel har tre handlinger:

- **Svar** sender en melding til samtalen uten å åpne appen. Varselet oppdateres så det viser svaret ditt.
- **Merk som lest** fjerner samtalens antall uleste og lukker varselet.
- **👍** reagerer på den nyeste meldingen med tommel opp.

På Android 11 og nyer kan et meldingsvarsel også åpnes som en flytende boble, beskrevet i [Samtalebobler](messages-and-channels#conversation-bubbles).

## På en klokke

En Wear OS-klokke koblet til telefonen din viser alle MT_SW-varsler unntatt tjenestevarselet, som Android holder på telefonen fordi det aldri forsvinner. Et meldingsvarsel beholder handlingene sine på klokken, og **Svar** der kan tilby forslag til svar. Klokkens egne varselinnstillinger avgjør om MT_SW i det hele tatt vises på den.

## Testvarsler

I Innstillinger (skrivebord og telefon) finnes tre testknapper: «Test alarm (SOS)», «Test beskjed fra radioen» og «Test varsel om ny node». De viser med en gang hvordan varslene ser ut, og om de kommer frem i det hele tatt, uten å vente på en ekte hendelse. En type som er slått av i innstillingene, kommer heller ikke som test. Testen for nodevakthunden ligger i nodens detaljer.

## Relaterte emner

- [Meldinger og kanaler](messages-and-channels) — demping av samtaler og noder, bobler og meldingsstatus
- [Kom i gang](onboarding) — varsel- og alarmstegene i oppsettet
- [Fastvareoppdateringer](firmware) — skjermen et oppdateringsvarsel åpner
- [Lokal mesh-oppdagelse](discovery) — hva en mesh-invitasjon tilbyr
