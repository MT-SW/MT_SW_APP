---
title: Lokale mesh-ontdekking
parent: Gebruikershandleiding
nav_order: 12
last_updated: 2026-11-20
description: Verken je mesh-netwerk — de scanner voor lokale mesh-ontdekking, traceroute-paden, buurkaarten en hulpmiddelen om nodes te ontdekken.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Lokale mesh-ontdekking

Ontdekkingshulpmiddelen helpen je begrijpen **hoe** je mesh-netwerk is verbonden — welke nodes elkaar kunnen horen, welke paden berichten nemen, en waar knelpunten of zwakke verbindingen zitten.

De app biedt twee aanvullende manieren:

- **Lokale mesh-ontdekking (scanner)** — een automatische modus die je verbonden node door verschillende LoRa-presets laat wisselen, op elke preset luistert, en rangschikt welke preset op jouw locatie het beste werkt.
- **Handmatig verkennen** — traceroute, buurinfo en de nodelijst, die je altijd kunt gebruiken om specifieke paden en de topologie te onderzoeken.

## Lokale mesh-ontdekking (scanner)

Lokale mesh-ontdekking is een speciale scanmodus die je helpt de beste LoRa-modempreset voor je locatie te vinden en te zien welke nodes op elke preset actief zijn. Hij laat je verbonden node wisselen door een of meer presets die je kiest, blijft op elke preset een vastgestelde tijd luisteren om pakketten te verzamelen, en analyseert en rangschikt daarna de resultaten.

Verbind je node en open **Instellingen → Geavanceerd → Lokale mesh-ontdekking**. Op Android verschijnt de sectie **Geavanceerd** alleen voor een lokaal verbonden node, nooit bij externe beheer, en blijft grijs tot de app klaar is met het lezen van de configuratie van de node. Op een beheerd apparaat zijn de items uitgeschakeld, behalve **Foutopsporing**, die app-lokale logs leest en beschikbaar blijft. Op desktop heeft Lokale mesh-ontdekking een eigen item op het scherm Instellingen, zonder deze beperking.

Ontdekking verandert de LoRa-instellingen van je node terwijl hij scant, en zet daarna je oorspronkelijke configuratie terug zodra hij klaar is.

Elke preset wordt gescand op het openbare mesh: de standaardfrequentiesleuf voor die preset, gedecodeerd met het standaard openbare kanaal. Gebruikt je node een aangepaste frequentiesleuf, dan gebruikt de scan de standaardsleuf en zet hij jouw sleuf terug wanneer hij klaar is. Heeft je primaire kanaal een aangepaste naam of sleutel, dan schakelt de scan het vóór de eerste presetwijziging over naar het standaard openbare kanaal, en zet het je kanaal terug wanneer de scan eindigt — of je hem nu laat afronden, stopt of hij mislukt. Kanaalwijzigingen herstarten de node niet, dus dit gebeurt meteen aan het begin en eind van de scan.

### De scan instellen

Configureer deze bedieningselementen voordat je begint:

| Instelling | Beschrijving |
|---------|-------------|
| **LoRa-presets** | Kies een of meer presets om te scannen. Ontdekking blijft om de beurt op elke gekozen preset luisteren. |
| **Luistertijd** | Tijd om op elke preset te luisteren. Kies uit 1, 5, 15, 30, 45, 60, 90, 120 of 180 minuten. Langere luistertijden verzamelen meer pakketten en geven een duidelijker beeld, maar duren langer. |
| **Scherm wakker houden** | Houdt het scherm aan tijdens de scan. De scan zelf houdt de processor de hele duur wakker en toont de melding **Scannen van LoRa-presets…**, zodat hij ook met het scherm uit of de app op de achtergrond blijft verzamelen. |

De knop **Scan starten** blijft uitgeschakeld — met uitleg waarom — totdat de scan kan draaien. Veelvoorkomende redenen dat hij is uitgeschakeld:

- De node is **niet verbonden**.
- Er zijn **geen presets** gekozen om te scannen.
- De gekozen preset gebruikt **2,4 GHz**, wat je hardware niet ondersteunt.

### Live voortgang

Terwijl een scan loopt, toont Ontdekking de huidige fase:

| Fase | Wat er gebeurt |
|-------|------------------|
| **Scan voorbereiden** | Je huidige LoRa-configuratie en primaire kanaal worden opgeslagen en de scan wordt klaargezet. |
| **Overschakelen naar \<preset\>** | De node wordt naar de volgende te testen preset geschakeld. |
| **Opnieuw verbinden op \<preset\>** | De verbinding wordt opnieuw opgebouwd na de presetwijziging. |
| **Luisteren op \<preset\>** | Er wordt op de huidige preset geluisterd om pakketten te verzamelen, met een aftelling naar de volgende stap. |
| **Resultaten analyseren** | De verzamelde pakketten worden verwerkt en de presets worden gerangschikt. |
| **Thuispreset herstellen** | Je oorspronkelijke LoRa-configuratie wordt teruggezet. |
| **Scan annuleren** | Je tikte op **Scan stoppen**; gedeeltelijke resultaten worden opgeslagen voordat de oorspronkelijke preset wordt hersteld. |
| **Scan mislukt: \<reden\>** | De scan kon niet doorgaan — meestal omdat de node niet binnen een minuut na een presetwijziging terugkwam. De tot dan toe verzamelde resultaten worden opgeslagen en de oorspronkelijke preset wordt automatisch hersteld. |

![Aftelling van de luistertijd met de resterende tijd op de huidige preset](../../assets/screenshots/discovery_dwell_progress.png)

Wordt een scan onderbroken — de app wordt gesloten, of de node verdwijnt — dan herstelt de app bij de volgende verbinding met die node je oorspronkelijke preset en primaire kanaal, en meldt hij dat. Verbind dezelfde node opnieuw om dat te laten gebeuren; tot die tijd blijft de node op de preset en het kanaal staan waar de scan hem heeft achtergelaten.

### De resultaten lezen

Wanneer de scan klaar is, toont Ontdekking per geteste preset een resultaatkaart, plus een totaaloverzicht.

![Resultaatkaart per preset met rangschikking en verzamelde metingen](../../assets/screenshots/discovery_preset_result.png)

Metingen omvatten:

| Meting | Wat het je vertelt |
|--------|-------------------|
| RF-gezondheid | Algemene kwaliteit van de radio-omgeving op die preset. |
| Kanaalbezetting | Hoe druk de ether was tijdens de luistertijd. |
| Zendtijd | Waargenomen zendtijd. |
| Directe vs. doorgestuurde nodes | Hoeveel mesh-nodes rechtstreeks of via een relay werden gehoord. |
| Foute / dubbele pakketten | Aantal beschadigde en herhaalde pakketten, wat wijst op drukte of storing. |

Extra functies bij de resultaten:

- **Scangeschiedenis** — bewaarde sessies die je opnieuw kunt bekijken; bekijk of verwijder eerdere scans.
- **Ontdekkingskaart** — een kaart van de nodes die tijdens de scan zijn gevonden.
- **Rapport exporteren** — exporteer een rapport als PDF op Android, of als tekst op andere platforms.

Op **Google Play**-builds kan Ontdekking een AI-samenvatting op het apparaat maken (Gemini Nano) van je resultaten. FOSS-builds gebruiken altijd de algoritmische samenvatting, omdat die variant de propriëtaire ML Kit-afhankelijkheid weglaat. Zo geeft elke build een leesbare uitleg van de scan.

## Mesh-baken

Met het mesh-baken kunnen nodes anderen uitnodigen om zich bij hun mesh aan te sluiten. Een baken-node zendt periodiek een uitnodiging uit — eventueel met een kanaal, regio en modempreset — die nabije nodes kunnen horen, zelfs voordat ze een configuratie delen.

