---
title: Notificacions
parent: Guia d'usuari
nav_order: 18
last_updated: 2026-12-22
description: What each MT_SW notification is for, how to silence one kind without the others, and what you can do from a message notification or a watch.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Notificacions

MT_SW publica una notificació quan alguna cosa de la malla us necessita mentre no veieu l'aplicació: un missatge, un node nou, una bateria baixa, o un avís del vostre node. Cada tipus és la seva pròpia categoria de notificació d'Android, així que en podeu silenciar una i deixar la resta.

## Categories de notificacions

Per veure les categories, toqueu **Notificacions de l'aplicació** a la secció **Informació** de **Configuració**. S'obre la configuració de notificacions d'Android per a MT_SW, on les categories es divideixen en tres grups.

A l'iPhone/iPad aquesta fila es diu **Notificacions (a la configuració de l'iPhone)** i obre la pàgina de l'aplicació a la Configuració de l'iPhone. Té la configuració de notificacions del sistema (so, avisos, insígnia, pantalla de bloqueig) i els interruptors de quins esdeveniments mostren una notificació: missatge directe, nodes nous, bateria baixa, reaccions, punts de ruta i el so mentre l'aplicació és oberta. Un canvi a la configuració de l'iPhone funciona de seguida, i els canvis fets per la mateixa aplicació (per exemple, el desactivament automàtic de les notificacions de nodes nous en un esdeveniment) es veuen allà.

| Grup | Categoria | Es publica per | En tocar-la s'obre |
|---|---|---|---|
| Missatges | Notificacions de missatges directes | Un missatge enviat directament a vós | La conversa |
| Missatges | Notificacions de missatges de difusió | Un missatge en un dels vostres canals | El canal |
| Missatges | Notificacions de reaccions | Una reacció amb emoji a un missatge d'una de les vostres converses | La conversa |
| Missatges | Notificacions de punts de ruta | Un punt de ruta compartit a la malla, o un creuament de geocerca | El punt de ruta al mapa |
| Missatges | Notificacions d'alerta | Una alerta crítica d'un node | La conversa |
| Malla | Notificacions de nodes nous | Un node sentit per primera vegada | Els detalls del node, o la llista de nodes quan n'hi ha diversos de nous |
| Malla | Vigilant de nodes | Un node en silenci més temps del que s'ha fixat per a ell al vigilant | Els detalls del node |
| Malla | Notificacions d'invitació a la malla | Una invitació a unir-se a una malla propera | Descobriment de malles locals |
| Malla | Notificacions de bateria baixa (nodes preferits) | La bateria d'un node preferit s'està acabant | Els detalls del node |
| Dispositiu | Notificacions del servei | La connexió amb el vostre node mentre l'aplicació corre en segon pla | L'aplicació |
| Dispositiu | Notificacions de bateria baixa | La bateria del vostre node s'està acabant | Els detalls del node |
| Dispositiu | Notificacions del dispositiu de ràdio | Avisos del vostre node, com sol·licituds de verificació de claus i avisos de seguretat | L'aplicació |
| Dispositiu | Notificacions d'actualització i de connexió | Una actualització del firmware per al vostre node, o un problema en tornar-hi a connectar | Actualització del firmware, o Connexions |

Per defecte, els missatges directes, les alertes i els avisos del vostre node apareixen en pantalla, les invitacions a la malla i la notificació del servei arriben sense so, i la resta fa so. Android guarda el que canvieu en una categoria, i l'aplicació no ho pot tornar a posar com estava.

Les notificacions d'alerta reprodueixen un so d'alarma. Per deixar-les passar també en No molestar, obriu la categoria i permeteu-li que passi per sobre de No molestar; és el pas que [Primers passos](onboarding#permís-dalertes-crítiques) ofereix durant la configuració.

Els nodes nous comparteixen una sola notificació, que els compta i llista els cinc més recents. Avisa com a molt una vegada cada 15 minuts, i entre mig s'actualitza sense so.

La notificació del servei es queda al panell mentre MT_SW està connectat en segon pla. Mostra l'estat de la connexió, i també el progrés mentre corre una actualització del firmware o una cerca de preajusts. A Android 16 i posteriors la podeu convertir en una [notificació adaptativa](connections#notificacions-adaptatives) que mostra la vostra malla o un node a la barra d'estat.

A una televisió l'aplicació es desconnecta del vostre node quan en sortiu, quan ha acabat qualsevol actualització del firmware o cerca de preajusts, i torna a connectar-se quan l'obriu de nou.

> ℹ️ **Nota:** L'aplicació d'escriptori no té categories de notificacions. En canvi, gestiona les notificacions des de la seva pròpia configuració, descrita a [Preferències de notificacions](desktop#preferències-de-notificacions).

## Quan un missatge us notifica

Una notificació recull els missatges recents de cada conversa. Si un missatge nou s'hi afegeix o no depèn d'on sigueu:

- **Llegint aquella conversa:** no es publica res, perquè el missatge ja és a la pantalla.
- **A l'aplicació, en una altra pantalla:** la notificació s'actualitza sense so.
- **En qualsevol altre lloc:** la notificació s'actualitza i us avisa segons com estigui configurada la seva categoria.

Silenciar una conversa o un canal atura les seves notificacions, excepte un missatge que us menciona. Silenciar un node atura les seves notificacions fins i tot quan us menciona. Com silenciar-los és a [Missatges i canals](messages-and-channels). Una alerta crítica encara us avisa mentre llegiu la seva conversa, i només silenciant-la es calla. Un canal silenciat al dispositiu de ràdio també queda silenciat al telèfon, excepte una alerta crítica o un missatge que us menciona.

## Actuar des d'una notificació

Una notificació de missatge té tres accions:

- **Respon** envia un missatge a aquella conversa sense obrir l'aplicació. La notificació després s'actualitza per mostrar la vostra resposta.
- **Marca com a llegit** esborra el comptador de no llegits de la conversa i descarta la notificació.
- **👍** reacciona al missatge més nou amb un polze amunt.

A Android 11 i posteriors, una notificació de missatge també pot obrir-se com una bombolla flotant, descrita a [Bombolles de converses](messages-and-channels#bombolles-de-converses).

## Al rellotge

Un rellotge Wear OS aparellat amb el telèfon mostra totes les notificacions de MT_SW excepte la notificació del servei, que Android manté al telèfon perquè mai no desapareix. Una notificació de missatge conserva les seves accions al rellotge, i **Respon** allà pot oferir respostes suggerides. La configuració de notificacions del mateix rellotge decideix si MT_SW apareix en absolut.

## Notificacions de prova

A la Configuració (ordinador i telèfon) hi ha tres botons de prova: «Prova d'alarma (SOS)», «Prova d'avís del dispositiu de ràdio» i «Prova de notificació de node nou». Mostren de seguida com són aquestes notificacions i si arriben, sense esperar un esdeveniment real. Un tipus desactivat a la configuració tampoc no arriba com a prova. La prova del vigilant de nodes és als detalls del node.

## Temes relacionats

- [Missatges i canals](messages-and-channels) — silenciar converses i nodes, bombolles i estats dels missatges
- [Primers passos](onboarding) — els passos de notificacions i d'alertes crítiques de la configuració
- [Actualitzacions del firmware](firmware) — la pantalla que obre una notificació d'actualització
- [Descobriment de malles locals](discovery) — què ofereix una invitació a la malla
