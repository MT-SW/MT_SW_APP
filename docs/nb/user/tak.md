---
title: TAK-integrasjon
parent: Brukerveiledning
nav_order: 10
last_updated: 2026-11-15
description: Samarbeid med ATAK og WinTAK — CoT-posisjonsdeling, TAK-roller og oppsett av programtillegg.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# TAK-integrasjon

MT_SW integreres med Team Awareness Kit (TAK)-økosystemet, og gjør det mulig for mesh-noder å samarbeide med TAK-programmer som ATAK og WinTAK.

## Oversikt

TAK-modulen lar mesh-noder:
- Dele posisjonsdata i et TAK-kompatibelt CoT-format (Cursor on Target)
- Vises som teammedlemmer på TAK-kart
- Motta TAK PLI-meldinger (Position Location Information)

## Oppsett

### Forutsetninger

- ATAK (Android Team Awareness Kit), iTAK eller WinTAK installert
- Nodens **Enhetsrolle** (Enhetskonfigurasjon) satt til **TAK** eller **TAK-sporer** — det er dette som gjør at TAK-modulen i det hele tatt vises i modulkonfigurasjonen
- Fastvare 2.8.0 eller nyere på noden. Tidligere fastvare godtar en TAK-konfigurasjonsskriving og lagrer den aldri, så appen skjuler TAK-modulens oppføring under den versjonen selv når rollen er satt riktig. Se [Fastvareoppdateringer](firmware)

> ⚠️ **Advarsel:** Den gamle **gamle ATAK-programtillegget** er ikke lenger en del av denne veien, og kan ikke fungere. Det koblet seg gjennom det prosessovergripende AIDL-API-et, som ble fjernet i appversjon 2.8.0; mesh-tjenesten kjører bare i samme prosess. Ikke installer det. Samspillet går over appens egen lokale TAK-server pluss Mesh til CoT-konverteren, begge beskrevet i de følgende avsnittene, med standard ATAK på samme telefon eller WinTAK på samme datamaskin.

### Konfigurasjon

Gå til **Innstillinger → Modulkonfigurasjon → TAK (ATAK)**. Modulens egne innstillinger er din TAK-identitet — det finnes ingen egen på/av-bryter her, fordi **Enhetsrolle**-innstillingen i Enhetskonfigurasjon er det som slår på TAK. Noden din sender ut denne identiteten, som vises på TAK-kart.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Rolle | Din operative rolle i teamet: Teammedlem, Teamleder, HQ, Snikskytter, Medic, Fremskutt observatør, RTO eller K9 | Standard (Teammedlem) |
| Team | Teamfargen din på TAK-kartet, en av de 14 standard TAK-teamfargene, for eksempel Blå, Rød, Cyan eller Grønn | Standard (Cyan) |

TAK-kallenavnet ditt er ikke en egen innstilling. Fastvaren bruker nodens langt navn.

Teamfargene er standard TAK-teamfarger, så koordiner med TAK-teamet ditt for å bruke konsekvent teamtilordning.

### Lokal TAK-server

Appen kan også kjøre en **lokal TAK-server**, slik at ATAK på **samme telefon**, WinTAK på samme datamaskin som kjører skrivebordsappen, eller ATAK/iTAK på samme iPhone eller iPad kan koble til direkte uten en ekstern TAK-server. Serveren binder seg bare til localhost (`127.0.0.1:8089`) og bruker TLS med gjensidig sertifikatautentisering (mTLS), så den kan ikke nås fra andre enheter på nettverket.

Åpne **Innstillinger → Avansert → TAK-server**. Dette er appinnstillinger lagret på denne telefonen, som er grunnen til at de står ved siden av **Fastvareoppdatering** og **Feilsøkingspanel** i stedet for under TAK-modulkonfigurasjonen — og grunnen til at de verken trenger en TAK-rolle eller fastvare 2.8.0. På Android 17 og nyere ber det å slå på serveren om tillatelsen for lokalt nettverk den trenger for å åpne socketen sin, og forklarer først hvorfor hvis du avslo én gang. Hvis Android ikke vil spørre igjen, slår appen serveren av igjen og tilbyr å åpne appinnstillingene:

![Innstillinger for lokal TAK-server med bryter for aktivering og eksportvalg](../../assets/screenshots/tak_server_enabled.png)

- **Aktiver lokal TAK-server** — starter den bare-lokal mTLS-serveren på port **8089** for ATAK-tilkoblinger fra samme enhet. **Mesh til CoT-konverterer**, **TAK-mesh-kanal**, **Eksporter** og **Lag sertifikater på nytt** vises bare mens den er på.
- **Status** — under bryteren: *Av*, *Starter TAK-server*, *Lytter på 127.0.0.1:8089 — venter på ATAK*, antall lokale klienttilkoblinger, *TAK-server kjører ikke*, eller *Kunne ikke starte TAK-server. Slå av og på for å prøve igjen.* Hvis en klient avvises fordi sertifikatet ikke tilhører denne installasjonen, vises en advarsel under statusen; eksporter datapakken på nytt og importer den i ATAK.
- **Mesh til CoT-konverterer** — av som standard. Med serveren kjørende lager denne en CoT-kontakt for hver node i nodedatabasen din, slik at vanlige mesh-noder vises på ATAK-kartet som kontakter. **Dette er det som erstattet det gamle programtilleggets synlighet for noder** — uten den vises bare TAK-rolle-noder. Når noden som er tilkoblet kjører fastvare eldre enn 2.8.0 og bryteren er på, står det et varsel under den om at bare posisjon- og chatmeldinger broes til ATAK.
- **TAK-mesh-kanal** — velger hvilken mesh-kanal utgående TAK-trafikk sendes på (standard: hovedkanalen, indeks 0). Innkommende TAK-trafikk godtas fra alle kanaler. Tilsvarer innstillingen på iOS og i det gamle ATAK-programtillegget.
- **Eksporter TAK-datapakke** — lager en `.zip`-datapakke som ATAK kan importere for å koble til denne serveren. Delingsikonet i topplinjen gjør det samme. Sertifikatene i pakken er unike for denne installasjonen.
- **Lag sertifikater på nytt** — utsteder ny server- og klientidentitet etter bekreftelse. Alle pakker du eksporterte før, slutter å virke, så eksporter og importer dem på nytt i ATAK.
## TAK-roller

Noder konfigurert med TAK-relaterte roller oppfører seg annerledes enn vanlige klienter:

| Rolle | Beskrivelse |
|------|-------------|
| **TAK** | For en node parret med en ATAK-enhet. Slår av mange rutinemessige kringkastinger for å prioritere CoT-pakkestrømmen. |
| **TAK-sporer** | Kringkaster TAK PLI automatisk, med intervallet som er satt i posisjonskonfigurasjonen, og slår av mange rutinemessige kringkastinger. Egnet for ubemannede posisjonsfyr, for eksempel på kjøretøy og utstyr. |

> 💡 **Tips:** Bruk **TAK-sporer** for enheter som bare trenger å rapportere posisjon (f.eks. en node montert i et kjøretøy). Bruk **TAK** for enheter der brukere aktivt deltar i TAK-operasjoner.

### CoT (Cursor on Target)-format

TAK-meldinger bruker Cursor on Target XML-formatet — en militær standard for deling av situasjonsbevissthetsdata. MT_SW konverterer sine interne protobuf-meldinger til CoT-format når de broes til TAK-systemer, så ingen manuell formatkonvertering trengs.

## Wire-format (V1 / V2)

MT_SW støtter to TAK-wire-formater, valgt automatisk ut fra den tilkoblede nodens fastvare — ingen manuell konfigurasjon trengs:

| Format | Kompatibilitet | Funksjoner |
|--------|--------------|----------|
| V1 (eldre) | Fastvare 2.7.x og eldre | Ren protobuf-koding på port 72. Støtter bare posisjonsdeling (PLI) og chat (GeoChat) — former, markører, ruter og andre typede CoT-hendelser forkastes |
| V2 (gjeldende) | Fastvare 2.8.0+ | Kompakt, zstd-komprimert koding på port 78. Legger til former, markører, ruter, fly, casevac, nød og oppgave-CoT-typer oppå alt V1 støtter |

En node videresender fortsatt eldre V1-pakker fra eldre noder selv om den kjører V2 selv, så mesh med blandet fastvare fortsetter å fungere.

## Bruk med ATAK

Når det er satt opp:
- Mesh-noder vises som markører på ATAK-kartet med kallenavnetiketter
- Chatmeldinger kan broes mellom mesh- og TAK-nettverk
- Posisjonsoppdateringer flyter toveis mellom MT_SW og TAK
- TAK-sporer-noder kringkaster PLI automatisk — posisjonene deres vises på ATAK-kart uten noen ATAK-konfigurasjon
- På Android lagres ruter mottatt fra mesh også som en datapakke (`.zip`) i **Nedlastinger**; importer den i ATAK for å legge til ruten. En rute som avsenderen måtte forkorte lagres med «(incomplete)» i navnet, og en rute med et punkt utenfor gyldige koordinater eller med mer enn 64 punkter lagres ikke. En oppdatering av samme rute overskriver filen i stedet for å legge til en kopi. Etter at appen er installert på nytt, lagrer den første oppdateringen av en rute én omdøpt kopi, og senere oppdateringer overskriver den. På Android 9 og eldre går filen i stedet til appens egen mappe under `Android/data`. Skrivebordsappen lagrer ikke rutefiler

> ℹ️ **Merk:** TAK-integrasjon krever spesifikke noderoller. Vanlige klientnoder deltar ikke automatisk i TAK-operasjoner — men med **Mesh til CoT-konverterer** slått på vises de likevel på ATAK-kartet som kontakter.

## Feilsøking

| Problem | Årsak | Løsning |
|---------|-------|----------|
| Noden vises ikke på ATAK-kartet | Feil enhetsrolle, eller Mesh til CoT-konverterer er av | Sett nodens **Enhetsrolle** til TAK eller TAK-sporer. For at vanlige noder (uten TAK-rolle) skal vises, slå også på **Mesh til CoT-konverterer** under **Innstillinger → Avansert → TAK-server** |
| Posisjonsoppdateringer er utdaterte | GPS-fiks tapt, eller intervallet er for langt | Sjekk GPS-status; reduser intervallet for posisjonsutsending i Posisjonskonfigurasjon |
| ATAK viser «frakoblet» | Den lokale TAK-serveren er av, eller ATAK peker et annet sted | Sjekk at **Aktiver lokal TAK-server** er på, og at ATAK kobler til `127.0.0.1:8089` — importer den eksporterte datapakken på nytt hvis du er usikker |
| Former, markører eller ruter broes ikke | Sendenoden er på eldre V1 (fastvare 2.7.x eller eldre) | Oppdater sendenodens fastvare til 2.8.0+ for V2-wire-formatet |
| CoT-data flyter ikke | Kanalen stemmer ikke | Alle TAK-noder må være på samme kanal med samsvarende kryptering |

## Sikkerhetshensyn

> 🔒 **Personvern:** TAK-data deler din posisjon og kallenavnsinformasjon. TAK-modulen respekterer den samme kanalkrypteringen som andre mesh-meldinger — i sensitive miljøer, bruk en kanal med en ikke-standard nøkkel.

## Relaterte emner

- [Innstillinger — Moduler og administrasjon](settings-module-admin) — TAK-modulkonfigurasjon
- [Noder](nodes) — TAK- og TAK-sporer-roller i nodelisten
- [Kart og veipunkter](map-and-waypoints) — nodeposisjoner på kartet
