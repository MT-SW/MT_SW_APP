---
title: Nóid
parent: Treoir Úsáideora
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

# Nóid

Liostaíonn an scáileán Nóid gach nód atá infheicthe ar do mhogall.

## Liosta na nód

Taispeánann liosta na nód gach nód a chuala do nód, ina measc:
- **Ainm an nóid** — an t-ainm fada atá ag an nód, nó an t-ainm taispeána a thug tú dó (féach [Ainmneacha taispeána](#ainmneacha-taispeána))
- **Gearrainm** — aitheantóir 4 charachtar
- **Cáilíocht comhartha** — SNR, RSSI agus focal cáilíochta, ach amháin do nóid a chuala do nód go díreach. I gcruth Iomlán taispeántar anseo líon na hop do nód a shroich trí athsheachadán; ní thaispeántar aon cheann do nód nach gcuala ach tríd an MQTT
- **Chuala go deireanach** — an t-am ó chumarsáid dheireanach
- **Fad** — fad measta (má roinntear suímh)
- **Airde** — airde ó shuíomh deireanach an nóid, ach amháin nuair a bhíonn airde sa suíomh sin
- **Cadhnra** — leibhéal cadhnra an nóid chéin (má tá telemetry ar siúl)

### Cad a thaispeánann an liosta

Tá dhá dhlús ag an liosta, socraithe ag **Socruithe → Leagan Amach na nód**. Taispeánann **Iomlán** gach réimse a thuairiscigh nód agus cuireann sé i bhfolach na cinn nach bhfuil aige. Cuireann **Dlúth** níos mó nód ar an scáileán agus ligeann duit na réimsí a roghnú féin — **Cumhacht**, **Am Deireanach Cloiste**, **Am Deireanach Cloiste Coibhneasta**, **Fad agus Treo**, **Hops Amach**, **Comhartha (Díreach Amháin)**, **Cainéal** agus **Gléas & Ról**. Baineann an scoránaí **Meadracha Timpeallachta** leis an dá dhlús. Taispeánann réamhamharc os cionn na scoránaithe an tionchar sula bhfágann tú an scáileán.

### Sonraí breise faoi nód

Tá trí chuid ag an líne bhreise faoi gach nód, a chasann tú air in **Socruithe → Leagan amach na nód**:

- **Meadracha timpeallachta** — voltas agus srian ón braiteoir (ón bpacáiste timpeallachta nó cumhachta; ní athdhéantar an voltas in aice le céatadán na cadhnra) ag an mbarr, agus gach braiteoir aimsire faoi (teocht, taise, brú, gaoth, bháisteach, solas, UV agus eile). Glacann sé na línte a theastaíonn.
- **Staitisticí breise → Eitear** — le lipéid ghearra (gan iad nuair a bhíonn "Ní thaispeántar ach deilbhíní" ar siúl). Nód a bhfuil líon hop aige, taispeánann sé na sonraí mar dheilbhíní amháin, ó thaobh na láimhe deise de líne "Hops", gan líne bhreise: úsáid an chainéil agus am an aeir (do nóid eile seachas do nód féin, mar taispeánann do nód féin iad níos airde cheana) agus an t-urlár torainn (le ceartú LNA, má tá sé socraithe).
- **Staitisticí breise → Pacáistí** — líne ar leith ag an imeall deas: TX, RX, B (lochtach), D (dúblach) agus Aistr. (athsheachadta).
- **Staitisticí breise → Crua-earraí** — líne ar leith ag an imeall deas: CPU, cuimhne úsáidte (RAM), flash agus PSRAM, agus neart comhartha Wi-Fi an nóid.

Tá na trí rogha staitisticí ar siúl de réir réamhshocraithe. Ní thaispeántar ach na sonraí is nuaí ó phacáistí an nóid, gan stair ná tomhais bheo; mura raibh luach sa phacáiste is deireanaí, tógtar é ó cheann níos luaithe. Ní thaispeántar réimsí nach seolann nód.

Taispeáint: **Leathanaigh** (leathanach amháin ag an am; athraíonn na leathanaigh iad féin, agus má shwipeálann tú ar chlé nó ar dheis athraíonn tú iad de láimh agus stopann an t-athrú uathoibríoch ar feadh nóiméid) nó **Uile ag an am céanna**. Oibríonn an lasc **Ní thaispeántar ach deilbhíní (gan lipéid)** neamhspleách ar an leagan amach agus baintear freisin lipéid na n-hop agus an chainéil as cárta an nóid (sa leagan amach iomlán); míníonn an cnaipe (i) in aice leis na deilbhíní. Léiríonn an réamhamharc sna socruithe gach lasc ag an am céanna.

### Táscairí Stádas an Nóid

| Táscaire | Brí |
|-------|---------|
| Am deireanach cloiste glas | Nód cloiste laistigh de 2 uair an chloig seo caite |
| Am deireanach cloiste simplí | Nód nach cloiseadh le breis agus 2 uair an chloig |
| Am deireanach cloiste oráiste le deilbhín comhartha trasnaithe | Níor cloiseadh ó athraigh socruithe LoRa do nóid, mar sin ní féidir teacht air ón áit seo |
| Ainm trasnaithe | Nód a rinne tú neamhaird de |
| ⭐ Ceanán | Nód a mharcáil tú mar cheanán. |

Níl céim ar leith "as láthair", ach tá an staid oráiste nach féidir teacht uirthi níos tábhachtaí ná an staid ghlas: is féidir nód a bheith ar líne agus fós gan a bheith inrochtana ar do shocruithe reatha. Ní thaispeántar nóid nach n-aithnítear ach tríd an MQTT mar nach féidir teacht orthu riamh. Teastaíonn firmware 2.8.1 nó níos nuaí ón stát oráiste ar do nód, an chéad leagan a thuairiscíonn na nóid a chuala sé ar a shocruithe LoRa reatha.

### Dathanna na cadhnraí ar an liosta

Tá dath ar leibhéal na cadhnra ar liosta na nód, ionas go bhfeiceann tú stádas an chumhachta ar an mbealach is tapúla. Is iad na dathanna céanna iad a bhfuil san aip ar fad:

| Dath | Leibhéal cadhnra | Brí |
|-------|---------------|---------|
| Ór | 50% agus os a cionn (agus cumhacht sheachtrach) | Maith |
| Dearg | 20% go 49% | Measartha: am smaoineamh ar luchtú |
| Corcra | faoi 20% | Íseal: is féidir go n-imeoidh an nód den líonra go luath |

Taispeánann nód ar chumhacht sheachtrach (adapter, painéal gréine) mar lán-luchtaithe.

### Sláinte an Líonra agus na dathanna

Taispeánann scáileán **Sláinte an Líonra** conas atá na nóid go léir ag an am céanna. Ag an mbarr tá fáinne a léiríonn an cion de na nóid atá i staid mhaith, líon na nód sa staid gach ceann, agus cé mhéad atá ar líne. Tá deilbhín ag gach cluaisín (Cumhacht, Comhartha, Eitear, Timpeallacht, Acmhainní, Trácht, Comharsana) sa dath ar an nód is measa ar an gcluaisín sin.

| Dath | Brí |
|-------|---------|
| Ór | Maith |
| Dearg | Measartha |
| Corcra | Lag |
| Bán (dubh ar théama éadrom) | An-lag |
| Liath | Gan sonraí chun breithiúnas a thabhairt |

Teorainneacha ar gach cluaisín:

- **Cumhacht**: maith: 50% nó níos mó, nó cumhacht sheachtrach; measartha: 20-49%; lag: 5-19%; an-lag: faoi 5%.
- **Comhartha**: leanann dath nód a leibhéal torainn (noise floor), tar éis ceartú LNA mura bhfuil sé socraithe: maith faoi -100 dBm; measartha ó -100 go -90 dBm; lag ó -90 go -80 dBm; an-lag ó -80 dBm suas. Is é an leibhéal torainn céanna an uimhir mhór ar an liosta. Déantar SNR (sna gráifeanna, sa achoimre agus sa tuarascáil) a mheas mar ar an liosta nód, de réir réamhshocraithe agus socruithe an raidió, féach [Conas a oibríonn Méadar Comhartha MT_SW](signal-meter).
- **Eitear** (úsáid an chainéil): maith: faoi 15%; measartha: 15-25%; lag: 25-40%; an-lag: 40% nó níos mó.
- **Comharsana**: maith: 3 nó níos mó; measartha: 2; lag: 1; an-lag: 0.
- **Timpeallacht, Acmhainní, Trácht**: gan breith dathúil; taispeánann an cárta cé mhéad nód a thuairiscíonn sonraí.

Ní choimeádann an cnaipe **Fadhbanna amháin** ach na nóid a measadh lag nó an-lag. Cuireann an cnaipe (i) sa bharra uachtair na dathanna agus na teorainneacha sin i gcuimhne duit don chluaisín roghnaithe.

Tapáil nód chun a mhionsonraí a oscailt. Ansin is féidir leat na sonraí céanna a fheiceáil ar cheithre bhealach: **Líne** (le criosanna datha), **Méadar**, **Barraí** agus **Teas-léarscáil**, agus do chumhacht, SNR agus úsáid an chainéil freisin stiall **Am i ngach staid**. Osclaíonn deilbhín **Achoimre** sa bharra uachtair achoimre foriomlán ar an líonra le cairteacha; is féidir leat é a roinnt nó a shábháil mar PDF, leathanach HTML, Markdown, téacs nó CSV.

### Ról na nód

Is féidir nóid a chumrú le róil éagsúla a théann i bhfeidhm ar a n-iompar sa líonra:

| Ról | Cur síos |
|------|-------------|
| Cliant | Nód caighdeánach don úsáideoir deiridh |
| Bonn Cliant | Cuireann trácht ó nóid ceanáin i dtosaíocht Ródaire Déanach; gach trácht eile mar Chliant |
| Cliant Balbh | Glacann sé ach ní athsheolann |
| Cliant Folaithe | Cosúil le Cliant Balbh, agus folaíonn sé ón liosta nód |
| Ródaire | Tosaíonn sé ar theachtaireachtaí a sheachadadh; fanann sé ina dhúiseacht chun athsheachadadh |
| Ródaire Déanach | Nód bonneagair a athsheolann uair amháin, ach ar deireadh tar éis gach mód eile (cuireann sé clúdach breise ar fáil) |
| ~~Cliant Ródaire~~ | ⚠️ **Díchosúil** (bainte i firmware 2.3.15) — ní féidir é a roghnú a thuilleadh; úsáid Ródaire nó Cliant ina áit |
| ~~Athsheolta~~ | ⚠️ **Díchosúil** (bainte i firmware 2.7.11) — ní féidir é a roghnú a thuilleadh; úsáid Ródaire ina áit |
| Rianaire | Optamaithe le haghaidh suíomh a thuairisciú ag eatraimh rialta |
| Braiteoir | Optamaithe le haghaidh telemetry timpeallachta a thuairisciú |
| TAK | Oibríonn sé le córais TAK (seolann/faigheann CoT) |
| Rianaire TAK | Suíomh TAK amháin a thuairisciú |
| Caillte agus Aimsithe | Seolann sé a shuíomh chuig an gcainéal réamhshocraithe mar theachtaireacht téacs ag eatraimh rialta, chun nód caillte a aimsiú |

### Ról a roghnú

Is gnách go gcoinníonn most úsáideoirí an ról réamhshocraithe **Cliant**. Smaoinigh ar ról eile nuair a:

- **Ródaire** — Tá nód agat in áit sheasta ard le cumhacht iontaofa (ar an díon, ar an gcnoc). Fanann ródairí ina ndúiseacht ar feadh an ama chun teachtaireachtaí a athsheachadadh do dhaoine eile, agus tá siad riachtanach chun clúdach an mhogaill a leathnú. Ná húsáid Ródaire ar nóid láimhe a bhfuil cadhnra acu.
- **Ródaire Déanach** — Nód bonneagair a athsheolann pacáistí uair amháin i gcónaí, ach ar deireadh tar éis go mbeidh a seal ag gach mód eile réasúnta. Cuireann sé clúdach breise ar fáil do bhuaicphointí áitiúla gan dul in iomaíocht leis na príomhródairí.
- **Bonn Cliant** — Tugann sé trácht ó nóid ceanáin nó chucu i dtosaíocht Ródaire Déanach (chun a chinntiú go bhfaigheann na teachtaireachtaí sin clúdach athsheachadta breise) agus déileálann sé leis an gcuid eile mar Chliant normálta.
- **Cliant Balbh** — Ba mhaith leat trácht an mhogaill a fháil ach gan cabhrú le hathsheachadadh. Úsáideach do nóid faireacháin amháin nó chun dlúthdháileadh a laghdú i gceantair dhlúth.
- **Rianaire** — Nód gan duine ag freastal air a bhfuil a phríomhchuspóir suíomh GPS a chraoladh (m.sh. feithicil, peata, sócmhainn). Codlaíonn sé idir craoltaí chun an cadhnra a spáráil.
- **Braiteoir** — Nód gan duine ag freastal air a thuairiscíonn telemetry timpeallachta (teocht, taise, cáilíocht aeir). Próifíl cumhachta cosúil le Rianaire.
- **TAK / Rianaire TAK** — Níl gá leo ach má oibríonn tú le córais ATAK/WinTAK. Féach [Comhtháthú TAK](tak) le haghaidh sonraí.

> 💡 **Leid:** Oibríonn an mogall is fearr nuair is **Cliant** nó **Ródaire** an chuid is mó de na nóid. Ró-mhéad nód Cliant Balbh laghdaíonn sé seasmhacht an mhogaill; ró-mhéad ródairí i gceantar dlúth is féidir go gcruthódh sé dlúthdháileadh. Riail mhaith: ródaire amháin do gach 5–10 cliant sa cheantar.

### Táscairí slándála

Tá deilbhín slándála amháin ag gach nód in aice lena ainm ar liosta na nód. Tapáil é chun a fháil amach cad atá i gceist leis, agus roghnaigh **Taispeáin Brí Uile** sa bhosca sin le haghaidh na míniúchán iomlán. Taispeánann an scáileán mionsonraí an stát céanna i bhfocail, mar líne **Slándáil** a osclaíonn an bosca céanna.

| Deilbhín | Brí | Taispeántar do |
|------|---------|-----------|
| Duine le seic sciath (glas) | **Teagmhálaí fíoraithe** — d'fhíoraigh tú eochair an nóid seo go pearsanta trí chódanna QR teagmhála a mhalartú, mar sin tá a aitheantas deimhnithe. An muinín is láidre a thaispeánann an liosta. Tá sé ag do nód nasctha féin freisin | Aon leagan firmware |
| Deilbhín nód le seic sciath (glas) | **Nód sínithe** — sínfidh an nód seo a chraolta lena eochair aitheantais, mar sin tá a aitheantas comhsheasmhach thar am, ach níor fhíoraigh tú go pearsanta é. Ar firmware 2.8 tagann an deilbhín ón leagan amháin, sula gcloistear craoladh sínithe ar bith | Firmware 2.8 nó níos nuaí, agus aon nód a bhfuil craoladh sínithe fíoraithe ag do nód aige |
| 🔒 Glas dúnta (glas) | **Criptiú eochair phoiblí**: tá eochair phoiblí ar comhad agus tá sí ag teacht leis, mar sin tá teachtaireachtaí díreacha chuig an nód seo criptithe, mura bhfuil do nód féin ceadúnaithe | Firmware roimh 2.8, nó gan leagan tuairiscithe |
| 🔓 Glas oscailte (buí) | **Gan eochair phoiblí**: níor fhaigheadh eochair phoiblí don nód seo, mar sin ní féidir teachtaireacht dhíreach a chur chuige mura bhfuil do nód féin ceadúnaithe. Úsáid **Iarr Faisnéis Úsáideora** ar leathanach mionsonraí an nóid chun ceann a iarraidh | Firmware roimh 2.8, nó gan leagan tuairiscithe |
| Eochair trasnaithe (dearg) | **Mí-mheaitseáil eochrach phoiblí** — tháinig eochair dhifriúil don nód seo tar éis go raibh ceann stóráilte. Fiosraigh sula gcreideann tú é | Aon leagan firmware |

Sínítear gach craoladh ó gach nód ar firmware 2.8 nó níos nuaí, mar sin ar an firmware sin is é an staid shínithe an bunlíne agus ní thaispeántar na glais.

Úsáideann teachtaireachtaí díreacha criptiú eochair phoiblí, mar sin teastaíonn ó do nód eochair phoiblí an nóid eile sula bhféadfaidh sé ceann a sheoladh. Diúltaíonn sé don seoladh in ionad titim siar go criptiú an chainéil. Ní theastaíonn eochair ó nód ceadúnaithe (Ham): ní chriptíonn sé riamh, mar sin téann a theachtaireachtaí díreacha gan criptiú, agus ní ghlacann ach nód ceadúnaithe leo. Tagann eochracha laistigh d'fhaisnéis an nóid, agus sin an fáth go mbíonn glas oscailte ag imeacht de ghnáth nuair a chloistear an nód sin i gceart.

Ní chuireann mí-mheaitseáil an eochair atá agat cheana in ionad. Coimeádann an aip an chéad eochair a taifeadadh agus diúltaíonn don nua, mar a dhéanann an firmware, ionas nach féidir le faisnéis nód strae nó namhaid teachtaireachtaí criptithe chuig teagmhálaí a bhriseadh gan fhios duit. Taispeánann leathanach mionsonraí an nóid an dá eochair, **Eochair Phoiblí ar Comhad** agus **Eochair Phoiblí Nua**; brúigh agus coinnigh ceann acu chun é a chóipeáil.

Ar firmware 2.8 eascraítear uimhir an nóid ón eochair phoiblí, ach is furasta eochair a ghiniúint a tháirgeann uimhir roghnaithe, mar sin ní chruthaíonn uimhir a mheaitseálann aon rud. Nuair a tháirgeann an dá eochair uimhir an nóid, deir an rabhadh sin.

Déan comparáid idir an dá eochair leis an úinéir sula gcreideann tú ceann acu. Ach nuair a dheimhníonn an t-úinéir an eochair nua, mar shampla tar éis nód a athshocrú ar firmware níos sine ná 2.8, brúigh agus coinnigh an nód agus tú nasctha le do ghléas, roghnaigh **Bain**, agus lig don dá nód malartú eochracha arís. Má dhéanann tú é níos luaithe ná sin, ciallaíonn sé go gcreideann do nód pé eochair a chloiseann sé ar dtús, agus b'fhéidir nach eochair an úinéara í sin.

## Gníomhartha tapa

Ón liosta nód, is féidir leat:
- **Tapáil** nód chun a leathanach mionsonraí a fheiceáil
- **Brúigh agus coinnigh** le haghaidh gníomhartha tapa:
  - **Teachtaireacht**, chun teachtaireacht dhíreach a oscailt
  - **Socraigh ainm taispeána**, chun [ainm áitiúil](#ainmneacha-taispeána) a thabhairt don nód
  - **Cuir le ceanáin** nó **Bain as ceanáin**
  - **Balbhaigh fógraí** nó **Ná balbhaigh**, ní thaispeántar iad ach nuair a thuairisc do nód féin firmware 2.7.18 nó níos nuaí
  - **Conair Trace**, a léann **Trace Route in** *N* **s** agus a fhanann díchumasaithe ar feadh 10 soicind tar éis aon iarratas traceroute
  - **Oscail Compás**, do nód a bhfuil suíomh aige
  - **Oscail radharc an mhogaill**, do nód a bhfuil suíomh aige ar fhón a thacaíonn le [radharc AR an mhogaill](map-and-waypoints#radharc-mesh-ar)
  - **Déan neamhaird** nó **Bain ón liosta neamhairde**
  - **Bain**

Nuair a bhíonn nód faoi neamhaird, tá na gníomhartha ceanáin, teachtaireachta, conair trace agus bainte díchumasaithe.

Brúigh agus coinnigh **do nód féin** ina ionad, agus gheobhaidh tú roghchlár dá chuid féin, leis na gníomhartha seo amháin, gach ceann acu ach le feiceáil nuair a bhíonn an nód nasctha:

- **Nuashonraigh stádas** osclaíonn scáileán Socruithe an Úsáideora leis an gcúrsóir cheana sa réimse Teachtaireacht Stádais. Teastaíonn firmware 2.7.20 nó níos nuaí uaidh leis an modúl Teachtaireacht Stádais san áireamh. Féach [Socruithe — Gléas & Úsáideoir](settings-radio-user) don réimse féin.
- **Cuir an t-ainm in eagar** osclaíonn [Socruithe - Gléas & Úsáideoir](settings-radio-user), áit a n-athraíonn tú an t-ainm a chraolann do nód do chách.
- **Roinn Teagmháil** osclaíonn an [bosca teagmhála](#teagmháil-a-roinnt), ar firmware 2.6.8 nó níos nuaí.

## Teagmháil a roinnt

Ar scáileán mionsonraí nóid, tapáil **Roinn Teagmháil** chun nasc agus cód QR don nód sin a ghiniúint. Ón mbosca céanna, osclaíonn **Roinn an nasc** scáileán roinnte Android leis an gcód QR ceangailte mar íomhá, ionas gur féidir leis an duine a sheolann tú chuige é a scanadh ó scáileán eile (ar ríomhaire, sábhálann **Sábháil cód QR** an cód mar PNG ina ionad); sábhálann **Scríobh chuig clib NFC** é ar chlib NFC in-scríofa; cuireann **Cóipeáil** ar an ngearrthaisce é. Fad a bhíonn an bosca sin ar oscailt agus os do chomhair, cuireann an fón an nasc céanna ar fáil do aon léitheoir NFC, ionas gur féidir le duine teagmháil a fháil trí a fhón a bhrú in aghaidh do fhóin, gan aon chlib a bheith i gceist.

Má roinneann tú do theagmháil féin ar an mbealach seo, marcálann sé mar fhíoraithe go pearsanta, agus mar sin feiceann an duine a iompórtálann é an deilbhín **Teagmhálaí fíoraithe** in ionad an deilbhín shínithe. Nuair a athsheolann tú teagmháil duine eile, ní sheolann tú ach an méid a bhí cláraithe ag d'aip cheana faoi.

### Clib ainm a phriontáil

Ar fhón Android a bhfuil Bluetooth aige, priontálann **Priontáil lipéad** sa bhosca céanna an teagmháil mar chlib ainm ar phriontóir lipéad Niimbot D110 a bhfuil lipéid 12 mm gearrtha bháis air, nó ar Niimbot B1 a bhfuil lipéid gearrtha bháis 50 mm air. Tá cód QR an teagmhála, a gearrainm agus a hainm fada, agus a ID nóid ar an gclib. Ar D110, suíonn gearrainm atá ina emoji amháin ar dheis mar phionna, agus is é an t-ainm fada an líne mhór.

Taispeánann an leathanach priontála an lipéad mar a phriontálfar é. Roghnaigh **Fad an lipéid** chun oiriúnú don rolla: 30 mm nó 40 mm ar D110, áit a gcuireann lipéad 40 mm banda ceannlíne leis, agus 30 mm, 50 mm cruinn nó 80 mm ar B1. Priontálann B1 cárta le banda ceannlíne trasna na barr, na hainmneacha agus ID an nóid ar chlé agus cód QR ar dheis; is é an cárta 80 mm an chéanna, ach níos mó. Tá an banda ar bharr lipéid chruinn, an gearrainm os cionn an chóid QR, agus an t-ainm fada agus ID an nóid faoi. Leagann an leathanach amach an lipéad don D110 go dtí go ndéanfar B1 a nascadh, agus ón am sin i leith don phriontóir a úsáideadh go deireanach. Cas ar an bpriontóir, dún aip Niimbot má tá sí oscailte, agus tapáil an priontóir nuair a thaispeántar é faoi **Priontóir**, ansin tapáil **Priontáil**. Cuimhníonn an aip ar an bhfad agus ar an bpriontóir, agus nascann sí leis an bpriontóir sin arís an chéad uair eile a bheidh sé ar siúl agus an leathanach oscailte. Tá nasc Bluetooth ar leith ag an bpriontóir, mar sin fanann do nód nasctha.

Ciorraítear ainm fada a dhéanfadh an cód QR ró-dhlúth le scanadh, ach laistigh den chód amháin, ní ar an lipéad. Gearrtar ainm atá ró-fhada don lipéad le ellipsis (…). Nuair a stopann an priontóir, deir an leathanach cén fáth, mar shampla clúdach oscailte nó gan lipéid.

Chun teagmháil duine eile a chur leis, úsáid an cnaipe iompórtála ar liosta na nód agus roghnaigh **Scan Cód QR Teagmhála Roinnte**, **Scan Teagmháil Roinnte NFC**, nó **Ionchur URL Teagmhála Roinnte**. Iarrann an aip ort a dheimhniú le **Iompórtáil an teagmháil roinnte?**, agus tugann sí rabhadh duit má tá an teagmháil agat cheana.

## Ainmneacha taispeána

Is féidir leat ainm taispeána áitiúil a thabhairt do aon nód a chuireann in ionad a ainm fhada ar liosta na nód, ar mhionsonraí na nód, ar theachtaireachtaí, ar fhógraí, ar léarscáileanna agus ar an ngiuirléid rianaire nód. Socraigh é ó roghchlár brúite fada an nóid (**Socraigh ainm taispeána**) nó ón gcárta **Ainm taispeána** sna mionsonraí nóid. Má shábhálann tú ainm folamh, glantar é. Tá na hainmneacha teoranta do 36 beart UTF-8, an teorainn chéanna is atá ag an aip Apple.

Taispeánann an avatar i gcónaí gearrainm craolta an nóid. Nuair a bhíonn ainm taispeána socraithe, taispeánann mionsonraí an nóid ainm fada craolta an nóid i líne **Ainm Fada** faoin ainm, ionas go bhfanann an t-ainm fíor inléite.

Ní stóráiltear ainmneacha taispeána ach ar an ngléas seo. Ní sheoltar iad riamh thar an mogall ná ní thugtar iad d'aip eile, mar sin úsáideann cóid QR, roinnt teagmhálacha, oscailt suímh in aip léarscáileanna, agus easporthálacha na teachtaireachta, an bhunachair nód agus GPX ainm fíor an nóid. Cuimsíonn cúltacaí na haipe ainmneacha taispeána, mar a dhéanann siad le nótaí. Nuair a bhaintear nód, baintear a ainm taispeána freisin.

Is féidir ainm taispeána a bheith ag do nód féin freisin, ón gcárta **Ainm taispeána** aige. Déanann an mír **Cuir an t-ainm in eagar** i roghchlár brúite fada do nóid féin rud difriúil: athraíonn sí an t-ainm a chraolann do nód do chách.

## Scagadh agus sórtáil

### Cuardach téacs

Clóscríobh sa réimse **Scag** chun nóid a scagadh de réir ainm fhada, gearrainm, ID nóid (in hex nó deachúil) nó teachtaireacht stádais. Nuashonraítear an liosta mar a scríobhann tú, agus comhaireann an líne os cionn an réimse na nóid ar líne, a thaispeántar, agus an iomlán.

### Scagairí

Osclaíonn an cnaipe sórtála ag deireadh réimse an chuardaigh roghchlár le roghanna sórtála faoi **Sórtáil de réir** agus na scoránaithe seo faoi **Scag de réir**.

| Scagaire | Cur síos |
|--------|-------------|
| **Folaigh nóid as líne** | Ná taispeáin ach nóid a cloisteadh laistigh de 2 uair an chloig seo caite |
| **Ná taispeáin ach nóid dhíreacha** | Ná taispeáin ach nóid a chuala do nód díreach thar LoRa, gan athsheachadadh idir an dá cheann. Fágtar nóid a cloisteadh tríd an MQTT ar lár |
| **Cuir san áireamh anaithnid** | Taispeáin nóid nár sheol faisnéis úsáideora fós. **Ar siúl de réir réamhshocraithe**, ionas go bhfanann nód a cloisteadh sula dtagann a fhaisnéis dofheicthe; iompraíonn siad sin baidge a mharcálann mar neamhiomlán iad, agus ní féidir teachtaireacht dhíreach a chur chucu go dtí go dtagann eochair phoiblí lena faisnéis úsáideora, mura bhfuil do nód féin ceadúnaithe, agus ansin glacann nód ceadúnaithe amháin leis an teachtaireacht |
| **Eisiamh bonneagar** | Folaigh nóid ról bonneagair (Ródaire, Ródaire Déanach, Bonn Cliant, agus nóid Athsheolta dhíchosúla) agus aon nód nach féidir teachtaireacht a chur chuige, dá ról féin |
| **Eisiamh MQTT** | Folaigh nóid a chuala ach trí dhroichead idirlín MQTT |
| **Folaigh nóid nár cloisteadh** | Folaigh nóid nár chuala do nód féin ó athraigh a shocruithe LoRa. As láthair de réir réamhshocraithe, agus ní dhéanann sé aon rud mura reáchtálann do nód firmware 2.8.1 nó níos nuaí |
| **Sínithe amháin** | Taispeáin ach nóid a bhfuil craoltaí sínithe fíoraithe ag do nód uathu. Níos déine ná an deilbhín: taispeánann nód ar 2.8 mar shínithe ag a leagan firmware sula dtagann craoladh sínithe ar bith, agus níl teagmháil a fíoraíodh go pearsanta ar firmware níos sine sínithe in aon chor |
| **Criptithe amháin** | Taispeáin nóid a bhfuil eochair phoiblí ag teacht léi ar comhad, an eochair a theastaíonn ó theachtaireacht dhíreach criptithe. Eisítear nód a bhfuil mí-mheaitseáil eochrach aige |
| **Ná taispeáin ach nóid faoi neamhaird** | Cuir na nóid a ndearna tú neamhaird díobh in ionad an liosta. Folaítear gach nód eile agus an rud seo ar siúl, agus tagann meirge ag barr an liosta chun tú a thabhairt ar ais |

### Nóid nár cloisteadh ar do Shocruithe reatha

Nuair a athraíonn socruithe LoRa do nóid — réamhshocrú, réigiún nó sliotán minicíochta difriúil — fanann nóid a cloisteadh faoi na socruithe sean sa liosta, ach ní féidir teacht orthu a thuilleadh. Ar firmware 2.8.1 nó níos nuaí, marcálann an aip iad le hamanna oráiste deireanacha agus deilbhín comhartha trasnaithe, agus taispeánann sí meirge ag barr an liosta: **N nód nár cloisteadh ar do shocruithe LoRa reatha**. Ní chuimsíonn an líon do cheanáin, do nód féin, ná nóid a cloisteadh tríd an MQTT amháin.

Tairgeann an meirge dhá ghníomh:

- **Coinnigh** dúnann an meirge agus fágann gach nód mar atá. Cuimhníonn an aip ar an rogha do gach nód acu, mar sin ní thagann an meirge ar ais ach do nóid nár coinníodh. Déanfar nód coinnithe a chloiseann do nód arís a dhearmad, agus comhaireofar arís é tar éis athrú socraithe ina dhiaidh sin.
- **Bain** iarrann sé deimhniú ort, agus ansin scriosann sé gach nód a chomhairigh an meirge.

Is scriosadh mais é **Bain** agus níl aon chúlghairm ann, mar sin úsáid **Coinnigh** má tá tú ag súil le filleadh ar na socruithe sean. Filleann nóid bainte má chloiseann do nód arís iad.

Déanann an scagaire **Folaigh nóid nár cloisteadh** an folachán céanna gan rud ar bith a scriosadh.

### Roghanna sórtála

| Sórtáil | Cur síos |
|------|-------------|
| **Chuala go deireanach** | Nóid a cloisteadh le déanaí ar dtús |
| **A-Z** | Sórtáilte de réir ainm fhada an nóid |
| **Fad** | Nóid is gaire ar dtús (teastaíonn roinnt suímh) |
| **Hops amach** | Lárchéim athsheachadta is lú ar dtús |
| **Cainéal** | Grúpáilte de réir innéacs an chainéil |
| **trí MQTT** | Grúpáilte de réir MQTT vs. cloiste ag an nód |
| **trí Ceanán** (réamhshocrú) | Nóid is fearr leat ar dtús, agus an chuid eile ina dhiaidh |

## Nóid de réir hop

Tapáil deilbhín na teas-léarscála i mbarra aip liosta na nód chun **Nóid de réir Hop** a oscailt, cairt bharraí a thaispeánann cé mhéad nód atá ag gach fad hop (0 = díreach, 1 = athsheachadadh amháin uait, agus mar sin de). Scag an chairt go fuinneog chuala go deireanach — **Uile**, **1 Uair an Chloig**, **8 Uair an Chloig** nó **24U** — chun an uair dheireanach a chur i gcomparáid le tréimhse níos faide agus chun a mheas cé chomh gnóthach agus scaipthe is atá do mhogall áitiúil.

## Mionsonraí an nóid

Osclaíonn nód a thapáiltear an radharc mionsonraí le faisnéis iomlán. Féach [Meadracha Nóid](node-metrics) le haghaidh mionsonraí iomlána faoi mheadracha agus telemetry.

Déantar cáilíocht an chomhartha a mheas i gcoinne do réamhshocraithe modem. Is féidir leis an SNR céanna a bheith maith ar réamhshocrú raon fada agus lag ar cheann níos tapúla. Úsáideann dathanna SNR na conaire trace agus faisnéis na gcomharsan an réamhshocrú sin freisin. Tá dathanna neart féin ag téacs RSSI; ní théann sé i bhfeidhm ar an meastachán cáilíochta ach amháin nuair a bhíonn léamh urlár an torainn ar fáil freisin.

Luaigh an cárta Mionsonraí gearrainm an nóid, a ról, a theachtaireacht stádais, a aitheantóirí, an t-am deireanach cloiste, hops amach, uptime, SNR agus RSSI, an t-iompar ar cloiseadh ann é go deireanach, a stát **Slándáil**, agus a eochair phoiblí:

![Cuid mionsonraí an nóid](../../assets/screenshots/nodes_detail_section.png)

Taispeánann táscairí stádais inlíne príomhmheadracha ar an gcéad amharc:

| Táscaire | Scáileán |
|-----------|------------|
| Cáilíocht comhartha | ![Comhartha](../../assets/screenshots/nodes_signal_info.png) |
| Leibhéal cadhnra | ![Cadhnra](../../assets/screenshots/nodes_battery_info.png) |
| Líon hop | ![Hops](../../assets/screenshots/nodes_hops_info.png) |
| Chuala go deireanach | ![Chuala go deireanach](../../assets/screenshots/nodes_last_heard.png) |
| Fad | ![Fad](../../assets/screenshots/nodes_distance_info.png) |

### Stádas tacaíochta crua-earraí

Nuair a aithnítear crua-earraí nóid, luaitear an gléas sa radharc mionsonraí agus marcálann sé a stádas tacaíochta, a thógtar ó chlár gléas an tionscadail bhunaidh seachas ón aip:

| Marc | Brí |
| --- | --- |
| Rosette (glas) | **Tacaithe** — crua-earraí a dtacaíonn an tionscadal bunaidh leo go gníomhach |
| Eochairín (gorm spéire) | **Crua-earraí déantóra neamhspleácha** — tógtha agus tástáilte ag déantóir neamhspleách, agus taispeánta mar a chéim féin cibé an bhfuil an tionscadal tar éis é a ardú nó nach bhfuil |
| Neamhfhíoraithe (dearg) | **Tacaithe ag an bpobal** — crua-earraí nach dtacaíonn an tionscadal leo go gníomhach, lena n-áirítear clár ársa |

Tagann an lipéad i gcónaí leis an marc, mar sin ní chuirtear an stádas in iúl le dath amháin.

### Samhail 3D den ghléas

Nuair a bhíonn samhail 3D de chrua-earraí an nóid ag an mbrúlasadh gréasáin Meshtastic, iompraíonn pictiúr an ghléis ar an scáileán mionsonraí bindealán 3D. Tapáil é chun an tsamhail a oscailt ar an scáileán iomlán, áit a gcasann tarraingt í. Ar thógálacha Google Play, cuireann **Féach i do spás** an tsamhail ar dhromchla fíor ar mhéid fíor tríd an ARCore, agus ar Android 10 agus níos déanaí sábhálann cnaipe an dúnaire an radharc i Pictiúir/MT_SW. Taispeánann tógálacha FOSS agus deisce an tsamhail gan an radharc AR.

Is féidir an tsamhail a chasadh sa bhrabhsálaí agus ar iPhone agus iPad freisin, gan amharc AR ach an oiread.

Cuireann cnaipe na banana (**Banana le haghaidh scála**) banana ar mhéid fíor in aice leis an ngléas, sa lucht féachana samhlacha agus sa radharc AR. Tá an banana 185 mm (7.3 in) ar airde, mar sin léiríonn sé cé chomh mór is atá an gléas. Tá sé as láthair gach uair a osclaíonn tú an tsamhail.

### Naisc ghléis ("Ba mhaith liom ceann")

Nuair a aithnítear crua-earraí nóid, taispeánann an radharc mionsonraí cuid inbhailte **"Ba mhaith liom ceann"** ag nascadh le háiteanna ina gceannaíonn tú an gléas sin nó ar a dtuilleann tú tuilleadh eolais faoi: leathanach táirge an díoltóra, athróga táirge, agus liostaí margaidh réigiúnacha (mar AliExpress, Amazon, agus miondíoltóirí tacaithe), scagtha de réir do thíre. Oscailtear gach nasc tríd an tseirbhís athsheolta `msh.to`. Ní thaispeánann gléasanna gan naisc chomhoiriúnacha an chuid.

Tá eolaire iomlán inbhrabhsáilte de gach nasc ar fáil freisin ag **Socruithe → Naisc Gléis**. Tá an mír folaithe fad a bhíonn Socruithe oscailte agat do nód cianda.

Is naisc chumasctha cuid acu. Deir an dá áit sin os cionn na naisc: féadfaidh naisc táirge a bheith ina naisc chumasctha, agus féadfaidh ceannacháin Meshtastic coimisiún a thuilleamh.

### Sliogán cianda

Osclaíonn **Oscail an teirminéal**, sa chárta **Riaradh** de nód, sliogán ar nód Linux a rith `meshtasticd` 2.8.2 nó níos nuaí, a iompraítear thar an mogall. Glacann an nód leis ach amháin ó nód a bhfuil a eochair phoiblí sa liosta **Slándáil → Eochair riaracháin** aige, an liosta céanna a úsáideann riarachán cianda. Tá an sliogán as cumas mura gcasann oibreoir an nóid air, le `DMShell: true` faoi `Security` ina `config.yaml`. Tosaíonn an aip seisiún an riaracháin sin ar dtús mura bhfuil ann cheana, agus taispeánann teideal an chárta an bhfuil sé gníomhach. Is féidir an líne a bheith le feiceáil ar aon nód `meshtasticd` sula n-aithníonn an aip a leagan firmware; diúltaíonn nód níos sine don sliogán nuair a oscailtear é. Glacann an teirminéal an fhuinneog ar fad. Mura bhfreagraíonn an nód riamh, deir an scáileán é tar éis nóiméid; ní fhreagraíonn nód a bhfuil an sliogán as cumas aige ar chor ar bith.

Iompraíonn an mogall cúpla céad beart sa soicind, agus tá an teirminéal tógtha ar an bhfíric sin:

- Tar éis don nód an chéad charachtar de líne a athmhacasamhlú, feictear an rud a chlóscríobhann tú **fo-líne** ag an gcúrsóir go dtí go n-athmhacasamhlaíonn an nód ar ais é. Ag leid nach athmhacasamhlaíonn, mar shampla focal faire, ní thaispeántar rud ar bith a chlóscríobhann tú; i mód líne folaíonn bosca na n-orduithe a théacs agus coinníonn sé amach as an stair é.
- Taispeánann an fo-theideal an t-am turais a tomhaiseadh. Nuair a stopann an nód ag freagairt, taispeánann líne ag barr an teirminéil cá fhad ó chualathas an nód go deireanach.
- Tugann an dá líne de eochracha breise **ESC**, **TAB**, saighde, **HOME**, **END**, **PGUP** agus **PGDN**. Tá **CTRL** agus **ALT** seasmhach: tapáil uair amháin chun iad a chur i bhfeidhm ar an eochair chéanna, faoi dhó chun glasáil, tríú huair chun scaoileadh. Ansin cuireann **CTRL** agus **c** isteach ar ordú atá ag rith. Oibríonn Ctrl agus Alt méarchláir chrua-earraí mar is gnách.
- Tugann **Mód líne**, sa roghchlár **⋮**, bosca orduithe duit: seoltar gach ordú i gcraoladh amháin, athghlaonn **↑** agus **↓** orduithe roimhe seo gan iarraidh ar an nód, agus tairgeann sliseanna orduithe coitianta d'óstach `meshtasticd`. Is é an bealach is saoire chun an sliogán a úsáid ar mhogall gnóthach.
- Tugann an roghchlár **⋮** freisin greamaigh ón ngearrthaisce agus athraíonn sé méid an téacs.

Taispeántar dath, línte dul chun cinn agus `clear` mar a thaispeántar iad i dteirminéal deisce. Déanann cláir lánscáileáin mar `vi` nó `top` an scáileán ar fad a aththarraingt do gach eochair, rud nach féidir leis an mogall a iompar, mar sin taispeánann an teirminéal fógra ina ionad.

## Nuair nach dtaispeántar aon nóid

Fanann an liosta folamh go dtí go gcloiseann do nód nód eile.

- **Gan gléas nasctha** — níl an aip nasctha le nód. Féach [Naisc](connections).
- **Nóid á lorg** — tá an nód nasctha agus ag éisteacht, ach níl aon rud tagtha fós. Seiceáil go bhfuil a réigiún agus a réamhshocrú modem ag teacht leis an mogall timpeall ort, agus fág **Cuir san áireamh anaithnid** air ionas go dtaispeántar nód nár sheol a ainm fós. Féach [Socruithe — Gléas & Úsáideoir](settings-radio-user).
- Nód a bhfuil súil agat leis ar iarraidh — seiceáil na scagairí. **Ná taispeáin ach nóid dhíreacha**, **Eisiamh MQTT** agus **Eisiamh bonneagar** folaíonn gach ceann acu catagóir iomlán nód.

## Ábhair ghaolmhara

- [Meadracha Nóid](node-metrics) — painéil telemetry mhionsonraithe do gach nód
- [Teachtaireachtaí & Cainéil](messages-and-channels) — teachtaireacht dhíreach a sheoladh chuig nód
- [Léarscáil & Pointí Bealaigh](map-and-waypoints) — suímh na nód a fheiceáil ar an léarscáil
- [Aimsiú Mogaill Áitiúil](discovery) — traceroute agus faisnéis na gcomharsan le haghaidh fiosrú topology
- [Méadar Comhartha](signal-meter) — tuiscint a fháil ar bhrí na mbarraí comhartha
