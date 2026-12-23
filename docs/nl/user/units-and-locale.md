---
title: Eenheden, meting & landinstelling
parent: Gebruikershandleiding
nav_order: 16
last_updated: 2026-10-21
description: Hoe de app temperatuur, afstand, snelheid en andere metingen opmaakt op basis van de landinstelling van je apparaat.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Eenheden, meting & landinstelling

De MT_SW-app toont temperaturen, afstanden, snelheden en tijden automatisch in de eenheden die je apparaat gebruikt. Als de instellingen van je apparaat de eenheden die je wilt niet kunnen weergeven, overschrijft een **Eenheden**-instelling in de app ze.

## Hoe het werkt

Mesh-knooppunten zenden gegevens altijd uit in **metrische eenheden** (meter, °C, m/s, hPa, enz.). Wanneer de app deze gegevens ontvangt, rekent hij ze om en toont hij de waarden in het eenhedenstelsel dat de landinstelling van je apparaat aangeeft.

Op Android worden je meetvoorkeuren bepaald door de systeeminstellingen **Taal & regio**. Op desktop (JVM) gebruikt de app de standaard `Locale` van de JVM.

Eenheden volgen de **regio** van je apparaat, niet de weergavetaal. Gewone talen — zoals **Engels** in de taalinstelling van de app of de taal per app van Android — behouden de regio die je apparaat heeft ingesteld. Een keuze die een eigen regio noemt, zoals **Engels (Canada)**, overschrijft die en neemt de eenheden van die regio mee. Op Android 16+ overschrijft de systeembrede voorkeur **Meetsysteem** de regio voor afstand, snelheid en de andere metingen — maar niet voor temperatuur, die de regio blijft volgen.

> 💡 **Tip:** Standaard hoef je niets in te stellen — wijzig je systeemvoorkeuren voor metingen en elk scherm in MT_SW werkt automatisch bij. Biedt je apparaat geen werkende regio- of meetinstelling (sommige fabrieksversies doen dat niet), stel dan **Instellingen → Eenheden** in de app in.

## Het eigen scherm van het knooppunt is apart

**Instellingen → Apparaatconfiguratie → Scherm → Schermeenheden** configureert het scherm van het knooppunt, niet de app. De instelling **12-uurs klok** werkt ook zo, en beide gelden alleen voor het display van het knooppunt. Temperatuur op dat scherm heeft een eigen instelling, **Fahrenheit weergeven**, in de telemetriemodule van het knooppunt. Zie de [Telemetriemodule-referentie](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) op meshtastic.org.

