---
title: Telemetry & Braiteoirí
parent: Treoir Úsáideora
nav_order: 9
last_updated: 2026-11-15
description: Sensor data on the mesh — supported environment, air quality, and power sensors, plus configuration and viewing guides.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetry & Braiteoirí

Is féidir le nóid mogaill sonraí braiteora a bhailiú agus a roinnt ar fud líonra an mhogaill. Ligeann telemetry do nóid a bhfuil braiteoirí acu faisnéis timpeallachta, cumhachta agus sláinte gléis a chraoladh, a fheictear ar scáileán mionsonraí an nóid agus a logáiltear thar am.

## Telemetry gléis

Tuairiscíonn gach nód mogaill telemetry bhunúsach gléis:

| Méadracht | Cur síos | Raon tipiciúil |
|--------|-------------|---------------|
| Leibhéal cadhnra | Céatadán luchtaithe | 0–100% |
| Voltas | Voltas cadhnra | 3.0–4.2V (LiPo) |
| ChUtil | % den aer áitiúil atá in úsáid | 0–100% |
| AirUtil | % den uair dheireanach a chaith an nód seo ag craoladh | 0–100% |
| Am ar lí | Soicindí ó athtosú deireanach | Athraíonn |

## Braiteoirí timpeallachta

Braiteoirí timpeallachta tacaithe:

### Teocht & Taise

| Braiteoir | Teocht | Taise | Brú | Nótaí |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Molta, uile-i-n-amháin |
| BME680 | ✓ | ✓ | ✓ | Cuireann friotaíocht gháis/IAQ leis |
| SHT31 | ✓ | ✓ | — | Cruinneas ard |
| MCP9808 | ✓ | — | — | Teocht bheacht |
| LPS22 | — | — | ✓ | Brú amháin |

### Cáilíocht aeir

