---
title: Telemetrie & sensoren
parent: Gebruikershandleiding
nav_order: 9
last_updated: 2026-11-15
description: Sensordata op het mesh — ondersteunde omgevings-, luchtkwaliteits- en vermogenssensoren, plus gidsen voor configuratie en weergave.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetrie & sensoren

Mesh-knooppunten kunnen sensorgegevens verzamelen en delen via het mesh-netwerk. Telemetrie laat knooppunten met sensoren omgevings-, vermogens- en apparaatgezondheidsinformatie uitzenden, zichtbaar op het knooppuntdetailscherm en over tijd gelogd.

## Apparaattelemetrie

Alle mesh-knooppunten rapporteren basale apparaattelemetrie:

| Meting | Beschrijving | Typisch bereik |
|--------|-------------|---------------|
| Batterijniveau | Ladingspercentage | 0–100% |
| Spanning | Batterijspanning | 3,0–4,2 V (LiPo) |
| ChUtil | % van de lokale zendtijd in gebruik | 0–100% |
| AirUtil | % van het laatste uur dat dit knooppunt zendde | 0–100% |
| Uptime | Seconden sinds de laatste start | Varieert |

## Omgevingssensoren

Ondersteunde omgevingssensoren:

### Temperatuur & luchtvochtigheid

| Sensor | Temperatuur | Luchtvochtigheid | Luchtdruk | Opmerkingen |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Aanbevolen alles-in-één |
| BME680 | ✓ | ✓ | ✓ | Voegt gasweerstand/IAQ toe |
| SHT31 | ✓ | ✓ | — | Hoge nauwkeurigheid |
| MCP9808 | ✓ | — | — | Precisietemperatuur |
| LPS22 | — | — | ✓ | Alleen luchtdruk |

### Luchtkwaliteit

