---
title: Léarscáil & Pointí Bealaigh
parent: Treoir Úsáideora
nav_order: 6
last_updated: 2026-12-22
description: View node positions on the map, create and share waypoints, manage map layers, Site Planner and signal surveys, and control position sharing and privacy.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Léarscáil & Pointí Bealaigh

Taispeánann scáileán na Léarscáile suíomhanna geografacha na nód ar do mesh, agus na pointí bealaigh roinnte.

Sa aip ghréasáin oibríonn an léarscáil, léarscáileanna nód, rianta, léarscáil an traceroute agus léarscáil na fionnachtana ar MapLibre, agus oibríonn an [Pleanálaí Láithreach](#pleanálaí-láithreach) agus [sraitheanna léarscáile](#sraitheanna-léarscáile) ann freisin. Maireann comhaid allmhairithe agus meastacháin clúdaigh go dtí go nuashonraíonn tú an leathanach nó go ndúnann tú cluaisín an bhrabhsálaí, agus ní féidir comhaid `.kmz` a allmhairiú. Níl léarscáileanna as líne agus íoslódálacha fearainn ar fáil ach san aip Android agus san aip deisce.

## Radharc na Léarscáile

Taispeánann an léarscáil:
- **Suíomhanna nód** — marcóirí datha do gach nód a thuairiscíonn suíomh
- **Pointí bealaigh** — pointí spéise roinnte
- **Do shuíomh** — do shuíomh GPS reatha

### Marcóirí Nód

Taispeántar gach nód a thuairiscíonn suíomh mar mharcóir **sliseanna nóid** a léiríonn gearrainm an nóid. Tá an sliseanna daite le dath aitheantais féin an nóid (dath seasta a eascraíonn as a uimhir nóid) — an slisean céanna a úsáidtear ar liosta na nód, mar sin breathnaíonn nód mar an gcéanna i ngach áit. **Ní** chódaíonn dath an mharcóra stádas ar líne/as líne. Nuair a nuashonraítear suíomh nód go beo, bíonn an marcóir ag pilleadh ar feadh tamaill ghearr. Osclaíonn tapáil ar shliseanna mionsonraí an nóid sin.

### Rialuithe na Léarscáile

- **Zúmáil** — brúigh le dhá mhéar nó úsáid na cnaipí +/-
- **Bog** — tarraing chun taiscéalaíocht a dhéanamh
- **Lár** — tapáil an cnaipe suímh chun do shuíomh a leanúint
- **Tapáil nóid** — tapáil marcóir nóid chun mionsonraí a fheiceáil

Soláthraíonn an barra snámhach rochtain thapa ar an gcompás, ar roghnóirí cineál agus sraitheanna na léarscáile, ar scagairí nód, ar Phleanálaí Láithreach agus ar rianú suímh. Tapáil an compás chun athsheoladh go dtuaisceart suas, nó tapáil cnaipe an suímh chun do shuíomh reatha a leanúint. Agus an léarscáil ag leanúint tú, cuireann an compás glas ar threo ar siúl agus as ina ionad, ionas go rothlaíonn an léarscáil leis an bhfón. Ar thógálacha **Google Play** téann cnaipe athnuachana leo agus sraith líonra ar taispeáint; ar **FOSS** agus **Deisc**, athnuaigh sraith líonra ó a líne féin sa scáth sraitheanna ina ionad.

![Barra snámhach na léarscáile le rialuithe an chompáis, na scagaire, an athnuachana agus an suímh](../../assets/screenshots/map_controls_overlay.png)

### Scagadh na Léarscáile

Tapáil cnaipe na scagaire sa bharra snámhach chun **Scag an léarscáil** a oscailt. Rialaíonn **Taispeáin** cad a tharraingítear: **Is fearr leat amháin**, **Taispeáin pointí bealaigh**, **Taispeáin ciorcail cruinnis**, agus sleamhnán a cheilteann nóid nár cloisteadh uathu le déanaí. Is sliseanna iad **Róil nód** do gach ról gléis, agus **Uile** chun gach ról a thaispeáint; ciallaíonn sliseanna roghnaithe go dtaispeántar an ról sin. Cúngaíonn **Nóid** an tacar níos mó le **Ceil nóid as líne**, **Taispeáin nóid dhíreacha amháin**, **Sínithe amháin**, **Criptithe amháin**, **Eisigh MQTT**, **Taispeáin nóid ignoráilte**, agus **Cuir nóid anaithnide san áireamh** — na rialacha céanna le [lasca scagaire](nodes) liosta na nód.

Ciallaíonn ponc ar chnaipe na scagaire go bhfuil scagaire amháin ar a laghad ag ceilt nóid — seiceáil é sula gcinntíonn tú go bhfuil an mesh ciúin. Má mhúchann tú **Taispeáin pointí bealaigh**, ceilteann sé gach pointe bealaigh, na cinn leat féin san áireamh. Cuireann **Taispeáin nóid ignoráilte** iad leis an léarscáil seachas iad a thaispeáint amháin — ar an gcaoi nach bhfuil **Taispeáin nóid ignoráilte amháin** liosta na nód.

## Radharc mesh AR

Tarraingíonn radharc an mesh nóid agus pointí bealaigh os cionn cheamara an fhóin, gach ceann sa treo agus san airde ina bhfuil sé, lena fhad agus aois a shuímh. Teastaíonn ceamara cúil agus braiteoir treoshuímh uait, mar sin ní thaispeántar é ach ar fhóin Android a bhfuil an dá cheann acu, ar thógálacha Google Play agus FOSS araon. Níl sé ar fáil ar Dheasc. Agus é ag oscailt, iarrann sé rochtain ar cheamara agus ansin ar shuíomh.

Tapáil cnaipe an radhairc mesh (**Oscail radharc an mesh**) i measc chnaipí na léarscáile, in aice leis an bpleanálaí, chun mesh iomlán a fheiceáil. Osclaíonn an radharc ar dtús mar **panorama an tíre**: an fhíorlíne ar fad mar a fheictear ón áit a bhfuil do nód (a shuíomh agus a airde), agus na nóid curtha ina choinne. Athraíonn tú an áit leis an gcnaipe "Ó": do nód (an réamhshocrú), an fón seo, nód eile ar bith a bhfuil suíomh aige, nó suíomh a chlóscríobhtar de láimh. Déantar airde na haeróige a ríomh de réir réamhshocraithe ó airde an nóid ("Ó nód") agus is féidir í a shocrú de láimh (2, 5, 10, 20, 30 m). Tarraingítear nóid mar a tharraingítear ar an léarscáil (plaic dhathúil le gearrainm) le imlíne **ghlas** nuair a sheasann siad os cionn an chnoic os a gcomhair agus imlíne **dhearg** nuair a bhíonn cnoc á bhfolach. Tarraing chun an radharc a casadh, roghnaigh raon an tíre (2, 5, 15, 25, 40, 80 nó 100 km; ní lódálann sé ach tír) agus, ar leith, "Nóid suas go" (25, 50, 100, 200, 500 nó 1000 km; 100 km de réir réamhshocraithe; tarraingítear nóid atá níos faide ná raon an tíre fós, agus ní fholaítear iad ach ag cnoic laistigh den tír lódáilte), agus tapáil nód chun a mhionsonraí a oscailt. Socraíonn "Roghanna" airde aeróga na nód a thaispeántar, fachtóir na léaslíne raidió (4/3, nó 1 do cheann geoiméadrach amháin), an réimse radhairc (60°–360°), agus nóid a thaispeáint amháin atá sa tsúil agus na hainmneacha. Sna "Roghanna" is féidir leat **Foirgnimh** a chasadh air freisin (as de réir réamhshocraithe): ardaítear an fhíorlíne ag foirgnimh OpenStreetMap. Íoslódálann tú iad uair amháin ("Íoslódáil foirgnimh", timpeall ar do ghléas nasctha: gach foirgneamh suas go 15 km, ach amháin na hard — ocht urlár nó 20 m agus os a cionn — ag 25, 50 nó 100 km) agus léitear ón ngléas iad, mar sin fanann oscailt an phanorama tapa; baintear iad le "Scrios foirgnimh shábhadha". Is geoiméadracht amháin é: is féidir nód atá sa tsúil fós a bheith as raon raidió, rud a chinneann próifíl an nasc sa phleanálaí. Tagann an fhíorlíne ón bhfoinse chéanna leis an bpleanálaí (teastaíonn an t-idirlíon) agus an modh ó radharc Horizon de MeshRF (GPL-3.0). Athraíonn an deilbhín ceamara ag barr an radhairc go radharc an cheamara a thuairiscítear thíos, agus filleann an ceamara ar an bpanorama. Osclaíonn rian nó traceroute díreach sa radharc ceamara. Scagtar an radharc leis na socruithe **Scag an léarscáil** céanna leis an léarscáil. Osclaíonn roghchlár tadhaill agus tarraingthe liosta na nód an radharc freisin, mar osclaíonn leathanach mionsonraí nóid, a scáileán compáis, a log suímh, agus léarscáil traceroute. Nuair a osclaítear ó nód, taispeánann sé an nód sin amháin, chomh maith leis an rian nó leis an mbealach a tháinig tú as. Rothlaíonn an panorama leis an bhfón (cnaipe an **Chompáis**; múchann tadhall ar an radharc an compás ionas gur féidir leat breathnú timpeall de láimh). Taispeánann cnaipe an **Bhog** an léarscáil chéanna leis an bpríomhléarscáil (cúlléarscáil, zúmáil, nóid mar phlaic dhathúla) le crosaire sa lár: bog é agus scaoil, agus athtarraingítear an panorama ón suíomh nua, áit ar bith sa limistéar (**Ar ais chuig mo nód** cuireann an suíomh réamhshocraithe ar ais). Taispeánann an lasc **Is fearr leat amháin** sna "Roghanna" nóid is fearr leat amháin. Tá **ciorcail cruinnis** ag nóid nach dtuairiscíonn suíomh beacht: ciorcal talún ar an léarscáil bhogtha, ováil ar mhéid na héiginnte sa phanorama; múch iad sna "Roghanna". Cuimhnítear ar an raon, airde na n-aeróg, fachtóir na léaslíne raidió agus raon na nód. Úsáideann an radharc na dathanna céanna leis an gcuid eile den aip. Tá **Fíorlíne as líne** sna "Roghanna" freisin: sábhálann an cnaipe "Sábháil fíorlíne" ar an ngléas an fhíorlíne timpeall an áit a bhfeiceann tú uaithi, do gach raon suas go dtí an ceann a roghnaítear sa "Cé mhéad fíorlíne a shábháil" (2, 5, 15, 25, 40, 80 nó 100 km; 100 km de réir réamhshocraithe) (glacann sé thart ar dheich MB go roinnt deich MB, agus taispeántar an méid). Oibríonn an fhíorlíne shábhadh gan an t-idirlíon agus úsáideann an panorama agus an pleanálaí nasc araon í; baintear le "Scrios fíorlíne shábhadh" í. Braitheann cuma na fíorlíne (cnoic mhínithe, ceo gleannta, uigeacht carraige, foraoisí, solas te na gréine íseal) ar an socrú **Cáilíocht an phanoraimh** sna "Socruithe breise": _Uathoibríoch_ (réamhshocrú: tosaíonn sé ag an gcéim is fearr agus téann sé anuas leis féin nuair a stopann an pictiúr), _Is fearr_, _An-mhaith_ nó _Maith_ (éadrom). Má roghnaíonn tú de láimh, múchtar an mód uathoibríoch. Tá grádán gloine ar na cnoic le imlíne éadrom, agus casann tú uigeacht na carraige agus na foraoise (grán agus foraois dhorcha ar na fánaí) ar leith leis an socrú **Uigeacht carraige agus foraoise** (as de réir réamhshocraithe).

- **Tapáil** nód chun a leathanach mionsonraí a oscailt, nó pointe bealaigh chun a fhaisnéis a oscailt.
- **Tadhall agus coinnigh** nód nó pointe bealaigh chun é a aimsiú. Deir an radharc cé chomh fada agus is gá a chasadh agus a chlaonadh, cliceálann an fón agus tú ag casadh níos gaire, agus pleascann sé uair amháin nuair a bhíonn tú ar an sprioc.
- Níl treo bríoch ag nód a bhfuil a éiginnteacht suíomhe ag clúdach do shuímh féin, mar sin téann sé ar an radar ag bun na scáileáin ina ionad. Cuir an fón síos chun an radar a mhéadú.
- Tá imlíne ar gheofenceanna pointe bealaigh, agus deir an radharc nuair a bhíonn tú laistigh de cheann.
- Taispeántar seisiúin [suirbhé comhartha](#suirbhé-comhartha) ar an léarscáil ar an talamh timpeall ort, sna dathanna céanna, suas go timpeall 300 m. Agus suirbhé á thaifeadadh, deir an radharc é sin lena líon léitheoireachtaí, ionas gur féidir leat bealach a shiúl agus breathnú ar an gclúdach ag líonadh isteach.

Nuair nach bhfuil airde ag suíomh an fhóin, bíonn spriocanna ar do leibhéal agus deir an radharc go bhfuil an airde measta. Gan rochtain ar cheamara, nó nuair a bhíonn an fón ró-the, leanann an radharc ar aghaidh mar chompás.

## Pointí bealaigh

Is pointí spéise roinnte iad pointí bealaigh, le feiceáil do gach duine ar do mesh.

### Pointe bealaigh a chruthú

Caithfidh do nód a bheith nasctha — ní thugann an léarscáil aird ar thadhall agus coinnithe nuair nach bhfuil, mar go gciallaíonn pointe bealaigh a shábháil é a chraoladh.

1. Tadhall agus coinnigh an léarscáil ag an suíomh is mian leat.
2. Iontráil ainm agus cur síos roghnach.
3. Roghnaigh deilbhín/emoji don phointe bealaigh.
4. Tapáil **Seol** chun é a roinnt leis an mesh.

Craolann pointí bealaigh i gcónaí chuig an mesh iomlán ar an bpríomhchainéal. Murab ionann agus teachtaireacht, ní féidir pointe bealaigh a sheoladh chuig cainéal amháin nó mar theachtaireacht dhíreach.

### Airíonna pointe bealaigh

| Airí | Cur síos |
|----------|-------------|
| Ainm | Aitheantóir gearr (29 carachtar ar a mhéad) |
| Cur síos | Cur síos níos faide, roghnach |
| Deilbhín | Emoji marcóra amhairc ar an léarscáil |
| Faoi ghlas | Mura bhfuil sé faoi ghlas, ní féidir ach leis an gcruthaitheoir é a chur in eagar nó a scriosadh |
| Dul in éag | Dáta agus am roghnach le baint go huathoibríoch |
| Geofence | Limistéar roghnach rabhaidh isteach/amach — féach [Geofences Pointí Bealaigh](#geofences-pointí-bealaigh) |

### Dul in éag pointe bealaigh

Maireann pointe bealaigh go dtí go scriostar é mura gcasann tú **Dul in éag** ar an eagarthóir pointí bealaigh. Tosaíonn an lasc an dul in éag ocht n-uaire an chloig ar aghaidh; athraigh é leis na roghnóirí **Dáta** agus **Am**. Nuair a théann an t-am sin thart, baintear an pointe bealaigh, rud a oireann do mharcóirí sealadacha mar phointí bailithe, contúirtí, nó áiteanna coinne.

Ceiltear pointí bealaigh a bhfuil dul in éag orthu go huathoibríoch ón léarscáil, ionas nach gcuireann siad isteach ar an taispeántas. Tá an comhaireamh síos don dul in éag bunaithe ar an am absalóideach a roghnaigh tú, ní ar fhad ó chruthaíodh nó fuarthas an pointe bealaigh.

### Geofences Pointí Bealaigh

Is féidir le haon phointe bealaigh **geofence** a shainiú freisin — limistéar rabhaidh — ionas go gcuirtear fógra chugat féin nó chuig daoine eile nuair a dhéanann nód dul isteach ann nó dul amach as:

1. Socraigh **ga geofence** ó na cnaipí réamhshocraithe (nó **As** chun é a dhíchumasú), nó tapáil **Socraigh limistéar ar an léarscáil** agus ansin an léarscáil ag an áit ar cheart don chiorcal timpeall na bioráine sroicheadh (ga saincheaptha).
2. Nuair a bheidh réigiún socraithe, cas **Fógair ag dul isteach** agus/nó **Fógair ag dul amach** air.
3. Roghnach: cumasaigh **Is fearr leat amháin** chun rabhaidh a theorannú do nóid is fearr leat.

Ós rud é go gcraoltar pointí bealaigh (agus a geofences) chuig an mesh iomlán, ní fhaigheann ach an **cruthaitheoir** rabhadh de ghnáth. Má roinneann duine eile pointe bealaigh geofence leat, tairgeann a radharc mionsonraí **Cuir in iúl dom trasnuithe** ionas gur féidir leat rabhaidh dul isteach/amach a fháil dó freisin.

### Pointí bealaigh a bhainistiú

- Tapáil pointe bealaigh chun a ainm, a chur síos agus a ga geofence a fheiceáil. Ar thógálacha **Google Play** osclaíonn an chéad tapáil bolgán faisnéise an mharcóra — tapáil an bolgán chun an pointe bealaigh féin a oscailt
- Ní féidir **pointí bealaigh faoi ghlas** a athrú ar an mesh ach ag an nód a ghlas iad
- Is féidir le haon bhall den mesh pointí bealaigh gan glas a chur in eagar agus tú nasctha le nód — cuireann sábháil an pointe bealaigh arís craolta
- Scriosann dearbhú scriosta do chóip féin. Chun é a bhaint ó léarscáileanna eile freisin, roghnaigh **Scrios do chách** sa bhosca scriosta; ní thaispeántar an bosca sin ach do phointe bealaigh is féidir leat a athrú (gan glas, nó faoi ghlas ag tú féin) agus tú nasctha amháin

## Sraitheanna léarscáile

Tapáil deilbhín na sraitheanna ar an léarscáil chun **Bainistigh sraitheanna léarscáile** a oscailt. Allmhairíonn sé do fhorleagain féin i bhformáid `.kml`, `.kmz`, nó GeoJSON, lena n-áirítear forleagain talún KMZ (íomhánna tagartha geografach, mar shampla téamaí topagrafacha nó aeir easpórtáilte), a shníonn ag a gcriosanna. Cuir ceann leis trí chomhad a roghnú le **Cuir sraith leis**, comhad a oscailt le MT_SW, nó é a roinnt isteach san aip ó aip eile. Diúltaítear comhad a osclaítear nó a roinntear ar an mbealach seo má tá sé níos mó ná 50 MB (10 MB do GeoJSON). Ní hamháin sin, **Cuir sraith líonra leis** glacann ainm agus URL `https://` a thugann comhad KML nó GeoJSON (oibríonn `http://` ar Dheasc freisin, ach ar Android le haghaidh `localhost` amháin); ansin tá cnaipe athnuachana féin ag an tsraith sin sa scáth. Scrollaíonn an scáth mar leathanach amháin, ionas go bhfuil liosta na sraitheanna inrochtana faoi liosta fada réigiún íoslódáilte. Ar thógálacha **Google Play** athlódálann cnaipe athnuachana an bharra uirlisí gach sraith líonra infheicthe ag an am céanna.

Cosnaítear méid sraithe chun cuimhne a chosaint: diúltaítear sraith GeoJSON os cionn 10 MB agus KML nó KMZ os cionn 50 MB ag an allmhairiú agus ní tharraingítear iad, agus diúltaítear comhad `.json` nach GeoJSON é. Ar thógálacha **Google Play** fágtar sraith a bhfuil níos mó mionsonraí ann ná mar a bhfuil spás ag an léarscáil chun í a tharraingt gan tarraingt, agus luann teachtaireacht an sraith.

Liostaítear sraitheanna allmhairithe le lasc chun gach ceann a thaispeáint/cheilt agus rogha chun é a bhaint. Tá sleamhnán teimhneachta ag gach sraith — allmhairithe nó forleagan tógtha isteach — agus í ar siúl, ionas gur féidir forleagan a dhéanamh níos éadroime seachas é a mhúchadh amháin. Oibríonn sé seo ar thógáil Google Play, ar thógáil FOSS, agus ar **Deisc**, a roinneann an stór sraitheanna céanna agus an roghnóir comhad céanna.

### Pleanálaí Láithreach

Déanann **Pleanálaí Láithreach** meastachán ar chlúdach RF do tharraingteoir agus tarraingíonn sé ar an léarscáil mar fhorleagan dathchódaithe é. Oscail é ón gcnaipe Pleanálaí Láithreach sa bharra uirlisí léarscáile, nó ó leathanach mionsonraí nóid le **Meas clúdach** (ní thaispeántar ach do nóid a bhfuil suíomh aitheanta acu). Tá ceithre roinn ar an bhfoirm:

- **Suíomh / Tarraingteoir**: ainm, domhanleithead agus domhanfhad, **Cumhacht TX (W)**, **Minicíocht (MHz)**, **Airde aeróige (m)**, agus **Gain aeróige (dBi)**. Líonann seilbh ar nós **Úsáid suíomh an nóid reatha** agus **Úsáid lár na léarscáile** na comhordanáidí.
- **Glacadóir**: **Íogaireacht an ghlacadóra (dBm)** agus **Airde an ghlacadóra (m)**.
- **Roghanna Insamhlúcháin**: **Raon uasta (km)**, ó 1 go 150.
- **Taispeáint**: **Pailéad datha**.

Tapáil **Meas clúdach** chun é a rith. Ríomhann an aip an meastachán í féin, ag úsáid an tsamhail scaipthe ITU-R P.1812 thar fhíorlíne Mapterhorn, ar Google Play, FOSS, Deisc agus an aip ghréasáin araon. Íoslódáiltear an fhíorlíne an chéad uair a meastar limistéar, mar sin teastaíonn nasc líonra don chéim sin; mura n-éiríonn léi, tagann an fhoirm ar ais le nóta chun do nasc a sheiceáil. Cuirtear an meastachán críochnaithe leis faoi **Bainistigh sraitheanna léarscáile** mar shraith meastacháin clúdaigh, agus bogann an léarscáil chuige.

### Suirbhé comhartha

Tuaraimíonn Pleanálaí Láithreach clúdach; **tomhaiseann suirbhé comhartha** é. Cas **Taifead** ag bun scáth na sraitheanna, ansin siúil nó tiomáin le do ghléas. Déantar gach paicéad a chloiseann an gléas thar LoRa a logáil lena neart comhartha (RSSI agus SNR) agus suíomh do fhóin ag an nóiméad sin. Ní dhéanann an suirbhé ach éisteacht: ní sheolann sé rud ar bith ar an mesh.

![Rialuithe an tsuirbhé comhartha ag taifeadadh seisiúin, leis an miotas datha, an lasc teasleabhar, agus dhá sheisiún liostaithe](../../assets/screenshots/map_signal_survey.png)

Tosaíonn gach uair a chasann tú **Taifead** ar siúl seisiún nua, agus críochnaíonn casadh as é. Tarraingíonn an seisiún ar an léarscáil de réir mar a thaifeadtar é: cearnóga datha ar d'fhaisnéal, agus seasann gach ceann d'léitheoireacht is soiléire a tógadh istigh ann. Tá na cearnóga timpeall 50 m trasna ag leibhéal sráide agus fásann siad de réir mar a zúmálann tú amach, ionas go bhfanann suirbhé infheicthe ag leibhéal cathrach.

- **Dathanna** rátálann SNR is fearr na cearnóige i gcoinne an réamhshocraithe modem ar taifeadadh an seisiún air, an rátáil chéanna a úsáideann an tomhaiseoir comhartha: is maith an glas, meánach an buí, lag an oráiste, agus róshoiléir an dearg le brath air. Féach [Conas a oibríonn an tomhaiseoir comhartha](signal-meter).
- **Tapáil cearnóg** chun a SNR agus RSSI a fheiceáil, cé mhéad léitheoireachta atá inti, cé mhéad nód a cloisteadh ann, agus cathain a tháinig an ceann is déanaí. Ritheann línte ón gcearnóg go gach nód a cloisteadh ann go díreach, sa dath de chomhartha an nóid sin, ionas gur féidir leat a fheiceáil cén nód a chlúdaíonn cén tsráid. Críochnaíonn líne san áit a dtuairisceoidh an nód a shuíomh, ag an mbeachtas a roinneann sé; ní fhaigheann nód nach roinneann suíomh líne ar bith.
- **Taispeáin mar theasleabhar** cuireann sé ionad na gcearnóg le lonradh réidh sna dathanna céanna. Lonraíonn gach dath san áit a ndeachaigh an bealach tríd na cearnóga den rátáil sin, ionas nach lonraíonn spota ar sheas tú ann tamall níos gile ná ceann a chaith tú tiomáint tríd. Ní féidir cearnóga a thapáil agus an teasleabhar ar taispeáint.
- **Sa [radharc mesh AR](#radharc-mesh-ar)** péintéiltear na seisiúin infheicthe ar an talamh timpeall ort.
- **Liostaítear seisiúin** faoin lasc, is nuaí ar dtús. Taispeánann nó ceilteann an tsúil seisiún ar an léarscáil, easpórtálann an cnaipe íoslódála a léitheoireachtaí mar CSV go comhad a roghnaíonn tú, agus scriosann an bosca bruscair é.

Tá an taifeadadh as go dtí go gcasann tú air, agus fanann sé ar siúl go dtí go gcasann tú as é nó go múchtar an aip, mar sin leanann sé ag úsáid suímh le linn don aip a ritheann sa chúlra. Coinnítear léitheoireachtaí do gach gléas. Fanann siad ar do ghléas mura n-easpórtálann tú iad, agus cuirtear san áireamh iad i gcúltaca bunachar sonraí. Cuirtear léitheoireacht ar an áit a bhfuil an gléas: ag GPS an ghléis féin nuair a bhíonn a sheasamh deireanach faoi 15 soicind d'aois, nó ag seasamh do fhóin muna bhfuil sé faoi 15 soicind d'aois agus cruinn go 50 m, nó nuair nach dtuairiscíonn sé beachtas ar chor ar bith. Cuirtear gléas a bhfuil seasamh seasta aige, nó GPS a thuairiscíonn go bhfuil sé ina staid, ag an seasamh sin. Do ghléas nasctha thar an líonra úsáidtear suíomh an fhóin ach amháin nuair nach dtuairiscíonn an gléas suíomh dó féin, ó d'fhéadfadh sé a bheith in áit eile. Gan ceachtar, ní logáiltear aon rud; deir an líne faoi **Taifead** cad atá ar iarraidh, le cnaipe chun rochtain a dheonú nó socruithe suímh a oscailt. Cuirtear taifeadadh ar sos freisin nuair nach bhfuil gléas nasctha agus ar feadh 15 soicind tar éis nascadh. Oibríonn suirbhé comhartha ar Android, iPhone/iPad agus ar dheasc. Níl suíomh ag ríomhaire leis féin, mar sin úsáideann sé suíomh GPS an ghléis nasctha amháin; go dtí go dtuairiscíonn an gléas ceann, deir an líne faoi **Taifead** go bhfuil sé ag fanacht air.

## Comhroinnt suímh

### Comhroinnt suímh a chumasú

Roinneann do nód a shuíomh GPS bunaithe ar:
- **Eatramh craolta** — roinn an suíomh ar amadóir seasta
- **Suíomh cliste** — roinn amháin nuair a bhogann tú go leor; socraíonn **Eatramh íosta** an gaol is giorra idir craoltaí agus socraíonn **Fad íosta** cé chomh fada is gá duit bogadh
- **Suíomh seasta** — foilsigh domhanleithead, domhanfhad agus airde a iontrálann tú de láimh in ionad léamh GPS
- **Mód GPS** — **Cumasaithe**, **Díchumasaithe**, nó **Níl sé i láthair** ar an gcrua-earra seo; ní thairgtear ach nuair atá **Suíomh seasta** as

Cumraigh iompar suímh i **Socruithe → Cumraíocht gléis → Suíomh**, agus atosaíonn an nód nuair a shábhálann tú é. Gan nasc osclaítear an scáileán as-léite, le leid le nascadh sula n-athraítear rud ar bith. Don liosta iomlán réimsí, féach [Socruithe — Gléas & Úsáideoir](settings-radio-user).

### Breithnithe príobháideachta

> 🔒 **Príobháideacht:** Craoltar sonraí suímh chuig gach nód ar do chainéal. Mura mian leat do shuíomh a roinnt, socraigh **Mód GPS** go **Díchumasaithe**, nó úsáid **Suíomh seasta** in áit eile. Chun suíomh a roinnt gan tú féin a aimsiú go beacht, cuir an cainéal in eagar i **Socruithe → Cainéil**, múch **Suíomh beacht**, agus socraigh an sleamhnán faoi — foilsíonn an cainéal ansin limistéar thart ar, a thaispeántar mar ± achar, in ionad pointe beacht. Ní féidir le cainéal nach bhfuil criptithe go slán (eochair aon-bhearta, an eochair réamhshocraithe, nó gan eochair ar an bpríomhchainéal nó ar dhara cainéal a bhfuil ceann de na cinn sin mar phríomhchainéal aige) suíomh beacht a iompar: tá an lasc faoi mhíchumas le "Níl sé ar fáil ar chainéal nach bhfuil criptithe go slán", agus stopann an sleamhnán ag 15 giotán.

## Foinsí léarscáile

Tairgeann gach tógáil roghnóir cúlléarscáile ón mbarra uirlisí léarscáile. Osclaíonn tógálacha **Google Play** ar chineálacha léarscáile Google féin; osclaíonn tógálacha **FOSS** agus **Deisc** ar stíleanna veicteora MapLibre. Níos faide síos sa roghnóir cúlléarscáile, tairgeann an trí cinn na cúlléarscáileanna raster céanna:

| Cúlléarscáil | Nótaí |
| --- | --- |
| Normal / Satellite / Terrain / Hybrid | Google Play amháin — cineálacha léarscáile Google féin |
| Liberty | Réamhshocrú ar FOSS agus Deisc. Léarscáil veicteora sráide |
| Positron | FOSS agus Deisc amháin. Léarscáil veicteora ísealchodarnaí; coinníonn marcóirí nóid inléite thar í |
| Dark | FOSS agus Deisc amháin. Léarscáil veicteora oiriúnach do théamaí dorcha |
| OpenStreetMap | Tíleanna sráide raster clasaiceacha |
| OpenTopoMap | Raster topagrafach |
| USGS Topo / USGS Imagery | Clúdach SAM amháin |
| Esri Topo / Esri Imagery | Íomhánna topagrafacha agus satailíte |

Is féidir forleagain a chasadh ar siúl thar aon chúlléarscáil, ón scáth sraitheanna:

- **Radar aimsire** — athfhilleadh NOAA NEXRAD (clúdach SAM)
- **Scáthú cnoic** — talamh ó fhoinse tíleanna ar líne, ar **FOSS** agus **Deisc** amháin; tarraingíonn Google
  Play scáthú cnoic ó fhíorlíne as líne íoslódáilte ina ionad. Úsáideach chun a thuiscint cén fáth a theipeann ar nasc,
  toisc go bhfuil raon LoRa teoranta ag an bhfíorlíne

### Foinse tíle saincheaptha a chur leat

Is féidir aon chríochphointe tíle XYZ a chur leis mar chúlléarscáil, ar gach eagrán agus ar dheasc. Oscail **Bainistigh foinsí tíle saincheaptha** ag bun roghnóir na cúlléarscáile agus greamaigh teimpléad URL ag úsáid `{z}`, `{x}` agus `{y}` — agus `{s}` má úsáideann an soláthraí fo-ainmneacha rothlaithe. Seirbhís mhapála náisiúnta, mar shampla:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

Ar **Android** caithfidh an teimpléad úsáid `https://`; oibríonn `http://` simplí do `localhost` amháin.

Taisceadtar tíleanna ar an diosca, mar sin ní íoslódálann pan arís an rud a bhí tú ag féachaint air díreach roimhe sin.

Ar **Android**, allmhairíonn an scáileán céanna cartlann `.mbtiles` áitiúil freisin le haghaidh úsáide go hiomlán as líne.

Ar thógálacha **FOSS**, roghnaigh cúlléarscáil veicteora ar dtús — Liberty, Positron, nó Dark — mar go sainmhínítear íoslódáil i gcoinne stíl veicteora agus fanann **Tosaigh an íoslódáil** as láthair thar cheann raster. Fráma an limistéar atá ag teastáil uait ar an scáileán, ansin tapáil **Tosaigh an íoslódáil** i gcuid **Bainisteoir Taisce** den scáth sraitheanna: cruthaíonn sé sin pacáiste sos a chlúdaíonn an zúmáil reatha agus dhá leibhéal níos doimhne. Brúigh play ar riail an phacáiste chun é a íoslódáil. Agus an bunachar as líne á oscailt, taispeánann an chuid barra dul chun cinn. Mura féidir é a oscailt, léann an chuid **Níl léarscáileanna as líne ar fáil ar an bhfeiste seo** agus fanann **Tosaigh an íoslódáil** as láthair. Mura féidir an limistéar a shábháil, léann an chuid **Níorbh fhéidir an limistéar seo a shábháil le húsáid as líne**.

Ar **Google Play** íoslódálann **Bainisteoir as líne** sa scáth sraitheanna a réigiúin as líne féin — uisce, bóithre agus teorainneacha riaracháin a bhaintear as tacar sonraí cúlléarscáile poiblí Protomaps, arna tarraingt mar chruthanna léarscáile seachas tíleanna raster. Fráma an limistéar atá ag teastáil uait, tapáil **Tosaigh an íoslódáil**, agus nuair a chríochnaíonn sé cas **Taispeáin ar an léarscáil** air chun é a tharraingt. Tá an lasc as de réir réamhshocraithe, mar sin ní chlúdaíonn íoslódáil an léarscáil bheo gan iarraidh. Gan líonra, ainmníonn sé freisin na háiteanna agus na cuacha uisce atá le feiceáil. Níl íoslódálacha cúlléarscáile as líne ag **Deisc**, cé go n-oibríonn an fhíorlíne as líne a thuairiscítear ar ndóigh ansin.

### Fíorlíne as líne

Is féidir scáthú cnoic agus contúir airde a íoslódáil chun úsáide as líne freisin, mar sin taispeánann limistéar íoslódáilte fós cén fáth a theipeann ar nasc nuair nach bhfuil líonra ann. Tagann na sonraí fíorlíne ó Mapterhorn agus luaitear iad ar an léarscáil. Ar **Google Play**, tá cnaipe **Íoslódáil fíorlíne** ag gach réigiún íoslódáilte sa liosta **Bainisteoir as líne**. Ceanglaítear fíorlíne leis an réigiún sin agus roinneann sé a theorainn stórála, agus iarrann limistéar atá ró-mhór do fhíorlíne ort zúmáil isteach nó réigiún níos lú a roghnú. Nuair a íoslódáiltear an fhíorlíne, tugann an cnaipe áit do lasca **Scáthú cnoic** agus **Contúir**, araon as go dtí go gcasann tú ar iad. Tarraingíonn an scáthú cnoic ag neart iomlán go leibhéal zúmála amháin thar an bhfíorlíne is doimhne a íoslódáladh don spota sin, ídíonn sé go leath neart ag dhá leibhéal thar sin agus imíonn sé ag trí; leanann contúir ag tarraingt.
Ar **Google Play**, cuireann cas ar **Scáthú cnoic** **Scáthaigh gleannta** ar fáil freisin, as de réir réamhshocraithe, a dhorchaíonn gleannta agus cheanáin de réir cé chomh beag spáis a fheiceann siad sa spéir, cibé treo a bhíonn siad i gcomhair an tsolais. Ar thógálacha **FOSS** agus **Deisc** tá roinn **Fíorlíne as líne** ag an scáth sraitheanna féin: fráma an limistéar, tapáil **Tosaigh an íoslódáil**, agus tarraingítear an scáthú cnoic agus na contúir go huathoibríoch ó shin amach, aon uair a bhíonn an limistéar íoslódáilte ar radharc.

### Dul as líne

Ardaíonn piolla a léann **As líne — ag taispeáint sonraí léarscáile taiscthe** os cionn na léarscáile aon uair nach bhfuil nasc líonra ag an bhfeiste. Ar thógálacha **Google Play**, má allmhairigh tú cartlann `.mbtiles` áitiúil, athraíonn an léarscáil go huathoibríoch chuige an nóiméad a théann an líonra as — gan lasc le cuimhneamh air — agus athraíonn sí ar ais nuair a athnasctar tú, mura roghnaigh tú cúlléarscáil eile duit féin idir an dá linn. Ar thógálacha **FOSS** tarraingíonn limistéar íoslódáilte as líne ar a chumas féin; ní hiontach ach eolas an phiolla ansin. Íoslódálann **Deisc** fíorlíne as líne ach gan pacáistí cúlléarscáile, mar sin is eolas amháin an piolla ansin freisin.

## Ábhair Ghaolmhara

- [Nóid](nodes) — liosta do nód a fheiceáil agus a scagadh
- [Meadrachtaí Nóid](node-metrics) — cáilíocht comhartha agus stair suímh do nóid aonair
- [Fionnachtain Mesh Áitiúil](discovery) — traceroute agus eolas comharsanachta chun topology an mesh a thuiscint
- [Aonaid & Locale](units-and-locale) — formáidí achair agus comhordanáidí

## Sraith sochraidh

Tá rannán **Sochraíocht (réamhaisnéis aimsire)** ag socruithe sraitheanna na léarscáile: taispeánann sraith dhathúil cá sínneann an aimsir raon do bhanda raidió. Tá rogha cineáil aige, sleamhnán trédhearcachta, sleamhnán uaire (réamhaisnéis 24 uair) agus athnuachan uathoibríoch. Cur síos: [Gnéithe MT_SW](mt-sw-features). Sonraí: Open-Meteo.com (CC BY 4.0). Íoslódáiltear an réamhaisnéis do **limistéir**: is féidir leat roinnt a chur leis (suas go 8), níos lú, níos mó, níos mionsonraí nó níos lú (**Cuir limistéar leis don radharc seo**, le rogha mionsonraí: gnáth, mionsonraithe, an-mhionsonraithe). Féadfaidh limistéir forleathadh; nuair a dhéanann siad, tarraingítear an ceann a bhfuil greille níos míne aige ar barr. Is féidir ainm a thabhairt do gach limistéar (páirc ainm agus tú ag cur leis; tugtar "Limistéar 1, 2…" ar cheann gan ainm), agus nuair a bhíonn roinnt acu ann tarraingítear a imlínte ar an léarscáil. Baintear gach limistéar ar leith lena chnaipe bruscair, agus íoslódálann **Nuashonraigh gach limistéar** iad go léir ag an am céanna, gach ceann laistigh dá theorainneacha féin. Sábhaítear limistéir ar an ngléas; nuashonraíonn athnuachan uathoibríoch iad go léir le chéile nuair a bhíonn an réamhaisnéis is sine cúpla uair an chloig d'aois.
