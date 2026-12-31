---
title: Missatges i canals
parent: Guia d'usuari
nav_order: 3
last_updated: 2026-12-30
description: Send and receive messages, manage channels, configure encryption, search conversations, and use quick chat, reactions, and message actions.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Missatges i canals

MT_SW admet dos modes de comunicació: **difusions de canal** i **missatges directes**.

## Canals

Els canals són grups de comunicació compartits. Tots els nodes configurats amb la mateixa clau de canal poden llegir i enviar missatges en aquell canal.

### Canal per defecte

Cada node de la malla ve amb un canal **LongFast** per defecte. Està xifrat amb una clau per defecte molt coneguda, així que qualsevol persona del mateix preajust el pot llegir.

### Seguretat del canal

Cada canal porta una icona de cadenat que indica com n'és de ben protegit. Toqueu la icona per veure la mateixa explicació dins de l'aplicació.

| Icona | Què vol dir |
|------|---------------|
| Cadenat verd tancat | El canal està xifrat de manera segura, amb una clau AES de 128 bits o de 256 bits. |
| Cadenat groc obert | El canal no està xifrat de manera segura — no fa servir cap clau, o fa servir una clau d'un byte molt coneguda — i no transporta la ubicació precisa. |
| Cadenat vermell obert | No està xifrat de manera segura, i el canal transporta dades de ubicació precisa. |
| Cadenat vermell obert amb una insígnia d'avís | No està xifrat de manera segura, transporta dades de ubicació precisa, i envia aquestes dades a internet per MQTT. |

La longitud de la clau per si sola no canvia la icona: una clau de 128 bits i una de 256 bits mostren el cadenat verd.

> 🔒 **Seguretat:** Configureu sempre una PSK pròpia i única per a les comunicacions privades. El canal per defecte és deliberadament obert perquè els usuaris nous puguin descobrir la malla — però heu de crear un canal xifrat a part per a qualsevol cosa sensible.

### Afegir un canal

