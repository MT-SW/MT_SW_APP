---
title: Seaded — Moodulid ja admin
parent: Kasutusjuhend
nav_order: 8
last_updated: 2026-11-20
description: Configure optional feature modules (MQTT, telemetry, canned messages, TAK, and more) and perform device administration.
aliases:
  - modules
  - module-config
  - administration
---

# Seaded — Moodulid ja admin

Seadista valikulisi funktsioonimooduleid ja tee seadme administreerimist. Moodulid laiendavad MT_SW-d spetsiaalsete võimalustega — igaüht saab eraldi sisse või välja lülitada.

Luba ainult moodulid, mida kasutad. Kasutamata moodulite väljalülitamine vähendab õhuaega, säästab akut ja lihtsustab seadistust. Moodul, mida ootad, võib puududa kolmel põhjusel: sinu sõlme roll ei luba seda, sinu püsivara on vanem kui väljaanne, mis selle lisas, või püsivara järk ei sisalda seda sellele riistvarale.

Mooduli seaded kasutavad kaardipõhist paigutust lülitite, rippmenüüde, tekstiväljade ja liugurite jaoks:

![Lüliti seade sisselülitatud asendis](../../assets/screenshots/settings_switch.png)

![Rippmenüü seade, laiendatud valikute loendiga](../../assets/screenshots/settings_dropdown.png)

![Tekstivälja seade sisestatud väärtusega](../../assets/screenshots/settings_text_field.png)

![Mooduli seadete kaart pealkirja ja rühmitatud juhtelementidega](../../assets/screenshots/settings_titled_card.png)

## Mooduli seadistus

Iga moodul asub jaotises **Seaded → Mooduli seadistus**.

Mooduli ekraani salvestamine taaskäivitab sõlme: nupp ütleb **Salvesta ja taaskäivita** ja sõlm ei ole mõneks sekundiks pärast seda kättesaadav. Välised teavitused ja Mesh Beacon on erandid: nende nupu tekst on **Salvesta**. Välised teavitused võivad mõne muudatuse korral siiski sõlme taaskäivitada, Mesh Beaconi muudatus aga rakendub ilma taaskäivituseta.

### MQTT moodul

Ühendab kärgvõrgu sõnumid MQTT-vahendajaga ja vastupidi, et saavutada internetiühendus. Nii laiendad oma kärgvõrku LoRa ulatusest kaugemale või ühendad selle koduautomaatika süsteemidega.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Aadress | MQTT-vahendaja aadress | `mqtt.meshtastic.org` |
| Krüpteerimine lubatud | Avaldatavad paketid on endiselt krüpteeritud kanali võtmega | Sees |
| JSON-väljund lubatud | Avalda ja võta vastu MQTT-sõnumeid JSON-ina. Näidatakse ainult püsivaraga vanemale sõlmele kui 2.8, mis eemaldas JSON-toe, või kui seade on veel sees | Väljas |
| Kaardiaruanded | Avalda asukoht avalikule kaardile — vt järgnevat kaardiaruannete kaarti | Väljas |
| MQTT kliendi puhverserver | Lase ühendatud rakendusel kanda sõlme MQTT-liiklust, selle asemel et sõlm jõuaks vahendajani ise | Väljas |
| MQTT lubatud | Lülita MQTT sild sisse | Väljas |
| MQTT puhverserver selles rakenduses | Rakenduse poolne osa **MQTT kliendi puhverserverist**: kas see rakendus toimib sellise edastajana. Näitab, kas edastaja töötab, ja seda saab sisse lülitada ainult siis, kui **MQTT lubatud** ja **MQTT kliendi puhverserver** on mõlemad sees. Vt [MQTT](mqtt) | — |
| Parool | Autentimise parool | Avaliku vahendaja oma |
| Juurteema | MQTT teema põhitee | `msh` |
| TLS lubatud | Kasuta turvalist ühendust | Väljas |
| Kasutajanimi | Autentimise kasutajanimi | Avaliku vahendaja oma |

**Kaardiaruannete** sisselülitamine avab nõusoleku kaardi pealkirjaga *Nõusolek krüpteerimata sõlmeandmete jagamiseks MQTT kaudu*, mille all on lüliti **Nõustun.**. Kaardi ülejäänud osa ei ilmu ekraanile enne, kui nõustud:

| Seade | Kirjeldus |
|---------|-------------|
| Nõustun. | Selgesõnaline nõusolek sinu sõlme andmete edastamiseks, sealhulgas ligikaudse asukoha, krüpteerimata. Ilma selleta kaardiaruanded ei käivitu |
| Kaardi avaldamise intervall | Kui tihti aruandeid saata. Rippmenüü fikseeritud intervallidega 1 tunnist 72 tunnini — lühemaid ei pakuta |
| Täpsuse liugur | Liugurile ei ole oma silti. See seab, kui üldistatult sinu asukoht avaldatakse, vahemikus 12 kuni 15; rida all näitab *±* tulemuseks olevat vahemaad sinu enda ühikutes |

Vaata [MQTT](mqtt) üksikasjalikku kasutusjuhendit, sealhulgas krüpteerimist, privaatsust ja vahendaja seadistust.

### Jadamoodul

Lubab jadaporti suhtlust väliste seadmete integratsioonideks (GPS-moodulid, andurid või kohandatud riistvara). Kui see on sisse lülitatud, saab sõlme jadaport saata ja vastu võtta protobuf- või tekstiandmeid, mis võimaldab välistel mikrokontrolleritel või arvutitel kärgvõrguga suhelda.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Kiirus | Pordi kiirus, **110 Baud** kuni **921600 Baud** | Vaikimisi |
| Kaja | Saada sinu saadetud paketid tagasi üle jadaporti | Väljas |
| Režiim | Millist protokolli port kasutab: **Vaikimisi**, **Lihtne**, **Protobufid**, **Tekstisõnum**, **NMEA asukohad** või **CalTopo**, lisaks `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` ja `LOGTEXT` nende püsivaranimedega | Vaikimisi |
| Alista konsooli jadaport | Võta üle port, mida silumiskonsool tavaliselt kasutab | Väljas |
| Vastuvõtvate andmete (rxd) GPIO kontakt / Saadetavate andmete (txd) GPIO kontakt | GPIO kontaktid jadaühenduse jaoks | 0 |
| Jada lubatud | Lülita jadasuhtlus sisse | Väljas |
| Ajalõpp | Kui kaua oodata, enne kui vastuvõetud andmeid käsitletakse täieliku paketina. 0 kasutab 250 ms | 0 |

### Välise teavituse moodul

Juhib summerit, LED-i või vibratsiooni hoiatusi sinu sõlme riistvaral. Kasulik seadmetele, mis peavad füüsiliselt signaliseerima, kui sõnum saabub — eriti järelevalveta või välitingimustes paigaldatud seadmetele.

Kaks sõltumatut käivitajat — saabuv **sõnum** ja vastuvõetud **kella** märk — ning kumbki saab eraldi juhtida LED-i, summerit ja vibramootorit, mis annab kuus lülitit. Püsivara lülitab mooduli sisse ja valib väljundid riistvaral, millel on summer, vibramootor või teavitus-LED; mujal on kõik alguses väljas.

| Seade | Kirjeldus |
|---------|-------------|
| Aktiivne | Kas LED-i kontakt on aktiivne kõrgel või madalal. Näidatakse, kui **Väljundi kontakti GPIO** on määratud |
| Hoiata kella vastuvõtul / Hoiata GPIO summerit kella vastuvõtul / Hoiata GPIO vibramootorit kella vastuvõtul | Millised väljundid käivituvad vastuvõetud kellamärgi peale |
| Hoiata sõnumi vastuvõtul / Hoiata GPIO summerit sõnumi vastuvõtul / Vibramootori hoiatus | Millised väljundid käivituvad saabuva sõnumi peale |
| Välised teavitused lubatud | Mooduli peamine lüliti |
| GPIO väljundi kestus | Kui kaua üks hoiatus kestab |
| Kordushoiatuse ajalõpp | Korda hoiatust nii kaua, kuni seda kinnitatakse. **Määramata** keelab kordamise |
| Väljundi kontakt GPIO | Kontakt, millele LED on ühendatud |
| Väljundi kontakt summer GPIO | Kontakt, millele summer on ühendatud |
| Väljundi kontakt vibra GPIO | Kontakt, millele vibramootor on ühendatud |
| Helin | PWM-summeril mängitav toon RTTTL-vormingus. Saab importida failist |
| Kasuta I2S-i summerina | Saada hoiatus hoopis läbi I2S-i helivälju |
| Kasuta PWM-summerit | Juhi summerit PWM-iga, mis lubab toone, mitte ainult ühte kõrgust. Näidatakse, kui **Väljundi kontakt summer GPIO** on määratud |

