---
title: Teachtaireachtaí & Cainéil
parent: Treoir Úsáideora
nav_order: 3
last_updated: 2026-12-30
description: Send and receive messages, manage channels, configure encryption, search conversations, and use quick chat, reactions, and message actions.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Teachtaireachtaí & Cainéil

Tacaíonn MT_SW le dhá mhód cumarsáide: **craolta cainéil** agus **teachtaireachtaí díreacha**.

## Cainéil

Is grúpaí comhroinnte cumarsáide iad cainéil. Is féidir le gach nód a bhfuil an eochair cainéil chéanna cumraithe air teachtaireachtaí a léamh agus a sheoladh ar an gcainéal sin.

### Príomhchainéal

Tagann gach nód mesh leis an gcainéal réamhshocraithe **LongFast**. Criptítear é le heochair réamhshocraithe a bhfuil aithne mhaith uirthi, mar sin is féidir le duine ar bith ar an réamhshocrú céanna é a léamh.

### Slándáil Cainéil

Tá deilbhín glais ar gach cainéal a léiríonn cé chomh maith agus atá sé cosanta. Tapáil an deilbhín chun an míniú céanna a fheiceáil san aip.

| Deilbhín | Cad atá i gceist leis |
|------|---------------|
| Glas dúnta glas | Tá an cainéal criptithe go slán, le heochair AES 128-giotán nó 256-giotán. |
| Glas oscailte buí | Níl an cainéal criptithe go slán — ní úsáideann sé eochair ar bith, nó eochair aon-bhearta aitheanta — agus ní iompraíonn sé suíomh beacht. |
| Glas oscailte dearg | Níl criptiú slán ann, agus iompraíonn an cainéal sonraí suímh bheachta. |
| Glas oscailte dearg le bunsonn rabhaidh | Níl criptiú slán ann, iompraíonn sé sonraí suímh bheachta, agus uasnasctar na sonraí sin chuig an idirlíon thar MQTT. |

Ní athraíonn fad na heochrach an deilbhín féin: taispeánann eochair 128-giotán agus eochair 256-giotán araon an glas glas.

> 🔒 **Slándáil:** Socraigh PSK uathúil i gcónaí le haghaidh cumarsáide phríobháidí. Tá an cainéal réamhshocraithe ar oscailt d'aon ghnó, ionas gur féidir le húsáideoirí nua an mesh a aimsiú — ach ba chóir duit cainéal criptithe ar leith a chruthú d'aon rud íogair.

### Cainéal a Chur Leis

