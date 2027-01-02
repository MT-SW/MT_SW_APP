---
title: Actualitzacions del firmware
parent: Guia d'usuari
nav_order: 13
last_updated: 2026-12-18
description: Update your node's firmware over Bluetooth, Wi-Fi, or USB — OTA process, version channels, pre-flight checks, and recovery.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Actualitzacions del firmware

Mantingueu el vostre node de la malla al dia amb el darrer firmware, per tenir funcions noves, correccions d'errors i millores de seguretat.

## Comprovació d'actualitzacions

1. Obriu **Configuració** del node connectat i, a **Avançat**, toqueu **Actualització del firmware**. L'entrada apareix només per als nodes que admeten OTA.
2. La pantalla s'obre amb una targeta per al vostre dispositiu: la seva imatge i el nom, el firmware que executa, i com es compara la versió escollida: **Al dia**, **La versió X està disponible**, o **La versió X és més antiga que aquest firmware** quan instal·lar-la faria tornar enrere el dispositiu. **Avançat** a la targeta mostra l'objectiu i l'arquitectura de PlatformIO, per a suport.
3. Sota la targeta, trieu un canal de publicació. Les notes de la versió escollida són sota el botó **Actualitza**. Una versió més nova surt de seguida a dalt i queda triada per defecte, també a MT_SW_FIRMWARE, i les plaques noves d’una publicació apareixen a la llista sense actualitzar l’aplicació.

![La targeta del dispositiu amb una actualització disponible](../../assets/screenshots/firmware_radio_card.png)

L'aplicació també us avisa quan el node connectat és darrere de l'última versió estable. La pestanya **Connecta** mostra una targeta **Hi ha una actualització del firmware disponible** amb les versions instal·lada i estable, i una notificació diu el mateix una vegada per node i versió. El botó diu **Actualitza** quan l'aplicació pot actualitzar el node per la connexió actual, i obre la pantalla d'Actualització del firmware amb la versió estable seleccionada. Diu **Obre el Flasher de MT_SW** quan l'aplicació no pot fer-ho.

## Mètodes d'actualització

La pantalla d'Actualització del firmware tria el mètode segons com està connectat el node. El botó **Actualitza** porta la icona del mètode: Bluetooth, Wi-Fi o USB.

| Connexió | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Xarxa | — | Wi-Fi OTA | — |
| USB | Transferència de fitxers USB | — | Transferència de fitxers USB |

Quan la taula no té mètode, la pantalla diu que les actualitzacions del firmware no són compatibles amb aquesta connexió. Connecteu-vos d'una altra manera, o useu el [Flasher web](https://flasher.meshtastic.org).

### OTA (per aire) amb Bluetooth

El mètode d'actualització més habitual per als usuaris d'Android:

> ⚠️ **Avís:** Interrompre una actualització del firmware pot deixar el node sense poder arrencar. Mantingueu el telèfon o l'ordinador a prop i els dos dispositius alimentats fins que acabi l'actualització.

1. Assegureu-vos que el node estigui connectat per Bluetooth.
2. Aneu a la pantalla d'Actualització del firmware.
3. Trieu **Estable**, **Alfa**, **Nocturna** o **Fitxer local**, després seleccioneu la versió del firmware que voleu.
4. Comproveu la llista **Abans d'actualitzar, assegureu-vos que:** que hi ha sobre el botó: el dispositiu està carregat o endollat, el telèfon o l'ordinador es queda a prop, i l'aplicació continua oberta fins que acabi. Per Wi-Fi la segona línia diu «el telèfon o l'ordinador i el dispositiu es queden a la mateixa xarxa», i per USB «el cable es queda endollat».
5. Toqueu **Actualitza**. L'actualització comença de seguida. Amb **Esborra el dispositiu durant l'actualització** activat, **Esborrar i actualitzar?** pregunta abans. Per a **Fitxer local** el botó diu **Selecciona el fitxer local** i obre el selector de fitxers.
6. Espereu que acabi l'actualització. La pantalla indica el pas en què és: **Preparant el dispositiu**, **Enviant el firmware**, i després **Reiniciant el dispositiu**. Mentre l'aplicació parla amb el dispositiu, **Detalls** mostra què fa en aquell moment.

![La llista de comprovació sobre el botó Actualitza](../../assets/screenshots/firmware_checklist.png)

![Enviament del firmware, amb el progrés de la transferència](../../assets/screenshots/firmware_sending.png)

