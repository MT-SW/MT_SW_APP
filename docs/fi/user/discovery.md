---
title: Paikallinen mesh-haku
parent: Käyttöopas
nav_order: 12
last_updated: 2026-11-20
description: Explore your mesh network — the Local Mesh Discovery scanner, traceroute paths, neighbor maps, and node discovery tools.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Paikallinen mesh-haku

Hakutyökalut auttavat ymmärtämään, **miten** mesh-verkkosi on kytketty — mitkä solmut kuulevat toisiaan, mitä polkuja viestit kulkevat ja missä on pullonkauloja tai heikkoja linkkejä.

Sovellus tarjoaa kaksi toisiaan täydentävää lähestymistapaa:

- **Paikallinen mesh-haku (skanneri)** — automaattinen tila, joka kiertää yhdistetyn solmun eri LoRa-esiasetusten läpi, kuuntelee jokaisella ja järjestää, mikä esiasetus toimii parhaiten sijainnissasi.
- **Manuaalinen tutkiminen** — reittiseuranta, naapritiedot ja solmuluettelo, joita voit käyttää milloin tahansa tiettyjen polkujen ja topologian selvittämiseen.

## Paikallinen mesh-haku (skanneri)

Paikallinen mesh-haku on erillinen hakutila, joka auttaa löytämään sijaintisi parhaan LoRa-modeemin esiasetuksen ja näyttää, mitkä solmut ovat aktiivisia kullakin esiasetuksella. Se kiertää yhdistettyä solmua yhden tai useamman valitsemasi esiasetuksen läpi, viipyy kullakin — kuuntelee määrätyn ajan paketteja keräten — ja analysoi sitten tulokset ja järjestää ne.

Yhdistä solmu ja avaa **Asetukset → Lisäasetukset → Paikallinen mesh-haku**. Androidilla **Lisäasetukset**-osio näkyy vain paikallisesti yhdistetylle solmulle, ei koskaan etähallinnan kautta, ja se on harmaana, kunnes sovellus on lukenut solmun asetukset. Hallitulla laitteella sen kohdat ovat pois käytöstä, paitsi **Virheenjäljityspaneeli**, joka lukee sovelluksen paikallisia lokeja ja pysyy käytettävissä. Työpöytäversiossa paikallisella mesh-haulla on oma kohtansa Asetukset-näytössä ilman tätä rajoitusta.

Haku muuttaa solmusi LoRa-asetuksia skannauksen aikana ja palauttaa alkuperäisen kokoonpanosi, kun se on valmis.

Jokainen esiasetus skannataan julkisella meshillä: kyseisen esiasetuksen oletustaajuuspaikka, dekoodattuna oletusjulkisella kanavalla. Jos solmusi käyttää mukautettua taajuuspaikkaa, haku käyttää oletuspaikkaa ja palauttaa omasi, kun se on valmis. Jos ensisijaisella kanavallasi on mukautettu nimi tai avain, haku vaihtaa sen oletusjulkiseen kanavaan ennen ensimmäistä esiasetuksen vaihtoa ja palauttaa kanavasi, kun skannaus päättyy — olipa se valmis, pysäytetty tai epäonnistunut. Kanavan vaihto ei käynnistä solmua uudelleen, joten tämä tapahtuu heti skannauksen alussa ja lopussa.

### Hakun asetukset

Määritä nämä säätimet ennen aloitusta:

| Säädin | Kuvaus |
|---------|-------------|
| **LoRa-esiasetukset** | Valitse yksi tai useampi esiasetus skannattavaksi. Haku viipyy kussakin valitussa esiasetuksessa vuorollaan. |
| **Viipymisaika** | Aika, jonka kuunnellaan kullakin esiasetuksella. Valitse 1, 5, 15, 30, 45, 60, 90, 120 tai 180 minuuttia. Pidemmät viipymisajat keräävät enemmän paketteja ja antavat selkeämmän kuvan, mutta kestävät kauemmin. |
| **Pidä näyttö hereillä** | Pitää näytön päällä hakua varten. Haku itse pitää suorittimen herätyslukon koko ajon ajan ja näyttää ilmoituksen **Skannataan LoRa-esiasetuksia…**, joten se kerää edelleen, vaikka näyttö olisi pois päältä tai sovellus taustalla. |

**Aloita haku** -painike pysyy pois käytöstä — selityksen kanssa — kunnes haku voi käynnistyä. Yleisiä syitä, miksi se on pois käytöstä:

- Solmu **ei ole yhdistetty**.
- Skannattavaksi ei ole valittu **yhtään esiasetusta**.
- Valittu esiasetus käyttää **2,4 GHz**-taajuutta, jota laitteistosi ei tue.

### Live-edistyminen

Hakun käydessä Haku näyttää nykyisen vaiheensa:

| Vaihe | Mitä tapahtuu |
|-------|------------------|
| **Valmistellaan hakua** | Tallennetaan nykyinen LoRa-kokoonpanosi ja ensisijainen kanava sekä valmistaudutaan skannaukseen. |
| **Siirrytään \<preset\>een** | Vaihdetaan solmu seuraavaan testattavaan esiasetukseen. |
| **Yhdistetään uudelleen esiasetuksella \<preset\>** | Muodostetaan yhteys uudelleen esiasetuksen vaihdon jälkeen. |
| **Kuunnellaan esiasetuksella \<preset\>** | Kuunnellaan nykyistä esiasetusta paketteja varten, ja laskuri näyttää ajan seuraavaan vaiheeseen. |
| **Analysoidaan tuloksia** | Käsitellään kerätyt paketit ja järjestetään esiasetukset. |
| **Palautetaan kotiesiasetus** | Palautetaan alkuperäinen LoRa-kokoonpanosi. |
| **Peruutetaan haku** | Napautit **Pysäytä haku** -painiketta; osittaiset tulokset tallennetaan ennen kuin alkuperäinen esiasetus palautetaan. |
| **Haku epäonnistui: \<reason\>** | Haku ei voinut jatkua — useimmiten solmu ei palannut minuutin kuluessa esiasetuksen vaihdosta. Tähän asti kerätyt tulokset tallennetaan, ja alkuperäinen esiasetus palautetaan automaattisesti. |

![Viipymislaskuri, joka näyttää jäljellä olevan ajan nykyisellä esiasetuksella](../../assets/screenshots/discovery_dwell_progress.png)

Jos haku keskeytyy — sovellus suljetaan tai solmu katoaa — sovellus palauttaa alkuperäisen esiasetuksesi ja ensisijaisen kanavasi, kun se seuraavan kerran yhdistää samaan solmuun, ja kertoo sinulle tehneensä niin. Yhdistä sama solmu, jotta palautus tapahtuu; siihen asti solmu pysyy sillä esiasetuksella ja kanavalla, jolle haku jätti sen.

### Tulosten lukeminen

Kun haku on valmis, Haku esittää tuloskortin jokaiselle testatulle esiasetukselle sekä kokonaisyhteenvedon.

![Esiasetuksen tuloskortti sijoituksen ja kerättyjen mittarien kanssa](../../assets/screenshots/discovery_preset_result.png)

Mittareita ovat:

| Mittari | Mitä se kertoo |
|--------|-------------------|
| RF-kunto | Radioympäristön yleinen laatu kyseisellä esiasetuksella. |
| Kanavan käyttöaste | Kuinka vilkkaat ilmatiet olivat viipymisen aikana. |
| Ilmaika | Havaittu lähetysaika. |
| Suoraan vs. välitetyt solmut | Kuinka monta mesh-solmua kuultiin suoraan verrattuna releen kautta. |
| Virheelliset / kaksoispaketit | Virheellisten ja toistuvien pakettien määrät, jotka viittaavat ruuhkaan tai häiriöön. |

Lisäominaisuuksia tuloksissa:

- **Hakuhistoria** — tallennetut istunnot, joihin voit palata; katso tai poista aiemmat haut.
- **Hakukartta** — kartta hakun aikana löydetyistä solmuista.
- **Raportin vienti** — vie raportti PDF-tiedostona Androidilla tai tekstinä muilla alustoilla.

Google Play -versioissa Haku voi luoda laitteella toimivan tekoälyyhteenvedon tuloksistasi (Gemini Nano). FOSS-versiot käyttävät aina algoritmista yhteenvetoa, koska tämä versio jättää pois patentoidun ML Kit -riippuvuuden, joten jokainen versio antaa luettavan tulkinnan haun tuloksista.

## Mesh Beacon

Mesh Beacon antaa solmujen kutsua muita liittymään meshiinsä. Majakoiva solmu lähettää ajoittain kutsun — valinnaisesti mainostaen kanavan, alueen ja modeemin esiasetuksen — jonka lähellä olevat solmut voivat kuulla jo ennen kuin ne jakavat kokoonpanon.

