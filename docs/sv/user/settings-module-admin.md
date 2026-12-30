---
title: Inställningar — Moduler & administration
parent: Användarguide
nav_order: 8
last_updated: 2026-12-27
description: Konfigurera valfria funktionsmoduler (MQTT, telemetri, förinställda meddelanden, TAK och mer) och utför administration av enheten.
aliases:
  - modules
  - module-config
  - administration
---

# Inställningar — Moduler & administration

Konfigurera valfria funktionsmoduler och utför administration av enheten. Moduler utökar MT_SW med specialiserade funktioner — var och en kan slås på eller av oberoende av de andra.

Aktivera bara de moduler du använder. Att stänga av oanvända moduler minskar lufttid, sparar batteri och gör konfigurationen enklare. En modul du förväntar dig kan saknas av tre skäl: din nods roll aktiverar den inte, din firmware är äldre än versionen som lade till den, eller firmware-bygget utesluter den för just den här hårdvaran.

Modulinställningar använder en kortbaserad layout med omkopplare, rullgardinsmenyer, textfält och skjutreglage:

![En omkopplare i läget på](../../assets/screenshots/settings_switch.png)

![En rullgardinsinställning, utfälld så att listan med alternativ syns](../../assets/screenshots/settings_dropdown.png)

![Ett textfält med ett värde inskrivet](../../assets/screenshots/settings_text_field.png)

![Ett modulkort med sin rubrik och grupperade reglage](../../assets/screenshots/settings_titled_card.png)

## Modulkonfiguration

Varje modul finns under **Inställningar → Modulkonfiguration**.

Att spara en modulskärm startar om noden: knappen står på **Spara & starta om**, och noden kan inte nås i några sekunder efteråt. Extern avisering och Mesh-fyr är undantagen: deras knapp står på **Spara**. Extern avisering kan fortfarande starta om noden vid vissa ändringar, medan en ändring av Mesh-fyren träder i kraft utan omstart.

### MQTT-modul

Kopplar mesh-meddelanden till och från en MQTT-broker för internetanslutning. Så utökar du din mesh bortom LoRa-räckvidd eller kopplar den till system för hemautomation.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Adress | MQTT-brokerns adress | `mqtt.meshtastic.org` |
| Kryptering aktiverad | Publicerade paket är fortfarande krypterade med kanalnyckeln | På |
| JSON-utdata aktiverad | Publicera och läs MQTT-meddelanden som JSON. Visas bara för en nod med firmware äldre än 2.8, som tog bort JSON-stödet, eller medan inställningen fortfarande är på | Av |
| Kartrapportering | Publicera position på den publika kartan — se kortet för kartrapportering nedan | Av |
| MQTT-klientproxy | Låt den anslutna appen bära nodens MQTT-trafik, i stället för att noden når brokern själv | Av |
| MQTT aktiverat | Slå på MQTT-bryggan | Av |
| MQTT-proxy i den här appen | Appens del av **MQTT-klientproxy**: om den här appen fungerar som den reläet. Den visar om reläet körs, och kan bara slås på när **MQTT aktiverat** och **MQTT-klientproxy** båda är på. Se [MQTT](mqtt) | — |
| Lösenord | Lösenord för autentisering | Den publika brokerns |
| Rotämne | Bas för MQTT-ämnesvägen | `msh` |
| TLS aktiverat | Använd en säker anslutning | Av |
| Användarnamn | Användarnamn för autentisering | Den publika brokerns |

När du slår på **Kartrapportering** visas ett samtyckeskort med rubriken *Samtycke till delning av okrypterad noddata
via MQTT*, med en omkopplare **Jag godkänner.** under sig. Resten av kortet finns inte på skärmen
förrän du godkänner:

| Inställning | Beskrivning |
|---------|-------------|
| Jag godkänner. | Uttryckligt samtycke att skicka din nods data, inklusive en ungefärlig position, okrypterad. Kartrapporteringen startar inte utan det |
| Kartpubliceringsintervall | Hur ofta rapportering sker. En rullgardinslista med fasta intervall från 1 timme till 72 timmar — kortare erbjuds inte |
| Precisionsreglage | Reglaget har ingen egen etikett. Det styr hur grovt din position publiceras, från 12 till 15; raden under visar *±* det resulterande avståndet, i dina egna enheter |

