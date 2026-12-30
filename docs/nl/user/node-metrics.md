---
title: Nodemetingen
parent: Gebruikershandleiding
nav_order: 5
last_updated: 2026-12-26
description: Telemetriedashboards voor elke mesh-node — apparaatgezondheid, omgevingssensoren, luchtkwaliteit, signaalkwaliteit, stroom, traceroute en positiegeschiedenis.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Nodemetingen

Het detailscherm van een node biedt uitgebreide telemetrie en metingen voor elke node op je mesh.

## Metingen bekijken

1. Ga naar **Nodes**.
2. Tik op de node die je wilt bekijken.
3. Scrol naar de sectie **Telemetrie** en zoek de categorie die je wilt — **Signaalkwaliteit**, **Apparaatmetingen**, **Omgevingsmetingen**, **Luchtkwaliteitsmetingen**, **Stroommetingen**, **Positie** en de rest.
4. Tik op de vernieuwknop op een rij om de node om een nieuwe meting te vragen. De grafiekknop ernaast opent de geschiedenis van die categorie, en verschijnt zodra de node dat soort telemetrie heeft gemeld.

![Nodedetails — lokaal apparaat](../../assets/screenshots/nodes_detail_local.png)

De rij **Positie** klapt uit om locatiegegevens te tonen voor nodes die GPS delen:

![Positie inline-inhoud](../../assets/screenshots/nodes_position.png)

> ℹ️ **Opmerking:** Metingen zijn alleen beschikbaar wanneer ze door de externe node zijn gemeld. Metingen worden bijgewerkt op de intervallen die zijn ingesteld in de telemetrie-instellingen van elke node.

## Apparaatmetingen

Basisgegevens over de werking die elke node meldt:

| Meting | Beschrijving |
|--------|-------------|
| Batterijniveau | Huidig batterijpercentage |
| Spanning | Batterijspanning |
| ChUtil | Percentage van de lokale zendtijd die in gebruik is |
| AirUtil | Percentage van het laatste uur dat deze node heeft gezonden |
| Uptime | Tijd sinds de laatste herstart |

Apparaatmetingen heeft geen kaarten op het detailscherm van de node. Gebruik de grafiekknop op de rij om het scherm Apparaatmetingen te openen, waar batterijniveau, spanning, ChUtil en AirUtil in de tijd worden getekend en elke meting — inclusief uptime — met tijdstempel eronder wordt vermeld. Kies bovenaan het scherm een tijdsbestek en gebruik het opslagpictogram in de app-balk om de zichtbare geschiedenis als CSV te exporteren.

Grafieken, lijsten en exports van telemetrie omvatten de nieuwste 10.000 metingen die het pakketlogboek voor een node bewaart. Daarboven vermeldt **All** (Alles) dat onder de tijdsperiodes.

> 💡 **Tip:** Waar een categorie kaarten toont — Environment, Air Quality en Power — houd een kaart ingedrukt om de waarde naar het klembord te kopiëren. Op een grafiekscherm knijp je om de tijdas te zoomen. Een onderbreking in een lijn betekent dat de node langer dan gewoonlijk stil was, en een stip is een meting met een onderbreking aan beide kanten.

## Omgevingsmetingen

Gegevens van omgevingssensoren (vereist compatibele hardware):

| Meting | Voorbeeldsensoren |
|--------|-----------------|
| Temperatuur | BME280, BME680, SHT31 |
| Luchtvochtigheid | BME280, BME680, SHT31 |
| Luchtdruk | BME280, BMP280 |
| Gasweerstand | BME680 |
| IAQ (luchtkwaliteit binnen) | BME680 |

Omgevingsmetingen worden in de tijd uitgezet, één grafiek per eenheid, onder elkaar: temperatuur, luchtvochtigheid, luchtdruk en elke andere meting die de node rapporteert krijgt een eigen grafiek met de eenheid op de Y-as. Luchtvochtigheid en bodemvocht lopen van 0 tot 100%. Een eenheid zonder gegevens krijgt geen grafiek. Gasweerstand staat in kΩ en is uit terwijl de node IAQ rapporteert, dat ervan wordt afgeleid. Tik op de chip om hem te tonen.

De **IAQ (Indoor Air Quality)**-index van de BME680 is één waarde van 0–500+, afgeleid van de gasweerstand, en wordt getoond op een schaal van zeven banden. Elke band heeft een kleur en een label:

| IAQ | Label |
|-----|-------|
| 0–50 | Uitstekend |
| 51–100 | Goed |
| 101–150 | Licht vervuild |
| 151–200 | Matig vervuild |
| 201–250 | Sterk vervuild |
| 251–350 | Zeer sterk vervuild |
| 351 en hoger | Extreem vervuild |