Stel het in via **Instellingen → Modulconfiguratie → Mesh-baken**. Het item verschijnt alleen op nodes met firmware 2.8.0 of nieuwer. Een alleen-lezen rij **Regio** bovenaan het scherm toont de regio die het baken adverteert: die regio en de preset zijn altijd de regio en preset die de node zelf gebruikt, zodat een baken niemand kan uitnodigen voor instellingen die je node niet gebruikt.

- **Luisteren naar bakens** — ontvang uitnodigingen die andere nodes uitzenden.
- **Een baken uitzenden** — adverteer periodiek dit mesh naar nabije nodes, met een optioneel **Bericht** van maximaal 60 bytes, een **Uitzendinterval** gekozen uit vaste intervallen tussen 1 uur en 72 uur, en een **Aangeboden kanaal** gekozen uit de kanalen van je node. Het aangeboden kanaal is verplicht en staat standaard op je primaire kanaal. Via externe beheer biedt de keuze alleen het primaire kanaal aan.
- **Uitzendbestemmingen** — waar het baken daadwerkelijk zendt. De lijst bevat altijd minstens één rij: de eerste is de eigen uitzending van het baken, geen extra. Elke rij kiest een **Kanaal** en een **Zendpreset**. **Bestemming toevoegen** voegt een rij toe, en **Bestemming verwijderen** verwijdert er één — het verwijderen van de laatste rij vervangt die door een nieuwe standaardrij in plaats van de lijst leeg te maken.

Twee voorwaarden blokkeren de instelling van het baken:

- **De node heeft geen regio ingesteld.** Het scherm toont alleen *Stel de regio van je radio in voordat je een baken instelt.* Stel eerst de regio in via **Instellingen → LoRa**.
- **De node gebruikt aangepaste LoRa-instellingen.** Een baken adverteert een modempreset waar anderen zich bij kunnen aansluiten, dus een node met **Preset gebruiken** uitgeschakeld heeft geen standaardpreset om aan te bieden. In die staat kan **Een baken uitzenden** wel uit maar niet aan worden gezet, en zijn de uitzendinstellingen alleen-lezen. Luisteren naar bakens werkt gewoon door.

Ontvangen uitnodigingen verschijnen op het scherm Ontdekking als kaarten **Mesh-uitnodigingen**. Elke kaart toont het bericht van de afzender plus het aangeboden kanaal, de regio, de preset en de signaalkwaliteit, met deze acties:

- **Deelnemen** — schakel over naar het aangeboden kanaal en de preset (stemt de node opnieuw af en start hem opnieuw). Wanneer het aanbod overeenkomt met je huidige frequentiesleuf, voegt de actie **Kanaal toevoegen** het toe zonder herstart.
- **Ontdekken** — start een ontdekkingsscan met de aangeboden preset, zodat je dat mesh kunt onderzoeken voordat je meedoet (alleen getoond wanneer het baken een preset aanbiedt).
- **Negeren** — negeer de uitnodiging.

Kanalen die bakens adverteren, verschijnen ook in de scaninstelling als **Bakenkanalen** — kies er een om het als scandoel op te nemen.

Een uitnodiging voor een mesh waar je node al op zit, wordt onderdrukt: geen kaart, geen melding en geen item bij **Bakenkanalen**. Een kanaal telt alleen als een kanaal dat je al hebt wanneer zowel de naam als de sleutel overeenkomen met een kanaal op je node — dezelfde naam met een andere sleutel is een ander mesh, dus die uitnodiging bereikt je wel.

## Handmatig verkennen

De volgende hulpmiddelen zijn altijd beschikbaar vanuit de nodelijst en de nodedetailschermen. Gebruik ze om specifieke paden te onderzoeken en een topologiebeeld op te bouwen, naast of in plaats van een volledige scan.

### Traceroute

