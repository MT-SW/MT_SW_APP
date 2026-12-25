---
title: Karta och waypoints
parent: Användarguide
nav_order: 6
last_updated: 2026-12-22
description: Visa nodernas positioner på kartan, skapa och dela waypoints, hantera kartlager, Site Planner och signalmätningar samt styr positionsdelning och integritet.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Karta och waypoints

Kartskärmen visar nodernas geografiska positioner i din mesh, tillsammans med delade waypoints.

I webbappen fungerar kartan, nodkartor, spår, traceroute-kartan och upptäcktskartan på MapLibre, och [Site Planner](#site-planner) och [kartlager](#kartlager) fungerar där också. Importerade filer och täckningsuppskattningar gäller tills du laddar om eller stänger webbläsarfliken, och `.kmz`-filer kan inte importeras. Offlinekartor och terrängnedladdningar finns endast i Android- och skrivbordsappen.

## Kartvy

Kartan visar:
- **Nodpositioner** – färgade markörer för varje nod som rapporterar plats
- **Waypoints** – delade intressepunkter
- **Din position** – din aktuella GPS-plats

### Nodmarkörer

Varje nod som rapporterar en position visas som en **nodbricka**-markör med nodens kortnamn. Brickan färgas av nodens egen identitetsfärg (en stabil färg härledd från nodnumret) – samma bricka som i nodlistan, så en nod ser likadan ut överallt. Markörens färg visar **inte** om noden är online eller offline. När en nods position uppdateras i realtid pulserar dess markör kort. Tryck på en bricka för att öppna nodens detaljer.

### Kartkontroller

- **Zooma** – nyp eller använd knapparna +/-
- **Panorera** – dra för att utforska
- **Centrera** – tryck på platsknappen för att följa din position
- **Tryck på nod** – tryck på en nodmarkör för att visa detaljer

Den flytande verktygsraden ger snabb åtkomst till kompassen, väljarna för kartyp och lager, nodfilter, Site Planner och positionsspårning. Tryck på kompassen för att rikta kartan med norr uppåt, eller tryck på platsknappen för att följa din aktuella position. Medan kartan följer dig slår kompassen i stället på och av låset för riktning, så kartan roterar med telefonen. I **Google Play**-versionerna tillkommer en uppdateringsknapp bland dem när ett nätverkslager visas; i **FOSS** och **Skrivbord** uppdaterar du i stället ett nätverkslager från dess egen rad i lagerbladet.

![Kartans flytande verktygsrad med kompass, filter, uppdatering och platskontroller](../../assets/screenshots/map_controls_overlay.png)

### Filtrera kartan

Tryck på filterknappen i den flytande verktygsraden för att öppna **Filtrera karta**. **Visa** styr vad som ritas: **Endast favoriter**, **Visa waypoints**, **Visa precisionscirklar** och ett reglage som döljer noder som inte hörts på länge. **Nodroller** är en bricka per enhetsroll, plus **Alla** för att visa varje roll; en vald bricka betyder att den rollen visas. **Noder** begränsar urvalet ytterligare med **Dölj offlinenoder**, **Visa endast direkta noder**, **Endast signerade**, **Endast krypterade**, **Exkludera MQTT**, **Visa ignorerade noder** och **Inkludera okända** – samma regler som nodlistans [filterreglage](nodes).

En prick på filterknappen betyder att minst ett filter döljer noder – kontrollera den innan du drar slutsatsen att meshen är tyst. Om du stänger av **Visa waypoints** döljs varje waypoint, även dina egna. **Visa ignorerade noder** lägger till dem på kartan i stället för att visa endast dem – till skillnad från nodlistans **Visa endast ignorerade noder**.

## AR-meshvy

Meshvyn ritar noder och waypoints över telefonens kamera, var och en i den riktning och på den höjd där den står, med avstånd och åldern på dess position. Den kräver en bakre kamera och en orienteringssensor, så den visas endast på Android-telefoner som har båda, i både Google Play- och FOSS-versionerna. Den finns inte på skrivbordet. Vid öppning frågar den först efter kameraåtkomst och sedan efter plats.

Tryck på meshvyknappen (**Öppna meshvy**) bland kartans knappar, bredvid planeraren, för att se hela meshen. Vyn öppnas först som **terrängpanorama**: horisonten runt om sett från där din nod står (dess position och höjd), med noderna placerade mot den. Du ändrar platsen med knappen "Från": din nod (standard), den här telefonen, valfri annan nod med en position, eller en position som du skriver in för hand. Antennhöjden beräknas som standard utifrån nodens höjd över havet ("Från nod") och kan ställas in för hand (2, 5, 10, 20, 30 m). Noder ritas som på kartan (en färgad bricka med kortnamnet) med en **grön** kant när de står över åsen framför dem och en **röd** när en ås döljer dem. Dra för att vrida vyn, välj terrängområde (2, 5, 15, 25, 40, 80 eller 100 km; det laddar bara terräng) och separat "Noder upp till" (25, 50, 100, 200, 500 eller 1000 km; 100 km som standard; noder utanför terrängområdet ritas fortfarande och döljs endast av kullar inom den laddade terrängen), och tryck på en nod för att öppna dess detaljer. "Alternativ" anger höjden på antennerna för de visade noderna, radiohorisontfaktorn (4/3, eller 1 för en rent geometrisk), synfältet (60°–360°) och att endast noder i sikte och namnen visas. I "Alternativ" kan du också slå på **Byggnader** (av som standard): horisonten höjs av byggnader från OpenStreetMap. Du laddar ner dem en gång ("Ladda ner byggnader", runt din anslutna radio: alla byggnader upp till 15 km, endast de höga – åtta våningar eller 20 m och uppåt – vid 25, 50 eller 100 km) och de läses från enheten, så att öppna panoramat förblir snabbt; "Ta bort sparade byggnader" tar bort dem. Det är endast geometri: en nod i sikte kan ändå vara utom radiräckvidd, vilket avgörs av länkprofilen i planeraren. Terrängen kommer från samma källa som planeraren (internet behövs) och metoden från Horizon-vyn i MeshRF (GPL-3.0). Kameraikonen överst växlar till kameravyn som beskrivs nedan, och tillbaka från kameran återgår till panoramat. Ett spår eller en traceroute öppnas direkt i kameravyn. Vyn filtreras av samma inställningar i **Filtrera karta** som kartan. Nodlistans meny vid tryck och håll, en nods detaljsida, dess kompassblad, dess positionslogg och en traceroute-karta öppnar också vyn. Öppnad från en nod visas endast den noden, plus spåret eller rutten du kom från. Panoramat vrids med telefonen (knappen **Kompass**; att röra vyn stänger av kompassen så att du kan titta runt för hand). Knappen **Flytta** visar samma karta som huvudkartan (bakgrundskarta, zoom, noder som färgade brickor) med ett kors i mitten: flytta det och släpp, så ritas panoramat om från den nya platsen, var som helst i området (**Tillbaka till min nod** återställer standardplatsen). Omkopplaren **Endast favoriter** under "Alternativ" visar endast favoritnoder. Noder som inte rapporterar en exakt position får **noggrannhetscirklar**: en markcirkel på flyttakartan, en oval lika stor som osäkerheten i panoramat; stäng av dem under "Alternativ". Intervallet, antennhöjderna, radiohorisontfaktorn och nodintervallet kommer ihåg. Vyn använder samma färger som resten av appen. Under "Alternativ" finns också **Offlineterräng**: knappen "Spara terräng" sparar på enheten terrängen runt platsen du tittar från, för varje intervall upp till det som valts i "Hur mycket terräng som ska sparas" (2, 5, 15, 25, 40, 80 eller 100 km; 100 km som standard) (det tar från ungefär tio till några tiotal MB, och storleken visas). Den sparade terrängen fungerar utan internet och både panoramat och länkplaneraren använder den; "Ta bort sparad terräng" tar bort den. Terrängens utseende (utjämnade åsar, dalimma, bergstextur, skog, varmt lågt solljus) beror på inställningen **Panoramakvalitet** under "Fler alternativ": _Automatisk_ (standard: börjar på bästa och sänker sig själv när bilden hackar), _Bäst_, _Mycket bra_ eller _Bra_ (lätt). Ett manuellt val stänger av det automatiska läget. Åsarna har en glasaktig gradient med en ljus kontur; bergs- och skogstexturen (korn och mörk skog på sluttningarna) slås på separat med inställningen **Bergs- och skogstextur** (av som standard).

- **Tryck** på en nod för att öppna dess detaljsida, eller på en waypoint för att öppna dess info.
- **Tryck och håll** på en nod eller waypoint för att hitta den. Vyn visar hur långt du ska vrida och luta, telefonen tickar när du närmar dig, och den pulserar när du är på målet.
- En nod vars positionsosäkerhet täcker din egen plats har ingen meningsfull riktning, så den hamnar i stället på radarn längst ned. Peka telefonen nedåt för att förstora radarn.
- Waypoints geofences ritas upp som kontur, och vyn säger när du är innanför en.
- [Signalmätnings](#signalmätning)-sessioner som visas på kartan målas på marken runt dig, i samma färger, ut till ungefär 300 m. Medan en mätning spelar in säger vyn det med antalet avläsningar, så att du kan gå en rutt och se täckningen fyllas i.

När telefonens position saknar höjd står målen i nivå med dig, och vyn anger att höjden är ungefärlig. Utan kameraåtkomst, eller när telefonen är för varm, fortsätter vyn som en kompass.

## Waypoints

Waypoints är delade intressepunkter, synliga för alla i din mesh.

### Skapa en waypoint

Din nod måste vara ansluten – kartan ignorerar ett tryck och håll när den inte är det, eftersom en sparad waypoint betyder att den sänds till meshen.

1. Tryck och håll på kartan på önskad plats.
2. Ange ett namn och valfri beskrivning.
3. Välj en ikon/emoji för waypointen.
4. Tryck på **Skicka** för att dela den med meshen.

Waypoints sänds alltid till hela meshen på den primära kanalen. Till skillnad från ett meddelande kan en waypoint inte riktas till en enskild kanal eller skickas som direktmeddelande.

### Egenskaper för waypoints

| Egenskap | Beskrivning |
|----------|-------------|
| Namn | Kort identifierare (högst 29 tecken) |
| Beskrivning | Valfri längre beskrivning |
| Ikon | Visuell markörsemoji på kartan |
| Låst | Om den är låst kan endast skaparen ändra eller ta bort den |
| Utgångsdatum | Valfri tidpunkt för automatisk borttagning |
| Geofence | Valfritt område för in- och utlarm – se [Waypoint-geofences](#waypoint-geofences) |

### Utgång för waypoints

En waypoint finns kvar tills den tas bort, om du inte slår på **Utgår** i waypointredigeraren. Omkopplaren sätter utgången åtta timmar framåt; ändra den med väljarna **Datum** och **Tid**. När tiden har passerat tas waypointen bort, vilket passar tillfälliga markörer som samlingsplatser, faror eller mötesplatser.

Utgångna waypoints döljs automatiskt från kartan så att de inte stökar till bilden. Nedräkningen baseras på den absoluta tid du valde, inte en varaktighet från när waypointen skapades eller togs emot.

### Waypoint-geofences

Vilken waypoint som helst kan också definiera en **geofence** – ett larmområde – så att du eller andra får ett meddelande när en nod går in i det eller lämnar det:

1. Ange en **geofence-radie** från förinställda brickor (eller **Av** för att stänga av), eller tryck på **Ange område på karta** och sedan på kartan på den plats dit cirkeln runt nålen ska nå (en egen radie).
2. När ett område är satt slår du på **Meddela vid inträde** och/eller **Meddela vid utträde**.
3. Valfritt: aktivera **Endast favoriter** för att begränsa larmen till dina favoritnoder.

Eftersom waypoints (och deras geofences) sänds till hela meshen är det bara **skaparen** som larmas som standard. Om någon annan delar en waypoint med geofence med dig erbjuder dess detaljvy ett val **Meddela mig om passager** så att du också kan få in- och utlarm för den.

### Hantera waypoints

- Tryck på en waypoint för att se dess namn, beskrivning och geofence-radie. I **Google Play**-versionerna öppnar första trycket markörens infobubbla – tryck på bubblan för att öppna waypointen själv
- **Låsta waypoints** kan endast ändras på meshen av noden som låste dem
- Olåsta waypoints kan redigeras av alla medlemmar i meshen medan de är anslutna till en nod – att spara sänder om waypointen
- Att bekräfta en borttagning tar bort din egen kopia. För att ta bort den även från alla andras kartor väljer du **Ta bort för alla** i borttagningsdialogen; rutan visas endast för en waypoint du får ändra (olåst, eller låst av dig) och endast medan du är ansluten

## Kartlager

Tryck på lageikonen på kartan för att öppna **Hantera kartlager**. Där importerar du egna överlägg i formaten `.kml`, `.kmz` eller GeoJSON, inklusive KMZ-marköverlägg (georefererade bilder, till exempel exporterade topo- eller flygbildsrutor), som läggs över deras angivna gränser. Lägg till ett genom att välja en fil med **Lägg till lager**, öppna en fil med MT_SW eller dela den till appen från en annan app. En fil som öppnas eller delas på detta sätt avvisas om den är över 50 MB (10 MB för GeoJSON). **Lägg till nätverkslager** tar i stället ett namn och en `https://`-URL som pekar på en KML- eller GeoJSON-fil (`http://` fungerar också på skrivbordet, men på Android endast för `localhost`); lagret får sedan en egen uppdateringsknapp i bladet. Bladet rullas som en enda sida, så lagerlistan går att nå även under en lång lista med nedladdade områden. I **Google Play**-versionerna uppdaterar verktygsradens uppdateringsknapp samtliga synliga nätverkslager på en gång.

Ett lagers storlek begränsas för att skydda minnet: ett GeoJSON-lager över 10 MB och en KML eller KMZ över 50 MB avvisas vid import och ritas inte, och en `.json`-fil som inte är GeoJSON avvisas. I **Google Play**-versionerna lämnas ett lager med mer detalj än kartan har plats att rita oritat, och ett meddelande anger lagret.

Importerade lager visas med en omkopplare för att visa/dölja varje lager och ett alternativ för att ta bort det. Varje lager – importerat eller inbyggt överlägg – har sitt eget reglage för opacitet när det är påslaget, så att ett överlägg kan tonas ned i stället för att bara stängas av. Det fungerar i Google Play-versionen, FOSS-versionen och **Skrivbord**, som delar samma lagerlager och filväljare.

### Site Planner

**Site Planner** uppskattar RF-täckningen för en sändare och ritar den på kartan som ett färgkodat överlägg. Öppna den med knappen Site Planner i kartans verktygsrad, eller från en nods detaljsida med **Uppskatta täckning** (visas endast för noder med känd position). Formuläret har fyra avsnitt:

- **Plats / sändare**: namn, latitud och longitud, **Sändareffekt (W)**, **Frekvens (MHz)**, **Antennhöjd (m)** och **Antennförstärkning (dBi)**. Brickor som **Använd aktuell nodplats** och **Använd kartans mitt** fyller i koordinaterna.
- **Mottagare**: **Mottagarkänslighet (dBm)** och **Mottagarhöjd (m)**.
- **Simuleringsalternativ**: **Maximalt räckvidd (km)**, från 1 till 150.
- **Visning**: **Färgpalett**.

Tryck på **Uppskatta täckning** för att köra den. Appen beräknar uppskattningen själv, med propageringsmodellen ITU-R P.1812 över Mapterhorn-terräng, i Google Play-, FOSS-, skrivbords- och webbappen. Terrängen laddas ner första gången ett område uppskattas, så det steget kräver nätverksanslutning; misslyckas det kommer formuläret tillbaka med en anmärkning om att kontrollera anslutningen. Den färdiga uppskattningen läggs till under **Hantera kartlager** som ett täckningsuppskattningslager, och kartan flyttar sig till den.

### Signalmätning

Site Planner förutsäger täckning; **Signalmätning** mäter den. Slå på **Spela in** längst ned i lagerbladet och gå eller kör med din radio. Varje paket som radion hör över LoRa loggas med sin signalstyrka (RSSI och SNR) och telefonens plats vid det tillfället. Mätningen lyssnar bara: den skickar ingenting till meshen.

![Signalmätningens kontroller för inspelning av en session, med färgförklaringen, värmekartsomkopplaren och två sessioner i listan](../../assets/screenshots/map_signal_survey.png)

Varje gång du slår på **Spela in** startar en ny session, och när du stänger av den avslutas den. Sessionen ritas på kartan medan den spelas in: färgade rutor längs din rutt, där varje ruta representerar den tydligaste avläsningen som gjorts inom den. Rutorna är ungefär 50 m breda på gatunivå och blir större när du zoomar ut, så en mätning förblir synlig i stadsskala.

- **Färger** betygsätter rutans bästa SNR mot modempresetet sessionen spelades in på, samma betyg som signalmätaren använder: grönt är bra, gult godtagbart, orange dåligt och rött för svagt för att lita på. Se [Så fungerar signalmätaren](signal-meter).
- **Tryck på en ruta** för dess SNR och RSSI, hur många avläsningar den innehåller, hur många noder som hördes där och när den senaste kom. Linjer går från rutan till varje nod som hörts där direkt, i färgen för den nodens signal, så att du kan se vilken nod som täcker vilken gata. En linje slutar där noden rapporterar sin position, med den precision den delar; en nod som inte delar någon position får ingen linje.
- **Visa som värmekarta** byter rutorna mot en jämn glöd i samma färger. Varje färg glöder där rutten gick genom rutor med det betyget, så en plats där du stod en stund glöder inte starkare än en du körde förbi. Rutor kan inte tryckas på medan värmekartan visas.
- **I [AR-meshvyn](#ar-meshvy)** målas de synliga sessionerna på marken runt dig.
- **Sessioner** listas under omkopplaren, nyaste först. Ögat visar eller döljer en session på kartan, nedladdningsknappen exporterar dess avläsningar som CSV till en fil du väljer, och papperskorgen tar bort den.

Inspelningen är av tills du slår på den, och förblir på tills du stänger av den eller appen stängs av, så den fortsätter använda platsen medan appen körs i bakgrunden. Avläsningarna sparas per radio. De stannar på din enhet om du inte exporterar dem, och de ingår i en databassäkerhetskopia. En avläsning placeras där radion är: med radions egen GPS när dess senaste fix är under 15 sekunder gammal, annars med telefonens fix om den är under 15 sekunder gammal och har en noggrannhet på 50 m, eller inte anger någon noggrannhet alls. En radio med fast position, eller en GPS som rapporterar att den står still, placeras på den positionen. För en radio som är ansluten över nätverket används telefonens plats endast medan radion inte rapporterar någon egen position, eftersom radion kan vara någon annanstans. Utan något av dessa loggas ingenting; raden under **Spela in** anger vad som saknas, med en knapp för att ge åtkomst eller öppna platsinställningarna. Inspelningen pausas också medan ingen radio är ansluten och under de första 15 sekunderna efter anslutning. Signalmätning fungerar på Android, iPhone/iPad och dator. En dator har ingen egen plats, så den använder endast GPS-positionen för den anslutna radion; tills radion har rapporterat en, säger raden under **Spela in** att den väntar på den.

## Positionsdelning

### Aktivera positionsdelning

Din nod delar sin GPS-position utifrån:
- **Sändningsintervall** – dela positionen med en fast timer
- **Smart position** – dela endast när du har flyttat tillräckligt långt; **Minsta intervall** anger kortaste tiden mellan sändningar och **Minsta avstånd** hur långt du måste flytta dig
- **Fast position** – publicera en latitud, longitud och höjd som du anger för hand i stället för GPS-avläsningen
- **GPS-läge** – **Aktiverad**, **Inaktiverad** eller **Finns inte** på denna hårdvara; erbjuds endast medan **Fast position** är av

Ställ in positionsbeteendet under **Inställningar → Enhetskonfiguration → Position**, och när du sparar startar noden om. Utan anslutning öppnas skärmen skrivskyddad, med en uppmaning att ansluta innan något ändras. För hela fältlistan, se [Inställningar – Radio och användare](settings-radio-user).

### Integritet

> 🔒 **Integritet:** Positionsdata sänds till alla noder på din kanal. Om du inte vill dela din plats, ställ **GPS-läge** på **Inaktiverad**, eller använd en **Fast position** någon annanstans. För att fortsätta dela en position utan att peka ut dig exakt, redigera kanalen under **Inställningar → Kanaler**, stäng av **Exakt position** och ställ reglaget under den – kanalen publicerar då ett ungefärligt område, visat som ± ett avstånd, i stället för en exakt punkt. En kanal som inte är säkert krypterad (en ensam byte som nyckel, standardnyckeln, eller ingen nyckel på den primära kanalen eller på en sekundär vars primära är en av dessa) kan inte bära exakt position: omkopplaren är avstängd med texten "Inte tillgänglig på en kanal som inte är säkert krypterad", och reglaget stannar vid 15 bitar.

## Kartkällor

Alla versioner erbjuder en väljare för bakgrundskarta i kartans verktygsrad. **Google Play**-versionerna öppnar på Googles egna korttyper; **FOSS** och **Skrivbord** öppnar på MapLibres vektorstilar. Längre ned i väljaren för bakgrundskarta erbjuder alla tre samma rasterbakgrundskartor:

| Bakgrundskarta | Anmärkningar |
| --- | --- |
| Normal / Satellit / Terräng / Hybrid | Endast Google Play – Googles egna korttyper |
| Liberty | Standard på FOSS och Skrivbord. Vektorgatukarta |
| Positron | Endast FOSS och Skrivbord. Vektorkarta med låg kontrast; håller nodmarkörerna läsbara över den |
| Dark | Endast FOSS och Skrivbord. Vektorkarta anpassad för mörka teman |
| OpenStreetMap | Klassiska rastergatukartor |
| OpenTopoMap | Raster, topografisk |
| USGS Topo / USGS Imagery | Endast USA |
| Esri Topo / Esri Imagery | Topografisk karta och satellitbilder |

Överlägg kan slås på ovanpå valfri bakgrundskarta, från lagerbladet:

- **Väderradar** – NOAA NEXRAD-reflektivitet (USA)
- **Skuggat relief** – terrängrelief från en onlinekälla av kartrutor, endast på **FOSS** och **Skrivbord**; Google Play ritar skuggat relief från nedladdad offlineterräng i stället. Användbart för att förstå varför en länk misslyckas, eftersom LoRa-räckvidden begränsas av terrängen

### Lägga till din egen kartkälla

Vilken XYZ-kartslutpunkt som helst kan läggas till som bakgrundskarta, i alla versioner och på skrivbordet. Öppna **Hantera egna kartkällor** längst ned i väljaren för bakgrundskarta och klistra in en URL-mall med `{z}`, `{x}` och `{y}` – plus `{s}` om leverantören använder roterande underdomäner. Till exempel en nationell kartjänst:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

På **Android** måste mallen använda `https://`; vanlig `http://` fungerar endast för `localhost`.

Kartrutor cachas på disk, så panorering laddar inte ner om det du just tittade på.

På **Android** importerar samma skärm också ett lokalt `.mbtiles`-arkiv för helt offlineanvändning.

På **FOSS**-versionerna väljer du först en vektorbakgrundskarta – Liberty, Positron eller Dark – eftersom en nedladdning är definierad mot en vektorstil och **Starta nedladdning** förblir avstängd över en rasterkarta. Ram in området du vill ha på skärmen och tryck sedan på **Starta nedladdning** i lagerbladets avsnitt **Cachehanterare**: det skapar ett pausat paket som täcker aktuell zoom plus två nivåer djupare. Tryck på play på paketets rad för att ladda ner det. Medan den offlinedatabasen öppnas visar avsnittet en förloppsindikator. Om den inte kan öppnas står det **Offlinekartor är inte tillgängliga på den här enheten** i avsnittet och **Starta nedladdning** förblir avstängd. Om området inte kan sparas står det **Kunde inte spara det här området för offlineanvändning** i avsnittet.

På **Google Play** laddar avsnittet **Offlinehanterare** i lagerbladet i stället ned egna offlineområden – vatten, vägar och administrativa gränser utdragna från den offentliga Protomaps-bakgrundskartan, ritade direkt som kartformer i stället för rasterrutor. Ram in området du vill ha, tryck på **Starta nedladdning** och slå på **Visa på karta** när den är klar. Omkopplaren är av som standard, så en nedladdning täcker aldrig över den levande kartan utan att du bett om det. Utan nätverk namnger den också platser och vattendrag i sikte. **Skrivbord** har inga nedladdningar av offlinebakgrundskartor, men den offlineterräng som beskrivs nedan fungerar där.

### Offlineterräng

Skuggat relief och höjdkurvor kan också laddas ner för offlineanvändning, så ett nedladdat område fortfarande visar varför en länk misslyckas när det inte finns något nätverk. Terrängdatan kommer från Mapterhorn och krediteras på kartan. I **Google Play** har varje nedladdat område i listan **Offlinehanterare** en knapp **Ladda ner terräng**. Terrängen kopplas till det området och delar dess lagringsgräns, och ett område som är för stort för terräng ber dig zooma in eller välja ett mindre område. När terrängen är nedladdad ersätts knappen av omkopplarna **Skuggat relief** och **Höjdkurvor**, båda av tills du slår på dem. Skuggat relief ritas med full styrka en zoomnivå längre än den djupaste terräng som laddats ner för just den platsen, tonas ned till hälften av styrkan två nivåer längre och är borta vid tre; höjdkurvor fortsätter att ritas. I **Google Play** erbjuder aktivering av **Skuggat relief** också **Skugga dalar**, av som standard, som mörkar dalar och klyftor efter hur lite himmel de ser, oavsett vilket håll de vetter mot solen. I **FOSS**- och **Skrivbord**-versionerna har lagerbladet ett eget avsnitt **Offlineterräng**: ram in området, tryck på **Starta nedladdning**, och skuggat relief och höjdkurvor ritas automatiskt från då och framåt, närhelst det nedladdade området är på skärmen.

### Offline

En pill med texten **Offline – visar cachad kartdata** visas över kartan när enheten saknar nätverksanslutning. I **Google Play**-versionerna, om du har importerat ett lokalt `.mbtiles`-arkiv, byter kartan automatiskt till det i samma ögonblick nätverket försvinner – ingen omkopplare att komma ihåg – och byter tillbaka när du är ansluten igen, så länge du inte har valt en annan bakgrundskarta själv under tiden. I **FOSS**-versionerna fortsätter ett nedladdat offlineområde att renderas på egen hand; pillen är där enbart informativ. **Skrivbord** laddar ner offlineterräng men inga bakgrundskartpaket, så pillen är där också enbart informativ.

## Relaterade ämnen

- [Noder](nodes) – visa och filtrera din nodlista
- [Nodmätvärden](node-metrics) – signalkvalitet och positionshistorik för enskilda noder
- [Lokal meshupptäckt](discovery) – traceroute och grannarnas information för att förstå meshens topologi
- [Enheter och språk](units-and-locale) – format för avstånd och koordinater

## Propageringslager

Kartlagerinställningarna har ett avsnitt **Propagering (väderprognos)**: ett färgat lager visar var vädret utökar räckvidden för ditt radioband. Det har ett val av typ, ett genomskinlighetsreglage, ett timreglage (en 24-timmarsprognos) och automatisk uppdatering. Beskrivning: [MT_SW-funktioner](mt-sw-features). Data: Open-Meteo.com (CC BY 4.0). Prognosen laddas ner för **områden**: du kan lägga till flera (upp till 8), mindre, större, mer eller mindre detaljerade (**Lägg till område för den här vyn**, med ett val av detalj: normal, detaljerad, mycket detaljerad). Områden kan överlappa; där de gör det ritas det med det finare rutnätet överst. Varje område kan namnges (ett namnfält när du lägger till; namnlösa heter "Område 1, 2…"), och med flera av dem ritas deras konturer på kartan. Varje område tas bort separat med sin papperskorgsknapp, och **Uppdatera alla områden** laddar ner alla på en gång, var och en inom sina egna gränser. Områden sparas på enheten; automatisk uppdatering uppdaterar dem alla tillsammans när den äldsta prognosen är några timmar gammal.
