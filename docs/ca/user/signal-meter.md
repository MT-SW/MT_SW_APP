---
title: Com funciona el mesurador de senyal de MT_SW
parent: Guia d'usuari
nav_order: 15
last_updated: 2026-10-21
description: Com el mesurador de senyal valora la qualitat a partir del SNR en relació amb el preajust del modem LoRa — espectre expandit, preajustos i què signifiquen realment les barres.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Com funciona el mesurador de senyal de MT_SW

El mesurador de senyal — les barres o el color d'estat al costat d'un node — es calcula de manera diferent que les barres d'un telèfon mòbil o d'un router Wi-Fi. Aquesta pàgina explica què mesura i per què la mateixa lectura pot significar una cosa diferent en un altre preajust.

## RSSI i SNR

Cada cop que el mòdul LoRa rep un missatge, informa de dues mesures:

- **RSSI (Indicador de potència de senyal rebut)** — la potència en brut que arriba a l'antena.
- **SNR (Relació senyal-soroll)** — quant s'alça el senyal per sobre del soroll de fons.

> 💡 **Consell:** penseu en el RSSI com el volum amb què parla un amic i en el SNR com la facilitat amb què distingiu la seva veu entre el soroll de la sala. Un amic que crida en un concert de rock pot ser fort (RSSI alt) però ininteligible (SNR dolent), mentre que un xiuxiueig en una biblioteca silenciosa és feble (RSSI baix) però perfectament clar (SNR excel·lent).

## Descodificar per sota del nivell de soroll

Els ràdios estàndard com FM o Wi-Fi perden un senyal amb les interferències quan el soroll de fons és més fort que ell (un SNR negatiu). La modulació d'espectre expandit de LoRa permet al mòdul extreure un senyal del soroll fins i tot quan el soroll és més fort, de manera que els valors negatius de SNR són habituals i esperats en LoRa — per exemple, −10 dB vol dir que el senyal és 10 decibels més feble que el soroll de fons.

Cada preajust del modem té un límit de SNR: el SNR més baix al qual aquell preajust encara pot descodificar un missatge. Els preajustos més lents toleren un senyal més feble i sorollós (un límit més negatiu, més abast); els més ràpids necessiten un senyal més fort (un límit menys negatiu, menys abast).

## Valoració de la qualitat del senyal

L'aplicació valora la qualitat del senyal (Cap, Dolent, Regular o Bo) a partir del SNR en relació amb el límit de SNR del preajust actiu. Quan hi ha disponibles tant el RSSI com una lectura del nivell de soroll, també valora la diferència entre tots dos respecte d'aquell límit i usa la valoració pitjor. Si no, usa només el SNR.

Amb una configuració LoRa manual (sense preajust) el llindar surt del factor d'expansió (SF) d'aquesta configuració, igual que per al preajust amb el mateix SF. Les bandes estretes i lleugeres tenen els seus propis límits (les estretes de -3/-7/-12 dB a SF7, les lleugeres de -5/-10/-15 dB a SF9), reduïts en 2,5 dB per cada SF més alt.

Com que la valoració és relativa al preajust, el mateix SNR es valora de manera diferent segons el preajust. Un SNR de −16 dB es valora com a Bo a Long Fast (límit de SNR −17,5 dB) però com a Cap a Short Fast (límit de SNR −7,5 dB). Sigui `limit` el límit de SNR del preajust actiu:

| Nivell | Barres | Criteri | Significat |
|-------|------|----------|---------|
| Bo | Plenes | SNR per sobre de `limit` | Còmodament per sobre del llindar de desmodulació — una connexió saludable. |
| Regular | 3 | menys de 5,5 dB per sota de `limit` | Descodificable, però s'acosta al llindar. |
| Dolent | 2 | de 5,5 dB a 7,5 dB per sota de `limit` | A la vora del que el preajust pot recuperar. |
| Cap | 1 | més de 7,5 dB per sota de `limit` | Molt per sota del llindar del preajust; és probable que es perdin més paquets d'aquest node. |

La icona mai no es queda en blanc, així que compteu bé les barres: una sola barra vol dir Cap, no un enllaç feble però utilitzable, i Bo és una falca sòlida en lloc d'un conjunt de barres. Una icona gris de tres barres amb l'etiqueta Desconegut és un altre estat diferent — el paquet no portava cap mesura de SNR, cosa que no és el mateix que mesurar-lo i trobar-lo massa feble.

> ℹ️ **Nota:** els colors del SNR de la traça de ruta i de la informació de veïns també usen els límits del preajust actiu. El text del RSSI té colors d'intensitat propis: verd per sobre de −115 dBm, groc per sobre de −120 dBm, taronja per sobre de −126 dBm, i vermell a −126 dBm o menys.

## Diagnosticar interferències locals

Un RSSI molt bo combinat amb una valoració d'una o dues barres (Cap o Dolent) apunta a interferències locals, no a distància. Una font d'alimentació barata, un ordinador sorollós o un emissor proper poden crear prou soroll per ofegar un senyal altrament fort.

## On apareix la informació del senyal

A l'aplicació, les dades del senyal apareixen en diversos llocs:

- **Llista de nodes** — una icona de barres de senyal, només per als nodes que el vostre node ha escoltat directament per LoRa. Un node que arriba per un repetidor mostra en lloc seu el nombre de salts, perquè el SNR que mesura el vostre node descriu l'últim salt, no tot el camí
- **Detall del node** — SNR, RSSI i la paraula de qualitat a la targeta **Detalls** de dalt de la pantalla
- **Traça de ruta** — qualitat del senyal per salt de cada node repetidor
- **Qualitat del senyal** — dades històriques de SNR i RSSI als gràfics de mètriques

![Entrada de la llista de nodes amb una valoració de senyal Bo: 12,5 dB de SNR, −42 dBm de RSSI, i la icona verda de potència del senyal](../../assets/screenshots/nodes_signal_info.png)

## Temes relacionats

- [Nodes](nodes) — on apareixen les barres de senyal a la llista de nodes
- [Mètriques del node](node-metrics) — historial de SNR/RSSI i la referència de qualitat del senyal per node
- [Configuració — Dispositiu i usuari](settings-radio-user) — preajustos del modem i els seus límits de SNR
