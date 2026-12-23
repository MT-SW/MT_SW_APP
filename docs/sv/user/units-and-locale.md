---
title: Enheter, mått & språkinställning
parent: Användarguide
nav_order: 16
last_updated: 2026-10-21
description: Hur appen formaterar temperatur, avstånd, hastighet och andra mått utifrån din enhets språkinställning.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Enheter, mått & språkinställning

MT_SW-appen visar automatiskt temperaturer, avstånd, hastigheter och tider i de enheter din enhet är inställd på. Om din enhets inställningar inte kan uttrycka de enheter du vill ha, åsidosätter en inställning **Enheter** i appen dem.

## Så fungerar det

Mesh-noder sänder alltid data i **metriska enheter** (meter, °C, m/s, hPa osv.). När appen tar emot dessa data omvandlar och visar den värdena i det enhetssystem din enhets språkinställning anger.

På Android avgörs dina mätvärden av systeminställningarna för **Språk & region**. På dator (JVM) använder appen JVM:ens standardlokal.

Enheterna följer din enhets **region**, inte visningsspråket. Vanliga språk — som **Engelska** i appens egen språkinställning eller Androids språk per app — behåller den region din enhet är inställd på. Ett val som anger en egen region, som **Engelska (Kanada)**, åsidosätter den och tar med sig regionens enheter. På Android 16+ åsidosätter den systemomfattande inställningen **Måttsystem** regionen för avstånd, hastighet och de övriga mått — men inte för temperatur, som fortsätter följa regionen.

> 💡 **Tips:** Som standard finns inget att ställa in — ändra systemets måttinställningar, så uppdateras alla skärmar i MT_SW automatiskt. Om din enhet inte erbjuder någon fungerande region- eller måttinställning (en del tillverkares versioner gör inte det), ställ i stället in **Inställningar → Enheter** i appen.

## Nodens egen skärm är separat

**Inställningar → Enhetskonfiguration → Skärm → Skärmenheter** konfigurerar skärmen på noden, inte appen. Inställningen **12-timmarsklocka** gör det också, och båda gäller bara nodens display. Temperaturen på den skärmen har en egen inställning, **Visa Fahrenheit**, i nodens modul för telemetri. Se [referensen för telemetrimodulen](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) på meshtastic.org.

