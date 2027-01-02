---
title: Firmware-updates
parent: Gebruikershandleiding
nav_order: 13
last_updated: 2026-12-18
description: Werk de firmware van je knooppunt bij via Bluetooth, Wi-Fi of USB — OTA-proces, versiekanalen, controles vooraf en herstel.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Firmware-updates

Houd je mesh-knooppunt bijgewerkt met de nieuwste firmware voor nieuwe functies, bugfixes en beveiligingsverbeteringen.

## Controleren op updates

1. Open **Instellingen** voor het verbonden knooppunt en tik onder **Geavanceerd** op **Firmware-update**. Het item verschijnt alleen voor knooppunten die OTA ondersteunen.
2. Het scherm opent met een kaart voor je radio: de foto en naam, de firmware die hij draait, en hoe de gekozen release zich verhoudt: **Up-to-date**, **Versie X is beschikbaar**, of **Versie X is ouder dan deze firmware** wanneer installeren de radio zou terugzetten. **Geavanceerd** op de kaart toont het PlatformIO-doel en de architectuur, voor ondersteuning.
3. Kies onder de kaart een releasekanaal. De releasenotities van de gekozen release staan onder de knop **Bijwerken**. Een nieuwere versie staat meteen bovenaan en is standaard gekozen, ook bij MT_SW_FIRMWARE, en nieuwe borden van een release verschijnen in de lijst zonder app-update.

![De radiokaart met een beschikbare update](../../assets/screenshots/firmware_radio_card.png)

De app laat je ook weten wanneer het verbonden knooppunt achterloopt op de laatste stabiele release. Het tabblad **Verbinden** toont een kaart **Firmware-update beschikbaar** met de geïnstalleerde en de stabiele versie, en een melding zegt hetzelfde één keer per knooppunt en release. De knop leest **Bijwerken** wanneer de app het knooppunt via de huidige verbinding kan bijwerken, en opent het scherm Firmware-update met de stabiele release geselecteerd. Hij leest **Open MT_SW_APP Flasher** wanneer de app dat niet kan.

## Updatemethoden

Het scherm Firmware-update kiest de methode op basis van hoe het knooppunt verbonden is. De knop **Bijwerken** heeft het pictogram van de methode: Bluetooth, Wi-Fi of USB.

| Verbinding | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Netwerk | — | Wi-Fi OTA | — |
| USB | USB-bestandsoverdracht | — | USB-bestandsoverdracht |

