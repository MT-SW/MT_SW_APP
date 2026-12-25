---
title: Asetukset — Moduulit ja ylläpito
parent: Käyttöopas
nav_order: 8
last_updated: 2026-11-20
description: Configure optional feature modules (MQTT, telemetry, canned messages, TAK, and more) and perform device administration.
aliases:
  - modules
  - module-config
  - administration
---

# Asetukset — Moduulit ja ylläpito

Määritä valinnaiset ominaisuusmoduulit ja tee laitteen ylläpitotoimet. Moduulit laajentavat MT_SW:tä erikoistuneilla ominaisuuksilla — kukin voidaan ottaa käyttöön tai poistaa käytöstä erikseen.

Ota käyttöön vain ne moduulit, joita käytät. Käyttämättömien moduulien poistaminen vähentää ilmaisaikaa, säästää akkua ja yksinkertaistaa asetuksia. Odottamasi moduuli voi puuttua kolmesta syystä: solmun roolissa moduuli ei ole käytössä, laiteohjelmisto on vanhempi kuin julkaisu, joka moduulin lisäsi, tai laiteohjelmistoversio jättää moduulin tältä laitteistolta pois.

Moduulien asetukset käyttävät korttipohjaista ulkoasua, jossa on kytkimiä, pudotusvalikoita, tekstikenttiä ja liukusäätimiä:

![Kytkinasetus päälle kytkettynä](../../assets/screenshots/settings_switch.png)

![Pudotusvalikkoasetus laajennettuna, näyttämässä vaihtoehtojen luettelon](../../assets/screenshots/settings_dropdown.png)

![Tekstikenttäasetus, johon on kirjoitettu arvo](../../assets/screenshots/settings_text_field.png)

![Moduulin asetuskortti otsikkoineen ja ryhmiteltyine säätimineen](../../assets/screenshots/settings_titled_card.png)

## Moduulien määritys

Jokainen moduuli löytyy kohdasta **Asetukset → Moduulit**.

Moduulin näytön tallentaminen käynnistää solmun uudelleen: painike on **Tallenna ja käynnistä uudelleen**, ja solmu on muutaman sekunnin ajan tavoittamattomissa. Poikkeuksia ovat Ulkoinen ilmoitus ja Mesh Beacon, joiden painike on **Tallenna**. Ulkoinen ilmoitus voi silti käynnistää solmun uudelleen joidenkin muutosten jälkeen, kun taas Mesh Beacon -muutos tulee voimaan ilman uudelleenkäynnistystä.

### MQTT-moduuli

Yhdistää mesh-viestit MQTT-välittäjään internet-yhteyttä varten. Näin verkkosi ulottuu LoRa-kantaman ulkopuolelle tai se voidaan yhdistää kodin automaatiojärjestelmiin.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Osoite | MQTT-välittäjän osoite | `mqtt.meshtastic.org` |
| Salaus käytössä | Julkaistut paketit ovat yhä salattuja kanavan avaimella | Päällä |
| JSON-tulostus käytössä | Julkaise ja lue MQTT-viestit JSON-muodossa. Näkyy vain solmulle, jonka laiteohjelmisto on vanhempi kuin 2.8 (versio poisti JSON-tuen), tai kun asetus on yhä päällä | Pois |
| Sijaintiraportointi | Julkaise sijainti julkiselle kartalle — katso seuraava sijaintiraportointikortti | Pois |
| MQTT-asiakasvälitys | Anna yhdistetyn sovelluksen kuljettaa solmun MQTT-liikenne sen sijaan, että solmu yhdistäisi välittäjään itse | Pois |
| MQTT käytössä | Kytke MQTT-silta päälle | Pois |
| MQTT-välitys tässä sovelluksessa | Sovelluspuolen osa kohdasta **MQTT-asiakasvälitys**: toimiiko tämä sovellus välittäjänä. Näyttää, onko välitys käynnissä, ja sen voi kytkeä päälle vain, kun **MQTT käytössä** ja **MQTT-asiakasvälitys** ovat molemmat päällä. Katso [MQTT](mqtt) | — |
| Salasana | Todennuksen salasana | Julkisen välittäjän |
| Juuriaihe | MQTT-aiheen peruspolku | `msh` |
| TLS käytössä | Käytä suojattua yhteyttä | Pois |
| Käyttäjätunnus | Todennuksen käyttäjätunnus | Julkisen välittäjän |

Kun **Sijaintiraportointi** kytketään päälle, näkyviin tulee suostumuskortti otsikolla
*Suostumus salaamattomien solmutietojen jakamiseen MQTT:n kautta*, ja sen alla on **Hyväksyn.** -kytkin. Kortin muu sisältö ei näy ruudulla ennen kuin hyväksyt:

