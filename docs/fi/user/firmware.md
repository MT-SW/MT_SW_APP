---
title: Laiteohjelmiston päivitykset
parent: Käyttöopas
nav_order: 13
last_updated: 2026-12-18
description: Update your node's firmware over Bluetooth, Wi-Fi, or USB — OTA process, version channels, pre-flight checks, and recovery.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Laiteohjelmiston päivitykset

Pidä mesh-solmusi ajan tasalla uusimman laiteohjelmiston kanssa, jotta saat uudet ominaisuudet, virheenkorjaukset ja tietoturvaparannukset.

## Päivitysten tarkistaminen

1. Avaa yhdistetyn solmun **Asetukset** ja napauta kohdassa **Lisäasetukset** kohtaa **Laiteohjelmiston päivitys**. Kohta näkyy vain solmuille, jotka tukevat OTA-päivitystä.
2. Näyttö avautuu kortilla radiollesi: sen kuva ja nimi, laiteohjelmisto, jota se käyttää, sekä se, miten valittu julkaisu vertautuu: **Ajan tasalla**, **Versio X on saatavilla** tai **Versio X on vanhempi kuin tämä laiteohjelmisto**, jos asennus vaihtaisi radion vanhempaan versioon. **Lisäasetukset** kortissa näyttää PlatformIO-kohteen ja arkkitehtuurin tukea varten.
3. Kortin alla valitse julkaisukanava. Valitun julkaisun muistiinpanot ovat **Päivitä**-painikkeen alla. Uudempi versio on heti ylimpänä ja oletuksena valittuna, myös MT_SW_FIRMWAREssa, ja julkaisun uudet kortit näkyvät luettelossa ilman sovelluksen päivitystä.

![Radiokortti, jossa päivitys on saatavilla](../../assets/screenshots/firmware_radio_card.png)

Sovellus kertoo myös, kun yhdistetty solmu on jäljessä uusimmasta vakaasta julkaisusta. Välilehti **Yhdistä** näyttää kortin **Laiteohjelmiston päivitys saatavilla**, jossa on asennettu ja vakaa versio, ja ilmoitus kertoo saman kerran solmua ja julkaisua kohden. Sen painike lukee **Päivitä**, kun sovellus voi päivittää solmun nykyisen yhteyden kautta, ja avaa laiteohjelmiston päivitysnäytön niin, että vakaa julkaisu on valittuna. Se lukee **Avaa MT_SW_APP-flasher**, kun sovellus ei voi.

## Päivitystavat

Laiteohjelmiston päivitysnäyttö valitsee tavan solmun yhteydestä. Sen **Päivitä**-painikkeessa on tavan kuvake: Bluetooth, Wi-Fi tai USB.

| Yhteys | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Verkko | — | Wi-Fi OTA | — |
| USB | USB-tiedostosiirto | — | USB-tiedostosiirto |

