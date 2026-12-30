---
title: MQTT
parent: Treoir Úsáideora
nav_order: 11
last_updated: 2026-12-26
description: Bridge your mesh to the internet — MQTT broker setup, encryption layers, and map reporting.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

Nascann MQTT do líonra mogaill leis an idirlíon, rud a ligeann cumarsáid ar raon níos faide ná raon an raidió.

## Forbhreathnú

Nascann an modúl MQTT do nód le bróicéir MQTT, rud a ligeann:
- Do theachtaireachtaí nóid a bhaint amach ar mhogaill fhisiciúla dhifriúla tríd an idirlíon
- Comhtháthú le uathoibriú baile agus córais faireacháin
- Suímh nóid a fhoilsiú ar léarscáil phoiblí an mhogaill
- Píblínte sonraí saincheaptha chun logáil agus foláireamh

## Conas a oibríonn sé

```text
[Your Node] → Radio → [Gateway Node with Wi-Fi] → MQTT Broker → [Remote Gateway] → Radio → [Remote Node]
```

Foilsíonn geata-nód a bhfuil rochtain idirlín aige (Wi-Fi nó Ethernet) teachtaireachtaí an mhogaill chuig ábhar MQTT. Cuireann geataí iargúlta atá ar an ábhar céanna ag síntiús na teachtaireachtaí sin isteach ina mogall áitiúil.

## Cumraíocht

### Cumasú MQTT

1. Téigh go **Socruithe → Cumraíocht modúil → MQTT**.
2. Cas air **MQTT Cumasaithe**.
3. Cumraigh an nasc leis an mbróicéir:

| Socrú | Cur síos | Réamhshocrú |
|---------|-------------|---------|
| **Seoladh** | Óstainm an bhróicéara MQTT. Ciallaíonn folamh an bróicéir phoiblí | mqtt.meshtastic.org |
| **Ainm úsáideora** | Fíordheimhniú an bhróicéara | meshdev |
| **Pasfhocal** | Fíordheimhniú an bhróicéara | large4cats |
| **Criptiú cumasaithe** | Foilsíonn pacáistí fós criptithe leis an eochair chainéil | Cumasaithe |
| **Aschur JSON cumasaithe** | Ní thaispeántar ach do nód ar firmware níos sine ná 2.8, nó fad a bhíonn an socrú fós ar siúl. Féach [Formáidí teachtaireachta](#formáidí-teachtaireachta) | Díchumasaithe |
| **TLS cumasaithe** | Nasc slán leis an mbróicéir | Díchumasaithe |
| **Ábhar fréimhe** | Ábhar bunúsach do theachtaireachtaí. Glactar le litreacha in aon script. Réimse folamh úsáideann réamhshocrú an firmware | `msh`, a athscríobhann an nód go `msh/<REGION>` nuair a shocraíonn tú réigiún fad a úsáideann sé an bróicéir phoiblí |
| **Seachfhreastalaí MQTT** | Athsheol MQTT tríd an aip nasctha | Díchumasaithe |
| **Tuairisciú léarscáile** | Tuairiscigh suíomh chuig léarscáil phoiblí | Díchumasaithe |

Cuireann fréamh a diúltódh an nód an réimse dearg agus blocálann sé **Sábháil**: spásanna nó carachtair rialaithe, `+` nó `#`, slais ar deireadh, dhá slais as a chéile, nó an deireanach ina ndeireadh `2`. Glacann an réimse 31 beart ar a mhéad (æ, ø agus å cuntas mar dhó) agus déanann sé neamhaird de chlóscríobh thar sin.

### Stádas nasctha agus Tástáil nasctha

Taispeánann barr scáileán socruithe MQTT stádas an athsheolta a ritheann an aip seo:
**Nasctha**, **Ag nascadh…**, **Ag atnascadh…**, **Dínasctha**, nó **Neamhghníomhach**. Léitear **Neamhghníomhach** i gcónaí nuair nach ndéanann an aip athsheoladh, lena n-áirítear an cás gnáth ina mbaineann nód an bróicéir amach trína Wi-Fi nó Ethernet féin. Ní thuairiscítear nasc an nóid féin leis an mbróicéir anseo.

Nuair a ghlacann an bróicéir leis an nasc ach a dhiúltaíonn do shíntiús, ainmníonn an stádas na hábhair dhiúltaithe agus cúis an bhróicéara: *Nasctha, ach dhiúltaigh an bróicéir gach ábhar* nuair nach ndeonaíodh aon cheann, nó *Nasctha, ach dhiúltaigh an bróicéir* agus na hábhair ina dhiaidh nuair nach ndeonaíodh ach cuid acu. Is é liosta rialaithe rochtana an bhróicéara an chúis is coitianta.

**Tástáil nasctha** seiceálann sé an bróicéir sula ndéanann tú na socruithe a thiomnú don nód, agus idirdhealaíonn sé na modhanna teipe: nach réitítear an óstainm, diúltú don nasc TCP, teip TLS, an t-iarracht ag imeacht ama, nó an bróicéir ag diúltú do d'aitheantais le cúis.

Ar an deasc, oibríonn bróicéir a bhfuil a theastas ó údarás teastas príobháideach ach amháin nuair a iontaobhaíonn an córas oibriúcháin an t-údarás sin. Atosaigh an aip tar éis an t-údarás a chur leis.

Sa aip ghréasáin, ní shroicheann an brabhsálaí bróicéir ach thar WebSocket. Le seoladh lom bróicéara, lena n-áirítear `mqtt.meshtastic.org` mar réamhshocrú, stopann **Tástáil nasctha** agus **Faigh ábhair in aice leat** leis an teachtaireacht "Sroicheann brabhsálaí MQTT ach thar WebSocket. Socraigh seoladh an bhróicéara go dtí a URL wss://.", agus mar an gcéanna stopann an stádas nuair a bhíonn an **Seachfhreastalaí MQTT** ag an aip athsheoladh; murach sin fanann an stádas **Neamhghníomhach**. Clúdaíonn sé seo ach an rud a nascann an aip féin leis; ní chuireann sé isteach ar nód a shroicheann an bróicéir trína Wi-Fi féin.

### Faigh ábhair in aice leat

Éisteann an ábhar réigiúin (`msh/US`) le gach geata sa réigiún. **Faigh ábhair in aice leat**, faoin réimse ábhair fréimhe, éisteann leis an mbróicéir ar feadh nóiméid agus liostaíonn sé na fréamhacha cúinge atá in úsáid timpeall ort, agus líon na nód a cloisteadh ar gach ceann.

- **In aice leat** liostaíonn sé an réigiún, ansin an tír nuair a thaispeánann an bróicéir í in úsáid (`msh/EU_868/DE`), ansin do stát nó cúige agus do chathair, ainmnithe ó shuíomh an nóid nó, murach sin, suíomh an fhóin nó an ríomhaire a úsáideann tú. Tagann ainmneacha áite ó gheocódóir an ghléis sin nuair a bhíonn ceann aige (Android), agus féadfaidh sé iad a chuardach ar líne; ní shroicheann an suíomh féin an bróicéir riamh. Leanann fréamhacha pobail nach ndeir a n-ainmneacha cá bhfuil siad (`msh/US/DMV`) nuair a fhreastalaíonn siad ar do cheantar, ó eolaire a athnuachaineann an aip ó API Meshtastic.
- **Ábhair ghníomhacha** liostaíonn sé gach fréamh eile a cloisteadh. Tagann fréamhacha faoi do stát nó do chathair ar dtús, ansin fréamhacha i stáit chomharsanacha, agus na cinn eile ina ndiaidh.
- **Ábhar saincheaptha** glacann sé le haon fhréamh a nglacann an nód leis: suas le 31 beart (litreacha cosúil le æ, ø agus å a ghlacann dhó), gan slais ar deireadh, gan `+` nó `#`. Coinníonn moltaí litreacha áit do ghnáthóige, mar sin cuirtear fréamh cosúil le `msh/EU_868/NO/Østlandet` i láthair agus sábháiltear mar a scríobhadh é.

Ní dhéanann an cuardaitheoir ach liostáil agus ní fhoilsíonn sé aon rud. Nuair a roghnaíonn tú ábhar, líonann sé an réimse ábhair fréimhe, agus ní shroicheann aon rud an nód go dtí go sábhálann tú. Teastaíonn réigiún LoRa socraithe uaidh. Gan suíomh, nó ar an deasc, liostaíonn sé fós an réigiún agus gach fréamh a chloiseann sé.

### Seachfhreastalaí MQTT san aip seo

Mura bhfuil rochtain idirlín ag do nód féin, is féidir leis an aip a úsáid mar gheata MQTT. Cas air **MQTT Cumasaithe** agus **Seachfhreastalaí MQTT** sa chumraíocht modúil. Ansin athsheolann an aip trácht MQTT idir an nód agus an bróicéir tríd an nasc idirlín atá ag fón nó ríomhaire.

Taispeánann an scoránaí **Seachfhreastalaí MQTT san aip seo** ag barr scáileán socruithe MQTT an bhfuil an t-athsheolta seo ag rith, agus ligeann sé duit é a dhúnadh (nó a atosú) láithreach, gan cumraíocht MQTT an nóid a chur in eagar agus a shábháil arís. Stopann fréamh ábhair ina bhfuil `+` nó `#` an t-athsheolta le **MQTT stoptha: tá + nó # sa fhréamh ábhair. Bain as socruithe MQTT é.** Bain an carachtar, sábháil socruithe MQTT, agus cas ar an athsheolta arís nuair a atnascann an nód.

Ar Android, coinníonn an aip an fón i ndúiseacht fad is atá an athsheachadán nasctha leis an mbróicéir, ionas go leanann teachtaireachtaí ar aghaidh ag cur tríd agus an scáileán as. Caitheann sé níos mó ceallraí. Cas as an athsheachadán nuair nach dteastaíonn sé uait.

### Bróicéir Poiblí Réamhshocraithe

Coimeádann an pobal bróicéir poiblí ag `mqtt.meshtastic.org`. Tá sé beartaithe le haghaidh úsáide ginearálta agus tástála.

Nuair a athsheolann an aip MQTT don nód, úsáideann naisc leis an mbróicéir sin TLS i gcónaí ar phort 8883 fiú nuair a bhíonn **TLS cumasaithe** as. Is é uasghrádú na haipe féin é, agus deir an scoránaí sin. Ní chuireann nód a shroicheann an bróicéir trína Wi-Fi nó Ethernet féin aon rud i bhfeidhm: úsáideann sé **TLS cumasaithe** mar atá stóráilte, mar sin cas air tú féin é, nó nascann an nód gan chriptiú ar phort 1883. Do aon bhróicéir eile cinneann an scoránaí i ngach cás. Caomhnaítear port a scríobhtar sa seoladh, mar shampla `broker.example.com:8884`; gan ceann, úsáideann TLS port 8883 agus úsáideann naisc simplí 1883.

> 🔒 **Príobháideachas:** Is féidir le haon duine atá liostáilte ar an mbróicéir poiblí teachtaireachtaí a léamh. Úsáid criptiú cainéil i gcónaí le haghaidh cumarsáide príobháidí.

### Bróicéir Príobháideach

Chun príobháideacht agus rialú níos fearr a bheith agat, is féidir leat do bhróicéir MQTT féin a reáchtáil:
- Mosquitto (éadrom, foinse oscailte)
- HiveMQ
- EMQX

Cumraigh do nód chun dul chuig do bhróicéir príobháideach le haitheantais cheart.

## Tuairisciú léarscáile

Nuair a bhíonn **Tuairisciú léarscáile** ar siúl, foilsíonn do nód tuarascáil léarscáile chuig an mbróicéir ag eatraimh rialta. Seolann an tuarascáil gan criptiú, cibé eochracha a úsáideann do chainéil, agus iompraíonn sí d'aitheantas nóid, d'ainm fada agus gearrainm, suíomh measta, samhail crua-earraí, ról, leagan firmware, réigiún LoRa, réamhshocrú modem, agus ainm an phríomhchainéil.

Nuair a chasann tú air, osclaíonn sé cárta toilithe. Cas air **Aontaím.** agus roghnaigh **Eatramh foilsithe léarscáile** de uair an chloig nó níos mó — ní shábhálfaidh an scáileán go dtí go ndéanann tú é. Socraíonn sleamhnán, gan lipéad ina haonar, cruinneas an tsuímh ó 12 go 15, agus taispeánann an aip an cruinneas a thagann as mar fhad ±, ionas gur féidir leat suíomh measta a fhoilsiú in ionad suímh chruinn.

Tagann tuarascálacha le feiceáil ag [meshmap.net](https://meshmap.net) agus seirbhísí léarscáile pobail den chineál céanna.

> 🔒 **Príobháideachas:** Is féidir le haon duine atá liostáilte ar an mbróicéir tuarascáil léarscáile a léamh. Fág **Tuairisciú léarscáile** as mura dteastaíonn uait do shuíomh measta a fhoilsiú.

## Suas-nasc vs Síos-nasc

| Treo | Cur síos |
|-----------|-------------|
| **Suas-nasc** | Teachtaireachtaí ón mogall → bróicéir MQTT |
| **Síos-nasc** | Teachtaireachtaí ón mbróicéir MQTT → mogall |

Is socruithe in aghaidh an chainéil iad suas-nasc agus síos-nasc, ní socruithe an mhodúil MQTT. Oscail **Socruithe → Cainéil**, tapáil an cainéal, agus úsáid **Suas-nasc MQTT cumasaithe** agus **Síos-nasc MQTT cumasaithe**. Teastaíonn suas-nasc ar gach cainéal ar mian leat a nascadh amach, agus síos-nasc ar gach cainéal ar mian leat trácht MQTT a chur isteach ann.

## Formáidí teachtaireachta

Foilsíonn geataí pacáistí mar phrótacal-maolán binary mogaill ar an ábhar `/2/e/`, is é sin a úsáideann nascadh bhreisí mogaill nód-go-nód.

Is féidir le firmware 2.7 agus níos sine JSON inléite a fhoilsiú freisin ar an ábhar `/2/json/` do dhaoine lasmuigh den mhogall, mar dhaisféidh agus uathoibriú baile, nuair a bhíonn `json_enabled` ar siúl. Bhain firmware 2.8 tacaíocht JSON de agus déanann sé neamhaird den réimse. Ní thaispeánann an aip **Aschur JSON cumasaithe** ach do nód ar fhirmware níos sine, nó fad a bhíonn an socrú fós ar siúl, agus fad a bhíonn sé ar siúl éisteann seachfhreastalaí MQTT na haipe leis an ábhar `/2/json/` freisin agus díchódaíonn sé na lódálacha sin.

## Criptiú agus príobháideacht

Tuiscint ar an múnla criptithe ina shraitheanna:

1. Tarlaíonn **criptiú cainéil** ar an mogall *roimh* MQTT. Mura bhfuil PSK ag do chainéal, tá lódáil MQTT criptithe cheana féin — ní fheiceann an bróicéir agus na síntiúsóirí ach an ciphertext.
2. Socraíonn **Criptiú cumasaithe** (an socrú modúil) cóip an phacáiste a fhoilsíonn an geata — ní sraith bhreise é. Fág air é agus gheobhaidh an bróicéir an pacáiste fós criptithe lena eochair chainéil. Múch é agus foilsíonn an geata an pacáiste díchriptithe, agus léann aon duine atá liostáilte ar an ábhar do theachtaireachtaí gan chriptiú. Múch é ach amháin nuair is leat an bróicéir agus nuair is mian leat lódálacha simplí le haghaidh deais.
3. Criptíonn **TLS** an nasc TCP leis an mbróicéir féin, rud a chosc éisteacht ar leibhéal an líonra.

> 🔒 **Slándáil:** Tá eochair aitheanta ag an gcainéal poiblí réamhshocraithe. Is féidir le haon duine teachtaireachtaí ar an gcainéal réamhshocraithe a sheoltar tríd an MQTT a dhíchódú — tá siad **gan chriptiú** go héifeachtach. Úsáid PSK saincheaptha i gcónaí le haghaidh cumarsáide príobháidí.

## Cleachtais is fearr

- Úsáid criptiú ar leibhéal an chainéil (PSK) ar chainéil a nascann le MQTT
- Ná cumasaigh MQTT ar nód gan rochtain idirlín aige féin mura bhfuil **Seachfhreastalaí MQTT** ar siúl (coinníonn an nód teachtaireachtaí nach féidir leis iad a sheoladh agus cuireann sé cuid mhaith cuimhne amú)
- Úsáid bróicéir príobháideach le haghaidh imscaradh íogair
- Bí cúramach faoin aer nuair a dhéanann tú síos-nasc teachtaireachtaí ó ábhair MQTT gnóthacha — úsáideann gach teachtaireacht a dhéantar síos-nasc de do mhogall áitiúil am aeir raidió
- Smaoinigh ar suas-nasc amháin a chumasú mura dteastaíonn uait ach an mogall a fhaireachán ó chian gan teachtaireachtaí a chur ar ais isteach

## Fabhtcheartú

### MQTT nach nascann

- **Seiceáil Wi-Fi** — ní mór gnáthnasc idirlín gníomhach a bheith ag an ngeata-nód (Wi-Fi nó Ethernet). Ní oibríonn MQTT thar an nasc raidió LoRa féin.
- **Fíoraigh aitheantais** — le haitheantais mhíchearta, teipeann an chuid is mó de na bróicéirí go ciúin — seiceáil go cúramach le haghaidh spásanna ag deireadh an fhocail.
- **Balla dóiteáin** — caithfidh port 1883 (MQTT) nó 8883 (MQTT thar TLS) a bheith inrochtana. Ní cheadaíonn roinnt líonraí ach trácht gréasáin (porta 80 agus 443).
- **Réiteach DNS** — má úsáideann tú óstainm bróicéara saincheaptha, fíoraigh gur féidir leis an nód é a réiteach. Bain triail as seoladh IP an bhróicéara go díreach.

### Teachtaireachtaí nach dtrasnaíonn

- **Seiceáil socruithe suas-nasc/síos-nasc** — má tá suas-nasc amháin cumasaithe, sreabhann teachtaireachtaí ón mogall go MQTT ach ní ar ais. Cumasaigh síos-nasc ar an ngeata glactha.
- **Mí-mheaitseáil cainéil** — caithfidh an dá gheata an cainéal céanna a roinnt leis an PSK céanna. Ciallaíonn mí-mheaitseáil go bhfuil teachtaireachtaí criptithe le heochracha difriúla agus go léirítear mar ghiobal iad.
- **Mí-mheaitseáil ábhair** — caithfidh an dá gheata an fhréamh ábhair chéanna go díreach a úsáid. Ar an mbróicéir phoiblí athscríobhann socrú réigiúin fréamh réamhshocraithe go `msh/<REGION>` (mar shampla `msh/US`), mar sin ní bhuaileann geataí i réigiúin dhifriúla le chéile go dtí go dtugann tú an fhréamh shainráite chéanna dóibh araon. Athscríobhann firmware 2.8.0 agus níos sine fréamh a thosaíonn le `msh` ar bhróicéir príobháideach freisin.
- **Tá Neamhaird ar MQTT ar siúl** — i réigiún a bhfuil teorainn timthriall dualgais aige, casann an nód **Neamhaird ar MQTT** air (cumraíocht LoRa, **Ardchéim**) nuair a shocraíonn tú an réigiún, agus ansin scriosann sé gach pacáiste a shroich é tríd an MQTT. Cas as é ar na nóid ghlactha, ní ar an ngeata amháin.
- **Tá OK do MQTT as** — ar bhróicéir phoiblí ní uasnascann geata pacáistí nód eile ach amháin nuair a bhíonn **OK do MQTT** (cumraíocht LoRa, **Ardchéim**) ar an nód seolta. Nascann do thrácht féin ar aon nós; ní nascann trácht do chomharsan go dtí go roghnaíonn siad é.

## Ábhair ghaolmhara

- [Socruithe — Modúil & Riarachán](settings-module-admin) — tagairt cumraíochta modúl MQTT
- [Teachtaireachtaí & Cainéil](messages-and-channels) — criptiú cainéil agus socrú PSK
- [Treoir comhtháthaithe MQTT](https://meshtastic.org/docs/software/integrations/mqtt) — doiciméadú mionsonraithe MQTT ar meshtastic.org