| Braiteoir | Méadracht | Nótaí |
|--------|--------|-------|
| BME680 | Friotaíocht Gháis / IAQ | Comhdhúile orgánacha luaineacha |
| PMSA003I | PM1.0, PM2.5, PM10 | Féach [Meadracha cáilíochta aeir](#meadracha-cáilíochta-aeir) |
| SEN55 | PM, VOC, NOx, Teocht, Taise | Il-bhraiteoir. Taispeántar a innéacsanna VOC agus NOx mar chártaí agus mar shraitheanna cairte |
| SEN6x | PM, CO₂, Teocht, Taise | Easpórtáiltear a chlár stádais i gcónaí; nuair a thuairiscíonn sé fabhta (fionnaire, RH&T, gás, CO₂, HCHO nó PM), tagann ainmneacha na bhfabhtaí chun cinn mar chárta Stádas Braiteora agus ar gach iontráil logála Cáilíochta Aeir |

### Ithir

| Méadracht | Aonad | Nótaí |
|--------|------|-------|
| Teocht ithreach | °C / °F | Tuairiscithe i dteannta taise ithreach ag probes ithreach |
| Taise ithreach | % | Ábhar uisce méadaraíoch |

Taispeántar an dá cheann mar chártaí faisnéise ar scáileán mionsonraí an nóid, in aice leis na léamha timpeallachta eile.

Taispeántar ceimic probe ithreach agus sonde cháilíochta uisce (pH, seoltacht, saillíneacht, NPK, ocsaigin tuaslagtha, ORP, tiubhacht, nítrat, amóiniam, éileamh ocsaigine, ionradaíocht ghréine) mar rang de **Ithir & Uisce** de chártaí faisnéise ar scáileán mionsonraí an nóid nuair a thuairiscíonn nód cuid de, agus tá sí san áireamh san easpórtáil bhunachair sonraí nóid. Níl scáileán cairte nó logála aici, agus níl cnaipe iarratais ag an líne.

### Solas & UV

| Braiteoir | Méadracht |
|--------|--------|
| OPT3001 | Solas timpeallach (lux) |
| VEML7700 | Solas timpeallach (lux) |
| LTR390 | Innéacs UV |

### Aimsir agus léamha eile

| Méadracht | Aonad | Cá dtaispeántar é |
|--------|------|------------------|
| Luas gaoithe | km/h nó mph | Cárta agus cairt. Tuairiscíonn braiteoirí méadair in aghaidh an tsoicind; tiontaíonn an aip chun oiriúint do do shocrú aonaid, agus úsáideann an chairt an t-aonad céanna leis an gcárta |
| Treo gaoithe, athshéideadh agus lull | céimeanna, km/h nó mph | Liostaithe le gach léamh ar scáileán Meadracha Timpeallachta; gan cairt |
| Báisteach, an uair dheireanach agus na 24 uair an chloig dheireanacha | mm nó in | Liostaithe le gach léamh ar scáileán Meadracha Timpeallachta; gan cairt |
| Tintreach, stailceanna sa uair dheireanach agus fad na stoirme | líon, km nó mi | Cárta agus liostaithe le gach léamh ar scáileán Meadracha Timpeallachta; gan cairt. Ó bhrathadóir AS3935. Is i km nó mi i gcónaí fad na stoirme, toisc go réitíonn an brathadóir ciliméadair iomlána |
| Radaíocht | µR/h | Cárta agus cairt |
| Meáchan | kg nó lb | Cárta amháin — cealla lódála, cosúil le meá beach-chós |
| Fad | mm nó in | Cárta amháin — leibhéal uisce, ó bhraiteoir fada |
| Drúchtphointe | °C nó °F | Cárta amháin — ríomhtha ó theocht agus taise |
| Teocht 1-Wire | °C nó °F | Cárta agus cairt, suas le hocht probe de chineál DS18B20 |
| Voltas ADC | V | Cárta agus cairt, suas le hocht gcainéal analógacha amha |

## Meadracha cumhachta

Is féidir le nóid a bhfuil braiteoirí cumhachta sraithe INA acu a thuairisciú:

| Méadracht | Cur síos |
|--------|-------------|
| Voltas | Léamh voltais in aghaidh an chainéil |
| Srian | Tarraingt srutha in aghaidh an chainéil, i mA |

Taispeánann scáileán mionsonraí an nóid cártaí inléite amháin do gach cainéal a thuairiscigh sonraí, suas le hocht. Úsáid an cnaipe cairte ar líne **Meadracha cumhachta** chun scáileán na cairte a oscailt, a liostaíonn tíl do gach cainéal a thuairiscigh sonraí — suas le hocht — agus a chairtíonn an ceann a roghnaíonn tú. Athainmnigh cainéal ansin, sa réimse lipéid faoi na tílí, go rud éigin cosúil le Gréine nó Cadhnra. Níl léamh wattage ar leith ann; cairtíonn an aip voltas agus srian, agus ní ríomhann sí cumhacht ó na luachanna sin.

Úsáideach chun muirearú gréine nó sláinte cadhnra a fhaireachán ar nóid chianda.

## Telemetry a chumrú

1. Téigh go **Socruithe → Cumraíocht modúil → Telemetry**.
2. Tá scoránaí cumasaithe agus eatramh féin ag gach grúpa méadrachta:
   - **Meadracha gléis** — cadhnra, voltas, am ar lí, ChUtil, agus AirUtil. Ní thaispeántar a scoránaí, **Craol meadracha gléis**, ach ar firmware 2.7.13 agus níos nuaí. Nuair a bhíonn sé as, stopann an nód ag craoladh na meadracha seo chuig an mogall ach seolann sé fós chuig an aip nasctha iad; ar fhirmware níos sine is féidir leat an t-eatramh a athrú ach ní féidir leat an craoladh a stopadh
   - **Meadracha timpeallachta** — teocht, taise, brú agus na léamha braiteora eile
   - **Meadracha cáilíochta aeir** — léamha mais cháithníneach agus CO₂
   - **Meadracha cumhachta** — na léamha voltais agus srian in aghaidh an chainéil

   Tá scoránaí breise ag Timpeallacht, **Taispeáin ar scáileán an ghléis**, chun a léamha a thaispeáint ar scáileán féin an nóid, agus **Taispeáin Fahrenheit** chun a theochtaí a thaispeáint ansin i Fahrenheit. Tá **Scáileán cumhachta** ag Cumhacht don chuspóir céanna.

### Eatramh a roghnú

Is luachanna nominal iad seo, ní sceidil dhocht. Ar mhogall trioblóideach cúlaíonn an firmware go huathoibríoch go heatraimh níos faide bunaithe ar líon na nóid atá ar líne, mar sin ní gá duit lámh-choigeartú a dhéanamh orthu do mhéid an mhogaill. Leathnaigh iad d'aon ghnó amháin chun cadhnra a shábháil.


## Meadracha cáilíochta aeir

Tuairiscíonn nóid a bhfuil braiteoirí mais cháithníneach nó CO₂ acu sonraí cáilíochta aeir:

| Méadracht | Aonad | Cur síos |
|--------|------|-------------|
| PM1.0 | µg/m³ | Mais cháithníneach ultra-mhín |
| PM2.5 | µg/m³ | Mais cháithníneach mhín |
| PM10 | µg/m³ | Mais cháithníneach garbh |
| Innéacs VOC | 1–500 | Comhdhúile orgánacha luaineacha, ó Sensirion SGP40, SGP41 nó SEN5x |
| Innéacs NOx | 1–500 | Ocsaídí nítrigine, ó Sensirion SGP41 nó SEN5x |
| CO₂ | ppm | Tiúchan dé-ocsaíd charbóin |

Tuairiscíonn braiteoirí CO₂ cosúil leis an SCD4x a dteocht agus a dtaise féin freisin, a thagann chun cinn i dteannta na léamh thuas. Ó stair PM2.5 faigheann an aip luach **EPA NowCast AQI** freisin.

Tá dath ar léamh CO₂ de réir tromchúise (Maith → Stuama → Lag → Neamhshábháilte → Eacaigh). Féach [Meadracha Nóid — Cáilíocht aeir](node-metrics#meadracha-cáilíochta-aeir) le haghaidh na mbanda ppm cruinne, na ndathanna, agus mhionsonraí an AQI.

Is féidir sonraí cáilíochta aeir a fheiceáil mar chártaí faisnéise ar scáileán mionsonraí an nóid, a chairtiú thar am, agus a easpórtáil go CSV.

## Telemetry a fheiceáil

1. Téigh go **Nóid** agus roghnaigh nód.
2. Liostaíonn an rannóg **Telemetry** líne do gach cineál méadrachta — Gléas, Timpeallacht, Cáilíocht Aeir, Cumhacht, Óstach, PAX, agus an chuid eile — cibé an dtuairiscigh an nód seo é nó nach dtuairiscigh. Líonann líne le léamha, agus fásann cnaipe cairte uirthi, nuair a sheol an nód an cineál telemetry sin. Ciallaíonn líne folamh nach bhfuil aon rud tagtha, ní go bhfuil an braiteoir ar iarraidh. Is eisceacht í **Ithir & Uisce**: ní thaispeántar a líne ach nuair a thuairiscíonn an nód léamha ithreach nó uisce.
3. Úsáid an cnaipe cairte ar líne chun stair na méadrachta sin a oscailt, áit ar féidir leat frámaí ama a roghnú. Easpórtálann scáileáin Gléis, Timpeallachta, Cáilíochta Aeir, Cumhachta, Cáilíochta Comhartha agus Suímh a léamha freisin mar CSV.

![Scáileán mionsonraí nóid leis an roghchlár gníomhartha cairte telemetry oscailte](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Fabhtcheartú

- **Gan sonraí timpeallachta ag taispeáint?** Teastaíonn braiteoir fisiciúil nasctha leis an nód iargúlta (m.sh. BME280 ar I2C). Tá telemetry gléis (cadhnra, am ar lí) ar fáil i gcónaí, ach teastaíonn crua-earraí le haghaidh meadracha timpeallachta.
- **Léamha ársa?** Seiceáil an t-eatramh tuairiscithe — ciallaíonn eatraimh an-fhada (7200s+) go nuashonraítear sonraí go hannamh. Seiceáil freisin go bhfuil an nód iargúlta fós ar líne.
- **Coimhlint braiteora ar bhus I2C?** Roinneann roinnt braiteoirí seoltaí I2C. Má tá go leor braiteoirí agat ar an mbus céanna, seiceáil coimhlintí seoltaí in aschur dífhabhtaithe sraithe an nóid.

## Ábhair ghaolmhara

- [Meadracha Nóid](node-metrics) — féach sonraí telemetry ar scáileán mionsonraí an nóid
- [Socruithe — Modúil & Riarachán](settings-module-admin) — cumraíocht modúil telemetry
- [Aonaid & Lócail](units-and-locale) — aonaid taispeána teochta agus brú