Mentre l'actualització es descarrega, es processa, es puja o es verifica, la pantalla es manté encesa. Durant una actualització, incloent-hi la revisió del carregador d'arrencada, el botó o el gest de tornar del sistema i la fletxa de la barra superior demanen **Aturar l'actualització?** amb **Atura** i **Continua**. Un node que està a mig actualitzar es queda en mode d'actualització fins que l'acabeu o la recupereu. També podeu tocar **Juga a Chirpy Hop** per jugar a un petit joc de corredor: toqueu per saltar, lliscau cap avall per ajupir-vos. El progrés de l'actualització es veu damunt del joc, i tornar us porta a la pantalla d'actualització. Quan l'actualització acaba o falla, el joc s'atura i ofereix **Torna a l'actualització**. La vostra millor puntuació es guarda en aquest dispositiu.

![El firmware buscant actualitzacions](../../assets/screenshots/firmware_checking.png)

Algunes plaques surten de fàbrica amb un carregador d'arrencada que no pot rebre una actualització per Bluetooth. Per a aquestes, la pantalla mostra una targeta d'avís abans de començar, amb una pista per a la placa quan n'hi ha una. **No tornis a mostrar-ho per a aquest dispositiu** ho amaga per a aquest node. Quan un carregador d'arrencada nRF de fàbrica limita la velocitat de la pujada, la pantalla ho diu durant la pujada, i també a la pantalla d'èxit, amb un enllaç al Carregador d'arrencada nRF52 de Meshtastic, que fa les actualitzacions per Bluetooth molt més ràpides.

#### Esborra el dispositiu durant l'actualització

Quan l'aplicació ho ofereix, apareix un interruptor **Esborra el dispositiu durant l'actualització** sobre el botó d'actualització. És una opció per a cada actualització i mai no es recorda.

| Mètode | Què fa l'esborrat |
|---|---|
| OTA per BLE / Wi-Fi | Restableix el dispositiu de fàbrica quan l'actualització es verifica. S'eliminen tots els ajustos i la vinculació Bluetooth. |
| USB | Buida completament la memòria flash del dispositiu, i després instal·la el firmware escollit des de zero. |

No s'ofereix per a un fitxer de firmware local ni durant una actualització de recuperació; l'esborrat per USB executa la seqüència de manteniment de més avall (Android i ordinador). Per USB només s'ofereix per als nodes nRF52 i RP2040, i quan l'aplicació no pot esborrar-ne un amb seguretat, l'interruptor apareix desactivat amb el motiu. Després cal tornar a configurar el dispositiu, i a vincular-lo.

### Maquinari desconegut: triar el tipus

Quan l'aplicació no pot saber què és el maquinari (una placa casolana / PRIVATE_HW, o un port o dispositiu triat sense connexió), la pantalla d'actualització mostra els botons **ESP32**, **nRF52** i **RP2040**. L'elecció decideix quin instal·lador s'usa; després trieu el vostre propi fitxer. Un tipus que no es pot gravar per la connexió actual apareix en gris. Totes les versions (amb cable on el sistema ho admet). Sense connexió, els botons només apareixen després de triar **No és a la llista (DIY o altre)** al final de la llista de models. La pregunta i aquesta entrada només apareixen amb el fitxer local, perquè per a una placa així no hi ha res a descarregar.

### ESP32 per Bluetooth sense connexió amb l'aplicació

Un ESP32 que funciona i que no està connectat a l'aplicació es pot triar a la llista de dispositius Bluetooth (pestanya «Altre dispositiu»), indicar-ne el model, i gravar-lo amb un fitxer. L'aplicació llavors envia al dispositiu l'ordre de mode OTA directament i escriu el fitxer per Bluetooth.

