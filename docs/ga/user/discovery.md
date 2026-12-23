---
title: Aimsiú Mogaill Áitiúil
parent: Treoir Úsáideora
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

# Aimsiú Mogaill Áitiúil

Cabhraíonn uirlisí aimsithe leat a thuiscint **conas** atá do líonra mogaill nasctha — cé na nóid ar féidir leo a chéile a chloisteáil, cé na conairí a leanann teachtaireachtaí, agus cá bhfuil buidéil nó naisc lag.

Tairgeann an aip dhá chur chuige a fhorlíonann a chéile:

- **Aimsiú Mogaill Áitiúil (Scanóir)** — mód uathoibríoch a rothlaíonn do nód nasctha trí réamhshocruithe LoRa éagsúla, éisteann sé ar gach ceann, agus rangaíonn sé cé acu réamhshocrú is fearr ag do shuíomh.
- **Iniúchadh láimhe** — conair trace, Eolas Comharsan agus liosta na nód, ar féidir leat iad a úsáid ag am ar bith chun conairí sonracha agus topology a scrúdú.

## Aimsiú Mogaill Áitiúil (Scanóir)

Is mód scanta speisialta é Aimsiú Mogaill Áitiúil a chuidíonn leat an réamhshocrú modem LoRa is fearr do shuíomh a aimsiú agus a fheiceáil cé na nóid atá gníomhach ar gach réamhshocrú. Rothlaíonn sé do nód nasctha trí réamhshocrú amháin nó níos mó a roghnaíonn tú, fanann sé ar gach ceann — éisteann sé ar feadh am socraithe — chun pacáistí a bhailiú, agus ansin anailísíonn sé agus rangaíonn sé na torthaí.

Nasc do nód, ansin oscail **Socruithe → Ardchéim → Aimsiú Mogaill Áitiúil**. Ar Android ní thaispeántar an rannóg **Ardchéim** ach do nód atá nasctha go háitiúil, riamh tríd an riarachán cianda, agus fanann sí liath go dtí go bhfuil an aip críochnaithe de chumraíocht an nóid a léamh. Ar ghléas bainistithe díchumasaítear a hiontrálacha, seachas **Painéal Dífhabhtaithe**, a léann logaí áitiúla na haipe agus a fhanann ar fáil. Ar an deasc tá iontráil ag Aimsiú Mogaill Áitiúil féin ar scáileán Socruithe, gan an geata sin.

Athraíonn an t-aimsiú socruithe LoRa do nóid agus é ag scanadh, agus ansin athchuireann sé do chumraíocht bhunaidh nuair a chríochnaíonn sé.

Scanntar gach réamhshocrú ar an mogall poiblí: an sliotán minicíochta réamhshocraithe don réamhshocrú sin, agus é déchódaithe leis an bpríomhchainéal poiblí réamhshocraithe. Má úsáideann do nód sliotán minicíochta saincheaptha, úsáideann an scan an sliotán réamhshocraithe agus cuireann sé do shliotán ar ais nuair a chríochnaíonn sé. Má tá ainm nó eochair saincheaptha ar do phríomhchainéal, athraíonn an scan go dtí an príomhchainéal poiblí réamhshocraithe sula ndéantar an chéad athrú réamhshocraithe, agus athchuireann sé do chainéal ar ais nuair a chríochnaíonn an scan — cibé an gcríochnaíonn sé, an stopann tú é, nó an dteipeann air. Ní athtosaíonn athruithe cainéil an nód, mar sin tarlaíonn sé seo láithreach ag tús agus ag deireadh an scanta.

### Scan a shocrú

Sula dtosaíonn tú, cumraigh na rialuithe seo:

| Rialú | Cur síos |
|---------|-------------|
| **Réamhshocruithe LoRa** | Roghnaigh réamhshocrú amháin nó níos mó le scanadh. Fanann an t-aimsiú ar gach réamhshocrú roghnaithe ina seal. |
| **Am fanachta** | Am le héisteacht ar gach réamhshocrú. Roghnaigh ó 1, 5, 15, 30, 45, 60, 90, 120, nó 180 nóiméad. Bailíonn amanna fanachta níos faide níos mó pacáistí agus tugann siad pictiúr níos soiléire, ach tógann siad níos faide. |
| **Coinnigh an scáileán dúisithe** | Coinníonn an taispeántóir ar siúl don scan. Coinníonn an scan féin glas dúiseachta CPU ar feadh a rite iomláin agus postálann sé fógra **Ag scanadh réamhshocruithe LoRa…**, ionas go leanann sé ag bailiú le scáileán as nó an aip sa chúlra. |

Fanann an cnaipe **Tosaigh Scan** díchumasaithe — le míniú an fáth — go dtí go bhfuil an scan in ann rith. Cúiseanna coitianta go bhfuil sé díchumasaithe:

- Níl an nód **nasctha**.
- Níl **aon réamhshocrú** roghnaithe le scanadh.
- Úsáideann an réamhshocrú roghnaithe **2.4 GHz**, nach dtacaíonn do chrua-earraí leis.

### Dul chun cinn beo

Nuair a ritheann scan, taispeánann an t-aimsiú a chéim reatha:

| Céim | Cad atá ar siúl |
|-------|------------------|
| **Scan á ullmhú** | Do chumraíocht reatha LoRa agus do phríomhchainéal a shábháil, agus ag ullmhú don scanadh. |
| **Ag athrú go \<réamhshocrú\>** | Ag athrú an nóid go dtí an chéad réamhshocrú eile le tástáil. |
| **Ag atnascadh ar \<réamhshocrú\>** | Ag athbhunú an nasc tar éis an athraithe réamhshocraithe. |
| **Ag fanacht ar \<réamhshocrú\>** | Éisteann ar an réamhshocrú reatha chun pacáistí a bhailiú, le comhaireamh síos go dtí an chéim eile. |
| **Ag anailísiú torthaí** | Pacáistí bailithe á bpróiseáil agus réamhshocruithe á rangú. |
| **Ag athchóiriú an réamhshocraithe bhaile** | Do chumraíocht bhunaidh LoRa á cur ar ais. |
| **Scan á chealú** | Tapáil tú **Stop Scan**; sábháiltear torthaí páirteacha sula gcuirtear an réamhshocrú bunaidh ar ais. |
| **Theip ar an scan: \<cúis\>** | Ní fhéadfadh an scan leanúint ar aghaidh — go minic is é an cás nár tháinig an nód ar ais laistigh de nóiméad athraithe réamhshocraithe. Sábháiltear na torthaí a bailíodh go dtí seo, agus cuirtear an réamhshocrú bunaidh ar ais go huathoibríoch. |

![Comhaireamh síos fanachta ag taispeáint an ama atá fágtha ar an réamhshocrú reatha](../../assets/screenshots/discovery_dwell_progress.png)

Má chuirtear scan isteach — dúntar an aip, nó téann an nód as láthair — cuireann an aip do réamhshocrú bunaidh agus do phríomhchainéal ar ais an chéad uair eile a athnascann sé leis an nód sin, agus insíonn sé duit go ndearna sé amhlaidh. Athnasc an nód céanna chun go dtarlaíonn sin; go dtí sin fanann an nód ar an réamhshocrú agus ar an gcainéal ar fhág an scan é.

### Torthaí a léamh

Nuair a chríochnaíonn an scan, cuireann an t-aimsiú cárta torthaí in aghaidh an réamhshocraithe ar láthair do gach réamhshocrú a tástáladh, chomh maith le hachoimre foriomlán.

![Cárta torthaí in aghaidh an réamhshocraithe le rangú agus méadrachtaí bailithe](../../assets/screenshots/discovery_preset_result.png)

Cuimsíonn méadrachtaí:

| Méadracht | Cad a insíonn sí duit |
|--------|-------------------|
| Sláinte RF | Cáilíocht iomlán an timpeallachta raidió ar an réamhshocrú sin. |
| Úsáid an chainéil | Cé chomh gnóthach is a bhí na tonnta aeir le linn na fanachta. |
| Am an aeir | Am craolta a breathnaíodh. |
| Nóid dhíreacha vs. athsheolta | Cé mhéad nód mogaill a cloisteadh go díreach agus cé mhéad tríd an athsheachadán. |
| Pacáistí olc / dúblacha | Comhaireamh pacáistí truaillithe agus athdhéanta, a léiríonn plódú nó cur isteach. |

Gnéithe breise atá ar fáil ón torthaí:

- **Stair an Scanta** — seisiúin shábháilte ar féidir leat cuairt a thabhairt orthu arís; féach nó scrios scanta a fuair tú roimhe seo.
- **Léarscáil an Aimsithe** — léarscáil de na nóid a aimsíodh le linn an scanta.
- **Easpórtáil tuarascála** — easpórtáil tuarascáil mar PDF ar Android, nó mar théacs ar ardáin eile.

Ar thógálacha **Google Play**, is féidir leis an Aimsiú achoimre AI ar an ngléas (Gemini Nano) a ghiniúint dá dtorthaí. Úsáideann tógálacha FOSS an achoimre algartamach i gcónaí, mar fágann an eagrán sin an spleáchas úinéireachta ML Kit ar lár, mar sin tugann gach tógáil léirmhíniú inléite ar an scan.

## Beacon Mogaill

Ligeann Beacon Mogaill do nóid cuireadh a thabhairt do dhaoine eile dul isteach ina mogall. Craolann nód beacon cuireadh go tréimhsiúil — ag fógairt cainéil, réigiúin agus réamhshocrú modem go roghnach — ar féidir le nóid in aice láimhe é a chloisteáil fiú sula roinneann siad cumraíocht.

Cumraigh é faoi **Socruithe → Cumraíocht modúil → Beacon Mogaill**. Ní thaispeántar an iontráil ach ar nóid a reáchtálann firmware 2.8.0 nó níos nuaí. Taispeánann sraith **Réigiún** inléite ag barr an scáileáin an réigiún a fhógraíonn an beacon: is é sin an réigiún, agus an réamhshocrú, an chéad uair eile i gcónaí a úsáideann an nód féin, mar sin ní féidir le beacon duine a chuireadh ar shocruithe nach bhfuil do nód ag rith.

- **Éist le beacons** — glac le cuireadh a chraoltar ag nóid eile.
- **Craol beacon** — fógair an mogall seo go tréimhsiúil do nóid in aice láimhe, le **Teachtaireacht** roghnach de 60 beart ar a mhéad, **Eatramh craolta** roghnaithe ó eatraimh sheasta idir 1 uair an chloig agus 72 uair an chloig, agus **Cainéal tairgthe** roghnaithe ó chainéil do nóid féin. Tá an cainéal tairgthe riachtanach, agus is é do phríomhchainéal an réamhshocrú. Thar riarachán cianda ní thairgeann an roghnóir ach an príomhchainéal.
- **Spriocanna craolta** — cá gcraoltar an beacon i ndáiríre. Tá sraith ar a laghad i gcónaí: is é an chéad cheann craoladh an bheacon féin, ní breis air. Roghnaíonn gach sraith **Cainéal** agus **Réamhshocrú craolta**. Cuireann **Cuir sprioc leis** sraith leis, agus scriosann **Bain sprioc** ceann — tá an sraith dheireanach á cur in ionad le réamhshocrú nua in ionad an liosta a fhágáil folamh.

Cuireann dhá choinníoll bac ar shocrú an bheacon:

- **Níl réigiún socraithe ar an nód.** Ní thaispeánann an scáileán ach *Socraigh réigiún do ghléis sula socraíonn tú beacon.* Socraigh an réigiún ar **Socruithe → LoRa** ar dtús.
- **Úsáideann an nód socruithe LoRa saincheaptha.** Fógraíonn beacon réamhshocrú modem chun go gcuirfidh daoine eile isteach air, mar sin níl réamhshocrú caighdeánach ag nód a bhfuil **Úsáid réamhshocraithe** as aige. Sa staid sin is féidir **Craol beacon** a mhúchadh ach ní féidir é a chasadh air, agus tá na socruithe craolta inléite amháin. Ní dhéanann sé dochar d'éisteacht le beacons.

Taispeántar cuireadh a fhaightear mar chártaí **Cuireadh an mhogaill** ar scáileán an Aimsithe. Taispeánann gach cárta teachtaireacht an tseoltóra chomh maith leis an gcainéal tairgthe, an réigiún, an réamhshocrú, agus cáilíocht an chomhartha, leis na gníomhartha seo:

- **Glac páirt** — athraigh go dtí an cainéal agus an réamhshocrú tairgthe (athchumraíonn sé an nód agus athtosaíonn sé). Nuair a mheaitseálann an tairiscint do shliotán minicíochta reatha, cuireann gníomh **Cuir cainéal leis** é gan athtosú.
- **Aimsigh** — síol scan Aimsithe leis an réamhshocrú tairgthe ionas gur féidir leat an mogall sin a fhéachaint sula nglacann tú páirt ann (ní thaispeántar ach nuair a thairgeann an beacon réamhshocrú).
- **Diúltaigh** — déan neamhaird den chuireadh.

Taispeántar cainéil a fhógraíonn beacons freisin i socrú an scanta mar **Cainéil beacon** — roghnaigh ceann chun é a chur san áireamh mar sprioc scanta.

Ní thaispeántar cuireadh chuig mogall a bhfuil do nód ar siúl cheana ann: gan cárta, gan fógra, agus gan iontráil **Cainéil beacon**. Measann cainéal gur cainéal atá agat cheana ach amháin nuair a mheaitseálann a ainm agus a eochair araon le cainéal ar do nód — tá an t-ainm céanna le heochair dhifriúil ina mogall difriúil, mar sin sroicheann an cuireadh sin tú fós.

## Iniúchadh láimhe

Tá na huirlisí seo ar fáil ag am ar bith ó scáileáin liosta nód agus mionsonraí nóid. Úsáid iad chun conairí sonracha a scrúdú agus pictiúr topology a thógáil, in éineacht le scan iomlán nó in ionad scan.

### Conair trace

Nochtann conair trace an conair cruinn a leanann teachtaireacht ó do nód go nód eile ar bith ar an mogall, rud a dhéanann é an chéad uirlis le húsáid nuair a dhífhabhtaíonn tú fadhbanna nascachta.

#### Conair trace a rith

1. Téigh go **Nóid** agus tapáil an nód ar mian leat a rianú.
2. Ar scáileán mionsonraí an nóid, faigh **Conair Trace** sa rannóg **Telemetry** agus tapáil a cnaipe iarratais. Nuair a shroicheann toradh, osclaíonn an dara cnaipe ar an tsraith chéanna logáil na conaire trace, áit a liostaítear gach hop lena cháilíocht comhartha.

#### Torthaí a léamh

Is cosúil le seo toradh conair trace:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Is hop athsheachadáin amháin é gach líne `⇊` idir dhá nód, agus is í an SNR ar an líne sin cáilíocht an ché sin amháin. Cuireann an aip dath air i gcoinne urlár díchódaithe an réamhshocraithe in úsáid, ní uimhir shocraithe: glas os cionn an urláir, buí laistigh de 5.5 dB faoi, oráiste laistigh de 7.5 dB, agus dearg thar sin. Is é an t-urlár −7.5 dB ar Short Fast, agus feabhsaíonn sé 2.5 dB don chéim fhachtóir scaipthe, mar sin is é −17.5 dB ar Long Fast — léitear an SNR céanna difriúil ar réamhshocruithe difriúla. Féach [Méadar Comhartha](signal-meter). Cuireann iarratas a fhaigheann freagra freisin dara bloc leis faoi **Conair ar a ais chugainn:**.