Se [MQTT](mqtt) för en detaljerad användarguide med kryptering, integritet och brokerinstallation.

### Seriell modul

Aktiverar seriell portkommunikation för externa enhetsanslutningar (GPS-moduler, sensorer eller egen hårdvara). När den är aktiverad kan nodens seriella port skicka och ta emot protobuf- eller textdata, så att externa mikrokontroller eller datorer kan samverka med mesh.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Baud | Portens hastighet, från **110 Baud** till **921600 Baud** | Standard |
| Eko | Skicka tillbaka paket du skickar över den seriella porten | Av |
| Läge | Vilket protokoll porten talar: **Standard**, **Enkel**, **Protobufs**, **Textmeddelande**, **NMEA-positioner** eller **CalTopo**, samt `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` och `LOGTEXT` under sina firmware-namn | Standard |
| Åsidosätt konsolens seriella port | Ta över den port som felsökningskonsolen normalt använder | Av |
| GPIO-stift för mottagen data (rxd) / sänd data (txd) | GPIO-stift för den seriella anslutningen | 0 |
| Seriell aktiverad | Slå på seriell kommunikation | Av |
| Timeout | Hur länge man väntar innan mottagen data behandlas som ett komplett paket. 0 använder 250 ms | 0 |

### Modul för extern avisering

Styr summer-, LED- eller vibrationsvarningar på din nods hårdvara. Användbart för enheter som behöver signalera fysiskt när ett meddelande kommer — särskilt bra för obevakade eller utomhusinstallationer.

Det finns två oberoende utlösare — ett inkommande **meddelande** och ett mottaget **klocktecken** — och var och en
kan styra LED, summer och vibrationsmotor var för sig, vilket ger sex omkopplare.
Firmware slår på modulen,
och väljer utgångarna, på hårdvara som har summer, vibrationsmotor eller aviserings-LED; annars är allt avstängt från start.

| Inställning | Beskrivning |
|---------|-------------|
| Aktiv | Om LED-stiftet är aktivt högt eller lågt. Visas när **Utgångsstift GPIO** är satt |
| Varna vid mottaget klocktecken / GPIO-summer varnar vid mottaget klocktecken / GPIO-vibrationsmotor varnar vid mottaget klocktecken | Vilka utgångar som aktiveras vid ett mottaget klocktecken |
| Varna vid mottaget meddelande / GPIO-summer varnar vid mottaget meddelande / Vibrationsvarning | Vilka utgångar som aktiveras vid ett inkommande meddelande |
| Extern avisering aktiverad | Huvudomkopplare för modulen |
| GPIO-utgångens varaktighet | Hur länge en enskild varning varar |
| Påminnelsetimeout | Upprepa varningen under så lång tid tills den bekräftas. **Ej satt** stänger av upprepningen |
| Utgångsstift GPIO | Stiftet som LED:n är kopplad till |
| Utgångsstift summer GPIO | Stiftet som summern är kopplad till |
| Utgångsstift vibration GPIO | Stiftet som vibrationsmotorn är kopplad till |
| Ringsignal | Tonen som spelas på en PWM-summer, i RTTTL. Kan importeras från en fil |
| Använd I2S som summer | Skicka varningen genom en I2S-ljudutgång i stället |
| Använd PWM-summer | Driv summern med PWM, som tillåter toner i stället för en enda tonhöjd. Visas när **Utgångsstift summer GPIO** är satt |

### Modul för Store & Forward

Buffrar meddelanden för noder som tillfälligt varit offline, och spelar sedan upp dem när noderna ansluter igen. Oumbärligt för meshnät där noder regelbundet går in och ut ur räckvidd — säkerställer att meddelanden inte går förlorade vid korta avbrott. En server behöver en ESP32 med PSRAM eller en Linux-nod med `meshtasticd`. En nod i rollen Router eller Router Late fungerar som server även när serverinställningen är av.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Max antal i historikåterhämtning | Flest lagrade meddelanden som returneras per förfrågan. 0 använder 25 | 0 |
| Historikåterhämtningsfönster | Hur långt tillbaka, i minuter, lagrade meddelanden returneras. 0 använder 240 | 0 |
| Antal poster | Flest meddelanden att lagra. 0 använder tre fjärdedelar av det lediga PSRAM-minnet | 0 |
| Skicka hjärtslag | Annonsera med jämna mellanrum att den här noden är en store-and-forward-server | Av |
| Server | Fungera som store-and-forward-server för meshnätet | Av |
| Store and Forward aktiverat | Slå på store and forward | Av |

