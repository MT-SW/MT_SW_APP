---
title: Meadracha Nóid
parent: Treoir Úsáideora
nav_order: 5
last_updated: 2026-12-26
description: Telemetry dashboards for each mesh node — device health, environment sensors, air quality, signal quality, power, traceroute, and position history.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Meadracha Nóid

Soláthraíonn scáileán mionsonraí an nóid telemetry agus meadracha iomlána do gach nód ar do mhogall.

## Meadracha a fheiceáil

1. Téigh go **Nóid**.
2. Tapáil an nód ar mian leat a iniúchadh.
3. Scrollaigh go dtí an rannóg **Telemetry** agus faigh an catagóir ar mian leat — **Cáilíocht comhartha**, **Meadracha gléis**, **Meadracha timpeallachta**, **Meadracha cáilíochta aeir**, **Meadracha cumhachta**, **Suíomh**, agus an chuid eile.
4. Tapáil an cnaipe athnuachana ar líne chun léamh nua a iarraidh ón nód. Osclaíonn an cnaipe cairte in aice leis stair na catagóire sin, agus tagann sé le feiceáil nuair a thuairiscigh an nód an cineál sin telemetry.

![Mionsonraí nóid — gléas áitiúil](../../assets/screenshots/nodes_detail_local.png)

Leathnaíonn líne **Suíomh** chun sonraí suímh a thaispeáint do nóid a roinneann GPS:

![Ábhar suímh inlíne](../../assets/screenshots/nodes_position.png)

> ℹ️ **Nóta:** Níl meadracha ar fáil ach nuair a thuairiscigh an nód iargúlta iad. Nuashonraítear meadracha ag na heatraimh a chumraítear ar shocruithe telemetry gach nóid.

## Meadracha gléis

Faisnéis oibriúcháin bhunúsach a thuairiscíonn gach nód:

| Méadracht | Cur síos |
|--------|-------------|
| Leibhéal cadhnra | Céatadán reatha na cadhnra |
| Voltas | Léamh voltais na cadhnra |
| ChUtil | Céatadán an aeir áitiúil atá in úsáid |
| AirUtil | Céatadán na huaire deireanaí a chaith an nód seo ag craoladh |
| Am ar lí | Am ó athtosú deireanach |

Níl cárta ag Meadracha gléis ar scáileán mionsonraí an nóid. Úsáid an cnaipe cairte ar a líne chun scáileán Mheadracha gléis a oscailt, áit a bhfuil leibhéal na cadhnra, an voltas, ChUtil agus AirUtil plotáilte thar am agus áit a liostaítear gach léamh — an t-am ar lí san áireamh — lena stampa ama faoi. Roghnaigh frámaí ama ag barr an scáileáin, agus úsáid an deilbhín sábhála sa bharra aipe chun stair infheicthe a easpórtáil mar CSV.

Clúdaíonn cairteacha, liostaí agus easpórtálacha telemetry na 10,000 léamh is nuaí a choinníonn log na bpaicéad do nód. Thar sin, deir **Gach** sin faoi na tréimhsí ama.

> 💡 **Leid:** Nuair a thaispeánann catagóir cártaí — Timpeallacht, Cáilíocht Aeir agus Cumhacht — coinnigh cárta ar ghlac fada chun a luach a chóipeáil chuig an ngearrthaisce. Ar scáileán cairte, bain pinseáil chun an t-ais ama a zúmáil. Ciallaíonn briseadh i líne go raibh an nód ciúin níos faide ná mar is gnách, agus is léamh é ponc a bhfuil briseadh air ar an dá thaobh.

## Meadracha timpeallachta

Sonraí braiteora timpeallachta (teastaíonn crua-earraí comhoiriúnacha uait):

| Méadracht | Samplaí braiteora |
|--------|-----------------|
| Teocht | BME280, BME680, SHT31 |
| Taise | BME280, BME680, SHT31 |
| Brú baramétrach | BME280, BMP280 |
| Friotaíocht gáis | BME680 |
| IAQ (Cáilíocht Aeir) | BME680 |

