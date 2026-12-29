---
title: Noder
parent: Användarguide
nav_order: 4
last_updated: 2026-12-22
description: Bläddra, filtrera och sortera mesh-noder — visa detaljer, signalkvalitet, roller och snabbåtgärder.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Noder

Skärmen Noder listar alla noder som syns i ditt mesh.

## Nodlista

Nodlistan visar alla noder din nod har hört, inklusive:
- **Nodnamn** — nodens långa namn, eller visningsnamnet du gav den (se [Visningsnamn](#visningsnamn))
- **Kortnamn** — 4-teckens identifierare
- **Signalkvalitet** — SNR, RSSI och ett kvalitetsord, visas bara för noder som din nod hörde direkt. I layouten Komplett visas i stället antalet hopp för en nod som nåtts via ett relä; en nod som bara hörts via MQTT visar ingetdera
- **Senast hörd** — tid sedan senaste kommunikation
- **Avstånd** — uppskattat avstånd (om positioner delas)
- **Höjd** — höjd från nodens senaste position, visas bara när den positionen har en höjd
- **Batteri** — nodens batterinivå (om telemetri är aktiverad)

### Välj vad listan visar

Listan har två täthetsnivåer som ställs in under **Inställningar → Nodlayout**. **Komplett** visar varje fält som en nod har rapporterat och döljer de som den inte har. **Kompakt** får plats med fler noder på skärmen och låter dig välja fälten själv — **Ström**, **Senast hörd (tid)**, **Senast hörd (relativ tid)**, **Avstånd och riktning**, **Hopp bort**, **Signal (endast direkt)**, **Kanal** och **Enhet & roll**. Växeln **Miljömått** gäller för båda tätheterna. En förhandsvisning ovanför växlarna visar effekten innan du lämnar skärmen.

### Extra data under en nod

Den extra raden under varje nod har tre delar, som aktiveras under **Inställningar → Nodlayout**:

- **Miljömått** — spänning och ström från sensorn (från miljö- eller strömtelemetripaketet; spänningen bredvid batteriprocenten upprepas inte) överst, och alla vädersensorer under den (temperatur, luftfuktighet, tryck, vind, regn, ljus, UV och andra). Den tar så många rader som behövs.
- **Extra statistik → Etern** — med korta etiketter (utan dem när "Endast ikoner" är på). En nod med antal hopp visar dem bara som ikoner, från högra sidan av raden "Hopp", utan extra rad: kanalutnyttjande och luftetid (för andra noder än din egen, eftersom din redan visas högre upp) och brusgolvet (med LNA-korrigering, om den är inställd).
- **Extra statistik → Paket** — en separat rad vid högra kanten: TX, RX, B (dåliga), D (dubbletter) och Przek. (vidarebefordrade).
- **Extra statistik → Maskinvara** — en separat rad vid högra kanten: CPU, använt minne (RAM), flash och PSRAM samt nodens Wi-Fi-signalstyrka.

Alla tre statistikalternativen är på som standard. Bara det senaste datat från nodens paket visas, utan historik och utan live-mätningar; om det senaste paketet saknade ett värde hämtas det från ett tidigare. Fält som en nod inte skickar döljs.

Visning: **Sidor** (en sida i taget; sidorna byts av sig själva, och att svepa åt vänster eller höger byter dem för hand och pausar den automatiska växlingen en stund) eller **Alla samtidigt**. Växeln **Endast ikoner (utan etiketter)** fungerar oberoende av layouten och tar även bort etiketterna för hopp och kanal från nodkortet (i den fullständiga layouten); knappen (i) bredvid den förklarar ikonerna. Förhandsvisningen i inställningarna visar alla växlar samtidigt.

### Statusindikatorer för noder

| Indikator | Betydelse |
|-------|---------|
| Grön senast-hörd-tid | Noden hörd under de senaste 2 timmarna |
| Vanlig senast-hörd-tid | Noden inte hörd på över 2 timmar |
| Orange senast-hörd-tid med en överstruken signalikon | Inte hörd sedan din nods LoRa-inställningar ändrades, så den går inte att nå härifrån |
| Genomstruket namn | Nod du ignorerat |
| ⭐ Favorit | Nod du markerat som favorit. |

Det finns ingen separat nivå för "borta", men det orange otillgängliga läget har företräde framför det gröna:
en nod kan vara online och ändå vara otillgänglig med dina nuvarande inställningar. Noder som bara är kända via MQTT
visas aldrig som otillgängliga. Det orange läget kräver att din nod kör firmware 2.8.1 eller nyare, den första versionen
som rapporterar vilka noder den hört på sina nuvarande LoRa-inställningar.

### Batterifärger i listan

Batterinivån i nodlistan är färgad så att du ser strömläget direkt. Färgerna är desamma som överallt annars i appen:

| Färg | Batterinivå | Betydelse |
|-------|---------------|---------|
| Guld | 50 % och över (och extern ström) | Bra |
| Röd | 20 % till 49 % | Godtagbar: dags att tänka på laddning |
| Lila | under 20 % | Låg: noden kan snart falla bort från nätet |

En nod på extern ström (adapter, solpanel) visas som fulladdad.

### Nätverkshälsa och färger

Skärmen **Nätverkshälsa** visar hur alla noder mår samtidigt. Överst finns en ring med andelen noder i gott skick, antalet noder i varje tillstånd och hur många som är online. Varje flik (Ström, Signal, Etern, Miljö, Resurser, Trafik, Grannar) har en ikon i färgen för den sämsta noden på den fliken.

| Färg | Betydelse |
|-------|---------|
| Guld | Bra |
| Röd | Godtagbar |
| Lila | Dålig |
| Vit (svart på ljust tema) | Mycket dålig |
| Grå | Inga data att bedöma |

Gränser på varje flik:

- **Ström**: bra: 50 % eller mer, eller extern ström; godtagbar: 20–49 %; dålig: 5–19 %; mycket dålig: under 5 %.
- **Signal**: färgen på en nod följer dess brusgolv (noise floor), efter LNA-korrigering om den är inställd: bra under -100 dBm; godtagbar från -100 till -90 dBm; dålig från -90 till -80 dBm; mycket dålig från -80 dBm och uppåt. Det stora talet i listan är just detta brusgolv. SNR (i diagrammen, sammanfattningen och rapporten) bedöms som i nodlistan, efter radions preset och inställningar, se [Så fungerar MT_SW:s signalmätare](signal-meter).
- **Etern** (kanalutnyttjande): bra: under 15 %; godtagbar: 15–25 %; dålig: 25–40 %; mycket dålig: 40 % och mer.
- **Grannar**: bra: 3 eller fler; godtagbar: 2; dålig: 1; mycket dålig: 0.
- **Miljö, Resurser, Trafik**: ingen färgbedömning; kortet visar hur många noder som rapporterar data.

Knappen **Endast problem** behåller bara de noder som bedömts som dåliga eller mycket dåliga. Knappen (i) i översta fältet påminner om dessa färger och gränser för den valda fliken.

Om du trycker på en nod öppnas dess detaljer. Där kan du se samma data på fyra sätt: **Linje** (med färgade zoner), **Mätare**, **Staplar** och **Värmekarta**, och för batteri, SNR och kanalutnyttjande även ett fält **Tid i varje tillstånd**. Ikonen **Sammanfattning** i översta fältet öppnar en övergripande sammanfattning av nätverket med diagram; du kan dela den eller spara den som PDF, HTML-sida, Markdown, text eller CSV.

### Nodroller

Noder kan konfigureras med olika roller som påverkar deras beteende i meshet:

| Roll | Beskrivning |
|------|-------------|
| Client | Standardnod för slutanvändare |
| Client Base | Behandlar trafik från favoritnoder med Router Late-prioritet; all annan trafik som Client |
| Client Mute | Tar emot men sänder inte vidare |
| Client Hidden | Som Client Mute, och döljs dessutom från nodlistan |
| Router | Prioriterar vidarebefordran av meddelanden; är vaken för att vidarebefordra |
| Router Late | Infrastrukturnod som sänder om en gång, men först efter alla andra lägen (ger kompletterande täckning) |
| ~~Router Client~~ | ⚠️ **Utfasad** (borttagen i firmware 2.3.15) — kan inte längre väljas; använd Router eller Client i stället |
| ~~Repeater~~ | ⚠️ **Utfasad** (borttagen i firmware 2.7.11) — kan inte längre väljas; använd Router i stället |
| Tracker | Optimerad för positionsrapportering med jämna mellanrum |
| Sensor | Optimerad för telemetrirapportering |
| TAK | Samverkar med TAK-system (skickar och tar emot CoT) |
| TAK Tracker | Endast TAK-positionsrapportering |
| Lost and Found | Skickar sin position till standardkanalen som textmeddelande med jämna mellanrum, för att hjälpa till att återfinna en förlorad nod |

### Välja en roll

De flesta användare bör behålla standardrollen **Client**. Överväg en annan roll när:

- **Router** — Du har en nod på en fast, upphöjd plats med pålitlig ström (tak, kulle). Routers är vakna hela tiden för att vidarebefordra meddelanden åt andra och är avgörande för att utöka meshtäckningen. Använd inte Router på batteridrivna handhållna noder.
- **Router Late** — En infrastrukturnod som alltid sänder om paket en gång, men först efter att alla andra routinglägen fått sin tur. Ger kompletterande täckning för lokala kluster utan att konkurrera med de primära routrarna.
- **Client Base** — Behandlar trafik till och från dina favoritnoder med Router Late-prioritet (så att dessa meddelanden får extra vidarebefordran) och hanterar all annan trafik som en vanlig Client.
- **Client Mute** — Du vill ta emot meshtrafik men inte bidra till vidarebefordran. Användbart för noder som bara övervakar, eller för att minska belastningen i täta områden.
- **Tracker** — En obevakad nod vars enda syfte är att sända sin GPS-position (till exempel ett fordon, ett husdjur eller en tillgång). Sover mellan sändningarna för att spara batteri.
- **Sensor** — En obevakad nod som rapporterar miljötelemetri (temperatur, luftfuktighet, luftkvalitet). Liknande strömprofil som Tracker.
- **TAK / TAK Tracker** — Behövs bara om du samverkar med ATAK/WinTAK-system. Se [TAK-integrering](tak) för detaljer.

> 💡 **Tips:** Meshet fungerar bäst när de flesta noderna är **Client** eller **Router**. För många Client Mute-noder minskar meshets motståndskraft; för många Routers i ett tätt område kan orsaka trängsel. En bra tumregel: en Router per 5–10 Client-noder i ditt område.

### Säkerhetsindikatorer

Varje nod har en säkerhetsikon bredvid sitt namn i nodlistan. Tryck på den för att läsa vad den betyder, och välj **Visa alla betydelser** i dialogen för hela förklaringen. Detaljskärmen visar samma tillstånd i ord, som en rad **Säkerhet** som öppnar samma dialog.

| Ikon | Betydelse | Visas för |
|------|-----------|-----------|
| Person med sköld och bock (grön) | **Verifierad kontakt** — du verifierade nodens nyckel personligen genom att byta kontakt-QR-koder, så dess identitet är bekräftad. Det starkaste förtroendet som listan visar. Din egen anslutna nod har den också | Alla firmwareversioner |
| Nodikon med sköld och bock (grön) | **Signerad nod** — noden signerar sina sändningar med sin identitetsnyckel, så dess identitet är konsekvent över tid, men du har inte verifierat den personligen. På firmware 2.8 visas ikonen enbart utifrån versionen, innan någon signerad sändning har hörts | Firmware 2.8 eller nyare, och alla noder vars signerade sändning din nod har verifierat |
| 🔒 Stängt lås (grön) | **Offentlig nyckelkryptering**: en publik nyckel finns sparad och stämmer, så direktmeddelanden till noden krypteras, om inte din egen nod är licensierad | Firmware före 2.8, eller ingen rapporterad version |
| 🔓 Öppet lås (gul) | **Ingen publik nyckel**: ingen publik nyckel har tagits emot för noden, så direktmeddelanden kan inte skickas dit om inte din egen nod är licensierad. Använd **Begär användarinfo** på nodens detaljsida för att be om en | Firmware före 2.8, eller ingen rapporterad version |
| Överstruken nyckel (röd) | **Olika publik nyckel** — en annan nyckel kom för noden efter att en redan sparats. Undersök innan du litar på den | Alla firmwareversioner |

Varje nod på firmware 2.8 eller nyare signerar sina sändningar, så på den firmwaren är det signerade läget utgångsläget och låsen visas inte.

Direktmeddelanden använder kryptering med publik nyckel, så din nod behöver den andra nodens publika nyckel innan den kan skicka ett. Den vägrar sändningen i stället för att falla tillbaka på kanalkryptering. En licensierad (Ham) nod behöver ingen nyckel: den krypterar aldrig, så dess direktmeddelanden går ut okrypterade, och bara en licensierad nod tar emot dem. Nycklar kommer i nodinfo, vilket är anledningen till att ett öppet lås oftast försvinner av sig självt när noden hörs ordentligt.

En olika nyckel ersätter aldrig nyckeln du redan har. Appen behåller den första nyckel den registrerade och avvisar den nya, precis som firmwaren gör, så att en främmande eller fientlig nodinfo inte i tysthet kan bryta krypterad meddelandetrafik till en kontakt. Nodens detaljsida visar båda nycklarna, **Sparad publik nyckel** och **Ny publik nyckel**; tryck och håll på någon av dem för att kopiera den.

På firmware 2.8 härleds nodnumret från den publika nyckeln, men en nyckel som ger ett valt nummer är lätt att generera, så ett matchande nummer bevisar ingenting. När båda nycklarna ger nodnumret säger varningen det.

Jämför båda nycklarna med ägaren innan du litar på någon av dem. Först när ägaren har bekräftat den nya nyckeln, till exempel efter en återställning av en nod på firmware äldre än 2.8, trycker du och håller på noden medan du är ansluten till din radio, väljer **Ta bort** och låter de två noderna byta nycklar igen. Tar du bort den tidigare än så litar din nod på vilken nyckel den hör först, och den kanske inte är ägarens.

## Snabbåtgärder

Från nodlistan kan du:
- **Tryck** på en nod för att visa dess detaljsida
- **Tryck och håll** för snabbåtgärder:
  - **Meddelande**, för att öppna ett direktmeddelande
  - **Ange visningsnamn**, för att ge noden ett [lokalt namn](#visningsnamn)
  - **Lägg till i favoriter** eller **Ta bort från favoriter**
  - **Stäng av aviseringar** eller **Slå på aviseringar**, visas bara när din egen nod har rapporterat firmware 2.7.18 eller nyare
  - **Traceroute**, som visar **Traceroute om** *N* **s** och är avstängd i 10 sekunder efter varje traceroute-begäran
  - **Öppna kompass**, för en nod med position
  - **Öppna mesh-vy**, för en nod med position på en telefon som stöder [AR-mesh-vyn](map-and-waypoints#ar-meshvy)
  - **Ignorera** eller **Ta bort från ignorerade**
  - **Ta bort**

Medan en nod är ignorerad är dess favorit-, meddelande-, traceroute- och borttagningsåtgärder avstängda.

Tryck och håll i stället på **din egen nod** så får du en egen meny, med bara dessa åtgärder, var och en visad endast medan noden är ansluten:

- **Uppdatera status** öppnar skärmen Användarinställningar med markören redan i fältet Statusmeddelande. Den kräver firmware 2.7.20 eller nyare med statusmeddelandemodulen. Se [Inställningar — Radio och användare](settings-radio-user) för själva fältet.
- **Redigera namn** öppnar [Inställningar — Radio och användare](settings-radio-user), där du ändrar namnet din nod sänder till alla.
- **Dela kontakt** öppnar [kontaktdialogen](#dela-en-kontakt), på firmware 2.6.8 eller nyare.

## Dela en kontakt

På en nods detaljskärm trycker du på **Dela kontakt** för att skapa en länk och en QR-kod för den noden. Från samma dialog öppnar **Dela länk** Androids delningsmeny med QR-koden bifogad som bild, så att mottagaren kan skanna den från en annan skärm (på datorn sparar **Spara QR-kod** koden som PNG i stället). **Skriv till NFC-tagg** sparar den på en skrivbar NFC-tagg, och **Kopiera** lägger den på urklippet. Medan dialogen är öppen och framför dig erbjuder telefonen också samma länk till alla NFC-läsare, så att någon kan ta kontakten genom att hålla sin telefon mot din utan någon tagg.

Om du delar din egen kontakt på detta sätt markeras den som personligen verifierad, så den som importerar den ser ikonen **Verifierad kontakt** i stället för den signerade. Att vidarebefordra någon annans kontakt skickar bara vidare det din app redan har sparat om dem.

### Skriva ut ett namnskylt

På en Android-telefon med Bluetooth skriver **Skriv ut etikett** i samma dialog ut kontakten som ett namnskylt på en Niimbot D110-etikettskrivare laddad med 12 mm stansade etiketter, eller på en Niimbot B1 laddad med 50 mm breda stansade etiketter. Skylten bär kontaktens QR-kod, dess korta och långa namn och dess nod-ID. På en D110 sitter ett kortnamn som är en enda emoji till höger som en nål, och det långa namnet blir den stora raden.

Utskriftsbladet visar etiketten så som den kommer att skrivas ut. Välj **Etikettlängd** för att matcha rullen: 30 mm eller 40 mm på en D110, där en 40 mm-etikett lägger till ett rubrikband, och 30 mm, 50 mm rund eller 80 mm på en B1. En B1 skriver ut ett kort med ett rubrikband över toppen, namnen och nod-ID till vänster och QR-koden till höger; 80 mm-kortet är samma, bara större. En rund etikett har bandet över toppen, kortnamnet över QR-koden och det långa namnet och nod-ID under den. Bladet lägger ut etiketten för D110 tills en B1 har anslutits, och från då på för den skrivare som användes senast. Slå på skrivaren, stäng Niimbot-appen om den är öppen, och tryck på skrivaren när den dyker upp under **Skrivare**, tryck sedan på **Skriv ut**. Appen minns längden och skrivaren, och ansluter till den skrivaren igen nästa gång den är på och bladet är öppet. Skrivaren har sin egen Bluetooth-anslutning, så din nod förblir ansluten.

Ett långt namn som gör QR-koden för tät för att skannas förkortas bara inne i koden, inte på etiketten. Ett namn som är för långt för att få plats på etiketten kapas med en ellips (…). När skrivaren stannar säger bladet varför, till exempel öppet lock eller slut på etiketter.

För att lägga till någon annans kontakt använder du importknappen i nodlistan och väljer **Skanna delad kontakts QR-kod**, **Skanna delad kontakt via NFC** eller **Ange delad kontakts länk**. Appen ber dig bekräfta med **Importera delad kontakt?**, och varnar när kontakten redan finns hos dig.

## Visningsnamn

Du kan ge vilken nod som helst ett lokalt visningsnamn som ersätter dess långa namn i nodlistan, nodinformationen, meddelanden, aviseringar, kartor och widgeten för nodspårning. Ställ in det från nodens meny för långt tryck (**Ange visningsnamn**) eller från kortet **Visningsnamn** i nodinformationen. Att spara ett tomt namn tar bort det. Namn är begränsade till 36 byte UTF-8, samma gräns som i Apple-appen.

Avataren visar alltid nodens sända kortnamn. Medan ett visningsnamn är inställt visar nodinformationen nodens sända långa namn på en rad **Långt namn** under namnet, så att det riktiga namnet förblir läsbart.

Visningsnamn sparas bara på den här enheten. De skickas aldrig över meshet eller lämnas till en annan app, så QR-koder, kontaktdelning, öppnande av en position i en kartapp och exporter av meddelanden, noddatabas och GPX använder alla nodens riktiga namn. App-säkerhetskopior inkluderar visningsnamn, precis som anteckningar. Att ta bort en nod tar också bort dess visningsnamn.

Din egen nod kan också ha ett visningsnamn, från kortet **Visningsnamn**. Posten **Redigera namn** i din egen nods meny för långt tryck gör något annat: den ändrar namnet din nod sänder till alla.

## Filtrering och sortering

### Textsökning

Skriv i fältet **Filter** för att filtrera noder efter långt namn, kortnamn, nod-ID (i hex eller decimalt) eller statusmeddelande. Listan uppdateras medan du skriver, och raden ovanför fältet räknar noder online, visade och totalt.

### Filterväxlar

Sorteringsknappen i slutet av sökfältet öppnar en meny med sorteringsalternativen under **Sortera efter** och dessa växlar under **Filtrera efter**.

| Filter | Beskrivning |
|--------|-------------|
| **Dölj offline-noder** | Visa bara noder som hörts under de senaste 2 timmarna |
| **Visa bara direkta noder** | Visa bara noder som din nod hörde direkt via LoRa, utan relä emellan. Noder som hörts via MQTT utelämnas |
| **Inkludera okända** | Visa noder som inte har skickat användarinfo ännu. **På som standard**, så att en nod som hörts innan dess info kommer förblir synlig; dessa har en märkning som visar att de är ofullständiga, och de kan inte få direktmeddelanden förrän deras användarinfo ger en publik nyckel, om inte din egen nod är licensierad. Då tar bara en licensierad nod emot meddelandet |
| **Uteslut infrastruktur** | Dölj infrastrukturnoder med roll (Router, Router Late, Client Base och äldre Repeater-noder) och alla noder som inte kan få meddelanden, oavsett roll |
| **Uteslut MQTT** | Dölj noder som bara hörts via MQTT-internetbryggan |
| **Dölj ohörda noder** | Dölj noder som din egen nod inte har hört sedan dess LoRa-inställningar ändrades. Av som standard, och gör ingenting om din nod inte kör firmware 2.8.1 eller nyare |
| **Endast signerade** | Visa bara noder vars signerade sändningar din nod faktiskt har hört och verifierat. Strängare än ikonen: en nod på 2.8 visas som signerad utifrån sin firmwareversion innan någon signerad sändning anländer, och en kontakt som verifierats personligen på äldre firmware är inte signerad alls |
| **Endast krypterade** | Visa noder med en matchande publik nyckel sparad, den nyckel ett krypterat direktmeddelande behöver. En nod med nyckelavvikelse utesluts |
| **Visa bara ignorerade noder** | Ersätt listan med de noder du ignorerat. Alla andra noder döljs medan detta är på, och en banderoll överst i listan tar dig tillbaka |

### Noder som inte hörts på dina nuvarande inställningar

När din nods LoRa-inställningar ändras — en annan preset, region eller frekvensplats — finns noder som hörts under de gamla inställningarna kvar i listan,
men de går inte längre att nå. På firmware 2.8.1 eller nyare markerar appen dem med en orange senast-hörd-tid
och en överstruken signalikon,
och visar en banderoll överst i listan: **N noder hördes inte på dina nuvarande LoRa-inställningar**. Antalet utelämnar dina favoriter,
din egen nod och noder som bara hörts via MQTT.

Banderollen erbjuder två åtgärder:

- **Behåll** stänger banderollen och lämnar alla noder kvar. Appen kommer ihåg valet för var och en av dessa noder, så banderollen
  återkommer bara för noder du inte behållit. En behållen nod som din nod hör igen glöms, och räknas igen efter en senare
  ändring av inställningarna.
- **Ta bort** ber om bekräftelse och raderar sedan alla noder som banderollen räknade.

**Ta bort** är en massradering och det finns ingen ångra, så använd **Behåll** om du förväntar dig att byta tillbaka till de gamla inställningarna.
Borttagna noder dyker upp igen om din nod hör dem igen.

Filtret **Dölj ohörda noder** gör samma döljning utan att radera något.

### Sorteringsalternativ

| Sortering | Beskrivning |
|------|-------------|
| **Senast hörd** | Senast hörda noder först |
| **A-Z** | Sorterad efter nodens långa namn |
| **Avstånd** | Närmaste noder först (kräver att positioner delas) |
| **Hopp bort** | Färst antal relähopp först |
| **Kanal** | Grupperad efter kanalindex |
| **via MQTT** | Grupperad efter MQTT kontra nod-hörd |
| **via favorit** (standard) | Favoritnoder först, sedan resten |

## Noder per hopp

Tryck på histogramikonen för hopp i nodlistans verktygsrad för att öppna **Noder per hopp**, ett stapeldiagram över hur många noder som finns på varje hoppavstånd (0 = direkt, 1 = ett relä bort, och så vidare). Filtrera diagrammet till ett fönster för senast hörd — **Alla**, **1 timme**, **8 timmar** eller **24 h** — för att jämföra den senaste timmen med en längre period och bedöma hur upptaget och utspritt ditt lokala mesh är.

## Nodinformation

Om du trycker på en nod öppnas detaljvyn med omfattande information. Se [Nodmätvärden](node-metrics) för fullständiga detaljer om mätvärden och telemetri.

Signalkvaliteten bedöms mot din modempreset. Samma SNR kan vara bra på en långräckviddspreset och dålig på en snabbare. SNR-färgerna för traceroute och grannhämtning använder också den presetten. RSSI-texten har egna styrkefärger; den påverkar kvalitetsbedömningen bara när en mätning av brusgolvet också finns.

Kortet Detaljer visar nodens kortnamn, roll, statusmeddelande, ID:n, senast hörd-tid, hopp bort, drifttid, SNR och RSSI, transporten den senast hördes över, dess **Säkerhet**-läge och dess publika nyckel:

![Avsnitt med nodinformation](../../assets/screenshots/nodes_detail_section.png)

Inbyggda statusindikatorer visar viktiga mätvärden med en blick:

| Indikator | Skärmbild |
|-----------|------------|
| Signalkvalitet | ![Signal](../../assets/screenshots/nodes_signal_info.png) |
| Batterinivå | ![Batteri](../../assets/screenshots/nodes_battery_info.png) |
| Antal hopp | ![Hopp](../../assets/screenshots/nodes_hops_info.png) |
| Senast hörd | ![Senast hörd](../../assets/screenshots/nodes_last_heard.png) |
| Avstånd | ![Avstånd](../../assets/screenshots/nodes_distance_info.png) |

### Status för maskinvarustöd

När en nods maskinvara känns igen namnger detaljvyn enheten och markerar dess supportstatus, hämtad från det ursprungliga projektets enhetsregister i stället för från appen:

| Märke | Betydelse |
| --- | --- |
| Ros (grön) | **Stöds** — maskinvara som det ursprungliga projektet aktivt stöder |
| Skiftnyckel (himmelsblå) | **Oberoende tillverkares maskinvara** — byggd och testad av en oberoende tillverkare, visas som egen nivå oavsett om projektet har befordrat den ännu |
| Overifierad (röd) | **Stöds av gemenskapen** — maskinvara som projektet inte aktivt stöder, inklusive äldre kort |

Etiketten följer alltid med märket, så statusen förmedlas aldrig enbart med färg.

### 3D-enhetsmodell

När Meshtastic webbflasher har en 3D-modell av nodens maskinvara bär enhetsbilden på detaljskärmen en 3D-märkning. Tryck på den för att öppna modellen i helskärm, där ett drag vrider den. På Google Play-byggen placerar **Visa i ditt utrymme** modellen på en riktig yta i verklig storlek via ARCore, och på Android 10 och senare sparar avtryckaren vyn till Bilder/MT_SW. FOSS- och skrivbordsbyggen visar modellen utan AR-vyn.

Modellen kan även vridas i webbläsaren och på iPhone och iPad, också utan AR-vy.

Bananknappen (**Banan för skala**) ställer en banan i verklig storlek bredvid enheten, i modellvisaren och i AR-vyn. Bananen är 185 mm (7,3 tum) hög, så den visar hur stor enheten är. Den är avstängd varje gång du öppnar modellen.

### Enhetslänkar ("Jag vill ha en")

När en nods maskinvara känns igen visar detaljvyn ett fällbart avsnitt **"Jag vill ha en"** med länkar till platser där du kan köpa eller läsa mer om enheten: tillverkarens produktsida, produktvarianter och regionala marknadsplatser (till exempel AliExpress, Amazon och stödda återförsäljare), filtrerade till ditt land. Varje länk öppnas via omdirigeringstjänsten `msh.to`. Enheter utan matchande länkar visar inte avsnittet.

En fullständig, bläddringsbar katalog över alla länkar finns också under **Inställningar → Enhetslänkar**. Posten är dold medan du har Inställningar öppna för en fjärrnod.

Några av dessa är affiliatelänkar. Båda platserna säger det ovanför länkarna: produktlänkar kan vara affiliatelänkar, och köp kan ge Meshtastic en provision.

### Fjärrskal

**Öppna terminal**, i nodens kort **Administration**, öppnar ett skal på en Linux-nod som kör `meshtasticd` 2.8.2 eller nyare, överfört via meshet. Noden tar bara emot det från en nod vars publika nyckel finns i dess lista **Säkerhet → Admin-nyckel**, samma lista som fjärradministration använder. Skalet är av om operatören av noden inte slår på det, med `DMShell: true` under `Security` i dess `config.yaml`. Appen startar först administrationssessionen om det inte finns någon, och kortets titel visar om den är aktiv. Raden kan dyka upp på vilken `meshtasticd`-nod som helst innan appen känner till dess firmwareversion; en äldre nod vägrar skalet när det öppnas. Terminalen tar hela fönstret. Om noden aldrig svarar säger skärmen det efter en minut; en nod med skalet avstängt svarar inte alls.

Meshet bär några hundra byte per sekund, och terminalen är byggd kring det:

- När noden har ekat det första tecknet på en rad visas det du skriver **understruket** vid markören tills noden ekar tillbaka det. Vid en prompt som inte eka, till exempel ett lösenord, visas ingenting av det du skriver; i radläge maskerar kommandorutan sin text och håller den borta från historiken.
- Underrubriken visar den uppmätta rundresan. När noden slutar svara visar en rad överst i terminalen hur länge sedan den senast hördes.
- De två raderna med extra tangenter ger **ESC**, **TAB**, piltangenter, **HOME**, **END**, **PGUP** och **PGDN**. **CTRL** och **ALT** är kvardröjande: tryck en gång för att gälla nästa tangent, två gånger för att låsa, en tredje gång för att släppa. **CTRL** och sedan **c** avbryter ett pågående kommando. Ett fysiskt tangentbords Ctrl och Alt fungerar som vanligt.
- **Radläge**, i menyn **⋮**, ger dig en kommandoruta: varje kommando skickas i en enda sändning, **↑** och **↓** hämtar tidigare kommandon utan att fråga noden, och chips erbjuder vanliga kommandon för en `meshtasticd`-värd. Det är det billigaste sättet att använda skalet på ett upptaget mesh.
- Menyn **⋮** klistrar också in från urklippet och ändrar textstorlek.

Färger, framstegsrader och `clear` visas som i en skrivbordsterminal. Helskärmsprogram som `vi` eller `top` ritar om hela skärmen för varje tangent, vilket meshet inte klarar, så terminalen visar en notis i stället.

## När inga noder visas

Listan förblir tom tills din nod hör en annan nod.

- **Ingen enhet ansluten** — appen är inte ansluten till någon nod. Se [Anslutningar](connections).
- **Söker efter noder** — noden är ansluten och lyssnar, men inget har kommit än. Kontrollera att dess region och modempreset matchar meshet runt dig, och låt **Inkludera okända** vara på så att en nod som ännu inte har skickat sitt namn ändå visas. Se [Inställningar — Radio och användare](settings-radio-user).
- En nod du förväntar dig saknas — kontrollera filterväxlarna. **Visa bara direkta noder**, **Uteslut MQTT** och **Uteslut infrastruktur** döljer var och en en hel kategori av noder.

## Relaterade ämnen

- [Nodmätvärden](node-metrics) — detaljerade telemetriinstrumentpaneler för varje nod
- [Meddelanden och kanaler](messages-and-channels) — skicka ett direktmeddelande till en nod
- [Karta och vägpunkter](map-and-waypoints) — visa nodpositioner geografiskt
- [Lokal meshupptäckt](discovery) — traceroute och grannhämtning för topologiutforskning
- [Signalmätare](signal-meter) — förstå vad signalstaplarna betyder
