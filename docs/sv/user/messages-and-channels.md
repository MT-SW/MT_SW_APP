---
title: Meddelanden och kanaler
parent: Användarguide
nav_order: 3
last_updated: 2026-12-30
description: Skicka och ta emot meddelanden, hantera kanaler, ställ in kryptering, sök i konversationer och använd snabbchatt, reaktioner och meddelandeåtgärder.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Meddelanden och kanaler

MT_SW stöder två kommunikationslägen: **kanalsändningar** och **direktmeddelanden**.

## Kanaler

Kanaler är delade kommunikationsgrupper. Alla noder som är inställda med samma kanalnyckel kan läsa och skicka meddelanden i den kanalen.

### Standardkanal

Varje mesh-nod kommer med en standardkanal, **LongFast**. Den är krypterad med en välkänd standardnyckel, så vem som helst på samma preset kan läsa den.

### Kanalssäkerhet

Varje kanal har en låsikon som visar hur väl den är skyddad. Tryck på ikonen för att se samma förklaring i appen.

| Ikon | Vad den betyder |
|------|-----------------|
| Grön stängd lås | Kanalen är säkert krypterad, med antingen en 128-bitars eller en 256-bitars AES-nyckel. |
| Gul öppen lås | Kanalen är inte säkert krypterad – den använder ingen nyckel alls, eller en välkänd nyckel på en byte – och den bär inte exakt position. |
| Röd öppen lås | Inte säkert krypterad, och kanalen bär exakta positionsdata. |
| Röd öppen lås med varningsmärke | Inte säkert krypterad, bär exakta positionsdata och skickar dessa data till internet via MQTT. |

Nyckelns längd ensam ändrar inte ikonen: en 128-bitars nyckel och en 256-bitars nyckel visar båda den gröna låsikonen.

> 🔒 **Säkerhet:** Ställ alltid in en unik PSK för privat kommunikation. Standardkanalen är medvetet öppen så att nya användare kan hitta meshen – men skapa en separat krypterad kanal för allt känsligt.

### Lägga till en kanal

