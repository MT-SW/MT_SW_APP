---
title: Socruithe — Modúil & Riarachán
parent: Treoir Úsáideora
nav_order: 8
last_updated: 2026-11-20
description: Configure optional feature modules (MQTT, telemetry, canned messages, TAK, and more) and perform device administration.
aliases:
  - modules
  - module-config
  - administration
---

# Socruithe — Modúil & Riarachán

Cumraigh modúil ghnéithe roghnacha agus déan riarachán gléis. Leathnaíonn modúil MT_SW le cumais speisialta — is féidir gach ceann a chasadh air nó as neamhspleách.

Cas air na modúil a úsáideann tú amháin. Má dhíchumasaíonn tú modúil nach n-úsáideann tú laghdaítear am aeir, sábhálann sé cadhnra, agus simplíonn sé do chumraíocht. Féadfaidh modúl a bhfuil súil agat leis a bheith ar iarraidh ar thrí chúis: ní chumasaíonn ról do nóid é, tá do firmware níos sine ná an scaoileadh a chuir leis é, nó eisíonn tógáil an firmware é don chrua-earra seo.

Úsáideann socruithe modúil leagan amach bunaithe ar chártaí le scoránaithe, liostaí anuas, réimsí téacs agus sleamhnáin:

![Socrú scoránaí sa staid ar siúl](../../assets/screenshots/settings_switch.png)

![Socrú liosta anuas, leathnaithe chun a liosta roghanna a thaispeáint](../../assets/screenshots/settings_dropdown.png)

![Socrú réimse téacs le luach iontráilte](../../assets/screenshots/settings_text_field.png)

![Cárta socruithe modúil lena teideal agus rialuithe grúpáilte](../../assets/screenshots/settings_titled_card.png)

## Cumraíocht modúil

Tá gach modúl faoi **Socruithe → Cumraíocht modúil**.

Nuair a shábhálann tú scáileán modúil, athtosaíonn an nód: léitear an cnaipe **Sábháil & atosaigh**, agus ní féidir an nód a shroicheadh ar feadh cúpla soicind ina dhiaidh sin. Is iad Fógra Seachtrach agus Beacon Mogaill na haisghabhálacha: léitear **Sábháil** ar a gcnaipe. Féadfaidh Fógra Seachtrach an nód a athtosú le haghaidh athruithe áirithe, agus cuirtear athrú Beacon Mogaill i bhfeidhm gan athtosú.

### Modúl MQTT

Nascann teachtaireachtaí mogaill le bróicéir MQTT, agus ó bhróicéir MQTT, le haghaidh nascachta idirlín. Is mar seo a leathnaíonn tú do mhogall thar raon LoRa nó a nascann tú le córais uathoibriú baile.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Seoladh | Seoladh bróicéir MQTT | `mqtt.meshtastic.org` |
| Criptiú cumasaithe | Foilsíonn pacáistí fós criptithe leis an eochair chainéil | Ar |
| Aschur JSON cumasaithe | Foilsigh agus tomhais teachtaireachtaí MQTT mar JSON. Ní thaispeántar ach do nód ar firmware níos sine ná 2.8, a bhain tacaíocht JSON de, nó fad a bhíonn an socrú fós ar siúl | As |
| Tuairisciú léarscáile | Foilsigh suíomh chuig an léarscáil phoiblí — féach an cárta tuairiscithe léarscáile a leanas | As |
| Seachfhreastalaí MQTT | Lig don aip nasctha trácht MQTT an nóid a iompar, in ionad go mbaineann an nód an bróicéir amach é féin | As |
| MQTT Cumasaithe | Cas an droichead MQTT air | As |
| Seachfhreastalaí MQTT san aip seo | Leath na haipe de **Seachfhreastalaí MQTT**: an ritheann an aip seo mar an athsheolta sin. Taispeánann sé an bhfuil an t-athsheolta ag rith, agus is féidir é a chasadh air ach amháin nuair a bhíonn **MQTT Cumasaithe** agus **Seachfhreastalaí MQTT** araon ar siúl. Féach [MQTT](mqtt) | — |
| Pasfhocal | Pasfhocal fíordheimhnithe | Ag an mbróicéir phoiblí |
| Ábhar fréimhe | Cosán ábhair MQTT bunúsach | `msh` |
| TLS cumasaithe | Úsáid nasc slán | As |
| Ainm úsáideora | Ainm úsáideora fíordheimhnithe | Ag an mbróicéir phoiblí |

Nuair a chasann tú **Tuairisciú léarscáile** air, nochtar cárta toilithe faoin teideal *Toiliú chun Sonraí Nóid Gan Criptiú a Roinnt tríd an MQTT*, le scoránaí **Aontaím.** faoi. Níl an chuid eile den chárta ar an scáileán go dtí go n-aontaíonn tú:

