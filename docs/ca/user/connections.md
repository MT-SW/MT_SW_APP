---
title: Connexions
parent: Guia d'usuari
nav_order: 2
last_updated: 2027-01-01
description: Connect your phone, desktop or browser to a mesh node over Bluetooth, USB, TCP/IP or WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Connexions

MT_SW admet diversos mètodes de transport per comunicar el telèfon o l'ordinador amb un node.

## Bluetooth (BLE)

La Bluetooth Low Energy és el mètode de connexió per defecte i el més habitual a Android.

### Vinculació d'un dispositiu

1. Engegueu el vostre node. La majoria de nodes emeten per Bluetooth tan bon punt s'engeguen, així que no cal entrar en cap mode de vinculació. Els nodes amb pantalla tàctil en color surten de fàbrica amb el Bluetooth apagat, així que primer activeu-lo des del menú de la pantalla del mateix node.
2. Obriu l'aplicació i aneu a la pestanya **Connecta**.
3. Toqueu **Cerca dispositius Bluetooth**. Els nodes de la malla propers apareixen a la llista.
4. Seleccioneu el vostre node de la llista.
5. Android us demana la vinculació. Si el vostre node té pantalla, mostra un PIN de sis dígits. Escriviu-lo al diàleg d'Android. Si el node no té pantalla, el PIN és `123456`.

![Cerca de dispositius Bluetooth, amb un node trobat a la llista](../../assets/screenshots/connections_bluetooth_scan.png)

### Connexió amb un codi QR o una etiqueta NFC

Alguns nodes porten un codi de connexió, imprès en una etiqueta o mostrat a la pantalla del node. Escanegeu-lo amb la càmera del telèfon o obriu el botó flotant de la pestanya **Connecta**, toqueu **Escaneja el codi QR de connexió** i apunteu-lo al codi. El mateix botó accepta també l'enllaç enganxat com a URL. El codi pot venir també d'una etiqueta NFC: acosteu el telèfon a una etiqueta que porti la forma d'enllaç `meshtastic://meshtastic/connections`, o trieu primer **Escaneja el codi de connexió NFC** des del botó. L'aplicació pregunta si cal connectar i mostra l'adreça del node, i també el seu PIN de vinculació quan el codi en té un. Toqueu **Connecta** i l'aplicació copia el PIN i fa la vinculació. Fins a Android 16 l'aplicació introdueix el PIN per vosaltres; si Android no ho permet, el diàleg de vinculació us el demana. A Android 17 el diàleg de vinculació sempre us el demana, i l'enganxeu vosaltres. Opció MT_SW: si heu activat el menú d'importació a la barra superior (Configuració, Funcions MT_SW), el mateix menú és el botó més (+) a la part superior de la pestanya **Connecta**, en lloc del botó flotant. A iPhone/iPad el menú escaneja amb la càmera (iOS demana permís per a la càmera) o accepta l'enllaç com a URL; les etiquetes NFC no hi són disponibles.

Si el codi escanejat no és codi de connexió de la malla, o té una adreça que l'aplicació no pot fer servir, apareix el missatge «Aquest codi no és codi de connexió de la malla.» i no es connecta a res. L'adreça de xarxa necessita un servidor, i l'adreça USB necessita un nom de port. El PIN del codi que no té sis dígits entre 100000 i 999999 (és a dir, sense zero inicial) s'ignora, i la vinculació el demana com de costum.

