---
title: Lokal meshupptäckt
parent: Användarguide
nav_order: 12
last_updated: 2026-11-20
description: Utforska ditt mesh-nätverk — skannern för lokal meshupptäckt, traceroute-vägar, grannkartor och verktyg för nodupptäckt.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Lokal meshupptäckt

Upptäcktsverktygen hjälper dig att förstå **hur** ditt mesh-nätverk är kopplat — vilka noder som kan höra varandra, vilka vägar meddelandena tar, och var det finns flaskhalsar eller svaga länkar.

Appen erbjuder två kompletterande sätt:

- **Lokal meshupptäckt (skanner)** — ett automatiskt läge som växlar din anslutna nod mellan olika LoRa-presets, lyssnar på varje och rangordnar vilken preset som fungerar bäst på din plats.
- **Manuell utforskning** — traceroute, grannhämtning och nodlistan, som du kan använda när som helst för att undersöka specifika vägar och topologin.

## Lokal meshupptäckt (skanner)

Lokal meshupptäckt är ett särskilt skanningsläge som hjälper dig att hitta den bästa LoRa-modempresetten för din plats och se vilka noder som är aktiva på varje preset. Det växlar din anslutna nod mellan en eller flera presets du väljer, stannar på varje i en bestämd tid — lyssnar en viss tid — för att samla paket, och analyserar sedan och rangordnar resultaten.

Anslut din nod och öppna sedan **Inställningar → Avancerat → Lokal meshupptäckt**. På Android visas avsnittet **Avancerat** bara för en lokalt ansluten nod, aldrig via fjärradministration, och det är nedtonat tills appen har läst klart nodens konfiguration. På en hanterad enhet är dess poster inaktiverade, utom **Felsökningspanelen**, som läser appens egna loggar och förblir tillgänglig. På dator har lokal meshupptäckt en egen post på inställningsskärmen, utan någon sådan spärr.

Upptäckten ändrar din nods LoRa-inställningar medan den skannar, och återställer sedan din ursprungliga konfiguration när den är klar.

Varje preset skannas på det publika meshet: standardfrekvensplatsen för den presetten, avkodad med den publika standardkanalen. Om din nod använder en egen frekvensplats använder skanningen standardplatsen och sätter tillbaka din plats när den är klar. Om din primära kanal har ett eget namn eller en egen nyckel byter skanningen till den publika standardkanalen innan första presetbytet och återställer din kanal när skanningen slutar, oavsett om den blir klar, du stoppar den eller den misslyckas. Kanalbyten startar inte om noden, så detta sker direkt i början och slutet av skanningen.

### Ställa in en skanning

Innan du startar ska du konfigurera dessa reglage:

| Reglage | Beskrivning |
|---------|-------------|
| **LoRa-presets** | Välj en eller flera presets att skanna. Upptäckten stannar på varje vald preset i tur och ordning. |
| **Lyssningstid** | Tid att lyssna på varje preset. Välj mellan 1, 5, 15, 30, 45, 60, 90, 120 eller 180 minuter. Längre lyssningstider samlar fler paket och ger en tydligare bild, men tar längre tid. |
| **Håll skärmen vaken** | Håller skärmen tänd under skanningen. Själva skanningen håller ett CPU-vakenlås under hela körningen och visar en avisering **Skannar LoRa-presets…**, så den fortsätter samla in med skärmen av eller appen i bakgrunden. |

Knappen **Starta skanning** är inaktiverad — med en förklaring till varför — tills skanningen kan köras. Vanliga skäl till att den är inaktiverad:

- Noden är **inte ansluten**.
- **Inga presets** har valts att skanna.
- Den valda presetten använder **2,4 GHz**, som din maskinvara inte stöder.

### Liveförlopp

Medan en skanning körs visar upptäckten dess aktuella steg:

| Steg | Vad som händer |
|-------|------------------|
| **Förbereder skanning** | Sparar din nuvarande LoRa-konfiguration och primära kanal och gör sig redo att skanna. |
| **Byter till \<preset\>** | Växlar noden till nästa preset som ska testas. |
| **Återansluter på \<preset\>** | Återupprättar anslutningen efter presetbytet. |
| **Lyssnar på \<preset\>** | Lyssnar på den aktuella presetten för att samla paket, med en nedräkning till nästa steg. |
| **Analyserar resultat** | Bearbetar de insamlade paketen och rangordnar presetterna. |
| **Återställer hemmapreset** | Lägger tillbaka din ursprungliga LoRa-konfiguration. |
| **Avbryter skanning** | Du tryckte på **Stoppa skanning**; delresultaten sparas innan den ursprungliga presetten återställs. |
| **Skanning misslyckades: \<orsak\>** | Skanningen kunde inte fortsätta — oftast för att noden inte kom tillbaka inom en minut efter ett presetbyte. Resultaten som samlats in hittills sparas, och den ursprungliga presetten återställs automatiskt. |

