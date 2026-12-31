---
title: Viestit ja kanavat
parent: Käyttöopas
nav_order: 3
last_updated: 2026-12-30
description: Send and receive messages, manage channels, configure encryption, search conversations, and use quick chat, reactions, and message actions.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Viestit ja kanavat

MT_SW tukee kahta viestintätapaa: **kanavalähetyksiä** ja **yksityisviestejä**.

## Kanavat

Kanavat ovat jaettuja viestintäryhmiä. Kaikki solmut, joihin on asetettu sama kanavan avain, voivat lukea ja lähettää viestejä tällä kanavalla.

### Oletuskanava

Jokaisessa verkon solmussa on valmiina oletuskanava **LongFast**. Se on salattu tunnetulla oletusavaimella, joten kuka tahansa samalla esiasetuksella voi lukea sen.

### Kanavan turvallisuus

Jokaisessa kanavassa on lukkokuvake, joka kertoo, kuinka hyvin kanava on suojattu. Napauta kuvaketta nähdäksesi saman selityksen sovelluksen sisällä.

| Kuvake | Mitä se tarkoittaa |
|------|---------------|
| Vihreä suljettu lukko | Kanava on turvallisesti salattu, joko 128-bittisellä tai 256-bittisellä AES-avaimella. |
| Keltainen avoin lukko | Kanava ei ole turvallisesti salattu — se ei käytä lainkaan avainta tai käyttää tunnettua yhden tavun avainta — eikä se kuljeta tarkkaa sijaintitietoa. |
| Punainen avoin lukko | Ei turvallisesti salattu, ja kanava kuljettaa tarkkaa sijaintitietoa. |
| Punainen avoin lukko varoitusmerkillä | Ei turvallisesti salattu, kuljettaa tarkkaa sijaintitietoa ja lähettää kyseisen tiedon internetiin MQTT:n kautta. |

Pelkkä avaimen pituus ei muuta kuvaketta: sekä 128-bittinen että 256-bittinen avain näyttävät vihreän lukon.

> 🔒 **Turvallisuus:** Määritä aina yksilöllinen PSK yksityistä viestintää varten. Oletuskanava on tarkoituksella avoin, jotta uudet käyttäjät löytävät verkon — mutta kaikkeen arkaluonteiseen kannattaa luoda erillinen salattu kanava.

### Kanavan lisääminen