| Asetus | Kuvaus |
|---------|-------------|
| Hyväksyn. | Nimenomainen suostumus lähettää solmutietosi, mukaan lukien likimääräinen sijainti, salaamattomana. Sijaintiraportointi ei käynnisty ilman sitä |
| Karttajulkaisun väli | Kuinka usein raportoidaan. Pudotusvalikko kiinteistä väleistä 1 tunnista 72 tuntiin — lyhyempiä ei tarjota |
| Tarkkuusliukusäädin | Liukusäätimellä ei ole omaa nimeä. Se asettaa, kuinka karkeasti sijaintisi julkaistaan, arvoista 12–15; sen alla oleva rivi näyttää *±* ja tuloksena olevan etäisyyden omissa yksiköissäsi |

Katso [MQTT](mqtt) yksityiskohtaisesta käyttöoppaasta, johon kuuluvat salaus, yksityisyys ja välittäjän määritys.

### Sarjaportti-moduuli

Ottaa käyttöön sarjaporttiviestinnän ulkoisille laitteille (GPS-moduulit, anturit tai oma laitteisto). Kun se on päällä, solmun sarjaportti voi lähettää ja vastaanottaa protobuf- tai tekstidataa, joten ulkoiset mikrokontrollerit tai tietokoneet voivat olla vuorovaikutuksessa meshin kanssa.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Nopeus | Porttinopeus, vaihteleva **110 Baud** ja **921600 Baud** välillä | Oletus |
| Kaiku | Lähetä lähettämäsi paketit takaisin sarjaportin kautta | Pois |
| Tila | Mitä protokollaa portti käyttää: **Oletus**, **Yksinkertainen**, **Protobufs**, **Tekstiviesti**, **NMEA-sijainnit** tai **CalTopo**, sekä `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` ja `LOGTEXT` laiteohjelmiston nimillä | Oletus |
| Ohita konsolin sarjaportti | Ota haltuun portti, jota vianjäljityskonsoli normaalisti käyttää | Pois |
| Vastaanottodatan (rxd) GPIO-nasta / Lähetysdatan (txd) GPIO-nasta | GPIO-nastat sarjayhteydelle | 0 |
| Sarjaportti käytössä | Kytke sarjaviestintä päälle | Pois |
| Aikaraja | Kuinka kauan odotetaan ennen kuin vastaanotettu data käsitellään täydellisenä pakettina. 0 käyttää 250 ms | 0 |

### Ulkoinen ilmoitus -moduuli

Ohjaa summeria, LEDiä tai värinää solmulaitteistossasi. Hyödyllinen laitteissa, joiden täytyy fyysisesti ilmoittaa viestin saapumisesta — erityisesti valvomattomille tai ulkoasennuksille.

Kaksi itsenäistä laukaisijaa — saapuva **viesti** ja vastaanotettu **kello**-merkki —
ja kumpikin voi ohjata LEDiä, summeria ja värinämoottoria erikseen, eli kytkimiä on kuusi. Laiteohjelmisto
kytkee moduulin päälle ja valitsee ulostulot laitteistolle, jossa on summeri, värinämoottori
tai ilmoitus-LED; muualla kaikki on aluksi pois päältä.

| Asetus | Kuvaus |
|---------|-------------|
| Aktiivinen | Onko LEDin nasta aktiivinen korkealla vai matalalla tasolla. Näkyy, kun **Lähtönasta GPIO** on asetettu |
| Hälytys kellon vastaanotossa / Summerihälytys kellon vastaanotossa / Värinämoottorihälytys kellon vastaanotossa | Mitkä ulostulot laukeavat vastaanotetusta kello-merkistä |
| Hälytys viestin vastaanotossa / Summerihälytys viestin vastaanotossa / Värinähälytys | Mitkä ulostulot laukeavat saapuvasta viestistä |
| Ulkoinen ilmoitus käytössä | Moduulin pääkytkin |
| GPIO-ulostulon kesto | Kuinka kauan yksi hälytys kestää |
| Muistutusaika | Toista hälytystä tämän ajan, kunnes se kuitataan. **Ei asetettu** poistaa muistutukset käytöstä |
| Lähtönasta GPIO | Nasta, johon LED on kytketty |
| Summerin lähtönasta GPIO | Nasta, johon summeri on kytketty |
| Värinämoottorin lähtönasta GPIO | Nasta, johon värinämoottori on kytketty |
| Soittoääni | PWM-summerilla soitettava ääni RTTTL-muodossa. Voidaan tuoda tiedostosta |
| Käytä I2S-summerina | Lähetä hälytys sen sijaan I2S-äänilähdön kautta |
| Käytä PWM-summeria | Ohjaa summeria PWM:llä, joka sallii sävyt yhden äänenkorkeuden sijaan. Näkyy, kun **Summerin lähtönasta GPIO** on asetettu |

