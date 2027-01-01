---
title: Yhteydet
parent: Käyttöopas
nav_order: 2
last_updated: 2027-01-01
description: Connect your phone, desktop or browser to a mesh node over Bluetooth, USB, TCP/IP or WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Yhteydet

MT_SW tukee useita siirtotapoja, joilla puhelin tai tietokone voi viestiä solmun kanssa.

## Bluetooth (BLE)

Bluetooth Low Energy on oletus ja yleisin yhteystapa Androidilla.

### Radion parilliminen

1. Kytke solmu päälle. Useimmat solmut mainostavat itseään Bluetoothin kautta heti käynnistyttyään, joten parilliseen tilaan ei tarvitse siirtyä. Solmut, joissa on värillinen kosketusnäyttö, toimitetaan Bluetooth pois päältä, joten kytke se ensin päälle solmun omasta näytön valikosta.
2. Avaa sovellus ja siirry välilehdelle **Yhdistä**.
3. Napauta **Hae Bluetooth-laitteita**. Lähellä olevat mesh-solmut ilmestyvät luetteloon.
4. Valitse solmu luettelosta.
5. Android pyytää parilliskoodin. Jos solmussa on näyttö, se näyttää kuusinumeroisen PIN-koodin. Kirjoita se Androidin ikkunaan. Jos solmussa ei ole näyttöä, PIN-koodi on `123456`.

![Bluetooth-laitteiden haku, luettelossa löydetty solmu](../../assets/screenshots/connections_bluetooth_scan.png)

### Yhdistäminen QR-koodilla tai NFC-tunnisteella

Osassa solmuista on yhdistyskoodi, joka on painettu tarraan tai näkyy solmun näytöllä. Skannaa se puhelimen kameralla tai avaa välilehden **Yhdistä** kelluva painike, napauta **Skannaa yhdistyskoodin QR-koodi** ja osoita koodiin. Sama painike hyväksyy myös linkin, joka on liitetty URL-osoitteena. Koodi voi tulla myös NFC-tunnisteesta: pidä puhelin tunnisteen päällä, jossa on linkin muoto `meshtastic://meshtastic/connections`, tai valitse ensin painikkeesta **Skannaa yhdistyskoodi NFC:llä**. Sovellus kysyy, halutaanko yhdistää, ja näyttää solmun osoitteen sekä parilliskoodin, jos koodissa sellainen on. Napauta **Yhdistä**, niin sovellus kopioi PIN-koodin ja parilliuttaa laitteen. Androidiin 16 asti sovellus syöttää PIN-koodin itse, ja jos Android ei sitä hyväksy, parilliikkuna kysyy sitä. Androidilla 17 parilliikkuna kysyy koodin, ja liität sen itse. MT_SW-valinta: jos olet kytkenyt tuontivalikon päälle yläpalkissa (Asetukset, MT_SW-ominaisuudet), sama valikko on välilehden **Yhdistä** yläosan plus-painike kelluvan painikkeen sijaan. iPhonella ja iPadilla valikko skannaa kameralla (iOS pyytää kameran käyttöluvan) tai ottaa linkin URL-osoitteena. NFC-tunnisteet eivät ole siellä käytettävissä.

Skannattu koodi, joka ei ole mesh-yhdistyskoodi, tai jonka osoitetta sovellus ei voi käyttää, näyttää viestin „Tämä koodi ei ole mesh-yhdistyskoodi.” eikä yhdistä mihinkään. Verkko-osoite tarvitsee isäntänimen ja USB-osoite portin nimen. Koodin PIN-koodi, joka ei ole kuusinumeroinen luku väliltä 100000–999999 (eli ei alussa nollaa), jätetään huomiotta, ja parilliuksessa se kysytään tavalliseen tapaan.