De IAQ-grafiek arceert deze banden achter de lijn.

Op het detailscherm van een node staat de tegel **IAQ** bovenaan de omgevingswaarden. Hij toont de waarde met zijn bandlabel, zoals **120 (Licht vervuild)**, in de kleur van de band, met een verloopbalk die aangeeft waar de waarde op de schaal valt. Tik erop om de legenda te openen.

![IAQ-legenda met de zeven banden en hun kleuren](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Tip:** Omgevingsmetingen vereisen een sensor die op de externe node is aangesloten. Niet elke node meldt omgevingsgegevens. Zie [Telemetrie & sensoren](telemetry-and-sensors) voor een volledige lijst van ondersteunde sensoren.

## Luchtkwaliteitsmetingen

Luchtkwaliteit is een speciale metingenweergave voor nodes met een fijnstof-, gasindex- of CO₂-sensor. Die is **los van de BME680 IAQ-waarde** die onder Omgevingsmetingen staat — IAQ is één index afgeleid van de gasweerstand, terwijl de weergave Luchtkwaliteit de fijnstof-, VOC-, NOx- en CO₂-metingen grafiekt.

De indexen komen eerst, dan CO₂, dan de ruwe fijnstofwaarden: AQI, VOC-index, NOx-index, CO₂, PM2.5, PM1.0, PM10.

| Meting | Eenheid | Beschrijving |
|--------|------|-------------|
| AQI | EPA-index | EPA **NowCast**-AQI, berekend uit de recente PM2.5-geschiedenis van de node, met een kleurgecodeerd ernstlabel en een verloopbalk. Metingen worden per klokuur gemiddeld, zoals de EPA doet, en de AQI wordt getoond zolang 2 van de laatste 3 klokuren een meting hebben |
| VOC-index | 1–500 | Sensirion VOC-index (SGP40, SGP41, SEN5x): **Normaal** tot 100, **Matig** tot 250, **Hoog** tot 400, **Zeer hoog** daarboven, met een verloopbalk |
| NOx-index | 1–500 | Sensirion NOx-index (SGP41, SEN5x): **Normaal** tot 20, **Matig** tot 150, **Hoog** tot 300, **Zeer hoog** daarboven, met een verloopbalk |
| CO₂ | ppm | Kooldioxideconcentratie |
| PM2.5 | µg/m³ | Fijnstof tot 2,5 micron |
| PM1.0 | µg/m³ | Fijnstof tot 1,0 micron |
| PM10 | µg/m³ | Fijnstof tot 10 micron |
| CO₂-temperatuur | °C / °F | Temperatuur die de CO₂-sensor zelf meldt (bijv. SCD4x) |
| CO₂-luchtvochtigheid | % | Relatieve luchtvochtigheid die de CO₂-sensor meldt |

CO₂-metingen zijn op ernst gekleurd, zodat je de luchtkwaliteit in één oogopslag kunt aflezen. De donkere modus gebruikt lichtere tinten van dezelfde kleuren:

| Band | CO₂-bereik (ppm) | Kleur |
|------|-----------------|-------|
| Goed | < 1000 | Groen |
| Benauwd | < 2000 | Amber |
| Slecht | < 5000 | Oranje |
| Onveilig | < 30000 | Rood |
| Ontruimen | ≥ 30000 | Donkerrood |

![Luchtkwaliteitsmetingen met CO₂-ernst in kleur](../../assets/screenshots/node-metrics_air_quality.png)

De rij **Luchtkwaliteitsmetingen** staat altijd op het detailscherm van de node; de grafiekknop verschijnt zodra de node luchtkwaliteitstelemetrie heeft gemeld. In de weergave Luchtkwaliteit kun je:

- Een **tijdsbestek** voor de grafieken kiezen. Fijnstofwaarden delen één as die zo is geschaald dat nulwaarden zichtbaar blijven, en CO₂ heeft een eigen as rechts, zodat die de andere waarden niet platdrukt.
- Filter met **meetchips** — alleen metingen met gegevens worden getoond. Zolang het logboek een AQI heeft, begint de grafiek bij de indexen en CO₂, en blijven de fijnstofmetingen uit de grafiek en uit de logregels met een AQI. Als alleen AQI, VOC, NOx of CO₂ in de grafiek staat, arceren de ernstbanden de achtergrond. Een chip die je aan of uit zet, blijft zo de volgende keer dat je de weergave opent; de legenda-chips van de Environment-grafiek werken op dezelfde manier.
- Tik op de tegel **AQI**, **VOC-index** of **NOx-index** op het detailscherm van de node om de legenda te openen.
- **Vernieuwen / opvragen** van de nieuwste luchtkwaliteitstelemetrie.
- **Exporteren naar CSV** voor analyse in een spreadsheet.

Zie [Telemetrie & sensoren](telemetry-and-sensors) voor ondersteunde luchtkwaliteitshardware.

## Signaalkwaliteit

Informatie over de kwaliteit van het radiosignaal:

| Meting | Beschrijving |
|--------|-------------|
| SNR | Signaal-ruisverhouding (hoger is beter) |
| RSSI | Ontvangen signaalsterkte (dichter bij 0 is beter) |
| Ruisvloer | Lokaal achtergrond-RF-geluid in dBm (negatiever is stiller) |

### Referentie signaalkwaliteit

Signaalkwaliteit wordt beoordeeld op basis van de **SNR ten opzichte van de demodulatiedrempel van de actieve LoRa-modempreset**, niet op vaste grenzen — een bepaalde SNR betekent iets anders op verschillende presets (bijvoorbeeld −16 dB is Goed op Long Fast maar Geen op Short Fast). Wanneer zowel RSSI als een meting van de ruisvloer beschikbaar zijn, vergelijkt de app ook hun verschil met de limiet van de preset en gebruikt de slechtste beoordeling. Anders is RSSI alleen ter weergave. In de tabel is *limiet* de SNR-limiet van de preset.

| Kwaliteit | Criteria |
|---------|----------|
| Goed | SNR boven de limiet van de preset |
| Matig | minder dan 5,5 dB onder de limiet |
| Slecht | 5,5 dB tot 7,5 dB onder de limiet |
| Geen | meer dan 7,5 dB onder de limiet |

Zie [De signaalmeter begrijpen](signal-meter) voor de volledige uitleg.

Lokale statistieken van je verbonden node worden ook in Signal Quality getoond, als die beschikbaar zijn. Deze logboeken bevatten ruisvloer, verkeerstellers, relaistellers, aantallen online nodes en uptime. De grafiek van de ruisvloer gebruikt een gestreepte referentielijn bij −85 dBm om een drukke RF-omgeving te herkennen. Waar SNR in de grafiek staat, markeren gelabelde lijnen waar de beoordelingen Good, Fair en Bad beginnen voor je LoRa-preset.

- **Opvragen** — vraag de verbonden node om een nieuw rapport met lokale statistieken
- **Wissen** — verwijder de logboeken met lokale statistieken van die node
- **Opslaan** — exporteer de zichtbare geschiedenis van lokale statistieken als CSV

## Stroommetingen

Telemetrie over stroombeheer (vereist INA-sensor of compatibele hardware):

| Meting | Beschrijving |
|--------|-------------|
| Spanning | Spanningsmeting per kanaal |
| Stroom | Stroomafname per kanaal, in milliampère |

Het detailscherm van de node toont een kaart voor elk kanaal dat gegevens heeft gemeld, tot acht, onder de naam die je het kanaal hebt gegeven of **Kanaal** *N*. Een kanaal dat alleen spanning of alleen stroom heeft gemeld, toont alleen die waarde. De grafiekknop op de rij **Stroommetingen** opent het grafiekscherm. Het toont een chip voor elk kanaal dat gegevens heeft gemeld, tot acht, en grafiekt het kanaal dat je kiest. Gebruik het labelveld onder de chips om een kanaal een eigen naam te geven, zoals Zonne-energie of Accu. De app berekent geen wattage uit spanning en stroom.

## Traceroute

Traceroute toont het pad dat een bericht door het mesh neemt:

1. Tik in de sectie **Telemetrie** van het detailscherm van de node op de vernieuwknop op de rij **Traceroute**. Je kunt je eigen node niet traceren. De app stuurt hooguit één traceroute per 10 seconden, naar elke node, en **Route traceren** in het ingedrukt-menu van de nodelijst deelt die wachttijd.
2. De app stuurt een traceroute-verzoek naar de doelnode. Het verzoek toont **Wachten op antwoord** in de geschiedenis totdat het is afgerond.
3. Resultaten tonen elke hop met zijn SNR.

De ring op de traceroute-knop toont de seconden tot het volgende verzoek is toegestaan, en **Route traceren** in de nodelijst toont **Route traceren over** *N* **s** tijdens dezelfde wachttijd.

### Traceroute-resultaten lezen

Een traceroute is een retourreis, dus elk bewaard resultaat heeft een hopaantal in elke richting, **Heen-hops** en **Terug-hops**, plus de **Retourtijd** in seconden. Een resultaat met **Direct** bereikte het doel zonder relay ertussen. Tik op een resultaat om de route naar de bestemming en de route terug naar jou te lezen, met de SNR van elke hop. Die weergave biedt **Op kaart bekijken**, die hetzelfde pad tekent met de route naar de bestemming als doorgetrokken lijn en de route terug naar jou als gestreepte lijn — zolang de begin- en doelnodes beide een positie hebben gedeeld.

Een relay die zichzelf niet in de route heeft vastgelegd, wordt getoond als **Onbekende hop**, en een relay waarvan je node geen gegevens heeft, wordt getoond als zijn node-ID, zoals `!a1b2c3d4`. Een hop waarvan de node het laatst via MQTT is gehoord, wordt gemarkeerd als `(MQTT)`.

De geschiedenis bewaart ook traceroutes die deze app niet heeft aangevraagd:

- **Waargenomen** markeert een antwoord van deze node op een verzoek dat elders is gedaan, zoals een traceroute die vanaf het eigen scherm van je node is gestart. Het heeft hopaantallen maar geen retourtijd, en de punten op de grafiek zijn holle ringen.
- **Getraceerd door** *node* markeert een traceroute die die node naar de jouwe heeft uitgevoerd. Die toont de inkomende route met de SNR van elke hop, maar geen terugroute, geen retourtijd en geen kaart, en hij staat niet op de grafiek.

Een resultaat met **Geen antwoord** betekent dat het doel niet binnen twee minuten antwoordde, of dat het mesh meldde dat het verzoek niet kon worden afgeleverd. Het doel kan buiten bereik zijn, slapen, of zo zijn ingesteld dat het niet antwoordt. Wacht tot de cooldown van 10 seconden voorbij is en probeer opnieuw; blijft het mislukken, stuur dan eerst een direct bericht om te bevestigen dat de node überhaupt bereikbaar is.

Een resultaat met **Snelheid beperkt** betekent dat je node het verzoek heeft geweigerd, omdat hij één traceroute per 10 seconden verstuurt. Wacht tot de cooldown voorbij is en probeer opnieuw.

## Positielogboek

De grafiekknop op de rij **Positie** opent de positiegeschiedenis van de node: zijn spoor op een kaart, en een lijst van elk positierapport met breedtegraad, lengtegraad, zichtbare satellieten, hoogte, snelheid, koers en tijdstempel. Vanuit de app-balk kun je:

- **GPX exporteren** om het spoor als GPX-bestand op te slaan. Rapporten zonder GPS-fix worden weggelaten.
- De lijst als CSV opslaan.
- Het opgenomen spoor **wissen**, na bevestiging. Dit kan niet ongedaan worden gemaakt.
- Een externe node om een nieuwe positie vragen.

## Buurinfo

Toont welke nodes een bepaalde node rechtstreeks kan horen, handig om de topologie van het mesh te begrijpen. De rij **Buurinfo** verschijnt zodra de buurlijst van die node de app heeft bereikt, of terwijl de module aan staat voor je verbonden node. De grafiek toont het aantal buren en de gemiddelde SNR van elk rapport, en de lijst toont elk rapport en elk verzoek dat geen antwoord kreeg. Zie [Lokale mesh-ontdekking](discovery#buurinfo) voor het inschakelen van de module.

## Hostmetingen

Nodes die MT_SW op een Linux-host draaien, zoals een Raspberry Pi, melden de eigen gezondheid van de host — vrij geheugen, vrije schijfruimte, belastingsgemiddelden over één, vijf en vijftien minuten, en hoe lang de host al draait. Een belastingsbalk is vol bij een belasting van 1,00. De rij **Host Metrics** staat altijd in de lijst; de grafiekknop verschijnt zodra een node ze heeft gemeld.

## PAX-metingen

Een node met de PAX-tellermodule meldt hoeveel Wi-Fi- en Bluetooth-apparaten hij in de buurt zag, als schatting van de mensenmassa, en grafiekt de twee tellingen naast hun totaal. De rij **PAX-metingen** staat altijd vermeld; de grafiekknop verschijnt zodra die gegevens zijn gemeld. De tellingen gaan over apparaten, niet over mensen.

## Gerelateerde onderwerpen

- [Nodes](nodes) — nodelijst, filteren en sorteren
- [Telemetrie & sensoren](telemetry-and-sensors) — ondersteunde sensoren en configuratie
- [Signaalmeter](signal-meter) — hoe signaalkwaliteit wordt berekend uit SNR en RSSI
- [Lokale mesh-ontdekking](discovery) — details over traceroute en buurinfo
- [Eenheden & landinstellingen](units-and-locale) — weergaveformaten voor temperatuur, afstand en snelheid
