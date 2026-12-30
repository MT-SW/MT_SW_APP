---
title: Feilsøkingslogger
parent: Brukerveiledning
nav_order: 22
last_updated: 2026-12-27
description: Vis og eksporter appens egne feilsøkingslogger fra inne i appen, og legg en opptak til en feilrapport for å hjelpe med å finne feil — uten adb.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Feilsøkingslogger

Når noe oppfører seg feil, er appens feilsøkingslogger det mest nyttige du kan legge ved en feilrapport. MT_SW kan samle dem **for deg, fra inne i appen** — du trenger ikke `adb` eller noe verktøy på datamaskinen for å hente dem.

Åpne **Feilsøkingspanelet** fra **Innstillinger → Avansert → Feilsøkingspanel**.

Hvis du sender inn en sak, eksporter loggene dine (se [Eksportere](#eksportere)) og legg den vedlagte `.txt`-filen til rapporten din: rapporter MT_SW-feil via **Innstillinger → Rapporter feil eller idé** (vår Discord, grupper og meshnettet); bare når feilen også skjer i den opprinnelige appen, kan du rapportere den i [Meshtastic-Android-feilsporeren](https://github.com/meshtastic/Meshtastic-Android/issues). En loggopptak som dekker øyeblikket problemet oppstod, gjør «det fungerer ikke» om til noe en utvikler faktisk kan spore.

## De tre fanene

Feilsøkingspanelet har fire faner (**Enhetslogger** er et tillegg fra MT_SW):

- **Pakker** — den dekodede meshtrafikken noden din har sendt og mottatt (meldinger på protokollnivå). Nyttig for å feilsøke mesh- og rutingoppførsel.
- **Applogger** — appens egen diagnostikklogg (Android *logcat*), inkludert advarsler, feil og stakkspor fra selve appen. Dette er vanligvis det en feilrapport trenger.
- **Enhetslogger** — direkte logger sendt av radioen selv (det samme som på den serielle porten), med søk, nivåfarger og eksport. Slå først på «Feilsøkingslogger» i sikkerhetsinnstillingene for enheten. Over Bluetooth fungerer den med all fastvare; over Wi-Fi og USB bare med MT_SW-fastvare.
- **Speil** — en direkte visning av den tilkoblede nodens skjerm med fjernkontroller; se [Speil](#speil).

Fanene **Pakker** og **Applogger** har hver sin egen **eksportknapp** og lager sin egen fil, så du kan ta den som er relevant — eller begge.

## Vise pakker

Fanen **Packets** viser hver loggført pakke; trykk på en for å utvide den, inkludert den dekodede innholdet der det finnes. Under typen viser en oppføring hvordan radioen var tilkoblet (**Bluetooth**, **Network**, **Serial** eller **Demo Mode**) og når tilkoblingen startet, og **Replayed by the radio** på en pakke radioen hørte før appen koblet til. Oppføringer loggført av en versjon før 2.8.7 viser ikke disse.

- **Søk** — skriv i **Søk i logger…** for å markere treff, og gå mellom dem med pilene.
- **Filtre** — legg til dine egne tekstfiltre, eller velg fra **Forhåndsvalgte filtre**: din egen nodeID, kringkastingsadressen `!ffffffff`, `decoded`, dagens dato, og hvert portnavn. Treffbryteren veksler mellom å matche noen av filtrene og å matche alle.
- **Settings** (Innstillinger) — tannhjulikonet viser **Packet log** (Pakkelogg): fra én time til ett år, **Keep forever** (Behold for alltid) eller **Don't store** (Ikke lagre). Det sletter de lagrede pakkene for alle radioer, etter at du har bekreftet, og lagrer ingen nye. Å velge en periode på nytt slår loggen på igjen. Nodediagrammer, posisjonsspor og traceroute lages fra denne loggen.
- **Clear Logs** (Tøm logger) — søppelikonet fjerner de lagrede pakkene for alle radioer, etter at du har bekreftet. Nye pakker lagres fortsatt.

I Android- og skrivebordsappene har hver radio sin egen pakkelogg. **Clear Logs** og **Don't store** tømmer dem alle. En kortere periode gjelder med en gang for radioen du bruker, og for en annen radios logg innen omtrent én time etter at du har byttet til den.

## Vise applogger

Fanen **Applogger** viser de nyeste logglinjene fra **bare denne appen** — aldri andre apper på telefonen din.

- **Søk** — skriv i søkefeltet for å filtrere til treffende linjer.
- **Nivåfilter** — brikkene **V / D / I / W / E** slår av og på Verbose, Debug, Info, Warn og Error. Trykk på et nivå for å skjule det; trykk igjen for å vise det. Fatal-linjer vises alltid.
- **Oppdater** — oppdateringsikonet leser de nyeste loggene på nytt.

Feil- og advarselslinjer er farget, så problemer skiller seg ut.

## Speil

Fanen **Speil** viser skjermen til den tilkoblede noden. Den står **Ikke koblet til en enhet.** uten tilkobling, og **Skjermspeiling krever nyere fastvare** når noden ikke rapporterer en skjerm; retningstastene sender fortsatt taster i det tilfellet.

- **Speil av / Speiler** — bryteren strømmer skjermen kontinuerlig, og **Oppdater** henter ett bilde. På en e-blekk-skjerm foretrekk **Oppdater**, siden skjermen oppdateres sakte.
- **Retningstaster** — piltastene, **OK** og **Tilbake** trykker på nodens knapper.
- **Tastatur** — brikken **Tastatur** fanger taster: piltastene navigerer, Enter er OK, Esc er tilbake, og skrevet tekst når noden. På en node uten berøringsskjerm veksler også et trykk på den speilede skjermen. På en node med berøring sender et trykk eller et langt trykk på bildet en berøring, og et sveip sender én retning.

Speiling stopper når du forlater fanen, og kontrollene er av på en administrert node.

Speiling krever fastvare nyere enn 2.8.2 på en node som kjører BaseUI. InkHUD-noder kan ikke speiles, og Meshtastic UI (MUI)-noder bare på fastvare bygget med MUI-speiling, som ingen utgave aktiverer, og bare på kort som også kan kjøre BaseUI. En MUI-node streamer til én forbindelse om gangen, så en andre app får ikke noe bilde før den første stopper.

## Eksportere

Trykk på **nedlastings**-ikonet for å lagre de gjeldende loggene til en fil. Appen viser først en advarsel om hva filen inneholder — bekreft den, og velg deretter hvor filen skal, gjennom systemets filvelger. Filen får et tidsstempel i navnet (for eksempel `meshtastic_logcat_20260701_143312.txt`), så gjentatte eksporter aldri overskriver hverandre. Den samme advarselen beskytter eksporten fra fanen **Pakker**. Etter advarselen spør appen om format: tekst eller JSON (de samme dataene, uten nøkler og passord, i en strukturert form), for pakkeloggene, enhetsloggene og logcat.

En stor pakkelogg tar litt tid å lagre. Hvis en eksport av **Packets** stopper underveis, slutter filen med **Export stopped early: older entries are missing** (Eksport stoppet tidlig: eldre oppføringer mangler). Eksporter på nytt for å få hele loggen.

Legg den filen ved rapporten din (se ovenfor for hvor den skal sendes).

> 🔒 **Personvern:** Eksporter **fjerner** automatisk private nøkler, admin-nøkler, øktpassnøkler og kanal-PSK-er, og holder rå pakkebytes utenfor. Alt annet beholdes — filen kan inneholde meldingsteksten din, nøyaktige posisjoner og nodedetaljer. Les den før du deler den offentlig, og del privat hvis du er i tvil.

## Datamaskin

Datamaskinappen har ingen systemlogcat, så fanen **Applogger** viser appens egne innsamlede loggutdata i stedet. Søk, filtrering og eksport fungerer på samme måte. Utgivelsesversjoner samler Info-, Warn- og Error-linjer; Verbose- og Debug-linjer vises bare i utviklingsversjoner.

## Relaterte emner

- [Hjelp og dokumentasjon i appen](help-and-docs) — lese denne dokumentasjonen offline inne i appen
- [Tilkoblinger](connections) — hvis problemet er å koble til noden din i utgangspunktet