Määritä se kohdassa **Asetukset → Moduulit → Mesh Beacon**. Merkintä näkyy vain solmuissa, joissa on laiteohjelmisto 2.8.0 tai uudempi. Näytön yläosassa on vain luettavissa oleva **Alue**-rivi, joka näyttää alueen, jonka majakka mainostaa: tuo alue ja esiasetus ovat aina ne, joita solmu itse käyttää, joten majakka ei voi kutsua ketään asetuksiin, joita solmusi ei käytä.

- **Kuuntele majakoita** — vastaanota muiden solmujen lähettämät kutsut.
- **Lähetä majakka** — mainosta säännöllisesti tämä mesh lähellä oleville solmuille, valinnaisella **Viestillä** (enintään 60 tavua), **Lähetysvälillä** kiinteistä väleistä 1 tunnista 72 tuntiin ja **Tarjotulla kanavalla**, joka valitaan solmusi omista kanavista. Tarjottu kanava vaaditaan, ja oletuksena on ensisijainen kanavasi. Etähallinnan kautta valitsin tarjoaa vain ensisijaisen kanavan.
- **Lähetyskohteet** — missä majakka todella lähettää. Luettelossa on aina vähintään yksi rivi: ensimmäinen on majakan oma lähetys, ei ylimääräinen. Jokainen rivi valitsee **Kanavan** ja **Lähetysesiasetuksen**. **Lisää kohde** lisää rivin ja **Poista kohde** poistaa rivin — viimeisen rivin poistaminen korvaa sen tuoreella oletuksella eikä tyhjennä luetteloa.

Kaksi ehtoa estää majakan määrityksen:

- **Solmulle ei ole asetettu aluetta.** Näytöllä näkyy vain *Aseta radiosi alue ennen majakan määritystä.* Aseta alue ensin kohdassa **Asetukset → LoRa**.
- **Solmu käyttää mukautettuja LoRa-asetuksia.** Majakka mainostaa modeemin esiasetuksen, jotta muut voivat liittyä, joten solmulla, jolla **Käytä esiasetusta** on pois päältä, ei ole vakiomuotoista esiasetusta tarjottavanaan. Tässä tilassa **Lähetä majakka** voidaan kytkeä pois mutta ei päälle, ja lähetysasetukset ovat vain luettavissa. Kuuntelu ei vaikutu.

Vastaanotetut kutsut näkyvät Haku-näytöllä **Mesh-kutsut**-kortteina. Jokainen kortti näyttää lähettäjän viestin sekä tarjotun kanavan, alueen, esiasetuksen ja signaalin laadun, ja näissä toiminnoissa:

- **Liity** — vaihda tarjottuun kanavaan ja esiasetukseen (viritää solmun uudelleen ja käynnistää sen). Kun tarjous vastaa nykyistä taajuuspaikkaasi, **Lisää kanava** -toiminto lisää sen ilman uudelleenkäynnistystä.
- **Hae** — siemennä Haku-skannaus tarjotulla esiasetuksella, jotta voit kartoittaa tuon meshin ennen liittymistä (näkyy vain, kun majakka tarjoaa esiasetuksen).
- **Hylkää** — jätä kutsu huomiotta.

Majakoiden mainostamat kanavat näkyvät myös hakuasetuksissa nimellä **Majakkakanavat** — valitse yksi sisällyttääksesi sen skannauskohteeksi.

Kutsu meshiin, jossa solmusi on jo, vaimennetaan: ei korttia, ei ilmoitusta eikä **Majakkakanavat**-merkintää. Kanava lasketaan jo olemassa olevaksi vain silloin, kun sekä sen nimi että avain täsmäävät solmusi kanavaan — sama nimi eri avaimella on eri mesh, joten kutsu tavoittaa sinut silti.

## Manuaalinen tutkiminen

Seuraavat työkalut ovat käytettävissä milloin tahansa solmuluettelosta ja solmujen tietonäytöistä. Käytä niitä tiettyjen polkujen tutkimiseen ja topologiakuvan rakentamiseen täyden haun rinnalla tai sen sijaan.

### Reittiseuranta

Reittiseuranta paljastaa tarkan polun, jota viesti kulkee solmustasi mihin tahansa meshin solmuun, joten se on ensimmäinen työkalu yhteysongelmien selvittämiseen.

