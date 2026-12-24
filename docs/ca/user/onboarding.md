---
title: Primers passos
parent: Guia d'usuari
nav_order: 1
last_updated: 2026-12-18
description: Configuració de la primera execució — permisos, flux d'introducció i passos següents després de connectar el vostre node.
aliases:
  - first-launch
  - setup
  - intro
---

# Primers passos

Aquesta pàgina tracta del flux de la primera execució de l'aplicació MT_SW per a Android, per a què serveix cada permís i com revisar-los més endavant.

## Primera execució

Quan obriu l'aplicació per primera vegada, l'aplicació us guia per un flux introductori que configura els permisos i els paràmetres essencials. Completeu cada pas en ordre o salteu-lo — res aquí és una oferta d'una sola vegada. Cada permís es pot revisar i concedir més tard des de la secció **Permisos** de la **Configuració** dins de l'aplicació.

### Pantalla de benvinguda

La pantalla de benvinguda presenta MT_SW amb tres files de funcions:

| | |
|---|---|
| **Connectat a tot arreu** | Comuniqueu-vos fora de la xarxa elèctrica amb els vostres amics i la comunitat, sense cobertura mòbil. |
| **Creeu les vostres pròpies xarxes** | Munteu fàcilment xarxes mesh privades per a una comunicació segura i fiable en zones remotes. |
| **Localitzeu i compartiu ubicacions** | Compartiu la vostra ubicació en temps real i mantingueu el vostre grup coordinat amb les funcions GPS integrades. |

Toqueu **Comenceu** per continuar pel flux de configuració.

![Pantalla de benvinguda](../../assets/screenshots/onboarding_welcome.png)

## Permisos

L'aplicació demana diversos permisos durant la configuració. Cadascun té un propòsit concret, i alguns són necessaris per a la funcionalitat bàsica.

### Permís de Bluetooth

El Bluetooth és el mètode de connexió principal entre el vostre telèfon i un node de la xarxa mesh. La pantalla **Bluetooth** mostra què us aporta el permís:
- **Descobriment** — trobar i identificar els dispositius MT_SW propers.
- **Configuració** — gestionar sense fils la configuració i els canals del dispositiu.

A Android 12 i posteriors, Android demana una sola vegada els **Dispositius propers**, i aquesta concessió cobreix tant l'escaneig com la connexió. Sense ella, caldrà usar connexions USB o TCP. En maquinari sense Bluetooth LE, la configuració salta aquesta pantalla.

### Permís d'ubicació

> ℹ️ **Nota:** la ubicació no és necessària per al Bluetooth a Android 12 i posteriors. **Android 11 i anteriors** mostren un sol pas d'ubicació, a la pantalla del Bluetooth, en lloc de dos — aquestes versions tracten un escaneig Bluetooth com una capacitat d'ubicació, així que l'aplicació demana Ubicació en lloc de «Dispositius propers». Demanar-ho dues vegades us empenyeria cap al punt on Android deixa de mostrar el diàleg (una segona denegació a Android 11; la casella «No tornis a preguntar» a Android 10 i anteriors). A **Android 12 i posteriors** els dos són separats: «Dispositius propers» es declara `neverForLocation`, i rebutjar la Ubicació no us impedeix trobar o connectar-vos a un node.

MT_SW també usa la vostra ubicació per a:
- Mostrar la vostra posició al mapa de la xarxa mesh
- Calcular les distàncies als altres nodes
- Compartir les vostres coordenades GPS amb altres membres de la xarxa (si ho activeu)

A Android 12 i posteriors, trieu **Precisa** per compartir la vostra posició amb la xarxa: una concessió aproximada encara us mostra al mapa, però compartir la posició necessita una ubicació precisa.

Concediu **«Mentre s'usa l'aplicació»**. L'aplicació no demana la ubicació en segon pla — `ACCESS_BACKGROUND_LOCATION` no és al seu manifest — així que Android no oferirà l'opció «Sempre», i les actualitzacions de posició es fan mentre l'aplicació és en primer pla o executant el seu servei en primer pla.

Si ho rebutgeu, la resta de l'aplicació continua funcionant: a Android 12 i posteriors, el Bluetooth no es veu afectat i només es desactiven la posició al mapa i la compartició de posició. A Android 11 i anteriors, l'escaneig Bluetooth també s'atura, perquè aquest és el permís del qual depèn Android — i els **Serveis de ubicació** del sistema també han d'estar activats perquè un escaneig retorni alguna cosa.

### Permís de notificacions

Les notificacions us avisen de:
- Missatges entrants dels canals i dels missatges directes
- Nodes nous que s'uneixen a la xarxa mesh
- Bateria baixa en un node remot

Les preferències de notificacions es poden ajustar més tard a la configuració del sistema Android — l'aplicació crea un canal de notificacions per a cada categoria (més alguns interns, com el del servei en segon pla), així que podeu activar-les o silenciar-les una a una.

### Permís d'alertes crítiques

Les alertes crítiques són notificacions d'alta prioritat que trenquen el No molestar — per a alertes d'emergència de la xarxa mesh i missatges urgents.

