---
title: Mètriques del node
parent: Guia d'usuari
nav_order: 5
last_updated: 2026-12-26
description: Taulers de telemetria per a cada node de la malla — salut del dispositiu, sensors d'entorn, qualitat de l'aire, qualitat del senyal, energia, traça de ruta i historial de posicions.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Mètriques del node

La pantalla de detall del node ofereix telemetria i mètriques completes per a cada node de la vostra xarxa mesh.

## Veure les mètriques

1. Aneu a **Nodes**.
2. Toqueu el node que voleu inspeccionar.
3. Desplaceu-vos fins a la secció **Telemetria** i busqueu la categoria que voleu — **Qualitat del senyal**, **Mètriques del dispositiu**, **Mètriques de l'entorn**, **Mètriques de qualitat de l'aire**, **Mètriques d'energia**, **Posició**, i la resta.
4. Toqueu el botó d'actualització d'una fila per demanar al node una lectura nova. El botó del gràfic al costat obre l'historial d'aquella categoria, i apareix quan el node ha informat d'aquell tipus de telemetria.

![Detall del node — dispositiu local](../../assets/screenshots/nodes_detail_local.png)

La fila **Posició** s'expandeix per mostrar les dades d'ubicació dels nodes que comparteixen el GPS:

![Contingut de posició en línia](../../assets/screenshots/nodes_position.png)

> ℹ️ **Nota:** les mètriques només estan disponibles quan el node remot les ha informat. Les mètriques s'actualitzen als intervals configurats a la telemetria de cada node.

## Mètriques del dispositiu

Informació bàsica de funcionament que informa cada node:

| Mètrica | Descripció |
|--------|-------------|
| Nivell de bateria | Percentatge de bateria actual |
| Tensió | Lectura de la tensió de la bateria |
| ChUtil | Percentatge de temps d'emissió local en ús |
| AirUtil | Percentatge de l'última hora que el node ha passat transmetent |
| Temps en funcionament | Temps des de l'últim reinici |

Les mètriques del dispositiu no tenen targetes a la pantalla de detall del node. Useu el botó del gràfic de la seva fila per obrir la pantalla de Mètriques del dispositiu, on el nivell de bateria, la tensió, ChUtil i AirUtil es dibuixen al llarg del temps i cada lectura — inclòs el temps en funcionament — es llista amb la seva marca de temps a sota. Trieu un interval de temps a la part de dalt de la pantalla, i useu la icona de desar de la barra de l'aplicació per exportar l'historial visible en CSV.

Els gràfics, les llistes i les exportacions de la telemetria cobreixen les 10.000 lectures més recents que el registre de paquets guarda per a un node. Més enllà d’això, **Tot** ho indica sota els intervals de temps.

> 💡 **Consell:** Quan una categoria mostra targetes —Entorn, Qualitat de l’aire i Energia—, manteniu premuda una targeta per copiar-ne el valor al porta-retalls. A la pantalla d’un gràfic, feu un pessic per ampliar l’eix del temps. Un tall en una línia vol dir que el node ha estat en silenci més temps del normal, i un punt és una lectura amb un tall a ambdós costats.

## Mètriques de l'entorn

Dades dels sensors ambientals (cal maquinari compatible):

| Mètrica | Exemples de sensors |
|--------|-----------------|
| Temperatura | BME280, BME680, SHT31 |
| Humitat | BME280, BME680, SHT31 |
| Pressió atmosfèrica | BME280, BMP280 |
| Resistència del gas | BME680 |
| IAQ (qualitat de l'aire) | BME680 |

Les mètriques d’entorn es representen al llarg del temps, un gràfic per unitat, apilats: la temperatura, la humitat, la pressió i cada altra lectura que informa el node tenen el seu propi gràfic, amb la unitat a l’eix Y. La humitat i la humitat del sòl van de 0 a 100%. Una unitat sense dades no té gràfic. La resistència del gas és en kΩ i està desactivada mentre el node informa de l’IAQ, que se’n deriva. Toqueu-ne el xip per mostrar-la.

L'índex **IAQ (qualitat de l'aire interior)** del BME680 és un sol valor de 0–500+ derivat de la resistència del gas, que es mostra sobre una escala de set bandes. Cada banda té un color i una etiqueta:

| IAQ | Etiqueta |
|-----|-------|
| 0–50 | Excel·lent |
| 51–100 | Bo |
| 101–150 | Lleugerament contaminat |
| 151–200 | Moderadament contaminat |
| 201–250 | Molt contaminat |
| 251–350 | Greument contaminat |
| 351 i més | Extremadament contaminat |

