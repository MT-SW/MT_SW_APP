---
title: Aonaid, Tomhas & Lócail
parent: Treoir Úsáideora
nav_order: 16
last_updated: 2026-10-21
description: How the app formats temperature, distance, speed, and other measurements based on your device locale.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Aonaid, Tomhas & Lócail

Taispeánann an aip MT_SW teochtaí, fadanna, luasanna agus amanna go huathoibríoch sna haonaid atá cumraithe ar do ghléas. Mura bhfuil socruithe do ghléis in ann na haonaid is mian leat a chur in iúl, sáraíonn socrú **Aonaid** san aip iad.

## Conas a oibríonn sé

Seolann nóid mogaill sonraí i gcónaí in **aonaid mhéadracha** (méadair, °C, m/s, hPa, srl.). Nuair a fhaigheann an aip na sonraí seo, tiontaíonn sí agus taispeánann sí luachanna sa chóras aonad a shonraíonn lócail do ghléis.

Ar Android, cinntear do shocruithe tomhais ag socruithe **Teanga & Réigiún** an chórais. Ar Deasc (JVM), úsáideann an aip an `Locale` réamhshocraithe JVM.

Leanann aonaid **réigiún** do ghléis, ní teanga an taispeána. Coinníonn teangacha simplí — cosúil le **Béarla** i socrú teanga na haipe féin nó i dteanga in-aip Android — an réigiún atá socraithe ar do ghléas. Sáraíonn rogha a ainmníonn réigiún ina aonar, cosúil le **Béarla (Ceanada)**, é agus tugann sé aonaid an réigiúin sin leis. Ar Android 16+, sáraíonn an socrú córasúil **Córas tomhais** an réigiún maidir le fad, luas agus na tomhais eile — ach ní maidir le teocht, a leanann an réigiún fós.

> 💡 **Leid:** De ghnáth níl aon rud le cumrú — athraigh do shocruithe tomhais an chórais agus nuashonraítear gach scáileán in MT_SW go huathoibríoch. Mura dtairgeann do ghléas socrú réigiúin nó tomhais atá ag obair (cuid de thógálacha an mhonaróra nach dtairgeann), socraigh **Socruithe → Aonaid** san aip ina ionad.

## Scáileán an nóid féin ar leith

Cumraíonn **Socruithe → Cumraíocht gléis → Taispeáint → Aonaid taispeána** an scáileán ar an nód, ní an aip. Cumraíonn an socrú **Clog 12 uair** an rud céanna, agus ní bhaineann an dá cheann ach le scáileán an nóid. Tá socrú teochta ar leith ar scáileán sin, **Taispeáin Fahrenheit**, ar mhodúl Telemetry an nóid. Féach [tagairt mhodúl Telemetry](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) ar meshtastic.org.