| Sensor | Meting | Opmerkingen |
|--------|--------|-------|
| BME680 | Gasweerstand / IAQ | Vluchtige organische stoffen |
| PMSA003I | PM1.0, PM2.5, PM10 | Zie [Luchtkwaliteitsmetingen](#luchtkwaliteitsmetingen) |
| SEN55 | PM, VOC, NOx, Temp, luchtvochtigheid | Multisensor. De VOC- en NOx-indexen verschijnen als kaarten en grafiekreeksen |
| SEN6x | PM, CO₂, Temp, luchtvochtigheid | Het statusregister wordt altijd geëxporteerd; meldt het een fout (ventilator, RH&T, gas, CO₂, HCHO of PM), dan verschijnen de foutnamen als Sensorstatuskaart en bij elk luchtkwaliteitslogboekitem |

### Bodem

| Meting | Eenheid | Opmerkingen |
|--------|--------|-------|
| Bodemtemp | °C / °F | Gemeld naast bodemvochtigheid door bodemsondes |
| Bodemvocht | % | Volumetrisch watergehalte |

Beide verschijnen als infokaarten op het knooppuntdetailscherm, naast de andere omgevingsmetingen.

Bodemsonde- en waterkwaliteitssondechemie (pH, geleidbaarheid, saliniteit, NPK, opgeloste zuurstof, ORP, troebelheid, nitraat, ammonium, zuurstofvraag, zonnestraling) verschijnt als een rij **Bodem & water** van infokaarten op het knooppuntdetailscherm zodra een knooppunt daarvan iets meldt, en is opgenomen in de export van de knooppuntdatabase. Er is geen grafiek- of logscherm, en de rij heeft geen aanvraagknop.

### Licht & UV

| Sensor | Meting |
|--------|--------|
| OPT3001 | Omgevingslicht (lux) |
| VEML7700 | Omgevingslicht (lux) |
| LTR390 | UV-index |

### Weer en andere metingen

| Meting | Eenheid | Waar het verschijnt |
|--------|--------|------------------|
| Windsnelheid | km/u of mph | Kaart en grafiek. Sensoren rapporteren meter per seconde; de app rekent om naar je eenheidsinstelling, en de grafiek gebruikt dezelfde eenheid als de kaart |
| Windrichting, windstoot en windstilte | graden, km/u of mph | Vermeld bij elke meting op het scherm Omgevingsmetingen; niet in een grafiek |
| Neerslag, laatste uur en laatste 24 uur | mm of in | Vermeld bij elke meting op het scherm Omgevingsmetingen; niet in een grafiek |
| Bliksem, inslagen in het laatste uur en stormafstand | aantal, km of mi | Kaart en vermeld bij elke meting op het scherm Omgevingsmetingen; niet in een grafiek. Van een AS3935-detector. Stormafstand is altijd in km of mi, omdat de detector hele kilometers bepaalt |
| Straling | µR/h | Kaart en grafiek |
| Gewicht | kg of lb | Alleen kaart — loadcells, zoals een bijenkorfweegschaal |
| Afstand | mm of in | Alleen kaart — waterstand, van een afstandssensor |
| Dauwpunt | °C of °F | Alleen kaart — berekend uit temperatuur en luchtvochtigheid |
| 1-Wire-temperatuur | °C of °F | Kaart en grafiek, tot acht DS18B20-achtige sondes |
| ADC-spanning | V | Kaart en grafiek, tot acht ruwe analoge kanalen |

## Vermogensmetingen

Knooppunten met INA-serie vermogenssensoren kunnen rapporteren:

| Meting | Beschrijving |
|--------|--------------|
| Spanning | Spanningsmeting per kanaal |
| Stroom | Stroomverbruik per kanaal, in mA |

Het knooppuntdetailscherm toont alleen-lezen kaarten voor elk kanaal dat gegevens heeft gemeld, tot acht. Gebruik de grafiekknop op de rij **Vermogensmetingen** om het grafiekscherm te openen, dat een chip toont voor elk kanaal dat gegevens heeft gemeld — tot acht — en het gekozen kanaal grafisch weergeeft. Hernoem een kanaal daar, in het labelveld onder de chips, naar bijvoorbeeld Zon of Accu. Er is geen aparte wattmeting; de app toont spanning en stroom in grafieken en berekent het vermogen daaruit niet.

Handig voor het bewaken van zonnelading of accugezondheid op afgelegen knooppunten.

## Telemetrie configureren

1. Ga naar **Instellingen → Modulconfiguratie → Telemetrie**.
2. Elke meetgroep heeft een eigen aan/uit-schakelaar en een eigen interval:
   - **Apparaatmetingen** — accu, spanning, uptime, ChUtil en AirUtil. De schakelaar **Apparaatmetingen uitzenden** verschijnt alleen op firmware 2.7.13 en nieuwer. Staat hij uit, dan stopt het knooppunt met het uitzenden van deze metingen naar het mesh, maar stuurt het ze nog steeds naar de verbonden app; op oudere firmware kun je het interval wijzigen maar niet het uitzenden stoppen
   - **Omgevingsmetingen** — temperatuur, luchtvochtigheid, luchtdruk en de andere sensorwaarden
   - **Luchtkwaliteitsmetingen** — deeltjes- en CO₂-waarden
   - **Vermogensmetingen** — de spannings- en stroomwaarden per kanaal

   Omgeving heeft een extra schakelaar, **Show on device screen**, om de waarden op het eigen scherm van het knooppunt te tonen,
   en **Display Fahrenheit** om de temperaturen daar in Fahrenheit te tonen. Vermogen heeft
   **Power Screen** voor hetzelfde doel.

### Een interval kiezen

Dit zijn richtwaarden, geen vaste schema's. Op een druk mesh schakelt de firmware automatisch over op langere intervallen,
afhankelijk van hoeveel knooppunten online zijn, dus je hoeft ze niet voor elke meshgrootte met de hand af te stellen.
Verlaag het interval alleen bewust om batterij te sparen.


## Luchtkwaliteitsmetingen

Knooppunten met deeltjes- of CO₂-sensoren rapporteren luchtkwaliteitsgegevens:

| Meting | Eenheid | Beschrijving |
|--------|--------|-------------|
| PM1.0 | µg/m³ | Ultrafijn stof |
| PM2.5 | µg/m³ | Fijn stof |
| PM10 | µg/m³ | Grof stof |
| VOC-index | 1–500 | Vluchtige organische stoffen, van een Sensirion SGP40, SGP41 of SEN5x |
| NOx-index | 1–500 | Stikstofoxiden, van een Sensirion SGP41 of SEN5x |
| CO₂ | ppm | Koolstofdioxideconcentratie |

CO₂-sensoren zoals de SCD4x rapporteren ook hun eigen temperatuur en luchtvochtigheid, die naast de hierboven genoemde waarden verschijnen. Op basis van PM2.5-geschiedenis berekent de app daarnaast een **EPA NowCast AQI**-waarde.

De CO₂-waarde wordt kleurgecodeerd naar ernst (Goed → Benauwd → Slecht → Onveilig → Evacueren). Zie [Knooppuntmetingen — Luchtkwaliteit](node-metrics#luchtkwaliteitsmetingen) voor de exacte ppm-bereiken, kleuren en AQI-details.

Luchtkwaliteitsgegevens kunnen als infokaarten op het knooppuntdetailscherm worden bekeken, over tijd in een grafiek worden weergegeven en naar CSV worden geëxporteerd.

## Telemetrie bekijken

1. Ga naar **Knooppunten** en selecteer een knooppunt.
2. De sectie **Telemetrie** toont een rij voor elk meettype — Apparaat, Omgeving, Luchtkwaliteit, Vermogen, Host, PAX en de rest — of het knooppunt dat nu al heeft gemeld of niet. Een rij vult zich met waarden en krijgt een grafiekknop zodra dat knooppunt dat soort telemetrie heeft verzonden. Een lege rij betekent dat er niets is aangekomen, niet dat de sensor ontbreekt. **Bodem & water** is de uitzondering: die rij verschijnt pas nadat het knooppunt bodem- of waterwaarden heeft gemeld.
3. Gebruik de grafiekknop op een rij om de geschiedenis van die meting te openen, waar je een tijdsbereik kunt kiezen. De schermen Apparaat, Omgeving, Luchtkwaliteit, Vermogen, Signaalkwaliteit en Positie exporteren hun waarden ook als CSV.

![Knooppuntdetailscherm met het actiemenu van de telemetriegrafiek geopend](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Problemen oplossen

- **Geen omgevingsgegevens zichtbaar?** Het externe knooppunt heeft een fysieke sensor nodig (bijv. een BME280 via I2C). Apparaattelemetrie (batterij, uptime) is altijd beschikbaar, maar omgevingsmetingen vereisen hardware.
- **Verouderde waarden?** Controleer het rapportage-interval — heel lange intervallen (7200 s en meer) betekenen dat gegevens zelden worden bijgewerkt. Controleer ook of het externe knooppunt nog online is.
- **Sensorconflict op de I2C-bus?** Sommige sensoren delen I2C-adressen. Heb je meerdere sensoren op dezelfde bus, controleer dan op adresconflicten in de seriële debugoutput van het knooppunt.

## Gerelateerde onderwerpen

- [Knooppuntmetingen](node-metrics) — telemetrie bekijken op het knooppuntdetailscherm
- [Instellingen — Modules & beheer](settings-module-admin) — configuratie van de telemetriemodule
- [Eenheden & landinstelling](units-and-locale) — weergave-eenheden voor temperatuur en luchtdruk
