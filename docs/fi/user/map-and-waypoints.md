---
title: Kartta ja reittipisteet
parent: Käyttöopas
nav_order: 6
last_updated: 2026-12-22
description: View node positions on the map, create and share waypoints, manage map layers, Site Planner and signal surveys, and control position sharing and privacy.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Kartta ja reittipisteet

Karttanäkymä näyttää verkkosi solmujen maantieteelliset sijainnit sekä jaetut reittipisteet.

Web-sovelluksessa kartta, solmukartat, jäljet, reitityskartta ja löytökartta toimivat MapLibre-kirjastolla, ja [Site Planner](#site-planner) sekä [karttatasot](#karttatasot) toimivat siellä myös. Tuodut tiedostot ja peittoarviot säilyvät, kunnes lataat sivun uudelleen tai suljet selainvälilehden, eikä `.kmz`-tiedostoja voi tuoda. Offline-kartat ja maastolataukset ovat vain Android- ja työpöytäsovelluksissa.

## Karttanäkymä

Kartalla näkyy:
- **Solmujen sijainnit** — värilliset merkit jokaiselle solmulle, joka lähettää sijaintinsa
- **Reittipisteet** — jaetut kiinnostavat kohteet
- **Oma sijaintisi** — nykyinen GPS-sijaintisi

### Solmumerkit

Jokainen solmu, joka lähettää sijaintinsa, näkyy **solmusirunä**, jossa on solmun lyhyt nimi. Siru on värjätty solmun oman tunnusvärin mukaan (pysyvä väri, joka johdetaan solmun numerosta) — sama siru, jota käytetään solmulistassa, joten solmu näyttää samalta kaikkialla. Merkin väri **ei** kerro, onko solmu paikalla vai poissa. Kun solmun sijainti päivittyy reaaliajassa, sen merkki sykähtää hetken. Sirua napauttamalla avautuvat solmun tiedot.

### Kartan ohjaus

- **Zoomaus** — nipistä tai käytä +/- -painikkeita
- **Siirtely** — vedä kartta liikkuaksesi
- **Keskitys** — napauta sijaintipainiketta seurataksesi omaa sijaintiasi
- **Solmun napautus** — napauta solmumerkkiä nähdäksesi sen tiedot

Kelluva työkalurivi tarjoaa pikavalinnat kompassille, karttatyypin ja tasojen valitsimille, solmusuodattimille, Site Plannerille ja sijainnin seurannalle. Napauta kompassia palauttaaksesi pohjoisen ylös, tai napauta sijaintipainiketta seurataksesi nykyistä sijaintiasi. Kun kartta seuraa sinua, kompassi kytkee sen sijaan suunnan lukituksen päälle ja pois, jolloin kartta pyörii puhelimen mukana. **Google Play** -versioissa päivityspainike liittyy riviin, kun verkkotaso näkyy; **FOSS**- ja **Työpöytä**-versioissa päivitä verkkotaso sen omalta riviltä tasolistassa.

![Kartan kelluva työkalurivi, jossa kompassi, suodatin, päivitys ja sijaintipainikkeet](../../assets/screenshots/map_controls_overlay.png)

### Kartan suodatus

Napauta kelluvan työkalurivin suodatinpainiketta avataksesi **Suodata kartta**. **Näyttö** säätää, mitä piirretään: **Vain suosikit**, **Näytä reittipisteet**, **Näytä tarkkuusympyrät** sekä liukusäädin, joka piilottaa solmut, joista ei ole kuultu äskettäin. **Solmujen roolit** on siru jokaiselle laiteroolille sekä **Kaikki**, joka näyttää kaikki roolit; valittu siru tarkoittaa, että rooli näkyy. **Solmut** rajaa joukkoa vielä: **Piilota poissa olevat solmut**, **Näytä vain suorat solmut**, **Vain allekirjoitetut**, **Vain salatut**, **Ohita MQTT**, **Näytä ohitetut solmut** ja **Sisällytä tuntemattomat** — samat säännöt kuin solmulistan [suodatinkytkimissä](nodes).

Suodatinpainikkeen piste tarkoittaa, että vähintään yksi suodatin piilottaa solmuja — tarkista se ennen kuin päätät, että verkko on hiljainen. **Näytä reittipisteet** -kytkimen sammuttaminen piilottaa kaikki reittipisteet, myös omasi. **Näytä ohitetut solmut** lisää ne karttaan sen sijaan, että näyttäisi vain ne — toisin kuin solmulistan **Näytä vain ohitetut solmut**.

## AR-verkkonäkymä

Verkkonäkymä piirtää solmut ja reittipisteet puhelimen kameran kuvan päälle, kukin siihen suuntaan ja korkeuteen, jossa se on, sekä etäisyyden ja sijainnin iän kanssa. Se tarvitsee takakameran ja suuntahaistimen, joten se näkyy vain Android-puhelimissa, joissa on molemmat — sekä Google Play- että FOSS-versioissa. Työpöytäsovelluksessa sitä ei ole. Avautuessaan se pyytää ensin kameran ja sitten sijainnin luvan.

Napauta verkkonäkymän painiketta (**Avaa verkkonäkymä**) kartan painikkeiden joukossa, suunnittelijan vieressä, nähdäksesi koko verkon. Näkymä avautuu ensin **maastopanoraamana**: horisontti ympäri, nähtynä solmusi paikalta (sen sijainti ja korkeus), ja solmut sijoitettuina sitä vasten. Paikkaa vaihdetaan painikkeella "Mistä": oma solmusi (oletus), tämä puhelin, mikä tahansa muu solmu, jonka sijainti on tiedossa, tai käsin kirjoitettu sijainti. Antennin korkeus lasketaan oletuksena solmun korkeudesta ("Solmusta") ja sen voi asettaa käsin (2, 5, 10, 20, 30 m). Solmut piirretään kuten kartalla (värillinen merkki lyhyellä nimellä), ja niillä on **vihreä** reunus, kun ne ovat harjanteen yläpuolella edessään, ja **punainen**, kun harjanne peittää ne. Vedä kääntääksesi näkymää, valitse maaston laajuus (2, 5, 15, 25, 40, 80 tai 100 km; se vain lataa maastoa) ja erikseen "Solmut enintään" (25, 50, 100, 200, 500 tai 1000 km; oletuksena 100 km). Solmut maaston laajuuden ulkopuolella piirretään edelleen, ja niitä piilottavat vain ladatun maaston sisällä olevat kukkulat. Napauta solmua avataksesi sen tiedot. "Asetukset" asettaa näytettävien solmujen antennien korkeuden, radiohorisontin kertoimen (4/3 tai 1 puhtaasti geometriselle), näkökentän (60°–360°), sen että näytetään vain näkyvissä olevat solmut, sekä nimet. "Asetuksissa" voit myös kytkeä päälle **Rakennukset** (oletuksena pois): horisonttia nostavat OpenStreetMapin rakennukset. Lataat ne kerran ("Lataa rakennukset", yhdistetyn radion ympäriltä: kaikki rakennukset 15 km:n säteellä, vain korkeat — kahdeksan kerrosta tai 20 m ja enemmän — 25, 50 tai 100 km:n etäisyydeltä), ja ne luetaan laitteelta, joten panoraaman avaaminen pysyy nopeana; "Poista tallennetut rakennukset" poistaa ne. Kyse on vain geometriasta: näkyvä solmu voi silti olla radioetäisyyden ulkopuolella, minkä suunnittelijan linkkiprofiili ratkaisee. Maasto tulee samasta lähteestä kuin suunnittelija (tarvitaan internet), ja menetelmä on MeshRF:n Horizon-näkymästä (GPL-3.0). Kuvakkeen kuvake yläreunassa vaihtaa kameranäkymään, joka kuvataan alla; kamerasta takaisin palataan panoraamaan. Jälki tai reitityskartta avautuu suoraan kameranäkymään. Näkymää suodatetaan samoilla **Suodata kartta** -asetuksilla kuin karttaa. Solmulistan painamalla pitämisen valikko, solmun tietosivu, sen kompassikuvake, sen sijaintiloki ja reitityskartta avaavat myös näkymän. Solmusta avattuna se näyttää vain sen solmun sekä jäljen tai reitin, josta tulit. Panoraama kääntyy puhelimen mukana (**Kompassi**-painike; näkymää koskettamalla kompassi kytkeytyy pois, jotta voit katsella käsin). **Siirrä**-painike näyttää saman kartan kuin pääkartta (taustakartta, zoomaus, solmut värillisinä merkkeinä) ja keskellä ristin: siirrä sitä ja päästä irti, niin panoraama piirretään uudelleen uudesta paikasta, mistä tahansa alueelta (**Takaisin omaan solmuun** palauttaa oletuspaikan). **Vain suosikit** -kytkin "Asetuksissa" näyttää vain suosikkisolmut. Solmut, jotka eivät lähetä tarkkaa sijaintia, saavat **tarkkuusympyrät**: maahan piirretty ympyrä siirtokartalla ja epävarmuuden kokoinen soikio panoraamassa; ne voi kytkeä pois "Asetuksista". Etäisyys, antennien korkeudet, radiohorisontin kerroin ja solmun etäisyys muistetaan. Näkymä käyttää samoja värejä kuin muu sovellus. "Asetuksissa" on myös **Offline-maasto**: painike "Tallenna maasto" tallentaa laitteelle maaston ympäri paikkaa, josta katsot, kaikille laajuuksille aina valittuun asti kohdassa "Kuinka paljon maastoa tallennetaan" (2, 5, 15, 25, 40, 80 tai 100 km; oletuksena 100 km) (se vie noin kymmenestä muutamaan kymmeneen Mt, ja koko näkyy). Tallennettu maasto toimii ilman internetiä, ja panoraama sekä linkkisuunnittelija käyttävät sitä molemmat; "Poista tallennettu maasto" poistaa sen. Maaston ulkoasu (tasoitetut harjanteet, laaksojen sumu, kallion pinta, metsät, lämmin matalan auringon valo) riippuu **Panoraaman laatu** -asetuksesta kohdassa "Lisäasetukset": _Automaattinen_ (oletus: aloittaa parhaasta ja laskee itse, kun kuva nykii), _Paras_, _Erittäin hyvä_ tai _Hyvä_ (kevyt). Manuaalinen valinta kytkee automaattisen tilan pois. Harjanteet ovat lasimaisen liukuvärin täyttämiä ja niillä on kevyt ääriviiva; kallion ja metsän pinta (rakeisuus ja tummat metsät rinteillä) kytketään päälle erikseen **Kallion ja metsän pinta** -asetuksella (oletuksena pois).

- **Napauta** solmua avataksesi sen tietosivun tai reittipistettä avataksesi sen tiedot.
- **Paina ja pidä** solmua tai reittipistettä löytääksesi sen. Näkymä kertoo, kuinka paljon pitää kääntyä ja kallistua, puhelin naksahtaa lähestyessäsi, ja se sykähtää kerran, kun olet kohteessa.
- Solmu, jonka sijainnin epävarmuus peittää oman paikkasi, ei anna mielekästä suuntaa, joten se menee sen sijaan alareunan tutkaan. Osoita puhelinta alaspäin suurentaaksesi tutkaa.
- Reittipisteiden geoaidat on piirretty ääriviivoin, ja näkymä kertoo, kun olet jonkin sisällä.
- [Signaalikartoituksen](#signaalikartoitus) istunnot, jotka näkyvät kartalla, piirretään ympärillesi maahan samoilla väreillä noin 300 m:n säteelle. Kun kartoitus tallentaa, näkymä kertoo sen lukemien määrällä, joten voit kävellä reitin ja seurata, kuinka peitto täyttyy.

Kun puhelimen sijainnissa ei ole korkeutta, kohteet ovat tasolla kanssasi, ja näkymä kertoo, että korkeus on likimääräinen. Ilman kameran lupaa tai kun puhelin on liian kuuma, näkymä jatkaa kompassina.

## Reittipisteet

Reittipisteet ovat jaettuja kiinnostavia kohteita, jotka kaikki verkkosi jäsenet näkevät.

### Reittipisteen luominen

Solmusi täytyy olla yhdistettynä — kartta ei reagoi painamalla pitämiseen, kun ei ole yhteyttä, koska reittipisteen tallentaminen tarkoittaa sen lähettämistä.

1. Paina karttaa pitkään halutussa kohdassa.
2. Kirjoita nimi ja halutessasi kuvaus.
3. Valitse reittipisteelle kuvake tai emoji.
4. Napauta **Lähetä** jakaaksesi verkkoon.

Reittipisteet lähetetään aina koko verkolle pääkanavalla. Toisin kuin viesti, reittipistettä ei voi osoittaa yhdelle kanavalle eikä lähettää yksityisviestinä.

### Reittipisteen ominaisuudet

| Ominaisuus | Kuvaus |
|----------|-------------|
| Nimi | Lyhyt tunniste (enintään 29 merkkiä) |
| Kuvaus | Valinnainen pidempi kuvaus |
| Kuvake | Kartalla näkyvä merkkiemoji |
| Lukittu | Kun lukittu, vain luoja voi muokata tai poistaa |
| Vanheneminen | Valinnainen automaattisen poiston päivämäärä ja aika |
| Geoaita | Valinnainen sisään- ja ulosmenoilmoitusalue — katso [Reittipisteen geoaidat](#reittipisteen-geoaidat) |

### Reittipisteen vanheneminen

Reittipiste pysyy, kunnes se poistetaan, ellei reittipisteen muokkaimessa kytke **Vanhenee** päälle. Kytkin asettaa vanhenemisen kahdeksan tunnin päähän; muuta sitä **Päivämäärä**- ja **Aika**-valitsimilla. Kun se aika menee ohi, reittipiste poistetaan, mikä sopii tilapäisille merkeille, kuten kokoontumispaikoille, vaaroille tai tapaamispaikoille.

Vanhentuneet reittipisteet piilotetaan kartalta automaattisesti, jotta näyttö ei sotkeudu. Vanhenemislaskuri perustuu valitsemaasi absoluuttiseen aikaan, ei kestoon siitä, kun reittipiste luotiin tai vastaanotettiin.

### Reittipisteen geoaidat

Mikä tahansa reittipiste voi määritellä myös **geoaidan** — hälytysalueen — jotta sinulle tai muille ilmoitetaan, kun solmu tulee siihen tai poistuu siitä:

1. Aseta **geoaidan säde** valmiista siruista (tai **Pois**, jos haluat sen pois päältä), tai napauta **Aseta alue kartalla** ja sitten karttaa kohdasta, johon neulan ympärillä olevan ympyrän pitää ulottua (oma säde).
2. Kun alue on asetettu, kytke päälle **Ilmoita sisäänmenosta** ja/tai **Ilmoita poistumisesta**.
3. Halutessasi kytke **Vain suosikit** päälle rajataksesi hälytykset suosikkisolmuihisi.

Koska reittipisteet (ja niiden geoaidat) lähetetään koko verkolle, oletuksena hälytyksen saa vain **luoja**. Jos joku muu jakaa sinulle geoaidallisen reittipisteen, sen tietonäkymässä on **Ilmoita minulle ylityksistä** -valinta, jolla voit ottaa myös sinulle sisään- ja ulosmenoilmoitukset kyseiseltä reittipisteeltä.

### Reittipisteiden hallinta

- Napauta reittipistettä nähdäksesi sen nimen, kuvauksen ja geoaidan säteen. **Google Play** -versioissa ensimmäinen napautus avaa merkin infokuplan — napauta kuplaa avataksesi itse reittipisteen
- **Lukittuja reittipisteitä** voi muuttaa verkossa vain solmu, joka ne lukitsi
- Lukitsemattomia reittipisteitä voi muokata kuka tahansa verkon jäsen, kun olet yhdistettynä solmuun — tallennus lähettää reittipisteen uudelleen
- Poistoa vahvistaessa poistuu oma kopiosi. Jotta se poistuu myös kaikkien muiden kartalta, valitse poistoikkunasta **Poista kaikilta**; tämä ruutu näkyy vain reittipisteelle, jota saat muokata (lukitsematon tai lukinnut sinä), ja vain kun olet yhdistettynä

## Karttatasot

Napauta kartan tasokuvaketta avataksesi **Hallitse karttatasoja**. Se tuo omia peitekerroksia muodoissa `.kml`, `.kmz` tai GeoJSON, mukaan lukien KMZ-maapeitekerrokset (paikkasidotut kuvat, kuten viedyt karttapohjat tai ilmakuvat), jotka piirtyvät niiden ilmoitettuihin rajoihin. Lisää taso valitsemalla tiedosto painikkeella **Lisää taso**, avaamalla tiedosto MT_SW:ssä tai jakamalla se sovellukseen toisesta sovelluksesta. Tällä tavalla avattu tai jaettu tiedosto hylätään, jos se on yli 50 MB (GeoJSONille 10 MB). **Lisää verkkotaso** ottaa nimen ja `https://`-osoitteen, joka osoittaa KML- tai GeoJSON-tiedostoon (`http://` toimii myös työpöydällä, mutta Androidilla vain `localhost`-osoitteelle); tällainen taso saa sitten oman päivityspainikkeensa tasolistassa. Tasolista vierittyy yhtenä sivuna, joten tasolista pysyy saavutettavissa pitkän ladattujen alueiden luettelon alla. **Google Play** -versioissa kartan työkalurivin päivityspainike lataa uudelleen kaikki näkyvät verkkotasot kerralla.

Tasojen koko on rajattu muistin suojaamiseksi: GeoJSON-taso yli 10 MB ja KML- tai KMZ-taso yli 50 MB hylätään tuonnissa eikä niitä piirretä, ja `.json`-tiedosto, joka ei ole GeoJSON, hylätään. **Google Play** -versioissa taso, jossa on enemmän yksityiskohtia kuin kartalla on tilaa piirtää, jätetään piirtämättä, ja viesti kertoo tason nimen.

Tuodut tasot luetellaan kytkimellä kunkin näyttämiseen tai piilottamiseen ja vaihtoehdolla poistaa se. Jokaisella tasolla — tuodulla tai sisäänrakennetulla peitteellä — on oma läpinäkyvyyden liukusäädin, kun se on päällä, joten peitettä voi himmentää eikä vain sammuttaa. Tämä toimii Google Play -, FOSS- ja **Työpöytä**-versioissa; Työpöytä käyttää samaa tasovarastoa ja tiedostonvalitsinta.

### Site Planner

**Site Planner** arvioi lähettimen RF-peiton ja piirtää sen kartalle värikoodattuna peitteenä. Avaa se kartan työkalurivin Site Planner -painikkeesta tai solmun tietosivulta painikkeella **Arvioi peitto** (näkyy vain solmuille, joiden sijainti tunnetaan). Lomakkeessa on neljä osiota:

- **Asema / lähetin**: nimi, leveys- ja pituusaste, **Lähetysteho (W)**, **Taajuus (MHz)**, **Antennin korkeus (m)** ja **Antennivahvistus (dBi)**. Siruilla, kuten **Käytä nykyisen solmun sijaintia** ja **Käytä kartan keskustaa**, täytetään koordinaatit.
- **Vastaanotin**: **Vastaanottimen herkkyys (dBm)** ja **Vastaanottimen korkeus (m)**.
- **Simulaation asetukset**: **Enimmäisetäisyys (km)**, 1–150.
- **Näyttö**: **Väripaletti**.

Napauta **Arvioi peitto** ajaaksesi arvion. Sovellus laskee arvion itse ITU-R P.1812 -etenemismallilla Mapterhorn-maaston päällä, sekä Google Play-, FOSS-, Työpöytä- että web-sovelluksessa. Maasto ladataan, kun aluetta arvioidaan ensimmäisen kerran, joten tämä vaihe tarvitsee verkkoyhteyden; jos se epäonnistuu, lomake palaa muistutuksella tarkistaa yhteytesi. Valmis arvio lisätään **Hallitse karttatasoja** -näkymään peittoarviotasona, ja kartta siirtyy siihen.

### Signaalikartoitus

Site Planner ennustaa peiton; **Signaalikartoitus** mittaa sen. Kytke **Tallennus** päälle tasolistan alareunasta, ja kävele tai aja radiosi kanssa. Jokainen paketti, jonka radio kuulee LoRa-yhteydellä, kirjataan signaalivoimakkuuden (RSSI ja SNR) ja puhelimesi sijainnin kanssa sillä hetkellä. Kartoitus vain kuuntelee: se ei lähetä mitään verkkoon.

![Signaalikartoituksen hallinta, joka tallentaa istuntoa, värien selitys, lämpökarttakytkin ja kaksi listattua istuntoa](../../assets/screenshots/map_signal_survey.png)

Jokainen kerta, kun kytket **Tallennus** päälle, aloittaa uuden istunnon, ja sen pois kytkeminen lopettaa sen. Istunto piirtyy kartalle tallentaessa: reittisi varrella värillisiä neliöitä, joista kukin edustaa siinä kohdassa otetuista lukemista parasta. Neliöt ovat katutasolla noin 50 m leveitä ja kasvavat loitontaessa, joten kartoitus näkyy kaupunkimittakaavassa.

- **Värit** arvioivat neliön parhaan SNR-arvon suhteessa modeemin esiasetukseen, jolla istunto tallennettiin — sama arvio kuin signaalimittarissa: vihreä on hyvä, keltainen kohtalainen, oranssi heikko ja punainen liian heikko luotettavaan käyttöön. Katso [Signaalimittarin toiminta](signal-meter).
- **Napauta neliötä** nähdäksesi sen SNR- ja RSSI-arvot, kuinka monta lukemaa se sisältää, kuinka monta solmua siellä kuultiin ja milloin viimeinen saapui. Viivat kulkevat neliöstä jokaiseen siellä suoraan kuultuun solmuun, solmun signaalin värillä, jolloin näet, mikä solmu peittää minkä kadun. Viiva päättyy siihen, missä solmu ilmoittaa sijaintinsa, jaetulla tarkkuudella; solmu, joka ei jaa sijaintiaan, ei saa viivaa.
- **Näytä lämpökarttana** korvaa neliöt sujuvalla hehkulla samoilla väreillä. Kukin väri hehkuu siellä, missä reitti kulki tuon arvion neliöiden läpi, joten paikka, jossa seisoit pitkään, ei hehku kirkkaammin kuin ohi ajettu paikka. Neliöitä ei voi napauttaa, kun lämpökartta näkyy.
- **[AR-verkkonäkymässä](#ar-verkkonäkymä)** näkyvät istunnot maalataan ympärillesi maahan.
- **Istunnot** luetellaan kytkimen alla, uusimmat ensin. Silmä näyttää tai piilottaa istunnon kartalta, latauspainike vie sen lukemat CSV-tiedostoksi valitsemaasi paikkaan, ja roskakori poistaa sen.

Tallennus on pois päältä, kunnes kytket sen päälle, ja pysyy päällä, kunnes kytket sen pois tai sovellus sulkeutuu, joten se käyttää sijaintia myös sovelluksen ollessa taustalla. Lukemat säilytetään radiokohtaisesti. Ne pysyvät laitteellasi, ellet vie niitä, ja ne sisältyvät tietokannan varmuuskopioon. Lukema sijoitetaan siihen, missä radio on: radion oman GPS:n mukaan, kun sen viimeisin kiintopiste on alle 15 sekunnin vanha; muuten puhelimen kiintopisteen mukaan, jos se on alle 15 sekunnin vanha ja tarkka 50 m:n tarkkuudella tai jos siinä ei ole tarkkuustietoa. Kiinteällä sijainnilla olevan radion, tai GPS:n, joka ilmoittaa sen olevan paikallaan, lukemat sijoitetaan siihen sijaintiin. Verkon kautta yhdistetylle radiolle puhelimen sijaintia käytetään vain silloin, kun radio ei ilmoita omaa sijaintiaan, koska radio voi olla muualla. Jos kumpaakaan ei ole, mitään ei kirjata; rivi **Tallennus**-kytkimen alla kertoo, mikä puuttuu, ja siinä on painike luvan antamiseen tai sijaintiasetusten avaamiseen. Tallennus on myös keskeytetty, kun mikään radio ei ole yhdistettynä, ja 15 ensimmäistä sekuntia yhdistämisen jälkeen. Signaalikartoitus toimii Androidilla, iPhone/iPad-laitteilla ja työpöydällä. Tietokoneella ei ole omaa sijaintia, joten se käyttää vain yhdistetyn radion GPS-sijaintia; ennen kuin radio on ilmoittanut sen, rivi **Tallennus**-kytkimen alla kertoo odottavansa sitä.

## Sijainnin jakaminen

### Sijainnin jakamisen käyttöönotto

Solmusi jakaa GPS-sijaintinsa seuraavien perusteella:
- **Lähetysväli** — jaa sijainti kiinteällä ajastimella
- **Älykäs sijainti** — jaa vain kun olet liikkunut tarpeeksi kauas; **Vähimmäisväli** asettaa lyhimmän ajan lähetysten välille ja **Vähimmäisetäisyys** sen, kuinka pitkälle sinun täytyy liikkua
- **Kiinteä sijainti** — julkaise syöttämäsi leveys-, pituus- ja korkeusaste GPS-lukeman sijaan
- **GPS-tila** — **Käytössä**, **Pois käytöstä** tai **Ei tässä laitteistossa**; tarjotaan vain, kun **Kiinteä sijainti** on pois päältä

Määritä sijaintikäyttäytyminen kohdassa **Asetukset → Laitteen asetukset → Sijainti**. Asetusten tallennus käynnistää solmun uudelleen. Ilman yhteyttä näyttö avautuu vain luettavana, ja kehote yhdistää ennen kuin mitään voi muuttaa. Täydellisen kenttälistan löydät kohdasta [Asetukset — Radio ja käyttäjä](settings-radio-user).

### Yksityisyys

> 🔒 **Yksityisyys:** Sijaintitiedot lähetetään kaikille kanavasi solmuille. Jos et halua jakaa sijaintiasi, aseta **GPS-tila** asentoon **Pois käytöstä** tai käytä **Kiinteää sijaintia** jossakin muualla. Voit jatkaa sijainnin jakamista ilman tarkkaa paikannusta muokkaamalla kanavaa kohdassa **Asetukset → Kanavat**, kytke **Tarkka sijainti** pois päältä ja aseta liukusäädin sen alle — kanava julkaisee silloin likimääräisen alueen, joka näytetään ± etäisyytenä, tarkan pisteen sijaan. Kanava, jota ei ole suojattu turvallisesti (yhden tavun avain, oletusavain tai ei avainta pääkanavalla tai toissijaisella kanavalla, jonka pääkanava on jokin näistä), ei voi kuljettaa tarkkaa sijaintia: kytkin on pois käytöstä tekstillä "Ei saatavilla kanavalla, jota ei ole suojattu turvallisesti", ja liukusäädin pysähtyy 15 bittiin.

## Karttalähteet

Jokainen versio tarjoaa taustakarttavalitsimen kartan työkalurivistä. **Google Play** -versiot avautuvat Googlen omiin karttatyyppeihin; **FOSS**- ja **Työpöytä**-versiot avautuvat MapLibren vektorityyleihin. Taustakarttavalitsimen alempana kaikki kolme tarjoavat samat rasteritaustakartat:

| Taustakartta | Huomiot |
| --- | --- |
| Normaali / Satelliitti / Maasto / Hybridi | Vain Google Play — Googlen omat karttatyypit |
| Liberty | Oletus FOSS- ja Työpöytä-versioissa. Vektorikatukartta |
| Positron | Vain FOSS ja Työpöytä. Matalan kontrastin vektorikartta; pitää solmumerkit luettavina sen päällä |
| Dark | Vain FOSS ja Työpöytä. Tummille teemoille sopiva vektorikartta |
| OpenStreetMap | Perinteiset rasterikatutiilet |
| OpenTopoMap | Rasterikarttaa topografinen |
| USGS Topo / USGS Imagery | Vain Yhdysvallat |
| Esri Topo / Esri Imagery | Topografinen ja satelliittikuva |

Peitteet voi kytkeä päälle minkä tahansa taustakartan päälle tasolistasta:

- **Sadetutka** — NOAA NEXRAD -heijastavuus (vain Yhdysvallat)
- **Varjostus** — maaston kohoumat verkkolähteestä, vain **FOSS**- ja **Työpöytä**-versioissa; Google Play piirtää varjostuksen ladatusta offline-maastosta. Hyödyllinen selittämään, miksi linkki epäonnistuu, koska LoRa-kantama rajoittuu maaston mukaan

### Oman karttalähteen lisääminen

Minkä tahansa XYZ-laattapäätepisteen voi lisätä taustakartaksi jokaisessa versiossa ja työpöydällä. Avaa **Hallitse mukautettuja karttalähteitä** taustakarttavalitsimen alareunasta ja liitä URL-malli käyttäen `{z}`, `{x}` ja `{y}` — sekä `{s}`, jos palveluntarjoajalla on vuorottelevat alialueet. Esimerkiksi kansallinen karttapalvelu:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

Androidilla mallin täytyy käyttää `https://`-osoitetta; tavallinen `http://` toimii vain `localhost`-osoitteelle.

Laatat tallennetaan levylle, joten panorointi ei lataa uudelleen juuri katsomaasi.

Androidilla sama näyttö tuo myös paikallisen `.mbtiles`-arkiston täysin offline-käyttöä varten.

**FOSS**-versioissa valitse ensin vektoritaustakartta — Liberty, Positron tai Dark — koska lataus on määritelty vektorityyliä vastaan, ja **Aloita lataus** pysyy pois käytöstä rasterin päällä. Rajaa haluamasi alue näytölle ja napauta sitten **Aloita lataus** tasolistan **Välimuistin hallinta** -osiossa: se luo keskeytetyn paketin, joka kattaa nykyisen zoomitason ja kaksi tasoa syvemmälle. Paina paketin rivin toistopainiketta ladataksesi sen. Kun offline-tietokanta avautuu, osiossa näkyy edistymispalkki. Jos sitä ei voi avata, osio kertoo **Offline-kartat eivät ole käytettävissä tällä laitteella** ja **Aloita lataus** pysyy pois käytöstä. Jos aluetta ei voi tallentaa, osio kertoo **Tätä aluetta ei voitu tallentaa offline-käyttöön**.

**Google Play** -versiossa tasolistan **Offline-hallinta** -osio lataa omat offline-alueensa — vesistöt, tiet ja hallinnolliset rajat, jotka on poimittu julkisesta Protomaps-taustakarttadatasta ja piirretty suoraan karttamuotoina eikä rasterilaattoina. Rajaa haluamasi alue, napauta **Aloita lataus**, ja kun se on valmis, kytke **Näytä kartalla** päälle piirtääksesi sen. Kytkin on oletuksena pois, joten lataus ei koskaan peitä live-karttaa pyytämättä. Ilman verkkoa se myös nimeää näkyvissä olevat paikat ja vesistöt. **Työpöytä**-versiossa ei ole offline-taustakarttojen latauksia, vaikka seuraavassa kuvattu offline-maasto toimii siellä.

### Offline-maasto

Varjostus ja korkeuskäyrät voi ladata myös offline-käyttöön, joten ladattu alue näyttää edelleen, miksi linkki epäonnistuu ilman verkkoa. Maastodata tulee Mapterhornilta, ja se mainitaan kartalla. **Google Play** -versiossa jokaisella ladatulla alueella **Offline-hallinnan** listassa on painike **Lataa maasto**. Maasto liittyy alueeseen ja jakaa sen tallennusrajan, ja liian suuri alue pyytää sinua loitontamaan tai valitsemaan pienemmän alueen. Kun maasto on ladattu, painike väistyy kytkimien **Varjostus** ja **Korkeuskäyrät** tieltä; molemmat ovat pois päältä, kunnes kytket ne päälle. Varjostus piirtyy täydellä voimakkuudella yhden zoomitason päähän syvimmästä ladatusta maastosta kyseisessä kohdassa, haalistuu puoleen voimakkuudesta kahden tason päähän ja katoaa kolmen tason päässä; korkeuskäyrät piirtyvät edelleen. **Google Play** -versiossa **Varjostus**-kytkimen päälle kytkeminen tarjoaa myös **Varjosta laaksot** -valinnan, joka on oletuksena pois ja tummentaa laaksot ja rotkot sen mukaan, kuinka vähän taivasta ne näkevät, mistä suunnasta tahansa ne ovat valoa vastaan. **FOSS**- ja **Työpöytä**-versioissa tasolistassa on oma osionsa **Offline-maasto**: rajaa alue, napauta **Aloita lataus**, ja varjostus ja korkeuskäyrät piirtyvät sen jälkeen automaattisesti aina, kun ladattu alue on näkyvissä.

### Offline-tila

Pilleri, jossa lukee **Offline — näytetään välimuistissa oleva karttadata**, ilmestyy kartan päälle aina, kun laitteella ei ole verkkoyhteyttä. **Google Play** -versioissa, jos olet tuonut paikallisen `.mbtiles`-arkiston, kartta vaihtuu siihen automaattisesti heti, kun verkko katkeaa — ei kytkintä muistettavaksi — ja vaihtuu takaisin, kun yhteys palaa, kunhan et ole välissä valinnut toista taustakarttaa itse. **FOSS**-versioissa ladattu offline-alue piirtyy itsenäisesti; pilleri on siellä vain tiedoksi. **Työpöytä** lataa offline-maaston mutta ei taustakarttapaketteja, joten pilleri on siellä myös vain tiedoksi.

## Aiheeseen liittyvää

- [Solmut](nodes) — näytä ja suodata solmulistasi
- [Solmun mittarit](node-metrics) — yksittäisten solmujen signaalin laatu ja sijaintihistoria
- [Paikallinen verkon löytäminen](discovery) — reitityskartta ja naapuritiedot verkon rakenteen ymmärtämiseksi
- [Yksiköt ja kieli](units-and-locale) — etäisyyden ja koordinaattien näyttömuodot

## Etenemiskerros

Karttatasojen asetuksissa on osio **Etenemisen (säävennusteen)**: värillinen kerros näyttää, missä sää laajentaa radiokaistasi kantamaa. Siinä on lajin valinta, läpinäkyvyyden liukusäädin, tuntiliukusäädin (24 tunnin ennuste) ja automaattinen päivitys. Kuvaus: [MT_SW-ominaisuudet](mt-sw-features). Data: Open-Meteo.com (CC BY 4.0). Ennuste ladataan **alueittain**: voit lisätä useita (enintään 8), pienempiä, suurempia, enemmän tai vähemmän yksityiskohtaisia (**Lisää alue tälle näkymälle**, tarkkuusvalinnalla: normaali, yksityiskohtainen, erittäin yksityiskohtainen). Alueet voivat mennä päällekkäin; siellä missä näin käy, hienomman ruudukon alue piirtyy päälle. Jokaisen alueen voi nimetä (nimikenttä lisättäessä; nimeämättömät ovat "Alue 1, 2…"), ja useamman alueen ollessa käytössä niiden rajat piirtyvät kartalle. Jokainen alue poistetaan erikseen roskakorikuvakkeella, ja **Päivitä kaikki alueet** lataa ne kaikki kerralla, kukin omissa rajoissaan. Alueet tallennetaan laitteelle; automaattinen päivitys päivittää ne kaikki yhdessä, kun vanhin ennuste on muutaman tunnin ikäinen.
