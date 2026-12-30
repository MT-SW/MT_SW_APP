---
title: MQTT
parent: Notendahandbók
nav_order: 11
last_updated: 2026-12-26
description: Bridge your mesh to the internet — MQTT broker setup, encryption layers, and map reporting.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT tengir mesh-netið þitt við internetið og gerir langdræg samskipti mögulega umfram drægni útvarpsins.

## Yfirlit

MQTT-einingin tengir hnútinn þinn við MQTT-miðlara, sem gerir kleift:
- Að skilaboð nái til hnúta á ólíkum efnislegum mesh-netum í gegnum internetið
- Samþættingu við heimilissjálfvirkni og eftirlitskerfi
- Að birta staðsetningar hnúta á opna mesh-kortinu
- Sérsniðnar gagnaleiðslur fyrir skráningu og viðvaranir

## Hvernig það virkar

```text
[Your Node] → Radio → [Gateway Node with Wi-Fi] → MQTT Broker → [Remote Gateway] → Radio → [Remote Node]
```

Gátthnútur með aðgang að internetinu (Wi-Fi eða Ethernet) birtir skilaboð mesh-netsins á MQTT-efni. Fjarlægar gáttir sem gerast áskrifendur að sama efni setja þessi skilaboð inn í sitt staðbundna mesh-net.

## Uppsetning

### Að virkja MQTT

