---
title: MQTT
parent: Käyttöopas
nav_order: 11
last_updated: 2026-12-26
description: Bridge your mesh to the internet — MQTT broker setup, encryption layers, and map reporting.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT yhdistää verkkosi internetiin ja mahdollistaa viestinnän radioetäisyyden ulkopuolelle.

## Yleiskatsaus

MQTT-moduuli yhdistää solmusi MQTT-välittäjään, mikä mahdollistaa:
- Viestit tavoittavat solmut eri fyysisissä verkoissa internetin kautta
- Integraation kotiautomaatio- ja valvontajärjestelmiin
- Solmujen sijaintien julkaisemisen julkiseen verkkokarttaan
- Omat tietovirrat lokitusta ja hälytyksiä varten

## Miten se toimii

```text
[Your Node] → Radio → [Gateway Node with Wi-Fi] → MQTT Broker → [Remote Gateway] → Radio → [Remote Node]
```

Internet-yhteydellä varustettu yhdyskäytävä-solmu (Wi-Fi tai Ethernet) julkaisee verkkoviestit MQTT-aiheeseen. Samaan aiheeseen tilaavat etäyhdyskäytävät injektoivat nämä viestit omaan paikalliseen verkkoonsa.

## Kokoonpano

### MQTT:n käyttöönotto

1. Siirry kohtaan **Asetukset → Moduulikokoonpano → MQTT**.
2. Kytke **MQTT käytössä** päälle.
3. Määritä välittäjäyhteys:

| Asetus | Kuvaus | Oletus |
|---------|-------------|---------|
| **Osoite** | MQTT-välittäjän isäntänimi. Tyhjä tarkoittaa julkista välittäjää | mqtt.meshtastic.org |
| **Käyttäjätunnus** | Välittäjän tunnistautuminen | meshdev |
| **Salasana** | Välittäjän tunnistautuminen | large4cats |
| **Salaus käytössä** | Julkaistut paketit ovat yhä salattuja kanavan avaimella | Käytössä |
| **JSON-tulostus käytössä** | Näkyy vain solmulle, jossa on laiteohjelma vanhempi kuin 2.8, tai kun asetus on yhä päällä. Katso [Viestimuodot](#viestimuodot) | Pois käytöstä |
| **TLS käytössä** | Suojattu yhteys välittäjään | Pois käytöstä |
| **Juuriaihe** | Viestien perusaihe. Kaikkien kielten kirjaimet hyväksytään. Tyhjä kenttä käyttää laiteohjelman oletusta | `msh`, jonka solmu kirjoittaa uudelleen muotoon `msh/<REGION>`, kun asetat alueen julkisen välittäjän ollessa käytössä |
| **MQTT-asiakaspalvelin** | Välitä MQTT yhdistetyn sovelluksen kautta | Pois käytöstä |
| **Kartalle raportointi** | Raportoi sijainti julkiselle kartalle | Pois käytöstä |

Juuri, jonka solmu hylkäisi, tekee kentästä punaisen ja estää **Tallenna**-painikkeen: välilyönnit tai ohjausmerkit, `+` tai `#`, lopussa oleva kauttaviiva, kaksi kauttaviivaa peräkkäin tai viimeinen osa `2`. Kenttään mahtuu enintään 31 tavua (æ, ø ja å lasketaan kahdeksi), ja tätä enemmän kirjoitettu ei tallennu.

### Yhteyden tila ja yhteyden testaus

MQTT-asetusnäytön yläosa näyttää tämän sovelluksen ylläpitämän välityksen tilan:
**Yhdistetty**, **Yhdistetään…**, **Yhdistetään uudelleen…**, **Ei yhteyttä** tai **Ei käytössä**. Se näyttää **Ei käytössä**, kun sovellus ei välitä mitään, mikä on tavallinen tilanne, kun solmu tavoittaa välittäjän omalla Wi-Fi- tai Ethernet-yhteydellään. Solmun oma yhteys välittäjään ei näy tässä.

Kun välittäjä hyväksyy yhteyden mutta hylkää tilauksen, tila kertoo hylätyt aiheet ja välittäjän syyn: *Yhdistetty, mutta välittäjä hylkäsi kaikki aiheet*, kun mitään ei myönnetty, tai *Yhdistetty, mutta välittäjä hylkäsi* ja perään aiheet, kun vain osa hylättiin. Välittäjän pääsynhallintalista on tavallinen syy.

**Testaa yhteys** tarkistaa välittäjän ennen kuin tallennat asetukset solmuun, ja erottaa vikatilanteet: isäntänimi ei ratkea, TCP-yhteys hylätään, TLS epäonnistuu, yritys aikakatkaistaan tai välittäjä hylkää tunnuksesi syyn kanssa.

Työpöydällä välittäjä, jonka varmenne tulee yksityisestä varmennusviranomaisesta, toimii, kun käyttöjärjestelmä luottaa siihen. Käynnistä sovellus uudelleen, kun olet lisännyt viranomaisen.

Selainsovelluksessa selain tavoittaa välittäjän vain WebSocketin kautta. Paljaalla välittäjäosoitteella, mukaan lukien oletus `mqtt.meshtastic.org`, **Testaa yhteys** ja **Etsi aiheita lähelläsi** pysähtyvät viestiin "Selain tavoittaa MQTT:n vain WebSocketin kautta. Aseta välittäjän osoite sen wss://-osoitteeksi.", ja sama koskee tilaa, kun **MQTT-asiakaspalvelin** on päällä ja sovellus välittää. Ilman sitä tila pysyy **Ei käytössä**. Tämä koskee vain sitä, mihin sovellus itse yhdistää; solmun yhteys välittäjään omalla Wi-Fi:llään ei muutu.

### Etsi aiheita lähelläsi

Alueen aihe (`msh/US`) kuljettaa jokaisen alueen yhdyskäytävän. **Etsi aiheita lähelläsi** juuriaihekentän alla kuuntelee välittäjää yhden minuutin ajan ja listaa ympärilläsi käytössä olevat tarkemmat juuret, ja jokaisen kuulleiden solmujen määrän.

- **Lähelläsi** listaa alueen, sitten maan, kun välittäjä näyttää sen käytössä olevan (`msh/EU_868/DE`), sitten osavaltiosi tai maakuntasi ja kaupunkisi nimettynä solmun sijainnin tai, jos sitä ei ole, sen puhelimen tai tietokoneen sijainnin mukaan, jota käytät. Paikannimet tulevat kyseisen laitteen geokooderista, jos sellainen on (Android), ja se voi hakea ne verkosta; sijainti itsessään ei koskaan saavuta välittäjää. Yhteisön juuret, joiden nimet eivät kerro missä ne ovat (`msh/US/DMV`), seuraavat, kun ne palvelevat aluettasi; ne tulevat hakemistosta, jonka sovellus päivittää Meshtastic-rajapinnasta.
- **Aktiiviset aiheet** listaa kaikki muut kuullut juuret. Osavaltiosi tai kaupunkisi alla olevat juuret ovat ensin, sitten naapuriosavaltioiden juuret, sitten loput.
- **Oma aihe** hyväksyy minkä tahansa juuren, jonka solmu hyväksyy: enintään 31 tavua (kirjaimet kuten æ, ø ja å vievät kaksi), ei lopussa kauttaviivaa, ei `+`:aa eikä `#`:ia. Ehdotukset säilyttävät paikkasi omat kirjaimet, joten juuri kuten `msh/EU_868/NO/Østlandet` tarjotaan ja tallennetaan sellaisenaan.

Hakija vain tilaa eikä julkaise mitään. Aiheen valitseminen täyttää juuriaihekentän, eikä mitään lähde solmuun ennen tallennusta. Se vaatii LoRa-alueen asetuksen. Ilman sijaintia tai työpöydällä se listaa silti alueen ja kaikki kuulemansa juuret.

### MQTT-välitys tässä sovelluksessa

Jos solmullasi ei ole omaa internet-yhteyttä, se voi käyttää sovellusta MQTT-yhdyskäytävänään. Kytke **MQTT käytössä** ja **MQTT-asiakaspalvelin** päälle moduulikokoonpanossa. Sovellus välittää sitten MQTT-liikennettä solmun ja välittäjän välillä puhelimesi tai tietokoneesi internet-yhteyden kautta.

MQTT-asetusnäytön yläosan **MQTT-välitys tässä sovelluksessa** -kytkin näyttää, onko tämä välitys käynnissä, ja sen avulla voit katkaista sen (tai käynnistää uudelleen) heti muokkaamatta ja tallentamatta solmun MQTT-kokoonpanoa uudelleen. Juuriaihe, jossa on `+` tai `#`, pysäyttää välityksen viestillä **MQTT pysäytetty: juuriaihe sisältää + tai #. Poista se MQTT-asetuksista.** Poista merkki, tallenna MQTT-asetukset ja kytke välitys takaisin päälle, kun solmu on yhdistynyt uudelleen.

Androidilla sovellus pitää puhelimen hereillä, kun releu on yhdistetty välittäjään, joten viestit välittyvät edelleen näytön ollessa pois päältä. Tämä kuluttaa enemmän akkua. Kytke kytkin pois, kun et tarvitse relettä.

### Oletusarvoinen julkinen välittäjä

Yhteisö ylläpitää julkista välittäjää osoitteessa `mqtt.meshtastic.org`. Se on tarkoitettu yleiseen käyttöön ja testaamiseen.

Kun tämä sovellus välittää MQTT:tä solmulle, yhteydet tuohon välittäjään käyttävät aina TLS:ää portissa 8883, vaikka **TLS käytössä** olisi pois päältä. Tuo korotus on sovelluksen oma, ja kytkin kertoo sen. Solmu, joka tavoittaa välittäjän omalla Wi-Fi:llään tai Ethernetillään, ei pakota mitään: se käyttää **TLS käytössä** -asetusta sellaisena kuin se on tallennettu, joten kytke se itse päälle, tai solmu yhdistää selkeänä portissa 1883. Muille välittäjille kytkin ratkaisee molemmissa tapauksissa. Osoitteeseen kirjoitettu portti, kuten `broker.example.com:8884`, säilyy; ilman porttia TLS käyttää porttia 8883 ja selkeät yhteydet porttia 1883.

> 🔒 **Yksityisyys:** Julkisen välittäjän viestit ovat kenen tahansa luettavissa, joka on tilannut ne. Käytä aina kanavan salausta yksityisessä viestinnässä.

### Yksityinen välittäjä

Paremman yksityisyyden ja hallinnan vuoksi voit ajaa oman MQTT-välittäjän:
- Mosquitto (kevyt, avoin lähdekoodi)
- HiveMQ
- EMQX

Määritä solmusi osoittamaan yksityiseen välittäjään sopivilla tunnuksilla.

## Kartalle raportointi

Kun **Kartalle raportointi** on päällä, solmusi julkaisee ajoittain karttaraportin välittäjään. Raportti lähtee salaamattomana, riippumatta siitä, mitä avaimia kanavissasi on, ja sisältää solmutunnuksesi, pitkän ja lyhyen nimen, likimääräisen sijainnin, laitemallin, roolin, laiteohjelmaversion, LoRa-alueen, modeemin esiasetuksen ja ensisijaisen kanavan nimen.

Kytkeminen päälle avaa suostumuskortin. Kytke **Hyväksyn.** päälle ja valitse **Karttajulkaisun väli** vähintään yhdeksi tunniksi — näyttö ei tallenna ennen kuin teet niin. Liukusäädin, jolla ei ole omaa nimeä, asettaa sijainnin tarkkuuden välille 12–15, ja sovellus näyttää tuloksena olevan tarkkuuden ± etäisyytenä, jotta voit julkaista likimääräisen eikä tarkan sijainnin.

Raportit näkyvät sivustolla [meshmap.net](https://meshmap.net) ja vastaavissa yhteisön karttapalveluissa.

> 🔒 **Yksityisyys:** Karttaraportin voi lukea kuka tahansa välittäjään tilannut. Jätä **Kartalle raportointi** pois päältä, jos et halua julkaista likimääräistä sijaintiasi.

## Ylösvirta vs alasvirta

| Suunta | Kuvaus |
|-----------|-------------|
| **Ylösvirta** | Viestit verkosta MQTT-välittäjään |
| **Alasvirta** | Viestit MQTT-välittäjästä verkkoon |

Ylös- ja alasvirta ovat kanavakohtaisia asetuksia, eivät MQTT-moduulin asetuksia. Avaa **Asetukset → Kanavat**, napauta kanavaa ja käytä kohtia **MQTT-ylösvirta käytössä** ja **MQTT-alasvirta käytössä**. Jokaisen kanavan, jonka haluat siltaavan ulos, ylösvirran on oltava päällä, ja jokaisen kanavan, johon haluat injektoida MQTT-liikennettä, alasvirran on oltava päällä.

## Viestimuodot

Yhdyskäytävät julkaisevat paketit binäärisinä verkkoprotobufeina aiheeseen `/2/e/`, ja solmusta solmuun -verkkosiltaus käyttää sitä.

Laiteohjelmat 2.7 ja vanhemmat voivat myös julkaista ihmisluettavaa JSON:ia aiheeseen `/2/json/` verkon ulkopuolisille kuluttajille, kuten kojelaudoille ja kotiautomaatiolle, kun `json_enabled` on päällä. Laiteohjelma 2.8 poisti JSON-tuen ja ohittaa kentän. Sovellus näyttää **JSON-tulostus käytössä** vain vanhemmalla laiteohjelmalla olevalle solmulle tai kun asetus on yhä päällä, ja kun se on päällä, sovelluksen oma MQTT-välitys tilaa myös aiheen `/2/json/` ja purkaa niiden sisällön.

## Salaus ja yksityisyys

Kerrosmaisen salausmallin ymmärtäminen:

1. **Kanavan salaus** tapahtuu verkossa *ennen* MQTT:tä. Jos kanavallasi on PSK, MQTT-hyötykuorma on jo salattu — välittäjä ja kaikki tilaajat näkevät vain salatekstin.
2. **Salaus käytössä** (moduulin asetus) päättää, minkä kopion paketista yhdyskäytävä julkaisee — se ei ole ylimääräinen kerros. Kun se on päällä, välittäjä saa paketin yhä salattuna kanavasi avaimella. Kun se on pois, yhdyskäytävä julkaisee salauksen puretun paketin, jolloin kuka tahansa aiheen tilaaja lukee viestisi selkeänä. Kytke se pois vain, kun omistat välittäjän ja haluat selkeät hyötykuormat kojelaudalle.
3. **TLS** salaa yhteyden välittäjään, estäen verkkotason salakuuntelun.

> 🔒 **Turvallisuus:** Oletusjulkisen kanavan avain on tunnettu. Oletuskanavan viestit, jotka lähetetään MQTT:n kautta, ovat käytännössä **salaamattomia** — kuka tahansa voi purkaa ne. Käytä aina omaa PSK:ta yksityisessä viestinnässä.

## Parhaat käytännöt

- Käytä kanavatason salausta (PSK) kanavilla, jotka siltaavat MQTT:hen
- Älä ota MQTT:tä käyttöön solmulla, jolla ei ole omaa internet-yhteyttä, ellei **MQTT-asiakaspalvelin** ole päällä (solmu jonottaa viestit, joita se ei voi lähettää, ja tuhlaa muistia)
- Käytä yksityistä välittäjää arkaluonteisissa käyttöönotoissa
- Huomioi ilmaika, kun lähetät alasvirtaan viestejä vilkkailta MQTT-aiheilta — jokainen alasvirtaan lähetetty viesti kuluttaa radioaikaa paikallisessa verkossasi
- Harkitse pelkkää ylösvirtaa, jos haluat vain seurata verkkoasi etänä ilman viestien injektointia takaisin

## Vianmääritys

### MQTT ei yhdistä

- **Tarkista Wi-Fi** — yhdyskäytävä-solmulla on oltava aktiivinen internet-yhteys (Wi-Fi tai Ethernet). MQTT ei toimi LoRa-radioyhteyden yli itsessään.
- **Tarkista tunnukset** — väärillä tunnuksilla useimmat välittäjät epäonnistuvat hiljaa — tarkista ylimääräiset välilyönnit.
- **Palomuuri** — portin 1883 (MQTT) tai 8883 (MQTT TLS:llä) on oltava tavoitettavissa. Jotkin verkot sallivat vain verkkoliikenteen (portit 80 ja 443).
- **DNS-ratkaisu** — jos käytät omaa välittäjän isäntänimeä, varmista, että solmu voi ratkaista sen. Kokeile välittäjän IP-osoitetta suoraan.

### Viestit eivät siltaudu

- **Tarkista ylös- ja alasvirta** — jos vain ylösvirta on päällä, viestit kulkevat verkosta MQTT:hen mutta eivät takaisin. Kytke alasvirta päälle vastaanottavassa yhdyskäytävässä.
- **Kanavan vastaavuus** — molempien yhdyskäytävien on jakaa sama kanava samalla PSK:lla. Vastaamattomuus tarkoittaa, että viestit on salattu eri avaimilla ja näkyvät roskana.
- **Aiheen vastaamattomuus** — molempien yhdyskäytävien on käytettävä täsmälleen samaa juuriaihetta. Julkisella välittäjällä alueen asettaminen kirjoittaa oletusjuuren uudelleen muotoon `msh/<REGION>` (esimerkiksi `msh/US`), joten eri alueilla olevat yhdyskäytävät eivät kohtaa, ennen kuin annat molemmille saman eksplisiittisen juuren. Laiteohjelma 2.8.0 ja vanhemmat kirjoittavat myös juuren, joka alkaa `msh`:lla, uudelleen yksityisellä välittäjällä.
- **Ohita MQTT on päällä** — alueella, jolla on toimintajaksorajoitus, solmu kytkee **Ohita MQTT** -asetuksen päälle (LoRa-kokoonpano, **Lisäasetukset**), kun asetat alueen, ja pudottaa sen jälkeen jokaisen paketin, joka tuli sille MQTT:n kautta. Kytke se pois vastaanottavilta solmuilta, ei vain yhdyskäytävältä.
- **OK MQTT:lle on pois päältä** — julkisella välittäjällä yhdyskäytävä lähettää muiden solmujen paketteja ylösvirtaan vain, kun lähettävällä solmulla on **OK MQTT:lle** (LoRa-kokoonpano, **Lisäasetukset**) päällä. Omat liikenteesi siltautuvat joka tapauksessa; naapureidesi ei, ennen kuin he valitsevat sen.

## Aiheeseen liittyvät sivut

- [Asetukset — Moduulit ja ylläpito](settings-module-admin) — MQTT-moduulin kokoonpanoviite
- [Viestit ja kanavat](messages-and-channels) — kanavan salaus ja PSK:n asetus
- [MQTT-integraatio-opas](https://meshtastic.org/docs/software/integrations/mqtt) — yksityiskohtainen MQTT-dokumentaatio sivustolla meshtastic.org
