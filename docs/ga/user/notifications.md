---
title: Fógraí
parent: Treoir Úsáideora
nav_order: 18
last_updated: 2026-12-22
description: What each MT_SW notification is for, how to silence one kind without the others, and what you can do from a message notification or a watch.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Fógraí

Postálann MT_SW fógra nuair a theastaíonn tú le haghaidh rud éigin ar an mesh agus an aip as radharc: teachtaireacht, nód nua, ceallraí íseal, nó fógra ó do nód. Is catagóir fógra Android ar leith é gach cineál, mar sin is féidir leat ceann amháin a thost agus na cinn eile a choinneáil.

## Catagóirí fógraí

Chun na catagóirí a fheiceáil, tapáil **Fógraí aipe** sa chuid **Faisnéis** de **Socruithe**. Osclaíonn sé socruithe fógraí Android do MT_SW, áit a bhfuil na catagóirí i dtrí ghrúpa.

Ar iPhone/iPad tugtar **Fógraí (i socruithe iPhone)** ar an líne seo agus osclaíonn sé leathanach na haipe i Socruithe iPhone. Tá socruithe fógra an chórais ann (fuaim, meirgí, ídiú, scáileán glasa) agus na lasca maidir leis na imeachtaí a thaispeánann fógra: teachtaireacht dhíreach, nóid nua, ceallraí íseal, imoibrithe, pointí bealaigh agus an fuaim agus an aip ar oscailt. Oibríonn athrú sna socruithe iPhone láithreach, agus léirítear ann athruithe a dhéanann an aip féin (mar shampla an lasc uathoibríoch as fógraí nóid nua ag imeacht).

| Grúpa | Catagóir | Postáiltear le haghaidh | Oscailtear an rud seo nuair a thapáiltear é |
|---|---|---|---|
| Teachtaireachtaí | Fógraí teachtaireachta dírí | Teachtaireacht a seoltar go díreach chugat | An comhrá |
| Teachtaireachtaí | Fógraí craolta teachtaireachta | Teachtaireacht ar cheann de do chainéil | An cainéal |
| Teachtaireachtaí | Fógraí imoibrithe | Imoibriú emoji ar theachtaireacht i gceann de do chomhráite | An comhrá |
| Teachtaireachtaí | Fógraí pointí bealaigh | Pointe bealaigh a roinntear ar an mesh, nó trasnú geofence | An pointe bealaigh ar an léarscáil |
| Teachtaireachtaí | Fógraí foláirimh | Foláireamh criticiúil ó nód | An comhrá |
| Mesh | Fógraí nód nua | Nód cloiste den chéad uair | Mionsonraí an nóid, nó liosta na nód nuair is go leor nua iad |
| Mesh | Faire nóid | Nód ciúin ar feadh níos faide ná mar a socraíodh dó sa fhaire | Mionsonraí an nóid |
| Mesh | Fógraí cuireadh mesh | Cuireadh chun dul isteach i mesh in aice láimhe | Fionnachtain Mesh Áitiúil |
| Mesh | Fógraí ceallraí íseal (nóid is fearr leat) | Ceallraí nóid is fearr leat ag ísliú | Mionsonraí an nóid |
| Gléas | Fógraí seirbhíse | Nasc do nód agus an aip ag rith sa chúlra | An aip |
| Gléas | Fógraí ceallraí íseal | Ceallraí do nóid ag ísliú | Mionsonraí an nóid |
| Gléas | Fógraí gléis | Fógraí ó do nód, mar iarratais ar fhíorú eochrach agus rabhaidh slándála | An aip |
| Gléas | Fógraí nuashonraithe agus nasctha | Nuashonrú firmware do do nód, nó fadhb athnascadh leis | Nuashonrú firmware, nó Nascanna |

De réir réamhshocraithe, léiríonn teachtaireachtaí díreacha, foláirimh agus fógraí ó do nód iad féin ar an scáileán, sroicheann cuireadh mesh agus fógra na seirbhíse gan fuaim, agus déanann an chuid eile fuaim. Coinníonn Android an rud a athraíonn tú ar chatagóir, agus ní féidir leis an aip é a athrú ar ais.

