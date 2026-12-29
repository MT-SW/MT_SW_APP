---
title: Nodes
parent: Gebruikershandleiding
nav_order: 4
last_updated: 2026-12-22
description: Blader door, filter en sorteer mesh-nodes — bekijk details, signaalkwaliteit, rollen en snelle acties.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Nodes

Het scherm Nodes toont elke node die zichtbaar is in je mesh.

## Nodelijst

De nodelijst toont elke node die je node heeft gehoord, inclusief:
- **Nodenaam** — de lange naam van de node, of de weergavenaam die je eraan hebt gegeven (zie [Weergavenamen](#weergavenamen))
- **Korte naam** — identificatie van 4 tekens
- **Signaalkwaliteit** — SNR, RSSI en een kwaliteitswoord, alleen getoond voor nodes die je node rechtstreeks heeft gehoord. In de indeling Compleet toont een node die via een relay wordt bereikt hier in plaats daarvan het aantal hops; een node die alleen via MQTT is gehoord, toont geen van beide
- **Laatst gehoord** — tijd sinds de laatste communicatie
- **Afstand** — geschatte afstand (als posities worden gedeeld)
- **Hoogte** — hoogte uit de laatste positie van de node, alleen getoond wanneer die positie een hoogte bevat
- **Batterij** — batterijniveau van de externe node (als telemetrie is ingeschakeld)

### Kiezen wat de lijst toont

De lijst heeft twee dichtheden, in te stellen via **Instellingen → Node-indeling**. **Compleet** toont elk veld dat een node heeft gerapporteerd en verbergt de velden die een node niet heeft. **Compact** past meer nodes op het scherm en laat je zelf de velden kiezen — **Stroom**, **Tijd laatst gehoord**, **Relatieve tijd laatst gehoord**, **Afstand en richting**, **Hops ver weg**, **Signaal (alleen direct)**, **Kanaal** en **Apparaat & rol**. De schakelaar **Omgevingsmetingen** geldt voor beide dichtheden. Een voorbeeld boven de schakelaars toont het effect voordat je het scherm verlaat.

### Extra gegevens onder een node

De extra regel onder elke node heeft drie onderdelen, in te schakelen via **Instellingen → Node-indeling**:

- **Omgevingsmetingen** — spanning en stroom van de sensor (uit het omgevings- of stroomtelemetriepakket; de spanning naast het batterijpercentage wordt niet herhaald) bovenaan, en daaronder alle weersensoren (temperatuur, luchtvochtigheid, luchtdruk, wind, regen, licht, UV en andere). Er komen zoveel regels als nodig.
- **Extra statistieken → Ether** — met korte labels (zonder labels wanneer "Alleen pictogrammen" aan staat). Een node met een hopaantal toont ze alleen als pictogrammen, aan de rechterkant van de regel "Hops", zonder extra regel: kanaalbezetting en zendtijd (voor andere nodes dan die van jou, want die van jou staan al hoger) en de ruisvloer (met LNA-correctie, als die is ingesteld).
- **Extra statistieken → Pakketten** — een aparte regel aan de rechterrand: TX, RX, B (slecht), D (dubbel) en Doorg. (doorgestuurd).
- **Extra statistieken → Hardware** — een aparte regel aan de rechterrand: CPU, gebruikt geheugen (RAM), flash en PSRAM, en de wifi-sterkte van de node.

Alle drie de statistiekopties staan standaard aan. Alleen de nieuwste gegevens uit de pakketten van de node worden getoond, zonder geschiedenis en zonder live metingen; ontbrak er in het laatste pakket een waarde, dan wordt die uit een eerder pakket gehaald. Velden die een node niet verstuurt, worden verborgen.

Weergave: **Pagina's** (één pagina tegelijk; de pagina's wisselen vanzelf, en vegen naar links of rechts wisselt ze met de hand en pauzeert de automatische wissel even) of **Alles tegelijk**. De schakelaar **Alleen pictogrammen (geen labels)** werkt los van de indeling en haalt ook de labels van sprongen en kanaal van de knoopkaart weg (in de volledige indeling); de knop (i) ernaast legt de pictogrammen uit. De voorbeeldweergave in de instellingen toont alle schakelaars tegelijk.

### Indicatoren van nodestatus

| Indicator | Betekenis |
|-------|---------|
| Groene tijd laatst gehoord | Node gehoord in de afgelopen 2 uur |
| Gewone tijd laatst gehoord | Node al meer dan 2 uur niet gehoord |
| Oranje tijd laatst gehoord met doorgestreept signaalpictogram | Niet gehoord sinds de LoRa-instellingen van je node zijn gewijzigd, dus vanaf hier niet bereikbaar |
| Doorgestreepte naam | Node die je hebt genegeerd |
| ⭐ Favoriet | Node die je als favoriet hebt gemarkeerd. |

Er is geen aparte status "weg", maar de oranje status "niet bereikbaar" gaat voor op de groene: een node kan online zijn en toch
niet bereikbaar zijn met je huidige instellingen. Nodes die alleen via MQTT bekend zijn, worden nooit als niet bereikbaar getoond. De oranje
status vereist dat je node firmware 2.8.1 of nieuwer heeft, de eerste release die meldt welke nodes hij heeft gehoord op zijn huidige
LoRa-instellingen.

### Batterijkleuren in de lijst

Het batterijniveau in de nodelijst is gekleurd, zodat je de stroomsituatie in één oogopslag ziet. De kleuren zijn overal in de app hetzelfde:

| Kleur | Batterijniveau | Betekenis |
|-------|---------------|---------|
| Goud | 50% en hoger (en externe voeding) | Goed |
| Rood | 20% tot 49% | Matig: tijd om te gaan opladen |
| Paars | onder 20% | Laag: de node kan binnenkort van het netwerk verdwijnen |

Een node op externe voeding (adapter, zonnepaneel) wordt als volledig opgeladen getoond.

### Netwerkgezondheid en kleuren

Het scherm **Netwerkgezondheid** toont in één keer hoe alle nodes het doen. Bovenaan staat een ring met het aandeel nodes in goede staat, het aantal nodes in elke status en hoeveel er online zijn. Elk tabblad (Stroom, Signaal, Ether, Omgeving, Bronnen, Verkeer, Buren) heeft een pictogram in de kleur van de slechtste node op dat tabblad.

| Kleur | Betekenis |
|-------|---------|
| Goud | Goed |
| Rood | Matig |
| Paars | Slecht |
| Wit (zwart bij een licht thema) | Zeer slecht |
| Grijs | Geen gegevens om te beoordelen |

Grenzen per tabblad:

- **Stroom**: goed: 50% of meer, of externe voeding; matig: 20-49%; slecht: 5-19%; zeer slecht: onder 5%.
- **Signaal**: de kleur van een knoop volgt zijn ruisvloer (noise floor), na LNA-correctie als die is ingesteld: goed onder -100 dBm; matig van -100 tot -90 dBm; slecht van -90 tot -80 dBm; zeer slecht vanaf -80 dBm. Het grote getal in de lijst is precies die ruisvloer. De SNR (in de grafieken, het overzicht en het rapport) wordt beoordeeld zoals op de knooplijst, volgens de preset en instellingen van de radio, zie [Hoe de MT_SW-signaalmeter werkt](signal-meter).
- **Ether** (kanaalbezetting): goed: onder 15%; matig: 15-25%; slecht: 25-40%; zeer slecht: 40% en meer.
- **Buren**: goed: 3 of meer; matig: 2; slecht: 1; zeer slecht: 0.
- **Omgeving, Bronnen, Verkeer**: geen kleuroordeel; de kaart toont hoeveel nodes gegevens melden.

De knop **Alleen problemen** houdt alleen de nodes over die slecht of zeer slecht zijn beoordeeld. De knop (i) in de bovenbalk herinnert je aan deze kleuren en grenzen voor het gekozen tabblad.

Tik op een node om de details te openen. Daar zie je dezelfde gegevens op vier manieren: **Lijn** (met gekleurde zones), **Meter**, **Staven** en **Warmtekaart**, en voor batterij, SNR en kanaalbezetting ook een strook **Tijd in elke status**. Het pictogram **Samenvatting** in de bovenbalk opent een totaaloverzicht van het netwerk met grafieken; je kunt dat delen of opslaan als PDF, HTML-pagina, Markdown, tekst of CSV.

### Noderollen

Nodes kunnen met verschillende rollen worden ingesteld die hun gedrag in het mesh beïnvloeden:

| Rol | Beschrijving |
|------|-------------|
| Client | Standaard eindgebruikersnode |
| Client Base | Behandelt verkeer van favoriete nodes met Router Late-prioriteit; al het andere verkeer als Client |
| Client Mute | Ontvangt, maar zendt niet door |
| Client Hidden | Zoals Client Mute, plus verborgen in de nodelijst |
| Router | Geeft prioriteit aan het doorsturen van berichten; blijft wakker om door te sturen |
| Router Late | Infrastructuurnode die één keer opnieuw uitzendt, maar pas nadat alle andere modi aan de beurt zijn geweest (biedt aanvullende dekking) |
| ~~Router Client~~ | ⚠️ **Verouderd** (verwijderd in firmware 2.3.15) — niet meer te kiezen; gebruik Router of Client in plaats daarvan |
| ~~Repeater~~ | ⚠️ **Verouderd** (verwijderd in firmware 2.7.11) — niet meer te kiezen; gebruik Router in plaats daarvan |
| Tracker | Geoptimaliseerd voor positierapportage met vaste intervallen |
| Sensor | Geoptimaliseerd voor telemetrierapportage |
| TAK | Werkt samen met TAK-systemen (verstuurt/ontvangt CoT) |
| TAK Tracker | Alleen TAK-positierapportage |
| Lost and Found | Stuurt zijn positie met vaste intervallen als tekstbericht naar het standaardkanaal, om een verloren node terug te vinden |

### Een rol kiezen

De meeste gebruikers houden de standaardrol **Client** aan. Overweeg een andere rol wanneer:

- **Router** — Je hebt een node op een vaste, verhoogde plek met betrouwbare stroom (dak, heuvel). Routers blijven continu wakker om berichten voor anderen door te sturen en zijn essentieel voor het uitbreiden van de meshdekking. Gebruik Router niet op batterijgevoede handheld-nodes.
- **Router Late** — Een infrastructuurnode die pakketten altijd één keer opnieuw uitzendt, maar pas nadat alle andere routeringsmodi aan de beurt zijn geweest. Biedt aanvullende dekking voor lokale clusters zonder de primaire routers te beconcurreren.
- **Client Base** — Behandelt verkeer van en naar je favoriete nodes met Router Late-prioriteit (zodat die berichten extra doorstuurdekking krijgen) en al het andere als een gewone Client.
- **Client Mute** — Je wilt meshverkeer ontvangen maar niet meehelpen met doorsturen. Handig voor nodes die alleen meekijken, of om drukte in dichtbevolkte gebieden te verminderen.
- **Tracker** — Een onbemande node die alleen zijn GPS-positie uitzendt (bijvoorbeeld een voertuig, huisdier of bezit). Slaapt tussen de uitzendingen om batterij te sparen.
- **Sensor** — Een onbemande node die omgevingstelemetrie meldt (temperatuur, luchtvochtigheid, luchtkwaliteit). Heeft een vergelijkbaar stroomprofiel als Tracker.
- **TAK / TAK Tracker** — Alleen nodig bij samenwerking met ATAK/WinTAK-systemen. Zie [TAK-integratie](tak) voor details.

> 💡 **Tip:** Het mesh werkt het best wanneer de meeste nodes **Client** of **Router** zijn. Te veel Client Mute-nodes verminderen de veerkracht van het mesh; te veel Routers in een dicht gebied kunnen drukte veroorzaken. Een goede vuistregel: één Router per 5–10 Clients in je omgeving.

### Beveiligingsindicatoren

Elke node draagt één beveiligingspictogram naast zijn naam in de nodelijst. Tik erop om te lezen wat het betekent, en kies in dat dialoogvenster **Alle betekenissen tonen** voor de volledige legenda. Het detailscherm toont dezelfde status in woorden, als een rij **Beveiliging** die hetzelfde dialoogvenster opent.

| Pictogram | Betekenis | Getoond voor |
|------|-----------|-----------|
| Persoon met schild met vinkje (groen) | **Geverifieerd contact** — je hebt de sleutel van deze node persoonlijk geverifieerd door contact-QR-codes uit te wisselen, dus de identiteit is bevestigd. Dit is het sterkste vertrouwen dat de lijst toont. Je eigen verbonden node heeft dit ook | Elke firmwareversie |
| Nodes-pictogram met schild met vinkje (groen) | **Ondertekende node** — deze node ondertekent zijn uitzendingen met zijn identiteitssleutel, dus zijn identiteit is in de tijd consistent, maar je hebt hem niet persoonlijk geverifieerd. Op firmware 2.8 verschijnt het pictogram al op basis van de versie alleen, voordat er een ondertekende uitzending is gehoord | Firmware 2.8 of nieuwer, en elke node wiens ondertekende uitzending je node heeft geverifieerd |
| 🔒 Dicht slot (groen) | **Publieke-sleutelversleuteling**: een publieke sleutel is opgeslagen en komt overeen, dus directe berichten aan deze node zijn versleuteld, tenzij je eigen node een licentie heeft | Firmware vóór 2.8, of geen gemelde versie |
| 🔓 Open slot (geel) | **Geen publieke sleutel**: er is geen publieke sleutel voor deze node ontvangen, dus er kan niet direct naar worden gestuurd, tenzij je eigen node een licentie heeft. Gebruik **Gebruikersinfo opvragen** op de detailpagina van de node om er een te vragen | Firmware vóór 2.8, of geen gemelde versie |
| Doorgestreepte sleutel (rood) | **Publieke sleutel komt niet overeen** — er is een andere sleutel voor deze node binnengekomen nadat er al een was opgeslagen. Onderzoek dit voordat je erop vertrouwt | Elke firmwareversie |

Elke node met firmware 2.8 of nieuwer ondertekent zijn uitzendingen, dus op die firmware is de ondertekende status de basislijn en worden de sloten niet getoond.

Directe berichten gebruiken publieke-sleutelversleuteling, dus je node heeft de publieke sleutel van de andere node nodig voordat hij er een kan versturen. Hij weigert het verzenden in plaats van terug te vallen op kanaalversleuteling. Een node met licentie (Ham) heeft geen sleutel nodig: hij versleutelt nooit, dus zijn directe berichten gaan onversleuteld de deur uit, en alleen een node met licentie accepteert ze. Sleutels komen binnen via nodeinformatie, daarom verdwijnt een open slot meestal vanzelf zodra die node correct is gehoord.

Een niet-overeenkomende sleutel vervangt nooit de sleutel die je al hebt. De app bewaart de eerste sleutel die is geregistreerd en weigert de nieuwe, zoals de firmware ook doet, zodat een verdwaalde of kwaadwillende nodeinformatie niet stilletjes de versleutelde berichten met een contact kan verstoren. De detailpagina van de node toont beide sleutels, **Publieke sleutel in bezit** en **Nieuwe publieke sleutel**; houd een van beide ingedrukt om te kopiëren.

Op firmware 2.8 wordt het nodenummer afgeleid van de publieke sleutel, maar een sleutel die een gekozen nummer oplevert is eenvoudig te maken, dus een overeenkomend nummer bewijst niets. Wanneer beide sleutels hetzelfde nodenummer opleveren, zegt de waarschuwing dat.

Vergelijk beide sleutels met de eigenaar voordat je een van beide vertrouwt. Pas wanneer de eigenaar de nieuwe sleutel bevestigt, bijvoorbeeld na het resetten van een node met firmware ouder dan 2.8, houd je de node ingedrukt terwijl je verbonden bent met je radio, kies je **Verwijderen** en laat je de twee nodes opnieuw sleutels uitwisselen. Eerder verwijderen betekent dat je node de sleutel vertrouwt die hij als eerste hoort, wat misschien niet de sleutel van de eigenaar is.

## Snelle acties

Vanuit de nodelijst kun je:
- **Tikken** op een node om de detailpagina te bekijken
- **Ingedrukt houden** voor snelle acties:
  - **Bericht**, om een direct bericht te openen
  - **Weergavenaam instellen**, om de node een [lokale naam](#weergavenamen) te geven
  - **Aan favorieten toevoegen** of **Uit favorieten verwijderen**
  - **Meldingen dempen** of **Dempen opheffen**, alleen getoond zodra je eigen node firmware 2.7.18 of nieuwer heeft gemeld
  - **Route traceren**, die **Route traceren over** *N* **s** leest en na elk traceroute-verzoek 10 seconden uitgeschakeld blijft
  - **Kompas openen**, voor een node met een positie
  - **Mesh-weergave openen**, voor een node met een positie op een telefoon die de [AR-mesh-weergave](map-and-waypoints#ar-meshweergave) ondersteunt
  - **Negeren** of **Uit genegeerden verwijderen**
  - **Verwijderen**

Zolang een node wordt genegeerd, zijn de acties favoriet, bericht, route traceren en verwijderen uitgeschakeld.

Houd in plaats daarvan **je eigen node** ingedrukt, dan krijg je een eigen menu met alleen deze acties, elk alleen getoond zolang de node is verbonden:

- **Status bijwerken** opent het scherm Gebruikersinstellingen met de cursor al in het veld Statusbericht. Dit vereist firmware 2.7.20 of nieuwer met de module Statusbericht. Zie [Instellingen — Radio & gebruiker](settings-radio-user) voor het veld zelf.
- **Naam bewerken** opent [Instellingen - Radio & gebruiker](settings-radio-user), waar je de naam wijzigt die je node aan iedereen uitzendt.
- **Contact delen** opent het [contactdialoogvenster](#contact-delen), op firmware 2.6.8 of nieuwer.

## Contact delen

Tik op het detailscherm van een node op **Contact delen** om een link en een QR-code voor die node te maken. Vanuit hetzelfde dialoogvenster opent **Link delen** het Android-deelmenu met de QR-code als afbeelding bijgevoegd, zodat de persoon aan wie je die stuurt hem vanaf een ander scherm kan scannen (op desktop slaat **QR-code opslaan** de code op als PNG); **Naar NFC-tag schrijven** slaat hem op naar een beschrijfbare NFC-tag; en **Kopiëren** zet hem op het klembord. Zolang dat dialoogvenster open is en voor je staat, biedt de telefoon dezelfde link ook aan elke NFC-lezer aan, zodat iemand het contact kan overnemen door zijn telefoon tegen de jouwe te houden, zonder tag.

Je eigen contact op deze manier delen markeert het als persoonlijk geverifieerd, zodat wie het importeert het pictogram **Geverifieerd contact** ziet in plaats van het ondertekende. Het contact van iemand anders doorgeven geeft alleen door wat je app al over hem had opgeslagen.

### Een naamlabel afdrukken

Op een Android-telefoon met Bluetooth drukt **Label afdrukken** in hetzelfde dialoogvenster het contact af als naamlabel op een Niimbot D110-labelprinter met 12 mm stanslabels, of op een Niimbot B1 met 50 mm brede stanslabels. Het label bevat de QR-code van het contact, de korte en lange naam, en het node-ID. Op een D110 staat een korte naam die uit één emoji bestaat rechts als een speldje, en wordt de lange naam de grote regel.

Het afdrukvenster toont het label zoals het wordt afgedrukt. Kies **Labellengte** om bij de rol te passen: 30 mm of 40 mm op een D110, waarbij een label van 40 mm een kopband toevoegt, en 30 mm, 50 mm rond of 80 mm op een B1. Een B1 drukt een kaart af met een kopband bovenaan, de namen en het node-ID links en de QR-code rechts; de kaart van 80 mm is dezelfde, maar groter. Een rond label heeft de band bovenaan, de korte naam boven de QR-code, en de lange naam en het node-ID eronder. Het venster legt het label voor de D110 uit totdat een B1 is verbonden, en vanaf dat moment voor de laatst gebruikte printer. Zet de printer aan, sluit de Niimbot-app als die open staat, en tik op de printer wanneer die onder **Printer** verschijnt; tik daarna op **Afdrukken**. De app onthoudt de lengte en de printer, en verbindt de volgende keer weer met die printer als die aan staat en het venster open is. De printer heeft zijn eigen Bluetooth-verbinding, dus je node blijft verbonden.

Een lange naam die de QR-code te dicht zou maken om te scannen, wordt alleen binnen de code ingekort, niet op het label. Een naam die niet op het label past, wordt afgekapt met een beletselteken (…). Wanneer de printer stopt, zegt het venster waarom, zoals een open klep of geen labels.

Om het contact van iemand anders toe te voegen, gebruik je de importknop in de nodelijst en kies je **QR-code van gedeeld contact scannen**, **Gedeeld contact via NFC scannen** of **URL van gedeeld contact invoeren**. De app vraagt je te bevestigen met **Gedeeld contact importeren?**, en waarschuwt wanneer je dat contact al hebt.

## Weergavenamen

Je kunt elke node een lokale weergavenaam geven die zijn lange naam vervangt in de nodelijst, nodedetails, berichten, meldingen, kaarten en de widget van de nodetracker. Stel die in via het ingedrukt-menu van de node (**Weergavenaam instellen**) of via de kaart **Weergavenaam** in de nodedetails. Een lege naam opslaan wist hem. Namen zijn beperkt tot 36 bytes UTF-8, dezelfde limiet als in de Apple-app.

De avatar toont altijd de korte naam die de node uitzendt. Zolang een weergavenaam is ingesteld, toont de nodedetails de lange naam die de node uitzendt in een rij **Lange naam** onder de naam, zodat de echte naam leesbaar blijft.

Weergavenamen worden alleen op dit apparaat opgeslagen. Ze worden nooit via het mesh verstuurd of aan een andere app gegeven, dus QR-codes, contactdelen, het openen van een positie in een kaartapp, en de exports van berichten, de nodedatabase en GPX gebruiken allemaal de echte naam van de node. App-back-ups bevatten weergavenamen wel, net als notities. Een node verwijderen verwijdert ook zijn weergavenaam.

Ook je eigen node kan een weergavenaam hebben, via de kaart **Weergavenaam**. Het item **Naam bewerken** in het ingedrukt-menu van je eigen node doet iets anders: het wijzigt de naam die je node aan iedereen uitzendt.

## Filteren en sorteren

### Tekstzoeken

Typ in het veld **Filter** om nodes te filteren op lange naam, korte naam, node-ID (in hex of decimaal) of statusbericht. De lijst past zich aan terwijl je typt, en de regel boven het veld telt de nodes die online zijn, die getoond worden en het totaal.

### Filterschakelaars

De sorteerknop aan het eind van het zoekveld opent een menu met de sorteeropties onder **Sorteren op** en deze schakelaars onder **Filteren op**.

| Filter | Beschrijving |
|--------|--------------|
| **Offline nodes verbergen** | Toon alleen nodes die binnen de afgelopen 2 uur zijn gehoord |
| **Alleen directe nodes tonen** | Toon alleen nodes die je node rechtstreeks via LoRa heeft gehoord, zonder relay ertussen. Nodes die via MQTT zijn gehoord, worden weggelaten |
| **Onbekende tonen** | Toon nodes die nog geen gebruikersinfo hebben verstuurd. **Standaard aan**, zodat een node die werd gehoord voordat zijn info binnenkwam zichtbaar blijft; deze krijgen een badge die aangeeft dat ze onvolledig zijn, en kunnen niet direct worden berichtgestuurd totdat hun gebruikersinfo een publieke sleutel brengt, tenzij je eigen node een licentie heeft; dan accepteert alleen een node met licentie het bericht |
| **Infrastructuur uitsluiten** | Verberg nodes met een infrastructuurrol (Router, Router Late, Client Base en verouderde Repeater-nodes) en elke node die geen berichten kan ontvangen, ongeacht zijn rol |
| **MQTT uitsluiten** | Verberg nodes die alleen via de MQTT-internetbrug zijn gehoord |
| **Niet-gehoorde nodes verbergen** | Verberg nodes die je eigen node niet heeft gehoord sinds zijn LoRa-instellingen zijn gewijzigd. Standaard uit, en het doet niets tenzij je node firmware 2.8.1 of nieuwer heeft |
| **Alleen ondertekend** | Toon alleen nodes wier ondertekende uitzendingen je node daadwerkelijk heeft gehoord en geverifieerd. Strenger dan het pictogram: een node op 2.8 wordt als ondertekend getoond op basis van zijn firmwareversie voordat er een ondertekende uitzending binnenkomt, en een contact dat persoonlijk op oudere firmware is geverifieerd, is helemaal niet ondertekend |
| **Alleen versleuteld** | Toon nodes met een overeenkomende publieke sleutel in het bezit, de sleutel die een versleuteld direct bericht nodig heeft. Een node met een niet-overeenkomende sleutel wordt uitgesloten |
| **Alleen genegeerde nodes tonen** | Vervang de lijst door de nodes die je hebt genegeerd. Alle andere nodes zijn verborgen zolang dit aan staat, en er verschijnt een banner bovenaan de lijst om je terug te brengen |

### Nodes die niet zijn gehoord op je huidige instellingen

Wanneer de LoRa-instellingen van je node veranderen — een andere preset, regio of frequentiesleuf — blijven nodes die onder de oude instellingen zijn gehoord
wel in de lijst staan, maar kunnen ze niet meer worden bereikt.
Op firmware 2.8.1 of nieuwer markeert de app ze met een oranje tijd laatst gehoord en een doorgestreept signaalpictogram,
en toont de app een banner bovenaan de lijst: **N nodes niet gehoord op je huidige LoRa-instellingen**. Het
aantal laat je favorieten, je eigen node en nodes die alleen via MQTT zijn gehoord buiten beschouwing.

De banner biedt twee acties:

- **Behouden** sluit de banner en laat elke node op zijn plaats. De app onthoudt de keuze voor elk van die nodes, zodat de banner alleen terugkomt
  voor nodes die je nog niet hebt behouden. Een behouden node die je node opnieuw hoort, wordt vergeten en wordt na een latere wijziging van de
  instellingen opnieuw geteld.
- **Verwijderen** vraagt om bevestiging en verwijdert daarna elke node die de banner heeft geteld.

**Verwijderen** is een massaverwijdering en er is geen ongedaan maken, dus gebruik **Behouden** als je verwacht terug te schakelen naar de oude
instellingen. Verwijderde nodes verschijnen weer als je node ze opnieuw hoort.

De schakelaar **Niet-gehoorde nodes verbergen** doet hetzelfde verbergen zonder iets te verwijderen.

### Sorteeropties

| Sorteren | Beschrijving |
|------|-------------|
| **Laatst gehoord** | Meest recent gehoorde nodes eerst |
| **A-Z** | Gesorteerd op lange naam van de node |
| **Afstand** | Dichtstbijzijnde nodes eerst (vereist het delen van posities) |
| **Hops ver weg** | Minste relay-hops eerst |
| **Kanaal** | Gegroepeerd op kanaalindex |
| **via MQTT** | Gegroepeerd op MQTT versus door de node gehoord |
| **via favoriet** (standaard) | Favoriete nodes eerst, daarna de rest |

## Nodes per hop

Tik op het hop-histogrampictogram in de app-balk van de nodelijst om **Nodes per hop** te openen, een staafdiagram van hoeveel nodes op elke hopafstand zitten (0 = direct, 1 = één relay verder, enzovoort). Filter de grafiek op een tijdvenster van laatst gehoord — **Alles**, **1 uur**, **8 uur** of **24 u** — om het laatste uur te vergelijken met een langere periode en te peilen hoe druk en verspreid je lokale mesh is.

## Nodedetails

Tik op een node om de detailweergave met uitgebreide informatie te openen. Zie [Nodemetingen](node-metrics) voor alle details over metingen en telemetrie.

Signaalkwaliteit wordt beoordeeld ten opzichte van je modempreset. Dezelfde SNR kan goed zijn op een preset met groot bereik en slecht op een snellere. SNR-kleuren van traceroute en buurinfo gebruiken die preset ook. RSSI-tekst heeft eigen sterktekleuren; die beïnvloeden de kwaliteitsbeoordeling alleen wanneer ook een meting van de ruisvloer beschikbaar is.

De kaart Details bevat de korte naam, rol, statusbericht, ID's, tijd laatst gehoord, hops ver weg, uptime, SNR en RSSI, het transport waarop de node het laatst werd gehoord, de status **Beveiliging** en de publieke sleutel:

![Sectie nodedetails](../../assets/screenshots/nodes_detail_section.png)

Inline statusindicatoren tonen belangrijke metingen in één oogopslag:

| Indicator | Schermafbeelding |
|-----------|------------|
| Signaalkwaliteit | ![Signaal](../../assets/screenshots/nodes_signal_info.png) |
| Batterijniveau | ![Batterij](../../assets/screenshots/nodes_battery_info.png) |
| Aantal hops | ![Hops](../../assets/screenshots/nodes_hops_info.png) |
| Laatst gehoord | ![Laatst gehoord](../../assets/screenshots/nodes_last_heard.png) |
| Afstand | ![Afstand](../../assets/screenshots/nodes_distance_info.png) |

### Ondersteuningsstatus van hardware

Wanneer de hardware van een node wordt herkend, noemt de detailweergave het apparaat en toont de ondersteuningsstatus. Die komt uit het apparatenregister van het oorspronkelijke project, niet uit de app:

| Markering | Betekenis |
| --- | --- |
| Rozet (groen) | **Ondersteund** — hardware die het oorspronkelijke project actief ondersteunt |
| Moersleutel (lichtblauw) | **Onafhankelijke makerhardware** — gebouwd en getest door een onafhankelijke maker; krijgt een eigen trede, of het project die al heeft gepromoveerd of niet |
| Onbevestigd (rood) | **Ondersteund door de community** — hardware die het project niet actief ondersteunt, inclusief oude boards |

Het label staat altijd naast de markering, zodat de status nooit alleen door kleur wordt overgebracht.

### 3D-apparaatmodel

Wanneer de Meshtastic-webflasher een 3D-model van de hardware van de node heeft, draagt de apparaatafbeelding op het detailscherm een 3D-badge. Tik erop om het model op volledig scherm te openen, waar slepen het draait. Op Google Play-builds plaatst **Bekijken in je ruimte** het model via ARCore op een echt oppervlak op ware grootte, en op Android 10 en nieuwer slaat de sluiterknop de weergave op in Pictures/MT_SW. FOSS- en desktopbuilds tonen het model zonder de AR-weergave.

Ook in de browser en op iPhone en iPad kun je het model draaien, eveneens zonder AR-weergave.

De bananenknop (**Banaan voor schaal**) zet een echte banaan op ware grootte naast het apparaat, in de modelweergave en in de AR-weergave. De banaan is 185 mm (7,3 in) hoog, zodat je ziet hoe groot het apparaat is. Hij staat elke keer uit als je het model opent.

### Apparaatlinks ("Ik wil er een")

Wanneer de hardware van een node wordt herkend, toont de detailweergave een inklapbare sectie **"Ik wil er een"** met links naar plaatsen om het apparaat te kopen of er meer over te leren: de productpagina van de verkoper, productvarianten en regionale marktplaatsvermeldingen (zoals AliExpress, Amazon en ondersteunde winkels), gefilterd op je land. Elke link opent via de redirectdienst `msh.to`. Apparaten zonder passende links tonen de sectie niet.

Een volledige, doorzoekbare map van alle links is ook beschikbaar via **Instellingen → Apparaatlinks**. Het item is verborgen terwijl je de instellingen voor een externe node open hebt.

Sommige van deze links zijn partnerlinks. Beide plaatsen zeggen dat boven de links: productlinks kunnen partnerlinks zijn, en aankopen kunnen Meshtastic een commissie opleveren.

### Externe shell

**Terminal openen**, in de kaart **Beheer** van de node, opent een shell op een Linux-node met `meshtasticd` 2.8.2 of nieuwer, verstuurd via het mesh. De node accepteert hem alleen van een node wiens publieke sleutel in zijn lijst **Beveiliging → Admin key** staat, dezelfde lijst die externe beheer gebruikt. De shell staat uit tenzij de beheerder van de node hem aanzet, met `DMShell: true` onder `Security` in zijn `config.yaml`. De app start eerst die beheersessie als er nog geen is, en de titel van de kaart laat zien of die actief is. De rij kan op elke `meshtasticd`-node verschijnen voordat de app de firmwareversie kent; een oudere node weigert de shell wanneer die wordt geopend. De terminal neemt het hele venster in. Antwoordt de node nooit, dan zegt het scherm dat na een minuut; een node met de shell uit antwoordt niets.

Het mesh vervoert enkele honderden bytes per seconde, en de terminal is daarop gebouwd:

- Zodra de node het eerste teken van een regel heeft teruggestuurd, verschijnt wat je typt **onderstreept** bij de cursor, totdat de node het terugstuurt. Bij een prompt die niet terugstuurt, zoals een wachtwoord, wordt niets getoond wat je typt; in de regelmodus maskeert het opdrachtvak de tekst en houdt het die uit de geschiedenis.
- De ondertitel toont de gemeten retourtijd. Wanneer de node stopt met antwoorden, zegt een regel bovenaan de terminal hoe lang geleden hij het laatst is gehoord.
- De twee rijen extra toetsen geven **ESC**, **TAB**, pijltjes, **HOME**, **END**, **PGUP** en **PGDN**. **CTRL** en **ALT** blijven ingedrukt: tik één keer om ze op de volgende toets toe te passen, twee keer om ze vast te zetten, en een derde keer om ze los te laten. **CTRL** gevolgd door **c** onderbreekt een lopende opdracht. De Ctrl- en Alt-toetsen van een fysiek toetsenbord werken gewoon.
- **Regelmodus**, in het menu **⋮**, geeft je een opdrachtvak: elke opdracht gaat in één verzending weg, **↑** en **↓** halen eerdere opdrachten terug zonder de node te vragen, en chips bieden veelgebruikte opdrachten aan voor een `meshtasticd`-host. Dit is de goedkoopste manier om de shell op een drukke mesh te gebruiken.
- Het menu **⋮** plakt ook vanaf het klembord en wijzigt de tekstgrootte.

Kleur, voortgangsregels en `clear` worden getoond zoals in een desktopterminal. Schermvullende programma's zoals `vi` of `top` tekenen het hele scherm opnieuw voor elke toets, wat het mesh niet kan dragen, dus de terminal toont in plaats daarvan een melding.

## Wanneer er geen nodes verschijnen

De lijst blijft leeg totdat je node een andere node hoort.

- **Geen apparaat verbonden** — de app is niet verbonden met een node. Zie [Verbindingen](connections).
- **Zoeken naar nodes** — de node is verbonden en luistert, maar er is nog niets binnengekomen. Controleer of de regio en modempreset overeenkomen met het mesh om je heen, en laat **Onbekende tonen** aan staan, zodat een node die zijn naam nog niet heeft verstuurd toch verschijnt. Zie [Instellingen — Radio & gebruiker](settings-radio-user).
- Een node die je verwacht, ontbreekt — controleer de filterschakelaars. **Alleen directe nodes tonen**, **MQTT uitsluiten** en **Infrastructuur uitsluiten** verbergen elk een hele categorie nodes.

## Gerelateerde onderwerpen

- [Nodemetingen](node-metrics) — gedetailleerde telemetriedashboards per node
- [Berichten & kanalen](messages-and-channels) — stuur een direct bericht naar een node
- [Kaart & waypoints](map-and-waypoints) — bekijk nodeposities geografisch
- [Lokale mesh-ontdekking](discovery) — traceroute en buurinfo voor het verkennen van de topologie
- [Signaalmeter](signal-meter) — begrijp wat de signaalbalken betekenen