![Nedräkning för lyssning som visar återstående tid på den aktuella presetten](../../assets/screenshots/discovery_dwell_progress.png)

Om en skanning avbryts — appen stängs eller noden försvinner — återställer appen din ursprungliga preset och primära kanal nästa gång den återansluter till den noden, och säger till dig att den gjort det. Anslut samma nod igen så sker det; tills dess står noden kvar på den preset och kanal skanningen lämnade den på.

### Läsa resultaten

När skanningen är klar visar upptäckten ett resultatkort per preset som testades, plus en övergripande sammanfattning.

![Resultatkort per preset med rangordning och insamlade mätvärden](../../assets/screenshots/discovery_preset_result.png)

Mätvärden som ingår:

| Mätvärde | Vad det visar |
|--------|-------------------|
| RF-hälsa | Den övergripande kvaliteten på radiomiljön på den presetten. |
| Kanalutnyttjande | Hur upptagen luften var under lyssningen. |
| Luftetid | Observerad sändningstid. |
| Direkta kontra vidarebefordrade noder | Hur många mesh-noder som hördes direkt respektive via ett relä. |
| Felaktiga / dubbla paket | Antal korrupta och upprepade paket, som tyder på trängsel eller störningar. |

Ytterligare funktioner från resultaten:

- **Skanningshistorik** — sparade sessioner du kan återbesöka; visa eller ta bort tidigare skanningar.
- **Upptäcktskarta** — en karta över noderna som hittades under skanningen.
- **Rapportexport** — exportera en rapport som PDF på Android, eller som text på andra plattformar.

I **Google Play**-byggen kan upptäckten skapa en AI-sammanfattning på enheten (Gemini Nano) av dina resultat. FOSS-byggen använder alltid den algoritmiska sammanfattningen, eftersom den varianten utelämnar ML Kit-beroendet, så varje byggversion ger en läsbar tolkning av skanningen.

## Mesh-fyr

Mesh-fyren låter noder bjuda in andra att gå med i deras mesh. En fyrnod sänder med jämna mellanrum en inbjudan — valfritt med en kanal, region och modempreset — som närliggande noder kan höra även innan de delar en konfiguration.

Ställ in den under **Inställningar → Modulkonfiguration → Mesh-fyr**. Posten visas bara på noder som kör firmware 2.8.0 eller nyare. En skrivskyddad rad **Region** överst på skärmen visar regionen fyren annonserar: den regionen och presetten är alltid de som noden själv använder, så en fyr kan inte bjuda in någon till inställningar som din nod inte kör.

- **Lyssna efter fyrar** — ta emot inbjudningar som andra noder sänder.
- **Sänd en fyr** — annonsera regelbundet detta mesh till närliggande noder, med ett valfritt **Meddelande** på upp till 60 byte, ett **Sändningsintervall** valt mellan fasta intervall från 1 timme till 72 timmar, och en **Erbjuden kanal** vald bland din nods egna kanaler. Den erbjudna kanalen är obligatorisk och standard är din primära kanal. Via fjärradministration visar väljaren bara den primära kanalen.
- **Sändningsmål** — var fyren faktiskt sänder. Listan innehåller alltid minst en rad: den första är fyrens egen sändning, inte ett extra mål. Varje rad väljer en **Kanal** och en **Sändningspreset**. **Lägg till mål** lägger till en rad, och **Ta bort mål** tar bort en — om du tar bort den sista raden ersätts den med en ny standardrad i stället för att listan töms.

Två villkor blockerar fyrinställningen:

- **Noden har ingen region inställd.** Skärmen visar bara *Ställ in radions region innan du konfigurerar en fyr.* Ställ in regionen under **Inställningar → LoRa** först.
- **Noden använder egna LoRa-inställningar.** En fyr annonserar en modempreset som andra kan gå med i, så en nod med **Använd preset** avstängd har ingen standardpreset att erbjuda. I det läget kan **Sänd en fyr** stängas av men inte slås på, och sändningsinställningarna är skrivskyddade. Att lyssna efter fyrar påverkas inte.

