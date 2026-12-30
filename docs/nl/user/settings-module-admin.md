---
title: Instellingen — Modules & beheer
parent: Gebruikershandleiding
nav_order: 8
last_updated: 2026-12-27
description: Configureer optionele functiemodules (MQTT, telemetrie, vooraf opgestelde berichten, TAK en meer) en voer apparaatbeheer uit.
aliases:
  - modules
  - module-config
  - administration
---

# Instellingen — Modules & beheer

Configureer optionele functiemodules en voer apparaatbeheer uit. Modules breiden MT_SW uit met gespecialiseerde mogelijkheden — elk module kan afzonderlijk aan of uit worden gezet.

Schakel alleen de modules in die je gebruikt. Modules die je niet gebruikt uitschakelen vermindert zendtijd, bespaart batterij en vereenvoudigt je configuratie. Een module die je verwacht, kan om drie redenen ontbreken: de rol van je knooppunt schakelt hem niet in, je firmware is ouder dan de release die hem heeft toegevoegd, of de firmwarebuild sluit hem uit voor deze hardware.

Modulinstellingen gebruiken een kaartindeling met schakelaars, keuzelijsten, tekstvelden en schuifregelaars:

![Een schakelaar in de aan-stand](../../assets/screenshots/settings_switch.png)

![Een keuzelijst, uitgeklapt om de lijst met opties te tonen](../../assets/screenshots/settings_dropdown.png)

![Een tekstveld met een ingevoerde waarde](../../assets/screenshots/settings_text_field.png)

![Een modulekaart met titel en gegroepeerde bedieningselementen](../../assets/screenshots/settings_titled_card.png)

## Modulconfiguratie

Elke module staat onder **Instellingen → Modulconfiguratie**.

Het opslaan van een modulescherm herstart het knooppunt: de knop leest **Opslaan en herstarten**, en het knooppunt is daarna enkele seconden niet bereikbaar. Externe melding en Mesh-baken zijn de uitzonderingen: hun knop leest **Opslaan**. Externe melding kan voor sommige wijzigingen het knooppunt toch herstarten, terwijl een wijziging van Mesh-baken zonder herstart wordt toegepast.

### MQTT-module

Koppelt meshberichten heen en weer met een MQTT-broker voor internetverbinding. Zo breid je je mesh uit buiten het LoRa-bereik of koppel je hem aan domotica-systemen.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Address | MQTT-brokeradres | `mqtt.meshtastic.org` |
| Encryption Enabled | Gepubliceerde pakketten blijven versleuteld met de kanaalsleutel | Aan |
| JSON Output Enabled | MQTT-berichten publiceren en verwerken als JSON. Alleen getoond voor een knooppunt met firmware ouder dan 2.8, die JSON-ondersteuning verwijderde, of zolang de instelling nog aan staat | Uit |
| Map Reporting | Positie publiceren op de openbare kaart — zie de kaartrapportagekaart hieronder | Uit |
| MQTT Client Proxy | Laat de verbonden app het MQTT-verkeer van het knooppunt dragen, in plaats van dat het knooppunt de broker zelf bereikt | Uit |
| MQTT Enabled | Zet de MQTT-brug aan | Uit |
| MQTT proxy in this app | De app-kant van **MQTT Client Proxy**: of deze app als relais dient. Toont of het relais draait, en kan alleen aan worden gezet terwijl **MQTT Enabled** en **MQTT Client Proxy** beide aan staan. Zie [MQTT](mqtt) | — |
| Password | Authenticatiewachtwoord | Dat van de openbare broker |
| Root Topic | Basispad van het MQTT-onderwerp | `msh` |
| TLS Enabled | Gebruik een beveiligde verbinding | Uit |
| Username | Authenticatiegebruikersnaam | Die van de openbare broker |

Wanneer je **Map Reporting** aanzet, verschijnt een toestemmingskaart met de kop *Toestemming om niet-versleutelde knooppuntgegevens
via MQTT te delen*, met daaronder een schakelaar **I agree.** De rest van de kaart is pas op het scherm zichtbaar
pas nadat je hebt ingestemd:

| Instelling | Beschrijving |
|---------|-------------|
| I agree. | Expliciete toestemming om je knooppuntgegevens te verzenden, inclusief een benaderde positie, niet-versleuteld. Kaartrapportage start niet zonder deze toestemming |
| Map Publish Interval | Hoe vaak er wordt gerapporteerd. Een keuzelijst met vaste intervallen van 1 uur tot 72 uur — kortere intervallen worden niet aangeboden |
| Precision slider | De schuifregelaar heeft geen eigen label. Hij bepaalt hoe grof je positie wordt gepubliceerd, van 12 tot 15; de regel eronder toont *±* de resulterende afstand, in je eigen eenheden |

Zie [MQTT](mqtt) voor een uitgebreide gebruikshandleiding, inclusief versleuteling, privacy en brokerinstelling.

### Seriële module

Schakelt seriële poortcommunicatie in voor externe apparaatkoppelingen (GPS-modules, sensoren of eigen hardware). Wanneer ingeschakeld, kan de seriële poort van het knooppunt protobuf- of tekstgegevens verzenden en ontvangen, zodat externe microcontrollers of computers met het mesh kunnen communiceren.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Baud | Poortsnelheid, van **110 Baud** tot **921600 Baud** | Standaard |
| Echo | Verzonden pakketten terugsturen via de seriële poort | Uit |
| Mode | Welk protocol de poort spreekt: **Standaard**, **Simple**, **Protobufs**, **Text Message**, **NMEA Positions** of **CalTopo**, plus `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` en `LOGTEXT` onder hun firmwarenamen | Standaard |
| Override Console Serial Port | Neem de poort over die de debugconsole normaal gebruikt | Uit |
| Receive data (rxd) GPIO pin / Transmit data (txd) GPIO pin | GPIO-pinnen voor de seriële verbinding | 0 |
| Serial Enabled | Zet seriële communicatie aan | Uit |
| Timeout | Hoe lang te wachten voordat ontvangen gegevens als compleet pakket worden beschouwd. 0 gebruikt 250 ms | 0 |

### Externe meldingsmodule

Bedient zoemer-, LED- of trilmeldingen op je knooppunthardware. Handig voor apparaten die fysiek moeten signaleren wanneer een bericht binnenkomt — vooral nuttig bij onbewaakte of buitenopstellingen.

Er zijn twee onafhankelijke triggers — een binnenkomend **bericht** en een ontvangen **belteken** —
en elk kan de LED, de zoemer en de trilmotor afzonderlijk aansturen, wat zes schakelaars oplevert.
De firmware zet de module aan
en kiest de uitgangen, op hardware met een zoemer, trilmotor of meldings-LED; elders staat alles uit.

| Instelling | Beschrijving |
|---------|-------------|
| Active | Of de LED-pin actief-hoog of actief-laag is. Getoond zodra **Output pin GPIO** is ingesteld |
| Alert when receiving a bell / Alert GPIO buzzer when receiving a bell / Alert GPIO vibra motor when receiving a bell | Welke uitgangen reageren op een ontvangen belteken |
| Alert when receiving a message / Alert GPIO buzzer when receiving a message / Vibra Motor Alert | Welke uitgangen reageren op een binnenkomend bericht |
| External Notification Enabled | Hoofdschakelaar voor de module |
| GPIO Output Duration | Hoe lang één melding duurt |
| Nag Timeout | Blijf de melding herhalen zolang tot ze is bevestigd. **Niet ingesteld** schakelt herhalen uit |
| Output pin GPIO | Pin waarop de LED is aangesloten |
| Output pin buzzer GPIO | Pin waarop de zoemer is aangesloten |
| Output pin vibra GPIO | Pin waarop de trilmotor is aangesloten |
| Ringtone | De toon die op een PWM-zoemer wordt afgespeeld, in RTTTL. Kan uit een bestand worden geïmporteerd |
| Use I2S As Buzzer | Stuur de melding in plaats daarvan via een I2S-audio-uitgang |
| Use PWM Buzzer | Stuur de zoemer aan met PWM, waarmee toonhoogtes mogelijk zijn in plaats van één toon. Getoond zodra **Output pin buzzer GPIO** is ingesteld |

### Opslaan & doorsturen-module

