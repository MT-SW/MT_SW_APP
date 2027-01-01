---
title: Nascanna
parent: Treoir Úsáideora
nav_order: 2
last_updated: 2027-01-01
description: Connect your phone, desktop or browser to a mesh node over Bluetooth, USB, TCP/IP or WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Nascanna

Tacaíonn MT_SW le roinnt modhanna iompair chun cumarsáid a dhéanamh idir do fhón nó do ríomhaire agus nód.

## Bluetooth (BLE)

Is é Bluetooth Low Energy an modh nasctha réamhshocraithe agus is coitianta é ar Android.

### Péireáil Gléas

1. Cas ar do nód. Craolann formhór na nód thar Bluetooth a luaithe a thosaíonn siad, mar sin níl aon mód péireála le cur isteach. Tá Bluetooth as lasc ar nóid a bhfuil scáileán tadhaill datha acu, mar sin cas air ón roghchlár ar an scáileán sa nód féin ar dtús.
2. Oscail an aip agus téigh go dtab **Ceangail**.
3. Tapáil **Scan le haghaidh gléas Bluetooth**. Taispeánfar nóid MT_SW in aice leat sa liosta.
4. Roghnaigh do nód ón liosta.
5. Iarrann Android ort péireáil a dhéanamh. Má tá scáileán ag do nód, taispeánann sé PIN sé dhigit. Clóscríobh é sin isteach sa dialóg Android. Mura bhfuil scáileán ag do nód, is é `123456` an PIN.

![Gléasanna Bluetooth á scanadh, nód aimsithe sa liosta](../../assets/screenshots/connections_bluetooth_scan.png)

### Ceangal ó chód QR nó clib NFC

Tagann roinnt nód le cód nasctha, clóite ar lipéad nó taispeánta ar scáileán an nóid. Scan é le ceamara do fhóin, nó oscail an cnaipe snámhach ar an dtab **Ceangail**, tapáil **Scan Connect Code QR Code** agus cuir ar an gcód é. Glacann an cnaipe céanna leis an nasc greamaithe mar URL. Is féidir cód a bheith ó chlib NFC freisin: coinnigh an fón ar chlib a bhfuil an fhoirm `meshtastic://meshtastic/connections` den nasc air, nó roghnaigh **Scan Connect Code NFC** ón gcnaipe ar dtús. Fiafraíonn an aip an bhfuil tú ag iarraidh ceangal agus taispeánann sí seoladh an nóid, chomh maith lena PIN péireála mura bhfuil sé sa chód. Tapáil **Ceangail** agus cóipeálann an aip an PIN agus déanann sí péireáil. Suas go Android 16 cuireann an aip an PIN isteach duit, agus mura ligeann Android dó sin, iarrann an dialóg péireála air; ar Android 17 iarrann an dialóg péireála air, agus greamaíonn tú é. Roghchlár MT_SW: má chas tú air roghchlár an allmhairithe sa bharra uachtair (Socruithe, Gnéithe MT_SW), is é an roghchlár céanna an cnaipe plus ag barr an dtab **Ceangail** in ionad an chnaipe shnámhaigh. Ar iPhone/iPad scanann an roghchlár le ceamara (iarrann iOS cead ceamara) nó glacann sé leis an nasc mar URL; níl clibeanna NFC ar fáil ansin.

Ní oibríonn cód a scanadh nach cód nasctha MT_SW é, nó cód a bhfuil seoladh ann nach féidir leis an aip a úsáid, agus taispeánann sé "Ní cód nasctha MT_SW é an cód sin." agus ní nascann sé le haon rud. Teastaíonn óstach ó sheoladh líonra agus ainm calafoirt ó sheoladh USB. Déantar neamhaird de PIN sa chód nach sé dhigit é ó 100000 go 999999 (gan náid tosaigh), agus iarrann an péireáil air mar is gnách.