### Salvesta ja edasta moodul

Puhverdab sõnumeid ajutiselt võrguväljas olnud sõlmedele ja mängib need uuesti, kui sõlmed taas ühenduvad. Oluline kärgvõrkudes, kus sõlmed käivad regulaarselt ulatusest välja ja sisse — tagab, et lühikeste katkestuste ajal sõnumeid ei kao. Server vajab ESP32-d PSRAM-iga või Linuxi `meshtasticd` sõlme. Router- või Router Late-rolli sõlm toimib serverina isegi siis, kui serveri seade on väljas.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Ajaloo tagastamise maksimum | Suurim salvestatud sõnumite arv päringu kohta. 0 kasutab 25 | 0 |
| Ajaloo tagastamise aken | Kui kaugele tagasi, minutites, salvestatud sõnumeid tagastatakse. 0 kasutab 240 | 0 |
| Kirjete arv | Suurim salvestatavate sõnumite arv. 0 kasutab kolmveerandit vabast PSRAM-ist | 0 |
| Saada südamelöök | Teatab perioodiliselt, et see sõlm on salvesta-ja-edasta server | Väljas |
| Server | Toimi kärgvõrgu salvesta-ja-edasta serverina | Väljas |
| Salvesta ja edasta lubatud | Lülita salvesta-ja-edasta sisse | Väljas |

### Ulatustesti moodul

Automaatne ulatustesti tööriist lingi kvaliteedi hindamiseks sõlmede vahel. Kui see on sisse lülitatud, saadab sõlm perioodiliselt testsõnumeid kasvavate loendurite abil. Vastuvõtja sõlm logib need sõnumid, nii et saad kõndida või sõita eemale ja hiljem analüüsida, mis kaugusel sõnumid lakkasid saabumast.

Ulatustest töötab ainult turvatud peamisel kanalil. Kuni su peamine kanal kasutab vaikimisi kanali võtit, jäävad intervalli ja CSV juhtelemendid keelatuks — sisse lülitatud mooduli saad ikka välja lülitada — ja salvestamine lülitab mooduli sunniviisiliselt välja, kui kanal on taas avalikuks muutunud.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Ulatustest lubatud | Lülita ulatustestimine sisse | Väljas |
| Salvesta | Logi vastuvõetud testandmed CSV-na sõlme enda failisüsteemi. Ainult ESP32 sõlmed | Väljas |
| Saatja intervall | Aeg testedastuste vahel, valitud rippmenüüst fikseeritud intervallidest. **Määramata** lõpetab saatmise | Määramata |

### Telemeetria moodul

Juhib, millist telemeetria andmeid sinu sõlm kärgvõrgus jagab. Telemeetria hõlmab seadme tervist (aku, tööaeg) ja keskkonnaandurite andmeid (temperatuur, õhuniiskus, rõhk).

Igal neljal mõõdikurühmal on oma sisselülitamise lüliti ja oma intervall, nii et saad aku tervise edastada sageli ja andurite omad harva. Intervallid ulatuvad 30 minutist 72 tunnini.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Õhukvaliteedi mõõdikud lubatud | Edasta tahkete osakeste ja CO₂ anduri andmed | Väljas |
| Õhukvaliteedi mõõdikute intervall | Kui tihti neid edastada | — |
| Edasta seadme mõõdikud | Saada seadme mõõdikud kärgvõrku. Kui see on väljas, saadetakse need ainult ühendatud klientidele. Näidatakse ainult püsivaral 2.7.13 ja uuematel | Väljas |
| Seadme mõõdikute intervall | Kui tihti aku, tööaja ja kanali kasutuse andmeid edastada | — |
| Kuva Fahrenheit | Kasuta °F seadme ekraanil. See on ainult sõlme ekraan — rakendus järgib sinu telefoni lokaati, vt [Ühikud ja lokaat](units-and-locale) | Väljas |
| Keskkonnamõõdikud lubatud | Edasta külgnevad keskkonnaandurid | Väljas |
| Keskkonnamõõdikute intervall | Kui tihti neid edastada | — |
| Toitemõõtmine lubatud | Edasta kanaliti pinge- ja voolunäidud | Väljas |
| Toitemõõdikute intervall | Kui tihti neid edastada | — |
| Toite ekraan | Näita toitenäite ka seadme ekraanil | Väljas |
| Näita õhukvaliteeti seadme ekraanil | Näita õhukvaliteedi näite ka seadme ekraanil. Näidatakse püsivaral 2.7.18 ja uuematel | Väljas |
| Näita keskkonda seadme ekraanil | Näita keskkonna näite ka seadme ekraanil | Väljas |

