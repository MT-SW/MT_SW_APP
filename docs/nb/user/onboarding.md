---
title: Komme i gang
parent: Brukerveiledning
nav_order: 1
last_updated: 2026-12-18
description: Oppsett ved første oppstart — tillatelser, introduksjonsflyt og neste steg etter at noden din er tilkoblet.
aliases:
  - first-launch
  - setup
  - intro
---

# Komme i gang

Denne siden dekker introduksjonsflyten ved første oppstart av MT_SW-appen for Android, hva hver tillatelse er til for, og hvordan du går tilbake til dem senere.

## Første oppstart

Når du åpner appen for første gang, veileder den deg gjennom en innledende flyt som konfigurerer nødvendige tillatelser og innstillinger. Fullfør hvert steg i rekkefølge, eller hopp over det — ingenting her er et engangstilbud. Hver tillatelse kan gjennomgås og gis senere under **Tillatelser** i **Innstillinger** inne i appen.

### Velkomstskjerm

Velkomstskjermen presenterer MT_SW med tre funksjonsrader:

| | |
|---|---|
| **Hold kontakt hvor som helst** | Kommuniser utenfor nettet med venner og fellesskapet ditt uten mobildekning. |
| **Lag dine egne nettverk** | Sett enkelt opp private meshnettverk for sikker og pålitelig kommunikasjon i avsidesliggende områder. |
| **Spor og del posisjoner** | Del posisjonen din i sanntid og hold gruppen koordinert med integrerte GPS-funksjoner. |

Trykk på **Kom i gang** for å gå videre gjennom oppsettet.

![Velkomstskjerm](../../assets/screenshots/onboarding_welcome.png)

## Tillatelser

Appen ber om flere tillatelser under oppsettet. Hver har et bestemt formål, og noen er nødvendige for kjernefunksjonene.

### Bluetooth-tillatelse

Bluetooth er den primære tilkoblingsmetoden mellom telefonen din og en mesh-node. Skjermen **Bluetooth** viser hva tillatelsen gir deg:
- **Oppdagelse** — finn og identifiser MT_SW-enheter i nærheten.
- **Konfigurasjon** — administrer enhetsinnstillingene og kanalene dine trådløst.

På Android 12 og nyere spør Android én gang, etter **Enheter i nærheten**, og den ene tillatelsen dekker både skanning og tilkobling. Uten den må du bruke USB- eller TCP-tilkoblinger i stedet. På maskinvare uten Bluetooth LE hopper oppsettet over denne skjermen.

### Posisjonstillatelse

> ℹ️ **Merk:** Posisjon kreves ikke for Bluetooth på Android 12 og nyere. **Android 11 og eldre** viser ett posisjonssteg, på Bluetooth-skjermen, i stedet for to — de utgavene behandler en Bluetooth-skanning som en posisjonsfunksjon, så appen ber om posisjon i stedet for «Enheter i nærheten». Å be to ganger ville dyttet deg mot punktet der Android slutter å vise dialogen helt (en andre avvisning på Android 11; avkryssingsboksen «Ikke spør igjen» på Android 10 og eldre). På **Android 12 og nyere** er de to atskilt: «Enheter i nærheten» er erklært `neverForLocation`, og å avslå posisjon stopper ikke deg fra å finne eller koble til en node.

MT_SW bruker også posisjonen din til:
- Å vise posisjonen din på mesh-kartet
- Å beregne avstander til andre noder
- Å dele GPS-koordinatene dine med andre medlemmer av meshnettet (hvis slått på)

På Android 12 og nyere velger du **Presis** for å dele posisjonen din med meshnettet: en omtrentlig tillatelse viser deg fortsatt på kartet, men deling av posisjon krever presis posisjon.

Gi **«Mens appen brukes»**. Appen ber ikke om bakgrunnsposisjon — `ACCESS_BACKGROUND_LOCATION` finnes ikke i manifestet — så Android tilbyr ikke et «Alltid»-valg, og posisjonsoppdateringer skjer mens appen er i forgrunnen eller kjører en forgrunnstjeneste.

Hvis du avslår, fungerer resten av appen: på Android 12 og nyere påvirkes ikke Bluetooth, og bare kartposisjonen og posisjonsdelingen deaktiveres. På Android 11 og eldre stopper også Bluetooth-skanning, fordi det er tillatelsen Android låser den bak — og systemets **Posisjonstjenester** må også være slått på, for at en skanning skal gi noe resultat.

### Varslingstillatelse

Varsler gir deg beskjed om:
- Innkommende meldinger fra kanaler og direktemeldinger
- Nye noder som blir med i meshnettet
- Lavt batteri på en ekstern node

Varselinnstillinger kan finjusteres senere i Androids systeminnstillinger — appen oppretter en egen varselkanal per kategori (pluss noen interne, som bakgrunnstjenesten), så du kan slå dem på eller dempe dem hver for seg.

### Kritiske varsler-tillatelse

Kritiske varsler er varsler med høy prioritet som bryter gjennom Ikke forstyrr — for nødvarsler i meshnettet og hastemeldinger.

