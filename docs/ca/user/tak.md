---
title: Integració amb TAK
parent: Guia d'usuari
nav_order: 10
last_updated: 2026-11-15
description: Interoperabilitat amb ATAK i WinTAK — compartició de posicions CoT, rols TAK i configuració del connector.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# Integració amb TAK

MT_SW s'integra amb l'ecosistema del Team Awareness Kit (TAK), i permet la interoperabilitat entre els nodes de la xarxa mesh i les aplicacions TAK com ATAK i WinTAK.

## Visió general

El mòdul TAK permet als nodes de la xarxa mesh:
- Compartir dades de posició en format CoT (Cursor on Target) compatible amb TAK
- Aparèixer com a membres de l'equip en els mapes de TAK
- Rebre missatges PLI (Informació de localització de la posició) de TAK

## Configuració

### Requisits previs

- ATAK (Android Team Awareness Kit), iTAK o WinTAK instal·lat
- El vostre **Rol del dispositiu** (Configuració del dispositiu) definit a **TAK** o **Rastrejador TAK** — això és el que fa que el mòdul TAK aparegui a la Configuració dels mòduls
- Firmware 2.8.0 o posterior al node. El firmware anterior accepta una escriptura de configuració TAK i mai no la desa, així que l'aplicació amaga l'entrada del mòdul TAK per sota d'aquesta versió encara que el rol estigui ben definit. Vegeu [Actualitzacions del firmware](firmware)

> ⚠️ **Avís:** l'antic **connector d'ATAK** ja no forma part d'aquest camí i no pot
> funcionar. Feia de pont mitjançant l'API AIDL entre processos, que es va eliminar a l'aplicació 2.8.0; el servei
> de malla només s'executa dins del propi procés. No l'instal·leu. La interoperabilitat es fa pel servidor TAK local
> de l'aplicació i pel Convertidor de malla a CoT, tots dos descrits a les seccions següents, amb l'ATAK original al mateix telèfon o el WinTAK al mateix ordinador.

### Configuració

Aneu a **Configuració → Configuració dels mòduls → TAK (ATAK)**. Els paràmetres del mòdul són la vostra identitat TAK —
no hi ha un interruptor d'activació separat aquí, perquè el paràmetre **Rol del dispositiu** de la Configuració del dispositiu
és el que activa TAK. El vostre node emet aquesta identitat, que apareix als mapes de TAK.

| Paràmetre | Descripció | Per defecte |
|---------|-------------|---------|
| Rol | El vostre rol operatiu dins de l'equip: Membre de l'equip, Líder d'equip, Quarter general, Franctirador, Metge, Observador avançat, RTO, o K9 | Per defecte (Membre de l'equip) |
| Equip | El color del vostre equip al mapa de TAK, un dels 14 colors estàndard d'equip de TAK, com Blau, Vermell, Cian o Verd | Per defecte (Cian) |

El vostre indicatiu de TAK no és un paràmetre separat. El firmware usa el nom llarg del vostre node.

Els colors d'equip són els colors estàndard de TAK, així que coordineu-vos amb el vostre equip de TAK per usar assignacions d'equip coherents.

### Servidor TAK local

L'aplicació també pot executar un **servidor TAK local** perquè ATAK al **mateix telèfon**, WinTAK al mateix ordinador amb l'aplicació d'escriptori, o ATAK/iTAK al mateix iPhone o iPad puguin connectar-s'hi directament sense un servidor TAK remot. El servidor només s'enllaça a localhost (`127.0.0.1:8089`) i usa TLS amb autenticació mutua de certificats (mTLS), així que no és accessible des d'altres dispositius de la xarxa.

Obriu **Configuració → Avançat → Servidor TAK**. Són paràmetres de l'aplicació desats en aquest telèfon, per això estan al costat d'**Actualització del firmware** i del **Panell de depuració** i no sota la configuració del mòdul TAK — i per això no necessiten ni un rol TAK ni firmware 2.8.0. A Android 17 i posteriors, activar el servidor demana el permís de xarxa local que necessita per obrir el seu socket, i explica primer el motiu si ho heu rebutjat una vegada. Si Android no tornarà a preguntar, l'aplicació desactiva el servidor i us ofereix obrir la configuració de l'aplicació:

![Paràmetres del servidor TAK local amb l'interruptor d'activació i l'opció d'exportació](../../assets/screenshots/tak_server_enabled.png)

- **Activa el servidor TAK local** — inicia el servidor mTLS només de loopback al port **8089** per a connexions d'ATAK des del mateix dispositiu. **Convertidor de malla a CoT**, **Canal de malla TAK**, **Exporta** i **Regenera els certificats** només apareixen mentre està activat.
- **Estat** — sota l'interruptor: *Apagat*, *S'està iniciant el servidor TAK*, *Escoltant a 127.0.0.1:8089 — esperant ATAK*, el nombre de connexions de clients locals, *El servidor TAK no s'està executant*, o *No s'ha pogut iniciar el servidor TAK. Apagueu-lo i engegueu-lo per tornar-ho a provar.* Si un client és rebutjat perquè el seu certificat no pertany a aquesta instal·lació, apareix un avís sota l'estat; torneu a exportar el paquet de dades i importeu-lo a ATAK.
- **Convertidor de malla a CoT** — desactivat per defecte. Amb el servidor en marxa, això sintetitza un contacte CoT per a cada node de la vostra base de dades de nodes, de manera que els nodes normals de la xarxa mesh apareixen al mapa d'ATAK com a contactes. **Això és el que va substituir la visibilitat de nodes de l'antic connector** — sense això, només apareixen els nodes amb rol TAK. Quan el node connectat executa un firmware anterior a 2.8.0 i l'interruptor està activat, un avís sota ell indica que només la ubicació i els missatges de xat es connecten amb ATAK.
- **Canal de malla TAK** — tria per quin canal de malla s'envia el trànsit TAK de sortida (per defecte: el canal principal, índex 0). El trànsit TAK entrant s'accepta de qualsevol canal. Coincideix amb el paràmetre equivalent de l'iOS i de l'antic connector d'ATAK.
- **Exporta el paquet de dades TAK** — genera un paquet de dades `.zip` que ATAK pot importar per connectar-se a aquest servidor. La icona de compartir de la barra superior fa el mateix. Els certificats del paquet són exclusius d'aquesta instal·lació.
- **Regenera els certificats** — emet una nova identitat de servidor i de client després de confirmar. Tots els paquets que heu exportat abans deixen de funcionar, així que torneu a exportar-lo i importeu-lo de nou a ATAK.
## Rols TAK

Els nodes configurats amb rols relacionats amb TAK es comporten de manera diferent dels clients estàndard:

| Rol | Descripció |
|------|-------------|
| **TAK** | Per a un node aparellat amb un dispositiu ATAK. Desactiva moltes emissions rutinàries per afavorir el flux de paquets CoT. |
| **Rastrejador TAK** | Emet PLI de TAK automàticament, a l'interval definit per la configuració de posició, i desactiva moltes emissions rutinàries. Adequat per a balises de posició sense vigilància, com vehicles i equips. |

> 💡 **Consell:** useu **Rastrejador TAK** per als dispositius que només han d'informar de la posició (per exemple, un node muntat en un vehicle). Useu **TAK** per als dispositius on els usuaris participen activament en les operacions de TAK.

### Format CoT (Cursor on Target)

Els missatges de TAK usen el format XML Cursor on Target — un estàndard militar per compartir dades de consciència situacional. MT_SW converteix els seus missatges protobuf interns a format CoT quan connecta amb sistemes TAK, així que no cal cap conversió de format manual.

## Format de transmissió (V1 / V2)

MT_SW admet dos formats de transmissió de TAK, que es trien automàticament segons el firmware del node connectat — no cal cap configuració manual:

| Format | Compatibilitat | Característiques |
|--------|--------------|----------|
| V1 (antic) | Firmware 2.7.x i anteriors | Codificació protobuf directa al port 72. Admet només la compartició de posició (PLI) i el xat (GeoChat) — les formes, marcadors, rutes i altres esdeveniments CoT amb tipus s'eliminen |
| V2 (actual) | Firmware 2.8.0+ | Codificació compacta comprimida amb zstd al port 78. Afegeix els tipus CoT de formes, marcadors, rutes, aeronaus, casevac, emergència i tasca, a més de tot el que admet V1 |

Un node encara retransmet els paquets V1 antics de nodes més vells encara que ell mateix executi V2, així que les xarxes mesh amb firmware mixt continuen funcionant.

## Ús amb ATAK

Un cop configurat:
- els nodes de la xarxa mesh apareixen com a marcadors al mapa d'ATAK amb etiquetes d'indicatiu
- els missatges de xat poden fer de pont entre la xarxa mesh i les xarxes TAK
- les actualitzacions de posició circulen en les dues direccions entre MT_SW i TAK
- els nodes Rastrejador TAK emeten PLI automàticament — les seves posicions apareixen als mapes d'ATAK sense cap configuració a ATAK
- A Android, les rutes rebudes de la xarxa mesh es desen també com a paquet de dades (`.zip`) a **Descàrregues**; importeu-lo a ATAK per afegir la ruta. Una ruta que l'emissor ha hagut d'escurçar es desa amb «(incomplete)» al nom, i una ruta amb un punt fora de coordenades vàlides o amb més de 64 punts no es desa. Una actualització de la mateixa ruta sobreescriu el seu fitxer en lloc d'afegir una còpia. Després de reinstal·lar l'aplicació, la primera actualització d'una ruta desa una còpia amb un altre nom, i les actualitzacions posteriors sobreescriuen aquesta. A Android 9 i anteriors el fitxer va a la carpeta pròpia de l'aplicació dins de `Android/data`. L'aplicació d'escriptori no desa fitxers de ruta

> ℹ️ **Nota:** la integració amb TAK requereix rols de node específics. Els nodes client estàndard no participen automàticament en les operacions de TAK — tot i que amb el **Convertidor de malla a CoT** activat encara apareixen al mapa d'ATAK com a contactes.

## Resolució de problemes

| Problema | Causa | Solució |
|---------|-------|----------|
| El node no apareix al mapa d'ATAK | Paràmetre de Rol del dispositiu incorrecte, o Convertidor de malla a CoT desactivat | Definiu el **Rol del dispositiu** del node a TAK o Rastrejador TAK. Perquè els nodes normals (sense rol TAK) apareguin, activeu també el **Convertidor de malla a CoT** a **Configuració → Avançat → Servidor TAK** |
| Les actualitzacions de posició estan desfasades | S'ha perdut la posició GPS o l'interval és massa llarg | Comproveu l'estat del GPS; reduïu l'interval d'emissió de la posició a la Configuració de posició |
| ATAK mostra «desconnectat» | El servidor TAK local està apagat, o ATAK apunta a un altre lloc | Comproveu que **Activa el servidor TAK local** estigui activat, i que ATAK es connecta a `127.0.0.1:8089` — torneu a importar el paquet de dades exportat si no esteu segurs |
| Les formes, marcadors o rutes no fan de pont | El node emissor està en V1 antic (firmware 2.7.x o anterior) | Actualitzeu el firmware del node emissor a 2.8.0+ per al format de transmissió V2 |
| Les dades CoT no circulen | Discrepància de canal | Tots els nodes TAK han d'estar al mateix canal amb un xifratge coincident |

## Consideracions de seguretat

> 🔒 **Privacitat:** les dades de TAK comparteixen la vostra posició i la informació de l'indicatiu. El mòdul TAK respecta
> el mateix xifratge de canal que els altres missatges de la xarxa mesh — en entorns sensibles, useu un
> canal amb una clau no per defecte.

## Temes relacionats

- [Configuració — Mòduls i administració](settings-module-admin) — configuració del mòdul TAK
- [Nodes](nodes) — els rols TAK i Rastrejador TAK a la llista de nodes
- [Mapa i punts de ruta](map-and-waypoints) — posicions dels nodes al mapa