Om din nodlista visar miles medan nodens skärm visar kilometer, är det här orsaken: de två ställs in på olika ställen. Att ändra nodens inställning ändrar aldrig vad appen visar. Se guiden [Skärmkonfiguration](https://meshtastic.org/docs/configuration/radio/display) på meshtastic.org för alternativen på enhetssidan.

## Temperatur

Temperaturvärden från miljösensorer sänds som **°C** och visas utifrån din enhets temperaturinställning.

![Miljömätvärden med temperatur](../../assets/screenshots/nodes_environment_metrics.png)

| Din inställning | Du ser |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Detta påverkar alla temperaturvisningar i appen: nodens miljötelemetri, markens temperatur, daggpunkt och axlarna i telemetridiagrammen.

Temperaturen följer språkinställningens **temperaturpreferens**, oberoende av avståndssystemet. Lokaler som blandar system fungerar korrekt — en brittisk telefon visar miles för avstånd men **°C** för temperatur. På Android 14+ åsidosätter den regionala inställningen **Temperatur** (Inställningar → System → Språk → Regionala inställningar) lokalens standard.

## Avstånd & höjd

Avstånd mellan noder och GPS-höjder sänds som **meter** och skalas och omvandlas automatiskt.

![Visning av avståndsinformation](../../assets/screenshots/nodes_distance_info.png)

| Din inställning | Kort avstånd | Långt avstånd | Höjd |
|---|---|---|---|
| Metriskt | 350 m | 2,5 km | 1 200 m |
| Imperiskt (USA) | 1 148 ft | 1,6 mi | 3 937 ft |

Appen använder naturlig skalning — korta avstånd stannar i meter eller fot, medan längre avstånd automatiskt växlar till kilometer eller miles.

### Var dessa visas

- **Nodlista** — avstånd och riktning till varje nod
- **Nodens detaljer** — höjd, avstånd från din position
- **Karta** — avstånd till vägpunkter, avstånd för spårvägens hopp
- **Kompass** — avstånd till vald nod

## Hastighet

GPS-markhastighet visas i din lokals föredragna hastighetsenhet.

| Din inställning | Du ser |
|---|---|
| Metriskt | 12 km/h |
| Imperiskt (USA) | 7 mph |

## Vind

Vindhastighet, byar och lägsta vindhastighet sänds av sensorn som **m/s** och omvandlas för visning — appen visar den enhet som väderprognoser använder i din region, inte sensorns råa enhet.

| Din inställning | Du ser |
|---|---|
| Metriskt | 18,0 km/h |
| Imperiskt (USA) | 11,2 mph |

Alla tre visas i samma enhet överallt där de förekommer: avsnittet för miljö i nodens detaljer, loggen för miljötelemetri och diagrammen.

## Vikt

Avläsningar från en ansluten våg sänds i **kg** och omvandlas för visning.

| Din inställning | Du ser |
|---|---|
| Metriskt | 1,50 kg |
| Imperiskt (USA) | 3,31 lb |

## Nederbörd

Nederbördsmätningar (summa för 1 timme och 24 timmar) sänds som **mm** och omvandlas för visning.

| Din inställning | Du ser |
|---|---|
| Metriskt | 12,0 mm |
| Imperiskt (USA) | 0,47 in |

## Enheter som aldrig ändras

Vissa enheter är internationella standarder och visas likadant oavsett språkinställning:

| Mått | Enhet | Varför |
|---|---|---|
| Lufttryck | hPa | Internationell meteorologisk standard |
| Riktning / bäring | ° (grader) | Universell navigationskonvention |
| Strålning | µR/h | Standardenhet för dosimetri |
| GPS-koordinater | decimala grader | Universell geografisk standard |
| Luftfuktighet, batteri, markfuktighet | % | Universell |
| Datastorlekar och överföringshastigheter | B, kB, MB, GB (decimalt: 1 MB är 1 000 000 byte) | Stämmer med lagringssiffrorna som Android visar; själva talet följer språkinställningens formatering |

## Datum & tid

Alla tidsstämplar i appen — senast hörd, meddelandetider, telemetriloggar, diagramaxlar — följer din enhets datum- och tidsinställningar.

| Inställning | Vad den styr | Exempel |
|---|---|---|
| **24-timmarsklocka** | Klockformat | 14:30 mot 2:30 PM |
| **Datumformat** | Datumordning | 09/05/2026 mot 05/09/2026 |

Appen använder också **relativ tid** där det är meningsfullt — till exempel "för 5 min sedan" eller "för 2 timmar sedan" i nodlistan — vilket automatiskt anpassas till ditt enhetsspråk.

## Ändra ditt måttsystem

Som standard följer appen din enhet, och ditt måttsystem (metriskt eller imperiskt) är kopplat till din regioninställning:

1. Öppna **Android-inställningar → System → Språk & region**
2. Ändra din **region**
3. Gå tillbaka till MT_SW — värdena uppdateras direkt

På Android 16+ åsidosätter den systemomfattande inställningen **Måttsystem** regionen för avstånd, hastighet och de övriga mått — men inte för temperatur. Temperaturen hanteras separat, och på Android 14+ åsidosätter du den själv under **Regionala inställningar → Temperatur**.

Inte alla engelska regioner är helt metriska. **Engelska (Storbritannien)** använder miles och fot för avstånd, så nodlistan visar miles och höjd i fot. För metriska avstånd, ställ in appens inställning **Enheter** till Metriskt (se [Åsidosätta enheterna i appen](#overriding-the-units-in-the-app)), eller välj en helt metrisk region som Engelska (Kanada), Engelska (Irland) eller Engelska (Nya Zeeland).

Vissa telefoner erbjuder inte menyn **Regionala inställningar** alls och listar bara Engelska (USA). På dem, använd appens inställning **Enheter** (se [Åsidosätta enheterna i appen](#overriding-the-units-in-the-app)).

### Åsidosätta enheterna i appen

Inte alla enheter kan uttrycka alla inställningar — vissa tillverkares versioner levereras utan några regionala inställningar alls,
några erbjuder
bara en engelsk variant, och brittiska regioner är imperiska för avstånd även om du hellre vill läsa höjden i meter. För dessa fall har appen en egen omkopplare:

1. I MT_SW, öppna **Inställningar → Enheter**
2. Välj **Systemets standard**, **Metriskt** eller **Imperiskt**
3. Alla skärmar uppdateras direkt — ingen omstart behövs

**Systemets standard** följer telefonens eller datorns region- och måttinställningar. Om du tvingar **Metriskt** eller **Imperiskt** gäller det för
allt, även temperaturen (metriskt → °C, imperiskt → °F), även där systemets egna regionala inställningar säger något annat.
Inställningen finns på både Android och dator.

## Relaterade ämnen

- [Nodmätvärden](node-metrics) — där temperatur, avstånd och sensorvärden visas
- [Telemetri & sensorer](telemetry-and-sensors) — sensorerna som ger dessa mätvärden
- [Mätning & formatering](../developer/measurement) — utvecklarreferens för formateringsverktygen
- [Inställningar — Radio & användare](settings-radio-user) — skärmkonfigurationen som ställer in enheterna på nodens egen skärm
- [Skärmkonfiguration](https://meshtastic.org/docs/configuration/radio/display) — enheter, klocka och kompass för nodens egen skärm, på meshtastic.org