| Cad atá le lorg | Cad a chiallaíonn sé |
|------------------|---------------|
| Taispeánann gach hop SNR Maith (glas) | Conair shláintiúil — sreabhann teachtaireachtaí go hiontaofa |
| Taispeánann hop amháin SNR lag (oráiste nó dearg) | Nasc lag — tá an ché athsheachadáin seo leochaileach |
| Go leor hop (4+) | Conair fhada — smaoinigh ar nód a athshuíomh chun í a ghearradh |
| Conair difriúil ar athrialach | Tá an mogall ag oiriúnú — tá iliomad bealaí ann, comhartha athléimneachta |

Rith conair trace arís agus arís eile thar cúpla nóiméad, agus fan an fuacht 10 soicind idir iarratais. Má athraíonn an conair, tá bealaí breise ag do mhogall, comhartha de líonra maith nasctha. Taispeánann athsheachadán nár thaifead é féin sa chonair mar **Hop anaithnid**.

#### Fabhtcheartú le Conair Trace

- **Gan Freagra** — ní bhfuair an conair trace aon rud ar ais. B'fhéidir go bhfuil an sprioc as líne, as raon, nó ar chainéal difriúil. Seiceáil go roinneann an dá nód ar a laghad cainéal amháin leis an eochair criptiúcháin chéanna.
- **Teorainn ráta** — dhiúltaigh do nód don iarratas toisc go seolann sé conair trace amháin gach 10 soicind. Comhaireann fáinne ar an gcnaipe conair trace síos go dtí an chéad cheann eile a cheadaítear.
- **Am amach ar an gconair trace** — b'fhéidir go bhfuil an conair ró-fhada (sáraíonn sí teorainn an hop) nó go bhfuil nód athsheachadáin plódaithe. Bain triail as teorainn an hop a mhéadú i **Socruithe → LoRa**.
- **Ní féidir léarscáil na conaire trace a thaispeáint toisc nach bhfuil faisnéis suímh ag an nód tosaigh nó sprice** — rianaíodh an conair, ach níor roinn ceann amháin de riamh suíomh.
- **Conairí neamhshiméadracha** — is féidir go leanfadh conair trace ó A→B conair difriúil ó B→A. Tá sé seo gnáth — ní bhíonn scaipeadh raidió i gcónaí siméadrach.

### Eolas Comharsan

Ligeann an modúl Eolas Comharsan do gach nód liosta a chraoladh de na nóid ar féidir leis iad a **chloisteáil go díreach** (hop aonair). Nuair a roinneann go leor nóid a liostaí comharsan, is féidir leat léarscáil topology an mhogaill ar fad a thógáil.

#### Eolas Comharsan a chumasú

1. Téigh go **Socruithe → Cumraíocht modúil → Eolas Comharsan**.
2. Cumasaigh an modúl.
3. Socraigh **Eatramh nuashonraithe**. Glacann an aip leis an rud a chlóscríobhann tú; cuireann an firmware a íosmhéid féin i bhfeidhm agus athshocraíonn sé luach atá faoi.
4. Cas ar **Seol thar LoRa**. Gan é sin, téann liosta do chomharsan go MQTT agus go dtí an aip seo amháin, riamh thar an aer.

Nuair a bhíonn sé cumasaithe agus ag seoladh thar LoRa, craolann do nód a liosta comharsan go tréimhsiúil. Déanann nóid eile a bhfuil Eolas Comharsan cumasaithe acu an rud céanna.

#### Sonraí comharsan a fheiceáil