Déantar cairteacha de mhéadracha timpeallachta thar am, cairt amháin in aghaidh aonaid, ceann ar bharr an chéile: teocht, taise, brú, agus gach léamh eile a thuairiscíonn an nód, tugann siad a gcairt féin, leis an aonad ar an ais Y. Ritheann taise agus taise ithreach ó 0 go 100%. Ní fhaigheann aonad gan sonraí cairt. Tá friotaíocht gáis in kΩ, agus bíonn sé as ar siúl agus an nód ag tuairisciú IAQ, ar a bhfuil sé bunaithe. Cliceáil ar a sliseog chun é a thaispeáint.

Is luach aonair 0–500+ é innéacs **IAQ (Cáilíocht Aeir Istigh)** BME680, a eascraítear ó fhriotaíocht gháis, agus taispeántar é i gcoinne scála seacht mbanda. Tá dath agus lipéad ag gach banda:

| IAQ | Lipéad |
|-----|-------|
| 0–50 | Den scoth |
| 51–100 | Maith |
| 101–150 | Truaillithe beagán |
| 151–200 | Truaillithe go measartha |
| 201–250 | Truaillithe go trom |
| 251–350 | Truaillithe go dona |
| 351 agus os a cionn | Truaillithe go hiomlán |

Cuireann cairt IAQ scáth ar na bandaí seo taobh thiar den líne.

Ar scáileán mionsonraí nóid tagann an tíl **IAQ** chun tosaigh ar léamha na timpeallachta. Taispeánann sé an luach lena lipéad banda, mar shampla **120 (Truaillithe beagán)**, i ndath an bhanda, le barra grádáin a mharcálann cá dtiteann an luach ar an scála. Tapáil é chun an míniú a oscailt.

