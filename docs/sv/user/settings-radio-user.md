---
title: Inställningar — radio och användare
parent: User Guide
nav_order: 7
last_updated: 2026-12-18
description: Konfigurera din nods hårdvara, LoRa-förinställningar, användarprofil, positionsdelning, strömhantering och säkerhet.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Inställningar — radio och användare

Konfigurera din nods användaridentitet, region och LoRa-parametrar, position- och strömbeteende, nätverks- och Bluetooth-anslutning samt säkerhetsinställningar.

## Så fungerar skärmarna

Allt här finns på skärmen **Inställningar**. **Användare**, **LoRa**, **Kanaler** och **Säkerhet** listas där direkt,
under **Konfiguration**.
**Enhet**, **Position**, **Ström**, **Nätverk**, **Skärm** och **Bluetooth** ligger en nivå ner, under **Inställningar → Enhetskonfiguration**.
**Nätverk** visas bara på noder med Wi-Fi eller Ethernet, och **Bluetooth** bara på noder med Bluetooth.

Fältet **Sök i inställningar** överst på skärmen **Inställningar** hittar en inställning utifrån dess namn,
dess beskrivning eller ett närliggande begrepp, till exempel *ttl* för **Hop-gräns**.
Att välja ett resultat öppnar skärmen som innehåller inställningen, rullar dit och markerar den en stund.
Medan du administrerar en fjärrnod utelämnar resultaten appens egna inställningar för den här telefonen.

Utan ansluten nod öppnas skärmarna ändå och visar de inställningar som senast lästes från din egen nod,
under raden *Anslut till en radio för att ändra dessa inställningar.*
Reglagen är inaktiverade tills en nod ansluter.

Inställningarna använder vanliga reglage — rullgardinsmenyer, omkopplare och skjutreglage:

| Reglage | Skärmbild |
|---------|------------|
| Rullgardinsmeny | ![En rullgardinsinställning, utfälld för att visa sin lista med alternativ](../../assets/screenshots/settings_dropdown.png) |
| Omkopplare | ![En omkopplare i läget på](../../assets/screenshots/settings_switch.png) |
| Skjutreglage | ![Ett skjutreglage med sitt aktuella numeriska värde visat](../../assets/screenshots/settings_slider.png) |

## Användarinställningar

### Användarprofil