1. Anslut till din nod. Raden **Kanaler** är nedtonad tills appen har en anslutning – se [Anslutningar](connections).
2. Gå till **Inställningar** och tryck på **Kanaler** under **Konfiguration**.
3. Tryck på knappen **+** för att lägga till en kanal. Redigeraren öppnas på den nya posten.
4. Ange kanalnamnet och **PSK**, och välj om kanalen ska använda MQTT-uplink och -downlink. När du namnger en ny kanal skapas automatiskt en ny 256-bitars nyckel; uppdateringsikonen bredvid **PSK** skapar en ny.
5. Tryck på **Spara** för att stänga redigeraren. Ändringen finns då bara i din telefon.
6. Tryck på **Skicka** längst ned i kanallistan för att skriva ändringarna till noden. **Avbryt**, eller att lämna skärmen utan att trycka på **Skicka**, kasserar dem.
7. Valfritt: dela kanalerna med de personer som behöver åtkomst – se [Dela och importera kanaler](#dela-och-importera-kanaler).

Om du trycker på en befintlig kanal öppnas samma redigerare, där du kan ändra namn, PSK, MQTT-uplink och -downlink samt positionsprecision. På en kanal som inte är säkert krypterad är **Exakt position** avstängd och precisionsreglaget stannar vid 15 bitar. Från firmware 2.7.13 har redigeraren även **Tysta på radion**, för din egen nod och via fjärradministration. Den tystar kanalens summer, LED och skärmvarningar på radion samt dess aviseringar i alla appar som är anslutna till den, utom en kritisk varning eller ett meddelande som nämner dig. Ett meddelande med ett klockatecken utlöser fortfarande radions klocklarm, om de är på. På fliken **Meddelanden** visar en sådan kanal tyst-ikonen, och dialogen **Tysta aviseringar** säger att den är tystad på radion. En delad kanalkod innehåller aldrig någon tystning, och vid import behålls de tystningar som appen senast läste från din nod. Varje ändring på den här skärmen – att lägga till, redigera, ta bort eller dra en kanal till en ny ordning – väntar på **Skicka** på samma sätt.

### Dela och importera kanaler

På skärmen **Kanaler** trycker du på **Dela kanaler** för att visa en QR-kod och en länk för kanalerna på din nod. På Android bifogas QR-koden även som bild när du delar länken. På datorn sparar **Spara QR-kod** koden som PNG, precis som i en webbläsare som inte kan dela text. Välj vad koden ska göra på den andra personens nod innan du delar den:

- **Ersätt** skriver över alla kanaler på deras nod med dina och tillämpar dina LoRa-inställningar.
- **Lägg till** behåller deras kanaler och LoRa-inställningar och lägger till dina.

På en Android-telefon med Bluetooth skriver **Skriv ut etikett** i dialogen ut koden som en kanaletikett på en Niimbot D110 eller B1 etikettskrivare, på samma sätt som en [kontakt skrivs ut som namnbricka](nodes#skriva-ut-ett-namnskylt). Etiketten anger den första kanalen, dess region och preset, och säger om en skanning lägger till kanaler eller ersätter dem. En uppsättning kanaler vars QR-kod skulle vara för tät för att skannas från etiketten skrivs inte ut; dela färre kanaler för att skriva ut en.

För att ta emot någon annans kanaler använder du importknappen på samma skärm: **Skanna QR-kod för delade kanaler**, **Ange URL för delade kanaler** eller, på en telefon med NFC, **Skanna delade kanaler via NFC**. Dialogen **Importera kanaler** listar de inkommande kanalerna. En kod skapad med **Ersätt** öppnas med **Ersätt** valt, en kod skapad med **Lägg till** erbjuder bara **Lägg till**, och knapparna **Ersätt** och **Lägg till** väljer bara läget: ingenting ändras på din nod förrän du trycker på **Ersätt kanaler** eller **Lägg till kanaler**. En kanal som vidarebefordrar meddelanden till eller från MQTT, eller delar din position, anger det på sin rad.

- **Ersätt** tar bort kanalerna på din nod och listar sedan alla LoRa-inställningar som ändras. Ändringar i sändning och mottagning, till exempel att stänga av sändning, kommer först i en egen grupp.
- **Lägg till** behåller din nods kanaler och LoRa-inställningar, låter dig välja de inkommande kanaler du vill ha och visar hur många kanalplatser som används. Om urvalet inte får plats står det på en rad hur många nya kanaler du ska avmarkera. Endast när din nod är full kan du avmarkera en kanal som redan finns på den för att skapa plats, och då anger en röd rad hur många av dina kanaler som tas bort. En inkommande kanal med samma namn som en av dina men en annan nyckel markeras på sin rad.

Rubriken samt knapparna **Avbryt** och bekräfta finns kvar på skärmen medan listan rullas. Om importen misslyckas, till exempel för att noden kopplades från, visar ett meddelande det med en knapp **Försök igen**. Tills appen har läst din nods kanaler säger dialogen det, och ingen av bekräftelseknapparna kan tryckas på.

En kanallänk som delas till MT_SW från en annan app öppnar på egen hand samma dialog **Importera kanaler**. All annan delad text öppnas som ett meddelande att skicka.

### Arkiverade kanaler

En konversation hör till den kanal den fördes på, inte till den plats kanalen hade. När en kanal lämnar din nod – du skannar en annan kanals QR-kod, ersätter en kanals nyckel eller byter modempreset – **arkiveras** dess konversation i stället för att tas bort eller slås ihop med det som tar platsen.

En arkiverad konversation:

- finns kvar i listan **Kanaler** under det namn kanalen hade, under kanalerna på din nod, märkt med en historikikon;
- behåller hela meddelandehistoriken, sökbar som vanligt;
- är skrivskyddad – du kan inte skicka, svara eller reagera, eftersom kanalen inte längre finns på noden att skicka på, och den erbjuds inte som delningsmål;
- kommer tillbaka automatiskt om du lägger till just den kanalen igen och flyttar meddelandena tillbaka till den aktiva platsen.

Att byta modempreset arkiverar kanalen också: presetet är en del av en standardkanals identitet, så **LongFast** och **MediumFast** är olika kanaler även om varken namnet eller nyckeln har ändrats. Att bara ändra regionen arkiverar ingenting.

För att ta bort en arkiverad konversation för gott sveper du den åt vänster i konversationslistan, eller trycker och håller på den och tar bort den i åtgärdsfältet.

## Direktmeddelanden

Direktmeddelanden (DM) går till en specifik nod. När båda noderna har varandras publika nycklar krypterar din nod meddelandet med mottagarens publika nyckel, så ingen annan på meshen kan läsa det – inte ens noder som delar din kanal. En licensierad (Ham) nod krypterar aldrig: dess direktmeddelanden skickas okrypterade och kan läsas av alla inom räckvidd, och endast en licensierad nod tar emot dem.

Om din nod inte är licensierad måste den redan ha den andra nodens publika nyckel innan den kan skicka ett DM. Nycklar färdas inuti nodinformation, som noderna sänder med jämna mellanrum, så nyckeln kommer oftast av sig själv när du har hört från noden. Tills dess vägrar en nod som har ett eget nyckelpar – standard – att skicka, i stället för att falla tillbaka på kanalkryptering, och meddelandet visar **Mottagarens nyckel saknas**.

En konversation med publik nyckel har en krypteringsikon i sitt övre fält. En grön stängd lås betyder att direktmeddelandet skyddas av kryptering med publik nyckel; en röd överstruken nyckel betyder att nodens publika nyckel har ändrats och inte längre stämmer med den din nod sparade. Tryck på ikonen för detaljer. Ikonen beskriver konversationens kryptering, så den visar låsen i alla firmwareversioner i stället för de signerade eller verifierade märkena från nodlistan. Ett svar som kommer krypterat med en kanalnyckel i stället för publik nyckel stannar i samma konversation och bär en gul öppen lås bredvid sina signaldetaljer; vem som helst med den kanalnyckeln kan läsa det. Tryck länge på meddelandet för detaljer.

### Skicka ett direktmeddelande

1. Öppna fliken **Meddelanden** och välj en konversation, eller tryck och håll på en nod i nodlistan och välj **Meddelande**.
2. Skriv ditt meddelande och tryck på **Skicka**.

På ett tangentbord skickar Enter meddelandet och Shift+Enter börjar en ny rad. Enter-tangenten på skärmtangentbordet startar alltid en ny rad.

### Hantera konversationslistan

Fliken **Meddelanden** listar dina konversationer. Varje rad visar det du behöver se direkt, och du kan agera på den direkt:

- **Osända utkast finns kvar.** Skriv i en konversation och lämna utan att skicka, så finns texten kvar när du kommer tillbaka. Raden visar den som `Utkast: …` i stället för det sista meddelandet – ett osänt utkast är det raden väntar på *dig* för.
- **Märke för olästa.** En siffra visas på raden tills du öppnar konversationen.
- **Dra åt höger för att tysta** (dra igen för att slå på ljudet) och **dra åt vänster för att ta bort**. Ett svep tystar tills du slår på ljudet igen. Borttagning frågar först; tystning visar en notis med **Ångra**. Dessa tystningar är telefonens egna; en kanal som är tystad på radion förblir tyst tills du stänger av **Tysta på radion** i [kanalredigeraren](#lägga-till-en-kanal).
- **Tryck och håll för att markera** en eller flera konversationer och använd sedan åtgärdsfältet för att **Fäst**, **Markera som olästa**, tysta eller ta bort dem tillsammans. Tysta-knappen i åtgärdsfältet öppnar **Tysta aviseringar**, där du väljer **8 timmar**, **1 vecka** eller **Alltid**, eller **Slå på ljud**. När alla markerade konversationer redan är fästa blir **Fäst** till **Lossa**. Fästa konversationer har en fästmarkering och stiger till toppen av **sin egen sektion**.
- **(i)-ikonen högst upp i listan** öppnar en kort guide: vad tryck, tryck och håll och svep gör, hur man tystar och vad leveransetiketterna betyder.
- **Tystnadstiderna är desamma överallt:** 1 timme, 24 timmar, 2 dagar, 1 vecka, 2 veckor, 1 månad eller alltid (privata chattar, kanaler och en enhet på en kanal). Äldre 8-timmarstystningar fungerar fram till de går ut. Tystade meddelanden sparas fortfarande; det är bara aviseringar och ljud som är avstängda.
- **Listan är uppdelad i Kanaler och Direktmeddelanden**, var och en med en hopfällbar rubrik och sorterad för sig – så ett fäst direktmeddelande stiger inom sin egen sektion, inte över kanalsektionen.

### Konversationsbubblor

På Android 11 och senare kan en meddelandenotis öppnas som en flytande **bubbla** som ligger ovanpå allt annat du gör. Tryck på bubbelikonen i notisen för att göra en konversation till bubbla; Android kommer ihåg valet per konversation, och systemets inställningar för bubblor styr om de erbjuds alls.

### Meddelandestatus

En statusetikett visas endast under **dina egna** utgående meddelanden (inkommande meddelanden från andra visar ingen statusetikett):

| Status | Betydelse |
|--------|-----------|
| Skickar... | Köat eller redan överlämnat till din nod, ännu inte avgjort åt något håll. Båda stegen delar den här texten, men ikonen och färgen ändras när det fortskrider – ett gult uppladdningsmoln medan det står i kö, en blå pil när din nod har det |
| Levererat till mottagare | Ett kvitto kom tillbaka för ett direktmeddelande |
| Levererat till mottagare · bevisat | Den starkaste bekräftelsen. Kvittot bar ett bevis som bara mottagaren kunde ha skapat. Kräver firmware 2.8.1 eller senare |
| Leveransbevis misslyckades | Något kvitterade meddelandet utan nyckeln som bara mottagaren har, så kvittot visar inte att mottagaren fick det |
| Levererat till mesh | För en kanalsändning nådde meddelandet meshen (sändningar har inget kvitto per mottagare) |
| Vidarebefordrat, ej bekräftat av mottagare | För ett direktmeddelande, visat i en varningsfärg – meddelandet vidarebefordrades men inget kvitto har kommit tillbaka än |
| Dirigeras via SF++-kedjan… | Dirigeras/buffras av kedjan Store & Forward Plus Plus |
| Bekräftat på SF++-kedjan | Bekräftat levererat via SF++-kedjan |
| Fel | Leveransen misslyckades – tryck på statusen för den specifika orsaken (se [Leveransfel](#leveransfel)) |

Tryck på statusen under ett meddelande du skickat för att öppna dess leveransdetaljer. För ett misslyckat meddelande, eller ett direktmeddelande markerat **Vidarebefordrat, ej bekräftat av mottagare**, välj **Skicka om** för att skicka det igen. Meddelandet behåller sin plats i konversationen och statusen börjar om. **Skicka om** erbjuds inte vid **Kanal/nyckel stämmer inte** eller **Meddelandet är för stort för att skickas**, som ett nytt försök inte kan åtgärda, eller i en arkiverad konversation.

Samma dialog anger noden som vidarebefordrade meddelandet: för ett kanalmeddelande noden som vidarebefordrade det, och för ett direktmeddelande noden som vidarebefordrade kvittot tillbaka, till exempel **Kvitto vidarebefordrat av Ridge (0x5A)**. Ett paket bär bara den sista byten av vidarebefordrarens nod-ID, så namnet är appens bästa gissning bland de noder den känner och kan vara fel. Ingen rad visas när ingen vidarebefordran har registrerats, när kvittot kom direkt från mottagaren, eller när din nod fick det via MQTT. Ett kvitto som gick över en MQTT-brygga och sedan nådde din nod via LoRa anger dess sista LoRa-vidarebefordrare, om din nod kör firmware 2.7.5 eller senare.

### Leveransfel

När ett meddelande inte går fram visar felindikatorn vad som gick fel:

| Fel | Betydelse | Vad du gör |
|-----|-----------|------------|
| Ingen väg | Ingen väg finns till målnoden | Mottagaren kan vara offline eller utanför meshens räckvidd. Försök senare eller flytta närmare. |
| Inget radiogränssnitt | Inget radiogränssnitt tillgängligt för att skicka | Kontrollera att din nod är ansluten och tillgänglig. |
| Kunde inte leverera till mesh | Försöken är slut. Samma etikett täcker tre bakomliggande orsaker – en vidarebefordrare som nekar (NAK), en vanlig timeout och slut på omsändningar. Ett meddelande som en vidarebefordrare redan kvitterat behåller **Levererat till mesh** eller **Vidarebefordrat, ej bekräftat av mottagare** när omsändningarna tar slut | Flytta närmare, förbättra signalen eller vänta tills förhållandena blir bättre. Tryck på felet för den specifika orsaken. |
| Hastighetsbegränsad | Meshen stryper dig för att du skickar för snabbt | Vänta innan du skickar igen. |
| Inte behörig | Mottagaren avvisade begäran | Kontrollera att du har rätt kanal och nycklar för den noden. |
| Mottagaren behöver din nyckel | Krypteringen för direktmeddelandet kunde inte slutföras eftersom den andra noden ännu inte har din publika nyckel | Utbyt nodinformation – nyckeln följer med den. Vanligt vid ett första DM till en ny kontakt. |
| Mottagarens nyckel saknas | Du har inte mottagarens publika nyckel | Vänta tills deras nodinformation kommer, eller be dem sända den. |
| Kunde inte skicka krypterat meddelande | Kryptering misslyckades för detta direktmeddelande | Kontrollera att båda noderna har utbytt nycklar och kör kompatibel firmware. |
| Administratörssessionen gick ut | En fjärradministrationssession tog slut på tid | Öppna fjärrnodens inställningar igen för att starta en ny session. |
| Administratörsnyckel inte godkänd | Målnoden accepterar inte din administratörsnyckel | Kontrollera att administratörsnyckeln stämmer på båda noderna. |
| Kanal/nyckel stämmer inte | Målkanalen/nyckeln stämmer inte | Kontrollera att båda noderna delar samma kanal och PSK. |
| Meddelandet är för stort för att skickas | Meddelandet överskrider maximal nyttolaststorlek | Korta ner meddelandet och försök igen. |
| Inget svar från appen | Appen eller tillägget svarade inte på begäran | Försök igen eller kontrollera målappens eller modulens status. |
| Gräns för duty cycle | Regional gräns för sändningstid nådd | Vänta tills duty cycle-fönstret återställs. |
| Ogiltig begäran | Felformaterad eller ogiltig begäran | Försök igen efter att ha uppdaterat eller startat om appen om det kvarstår. |

> 💡 **Tips:** De flesta leveransfel löser sig själva. Om en nod är tillfälligt nåbar försöker meshen igen. Vid ihållande fel **Ingen väg**, kontrollera att mellanliggande Router-noder är online.

## Meddelandefunktioner

### Snabbchatt

Förinställda meddelanden för snabb kommunikation, användbara när det är opraktiskt att skriva (handskar, liten skärm, bråttom):

- Snabbchattraden är dold tills du slår på den. Öppna en konversation, tryck på överflödsmenyn i det övre fältet och tryck sedan på **Visa snabbchattmenyn**. **Dölj snabbchattmenyn** lägger undan raden igen.
- Raden har en inbyggd post, 🔔-larmklockan. Den lägger till ett larmmeddelande som innehåller ett klockatecken, vilket klienter som stöder det markerar som larm. Alla andra knappar på raden är ett du skapat själv.
- Lägg till, redigera, ordna om och ta bort dina egna poster i samma överflödsmeny – tryck på **Snabbchattalternativ**.

![Snabbchattalternativ](../../assets/screenshots/messages_quick_chat.png)

Varje snabbchattpost har ett **Namn** – knappetiketten, högst fem tecken, alltid versaler och ifyllt automatiskt från meddelandetexten – och **Meddelandet** den bär. En omkopplare avgör vad knappen gör när du trycker på den. En ny post startar på **Skicka direkt**, så ett tryck skickar meddelandet direkt; stäng av omkopplaren så ändras etiketten till **Lägg till i meddelande**, vilket lägger texten i inmatningsfältet så att du kan redigera den först.

![Ny snabbchattdialog med namn, meddelande och omkopplare för skicka direkt](../../assets/screenshots/messages_edit_quick_chat.png)

### Söka i meddelanden

Sökningen omfattar hela historiken i en konversation, från chattskärmen:

1. Öppna en konversation (en kanal eller ett direktmeddelande).
2. Tryck på **sökikonen** i det övre fältet.
3. Skriv i fältet **Sök meddelanden…**. Sökningen körs medan du skriver, över alla sparade meddelanden i konversationen.
4. Använd räknaren **N / M** och pilarna **föregående / nästa** för att hoppa mellan träffarna, som markeras i konversationen.

![Sökfält för meddelanden med resultaträknare och pilar för föregående/nästa](../../assets/screenshots/messages_search_bar.png)

Sökningen stannar i konversationen du öppnade den från och når inte andra kanaler eller kontakter. Den matchar meddelandena som är sparade i din telefon, så den fungerar offline.

### Meddelandefilter

Konversationens överflödsmeny når också meddelandefiltret, som döljer meddelanden som innehåller ord du anger. **Meddelandefilter** öppnar dess inställningar, **Visa N filtrerade** visar vad det dolde i denna konversation, och **Inaktivera filter här** stänger av det för just denna konversation. Se [Inställningar – Moduler och admin](settings-module-admin) för ordlistan.

### Meddelandebubblor

Meddelanden visas som chattbubblor – skickade meddelanden till höger, mottagna till vänster. Varje bubbla visar avsändaren, tidsstämpeln och leveransstatus. Meddelanden som är svar har en citerad förhandsvisning av originalmeddelandet ovanför svaret.

### Textformatering

Meddelanden stöder lättviktig inline **Markdown**. Mottagna meddelanden visar formateringen med syntaxtecknen borttagna:

| Typ | Syntax | Visas som |
|-----|--------|-----------|
| Fet | `**fet**` | **fet** |
| Kursiv | `*kursiv*` | *kursiv* |
| Genomstruken | `~~genomstruken~~` | ~~genomstruken~~ |
| Kod i rad | `` `kod` `` | `kod` med fast teckenbredd |
| Länk | `[etikett](https://example.com)` | en **etikett** som går att trycka på |

När du skriver, sätt fokus i meddelandefältet och skriv minst tre tecken för att visa en **formateringsverktygsrad** under inmatningen. Markera text och tryck på en stil för att omsluta den (tryck igen för att ta bort den); utan markering infogar en stil ett tomt par med markören mellan markörerna. Länkknappen öppnar en dialog där du anger en URL. Medan du skriver visar fältet den formaterade texten, men meddelandet du skickar innehåller fortfarande Markdown-tecknen.

Formatering skickas som bokstavliga tecken på meshen, samma byte som Apple-klienten skickar. Klienter som inte stöder Markdown (äldre appar, enkla firmwareklienter) visar de råa tecknen `**`/`~~`. Webbadresser, e-postadresser och telefonnummer länkas automatiskt oavsett om du använder Markdown.

### Omnämnanden

Skriv `@` när du skriver för att nämna en nod – en väljare föreslår matchande kontakter medan du skriver. I ett mottaget meddelande visas ett omnämnande som en markerad bricka med nodens namn; tryck på den för att hoppa direkt till nodens detaljsida.

### Reaktioner

Reagera på meddelanden med emojis:
- **Tryck och håll** på ett meddelande – eller dubbeltryck på det – för att visa en snabbreaktionsrad ovanför bubblan. Att öppna raden skickar ingenting.
- Raden läser från vänster: **Fler meddelandeåtgärder** (de tre prickarna), **Fler reaktioner** (lägg till), och sedan dina mest använda emojis, den mest använda precis bredvid knappen Lägg till.
- Tryck på en emoji i raden för att skicka den; tryck på **Fler reaktioner** för att öppna hela väljaren, eller var som helst utanför raden för att stänga den utan att skicka. En reaktion är ett riktigt mesh-paket, så den skickas bara när du väljer en emoji.
- Reaktioner visas under meddelandebubblan
- Flera användare kan reagera på samma meddelande
- Du kan reagera på dina egna meddelanden eller andras
- Tryck och håll på en reaktionsbricka för att öppna samma fält
- Tryck på en reaktionsbricka för att se vem som reagerade. En mottagen reaktion anger noden som vidarebefordrade den, och leveransdetaljerna för din egen reaktion anger vidarebefordraren på samma sätt som ett skickat meddelande gör

![Emojireaktionsbrickor visade under ett meddelande](../../assets/screenshots/messages_reaction.png)

Reaktioner använder mindre meshbandbredd än fulla textmeddelanden.

### Svara

**Dra ett meddelande åt höger** för att svara på det – skrivfältet öppnas med det meddelandet citerat.
Att dra förbi svarströskeln aktiverar åtgärden; att släppa innan den springer tillbaka utan att något skickas.
Svara finns också i åtgärdsbladet, som nås genom att trycka och hålla och sedan trycka på **Fler meddelandeåtgärder**.

### Dagsavgränsare

Meddelanden grupperas per dag. Avgränsaren ovanför det första meddelandet varje dag visar **Idag** eller **Igår** för de två senaste dagarna, och datumet självt för äldre.

### Hoppa till senaste

När du scrollar bakåt i en konversation visas en kontroll för att hoppa till det senaste. När meddelanden kommer medan du är uppscrollad anger den den senaste avsändaren och lägger till ett antal av de övriga olästa meddelandena. Antalet är meddelanden, inte personer – fem olästa från en person visas som deras namn **+4**.

### Meddelandeåtgärder

Tryck och håll eller dubbeltryck på ett meddelande för att öppna snabbreaktionsraden, tryck sedan på **Fler meddelandeåtgärder** (överflödesikonen på den raden) för att öppna åtgärdsbladet. Emojiraden löper över överkanten av bladet – det är där reaktionerna finns. Under den visas **Signerat · verifierat** på ett meddelande vars signatur din nod kontrollerade mot avsändarens nyckel, och **Leverans bevisad**, **Leveransbevis misslyckades** eller **Leveransbevis ej kontrollerat** visas när kvittot för ditt meddelande bar ett leveransbevis. Meddelandets tidsstämpel och leveransstatus följer, och för ett mottaget meddelande noden som vidarebefordrade det till dig, till exempel **Vidarebefordrat av Ridge (0x5A)**. Ingen vidarebefordrare visas för ett meddelande som hörts direkt från avsändaren eller som din nod fick via MQTT. Ett meddelande som gick över en MQTT-brygga och sedan nådde din nod via LoRa visar sin sista LoRa-vidarebefordrare, om din nod kör firmware 2.7.5 eller senare. Sedan följer dessa åtgärder:

- **Svara** – citera meddelandet i ditt svar
- **Kopiera** – kopiera meddelandetexten till urklippet
- **Översätt** – översätt ett mottaget meddelande till enhetens språk och växla mellan originaltexten och den översatta (endast Google Play-versionen; använder översättning på enheten). Den första översättningen till ett språk frågar om du vill ladda ner en språkmodell som bara behövs en gång och visar dess storlek, och översätter sedan när nedladdningen är klar. Om nedladdningen misslyckas, eller om meddelandet redan är på ditt språk, säger appen det i stället för att översätta
- **Markera** – starta flervalet, så att du kan agera på flera meddelanden samtidigt
- **Tysta meddelanden från den här enheten på den här kanalen** – (endast kanaler, inte på dina egna meddelanden) välj en tystnadstid från listan. Meddelandena sparas och syns fortfarande; bara aviseringar och ljud är avstängda, och endast på den kanalen. En liten högtalarikon visas bredvid den tystade enhetens namn, och samma menypost blir **Slå på ljud för den här enheten på den här kanalen**. Tystnaden överlever en omstart av appen
- **Ta bort** – ta bort meddelandet från den här telefonen. Det fungerar på alla meddelanden i konversationen, dina eller inte, och tar inte bort det från någon annans nod eller telefon

### Meddelandeprioritet

Appen skickar varje meddelande du skriver med samma, standardprioritet – det finns ingen nödnivå eller larmnivå att välja, och ingenting i appen höjer ett direktmeddelande över en kanalsändning. All prioritering mellan dem sker i firmware, inte här. (Appen markerar vissa av sin egen interna trafik, som administrations- och traceroute-paket, som tillförlitlig eller bakgrund, men det är inget du styr från meddelandeskrivaren.)

### Meddelandegränser

- **Maximal längd:** 200 byte (ungefär 200 tecken för ren ASCII-text)
- Gränsen på 200 byte gäller skrivfältet i appen – meshens nyttolastgräns är i sig 233 byte, så meddelanden från andra avsändare (t.ex. App Functions) kan komma något längre
- **Hastighetsbegränsning:** Meshen delar sändningstiden rättvist; stor meddelandevolym kan strypas
- **Leverans:** Meddelanden skickas om automatiskt om inget kvitto kommer

## Bästa praxis

- Använd kanaler för gruppkoordinering
- Använd direktmeddelanden för privat kommunikation mellan två personer
- Håll meddelandena korta – meshens bandbredd är begränsad
- Ställ in kryptering för känslig kommunikation

## Relaterade ämnen

- [Noder](nodes) – tryck på en nod för att starta ett direktmeddelande
- [Inställningar – Radio och användare](settings-radio-user) – ställ in kanalkryptering och presets
- [MQTT](mqtt) – bygg bryggor för kanalmeddelanden till internet
- [Kanalkonfiguration](https://meshtastic.org/docs/configuration/radio/channels) – detaljerade kanalinställningar på meshtastic.org
