---
title: Asetukset — Radio ja käyttäjä
parent: Käyttöopas
nav_order: 7
last_updated: 2026-12-18
description: Configure your node hardware, LoRa presets, user profile, position sharing, power management, and security.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Asetukset — Radio ja käyttäjä

Määritä solmusi käyttäjätunnus, alue ja LoRa-parametrit, sijainnin ja virran toiminta, verkko- ja Bluetooth-yhteydet sekä turvallisuusasetukset.

## Miten nämä näytöt toimivat

Kaikki on **Asetukset**-näytöllä. **Käyttäjä**, **LoRa**, **Kanavat** ja **Turvallisuus** on listattu siellä suoraan kohdassa **Kokoonpano**. **Laite**, **Sijainti**, **Virta**, **Verkko**, **Näyttö** ja **Bluetooth** ovat yhden tason alempana, kohdassa **Asetukset → Laitekokoonpano**. **Verkko** näkyy vain solmuissa, joissa on Wi-Fi tai Ethernet, ja **Bluetooth** vain solmuissa, joissa on Bluetooth.

**Hae asetuksia** -kenttä **Asetukset**-näytön yläosassa löytää asetuksen nimen, kuvauksen tai siihen liittyvän hakusanan, kuten *ttl* kohdalle **Hyppyraja**. Tuloksen valitseminen avaa näytön, jolla asetus on, vierittää siihen ja korostaa sen hetkeksi. Kun ylläpidät etäsolmua, tuloksista jätetään pois tämän puhelimen omat sovellusasetukset.

Kun solmua ei ole yhdistetty, näytöt aukeavat silti ja näyttävät viimeksi omalta solmultasi luetut asetukset, rivin *Yhdistä radioon muuttaaksesi näitä asetuksia.* alla. Säätimet ovat pois käytöstä, kunnes solmu yhdistyy.

Asetukset käyttävät tavallisia asetussäätimiä — pudotusvalikoita, kytkimiä ja liukusäätimiä:

| Säädin | Kuvakaappaus |
|---------|------------|
| Pudotusvalikko | ![Pudotusvalikkoasetus, laajennettuna näyttämään vaihtoehdot](../../assets/screenshots/settings_dropdown.png) |
| Kytkin | ![Kytkinasetus päällä-asennossa](../../assets/screenshots/settings_switch.png) |
| Liukusäädin | ![Liukusäädin asetus, jonka nykyinen numeroarvo näkyy](../../assets/screenshots/settings_slider.png) |

## Käyttäjäasetukset

### Käyttäjäprofiili

