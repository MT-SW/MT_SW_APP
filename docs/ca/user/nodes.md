---
title: Nodes
parent: Guia d'usuari
nav_order: 4
last_updated: 2026-12-22
description: Consulteu, filtreu i ordeneu els nodes de la xarxa — vegeu els detalls, la qualitat del senyal, els rols i les accions ràpides.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Nodes

La pantalla de Nodes mostra tots els nodes visibles a la vostra xarxa.

## Llista de nodes

La llista de nodes mostra tots els nodes que el vostre node ha escoltat, incloent-hi:
- **Nom del node** — el nom llarg del node, o el nom visible que li heu posat (vegeu [Noms visibles](#noms-visibles))
- **Nom curt** — identificador de 4 caràcters
- **Qualitat del senyal** — SNR, RSSI i una paraula de qualitat, que es mostren només per als nodes que el vostre node ha escoltat directament. En la disposició Completa, un node que arriba per un repetidor mostra aquí el nombre de salts; un node escoltat només per MQTT no mostra cap de les dues coses
- **Escoltat per últim cop** — temps des de l'última comunicació
- **Distància** — distància estimada (si es comparteixen les posicions)
- **Altitud** — altitud de l'última posició del node, que es mostra només quan la posició en porta una
- **Bateria** — nivell de bateria del node remot (si la telemetria està activada)

### Triar què mostra la llista

La llista té dues densitats, que es configuren a **Configuració → Disposició del node**. **Completa** mostra tots els camps que el node ha informat i amaga els que no ha informat. **Compacta** hi cap més nodes a la pantalla i us deixa triar els camps: **Energia**, **Hora de l'última escolta**, **Hora relativa de l'última escolta**, **Distància i direcció**, **Salts de distància**, **Senyal (només directe)**, **Canal** i **Dispositiu i rol**. L'interruptor **Mètriques de l'entorn** s'aplica a les dues densitats. Una vista prèvia sobre els interruptors mostra l'efecte abans de sortir de la pantalla.

### Dades addicionals sota cada node

La línia addicional sota cada node té tres parts, que s'activen a **Configuració → Disposició del node**:

- **Mètriques de l'entorn** — tensió i corrent del sensor (del paquet de telemetria d'entorn o d'energia; la tensió al costat del percentatge de la bateria no es repeteix) a la part superior, i tots els sensors meteorològics a sota (temperatura, humitat, pressió, vent, pluja, llum, UV i altres). Ocupa tantes línies com calgui.
- **Estadístiques addicionals → Èter** — amb etiquetes curtes (sense elles quan està activat «Només icones»). Un node amb nombre de salts les mostra només com a icones, des del costat dret de la línia «Salts», sense línia addicional: la utilització del canal i el temps d'emissió (per als nodes que no són el vostre, ja que el vostre ja les mostra més amunt) i el nivell de soroll (amb correcció LNA, si està configurada).
- **Estadístiques addicionals → Paquets** — una línia separada a la vora dreta: TX, RX, B (dolents), D (duplicats) i Przek. (retransmesos).
- **Estadístiques addicionals → Maquinari** — una línia separada a la vora dreta: CPU, memòria utilitzada (RAM), flaix i PSRAM, i la potència del senyal Wi-Fi del node.

Les tres opcions d'estadístiques estan activades per defecte. Només es mostren les dades més recents dels paquets del node, sense historial ni mesuraments en directe; si l'últim paquet no tenia un valor, es pren d'un de anterior. Els camps que un node no envia s'amaguen.

Visualització: **Pàgines** (una pàgina alhora; les pàgines canvien soles, i si lliscau cap a l'esquerra o cap a la dreta les canvieu manualment i el canvi automàtic s'atura una estona) o **Tot alhora**. L'interruptor **Només icones (sense etiquetes)** funciona independentment de la disposició i també treu les etiquetes dels salts i del canal de la targeta del node (en la disposició completa); el botó (i) al costat explica les icones. La vista prèvia de la configuració reflecteix tots els interruptors alhora.

### Indicadors d'estat del node

| Indicador | Significat |
|-------|---------|
| Hora de l'última escolta en verd | Node escoltat en les últimes 2 hores |
| Hora de l'última escolta normal | Node no escoltat des de fa més de 2 hores |
| Hora de l'última escolta en taronja amb una icona de senyal barrada | No escoltat des que van canviar la configuració LoRa del vostre node, per això no es pot contactar des d'aquí |
| Nom ratllat | Node que heu ignorat |
| ⭐ Preferit | Node que heu marcat com a preferit. |

No hi ha un nivell «fora de l'abast» a part, però l'estat taronja de no accessible té prioritat sobre el verd: un node pot estar en línia i encara no ser accessible amb la configuració actual. Els nodes que es coneixen només per MQTT mai no es mostren com a no accessibles. L'estat taronja requereix que el vostre node tingui el firmware 2.8.1 o posterior, la primera versió que informa quins nodes ha escoltat amb la seva configuració LoRa actual.

### Colors de la bateria a la llista

El nivell de la bateria a la llista de nodes té color perquè veieu d'un cop d'ull la situació energètica. Els colors són els mateixos que a tota l'aplicació:

| Color | Nivell de la bateria | Significat |
|-------|---------------|---------|
| Daurat | 50 % i més (i alimentació externa) | Bo |
| Vermell | Del 20 % al 49 % | Regular: és hora de pensar a carregar-lo |
| Morat | Menys del 20 % | Baix: el node pot desaparèixer aviat de la xarxa |

Un node amb alimentació externa (adaptador, placa solar) es mostra com a totalment carregat.

### Salut de la xarxa i colors

La pantalla **Salut de la xarxa** mostra com van tots els nodes alhora. A dalt hi ha un anell amb la proporció de nodes en bon estat, el nombre de nodes en cada estat i quants estan en línia. Cada pestanya (Energia, Senyal, Èter, Entorn, Recursos, Trànsit, Veïns) té una icona del color del pitjor node d'aquella pestanya.

| Color | Significat |
|-------|---------|
| Daurat | Bo |
| Vermell | Regular |
| Morat | Dolent |
| Blanc (negre en un tema clar) | Molt dolent |
| Gris | No hi ha dades per jutjar |

Límits de cada pestanya:

- **Energia**: bo: 50 % o més, o alimentació externa; regular: 20-49 %; dolent: 5-19 %; molt dolent: menys del 5 %.
- **Senyal**: el color d'un node segueix el seu nivell de soroll (noise floor), després de la correcció LNA si n'hi ha una: bo per sota de -100 dBm; regular de -100 a -90 dBm; dolent de -90 a -80 dBm; molt dolent de -80 dBm amunt. El número gran de la llista és justament aquest nivell de soroll. El SNR (als gràfics, al resum i a l'informe) es valora com a la llista de nodes, segons el preset i la configuració de la ràdio, vegeu [Com funciona el mesurador de senyal de MT_SW](signal-meter).
- **Èter** (utilització del canal): bo: per sota del 15 %; regular: 15-25 %; dolent: 25-40 %; molt dolent: 40 % o més.
- **Veïns**: bo: 3 o més; regular: 2; dolent: 1; molt dolent: 0.
- **Entorn, Recursos, Trànsit**: sense veredicte de color; la targeta mostra quants nodes informen dades.

El botó **Només problemes** deixa només els nodes jutjats dolents o molt dolents. El botó (i) de la barra superior us recorda aquests colors i límits per a la pestanya seleccionada.

Si toqueu un node s'obren els seus detalls. Allà podeu veure les mateixes dades de quatre maneres: **Línia** (amb zones de color), **Indicador**, **Barres** i **Mapa de calor**, i per a la bateria, el SNR i la utilització del canal també una franja **Temps en cada estat**. La icona **Resum** de la barra superior obre un resum general de la xarxa amb gràfics; el podeu compartir o desar com a PDF, pàgina HTML, Markdown, text o CSV.

### Rols del node

Els nodes es poden configurar amb rols diferents que afecten el seu comportament a la xarxa:

| Rol | Descripció |
|------|-------------|
| Client | Node estàndard per a l'usuari final |
| Client base | Tracta el trànsit dels nodes preferits com a prioritat de Repetidor tardà; tota la resta de trànsit com a Client |
| Client silenciat | Rep però no retransmet |
| Client ocult | Com Client silenciat, a més s'amaga de la llista de nodes |
| Repetidor | Prioritza el reenviament de missatges; es manté despert per retransmetre |
| Repetidor tardà | Node d'infraestructura que retransmet una vegada, però només després de tots els altres modes (aporta cobertura complementària) |
| ~~Client repetidor~~ | ⚠️ **Obsolet** (eliminat al firmware 2.3.15) — ja no es pot seleccionar; useu Repetidor o Client |
| ~~Repetidor~~ | ⚠️ **Obsolet** (eliminat al firmware 2.7.11) — ja no es pot seleccionar; useu Repetidor |
| Rastrejador | Optimitzat per informar de la posició a intervals regulars |
| Sensor | Optimitzat per informar de telemetria |
| TAK | Es comunica amb els sistemes TAK (envia i rep CoT) |
| Rastrejador TAK | Només informa de la posició a TAK |
| Perdut i trobat | Envia la seva posició al canal per defecte com a missatge de text a intervals regulars, per ajudar a recuperar un node perdut |

### Triar un rol

La majoria d'usuaris han de deixar el rol per defecte **Client**. Penseu en un altre rol quan:

- **Repetidor** — teniu un node en un lloc fix i elevat amb alimentació fiable (teulada, turó). Els repetidors es mantenen despert de manera contínua per retransmetre missatges d'altres i són essencials per ampliar la cobertura de la xarxa. No useu Repetidor en nodes portàtils amb bateria.
- **Repetidor tardà** — un node d'infraestructura que sempre retransmet els paquets una vegada, però només després que hagin tingut torn tots els altres modes d'encaminament. Aporta cobertura complementària per als grups locals sense competir amb els repetidors principals.
- **Client base** — tracta el trànsit des/cap als vostres nodes preferits amb prioritat de Repetidor tardà (perquè aquells missatges tinguin cobertura de retransmissió extra) mentre gestiona la resta com a Client normal.
- **Client silenciat** — voleu rebre el trànsit de la xarxa però no contribuir a retransmetre. És útil per a nodes només de seguiment o per reduir la congestió en zones denses.
- **Rastrejador** — un node sense vigilància, l'únic objectiu del qual és emetre la seva posició GPS (per exemple un vehicle, una mascota o un actiu). Es posa en repòs entre emissions per estalviar bateria.
- **Sensor** — un node sense vigilància que informa de telemetria ambiental (temperatura, humitat, qualitat de l'aire). Té un perfil d'energia semblant al del Rastrejador.
- **TAK / Rastrejador TAK** — només cal si us comunicau amb sistemes ATAK/WinTAK. Vegeu [Integració amb TAK](tak) per als detalls.

> 💡 **Consell:** la xarxa funciona millor quan la majoria dels nodes són **Client** o **Repetidor**. Massa nodes Client silenciats redueixen la resistència de la xarxa; massa repetidors en una zona densa poden provocar congestió. Una bona regla és un repetidor per cada 5–10 clients a la vostra zona.

### Indicadors de seguretat

Cada node du una icona de seguretat al costat del seu nom a la llista de nodes. Toqueu-la per llegir què significa, i trieu **Mostra tots els significats** en aquell diàleg per a la llegenda completa. La pantalla de detalls mostra el mateix estat amb paraules, com una fila **Seguretat** que obre el mateix diàleg.

| Icona | Significat | Es mostra per a |
|------|-----------|-----------|
| Persona amb escut i marca (verd) | **Contacte verificat** — heu verificat la clau d'aquest node en persona intercanviant codis QR de contacte, així que la seva identitat està confirmada. És la confiança més forta que mostra la llista. El vostre propi node connectat també la porta | Qualsevol versió de firmware |
| Icona de nodes amb escut i marca (verd) | **Node signat** — aquest node signa les seves emissions amb la seva clau d'identitat, així que la seva identitat és coherent al llarg del temps, però no l'heu verificat en persona. Al firmware 2.8 la icona apareix només per la versió, abans que s'hagi escoltat cap emissió signada | Firmware 2.8 o posterior, i qualsevol node l'emissió signada del qual el vostre node ha verificat |
| 🔒 Cadenat tancat (verd) | **Xifratge amb clau pública**: hi ha una clau pública registrada i coincideix, així que els missatges directes a aquest node estan xifrats, tret que el vostre propi node tingui llicència | Firmware anterior a 2.8, o sense versió informada |
| 🔓 Cadenat obert (groc) | **Sense clau pública**: no s'ha rebut cap clau pública per a aquest node, així que no es poden enviar missatges directes tret que el vostre propi node tingui llicència. Useu **Demana la informació d'usuari** a la pàgina de detalls del node per demanar-ne una | Firmware anterior a 2.8, o sense versió informada |
| Clau barrada (vermell) | **Discrepància de clau pública** — ha arribat una clau diferent per a aquest node després que se n'hagués desat una. Investigueu abans de confiar-hi | Qualsevol versió de firmware |

Tots els nodes amb firmware 2.8 o posterior signen les seves emissions, així que en aquest firmware l'estat signat és la base i els cadenats no es mostren.

Els missatges directes fan servir xifratge amb clau pública, així que el vostre node necessita la clau pública de l'altre node abans de poder-ne enviar un. Rebutja l'enviament en lloc de tornar al xifratge de canal. Un node amb llicència (Ràdio amateur) no necessita clau: mai no xifra, així que els seus missatges directes surten sense xifrar, i només un node amb llicència els accepta. Les claus arriben dins de la informació del node, per això un cadenat obert normalment es resol sol quan aquell node s'escolta bé.

Una discrepància mai no substitueix la clau que ja teniu. L'aplicació guarda la primera clau registrada i rebutja la nova, com ho fa el firmware, de manera que una informació de node errònia o hostil no pot trencar en silenci el xifratge dels missatges d'un contacte. La pàgina de detalls del node mostra les dues claus, **Clau pública desada** i **Nova clau pública**; manteniu premuda qualsevol de les dues per copiar-la.

Al firmware 2.8 el número del node es deriva de la clau pública, però és fàcil generar una clau que produeixi un número escollit, així que un número coincideixi no demostra res. Quan les dues claus produeixen el número del node, l'avís ho indica.

Compareu les dues claus amb el propietari abans de confiar en cap de les dues. Només quan el propietari confirmi la clau nova, per exemple després de restablir un node amb un firmware anterior a 2.8, manteniu premut el node mentre esteu connectats al vostre dispositiu, escolliu **Elimina** i deixeu que els dos nodes tornin a intercanviar claus. Eliminar-lo abans fa que el vostre node confiï en la clau que escolti primer, que pot no ser la del propietari.

## Accions ràpides

Des de la llista de nodes, podeu:
- **Tocar** un node per veure la seva pàgina de detalls
- **Mantenir premut** per a accions ràpides:
  - **Missatge**, per obrir un missatge directe
  - **Defineix el nom visible**, per donar al node un [nom local](#noms-visibles)
  - **Afegeix als preferits** o **Treu dels preferits**
  - **Silencia les notificacions** o **Desactiva el silenci**, que només es mostren quan el vostre propi node ha informat del firmware 2.7.18 o posterior
  - **Traça la ruta**, que diu **Traça la ruta d'aquí a** *N* **s** i queda desactivada durant 10 segons després de qualsevol sol·licitud de traça
  - **Obre la brúixola**, per a un node amb posició
  - **Obre la vista de malla**, per a un node amb posició en un telèfon que admet la [vista de malla AR](map-and-waypoints#vista-de-malla-ra)
  - **Ignora** o **Treu dels ignorats**
  - **Elimina**

Mentre un node està ignorat, les accions de preferit, missatge, traça de ruta i eliminació estan desactivades.

Si manteniu premut **el vostre propi node**, obteniu un menú propi, només amb aquestes accions, cadascuna visible només mentre el node està connectat:

- **Actualitza l'estat** obre la pantalla de configuració d'usuari amb el cursor ja al camp Missatge d'estat. Requereix firmware 2.7.20 o posterior amb el mòdul de missatge d'estat inclòs. Vegeu [Configuració — Dispositiu i usuari](settings-radio-user) per al camp mateix.
- **Edita el nom** obre [Configuració - Dispositiu i usuari](settings-radio-user), on canvieu el nom que el vostre node emet a tothom.
- **Comparteix el contacte** obre el [diàleg de contacte](#compartir-un-contacte), amb firmware 2.6.8 o posterior.

## Compartir un contacte

A la pantalla de detalls d'un node, toqueu **Comparteix el contacte** per generar un enllaç i un codi QR d'aquest node. Des del mateix diàleg, **Comparteix l'enllaç** obre el full de compartició d'Android amb el codi QR adjunt com a imatge, perquè la persona a qui l'envieu el pugui escanejar des d'una altra pantalla (a l'ordinador, **Desa el codi QR** en desa el codi com a PNG), **Escriu a l'etiqueta NFC** el desa en una etiqueta NFC que es pugui escriure, i **Copia** el posa al porta-retalls. Mentre aquest diàleg és obert i davant vostre, el telèfon també ofereix el mateix enllaç a qualsevol lector NFC, de manera que algú pot agafar el contacte acostant el seu telèfon al vostre, sense cap etiqueta.

Compartir així el vostre propi contacte el marca com a verificat en persona, de manera que qui l'importi veu la icona **Contacte verificat** i no la de signat. Retransmetre el contacte d'una altra persona només passa el que la vostra aplicació ja tenia registrat sobre ella.

### Imprimir una etiqueta amb el nom

En un telèfon Android amb Bluetooth, **Imprimeix l'etiqueta** en el mateix diàleg imprimeix el contacte com a etiqueta amb el nom en una impressora d'etiquetes Niimbot D110 amb etiquetes troquelades de 12 mm, o en una Niimbot B1 amb etiquetes troquelades de 50 mm d'ample. L'etiqueta porta el codi QR del contacte, el seu nom curt i llarg, i el seu ID de node. En una D110, un nom curt que sigui un únic emoji es col·loca a la dreta com un pin, i el nom llarg passa a ser la línia gran.

La fulla d'impressió mostra l'etiqueta tal com s'imprimirà. Trieu **Longitud de l'etiqueta** per adaptar-la al rotlle: 30 mm o 40 mm en una D110, on una etiqueta de 40 mm afegeix una franja de capçalera, i 30 mm, 50 mm rodona o 80 mm en una B1. Una B1 imprimeix una targeta amb una franja de capçalera a dalt, els noms i l'ID del node a l'esquerra i el codi QR a la dreta; la targeta de 80 mm és la mateixa, més gran. Una etiqueta rodona té la franja a dalt, el nom curt sobre el codi QR, i el nom llarg i l'ID del node a sota. La fulla disposa l'etiqueta per a la D110 fins que es connecta una B1, i a partir d'aquí per a la impressora usada per últim cop. Engegueu la impressora, tanqueu l'aplicació Niimbot si és oberta, i toqueu la impressora quan aparegui a **Impressora**, i després toqueu **Imprimeix**. L'aplicació recorda la longitud i la impressora, i es torna a connectar a aquella impressora la pròxima vegada que estigui encesa i la fulla oberta. La impressora té la seva pròpia connexió Bluetooth, així que el vostre node es manté connectat.

Un nom llarg que faria el codi QR massa dens per escanejar-se s'escurça només dins del codi, no a l'etiqueta. Un nom massa llarg per cabre a l'etiqueta es talla amb punts suspensius (…). Quan la impressora s'atura, la fulla indica el motiu, com una tapa oberta o que no hi ha etiquetes.

Per afegir el contacte d'una altra persona, useu el botó d'importació de la llista de nodes i trieu **Escaneja el codi QR del contacte compartit**, **Escaneja el contacte compartit per NFC**, o **Introdueix l'URL del contacte compartit**. L'aplicació us demana que confirmeu amb **Importar el contacte compartit?**, i us avisa quan el contacte ja el teniu.

## Noms visibles

Podeu donar a qualsevol node un nom visible local que substitueix el seu nom llarg a la llista de nodes, als detalls del node, als missatges, a les notificacions, als mapes i al widget del rastrejador de nodes. Definiu-lo des del menú de mantenir premut del node (**Defineix el nom visible**) o des de la targeta **Nom visible** als detalls del node. Desar un nom buit l'esborra. Els noms tenen un límit de 36 bytes en UTF-8, el mateix límit que l'aplicació d'Apple.

L'avatar sempre mostra el nom curt que emet el node. Mentre hi ha un nom visible definit, els detalls del node mostren el nom llarg que emet el node en una fila **Nom llarg** sota el nom, perquè el nom real continuï sent visible.

Els noms visibles només es desen en aquest dispositiu. Mai no s'envien per la xarxa ni es passen a una altra aplicació, de manera que els codis QR, la compartició de contactes, l'obertura d'una posició en una aplicació de mapes, i les exportacions de missatges, de la base de dades de nodes i GPX fan servir el nom real del node. Les còpies de seguretat de l'aplicació sí que inclouen els noms visibles, igual que les notes. Eliminar un node també elimina el seu nom visible.

El vostre propi node també pot tenir un nom visible, des de la seva targeta **Nom visible**. L'element **Edita el nom** del menú de mantenir premut del vostre propi node fa una altra cosa: canvia el nom que el vostre node emet a tothom.

## Filtrar i ordenar

### Cerca de text

Escriviu al camp **Filtre** per filtrar els nodes pel nom llarg, el nom curt, l'ID del node (en hexadecimal o decimal) o el missatge d'estat. La llista s'actualitza mentre escriviu, i la línia sobre el camp compta els nodes en línia, els mostrats i el total.

### Interruptors de filtre

El botó d'ordenació al final del camp de cerca obre un menú amb les opcions d'ordenació sota **Ordena per** i aquests interruptors sota **Filtra per**.

| Filtre | Descripció |
|--------|-------------|
| **Amaga els nodes fora de línia** | Mostra només els nodes escoltats en les últimes 2 hores |
| **Mostra només els nodes directes** | Mostra només els nodes que el vostre node ha escoltat directament per LoRa, sense repetidor pel mig. Els nodes escoltats per MQTT queden fora |
| **Inclou els desconeguts** | Mostra els nodes que encara no han enviat informació d'usuari. **Activat per defecte**, perquè un node escoltat abans que arribi la seva informació continuï visible; aquests porten una insígnia que els marca com a incomplets, i no es poden enviar missatges directes fins que la seva informació d'usuari porti una clau pública, tret que el vostre propi node tingui llicència; i llavors només un node amb llicència accepta el missatge |
| **Exclou la infraestructura** | Amaga els nodes amb rol d'infraestructura (Repetidor, Repetidor tardà, Client base i els nodes Repetidor antics) i qualsevol node al qual no es pugui enviar un missatge, sigui quin sigui el seu rol |
| **Exclou MQTT** | Amaga els nodes escoltats només a través del pont d'internet MQTT |
| **Amaga els nodes no escoltats** | Amaga els nodes que el vostre propi node no ha escoltat des que van canviar els seus paràmetres LoRa. Desactivat per defecte, i no fa res tret que el vostre node tingui el firmware 2.8.1 o posterior |
| **Només signats** | Mostra només els nodes les emissions signades dels quals el vostre node ha escoltat i verificat de veritat. És més estricte que la icona: un node 2.8 es mostra com a signat per la versió del seu firmware abans que arribi cap emissió signada, i un contacte verificat en persona en un firmware anterior no està signat de cap manera |
| **Només xifrats** | Mostra els nodes que tenen una clau pública coincident registrada, la clau que necessita un missatge directe xifrat. Un node amb discrepància de clau queda exclòs |
| **Mostra només els nodes ignorats** | Substitueix la llista pels nodes que heu ignorat. Mentre això està activat, la resta de nodes s'amaguen, i apareix una pancarta a dalt de la llista per tornar-hi |

### Nodes no escoltats amb la configuració actual

Quan canvien els paràmetres LoRa del vostre node — un preajust, regió o franja de freqüència diferents — els nodes escoltats amb la configuració antiga continuen a la llista però ja no es poden contactar. A partir del firmware 2.8.1, l'aplicació els marca amb una hora d'última escolta taronja i una icona de senyal barrada, i mostra una pancarta a dalt de la llista: **N nodes no escoltats amb la vostra configuració LoRa actual**. El recompte no inclou els vostres preferits, el vostre propi node ni els nodes escoltats només per MQTT.

La pancarta ofereix dues accions:

- **Manté** descarta la pancarta i deixa cada node al seu lloc. L'aplicació recorda l'opció per a cadascun d'aquests nodes, així que la pancarta només torna per als nodes que no heu mantingut. Un node mantingut que el vostre node torna a escoltar s'oblida i es torna a comptar després d'un canvi posterior de configuració.
- **Elimina** us demana confirmació i després esborra tots els nodes que compta la pancarta.

**Elimina** és un esborrat massiu i no hi ha desfer, així que useu **Manté** si espereu tornar a la configuració antiga. Els nodes eliminats tornen a aparèixer si el vostre node els torna a escoltar.

L'interruptor **Amaga els nodes no escoltats** fa el mateix amagatall sense esborrar res.

### Opcions d'ordenació

| Ordenació | Descripció |
|------|-------------|
| **Escoltat per últim cop** | Primer els nodes escoltats més recentment |
| **A-Z** | Ordenats pel nom llarg del node |
| **Distància** | Primer els nodes més propers (requereix compartir la posició) |
| **Salts de distància** | Primer els que tenen menys salts de retransmissió |
| **Canal** | Agrupats per índex de canal |
| **Per MQTT** | Agrupats per MQTT o escoltats pel node |
| **Per preferit** (per defecte) | Primer els nodes preferits, després la resta |

## Nodes per salt

Toqueu la icona de l'histograma de salts a la barra de l'aplicació de la llista de nodes per obrir **Nodes per salt**, un gràfic de barres de quants nodes hi ha a cada distància de salts (0 = directe, 1 = a un repetidor de distància, i així successivament). Filtreu el gràfic per una finestra d'última escolta — **Tot**, **1 hora**, **8 hores** o **24 h** — per comparar l'última hora amb un període més llarg i calibrar quant de ocupada i quant de dispersa és la vostra xarxa local.

## Detall del node

En tocar un node s'obre la vista de detalls amb informació completa. Vegeu [Mètriques del node](node-metrics) per als detalls complets de mètriques i telemetria.

La qualitat del senyal es valora segons el vostre preajust de modem. El mateix SNR pot ser bo en un preajust de llarg abast i dolent en un de més ràpid. Els colors del SNR de la traça de ruta i de la informació de veïns també fan servir aquest preajust. El text del RSSI té els seus propis colors d'intensitat; només afecta la valoració de qualitat quan també hi ha una lectura del nivell de soroll.

La targeta de Detalls porta el nom curt del node, el rol, el missatge d'estat, els IDs, l'hora de l'última escolta, els salts de distància, el temps en funcionament, el SNR i el RSSI, el transport pel qual es va escoltar per última vegada, el seu estat de **Seguretat**, i la seva clau pública:

![Secció de detalls del node](../../assets/screenshots/nodes_detail_section.png)

Els indicadors d'estat en línia mostren les mètriques principals d'un cop d'ull:

| Indicador | Captura de pantalla |
|-----------|------------|
| Qualitat del senyal | ![Senyal](../../assets/screenshots/nodes_signal_info.png) |
| Nivell de bateria | ![Bateria](../../assets/screenshots/nodes_battery_info.png) |
| Nombre de salts | ![Salts](../../assets/screenshots/nodes_hops_info.png) |
| Última escolta | ![Última escolta](../../assets/screenshots/nodes_last_heard.png) |
| Distància | ![Distància](../../assets/screenshots/nodes_distance_info.png) |

### Estat de suport del maquinari

Quan es reconeix el maquinari d'un node, la vista de detalls indica el dispositiu i marca el seu estat de suport, pres del registre de dispositius del projecte original i no de l'aplicació:

| Marca | Significat |
| --- | --- |
| Roseta (verd) | **Compatible** — maquinari que el projecte original admet activament |
| Clau anglesa (blau cel) | **Maquinari de fabricant independent** — construït i provat per un fabricant independent, es mostra com a categoria pròpia tant si el projecte l'ha promocionat com si no |
| Sense verificar (vermell) | **Compatible per la comunitat** — maquinari que el projecte no admet activament, incloses les plaques antigues |

L'etiqueta sempre acompanya la marca, així que l'estat mai no es transmet només amb el color.

### Model 3D del dispositiu

Quan el flasher web de Meshtastic té un model 3D del maquinari del node, la imatge del dispositiu a la pantalla de detalls porta una insígnia 3D. Toqueu-la per obrir el model a pantalla completa, on un arrossegament el gira. A les compilacions de Google Play, **Mira-ho al teu espai** col·loca el model sobre una superfície real a mida real mitjançant ARCore, i a Android 10 i posteriors el botó de l'obturador desa la vista a Imatges/MT_SW. Les compilacions FOSS i d'escriptori mostren el model sense la vista AR.

El model també es pot girar al navegador i a l’iPhone i l’iPad, igualment sense la vista AR.

El botó del plàtan (**Plàtan per a la mida**) col·loca un plàtan a mida real al costat del dispositiu, al visor de models i a la vista AR. El plàtan fa 185 mm (7,3 in) d'alçada, així que mostra com de gran és el dispositiu. Està desactivat cada vegada que obriu el model.

### Enllaços del dispositiu («En vull un»)

Quan es reconeix el maquinari d'un node, la vista de detalls mostra una secció plegable **«En vull un»** amb enllaços a llocs on comprar o saber més sobre aquell dispositiu: la pàgina de producte del fabricant, les variants del producte, i les fitxes dels mercats regionals (com AliExpress, Amazon i els distribuïdors admesos), filtrades pel vostre país. Cada enllaç s'obre pel servei de redirecció `msh.to`. Els dispositius sense enllaços coincidents no mostren la secció.

També hi ha un directori complet i navegable de tots els enllaços a **Configuració → Enllaços del dispositiu**. L'element s'amaga mentre teniu la configuració oberta per a un node remot.

Alguns d'aquests són enllaços d'afiliació. Les dues ubicacions ho diuen a sobre dels enllaços: els enllaços de productes poden ser d'afiliació, i les compres poden donar a Meshtastic una comissió.

### Intèrpret d'ordres remot

**Obre el terminal**, a la targeta **Administració** del node, obre un intèrpret d'ordres en un node Linux que executa `meshtasticd` 2.8.2 o posterior, transmès per la xarxa. El node l'accepta només des d'un node la clau pública del qual és a la llista **Seguretat → Clau d'administrador** del node, la mateixa llista que fa servir l'administració remota. L'intèrpret està desactivat tret que l'operador del node l'activi, amb `DMShell: true` a `Security` al seu `config.yaml`. L'aplicació inicia primer aquesta sessió d'administrador si no n'hi ha cap, i el títol de la targeta indica si és activa. La fila pot aparèixer a qualsevol node `meshtasticd` abans que l'aplicació conegui la seva versió de firmware; un node més antic rebutja l'intèrpret quan s'obre. El terminal ocupa tota la finestra. Si el node no respon mai, la pantalla ho indica després d'un minut; un node amb l'intèrpret desactivat no respon res.

La xarxa transporta unes quantes centenes de bytes per segon, i el terminal està pensat per això:

- Quan el node ha repetit el primer caràcter d'una línia, el que escriviu apareix **subratllat** al cursor fins que el node el torna a repetir. En un indicador que no repeteix, com una contrasenya, no es mostra res del que escriviu; en mode de línia, la caixa d'ordres amaga el text i el manté fora de l'historial.
- El subtítol mostra el temps d'anada i tornada mesurat. Quan el node deixa de respondre, una línia a dalt del terminal diu quant de temps fa que es va escoltar per última vegada.
- Les dues files de tecles addicionals donen **ESC**, **TAB**, fletxes, **INICI**, **FI**, **AVPÀG** i **REPÀG**. **CTRL** i **ALT** són tecles fixes: toqueu una vegada per aplicar-les a la tecla següent, dues per bloquejar-les, una tercera per alliberar-les. **CTRL** i després **c** interrompen una ordre en execució. El Ctrl i l'Alt d'un teclat físic funcionen com de costum.
- El **mode de línia**, al menú **⋮**, us dona una caixa d'ordres: cada ordre s'envia en una sola transmissió, **↑** i **↓** recuperen ordres anteriors sense consultar el node, i les targetes ofereixen ordres habituals per a un amfitrió `meshtasticd`. És la manera més econòmica d'usar l'intèrpret en una xarxa ocupada.
- El menú **⋮** també enganxa des del porta-retalls i canvia la mida del text.

El color, les línies de progrés i `clear` es mostren com en un terminal d'escriptori. Els programes a pantalla completa com `vi` o `top` redibuixen tota la pantalla amb cada tecla, cosa que la xarxa no pot transportar, així que el terminal mostra un avís.

## Quan no apareix cap node

La llista queda buida fins que el vostre node escolti un altre node.

- **Cap dispositiu connectat** — l'aplicació no està connectada a cap node. Vegeu [Connexions](connections).
- **Cercant nodes** — el node està connectat i escoltant, però encara no n'ha arribat cap. Comproveu que la seva regió i el preajust de modem coincideixin amb la xarxa que us envolta, i deixeu activat **Inclou els desconeguts** perquè un node que encara no ha enviat el seu nom també aparegui. Vegeu [Configuració — Dispositiu i usuari](settings-radio-user).
- Falta un node que esperàveu — comproveu els interruptors de filtre. **Mostra només els nodes directes**, **Exclou MQTT** i **Exclou la infraestructura** amaguen cadascun una categoria sencera de nodes.

## Temes relacionats

- [Mètriques del node](node-metrics) — taulers de telemetria detallats per a cada node
- [Missatges i canals](messages-and-channels) — envieu un missatge directe a un node
- [Mapa i punts de ruta](map-and-waypoints) — veieu les posicions dels nodes geogràficament
- [Descobriment de la xarxa local](discovery) — traça de ruta i informació de veïns per explorar la topologia
- [Mesurador de senyal](signal-meter) — entendre què signifiquen les barres del senyal
