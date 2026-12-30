---
title: MQTT
parent: Gebruikershandleiding
nav_order: 11
last_updated: 2026-12-26
description: Verbind je mesh met internet — MQTT-brokerinstelling, versleutelingslagen en kaartrapportage.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT verbindt je mesh-netwerk met internet, zodat communicatie mogelijk wordt voorbij het radiobereik.

## Overzicht

De MQTT-module verbindt je node met een MQTT-broker, zodat:
- berichten nodes op verschillende fysieke meshes via internet kunnen bereiken
- er koppelingen met domotica- en bewakingssystemen mogelijk zijn
- nodeposities naar de openbare meshkaart worden gepubliceerd
- je eigen datapijplijnen voor logging en waarschuwingen kunt bouwen

## Hoe het werkt

```text
[Jouw node] → Radio → [Gatewaynode met Wi-Fi] → MQTT-broker → [Externe gateway] → Radio → [Externe node]
```

Een gatewaynode met internettoegang (Wi-Fi of Ethernet) publiceert meshberichten naar een MQTT-onderwerp. Externe gateways die op hetzelfde onderwerp geabonneerd zijn, brengen die berichten in hun eigen mesh.

## Configuratie

### MQTT inschakelen

1. Ga naar **Instellingen → Modulconfiguratie → MQTT**.
2. Zet **MQTT ingeschakeld** aan.
3. Configureer de brokerverbinding:

| Instelling | Beschrijving | Standaard |
|------------|--------------|-----------|
| **Adres** | Hostnaam van de MQTT-broker. Leeg betekent de openbare broker | mqtt.meshtastic.org |
| **Gebruikersnaam** | Authenticatie bij de broker | meshdev |
| **Wachtwoord** | Authenticatie bij de broker | large4cats |
| **Versleuteling ingeschakeld** | Gepubliceerde pakketten blijven versleuteld met de kanaalsleutel | Ingeschakeld |
| **JSON-uitvoer ingeschakeld** | Alleen zichtbaar voor een node met firmware ouder dan 2.8, of zolang de instelling nog aan staat. Zie [Berichtformaten](#berichtformaten) | Uitgeschakeld |
| **TLS ingeschakeld** | Beveiligde verbinding met de broker | Uitgeschakeld |
| **Hoofdonderwerp** | Basisonderwerp voor berichten. Letters uit elk schrift worden geaccepteerd. Een leeg veld gebruikt de standaard van de firmware | `msh`, dat de node herschrijft naar `msh/<REGIO>` wanneer je een regio instelt terwijl hij de openbare broker gebruikt |
| **MQTT-clientproxy** | Stuur MQTT via de verbonden app | Uitgeschakeld |
| **Kaartrapportage** | Positie naar de openbare kaart rapporteren | Uitgeschakeld |

Een hoofdonderwerp dat de node zou weigeren, kleurt het veld rood en blokkeert **Opslaan**: spaties of besturingstekens, `+` of `#`, een slash aan het eind, twee slashes achter elkaar, of een laatste segment `2`. Het veld neemt maximaal 31 bytes aan (æ, ø en å tellen dubbel) en negeert tekst die daarboven komt.

### Verbindingsstatus en verbinding testen

Bovenaan het MQTT-instellingenscherm staat de status van de relay die deze app draait:
**Verbonden**, **Verbinden…**, **Opnieuw verbinden…**, **Niet verbonden** of **Inactief**.
Er staat **Inactief** wanneer de app niet doorstuurt,
wat het normale geval is als een node de broker via zijn eigen Wi-Fi of Ethernet bereikt.
De eigen verbinding van de node met de broker wordt hier niet getoond.

Wanneer de broker de verbinding accepteert maar een abonnement weigert, noemt de status de geweigerde onderwerpen en de reden van de broker: *Verbonden, maar de broker weigerde alle onderwerpen*
als er niets is toegestaan,
of *Verbonden, maar de broker weigerde* gevolgd door de onderwerpen als er maar een deel is geweigerd.
Een toegangslijst (ACL) van de broker is meestal de oorzaak.

**Verbinding testen** test de broker voordat je de instellingen naar de node opslaat,
en onderscheidt de foutgevallen: de hostnaam wordt niet omgezet, de TCP-verbinding wordt geweigerd, TLS mislukt, de poging loopt in een time-out,
of de broker weigert je inloggegevens met een reden.

Op desktop werkt een broker waarvan het certificaat van een privécertificeringsinstantie komt zodra het besturingssysteem die instantie vertrouwt.
Start de app opnieuw nadat je de instantie hebt toegevoegd.

In de webapp bereikt de browser een broker alleen via WebSocket.
Met een kaal brokeradres, ook het standaardadres `mqtt.meshtastic.org`,
stoppen **Verbinding testen** en **Onderwerpen in de buurt zoeken** met de melding "Een browser bereikt MQTT alleen via WebSocket. Stel het brokeradres in op de wss://-URL.",
en dat geldt ook voor de status zodra **MQTT-clientproxy** de app laat doorsturen;
zonder dat blijft de status **Inactief**.
Dit geldt alleen voor wat de app zelf verbindt; een node die via zijn eigen Wi-Fi of Ethernet met de broker verbindt, wordt er niet door geraakt.

### Onderwerpen in de buurt zoeken

Het regio-onderwerp (`msh/US`) bevat elke gateway in de regio. **Onderwerpen in de buurt zoeken**,
onder het veld van het hoofdonderwerp,
luistert één minuut naar de broker en toont de kleinere hoofdonderwerpen die in jouw omgeving worden gebruikt, met het aantal nodes dat op elk ervan is gehoord.

- **In de buurt** toont eerst de regio, daarna het land als de broker het in gebruik laat zien (`msh/EU_868/DE`), en
daarna je provincie of staat en stad, benoemd op basis van de positie van de node of, als die ontbreekt, de locatie van de telefoon of computer die je gebruikt.
Plaatsnamen komen van de geocoder van dat apparaat waar die er een heeft (Android), die ze online kan opzoeken; de locatie zelf bereikt de broker nooit.
Gemeenschapsonderwerpen waarvan de naam niet verraadt waar ze liggen (`msh/US/DMV`)
volgen wanneer ze jouw gebied bedienen, uit een lijst die de app ververst via de Meshtastic-API.
- **Actieve onderwerpen** toont elk ander gehoord hoofdonderwerp.
Hoofdonderwerpen van je staat of stad komen eerst, daarna die in naburige staten, en de rest.
- **Eigen onderwerp** neemt elk hoofdonderwerp dat de node accepteert: maximaal 31 bytes (letters als æ, ø en å tellen dubbel), geen slash aan het eind,
geen `+` of `#`.
Suggesties behouden de eigen letters van jouw plaats, dus een hoofdonderwerp als `msh/EU_868/NO/Østlandet` wordt aangeboden en opgeslagen zoals het geschreven is.

De zoeker abonneert zich alleen en publiceert niets.
Als je een onderwerp kiest, wordt het veld van het hoofdonderwerp ingevuld, en niets bereikt de node totdat je opslaat.
Hiervoor moet de LoRa-regio zijn ingesteld. Zonder locatie, of op desktop, toont hij nog steeds de regio en elk hoofdonderwerp dat hij hoort.

### MQTT-proxy in deze app

Heeft je node geen eigen internettoegang, dan kan hij de app als MQTT-gateway gebruiken. Zet **MQTT ingeschakeld** en **MQTT-clientproxy** aan in de moduleconfiguratie. De app stuurt dan het MQTT-verkeer tussen de node en de broker door via de internetverbinding van je telefoon of computer.

De schakelaar **MQTT-proxy in deze app** bovenaan het MQTT-instellingenscherm laat zien of deze relay draait, en hiermee kun je hem direct uitzetten (of opnieuw starten) zonder de MQTT-configuratie van de node te bewerken en opnieuw op te slaan. Een hoofdonderwerp dat `+` of `#` bevat, stopt de relay met **MQTT gestopt: het hoofdonderwerp bevat + of #. Verwijder het in de MQTT-instellingen.** Verwijder het teken, sla de MQTT-instellingen op, en zet de relay weer aan zodra de node opnieuw verbinding heeft.

Op Android houdt de app de telefoon wakker zolang het relais met de broker verbonden is, zodat berichten ook met het scherm uit doorgegeven worden. Dit gebruikt meer batterij. Zet de schakelaar uit als je het relais niet nodig hebt.

### Standaard openbare broker

De gemeenschap onderhoudt een openbare broker op `mqtt.meshtastic.org`. Die is bedoeld voor algemeen gebruik en testen.

Wanneer deze app MQTT voor de node doorstuurt, gaan verbindingen met die broker altijd via TLS op poort 8883, ook als **TLS ingeschakeld** uit staat. Die upgrade is van de app zelf, en de schakelaar zegt dat ook. Een node die de broker via zijn eigen Wi-Fi of Ethernet bereikt, forceert niets: hij gebruikt **TLS ingeschakeld** zoals opgeslagen, dus zet het zelf aan, anders verbindt de node onversleuteld op poort 1883. Voor elke andere broker beslist de schakelaar in beide gevallen. Een poort die in het adres staat, zoals in `broker.example.com:8884`, blijft behouden; zonder poort gebruikt TLS poort 8883 en gewone verbindingen 1883.

> 🔒 **Privacy:** Berichten op de openbare broker zijn leesbaar voor iedereen die erop geabonneerd is. Gebruik altijd kanaalversleuteling voor privécommunicatie.

### Privébroker

Voor meer privacy en controle kun je je eigen MQTT-broker draaien:
- Mosquitto (licht, open source)
- HiveMQ
- EMQX

Stel je node in om naar je privébroker te verwijzen, met de juiste inloggegevens.

## Kaartrapportage

Wanneer **Kaartrapportage** aan staat, publiceert je node periodiek een kaartrapport naar de broker. Het rapport gaat onversleuteld uit, wat voor sleutels je kanalen ook gebruiken, en bevat je node-ID, lange en korte naam, een benaderde locatie, het hardwaremodel, de rol, de firmwareversie, de LoRa-regio, de modemvoorinstelling en de naam van het primaire kanaal.

Als je het aanzet, verschijnt een toestemmingskaart. Zet **Ik ga akkoord.** aan en kies een **Interval kaartpublicatie** van één uur of meer — het scherm slaat pas op als je dat doet. Een schuifregelaar, zonder eigen label, stelt de positienauwkeurigheid in van 12 tot 15, en de app toont de resulterende nauwkeurigheid als een ± afstand, zodat je een benaderde locatie kunt publiceren in plaats van een exacte.

Rapporten verschijnen op [meshmap.net](https://meshmap.net) en vergelijkbare gemeenschapskaartdiensten.

> 🔒 **Privacy:** Een kaartrapport is leesbaar voor iedereen die op de broker geabonneerd is. Laat **Kaartrapportage** uit als je je benaderde locatie niet openbaar wilt maken.

## Uplink vs downlink

| Richting | Beschrijving |
|----------|--------------|
| **Uplink** | Berichten van mesh → MQTT-broker |
| **Downlink** | Berichten van MQTT-broker → mesh |

Uplink en downlink zijn instellingen per kanaal, niet van de MQTT-module. Ga naar **Instellingen → Kanalen**, tik op het kanaal en gebruik **MQTT-uplink ingeschakeld** en **MQTT-downlink ingeschakeld**. Elk kanaal dat je naar buiten wilt overbruggen heeft uplink nodig, en elk kanaal waarin je MQTT-verkeer wilt laten binnenkomen heeft downlink nodig.

## Berichtformaten

Gateways publiceren pakketten als binaire mesh-protobufs op het onderwerp `/2/e/`, wat de node-naar-node-brugverbinding van het mesh gebruikt.

Firmware 2.7 en ouder kan ook voor-mensen-leesbare JSON publiceren op het onderwerp `/2/json/` voor consumenten buiten het mesh, zoals dashboards en domotica, wanneer `json_enabled` aan staat. Firmware 2.8 heeft JSON-ondersteuning verwijderd en negeert het veld. De app toont **JSON-uitvoer ingeschakeld** alleen voor een node op oudere firmware, of zolang de instelling nog aan staat; en zolang die aan staat, abonneert de eigen MQTT-proxy van de app zich ook op het onderwerp `/2/json/` en decodeert hij die payloads.

## Versleuteling & privacy

Het gelaagde versleutelingsmodel:

1. **Kanaalversleuteling** gebeurt op het mesh *voordat* MQTT begint. Als je kanaal een PSK heeft, is de MQTT-payload al versleuteld — de broker en elke abonnee zien alleen de versleutelde tekst.
2. **Versleuteling ingeschakeld** (de moduleinstelling) bepaalt welke versie van het pakket de gateway publiceert — het is geen extra laag. Laat je het aan, dan ontvangt de broker het pakket nog versleuteld met je kanaalsleutel. Zet je het uit, dan publiceert de gateway het ontsleutelde pakket, en iedereen die op het onderwerp geabonneerd is, leest je berichten onversleuteld. Zet het alleen uit als je de broker zelf beheert en platte payloads voor een dashboard wilt.
3. **TLS** versleutelt de TCP-verbinding met de broker zelf, wat afluisteren op netwerkniveau voorkomt.

> 🔒 **Beveiliging:** Het standaard openbare kanaal heeft een bekende sleutel. Berichten op het standaardkanaal die via MQTT worden verstuurd, zijn in de praktijk **onversleuteld** — iedereen kan ze decoderen. Gebruik voor privécommunicatie altijd een eigen PSK.

## Beste praktijken

- Gebruik kanaalversleuteling (PSK) op kanalen die naar MQTT worden overbrugd
- Schakel MQTT niet in op een node zonder eigen internettoegang, tenzij **MQTT-clientproxy** aan staat (de node zet berichten die hij niet kan versturen in de wachtrij en verspilt geheugen)
- Gebruik een privébroker voor gevoelige toepassingen
- Let op de zendtijd wanneer je berichten van drukke MQTT-onderwerpen downlinkt — elk gedownlinkt bericht kost zendtijd op je lokale mesh
- Overweeg alleen uplink als je je mesh op afstand wilt volgen zonder berichten terug te sturen

## Probleemoplossing

### MQTT maakt geen verbinding

- **Controleer Wi-Fi** — de gatewaynode moet een actieve internetverbinding hebben (Wi-Fi of Ethernet). MQTT werkt niet via de LoRa-radioverbinding zelf.
- **Controleer de inloggegevens** — met onjuiste gegevens falen de meeste brokers stilzwijgend — controleer op spaties aan het eind.
- **Firewall** — poort 1883 (MQTT) of 8883 (MQTT via TLS) moet bereikbaar zijn. Sommige netwerken staan alleen webverkeer toe (poorten 80 en 443).
- **DNS-resolutie** — gebruik je een eigen brokerhostnaam, controleer dan of de node die kan omzetten. Probeer het IP-adres van de broker rechtstreeks.

### Berichten worden niet overgebrugd

- **Controleer de uplink/downlink-instellingen** — staat alleen uplink aan, dan gaan berichten van het mesh naar MQTT maar niet terug. Zet downlink aan op de ontvangende gateway.
- **Kanaal komt niet overeen** — beide gateways moeten hetzelfde kanaal met dezelfde PSK delen. Bij een verschil zijn de berichten met verschillende sleutels versleuteld en verschijnen ze als onleesbare tekst.
- **Onderwerp komt niet overeen** — beide gateways moeten precies hetzelfde hoofdonderwerp gebruiken. Op de openbare broker herschrijft het instellen van een regio een standaard hoofdonderwerp naar `msh/<REGIO>` (bijvoorbeeld `msh/US`), dus gateways in verschillende regio's vinden elkaar niet totdat je beide hetzelfde expliciete hoofdonderwerp geeft. Firmware 2.8.0 en ouder herschrijft ook een hoofdonderwerp dat met `msh` begint, op een privébroker.
- **Ignore MQTT staat aan** — in een regio met een duty-cycle-limiet zet de node **Ignore MQTT** (LoRa-configuratie, **Geavanceerd**) aan wanneer je de regio instelt, en laat hij daarna elk pakket vallen dat via MQTT bij hem is aangekomen. Zet het uit op de ontvangende nodes, niet alleen op de gateway.
- **OK to MQTT staat uit** — op een openbare broker uplinkt een gateway pakketten van andere nodes alleen wanneer de zendende node **OK to MQTT** (LoRa-configuratie, **Geavanceerd**) aan heeft. Je eigen verkeer wordt altijd overgebrugd; dat van je buren niet, totdat zij het aanzetten.

## Gerelateerde onderwerpen

- [Instellingen — Modules & beheer](settings-module-admin) — referentie van de MQTT-moduleconfiguratie
- [Berichten & kanalen](messages-and-channels) — kanaalversleuteling en PSK-instelling
- [MQTT-integratiegids](https://meshtastic.org/docs/software/integrations/mqtt) — uitgebreide MQTT-documentatie op meshtastic.org
