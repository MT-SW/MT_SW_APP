---
title: Aan de slag
parent: Gebruikershandleiding
nav_order: 1
last_updated: 2026-12-18
description: Eerste keer opstarten — rechten, het introductiescherm en de volgende stappen na het verbinden van je node.
aliases:
  - first-launch
  - setup
  - intro
---

# Aan de slag

Deze pagina beschrijft het eerste opstartproces van de MT_SW Android-app, waarvoor elk recht dient, en hoe je ze later opnieuw bekijkt.

## Eerste keer opstarten

Wanneer je de app voor de eerste keer opent, begeleidt de app je door een introductie die de essentiële rechten en instellingen configureert. Doorloop elke stap in volgorde of sla hem over — niets hier wordt maar één keer aangeboden. Elk recht kan later worden bekeken en verleend via het onderdeel **Rechten** van **Instellingen** in de app.

### Welkomstscherm

Het welkomstscherm stelt MT_SW voor met drie functierijen:

| | |
|---|---|
| **Altijd verbonden, overal** | Communiceer buiten het bereik van het net, met je vrienden en je gemeenschap, zonder mobiel bereik. |
| **Maak je eigen netwerken** | Stel eenvoudig privé-mesh-netwerken in voor veilige en betrouwbare communicatie in afgelegen gebieden. |
| **Volg en deel locaties** | Deel je locatie in real time en houd je groep op één lijn met de geïntegreerde gps-functies. |

Tik op **Aan de slag** om door het instelproces te gaan.

![Welkomstscherm](../../assets/screenshots/onboarding_welcome.png)

## Rechten

De app vraagt tijdens het instellen om verschillende rechten. Elk heeft een eigen doel, en sommige zijn nodig voor de kernfunctionaliteit.

### Bluetooth-recht

Bluetooth is de belangrijkste verbindingsmethode tussen je telefoon en een mesh-node. Op het scherm **Bluetooth** staat wat het recht je oplevert:
- **Ontdekking** — vind en herken MT_SW-apparaten in je buurt.
- **Configuratie** — beheer de instellingen en kanalen van je apparaat draadloos.

Op Android 12 en nieuwer vraagt Android één keer om **Apparaten in de buurt**, en die ene toestemming dekt zowel scannen als verbinden. Zonder dit recht moet je USB- of TCP-verbindingen gebruiken. Op hardware zonder Bluetooth LE wordt dit scherm bij het instellen overgeslagen.

### Locatierecht

> ℹ️ **Opmerking:** Locatie is niet nodig voor Bluetooth op Android 12 en nieuwer. **Android 11 en ouder** tonen één locatiestap, op het Bluetooth-scherm, in plaats van twee — die versies behandelen een Bluetooth-scan als een locatiefunctie, dus vraagt de app om Locatie in plaats van "Apparaten in de buurt". Twee keer vragen zou je richting het punt duwen waarop Android de dialoog helemaal niet meer toont (een tweede weigering op Android 11; het vinkje "Niet meer vragen" op Android 10 en ouder). Op **Android 12 en nieuwer** staan de twee los van elkaar: "Apparaten in de buurt" is gedeclareerd als `neverForLocation`, en het weigeren van Locatie belet je niet om een node te vinden of ermee te verbinden.

MT_SW gebruikt je locatie ook voor:
- Je positie op de mesh-kaart tonen
- Afstanden tot andere nodes berekenen
- Je gps-coördinaten delen met andere mesh-leden (als dat is ingeschakeld)

Op Android 12 en nieuwer kies je **Nauwkeurig** om je positie met het mesh te delen: een benaderend recht toont je wel op de kaart, maar het delen van de positie vereist nauwkeurige locatie.

Geef **"Tijdens gebruik van de app"**. De app vraagt geen achtergrondlocatie — `ACCESS_BACKGROUND_LOCATION` staat niet in het manifest — dus Android biedt geen optie "Altijd" aan, en positie-updates gebeuren terwijl de app op de voorgrond draait of zijn voorgrondservice uitvoert.

Weigeren laat de rest van de app gewoon werken: op Android 12 en nieuwer blijft Bluetooth ongewijzigd en worden alleen de positie op de kaart en het delen van de positie uitgeschakeld. Op Android 11 en ouder stopt ook het Bluetooth-scannen, omdat dat het recht is waarachter Android het verbergt — en de systeeminstelling **Locatievoorzieningen** moet ook aan staan, wil een scan iets opleveren.

### Meldingsrecht

Meldingen waarschuwen je voor:
- Binnenkomende berichten uit kanalen en directe berichten
- Nieuwe nodes die zich bij het mesh voegen
- Lage batterij op een externe node

Meldingsvoorkeuren kun je later fijn afstellen in de Android-systeeminstellingen — de app maakt per categorie een apart meldingskanaal (plus een paar interne, zoals de achtergrondservice), zodat je ze afzonderlijk kunt inschakelen of dempen.

### Recht voor kritieke waarschuwingen

Kritieke waarschuwingen zijn meldingen met hoge prioriteit die door Niet storen heen komen — voor noodwaarschuwingen in het mesh en dringende berichten.