Traceroute laat het exacte pad zien dat een bericht van je node naar elke andere node in het mesh neemt. Daarom is het het eerste hulpmiddel om te pakken bij verbindingsproblemen.

#### Een traceroute uitvoeren

1. Ga naar **Nodes** en tik op de node die je wilt traceren.
2. Zoek op het detailscherm van de node **Traceroute** in de sectie **Telemetrie** en tik op de verzoekknop. Zodra er een resultaat binnenkomt, opent een tweede knop op dezelfde rij het traceroute-logboek, waar elke hop wordt vermeld met zijn signaalkwaliteit.

#### De resultaten lezen

Een traceroute-resultaat ziet er zo uit:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Elke regel `⇊` tussen twee nodes is één relayhop, en de SNR op die regel is de kwaliteit van dat segment alleen. De app kleurt die tegen de demodulatiedrempel van de gebruikte preset, niet tegen een vaste waarde: groen boven de drempel, geel binnen 5,5 dB eronder, oranje binnen 7,5 dB, en rood daarbuiten. De drempel is −7,5 dB op Short Fast en verbetert met 2,5 dB per spreidingsfactorstap, dus hij is −17,5 dB op Long Fast — dezelfde SNR leest anders op verschillende presets. Zie [Signaalmeter](signal-meter). Een verzoek dat ook een antwoord krijgt, voegt een tweede blok toe onder **Route traced back to us:**.

| Waar je op let | Wat het betekent |
|------------------|---------------|
| Alle hops tonen een goede SNR (groen) | Gezond pad — berichten stromen betrouwbaar |
| Eén hop toont een slechte SNR (oranje of rood) | Zwakke verbinding — dit relaysegment is kwetsbaar |
| Veel hops (4+) | Lang pad — overweeg een node te verplaatsen om het in te korten |
| Ander pad bij een nieuwe poging | Het mesh past zich aan — er zijn meerdere routes, een teken van redundantie |

Voer traceroute enkele keren uit over een paar minuten, en wacht de cooldown van 10 seconden tussen verzoeken af. Verandert het pad, dan heeft je mesh redundante routes, een teken van een goed verbonden netwerk. Een relay die zichzelf niet in de route heeft vastgelegd, wordt getoond als **Onbekende hop**.

#### Problemen oplossen met traceroute

- **Geen antwoord** — De traceroute kreeg niets terug. De doelnode is mogelijk offline, buiten bereik of op een ander kanaal. Controleer of beide nodes minstens één kanaal delen met dezelfde versleutelingssleutel.
- **Snelheid beperkt** — Je node heeft het verzoek geweigerd, omdat hij één traceroute per 10 seconden verstuurt. De ring op de traceroute-knop telt af tot de volgende is toegestaan.
- **Traceroute loopt tijd** — Het pad is misschien te lang (de hop-limiet wordt overschreden) of een relaynode is druk. Probeer de hop-limiet te verhogen via **Instellingen → LoRa**.
- **Traceroutekaart kan niet worden getoond omdat het start- of doelnode geen positie-informatie heeft** — Het pad is getraceerd, maar een van de uiteinden heeft nooit een positie gedeeld.
- **Asymmetrische paden** — Een traceroute van A→B kan een ander pad nemen dan B→A. Dat is normaal — radiopropagatie is niet altijd symmetrisch.

### Buurinfo

De module Buurinfo laat elke node een lijst uitzenden van de nodes die hij **rechtstreeks kan horen** (één hop). Wanneer meerdere nodes hun buurlijsten delen, kun je een topologiekaart van het hele mesh samenstellen.

#### Buurinfo inschakelen

1. Ga naar **Instellingen → Modulconfiguratie → Buurinfo**.
2. Schakel de module in.
3. Stel **Updateinterval** in. De app accepteert wat je invult; de firmware dwingt zijn eigen minimum af en zet een lagere waarde terug.
4. Zet **Zenden via LoRa** aan. Zonder dit gaat je buurlijst alleen naar MQTT en naar deze app, nooit over de lucht.