### Modul för räckviddstest

Automatiskt verktyg för att utvärdera länkkvaliteten mellan noder. När den är aktiverad sänder noden testmeddelanden med stegvis ökande räknare med jämna mellanrum. En mottagande nod loggar dessa meddelanden, så att du kan gå eller köra bort och senare analysera på vilket avstånd meddelanden slutade komma fram.

Räckviddstestet fungerar bara på en säkrad primärkanal.
Så länge din primärkanal fortfarande använder den standardkanalnyckel,
är intervall- och CSV-reglagen avstängda — du kan ändå stänga av en redan aktiverad modul —
och vid sparande stängs modulen av med kraft om kanalen har återgått till publik.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Räckviddstest aktiverat | Slå på räckviddstestet | Av |
| Spara | Logga mottagen testdata som en CSV-fil på nodens eget filsystem. Endast ESP32-noder | Av |
| Sändarintervall | Tid mellan testsändningarna, valt från en rullgardinslista med fasta intervall. **Ej satt** slutar sända | Ej satt |

### Modul för telemetri

Styr vilken telemetri din nod delar med meshnätet. Telemetri omfattar enhetens hälsa (batteri, drifttid) och data från miljösensorer (temperatur, luftfuktighet, tryck).

Var och en av de fyra mätvärdesgrupperna har sin egen omkopplare för aktivering och sitt eget intervall, så att du kan
rapportera batterihälsa ofta och sensorer sällan. Intervallen går från 30 minuter till 72 timmar.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Mätvärden för luftkvalitet aktiverade | Rapportera data från partikel- och CO₂-sensorer | Av |
| Mätvärden för luftkvalitet — intervall | Hur ofta de rapporteras | — |
| Sänd enhetens mätvärden | Skicka enhetens mätvärden till meshnätet. När den är av går de bara till anslutna klienter. Visas bara på firmware 2.7.13 och nyare | Av |
| Intervall för enhetens mätvärden | Hur ofta batteri, drifttid och kanalutnyttjande rapporteras | — |
| Visa Fahrenheit | Använd °F på enhetens display. Det gäller bara nodens skärm — appen följer telefonens språkinställning, se [Enheter & språkinställning](units-and-locale) | Av |
| Mätvärden för miljö aktiverade | Rapportera de anslutna miljösensorerna | Av |
| Mätvärden för miljö — intervall | Hur ofta de rapporteras | — |
| Effektmätning aktiverad | Rapportera spänning och ström per kanal | Av |
| Effektmätvärden — intervall | Hur ofta de rapporteras | — |
| Effektskärm | Visa även effektvärden på enhetens display | Av |
| Visa luftkvalitet på enhetens skärm | Visa även luftkvalitetsvärden på enhetens display. Visas för firmware 2.7.18 och nyare | Av |
| Visa miljö på enhetens skärm | Visa även miljövärden på enhetens display | Av |

Se [Telemetri & sensorer](telemetry-and-sensors) för stödda sensorer och konfigurationsrekommendationer.

### Modul för förinställda meddelanden

Förkonfigurerade meddelanden som nås från nodens fysiska knappar (för noder med vridkodare, knappsatser eller liknande inmatningshårdvara). Definiera en lista med snabbmeddelanden som kan skickas utan en ansluten telefon — idealiskt i fält.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Händelse för medurs vridning / Händelse för moturs vridning / Händelse vid tryck på kodaren | Vilken knapphändelse varje kodarhandling ger: **Ingen**, **Upp**, **Ned**, **Vänster**, **Höger**, **Välj**, **Tillbaka** eller **Avbryt** | Ingen |
| Meddelanden | Lista med meddelanden, ett per rad | Tom |
| Stift A / Stift B / Tryckstift | De tre stift som vridkodaren är kopplad till | 0 |
| Vridkodare | Använd en vridkodare som inmatningsenhet | Av |
| Skicka klocktecken | Skicka ett klocktecken tillsammans med meddelandet, så att ett mottagande nods modul för extern avisering kan ljuda | Av |
| Inmatning upp/ned/välj | Ett separat, enklare inmatningssätt med knapparna upp/ned/välj i stället för en kodare | Av |

