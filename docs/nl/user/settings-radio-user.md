---
title: Instellingen — Radio & gebruiker
parent: Gebruikershandleiding
nav_order: 7
last_updated: 2026-12-18
description: Configureer de hardware van je node, LoRa-presets, gebruikersprofiel, positiedeling, stroombeheer en beveiliging.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Instellingen — Radio & gebruiker

Configureer de gebruikersidentiteit van je node, regio en LoRa-parameters, positie- en stroomgedrag, netwerk- en Bluetooth-verbinding en beveiligingsinstellingen.

## Hoe deze schermen werken

Alles hier staat op het scherm **Instellingen**. **Gebruiker**, **LoRa**, **Kanalen** en **Beveiliging** staan daar direct
onder **Configuratie**. **Apparaat**, **Positie**, **Stroom**, **Netwerk**,
**Weergave** en **Bluetooth** staan één niveau dieper, onder **Instellingen → Apparaatconfiguratie**.
**Netwerk** verschijnt alleen op nodes met Wi-Fi of Ethernet, en **Bluetooth** alleen op nodes met Bluetooth.

Het veld **Instellingen zoeken** bovenaan het scherm **Instellingen** vindt een instelling op naam, op beschrijving,
of op een verwante term zoals *ttl* voor **Hop Limit**. Als je een resultaat kiest,
opent het scherm dat de instelling bevat, scrolt ernaartoe en markeert die even. Terwijl je
een node op afstand beheert, laten de resultaten de eigen app-instellingen van deze telefoon weg.

Zonder verbonden node openen de schermen nog wel, en tonen ze de instellingen die
het laatst van je eigen node zijn gelezen, onder de regel *Verbind met een radio
om deze instellingen te wijzigen.* De bedieningselementen blijven uitgeschakeld totdat een node verbinding maakt.

Instellingen gebruiken standaard voorkeursbedieningen: keuzelijsten, schakelaars en schuifregelaars:

| Bedieningselement | Schermafbeelding |
|---------|------------|
| Keuzelijst | ![Een keuzelijstinstelling, uitgeklapt om de lijst met opties te tonen](../../assets/screenshots/settings_dropdown.png) |
| Schakelaar | ![Een schakelaarinstelling in de aan-stand](../../assets/screenshots/settings_switch.png) |
| Schuifregelaar | ![Een schuifregelaarinstelling met de huidige numerieke waarde](../../assets/screenshots/settings_slider.png) |

## Gebruikersinstellingen

### Gebruikersprofiel

