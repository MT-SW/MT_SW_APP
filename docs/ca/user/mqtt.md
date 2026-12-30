---
title: MQTT
parent: Guia d'usuari
nav_order: 11
last_updated: 2026-12-26
description: Connecteu la vostra xarxa mesh a internet — configuració del servidor MQTT, capes de xifratge i informes al mapa.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT connecta la vostra xarxa mesh amb internet, permetent la comunicació de llarg abast més enllà de l'abast de ràdio.

## Visió general

El mòdul MQTT connecta el vostre node a un servidor MQTT, i permet:
- Que els missatges arribin a nodes de malles físiques diferents a través d'internet
- La integració amb sistemes de domòtica i de monitoratge
- La publicació de les posicions dels nodes al mapa públic de la xarxa
- Canalitzacions de dades pròpies per a registre i alertes

## Com funciona

```text
[Your Node] → Radio → [Gateway Node with Wi-Fi] → MQTT Broker → [Remote Gateway] → Radio → [Remote Node]
```

Un node passarel·la amb accés a internet (Wi-Fi o Ethernet) publica els missatges de la xarxa en un tema MQTT. Les passarel·les remotes subscrites al mateix tema injecten aquests missatges a la seva xarxa local.

## Configuració

### Activar MQTT

1. Aneu a **Configuració → Configuració dels mòduls → MQTT**.
2. Activeu **MQTT activat**.
3. Configureu la connexió al servidor:

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| **Adreça** | Nom del servidor MQTT. Buit vol dir el servidor públic | mqtt.meshtastic.org |
| **Nom d'usuari** | Autenticació al servidor | meshdev |
| **Contrasenya** | Autenticació al servidor | large4cats |
| **Xifratge activat** | Els paquets publicats continuen xifrats amb la clau del canal | Activat |
| **Sortida JSON activada** | Només es mostra per a un node amb firmware anterior a 2.8, o mentre el paràmetre continuï activat. Vegeu [Formats de missatge](#formats-de-missatge) | Desactivat |
| **TLS activat** | Connexió segura amb el servidor | Desactivat |
| **Tema arrel** | Tema base dels missatges. S'accepten lletres de qualsevol escriptura. Un camp buit usa el valor per defecte del firmware | `msh`, que el node reescriu a `msh/<REGION>` quan definiu una regió mentre usa el servidor públic |
| **Intermediari client MQTT** | Retransmet MQTT a través de l'aplicació connectada | Desactivat |
| **Informe al mapa** | Informa de la posició al mapa públic | Desactivat |

Un tema arrel que el node rebutjaria fa que el camp es torni vermell i bloqueja **Desa**: espais o caràcters de control, `+` o `#`, una barra final, dues barres seguides, o un últim segment `2`. El camp admet com a màxim 31 bytes (æ, ø i å compten com a dos) i ignora el que s'escriu després.

### Estat de la connexió i prova de connexió

A la part de dalt de la pantalla de configuració de MQTT es mostra l'estat de la retransmissió que executa aquesta aplicació:
**Connectat**, **Connectant…**, **Reconnectant…**, **Desconnectat** o **Inactiu**. Diu
**Inactiu** sempre que l'aplicació no retransmet, cosa que inclou el cas normal de qualsevol node
que arriba al servidor per la seva pròpia Wi-Fi o Ethernet. La connexió pròpia del node amb el
servidor no es mostra aquí.

Quan el servidor accepta la connexió però rebutja una subscripció, l'estat indica els temes
rebutjats i el motiu del servidor: *Connectat, però el servidor ha rebutjat tots els temes* quan no
se n'ha concedit cap, o *Connectat, però el servidor ha rebutjat* seguit dels temes quan només
alguns. La llista de control d'accés del servidor és la causa habitual.

**Prova la connexió** comprova el servidor abans de desar la configuració al node, i distingeix els
modes de fallada: el nom de servidor que no es resol, la connexió TCP rebutjada, el TLS que falla,
l'intent que s'esgota, o el servidor que rebutja les vostres credencials amb un motiu.

A l'ordinador, un servidor el certificat del qual prové d'una autoritat de certificació privada
funciona un cop el sistema operatiu confia en aquesta autoritat. Reinicieu l'aplicació després
d'afegir l'autoritat.

A l'aplicació web, el navegador només arriba a un servidor per WebSocket. Amb una adreça de servidor
simple, inclòs el `mqtt.meshtastic.org` per defecte, **Prova la connexió** i **Troba temes a prop
vostre** s'aturen amb el missatge «Un navegador només arriba a MQTT per WebSocket. Definiu l'adreça
del servidor com a URL wss://.», i també ho fa l'estat quan **Intermediari client MQTT** fa que
l'aplicació retransmeti; sense això, l'estat es queda en **Inactiu**. Això cobreix només el que
l'aplicació connecta per si mateixa; un node que arriba al servidor per la seva pròpia Wi-Fi no es veu
afectat.

### Troba temes a prop vostre

El tema de regió (`msh/US`) porta totes les passarel·les de la regió. **Troba temes a prop vostre**,
sota el camp del tema arrel, escolta el servidor durant un minut i llista els temes arrel més
específics en ús al vostre voltant, amb el nombre de nodes escoltats a cadascun.

- **A prop vostre** llista la regió, després el país quan el servidor el mostra en ús (`msh/EU_868/DE`),
  després el vostre estat o província i ciutat, anomenats a partir de la posició del node o, si no,
  de la ubicació del telèfon o ordinador que useu. Els noms de llocs els dona el geocodificador
  d'aquest dispositiu quan en té un (Android), que els pot buscar en línia; la ubicació mateixa mai no
  arriba al servidor. Els temes arrel de comunitat els noms dels quals no indiquen on són (`msh/US/DMV`)
  apareixen a continuació quan donen servei a la vostra zona, des d'un directori que l'aplicació
  actualitza des de l'API de Meshtastic.
- **Temes actius** llista tots els altres temes arrel escoltats. Els temes arrel del vostre estat o
  ciutat van primer, després els dels estats veïns, i la resta després.
- **Tema personalitzat** accepta qualsevol tema arrel que el node admeti: fins a 31 bytes (lletres com
  æ, ø i å en fan dos), sense barra final, ni `+` ni `#`. Els suggeriments conserven les lletres
  pròpies del vostre lloc, així que un tema arrel com `msh/EU_868/NO/Østlandet` s'ofereix i es desa tal
  com està escrit.

El cercador només es subscriu i no publica res. Triar un tema omple el camp del tema arrel, i res no
arriba al node fins que desats. Cal tenir definida la regió LoRa. Sense ubicació, o a l'ordinador, encara
llista la regió i tots els temes arrel que escolta.

### Intermediari MQTT en aquesta aplicació

Si el vostre node no té accés propi a internet, pot usar l'aplicació com a passarel·la MQTT. Activeu
**MQTT activat** i **Intermediari client MQTT** a la configuració del mòdul. Aleshores l'aplicació
retransmet el trànsit MQTT entre el node i el servidor per la connexió a internet del vostre telèfon o
ordinador.
A Android, l’aplicació manté el telèfon despert mentre el repetidor està connectat al broker, de manera que els missatges continuen fent de pont amb la pantalla apagada. Això gasta més bateria. Desactiveu l’interruptor quan no necessiteu el repetidor.


L'interruptor **Intermediari MQTT en aquesta aplicació**, a la part de dalt de la pantalla de configuració
de MQTT, mostra si aquesta retransmissió funciona i us permet aturar-la (o reiniciar-la) de seguida, sense
editar ni tornar a desar la configuració MQTT del node. Un tema arrel amb `+` o `#` atura la
retransmissió amb **MQTT aturat: el tema arrel conté + o #. Elimineu-lo a la configuració de MQTT.** Traieu
el caràcter, deseu la configuració de MQTT, i torneu a activar la retransmissió quan el node es torni a
connectar.

### Servidor públic per defecte

La comunitat manté un servidor públic a `mqtt.meshtastic.org`. És per a ús general i proves.

Quan aquesta aplicació retransmet MQTT per al node, les connexions a aquell servidor sempre usen TLS al
port 8883 encara que **TLS activat** estigui desactivat. Aquesta millora és pròpia de l'aplicació, i
l'interruptor ho indica. Un node que arriba al servidor per la seva pròpia Wi-Fi o Ethernet no força res:
usa **TLS activat** tal com està desat, així que activeu-lo vosaltres o el node es connecta sense xifrar
pel port 1883. Per a qualsevol altre servidor, l'interruptor decideix en tots dos casos. Un port escrit a
l'adreça, com a `broker.example.com:8884`, es conserva; sense cap, TLS usa el port 8883 i les connexions
sense xifrar usen el 1883.

> 🔒 **Privacitat:** els missatges del servidor públic els pot llegir qualsevol que hi estigui subscrit. Useu sempre el xifratge del canal per a les comunicacions privades.

### Servidor privat

Per a més privacitat i control, podeu executar el vostre propi servidor MQTT:
- Mosquitto (lleuger, de codi obert)
- HiveMQ
- EMQX

Configureu el vostre node perquè apunti al vostre servidor privat amb les credencials adequades.

## Informe al mapa

Quan **Informe al mapa** és activat, el vostre node publica periòdicament un informe de mapa al servidor.
L'informe surt sense xifrar, siguin quines siguin les claus que useu als canals, i porta l'ID del node,
el nom llarg i curt, la ubicació aproximada, el model de maquinari, el rol, la versió del firmware, la
regió LoRa, el preajust del modem i el nom del canal principal.

En activar-ho s'obre una targeta de consentiment. Activeu **Hi estic d'acord.** i trieu un **Interval de
publicació al mapa** d'una hora o més — la pantalla no desa res fins que ho feu. Un control lliscant, sense
etiqueta pròpia, fixa la precisió de la posició de 12 a 15, i l'aplicació mostra la precisió resultant com
una distància ±, perquè pugueu publicar una ubicació aproximada i no una d'exacta.

Els informes apareixen a [meshmap.net](https://meshmap.net) i en serveis de mapes comunitaris similars.

> 🔒 **Privacitat:** un informe de mapa el pot llegir qualsevol que estigui subscrit al servidor. Deixeu **Informe al mapa** desactivat si no voleu que es publiqui la vostra ubicació aproximada.

## Enllaç ascendent i descendent

| Direcció | Descripció |
|-----------|-----------|
| **Enllaç ascendent** | Missatges de la xarxa → servidor MQTT |
| **Enllaç descendent** | Missatges del servidor MQTT → xarxa |

L'enllaç ascendent i el descendent són paràmetres per canal, no paràmetres del mòdul MQTT. Obriu **Configuració → Canals**, toqueu el canal, i useu **Enllaç ascendent MQTT activat** i **Enllaç descendent MQTT activat**. Cada canal que vulgueu portar fora ha de tenir l'enllaç ascendent activat, i cada canal on vulgueu injectar trànsit MQTT ha de tenir el descendent activat.

## Formats de missatge

Les passarel·les publiquen els paquets com a protobufs binaris de la xarxa al tema `/2/e/`, que és el que fa servir el pont entre nodes de la xarxa.

El firmware 2.7 i anteriors també poden publicar JSON llegible en el tema `/2/json/` per a consumidors de fora de la xarxa, com els taulers i la domòtica, quan `json_enabled` està activat. El firmware 2.8 va eliminar el suport JSON i ignora el camp. L'aplicació només mostra **Sortida JSON activada** per a un node amb firmware més antic, o mentre el paràmetre continuï activat; i mentre està activat, l'intermediari MQTT de l'aplicació també es subscriu al tema `/2/json/` i descodifica aquests continguts.

## Xifratge i privacitat

Enteneu el model de xifratge per capes:

1. El **xifratge del canal** es fa a la xarxa *abans* de MQTT. Si el vostre canal té una PSK, la càrrega MQTT ja està xifrada — el servidor i qualsevol subscriptor només veuen el text xifrat.
2. **Xifratge activat** (paràmetre del mòdul) decideix quina còpia del paquet publica la passarel·la — no és una capa extra. Si el deixeu activat, el servidor rep el paquet encara xifrat amb la vostra clau de canal. Si el desactiveu, la passarel·la publica el paquet desxifrat, de manera que qualsevol subscrit al tema llegeix els vostres missatges en pla. Desactiveu-ho només quan sigueu propietaris del servidor i vulgueu càrregues sense xifrar per a un tauler.
3. El **TLS** xifra la connexió TCP amb el mateix servidor, i evita l'escolta a nivell de xarxa.

> 🔒 **Seguretat:** el canal públic per defecte té una clau molt coneguda. Els missatges del canal per defecte enviats per MQTT són efectivament **sense xifrar** — qualsevol els pot descodificar. Useu sempre una PSK pròpia per a les comunicacions privades.

## Bones pràctiques

- Useu xifratge a nivell de canal (PSK) als canals que es connecten a MQTT
- No activeu MQTT en un node sense accés propi a internet tret que **Intermediari client MQTT** estigui activat (el node posa en cua els missatges que no pot enviar i malgasta memòria)
- Useu un servidor privat en instal·lacions sensibles
- Aneu amb compte amb el temps d'emissió quan envieu missatges per MQTT des de temes molt ocupats — cada missatge descendent consumeix temps d'emissió de la vostra xarxa local
- Penseu a activar només l'enllaç ascendent si només voleu vigilar la xarxa a distància sense injectar-hi missatges

## Resolució de problemes

### MQTT no es connecta

- **Comproveu la Wi-Fi** — el node passarel·la ha de tenir una connexió a internet activa (Wi-Fi o Ethernet). MQTT no funciona a través de l'enllaç de ràdio LoRa mateix.
- **Verifiqueu les credencials** — amb credencials incorrectes, la majoria de servidors fallen en silenci — comproveu que no hi hagi espais al final.
- **Tallafocs** — el port 1883 (MQTT) o el 8883 (MQTT amb TLS) han de ser accessibles. Algunes xarxes només permeten trànsit web (ports 80 i 443).
- **Resolució DNS** — si useu un nom de servidor personalitzat, verifiqueu que el node el pugui resoldre. Proveu directament l'adreça IP del servidor.

### Els missatges no es connecten

- **Comproveu els paràmetres d'enllaç ascendent i descendent** — si només està activat l'ascendent, els missatges van de la xarxa a MQTT però no tornen. Activeu el descendent a la passarel·la receptora.
- **Discrepància de canal** — les dues passarel·les han de compartir el mateix canal amb la mateixa PSK. Una discrepància vol dir que els missatges estan xifrats amb claus diferents i apareixen com a soroll.
- **Discrepància de tema** — les dues passarel·les han d'usar exactament el mateix tema arrel. Al servidor públic, definir una regió reescriu un tema arrel per defecte a `msh/<REGION>` (per exemple `msh/US`), així que les passarel·les de regions diferents no es troben fins que doneu a les dues el mateix tema arrel explícit. El firmware 2.8.0 i anteriors també reescriuen un tema arrel que comença per `msh` en un servidor privat.
- **Ignora MQTT està activat** — en una regió amb límit de cicle de treball, el node activa **Ignora MQTT** (configuració LoRa, **Avançat**) quan definiu la regió, i després descarta tots els paquets que li han arribat per MQTT. Desactiveu-lo als nodes receptors, no només a la passarel·la.
- **Permet MQTT està desactivat** — en un servidor públic una passarel·la només envia cap amunt els paquets d'altres nodes quan el node emissor té **Permet MQTT** (configuració LoRa, **Avançat**) activat. El vostre propi trànsit es connecta de totes maneres; el dels veïns no fins que no ho permetin.

## Temes relacionats

- [Configuració — Mòduls i administració](settings-module-admin) — referència de configuració del mòdul MQTT
- [Missatges i canals](messages-and-channels) — xifratge de canal i configuració de la PSK
- [Guia d'integració MQTT](https://meshtastic.org/docs/software/integrations/mqtt) — documentació detallada de MQTT a meshtastic.org
