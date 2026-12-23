---
title: Funcions de l'aplicació
parent: Guia d'usuari
nav_order: 19
last_updated: 2026-10-21
description: Expose mesh capabilities to the Android system and on-device AI assistants such as Gemini, so they can run mesh workflows without opening the app.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Funcions de l'aplicació

Les funcions de l'aplicació exposen les capacitats de MT_SW al sistema Android i als assistents d'IA del dispositiu (com Gemini) mitjançant l'API de funcions d'aplicació d'Android. Amb elles activades, un assistent pot descobrir i activar fluxos de la malla per vosaltres — per exemple enviar un missatge o comprovar l'estat de la malla — sense que obriu l'aplicació. Les funcions de l'aplicació estan disponibles **només a les versions d'Android de Google**.

> ℹ️ **Nota:** Això és independent de l'assistent **Chirpy** de dins de l'aplicació. Les funcions de l'aplicació permeten que l'assistent d'IA *del sistema* actuï sobre la vostra malla; Chirpy és un assistent conversacional a la mateixa aplicació MT_SW.

## Activar les funcions de l'aplicació

Controleu les funcions de l'aplicació des de **Configuració → IA del sistema**. La pantalla té:

- Un **interruptor general** amb l'etiqueta **«Permet l'accés de la IA»**, amb el subtítol *«Deixa que els assistents d'IA del sistema (p. ex. Gemini) descobreixin i usin les funcions de la malla»*. Quan és apagat, cap funció no s'exposa al sistema.
- Un **interruptor individual per a cada funció**, perquè en pugueu exposar només les capacitats que vulgueu.

> ⚠️ **Important:** Les funcions de l'aplicació vénen activades. A la versió de Google, l'interruptor general i cada funció individual, **Envia un missatge** inclòs, comencen activats — així que un assistent pot llegir les dades de la vostra malla i enviar missatges a la vostra malla fins que apagueu **Permet l'accés de la IA**.

Les funcions s'agrupen en una secció **Funcions d'escriptura** (les que canvien alguna cosa o envien dades a la vostra malla) i una secció **Funcions de lectura** (les que només retornen informació).

![Pantalla de funcions de l'aplicació amb l'interruptor general i els de cada funció](../../assets/screenshots/app-functions_settings.png)

La captura té **Envia un missatge** i **Obté els missatges recents** apagats per il·lustrar el control individual de cada funció; una instal·lació nova mostra tots els interruptors activats.

### Funcions d'escriptura

| Funció | Què fa |
|----------|--------------|
| **Envia un missatge** | Envia un missatge de text a un contacte (missatge directe) o a un canal. Rebutja un text de més de 228 bytes, i envia com a molt cinc missatges per minut, així que mantingueu curts els missatges que redacti l'assistent. |

### Funcions de lectura

| Funció | Què retorna |
|----------|-----------------|
| **Obté l'estat de la malla** | Si esteu connectats a un node, i quants nodes són en línia. |
| **Obté la llista de nodes** | La llista de nodes de la vostra malla. |
| **Obté la informació dels canals** | Informació sobre els vostres canals. |
| **Obté l'estat del dispositiu** | L'estat del vostre node connectat. |
| **Obté els detalls del node** | Informació detallada d'un node concret. |
| **Obté les mètriques de la malla** | Telemetria i mètriques de la vostra malla. |
| **Obté els missatges recents** | Missatges recents de les vostres converses. |
| **Obté el resum de no llegits** | Un resum dels missatges no llegits. |

## Privadesa

> 🔒 **Privadesa:** La funció **Envia un missatge** permet que un assistent envii missatges a la vostra malla en nom vostre, i les funcions de lectura li exposen dades de nodes, missatges i mètriques. Com que totes comencen activades, l'elecció que feu aquí és què apagar i no què encendre. Cada funció té el seu propi interruptor, i **Permet l'accés de la IA** els apaga tots de cop.

## Temes relacionats

- [Missatges i canals](messages-and-channels) — enviar missatges directament a l'aplicació
- [Nodes](nodes) — la llista de nodes d'on tiren les funcions de lectura
- [Mètriques dels nodes](node-metrics) — la telemetria darrere de Obté les mètriques de la malla