Toetatud andurite ja seadistussoovituste kohta vaata [Telemeetria ja andurid](telemetry-and-sensors).

### Valmissõnumi moodul

Eelseadistatud sõnumid, millele pääseb ligi sõlme füüsiliste nuppude kaudu (sõlmedele pöörleva kodeerija, klahvistiku või sarnase sisendriistvaraga). Määra kiirsaadetavate sõnumite loend, mida saab saata ilma ühendatud telefonita — ideaalne välitingimustes kasutamiseks.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Päripäeva pöörlemissündmus / Vastupäeva pöörlemissündmus / Kodeerija vajutussündmus | Millise klahvisündmuse iga kodeerija tegevus tekitab: **Puudub**, **Üles**, **Alla**, **Vasak**, **Parem**, **Vali**, **Tagasi** või **Tühista** | Puudub |
| Sõnumid | Reavahetusega eraldatud sõnumite loend | Tühi |
| Kontakt A / Kontakt B / Vajutuskontakt | Kolm kontakti, millele pöörlev kodeerija on ühendatud | 0 |
| Pöörlev kodeerija | Kasuta pöörlevat kodeerijat sisendseadmena | Väljas |
| Saada kell | Saada kellamärk sõnumi kõrval, et vastuvõtva sõlme välise teavituse moodul saaks helisema panna | Väljas |
| Üles/Alla/Vali sisend | Eraldi, lihtsam sisendskeem, kasutades üles/alla/vali nuppe kodeerija asemel | Väljas |

Mõned plaadid sisseehitatud kodeerijate või klahvidega tulevad sisendseadetega täidetult. Kaks vanemat välja, **Valmissõnum lubatud** ja **Luba sisendallikas**, ilmuvad ainult sõlmele püsivaraga vanem kui 2.7 või kui need hoiavad veel väärtust.

### Heli moodul

Codec2 heli tugi madala ribalaiusega hääle edastamiseks kärgvõrgus. See on **katseline** funktsioon, mis kodeerib hääle väga väikesteks andmepakettideks Codec2 koodeki abil. See vajab kindlat riistvara, I2S-mikrofoni ja kõlarit ning häälekvaliteet on madal.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Bitikiirus | Codec2 bitikiirus, **450 bps** kuni **3200 bps**. Madalamad kiirused kasutavad vähem ribalaiust ja annavad kehvema heli | Vaikimisi |
| Codec2 lubatud | Lülita heli moodul sisse | Väljas |
| I2S-i kellakontakt | GPIO kontakt I2S-i bitikella jaoks | 0 |
| I2S-i andmesisendi kontakt | GPIO kontakt I2S-i andmete sisendiks | 0 |
| I2S-i andmeväljundi kontakt | GPIO kontakt I2S-i andmete väljundiks | 0 |
| I2S-i sõnavaliku kontakt | GPIO kontakt I2S-i sõnavaliku jaoks | 0 |
| PTT kontakt | GPIO kontakt rääkimisnupule. 0 kasutab GPIO 39 | 0 |

### Kaugriistvara moodul

GPIO juhtimine kärgvõrgu kaudu. Lubab kaugsõlmel lugeda või kirjutada teise sõlme GPIO kontakte — kasulik releede aktiveerimiseks, lülitite lugemiseks või väliste seadmete juhtimiseks kaugelt.

> ⚠️ **Hoiatus:** Kui lülitad sisse **Luba määratlemata kontaktide juurdepääs**, annab see kaugsõlmedele ligipääsu kõigile GPIO kontaktidele, mis võib segada sõlme enda riistvara. Lülita see sisse ainult spetsiaalsetel GPIO sõlmedel.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Luba määratlemata kontaktide juurdepääs | Luba juurdepääs mis tahes GPIO kontaktile (turvarisk) | Väljas |
| Saadaolevad kontaktid | Kuni 4 GPIO kontakti, mida see sõlm avab kauglugemiseks/-kirjutamiseks | Puudub |
| Kaugriistvara lubatud | Lülita GPIO kaugjuurdepääs sisse | Väljas |