Slaat berichten op voor knooppunten die tijdelijk offline waren, en speelt ze opnieuw af wanneer die knooppunten weer verbinden. Essentieel voor meshes waarin knooppunten regelmatig in en uit bereik gaan — zorgt dat berichten niet verloren gaan bij korte onderbrekingen. Een server heeft een ESP32 met PSRAM of een Linux-`meshtasticd`-knooppunt nodig. Een knooppunt in de rol Router of Router Late werkt als server, ook als de serverinstelling uit staat.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| History Return Max | Meest opgeslagen berichten die per verzoek worden teruggegeven. 0 gebruikt 25 | 0 |
| History Return Window | Hoe ver terug, in minuten, opgeslagen berichten worden teruggegeven. 0 gebruikt 240 | 0 |
| Number of records | Meest op te slaan berichten. 0 gebruikt driekwart van het vrije PSRAM | 0 |
| Send Heartbeat | Periodiek aankondigen dat dit knooppunt een opslaan-en-doorstuurserver is | Uit |
| Server | Werk als opslaan-en-doorstuurserver voor de mesh | Uit |
| Store and Forward Enabled | Zet opslaan en doorsturen aan | Uit |

### Bereiktestmodule

Geautomatiseerd hulpmiddel voor het testen van de verbindingskwaliteit tussen knooppunten. Wanneer ingeschakeld, zendt het knooppunt periodiek testberichten met oplopende tellers uit. Een ontvangend knooppunt logt deze berichten, zodat je kunt lopen of rijden en later kunt analyseren op welke afstand berichten niet meer binnenkwamen.

Bereiktest werkt alleen op een beveiligd primair kanaal. Zolang je primaire kanaal de standaard kanaalsleutel gebruikt,
blijven de interval- en CSV-bedieningen uitgeschakeld — je kunt een reeds ingeschakelde module nog wel uitzetten —
en bij opslaan wordt de module geforceerd uitgeschakeld als het kanaal
weer openbaar is geworden.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Range Test Enabled | Zet bereiktesten aan | Uit |
| Save | Registreer ontvangen testgegevens als CSV op het eigen bestandssysteem van het knooppunt. Alleen ESP32-knooppunten | Uit |
| Sender Interval | Tijd tussen testzendingen, te kiezen uit een keuzelijst met vaste intervallen. **Niet ingesteld** stopt het verzenden | Niet ingesteld |

### Telemetriemodule

Bepaalt welke telemetriegegevens je knooppunt met het mesh deelt. Telemetrie omvat de gezondheid van het apparaat (batterij, uptime) en gegevens van omgevingssensoren (temperatuur, luchtvochtigheid, luchtdruk).

Elk van de vier meetgroepen heeft een eigen aan/uit-schakelaar en een eigen interval, zodat je batterijgegevens vaak
en sensorgegevens zelden kunt rapporteren. De intervallen lopen van 30 minuten tot 72 uur.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Air Quality Metrics Enabled | Rapporteer deeltjes- en CO₂-sensorgegevens | Uit |
| Air Quality Metrics Interval | Hoe vaak ze worden gerapporteerd | — |
| Broadcast Device Metrics | Stuur apparaatmetingen naar het mesh. Staat dit uit, dan gaan ze alleen naar verbonden apps. Alleen getoond bij firmware 2.7.13 en nieuwer | Uit |
| Device Metrics Interval | Hoe vaak batterij, uptime en kanaalbezetting worden gerapporteerd | — |
| Display Fahrenheit | Gebruik °F op het display van het apparaat. Dit geldt alleen voor het scherm van het knooppunt — de app volgt de landinstelling van je telefoon, zie [Eenheden & landinstelling](units-and-locale) | Uit |
| Environment Metrics Enabled | Rapporteer de aangesloten omgevingssensoren | Uit |
| Environment Metrics Interval | Hoe vaak ze worden gerapporteerd | — |
| Power Measurement Enabled | Rapporteer de spannings- en stroomwaarden per kanaal | Uit |
| Power Metrics Interval | Hoe vaak ze worden gerapporteerd | — |
| Power Screen | Toon vermogenswaarden ook op het display van het apparaat | Uit |
| Show air quality on device screen | Toon luchtkwaliteitswaarden ook op het display van het apparaat. Getoond voor firmware 2.7.18 en nieuwer | Uit |
| Show environment on device screen | Toon omgevingswaarden ook op het display van het apparaat | Uit |