| Socrú | Cur síos |
|---------|-------------|
| Aontaím. | Toiliú follasach chun sonraí do nóid a chraoladh, suíomh measta san áireamh, gan criptiú. Ní thosaíonn tuairisciú léarscáile gan é |
| Eatramh foilsithe léarscáile | Cé chomh minic is a thuairiscítear. Liosta anuas d'eatraimh sheasta ó 1 uair an chloig go 72 uair an chloig — ní thairgtear aon cheann níos giorra |
| Sleamhnán cruinnis | Níl lipéad ag an sleamhnán ina aonar. Socraíonn sé cé chomh garbh is a fhoilsítear do sheasamh, ó 12 go 15; léann an líne faoi *±* an fad a thagann as, in do chuid aonad féin |

Féach [MQTT](mqtt) le haghaidh treoir úsáide mhionsonraithe lena n-áirítear criptiú, príobháideacht agus socrú an bhróicéara.

### Modúl sraitheach

Cumasaíonn sé cumarsáid calafoirt sraitheach le haghaidh comhtháthuithe gléasanna seachtracha (modúil GPS, braiteoirí, nó crua-earraí saincheaptha). Nuair a bhíonn sé ar siúl, is féidir le calafort sraitheach an nóid sonraí protobuf nó téacs a sheoladh agus a fháil, rud a ligeann do micrirheolaithe nó ríomhairí seachtracha idirghníomhú leis an mogall.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Baud | Luas an chalafoirt, ó **110 Baud** go **921600 Baud** | Réamhshocrú |
| Macasamhail | Seol pacáistí a sheolann tú thar an gcalafort sraitheach ar ais | As |
| Mód | An prótacal a labhraíonn an calafort: **Réamhshocrú**, **Simplí**, **Protobufs**, **Teachtaireacht Téacs**, **Suímh NMEA**, nó **CalTopo**, chomh maith le `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` agus `LOGTEXT` faoina n-ainmneacha firmware | Réamhshocrú |
| Sáraigh calafort sraitheach na consóile | Glac seilbh ar an gcalafort a úsáideann an consól dífhabhtaithe de ghnáth | As |
| Pionna GPIO do shonraí faighte (rxd) / Pionna GPIO do shonraí tarchurtha (txd) | Pionna GPIO don nasc sraitheach | 0 |
| Sraitheach cumasaithe | Cas cumarsáid shraitheach air | As |
| Am amach | Cá fhad a fhanann sé sula meastar sonraí faighte mar phacáiste iomlán. Úsáideann 0 250 ms | 0 |

### Modúl Fógra Seachtrach

Rialaíonn sé foláireamh buzzer, LED, nó crith ar chrua-earraí do nóid. Úsáideach do ghléasanna a gcaithfidh siad comhartha fisiciúil a thabhairt nuair a thagann teachtaireacht — go háirithe cabhrach do shuiteálacha gan duine ag freastal orthu nó lasmuigh.

Tá dhá spreagadh neamhspleácha ann — teachtaireacht isteach, agus carachtar cloig a fhaightear — agus is féidir le gach ceann acu an LED, an buzzer agus an mótar crithe a thiomáint ar leith, rud a thugann sé scoránaí. Casann an firmware an modúl air, agus roghnaíonn sé na haschuir, ar chrua-earraí a bhfuil buzzer, mótar crithe nó LED fógra acu; in áiteanna eile tosaíonn gach rud as.

| Socrú | Cur síos |
|---------|-------------|
| Gníomhach | An bhfuil pionna an LED gníomhach ard nó íseal. Taispeántar nuair a bhíonn **Pionna aschuir GPIO** socraithe |
| Foláireamh nuair a fhaightear cloch / Foláireamh buzzer GPIO nuair a fhaightear cloch / Foláireamh mótar crithe GPIO nuair a fhaightear cloch | Cé na haschuir a lasann ar charachtar cloig a fhaightear |
| Foláireamh nuair a fhaightear teachtaireacht / Foláireamh buzzer GPIO nuair a fhaightear teachtaireacht / Foláireamh mótar crithe | Cé na haschuir a lasann ar theachtaireacht isteach |
| Fógra seachtrach cumasaithe | Scoránaí máistir don mhodúl |
| Fad aschuir GPIO | Cé chomh fada agus a mhaireann foláireamh amháin |
| Teorainn athrá | Coinnigh an foláireamh ag athrá ar feadh chomh fada seo go n-admhaítear é. **Gan socrú** díchumasaíonn athrá |
| Pionna aschuir GPIO | An pionna a nascaitear leis an LED |
| Pionna aschuir buzzer GPIO | An pionna a nascaitear leis an buzzer |
| Pionna aschuir mótair crithe GPIO | An pionna a nascaitear leis an mótar crithe |
| Fuaim glaoch | An ton a sheinntear ar bhuzzer PWM, i RTTTL. Is féidir é a iompórtáil ó chomhad |
| Úsáid I2S mar bhuzzer | Seol an foláireamh tríd an aschur fuaime I2S ina ionad |
| Úsáid buzzer PWM | Tiomáin an buzzer le PWM, a cheadaíonn tóin seachas airde amháin. Taispeántar nuair a bhíonn **Pionna aschuir buzzer GPIO** socraithe |