Per crear un codi de connexió per al node al qual esteu connectats, toqueu **Imprimeix l’etiqueta** a la targeta de connexió. Imprimeix una etiqueta de connexió en una impressora d’etiquetes Niimbot D110 o B1, de la mateixa manera que [un contacte s’imprimeix com una etiqueta amb el nom](nodes#printing-a-name-tag), amb els noms del node al costat del codi sota una banda SCAN TO CONNECT en totes les longituds d’etiqueta. La línia inferior indica com es connecta en escanejar (Bluetooth, Wi-Fi o Ethernet, amb "PIN" quan el codi en porta un) i afegeix l’ID del node on hi cap; la targeta d’una B1 té l’ID del node en una línia pròpia, i l’etiqueta de 70 mm de la B1 indica com es connecta en escanejar sota el nom curt, amb l’ID del node a la franja de sota. El botó apareix en un telèfon Android amb Bluetooth, per a un node connectat per Bluetooth o per la xarxa; una connexió USB no té codi per compartir.

> 🔒 **Seguretat:** Quan el node està connectat per Bluetooth i es vincula amb un PIN fix entre 100000 i 999999, el codi porta aquest PIN, i qui escanegi l'etiqueta pot vincular-se amb el node. Desactiveu **Inclou el PIN de vinculació** a la fulla d'impressió per imprimir només l'adreça. El PIN mai no s'imprimeix com a text, i l'aplicació mai no el estableix ni no el canvia. Un node connectat per xarxa, o un que es vincula amb un PIN aleatori o sense PIN, té codi sense PIN.

Per canviar el mètode de vinculació, o per activar el Bluetooth d'un node que el porta apagat de fàbrica, obriu **Configuració → Configuració del dispositiu → Bluetooth**. Vegeu [Configuració — Dispositiu i usuari](settings-radio-user). Més informació a [Configuració del Bluetooth](https://meshtastic.org/docs/configuration/radio/bluetooth) a meshtastic.org.

Feu servir el selector de transport (una fila de botons segmentats sota la targeta de connexió) per canviar entre els transports Bluetooth, Xarxa i USB (només n'hi ha un d'actiu alhora):

![Pantalla de connexions amb el selector de transport que mostra Bluetooth, Xarxa i USB](../../assets/screenshots/connections_transport_filters.png)

En maquinari sense Bluetooth LE el selector no mostra **Bluetooth**, i en maquinari sense host USB no mostra **USB**. Quan **Xarxa** és l'únic transport que queda, el selector s'amaga.

> 💡 **Consell:** Si el vostre node no apareix, comproveu que no estigui ja connectat a un altre telèfon, o fora de l'abast.

La pantalla indica què a la part de l'aplicació bloqueja la cerca, amb la solució al costat:

| Què veieu | Què vol dir |
|---|---|
| Una targeta que demana **Dispositius propers** | El permís no s'ha concedit. **Concedeix el permís** el demana; quan Android deixi de preguntar, el botó passa a **Obre la configuració**. |
| **El Bluetooth està apagat** | L'adaptador és desactivat — la targeta obre la configuració del Bluetooth. |
| **La cerca Bluetooth també necessita els serveis d'ubicació** | Només Android 11 i anteriors: el permís està concedit, però l'interruptor d'ubicació del sistema és apagat. |
| Cap targeta, i sota el títol **No s'han detectat dispositius Bluetooth** | Res d'aquesta part no bloqueja la cerca. El node és fora de l'abast, apagat, o ja està connectat en un altre lloc. |

L'explicació és a aquella targeta, no al botó de cerca: si toqueu **Cerca dispositius Bluetooth** després d'haver-ho refusat una vegada, Android torna a preguntar directament.

### Estat de la connexió

La icona de la pestanya **Connecta** a la barra de navegació mostra l'estat de la connexió amb un color:

| Icona | Estat | Descripció |
|------|-------|-------------|
| 🟢 | Connectat | Enllaç actiu amb el node. La insígnia mostra el transport en ús: Bluetooth, Wi-Fi o USB |
| 🟠 | Connectant | Connectant, carregant la configuració del node i la llista de nodes, o tornant a connectar després d'una caiguda amb una compte enrere fins al següent intent |
| 🔴 | Desconnectat | Sense connexió activa, o l'aplicació ha deixat d'intentar-ho després d'un error. Toqueu **Connecta** per tornar-ho a provar |
| 🟡 | Dispositiu adormit | Un node d'estalvi d'energia ha tancat el Bluetooth per dormir. L'aplicació espera que es desperti i es torni a connectar; no és un error |

Aquests són els quatre estats que l'aplicació modela. «Dispositiu adormit» és normal en configuracions d'estalvi d'energia i no cal fer res.

Quan us connecteu, un indicador d'estat mostra l'estat actual de la connexió. Toqueu **Atura la connexió** per aturar l'intent:

![Estat de connexió](../../assets/screenshots/connections_connecting.png)

La línia d'estat indica el pas en curs: connexió amb el dispositiu, després càrrega de la seva configuració i de la seva llista de nodes. Un pas que dura menys de mig segon s'omet en lloc de mostrar-se un instant. Després d'una caiguda, compta enrere fins al següent intent. **Esperant per connectar** vol dir que una altra part de l'aplicació està usant l'enllaç, com una actualització del firmware per USB; la connexió comença quan acabi. Quan un intent falla, una línia a sota explica per què:

| Missatge | Què fer |
|---|---|
| No s'ha trobat el dispositiu | Engegueu el node i acosteu-vos. |
| No s'ha pogut connectar | Desconnecteu el node de qualsevol altra aplicació o dispositiu. Si no, acosteu-vos, o oblideu el node a la configuració del Bluetooth i torneu a vincular-lo. |
| El dispositiu necessita vinculació | Vinculeu-lo quan ho demani el sistema, amb el PIN de la pantalla del node, o amb el seu PIN fix si n'hi ha un. |
| El dispositiu ha rebutjat la connexió | Normalment falta la vinculació: torneu a provar i introduïu el PIN quan us el demani. |
| La vinculació ha fallat | Comproveu el PIN i torneu a vincular. |
| La connexió s'ha perdut | Acosteu-vos. L'aplicació continua provant-ho. |
| El Bluetooth és apagat | Activeu-lo. A Android 11 i anteriors el missatge també esmenta els serveis d'ubicació, que la cerca necessita en aquestes versions. |

El text d'error del sistema va al registre de l'aplicació, no a la targeta.

Un cop connectats, la targeta de connexió mostra el nom del node i la versió del firmware, la seva força de senyal per Bluetooth, i el preajust i la regió del modem LoRa, per exemple «Llarg abast - Ràpid · Estats Units». Un node amb configuració personalitzada del modem mostra **Personalitzat** en lloc del preajust. Toqueu la fila del preajust per obrir la pantalla LoRa.

Si encara no heu triat cap node, la targeta de connexió diu **Cap dispositiu seleccionat**. Un panell sense res per mostrar ho diu sota el seu títol, amb una pista:

| Panell | Què mostra |
|---|---|
| Bluetooth | **No s'han detectat dispositius Bluetooth**, i «Assegureu-vos que esteu a l'abast del dispositiu.» Inicieu una cerca des del títol. |
| Xarxa | **No s'han detectat dispositius de xarxa**, i «Assegureu-vos que esteu connectats a la mateixa xarxa que el dispositiu.» Es mostra només mentre no s'ha descobert res i **Dispositius de xarxa recents** és buit. **Afegeix el dispositiu manualment…** es queda a sota. |
| USB | **No s'ha detectat cap dispositiu USB**, i «Connecteu un dispositiu amb un cable USB de dades per fer servir el port sèrie.» En un navegador, **No s'ha afegit cap dispositiu sèrie**, amb un enllaç a **Afegeix un dispositiu sèrie…**. |

### Resolució de problemes del Bluetooth

- **No es troba el node:** Apagueu el Bluetooth i torneu-lo a encendre. A Android 11 i anteriors, comproveu també que els serveis d'ubicació del sistema estiguin activats. Aquestes versions no retornen resultats de cerca sense ells.
- **La cerca Bluetooth no ha pogut començar:** Torneu a provar, i si es repeteix, apagueu i encengueu el Bluetooth.
- **La connexió es perd:** Acosteu-vos al node; comproveu si hi ha interferències.
- **La vinculació ha fallat, o no s'ha completat:** Comproveu que el permís **Dispositius propers** estigui concedit, i torneu a vincular.
- **La vinculació ha estat rebutjada:** Oblideu el dispositiu a la configuració Bluetooth d'Android i torneu-ho a provar.
- **No s'ha pogut establir una connexió estable després de diversos intents:** L'aplicació ha deixat de reintentar després de tres encaixos fallits. Un node que falla sempre aquí sol bloquejar-se en tornar a connectar. Apagueu i encengueu el node, i després torneu a tocar-lo a la pestanya **Connecta** per iniciar un intent nou.

## Sèrie USB

Les connexions USB són una alternativa amb cable, útil per a l'ordinador o quan el Bluetooth no és disponible.

### Configuració

1. Connecteu el node al telèfon amb un cable USB de dades. Els cables només de càrrega no porten línies de dades, i un node connectat amb un d'aquests no apareix mai a la llista.
2. L'aplicació demana el permís USB. Toqueu **Permet**.
3. La connexió s'estableix automàticament.

> ℹ️ **Nota:** Les connexions USB necessiten suport OTG als dispositius Android.

### Resolució de problemes del USB

- **Permís USB denegat:** Desconnecteu el node i torneu-lo a connectar. Android ho torna a preguntar en reconnectar.
- **Cap node a la llista:** Comproveu que el cable porti dades i no només corrent, i que el telèfon admeti OTG.

## TCP/IP (xarxa)

Alguns nodes de la malla admeten connectivitat Wi-Fi/Ethernet, cosa que permet connexions basades en TCP per la vostra xarxa local. Primer poseu el node a la xarxa. Connecteu-vos-hi per Bluetooth o USB, obriu **Configuració → Configuració del dispositiu → Xarxa**, i a **Opcions de Wi-Fi** activeu **WiFi activat** i introduïu el **SSID** i la **Contrasenya**. La pantalla de xarxa només apareix per als nodes el maquinari dels quals admet Wi-Fi o Ethernet. Quan el node tingui una adreça, torneu i connecteu-vos-hi per xarxa.

### Connexió per xarxa

1. Assegureu-vos que el node sigui a la mateixa xarxa local que el telèfon o l'ordinador.
2. A la pestanya **Connecta**, seleccioneu **Xarxa** al selector de transport.
3. Trieu el node d'una de dues maneres:
   - **Cerca dispositius de xarxa**: activeu-ho per descobrir automàticament els nodes que s'anuncien a la xarxa local (mDNS / `_meshtastic._tcp`). Els dispositius trobats apareixen a la llista; toqueu-ne un per connectar-vos.
   - **Afegeix el dispositiu manualment…**: introduïu l'adreça IP (o el nom d'equip) del node i el port (per defecte: `4403`), o una URL `ws://` o `wss://` per arribar-hi per WebSocket (més avall).