### Tallenna ja välitä -moduuli

Puskuroi viestit tilapäisesti offline-tilassa olleille solmuille ja toistaa ne, kun solmut yhdistyvät uudelleen. Olennainen meshissä, jossa solmut liikkuvat kantaman sisään ja ulos säännöllisesti — varmistaa, ettei viestejä katoa lyhyiden katkojen aikana. Palvelin tarvitsee ESP32:n PSRAM-muistilla tai Linux-solmun `meshtasticd`. Router- tai Router Late -roolissa oleva solmu toimii palvelimena, vaikka palvelinasetus olisi pois päältä.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Palautettavien viestien enimmäismäärä | Eniten tallennettuja viestejä, jotka palautetaan pyyntöä kohti. 0 käyttää arvoa 25 | 0 |
| Palautusikkuna | Kuinka pitkälle taaksepäin tallennetut viestit palautetaan, minuuteissa. 0 käyttää arvoa 240 | 0 |
| Tallennettavien viestien määrä | Eniten tallennettavat viestit. 0 käyttää kolmea neljännestä vapaasta PSRAM-muistista | 0 |
| Lähetä syke | Ilmoita säännöllisesti, että tämä solmu on tallennus- ja välityspalvelin | Pois |
| Palvelin | Toimi meshin tallennus- ja välityspalvelimena | Pois |
| Tallenna ja välitä käytössä | Kytke tallennus ja välitys päälle | Pois |

### Kantamatesti-moduuli

Automaattinen kantamatestityökalu linkin laadun arviointiin solmujen välillä. Kun se on päällä, solmu lähettää ajoittain testiviestejä, joiden laskuri kasvaa. Vastaanottava solmu kirjaa viestit, joten voit kävellä tai ajaa poispäin ja myöhemmin analysoida, millä etäisyydellä viestit lakkasivat tulemasta perille.

Kantamatesti toimii vain suojatulla ensisijaisella kanavalla. Niin kauan kuin ensisijainen kanavasi käyttää oletuskanavan avainta, väli- ja CSV-säätimet pysyvät pois käytöstä — voit silti kytkeä jo käyttöön otetun moduulin pois päältä — ja tallentaminen kytkee moduulin väkisin pois, jos kanava on palautunut julkiseksi.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Kantamatesti käytössä | Kytke kantamatestaus päälle | Pois |
| Tallenna | Kirjaa vastaanotetut testitiedot CSV-tiedostoon solmun omaan tiedostojärjestelmään. Vain ESP32-solmut | Pois |
| Lähetysväli | Aika testilähetysten välillä, valittu kiinteiden välien pudotusvalikosta. **Ei asetettu** lopettaa lähettämisen | Ei asetettu |

### Telemetria-moduuli

Hallitsee, mitä telemetriatietoja solmu jakaa meshin kanssa. Telemetria sisältää laitteen kunnon (akku, käyttöaika) ja ympäristöanturien tiedot (lämpötila, kosteus, paine).

Jokaisella neljällä mittausryhmällä on oma päälle-kytkin ja oma väli, joten voit raportoida akun kunnon usein ja anturit harvoin. Välit vaihtelevat 30 minuutista 72 tuntiin.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Ilmanlaatumittaukset käytössä | Raportoi hiukkas- ja CO₂-anturidata | Pois |
| Ilmanlaatumittausten väli | Kuinka usein raportoidaan | — |
| Lähetä laitemittaukset | Lähetä laitemittaukset meshiin. Kun se on pois, ne menevät vain yhdistetyille asiakkaille. Näkyy vain laiteohjelmistoversiolla 2.7.13 tai uudempi | Pois |
| Laitemittausten väli | Kuinka usein raportoidaan akku, käyttöaika ja kanavan käyttöaste | — |
| Näytä Fahrenheit | Käytä °F laitteen näytöllä. Tämä koskee vain solmun näyttöä — sovellus seuraa puhelimen kieli- ja aluemuotoa, katso [Yksiköt ja kieli](units-and-locale) | Pois |
| Ympäristömittaukset käytössä | Raportoi kiinnitetyt ympäristöanturit | Pois |
| Ympäristömittausten väli | Kuinka usein raportoidaan | — |
| Tehomittaus käytössä | Raportoi kanavakohtaiset jännite- ja virtalukemat | Pois |
| Tehomittausten väli | Kuinka usein raportoidaan | — |
| Tehonäyttö | Näytä teholukemat myös laitteen näytöllä | Pois |
| Näytä ilmanlaatu laitteen näytöllä | Näytä ilmanlaatulukemat myös laitteen näytöllä. Näkyy laiteohjelmistoversiolla 2.7.18 ja uudemmilla | Pois |
| Näytä ympäristö laitteen näytöllä | Näytä ympäristölukemat myös laitteen näytöllä | Pois |