Under **Inställningar → Användare**. Skärmen visar också det skrivskyddade **Nod-ID** och **Hårdvarumodell**.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Licensierad amatörradio (Ham) | Slå på om du har en licens för amatörradio. Att slå på det kräver en bekräftelsedialog först, eftersom det licensierade läget tar bort kanalkrypteringsnycklarna och skickar all trafik som okrypterad text. På firmware som signerar paket visar sammanfattningen att en signerad NodeInfo kopplar ditt anropstecken till din nodnyckel utan att bevisa att du har licensen, och att signeringen upptäcker ändringar men inte gör trafiken privat eller stoppar upprepning. På din egen nod döps **Långt namn** då om till **Anropstecken** (upp till 7 tecken), och ett separat, valfritt **Långt namn** läggs till och fogas efter anropstecknet. Via fjärradministration är fältet kvar som **Långt namn** | Av |
| Långt namn | Namnet din nod sänder ut. Upp till 24 byte på firmware 2.8 eller nyare, och 39 på äldre firmware. För att byta namn på en annan nod bara på den här enheten, se [Visningsnamn](nodes#visningsnamn) | Satt av firmware |
| Kort namn | Upp till fyra tecken | Satt av firmware |
| Statusmeddelande | En kort, offentlig fri text som andra noder visar bredvid din nod, upp till 80 byte, rensas med **✕** i fältet. Noden sänder det till mesh när du ändrar det och igen var 12:e timme. Kräver firmware 2.7.20 eller nyare, och finns inte på äldre firmware | Tomt |
| Ej meddelbar | Markerar noden som obevakad eller infrastruktur, en som ingen ska försöka skicka meddelanden till. Appen visar den med en ikon i nodlistan. Firmware 2.6.9 eller nyare krävs för att ändra den | Av |

### Tillämpa ändringar

Sidfoten visas så snart du ändrar något. **Ignorera** kastar bort ändringen, och den andra knappen skriver den till noden. Den heter **Spara och starta om** på skärmarna som firmware tillämpar med en omstart — Position, Nätverk, Bluetooth, Säkerhet och de flesta modulskärmarna — och **Spara** på alla andra.

Statusmeddelandet sparas med samma **Spara**, men det startar aldrig om noden. Liksom resten av den här skärmen kan det redigeras på en fjärrnod som du administrerar.
För din egen nod finns en genväg medan den är ansluten:
tryck länge på din nod i [nodlistan](nodes.md) och välj **Uppdatera status**.
Äldre firmware och en frånkopplad nod har ingen genväg,
men fältet självt är fortfarande vägen in.

## Enhetskonfiguration

Under **Inställningar → Enhetskonfiguration → Enhet**. Dessa inställningar bestämmer nodens roll i mesh och dess lokala hårdvarubeteende.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Knapp-GPIO / Summer-GPIO | Avancerat: vilka stift användarknappen och PWM-summern är kopplade till | 0 (kortets standard) |
| Enhetsroll | Nodens beteende: **Klient**, **Klient tyst**, **Klient dold**, **Klientbas**, **Router**, **Router sen**, **Spårare**, **Sensor**, **TAK**, **TAK-spårare** eller **Hittat och förlorat**. Beskrivningen av den valda rollen visas under fältet. Att välja **Router** eller **Router sen** öppnar en dialog där du bekräftar att du har läst vägledningen om enhetsroller innan **Godkänn** blir tillgänglig | Klient |
| Inaktivera LED-hjärtslag | Styr den blinkande statuslampan. Trots namnet är omkopplaren på medan lampan blinkar | På (lampan blinkar) |
| Dubbeltryck som knapp | Behandla ett dubbeltryck på en stödd accelerometer som ett knapptryck | Av |
| Intervall för nodinfosändning | Hur ofta noden presenterar sig igen. En rullgardinsmeny med fasta intervall: **Ej satt**, och sedan 3 till 72 timmar | 3 timmar |
| Vidarebefordringsläge | Vilka paket noden vidarebefordrar: **Alla**, **Alla utan avkodning**, **Endast lokalt**, **Endast kända**, **Inga** eller **Endast kärn-portnummer**. Beskrivningen av det valda läget visas under fältet. **Inga** tillåts inte med routerrollerna | Alla |
| Tidszon | POSIX-tidszonssträng för datum på nodens skärm och i dess logg. **Använd den här enhetens tidszon** fyller i den från telefonen eller datorn som kör appen, och **✕** rensar den | Tomt |
| Ad hoc-ping vid trippeltryck | Skicka en position på primärkanalen när användarknappen trycks tre gånger | På |

## LoRa-konfiguration

Under **Inställningar → LoRa**. Dessa inställningar avgör var och hur noden sänder. Region, förinställning och de manuella modeminställningarna finns på kortet **Alternativ**. Resten finns under **Avancerat**.

> ⚠️ **Viktigt:** Att använda fel region kan bryta mot lokala radioregler. Se [guiden för regionkonfiguration](https://meshtastic.org/docs/getting-started/initial-config) på meshtastic.org för detaljer.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Bandbredd (kHz) | Endast manuellt läge: kanalens bandbredd i kHz, som du skriver in direkt. För regionen 2,4 GHz erbjuder appen i stället en lista över de bandbredder din nod stöder, med **Standard (812,5 kHz)** överst. Ett lagrat värde som inte finns på listan visas som *Stöds inte* och blockerar sparandet tills du väljer ett som stöds | Från förinställning |
| Kodningshastighet | Endast manuellt läge: 5 till 8, nämnaren i 4/n. Mer redundans kostar sändningstid | Från förinställning |
| Åsidosätt kodningshastighet | Endast förinställningsläge, firmware 2.7.18 eller nyare: höjer förinställningens kodningshastighet för mer felrättning samtidigt som bandbredd och spridningsfaktor behålls. Bara hastigheter över förinställningens egen erbjuds, och en förinställning som redan är på 4/8 har inga. Noder med samma förinställning hör fortfarande varandra, men varje paket tar längre tid i luften och använder mer av arbetscykeln. Byter du till en förinställning som redan uppfyller åsidosättningen återställs den till förinställningens standard | Förinställningens standard |
| Åsidosätt frekvens | Åsidosätter den beräknade driftfrekvensen helt, i MHz. Det förskjuter inte det beräknade värdet. När den är 0 visar fältet den beräknade frekvensen med **Auto** bredvid | 0 (använd beräknad) |
| Frekvensplats | Vilken plats inom regionens band som ska användas. Vid 0 väljer regionen platsen, oftast utifrån namnet på primärkanalen, och fältet visar den platsen med **Auto** bredvid | 0 (automatisk) |
| Hop-gräns | Hur många gånger ett meddelande får upprepas innan det slutar vidarebefordras, 0 till 7 | 3 |
| Ignorera MQTT | Släpp paket som kom via MQTT i stället för över luften. Firmware slår på detta åt dig när du väljer en region med en gräns för arbetscykel — EU-banden, Thailand och Ukraina 433 | Av, tills du väljer en region med arbetscykelgräns |
| OK för MQTT | Tillåt att dina paket vidarebefordras till MQTT av gateways | Av |
| Åsidosätt arbetscykel | Ignorerar regionens gräns för arbetscykel. Olagligt i de flesta regioner; slå bara på det där din licens tillåter det | Av |
| PA-fläkt avstängd | Stäng av effektförstärkarens fläkt. Visas bara på hårdvara som har en | Av |
| Förinställningar | Avvägning mellan hastighet och räckvidd, listade med fullt namn, till exempel **Long Range - Fast**. Se [Modemförinställningar](#modemförinställningar) | Long Fast. När en nod med firmware 2.8 eller nyare först ställs in på regionen Förenta staterna väljer appen Long Turbo |
| Region | Regulatorisk region för frekvensband. Du måste ställa in den innan du sänder. På firmware 2.8 eller nyare skapar den första regionen som ställs in även nodens identitetsnyckel och ger den ett nytt nodnummer | Ej satt (måste konfigureras) |
| RX-förstärkning | Extra mottagningsförstärkning på SX126x-radios; kostar lite ström | På |
| Spridningsfaktor | Endast manuellt läge: 5 till 12. Högre sprider längre men långsammare. På SX127x (RF95)-radios accepterar firmware inte 5 eller 6 och använder 11 i stället | Från förinställning |
| Sändning aktiverad | Stänger du av detta blir noden enbart mottagande | På |
| Sändningseffekt | I dBm. 0 använder den högsta effekt som är tillåten i regionen, vilket passar de flesta noder | 0 (regionens max) |
| Transparent läge | Gör noden till ett rått LoRa-modem för ett annat program, till exempel meshtasticd. Appen ber dig bekräfta innan du slår på det, eftersom meddelanden, positioner, noduppdateringar och fjärradministration slutar fungera från appen medan det är på. Du kan bara ändra det på noden du är ansluten till. En fjärrnod där det är på visas skrivskyddad, eftersom fjärradministration inte når en nod i transparent läge. Firmware som inte stöder det ignorerar inställningen, och sparandet säger det. Se [Transparent läge](connections#transparent-läge) | Av |
| Använd förinställning | Stäng av för att ställa in **Spridningsfaktor**, **Kodningshastighet** och **Bandbredd** för hand i stället för att ta dem från modemförinställningen | På |

Listan över förinställningar filtreras också efter vad din region lagligen tillåter,
så en förinställning som är tillåten i en region visas inte i en annan.
Att byta region kan därför göra din nuvarande förinställning olaglig. Appen rättar det åt dig och byter till regionens egen standard i stället för att lämna en oanvändbar inställning kvar.
Listan över regioner filtreras i sin tur efter vad din firmware stöder,
så regionerna som lades till i 2.8 visas bara på 2.8 eller senare, tillsammans med den region som noden redan har satt.

Vissa regioner är tilldelningar för amatörradio, vars förinställningar bara licensierade operatörer får använda. På firmware 2.8 eller nyare vet appen vilka regioner det är, och gråar ut hela listan **Förinställningar** tills **Licensierad amatörradio (Ham)** slås på för noden du konfigurerar. Texten under fältet säger det medan det är gråat.

### Modemförinställningar

Förinställningarna Lite, Narrow, Medium Turbo och Tiny kräver firmware 2.8 eller nyare. Appen döljer dem på äldre noder.

Den här tabellen använder de korta namnen. Rullgardinsmenyn **Förinställningar** skriver ut varje namn fullt, till exempel **Long Range - Fast**, **Short Range - Turbo** och **Lite - Slow**.

Värdena för **SNR-gräns** är medvetet negativa. LoRa kan avkoda signaler *under* brusgolvet, så en mer negativ gräns betyder att förinställningen tål en svagare, brusigare signal (mer räckvidd). Se [Så fungerar signalmätaren](signal-meter) för den fullständiga förklaringen.

| Förinställning | Räckvidd | Hastighet | SNR-gräns | Bäst för |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Tät stad med fri sikt; dataintensiva program |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Stadskvarter; byggnader inom några kvarter |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Förort med kort räckvidd; måttlig byggnadstäthet |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Förorter; måttlig byggnadstäthet |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Förort/landsbygd; måttlig räckvidd med lägre hastighet |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | Ungefär samma räckvidd som Long Fast men med 500 kHz bandbredd; snabbare genomströmning |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Allmän användning (standard)** — balanserad räckvidd och hastighet |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Landsbygd med viss terräng; enstaka användning |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | EU:s SRD-band 866 MHz (125 kHz BW); jämförbar med Medium Fast |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | EU:s SRD-band 866 MHz (125 kHz BW); jämförbar med Long Fast |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | EU-band 868 MHz (62,5 kHz BW); undviker störningar från andra enheter |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | EU-band 868 MHz (62,5 kHz BW); jämförbar med Long Fast |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Som Medium Fast men med 500 kHz bandbredd; inte laglig i alla regioner. Kräver firmware 2.8 eller nyare |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | Amatörband som begränsar upptagen bandbredd; dessa förinställningar använder 15,6 kHz. Kräver firmware 2.8 eller nyare, en SX126x- eller SX127x-radio och en TCXO på ±5 ppm eller bättre |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | Samma bandbegränsningar som Tiny Fast, längre räckvidd. Samma krav på firmware, nod och TCXO |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Utfasad. Fortfarande valbar, men kan tas bort i en framtida firmwareversion |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Utfasad. Firmware 2.6.5 och nyare stöder den inte längre |

#### Välja en modemförinställning

Modemförinställningen styr den grundläggande avvägningen mellan **räckvidd** och **datatakt**:

- **Långsammare förinställningar** använder mer spridning, vilket gör att signaler kan avkodas vid svagare signalnivåer (lägre SNR-gräns). Det ger längre räckvidd men färre byte per sekund.
- **Snabbare förinställningar** packar mer data i varje sändning men kräver en starkare signal för att avkodas.

**Praktiska råd:**

- **Stadsmesh (många noder, korta avstånd):** Använd **Long Fast** (standard) eller **Short Fast**. Högre hastighet innebär mindre trängsel i sändningstiden när många noder delar kanalen.
- **Landsbygds-/glesmesh (få noder, långa avstånd):** Använd **Long Moderate**. Räckvidd väger tyngre än hastighet när noderna ligger långt isär.
- **EU:s regelefterlevnad för 866/868 MHz:** Använd **Lite Fast**, **Lite Slow**, **Narrow Fast** eller **Narrow Slow** — de är optimerade för EU:s SRD- och 868 MHz-band med smalare bandbredder.
- **Fasta infrastrukturlänkar:** Använd **Short Turbo** eller **Long Turbo** för dedikerade punkt-till-punkt-länkar med bra antenner och fri sikt.
- **Blandade miljöer:** Håll dig till **Long Fast** — det är gemenskapens standard och säkerställer kompatibilitet med andra i ditt område.

Alla noder på samma kanal måste använda samma modemförinställning. Noder med olika förinställningar kan inte kommunicera, även om de delar samma frekvens och krypteringsnyckel.

Räckviddsuppskattningarna i tabellen [Modemförinställningar](#modemförinställningar) förutsätter platt terräng och måttliga antenner. En höjdfördel (kulle, tak) ökar den effektiva räckvidden kraftigt. En väl placerad router med Long Fast kan ofta överträffa en nod på marknivå med Long Slow.

## Skärmkonfiguration

Under **Inställningar → Enhetskonfiguration → Skärm**. Dessa styr **nodens egen skärm**, inte appens.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| 12-timmarsklocka | Visa nodens klocka i 12-timmarsformat i stället för 24-timmarsformat | Av |
| Peka alltid norr | Visas bara för en nod med firmware äldre än 2.7.1, eller medan inställningen fortfarande är på. Firmware 2.7.1 och nyare ignorerar den: kompassstilen väljs på noden, i dess meny **Kompass** | Av |
| Fet rubrik | Rita skärmens rubriktext i fetstil | Av |
| Karusellintervall | Hur ofta noden går vidare till nästa skärm av sig själv: **Ej satt** (aldrig), eller 15 sekunder till 15 minuter | Ej satt |
| Kompassorientering | Rotationsförskjutning för kompassrosen: **0°**, **90°**, **180°** eller **270°**, var och en med en **Inverterad**-variant | 0° |
| Skärmläge | Skärmlayout: **Standardlayout för 128x64-skärm**, **Optimerad för 2-färgsskärmar**, **Inverterad övre list för 2-färgsskärmar** eller **Helfärgs-TFT-skärmar** | Standard, eller färg på noder med färgskärm |
| Enheter på skärmen | **Metriska** eller **Imperiska** enheter på nodens skärm | Metriska |
| Vänd skärmen | Vänd skärmen för en inverterad montering | Av |
| Långa nodnamn | Visa fullständiga nodnamn på nodens skärm i stället för korta namn. Visas för firmware 2.7.13 och senare | Av |
| Meddelandebubblor | Rita meddelanden på nodens skärm som bubblor. Visas för firmware 2.7.19 och senare | På för en färgskärm på 200 pixlar eller större, annars Av |
| OLED-typ | Åsidosätter den automatiska OLED-identifieringen: **Identifiera automatiskt**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** eller **SH1107 roterad** | Identifiera automatiskt |
| Skärmen på i | Hur länge skärmen är tänd efter ett knapptryck eller ett mottaget meddelande: 15 sekunder till 1 timme, eller **Alltid på** | 10 minuter |
| Väck skärmen vid tryck eller rörelse | Tänd skärmen när noden trycks på eller flyttas. Kräver en accelerometer | Av |

## Positionskonfiguration

Under **Inställningar → Enhetskonfiguration → Position**. Dessa inställningar bestämmer varifrån nodens position kommer och hur ofta den delas.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Sändningsintervall | Längsta tiden noden går utan att sända sin position: **Ej satt**, eller 1 minut till 72 timmar | 1 timme |
| Fast position | Sänd en manuellt angiven **Latitud**, **Longitud** och **Höjd** i stället för en live-GPS-position. **Ange från den här enhetens plats** fyller i dem från telefonen eller webbläsaren som kör appen. På Android, när appen inte har åtkomst till exakt plats, ber den först om det, och du väljer exakt eller ungefärlig. Knappen som ställer in fast position från din plats fungerar nu även på datorn. | Av |
| GPS-aktiverings-GPIO / GPS-mottagnings-GPIO / GPS-sändnings-GPIO | Avancerat: de stift som en tilläggs-GPS-modul är kopplad till. Dolda på kort vars tillverkare kopplade GPS:en, om inte ett stift redan har ett värde | 0 |
| GPS-läge | **Aktiverat**, **Inaktiverat** eller **Finns inte**. Dolt medan **Fast position** är på | Beror på hårdvaran |
| Minsta avstånd | I meter. Med **Smart position** på, hur långt du måste röra dig innan en sändning övervägs | 100 m |
| Minsta intervall | Med **Smart position** på, den kortaste tiden mellan sändningar när avståndet har uppnåtts | 5 minuter |
| Positionsflaggor | En grupp kryssrutor som väljer vilka fält som följer med en position, till exempel höjd, dess referens och precision, satelliter i sikte och tidsstämpel | **Höjd**, **Höjd är havsnivå**, **Fordonets hastighet**, **Fordonets riktning**, **DOP** och **Antal satelliter** |
| Smart position | Sänd utifrån rörelse snarare än enbart efter klockan | På |
| Uppdateringsintervall | Hur ofta noden frågar sin GPS efter en position. Dolt medan **Fast position** är på | 2 minuter |

## Strömkonfiguration

Under **Inställningar → Enhetskonfiguration → Ström**. Dessa inställningar avväger batteritid mot tillgänglighet.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Åsidosättning av ADC-multiplikator | Slå på en manuell korrigering av batterispänningsavläsningar | Av |
| ADC-åsidosättning | Själva korrigeringsfaktorn, visas bara medan åsidosättningen är på | — |
| Batteri INA_2XX I2C-adress | Adress till en extern INA-seriens effektsensor, om en är monterad | 0 |
| Minsta vakentid | Den kortaste tiden noden är vaken när den väckts | 10 sekunder |
| Strömsparläge | Sov så mycket som möjligt. På rollerna Spårare och Sensor inkluderar detta LoRa-radion. Inte för en nod du använder med appen, eller en utan användarknapp | Av |
| Avstängning vid strömavbrott | Hur lång tid efter att extern ström tagits bort innan noden stängs av. **Ej satt** inaktiverar det, och värden under 30 sekunder höjs till 30 | Ej satt |
| Varaktighet för djupviloläge | Hur länge det djupaste viloläget varar | — |
| Vänta på Bluetooth-varaktighet | Hur länge det väntar på att en telefon ska ansluta innan den somnar | 1 minut |

## Nätverkskonfiguration

Under **Inställningar → Enhetskonfiguration → Nätverk**, på noder med Wi-Fi eller Ethernet.
När noden är på ett nätverk visar ett kort **Aktuella anslutningar:** överst dess **Wi-Fi-IP:** eller **Ethernet-IP:**.

> ⚠️ **Varning:** Att slå på **WiFi aktiverat** eller **Ethernet aktiverat** avslutar Bluetooth-anslutningen mellan din telefon och noden. Anslut via nätverket igen efteråt från skärmen [Anslutningar](connections), eller stäng av Wi-Fi igen från nodens egen skärm eller över USB. Att spara den här skärmen startar alltid om noden.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Adressläge | **DHCP**, eller **Statisk** med de fyra adressfälten som följer | DHCP |
| Ethernet aktiverat | Använd en kabelansluten förbindelse. Visas bara på hårdvara som har Ethernet | Av |
| IP / Gateway / Subnät / DNS | Den statiska adressen, visas bara när **Adressläge** är **Statisk** | — |
| NTP-server | Server för tidssynkronisering | `meshtastic.pool.ntp.org` |
| Lösenord | Nätverkslösenord. Visas först när **WiFi aktiverat** är på | — |
| Rsyslog-server | Server för fjärrloggning | — |
| SSID | Nätverksnamn att ansluta till. Visas först när **WiFi aktiverat** är på. **Välj ett Wi-Fi-nätverk från listan** visar 2,4 GHz-näten runt telefonen eller datorn (det aktuella nätverket överst, och ett hänglås markerar nät med lösenord). När du valt ett nätverk med lösenord frågar ett separat fönster efter det, och efter **Anslut** får radion nätverket och lösenordet på en gång och ansluter (som **Skicka**). Ett nätverk utan lösenord ansluter direkt. Appen läser aldrig telefonens sparade lösenord. **Skanna Wi-Fi-QR-kod** fyller i den och **Lösenord** från en vanlig Wi-Fi-QR-kod. På Android fyller det samma sätt om du håller telefonen mot en Wi-Fi-NFC-tagg medan den här skärmen är öppen, och appen erbjuder att öppna systeminställningarna om NFC är avstängt | — |
| UDP-sändning | Dela mesh-trafik med andra noder över det lokala nätverket | Av |
| WiFi aktiverat | Anslut noden till Wi-Fi | Av |

![Nätverkskonfiguration med en statisk IPv4-adress inmatad](../../assets/screenshots/settings_ipv4_field.png)

## Bluetooth-konfiguration

Under **Inställningar → Enhetskonfiguration → Bluetooth**, på noder med Bluetooth.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Bluetooth aktiverat | Slå noden Bluetooth på eller av | På, utom på vissa noder med färgskärm |
| Fast PIN-kod | PIN-kod för parkoppling, används med **Fast PIN**. Måste vara sex siffror från 100000 till 999999, så en inledande nolla är inte tillåten. Fältet blir rött och **Spara** förblir inaktiverat när du har redigerat PIN-koden till en ogiltig, eller när **Parkopplingsläge** är **Fast PIN** och PIN-koden är ogiltig | 123456 |
| Parkopplingsläge | **Slumpmässig PIN**, **Fast PIN** eller **Ingen PIN (Just Works)** | **Slumpmässig PIN** på noder med skärm, **Fast PIN** på noder utan |

## Säkerhetskonfiguration

Under **Inställningar → Säkerhet**. Skärmen är grupperad i kort: **Paketens äkthet**, **Nyckel för direktmeddelanden** (nodens nyckelpar), **Administratörsnycklar**, **Loggar** och **Administration**.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Administratörsnyckel | Publika nycklar som får administrera den här noden på distans, upp till tre | Ingen |
| Säkerhetskopior av nycklar | Spara en krypterad säkerhetskopia av nodens nycklar på den här telefonen. Bara för din egen nod, och inte i skrivbordsappen | — |
| Felsökningsloggar | Skriv ut direkt felsökningslogg över seriell port, och visa och exportera nodloggar med redigerade positioner över Bluetooth | Av |
| Ta bort nyckelsäkerhetskopia | Ta bort den lagrade nyckelsäkerhetskopian från den här telefonen | — |
| Hanterad enhet | Låser hela listan Konfiguration, inte bara kanaler — varje inställning på noden blir skrivskyddad och bara en administratör kan ändra något. Kan bara väljas när en **Administratörsnyckel** har en 32-byte-nyckel, och sparande utan någon 32-byte-administratörsnyckel kvar stänger av den. Appen kontrollerar bara längden, så bekräfta att en administratörsenhet har motsvarande privata nyckel innan du slår på detta. Om alla administratörsnycklar förloras är den enda återställningen att radera noden med [Web Flasher](https://flasher.meshtastic.org) | Av |
| Privat nyckel | Nodens privata nyckel (hantera säkert). Visas redigerad när du ser en annan nod via fjärradministration — firmware skickar den inte | Genererad av noden |
| Skyddsnivå | Hur osignerade paket behandlas: **Strikt — kräv autentisering**, **Balanserad — föredra autentiserade**, eller **Kompatibel — acceptera osignerade**. Kräver firmware som stöder paketsignering. **Strikt** kräver bekräftelse | Kompatibel |
| Publik nyckel | Nodens publika nyckel (skrivskyddad) | Härledd från den privata nyckeln |
| Skapa ny privat nyckel | Utfärdar ett nytt nyckelpar för den här noden, efter bekräftelse. Varje kamrat som kände din gamla nyckel måste lära sig den nya | — |
| Återställ nycklar | Skriver tillbaka de säkerhetskopierade nycklarna till noden (tillgängligt när en säkerhetskopia finns) | — |
| Seriell konsol | Seriell konsol via Stream-API:et | På |

### Låsningsläge

Låsning krypterar enhetens lagring och kräver en lösenfras för varje anslutning.
Det kräver firmware som stöder det. Raden visas inte annars.

> ⚠️ **Varning:** Det finns ingen återställning av lösenfrasen. Om du förlorar den måste du radera enheten för att få tillbaka den,
> vilket förstör dess nycklar, kanaler och inställningar.

När du slår på det får du ange och bekräfta en lösenfras, och bekräfta att **det låser felsöknings-porten (SWD) på hårdvara där låsningen träder i kraft**.
Den delen går inte att ångra från appen.
Om du stänger av låsningen senare avkrypteras lagringen och enheten startar om, men porten förblir låst.
För att öppna den igen krävs en fullständig chipradering med en felsökningsprobe, vilket förstör allt på enheten.

Tillsammans med lösenfrasen anger du gränserna som avslutar en session automatiskt:

| Fält | Vad det gör |
|---|---|
| Återstående starter | Hur många starter av enheten det upplåsta läget överlever. Börjar på 50 |
| Timmar till utgång | Den verkliga livslängden för det upplåsta läget |
| Sessionstak (minuter) | Ett tak per start för drifttiden i upplåst läge. 0, standard, betyder inget tak |

När det är aktivt lyder raden *Aktiv — lagring krypterad, den här anslutningen autentiserad* när den är upplåst,
eller *Aktiv — ange din lösenfras för att låsa upp den här anslutningen* när den inte är det.
**Lås nu** avslutar den aktuella sessionen omedelbart.
Upprepade felaktiga lösenfraser begränsas med en fördröjning innan du kan försöka igen.

## Relaterade ämnen

- [Inställningar — moduler och administration](settings-module-admin) — valfria funktionsmoduler och enhetsadministration
- [Signalmätare](signal-meter) — hur modemförinställningar påverkar trösklar för signalkvalitet
- [LoRa-konfiguration](https://meshtastic.org/docs/configuration/radio/lora) — detaljerad referens för LoRa-inställningar på meshtastic.org
- [Första konfigurationen](https://meshtastic.org/docs/getting-started/initial-config) — guide för regioninställning på meshtastic.org