### Naabriinfo moodul

Edastab teavet otseselt kuuldud naabrite kohta, võimaldades kärgvõrgu topoloogia kaardistamist. Iga lubatud sõlm jagab perioodiliselt loendit teistest sõlmedest, mida ta kuuleb, ja nende signaali kvaliteeti.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Naabriinfo lubatud | Lülita naabrite edastamine sisse | Väljas |
| Edasta LoRa kaudu | Edasta naabriinfo ka LoRa kaudu, mitte ainult MQTT-d ja ühendatud rakendust. Pole saadaval kanalil, mis kasutab vaikimisi võtit ja nime | Väljas |
| Värskenduse intervall | Kui tihti naabriloendit edastada, sekundites. Miinimum 4 tundi | 0 (püsivara vaikeväärtus) |

Vaata, kuidas kasutada naabriandmeid kärgvõrgu topoloogia uurimiseks, lehelt [Kohalik kärgvõrgu avastamine](discovery).

### Ümbritseva valguse moodul

Juhib kaasasolevaid NeoPixel- või muid adresseeritavaid RGB LED-e toetatud riistvaral. Kasutatav olekunäidikutena, teavitustuledena või dekoratiivsete efektidena.

Vali värv värvinäidise rea **Eelseadete värvid** või punase, rohelise ja sinise liuguritega.
**Täpsemad** avab numbriväljad samade kolme väärtuse jaoks.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Vool | LED-i juhtvool, 0 kuni 31 | 10 |
| LED-i olek | Lülita LED sisse või välja | Väljas |
| Punane / Roheline / Sinine | Üksikud värvikanali väärtused, 0 kuni 255 | Tuletatud sõlme numbrist |

### Tuvastusanduri moodul

Muudab sinu sõlme liikumis- või ukseanduri hoiatussüsteemiks. Kui GPIO kontakt tuvastab olekumuutuse (liikumine tuvastatud, uks avatud), saadab sõlm kärgvõrku hoiatussõnumi.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Tuvastusandur lubatud | Lülita tuvastusandur sisse. See peab olema sisse lülitatud ka sõlmedele, mis saavad selle hoiatusi või joonistavad selle logi graafikuid | Väljas |
| Jälgitav GPIO kontakt | Anduriga ühendatud GPIO kontakt. 0 lülitab mooduli välja | 0 |
| Minimaalne aeg tuvastusedastuste vahel | Minimaalne aeg hoiatusedastuste vahel | 0, mida püsivara käsitleb kui 1 tunni (Router-rollidel 12 tundi) |
| Nimi | Selle anduri kohandatud nimi, mida kasutatakse tema sõnumites | Tühi |
| Saada kell | Lisa hoiatustesse kellamärk | Väljas |
| Oleku edastamise intervall | Kui tihti saata anduri olekut, olenemata sellest, kas midagi tuvastati. **Määramata** saadab ainult tuvastuse korral | Määramata |
| Käivitustüüp | Kuidas kontakti olek vastab tuvastussündmusele: **Kõrge**, **Madal**, **Tõusev serv**, **Langev serv**, **Kumbki serv kõrge** või **Kumbki serv madal** | Kõrge |
| Kasuta sisemist tõmbetakistust | Lülita kontakti sisemine tõmbetakisti sisse | Väljas |

### Paxcounteri moodul

Inimeste loendur WiFi- ja BLE-sondpäringute abil. Loeb läheduses olevaid seadmeid, kuulates passiivselt sondpäringuid, mida telefonid ja sülearvutid saadavad võrkude otsimisel. Saadaval ainult ESP32 seadmetel. Arvud on ligikaudsed, sest ühel inimesel võib olla mitu seadet, seega moodul sobib jalgsiliikluse hindamiseks matkaradadel või üritustel.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| BLE-lävi (dBm) | Sama piir BLE-reklaamidele | 0, mida püsivara käsitleb kui −80 dBm |
| PAX-loendur lubatud | Lülita inimeste loendamine sisse. Töötamiseks peavad sõlmel olema WiFi ja Bluetooth mõlemad väljas | Väljas |
| Värskenduse intervall | Kui tihti loendeid edastada | — |
| WiFi-lävi (dBm) | Ignoreeri WiFi sondid, mis on sellest nõrgemad, et kaugeid seadmeid ei loetaks | 0, mida püsivara käsitleb kui −80 dBm |