4. Les adreces de xarxa usades anteriorment es recorden a **Dispositius de xarxa recents** per tornar a connectar (manteniu premut per treure'n un).

### WebSocket

Un node el firmware del qual serveix l'API del telèfon per WebSocket respon a `/api/v1/ws`. El firmware publicat encara no ho serveix. Introduïu-ne l'adreça com a URL, per exemple `ws://192.168.1.50` o `wss://meshtastic.local:9443`. El camí per defecte és `/api/v1/ws`, i el port va a la URL, així que el camp del port no es fa servir. Els nodes fan servir un certificat autosignat que l'aplicació no reconeix, així que a Android i a l'ordinador connecteu amb `ws://`.

Si el node no té res a `/api/v1/ws`, l'aplicació diu que el seu firmware encara no admet connexions WebSocket i que actualitzeu el firmware o us connecteu per TCP. Si rebutja la connexió per un altre motiu, o l'adreça té un camí diferent, l'aplicació diu que comproveu que el camí sigui `/api/v1/ws` i que el firmware del node tingui l'API WebSocket. L'aplicació rebutja una adreça WebSocket al port `4403`, que és l'API TCP del node, i també una que el seu esquema no encaixa amb el port: `ws://` al `443` o al `9443`, els ports on el firmware serveix TLS. Les adreces que només es diferencien per la lletra majúscula o minúscula de l'esquema o del servidor, o per un port per defecte (`80` per a `ws://`, `443` per a `wss://`), són el mateix dispositiu.

La cerca de xarxa fa servir mDNS, que només funciona quan el telèfon i el node són a la mateixa subxarxa. Si el telèfon no està connectat al Wi-Fi, l'aplicació avisa que la cerca de xarxa potser no trobarà res. A Android 17 i posteriors, l'aplicació necessita el **permís de xarxa local** per arribar a un node a la vostra pròpia Wi-Fi, no només per descobrir-lo; per tant, escriure l'adreça a mà no salta un permís denegat. Concediu-lo des de la targeta de la pantalla Xarxa, o des de la secció **Permisos** de la **Configuració**. Un node amb adreça pública, o al qual s'arriba per una VPN, no necessita cap permís.

### Quan fer servir TCP

- El node és a la mateixa xarxa local
- Proves amb un node simulat
- Entorns on el Bluetooth té problemes d'interferències

### Aprovisionament de Wi-Fi per a mPWRD-OS

**Configuració → Aprovisionament de Wi-Fi per a mPWRD-OS** és una eina pròpia i més estreta. Envia les credencials de Wi-Fi per Bluetooth només als dispositius **mPWRD-OS**, fent servir el seu propi protocol. No configura el Wi-Fi d'un node normal de la malla. Està disponible a Android, a l'ordinador i al web.

1. Obriu la pantalla i espereu mentre l'aplicació cerca per Bluetooth, després toqueu el vostre dispositiu a la llista. Cada fila mostra el nom del dispositiu i la força del senyal, i la seva adreça Bluetooth quan la plataforma la informa (Android, i l'ordinador a Linux). A macOS, iOS i al navegador la plataforma amaga l'adreça, així que trieu pel nom. Toqueu **Torna a cercar** si el dispositiu no apareix. En un navegador, **Tria el dispositiu** obre la llista pròpia del navegador.
2. Un enllaç que identifica un dispositiu per adreça mostra primer aquesta adreça i els botons **Connecta** i **Cancel·la**. Compareu l'adreça amb la del dispositiu, i després toqueu **Connecta**. Quan la plataforma no informa adreces, l'enllaç no es pot fer servir: la pantalla ho diu i el dispositiu el trieu vosaltres.
3. Toqueu **Cerca xarxes**, després trieu una xarxa de **Xarxes disponibles**, o activeu **Xarxa oculta** i escriviu el nom a **Nom de la xarxa (SSID)**.
4. Introduïu la **Contrasenya** i toqueu **Aplica**.
Quan el dispositiu s'uneix a la xarxa, la pantalla mostra **Dispositiu connectat** amb la seva **Adreça IP** (**IP no disponible** quan no l'ha informat), i una targeta **Completa la configuració del dispositiu** amb l'inici de sessió per defecte i un botó **Obre el client SSH**. Inicieu sessió per SSH per canviar el nom d'usuari i la contrasenya per defecte.