Vissa kretskort med inbyggda kodare eller knappar levereras med inmatningsinställningarna ifyllda.
Två äldre fält, **Förinställt meddelande aktiverat** och **Tillåt inmatningskälla**, visas bara för en nod med firmware äldre än 2.7,
eller medan de fortfarande har ett värde.

### Ljudmodul

Codec2-ljudstöd för röstkommunikation med låg bandbredd över meshnätet. Det här är en **experimentell** funktion som kodar röst till mycket små datapaket med Codec2-kodeken. Den kräver specifik hårdvara, en I2S-mikrofon och högtalare, och röstkvaliteten är låg.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Bitrate | Codec2-bitrate, från **450 bps** till **3200 bps**. Lägre hastigheter använder mindre bandbredd och ger sämre ljud | Standard |
| Codec2 aktiverat | Slå på ljudmodulen | Av |
| I2S-klockstift | GPIO-stift för I2S-bitklockan | 0 |
| I2S-dataingångsstift | GPIO-stift för I2S-data in | 0 |
| I2S-datautgångsstift | GPIO-stift för I2S-data ut | 0 |
| I2S-ordvalsstift | GPIO-stift för I2S-ordval | 0 |
| PTT-stift | GPIO-stift för tryck-för-att-prata-knappen. 0 använder GPIO 39 | 0 |

### Modul för fjärrhårdvara

GPIO-styrning över meshnätet. Låter en fjärrnod läsa eller skriva GPIO-stift på en annan nod — användbart för att aktivera reläer, läsa brytare eller styra extern hårdvara på avstånd.

> ⚠️ **Varning:** Om du slår på **Tillåt odefinierad stiftåtkomst** får fjärrnoder åtkomst till alla GPIO-stift, vilket kan störa nodens egen hårdvara. Slå bara på det på dedicerade GPIO-noder.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Tillåt odefinierad stiftåtkomst | Tillåt åtkomst till vilket GPIO-stift som helst (säkerhetsrisk) | Av |
| Tillgängliga stift | Upp till 4 GPIO-stift som noden exponerar för läsning/skrivning på distans | Inga |
| Fjärrhårdvara aktiverad | Slå på fjärråtkomst till GPIO | Av |

### Modul för grannInfo

Sänder information om direkt hörda grannar, vilket möjliggör kartläggning av meshens topologi. Varje aktiverad nod delar med jämna mellanrum en lista över de andra noder den kan höra och deras signalkvalitet.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Grannsändning aktiverad | Slå på sändning av grannar | Av |
| Sänd över LoRa | Sänd även grannInfo över LoRa, inte bara över MQTT och den anslutna appen. Ej tillgänglig på en kanal som använder standardnyckeln och standardnamnet | Av |
| Uppdateringsintervall | Hur ofta grannlistan sänds, i sekunder. Minst 4 timmar | 0 (firmware-standard) |

Se [Lokal mesh-upptäckt](discovery) för hur du använder grannedata för att utforska meshens topologi.

### Modul för omgivningsbelysning

Styr inbyggda NeoPixel- eller andra adresserbara RGB-lysdioder på stödd hårdvara. Kan användas som visuella statusindikatorer, aviseringsljus eller dekorativa effekter.

Välj färg med färgrutans rad **Förinställda färger** eller reglagen **Röd**, **Grön** och **Blå**.
**Avancerat** öppnar sifferfält för samma tre värden.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Ström | Lysdiodens drivström, 0 till 31 | 10 |
| LED-läge | Slå lysdioden på eller av | Av |
| Röd / Grön / Blå | Enskilda färgkanalers värden, 0 till 255 | Härledd från nodnumret |

### Modul för detektionssensor

