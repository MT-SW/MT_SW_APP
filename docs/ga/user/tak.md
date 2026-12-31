---
title: Comhtháthú TAK
parent: Treoir Úsáideora
nav_order: 10
last_updated: 2026-11-15
description: Interoperate with ATAK and WinTAK — CoT position sharing, TAK roles, and plugin setup.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# Comhtháthú TAK

Comhtháthaíonn MT_SW le éiceachóras Team Awareness Kit (TAK), rud a ligeann idirinoibritheacht idir nóid mogaill agus feidhmchláir TAK cosúil le ATAK agus WinTAK.

## Forbhreathnú

Ligeann an modúl TAK do nóid mogaill:
- Sonraí suímh a roinnt i bhformáid CoT (Cursor on Target) atá comhoiriúnach le TAK
- Feidhmiú mar bhaill foirne ar scáileáin léarscáile TAK
- Teachtaireachtaí PLI (Position Location Information) TAK a fháil

## Socrú

### Riachtanais

- ATAK (Android Team Awareness Kit), iTAK, nó WinTAK suiteáilte
- Do **Ról Gléis** nóid (Cumraíocht gléis) socraithe go **TAK** nó **Rianaire TAK** — is é seo a fhágann go dtaispeántar modúl TAK i Cumraíocht modúil ar chor ar bith
- Firmware 2.8.0 nó níos nuaí ar an nód. Glacann firmware níos sine le scríobh cumraíochta TAK agus ní stórálann sé riamh é, mar sin folaíonn an aip iontráil an mhodúil TAK faoin leagan sin fiú nuair a bhíonn an ról socraithe i gceart. Féach [Nuashonruithe firmware](firmware)

> ⚠️ **Rabhadh:** Níl an **seansoftware ATAK** mar chuid den chonair seo a thuilleadh agus ní féidir léi oibriú. Nascadh sé tríd an API AIDL trasphróiseas, a baineadh amach in aip 2.8.0; ritheann an seirbhís mogaill sa phróiseas amháin.
> Ná suiteáil é. Oibríonn an idiroibritheacht tríd an bhfreastalaí TAK áitiúil atá ag an aip féin
> agus an Tiontaire Mogaill go CoT,
> an dá cheann a dtugtar cur síos orthu sna codanna seo a leanas, le ATAK stoc ar an bhfón céanna nó WinTAK ar an ríomhaire céanna.

### Cumraíocht

Téigh go **Socruithe → Cumraíocht modúil → TAK (ATAK)**. Is é aitheantas TAK do chuid socruithe féin an modúl — ní hann do scoránaí cumasaithe ar leith anseo, mar is é an socrú **Ról Gléis** i gCumraíocht gléis a chasann TAK air. Craolann do nód an aitheantas seo, a thaispeántar ar léarscáileanna TAK.

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| Ról | Do ról oibríochtúil laistigh den fhoireann: Ball Foirne, Ceannaire Foirne, Ceannceathrú, Lannaire, Lia-leigheasóir, Breathnóir Chun Tosaigh, RTO, nó K9 | Réamhshocrú (Ball Foirne) |
| Foireann | Dath d'fhoirne ar léarscáil TAK, ceann de 14 dhath chaighdeánacha foirne TAK cosúil le Gorm, Dearg, Cian, nó Glas | Réamhshocrú (Cian) |

Ní socrú ar leith é d'ainm glaoch TAK. Úsáideann an firmware ainm fada do nóid.

Is dathanna caighdeánacha foirne TAK iad dathanna foirne, mar sin comhordaigh le do fhoireann TAK chun sannadh foirne comhsheasmhach a úsáid.

### Freastalaí TAK áitiúil

Is féidir leis an aip **freastalaí TAK áitiúil** a rith freisin ionas gur féidir le ATAK ar an **bhfón céanna**, WinTAK ar an ríomhaire céanna a rithfidh an aip deisce, nó ATAK/iTAK ar an iPhone nó iPad céanna, nascadh go díreach gan freastalaí TAK iargúlta. Ceanglaíonn an freastalaí leis an localhost amháin (`127.0.0.1:8089`) agus úsáideann sé TLS le fíordheimhniú deimhnithe frithpháirtí (mTLS), mar sin ní féidir gléasanna eile ar an líonra teacht air.

Oscail **Socruithe → Ardchéim → Freastalaí TAK**. Is socruithe aipe iad seo a stóráiltear ar an bhfón seo, agus sin an fáth go bhfuil siad in aice le **Nuashonrú firmware** agus **Painéal Dífhabhtaithe** in ionad faoi chumraíocht mhodúl TAK — agus sin an fáth nach dteastaíonn ról TAK ná firmware 2.8.0 uathu. Ar Android 17 agus níos nuaí, nuair a chasann tú air an freastalaí, iarrann sé an cead líonra áitiúil a theastaíonn uaidh chun a shocar a oscailt, agus míníonn sé an fáth ar dtús mura ndearna tú diúltú uair amháin. Mura mbeidh Android ag iarraidh arís, cas an freastalaí as arís agus tairgeann an aip socruithe na haipe a oscailt:

![Socruithe Freastalaí TAK áitiúil le scoránaí cumasaithe agus rogha easpórtála](../../assets/screenshots/tak_server_enabled.png)

- **Cumasaigh Freastalaí TAK áitiúil** — tosaíonn an freastalaí mTLS nach ligeann ach loopback ar phort **8089** do nascanna ATAK ón ngléas céanna. Ní thaispeántar **Tiontaire Mogaill go CoT**, **Cainéal Mogaill TAK**, **Easpórtáil** agus **Athghin Deimhnithe** ach fad a bhíonn sé ar siúl.
- **Staid** — faoin scoránaí: *As*, *Freastalaí TAK á thosú*, *Ag éisteacht ar 127.0.0.1:8089 — ag fanacht le ATAK*, líon na nascanna áitiúla cliant, *Ní rith an freastalaí TAK*, nó *Ní féidir an freastalaí TAK a thosú. Cas as agus air arís chun triail eile a bhaint as.* Má dhiúltaítear cliant toisc nach dtagann a theastas ón suiteáil seo, taispeántar rabhadh faoin staid; easpórtáil an pacáiste sonraí arís agus iompórtáil in ATAK é.
- **Tiontaire Mogaill go CoT** — as de réir réamhshocraithe. Nuair a bhíonn an freastalaí ag rith, sintéisíonn sé teagmháil CoT do gach nód i do bhunachar sonraí nód, ionas go dtaispeántar nóid mogaill rialta ar léarscáil ATAK mar theagmhálaithe. **Is é seo a tháinig in ionad infheictheacht nód an tsean-bhreiseáin** — gan é, ní thaispeántar ach nóid ról-TAK. Nuair a bhíonn firmware níos sine ná 2.8.0 ar an nód nasctha agus an lasc air, taispeánann fógra faoi go ndroichidítear suíomh agus teachtaireachtaí comhrá amháin go ATAK.
- **Cainéal Mogaill TAK** — roghnaíonn sé an cainéal mogaill a seoltar trácht TAK amach air (réamhshocrú: an príomhchainéal, innéacs 0). Glactar le trácht TAK isteach ó aon chainéal. Cuireann sé le socrú comhionann ar iOS agus sa bhreiseán oidhreachta ATAK.
- **Easpórtáil Pacáiste Sonraí TAK** — gineann sé pacáiste sonraí `.zip` ar féidir le ATAK a iompórtáil chun nascadh leis an bhfreastalaí seo. Déanann deilbhín na roinnte sa bharra uachtair an rud céanna. Tá na teastais sa phacáiste uathúil don suiteáil seo.
- **Athghin Deimhnithe** — eisíonn sé féiniúlacht nua freastalaí agus cliant tar éis deimhniú. Stopann gach pacáiste a easpórtáil tú roimhe seo ag obair, mar sin easpórtáil arís é agus athiompórtáil in ATAK é.
## Róil TAK

Iompraíonn nóid a bhfuil róil bhainteacha le TAK cumraithe orthu difriúil ó chliaint chaighdeánacha:

| Ról | Cur síos |
|------|-------------|
| **TAK** | Do nód atá péireáilte le gléas ATAK. Múchann sé go leor craoltaí rialta chun sruth pacáistí CoT a fhabhrú. |
| **Rianaire TAK** | Craolann sé PLI TAK go huathoibríoch, ag an eatramh a shocraíonn cumraíocht an tsuímh, agus múchann sé go leor craoltaí rialta. Oiriúnach do bhacáin suímh gan duine ag freastal orthu cosúil le feithiclí agus trealamh. |

> 💡 **Leid:** Úsáid **Rianaire TAK** do ghléasanna nach dteastaíonn uathu ach suíomh a thuairisciú (m.sh. nód feistithe i bhfeithicil). Úsáid **TAK** do ghléasanna a nglacann úsáideoirí páirt ghníomhach iontu in oibríochtaí TAK.

### Formáid CoT (Cursor on Target)

Úsáideann teachtaireachtaí TAK formáid XML Cursor on Target — caighdeán míleata chun sonraí feasachta sitheacha a roinnt. Tiontaíonn MT_SW a theachtaireachtaí protobuf inmheánacha go formáid CoT agus é ag droichead chuig córais TAK, mar sin ní theastaíonn aon tiontú formáide de láimh.

## Formáid sreangaithe (V1 / V2)

Tacaíonn MT_SW le dhá fhormáid sreangaithe TAK, roghnaithe go huathoibríoch bunaithe ar firmware an nóid nasctha — ní theastaíonn aon chumraíocht de láimh:

| Formáid | Comhoiriúnacht | Gnéithe |
|--------|--------------|----------|
| V1 (Oidhreachta) | Firmware 2.7.x agus níos sine | Ionchódú protobuf amh ar phort 72. Tacaíonn sé le roinnt suímh (PLI) agus comhrá (GeoChat) amháin — cuirtear imeachtaí CoT cruthanna, marcóirí, bealaí agus imeachtaí clóscríofa eile ar lár |
| V2 (Reatha) | Firmware 2.8.0+ | Ionchódú dlúth, zstd-chomhbhrúite ar phort 78. Cuireann sé cruthanna, marcóirí, bealaí, aerárthaí, casevac, éigeandáil, agus cineálacha tasc CoT leis gach rud a thacaíonn V1 leis |

Fós relaíonn nód pacáistí oidhreachta V1 ó nóid níos sine fiú nuair a rithfidh sé V2 é féin, mar sin leanann mogaill le firmware measctha ag obair.

## Úsáid le ATAK

Nuair a bheidh sé socraithe:
- Taispeánann nóid mogaill mar mharcóirí ar léarscáil ATAK le lipéid ainm glaoch
- Is féidir le teachtaireachtaí comhrá droichead a dhéanamh idir líonraí mogaill agus TAK
- Sreabhann nuashonruithe suímh go dhá threo idir MT_SW agus TAK
- Craolann nóid Rianaire TAK PLI go huathoibríoch — léirítear a suímh ar léarscáiluithe ATAK gan aon chumraíocht taobh ATAK
- Ar Android, sábhálfar bealaí a fhaightear ón mogall freisin mar phacáiste sonraí (`.zip`) i **Íoslódálacha**; iompórtáil in ATAK é chun an bealach a chur leis. Sábhálfar bealach a bhí ar an seoltóir a ghiorrú le „(incomplete)“ inar ainm, agus ní shábhálfar bealach a bhfuil pointe lasmuigh de chomhordanáidí bailí ann nó níos mó ná 64 pointe ann. Athscríobhann nuashonrú ar an mbealach céanna an comhad in ionad cóip eile a chur leis. Tar éis na haipe a athshuiteáil, sábhálann an chéad nuashonrú ar bhealach cóip athainmnithe amháin, agus scríobhann nuashonruithe ina dhiaidh sin thar é sin. Ar Android 9 agus níos sine téann an comhad chuig fillteán na haipe féin faoi `Android/data` ina ionad. Ní shábhálann an aip deisce comhaid bhealaigh

> ℹ️ **Nóta:** Teastaíonn ról nóid ar leith ó chomhtháthú TAK. Ní ghlacann nóid chliant chaighdeánacha páirt go huathoibríoch in oibríochtaí TAK — cé go dtaispeántar iad mar theagmhálaithe ar léarscáil ATAK nuair a bhíonn **Tiontaire Mogaill go CoT** cumasaithe.

## Fabhtcheartú

| Fadhb | Cúis | Réiteach |
|---------|-------|----------|
| Ní thaispeántar nód ar léarscáil ATAK | Socrú Róil Gléis mícheart, nó Tiontaire Mogaill go CoT as | Socraigh **Ról Gléis** an nóid go TAK nó Rianaire TAK. Chun nóid rialta (nach bhfuil ról TAK acu) a thaispeáint, cas **Tiontaire Mogaill go CoT** air freisin faoi **Socruithe → Ardchéim → Freastalaí TAK** |
| Tá nuashonruithe suímh as dáta | Gabhadh GPS caillte nó eatramh ró-fhada | Seiceáil stádas GPS; laghdaigh eatramh craolta an tsuímh i Cumraíocht suímh |
| Taispeánann ATAK "díchumasaithe" | Tá an freastalaí TAK áitiúil as, nó tá ATAK dírithe ar áit eile | Seiceáil go bhfuil **Cumasaigh Freastalaí TAK áitiúil** ar siúl, agus go bhfuil ATAK ag nascadh le `127.0.0.1:8089` — athiompórtáil an pacáiste sonraí easpórtáilte mura bhfuil tú cinnte |
| Cruthanna, marcóirí, nó bealaí nach ndroichidítear | Tá an nód seolta ar V1 oidhreachta (firmware 2.7.x nó níos sine) | Nuashonraigh firmware an nóid seolta go 2.8.0+ le haghaidh formáid sreangaithe V2 |
| Sonraí CoT gan sreabhadh | Mímheaitseáil cainéil | Caithfidh gach nód TAK a bheith ar an gcainéal céanna le ionchódú comhoiriúnach |

## Breithnithe slándála

> 🔒 **Príobháideachas:** Roinneann sonraí TAK do shuíomh agus d'fhaisnéis ainm glaoch. Glacann an modúl TAK leis an criptiú cainéil
> céanna is a úsáidtear le teachtaireachtaí mogaill eile — i dtimpeallachtaí íogair, úsáid cainéal le heochair
> neamhréamhshocraithe.

## Ábhair ghaolmhara

- [Socruithe — Modúil & Riarachán](settings-module-admin) — cumraíocht modúil TAK
- [Nóid](nodes) — róil TAK agus Rianaire TAK ar liosta na nód
- [Léarscáil & Pointí Bealaigh](map-and-waypoints) — suímh nóid ar an léarscáil