Op **Instellingen → Gebruiker**. Het scherm toont ook de alleen-lezen **Node-ID** en **Hardwaremodel**.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Vergunde amateurradio (Ham) | Zet aan als je een amateurradiovergunning hebt. Aanzetten gaat via een bevestigingsvenster, omdat de vergunde modus de versleutelingssleutels van het kanaal verwijdert en al het verkeer als platte tekst verstuurt. Op firmware die pakketten ondertekent, vermeldt de samenvatting dat een ondertekende NodeInfo je roepnaam koppelt aan je nodesleutel zonder te bewijzen dat je de vergunning hebt, en dat ondertekening wijzigingen opmerkt maar het verkeer niet privé maakt en herhaling niet tegenhoudt. Op je eigen node wordt **Lange naam** daarna hernoemd naar **Roepnaam** (maximaal 7 tekens), en verschijnt een apart, optioneel veld **Lange naam** dat achter de roepnaam wordt geplaatst. Via beheer op afstand blijft het veld **Lange naam** heten | Uit |
| Lange naam | De naam die je node uitzendt. Tot 24 bytes op firmware 2.8 of nieuwer, en 39 op oudere firmware. Om een andere node alleen op dit apparaat te hernoemen, zie [Weergavenamen](nodes#weergavenamen) | Ingesteld door de firmware |
| Korte naam | Tot vier tekens | Ingesteld door de firmware |
| Statusbericht | Een korte, openbare vrije-tekst-status die andere nodes naast je node tonen, tot 80 bytes, wissen met de **✕** in het veld. De node zendt hem naar het mesh zodra je hem wijzigt en daarna elke 12 uur opnieuw. Vereist firmware 2.7.20 of nieuwer; op oudere firmware ontbreekt hij | Leeg |
| Niet-bereikbaar | Markeert de node als niet-gemonitord of infrastructuur, een node waarnaar niemand een bericht hoort te sturen. Deze app toont dat met een icoon in de nodelijst. Om dit te wijzigen is firmware 2.6.9 of nieuwer nodig | Uit |

### Wijzigingen toepassen

De voettekst verschijnt zodra je iets wijzigt. **Annuleren** gooit de wijziging weg, en de andere knop schrijft haar naar de node: die leest **Opslaan en herstarten** op de schermen die de firmware met een herstart toepast — Positie, Netwerk, Bluetooth, Beveiliging en de meeste modulschermen — en **Opslaan** overal anders.

Het statusbericht wordt met dezelfde **Opslaan** opgeslagen, maar het herstart de node nooit — en
net als de rest van dit scherm kan het worden bewerkt op een node op
afstand die je beheert. Voor je eigen node is er een snelkoppeling zolang die
verbonden is: houd je node in de [nodelijst](nodes.md) ingedrukt en kies **Status bijwerken**. Oudere firmware
en een niet-verbonden node hebben geen snelkoppeling — het veld zelf blijft de weg ernaartoe.

## Apparaatconfiguratie

Op **Instellingen → Apparaatconfiguratie → Apparaat**. Deze instellingen bepalen de rol van de node in het mesh en het lokale hardwaregedrag.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Knop-GPIO / Zoemer-GPIO | Geavanceerd: aan welke pinnen de gebruikersknop en de PWM-zoemer zijn aangesloten | 0 (standaard van het bord) |
| Apparaatrol | Gedrag van de node: **Client**, **Client gedempt**, **Client verborgen**, **Client-basis**, **Router**, **Router laat**, **Tracker**, **Sensor**, **TAK**, **TAK-tracker**, of **Verloren en gevonden**. De beschrijving van de gekozen rol staat onder het veld. Als je **Router** of **Router laat** kiest, opent een venster waarin je bevestigt dat je de richtlijnen voor de apparaatrol hebt gelezen, voordat **Accepteren** beschikbaar wordt | Client |
| LED-hartslag uitschakelen | Bestuurt de knipperende statusLED. Ondanks het label staat de schakelaar aan terwijl de LED knippert | Aan (LED knippert) |
| Dubbeltik als knop | Behandel een dubbele tik op een ondersteunde versnellingsmeter als een knopdruk | Uit |
| Interval nodeinformatie uitzenden | Hoe vaak de node zichzelf opnieuw aankondigt. Een keuzelijst met vaste intervallen: **Niet ingesteld**, daarna 3 tot 72 uur | 3 uur |
| Herzendmodus | Welke pakketten de node doorstuurt: **Alles**, **Alles zonder decoderen**, **Alleen lokaal**, **Alleen bekende**, **Geen**, of **Alleen core-portnummers**. De beschrijving van de gekozen modus staat onder het veld. **Geen** is niet toegestaan bij de Router-rollen | Alles |
| Tijdzone | POSIX-tijdzonetekenreeks voor datums op het scherm van de node en in zijn logboek. **Tijdzone van dit apparaat gebruiken** vult hem in vanaf de telefoon of computer waarop de app draait, en de **✕** wist hem | Leeg |
| Drievoudige klik voor ad-hocpositie | Stuur een positie op het primaire kanaal als er driemaal op de gebruikersknop wordt geklikt | Aan |

## LoRa-configuratie

Op **Instellingen → LoRa**. Deze instellingen bepalen waar en hoe de node zendt. Regio, preset en de handmatige modeminstellingen staan op de kaart **Opties**. De rest staat onder **Geavanceerd**.

> ⚠️ **Belangrijk:** Werken zonder de juiste regio kan in strijd zijn met lokale radioregels. Zie de [handleiding voor de regioconfiguratie](https://meshtastic.org/docs/getting-started/initial-config) op meshtastic.org voor details.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Bandbreedte (kHz) | Alleen handmatige modus: de kanaalbandbreedte in kHz, direct ingetypt. In de 2,4 GHz-regio biedt de app in plaats daarvan een lijst met de bandbreedtes die je node ondersteunt, met bovenaan **Standaard (812,5 kHz)**. Een opgeslagen waarde die niet op die lijst staat, wordt als *Niet ondersteund* getoond en blokkeert opslaan totdat je een ondersteunde kiest | Uit preset |
| Coderingssnelheid | Alleen handmatige modus: 5 tot 8, de noemer van 4/n. Meer redundantie kost zendtijd | Uit preset |
| Coderingssnelheid overschrijven | Alleen presetmodus, firmware 2.7.18 of nieuwer: verhoogt de coderingssnelheid van de preset voor meer foutcorrectie, terwijl bandbreedte en spreidingsfactor gelijk blijven. Alleen snelheden boven die van de preset zelf worden aangeboden, en een preset die al op 4/8 staat heeft er geen. Nodes op dezelfde preset horen elkaar nog steeds, maar elk pakket duurt langer in de lucht en neemt meer van de duty cycle in beslag. Overschakelen naar een preset die de overschrijving al haalt, zet haar terug naar de standaard van de preset | Standaard van de preset |
| Frequentie overschrijven | Overschrijft de berekende werkfrequentie volledig, in MHz. Het verschuift de berekende waarde niet. Zolang het 0 is, toont het veld de berekende frequentie met **Auto** ernaast | 0 (berekende waarde gebruiken) |
| Frequentiekanaal | Welk kanaal binnen de band van de regio te gebruiken. Bij 0 kiest de regio het kanaal, meestal op basis van de naam van het primaire kanaal, en het veld toont dat kanaal met **Auto** ernaast | 0 (automatisch) |
| Hop Limit | Hoe vaak een bericht mag worden herhaald voordat het niet meer wordt doorgestuurd, 0 tot 7 | 3 |
| MQTT negeren | Laat pakketten vallen die via MQTT zijn binnengekomen in plaats van via de lucht. De firmware zet dit voor je aan zodra je een regio kiest met een duty-cycle-limiet — de EU-banden, Thailand en Oekraïne 433 | Uit, totdat je een regio met duty-cycle-limiet instelt |
| OK voor MQTT | Sta toe dat je pakketten door gateways naar MQTT worden doorgestuurd | Uit |
| Duty cycle overschrijven | Negeert de duty-cycle-limiet van de regio. In de meeste regio's is dit illegaal; zet het alleen aan waar je vergunning dat toestaat | Uit |
| Ventilator van de PA uitgeschakeld | Zet de ventilator van de vermogensversterker uit. Alleen getoond op hardware die er een heeft | Uit |
| Presets | Afweging tussen snelheid en bereik, op volledige naam, zoals **Lang bereik - Snel**. Zie [Modem-presets](#modem-presets) | Long Fast. Wanneer een node met firmware 2.8 of nieuwer voor het eerst op de regio Verenigde Staten wordt ingesteld, kiest de app Long Turbo |
| Regio | Wettelijke regio voor de frequentiebanden. Je moet dit instellen voordat je zendt. Op firmware 2.8 of nieuwer maakt de eerst ingestelde regio ook de identiteitssleutel van de node aan en geeft haar een nieuw nodenummer | Niet ingesteld (moet worden ingesteld) |
| RX-versterking verhogen | Extra ontvangstversterking op SX126x-radio's; kost een beetje stroom | Aan |
| Spreidingsfactor | Alleen handmatige modus: 5 tot 12. Hoger spreidt verder maar is trager. Op SX127x (RF95)-radio's accepteert de firmware 5 of 6 niet en gebruikt zij 11 | Uit preset |
| Zenden ingeschakeld | Als je dit uitzet, wordt de node alleen-ontvangst | Aan |
| Zendvermogen | In dBm. 0 gebruikt het hoogste vermogen dat in de regio is toegestaan, wat voor de meeste nodes past | 0 (maximum van de regio) |
| Transparante modus | Maakt de node een ruwe LoRa-modem voor een ander programma, zoals meshtasticd. De app vraagt om bevestiging voordat je hem aanzet, omdat berichten, posities, nodeupdates en beheer op afstand vanuit de app stoppen zolang hij aan staat. Je kunt hem alleen wijzigen op de node waarmee je verbonden bent; een node op afstand waarop hij aan staat, toont hem alleen-lezen, omdat beheer op afstand een node in transparante modus niet bereikt. Firmware die hem niet ondersteunt, negeert de instelling, en het opslaan meldt dat. Zie [Transparante modus](connections#transparante-modus) | Uit |
| Preset gebruiken | Zet dit uit om **Spreidingsfactor**, **Coderingssnelheid** en **Bandbreedte** met de hand in te stellen in plaats van ze uit de modem-preset te halen | Aan |

De lijst met presets wordt ook gefilterd op wat je regio wettelijk toestaat, zodat een preset die in de ene
regio mag, niet in een andere verschijnt. Als je van regio wisselt, kan je huidige preset daardoor illegaal worden —
de app herstelt dat voor je door naar de eigen standaard van de regio over te schakelen, in plaats
van een onbruikbare instelling te laten staan. De regiolijst zelf wordt gefilterd op wat je firmware ondersteunt, dus de regio's
die in 2.8 zijn toegevoegd, verschijnen alleen op 2.8 of nieuwer, naast de regio die de node al heeft ingesteld.

Sommige regio's zijn toewijzingen voor amateurradio waarvan alleen vergunde operators de presets mogen gebruiken. Op firmware 2.8 of nieuwer kent de app die regio's en grijst zij de hele lijst **Presets** uit totdat **Vergunde amateurradio (Ham)** is aangezet voor de node die je configureert; de tekst onder het veld zegt dat zolang het is uitgegrijsd.

### Modem-presets

De presets Lite, Narrow, Medium Turbo en Tiny hebben firmware 2.8 of nieuwer nodig — de app verbergt ze op oudere nodes.

Deze tabel gebruikt de korte namen. De keuzelijst **Presets** schrijft elke naam voluit uit, zoals **Lang bereik - Snel**, **Kort bereik - Turbo** en **Lite - Langzaam**.

De waarden van **SNR-limiet** zijn met opzet negatief. LoRa kan signalen decoderen die *onder* de ruisvloer liggen, dus een limiet die negatiever is, betekent dat de preset een zwakker, ruisiger signaal verdraagt (meer bereik). Zie [Hoe de signaalmeter werkt](signal-meter) voor de volledige uitleg.

| Preset | Bereik | Snelheid | SNR-limiet | Het best voor |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Dicht stedelijk met zicht op de lijn; dataintensieve toepassingen |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Stedelijke buurten; gebouwen binnen een paar blokken |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Voorstedelijk kort bereik; gemiddelde bebouwingsdichtheid |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Voorsteden; gemiddelde bebouwingsdichtheid |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Voorstad/platteland; gemiddeld bereik met lagere snelheid |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | Vergelijkbaar bereik als Long Fast, maar met 500 kHz bandbreedte; hogere doorvoer |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Algemeen gebruik (standaard)** — een goede balans van bereik en snelheid |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Platteland met enig reliëf; af en toe gebruik |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | EU 866 MHz SRD-band (125 kHz BW); vergelijkbaar met Medium Fast |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | EU 866 MHz SRD-band (125 kHz BW); vergelijkbaar met Long Fast |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | EU 868 MHz-band (62,5 kHz BW); voorkomt storing door andere apparaten |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | EU 868 MHz-band (62,5 kHz BW); vergelijkbaar met Long Fast |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Zoals Medium Fast maar met 500 kHz bandbreedte; niet in elke regio toegestaan. Vereist firmware 2.8 of nieuwer |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | Amateurbanden die de bezette bandbreedte beperken; deze presets gebruiken 15,6 kHz. Vereist firmware 2.8 of nieuwer, een SX126x- of SX127x-radio en een TCXO van ±5 ppm of beter |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | Dezelfde bandbeperkingen als Tiny Fast, groter bereik. Dezelfde eisen voor firmware, node en TCXO |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Verouderd. Nog steeds te kiezen, maar kan in een toekomstige firmwareversie worden verwijderd |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Verouderd. Firmware 2.6.5 en nieuwer ondersteunen hem niet meer |

#### Een modem-preset kiezen

De modem-preset bepaalt de basisafweging tussen **bereik** en **datasnelheid**:

- **Langzamere presets** gebruiken meer spreiding, waardoor signalen bij zwakkere signaalniveaus te decoderen zijn (lagere SNR-limiet). Dat betekent groter bereik, maar minder bytes per seconde.
- **Snellere presets** stoppen meer data in elke verzending, maar hebben een sterker signaal nodig om te decoderen.

**Praktische richtlijnen:**

- **Stedelijk mesh (veel nodes, korte afstanden):** Gebruik **Long Fast** (standaard) of **Short Fast**. Een hogere snelheid betekent minder drukte op de zendtijd wanneer veel nodes het kanaal delen.
- **Platteland/schaars mesh (weinig nodes, grote afstanden):** Gebruik **Long Moderate**. Bereik weegt zwaarder dan snelheid wanneer nodes ver uit elkaar staan.
- **Naleving van de regels voor EU 866/868 MHz:** Gebruik **Lite Fast**, **Lite Slow**, **Narrow Fast** of **Narrow Slow** — die zijn geoptimaliseerd voor de EU SRD/868 MHz-banden met smallere bandbreedtes.
- **Vaste infrastructuurverbindingen:** Gebruik **Short Turbo** of **Long Turbo** voor speciale punt-naar-puntverbindingen met goede antennes en zicht op de lijn.
- **Gemengde omgevingen:** Blijf bij **Long Fast** — dat is de standaard van de gemeenschap en zorgt voor compatibiliteit met anderen in je omgeving.

Alle nodes op hetzelfde kanaal moeten dezelfde modem-preset gebruiken. Nodes met niet-passende presets kunnen niet met elkaar communiceren, zelfs niet als ze dezelfde frequentie en versleutelingssleutel delen.

De bereikschattingen in de tabel [Modem-presets](#modem-presets) gaan uit van vlak terrein en bescheiden antennes. Een hoger punt (heuvel, dak) vergroot het effectieve bereik sterk. Een goed geplaatste Router met Long Fast kan vaak beter presteren dan een node op grondniveau met Long Slow.

## Weergaveconfiguratie

Op **Instellingen → Apparaatconfiguratie → Weergave**. Deze bepalen het **eigen scherm van de node**, niet dat van de app.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| 12-uursklok | Toon de klok van de node als 12-uurs in plaats van 24-uurs | Uit |
| Altijd naar het noorden wijzen | Alleen getoond voor een node met firmware ouder dan 2.7.1, of zolang de instelling nog aan staat. Firmware 2.7.1 en nieuwer negeert hem: de stijl van het kompas kies je op de node zelf, in het menu **Kompas** | Uit |
| Vette koptekst | Teken de koptekst van het scherm vet | Uit |
| Carrouselinterval | Hoe vaak de node zelfstandig naar het volgende scherm gaat: **Niet ingesteld** (nooit), of 15 seconden tot 15 minuten | Niet ingesteld |
| Oriëntatie van het kompas | Draaiing van de kompasroos: **0°**, **90°**, **180°** of **270°**, elk met een **Omgekeerd**-variant | 0° |
| Weergavemodus | Schermindeling: **Standaardindeling 128x64-scherm**, **Geoptimaliseerd voor 2-kleurendisplays**, **Omgekeerde bovenbalk voor 2-kleurendisplays**, of **TFT-displays in volle kleur** | Standaard, of kleur op nodes met een kleurenscherm |
| Weergave-eenheden | **Metrisch** of **Imperiaal** op het scherm van de node | Metrisch |
| Scherm omdraaien | Draai het display voor een omgekeerde montage | Uit |
| Lange nodenamen | Toon volledige nodenamen op het scherm van de node in plaats van korte namen. Getoond voor firmware 2.7.13 en later | Uit |
| Berichtbelletjes | Teken berichten op het scherm van de node als belletjes. Getoond voor firmware 2.7.19 en later | Aan voor een kleurenscherm van 200 pixels of groter, anders Uit |
| OLED-type | Overschrijft de automatische OLED-herkenning: **Automatisch detecteren**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** of **SH1107 gedraaid** | Automatisch detecteren |
| Scherm aan voor | Hoe lang het display verlicht blijft na een knopdruk of een ontvangen bericht: 15 seconden tot 1 uur, of **Altijd aan** | 10 minuten |
| Scherm wekken bij tik of beweging | Verlicht het scherm wanneer de node wordt aangetikt of verplaatst. Vereist een versnellingsmeter | Uit |

## Positieconfiguratie

Op **Instellingen → Apparaatconfiguratie → Positie**. Deze instellingen bepalen waar de positie van de node vandaan komt en hoe vaak die wordt gedeeld.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Uitzendinterval | De langste tijd dat de node zonder positie-uitzending blijft: **Niet ingesteld**, of 1 minuut tot 72 uur | 1 uur |
| Vaste positie | Zend een handmatig ingevoerde **Breedtegraad**, **Lengtegraad** en **Hoogte** uit in plaats van een live GPS-fix. **Vullen met de locatie van dit apparaat** vult ze in vanaf de telefoon of browser waarop de app draait. Op Android vraagt de app, als ze geen toegang tot de precieze locatie heeft, er eerst om, en u kiest precies of bij benadering. De knop die de vaste positie uit uw locatie overneemt, werkt nu ook op de computer. | Uit |
| GPS-inschakel-GPIO / GPS-ontvang-GPIO / GPS-zend-GPIO | Geavanceerd: de pinnen waarop een extra GPS-module is aangesloten. Verborgen op borden waarvan de fabrikant de GPS al heeft bedraad, tenzij een pin al een waarde heeft | 0 |
| GPS-modus | **Ingeschakeld**, **Uitgeschakeld** of **Niet aanwezig**. Verborgen zolang **Vaste positie** aan staat | Hangt af van de hardware |
| Minimale afstand | In meters. Met **Slimme positie** aan: hoe ver je moet bewegen voordat een uitzending overweging krijgt | 100 m |
| Minimaal interval | Met **Slimme positie** aan: de kortste tijd tussen uitzendingen zodra de afstand is bereikt | 5 minuten |
| Positievlaggen | Een groep vinkvakjes die kiezen welke velden met een positie meereizen, zoals hoogte, het referentiepunt en de precisie, zichtbare satellieten en het tijdstempel | **Hoogte**, **Hoogte is gemiddeld zeeniveau**, **Voertuigsnelheid**, **Voertuigrichting**, **DOP**, **Aantal satellieten** |
| Slimme positie | Zend uit op basis van beweging in plaats van puur op de klok | Aan |
| Updateinterval | Hoe vaak de node zijn GPS om een fix vraagt. Verborgen zolang **Vaste positie** aan staat | 2 minuten |

## Stroomconfiguratie

Op **Instellingen → Apparaatconfiguratie → Stroom**. Deze instellingen ruilen batterijduur tegen beschikbaarheid.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| ADC-vermenigvuldigeroverschrijving | Zet een handmatige correctie voor de batterijspanningsmetingen aan | Uit |
| ADC-overschrijving | De correctiefactor zelf, alleen getoond zolang de overschrijving aan staat | — |
| Batterij INA_2XX I2C-adres | Adres van een externe INA-serie stroomsensor, als die is aangesloten | 0 |
| Minimale wektijd | De kortste tijd dat de node wakker blijft zodra hij is gewekt | 10 seconden |
| Energiebesparing | Slaap zoveel mogelijk. Bij de rollen Tracker en Sensor omvat dit ook de LoRa-radio. Niet bedoeld voor een node die je met de app gebruikt, of een node zonder gebruikersknop | Uit |
| Uitschakelen bij stroomuitval | Hoe lang na het verwijderen van de externe voeding de node uitgaat. **Niet ingesteld** schakelt het uit, en waarden onder 30 seconden worden naar 30 opgehoogd | Niet ingesteld |
| Duur van diepe slaap | Hoe lang de diepste slaapstand duurt | — |
| Wachttijd voor Bluetooth | Hoe lang te wachten op een telefoon die verbinding maakt voordat hij gaat slapen | 1 minuut |

## Netwerkconfiguratie

Op **Instellingen → Apparaatconfiguratie → Netwerk**, op nodes met Wi-Fi of Ethernet. Wanneer de node
op een netwerk is aangesloten, toont een kaart **Huidige verbindingen:** bovenaan zijn **Wi-Fi-IP:** of **Ethernet-IP:**.

> ⚠️ **Waarschuwing:** Als je **Wi-Fi ingeschakeld** of **Ethernet ingeschakeld** aanzet, wordt de Bluetooth-verbinding tussen je telefoon en de node verbroken. Verbind daarna opnieuw via het netwerk vanaf het scherm [Verbindingen](connections), of zet Wi-Fi weer uit op het eigen scherm van de node of via USB. Het opslaan van dit scherm herstart de node ook altijd.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Adresmodus | **DHCP**, of **Statisch** met de vier adresvelden die volgen | DHCP |
| Ethernet ingeschakeld | Gebruik een bedrade verbinding. Alleen getoond op hardware die Ethernet heeft | Uit |
| IP / gateway / subnet / DNS | Het statische adres, alleen getoond wanneer **Adresmodus** op **Statisch** staat | — |
| NTP-server | Server voor tijdsynchronisatie | `meshtastic.pool.ntp.org` |
| Wachtwoord | Netwerkwachtwoord. Verschijnt pas zodra **Wi-Fi ingeschakeld** aan staat | — |
| Rsyslog-server | Server voor logging op afstand | — |
| SSID | Netwerknaam waarmee je verbindt. Verschijnt pas zodra **Wi-Fi ingeschakeld** aan staat. **Kies een Wi-Fi-netwerk uit de lijst** toont de 2,4 GHz-netwerken rond de telefoon of computer (het huidige netwerk staat bovenaan, een hangslotje markeert netwerken met een wachtwoord). Nadat je een netwerk met wachtwoord hebt gekozen, vraagt een apart venster om het wachtwoord, en na **Verbinden** krijgt de radio het netwerk en het wachtwoord meteen en sluit zich aan (net als **Verzenden**); een netwerk zonder wachtwoord verbindt meteen. De app leest nooit de opgeslagen wachtwoorden van de telefoon. **Scan Wi-Fi-QR-code** vult dit veld en **Wachtwoord** in vanaf een standaard Wi-Fi-QR-code; op Android vullen ze op dezelfde manier wanneer je de telefoon tegen een Wi-Fi-NFC-tag houdt terwijl dit scherm open is, en de app biedt aan de systeeminstellingen te openen als NFC uit staat | — |
| UDP-uitzending | Deel meshverkeer met andere nodes via het lokale netwerk | Uit |
| Wi-Fi ingeschakeld | Verbind de node met Wi-Fi | Uit |

![Netwerkconfiguratie met een ingevoerd statisch IPv4-adres](../../assets/screenshots/settings_ipv4_field.png)

## Bluetooth-configuratie

Op **Instellingen → Apparaatconfiguratie → Bluetooth**, op nodes met Bluetooth.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Bluetooth ingeschakeld | Zet de Bluetooth van de node aan of uit | Aan, behalve op sommige nodes met een kleurenscherm |
| Vaste pincode | PIN-code voor koppelen, gebruikt met **Vaste PIN**. Moet zes cijfers zijn van 100000 tot 999999, dus een voorloopnul is niet toegestaan. Het veld wordt rood en **Opslaan** blijft uitgeschakeld wanneer je de PIN hebt bewerkt tot een ongeldige waarde, of wanneer **Koppelmodus** op **Vaste PIN** staat en de PIN ongeldig is | 123456 |
| Koppelmodus | **Willekeurige PIN**, **Vaste PIN**, of **Geen PIN (gewoon koppelen)** | **Willekeurige PIN** op nodes met een scherm, **Vaste PIN** op nodes zonder scherm |

## Beveiligingsconfiguratie

Op **Instellingen → Beveiliging**. Het scherm is in kaarten gegroepeerd: **Echtheid van pakketten**, **Sleutel voor directe berichten** (het sleutelpaar van je node), **Beheersleutels**, **Logboeken** en **Beheer**.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Beheersleutel | Publieke sleutels die deze node op afstand mogen beheren, tot drie | Geen |
| Back-upsleutels | Sla een versleutelde back-up van de sleutels van de node op deze telefoon op. Alleen voor je eigen node, en niet in de desktop-app | — |
| Foutopsporingslogboeken | Zend live foutopsporingslogboeken uit via de seriële poort, en bekijk en exporteer logboeken van de node met de positie verborgen via Bluetooth | Uit |
| Sleutelback-up verwijderen | Verwijder de opgeslagen sleutelback-up van deze telefoon | — |
| Beheerd apparaat | Vergrendelt de hele lijst Configuratie, niet alleen de kanalen — elke instelling op de node wordt alleen-lezen en alleen een beheerder kan iets wijzigen. Alleen te kiezen zodra een **Beheersleutel** een sleutel van 32 bytes bevat, en opslaan zonder overgebleven beheersleutel van 32 bytes zet hem uit. De app controleert alleen de lengte, dus controleer of een beheerapparaat de bijbehorende privésleutel heeft voordat je dit aanzet. Als alle beheersleutels verloren zijn, is het enige herstel het wissen van de node met de [Web Flasher](https://flasher.meshtastic.org) | Uit |
| Privésleutel | De privésleutel van je node (behandel zorgvuldig). Wordt geredigeerd getoond wanneer je een andere node bekijkt via beheer op afstand — de firmware stuurt hem niet | Gegenereerd door de node |
| Beveiligingsniveau | Hoe niet-ondertekende pakketten worden behandeld: **Streng — authenticatie vereist**, **Gebalanceerd — geauthenticeerd voorkeur**, of **Compatibel — niet-ondertekende accepteren**. Vereist firmware die pakketondertekening ondersteunt; **Streng** vraagt om bevestiging | Compatibel |
| Publieke sleutel | De publieke sleutel van je node (alleen-lezen) | Afgeleid van de privésleutel |
| Privésleutel opnieuw genereren | Maakt een nieuw sleutelpaar voor deze node, na bevestiging. Elke peer die je oude sleutel kende, moet de nieuwe leren kennen | — |
| Sleutels herstellen | Schrijf de back-upsleutels terug naar de node (beschikbaar zodra er een back-up bestaat) | — |
| Seriële console | Seriële console via de Stream-API | Aan |

### Vergrendelde modus

Vergrendeling versleutelt de opslag van het apparaat en vraagt voor elke verbinding om
een wachtwoordzin. Het vereist firmware die dit ondersteunt; de rij verschijnt anders niet.

> ⚠️ **Waarschuwing:** Er is geen herstel van de wachtwoordzin. Als je hem kwijtraakt, moet je het
> apparaat wissen om het weer te gebruiken, en dat vernietigt de sleutels, kanalen en instellingen.

Bij het inschakelen moet je een wachtwoordzin instellen en bevestigen, en bevestigen dat **hij de debug-poort (SWD) vergrendelt op
hardware waar de vergrendeling ingaat**. Dat deel is niet terug te draaien vanuit de app. Als je de vergrendeling
later uitzet, ontsleutelt de opslag van het apparaat zich en herstart het, maar de poort blijft vergrendeld. Om
hem weer te openen is een volledige chipwissing met een debugprobe nodig, en die vernietigt alles op het apparaat.

Naast de wachtwoordzin stel je de grenzen in die een sessie automatisch beëindigen:

| Veld | Wat het doet |
|---|---|
| Resterende opstarten | Hoeveel keer het apparaat kan opstarten voordat de ontgrendelde staat vervalt. Begint op 50 |
| Uren tot verlopen | De levensduur van de ontgrendelde staat volgens de klok |
| Sessielimiet (minuten) | Een limiet per opstart op de ontgrendelde staat. 0, de standaard, betekent geen limiet |

Zodra het actief is, staat de rij op *Actief — opslag versleuteld, deze verbinding
is geauthenticeerd* wanneer hij is ontgrendeld, of op *Actief — voer je wachtwoordzin in
om deze verbinding te ontgrendelen* wanneer niet. **Nu vergrendelen** beëindigt de huidige sessie
meteen. Herhaalde verkeerde wachtwoordzinnen worden beperkt met een wachttijd voordat je opnieuw kunt proberen.

## Gerelateerde onderwerpen

- [Instellingen — Modules & beheer](settings-module-admin) — optionele functiemodules en apparaatbeheer
- [Signaalmeter](signal-meter) — hoe modem-presets de drempels voor de signaalkwaliteit beïnvloeden
- [LoRa-configuratie](https://meshtastic.org/docs/configuration/radio/lora) — uitgebreide referentie voor LoRa-instellingen op meshtastic.org
- [Eerste configuratie](https://meshtastic.org/docs/getting-started/initial-config) — gids voor de regio-instelling op meshtastic.org