Gör din nod till ett larmsystem för rörelse- eller dörrsensor. När ett GPIO-stift upptäcker en tillståndsändring (rörelse upptäckt, dörr öppnad) sänder noden ett larmmeddelande över meshnätet.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Detektionssensor aktiverad | Slå på detektionssensorn. Den måste också vara på för noder som tar emot dess larm eller ritar dess logg | Av |
| GPIO-stift att övervaka | GPIO-stift kopplat till sensorn. 0 stänger av modulen | 0 |
| Minsta tid mellan detektionssändningar | Minsta tid mellan larmsändningar | 0, som firmware tolkar som 1 timme (12 timmar för Router-roller) |
| Namn | Eget namn för den här sensorn, används i dess meddelanden | Tomt |
| Skicka klocktecken | Inkludera ett klocktecken i larmen | Av |
| Intervall för tillståndssändning | Hur ofta sensorns tillstånd skickas, oavsett om något upptäcktes. **Ej satt** skickar bara vid upptäckt | Ej satt |
| Utlösartyp | Hur stiftets tillstånd översätts till en detektionshändelse: **Hög**, **Låg**, **Stigande flank**, **Fallande flank**, **Båda flankerna hög** eller **Båda flankerna låg** | Hög |
| Använd intern pull-up | Aktivera stiftets interna pull-up-motstånd | Av |

### Modul för Paxcounter

Personräknare som använder Wi-Fi- och BLE-probförfrågningar. Räknar närliggande enheter genom att passivt lyssna på de probförfrågningar som telefoner och datorer skickar när de söker efter nätverk. Finns bara på ESP32-enheter. Räkningarna är ungefärliga, eftersom en person kan bära flera enheter, så modulen passar för att uppskatta fotgängartrafik vid vandringsleder eller evenemangsplatser.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| BLE-tröskel (dBm) | Samma gräns för BLE-annonser | 0, som firmware tolkar som −80 dBm |
| PAX-räknare aktiverad | Slå på personräkning. Wi-Fi och Bluetooth måste båda vara av på noden för att den ska fungera | Av |
| Uppdateringsintervall | Hur ofta räkningarna rapporteras | — |
| WiFi-tröskel (dBm) | Ignorera Wi-Fi-probförfrågningar som är svagare än detta, så att avlägsna enheter inte räknas | 0, som firmware tolkar som −80 dBm |

### Modul för statusmeddelande