Mottagna inbjudningar visas som kort med rubriken **Mesh-inbjudningar** på upptäcktsskärmen. Varje kort visar avsändarens meddelande samt den erbjudna kanalen, regionen, presetten och signalkvaliteten, med dessa åtgärder:

- **Gå med** — byt till den erbjudna kanalen och presetten (ställer om noden och startar om den). När erbjudandet matchar din nuvarande frekvensplats lägger en åtgärd **Lägg till kanal** till den utan omstart.
- **Upptäck** — starta en upptäcktsskanning med den erbjudna presetten så att du kan kartlägga det meshet innan du går med (visas bara när fyren erbjuder en preset).
- **Avfärda** — ignorera inbjudan.

Kanaler som annonseras av fyrar visas också i skanningsinställningen som **Fyrkanaler** — välj en för att ta med den som skanningsmål.

En inbjudan till ett mesh som din nod redan är i undertrycks: inget kort, ingen avisering och ingen post under **Fyrkanaler**. En kanal räknas som en du redan har först när både namnet och nyckeln matchar en kanal på din nod — samma namn med en annan nyckel är ett annat mesh, så den inbjudan når dig fortfarande.

## Manuell utforskning

Följande verktyg finns alltid tillgängliga från nodlistan och nodens detaljskärmar. Använd dem för att undersöka specifika vägar och bygga upp en bild av topologin, vid sidan av eller i stället för en fullständig skanning.

### Traceroute

Traceroute visar exakt vägen ett meddelande tar från din nod till en annan nod i meshet, vilket gör det till det första verktyget att använda när du felsöker anslutningsproblem.

#### Köra en traceroute

1. Gå till **Noder** och tryck på noden du vill spåra.
2. På nodens detaljskärm hittar du **Traceroute** i avsnittet **Telemetri** och trycker på dess begärandeknapp. När ett resultat kommit visar en andra knapp på samma rad traceroute-loggen, där varje hopp listas med sin signalkvalitet.

#### Läsa resultaten

Ett traceroute-resultat ser ut så här:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Varje rad `⇊` mellan två noder är ett relähopp, och SNR på den raden är kvaliteten för just det segmentet. Appen färgar det mot demoduleringsgolvet för presetten som används, inte ett fast värde: grönt över golvet, gult högst 5,5 dB under det, orange högst 7,5 dB under det och rött därutöver. Golvet är −7,5 dB på Short Fast och förbättras med 2,5 dB per spridningsfaktorsteg, så det är −17,5 dB på Long Fast — samma SNR visas olika på olika presets. Se [Signalmätaren](signal-meter). En begäran som även får svar lägger till ett andra block under **Route traced back to us:**.

| Vad du ska titta efter | Vad det betyder |
|------------------|---------------|
| Alla hopp visar bra SNR (grönt) | Frisk väg — meddelanden flyter tillförlitligt |
| Ett hopp visar dåligt SNR (orange eller rött) | Svag länk — det relä-segmentet är bräckligt |
| Många hopp (4+) | Lång väg — överväg att flytta en nod för att förkorta den |
| Annan väg vid omförsök | Meshet anpassar sig — flera rutter finns, ett tecken på redundans |

Kör traceroute flera gånger under några minuter och vänta ut nedkylningen på 10 sekunder mellan begäranden. Om vägen ändras har ditt mesh redundanta rutter, ett tecken på ett välkopplat nätverk. Ett relä som inte registrerade sig själv i rutten visas som **Okänt hopp**.

#### Felsöka med traceroute

- **Inget svar** — traceroute fick inget tillbaka. Målnoden kan vara offline, utom räckhåll eller på en annan kanal. Kontrollera att båda noderna delar minst en kanal med samma krypteringsnyckel.
- **Begränsad frekvens** — din nod vägrade begäran eftersom den skickar en traceroute var 10:e sekund. Ringen på traceroute-knappen räknar ned tills nästa är tillåten.
- **Traceroute tar tidsslut** — vägen kan vara för lång (överskrider hopp-gränsen) eller ett relä kan vara överbelastat. Prova att höja hopp-gränsen under **Inställningar → LoRa**.
- **Kan inte visa traceroute-kartan eftersom start- eller målnoden saknar positionsinformation** — vägen spårades, men en ände har aldrig delat en position.
- **Asymmetriska vägar** — en traceroute från A→B kan ta en annan väg än B→A. Det är normalt — radioutbredning är inte alltid symmetrisk.

