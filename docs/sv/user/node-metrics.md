---
title: Nodmätvärden
parent: Användarguide
nav_order: 5
last_updated: 2026-12-26
description: Telemetriinstrumentpaneler för varje mesh-nod — enhetens hälsa, miljösensorer, luftkvalitet, signalkvalitet, ström, traceroute och positionshistorik.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Nodmätvärden

Nodens detaljskärm visar omfattande telemetri och mätvärden för varje nod i ditt mesh.

## Visa mätvärden

1. Gå till **Noder**.
2. Tryck på noden du vill granska.
3. Scrolla till avsnittet **Telemetri** och hitta kategorin du vill ha — **Signalkvalitet**, **Enhetsmätvärden**, **Miljömätvärden**, **Luftkvalitetsmätvärden**, **Strömmätvärden**, **Position** och resten.
4. Tryck på uppdateringsknappen på en rad för att be noden om ett nytt värde. Diagramknappen bredvid öppnar historiken för den kategorin och visas när noden har rapporterat den typen av telemetri.

![Nodens detaljskärm — lokal enhet](../../assets/screenshots/nodes_detail_local.png)

Raden **Position** expanderar och visar platsdata för noder som delar GPS:

![Positionens infällda innehåll](../../assets/screenshots/nodes_position.png)

> ℹ️ **Obs:** Mätvärden finns bara när de har rapporterats av fjärrnoden. Mätvärden uppdateras med de intervall som varje nods telemetriinställningar anger.

## Enhetsmätvärden

Grundläggande driftsinformation som rapporteras av varje nod:

| Mätvärde | Beskrivning |
|--------|-------------|
| Batterinivå | Aktuell batteriprocent |
| Spänning | Batteriets spänningsavläsning |
| ChUtil | Procent av den lokala luftetiden som används |
| AirUtil | Procent av den senaste timmen som noden sände |
| Drifttid | Tid sedan senaste omstart |

Enhetsmätvärden har inga kort på nodens detaljskärm. Använd diagramknappen på dess rad för att öppna skärmen Enhetsmätvärden, där batterinivå, spänning, ChUtil och AirUtil plottas över tid och varje avläsning — drifttiden inkluderad — listas med sin tidsstämpel under. Välj en tidsram överst på skärmen, och använd sparikonen i verktygsfältet för att exportera den synliga historiken som CSV.

Diagram, listor och exporter av telemetri omfattar de 10 000 senaste mätningarna som paketloggen har för en nod. Utöver det säger **All** det under tidsintervallen.

> 💡 **Tip:** Där en kategori visar kort — Environment, Air Quality och Power — tryck och håll ned ett kort för att kopiera dess värde till urklipp. På en diagramskärm nyp för att zooma tidsaxeln. Ett brott i en linje betyder att noden var tyst längre än vanligt, och en punkt är en mätning med brott på båda sidor.

## Miljömätvärden

Data från miljösensorer (kräver kompatibel maskinvara):

| Mätvärde | Sensorexempel |
|--------|-----------------|
| Temperatur | BME280, BME680, SHT31 |
| Luftfuktighet | BME280, BME680, SHT31 |
| Lufttryck | BME280, BMP280 |
| Gasmotstånd | BME680 |
| IAQ (luftkvalitet) | BME680 |

Miljömätvärden visas i diagram över tid, ett diagram per enhet, staplade: temperatur, luftfuktighet, tryck och varje annan mätning som noden rapporterar får var sitt diagram med enheten på Y-axeln. Luftfuktighet och markfuktighet går från 0 till 100 %. En enhet utan data får inget diagram. Gasmotstånd anges i kΩ och är avstängt från början medan noden rapporterar IAQ, som beräknas från det. Tryck på dess chip för att visa den.

Indexet **IAQ (inomhusluftkvalitet)** från BME680 är ett enda värde på 0–500+ som härleds från gasmotståndet, och visas mot en skala med sju band. Varje band har en färg och en etikett:

| IAQ | Etikett |
|-----|-------|
| 0–50 | Utmärkt |
| 51–100 | Bra |
| 101–150 | Lätt förorenad |
| 151–200 | Måttligt förorenad |
| 201–250 | Kraftigt förorenad |
| 251–350 | Mycket förorenad |
| 351 och uppåt | Extremt förorenad |