Si la cerca diu **No s'han trobat xarxes** o falla del tot, acosteu el telèfon al dispositiu i torneu a cercar. Si apareix **No s'ha pogut aplicar la configuració de Wi-Fi**, comproveu la contrasenya i torneu a provar.

## Després de la primera connexió

Estar connectat no és el mateix que poder transmetre.

Un node surt de fàbrica sense regió LoRa definida, i no transmet fins que n'hi poseu una. La primera vegada que connecteu aquest node, l'aplicació obre una configuració guiada, i la pestanya **Connecta** mostra una targeta **Definiu la vostra regió** que la torna a obrir. La configuració comença amb una introducció (**Següent**, o **Ara no** per sortir) i us porta per quatre opcions abans d'un resum:

1. **Regió.** Cerqueu a la llista la regió on sou. L'aplicació suggereix la que correspon a la configuració d'idioma i regió; confirmeu-la o trieu-ne una altra. **Següent** queda inactiu fins que es triï una regió.
2. **Preajust.** El preajust del modem defineix l'abast i la velocitat de la malla, i tothom de la malla fa servir el mateix. **Desa** escriu la regió i el preajust junts. Amb un firmware anterior a la versió 2.8, el node es reinicia després de desar, i la configuració continua quan es torna a connectar.
3. **Nom.** Introduïu els noms que veuran els altres a les seves llistes de nodes i als seus mapes. Amb un firmware que ho ofereix, la pàgina també té un **Missatge d'estat**. **Desa** escriu els noms, i **Omet** continua sense desar. Els operadors amb llicència ometen aquesta pàgina.
4. **Malles properes.** A un node amb el mòdul [Balisa de malla](discovery#balisa-de-malla), activeu **Escolta les balises** per rebre invitacions de malles properes, després toqueu **Uneix-te** o **Afegeix el canal** a una que hàgiu sentit.

La configuració només escriu al node al qual esteu connectats, i només mentre aquesta connexió es manté. Si tanqueu la configuració, l'aplicació no l'obre de nou per a aquest node per iniciativa pròpia. Un cop definida la regió, la targeta ja no es mostra. La pantalla **Configuració** té una fila per al vostre propi node que diu **Configura el dispositiu** fins que la regió és definida, i **Edita la configuració del dispositiu** després.

Un cop definida la regió, la pestanya també avisa si el node només rep: una targeta **La transmissió està desactivada**, que diu «Aquest dispositiu pot rebre, però no enviarà res per LoRa.» Toqueu-la per obrir la pantalla LoRa i tornar a activar **Transmissió activada**. Una regió no definida ja atura el node perquè no transmet, així que l'aplicació ho diu primer i no mostra la targeta de transmissió fins que definiu una regió.

Aquestes targetes apareixen només per al node al qual esteu connectats quan no és en mode gestionat i la seva configuració es pot escriure.

Per més informació, vegeu [Configuració — Dispositiu i usuari](settings-radio-user#configuració-lora).

### Mode transparent

Un node en mode transparent fa de dispositiu de ràdio per a un altre programa, com ara meshtasticd. Passa els marcs LoRa en brut a aquest programa i no fa res més, així que els missatges, les posicions, les actualitzacions de nodes i l'administració remota no funcionen des de l'aplicació.

Quan us connecteu a un node amb el mode transparent activat, l'aplicació mostra un avís amb dues opcions:

- **Apaga** desactiva el mode transparent i deixa tots els altres ajustos LoRa tal com estaven. Això atura qualsevol amfitrió que faci servir el node com a dispositiu de ràdio. L'aplicació informa que ha anat bé quan el node confirma que el ajust és apagat. Si el node encara el mostra activat, o no respon, l'avís ho diu i ofereix **Torna a provar**.
- **Deixa activat** tanca l'avís. Una targeta **El mode transparent és activat** es queda a la pestanya **Connexions** durant tota la connexió; toqueu-la per tornar a obrir l'avís. L'avís també torna la pròxima vegada que us connecteu al node.

Mentre el mode transparent és activat, el redactor de missatges es substitueix per una línia que diu que l'enviament és desactivat, i un reenviament o una reacció es rebutja pel mateix motiu. També es rebutja una resposta escrita en una notificació de missatge, i una notificació diu per què.

També podeu canviar el ajust a **Configuració → LoRa**, a la targeta **Avançat**, per al node al qual esteu connectats. Apagar-lo allà es confirma de la mateixa manera: l'avís llegeix el ajust i informa del resultat. Activar-lo també es confirma: el desament acaba quan el node informa que el mode transparent és activat. El firmware que no admet el mode transparent ignora el ajust, i el desament ho diu.

Substituir els canals amb un enllaç o un codi QR, o importar un fitxer de configuració, deixa el mode transparent al node tal com està.

## Notificacions adaptatives

A Android 16 i posteriors, **Configuració** té una fila **Notificacions adaptatives** just sobre la secció d'informació (al costat de la gestió de notificacions de l'aplicació). Posa una cosa que trieu a la barra d'estat i a la notificació del servei:

- **Estat de la malla:** tot el que fa referència al vostre node — la connexió, quants nodes són en línia, els missatges no llegits, la bateria, el temps en marxa, la càrrega del canal i el temps d'emissió, el trànsit (enviat, rebut, erroni, duplicats, retransmesos), el nivell de soroll i la càrrega del maquinari: processador (CPU), RAM, memòria flash, PSRAM i la força del senyal Wi-Fi (el que informi el node). La barra d'estat mostra els nodes en línia, com ara `5/12`.
- **Segueix un node:** la bateria del node triat, el senyal, el rol, la càrrega del canal i el temps d'emissió, el trànsit i la càrrega del processador i de la memòria (el que el node va enviar l'últim cop), quan es va sentir per última vegada, els seus salts i la seva distància respecte del vostre node. La barra d'estat mostra la seva bateria, o quant de temps fa que es va sentir quan no informa de bateria. Trieu el node d'una llista amb els preferits primer, després els sentits més recentment, o cerqueu-lo pel nom.