Má thaispeánann liosta na nód míle agus scáileán an nóid ciliméadair, is é seo an fáth: tá an dá cheann socraithe in áiteanna difriúla. Ní athraíonn socrú an nóid riamh an méid a thaispeánann an aip. Féach treoir [Cumraíocht taispeána](https://meshtastic.org/docs/configuration/radio/display) ar meshtastic.org le haghaidh na roghanna ar thaobh an ghléis.

## Teocht

Seoltar luachanna teochta ó bhraiteoirí timpeallachta mar **°C** agus taispeántar iad de réir do rogha aonaid teochta.

![Meadracha timpeallachta le teocht](../../assets/screenshots/nodes_environment_metrics.png)

| Do shocrú | Feiceann tú |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Dearcann sé seo ar gach taispeáint teochta san aip: telemetry timpeallachta nóid, teocht ithreach, drúchtphointe, agus aiseanna cairte telemetry.

Leanann teocht **roghanna teochta** do lócaile, neamhspleách ar an gcóras fad. Oibríonn lócailí a mheascann córais i gceart — taispeánann fón Ríochta Aontaithe mílte le haghaidh fada ach **°C** le haghaidh teochta. Ar Android 14+ sáraíonn an roghanna réigiúnacha **Teocht** (Socruithe → Córas → Teangacha → Roghanna réigiúnacha) réamhshocrú an lócaile.

## Fad & Airde

Seoltar fadanna idir nóid agus airde GPS mar **méadair** agus scálaítear agus tiontaítear iad go huathoibríoch.

![Taispeáint eolais faid](../../assets/screenshots/nodes_distance_info.png)

| Do shocrú | Fad gearr | Fad mór | Airde |
|---|---|---|---|
| Méadrach | 350 m | 2.5 km | 1,200 m |
| Impiriúil (SAM) | 1,148 ft | 1.6 mi | 3,937 ft |

Úsáideann an aip scálú nádúrtha — fanann fadanna gearra i méadair nó i troithe, agus athraíonn fadanna níos faide go ciliméadair nó go míle go huathoibríoch.

### Cá dtaispeántar iad seo

- **Liosta nód** — fad agus treo chuig gach nód
- **Mionsonraí nóid** — airde, fad ó do shuíomh
- **Léarscáil** — fadanna pointí bealaigh, fadanna hop na conaire trace
- **Compás** — fad chuig an nód roghnaithe

## Luas

Taispeántar luas talún GPS san aonad luais is fearr le do lócaile.

| Do shocrú | Feiceann tú |
|---|---|
| Méadrach | 12 km/h |
| Impiriúil (SAM) | 7 mph |

## Gaoth

Seoltar luas gaoithe, athshéideadh agus lull ag an mbraiteoir mar **m/s** agus tiontaítear iad le taispeáint — taispeánann an aip an t-aonad a úsáideann réamhaisnéiseanna aimsire i do réigiún, ní an t-aonad amh an bhraiteora.

| Do shocrú | Feiceann tú |
|---|---|
| Méadrach | 18.0 km/h |
| Impiriúil (SAM) | 11.2 mph |

Léitear an trí cinn san aonad céanna cibé áit a dtaispeántar iad: rannóg timpeallachta Mionsonraí an Nóid, logáil Telemetry Timpeallachta, agus na cairteacha.

## Meáchan

Seoltar léamha ó scála nasctha mar **kg** agus tiontaítear iad le taispeáint.

| Do shocrú | Feiceann tú |
|---|---|
| Méadrach | 1.50 kg |
| Impiriúil (SAM) | 3.31 lb |

## Báisteach

Seoltar tomhais báistí (iomlán 1 uair an chloig agus 24 uair an chloig) mar **mm** agus tiontaítear iad le taispeáint.

| Do shocrú | Feiceann tú |
|---|---|
| Méadrach | 12.0 mm |
| Impiriúil (SAM) | 0.47 in |

## Aonaid nach n-athraíonn riamh

Is caighdeáin idirnáisiúnta iad aonaid áirithe agus taispeántar iad ar an mbealach céanna is cuma cén lócaile:

| Tomhas | Aonad | Cén fáth |
|---|---|---|
| Brú baramétrach | hPa | Caighdeán idirnáisiúnta meitéareolaíochta |
| Ceann / treo | ° (céimeanna) | Coinbhinsiún uilíoch loingseoireachta |
| Radaíocht | µR/h | Aonad caighdeánach dosiméadrachta |
| Comhordanáidí GPS | céimeanna deachúla | Caighdeán uilíoch geografach |
| Taise, cadhnra, taise ithreach | % | Uilíoch |
| Méideanna sonraí agus rátaí aistrithe | B, kB, MB, GB (deachúil: 1 MB is 1,000,000 beart) | Meaitseálann sé na figiúirí stórála a thaispeánann Android; tá an uimhir féin ag teacht le formáidiú do lócaile |

## Dáta & Am

Leanann gach stampa ama san aip ar fad — uair dheireanach a cloisteadh, amanna teachtaireachta, logáil telemetry, aiseanna cairte — do shocruithe dáta agus ama do ghléis.

| Socrú | Cad a rialaíonn sé | Sampla |
|---|---|---|
| **Am 24 uair** | Formáid an chloig | 14:30 vs 2:30 PM |
| **Formáid dáta** | Ord na dátaí | 09/05/2026 vs 05/09/2026 |

Úsáideann an aip **am coibhneasta** freisin nuair a bhíonn sé ciallmhar — mar shampla, "5 nóiméad ó shin" nó "2 uair an chloig ó shin" ar liosta na nód — a aistrítear go huathoibríoch go teanga do ghléis.

## Do chóras tomhais a athrú

De ghnáth leanann an aip do ghléas, agus tá do chóras tomhais (méadrach vs impiriúil) ceangailte le do shocrú réigiúin:

1. Oscail **Socruithe Android → Córas → Teanga & Réigiún**
2. Athraigh do **Réigiún**
3. Fill ar MT_SW — nuashonraítear na luachanna láithreach

Ar Android 16+, sáraíonn an socrú córasúil **Córas tomhais** an réigiún maidir le fad, luas agus na tomhais eile — ach ní maidir le teocht. Réitítear teocht ar leith, agus ar Android 14+ sáraíonn tú í ar leith faoi **Roghanna réigiúnacha → Teocht**.

Níl gach réigiún Béarla lán-mhéadrach. Taispeánann **Béarla (An Ríocht Aontaithe)** mílte agus troithe maidir le fad, mar sin taispeánann liosta na nód mílte agus airde i troithe. Le haghaidh fad méadrach, socraigh socrú **Aonaid** na haipe go Méadrach (féach [Ag sárú na n-aonad san aip](#overriding-the-units-in-the-app)), nó roghnaigh réigiún lán-mhéadrach cosúil le Béarla (Ceanada), Béarla (Éire), nó Béarla (An Nua-Shéalainn).

Níl roghchlár **Roghanna réigiúnacha** ag roinnt fón ar chor ar bith agus liostaíonn siad Béarla (SAM) amháin. Ar na gléasanna sin, úsáid socrú **Aonaid** na haipe (féach [Ag sárú na n-aonad san aip](#overriding-the-units-in-the-app)).

### Ag sárú na n-aonad san aip

Ní féidir le gach gléas gach rogha a chur in iúl — níl roghanna réigiúnacha ar bith ag roinnt tógálacha monaróra, tugann cuid acu Béarla amháin, agus is impiriúil maidir le fad iad réigiúin RA fiú má theastaíonn uait airde a léamh i méadair. Do na cásanna sin tá lasc ag an aip féin:

1. In MT_SW, oscail **Socruithe → Aonaid**
2. Roghnaigh **Réamhshocrú an chórais**, **Méadrach**, nó **Impiriúil**
3. Nuashonraítear gach scáileán láithreach — gan atosú

Leanann **Réamhshocrú an chórais** réigiún agus socruithe tomhais do fhóin nó ríomhaire. Má chuireann tú **Méadrach** nó **Impiriúil** i bhfeidhm, baineann sé le gach rud, teocht san áireamh (méadrach → °C, impiriúil → °F), fiú nuair a deir roghanna réigiúnacha an chórais rud difriúil. Tá an socrú ar Android agus ar Deasc araon.

## Ábhair ghaolmhara

- [Meadracha Nóid](node-metrics) — áit a dtaispeántar teocht, fad agus luachanna braiteora
- [Telemetry & Braiteoirí](telemetry-and-sensors) — na braiteoirí a tháirgeann na tomhais seo
- [Tomhas & Formáidiú](../developer/measurement) — tagairt forbróra do na fóntais formáidithe
- [Socruithe — Gléas & Úsáideoir](settings-radio-user) — Cumraíocht taispeána a shocraíonn aonaid ar scáileán an nóid féin
- [Cumraíocht taispeána](https://meshtastic.org/docs/configuration/radio/display) — socruithe aonad, clog agus compáis do scáileán an nóid féin, ar meshtastic.org
