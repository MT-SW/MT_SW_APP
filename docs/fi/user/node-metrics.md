---
title: Solmun mittarit
parent: Käyttöopas
nav_order: 5
last_updated: 2026-12-26
description: Telemetry dashboards for each mesh node — device health, environment sensors, air quality, signal quality, power, traceroute, and position history.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Solmun mittarit

Solmun tietonäyttö tarjoaa kattavan telemetrian ja mittarit jokaiselle meshin solmulle.

## Mittarien katselu

1. Siirry kohtaan **Solmut**.
2. Napauta solmua, jonka haluat tarkastaa.
3. Vieritä **Telemetria**-osioon ja etsi haluamasi ryhmä — **Signaalin laatu**, **Laitemittarit**, **Ympäristömittarit**, **Ilmanlaatumittarit**, **Tehomittarit**, **Sijainti** ja muut.
4. Napauta rivin päivityspainiketta pyytääksesi solmulta tuoreen lukeman. Sen vieressä oleva kaaviopainike avaa ryhmän historian ja näkyy, kun solmu on raportoinut tämäntyyppistä telemetriaa.

![Solmun tietonäyttö — paikallinen laite](../../assets/screenshots/nodes_detail_local.png)

**Sijainti**-rivi laajenee näyttämään paikkatiedot solmuille, jotka jakavat GPS-tietoa:

![Sijainnin tiedot rivin sisällä](../../assets/screenshots/nodes_position.png)

> ℹ️ **Huomautus:** Mittarit ovat saatavilla vain, kun etäsolmu on ne raportoinut. Mittarit päivittyvät solmun telemetria-asetuksissa määritettyjen välien mukaan.

## Laitemittarit

Jokaisen solmun raportoima perustieto käyttötilasta:

| Mittari | Kuvaus |
|--------|-------------|
| Akun varaustaso | Akun nykyinen prosenttiosuus |
| Jännite | Akun jännitelukema |
| ChUtil | Prosenttiosuus paikallisesta ilmaajasta käytössä |
| AirUtil | Prosenttiosuus viimeisestä tunnista, jonka solmu lähetti |
| Käyttöaika | Aika viimeisestä uudelleenkäynnistyksestä |

Laitemittareilla ei ole kortteja solmun tietonäytöllä. Käytä sen rivin kaaviopainiketta avataksesi Laitemittarit-näytön, jossa akun varaustaso, jännite, ChUtil ja AirUtil on piirretty ajan yli ja jokainen lukema — käyttöaika mukaan lukien — on listattu aikaleimoineen alapuolella. Valitse aikaväli näytön yläosasta ja käytä sovelluspalkin tallennuskuvaketta viedäksesi näkyvän historian CSV-muodossa.

Telemetrian kaaviot, luettelot ja viennit kattavat solmun viimeiset 10 000 mittausta, jotka pakettiloki säilyttää. Sitä vanhemmista **Kaikki** kertoo tämän aikavälien alla.

> 💡 **Vinkki:** Missä luokka näyttää kortteja — Ympäristö, Ilmanlaatu ja Virta —, kosketa korttia pitkään kopioidaksesi sen arvon leikepöydälle. Kaavionäkymässä nipistä zoomataksesi aikaakselia. Viivan katko tarkoittaa, että solmu oli hiljaa tavallista pidempään, ja piste on mittaus, jolla on katko molemmilla puolilla.

## Ympäristömittarit

Ympäristöanturidata (vaatii yhteensopivan laitteiston):

| Mittari | Anturiesimerkit |
|--------|-----------------|
| Lämpötila | BME280, BME680, SHT31 |
| Kosteus | BME280, BME680, SHT31 |
| Ilmanpaine | BME280, BMP280 |
| Kaasuvastus | BME680 |
| IAQ (ilmanlaatu) | BME680 |

Ympäristömittauksia piirretään ajan suhteen, yksi kaavio yksikköä kohden, pinottuina: lämpötila, kosteus, paine ja jokainen muu solmun raportoima lukema saavat oman kaavionsa, jossa yksikkö on Y-akselilla. Kosteus ja maaperän kosteus kulkevat 0–100 %. Yksikölle ilman dataa ei tule kaaviota. Kaasuvastus on kΩ:ssa ja se on pois päältä, kunnes solmu raportoi siitä johdetun IAQ:n. Napauta sen sirua näyttääksesi sen.

