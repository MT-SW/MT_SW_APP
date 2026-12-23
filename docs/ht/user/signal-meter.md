---
title: Ki jan Mèt Siyal MT_SW la mache
parent: Gid Itilizatè
nav_order: 15
last_updated: 2026-10-21
description: How the Signal Meter rates quality from SNR relative to the LoRa modem preset — spread spectrum, presets, and what the bars really mean.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Ki jan Mèt Siyal MT_SW la mache

Mèt siyal la — baton yo oswa koulè estati a akote yon node — kalkile yon fason ki diferan de baton sou yon telefòn selilè oswa yon routeur Wi-Fi. Paj sa a eksplike sa li mezire ak poukisa menm lekti a ka vle di yon lòt bagay sou yon lòt preset.

## RSSI ak SNR

Chak fwa aparèy LoRa a resevwa yon mesaj, li rapòte de mezi:

- **RSSI (Endikatè Fòs Siyal Resevwa)** — pouvwa brit ki frape antèn nan.
- **SNR (Rapò Siyal-a-Bri)** — konbyen siyal la kanpe pi wo pase bri lame a.

> 💡 **Konsèy:** Panse RSSI kòm konbyen fò yon zanmi ap pale ak SNR kòm konbyen fasil ou ka distenge vwa l nan bri nan chanm nan. Yon zanmi ki ap rele nan yon konsè wòch ka fò (RSSI ki wo) men pa konprann (SNR move), pandan yon chichotman nan yon bibliyotèk kalm febli (RSSI ki ba) men klè nèt (SNR ekselan).

## Dekode anba nivo bri a

Radyo estanda tankou FM oswa Wi-Fi pèdi yon siyal nan bri lè bri a vin pi fò pase li (yon SNR negatif). Modilasyon spread spectrum LoRa a pèmèt aparèy la rale yon siyal soti nan bri a menm lè bri a pi fò, kidonk valè SNR negatif yo kòmen epi yo nòmal sou LoRa — pou egzanp, −10 dB vle di siyal la se 10 desibèl pi fèb pase bri lame a.

Chak preset modem gen yon limit SNR: pi ba SNR kote preset sa a ka toujou dekode yon mesaj. Preset ki pi dousman tolere yon siyal ki pi fèb, pi bri (limit ki pi negatif, distans ki pi long); preset ki pi vit bezwen yon siyal ki pi fò (limit ki mwens negatif, distans ki pi kout).

## Evalye kalite siyal la

Aplikasyon an evalye kalite siyal la (Pa gen, Move, Pase pas, oswa Bon) dapre SNR kont limit SNR preset aktif la. Lè RSSI ak yon lekti nivo bri plansè disponib tou, li evalye tou diferans ant yo kont limit sa a epi li itilize evalyasyon ki pi mal la. Si non, li itilize SNR sèl.

Ak yon konfigirasyon LoRa manyèl (san preset) plansè a sòti nan faktè gwoupe (SF) konfigirasyon sa a, menm jan ak preset ki gen menm SF la. Bann narrow ak lite gen pwòp limit yo (narrow soti nan -3/-7/-12 dB nan SF7, lite soti nan -5/-10/-15 dB nan SF9), redwi pa 2.5 dB pou chak SF ki pi wo.

Depi evalyasyon an relatif ak preset la, menm SNR evalye yon fason diferan sou preset diferan. Yon SNR de −16 dB evalye Bon sou Long Fast (limit SNR −17.5 dB) men Pa gen sou Short Fast (limit SNR −7.5 dB). Kite `limit` se limit SNR preset aktif la:

| Nivo | Baton | Kritè | Sa li vle di |
|-------|------|----------|---------|
| Bon | Plen | SNR pi wo pase `limit` | Byen pi wo pase plansè demodilasyon an — yon koneksyon an sante. |
| Pase pas | 3 | mwens pase 5.5 dB anba `limit` | Ka dekode, men ap apwoche plansè a. |
| Move | 2 | 5.5 dB a 7.5 dB anba `limit` | Sou bò sa preset la ka rekipere. |
| Pa gen | 1 | plis pase 7.5 dB anba `limit` | Lwen anba plansè preset la; lòt pake ki soti nan node sa a gen anpil chans pou yo pèdi. |

Ikòn nan pa janm vid, kidonk konte baton yo ak anpil atansyon: yon sèl baton vle di Pa gen, pa yon koneksyon fèb men ki ka itilize, epi Bon se yon kòn plen, pa yon seri baton. Yon ikòn gri twa baton ki make Enkoni se yon lòt eta ankò — pake a pa t pote okenn mezi SNR, sa ki pa menm bagay ak mezire l epi jwenn li twò fèb.

> ℹ️ **Nòt:** Koulè SNR trace route ak enfòmasyon vwazen yo itilize limit preset aktif la tou. Tèks RSSI a gen koulè fòs separe: vè pi wo pase −115 dBm, jòn pi wo pase −120 dBm, oranj pi wo pase −126 dBm, ak wouj a −126 dBm oswa pi ba.

## Dyagnostike entèferans lokal

Yon RSSI trè bon ki koresponn ak yon evalyasyon yon oswa de baton (Pa gen oswa Move) montre entèferans lokal, non distans. Yon alimantasyon ki bon mache, yon òdinatè ki bri, oswa yon emetè toupre ka kreye ase bri pou nwaye yon siyal ki fò nan yon lòt kote.

## Kote enfòmasyon siyal la parèt

Nan aplikasyon an, done siyal la parèt nan plizyè kote:

- **Lis node** — yon ikòn baton siyal, montre sèlman pou node ke node ou a tande dirèkteman sou LoRa. Yon node ki rive pa yon relè montre kantite hop li olye, paske SNR node ou a mezire a dekri dènye hop la, pa tout chemen an
- **Detay node** — SNR, RSSI, ak mo kalite a nan kat **Detay** anlè ekran an
- **Trace route** — kalite siyal pa hop pou chak node relè
- **Kalite Siyal** — done istorik SNR ak RSSI nan graf metrik yo

![Antre lis node ki montre yon evalyasyon siyal Bon: SNR 12.5 dB, RSSI −42 dBm, ak ikòn fòs siyal vèt la](../../assets/screenshots/nodes_signal_info.png)

## Sijè ki gen rapò

- [Node yo](nodes) — kote baton siyal yo parèt nan lis node yo
- [Metrik Node](node-metrics) — istorik SNR/RSSI ak referans kalite siyal pou chak node
- [Paramèt — Aparèy & Itilizatè](settings-radio-user) — preset modem yo ak limit SNR yo