Jos taulukossa ei ole tapaa, näyttö kertoo, ettei tämä yhteys tue laiteohjelmiston päivityksiä. Yhdistä toisella tavalla tai käytä [Web-flasheria](https://flasher.meshtastic.org).

### OTA (Over-The-Air) Bluetoothin kautta

Yleisin päivitystapa Android-käyttäjille:

> ⚠️ **Varoitus:** Laiteohjelmiston päivityksen keskeyttäminen voi jättää solmun käynnistymättä. Pidä puhelin tai tietokone lähellä ja molemmat laitteet päällä, kunnes päivitys on valmis.

1. Varmista, että solmu on yhdistetty Bluetoothilla.
2. Siirry laiteohjelmiston päivitysnäyttöön.
3. Valitse **Vakaa**, **Alfa**, **Nightly** tai **Paikallinen tiedosto** ja valitse haluamasi laiteohjelmistoversio.
4. Tarkista **Ennen päivitystä varmista, että:** -luettelo painikkeen yläpuolella: radio on ladattu tai kytketty virtaan, puhelin tai tietokone pysyy lähellä sitä, ja sovellus pysyy auki, kunnes päivitys on valmis. Wi-Fi-yhteydessä toinen rivi kuuluu „puhelin tai tietokone ja laite ovat samassa verkossa”, USB-yhteydessä „kaapeli pysyy kytkettynä”.
5. Napauta **Päivitä**. Päivitys alkaa heti. Kun **Poista laite päivityksen aikana** on päällä, **Poistetaanko ja päivitetäänkö?** kysyy ensin. Kohdassa **Paikallinen tiedosto** painike lukee **Valitse paikallinen tiedosto** ja avaa tiedostonvalitsimen.
6. Odota, että päivitys valmistuu. Näyttö kertoo vaiheen, jossa se on: **Valmistellaan radiota**, **Lähetetään laiteohjelmistoa**, sitten **Käynnistetään radio uudelleen**. Kun sovellus puhuu radiolle, **Yksityiskohdat** näyttää, mitä se tekee juuri nyt.

![Päivityksen luettelo Päivitä-painikkeen yläpuolella](../../assets/screenshots/firmware_checklist.png)

![Laiteohjelmiston lähetys, siirron edistyminen näkyy](../../assets/screenshots/firmware_sending.png)

Kun päivitys lataa, käsittelee, lähettää tai tarkistaa, näyttö pysyy päällä. Päivityksen aikana, käynnistyslataajan tarkistus mukaan lukien, järjestelmän takaisin-painike tai ele ja yläpalkin nuoli kysyvät **Pysäytetäänkö päivitys?** kanssa **Pysäytä** ja **Jatka**. Solmu, joka on kesken päivityksen, pysyy päivitystilassa, kunnes viet päivityksen loppuun tai palautat sen. Voit myös napauttaa **Pelaa Chirpy Hopia**, joka on lyhyt juoksupeli: napauta hypätäksesi, pyyhkäise alas kyykistyäksesi. Päivityksen edistyminen pysyy näkyvissä pelin yläpuolella, ja takaisin palaa päivitysnäyttöön. Kun päivitys päättyy tai epäonnistuu, peli pysähtyy ja tarjoaa **Takaisin päivitykseen**. Parhaan pisteesi tallennetaan tähän laitteeseen.

![Laiteohjelmisto tarkistaa päivityksiä](../../assets/screenshots/firmware_checking.png)

Osa piirilevyistä toimitetaan käynnistyslataajalla, joka ei pysty ottamaan Bluetooth-päivitystä vastaan. Niille näyttö näyttää ennen aloitusta varoituskortin, ja levylle on vihje, jos sellainen on. **Älä näytä tätä laitetta uudelleen** piilottaa sen tälle solmulle. Kun vakio nRF-käynnistyslataaja rajoittaa siirron nopeutta, näyttö kertoo siitä siirron aikana ja uudelleen onnistumisnäytöllä, ja siinä on linkki Meshtastic nRF52 Bootloaderiin, joka nopeuttaa Bluetooth-päivityksiä huomattavasti.

#### Poista laite päivityksen aikana

Missä sovellus sen tarjoaa, kytkin **Poista laite päivityksen aikana** näkyy päivityspainikkeen yläpuolella. Se on päivityskohtainen valinta, eikä sitä muisteta.

| Tapa | Mitä poistaminen tekee |
|---|---|
| BLE / Wi-Fi OTA | Palauttaa laitteen tehdasasetuksiin, kun päivitys on vahvistettu. Kaikki asetukset ja Bluetooth-parit poistetaan. |
| USB | Tyhjentää laitteen flashin kokonaan ja asentaa sitten valitun laiteohjelmiston alusta. |

Sitä ei tarjota paikalliselle laiteohjelmistotiedostolle eikä palautuspäivityksen aikana. USB-poisto suoritetaan alla olevan huoltojakson mukaan (Android ja työpöytä). USB:n kautta sitä tarjotaan vain nRF52- ja RP2040-solmuille, ja kun sovellus ei voi poistaa laitetta turvallisesti, kytkin näkyy harmaana syyn kanssa. Sen jälkeen laite pitää ottaa uudelleen käyttöön ja parittaa uudelleen.

### Tuntematon laitteisto: tyypin valinta

Kun sovellus ei pysty tunnistamaan laitteistoa (kotitekoinen piirilevy / PRIVATE_HW, tai portti tai laite valittiin ilman yhteyttä), päivitysnäyttö näyttää painikkeet **ESP32**, **nRF52** ja **RP2040**. Valinta määrittää, mitä asentajaa käytetään, ja sen jälkeen valitset oman tiedostosi. Tyyppi, jota ei voi flashata nykyisen yhteyden kautta, on harmaana. Kaikki versiot (kaapeli, missä järjestelmä sen tukee). Ilman yhteyttä painikkeet näkyvät vasta, kun valitset **Ei luettelossa (DIY tai muu)** mallilistan lopusta. Kysymys ja tuo kohta näkyvät vain paikallisen tiedoston kanssa, koska tällaiselle levylle ei ole mitään ladattavaa.

### ESP32 Bluetoothilla ilman yhteyttä sovellukseen

Toimiva ESP32, joka ei ole yhdistetty sovellukseen, voidaan valita Bluetooth-laiteluettelosta (välilehti „Muu laite”), antaa sen malli ja flashata tiedostolla. Sovellus lähettää sitten laitteelle OTA-tilan komennon suoraan ja kirjoittaa tiedoston Bluetoothin yli.

Se toimii vain, jos laitteessa on jo OTA-osio (tämä riippuu siitä, miten se asennettiin, eikä sovellus voi muuttaa sitä). Ilman sitä laite hylkää pyynnön eikä mitään muuta. Se ei toimi myöskään laitteella, jossa hallittu tila on päällä. Jos OTA-osiota ei ole, yhdistä laite kaapelilla ja tee täysi asennus sovelluksessa (tehdas- / täysi tiedosto, myös oma täysi tiedostosi jakelustamme). Täysi asennus poistaa asetukset, kanavat ja avaimet, joten tallenna ensin varmuuskopio tiedoistasi. Sen jälkeen OTA-osio on paikallaan.

### OTA Wi-Fi:n kautta (verkkoon yhdistetty ESP32)

Kun ESP32-solmu on yhdistetty verkon eikä Bluetoothin kautta, sovellus tarjoaa **Wi-Fi OTA**:n, joka työntää saman päivityksen TCP:n kautta:

1. Yhdistä solmuun verkon kautta (katso [Yhteydet](connections)).
2. Avaa laiteohjelmiston päivitysnäyttö ja valitse versio.
3. Napauta **Päivitä**. Pidä solmu ja puhelin tai tietokone samassa verkossa koko siirron ajan.

Wi-Fi OTA asentaa ESP32-sovelluskuvan, eli `.bin`-tiedoston, eikä USB-päivityksen käyttämää `.uf2`-tiedostoa. Sovellus valitsee oikean tiedoston julkaisusta puolestasi.

#### Ensimmäinen kerta ESP32:lla MT_SW-laiteohjelmistolla: täysi tiedosto (`-full.bin`)

Päivitys langattomasti (OTA) tästä sovelluksesta toimii ESP32:lla vasta, kun olet flashannut kerran erikoisen täyden tiedoston (`-full.bin`).

- Flashaa tiedosto verkkosivulta: alkuperäisellä web-flasherilla tai toisella. Sen flashaaminen tästä sovelluksesta ei toimi.
- **Varoitus:** tiedosto poistaa laitteen kaikki asetukset. Tee ensin asetusten varmuuskopio, flashaa sitten tiedosto ja palauta asetukset.
- Sen jälkeen jokainen seuraava päivitys Wi-Fi:n kautta toimii tästä sovelluksesta.
- Jos olet jo flashannut alkuperäisen laiteohjelmiston web-flasherilla ja käyttänyt tyhjennysvaihtoehtoa, olet valmis ja voit päivittää heti.
- Jos tarvitset `-full.bin`-tiedoston laitteellesi, kysy MT_SW-tiimiltä ja kerro, mikä laitteisto sinulla on.

Sama tieto näkyy laiteohjelmiston päivitysnäytössä, kun valitset ESP32:lle **Paikallinen tiedosto**.

### ESP32 USB:n kautta (Android ja työpöytä)

**Valinta ja työkalut:** „Ohjelmistopäivitys” tai „Täysi asennus”; lisäasetukset ovat vaihteen takana.

**ESP32-työkalut (Android ja työpöytä).** Automaattinen asetusten varmuuskopio ennen flashausta (voidaan kytkeä pois), tarkistus, että tiedosto mahtuu osioon, koko muistin varmuuskopio tiedostoon, sirutiedot ja sarjamonitori. Ei kokeiltu laitteella. Varmuuskopiot sisältävät laitteen avaimet, älä jaa niitä.

**Muut ESP32 USB-asetukset.** ESP32-vaihteen takana: pakattu lähetys (oletuksena päällä), nopeus jopa 921600, valmiit osoitteet lisätiedostoille ja muistin tyhjennys vahvistuksella. Flashin koko luetaan sirusta. Ei kokeiltu laitteella.

**Puhdas asennus julkaisusta USB:n kautta.** Kun täysi asennus on päällä, sovellus lataa laitteen .factory.bin-tiedoston itse. Ei kokeiltu laitteella.

Yhdistä laite kaapelilla ja yhdistä siihen USB:n kautta. Tavallinen sovellustiedosto kirjoittaa vain sovelluksen. Tehdas- ja täydet tiedostot vaativat valinnan „Täysi asennus”. Lisäasetustila sallii osoitteen, lisää tiedostoja, flashin tyhjentämisen (vain täysi asennus) ja nopeamman kirjoituksen. iPhone ja iPad eivät salli tätä.

### USB-päivitys sovelluksessa

Kun nRF52- tai RP2040-solmu on yhdistetty **USB/sarjaliitännän** kautta (ei Bluetoothilla), laiteohjelmiston päivitysnäyttö tarjoaa **USB-tiedostosiirron**. Sovellus käynnistää laitteen uudelleen päivitystilaan ja näyttää **Päivitä USB:n kautta** -vaiheet numeroituina: ensimmäinen, radion asettaminen päivitystilaan, on jo tehty, ja **Valitse asema** pyytää laitteen aseman, jonne sovellus kirjoittaa `.uf2`-tiedoston. Työpöydällä tämä vaihe lukee **Tallenna laiteohjelmisto** ja tallentaa tiedoston tiedostonvalitsimen kautta. Tämä vaihtoehto näkyy vain USB/sarjayhteydellä. Bluetoothilla sitä ei ole, eikä ESP32-solmuilla ole USB-päivityspolkua sovelluksessa.

![Päivitys USB:n kautta numeroituina vaiheina, näin työpöytä ne näyttää](../../assets/screenshots/firmware_usb_steps.png)

Web-sovellus tekee saman päivityksen Web Serialin kautta: se käynnistää solmun uudelleen DFU-tilaan ja tallentaa `.uf2`-tiedoston selaimen tallennusikkunan kautta. Valitse siinä solmun DFU-asema. Jos selaimessa ei ole tallennusikkunaa, tiedosto tulee latauksena, ja päivitys valmistuu vasta, kun kopioit sen tuohon asemaan. Se on ainoa päivitys, jonka web-sovellus tarjoaa. Bluetooth-päivitykset ja ESP32-solmut vaativat Android- tai työpöytäsovelluksen tai [Web-flasherin](https://flasher.meshtastic.org). Julkaisulistan lataaminen toimii vain sivustoilla, jotka laiteohjelmiston palvelin sallii, joten itse ylläpidetty kopio web-sovelluksesta päivittää paikallisesta tiedostosta.

Valmistajan nRF-käynnistyslataaja, joka toimitetaan `.zip`-tiedostona (esim. RAK WisBlock RAK4631), ei voi kopioida asemalle. Käytä sovelluksen käynnistyslataajan päivitystä tai flashaa `.zip` sarjaportin DFU-työkalulla, kuten `adafruit-nrfutil`. Käynnistyslataaja, joka toimitetaan tiedostona `update-....uf2`, **voidaan** asentaa kopioimalla se asemalle, ja juuri näin sovelluksen oma käynnistyslataajan päivitys toimii. Sovellus näyttää vihjeen, kun pelkkä sarjaportin reitti on käytössä.

### Tehdastyhjennys ja käynnistyslataajan päivitys

USB/sarjayhteydellä nRF52- ja RP2040-laitteet voidaan tyhjentää osana päivitystä. Tämä on **Poista laite päivityksen aikana** -valinta, joka kuvattiin aiemmin tällä sivulla. nRF52-laitteille on lisäksi tarjolla **Päivitä käynnistyslataaja**, kun laudalle on julkaistu päivitetty käynnistyslataaja. RP2040-laitteissa ei ole Adafruit-käynnistyslataajaa, joten niillä sitä ei koskaan näy. Päivitys asentaa [Meshtastic nRF52 Bootloaderin](https://github.com/meshtastic/nRF52_Bootloader) julkaisun, joka on nimetty kortilla.

Molemmat toimivat Androidilla ja työpöydällä (työpöydällä valitset laitteen aseman kansion). iPhonessa ja iPadissa niitä ei ole. Käytä niissä tietokoneella [Web-flasheria](https://flasher.meshtastic.org).

Valitse laiteohjelmistoversio ennen kumpaakin: sovellus piilottaa molemmat, kunnes julkaisu on valittu, koska laiteohjelmisto asennetaan uudelleen laitteen tyhjentämisen tai uuden käynnistyslataajan kirjoittamisen jälkeen.

Sekä USB-tyhjennys että käynnistyslataajan päivitys kirjoittavat kaksi tiedostoa peräkkäin, joten sinua pyydetään valitsemaan laitteen päivitysasema kahdesti: kerran tyhjennys- tai käynnistyslataajakuvalle ja sitten uudelleen laiteohjelmistolle. Jokainen vaihe näyttää numeroidut vaiheensa. Tyhjennys alkaa heti, kun napautat **Valitse asema** ja valitset aseman. Käynnistyslataajan päivitys näyttää ensin asennetun ja uusimman version, eikä mitään kirjoiteta ennen kuin napautat **Asenna käynnistyslataaja**. **Ohita** asentaa laiteohjelmiston uudelleen ilman sitä.

Sovellus lukee `INFO_UF2.TXT`-tiedoston valitsemastasi asemasta varmistaakseen, että se on oikea laitteen päivitysasema, ja tunnistaa piirilevyn ennen kirjoittamista.

Käynnistyslataajan päivityksessä sovellus lukee myös asennetun käynnistyslataajan version tiedostosta `INFO_UF2.TXT` ja näyttää sen uusimman julkaisun vieressä ennen kirjoittamista. Kun käynnissä oleva laiteohjelmisto ei ilmoita käynnistyslataajaansa, asennettu versio näkyy vasta, kun laite on käynnistynyt uudelleen päivitystilaan. Jos versiot täsmäävät, käynnistyslataaja jätetään ennalleen: napauta **Seuraava** asentaaksesi laiteohjelmiston uudelleen. Muuten valitse **Asenna käynnistyslataaja** kirjoittaaksesi sen tai **Ohita** asentaaksesi laiteohjelmiston muuttamatta sitä.

![Asennettu ja uusin käynnistyslataaja ennen kuin mitään kirjoitetaan](../../assets/screenshots/firmware_bootloader_review.png)

nRF52:lla sovelluksen täytyy tietää jo ennen aloitusta, mitä Bluetooth-pinoa laite käyttää, koska käynnistyslataajaa ei voi lukea ennen kuin laite on käynnistynyt uudelleen. Jos se ei voi varmistaa pinoa, se kieltäytyy tyhjentämästä ja ohjaa [Web-flasheriin](https://flasher.meshtastic.org). Web-flasherissa väärän Bluetooth-pinon valinta voi jättää solmun palautettavaksi vain laitteistoohjelmoijalla.

Kun asema on luettavissa, nRF52-laitteen tyhjennystapa riippuu sen käynnistyslataajasta:

- **Uudemmat käynnistyslataajat tyhjentävät itsensä.** Käynnistyslataaja, joka ilmoittaa tehdastyhjennyksen tuen tiedostossa `INFO_UF2.TXT` (OTAFIX 2.4 ja uudemmat), ottaa yhden, laudasta riippumattoman tyhjennystiedoston. Käynnistyslataaja poistaa asetuksesi, kanavasi, avaimesi ja tallennetun solmuluettelon itse, jättää asennetun laiteohjelmiston paikalleen ja palaa päivitysasemana sekunnin tai parin kuluttua laiteohjelmistotiedostoa varten. Tällä polulla ei ole Bluetooth-pinovalintaa, jonka voisi tehdä väärin.
- **Vanhemmat käynnistyslataajat tarvitsevat Bluetooth-pinokohtaisen tyhjennyksen.** Näillä sovellus kirjoittaa pienen tyhjennysohjelman, joka vastaa laitteesi Bluetooth-pinoa, ja käynnistää sen sarjaportin kautta. Jos asema ilmoittaa odotettua muun pinon, sovellus kieltäytyy arvaamasta.

Sovellus valitsee polun sen mukaan, mitä asema ilmoittaa. Et valitse sitä itse.

Kuten Bluetoothin yli, **Päivitä käynnistyslataaja** kysyy, mikä käynnistyslataaja asennetaan (katso alla), ja mitä palautetaan: **oma .uf2-tiedosto** tai virallinen julkaisu, joka kirjoitetaan vain, kun valitset sen, varoituksen jälkeen.

### Käynnistyslataajan versio ja päivitys Bluetoothin kautta

nRF52-solmu, jonka laiteohjelmisto ilmoittaa käynnistyslataajansa version, näyttää sen käynnin aikana. Laiteohjelmiston näytön laitekortissa on sitten rivi **Käynnistyslataaja**, jonka vieressä on uusin julkaisu, missä tahansa yhteydessä. Kaikki ennen versiota 2.6.0 olevat käynnistyslataajat ilmoittavat saman arvon, joten ne näkyvät **Käynnistyslataaja: vanhempi kuin 2.6.0**. Solmu, joka ei ilmoita versiota, ei näytä riviä.

Näyttö tarjoaa **Päivitä käynnistyslataaja** Bluetoothin kautta, kun kaikki nämä pitävät paikkansa:

- solmu on yhdistetty Bluetoothilla

Painikkeen napauttamisen jälkeen valitset, **minkä käynnistyslataajan** asennat:

- **Uusin versio** (oletus). Jos laitteella on se jo, mitään ei kirjoiteta.
- **Muu versio**, myös vanhemmat, julkaisulistasta, joka luetaan internetistä; lataus tarkistetaan tarkistussummalla.
- **Oma käynnistyslataajatiedosto**: `.zip` Bluetoothin yli, `.uf2` USB:n yli.

Viimeksi ladattu käynnistyslataajapaketti jää sovellukseen: saman voi asentaa uudelleen ilman internetiä, ja viimeisimmän latauksen versiolista pysyy käytettävissä. Alkuperäinen laiteohjelmisto ladataan silti internetistä.

Päivitysnäytössä **Tallennetut käynnistyslataajat** säilyttää paketit enintään viidelle mallille (yksi versio mallia kohden) paikkoihin ilman internetiä. Tallennettu paketti käytetään automaattisesti. Kun uudempi versio ilmestyy, **Päivitä** lataa sen tallennetuille malleille, **Korvaa** vaihtaa mallin toiseen ja **Poista** vapauttaa paikan. Tuo oma laiteohjelmistotiedostosi.

Tallentaessa valitset **mallin ja version**. Kun uudempi ilmestyy, päivitysnäyttö kysyy, ladataanko se kaikille tallennetuille malleille, yhdelle vai ei nyt. **Käynnistyslataaja käsin** (kotitekoinen nRF52-piirilevy tai sellainen, jolla ei ole tunnettua mallia) antaa valita mallin ja version, ladata kerran tai tallentaa sen, ja asentaa sen omalla laiteohjelmistotiedostollasi. Mallin nimeä ei tarkisteta silloin: väärä valinta voi tehdä laitteesta käyttökelvottoman.

**nRF kaapelilla** (Android ja työpöytä): nRF52-laitteella, joka on yhdistetty tai valittu luettelosta, päivitysnäyttö tarjoaa **Päivitä käynnistyslataaja** ja **Tyhjennä** (vain tyhjennys tai tyhjennys ja laiteohjelmiston asennus). Sovellus käynnistää laitteen uudelleen päivitystilaan itse (yhdistettynä tai portti­luettelosta valittuna). Jos asemaa ei ilmesty, paina RESET kahdesti. Valitse sitten asema. Bluetoothin yli käynnistyslataaja voidaan asentaa myös laitteelle, joka on valittu ilman yhteyttä (**Päivitä käynnistyslataaja**).

**nRF52-tyhjennys Bluetoothin yli (kaikki versiot).** **Tyhjennä**-painike toimii myös Bluetoothin yli, myös iPhonessa ja iPadissa ja ilman internetiä: sovellus lähettää oman pienen ohjelmansa, joka poistaa asetukset, kanavat, avaimet, solmuluettelon ja parit nRF52840:llä, ja asentaa sitten laiteohjelmiston tai jättää laitteen päivitystilaan. Käynnistyslataajaan ei kosketa; ulkoista muistia ei tyhjennetä. Ennen mitä tahansa tyhjennystä (kaapelilla myös) sovellus kysyy uudelleen, ja sinun on valittava ruutu. Ei kokeiltu laitteella.

Päivitys: laitteen uudelleenkäynnistystä aseman kirjoituksen aikana ei enää ilmoiteta virheenä; vihje irrottaa USB käynnistyslataajan päivityksen aikana. Ilmanlaatu: VOC- ja NOx-indeksit.

Enintään 5 virallista laiteohjelmistojulkaisua voi tallentaa kenttäkäyttöön päivitysnäytön vaihteen alle. Kaapelilla sovellus tarjoaa laiteohjelmiston asentamisen käynnistyslataajan jälkeen.

Tyhjennystiedostot tallennetaan käynnistyslataajien kanssa vaihteen alle.

Näytössä on yksi **Päivitä käynnistyslataaja** -painike. Mallin ja version valinta käsin avautuu sen ikkunasta (heti Bluetoothin yli). **Tyhjennä** on harmaana, kun sitä ei voi käyttää.

Bluetoothin yli **Päivitä käynnistyslataaja** -painike käynnistää laitteen uudelleen päivitystilaan itse (kaikki versiot).

Tallennetut käynnistyslataajat avautuvat päivitysnäytön yläpalkin **vaihteesta**, millä tahansa laitteella (myös ESP32) tai ilman laitetta.

**Varoitus:** väärä, vaurioitunut tai vanhempi käynnistyslataaja voi tehdä laitteesta pysyvästi käyttökelvottoman. Toinen versio tai oma tiedosto vaatii valinnan „Ymmärrän riskin”. Sovellus ei voi tarkistaa, sopiiko oma tiedostosi piirilevylle.

Sovellus kysyy myös, mikä asennetaan käynnistyslataajan jälkeen: **oma OTA-.zip-tiedosto** tai alkuperäinen julkaisu. Alkuperäinen asennetaan vain, kun valitset sen, varoituksen jälkeen, että muu laiteohjelmisto (esim. MT_SW_FIRMWARE) menettäisi joitakin toimintoja. Kun laitteella on virallisia uudempi laiteohjelmisto, tarjolla on vain oma tiedosto.

Irrota USB-kaapeli ennen aloittamista. Kun kaapeli on kiinni, uusi käynnistyslataaja nousee päivitysasemana eikä Bluetoothin kautta, eikä sovellus voi lähettää laiteohjelmistoa.

Sovellus lähettää uuden käynnistyslataajan Bluetoothin yli ja asentaa sitten tiedostosi tai alkuperäisen julkaisun, koska käynnistyslataajan kirjoittaminen tyhjentää sen. Koko päivitys kestää noin 10 minuuttia. Sen jälkeen **Käynnistyslataaja**-rivi näyttää uusimman julkaisun.

Ennen kirjoittamista sovellus tarkistaa latauksen ja lukee piirilevyn nimen käynnistyslataajasta. Jos paketti ei läpäise tarkistusta, mitään ei kirjoiteta. Bluetoothin yli päivitys toimii vain käynnistyslataajalla, joka käyttää Legacy DFU:ta. Muilla päivitys pysähtyy, mitään ei kirjoiteta, ja sovellus yrittää palauttaa solmun laiteohjelmistoonsa. Jos se jää päivitystilaan, katso [Päivitys jumissa](#päivitys-jumissa). Jos käynnistyslataaja nimeää toisen piirilevyn tai ei nimeä mitään, mitään ei kirjoiteta ja solmu käynnistyy uudelleen laiteohjelmistoonsa.

Solmun, joka ei palaa Bluetoothiin käynnistyslataajan kirjoittamisen jälkeen, voi viedä loppuun kummin tahansa tavoin: asenna laiteohjelmisto sen päivitysasemalta USB:n kautta tai irrota se, nollaa ja käytä **Jatka laiteohjelmiston päivitystä** -toimintoa välilehdellä **Yhdistä**.

### Mitä nRF52-käynnistyslataaja tekee

Meshtastic nRF52 Bootloaderin versio 2.6.0 ja uudemmat tekevät seuraavaa, kun päivitysasema on ylhäällä.

- **Varmuuskopio.** `CURRENT.UF2` asemalla on kopio asennetusta laiteohjelmistosta. Kopioi se pois varmuuskopioksi tai takaisin asemalle laiteohjelmiston asentamiseksi uudelleen.
- **Näyttö.** Solmussa, jossa on näyttö, otsikko lukee BOOTLOADER, ERASE, WRONG FILE tai NO FIRMWARE, ja edistymispalkki näyttää kopioinnin.
- **Vikaraportti.** Vian jälkeen käynnistyslataaja kirjaa sen kerran, ja sovellus näyttää **Käynnistyslataaja ilmoitti vian:** arvoineen `id`, `pc` ja `info` ensimmäisellä kerralla, kun se lukee aseman USB-päivityksen aikana.
- **Väärä tiedosto.** Laiteohjelmistotiedosto, jota piirilevy ei voi ottaa vastaan, hylätään: WRONG FILE.
- **Keskeytynyt kopiointi.** Jos kaapeli irtoaa kopioinnin aikana, solmussa ei ole laiteohjelmistoa. Kytke se uudelleen ja kopioi laiteohjelmisto vielä kerran.
- **Lepotila.** Kuuden minuutin kuluttua ilman päivitystoimintaa solmu, jossa on laiteohjelmisto, käynnistää sen. Solmu ilman laiteohjelmistoa odottaa edelleen.
- **Yhden painikkeen piirilevyt.** T1000-E:ssä ja MeshTracker X1:ssä ei ole nollauspainiketta. Pidä painiketta pohjassa noin 3 sekuntia solmun käynnistyessä siirtyäksesi päivitystilaan. Poista asema tietokoneesta poistuaksesi kopioimatta tiedostoa. Sovelluksen USB-päivitys ei tarvitse painiketta.

### Muut flashaustavat

Palautusta varten tai kun OTA ja sovelluksen USB eivät ole käytettävissä:
- Käytä [Meshtastic Web-flasheria](https://flasher.meshtastic.org)
- Tai [Meshtastic CLI -työkalua](https://meshtastic.org/docs/getting-started/flashing-firmware) työpöydällä

## Versiokanavat

| Kanava | Kuvaus |
|---------|-------------|
| Vakaa | Suositellaan useimmille käyttäjille; testatut julkaisut |
| Alfa | Esijulkaisut; voivat sisältää virheitä |
| Paikallinen tiedosto | Flashaa itse valitsemasi laiteohjelmistotiedosto ladatun julkaisun sijaan. Painike lukee **Valitse paikallinen tiedosto**, ja sovellus pyytää vahvistamaan tiedoston nimen ennen flashausta |

## Esipäivityksen tarkistuslista

Ennen päivittämistä:
- [ ] Akku yli 50 %, suositellaan. Sovellus itse kieltäytyy aloittamasta päivitystä vain, kun solmu ilmoittaa 10 % tai vähemmän
- [ ] Vakaa yhteys sillä tavalla, jolla päivität: Bluetooth, Wi-Fi tai USB
- [ ] Kirjaa nykyiset asetukset (ne voivat palautua suurten versiomuutosten yhteydessä)
- [ ] Tarkista julkaisutiedot rikkovien muutosten varalta
- [ ] Päivitä MT_SW-sovellus itse ennen laiteohjelmistopäivitystä tai sen rinnalla, jotta yhteensopivuus säilyy

## Päivityksen jälkeen

Kun laiteohjelmisto on kirjoitettu, sovellus tarkistaa päivityksen ja odottaa, että laite palaa verkkoon:

![Radio käynnistyy uudelleen, ja sovellus odottaa sen yhdistymistä](../../assets/screenshots/firmware_verifying.png)

Kun päivitys onnistuu:
- Solmu käynnistyy uudelleen automaattisesti
- Bluetooth-yhteys muodostuu uudelleen
- Tarkista, että asetuksesi ovat tallessa
- Vahvista uusi versio laitekortista laiteohjelmiston päivitysnäytön yläosassa — se näkyy myös solmun tietosivulla ja Yhteydet-näytössä

![Laiteohjelmiston päivitys onnistui](../../assets/screenshots/firmware_success.png)

## Vianmääritys

### Päivitys jumissa

Jos päivitys näyttää jumiutuneen:
- Anna sille hetki. Kirjoitettuaan kuvan sovellus odottaa enintään **60 sekuntia**, että solmu palaa ja ilmoittaa uuden versionsa, joten tauko vahvistusvaiheessa on odotettua.
- Jos se on yhä jumissa tuon jälkeen, katkaise solmusta virta ja käynnistä se uudelleen.
- Yritä päivitystä uudelleen.

Viesti **Vahvistus aikakatkaistiin. Laite ei yhdistynyt ajoissa uudelleen.** tarkoittaa, että kuva kirjoitettiin, mutta solmu ei palannut tuon ajan kuluessa. **Yritä uudelleen** odottaa solmua uudelleen kirjoittamatta mitään, ja **Valmis** poistuu näytöstä. Jos solmu ei yhä palaa, katkaise siitä virta, avaa sitten laiteohjelmiston päivitysnäyttö uudelleen ja tarkista versio radiokortilta ennen kuin ajat päivityksen uudelleen.

### Päivitys ei valmistunut

Kun päivitys pysähtyy, näyttöön tulee **Päivitys ei valmistunut** ja ohje, mitä seuraavaksi tehdään. Jos ainoa selitys on tekninen virhe, se kertoo, että päivitys pysähtyi ennen valmistumista, ja **Yksityiskohdat** näyttää virheen. **Yritä uudelleen** tarkistaa solmun uudelleen. Kun Bluetooth-päivitys jätti solmun odottamaan päivitystilassa, näyttö tarjoaa sen sijaan palautuspäivityksen.

![Laiteohjelmiston päivitysvirhe](../../assets/screenshots/firmware_error.png)

### Radio ei mennyt päivitystilaan

nRF52-radio, jossa on käynnistyslataaja vanhempi kuin 2.6.0, käynnistyy usein suoraan takaisin laiteohjelmistoonsa, kun Bluetooth-päivitys pyytää sitä odottamaan päivitystilassa. Näyttö kertoo tämän, kun kaikki nämä pitävät paikkansa: radio otti vastaan Bluetooth-päivityksen uudelleenkäynnistyspyynnön, mikään haku ei sitten löytänyt sitä päivitystilasta, sen käynnistyslataaja on vanhempi kuin 2.6.0 tai ilmoittamaton, ja sovelluksella on uudempi käynnistyslataaja kyseiselle piirilevylle. Päivitä käynnistyslataaja USB:n kautta ja yritä Bluetooth-päivitystä uudelleen: Androidilla yhdistä radio sovellukseen kaapelilla ja napauta **Päivitä käynnistyslataaja** kohdassa **Laiteohjelmistopäivitykset**; tietokoneella seuraa ohjetta [Päivitä nRF52-käynnistyslataaja](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), jonka **Lue lisää** avaa. Jos käynnistyslataaja on jo ajan tasalla, unohda radio puhelimen Bluetooth-asetuksista, pari se uudelleen ja yritä uudelleen: vanhentunut pari voi myös estää sitä menemästä päivitystilaan.

### Radio ei käynnisty päivityksen jälkeen

Bluetooth-päivitys, joka pysähtyy kesken, voi jättää solmun odottamaan käynnistyslataajatilassa. Kun sovellus on yhteydetön, välilehdelle **Yhdistä** ilmestyy silloin kortti **Viimeistele päivitys**, jossa on solmun nimi. Napauta **Jatka laiteohjelmiston päivitystä** ja pidä solmu lähellä, jotta sovellus voi flashata sen uudelleen, tai sulje kortti, jos päivitystä ei voi viedä loppuun puhelimelta.

Jos sovellus kertoi, ettei Bluetooth-päivitystä voitu viedä loppuun, noudata sen ohjetta: yhdistä solmu USB:llä ja tallenna laiteohjelmisto sen päivitysasemalle. Myös sarjaportin DFU-työkalu, kuten `adafruit-nrfutil`, toimii tietokoneelta. Vakio nRF-käynnistyslataaja ei pysty luotettavasti viemään keskeytynyttä ilmaisen päivityksen loppuun.

Meshtastic nRF52 Bootloaderilla 2.6.0 ja uudemmilla keskeytynyt Bluetooth-päivitys voi alkaa alusta, ja missä solmu odottaa, riippuu sen virrasta:

- Akulla se odottaa Bluetooth-päivitystä, joten **Jatka laiteohjelmiston päivitystä** voi tavoittaa sen.
- Kytkettynä tietokoneeseen se näyttää NO FIRMWARE ja nousee päivitysasemana eikä Bluetoothin kautta. Kopioi piirilevysi laiteohjelmiston `.uf2` asemalle tai käytä [Web-flasheria](https://flasher.meshtastic.org). Irrota solmu, jotta jatkat Bluetoothin yli. Sovelluksen USB-päivitys ei voi käynnistyä tässä tilassa.

Muuten, jos solmu ei käynnisty:
1. Kokeile yhdistää USB:llä tietokoneeseen
2. Käytä web-flasheria palautus- / DFU-tilassa
3. Flashaa tunnetusti toimiva laiteohjelmistoversio
4. Tarkista alkuperäisen projektin Discord palautusohjeista kyseiselle laitteelle

### Yhteensopivuusvaroitukset

Yhdistäessä sovellus vertaa solmun laiteohjelmistoa kahteen rajaan ja reagoi kumpaankin eri tavalla:

| Laiteohjelmistoversio | Mitä näet | Mitä tapahtuu |
|---|---|---|
| Alle **2.3.15** | **Laiteohjelmiston päivitys vaaditaan.** | Sovellus katkaisee yhteyden solmuun. Se ei toimi näin vanhaa laiteohjelmistoa vastaan. |
| **2.3.15** alkaen, mutta ei **2.5.14** | **Laiteohjelmiston päivitys vaaditaan** | Solmu pysyy yhdistettynä, mutta ikkuna estää muun sovelluksen käytön, kunnes laiteohjelmisto on päivitetty. Se nimeää asennetun, vähimmäis- ja uusimman vakaan version. **Päivitä laiteohjelmisto** avaa laiteohjelmiston päivitysnäytön; **Katkaise yhteys** katkaisee solmun. |
| **2.5.14** tai uudempi | Ei mitään | — |

Versiomerkkijonoa, jota sovellus ei osaa lukea, ei pidetä liian vanhana, joten hetkellinen lukuvirhe ei katkaise toimivaa solmua.

## Aiheeseen liittyvää

- [Yhteydet](connections) — uudelleenyhdistäminen laiteohjelmistopäivityksen jälkeen
- [Laiteohjelmiston flashausopas](https://meshtastic.org/docs/getting-started/flashing-firmware) — täydellinen flashausopas meshtastic.orgissa
- [Tuetut laitteet](https://meshtastic.org/docs/hardware/devices) — tarkista laiteohjelmiston yhteensopivuus laitteittain
- [UKK](https://meshtastic.org/docs/faq/) — yleisimmät kysymykset meshtastic.orgissa