BME680:n **IAQ (sisäilman laatu)** -indeksi on yksi 0–500+ arvo, joka lasketaan kaasuvastuksesta, ja se näytetään seitsemän kaistan asteikolla. Jokaisella kaistalla on väri ja nimi:

| IAQ | Nimi |
|-----|-------|
| 0–50 | Erinomainen |
| 51–100 | Hyvä |
| 101–150 | Hieman saastunut |
| 151–200 | Kohtalaisen saastunut |
| 201–250 | Voimakkaasti saastunut |
| 251–350 | Erittäin saastunut |
| 351 ja yli | Äärimmäisen saastunut |

IAQ-kaavio varjostaa nämä vyöhykkeet viivan takana.

Solmun tietonäytöllä **IAQ**-laatta johtaa ympäristölukemia. Se näyttää arvon kaistan nimen kanssa, kuten **120 (Hieman saastunut)**, kaistan värillä, ja gradienttipalkki merkitsee arvon kohdan asteikolla. Napauta sitä avataksesi selitteen.

![IAQ-selite, jossa luetellaan seitsemän kaistaa väreineen](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Vinkki:** Ympäristömittarit vaativat etäsolmuun kytketyn anturin. Kaikki solmut eivät raportoi ympäristödataa. Katso [Telemetria ja anturit](telemetry-and-sensors) täydestä luettelosta tuetuista antureista.

## Ilmanlaatumittarit

Ilmanlaatu on oma mittarinäkymänsä solmuille, joissa on hiukkas-, kaasuindeksi- tai CO₂-anturi. Se on **erillään BME680 IAQ -lukemasta**, joka on listattu ympäristömittareiden alla — IAQ on yksi kaasuvastuksesta johdettu indeksi, kun taas Ilmanlaatu-näkymä piirtää hiukkas-, VOC-, NOx- ja CO₂-mittaukset.

Indeksit tulevat ensin, sitten CO₂ ja sen jälkeen raakahiukkaslukemat: AQI, VOC-indeksi, NOx-indeksi, CO₂, PM2.5, PM1.0, PM10.

| Mittari | Yksikkö | Kuvaus |
|--------|------|-------------|
| AQI | EPA-indeksi | EPA **NowCast** AQI, joka lasketaan solmun viimeaikaisesta PM2.5-historiasta, värikoodatulla vakavuusnimellä ja gradienttipalkilla. Lukemat keskiarvoistetaan kellotunneittain, kuten EPA tekee, ja AQI näkyy, kun viimeisistä kolmesta kellotunnista kahdessa on lukema. |
| VOC-indeksi | 1–500 | Sensirion VOC-indeksi (SGP40, SGP41, SEN5x): **Normaali** enintään 100, **Kohtalainen** enintään 250, **Korkea** enintään 400, **Erittäin korkea** sen yli, gradienttipalkilla |
| NOx-indeksi | 1–500 | Sensirion NOx-indeksi (SGP41, SEN5x): **Normaali** enintään 20, **Kohtalainen** enintään 150, **Korkea** enintään 300, **Erittäin korkea** sen yli, gradienttipalkilla |
| CO₂ | ppm | Hiilidioksidipitoisuus |
| PM2.5 | µg/m³ | Hiukkaset, joiden koko on enintään 2,5 mikrometriä |
| PM1.0 | µg/m³ | Hiukkaset, joiden koko on enintään 1,0 mikrometriä |
| PM10 | µg/m³ | Hiukkaset, joiden koko on enintään 10 mikrometriä |
| CO₂-lämpötila | °C / °F | CO₂-anturin itsensä raportoima lämpötila (esim. SCD4x) |
| CO₂-kosteus | % | CO₂-anturin raportoima suhteellinen kosteus |

CO₂-lukemat on väritetty vakavuuden mukaan, jotta ilmanlaadun voi lukea yhdellä silmäyksellä. Tumma tila käyttää samojen värien vaaleampia sävyjä:

| Kaista | CO₂-alue (ppm) | Väri |
|------|-----------------|-------|
| Hyvä | < 1000 | Vihreä |
| Tukala | < 2000 | Meripihka |
| Huono | < 5000 | Oranssi |
| Vaarallinen | < 30000 | Punainen |
| Poistu | ≥ 30000 | Tummanpunainen |

![Ilmanlaatulukemat värikoodatulla CO₂-vakavuudella](../../assets/screenshots/node-metrics_air_quality.png)

**Ilmanlaatumittarit**-rivi on aina listattu solmun tietonäytöllä; sen kaaviopainike näkyy, kun solmu on raportoinut ilmanlaatutelemetriaa. Ilmanlaatu-näkymästä voit:

- Valita **aikavälin** kaavioille. Hiukkaslukemat jakavat yhden akselin, joka on skaalattu niin, että nollalukemat pysyvät näkyvissä, ja CO₂:lla on oma akselinsa oikealla, jotta se ei tasoita niitä.
- Suodata **mittaritsipeillä** — näkyviin tulevat vain mittarit, joilla on dataa. Kun lokissa on AQI, kaavio alkaa indekseistä ja CO₂:sta, ja hiukkaslukemat jäävät kaavion ulkopuolelle sekä AQI:n sisältävien lokimerkintöjen ulkopuolelle. Kun kaaviossa on vain AQI, VOC, NOx tai CO₂, sen vakavuusvyöhykkeet varjostavat taustan. Sirun, jonka kytket päälle tai pois, tila säilyy seuraavalla näkymän avauskerralla; Ympäristö-kaavion selitesirut toimivat samalla tavalla.
- Napauttaa solmun tietonäytöllä **AQI**-, **VOC-indeksi**- tai **NOx-indeksi**-laattaa avataksesi sen selitteen.
- **Päivitä / pyydä** viimeisin ilmanlaatutelemetria.
- **Vie CSV-muotoon** analysoitavaksi taulukkolaskennassa.

Katso [Telemetria ja anturit](telemetry-and-sensors) tuetusta ilmanlaatulaitteistosta.

## Signaalin laatu

Radiosignaalin laatutiedot:

| Mittari | Kuvaus |
|--------|-------------|
| SNR | Signaali-kohinasuhde (korkeampi on parempi) |
| RSSI | Vastaanotetun signaalin voimakkuus (lähempänä nollaa on parempi) |
| Kohinataso | Paikallinen RF-taustakohina dBm:nä (negatiivisempi on hiljaisempi) |

### Signaalin laadun viite

Signaalin laatu arvioidaan **SNR:stä suhteessa aktiivisen LoRa-modeemin esiasetuksen demodulaatiorajaan**, ei kiinteistä kynnyksistä — tietty SNR merkitsee eri asioita eri esiasetuksilla (esimerkiksi −16 dB on Hyvä Long Fast -esiasetuksella mutta Ei mitään Short Fast -esiasetuksella). Kun RSSI ja kohinatasolukema ovat molemmat saatavilla, sovellus arvioi myös niiden eron esiasetuksen rajaa vasten ja käyttää huonompaa arvioa. Muuten RSSI on vain näyttöä varten. Taulukossa *raja* on esiasetuksen SNR-raja.

| Laatu | Kriteeri |
|---------|----------|
| Hyvä | SNR on esiasetuksen rajan yläpuolella |
| Tyydyttävä | alle 5,5 dB rajan alapuolella |
| Huono | 5,5 dB – 7,5 dB rajan alapuolella |
| Ei mitään | yli 7,5 dB rajan alapuolella |

Katso [Signaalimittarin ymmärtäminen](signal-meter) täydestä selityksestä.

Yhdistetyn solmun paikalliset tilastot näkyvät myös Signaalin laadussa, kun niitä on. Nämä lokit sisältävät kohinatason, liikennelaskurit, releen laskurit, verkossa olevien solmujen määrän ja käyntiajan. Kohinatason kaaviossa on katkoviivainen vertailuviiva kohdassa −85 dBm, joka auttaa tunnistamaan vilkkaan radioympäristön. Kun SNR on kaaviossa, nimetyt viivat näyttävät, mistä LoRa-esiasetuksesi arviot Hyvä, Tyydyttävä ja Huono alkavat.

- **Pyydä** — pyydä yhdistetyltä solmulta tuore Paikalliset tilastot -telemetriaraportti
- **Tyhjennä** — poista kyseisen solmun Paikalliset tilastot -lokit
- **Tallenna** — vie näkyvä Paikalliset tilastot -historia CSV-muodossa

## Tehomittarit

Virranhallintatelemetria (vaatii INA-anturin tai yhteensopivan laitteiston):

| Mittari | Kuvaus |
|--------|-------------|
| Jännite | Kanavakohtainen jännitelukema |
| Virta | Kanavakohtainen kulutus milliampeereina |

Solmun tietonäytöllä on kortti jokaiselle kanavalle, joka raportoi dataa, enintään kahdeksan, sen nimen alla jonka annoit kanavalle tai nimellä **Kanava** *N*. Kanava, joka raportoi vain jännitteen tai vain virran, näyttää vain sen lukeman. **Tehomittarit**-rivin kaaviopainike avaa kaaviosivun. Se listaa valintapalat jokaiselle kanavalle, joka raportoi dataa, enintään kahdeksan, ja piirtää valitsemasi kanavan. Käytä valintapalojen alla olevaa nimikenttää antaaksesi kanavalle oman nimen, kuten Aurinko tai Akku. Sovellus ei laske jännitteestä ja virrasta wattilukemaa.

## Reittiseuranta

Reittiseuranta näyttää polun, jonka viesti kulkee meshin läpi:

1. Solmun tietonäytön **Telemetria**-osiosta napauta **Reittiseuranta**-rivin päivityspainiketta. Et voi jäljittää omaa solmuasi. Sovellus lähettää enintään yhden reittiseurannan 10 sekunnin välein mihin tahansa solmuun, ja solmuluettelon painamalla pidettävän valikon **Jäljitä reitti** jakaa saman jäähtymisajan.
2. Sovellus lähettää reittiseurantapyynnön kohdesolmulle. Pyyntö näyttää **Odotetaan vastausta** historiassa, kunnes se ratkeaa.
3. Tulokset näyttävät jokaisen hypyn sen SNR:n kanssa.

Painikkeen rengas näyttää sekunnit, jotka ovat jäljellä ennen seuraavan pyynnön sallimista, ja solmuluettelon **Jäljitä reitti** näyttää **Jäljitä reitti N s kuluttua** samalla odotusajalla.

### Reittiseurannan tulosten lukeminen

Reittiseuranta on kierros, joten jokaisessa tallennetussa tuloksessa on hyppymäärä kumpaankin suuntaan, **Eteenpäin-hypyt** ja **Paluuhypyt**, sekä **Kierrosaika** sekunneissa. Tulos, joka on merkitty **Suora**, saavutti kohteen ilman välissä olevaa relettä. Napauta tulosta lukeaksesi kohteeseen suuntautuvan ja sinulle takaisin jäljitetyn reitin, jokaisen hypyn SNR:n kanssa. Tuo näkymä tarjoaa **Näytä kartalla** -toiminnon, joka piirtää saman polun: kohteeseen suuntautuva reitti yhtenäisenä ja takaisin sinulle katkoviivana, kunhan lähtö- ja kohdesolmut ovat molemmat jakaneet sijaintinsa.

Relé, joka ei tallentanut itseään reittiin, näkyy **Tuntematon hyppy** -merkintänä, ja relé, josta solmullasi ei ole tietoa, näkyy solmutunnuksenaan, kuten `!a1b2c3d4`. Hyppy, jonka solmu on viimeksi kuultu MQTT:n kautta, on merkitty `(MQTT)`.

Historia säilyttää myös reittiseurannat, joita tämä sovellus ei pyytänyt:

- **Havaittu** merkitsee vastausta tältä solmulta pyyntöön, joka tehtiin muualla, kuten solmusi omalta näytöltä aloitetusta. Siinä on hyppymäärät mutta ei kierrosaikaa, ja sen pisteet kaaviossa ovat onttoja renkaita.
- **Jäljittänyt** *solmu* merkitsee reittiseurantaa, jonka tuo solmu ajoi omaan solmuusi. Se näyttää saapuvan reitin kunkin hypyn SNR:n kanssa, mutta ei paluureittiä, kierrosaikaa eikä karttaa, eikä se ole kaaviossa.

Tulos, joka on merkitty **No Response**, tarkoittaa, että kohde ei vastannut kahden minuutin kuluessa tai mesh ilmoitti, ettei pyyntöä voitu toimittaa. Kohde voi olla kantaman ulkopuolella, nukkumassa tai määritetty olemaan vastaamatta. Odota 10 sekunnin jäähtymisajan loppuun ja yritä uudelleen; jos se epäonnistuu jatkuvasti, lähetä ensin suora viesti varmistaaksesi, että solmu on ylipäätään tavoitettavissa.

Tulos, joka on merkitty **Rate limited**, tarkoittaa, että solmusi hylkäsi pyynnön, koska se lähettää yhden reittiseurannan 10 sekunnin välein. Odota jäähtymisaika ja yritä uudelleen.

## Sijaintiloki

**Sijainti**-rivin kaaviopainike avaa solmun sijaintihistorian: sen jäljen kartalla ja luettelon jokaisesta sijaintiraportista leveysasteineen, pituusasteineen, näkyvissä olevine satelliitteineen, korkeuksineen, nopeuksineen, suuntineen ja aikaleimoineen. Sovelluspalkista voit:

- **Vie GPX** tallentaaksesi jäljen GPX-tiedostona. Raportit ilman GPS-kiintopistettä jätetään pois.
- Tallentaa luettelon CSV-muodossa.
- **Tyhjennä** tallennettu jälki vahvistuksen jälkeen. Tätä ei voi perua.
- Pyytää etäsolmulta tuoreen sijainnin.

## Naapritiedot

Näyttää, mitkä solmut tietty solmu voi suoraan kuulla, mikä on hyödyllistä meshin topologian ymmärtämisessä. **Naapritiedot**-rivi ilmestyy, kun solmun naapuriluettelo on saapunut sovellukseen, tai kun moduuli on päällä yhdistetylle solmullesi. Sen loki piirtää naapurimäärän ja keskimääräisen SNR:n kullekin raportille ja listaa jokaisen raportin sekä jokaisen pyynnön, johon ei tullut vastausta. Katso [Paikallinen mesh-haku](discovery#naapritiedot) moduulin käyttöönotosta.

## Isäntämittarit

Solmut, joilla MT_SW toimii Linux-isännällä, kuten Raspberry Pi:llä, raportoivat isännän oman kunnon: vapaan muistin, vapaan levytilan, yhden, viiden ja viidentoista minuutin kuormien keskiarvot sekä sen, kuinka kauan isäntä on ollut päällä. Kuormapalkki on täynnä kuormalla 1,00. **Isännän mittarit** -rivi on aina luettelossa; sen kaaviopainike ilmestyy, kun solmu on raportoinut ne.

## PAX-mittarit

PAX-laskurimoduulia käyttävä solmu raportoi, kuinka monta Wi-Fi- ja Bluetooth-laitetta se näki lähellä, väkimääräarviona, ja piirtää kaksi lukua niiden kokonaissumman kanssa. **PAX-mittarit**-rivi on aina listattu; sen kaaviopainike näkyy, kun solmu on raportoinut ne. Luvut ovat laitteita, eivät ihmisiä.

## Aiheeseen liittyvät

- [Solmut](nodes) — solmuluettelo, suodatus ja lajittelu
- [Telemetria ja anturit](telemetry-and-sensors) — tuetut anturit ja asetukset
- [Signaalimittari](signal-meter) — miten signaalin laatu lasketaan SNR:stä ja RSSI:stä
- [Paikallinen mesh-haku](discovery) — reittiseurannan yksityiskohdat ja naapritiedot
- [Yksiköt ja kieli](units-and-locale) — lämpötilan, etäisyyden ja nopeuden näyttömuodot