Toqueu la fila per iniciar-ne una, canviar a l'altra o aturar-la. Només n'hi ha una en marxa alhora, i és apagada fins que la inicieu. A la pantalla de detalls d'un node, **Segueix a les notificacions adaptatives** comença a seguir aquell node directament.

Mentre n'hi ha una en marxa, la fila diu què mostra i té un botó **Atura**, i la notificació del servei té l'acció **Atura les notificacions adaptatives**. Qualsevol de les dues la finalitza i deixa el dispositiu connectat; la notificació torna al seu estat habitual de connexió i a les estadístiques de la malla.

Una connexió perduda la manté en marxa i mostra l'estat de la connexió fins que el node torna. Desconnectar, canviar de node, o esborrar o ignorar el node seguit, l'atura. Si la fila diu que les notificacions adaptatives són desactivades per a l'aplicació, Android la mostra com una notificació ordinària fins que les permeteu a la configuració del sistema.

## Comportament en reconnectar

L'aplicació torna a connectar-se al darrer node seleccionat en arrencar. Podeu canviar de transport des de la pestanya **Connecta** en qualsevol moment.

Un node atén una connexió WebSocket alhora. Quan una altra aplicació se la queda («Una altra aplicació s'ha quedat la connexió WebSocket d'aquest dispositiu»), o el node la tanca per un missatge massa gran, l'aplicació no es torna a connectar sola, fins i tot quan la xarxa torna. Torneu a connectar des de la pestanya **Connecta** per recuperar-la.

