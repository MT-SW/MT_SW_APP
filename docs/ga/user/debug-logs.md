---
title: Loganna Dífhabhtaithe
parent: Treoir Úsáideora
nav_order: 22
last_updated: 2026-12-27
description: View and export the app's own debug logs from inside the app, and attach a capture to a bug report to help diagnose bugs — no adb required.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Loganna Dífhabhtaithe

Nuair a bhíonn rud ag dul mícheart, is iad loganna dífhabhtaithe na haipe an rud is úsáidí is féidir a chur i dtuairisc fabhtaí. Is féidir le MT_SW iad a **bhailiú duit, ón aip féin** — ní theastaíonn `adb` ná uirlisí deisce ar bith chun iad a bhailiú.

Oscail an **Painéal Dífhabhtaithe** ó **Socruithe → Casta ar leith → Painéal Dífhabhtaithe**.

Má tá tú ag cur eagrán isteach, easpórtáil do loganna (féach [Easpórtáil](#easpórtáil)) agus cuir an comhad `.txt` leis an tuairisc: tuairiscigh fabhtaí MT_SW trí **Socruithe → Tuairisc fabhtaí nó smaointe** (ár Discord, grúpaí agus an mesh); ní féidir leat é a thuairisciú ar [rianaitheoir saincheisteanna Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android/issues) ach amháin nuair a tharlaíonn an fabhta freisin san aip bhunaidh. Déanann gabháil logála a chlúdaíonn an nóiméad a tharla an fhadhb "nach n-oibríonn sé" a athrú go rud is féidir le forbróir a rianú i ndáiríre.

## Na trí chluaisín

Tá ceithre chluaisín ag an Painéal Dífhabhtaithe (is breiseán de MT_SW é **Loganna gléis**):

- **Paicéid** — an trácht mesh dhíchódaithe a sheol agus a fuair do nód (teachtaireachtaí ar leibhéal an phrótacail). Úsáideach chun iompar an mesh agus na conairí a dhífhabhtú.
- **Loganna aipe** — log dhiagnóiseach na haipe féin (*logcat* Android), lena n-áirítear rabhaidh, earráidí agus rian glaonna ón aip féin. Is iad seo de ghnáth na nithe a theastaíonn i dtuairisc fabhtaí.
- **Loganna gléis** — loganna beo a sheolann an gléas féin (an rud céanna ar a phort sraitheach), le cuardach, dathanna leibhéil agus easpórtáil. Cumasaigh "Loganna dífhabhtaithe" i socruithe slándála an ghléis ar dtús. Thar Bluetooth oibríonn sé le haon firmware; thar Wi-Fi agus USB ní oibríonn sé ach le firmware MT_SW.
- **Scátháin** — radharc beo ar scáileán an nóid nasctha le rialuithe iargúlta; féach [Scáthán](#scáthán).

Tá **easpórtáil** ag cluaisíní **Paicéid** agus **Loganna aipe** agus cruthaíonn siad comhad acu féin, mar sin is féidir leat an ceann ábhartha a fháil — nó an dá cheann.

## Paicéid a fheiceáil

Liostaíonn an cluaisín **Paicéid** gach paicéad logáilte; tapáil ceann chun é a leathnú, lena luchtchuid díchódaithe san áireamh nuair a bhíonn sí ann. Faoi chineál an phaicéid, taispeánann iontráil conas a bhí an raidió nasctha (**Bluetooth**, **Líonra**, **Sreafa** nó **Mód Taispeána**) agus cathain a thosaigh an nasc sin, agus **Athchluchtaithe ag an raidió** ar phaicéad a chuala an raidió sular nasc an aip. Ní thaispeánann iontrálacha a logáladh le leagan roimh 2.8.7 na sonraí seo.

- **Cuardach** — clóscríobh i **Cuardaigh sna loganna…** chun na meaitseálacha a aibhsiú, agus bog eatarthu leis na saigheada.
- **Scagairí** — cuir do scagairí téacs féin leis, nó roghnaigh ó **Scagairí réamhshocraithe**: ID do nóid féin, an seoladh craolta `!ffffffff`, `decoded`, dáta inniu, agus gach ainm calafoirt. Athraíonn an lasc meaitseála idir meaitseáil le haon scagaire amháin nó meaitseáil leo go léir.
- **Socruithe** — taispeánann an fhíneáil **Log paicéad**: ó uair go bliain, **Coinnigh go deo**, nó **Ná stóráil**, a scriosann, tar éis dearbhaithe, na paicéid stóráilte de gach raidió agus nach sábhálann aon cheann nua. Má roghnaítear tréimhse arís, cuirtear an log ar ais ar siúl. Tógtar cairteacha nóid, rianta suímh agus traceroutes ón log seo.
- **Glan loganna** — baintear na paicéid stóráilte de gach raidió tar éis dearbhaithe, leis an íocon scriosta. Sábhálfar paicéid nua fós.

San aip Android agus deisce, tá log paicéad ag gach raidió. Glanann **Glan loganna** agus **Ná stóráil** iad go léir. Feidhmíonn tréimhse níos giorra láithreach don raidió atá in úsáid agat, agus do log raidió eile laistigh de thart ar uair an chloig tar éis dó a athrú.

## Loganna aipe a fheiceáil

Taispeánann cluaisín **Loganna aipe** na líne log is nuaí ó **an aip seo amháin** — riamh ní aipeanna eile ar do fhón.

- **Cuardach** — clóscríobh sa bhosca cuardaigh chun na línte meaitseála amháin a scagadh.
- **Scagaire leibhéil** — cuireann na cnaipí **V / D / I / W / E** Verbose, Debug, Info, Warn agus Error ar a seal. Tapáil leibhéal chun é a cheilt; tapáil arís chun é a thaispeáint. Taispeántar línte Fatal i gcónaí.
- **Athnuaigh** — léann deilbhín an athnuachana na loganna is nuaí arís.

Déantar línte earráide agus rabhaidh a dhathú ionas go sálófar fadhbanna.

## Scáthán

Taispeánann cluaisín **Scáthán** scáileán an nóid nasctha. Léann sé **Gan nasc le gléas.** gan nasc, agus **Teastaíonn firmware níos nuaí le haghaidh scátháin scáileáin** nuair nach dtuairiscíonn an nód taispeántas; cuireann an D-pad eochracha chuig an nód fós sa chás sin.

- **Scáthán as / Ag scátháin** — leanann an lasc an scáileán go leanúnach, agus iarrann **Athnuaigh** fráma amháin. Ar thaispeántas e-ink is fearr **Athnuaigh**, toisc go nuashonraítear an scáileán go mall.
- **D-pad** — brúnn na heochracha saighde, **OK**, agus **Ar ais** cnaipí an nóid.
- **Méarchlár** — gabhann an cnaipe **Méarchlár** eochracha: stiúrann saigheada an nascleanúint, is é Enter OK, is é Esc ar ais, agus sroicheann téacs clóscríofa an nód. Ar nód gan painéal tadhaill, athraíonn tapáil ar an scáileán scátháin é freisin. Ar nód a bhfuil tadhall air, seolann tapáil nó tapáil agus coinnigh ar an íomhá tadhall, agus seolann swipe treo amháin.

Stopann an scátháin nuair a fhágann tú an cluaisín, agus tá na rialuithe as ar nód bainistithe.

Teastaíonn firmware níos nuaí ná 2.8.2 ar nód a rithfidh BaseUI chun scáthán a dhéanamh. Ní féidir scátháin a dhéanamh ar nóid InkHUD, agus ní féidir scátháin a dhéanamh ar nóid Meshtastic UI (MUI) ach amháin ar firmware a tógadh le scátháin MUI, nach gcumasaíonn aon scaoileadh, agus ar bhoird a bhfuil BaseUI in ann rith orthu freisin. Sruthaíonn nód MUI chuig nasc amháin ag an am, mar sin ní fhaigheann dara aip pictiúr go dtí go stopann an chéad cheann.

## Easpórtáil

Tapáil deilbhín an **íoslódála** chun na loganna reatha a shábháil go comhad. Taispeánann an aip rabhadh ar dtús faoi cad atá sa chomhad — dearbhaigh é, ansin roghnaigh cá rachaidh an comhad trí roghnóir comhad an chórais. Ainmnítear an comhad le stampa ama (mar shampla `meshtastic_logcat_20260701_143312.txt`) ionas nach scríobhann easpórtálacha arís agus arís eile thar a chéile. Cosnaíonn an rabhadh céanna easpórtáil an chluaisín **Paicéid**. Tar éis an rabhaidh iarrann an aip ar an bhformáid: téacs nó JSON (na sonraí céanna, gan eochracha agus pasfhocail, i bhfoirm struchtúrtha), do loganna paicéad, loganna gléis agus an logcat.

Tógann log paicéad mór am chun é a shábháil. Má stopann easpórtáil **Paicéid** go leath bealaigh, críochnaíonn an comhad le **Easpórtáil stoptha go luath: tá iontrálacha níos sine ar iarraidh**. Easpórtáil arís chun an log iomlán a fháil.

Cuir an comhad sin leis an tuairisc (féach thuas cá seoltar é).

> 🔒 **Príobháideachas:** Déanann easpórtálacha **ceiliúradh** go huathoibríoch ar eochracha príobháideacha, eochracha riaracháin, pasfhocail seisiúin agus PSKanna cainéal, agus cuireann siad bytes amha paicéad faoi cois. Fanann an chuid eile — d'fhéadfadh téacs do theachtaireachta, suíomhanna beachta agus sonraí nóid a bheith sa chomhad. Léigh é sula roinneann tú go poiblí é, agus roinn go príobháideach má tá aon amhras ort.

## Deisc

Níl logcat córais ag an aip deisce, mar sin taispeánann cluaisín **Loganna aipe** an t-aschur log a ghabh an aip féin. Oibríonn cuardach, scagadh agus easpórtáil ar an modh céanna. Gabhann tógálacha scaoilte línte Info, Warn agus Error; ní thaispeántar línte Verbose agus Debug ach i dtógálacha forbartha.

## Ábhair Ghaolmhara

- [Cabhair & Doiciméid san Aip](help-and-docs) — an doiciméadú seo a léamh as líne san aip
- [Nascanna](connections) — má is é an fhadhb go bhfuil tú ag ceangal le do nód ar dtús
