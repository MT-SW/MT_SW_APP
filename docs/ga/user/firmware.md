---
title: Nuashonruithe Firmware
parent: Treoir Úsáideora
nav_order: 13
last_updated: 2026-12-18
description: Update your node's firmware over Bluetooth, Wi-Fi, or USB — OTA process, version channels, pre-flight checks, and recovery.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Nuashonruithe Firmware

Coinnigh do nód mesh nuashonraithe leis an bhfirmware is déanaí le haghaidh gnéithe nua, socruithe earraí agus feabhsuithe slándála.

## Nuashonruithe a Sheiceáil

1. Oscail **Socruithe** don nód nasctha agus, faoi **Casta ar leith**, tapáil **Nuashonrú Firmware**. Ní thaispeántar an iontráil ach do nóid a bhfuil OTA ar a gcumas.
2. Osclaítear an scáileán le cárta do ghléis: a phictiúr agus a ainm, an firmware a ritheann sé, agus conas a chuireann an scaoileadh roghnaithe i gcomparáid leis: **Suas chun dáta**, **Tá leagan X ar fáil**, nó **Tá leagan X níos sine ná an firmware seo** nuair a dhéanfadh a shuiteáil an gléas a chúlú. Taispeánann **Casta ar leith** ar an gcárta an sprioc PlatformIO agus an ailtireacht, le haghaidh tacaíochta.
3. Faoin gcárta, roghnaigh cainéal scaoilte. Tá nótaí an scaoilte roghnaithe faoi chnaipe **Nuashonraigh**. Bíonn leagan níos nuaí ag an mbarr láithreach agus roghnaithe de réir réamhshocraithe, i MT_SW_FIRMWARE chomh maith, agus feictear cláir nua eisiúna sa liosta gan an aip a nuashonrú.

![Cárta an ghléis le nuashonrú ar fáil](../../assets/screenshots/firmware_radio_card.png)

Insíonn an aip duit freisin nuair a bhíonn an nód nasctha taobh thiar den scaoileadh cobhsaí is déanaí. Taispeánann an dtab **Ceangail** cárta **Nuashonrú firmware ar fáil** ag ainmniú an leagan suiteáilte agus an leagan cobhsaí, agus deir fógra an rud céanna uair amháin in aghaidh an nóid agus an scaoilte. Léann a chnaipe **Nuashonraigh** nuair is féidir leis an aip an nód a nuashonrú thar an nasc reatha, agus osclaíonn sé scáileán an Nuashonraithe Firmware leis an scaoileadh cobhsaí roghnaithe. Léann sé **Oscail Flasher MT_SW** nuair nach féidir.

## Modhanna Nuashonraithe

Roghnaíonn scáileán an Nuashonraithe Firmware an modh de réir mar atá an nód nasctha. Tá deilbhín an mhodha ar a chnaipe **Nuashonraigh**: Bluetooth, Wi-Fi nó USB.

| Nasc | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Líonra | — | Wi-Fi OTA | — |
| USB | Aistriú Comhad USB | — | Aistriú Comhad USB |

