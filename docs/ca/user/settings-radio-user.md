---
title: Configuració — Dispositiu i usuari
parent: Guia d'usuari
nav_order: 7
last_updated: 2026-12-18
description: Configureu el maquinari del node, els preajustos LoRa, el perfil d'usuari, la compartició de posició, la gestió d'energia i la seguretat.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Configuració — Dispositiu i usuari

Configureu la identitat d'usuari del vostre node, la regió i els paràmetres LoRa, el comportament de posició i energia, la connectivitat de xarxa i Bluetooth, i els paràmetres de seguretat.

## Com funcionen aquestes pantalles

Tot això és a la pantalla **Configuració**. **Usuari**, **LoRa**, **Canals** i **Seguretat** apareixen directament allà, sota **Configuració**. **Dispositiu**, **Posició**, **Energia**, **Xarxa**, **Pantalla** i **Bluetooth** són un nivell més avall, sota **Configuració → Configuració del dispositiu**. **Xarxa** només apareix als nodes amb Wi-Fi o Ethernet, i **Bluetooth** només als nodes amb Bluetooth.

El camp **Cerca a la configuració** a dalt de la pantalla **Configuració** troba un paràmetre pel seu nom, la seva descripció o un terme relacionat, com *ttl* per a **Límit de salts**. En triar un resultat s'obre la pantalla que conté el paràmetre, es desplaça fins a ell i el ressalta una estona. Mentre administreu un node remot, els resultats deixen fora els paràmetres de la pròpia aplicació d'aquest telèfon.

Sense cap node connectat, les pantalles s'obren igualment i mostren els paràmetres llegits per última vegada del vostre propi node, sota la línia *Connecteu-vos a un dispositiu per canviar aquests paràmetres.* Els controls queden desactivats fins que es connecta un node.

Els paràmetres fan servir controls de preferències estàndard — llistes desplegables, interruptors i controls lliscants:

| Control | Captura de pantalla |
|---------|------------|
| Llista desplegable | ![Un paràmetre de llista desplegable, desplegat per mostrar la llista d'opcions](../../assets/screenshots/settings_dropdown.png) |
| Interruptor | ![Un paràmetre d'interruptor en la posició d'activat](../../assets/screenshots/settings_switch.png) |
| Control lliscant | ![Un paràmetre de control lliscant amb el seu valor numèric actual](../../assets/screenshots/settings_slider.png) |

## Configuració d'usuari

### Perfil d'usuari

A **Configuració → Usuari**. La pantalla també mostra el **ID del node** i el **Model de maquinari**, només de lectura.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Radioaficionat amb llicència (Ham) | Activeu-ho si teniu una llicència de radioaficionat. Activar-ho passa primer per un diàleg de confirmació, perquè el mode amb llicència elimina les claus de xifratge del canal i envia tot el trànsit com a text pla. Als firmware que signen els paquets, el resum afegeix que un NodeInfo signat vincula el vostre indicatiu amb la clau del vostre node sense demostrar que teniu la llicència, i que la signatura detecta canvis però no fa privat el trànsit ni impedeix la reproducció. Al vostre propi node, aleshores canvia l'etiqueta de **Nom llarg** a **Indicatiu** (fins a 7 caràcters) i afegeix un **Nom llarg** separat i opcional que s'afegeix després de l'indicatiu. Amb administració remota, el camp es queda com a **Nom llarg** | Desactivat |
| Nom llarg | El nom que emet el vostre node. Fins a 24 bytes al firmware 2.8 o posterior, i 39 al firmware anterior. Per canviar el nom d'un altre node només en aquest dispositiu, vegeu [Noms visibles](nodes#noms-visibles) | Definit pel firmware |
| Nom curt | Fins a quatre caràcters | Definit pel firmware |
| Missatge d'estat | Un estat públic i breu, en text lliure, que altres nodes mostren al costat del vostre node, fins a 80 bytes, que s'esborra amb el **✕** del camp. El node l'emet a la xarxa quan el canvieu i cada 12 hores. Requereix firmware 2.7.20 o posterior, i en altres versions no apareix | Buit |
| No es pot enviar missatges | Marca el node com a no vigilat o d'infraestructura, un al qual ningú no hauria d'intentar enviar missatges. Aquesta aplicació el mostra amb una icona a la llista de nodes. Cal el firmware 2.6.9 o posterior per canviar-ho | Desactivat |

### Aplicar els canvis

El peu apareix tan bon punt canvieu alguna cosa. **Descarta** llença el canvi, i l'altre botó l'escriu al node: diu **Desa i reinicia** a les pantalles que el firmware aplica amb un reinici — Posició, Xarxa, Bluetooth, Seguretat i la majoria de pantalles de mòduls — i **Desa** a la resta.

El missatge d'estat es desa amb el mateix **Desa**, però mai no reinicia el node — i, com la resta d'aquesta pantalla, es pot editar en un node remot que administreu. Per al vostre propi node hi ha una drecera mentre està connectat: manteniu premut el vostre node a la [llista de nodes](nodes.md) i trieu **Actualitza l'estat**. El firmware més antic i un node desconnectat no tenen la drecera — el camp mateix continua essent la via d'accés.

## Configuració del dispositiu

A **Configuració → Configuració del dispositiu → Dispositiu**. Aquests paràmetres fixen el rol del node a la xarxa i el comportament local del maquinari.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| GPIO del botó / GPIO del brunzidor | Avançat: a quins pins estan connectats el botó d'usuari i el brunzidor PWM | 0 (per defecte de la placa) |
| Rol del dispositiu | Comportament del node: **Client**, **Client silenciat**, **Client ocult**, **Client base**, **Repetidor**, **Repetidor tardà**, **Rastrejador**, **Sensor**, **TAK**, **Rastrejador TAK**, o **Perdut i trobat**. La descripció del rol seleccionat apareix sota el camp. En triar **Repetidor** o **Repetidor tardà** s'obre un diàleg on confirmeu que heu llegit la guia de rols del dispositiu abans que **Accepta** quedi habilitat | Client |
| Desactiva el pols del LED | Controla el LED d'estat que parpelleja. Malgrat l'etiqueta, l'interruptor està activat quan el LED parpelleja | Activat (el LED parpelleja) |
| Doble toc com a botó | Tracta un doble toc en un acceleròmetre compatible com una pressió de botó | Desactivat |
| Interval d'emissió d'informació del node | Cada quant el node es torna a anunciar. Un desplegable amb intervals fixos: **No definit**, i després de 3 a 72 hores | 3 hores |
| Mode de retransmissió | Quins paquets retransmet el node: **Tots**, **Tots sense descodificar**, **Només local**, **Només coneguts**, **Cap**, o **Només ports principals**. La descripció del mode seleccionat apareix sota el camp. **Cap** no està permès amb els rols de Repetidor | Tots |
| Fus horari | Cadena de fus horari POSIX per a les dates a la pantalla del node i al seu registre. **Usa el fus horari d'aquest dispositiu** l'omple amb el del telèfon o ordinador que executa l'aplicació, i la **✕** l'esborra | Buit |
| Ping ad hoc amb triple clic | Envia una posició al canal principal quan es fa triple clic al botó d'usuari | Activat |

## Configuració LoRa

A **Configuració → LoRa**. Aquests paràmetres decideixen on i com transmet el node. La regió, el preajust i els paràmetres manuals del modem són a la targeta **Opcions**. La resta són a **Avançat**.

> ⚠️ **Important:** utilitzar-lo sense la regió correcta pot infringir la normativa local de ràdio. Vegeu la [guia de configuració de la regió](https://meshtastic.org/docs/getting-started/initial-config) a meshtastic.org per als detalls.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Ample de banda (kHz) | Només en mode manual: l'ample de banda del canal en kHz, escrit directament. A la regió de 2,4 GHz l'aplicació ofereix una llista dels amples de banda que admet el vostre node, encapçalada per **Per defecte (812,5 kHz)**. Un valor desat que no és a la llista es mostra com a *No admès* i impedeix desar fins que escolliu un d'admès | Del preajust |
| Taxa de codificació | Només en mode manual: de 5 a 8, el denominador de 4/n. Més redundància costa temps d'emissió | Del preajust |
| Substitució de la taxa de codificació | Només en mode preajust, firmware 2.7.18 o posterior: augmenta la taxa de codificació del preajust per a més correcció d'errors, mantenint el seu ample de banda i factor d'expansió. Només s'ofereixen taxes superiors a la pròpia del preajust, i un preajust ja a 4/8 no en té cap. Els nodes amb el mateix preajust encara s'escolten entre ells, però cada paquet triga més en l'aire i usa més del cicle de treball. En canviar a un preajust que ja compleix la substitució, aquesta es reinicia al valor per defecte del preajust | Valor per defecte del preajust |
| Substitució de freqüència | Substitueix directament la freqüència de funcionament calculada, en MHz. No en corregeix el valor calculat. Mentre és 0, el camp mostra la freqüència calculada amb **Automàtica** al costat | 0 (usa la calculada) |
| Franja de freqüència | Quina franja dins de la banda de la regió cal usar. A 0 la regió tria la franja, normalment a partir del nom del canal principal, i el camp mostra aquesta franja amb **Automàtica** al costat | 0 (automàtica) |
| Límit de salts | Quantes vegades pot repetir-se un missatge abans de deixar de reenviar-lo, de 0 a 7 | 3 |
| Ignora MQTT | Descarta els paquets que han arribat per MQTT en lloc de per l'aire. El firmware ho activa automàticament quan escolliu una regió amb límit de cicle de treball — les bandes de la UE, Tailàndia i Ucraïna 433 | Desactivat, fins que escolliu una regió amb límit de cicle |
| Permet MQTT | Permet que les passarel·les reenviïn els vostres paquets a MQTT | Desactivat |
| Substitueix el cicle de treball | Ignora el límit de cicle de treball de la regió. Il·legal en la majoria de regions; activeu-ho només quan la vostra llicència ho permeti | Desactivat |
| Ventilador de l'amplificador desactivat | Apaga el ventilador de l'amplificador de potència. Només es mostra al maquinari que en té un | Desactivat |
| Preajustos | Compromís entre velocitat i abast, llistats pel nom complet, com **Llarg abast - Ràpid**. Vegeu [Preajustos del modem](#preajustos-del-modem) | Long Fast. Quan un node amb firmware 2.8 o posterior es posa per primera vegada a la regió dels Estats Units, l'aplicació tria Long Turbo |
| Regió | Regió reguladora per a les bandes de freqüència. Cal definir-la abans de transmetre. Al firmware 2.8 o posterior, la primera regió definida també crea la clau d'identitat del node i li dona un número de node nou | No definida (cal configurar-la) |
| Guany de recepció augmentat | Guany de recepció extra en ràdios SX126x; costa una mica de corrent | Activat |
| Factor d'expansió | Només en mode manual: de 5 a 12. Més alt s'estén més lluny però més lent. En ràdios SX127x (RF95) el firmware no accepta 5 ni 6 i usa 11 en el seu lloc | Del preajust |
| Transmissió activada | Desactivar-ho fa que el node només rebi | Activat |
| Potència de transmissió | En dBm. 0 usa la potència més alta legal a la regió, que és el que va bé a la majoria de nodes | 0 (màxim de la regió) |
| Mode transparent | Converteix el node en un modem LoRa en brut per a un altre programa, com meshtasticd. L'aplicació us demana confirmació abans d'activar-ho, perquè la missatgeria, les posicions, les actualitzacions de nodes i l'administració remota deixen de funcionar des de l'aplicació mentre està activat. Només el podeu canviar al node al qual esteu connectats; un node remot que el té activat el mostra només de lectura, perquè l'administració remota no arriba a un node en mode transparent. El firmware que no ho admet ignora el paràmetre, i en desar-ho ho indica. Vegeu [Mode transparent](connections#mode-transparent) | Desactivat |
| Usa un preajust | Desactiveu-ho per definir a mà el **Factor d'expansió**, la **Taxa de codificació** i l'**Ample de banda** en lloc de prendre'ls del preajust del modem | Activat |

La llista de preajustos també es filtra segons el que la vostra regió permet legalment, així que un preajust permès en una regió no apareix en una altra. Canviar de regió pot, per tant, deixar el preajust actual il·legal — l'aplicació el repara per vosaltres, passant al valor per defecte de la regió en lloc de deixar un paràmetre inutilitzable. La llista de regions en si es filtra segons el que admet el vostre firmware, així que les regions afegides al 2.8 només apareixen al 2.8 o posterior, juntament amb la regió que el node ja tingui definida.

Algunes regions són assignacions de radioaficionat, els preajustos de les quals només poden usar operadors amb llicència. Al firmware 2.8 o posterior, l'aplicació sap quines regions són aquestes i desactiva tota la llista de **Preajustos** fins que activeu **Radioaficionat amb llicència (Ham)** al node que configureu; el text sota el camp ho indica mentre està desactivada.

### Preajustos del modem

Els preajustos Lite, Narrow, Medium Turbo i Tiny necessiten firmware 2.8 o posterior — l'aplicació els amaga als nodes més antics.

Aquesta taula fa servir els noms curts. La llista **Preajustos** escriu cadascun amb el seu nom complet, com **Llarg abast - Ràpid**, **Curt abast - Turbo** i **Lite - Lent**.

Els valors de **Límit SNR** són negatius a propòsit. LoRa pot descodificar senyals *per sota* del nivell de soroll, així que un límit més negatiu vol dir que el preajust tolera un senyal més feble i sorollós (més abast). Vegeu [Com funciona el mesurador de senyal](signal-meter) per a l'explicació completa.

| Preajust | Abast | Velocitat | Límit SNR | Millor per a |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Zona urbana densa amb visibilitat directa; aplicacions amb molt de trànsit de dades |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Barris urbans; edificis a pocs carrers |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Curt abast suburbà; densitat d'edificis moderada |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Zones suburbanes; densitat d'edificis moderada |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Suburbà/rural; abast moderat amb velocitat més lenta |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | Abast semblant a Long Fast però amb ample de banda de 500 kHz; més rendiment |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Ús general (per defecte)** — abast i velocitat equilibrats |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Rural amb una mica de relleu; ús ocasional |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | Banda SRD de 866 MHz de la UE (ample de banda de 125 kHz); comparable a Medium Fast |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | Banda SRD de 866 MHz de la UE (ample de banda de 125 kHz); comparable a Long Fast |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | Banda de 868 MHz de la UE (ample de banda de 62,5 kHz); evita interferències amb altres dispositius |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | Banda de 868 MHz de la UE (ample de banda de 62,5 kHz); comparable a Long Fast |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Com Medium Fast però amb ample de banda de 500 kHz; no és legal a totes les regions. Necessita firmware 2.8 o posterior |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | Bandes de radioaficionat que limiten l'ample de banda ocupat; aquests preajustos usen 15,6 kHz. Necessita firmware 2.8 o posterior, un ràdio SX126x o SX127x, i un TCXO de ±5 ppm o millor |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | Mateixes restriccions de banda que Tiny Fast, més abast. Mateixos requisits de firmware, node i TCXO |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Obsolet. Encara es pot seleccionar, però es podria eliminar en una versió futura del firmware |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Obsolet. El firmware 2.6.5 i posteriors ja no l'admeten |

#### Triar un preajust del modem

El preajust del modem controla el compromís bàsic entre **abast** i **velocitat de dades**:

- Els **preajustos més lents** usen més expansió, de manera que els senyals es poden descodificar amb nivells de senyal més febles (límit SNR més baix). Això vol dir més abast però menys bytes per segon.
- Els **preajustos més ràpids** empaqueten més dades per transmissió però necessiten un senyal més fort per descodificar-los.

**Orientació pràctica:**

- **Xarxa urbana (molts nodes, distàncies curtes):** useu **Long Fast** (per defecte) o **Short Fast**. Més velocitat vol dir menys congestió del temps d'emissió quan molts nodes comparteixen el canal.
- **Xarxa rural o dispersa (pocs nodes, distàncies llargues):** useu **Long Moderate**. L'abast importa més que la velocitat quan els nodes estan lluny.
- **Compliment normatiu de la UE a 866/868 MHz:** useu **Lite Fast**, **Lite Slow**, **Narrow Fast** o **Narrow Slow** — estan optimitzats per a les bandes SRD i de 868 MHz de la UE amb amples de banda més estrets.
- **Enllaços d'infraestructura fixa:** useu **Short Turbo** o **Long Turbo** per a enllaços punt a punt dedicats amb bones antenes i visibilitat directa.
- **Entorns mixtos:** quedeu-vos amb **Long Fast** — és el valor per defecte de la comunitat i garanteix la compatibilitat amb els altres de la vostra zona.

Tots els nodes del mateix canal han d'usar el mateix preajust del modem. Els nodes amb preajustos diferents no es poden comunicar encara que compartim la mateixa freqüència i clau de xifratge.

Les estimacions d'abast de la taula [Preajustos del modem](#preajustos-del-modem) suposen terreny pla i antenes modestes. Un avantatge de altura (turó, teulada) augmenta molt l'abast efectiu. Un repetidor ben situat amb Long Fast sovint pot superar un node a nivell de terra amb Long Slow.

## Configuració de la pantalla

A **Configuració → Configuració del dispositiu → Pantalla**. Aquests controlen la **pantalla del propi node**, no la de l'aplicació.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Rellotge de 12 hores | Mostra el rellotge del node en format de 12 hores en lloc de 24 | Desactivat |
| Apunta sempre al nord | Només es mostra per a un node amb firmware anterior a 2.7.1, o mentre el paràmetre continuï activat. El firmware 2.7.1 i posteriors l'ignoren: l'estil de la brúixola es tria al node, al seu menú **Brúixola** | Desactivat |
| Encapçalament en negreta | Dibuixa el text de l'encapçalament de la pantalla en negreta | Desactivat |
| Interval de carrusel | Cada quant el node passa a la pantalla següent pel seu compte: **No definit** (mai), o de 15 segons a 15 minuts | No definit |
| Orientació de la brúixola | Desplaçament de rotació de la rosa dels vents: **0°**, **90°**, **180°** o **270°**, cadascun amb una variant **Invertit** | 0° |
| Mode de pantalla | Disposició de la pantalla: **Disposició per defecte de pantalla 128x64**, **Optimitzada per a pantalles de 2 colors**, **Barra superior invertida per a pantalles de 2 colors**, o **Pantalles TFT a tot color** | Per defecte, o color als nodes amb pantalla en color |
| Unitats de pantalla | **Mètriques** o **Imperials** a la pantalla del node | Mètriques |
| Gira la pantalla | Gira la pantalla per a un muntatge invertit | Desactivat |
| Noms de node llargs | Mostra els noms complets dels nodes a la pantalla del node en lloc dels noms curts. Es mostra per al firmware 2.7.13 i posteriors | Desactivat |
| Bombolles de missatges | Dibuixa els missatges a la pantalla del node com a bombolles. Es mostra per al firmware 2.7.19 i posteriors | Activat per a una pantalla en color de 200 píxels o més, en cas contrari Desactivat |
| Tipus d'OLED | Substitueix la detecció automàtica d'OLED: **Detecta automàticament**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128**, o **SH1107 girat** | Detecta automàticament |
| Pantalla encesa durant | Quant de temps roman encesa la pantalla després d'una pressió de botó o d'un missatge rebut: de 15 segons a 1 hora, o **Sempre encesa** | 10 minuts |
| Encén la pantalla en tocar o moure | Encén la pantalla quan es toca o es mou el node. Necessita un acceleròmetre | Desactivat |

## Configuració de la posició

A **Configuració → Configuració del dispositiu → Posició**. Aquests paràmetres decideixen d'on ve la posició del node i cada quant es comparteix.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Interval d'emissió | El temps màxim que el node passa sense emetre la seva posició: **No definit**, o d'1 minut a 72 hores | 1 hora |
| Posició fixa | Emet una **Latitud**, **Longitud** i **Altitud** introduïdes a mà en lloc d'una posició GPS en directe. **Defineix des de la ubicació d'aquest dispositiu** les omple amb el telèfon o navegador que executa l'aplicació. A Android, quan l’aplicació no té accés a la ubicació precisa, primer el demana i trieu precisa o aproximada. El botó per definir la posició fixa des de la ubicació ara també funciona a l’ordinador. | Desactivat |
| GPIO d'activació GPS / GPIO de recepció GPS / GPIO de transmissió GPS | Avançat: els pins als quals està connectat un mòdul GPS addicional. S'amaguen a les plaques on el fabricant ja ha connectat el GPS, tret que un pin ja tingui valor | 0 |
| Mode GPS | **Activat**, **Desactivat** o **No present**. S'amaga mentre **Posició fixa** està activada | Depèn del maquinari |
| Distància mínima | En metres. Amb **Posició intel·ligent** activada, quant cal moure's abans que es consideri una emissió | 100 m |
| Interval mínim | Amb **Posició intel·ligent** activada, la separació més curta entre emissions quan ja s'ha complert la distància | 5 minuts |
| Indicadors de posició | Un grup de caselles que escullen quins camps viatgen amb una posició, com l'altitud, la seva referència i precisió, els satèl·lits visibles i la marca de temps | **Altitud**, **L'altitud és el nivell mitjà del mar**, **Velocitat del vehicle**, **Rumb del vehicle**, **DOP**, **Nombre de satèl·lits** |
| Posició intel·ligent | Emet segons el moviment i no només segons el rellotge | Activat |
| Interval d'actualització | Cada quant el node demana al seu GPS una posició. S'amaga mentre **Posició fixa** està activada | 2 minuts |

## Configuració d'energia

A **Configuració → Configuració del dispositiu → Energia**. Aquests paràmetres equilibren la durada de la bateria amb la disponibilitat.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Substitució del multiplicador ADC | Activa una correcció manual per a les lectures de tensió de la bateria | Desactivat |
| Substitució ADC | El factor de correcció en si, només es mostra mentre la substitució és activa | — |
| Adreça I2C del INA_2XX de la bateria | Adreça d'un sensor d'energia de la sèrie INA extern, si n'hi ha un instal·lat | 0 |
| Temps mínim despert | El temps més curt que el node roman despert una vegada despertat | 10 segons |
| Estalvi d'energia | Dorm tant com sigui possible. Als rols Rastrejador i Sensor això inclou el mòdul LoRa. No és per a un node que useu amb l'aplicació, ni per a un sense botó d'usuari | Desactivat |
| Apagada en perdre l'alimentació | Quant de temps després de treure l'alimentació externa s'apaga el node. **No definit** ho desactiva, i els valors per sota de 30 segons es pugen a 30 | No definit |
| Durada de la son profunda | Quant dura l'estat de son més profund | — |
| Temps d'espera del Bluetooth | Quant espera un telèfon a connectar-se abans d'anar a dormir | 1 minut |

## Configuració de la xarxa

A **Configuració → Configuració del dispositiu → Xarxa**, als nodes amb Wi-Fi o Ethernet. Quan el node és a una xarxa, una targeta **Connexions actuals:** a dalt mostra la seva **IP Wi-Fi:** o **IP Ethernet:**.

> ⚠️ **Avís:** activar **Wi-Fi activat** o **Ethernet activat** tanca la connexió Bluetooth entre el vostre telèfon i el node. Torneu a connectar-vos per la xarxa després des de la pantalla [Connexions](connections), o torneu a apagar el Wi-Fi des de la pantalla del mateix node o per USB. Desar aquesta pantalla també reinicia sempre el node.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Mode d'adreça | **DHCP**, o **Estàtica** amb els quatre camps d'adreça que segueixen | DHCP |
| Ethernet activat | Usa una connexió amb cable. Només es mostra al maquinari que té Ethernet | Desactivat |
| IP / Porta d'enllaç / Màscara de subxarxa / DNS | L'adreça estàtica, només es mostra quan **Mode d'adreça** és **Estàtica** | — |
| Servidor NTP | Servidor de sincronització de l'hora | `meshtastic.pool.ntp.org` |
| Contrasenya | Contrasenya de la xarxa. Només apareix quan **Wi-Fi activat** està activat | — |
| Servidor Rsyslog | Servidor de registre remot | — |
| SSID | Nom de la xarxa a la qual connectar-se. Només apareix quan **Wi-Fi activat** està activat. **Trieu una xarxa Wi-Fi de la llista** mostra les xarxes de 2,4 GHz al voltant del telèfon o ordinador (la xarxa actual és a dalt, un candau marca les xarxes amb contrasenya). Després de triar una xarxa amb contrasenya, una finestra a part en demana la contrasenya, i després de **Connecta** el dispositiu rep la xarxa i la contrasenya de cop i s'hi uneix (com **Envia**); una xarxa sense contrasenya es connecta de seguida. L'aplicació mai no llegeix les contrasenyes desades del telèfon. **Escaneja el codi QR Wi-Fi** omple aquest camp i **Contrasenya** a partir d'un codi QR Wi-Fi estàndard; a Android, acostar el telèfon a una etiqueta NFC Wi-Fi mentre aquesta pantalla és oberta els omple de la mateixa manera, i l'aplicació ofereix obrir la configuració del sistema si el NFC està desactivat | — |
| Emissió UDP | Comparteix el trànsit de la xarxa amb altres nodes a través de la xarxa local | Desactivat |
| Wi-Fi activat | Connecta el node al Wi-Fi | Desactivat |

![Configuració de xarxa amb una adreça IPv4 estàtica introduïda](../../assets/screenshots/settings_ipv4_field.png)

## Configuració del Bluetooth

A **Configuració → Configuració del dispositiu → Bluetooth**, als nodes amb Bluetooth.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Bluetooth activat | Activa o desactiva el Bluetooth del node | Activat, excepte en alguns nodes amb pantalla en color |
| PIN fix | Codi PIN per a l'aparellament, usat amb **PIN fix**. Ha de tenir sis dígits de 100000 a 999999, així que no es permet un zero al principi. El camp es torna vermell i **Desa** queda desactivat quan heu editat el PIN a un de no vàlid, o quan el **Mode d'aparellament** és **PIN fix** i el PIN no és vàlid | 123456 |
| Mode d'aparellament | **PIN aleatori**, **PIN fix**, o **Sense PIN (Just Works)** | **PIN aleatori** als nodes amb pantalla, **PIN fix** als nodes sense pantalla |

## Configuració de seguretat

A **Configuració → Seguretat**. La pantalla s'agrupa en targetes: **Autenticitat dels paquets**, **Clau de missatges directes** (el parell de claus del vostre node), **Claus d'administrador**, **Registres** i **Administració**.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Clau d'administrador | Claus públiques autoritzades a administrar aquest node de manera remota, fins a tres | Cap |
| Claus de còpia de seguretat | Desa una còpia xifrada de les claus del node en aquest telèfon. Només per al vostre propi node, i no a l'aplicació d'escriptori | — |
| Registres de depuració | Emet el registre de depuració en directe per sèrie, i veu i exporta per Bluetooth els registres del node amb la posició ocultada | Desactivat |
| Esborra la còpia de seguretat de les claus | Elimina de sobte la còpia de seguretat de claus desada en aquest telèfon | — |
| Dispositiu gestionat | Bloqueja tota la llista de Configuració, no només els canals — cada paràmetre del node passa a ser només de lectura i només un administrador pot canviar res. Només es pot seleccionar quan una **Clau d'administrador** té una clau de 32 bytes, i desar sense cap clau d'administrador de 32 bytes el desactiva. L'aplicació només comprova la longitud, així que confirmeu que un dispositiu d'administrador té la clau privada corresponent abans d'activar-ho. Si es perden totes les claus d'administrador, l'única recuperació és esborrar el node amb el [Flasher web](https://flasher.meshtastic.org) | Desactivat |
| Clau privada | La clau privada del vostre node (manegeu-la amb seguretat). Es mostra ocultada quan veieu un altre node per administració remota — el firmware no la envia | Generada pel node |
| Nivell de protecció | Com es tracten els paquets sense signar: **Estricte — Exigeix autenticació**, **Equilibrat — Prefereix autenticats**, o **Compatible — Accepta sense signar**. Cal un firmware que admeti la signatura de paquets; **Estricte** demana confirmació | Compatible |
| Clau pública | La clau pública del vostre node (només de lectura) | Derivada de la clau privada |
| Regenera la clau privada | Emet un nou parell de claus per a aquest node, després d'una confirmació. Tots els altres que coneixien la vostra clau antiga n'han d'aprendre la nova | — |
| Restaura les claus | Torna a escriure al node les claus de la còpia de seguretat (disponible quan hi ha una còpia) | — |
| Consola sèrie | Consola sèrie a través de l'API de flux | Activat |

### Mode de bloqueig

El bloqueig xifra l'emmagatzematge del dispositiu i demana una contrasenya per a cada connexió. Necessita firmware compatible; la fila no apareix si no el té.

> ⚠️ **Avís:** no hi ha recuperació de la contrasenya. Si la perdeu, cal esborrar el dispositiu
> per recuperar-lo, cosa que destrueix les seves claus, canals i paràmetres.

En activar-lo, us demana que definiu i confirmeu una contrasenya, i que accepteu que **bloqueja el port de depuració (SWD) en el maquinari on el bloqueig té efecte**. Aquesta part no es pot revertir des de l'aplicació. Si després desactiveu el bloqueig, l'emmagatzematge es desxifra i el dispositiu es reinicia, però el port queda bloquejat. Per reobrir-lo cal un esborrat complet del xip amb una sonda de depuració, que destrueix tot el que hi ha al dispositiu.

Juntament amb la contrasenya definiu els límits que acaben una sessió automàticament:

| Camp | Què fa |
|---|---|
| Arrencades restants | Quantes arrencades del dispositiu sobreviu l'estat desbloquejat. Comença a 50 |
| Hores fins a la caducitat | Durada en temps de rellotge de l'estat desbloquejat |
| Límit de sessió (minuts) | Un límit de temps d'activitat per arrencada sobre l'estat desbloquejat. 0, el valor per defecte, vol dir sense límit |

Un cop actiu, la fila diu *Actiu — emmagatzematge xifrat, aquesta connexió autenticada* quan està desbloquejat, o *Actiu — introduïu la contrasenya per desbloquejar aquesta connexió* quan no ho està. **Bloqueja ara** acaba la sessió actual de seguida. Les contrasenyes incorrectes repetides tenen un límit de freqüència amb una espera abans que pugueu tornar a provar.

## Temes relacionats

- [Configuració — Mòduls i administració](settings-module-admin) — mòduls de funcions opcionals i administració del dispositiu
- [Mesurador de senyal](signal-meter) — com els preajustos del modem afecten els llindars de qualitat del senyal
- [Configuració LoRa](https://meshtastic.org/docs/configuration/radio/lora) — referència detallada dels paràmetres LoRa a meshtastic.org
- [Configuració inicial](https://meshtastic.org/docs/getting-started/initial-config) — guia de configuració de la regió a meshtastic.org