Dette steget er ikke en tillatelsesforespørsel under kjøring. Det finnes ingen dialog for å gi eller avslå: knappen åpner Androids systeminnstillinger for appens kanal **Alarmvarsler**, der du slår på gjennombruddsfunksjonen selv. Trykk på **Konfigurer kritiske varsler** for å åpne den siden, eller **Hopp over** for å gå videre — du kan nå den samme siden senere fra Androids varselinnstillinger for MT_SW. Dette steget vises bare hvis du ga varselstillatelse på forrige skjerm — hopper du over dem eller avslår dem, avsluttes oppsettet der.

### Gjennomgå tillatelser senere

Seksjonen **Tillatelser** i **Innstillinger** oppsummerer hvor hver kjøretidstillatelse står. På Android 12 og nyere lister den fem: **Tillatelse for enheter i nærheten** (Bluetooth), **Posisjonstillatelse**, **Appvarsler**, **Kameratillatelse** (skanning av kanal-, kontakt- og tilkoblings-QR-koder) og **Tillatelse for lokalnettverk** (finne og nå noder på Wi-Fi-nettverket ditt). På maskinvare uten Bluetooth LE utelates raden **Tillatelse for enheter i nærheten**. På Android 11 og eldre dekker én rad **Posisjonstillatelse** både Bluetooth og posisjon, så det blir fire. De to siste blir aldri spurt om under oppsettet, bare når en funksjon først trenger dem.

Seksjonen viser *Alt tillatt* når hver tillatelse er gitt, *Ingenting krever oppmerksomhet* når noen aldri er spurt om, og nevner et antall når en er avslått — i så fall utvider den seg selv. Trykk på raden for å utvide eller skjule den når som helst:

| Tilstand | Hva det gjør å trykke på raden |
|---|---|
| **Tillatt** | Åpner systemsiden, slik at du kan gjennomgå eller tilbakekalle den |
| **Ikke spurt ennå** | Ber om den |
| **Avslått — trykk for å tillate** | Forklarer hva tillatelsen er til, og spør igjen hvis du godtar |
| **Blokkert — trykk for å åpne systeminnstillinger** | Android viser ikke dialogen lenger, så dette åpner siden der du kan slå den på igjen |
| **Ikke påkrevd på denne versjonen av Android** | Ingenting — tillatelsen finnes ikke på enheten din |
| **Bare omtrentlig** | Vises på posisjonsraden mens posisjonsdeling er på og Android bare gir omtrentlig posisjon. Deling krever presis posisjon |

Dette betyr mest for varsler. Hvis du avslår dem under oppsettet, er denne raden veien tilbake: Android slutter å vise dialogen når du har avslått fast (en andre avvisning), og da bytter denne raden til **Blokkert** og sender deg til systeminnstillingene i stedet. Varselforespørselen finnes bare på Android 13 og nyere — på eldre versjoner er varsler på som standard og styres fra Androids egne innstillinger.

## Etter oppsettet

Når du har gitt tillatelsene, åpner appen hovedgrensesnittet. Din første handling bør være å koble til en mesh-node — se [Tilkoblinger](connections) for detaljerte instruksjoner. En node som ikke har en LoRa-region ennå, åpner et veiledet oppsett første gang du kobler den til — se [Etter din første tilkobling](connections#etter-den-første-tilkoblingen).

> 💡 **Tips:** Hvis du hoppet over noen tillatelser under oppsettet, åpner du seksjonen **Tillatelser** i **Innstillinger** i appen. Hver kjøretidstillatelse er listet der med gjeldende tilstand og en vei tilbake — inkludert varsler, som systemet ikke spør om en gang til av seg selv.

Funksjoner spør også i sammenheng. På fanen **Koble til** forklarer et kort over enhetslisten hva Bluetooth-tillatelsen er til, og tilbyr **Gi tillatelse**; når Android slutter å spørre, blir knappen **Åpne innstillinger**.

## På Google TV

> Vi gir foreløpig ikke ut TV-versjonen.

Appen installeres på Google TV og fungerer med bare fjernkontrollen. Oppsettet slutter etter Bluetooth-steget. Fokus vises som en ring, og lister over noder og kontakter åpnes på første rad; **Tilbake** fra innholdet på en skjerm flytter til den aktive fanen, og et andre **Tilbake** går hjem. På kartet starter **Velg** panorering med retningstastene, **Velg** igjen zoomer inn, å holde den nede zoomer ut, og **Tilbake** går ut. Under **Kanaler** har hver kanal **Flytt opp**, **Flytt ned** og **Slett** ved siden av seg.

Ny i meshnettverk? [Veiledningen for å komme i gang](https://meshtastic.org/docs/getting-started) på meshtastic.org dekker valg av maskinvare, første konfigurasjon av noden og ditt første meshoppsett.

## Relaterte emner

- [Tilkoblinger](connections) — par din første node
- [Meldinger og kanaler](messages-and-channels) — send din første melding
- [Noder](nodes) — se hvem andre som er på meshnettet ditt
- [Kart og veipunkter](map-and-waypoints) — vis nodeposisjoner
- [Innstillinger — radio og bruker](settings-radio-user) — konfigurer noden og brukerprofilen din