### Grannhämtning

Grannhämtningsmodulen låter varje nod sända en lista över de noder den kan **höra direkt** (ett hopp). När flera noder delar sina grannlistor kan du pussla ihop en topologikarta över hela meshet.

#### Aktivera grannhämtning

1. Gå till **Inställningar → Modulkonfiguration → Grannhämtning**.
2. Aktivera modulen.
3. Ställ in **Uppdateringsintervall**. Appen accepterar vad du skriver; firmware upprätthåller sitt eget minimum och återställer ett lägre värde.
4. Slå på **Sänd över LoRa**. Utan det går din grannlista bara till MQTT och till den här appen, aldrig över luften.

När den är aktiverad och sänder över LoRa sänder din nod regelbundet sin grannlista. Andra noder med grannhämtning aktiverat gör likadant.

#### Visa grannenlistor

- Öppna en nods detaljskärm och hitta **Grannhämtning** i avsnittet **Telemetri**. Raden visas när appen har tagit emot nodens grannlista, eller medan modulen är på för din anslutna nod. Dess begärandeknapp ber noden om en färsk lista och visas bara medan din anslutna nod har modulen på, eftersom firmware tar bort grannhämtningsdata från en nod som har den av. Dess loggknapp öppnar nodens [loggen för grannhämtning](node-metrics#neighbor-info).
- Varje grannpost visar noden som hördes direkt och dess signalkvalitet.
- Kombinera grannlistor från flera noder för att förstå hela meshets topologi.

> ℹ️ **Obs:** Grannhämtning ökar luftetidsanvändningen eftersom varje aktiverad nod regelbundet sänder sin grannlista. Firmware accepterar inte ett kortare intervall än 14400 sekunder (4 timmar) av den anledningen; i upptagna mesh, lämna det på standarden 21600 sekunder eller höj det ytterligare.

### Nodlistan som upptäcktsverktyg

Nodlistans filtrering och sortering gör den till ett eget upptäcktsverktyg.

#### Hitta nya noder

- Sortera efter **Senast hörd** för att se de senast aktiva noderna överst.
- Slå på **Inkludera okända** för att se noder som dykt upp i meshet men inte skickat användarinfo ännu — det är ofta nyligen påslagna noder.

#### Bedöma anslutning

- Sortera efter **Hopp bort** för att se vilka noder som är direkt nåbara (0 hopp) respektive vidarebefordrade.
- Sortera efter **Avstånd** för att hitta närliggande noder och kontrollera att de är nåbara.
- Använd **Uteslut MQTT** för att fokusera på noder som nås över LoRa (inte via internetbryggan).

#### Granskning av infrastruktur

- Avaktivera **Uteslut infrastruktur** för att se Router-, Router Late- och Client Base-noder.
- Kontrollera deras signalkvalitet och senast-hörd-tider för att verifiera att dina infrastrukturnoder mår bra.

Se [Noder](nodes) för fullständiga detaljer om filtrerings- och sorteringsalternativen.

## Tips för meshutforskning

- **Börja med traceroute** — den ger omedelbar, användbar information om en specifik väg.
- **Aktivera grannhämtning på nyckelnoder** — särskilt routrar, för att bygga upp en bild av ryggraden.
- **Kontrollera kartan** — nodpositioner på [kartan](map-and-waypoints) i kombination med signaldata hjälper dig förstå varför vissa länkar är starka och andra svaga.
- **Jämför signalen över tid** — använd guiden [Signalmätaren](signal-meter) för att tolka SNR- och RSSI-värden rätt.

## Relaterade ämnen

- [Noder](nodes) — nodlistan som dessa skanningar fyller
- [Karta och vägpunkter](map-and-waypoints) — se upptäckta noder geografiskt
- [Signalmätaren](signal-meter) — tolka SNR och RSSI som en skanning rapporterar
- [Inställningar — moduler och admin](settings-module-admin) — konfigurera mesh-fyren och grannhämtningsmodulerna
- [Meddelanden och kanaler](messages-and-channels) — gå med i ett mesh du hittat och börja prata
