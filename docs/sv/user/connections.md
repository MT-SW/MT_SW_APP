---
title: Anslutningar
parent: User Guide
nav_order: 2
last_updated: 2027-01-01
description: Anslut din telefon, dator eller webbläsare till en mesh-nod via Bluetooth, USB, TCP/IP eller WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Anslutningar

MT_SW stöder flera överföringssätt för att kommunicera mellan din telefon eller dator och en nod.

## Bluetooth (BLE)

Bluetooth Low Energy är standardanslutningen och den vanligaste på Android.

### Para ihop en radio

1. Slå på din nod. De flesta noder annonserar sig via Bluetooth så snart de startat, så det finns inget parkopplingsläge att gå in i. Noder med en färgad pekskärm levereras med Bluetooth avstängt, så slå på det först från nodens egna skärmmeny.
2. Öppna appen och gå till fliken **Anslut**.
3. Tryck på **Sök efter Bluetooth-enheter**. Närliggande mesh-noder visas i listan.
4. Välj din nod i listan.
5. Android frågar om parkoppling. Om din nod har en skärm visar den en sexsiffrig PIN-kod. Skriv in den i Android-dialogrutan. Om din nod saknar skärm är PIN-koden `123456`.

![Sökning efter Bluetooth-enheter, med en upptäckt nod i listan](../../assets/screenshots/connections_bluetooth_scan.png)

### Ansluta med en QR-kod eller NFC-tagg

Vissa noder levereras med en anslutningskod, tryckt på en etikett eller visad på nodens skärm. Skanna den med telefonens kamera, eller öppna den flytande knappen på fliken **Anslut**, tryck på **Skanna QR-kod för anslutning** och håll den mot koden. Samma knapp tar emot länken om du klistrar in den som en URL. En kod kan också komma från en NFC-tagg: håll telefonen mot en tagg som innehåller länken i formen `meshtastic://meshtastic/connections`, eller välj **Skanna NFC-anslutningskod** i knappen först. Appen frågar om den ska ansluta och visar nodens adress, samt dess parkopplings-PIN-kod när koden har en sådan. Tryck på **Anslut** så kopierar appen PIN-koden och parkopplar. Till och med Android 16 anger appen PIN-koden åt dig. Om Android vägrar det frågar parkopplingsdialogen i stället. På Android 17 frågar parkopplingsdialogen, och du klistrar in koden. Tillval i MT_SW: om du slog på importmenyn i det övre fältet (Inställningar, MT_SW-funktioner), är samma meny plusknappen högst upp på fliken **Anslut**, i stället för den flytande knappen. På iPhone/iPad skannar menyn med kameran (iOS frågar efter kameratillstånd) eller tar emot länken som en URL. NFC-taggar finns inte där.

En skannad kod som inte är en mesh-anslutningskod, eller som har en adress appen inte kan använda, visar "Den koden är inte en mesh-anslutningskod." och ansluter ingenstans. En nätverksadress behöver ett värdnamn, och en USB-adress behöver ett portnamn. En PIN-kod i koden som inte är sex siffror från 100000 till 999999 (alltså utan inledande nolla) ignoreras, och parkopplingen frågar efter den som vanligt.

