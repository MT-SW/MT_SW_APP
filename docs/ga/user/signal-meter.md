---
title: Conas a oibríonn Méadar Comhartha MT_SW
parent: Treoir Úsáideora
nav_order: 15
last_updated: 2026-10-21
description: How the Signal Meter rates quality from SNR relative to the LoRa modem preset — spread spectrum, presets, and what the bars really mean.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Conas a oibríonn Méadar Comhartha MT_SW

Tá an méadar comhartha — na barraí nó an dath stádais in aice le nód — ríomhtha ar bhealach difriúil ó bharraí fóin phóca nó ráiteora Wi-Fi. Míníonn an leathanach seo cad a thomhaiseann sé agus cén fáth gur féidir leis an léamh céanna brí eile a bheith aige ar réamhshocrú eile.

## RSSI agus SNR

Gach uair a fhaigheann an raidió LoRa teachtaireacht, tuairiscíonn sé dhá thomhas:

- **RSSI (Received Signal Strength Indicator)** — an cumhacht amh a bhuaileann an antenna.
- **SNR (Signal-to-Noise Ratio)** — cé chomh fada agus atá an comhartha os cionn an torainn chúlra.

> 💡 **Leid:** Smaoinigh ar RSSI mar cé chomh hard agus atá cara ag labhairt, agus ar SNR mar cé chomh héasca agus is féidir leat a nguth a aithint san torann sa seomra. Is féidir le cara ag screadaíl ag ceolchoirm rac a bheith ard (RSSI ard) ach gan a bheith intuigthe (SNR olc), agus is féidir le cogar i leabharlann chiúin a bheith lag (RSSI íseal) ach soiléir go foirfe (SNR den scoth).

## Díchódú faoi urlár an torainn

Cailleann raidiónna caighdeánacha cosúil le FM nó Wi-Fi comhartha don stathairt nuair a bhíonn an torann cúlra níos airde ná é (SNR diúltach). Ligeann modhnú scaipthe speictrim LoRa don raidió comhartha a tharraingt amach as an torann fiú nuair a bhíonn an torann níos airde, mar sin is coitianta agus is ionann na luachanna SNR diúltacha ar LoRa — mar shampla, ciallaíonn −10 dB go bhfuil an comhartha 10 deicibeal níos laige ná an torann cúlra.

Tá teorainn SNR ag gach réamhshocrú modem: an SNR is ísle ag a bhfuil an réamhshocrú sin fós in ann teachtaireacht a dhíchódú. Tacaíonn réamhshocruithe níos moille le comhartha níos laige, níos torannaí (teorainn níos diúltaí, raon níos faide); teastaíonn comhartha níos láidre ó réamhshocruithe níos tapúla (teorainn níos lú diúltach, raon níos giorra).

## Cáilíocht comhartha a mheas

Meastar cáilíocht an chomhartha ag an aip (Gan, Olc, Measartha, nó Maith) ó SNR i gcoibhneas le teorainn SNR an réamhshocraithe ghníomhaigh. Nuair a bhíonn RSSI agus léamh urlár an torainn araon ar fáil, meastar an difríocht eatarthu freisin i gcoinne na teorainne sin agus úsáidtear an meas is measa. Murach sin, úsáidtear SNR amháin.

Le cumraíocht LoRa de láimh (gan réamhshocrú) tagann an urlár ó fhachtóir scaipthe (SF) na cumraíochta sin, mar atá don réamhshocrú leis an SF céanna. Tá teorainneacha féin ag na bandaí caola agus éadroma (caol ó -3/-7/-12 dB ag SF7, éadrom ó -5/-10/-15 dB ag SF9), agus laghdaítear iad 2.5 dB do gach SF is airde.

Toisc go bhfuil an meas i gcoibhneas leis an réamhshocrú, meastar an SNR céanna go difriúil ar réamhshocruithe difriúla. Meastar SNR de −16 dB Maith ar Long Fast (teorainn SNR −17.5 dB) ach Gan ar Short Fast (teorainn SNR −7.5 dB). Bíodh `limit` ann mar theorainn SNR an réamhshocraithe ghníomhaigh:

| Leibhéal | Barraí | Critéir | Brí |
|-------|------|----------|---------|
| Maith | Iomlán | SNR os cionn `limit` | Go compordach os cionn urlár an díchódaithe — nasc sláintiúil. |
| Measartha | 3 | níos lú ná 5.5 dB faoi `limit` | Is féidir é a dhíchódú, ach tá sé ag druidim leis an urlár. |
| Olc | 2 | 5.5 dB go 7.5 dB faoi `limit` | Ar imeall an rud is féidir leis an réamhshocrú a athshlánú. |
| Gan | 1 | níos mó ná 7.5 dB faoi `limit` | I bhfad faoi urlár an réamhshocraithe; is dócha go gcaillfear pacáistí eile ón nód seo. |

Ní théann an deilbhín riamh bán, mar sin comhair na barraí go cúramach: ciallaíonn barra amháin Gan, ní nasc lag ach inúsáidte, agus is cuaille soladh é Maith seachas sraith barraí. Is stát eile arís é deilbhín liath le trí bharra a lipéadaítear Anaithnid — níor iompair an pacáiste SNR tomhais ar bith, rud nach bhfuil mar an gcéanna le tomhas a dhéanamh agus a fháil go bhfuil sé ró-lag.

> ℹ️ **Nóta:** Úsáideann dathanna SNR na conaire trace agus faisnéis na gcomharsan teorainneacha an réamhshocraithe ghníomhaigh freisin. Tá dathanna neart ar leith ag téacs RSSI: glas os cionn −115 dBm, buí os cionn −120 dBm, oráiste os cionn −126 dBm, agus dearg ag nó faoi −126 dBm.

## Torann áitiúil a dhiagnóisiú

Tugann RSSI iontach péire le meas de haon nó dhá bharra (Gan nó Olc) le tuiscint go bhfuil cur isteach áitiúil ann, ní fad. Is féidir le soláthar cumhachta saor, ríomhaire torannach, nó tarchuradh in aice le sin torann go leor chun comhartha láidir ar shlí eile a shlogadh.

## Áit a dtaispeántar faisnéis comhartha

San aip, taispeántar sonraí comhartha in roinnt áiteanna:

- **Liosta nód** — deilbhín barraí comhartha, ní thaispeántar ach do nóid a chuala do nód díreach thar LoRa. Taispeánann nód a shroicheann trí athsheachadán líon a hop ina ionad, mar ní chuireann an SNR a thomhais do nód síos ar an slí iomlán, ach ar an hop deireanach
- **Mionsonraí nóid** — SNR, RSSI agus an focal cáilíochta sa chárta **Mionsonraí** ag barr an scáileáin
- **Conair trace** — cáilíocht comhartha in aghaidh an hop do gach nód athsheachadáin
- **Cáilíocht comhartha** — sonraí stairiúla SNR agus RSSI i gcairteacha na meadracha

![Iontráil liosta nód ag taispeáint meas comhartha Maith: SNR 12.5 dB, RSSI −42 dBm, agus deilbhín neart comhartha glas](../../assets/screenshots/nodes_signal_info.png)

## Ábhair ghaolmhara

- [Nóid](nodes) — áit a dtaispeántar barraí comhartha ar liosta na nód
- [Meadracha Nóid](node-metrics) — stair SNR/RSSI agus tagairt cháilíochta comhartha an nóid
- [Socruithe — Gléas & Úsáideoir](settings-radio-user) — réamhshocruithe modem agus a dteorainneacha SNR