Aquest pas no és una petició de permís en execució. No hi ha cap diàleg de concessió o denegació: el botó obre la pàgina de configuració del sistema Android per al canal **Notificacions d'alerta** de l'aplicació, on activeu vosaltres mateixos el comportament de prioritat. Toqueu **Configura les alertes crítiques** per obrir aquella pàgina, o **Ometeu** per continuar — podeu arribar a la mateixa pàgina més tard des de la configuració de notificacions d'Android per a MT_SW. Aquest pas només apareix si heu concedit les notificacions a la pantalla anterior — si les saltuegeu o les rebutgeu, la configuració acaba allà.

### Revisar els permisos més tard

La secció **Permisos** de la **Configuració** resumeix en quin estat és cada permís en execució. A Android 12 i posteriors en llista cinc: **Permís de dispositius propers** (Bluetooth), **Permís d'ubicació**, **Notificacions de l'aplicació**, **Permís de càmera** (per escanejar els codis QR de canals, contactes i de connexió) i **Permís de xarxa local** (per trobar i arribar als nodes de la vostra xarxa Wi-Fi). En maquinari sense Bluetooth LE, la fila **Permís de dispositius propers** s'omet. A Android 11 i anteriors una sola fila **Permís d'ubicació** cobreix el Bluetooth i la ubicació, així que n'hi ha quatre. Les dues últimes mai no es demanen durant la configuració, només quan una funció les necessita per primera vegada.

La secció diu *Tot permès* quan tots els permisos estan concedits, *Res no necessita la vostra atenció* quan alguns no s'han demanat mai, i indica un recompte quan n'hi ha un de denegat — en aquest cas s'expandeix sola. Toqueu la fila per expandir-la o plegar-la en qualsevol moment:

| Estat | Què fa tocar la fila |
|---|---|
| **Permès** | Obre la pàgina del sistema, perquè la pugueu revisar o revocar |
| **Encara no demanat** | El demana |
| **Denegat — seleccioneu per permetre** | Explica per a què serveix el permís, i després torna a preguntar si hi esteu d'acord |
| **Bloquejat — seleccioneu per obrir la configuració del sistema** | Android ja no mostrarà el seu diàleg, així que obre la pàgina on el podeu tornar a activar |
| **No requerit en aquesta versió d'Android** | Res — el permís no existeix al vostre dispositiu |
| **Només aproximat** | Es mostra a la fila d'ubicació mentre la compartició de posició està activada i Android només concedeix una ubicació aproximada. Compartir necessita una ubicació precisa |

Això importa sobretot per a les notificacions. Si les rebutgeu durant la configuració, aquesta fila és el camí de tornada: Android deixa de mostrar el diàleg quan l'heu rebutjat amb fermesa (una segona denegació), i en aquest moment aquesta fila passa a **Bloquejat** i us envia a la pàgina de configuració del sistema. La petició de notificacions només existeix a Android 13 i posteriors — a les versions anteriors les notificacions estan activades per defecte i es gestionen des de la configuració del propi Android.

## Després de la configuració

Després de concedir els permisos, l'aplicació obre la interfície principal. La primera acció hauria de ser connectar un node de la xarxa mesh — vegeu [Connexions](connections) per a instruccions detallades. Un node que encara no té una regió LoRa obre una configuració guiada la primera vegada que el connecteu — vegeu [Després de la primera connexió](connections#després-de-la-primera-connexió).

> 💡 **Consell:** si heu saltat algun permís durant la configuració, obriu la secció **Permisos** de la **Configuració** a l'aplicació. Hi apareix cada permís en execució amb el seu estat actual i una manera de tornar-hi — incloses les notificacions, per les quals el sistema no tornarà a demanar res per si sol.

Les funcions també demanen en context. A la pestanya **Connecta**, una targeta sobre la llista de dispositius explica per a què serveix el permís de Bluetooth i ofereix **Concedeix el permís**; quan Android deixa de demanar-lo, aquest botó passa a ser **Obre la configuració**.

## A Google TV

> De moment no publiquem la versió per a televisor.

L'aplicació s'instal·la a Google TV i funciona només amb el comandament. La configuració acaba després del pas del Bluetooth. El focus es mostra com un anell, i les llistes de nodes i de contactes s'obren a la seva primera fila; **Enrere** des del contingut d'una pantalla porta a la pestanya activa, i un segon **Enrere** porta a l'inici. Al mapa, **Selecciona** comença a desplaçar-se amb la creueta direccional, **Selecciona** de nou amplia, mantenir-lo allunya, i **Enrere** surt. A **Canals**, cada canal té al costat **Puja**, **Baixa** i **Elimina**.

Sou nous a les xarxes mesh? La [guia de primers passos](https://meshtastic.org/docs/getting-started) a meshtastic.org explica la selecció de maquinari, la configuració inicial del node i la vostra primera configuració de xarxa mesh.

## Temes relacionats

- [Connexions](connections) — aparella el vostre primer node
- [Missatges i canals](messages-and-channels) — envieu el vostre primer missatge
- [Nodes](nodes) — veieu qui més hi ha a la vostra xarxa mesh
- [Mapa i punts de ruta](map-and-waypoints) — veure les posicions dels nodes
- [Configuració — Dispositiu i usuari](settings-radio-user) — configureu el vostre node i el perfil d'usuari