Zodra het is ingeschakeld en via LoRa wordt verzonden, zendt je node periodiek zijn buurlijst uit. Andere nodes met Buurinfo ingeschakeld doen hetzelfde.

#### Buurgegevens bekijken

- Open het detailscherm van een node en zoek **Buurinfo** in de sectie **Telemetrie**. De rij verschijnt zodra de app de buurlijst van die node heeft ontvangen, of terwijl de module Buurinfo aan staat voor je verbonden node. De verzoekknop vraagt de node om een nieuwe lijst, en verschijnt alleen terwijl je verbonden node de module aan heeft, omdat de firmware buurinfo laat vallen op een node die hem uit heeft. De logknop opent het [Buurinfo-logboek](node-metrics#neighbor-info) van de node.
- Elk buurtitem toont de node die rechtstreeks werd gehoord en zijn signaalkwaliteit.
- Combineer buurgegevens van meerdere nodes om de volledige meshtopologie te begrijpen.

> ℹ️ **Opmerking:** Buurinfo verhoogt het gebruik van zendtijd, omdat elke ingeschakelde node periodiek zijn buurlijst uitzendt. De firmware accepteert om die reden geen interval korter dan 14400 seconden (4 uur); laat het op drukke meshes staan op de standaard 21600 seconden, of verhoog het verder.

### De nodelijst als ontdekkingshulpmiddel

De filter- en sorteeropties van de nodelijst maken hem een ontdekkingshulpmiddel op zich.

#### Nieuwe nodes vinden

- Sorteer op **Laatst gehoord** om de meest recent actieve nodes bovenaan te zien.
- Zet **Onbekende tonen** aan om nodes te zien die op het mesh zijn verschenen maar nog geen gebruikersinfo hebben verstuurd — dit zijn vaak nieuw ingeschakelde nodes.

#### Bereikbaarheid beoordelen

- Sorteer op **Hops ver weg** om te zien welke nodes direct bereikbaar zijn (0 hops) en welke via een relay.
- Sorteer op **Afstand** om nabije nodes te vinden en te controleren of ze bereikbaar zijn.
- Gebruik **MQTT uitsluiten** om je te richten op nodes die via LoRa bereikbaar zijn (niet via een internetbrug).

#### Controle van de infrastructuur

- Zet **Infrastructuur uitsluiten** uit om Router-, Router Late- en Client Base-nodes te zien.
- Controleer hun signaalkwaliteit en tijden laatst gehoord om te verifiëren dat je infrastructuurnodes gezond zijn.

Zie [Nodes](nodes) voor alle details over filter- en sorteeropties.

## Tips voor het verkennen van het mesh

- **Begin met traceroute** — het geeft je direct bruikbare informatie over één specifiek pad.
- **Zet Buurinfo aan op sleutelnodes** — vooral routers, om een beeld van de ruggengraat op te bouwen.
- **Bekijk de kaart** — nodeposities op de [kaart](map-and-waypoints) gecombineerd met signaalgegevens helpen je begrijpen waarom sommige verbindingen sterk zijn en andere zwak.
- **Vergelijk het signaal in de tijd** — gebruik de handleiding [Signaalmeter](signal-meter) om SNR- en RSSI-waarden correct te interpreteren.

## Gerelateerde onderwerpen

- [Nodes](nodes) — de nodelijst die door deze scans wordt gevuld
- [Kaart & waypoints](map-and-waypoints) — zie ontdekte nodes geografisch
- [Signaalmeter](signal-meter) — interpreteer de SNR en RSSI die een scan rapporteert
- [Instellingen — Modules & beheer](settings-module-admin) — configureer de modules Mesh-baken en Buurinfo
- [Berichten & kanalen](messages-and-channels) — word lid van een mesh dat je hebt gevonden en begin te praten