1. Connecteu-vos al vostre node. La fila **Canals** continua en gris fins que l'aplicació té connexió — vegeu [Connexions](connections).
2. Aneu a **Configuració** i després toqueu **Canals** dins de **Configuració**.
3. Toqueu el botó **+** per afegir un canal. L'editor s'obre sobre la nova entrada.
4. Definiu el nom del canal i la **PSK**, i trieu si el canal fa servir l'enllaç de pujada i baixada de MQTT. En posar nom a un canal nou, se us genera una clau nova de 256 bits; la icona d'actualitzar al costat de **PSK** en genera una altra.
5. Toqueu **Desa** per tancar l'editor. El canvi encara només és al vostre telèfon.
6. Toqueu **Envia** a la part inferior de la llista de canals per escriure els canvis al node. **Cancel·la**, o sortir de la pantalla sense tocar **Envia**, els descarta.
7. Opcional: compartiu els canals amb les persones que necessiten accés — vegeu [Compartir i importar canals](#compartir-i-importar-canals).

Tocar un canal existent obre el mateix editor, on podeu canviar el nom, la PSK, l'enllaç de pujada i baixada de MQTT, i la precisió de posició. En un canal que no està xifrat de manera segura, **Ubicació precisa** queda desactivada i el control de precisió s'atura als 15 bits. Amb un firmware 2.7.13 o més nou, l'editor també té **Silencia al dispositiu**, per al vostre propi node i per l'administració remota. Silencia els avisos de timbre, LED i pantalla del canal al dispositiu, i les seves notificacions en totes les aplicacions connectades a ell, excepte una alerta crítica o un missatge que us menciona. Un missatge amb un caràcter de campana encara activa els avisos de campana del dispositiu, si estan activats. A la pestanya **Missatges**, un canal així mostra la icona de silenci, i el seu diàleg **Silencia les notificacions** diu que està silenciat al dispositiu. Un codi de canal compartit mai no porta un silenci, i una importació manté els silencis que l'aplicació va llegir per últim cop del vostre node. Cada canvi en aquesta pantalla — afegir, editar, esborrar, o arrossegar un canal a un nou ordre — espera **Envia** de la mateixa manera.

### Compartir i importar canals

A la pantalla **Canals**, toqueu **Comparteix els canals** per mostrar un codi QR i un enllaç dels canals del vostre node. A Android, en compartir l'enllaç també s'adjunta el codi QR com a imatge. A l'ordinador, **Desa el codi QR** el desa com a PNG, igual que en un navegador que no pot compartir text. Trieu què fa el codi al node de l'altra persona abans de lliurar-lo:

- **Substitueix** sobreescriu tots els canals del seu node amb els vostres i aplica els vostres ajustos LoRa.
- **Afegeix** manté els seus canals i ajustos LoRa i hi afegeix els vostres.

En un telèfon Android amb Bluetooth, **Imprimeix l'etiqueta** en aquest diàleg imprimeix el codi com a etiqueta de canal en una impressora d'etiquetes Niimbot D110 o B1, igual que [un contacte s'imprimeix com a etiqueta amb nom](nodes#imprimir-una-etiqueta-amb-el-nom). L'etiqueta diu el primer canal, la seva regió i preajust, i indica si en escanejar-la s'afegeixen canals o se'n substitueixen. Un conjunt de canals el codi QR del qual seria massa dens per escanejar-lo des de l'etiqueta no s'imprimeix; compartiu menys canals per imprimir-ne un.

Per incorporar els canals d'una altra persona, useu el botó d'importar de la mateixa pantalla: **Escaneja el codi QR de canals compartits**, **Introdueix l'URL de canals compartits** o, en un telèfon amb NFC, **Escaneja els canals compartits per NFC**. El diàleg **Importa els canals** llista els canals que arriben. Un codi fet amb **Substitueix** s'obre amb **Substitueix** seleccionat, un codi fet amb **Afegeix** només ofereix **Afegeix**, i el control **Substitueix** i **Afegeix** només tria el mode: no canvia res al vostre node fins que toqueu **Substitueix els canals** o **Afegeix els canals**. Un canal que reenvia missatges cap a MQTT o des de MQTT, o que comparteix la vostra ubicació, ho indica a la seva fila.

- **Substitueix** esborra els canals del vostre node, i després llista tots els ajustos LoRa que canviaran. Els canvis en l'enviament i la recepció, com apagar la transmissió, van primer en el seu propi grup.
- **Afegeix** manté els canals i els ajustos LoRa del vostre node, us deixa seleccionar els canals que arriben que voleu, i mostra quantes places de canal estan en ús. Si la selecció no hi cap, una línia diu quants canals nous cal desmarcar. Només quan el vostre node és ple podeu desmarcar un canal que ja hi és per fer lloc, i una línia vermella diu aleshores quants dels vostres canals s'eliminaran. Un canal que arriba amb el mateix nom que un dels vostres però amb una clau diferent es marca a la seva fila.

El títol i els botons **Cancel·la** i de confirmació es queden a la vista mentre la llista es desplaça. Si la importació falla, per exemple perquè el node s'ha desconnectat, un missatge ho diu amb un botó **Torna-ho a provar**. Fins que l'aplicació no ha llegit els canals del vostre node, el diàleg ho diu i cap dels botons de confirmació es pot tocar.

Un enllaç de canal compartit a MT_SW des d'una altra aplicació, per si sol, obre el mateix diàleg **Importa els canals**. Qualsevol altre text compartit s'obre com a missatge per enviar.

### Canals arxivats

Una conversa pertany al canal on es va mantenir, no a la posició que aquell canal ocupava. Quan un canal surt del vostre node — escanegeu un QR d'un altre canal, substituïu la clau d'un canal, o canvieu el preajust del modem — la seva conversa s'**arxiva** en lloc d'esborrar-se o de fusionar-se amb el que ocupi el lloc.

Una conversa arxivada:

- es queda a la llista de **Canals** amb el nom que tenia el canal, per sota dels canals del vostre node, marcada amb una icona d'historial;
- conserva tot el seu historial de missatges, cercable com sempre;
- és només de lectura — no podeu enviar, respondre ni reaccionar, perquè el canal ja no és al node per enviar-hi, i no s'ofereix com a destinació per compartir;
- torna automàticament si torneu a afegir aquell mateix canal exacte, i els missatges tornen a la posició activa.

Canviar el preajust del modem també arxiva el canal: el preajust forma part de la identitat d'un canal per defecte, així que **LongFast** i **MediumFast** són canals diferents encara que ni el nom ni la clau hagin canviat. Canviar només la regió no arxiva res.

Per eliminar definitivament una conversa arxivada, feu-li lliscar a l'esquerra a la llista de converses, o manteniu-la premuda i esborreu-la des de la barra d'accions.

## Missatges directes

Els missatges directes (DM) van a un node concret. Quan els dos nodes tenen la clau pública de l'altre, el vostre node xifra el missatge amb la clau pública de l'altre node, així que ningú més de la malla no el pot llegir — ni tan sols els nodes que comparteixen el vostre canal. Un node amb llicència (radioaficionat) mai no xifra: els seus missatges directes surten sense xifrar, els pot llegir qualsevol a l'abast, i només un node amb llicència els accepta.

Tret que el vostre node tingui llicència, ha de tenir ja la clau pública de l'altre node abans de poder enviar un DM. Les claus viatgen dins de la informació del node, que els nodes difonen periòdicament, així que la clau sol arribar sola quan ja heu rebut notícies d'aquell node. Mentre no arriba, un node que té el seu propi parell de claus — el per defecte — rebutja l'enviament en lloc de tornar al xifratge del canal, i el missatge mostra **Falta la clau del destinatari**.

Una conversa amb xifratge de clau pública porta una icona de xifratge a la barra superior. Un cadenat verd tancat vol dir que el missatge directe està protegit amb xifratge de clau pública; una clau vermella ratllada vol dir que la clau pública del node ha canviat i ja no coincideix amb la que el vostre node havia guardat. Toqueu la icona per veure'n els detalls. Aquesta icona descriu el xifratge de la conversa, així que manté els cadenats en totes les versions del firmware en lloc de mostrar les insígnies de signat o verificat de la llista de nodes. Una resposta que arriba xifrada amb una clau de canal en lloc de xifratge de clau pública es queda a la mateixa conversa i porta un cadenat groc obert al costat dels seus detalls de senyal; qualsevol persona amb aquella clau de canal la pot llegir. Manteniu premut el missatge per veure'n els detalls.

### Enviar un missatge directe

1. Obriu la pestanya **Missatges** i seleccioneu una conversa, o manteniu premut un node a la llista de nodes i trieu **Missatge**.
2. Escriviu el vostre missatge i toqueu **Envia**.

Amb un teclat físic, Enter envia el missatge i Maj+Enter comença una línia nova. La tecla Enter del teclat en pantalla sempre comença una línia nova.

### Gestionar la llista de converses

La pestanya **Missatges** llista les vostres converses. Cada fila mostra d'un cop d'ull el que necessiteu, i hi podeu actuar directament:

- **Els esborranys no enviats es conserven.** Escriviu en una conversa i sortiu sense enviar, i el text hi continua quan tornareu. La fila el mostra com a `Esborrany: …` en lloc de l'últim missatge — un esborrany no enviat és el que la fila espera de *vós*.
- **Insígnia de no llegits.** Un comptador és a la fila fins que obriu la conversa.
- **Lliscar a la dreta per silenciar** (lliscar de nou per reactivar) i **lliscar a l'esquerra per esborrar**. Un lliscament silencia fins que el reactiveu. Esborrar us demana confirmació primer; silenciar mostra una barra amb **Desfés**. Aquests silencis són del propi telèfon; un canal silenciat al dispositiu continua silenciat fins que desactiveu **Silencia al dispositiu** a l'[editor de canals](#afegir-un-canal).
- **Manteniu premut per seleccionar** una o més converses, i després useu la barra d'accions per **Fixa**, **Marca com a no llegit**, silenciar o esborrar-les totes juntes. El silenci de la barra d'accions obre **Silencia les notificacions**, on trieu **8 hores**, **1 setmana**, o **Sempre**, o **Reactiva**. Quan totes les converses seleccionades ja estan fixades, **Fixa** es converteix en **Desfixa**. Les converses fixades porten una marca de fixat i pugen a dalt de **la seva pròpia secció**.
- **La icona (i) a la part superior de la llista** obre una guia curta: què fan tocar, mantenir premut i lliscar, com silenciar, i què volen dir les etiquetes d'entrega.
- **Les durades de silenci són les mateixes a tot arreu:** 1 hora, 24 hores, 2 dies, 1 setmana, 2 setmanes, 1 mes o sempre (xats privats, canals i un dispositiu en un canal). Els silencis antics de 8 hores continuen funcionant fins que caduquen. Els missatges silenciats es continuen desant; només s'apaguen les notificacions i el so.
- **La llista es divideix en Canals i Missatges directes**, cadascun amb una capçalera plegable i ordenat per separat — així que un missatge directe fixat puja dins de la seva pròpia secció, no per sobre de la secció de Canals.

### Bombolles de converses

A Android 11 i posteriors, una notificació de missatge es pot obrir com una **bombolla** flotant que es queda a dalt de qualsevol altra cosa que feu. Toqueu la icona de bombolla de la notificació per promoure una conversa; Android recorda l'elecció per conversa, i la configuració de Bombolles del sistema decideix si se n'ofereixen.

### Estats dels missatges

Una etiqueta d'estat apareix només sota **els vostres** missatges enviats (els missatges que arriben d'altres no mostren cap etiqueta d'estat):

| Estat | Significat |
|-------|---------|
| Enviant... | En cua o ja lliurat al vostre node, encara sense resoldre de cap manera. Les dues etapes comparteixen aquest text, però la icona i el color canvien a mesura que avança — un núvol de pujada groc mentre està en cua, una fletxa blava quan el vostre node ja el té |
| Lliurat al destinatari | Ha tornat una confirmació per a un missatge directe |
| Lliurat al destinatari · demostrat | La confirmació més forta. La confirmació portava una prova que només el destinatari podia haver generat. Necessita un firmware 2.8.1 o més nou |
| Ha fallat la prova de lliurament | Alguna cosa ha confirmat el missatge sense la clau que només té el destinatari, així que la confirmació no demostra que el destinatari l'hagi rebut |
| Lliurat a la malla | En una difusió de canal, el missatge ha arribat a la malla (les difusions no tenen confirmació per destinatari) |
| Retransmès, no confirmat pel destinatari | Per a un missatge directe, es mostra en color d'avís — el missatge s'ha retransmès però encara no ha tornat cap confirmació |
| Encaminant per la cadena SF++… | Està sent encaminat o emmagatzemat per la cadena Store & Forward Plus Plus |
| Confirmat a la cadena SF++ | Lliurat i confirmat per la cadena SF++ |
| Error | El lliurament ha fallat — toqueu l'estat per veure el motiu concret (vegeu [Errors de lliurament](#errors-de-lliurament)) |

Toqueu l'estat de qualsevol missatge enviat per obrir-ne els detalls d'entrega. Per a un missatge fallit, o un missatge directe marcat **Retransmès, no confirmat pel destinatari**, trieu **Torna a enviar** per enviar-lo de nou. El missatge conserva el seu lloc a la conversa i el seu estat torna a començar. **Torna a enviar** no s'ofereix per a **Canal/clau no coincideixen** o **El missatge és massa gran per enviar-lo**, que un segon intent no arreglarà, ni en una conversa arxivada.

El mateix diàleg diu el node que ha retransmès: per a un missatge de canal, el node que el va retransmetre, i per a un missatge directe, el node que va retransmetre la confirmació, com **Confirmació retransmesa per Ridge (0x5A)**. Un paquet només porta l'últim byte de l'identificador del node que retransmet, així que el nom és la millor coincidència de l'aplicació entre els nodes que coneix i pot ser erroni. No apareix cap línia quan no s'ha registrat cap retransmissió, quan la confirmació ha tornat directament del destinatari, o quan el vostre node l'ha rebut per MQTT. Una confirmació que ha creuat un pont MQTT i després ha arribat al vostre node per LoRa indica la seva darrera retransmissió LoRa, si el vostre node fa servir un firmware 2.7.5 o més nou.

### Errors de lliurament

Quan un missatge no es pot lliurar, l'indicador d'error mostra què ha anat malament:

| Error | Significat | Què fer |
|-------|---------|------------|
| Sense ruta | No hi ha cap camí fins al node de destinació | El destinatari pot estar fora de línia o fora de l'abast de la malla. Torneu-ho a provar més tard o acosteu-vos. |
| Sense interfície de ràdio | No hi ha cap interfície de ràdio disponible per enviar | Comproveu que el vostre node estigui connectat i disponible. |
| No s'ha pogut lliurar a la malla | S'han esgotat els reintents. La mateixa etiqueta cobreix tres causes subjacents — un retransmissor que rebutja (NAK), un simple temps d'espera esgotat, i quedar-se sense retransmissions. Un missatge que un retransmissor ja ha confirmat es queda com **Lliurat a la malla** o **Retransmès, no confirmat pel destinatari** quan s'acaben les seves retransmissions | Acosteu-vos, milloreu el senyal, o espereu que les condicions millorin. Toqueu l'error per veure la causa concreta. |
| Límit de freqüència | La malla us limita perquè envieu massa de pressa | Espereu abans d'enviar de nou. |
| No autoritzat | La destinació ha rebutjat la petició | Comproveu que teniu el canal i les claus correctes per a aquell node. |
| El destinatari necessita la vostra clau | El xifratge del missatge directe no s'ha pogut completar perquè l'altre node encara no té la vostra clau pública | Intercanvieu la informació del node — la clau hi viatja. És habitual en un primer DM a un contacte nou. |
| Falta la clau del destinatari | No teniu la clau pública del destinatari | Espereu que arribi la informació del seu node, o demaneu-li que la difongui. |
| No s'ha pogut enviar el missatge xifrat | El xifratge ha fallat per a aquest missatge directe | Verifiqueu que els dos nodes hagin intercanviat claus i que tinguin firmwares compatibles. |
| La sessió d'administració ha caducat | Una sessió d'administració remota ha esgotat el temps | Torneu a obrir els ajustos del node remot per iniciar una sessió nova. |
| Clau d'administració no autoritzada | El node de destinació no accepta la vostra clau d'administració | Verifiqueu que la clau d'administració coincideix als dos nodes. |
| Canal/clau no coincideixen | El canal o la clau de destinació no coincideix | Verifiqueu que els dos nodes comparteixen el mateix canal i la mateixa PSK. |
| El missatge és massa gran per enviar-lo | El missatge supera la mida màxima de la càrrega | Acurteu el missatge i torneu-ho a provar. |
| Sense resposta de l'aplicació | L'aplicació o el connector no ha respost a la petició | Torneu-ho a provar o comproveu l'estat de l'aplicació o el mòdul de destinació. |
| Límit de cicle de servei | S'ha arribat al límit regional de temps d'emissió | Espereu que es reiniciï la finestra del cicle de servei. |
| Petició no vàlida | Petició mal formada o no vàlida | Torneu-ho a provar després d'actualitzar o reiniciar l'aplicació si continua. |

> 💡 **Consell:** La majoria d'errors de lliurament es resolen sols. Si un node és accessible de manera intermitent, la malla tornarà a provar. Per als errors **Sense ruta** persistents, comproveu que els nodes Router intermedis estiguin en línia.

## Funcions de missatges

### Xat ràpid

Missatges predefinits per a una comunicació ràpida, útils quan escriure no és pràctic (amb guants, pantalla petita, urgència):

- La fila de xat ràpid està amagada fins que l'activeu. Obriu una conversa, toqueu el menú de desbordament de la barra superior, i després toqueu **Mostra el menú de xat ràpid**. **Amaga el menú de xat ràpid** la torna a retirar.
- La fila porta una entrada integrada, la campana d'alerta 🔔. Afegeix un missatge d'alerta que inclou un caràcter de campana, que els clients que l'admeten marquen com a alerta. Tots els altres botons de la fila són els que heu creat vosaltres.
- Afegiu, editeu, reordeneu i esborreu les vostres pròpies entrades des del mateix menú de desbordament — toqueu **Opcions del xat ràpid**.

![Opció de xat ràpid](../../assets/screenshots/messages_quick_chat.png)

Cada entrada del xat ràpid té un **Nom** — l'etiqueta del botó, limitada a cinc caràcters, en majúscules, i omplerta per vosaltres a partir del text del missatge — i el **Missatge** que porta. Un interruptor decideix què fa tocar el botó. Una entrada nova comença amb **Envia a l'instant**, així que un toc envia el missatge de seguida; apagueu l'interruptor i l'etiqueta canvia a **Afegeix al missatge**, que posa el text al camp d'entrada perquè el editeu abans.

![Diàleg de nou xat ràpid amb nom, missatge i interruptor d'enviar a l'instant](../../assets/screenshots/messages_edit_quick_chat.png)

### Cercar missatges

La cerca cobreix tot l'historial de qualsevol conversa, des de la pantalla de xat:

1. Obriu una conversa (un canal o un missatge directe).
2. Toqueu la **icona de cerca** a la barra superior.
3. Escriviu al camp **Cerca missatges…**. La cerca es fa mentre escriviu, a tots els missatges desats d'aquella conversa.
4. Useu el comptador de resultats **N / M** i les **fletxes anterior / següent** per saltar entre les coincidències, que queden ressaltades a la conversa.

![Barra de cerca de missatges amb comptador de resultats i fletxes anterior/següent](../../assets/screenshots/messages_search_bar.png)

La cerca es queda dins de la conversa des d'on l'heu obert i no arriba a altres canals ni contactes. Cerca als missatges desats al vostre telèfon, així que funciona sense connexió.

### Filtre de missatges

El menú de desbordament de la conversa també porta al filtre de missatges, que amaga els missatges que contenen paraules que llisteu. **Filtre de missatges** obre els seus ajustos, **Mostra N filtrats** revela el que ha amagat en aquesta conversa, i **Desactiva el filtre aquí** l'apaga només per a aquesta conversa. Vegeu [Configuració — Mòduls i administració](settings-module-admin) per a la llista de paraules.

### Bombolles de missatges

Els missatges apareixen com a bombolles de xat — els enviats a la dreta, els rebuts a l'esquerra. Cada bombolla mostra el remitent, l'hora i l'estat d'entrega. Els missatges amb respostes inclouen una vista prèvia citada del missatge original sobre la resposta.

### Format del text

Els missatges admeten **Markdown** lleuger en línia. Els missatges rebuts mostren l'estil amb els caràcters de sintaxi eliminats:

| Tipus | Sintaxi | Es mostra com |
|------|--------|------------|
| Negreta | `**negreta**` | **negreta** |
| Cursiva | `*cursiva*` | *cursiva* |
| Barrat | `~~barrat~~` | ~~barrat~~ |
| Codi en línia | `` `codi` `` | `codi` en monoespai |
| Enllaç | `[etiqueta](https://example.com)` | una **etiqueta** que es pot tocar |

Quan escriviu, poseu el focus al camp del missatge i escriviu almenys tres caràcters per veure una **barra d'eines de format** sota el camp d'entrada. Seleccioneu un text i toqueu un estil per envoltar-lo (torneu a tocar per treure'l); sense selecció, un estil insereix un parell buit amb el cursor entre els marcadors. El botó d'enllaç obre un diàleg per introduir una URL. Mentre escriviu, el camp mostra el text amb format, però el missatge que envieu encara porta els caràcters de Markdown.

El format es transporta com a caràcters literals per la malla, els mateixos bytes que envia el client d'Apple. Els clients que no admeten Markdown (aplicacions antigues, clients de firmware simples) mostren els caràcters `**`/`~~` tal com són. Les URL, les adreces de correu i els números de telèfon s'enllacen automàticament, amb Markdown o sense.

### Mencions

Escriviu `@` mentre redacteu per mencionar un node — un selector suggereix els contactes que coincideixen mentre escriviu. En un missatge rebut, una menció apareix com una etiqueta ressaltada amb el nom del node; toqueu-la per anar directament a la pàgina de detalls d'aquell node.

### Reaccions

Reaccioneu als missatges amb emoji:
- **Manteniu premut** un missatge — o toqueu-lo dues vegades — per fer sortir una barra de reaccions ràpides per sobre de la bombolla. Obrir la barra no envia res.
- La barra es llegeix, de l'esquerra: **Més accions del missatge** (els tres punts), **Més reaccions** (afegir), i després els emojis que més useu, el més usat just al costat del botó d'afegir.
- Toqueu un emoji de la barra per enviar-lo; toqueu **Més reaccions** per obrir el selector complet, o qualsevol punt fora de la barra per tancar-la sense enviar res. Una reacció és un paquet real de la malla, així que només surt quan trieu un emoji.
- Les reaccions apareixen sota la bombolla del missatge
- Diversos usuaris poden reaccionar al mateix missatge
- Podeu reaccionar als vostres missatges o als dels altres
- Toqueu i manteniu premuda una insígnia de reacció per obrir la mateixa barra
- Toqueu una insígnia de reacció per veure qui ha reaccionat. Una reacció rebuda indica el node que la va retransmetre, i els detalls d'entrega de la vostra pròpia reacció indiquen la retransmissió de la mateixa manera que un missatge enviat

![Insígnies de reaccions amb emoji sota un missatge](../../assets/screenshots/messages_reaction.png)

Les reaccions fan servir menys ample de banda de la malla que els missatges de text complets.

### Respondre

**Lliscau un missatge cap a la dreta** per respondre-hi — el redactor s'obre amb aquell missatge citat.
Si lliscau més enllà del llindar de resposta, l'acció s'activa; si deixeu anar abans, torna al seu lloc sense enviar res.
Respondre també és al full d'accions, al qual s'arriba mantenint premut i després tocant **Més accions del missatge**.

### Separadors de dia

Els missatges s'agrupen per dia. El separador sobre el primer missatge de cada dia diu **Avui** o **Ahir** per als dos dies més recents, i la data mateixa per als més antics.

### Anar a l'últim

En desplaçar-vos enrere per una conversa apareix un control per anar a l'últim missatge. Quan arriben missatges mentre sou més amunt, indica el remitent més recent i afegeix un recompte dels altres missatges no llegits. Aquest recompte són missatges, no persones: cinc missatges no llegits d'una sola persona es mostren com el seu nom **+4**.

### Accions del missatge

Manteniu premut o toqueu dues vegades un missatge per obrir la barra de reaccions ràpides, i després toqueu **Més accions del missatge** (la icona de desbordament d'aquella barra) per obrir el full d'accions. La fila d'emojis va al capdamunt del full — allà hi són les reaccions. Sota seu, **Signat · verificat** apareix en un missatge que el vostre node ha comprovat amb la clau del remitent, i **Lliurament demostrat**, **Ha fallat la prova de lliurament**, o **Prova de lliurament no comprovada** apareix quan la confirmació del vostre missatge portava una prova de lliurament. Després hi ha l'hora i l'estat d'entrega del missatge, i per a un missatge rebut el node que li va retransmetre a vós, com **Retransmès per Ridge (0x5A)**. No es mostra cap retransmissió per a un missatge sentit directament del seu remitent o rebut pel vostre node per MQTT. Un missatge que ha creuat un pont MQTT i després ha arribat al vostre node per LoRa mostra la seva darrera retransmissió LoRa, si el vostre node fa servir un firmware 2.7.5 o més nou. Després, aquestes accions:

- **Respon** — cita el missatge a la vostra resposta
- **Copia** — copia el text del missatge al porta-retalls
- **Tradueix** — tradueix un missatge rebut a l'idioma del vostre dispositiu, i alterna entre el text original i el traduït (només versió Google Play; fa servir la traducció al dispositiu). La primera traducció a un idioma demana descarregar un model de llengua d'una sola vegada i us diu la seva mida, i després tradueix quan acaba la descàrrega. Si la descàrrega falla, o el missatge ja és en el vostre idioma, l'aplicació ho diu en lloc de traduir
- **Selecciona** — inicia la selecció múltiple, per poder actuar sobre diversos missatges alhora
- **Silencia els missatges d'aquest dispositiu en aquest canal** — (només canals, no als vostres missatges) trieu una durada de silenci de la llista. Els missatges es continuen desant i visibles; només s'apaguen les notificacions i el so, i només en aquell canal. Apareix una petita icona d'altaveu al costat del nom del dispositiu silenciat, i la mateixa entrada del menú passa a ser **Reactiva aquest dispositiu en aquest canal**. El silenci sobreviu a un reinici de l'aplicació
- **Esborra** — elimina el missatge d'aquest telèfon. Funciona amb qualsevol missatge de la conversa, siguin vostres o no, i no l'elimina del node ni del telèfon de ningú més

### Prioritat dels missatges

L'aplicació envia cada missatge que redacteu amb la mateixa prioritat per defecte — no hi ha cap nivell d'emergència o d'alerta per triar, i res a l'aplicació posa un missatge directe per sobre d'una difusió de canal. Qualsevol priorització entre ells passa al firmware, no aquí. (L'aplicació sí que marca alguns dels seus propis paquets interns, com els paquets d'administració i de traceroute, com a fiables o de fons, però això no és quelcom que controleu des del redactor de missatges.)

### Límits dels missatges

- **Longitud màxima:** 200 bytes (aproximadament 200 caràcters per al text ASCII)
- El límit de 200 bytes s'aplica al redactor de l'aplicació — el límit de la càrrega de la malla és de 233 bytes, així que els missatges d'altres remitents (p. ex. Funcions de l'aplicació) poden arribar una mica més llargs
- **Límit de freqüència:** La malla garanteix un repartiment just del temps d'emissió; un volum de missatges molt alt pot ser limitat
- **Lliurament:** Els missatges es tornen a enviar automàticament si no es rep cap confirmació

## Bones pràctiques

- Useu els canals per a la coordinació de grup
- Useu els missatges directes per a la comunicació privada d'una persona a una altra
- Manteniu els missatges curts — l'ample de banda de la malla és limitat
- Configureu el xifratge per a les comunicacions sensibles

## Temes relacionats

- [Nodes](nodes) — toqueu un node per començar un missatge directe
- [Configuració — Dispositiu i usuari](settings-radio-user) — configureu el xifratge i els preajustos dels canals
- [MQTT](mqtt) — porteu els missatges de canal a internet
- [Configuració del canal](https://meshtastic.org/docs/configuration/radio/channels) — ajustos detallats dels canals a meshtastic.org