Toont je knooppuntlijst mijl terwijl het scherm van het knooppunt kilometers toont, dan komt dat hiervan: de twee worden op verschillende plaatsen ingesteld. Het wijzigen van de instelling van het knooppunt verandert nooit wat de app toont. Zie de [Display-configuratie](https://meshtastic.org/docs/configuration/radio/display)-gids op meshtastic.org voor de opties aan de kant van het apparaat.

## Temperatuur

Temperatuurwaarden van omgevingssensoren worden verzonden als **°C** en weergegeven op basis van de temperatuurvoorkeur van je apparaat.

![Omgevingsmetingen met temperatuur](../../assets/screenshots/nodes_environment_metrics.png)

| Jouw instelling | Wat je ziet |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Dit geldt voor alle temperatuurweergaven in de app: omgevingstelemetrie van knooppunten, bodemtemperatuur, dauwpunt en de assen van telemetriegrafieken.

Temperatuur volgt de **temperatuurvoorkeur** van je landinstelling, los van het afstandsstelsel. Landinstellingen die systemen mengen werken goed — een Brits toestel toont mijl voor afstand, maar **°C** voor temperatuur. Op Android 14+ overschrijft de voorkeur **Temperatuur** (Instellingen → Systeem → Talen → Regionale voorkeuren) de standaard van de landinstelling.

## Afstand & hoogte

Afstanden tussen knooppunten en GPS-hoogten worden verzonden als **meter** en automatisch geschaald en omgerekend.

![Weergave van de afstand](../../assets/screenshots/nodes_distance_info.png)

| Jouw instelling | Kleine afstand | Grote afstand | Hoogte |
|---|---|---|---|
| Metrisch | 350 m | 2,5 km | 1.200 m |
| Imperiaal (VS) | 1.148 ft | 1,6 mi | 3.937 ft |

De app gebruikt natuurlijke schaling: korte afstanden blijven in meter of voet, langere afstanden schakelen automatisch over op kilometer of mijl.

### Waar deze verschijnen

- **Knooppuntlijst** — afstand en richting naar elk knooppunt
- **Knooppuntdetail** — hoogte, afstand vanaf je positie
- **Kaart** — afstanden tot waypoints, afstanden van traceroute-hops
- **Kompas** — afstand tot het geselecteerde knooppunt

## Snelheid

GPS-grondsnelheid wordt weergegeven in de voorkeurseenheid voor snelheid van je landinstelling.

| Jouw instelling | Wat je ziet |
|---|---|
| Metrisch | 12 km/u |
| Imperiaal (VS) | 7 mph |

## Wind

Windsnelheid, windstoot en windstilte worden door de sensor verzonden in **m/s** en omgerekend voor weergave — de app toont de eenheid die weersvoorspellingen in jouw regio gebruiken, niet de ruwe eenheid van de sensor.

| Jouw instelling | Wat je ziet |
|---|---|
| Metrisch | 18,0 km/u |
| Imperiaal (VS) | 11,2 mph |

Alle drie worden overal in dezelfde eenheid getoond: in het omgevingsgedeelte van Knooppuntdetail, in het omgevingstelemetrielogboek en in de grafieken.

## Gewicht

Metingen van een aangesloten weegschaal worden verzonden in **kg** en omgerekend voor weergave.

| Jouw instelling | Wat je ziet |
|---|---|
| Metrisch | 1,50 kg |
| Imperiaal (VS) | 3,31 lb |

## Neerslag

Neerslagmetingen (totalen van het afgelopen uur en de afgelopen 24 uur) worden verzonden als **mm** en omgerekend voor weergave.

| Jouw instelling | Wat je ziet |
|---|---|
| Metrisch | 12,0 mm |
| Imperiaal (VS) | 0,47 in |

## Eenheden die nooit veranderen

Sommige eenheden zijn internationale standaarden en worden overal hetzelfde weergegeven, ongeacht je landinstelling:

| Meting | Eenheid | Waarom |
|---|---|---|
| Luchtdruk | hPa | Internationale meteorologische standaard |
| Koers / peiling | ° (graden) | Universele navigatieconventie |
| Straling | µR/h | Standaard dosimetrie-eenheid |
| GPS-coördinaten | decimale graden | Universele geografische standaard |
| Luchtvochtigheid, batterij, bodemvocht | % | Universeel |
| Datagroottes en overdrachtssnelheden | B, kB, MB, GB (decimaal: 1 MB is 1.000.000 bytes) | Komt overeen met de opslagcijfers die Android toont; het getal zelf volgt de getalnotatie van je landinstelling |

## Datum & tijd

Alle tijdstempels in de app — laatst gehoord, berichttijden, telemetrielogboeken, grafiekassen — volgen de datum- en tijdvoorkeuren van je apparaat.

| Instelling | Wat het bepaalt | Voorbeeld |
|---|---|---|
| **24-uurs tijd** | Klokformaat | 14:30 vs 2:30 PM |
| **Datumnotatie** | Volgorde van de datum | 09/05/2026 vs 05/09/2026 |

De app gebruikt ook **relatieve tijd** waar dat zinvol is — bijvoorbeeld "5 min geleden" of "2 uur geleden" in de knooppuntlijst — die automatisch wordt vertaald naar de taal van je apparaat.

## De meetsystemen wijzigen

Standaard volgt de app je apparaat, en is je meetsysteem (metrisch of imperiaal) gekoppeld aan je regio-instelling:

1. Open **Android-instellingen → Systeem → Taal & regio**
2. Wijzig je **Regio**
3. Ga terug naar MT_SW — de waarden worden meteen bijgewerkt

Op Android 16+ overschrijft de systeembrede voorkeur **Meetsysteem** de regio voor afstand, snelheid en de andere metingen — maar niet voor temperatuur. Temperatuur wordt apart bepaald, en op Android 14+ overschrijf je die alleen onder **Regionale voorkeuren → Temperatuur**.

Niet elke Engelse regio is volledig metrisch. **Engels (Verenigd Koninkrijk)** gebruikt mijlen en voet voor afstand, dus de knooppuntlijst toont mijl en hoogte in voet. Voor metrische afstanden stel je de instelling **Eenheden** van de app in op Metrisch (zie [De eenheden in de app overschrijven](#de-eenheden-in-de-app-overschrijven)), of kies je een volledig metrische regio zoals Engels (Canada), Engels (Ierland) of Engels (Nieuw-Zeeland).

Sommige telefoons bieden het menu **Regionale voorkeuren** helemaal niet en tonen alleen Engels (Verenigde Staten). Gebruik op die apparaten de instelling **Eenheden** van de app (zie [De eenheden in de app overschrijven](#de-eenheden-in-de-app-overschrijven)).

### De eenheden in de app overschrijven

Niet elk apparaat kan elke voorkeur weergeven — sommige fabrieksversies hebben helemaal geen regionale voorkeuren, sommige bieden maar één Engelse variant,
en Britse regio's zijn voor afstand imperiaal, zelfs als je hoogte liever in meter leest. Voor die gevallen
heeft de app zijn eigen schakelaar:

1. Open in MT_SW **Instellingen → Eenheden**
2. Kies **Systeemstandaard**, **Metrisch** of **Imperiaal**
3. Elk scherm wordt meteen bijgewerkt — geen herstart nodig

**Systeemstandaard** volgt de regio- en meetinstellingen van je telefoon of computer. Met **Metrisch** of **Imperiaal** geldt het voor alles, ook temperatuur (metrisch → °C, imperiaal → °F),
zelfs waar de eigen regionale voorkeuren van het systeem iets anders zeggen.
De instelling bestaat op zowel Android als desktop.

## Gerelateerde onderwerpen

- [Knooppuntmetingen](node-metrics) — waar temperatuur, afstand en sensorwaarden worden getoond
- [Telemetrie & sensoren](telemetry-and-sensors) — de sensoren die deze metingen leveren
- [Meting & opmaak](../developer/measurement) — ontwikkelaarsreferentie voor de opmaakhulpmiddelen
- [Instellingen — Radio & gebruiker](settings-radio-user) — de Display-configuratie die de eenheden op het eigen scherm van het knooppunt instelt
- [Display-configuratie](https://meshtastic.org/docs/configuration/radio/display) — eenheden-, klok- en kompasinstellingen voor het eigen scherm van het knooppunt, op meshtastic.org