Per desconnectar, toqueu el botó de desconnexió a la pestanya **Connecta**:

![Desconnectar del node](../../assets/screenshots/connections_disconnect.png)

## Mosaic de Configuració ràpida

A Android podeu afegir un mosaic **MT_SW_APP** a la Configuració ràpida: baixeu la persiana de notificacions, toqueu el botó d'edició (llapis) i arrossegueu el mosaic al lloc.

- **Connectat** - el mosaic és actiu i mostra el nom curt del vostre node. Toqueu-lo per desconnectar, igual que el botó de desconnexió de la pestanya **Connecta**.
- **Connectant** - el mosaic és actiu i diu «Connectant». Toqueu-lo per cancel·lar.
- **Desconnectat** o **Dispositiu adormit** - el mosaic és inactiu. Toqueu-lo per tornar a connectar-vos al darrer node seleccionat.
- **Cap dispositiu seleccionat** - toqueu el mosaic per obrir la pestanya **Connecta** i triar un node.

Desconnectar oblida el node seleccionat, així que després d'una desconnexió el mosaic obre la pestanya **Connecta**. Si Android no deixa que l'aplicació es torni a connectar en segon pla, el mosaic obre l'aplicació i la connexió comença des d'allà. En un telèfon bloquejat, el mosaic us demana primer desbloquejar-lo.