Chun cód nasctha a dhéanamh don nód a bhfuil tú nasctha leis, tapáil **Priontáil lipéad** ar chárta na nascadh. Priontálann sé lipéad nasctha ar phriontóir lipéad Niimbot D110 nó B1, ar an gcaoi chéanna a [bhfuil teagmhálaí priontáilte mar chlib ainm](nodes#printing-a-name-tag), agus ainmneacha an nóid in aice leis an gcód faoi bhanda SCAN TO CONNECT ar gach fad lipéid. Deir an líne is ísle conas a nascann scanadh (Bluetooth, Wi-Fi nó Ethernet, le « PIN » nuair a bhíonn ceann sa chód) agus cuireann sé ID an nóid leis nuair is féidir; tá ID an nóid ar líne ar leith ar chárta B1, agus deir a lipéad 70 mm conas a nascann scanadh faoin ainm ghearr, agus ID an nóid sa stiall ar bharr an bhoird. Feictear an cnaipe ar fhón Android le Bluetooth, le haghaidh nóid atá nasctha trí Bluetooth nó trí líonra; níl cód le roinnt ag nasc USB.

> 🔒 **Slándáil:** Nuair a bhíonn an nód nasctha thar Bluetooth agus go mbaineann sé péireáil amach le PIN seasta idir 100000 agus 999999, tá an PIN sin sa chód, agus is féidir le duine ar bith a scanann an lipéad péireáil leis an nód. Cas as **Cuir PIN na péireála san áireamh** sa leathanach priontála chun an seoladh amháin a phriontáil. Ní phriontáiltear an PIN mar théacs riamh, agus ní shocraíonn an aip ná ní athraíonn sí é riamh. Faigheann nód atá nasctha thar an líonra, nó nód a bhaineann péireáil amach le PIN randamach nó gan PIN, cód gan PIN.

Chun an modh péireála a athrú, nó chun Bluetooth a chasadh air do nód nach bhfuil sé air ag tús, oscail **Socruithe → Cumraíocht gléis → Bluetooth**. Féach [Socruithe — Gléas & Úsáideoir](settings-radio-user). Chun tuilleadh eolais a fháil, féach [cumraíocht Bluetooth](https://meshtastic.org/docs/configuration/radio/bluetooth) ar meshtastic.org.

Úsáid an roghnóir iompair — sraith cnaipí roinnte faoi chárta an nasctha — chun athrú idir iompar Bluetooth, Líonra agus USB (tá ceann amháin gníomhach ag an am):

![Scáileán na nasctha leis an roghnóir iompair ag taispeáint Bluetooth, Líonra agus USB](../../assets/screenshots/connections_transport_filters.png)

Ar chrua-earraí gan Bluetooth LE fágann an roghnóir **Bluetooth** ar lár, agus ar chrua-earraí gan óstach USB fágann sé **USB** ar lár. Nuair nach bhfuil ach **Líonra** fágtha mar iompar, bíonn an roghnóir folaithe.

> 💡 **Leid:** Má ní thaispeánann do nód é, seiceáil nach bhfuil sé ceangailte le fón eile cheana féin, nó as raon.

Ainmníonn an scáileán rud ar bith ar thaobh na haipe atá ag cur bac ar scanadh, agus an leigheas ceangailte leis:

| Cad a fheiceann tú | Cad atá i gceist leis |
|---|---|
| Cárta ag iarraidh **Gléasanna in aice láimhe** | Níor tugadh an cead. Iarrann **Tabhair cead** é; nuair a stopann Android ag iarraidh, athraíonn an cnaipe go **Oscail socruithe**. |
| **Tá Bluetooth as** | Tá an adapter díchumasaithe — oscailtear socruithe Bluetooth ón gcárta. |
| **Teastaíonn seirbhísí suímh le haghaidh scanadh Bluetooth freisin** | Android 11 agus níos sine amháin: tá an cead ag an aip ach tá lasc suímh an chórais as. |
| Gan aon chárta, agus **Níor chonacthas gléasanna Bluetooth** faoin gceannlíne | Níl aon rud ar an taobh seo ag cur bac ar an scanadh. Tá an nód as raon, as lasc, nó ceangailte in áit eile cheana féin. |

Tá an mhíniú sa chárta sin, ní sa rialú scanta: má tapáil tú **Scan le haghaidh gléas Bluetooth** tar éis diúltú amháin, iarrann Android arís air go díreach.

### Stádas na nasctha

Taispeánann deilbhín an taba **Ceangail** sa bharra nascleanúna staid na nasctha le dath:

| Deilbhín | Staid | Cur síos |
|------|-------|-------|
| 🟢 | Ceangailte | Nasc gníomhach leis an nód. Taispeánann an bhiáige an t-iompar atá in úsáid: Bluetooth, Wi-Fi nó USB |
| 🟠 | Ag ceangal | Ag ceangal, ag luchtú chumraíocht an nóid agus liosta na nód, nó ag atosú nasc tar éis titim le comhaireamh síos go dtí an chéad iarracht eile |
| 🔴 | Díchangailte | Gan aon nasc gníomhach, nó stop an aip ag iarraidh tar éis teip. Tapáil **Ceangail** chun triail eile a bhaint as |
| 🟡 | Gléas ina chodladh | Scoir nód a shábhálann fuinneamh a nasc Bluetooth chun codladh. Tá an aip ag fanacht go n-éirí sé agus go n-atosaíonn sé an nasc, ní theip uirthi |

Is iad seo na ceithre staid a mhúnlaíonn an aip. Tá "Gléas ina chodladh" gnách ar chumraíochtaí a shábhálann fuinneamh agus ní theastaíonn aon ghníomh uait.

Agus tú ag ceangal, taispeánann táscaire stádais an staid reatha nasctha — tapáil **Stop ag ceangal** chun an iarracht a thréigean:

![Stádas ag ceangal](../../assets/screenshots/connections_connecting.png)

Ainmníonn an líne stádais an chéim atá ar siúl: ceangal leis an ngléas, ansin a chumraíocht agus a liosta nód a luchtú. Déantar céim a mhaireann faoi leath soicind a scipeáil in ionad í a thaispeáint ar feadh tamaill ghearr. Tar éis titim, comhaireann sé síos go dtí an chéad iarracht eile. Ciallaíonn **Ag fanacht le nascadh** go bhfuil rud eile san aip ag úsáid na nasctha, mar nuashonrú firmware thar USB; tosaíonn an nasc nuair a chríochnaíonn sé sin. Nuair a theipeann ar iarracht, deir líne faoi cén fáth:

| Teachtaireacht | Cad is féidir a dhéanamh |
|---|---|
| Ní bhfuarthas an gléas | Cas ar an nód agus bog níos gaire dó. |
| Níorbh fhéidir ceangal | Díchuir an nód ó aip nó gléas eile ar bith. Mura ndéanann sé sin cabhair, bog níos gaire, nó déan dearmad ar an nód sna socruithe Bluetooth agus péireáil arís é. |
| Teastaíonn péireáil ón ngléas | Déan péireáil nuair a iarrann an córas air, leis an PIN ar scáileán an nóid, nó a PIN seasta mura bhfuil ceann socraithe. |
| Chuir an gléas an nasc ar ceal | De ghnáth tá péireáil ar iarraidh: bain triail eile as agus cuir isteach an PIN nuair a iarrtar air. |
| Theip ar an bpéireáil | Seiceáil an PIN agus déan péireáil arís. |
| Thit an nasc | Bog níos gaire. Leanann an aip ag triail arís. |
| Tá Bluetooth as | Cas air. Ar Android 11 agus níos sine luann an teachtaireacht seirbhísí suímh freisin, a theastaíonn ó scanadh ansin. |

Ní théann téacs earráide an chórais chuig an lógáil san aip, ní chuig an gcárta.

Nuair a bhíonn tú nasctha, taispeánann cárta an nasctha ainm agus leagan firmware an nóid, a neart comhartha thar Bluetooth, agus a réamhshocrú modem LoRa agus a réigiún, mar shampla "Raon Fada - Tapa · Stáit Aontaithe". Taispeánann nód a bhfuil socruithe modem saincheaptha aige **Saincheaptha** in ionad na réamhshocraithe. Tapáil an líne réamhshocraithe chun scáileán LoRa a oscailt.

Gan nód roghnaithe fós, deir cárta an nasctha **Níl gléas roghnaithe**. Deir paicéad nach bhfuil aon rud le liostú ann é faoina cheannlíne, le leid:

| Paicéad | Cad a thaispeánann sé |
|---|---|
| Bluetooth | **Níor chonacthas gléasanna Bluetooth**, agus "Cinntigh go bhfuil tú laistigh d'raon an ghléis." Tosaigh scanadh ón gceannlíne. |
| Líonra | **Níor chonacthas gléasanna líonra**, agus "Cinntigh go bhfuil tú ceangailte leis an líonra céanna leis an ngléas." Ní thaispeántar ach nuair nach bhfuarthas aon rud agus go bhfuil **Gléasanna líonra le déanaí** folamh. Fanann **Cuir gléas leis de láimh…** faoi. |
| USB | **Níor brathadh gléas USB**, agus "Ceangail gléas le cábla sonraí USB chun an port sraitheach a úsáid." I mbrabhsálaí, **Níor cuireadh gléas sraitheach leis**, ag tagairt do **Cuir gléas sraitheach leis…**. |

### Fadhbanna Bluetooth a réiteach

- **Nód gan aimsiú:** Cas Bluetooth as agus ar ais air. Ar Android 11 agus níos sine, seiceáil freisin go bhfuil seirbhísí suímh an chórais ar siúl. Ní thugann na scaoileadhanna sin torthaí scanta gan iad.
- **Níor thosaigh scanadh Bluetooth:** Bain triail eile as, agus cas Bluetooth as agus ar ais air mura dtarlaíonn sé arís.
- **Titeann an nasc:** Bog níos gaire don nód; seiceáil an bhfuil cur isteach ann.
- **Theip ar an bpéireáil, nó níor chríochnaigh an phéireáil:** Seiceáil go bhfuil cead **Gléasanna in aice láimhe** tugtha, agus déan péireáil arís.
- **Diúltaíodh don phéireáil:** Déan dearmad ar an ngléas i socruithe Bluetooth Android agus bain triail eile as.
- **Níorbh fhéidir nasc seasmhach a bhunú tar éis iarrachtaí arís is arís eile:** Stop an aip ag triail arís tar éis trí láimhseáil theipthe. Is minic a bhíonn nód a theipeann air anseo ag tuisle ar atheangal. Cas an nód as agus ar ais air, agus tapáil air arís ar an dtab **Ceangail** chun iarracht nua a thosú.

## Sraitheach USB

Soláthraíonn nasctha USB rogha sreangaithe, úsáideach do ríomhaire nó nuair nach bhfuil Bluetooth ar fáil.

### Socrú

1. Ceangail do nód le do fhón le cábla sonraí USB. Níl línte sonraí ar chábla luchtaithe amháin, agus ní thaispeánfar nód ar a leithéid riamh sa liosta.
2. Iarrann an aip cead USB. Tapáil **Ceadaigh**.
3. Déantar an nasc go huathoibríoch.

> ℹ️ **Nóta:** Teastaíonn tacaíocht OTG ar ghléasanna Android le haghaidh nasctha USB.

### Fadhbanna USB a réiteach

- **Cead USB diúltaithe:** Bain an nód as agus cuir isteach arís é. Iarrann Android arís ar nasc arís.
- **Gan nód sa liosta:** Seiceáil go n-iompraíonn an cábla sonraí seachas cumhacht amháin, agus go dtacaíonn an fón le OTG.

## TCP/IP (Líonra)

Tacaíonn roinnt nód mesh le nascacht Wi-Fi/Eathernet, rud a ligeann nasctha bunaithe ar TCP thar do líonra áitiúil. Faigh an nód ar do líonra ar dtús. Ceangail leis thar Bluetooth nó USB, oscail **Socruithe → Cumraíocht gléis → Líonra**, agus faoi **Roghanna Wi-Fi** cas ar **WiFi Enabled** agus iontráil an **SSID** agus an **Pasfhocal**. Ní thaispeántar scáileán an Líonra ach do nóid a bhfuil Wi-Fi nó Eathernet ina gcrua-earraí. Nuair a bhíonn seoladh ag an nód, fill ar ais agus ceangail leis thar an líonra.

### Ceangal thar an Líonra

1. Cinntigh go bhfuil an nód ar an líonra áitiúil céanna le do fhón nó do ríomhaire.
2. Ar an dtab **Ceangail**, roghnaigh **Líonra** sa roghnóir iompair.
3. Roghnaigh an nód ar dhá bhealach:
   - **Scan le haghaidh gléasanna líonra**: cas air seo chun nóid a dhéanann fógra ar an líonra áitiúil a aimsiú go huathoibríoch (mDNS / `_meshtastic._tcp`). Taispeántar na gléasanna aimsithe sa liosta; tapáil ceann chun ceangal.
   - **Cuir gléas leis de láimh…**: iontráil seoladh IP (nó ainm óstaigh) an nóid agus an calafort (réamhshocrú: `4403`), nó URL `ws://` nó `wss://` chun teacht air thar WebSocket (thíos).
4. Cuimhnítear ar sheoltaí líonra a úsáideadh roimhe seo faoi **Gléasanna líonra le déanaí** chun iad a athnascadh (brúigh agus coinnigh chun ceann a bhaint).

### WebSocket

Freagraíonn nód a bhfuil an firmware aige ag freastal ar API fóin WebSocket ag `/api/v1/ws`. Níl an firmware scaoilte ag freastal air fós. Iontráil a sheoladh mar URL, mar shampla `ws://192.168.1.50` nó `wss://meshtastic.local:9443`. Is é `/api/v1/ws` an conair réamhshocraithe, agus téann an calafort sa URL, mar sin ní úsáidtear an réimse calafoirt. Úsáideann nóid teastas féin-shínithe nach mbíonn an aip ag iontaobhú, mar sin ar Android agus ar deasc ceangail le `ws://`.

Mura bhfuil aon rud ag `/api/v1/ws` ar an nód, deir an aip nach dtacaíonn firmware an nóid le nasctha WebSocket fós agus gur chóir duit an firmware a nuashonrú nó ceangal thar TCP. Má dhiúltaíonn sé an nasc ar chúis eile, nó má tá conair eile ag an seoladh, deir an aip go gcaithfidh tú seiceáil go bhfuil an conair `/api/v1/ws` agus go bhfuil API WebSocket ag firmware an nóid. Diúltaíonn an aip seoladh WebSocket ar chalafort `4403`, API TCP an nóid, agus ar sheoladh a bhfuil a scéim ag teacht salach ar an gcalafort: `ws://` ar `443` nó `9443`, na calafoirt ar a freastalaíonn firmware TLS. Is é an gléas céanna iad seoltaí nach ndéanann difear ach i litriú chás na scéime nó an óstaigh, nó i gcalafort réamhshocraithe (`80` do `ws://`, `443` do `wss://`).

Úsáideann fionnachtain líonra mDNS, a oibríonn ach nuair a bhíonn do fhón agus an nód ar an líonra céanna. Mura bhfuil an fón ar Wi-Fi ar chor ar bith, tugann an aip rabhadh go bhféadfadh scanadh líonra gan aon rud a aimsiú. Ar Android 17 agus níos nuaí, teastaíonn **cead Líonra áitiúil** ón aip chun nód ar do Wi-Fi féin a bhaint amach ar chor ar bith, ní hamháin chun é a aimsiú, mar sin ní oibríonn seoladh a chlóscríobh de láimh timpeall ar chead diúltaithe. Tabhair an cead ón gcárta ar an bpaicéad Líonra, nó ó an roinn **Ceadanna** de **Socruithe**. Ní theastaíonn aon chead ó nód ar sheoladh poiblí, nó ó nód a shroistear thar VPN.

### Cathain an TCP a úsáid

- Tá an nód ar an líonra áitiúil céanna
- Triail le nód ionsamhlaithe
- Timpeallachtaí ina bhfuil fadhbanna cur isteach Bluetooth

### Soláthar Wi-Fi do mPWRD-OS

**Socruithe → Soláthar Wi-Fi do mPWRD-OS** uirlis ar leith agus níos cúng. Seolann sé dintiúir Wi-Fi thar Bluetooth chuig gléasanna **mPWRD-OS** amháin, ag úsáid a bpróiseas féin. Ní chumraíonn sé Wi-Fi ar nód mesh simplí. Tá sé ar fáil ar Android, ar dheasc agus ar an ngréasán.

1. Oscail an scáileán agus fan cé go gcuardaíonn an aip thar Bluetooth, ansin tapáil do ghléas sa liosta. Taispeánann gach líne ainm an ghléis agus a neart comhartha, agus a sheoladh Bluetooth nuair a thuairiscíonn an ardán é (Android, agus deasc ar Linux). Ar macOS, iOS agus sa mbrabhsálaí folaíonn an t-ardán an seoladh, mar sin roghnaigh de réir ainm. Tapáil **Scan arís** mura bhfuil an gléas liostaithe. I mbrabhsálaí osclaíonn **Roghnaigh gléas** liosta an bhrabhsálaí féin.
2. Taispeánann nasc a ainmníonn gléas de réir seoladh an seoladh sin agus cnaipí **Ceangail** agus **Cealaigh** ar dtús. Déan comparáid idir an seoladh agus an seoladh ar an ngléas, ansin tapáil **Ceangail**. Nuair nach dtuairiscíonn an t-ardán seoltaí, ní féidir an nasc a úsáid: deir an scáileán sin agus roghnaíonn tú an gléas féin.
3. Tapáil **Scan le haghaidh líonraí**, ansin roghnaigh líonra ó **Líonraí atá ar fáil**, nó cas air **Líonra folaithe** agus clóscríobh an t-ainm isteach i **Ainm an líonra (SSID)**.
4. Iontráil an **Pasfhocal** agus tapáil **Cuir i bhfeidhm**.
Nuair a théann an gléas isteach sa líonra, taispeánann an scáileán **Gléas Ceangailte** lena **Seoladh IP** (**IP ar fáil** nuair nach dtuairiscíonn sé ceann), agus cárta **Críochnaigh socrú an ghléis** leis an sínithe isteach réamhshocraithe agus cnaipe **Oscail cliant SSH**. Sínigh isteach thar SSH chun an t-ainm úsáideora agus an pasfhocal réamhshocraithe a athrú.

Má deir an scanadh **Níor aimsíodh líonraí** nó má theipeann air go hiomlán, bog an fón níos gaire don ghléas agus scanadh arís. Má thagann **Theip ar chumraíocht Wi-Fi a chur i bhfeidhm** ar ais, seiceáil an pasfhocal agus bain triail eile as.

## Tar éis do chéad nasc

Ní hionann a bheith nasctha agus a bheith in ann craoladh.

Tagann nód ón monarcha gan réigiún LoRa socraithe, agus ní chraoltar aon rud go socraíonn tú ceann. An chéad uair a cheanglaíonn tú leis an nód sin, oscailtear socrú treoraithe san aip, agus taispeánann an dtab **Ceangail** cárta **Socraigh do réigiún** a oscailfidh arís é. Tosaíonn an socrú ar réamhrá (**Ar aghaidh**, nó **Ní anois** chun imeacht) agus treoraíonn sé thú trí cheithre rogha sula dtaispeántar achoimre:

1. **Réigiún.** Cuardaigh an liosta don réigiún ina bhfuil tú. Molann an aip an ceann a mheaitseálann le do shocruithe teanga agus réigiúin; deimhnigh é nó roghnaigh ceann eile. Fanann **Ar aghaidh** ar fáil go dtí go roghnófar réigiún.
2. **Réamhshocrú.** Socraíonn an réamhshocrú modem raon agus luas an mesh, agus úsáideann gach duine ar mesh an ceann céanna. Scríobhann **Sábháil** an réigiún agus an réamhshocrú le chéile. Ar firmware níos sine ná 2.8 atosaíonn an nód tar éis sábhála, agus leanann an socrú ar aghaidh nuair a athnascann sé.
3. **Ainm.** Iontráil na hainmneacha a fheiceann daoine eile ina liostaí nód agus ar a léarscáileanna. Ar firmware a thairgeann é, tá **Teachtaireacht Stádais** ar an leathanach freisin. Scríobhann **Sábháil** na hainmneacha, agus téann **Scipeáil** ar aghaidh gan sábháil. Scipeálann oibreoirí ceadúnaithe an leathanach seo.
4. **Mesh in aice láimhe.** Ar nód leis an modúl [Mesh Beacon](discovery#beacon-mogaill), cas air **Éist le beacons** chun cuireadh ó mesh in aice láimhe a choinneáil, ansin tapáil **Glac páirt** nó **Cuir cainéal leis** ar cheann a chuala tú.

Scríobhann an socrú chuig an nód a bhfuil tú nasctha leis amháin, agus ach fad a mhaireann an nasc sin. Má dhúnann tú an socrú, ní oscailfaidh an aip arís é don nód sin ar a thoil féin. Nuair a bhíonn an réigiún socraithe, ní thaispeántar an cárta a thuilleadh. Tá líne ag an scáileán **Socruithe** don nód féin a deir **Socraigh an gléas** go dtí go socraítear an réigiún agus **Cuir socruithe gléis in eagar** ina dhiaidh sin.

Nuair a bhíonn an réigiún socraithe, tugann an dtab rabhadh freisin má tá an nód ar ghlacadh amháin: cárta **Tá an tarchur as**, a deir "Is féidir leis an ngléas seo glacadh ach ní sheolfaidh sé faic thar LoRa." Tapáil air chun an scáileán LoRa a oscailt agus cas ar **Tarchur cumasaithe** arís. Stopann réigiún gan socrú an nód ag craoladh cheana féin, mar sin luann an aip sin ar dtús agus coinníonn sí siar an cárta tarchuir go dtí go socraíonn tú réigiún.

Ní thaispeántar na cártaí seo ach don nód a bhfuil tú nasctha leis nuair nach bhfuil sé i mód bainistithe agus go bhfuil a shocruithe in-scríofa.

Chun tuilleadh eolais a fháil, féach [Socruithe — Gléas & Úsáideoir](settings-radio-user#cumraíocht-lora).

### Mód trédhearcach

Is é an gléas do chlár eile, mar shampla meshtasticd, nód sa mód trédhearcach. Pasálann sé fráma LoRa amha chuig an gclár sin agus ní dhéanann sé aon rud eile, mar sin ní oibríonn teachtaireacht, suíomhanna, nuashonruithe nód ná riarachán iargúlta ón aip.

Nuair a cheanglaíonn tú le nód a bhfuil an mód trédhearcach air, taispeánann an aip fógra le dhá rogha:

- **Cas as** glanann an mód trédhearcach agus fágann gach socrú LoRa eile mar a bhí. Stopann sé aon óstach a úsáideann an nód mar ghléas aige. Tuairiscíonn an aip rath nuair a dhearbhaíonn an nód go bhfuil an socrú as. Má deir an nód fós go bhfuil sé air, nó mura bhfreagraíonn sé, deir an fógra sin agus tairgeann sé **Bain triail arís**.
- **Fág air** dúnann an fógra. Fanann cárta **Tá an mód trédhearcach air** ar an dtab **Nascanna** ar feadh an nasc; tapáil air chun an fógra a oscailt arís. Taispeánann an fógra arís an chéad uair eile a cheanglaíonn tú leis an nód.

Agus an mód trédhearcach ar siúl, cuirtear cumadóir na teachtaireachta in ionad líne a deir go bhfuil an seoladh as, agus diúltaítear athsheoladh nó imoibriú leis an gcúis chéanna. Diúltaítear freagra a chlóscríobhtar i bhfógra teachtaireachta freisin, agus deir fógra cén fáth.

Is féidir leat an socrú a athrú freisin ar **Socruithe → LoRa**, ar an gcárta **Casta ar leith**, don nód a bhfuil tú nasctha leis. Deimhnítear go bhfuil sé as ansin ar an gcaoi chéanna: léann an fógra an socrú ar ais agus tuairiscíonn sé an toradh. Deimhnítear go bhfuil sé air freisin: críochnaíonn an sábháil nuair a thuairiscíonn an nód go bhfuil mód trédhearcach air. Déanann firmware nach dtacaíonn leis an mód trédhearcach neamhaird den socrú, agus deir an sábháil sin ansin.

Má athchuireann tú do chainéil ó nasc nó cód QR, nó má iompórtálann tú comhad cumraíochta, fágtar an modh trédhearcach mar atá sé ar an nód.

## Fógraí oiriúnacha

Ar Android 16 agus níos nuaí, tá líne **Fógraí oiriúnacha** ag **Socruithe** díreach os cionn an chuid faisnéise (in aice le bainistíocht fógraí na haipe). Cuireann sé rud amháin a roghnaíonn tú sa bharra stádais agus sa fhógra seirbhíse:

- **Stádas mesh:** gach rud faoi do nód — an nasc, cé mhéad nód atá ar líne, teachtaireachtaí neamhléite, ceallraí, am rith, ualach cainéal agus aer-am, trácht (seolta, faighte, lochtacha, dúblaigh, athsheolta), leibhéal torainn agus ualach crua-earraí: próiseálaí (CPU), RAM, flash, PSRAM agus neart comhartha Wi-Fi (cibé rud a thuairiscíonn an nód). Taispeánann an barra stádais na nóid ar líne, mar shampla `5/12`.
- **Rianaigh nód:** ceallraí, comhartha, ról, ualach cainéal agus aer-am, trácht agus ualach próiseálaí agus cuimhne an nóid roghnaithe (an rud a sheol sé go deireanach), nuair a chualathas é go deireanach, a hop agus a fhad ó do nód. Taispeánann an barra stádais a cheallraí, nó cé chomh fada ó chualathas é nuair nach dtuairiscíonn sé ceallraí. Roghnaigh an nód ó liosta le ceanán ar dtús, ansin an ceann a chualathas is déanaí, nó cuardaigh é de réir ainm.

Tapáil an líne chun ceann a thosú, chun dul go dtí an ceann eile, nó chun stopadh. Ní ritheann ach ceann amháin ag an am, agus tá sé as go dtí go dtosaíonn tú é. Ar shonraí nóid, tosaíonn **Rianaigh i bhfógraí oiriúnacha** rianú an nóid sin go díreach.

Agus ceann ar siúl, deir an líne cad a thaispeánann sé agus tá cnaipe **Stop** aige, agus tá gníomh **Stop fógraí oiriúnacha** ag an bhfógra seirbhíse féin. Cuireann ceachtar acu deireadh leis agus fágann an gléas nasctha; téann an fógra ar ais chuig a staid nasctha arferach agus staitisticí an mesh.

Coinníonn nasc briste é ar siúl agus taispeánann sé staid na nasctha go dtí go bhfillfidh an nód. Cuireann dícheangal, athrú nóid, nó nód rianaithe a scriosadh nó a neamhaird a dhéanamh, deireadh leis. Má deir an líne go bhfuil fógraí oiriúnacha as don aip, taispeánann Android é mar fhógra simplí go dtí go gceadaíonn tú iad i socruithe an chórais.

## Iompar an athnasctha

Athnascann an aip leis an nód roghnaithe deireanach ag tosú. Is féidir leat iompair a athrú ón dtab **Ceangail** am ar bith.

Freastalaíonn nód ar nasc WebSocket amháin ag an am. Nuair a ghlacann aip eile é ("Ghlac aip eile nasc WebSocket an ghléis seo"), nó nuair a dhúnann an nód é thar theachtaireacht a bhí ró-mhór, ní athnascann an aip go huathoibríoch, fiú nuair a thagann an líonra ar ais. Ceangail arís ón dtab **Ceangail** chun é a thógáil ar ais.

Chun dícheangal, tapáil an cnaipe dícheangail ar an dtab **Ceangail**:

![Dícheangail ón nód](../../assets/screenshots/connections_disconnect.png)

## Tíl Socruithe Tapa

Ar Android is féidir tíl **MT_SW_APP** a chur le Socruithe Tapa: tarraing anuas scáth na bhfógraí, tapáil an cnaipe eagarthóireachta (peann luaidhe), agus tarraing an tíl isteach san áit cheart.

- **Ceangailte** - tá an tíl air agus taispeánann sí gearrainm do nóid. Tapáil í chun dícheangal, mar an cnaipe dícheangail ar an dtab **Ceangail**.
- **Ag ceangal** - tá an tíl air agus deir sí "Ag ceangal". Tapáil í chun cealú.
- **Díchangailte** nó **Gléas ina chodladh** - tá an tíl as. Tapáil í chun athnascadh leis an nód a roghnaigh tú deireanach.
- **Níl gléas roghnaithe** - tapáil an tíl chun an dtab **Ceangail** a oscailt agus nód a roghnú.

Scaoileann dícheangal an nód roghnaithe, mar sin tar éis dícheangail oscailtear an dtab **Ceangail** ón tíl. Mura ligeann Android don aip athnascadh sa chúlra, oscailtear an aip ina ionad agus tosaíonn an nasc ón áit sin. Ar fhón faoi ghlas iarrann an tíl go dtí go n-aisghlasálann tú é ar dtús.

## Nasctha Deisce

Ar Deasc (Linux/macOS/Windows), tacaíonn an aip le:
- **Bluetooth (BLE)** — trí leabharlann Kable; oibríonn ar macOS, Linux agus Windows
- **USB sraitheach** — príomhmhodh na nasctha sreangaithe
- **TCP/IP** — do nóid atá nasctha leis an líonra, nó [WebSocket](#websocket) le URL `ws://`

Féach [Aip Deisce](desktop) le haghaidh sonraí ar ardáin ar leith agus ar ghearrbhealaí méarchláir.

## Nasctha Gréasáin

Sroicheann an aip ghréasáin gléas tríd na APInna Bluetooth agus sraithe féin an bhrabhsálaí, agus thar [WebSocket](#websocket) ar an líonra, mar sin braitheann an rud a thairgeann sé ar an mbrabhsálaí:

| Iompar | Oibríonn sé i |
|---|---|
| Bluetooth | Chrome, Edge agus Opera ar Windows, macOS, ChromeOS agus Android. Teastaíonn `chrome://flags/#enable-experimental-web-platform-features` ar Chrome ar Linux. |
| USB sraitheach | Chrome, Edge agus Opera ar ríomhaire. |
| Líonra | Gach brabhsálaí, chuig nód a fhreastalaíonn ar API fóin WebSocket. Ní féidir le brabhsálaí an nasc TCP ar chalafort `4403` a oscailt. |

Taispeánann an roghnóir ach na hiompair atá ag an mbrabhsálaí seo, agus ainmníonn cárta cad atá ar iarraidh agus cé na brabhsálaithe a bhfuil sé acu. Níl Bluetooth ná sraitheach ag Firefox ná Safari, mar sin tairgeann siad **Líonra** amháin.

- **Bluetooth:** Osclaíonn **Scan le haghaidh gléasanna Bluetooth** roghnóir gléasanna an bhrabhsálaí. Is é nód a roghnaíonn tú ansin an roghnú, agus nascann an aip láithreach. Nuair a theastaíonn péireáil ó nód, iarrann an córas a PIN, an ceann ar scáileán an nóid nó a PIN seasta.
- **USB sraitheach:** Ní thaispeánann an brabhsálaí ach na calafoirt a cheadaigh tú don suíomh seo a úsáid, mar sin ní thaispeántar nód plugáilte ar a sonrachán féin. Osclaíonn **Cuir gléas sraitheach leis…** roghnóir calafoirt an bhrabhsálaí, scagtha go dtí na sipí agus na boird USB sraitheach a úsáideann nóid mesh, agus nascann sé leis an gcalafort a roghnaíonn tú. Osclaíonn **Taispeáin gach calafort sraitheach…** é gan scagadh. Taispeántar bord aitheanta de réir ainm, mar RAK4631, agus calafoirt eile de réir a sipe nó a n-aitheantais USB.
- **Líonra:** Tógann **Cuir gléas leis de láimh…** URL `ws://` nó `wss://`, nó óstach nocht. Nascann óstach nocht ar chalafort `443` nó `9443`, na calafoirt ar a freastalaíonn firmware TLS, le `wss://`, agus ar chalafort `80` le `ws://`; ar aon chalafort eile úsáideann sé `wss://` nuair a osclaíodh an leathanach féin thar `https://` agus `ws://` ar shlí eile. Ar meshtasticd úsáid calafort `9443`: éisteann a `HTTPPort` simplí ar an nód féin amháin mura socraítear `HTTPBindAll`. Téann seoladh IPv6 idir lúibíní, mar shampla `[fd00::1]`. Níl scanadh líonra i mbrabhsálaí. Teastaíonn go nglacfaí le teastas an nóid ar dtús le haghaidh seoladh `wss://`: oscail `https://` agus seoladh agus calafort an nóid i gcluaisín, mar shampla `https://192.168.1.50:9443`, agus glac leis an rabhadh. Iarrann Chrome cead rochtain ar líonra áitiúil an chéad uair a shroicheann leathanach a osclaíodh thar `https://` nód; cuireann roinnt brabhsálaithe seoladh `ws://` ó leathanach den sórt sin ar ceal, mar sin úsáid `wss://` ansin. Ní insíonn brabhsálaí don leathanach cén fáth a theip WebSocket, mar sin liostaíonn teachtaireacht na haipe cad le seiceáil don seoladh a bhain sí triail as.

## Ábhair Ghaolmhara

- [Tús an Phointe](onboarding) — socrú agus ceadanna ar an gcéad lainseáil
- [Socruithe — Gléas & Úsáideoir](settings-radio-user) — Bluetooth, réigiún agus cumraíocht líonra
- [Teachtaireachtaí & Cainéil](messages-and-channels) — teachtaireacht do chéad teachtaireacht a sheoladh nuair a bheidh an nód nasctha
- [Nóid](nodes) — féach cé eile atá ar do mesh
- [Aip Deisce](desktop) — mionsonraí nasctha ar an deasc
- [Gléasanna tacaithe](https://meshtastic.org/docs/hardware/devices) — liosta iomlán de nóid chomhoiriúnacha ar meshtastic.org