1. Farðu í **Stillingar → Uppsetning einingar → MQTT**.
2. Kveiktu á **MQTT Enabled**.
3. Stilltu tenginguna við miðlarann:

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| **Address** | Heiti hýsils MQTT-miðlarans. Tómt þýðir opinn miðlari | mqtt.meshtastic.org |
| **Username** | Auðkenning hjá miðlaranum | meshdev |
| **Password** | Auðkenning hjá miðlaranum | large4cats |
| **Encryption Enabled** | Birta pakka sem eru enn dulkóðaðir með rásarlyklinum | Enabled |
| **JSON Output Enabled** | Birtist aðeins fyrir hnút á fastbúnaði eldri en 2.8, eða meðan stillingin er enn kveikt. Sjá [Skilaboðasnið](#skilaboðasnið) | Disabled |
| **TLS Enabled** | Öruggt samband við miðlarann | Disabled |
| **Root Topic** | Grunnefni fyrir skilaboð. Stafir í hvaða letri sem er eru samþykktir. Tómur reitur notar sjálfgefið gildi fastbúnaðarins | `msh`, sem hnúturinn skrifar yfir sem `msh/<REGION>` þegar þú velur svæði meðan hann notar opinn miðlara |
| **MQTT Client Proxy** | Endurvarpa MQTT í gegnum tengda appið | Disabled |
| **Map Reporting** | Tilkynna staðsetningu á opið kort | Disabled |

Rótarefni sem hnúturinn myndi hafna gerir reitinn rauðan og hindrar **Save**: bil eða stýristafir, `+` eða `#`, skástrik í lokin, tvö skástrik í röð, eða að síðasti hluti sé `2`. Reiturinn tekur í mesta lagi 31 bæti (æ, ø og å telja sem tveir) og hunsar innslátt umfram það.

### Staða tengingar og prófun tengingar

Efst á MQTT-stillingaskjánum birtist staða endurvarpans sem þetta app keyrir:
**Connected**, **Connecting…**, **Reconnecting…**, **Disconnected** eða **Inactive**. Hann sýnir
**Inactive** alltaf þegar appið endurvarpar ekki, sem nær einnig yfir venjulega tilvikið þar sem hnútur
nær til miðlarans í gegnum eigið Wi-Fi eða Ethernet. Tenging hnútsins sjálfs við miðlarann
birtist ekki hér.

Þegar miðlarinn samþykkir tenginguna en hafnar áskrift birtir stöðuna heiti hafnaðra
efna og ástæðu miðlarans: *Connected, but the broker refused every topic* þegar ekkert var veitt, eða
*Connected, but the broker refused* og síðan efnin þegar aðeins sum voru það. Aðgangslisti
miðlarans er venjulega orsökin.

**Test connection** prófar miðlarann áður en þú vistar stillingarnar á hnútinn, og greinir
bilunarstillingarnar: að heiti hýsils leysist ekki, að TCP-tengingin sé hafnað, að TLS mistekst,
að tilraunin rennur út á tíma, eða að miðlarinn hafnar auðkenningunni þinni með ástæðu.

Á skjáborði virkar miðlari sem fær skírteini frá einkavottunarvaldi þegar stýrikerfið treystir því
valdi. Endurræstu appið eftir að þú bætir valdinu við.

Í vefappinu nær vafrinn aðeins til miðlara um WebSocket. Með venjulegu vistfangi miðlara,
þar með töldu `mqtt.meshtastic.org`, stöðvast **Test connection** og **Find topics near you** með
skilaboðunum „A browser reaches MQTT only over WebSocket. Set the broker address to its wss:// URL.“,
og það gerir staðan líka þegar **MQTT Client Proxy** lætur appið endurvarpa; án þess helst staðan
**Inactive**. Þetta nær aðeins til þess sem appið sjálft tengist; tenging hnúts við miðlarann í gegnum
eigið Wi-Fi hefur engin áhrif.

### Finndu efni nálægt þér

Svæðisefnið (`msh/US`) ber allar gáttir á svæðinu. **Find topics near you**, undir reitnum
Root Topic, hlustar á miðlarann í eina mínútu og listar þrengri rótarefnin sem eru í notkun
í kringum þig, ásamt fjölda hnúta sem heyrst hefur í hverju þeirra.

- **Near you** listar svæðið, síðan landið þegar miðlarinn sýnir það í notkun (`msh/EU_868/DE`),
  síðan fylki þitt eða hérað og borg, nefnt út frá staðsetningu hnútsins eða, ef hún finnst ekki, út frá
  staðsetningu símans eða tölvunnar sem þú notar. Staðarheiti koma frá landfræðikóðara tækisins þar sem hann er til staðar
  (Android), sem getur flett þeim upp á netinu; staðsetningin sjálf berst aldrei til miðlarans. Rótarefni samfélaga sem nöfnin segja ekki hvar eru (`msh/US/DMV`)
  fylgja á eftir þegar þau þjóna þínu svæði, úr skrá sem appið uppfærir frá Meshtastic API.
- **Active topics** listar öll önnur rótarefni sem heyrst hafa. Rætur undir fylki þínu eða borg koma fyrst,
  síðan rætur í nágrannafylkjum, og svo hinar.
- **Custom topic** tekur við hvaða rót sem hnúturinn samþykkir: allt að 31 bæti (stafir eins og æ, ø og å
  telja tvo), ekkert skástrik í lokin, ekkert `+` eða `#`. Tillögurnar halda stöfum staðarins þíns, þannig að
  rót eins og `msh/EU_868/NO/Østlandet` er boðin og vistuð eins og hún er skrifuð.

Leitartækið gerist aðeins áskrifandi og birtir ekkert. Þegar þú velur efni fyllist reiturinn Root Topic,
og ekkert berst til hnútsins fyrr en þú vistar. Það krefst þess að LoRa-svæði sé stillt. Án
staðsetningar, eða á skjáborði, listar það samt svæðið og allar rætur sem það heyrir.

### MQTT-proxy í þessu appi

Ef hnúturinn þinn hefur ekki eigin aðgang að internetinu getur hann notað appið sem MQTT-gátt sína. Kveiktu á **MQTT Enabled** og **MQTT Client Proxy** í einingastillingunum. Appið endurvarpar þá MQTT-umferð milli hnútsins og miðlarans í gegnum internettenginguna í símanum eða tölvunni þinni.

Rofinn **MQTT proxy in this app** efst á MQTT-stillingaskjánum sýnir hvort þessi endurvarpi keyrir og leyfir þér að slökkva á honum (eða endurræsa hann) strax, án þess að breyta og vista MQTT-stillingar hnútsins aftur. Rótarefni sem inniheldur `+` eða `#` stöðvar endurvarpann með skilaboðunum **MQTT stopped: the root topic contains + or #. Remove it in MQTT settings.** Fjarlægðu stafinn, vistaðu MQTT-stillingarnar og kveiktu aftur á endurvarpanum þegar hnúturinn hefur tengst aftur.

Á Android heldur forritið símanum vakandi meðan endurvarpinn er tengdur við miðlarann, svo skilaboð halda áfram að berast með skjáinn slökktan. Þetta notar meiri rafhlöðu. Slökktu á rofanum þegar þú þarft ekki endurvarpann.

### Sjálfgefinn opinn miðlari

Samfélagið heldur úti opnum miðlara á `mqtt.meshtastic.org`. Hann er ætlaður almennri notkun og prófunum.

Þegar þetta app endurvarpar MQTT fyrir hnútinn fara tengingar við þann miðlara alltaf um TLS á gátt 8883, jafnvel þótt **TLS Enabled** sé slökkt. Þessi uppfærsla er á ábyrgð appsins sjálfs, og rofinn segir það. Hnútur sem nær til miðlarans í gegnum eigið Wi-Fi eða Ethernet þvingar ekkert: hann notar **TLS Enabled** eins og það er vistað, þannig að kveiktu á því sjálf(ur) annars tengist hnúturinn ódulkóðað á gátt 1883. Fyrir alla aðra miðlara ræður rofinn í báðum tilvikum. Gátt sem skrifuð er í vistfangið, eins og í `broker.example.com:8884`, helst; án hennar notar TLS gátt 8883 og venjulegar tengingar nota 1883.

> 🔒 **Friðhelgi:** Skilaboð á opna miðlaranum eru læsileg hverjum þeim sem gerist áskrifandi. Notaðu alltaf rásardulkóðun fyrir einkasamskipti.

### Einkamiðlari

Fyrir betri friðhelgi og stjórn getur þú keyrt þinn eigin MQTT-miðlara:
- Mosquitto (léttur, opinn hugbúnaður)
- HiveMQ
- EMQX

Stilltu hnútinn þinn á að benda á einkamiðlarann þinn með viðeigandi auðkenningu.

## Kortatilkynningar

Þegar **Map Reporting** er kveikt birtir hnúturinn þinn reglulega kortaskýrslu til miðlarans. Skýrslan fer ódulkóðuð, hvaða lykla sem rásirnar nota, og ber auðkenni hnútsins, langt og stutt nafn, áætlaða staðsetningu, vélbúnaðargerð, hlutverk, útgáfu fastbúnaðar, LoRa-svæði, mótaldsforstillingu og heiti aðalrásarinnar.

Þegar þú kveikir á þessu opnast samþykkiskort. Kveiktu á **I agree.** og veldu **Map Publish Interval** upp á eina klukkustund eða meira — skjárinn vistar ekki fyrr en þú gerir það. Sleði, án eigin merkimiða, stillir nákvæmni staðsetningar frá 12 til 15, og appið sýnir af hvaða nákvæmni það leiðir sem fjarlægð ±, svo þú getir birt áætlaða staðsetningu í stað nákvæmrar.

Skýrslur birtast á [meshmap.net](https://meshmap.net) og álíka kortaþjónustum samfélagsins.

> 🔒 **Friðhelgi:** Kortaskýrsla er læsileg hverjum þeim sem gerist áskrifandi að miðlaranum. Láttu **Map Reporting** vera slökkt ef þú vilt ekki að áætluð staðsetning þín sé birt.

## Upptenging og niðurtenging

| Stefna | Lýsing |
|-----------|-------------|
| **Uplink** | Skilaboð frá mesh-neti → MQTT-miðlari |
| **Downlink** | Skilaboð frá MQTT-miðlara → mesh-net |

Upptenging og niðurtenging eru stillingar fyrir hverja rás, ekki stillingar MQTT-einingarinnar. Opnaðu **Stillingar → Rásir**, ýttu á rásina og notaðu **MQTT Uplink Enabled** og **MQTT Downlink Enabled**. Sérhver rás sem þú vilt brúa út þarf upptengingu kveikta, og sérhver rás sem þú vilt að MQTT-umferð sé sett inn á þarf niðurtengingu kveikta.

## Skilaboðasnið

Gáttir birta pakka sem tvíundar mesh-protobuf á efninu `/2/e/`, sem er það sem brú milli hnúta í mesh-netinu notar.

Fastbúnaður 2.7 og eldri getur einnig birt læsilegt JSON á efninu `/2/json/` fyrir notendur utan mesh-netsins, svo sem mælaborð og heimilissjálfvirkni, þegar `json_enabled` er kveikt. Fastbúnaður 2.8 fjarlægði JSON-stuðning og hunsar reitinn. Appið sýnir **JSON Output Enabled** aðeins fyrir hnút á eldri fastbúnaði, eða meðan stillingin er enn kveikt, og meðan hún er kveikt gerist eigin MQTT-proxy appsins einnig áskrifandi að efninu `/2/json/` og afkóðar þau gögn.

## Dulkóðun og friðhelgi

Skilningur á lagskiptu dulkóðunarlíkaninu:

1. **Rásardulkóðun** fer fram á mesh-netinu *áður en* MQTT kemur til sögunnar. Ef rásin þín er með PSK er MQTT-gagnasvæðið þegar dulkóðað — miðlarinn og allir áskrifendur sjá aðeins dulritaðan texta.
2. **Encryption Enabled** (stillingin í einingunni) ákveður hvaða eintak pakkans gáttin birtir — það er ekki aukalag. Láttu það vera kveikt og miðlarinn fær pakkann enn dulkóðaðan með rásarlyklinum þínum. Slökktu á því og gáttin birtir afkóðaðan pakka, þannig að hver sem gerist áskrifandi að efninu les skilaboðin þín ódulkóðuð. Slökktu aðeins á því þegar þú átt miðlarann og vilt venjuleg gagnasvæði fyrir mælaborð.
3. **TLS** dulkóðar TCP-tenginguna við miðlarann sjálfan og kemur í veg fyrir hlerun á netlagi.

> 🔒 **Öryggi:** Opna almenna rásin hefur þekktan lykil. Skilaboð á almennu rásinni sem send eru um MQTT eru í raun **ódulkóðuð** — hver sem er getur afkóðað þau. Notaðu alltaf sérsniðinn PSK fyrir einkasamskipti.

## Bestu starfshættir

- Notaðu dulkóðun á rásarstigi (PSK) á rásum sem brúa yfir í MQTT
- Ekki kveikja á MQTT á hnút án eigin aðgangs að internetinu nema **MQTT Client Proxy** sé kveikt (hnúturinn setur í biðröð skilaboð sem hann getur ekki sent og sóar minni)
- Notaðu einkamiðlara fyrir viðkvæmar uppsetningar
- Gættu að loftnotkun þegar þú niðurtengir skilaboð úr annasömum MQTT-efnum — sérhvert niðurtengt skilaboð notar loftíma á staðbundna mesh-netinu þínu
- Íhugaðu að kveikja aðeins á upptengingu ef þú þarft bara að fylgjast með mesh-netinu þínu úr fjarska án þess að setja skilaboð til baka inn

## Úrræðaleit

### MQTT tengist ekki

- **Athugaðu Wi-Fi** — gáttahnúturinn verður að hafa virka internettengingu (Wi-Fi eða Ethernet). MQTT virkar ekki yfir LoRa-útvarpstenginguna sjálfa.
- **Staðfestu auðkenningu** — með röngum auðkenningargögnum mistekst flestum miðlurum þegjandi — athugaðu hvort aukabil séu í lok.
- **Eldveggur** — gátt 1883 (MQTT) eða 8883 (MQTT yfir TLS) verður að vera aðgengileg. Sum net leyfa aðeins vefumferð (gáttir 80 og 443).
- **DNS-uppflettingar** — ef þú notar sérsniðið heiti hýsils fyrir miðlara skaltu athuga hvort hnúturinn geti flett því upp. Prófaðu IP-vistfang miðlarans beint.

### Skilaboð brúast ekki

- **Athugaðu stillingar fyrir upptengingu/niðurtengingu** — ef aðeins upptenging er kveikt flæða skilaboð frá mesh-netinu yfir á MQTT en ekki til baka. Kveiktu á niðurtengingu á móttökugáttinni.
- **Rásarmisræmi** — báðar gáttir verða að deila sömu rás með sama PSK. Misræmi þýðir að skilaboðin eru dulkóðuð með mismunandi lyklum og birtast sem brak.
- **Efnismisræmi** — báðar gáttir verða að nota nákvæmlega sama rótarefni. Á opna miðlaranum skrifar stilling svæðis yfir sjálfgefna rót sem `msh/<REGION>` (til dæmis `msh/US`), þannig að gáttir á mismunandi svæðum hittast ekki fyrr en þú gefur báðum sömu skýru rót. Fastbúnaður 2.8.0 og eldri skrifar einnig yfir rót sem byrjar á `msh` á einkamiðlara.
- **Ignore MQTT er kveikt** — á svæði með takmörkun á vinnulotu kveikir hnúturinn á **Ignore MQTT** (LoRa-stillingar, **Advanced**) þegar þú stillir svæðið, og sleppir síðan öllum pökkum sem bárust honum um MQTT. Slökktu á því á móttökuhnútunum, ekki aðeins á gáttinni.
- **OK to MQTT er slökkt** — á opnum miðlara sendir gátt upp pakka annarra hnúta aðeins þegar sendandi hnúturinn er með **OK to MQTT** (LoRa-stillingar, **Advanced**) kveikt. Þín eigin umferð brúast hvort sem er; umferð nágranna þinna gerir það ekki fyrr en þeir velja það.

## Tengd efni

- [Stillingar — Einingar og stjórnun](settings-module-admin) — viðmiðunarhandbók fyrir MQTT-einingu
- [Skilaboð og rásir](messages-and-channels) — rásardulkóðun og uppsetning PSK
- [Leiðbeiningar um samþættingu MQTT](https://meshtastic.org/docs/software/integrations/mqtt) — ítarleg MQTT-skjöl á meshtastic.org
