---
title: Berichten & kanalen
parent: Gebruikershandleiding
nav_order: 3
last_updated: 2026-12-30
description: Stuur en ontvang berichten, beheer kanalen, stel versleuteling in, zoek in gesprekken en gebruik snelchat, reacties en berichtacties.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Berichten & kanalen

MT_SW ondersteunt twee communicatiemanieren: **kanaaluitzendingen** en **directe berichten**.

## Kanalen

Kanalen zijn gedeelde communicatiegroepen. Alle nodes die met dezelfde kanaalsleutel zijn ingesteld, kunnen berichten op dat kanaal lezen en versturen.

### Standaardkanaal

Elke mesh-node komt met een standaardkanaal **LongFast**. Het is versleuteld met een bekende standaardsleutel, dus iedereen op dezelfde preset kan het lezen.

### Kanaalbeveiliging

Elk kanaal heeft een slotpictogram dat laat zien hoe goed het beschermd is. Tik op het pictogram om dezelfde uitleg in de app te zien.

| Pictogram | Betekenis |
|-----------|-----------|
| Groen dicht slot | Het kanaal is veilig versleuteld, met een AES-sleutel van 128 of 256 bit. |
| Geel open slot | Het kanaal is niet veilig versleuteld — het gebruikt geen sleutel of een bekende sleutel van één byte — en het draagt geen exacte locatie. |
| Rood open slot | Niet veilig versleuteld, en het kanaal draagt exacte locatiegegevens. |
| Rood open slot met waarschuwingsbadge | Niet veilig versleuteld, draagt exacte locatiegegevens, en stuurt die gegevens via MQTT naar internet. |

Alleen de lengte van de sleutel verandert het pictogram niet: een sleutel van 128 bit en een van 256 bit krijgen beide het groene slot.

> 🔒 **Beveiliging:** Stel voor privécommunicatie altijd een unieke PSK in. Het standaardkanaal is bewust open, zodat nieuwe gebruikers het mesh kunnen vinden — maar maak voor alles wat gevoelig is een apart versleuteld kanaal.

### Een kanaal toevoegen