![Míniú IAQ ag liostú na seacht mbanda lena ndathanna](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Leid:** Teastaíonn braiteoir nasctha leis an nód iargúlta do mheadracha timpeallachta. Ní thuairiscíonn gach nód sonraí timpeallachta. Féach [Telemetry & Braiteoirí](telemetry-and-sensors) le haghaidh liosta iomlán na mbraiteoirí tacaithe.

## Meadracha cáilíochta aeir

Is radharc meadrachta ar leith é Cáilíocht Aeir do nóid a bhfuil braiteoir mãs-ábhar méide, innéacs gáis nó CO₂ acu. Tá sé **ar leith ón léamh IAQ BME680** a liostaítear faoi Mheadracha timpeallachta — is innéacs aonair é IAQ a eascraítear ó fhriotaíocht gháis, agus cairtíonn radharc na Cáilíochta Aeir na tomhais mhais, VOC, NOx agus CO₂.

Tagann na hinnéacsanna ar dtús, ansin CO₂, agus ansin na léamha amha mhais: AQI, Innéacs VOC, Innéacs NOx, CO₂, PM2.5, PM1.0, PM10.

| Méadracht | Aonad | Cur síos |
|--------|------|-------------|
| AQI | innéacs EPA | AQI EPA **NowCast** ríomhtha ó stair PM2.5 le déanaí an nóid, le lipéad tromchúis códaithe de dhath agus barra grádáin. Déantar léamha a mheánú in aghaidh na huaire clog, mar a dhéanann EPA, agus taispeántar an AQI fad a bhfuil léamh ag 2 cheann de 3 uair an chloig dheireanacha |
| Innéacs VOC | 1–500 | Innéacs VOC Sensirion (SGP40, SGP41, SEN5x): **Gnáth** suas le 100, **Measartha** suas le 250, **Ard** suas le 400, **An-ard** os a chionn, le barra grádáin |
| Innéacs NOx | 1–500 | Innéacs NOx Sensirion (SGP41, SEN5x): **Gnáth** suas le 20, **Measartha** suas le 150, **Ard** suas le 300, **An-ard** os a chionn, le barra grádáin |
| CO₂ | ppm | Tiúchan dé-ocsaíd charbóin |
| PM2.5 | µg/m³ | Mais cháithníneach suas go 2.5 micreamhéadar |
| PM1.0 | µg/m³ | Mais cháithníneach suas go 1.0 micreamhéadar |
| PM10 | µg/m³ | Mais cháithníneach suas go 10 micreamhéadar |
| Teocht CO₂ | °C / °F | Teocht a thuairisctear ag braiteoir CO₂ féin (m.sh. SCD4x) |
| Taise CO₂ | % | Taise choibhneasta a thuairisctear ag braiteoir CO₂ |

Tá léamha CO₂ dathchódaithe de réir tromchúise ionas gur féidir cáilíocht an aeir a léamh ar an toirt. Úsáideann an modh dorcha tonacha níos éadroime de na datha céanna:

| Banda | Raon CO₂ (ppm) | Dath |
|------|-----------------|-------|
| Maith | < 1000 | Glas |
| Stuama | < 2000 | Ómra |
| Lag | < 5000 | Oráiste |
| Neamhshábháilte | < 30000 | Dearg |
| Eacaigh | ≥ 30000 | Dearg dorcha |

![Léamha cáilíochta aeir le tromchúis CO₂ códaithe de dhath](../../assets/screenshots/node-metrics_air_quality.png)

Liostaítear an líne **Meadracha cáilíochta aeir** i gcónaí ar scáileán mionsonraí an nóid; tagann a chnaipe cairte le feiceáil nuair a thuairiscigh an nód telemetry cáilíochta aeir. Ón radharc Cáilíocht Aeir is féidir leat:

- **Frám ama** a roghnú do na cairteacha. Roinneann léamha mais cháithníneach ais amháin a scálaítear ionas go bhfanann léamha nialasacha le feiceáil, agus tá ais ar leith ag CO₂ ar dheis ionas nach ngreamaíonn sé iad.
- Scag le **sliseogaméadrachta** — ní thaispeántar ach méadracha a bhfuil sonraí acu. Nuair a bhíonn AQI sa log, tosaíonn an chairt ar na táscairí agus CO₂, agus fanann léamha mín-ábhair as an gcairt agus as iontrálacha an logá a bhfuil AQI acu. Nuair a bhíonn AQI, VOC, NOx nó CO₂ ar an gcairt leo féin, scáthaíonn a mbandaí tromchúise an cúlra. Fanann sliseog a chas tú air nó as mar sin an chéad uair eile a osclaíonn tú an radharc; oibríonn sliseoga finscéal chairt na Timpeallachta mar an gcéanna.
- Tapáil an tíl **AQI**, **Innéacs VOC** nó **Innéacs NOx** ar scáileán mionsonraí an nóid chun a finscéal a oscailt.
- **Athnuaigh / iarr** an telemetry cáilíochta aeir is déanaí.
- **Easpórtáil go CSV** le haghaidh anailíse i scarbhileog.

Féach [Telemetry & Braiteoirí](telemetry-and-sensors) le haghaidh crua-earraí cáilíochta aeir tacaithe.

## Cáilíocht comhartha

Faisnéis cháilíochta comhartha raidió:

| Méadracht | Cur síos |
|--------|-------------|
| SNR | Cóimheas comhartha-go-torann (is airde is fearr) |
| RSSI | Innéacs Neart Comhartha Faighte (is gaire do 0 is fearr) |
| Urlár an torainn | Torann RF cúlra áitiúil i dBm (is diúltaí is ciúine) |

### Tagairt cháilíochta comhartha

Meastar cáilíocht an chomhartha ó **SNR i gcoibhneas le urlár díchódaithe an réamhshocraithe modem LoRa ghníomhaigh**, ní ó thairseacha socraithe — ciallaíonn SNR áirithe rudaí difriúla ar réamhshocruithe difriúla (mar shampla, meastar −16 dB Maith ar Long Fast ach Gan ar Short Fast). Nuair a bhíonn RSSI agus léamh urlár an torainn araon ar fáil, meastann an aip freisin an difríocht eatarthu i gcoinne theorainn an réamhshocraithe agus úsáideann sí an meas is measa. Murach sin, is taispeáint amháin é RSSI. Sa tábla, is é *teorainn* teorainn SNR an réamhshocraithe.

| Cáilíocht | Critéir |
|---------|----------|
| Maith | SNR os cionn theorainn an réamhshocraithe |
| Measartha | níos lú ná 5.5 dB faoi an teorainn |
| Olc | 5.5 dB go 7.5 dB faoi an teorainn |
| Gan | níos mó ná 7.5 dB faoi an teorainn |

Féach [Ag tuiscint an Mhéadair Comhartha](signal-meter) le haghaidh an mhíniú iomláin.

Taispeántar Staitisticí Áitiúla ó do nód nasctha i Cáilíocht Comhartha freisin nuair is féidir. Áirítear leis na loganna seo urlár torainn, cuntair trafaic, cuntair athsheachadáin, líon na nód ar líne, agus am ar bun. Úsáideann cairt an urlair torainn líne thagartha briste ag −85 dBm chun timpeallacht RF gnóthach a shainaithint. Nuair a bhíonn SNR á léiriú, marcálann línte lipéadaithe cá dtosaíonn graiding Maith, Meán agus Olc do do réamhshocrú LoRa.

- **Iarr** — iarr tuairisc úr telemetry Staitisticí Áitiúla ón nód nasctha
- **Glan** — bain logaí Staitisticí Áitiúla don nód sin
- **Sábháil** — easpórtáil stair infheicthe Staitisticí Áitiúla mar CSV

## Meadracha cumhachta

Telemetry bainistíochta cumhachta (teastaíonn braiteoir INA nó crua-earraí comhoiriúnacha uait):

| Méadracht | Cur síos |
|--------|-------------|
| Voltas | Léamh voltais in aghaidh an chainéil |
| Srian | Tarraingt in aghaidh an chainéil, i milliamps |

Taispeánann scáileán mionsonraí an nóid cárta do gach cainéal a thuairiscigh sonraí, suas le hocht, faoin ainm a thug tú don chainéal nó faoi **Cainéal** *N*. Taispeánann cainéal a thuairiscigh voltas amháin nó srian amháin an léamh sin amháin. Osclaíonn an cnaipe cairte ar líne **Meadracha cumhachta** scáileán na cairte. Liostaíonn sé tíl do gach cainéal a thuairiscigh sonraí, suas le hocht, agus cairtíonn sé an ceann a roghnaíonn tú. Úsáid an réimse lipéid faoi na tílí chun ainm d'fhéin a thabhairt do chainéal, mar shampla Gréine nó Cadhnra. Ní ríomhann an aip wattage ó voltas agus srian.

## Traceroute

Taispeánann Traceroute an conair a leanann teachtaireacht tríd an mogall:

1. Ó rannóg **Telemetry** de scáileán mionsonraí an nóid, tapáil an cnaipe athnuachana ar líne **Traceroute**. Ní féidir traceroute a dhéanamh ar do nód féin. Seolann an aip traceroute amháin ar a mhéad gach 10 soicind, chuig aon nód, agus roinneann **Conair Trace** i roghchlár brúite fada liosta an nóid an fuacht sin.
2. Seolann an aip iarratas traceroute chuig an nód sprice. Léitear an t-iarratas **Ag fanacht ar fhreagra** sa stair go dtí go socraítear é.
3. Taispeánann torthaí gach hop lena SNR.

Taispeánann fáinne ar an gcnaipe traceroute na soicindí atá fágtha go dtí go gceadaítear an t-iarratas eile, agus léann **Conair Trace** ar liosta na nód **Conair Trace in** *N* **s** thar an bhfanacht chéanna.

### Torthaí Traceroute a léamh

Is turas timthrialla é traceroute, mar sin iompraíonn gach toradh sábháilte líon hop i ngach treo, **Hops Ar Aghaidh** agus **Hops Ar Ais**, chomh maith leis an am **Turas Timthrialla** i soicindí. Marcálann toradh a mbítear ag rá **Díreach** gur shroich sé an sprioc gan athsheachadán idir an dá cheann. Tapáil toradh chun an conair a rianadh i dtreo an chinn scríbe agus an chonair a rianadh ar ais chugat a léamh, le SNR gach hop. Tairgeann an radharc sin **Féach ar an léarscáil**, a tharraingíonn an conair chéanna le conair i dtreo an chinn scríbe soladach agus conair ar ais chugat briste, ar choinníoll go bhfuil suíomh roinnte ag an nód tosaigh agus ag an nód sprice araon.

Léitear nód athsheachadáin nár thaifead é féin sa chonair mar **Hop anaithnid**, agus léitear nód athsheachadáin nach bhfuil taifead aige ina nód mar a aitheantas nóid, mar shampla `!a1b2c3d4`. Marcáiltear hop ar cloisteadh a nód go deireanach tríd an MQTT mar `(MQTT)`.

Coinníonn an stair traceroutes nach iarr an aip seo freisin:

- **Breathnaithe** marcálann sé freagra ón nód seo ar iarratas a rinneadh in áit eile, mar shampla ceann a thosaigh ó scáileán do nóid féin. Tá líon hop aige ach gan am turais timthrialla, agus is fáinní folmha a bhfuil a phointí ar an gcairt.
- **Rianaithe ag** *nód* marcálann sé traceroute a rith an nód sin ar do cheannsa. Taispeánann sé an chonair isteach le SNR gach hop, ach gan conair ar ais, gan am turais timthrialla, agus gan léarscáil, agus fanann sé as an gcairt.

Ciallaíonn toradh a mbítear ag rá **Gan Freagra** nár fhreagair an sprioc laistigh de dhá nóiméad, nó gur thuairiscigh an mogall nach bhféadfaí an t-iarratas a sheachadadh. B'fhéidir go bhfuil an sprioc as raon, ina codladh, nó cumraithe gan freagairt. Fan go nglanfaidh an fuacht 10 soicind agus bain triail eile as; má theipeann air arís agus arís eile, seol teachtaireacht dhíreach ar dtús chun a dheimhniú go bhfuil an nód inrochtana ar chor ar bith.

Ciallaíonn toradh a mbítear ag rá **Teorainn ráta** gur dhiúltaigh do nód don iarratas toisc go seolann sé traceroute amháin gach 10 soicind. Fan leis an bhfuacht agus bain triail eile as.

## Logáil suímh

Osclaíonn an cnaipe cairte ar líne **Suíomh** stair suímh an nóid: a rian ar léarscáil, agus liosta de gach tuairisc suímh le domhanleithead, fadlíne, satailítí le feiceáil, airde, luas, treo, agus stampa ama. Ón bharra aipe is féidir leat:

- **Easpórtáil GPX** chun an rian a shábháil mar chomhad GPX. Fágtar tuairiscí gan seasamh GPS ar lár.
- Sábháil an liosta mar CSV.
- **Glan** an rian taifeadta, tar éis deimhniú. Ní féidir é seo a chealú.
- Iarr suíomh úr ó nód iargúlta.

## Eolas Comharsan

Taispeánann sé na nóid ar féidir le nód áirithe a chloisteáil go díreach, úsáideach chun topology an mhogaill a thuiscint. Tagann an líne **Eolas Comharsan** le feiceáil nuair a shroich liosta comharsan an nóid sin an aip, nó fad a bhíonn an modúl ar siúl do do nód nasctha. Cairtíonn a logáil comhaireamh comharsan agus SNR meán gach tuairisc, agus liostaíonn sí gach tuairisc agus gach iarratas nár fhreagair. Féach [Aimsiú Mogaill Áitiúil](discovery#eolas-comharsan) chun an modúl a chasadh air.

## Meadracha Óstach

Tuairiscíonn nóid a ritheann MT_SW ar óstach Linux, mar Raspberry Pi, sláinte an óstaigh féin: cuimhne shaor, spás diosca saor, meánluchtanna ar feadh aon, cúig agus cúig déag nóiméad, agus cé chomh fada is atá an t-óstach ar bun. Tá barra luchta lán ag luchtú 1.00. Liostaítear an ró **Méadracha Óstaigh** i gcónaí; feictear a chnaipe cairte nuair a thuairisc nód iad.

## Meadracha PAX

Tuairiscíonn nód a bhfuil an modúl comhaireamh PAX ag rith air cé mhéad gléas Wi-Fi agus Bluetooth a chonaic sé in aice láimhe, mar mheastachán ar mhéid an tslua, agus cairtíonn sé an dá chomhaireamh i dteannta a suime. Liostaítear an líne **Meadracha PAX** i gcónaí; tagann a cnaipe cairte le feiceáil nuair a thuairiscigh nód iad. Is gléasanna iad na comhaireamh, ní daoine.

## Ábhair ghaolmhara

- [Nóid](nodes) — liosta na nód, scagadh agus sórtáil
- [Telemetry & Braiteoirí](telemetry-and-sensors) — braiteoirí tacaithe agus cumraíocht
- [Méadar Comhartha](signal-meter) — conas a ríomhtar cáilíocht comhartha ó SNR agus RSSI
- [Aimsiú Mogaill Áitiúil](discovery) — mionsonraí traceroute agus eolas comharsan
- [Aonaid & Lócail](units-and-locale) — formáidí taispeána teochta, fad agus luais
