---
title: Verbindingen
parent: Gebruikershandleiding
nav_order: 2
last_updated: 2027-01-01
description: Verbind je telefoon, desktop of browser met een mesh-node via Bluetooth, USB, TCP/IP of WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Verbindingen

MT_SW ondersteunt meerdere transportmethoden om te communiceren tussen je telefoon of desktop en een node.

## Bluetooth (BLE)

Bluetooth Low Energy is de standaard en meest gebruikte verbindingsmethode op Android.

### Een radio koppelen

1. Zet je node aan. De meeste nodes zenden via Bluetooth zodra ze opstarten, dus er is geen koppelmodus om in te gaan. Nodes met een kleur-aanraakscherm worden met Bluetooth uit geleverd, dus zet het eerst aan via het eigen schermmenu van de node.
2. Open de app en ga naar het tabblad **Verbinden**.
3. Tik op **Zoeken naar Bluetooth-apparaten**. Nabije mesh-nodes verschijnen in de lijst.
4. Kies je node uit de lijst.
5. Android vraagt om koppelen. Als je node een scherm heeft, toont het een pincode van zes cijfers. Typ die in het Android-venster. Heeft je node geen scherm, dan is de pincode `123456`.

![Zoeken naar Bluetooth-apparaten, met een gevonden node in de lijst](../../assets/screenshots/connections_bluetooth_scan.png)

### Verbinden via een QR-code of NFC-tag

Sommige nodes worden geleverd met een verbindingscode, gedrukt op een label of getoond op het scherm van de node. Scan hem met de camera van je telefoon, of open de zwevende knop op het tabblad **Verbinden**, tik op **Verbindingscode-QR-code scannen** en richt de camera op de code. Dezelfde knop accepteert ook de link als geplakte URL. Een code kan ook van een NFC-tag komen: houd de telefoon tegen een tag met de vorm `meshtastic://meshtastic/connections` van de link, of kies eerst **Verbindingscode-NFC scannen** uit de knop. De app vraagt of hij verbinding moet maken en toont het adres van de node, plus de koppelpincode als de code die heeft. Tik op **Verbinden** en de app kopieert de pincode en koppelt. Tot Android 16 vult de app de pincode voor je in, en als Android dat weigert, vraagt het koppelvenster ernaar; op Android 17 vraagt het koppelvenster ernaar en plak je hem. MT_SW-optie: als je het importmenu in de bovenbalk hebt aangezet (Instellingen, MT_SW-functies), staat hetzelfde menu als de plusknop bovenaan het tabblad **Verbinden**, in plaats van de zwevende knop. Op iPhone/iPad scant het menu met de camera (iOS vraagt om cameratoestemming) of neemt de link als URL; NFC-tags zijn daar niet beschikbaar.

Een gescande code die geen mesh-verbindingscode is, of een code met een adres dat de app niet kan gebruiken, toont "Die code is geen mesh-verbindingscode." en verbindt met niets. Een netwerkadres heeft een host nodig, en een USB-adres een poortnaam. Een pincode in de code die niet uit zes cijfers van 100000 tot 999999 bestaat (dus zonder voorloopnul), wordt genegeerd, en het koppelen vraagt er gewoon om zoals gebruikelijk.