Zie [Telemetrie & sensoren](telemetry-and-sensors) voor ondersteunde sensoren en configuratieaanbevelingen.

### Vooraf opgestelde berichten-module

Vooraf ingestelde berichten die vanaf de fysieke knoppen van het knooppunt bereikbaar zijn (voor knooppunten met draaiknoppen, toetsenborden of vergelijkbare invoerhardware). Definieer een lijst met snelberichten die verzonden kunnen worden zonder verbonden telefoon — ideaal voor gebruik in het veld.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Clockwise Rotary Event / Counterclockwise Rotary Event / Encoder Press Event | Welke toetsgebeurtenis elke encoderactie oplevert: **Geen**, **Omhoog**, **Omlaag**, **Links**, **Rechts**, **Selecteren**, **Terug** of **Annuleren** | Geen |
| Messages | Lijst met berichten, één per regel | Leeg |
| Pin A / Pin B / Press Pin | De drie pinnen waarop de draaiknop is aangesloten | 0 |
| Rotary Encoder | Gebruik een draaiknop als invoerapparaat | Uit |
| Send Bell | Stuur een belteken mee met het bericht, zodat de Externe meldingsmodule van een ontvangend knooppunt kan klinken | Uit |
| Up/Down/Select Input | Een apart, eenvoudiger invoerschema met omhoog-, omlaag- en selectieknoppen in plaats van een draaiknop | Uit |

Sommige borden met ingebouwde draaiknoppen of toetsen worden al met de invoerinstellingen ingevuld geleverd. Twee oudere velden,
**Canned message enabled** en **Allow input source**, verschijnen alleen voor een knooppunt met firmware ouder dan 2.7,
of zolang ze nog een waarde bevatten.

### Audiomodule

Codec2-audioondersteuning voor spraakcommunicatie met lage bandbreedte via het mesh. Dit is een **experimentele** functie die spraak codeert in zeer kleine datapakketten met de Codec2-codec. Ze heeft specifieke hardware nodig, een I2S-microfoon en luidspreker, en de spraakkwaliteit is laag.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Bitrate | Codec2-bitrate, van **450 bps** tot **3200 bps**. Lagere snelheden gebruiken minder bandbreedte en geven slechtere audio | Standaard |
| Codec2 Enabled | Zet de audiomodule aan | Uit |
| I2S Clock Pin | GPIO-pin voor de I2S-bitklok | 0 |
| I2S Data In Pin | GPIO-pin voor I2S-datainvoer | 0 |
| I2S Data Out Pin | GPIO-pin voor I2S-datauitvoer | 0 |
| I2S Word Select Pin | GPIO-pin voor I2S-woordselectie | 0 |
| PTT Pin | GPIO-pin voor de zendknop (push-to-talk). 0 gebruikt GPIO 39 | 0 |

### Externe hardwaremodule

GPIO-besturing via het mesh-netwerk. Maakt het mogelijk dat een extern knooppunt GPIO-pinnen op een ander knooppunt leest of schrijft — handig om relais te activeren, schakelaars uit te lezen, of externe hardware op afstand te bedienen.

> ⚠️ **Waarschuwing:** Als je **Allow undefined pin access** aanzet, krijgen externe knooppunten toegang tot alle GPIO-pinnen, wat de eigen hardware van het knooppunt kan verstoren. Zet dit alleen aan op speciale GPIO-knooppunten.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Allow undefined pin access | Sta toegang tot elke GPIO-pin toe (beveiligingsrisico) | Uit |
| Available pins | Tot 4 GPIO-pinnen die dit knooppunt beschikbaar stelt voor lezen/schrijven op afstand | Geen |
| Remote Hardware enabled | Zet GPIO-toegang op afstand aan | Uit |

### Buurinformatiemodule

