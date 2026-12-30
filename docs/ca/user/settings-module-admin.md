---
title: Configuració — Mòduls i administració
parent: Guia d'usuari
nav_order: 8
last_updated: 2026-12-27
description: Configureu els mòduls de funcions opcionals (MQTT, telemetria, missatges predefinits, TAK i més) i feu l'administració del dispositiu.
aliases:
  - modules
  - module-config
  - administration
---

# Configuració — Mòduls i administració

Configureu els mòduls de funcions opcionals i feu l'administració del dispositiu. Els mòduls amplien MT_SW amb capacitats especialitzades — cadascun es pot activar o desactivar de manera independent.

Activeu només els mòduls que useu. Desactivar els mòduls no utilitzats redueix el temps d'emissió, estalvia bateria i simplifica la configuració. Un mòdul que espereu pot faltar per tres motius: el rol del vostre node no l'activa, el vostre firmware és anterior a la versió que el va afegir, o la compilació del firmware l'exclou per a aquest maquinari.

La configuració dels mòduls fa servir un disseny en targetes amb interruptors, llistes desplegables, camps de text i controls lliscants:

![Un paràmetre d'interruptor en la posició d'activat](../../assets/screenshots/settings_switch.png)

![Un paràmetre de llista desplegable, desplegat per mostrar la llista d'opcions](../../assets/screenshots/settings_dropdown.png)

![Un paràmetre de camp de text amb un valor introduït](../../assets/screenshots/settings_text_field.png)

![Una targeta de configuració d'un mòdul amb el seu títol i els controls agrupats](../../assets/screenshots/settings_titled_card.png)

## Configuració dels mòduls

Tots els mòduls són a **Configuració → Configuració dels mòduls**.

Desar una pantalla de mòdul reinicia el node: el botó diu **Desa i reinicia**, i el node no és accessible durant uns segons després. Notificació externa i Balisa de malla en són les excepcions: el seu botó diu **Desa**. Notificació externa pot reiniciar el node per a alguns canvis, mentre que un canvi a la Balisa de malla s'aplica sense reinici.

### Mòdul MQTT

Connecta els missatges de la xarxa mesh amb un servidor MQTT per a la connectivitat a internet. Així és com amplieu la vostra xarxa més enllà de l'abast LoRa o la integreu amb sistemes de domòtica.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Adreça | Adreça del servidor MQTT | `mqtt.meshtastic.org` |
| Xifratge activat | Els paquets publicats continuen xifrats amb la clau del canal | Activat |
| Sortida JSON activada | Publica i consumeix missatges MQTT en JSON. Només es mostra per a un node amb firmware anterior a 2.8, que va eliminar el suport JSON, o mentre el paràmetre continuï activat | Desactivat |
| Informe al mapa | Publica la posició al mapa públic — vegeu la targeta d'informe al mapa que segueix | Desactivat |
| Intermediari client MQTT | Deixa que l'aplicació connectada porti el trànsit MQTT del node, en lloc que el node arribi al servidor per si mateix | Desactivat |
| MQTT activat | Activa el pont MQTT | Desactivat |
| Intermediari MQTT en aquesta aplicació | La part de l'aplicació de l'**Intermediari client MQTT**: si aquesta aplicació fa de retransmissió. Mostra si la retransmissió funciona, i només es pot activar mentre **MQTT activat** i **Intermediari client MQTT** estan tots dos activats. Vegeu [MQTT](mqtt) | — |
| Contrasenya | Contrasenya d'autenticació | La del servidor públic |
| Tema arrel | Camí base dels temes MQTT | `msh` |
| TLS activat | Usa una connexió segura | Desactivat |
| Nom d'usuari | Nom d'usuari d'autenticació | El del servidor públic |

En activar **Informe al mapa** apareix una targeta de consentiment titulada *Consentiment per compartir dades del node sense xifrar
via MQTT*, amb un interruptor **Hi estic d'acord.** a sota. La resta de la targeta no existeix a la pantalla
fins que hi esteu d'acord:

| Paràmetre | Descripció |
|---------|-------------|
| Hi estic d'acord. | Consentiment explícit per transmetre les dades del vostre node, incloent-hi una posició aproximada, sense xifrar. L'informe al mapa no comença sense això |
| Interval de publicació al mapa | Cada quant informar. Un desplegable d'intervals fixos de 1 hora a 72 hores — no se n'ofereix cap de més curt |
| Control lliscant de precisió | El control lliscant no té etiqueta pròpia. Fixa amb quina precisió es publica la posició, de 12 a 15; la línia de sota mostra *±* la distància resultant, en les vostres unitats |

Vegeu [MQTT](mqtt) per a una guia d'ús detallada, inclosos el xifratge, la privacitat i la configuració del servidor.

### Mòdul sèrie

Activa la comunicació pel port sèrie per a integracions de dispositius externs (mòduls GPS, sensors o maquinari propi). Quan està activat, el port sèrie del node pot enviar i rebre dades protobuf o de text, cosa que permet que microcontroladors o ordinadors externs interactuïn amb la xarxa mesh.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Velocitat | Velocitat del port, de **110 bauds** a **921600 bauds** | Per defecte |
| Eco | Torna pel port sèrie els paquets que envieu | Desactivat |
| Mode | Quin protocol parla el port: **Per defecte**, **Simple**, **Protobufs**, **Missatge de text**, **Posicions NMEA**, o **CalTopo**, a més de `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` i `LOGTEXT` amb els seus noms de firmware | Per defecte |
| Substitueix el port sèrie de la consola | Pren el port que normalment usa la consola de depuració | Desactivat |
| Pin GPIO de recepció de dades (rxd) / Pin GPIO de transmissió de dades (txd) | Pins GPIO per a la connexió sèrie | 0 |
| Sèrie activada | Activa la comunicació sèrie | Desactivat |
| Temps d'espera | Quant s'espera abans de tractar les dades rebudes com un paquet complet. 0 usa 250 ms | 0 |

### Mòdul Notificació externa

Controla alertes de brunzidor, LED o vibració al maquinari del node. És útil per als dispositius que han d'indicar físicament quan arriba un missatge — especialment útil en instal·lacions sense vigilància o a l'exterior.

Hi ha dos disparadors independents — un **missatge** que arriba, i un caràcter de **campana** rebut —
i cadascun pot activar el LED, el brunzidor i el motor de vibració per separat, cosa que dona sis interruptors. El
firmware activa el mòdul, i tria les sortides, en maquinari que té brunzidor, motor de vibració o LED de notificació;
en altres casos tot comença desactivat.

| Paràmetre | Descripció |
|---------|-------------|
| Actiu | Si el pin del LED és actiu en alt o en baix. Es mostra quan **Pin de sortida GPIO** ja està definit |
| Alerta en rebre una campana / Alerta GPIO del brunzidor en rebre una campana / Alerta GPIO del motor de vibració en rebre una campana | Quines sortides s'activen amb un caràcter de campana rebut |
| Alerta en rebre un missatge / Alerta GPIO del brunzidor en rebre un missatge / Alerta del motor de vibració | Quines sortides s'activen amb un missatge que arriba |
| Notificació externa activada | Interruptor general del mòdul |
| Durada de la sortida GPIO | Quant dura cada alerta |
| Temps d'insistència | Repeteix l'alerta durant aquest temps fins que es reconegui. **No definit** desactiva la insistència |
| Pin de sortida GPIO | Pin al qual està connectat el LED |
| Pin de sortida GPIO del brunzidor | Pin al qual està connectat el brunzidor |
| Pin de sortida GPIO del motor de vibració | Pin al qual està connectat el motor de vibració |
| To de trucada | El to que sona en un brunzidor PWM, en RTTTL. Es pot importar d'un fitxer |
| Usa I2S com a brunzidor | Envia l'alerta per una sortida d'àudio I2S en lloc d'una altra |
| Usa brunzidor PWM | Controla el brunzidor amb PWM, cosa que permet tons en lloc d'un sol to. Es mostra quan **Pin de sortida GPIO del brunzidor** ja està definit |

### Mòdul Emmagatzematge i reenviament

Guarda en memòria intermèdia els missatges per als nodes que estaven temporalment fora de línia, i després els torna a enviar quan aquests nodes es tornen a connectar. És essencial en xarxes on els nodes entren i surten de l'abast amb regularitat — assegura que els missatges no es perdin durant desconnexions breus. Un servidor necessita un ESP32 amb PSRAM o un node Linux `meshtasticd`. Un node amb rol de Repetidor o Repetidor tardà actua com a servidor encara que el paràmetre de servidor estigui desactivat.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Màxim de l'historial retornat | El màxim de missatges emmagatzemats retornats per sol·licitud. 0 usa 25 | 0 |
| Finestra de retorn de l'historial | Fins on enrere, en minuts, es retornen els missatges emmagatzemats. 0 usa 240 | 0 |
| Nombre de registres | El màxim de missatges a emmagatzemar. 0 usa tres quartes parts de la PSRAM lliure | 0 |
| Envia senyal de vida | Anuncia periòdicament que aquest node és un servidor d'emmagatzematge i reenviament | Desactivat |
| Servidor | Actua com a servidor d'emmagatzematge i reenviament per a la xarxa | Desactivat |
| Emmagatzematge i reenviament activat | Activa l'emmagatzematge i reenviament | Desactivat |

### Mòdul Prova d'abast

Eina automàtica de prova d'abast per avaluar la qualitat de l'enllaç entre nodes. Quan està activat, el node transmet periòdicament missatges de prova amb comptadors que van augmentant. Un node receptor registra aquests missatges, i així podeu caminar o conduir allunyant-vos i després analitzar a quina distància han deixat d'arribar els missatges.

La prova d'abast només funciona en un canal principal assegurat. Mentre el vostre canal principal usi encara la
clau de canal per defecte, els controls d'interval i de CSV es queden desactivats — encara podeu apagar un mòdul
ja activat — i desar desactiva a la força el mòdul si el canal ha tornat a ser públic.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Prova d'abast activada | Activa la prova d'abast | Desactivat |
| Desa | Registra les dades de prova rebudes com a CSV al sistema de fitxers del propi node. Només nodes ESP32 | Desactivat |
| Interval d'enviament | Temps entre transmissions de prova, triat d'un desplegable d'intervals fixos. **No definit** atura l'enviament | No definit |

### Mòdul Telemetria

Controla quines dades de telemetria comparteix el vostre node amb la xarxa. La telemetria inclou la salut del dispositiu (bateria, temps en funcionament) i les dades dels sensors ambientals (temperatura, humitat, pressió).

Cadascun dels quatre grups de mètriques té el seu propi interruptor d'activació i el seu propi interval, de manera que podeu informar de la salut de la bateria sovint i dels sensors rarament. Els intervals van de 30 minuts a 72 hores.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Mètriques de qualitat de l'aire activades | Informa de les dades dels sensors de partícules i de CO₂ | Desactivat |
| Interval de les mètriques de qualitat de l'aire | Cada quant s'informa d'elles | — |
| Difon les mètriques del dispositiu | Envia les mètriques del dispositiu a la xarxa. Quan està desactivat, només van als clients connectats. Només es mostra al firmware 2.7.13 i posteriors | Desactivat |
| Interval de les mètriques del dispositiu | Cada quant s'informa de la bateria, el temps en funcionament i la utilització del canal | — |
| Mostra en Fahrenheit | Usa °F a la pantalla del dispositiu. És només la pantalla del node — l'aplicació segueix la configuració regional del telèfon, vegeu [Unitats i configuració regional](units-and-locale) | Desactivat |
| Mètriques de l'entorn activades | Informa dels sensors d'entorn connectats | Desactivat |
| Interval de les mètriques de l'entorn | Cada quant s'informa d'elles | — |
| Mesura de l'energia activada | Informa de les lectures de tensió i corrent per canal | Desactivat |
| Interval de les mètriques d'energia | Cada quant s'informa d'elles | — |
| Pantalla d'energia | Mostra també les lectures d'energia a la pantalla del dispositiu | Desactivat |
| Mostra la qualitat de l'aire a la pantalla del dispositiu | Mostra també les lectures de qualitat de l'aire a la pantalla del dispositiu. Es mostra per al firmware 2.7.18 i posteriors | Desactivat |
| Mostra l'entorn a la pantalla del dispositiu | Mostra també les lectures d'entorn a la pantalla del dispositiu | Desactivat |

Vegeu [Telemetria i sensors](telemetry-and-sensors) per als sensors compatibles i les recomanacions de configuració.

### Mòdul Missatges predefinits

Missatges preconfigurats accessibles des dels botons físics del node (per a nodes amb codificadors rotatius, teclats o maquinari d'entrada similar). Definiu una llista de missatges d'enviament ràpid que es poden transmetre sense un telèfon connectat — ideal per al camp.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Esdeveniment de rotació en sentit horari / Esdeveniment de rotació en sentit antihorari / Esdeveniment de pressió del codificador | Quin esdeveniment de tecla produeix cada acció del codificador: **Cap**, **Amunt**, **Avall**, **Esquerra**, **Dreta**, **Selecciona**, **Enrere**, o **Cancel·la** | Cap |
| Missatges | Llista de missatges separats per salts de línia | Buit |
| Pin A / Pin B / Pin de pressió | Els tres pins als quals està connectat el codificador rotatiu | 0 |
| Codificador rotatiu | Usa un codificador rotatiu com a dispositiu d'entrada | Desactivat |
| Envia campana | Envia un caràcter de campana juntament amb el missatge, perquè el mòdul Notificació externa d'un node receptor pugui sonar | Desactivat |
| Entrada amunt/avall/selecciona | Un esquema d'entrada separat i més simple que usa botons amunt/avall/selecciona en lloc d'un codificador | Desactivat |

Alguns plaques amb codificadors o tecles integrats arriben amb els paràmetres d'entrada ja omplerts. Dos camps antics,
**Missatges predefinits activats** i **Permet la font d'entrada**, només apareixen per a un node amb firmware
anterior a 2.7, o mentre encara tinguin un valor.

### Mòdul Àudio

Suport d'àudio Codec2 per a la comunicació de veu de baix ample de banda per la xarxa mesh. És una funció **experimental** que codifica la veu en paquets de dades molt petits amb el còdec Codec2. Necessita un maquinari específic, un micròfon i altaveu I2S, i la qualitat de la veu és baixa.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Taxa de bits | Taxa de bits de Codec2, de **450 bps** a **3200 bps**. Les taxes més baixes usen menys ample de banda i donen un àudio pitjor | Per defecte |
| Codec2 activat | Activa el mòdul d'àudio | Desactivat |
| Pin del rellotge I2S | Pin GPIO del rellotge de bits I2S | 0 |
| Pin d'entrada de dades I2S | Pin GPIO per a les dades I2S d'entrada | 0 |
| Pin de sortida de dades I2S | Pin GPIO per a les dades I2S de sortida | 0 |
| Pin de selecció de paraula I2S | Pin GPIO per a la selecció de paraula I2S | 0 |
| Pin PTT | Pin GPIO del botó de parlar. 0 usa el GPIO 39 | 0 |

### Mòdul Maquinari remot

Control GPIO per la xarxa mesh. Permet que un node remot llegeixi o escrigui els pins GPIO d'un altre node — útil per activar relés, llegir interruptors o controlar maquinari extern a distància.

> ⚠️ **Avís:** activar **Permet l'accés a pins no definits** dona als nodes remots accés a tots els pins GPIO, cosa que podria interferir amb el maquinari propi del node. Activeu-ho només en nodes GPIO dedicats.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Permet l'accés a pins no definits | Permet l'accés a qualsevol pin GPIO (risc de seguretat) | Desactivat |
| Pins disponibles | Fins a 4 pins GPIO que aquest node exposa per a lectura/escriptura remota | Cap |
| Maquinari remot activat | Activa l'accés GPIO remot | Desactivat |

### Mòdul Informació de veïns

Difon informació sobre els veïns que escolta directament, cosa que permet dibuixar la topologia de la xarxa mesh. Cada node activat comparteix periòdicament una llista dels altres nodes que pot escoltar i la seva qualitat de senyal.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Informació de veïns activada | Activa la difusió de veïns | Desactivat |
| Transmet per LoRa | Difon també la informació de veïns per LoRa, no només per MQTT i l'aplicació connectada. No disponible en un canal que usa la clau i el nom per defecte | Desactivat |
| Interval d'actualització | Cada quant es difon la llista de veïns, en segons. Mínim 4 hores | 0 (valor per defecte del firmware) |

Vegeu [Descobriment de la xarxa local](discovery) per saber com usar les dades de veïns per explorar la topologia de la xarxa mesh.

### Mòdul Il·luminació ambiental

Controla els LED NeoPixel integrats o altres LED RGB adreçables en maquinari compatible. Es poden usar com a indicadors visuals d'estat, llums de notificació o efectes decoratius.

Trieu el color amb la fila de **Colors predefinits** de la mostra o amb els controls lliscants **Vermell**, **Verd** i **Blau**.
**Avançat** obre camps numèrics per als mateixos tres valors.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Corrent | Corrent d'alimentació del LED, de 0 a 31 | 10 |
| Estat del LED | Encén o apaga el LED | Desactivat |
| Vermell / Verd / Blau | Valors individuals de cada canal de color, de 0 a 255 | Derivat del número del node |

### Mòdul Sensor de detecció

Converteix el vostre node en un sistema d'alerta de sensor de moviment o de porta. Quan un pin GPIO detecta un canvi d'estat (moviment detectat, porta oberta), el node difon un missatge d'alerta per la xarxa mesh.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Sensor de detecció activat | Activa el sensor de detecció. També ha d'estar activat per als nodes que reben les seves alertes o representen el seu registre en un gràfic | Desactivat |
| Pin GPIO a vigilar | Pin GPIO connectat al sensor. 0 desactiva el mòdul | 0 |
| Temps mínim entre difusions de detecció | Temps mínim entre difusions d'alertes | 0, que el firmware tracta com 1 hora (12 hores als rols de Repetidor) |
| Nom | Nom personalitzat d'aquest sensor, usat als seus missatges | Buit |
| Envia campana | Inclou un caràcter de campana a les alertes | Desactivat |
| Interval de difusió d'estat | Cada quant s'envia l'estat del sensor, hi hagi o no hi hagi detecció. **No definit** només envia quan hi ha detecció | No definit |
| Tipus de disparador | Com l'estat del pin es correspon amb un esdeveniment de detecció: **Alt**, **Baix**, **Flanc de pujada**, **Flanc de baixada**, **Qualsevol flanc alt**, o **Qualsevol flanc baix** | Alt |
| Usa la resistència de pull-up interna | Activa la resistència de pull-up interna del pin | Desactivat |

### Mòdul Comptador de persones (Paxcounter)

Comptador de persones que usa sol·licituds de sondeig Wi-Fi i BLE. Compta els dispositius propers escoltant de manera passiva les sol·licituds de sondeig que emeten els telèfons i portàtils quan busquen xarxes. Només disponible en dispositius ESP32. Els recomptes són aproximats, ja que una persona pot portar diversos dispositius, així que el mòdul serveix per estimar el trànsit de persones en punts de sortida de rutes o llocs d'esdeveniments.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Llindar BLE (dBm) | El mateix límit per als anuncis BLE | 0, que el firmware tracta com −80 dBm |
| Comptador de persones activat | Activa el recompte de persones. El Wi-Fi i el Bluetooth han d'estar tots dos apagats al node perquè funcioni | Desactivat |
| Interval d'actualització | Cada quant s'informen els recomptes | — |
| Llindar Wi-Fi (dBm) | Ignora els sondejos Wi-Fi més febles que això, perquè els dispositius llunyans no es comptin | 0, que el firmware tracta com −80 dBm |

### Mòdul Missatge d'estat

El missatge d'estat no té pantalla de mòdul. Es edita amb la resta de la identitat del node, a
[Configuració — Dispositiu i usuari](settings-radio-user#perfil-dusuari).

### Mòdul Balisa de malla

Difon una invitació a la vostra xarxa mesh, i rep invitacions d'altres. L'entrada només apareix als nodes que executen
firmware 2.8.0 o posterior. Vegeu [Descobriment de la xarxa local](discovery) per al recorregut complet.

### Mòdul TAK

Integració del Team Awareness Kit per a la interoperabilitat amb ATAK i WinTAK. L'entrada té l'etiqueta
**TAK (ATAK)**. Han de complir-se dues coses abans que aparegui a la llista de mòduls: el node executa
firmware 2.8.0 o posterior, i el seu **Rol del dispositiu** a **Configuració → Configuració del dispositiu → Dispositiu**
és **TAK** o **Rastrejador TAK**. Vegeu [Integració amb TAK](tak) per a la configuració i l'ús detallats.

## Administració

### Administració remota

L'administració remota canvia la configuració d'un altre node per la xarxa mesh. El node de destinació ha de tenir la clau pública del vostre node com a una de les seves entrades de **Clau d'administrador**, definida a la seva pantalla **Configuració → Seguretat**.

1. Toqueu el node de destinació a la llista de nodes per obrir la seva pantalla de detalls.
2. A la targeta **Administració**, toqueu **Administració remota**. L'aplicació primer estableix una sessió amb el node, mostrant *Establint la sessió remota…*, i després obre la seva **Configuració**.
3. Modifiqueu la configuració.
4. Toqueu **Desa** o **Desa i reinicia**. Els canvis s'envien per la xarxa mesh.

### Accions del dispositiu

**Configuració → Administració** conté accions puntuals, cadascuna darrere d’un diàleg de confirmació que indica el node que hi arribarà:

| Acció | Què fa |
|---|---|
| Defineix l'hora | Envia el rellotge del telèfon al node |
| Reinicia | Reinicia el node |
| Reinicia en mode DFU | Reinicia un node nRF52 al seu carregador d'arrencada, on queda fora de la xarxa mesh fins que se li grava un firmware nou o es reinicia. Amb el carregador d'arrencada 2.6.0 i posteriors, arrenca el firmware instal·lat al cap de 6 minuts sense activitat d'actualització. Només es mostra per als nodes nRF52 |
| Apaga | Apaga el node |
| Restabliment de fàbrica | Torna tots els paràmetres al valor de fàbrica |
| Reinici de la base de dades de nodes | Buida la base de dades de nodes. Aquest diàleg té un interruptor **Vols conservar els preferits?** |

> ⚠️ **Avís:** el restabliment de fàbrica esborra tots els paràmetres, canals i claus, i no es pot desfer. Abans de restablir, useu **Exporta la configuració** per desar la configuració del node i **Claus de còpia de seguretat** a la pantalla de Seguretat per desar-ne les claus, de manera que les pugueu tornar a posar després.

### Còpia de seguretat i restauració

**Configuració → Còpia de seguretat i restauració** escriu tota la configuració del node connectat en un fitxer amb
**Exporta la configuració**, i llegeix un fitxer desat amb **Importa la configuració**.
Els paràmetres de la gestió del trànsit s'exporten però no s'apliquen en importar-los. Exporteu abans d'un
restabliment de fàbrica, o per copiar la configuració d'un node a un altre. La secció només es mostra per al
vostre propi node, no per a l'administració remota.

La mateixa secció fa còpia de seguretat de les dades pròpies de l'aplicació per a un node: els seus missatges i nodes tal com
es guarden a l'aplicació, no la configuració del node.

- **Fes una còpia de seguretat de les dades** desa aquestes dades en un fitxer amb el nom del node i la data. També inclou les excursions amb fotos, els resultats recordats del planificador, l'historial de dispositius, les àrees de propagació desades, les capes del mapa importades i les converses i la memòria de l'assistent. La restauració les afegeix i no esborra les altres (la llista de resultats del planificador i l'historial del mateix dispositiu es prenen de la còpia). Els mapes descarregats, el terreny, els edificis i els models no hi entren.
- **Restaura les dades** substitueix els missatges i nodes de l'aplicació d'aquell node per una còpia de seguretat, després d'una confirmació. Només accepta una còpia de seguretat íntegra feta per una aplicació amb la mateixa versió de la base de dades. La restauració té efecte quan reinicieu l'aplicació i torneu a connectar-vos a aquell node.
  confirmació. Accepta una còpia de seguretat sense danys d’aquesta versió de l’aplicació o d’una d’anterior, però no
  d’una versió amb una base de dades més nova.
Totes dues desconnecten primer el node, després de preguntar, i actuen sobre les dades del node que estava connectat. Sense cap node connectat, actuen sobre el node connectat més recentment. Queden desactivades, amb la línia *Primer connecteu un dispositiu. Encara no hi ha dades de l'aplicació per fer còpia de seguretat ni per restaurar.*, fins que l'aplicació hagi desat dades d'algun node.

### Avançat

**Configuració → Avançat** reuneix les eines que llegeixen o reescriuen l'estat local, i també només es mostra per al vostre propi node: **Actualització del firmware** al maquinari compatible amb OTA, **Neteja la base de dades de nodes**, **Servidor TAK**, **Descobriment de la xarxa local** i el **Panell de depuració**.

#### Neteja la base de dades de nodes

Elimina nodes de la base de dades de nodes — de la còpia de l'aplicació *i* de la del propi node, així que no és una neteja només visual. Els dos filtres es combinen en lloc d'actuar per separat; la pantalla ho indica com *Les seleccions s'acumulen*.

- **Neteja els nodes vistos per última vegada fa més de N dies** — sempre s'aplica. El control lliscant va de 7 dies a 365 i comença a 30; amb **Neteja només els nodes desconeguts** activat, el mínim baixa a 0.
- **Neteja només els nodes desconeguts** — limita la mateixa purga als nodes que mai no han enviat la seva informació d'usuari. El límit d'antiguitat encara s'aplica a sobre.

La pantalla llista els nodes en cua per eliminar a mesura que mogueu els filtres. **Neteja ara** executa la purga, després d'una confirmació més, i no es pot desfer. Els nodes preferits, els nodes ignorats i els nodes amb una clau pública escoltada en els últims set dies no s'eliminen mai, digui el que digui els filtres — per això la llista en cua pot ser més curta del que espereu.

#### Panell de depuració

Obre les pestanyes **Paquets** i **Registres de l'aplicació** per veure, filtrar i exportar la sortida de diagnòstic. Vegeu [Registres de depuració](debug-logs) per al recorregut complet.

### Configuració de l'aplicació

La secció **Aplicació** de la pantalla **Configuració** configura l'aplicació i no el node, i només apareix quan es selecciona el vostre propi node. Conté, en ordre:

- **Permet l'anàlisi i l'informe de fallades.** — acceptar o rebutjar els diagnòstics. Només a la versió de Google Play.
- **Proporciona la ubicació del telèfon a la xarxa mesh** — comparteix la posició d'aquest telèfon quan el node no té una posició GPS.
  Necessita ubicació precisa: si la ubicació aproximada està permesa, activar-ho demana la precisa.
  Mentre el telèfon està quiet, el seu GPS descansa: després de tres posicions seguides a la mateixa zona, amb la precisió amb què el vostre node comparteix la seva posició, l'aplicació deixa de demanar la ubicació fins que el telèfon es mou, i el node continua emetent l'última posició. El GPS es manté encès quan cap canal comparteix una posició, amb precisió total, al rol Perdut i trobat, o en un telèfon sense sensor de moviment.
- **Codificació compacta per al ciríl·lic** — com es tracten els caràcters semblants als noms.
- **Límit de la memòria cau de la base de dades del dispositiu**, que fixa quantes bases de dades de ràdios es mantenen en aquest dispositiu. Un cop superat el límit, s’esborra la base de dades de la ràdio menys utilitzada recentment, inclosos els missatges.
- **Exporta els paquets de prova de rang**, **Exporta tots els paquets** i **Exporta la base de dades de nodes**. Els dos fitxers de paquets acaben amb les columnes **link**, **connected** i **replay**: com s’ha connectat la ràdio, quan va començar aquella connexió i si la ràdio va sentir el paquet abans que l’aplicació es connectés. Són buits a les files registrades per una versió anterior a la 2.8.7.
- **Límit de la memòria cau de la base de dades del dispositiu**, que fixa quant historial es conserva.
- **Exporta els paquets de prova d'abast**, **Exporta tots els paquets** i **Exporta la base de dades de nodes**.
- **Disposició del node** — quant detall mostra cada fila de la llista de nodes.
- **Aprovisionament Wi-Fi per a mPWRD-OS** — vegeu [Connexions](connections).
- **Filtre de missatges** — amaga els missatges entrants que contenen paraules que llistis. Sense paraules configurades no fa res.
- **IA del sistema** — només apareix on hi ha funcions de l'aplicació disponibles; vegeu
  [Funcions de l'aplicació](app-functions).

Una secció **Permisos** és a sobre de **Aplicació**, perquè qui s'hagi saltat un permís durant la configuració inicial hi pugui tornar. **Informació** és a sota, amb **Mostra la introducció**,
**Notificacions de l'aplicació**, **Configuració del sistema**, **Sobre**, la versió de l'aplicació i **Chirpy Hop**,
el joc de corredor. **Ajuda i documentació** tanca la pantalla.

### Sobre

**Configuració → Sobre** mostra la identitat de l'aplicació en si i no la del node, en tres seccions:

- **Què és MT_SW?** — una descripció breu del projecte.
- **Aplicacions** — s'obre amb **Necessites maquinari?**, un carrusel rotatiu de dispositius populars que enllaça a on comprar-ne un. També llista el repositori de GitHub, la versió de l'aplicació en execució i
  **Reconeixements** (vegeu la secció següent).
- **Informació del projecte** — enllaços al lloc web, a aquesta documentació i a la llicència GNU GPL v3 amb què es publica l'aplicació.

El peu indica els drets d'autor i que l'aplicació és programari lliure sense garantia, que podeu redistribuir sota la mateixa llicència.

### Reconeixements

S'hi arriba des de **Sobre**, i llista totes les biblioteques de codi obert que porta l'aplicació, amb la seva llicència,
generada en el moment de compilar amb AboutLibraries.

### Resolució de problemes de l'administració remota

- **«No s'ha pogut arribar al node — torneu-ho a provar o acosteu-vos.»** El destí pot estar fora de l'abast o fora de línia, o no té la vostra clau pública com a clau d'administrador. Comproveu les entrades **Clau d'administrador** del node de destinació.
- **«Connecteu un dispositiu per administrar nodes remots.»** El vostre propi node no està connectat. Torneu-lo a connectar des de la pantalla [Connexions](connections).
- **Els canvis no s'apliquen** — alguns paràmetres necessiten un reinici per tenir efecte. Proveu l'acció Reinicia després de desar.

## Temes relacionats

- [Configuració — Dispositiu i usuari](settings-radio-user) — paràmetres bàsics del node i del perfil d'usuari
- [Referència de configuració dels mòduls](https://meshtastic.org/docs/configuration/module) — documentació detallada dels mòduls a meshtastic.org
- [Preguntes freqüents](https://meshtastic.org/docs/faq/) — preguntes habituals a meshtastic.org
