---
title: MQTT
parent: Användarguide
nav_order: 11
last_updated: 2026-12-26
description: Bygg en brygga från din mesh till internet – MQTT-mäklarinstallation, krypteringslager och kartrapportering.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT bygger en brygga från ditt meshnätverk till internet, vilket möjliggör kommunikation bortom radioräckvidden.

## Översikt

MQTT-modulen kopplar din nod till en MQTT-mäklare, vilket gör det möjligt att:
- Nå meddelanden till noder på olika fysiska meshnät via internet
- Integrera med hemautomation och övervakningssystem
- Publicera nodpositioner på den publika meshkartan
- Bygga egna dataflöden för loggning och larm

## Så fungerar det

```text
[Din nod] → Radio → [Gateway-nod med Wi-Fi] → MQTT-mäklare → [Fjärr-gateway] → Radio → [Fjärrnod]
```

En gateway-nod med internetanslutning (Wi-Fi eller Ethernet) publicerar meshmeddelanden till ett MQTT-ämne. Fjärrgatewayer som prenumererar på samma ämne för in de meddelandena i sitt lokala mesh.

## Konfiguration

### Aktivera MQTT

1. Gå till **Inställningar → Modulkonfiguration → MQTT**.
2. Slå på **MQTT aktiverat**.
3. Konfigurera anslutningen till mäklaren:

| Inställning | Beskrivning | Standard |
|-------------|-------------|----------|
| **Adress** | MQTT-mäklarens värdnamn. Tomt betyder den publika mäklaren | mqtt.meshtastic.org |
| **Användarnamn** | Autentisering mot mäklaren | meshdev |
| **Lösenord** | Autentisering mot mäklaren | large4cats |
| **Kryptering aktiverad** | Publicerade paket är fortfarande krypterade med kanalnyckeln | Aktiverad |
| **JSON-utdata aktiverad** | Visas endast för en nod med firmware äldre än 2.8, eller medan inställningen fortfarande är på. Se [Meddelandeformat](#meddelandeformat) | Inaktiverad |
| **TLS aktiverat** | Säker anslutning till mäklaren | Inaktiverad |
| **Rotämne** | Basämne för meddelanden. Bokstäver i alla skriftsystem godtas. Ett tomt fält använder firmwarens standard | `msh`, som noden skriver om till `msh/<REGION>` när du anger en region medan den använder den publika mäklaren |
| **MQTT-klientproxy** | Vidarebefordra MQTT via den anslutna appen | Inaktiverad |
| **Kartrapportering** | Rapportera position till den publika kartan | Inaktiverad |

En rot som noden skulle avvisa gör fältet rött och blockerar **Spara**: mellanslag eller kontrolltecken, `+` eller `#`, ett avslutande snedstreck, två snedstreck i rad, eller ett sista segment `2`. Fältet tar högst 31 byte (æ, ø och å räknas som två) och ignorerar skrivning utöver det.

### Anslutningsstatus och testa anslutningen

Överst på MQTT-inställningsskärmen visas statusen för reläet som den här appen kör:
**Ansluten**, **Ansluter…**, **Ansluter om…**, **Frånkopplad** eller **Inaktiv**. Den visar **Inaktiv** när appen inte vidarebefordrar, vilket inkluderar det normala fallet att en nod når mäklaren via sin egen Wi-Fi- eller Ethernet-anslutning. Nodens egen anslutning till mäklaren rapporteras inte här.

När mäklaren accepterar anslutningen men vägrar en prenumeration anger statusen de nekade ämnena och mäklarens skäl: *Ansluten, men mäklaren nekade alla ämnen* när inget beviljades, eller *Ansluten, men mäklaren nekade* följt av ämnena när bara vissa gjorde det. Mäklarens åtkomstlista är den vanliga orsaken.

**Testa anslutningen** kontrollerar mäklaren innan du sparar inställningarna i noden, och skiljer mellan felfallen: värdnamnet löses inte upp, TCP-anslutningen nekas, TLS misslyckas, försöket får timeout, eller mäklaren avvisar dina uppgifter med ett skäl.

På skrivbordet fungerar en mäklare vars certifikat kommer från en privat certifikatutfärdare när operativsystemet litar på den utfärdaren. Starta om appen efter att du lagt till utfärdaren.

I webbappen når webbläsaren en mäklare endast via WebSocket. Med en bar mäklaradress, även `mqtt.meshtastic.org`, stannar **Testa anslutningen** och **Hitta ämnen nära dig** med texten "En webbläsare når MQTT endast via WebSocket. Ange mäklaradressen som dess wss://-URL.", och det gör även statusen när **MQTT-klientproxy** har appen som relä; utan det står statusen kvar på **Inaktiv**. Detta gäller endast vad appen själv ansluter till; en nod som når mäklaren via sin egen Wi-Fi påverkas inte.

### Hitta ämnen nära dig

Regionsämnet (`msh/US`) bär varje gateway i regionen. **Hitta ämnen nära dig**, under fältet för rotämnet, lyssnar på mäklaren i en minut och listar de smalare rötterna som används runt dig, med antalet noder som hörts på varje.

- **Nära dig** listar regionen, sedan landet när mäklaren visar att det används (`msh/EU_868/DE`), sedan din delstat eller provins och stad, namngivna utifrån nodens position eller, om den saknas, platsen för telefonen eller datorn du använder. Platsnamn kommer från den enhetens geokodare där den finns (Android), som kan slå upp dem online; platsen själv når aldrig mäklaren. Gemenskapsrötter vars namn inte säger var de ligger (`msh/US/DMV`) följer med när de betjänar ditt område, från en katalog som appen uppdaterar från Meshtastic API:t.
- **Aktiva ämnen** listar alla andra rötter som hörts. Rötter under din delstat eller stad kommer först, sedan rötter i grannstater, sedan resten.
- **Eget ämne** tar vilken rot som helst som noden accepterar: upp till 31 byte (bokstäver som æ, ø och å tar två), inget avslutande snedstreck, inget `+` eller `#`. Förslagen behåller din plats egna bokstäver, så en rot som `msh/EU_868/NO/Østlandet` erbjuds och sparas som den skrivs.

Sökaren prenumererar bara och publicerar ingenting. Att välja ett ämne fyller i fältet för rotämnet, och inget når noden förrän du sparar. Den kräver att LoRa-regionen är inställd. Utan plats, eller på skrivbordet, listar den ändå regionen och alla rötter den hör.

### MQTT-proxy i den här appen

Om din nod inte har någon egen internetanslutning kan den använda appen som sin MQTT-gateway. Slå på **MQTT aktiverat** och **MQTT-klientproxy** i modulkonfigurationen. Appen vidarebefordrar då MQTT-trafik mellan noden och mäklaren över din telefons eller datorns internetanslutning.

Omkopplaren **MQTT-proxy i den här appen** överst på MQTT-inställningsskärmen visar om reläet körs och låter dig stänga av det (eller starta om det) direkt, utan att redigera och spara om nodens MQTT-konfiguration. Ett rotämne som innehåller `+` eller `#` stoppar reläet med **MQTT stoppat: rotämnet innehåller + eller #. Ta bort det i MQTT-inställningarna.** Ta bort tecknet, spara MQTT-inställningarna och slå på reläet igen när noden har anslutit igen.

På Android håller appen telefonen vaken medan reläet är anslutet till brokern, så att meddelanden fortsätter att överföras med skärmen av. Detta använder mer batteri. Stäng av reglaget när du inte behöver reläet.

### Standardmäklare för allmänt bruk

Gemenskapen underhåller en publik mäklare på `mqtt.meshtastic.org`. Den är avsedd för allmänt bruk och testning.

När den här appen vidarebefordrar MQTT för noden använder anslutningar till den mäklaren alltid TLS på port 8883, även om **TLS aktiverat** är av. Den uppgraderingen är appens egen, och omkopplaren säger det. En nod som når mäklaren via sin egen Wi-Fi eller Ethernet tvingar ingenting: den använder **TLS aktiverat** som den är lagrad, så slå på den själv, annars ansluter noden okrypterat på port 1883. För alla andra mäklare avgör omkopplaren i båda fallen. En port som skrivs i adressen, som i `broker.example.com:8884`, behålls; utan en använder TLS port 8883 och vanliga anslutningar 1883.

> 🔒 **Integritet:** Meddelanden på den publika mäklaren kan läsas av alla som prenumererar. Använd alltid kanalkryptering för privat kommunikation.

### Privat mäklare

För bättre integritet och kontroll kan du köra din egen MQTT-mäklare:
- Mosquitto (lättvikt, öppen källkod)
- HiveMQ
- EMQX

Konfigurera din nod så att den pekar på din privata mäklare med lämpliga uppgifter.

## Kartrapportering

När **Kartrapportering** är på publicerar din nod regelbundet en kartrapport till mäklaren. Rapporten skickas okrypterad, oavsett vilka nycklar dina kanaler använder, och innehåller ditt nod-ID, långt och kort namn, ungefärlig plats, maskinvarumodell, roll, firmwareversion, LoRa-region, modempreset och namnet på den primära kanalen.

När du slår på den öppnas ett samtyckeskort. Slå på **Jag godkänner.** och välj ett **Intervall för kartpublicering** på en timme eller mer – skärmen sparar inte förrän du gör det. Ett reglage, utan egen etikett, sätter positionsprecisionen från 12 till 15, och appen visar den resulterande noggrannheten som ett ± avstånd, så att du kan publicera en ungefärlig plats i stället för en exakt.

Rapporterna visas på [meshmap.net](https://meshmap.net) och liknande gemenskapskarttjänster.

> 🔒 **Integritet:** En kartrapport kan läsas av alla som prenumererar på mäklaren. Låt **Kartrapportering** vara av om du inte vill att din ungefärliga plats publiceras.

## Uplink kontra downlink

| Riktning | Beskrivning |
|----------|-------------|
| **Uplink** | Meddelanden från mesh → MQTT-mäklare |
| **Downlink** | Meddelanden från MQTT-mäklare → mesh |

Uplink och downlink är inställningar per kanal, inte inställningar för MQTT-modulen. Öppna **Inställningar → Kanaler**, tryck på kanalen och använd **MQTT-uplink aktiverad** och **MQTT-downlink aktiverad**. Varje kanal du vill bygga ut behöver uplink på, och varje kanal som du vill att MQTT-trafik ska injiceras i behöver downlink på.

## Meddelandeformat

Gateways publicerar paket som binära mesh-protobufs på ämnet `/2/e/`, vilket är vad nod-till-nod-meshbryggning använder.

Firmware 2.7 och äldre kan också publicera läsbar JSON på ämnet `/2/json/` för konsumenter utanför meshen, till exempel instrumentpaneler och hemautomation, när `json_enabled` är på. Firmware 2.8 tog bort JSON-stödet och ignorerar fältet. Appen visar **JSON-utdata aktiverad** endast för en nod med äldre firmware, eller medan inställningen fortfarande är på, och medan den är på prenumererar appens egen MQTT-proxy även på ämnet `/2/json/` och avkodar dessa nyttolaster.

## Kryptering och integritet

Så här fungerar den skiktade krypteringsmodellen:

1. **Kanalkryptering** sker på meshen *före* MQTT. Om din kanal har en PSK är MQTT-nyttolasten redan krypterad – mäklaren och alla prenumeranter ser bara chiffertexten.
2. **Kryptering aktiverad** (modulinställningen) avgör vilken kopia av paketet gatewayen publicerar – det är inget extra lager. Lämna den på och mäklaren får paketet fortfarande krypterat med din kanalnyckel. Stäng av den och gatewayen publicerar det dekrypterade paketet, så alla som prenumererar på ämnet läser dina meddelanden i klartext. Stäng bara av den om du äger mäklaren och vill ha oskyddade nyttolaster för en instrumentpanel.
3. **TLS** krypterar TCP-anslutningen till mäklaren själv och förhindrar avlyssning på nätverksnivå.

> 🔒 **Säkerhet:** Den publika standardkanalen har en välkänd nyckel. Meddelanden på standardkanalen som skickas via MQTT är i praktiken **okrypterade** – vem som helst kan avkoda dem. Använd alltid en egen PSK för privat kommunikation.

## Bästa praxis

- Använd kanalkryptering (PSK) på kanaler som bygger broar till MQTT
- Aktivera inte MQTT på en nod utan egen internetanslutning om inte **MQTT-klientproxy** är på (noden köar meddelanden den inte kan skicka och slösar minne)
- Använd en privat mäklare för känsliga installationer
- Var medveten om sändningstiden när du nedlänkar meddelanden från upptagna MQTT-ämnen – varje nedlänkat meddelande förbrukar radiotid på ditt lokala mesh
- Överväg att endast aktivera uplink om du bara vill övervaka ditt mesh på distans utan att injicera meddelanden tillbaka

## Felsökning

### MQTT ansluter inte

- **Kontrollera Wi-Fi** – gateway-noden måste ha en aktiv internetanslutning (Wi-Fi eller Ethernet). MQTT fungerar inte över själva LoRa-radiolänken.
- **Kontrollera uppgifterna** – med felaktiga uppgifter misslyckas de flesta mäklare tyst – kontrollera efter mellanslag i slutet.
- **Brandvägg** – port 1883 (MQTT) eller 8883 (MQTT över TLS) måste vara nåbara. Vissa nätverk tillåter endast webbtrafik (portarna 80 och 443).
- **DNS-uppslagning** – om du använder ett eget mäklarvärdnamn, kontrollera att noden kan slå upp det. Prova mäklarens IP-adress direkt.

### Meddelanden bryggas inte

- **Kontrollera uplink/downlink-inställningarna** – om endast uplink är på flödar meddelanden från mesh till MQTT men inte tillbaka. Slå på downlink på den mottagande gatewayen.
- **Kanalen stämmer inte** – båda gatewayerna måste dela samma kanal med samma PSK. Ett avvikande värde betyder att meddelanden krypteras med olika nycklar och blir till skräp.
- **Ämnet stämmer inte** – båda gatewayerna måste använda exakt samma rotämne. På den publika mäklaren skriver en inställd region om ett standardrotämne till `msh/<REGION>` (till exempel `msh/US`), så gatewayer i olika regioner möts inte förrän du ger båda samma explicita rot. Firmware 2.8.0 och äldre skriver också om en rot som börjar med `msh` på en privat mäklare.
- **Ignorera MQTT är på** – i en region med en gräns för duty cycle slår noden på **Ignorera MQTT** (LoRa-konfiguration, **Avancerat**) när du anger regionen, och släpper sedan varje paket som nått den via MQTT. Stäng av det på de mottagande noderna, inte bara på gatewayen.
- **OK till MQTT är av** – på en publik mäklare vidarebefordrar en gateway andra nodernas paket upp till MQTT endast när den avsändande noden har **OK till MQTT** (LoRa-konfiguration, **Avancerat**) på. Dina egna meddelanden bryggas i båda fallen; dina grannars gör det inte förrän de väljer det.

## Relaterade ämnen

- [Inställningar – Moduler och admin](settings-module-admin) – referens för MQTT-modulkonfigurationen
- [Meddelanden och kanaler](messages-and-channels) – kanalkryptering och PSK-konfiguration
- [MQTT-integrationsguide](https://meshtastic.org/docs/software/integrations/mqtt) – detaljerad MQTT-dokumentation på meshtastic.org