Waar de tabel geen methode heeft, meldt het scherm dat firmware-updates via deze verbinding niet worden ondersteund. Verbind op een andere manier, of gebruik de [Web Flasher](https://flasher.meshtastic.org).

### OTA (Over-The-Air) via Bluetooth

De meest gebruikte updatemethode voor Android-gebruikers:

> ⚠️ **Waarschuwing:** Een onderbroken firmware-update kan ervoor zorgen dat het knooppunt niet meer opstart. Houd de telefoon of computer in de buurt en beide apparaten ingeschakeld tot de update is voltooid.

1. Zorg dat je knooppunt via Bluetooth is verbonden.
2. Ga naar het scherm Firmware-update.
3. Kies **Stabiel**, **Alpha**, **Nightly** of **Lokaal bestand** en selecteer daarna de gewenste firmwareversie.
4. Controleer de lijst **Voordat je bijwerkt, zorg dat:** boven de knop: de radio is opgeladen of aangesloten, je telefoon of computer blijft dichtbij, en de app blijft open tot de update klaar is. Via Wi-Fi luidt de tweede regel „je telefoon of computer en het apparaat blijven op hetzelfde netwerk”, via USB „de kabel blijft aangesloten”.
5. Tik op **Bijwerken**. De update start meteen. Met **Apparaat wissen tijdens update** aan vraagt **Wissen en bijwerken?** eerst. Bij **Lokaal bestand** leest de knop **Lokaal bestand selecteren** en opent de bestandskiezer.
6. Wacht tot de update klaar is. Het scherm noemt de stap waarin het zit: **Radio wordt klaargemaakt**, **Firmware wordt verzonden**, dan **Radio wordt opnieuw gestart**. Terwijl de app met de radio praat, toont **Details** wat er op dat moment gebeurt.

![De checklist boven de knop Bijwerken](../../assets/screenshots/firmware_checklist.png)

![Firmware wordt verzonden, met de voortgang van de overdracht](../../assets/screenshots/firmware_sending.png)

Terwijl de update wordt gedownload, verwerkt, verzonden of gecontroleerd, blijft het scherm aan. Tijdens een update, inclusief de bootloader-controle, vraagt de systeemknop terug of het gebaar en de pijl in de bovenbalk om **Update stoppen?** met **Stoppen** en **Doorgaan**. Een knooppunt dat midden in een update zit, blijft in updatemodus tot je de update afrondt of herstelt. Je kunt ook op **Speel Chirpy Hop** tikken om een kort hardloopspel te spelen: tik om te springen, veeg omlaag om te bukken. De voortgang van de update blijft zichtbaar boven het spel; met terug keer je naar het updatescherm. Wanneer de update klaar is of mislukt, stopt het spel en biedt het **Terug naar update**. Je beste score wordt op dit apparaat bewaard.

![Firmware controleert op updates](../../assets/screenshots/firmware_checking.png)

Sommige borden worden geleverd met een bootloader die geen Bluetooth-update kan verwerken. Voor deze verschijnt op het scherm vóór je begint een waarschuwingskaart, met waar mogelijk een tip voor het bord. **Niet meer tonen voor dit apparaat** verbergt die voor dat knooppunt. Wanneer een standaard nRF-bootloader de snelheid van de upload beperkt, meldt het scherm dit tijdens de upload en nogmaals op het successcherm, met een link naar de Meshtastic nRF52 Bootloader, die Bluetooth-updates veel sneller maakt.

#### Apparaat wissen tijdens update

Waar de app het aanbiedt, verschijnt boven de updateknop een schakelaar **Apparaat wissen tijdens update**. Het is een opt-in per update en wordt nooit onthouden.

| Methode | Wat wissen doet |
|---|---|
| BLE / Wi-Fi OTA | Zet het apparaat terug naar de fabrieksinstellingen zodra de update is geverifieerd. Alle instellingen en Bluetooth-koppelingen worden verwijderd. |
| USB | Wist het volledige flashgeheugen van het apparaat en installeert daarna de gekozen firmware helemaal opnieuw. |

Dit wordt niet aangeboden voor een lokaal firmwarebestand of tijdens een herstelupdate; het USB-wissen volgt de onderhoudsreeks hieronder (Android en desktop). Via USB wordt het alleen aangeboden voor nRF52- en RP2040-knooppunten, en wanneer de app een apparaat niet veilig kan wissen, staat de schakelaar uitgeschakeld met de reden. Daarna moet het apparaat — en opnieuw koppelen — opnieuw worden ingesteld.

### Onbekende hardware: het soort kiezen

Wanneer de app niet kan bepalen wat voor hardware het is (een zelfgemaakt bord / PRIVATE_HW, of een poort of apparaat gekozen zonder verbinding), toont het updatescherm de knoppen **ESP32**, **nRF52** en **RP2040**. De keuze bepaalt welk installatieprogramma wordt gebruikt; daarna kies je je eigen bestand. Een soort dat via de huidige verbinding niet kan worden geflasht, is grijs. Alle versies (kabel waar het systeem dit ondersteunt). Zonder verbinding verschijnen de knoppen pas nadat je **Niet op de lijst (DIY of anders)** hebt gekozen aan het einde van de modellijst. De vraag en dat item verschijnen alleen bij het lokale bestand, omdat er voor zo'n bord niets te downloaden valt.

### ESP32 via Bluetooth zonder verbinding met de app

Een werkende ESP32 die niet met de app is verbonden, kan worden gekozen in de Bluetooth-apparatenlijst (tabblad „Ander apparaat”), met zijn model opgegeven, en worden geflasht met een bestand. De app stuurt het apparaat dan direct het OTA-modusbevel en schrijft het bestand via Bluetooth.

Dit werkt alleen als het apparaat al een OTA-partitie heeft (dit hangt af van hoe het is geïnstalleerd; de app kan dat niet veranderen). Zonder die partitie weigert het apparaat en wordt er niets veranderd. Het werkt ook niet op een apparaat met beheerde modus ingeschakeld. Heeft het geen OTA-partitie, verbind het apparaat dan met een kabel en voer in de app een volledige installatie uit (fabrieks-/volledig bestand, ook je eigen volledige bestand uit onze distributie). Een volledige installatie wist instellingen, kanalen en sleutels, dus sla eerst een back-up van je gegevens op. Daarna is de OTA-partitie er wel.

### OTA via Wi-Fi (via het netwerk verbonden ESP32)

Wanneer een ESP32-knooppunt via het netwerk in plaats van Bluetooth is verbonden, biedt de app **Wi-Fi OTA** aan, die dezelfde update via TCP verzendt:

1. Verbind met het knooppunt via het netwerk (zie [Verbindingen](connections)).
2. Open het scherm Firmware-update en kies een versie.
3. Tik op **Bijwerken**. Houd het knooppunt en je telefoon of computer de hele overdracht op hetzelfde netwerk.

Wi-Fi OTA installeert het ESP32-app-image, een `.bin`-bestand, in plaats van de `.uf2` die bij een USB-update wordt gebruikt. De app kiest het juiste bestand uit de release voor je.

#### Eerste keer op een ESP32 met MT_SW-firmware: het volledige bestand (`-full.bin`)

Bijwerken via de lucht (OTA) vanuit deze app werkt op een ESP32 pas nadat je één keer een speciaal volledig bestand (`-full.bin`) hebt geflasht.

- Flash dat bestand vanaf een webpagina: de originele webflasher of een andere. Flashen vanuit deze app werkt niet.
- **Waarschuwing:** het bestand wist alle instellingen van het apparaat. Maak eerst een back-up van de instellingen, flash het bestand, en herstel daarna de instellingen.
- Daarna werkt elke volgende update via Wi-Fi vanuit deze app.
- Als je de originele firmware al met de webflasher hebt geflasht en de wis-optie hebt gebruikt, is dat geregeld en kun je meteen bijwerken.
- Heb je een `-full.bin` nodig voor je apparaat, vraag dan het MT_SW-team en vertel welke hardware je hebt.

Dezelfde informatie staat op het scherm Firmware-update wanneer je **Lokaal bestand** kiest voor een ESP32.

### ESP32 via USB (Android en desktop)

**Keuze en hulpmiddelen:** „Software-update” of „Volledige installatie”; geavanceerde instellingen zitten achter het tandwiel.

**ESP32-hulpmiddelen (Android en desktop).** Automatische back-up van instellingen vóór het flashen (kan worden uitgeschakeld), controle of het bestand in de partitie past, volledige geheugen-back-up naar een bestand, chipinformatie en een seriële monitor. Niet op een apparaat getest. Back-ups bevatten de sleutels van het apparaat, deel ze niet.

**Meer ESP32-USB-opties.** Achter het ESP32-tandwiel: gecomprimeerd uploaden (standaard aan), snelheid tot 921600, vaste adressen voor extra bestanden en geheugen wissen met bevestiging. De flashgrootte wordt uit de chip gelezen. Niet op een apparaat getest.

**Schone installatie vanuit een release via USB.** Met volledige installatie aan downloadt de app zelf het .factory.bin van het apparaat. Niet op een apparaat getest.

Verbind het apparaat met een kabel en maak verbinding via USB. Een gewoon applicatiebestand schrijft alleen de applicatie. Fabrieks- en volledige bestanden vereisen „Volledige installatie”. Geavanceerde modus staat een adres, meer bestanden, het wissen van het flashgeheugen (alleen volledige installatie) en sneller schrijven toe. iPhone/iPad staan dit niet toe.

### Update via USB in de app

Wanneer je nRF52- of RP2040-knooppunt via **USB/seriële poort** (in plaats van Bluetooth) is verbonden, biedt het scherm Firmware-update **USB-bestandsoverdracht**. De app zet het apparaat in de updatemodus en toont daarna **Update via USB** als genummerde stappen: de eerste, de radio in updatemodus zetten, is al gedaan, en **Kies schijf** vraagt om de schijf van het apparaat, waarna de app het `.uf2`-bestand erop schrijft. Op desktop heet die stap **Firmware opslaan** en slaat het bestand op via een bestandskiezer. Deze optie verschijnt alleen bij een USB/seriële verbinding. Ze is niet beschikbaar via Bluetooth, en ESP32-knooppunten hebben in de app geen USB-updatepad.

![Update via USB als genummerde stappen, zoals desktop ze toont](../../assets/screenshots/firmware_usb_steps.png)

De webapp voert dezelfde update uit via Web Serial: hij start het knooppunt opnieuw in DFU-modus en slaat het `.uf2`-bestand op via het opslagvenster van de browser; kies daar de DFU-schijf van het knooppunt. Waar de browser geen opslagvenster heeft, komt het bestand als download binnen, en is de update pas klaar wanneer je het naar die schijf kopieert. Het is de enige update die de webapp aanbiedt; Bluetooth-updates en ESP32-knooppunten vereisen de Android- of desktopapp, of de [Web Flasher](https://flasher.meshtastic.org). De releaselijst wordt alleen gedownload op sites die de firmware-host toestaat, dus een zelf gehoste kopie van de webapp werkt bij met een lokaal bestand.

Een door de leverancier geleverde nRF-bootloader als `.zip` (bijv. RAK WisBlock RAK4631) kan niet naar de schijf worden gekopieerd. Gebruik de bootloader-upgrade van de app, of flash het `.zip` met een seriële DFU-tool zoals `adafruit-nrfutil`. Een bootloader als `update-....uf2` **kan** wel worden geïnstalleerd door hem naar de schijf te kopiëren; zo werkt ook de eigen bootloader-upgrade van de app. De app toont een tip wanneer alleen de seriële route van toepassing is.

### Fabrieksreset en bootloader-upgrade

Via een **USB/seriële** verbinding kunnen nRF52- en RP2040-apparaten als onderdeel van een update worden gewist — dat is de eerder op deze pagina beschreven opt-in **Apparaat wissen tijdens update**. nRF52-apparaten bieden daarnaast **Bootloader upgraden** aan waar voor het bord een bijgewerkte bootloader is gepubliceerd; RP2040-apparaten gebruiken geen Adafruit-bootloader en zien deze optie nooit. De upgrade installeert de [Meshtastic nRF52 Bootloader](https://github.com/meshtastic/nRF52_Bootloader)-release die op de kaart staat.

Beide werken op Android en desktop (op desktop kies je de map van de apparaatschijf). iPhone/iPad hebben ze niet — gebruik op een computer de [Web Flasher](https://flasher.meshtastic.org).

Kies vóór beide een firmwareversie: de app verbergt beide totdat een release is gekozen, omdat de firmware opnieuw wordt geïnstalleerd nadat het apparaat is gewist of de nieuwe bootloader is geschreven.

Zowel een USB-wissing als een bootloader-upgrade schrijft twee bestanden achter elkaar, dus je wordt twee keer gevraagd de updateschijf van het apparaat te kiezen: één keer voor het wis- of bootloader-image, dan nog eens voor de firmware. Elke ronde toont zijn genummerde stappen. Een wissing start zodra je op **Kies schijf** tikt en de schijf kiest; een bootloader-upgrade toont eerst de geïnstalleerde en de nieuwste versie, en er wordt niets geschreven tot je op **Bootloader installeren** tikt. **Overslaan** installeert de firmware opnieuw zonder die bootloader.

De app leest `INFO_UF2.TXT` van de gekozen schijf om te bevestigen dat het echt de updateschijf van het apparaat is en om het bord te herkennen voordat er iets wordt geschreven.

Bij een bootloader-upgrade leest de app ook de geïnstalleerde bootloaderversie uit `INFO_UF2.TXT` en toont die naast de nieuwste release, voordat er iets wordt geschreven. Wanneer de draaiende firmware zijn bootloader niet meldt, verschijnt de geïnstalleerde versie pas zodra het apparaat opnieuw in updatemodus is gestart. Als de twee overeenkomen, blijft de bootloader zoals hij is: tik op **Volgende** om de firmware opnieuw te installeren. Anders kies je **Bootloader installeren** om hem te schrijven, of **Overslaan** om de firmware opnieuw te installeren zonder iets te veranderen.

![De geïnstalleerde en de nieuwste bootloader voordat er iets wordt geschreven](../../assets/screenshots/firmware_bootloader_review.png)

Op nRF52 moet de app vóór het starten al weten welke Bluetooth-stack je apparaat gebruikt, omdat hij de bootloader pas kan lezen nadat het apparaat opnieuw is opgestart. Kan hij de stack niet bevestigen, dan weigert hij te wissen en verwijst hij je naar de [Web Flasher](https://flasher.meshtastic.org). In de Web Flasher kan het kiezen van de verkeerde Bluetooth-stack een knooppunt alleen nog met een hardwareprogrammer herstelbaar maken.

Zodra de schijf leesbaar is, hangt het wissen van een nRF52-apparaat af van zijn bootloader:

- **Nieuwere bootloaders wissen zichzelf.** Een bootloader die fabrieksreset-ondersteuning adverteert in `INFO_UF2.TXT` (OTAFIX 2.4 en nieuwer) accepteert één, voor elk bord gelijk wiskbestand. De bootloader wist je instellingen, kanalen, sleutels en de opgeslagen knooppuntlijst zelf, laat de geïnstalleerde firmware staan en komt een of twee seconden later terug als updateschijf voor het firmwarebestand. Op dit pad is er geen Bluetooth-stackkeuze die fout kan gaan.
- **Oudere bootloaders hebben een wissing specifiek voor de Bluetooth-stack nodig.** Hierbij schrijft de app een klein wisprogramma dat past bij de Bluetooth-stack van je apparaat, en start het via de seriële poort. Meldt de schijf een andere stack dan verwacht, dan weigert de app in plaats van te raden.

De app kiest het pad op basis van wat de schijf meldt; jij kiest het niet.

Net als via Bluetooth vraagt **Bootloader upgraden** welke bootloader je wilt installeren (zie hieronder) en wat je terug wilt zetten: **je eigen .uf2-bestand** of de officiële release, die alleen wordt geschreven als je die kiest, na een waarschuwing.

### Bootloaderversie en upgrade via Bluetooth

Een nRF52-knooppunt met firmware die zijn bootloaderversie meldt, toont die terwijl hij draait. De apparaatkaart op het firmwarescherm toont dan een rij **Bootloader** met de nieuwste release ernaast, bij elke verbinding. Elke bootloader vóór 2.6.0 meldt dezelfde waarde, dus die tonen **Bootloader: ouder dan 2.6.0**. Een knooppunt dat geen versie meldt, toont geen rij.

De knop **Bootloader upgraden** via Bluetooth verschijnt wanneer al deze punten gelden:

- het knooppunt is via Bluetooth verbonden

Nadat je op de knop tikt, kies je **welke bootloader** je wilt installeren:

- **Nieuwste versie** (standaard). Heeft het apparaat die al, dan wordt er niets geschreven.
- **Andere versie**, ook oudere, uit de releaselijst die van internet wordt gelezen; de download wordt gecontroleerd op zijn checksum.
- **Eigen bootloaderbestand**: `.zip` via Bluetooth, `.uf2` via USB.

Het laatst gedownloade bootloaderpakket blijft in de app: hetzelfde pakket kan opnieuw worden geïnstalleerd zonder internet, en de versielijst van de laatste download blijft beschikbaar. De originele firmware wordt nog steeds van internet gedownload.

Op het updatescherm bewaart **Opgeslagen bootloaders** pakketten voor maximaal 5 modellen (één versie per model) voor plekken zonder internet. Een opgeslagen pakket wordt automatisch gebruikt. Wanneer er een nieuwere versie uitkomt, downloadt **Bijwerken** deze voor de opgeslagen modellen, **Vervangen** wisselt een model voor een ander, en **Verwijderen** maakt ruimte vrij. Breng je eigen firmwarebestand mee.

Bij het opslaan kies je het **model en de versie**. Wanneer er een nieuwere uitkomt, vraagt het updatescherm of je die voor alle opgeslagen modellen wilt downloaden, voor één, of nu niet. **Bootloader handmatig** (een zelfgemaakt nRF52-bord of een bord zonder bekend model) laat je een model en versie kiezen, eenmaal downloaden of opslaan, en installeren met je eigen firmwarebestand. De modelnaam wordt dan niet gecontroleerd: een verkeerde keuze kan het apparaat onbruikbaar maken.

**nRF via kabel** (Android en desktop): bij een nRF52-apparaat, verbonden of gekozen uit de lijst, biedt het updatescherm **Bootloader bijwerken** en **Wissen** (alleen wissen, of wissen en firmware installeren). De app zet het apparaat zelf in updatemodus (verbonden, of gekozen uit de poortlijst); verschijnt er geen schijf, druk dan twee keer op RESET. Kies daarna de schijf. Via Bluetooth kan een bootloader ook worden geïnstalleerd op een apparaat dat zonder verbinding is gekozen (**Bootloader bijwerken**).

**nRF52-wissing via Bluetooth (alle versies).** De knop **Wissen** werkt ook via Bluetooth, ook op iPhone/iPad en zonder internet: de app stuurt zijn eigen kleine programma, dat instellingen, kanalen, sleutels, de knooppuntlijst en koppelingen op een nRF52840 wist, waarna de firmware wordt geïnstalleerd of het apparaat in updatemodus blijft. De bootloader wordt niet aangeraakt; het externe geheugen wordt niet gewist. Vóór elke wissing (ook via kabel) vraagt de app nog een keer en moet je een vakje aanvinken. Niet op een apparaat getest.

Update: een apparaat dat opnieuw start tijdens het schrijven naar de schijf wordt niet meer als fout gemeld; een tip om de USB-kabel los te koppelen tijdens een bootloader-update. Luchtkwaliteit: VOC- en NOx-indexen.

Tot 5 officiële firmwarereleases kunnen onder het tandwiel op het updatescherm voor op locatie worden opgeslagen; via kabel biedt de app aan de firmware na de bootloader te installeren.

Wiskbestanden worden opgeslagen met de bootloaders onder het tandwiel.

Het scherm heeft één knop **Bootloader bijwerken**; een model en versie handmatig kiezen opent vanuit het venster daarvan (meteen via Bluetooth). **Wissen** is grijs wanneer het niet kan worden gebruikt.

Via Bluetooth herstart de knop **Bootloader bijwerken** het apparaat zelf in updatemodus (alle versies).

Opgeslagen bootloaders openen via het **tandwiel** in de bovenbalk van het updatescherm, bij elk apparaat (ook ESP32) of zonder apparaat.

**Waarschuwing:** een verkeerde, beschadigde of oudere bootloader kan het apparaat permanent onbruikbaar maken. Een andere versie of een eigen bestand vereist „Ik begrijp het risico”. De app kan niet controleren of jouw eigen bestand bij het bord past.

De app vraagt ook wat er na de bootloader moet worden geïnstalleerd: **je eigen OTA-.zip-bestand** of de originele release. De originele wordt alleen geïnstalleerd wanneer je die kiest, na een waarschuwing dat andere firmware (bijv. MT_SW_FIRMWARE) een aantal functies zou verliezen. Draait het apparaat firmware die nieuwer is dan de officiële, dan wordt alleen je eigen bestand aangeboden.

Haal de USB-kabel los voordat je begint. Met een kabel aangesloten verschijnt de nieuwe bootloader als updateschijf, niet via Bluetooth, en kan de app de firmware niet sturen.

De app stuurt de nieuwe bootloader via Bluetooth en installeert daarna je bestand of de originele release, omdat het schrijven van de bootloader die wist. De hele upgrade duurt ongeveer 10 minuten. Daarna toont de rij **Bootloader** de nieuwste release.

Voordat er wordt geschreven, controleert de app de download en leest de app de boardnaam uit de bootloader. Faalt de controle van het pakket, dan wordt er niets geschreven. Via Bluetooth werkt de upgrade alleen op een bootloader die Legacy DFU gebruikt. Bij elke andere stopt de update zonder iets te schrijven, en probeert de app het knooppunt terug te zetten naar zijn firmware. Blijft het in updatemodus, zie [Update vastgelopen](#update-vastgelopen). Noemt de bootloader een ander bord of geen, dan wordt er niets geschreven en start het knooppunt opnieuw op met zijn firmware.

Een knooppunt dat na het schrijven van de bootloader niet via Bluetooth terugkomt, kan op twee manieren worden afgerond: installeer de firmware via USB vanaf zijn updateschijf, of haal de kabel eruit, reset het, en gebruik **Firmware-update hervatten** op het tabblad **Verbinden**.

### Wat de nRF52-bootloader doet

Versie 2.6.0 en nieuwer van de Meshtastic nRF52 Bootloader doet het volgende terwijl de updateschijf actief is.

- **Back-up.** `CURRENT.UF2` op de schijf is een kopie van de geïnstalleerde firmware. Kopieer het ergens naartoe om een back-up te maken, of terug naar de schijf om opnieuw te installeren.
- **Scherm.** Op een knooppunt met scherm staat de titel op BOOTLOADER, ERASE, WRONG FILE of NO FIRMWARE, en een voortgangsbalk toont het kopiëren.
- **Foutmelding.** Na een fout slaat de bootloader die één keer op, en de app toont **Bootloader meldt een fout:** met de waarden `id`, `pc` en `info` de eerste keer dat hij de schijf tijdens een USB-update leest.
- **Verkeerd bestand.** Een firmwarebestand dat het bord niet kan verwerken, wordt geweigerd als WRONG FILE.
- **Onderbroken kopie.** Wordt de kabel midden in het kopiëren eruit getrokken, dan heeft het knooppunt geen firmware. Steek hem weer in en kopieer de firmware nog eens.
- **Inactief.** Na 6 minuten zonder updateactiviteit start een knooppunt met firmware die op. Een knooppunt zonder firmware blijft wachten.
- **Borden met één knop.** De T1000-E en de MeshTracker X1 hebben geen resetknop. Houd de knop ongeveer 3 seconden ingedrukt terwijl het knooppunt start om de updatemodus te openen. Werp de schijf uit op de computer om te verlaten zonder een bestand te kopiëren. De USB-update van de app heeft geen knop nodig.

### Andere flashopties

Voor herstel of wanneer OTA noch de USB-update in de app beschikbaar is:
- Gebruik de [Meshtastic Web Flasher](https://flasher.meshtastic.org)
- Of de [Meshtastic CLI-tool](https://meshtastic.org/docs/getting-started/flashing-firmware) op desktop

## Versiekanalen

| Kanaal | Beschrijving |
|---------|-------------|
| Stabiel | Aanbevolen voor de meeste gebruikers; geteste releases |
| Alpha | Previewreleases; kunnen bugs bevatten |
| Lokaal bestand | Flash een firmwarebestand dat je zelf kiest, in plaats van een gedownloade release. De knop leest **Lokaal bestand selecteren**, en de app vraagt je de bestandsnaam te bevestigen voordat er wordt geflasht |

## Checklist vóór de update

Voordat je bijwerkt:
- [ ] Batterij boven 50%, aanbevolen. De app zelf weigert alleen een update te starten wanneer het knooppunt 10% of minder meldt
- [ ] Een stabiele verbinding via de methode waarmee je bijwerkt: Bluetooth, Wi-Fi of USB
- [ ] Noteer je huidige instellingen (ze kunnen worden gereset bij grote versiewijzigingen)
- [ ] Controleer de releasenotities op wijzigingen die niet terugwaarts compatibel zijn
- [ ] Werk de MT_SW-app zelf bij, vóór of samen met de firmware-updates, om compatibiliteit te waarborgen

## Na de update

Nadat de firmware is geschreven, controleert de app de update en wacht tot het apparaat weer online is:

![Radio wordt opnieuw gestart terwijl de app wacht tot hij weer verbinding maakt](../../assets/screenshots/firmware_verifying.png)

Zodra de update is geslaagd:
- Het knooppunt start automatisch opnieuw op
- De Bluetooth-verbinding wordt hersteld
- Controleer of je instellingen intact zijn
- Bevestig de nieuwe versie op de radiokaart bovenaan het scherm Firmware-update — die staat ook op de detailpagina van het knooppunt en op het scherm Verbindingen

![Firmware-update geslaagd](../../assets/screenshots/firmware_success.png)

## Problemen oplossen

### Update vastgelopen

Als de update lijkt bevroren:
- Geef het een minuut. Na het schrijven van het image wacht de app tot **60 seconden** tot het knooppunt terugkomt en zijn nieuwe versie meldt, dus een pauze bij de verificatiestap is normaal.
- Is het daarna nog steeds vast, zet het knooppunt dan uit en weer aan.
- Probeer de update opnieuw.

Het bericht **Verificatie verlopen. Apparaat heeft niet op tijd verbinding gemaakt.** betekent dat het image is geschreven, maar dat het knooppunt niet binnen dat tijdvenster terugkwam. **Opnieuw proberen** wacht opnieuw op het knooppunt zonder iets te schrijven, en **Klaar** sluit het scherm. Komt het knooppunt nog steeds niet terug, zet het dan uit en weer aan, open daarna het scherm Firmware-update en controleer de versie op de radiokaart voordat je de update opnieuw uitvoert.

### De update is niet afgerond

Wanneer een update stopt, toont het scherm **De update is niet afgerond** met wat je daarna kunt doen. Is de enige verklaring een technische fout, dan staat er dat de update stopte vóór het was afgerond, en **Details** toont die fout. **Opnieuw proberen** controleert het knooppunt opnieuw; heeft een Bluetooth-update het in updatemodus laten wachten, dan biedt het scherm de herstelupdate aan.

![Foutmelding firmware-update](../../assets/screenshots/firmware_error.png)

### Je radio is niet in updatemodus gegaan

Een nRF52-radio met een bootloader ouder dan 2.6.0 start vaak meteen weer op met zijn firmware wanneer een Bluetooth-update hem vraagt te wachten in updatemodus. Het scherm meldt dit wanneer al deze punten gelden: de radio nam het herstartverzoek van de Bluetooth-update aan, geen scan vond hem daarna in updatemodus, zijn bootloader is ouder dan 2.6.0 of wordt niet gemeld, en de app heeft een nieuwere bootloader voor dat bord. Werk de bootloader via USB bij en probeer de Bluetooth-update dan opnieuw: op Android verbind je de radio met een kabel met de app en tik je op **Bootloader upgraden** bij **Firmware-updates**; vanaf een computer volg je [De nRF52-bootloader bijwerken](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), de gids die **Meer informatie** opent. Is de bootloader al up-to-date, vergeet dan de radio in de Bluetooth-instellingen van de telefoon, koppel hem opnieuw en probeer het opnieuw: een verouderde koppeling kan hem ook verhinderen de updatemodus te openen.

### Radio start niet op na de update

Een Bluetooth-update die halverwege stopt, kan het knooppunt in bootloadermodus laten wachten. Terwijl de app is verbroken, toont het tabblad **Verbinden** dan een kaart **Update afronden** met het knooppunt erop. Tik op **Firmware-update hervatten** en houd het knooppunt in de buurt zodat de app het opnieuw kan flashen, of sluit de kaart als de update niet vanaf de telefoon kan worden afgerond.

Meldt de app dat de Bluetooth-update niet kon worden afgerond, volg dan de aanwijzing die hij gaf: verbind het knooppunt via USB en sla de firmware op op zijn updateschijf. Een seriële DFU-tool zoals `adafruit-nrfutil` werkt ook vanaf een computer. Een standaard nRF-bootloader kan een onderbroken update via de lucht niet betrouwbaar afmaken.

Op de Meshtastic nRF52 Bootloader 2.6.0 en nieuwer kan een onderbroken Bluetooth-update opnieuw beginnen, en waar het knooppunt wacht hangt af van zijn voeding:

- Op batterij wacht het op de Bluetooth-update, zodat **Firmware-update hervatten** het kan bereiken.
- Aangesloten op een computer toont het NO FIRMWARE en verschijnt het als updateschijf, niet via Bluetooth. Kopieer de firmware-`.uf2` van je bord naar de schijf, of gebruik de [Web Flasher](https://flasher.meshtastic.org). Haal hem eruit om via Bluetooth te hervatten. De USB-update van de app kan hier niet starten.

Als je knooppunt anders niet opstart:
1. Probeer via USB verbinding te maken met een computer
2. Gebruik de webflasher in herstel-/DFU-modus
3. Flash een bekende werkende firmwareversie
4. Controleer de Discord van het oorspronkelijke project voor apparaatspecifieke herstelstappen

### Compatibiliteitswaarschuwingen

Bij het verbinden vergelijkt de app de firmware van het knooppunt met twee drempels en reageert op elk verschillend:

| Firmwareversie | Wat je ziet | Wat er gebeurt |
|---|---|---|
| Lager dan **2.3.15** | **Firmware-update vereist.** | De app verbreekt de verbinding met het knooppunt. Hij werkt niet met zo'n oude firmware. |
| **2.3.15** tot, maar niet inclusief, **2.5.14** | **Firmware-update vereist** | Het knooppunt blijft verbonden, maar het dialoogvenster blokkeert de rest van de app totdat de firmware is bijgewerkt. Het noemt de geïnstalleerde, minimale en nieuwste stabiele versies. **Firmware bijwerken** opent het scherm Firmware-update; **Verbreek verbinding** verbreekt de verbinding met het knooppunt. |
| **2.5.14** of nieuwer | Niets | — |

Een versiestring die de app niet kan lezen, wordt genegeerd en niet als te oud behandeld, zodat een tijdelijke leesfout nooit een werkend knooppunt verbreekt.

## Gerelateerde onderwerpen

- [Verbindingen](connections) — opnieuw verbinden na een firmware-update
- [Gids flashen van firmware](https://meshtastic.org/docs/getting-started/flashing-firmware) — volledige uitleg over het flashen van firmware op meshtastic.org
- [Ondersteunde apparaten](https://meshtastic.org/docs/hardware/devices) — controleer firmware-compatibiliteit per apparaat
- [FAQ](https://meshtastic.org/docs/faq/) — veelgestelde vragen op meshtastic.org