Katso [Telemetria ja anturit](telemetry-and-sensors) tuetuista antureista ja asetussuosituksista.

### Valmiit viestit -moduuli

Esimääritetyt viestit, joita voi lähettää solmun fyysisistä painikkeista (solmuille, joissa on pyörivä enkooderi, näppäimistö tai vastaava syötelaitteisto). Määritä luettelo pikaviestejä, jotka voi lähettää ilman puhelinyhteyttä — ihanteellinen kenttäkäyttöön.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Myötäpäivään pyörimistapahtuma / Vastapäivään pyörimistapahtuma / Enkooderin painallustapahtuma | Mikä näppäintapahtuma kukin enkooderitoiminto tuottaa: **Ei mitään**, **Ylös**, **Alas**, **Vasen**, **Oikea**, **Valitse**, **Takaisin**, **Peruuta** | Ei mitään |
| Viestit | Rivinvaihdoilla erotettu luettelo viesteistä | Tyhjä |
| Nasta A / Nasta B / Painikenasta | Kolme nastaa, joihin pyörivä enkooderi on kytketty | 0 |
| Pyörivä enkooderi | Käytä pyörivää enkooderia syötelaitteena | Pois |
| Lähetä kello | Lähetä kello-merkki viestin mukana, jotta vastaanottavan solmun Ulkoinen ilmoitus -moduuli voi soida | Pois |
| Ylös/Alas/Valitse-syöte | Erillinen, yksinkertaisempi syöttötapa, jossa käytetään ylös-, alas- ja valitse-painikkeita enkooderin sijaan | Pois |

Joissakin piirilevyissä, joissa on sisäänrakennetut enkooderit tai näppäimet, syöteasetukset ovat jo täytetty. Kaksi vanhempaa kenttää, **Valmiit viestit käytössä** ja **Salli syötelähde**, näkyvät vain solmulle, jonka laiteohjelmisto on vanhempi kuin 2.7, tai jos niissä on yhä arvo.

### Ääni-moduuli

Codec2-äänituki matalan kaistanleveyden puheviestintään meshin kautta. Tämä on **kokeellinen** ominaisuus, joka koodaa puheen hyvin pieniin datapaketteihin Codec2-koodekilla. Se vaatii tietyn laitteiston, I2S-mikrofonin ja kaiuttimen, ja puheen laatu on heikko.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Bittinopeus | Codec2-bittinopeus, vaihteleva **450 bps** ja **3200 bps** välillä. Pienemmät nopeudet käyttävät vähemmän kaistaa ja antavat heikomman äänen | Oletus |
| Codec2 käytössä | Kytke äänimoduuli päälle | Pois |
| I2S-kellonasta | GPIO-nasta I2S-bittikellolle | 0 |
| I2S-datanasta sisään | GPIO-nasta I2S-datalle sisään | 0 |
| I2S-datanasta ulos | GPIO-nasta I2S-datalle ulos | 0 |
| I2S-sanavalintanasta | GPIO-nasta I2S-sanavalinnalle | 0 |
| PTT-nasta | GPIO-nasta puhu-painikkeelle (push-to-talk). 0 käyttää GPIO 39:ää | 0 |

### Etälaitteisto-moduuli

GPIO-ohjaus meshin yli. Antaa etäsolmun lukea tai kirjoittaa toisen solmun GPIO-nastoja — hyödyllinen releiden käynnistämiseen, kytkimien lukemiseen tai ulkoisen laitteiston ohjaamiseen etäältä.

> ⚠️ **Varoitus:** Kun **Salli määrittelemättömien nastojen käyttö** on päällä, etäsolmut pääsevät kaikkiin GPIO-nastoihin, mikä voi häiritä solmun omaa laitteistoa. Kytke se päälle vain omistetuissa GPIO-solmuissa.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Salli määrittelemättömien nastojen käyttö | Salli pääsy mihin tahansa GPIO-nastaan (tietoturvariski) | Pois |
| Käytettävissä olevat nastat | Enintään 4 GPIO-nastaa, jotka tämä solmu paljastaa etälukua ja -kirjoitusta varten | Ei mitään |
| Etälaitteisto käytössä | Kytke etä-GPIO-pääsy päälle | Pois |