IAQ-diagrammet skuggar dessa band bakom linjen.

På en nods detaljskärm leder rutan **IAQ** miljöavläsningarna. Den visar värdet med sin bandetikett, till exempel **120 (Lätt förorenad)**, i bandets färg, med en gradientstapel som markerar var värdet ligger på skalan. Tryck på den för att öppna förklaringen.

![IAQ-förklaring som listar de sju banden med deras färger](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Tips:** Miljömätvärden kräver att en sensor är ansluten till fjärrnoden. Inte alla noder rapporterar miljödata. Se [Telemetri och sensorer](telemetry-and-sensors) för en fullständig lista över stödda sensorer.

## Luftkvalitetsmätvärden

Luftkvalitet är en särskild mätvy för noder utrustade med en sensor för partiklar, gasindex eller CO₂. Den är **skild från BME680-avläsningen IAQ** som listas under Miljömätvärden — IAQ är ett enda index härlett från gasmotstånd, medan luftkvalitetsvyn visar partikel-, VOC-, NOx- och CO₂-mätningarna.

Indexen kommer först, sedan CO₂, och sedan de råa partikelavläsningarna: AQI, VOC-index, NOx-index, CO₂, PM2,5, PM1,0, PM10.

| Mätvärde | Enhet | Beskrivning |
|--------|------|-------------|
| AQI | EPA-index | EPA:s **NowCast**-AQI beräknat från nodens senaste PM2,5-historik, med en färgkodad allvarlighetsetikett och en gradientstapel. Avläsningar medelvärdesbildas per klockslag, som EPA gör, och AQI visas medan 2 av de senaste 3 klocktimmarna har en avläsning. |
| VOC-index | 1–500 | Sensirion VOC-index (SGP40, SGP41, SEN5x): **Normal** upp till 100, **Måttlig** upp till 250, **Hög** upp till 400, **Mycket hög** över det, med en gradientstapel |
| NOx-index | 1–500 | Sensirion NOx-index (SGP41, SEN5x): **Normal** upp till 20, **Måttlig** upp till 150, **Hög** upp till 300, **Mycket hög** över det, med en gradientstapel |
| CO₂ | ppm | Koldioxidkoncentration |
| PM2,5 | µg/m³ | Partiklar upp till 2,5 mikrometer |
| PM1,0 | µg/m³ | Partiklar upp till 1,0 mikrometer |
| PM10 | µg/m³ | Partiklar upp till 10 mikrometer |
| CO₂-temperatur | °C / °F | Temperatur som rapporteras av CO₂-sensorn själv (t.ex. SCD4x) |
| CO₂-luftfuktighet | % | Relativ luftfuktighet som rapporteras av CO₂-sensorn |

CO₂-mätvärden är färgkodade efter allvarlighetsgrad så att du kan se luftkvaliteten med en blick. Mörkt läge använder ljusare nyanser av samma färger:

| Band | CO₂-intervall (ppm) | Färg |
|------|-----------------|-------|
| Bra | < 1000 | Grön |
| Instängt | < 2000 | Bärnsten |
| Dålig | < 5000 | Orange |
| Osäker | < 30000 | Röd |
| Utrym | ≥ 30000 | Mörkröd |

![Luftkvalitetsavläsningar med färgkodad CO₂-allvarlighetsgrad](../../assets/screenshots/node-metrics_air_quality.png)

Raden **Luftkvalitetsmätvärden** står alltid med på nodens detaljskärm; dess diagramknapp visas när noden har rapporterat luftkvalitetstelemetri. Från luftkvalitetsvyn kan du:

- Välja en **tidsram** för diagrammen. Partikelavläsningar delar en axel som skalas så att nollavläsningar förblir synliga, och CO₂ har en egen axel till höger så att den inte plattar ut dem.
- Filtrera med **metric chips** — bara mätvärden som har data visas. När loggen har ett AQI börjar diagrammet med indexen och CO₂, och partikelmätningarna hålls utanför diagrammet och utanför loggposterna som har ett AQI. När bara AQI, VOC, NOx eller CO₂ visas i diagrammet skuggar deras allvarlighetsband bakgrunden. En chip som du slår på eller av behålls så nästa gång du öppnar vyn; förklaringschipen i Environment-diagrammet fungerar på samma sätt.
- Trycka på rutan **AQI**, **VOC-index** eller **NOx-index** på nodens detaljskärm för att öppna dess förklaring.
- **Uppdatera / begär** den senaste luftkvalitetstelemetrin.
- **Exportera till CSV** för analys i ett kalkylblad.

Se [Telemetri och sensorer](telemetry-and-sensors) för stödd luftkvalitetsmaskinvara.

## Signalkvalitet

Information om radiosignalkvalitet:

| Mätvärde | Beskrivning |
|--------|-------------|
| SNR | Signal-brusförhållande (högre är bättre) |
| RSSI | Mottagen signalstyrka (närmare 0 är bättre) |
| Brusgolv | Lokalt bakgrundsbrus i dBm (mer negativt är tystare) |

### Referens för signalkvalitet

Signalkvaliteten bedöms utifrån **SNR i förhållande till den aktiva LoRa-modempresetts demoduleringsgolv**, inte utifrån fasta gränser — ett givet SNR betyder olika saker på olika presets (till exempel rankas −16 dB som Bra på Long Fast men Ingen på Short Fast). När både RSSI och ett brusgolvsvärde finns jämför appen även deras skillnad mot presetgränsen och använder den sämre bedömningen. Annars är RSSI bara visning. I tabellen är *gränsen* presetens SNR-gräns.

| Kvalitet | Kriterium |
|---------|----------|
| Bra | SNR över presetens gräns |
| Godtagbar | mindre än 5,5 dB under gränsen |
| Dålig | 5,5 dB till 7,5 dB under gränsen |
| Ingen | mer än 7,5 dB under gränsen |

Se [Förstå signalmätaren](signal-meter) för hela förklaringen.

Lokal statistik från din anslutna nod visas också i Signal Quality när den finns. Dessa loggar omfattar brusgolv, trafikräknare, reläräknare, antal noder online och drifttid. Brusgolvsdiagrammet använder en streckad referenslinje vid −85 dBm för att identifiera en belastad RF-miljö. Där SNR visas markerar märkta linjer var betygen Good, Fair och Bad börjar för din LoRa-preset.

- **Begär** — be den anslutna noden om en färsk telemetrirapport med lokal statistik
- **Rensa** — ta bort lokala statistikloggar för den noden
- **Spara** — exportera den synliga historiken för lokal statistik som CSV

## Strömmätvärden

Telemetri för strömhantering (kräver INA-sensor eller kompatibel maskinvara):

| Mätvärde | Beskrivning |
|--------|-------------|
| Spänning | Spänningsavläsning per kanal |
| Ström | Uttag per kanal, i milliampere |

Nodens detaljskärm visar ett kort för varje kanal som rapporterat data, upp till åtta, under det namn du gav kanalen eller **Kanal** *N*. En kanal som bara rapporterat spänning eller bara ström visar bara den avläsningen. Diagramknappen på raden **Strömmätvärden** öppnar diagramskärmen. Den listar en markering för varje kanal som rapporterat data, upp till åtta, och visar den du väljer. Använd etikettfältet under markeringarna för att ge en kanal ett eget namn, till exempel Sol eller Batteri. Appen räknar inte ut en effektsiffra från spänning och ström.

## Traceroute

Traceroute visar vägen ett meddelande tar genom meshet:

1. Tryck på uppdateringsknappen på raden **Traceroute** i avsnittet **Telemetri** på nodens detaljskärm. Du kan inte spåra din egen nod. Appen skickar högst en traceroute var 10:e sekund, till vilken nod som helst, och **Traceroute** i nodlistans meny för långt tryck delar den nedkylningen.
2. Appen skickar en traceroute-begäran till målnoden. Begäran visar **Väntar på svar** i historiken tills den avgörs.
3. Resultaten visar varje hopp med sitt SNR.

Ringen på traceroute-knappen visar hur många sekunder som återstår tills nästa begäran är tillåten, och nodlistans **Traceroute** visar **Traceroute om** *N* **s** under samma väntetid.

### Läsa traceroute-resultat

En traceroute är en rundresa, så varje sparat resultat har ett antal hopp i varje riktning, **Hopp framåt** och **Hopp tillbaka**, plus **Rundresetid** i sekunder. Ett resultat markerat **Direkt** nådde målet utan något relä emellan. Tryck på ett resultat för att läsa vägen mot målet och vägen tillbaka till dig, med SNR för varje hopp. Den vyn erbjuder **Visa på karta**, som ritar samma väg med rutten mot målet heldragen och rutten tillbaka till dig streckad, så länge start- och målnoden har delat en position.

Ett relä som inte registrerade sig själv i rutten visas som **Okänt hopp**, och ett relä din nod inte har någon post om visas med sitt nod-ID, till exempel `!a1b2c3d4`. Ett hopp vars nod senast hördes via MQTT markeras `(MQTT)`.

Historiken behåller också traceroutes som den här appen inte begärde:

- **Observerad** markerar ett svar från den här noden på en begäran som gjorts någon annanstans, till exempel en som startats från din nods egna skärm. Den har antal hopp men ingen rundresetid, och dess punkter i diagrammet är ihåliga ringar.
- **Spårad av** *nod* markerar en traceroute som den noden kört till din. Den visar den inkommande vägen med SNR för varje hopp, men ingen returväg, ingen rundresetid och ingen karta, och den syns inte i diagrammet.

Ett resultat markerat **Inget svar** betyder att målet inte svarade inom två minuter, eller att meshet rapporterade att begäran inte kunde levereras. Målet kan vara utom räckhåll, sova eller vara konfigurerat att inte svara. Vänta ut nedkylningen på 10 sekunder och försök igen; om det fortsätter att misslyckas, skicka först ett direktmeddelande för att bekräfta att noden alls är nåbar.

Ett resultat markerat **Begränsad frekvens** betyder att din nod vägrade begäran eftersom den skickar en traceroute var 10:e sekund. Vänta ut nedkylningen och försök igen.

## Positionslogg

Diagramknappen på raden **Position** öppnar nodens positionshistorik: dess spår på en karta, och en lista över varje positionsrapport med latitud, longitud, satelliter i sikte, höjd, hastighet, kurs och tidsstämpel. Från verktygsfältet kan du:

- **Exportera GPX** för att spara spåret som en GPX-fil. Rapporter utan GPS-fix utelämnas.
- Spara listan som CSV.
- **Rensa** det inspelade spåret, efter en bekräftelse. Det kan inte ångras.
- Be en fjärrnod om en färsk position.

## Grannhämtning

Visar vilka noder en given nod direkt kan höra, användbart för att förstå meshets topologi. Raden **Grannhämtning** visas när nodens grannlista har nått appen, eller medan modulen är på för din anslutna nod. Dess logg visar antalet grannar och medel-SNR för varje rapport, och listar varje rapport och varje begäran som inte fick något svar. Se [Lokal meshupptäckt](discovery#grannhämtning) för hur du slår på modulen.

## Värdmätvärden

Noder som kör MT_SW på en Linux-värd, till exempel en Raspberry Pi, rapporterar värdens egen hälsa — ledigt minne, ledigt diskutrymme, belastningsmedelvärden för en, fem och femton minuter, och hur länge värden har varit igång. En belastningsstapel är full vid en belastning på 1.00. Raden **Host Metrics** finns alltid med; dess diagramknapp visas när en nod har rapporterat dem.

## PAX-mätvärden

En nod som kör PAX-räknarmodulen rapporterar hur många Wi-Fi- och Bluetooth-enheter den såg i närheten, som en uppskattning av folkmängd, och visar de två antalen i diagram tillsammans med deras summa. Raden **PAX-mätvärden** står alltid med; dess diagramknapp visas när en nod har rapporterat dem. Antalen gäller enheter, inte personer.

## Relaterade ämnen

- [Noder](nodes) — nodlista, filtrering och sortering
- [Telemetri och sensorer](telemetry-and-sensors) — stödda sensorer och konfiguration
- [Signalmätaren](signal-meter) — hur signalkvalitet beräknas från SNR och RSSI
- [Lokal meshupptäckt](discovery) — traceroute-detaljer och grannhämtning
- [Enheter och språk](units-and-locale) — format för temperatur, avstånd och hastighet