#### Reittiseurannan ajaminen

1. Siirry kohtaan **Solmut** ja napauta solmua, jonka reitin haluat jäljittää.
2. Solmun tietonäytöllä etsi **Reittiseuranta** **Telemetria**-osiosta ja napauta sen pyyntöpainiketta. Kun tulos saapuu, saman rivin toinen painike avaa reittiseurantalokin, jossa jokainen hyppy on listattu signaalinsa laadun kanssa.

#### Tulosten lukeminen

Reittiseurantatulos näyttää tältä:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Jokainen `⇊`-rivi kahden solmun välillä on yksi releehyppy, ja sen SNR kyseisellä rivillä on vain kyseisen osuuden laatu. Sovellus värittää sen kyseisen esiasetuksen demodulaatiorajan mukaan, ei kiinteän luvun: vihreä rajan yläpuolella, keltainen enintään 5,5 dB sen alapuolella, oranssi enintään 7,5 dB ja punainen tätä alemmas. Raja on Short Fast -esiasetuksella −7,5 dB ja paranee 2,5 dB jokaista levitystekijän vaihetta kohti, joten Long Fast -esiasetuksella se on −17,5 dB — sama SNR näyttää eri esiasetuksilla eri tavalla. Katso [Signaalimittari](signal-meter). Pyyntö, johon tulee myös vastaus, lisää toisen lohkon otsikolla **Route traced back to us:**.

| Mitä katsoa | Mitä se tarkoittaa |
|------------------|---------------|
| Kaikki hypyt näyttävät hyvän SNR:n (vihreä) | Terve polku — viestit kulkevat luotettavasti |
| Yksi hyppy näyttää huonon SNR:n (oranssi tai punainen) | Heikko linkki — tämä releosuus on hauras |
| Monta hyppyä (4+) | Pitkä polku — harkitse solmun siirtämistä lyhentämään sitä |
| Eri polku uudelleenyrityksessä | Mesh mukautuu — useita reittejä on olemassa, merkki redundanssista |

Aja reittiseuranta useita kertoja muutaman minuutin ajan, odottaen 10 sekunnin jäähtymisaikaa pyyntöjen välillä. Jos polku muuttuu, meshissäsi on varareittejä, mikä on merkki hyvin kytketystä verkosta. Releestä, joka ei tallentanut itseään reittiin, näkyy **Tuntematon hyppy**.

#### Reittiseurannan vianmääritys

- **No Response** — Reittiseuranta ei saanut mitään takaisin. Kohdesolmu voi olla offline-tilassa, kantaman ulkopuolella tai eri kanavalla. Tarkista, että molemmat solmut jakavat vähintään yhden kanavan samalla salausavaimella.
- **Rate limited** — Solmusi hylkäsi pyynnön, koska se lähettää yhden reittiseurannan 10 sekunnin välein. Painikkeen rengas laskee, kunnes seuraava on sallittu.
- **Traceroute times out** — Polku voi olla liian pitkä (ylittää hyppyrajan) tai releesolmu on ruuhkautunut. Kokeile nostaa hyppyrajaa kohdasta **Asetukset → LoRa**.
- **Cannot show traceroute map because the start or destination node has no position information** — Polku jäljitettiin, mutta toinen pää ei ole koskaan jakanut sijaintiaan.
- **Asymmetric paths** — Reittiseuranta A→B voi kulkea eri polkua kuin B→A. Tämä on normaalia — radiolevitys ei ole aina symmetrinen.

### Naapritiedot

Naapritiedot-moduuli antaa jokaisen solmun lähettää listan solmuista, joita se voi **suoraan kuulla** (yksi hyppy). Kun useat solmut jakavat naapuriluettelonsa, voit koota koko meshin topologiakartan.

#### Naapritietojen käyttöönotto

1. Siirry kohtaan **Asetukset → Moduulit → Naapritiedot**.
2. Kytke moduuli päälle.
3. Aseta **Päivitysväli**. Sovellus hyväksyy kirjoittamasi arvon; laiteohjelmisto asettaa oman vähimmäisarvonsa ja nollaa sitä pienemmän arvon.
4. Kytke **Lähetä LoRa:n kautta** päälle. Ilman sitä naapuriluettelo menee vain MQTT:hen ja tähän sovellukseen, ei koskaan ilmaan.

