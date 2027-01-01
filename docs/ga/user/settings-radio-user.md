---
title: Socruithe — Gléas & Úsáideoir
parent: Treoir Úsáideora
nav_order: 7
last_updated: 2026-12-18
description: Configure your node hardware, LoRa presets, user profile, position sharing, power management, and security.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Socruithe — Gléas & Úsáideoir

Cumraigh aitheantas úsáideora do nóid, an réigiún agus paraiméadair LoRa, iompar suímh agus cumhachta, nascacht líonra agus Bluetooth, agus socruithe slándála.

## Conas a oibríonn na scáileáin seo

Tá gach rud anseo ar scáileán **Socruithe**. Tá **Úsáideoir**, **LoRa**, **Cainéil** agus **Slándáil** liostaithe ansin go díreach, faoi **Cumraíocht**. Tá **Gléas**, **Suíomh**, **Cumhacht**, **Líonra**, **Taispeáint** agus **Bluetooth** leibhéal níos faide síos, faoi **Socruithe → Cumraíocht gléis**. Ní thaispeántar **Líonra** ach ar nóid a bhfuil Wi-Fi nó Ethernet acu, agus ní thaispeántar **Bluetooth** ach ar nóid a bhfuil Bluetooth acu.

Aimsíonn an réimse **Cuardaigh socruithe** ag barr scáileán **Socruithe** socrú de réir a ainm, a thuairisce, nó téarma gaolmhar cosúil le *ttl* do **Teorainn Hop**. Nuair a roghnaíonn tú toradh, osclaítear an scáileán a shealbhaíonn an socrú, scrollaítear go dtí é, agus aibhsítear ar feadh nóiméid é. Nuair a riaraíonn tú nód cianda, fágtar socruithe aip an fhóin seo as na torthaí.

Gan nód nasctha, osclaíonn na scáileáin fós agus taispeánann siad na socruithe a léadh go deireanach ó do nód féin, faoin líne *Ceangail le gléas chun na socruithe seo a athrú.* Bíonn na rialuithe díchumasaithe go dtí go nascann nód.

Úsáideann socruithe rialuithe caighdeánacha sainroghanna — liostaí anuas, scoránaithe agus sleamhnáin:

| Rialú | Scáileán |
|---------|------------|
| Liosta anuas | ![Socrú liosta anuas, leathnaithe chun a liosta roghanna a thaispeáint](../../assets/screenshots/settings_dropdown.png) |
| Scoránaí | ![Socrú scoránaí sa staid ar siúl](../../assets/screenshots/settings_switch.png) |
| Sleamhnán | ![Socrú sleamhnáin lena luach uimhriúil reatha ar taispeáint](../../assets/screenshots/settings_slider.png) |

## Socruithe úsáideora

### Próifíl an úsáideora