El gràfic de l’IAQ ombreja aquestes bandes darrere de la línia.

A la pantalla de detall d'un node, el bloc **IAQ** encapçala les lectures d'entorn. Mostra el valor amb l'etiqueta de la banda, com **120 (Lleugerament contaminat)**, en el color de la banda, amb una barra degradada que marca on cau el valor a l'escala. Toqueu-lo per obrir la llegenda.

![Llegenda de l'IAQ amb les set bandes i els seus colors](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Consell:** les mètriques d'entorn requereixen un sensor connectat al node remot. No tots els nodes informen de dades ambientals. Vegeu [Telemetria i sensors](telemetry-and-sensors) per a la llista completa de sensors compatibles.

## Mètriques de qualitat de l'aire

La qualitat de l'aire és una vista de mètriques dedicada per als nodes amb un sensor de partícules, d'índex de gasos o de CO₂. És **separada de la lectura IAQ del BME680** que apareix a Mètriques de l'entorn — l'IAQ és un índex únic derivat de la resistència del gas, mentre que la vista de Qualitat de l'aire dibuixa les mesures de partícules, VOC, NOx i CO₂.

Els índexs apareixen primer, després el CO₂, després les lectures de partícules en brut: AQI, Índex VOC, Índex NOx, CO₂, PM2.5, PM1.0, PM10.

| Mètrica | Unitat | Descripció |
|--------|------|-------------|
| AQI | Índex EPA | AQI **NowCast** de l'EPA calculat a partir de l'historial recent de PM2.5 del node, amb una etiqueta de gravetat codificada per colors i una barra degradada. Les lectures es promitgen per hora de rellotge, com ho fa l'EPA, i l'AQI es mostra mentre 2 de les últimes 3 hores de rellotge tenen una lectura. |
| Índex VOC | 1–500 | Índex VOC de Sensirion (SGP40, SGP41, SEN5x): **Normal** fins a 100, **Moderat** fins a 250, **Alt** fins a 400, **Molt alt** per sobre, amb una barra degradada |
| Índex NOx | 1–500 | Índex NOx de Sensirion (SGP41, SEN5x): **Normal** fins a 20, **Moderat** fins a 150, **Alt** fins a 300, **Molt alt** per sobre, amb una barra degradada |
| CO₂ | ppm | Concentració de diòxid de carboni |
| PM2.5 | µg/m³ | Partícules de fins a 2,5 micres |
| PM1.0 | µg/m³ | Partícules de fins a 1,0 micres |
| PM10 | µg/m³ | Partícules de fins a 10 micres |
| Temperatura del CO₂ | °C / °F | Temperatura que informa el propi sensor de CO₂ (p. ex. SCD4x) |
| Humitat del CO₂ | % | Humitat relativa que informa el sensor de CO₂ |

Les lectures de CO₂ estan codificades per colors segons la gravetat, perquè pugueu llegir la qualitat de l’aire d’una ullada. El mode fosc usa tons més clars dels mateixos colors:

| Banda | Rang de CO₂ (ppm) | Color |
|------|-----------------|-------|
| Bo | < 1000 | Verd |
| Carregat | < 2000 | Ambre |
| Dolent | < 5000 | Taronja |
| Insalubre | < 30000 | Vermell |
| Evacuar | ≥ 30000 | Vermell fosc |

![Lectures de qualitat de l'aire amb la gravetat del CO₂ codificada per colors](../../assets/screenshots/node-metrics_air_quality.png)

La fila **Mètriques de qualitat de l'aire** sempre apareix a la pantalla de detall del node; el seu botó de gràfic apareix quan el node ha informat de telemetria de qualitat de l'aire. Des de la vista de Qualitat de l'aire podeu:

- Seleccionar un **interval de temps** per als gràfics. Les lectures de partícules comparteixen un eix escalat de manera que les lectures de zero es continuen veient, i el CO₂ té el seu propi eix a la dreta perquè no les aplani.
- Filtreu amb **xips de mètriques**: només es mostren les mètriques que tenen dades. Mentre el registre té un AQI, el gràfic comença amb els índexs i el CO₂, i les lectures de partícules queden fora del gràfic i de les entrades del registre que tenen un AQI. Amb AQI, VOC, NOx o CO₂ representats sols, les seves bandes de gravetat ombregen el fons. Un xip que activeu o desactiveu es queda així la propera vegada que obriu la vista; els xips de llegenda del gràfic d’Entorn funcionen de la mateixa manera.
- Tocar el bloc **AQI**, **Índex VOC** o **Índex NOx** de la pantalla de detall del node per obrir-ne la llegenda.
- **Actualitza / demana** la telemetria de qualitat de l'aire més recent.
- **Exporta a CSV** per analitzar-la en un full de càlcul.

Vegeu [Telemetria i sensors](telemetry-and-sensors) per al maquinari de qualitat de l'aire compatible.

## Qualitat del senyal

Informació de qualitat del senyal del ràdio:

| Mètrica | Descripció |
|--------|-------------|
| SNR | Relació senyal-soroll (com més alta, millor) |
| RSSI | Indicador de potència del senyal rebut (més a prop de 0, millor) |
| Nivell de soroll | Soroll de RF de fons local en dBm (més negatiu, més silenciós) |

### Referència de la qualitat del senyal

La qualitat del senyal es valora a partir del **SNR en relació amb el llindar de desmodulació del preajust actiu del modem LoRa**, no a partir de llindars fixos — un mateix SNR significa coses diferents en preajustos diferents (per exemple, −16 dB es valora com a Bo a Long Fast però com a Cap a Short Fast). Quan hi ha disponibles tant el RSSI com una lectura del nivell de soroll, l'aplicació també valora la diferència entre tots dos respecte del límit del preajust i usa la valoració pitjor. Si no, el RSSI només és informatiu. A la taula, *límit* és el límit de SNR del preajust.

| Qualitat | Criteri |
|---------|----------|
| Bo | SNR per sobre del límit del preajust |
| Regular | menys de 5,5 dB per sota del límit |
| Dolent | de 5,5 dB a 7,5 dB per sota del límit |
| Cap | més de 7,5 dB per sota del límit |

Vegeu [Com s'entén el mesurador de senyal](signal-meter) per a l'explicació completa.

Les estadístiques locals del node connectat també es mostren a Qualitat del senyal quan hi són. Aquests registres inclouen el nivell de soroll de fons, els comptadors de trànsit, els comptadors de repetició, el nombre de nodes en línia i el temps d’activitat. El gràfic del nivell de soroll usa una línia de referència discontínua a −85 dBm per ajudar a identificar un entorn de RF saturat. Quan es representa el SNR, les línies etiquetades marquen on comencen les valoracions Bona, Acceptable i Dolenta per al vostre preajust de LoRa.

- **Sol·licita** — demana al node connectat un informe nou de telemetria d'Estadístiques locals
- **Esborra** — elimina els registres d'Estadístiques locals d'aquell node
- **Desa** — exporta l'historial visible d'Estadístiques locals en CSV

## Mètriques d'energia

Telemetria de gestió d'energia (cal un sensor INA o maquinari compatible):

| Mètrica | Descripció |
|--------|-------------|
| Tensió | Lectura de tensió per canal |
| Corrent | Consum per canal, en mil·liamperes |

La pantalla de detall del node mostra una targeta per a cada canal que ha informat dades, fins a vuit, sota el nom que heu donat al canal o **Canal** *N*. Un canal que només ha informat de tensió o només de corrent mostra només aquella lectura. El botó de gràfic de la fila **Mètriques d'energia** obre la pantalla de gràfics. Mostra un xip per a cada canal que ha informat dades, fins a vuit, i dibuixa el que seleccioneu. Useu el camp d'etiqueta sota els xips per donar a un canal un nom propi, com Solar o Bateria. L'aplicació no deriva una xifra de watts a partir de la tensió i el corrent.

## Traça de ruta

La traça de ruta mostra el camí que segueix un missatge per la xarxa mesh:

1. A la secció **Telemetria** de la pantalla de detall del node, toqueu el botó d'actualització de la fila **Traça de ruta**. No podeu fer una traça de ruta del vostre propi node. L'aplicació envia com a màxim una traça de ruta cada 10 segons, a qualsevol node, i **Traça la ruta** del menú de mantenir premut de la llista de nodes comparteix aquesta pausa.
2. L'aplicació envia una sol·licitud de traça de ruta al node de destinació. La sol·licitud diu **Esperant resposta** a l'historial fins que es resol.
3. Els resultats mostren cada salt amb el seu SNR.

El cercle del botó de traça de ruta mostra els segons que falten fins que es permet una altra sol·licitud, i la **Traça la ruta** de la llista de nodes diu **Traça la ruta d'aquí a** *N* **s** durant la mateixa espera.

### Llegir els resultats de la traça de ruta

Una traça de ruta és un viatge d'anada i tornada, així que cada resultat desat porta un nombre de salts en cada direcció, **Salts d'anada** i **Salts de tornada**, més el temps de **Viatge complet** en segons. Un resultat marcat com a **Directe** ha arribat al destí sense cap repetidor pel mig. Toqueu un resultat per llegir la ruta traçada cap al destí i la ruta traçada de tornada cap a vosaltres, amb el SNR de cada salt. Aquesta vista ofereix **Veure al mapa**, que dibuixa el mateix camí amb la ruta cap al destí contínua i la ruta de tornada a vosaltres discontínua, sempre que els nodes d'inici i de destí hagin compartit una posició.

Un repetidor que no es va registrar a la ruta apareix com a **Salt desconegut**, i un repetidor del qual el vostre node no té cap registre apareix amb el seu ID de node, com `!a1b2c3d4`. Un salt el node del qual es va escoltar per última vegada per MQTT està marcat com a `(MQTT)`.

L'historial també guarda les traces de ruta que aquesta aplicació no ha sol·licitat:

- **Observada** marca una resposta d'aquest node a una sol·licitud feta des d'un altre lloc, com una que s'ha iniciat des de la pantalla del vostre propi node. Té recomptes de salts però no temps de viatge complet, i els seus punts al gràfic són anells buits.
- **Traçada per** *node* marca una traça de ruta que aquell node ha fet fins al vostre. Mostra la ruta d'entrada amb el SNR de cada salt, però no la ruta de tornada, ni el temps de viatge complet, ni el mapa, i no apareix al gràfic.

Un resultat marcat com a **Sense resposta** vol dir que el destí no ha respost en dos minuts, o que la xarxa ha informat que la sol·licitud no es podia entregar. El destí pot estar fora d'abast, adormit o configurat per no respondre. Espereu que acabi la pausa de 10 segons i torneu-ho a provar; si continua fallant, envieu primer un missatge directe per confirmar que el node és accessible.

Un resultat marcat com a **Límit de freqüència** vol dir que el vostre node ha rebutjat la sol·licitud perquè envia una traça de ruta cada 10 segons. Espereu la pausa i torneu-ho a provar.

## Registre de posicions

El botó de gràfic de la fila **Posició** obre l'historial de posicions del node: el seu recorregut en un mapa, i una llista de cada informe de posició amb la latitud, la longitud, els satèl·lits visibles, l'altitud, la velocitat, el rumb i la marca de temps. Des de la barra de l'aplicació podeu:

- **Exporta GPX** per desar el recorregut com a fitxer GPX. Els informes sense fix GPS queden fora.
- Desar la llista en CSV.
- **Esborra** el recorregut registrat, després d'una confirmació. No es pot desfer.
- Demanar a un node remot una posició nova.

## Informació de veïns

Mostra quins nodes pot escoltar directament un node determinat, cosa útil per entendre la topologia de la xarxa mesh. La fila **Informació de veïns** apareix quan la llista de veïns d'aquell node ha arribat a l'aplicació, o mentre el mòdul està activat per al vostre node connectat. El seu registre mostra el recompte de veïns i el SNR mitjà de cada informe, i llista cada informe i cada sol·licitud que no ha tingut resposta. Vegeu [Descobriment de la xarxa local](discovery#informació-de-veïns) per activar el mòdul.

## Mètriques de l'amfitrió

Els nodes que executen MT_SW en un host Linux, com una Raspberry Pi, informen de la salut del propi host: memòria lliure, espai de disc lliure, mitjanes de càrrega d’un, cinc i quinze minuts, i quant de temps fa que el host està en marxa. La barra de càrrega és plena a una càrrega de 1,00. La fila **Mètriques del host** sempre apareix a la llista; el seu botó de gràfic apareix quan un node les ha informat.

## Mètriques PAX

Un node que executa el mòdul de comptador PAX informa de quants dispositius Wi-Fi i Bluetooth ha vist a prop, com a estimació de la mida de la multitud, i dibuixa els dos recomptes juntament amb el seu total. La fila **Mètriques PAX** sempre apareix; el seu botó de gràfic apareix quan un node les ha informat. Els recomptes són de dispositius, no de persones.

## Temes relacionats

- [Nodes](nodes) — llista de nodes, filtrat i ordenació
- [Telemetria i sensors](telemetry-and-sensors) — sensors compatibles i configuració
- [Mesurador de senyal](signal-meter) — com es calcula la qualitat del senyal a partir del SNR i el RSSI
- [Descobriment de la xarxa local](discovery) — detalls de la traça de ruta i informació de veïns
- [Unitats i configuració regional](units-and-locale) — formats de visualització de temperatura, distància i velocitat
