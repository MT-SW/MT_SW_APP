---
title: Feidhmeanna na Aipe
parent: Treoir Úsáideora
nav_order: 19
last_updated: 2026-10-21
description: Expose mesh capabilities to the Android system and on-device AI assistants such as Gemini, so they can run mesh workflows without opening the app.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Feidhmeanna na Aipe

Nochtann Feidhmeanna na Aipe cumais MT_SW do chóras Android agus do chúntóirí AI ar an bhfeiste, mar Gemini, tríd an API Feidhmeanna na Aipe Android. Nuair a bhíonn siad cumasaithe, is féidir le cúntóir sreafaí mesh a aimsiú agus a thosú duit — mar shampla teachtaireacht a sheoladh nó stádas do mesh a sheiceáil — gan an aip a oscailt. Tá Feidhmeanna na Aipe ar fáil ar **leaganacha Android Google amháin**.

> ℹ️ **Nóta:** Tá seo ar leith ón gcúntóir **Chirpy** san aip. Ligeann Feidhmeanna na Aipe don chúntóir AI *córais* gníomhú ar do mesh; is cúntóir comhrá é Chirpy laistigh den aip MT_SW féin.

## Feidhmeanna na Aipe a chumasú

Rialaigh Feidhmeanna na Aipe ó **Socruithe → AI an Chórais**. Tá na nithe seo ar an scáileán:

- **Lasc príomhúil** lipéadaithe **"Ceadaigh rochtain AI"**, leis an bhfo-theideal *"Lig do chúntóirí AI an chórais (m.sh. Gemini) feidhmeanna mesh a aimsiú agus a úsáid"*. Nuair a bhíonn sé as, ní nochtar aon fheidhm don chóras.
- **Lasc aonair do gach feidhm**, ionas gur féidir leat na cumais is mian leat amháin a nochtadh.

> ⚠️ **Tábhachtach:** Tá Feidhmeanna na Aipe casta air ó thús. Ar thógáil Android Google tá an lasc príomhúil agus gach feidhm aonair, **Seol teachtaireacht** san áireamh, cumasaithe ó thús — mar sin is féidir le cúntóir do shonraí mesh a léamh agus teachtaireachtaí a sheoladh chuig do mesh go dtí go gcasann tú **Ceadaigh rochtain AI** as.

Tá na feidhmeanna grúpáilte i gcuid **Feidhmeanna scríofa** (feidhmeanna a athraíonn rud éigin nó a sheolann sonraí chuig do mesh) agus cuid **Feidhmeanna léite** (feidhmeanna nach dtugann ach faisnéis ar ais).

![Scáileán Feidhmeanna na Aipe le lasca príomhúla agus lasca gach feidhme](../../assets/screenshots/app-functions_settings.png)

Tá **Seol teachtaireacht** agus **Faigh teachtaireachtaí le déanaí** as sa scáileán fhótaithe chun rialú aonair gach feidhme a léiriú; taispeánann suiteáil nua gach lasc as.

### Feidhmeanna scríofa

| Feidhm | Cad a dhéanann sí |
|----------|--------------|
| **Seol teachtaireacht** | Seolann sí teachtaireacht téacs chuig teagmháil (teachtaireacht dhíreach) nó chuig cainéal. Diúltaíonn sí téacs níos mó ná 228 bearta, agus seolann sí cúig theachtaireacht ar a mhéad in aghaidh an nóiméid, mar sin coinnigh teachtaireachtaí a chumann an cúntóir gearr. |

### Feidhmeanna léite

| Feidhm | Cad a thugann sí ar ais |
|-----------------|-----------------|
| **Faigh stádas mesh** | An bhfuil tú nasctha le nód, agus cé mhéad nód atá ar líne. |
| **Faigh liosta nód** | Liosta na nód ar do mesh. |
| **Faigh faisnéis cainéil** | Faisnéis faoi do chainéil. |
| **Faigh stádas gléis** | Stádas do nóid nasctha. |
| **Faigh mionsonraí nóid** | Faisnéis mhionsonraithe faoi nód ar leith. |
| **Faigh meadrachtaí mesh** | Teileamhéadracht agus meadrachtaí ó do mesh. |
| **Faigh teachtaireachtaí le déanaí** | Teachtaireachtaí le déanaí ó do chomhráite. |
| **Faigh achoimre neamhléite** | Achoimre de theachtaireachtaí neamhléite. |

## Príobháideacht

> 🔒 **Príobháideacht:** Ligeann an fheidhm **Seol teachtaireacht** do chúntóir teachtaireachtaí a sheoladh chuig do mesh thar ceann duit, agus nochtann na feidhmeanna léite sonraí nóid, teachtaireachta agus meadrachta dó. Toisc go dtosaíonn siad uile cumasaithe, is é an rogha a dhéanann tú anseo an rud le múchadh, seachas an rud le casadh air. Tá lasc ag gach feidhm dá cuid féin, agus múchann **Ceadaigh rochtain AI** iad uile ag an am céanna.

## Ábhair Ghaolmhara

- [Teachtaireachtaí & Cainéil](messages-and-channels) — teachtaireachtaí a sheoladh go díreach san aip
- [Nóid](nodes) — liosta na nód as a dtarraingíonn na feidhmeanna léite
- [Meadrachtaí Nóid](node-metrics) — an teileamhéadracht taobh thiar de Faigh meadrachtaí mesh