### Modúl Stór & Seachadadh

Stórálann sé teachtaireachtaí do nóid nach raibh ar líne go sealadach, agus ansin athsheinneann sé iad nuair a athnascann na nóid sin. Riachtanach do líonraí ina dtagann nóid isteach agus amach as raon go rialta — cinntíonn sé nach gcaillfear teachtaireachtaí le linn díscaoileadh gearr. Teastaíonn ESP32 le PSRAM nó nód `meshtasticd` Linux ó fhreastalaí. Gníomhaíonn nód sa ról Ródaire nó Ródaire Déanach mar fhreastalaí fiú nuair a bhíonn an socrú freastalaí as.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Uastéarma stair a aisfilltear | An líon is mó teachtaireachtaí stóráilte a aisfilltear in aghaidh iarratais. Úsáideann 0 25 | 0 |
| Fuinneog aisfillte stair | Cé chomh fada siar, i nóiméid, a aisfilltear teachtaireachtaí stóráilte. Úsáideann 0 240 | 0 |
| Líon na dtaifead | An líon is mó teachtaireachtaí le stóráil. Úsáideann 0 trí cheathrú den PSRAM saor | 0 |
| Seol buailtín croí | Fógair go tréimhsiúil gur freastalaí stórála is seachadta é an nód seo | As |
| Freastalaí | Gníomhaigh mar fhreastalaí stórála is seachadta don mhogall | As |
| Stóráil & Seachadadh cumasaithe | Cas stóráil is seachadadh air | As |

### Modúl Tástáil Raoin

Uirlis tástála raoin uathoibríoch chun cáilíocht nasctha idir nóid a mheas. Nuair a bhíonn sé cumasaithe, craolann an nód teachtaireachtaí tástála tréimhsiúla le cunntóirí ag méadú. Logálann nód glacadóra na teachtaireachtaí sin, rud a ligeann duit siúl nó tiomáint uait agus ina dhiaidh sin anailís a dhéanamh ar an bhfad ar stop na teachtaireachtaí ag teacht.

Oibríonn Tástáil Raoin ar phríomhchainéal slán amháin. Chomh fada agus a úsáideann do phríomhchainéal eochair réamhshocraithe an chainéil, fanann na rialuithe eatraimh agus CSV díchumasaithe — is féidir fós an modúl atá cumasaithe cheana a mhúchadh — agus díchumasaíonn sábháil an modúl go héigeantach má d'fhill an cainéal ar phoiblí.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Tástáil raoin cumasaithe | Cas tástáil raoin air | As |
| Sábháil | Logáil sonraí tástála faighte mar CSV ar chóras comhad an nóid féin. Nóid ESP32 amháin | As |
| Eatramh seoltóra | Am idir craoltaí tástála, roghnaithe ó liosta anuas d'eatraimh sheasta. **Gan socrú** cuireann seoladh ar stop | Gan socrú |

### Modúl Telemetry

Rialaíonn sé cad a roinneann do nód de shonraí telemetry leis an mogall. Cuimsíonn telemetry sláinte gléis (cadhnra, am ar lí) agus sonraí braiteora timpeallachta (teocht, taise, brú).

Tá scoránaí cumasaithe agus eatramh féin ag gach ceann de na ceithre ghrúpa méadrachta, mar sin is féidir leat sláinte na cadhnra a thuairisciú go minic agus na braiteoirí go hannamh. Ritheann na heatraimh ó 30 nóiméad go 72 uair an chloig.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Meadracha cáilíochta aeir cumasaithe | Tuairisc sonraí braiteora gránán agus CO₂ | As |
| Eatramh meadracha cáilíochta aeir | Cé chomh minic is a thuairiscítear iad | — |
| Craol meadracha gléis | Seol meadracha gléis chuig an mogall. Nuair a bhíonn sé as, téann siad chuig cliaint nasctha amháin. Ní thaispeántar ach ar firmware 2.7.13 agus níos nuaí | As |
| Eatramh meadracha gléis | Cé chomh minic is a thuairiscítear cadhnra, am ar lí agus úsáid cainéil | — |
| Taispeáin Fahrenheit | Úsáid °F ar thaispeántóir an ghléis. Is scáileán an nóid amháin é — leanann an aip locáil do ghutháin, féach [Aonaid & Lócail](units-and-locale) | As |
| Meadracha timpeallachta cumasaithe | Tuairisc na braiteoirí timpeallachta ceangailte | As |
| Eatramh meadracha timpeallachta | Cé chomh minic is a thuairiscítear iad | — |
| Tomhas cumhachta cumasaithe | Tuairisc léamha voltais agus srutha do gach cainéal | As |
| Eatramh meadracha cumhachta | Cé chomh minic is a thuairiscítear iad | — |
| Scáileán cumhachta | Taispeáin léamha cumhachta ar thaispeántóir an ghléis freisin | As |
| Taispeáin cáilíocht aeir ar scáileán an ghléis | Taispeáin léamha cáilíochta aeir ar thaispeántóir an ghléis freisin. Ní thaispeántar ach ar firmware 2.7.18 agus níos nuaí | As |
| Taispeáin timpeallacht ar scáileán an ghléis | Taispeáin léamha timpeallachta ar thaispeántóir an ghléis freisin | As |