## Connexions a l'ordinador

A l'ordinador (Linux/macOS/Windows), l'aplicació admet:
- **Bluetooth (BLE)** — mitjançant la biblioteca Kable; funciona a macOS, Linux i Windows
- **Sèrie USB** — el mètode principal de connexió amb cable
- **TCP/IP** — per als nodes connectats a la xarxa, o [WebSocket](#websocket) amb una URL `ws://`

Vegeu [Aplicació d'escriptori](desktop) per als detalls de cada plataforma i les dreceres de teclat.

## Connexions al web

L'aplicació web arriba a un dispositiu mitjançant les APIs pròpies del navegador per Bluetooth i port sèrie, i per [WebSocket](#websocket) a la xarxa, així que el que ofereix depèn del navegador:

| Transport | Funciona a |
|---|---|
| Bluetooth | Chrome, Edge i Opera a Windows, macOS, ChromeOS i Android. Chrome a Linux necessita `chrome://flags/#enable-experimental-web-platform-features`. |
| Sèrie USB | Chrome, Edge i Opera a un ordinador. |
| Xarxa | Qualsevol navegador, a un node que serveix l'API del telèfon per WebSocket. Un navegador no pot obrir la connexió TCP al port `4403`. |

El selector només mostra els transports que té aquest navegador, i una targeta diu què falta i quins navegadors ho tenen. Firefox i Safari no tenen ni Bluetooth ni port sèrie, així que només ofereixen **Xarxa**.

- **Bluetooth:** **Cerca dispositius Bluetooth** obre el selector de dispositius del navegador. Triar-hi un node és la selecció, i l'aplicació es connecta de seguida. Un node que necessita vinculació fa que el sistema demani el seu PIN, el de la pantalla del node o el seu PIN fix.
- **Sèrie USB:** el navegador només llista els ports que heu permès a aquest lloc, així que un node connectat no apareix sol. **Afegeix un dispositiu sèrie…** obre el selector de ports del navegador, filtrat pels xips i plaques de port sèrie USB que fan servir els nodes de la malla, i es connecta al port que trieu. **Mostra tots els ports sèrie…** l'obre sense filtre. Una placa coneguda es mostra pel nom, com RAK4631, i els altres ports pel seu xip o identificador USB.
- **Xarxa:** **Afegeix el dispositiu manualment…** accepta una URL `ws://` o `wss://`, o només un servidor. Un servidor sol al port `443` o `9443`, els ports on el firmware serveix TLS, es connecta amb `wss://`, i al port `80` amb `ws://`; a qualsevol altre port fa servir `wss://` quan la pàgina s'ha obert per `https://` i `ws://` en cas contrari. A meshtasticd useu el port `9443`: el seu `HTTPPort` simple només escolta al mateix node tret que es defineixi `HTTPBindAll`. Una adreça IPv6 va entre claudàtors, com `[fd00::1]`. No hi ha cerca de xarxa en un navegador. Una adreça `wss://` necessita que primer accepteu el certificat del node: obriu en una pestanya `https://` i l'adreça i el port del node, com `https://192.168.1.50:9443`, i accepteu l'avís. Chrome demana permís d'accés a la xarxa local la primera vegada que una pàgina oberta per `https://` arriba a un node; alguns navegadors bloquegen una adreça `ws://` des d'aquesta pàgina, així que hi useu `wss://`. Un navegador no diu a la pàgina per què ha fallat un WebSocket, així que el missatge de l'aplicació enumera què cal comprovar per a l'adreça que ha provat.

## Temes relacionats

- [Primers passos](onboarding) — configuració de la primera obertura i permisos
- [Configuració — Dispositiu i usuari](settings-radio-user) — Bluetooth, regió i configuració de xarxa
- [Missatges i canals](messages-and-channels) — envieu el primer missatge un cop connectat el node
- [Nodes](nodes) — vegeu qui més és a la vostra malla
- [Aplicació d'escriptori](desktop) — detalls de connexió propis de l'ordinador
- [Dispositius compatibles](https://meshtastic.org/docs/hardware/devices) — llista completa de nodes compatibles a meshtastic.org
