---
title: Ag tosú
parent: Treoir Úsáideora
nav_order: 1
last_updated: 2026-12-18
description: First-launch setup — permissions, onboarding flow, and next steps after connecting your node.
aliases:
  - first-launch
  - setup
  - intro
---

# Ag tosú

Clúdaíonn an leathanach seo sreabhadh na chéad seolta d'aip Android MT_SW, cad ar leor gach cead, agus conas dul ar ais chucu níos déanaí.

## An chéad seoladh

Nuair a osclaíonn tú an aip den chéad uair, treoraíonn an aip tú trí shreabhadh réamhrá a chumraíonn ceadanna agus socruithe bunúsacha. Cuir gach céim i gcrích in ord nó scipeáil í — níl aon rud anseo tairiscint aon-uaire. Is féidir gach cead a athbhreithniú agus a dheonú níos déanaí ó rannóg **Ceadanna** de **Socruithe** laistigh den aip.

### Scáileán fáilte

Cuireann an scáileán fáilte MT_SW i láthair le trí líne ghnéithe:

| | |
|---|---|
| **Fan i do nasc áit ar bith** | Cumarsáid as raon na gcumarsán gan seirbhís ceallach leis do chairde agus do phobal. |
| **Cruthaigh do líonraí féin** | Socraigh líonraí príobháideacha mogaill go héasca le haghaidh cumarsáide slán agus iontaofa i gceantair iargúlta. |
| **Rianaigh agus roinn suímh** | Roinn do shuíomh i bhfíoram agus coinnigh do ghrúpa córasach le gnéithe GPS comhtháite. |

Tapáil **Cuir tús leis** chun dul tríd an sreabhadh socraithe.

![Scáileán fáilte](../../assets/screenshots/onboarding_welcome.png)

## Ceadanna

Iarrann an aip roinnt ceadanna le linn na socraithe. Freastalaíonn gach ceann ar chuspóir ar leith, agus tá cuid acu riachtanach don fheidhmiúlacht croí.

### Cead Bluetooth

Is é Bluetooth an príomhbhealach nasctha idir do fhón agus nód mogaill. Taispeánann an scáileán **Bluetooth** cad a fhaigheann tú leis an gcead:
- **Aimsiú** — gléasanna MT_SW in aice leat a aimsiú agus a aithint.
- **Cumraíocht** — socruithe agus cainéil do ghléis a bhainistiú gan sreang.

Ar Android 12 agus níos nuaí, iarrann Android uair amháin, ar **Gléasanna in aice láimhe**, agus clúdaíonn an deonú amháin sin gach scanadh agus nascadh. Murach sin, beidh ort nascaí USB nó TCP a úsáid ina ionad. Ar chrua-earraí gan Bluetooth LE, scipeálann an tsocraí an scáileán seo.

### Cead suímh

> ℹ️ **Nóta:** Ní theastaíonn suíomh do Bluetooth ar Android 12 agus níos nuaí. **Android 11 agus níos sine** taispeánann siad céim suímh amháin, ar scáileán Bluetooth, in ionad dhó — scaoileann na leaganacha sin scanadh Bluetooth mar chumas suímh, agus mar sin iarrann an aip Suíomh in ionad "Gléasanna in aice láimhe". Iarrtha faoi dhó mhúchfadh sé ar Android an dialóg ar fad ag pointe amháin (diúltú dara huair ar Android 11; an bosca "Ná hiarr arís" ar Android 10 agus níos sine). Ar **Android 12 agus níos nuaí** tá an dá cheann ar leith: tá "Gléasanna in aice láimhe" dearbhaithe `neverForLocation`, agus ní chuireann diúltú do Shuíomh cosc ar nód a aimsiú nó nascadh leis.

Úsáideann MT_SW do shuíomh freisin chun:
- Do sheasamh a thaispeáint ar léarscáil an mhogaill
- Fad chuig nóid eile a ríomh
- Do chomhordanáidí GPS a roinnt le baill eile den mhogall (má tá sé cumasaithe)

Ar Android 12 agus níos nuaí, roghnaigh **Beacht** chun do sheasamh a roinnt leis an mogall: ligeann cead measta fós tú a thaispeáint ar an léarscáil, ach teastaíonn suíomh beacht le haghaidh roinnte seasaimh.