### Naapritiedot-moduuli

Lähettää tiedot suoraan kuultavista naapureista, mikä mahdollistaa meshin topologian kartoittamisen. Jokainen käytössä oleva solmu jakaa ajoittain listan muista solmuista, joita se kuulee, ja niiden signaalin laadun.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Naapritiedot käytössä | Kytke naapuritietojen lähettäminen päälle | Pois |
| Lähetä LoRa:n kautta | Lähetä naapritiedot myös LoRa:n kautta, ei vain MQTT:hen ja yhdistettyyn sovellukseen. Ei saatavilla kanavalla, jolla on oletusavain ja -nimi | Pois |
| Päivitysväli | Kuinka usein naapuriluettelo lähetetään, sekunneissa. Vähintään 4 tuntia | 0 (laiteohjelmiston oletus) |

Katso [Paikallinen mesh-haku](discovery) siitä, miten naapuridataa käytetään meshin topologian tutkimiseen.

### Tunnelmavalaistus-moduuli

Ohjaa tuettujen laitteiden sisäänrakennettuja NeoPixel- tai muita osoitettavia RGB-LEDejä. Käytettävissä tilanilmaisimina, ilmoitusvaloina tai koristevalotehosteina.

Valitse väri värinäytteen **Esiasetetut värit** -rivillä tai **Punainen**, **Vihreä** ja **Sininen** -liukusäätimillä.
**Lisäasetukset** avaa numerokentät samoille kolmelle arvolle.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Virta | LEDin ohjausvirta, 0–31 | 10 |
| LED-tila | Kytke LED päälle tai pois | Pois |
| Punainen / Vihreä / Sininen | Yksittäiset värikanavien arvot, 0–255 | Johdettu solmun numerosta |

### Ilmaisinanturi-moduuli

Muuttaa solmusi liike- tai oviantureiden hälytysjärjestelmäksi. Kun GPIO-nasta havaitsee tilamuutoksen (liike havaittu, ovi avattu), solmu lähettää hälytysviestin meshin yli.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Ilmaisinanturi käytössä | Kytke ilmaisinanturi päälle. Sen on oltava päällä myös solmuissa, jotka vastaanottavat sen hälytyksiä tai piirtävät sen lokia | Pois |
| Valvottava GPIO-nasta | Anturiin kytketty GPIO-nasta. 0 poistaa moduulin käytöstä | 0 |
| Pienin aika ilmaisulähetysten välillä | Pienin aika hälytyslähetysten välillä | 0, jonka laiteohjelmisto tulkitsee 1 tunniksi (12 tunniksi Router-rooleissa) |
| Nimi | Mukautettu nimi tälle anturille, käytetään sen viesteissä | Tyhjä |
| Lähetä kello | Sisällytä kello-merkki hälytyksiin | Pois |
| Tilalähetyksen väli | Kuinka usein anturin tila lähetetään, havaittiinpa mitään tai ei. **Ei asetettu** lähettää vain havaitessaan | Ei asetettu |
| Laukaisutyyppi | Miten nastan tila vastaa ilmaisutapahtumaa: **Korkea**, **Matala**, **Nouseva reuna**, **Laskeva reuna**, **Molemmat reunat, korkea** tai **Molemmat reunat, matala** | Korkea |
| Käytä sisäistä vetovastusta | Kytke nastan sisäinen pull-up-vastus päälle | Pois |

### Henkilölaskuri-moduuli (Paxcounter)

Henkilölaskuri, joka käyttää Wi-Fi- ja BLE-koettelupyyntöjä. Laskee lähellä olevia laitteita kuuntelemalla passiivisesti koettelupyyntöjä, joita puhelimet ja kannettavat lähettävät verkkoja etsiessään. Saatavilla vain ESP32-laitteissa. Määrät ovat suuntaa antavia, koska yksi henkilö voi kantaa useita laitteita, joten moduuli sopii jalankulkuliikenteen arviointiin esimerkiksi retkeilyreittien alkupisteissä tai tapahtumapaikoilla.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| BLE-kynnys (dBm) | Sama raja BLE-mainoksille | 0, jonka laiteohjelmisto tulkitsee −80 dBm:ksi |
| Henkilölaskuri käytössä | Kytke henkilölaskenta päälle. Wi-Fi ja Bluetooth on molemmat oltava solmussa pois päältä, jotta se toimii | Pois |
| Päivitysväli | Kuinka usein määrät raportoidaan | — |
| WiFi-kynnys (dBm) | Ohita Wi-Fi-koettelut, jotka ovat tätä heikompia, jotta kaukaiset laitteet eivät laske mukaan | 0, jonka laiteohjelmisto tulkitsee −80 dBm:ksi |