Deze stap is geen runtime-rechtenvraag. Er is geen dialoog om toe te staan of te weigeren: de knop opent de Android-systeeminstellingen voor het kanaal **Waarschuwingsmeldingen** van de app, waar je het doorbreken zelf aanzet. Tik op **Kritieke waarschuwingen configureren** om die pagina te openen, of op **Overslaan** om door te gaan — je komt later op dezelfde pagina via de meldingsinstellingen van Android voor MT_SW. Deze stap verschijnt alleen als je op het vorige scherm meldingen hebt toegestaan; sla je ze over of weiger je ze, dan eindigt het instellen daar.

### Rechten later nakijken

Het onderdeel **Rechten** van **Instellingen** vat samen hoe elk runtime-recht ervoor staat. Op Android 12 en nieuwer staan er vijf: **Recht Apparaten in de buurt** (Bluetooth), **Locatierecht**, **App-meldingen**, **Recht Camera** (scannen van QR-codes van kanalen, contacten en verbindingscodes) en **Recht lokaal netwerk** (nodes op je wifi-netwerk vinden en bereiken). Op hardware zonder Bluetooth LE ontbreekt de rij **Recht Apparaten in de buurt**. Op Android 11 en ouder dekt één rij **Locatierecht** zowel Bluetooth als locatie, dus zijn het er vier. De laatste twee worden nooit tijdens het instellen gevraagd, alleen wanneer een functie ze voor het eerst nodig heeft.

Het onderdeel leest *Alles toegestaan* wanneer elk recht is verleend, *Niets vereist je aandacht* wanneer sommige nog nooit zijn gevraagd, en noemt een aantal wanneer er één is geweigerd — in dat geval klapt het zichzelf uit. Tik op de rij om hem op elk moment uit- of in te klappen:

| Status | Wat tikken op de rij doet |
|---|---|
| **Toegestaan** | Opent de systeempagina, zodat je het kunt bekijken of intrekken |
| **Nog niet gevraagd** | Vraagt het aan |
| **Geweigerd — tik om toe te staan** | Legt uit waarvoor het recht dient, en vraagt opnieuw als je akkoord gaat |
| **Geblokkeerd — tik om systeeminstellingen te openen** | Android toont zijn dialoog niet meer, dus dit opent de pagina waar je het weer aanzet |
| **Niet vereist op deze versie van Android** | Niets — het recht bestaat niet op je apparaat |
| **Alleen benaderend** | Getoond op de locatierij terwijl het delen van de positie aan staat en Android alleen benaderende locatie geeft. Delen vereist nauwkeurige locatie |

Dit is vooral belangrijk voor meldingen. Als je ze tijdens het instellen weigert, is deze rij de weg terug: Android stopt met het tonen van de dialoog zodra je stevig hebt geweigerd (een tweede weigering), en dan springt deze rij naar **Geblokkeerd** en stuurt je naar de systeeminstellingen. De meldingsvraag bestaat alleen op Android 13 en nieuwer — op oudere versies staan meldingen standaard aan en worden ze beheerd via de eigen Android-instellingen.

## Na het instellen

Nadat je de rechten hebt verleend, opent de app de hoofdinterface. Je eerste actie is verbinding maken met een mesh-node — zie [Verbindingen](connections) voor uitgebreide instructies. Een node die nog geen LoRa-regio heeft, opent de eerste keer dat je hem verbindt een begeleid instelproces — zie [Na je eerste verbinding](connections#na-je-eerste-verbinding).

> 💡 **Tip:** Heb je tijdens het instellen rechten overgeslagen, open dan het onderdeel **Rechten** van **Instellingen** in de app. Elk runtime-recht staat daar met zijn huidige status en een weg terug — ook meldingen, waar het systeem zelf niet opnieuw om vraagt.

Functies vragen ook in de context om rechten. Op het tabblad **Verbinden** legt een kaart boven de apparatenlijst uit waarvoor het Bluetooth-recht dient en biedt **Recht verlenen** aan; zodra Android niet meer vraagt, wordt die knop **Instellingen openen**.

## Op Google TV

> We brengen de tv-versie voorlopig niet uit.

De app installeert op Google TV en werkt met alleen de afstandsbediening. Het instellen eindigt na de Bluetooth-stap. De focus wordt getoond als een ring, en de lijsten met nodes en contacten openen op hun eerste rij. **Terug** vanuit de inhoud van een scherm gaat naar het actieve tabblad, en een tweede **Terug** gaat naar het startscherm. Op de kaart start **Selecteren** met pannen via de D-pad, opnieuw **Selecteren** zoomt in, lang indrukken zoomt uit, en **Terug** sluit af. Bij **Kanalen** heeft elk kanaal naast zich **Omhoog**, **Omlaag** en **Verwijderen**.

Nieuw met mesh-netwerken? De [handleiding aan de slag](https://meshtastic.org/docs/getting-started) op meshtastic.org behandelt de keuze van hardware, de eerste configuratie van een node en je eerste mesh-opzet.

## Gerelateerde onderwerpen

- [Verbindingen](connections) — koppel je eerste node
- [Berichten & kanalen](messages-and-channels) — stuur je eerste bericht
- [Nodes](nodes) — zie wie er nog meer op je mesh zit
- [Kaart & waypoints](map-and-waypoints) — bekijk nodeposities
- [Instellingen — Radio & gebruiker](settings-radio-user) — configureer je node en gebruikersprofiel