### Olekusõnumi moodul

Olekusõnumil ei ole mooduli ekraani. Seda muudetakse koos ülejäänud sõlme identiteediga jaotises [Seaded — Seade ja kasutaja](settings-radio-user#kasutajaprofiil).

### Mesh Beacon moodul

Edastab kutse sinu kärgvõrku ja võtab vastu teiste kutseid. Kirje ilmub ainult sõlmedele, kus töötab püsivara 2.8.0 või uuem. Täieliku juhendi leiad lehelt [Kohalik kärgvõrgu avastamine](discovery).

### TAK moodul

Team Awareness Kit integratsioon ATAK-i ja WinTAK-iga koostalitlusvõimeks. Kirjet nimetatakse **TAK (ATAK)**. Enne kui see mooduli loendis ilmub, peavad olema täidetud kaks tingimust: sõlm töötab püsivaraga 2.8.0 või uuemaga ja selle **Seadme roll** jaotises **Seaded → Seadme seadistus → Seade** on **TAK** või **TAK Tracker**. Üksikasjaliku seadistuse ja kasutuse leiad lehelt [TAK-integratsioon](tak).

## Administreerimine

### Kaugadministreerimine

Kaugadministreerimine muudab teise sõlme seadeid kärgvõrgu kaudu. Sihtsõlm peab loetlema sinu sõlme avaliku võtme ühe oma **Administraatorivõtme** kirjena, mis on seatud tema ekraanil **Seaded → Turvalisus**.

1. Puuduta sihtsõlme sõlmede loendis, et avada selle üksikasjade ekraan.
2. Jaotises **Administreerimine** puuduta **Kaugadministreerimine**. Rakendus loob kõigepealt sõlmega seansi, näidates *Kaugseansi loomine…*, ja avab seejärel selle **Seaded**.
3. Muuda seadistust.
4. Puuduta **Salvesta** või **Salvesta ja taaskäivita**. Muudatused saadetakse kärgvõrgu kaudu.

### Seadme toimingud

**Seaded → Administreerimine** sisaldab ühekordseid toiminguid, igaüks kinnitusdialoogi taga:

| Toiming | Mida see teeb |
|---|---|
| Määra aeg | Saadab sinu telefoni kella sõlmele |
| Taaskäivita | Taaskäivitab sõlme |
| Taaskäivita DFU režiimis | Taaskäivitab nRF52 sõlme selle alglaadurisse, kus see jääb kärgvõrgust välja, kuni uus püsivara on üle kantud või see lähtestatakse. Alglaaduri versioonil 2.6.0 ja uuematel käivitab see paigaldatud püsivara pärast 6 minutit ilma värskendustegevuseta. Näidatakse ainult nRF52 sõlmedel |
| Välja lülitamine | Lülitab sõlme välja |
| Tehase lähtestamine | Taastab kõik seaded tehasevaikeväärtustele |
| NodeDB lähtestamine | Tühjendab sõlmede andmebaasi. Selles dialoogis on lüliti **Säilita lemmikud?** |

> ⚠️ **Hoiatus:** Tehase lähtestamine kustutab kõik seaded, kanalid ja võtmed, eikä seda saa tagasi võtta. Enne lähtestamist kasuta **Ekspordi seadistus**, et salvestada sõlme seaded, ja jaotises Turvalisus **Varukoopia võtmed**, et salvestada selle võtmed, nii et saad need hiljem tagasi panna.

### Varundamine ja taastamine

**Seaded → Varundamine ja taastamine** kirjutab ühendatud sõlme kogu seadistuse faili **Ekspordi seadistus** abil ja loeb salvestatud faili tagasi **Impordi seadistus** abil. Liiklushaldus seaded eksporditakse, kuid importimisel neid ei rakendata. Ekspordi enne tehase lähtestamist või selleks, et kopeerida ühe sõlme seadistus teisele. Jaotis on nähtav ainult sinu oma sõlmele, mitte kaugadministreerimisel.

Sama jaotis varundab rakenduse enda andmed sõlme jaoks: selle sõnumid ja sõlmed, nagu need on salvestatud rakendusse, mitte sõlme seaded.

- **Varunda rakenduse andmed** salvestab need andmed faili, mille nimi sisaldab sõlme ja kuupäeva. Samuti on seal matkad koos fotodega, meeles peetud planeerija tulemused, seadmete ajalugu, salvestatud levialad, imporditud kaardikihid ning assistendi vestlused ja mälu. Taastamine lisab need tagasi ega kustuta teisi (planeerija tulemuste loend ja sama seadme ajalugu võetakse varukoopiast). Allalaaditud kaardid, maastik, hooned ja mudelid sinna ei kuulu.
- **Taasta rakenduse andmed** asendab selle sõlme sõnumid ja sõlmed rakenduses varukoopiaga pärast kinnitust. Aktsepteeritakse ainult kahjustamata varukoopiat, mis on tehtud sama andmebaasi versiooniga rakendusest. Taastamine jõustub pärast rakenduse taaskäivitamist ja uuesti selle sõlmega ühendumist.

Mõlemad ühendavad sõlme esmalt lahti, pärast küsimist, ja tegutsevad ühendatud sõlme andmetega. Kui ühtegi sõlme pole ühendatud, tegutsevad need viimati ühendatud sõlmega. Need jäävad keelatuks, rea *Ühenda seade enne. Varundada ega taastada pole veel rakenduse andmeid.* all, kuni rakendusel on mõne sõlme andmed salvestatud.

### Täpsemad

**Seaded → Täpsemad** koondab tööriistad, mis loevad või kirjutavad kohalikku olekut, ja seda näidatakse samuti ainult sinu oma sõlmele: **Püsivara värskendus** OTA-võimelisel riistvaral, **Puhasta sõlmede andmebaas**, **TAK server**, **Kohalik kärgvõrgu avastamine** ja **Silumispaneel**.

#### Puhasta sõlmede andmebaas

Eemaldab sõlmed sinu sõlmede andmebaasist — rakenduse koopiast *ja* sõlme enda omast, seega see ei ole ainult kuvamise puhastus. Kaks filtrit kombineeruvad, mitte ei toimi eraldi; ekraan ütleb selle kohta *Valikud on liitvalikud*.

- **Puhasta sõlmed, mida nähti viimati üle N päeva tagasi** — rakendatakse alati. Liugur kulgeb 7 päevast 365 päevani ja algab 30-st; kui **Puhasta ainult tundmatud sõlmed** on sisse lülitatud, langeb selle alumine piir 0-ni.
- **Puhasta ainult tundmatud sõlmed** — kitsendab sama puhastuse nendele sõlmedele, mis ei saatnud kunagi oma kasutajateavet. Vanusepiirang kehtib ikka selle peale.

Ekraan loetleb kustutamiseks järjestatud sõlmed, kui liigutad filtreid. **Puhasta kohe** viib puhastuse lõpuni pärast veel ühte kinnitust, eikä seda saa tagasi võtta. Lemmiksõlmi, ignoreeritud sõlmi ja sõlmi, kellelt on viimase seitsme päeva jooksul kuuldud avalikku võtit, ei eemaldata kunagi, olenemata filtritest — sellepärast võib järjekorras olev loend olla lühem, kui arvad.

#### Silumispaneel

Avab kahe vahelehe **Paketid** ja **Rakenduse logid**, et vaadata, filtreerida ja eksportida diagnostikaväljundit. Täieliku juhendi leiad lehelt [Silumislogid](debug-logs).

### Rakenduse seaded

Jaotis **Rakendus** ekraanil **Seaded** seadistab rakendust, mitte sõlme, ja ilmub ainult siis, kui sinu oma sõlm on valitud. See sisaldab järjekorras:

- **Luba analüütika ja krahhiaruanded.** — vali, kas osaled diagnostikas. Ainult Google Play versioon.
- **Edasta telefoni asukoht kärgvõrku** — jaga selle telefoni asukohta, kui sõlmel pole GPS-i fiksi. See vajab täpset asukohta: kui ligikaudne asukoht on lubatud, küsib sisselülitamine täpset. Kui telefon on paigal, peatub selle GPS: pärast kolme järjestikust fiksi samas piirkonnas, sinu sõlme asukoha jagamise täpsusega, lõpetab rakendus asukoha küsimise, kuni telefon liigub, ja sõlm edastab viimase asukoha. GPS jääb sisse, kui ükski kanal ei jaga asukohta, täieliku täpsusega, rollil Lost and Found või telefonil ilma liikumisanduri.
- **Kirillitsa tihendatud kodeering** — kuidas nimedes sarnaseid tähti käsitletakse.
- **Keel**, **Teema** ja **Ühikud**. Lisaks heledale, tumedale ja dünaamilisele on teemal kaks **mustvalget** teemat (hele: valge taust ja tumedad tekstid, tume: must taust ja heledad tekstid). Neis on kogu rakenduse sisu hallitoonides, kaasa arvatud signaal, graafikud, sõlmede värvid ja kaart. Dialoogid ja menüüd võivad siiski näidata mõnda värvi. **Ühikud** on meetriline, inglise või süsteemi järgi, ja see on kirje, kuhu viib [Ühikud ja lokaat](units-and-locale).
- **Näita täielikke sõnumite ajatemplid**.
- **Seadme andmebaasi vahemälu piir**, mis määrab, kui palju ajalugu hoitakse.
- **Ekspordi ulatustesti paketid**, **Ekspordi kõik paketid** ja **Ekspordi sõlmede andmebaas**.
- **Sõlmede paigutus** — kui palju detaile iga sõlmede loendi rida näitab.
- **WiFi seadistamine mPWRD-OS-ile** — vt [Ühendused](connections).
- **Sõnumifilter** — peidab saabuvad sõnumid, mis sisaldavad sinu loetletud sõnu. Kui sõnu pole seadistatud, ei tee ta midagi.
- **Süsteemi AI** — ilmub ainult seal, kus rakenduse funktsioonid on saadaval; vt [Rakenduse funktsioonid](app-functions).

Jaotis **Load** on jaotise **Rakendus** kohal, nii et kasutaja, kes jättis õppimise ajal loa vahele, saab sinna tagasi. **Teave** on sellest allpool koos **Näita tutvustust**, **Rakenduse teavitused**, **Süsteemiseaded**, **Teave rakenduse kohta**, rakenduse versiooni ja mänguga **Chirpy Hop**. Ekraani lõpetab **Abi ja dokumentatsioon**.

### Teave rakenduse kohta

**Seaded → Teave rakenduse kohta** kannab rakenduse enda identiteeti, mitte sõlme oma, kolmes jaotises:

- **Mis on MT_SW?** — projekti lühikirjeldus.
- **Rakendused** — avaneb küsimusega **Vajad riistvara?**, populaarsete seadmete pöörleva karusselliga, mis viitab kohtadele, kust seda osta. Samuti loetleb see GitHubi hoidla, käitatava rakenduse versiooni ja **Tänusõnad** (vt järgmist jaotist).
- **Projekti teave** — lingid veebisaidile, sellele dokumentatsioonile ja GNU GPL v3 litsentsile, mille all rakendus on avaldatud.

Jalus märgib autoriõiguse ja ütleb, et rakendus on vaba tarkvara ilma garantiita, mida võib levitada samal litsentsil.

### Tänusõnad

Jõuad siia jaotisest **Teave rakenduse kohta**. See loetleb iga avatud lähtekoodiga teegi, mida rakendus sisaldab, koos litsentsiga; loend genereeritakse ehitamise ajal AboutLibrariesi abil.

### Kaugadministreerimise tõrkeotsing

- **„Sõlmeni ei jõutud — proovi uuesti või tule lähemale."** Sihtsõlm võib olla ulatusest väljas või võrguühenduseta või ei loetle sinu sõlme avalikku võtit administraatorivõtmena. Kontrolli sihtsõlmel kirjeid **Administraatorivõti**.
- **„Kaugsõlmede haldamiseks ühenda seade."** Sinu oma sõlm pole ühendatud. Ühenda see uuesti lehelt [Ühendused](connections).
- **Muudatused ei rakendu** — mõned seaded vajavad mõjuvaks saamiseks taaskäivitust. Proovi pärast salvestamist toimingut Taaskäivita.

## Seotud teemad

- [Seaded — Seade ja kasutaja](settings-radio-user) — sõlme ja kasutajaprofiili põhiseaded
- [Mooduli seadistuse viide](https://meshtastic.org/docs/configuration/module) — üksikasjalikud mooduli dokumendid meshtastic.org-il
- [KKK](https://meshtastic.org/docs/faq/) — levinumad küsimused meshtastic.org-il