Féach [Telemetry & Braiteoirí](telemetry-and-sensors) le haghaidh braiteoirí tacaithe agus moltaí cumraíochta.

### Modúl Teachtaireachtaí Réamhshocraithe

Teachtaireachtaí réamhchumraithe atá inrochtana ó chnaipí fisiciúla an nóid (do nóid a bhfuil criptí rothlacha, méarchláir, nó crua-earraí ionchuir chosúla acu). Sainmhínigh liosta teachtaireachtaí seolta tapa is féidir a tarchur gan fón nasctha — an-oiriúnach d'úsáid allamuigh.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Imeacht rothlach deiseal / Imeacht rothlach tuathal / Imeacht brú criptí | An imeacht eochrach a tháirgeann gach gníomh criptí: **Níl ceann**, **Suas**, **Síos**, **Clé**, **Deas**, **Roghnaigh**, **Ar ais**, nó **Cealaigh** | Níl ceann |
| Teachtaireachtaí | Liosta teachtaireachtaí scartha le líne nua | Folamh |
| Pionna A / Pionna B / Pionna brú | Na trí phionna a nascaitear leis an gcriptí rothlach | 0 |
| Criptí rothlach | Úsáid criptí rothlach mar ghléas ionchuir | As |
| Seol cloch | Seol carachtar cloig in éineacht leis an teachtaireacht, ionas gur féidir le modúl Fógra Seachtrach an nóid ghlactha fuaim a dhéanamh | As |
| Ionchur Suas/Síos/Roghnaigh | Scéim ionchuir níos simplí ar leith a úsáideann cnaipí suas/síos/roghnaigh in ionad criptí | As |

Tagann roinnt boird le heochracha nó criptí ionchořtha leis na socruithe ionchuir líonta isteach. Ní thaispeántar dhá réimse níos sine, **Teachtaireacht réamhshocraithe cumasaithe** agus **Ceadaigh foinse ionchuir**, ach amháin do nód ar firmware níos sine ná 2.7, nó fad a choinníonn siad luach fós.

### Modúl Fuaime

Tacaíocht fuaime Codec2 le haghaidh cumarsáide gutha ar leithead bhanda íseal thar an mogall. Is gné **turgnamhach** é seo a ionchódaíonn guth i bpacáistí sonraí an-bheaga ag úsáid an códaitheora Codec2. Teastaíonn crua-earraí ar leith uaidh, micreafón agus cainteoir I2S, agus is íseal cáilíocht na gutha.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Bitrate | Bitrate Codec2, ó **450 bps** go **3200 bps**. Úsáideann rátaí níos ísle níos lú leithead bhanda agus tugann siad fuaim níos measa | Réamhshocrú |
| Codec2 cumasaithe | Cas an modúl fuaime air | As |
| Pionna clog I2S | Pionna GPIO do chlog giota I2S | 0 |
| Pionna sonraí isteach I2S | Pionna GPIO do shonraí isteach I2S | 0 |
| Pionna sonraí amach I2S | Pionna GPIO do shonraí amach I2S | 0 |
| Pionna roghnú focal I2S | Pionna GPIO do roghnú focal I2S | 0 |
| Pionna PTT | Pionna GPIO don chnaipe brú-chun-cainte. Úsáideann 0 GPIO 39 | 0 |

### Modúl Crua-earraí Iargúlta

Rialú GPIO thar líonra an mhogaill. Ceadaíonn sé do nód iargúlta pionnaí GPIO ar nód eile a léamh nó a scríobh — úsáideach chun relaithe a ghníomhachtú, lasca a léamh, nó crua-earraí seachtracha a rialú ó chian.

> ⚠️ **Rabhadh:** Má chasann tú air **Ceadaigh rochtain ar phionna neamhshainithe**, tugann sé rochtain do nóid iargúlta ar gach pionna GPIO, rud a d'fhéadfadh cur isteach ar chrua-earraí féin an nóid. Cas air ar nóid GPIO tiomnaithe amháin.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Ceadaigh rochtain ar phionna neamhshainithe | Ceadaigh rochtain ar aon phionna GPIO (riosca slándála) | As |
| Pionnaí ar fáil | Suas le 4 phionna GPIO a nochtann an nód seo le haghaidh léamh/scríbhneoireachta iargúlta | Níl ceann |
| Crua-earraí iargúlta cumasaithe | Cas rochtain GPIO iargúlta air | As |