Ar **Socruithe → Úsáideoir**. Taispeánann an scáileán freisin an **ID Nóid** agus an **Samhail crua-earraí** a bhfuil léamh amháin orthu.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Raidióeachtrach ceadúnaithe (Ham) | Cas air má tá ceadúnas raidió eachtraigh agat. Cuirtear casadh air taobh thiar de bhosca deimhnithe, mar baintear eochracha criptiúcháin an chainéil sa mhodh ceadúnaithe agus seoltar gach trácht mar théacs soléite. Ar firmware a shíníonn pacáistí, cuireann an achoimre leis go gceanglaíonn NodeInfo sínithe d'ainm glaoch le heochair do nóid gan fianaise go bhfuil ceadúnas agat, agus go mbraitheann sínithe athruithe ach nach ndéanann sé trácht príobháideach ná nach stopann sé athchraoladh. Ar do nód féin athlipéadaíonn sé ansin **Ainm Fada** mar **Ainm glaoch** (suas le 7 carachtar) agus cuireann sé **Ainm Fada** ar leith, roghnach, a cheangaltar leis an ainm glaoch. Le riaradh cianda fanann an réimse mar **Ainm Fada** | As |
| Ainm Fada | An t-ainm a chraolann do nód. Suas le 24 beart ar firmware 2.8 nó níos nuaí, agus 39 ar fhirmware níos sine. Chun nód eile a athainmniú ar an ngléas seo amháin, féach [Ainmneacha taispeána](nodes#ainmneacha-taispeána) | Socraithe ag an bhfirmware |
| Gearrainm | Suas le ceithre charachtar | Socraithe ag an bhfirmware |
| Teachtaireacht Stádais | Stádas gearr saor-téacs poiblí a thaispeánann nóid eile in aice le do nód, suas le 80 beart, glanta leis an **✕** sa réimse. Craolann an nód chuig an mogall é nuair a athraíonn tú é agus arís gach 12 uair an chloig. Teastaíonn firmware 2.7.20 nó níos nuaí uaidh, agus níl sé ann murach sin | Folamh |
| Ní féidir teachtaireacht a chur chuige | Marcálann sé an nód mar nód nach ndéantar faireachán air nó bonneagar, nód nár cheart duine ar bith teachtaireacht a chur chuige. Taispeánann an aip seo le deilbhín ar liosta na nód é. Teastaíonn firmware 2.6.9 nó níos nuaí chun é a athrú | As |

### Athruithe a chur i bhfeidhm

Taispeántar an fóota cibé uair a athraíonn tú rud ar bith. Caitheann **Díbir** an t-athrú amach, agus scríobhann an cnaipe eile chuig an nód é: léitear **Sábháil & atosaigh** ar na scáileáin a chuireann an firmware i bhfeidhm le hathtosú — Suíomh, Líonra, Bluetooth, Slándáil, agus formhór scáileán na modúl — agus **Sábháil** i ngach áit eile.

Sábhálann an teachtaireacht stádais leis an **Sábháil** céanna, ach ní athtosaíonn sé an nód riamh — agus, cosúil leis an gcuid eile den scáileán seo, is féidir é a chur in eagar ar nód cianda a riaraíonn tú. Do do nód féin tá gearrbhealach ann fad a bhíonn sé nasctha: brúigh agus coinnigh do nód sa [liosta nód](nodes.md) agus roghnaigh **Nuashonraigh stádas**. Níl gearrbhealach ag firmware níos sine ná ag nód nach bhfuil nasctha — is é an réimse féin an bealach isteach fós.

## Cumraíocht gléis

Ar **Socruithe → Cumraíocht gléis → Gléas**. Socraíonn na socruithe seo ról an nóid ar an mogall agus iompar crua-earraí áitiúil.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| GPIO cnaipe / GPIO buzzer | Ardchéim: cé na bioráin a nascaitear leis an gcnaipe úsáideora agus leis an mbuzzer PWM | 0 (réamhshocrú an bhoird) |
| Ról an Ghléis | Iompar an nóid: **Cliant**, **Cliant Balbh**, **Cliant Folaithe**, **Bonn Cliant**, **Ródaire**, **Ródaire Déanach**, **Rianaire**, **Braiteoir**, **TAK**, **Rianaire TAK**, nó **Caillte agus Aimsithe**. Tá cur síos ar an ról roghnaithe faoin réimse. Nuair a roghnaíonn tú **Ródaire** nó **Ródaire Déanach** osclaítear bosca ina ndeimhníonn tú gur léigh tú treoir ról an ghléis sula ngníomhachtaítear **Glac leis** | Cliant |
| Díchumasaigh splanc LED an bhuailte | Rialaíonn sé an LED stádais a splancann. Cé go ndeir an lipéad é, bíonn an scoránaí ar siúl nuair a splancann an LED | Ar (splancann an LED) |
| Tapáil dhúbailte mar chnaipe | Treoraigh tapáil dhúbailte ar luasmhéadar tacaithe mar chnaipe a bhrú | As |
| Eatramh craolta faisnéise nóid | Cé chomh minic is a fhógraíonn an nód é féin arís. Liosta anuas de eatraimh seasta: **Gan socrú**, ansin 3 go 72 uair an chloig | 3 uair an chloig |
| Mód athchraolta | Na pacáistí a athsheolann an nód: **Gach ceann**, **Gach ceann gan díchódú**, **Áitiúil Amháin**, **Eolach Amháin**, **Níl ceann**, nó **Portnumbair Croí Amháin**. Tá cur síos ar an mód roghnaithe faoin réimse. Ní cheadaítear **Níl ceann** le róil Ródaire | Gach ceann |
| Crios ama | Teaghrán crios ama POSIX do dhátaí ar scáileán an nóid agus ina logáil. Líonann **Úsáid crios ama an ghléis seo** é ón bhfón nó ón ríomhaire a reáchtálann an aip, agus glanann an **✕** é | Folamh |
| Triple Click Ad Hoc Ping | Seol suíomh ar an bpríomhchainéal nuair a bhrúitear cnaipe an úsáideora trí huaire | Ar |

## Cumraíocht LoRa

Ar **Socruithe → LoRa**. Socraíonn na socruithe seo cá agus conas a chraolann an nód. Tá Réigiún, réamhshocrú agus na socruithe modem de láimh ar chárta **Roghanna**. Tá an chuid eile ar **Ardchéim**.

> ⚠️ **Tábhachtach:** Má oibríonn tú gan an réigiún ceart, féadfaidh sé rialacháin raidió áitiúla a sárú. Féach an [treoir cumraíochta réigiúin](https://meshtastic.org/docs/getting-started/initial-config) ar meshtastic.org le haghaidh sonraí.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Leithead bhanda (kHz) | Mód láimhe amháin: leithead bhanda an chainéil in kHz, clóscríofa isteach go díreach. Ar réigiún 2.4 GHz cuireann an aip liosta de na leithead bhanda a thacaíonn do nód ort ina ionad, agus **Réamhshocrú (812.5 kHz)** ag a bharr. Taispeánann luach stóráilte nach bhfuil ar an liosta sin mar *Gan tacaíocht* agus cuireann sé cosc ar shábháil go dtí go roghnaíonn tú ceann a dtacaítear leis | Ó réamhshocrú |
| Ráta Códaithe | Mód láimhe amháin: 5 go 8, denominator 4/n. Costas aeir níos mó ar níos mó athshláinte | Ó réamhshocrú |
| Sárú Ráta Códaithe | Mód réamhshocraithe amháin, firmware 2.7.18 nó níos nuaí: ardaíonn sé ráta códaithe an réamhshocraithe chun níos mó ceartúcháin earráidí, agus coinníonn sé a leithead bhanda agus a fhachtóir scaipthe. Tairgtear rátaí atá níos airde ná ráta an réamhshocraithe féin amháin, agus níl aon cheann ag réamhshocrú atá ag 4/8 cheana féin. Oibríonn nóid ar an réamhshocrú céanna fós lena chéile, ach tógann gach pacáiste níos faide ar an aer agus úsáideann sé níos mó den timthriall dualgais. Má athraíonn tú go réamhshocrú a shásaíonn an sárú cheana féin, athshocraítear é go réamhshocrú an réamhshocraithe | Réamhshocrú an réamhshocraithe |
| Sárú minicíochta | Déanann sé neamhshuim den mhinicíocht oibriúcháin ríomhtha go hiomlán, i MHz. Ní aistríonn sé an luach ríomhtha. Nuair a bhíonn sé 0 taispeánann an réimse an mhinicíocht ríomhtha agus **Uathoibríoch** in aice leis | 0 (úsáid an ríomhtha) |
| Sliotán minicíochta | Cén sliotán laistigh de bhanda an réigiúin a úsáidtear. Ag 0 roghnaíonn an réigiún an sliotán, de ghnáth ó ainm an phríomhchainéil, agus taispeánann an réimse an sliotán sin agus **Uathoibríoch** in aice leis | 0 (uathoibríoch) |
| Teorainn Hop | Cé mhéad uair is féidir teachtaireacht a athdhéanamh sula stopann sí de bheith á seachadadh, 0 go 7 | 3 |
| Neamhaird ar MQTT | Scrios pacáistí a tháinig ó MQTT seachas thar an aer. Casann an firmware air duit aon uair a shocraíonn tú réigiún a bhfuil teorainn timthriall dualgais aige — banda na hEorpa, an Téalainn, agus Ukraine 433 | As, go dtí go socraíonn tú réigiún a bhfuil teorainn timthriall dualgais aige |
| OK do MQTT | Ceadaigh do phacáistí a sheoladh ar aghaidh chuig MQTT ag geataí | As |
| Sáraigh an timthriall dualgais | Déanann sé neamhshuim de theorainn timthriall dualgais an réigiúin. Neamhdhleathach i bhformhór na réigiún; cas air amháin áit a bhfuil do cheadúnas ag ceadú é | As |
| Lucht gaoithe PA díchumasaithe | Múch lucht gaoithe an chumhachtmhéadaitheora. Ní thaispeántar ach ar chrua-earraí a bhfuil ceann acu aige | As |
| Réamhshocruithe | Trádáil luais agus raon, liostaithe faoin ainm iomlán mar **Raon Fada - Tapa**. Féach [Réamhshocruithe modem](#réamhshocruithe-modem) | Long Fast. Nuair a shocraítear nód ar firmware 2.8 nó níos nuaí don réigiún na Stát Aontaithe den chéad uair, roghnaíonn an aip Long Turbo |
| Réigiún | Réigiún rialála do bhandaí minicíochta. Caithfidh tú é seo a shocrú sula gcraoltar. Ar firmware 2.8 nó níos nuaí, cruthaíonn an chéad réigiún a shocraítear eochair aitheantais an nóid agus tugann sé uimhir nóid nua dó | Gan socrú (caithfear cumrú) |
| Gnóchan athghlactha RX | Gnóchan breise glactha ar raidió SX126x; costas beagán srutha | Ar |
| Fachtóir scaipthe | Mód láimhe amháin: 5 go 12. Níos airde scaipeann sé níos faide ach níos moille. Ar raidió SX127x (RF95) ní ghlacann an firmware le 5 nó 6 agus úsáideann sé 11 ina ionad | Ó réamhshocrú |
| Craoladh ar cumas | Má mhúchann tú é seo déanann sé an nód d'fhaighteoir amháin | Ar |
| Cumhacht craolta | I dBm. Úsáideann 0 an chumhacht is airde atá dleathach don réigiún, rud a oireann do fhormhór na nód | 0 (uasmhéid an réigiúin) |
| Mód trédhearcach | Déanann sé an nód ina mhodem LoRa amh do chlár eile mar meshtasticd. Iarrann an aip deimhniú sula gcasann tú air, mar stopann teachtaireacht, suímh, nuashonruithe nóid agus riaradh cianda ag obair ón aip fad a bhíonn sé ar siúl. Ní fhéadfaidh tú é a athrú ach ar an nód a bhfuil tú nasctha leis; taispeánann nód cianda a bhfuil sé air é mar léamh amháin, mar ní shroicheann riaradh cianda nód sa mhód trédhearcach. Déanann firmware nach dtacaíonn leis an socrú a neamhaird, agus deir an sábháil é | As. Féach [Mód trédhearcach](connections#mód-trédhearcach) |
| Úsáid réamhshocrú | Múch é chun **Fachtóir scaipthe**, **Ráta códaithe** agus **Leithead bhanda** a shocrú de láimh in ionad iad a thógáil ón réamhshocrú modem | Ar |

Tá liosta na réamhshocruithe scagtha freisin de réir an mhéid a cheadaíonn dlí do do réigiún, mar sin ní thaispeántar réamhshocrú a bhfuil cead aige i réigiún amháin i réigiún eile. Dá bhrí sin, féadfaidh réigiún a athrú do réamhshocrú reatha a dhéanamh neamhdhleathach — deisíonn an aip é duit, ag athrú go réamhshocrú réigiúin féin in ionad socrú nach bhfuil in úsáid a fhágáil ann. Scagtar liosta na réigiún féin de réir an bhfuil firmware tacaíocht aige dóibh, mar sin ní thaispeántar na réigiúin a cuireadh le 2.8 ach ar 2.8 nó níos nuaí, chomh maith leis an réigiún atá socraithe ar an nód cheana féin.

Is réigiúin leithdháiltí raidió ceadúnaithe é cuid acu a bhfuil réamhshocruithe acu nach féidir ach le hoibritheoirí ceadúnaithe iad a úsáid. Ar firmware 2.8 nó níos nuaí tá an aip ar an eolas faoi na réigiúin sin, agus liathaíonn sé liosta iomlán na **Réamhshocruithe** go dtí go gcasann tú **Raidió eachtrach ceadúnaithe (Ham)** ar an nód a bhfuil tú ag cumrú dó; deir an téacs faoin réimse é sin fad a bhíonn sé liath.

### Réamhshocruithe modem

Teastaíonn firmware 2.8 nó níos nuaí ó na réamhshocruithe Lite, Narrow, Medium Turbo agus Tiny — ní thaispeánann an aip iad ar nóid níos sine.

Úsáideann an tábla seo na gearrainmeanna. Litrítear gach ceann amach sa liosta anuas **Réamhshocruithe**, mar shampla **Raon Fada - Tapa**, **Raon Gearr - Turbo** agus **Lite - Mall**.

Tá luachanna **Teorainn SNR** diúltach d'aon ghnó. Is féidir le LoRa comharthaí a dhíchódú *faoi* urlár an torainn, mar sin ciallaíonn teorainn níos diúltaí go dtacaíonn an réamhshocrú le comhartha níos laige, níos torannaí (raon níos mó). Féach [Conas a oibríonn an Méadar Comhartha](signal-meter) le haghaidh míniúchán iomlán.

| Réamhshocrú | Raon | Luas | Teorainn SNR | Is fearr le haghaidh |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21.9 kbps | −7.5 dB | Uirbeach dlúth le radharc díreach; feidhmchláir mhóra sonraí |
| Short Fast | ~3 km | 10.9 kbps | −7.5 dB | Comharsanachtaí uirbeacha; foirgnimh laistigh de chúpla bloc |
| Short Slow | ~5 km | 6.25 kbps | −10 dB | Raon gearr bruachbhailte; dlús measartha foirgneamh |
| Medium Fast | ~5 km | 3.52 kbps | −12.5 dB | Ceantair bhruachbhailte; dlús measartha foirgneamh |
| Medium Slow | ~8 km | 1.95 kbps | −15 dB | Bruachbhailte/tuaithe; raon measartha le luas níos moille |
| Long Turbo | ~10 km | 1.34 kbps | −17.5 dB | Raon cosúil le Long Fast ach le leithead bhanda 500 kHz; trufail níos tapúla |
| Long Fast | ~10 km | 1.1 kbps | −17.5 dB | **Úsáid ghinearálta (réamhshocrú)** — raon agus luas cothromaithe |
| Long Moderate | ~20 km | 0.34 kbps | −17.5 dB | Tuaithe le tír-raon éigin; úsáid uaireanta |
| Lite Fast | ~5 km | 1.76 kbps | −12.5 dB | Banda SRD 866 MHz na hEorpa (leithead bhanda 125 kHz); comparáideach le Medium Fast |
| Lite Slow | ~10 km | 0.98 kbps | −15 dB | Banda SRD 866 MHz na hEorpa (leithead bhanda 125 kHz); comparáideach le Long Fast |
| Narrow Fast | ~5 km | 2.28 kbps | −7.5 dB | Banda 868 MHz na hEorpa (leithead bhanda 62.5 kHz); seachnaíonn sé cur isteach ó ghléasanna eile |
| Narrow Slow | ~10 km | 1.30 kbps | −10 dB | Banda 868 MHz na hEorpa (leithead bhanda 62.5 kHz); comparáideach le Long Fast |
| Medium Turbo | ~5 km | 7.0 kbps | −12.5 dB | Cosúil le Medium Fast ach le leithead bhanda 500 kHz; ní dleathach i ngach réigiún. Teastaíonn firmware 2.8 nó níos nuaí uaidh |
| Tiny Fast | ~10 km | 0.68 kbps | −7.5 dB | Bandaí ceadúnaithe a theorannaíonn an leithead bhanda a thógtar; úsáideann na réamhshocruithe seo 15.6 kHz. Teastaíonn firmware 2.8 nó níos nuaí uathu, raidió SX126x nó SX127x, agus TCXO de ±5 ppm nó níos fearr |
| Tiny Slow | ~20 km | 0.33 kbps | −10 dB | Na srianta bandaí céanna is atá ag Tiny Fast, raon níos faide. Na riachtanais firmware, nód agus TCXO céanna |
| Long Slow | ~30 km | 0.18 kbps | −20 dB | Díchosúil. Fós inroghnaithe, ach féadfar é a bhaint i scaoileadh firmware amach anseo |
| Very Long Slow | ~40+ km | 0.09 kbps | −20 dB | Díchosúil. Ní thacaíonn firmware 2.6.5 agus níos nuaí leis a thuilleadh |

#### Réamhshocrú modem a roghnú

Rialaíonn an réamhshocrú modem an trádáil bhunúsach idir **raon** agus **ráta sonraí**:

- **Réamhshocruithe níos moille** úsáideann siad níos mó scaipthe, rud a fhágann go ndíchódaítear comharthaí ag leibhéil comhartha níos laige (teorainn SNR níos ísle). Ciallaíonn sé sin raon níos faide ach beart níos lú sa soicind.
- **Réamhshocruithe níos tapúla** pacálann siad níos mó sonraí i ngach craoladh ach teastaíonn comhartha níos láidre uathu le go ndíchódófaí iad.

**Treoir phraiticiúil:**

- **Mogall uirbeach (go leor nód, gearrfhad):** Úsáid **Long Fast** (réamhshocrú) nó **Short Fast**. Ciallaíonn luas níos airde níos lú brúdh ar an aer nuair a roinneann go leor nód an cainéal.
- **Mogall tuaithe/tanaí (nóid bheaga, fad mór):** Úsáid **Long Moderate**. Tá raon níos tábhachtaí ná luas nuair a bhíonn nóid i bhfad óna chéile.
- **Comhlíonadh rialacháin 866/868 MHz na hEorpa:** Úsáid **Lite Fast**, **Lite Slow**, **Narrow Fast** nó **Narrow Slow** — tá siad optamaithe do bhandaí SRD/868 MHz na hEorpa le leithead bhanda níos caoile.
- **Naisc bhonneagair sheasta:** Úsáid **Short Turbo** nó **Long Turbo** le haghaidh naisc phointe-go-pointe ded le antanna maithe agus radharc díreach.
- **Timpeallachtaí measctha:** Fan le **Long Fast** — is é réamhshocrú an phobail é agus cinntíonn sé comhoiriúnacht le daoine eile i do cheantar.

Caithfidh gach nód ar an bpríomhchainéal an réamhshocrú modem céanna a úsáid. Ní féidir le nóid a bhfuil réamhshocruithe mí-mheaitseálta acu cumarsáid a dhéanamh fiú má roinneann siad an mhinicíocht agus an eochair chriptiúcháin chéanna.

Glacann na meastacháin raoin sa tábla [Réamhshocruithe modem](#réamhshocruithe-modem) leis an tír réidh agus antanna measartha. Méadaíonn buntáiste airde (cnoc, díon) raon éifeachtach go mór. Is minic a bhíonn Ródaire cuí le Long Fast níos fearr ná nód ar leibhéal na talún le Long Slow.

## Cumraíocht taispeána

Ar **Socruithe → Cumraíocht gléis → Taispeáint**. Rialaíonn siad **scáileán an nóid féin**, ní scáileán na haipe.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Clog 12 uair | Taispeáin clog an nóid mar 12 uair seachas 24 uair | As |
| Cuir aghaidh ar an tuaisceart i gcónaí | Ní thaispeántar ach do nód ar firmware níos sine ná 2.7.1, nó fad a bhíonn an socrú fós ar siúl. Déanann firmware 2.7.1 agus níos nuaí neamhshuim de: roghnaítear stíl an chompáis ar an nód, ina roghchlár **Compás** | As |
| Ceann bunúsach trom | Tarraing téacs ceann an scáileáin i gcló trom | As |
| Eatramh carúsála | Cé chomh minic is a bhogann an nód go dtí a scáileán eile ar a shon féin: **Gan socrú** (riamh), nó 15 soicind go 15 nóiméad | Gan socrú |
| Treoshuíomh compáis | Fritháireamh rothlaithe don rós compáis: **0°**, **90°**, **180°** nó **270°**, gach ceann acu le athróg **Inbhéartaithe** | 0° |
| Mód taispeána | Leagan amach an scáileáin: **Leagan amach scáileáin 128x64 réamhshocraithe**, **Optamaithe do thaispeántóirí 2 dhath**, **Barra uachtair inbhéartaithe do thaispeántóirí 2 dhath**, nó **Taispeántóirí TFT lán-dathúla** | Réamhshocrú, nó dath ar nóid a bhfuil scáileán datha acu |
| Aonaid taispeána | **Méadrach** nó **Impiriúil** ar scáileán an nóid | Méadrach |
| Cas an scáileán | Cas an taispeántóir le haghaidh suiteála inbhéartaithe | As |
| Ainmneacha fada nóide | Taispeáin ainmneacha iomlána nóid ar scáileán an nóid in ionad gearrainmeanna. Taispeántar do firmware 2.7.13 agus níos déanaí | As |
| Burbáin teachtaireachta | Tarraing teachtaireachtaí ar scáileán an nóid mar bhurbáin. Taispeántar do firmware 2.7.19 agus níos déanaí | Ar scáileán datha 200 picteilíní nó níos mó, eile As |
| Cineál OLED | Sárú ar bhrath uathoibríoch OLED: **Brath go huathoibríoch**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128**, nó **SH1107 Rothlaithe** | Brath go huathoibríoch |
| Scáileán ar siúl ar feadh | Cé chomh fada agus a fhanann an taispeántóir lasta tar éis brú cnaipe nó teachtaireacht a fháil: 15 soicind go uair an chloig, nó **Ar siúl i gcónaí** | 10 nóiméad |
| Dúisigh an scáileán le tapáil nó gluaiseacht | Lasann an scáileán nuair a thapáiltear nó a bogtar an nód. Teastaíonn luasmhéadar uaidh | As |

## Cumraíocht suímh

Ar **Socruithe → Cumraíocht gléis → Suíomh**. Socraíonn na socruithe seo cá dtagann suíomh an nóid agus cé chomh minic is a roinntear é.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Eatramh craolta | An fad is faide a théann an nód gan a shuíomh a chraoladh: **Gan socrú**, nó 1 nóiméad go 72 uair an chloig | 1 uair an chloig |
| Suíomh seasta | Craol **Domhanleithead**, **Fadlíne** agus **Airde** a iontráladh de láimh in ionad seasamh beo GPS. **Socraigh ó shuíomh an ghléis seo** líonann iad ón bhfón nó ón mbrabhsálaí a reáchtálann an aip. Ar Android, nuair nach bhfuil rochtain bheacht ar shuíomh ag an aip, iarrann sí é ar dtús, agus roghnaíonn tú beacht nó neasach. Oibríonn an cnaipe a shocraíonn an suíomh seasta ó do shuíomh ar ríomhairí anois freisin. | As |
| GPIO cumasaithe GPS / GPIO faighte GPS / GPIO tarchuir GPS | Ardchéim: na bioráin a nascaitear le modúl breiseáin GPS. Folaithe ar chláir a bhfuil GPS nasctha ag a ndéantóir, mura bhfuil luach ag bior cheana | 0 |
| Mód GPS | **Cumasaithe**, **Díchumasaithe**, nó **Níl ann**. Folaithe fad a bhíonn **Suíomh seasta** ar siúl | Ag brath ar an gcrua-earra |
| Fad íosta | I méadair. Le **Suíomh cliste** ar siúl, cé chomh fada agus is gá duit bogadh sula measfar craoladh | 100 m |
| Eatramh íosta | Le **Suíomh cliste** ar siúl, an gap is giorra idir craoltaí nuair a shroichtear an fad | 5 nóiméad |
| Bratacha suímh | Grúpa ticbhosaí a roghnaíonn na réimsí a thaistealaíonn leis an suíomh, mar airde, a thagairt agus a chruinneas, satailítí le feiceáil, agus an t-am | **Airde**, **Is é Airde Meán Leibhéal na Mara**, **Luas feithicle**, **Treo feithicle**, **DOP**, **Líon satailítí** |
| Suíomh cliste | Craoladh bunaithe ar ghluaiseacht seachas ar an gclog amháin | Ar |
| Eatramh nuashonraithe | Cé chomh minic is a iarrann an nód seasamh ar a GPS. Folaithe fad a bhíonn **Suíomh seasta** ar siúl | 2 nóiméad |

## Cumraíocht cumhachta

Ar **Socruithe → Cumraíocht gléis → Cumhacht**. Déanann na socruithe seo malartú idir saol na cadhnra agus infhaighteacht.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Sárú iolraithe ADC | Cas air ceartú láimhe do léamha voltais na cadhnra | As |
| Sárú ADC | An fachtóir ceartúcháin féin, ní thaispeántar ach fad a bhíonn an sárú ar siúl | — |
| Seoladh I2C INA_2XX na cadhnra | Seoladh braiteora cumhachta de shraith INA seachtrach, má tá ceann suiteáilte | 0 |
| Am íosta dúiseachta | An t-am is giorra a fhanann an nód ina dhúiseacht tar éis dúiseacht | 10 soicind |
| Sábháil cumhachta | Codail a mhéid is féidir. Ar róil Rianaire agus Braiteoir cuimsíonn sé seo an raidió LoRa. Ní don nód a úsáideann tú leis an aip, nó do nód gan cnaipe úsáideora | As |
| Múchadh ar chailleadh cumhachta | Cé chomh fada tar éis cumhacht sheachtrach a bhaint a mhúchann an nód. **Gan socrú** á dhíchumasú, agus ardaítear luachanna faoi 30 soicind go 30 | Gan socrú |
| Fad codlata an-dhomhain | Cé chomh fada agus a mhaireann an staid codlata is doimhne | — |
| Fan le fad Bluetooth | Cé chomh fada agus a fhanann sé le fón a nascadh sula gcodlaíonn sé | 1 nóiméad |

## Cumraíocht líonra

Ar **Socruithe → Cumraíocht gléis → Líonra**, ar nóid a bhfuil Wi-Fi nó Ethernet acu. Nuair a bhíonn an nód ar líonra, taispeánann cárta **Naisc reatha:** ag barr an scáileáin a **Wi-Fi IP:** nó **Ethernet IP:**.

> ⚠️ **Rabhadh:** Nuair a chasann tú air **WiFi Cumasaithe** nó **Ethernet Cumasaithe**, cuireann sé deireadh leis an nasc Bluetooth idir do fhón agus an nód. Atosaigh an nasc thar an líonra ina dhiaidh sin ón scáileán [Naisc](connections), nó múch an Wi-Fi arís ó scáileán an nóid féin nó thar USB. Athtosaíonn an nód i gcónaí freisin nuair a shábhálann tú an scáileán seo.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Mód seoltaí | **DHCP**, nó **Statach** leis na ceithre réimse seoltaí a leanann | DHCP |
| Ethernet Cumasaithe | Úsáid nasc sreangaithe. Ní thaispeántar ach ar chrua-earraí a bhfuil Ethernet acu | As |
| IP / Geata / Fo-líonra / DNS | An seoladh statach, ní thaispeántar ach nuair a bhíonn **Mód seoltaí** **Statach** | — |
| Freastalaí NTP | Freastalaí sioncrónaithe ama | `meshtastic.pool.ntp.org` |
| Pasfhocal | Pasfhocal an líonra. Ní thaispeántar ach nuair a bhíonn **WiFi Cumasaithe** ar siúl | — |
| Freastalaí Rsyslog | Freastalaí logála cianda | — |
| SSID | Ainm an líonra le nascadh leis. Ní thaispeántar ach nuair a bhíonn **WiFi Cumasaithe** ar siúl. Taispeánann **Roghnaigh líonra Wi-Fi ón liosta** na líonraí 2.4 GHz timpeall an fhóin nó an ríomhaire (tá an líonra reatha ar an mbarr, marcálann glas líonraí a bhfuil pasfhocal acu). Tar éis duit líonra a bhfuil pasfhocal aige a roghnú, iarrann fuinneog ar leith air, agus tar éis **Ceangail** faigheann an gléas an líonra agus an pasfhocal láithreach agus nascann sé leis (cosúil le **Seol**); nascann líonra gan pasfhocal láithreach. Ní léann an aip pasfhocail shábháilte an fhóin riamh. Líonann **Scan cód QR Wi-Fi** é agus **Pasfhocal** ó chód QR Wi-Fi caighdeánach; ar Android, má choinníonn tú an fón i gcoinne clib NFC Wi-Fi fad a bhíonn an scáileán seo ar oscailt, líonann sé iad ar an mbealach céanna, agus tairgeann an aip oscailt socruithe an chórais má tá NFC as | — |
| Craoladh UDP | Roinn trácht an mhogaill le nóid eile thar an líonra áitiúil | As |
| WiFi Cumasaithe | Nasc an nód le Wi-Fi | As |

![Cumraíocht Líonra le seoladh IPv4 statach iontráilte](../../assets/screenshots/settings_ipv4_field.png)

## Cumraíocht Bluetooth

Ar **Socruithe → Cumraíocht gléis → Bluetooth**, ar nóid a bhfuil Bluetooth acu.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Bluetooth Cumasaithe | Cas an Bluetooth ar an nód air nó as | Ar, ach amháin ar roinnt nód a bhfuil scáileán datha acu |
| Pionna seasta | Cód PIN le péireáil, in úsáid le **PIN Seasta**. Caithfidh sé a bheith sé dhigit ó 100000 go 999999, mar sin ní cheadaítear nialas tosaigh. Éiríonn an réimse dearg agus fanann **Sábháil** díchumasaithe nuair a chuireann tú an PIN in eagar go neamhbhailí, nó nuair a bhíonn **Mód péireála** ar **PIN Seasta** agus an PIN neamhbhailí | 123456 |
| Mód péireála | **PIN Randamach**, **PIN Seasta**, nó **Gan PIN (Just Works)** | **PIN Randamach** ar nóid a bhfuil scáileán acu, **PIN Seasta** ar nóid gan ceann |

## Cumraíocht slándála

Ar **Socruithe → Slándáil**. Tá an scáileán grúpáilte i gcártaí: **Barántúlacht pacáiste**, **Eochair Teachtaireachta Díreacha** (péire eochrach an nóid), **Eochracha riaracháin**, **Logáil**, agus **Riaradh**.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Eochair riaracháin | Eochracha poiblí a cheadaítear chun an nód seo a riaradh go cianda, suas le trí | Níl ceann |
| Eochracha cúltaca | Sábháil cúltaca criptithe d'eochracha an nóid ar an bhfón seo. Do do nód féin amháin, agus ní san aip deisce | — |
| Logáil dífhabhtaithe | Aschur logáil dífhabhtaithe beo thar sraithchalaí, agus féach agus easpórtáil logáil nód le suíomh curtha in iúl thar Bluetooth | As |
| Scrios cúltaca eochrach | Bain an cúltaca eochrach stóráilte ón bhfón seo | — |
| Gléas bainistithe | Glasann sé an liosta Cumraíochta ar fad, ní cainéil amháin — éiríonn gach socrú ar an nód inléite amháin agus ní féidir ach le riarthóir aon rud a athrú. Ní féidir é a roghnú ach amháin nuair a bhíonn eochair 32 beart ag **Eochair riaracháin**, agus má shábhálann tú gan eochair riaracháin 32 beart fágtha, múchann sé é. Ní sheiceálann an aip ach fad, mar sin deimhnigh go bhfuil eochair phríobháideach chomhfhreagrach ag gléas riarthóra sula gcasann tú air seo. Má chailltear gach eochair riaracháin, is é an t-aon bhealach ar ais an nód a scriosadh leis an [Web Flasher](https://flasher.meshtastic.org) | As |
| Eochair phríobháideach | Eochair phríobháideach do nóid (láimhsigh go slán). Taispeántar curtha in iúl nuair a bhíonn tú ag féachaint ar nód eile thar riaradh cianda — ní sheolann an firmware é | Ginte ag an nód |
| Leibhéal cosanta | Conas a chaitear le pacáistí gan sínithe: **Teannta — Éiligh fíordheimhniú**, **Cothrom — Is fearr fíordheimhnithe**, nó **Comhoiriúnach — Glac le gan sínithe**. Teastaíonn firmware a thacaíonn le sínithe pacáistí uaidh; iarrann **Teannta** deimhniú | Comhoiriúnach |
| Eochair phoiblí | Eochair phoiblí do nóid (léamh amháin) | Eascraithe ón eochair phríobháideach |
| Athghin an eochair phríobháidigh | Eisíonn sé péire eochrach nua don nód seo, taobh thiar de dheimhniú. Ní mór do gach comhpháirtí a raibh d'eochair shean ar eolas aige an ceann nua a fhoghlaim | — |
| Athchóirigh eochracha | Scríobh na heochracha cúltaca ar ais chuig an nód (ar fáil nuair a bhíonn cúltaca ann) | — |
| Consól sraithe | Consól sraithe thar an API Sruthanna | Ar |

### Mód glasála

Criptíonn glasáil stóráil an ghléis agus éilíonn sé pasfhrása do gach nasc. Teastaíonn firmware tacaíochta uaidh; ní thaispeántar an líne murach sin.

> ⚠️ **Rabhadh:** Níl aisghabháil pasfhrása ann. Má chailltear é, caithfear an gléas a scriosadh chun é a fháil ar ais,
> rud a scriosann a eochracha, a chainéil agus a shocruithe.

Nuair a chumasaíonn tú é, iarrann sé ort pasfhrása a shocrú agus a dheimhniú, agus glacadh leis go **nglasálann sé an calafort dífhabhtaithe (SWD) ar chrua-earraí nuair a thagann an glasáil i bhfeidhm**. Níl an chuid sin inchúlghairthe ón aip. Má mhúchann tú an glasáil ina dhiaidh sin, díchriptíonn sé do stóráil agus athtosaíonn sé an gléas, ach fanann an calafort glasáilte. Chun é a oscailt arís is gá sliseanna go léir a scriosadh le tástóir dífhabhtaithe, rud a scriosann gach rud ar an ngléas.

Chomh maith leis an bpasfhrása socraíonn tú na teorainneacha a chríochnaíonn seisiún go huathoibríoch:

| Réimse | Cad a dhéanann sé |
|---|---|
| Tosanna fágtha | Cé mhéad tosaithe gléis a mhaireann an staid dhíghlasáilte. Tosaíonn sé ar 50 |
| Uaireanta go dtí an dul in éag | Saol ama clog an bhalla den staid dhíghlasáilte |
| Caipín seisiúin (nóiméid) | Caipín uptime in aghaidh an tosaithe ar an staid dhíghlasáilte. 0, an réamhshocrú, ciallaíonn gan caipín |

Nuair a bhíonn sé gníomhach, léann an líne *Gníomhach — stóráil criptithe, an nasc seo fíordheimhnithe* nuair a bhíonn sé díghlasáilte, nó *Gníomhach — cuir isteach do phasfhrása chun an nasc seo a dhíghlasáil* nuair nach bhfuil. Scoireann **Glasáil anois** an seisiún reatha láithreach. Cuirtear teorainn ráta le pasfhrásaí mícheart arís agus arís eile, le fanacht ag méadú sula bhféadfaidh tú iarracht eile a dhéanamh.

## Ábhair ghaolmhara

- [Socruithe — Modúil & Riarachán](settings-module-admin) — modúil roghnacha gné agus riarachán gléis
- [Méadar Comhartha](signal-meter) — conas a théann réamhshocruithe modem i bhfeidhm ar thairseacha cháilíocht comhartha
- [Cumraíocht LoRa](https://meshtastic.org/docs/configuration/radio/lora) — tagairt mhionsonraithe socruithe LoRa ar meshtastic.org
- [Cumraíocht tosaigh](https://meshtastic.org/docs/getting-started/initial-config) — treoir réigiúin shocraithe ar meshtastic.org