- Oscail scáileán mionsonraí nóid agus faigh **Eolas Comharsan** sa rannóg **Telemetry**. Nochtar an líne a luaithe a fhaigheann an aip liosta comharsan an nóid sin, nó fad a bhíonn modúl Eolas Comharsan ar siúl do do nód nasctha. Iarrann a cnaipe iarratais liosta úr ón nód, agus ní thaispeántar é ach fad a bhíonn an modúl ar siúl ag do nód nasctha, mar scaoileann an firmware eolas comharsan ar nód a bhfuil sé múchta air. Osclaíonn a cnaipe logála [logáil Eolas Comharsan](node-metrics#eolas-comharsan) an nóid.
- Taispeánann gach iontráil comharsan an nód a cloisteadh go díreach agus a cháilíocht comhartha.
- Déan sonraí comharsan ó go leor nód a chur le chéile chun topology iomlán an mhogaill a thuiscint.

> ℹ️ **Nóta:** Méadaíonn Eolas Comharsan úsáid an aeir mar craolann gach nód cumasaithe a liosta comharsan go tréimhsiúil. Ní ghlacann an firmware le heatramh níos giorra ná 14400 soicind (4 uair an chloig) ar an gcúis seo; ar mhogaill ghnóthacha, fág ag an réamhshocrú 21600 soicind é nó méadaigh níos mó é.

### Liosta na nód mar uirlis aimsithe

Déanann scagadh agus sórtáil liosta na nód uirlis aimsithe dá cuid féin de.

#### Nóid nua a aimsiú

- Sórtáil de réir **Chuala go deireanach** chun na nóid is déanaí gníomhach ag barr an liosta a fheiceáil.
- Cumasaigh **Cuir san áireamh anaithnid** chun nóid a fheiceáil a tháinig chun cinn ar an mogall ach nár sheol faisnéis úsáideora fós — is minic gur nóid nuacumhachtaithe iad seo.

#### Nascacht a mheas

- Sórtáil de réir **Hops amach** chun na nóid atá inrochtana go díreach (0 hop) a fheiceáil i gcoinne na n-athsheolta.
- Sórtáil de réir **Fad** chun nóid in aice láimhe a aimsiú agus a fhíorú go bhfuil siad inrochtana.
- Bain úsáid as **Eisiamh MQTT** chun díriú ar nóid a bhfuil rochtain orthu thar LoRa (ní tríd an droichead idirlín).

#### Iniúchadh bonneagair

- Díchumasaigh **Eisiamh bonneagar** chun nóid Ródaire, Ródaire Déanach agus Bonn Cliant a fheiceáil.
- Seiceáil a gcáilíocht comhartha agus na hamanna deireanacha a cloisteadh chun a fhíorú go bhfuil do nóid bonneagair sláintiúil.

Féach [Nóid](nodes) le haghaidh mionsonraí iomlána ar roghanna scagtha agus sórtála.

## Leideanna le haghaidh iniúchta an mhogaill

- **Tosaigh le conair trace** — tugann sé faisnéis láithreach, in-ghníomhaithe faoi chonair shonrach.
- **Cumasaigh Eolas Comharsan ar phríomhnóid** — go háirithe ródairí, chun pictiúr den chnámh droma a thógáil.
- **Seiceáil an léarscáil** — cuidíonn suímh nóid ar an [Léarscáil](map-and-waypoints) i dteannta sonraí comhartha leat a thuiscint cén fáth go bhfuil naisc áirithe láidre agus cinn eile lag.
- **Déan comparáid ar an gcomhartha thar am** — úsáid treoir an [Mhéadair Comhartha](signal-meter) chun luachanna SNR agus RSSI a léirmhíniú i gceart.

## Ábhair ghaolmhara

- [Nóid](nodes) — liosta na nód a líonann na scanta seo
- [Léarscáil & Pointí Bealaigh](map-and-waypoints) — nóid aimsithe a fheiceáil de réir suímh
- [Méadar Comhartha](signal-meter) — an SNR agus an RSSI a thuairiscíonn scan a léirmhíniú
- [Socruithe — Modúil & Riarachán](settings-module-admin) — modúil Beacon Mogaill agus Eolas Comharsan a chumrú
- [Teachtaireachtaí & Cainéil](messages-and-channels) — bain páirt i mogall a fuair tú agus tosaigh ag comhrá