Zendt informatie uit over rechtstreeks gehoorde buren, zodat de mesh-topologie in kaart kan worden gebracht. Elk ingeschakeld knooppunt deelt periodiek een lijst van de andere knooppunten die het kan horen, samen met hun signaalkwaliteit.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Neighbor Info Enabled | Zet het uitzenden van buren aan | Uit |
| Transmit over LoRa | Zend buurinformatie ook via LoRa uit, niet alleen via MQTT en de verbonden app. Niet beschikbaar op een kanaal met de standaardsleutel en -naam | Uit |
| Update Interval | Hoe vaak de buurlijst wordt uitgezonden, in seconden. Minimum 4 uur | 0 (firmwarestandaard) |

Zie [Lokale meshontdekking](discovery) voor hoe je buurgegevens gebruikt om de mesh-topologie te verkennen.

### Sfeerverlichtingmodule

Bedient de ingebouwde NeoPixel- of andere adresseerbare RGB-LED's op ondersteunde hardware. Kan worden gebruikt voor visuele statusindicatoren, meldingslampjes of decoratieve effecten.

Kies de kleur met de rij **Preset colors** van het kleurvak, of met de schuifregelaars **Rood**, **Groen** en **Blauw**.
**Geavanceerd** opent getalvelden voor dezelfde drie waarden.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Current | LED-stroom, 0 tot 31 | 10 |
| LED State | Zet de LED aan of uit | Uit |
| Red / Green / Blue | Afzonderlijke kleurkanaalwaarden, 0 tot 255 | Afgeleid van het knooppuntnummer |

### Detectiesensormodule

Maakt van je knooppunt een bewegings- of deursensor-alarmsysteem. Wanneer een GPIO-pin een verandering van toestand detecteert (beweging gedetecteerd, deur geopend), zendt het knooppunt een waarschuwingsbericht via het mesh uit.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Detection Sensor Enabled | Zet de detectiesensor aan. Hij moet ook aan staan voor knooppunten die zijn waarschuwingen ontvangen of zijn logboek in een grafiek tonen | Uit |
| GPIO Pin to monitor | GPIO-pin die met de sensor is verbonden. 0 schakelt de module uit | 0 |
| Minimum time between detection broadcasts | Minimale tijd tussen waarschuwingsuitzendingen | 0, wat de firmware als 1 uur behandelt (12 uur bij Router-rollen) |
| Name | Eigen naam voor deze sensor, gebruikt in de berichten | Leeg |
| Send Bell | Neem een belteken op in waarschuwingen | Uit |
| State Broadcast Interval | Hoe vaak de status van de sensor wordt verzonden, of er nu iets is gedetecteerd of niet. **Niet ingesteld** verzendt alleen bij detectie | Niet ingesteld |
| Trigger Type | Hoe de toestand van de pin wordt omgezet in een detectiegebeurtenis: **High**, **Low**, **Rising Edge**, **Falling Edge**, **Either Edge High** of **Either Edge Low** | High |
| Use Internal Pull-up | Schakel de interne pull-upweerstand van de pin in | Uit |

### Paxcounter-module

Mensentelling via Wi-Fi- en BLE-probe-requests. Telt apparaten in de buurt door passief te luisteren naar probe-requests die telefoons en laptops uitsturen wanneer ze naar netwerken zoeken. Alleen beschikbaar op ESP32-apparaten. Tellingen zijn benaderend, omdat één persoon meerdere apparaten kan bij zich hebben, dus de module is geschikt om voetgangersstromen bij wandelroutes of evenementenlocaties te schatten.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| BLE Threshold (dBm) | Dezelfde afkapwaarde voor BLE-advertenties | 0, wat de firmware als −80 dBm behandelt |
| PAX Counter Enabled | Zet mensentelling aan. Wi-Fi en Bluetooth moeten beide uit staan op het knooppunt, anders werkt het niet | Uit |
| Update Interval | Hoe vaak tellingen worden gerapporteerd | — |
| WiFi Threshold (dBm) | Negeer Wi-Fi-probes die zwakker zijn dan dit, zodat verre apparaten niet worden geteld | 0, wat de firmware als −80 dBm behandelt |

### Statusberichtmodule