### Modúl Eolas Comharsan

Craolann sé eolas faoi chomharsana a chloistear go díreach, rud a ligeann léarscáiliú topology an mhogaill. Roinneann gach nód cumasaithe liosta tréimhsiúil de na nóid eile a fhéadann sé a chloisteáil agus a gcáilíocht comhartha.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Eolas comharsan cumasaithe | Cas craoladh comharsan air | As |
| Seol thar LoRa | Craol eolas comharsan thar LoRa freisin, ní MQTT agus an aip nasctha amháin. Ar fáil ar chainéal a úsáideann an eochair agus an t-ainm réamhshocraithe | As |
| Eatramh nuashonraithe | Cé chomh minic is a chraoltar liosta na gcomharsan, i soicindí. Íosmhéid 4 uair an chloig | 0 (réamhshocrú an firmware) |

Féach [Aimsiú Mogaill Áitiúil](discovery) le haghaidh conas sonraí comharsan a úsáid le haghaidh fiosrú topology an mhogaill.

### Modúl Soilsiú Timpeallachta

Rialaíonn sé LEDanna RGB NeoPixel nó LEDanna in-seolta eile ar chrua-earraí tacaithe. Is féidir iad a úsáid mar tháscairí stádais amhairc, lampaí fógra, nó éifeachtaí maisiúcháin.

Roghnaigh an dath leis an ngreim **Dathanna réamhshocraithe** nó leis na sleamhnáin **Dearg**, **Glas** agus **Gorm**. Oscailtear réimsí uimhreacha le haghaidh na dtrí luach céanna le **Ardchéim**.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Reatha | Tiomáint reatha an LED, 0 go 31 | 10 |
| Staid LED | Cas an LED air nó as | As |
| Dearg / Glas / Gorm | Luachanna cainéil dathanna aonair, 0 go 255 | Eascraithe ó uimhir an nóid |

### Modúl Braiteora Brathaidh

Iompaíonn sé do nód ina chóras foláireamh braiteora gluaiseachta nó dorais. Nuair a bhraitheann pionna GPIO athrú stáit (gluaiseacht braite, doras oscailte), craoltar teachtaireacht foláireamh ar an mogall ag an nód.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Braiteoir brathaidh cumasaithe | Cas an braiteoir brathaidh air. Caithfidh sé a bheith air freisin do nóid a fhaigheann a fholáireamh nó a chairteálann a logáil | As |
| Pionna GPIO le faireachán | Pionna GPIO nasctha leis an mbraiteoir. Díchumasaíonn 0 an modúl | 0 |
| Am íosta idir craoltaí brathaidh | Am íosta idir craoltaí foláirimh | 0, a mheasann an firmware mar 1 uair an chloig (12 uair an chloig ar róil Ródaire) |
| Ainm | Ainm saincheaptha don bhraiteoir seo, a úsáidtear ina theachtaireachtaí | Folamh |
| Seol cloch | Cuir carachtar cloig sna foláireamh | As |
| Eatramh craolta stáit | Cé chomh minic is a sheoltar stát an bhraiteora cibé an raibh rud ar bith brathaidh nó nach raibh. **Gan socrú** seolann sé ar bhrath amháin | Gan socrú |
| Cineál spreagtha | Conas a mhapálann stát an phionna go teagmhas brathaidh: **Ard**, **Íseal**, **Imeall ardaithe**, **Imeall titim**, **Imeall ard ar aon cheann**, nó **Imeall íseal ar aon cheann** | Ard |
| Úsáid tarraingthe-suas inmheánach | Cumasaigh an friotaíocht tarraingthe-suas inmheánach don phionna | As |

### Modúl Comhaireamh Paxcounter

Comhaireamh daoine ag úsáid iarratais probe Wi-Fi agus BLE. Comhaireann sé gléasanna in aice láimhe trí éisteacht go hinmhíniúil le haghaidh iarratais probe a astaíonn fóin agus lapáin agus iad ag scanadh le haghaidh líonraí. Ar fáil ar ghléasanna ESP32 amháin. Is measta na comhaireamh, mar go bhféadfadh duine amháin roinnt gléasanna a iompar, agus dá bhrí sin oireann an modúl do mheas trácht coise ag cuntair thaistil nó ag ionaid imeachtaí.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Tairseach BLE (dBm) | An dea-chaighdeán céanna d'fhógraí BLE | 0, a mheasann an firmware mar −80 dBm |
| Comhaireamh PAX cumasaithe | Cas comhaireamh daoine air. Caithfidh Wi-Fi agus Bluetooth araon a bheith as ar an nód chun go n-oibreoidh sé | As |
| Eatramh nuashonraithe | Cé chomh minic is a thuairiscítear comhaireamh | — |
| Tairseach WiFi (dBm) | Déan neamhaird de iarratais probe Wi-Fi níos laige ná seo, ionas nach gcomhairítear gléasanna i gcéin | 0, a mheasann an firmware mar −80 dBm |

