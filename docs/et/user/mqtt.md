---
title: MQTT
parent: Kasutusjuhend
nav_order: 11
last_updated: 2026-12-26
description: Bridge your mesh to the internet — MQTT broker setup, encryption layers, and map reporting.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT ühendab sinu kärgvõrgu internetiga ja võimaldab suhtlust väljaspool raadiolevi ulatust.

## Ülevaade

MQTT moodul ühendab sinu sõlme MQTT-vahendajaga (broker) ja võimaldab:
- sõnumitel jõuda internetikaudu teistel füüsilistel kärgvõrkudel asuvate sõlmedeni
- integreerida koduautomaatika ja jälgimissüsteemidega
- avaldada sõlmede asukohti avalikule kaardile
- luua kohandatud andmevoogusid logimiseks ja häiretele

## Kuidas see toimib

```text
[Sinu sõlm] → Raadio → [Lüüsisõlm WiFi-ga] → MQTT-vahendaja → [Kaugel lüüs] → Raadio → [Kaugsõlm]
```

Internetiühendusega (WiFi või Ethernet) lüüsisõlm avaldab kärgvõrgu sõnumid MQTT-teemale. Samale teemale tellinud kaugsõlmed lisavad need sõnumid oma kohalikku kärgvõrku.

## Seadistus

### MQTT sisselülitamine