Deonaigh **"Agus an aip á húsáid"**. Ní iarrann an aip suíomh cúlra — níl `ACCESS_BACKGROUND_LOCATION` ina manifeist — mar sin ní thairgeann Android rogha "I gcónaí", agus tarlaíonn nuashonruithe suímh agus an aip sa tulra nó ag rith a seirbhíse tosaigh.

Má dhiúltaíonn tú, fanann an chuid eile den aip ag obair: ar Android 12 agus níos nuaí, ní théann Bluetooth i bhfeidhm agus ní díchumasaítear ach suíomh léarscáile agus roinnt suímh. Ar Android 11 agus níos sine, stopann scanadh Bluetooth freisin, toisc gurb é sin an cead a choinníonn Android air — agus ní mór **Seirbhísí Suímh** an chórais a bheith ar siúl freisin chun go dtabharfaidh scanadh aon rud ar ais.

### Cead fógraí

Cuireann fógraí in iúl duit faoi:
- Teachtaireachtaí isteach ó chainéil agus teachtaireachtaí díreacha
- Nóid nua ag teacht isteach sa mhogall
- Cadhnra íseal ar nód cianda

Is féidir sainroghanna fógraí a mhionchoigeartú níos déanaí i socruithe córais Android — cruthaíonn an aip cainéal fógra ar leith do gach catagóir (agus cúpla ceann inmheánach, mar an tseirbhís chúlra), mar sin is féidir leat iad a chumasú nó a thost ar leithligh.

### Cead foláireamh criticiúil

Is fógraí ardtosaíochta iad foláireamh criticiúil a bhriseann tríd Ná Cuir Isteach — le haghaidh foláireamh éigeandála mogaill agus teachtaireachtaí práinneacha.

Ní ceist cead rith-ama í an chéim seo. Níl dialóg deonaithe/diúltaithe ann: osclaíonn an cnaipe leathanach socruithe chórais Android d'in-chainéal **Foláireamh fógra** na haipe, áit a chasann tú an iompar briste tríd ort féin. Tapáil **Cumraigh foláireamh criticiúil** chun an leathanach sin a oscailt, nó **Scipeáil** chun dul ar aghaidh — is féidir leat an leathanach céanna a bhaint amach níos déanaí ó shocruithe fógraí Android do MT_SW. Ní thaispeántar an chéim seo ach más ceadaigh tú fógraí ar an scáileán roimhe — scipeáil nó diúltaigh dóibh agus críochnaíonn an tsocrú ansin.

### Athbhreithniú ar cheadanna níos déanaí

Achoimríonn rannóg **Ceadanna** de **Socruithe** cá bhfuil gach cead rith-ama. Ar Android 12 agus níos nuaí liostaíonn sé cúig cinn: **Cead gléasanna in aice láimhe** (Bluetooth), **Cead suímh**, **Fógraí na haipe**, **Cead ceamara** (scanadh cainéal, teagmhála agus cóid QR nasctha) agus **Cead líonra áitiúil** (nóid a aimsiú agus a bhaint amach ar do líonra Wi-Fi). Ar ghléas gan Bluetooth LE, fágtar an tsraith **Cead gléasanna in aice láimhe** ar lár. Ar Android 11 agus níos sine clúdaíonn sraith amháin **Cead suímh** Bluetooth agus suíomh araon, mar sin tá ceithre cinn ann. Ní iarrtar an dá cheann dheireanacha le linn na socraithe riamh, ach amháin nuair a theastaíonn siad ó ghné den chéad uair.

Léiríonn an rannóg *Gach ceadaithe* nuair a dheonaítear gach cead, *Níl aon rud ag teastáil uait* nuair nach bhfuarthas iarratas ar roinnt de cheana, agus ainmníonn sí líon nuair a dhiúltaítear ceann — ar an bpointe sin leathnaíonn sí í féin. Tapáil an tsraith chun í a leathnú nó a cumadh ag am ar bith:

| Staid | Cad a dhéanann an tapáil ar an tsraith |
|---|---|
| **Ceadaithe** | Osclaíonn sé scáileán an chórais, ionas gur féidir leat é a athbhreithniú nó a aisghairm |
| **Níor iarradh fós** | Iarrann sé é |
| **Diúltaithe — roghnaigh chun ceadú** | Míníonn sé cad is cuspóir don chead, ansin iarrann sé arís má aontaíonn tú |
| **Bactha — roghnaigh chun socruithe córais a oscailt** | Ní thaispeánfaidh Android a dhialóg níos mó, mar sin osclaíonn sé an leathanach ar féidir leat é a chasadh air arís ansin |
| **Ní theastaíonn sé ar an leagan seo de Android** | Níl aon rud — níl an cead ann ar do ghléas |
| **Garshuíomh amháin** | Taispeántar ar an tsraith suímh nuair a bhíonn roinnt suímh ar siúl agus nuair nach dtugann Android ach suíomh measta. Teastaíonn suíomh beacht le haghaidh roinnte |

Is é fógraí an rud is tábhachtaí. Má dhiúltaíonn tú dóibh le linn na socraithe, is é an tsraith seo an bealach ar ais: stopann Android ag taispeáint an dialóig tar éis diúltaithe láidre (dara diúltú), agus ag an bpointe sin athraíonn an tsraith seo go **Bactha** agus treoraíonn sí chuig leathanach socruithe an chórais thú. Ní thaispeántar an leid fógraí ach ar Android 13 agus níos nuaí — ar leaganacha níos sine bíonn fógraí ar siúl de réir réamhshocraithe agus bainistítear iad ó shocruithe Android féin.

## Tar éis na socraithe

Tar éis duit ceadanna a dheonú, osclaíonn an aip an príomh-chomhéadan. Is é an chéad ghníomh ba cheart duit a dhéanamh nasc le nód mogaill — féach [Naisc](connections) le haghaidh treoracha mionsonraithe. Osclaíonn nód nach bhfuil réigiún LoRa aige fós socrú treoraithe an chéad uair a nascann tú é — féach [Tar éis do chéad nasc](connections#tar-éis-do-chéad-nasc).

> 💡 **Leid:** Mura ndearna tú ceadanna a scipeáil le linn na socraithe, oscail rannóg **Ceadanna** de **Socruithe** san aip. Liostaítear gach cead rith-ama ann lena staid reatha agus bealach ar ais chuige — lena n-áirítear fógraí, nach n-iarrfaidh an córas air arís ar a chuid féin.

Tugann gnéithe cead iarratas i gcomhthéacs freisin. Ar an gcluaisín **Nasc**, taispeánann cárta os cionn liosta na ngléasanna cad is cuspóir don chead Bluetooth agus tairgeann sé **Deonaigh cead**; nuair a stopann Android ag iarraidh, athraíonn an cnaipe sin go **Oscail socruithe**.

## Ar Google TV

> Níl an leagan teilifíse á eisiúint againn faoi láthair.

Suiteálann an aip ar Google TV agus oibríonn sé leis an gcianrialtán amháin. Críochnaíonn an tsocrú tar éis chéim Bluetooth. Taispeántar fócas mar fháinne, agus osclaíonn liostaí na nód agus na dteagmhálaithe ar a gcéad sraith; cuireann **Ar ais** ó ábhar scáileáin an cluaisín gníomhach ar aghaidh, agus cuireann an dara **Ar ais** abhaile thú. Ar an léarscáil, tosaíonn **Roghnaigh** panning leis an D-pad, cuireann **Roghnaigh** arís zúmáil isteach, coinneáil air zúmálann sé amach, agus fágann **Ar ais** an léarscáil. In **Cainéil**, tá **Bog suas**, **Bog síos** agus **Scrios** in aice le gach cainéal.

Nua i líonraí mogaill? Clúdaíonn [treoir thosaithe](https://meshtastic.org/docs/getting-started) ar meshtastic.org roghnú crua-earraí, cumraíocht tosaigh nóid, agus do chéad socrú mogaill.

## Ábhair ghaolmhara

- [Naisc](connections) — péireáil do chéad nód
- [Teachtaireachtaí & Cainéil](messages-and-channels) — do chéad teachtaireacht a sheoladh
- [Nóid](nodes) — féach cé eile atá ar do mhogall
- [Léarscáil & Pointí Bealaigh](map-and-waypoints) — suímh nóid a fheiceáil
- [Socruithe — Gléas & Úsáideoir](settings-radio-user) — do nód agus próifíl úsáideora a chumrú