Luodaksesi yhteyskoodin yhdistämäsi solmun puolesta, napauta yhteyskortissa **Tulosta tarra**. Se tulostaa yhteystarran Niimbot D110- tai B1-tarrakirjoittimella samalla tavalla kuin [kontakti tulostetaan nimilappuna](nodes#printing-a-name-tag). Koodin vieressä näkyvät solmun nimet SCAN TO CONNECT -nauhan alla jokaisessa tarran pituudessa. Alarivi kertoo, miten skannaus yhdistää (Bluetooth, Wi-Fi tai Ethernet, ja jos koodissa on PIN, myös "PIN"), ja lisää solmun tunnuksen sinne, mihin se mahtuu. B1-kortissa solmun tunnus on omalla rivillään, ja B1:n 70 mm:n tarrassa lyhyen nimen alla kerrotaan, miten skannaus yhdistää, solmun tunnus on alareunan nauhassa. Painike näkyy Android-puhelimessa, jossa on Bluetooth, Bluetoothin tai verkon kautta yhdistetylle solmulle; USB-yhteydessä ei ole koodia jaettavaksi.

> 🔒 **Turvallisuus:** Kun solmu on yhdistetty Bluetoothilla ja parittuu kiinteällä PIN-koodilla väliltä 100000–999999, koodi sisältää tämän PIN-koodin, ja kuka tahansa, joka skannaa tarran, voi parittua solmun kanssa. Poista **Sisällytä parilliskoodi** tulostuslomakkeesta, jos haluat tulostaa pelkän osoitteen. PIN-koodia ei koskaan tulosteta tekstinä, eikä sovellus aseta tai muuta sitä. Verkon kautta yhdistetty solmu tai solmu, joka parittuu satunnaisella PIN-koodilla tai ilman sitä, saa koodin ilman PIN-koodia.

Jos haluat vaihtaa parilliustavan tai kytkeä Bluetoothin päälle solmulle, jossa se on pois päältä, avaa **Asetukset → Laitteen asetukset → Bluetooth**. Katso [Asetukset — Radio ja käyttäjä](settings-radio-user). Lisätietoja on meshtastic.orgin sivulla [Bluetooth-asetukset](https://meshtastic.org/docs/configuration/radio/bluetooth).

Käytä siirtotavan valitsinta, eli yhteyskortin alla olevaa painikeriviä, vaihtaaksesi Bluetooth-, Verkko- ja USB-siirtotapojen välillä (kerrallaan on aktiivinen vain yksi):

![Yhteydet-näkymä, siirtotavan valitsin näyttää Bluetoothin, Verkon ja USB:n](../../assets/screenshots/connections_transport_filters.png)

Laitteistossa ilman Bluetooth LE -tukea valitsimesta puuttuu **Bluetooth**, ja laitteistossa ilman USB-isäntää valitsimesta puuttuu **USB**. Kun **Verkko** on ainoa jäljellä oleva siirtotapa, valitsin piilotetaan.

> 💡 **Vinkki:** Jos solmu ei näy, tarkista, ettei se ole jo yhdistettynä toiseen puhelimeen tai ettei se ole kantaman ulkopuolella.

Näyttö kertoo nimeltä, mikä sovelluksen puolella estää haun, ja mitä voit tehdä asialle:

| Mitä näet | Mitä se tarkoittaa |
|---|---|
| Kortti, joka pyytää **Lähellä olevat laitteet** -lupaa | Lupaa ei ole annettu. **Myönnä lupa** pyytää sitä. Kun Android lopettaa kysymisen, painike muuttuu **Avaa asetukset** -painikkeeksi. |
| **Bluetooth on pois päältä** | Sovitin on poistettu käytöstä — kortti avaa Bluetooth-asetukset. |
| **Bluetooth-haku vaatii myös sijaintipalvelut** | Vain Android 11 ja vanhemmat: lupa on annettu, mutta järjestelmän sijaintikytkin on pois päältä. |
| Ei korttia, ja otsikon alla lukee **Bluetooth-laitteita ei ole nähty** | Mikään puolella ei estä hakua. Solmu on kantaman ulkopuolella, pois päältä tai jo yhdistettynä muualle. |

Selitys on tuossa kortissa, ei hakupainikkeessa: jos olet kieltäytynyt kerran, napauttamalla **Hae Bluetooth-laitteita** Android kysyy lupaa uudelleen suoraan.

### Yhteyden tila

Välilehden **Yhdistä** kuvake navigointipalkissa näyttää yhteyden tilan värillä:

| Kuvake | Tila | Kuvaus |
|------|-------|-------------|
| 🟢 | Yhdistetty | Aktiivinen yhteys solmuun. Merkki näyttää käytössä olevan siirtotavan: Bluetooth, Wi-Fi tai USB |
| 🟠 | Yhdistetään | Yhdistetään, ladataan solmun asetuksia ja solmuluetteloa tai yhdistetään uudelleen pudotuksen jälkeen, ja seuraavaan yritykseen on laskuri |
| 🔴 | Ei yhteyttä | Ei aktiivista yhteyttä, tai sovellus lopetti yrittämisen virheen jälkeen. Yritä uudelleen napauttamalla **Yhdistä** |
| 🟡 | Laite nukkuu | Virransäästävä solmu katkaisi Bluetooth-yhteyden nukkuakseen. Sovellus odottaa, että se herää ja yhdistyy uudelleen, eikä yhdistämistä ole epäonnistunut |

Sovellus tuntee nämä neljä tilaa. „Laite nukkuu” on normaali tila virransäästöasetuksilla eikä vaadi toimenpiteitä.

Yhdistäessä tilailmaisin näyttää nykyisen tilan. Napauta **Lopeta yhdistäminen** keskeyttääksesi yrityksen:

![Yhdistymisen tila](../../assets/screenshots/connections_connecting.png)

Tilarivi kertoo käynnissä olevan vaiheen: yhdistetään radioon, sitten ladataan sen asetukset ja solmuluettelo. Vaihe, joka kestää alle puoli sekuntia, ohitetaan eikä näy välähdyksenä. Pudotuksen jälkeen laskuri kertoo, milloin seuraava yritys tehdään. **Odottaa yhteyttä** tarkoittaa, että sovelluksen jokin muu osa käyttää yhteyttä, esimerkiksi laiteohjelmiston päivitystä USB:n kautta; yhteys alkaa, kun se on valmis. Kun yritys epäonnistuu, sen alla oleva rivi kertoo syyn:

| Viesti | Mitä tehdä |
|---|---|
| Radiota ei löydy | Kytke solmu päälle ja tule lähemmäs. |
| Yhdistäminen ei onnistunut | Irrota solmu muista sovelluksista ja laitteista. Muuten tule lähemmäs tai unohda solmu Bluetooth-asetuksissa ja parita uudelleen. |
| Radio tarvitsee parilliuksen | Parita, kun järjestelmä kysyy, PIN-koodilla solmun näytöltä tai sen kiinteällä PIN-koodilla, jos sellainen on asetettu. |
| Radio katkaisi yhteyden | Yleensä parilliuksesta puuttuu: yritä uudelleen ja anna PIN-koodi, kun sitä kysytään. |
| Parilliminen epäonnistui | Tarkista PIN-koodi ja parita uudelleen. |
| Yhteys katkesi | Tule lähemmäs. Sovellus yrittää jatkuvasti uudelleen. |
| Bluetooth on pois päältä | Kytke se päälle. Androidilla 11 ja vanhemmilla viesti mainitsee myös sijaintipalvelut, joita haku siellä tarvitsee. |

Alustan oma virhetieto menee sovelluksen lokiin, ei kortille.

Kun yhteys on muodostettu, yhteyskortti näyttää solmun nimen ja laiteohjelmiston version, signaalin voimakkuuden Bluetoothin yli sekä LoRa-moduulin esiasetuksen ja alueen, esimerkiksi „Pitkä kantama – nopea · Yhdysvallat”. Solmu, jolla on omat modeemiasetukset, näyttää esiasetuksen sijasta **Mukautettu**. Napauta esiasetusriviä avataksesi LoRa-näytön.

Jos solmua ei ole vielä valittu, yhteyskortissa lukee **Laitetta ei ole valittu**. Paneeli, jossa ei ole mitään listattavaa, kertoo sen otsikon alla vihjeen kanssa:

| Paneeli | Mitä se näyttää |
|---|---|
| Bluetooth | **Bluetooth-laitteita ei ole nähty** ja „Varmista, että olet laitteen kantamalla.” Aloita haku otsikosta. |
| Verkko | **Verkkolaitteita ei ole nähty** ja „Varmista, että olet samassa verkossa kuin laite.” Näkyy vain, kun mitään ei ole löydetty ja **Viimeisimmät verkkolaitteet** on tyhjä. **Lisää laite käsin…** on sen alapuolella. |
| USB | **USB-laitteita ei havaittu** ja „Yhdistä laite USB-datakaapelilla käyttääksesi sarjaporttia.” Selaimessa **Sarjalaitteita ei ole lisätty**, ja ohjeena **Lisää sarjalaite…**. |

### Bluetoothin vianmääritys

- **Solmua ei löydy:** Kytke Bluetooth pois päältä ja takaisin päälle. Androidilla 11 ja vanhemmilla tarkista myös, että järjestelmän sijaintipalvelut ovat päällä. Nuo versiot eivät palauta hakutuloksia ilman niitä.
- **Bluetooth-haku ei käynnistynyt:** Yritä uudelleen, ja jos ongelma toistuu, kytke Bluetooth pois päältä ja takaisin päälle.
- **Yhteys katkeilee:** Tule lähemmäs solmua ja tarkista häiriölähteet.
- **Parilliminen epäonnistui tai ei valmistunut:** Tarkista, että **Lähellä olevat laitteet** -lupa on annettu, ja parita uudelleen.
- **Parilliminen hylättiin:** Unohda laite Androidin Bluetooth-asetuksista ja yritä uudelleen.
- **Vakaata yhteyttä ei saatu toistuvista yrityksistä huolimatta:** Sovellus lopetti yrittämisen kolmen epäonnistuneen kättelyn jälkeen. Solmu, joka epäonnistuu jatkuvasti, kaatuu yleensä uudelleenyhdistyksessä. Katkaise solmusta virta ja käynnistä se uudelleen, napauta sitten sitä välilehdellä **Yhdistä**, niin alkaa uusi yritys.

## USB-sarjayhteys

USB-yhteys on langallinen vaihtoehto, hyödyllinen työpöydällä tai silloin, kun Bluetooth ei ole käytettävissä.

### Asennus

1. Yhdistä solmu puhelimeesi USB-datakaapelilla. Pelkän latauksen kaapelit eivät kuljeta datalinjoja, eikä solmu sellaisella kaapelilla näy luettelossa koskaan.
2. Sovellus pyytää USB-lupaa. Napauta **Salli**.
3. Yhteys muodostetaan automaattisesti.

> ℹ️ **Huomio:** USB-yhteys vaatii Android-laitteissa OTG-tuen.

### USB:n vianmääritys

- **USB-lupa evätty:** Irrota solmu ja kytke se uudelleen. Android kysyy lupaa uudelleen yhdistäessä.
- **Solmua ei ole luettelossa:** Tarkista, että kaapeli siirtää dataa eikä vain virtaa, ja että puhelin tukee OTG:tä.

## TCP/IP (verkko)

Osa mesh-solmuista tukee Wi-Fi- tai Ethernet-yhteyttä, jolloin paikallisen verkon kautta voi muodostaa TCP-yhteyden. Vie solmu ensin verkkoosi. Yhdistä siihen Bluetoothin tai USB:n kautta, avaa **Asetukset → Laitteen asetukset → Verkko**, ja kohdassa **Wi-Fi-asetukset** kytke **WiFi käytössä** päälle ja anna **SSID** sekä **Salasana**. Verkkonäyttö näkyy vain solmuille, joiden laitteisto tukee Wi-Fi:tä tai Ethernetiä. Kun solmulla on osoite, palaa tänne ja yhdistä siihen verkon kautta.

### Yhdistäminen verkon kautta

1. Varmista, että solmu on samassa paikallisessa verkossa kuin puhelin tai tietokone.
2. Valitse välilehdellä **Yhdistä** siirtotavan valitsimesta **Verkko**.
3. Valitse solmu jollakin kahdesta tavasta:
   - **Hae verkkolaitteita**: kytke tämä päälle, jotta paikallisessa verkossa itseään mainostavat solmut löytyvät automaattisesti (mDNS / `_meshtastic._tcp`). Löydetyt laitteet näkyvät luettelossa, ja yhdistät napauttamalla yhtä niistä.
   - **Lisää laite käsin…**: anna solmun IP-osoite (tai isäntänimi) ja portti (oletus: `4403`), tai `ws://`- tai `wss://`-URL-osoite, jolla tavoitat solmun WebSocketin kautta (alla).
4. Aiemmin käytetyt verkko-osoitteet muistetaan kohdassa **Viimeisimmät verkkolaitteet**, jotta yhteyden voi muodostaa uudelleen (pidä painettuna poistaaksesi yhden).

### WebSocket

Solmu, jonka laiteohjelmisto tarjoaa WebSocket-puhelinliittymän, vastaa osoitteessa `/api/v1/ws`. Julkaistu laiteohjelmisto ei vielä tarjoa sitä. Anna sen osoite URL-muodossa, kuten `ws://192.168.1.50` tai `wss://meshtastic.local:9443`. Polku on oletuksena `/api/v1/ws`, ja portti kirjoitetaan URL-osoitteeseen, joten porttikenttää ei käytetä. Solmuissa on itse allekirjoitettu varmenne, jota sovellus ei luota, joten Androidilla ja työpöydällä yhdistä `ws://`-osoitteella.

Jos solmulla ei ole mitään osoitteessa `/api/v1/ws`, sovellus kertoo, ettei sen laiteohjelmisto vielä tue WebSocket-yhteyksiä, ja neuvoo päivittämään laiteohjelmiston tai yhdistämään TCP:n kautta. Jos yhteys evätään jostain muusta syystä, tai osoitteen polku on eri, sovellus neuvoo tarkistamaan, että polku on `/api/v1/ws` ja että solmun laiteohjelmistossa on WebSocket-liittymä. Sovellus hylkää WebSocket-osoitteen portissa `4403`, joka on solmun TCP-liittymä, ja osoitteen, jonka järjestelmä ei sovi porttiin: `ws://` portissa `443` tai `9443`, joissa laiteohjelmisto tarjoaa TLS:n. Osoitteet, jotka eroavat vain skeeman tai isännän kirjainkoon suhteen, tai oletusportin (`80` `ws://`:lle, `443` `wss://`:lle) suhteen, ovat sama laite.

Verkkohaku käyttää mDNS:ää, joka toimii vain, kun sekä puhelin että solmu ovat samassa aliverkossa. Jos puhelin ei ole lainkaan Wi-Fi-verkossa, sovellus varoittaa, että verkkohaku ei välttämättä löydä mitään. Androidilla 17 ja uudemmilla sovellus tarvitsee **Paikallisen verkon lupa** -luvan, jotta se voi tavoittaa solmun omassa Wi-Fi-verkossa lainkaan, ei vain löytääkseen sen, joten osoitteen kirjoittaminen käsin ei kiertä evättyä lupaa. Myönnä lupa Verkko-paneelin kortista tai **Asetusten** kohdasta **Käyttöoikeudet**. Julkisessa osoitteessa oleva solmu tai VPN:n kautta tavoitettu solmu ei tarvitse lupaa.

### Milloin käyttää TCP:tä

- Solmu on samassa paikallisessa verkossa
- Testaus simuloidulla solmulla
- Ympäristöt, joissa Bluetoothissa on häiriöitä

### Wi-Fi-asennus mPWRD-OS:lle

**Asetukset → Wi-Fi-asennus mPWRD-OS:lle** on erillinen ja kapeampi työkalu. Se lähettää Wi-Fi-tunnukset Bluetoothin yli vain **mPWRD-OS**-laitteille niiden omalla protokollalla. Se ei määritä Wi-Fi:tä tavalliselle mesh-solmulle. Se on käytettävissä Androidilla, työpöydällä ja selaimessa.

1. Avaa näyttö ja odota, kun sovellus etsii Bluetoothilla, ja napauta sitten laitettasi luettelossa. Jokaisella rivillä näkyy laitteen nimi ja signaalin voimakkuus sekä sen Bluetooth-osoite, jos alusta sen kertoo (Android ja työpöytä Linuxilla). macOS:llä, iOS:llä ja selaimessa alusta piilottaa osoitteen, joten valitse nimen perusteella. Napauta **Hae uudelleen**, jos laitetta ei näy. Selaimessa **Valitse laite** avaa selaimen oman luettelon.
2. Linkki, joka nimeää laitteen osoitteella, näyttää ensin osoitteen sekä painikkeet **Yhdistä** ja **Peruuta**. Vertaa osoitetta laitteen osoitteeseen ja napauta sitten **Yhdistä**. Jos alusta ei kerro osoitteita, linkkiä ei voi käyttää: näyttö kertoo sen, ja valitset laitteen itse.
3. Napauta **Hae verkkoja** ja valitse verkko kohdasta **Käytettävissä olevat verkot**, tai kytke **Piilotettu verkko** päälle ja kirjoita nimi kenttään **Verkon nimi (SSID)**.
4. Anna **Salasana** ja napauta **Ota käyttöön**.
Kun laite liittyy verkkoon, näyttö näyttää **Laite yhdistetty** -tilan ja sen **IP-osoitteen** (**IP ei saatavilla**, jos laite ei sitä ilmoittanut), sekä kortin **Viimeistele laitteen asetukset**, jossa on oletuskirjautuminen ja painike **Avaa SSH-asiakas**. Kirjaudu SSH:lla vaihtaaksesi oletuskäyttäjätunnuksen ja salasanan.

Jos haku ilmoittaa **Verkkoja ei löytynyt** tai epäonnistuu kokonaan, tuo puhelin lähemmäs laitetta ja hae uudelleen. Jos tulee **Wi-Fi-asetusten käyttöönotto epäonnistui**, tarkista salasana ja yritä uudelleen.

## Ensimmäisen yhteyden jälkeen

Yhteyden muodostaminen ei tarkoita, että voi lähettää.

Tehdasasetuksilla solmulle ei ole asetettu LoRa-aluetta, eikä se lähetä, ennen kuin asetat sen. Kun yhdistät tällaisen solmun ensimmäistä kertaa, sovellus avaa ohjatun asennuksen, ja välilehdellä **Yhdistä** näkyy kortti **Aseta alueesi**, joka avaa asennuksen uudelleen. Asennus alkaa esittelyllä (**Seuraava**, tai **Ei nyt** poistuaksesi) ja vie sinut neljän valinnan läpi ennen yhteenvetoa:

1. **Alue.** Hae luettelosta alue, jolla olet. Sovellus ehdottaa kieli- ja aluenasetustesi mukaista; vahvista se tai valitse toinen. **Seuraava** pysyy pois käytöstä, kunnes alue on valittu.
2. **Esiasetus.** Modeemin esiasetus määrittää meshin kantaman ja nopeuden, ja kaikki meshissä käyttävät samaa. **Tallenna** kirjoittaa alueen ja esiasetuksen yhdessä. Laiteohjelmistossa vanhempi kuin 2.8 solmu käynnistyy uudelleen tallennuksen jälkeen, ja asennus jatkuu, kun yhteys palaa.
3. **Nimi.** Anna nimet, joita muut näkevät solmuluetteloissaan ja kartoillaan. Laiteohjelmistossa, joka sen tarjoaa, sivulla on myös **Tilaviesti**. **Tallenna** kirjoittaa nimet, ja **Ohita** siirtyy eteenpäin tallentamatta. Lisensoidut operaattorit ohittavat tämän sivun.
4. **Lähellä olevat meshit.** Solmulla, jossa on [Mesh-majakka](discovery#mesh-beacon) -moduuli, kytke **Kuuntele majakoita** päälle, jotta saat lähellä olevien meshien kutsut, ja napauta sitten sellaisen kohdalla **Liity** tai **Lisää kanava**, jonka olet kuullut.

Asennus kirjoittaa vain siihen solmuun, johon olet yhdistetty, ja vain niin kauan kuin yhteys pysyy. Jos suljet asennuksen, sovellus ei avaa sitä uudelleen tälle solmulle omin päin. Kun alue on asetettu, kortti ei enää näy. Asetukset-näytössä on oma solmu -rivi, jossa lukee **Aseta radio**, kunnes alue on asetettu, ja sen jälkeen **Muokkaa radioasetuksia**.

Kun alue on asetettu, välilehti varoittaa myös, jos solmu on vain vastaanottava: kortti **Lähetys on pois käytöstä** kertoo: „Tämä laite voi vastaanottaa, mutta ei lähetä mitään LoRa-verkossa.” Napauta sitä avataksesi LoRa-näytön ja kytkeäksesi **Lähetys käytössä** takaisin päälle. Asettamaton alue estää jo solmua lähettämästä, joten sovellus mainitsee sen ensin, eikä näytä lähetyskorttia, ennen kuin alue on asetettu.

Nämä kortit näkyvät vain solmulle, johon olet yhdistetty, kun se ei ole hallitussa tilassa ja sen asetukset ovat muokattavissa.

Lisätietoja on kohdassa [Asetukset — Radio ja käyttäjä](settings-radio-user#lora-kokoonpano).

### Läpinäkyvä tila

Läpinäkyvässä tilassa oleva solmu on radio toiselle ohjelmalle, kuten meshtasticd:lle. Se välittää raa'at LoRa-kehykset tuolle ohjelmalle eikä tee mitään muuta, joten viestit, sijainnit, solmupäivitykset ja etähallinta eivät toimi sovelluksesta.

Kun yhdistät solmuun, jossa läpinäkyvä tila on päällä, sovellus näyttää ilmoituksen kahdella vaihtoehdolla:

- **Sammuta** poistaa läpinäkyvän tilan ja jättää kaikki muut LoRa-asetukset ennalleen. Tämä lopettaa minkä tahansa isännän, joka käyttää solmua radionaan. Sovellus ilmoittaa onnistumisesta, kun solmu vahvistaa asetuksen olevan pois päältä. Jos solmu ilmoittaa edelleen päällä olevaksi tai ei vastaa, ilmoitus kertoo sen ja tarjoaa **Yritä uudelleen**.
- **Jätä päälle** sulkee ilmoituksen. Kortti **Läpinäkyvä tila on päällä** pysyy välilehdellä **Yhteydet** koko yhteyden ajan, ja napauttamalla sitä avaat ilmoituksen uudelleen. Ilmoitus tulee myös näkyviin, kun seuraavan kerran yhdistät solmuun.

Kun läpinäkyvä tila on päällä, viestikenttä korvataan rivillä, joka kertoo, että lähetys on pois käytöstä, ja uudelleenlähetys tai reaktio evätään samalla syyllä. Ilmoitukseen kirjoitettu vastaus evätään myös, ja ilmoitus kertoo syyn.

Voit muuttaa asetusta myös kohdassa **Asetukset → LoRa**, kortilla **Lisäasetukset**, sille solmulle, johon olet yhdistetty. Sen kytkeminen pois päältä vahvistetaan samalla tavalla: ilmoitus lukee asetuksen takaisin ja kertoo tuloksen. Päälle kytkeminen vahvistetaan myös: tallennus valmistuu, kun solmu ilmoittaa läpinäkyvän tilan päälle. Laiteohjelmisto, joka ei tue läpinäkyvää tilaa, jättää asetuksen huomiotta, ja tallennus kertoo siitä.

Kanavien korvaaminen linkistä tai QR-koodista tai kokoonpanotiedoston tuominen jättää läpinäkyvän tilan solmussa ennalleen.

## Mukautuvat ilmoitukset

Androidilla 16 ja uudemmilla **Asetuksissa** on rivi **Mukautuvat ilmoitukset** heti tietoosion yläpuolella (ilmoitusten hallinnan vieressä). Se laittaa tilapalkkiin ja palveluilmoitukseen yhden asian, jonka valitset:

- **Mesh-tila:** kaikki solmustasi — yhteys, kuinka monta solmua on verkossa, lukemattomat viestit, akku, käyttöaika, kanavan kuormitus ja ilmaisaika, liikenne (lähetetyt, vastaanotetut, virheelliset, kaksoiskappaleet, välitetyt), kohina ja laitteiston kuormitus: prosessori (CPU), RAM, flash, PSRAM ja Wi-Fi-signaalin voimakkuus (kaikki, mitä solmu ilmoittaa). Tilapalkki näyttää verkossa olevat solmut, esimerkiksi `5/12`.
- **Seuraa solmua:** valitun solmun akku, signaali, rooli, kanavan kuormitus ja ilmaisaika, liikenne sekä prosessorin ja muistin kuormitus (mitä solmu viimeksi lähetti), milloin sitä viimeksi kuultiin, sen hypyt ja etäisyys omasta solmustasi. Tilapalkki näyttää sen akun, tai kuinka kauan sitten sitä kuultiin, jos se ei ilmoita akkua. Valitse solmu luettelosta, jossa suosikit ovat ensin, sitten viimeksi kuullut, tai hae se nimellä.

Napauta riviä käynnistääksesi toisen, vaihtaaksesi toiseen tai lopettaaksesi. Vain yksi toimii kerrallaan, ja se on pois päältä, kunnes käynnistät sen. Solmun tiedoissa **Seuraa mukautuvissa ilmoituksissa** aloittaa seurannan suoraan kyseiselle solmulle.

Kun jokin on käynnissä, rivi kertoo, mitä se näyttää, ja siinä on painike **Lopeta**. Palveluilmoituksessa on myös toiminto **Lopeta mukautuvat ilmoitukset**. Kumpikin lopettaa sen ja jättää radion yhdistettynä. Ilmoitus palaa tavalliseen yhteystilaansa ja mesh-tilastoihin.

Katkennut yhteys pitää sen käynnissä ja näyttää yhteyden tilan, kunnes solmu palaa. Yhteyden katkaiseminen, solmun vaihtaminen tai seurattavan solmun poistaminen tai sivuuttaminen lopettaa sen. Jos rivi kertoo, että mukautuvat ilmoitukset on sovellukselle kytketty pois päältä, Android näyttää sen tavallisena ilmoituksena, kunnes sallit ne järjestelmäasetuksissa.

## Uudelleenyhdistämisen toiminta

Sovellus yhdistää uudelleen viimeksi valittuun solmuun käynnistyksessä. Voit vaihtaa siirtotapaa välilehdeltä **Yhdistä** milloin tahansa.

Solmu palvelee kerrallaan yhtä WebSocket-yhteyttä. Kun toinen sovellus ottaa sen („Toinen sovellus otti tämän radion WebSocket-yhteyden”), tai solmu sulkee yhteyden liian suuren viestin vuoksi, sovellus ei yhdistä itse uudelleen, vaikka verkko palaisi. Yhdistä uudelleen välilehdeltä **Yhdistä**, niin otat yhteyden takaisin.

Katkaise yhteys napauttamalla välilehden **Yhdistä** katkaisupainiketta:

![Yhteyden katkaiseminen solmusta](../../assets/screenshots/connections_disconnect.png)

## Pikaasetuslaatta

Androidilla voit lisätä pikaasetuksiin laatan **MT_SW_APP**: vedä ilmoitusvarjo alas, napauta muokkauspainiketta (kynä) ja vedä laatta paikalleen.

- **Yhdistetty** — laatta on päällä ja näyttää solmusi lyhyen nimen. Napauta sitä katkaistaksesi yhteyden, sama kuin välilehden **Yhdistä** katkaisupainike.
- **Yhdistetään** — laatta on päällä ja lukee „Yhdistetään”. Napauta peruuttaaksesi.
- **Ei yhteyttä** tai **Laite nukkuu** — laatta on pois päältä. Napauta yhdistääksesi uudelleen viimeksi valittuun solmuun.
- **Laitetta ei ole valittu** — napauta laattaa avataksesi välilehden **Yhdistä** ja valitaksesi solmun.

Yhteyden katkaiseminen unohtaa valitun solmun, joten katkaisun jälkeen laatta avaa välilehden **Yhdistä**. Jos Android ei anna sovelluksen yhdistää taustalla, laatta avaa sovelluksen, ja yhteys alkaa sieltä. Lukitulla puhelimella laatta pyytää avaamaan lukituksen ensin.

## Työpöydän yhteydet

Työpöydällä (Linux/macOS/Windows) sovellus tukee:
- **Bluetooth (BLE)** — Kable-kirjaston kautta; toimii macOS:llä, Linuxilla ja Windowsilla
- **USB-sarjayhteys** — ensisijainen langallinen yhteystapa
- **TCP/IP** — verkkoon kytketyille solmuille, tai [WebSocket](#websocket) `ws://`-URL-osoitteella

Katso alustakohtaiset tiedot ja pikanäppäimet kohdasta [Työpöytäsovellus](desktop).

## Verkkoyhteydet

Verkkosovellus tavoittaa radion selaimen omien Bluetooth- ja sarjaliittymien kautta sekä [WebSocketin](#websocket) yli verkossa, joten käytettävissä oleva riippuu selaimesta:

| Siirtotapa | Toimii selaimessa |
|---|---|
| Bluetooth | Chrome, Edge ja Opera Windowsilla, macOS:llä, ChromeOS:llä ja Androidilla. Chrome Linuxilla tarvitsee `chrome://flags/#enable-experimental-web-platform-features`. |
| USB-sarja | Chrome, Edge ja Opera tietokoneella. |
| Verkko | Jokainen selain solmulle, joka tarjoaa WebSocket-puhelinliittymän. Selain ei voi avata TCP-yhteyttä portissa `4403`. |

Valitsin näyttää vain ne siirtotavat, jotka tässä selaimessa ovat, ja kortti kertoo, mitä puuttuu ja mitkä selaimet sen tukevat. Firefoxissa ja Safarissa ei ole Bluetoothia eikä sarjaliittymää, joten niissä on tarjolla vain **Verkko**.

- **Bluetooth:** **Hae Bluetooth-laitteita** avaa selaimen laitevalitsimen. Solmun valitseminen siellä on valinta, ja sovellus yhdistää heti. Solmu, joka vaatii parilliuksen, pyytää järjestelmän kautta PIN-koodia, eli solmun näytöllä olevaa tai sen kiinteää PIN-koodia.
- **USB-sarja:** selain listaa vain portit, jotka olet sallinut tälle sivustolle, joten kytketty solmu ei ilmesty itsestään. **Lisää sarjalaite…** avaa selaimen porttivalitsimen, rajattuna USB-sarjapiireihin ja kortteihin, joita mesh-solmut käyttävät, ja yhdistää valitsemaasi porttiin. **Näytä kaikki sarjaportit…** avaa sen ilman rajausta. Tunnettu kortti näkyy nimellä, kuten RAK4631, ja muut portit sirunsa tai USB-tunnuksensa mukaan.
- **Verkko:** **Lisää laite käsin…** hyväksyy `ws://`- tai `wss://`-URL-osoitteen tai pelkän isäntänimen. Pelkkä isäntänimi portissa `443` tai `9443`, joissa laiteohjelmisto tarjoaa TLS:n, yhdistää `wss://`-osoitteella, ja portissa `80` `ws://`-osoitteella. Muissa porteissa se käyttää `wss://`-osoitetta, jos sivu itse avattiin `https://`-osoitteella, ja muuten `ws://`-osoitetta. meshtasticd:llä käytä porttia `9443`: sen tavallinen `HTTPPort` kuuntelee vain solmua itseään, ellei `HTTPBindAll` ole päällä. IPv6-osoite kirjoitetaan hakasulkeisiin, kuten `[fd00::1]`. Selaimessa ei ole verkkohakua. `wss://`-osoite tarvitsee ensin solmun varmenteen hyväksymisen: avaa välilehdessä `https://` ja solmun osoite sekä portti, kuten `https://192.168.1.50:9443`, ja hyväksy varoitus. Chrome kysyy lupaa paikalliseen verkkoon ensimmäisen kerran, kun `https://`-osoitteella avattu sivu tavoittaa solmun. Jotkin selaimet estävät `ws://`-osoitteen tällaiselta sivulta, joten käytä siellä `wss://`-osoitetta. Selain ei kerro sivulle, miksi WebSocket-yhteys epäonnistui, joten sovelluksen viesti luettelee, mitä tarkistaa sille osoitteelle, jota se yritti.

## Aiheeseen liittyvää

- [Aloitus](onboarding) — ensimmäisen käynnistyksen asennus ja luvat
- [Asetukset — Radio ja käyttäjä](settings-radio-user) — Bluetooth-, alue- ja verkkoasetukset
- [Viestit ja kanavat](messages-and-channels) — ensimmäisen viestin lähettäminen, kun solmu on yhdistetty
- [Solmut](nodes) — näe, kuka muu on meshissäsi
- [Työpöytäsovellus](desktop) — työpöytäkohtaiset yhteystiedot
- [Tuetut laitteet](https://meshtastic.org/docs/hardware/devices) — täysi luettelo yhteensopivista solmuista meshtastic.orgissa
