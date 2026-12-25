---
title: Kaart & waypoints
parent: Gebruikershandleiding
nav_order: 6
last_updated: 2026-12-22
description: Bekijk nodeposities op de kaart, maak en deel waypoints, beheer kaartlagen, Site Planner en signaalmetingen, en bepaal het delen van positie en privacy.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Kaart & waypoints

Het kaartscherm toont de geografische posities van nodes op je mesh, samen met gedeelde waypoints.

In de webapp werken de kaart, nodekaarten, tracks, de traceroute-kaart en de ontdekkingskaart op MapLibre, en werken de [Site Planner](#site-planner) en [kaartlagen](#kaartlagen) daar ook. Geïmporteerde bestanden en dekkingsschattingen blijven tot je de browsertab herlaadt of sluit, en `.kmz`-bestanden kun je niet importeren. Offline kaarten en terreindownloads zijn alleen beschikbaar in de Android- en desktopapp.

## Kaartweergave

De kaart toont:
- **Nodeposities** — gekleurde markers voor elke node die een locatie doorgeeft
- **Waypoints** — gedeelde interessante punten
- **Jouw positie** — je huidige GPS-locatie

### Nodemarkers

Elke node die een positie doorgeeft, verschijnt als een **nodechip** met de korte naam van de node. De chip heeft de eigen identiteitskleur van de node (een vaste kleur afgeleid van het nodenummer) — dezelfde chip als in de nodelijst, dus een node ziet er overal hetzelfde uit. De markerkleur geeft **niet** de online- of offlinestatus aan. Wanneer de positie van een node live wordt bijgewerkt, pulseert de marker even. Tik op een chip om de details van die node te openen.

### Kaartbediening

- **Zoomen** — knijp of gebruik de knoppen +/-
- **Verschuiven** — sleep om te verkennen
- **Centreren** — tik op de locatieknop om je positie te volgen
- **Node tikken** — tik op een nodemarker om de details te zien

De zwevende werkbalk geeft snel toegang tot het kompas, de kiezers voor kaarttype en lagen, nodefilters, Site Planner en locatietracking. Tik op het kompas om het weer noord-boven te zetten, of tik op de locatieknop om je huidige positie te volgen. Terwijl de kaart je volgt, zet het kompas in plaats daarvan de koerslock aan en uit, zodat de kaart meedraait met de telefoon. Op **Google Play**-versies komt er een vernieuwingsknop bij zodra een netwerklaag wordt getoond; op **FOSS** en **Desktop** vernieuw je een netwerklaag via de eigen regel in het lagenvenster.

![Zwevende kaartwerkbalk met kompas, filter, vernieuwen en locatiebediening](../../assets/screenshots/map_controls_overlay.png)

### De kaart filteren

Tik op de filterknop in de zwevende werkbalk om **Kaart filteren** te openen. **Weergave** bepaalt wat wordt getekend: **Alleen favorieten**, **Waypoints tonen**, **Precisiecirkels tonen**, en een schuifregelaar die nodes verbergt die al lang niets meer hebben laten horen. **Noderollen** is een chip per apparaatrol, plus **Alles** om elke rol te tonen; een geselecteerde chip betekent dat die rol wordt getoond. **Nodes** beperkt de set verder met **Offline nodes verbergen**, **Alleen directe nodes tonen**, **Alleen ondertekende**, **Alleen versleutelde**, **MQTT uitsluiten**, **Genegeerde nodes tonen** en **Onbekende meenemen** — dezelfde regels als de [filterschakelaars](nodes) van de nodelijst.

Een stip op de filterknop betekent dat minstens één filter nodes verbergt — controleer dat voordat je concludeert dat het mesh stil is. Als je **Waypoints tonen** uitzet, verbergt dat elk waypoint, ook je eigen. **Genegeerde nodes tonen** voegt ze aan de kaart toe in plaats van alleen die te tonen — anders dan **Alleen genegeerde nodes tonen** in de nodelijst.

## AR-meshweergave

De meshweergave tekent nodes en waypoints over de camerabeeld van de telefoon, elk in de richting en op de hoogte waar het zich bevindt, met de afstand en de leeftijd van de positie. Ze heeft een achtercamera en een oriëntatiesensor nodig, dus ze verschijnt alleen op Android-telefoons die beide hebben, zowel in de Google Play- als in de FOSS-versie. Ze is niet beschikbaar op Desktop. Bij het openen vraagt ze eerst om cameratoegang en daarna om locatie.

Tik op de knop van de meshweergave (**Meshweergave openen**) tussen de knoppen van de kaart, naast de planner, om het hele mesh te zien. De weergave opent eerst als het **terreinpanorama**: de horizon rondom, gezien vanaf de plek waar je node staat (zijn positie en hoogte), met de nodes ertegen geplaatst. Je wijzigt de plek met de knop "Van": je node (de standaard), deze telefoon, elke andere node met een positie, of een zelf ingetypte positie. De antennehoogte wordt standaard berekend uit de hoogte van de node ("Van node") en kan met de hand worden ingesteld (2, 5, 10, 20, 30 m). Nodes worden getekend zoals op de kaart (een gekleurd badge met de korte naam), met een **groene** omlijning als ze boven de rug voor hen uitsteken en een **rode** als een heuvelrug ze verbergt. Sleep om de weergave te draaien, kies het terreinbereik (2, 5, 15, 25, 40, 80 of 100 km; het laadt alleen terrein) en apart "Nodes tot" (25, 50, 100, 200, 500 of 1000 km; standaard 100 km). Nodes buiten het terreinbereik worden nog steeds getekend en alleen verborgen door heuvels binnen het geladen terrein. Tik op een node om de details te openen. Via "Opties" stel je de hoogte van de antennes van de getoonde nodes in, de radiohorizonfactor (4/3, of 1 voor een puur geometrische), het gezichtsveld (60°–360°), en of je alleen de nodes in zicht en de namen toont. In "Opties" kun je ook **Gebouwen** aanzetten (standaard uit): de horizon wordt dan verhoogd door de gebouwen uit OpenStreetMap. Je downloadt ze één keer ("Gebouwen downloaden", rond je verbonden radio: alle gebouwen tot 15 km, alleen de hoge — acht verdiepingen of 20 m en hoger — bij 25, 50 of 100 km) en ze worden van het apparaat gelezen, zodat het openen van het panorama snel blijft; "Opgeslagen gebouwen verwijderen" wist ze. Het is alleen geometrie: een node in zicht kan nog buiten radiobereik zijn, wat het verbindingsprofiel in de planner bepaalt. Het terrein komt van dezelfde bron als de planner (er is internet nodig) en de methode van de Horizon-weergave van MeshRF (GPL-3.0). De cameraknop bovenaan schakelt over naar de cameraweergave die hieronder wordt beschreven, en vanuit de camera keer je terug naar het panorama. Een track of traceroute opent meteen in de cameraweergave. De weergave wordt gefilterd met dezelfde instellingen van **Kaart filteren** als de kaart. Het touch & hold-menu van de nodelijst, de detailpagina van een node, het kompasblad, het positielogboek en een traceroute-kaart openen de weergave ook. Vanaf een node toont ze alleen die node, plus de track of route waar je vandaan kwam. Het panorama draait mee met de telefoon (de knop **Kompas**; het aanraken van de weergave zet het kompas uit, zodat je met de hand kunt rondkijken). De knop **Verplaatsen** toont dezelfde kaart als de hoofdkaart (basiskaart, zoom, nodes als gekleurde badges) met een kruis in het midden: verplaats het en laat los, dan wordt het panorama opnieuw getekend vanaf de nieuwe plek, overal in het gebied (**Terug naar mijn node** herstelt de standaardplek). De schakelaar **Alleen favorieten** in "Opties" toont alleen favoriete nodes. Nodes die geen exacte positie doorgeven krijgen **nauwkeurigheidscirkels**: een grondcirkel op de verplaatskaart, en een ovaal ter grootte van de onzekerheid in het panorama; zet ze uit via "Opties". Het bereik, de antennehoogten, de radiohorizonfactor en het nodebereik worden onthouden. De weergave gebruikt dezelfde kleuren als de rest van de app. In "Opties" staat ook **Offline terrein**: de knop "Terrein opslaan" bewaart op het apparaat het terrein rond de plek vanwaar je kijkt, voor elk bereik tot het gekozen bereik in "Hoeveel terrein opslaan" (2, 5, 15, 25, 40, 80 of 100 km; standaard 100 km) (het kost ongeveer tien tot enkele tientallen MB, en de grootte wordt getoond). Het opgeslagen terrein werkt zonder internet, en zowel het panorama als de verbindingsplanner gebruiken het; met "Opgeslagen terrein verwijderen" wis je het. Het uiterlijk van het terrein (afgeronde heuvelruggen, dalmist, rotstextuur, bossen, warm licht van een lage zon) hangt af van de instelling **Panoramakwaliteit** in "Meer opties": _Automatisch_ (standaard: begint bij de beste en schakelt zelf omlaag als het beeld gaat haperen), _Beste_, _Zeer goed_ of _Goed_ (licht). Een handmatige keuze zet de automatische modus uit. De heuvelruggen hebben een glasachtige verloop met een lichte omlijning; de rots- en bostextuur (korrel en donkere bossen op de hellingen) wordt apart aangezet met de instelling **Rots- en bostextuur** (standaard uit).

- **Tik** op een node om de detailpagina te openen, of op een waypoint om de info te zien.
- **Houd een node of waypoint ingedrukt** om het te vinden. De weergave zegt hoe ver je moet draaien en kantelen, de telefoon tikt als je dichterbij komt, en hij pulseert zodra je op het doel bent.
- Een node waarvan de positieonzekerheid jouw eigen plek omvat, heeft geen zinvolle richting, dus komt hij onderin op de radar te staan. Houd de telefoon naar beneden om de radar te vergroten.
- Geofences van waypoints worden omlijnd, en de weergave zegt wanneer je binnen één bent.
- [Signaalmetingen](#signaalmeting) die op de kaart staan, worden op de grond rond je geschilderd, in dezelfde kleuren, tot ongeveer 300 m. Terwijl een meting opneemt, zegt de weergave dat met het aantal metingen, zodat je een route kunt lopen en kunt zien hoe de dekking zich vult.

Als de positie van je telefoon geen hoogte heeft, staan doelen gelijk met jou en zegt de weergave dat de hoogte benaderend is. Zonder cameratoegang, of wanneer de telefoon te heet is, werkt de weergave gewoon als kompas verder.

## Waypoints

Waypoints zijn gedeelde interessante punten, zichtbaar voor iedereen op je mesh.

### Een waypoint maken

Je node moet verbonden zijn — de kaart negeert een touch & hold zolang dat niet zo is, omdat een waypoint opslaan betekent dat het wordt uitgezonden.

1. Houd de kaart op de gewenste plek ingedrukt.
2. Voer een naam en eventueel een beschrijving in.
3. Kies een pictogram/emoji voor het waypoint.
4. Tik op **Verzenden** om het met het mesh te delen.

Waypoints worden altijd naar het hele mesh op het primaire kanaal uitgezonden. Anders dan een bericht kan een waypoint niet naar één kanaal worden geadresseerd of als direct bericht worden verstuurd.

### Eigenschappen van een waypoint

| Eigenschap | Beschrijving |
|------------|--------------|
| Naam | Korte aanduiding (maximaal 29 tekens) |
| Beschrijving | Optionele, langere omschrijving |
| Pictogram | Visuele markeringsemoji op de kaart |
| Vergrendeld | Als het is vergrendeld, kan alleen de maker het bewerken of verwijderen |
| Verlooptijd | Optioneel tijdstip en datum waarop het automatisch verdwijnt |
| Geofence | Optioneel gebied voor een melding bij binnenkomst of vertrek — zie [Geofences van waypoints](#geofences-van-waypoints) |

### Verlooptijd van een waypoint

Een waypoint blijft staan tot het wordt verwijderd, tenzij je **Verloopt** aanzet in de waypointeditor. De schakelaar stelt de vervaldatum acht uur vooruit in; pas die aan met de kiezers **Datum** en **Tijd**. Zodra dat tijdstip voorbij is, wordt het waypoint verwijderd. Dat is handig voor tijdelijke markeringen, zoals verzamelpunten, gevaren of ontmoetingsplekken.

Verlopen waypoints worden automatisch van de kaart verborgen, zodat het beeld overzichtelijk blijft. De aftelling is gebaseerd op het absolute tijdstip dat je koos, niet op een duur vanaf het moment dat het waypoint werd gemaakt of ontvangen.

### Geofences van waypoints

Elk waypoint kan ook een **geofence** bepalen — een waarschuwingsgebied — zodat jij of anderen een melding krijgen wanneer een node het binnengaat of verlaat:

1. Stel een **straal van de geofence** in met de voorkeurchips (of **Uit** om het uit te zetten), of tik op **Gebied op kaart instellen** en daarna op de kaart op de plek waar de cirkel rond de pin moet reiken (een straal naar keuze).
2. Zodra een gebied is ingesteld, zet je **Melden bij binnenkomst** en/of **Melden bij vertrek** aan.
3. Optioneel kun je **Alleen favorieten** aanzetten om meldingen te beperken tot je favoriete nodes.

Omdat waypoints (en hun geofences) naar het hele mesh worden uitgezonden, krijgt standaard alleen de **maker** een melding. Als iemand anders een waypoint met geofence met jou deelt, biedt de detailweergave een **Meld me bij overschrijdingen**-keuze aan, zodat je ook meldingen van binnenkomst en vertrek voor dat waypoint kunt ontvangen.

### Waypoints beheren

- Tik op een waypoint om de naam, beschrijving en straal van de geofence te zien. Op **Google Play**-versies opent de eerste tik de infobel van de markering — tik op de bel om het waypoint zelf te openen
- **Vergrendelde waypoints** kunnen op het mesh alleen worden gewijzigd door de node die ze heeft vergrendeld
- Niet-vergrendelde waypoints kunnen door elk mesh-lid worden bewerkt zolang het verbonden is met een node — opslaan zendt het waypoint opnieuw uit
- Bij het bevestigen van een verwijdering wordt alleen je eigen exemplaar verwijderd. Om het ook van de kaart van iedereen anders te halen, selecteer je **Voor iedereen verwijderen** in het verwijderdialoog; dat vakje verschijnt alleen voor een waypoint dat je mag wijzigen (niet vergrendeld, of door jou vergrendeld) en alleen terwijl je verbonden bent

## Kaartlagen

Tik op het lagenpictogram op de kaart om **Kaartlagen beheren** te openen. Hier importeer je je eigen overlays in `.kml`-, `.kmz`- of GeoJSON-formaat, inclusief KMZ-grondoverlays (georefereerde afbeeldingen, zoals geëxporteerde topo- of luchtfoto-tegels), die op hun aangegeven grenzen worden getekend. Voeg er één toe door een bestand te kiezen met **Laag toevoegen**, door een bestand met MT_SW te openen, of door het vanuit een andere app met de app te delen. Een bestand dat zo wordt geopend of gedeeld, wordt geweigerd als het groter is dan 50 MB (10 MB voor GeoJSON). **Netwerklaag toevoegen** vraagt in plaats daarvan om een naam en een `https://`-URL die naar een KML- of GeoJSON-bestand verwijst (`http://` werkt ook op Desktop, maar op Android alleen voor `localhost`); die laag krijgt dan zijn eigen vernieuwingsknop in het blad. Het blad scrolt als één pagina, zodat de lijst met lagen bereikbaar blijft onder een lange lijst met gedownloade gebieden. Op **Google Play**-versies vernieuwt de vernieuwingsknop van de werkbalk meteen alle zichtbare netwerklagen.

De grootte van een laag is beperkt om het geheugen te beschermen: een GeoJSON-laag groter dan 10 MB en een KML- of KMZ-laag groter dan 50 MB worden bij het importeren geweigerd en niet getekend, en een `.json`-bestand dat geen GeoJSON is, wordt geweigerd. Op **Google Play**-versies wordt een laag met meer detail dan de kaart kan tonen niet getekend, en een melding noemt de laag.

Geïmporteerde lagen staan in een lijst met een schakelaar om elke laag te tonen of verbergen en een optie om hem te verwijderen. Elke laag — geïmporteerd of ingebouwd als overlay — heeft een eigen dekkingsschuifregelaar zolang hij aan staat, zodat een overlay kan worden uitgefaded in plaats van alleen uitgeschakeld. Dit werkt op de Google Play-versie, de FOSS-versie en **Desktop**, die dezelfde laagopslag en bestandskiezer gebruikt.

### Site Planner

**Site Planner** schat de RF-dekking voor een zender en tekent die als een kleurgecodeerde overlay op de kaart. Open hem via de knop Site Planner in de kaartwerkbalk, of vanaf de detailpagina van een node met **Dekking schatten** (alleen getoond bij nodes met een bekende positie). Het formulier heeft vier secties:

- **Locatie / zender**: naam, breedte- en lengtegraad, **Zendervermogen (W)**, **Frequentie (MHz)**, **Antennehoogte (m)** en **Antennewinst (dBi)**. Chips zoals **Huidige nodelocatie gebruiken** en **Kaartmidden gebruiken** vullen de coördinaten in.
- **Ontvanger**: **Gevoeligheid ontvanger (dBm)** en **Hoogte ontvanger (m)**.
- **Simulatie-opties**: **Max. bereik (km)**, van 1 tot 150.
- **Weergave**: **Kleurenpalet**.

Tik op **Dekking schatten** om hem uit te voeren. De app berekent de schatting zelf, met het ITU-R P.1812-propagatiemodel over Mapterhorn-terrein, op Google Play, FOSS, Desktop en de webapp allemaal. Het terrein wordt de eerste keer dat een gebied wordt geschat gedownload, dus die stap heeft een netwerkverbinding nodig; lukt dat niet, dan komt het formulier terug met een melding om je verbinding te controleren. De voltooide schatting wordt toegevoegd onder **Kaartlagen beheren** als dekkingslaag, en de kaart springt ernaar toe.

### Signaalmeting

Site Planner voorspelt de dekking; **Signaalmeting** meet haar. Zet **Opnemen** onderaan het lagenblad aan, en loop of rijd dan met je radio rond. Elk pakket dat de radio via LoRa hoort, wordt geregistreerd met zijn signaalsterkte (RSSI en SNR) en de locatie van je telefoon op dat moment. De meting luistert alleen: ze verstuurt niets op het mesh.

![Bediening van de signaalmeting die een sessie opneemt, met de kleurenlegenda, de heatmap-schakelaar en twee sessies in de lijst](../../assets/screenshots/map_signal_survey.png)

Elke keer dat je **Opnemen** aanzet, begint een nieuwe sessie, en wanneer je het uitzet, eindigt ze. De sessie wordt tijdens het opnemen op de kaart getekend: gekleurde vierkanten langs je route, elk met de duidelijkste meting die erin is gedaan. De vierkanten zijn op straatniveau ongeveer 50 m breed en worden groter als je uitzoomt, zodat een meting op stadsschaal zichtbaar blijft.

- **Kleuren** beoordelen de beste SNR van het vierkant tegen de modemvoorinstelling waarop de sessie werd opgenomen, dezelfde beoordeling als de signaalmeter: groen is goed, geel redelijk, oranje slecht en rood te zwak om op te vertrouwen. Zie [Hoe de signaalmeter werkt](signal-meter).
- **Tik op een vierkant** voor de SNR en RSSI, hoeveel metingen het bevat, hoeveel nodes er daar zijn gehoord, en wanneer de laatste binnenkwam. Lijnen lopen van het vierkant naar elke node die daar rechtstreeks werd gehoord, in de kleur van het signaal van die node, zodat je ziet welke node welke straat dekt. Een lijn eindigt waar de node zijn positie doorgeeft, met de nauwkeurigheid die hij deelt; een node die geen positie deelt krijgt geen lijn.
- **Als heatmap tonen** vervangt de vierkanten door een zachte gloed in dezelfde kleuren. Elke kleur gloeit waar de route door vierkanten van die beoordeling ging, dus een plek waar je lang stond, gloeit niet feller dan een plek waar je alleen langs reed. Vierkanten kunnen niet worden aangetikt terwijl de heatmap wordt getoond.
- **In de [AR-meshweergave](#ar-meshweergave)** worden de zichtbare sessies op de grond rond je geschilderd.
- **Sessies** staan onder de schakelaar, het nieuwste eerst. Het oogje toont of verbergt een sessie op de kaart, de downloadknop exporteert de metingen als CSV naar een bestand dat je kiest, en de prullenbak verwijdert haar.

Opnemen staat uit tot je het aanzet, en blijft aan tot je het uitzet of de app sluit, dus het gebruikt de locatie ook terwijl de app op de achtergrond draait. Metingen worden per radio bewaard. Ze blijven op je apparaat tenzij je ze exporteert, en ze zijn opgenomen in een databaseback-up. Een meting wordt geplaatst waar de radio is: door de eigen GPS van de radio zolang diens laatste fix minder dan 15 seconden oud is, anders door de fix van je telefoon als die minder dan 15 seconden oud is en nauwkeurig tot 50 m, of geen nauwkeurigheid opgeeft. Een radio met een vaste positie, of een GPS die meldt dat hij stilstaat, wordt op die positie geplaatst. Voor een radio die via het netwerk is verbonden, wordt de locatie van de telefoon alleen gebruikt zolang de radio geen eigen positie doorgeeft, omdat de radio ergens anders kan staan. Zonder een van beide wordt niets gelogd; de regel onder **Opnemen** zegt wat ontbreekt, met een knop om toegang te geven of de locatie-instellingen te openen. Opnemen wordt ook gepauzeerd zolang geen radio is verbonden en de eerste 15 seconden na het verbinden. Signaalmeting werkt op Android, iPhone/iPad en desktop. Een computer heeft geen eigen locatie, dus die gebruikt alleen de GPS-positie van de verbonden radio; totdat de radio er een heeft doorgegeven, zegt de regel onder **Opnemen** dat hij daarop wacht.

## Positie delen

### Het delen van positie inschakelen

Je node deelt zijn GPS-positie op basis van:
- **Uitzendinterval** — deel de positie op een vaste timer
- **Slimme positie** — deel alleen als je ver genoeg bent verplaatst; **Minimuminterval** bepaalt de kortste tijd tussen uitzendingen en **Minimale afstand** hoe ver je moet bewegen
- **Vaste positie** — publiceer een breedte-, lengte- en hoogtegraad die je met de hand invoert, in plaats van de GPS-meting
- **GPS-modus** — **Ingeschakeld**, **Uitgeschakeld** of **Niet aanwezig** op deze hardware; alleen aangeboden zolang **Vaste positie** uit staat

Stel het positiegedrag in via **Instellingen → Apparaatconfiguratie → Positie**; opslaan herstart de node. Zonder verbinding opent het scherm alleen-lezen, met een melding om eerst te verbinden voordat je iets wijzigt. Voor de volledige lijst met velden, zie [Instellingen — Radio & gebruiker](settings-radio-user).

### Privacy

> 🔒 **Privacy:** Positiegegevens worden naar alle nodes op je kanaal uitgezonden. Wil je je locatie niet delen, zet dan **GPS-modus** op **Uitgeschakeld**, of gebruik een **Vaste positie** ergens anders. Om een positie te blijven delen zonder jezelf precies aan te wijzen, bewerk je het kanaal in **Instellingen → Kanalen**, zet je **Exacte locatie** uit en stel je de schuifregelaar eronder in — het kanaal publiceert dan een benaderd gebied, weergegeven als ± een afstand, in plaats van een exact punt. Een kanaal dat niet veilig versleuteld is (een sleutel van één byte, de standaardsleutel, of geen sleutel op het primaire kanaal of op een secundair kanaal waarvan het primaire kanaal er een van deze is) kan geen exacte locatie dragen: de schakelaar is uitgeschakeld met "Niet beschikbaar op een kanaal dat niet veilig versleuteld is", en de schuifregelaar stopt bij 15 bit.

## Kaartbronnen

Elke versie biedt een kiezer voor de basiskaart in de kaartwerkbalk. **Google Play**-versies openen met de eigen kaarttypen van Google;
**FOSS**- en **Desktop**-versies openen met de vectorstijlen van MapLibre.
Verder naar beneden in de kiezer voor de basiskaart bieden alle drie dezelfde rasterbasiskaarten:

| Basiskaart | Opmerkingen |
| --- | --- |
| Normaal / Satelliet / Terrein / Hybride | Alleen Google Play — de eigen kaarttypen van Google |
| Liberty | Standaard op FOSS en Desktop. Vectorstraatkaart |
| Positron | Alleen FOSS en Desktop. Vectorkaart met lage contrasten; houdt nodemarkers leesbaar |
| Donker | Alleen FOSS en Desktop. Vectorkaart geschikt voor donkere thema's |
| OpenStreetMap | Klassieke raster-straattegels |
| OpenTopoMap | Rastertopografisch |
| USGS Topo / USGS-luchtfoto | Alleen Verenigde Staten |
| Esri Topo / Esri-luchtfoto | Topografisch en satellietbeelden |

Overlays kun je bovenop elke basiskaart aan- en uitzetten, via het lagenblad:

- **Weerradar** — NOAA NEXRAD-reflectiviteit (alleen Verenigde Staten)
- **Reliëfschaduw** — terreinreliëf uit een online tilebron, alleen op **FOSS** en **Desktop**;
Google Play tekent reliëfschaduw uit gedownload offline terrein.
Handig om te begrijpen waarom een verbinding faalt, omdat het LoRa-bereik door het terrein wordt beperkt

### Je eigen tilebron toevoegen

Elke XYZ-tile-eindpunt kan als basiskaart worden toegevoegd, op elke versie en op desktop.
Open **Eigen tilebronnen beheren** onderaan de kiezer voor de basiskaart en plak een URL-sjabloon met `{z}`, `{x}` en `{y}`
— plus `{s}` als de aanbieder roterende subdomeinen gebruikt. Bijvoorbeeld een nationale kaartdienst:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

Op **Android** moet het sjabloon `https://` gebruiken; gewoon `http://` werkt alleen voor `localhost`.

Tiles worden op schijf opgeslagen in de cache, dus verschuiven kost niet opnieuw downloaden van wat je net bekeek.

Op **Android** importeert hetzelfde scherm ook een lokaal `.mbtiles`-archief voor volledig offline gebruik.

Op **FOSS**-versies kies je eerst een vectorbasiskaart — Liberty, Positron of Dark —
omdat een download is gedefinieerd voor een vectorstijl, en **Download starten** blijft uitgeschakeld boven een rasterstijl.
Zet het gewenste gebied op het scherm en tik in het lagenblad in de sectie **Cachebeheer** op **Download starten**: dat maakt een gepauzeerd pakket aan voor het huidige zoomniveau plus twee niveaus dieper.
Druk op play in de rij van het pakket om te downloaden.
Terwijl de offlinedatabase opent, toont de sectie een voortgangsbalk.
Als die niet kan worden geopend, staat er in de sectie **Offlinekaarten zijn niet beschikbaar op dit apparaat** en blijft **Download starten** uitgeschakeld.
Als het gebied niet kan worden opgeslagen, staat er in de sectie **Dit gebied kan niet offline worden opgeslagen**.

Op **Google Play** downloadt de sectie **Offlinebeheer** in het lagenblad in plaats daarvan eigen offlinegebieden
— water, wegen en administratieve grenzen, geëxtraheerd uit de openbare Protomaps-basiskaartdataset en direct als kaartvormen getekend in plaats van als rastertegels.
Stel het gewenste gebied in, tik op **Download starten**, en zet, zodra het klaar is, **Op kaart tonen** aan om het te tekenen.
De schakelaar staat standaard uit, zodat een download de live kaart nooit ongevraagd bedekt.
Zonder netwerk noemt hij ook de plaatsen en wateren in beeld.
**Desktop** heeft geen downloads van offline basiskaarten, al werkt het offline terrein hieronder daar wel.

### Offline terrein

Reliëfschaduw en hoogtelijnen kunnen ook voor offlinegebruik worden gedownload, zodat een gedownload gebied nog steeds laat zien waarom een verbinding faalt wanneer er geen netwerk is. De terreingegevens komen van Mapterhorn en worden op de kaart vermeld. Op **Google Play** heeft elk gedownload gebied in de lijst **Offlinebeheer** een knop **Terrein downloaden**.
Het terrein hoort bij dat gebied en deelt diens opslaglimiet, en een gebied dat te groot is voor terrein vraagt je om in te zoomen of een kleiner gebied te kiezen.
Zodra het terrein is gedownload, maakt de knop plaats voor de schakelaars **Reliëfschaduw** en **Hoogtelijnen**, die beide uit staan tot je ze aanzet.
Reliëfschaduw wordt op volle sterkte getekend tot één zoomniveau voorbij het diepste gedownloade terrein voor die plek,
valt terug tot de halve sterkte op twee niveaus verder en verdwijnt op drie;
hoogtelijnen blijven getekend.
Op **Google Play** biedt het aanzetten van **Reliëfschaduw** ook **Dalen verduisteren** aan, standaard uit, dat dalen en kloven donkerder maakt naarmate ze minder lucht zien,
ongeacht waar ze naartoe liggen ten opzichte van het licht.
Op **FOSS**- en **Desktop**-versies heeft het lagenblad een eigen sectie **Offline terrein**:
stel het gebied in, tik op **Download starten**, en de reliëfschaduw en hoogtelijnen worden vanaf dan automatisch getekend
zodra het gedownloade gebied in beeld is.

### Offline gaan

Een pil met **Offline — toont opgeslagen kaartgegevens** verschijnt boven de kaart wanneer het apparaat geen netwerkverbinding heeft.
Op **Google Play**-versies schakelt de kaart,
als je een lokaal `.mbtiles`-archief hebt geïmporteerd, er automatisch naartoe op het moment dat het netwerk wegvalt — er is geen schakelaar om aan te denken —
en schakelt hij terug zodra je weer verbonden bent, zolang je tussendoor geen andere basiskaart zelf hebt gekozen.
Op **FOSS**-versies blijft een gedownload offlinegebied gewoon werken; de pil is daar alleen informatief.
**Desktop** downloadt offline terrein maar geen basiskaartpakketten, dus ook daar is de pil alleen informatief.

## Gerelateerde onderwerpen

- [Nodes](nodes) — bekijk en filter je nodelijst
- [Nodemetingen](node-metrics) — signaalkwaliteit en positiegeschiedenis per node
- [Lokale meshontdekking](discovery) — traceroute en buurinformatie om de mesh-topologie te begrijpen
- [Eenheden & landinstellingen](units-and-locale) — weergave van afstanden en coördinaten

## Propagatielaag

De instellingen van de kaartlagen hebben een sectie **Propagatie (weersverwachting)**: een gekleurde laag toont waar het weer het bereik van je radioband uitbreidt. Er is een keuze van soort, een transparantieschuifregelaar, een uurschuifregelaar (een verwachting van 24 uur) en automatisch vernieuwen. Beschrijving: [MT_SW-functies](mt-sw-features). Gegevens: Open-Meteo.com (CC BY 4.0). De verwachting wordt gedownload voor **gebieden**: je kunt er meerdere toevoegen (tot 8), kleiner, groter, met meer of minder detail (**Gebied voor deze weergave toevoegen**, met een keuze van detailniveau: normaal, gedetailleerd, zeer gedetailleerd). Gebieden mogen overlappen; waar dat gebeurt, wordt het gebied met het fijnere raster bovenop getekend. Elk gebied kan een naam krijgen (een naamveld bij het toevoegen; naamloze gebieden heten "Gebied 1, 2…"), en bij meerdere gebieden worden hun omtrekken op de kaart getekend. Elk gebied wordt afzonderlijk verwijderd met de prullenbakknop, en **Alle gebieden bijwerken** downloadt ze allemaal tegelijk, elk binnen de eigen grenzen. Gebieden worden op het apparaat opgeslagen; automatisch vernieuwen werkt ze samen bij zodra de oudste verwachting een paar uur oud is.