Nuair nach bhfuil modh sa tábla, deir an scáileán nach dtacaítear le nuashonruithe firmware ar an nasc seo. Nasc ar bhealach eile, nó úsáid an [Web Flasher](https://flasher.meshtastic.org).

### OTA (Thar an Aer) trí Bluetooth

An modh nuashonraithe is coitianta d'úsáideoirí Android:

> ⚠️ **Rabhadh:** Is féidir le cur isteach ar nuashonrú firmware an nód a fhágáil nach féidir leis tosú. Coinnigh an fón nó an ríomhaire in aice láimhe, agus an dá gléas faoi chumhacht go dtí go gcríochnaítear an nuashonrú.

1. Cinntigh go bhfuil do nód nasctha thar Bluetooth.
2. Téigh go scáileán an Nuashonraithe Firmware.
3. Roghnaigh **Cobhsaí**, **Alpha**, **Nightly** nó **Comhad Áitiúil**, agus roghnaigh an leagan firmware is mian leat.
4. Seiceáil an liosta **Sula nuashonraíonn tú, cinntigh go:** os cionn an chnaipe: go bhfuil an gléas luchtaithe nó plugáilte isteach, go bhfanann do fhón nó do ríomhaire in aice leis, agus go bhfanann an aip ar oscailt go dtí go gcríochnaítear. Thar Wi-Fi deir an dara líne "go bhfanann do fhón nó do ríomhaire agus an gléas ar an líonra céanna", agus thar USB "go bhfanann an cábla plugáilte".
5. Tapáil **Nuashonraigh**. Tosaíonn an nuashonrú láithreach. Le **Scrios an gléas le linn nuashonraithe** cas air, iarrann **Scrios agus nuashonraigh?** ar dtús. Le haghaidh **Comhad Áitiúil** léann an cnaipe **Roghnaigh Comhad Áitiúil** agus osclaíonn sé roghnóir an chomhaid.
6. Fan go gcríochnaítear an nuashonrú. Ainmníonn an scáileán an chéim ina bhfuil sé: **Ag ullmhú do ghléis**, ansin **Firmware á sheoladh**, agus ansin **Gléas á atosú**. Agus an aip ag cumarsáid leis an ngléas, taispeánann **Sonraí** cad atá á dhéanamh ag an aip ag an nóiméad sin.

![An liosta seiceála os cionn chnaipe an Nuashonraithe](../../assets/screenshots/firmware_checklist.png)

![Firmware á sheoladh, le dul chun cinn an aistrithe](../../assets/screenshots/firmware_sending.png)

Agus an nuashonrú á íoslódáil, á phróiseáil, á uaslódáil nó á fhíorú, fanann an scáileán ar siúl. Le linn nuashonraithe, lena n-áirítear athbhreithniú an bootloader, iarrann cnaipe nó comhartha an chúil nó an tsaighead sa bharra uachtair **Stop an nuashonrú?** le **Stop** agus **Lean ar aghaidh**. Fanann nód atá i lár nuashonraithe sa mód nuashonraithe go dtí go gcríochnaíonn tú nó go mbainfidh tú é ar ais. Is féidir leat tapáil **Seinn Chirpy Hop** freisin chun cluiche rite gearr a sheinm: tapáil chun léim, swipe síos chun crouch a dhéanamh. Fanann dul chun cinn an nuashonraithe le feiceáil os cionn an chluiche, agus filleann an cúl ar scáileán an nuashonraithe. Nuair a chríochnaíonn nó a theipeann ar an nuashonrú, stopann an cluiche agus tairgeann sé **Ar ais chuig an nuashonrú**. Coinnítear do scór is fearr ar an ngléas seo.

![Firmware ag seiceáil nuashonruithe](../../assets/screenshots/firmware_checking.png)

Seolann roinnt boird bootloader nach féidir leis nuashonrú Bluetooth a ghlacadh. Dóibh seo, taispeánann an scáileán cárta rabhaidh sular cuireann tú tús leis, le leid don bhord nuair a bhíonn ceann ann. **Ná taispeáin arís don gléas seo** á cheilt don nód sin. Nuair a chuireann bootloader stoc nRF teorainn ar luas an uaslódála, deir an scáileán é sin le linn an uaslódála, agus arís ar an scáileán rathúil, le nasc chuig Bootloader Meshtastic nRF52, a dhéanann nuashonruithe Bluetooth i bhfad níos tapa.

#### Scrios an gléas le linn nuashonraithe

Nuair a thairgeann an aip é, léiríonn lasc **Scrios an gléas le linn nuashonraithe** os cionn an chnaipe nuashonraithe. Is roghnú do gach nuashonrú é agus ní chuimhnítear air riamh.

| Modh | Cad a dhéanann scriosadh |
|---|---|
| BLE / Wi-Fi OTA | Athshocraíonn an gléas go socruithe monarchana nuair a dhearbhaítear an nuashonrú. Baintear gach socrú agus péireáil Bluetooth. |
| USB | Glanann sé flash an ghléis go hiomlán, ansin suiteálann sé an firmware roghnaithe ón tús. |

Ní thairgtear é do chomhad firmware áitiúil nó le linn nuashonraithe athshlánaithe; ritheann scriosadh USB an seicheamh cothabhála thíos (Android agus deasc). Thar USB tairgtear é do nóid nRF52 agus RP2040 amháin, agus nuair nach féidir leis an aip gléas a scriosadh go sábháilte, taispeántar an lasc faoi mhíchumas leis an gcúis. Ina dhiaidh sin teastaíonn socrú — agus péireáil — arís ón ngléas.

### Crua-earraí anaithnid: an cineál a roghnú

Nuair nach féidir leis an aip a insint cad é an chrua-earra (bord baile / PRIVATE_HW, nó calafort nó gléas roghnaithe gan nasc), taispeánann scáileán an nuashonraithe cnaipí **ESP32**, **nRF52** agus **RP2040**. Socraíonn an rogha cén suiteálaí a úsáidtear; ansin roghnaíonn tú do chomhad féin. Déantar cineál nach féidir a fhlashú thar an nasc reatha a liath. Gach leagan (cábla nuair a thacaíonn an córas leis). Gan nasc, ní thaispeántar na cnaipí ach tar éis **Ní ar an liosta (DIY nó eile)** a roghnú ag deireadh an liosta samhlacha. Ní thaispeántar an cheist agus an iontráil sin ach leis an gcomhad áitiúil, mar nach bhfuil aon rud le híoslódáil do bhord den sórt sin.

### ESP32 thar Bluetooth gan nasc leis an aip

Is féidir ESP32 oibre nach bhfuil nasctha leis an aip a roghnú sa liosta gléasanna Bluetooth (dtab "Gléas eile"), a samhail a thabhairt dó, agus é a fhlashú le comhad. Seolann an aip ansin an t-ordú mód OTA go díreach chuig an ngléas agus scríobhann an comhad thar Bluetooth.

Oibríonn sé ach má tá deighilt OTA ag an ngléas cheana féin (braitheann sé sin ar an gcaoi ar suiteáladh é; ní féidir leis an aip é a athrú). Gan í, diúltaíonn an gléas agus ní athraítear aon rud. Ní oibríonn sé ach an oiread ar ghléas a bhfuil an mód bainistithe air. Mura bhfuil deighilt OTA ann, ceangail an gléas le cábla agus déan suiteáil iomlán san aip (monarcha / comhad iomlán, nó do chomhad iomlán féin ón dáileadh againn). Scriosann suiteáil iomlán socruithe, cainéil agus eochracha, mar sin sábháil cúltaca de do shonraí ar dtús. Ina dhiaidh sin tá an deighilt OTA ann.

### OTA trí Wi-Fi (ESP32 ar líonra)

Nuair a bhíonn nód ESP32 nasctha thar an líonra seachas Bluetooth, tairgeann an aip **Wi-Fi OTA**, a chuireann an nuashonrú céanna thar TCP:

1. Ceangail leis an nód thar an líonra (féach [Nascanna](connections)).
2. Oscail scáileán an Nuashonraithe Firmware agus roghnaigh leagan.
3. Tapáil **Nuashonraigh**. Coinnigh an nód agus do fhón nó do ríomhaire ar an líonra céanna don aistriú ar fad.

Suiteálann Wi-Fi OTA íomhá aip ESP32, comhad `.bin`, seachas an `.uf2` a úsáideann nuashonrú USB. Roghnaíonn an aip an comhad ceart ón scaoileadh duit.

#### An chéad uair ar ESP32 le firmware MT_SW: an comhad iomlán (`-full.bin`)

Ní oibríonn nuashonrú thar an aer (OTA) ón aip seo ar ESP32 ach tar éis duit comhad speisialta iomlán (`-full.bin`) a fhlashú uair amháin.

- Flashail an comhad sin ó leathanach gréasáin: an web flasher bunaidh nó ceann eile. Ní oibreoidh sé é a flashail ón aip seo.
- **Rabhadh:** scriosann an comhad na socruithe go léir den ghléas. Déan cúltaca de na socruithe ar dtús, flashail an comhad ansin, agus athchóirigh na socruithe.
- Ina dhiaidh sin, oibríonn gach nuashonrú eile thar Wi-Fi ón aip seo.
- Má flashail tú an firmware bunaidh cheana féin leis an web flasher agus d'úsáid tú an rogha scriosta, tá é sin clúdaithe agat agus is féidir leat nuashonrú láithreach.
- Má theastaíonn `-full.bin` do do ghléas, iarr ar fhoireann MT_SW agus inis dóibh cén crua-earra atá agat.

Léirítear an fhaisnéis chéanna ar scáileán an Nuashonraithe Firmware nuair a roghnaíonn tú **Comhad Áitiúil** do ESP32.

### ESP32 thar USB (Android agus deasc)

**Rogha agus uirlisí:** "Nuashonrú bogearraí" nó "Suiteáil iomlán"; tá socruithe níos casta taobh thiar den rotha.

**Uirlisí ESP32 (Android agus deasc).** Cúltaca uathoibríoch de na socruithe sula flashálann tú (is féidir é a chasadh as), seiceáil go bhfeileann an comhad don deighilt, cúltaca iomlán cuimhne go comhad, faisnéis an tsglóis agus monatóir sraithe. Níor triaileadh ar ghléas. Tá eochracha an ghléis sna cúltacaí, mar sin ná roinn iad.

**Roghanna breise ESP32 thar USB.** Taobh thiar de rotha ESP32: uaslódáil comhbhrúite (ar siúl de réir réamhshocraithe), luas suas go 921600, seoltaí réidh do chomhaid bhreise agus scriosadh cuimhne le deimhniú. Léitear méid an flash ón sglóis. Níor triaileadh ar ghléas.

**Suiteáil ghlan ó scaoileadh thar USB.** Nuair a bhíonn suiteáil iomlán ar siúl, íoslódálann an aip .factory.bin an ghléis féin. Níor triaileadh ar ghléas.

Ceangail an gléas le cábla agus nasc leis thar USB. Scríobhann comhad feidhmchláir simplí an feidhmchlár amháin. Teastaíonn "Suiteáil iomlán" do chomhaid monarchana agus iomlána. Ceadaíonn mód casta seoladh, comhaid bhreise, flash a scriosadh (suiteáil iomlán amháin) agus scríobh níos tapa. Ní cheadaíonn iPhone/iPad seo.

### Nuashonrú USB san Aip

Nuair a bhíonn do nód nRF52 nó RP2040 nasctha thar **USB/sraitheach** (seachas Bluetooth), tairgeann scáileán an Nuashonraithe Firmware **Aistriú Comhad USB**. Atosaíonn an aip an gléas isteach sa mód nuashonraithe, ansin taispeánann sé **Nuashonraigh thar USB** mar chéimeanna uimhrithe: is críochnaithe an chéad cheann, an gléas a chur sa mód nuashonraithe, agus iarrann **Roghnaigh tiomántán** tiomántán an ghléis, ansin scríobhann an aip an comhad `.uf2` air. Ar an deasc léann an chéim sin **Sábháil firmware** agus sábhálann sí an comhad trí roghnóir comhad. Ní thaispeántar an rogha seo ach ar nasc USB/sraitheach. Níl sé ar fáil thar Bluetooth, agus níl bealach nuashonraithe USB san aip ag nóid ESP32.

![Nuashonrú thar USB mar chéimeanna uimhrithe, mar a thaispeánann an deasc iad](../../assets/screenshots/firmware_usb_steps.png)

Ritheann an aip ghréasáin an nuashonrú céanna thar Web Serial: atosaíonn sé an nód isteach i mód DFU agus sábhálann sé an `.uf2` trí dhialóg sábhála an bhrabhsálaí; roghnaigh tiomántán DFU an nóid ansin. Nuair nach bhfuil dialóg sábhála ag an mbrabhsálaí, tagann an comhad mar íoslódáil ina ionad, agus ní chríochnaíonn an nuashonrú go dtí go gcóipeálann tú chuig an tiomántán é. Is é an t-aon nuashonrú a thairgeann an aip ghréasáin; nóid Bluetooth agus ESP32 teastaíonn an aip Android nó deasc uathu, nó an [Web Flasher](https://flasher.meshtastic.org). Íoslódáiltear liosta na scaoileadh ar shuíomhanna amháin a cheadaíonn óstach an firmware é, mar sin nuashonraítear cóip fhéin-óstáilte den aip ghréasáin ó chomhad áitiúil.

Ní féidir comhad bootloader nRF ó dhíoltóir a thugtar mar `.zip` (m.sh. RAK WisBlock RAK4631) a chóipeáil chuig an tiomántán. Úsáid uasghrádú bootloader na haipe, nó flashail an `.zip` le huirlis DFU sraithe mar `adafruit-nrfutil`. Is féidir bootloader a thugtar mar `update-....uf2` a **shuiteáil** trí é a chóipeáil chuig an tiomántán; is mar sin a oibríonn uasghrádú bootloader na haipe féin. Taispeánann an aip leid nuair a bhaineann an bealach sraithe amháin leis.

### Scriosadh Monarchana agus Uasghrádú Bootloader

Ar nasc **USB/sraitheach**, is féidir gléasanna nRF52 agus RP2040 a ghlanadh mar chuid de nuashonrú — sin an rogha **Scrios an gléas le linn nuashonraithe** a tuairiscíodh níos luaithe ar an leathanach seo. Cuireann gléasanna nRF52 **Uasghrádaigh bootloader** freisin nuair a fhoilsítear bootloader uasghrádaithe don bhord; ní ritheann gléasanna RP2040 aon bootloader Adafruit, mar sin ní fheiceann siad riamh é. Suiteálann an t-uasghrádú [Bootloader Meshtastic nRF52](https://github.com/meshtastic/nRF52_Bootloader) an scaoileadh ainmnithe ar an gcárta.

Oibríonn an bheirt acu ar Android agus ar dheasc (ar dheasc roghnaíonn tú fillteán tiomántán an ghléis). Níl siad ar iPhone/iPad — úsáid an [Web Flasher](https://flasher.meshtastic.org) ar ríomhaire.

Roghnaigh leagan firmware sula ndéanann tú ceachtar acu: ceileann an aip an bheirt acu go dtí go roghnaítear scaoileadh, mar athshuiteáiltear an firmware tar éis an gléas a ghlanadh nó tar éis an bootloader nua a scríobh.

Scríobhann scriosadh USB agus uasghrádú bootloader beirt comhaid ina dhiaidh sin, mar sin iarrtar ort tiomántán nuashonraithe an ghléis a roghnú faoi dhó: uair amháin don íomhá scriosta nó bootloader, agus arís don firmware. Taispeánann gach pas a chéimeanna uimhrithe. Tosaíonn scriosadh a luaithe a tapáileann tú **Roghnaigh tiomántán** agus a roghnaíonn tú an tiomántán; taispeánann uasghrádú bootloader na leaganacha suiteáilte agus is déanaí ar dtús, agus ní scríobhtar aon rud go dtí go dtapáileann tú **Suiteáil bootloader**. Athshuiteálann **Scipeáil** an firmware gan é.

Léann an aip `INFO_UF2.TXT` ón tiomántán a roghnaíonn tú chun a dheimhniú gur tiomántán nuashonraithe an ghléis atá ann agus chun an bord a aithint sula scríobhtar aon rud.

Le haghaidh uasghrádaithe bootloader, léann an aip freisin leagan an bootloader suiteáilte ó `INFO_UF2.TXT` agus taispeánann sé in aice leis an scaoileadh is déanaí sula scríobhtar aon rud. Nuair nach dtuairiscíonn an firmware atá ag rith a bootloader, ní thaispeántar an leagan suiteáilte go dtí go n-atosaíonn an gléas isteach sa mód nuashonraithe. Má mheaitseálann an bheirt acu, fágtar an bootloader mar atá: tapáil **Ar aghaidh** chun an firmware a athshuiteáil. Nó roghnaigh **Suiteáil bootloader** chun é a scríobh, nó **Scipeáil** chun an firmware a athshuiteáil gan athrú.

![An bootloader suiteáilte agus is déanaí sula scríobhtar aon rud](../../assets/screenshots/firmware_bootloader_review.png)

Ar nRF52 caithfidh an aip a bheith ar eolas cheana féin cén stac Bluetooth a úsáideann do ghléas sula dtosaíonn sé, mar ní féidir leis an bootloader a léamh go dtí go n-atosaíonn an gléas. Mura féidir leis an stac a dhearbhú, diúltaíonn sé scriosadh agus treoraíonn sé chuig an [Web Flasher](https://flasher.meshtastic.org) ina ionad. Sa Web Flasher, is féidir stac Bluetooth mícheart a fhágáil nach bhfuil an nód inathnuaite ach le programálaí crua-earraí.

Nuair a bhíonn an tiomántán inléite, braitheann an chaoi a scriostar gléas nRF52 ar a bootloader:

- **Scriosann bootloaders níos nuaí iad féin.** Glacann bootloader a fhógraíonn tacaíocht scriosta monarchana i `INFO_UF2.TXT` (OTAFIX 2.4 agus níos déanaí) comhad scriosta amháin neamhspleách ar bhord. Glanann an bootloader do socruithe, cainéil, eochracha agus liosta na nód stóráilte é féin, fágann an firmware suiteáilte mar atá, agus tagann sé ar ais mar tiomántán nuashonraithe nóiméad nó dhó ina dhiaidh sin don chomhad firmware. Ar an mbealach seo níl aon rogha stac Bluetooth ann le déanamh go mícheart.
- **Teastaíonn scriosadh sonrach de stac Bluetooth ó bootloaders níos sine.** Orthu seo scríobhann an aip clár scriosta beag oiriúnach do stac Bluetooth do ghléis, agus tosaíonn sé trí chalafort sraithe. Má thuairiscíonn an tiomántán stac difriúil ón gceann a bhí ag súil leis, diúltaíonn an aip seachas tomhas a dhéanamh.

Roghnaíonn an aip an bealach ón méid a thuairiscíonn an tiomántán; ní roghnaíonn tusa é.

Mar a dhéantar thar Bluetooth, iarrann **Uasghrádaigh bootloader** cén bootloader is cóir a shuiteáil (féach thíos) agus cad is cóir a chur ar ais: **do chomhad .uf2 féin** nó an scaoileadh oifigiúil, a scríobhtar ach nuair a roghnaíonn tú é, tar éis rabhaidh.

### Leagan agus uasghrádú bootloader thar Bluetooth

Taispeánann nód nRF52 ar firmware a thuairiscíonn leagan a bootloader é agus é ag rith. Taispeánann cárta an ghléis ar scáileán an firmware ansin líne **Bootloader** leis an scaoileadh is déanaí in aice léi, ar aon nasc. Tuairiscíonn gach bootloader roimh 2.6.0 an luach céanna, mar sin léitear **Bootloader: níos sine ná 2.6.0** orthu. Ní thaispeántar aon líne do nód nach dtuairiscíonn leagan.

Tairgeann an scáileán **Uasghrádaigh bootloader** thar Bluetooth nuair a bhíonn na coinníollacha seo go léir fíor:

- tá an nód nasctha thar Bluetooth

Tar éis an cnaipe a thapáil, roghnaíonn tú **cé acu bootloader** is cóir a shuiteáil:

- **An leagan is déanaí** (réamhshocrú). Mura bhfuil sé ag an ngléas cheana féin, ní scríobhtar aon rud.
- **Leagan eile**, na cinn níos sine san áireamh, ón liosta scaoileadh a léitear ón idirlíon; seiceáiltear an íoslódáil lena suim seiceála.
- **Comhad bootloader féin**: `.zip` thar Bluetooth, `.uf2` thar USB.

Coinnítear an pacáiste bootloader is déanaí a íoslódáladh san aip: is féidir an ceann céanna a shuiteáil arís gan idirlíon, agus tá liosta na leaganacha ón íoslódáil is déanaí ar fáil. Íoslódáiltear an firmware bunaidh ón idirlíon fós.

Ar scáileán an nuashonraithe, coinníonn **Bootloaders sábháilte** pacáistí do 5 samhail ar a mhéad (leagan amháin in aghaidh na samhla) d'áiteanna gan idirlíon. Úsáidtear pacáiste sábháilte go huathoibríoch. Nuair a thagann leagan nua, íoslódálann **Nuashonraigh** é do na samhlacha sábháilte, athsholáthraíonn **Ionadaigh** samhail le samhail eile, agus saornaíonn **Scrios** spás. Tabhair do chomhad firmware féin.

Nuair a shábhálann tú, roghnaíonn tú an **samhail agus an leagan**. Nuair a thagann ceann nua, fiafraíonn scáileán an nuashonraithe an íoslódálfaidh tú é do gach samhail sábháilte, do cheann amháin, nó nach ea anois. **Bootloader de láimh** (bord nRF52 baile nó ceann gan samhail aitheanta) ligeann duit samhail agus leagan a roghnú, íoslódáil uair amháin nó é a shábháil, agus é a shuiteáil lena gcomhad firmware féin. Ní seiceáiltear ainm na samhla ansin: féadfaidh rogha mhícheart an gléas a dhéanamh neamhoibritheach.

**nRF le cábla** (Android agus deasc): le gléas nRF52, nasctha nó roghnaithe ón liosta, tairgeann scáileán an nuashonraithe **Nuashonraigh bootloader** agus **Scrios** (scrios amháin, nó scrios agus suiteáil an firmware). Atosaíonn an aip an gléas isteach sa mód nuashonraithe é féin (nasctha, nó roghnaithe ón liosta calafort); mura dtagann tiomántán chun cinn, brúigh RESET faoi dhó. Ansin roghnaigh an tiomántán. Thar Bluetooth is féidir bootloader a shuiteáil freisin ar ghléas roghnaithe gan nasc (**Nuashonraigh bootloader**).

**Scriosadh nRF52 thar Bluetooth (gach leagan).** Oibríonn cnaipe **Scrios** thar Bluetooth freisin, ar iPhone/iPad agus gan idirlíon: seolann an aip a chlár beag féin, a ghlanann socruithe, cainéil, eochracha, liosta na nód agus péireálacha ar nRF52840, agus ansin suiteálann sé an firmware nó fágann an gléas sa mód nuashonraithe. Ní bhogtar an bootloader; ní scriostar an chuimhne sheachtrach. Sula ndéanann tú scriosadh ar bith (le cábla freisin) iarrann an aip uair eile agus caithfidh tú bosca a tic. Níor triaileadh ar ghléas.

Nuashonrú: ní thuairiscítear mar theip níos mó gléas a atosaíonn le linn scríobh tiomántáin; leid chun USB a dhíplugáil le linn nuashonraithe bootloader. Cáilíocht aeir: innéacsanna VOC agus NOx.

Is féidir suas le 5 scaoileadh oifigiúil firmware a shábháil don allamuigh faoi rotha ar scáileán an nuashonraithe; le cábla tairgeann an aip an firmware a shuiteáil tar éis an bootloader.

Sábháiltear comhaid scriosta leis na bootloaders faoin rotha.

Tá cnaipe amháin **Nuashonraigh bootloader** ar an scáileán; osclaíonn samhail agus leagan a roghnú de láimh óna fhuinneog (láithreach thar Bluetooth). Léitear **Scrios** faoi mhíchumas nuair nach féidir é a úsáid.

Thar Bluetooth athatosaíonn cnaipe **Nuashonraigh bootloader** an gléas isteach sa mód nuashonraithe é féin (gach leagan).

Osclaíonn bootloaders sábháilte ón **rotha** i mbarra uachtair scáileán an nuashonraithe, le gléas ar bith (ESP32 freisin) nó gan gléas.

**Rabhadh:** is féidir le bootloader mícheart, damáiste nó níos sine an gléas a dhéanamh neamhoibritheach go buan. Teastaíonn "Tuigim an riosca" do leagan eile nó do chomhad féin. Ní féidir leis an aip a dheimhniú go bhfeileann do chomhad féin don bhord.

Fiafraíonn an aip freisin cad is cóir a shuiteáil tar éis an bootloader: **do chomhad .zip OTA féin** nó an scaoileadh bunaidh. Suitéiltear an bunaidh ach nuair a roghnaíonn tú é, tar éis rabhadh go gcaillfidh firmware eile (m.sh. MT_SW_FIRMWARE) feidhmeanna áirithe. Nuair a ritheann an gléas firmware níos nuaí ná na firmware oifigiúla, tairgtear do chomhad féin amháin.

Bain an cábla USB amach sula dtosaíonn tú. Le cábla ceangailte, tagann an bootloader nua mar thiomántán nuashonraithe, ní thar Bluetooth, agus ní féidir leis an aip an firmware a sheoladh.

Seolann an aip an bootloader nua thar Bluetooth, ansin suiteálann sé do chomhad nó an scaoileadh bunaidh, toisc go scriosann scríobh an bootloader é. Tógann an t-uasghrádú iomlán thart ar 10 nóiméad. Ina dhiaidh sin taispeánann an líne **Bootloader** an scaoileadh is déanaí.

Sula scríobhtar, fíoraíonn an aip an íoslódáil agus léann sé ainm an bhoird ón bootloader. Mura dteipeann ar an bpacáiste fíorú, ní scríobhtar aon rud. Thar Bluetooth oibríonn an t-uasghrádú ach ar bootloader a úsáideann DFU Dlí-Oidhreachta. Ar aon bootloader eile stopann an nuashonrú gan aon rud a scríobh, agus déanann an aip iarracht an nód a thabhairt ar ais chuig a firmware. Má fhanann sé sa mód nuashonraithe, féach [Nuashonrú Gafa](#nuashonrú-gafa). Má ainmníonn an bootloader bord eile nó gan aon bhord, ní scríobhtar aon rud agus atosaíonn an nód isteach ina firmware.

Is féidir nód nach dtagann ar ais thar Bluetooth tar éis an bootloader a scríobh a chríochnú ar bhealach amháin nó eile: suiteáil an firmware óna thiomántán nuashonraithe thar USB, nó dí-phlugáil é, athshocraigh é, agus úsáid **Atosaigh nuashonrú firmware** ar an dtab **Ceangail**.

### Cad a dhéanann bootloader nRF52

Déanann Bootloader Meshtastic nRF52 leagan 2.6.0 agus níos déanaí na nithe seo a leanas agus an tiomántán nuashonraithe suas.

- **Cúltaca.** Is cóip den firmware suiteáilte é `CURRENT.UF2` ar an tiomántán. Cóipeáil amach é chun cúltaca a dhéanamh, nó ar ais ar an tiomántán chun an firmware a athshuiteáil.
- **Scáileán.** Ar nód a bhfuil scáileán air, deir an teideal BOOTLOADER, ERASE, WRONG FILE nó NO FIRMWARE, agus taispeánann barra dul chun cinn an chóipeáil.
- **Tuairisc earráide.** Tar éis earráide taifeadann an bootloader uair amháin í, agus taispeánann an aip **Thuairiscigh an bootloader earráid:** leis na luachanna `id`, `pc` agus `info` an chéad uair a léann sé an tiomántán le linn nuashonraithe USB.
- **Comhad mícheart.** Diúltaítear comhad firmware nach féidir leis an mbord a ghlacadh mar WRONG FILE.
- **Cóipeáil briste.** Má tharraingítear an cábla le linn cóipeála, níl aon firmware ar an nód. Plugáil isteach arís é agus cóipeáil an firmware arís aon uair amháin.
- **Díomhaoin.** Tar éis 6 nóiméad gan ghníomhaíocht nuashonraithe, tosaíonn nód a bhfuil firmware aige é. Fanann nód gan firmware ag fanacht.
- **Boird le cnaipe amháin.** Níl cnaipe athshocraithe ag an T1000-E agus ag an MeshTracker X1. Coinnigh an cnaipe ar feadh thart ar 3 shoicind agus an nód ag tosú chun dul isteach sa mód nuashonraithe. Baintear an tiomántán as an ríomhaire chun imeacht gan comhad a chóipeáil. Ní theastaíonn cnaipe ó nuashonrú USB na haipe.

### Roghanna Eile Flashála

Le haghaidh athshlánaithe nó nuair nach bhfuil OTA ná USB san aip ar fáil:
- Úsáid an [Web Flasher Meshtastic](https://flasher.meshtastic.org)
- Nó an [uirlis CLI Meshtastic](https://meshtastic.org/docs/getting-started/flashing-firmware) ar dheasc

## Cainéil Leagan

| Cainéal | Cur síos |
|---------|-------------|
| Cobhsaí | Molta don chuid is mó d'úsáideoirí; scaoileadh tástáilte |
| Alpha | Scaoileadh réamhamhairc; féadfaidh earráidí a bheith ann |
| Comhad Áitiúil | Flashail comhad firmware a roghnaíonn tú féin, in ionad scaoileadh íoslódáilte. Léann an cnaipe **Roghnaigh Comhad Áitiúil**, agus iarrann an aip ort ainm an chomhaid a dhearbhú sula flashálann sé |

## Seicliosta Roimh-Nuashonraithe

Sula nuashonraíonn tú:
- [ ] Ceallraí os cionn 50%, molta. Ní thosaíonn an aip féin nuashonrú ach nuair a thuairiscíonn an nód 10% nó níos ísle
- [ ] Nasc seasmhach thar an modh a bhfuil tú ag nuashonrú leis: Bluetooth, Wi-Fi nó USB
- [ ] Taifead do shocruithe reatha (d'fhéadfadh siad athshocrú ar athruithe móra leagan)
- [ ] Seiceáil nótaí an scaoilte le haghaidh athruithe briseadh
- [ ] Nuashonraigh an aip MT_SW féin, roimh nó in éineacht le nuashonruithe firmware, chun comhoiriúnacht a chinntiú

## Tar éis an Nuashonraithe

Tar éis don firmware a scríobh, fíoraíonn an aip an nuashonrú agus fanann sí go dtagann an gléas ar líne arís:

![Gléas á atosú agus an aip ag fanacht go n-athnascfaidh sé](../../assets/screenshots/firmware_verifying.png)

Nuair a éiríonn leis an nuashonrú:
- Atosaíonn an nód go huathoibríoch
- Athbhunaítear an nasc Bluetooth
- Fíoraigh go bhfuil do shocruithe slán
- Deimhnigh an leagan nua ar chárta an ghléis ag barr scáileán an Nuashonraithe Firmware — taispeántar é freisin ar leathanach mionsonraí an nóid agus ar scáileán na Nasctha

![Nuashonrú firmware rathúil](../../assets/screenshots/firmware_success.png)

## Fadhbanna a Réiteach

### Nuashonrú Gafa

Má tá cosúlacht ar an nuashonrú go bhfuil sé reoite:
- Tabhair nóiméad dó. Tar éis an íomhá a scríobh, fanann an aip suas le **60 soicind** go dtagann an nód ar ais agus go dtuairiscíonn sé a leagan nua, mar sin tá sos ag an gcéim fíoraithe ag súil leis.
- Mura bhfuil sé fós gafa ina dhiaidh sin, cas an nód as agus ar ais air.
- Déan iarracht an nuashonrú arís.

Ciallaíonn an teachtaireacht **Sáraíodh an t-am fíoraithe. Níor athnascadh an gléas in am.** gur scríobhadh an íomhá ach nár tháinig an nód ar ais laistigh den fhuinneog sin. Fanann **Bain triail arís** don nód arís gan aon rud a scríobh, agus fágann **Déanta** an scáileán. Mura dtagann an nód ar ais fós, cas as agus ar ais air é, ansin oscail scáileán an Nuashonraithe Firmware arís agus seiceáil an leagan ar chárta an ghléis sula ritheann tú an nuashonrú arís.

### Níor chríochnaigh an nuashonrú

Nuair a stopann nuashonrú, léann scáileán **Níor chríochnaigh an nuashonrú** le cad atá le déanamh ansin. Nuair nach bhfuil ach míniú teicniúil ann, deir sé gur stop an nuashonrú sula raibh sé críochnaithe, agus taispeánann **Sonraí** an earráid sin. **Bain triail arís** seiceálann an nód arís; nuair a d'fhág nuashonrú Bluetooth é ag fanacht sa mód nuashonraithe, tairgeann an scáileán an nuashonrú athshlánaithe ina ionad.

![Earráid nuashonraithe firmware](../../assets/screenshots/firmware_error.png)

### Níor chuaigh do ghléas isteach sa mód nuashonraithe

Atosaíonn gléas nRF52 ar bootloader níos sine ná 2.6.0 go minic díreach isteach ina firmware nuair a iarrann nuashonrú Bluetooth air fanacht sa mód nuashonraithe. Deir an scáileán é sin nuair a bhíonn na coinníollacha seo go léir fíor: ghlac an gléas leis an iarratas atosaithe ón nuashonrú Bluetooth, níor aimsigh aon scanadh ina dhiaidh sin é sa mód nuashonraithe, tá a bootloader níos sine ná 2.6.0 nó gan tuairisc air, agus tá bootloader níos nuaí don bhord sin ag an aip. Nuashonraigh an bootloader thar USB, ansin bain triail eile as an nuashonrú Bluetooth: ar Android, ceangail an gléas leis an aip le cábla agus tapáil **Uasghrádaigh bootloader** ar **Nuashonruithe Firmware**; ó ríomhaire, lean [Nuashonraigh bootloader nRF52](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), osclaíonn an treoir **Foghlaim níos mó**. Má tá an bootloader cothrom le dáta cheana féin, déan dearmad ar an ngléas i socruithe Bluetooth an fóin, déan péireáil arís, agus bain triail eile as: is féidir le péireáil shean an gléas a choinneáil ó mhód nuashonraithe a iontráil freisin.

### Ní Thosaíonn an Gléas Tar éis Nuashonraithe

Is féidir le nuashonrú Bluetooth a stopann go páirteach an nód a fhágáil ag fanacht sa mód bootloader. Nuair a bhíonn an aip dínasctha, taispeánann an dtab **Ceangail** cárta **Críochnaigh nuashonrú** ag ainmniú an nóid. Tapáil **Atosaigh nuashonrú firmware** agus coinnigh an nód in aice láimhe ionas gur féidir leis an aip é a athflashail, nó díbir an cárta mura féidir an nuashonrú a chríochnú ón bhfón.

Má dúirt an aip leat nach féidir an nuashonrú Bluetooth a chríochnú, lean an treoir a thug sí: ceangail an nód thar USB agus sábháil an firmware ar a thiomántán nuashonraithe. Oibríonn uirlis DFU sraithe mar `adafruit-nrfutil` ó ríomhaire freisin. Ní féidir le bootloader nRF stoc nuashonrú thar an aer briste a chríochnú go hiontaofa.

Ar Bootloader Meshtastic nRF52 2.6.0 agus níos déanaí, is féidir nuashonrú Bluetooth briste a thosú arís, agus braitheann an áit a bhfanann an nód ar a chumhacht:

- Ar cheallraí, fanann sé ar an nuashonrú Bluetooth, mar sin is féidir le **Atosaigh nuashonrú firmware** teacht air.
- Plugáilte isteach i ríomhaire, taispeánann sé NO FIRMWARE agus tagann sé mar a thiomántán nuashonraithe, ní thar Bluetooth. Cóipeáil `.uf2` firmware do bhoird chuig an tiomántán, nó úsáid an [Web Flasher](https://flasher.meshtastic.org). Dí-phlugáil é chun atosú thar Bluetooth. Ní féidir tosú ar nuashonrú USB na haipe anseo.

Murach sin, mura dtosaíonn do nód:
1. Bain triail as nascadh thar USB le ríomhaire
2. Úsáid an web flasher sa mód athshlánaithe/DFU
3. Flashail leagan firmware atá ar eolas go bhfuil sé ceart
4. Seiceáil Discord an tionscadail bhunaidh le haghaidh céimeanna athshlánaithe a bhaineann leis an ngléas

### Rabhaidh Comhoiriúnachta

Ar nascadh, déanann an aip comparáid idir firmware an nóid agus dhá thairseach, agus freagraíonn sí go difriúil do gach ceann acu:

| Leagan firmware | Cad a fheiceann tú | Cad a tharlaíonn |
|---|---|---|
| Faoi **2.3.15** | **Teastaíonn nuashonrú firmware.** | Dínascann an aip ón nód. Ní oibríonn sí ar firmware chomh sean seo. |
| **2.3.15** suas go, gan **2.5.14** a chur san áireamh | **Teastaíonn nuashonrú firmware** | Fanann an nód nasctha, ach cuireann an dialóg bac ar an gcuid eile den aip go dtí go nuashonraítear an firmware. Ainmníonn sé na leaganacha suiteáilte, íosta agus cobhsaí is déanaí. Osclaíonn **Nuashonraigh firmware** scáileán an Nuashonraithe Firmware; dícheanglaíonn **Dínasc** an nód. |
| **2.5.14** nó níos nuaí | Ní thaispeántar aon rud | — |

Ní scipeáiltear teaghrán leagain nach féidir leis an aip a pharsáil mar "rómhó", mar sin ní dhíchonnaíonn léamh sealadach nód atá ag obair riamh.

## Ábhair Ghaolmhara

- [Nascanna](connections) — athnascadh tar éis nuashonrú firmware
- [Treoir suiteála firmware](https://meshtastic.org/docs/getting-started/flashing-firmware) — treoir iomlán suiteála firmware ar meshtastic.org
- [Gléasanna tacaithe](https://meshtastic.org/docs/hardware/devices) — seiceáil comhoiriúnacht firmware de réir gléis
- [CCA](https://meshtastic.org/docs/faq/) — ceisteanna coitianta ar meshtastic.org