Només funciona si el dispositiu ja té una partició OTA (això depèn de com es va instal·lar; l'aplicació no la pot canviar). Sense ella el dispositiu rebutja la petició i no es canvia res. Tampoc no funciona en un dispositiu amb el mode gestionat activat. Si no hi ha partició OTA, connecteu el dispositiu amb un cable i feu una instal·lació completa a l'aplicació (fitxer de fàbrica / complet, també el vostre fitxer complet des de la nostra distribució). Una instal·lació completa esborra els ajustos, els canals i les claus, així que primer deseu una còpia de seguretat de les vostres dades. Després d'això, la partició OTA hi és.

### OTA per Wi-Fi (ESP32 connectat per xarxa)

Quan un node ESP32 està connectat per la xarxa i no per Bluetooth, l'aplicació ofereix **Wi-Fi OTA**, que envia la mateixa actualització per TCP:

1. Connecteu-vos al node per la xarxa (vegeu [Connexions](connections)).
2. Obriu la pantalla d'Actualització del firmware i trieu una versió.
3. Toqueu **Actualitza**. Mantingueu el node i el telèfon o l'ordinador a la mateixa xarxa durant tota la transferència.

El Wi-Fi OTA instal·la la imatge d'aplicació de l'ESP32, un fitxer `.bin`, en lloc del `.uf2` que fa servir una actualització per USB. L'aplicació tria per vosaltres el fitxer correcte de la publicació.

#### Primera vegada en un ESP32 amb firmware MT_SW: el fitxer complet (`-full.bin`)

L'actualització per aire (OTA) des d'aquesta aplicació funciona en un ESP32 només després que hàgiu gravat una vegada un fitxer complet especial (`-full.bin`).

- Graveu aquest fitxer des d'una pàgina web: el flasher web original o un altre. Gravar-lo des d'aquesta aplicació no funcionarà.
- **Avís:** el fitxer esborra tots els ajustos del dispositiu. Primer feu una còpia de seguretat dels ajustos, després graveu el fitxer, i després restaureu els ajustos.
- Després d'això, cada actualització següent per Wi-Fi funciona des d'aquesta aplicació.
- Si ja heu gravat el firmware original amb el flasher web i heu fet servir l'opció d'esborrat, ja ho teniu cobert i podeu actualitzar de seguida.
- Si necessiteu un `-full.bin` per al vostre dispositiu, demaneu-ho a l'equip de MT_SW i digueu-los quin maquinari teniu.

La mateixa informació es mostra a la pantalla d'Actualització del firmware quan trieu **Fitxer local** per a un ESP32.

### ESP32 per USB (Android i ordinador)

**Elecció i eines:** «Actualització de programari» o «Instal·lació completa»; els ajustos avançats són darrere de la roda dentada.

**Eines de l'ESP32 (Android i ordinador).** Còpia de seguretat automàtica dels ajustos abans de gravar (es pot desactivar), comprovació que el fitxer encaixa a la partició, còpia de seguretat completa de la memòria en un fitxer, informació del xip i un monitor sèrie. No s'ha provat en cap dispositiu. Les còpies de seguretat contenen les claus del dispositiu, no les compartiu.

**Més opcions USB de l'ESP32.** Darrere de la roda dentada de l'ESP32: pujada comprimida (activada per defecte), velocitat fins a 921600, adreces preparades per a fitxers addicionals i esborrat de memòria amb confirmació. La mida de la memòria flash es llegeix del xip. No s'ha provat en cap dispositiu.

**Instal·lació neta des d'una publicació per USB.** Amb la instal·lació completa activada, l'aplicació descarrega el .factory.bin del dispositiu per si mateixa. No s'ha provat en cap dispositiu.

Connecteu el dispositiu amb un cable i connecteu-vos-hi per USB. Un fitxer d'aplicació simple només escriu l'aplicació. Els fitxers de fàbrica i complets necessiten «Instal·lació completa». El mode avançat permet una adreça, més fitxers, esborrar la memòria flash (només instal·lació completa) i escriure més de pressa. L'iPhone/iPad no ho permet.

### Actualització USB a l'aplicació

Quan el vostre node nRF52 o RP2040 està connectat per **USB/sèrie** (en lloc de Bluetooth), la pantalla d'Actualització del firmware ofereix **Transferència de fitxers USB**. L'aplicació reinicia el dispositiu en mode d'actualització, i després mostra **Actualització per USB** com a passos numerats: el primer, posar el dispositiu en mode d'actualització, ja està fet, i **Tria la unitat** demana la unitat del dispositiu, i després l'aplicació hi escriu el fitxer `.uf2`. A l'ordinador aquest pas diu **Desa el firmware** i en desa el fitxer amb un selector de fitxers. Aquesta opció només apareix en una connexió USB/sèrie. No està disponible per Bluetooth, i els nodes ESP32 no tenen via d'actualització USB a l'aplicació.

![Actualització per USB com a passos numerats, tal com els mostra l'ordinador](../../assets/screenshots/firmware_usb_steps.png)

L'aplicació web fa la mateixa actualització pel Web Serial: reinicia el node en mode DFU i desa el `.uf2` amb el diàleg de desament del navegador; allà trieu la unitat DFU del node. Quan el navegador no té diàleg de desament, el fitxer arriba com a descàrrega, i l'actualització només acaba quan el copieu a aquella unitat. És l'única actualització que ofereix l'aplicació web; les actualitzacions per Bluetooth i els nodes ESP32 necessiten l'aplicació d'Android o d'ordinador, o el [Flasher web](https://flasher.meshtastic.org). La llista de publicacions només es descarrega des dels llocs que el servidor del firmware permet, així que una còpia pròpia de l'aplicació web s'actualitza des d'un fitxer local.

Un carregador d'arrencada nRF de proveïdor subministrat com a `.zip` (p. ex. RAK WisBlock RAK4631) no es pot copiar a la unitat. Useu l'actualització del carregador d'arrencada de l'aplicació, o graveu el `.zip` amb una eina de DFU sèrie com `adafruit-nrfutil`. Un carregador d'arrencada subministrat com a `update-....uf2` **sí** es pot instal·lar copiant-lo a la unitat; així funciona l'actualització pròpia del carregador d'arrencada de l'aplicació. L'aplicació mostra una pista quan s'aplica la via només sèrie.

### Esborrat de fàbrica i actualització del carregador d'arrencada

Amb una connexió **USB/sèrie**, els dispositius nRF52 i RP2040 es poden buidar com a part d'una actualització; és l'opció **Esborra el dispositiu durant l'actualització** que es descriu més amunt en aquesta pàgina. Els dispositius nRF52 ofereixen a més **Actualitza el carregador d'arrencada** quan hi ha un carregador actualitzat publicat per a la placa; els dispositius RP2040 no fan servir cap carregador d'Adafruit, així que mai no el veuen. L'actualització instal·la el [Carregador d'arrencada nRF52 de Meshtastic](https://github.com/meshtastic/nRF52_Bootloader) amb la publicació que indica la targeta.

Totes dues funcionen a Android i a l'ordinador (a l'ordinador trieu la carpeta de la unitat del dispositiu). L'iPhone/iPad no les té: useu el [Flasher web](https://flasher.meshtastic.org) en un ordinador.

Trieu una versió del firmware abans de qualsevol de les dues: l'aplicació les amaga fins que se'n tria una, perquè el firmware es torna a instal·lar després que el dispositiu s'esborri o que el nou carregador s'escrigui.

Tant un esborrat per USB com una actualització del carregador escriuen dos fitxers seguits, així que se us demana triar la unitat d'actualització del dispositiu dues vegades: una per a la imatge d'esborrat o del carregador, i després una altra per al firmware. Cada passada mostra els seus passos numerats. Un esborrat comença tan bon punt toqueu **Tria la unitat** i escolliu la unitat; una actualització del carregador primer mostra les versions instal·lada i més recent, i no s'escriu res fins que toqueu **Instal·la el carregador d'arrencada**. **Omet** torna a instal·lar el firmware sense ell.

L'aplicació llegeix `INFO_UF2.TXT` de la unitat que trieu per confirmar que és realment la unitat d'actualització del dispositiu i per identificar la placa abans d'escriure res.

Per a una actualització del carregador, l'aplicació també llegeix del `INFO_UF2.TXT` la versió del carregador instal·lat i la mostra al costat de la publicació més recent abans d'escriure res. Quan el firmware que corre no informa del seu carregador, la versió instal·lada només apareix quan el dispositiu s'ha reiniciat en mode d'actualització. Si les dues coincideixen, el carregador es deixa tal com és: toqueu **Següent** per tornar a instal·lar el firmware. En cas contrari, trieu **Instal·la el carregador d'arrencada** per escriure'l, o **Omet** per tornar a instal·lar el firmware sense canviar-lo.

![El carregador d'arrencada instal·lat i el més recent abans que s'escrigui res](../../assets/screenshots/firmware_bootloader_review.png)

En un nRF52 l'aplicació ha de saber ja quina pila Bluetooth fa servir el dispositiu abans de començar, perquè no pot llegir el carregador fins que el dispositiu s'ha reiniciat. Si no pot confirmar la pila, es nega a esborrar i us remet al [Flasher web](https://flasher.meshtastic.org). Al Flasher web, triar una pila Bluetooth equivocada pot deixar el node recuperable només amb un programador de maquinari.

Quan la unitat es pot llegir, la manera d'esborrar un dispositiu nRF52 depèn del seu carregador d'arrencada:

- **Els carregadors nous s'esborren sols.** Un carregador que anuncia compatibilitat amb l'esborrat de fàbrica a `INFO_UF2.TXT` (OTAFIX 2.4 i posteriors) accepta un sol fitxer d'esborrat, independent de la placa. El carregador esborra els vostres ajustos, canals, claus i la llista de nodes desats per si mateix, deixa el firmware instal·lat al seu lloc, i torna com a unitat d'actualització un o dos segons després per al fitxer del firmware. En aquest camí no hi ha cap elecció de pila Bluetooth que es pugui equivocar.
- **Els carregadors antics necessiten un esborrat específic de la pila Bluetooth.** En aquests, l'aplicació escriu un petit programa d'esborrat adaptat a la pila Bluetooth del vostre dispositiu, i després l'inicia pel port sèrie. Si la unitat informa d'una pila diferent de la esperada, l'aplicació es nega en lloc d'endevinar.

L'aplicació tria el camí segons el que informa la unitat; vosaltres no el trieu.

Igual que per Bluetooth, **Actualitza el carregador d'arrencada** pregunta quin carregador s'ha d'instal·lar (vegeu més avall) i què s'ha de tornar a posar: **el vostre propi fitxer .uf2** o la publicació oficial, que només s'escriu quan la trieu, després d'un avís.

### Versió del carregador d'arrencada i actualització per Bluetooth

Un node nRF52 amb un firmware que informa de la versió del seu carregador la mostra mentre funciona. La targeta del dispositiu a la pantalla del firmware mostra llavors una fila **Carregador d'arrencada** amb la publicació més recent al costat, en qualsevol connexió. Tots els carregadors anteriors a la 2.6.0 informen el mateix valor, així que aquests es mostren com **Carregador d'arrencada: anterior a la 2.6.0**. Un node que no informa de cap versió no mostra cap fila.

La pantalla ofereix **Actualitza el carregador d'arrencada** per Bluetooth quan es compleixen totes aquestes condicions:

- el node està connectat per Bluetooth

Després de tocar el botó, trieu **quin carregador** instal·lar:

- **Última versió** (per defecte). Si el dispositiu ja la té, no s'escriu res.
- **Una altra versió**, també les més antigues, de la llista de publicacions que es llegeix d'internet; la descàrrega es verifica amb la seva suma de control.
- **Fitxer de carregador propi**: `.zip` per Bluetooth, `.uf2` per USB.

L'últim paquet de carregador descarregat es queda a l'aplicació: el mateix es pot tornar a instal·lar sense internet, i la llista de versions de l'última descàrrega continua disponible. El firmware original encara es descarrega d'internet.

A la pantalla d'actualització, **Carregadors desats** guarda paquets per a fins a 5 models (una versió per model) per als llocs sense internet. Un paquet desat s'usa automàticament. Quan surt una versió més nova, **Actualitza** la descarrega per als models desats, **Substitueix** canvia un model per un altre, i **Elimina** allibera un lloc. Porteu el vostre propi fitxer de firmware.

En desar, trieu el **model i la versió**. Quan surt una de més nova, la pantalla d'actualització pregunta si la descarrega per a tots els models desats, per a un, o ara no. **Carregador manual** (una placa nRF52 casolana o una sense model conegut) us permet triar un model i una versió, descarregar-la una vegada o desar-la, i instal·lar-la amb el vostre propi fitxer de firmware. El nom del model llavors no es comprova: una elecció equivocada pot deixar el dispositiu inservible.

**nRF per cable** (Android i ordinador): amb un dispositiu nRF52, connectat o triat de la llista, la pantalla d'actualització ofereix **Actualitza el carregador** i **Esborra** (només esborrar, o esborrar i instal·lar el firmware). L'aplicació reinicia el dispositiu en mode d'actualització per si mateixa (connectat, o triat de la llista de ports); si no apareix cap unitat, premeu RESET dues vegades. Després trieu la unitat. Per Bluetooth també es pot instal·lar un carregador en un dispositiu triat sense connexió (**Actualitza el carregador**).

**Esborrat nRF52 per Bluetooth (totes les versions).** El botó **Esborra** també funciona per Bluetooth, també a l'iPhone/iPad i sense internet: l'aplicació envia el seu propi petit programa, que buida ajustos, canals, claus, la llista de nodes i les vinculacions d'un nRF52840, i després instal·la el firmware o deixa el dispositiu en mode d'actualització. El carregador no es toca; la memòria externa no s'esborra. Abans de qualsevol esborrat (també per cable) l'aplicació pregunta una segona vegada i cal marcar una casella. No s'ha provat en cap dispositiu.

Actualització: un dispositiu que es reinicia durant l'escriptura a la unitat ja no es mostra com a error; una pista diu que cal desconnectar l'USB durant una actualització del carregador. Qualitat de l'aire: índexs de VOC i NOx.

Fins a 5 publicacions oficials de firmware es poden desar per a l'ús en camp sota la roda dentada de la pantalla d'actualització; per cable l'aplicació ofereix instal·lar el firmware després del carregador.

Els fitxers d'esborrat es desen amb els carregadors sota la roda dentada.

La pantalla té un sol botó **Actualitza el carregador**; triar model i versió a mà s'obre des de la seva finestra (de seguida per Bluetooth). **Esborra** apareix en gris quan no es pot fer servir.

Per Bluetooth, el botó **Actualitza el carregador** reinicia el dispositiu en mode d'actualització per si mateix (totes les versions).

Els carregadors desats s'obren des de la **roda dentada** de la barra superior de la pantalla d'actualització, amb qualsevol dispositiu (també l'ESP32) o sense cap.

**Avís:** un carregador equivocat, malmès o més antic pot inutilitzar el dispositiu per sempre. Una altra versió o un fitxer propi necessiten «Entenc el risc». L'aplicació no pot comprovar que el vostre fitxer propi encaixi amb la placa.

L'aplicació també pregunta què instal·lar després del carregador: **el vostre propi fitxer .zip OTA** o la publicació original. L'original només s'instal·la quan la trieu, després d'un avís que un altre firmware (p. ex. MT_SW_FIRMWARE) perdria algunes funcions. Quan el dispositiu executa un firmware més nou que els oficials, només s'ofereix el vostre propi fitxer.

Desconnecteu el cable USB abans de començar. Amb un cable endollat, el nou carregador apareix com a unitat d'actualització, no per Bluetooth, i l'aplicació no pot enviar el firmware.

L'aplicació envia el nou carregador per Bluetooth, i després instal·la el vostre fitxer o la publicació original, perquè en escriure el carregador s'esborra. Tota l'actualització dura uns 10 minuts. Després d'això, la fila **Carregador d'arrencada** mostra la publicació més recent.

Abans d'escriure, l'aplicació verifica la descàrrega i llegeix el nom de la placa del carregador. Si el paquet no passa la verificació, no s'escriu res. Per Bluetooth l'actualització només funciona amb un carregador que faci servir el DFU Legacy. En qualsevol altre cas l'actualització s'atura sense escriure res, i l'aplicació intenta tornar el node al seu firmware. Si es queda en mode d'actualització, vegeu [Actualització bloquejada](#actualització-bloquejada). Si el carregador indica una placa diferent o cap, no s'escriu res i el node es reinicia amb el seu firmware.

Un node que no torna per Bluetooth després d'escriure el carregador es pot acabar de qualsevol de les dues maneres: instal·lar el firmware des de la seva unitat d'actualització per USB, o desconnectar-lo, reiniciar-lo, i usar **Reprèn l'actualització del firmware** a la pestanya **Connecta**.

### Què fa el carregador d'arrencada nRF52

La versió 2.6.0 i posteriors del Carregador d'arrencada nRF52 de Meshtastic fa el següent mentre la unitat d'actualització és activa.

- **Còpia de seguretat.** `CURRENT.UF2` a la unitat és una còpia del firmware instal·lat. Copieu-lo fora per fer una còpia de seguretat, o de tornada a la unitat per tornar a instal·lar.
- **Pantalla.** En un node amb pantalla, el títol diu BOOTLOADER, ERASE, WRONG FILE o NO FIRMWARE, i una barra de progrés mostra la còpia.
- **Informe d'errors.** Després d'una falla, el carregador la registra una vegada, i l'aplicació mostra **El carregador ha informat d'una falla:** amb els valors `id`, `pc` i `info` la primera vegada que llegeix la unitat durant una actualització per USB.
- **Fitxer equivocat.** Un fitxer de firmware que la placa no pot acceptar es rebutja com a WRONG FILE.
- **Còpia interrompuda.** Si el cable es treu a mig copiar, el node no té firmware. Torneu-lo a endollar i copieu el firmware una vegada més.
- **Inactivitat.** Després de 6 minuts sense activitat d'actualització, un node amb firmware l'arrenca. Un node sense firmware continua esperant.
- **Plaques amb un sol botó.** El T1000-E i el MeshTracker X1 no tenen botó de reinici. Manteniu el botó premut uns 3 segons mentre el node s'encén per entrar en mode d'actualització. Expulseu la unitat des de l'ordinador per sortir sense copiar cap fitxer. L'actualització USB de l'aplicació no necessita cap botó.

### Altres opcions de gravació

Per a la recuperació o quan no hi ha ni OTA ni USB a l'aplicació:
- Useu el [Flasher web de Meshtastic](https://flasher.meshtastic.org)
- O l'[eina CLI de Meshtastic](https://meshtastic.org/docs/getting-started/flashing-firmware) a l'ordinador

## Canals de versions

| Canal | Descripció |
|---------|-------------|
| Estable | Recomanat per a la majoria d'usuaris; versions provades |
| Alfa | Versions de prova; poden tenir errors |
| Fitxer local | Grava un fitxer de firmware que seleccioneu vosaltres, en lloc d'una publicació descarregada. El botó diu **Selecciona el fitxer local**, i l'aplicació us demana confirmar el nom del fitxer abans de gravar |

## Llista de comprovació abans d'actualitzar

Abans d'actualitzar:
- [ ] Bateria per sobre del 50 %, recomanat. L'aplicació mateixa només es nega a començar una actualització quan el node informa del 10 % o menys
- [ ] Una connexió estable pel mètode amb què actualitzeu: Bluetooth, Wi-Fi o USB
- [ ] Anoteu els vostres ajustos actuals (es poden restablir en els canvis de versió principal)
- [ ] Comproveu les notes de la versió per veure els canvis que trenquen la compatibilitat
- [ ] Actualitzeu la mateixa aplicació MT_SW, abans o junt amb les actualitzacions del firmware, per garantir la compatibilitat

## Després de l'actualització

Després que el firmware s'hagi escrit, l'aplicació verifica l'actualització i espera que el dispositiu torni a estar en línia:

![Reiniciant el dispositiu mentre l'aplicació espera que es torni a connectar](../../assets/screenshots/firmware_verifying.png)

Quan l'actualització reeixeix:
- El node es reinicia automàticament
- La connexió Bluetooth es restableix
- Comproveu que els vostres ajustos són intactes
- Confirmeu la nova versió a la targeta del dispositiu, a la part superior de la pantalla d'Actualització del firmware; també es mostra a la pàgina de detalls del node i a la pantalla de Connexions

![Actualització del firmware reeixida](../../assets/screenshots/firmware_success.png)

## Resolució de problemes

### Actualització bloquejada

Si l'actualització sembla congelada:
- Doneu-li un minut. Després d'escriure la imatge, l'aplicació espera fins a **60 segons** que el node torni i informi de la seva versió nova, així que una pausa al pas de verificació és normal.
- Si encara està bloquejada després d'això, apagueu i encengueu el node.
- Torneu a intentar l'actualització.

El missatge **Temps d'espera de la verificació esgotat. El dispositiu no s'ha tornat a connectar a temps.** vol dir que la imatge s'ha escrit però el node no ha tornat dins d'aquesta finestra. **Torna-ho a provar** torna a esperar el node sense escriure res, i **Fet** surt de la pantalla. Si el node encara no torna, apagueu-lo i encengueu-lo, després torneu a obrir la pantalla d'Actualització del firmware i comproveu la versió a la targeta del dispositiu abans de tornar a executar l'actualització.

### L'actualització no ha acabat

Quan una actualització s'atura, la pantalla diu **L'actualització no ha acabat** amb el que cal fer després. Quan l'única explicació és un error tècnic, diu que l'actualització s'ha aturat abans d'acabar, i **Detalls** mostra aquell error. **Torna-ho a provar** comprova de nou el node; quan una actualització per Bluetooth l'ha deixat esperant en mode d'actualització, la pantalla ofereix l'actualització de recuperació.

![Error d'actualització del firmware](../../assets/screenshots/firmware_error.png)

### El vostre dispositiu no ha entrat en mode d'actualització

Un dispositiu nRF52 amb un carregador anterior a la 2.6.0 sovint es reinicia directament al seu firmware quan una actualització per Bluetooth li demana esperar en mode d'actualització. La pantalla ho diu quan es compleixen totes aquestes condicions: el dispositiu ha acceptat la petició de reinici de l'actualització per Bluetooth, cap cerca no l'ha trobat després en mode d'actualització, el seu carregador és anterior a la 2.6.0 o no informat, i l'aplicació té un carregador més nou per a aquella placa. Actualitzeu el carregador per USB, i després torneu a provar l'actualització per Bluetooth: a Android, connecteu el dispositiu a l'aplicació amb un cable i toqueu **Actualitza el carregador** a **Actualitzacions del firmware**; des d'un ordinador, seguiu [Actualitza el carregador nRF52](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), que obre la guia **Més informació**. Si el carregador ja és al dia, oblideu el dispositiu a la configuració Bluetooth del telèfon, torneu a vincular-lo i torneu a provar: una vinculació antiga també el pot impedir d'entrar en mode d'actualització.

### El dispositiu no s'arrenca després de l'actualització

Una actualització per Bluetooth que s'atura a mig camí pot deixar el node esperant en mode de carregador. Mentre l'aplicació està desconnectada, la pestanya **Connecta** mostra llavors una targeta **Acaba l'actualització** amb el nom del node. Toqueu **Reprèn l'actualització del firmware** i mantingueu el node a prop perquè l'aplicació el pugui tornar a gravar, o descarteu la targeta si l'actualització no es pot acabar des del telèfon.

Si l'aplicació us ha dit que l'actualització per Bluetooth no s'ha pogut acabar, seguiu la instrucció que us ha donat: connecteu el node per USB i deseu el firmware a la seva unitat d'actualització. Una eina DFU sèrie com `adafruit-nrfutil` també funciona des d'un ordinador. Un carregador nRF de fàbrica no pot completar de manera fiable una actualització per aire interrompuda.

Al Carregador d'arrencada nRF52 de Meshtastic 2.6.0 i posteriors, una actualització per Bluetooth interrompuda pot tornar a començar, i el lloc on espera el node depèn de la seva alimentació:

- Amb bateria, espera l'actualització per Bluetooth, així que **Reprèn l'actualització del firmware** hi pot arribar.
- Endollat a un ordinador, mostra NO FIRMWARE i apareix com a unitat d'actualització, no per Bluetooth. Copieu el fitxer `.uf2` del firmware de la vostra placa a la unitat, o useu el [Flasher web](https://flasher.meshtastic.org). Desendolleu-lo per reprendre per Bluetooth. L'actualització USB de l'aplicació no pot començar aquí.

Si no, quan el node no arrenca:
1. Proveu de connectar-lo per USB a un ordinador
2. Useu el flasher web en mode de recuperació/DFU
3. Graveu una versió del firmware que se sàpiga que funciona
4. Mireu el Discord del projecte original per als passos de recuperació de cada dispositiu

### Avisos de compatibilitat

En connectar-se, l'aplicació compara el firmware del node amb dos llindars i reacciona de manera diferent a cadascun:

| Versió del firmware | Què veieu | Què passa |
|---|---|---|
| Per sota de **2.3.15** | **Cal actualitzar el firmware.** | L'aplicació es desconnecta del node. No treballa amb un firmware tan antic. |
| De **2.3.15** fins a, sense incloure, **2.5.14** | **Cal actualitzar el firmware** | El node es queda connectat, però el diàleg bloqueja la resta de l'aplicació fins que el firmware s'actualitza. Diu les versions instal·lada, mínima i estable més recent. **Actualitza el firmware** obre la pantalla d'Actualització del firmware; **Desconnecta** desconnecta el node. |
| **2.5.14** o més nova | Res | — |

Una cadena de versió que l'aplicació no pot llegir s'ignora en lloc de tractar-la com a massa antiga, així que una lectura passatgera mai no desconnecta un node que funciona.

## Temes relacionats

- [Connexions](connections) — tornar a connectar després d'una actualització del firmware
- [Guia de gravació del firmware](https://meshtastic.org/docs/getting-started/flashing-firmware) — pas a pas complet de la gravació del firmware a meshtastic.org
- [Dispositius compatibles](https://meshtastic.org/docs/hardware/devices) — comproveu la compatibilitat del firmware per dispositiu
- [Preguntes freqüents](https://meshtastic.org/docs/faq/) — preguntes freqüents a meshtastic.org