1. Ceangail le do nód. Fanann an réimse **Cainéil** liath go dtí go mbíonn nasc ag an aip — féach [Nascanna](connections).
2. Téigh go **Socruithe**, ansin tapáil **Cainéil** faoi **Cumraíocht**.
3. Tapáil an cnaipe **+** chun cainéal a chur leis. Osclaíonn an t-eagarthóir ar an iontráil nua.
4. Socraigh ainm an chainéil agus an **PSK**, agus roghnaigh an bhfuil uplink agus downlink MQTT ag an gcainéal. Nuair a ainmníonn tú cainéal nua, gineann sé eochair nua 256-giotán duit; gineann an deilbhín athnuachana in aice le **PSK** ceann eile.
5. Tapáil **Sábháil** chun an t-eagarthóir a dhúnadh. Ní bhíonn an t-athrú ach ar do fhón go fóill.
6. Tapáil **Seol** ag bun liosta na gcainéal chun na hathruithe a scríobh chuig an nód. Scoireann **Cealaigh**, nó fágann tú an scáileán gan **Seol** a thapáil, na hathruithe.
7. Roghnach: roinn na cainéil leis na daoine a dteastaíonn rochtain uathu — féach [Cainéil a roinnt agus a allmhairiú](#cainéil-a-roinnt-agus-a-allmhairiú).

Nuair a thapáileann tú cainéal atá ann cheana, osclaíonn an t-eagarthóir céanna, áit ar féidir leat an t-ainm, an PSK, uplink agus downlink MQTT, agus cruinneas suímh a athrú. Ar chainéal nach bhfuil criptithe go slán, bíonn **Suíomh beacht** as, agus stopann sleamhnán an chruinnis ag 15 giotán. Ar fhirmware 2.7.13 nó níos nuaí tá **Balbhaigh ar an ngléas** freisin san eagarthóir, do do nód féin agus tríd an riarachán iargúlta. Cuireann sé fuaim na cloiche, an LED agus foláirimh an scáileáin ar an ngléas ar mute, agus a fhógraí in gach aip atá nasctha leis, ach amháin foláireamh criticiúil nó teachtaireacht a luann tú. Cuireann teachtaireacht a bhfuil carachtar cloigín inti foláirimh cloigín an ghléis ar siúl fós, má tá siad ar siúl. Ar an dtab **Teachtaireachtaí** taispeánann cainéal den sórt sin deilbhín an mute, agus deir a dhialóg **Balbhaigh fógraí** go bhfuil sé balbh ar an ngléas. Ní iompraíonn cód roinnte cainéil mute riamh, agus coinníonn allmhairiú na mutes a léigh an aip ó do nód go deireanach. Fanann gach eagarthóireacht ar an scáileán seo — cainéal a chur leis, a athrú, a scriosadh nó a tharraingt in ord nua — ar **Seol** ar an gcaoi chéanna.

### Cainéil a roinnt agus a allmhairiú

Ar an scáileán **Cainéil**, tapáil **Roinn Cainéil** chun cód QR agus nasc a thaispeáint do na cainéil ar do nód. Ar Android, ceanglaíonn an nasc a roinntear an cód QR mar íomhá freisin. Ar dheasc, sábhálann **Sábháil cód QR** an cód mar PNG, mar a dhéanann sé i mbrabhsálaí nach féidir leis téacs a roinnt. Roghnaigh cad a dhéanann an cód ar nód an duine eile sula dtugann tú amach é:

- **Ionadaigh** scríobhann thar gach cainéal ar a nód le do cheannsa agus cuireann sé do shocruithe LoRa i bhfeidhm.
- **Cuir leis** coinníonn sé a gcainéil agus a socruithe LoRa agus cuireann do cheannsa leo.

Ar fhón Android a bhfuil Bluetooth air, priontálann **Priontáil lipéad** sa dialóg sin an cód mar lipéad cainéil ar phriontóir lipéad Niimbot D110 nó B1, mar a phriontáiltear [teagmháil mar chlib ainm](nodes#clib-ainm-a-phriontáil). Ainmníonn an lipéad an chéad chainéal, a réigiún agus a réamhshocrú, agus deir sé an gcuireann scanadh é cainéil leis nó an ionadaíonn sé iad. Ní phriontáiltear tacar cainéal a mbeadh a chód QR róchiúin le scanadh ón lipéad; roinn cainéil níos lú chun ceann a phriontáil.

Chun cainéil duine eile a ghlacadh, úsáid cnaipe an allmhairithe ar an scáileán céanna: **Scan Cód QR Cainéal Roinnte**, **Ionchur URL Cainéil Roinnte**, nó, ar fhón a bhfuil NFC air, **Scan Cainéal Roinnte NFC**. Liostaíonn dialóg **Allmhairigh cainéil** na cainéil atá ag teacht isteach. Osclaíonn cód a rinneadh le **Ionadaigh** le **Ionadaigh** roghnaithe, tairgeann cód a rinneadh le **Cuir leis** ach **Cuir leis** amháin, agus ní roghnaíonn an rialú **Ionadaigh** agus **Cuir leis** ach an mód: ní athraíonn aon rud ar do nód go dtapáileann tú **Ionadaigh cainéil** nó **Cuir cainéil leis**. Lipéadaíonn cainéal a sheolann teachtaireachtaí chuig MQTT nó uathu, nó a roinneann do shuíomh, é sin ar a líne.

- **Ionadaigh** baintear na cainéil ar do nód, ansin liostaítear gach socrú LoRa a athróidh. Tagann athruithe ar sheoladh agus ar fháil, mar múchadh an tarchur, ar dtús ina ngrúpa féin.
- **Cuir leis** coinníonn sé cainéil agus socruithe LoRa do nóid, ligeann duit na cainéil ag teacht isteach atá uait a roghnú, agus taispeánann sé cé mhéad sliotán cainéil atá in úsáid. Mura bhfuil an roghnú ag teacht isteach, deir líne cé mhéad cainéal nua a chaithfidh tú a dhí-roghnú. Ní féidir cainéal atá ar do nód a dhí-roghnú chun spás a dhéanamh ach nuair atá do nód lán, agus ansin deir líne dhearg cé mhéad de do chainéil a bhainfear. Lipéadaítear ar a líne cainéal ag teacht isteach a bhfuil ainm mar cheann de do chuid agat aige ach eochair eile.

Fanann teideal agus cnaipí **Cealaigh** agus deimhnithe amharc agus an liosta ag scrollú. Mura n-éiríonn leis an allmhairiú, mar shampla toisc gur dhícheangail an nód, deir teachtaireacht sin le cnaipe **Bain triail arís**. Go dtí go léann an aip cainéil do nóid, deir an dialóg sin agus ní féidir tapáil ar aon chnaipe deimhnithe.

Nuair a roinntear nasc cainéil isteach i MT_SW ó aip eile, ina aonar, osclaíonn sé an dialóg céanna **Allmhairigh cainéil**. Osclaíonn aon téacs roinnte eile mar theachtaireacht le seoladh.

### Cainéil Chartlainne

Baineann comhrá leis an gcainéal a bhí ar siúl air, ní leis an sliotán a bhí ag an gcainéal sin. Nuair a fhágann cainéal do nód — scanann tú cód QR cainéil eile, ionadaíonn tú eochair cainéil, nó athraíonn tú an réamhshocrú modem — **cartlanntar** an comhrá sin in ionad a scriosadh nó a chumasc leis an rud a ghlacann an sliotán.

Iompraíonn comhrá cartlainne:

- fanann sé sa liosta **Cainéil** faoin ainm a bhí ag an gcainéal, faoi chainéil do nóid, marcáilte le deilbhín stair;
- coinníonn sé a stair teachtaireachtaí iomlán, inchuardaithe mar is gnách;
- is léamh-amháin é — ní féidir leat seoladh, freagairt nó imoibriú, mar nach bhfuil an cainéal ar an nód a sheolfadh tú air a thuilleadh, agus ní thairgtear é mar sprioc roinnte;
- filleann sé go huathoibríoch má chuireann tú an cainéal sin díreach arís leis, ag tabhairt a theachtaireachtaí ar ais chuig an sliotán beo.

Athraíonn an réamhshocrú modem an cainéal a chartlannú freisin: is cuid d'aitheantas cainéal réamhshocraithe é an réamhshocrú, mar sin is cainéil difriúla iad **LongFast** agus **MediumFast** cé nach ndearnadh athrú ar an ainm ná ar an eochair. Ní chartlannaíonn athrú ar an réigiún amháin aon rud.

Chun comhrá cartlainne a bhaint go deo, sleamhnaigh ar chlé é sa liosta comhrá, nó tapáil agus coinnigh é agus scrios é ón mbarra gníomhartha.

## Teachtaireachtaí Díreacha

Téann teachtaireachtaí díreacha (DManna) chuig nód ar leith. Nuair a bhíonn eochracha poiblí a chéile ag an mbeirt nód, criptíonn do nód an teachtaireacht chuig eochair phoiblí an nóid eile, mar sin ní féidir le duine ar bith eile ar an mesh í a léamh — fiú nóid a roinneann do chainéal. Ní chriptíonn nód ceadúnaithe (Ham) riamh: téann a theachtaireachtaí díreacha amach gan criptiú, inléite ag duine ar bith sa raon, agus ní nglacann ach nód ceadúnaithe leo.

Mura bhfuil do nód ceadúnaithe, caithfidh eochair phoiblí an nóid eile a bheith aige cheana féin sula dtiocfaidh sé ar DM a sheoladh. Taistealaíonn eochracha laistigh d'fhaisnéis an nóid, a chraoltar nóid de réir tréimhse, mar sin is minic a shroicheann an eochair ina haonar nuair a bhíonn cloiste agat ón nód sin. Go dtí sin, diúltaíonn nód a bhfuil péire eochracha féin aige — an réamhshocrú — an seoladh seachas titim ar chriptiú cainéil, agus taispeántar **Eochair an fhaighteora ar iarraidh** ar an teachtaireacht.

Tá deilbhín criptithe ar an mbarr uachtair de chomhrá eochair phoiblí. Ciallaíonn glas dúnta glas go bhfuil an teachtaireacht dhíreach cosanta le criptiú eochrach poiblí; ciallaíonn eochair dhearg trasnaithe go ndeachaigh eochair phoiblí an nóid athrú agus nach meaitseálann sí an ceann a stóráil do nód a thuilleadh. Tapáil an deilbhín chun na sonraí a fheiceáil. Léiríonn an deilbhín seo criptiú an chomhrá, mar sin coinníonn sé na glais ag gach leagan firmware seachas na bannaí sínithe nó fíoraithe ón liosta nód a thaispeáint. Má shroicheann freagra criptithe le heochair chainéil seachas criptiú eochrach phoiblí, fanann sé sa chomhrá céanna agus tá glas oscailte buí lena mhionsonraí comhartha; is féidir le duine ar bith a bhfuil an eochair chainéil sin acu é a léamh. Brúigh an teachtaireacht ar feadh tamaill chun na sonraí a fheiceáil.

### Teachtaireacht dhíreach a sheoladh

1. Oscail an dtab **Teachtaireachtaí** agus roghnaigh comhrá, nó tadhall agus coinnigh nód sa liosta nód agus roghnaigh **Teachtaireacht**.
2. Clóscríobh do theachtaireacht agus tapáil **Seol**.

Ar mhéarchlár crua-earraí, seolann Enter an teachtaireacht agus tosaíonn Shift+Enter líne nua. Tosaíonn eochair Enter na méarchláir ar an scáileán i gcónaí líne nua.

### Liosta comhrá a bhainistiú

Liostaíonn an dtab **Teachtaireachtaí** do chomhráite. Taispeánann gach líne an rud is gá duit ar an toirt, agus is féidir leat gníomhú air go díreach:

- **Tá dréacht neamhsheolta ann fós.** Clóscríobh i gcomhrá agus fág gan seoladh é, agus tá an téacs fós ann nuair a thagann tú ar ais. Taispeánann an líne é mar `Dréacht: …` in ionad na teachtaireachta is déanaí — is é dréacht neamhsheolta an rud a bhfuil an líne ag fanacht **ort** air.
- **Bosca neamhléite.** Tá líon ar an líne go dtí go n-osclaíonn tú an comhrá.
- **Sleamhnaigh ar dheis chun balbhú** (sleamhnaigh arís chun a dhí-bhalbhú) agus **sleamhnaigh ar chlé chun scriosadh**. Balbhaíonn sleamhnú go dtí go ndí-bhalbhaíonn tú. Iarrann scriosadh ar dtús; taispeánann balbhú pointeáil le **Cealaigh**. Is é an fón féin a dhéanann na mutes seo; coinníonn cainéal atá balbh ar an ngléas balbh go dtí go múchann tú **Balbhaigh ar an ngléas** san [eagarthóir cainéil](#cainéal-a-chur-leis).
- **Tapáil agus coinnigh chun a roghnú** comhrá amháin nó níos mó, ansin úsáid an barra gníomhartha chun **Pionnáil**, **Marcáil neamhléite**, balbhú nó scriosadh a dhéanamh orthu le chéile. Osclaíonn balbhú an bharra gníomhartha **Balbhaigh fógraí**, áit a roghnaíonn tú **8 uair an chloig**, **1 seachtain**, nó **Riamh**, nó **Díbhalbhaigh**. Nuair a bhíonn gach comhrá roghnaithe pionnáilte cheana féin, athraíonn **Pionnáil** go **Díphionnáil**. Tá marcóir pionnála ar chomhráite pionnáilte agus éiríonn siad go barr **a ngnéithe féin**.
- **Deilbhín (i) ag barr an liosta** oscailtear treoir ghearr: cad a dhéanann tapáil, tapáil agus coinnigh agus sleamhnú, conas balbhú, agus cad atá i gceist le lipéid seachadta.
- **Is mar an gcéanna iad fad na mutes áit ar bith:** 1 uair an chloig, 24 uair an chloig, 2 lá, 1 seachtain, 2 sheachtain, 1 mhí nó riamh (comhráite príobháideacha, cainéil agus gléas ar chainéal). Leanann mutes 8 uair an chloig níos sine ag obair go dtí go dtéann siad in éag. Sábhálfar teachtaireachtaí balbha fós; tá fógraí agus fuaim as amháin.
- **Tá an liosta roinnte ina Chainéil agus ina Theachtaireachtaí Díreacha**, gach ceann le ceanntásc inphléite agus gach ceann dá shórtáil ina aonar — mar sin éiríonn teachtaireacht dhíreach phionnáilte laistigh dá rannán féin, ní os cionn rannán na gCainéal.

### Boilgéid Chomhrá

Ar Android 11 agus níos nuaí, is féidir teachtaireacht fógra a oscailt mar **bholgán** snámhach a fhanann ar barr an ruda eile atá á dhéanamh agat. Tapáil deilbhín an bholgáin ar an bhfógra chun comhrá a ardú; cuimhníonn Android ar an rogha in aghaidh an chomhrá, agus rialaíonn socruithe Boilgéid an chórais an dtairgtear iad ar chor ar bith.

### Stáit Teachtaireachta

Ní thaispeántar lipéad stádais ach faoi **do** theachtaireachtaí amach féin (ní thaispeánann teachtaireachtaí ó dhaoine eile aon lipéad stádais):

| Staid | Brí |
|-------|---------|
| Ag seoladh... | Curtha in ciú nó tugtha do do nód cheana féin, gan réiteach ar bith fós. Roinneann an dá chéim an téacs seo, ach athraíonn an deilbhín agus an dath de réir mar a dhul chun cinn — scamall uaslódála buí agus é i gciú, saighead ghorm nuair a bhfuil an nód tugtha aige |
| Seachadta chuig an bhfaighteoir | Tháinig admháil ar ais do theachtaireacht dhíreach |
| Seachadta chuig an bhfaighteoir · cruthúnas | An dearbhú is láidre. Bhí cruthúnas san admháil nach bhféadfadh ach an faighteoir a tháirgeadh. Teastaíonn firmware 2.8.1 nó níos nuaí |
| Theip ar chruthúnas seachadta | Admhaigh rud éigin an teachtaireacht gan an eochair nach bhfuil ag ach an faighteoir, mar sin ní thaispeánann an admháil go bhfuair an faighteoir é |
| Seachadta chuig an mesh | Maidir le craoladh cainéil, shroich an teachtaireacht an mesh (níl admháil in aghaidh gach faighteora ag craolta) |
| Athsheoladh, gan deimhniú ag an bhfaighteoir | Maidir le teachtaireacht dhíreach, taispeánta i dath rabhaidh — athsheoladh an teachtaireacht ach níor tháinig admháil ar ais go fóill |
| Ag bealaí trí shlabhra SF++… | Á bhealaigh/maolaithe ag slabhra Stóráil & Seol Plus Plus |
| Deimhnithe ar shlabhra SF++ | Deimhnithe go seachadta tríd an slabhra SF++ |
| Earráid | Theip ar an seachadadh — tapáil an stádas le haghaidh na cúise ar leith (féach [Earráidí Seachadta](#earráidí-seachadta)) |

Tapáil an stádas faoi aon teachtaireacht a sheol tú chun a mhionsonraí seachadta a oscailt. Le haghaidh teachtaireachta a theip, nó teachtaireachta dhíreacha a mharcáiltear **Athsheoladh, gan deimhniú ag an bhfaighteoir**, roghnaigh **Athsheol** chun í a sheoladh arís. Coinníonn an teachtaireacht a háit sa chomhrá, agus tosaíonn a stádas arís. Ní thairgtear **Athsheol** le haghaidh **Mistéal cainéil/eochrach** nó **Tá an teachtaireacht ró-mhór le seoladh**, nach féidir le dara iarracht iad a dheisiú, nó i gcomhrá cartlainne.

Ainmníonn an dialóg céanna an nód athsheolta: le haghaidh teachtaireachta cainéil an nód a athsheol í, agus le haghaidh teachtaireachta díreacha an nód a athsheol an admháil ar ais, mar shampla **Admháil athsheolta ag Ridge (0x5A)**. Ní iompraíonn paicéad ach an bhait dheireanach de ID nóid an athsheoltóra, mar sin is é an t-ainm an meaitseáil is fearr ón aip i measc na nód a aithníonn sí, agus féadfaidh sé a bheith mícheart. Ní thaispeántar líne nuair nach ndearnadh athsheoltóir a thaifeadadh, nuair a tháinig an admháil díreach ón bhfaighteoir, nó nuair a fuair do nód é thar MQTT. Ainmníonn admháil a trasnaigh droichead MQTT agus ansin a shroich do nód thar LoRa a athsheoltóir LoRa deireanach, má tá firmware 2.7.5 nó níos nuaí ar do nód.

### Earráidí Seachadta

Nuair a theipeann ar theachtaireacht a sheachadadh, taispeánann an t-innéacs earráide cad a tharla:

| Earráid | Brí | Cad is féidir a dhéanamh |
|-------|---------|------------|
| Gan bhealach | Níl conair ann chuig an nód ceann scríbe | B'fhéidir go bhfuil an faighteoir as líne nó as raon an mesh. Bain triail níos déanaí nó bog níos gaire. |
| Gan comhéadan raidió | Níl comhéadan ar fáil chun seoladh | Seiceáil go bhfuil do nód nasctha agus ar fáil. |
| Theip ar sheachadadh chuig an mesh | Athbhainistí ídithe. Clúdaíonn an lipéad céanna trí chúis bhunúsacha — athsheoltóir ag diúltú (NAK), sos simplí, agus athchraoltaí ídithe. Coinníonn teachtaireacht a d'admhaigh athsheoltóir cheana féin **Seachadta chuig an mesh** nó **Athsheoladh, gan deimhniú ag an bhfaighteoir** nuair a rithfidh a hathchraoltaí amach | Bog níos gaire, feabhsaigh an comhartha, nó fan go n-athraíonn na coinníollacha. Tapáil an earráid le haghaidh na cúise ar leith. |
| Ráta teoranta | Tá an mesh ag múchadh tú mar tá tú ag seoladh ró-thapa | Fan sula seolann tú arís. |
| Gan údarás | Dhiúltaigh an ceann scríbe an iarratas | Seiceáil go bhfuil an cainéal agus na heochracha cearta agat don nód sin. |
| Teastaíonn d'eochair ón bhfaighteoir | Níorbh fhéidir criptiú na teachtaireachta díreacha a chríochnú mar níl eochair phoiblí agat fós ag an nód eile | Malartaigh faisnéis nóid — taistealaíonn an eochair leis. Coitianta ar DM dó a chéad uair le teagmháil nua. |
| Eochair an fhaighteora ar iarraidh | Níl eochair phoiblí an fhaighteora agat | Fan go dtagann faisnéis a nóid, nó iarr orthu é a chraoladh. |
| Níorbh fhéidir teachtaireacht criptithe a sheoladh | Theip ar an gcriptiú don teachtaireacht dhíreach seo | Seiceáil go bhfuil eochracha curtha ar mhalairt ag an mbeirt nód agus go bhfuil firmware comhoiriúnach acu. |
| Seisiún riaracháin caite | Chuaigh seisiún riaracháin iargúlta in éag | Oscail socruithe an nóid iargúlta arís chun seisiún nua a thosú. |
| Eochair riaracháin gan údarás | Ní ghlacann an nód sprice le d'eochair riaracháin | Seiceáil go meaitseálann an eochair riaracháin ar an mbeirt nód. |
| Mistéal cainéil/eochrach | Ní mheaitseálann cainéal/eochair an chinn scríbe | Seiceáil go roinneann an bheirt nód an cainéal céanna agus an PSK céanna. |
| Tá an teachtaireacht ró-mhór le seoladh | Sáraíonn an teachtaireacht an t-uasmhéid lódála | Gearr an teachtaireacht agus bain triail eile as. |
| Gan freagra ón aip | Níor fhreagair an aip nó an breiseán an t-iarratas | Bain triail eile as nó seiceáil stádas an aip ceann scríbe nó an mhodúil. |
| Teorainn chiorcal dualgais | Tá an teorainn aeraim réigiúnach sroichte | Fan go n-athshocraítear fuinneog an chiorcail dualgais. |
| Iarratas neamhbhailí | Iarratas míchruthach nó neamhbhailí | Bain triail arís tar éis na haipe a nuashonrú nó a atosú má leanann sé ar aghaidh. |

> 💡 **Leid:** Réitíonn formhór na n-earráidí seachadta iad féin. Má tá nód ar fáil ó am go chéile, bainfidh an mesh triail arís. Le haghaidh earráidí leanúnacha **Gan bhealach**, seiceáil go bhfuil nóid Ródaire idirmheánacha ar líne.

## Gnéithe Teachtaireachta

### Comhrá Tapa

Teachtaireachtaí réamhchumraithe le cumarsáid thapa, úsáideach nuair nach praiticiúil clóscríobh (lámhainní, scáileán beag, práinneach):

- Tá an líne comhrá tapa i bhfolach go dtí go gcasann tú air. Oscail comhrá, tapáil an roghchlár forbhreathnaithe sa bharra uachtair, ansin tapáil **Taispeáin roghchlár comhrá tapa**. Cuireann **Folaigh roghchlár comhrá tapa** an líne i bhfolach arís.
- Tá iontráil ionsuite amháin ar an líne, an cloigín foláirimh 🔔. Cuireann sé teachtaireacht foláirimh leis ina bhfuil carachtar cloigín, ar a bhfuil cliaint a thacaíonn leis mar fholáireamh. Is tusa a chruthaigh gach cnaipe eile ar an líne.
- Cuir leis, cuir in eagar, athordaigh agus scrios do chuid iontrálacha féin ón roghchlár forbhreathnaithe céanna — tapáil **Roghanna comhrá tapa**.

![Rogha comhrá tapa](../../assets/screenshots/messages_quick_chat.png)

Tá **Ainm** ag gach iontráil comhrá tapa — lipéad an chnaipe, uasmhéid cúig carachtar, scríofa go huachtarach i gcónaí, agus líonta isteach duit ón téacs teachtaireachta — agus an **Teachtaireacht** a iompraíonn sé. Socraíonn lasc cad a dhéanann tapáil ar an gcnaipe. Tosaíonn iontráil nua ar **Seol láithreach**, mar sin seolann tapáil an teachtaireacht díreach; múch an lasc agus athraíonn an lipéad go **Cuir leis an teachtaireacht**, rud a chuireann an téacs sa réimse ionchuir duit le cur in eagar roimhe sin.

![Dialóg comhrá tapa nua le hainm, teachtaireacht agus lasc seoladh láithreach](../../assets/screenshots/messages_edit_quick_chat.png)

### Teachtaireachtaí a Chuardach

Clúdaíonn cuardach stair iomlán aon chomhrá, ón scáileán comhrá:

1. Oscail comhrá (cainéal nó teachtaireacht dhíreach).
2. Tapáil an **deilbhín cuardaigh** sa bharra uachtair.
3. Clóscríobh sa réimse **Cuardaigh teachtaireachtaí…**. Ritheann an cuardach agus tú ag clóscríobh, thar gach teachtaireacht stóráilte sa chomhrá sin.
4. Úsáid an comhaireoir torthaí **N / M** agus na saigheada **roimhe / ar aghaidh** chun léim idir na meaitseálacha, a aibhsítear sa chomhrá.

![Barra cuardaigh teachtaireachta le comhaireoir torthaí agus saigheada roimhe/ar aghaidh](../../assets/screenshots/messages_search_bar.png)

Fanann an cuardach laistigh den chomhrá a d'oscail tú é as, agus ní shroicheann sé cainéil nó teagmhálacha eile. Meaitseálann sé na teachtaireachtaí atá stóráilte ar do fhón, mar sin oibríonn sé as líne.

### Scagaire teachtaireachta

Sroicheann roghchlár forbhreathnaithe an chomhrá an scagaire teachtaireachta freisin, a cheileann teachtaireachtaí ina bhfuil focail a liostálann tú. Osclaíonn **Scagaire Teachtaireachta** a shocruithe, léiríonn **Taispeáin N scagtha** cad a cheil sé sa chomhrá seo, agus cuireann **Díchumasaigh an scagaire anseo** as é don chomhrá seo amháin. Féach [Socruithe — Modúil & Riarachán](settings-module-admin) don liosta focal.

### Burbailí Teachtaireachta

Taispeántar teachtaireachtaí mar bhurbailí comhrá — teachtaireachtaí seolta ar dheis, teachtaireachtaí faighte ar clé. Taispeánann gach burbail an seoltóir, an t-am agus stádas an seachadta. Taispeántar réamhamharc luaite den teachtaireacht bhunaidh os cionn an fhreagra ar theachtaireachtaí a bhfuil freagraí acu.

### Formáidiú Téacs

Tacaíonn teachtaireachtaí le **Markdown** ionlíneach éadrom. Léiríonn teachtaireachtaí a fhaightear an stíl leis na carachtair chomhréire bainte:

| Cineál | Comhréir | Taispeántar mar |
|------|--------|------------|
| Trom | `**trom**` | **trom** |
| Iodálach | `*iodálach*` | *iodálach* |
| Líne tríd | `~~líne tríd~~` | ~~líne tríd~~ |
| Cód ionlíneach | `` `cód` `` | `cód` monospace |
| Nasc | `[lipéad](https://example.com)` | **lipéad** is féidir a thapáil |

Agus tú ag cumadh, díriú ar an réimse teachtaireachta agus clóscríobh trí charachtar ar a laghad chun **barra uirlisí formáidithe** a nochtadh faoin ionchur. Roghnaigh téacs agus tapáil stíl chun é a fháthadh (tapáil arís chun é a bhaint); gan roghnú, cuireann stíl péire folamh isteach leis an gcúrsóir idir na marcóirí. Osclaíonn an cnaipe nasc dialóg chun URL a iontráil. Agus tú ag clóscríobh, taispeánann an réimse an téacs stílithe, ach fós tá carachtair Markdown sa teachtaireacht a sheolann tú.

Iompraítear formáidiú mar charachtair litriúla ar an mesh, na bearta céanna a sheolann cliant Apple. Taispeánann cliantaí nach dtacaíonn le Markdown (aipeanna níos sine, cliantaí simplí firmware) na carachtair `**`/`~~` amha. Nascfar URLanna, seoltaí ríomhphoist agus uimhreacha fóin go huathoibríoch, cibé an n-úsáideann tú Markdown nó nach n-úsáideann.

### Luanna

Clóscríobh `@` agus tú ag cumadh chun nód a lua — tairgeann roghnóir teagmhálacha meaitseálacha agus tú ag clóscríobh. I dteachtaireacht a fhaightear, léirítear luaigh mar shliseanna aibhsithe ina dtaispeántar ainm an nóid; tapáil é chun léim go díreach go leathanach mionsonraí an nóid sin.

### Imoibrithe

Imoibrigh le teachtaireachtaí le emoji:
- **Tapáil agus coinnigh** teachtaireacht — nó cliceáil faoi dhó uirthi — chun barra imoibrithe tapa a ardú os cionn na burbailí. Ní sheolann an barra oscailte aon rud.
- Léann an barra, ón gclé: **Tuilleadh gníomhartha teachtaireachta** (na trí ponc), **Tuilleadh imoibrithe** (cuir leis), ansin an emoji is mó a úsáidtear agat, an ceann is mó díreach in aice leis an gcnaipe cur leis.
- Tapáil emoji sa bharra chun é a sheoladh; tapáil **Tuilleadh imoibrithe** chun an roghnóir iomlán a oscailt, nó áit ar bith lasmuigh den bharra chun é a dhíbhe gan seoladh. Is paicéad mesh fíor é imoibriú, mar sin ní théann sé amach ach nuair a roghnaíonn tú emoji.
- Léirítear imoibrithe faoin mburbail teachtaireachta
- Is féidir le roinnt úsáideoirí imoibriú ar an teachtaireacht chéanna
- Imoibrigh ar do theachtaireachtaí féin nó ar theachtaireachtaí daoine eile
- Teagmhaigh agus coinnigh bathais imoibrithe chun an barra céanna a oscailt
- Tapáil bathais imoibrithe chun a fheiceáil cé a d'imoibrigh. Ainmníonn imoibriú a fuarthas an nód a athsheol é, agus ainmníonn mionsonraí seachadta d'imoibrithe féin an athsheoltóir ar an gcaoi chéanna is a dhéanann teachtaireacht sheolta

![Baitheanna imoibrithe emoji ar taispeáint faoi theachtaireacht](../../assets/screenshots/messages_reaction.png)

Úsáideann imoibrithe níos lú leithead banda mesh ná teachtaireachtaí téacs iomlána.

### Freagairt

**Sleamhnaigh teachtaireacht ar dheis** chun freagra a thabhairt air — osclaíonn an cumadóir leis an teachtaireacht sin luaite.
Déanann sleamhnú thar an tairseach freagartha an gníomh a armáil; ritheann siar gan rud a sheoladh má scaoileann tú roimhe sin.
Tá Freagair sa bhileog gníomhartha freisin, a shroicheann tú trí thadhall agus coinneáil agus ansin tapáil **Tuilleadh gníomhartha teachtaireachta**.

### Scoilteoirí Lae

Grúpáiltear teachtaireachtaí de réir lae. Léann an scoilteoir os cionn an chéad teachtaireachta de gach lá **Inniu** nó **Inné** do dhá lá is déanaí, agus an dáta féin do cheann níos sine.

### Téigh go dtí an is déanaí

Tarraingíonn scrollú siar tríd an gcomhrá rialú téigh go dtí an is déanaí. Nuair a shroicheann teachtaireachtaí agus tú scrollaithe suas, ainmníonn sé an seoltóir is déanaí agus cuireann sé áireamh na dteachtaireachtaí neamhléite eile leis. Is teachtaireachtaí é an áireamh sin, ní daoine: cúig theachtaireacht neamhléite ó dhuine amháin léitear é mar a n-ainm **+4**.

### Gníomhartha Teachtaireachta

Tadhall agus coinnigh nó cliceáil faoi dhó ar theachtaireacht chun an barr imoibrithe tapa a oscailt, ansin tapáil **Tuilleadh gníomhartha teachtaireachta** (an deilbhín forbhreathnaithe ar an mbarra sin) chun an bhileog gníomhartha a oscailt. Ritheann an líne emoji trasna barr na bileoige — sin an áit a bhfuil imoibrithe. Faoi sin, taispeántar **Sínithe · fíoraithe** ar theachtaireacht a sheiceáil do nód a sínithe i gcoinne eochair an tseoltóra, agus taispeántar **Cruthúnas seachadta**, **Theip ar chruthúnas seachadta**, nó **Cruthúnas seachadta gan seiceáil** nuair a bhí cruthúnas seachadta san admháil do do theachtaireacht. Leanann stampa ama na teachtaireachta agus stádas an seachadta, agus le haghaidh teachtaireachta a fhaightear, an nód a sheol chugat é, mar shampla **Athsheolta ag Ridge (0x5A)**. Ní thaispeántar athsheoltóir le haghaidh teachtaireachta a cloisteadh go díreach ón seoltóir nó a fuair do nód thar MQTT. Taispeánann teachtaireacht a trasnaigh droichead MQTT agus ansin a shroich do nód thar LoRa a athsheoltóir LoRa deireanach, má tá firmware 2.7.5 nó níos nuaí ar do nód. Ansin tá na gníomhartha seo ann:

- **Freagair** — luaigh an teachtaireacht i do fhreagra
- **Cóipeáil** — cóipeáil téacs na teachtaireachta chuig an ngearrthaisce
- **Aistrigh** — aistrigh teachtaireacht a fhaightear go teanga do ghléis, agus scaoil idir an téacs bunaidh agus an téacs aistrithe (tógáil Google Play amháin; úsáideann aistriúchán ar an ngléas). Iarrann an chéad aistriúchán go teanga iarratas ar mhúnla teanga aon-uaire agus insíonn sé a mhéid duit, ansin aistríonn sé uair amháin nuair a chríochnaíonn an íoslódáil. Mura n-éiríonn leis an íoslódáil, nó má tá an teachtaireacht ina do theanga cheana féin, deir an aip sin in ionad aistriú
- **Roghnaigh** — tosaigh il-roghnú, ionas gur féidir leat gníomh a dhéanamh ar roinnt teachtaireachtaí ag an am céanna
- **Balbhaigh teachtaireachtaí ón ngléas seo ar an gcainéal seo** — (cainéil amháin, ní ar do theachtaireachtaí féin) roghnaigh fad mute ón liosta. Coinnítear teachtaireachtaí sábháilte agus infheicthe fós; tá fógraí agus fuaim as amháin, agus ar an gcainéal sin amháin. Léiríonn deilbhín cainéil bheag ar thaobh ainm an ghléis bhalbhaithe, agus athraíonn iontráil an roghchláir chéanna go **Díbhalbhaigh an gléas seo ar an gcainéal seo**. Maireann an mute atosú na haipe
- **Scrios** — bain an teachtaireacht ón bhfón seo. Oibríonn sé ar aon teachtaireacht sa chomhrá, do chuidse nó nach ea, agus ní bhaineann sé ó nód nó fón duine ar bith eile

### Tosaíocht Teachtaireachta

Seolann an aip gach teachtaireacht a chumann tú ag an tosaíocht chéanna, an réamhshocrú — níl aon chéim éigeandála nó foláirimh le roghnú, agus ní ardaíonn aon rud san aip teachtaireacht dhíreach os cionn craolta cainéil. Tarlaíonn aon tosaíochtú eatarthu i bhfirmware, ní anseo. (Marcálann an aip roinnt dá trácht inmheánach féin, mar phacáistí riaracháin agus traceroute, mar iontaofa nó cúlra, ach ní rud é sin a rialaíonn tú ón gcumadóir teachtaireachta.)

### Teorainneacha Teachtaireachta

- **Uasfhad:** 200 beart (thart ar 200 carachtar le haghaidh téacs ASCII)
- Baineann an teorainn 200 beart leis an gcumadóir san aip — is é 233 beart an teorainn lódála mesh féin, mar sin féadfaidh teachtaireachtaí ó sheoltóirí eile (m.sh. Feidhmeanna na Aipe) teacht beagán níos faide
- **Teorainn rátaí:** Cuireann an mesh cothromas aeraim i bhfeidhm; féadfaidh méid trom teachtaireachtaí a bheith curtha faoi theorainn
- **Seachadadh:** Déantar teachtaireachtaí a athbhainistiú go huathoibríoch mura bhfaightear admháil

## Cleachtais Mhaithe

- Úsáid cainéil le haghaidh comhordú grúpa
- Úsáid teachtaireachtaí díreacha le haghaidh cumarsáide phríobháidí idir daoine
- Coinnigh teachtaireachtaí gearr — tá leithead banda an mesh teoranta
- Cumraigh criptiú le haghaidh cumarsáide íogaire

## Ábhair Ghaolmhara

- [Nóid](nodes) — tapáil nód chun teachtaireacht dhíreach a thosú
- [Socruithe — Gléas & Úsáideoir](settings-radio-user) — criptiú agus réamhshocruithe cainéil a chumrú
- [MQTT](mqtt) — teachtaireachtaí cainéil a nascadh leis an idirlíon
- [Cumraíocht cainéil](https://meshtastic.org/docs/configuration/radio/channels) — socruithe mionsonraithe cainéil ar meshtastic.org