### Modúl Teachtaireacht Stádais

Níl scáileán modúil ag an teachtaireacht stádais. Cuirtear in eagar é leis an gcuid eile de aitheantas an nóid, ar [Socruithe — Gléas & Úsáideoir](settings-radio-user#próifíl-an-úsáideora).

### Modúl Beacon Mogaill

Craolann sé cuireadh chuig do mhogall, agus glacann sé le cuireadh ó dhaoine eile. Ní thaispeántar an iontráil ach ar nóid a reáchtálann firmware 2.8.0 nó níos nuaí. Féach [Aimsiú Mogaill Áitiúil](discovery) le haghaidh an treorúcháin iomláin.

### Modúl TAK

Comhtháthú Team Awareness Kit le haghaidh idirinoibritheachta le ATAK agus WinTAK. Tá an iontráil lipéadaithe **TAK (ATAK)**. Caithfidh dhá rud a bheith fíor sula dtaispeántar é ar liosta na modúl: reáchtálann an nód firmware 2.8.0 nó níos nuaí, agus tá a **Ról Gléis** ar **Socruithe → Cumraíocht gléis → Gléas** socraithe go **TAK** nó **Rianaire TAK**. Féach [Comhtháthú TAK](tak) le haghaidh suiteála agus úsáide mionsonraithe.

## Riarachán

### Riarachán cianda

Athraíonn riarachán cianda socruithe nód eile thar an mogall. Ní mór don nód sprice d'eochair phoiblí a liostú mar cheann de na hiontrálacha **Eochair riaracháin**, socraithe ar scáileán **Socruithe → Slándáil** an nóid sin.

1. Tapáil an nód sprice ar liosta na nód chun a scáileán mionsonraí a oscailt.
2. Sa chárta **Riaradh**, tapáil **Riarachán cianda**. Bunaíonn an aip seisiún leis an nód ar dtús, agus taispeánann sí *Seisiún cianda á bhunú…*, ansin osclaíonn sí a **Socruithe**.
3. Athraigh an chumraíocht.
4. Tapáil **Sábháil** nó **Sábháil & atosaigh**. Seoltar na hathruithe thar an mogall.

### Gníomhartha gléis

Tá gníomhartha aonuaire ag **Socruithe → Riaradh**, gach ceann acu taobh thiar de bhosca deimhnithe:

| Gníomh | Cad a dhéanann sé |
|---|---|
| Socraigh an t-am | Seolann clog do ghutháin chuig an nód |
| Atosaigh | Atosaíonn an nód |
| Atosaigh isteach sa mhodh DFU | Atosaíonn nód nRF52 isteach ina lódóir tosaithe, áit a fhanann sé as an mogall go dtí go mbíonn firmware nua scríofa air nó go n-athshocraítear é. Ar lódóir 2.6.0 agus níos nuaí tosaíonn sé an firmware suiteáilte tar éis 6 nóiméad gan aon ghníomhaíocht nuashonraithe. Ní thaispeántar ach do nóid nRF52 |
| Múchadh | Múchann an nód |
| Athshocrú monarchan | Cuireann gach socrú ar ais go dtí a réamhshocrú monarchan |
| Athshocrú NodeDB | Glanann an bunachar nód. Tá lasc **An bhfuil Ceanáin le caomhnú?** sa bhosca seo |

> ⚠️ **Rabhadh:** Scriosann athshocrú monarchan gach socrú, cainéal agus eochair, agus ní féidir é a chealú. Sula n-athshocraíonn tú, úsáid **Easpórtáil cumraíocht** chun socruithe an nóid a shábháil agus **Eochracha cúltaca** ar scáileán na Slándála chun a eochracha a shábháil, ionas gur féidir leat araon a chur ar ais ina dhiaidh sin.

### Cúltaca & Athchóiriú

Scríobhann **Socruithe → Cúltaca & Athchóiriú** cumraíocht iomlán an nóid nasctha chuig comhad le **Easpórtáil cumraíocht**, agus léann sé comhad sábháilte ar ais le **Iompórtáil cumraíocht**. Easpórtáiltear socruithe Bainistíochta Trácht ach ní chuirtear i bhfeidhm iad ar iompórtáil. Easpórtáil roimh athshocrú monarchan, nó chun socrú nód amháin a chóipeáil ar nód eile. Ní thaispeántar an rannóg ach do do nód féin, ní thar riarachán cianda.

Tacaíonn an rannóg chéanna le sonraí féin na haipe do nód: a teachtaireachtaí agus a nóid mar atá stóráilte san aip, ní socruithe an nóid.

- **Cúltaca sonraí aipe** sábhálann sé na sonraí sin chuig comhad ainmnithe tar éis an nóid agus an dáta. Tá ann freisin na siúlóidí le grianghraif, torthaí sábhálta an phleanálaí, stair na ngléasanna, na limistéir iomadaithe shábháilte, na sraitheanna léarscáile iompórtáilte agus comhráite agus cuimhne an chúntóra. Cuireann an t-athchóiriú leo iad agus ní scriosann sé na cinn eile (liosta torthaí an phleanálaí agus stair an ghléis chéanna tógtar ón gcúltaca). Níl léarscáileanna íosluchtaithe, an tír-raon, foirgnimh ná samhlacha ann.
- **Athchóirigh sonraí aipe** cuireann sé teachtaireachtaí agus nóid na haipe don nód sin in ionad cúltaca, tar éis deimhnithe. Glacann sé ach le cúltaca gan damáiste a rinneadh le haip a bhfuil an leagan bunachair sonraí céanna aici. Tagann an athchóiriú i bhfeidhm tar éis duit an aip a atosú agus athnascadh leis an nód sin.

Déanann an dá cheann an nód a dhínascadh ar dtús, tar éis iarraidh, agus gníomhaíonn siad ar shonraí an nóid a bhí nasctha. Gan nód nasctha gníomhaíonn siad ar an nód is déanaí a nascadh. Fanann siad díchumasaithe, leis an líne *Ceangail le gléas ar dtús. Níl aon sonraí aipe le cúltaca nó le hathchóiriú fós.*, go dtí go stórálann an aip sonraí do nód éigin.

### Ardchéim

Bailíonn **Socruithe → Ardchéim** na huirlisí a léann nó a athscríobhann stát áitiúil, agus taispeántar iad sin do do nód féin amháin freisin: **Nuashonrú firmware** ar chrua-earraí OTA-inniúil, **Glan bunachar sonraí na nód**, **Freastalaí TAK**, **Aimsiú Mogaill Áitiúil**, agus an **Painéal Dífhabhtaithe**.

#### Glan bunachar sonraí na nód

Baineann sé nóid as do bhunachar sonraí nód — ó chóip na haipe *agus* ó chóip an nóid féin, mar sin ní glanadh taispeána amháin é. Comhcheanglaíonn an dá scagaire seachas gníomhú ar leithligh; cuireann an scáileán é mar *Tá roghanna breisithe*.

- **Glan nóid a chonacthas ar dtús níos mó ná N lá ó shin** — cuirtear i bhfeidhm i gcónaí. Ritheann an sleamhnán ó 7 lá go 365 agus tosaíonn sé ag 30; le **Glan nóid anaithnide amháin** casta air, titeann a íoslach go 0.
- **Glan nóid anaithnide amháin** — cúngaíonn an glanadh céanna go dtí nóid nár sheol a bhfaisnéis úsáideora riamh. Baineann an teorainn aoise fós leis ar bharr sin.

Liostaíonn an scáileán na nóid atá curtha ar an scuaine le scriosadh de réir mar a bhogann tú na scagairí. Cuireann **Glan anois** an glanadh i gcrích, tar éis deimhniú eile, agus ní féidir é a chealú. Ní bhaintear nóid ceanáin, nóid faoi neamhaird, agus nóid a bhfuil eochair phoiblí acu a cloiseadh le seacht lá anuas riamh, is cuma cad a deir na scagairí — sin an fáth go bhféadfadh an liosta scuaine a bheith níos giorra ná mar a bhíonn súil agat.

#### Painéal dífhabhtaithe

Osclaíonn sé na táibléid **Pacáistí** agus **Logaí aipe** le haghaidh aschur diagnóiseach a fheiceáil, a scagadh agus a easpórtáil. Féach [Logaí dífhabhtaithe](debug-logs) le haghaidh na treorach iomláin.

### Socruithe aipe

Cumraíonn an rannóg **Aip** de scáileán **Socruithe** an aip seachas an nód, agus ní thaispeántar í ach nuair a bhíonn do nód féin roghnaithe. Cuimsíonn sí, in ord:

- **Ceadaigh anailísí agus tuairisciúturraing.** — toiliú nó diúltú do dhiagnóisí. Ní thaispeántar ach ar thógáil Google Play.
- **Soláthair suíomh an fhóin don mhogall** — roinn suíomh an fhóin seo nuair nach bhfuil seasamh GPS ag an nód. Teastaíonn suíomh beacht uaidh: nuair a cheadaítear suíomh thozrach, iarrann casadh air suíomh beacht. Fad a luíonn an fón go socair, scíthe a GPS: tar éis trí sheasamh as a chéile sa cheantar céanna, ag an gcruinneas a roinneann do nód a shuíomh ag, stopann an aip ag iarraidh suíomh go dtí go mbogann an fón, agus coinníonn an nód an suíomh deireanach ag craoladh. Fanann an GPS ar siúl nuair nach roinneann cainéal ar bith suíomh, ag cruinneas iomlán, ar ról Caillte agus Aimsithe, nó ar fhón gan braiteoir gluaiseachta.
- **Ionchódú comhdhlúite don Chirilis** — conas a láimhseáiltear carachtair a bhfuil cosúlacht acu le chéile in ainmneacha.
- **Teanga**, **Téama**, agus **Aonaid**. Chomh maith le téamaí éadroma, dorcha agus dinimiciúla, tá dhá théama **dubh agus bán** ag **Téama** (éadrom: cúlra bán agus téacs dorcha, dorcha: cúlra dubh agus téacs éadrom). Iontu sin tá taobh istigh iomlán na haipe i ngrádáin ghlasa, lena n-áirítear comhartha, cairteacha, dathanna nód agus an léarscáil. Féadfaidh dialóga agus roghchláir roinnt dathanna a thaispeáint fós. Is é **Aonaid** méadrach, impiriúil, nó an córas a leanúint, agus is é an iontráil í a sheolann [Aonaid & Lócail](units-and-locale) thú chuici.
- **Taispeáin lántuairiscí ama teachtaireachta**.
- **Teorainn taisce bunachar sonraí gléis**, a shocraíonn cé mhéad stair a chaomhnaítear.
- **Easpórtáil pacáistí rangetest**, **Easpórtáil gach pacáiste** agus **Easpórtáil bunachar sonraí nód**.
- **Leagan Amach na nód** — cé mhéad sonraí a thaispeánann gach líne de liosta na nód. 
- **Soláthar Wi-Fi do mPWRD-OS** — féach [Naisc](connections).
- **Scagaire teachtaireachtaí** — folaíonn sé teachtaireachtaí isteach a bhfuil focail liostaithe agat iontu. Gan focail cumraithe ní dhéanann sé tada.
- **Córas AI** — ní thaispeántar ach san áit a bhfuil gnéithe aipe ar fáil; féach [Gnéithe na haipe](app-functions).

Tá rannóg **Ceadanna** os cionn **Aip**, mar sin is féidir le húsáideoir a highlaigh cead le linn an tosaithe teacht ar ais chuige. Tá **Eolas** faoi, leis an **Taispeáin Réamhrá**, **Fógraí na haipe**, **Socruithe córais**, **Faoi**, leagan na haipe, agus **Chirpy Hop**, an cluiche reatha. Druideann **Cabhair & Doiciméadú** an scáileán.

### Faoi

Iompraíonn **Socruithe → Faoi** féiniúlacht na haipe féin seachas an nóid, i dtrí rannóg:

- **Cad is MT_SW ann?** — cur síos gearr ar an tionscadal.
- **Aipeanna** — osclaíonn sé le **Teastaíonn Crua-earraí?**, carúsal rothlach de ghléasanna coitianta a nascann le háit ar féidir ceann a cheannach. Liostaíonn sé freisin stór GitHub, leagan reatha na haipe, agus **Admhálacha** (féach an chéad rannóg eile).
- **Eolas faoin tionscadal** — naisc chuig an suíomh, chuig an doiciméadú seo, agus chuig ceadúnas GNU GPL v3 faoina scaoiltear an aip.

Luaíonn an bunsáiste an cóipcheart agus go bhfuil an aip ina bogearraí saor gan barántas, rud is féidir leat a athdháileadh faoin gceadúnas céanna.

### Admhálacha

Sroichtear ó **Faoi**, liostaíonn sé gach leabharlann foinse oscailte a sheoltar leis an aip, lena ceadúnas, a ghintear le linn an tógála ag AboutLibraries.

### Fabhtcheartú riaracháin chianda

- **"Níorbh fhéidir teacht ar an nód — bain triail eile as nó bog níos gaire."** B'fhéidir go bhfuil an sprioc as raon nó as líne, nó nach liostaíonn sí do eochair phoiblí mar eochair riaracháin. Seiceáil na hiontrálacha **Eochair riaracháin** ar an nód sprice.
- **"Ceangail le gléas chun nóid chianda a riaradh."** Níl do nód féin nasctha. Nasc arís é ón scáileán [Naisc](connections).
- **Athruithe gan cur i bhfeidhm** — teastaíonn atosú ó roinnt socruithe chun éifeacht a bheith acu. Bain triail as an ngníomh Atosaigh tar éis sábháil.

## Ábhair ghaolmhara

- [Socruithe — Gléas & Úsáideoir](settings-radio-user) — socruithe croíaigh an nóid agus próifíl an úsáideora
- [Tagairt cumraíochta modúl](https://meshtastic.org/docs/configuration/module) — doiciméadú mionsonraithe modúl ar meshtastic.org
- [CCF](https://meshtastic.org/docs/faq/) — ceisteanna coitianta ar meshtastic.org