Kohdassa **Asetukset → Käyttäjä**. Näytössä näkyvät myös vain luettavat **Solmutunnus** ja **Laitemalli**.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Lisensoitu radioamatööri (Ham) | Käytä, jos sinulla on radioamatöörilupa. Päälle kytkeminen tehdään vahvistusikkunan kautta, koska lisensoitu tila poistaa kanavien salausavaimet ja lähettää kaiken liikenteen selkotekstinä. Laiteohjelmassa, joka allekirjoittaa paketit, yhteenveto kertoo lisäksi, että allekirjoitettu NodeInfo sitoo kutsumerkkisi solmun avaimeen ilman, että se todistaa luvan olemassaolon, ja että allekirjoitus huomaa muutokset mutta ei tee liikenteestä yksityistä eikä estä toistoa. Omassa solmussasi kenttä **Pitkä nimi** nimetään uudelleen nimeksi **Kutsumerkki** (enintään 7 merkkiä), ja lisäksi tulee erillinen, valinnainen **Pitkä nimi**, joka liitetään kutsumerkin perään. Etähallinnassa kenttä pysyy nimellä **Pitkä nimi** | Pois |
| Pitkä nimi | Nimi, jonka solmusi lähettää. Enintään 24 tavua laiteohjelmassa 2.8 tai uudemmassa, ja 39 vanhemmassa. Muun solmun nimeäminen uudelleen vain tällä laitteella: katso [Näyttönimet](nodes#näyttönimet) | Laiteohjelman asettama |
| Lyhyt nimi | Enintään neljä merkkiä | Laiteohjelman asettama |
| Tilaviesti | Lyhyt, julkinen vapaatekstinen tila, jonka muut solmut näyttävät solmusi rinnalla, enintään 80 tavua, tyhjennetään kentän **✕**-merkillä. Solmu lähettää sen verkkoon, kun muutat sitä, ja uudelleen 12 tunnin välein. Vaatii laiteohjelman 2.7.20 tai uudemman; muuten kenttää ei ole | Tyhjä |
| Ei viestitettävissä | Merkitsee solmun valvomattomaksi tai infrastruktuuriksi, jolle ei pidä yrittää lähettää viestiä. Tämä sovellus näyttää sen kuvakkeella solmuluettelossa. Muuttamiseen tarvitaan laiteohjelma 2.6.9 tai uudempi | Pois |

### Muutosten käyttöönotto

Alatunniste ilmestyy heti, kun muutat jotain. **Hylkää** heittää muutoksen pois, ja toinen painike kirjoittaa sen solmuun: se lukee **Tallenna ja käynnistä uudelleen** näytöillä, joita laiteohjelma soveltaa uudelleenkäynnistyksellä — Sijainti, Verkko, Bluetooth, Turvallisuus ja useimmat moduulinäytöt — ja **Tallenna** kaikkialla muualla.

Tilaviesti tallennetaan samalla **Tallenna**-painikkeella, mutta se ei koskaan käynnistä solmua uudelleen. Kuten muu tämä näyttö, sitä voi muokata myös etäsolmulla, jota ylläpidät. Omalle solmullesi on pikakuvake, kun se on yhdistetty: paina solmua pitkään [solmuluettelossa](nodes.md) ja valitse **Päivitä tila**. Vanhemmalla laiteohjelmalla ja irrotetulla solmulla pikakuvaketta ei ole — kenttä itse on silti ainoa tapa päästä siihen.

## Laitekokoonpano

Kohdassa **Asetukset → Laitekokoonpano → Laite**. Nämä asetukset määrittävät solmun roolin verkossa ja sen paikallisen laitteiston toiminnan.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Painike-GPIO / Summeri-GPIO | Edistynyt: mihin nastoihin käyttäjän painike ja PWM-summeri on kytketty | 0 (kortin oletus) |
| Laiterooli | Solmun toiminta: **Client**, **Client Mute**, **Client Hidden**, **Client Base**, **Router**, **Router Late**, **Tracker**, **Sensor**, **TAK**, **TAK Tracker** tai **Lost and Found**. Valitun roolin kuvaus näkyy kentän alla. Kun valitset **Router** tai **Router Late**, avautuu ikkuna, jossa vahvistat lukeneesi laiterooli-ohjeet, ennen kuin **Hyväksy** tulee käyttöön | Client |
| Poista LED-sydämenlyönti käytöstä | Ohjaa vilkkuvaa tilavaloa. Nimestä huolimatta kytkin on päällä, kun LED vilkkuu | Päällä (LED vilkkuu) |
| Kaksoisnapautus painikkeena | Käsittelee kaksoisnapautuksen tuetulla kiihtyvyysanturilla painikepainalluksena | Pois |
| Solmutietojen lähetysväli | Kuinka usein solmu ilmoittaa itsensä uudelleen. Kiinteiden välien pudotusvalikko: **Asettamaton** ja sitten 3–72 tuntia | 3 tuntia |
| Uudelleenlähetystila | Mitkä paketit solmu välittää: **Kaikki**, **Kaikki ilman dekoodausta**, **Vain paikallinen**, **Vain tunnetut**, **Ei mitään** tai **Vain ydinportit**. Valitun tilan kuvaus näkyy kentän alla. **Ei mitään** ei ole sallittu Router-rooleilla | Kaikki |
| Aikavyöhyke | POSIX-aikavyöhykemerkkijono solmun näytön ja lokin päiväyksille. **Käytä tämän laitteen aikavyöhykettä** täyttää sen sovellusta ajavasta puhelimesta tai tietokoneesta, ja **✕** tyhjentää sen | Tyhjä |
| Kolmoisnapautus ad hoc -pingiin | Lähettää sijainnin ensisijaisella kanavalla, kun käyttäjän painiketta napautetaan kolmesti | Päällä |

## LoRa-kokoonpano

Kohdassa **Asetukset → LoRa**. Nämä asetukset päättävät, missä ja miten solmu lähettää. Alue, esiasetus ja manuaaliset modeemiasetukset ovat **Vaihtoehdot**-kortilla. Muut ovat kohdassa **Lisäasetukset**.

> ⚠️ **Tärkeää:** Väärän alueen käyttö voi rikkoa paikallisia radiosäännöksiä. Katso lisätiedot [alueen määritysohjeesta](https://meshtastic.org/docs/getting-started/initial-config) sivustolla meshtastic.org.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Kaistanleveys (kHz) | Vain manuaalitila: kanavan kaistanleveys kHz:nä, kirjoitetaan suoraan. 2,4 GHz:n alueella sovellus tarjoaa luettelon solmusi tukemista kaistanleveyksistä, ja sen kärjessä on **Oletus (812,5 kHz)**. Tallennettu arvo, joka ei ole tässä luettelossa, näkyy *Ei tuettu* -merkintänä ja estää tallentamisen, kunnes valitset tuetun arvon | Esiasetuksesta |
| Koodauskerroin | Vain manuaalitila: 5–8, luvun 4/n nimittäjä. Enemmän redundanssia maksaa ilmaaikaa | Esiasetuksesta |
| Koodauskertoimen ohitus | Vain esiasetustila, laiteohjelma 2.7.18 tai uudempi: nostaa esiasetuksen koodauskerrointa virheenkorjauksen parantamiseksi, pitäen kaistanleveyden ja levitystekijän. Tarjolla ovat vain esiasetuksen omaa suuremmat kertoimet, eikä esiasetuksella, joka on jo 4/8, ole yhtään. Saman esiasetuksen solmut kuulevat yhä toisiaan, mutta jokainen paketti kestää ilmassa kauemmin ja käyttää enemmän toimintajaksoa. Vaihtaminen esiasetukseen, joka täyttää jo ohituksen, palauttaa sen esiasetuksen oletukseen | Esiasetuksen oletus |
| Taajuuden ohitus | Ohittaa lasketun käyttötaajuuden kokonaan, MHz:nä. Ei kompensoi laskettua arvoa. Kun se on 0, kenttä näyttää lasketun taajuuden ja sen vieressä **Auto** | 0 (käytä laskettua) |
| Taajuuslohko | Mitä lohkoa alueen kaistalta käytetään. Arvossa 0 alue valitsee lohkon, yleensä ensisijaisen kanavan nimestä, ja kenttä näyttää sen lohkon ja sen vieressä **Auto** | 0 (automaattinen) |
| Hyppyraja | Kuinka monta kertaa viesti saa toistua ennen kuin sitä ei enää välitetä, 0–7 | 3 |
| Ohita MQTT | Pudottaa paketit, jotka tulivat MQTT:n kautta eikä ilmateitse. Laiteohjelma kytkee tämän päälle aina, kun asetat alueen, jolla on toimintajaksorajoitus — EU-kaistat, Thaimaa ja Ukraina 433 | Pois, kunnes asetat alueen, jolla on toimintajaksorajoitus |
| OK MQTT:lle | Sallii yhdyskäytävien välittää paketteja MQTT:hen | Pois |
| Ohita toimintajaksorajoitus | Ohittaa alueen toimintajaksorajoituksen. Useimmilla alueilla laitonta; kytke päälle vain, jos lupasi sallii sen | Pois |
| PA-tuuletin pois käytöstä | Kytkee tehovahvistimen tuulettimen pois päältä. Näkyy vain laitteistossa, jossa sellainen on | Pois |
| Esiasetukset | Nopeuden ja kantaman kompromissi, listattuna koko nimellä, kuten **Pitkä kantama - nopea**. Katso [Modeemin esiasetukset](#modeemin-esiasetukset) | Long Fast. Kun laiteohjelmaa 2.8 tai uudempaa käyttävä solmu asetetaan ensimmäisen kerran Yhdysvaltojen alueelle, sovellus valitsee Long Turbo |
| Alue | Taajuuskaistojen sääntelyalue. Sinun on asetettava tämä ennen lähettämistä. Laiteohjelmassa 2.8 tai uudemmassa ensimmäinen asetettu alue luo myös solmun tunnisteavaimen ja antaa sille uuden solmunumeron | Asettamaton (pakko määrittää) |
| RX-vahvistus | Lisävastaanottovahvistus SX126x-radioilla; kuluttaa hieman virtaa | Päällä |
| Levitystekijä | Vain manuaalitila: 5–12. Suurempi ulottuu pidemmälle mutta on hitaampi. SX127x (RF95) -radioilla laiteohjelma ei hyväksy 5:tä tai 6:ta ja käyttää sen sijaan 11:tä | Esiasetuksesta |
| Lähetys käytössä | Tämän pois kytkeminen tekee solmusta pelkän vastaanottajan | Päällä |
| Lähetysteho | dBm:nä. 0 käyttää alueen suurinta laillista tehoa, mikä sopii useimmille solmuille | 0 (alueen enimmäisteho) |
| Läpinäkyvä tila | Tekee solmusta raa'an LoRa-modeemin toiselle ohjelmalle, kuten meshtasticd. Sovellus pyytää vahvistuksen ennen päälle kytkemistä, koska viestintä, sijainnit, solmupäivitykset ja etähallinta lakkaavat sovelluksesta sen ollessa päällä. Voit muuttaa sitä vain solmulla, johon olet yhteydessä; etäsolmu, jolla se on päällä, näyttää sen vain luettavana, koska etähallinta ei tavoita solmua läpinäkyvässä tilassa. Laiteohjelma, joka ei tue tätä, ohittaa asetuksen, ja tallennus kertoo siitä. Katso [Läpinäkyvä tila](connections#läpinäkyvä-tila) | Pois |
| Käytä esiasetusta | Kytke pois, jos haluat asettaa **Levitystekijän**, **Koodauskertoimen** ja **Kaistanleveyden** käsin modeemiesiasetuksen sijaan | Päällä |

Esiasetusluettelo on myös suodatettu sen mukaan, mitä alue lain mukaan sallii, joten yhdellä alueella sallittu esiasetus ei näy toisella. Alueen vaihtaminen voi siis tehdä nykyisestä esiasetuksesta laittoman — sovellus korjaa sen puolestasi vaihtamalla alueen oman oletuksen, eikä jätä käyttökelvotonta asetusta paikalleen. Alueluettelo itsessään suodatetaan laiteohjelman tukemien mukaan, joten laiteohjelmaan 2.8 lisätyt alueet näkyvät vain versiossa 2.8 tai uudemmassa, yhdessä sen alueen kanssa, joka solmulla on jo asetettuna.

Jotkin alueet ovat radioamatöörikaistoja, joilla vain lisensoidut operaattorit saavat käyttää esiasetuksia. Laiteohjelmassa 2.8 tai uudemmassa sovellus tuntee nämä alueet ja himmentää koko **Esiasetukset**-luettelon harmaaksi, kunnes **Lisensoitu radioamatööri (Ham)** on päällä määrittämällesi solmulle. Kentän alla oleva teksti kertoo tämän, kun se on harmaana.

### Modeemin esiasetukset

Lite-, Narrow-, Medium Turbo- ja Tiny-esiasetukset vaativat laiteohjelman 2.8 tai uudemman — sovellus piilottaa ne vanhemmilta solmuilta.

Tämä taulukko käyttää lyhyitä nimiä. **Esiasetukset**-pudotusvalikko kirjoittaa jokaisen auki, kuten **Pitkä kantama - nopea**, **Lyhyt kantama - turbo** ja **Lite - hidas**.

**SNR-raja**-arvot ovat tarkoituksella negatiivisia. LoRa voi dekoodata signaaleja, jotka ovat *kohinatason alapuolella*, joten negatiivisempi raja tarkoittaa, että esiasetus sietää heikomman, kohinaisemman signaalin (enemmän kantamaa). Katso koko selitys kohdasta [Miten signaalimittari toimii](signal-meter).

| Esiasetus | Kantama | Nopeus | SNR-raja | Parhaiten sopii |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Tiheä kaupunki näköyhteydellä; dataa paljon käyttävät sovellukset |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Kaupunkialueet; rakennukset muutaman korttelin sisällä |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Lähiö, lyhyt kantama; kohtalainen rakennustiheys |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Lähiöalueet; kohtalainen rakennustiheys |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Lähiö/maaseutu; kohtalainen kantama hitaammalla nopeudella |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | Sama kantama kuin Long Fastilla, mutta 500 kHz kaistanleveydellä; nopeampi läpäisy |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Yleiskäyttö (oletus)** — tasapainoinen kantama ja nopeus |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Maaseutu, jossa on jonkin verran maastoa; satunnainen käyttö |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | EU:n 866 MHz SRD-kaista (125 kHz kaistanleveys); verrattavissa Medium Fastiin |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | EU:n 866 MHz SRD-kaista (125 kHz kaistanleveys); verrattavissa Long Fastiin |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | EU:n 868 MHz -kaista (62,5 kHz kaistanleveys); välttää häiriöt muiden laitteiden kanssa |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | EU:n 868 MHz -kaista (62,5 kHz kaistanleveys); verrattavissa Long Fastiin |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Kuten Medium Fast, mutta 500 kHz kaistanleveydellä; ei sallittu kaikilla alueilla. Vaatii laiteohjelman 2.8 tai uudemman |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | Radioamatöörikaistat, jotka rajoittavat käytettyä kaistanleveyttä; nämä esiasetukset käyttävät 15,6 kHz. Vaatii laiteohjelman 2.8 tai uudemman, SX126x- tai SX127x-radion ja TCXO:n, jonka tarkkuus on ±5 ppm tai parempi |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | Samat kaistarajoitukset kuin Tiny Fastilla, pidempi kantama. Sama laiteohjelma, solmu ja TCXO-vaatimus |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Vanhentunut. Yhä valittavissa, mutta voidaan poistaa tulevassa laiteohjelmajulkaisussa |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Vanhentunut. Laiteohjelma 2.6.5 ja uudemmat eivät enää tue sitä |

#### Modeemin esiasetuksen valinta

Modeemin esiasetus säätelee perustavanlaatuista kompromissia **kantaman** ja **tiedonsiirtonopeuden** välillä:

- **Hitaammat esiasetukset** käyttävät enemmän levitystä, jolloin signaalit voidaan dekoodata heikommilla signaalitasoilla (matalampi SNR-raja). Tämä tarkoittaa pidempää kantamaa mutta vähemmän tavuja sekunnissa.
- **Nopeammat esiasetukset** pakkaavat enemmän dataa jokaiseen lähetykseen, mutta vaativat vahvemman signaalin dekoodaukseen.

**Käytännön ohjeet:**

- **Kaupunkiverkko (paljon solmuja, lyhyet etäisyydet):** Käytä **Long Fastia** (oletus) tai **Short Fastia**. Suurempi nopeus tarkoittaa vähemmän ilmaikaruuhkaa, kun monet solmut jakavat kanavan.
- **Maaseudun/harvan verkon (vähän solmuja, pitkät etäisyydet):** Käytä **Long Moderatea**. Kantama on tärkeämpi kuin nopeus, kun solmut ovat kaukana toisistaan.
- **EU:n 866/868 MHz -säännöstenmukaisuus:** Käytä **Lite Fastia**, **Lite Slowta**, **Narrow Fastia** tai **Narrow Slowta** — nämä on optimoitu EU:n SRD/868 MHz -kaistoille kapeammilla kaistanleveyksillä.
- **Kiinteät infrastruktuuriyhteydet:** Käytä **Short Turbo** tai **Long Turbo** omistettuihin piste–piste-yhteyksiin, joissa on hyvät antennit ja näköyhteys.
- **Sekaympäristöt:** Pysy **Long Fastissa** — se on yhteisön oletus ja takaa yhteensopivuuden alueesi muiden kanssa.

Kaikkien saman kanavan solmujen on käytettävä samaa modeemin esiasetusta. Eri esiasetuksilla olevat solmut eivät voi viestiä keskenään, vaikka ne jakaisivat saman taajuuden ja salausavaimen.

[Modeemin esiasetukset](#modeemin-esiasetukset) -taulukon kantamaarviot olettavat tasaisen maaston ja kohtuulliset antennit. Korkeusetu (mäen laki, katto) parantaa tehokasta kantamaa rajusti. Hyvin sijoitettu Router Long Fastilla voi usein ylittää maantasolla olevan solmun Long Slowlla.

## Näyttöasetukset

Kohdassa **Asetukset → Laitekokoonpano → Näyttö**. Nämä ohjaavat **solmun omaa näyttöä**, eivät sovelluksen näyttöä.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| 12 tunnin kello | Näytä solmun kello 12-tuntisena 24-tuntisen sijaan | Pois |
| Osoita aina pohjoiseen | Näkyy vain solmulle, jossa on laiteohjelma vanhempi kuin 2.7.1, tai kun asetus on yhä päällä. Laiteohjelma 2.7.1 ja uudemmat eivät huomioi sitä: kompassityyli valitaan solmulla sen **Kompassi**-valikosta | Pois |
| Lihavoitu otsikko | Piirtää näytön otsikkotekstin lihavoituna | Pois |
| Kierron väli | Kuinka usein solmu siirtyy seuraavaan näyttöön itsestään: **Asettamaton** (ei koskaan) tai 15 sekunnista 15 minuuttiin | Asettamaton |
| Kompassin suunta | Kiertosiirtymä kompassiruususelle: **0°**, **90°**, **180°** tai **270°**, kullakin **Käänteinen**-muunnos | 0° |
| Näyttötila | Näytön asettelu: **Oletusasettelu 128x64-näytölle**, **Optimoitu 2-värinäytöille**, **Käänteinen yläpalkki 2-värinäytöille** tai **TFT-täysvärinäytöt** | Oletus, tai väri solmuissa, joissa on värinäyttö |
| Yksiköt | **Metrinen** tai **Imperiaalinen** solmun näytöllä | Metrinen |
| Käännä näyttö | Kääntää näytön ylösalaisin asennusta varten | Pois |
| Pitkät solmujen nimet | Näytä koko solmun nimi lyhyiden nimien sijaan solmun näytöllä. Näkyy laiteohjelmille 2.7.13 ja uudemmille | Pois |
| Viestikuplat | Piirtää solmun näytölle viestit kuplina. Näkyy laiteohjelmille 2.7.19 ja uudemmille | Päällä värinäytölle, jonka koko on 200 pikseliä tai enemmän, muuten pois |
| OLED-tyyppi | Ohittaa automaattisen OLED-tunnistuksen: **Tunnista automaattisesti**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** tai **SH1107 Käännetty** | Tunnista automaattisesti |
| Näyttö päällä | Kuinka kauan näyttö pysyy valaistuna painikepainalluksen tai vastaanotetun viestin jälkeen: 15 sekunnista 1 tuntiin tai **Aina päällä** | 10 minuuttia |
| Herätä näyttö napautuksella tai liikkeellä | Valaisee näytön, kun solmua napautetaan tai liikutetaan. Vaatii kiihtyvyysanturin | Pois |

## Sijaintiasetukset

Kohdassa **Asetukset → Laitekokoonpano → Sijainti**. Nämä asetukset päättävät, mistä solmun sijainti tulee ja kuinka usein se jaetaan.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Lähetysväli | Pisin aika, jonka solmu kulkee ilman sijaintinsa lähettämistä: **Asettamaton** tai 1 minuutista 72 tuntiin | 1 tunti |
| Kiinteä sijainti | Lähettää käsin syötetyt **leveyspiirin**, **pituuspiirin** ja **korkeuden** GPS-paikkatiedon sijaan. **Aseta tämän laitteen sijainnista** täyttää ne sovellusta ajavasta puhelimesta tai selaimesta. Androidissa, kun sovelluksella ei ole tarkan sijainnin käyttöoikeutta, se pyytää sitä ensin, ja valitset tarkan tai likimääräisen. Kiinteän sijainnin asettava painike toimii nyt myös tietokoneella. | Pois |
| GPS-käyttöönotto-GPIO / GPS-vastaanotto-GPIO / GPS-lähetys-GPIO | Edistynyt: nastat, joihin lisä-GPS-moduuli on kytketty. Piilotettu kortilla, jonka valmistaja on kytkenyt GPS:n, ellei nastalla jo ole arvoa | 0 |
| GPS-tila | **Käytössä**, **Pois käytöstä** tai **Ei läsnä**. Piilotettu, kun **Kiinteä sijainti** on päällä | Riippuu laitteistosta |
| Vähimmäisetäisyys | Metreinä. Kun **Älykäs sijainti** on päällä, kuinka pitkälle sinun on liikuttava, ennen kuin lähetystä harkitaan | 100 m |
| Vähimmäisväli | Kun **Älykäs sijainti** on päällä, lyhin väli lähetysten välillä, kun etäisyysehto täyttyy | 5 minuuttia |
| Sijaintilipukkeet | Ryhmä valintaruutuja, joilla valitaan, mitkä kentät kulkevat sijainnin mukana, kuten korkeus, sen viite ja tarkkuus, näkyvät satelliitit ja aikaleima | **Korkeus**, **Korkeus on merenpinnan tasosta**, **Ajoneuvon nopeus**, **Ajoneuvon suunta**, **DOP** ja **Satelliittien määrä** |
| Älykäs sijainti | Lähettää liikkeen perusteella eikä pelkän kellon mukaan | Päällä |
| Päivitysväli | Kuinka usein solmu pyytää GPS:ltä sijaintia. Piilotettu, kun **Kiinteä sijainti** on päällä | 2 minuuttia |

## Virta-asetukset

Kohdassa **Asetukset → Laitekokoonpano → Virta**. Nämä asetukset vaihtavat akun keston käytettävyyteen.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| ADC-kertoimen ohitus | Kytkee päälle manuaalisen korjauksen akkujännitelukemille | Pois |
| ADC-ohitus | Itse korjauskerroin, näkyy vain kun ohitus on päällä | — |
| Akku INA_2XX I2C -osoite | Ulkoisen INA-sarjan virta-anturin osoite, jos sellainen on asennettu | 0 |
| Vähimmäisherätysaika | Lyhin aika, jonka solmu pysyy hereillä herätyksen jälkeen | 10 sekuntia |
| Virransäästö | Nukkuu mahdollisimman paljon. Tracker- ja Sensor-rooleilla tämä sisältää myös LoRa-radion. Ei sovi solmulle, jota käytät sovelluksen kanssa, tai solmulle ilman käyttäjän painiketta | Pois |
| Sammutus virtakatkoksessa | Kuinka kauan ulkoisen virran poistamisen jälkeen solmu sammuu. **Asettamaton** poistaa sen käytöstä, ja alle 30 sekunnin arvot nostetaan 30:een | Asettamaton |
| Syvän unen kesto | Kuinka kauan syvin lepotila kestää | — |
| Odotusaika Bluetoothille | Kuinka kauan odotetaan puhelimen yhdistymistä ennen nukkumaan menoa | 1 minuutti |

## Verkkoasetukset

Kohdassa **Asetukset → Laitekokoonpano → Verkko**, solmuissa, joissa on Wi-Fi tai Ethernet. Kun solmu on verkossa, kortti **Nykyiset yhteydet:** näyttää ylhäällä sen **Wi-Fi IP:** tai **Ethernet IP:**.

> ⚠️ **Varoitus:** **WiFi käytössä** tai **Ethernet käytössä** -asetuksen päälle kytkeminen katkaisee puhelimesi ja solmun välisen Bluetooth-yhteyden. Yhdistä uudelleen verkon kautta myöhemmin [Yhteydet](connections)-näytöltä, tai kytke Wi-Fi uudelleen pois solmun omalta näytöltä tai USB:n kautta. Tämän näytön tallentaminen myös käynnistää solmun aina uudelleen.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Osoitetila | **DHCP**, tai **Staattinen** neljällä osoitekentällä, jotka tulevat perään | DHCP |
| Ethernet käytössä | Käytä langallista yhteyttä. Näkyy vain laitteistossa, jossa on Ethernet | Pois |
| IP / Yhdyskäytävä / Aliverkko / DNS | Staattinen osoite, näkyy vain kun **Osoitetila** on **Staattinen** | — |
| NTP-palvelin | Aikasynkronointipalvelin | `meshtastic.pool.ntp.org` |
| Salasana | Verkon salasana. Näkyy vasta, kun **WiFi käytössä** on päällä | — |
| Rsyslog-palvelin | Etälokipalvelin | — |
| SSID | Yhdistettävän verkon nimi. Näkyy vasta, kun **WiFi käytössä** on päällä. **Valitse Wi-Fi-verkko listasta** näyttää puhelimen tai tietokoneen ympärillä olevat 2,4 GHz:n verkot (nykyinen verkko on ylimpänä, lukko merkitsee salasanalla suojatut verkot). Kun valitset salasanallisen verkon, erillinen ikkuna pyytää salasanan, ja **Yhdistä**-painikkeen jälkeen radio saa verkon ja salasanan heti ja liittyy siihen (kuten **Lähetä**); ilman salasanaa oleva verkko yhdistyy heti. Sovellus ei koskaan lue puhelimen tallennettuja salasanoja. **Skannaa Wi-Fi QR-koodi** täyttää sen ja **Salasanan** vakio-Wi-Fi QR-koodista; Androidilla tämän näytön ollessa auki puhelimen pitäminen Wi-Fi NFC -tunnisteen päällä täyttää ne samalla tavalla, ja sovellus tarjoaa järjestelmäasetusten avaamista, jos NFC on pois päältä | — |
| UDP-lähetys | Jaa verkkoliikennettä muiden solmujen kanssa paikallisverkon kautta | Pois |
| WiFi käytössä | Yhdistää solmun Wi-Fi-verkkoon | Pois |

![Verkkokokoonpano, johon on syötetty staattinen IPv4-osoite](../../assets/screenshots/settings_ipv4_field.png)

## Bluetooth-kokoonpano

Kohdassa **Asetukset → Laitekokoonpano → Bluetooth**, solmuissa, joissa on Bluetooth.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Bluetooth käytössä | Kytkee solmun Bluetoothin päälle tai pois | Päällä, paitsi joissakin solmuissa, joissa on värinäyttö |
| Kiinteä PIN-koodi | Yhdistämisen PIN-koodi, käytetään **Kiinteä PIN**-tilassa. Täytyy olla kuusi numeroa väliltä 100000–999999, joten alkunolla ei ole sallittu. Kenttä muuttuu punaiseksi ja **Tallenna** pysyy pois käytöstä, kun muokkaat PIN-koodin virheelliseksi, tai kun **Yhdistämistila** on **Kiinteä PIN** ja PIN-koodi on virheellinen | 123456 |
| Yhdistämistila | **Satunnainen PIN**, **Kiinteä PIN** tai **Ei PIN-koodia (Just Works)** | **Satunnainen PIN** solmuissa, joissa on näyttö, **Kiinteä PIN** solmuissa ilman näyttöä |

## Turvallisuusasetukset

Kohdassa **Asetukset → Turvallisuus**. Näyttö on ryhmitelty kortteihin: **Paketin aitous**, **Suoran viestin avain** (solmusi avainpari), **Ylläpitäjäavaimet**, **Lokit** ja **Ylläpito**.

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| Ylläpitäjäavain | Julkiset avaimet, joilla saa hallinnoida tätä solmua etänä, enintään kolme | Ei mitään |
| Varmuuskopioavaimet | Tallentaa salatun varmuuskopion solmun avaimista tälle puhelimelle. Vain omalle solmullesi, eikä työpöytäsovelluksessa | — |
| Virheenkorjauslokit | Lähettää virheenkorjauslokit sarjaportin kautta ja näyttää ja vie sijaintitiedot poistetut solmulokit Bluetoothin kautta | Pois |
| Poista avaimen varmuuskopio | Poistaa tallennetun avainvarmuuskopion tältä puhelimelta | — |
| Hallittu laite | Lukitsee koko Kokoonpano-luettelon, ei vain kanavia — jokainen solmun asetus muuttuu vain luettavaksi, ja vain ylläpitäjä voi muuttaa mitään. Valittavissa vasta, kun **Ylläpitäjäavain** sisältää 32 tavun avaimen, ja tallentaminen ilman 32 tavun ylläpitäjäavainta kytkee sen pois. Sovellus tarkistaa vain pituuden, joten varmista, että ylläpitolaitteella on vastaava yksityinen avain, ennen kuin kytket tämän päälle. Jos kaikki ylläpitäjäavaimet katoavat, ainoa palautus on pyyhkiä solmu [Web Flasherilla](https://flasher.meshtastic.org) | Pois |
| Yksityinen avain | Solmusi yksityinen avain (käsittele turvallisesti). Näytetään peitettynä, kun katselet toista solmua etähallinnan kautta — laiteohjelma ei lähetä sitä | Solmun luoma |
| Suojaustaso | Miten allekirjoittamattomia paketteja käsitellään: **Tiukka — vaadi tunnistautuminen**, **Tasapainoinen — suosi tunnistettuja** tai **Yhteensopiva — hyväksy allekirjoittamattomat**. Vaatii paketin allekirjoitusta tukevan laiteohjelman; **Tiukka** pyytää vahvistuksen | Yhteensopiva |
| Julkinen avain | Solmusi julkinen avain (vain luettavissa) | Johdettu yksityisestä avaimesta |
| Luo yksityinen avain uudelleen | Luo solmulle uuden avainparin vahvistuksen jälkeen. Jokaisen vertaisen, joka tunsi vanhan avaimesi, on opittava uusi | — |
| Palauta avaimet | Kirjoittaa varmuuskopioidut avaimet takaisin solmuun (käytettävissä, kun varmuuskopio on olemassa) | — |
| Sarjakonsoli | Sarjakonsoli Stream API:n kautta | Päällä |

### Lukitustila

Lukitustila salaa laitteen tallennuksen ja vaatii salalauseen jokaiselle yhteydelle. Se vaatii tukevan laiteohjelman; rivi ei näy muuten.

> ⚠️ **Varoitus:** Salalausetta ei voi palauttaa. Jos kadotat sen, ainoa keino saada laite takaisin on pyyhkiä se, mikä tuhoaa sen avaimet, kanavat ja asetukset.

Lukitustilan päälle kytkeminen pyytää asettamaan ja vahvistamaan salalauseen ja vahvistamaan, että **se lukitsee virheenkorjausportin (SWD) laitteistossa, jossa lukitus tulee voimaan**. Tämä osa ei ole palautettavissa sovelluksesta. Lukitustilan pois kytkeminen myöhemmin purkaa tallennuksen ja käynnistää laitteen uudelleen, mutta portti pysyy lukittuna. Sen avaaminen vaatii koko sirun tyhjennyksen virheenkorjauskoettimella, mikä tuhoaa kaiken laitteella.

Salalauseen rinnalla asetat rajat, jotka lopettavat istunnon automaattisesti:

| Kenttä | Mitä se tekee |
|---|---|
| Käynnistyksiä jäljellä | Montako laitteen käynnistystä lukituksen avaamisen tila kestää. Alkaa arvosta 50 |
| Tunteja vanhenemiseen | Lukituksen avaamisen seinäkellollinen elinikä |
| Istunnon raja (minuuttia) | Käynnistyskohtainen käyttöaikaraja lukituksen avaamiselle. 0, oletus, tarkoittaa ei rajaa |

Kun tila on aktiivinen, rivi näyttää *Aktiivinen — tallennus salattu, tämä yhteys tunnistettu*, kun lukitus on avattu, tai *Aktiivinen — syötä salalause avataksesi tämän yhteyden*, kun se ei ole. **Lukitse nyt** lopettaa nykyisen istunnon heti. Toistuvat väärät salalauseet rajoitetaan viiveellä ennen uutta yritystä.

## Aiheeseen liittyvät sivut

- [Asetukset — Moduulit ja ylläpito](settings-module-admin) — valinnaiset moduulit ja laitteen ylläpito
- [Signaalimittari](signal-meter) — miten modeemin esiasetukset vaikuttavat signaalin laatukynnyksiin
- [LoRa-kokoonpano](https://meshtastic.org/docs/configuration/radio/lora) — yksityiskohtainen LoRa-asetusten viite sivustolla meshtastic.org
- [Alkukokoonpano](https://meshtastic.org/docs/getting-started/initial-config) — alueen määritysohje sivustolla meshtastic.org