Statusmeddelandet har ingen modulskärm. Det redigeras tillsammans med resten av nodens identitet, under
[Inställningar — Radio & användare](settings-radio-user#användarprofil).

### Modul för Mesh-fyr

Sänder en inbjudan till ditt meshnät och tar emot inbjudningar från andra. Posten visas
bara på noder som kör firmware 2.8.0 eller nyare. Se [Lokal mesh-upptäckt](discovery) för
hela genomgången.

### Modul för TAK

Integrering med Team Awareness Kit för samverkan med ATAK och WinTAK. Posten heter
**TAK (ATAK)**. Två saker måste stämma innan den visas i modullistan: noden kör firmware 2.8.0 eller nyare,
och dess **Enhetsroll** under **Inställningar → Enhetskonfiguration → Enhet** är
satt till **TAK** eller **TAK-spårare**. Se [TAK-integrering](tak) för detaljerad konfiguration och användning.

## Administration

### Fjärradministration

Fjärradministration ändrar en annan nods inställningar över meshnätet. Målnoden måste lista din nods publika nyckel som en av sina poster under **Administratörsnyckel**, som sätts på dess skärm **Inställningar → Säkerhet**.

1. Tryck på målnoden i nodlistan för att öppna dess detaljskärm.
2. Tryck under kortet **Administration** på **Fjärradministration**. Appen upprättar först en session med noden och visar *Upprättar fjärrsession…*, och öppnar sedan dess **Inställningar**.
3. Ändra konfigurationen.
4. Tryck på **Spara** eller **Spara & starta om**. Ändringarna skickas över meshnätet.

### Enhetsåtgärder

**Settings → Administration** innehåller engångsåtgärder, var och en bakom en bekräftelsedialog som anger vilken nod den når:

| Åtgärd | Vad den gör |
|---|---|
| Ställ in tid | Skickar telefonens klocka till noden |
| Starta om | Startar om noden |
| Starta om i DFU-läge | Startar om en nRF52-nod i dess bootloader, där den stannar utanför meshnätet tills ny firmware flashas eller den återställs. Med bootloader 2.6.0 och senare startar den den installerade firmware efter 6 minuter utan uppdateringsaktivitet. Visas bara för nRF52-noder |
| Stäng av | Stänger av noden |
| Fabriksåterställning | Återställer alla inställningar till fabriksstandard |
| Återställ noddatabasen | Rensar noddatabasen. Dialogen har en omkopplare **Behåll favoriter?** |

> ⚠️ **Varning:** Fabriksåterställning raderar alla inställningar, kanaler och nycklar, och kan inte ångras. Innan du återställer, använd **Exportera konfiguration** för att spara nodens inställningar och **Säkerhetskopiera nycklar** på skärmen Säkerhet för att spara dess nycklar, så att du kan lägga tillbaka båda efteråt.

### Säkerhetskopiering & återställning

**Inställningar → Säkerhetskopiering & återställning** skriver hela konfigurationen för den anslutna noden till en fil med
**Exportera konfiguration**, och läser in en sparad fil igen med **Importera konfiguration**.
Trafikhanteringsinställningar exporteras men tillämpas inte vid import. Exportera före en
fabriksåterställning, eller för att kopiera en nods inställningar till en annan.
Avsnittet visas bara för din egen nod, inte över fjärradministration.

Samma avsnitt säkerhetskopierar appens egna data för en nod: dess meddelanden och noder så som de lagras i
appen, inte nodens inställningar.

- **Säkerhetskopiera appdata** sparar dessa data till en fil med namn efter noden och datumet. Den innehåller även vandringar med foton, sparade resultat från planeraren, enhetshistoriken, sparade utbredningsområden, importerade kartlager samt assistentens konversationer och minne. Återställning lägger till dem och tar inte bort de andra (listan med planeringsresultat och historiken för samma enhet hämtas från säkerhetskopian). Nedladdade kartor, terräng, byggnader och modeller ingår inte.
- **Återställ appdata** ersätter appens meddelanden och noder för den noden med en säkerhetskopia, efter en
  bekräftelse. Den godtar en oskadad säkerhetskopia från den här versionen av appen eller en äldre, men inte
  från en version med en nyare databas.
  Återställningen träder i kraft när du startar om appen och ansluter till noden igen.

Båda kopplar först från noden, efter att ha frågat, och agerar på data för den nod som var ansluten.
Utan ansluten nod agerar de på den senast anslutna noden. De förblir inaktiverade, med raden
*Anslut till en radio först. Det finns inga appdata att säkerhetskopiera eller återställa än.*, tills appen
har lagrat data för någon nod.

### Avancerat

**Inställningar → Avancerat** samlar verktygen som läser eller skriver om lokalt tillstånd, och
visas likaså bara för din egen nod: **Firmware-uppdatering** på OTA-kapabel hårdvara,
**Rensa noddatabas**, **TAK-server**, **Lokal mesh-upptäckt** och **Felsökningspanelen**.

#### Rensa noddatabas

Rensar noder från din noddatabas — från appens kopia *och* från nodens egen, så det här är inte bara en städning i visningen.
De två filtren kombineras i stället för att verka var för sig;
skärmen formulerar det som *Urvalen är additiva*.

- **Rensa noder som senast sågs för mer än N dagar sedan** — används alltid. Reglaget går från 7 dagar till
  365 och startar på 30; med **Rensa bara okända noder** påslaget sjunker dess golv till 0.
- **Rensa bara okända noder** — begränsar samma rensning till noder som aldrig skickat sin användarinformation.
  Åldersgränsen gäller fortfarande ovanpå det.

Skärmen listar noderna som köat för borttagning när du flyttar filtren.
**Rensa nu** genomför rensningen,
efter ytterligare en bekräftelse, och den kan inte ångras. Favoritnoder, ignorerade noder och noder med en publik nyckel som hörts under de senaste sju dagarna
tas aldrig bort, oavsett filtren — därför kan kölistan vara kortare än du väntar dig.

#### Felsökningspanelen

Öppnar flikarna **Paket** och **Apploggar** för att visa, filtrera och exportera diagnostikutdata. Se [Felsökningsloggar](debug-logs) för hela genomgången.

### Appinställningar

Avsnittet **App** på skärmen **Inställningar** konfigurerar appen snarare än noden, och
visas bara när din egen nod är vald. Det innehåller, i ordning:

- **Tillåt analys och kraschrapportering.** — välj in eller ut för diagnostik. Endast Google Play-versionen.
- **Ange telefonens plats till meshnätet** — dela telefonens position när noden saknar GPS-fix.
  Det kräver exakt plats: om ungefärlig plats är tillåten frågar appen efter exakt när du slår på det.
  Medan telefonen ligger still vilar dess GPS: efter tre fix i rad i samma område, med den precision som din nod delar sin position med, slutar appen fråga efter plats tills telefonen rör sig, och noden fortsätter sända den senaste positionen. GPS:en förblir på när ingen kanal delar en position, med full precision, på rollen Hittat och förlorat, eller på en telefon utan rörelsesensor.
- **Kompakt kodning för kyrilliska** — hur likartade tecken i namn hanteras.
- **Språk**, **Tema** och **Enheter**. Förutom ljust, mörkt och dynamiskt har **Tema** två **svartvita** teman (ljust: vit bakgrund och mörk text, mörkt: svart bakgrund och ljus text). I dem är hela appens inre i nyanser av grått, inklusive signal, diagram, nodfärger och kartan. Dialoger och menyer kan fortfarande visa några färger.
  **Enheter** är metriska, imperiska eller följer systemet, och är posten som [Enheter & språkinställning](units-and-locale) hänvisar till.
- **Visa fullständiga tidsstämplar för meddelanden**.
- **Device DB cache limit**, som anger hur många radioers databaser som finns kvar på den här enheten. Över gränsen tas databasen för den minst nyligen använda radion bort, inklusive meddelanden.
- **Export rangetest packets**, **Export all packets** och **Export node database**. De två paketfilerna slutar med kolumnerna **link**, **connected** och **replay**: hur radion var ansluten, när den anslutningen startade och om radion hörde paketet innan appen anslöt. De är tomma på rader som loggats av en version före 2.8.7.
- **Nodlayout** — hur mycket detalj varje rad i nodlistan visar.
- **Wi-Fi-konfigurering för mPWRD-OS** — se [Anslutningar](connections).
- **Meddelandefilter** — döljer inkommande meddelanden som innehåller ord du anger. Utan några ord
  konfigurerade gör det ingenting.
- **Systemets AI** — visas bara där appfunktioner finns;
  se [Appfunktioner](app-functions).

Ett avsnitt **Behörigheter** ligger ovanför **App**,
så att en användare som hoppade över en behörighet under introduktionen kan komma tillbaka till den.
**Information** ligger under det, med **Visa introduktionen**, **Appaviseringar**, **Systeminställningar**, **Om**, appversionen och **Chirpy Hop**,
löpspelet. **Hjälp & dokumentation** avslutar skärmen.

### Om

**Inställningar → Om** visar appens egen identitet i stället för nodens, i tre avsnitt:

- **Vad är MT_SW?** — en kort beskrivning av projektet.
- **Appar** — öppnas med **Behöver du hårdvara?**, en roterande karusell med populära enheter som länkar till
  var man kan köpa en. Den listar också GitHub-förrådet, den körande appversionen och
  **Erkännanden** (se nästa avsnitt).
- **Projektinformation** — länkar till webbplatsen, till den här dokumentationen och till GNU GPL v3-licensen
  som appen släpps under.

Sidfoten anger upphovsrätten och att appen är fri programvara utan garanti,
som du får vidaredistribuera under samma licens.

### Erkännanden

Nås från **Om** och listar varje öppen källkodsbibliotek som appen levererar, med dess licens,
genererad vid bygget av AboutLibraries.

### Felsökning av fjärradministration

- **"Kunde inte nå noden — försök igen eller kom närmare."** Målet kan vara utom räckhåll eller offline, eller så listar det inte din nods publika nyckel som administratörsnyckel. Kontrollera posterna **Administratörsnyckel** på målnoden.
- **"Anslut till en radio för att administrera fjärrnoder."** Din egen nod är inte ansluten. Anslut den igen från skärmen [Anslutningar](connections).
- **Ändringar slår inte igenom** — vissa inställningar kräver en omstart för att gälla. Prova åtgärden Starta om efter att du sparat.

## Relaterade ämnen

- [Inställningar — Radio & användare](settings-radio-user) — kärninställningar för nod och användarprofil
- [Referens för modulkonfiguration](https://meshtastic.org/docs/configuration/module) — detaljerad modulinformation på meshtastic.org
- [FAQ](https://meshtastic.org/docs/faq/) — vanliga frågor på meshtastic.org