### Tilaviesti-moduuli

Tilaviestillä ei ole moduulinäyttöä. Se muokataan solmun identiteetin muiden asetusten yhteydessä kohdassa [Asetukset — Radio ja käyttäjä](settings-radio-user#käyttäjäprofiili).

### Mesh Beacon -moduuli

Lähettää kutsun meshiisi ja vastaanottaa kutsuja muilta. Merkintä näkyy vain solmuissa, joissa on laiteohjelmisto 2.8.0 tai uudempi. Katso [Paikallinen mesh-haku](discovery) koko ohjeesta.

### TAK-moduuli

Team Awareness Kit -integraatio yhteensopivuutta varten ATAK- ja WinTAK-sovellusten kanssa. Merkintä on nimetty **TAK (ATAK)**. Kaksi ehtoa täytyy täyttyä ennen kuin se näkyy moduuliluettelossa: solmussa on laiteohjelmisto 2.8.0 tai uudempi, ja sen **Laiterooli** kohdassa **Asetukset → Laitemääritys → Laite** on asetettu arvoon **TAK** tai **TAK Tracker**. Katso [TAK-integraatio](tak) yksityiskohtaisesta asennuksesta ja käytöstä.

## Ylläpito

### Etähallinta

Etähallinta muuttaa toisen solmun asetuksia meshin yli. Kohdesolmun on listattava omistajan julkinen avain yhtenä **Ylläpitäjäavain**-merkinnöistään, asetettuna sen **Asetukset → Suojaus**-näytössä.

1. Napauta solmuluettelossa kohdesolmua avataksesi sen tietonäytön.
2. Napauta **Ylläpito**-kortissa **Etähallinta**. Sovellus muodostaa ensin istunnon solmun kanssa ja näyttää *Muodostetaan etähallintaistuntoa…*, ja avaa sitten solmun **Asetukset**-näytön.
3. Muokkaa asetuksia.
4. Napauta **Tallenna** tai **Tallenna ja käynnistä uudelleen**. Muutokset lähetetään meshin yli.

### Laitetoiminnot

**Asetukset → Ylläpito** sisältää kertaluonteisia toimintoja, joista jokainen vaatii vahvistusikkunan:

| Toiminto | Mitä se tekee |
|---|---|
| Aseta aika | Lähettää puhelimesi kellon solmulle |
| Käynnistä uudelleen | Käynnistää solmun uudelleen |
| Käynnistä DFU-tilaan | Käynnistää nRF52-solmun uudelleen sen käynnistyslataajaan, jossa se pysyy poissa meshistä, kunnes uusi laiteohjelmisto on ladattu tai se nollataan. Käynnistyslataaja 2.6.0 ja uudemmat käynnistävät asennetun laiteohjelmiston 6 minuutin kuluttua ilman päivitystoimintaa. Näkyy vain nRF52-solmuille |
| Sammuta | Sammuttaa solmun |
| Tehdasasetusten palautus | Palauttaa kaikki asetukset tehdasoletuksiin |
| NodeDB-nollaus | Tyhjentää solmutietokannan. Tässä ikkunassa on **Säilytetäänkö suosikit?** -kytkin |

> ⚠️ **Varoitus:** Tehdasasetusten palautus poistaa kaikki asetukset, kanavat ja avaimet, eikä sitä voi perua. Ennen nollausta käytä **Vie asetukset** -toimintoa solmun asetusten tallentamiseen ja Suojaus-näytön **Varmuuskopioi avaimet** -toimintoa sen avainten tallentamiseen, jotta voit palauttaa molemmat myöhemmin.

### Varmuuskopio ja palautus

**Asetukset → Varmuuskopio ja palautus** kirjoittaa yhdistetyn solmun koko kokoonpanon tiedostoon **Vie asetukset** -toiminnolla ja lukee tallennetun tiedoston takaisin **Tuo asetukset** -toiminnolla. Liikenteenhallinnan asetukset viedään, mutta niitä ei oteta käyttöön tuonnissa. Vie ennen tehdasasetusten palautusta tai kopioidaksesi yhden solmun asetukset toiselle. Osio näytetään vain omalle solmullesi, ei etähallinnan kautta.

Sama osio varmuuskopioi myös sovelluksen omat tiedot tälle solmulle: sen viestit ja solmut sellaisina kuin ne on tallennettu sovellukseen, ei solmun asetuksia.

- **Varmuuskopioi sovelluksen tiedot** tallentaa nämä tiedot tiedostoon, jonka nimessä on solmu ja päivämäärä. Se sisältää myös retket kuvineen, muistetut suunnittelijan tulokset, laitehistorian, tallennetut etenemisalueet, tuodut karttatasot sekä avustajan keskustelut ja muistin. Palautus lisää ne eikä poista muita (suunnittelijan tulosluettelo ja saman laitteen historia otetaan varmuuskopiosta). Ladatut kartat, maasto, rakennukset ja mallit eivät kuulu siihen.
- **Palauta sovelluksen tiedot** korvaa tämän solmun viestit ja solmut sovelluksessa varmuuskopiolla vahvistuksen jälkeen. Se hyväksyy vain vahingoittumattoman varmuuskopion, joka on tehty samalla tietokantaversiolla olevalla sovelluksella. Palautus astuu voimaan, kun käynnistät sovelluksen uudelleen ja yhdistät solmuun uudelleen.

Molemmat katkaisevat ensin solmun yhteyden kysyttyään, ja ne toimivat yhdistetyn solmun tiedoilla. Kun solmua ei ole yhdistetty, ne toimivat viimeksi yhdistetyn solmun tiedoilla. Ne pysyvät pois käytöstä, rivillä *Yhdistä ensin radioon. Sovelluksen tietoja ei ole vielä varmuuskopioitavaksi tai palautettavaksi.*, kunnes sovellus on tallentanut jollekin solmulle tietoja.

### Lisäasetukset

**Asetukset → Lisäasetukset** kokoaa työkalut, jotka lukevat tai kirjoittavat paikallista tilaa. Myös tämä näytetään vain omalle solmulle: **Laiteohjelmiston päivitys** OTA-yhteensopivassa laitteistossa, **Tyhjennä solmutietokanta**, **TAK-palvelin**, **Paikallinen mesh-haku** ja **Virheenjäljityspaneeli**.

#### Tyhjennä solmutietokanta

Karsii solmuja solmutietokannastasi — sovelluksen kopiosta *ja* solmun omasta, joten kyseessä ei ole pelkkä näytön siivous. Kaksi suodatinta yhdistyvät eivätkä toimi erikseen; näyttö kuvaa sen muodossa *Valinnat yhdistyvät*.

- **Siivoa solmut, joita on viimeksi nähty yli N päivää sitten** — käytetään aina. Liukusäädin kulkee 7 päivästä 365 päivään ja alkaa arvosta 30. Kun **Siivoa vain tuntemattomat solmut** on päällä, sen alaraja laskee arvoon 0.
- **Siivoa vain tuntemattomat solmut** — rajaa saman poiston solmuihin, jotka eivät koskaan lähettäneet käyttäjätietojaan. Ikärajoitus on yhä voimassa tämän lisäksi.

Näyttö listaa poistettavaksi merkityt solmut suodattimia muuttaessasi. **Tyhjennä nyt** suorittaa poiston vielä yhden vahvistuksen jälkeen, eikä sitä voi perua. Suosikkisolmuja, ohitettuja solmuja ja solmuja, joilla on julkinen avain ja joista on kuultu viimeisen seitsemän päivän aikana, ei poisteta suodattimista riippumatta — siksi poistettavien luettelo voi olla lyhyempi kuin odotat.

#### Virheenjäljityspaneeli

Avaa **Paketit**- ja **Sovelluslokit**-välilehdet diagnostiikkatulosteiden katseluun, suodattamiseen ja vientiin. Katso [Virheenjäljityslokit](debug-logs) koko ohjeesta.

### Sovelluksen asetukset

**Sovellus**-osio **Asetukset**-näytössä määrittää sovelluksen eikä solmua, ja se näkyy vain, kun oma solmu on valittuna. Siinä on järjestyksessä:

- **Salli analytiikka ja kaatumisraportit.** — valitse tai hylkää diagnostiikka. Vain Google Play -versio.
- **Anna puhelimen sijainti meshille** — jaa tämän puhelimen sijainti, kun solmulla ei ole GPS-kiintopistettä. Se vaatii tarkan sijainnin: jos likimääräinen sijainti on sallittu, kytkeminen päälle pyytää tarkan sijainnin.
  Kun puhelin on paikallaan, sen GPS lepää: kolmen peräkkäisen kiintopisteen jälkeen samalla alueella, solmun sijaintitarkkuudella, sovellus lopettaa sijainnin pyytämisen, kunnes puhelin liikkuu, ja solmu lähettää edelleen viimeisen sijainnin. GPS pysyy päällä, kun mikään kanava ei jaa sijaintia, täydellä tarkkuudella, Lost and Found -roolissa tai puhelimessa, jossa ei ole liiketunnistinta.
- **Kompakti koodaus kyrillisille merkeille** — miten nimien näköisiä merkkejä käsitellään.
- **Kieli**, **Teema** ja **Yksiköt**. Vaaleiden, tummien ja dynaamisten teemojen lisäksi **Teema**-valinnassa on kaksi **mustavalkoista teemaa** (vaalea: valkoinen tausta ja tumma teksti, tumma: musta tausta ja vaalea teksti). Niissä koko sovelluksen sisäpuoli on harmaan sävyissä, mukaan lukien signaali, kaaviot, solmujen värit ja kartta. Valintaikkunat ja valikot voivat yhä näyttää muutamia värejä. **Yksiköt** on metrinen, imperiaalinen tai järjestelmän mukainen, ja se on kohta, johon [Yksiköt ja kieli](units-and-locale) ohjaa.
- **Näytä viestien täydet aikaleimat**.
- **Laitteen tietokannan välimuistin raja**, joka asettaa, kuinka paljon historiaa säilytetään.
- **Vie kantamatestipaketit**, **Vie kaikki paketit** ja **Vie solmutietokanta**.
- **Solmun ulkoasu** — kuinka paljon yksityiskohtia solmuluettelon jokainen rivi näyttää.
- **Wi-Fi-määritys mPWRD-OS:lle** — katso [Yhteydet](connections).
- **Viestisuodatin** — piilottaa saapuvat viestit, jotka sisältävät luettelemasi sanat. Ilman sanoja se ei tee mitään.
- **Järjestelmän tekoäly** — näkyy vain alueilla, joilla sovelluksen toiminnot ovat saatavilla; katso [Sovelluksen toiminnot](app-functions).

**Oikeudet**-osio on **Sovellus**-osion yläpuolella, jotta käyttäjä, joka ohitti oikeuden perehdytyksessä, pääsee takaisin siihen. **Tiedot** on sen alapuolella, ja siinä ovat **Näytä esittely**, **Sovelluksen ilmoitukset**, **Järjestelmän asetukset**, **Tietoja**, sovelluksen versio sekä **Chirpy Hop**, juoksupeli. **Ohje ja dokumentaatio** päättää näytön.

### Tietoja

**Asetukset → Tietoja** sisältää sovelluksen oman tunnuksen eikä solmun, kolmessa osiossa:

- **Mikä on MT_SW?** — lyhyt kuvaus projektista.
- **Sovellukset** — avautuu kohdalla **Tarvitsetko laitteen?**, kiertävä karuselli suosituista laitteista, joka linkittää ostopaikkaan. Se listaa myös GitHub-repositorion, käynnissä olevan sovellusversion ja **Kiitokset** (katso seuraava osio).
- **Projektin tiedot** — linkit verkkosivuille, tähän dokumentaatioon ja GNU GPL v3 -lisenssiin, jonka alla sovellus julkaistaan.

Alatunniste kertoo tekijänoikeuden ja sen, että sovellus on vapaa ohjelmisto ilman takuuta, jota saa jakaa eteenpäin samalla lisenssillä.

### Kiitokset

Avautuu kohdasta **Tietoja** ja listaa jokaisen avoimen lähdekoodin kirjaston, jonka sovellus sisältää, lisenssinsä kanssa. Lista luodaan käännösaikana AboutLibraries-työkalulla.

### Etähallinnan vianmääritys

- **„Solmuun ei saatu yhteyttä — yritä uudelleen tai siirry lähemmäs.“** Kohde voi olla kantaman ulkopuolella tai offline-tilassa, tai se ei listaa omistajan julkista avainta ylläpitäjäavaimenaan. Tarkista kohdesolmun **Ylläpitäjäavain**-merkinnät.
- **„Yhdistä radioon hallitaksesi etäsolmuja.“** Oma solmusi ei ole yhdistettynä. Yhdistä se uudelleen [Yhteydet](connections)-näytöltä.
- **Muutokset eivät tule voimaan** — jotkin asetukset vaativat uudelleenkäynnistyksen. Kokeile **Käynnistä uudelleen** -toimintoa tallennuksen jälkeen.

## Aiheeseen liittyvät

- [Asetukset — Radio ja käyttäjä](settings-radio-user) — solmun ja käyttäjäprofiilin perusasetukset
- [Moduulien määritysviite](https://meshtastic.org/docs/configuration/module) — yksityiskohtaiset moduulidokumentit osoitteessa meshtastic.org
- [UKK](https://meshtastic.org/docs/faq/) — yleisiä kysymyksiä osoitteessa meshtastic.org