Het statusbericht heeft geen modulescherm. Het wordt bewerkt samen met de rest van de identiteit van het knooppunt, op
[Instellingen — Radio & gebruiker](settings-radio-user#gebruikersprofiel).

### Mesh-baken-module

Zendt een uitnodiging voor je mesh uit, en ontvangt uitnodigingen van anderen. Het item verschijnt alleen op knooppunten
met firmware 2.8.0 of nieuwer. Zie [Lokale meshontdekking](discovery)
voor de volledige uitleg.

### TAK-module

Integratie van Team Awareness Kit voor interoperabiliteit met ATAK en WinTAK. Het item heet **TAK (ATAK)**. Twee dingen moeten
waar zijn voordat het in de modulelijst verschijnt: het knooppunt draait firmware 2.8.0 of nieuwer, en zijn **Apparaatrol**
onder **Instellingen → Apparaatconfiguratie → Apparaat** staat op **TAK** of **TAK Tracker**. Zie [TAK-integratie](tak)
voor gedetailleerde installatie en gebruik.

## Beheer

### Beheer op afstand

Beheer op afstand wijzigt de instellingen van een ander knooppunt via het mesh. Het doelknooppunt moet de publieke sleutel van je knooppunt als een van zijn **Admin Key**-items vermelden, ingesteld op zijn scherm **Instellingen → Beveiliging**.

1. Tik in de knooppuntlijst op het doelknooppunt om het detailscherm te openen.
2. Tik in de kaart **Beheer** op **Beheer op afstand**. De app legt eerst een sessie met het knooppunt, met *Externe sessie wordt opgezet…*, en opent daarna de **Instellingen**.
3. Pas de configuratie aan.
4. Tik op **Opslaan** of **Opslaan en herstarten**. De wijzigingen worden via het mesh verzonden.

### Apparaatacties

**Instellingen → Beheer** bevat eenmalige acties, elk achter een bevestigingsvenster dat de node noemt die het zal bereiken:

| Actie | Wat het doet |
|---|---|
| Set time | Stuurt de klok van je telefoon naar het knooppunt |
| Reboot | Herstart het knooppunt |
| Reboot into DFU mode | Herstart een nRF52-knooppunt in zijn bootloader, waar het offline blijft totdat nieuwe firmware is geflasht of het is gereset. Op bootloader 2.6.0 en nieuwer start het de geïnstalleerde firmware na 6 minuten zonder updateactiviteit. Alleen getoond voor nRF52-knooppunten |
| Shutdown | Schakelt het knooppunt uit |
| Factory reset | Zet elke instelling terug naar de fabrieksstandaard |
| NodeDB reset | Wist de knooppuntdatabase. Dit dialoogvenster heeft een schakelaar **Preserve Favorites?** |

> ⚠️ **Waarschuwing:** Een fabrieksreset wist alle instellingen, kanalen en sleutels, en kan niet ongedaan worden gemaakt. Gebruik vóór je reset **Configuratie exporteren** om de instellingen van het knooppunt op te slaan, en **Sleutels back-uppen** op het scherm Beveiliging om de sleutels op te slaan, zodat je ze daarna weer kunt terugzetten.

### Back-up & herstellen

**Instellingen → Back-up & herstellen** schrijft de volledige configuratie van het verbonden knooppunt naar een bestand met
**Configuratie exporteren**, en leest een opgeslagen bestand terug met **Configuratie importeren**.
Verkeersbeheerinstellingen worden geëxporteerd maar niet toegepast bij het importeren.
Exporteer vóór een fabrieksreset, of om de instelling van het ene knooppunt
naar het andere te kopiëren. Het gedeelte wordt alleen getoond voor je eigen knooppunt, niet via beheer op afstand.

Hetzelfde gedeelte maakt ook een back-up van de eigen gegevens van de app voor een knooppunt: de berichten en knooppunten
zoals ze in de app zijn opgeslagen, niet de instellingen van het knooppunt.

- **App-gegevens back-uppen** slaat die gegevens op in een bestand met de naam van het knooppunt en de datum. Ook de wandelingen met foto's, de onthouden plannerresultaten, de apparaatgeschiedenis, de opgeslagen propagatiegebieden, de geïmporteerde kaartlagen en de gesprekken en het geheugen van de assistent zitten erin. Herstellen voegt ze toe en wist de andere niet (de lijst met plannerresultaten en de geschiedenis van hetzelfde apparaat komen uit de back-up). Gedownloade kaarten, terrein, gebouwen en modellen blijven buiten de back-up.
- **App-gegevens herstellen** vervangt de berichten en knooppunten van de app voor dat knooppunt door een back-up, na een bevestiging.
  bevestiging. Het accepteert een onbeschadigde back-up van deze versie van de app of een oudere, maar niet
  van een versie met een nieuwere database.
  Het herstel werkt pas nadat je de app opnieuw hebt gestart en opnieuw verbinding hebt gemaakt met dat knooppunt.

Beide verbreken eerst de verbinding met het knooppunt, na een vraag, en werken op de gegevens van het knooppunt dat verbonden was.
Is er geen knooppunt verbonden, dan werken ze op het laatst verbonden knooppunt. Ze blijven uitgeschakeld,
met de regel *Maak eerst verbinding met een radio. Er zijn nog geen appgegevens om te back-uppen of te herstellen.*, totdat
de app gegevens voor een knooppunt heeft opgeslagen.

### Geavanceerd

**Instellingen → Geavanceerd** verzamelt de hulpmiddelen die lokale status lezen of herschrijven, en wordt ook alleen voor je eigen knooppunt getoond:
**Firmware-update** op OTA-hardware, **Knooppuntdatabase opschonen**,
**TAK-server**, **Lokale meshontdekking** en het **Foutopsporingspaneel**.

#### Knooppuntdatabase opschonen

Verwijdert knooppunten uit je knooppuntdatabase — uit de kopie van de app *en* uit die van het knooppunt zelf, dus dit is
geen opschoning die alleen het scherm betreft. De twee filters werken samen in plaats van los van elkaar; het scherm noemt
dit *Selections are additive*.

- **Knooppunten opschonen die langer dan N dagen niet zijn gezien** — geldt altijd. De schuifregelaar loopt van 7 dagen tot
  365 en begint op 30; met **Alleen onbekende knooppunten opschonen** aan, daalt de ondergrens naar 0.
- **Alleen onbekende knooppunten opschonen** — beperkt dezelfde opschoning tot knooppunten die nooit hun gebruikersinformatie
  hebben verzonden. De leeftijdsgrens geldt daarbovenop.

Het scherm toont de knooppunten die voor verwijdering in de wachtrij staan terwijl je de filters verplaatst. **Nu opschonen**
voert de verwijdering uit, na nog een bevestiging, en dat kan niet ongedaan worden gemaakt. Favoriete knooppunten, genegeerde
knooppunten en knooppunten met een publieke sleutel die in de afgelopen zeven dagen is gehoord, worden nooit verwijderd, wat de
filters ook zeggen — daarom kan de wachtrijlijst korter zijn dan je verwacht.

#### Foutopsporingspaneel

Opent de tabbladen **Pakketten** en **App-logboeken** om diagnostische uitvoer te bekijken, te filteren en te exporteren. Zie [Foutopsporingslogboeken](debug-logs) voor de volledige uitleg.

### App-instellingen

Het gedeelte **App** van het scherm **Instellingen** configureert de app in plaats van het knooppunt, en verschijnt alleen wanneer je eigen knooppunt is geselecteerd.
Het bevat, in volgorde:

- **Analyse en crashrapportage toestaan.** — kies voor of tegen diagnostiek. Alleen Google Play-versie.
- **Telefoonlocatie aan het mesh geven** — deel de positie van deze telefoon wanneer het knooppunt geen GPS-fix heeft.
  Dit vereist precieze locatie: staat alleen de geschatte locatie toe, dan vraagt het inschakelen om precieze locatie.
  Terwijl de telefoon stilligt, rust zijn GPS: na drie fixes achter elkaar in hetzelfde gebied, op de nauwkeurigheid waarmee je knooppunt zijn positie deelt, vraagt de app niet meer om locatie tot de telefoon beweegt, en blijft het knooppunt de laatste positie uitzenden. De GPS blijft aan wanneer geen enkel kanaal een positie deelt, op volledige nauwkeurigheid, bij de rol Lost and Found, of op een telefoon zonder bewegingssensor.
- **Compacte codering voor Cyrillisch** — hoe op elkaar lijkende tekens in namen worden behandeld.
- **Taal**, **Thema** en **Eenheden**. Naast licht, donker en dynamisch heeft **Thema** twee **zwart-wit**-thema's
  (licht: witte achtergrond en donkere tekst, donker: zwarte achtergrond en lichte tekst). Daarin is het hele binnenste van de app in grijstinten, inclusief signaal, grafieken, knooppuntkleuren en de kaart. Dialoogvensters en menu's kunnen nog enkele kleuren tonen. **Eenheden** is metrisch, imperiaal, of volgt het systeem, en is het item waarnaar [Eenheden & landinstelling](units-and-locale) verwijst.
- **Volledige tijdstempels van berichten tonen**.
- **Device DB cache limit** (Limiet voor de cache van de apparaat-DB), die instelt hoeveel databases van radio's op dit apparaat blijven. Boven de limiet wordt de database van de minst recent gebruikte radio verwijderd, inclusief berichten.
- **Export rangetest packets** (Bereiktest-pakketten exporteren), **Export all packets** (Alle pakketten exporteren) en **Export node database** (Nodedatabase exporteren). De twee pakketbestanden eindigen met de kolommen **link**, **connected** en **replay**: hoe de radio verbonden was, wanneer die verbinding begon, en of de radio het pakket hoorde voordat de app verbond. Ze zijn leeg bij rijen die door een versie vóór 2.8.7 zijn gelogd.
- **Knooppuntweergave** — hoeveel detail elke rij van de knooppuntlijst toont.
- **Wi-Fi-instelling voor mPWRD-OS** — zie [Verbindingen](connections).
- **Berichtenfilter** — verbergt binnenkomende berichten die woorden bevatten die je opgeeft.
  Zonder ingestelde woorden doet het niets.
- **Systeem-AI** — verschijnt alleen waar app-functies beschikbaar zijn; zie
  [App-functies](app-functions).

Een gedeelte **Machtigingen** staat boven **App**, zodat een gebruiker
die tijdens de introductie een machtiging oversloeg, daar alsnog bij kan.
**Informatie** staat eronder, met **Introductie tonen**, **App-meldingen**, **Systeeminstellingen**, **Over**, de appversie en **Chirpy Hop**,
het hardloopspel. **Help & documentatie** sluit het scherm af.

### Over

**Instellingen → Over** toont de eigen identiteit van de app in plaats van die van het knooppunt, in drie gedeelten:

- **Wat is MT_SW?** — een korte beschrijving van het project.
- **Apps** — opent met **Hardware nodig?**, een roulerende carrousel van populaire apparaten die doorlinkt
  naar waar je er een kunt kopen.
  Ook staan hier de GitHub-repository, de lopende appversie en **Dankbetuigingen** (zie het volgende gedeelte).
- **Projectinformatie** — links naar de website, naar deze documentatie, en naar de GNU GPL v3-licentie
  waaronder de app wordt uitgebracht.

De voettekst vermeldt het auteursrecht en dat de app vrije software is zonder garantie,
die je onder dezelfde licentie mag verspreiden.

### Dankbetuigingen

Bereikbaar vanuit **Over**; dit toont elke open-sourcebibliotheek die de app bevat, met de licentie,
gegenereerd tijdens het bouwen door AboutLibraries.

### Problemen oplossen bij beheer op afstand

- **"Kan knooppunt niet bereiken — probeer opnieuw of kom dichterbij."** Het doel is misschien buiten bereik of offline, of het vermeldt de publieke sleutel van je knooppunt niet als beheerderssleutel. Controleer de **Admin Key**-items op het doelknooppunt.
- **"Maak verbinding met een radio om externe knooppunten te beheren."** Je eigen knooppunt is niet verbonden. Verbind het opnieuw vanaf het scherm [Verbindingen](connections).
- **Wijzigingen worden niet toegepast** — sommige instellingen vereisen een herstart om effect te hebben. Probeer de actie Opnieuw opstarten na het opslaan.

## Gerelateerde onderwerpen

- [Instellingen — Radio & gebruiker](settings-radio-user) — kerninstellingen van het knooppunt en het gebruikersprofiel
- [Referentie modulconfiguratie](https://meshtastic.org/docs/configuration/module) — gedetailleerde moduledocumentatie op meshtastic.org
- [FAQ](https://meshtastic.org/docs/faq/) — veelgestelde vragen op meshtastic.org