För att skapa en anslutningskod för noden du är ansluten till, tryck på **Print label** på anslutningskortet. Det skriver ut en anslutningsetikett på en Niimbot D110- eller B1-etikettskrivare, på samma sätt som en [kontakt skrivs ut som namnskylt](nodes#printing-a-name-tag), med nodens namn bredvid koden under ett SCAN TO CONNECT-band på alla etikettlängder. Den nedersta raden säger hur skanning ansluter (Bluetooth, Wi-Fi eller Ethernet, med "PIN" när koden innehåller en) och lägger till nod-ID där det får plats; ett B1-kort har nod-ID på en egen rad, och dess 70 mm-etikett säger hur skanning ansluter under det korta namnet, med nod-ID i remsan längs botten. Knappen visas på en Android-telefon med Bluetooth, för en nod ansluten via Bluetooth eller nätverk; en USB-anslutning har ingen kod att dela.

> 🔒 **Säkerhet:** När noden är ansluten via Bluetooth och parkopplas med en fast PIN-kod från 100000 till 999999, bär koden den PIN-koden, och vem som helst som skannar etiketten kan para ihop sig med noden. Stäng av **Inkludera parkopplings-PIN-kod** i utskriftsbladet för att skriva ut enbart adressen. PIN-koden skrivs aldrig ut som text, och appen ställer aldrig in eller ändrar den. En nod som är ansluten via nätverket, eller som parkopplas med en slumpad PIN-kod eller ingen alls, får en kod utan PIN-kod.

För att ändra parkopplingssättet, eller slå på Bluetooth för en nod som levereras med det avstängt, öppna **Inställningar → Enhetskonfiguration → Bluetooth**. Se [Inställningar — radio och användare](settings-radio-user). Mer information finns i [Bluetooth-konfiguration](https://meshtastic.org/docs/configuration/radio/bluetooth) på meshtastic.org.

Använd överföringsväljaren — en rad med segmenterade knappar under anslutningskortet — för att växla mellan Bluetooth, Nätverk och USB. Bara en är aktiv åt gången:

![Anslutningssidan med överföringsväljaren som visar Bluetooth, Nätverk och USB](../../assets/screenshots/connections_transport_filters.png)

På hårdvara utan Bluetooth LE utelämnas **Bluetooth** i väljaren, och på hårdvara utan USB-värd utelämnas **USB**. Om **Nätverk** är det enda kvarvarande sättet döljs väljaren.

> 💡 **Tips:** Om din nod inte visas, kontrollera att den inte redan är ansluten till en annan telefon eller att den inte är utom räckhåll.

Skärmen anger allt på appens sida som blockerar en sökning, med lösningen bifogad:

| Det du ser | Vad det betyder |
|---|---|
| Ett kort som frågar efter **Närliggande enheter** | Behörigheten har inte beviljats. **Ge behörighet** begär den. När Android slutat fråga blir knappen **Öppna inställningar**. |
| **Bluetooth är av** | Adaptern är inaktiverad — kortet öppnar Bluetooth-inställningarna. |
| **Bluetooth-sökning kräver även platstjänster** | Endast Android 11 och äldre: behörigheten finns men systemets platsväxel är av. |
| Inget kort, och **Inga Bluetooth-enheter hittades** under rubriken | Inget på din sida blockerar sökningen. Noden är utom räckhåll, avstängd eller redan ansluten någon annanstans. |

Förklaringen finns i kortet, inte i sökknappen. Om du har nekat en gång och trycker på **Sök efter Bluetooth-enheter** igen, frågar Android direkt igen.

### Anslutningsstatus

Ikonen för fliken **Anslut** i navigeringsfältet visar anslutningsläget med en färg:

| Ikon | Läge | Beskrivning |
|------|-------|-------------|
| 🟢 | Ansluten | Aktiv länk till noden. Märket visar vilket överföringssätt som används: Bluetooth, Wi-Fi eller USB |
| 🟠 | Ansluter | Ansluter, laddar nodens konfiguration och nodlista, eller återansluter efter ett bortfall med en nedräkning till nästa försök |
| 🔴 | Frånkopplad | Ingen aktiv anslutning, eller appen slutade försöka efter ett fel. Tryck på **Anslut** för att försöka igen |
| 🟡 | Enheten vilar | En nod som sparar ström kopplade bort sin Bluetooth-länk för att vila. Appen väntar på att den ska vakna och återansluta, den misslyckas inte |

Dessa är de fyra lägen som appen modellerar. "Enheten vilar" är normalt i konfigurationer som sparar ström och kräver ingen åtgärd.

När appen ansluter visar en statusindikator det aktuella anslutningsläget. Tryck på **Avbryt anslutningen** för att avbryta försöket:

![Anslutningsstatus](../../assets/screenshots/connections_connecting.png)

Statusraden anger steget som pågår: ansluter till radion, och sedan laddar dess konfiguration och nodlista. Ett steg som tar under en halv sekund hoppas över i stället för att blinka förbi. Efter ett bortfall räknar den ned till nästa försök. **Väntar på att ansluta** betyder att någon annan del av appen använder anslutningen, till exempel en firmwareuppdatering via USB; anslutningen startar när det är klart. När ett försök misslyckas visar en rad under det varför:

| Meddelande | Vad du ska göra |
|---|---|
| Radion hittades inte | Slå på noden och flytta närmare. |
| Kunde inte ansluta | Koppla bort noden från andra appar eller enheter. Flytta annars närmare, eller glöm noden i dina Bluetooth-inställningar och para ihop på nytt. |
| Radion behöver parkoppling | Para ihop när systemet frågar, med PIN-koden på nodens skärm, eller dess fasta PIN-kod om en sådan är inställd. |
| Radion avbröt anslutningen | Oftast saknas en parkoppling: försök igen och ange PIN-koden när du blir ombedd. |
| Parkopplingen misslyckades | Kontrollera PIN-koden och para ihop på nytt. |
| Anslutningen bröts | Flytta närmare. Appen fortsätter att försöka. |
| Bluetooth är av | Slå på det. På Android 11 och äldre nämner meddelandet även platstjänster, som sökningen kräver där. |

Plattformens egen feltexten går till appens logg, inte till kortet.

När du är ansluten visar anslutningskortet nodens namn och firmwareversion, dess signalstyrka via Bluetooth samt dess LoRa-modemförinställning och region, till exempel "Long Range - Fast · United States". En nod med egna modeminställningar visar **Anpassad** i stället för förinställningen. Tryck på raden för förinställningen för att öppna LoRa-skärmen.

När ingen nod är vald än står det **Ingen enhet vald** på anslutningskortet. En panel utan något att visa säger det under sin rubrik, med ett tips:

| Panel | Vad den visar |
|---|---|
| Bluetooth | **Inga Bluetooth-enheter hittades**, och "Se till att du är inom räckhåll för enheten." Starta en sökning från rubriken. |
| Nätverk | **Inga nätverksenheter hittades**, och "Se till att du är ansluten till samma nätverk som enheten." Visas bara medan inget har upptäckts och **Senast använda nätverksenheter** är tom. **Lägg till enhet manuellt…** ligger kvar under det. |
| USB | **Inga USB-enheter hittades**, och "Anslut en enhet med en USB-datakabel för att använda seriell." I en webbläsare står det **Inga seriella enheter tillagda**, med en hänvisning till **Lägg till seriell enhet…**. |

### Felsökning av Bluetooth

- **Noden hittas inte:** Stäng av Bluetooth och slå på det igen. På Android 11 och äldre, kontrollera även att systemets platstjänster är påslagna. Dessa versioner ger inga sökresultat utan dem.
- **Bluetooth-sökningen kunde inte starta:** Försök igen, och slå av och på Bluetooth om det upprepas.
- **Anslutningen bryts:** Flytta närmare noden och leta efter störningar.
- **Parkopplingen misslyckades, eller blev inte klar:** Kontrollera att behörigheten **Närliggande enheter** är given, och para ihop på nytt.
- **Parkopplingen avvisades:** Glöm enheten i Androids Bluetooth-inställningar och försök igen.
- **Det gick inte att få en stabil anslutning efter upprepade försök:** Appen slutade försöka efter tre misslyckade handskakningar. En nod som fortsätter att misslyckas här kraschar oftast vid återanslutning. Starta om strömmen till noden och tryck sedan på den igen på fliken **Anslut** för att göra ett nytt försök.

## USB-seriell

USB-anslutningar ger ett kabelanslutet alternativ, användbart på dator eller när Bluetooth inte finns tillgängligt.

### Installation

1. Anslut din nod till telefonen med en USB-datakabel. Kablar som bara laddar saknar datatrådar, och en nod på en sådan kabel visas aldrig i listan.
2. Appen frågar efter USB-behörighet. Tryck på **Tillåt**.
3. Anslutningen upprättas automatiskt.

> ℹ️ **Obs:** USB-anslutningar kräver OTG-stöd på Android-enheter.

### Felsökning av USB

- **USB-behörighet nekad:** Dra ut noden och sätt i den igen. Android frågar på nytt vid återanslutning.
- **Ingen nod i listan:** Kontrollera att kabeln bär data och inte bara ström, och att telefonen stöder OTG.

## TCP/IP (nätverk)

Vissa mesh-noder stöder Wi-Fi/Ethernet, vilket gör det möjligt att ansluta via TCP över ditt lokala nätverk. Få först noden på ditt nätverk. Anslut till den via Bluetooth eller USB, öppna **Inställningar → Enhetskonfiguration → Nätverk** och slå under **Wi-Fi-alternativ** på **WiFi aktiverat**, och ange **SSID** och **Lösenord**. Nätverksskärmen visas bara för noder vars hårdvara stöder Wi-Fi eller Ethernet. När noden har en adress går du tillbaka och ansluter till den via nätverket.

### Ansluta via nätverket

1. Kontrollera att noden finns i samma lokala nätverk som din telefon eller dator.
2. På fliken **Anslut** väljer du **Nätverk** i överföringsväljaren.
3. Välj noden på något av två sätt:
   - **Sök efter nätverksenheter**: slå på detta för att automatiskt hitta noder som annonserar sig i det lokala nätverket (mDNS / `_meshtastic._tcp`). Upptäckta enheter visas i listan. Tryck på en för att ansluta.
   - **Lägg till enhet manuellt…**: ange nodens IP-adress (eller värdnamn) och port (standard: `4403`), eller en `ws://`- eller `wss://`-URL för att nå den via WebSocket (nedan).
4. Tidigare använda nätverksadresser kommer ihåg under **Senast använda nätverksenheter** för återanslutning (tryck och håll för att ta bort en).

### WebSocket

En nod vars firmware levererar WebSocket-API:et för telefonen svarar på `/api/v1/ws`. Släppt firmware levererar det ännu inte. Ange dess adress som en URL, till exempel `ws://192.168.1.50` eller `wss://meshtastic.local:9443`. Sökvägen är som standard `/api/v1/ws`, och porten anges i URL:en, så portfältet används inte. Noder använder ett självsignerat certifikat som appen inte litar på, så på Android och skrivbord ansluter du med `ws://`.

Om noden inte har något på `/api/v1/ws` säger appen att dess firmware ännu inte stöder WebSocket-anslutningar och att du ska uppdatera firmware eller ansluta via TCP. Om den vägrar anslutningen av någon annan anledning, eller adressen har en annan sökväg, säger appen att du ska kontrollera att sökvägen är `/api/v1/ws` och att nodens firmware har WebSocket-API:et. Appen vägrar en WebSocket-adress på port `4403`, som är nodens TCP-API, och en vars schema inte passar porten: `ws://` på `443` eller `9443`, portarna där firmware kör TLS. Adresser som bara skiljer sig i gemener och versaler i schemat eller värdnamnet, eller i en standardport (`80` för `ws://`, `443` för `wss://`), är samma enhet.

Nätverkssökning använder mDNS, som bara fungerar när både telefonen och noden finns i samma undernät. Om telefonen inte är på Wi-Fi alls varnar appen för att en nätverkssökning kan hitta ingenting. På Android 17 och nyare behöver appen **behörigheten lokalt nätverk** för att nå en nod på ditt eget Wi-Fi överhuvudtaget, inte bara för att hitta den. Att skriva in adressen för hand kringgår därför inte en nekad behörighet. Ge den från kortet på nätverkspanelen, eller från avsnittet **Behörigheter** i **Inställningar**. En nod på en offentlig adress, eller en som nås via VPN, behöver ingen behörighet.

### När du ska använda TCP

- Noden finns i samma lokala nätverk
- Testning med en simulerad nod
- Miljöer där Bluetooth har störningsproblem

### Wi-Fi-provisionering för mPWRD-OS

**Inställningar → Wi-Fi-provisionering för mPWRD-OS** är ett separat och smalare verktyg. Det skickar Wi-Fi-uppgifter via Bluetooth till enbart **mPWRD-OS**-enheter, med deras egna protokoll. Det konfigurerar inte Wi-Fi på en vanlig mesh-nod. Det finns på Android, skrivbord och webb.

1. Öppna skärmen och vänta medan appen söker via Bluetooth, och tryck sedan på din enhet i listan. Varje rad visar enhetens namn och signalstyrka, och dess Bluetooth-adress där plattformen rapporterar en (Android och skrivbord på Linux). På macOS, iOS och i webbläsaren döljer plattformen adressen, så välj efter namn. Tryck på **Sök igen** om enheten inte finns i listan. I en webbläsare öppnar **Välj enhet** webbläsarens egen lista.
2. En länk som anger en enhet med adress visar den adressen och knapparna **Anslut** och **Avbryt** först. Jämför adressen med den på enheten och tryck sedan på **Anslut**. Där plattformen inte rapporterar adresser kan länken inte användas. Skärmen säger det och du väljer enheten själv.
3. Tryck på **Sök efter nätverk** och välj sedan ett nätverk under **Tillgängliga nätverk**, eller slå på **Dolt nätverk** och skriv namnet i **Nätverksnamn (SSID)**.
4. Ange **Lösenord** och tryck på **Verkställ**.
När enheten ansluter till nätverket visar skärmen **Enheten är ansluten** med dess **IP-adress** (**IP ej tillgänglig** om den inte rapporterade någon), och ett kort **Slutför enhetsinstallationen** med standardinloggningen och en knapp **Öppna SSH-klient**. Logga in via SSH för att ändra standardanvändarnamnet och lösenordet.

Om sökningen rapporterar **Inga nätverk hittades** eller misslyckas helt, flytta telefonen närmare enheten och sök igen. Om **Det gick inte att verkställa Wi-Fi-konfigurationen** visas, kontrollera lösenordet och försök igen.

## Efter din första anslutning

Att vara ansluten är inte detsamma som att kunna sända.

En nod lämnar fabriken utan LoRa-region inställd, och den sänder inte förrän du väljer en. Första gången du ansluter en sådan nod öppnar appen en guidad installation, och fliken **Anslut** visar ett kort **Ställ in din region** som öppnar den igen. Installationen börjar med en introduktion (**Nästa**, eller **Inte nu** för att avbryta) och går sedan igenom fyra val innan en sammanfattning:

1. **Region.** Sök i listan efter den region du befinner dig i. Appen föreslår den som stämmer med dina språk- och regioninställningar. Bekräfta den eller välj en annan. **Nästa** förblir otillgänglig tills en region har valts.
2. **Förinställning.** Modemförinställningen styr meshens räckvidd och hastighet, och alla i ett mesh använder samma. **Spara** skriver regionen och förinställningen tillsammans. På firmware äldre än 2.8 startar noden om efter sparandet, och installationen fortsätter när den återansluter.
3. **Namn.** Ange de namn som andra ser i sina nodlistor och på sina kartor. På firmware som erbjuder det har sidan också ett **Statusmeddelande**. **Spara** skriver namnen, och **Hoppa över** går vidare utan att spara. Licensierade operatörer hoppar över den här sidan.
4. **Närliggande mesh-nät.** På en nod med modulen [Mesh-fyr](discovery#mesh-fyr) slår du på **Lyssna efter fyrar** för att ta emot inbjudningar från närliggande mesh-nät, och trycker sedan på **Gå med** eller **Lägg till kanal** för ett du har hört.

Installationen skriver bara till noden du är ansluten till, och bara medan den anslutningen håller. Om du stänger installationen öppnar appen den inte igen för den noden av egen kraft. När regionen är inställd visas kortet inte längre. Skärmen **Inställningar** har en rad för din egen nod som lyder **Ställ in radio** tills regionen är satt, och **Redigera radioinställningar** efter det.

När regionen är inställd varnar fliken dig också om noden bara tar emot: ett kort **Sändning är inaktiverad** med texten "Den här enheten kan ta emot men skickar inget över LoRa." Tryck på det för att öppna LoRa-skärmen och slå på **Sändning aktiverad** igen. En oinställd region stoppar redan noden från att sända, så appen nämner det först och håller tillbaka sändningskortet tills du har valt en region.

Dessa kort visas bara för noden du är ansluten till när den inte är i hanterat läge och dess inställningar går att skriva till.

För mer information, se [Inställningar — radio och användare](settings-radio-user#lora-konfiguration).

### Transparent läge

En nod i transparent läge är radion för ett annat program, till exempel meshtasticd. Den skickar råa LoRa-ramar till det programmet och gör inget annat. Meddelanden, positioner, noduppdateringar och fjärradministration fungerar därför inte från appen.

När du ansluter till en nod där transparent läge är på visar appen ett meddelande med två val:

- **Stäng av** rensar transparent läge och lämnar alla andra LoRa-inställningar som de var. Det stoppar all värd som använder noden som sin radio. Appen rapporterar att det lyckats när noden bekräftar att inställningen är av. Om noden fortfarande visar den som på, eller inte svarar, säger meddelandet det och erbjuder **Försök igen**.
- **Låt vara på** stänger meddelandet. Kortet **Transparent läge är på** finns kvar på fliken **Anslutningar** under resten av anslutningen. Tryck på det för att öppna meddelandet igen. Meddelandet kommer också tillbaka nästa gång du ansluter till noden.

Medan transparent läge är på ersätts meddelandefältet av en rad som säger att sändning är av, och ett försök att skicka om eller en reaktion avvisas med samma skäl. Ett svar som skrivs i en meddelandenotis avvisas också, och en notis säger varför.

Du kan också ändra inställningen under **Inställningar → LoRa**, på kortet **Avancerat**, för noden du är ansluten till. Att stänga av den där bekräftas på samma sätt: meddelandet läser av inställningen och rapporterar resultatet. Att slå på den bekräftas också: sparandet är klart när noden rapporterar transparent läge på. Firmware som inte stöder transparent läge ignorerar inställningen, och sparandet säger då det.

Om du ersätter dina kanaler från en länk eller QR-kod, eller importerar en konfigurationsfil, lämnas transparent läge kvar som det är på noden.

## Adaptiva aviseringar

På Android 16 och nyare har **Inställningar** en rad **Adaptiva aviseringar** precis ovanför informationsavsnittet (bredvid appens hantering av aviseringar). Den lägger en sak du väljer i statusfältet och i tjänstaviseringen:

- **Mesh-status:** allt om din nod — anslutningen, hur många noder som är online, olästa meddelanden, batteri, drifttid, kanalbelastning och sändningstid, trafik (skickade, mottagna, felaktiga, dubbletter och vidarebefordrade), brusnivå och hårdvarubelastningen: processor (CPU), RAM, flash, PSRAM och Wi-Fi-signalstyrka (allt det som noden rapporterar). Statusfältet visar noderna som är online, till exempel `5/12`.
- **Följ en nod:** den valda nodens batteri, signal, roll, kanalbelastning och sändningstid, trafik samt processor- och minnesbelastning (vad noden senast skickade), när den senast hördes, dess hopp och dess avstånd från din nod. Statusfältet visar dess batteri, eller hur länge sedan den hördes när den inte rapporterar något batteri. Välj noden i en lista där favoriter kommer först, sedan de senast hörda, eller sök efter den med namn.

Tryck på raden för att starta en, byta till den andra eller stoppa. Bara en körs åt gången, och den är av tills du startar den. På en nods detaljer startar **Följ i adaptiva aviseringar** direkt en följning av den noden.

Medan en körs visar raden vad den visar och har en knapp **Stoppa**. Tjänstaviseringen i sig har en åtgärd **Stoppa adaptiva aviseringar**. Båda avslutar den och lämnar radion ansluten. Aviseringen går tillbaka till sitt vanliga anslutningsläge och mesh-statistik.

En bruten länk håller den igång och visar anslutningsläget tills noden är tillbaka. Att koppla från, byta nod eller ta bort eller ignorera den följda noden stoppar den. Om raden säger att adaptiva aviseringar är avstängda för appen visar Android den som en vanlig avisering, tills du tillåter dem i systemets inställningar.

## Beteende vid återanslutning

Appen återansluter till den senast valda noden vid start. Du kan byta överföringssätt från fliken **Anslut** när som helst.

En nod betjänar en WebSocket-anslutning åt gången. När en annan app tar den ("En annan app tog WebSocket-anslutningen för den här radion"), eller noden stänger den på grund av ett meddelande som var för stort, återansluter appen inte av sig själv, även när nätverket kommer tillbaka. Anslut igen från fliken **Anslut** för att ta tillbaka den.

För att koppla från trycker du på frånkopplingsknappen på fliken **Anslut**:

![Koppla från noden](../../assets/screenshots/connections_disconnect.png)

## Snabbinställningskakel

På Android kan du lägga till en kakel **MT_SW_APP** i Snabbinställningar: dra ner meddelandepanelen, tryck på redigeringsknappen (pennan) och dra kakeln på plats.

- **Ansluten** — kakeln är på och visar din nods korta namn. Tryck på den för att koppla från, samma sak som frånkopplingsknappen på fliken **Anslut**.
- **Ansluter** — kakeln är på och säger "Ansluter". Tryck på den för att avbryta.
- **Frånkopplad** eller **Enheten vilar** — kakeln är av. Tryck på den för att återansluta till noden du valde senast.
- **Ingen enhet vald** — tryck på kakeln för att öppna fliken **Anslut** och välja en nod.

Att koppla från glömmer den valda noden, så efter en frånkoppling öppnar kakeln fliken **Anslut**. Om Android inte tillåter appen att återansluta i bakgrunden öppnar kakeln appen i stället, och anslutningen startar därifrån. På en låst telefon ber kakeln dig låsa upp först.

## Anslutningar på skrivbord

På skrivbord (Linux/macOS/Windows) stöder appen:
- **Bluetooth (BLE)** — via biblioteket Kable; fungerar på macOS, Linux och Windows
- **USB-seriell** — den primära kabelanslutningen
- **TCP/IP** — för noder anslutna till nätverket, eller [WebSocket](#websocket) med en `ws://`-URL

Se [Skrivbordsapp](desktop) för plattformsspecifik information och kortkommandon.

## Webbanslutningar

Webbappen når en radio via webbläsarens egna Bluetooth- och seriella API:er, och via [WebSocket](#websocket) på nätverket. Vad den erbjuder beror därför på webbläsaren:

| Överföring | Fungerar i |
|---|---|
| Bluetooth | Chrome, Edge och Opera på Windows, macOS, ChromeOS och Android. Chrome på Linux kräver `chrome://flags/#enable-experimental-web-platform-features`. |
| USB-seriell | Chrome, Edge och Opera på en dator. |
| Nätverk | Alla webbläsare, till en nod som levererar WebSocket-API:et för telefonen. En webbläsare kan inte öppna TCP-anslutningen på port `4403`. |

Väljaren visar bara de överföringssätt som den här webbläsaren har. Ett kort anger vad som saknas och vilka webbläsare som har det. Firefox och Safari saknar både Bluetooth och seriell, så de erbjuder bara **Nätverk**.

- **Bluetooth:** **Sök efter Bluetooth-enheter** öppnar webbläsarens enhetsväljare. Att välja en nod där är själva valet, och appen ansluter direkt. En nod som kräver parkoppling gör att systemet frågar efter dess PIN-kod, den på nodens skärm eller dess fasta PIN-kod.
- **USB-seriell:** webbläsaren visar bara de portar du har tillåtit den här webbplatsen att använda, så en inkopplad nod visas inte av sig själv. **Lägg till seriell enhet…** öppnar webbläsarens portväljare, filtrerad till de USB-seriella chip och kort som mesh-noder använder, och ansluter till porten du väljer. **Visa alla seriella portar…** öppnar den ofiltrerad. Ett känt kort visas med namn, till exempel RAK4631, och andra portar med sitt chip eller USB-ID.
- **Nätverk:** **Lägg till enhet manuellt…** tar en `ws://`- eller `wss://`-URL, eller ett enkelt värdnamn. Ett enkelt värdnamn på port `443` eller `9443`, portarna där firmware kör TLS, ansluter med `wss://`, och på port `80` med `ws://`. På andra portar används `wss://` när själva sidan öppnades över `https://`, och annars `ws://`. På meshtasticd använd port `9443`: dess vanliga `HTTPPort` lyssnar bara på noden själv om inte `HTTPBindAll` är satt. En IPv6-adress skrivs inom hakparenteser, till exempel `[fd00::1]`. Det finns ingen nätverkssökning i en webbläsare. En `wss://`-adress kräver att nodens certifikat godkänns först: öppna `https://` och nodens adress och port i en flik, till exempel `https://192.168.1.50:9443`, och godkänn varningen. Chrome frågar om tillstånd för åtkomst till lokalt nätverk första gången en sida som öppnats över `https://` når en nod. Vissa webbläsare blockerar en `ws://`-adress från en sådan sida, så använd `wss://` där. En webbläsare berättar inte för sidan varför en WebSocket misslyckades, så appens meddelande listar vad du ska kontrollera för adressen den försökte.

## Relaterade ämnen

- [Komma igång](onboarding) — första start och behörigheter
- [Inställningar — radio och användare](settings-radio-user) — Bluetooth, region och nätverkskonfiguration
- [Meddelanden och kanaler](messages-and-channels) — skicka ditt första meddelande när noden är ansluten
- [Noder](nodes) — se vilka andra som finns i ditt mesh
- [Skrivbordsapp](desktop) — anslutningsdetaljer för skrivbordet
- [Stödda enheter](https://meshtastic.org/docs/hardware/devices) — fullständig lista över kompatibla noder på meshtastic.org