Om een verbindingscode voor de node waarmee je verbonden bent te maken, tik je op **Print label** (Label afdrukken) op de verbindingskaart. Er wordt een verbindingslabel afgedrukt op een Niimbot D110- of B1-labelprinter, net als [een contact als naamkaartje wordt afgedrukt](nodes#printing-a-name-tag), met de namen van de node naast de code onder een SCAN TO CONNECT-band op elke labellengte. De onderste regel laat zien hoe scannen verbindt (Bluetooth, Wi-Fi of Ethernet, met "PIN" als de code er een bevat) en voegt het node-ID toe waar het past; de kaart van een B1 heeft het node-ID op een eigen regel, en het 70 mm-label toont onder de korte naam hoe scannen verbindt, met het node-ID in de strook onderaan. De knop verschijnt op een Android-telefoon met Bluetooth, voor een node die via Bluetooth of het netwerk is verbonden; een USB-verbinding heeft geen code om te delen.

> 🔒 **Beveiliging:** Wanneer de node via Bluetooth is verbonden en koppelt met een vaste pincode van 100000 tot 999999, bevat de code die PIN, en wie het label scant, kan met de node koppelen. Zet **Koppelpincode meenemen** in het afdrukvenster uit om alleen het adres af te drukken. De PIN wordt nooit als tekst afgedrukt, en de app stelt de PIN nooit in of wijzigt hem. Een node die via het netwerk is verbonden, of een node die met een willekeurige PIN of zonder PIN koppelt, krijgt een code zonder PIN.

Om de koppelmethode te wijzigen, of Bluetooth aan te zetten voor een node die het uit heeft staan, open **Instellingen → Apparaatconfiguratie → Bluetooth**. Zie [Instellingen — Radio & gebruiker](settings-radio-user). Voor meer informatie, zie [Bluetooth-configuratie](https://meshtastic.org/docs/configuration/radio/bluetooth) op meshtastic.org.

Gebruik de transportkiezer — een rij met gesegmenteerde knoppen onder de verbindingskaart — om te wisselen tussen de transporten Bluetooth, Netwerk en USB (er is er altijd één actief):

![Scherm Verbindingen met de transportkiezer met Bluetooth, Netwerk en USB](../../assets/screenshots/connections_transport_filters.png)

Op hardware zonder Bluetooth LE laat de kiezer **Bluetooth** weg, en op hardware zonder USB-host laat hij **USB** weg. Als **Netwerk** het enige overgebleven transport is, is de kiezer verborgen.

> 💡 **Tip:** Als je node niet verschijnt, controleer of hij niet al met een andere telefoon verbonden is, of buiten bereik is.

Het scherm noemt alles aan de kant van de app dat een zoekactie blokkeert, met de oplossing erbij:

| Wat je ziet | Wat het betekent |
|---|---|
| Een kaart die om **Apparaten in de buurt** vraagt | De toestemming is niet verleend. **Toestemming verlenen** vraagt haar aan; zodra Android niet meer vraagt, wordt de knop **Instellingen openen**. |
| **Bluetooth is uit** | De adapter is uitgeschakeld — de kaart opent de Bluetooth-instellingen. |
| **Bluetooth-zoeken heeft ook locatievoorzieningen nodig** | Alleen Android 11 en ouder: de toestemming is gegeven, maar de systeemschakelaar voor locatie staat uit. |
| Geen kaart, en **Geen Bluetooth-apparaten gezien** onder de kop | Niets aan deze kant blokkeert het zoeken. De node is buiten bereik, uit, of al elders verbonden. |

De uitleg staat in die kaart, niet bij de zoekknop: als je **Zoeken naar Bluetooth-apparaten** tikt nadat je het één keer hebt geweigerd, vraagt Android rechtstreeks opnieuw.

### Verbindingsstatus

Het pictogram **Verbinden** in de navigatiebalk toont de verbindingsstatus met een kleur:

| Pictogram | Status | Beschrijving |
|------|-------|-------------|
| 🟢 | Verbonden | Actieve verbinding met de node. Het label toont het gebruikte transport: Bluetooth, Wi-Fi of USB |
| 🟠 | Verbinden | Bezig met verbinden, het laden van de configuratie en de nodelijst van de node, of opnieuw verbinden na een onderbreking met een aftelling tot de volgende poging |
| 🔴 | Niet verbonden | Geen actieve verbinding, of de app is gestopt met proberen na een fout. Tik op **Verbinden** om het opnieuw te proberen |
| 🟡 | Apparaat slaapt | Een node met energiebesparing heeft zijn Bluetooth-verbinding verbroken om te slapen. De app wacht tot hij wakker wordt en opnieuw verbindt, en faalt niet |

Dit zijn de vier statussen die de app modelleert. "Apparaat slaapt" is normaal bij configuraties met energiebesparing en vereist geen actie.

Tijdens het verbinden toont een statusindicator de huidige verbindingsstatus — tik op **Verbinden stoppen** om de poging te staken:

![Verbindingsstatus bezig met verbinden](../../assets/screenshots/connections_connecting.png)

De statusregel noemt de stap die bezig is: verbinden met de radio, daarna het laden van de configuratie en de nodelijst. Een stap die korter dan een halve seconde duurt, wordt overgeslagen in plaats van even te flitsen. Na een onderbreking telt hij af tot de volgende poging. **Wachten op verbinding** betekent dat iets anders in de app de verbinding gebruikt, zoals een firmware-update via USB; de verbinding start zodra dat klaar is. Wanneer een poging mislukt, staat er een regel onder die zegt waarom:

| Melding | Wat te doen |
|---|---|
| Radio niet gevonden | Zet de node aan en ga dichterbij staan. |
| Kon niet verbinden | Koppel de node los van elke andere app of apparaat. Anders: ga dichterbij, of vergeet de node in je Bluetooth-instellingen en koppel opnieuw. |
| De radio heeft koppelen nodig | Koppel wanneer het systeem erom vraagt, met de pincode op het scherm van de node, of zijn vaste PIN als die is ingesteld. |
| De radio heeft de verbinding geweigerd | Meestal ontbreekt een koppeling: probeer opnieuw en voer de PIN in als daarom gevraagd wordt. |
| Koppelen mislukt | Controleer de PIN en koppel opnieuw. |
| De verbinding is verbroken | Ga dichterbij. De app blijft opnieuw proberen. |
| Bluetooth is uit | Zet het aan. Op Android 11 en ouder noemt de melding ook de locatievoorzieningen, die het zoeken daar nodig heeft. |

De eigen foutmelding van het platform gaat naar het logboek van de app, niet naar de kaart.

Zodra je verbonden bent, toont de verbindingskaart de naam en firmwareversie van de node, de signaalsterkte via Bluetooth, en zijn LoRa-modem-preset en regio, bijvoorbeeld "Long Range - Fast · Verenigde Staten". Een node met eigen modeminstellingen toont **Aangepast** in plaats van de preset. Tik op de presetrij om het scherm LoRa te openen.

Zolang je nog geen node hebt gekozen, staat op de verbindingskaart **Geen apparaat geselecteerd**. Een paneel zonder iets om te tonen zegt dat onder zijn kop, met een hint:

| Paneel | Wat het toont |
|---|---|
| Bluetooth | **Geen Bluetooth-apparaten gezien**, en "Zorg dat je binnen bereik van het apparaat bent." Start een zoekopdracht vanuit de kop. |
| Netwerk | **Geen netwerkapparaten gezien**, en "Zorg dat je op hetzelfde netwerk als het apparaat zit." Alleen getoond zolang er niets is gevonden en **Recente netwerkapparaten** leeg is. **Handmatig apparaat toevoegen…** blijft eronder staan. |
| USB | **Geen USB-apparaten gedetecteerd**, en "Sluit een apparaat aan met een USB-datakabel om via seriële verbinding te gebruiken." In een browser: **Geen seriële apparaten toegevoegd**, met een verwijzing naar **Seriëel apparaat toevoegen…**. |

### Problemen met Bluetooth oplossen

- **Node niet gevonden:** Zet Bluetooth uit en weer aan. Controleer op Android 11 en ouder ook of de systeemlocatievoorzieningen aan staan. Die versies geven zonder die voorzieningen geen zoekresultaten.
- **Bluetooth-zoeken kon niet starten:** Probeer het opnieuw, en zet Bluetooth uit en weer aan als het zich herhaalt.
- **Verbinding valt weg:** Ga dichter bij de node; let op storing.
- **Koppelen mislukt, of koppelen is niet voltooid:** Controleer of de toestemming **Apparaten in de buurt** is verleend, en koppel daarna opnieuw.
- **Koppelen geweigerd:** Vergeet het apparaat in de Bluetooth-instellingen van Android en probeer opnieuw.
- **Geen stabiele verbinding na herhaalde pogingen:** De app is gestopt met opnieuw proberen na drie mislukte handshakes. Een node die hier steeds faalt, crasht meestal bij het opnieuw verbinden. Zet de node uit en weer aan, en tik daarna op het tabblad **Verbinden** erop om een nieuwe poging te starten.

## USB-serieel

USB-verbindingen zijn een bedrade vervanging, handig voor de desktop of wanneer Bluetooth niet beschikbaar is.

### Instellen

1. Verbind je node met je telefoon via een USB-datakabel. Kabels die alleen opladen hebben geen datalijnen, en een node op zo'n kabel verschijnt nooit in de lijst.
2. De app vraagt om USB-toestemming. Tik op **Toestaan**.
3. De verbinding wordt automatisch tot stand gebracht.

> ℹ️ **Opmerking:** USB-verbindingen vereisen OTG-ondersteuning op Android-apparaten.

### Problemen met USB oplossen

- **USB-toestemming geweigerd:** Haal de node eruit en steek hem weer in. Android vraagt bij opnieuw verbinden opnieuw.
- **Geen node in de lijst:** Controleer of de kabel data overbrengt en niet alleen stroom, en of de telefoon OTG ondersteunt.

## TCP/IP (netwerk)

Sommige mesh-nodes ondersteunen Wi-Fi/Ethernet-verbinding, waardoor TCP-verbindingen over je lokale netwerk mogelijk zijn. Zet de node eerst op je netwerk. Verbind via Bluetooth of USB, open **Instellingen → Apparaatconfiguratie → Netwerk**, en zet onder **Wi-Fi-opties** **Wi-Fi ingeschakeld** aan en vul de **SSID** en het **Wachtwoord** in. Het scherm Netwerk verschijnt alleen voor nodes waarvan de hardware Wi-Fi of Ethernet ondersteunt. Zodra de node een adres heeft, kom je terug en verbind je er via het netwerk mee.

### Verbinden via het netwerk

1. Zorg dat de node op hetzelfde lokale netwerk zit als je telefoon of desktop.
2. Kies op het tabblad **Verbinden** **Netwerk** in de transportkiezer.
3. Kies de node op een van twee manieren:
   - **Zoeken naar netwerkapparaten**: zet dit aan om nodes automatisch te vinden die zich op het lokale netwerk aankondigen (mDNS / `_meshtastic._tcp`). Gevonden apparaten verschijnen in de lijst; tik op er een om verbinding te maken.
   - **Handmatig apparaat toevoegen…**: voer het IP-adres (of de hostnaam) en de poort van de node in (standaard: `4403`), of een `ws://`- of `wss://`-URL om via WebSocket te bereiken (hieronder).
4. Eerder gebruikte netwerkadressen worden onthouden onder **Recente netwerkapparaten** voor opnieuw verbinden (houd ingedrukt om er een te verwijderen).

### WebSocket

Een node waarvan de firmware de WebSocket-telefoon-API aanbiedt, antwoordt op `/api/v1/ws`. Uitgebrachte firmware biedt dit nog niet aan. Voer het adres in als URL, zoals `ws://192.168.1.50` of `wss://meshtastic.local:9443`. Het pad staat standaard op `/api/v1/ws`, en de poort gaat in de URL, dus het poortveld wordt niet gebruikt. Nodes gebruiken een zelfondertekend certificaat dat de app niet vertrouwt, dus op Android en desktop verbind je met `ws://`.

Als de node niets heeft op `/api/v1/ws`, zegt de app dat zijn firmware WebSocket-verbindingen nog niet ondersteunt en dat je de firmware moet bijwerken of via TCP moet verbinden. Als hij de verbinding om een andere reden weigert, of het adres een ander pad heeft, zegt de app dat je moet controleren of het pad `/api/v1/ws` is en of de firmware van de node de WebSocket-API heeft. De app weigert een WebSocket-adres op poort `4403`, de TCP-API van de node, en een adres waarvan het schema niet bij de poort past: `ws://` op `443` of `9443`, de poorten waarop de firmware TLS aanbiedt. Adressen die alleen verschillen in de hoofdletters van het schema of de host, of in een standaardpoort (`80` voor `ws://`, `443` voor `wss://`) zijn hetzelfde apparaat.

Netwerkdetectie gebruikt mDNS, wat alleen werkt wanneer zowel je telefoon als de node op hetzelfde subnet zitten. Als de telefoon helemaal niet op Wi-Fi zit, waarschuwt de app dat een netwerkzoekopdracht mogelijk niets vindt. Op Android 17 en nieuwer heeft de app de **toestemming voor het lokale netwerk** nodig om een node op je eigen Wi-Fi uberhaupt te bereiken, niet alleen om hem te vinden, dus het met de hand intypen van het adres omzeilt een geweigerde toestemming niet. Verleen haar via de kaart op het paneel Netwerk, of via het deel **Toestemmingen** van **Instellingen**. Een node op een publiek adres, of die via een VPN wordt bereikt, heeft geen toestemming nodig.

### Wanneer TCP gebruiken

- De node zit op hetzelfde lokale netwerk
- Testen met een gesimuleerde node
- Omgevingen waar Bluetooth last heeft van storing

### Wi-Fi-instelling voor mPWRD-OS

**Instellingen → Wi-Fi-instelling voor mPWRD-OS** is een apart, beperkter hulpmiddel. Het stuurt Wi-Fi-gegevens via Bluetooth naar uitsluitend **mPWRD-OS**-apparaten, met hun eigen protocol. Het configureert geen Wi-Fi op een gewone mesh-node. Het is beschikbaar op Android, desktop en web.

1. Open het scherm en wacht terwijl de app via Bluetooth zoekt, en tik daarna op je apparaat in de lijst. Elke rij toont de naam van het apparaat en de signaalsterkte, en zijn Bluetooth-adres waar het platform dat meldt (Android, en desktop op Linux). Op macOS, iOS en in de browser verbergt het platform het adres, dus kies op naam. Tik op **Opnieuw zoeken** als het apparaat niet in de lijst staat. In een browser opent **Apparaat kiezen** de eigen lijst van de browser.
2. Een link die een apparaat op adres noemt, toont eerst dat adres en de knoppen **Verbinden** en **Annuleren**. Vergelijk het adres met dat op het apparaat, en tik daarna op **Verbinden**. Waar het platform geen adressen meldt, kan de link niet worden gebruikt: het scherm zegt dat, en jij kiest het apparaat zelf.
3. Tik op **Netwerken zoeken**, en kies daarna een netwerk uit **Beschikbare netwerken**, of zet **Verborgen netwerk** aan en typ de naam in **Netwerknaam (SSID)**.
4. Voer het **Wachtwoord** in en tik op **Toepassen**.
Wanneer het apparaat zich bij het netwerk voegt, toont het scherm **Apparaat verbonden** met zijn **IP-adres** (**IP niet beschikbaar** wanneer het er geen meldde), en een kaart **Apparaatinstelling voltooien** met de standaardinlog en een knop **SSH-client openen**. Log in via SSH om de standaardgebruikersnaam en het standaardwachtwoord te wijzigen.

Als het zoeken **Geen netwerken gevonden** meldt of helemaal mislukt, ga dan dichter bij het apparaat staan en zoek opnieuw. Als **Wi-Fi-configuratie toepassen mislukt** verschijnt, controleer dan het wachtwoord en probeer opnieuw.

## Na je eerste verbinding

Verbonden zijn is niet hetzelfde als kunnen zenden.

Een node verlaat de fabriek zonder ingestelde LoRa-regio, en zendt niet totdat je er een instelt. De eerste keer dat je zo'n node verbindt, opent de app een begeleide installatie, en het tabblad **Verbinden** toont een kaart **Stel je regio in** die haar opnieuw opent. De installatie opent met een inleiding (**Volgende**, of **Nu niet** om te stoppen) en leidt je langs vier keuzes voordat er een overzicht komt:

1. **Regio.** Zoek in de lijst naar de regio waarin je bent. De app stelt de regio voor die past bij je taal- en regio-instellingen; bevestig hem of kies een andere. **Volgende** blijft niet beschikbaar totdat er een regio is gekozen.
2. **Preset.** De modem-preset bepaalt het bereik en de snelheid van het mesh, en iedereen in een mesh gebruikt dezelfde. **Opslaan** schrijft de regio en de preset samen weg. Op firmware ouder dan 2.8 herstart de node na het opslaan, en gaat de installatie verder zodra hij opnieuw verbinding maakt.
3. **Naam.** Voer de namen in die andere mensen zien in hun nodelijsten en op hun kaarten. Op firmware die het aanbiedt, heeft de pagina ook een **Statusbericht**. **Opslaan** schrijft de namen weg, en **Overslaan** gaat verder zonder op te slaan. Vergunde operators slaan deze pagina over.
4. **Mesh in de buurt.** Op een node met de module [Mesh-baken](discovery#mesh-baken) zet je **Naar bakens luisteren** aan om uitnodigingen van meshes in de buurt te ontvangen, en tik daarna op **Deelnemen** of **Kanaal toevoegen** bij een mesh die je hebt gehoord.

De installatie schrijft alleen naar de node waarmee je verbonden bent, en alleen zolang die verbinding standhoudt. Als je de installatie sluit, opent de app hem voor die node niet opnieuw uit zichzelf. Zodra de regio is ingesteld, wordt de kaart niet meer getoond. Het scherm **Instellingen** heeft een rij voor je eigen node die **Radio instellen** leest zolang de regio niet is ingesteld en daarna **Radio-instellingen bewerken**.

Zodra de regio is ingesteld, waarschuwt het tabblad je ook als de node alleen kan ontvangen: een kaart **Zenden is uitgeschakeld**, met de tekst "Dit apparaat kan ontvangen, maar stuurt niets via LoRa." Tik erop om het scherm LoRa te openen en zet **Zenden ingeschakeld** weer aan. Een niet-ingestelde regio stopt de node al met zenden, dus de app noemt dat eerst en houdt de zendkaart achter totdat je een regio hebt ingesteld.

Deze kaarten verschijnen alleen voor de node waarmee je bent verbonden wanneer die niet in de beheerde modus staat en zijn instellingen schrijfbaar zijn.

Voor meer informatie, zie [Instellingen — Radio & gebruiker](settings-radio-user#lora-configuratie).

### Transparante modus

Een node in transparante modus is de radio voor een ander programma, zoals meshtasticd. Die stuurt ruwe LoRa-frames door naar dat programma en doet verder niets, dus berichten, posities, nodeupdates en beheer op afstand werken niet vanuit de app.

Wanneer je verbinding maakt met een node waarop transparante modus aanstaat, toont de app een melding met twee keuzes:

- **Uitzetten** wist de transparante modus en laat elke andere LoRa-instelling zoals die was. Dit stopt elke host die de node als zijn radio gebruikt. De app meldt succes zodra de node bevestigt dat de instelling uit is. Als de node nog meldt dat hij aan staat, of niet antwoordt, zegt de melding dat en biedt **Opnieuw proberen** aan.
- **Aanlaten** sluit de melding. Een kaart **Transparante modus is aan** blijft het hele verbindingsmoment op het tabblad **Verbindingen** staan; tik erop om de melding opnieuw te openen. De melding komt ook terug de volgende keer dat je met de node verbinding maakt.

Zolang de transparante modus aan staat, wordt het berichtenveld vervangen door een regel die zegt dat verzenden uit staat, en wordt een opnieuw verzenden of een reactie geweigerd met dezelfde reden. Een antwoord dat je typt in een berichtmelding wordt ook geweigerd, en een melding zegt waarom.

Je kunt de instelling ook wijzigen op **Instellingen → LoRa**, op de kaart **Geavanceerd**, voor de node waarmee je bent verbonden. Uitzetten daar wordt op dezelfde manier bevestigd: de melding leest de instelling terug en meldt het resultaat. Aanzetten wordt ook bevestigd: het opslaan is klaar zodra de node meldt dat de transparante modus aan staat. Firmware die de transparante modus niet ondersteunt, negeert de instelling, en het opslaan meldt dat.

Als je kanalen vervangt via een link of QR-code, of een configuratiebestand importeert, blijft de transparante modus op de node zoals die is.

## Adaptieve meldingen

Op Android 16 en nieuwer heeft **Instellingen** een rij **Adaptieve meldingen** net boven het infogedeelte (naast het beheer van meldingen van de app). Die zet één ding dat je kiest in de statusbalk en de servicemelding:

- **Mesh-status:** alles over je node — de verbinding, hoeveel nodes online zijn, ongelezen berichten, batterij, uptime, kanaalbelasting en zendtijd, verkeer (verzonden, ontvangen, slecht, duplicaten, doorgestuurd), ruisniveau en de belasting van de hardware: processor (CPU), RAM, flash, PSRAM en Wi-Fi-signaalsterkte (wat de node ook rapporteert). De statusbalk toont de nodes die online zijn, zoals `5/12`.
- **Een node volgen:** de batterij, het signaal, de rol, kanaalbelasting en zendtijd, het verkeer en de belasting van processor en geheugen van de gekozen node (wat die laatst heeft verzonden), wanneer hij het laatst is gehoord, zijn hops en zijn afstand tot je node. De statusbalk toont zijn batterij, of hoe lang geleden hij is gehoord wanneer hij geen batterij meldt. Kies de node uit een lijst met eerst favorieten, dan de laatst gehoorde, of zoek hem op naam.

Tik op de rij om er een te starten, naar de andere te wisselen, of te stoppen. Er draait er maar één tegelijk, en hij staat uit totdat je hem start. Op de details van een node start **Volgen in adaptieve meldingen** direct het volgen van die node.

Terwijl er een draait, zegt de rij wat hij toont en heeft een knop **Stoppen**, en de servicemelding zelf heeft een actie **Adaptieve meldingen stoppen**. Beide beëindigen hem en laten de radio verbonden; de melding keert terug naar de gebruikelijke verbindingsstatus en mesh-statistieken.

Een onderbroken verbinding laat hem doorlopen en toont de verbindingsstatus totdat de node terug is. Verbreken, van node wisselen, of de gevolgde node verwijderen of negeren stopt hem. Als de rij zegt dat adaptieve meldingen voor de app zijn uitgeschakeld, toont Android het als een gewone melding totdat je ze in de systeeminstellingen toestaat.

## Gedrag bij opnieuw verbinden

De app verbindt bij het opstarten opnieuw met de laatst gekozen node. Je kunt op elk moment van transport wisselen via het tabblad **Verbinden**.

Een node bedient één WebSocket-verbinding tegelijk. Wanneer een andere app die overneemt ("Een andere app heeft de WebSocket-verbinding van deze radio overgenomen"), of de node sluit hem na een bericht dat te groot was, verbindt de app niet vanzelf opnieuw, ook niet wanneer het netwerk terugkomt. Verbind opnieuw vanaf het tabblad **Verbinden** om hem terug te nemen.

Om de verbinding te verbreken, tik op de knop verbreken op het tabblad **Verbinden**:

![Verbinding met de node verbreken](../../assets/screenshots/connections_disconnect.png)

## Snelinstellingstegel

Op Android kun je een tegel **MT_SW_APP** aan Snelle instellingen toevoegen: trek het meldingenpaneel omlaag, tik op de bewerkingsknop (potlood) en sleep de tegel op zijn plek.

- **Verbonden** - de tegel staat aan en toont de korte naam van je node. Tik erop om te verbreken, hetzelfde als de knop verbreken op het tabblad **Verbinden**.
- **Verbinden** - de tegel staat aan en zegt "Verbinden". Tik erop om te annuleren.
- **Niet verbonden** of **Apparaat slaapt** - de tegel staat uit. Tik erop om opnieuw te verbinden met de node die je het laatst koos.
- **Geen apparaat geselecteerd** - tik op de tegel om het tabblad **Verbinden** te openen en een node te kiezen.

Verbreken vergeet de gekozen node, dus na een verbreking opent de tegel het tabblad **Verbinden**. Als Android de app niet toestaat op de achtergrond opnieuw te verbinden, opent de tegel in plaats daarvan de app, en begint de verbinding vanaf daar. Op een vergrendelde telefoon vraagt de tegel eerst om ontgrendelen.

## Desktopverbindingen

Op de desktop (Linux/macOS/Windows) ondersteunt de app:
- **Bluetooth (BLE)** — via de bibliotheek Kable; werkt op macOS, Linux en Windows
- **USB-serieel** — de belangrijkste bedrade verbindingsmethode
- **TCP/IP** — voor nodes die via het netwerk verbonden zijn, of [WebSocket](#websocket) met een `ws://`-URL

Zie [Desktop-app](desktop) voor platformspecifieke details en sneltoetsen.

## Webverbindingen

De webapp bereikt een radio via de eigen Bluetooth- en seriële API's van de browser, en via [WebSocket](#websocket) op het netwerk, dus wat hij aanbiedt hangt af van de browser:

| Transport | Werkt in |
|---|---|
| Bluetooth | Chrome, Edge en Opera op Windows, macOS, ChromeOS en Android. Chrome op Linux heeft `chrome://flags/#enable-experimental-web-platform-features` nodig. |
| USB-serieel | Chrome, Edge en Opera op een computer. |
| Netwerk | Elke browser, naar een node die de WebSocket-telefoon-API aanbiedt. Een browser kan de TCP-verbinding op poort `4403` niet openen. |

De kiezer toont alleen de transporten die deze browser heeft, en een kaart noemt wat ontbreekt en welke browsers het hebben. Firefox en Safari hebben geen Bluetooth en geen serieel, dus zij bieden alleen **Netwerk** aan.

- **Bluetooth:** **Zoeken naar Bluetooth-apparaten** opent de apparatenkiezer van de browser. Het kiezen van een node daar is de selectie, en de app verbindt meteen. Een node die moet koppelen laat het systeem om zijn PIN vragen, die op het scherm van de node staat of zijn vaste PIN.
- **USB-serieel:** de browser toont alleen de poorten die je deze site hebt toegestaan te gebruiken, dus een aangesloten node verschijnt niet vanzelf. **Seriëel apparaat toevoegen…** opent de poortenkiezer van de browser, gefilterd op de USB-seriële chips en borden die mesh-nodes gebruiken, en verbindt met de poort die je kiest. **Alle seriële poorten tonen…** opent hem ongefilterd. Een bekend bord toont zich met naam, zoals RAK4631, en andere poorten met hun chip- of USB-ID.
- **Netwerk:** **Handmatig apparaat toevoegen…** neemt een `ws://`- of `wss://`-URL, of een kale host. Een kale host op poort `443` of `9443`, de poorten waarop de firmware TLS aanbiedt, verbindt met `wss://`, en op poort `80` met `ws://`; op elke andere poort gebruikt hij `wss://` wanneer de pagina zelf via `https://` is geopend en anders `ws://`. Op meshtasticd gebruik je poort `9443`: de gewone `HTTPPort` luistert alleen op de node zelf, tenzij `HTTPBindAll` is ingesteld. Een IPv6-adres gaat tussen haakjes, zoals `[fd00::1]`. Er is geen netwerkzoekopdracht in een browser. Een `wss://`-adres vereist dat het certificaat van de node eerst is geaccepteerd: open `https://` en het adres en de poort van de node in een tabblad, zoals `https://192.168.1.50:9443`, en accepteer de waarschuwing. Chrome vraagt de eerste keer dat een pagina die via `https://` is geopend een node bereikt, toegang tot het lokale netwerk toe te staan; sommige browsers blokkeren een `ws://`-adres vanaf zo'n pagina, dus gebruik daar `wss://`. Een browser vertelt de pagina niet waarom een WebSocket is mislukt, dus de melding van de app somt op wat je moet controleren voor het adres dat hij probeerde.

## Gerelateerde onderwerpen

- [Aan de slag](onboarding) — installatie bij de eerste start en toestemmingen
- [Instellingen — Radio & gebruiker](settings-radio-user) — Bluetooth-, regio- en netwerkconfiguratie
- [Berichten & kanalen](messages-and-channels) — stuur je eerste bericht zodra de node verbonden is
- [Nodes](nodes) — zie wie er verder in je mesh zit
- [Desktop-app](desktop) — verbindingsdetails specifiek voor de desktop
- [Ondersteunde apparaten](https://meshtastic.org/docs/hardware/devices) — volledige lijst met compatibele nodes op meshtastic.org