1. Ava **Seaded → Mooduli seadistus → MQTT**.
2. Lülita sisse **MQTT lubatud**.
3. Seadista vahendajaga ühendus:

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| **Aadress** | MQTT-vahendaja hostinimi. Tühi väli tähendab avalikku vahendajat | mqtt.meshtastic.org |
| **Kasutajanimi** | Vahendaja autentimine | meshdev |
| **Parool** | Vahendaja autentimine | large4cats |
| **Krüpteerimine lubatud** | Avaldatavad paketid on endiselt krüpteeritud kanali võtmega | Lubatud |
| **JSON-väljund lubatud** | Näidatakse ainult sõlmele püsivaraga vanem kui 2.8 või kui seade on veel sees. Vt [Sõnumivormingud](#sõnumivormingud) | Keelatud |
| **TLS lubatud** | Turvaline ühendus vahendajaga | Keelatud |
| **Juurteema** | Sõnumite põhiteema. Igas kirjasüsteemis tähed on lubatud. Tühi väli kasutab püsivara vaikeväärtust | `msh`, mille sõlm kirjutab ümber `msh/<REGION>`-iks, kui seadistad piirkonna avaliku vahendaja kasutamisel |
| **MQTT kliendi puhverserver** | Edasta MQTT ühendatud rakenduse kaudu | Keelatud |
| **Kaardiaruanded** | Edasta asukoht avalikule kaardile | Keelatud |

Juurteema, mille sõlm tagasi lükkaks, muudab välja punaseks ja blokeerib nupu **Salvesta**: tühikud või juhtmärgid, `+` või `#`, lõpus kaldkriips, kaks kaldkriipsu järjest või viimane osa `2`. Väljale mahub kuni 31 baiti (æ, ø ja å loevad kahe baidina) ja rohkem sisestamist ei võeta vastu.

### Ühenduse olek ja ühenduse katse

MQTT seadete ekraani ülaosas näidatakse selle rakenduse käitatava edastuse olekut:
**Ühendatud**, **Ühendamine…**, **Ühendus taastub…**, **Ühendus katkes** või **Pole aktiivne**. Olek on **Pole aktiivne** alati, kui rakendus ei edasta, sealhulgas tavalisel juhul, kui sõlm jõuab vahendajani oma WiFi või Ethernetiga. Sõlme enda ühendust vahendajaga siin ei näidata.

Kui vahendaja aktsepteerib ühenduse, kuid keeldub tellimisest, nimetab olek keeldutud teemad ja vahendaja põhjenduse: *Ühendatud, kuid vahendaja keeldus kõigist teemadest*, kui midagi ei lubatud, või *Ühendatud, kuid vahendaja keeldus*, millele järgnevad teemad, kui ainult osa. Tavaliselt on põhjuseks vahendaja juurdepääsuloend.

**Testi ühendust** kontrollib vahendajat enne, kui seaded sõlme salvestad, ja eristab tõrkeid: hostinimi ei lahene, TCP-ühendus keeldub, TLS ebaõnnestub, katse aegub või vahendaja lükkab sinu andmed põhjusega tagasi.

Töölaual töötab vahendaja, mille sertifikaat tuleb privaatsest sertifikaadiasutusest, niipea kui operatsioonisüsteem seda asutust usaldab. Pärast asutuse lisamist taaskäivita rakendus.

Veebirakenduses ühendub brauser vahendajaga ainult WebSocketi kaudu. Paljaste vahendaja aadressidega, sealhulgas vaikimisi `mqtt.meshtastic.org`, peatuvad **Testi ühendust** ja **Leia teemad sinu lähedal** teatega „Brauser pääseb MQTT-le ligi ainult WebSocketi kaudu. Määra vahendaja aadressiks selle wss:// URL.", ja samamoodi peatub olek, kui **MQTT kliendi puhverserver** rakendusel edastada; ilma selleta jääb olek **Pole aktiivne**. See kehtib ainult sellele, millega rakendus ise ühendub; sõlme ühendus vahendajaga oma WiFi kaudu ei muutu.

### Leia teemad sinu lähedal

Piirkonna teema (`msh/US`) kannab kõiki selle piirkonna lüüse. **Leia teemad sinu lähedal** juurteema välja all kuulab vahendajat üks minut ja loetleb sinu ümber kasutusel olevad kitsamad juurteemad koos igal teemal kuulnud sõlmede arvuga.

- **Sinu lähedal** loetleb piirkonna, siis riigi, kui vahendaja seda kasutuses näitab (`msh/EU_868/DE`), siis sinu osariigi või provintsi ja linna, mis on nimetatud sõlme asukoha või, selle puudumisel, sinu kasutatava telefoni või arvuti asukoha järgi. Kohanimed tulevad selle seadme geokoodijast, kui seal on (Android), mis võib neid otsida internetist; asukoht ise ei jõua kunagi vahendajani. Kogukonna juurteemad, mille nimi ei ütle, kus nad asuvad (`msh/US/DMV`), ilmuvad siis, kui nad teenindavad sinu piirkonda, kataloogist, mida rakendus uuendab MT_SW API-st.
- **Aktiivsed teemad** loetleb kõik muud kuuldud juurteemad. Sinu osariigi või linna juurteemad tulevad esimesena, seejärel naaberosariikide juurteemad ja ülejäänud.
- **Oma teema** lubab mis tahes juurteema, mille sõlm aktsepteerib: kuni 31 baiti (tähed nagu æ, ø ja å võtavad kaks), lõpus kaldkriipsu pole, ei `+` ega `#`. Soovitused säilitavad sinu koha omad tähed, nii et juurteema nagu `msh/EU_868/NO/Østlandet` pakutakse ja salvestatakse nii, nagu on kirjutatud.

Leidja ainult tellib ja ei avalda midagi. Teema valimine täidab juurteema välja, ja miski ei jõua sõlmeni enne, kui salvestad. Leidja vajab LoRa piirkonna seadistamist. Ilma asukohata või töölaual loetleb ta siiski piirkonna ja kõik juurteemad, mida kuuleb.

### MQTT puhverserver selles rakenduses

Kui sinu sõlmel pole oma internetiühendust, saab ta kasutada MQTT lüüsina rakendust. Lülita mooduli seadistuses sisse **MQTT lubatud** ja **MQTT kliendi puhverserver**. Rakendus edastab siis MQTT-liikluse sõlme ja vahendaja vahel üle sinu telefoni või arvuti internetiühenduse.

Lüliti **MQTT puhverserver selles rakenduses** MQTT seadete ekraani ülaosas näitab, kas see edastus töötab, ning võimaldab selle kohe välja lülitada (või taaskäivitada), ilma sõlme MQTT-seadistust muutmata ja uuesti salvestamata. Juurteema, mis sisaldab `+` või `#`, peatab edastuse teatega **MQTT peatatud: juurteema sisaldab + või #. Eemalda see MQTT seadetes.** Eemalda märk, salvesta MQTT seaded ja lülita edastus uuesti sisse, kui sõlm on taas ühendatud.

Androidis hoiab rakendus telefoni ärkvel, kuni releed on ühendatud vahendajaga, nii et sõnumid liiguvad edasi ka ekraani väljalülitamisel. See kulutab rohkem akut. Lülitage lüliti välja, kui releed ei vaja.

### Vaikimisi avalik vahendaja

Kogukond haldab avalikku vahendajat aadressil `mqtt.meshtastic.org`. See on mõeldud üldiseks kasutamiseks ja katsetamiseks.

Kui see rakendus edastab sõlme MQTT-d, kasutavad ühendused selle vahendajaga alati TLS-i pordil 8883, isegi kui **TLS lubatud** on väljas. Selle täiustuse teeb rakendus ise ja lüliti ütleb seda. Sõlm, mis jõuab vahendajani oma WiFi või Ethernetiga, ei sunni midagi: ta kasutab **TLS lubatud** väärtust nii, nagu see on salvestatud, seega lülita see ise sisse, muidu ühendub sõlm avalikult pordil 1883. Mis tahes muu vahendaja puhul otsustab lüliti mõlemal juhul. Aadressi sisse kirjutatud port, nagu `broker.example.com:8884`, jääb alles; ilma selleta kasutab TLS porti 8883 ja tavaline ühendus porti 1883.

> 🔒 **Privaatsus:** Avalikul vahendajal on sõnumid loetavad igale tellijale. Privaatse suhtluse jaoks kasuta alati kanali krüpteerimist.

### Privaatne vahendaja

Parema privaatsuse ja kontrolli jaoks saad käitada oma MQTT-vahendajat:
- Mosquitto (kerge, avatud lähtekoodiga)
- HiveMQ
- EMQX

Seadista oma sõlm osutama privaatsele vahendajale sobivate andmetega.

## Kaardiaruanded

Kui **Kaardiaruanded** on sisse lülitatud, avaldab sinu sõlm perioodiliselt vahendajale kaardiaruande. Aruanne läheb krüpteerimata, olenemata sellest, milliseid võtmeid sinu kanalid kasutavad, ja sisaldab sinu sõlme ID-d, pikka ja lühikest nime, ligikaudset asukohta, riistvaramudelit, rolli, püsivara versiooni, LoRa piirkonda, modemi eelseadet ja peamise kanali nime.

Sisselülitamine avab nõusoleku kaardi. Lülita sisse **Nõustun.** ja vali **Kaardi avaldamise intervall** vähemalt üks tund — ekraan ei salvesta enne, kui seda teed. Liugur, millel pole oma silti, seab asukoha täpsuse 12 kuni 15; rakendus näitab tulemuseks olevat täpsust ± vahemaana, nii et saad avaldada ligikaudse asukoha täpse asemel.

Aruanded ilmuvad lehele [meshmap.net](https://meshmap.net) ja sarnastele kogukonna kaarditeenustele.

> 🔒 **Privaatsus:** Kaardiaruanne on loetav igale vahendaja tellijale. Jäta **Kaardiaruanded** välja lülitatuks, kui ei soovi oma ligikaudset asukohta avaldada.

## Üleslink vs allalink

| Suund | Kirjeldus |
|-----------|-------------|
| **Üleslink** | Sõnumid kärgvõrgust → MQTT-vahendajasse |
| **Allalink** | Sõnumid MQTT-vahendajast → kärgvõrku |

Üleslink ja allalink on kanaliti seaded, mitte MQTT mooduli seaded. Ava **Seaded → Kanalid**, puuduta kanalit ja kasuta **MQTT üleslink lubatud** ja **MQTT allalink lubatud**. Iga kanal, mida soovid välja siduda, vajab üleslinki sisse ja iga kanal, kuhu soovid MQTT-liiklust sisestada, vajab allalinki sisse.

## Sõnumivormingud

Lüüsid avaldavad paketid binaarsete kärgvõrgu protobufidena teemal `/2/e/`, mida kasutatakse sõlmedevahelise kärgvõrgu sidumiseks.

Püsivara 2.7 ja vanemad võivad avaldada ka inimloetavat JSON-i teemal `/2/json/` kärgvõrgust väljapoole jäävatele tarbijatele, näiteks töölaudadele ja koduautomaatikale, kui `json_enabled` on sees. Püsivara 2.8 eemaldas JSON-toe ja ignoreerib selle välja. Rakendus näitab **JSON-väljund lubatud** ainult vanema püsivaraga sõlmele või kui seade on veel sees; kui see on sees, tellib rakenduse oma MQTT puhverserver ka teema `/2/json/` ja dekodeerib need andmed.

## Krüpteerimine ja privaatsus

Mõista kihilist krüpteerimismudelit:

1. **Kanali krüpteerimine** toimub kärgvõrgus *enne* MQTT-d. Kui su kanalil on PSK, on MQTT andmed juba krüpteeritud — vahendaja ja tellijad näevad ainult šifrit.
2. **Krüpteerimine lubatud** (mooduli seade) otsustab, millist paketi koopiat lüüs avaldab — see ei ole lisakiht. Kui see on sees, saab vahendaja paketi, mis on ikka krüpteeritud sinu kanali võtmega. Kui see on väljas, avaldab lüüs dekrüpteeritud paketi ja iga teemat tellinu loeb sinu sõnumeid lihtsa tekstina. Lülita see välja ainult siis, kui oled vahendaja omanik ja soovid töölaua jaoks lihtsaid andmeid.
3. **TLS** krüpteerib ühenduse vahendajaga, kaitstes võrgutasandi pealtkuulamise eest.

> 🔒 **Turvalisus:** Avalikul vaikekanalil on tuntud võti. MQTT kaudu saadetud sõnumid vaikekanalil on sisuliselt **krüpteerimata** — igaüks saab need dekodeerida. Privaatse suhtluse jaoks kasuta alati oma PSK-d.

## Parimad tavad

- Kasuta kanali tasemel krüpteerimist (PSK) kanalitel, mis on seotud MQTT-ga
- Ära luba MQTT-d sõlmel, millel pole oma internetiühendust, kui **MQTT kliendi puhverserver** pole sees (sõlm koondab sõnumeid, mida ei saa saata, ja raiskab mälu)
- Tundlike paigalduste jaoks kasuta privaatset vahendajat
- Jälgi õhuaega, kui allingid sõnumeid hõivatud MQTT-teemadelt — iga allingitud sõnum kulutab sinu kohaliku kärgvõrgu raadioaega
- Kaalu ainult üleslingi lubamist, kui soovid oma kärgvõrku kaugelt jälgida ilma sõnumeid tagasi sisestamata

## Tõrkeotsing

### MQTT ei ühendu

- **Kontrolli WiFi-d** — lüüsisõlmel peab olema aktiivne internetiühendus (WiFi või Ethernet). MQTT ei tööta läbi LoRa raadiolingi enda.
- **Kontrolli volitusi** — vale kasutajanime ja parooli korral enamik vahendajaid ebaõnnestub vaikselt — kontrolli tühikuid lõpus.
- **Tulemüür** — port 1883 (MQTT) või 8883 (MQTT TLS-iga) peab olema kättesaadav. Mõned võrgud lubavad ainult veebiliiklust (pordid 80 ja 443).
- **DNS-lahendus** — kui kasutad oma vahendaja hostinime, kontrolli, kas sõlm suudab selle lahendada. Proovi vahendaja IP-aadressi otse.

### Sõnumid ei sildu

- **Kontrolli üleslingi/allingi seadeid** — kui on lubatud ainult üleslink, liiguvad sõnumid kärgvõrgust MQTT-sse, kuid mitte tagasi. Lülita allink sisse vastuvõtvas lüüsis.
- **Kanali ebakõla** — mõlemad lüüsid peavad jagama sama kanalit sama PSK-ga. Ebakõla korral on sõnumid krüpteeritud erinevate võtmetega ja näevad välja nagu sodi.
- **Teema ebakõla** — mõlemad lüüsid peavad kasutama täpselt sama juurteemat. Avalikul vahendajal kirjutab piirkonna seadmine vaikejuurteema ümber `msh/<REGION>`-iks (näiteks `msh/US`), seega lüüsid erinevates piirkondades ei kohtu enne, kui annad mõlemale sama selgesõnalise juurteema. Püsivara 2.8.0 ja vanemad kirjutavad privaatsel vahendajal ümber ka juurteema, mis algab `msh`-ga.
- **Ignoreeri MQTT-d on sees** — töötsükli piiranguga piirkonnas lülitab sõlm piirkonna seadmisel sisse **Ignoreeri MQTT-d** (LoRa seadistus, **Täpsemad**) ja hülgab seejärel iga paketi, mis jõudis sõlmeni MQTT kaudu. Lülita see välja vastuvõtvatel sõlmedel, mitte ainult lüüsil.
- **MQTT-le lubatud on väljas** — avalikul vahendajal edastab lüüs teiste sõlmede pakette üles ainult siis, kui saatev sõlm on sisse lülitanud **MQTT-le lubatud** (LoRa seadistus, **Täpsemad**). Sinu oma liiklus sildub igal juhul; naabrite oma ei sildu, kuni nad seda lubavad.

## Seotud teemad

- [Seaded — Moodulid ja admin](settings-module-admin) — MQTT mooduli seadistuse viide
- [Sõnumid ja kanalid](messages-and-channels) — kanali krüpteerimine ja PSK seadistus
- [MQTT integratsiooni juhend](https://meshtastic.org/docs/software/integrations/mqtt) — üksikasjalik MQTT dokumentatsioon meshtastic.org-il