1. Yhdistä solmuusi. **Kanavat**-rivi pysyy harmaana, kunnes sovelluksella on yhteys — katso [Yhteydet](connections).
2. Mene kohtaan **Asetukset** ja napauta **Kanavat** kohdassa **Määritys**.
3. Napauta **+**-painiketta lisätäksesi kanavan. Muokkain avautuu uuden merkinnän kohdalle.
4. Aseta kanavan nimi ja **PSK**, ja valitse, käyttääkö kanava MQTT-lähetystä ja -vastaanottoa. Kun nimeät uuden kanavan, sovellus luo sille uuden 256-bittisen avaimen; **PSK**:n vieressä oleva päivityskuvake luo toisen.
5. Sulje muokkain napauttamalla **Tallenna**. Muutos on vielä vain puhelimessasi.
6. Napauta **Lähetä** kanavalistan alareunassa kirjoittaaksesi muutokset solmuun. **Peruuta**, tai poistuminen näytöltä ilman **Lähetä**-napautusta, hylkää ne.
7. Valinnainen: jaa kanavat niille, jotka tarvitsevat pääsyn — katso [Kanavien jakaminen ja tuominen](#kanavien-jakaminen-ja-tuominen).

Olemassa olevan kanavan napauttaminen avaa saman muokkaimen, jossa voit muuttaa nimeä, PSK:ta, MQTT-lähetystä ja -vastaanottoa sekä sijainnin tarkkuutta. Kanavalla, jota ei ole turvallisesti salattu, **Tarkka sijainti** on pois käytöstä ja tarkkuusliukusäädin pysähtyy 15 bittiin. Laitteohjelmistossa 2.7.13 tai uudemmassa muokkaimessa on myös **Hiljennä radiossa** omalle solmullesi ja etähallinnan kautta. Se hiljentää kanavan summerin, LEDin ja näytön hälytykset radiossa sekä sen ilmoitukset jokaisessa siihen yhdistetyssä sovelluksessa, paitsi kriittiset hälytykset tai viestit, joissa sinut mainitaan. Viesti, jossa on kellomerkki, käynnistää silti radion kellohälytykset, jos ne ovat päällä. **Viestit**-välilehdellä tällaisella kanavalla on mykistyskuvake, ja sen **Mykistä ilmoitukset** -ikkuna kertoo, että se on hiljennetty radiossa. Jaettu kanavakoodi ei koskaan kanna hiljennystä, ja tuominen säilyttää ne hiljennykset, jotka sovellus viimeksi luki solmustasi. Jokainen muutos tällä näytöllä — kanavan lisääminen, muokkaaminen, poistaminen tai raahaaminen uuteen järjestykseen — odottaa **Lähetä**-napautusta samalla tavalla.

### Kanavien jakaminen ja tuominen

**Kanavat**-näytöllä napauta **Jaa kanavat** näyttääksesi QR-koodin ja linkin solmusi kanaville. Androidilla linkin jakaminen liittää myös QR-koodin kuvana. Työpöydällä **Tallenna QR-koodi** tallentaa koodin PNG-kuvana, kuten selaimessa, joka ei pysty jakamaan tekstiä. Valitse, mitä koodi tekee toisen henkilön solmussa, ennen kuin annat sen eteenpäin:

- **Korvaa** ylikirjoittaa kaikki kanavat hänen solmussaan omillasi ja ottaa käyttöön omat LoRa-asetuksesi.
- **Lisää** säilyttää hänen kanavansa ja LoRa-asetuksensa ja liittää omasi perään.

Androidilla Bluetoothilla varustetussa puhelimessa **Tulosta tarra** tässä ikkunassa tulostaa koodin kanavatarrana Niimbot D110- tai B1-tarratulostimelle, samalla tavalla kuin [yhteystieto tulostuu nimikylttinä](nodes#nimikyltin-tulostaminen). Tarrassa on ensimmäisen kanavan nimi, sen alue ja esiasetus, ja siinä kerrotaan, lisääkö skannaus kanavia vai korvaako se ne. Kanavajoukkoa, jonka QR-koodi on liian tiheä luettavaksi tarrasta, ei tulosteta; jaa vähemmän kanavia, jos haluat tulostaa.

Toisen henkilön kanavien ottamiseen käytä samassa näytössä olevaa tuontipainiketta: **Skannaa jaettu kanavien QR-koodi**, **Syötä jaetun kanavan URL-osoite** tai, NFC:llä varustetussa puhelimessa, **Skannaa jaetut kanavat NFC:llä**. Ikkuna **Tuo kanavat** listaa saapuvat kanavat. **Korvaa**-tilalla tehty koodi avautuu valinta **Korvaa** valittuna, **Lisää**-tilalla tehty koodi tarjoaa vain **Lisää**, ja **Korvaa**- ja **Lisää**-valinta vain valitsee tilan: solmussasi ei muutu mitään, ennen kuin napautat **Korvaa kanavat** tai **Lisää kanavat**. Kanava, joka välittää viestejä MQTT:hen tai sieltä tai jakaa sijaintisi, kertoo sen omalla rivillään.

- **Korvaa** poistaa solmusi kanavat ja listaa sitten jokaisen LoRa-asetuksen, joka muuttuu. Lähetykseen ja vastaanottoon liittyvät muutokset, kuten lähetyksen kytkeminen pois, ovat ensin omassa ryhmässään.
- **Lisää** säilyttää solmusi kanavat ja LoRa-asetukset, antaa sinun valita saapuvia kanavia, ja näyttää, kuinka monta kanavapaikkaa on käytössä. Jos valinta ei mahdu, rivi kertoo, kuinka monta uutta kanavaa pitää poistaa valinnasta. Vain kun solmu on täynnä, voit poistaa valinnan kanavalta, joka on jo solmussa, jotta tilaa vapautuu, ja punainen rivi kertoo silloin, kuinka monta omaa kanavaasi poistetaan. Saapuvalla kanavalla, jolla on sama nimi kuin yhdellä omistasi mutta eri avain, on merkintä omalla rivillään.

Ikkunan otsikko sekä **Peruuta**-painike ja vahvistuspainike pysyvät näkyvissä listan vierittyessä. Jos tuonti epäonnistuu, esimerkiksi solmun katkaistua yhteyden, viesti kertoo siitä ja tarjoaa **Yritä uudelleen** -painikkeen. Kunnes sovellus on lukenut solmusi kanavat, ikkuna kertoo siitä, eikä kumpaakaan vahvistuspainiketta voi napauttaa.

Kanavalinkki, joka jaetaan MT_SW:ään toisesta sovelluksesta yksinään, avaa saman ikkunan **Tuo kanavat**. Mikä tahansa muu jaettu teksti avautuu viestinä lähetettäväksi.

### Arkistoidut kanavat

Keskustelu kuuluu kanavalle, jolla se käytiin, ei paikalle, jonka kanava solmussa miehitti. Kun kanava poistuu solmustasi — skannaat toisen kanavan QR-koodin, korvaat kanavan avaimen tai vaihdat modeemin esiasetuksen — sen keskustelu **arkistoidaan** eikä poisteta tai yhdistetä siihen, mikä paikan ottaa.

Arkistoitu keskustelu:

- pysyy **Kanavat**-listassa sillä nimellä, joka kanavalla oli, solmussa olevien kanavien alapuolella, ja siinä on historiakuvake;
- säilyttää koko viestihistoriansa, ja siitä voi hakea kuten tavallisesti;
- on vain luettavissa — et voi lähettää, vastata tai reagoida, koska kanava ei ole enää solmussa, jolla lähettää, eikä sitä tarjota jakokohteeksi;
- palaa automaattisesti, jos lisäät juuri saman kanavan uudelleen, ja vie viestinsä takaisin aktiiviselle paikalle.

Modeemin esiasetuksen vaihtaminen arkistoi kanavan myös: esiasetus on osa oletuskanavan tunnistetta, joten **LongFast** ja **MediumFast** ovat eri kanavia, vaikka ei nimi eikä avain muuttuisi. Pelkän alueen vaihtaminen ei arkistoi mitään.

Poistaaksesi arkistoidun keskustelun lopullisesti pyyhkäise sitä vasemmalle keskusteluluettelossa tai paina pitkään ja poista se toimintapalkista.

## Yksityisviestit

Yksityisviestit (DM) menevät yhdelle tietylle solmulle. Kun molemmilla solmuilla on toistensa julkiset avaimet, solmusi salaa viestin vastaanottajan julkiselle avaimelle, joten kukaan muu verkossa ei voi lukea sitä — ei edes solmut, jotka jakavat kanavasi. Lisensoitu (Ham) solmu ei koskaan salaa: sen yksityisviestit lähtevät salaamattomina, ja kuka tahansa kantamalla voi lukea ne, ja vain lisensoitu solmu hyväksyy ne.

Ellei solmusi ole lisensoitu, sen täytyy jo tuntea toisen solmun julkinen avain ennen kuin se voi lähettää yksityisviestin. Avaimet kulkevat solmutietojen mukana, joita solmut lähettävät säännöllisesti, joten avain yleensä saapuu itsestään, kun olet kuullut solmusta. Siihen asti solmu, jolla on oma avainpari — oletus — hylkää lähetyksen sen sijaan, että palaisi kanavan salaukseen, ja viesti näyttää **Vastaanottajan avain puuttuu**.

Julkisen avaimen keskustelussa yläpalkissa on salauskuvake. Vihreä suljettu lukko tarkoittaa, että yksityisviesti on suojattu julkisen avaimen salauksella; punainen yliviivattu avain tarkoittaa, että solmun julkinen avain on muuttunut eikä vastaa solmusi tallennettua avainta. Napauta kuvaketta nähdäksesi tiedot. Kuvake kuvaa keskustelun salausta, joten se näyttää lukot jokaisella laitteohjelmistoversiolla eikä näytä solmulistan allekirjoitettuja tai vahvistettuja merkkejä. Vastaus, joka saapuu kanavan avaimella eikä julkisen avaimen salauksella, pysyy samassa keskustelussa ja kantaa keltaisen avoimen lukon signaalitietojensa vieressä; kuka tahansa, jolla on kyseinen kanavan avain, voi lukea sen. Pidä viestiä painettuna nähdäksesi tiedot.

### Yksityisviestin lähettäminen

1. Avaa **Viestit**-välilehti ja valitse keskustelu, tai paina pitkään solmua solmulistassa ja valitse **Viesti**.
2. Kirjoita viestisi ja napauta **Lähetä**.

Fyysisellä näppäimistöllä Enter lähettää viestin ja Shift+Enter aloittaa uuden rivin. Näyttönäppäimistön Enter-näppäin aloittaa aina uuden rivin.

### Keskusteluluettelon hallinta

**Viestit**-välilehti listaa keskustelusi. Jokainen rivi näyttää olennaisen yhdellä silmäyksellä, ja voit toimia siinä suoraan:

- **Lähettämättömät luonnokset säilyvät.** Kirjoita keskusteluun ja poistu lähettämättä, niin teksti on yhä siellä, kun palaat. Rivi näyttää sen muodossa `Luonnos: …` viimeisen viestin sijasta — lähettämätön luonnos on se, mitä rivi odottaa *sinulta*.
- **Lukemattomien merkki.** Rivillä näkyy luku, kunnes avaat keskustelun.
- **Pyyhkäise oikealle mykistääksesi** (pyyhkäise uudelleen poistaaksesi mykistyksen) ja **pyyhkäise vasemmalle poistaaksesi**. Pyyhkäisy mykistää, kunnes poistat mykistyksen. Poistaminen kysyy ensin; mykistys näyttää ilmoituspalkin, jossa on **Kumoa**. Nämä mykistykset ovat puhelimen omia; kanava, joka on mykistetty radiossa, pysyy mykistettynä, kunnes kytket pois **Hiljennä radiossa** -asetuksen [kanavamuokkaimesta](#kanavan-lisääminen).
- **Paina pitkään valitaksesi** yhden tai useamman keskustelun, ja käytä toimintapalkkia **Kiinnitä**, **Merkitse lukemattomaksi**, mykistä tai poista ne yhdessä. Toimintapalkin mykistys avaa **Mykistä ilmoitukset** -ikkunan, josta valitset **8 tuntia**, **1 viikko** tai **Aina**, tai **Poista mykistys**. Kun jokainen valittu keskustelu on jo kiinnitetty, **Kiinnitä** muuttuu **Poista kiinnitys** -painikkeeksi. Kiinnitetyissä keskusteluissa on kiinnitysmerkki, ja ne nousevat **oman osionsa** kärkeen.
- **(i)-kuvake luettelon yläreunassa** avaa lyhyen oppaan: mitä napautus, painaminen ja pyyhkäisy tekevät, miten mykistetään ja mitä toimitustiedot tarkoittavat.
- **Mykistysajat ovat kaikkialla samat:** 1 tunti, 24 tuntia, 2 päivää, 1 viikko, 2 viikkoa, 1 kuukausi tai aina (yksityiskeskustelut, kanavat ja laite kanavalla). Vanhemmat 8 tunnin mykistykset toimivat, kunnes ne vanhenevat. Mykistetyt viestit tallennetaan edelleen; vain ilmoitukset ja ääni ovat pois.
- **Luettelo jakautuu Kanaviin ja Yksityisviesteihin**, kummallakin taittuva otsikko, ja kumpikin lajitellaan erikseen — joten kiinnitetty yksityisviesti nousee vain oman osionsa sisällä, ei Kanavat-osion yläpuolelle.

### Keskustelukuplat

Android 11:stä alkaen viestiilmoitus voidaan avata kelluvana **kuplana**, joka pysyy minkä tahansa muun päällä. Napauta ilmoituksen kuplakuvaketta nostaaksesi keskustelun kuplaksi; Android muistaa valinnan keskustelukohtaisesti, ja järjestelmän Kuplat-asetukset määräävät, tarjotaanko niitä ylipäätään.

### Viestien tilat

Tilateksti näkyy vain **omien** lähtevien viestiesi alla (muiden lähettämissä viesteissä ei ole tilatekstiä):

| Tila | Merkitys |
|-------|---------|
| Lähetetään... | Jonossa tai jo annettu solmullesi, ei vielä ratkaistu kumpaankaan suuntaan. Molemmat vaiheet käyttävät samaa tekstiä, mutta kuvake ja väri muuttuvat edistyessä — keltainen latauspilvi jonossa, sininen nuoli, kun solmusi on vastaanottanut sen |
| Toimitettu vastaanottajalle | Yksityisviestille tuli kuittaus takaisin |
| Toimitettu vastaanottajalle · todistettu | Vahvin vahvistus. Kuittaus sisälsi todisteen, jonka vain vastaanottaja olisi voinut tuottaa. Vaatii laitteohjelmiston 2.8.1 tai uudemman |
| Toimitustodiste epäonnistui | Joku kuittasi viestin ilman avainta, jonka vain vastaanottaja hallitsee, joten kuittaus ei osoita, että vastaanottaja sen sai |
| Toimitettu verkkoon | Kanavalähetykselle viesti saavutti verkon (lähetyksissä ei ole vastaanottajakohtaista kuittausta) |
| Välitetty, vastaanottaja ei vahvistanut | Yksityisviestille — näytetään varoitusvärillä: viesti välitettiin, mutta kuittausta ei ole vielä tullut takaisin |
| Reititys SF++-ketjun kautta… | Reititetään tai puskuroidaan Store & Forward Plus Plus -ketjun kautta |
| Vahvistettu SF++-ketjulla | Vahvistettu toimitus SF++-ketjun kautta |
| Virhe | Toimitus epäonnistui — napauta tilaa nähdäksesi tarkan syyn (katso [Toimitusvirheet](#toimitusvirheet)) |

Napauta mitä tahansa lähettämäsi viestin tilaa avataksesi toimitustiedot. Epäonnistuneelle viestille tai yksityisviestille, joka on merkitty **Välitetty, vastaanottaja ei vahvistanut**, valitse **Lähetä uudelleen** lähettääksesi sen uudelleen. Viesti säilyttää paikkansa keskustelussa, ja sen tila alkaa alusta. **Lähetä uudelleen** ei ole tarjolla **Kanava/avain ei täsmää** tai **Viesti on liian suuri lähetettäväksi** -virheille, joita toinen yritys ei korjaa, eikä arkistoidussa keskustelussa.

Sama ikkuna kertoo välittävän solmun: kanavaviestille solmun, joka välitti sen, ja yksityisviestille solmun, joka välitti kuittauksen takaisin, esimerkiksi **Kuittaus välitti Ridge (0x5A)**. Paketti kantaa vain välittäjän solmu-ID:n viimeisen tavun, joten nimi on sovelluksen paras arvaus tuntemiensa solmujen joukosta, ja se voi olla väärin. Riviä ei näy, kun välittäjää ei kirjattu, kun kuittaus tuli suoraan vastaanottajalta tai kun solmusi sai sen MQTT:n kautta. Kuittaus, joka kulki MQTT-sillan läpi ja tuli solmullesi sitten LoRa:n kautta, nimeää viimeisen LoRa-välittäjänsä, jos solmussasi on laitteohjelmisto 2.7.5 tai uudempi.

### Toimitusvirheet

Kun viesti ei toimitu, virheilmaisin kertoo, mikä meni pieleen:

| Virhe | Merkitys | Mitä tehdä |
|-------|---------|------------|
| Ei reittiä | Kohdesolmuun ei ole polkua | Vastaanottaja voi olla offline-tilassa tai verkon kantaman ulkopuolella. Yritä myöhemmin tai siirry lähemmäs. |
| Ei radiorajapintaa | Lähettämiseen ei ole radiorajapintaa | Tarkista, että solmusi on yhdistetty ja käytettävissä. |
| Toimitus verkkoon epäonnistui | Uudelleenyritykset loppuivat. Sama tunniste kattaa kolme taustasyytä — välittäjä kieltäytyy (NAK), tavallinen aikakatkaisu ja uudelleenlähetykset loppuvat. Viesti, jonka välittäjä jo kuittasi, pysyy tilassa **Toimitettu verkkoon** tai **Välitetty, vastaanottaja ei vahvistanut**, kun sen uudelleenlähetykset loppuvat | Siirry lähemmäs, paranna signaalia tai odota olosuhteiden paranemista. Napauta virhettä nähdäksesi tarkan syyn. |
| Nopeusrajoitus | Verkko kuristaa sinua, koska lähetät liian nopeasti | Odota ennen seuraavaa lähetystä. |
| Ei valtuuksia | Kohde kieltäytyi pyynnöstä | Tarkista, että sinulla on oikea kanava ja avaimet kyseiselle solmulle. |
| Vastaanottaja tarvitsee avaimesi | Yksityisviestin salausta ei voitu suorittaa, koska toisella solmulla ei ole vielä julkista avaintasi | Vaihda solmutiedot — avain kulkee niiden mukana. Yleinen ensimmäisessä yksityisviestissä uudelle yhteystiedolle. |
| Vastaanottajan avain puuttuu | Sinulla ei ole vastaanottajan julkista avainta | Odota, että hänen solmutietonsa saapuvat, tai pyydä häntä lähettämään ne. |
| Salattua viestiä ei voitu lähettää | Salaus epäonnistui tälle yksityisviestille | Varmista, että molemmat solmut ovat vaihtaneet avaimet ja että niillä on yhteensopiva laitteohjelmisto. |
| Etäyhteyden ylläpitosessio vanheni | Etähallinnan sessio aikakatkaistiin | Avaa etäsolmun asetukset uudelleen aloittaaksesi uuden session. |
| Ylläpitoavain ei ole valtuutettu | Kohdesolmu ei hyväksy ylläpitoavaintasi | Varmista, että ylläpitoavain täsmää molemmissa solmuissa. |
| Kanava/avain ei täsmää | Kohdekanava tai -avain ei täsmää | Varmista, että molemmat solmut jakavat saman kanavan ja PSK:n. |
| Viesti on liian suuri lähetettäväksi | Viesti ylittää enimmäiskoon | Lyhennä viestiä ja yritä uudelleen. |
| Sovellus ei vastannut | Sovellus tai laajennus ei vastannut pyyntöön | Yritä uudelleen tai tarkista kohdesovelluksen tai moduulin tila. |
| Lähetysajan raja | Alueellinen lähetysaikaraja on täynnä | Odota, että lähetysjakso nollautuu. |
| Virheellinen pyyntö | Viallinen tai virheellinen pyyntö | Yritä uudelleen päivittämisen tai sovelluksen uudelleenkäynnistyksen jälkeen, jos ongelma jatkuu. |

> 💡 **Vinkki:** Useimmat toimitusvirheet korjaantuvat itsestään. Jos solmu on ajoittain tavoitettavissa, verkko yrittää uudelleen. Pysyville **Ei reittiä** -virheille tarkista, että välittävät reitittäjäsolmut ovat verkossa.

## Viestiominaisuudet

### Pikaviestit

Valmiiksi määritetyt viestit nopeaan viestintään, kun kirjoittaminen on hankalaa (hanskat, pieni näyttö, kiire):

- Pikaviestirivi on piilotettu, kunnes kytket sen päälle. Avaa keskustelu, napauta yläpalkin ylivuotovalikkoa ja napauta sitten **Näytä pikaviestivalikko**. **Piilota pikaviestivalikko** laittaa rivin takaisin pois.
- Rivillä on yksi sisäänrakennettu merkintä: 🔔 hälytyskello. Se lisää hälytysviestin, jossa on kellomerkki, jonka tukevat asiakkaat merkitsevät hälytykseksi. Kaikki muut rivin painikkeet ovat sinun luomiasi.
- Lisää, muokkaa, järjestä ja poista omat merkinnät samasta ylivuotovalikosta — napauta **Pikaviestin asetukset**.

![Pikaviestin vaihtoehto](../../assets/screenshots/messages_quick_chat.png)

Jokaisella pikaviestin merkinnällä on **Nimi** — painikkeen teksti, enintään viisi merkkiä, aina isoilla kirjaimilla, ja täytetty puolestasi viestitekstistä — sekä **Viesti**, jonka se kantaa. Kytkin määrää, mitä painikkeen napautus tekee. Uusi merkintä alkaa asennosta **Lähetä heti**, joten napautus lähettää viestin suoraan; kytke kytkin pois, ja nimike muuttuu muotoon **Lisää viestiin**, joka laittaa tekstin syöttökenttään muokattavaksi ennen lähettämistä.

![Uusi pikaviestin ikkuna, jossa nimi, viesti ja heti lähetettävä -kytkin](../../assets/screenshots/messages_edit_quick_chat.png)

### Viestien haku

Haku kattaa minkä tahansa keskustelun koko historian chat-näytöltä:

1. Avaa keskustelu (kanava tai yksityisviesti).
2. Napauta **hakukuvaketta** yläpalkissa.
3. Kirjoita **Hae viestejä…** -kenttään. Haku toimii kirjoittaessa kaikkien kyseisen keskustelun tallennettujen viestien läpi.
4. Käytä **N / M** -tuloslaskuria ja **edellinen / seuraava** -nuolia siirtyäksesi osumien välillä; osumat korostuvat keskustelussa.

![Viestihaun palkki, jossa tuloslaskuri ja edellinen/seuraava-nuolet](../../assets/screenshots/messages_search_bar.png)

Haku pysyy keskustelussa, josta se avattiin, eikä ulotu muihin kanaviin tai yhteystietoihin. Se etsii puhelimellesi tallennetuista viesteistä, joten se toimii ilman verkkoa.

### Viestisuodatin

Keskustelun ylivuotovalikosta pääsee myös viestisuodattimeen, joka piilottaa viestit, joissa on luettelemiasi sanoja. **Viestisuodatin** avaa sen asetukset, **Näytä N suodatettua** näyttää, mitä se piilotti tässä keskustelussa, ja **Poista suodatin käytöstä täällä** kytkee sen pois vain tästä keskustelusta. Sanalistan löydät kohdasta [Asetukset — Moduulit ja ylläpito](settings-module-admin).

### Viestikuplat

Viestit näkyvät chat-kuplina — lähetetyt viestit oikealla, vastaanotetut vasemmalla. Jokaisessa kuplassa on lähettäjä, aikaleima ja toimitustila. Vastatut viestit näyttävät alkuperäisen viestin lainatun esikatselun vastauksen yläpuolella.

### Tekstin muotoilu

Viesteissä tuetaan kevyttä sisäistä **Markdownia**. Vastaanotetut viestit näyttävät tyylin ilman syntaksimerkkejä:

| Tyyppi | Syntaksi | Näkyy muodossa |
|------|--------|------------|
| Lihavointi | `**lihava**` | **lihava** |
| Kursiivi | `*kursiivi*` | *kursiivi* |
| Yliviivaus | `~~yliviivaus~~` | ~~yliviivaus~~ |
| Koodi rivissä | `` `koodi` `` | tasavälinen `koodi` |
| Linkki | `[nimi](https://example.com)` | napautettava **nimi** |

Kun kirjoitat, aseta kohdistin viestikenttään ja kirjoita vähintään kolme merkkiä, niin syötön alle ilmestyy **muotoilupalkki**. Valitse teksti ja napauta tyyliä kääröäksesi sen (napauta uudelleen poistaaksesi); ilman valintaa tyyli lisää tyhjän parin, kohdistimen ollessa merkkien välissä. Linkkipainike avaa ikkunan URL-osoitteen syöttämistä varten. Kirjoittaessa kenttä näyttää muotoillun tekstin, mutta lähettämäsi viesti sisältää yhä Markdown-merkit.

Muotoilu kulkee verkossa tavallisina merkkeinä, samoina tavuina kuin Apple-asiakas lähettää. Asiakkaat, jotka eivät tue Markdownia (vanhemmat sovellukset, perus-laitteohjelmiston asiakkaat), näyttävät raakamerkit `**`/`~~`. URL-osoitteet, sähköpostiosoitteet ja puhelinnumerot linkitetään automaattisesti, käytit Markdownia tai et.

### Maininnat

Kirjoita viestiin `@` mainitaksesi solmun — valitsin ehdottaa vastaavia yhteystietoja kirjoittaessasi. Vastaanotetussa viestissä maininta näkyy korostettuna sirunä, jossa on solmun nimi; napauta sirua päästäksesi suoraan kyseisen solmun tietosivulle.

### Reaktiot

Reagoi viesteihin emojilla:
- **Paina viestiä pitkään** — tai napauta sitä kahdesti — nostaaksesi pikareaktiopalkin kuplan yläpuolelle. Palkin avaaminen ei lähetä mitään.
- Palkki kulkee vasemmalta: **Lisää viestitoimintoja** (kolme pistettä), **Lisää reaktioita** (plus), sitten käyttämäsi emojit, eniten käytetty aivan lisäyspainikkeen vieressä.
- Napauta palkin emojia lähettääksesi sen; napauta **Lisää reaktioita** avataksesi koko valitsimen, tai mihin tahansa palkin ulkopuolelle sulkeaksesi sen lähettämättä mitään. Reaktio on oikea verkkopaketti, joten se lähtee vain, kun valitset emojin.
- Reaktiot näkyvät viestikuplan alla
- Useat käyttäjät voivat reagoida samaan viestiin
- Voit reagoida omiin tai muiden viesteihin
- Kosketa ja pidä reaktiomerkkiä avataksesi saman palkin
- Napauta reaktiomerkkiä nähdäksesi, kuka reagoi. Vastaanotetussa reaktiossa nimetään solmu, joka sen välitti, ja oman reaktiosi toimitustiedoissa välittäjä nimetään samalla tavalla kuin lähetetyssä viestissä

![Emoji-reaktiomerkit viestin alla](../../assets/screenshots/messages_reaction.png)

Reaktiot käyttävät vähemmän verkon kaistaa kuin täydet tekstiviestit.

### Vastaaminen

**Pyyhkäise viestiä oikealle** vastataksesi siihen — kirjoitin avautuu, ja viesti on lainattu.
Vastauskynnyksen ylittäminen aktivoi toiminnon; vapauttaminen ennen sitä palauttaa viestin paikalleen, eikä mitään lähde.
Vastaus on myös toimintovalikossa, johon pääsee painamalla pitkään ja napauttamalla sitten **Lisää viestitoimintoja**.

### Päiväerottimet

Viestit ryhmitellään päivän mukaan. Jokaisen päivän ensimmäisen viestin yläpuolella oleva erotin näyttää **Tänään** tai **Eilen** kahdelle viimeisimmälle päivälle, ja vanhemmille päiville päivämäärän itsessään.

### Siirry viimeisimpään

Kun selaat keskustelussa taaksepäin, näkyviin tulee siirtymispainike viimeisimpään viestiin. Kun viestejä saapuu, kun olet selaamassa ylhäällä, se nimeää viimeisimmän lähettäjän ja lisää muiden lukemattomien viestien määrän. Luku tarkoittaa viestejä, ei ihmisiä: viisi lukematonta yhdeltä henkilöltä näkyy hänen nimenään **+4**.

### Viestitoiminnot

Paina viestiä pitkään tai napauta sitä kahdesti avataksesi pikareaktiopalkin ja napauta sitten **Lisää viestitoimintoja** (palkin kolmen pisteen kuvake) avataksesi toimintovalikon. Emojirivi kulkee valikon yläosassa — siellä reaktiot ovat. Sen alla **Allekirjoitettu · vahvistettu** näkyy viestissä, jonka allekirjoituksen solmusi tarkisti lähettäjän avaimella, ja **Toimitus todistettu**, **Toimitustodiste epäonnistui** tai **Toimitustodistetta ei tarkistettu** näkyy, kun kuittaus lähettämällesi viestille sisälsi toimitustodisteen. Sen jälkeen tulevat viestin aikaleima ja toimitustila, ja vastaanotetulle viestille solmu, joka välitti sen sinulle, esimerkiksi **Välitti Ridge (0x5A)**. Välittäjää ei näytetä, jos viesti kuultiin suoraan lähettäjältä tai solmusi sai sen MQTT:n kautta. Viesti, joka kulki MQTT-sillan läpi ja tuli solmullesi sitten LoRa:n kautta, näyttää viimeisen LoRa-välittäjänsä, jos solmussasi on laitteohjelmisto 2.7.5 tai uudempi. Sen jälkeen nämä toiminnot:

- **Vastaa** — lainaa viesti vastauksessasi
- **Kopioi** — kopioi viestin teksti leikepöydälle
- **Käännä** — käännä vastaanotettu viesti laitteesi kielelle ja vaihda alkuperäisen ja käännetyn tekstin välillä (vain Google Play -versio; käyttää laitteen omaa käännöstä). Ensimmäinen käännös kielelle pyytää kertaluonteista kielimallin latausta ja kertoo sen koon, ja kääntää viestin, kun lataus on valmis. Jos lataus epäonnistuu tai viesti on jo kielelläsi, sovellus kertoo sen eikä käännä
- **Valitse** — aloita monivalinta, jotta voit toimia useiden viestien kanssa kerralla
- **Mykistä tämän laitteen viestit tällä kanavalla** — (vain kanavat, ei omat viestit) valitse mykistysaika listasta. Viestit tallennetaan edelleen ja ne näkyvät; vain ilmoitukset ja ääni ovat pois, ja vain tällä yhdellä kanavalla. Mykistetyn laitteen nimen viereen ilmestyy pieni kaiutinkuvake, ja sama valikon kohta muuttuu muotoon **Poista tämän laitteen mykistys tällä kanavalla**. Mykistys säilyy sovelluksen uudelleenkäynnistyksen yli
- **Poista** — poista viesti tältä puhelimelta. Se toimii mille tahansa keskustelun viestille, omalle tai muiden, eikä poista sitä kenenkään muun solmulta tai puhelimelta

### Viestin prioriteetti

Sovellus lähettää jokaisen kirjoittamasi viestin samalla oletusprioriteetilla — valittavana ei ole hätä- tai hälytystasoa, eikä mikään sovelluksessa nosta yksityisviestiä kanavalähetyksen yläpuolelle. Mahdollinen priorisointi niiden välillä tapahtuu laitteohjelmistossa, ei täällä. (Sovellus merkitsee joitakin omia sisäisiä liikennetyyppejään, kuten ylläpito- ja reitityspaketteja, luotettaviksi tai taustaliikenteeksi, mutta sitä et hallitse viestieditorista.)

### Viestirajat

- **Enimmäispituus:** 200 tavua (noin 200 merkkiä ASCII-tekstille)
- 200 tavun raja koskee sovelluksen sisäistä kirjoitinta — verkon hyötykuorman raja itsessään on 233 tavua, joten muiden lähettäjien viestit (esim. App Functions) voivat saapua hieman pidempinä
- **Nopeusrajoitus:** Verkko noudattaa ilmaikaan oikeudenmukaisuutta; raskas viestimäärä voidaan kuristaa
- **Toimitus:** Viestit lähetetään automaattisesti uudelleen, jos kuittausta ei tule

## Hyviä käytäntöjä

- Käytä kanavia ryhmän koordinointiin
- Käytä yksityisviestejä yksityiseen henkilöltä henkilölle -viestintään
- Pidä viestit lyhyinä — verkon kaista on rajallinen
- Määritä salaus arkaluonteiseen viestintään

## Aiheeseen liittyvää

- [Solmut](nodes) — napauta solmua aloittaaksesi yksityisviestin
- [Asetukset — Radio ja käyttäjä](settings-radio-user) — määritä kanavien salaus ja esiasetukset
- [MQTT](mqtt) — siltaa kanavaviestit internetiin
- [Kanavan määritys](https://meshtastic.org/docs/configuration/radio/channels) — yksityiskohtaiset kanava-asetukset sivustolla meshtastic.org