Kun moduuli on käytössä ja lähettää LoRa:n kautta, solmusi lähettää ajoittain naapuriluettelonsa. Muut solmut, joissa Naapritiedot on käytössä, tekevät samoin.

#### Naapridatan katselu

- Avaa solmun tietonäyttö ja etsi **Naapritiedot** **Telemetria**-osiosta. Rivi ilmestyy, kun sovellus on vastaanottanut kyseisen solmun naapuriluettelon, tai kun Naapritiedot-moduuli on päällä yhdistetylle solmullesi. Sen pyyntöpainike pyytää solmulta tuoreen listan ja näkyy vain, kun yhdistetyssä solmussasi moduuli on päällä, koska laiteohjelmisto pudottaa naapritiedot solmulta, jolla moduuli on pois päältä. Lokipainike avaa solmun [Naapritietojen lokin](node-metrics#neighbor-info).
- Jokainen naapurimerkintä näyttää suoraan kuullun solmun ja sen signaalin laadun.
- Yhdistä naapridata useista solmuista ymmärtääksesi koko meshin topologian.

> ℹ️ **Huomautus:** Naapritiedot lisäävät ilmaikaa, koska jokainen käytössä oleva solmu lähettää ajoittain naapuriluettelonsa. Laiteohjelmisto ei hyväksy tätä lyhyempää väliä kuin 14400 sekuntia (4 tuntia) juuri tästä syystä; vilkkailla meshilla jätä se 21600 sekunnin oletukseen tai nosta sitä edelleen.

### Solmuluettelo löytämisen työkaluna

Solmuluettelon suodatus ja lajittelu tekevät siitä oman löytämistyökalunsa.

#### Uusien solmujen löytäminen

- Lajittele kohdalla **Viimeksi kuultu** nähdäksesi viimeksi aktiiviset solmut ylimpänä.
- Ota käyttöön **Sisällytä tuntemattomat** nähdäksesi solmut, jotka ovat ilmestyneet meshiin mutta eivät ole vielä lähettäneet käyttäjätietojaan — nämä ovat usein äsken käynnistettyjä solmuja.

#### Yhteyksien arviointi

- Lajittele kohdalla **Hyppyjä päässä** nähdäksesi, mitkä solmut ovat suoraan tavoitettavissa (0 hyppyä) ja mitkä välitetyn kautta.
- Lajittele kohdalla **Etäisyys** löytääksesi lähellä olevat solmut ja varmistaaksesi, että ne ovat tavoitettavissa.
- Käytä **Ohita MQTT** -asetusta keskittyäksesi solmuihin, jotka ovat tavoitettavissa LoRa:lla (ei internet-sillan kautta).

#### Infrastruktuurin tarkastus

- Poista käytöstä **Ohita infrastruktuuri** nähdäksesi Router-, Router Late- ja Client Base -solmut.
- Tarkista niiden signaalin laatu ja viimeksi kuultu -ajat varmistaaksesi, että infrastruktuurisolmusi ovat terveitä.

Katso [Solmut](nodes) täydet tiedot suodatus- ja lajitteluvaihtoehdoista.

## Vinkkejä meshin tutkimiseen

- **Aloita reittiseurannasta** — se antaa välittömästi käyttökelpoista tietoa tietystä polusta.
- **Ota naapritiedot käyttöön tärkeissä solmuissa** — erityisesti reitittimissä, jotta saat kuvan runkoverkosta.
- **Tarkista kartta** — solmujen sijainnit [Kartalla](map-and-waypoints) yhdessä signaalitiedon kanssa auttavat ymmärtämään, miksi jotkin linkit ovat vahvoja ja toiset heikkoja.
- **Vertaa signaalia ajan yli** — käytä [Signaalimittari](signal-meter)-ohjetta SNR- ja RSSI-arvojen oikeaan tulkintaan.

## Aiheeseen liittyvät

- [Solmut](nodes) — solmuluettelo, johon nämä haut täyttyvät
- [Kartta ja reittipisteet](map-and-waypoints) — näe löydetyt solmut maantieteellisesti
- [Signaalimittari](signal-meter) — tulkitse haun raportoima SNR ja RSSI
- [Asetukset — Moduulit ja ylläpito](settings-module-admin) — määritä Mesh Beacon- ja Naapritiedot-moduulit
- [Viestit ja kanavat](messages-and-channels) — liity löytämääsi meshiin ja aloita keskustelu