1. Verbind met je node. De rij **Kanalen** blijft grijs tot de app verbinding heeft — zie [Verbindingen](connections).
2. Ga naar **Instellingen** en tik onder **Configuratie** op **Kanalen**.
3. Tik op de knop **+** om een kanaal toe te voegen. De editor opent op het nieuwe item.
4. Stel de kanaalnaam en de **PSK** in, en kies of het kanaal MQTT-uplink en -downlink gebruikt. Als je een nieuw kanaal een naam geeft, maakt de app automatisch een nieuwe sleutel van 256 bit aan; het vernieuwingspictogram naast **PSK** maakt er weer een.
5. Tik op **Opslaan** om de editor te sluiten. De wijziging staat dan nog alleen op je telefoon.
6. Tik onderaan de kanaallijst op **Verzenden** om de wijzigingen naar de node te schrijven. Met **Annuleren**, of door het scherm te verlaten zonder op **Verzenden** te tikken, gooi je ze weg.
7. Optioneel: deel de kanalen met de mensen die toegang nodig hebben — zie [Kanalen delen en importeren](#kanalen-delen-en-importeren).

Als je op een bestaand kanaal tikt, opent dezelfde editor, waar je de naam, de PSK, MQTT-uplink en -downlink en de positienauwkeurigheid kunt wijzigen. Bij een kanaal dat niet veilig versleuteld is, is **Exacte locatie** uitgeschakeld en stopt de schuifregelaar bij 15 bit. Vanaf firmware 2.7.13 heeft de editor ook **Dempen op radio**, voor je eigen node en via remote admin. Die schakelaar dempt de zoemer, de LED en de schermmeldingen van het kanaal op de radio, en de meldingen in alle apps die met dat kanaal zijn verbonden, behalve een kritieke melding of een bericht dat je noemt. Een bericht met een belteken activeert nog steeds de belmeldingen van de radio, als die aan staan. Op het tabblad **Berichten** toont zo'n kanaal het dempictogram, en het dialoogvenster **Meldingen dempen** zegt dat het op de radio is gedempt. Een gedeelde kanaalcode bevat nooit een demping, en bij een import blijven de dempingen behouden die de app het laatst van je node heeft gelezen. Elke wijziging op dit scherm — toevoegen, bewerken, verwijderen of een kanaal in een nieuwe volgorde slepen — wacht op **Verzenden**, net als hierboven.

### Kanalen delen en importeren

Tik op het scherm **Kanalen** op **Kanalen delen** om een QR-code en een link te tonen voor de kanalen op je node. Op Android voegt het delen van de link ook de QR-code als afbeelding toe. Op de desktop slaat **QR-code opslaan** de code op als PNG, zoals ook gebeurt in een browser die geen tekst kan delen. Kies voordat je de code uitdeelt wat de code doet op de node van de ander:

- **Vervangen** overschrijft elk kanaal op hun node met het jouwe en past je LoRa-instellingen toe.
- **Toevoegen** behoudt hun kanalen en LoRa-instellingen en voegt het jouwe eraan toe.

Op een Android-telefoon met Bluetooth drukt **Label afdrukken** in dat dialoogvenster de code af als kanaallabel op een Niimbot D110- of B1-labelprinter, net zoals een [contact als naambordje wordt afgedrukt](nodes#een-naamlabel-afdrukken). Het label noemt het eerste kanaal, de regio en de preset, en zegt of scannen kanalen toevoegt of vervangt. Een set kanalen waarvan de QR-code te dicht is om van het label te scannen, wordt niet afgedrukt; deel dan minder kanalen om wel af te drukken.

Om kanalen van iemand anders over te nemen, gebruik je de importknop op hetzelfde scherm: **Gedeelde kanalen-QR-code scannen**, **Gedeelde kanalen-URL invoeren** of, op een telefoon met NFC, **Gedeelde kanalen via NFC scannen**. Het dialoogvenster **Kanalen importeren** toont de binnenkomende kanalen. Een code die met **Vervangen** is gemaakt, opent met **Vervangen** geselecteerd; een code die met **Toevoegen** is gemaakt, biedt alleen **Toevoegen** aan. De knop **Vervangen** en **Toevoegen** kiest alleen de modus: er verandert niets op je node totdat je op **Kanalen vervangen** of **Kanalen toevoegen** tikt. Een kanaal dat berichten doorstuurt naar of van MQTT, of dat je locatie deelt, zegt dat op zijn rij.

- **Vervangen** verwijdert de kanalen op je node en somt daarna elke LoRa-instelling op die verandert. Wijzigingen in verzenden en ontvangen, zoals het uitzetten van zenden, staan eerst in hun eigen groep.
- **Toevoegen** behoudt de kanalen en LoRa-instellingen van je node, laat je de binnenkomende kanalen kiezen die je wilt, en toont hoeveel kanaalplekken bezet zijn. Past de selectie niet, dan staat er een regel hoeveel nieuwe kanalen je moet uitvinken. Alleen als je node vol is, kun je een kanaal dat er al op staat uitvinken om plaats te maken; een rode regel zegt dan hoeveel van je kanalen worden verwijderd. Een binnenkomend kanaal met dezelfde naam als een van je eigen, maar met een andere sleutel, krijgt een markering op zijn rij.

De titel en de knoppen **Annuleren** en de bevestigingsknop blijven in beeld terwijl de lijst scrolt. Als de import mislukt, bijvoorbeeld omdat de node is losgekoppeld, toont een melding dat met een knop **Opnieuw proberen**. Totdat de app de kanalen van je node heeft gelezen, zegt het dialoogvenster dat, en kun je op geen van beide bevestigingsknoppen tikken.

Een kanaallink die vanuit een andere app in MT_SW wordt gedeeld, opent op zichzelf hetzelfde dialoogvenster **Kanalen importeren**. Elke andere gedeelde tekst opent als een bericht om te versturen.

### Gearchiveerde kanalen

Een gesprek hoort bij het kanaal waarop het gevoerd is, niet bij de plek die dat kanaal innam. Wanneer een kanaal je node verlaat — je scant een andere kanaal-QR, je vervangt de sleutel van een kanaal, of je wisselt de modemvoorinstelling — dan wordt het gesprek **gearchiveerd**. Het wordt niet verwijderd en niet samengevoegd met wat die plek nu inneemt.

Een gearchiveerd gesprek:

- blijft in de lijst **Kanalen** onder de naam die het kanaal had, onder de kanalen op je node, met een geschiedenispictogram;
- houdt de volledige berichtengeschiedenis, die je gewoon kunt doorzoeken;
- is alleen-lezen — je kunt niets versturen, beantwoorden of erop reageren, want het kanaal staat niet meer op de node om op te verzenden, en het wordt niet aangeboden als deeldoel;
- komt vanzelf terug als je dat precieze kanaal opnieuw toevoegt, waarbij de berichten weer naar de actieve plek gaan.

Het wijzigen van de modemvoorinstelling archiveert het kanaal ook: de voorinstelling hoort bij de identiteit van een standaardkanaal, dus **LongFast** en **MediumFast** zijn verschillende kanalen, ook al zijn noch de naam noch de sleutel veranderd. Alleen de regio wijzigen archiveert niets.

Om een gearchiveerd gesprek definitief te verwijderen, veeg je het in de gesprekslijst naar links, of houd je het ingedrukt en verwijder je het via de actiebalk.

## Directe berichten

Directe berichten (DM's) gaan naar één specifieke node. Als beide nodes elkaars publieke sleutel hebben, versleutelt je node het bericht met de publieke sleutel van de andere node, zodat niemand anders op het mesh het kan lezen — zelfs nodes niet die jouw kanaal delen. Een node met een licentie (Ham) versleutelt nooit: zijn directe berichten gaan onversleuteld uit en kunnen door iedereen in bereik worden gelezen, en alleen een node met een licentie accepteert ze.

Tenzij je node een licentie heeft, moet hij de publieke sleutel van de andere node al hebben voordat hij een DM kan sturen. Sleutels reizen mee in de nodeinformatie, die nodes periodiek uitzenden, dus de sleutel komt meestal vanzelf binnen zodra je iets van die node hebt gehoord. Tot die tijd weigert een node met een eigen sleutelpaar — de standaard — het verzenden in plaats van terug te vallen op kanaalversleuteling, en het bericht toont **Sleutel van ontvanger niet beschikbaar**.

Een gesprek met publieke-sleutelversleuteling heeft een versleutelingspictogram in de bovenbalk. Een groen dicht slot betekent dat het directe bericht beschermd is door publieke-sleutelversleuteling; een rode doorgestreepte sleutel betekent dat de publieke sleutel van de node is veranderd en niet meer overeenkomt met de sleutel die je node heeft opgeslagen. Tik op het pictogram voor de details. Dit pictogram beschrijft de versleuteling van het gesprek, dus de sloten blijven bij elke firmwareversie zichtbaar, in plaats van de ondertekend- of geverifieerd-badges uit de nodelijst. Een antwoord dat met een kanaalsleutel in plaats van publieke-sleutelversleuteling is versleuteld, blijft in hetzelfde gesprek staan en heeft naast de signaalgegevens een geel open slot; iedereen met die kanaalsleutel kan het lezen. Houd het bericht ingedrukt voor de details.

### Een direct bericht versturen

1. Open het tabblad **Berichten** en selecteer een gesprek, of houd een node in de nodelijst ingedrukt en kies **Bericht**.
2. Typ je bericht en tik op **Verzenden**.

Op een hardwaretoetsenbord verstuurt Enter het bericht en start Shift+Enter een nieuwe regel. De Enter-toets van het schermtoetsenbord start altijd een nieuwe regel.

### De gesprekslijst beheren

Het tabblad **Berichten** toont je gesprekken. Elke rij laat in één oogopslag zien wat je nodig hebt, en je kunt
er direct iets mee doen:

- **Onverzonden concepten blijven bewaard.** Typ iets in een gesprek en verlaat het zonder te versturen,
  dan staat de tekst er nog als je terugkomt.
  De rij toont die als `Concept: …` in plaats van het laatste bericht — een onverzonden concept is het ding waarop de rij op *jou* wacht.
- **Badge voor ongelezen berichten.** Er staat een aantal op de rij tot je het gesprek opent.
- **Veeg naar rechts om te dempen** (veeg opnieuw om het demping op te heffen) en **veeg naar links om te verwijderen**. Een veeg dempt totdat je het weer aanzet.
  Verwijderen vraagt eerst om bevestiging; dempen toont een balkje met **Ongedaan maken**.
  Deze dempingen horen bij de telefoon; een kanaal dat op de radio is gedempt
  blijft gedempt tot je **Dempen op radio** uitzet in de [kanaaleditor](#een-kanaal-toevoegen).
- **Houd ingedrukt om één of meer gesprekken te selecteren**, en gebruik daarna de actiebalk om ze samen **vast te zetten**,
  als **ongelezen** te markeren, te dempen of te verwijderen. Het dempen in de actiebalk opent **Meldingen dempen**,
  waar je **8 uur**, **1 week** of **Altijd** kiest, of **Dempen opheffen**.
  Als alle geselecteerde gesprekken al vastgezet zijn, wordt **Vastzetten** **Losmaken**.
  Vastgezette gesprekken krijgen een speldpictogram en komen bovenaan **hun eigen deel** van de lijst.
- **Het (i)-pictogram bovenaan de lijst** opent een kort overzicht: wat tikken, ingedrukt houden en vegen doen, hoe je dempt, en wat de bezorgstatussen betekenen.
- **De demptijden zijn overal hetzelfde:** 1 uur, 24 uur, 2 dagen, 1 week, 2 weken, 1 maand of altijd (privéchats, kanalen en een apparaat op een kanaal). Oudere dempingen van 8 uur blijven werken tot ze verlopen. Gedempte berichten worden nog steeds opgeslagen; alleen meldingen en geluid staan uit.
- **De lijst is verdeeld in Kanalen en Directe berichten**, elk met een inklapbare kop en elk apart gesorteerd —
  zodat een vastgezet direct bericht stijgt binnen zijn eigen deel,
  niet boven het deel Kanalen.

### Gespreksbubbels

Op Android 11 en nieuwer kan een berichtmelding worden geopend als een zwevende **bubbel**
  die boven alles blijft staan wat je doet.
  Tik op het bubbelpictogram van de melding om een gesprek als bubbel te tonen; Android onthoudt die keuze per gesprek,
  en de systeeminstellingen voor bubbels bepalen of ze worden aangeboden.

### Berichtstatussen

Een statuslabel verschijnt alleen onder **je eigen** verzonden berichten (binnenkomende berichten van anderen tonen geen statuslabel):

| Status | Betekenis |
|--------|-----------|
| Verzenden... | In de wachtrij of al aan je node gegeven, nog niet afgerond. Beide fasen delen deze tekst, maar het pictogram en de kleur veranderen onderweg — een geel uploadwolkje in de wachtrij, een blauwe pijl zodra je node het heeft |
| Afgeleverd aan ontvanger | Er is een bevestiging teruggekomen voor een direct bericht |
| Afgeleverd aan ontvanger · bewezen | De sterkste bevestiging. De bevestiging bevatte een bewijs dat alleen de ontvanger kon maken. Vereist firmware 2.8.1 of nieuwer |
| Bewijs van aflevering mislukt | Iets heeft het bericht bevestigd zonder de sleutel die alleen de ontvanger heeft, dus de bevestiging toont niet dat de ontvanger het heeft gekregen |
| Afgeleverd aan mesh | Bij een kanaaluitzending heeft het bericht het mesh bereikt (uitzendingen hebben geen bevestiging per ontvanger) |
| Doorgestuurd, niet bevestigd door ontvanger | Voor een direct bericht, in een waarschuwingskleur — het bericht is doorgestuurd, maar er is nog geen bevestiging teruggekomen |
| Routering via SF++-keten… | Wordt doorgestuurd of gebufferd door de Store & Forward Plus Plus-keten |
| Bevestigd op SF++-keten | Bevestigd afgeleverd via de SF++-keten |
| Fout | Aflevering is mislukt — tik op de status voor de specifieke reden (zie [Afleverfouten](#afleverfouten)) |

Tik op de status onder een bericht dat je hebt verstuurd om de afleverdetails te openen. Bij een mislukt bericht, of bij een direct bericht met de markering **Doorgestuurd, niet bevestigd door ontvanger**, kies je **Opnieuw versturen** om het nog eens te sturen. Het bericht behoudt zijn plek in het gesprek en de status begint opnieuw. **Opnieuw versturen** wordt niet aangeboden bij **Kanaal/sleutel komt niet overeen** of **Bericht is te groot om te versturen**, omdat een tweede poging die niet oplost, of in een gearchiveerd gesprek.

Hetzelfde dialoogvenster noemt de doorgevende node: bij een kanaalbericht de node die het heeft doorgestuurd, en bij een direct bericht de node die de bevestiging terugstuurde, zoals **Bevestiging doorgestuurd door Ridge (0x5A)**. Een pakket bevat alleen de laatste byte van het node-ID van de doorgever, dus de naam is de beste match van de app onder de nodes die het kent, en die kan fout zijn. Er verschijnt geen regel als er geen doorgever is vastgelegd, als de bevestiging rechtstreeks van de ontvanger kwam, of als je node het via MQTT kreeg. Een bevestiging die via een MQTT-brug is gegaan en daarna via LoRa je node bereikte, noemt de laatste LoRa-doorgever, als je node firmware 2.7.5 of nieuwer draait.

### Afleverfouten

Als een bericht niet wordt afgeleverd, laat de foutindicator zien wat er misging:

| Fout | Betekenis | Wat te doen |
|------|-----------|--------------|
| Geen route | Er bestaat geen pad naar de bestemmingsnode | De ontvanger is misschien offline of buiten mesh-bereik. Probeer later opnieuw of kom dichterbij. |
| Geen radio-interface | Geen radio-interface beschikbaar om te verzenden | Controleer of je node verbonden en beschikbaar is. |
| Aflevering naar mesh mislukt | Herhalingen op. Dezelfde melding dekt drie oorzaken — een doorgever die weigert (NAK), een gewone time-out, en herhalingen die op zijn. Een bericht dat een doorgever al heeft bevestigd, houdt **Afgeleverd aan mesh** of **Doorgestuurd, niet bevestigd door ontvanger** als de herhalingen op zijn | Kom dichterbij, verbeter het signaal, of wacht tot de omstandigheden beter zijn. Tik op de fout voor de specifieke oorzaak. |
| Beperkt | Het mesh remt je af omdat je te snel verstuurt | Wacht voordat je opnieuw verstuurt. |
| Niet geautoriseerd | De bestemming heeft het verzoek geweigerd | Controleer of je het juiste kanaal en de juiste sleutels voor die node hebt. |
| Ontvanger heeft je sleutel nodig | De versleuteling van het directe bericht kon niet worden voltooid, omdat de andere node jouw publieke sleutel nog niet heeft | Wissel nodeinformatie uit — de sleutel reist mee. Komt vaak voor bij een eerste DM aan een nieuw contact. |
| Sleutel van ontvanger niet beschikbaar | Je hebt de publieke sleutel van de ontvanger niet | Wacht tot hun nodeinformatie binnenkomt, of vraag hen die uit te zenden. |
| Versleuteld bericht kon niet worden verstuurd | Versleuteling is voor dit directe bericht mislukt | Controleer of beide nodes sleutels hebben uitgewisseld en op compatibele firmware draaien. |
| Beheersessie verlopen | Een remote-admin-sessie is verlopen | Open de instellingen van de externe node opnieuw om een nieuwe sessie te starten. |
| Beheersleutel niet geautoriseerd | De doelnode accepteert je beheersleutel niet | Controleer of de beheersleutel op beide nodes hetzelfde is. |
| Kanaal/sleutel komt niet overeen | Het kanaal/de sleutel van de bestemming komt niet overeen | Controleer of beide nodes hetzelfde kanaal en dezelfde PSK delen. |
| Bericht is te groot om te versturen | Het bericht overschrijdt de maximale payloadgrootte | Verkort het bericht en probeer opnieuw. |
| Geen reactie van app | De app of plug-in heeft het verzoek niet beantwoord | Probeer opnieuw, of controleer de status van de app of module op de bestemming. |
| Duty-cycle-limiet | De regionale zendtijdlimiet is bereikt | Wacht tot het duty-cycle-venster weer vrij is. |
| Ongeldig verzoek | Ongeldig of onvolledig verzoek | Probeer opnieuw na het bijwerken of herstarten van de app als dit blijft gebeuren. |

> 💡 **Tip:** De meeste afleverfouten lossen zichzelf op. Als een node soms bereikbaar is, probeert het mesh het opnieuw. Controleer bij hardnekkige **Geen route**-fouten of de tussenliggende Router-nodes online zijn.

## Berichtfuncties

### Snelchat

Vooraf ingestelde berichten voor snelle communicatie, handig als typen lastig is (handschoenen, klein scherm, dringend):

- De snelchatrij is verborgen tot je hem aanzet. Open een gesprek, tik op het overloopmenu in de bovenbalk en tik op **Snelchatmenu tonen**. **Snelchatmenu verbergen** haalt de rij weer weg.
- De rij bevat één ingebouwd item: de 🔔 alarmbel. Die voegt een alarmbericht toe met een belteken, dat clients die dat ondersteunen als alarm markeren. Elke andere knop op de rij is er een die jij hebt gemaakt.
- Voeg je eigen items toe, bewerk ze, zet ze in een andere volgorde en verwijder ze vanuit hetzelfde overloopmenu — tik op **Snelchatopties**.

![Snelchatoptie](../../assets/screenshots/messages_quick_chat.png)

Elk snelchatitem heeft een **Naam** — het knoplabel, maximaal vijf tekens, altijd in hoofdletters, en automatisch ingevuld op basis van de berichttekst — en het **Bericht** dat het verstuurt. Een schakelaar bepaalt wat de knop doet. Een nieuw item staat op **Direct verzenden**, dus een tik verstuurt het bericht meteen; zet de schakelaar uit en het label wordt **Toevoegen aan bericht**, waarmee de tekst in het invoerveld komt zodat je hem eerst kunt bewerken.

![Nieuw snelchatvenster met naam, bericht en de schakelaar voor direct verzenden](../../assets/screenshots/messages_edit_quick_chat.png)

### Berichten zoeken

Zoeken omvat de volledige geschiedenis van elk gesprek, vanuit het chatscherm:

1. Open een gesprek (een kanaal of een direct bericht).
2. Tik in de bovenbalk op het **zoekpictogram**.
3. Typ in het veld **Berichten zoeken…**. De zoekopdracht loopt mee terwijl je typt, over alle opgeslagen berichten in dat gesprek.
4. Gebruik de teller **N / M** en de **pijlen vorige / volgende** om naar de treffers te springen; die zijn in het gesprek gemarkeerd.

![Zoekbalk voor berichten met resultaatteller en pijlen vorige/volgende](../../assets/screenshots/messages_search_bar.png)

Zoeken blijft binnen het gesprek waarin je het opende en reikt niet tot andere kanalen of contacten. Het zoekt in de berichten die op je telefoon zijn opgeslagen, dus het werkt ook offline.

### Berichtfilter

Het overloopmenu van het gesprek bevat ook het berichtfilter, dat berichten verbergt die woorden bevatten die jij opgeeft. **Berichtfilter** opent de instellingen, **N gefilterde tonen** laat zien wat in dit gesprek is verborgen, en **Filter hier uitschakelen** zet het alleen voor dit gesprek uit. Zie [Instellingen — Modules & beheer](settings-module-admin) voor de woordenlijst.

### Berichtbubbels

Berichten verschijnen als chatbubbels — verzonden berichten rechts, ontvangen berichten links. Elke bubbel toont de afzender, het tijdstip en de afleverstatus. Berichten met antwoorden tonen boven het antwoord een geciteerd voorbeeld van het oorspronkelijke bericht.

### Tekstopmaak

Berichten ondersteunen lichte inline **Markdown**. Ontvangen berichten tonen de opmaak zonder de syntaxtekens:

| Type | Syntaxis | Wordt weergegeven als |
|------|----------|-----------------------|
| Vet | `**vet**` | **vet** |
| Cursief | `*cursief*` | *cursief* |
| Doorhalen | `~~doorhalen~~` | ~~doorhalen~~ |
| Code in regel | `` `code` `` | `code` in monospace |
| Link | `[label](https://example.com)` | een **label** waar je op kunt tikken |

Als je een bericht opstelt, zet je de cursor in het invoerveld en typ je minstens drie tekens; dan verschijnt onder het invoerveld een **opmaakbalk**. Selecteer tekst en tik op een stijl om die eromheen te zetten (tik opnieuw om hem weg te halen); zonder selectie voegt een stijl een leeg paar in met de cursor tussen de tekens. Met de linkknop opent een venster waarin je een URL invoert. Terwijl je typt, toont het veld de opgemaakte tekst, maar het bericht dat je verstuurt bevat nog steeds de Markdown-tekens.

Opmaak wordt op het mesh als letterlijke tekens verstuurd, dezelfde bytes die de Apple-client verstuurt. Clients die Markdown niet ondersteunen (oudere apps, eenvoudige firmwareclients) tonen de ruwe `**`/`~~`-tekens. URL's, e-mailadressen en telefoonnummers worden automatisch klikbaar, of je nu Markdown gebruikt of niet.

### Vermeldingen

Typ `@` tijdens het opstellen om een node te noemen — een kiezer stelt passende contacten voor terwijl je typt. In een ontvangen bericht verschijnt een vermelding als een gemarkeerd label met de naam van de node; tik erop om meteen naar de detailpagina van die node te gaan.

### Reacties

Reageer op berichten met emoji:
- **Houd een bericht ingedrukt** — of tik er tweemaal op — om een snelle reactiebalk boven de bubbel te tonen. Het openen van de balk verstuurt niets.
- De balk leest van links: **Meer berichtacties** (de drie puntjes), **Meer reacties** (toevoegen), daarna je meest gebruikte emoji, de meest gebruikte direct naast de toevoegknop.
- Tik op een emoji in de balk om die te versturen; tik op **Meer reacties** om de volledige kiezer te openen,
  of buiten de balk om hem te sluiten zonder iets te versturen.
  Een reactie is een echt mesh-pakket, dus er gaat alleen iets uit als je een emoji kiest.
- Reacties verschijnen onder de berichtbubbel
- Meerdere gebruikers kunnen op hetzelfde bericht reageren
- Je kunt op je eigen berichten of op berichten van anderen reageren
- Houd een reactiebadge ingedrukt om dezelfde balk te openen
- Tik op een reactiebadge om te zien wie heeft gereageerd. Een ontvangen reactie noemt de node die hem heeft doorgestuurd, en de afleverdetails van je eigen reactie noemen de doorgever op dezelfde manier als bij een verzonden bericht

![Emoji-reactiebadges onder een bericht](../../assets/screenshots/messages_reaction.png)

Reacties gebruiken minder mesh-bandbreedte dan volledige tekstberichten.

### Antwoorden

**Veeg een bericht naar rechts** om erop te antwoorden — het opstelvenster opent met dat bericht geciteerd.
Als je voorbij de antwoorddrempel veegt, wordt de actie geactiveerd; laat je los vóór die drempel, dan springt hij terug en wordt niets verstuurd.
Antwoorden staat ook in het actievenster, dat je bereikt door ingedrukt te houden en daarna op **Meer berichtacties** te tikken.

### Dagscheidingslijnen

Berichten zijn per dag gegroepeerd.
De scheidingslijn boven het eerste bericht van elke dag toont **Vandaag** of **Gisteren** voor de twee meest recente dagen, en voor oudere dagen de datum zelf.

### Naar het laatste bericht springen

Wie terugscrolt door een gesprek, krijgt een knop om naar het laatste bericht te springen.
Als er berichten binnenkomen terwijl je omhoog gescrolld bent, noemt die knop de laatste afzender en toont hij het aantal andere ongelezen berichten.
Dat aantal telt berichten, geen personen:
vijf ongelezen berichten van één persoon staan als hun naam **+4**.

### Berichtacties

Houd een bericht ingedrukt of tik er tweemaal op om de snelle reactiebalk te openen, en tik daarna op **Meer berichtacties**
(het overloopicoon op die balk) om het actievenster te openen.
De emoji-rij loopt bovenaan het venster — daar staan de reacties.
Daaronder verschijnt **Ondertekend · geverifieerd** bij een bericht waarvan je node de handtekening tegen de sleutel van de afzender heeft gecontroleerd,
en verschijnt **Aflevering bewezen**, **Bewijs van aflevering mislukt** of **Bewijs van aflevering niet gecontroleerd**
als de bevestiging van je bericht een bewijs van aflevering bevatte.
Daarna volgen het tijdstip en de afleverstatus van het bericht, en bij een ontvangen bericht de node die het aan jou heeft doorgestuurd, zoals **Doorgestuurd door Ridge (0x5A)**.
Er verschijnt geen doorgever bij een bericht dat rechtstreeks van de afzender kwam of dat je node via MQTT kreeg.
Een bericht dat via een MQTT-brug ging en daarna via LoRa je node bereikte, toont zijn laatste LoRa-doorgever, als je node firmware 2.7.5 of nieuwer draait.
Daarna zijn er deze acties:

- **Antwoorden** — citeer het bericht in je antwoord
- **Kopiëren** — kopieer de berichttekst naar het klembord
- **Vertalen** — vertaal een ontvangen bericht naar de taal van je apparaat, en wissel tussen de originele en de vertaalde tekst (alleen de Google Play-versie; gebruikt vertaling op het apparaat). De eerste vertaling naar een taal vraagt om een eenmalig taalmodel te downloaden en vertelt je de grootte ervan; daarna wordt het bericht vertaald zodra de download klaar is. Als de download mislukt, of het bericht al in jouw taal is, zegt de app dat in plaats van te vertalen
- **Selecteren** — begin met meerkeuzeselectie, zodat je meerdere berichten tegelijk kunt behandelen
- **Berichten van dit apparaat in dit kanaal dempen** — (alleen voor kanalen, niet bij je eigen berichten) kies een demptijd uit de lijst. Berichten worden nog steeds opgeslagen en zijn zichtbaar; alleen meldingen en geluid staan uit, en alleen op dat ene kanaal. Naast de naam van het gedempte apparaat verschijnt een klein luidsprekerpictogram, en dezelfde menuregel wordt **Dempen van dit apparaat in dit kanaal opheffen**. De demping blijft bewaard na een herstart van de app
- **Verwijderen** — verwijder het bericht van deze telefoon. Dat werkt bij elk bericht in het gesprek, van jou of niet, en verwijdert het niet van de node of telefoon van iemand anders

### Berichtprioriteit

De app verstuurt elk bericht dat je opstelt met dezelfde, standaardprioriteit
— er is geen nood- of alarmniveau om uit te kiezen,
en niets in de app zet een direct bericht boven een kanaaluitzending.
Eventuele prioritering tussen beide gebeurt in de firmware, niet hier.
(De app markeert wel sommig eigen verkeer, zoals beheer- en traceroute-pakketten, als betrouwbaar of op achtergrond, maar dat kun je niet vanuit het berichtenvenster bepalen.)

### Berichtlimieten

- **Maximale lengte:** 200 bytes (ongeveer 200 tekens voor ASCII-tekst)
- De limiet van 200 bytes geldt voor het invoervenster in de app — de payloadlimiet van het mesh zelf is 233 bytes, dus berichten van andere afzenders (bijvoorbeeld via App-functies) kunnen iets langer binnenkomen
- **Snelheidsbeperking:** Het mesh deelt zendtijd eerlijk; veel berichtenverkeer kan worden afgeremd
- **Aflevering:** Berichten worden automatisch opnieuw verstuurd als er geen bevestiging binnenkomt

## Beste praktijken

- Gebruik kanalen voor groepscoördinatie
- Gebruik directe berichten voor privécommunicatie van persoon tot persoon
- Houd berichten kort — de bandbreedte van het mesh is beperkt
- Stel versleuteling in voor gevoelige communicatie

## Gerelateerde onderwerpen

- [Nodes](nodes) — tik op een node om een direct bericht te starten
- [Instellingen — Radio & gebruiker](settings-radio-user) — kanaalversleuteling en voorinstellingen instellen
- [MQTT](mqtt) — kanaalberichten naar internet overbrengen
- [Kanaalconfiguratie](https://meshtastic.org/docs/configuration/radio/channels) — gedetailleerde kanaalinstellingen op meshtastic.org