Seinneann fógraí foláirimh fuaim fógartha. Chun iad a fháil fiú amháin ar Ná Cuir Isteach, oscail an chatagóir agus ceadaigh dó sárú Ná Cuir Isteach, an chéim a thairgeann [Tús an Phointe](onboarding#critical-alerts-permission) le linn an tsocraithe.

Roinneann nóid nua fógra amháin, a chomhaireann iad agus a liostálann an cúig is nuaí. Tugann sé foláireamh ar a mhéad uair gach 15 nóiméad, agus nuashonraítear é gan fuaim idir an dá linn.

Fanann fógra na seirbhíse sa scáth agus MT_SW nasctha sa chúlra. Taispeánann sé stádas an nasctha, agus taispeánann sé dul chun cinn freisin le linn nuashonraithe firmware nó scanadh réamhshocraithe. Ar Android 16 agus níos nuaí is féidir leat é a dhéanamh ina [fhógra oiriúnach](connections#adaptive-notifications) a thaispeánann do mesh nó nód amháin sa bharra stádais.

Ar theilifís scoireann an aip de do nód nuair a fhágann tú é, tar éis do nuashonrú firmware nó scanadh réamhshocraithe a bheith críochnaithe, agus athnascann sé nuair a osclaíonn tú arís é.

> ℹ️ **Nóta:** Níl catagóirí fógraí ag an aip deisce. Athraíonn sí fógraí ó a socruithe féin ina ionad sin, mar a cuireadh síos i [Sainroghanna Fógraí](desktop#notification-preferences).

## Cathain a thugann teachtaireacht fógra duit

Bailíonn fógra amháin teachtaireachtaí le déanaí gach comhrá. Braitheann an cuireann teachtaireacht nua leis ar cá bhfuil tú:

- **Ag léamh an chomhrá sin:** ní phostáiltear aon rud, toisc go bhfuil an teachtaireacht ar an scáileán cheana féin.
- **San aip, ar scáileán eile:** nuashonraítear an fógra gan fuaim.
- **Áit ar bith eile:** nuashonraítear an fógra agus tugann sé foláireamh duit de réir mar a socraíodh a chatagóir.

Stopann comhrá nó cainéal a thost a fhógraí, ach amháin i gcás teachtaireachta a luaigh tú. Stopann nód a thost a fhógraí fiú nuair a luann sé tú. Tá an modh chun a thost sa [Teachtaireachtaí & Cainéil](messages-and-channels). Tugann foláireamh criticiúil foláireamh duit fós agus tú ag léamh a chomhrá, agus ní thosaíonn sé ach an comhrá a thost. Tost cainéal ar an ngléas, tost é ar an bhfón freisin, ach amháin do fholáireamh criticiúil nó teachtaireacht a luann tú.

## Gníomhú ó fhógra

Tá trí ghníomh ag fógra teachtaireachta:

- **Freagair** seolann teachtaireacht chuig an gcomhrá sin gan an aip a oscailt. Nuashonraítear an fógra ansin chun do fhreagra a thaispeáint.
- **Marcáil mar léite** glanann líon neamhléite an chomhrá agus cuireann an fógra ar ceal.
- **👍** imoibríonn sé leis an teachtaireacht is nuaí le ordóg suas.

Ar Android 11 agus níos nuaí, is féidir teachtaireacht fógra a oscailt freisin mar bholgán snámha, mar a cuireadh síos i [Boilgéid Comhrá](messages-and-channels#conversation-bubbles).

## Ar uaireadóir

Taispeánann uaireadóir Wear OS a bheidh péireáilte le do fhón gach fógra MT_SW ach amháin fógra na seirbhíse, a choinníonn Android ar an bhfón mar nach imíonn sé riamh. Coinníonn fógra teachtaireachta a ghníomhartha ar an uaireadóir, agus is féidir le **Freagair** ansin freagraí moltaí a thairiscint. Cinneann socruithe fógra an uaireadóra féin an bhfeictear MT_SW air ar chor ar bith.

## Fógraí tástála

I Socruithe (deasc agus fón) tá trí chnaipe tástála ann: "Foláireamh tástála (SOS)", "Fógra tástála ón ngléas" agus "Fógra tástála nóid nua". Taispeánann siad láithreach cad a bhíonn ar na fógraí seo agus an dtagann siad ar chor ar bith, gan fanacht le himeacht fíor. Ní thagann cineál atá as sna socruithe ar an tástáil ach an oiread. Tá tástáil fhaire an nóid sna mionsonraí nóid.

## Ábhair Ghaolmhara

- [Teachtaireachtaí & Cainéil](messages-and-channels) — comhráite agus nóid a thost, boilgéid, agus stáit teachtaireachta
- [Tús an Phointe](onboarding) — céimeanna fógra agus foláirimh chriticiúil an tsocraithe
- [Nuashonruithe Firmware](firmware) — an scáileán a osclaíonn fógra nuashonraithe
- [Fionnachtain Mesh Áitiúil](discovery) — cad a thairgeann cuireadh mesh
