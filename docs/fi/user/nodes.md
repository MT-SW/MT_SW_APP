---
title: Solmut
parent: Käyttöopas
nav_order: 4
last_updated: 2026-12-22
description: Browse, filter, and sort mesh nodes — view details, signal quality, roles, and quick actions.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Solmut

Solmut-näkymä listaa kaikki verkossasi näkyvät solmut.

## Solmuluettelo

Solmuluettelo näyttää kaikki solmut, jotka solmusi on kuullut, mukaan lukien:
- **Solmun nimi** — solmun pitkä nimi tai antamasi näyttönimi (katso [Näyttönimet](#näyttönimet))
- **Lyhyt nimi** — 4-merkkinen tunniste
- **Signaalin laatu** — SNR, RSSI ja laatusana, näytetään vain solmuille, jotka solmusi kuuli suoraan. Koko-ulkoasussa releen kautta tavoitettu solmu näyttää tässä hyppyjensä määrän; solmu, joka kuultiin vain MQTT:n kautta, ei näytä kumpaakaan
- **Viimeksi kuultu** — aika viimeisestä viestinnästä
- **Etäisyys** — arvioitu etäisyys (jos sijainteja jaetaan)
- **Korkeus** — korkeus solmun viimeisestä sijainnista, näytetään vain, kun sijainnissa on korkeustieto
- **Akku** — etäsolmun akun varaustaso (jos telemetria on käytössä)

### Mitä luettelo näyttää

Luettelossa on kaksi tiheyttä, jotka asetetaan kohdassa **Asetukset → Solmun ulkoasu**. **Koko** näyttää kaikki kentät, jotka solmu on ilmoittanut, ja piilottaa ne, joita se ei ole ilmoittanut. **Tiivis** mahtuu ruudulle useampia solmuja ja antaa valita kentät itse: **Virta**, **Viimeksi kuultu aika**, **Suhteellinen viimeksi kuultu aika**, **Etäisyys ja suunta**, **Hyppyjä**, **Signaali (vain suora)**, **Kanava** sekä **Laite ja rooli**. **Ympäristömittaukset** -kytkin koskee molempia tiheyksiä. Kytkimien yläpuolella oleva esikatselu näyttää vaikutuksen ennen kuin poistut näytöltä.

### Solmun alla oleva lisätieto

Jokaisen solmun alla oleva lisärivi koostuu kolmesta osasta, jotka kytketään päälle kohdassa **Asetukset → Solmun ulkoasu**:

- **Ympäristömittaukset** — jännite ja virta anturista (ympäristö- tai virtatelemetriapaketista; akkuprosentin vieressä oleva jännite ei toistu) ylimpänä, ja kaikki sääanturit niiden alla (lämpötila, kosteus, paine, tuuli, sade, valo, UV ja muut). Riviä tulee niin monta kuin tarvitaan.
- **Lisätilastot → Eetteri** — lyhyillä nimillä (ilman niitä, kun **Vain kuvakkeet (ei nimiä)** on päällä). Solmu, jolla on hyppyjen määrä, näyttää ne vain kuvakkeina "Hyppyjä"-rivin oikeasta reunasta, ilman omaa riviä: kanavan käyttöaste ja lähetysaika (muille kuin omalle solmulle, koska oma näkyy jo ylempänä) sekä kohinataso (LNA-korjauksen kanssa, jos se on asetettu).
- **Lisätilastot → Paketit** — erillinen rivi oikeassa reunassa: TX, RX, B (huono), D (kaksoiskappaleet) ja Välit. (välitetyt).
- **Lisätilastot → Laitteisto** — erillinen rivi oikeassa reunassa: suoritin, käytetty muisti (RAM), flash ja PSRAM sekä solmun Wi-Fi-signaalin voimakkuus.

Kaikki kolme tilastovaihtoehtoa ovat oletuksena päällä. Näytetään vain solmun paketeista saatu uusin tieto, ilman historiaa ja ilman reaaliaikaisia mittauksia; jos viimeisessä paketissa ei ollut arvoa, se otetaan aiemmasta paketista. Kentät, joita solmu ei lähetä, piilotetaan.

Näyttö: **Sivut** (yksi sivu kerrallaan; sivut vaihtuvat itsestään, ja pyyhkäisy vasemmalle tai oikealle vaihtaa ne käsin ja pysäyttää automaattisen vaihdon hetkeksi) tai **Kaikki kerralla**. Kytkin **Vain kuvakkeet (ei nimiä)** toimii ulkoasusta riippumatta ja poistaa myös solmukortilta hyppyjen ja kanavan tekstit (täydessä asettelussa); sen vieressä oleva (i)-painike selittää kuvakkeet. Asetusten esikatselu näyttää kaikki kytkimet samanaikaisesti.

### Solmun tilailmaisimet

| Ilmaisin | Merkitys |
|-------|---------|
| Vihreä viimeksi kuultu aika | Solmu kuultiin viimeisen 2 tunnin aikana |
| Tavallinen viimeksi kuultu aika | Solmua ei ole kuultu yli 2 tuntiin |
| Oranssi viimeksi kuultu aika ja yliviivattu signaalikuvake | Solmua ei ole kuultu sen jälkeen, kun solmusi LoRa-asetukset muuttuivat, joten siihen ei voi ottaa yhteyttä täältä |
| Yliviivattu nimi | Solmu, jonka olet jättänyt huomiotta |
| ⭐ Suosikki | Solmu, jonka olet merkinnyt suosikiksi. |

Erillistä "poissa"-tasoa ei ole, mutta oranssi tavoittamaton tila menee vihreän edelle: solmu voi olla linjassa ja silti olla tavoittamaton nykyisillä asetuksillasi. Solmuja, jotka tunnetaan vain MQTT:n kautta, ei merkitä koskaan tavoittamattomiksi. Oranssi tila vaatii, että solmusi on laiteohjelmassa 2.8.1 tai uudempi, koska se on ensimmäinen versio, joka ilmoittaa, mitkä solmut se on kuullut nykyisillä LoRa-asetuksillaan.

### Akun värit luettelossa

Akun varaustaso solmuluettelossa on väritetty, jotta virtatilanteen näkee yhdellä silmäyksellä. Värit ovat samat kuin muualla sovelluksessa:

| Väri | Akun varaustaso | Merkitys |
|-------|---------------|---------|
| Kulta | 50 % ja enemmän (ja ulkoinen virta) | Hyvä |
| Punainen | 20–49 % | Tyydyttävä: on aika miettiä latausta |
| Violetti | alle 20 % | Matala: solmu voi pian pudota verkosta |

Solmu, joka on ulkoisessa virrassa (sovitin, aurinkopaneeli), näkyy täyteen ladattuna.

### Verkon terveys ja värit

Näyttö **Verkon terveys** kertoo, miten kaikki solmut voivat yhtä aikaa. Ylhäällä on rengas, jossa on hyvässä kunnossa olevien solmujen osuus, kunkin tilan solmujen määrä ja se, kuinka monta on verkossa. Jokaisella välilehdellä (Virta, Signaali, Eetteri, Ympäristö, Resurssit, Liikenne, Naapurit) on kuvake sen välilehden huonoimman solmun värissä.

| Väri | Merkitys |
|-------|---------|
| Kulta | Hyvä |
| Punainen | Tyydyttävä |
| Violetti | Huono |
| Valkoinen (vaalealla teemalla musta) | Erittäin huono |
| Harmaa | Ei tietoja arvioon |

Rajat kullakin välilehdellä:

- **Virta**: hyvä: 50 % tai enemmän tai ulkoinen virta; tyydyttävä: 20–49 %; huono: 5–19 %; erittäin huono: alle 5 %.
- **Signaali**: solmun väri seuraa sen kohinatasoa (noise floor) LNA-korjauksen jälkeen, jos se on asetettu: hyvä alle -100 dBm; tyydyttävä välillä -100 ja -90 dBm; huono välillä -90 ja -80 dBm; erittäin huono -80 dBm ja sen yli. Luettelon suuri luku on juuri tämä kohinataso. SNR (kaavioissa, yhteenvedossa ja raportissa) arvioidaan kuten solmulistassa, radion presetin ja asetusten mukaan, katso [Kuinka MT_SW-signaalimittari toimii](signal-meter).
- **Eetteri** (kanavan käyttöaste): hyvä: alle 15 %; tyydyttävä: 15–25 %; huono: 25–40 %; erittäin huono: 40 % ja enemmän.
- **Naapurit**: hyvä: 3 tai enemmän; tyydyttävä: 2; huono: 1; erittäin huono: 0.
- **Ympäristö, Resurssit, Liikenne**: ei väriarviota; kortti näyttää, kuinka moni solmu ilmoittaa tietoja.

Painike **Vain ongelmat** pitää näkyvissä vain huonoiksi tai erittäin huonoiksi arvioidut solmut. Ylärivin (i)-painike muistuttaa näistä väreistä ja rajoista valitun välilehden osalta.

Kun napautat solmua, avautuu sen tiedot. Siellä samat tiedot näkyvät neljällä tavalla: **Viiva** (väritetyin vyöhykkein), **Mittari**, **Palkit** ja **Lämpökartta**. Akulle, SNR:lle ja kanavan käyttöasteelle on lisäksi **Aika kussakin tilassa** -palkki. Ylärivin **Yhteenveto**-kuvake avaa koko verkon yhteenvedon kaavioineen; sen voi jakaa tai tallentaa PDF-, HTML-, Markdown-, teksti- tai CSV-muodossa.

### Solmun roolit

Solmuille voi asettaa eri roolit, jotka vaikuttavat niiden käyttäytymiseen verkossa:

| Rooli | Kuvaus |
|------|-------------|
| Client | Tavallinen loppukäyttäjän solmu |
| Client Base | Käsittelee suosikkisolmujen liikenteen Router Late -prioriteetilla; kaikki muu liikenne kuten Client |
| Client Mute | Vastaanottaa, mutta ei välitä eteenpäin |
| Client Hidden | Kuten Client Mute, lisäksi piiloutuu solmuluettelosta |
| Router | Priorisoi viestien välityksen; pysyy hereillä välittääkseen |
| Router Late | Infrastruktuurisolmu, joka lähettää uudelleen kerran, mutta vasta kaikkien muiden tilojen jälkeen (tarjoaa lisäkattavuutta) |
| ~~Router Client~~ | ⚠️ **Vanhentunut** (poistettu laiteohjelmassa 2.3.15) — ei enää valittavissa; käytä Routeria tai Clientiä |
| ~~Repeater~~ | ⚠️ **Vanhentunut** (poistettu laiteohjelmassa 2.7.11) — ei enää valittavissa; käytä Routeria |
| Tracker | Optimoitu sijainnin lähettämiseen säännöllisin väliajoin |
| Sensor | Optimoitu telemetrian lähettämiseen |
| TAK | Toimii yhteen TAK-järjestelmien kanssa (lähettää ja vastaanottaa CoT-viestejä) |
| TAK Tracker | Vain TAK-sijainnin lähettäminen |
| Lost and Found | Lähettää sijaintinsa oletuskanavalle tekstiviestinä säännöllisin väliajoin, jotta kadonnut solmu voidaan löytää |

### Roolin valinta

Useimpien käyttäjien kannattaa pitää oletusrooli **Client**. Harkitse muuta roolia, kun:

- **Router** — sinulla on solmu kiinteässä, korkeassa paikassa vakaalla virralla (katto, mäen laki). Routerit pysyvät jatkuvasti hereillä välittääkseen viestejä muille ja ovat välttämättömiä verkon kattavuuden laajentamisessa. Älä käytä Routeria akkukäyttöisissä kädessä pidettävissä solmuissa.
- **Router Late** — infrastruktuurisolmu, joka lähettää paketit aina kerran uudelleen, mutta vasta kun kaikki muut reititystilat ovat saaneet vuoronsa. Antaa lisäkattavuutta paikallisille klustereille kilpailematta pääreitittimien kanssa.
- **Client Base** — käsittelee suosikkisolmujesi kanssa liikennöinnin Router Late -prioriteetilla (jolloin nämä viestit saavat lisää välityskattavuutta) ja kaiken muun tavallisena Clientinä.
- **Client Mute** — haluat vastaanottaa verkon liikennettä, mutta et osallistua välitykseen. Hyödyllinen pelkkään seurantaan tarkoitetuille solmuille tai tiheän alueen ruuhkan vähentämiseen.
- **Tracker** — valvomaton solmu, jonka ainoa tehtävä on lähettää GPS-sijaintinsa (esimerkiksi ajoneuvo, lemmikki tai omaisuus). Nukkuu lähetysten välillä säästääkseen akkua.
- **Sensor** — valvomaton solmu, joka raportoi ympäristötelemetriaa (lämpötila, kosteus, ilmanlaatu). Virrankulutus on samankaltainen kuin Trackerilla.
- **TAK / TAK Tracker** — tarvitaan vain, jos yhteistoimitaan ATAK/WinTAK-järjestelmien kanssa. Katso lisätiedot kohdasta [TAK-integraatio](tak).

> 💡 **Vinkki:** Verkko toimii parhaiten, kun useimmat solmut ovat **Client**- tai **Router**-solmuja. Liian monet Client Mute -solmut heikentävät verkon kestävyyttä; liian monta Routeria tiheällä alueella voi aiheuttaa ruuhkaa. Hyvä nyrkkisääntö: yksi Router jokaista 5–10 Clientiä kohden alueellasi.

### Turvallisuusilmaisimet

Jokaisella solmulla on yksi turvallisuuskuvake nimensä vieressä solmuluettelossa. Napauta sitä lukeaksesi sen merkityksen ja valitse siinä ikkunassa **Näytä kaikki merkitykset** koko selitys. Solmun tietonäkymässä sama tila näkyy sanallisesti rivinä **Turvallisuus**, joka avaa saman ikkunan.

| Kuvake | Merkitys | Näytetään |
|------|-----------|-----------|
| Henkilö ja tarkistusmerkki (vihreä) | **Vahvistettu yhteystieto** — olet vahvistanut tämän solmun avaimen henkilökohtaisesti vaihtamalla yhteystietojen QR-koodit, joten sen identiteetti on varmennettu. Vahvin luottamus, jonka luettelo näyttää. Myös oma yhdistetty solmusi saa tämän | Mikä tahansa laiteohjelmaversio |
| Solmut-kuvake ja tarkistusmerkki (vihreä) | **Allekirjoitettu solmu** — tämä solmu allekirjoittaa lähetyksensä identiteettiavaimellaan, joten sen identiteetti pysyy yhtenäisenä ajan mittaan, mutta et ole vahvistanut sitä henkilökohtaisesti. Laiteohjelmassa 2.8 kuvake näkyy pelkän version perusteella, ennen kuin allekirjoitettua lähetystä on kuultu | Laiteohjelma 2.8 tai uudempi, ja mikä tahansa solmu, jonka allekirjoitettu lähetys solmusi on vahvistanut |
| 🔒 Suljettu lukko (vihreä) | **Julkisen avaimen salaus**: julkinen avain on tallessa ja täsmää, joten suorat viestit tähän solmuun salataan, ellei oma solmusi ole lisensoitu | Laiteohjelma ennen 2.8, tai ei ilmoitettua versiota |
| 🔓 Avoin lukko (keltainen) | **Ei julkista avainta**: solmulle ei ole saatu julkista avainta, joten sille ei voi lähettää suoraa viestiä, ellei oma solmusi ole lisensoitu. Pyydä sellainen solmun tietosivun kohdasta **Pyydä käyttäjätiedot** | Laiteohjelma ennen 2.8, tai ei ilmoitettua versiota |
| Yliviivattu avain (punainen) | **Julkisen avaimen ristiriita** — tallennetun avaimen jälkeen solmulle on saapunut eri avain. Selvitä asia ennen kuin luotat siihen | Mikä tahansa laiteohjelmaversio |

Jokainen laiteohjelmassa 2.8 tai uudempi solmu allekirjoittaa lähetyksensä, joten sillä laiteohjelmalla allekirjoitettu tila on perustaso eikä lukkoja näytetä.

Suorat viestit käyttävät julkisen avaimen salausta, joten solmusi tarvitsee toisen solmun julkisen avaimen ennen kuin voi lähettää sen. Se kieltäytyy lähetyksestä sen sijaan, että palaisi kanavan salaukseen. Lisensoitu (Ham) solmu ei tarvitse avainta: se ei koskaan salaa, joten sen suorat viestit lähtevät salaamattomina, ja vain lisensoitu solmu hyväksyy ne. Avaimet saapuvat solmun tietojen mukana, minkä vuoksi avoin lukko yleensä poistuu itsestään, kun solmusta kuullaan kunnolla.

Ristiriita ei koskaan korvaa avainta, jonka jo omistat. Sovellus säilyttää ensimmäisen tallennetun avaimen ja hylkää uuden, kuten laiteohjelmakin tekee, joten satunnainen tai vihamielinen solmun tieto ei voi hiljaa rikkoa salattua viestintää yhteystiedon kanssa. Solmun tietosivu näyttää molemmat avaimet, **Tallennettu julkinen avain** ja **Uusi julkinen avain**; kummankin voi kopioida painamalla pitkään.

Laiteohjelmassa 2.8 solmun numero johdetaan julkisesta avaimesta, mutta avaimen, joka tuottaa valitun numeron, on helppo luoda, joten täsmäävä numero ei todista mitään. Kun molemmat avaimet tuottavat saman solmunumeron, varoitus kertoo tämän.

Vertaa molempia avaimia omistajan kanssa ennen kuin luotat kumpaankaan. Vasta kun omistaja vahvistaa uuden avaimen, esimerkiksi solmun nollauksen jälkeen laiteohjelmalla vanhempi kuin 2.8, paina solmua pitkään kun olet yhteydessä radioosi, valitse **Poista** ja anna kahden solmun vaihtaa avaimet uudelleen. Jos poistat sen aiemmin, solmusi luottaa siihen avaimeen, jonka se kuulee ensin, eikä se välttämättä ole omistajan avain.

## Pikatoiminnot

Solmuluettelosta voit:
- **Napauttaa** solmua nähdäksesi sen tietosivun
- **Painaa pitkään** pikatoimintoja varten:
  - **Viesti**, avataksesi suoran viestin
  - **Aseta näyttönimi**, antaaksesi solmulle [paikallisen nimen](#näyttönimet)
  - **Lisää suosikkeihin** tai **Poista suosikeista**
  - **Mykistä ilmoitukset** tai **Poista mykistys**, näytetään vain, kun oma solmusi on ilmoittanut laiteohjelmasta 2.7.18 tai uudemmasta
  - **Reittijälki**, joka näyttää **Reittijälki N s kuluttua** ja pysyy pois käytöstä 10 sekuntia jokaisen reittijäljityspyynnön jälkeen
  - **Avaa kompassi**, sijainnin omaavalle solmulle
  - **Avaa verkkonäkymä**, sijainnin omaavalle solmulle puhelimella, joka tukee [AR-verkkonäkymää](map-and-waypoints#ar-verkkonäkymä)
  - **Jätä huomiotta** tai **Poista huomiotta jätetyistä**
  - **Poista**

Kun solmu on jätetty huomiotta, sen suosikki-, viesti-, reittijälki- ja poistotoiminnot ovat pois käytöstä.

Kun painat pitkään **omaa solmuasi**, saat sen oman valikon, jossa on vain nämä toiminnot, kukin näkyy vain, kun solmu on yhdistetty:

- **Päivitä tila** avaa Käyttäjä-asetukset-näytön, ja tilakenttä on jo valmiiksi kohdistettuna. Se vaatii laiteohjelman 2.7.20 tai uudemman, jossa Tilaviesti-moduuli on mukana. Katso [Asetukset — Radio ja käyttäjä](settings-radio-user) itse kentästä.
- **Muokkaa nimeä** avaa [Asetukset – Radio ja käyttäjä](settings-radio-user), jossa muutat nimen, jonka solmusi lähettää kaikille.
- **Jaa yhteystieto** avaa [yhteystietoikkunan](#yhteystiedon-jakaminen) laiteohjelmassa 2.6.8 tai uudemmassa.

## Yhteystiedon jakaminen

Solmun tietonäytössä napauta **Jaa yhteystieto** saadaksesi linkin ja QR-koodin tälle solmulle. Samasta ikkunasta **Jaa linkki** avaa Android-jakovalikon, jossa QR-koodi on liitteenä kuvana, jotta vastaanottaja voi skannata sen toiselta näytöltä (työpöydällä **Tallenna QR-koodi** tallentaa koodin PNG-kuvana), **Kirjoita NFC-tunnisteeseen** tallentaa sen kirjoitettavaan NFC-tunnisteeseen ja **Kopioi** vie sen leikepöydälle. Kun tämä ikkuna on auki ja edessäsi, puhelin tarjoaa saman linkin myös kaikille NFC-lukijoille, joten joku voi ottaa yhteystiedon koskettamalla puhelintaan omaasi ilman tunnistetta.

Oman yhteystietosi jakaminen näin merkitsee sen henkilökohtaisesti vahvistetuksi, joten sen tuova näkee kuvakkeen **Vahvistettu yhteystieto** eikä allekirjoitettua kuvaketta. Toisen henkilön yhteystiedon välittäminen siirtää vain sen, mitä sovelluksesi on jo tallentanut hänestä.

### Nimikyltin tulostaminen

Android-puhelimessa, jossa on Bluetooth, **Tulosta tarra** samassa ikkunassa tulostaa yhteystiedon nimikylttinä Niimbot D110 -tarrakirjoittimelle, jossa on 12 mm leikattuja tarroja, tai Niimbot B1 -kirjoittimelle, jossa on 50 mm leveitä leikattuja tarroja. Kyltissä on yhteystiedon QR-koodi, lyhyt ja pitkä nimi sekä solmutunnus. D110:llä yksi emoji lyhyenä nimenä istuu oikealla kuin neula, ja pitkä nimi tulee suureksi riviksi.

Tulostusnäkymä näyttää tarran juuri siinä muodossa, jossa se tulostuu. Valitse **Tarran pituus** rullan mukaan: D110:llä 30 mm tai 40 mm, jolloin 40 mm tarrassa on otsikkokaista, ja B1:llä 30 mm, 50 mm pyöreä tai 80 mm. B1 tulostaa kortin, jonka yläreunassa on otsikkokaista, nimet ja solmutunnus vasemmalla ja QR-koodi oikealla; 80 mm kortti on sama, mutta suurempi. Pyöreässä tarrassa kaistale on yläreunassa, lyhyt nimi QR-koodin yllä ja pitkä nimi sekä solmutunnus sen alla. Näkymä asettelee tarran D110:lle, kunnes B1 on yhdistetty, ja siitä lähtien viimeksi käytetylle kirjoittimelle. Kytke kirjoitin päälle, sulje Niimbot-sovellus, jos se on auki, ja napauta kirjoitinta, kun se ilmestyy kohtaan **Kirjoitin**, ja napauta sitten **Tulosta**. Sovellus muistaa pituuden ja kirjoittimen ja yhdistää siihen uudelleen seuraavan kerran, kun se on päällä ja näkymä auki. Kirjoittimella on oma Bluetooth-yhteys, joten solmusi pysyy yhdistettynä.

Liian pitkä pitkä nimi, joka tekisi QR-koodista liian tiheän skannattavaksi, lyhennetään vain koodin sisällä, ei tarrassa. Liian pitkä nimi, joka ei mahdu tarraan, katkaistaan pisteillä (…). Kun kirjoitin pysähtyy, näkymä kertoo syyn, esimerkiksi auki olevan kannen tai loppuneet tarrat.

Jos haluat lisätä jonkun muun yhteystiedon, käytä solmuluettelon tuontipainiketta ja valitse **Skannaa jaettu yhteystieto QR-koodilla**, **Skannaa jaettu yhteystieto NFC:llä** tai **Syötä jaetun yhteystiedon osoite**. Sovellus pyytää vahvistamaan kysymyksellä **Tuodaanko jaettu yhteystieto?** ja varoittaa, jos yhteystieto on jo tallessa.

## Näyttönimet

Voit antaa mille tahansa solmulle paikallisen näyttönimen, joka korvaa sen pitkän nimen solmuluettelossa, solmun tiedoissa, viesteissä, ilmoituksissa, kartoilla ja solmuseurantawidgetissä. Aseta se solmun pitkän painalluksen valikosta (**Aseta näyttönimi**) tai kortista **Näyttönimi** solmun tiedoissa. Tyhjän nimen tallentaminen poistaa sen. Nimet ovat enintään 36 tavua UTF-8-muodossa, sama raja kuin Apple-sovelluksessa.

Avatar näyttää aina solmun lähettämän lyhyen nimen. Kun näyttönimi on asetettu, solmun tiedoissa näytetään nimen alla rivillä **Pitkä nimi** solmun lähettämä pitkä nimi, jotta todellinen nimi pysyy luettavana.

Näyttönimet tallennetaan vain tälle laitteelle. Niitä ei koskaan lähetetä verkkoon tai luovuteta toiselle sovellukselle, joten QR-koodit, yhteystietojen jakaminen, sijainnin avaaminen karttasovelluksessa sekä viesti-, solmutietokanta- ja GPX-viennit käyttävät solmun todellista nimeä. Sovelluksen varmuuskopiot sisältävät näyttönimet, samoin kuin muistiinpanot. Solmun poistaminen poistaa myös sen näyttönimen.

Myös omalle solmullesi voi antaa näyttönimen kortista **Näyttönimi**. Kohta **Muokkaa nimeä** oman solmusi pitkän painalluksen valikossa tekee jotain muuta: se muuttaa nimen, jonka solmusi lähettää kaikille.

## Suodatus ja lajittelu

### Tekstihaku

Kirjoita kenttään **Suodatin** suodattaaksesi solmuja pitkän nimen, lyhyen nimen, solmutunnuksen (heksadesimaalina tai desimaalina) tai tilaviestin mukaan. Luettelo päivittyy kirjoittaessasi, ja kentän yläpuolella oleva rivi laskee verkossa olevat, näytetyt ja kaikki solmut.

### Suodatinkytkimet

Hakukentän lopussa oleva lajittelupainike avaa valikon, jossa lajitteluvaihtoehdot ovat kohdassa **Lajittele**, ja nämä kytkimet kohdassa **Suodata**.

| Suodatin | Kuvaus |
|--------|-------------|
| **Piilota offline-solmut** | Näytä vain solmut, jotka on kuultu viimeisen 2 tunnin aikana |
| **Näytä vain suoraan yhteydessä olevat solmut** | Näytä vain solmut, jotka solmusi kuuli suoraan LoRa:lla ilman välissä olevaa releetä. MQTT:n kautta kuulluat solmut jätetään pois |
| **Sisällytä tuntemattomat** | Näytä solmut, jotka eivät ole vielä lähettäneet käyttäjätietoja. **Oletuksena päällä**, jotta ennen tietojen saapumista kuultu solmu pysyy näkyvissä; nämä saavat merkin, joka kertoo tietojen olevan puutteellisia, eikä niille voi lähettää suoraa viestiä, ennen kuin käyttäjätiedot tuovat julkisen avaimen, ellei oma solmusi ole lisensoitu. Lisensoitu solmu vastaanottaa viestin vain, jos oma solmusi on lisensoitu |
| **Sulje pois infrastruktuuri** | Piilota infrastruktuurirooliset solmut (Router, Router Late, Client Base ja vanhat Repeater-solmut) ja kaikki solmut, joille ei voi lähettää viestiä, roolista riippumatta |
| **Sulje pois MQTT** | Piilota solmut, jotka on kuultu vain MQTT-internetsillan kautta |
| **Piilota kuulemattomat solmut** | Piilota solmut, joita oma solmusi ei ole kuullut LoRa-asetusten muuttumisen jälkeen. Oletuksena pois päältä, eikä tee mitään, ellei solmusi käytä laiteohjelmaa 2.8.1 tai uudempaa |
| **Vain allekirjoitetut** | Näytä vain solmut, joiden allekirjoitettuja lähetyksiä solmusi on oikeasti kuullut ja vahvistanut. Tiukempi kuin kuvake: solmu 2.8:ssa näkyy allekirjoitettuna laiteohjelmaversionsa perusteella, ennen kuin allekirjoitettu lähetys saapuu, ja vanhemmalla laiteohjelmalla henkilökohtaisesti vahvistettu yhteystieto ei ole lainkaan allekirjoitettu |
| **Vain salatut** | Näytä solmut, joilla on tallessa vastaava julkinen avain, eli avain, jota salattu suora viesti tarvitsee. Avainristiriidan omaava solmu jätetään pois |
| **Näytä vain huomiotta jätetyt solmut** | Korvaa luettelo solmuilla, jotka olet jättänyt huomiotta. Kaikki muut solmut piilotetaan tämän ollessa päällä, ja luettelon yläreunaan ilmestyy banneri, joka vie takaisin |

### Solmut, joita ei ole kuultu nykyisillä asetuksilla

Kun solmusi LoRa-asetukset muuttuvat, esimerkiksi eri esiasetus, alue tai taajuuslohko, vanhoilla asetuksilla kuullut solmut ovat yhä luettelossa, mutta niihin ei enää voi ottaa yhteyttä. Laiteohjelmassa 2.8.1 tai uudemmassa sovellus merkitsee ne oranssilla viimeksi kuultu -ajalla ja yliviivatulla signaalikuvakkeella ja näyttää luettelon yläreunassa bannerin: **N solmua ei kuultu nykyisillä LoRa-asetuksillasi**. Laskuri ei sisällä suosikkejasi, omaa solmuasi eikä solmuja, jotka on kuultu vain MQTT:n kautta.

Banneri tarjoaa kaksi toimintoa:

- **Säilytä** sulkee bannerin ja jättää kaikki solmut paikoilleen. Sovellus muistaa valinnan kullekin solmulle, joten banneri palaa vain solmuille, joita et ole säilyttänyt. Säilytetty solmu, jonka solmusi kuulee uudelleen, unohdetaan, ja se lasketaan uudelleen myöhemmän asetusmuutoksen jälkeen.
- **Poista** pyytää vahvistuksen ja poistaa kaikki bannerin laskemat solmut.

**Poista** on joukkopoisto eikä sitä voi peruuttaa, joten käytä **Säilytä**-toimintoa, jos aiot palata vanhoihin asetuksiin. Poistetut solmut ilmestyvät uudelleen, jos solmusi kuulee ne.

**Piilota kuulemattomat solmut** -suodatin piilottaa samat solmut poistamatta mitään.

### Lajitteluvaihtoehdot

| Lajittelu | Kuvaus |
|------|-------------|
| **Viimeksi kuultu** | Viimeksi kuullut solmut ensin |
| **A–Ö** | Lajiteltu solmun pitkän nimen mukaan |
| **Etäisyys** | Lähimmät solmut ensin (vaatii sijaintien jakamisen) |
| **Hyppyjä** | Vähiten releitä ensin |
| **Kanava** | Ryhmitelty kanavaindeksin mukaan |
| **MQTT:n kautta** | Ryhmitelty MQTT:n ja suoran kuulemisen mukaan |
| **Suosikin kautta** (oletus) | Suosikkisolmut ensin, sitten muut |

## Solmut hyppyjen mukaan

Napauta sovellusrivin hyppykaavio-kuvaketta solmuluettelossa avataksesi **Solmut hyppyjen mukaan** -näkymän, pylväskaavion siitä, kuinka monta solmua on kullakin hyppyetäisyydellä (0 = suora, 1 = yksi relee välissä ja niin edelleen). Suodata kaavio viimeksi kuultu -ajanjaksolla — **Kaikki**, **1 tunti**, **8 tuntia** tai **24 h** — vertaillaksesi viimeistä tuntia pidempään ajanjaksoon ja arvioidaksesi, kuinka vilkas ja levinnyt paikallinen verkkosi on.

## Solmun tiedot

Solmua napauttamalla avautuu tietonäkymä, jossa on kattavat tiedot. Katso [Solmun mittarit](node-metrics) kaikki tiedot mittareista ja telemetriasta.

Signaalin laatu arvioidaan modeemin esiasetuksen mukaan. Sama SNR voi olla hyvä pitkän kantaman esiasetuksella ja heikko nopeammalla. Myös traceroute- ja naapuritietojen SNR-värit käyttävät tätä esiasetusta. RSSI-tekstillä on omat voimakkuusvärinsä; se vaikuttaa laatuarvioon vain, kun myös kohinatasolukema on saatavilla.

Tiedot-kortissa näkyy solmun lyhyt nimi, rooli, tilaviesti, tunnukset, viimeksi kuultu aika, hyppyjä, käynnissäoloaika, SNR ja RSSI, kuljetus, jonka kautta se kuultiin viimeksi, sen **Turvallisuus**-tila sekä julkinen avain:

![Solmun tietojen osio](../../assets/screenshots/nodes_detail_section.png)

Rivin tilailmaisimet näyttävät tärkeimmät mittarit yhdellä silmäyksellä:

| Ilmaisin | Kuvakaappaus |
|-----------|------------|
| Signaalin laatu | ![Signaali](../../assets/screenshots/nodes_signal_info.png) |
| Akun varaus | ![Akku](../../assets/screenshots/nodes_battery_info.png) |
| Hyppyjen määrä | ![Hyppyjä](../../assets/screenshots/nodes_hops_info.png) |
| Viimeksi kuultu | ![Viimeksi kuultu](../../assets/screenshots/nodes_last_heard.png) |
| Etäisyys | ![Etäisyys](../../assets/screenshots/nodes_distance_info.png) |

### Laitteiston tuen tila

Kun solmun laitteisto tunnistetaan, tietonäkymä nimeää laitteen ja merkitsee sen tukitilan. Tieto tulee alkuperäisen projektin laiterekisteristä, ei sovelluksesta:

| Merkki | Merkitys |
| --- | --- |
| Ruusuke (vihreä) | **Tuettu** — laitteisto, jota alkuperäinen projekti aktiivisesti tukee |
| Jakoavain (taivaansininen) | **Itsenäisen valmistajan laitteisto** — itsenäisen valmistajan rakentama ja testaama, näytetään omalla portaallaan riippumatta siitä, onko projekti jo nostanut sen |
| Varmistamaton (punainen) | **Yhteisön tukema** — laitteisto, jota projekti ei aktiivisesti tue, mukaan lukien vanhat kortit |

Merkin kanssa näkyy aina teksti, joten tila ei välity pelkällä värillä.

### 3D-laitemalli

Kun Meshtastic-web-flasherilla on 3D-malli solmun laitteistosta, tietonäytön laitekuvassa on 3D-merkki. Napauta sitä avataksesi mallin koko näytön kokoisena; vetämällä malli kääntyy. Google Play -versioissa **Näytä omassa tilassasi** asettaa mallin oikeassa koossa todelliselle pinnalle ARCoren avulla, ja Android 10:stä alkaen suljinpainike tallentaa näkymän kansioon Kuvat/MT_SW. FOSS- ja työpöytäversiot näyttävät mallin ilman AR-näkymää.

Mallia voi pyörittää myös selaimessa sekä iPhonella ja iPadilla, niin ikään ilman AR-näkymää.

Banaanipainike (**Banaani mittakaavaksi**) asettaa oikeankokoisen banaanin laitteen viereen sekä mallikatselimessa että AR-näkymässä. Banaani on 185 mm (7,3 tuumaa) korkea, joten se näyttää laitteen koon. Se on pois päältä aina, kun avaat mallin.

### Laitelinkit ("Haluan yhden")

Kun solmun laitteisto tunnistetaan, tietonäkymä näyttää taitettavan osion **"Haluan yhden"**, jossa on linkit paikkoihin, joista laitteen voi ostaa tai josta siitä voi lisätä tietoa: valmistajan tuotesivu, tuotevariantit ja alueelliset markkinapaikkailmoitukset (kuten AliExpress, Amazon ja tuetut jälleenmyyjät), suodatettuna maasi mukaan. Jokainen linkki avautuu `msh.to`-uudelleenohjauspalvelun kautta. Laitteilla, joille ei ole sopivia linkkejä, osiota ei näytetä.

Täydellinen selattava hakemisto kaikista linkeistä on myös kohdassa **Asetukset → Laitelinkit**. Kohta on piilotettu, kun avaat asetukset etäsolmulle.

Osa linkeistä on kumppanilinkkejä. Molemmat paikat kertovat tästä linkkien yläpuolella: tuotelinkit voivat olla kumppanilinkkejä, ja ostoksista voi saada Meshtasticille palkkion.

### Etäkuori

**Avaa pääte**, solmun **Ylläpito**-kortissa, avaa komentokehotteen Linux-solmulle, jossa on `meshtasticd` 2.8.2 tai uudempi. Yhteys kulkee verkon kautta. Solmu hyväksyy sen vain solmulta, jonka julkinen avain on sen **Turvallisuus → Ylläpitäjän avain** -listalla, samalla listalla kuin etähallinta käyttää. Kuori on pois päältä, ellei solmun ylläpitäjä kytke sitä päälle asettamalla `config.yaml`-tiedoston kohtaan `Security` rivin `DMShell: true`. Sovellus käynnistää ensin ylläpitoistunnon, jos sellaista ei ole, ja kortin otsikko kertoo, onko se aktiivinen. Rivi voi näkyä millä tahansa `meshtasticd`-solmulla ennen kuin sovellus tietää sen laiteohjelmaversion; vanhempi solmu kieltäytyy kuoresta, kun se avataan. Pääte vie koko ikkunan. Jos solmu ei koskaan vastaa, näyttö kertoo siitä minuutin kuluttua; solmu, jonka kuori on pois päältä, ei vastaa mitään.

Verkko kuljettaa muutaman sadan tavun sekunnissa, ja pääte on rakennettu sen mukaan:

- Kun solmu on kaiuttanut rivin ensimmäisen merkin, kirjoittamasi teksti näkyy **alleviivattuna** kursorissa, kunnes solmu kaiuttaa sen takaisin. Kehotteessa, joka ei kaiuta, kuten salasanakehotteessa, kirjoitettua ei näytetä ollenkaan; rivitilassa komentokenttä peittää tekstin eikä tallenna sitä historiaan.
- Alaotsikko näyttää mitatun kierrosajan. Kun solmu lakkaa vastaamasta, päätteen yläreunan rivi kertoo, kuinka kauan sitten sitä kuultiin viimeksi.
- Kaksi lisänäppäinriviä antavat **ESC**, **TAB**, nuolet, **HOME**, **END**, **PGUP** ja **PGDN**. **CTRL** ja **ALT** ovat tahmeita: napauta kerran soveltaaksesi seuraavaan näppäimeen, kahdesti lukitaksesi, kolmannen kerran vapauttaaksesi. **CTRL** ja sitten **c** keskeyttää käynnissä olevan komennon. Laitteiston näppäimistön Ctrl ja Alt toimivat tavalliseen tapaan.
- **Rivitila**, **⋮**-valikossa, antaa komentokentän: jokainen komento lähtee yhdellä lähetyksellä, **↑** ja **↓** hakevat aiemmat komennot kysymättä solmulta, ja sirut tarjoavat yleisiä komentoja `meshtasticd`-isännälle. Se on halvin tapa käyttää kuorta kiireisessä verkossa.
- **⋮**-valikosta voi myös liittää leikepöydältä ja muuttaa tekstin kokoa.

Väri, edistymisrivit ja `clear` näkyvät samalla tavalla kuin tavallisessa työpöytäpäätteessä. Koko ruudun ohjelmat, kuten `vi` tai `top`, piirtävät koko ruudun uudelleen jokaisesta näppäimestä, mitä verkko ei kanna, joten pääte näyttää siitä ilmoituksen.

## Kun solmuja ei näy

Luettelo pysyy tyhjänä, kunnes solmusi kuulee toisen solmun.

- **Laitetta ei ole yhdistetty** — sovellus ei ole yhteydessä solmuun. Katso [Yhteydet](connections).
- **Solmuja etsitään** — solmu on yhdistetty ja kuuntelee, mutta mitään ei ole vielä tullut. Tarkista, että sen alue ja modeemin esiasetus vastaavat ympärilläsi olevaa verkkoa, ja pidä **Sisällytä tuntemattomat** päällä, jotta solmu, joka ei ole vielä lähettänyt nimeään, näkyy silti. Katso [Asetukset — Radio ja käyttäjä](settings-radio-user).
- Odottamasi solmu puuttuu — tarkista suodatinkytkimet. **Näytä vain suoraan yhteydessä olevat solmut**, **Sulje pois MQTT** ja **Sulje pois infrastruktuuri** piilottavat kukin kokonaisen solmuryhmän.

## Aiheeseen liittyvät sivut

- [Solmun mittarit](node-metrics) — yksityiskohtaiset telemetrianäkymät kullekin solmulle
- [Viestit ja kanavat](messages-and-channels) — lähetä suora viesti solmulle
- [Kartta ja reittipisteet](map-and-waypoints) — näytä solmujen sijainnit maantieteellisesti
- [Paikallisen verkon löytäminen](discovery) — traceroute ja naapuritiedot topologian tutkimiseen
- [Signaalimittari](signal-meter) — mitä signaalipalkit tarkoittavat
