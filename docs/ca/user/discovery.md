---
title: Descobriment de la xarxa local
parent: Guia d'usuari
nav_order: 12
last_updated: 2026-11-20
description: Exploreu la vostra xarxa mesh — l'escàner de descobriment de la xarxa local, els camins de la traça de ruta, els mapes de veïns i les eines de descobriment de nodes.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Descobriment de la xarxa local

Les eines de descobriment us ajuden a entendre **com** està connectada la vostra xarxa mesh — quins nodes s'escolten entre ells, quins camins segueixen els missatges, i on hi ha colls d'ampolla o enllaços febles.

L'aplicació ofereix dos enfocaments complementaris:

- **Descobriment de la xarxa local (Escàner)** — un mode automàtic que fa passar el vostre node connectat per diferents preajustos LoRa, escolta a cadascun, i classifica quin preajust funciona millor a la vostra ubicació.
- **Exploració manual** — traça de ruta, Informació de veïns i la llista de nodes, que podeu usar en qualsevol moment per investigar camins específics i la topologia.

## Descobriment de la xarxa local (Escàner)

El descobriment de la xarxa local és un mode d'escaneig dedicat que us ajuda a trobar el millor preajust del modem LoRa per a la vostra ubicació i a veure quins nodes estan actius a cada preajust. Fa passar el vostre node connectat per un o més preajustos que trieu, s'hi està una estona — escolta durant un temps fixat — per recollir paquets, i després analitza i classifica els resultats.

Connecteu el vostre node, i després obriu **Configuració → Avançat → Descobriment de la xarxa local**. A Android, la secció **Avançat** només apareix per a un node connectat localment, mai per administració remota, i queda en gris fins que l'aplicació acaba de llegir la configuració del node. En un dispositiu gestionat, les seves entrades estan desactivades, excepte el **Panell de depuració**, que llegeix els registres locals de l'aplicació i continua disponible. A l'escriptori, el descobriment de la xarxa local té entrada pròpia a la pantalla de Configuració, sense cap restricció d'aquest tipus.

El descobriment canvia els paràmetres LoRa del vostre node mentre escaneja, i després restaura la vostra configuració original quan acaba.

Cada preajust s'escaneja a la xarxa mesh pública: la franja de freqüència per defecte d'aquell preajust, descodificada amb el canal públic per defecte. Si el vostre node usa una franja de freqüència personalitzada, l'escaneig usa la franja per defecte i torna a posar la vostra franja en acabar. Si el vostre canal principal té un nom o una clau personalitzats, l'escaneig el canvia al canal públic per defecte abans del primer canvi de preajust, i restaura el vostre canal quan acaba l'escaneig, tant si s'acaba com si l'atureu o si falla. Els canvis de canal no reinicien el node, així que això passa de seguida a l'inici i al final de l'escaneig.

### Preparar un escaneig

Abans de començar, configureu aquests controls:

| Control | Descripció |
|---------|-------------|
| **Preajustos LoRa** | Seleccioneu un o més preajustos per escanejar. El descobriment s'està en cada preajust seleccionat per torn. |
| **Temps d'escolta** | Temps d'escolta a cada preajust. Trieu entre 1, 5, 15, 30, 45, 60, 90, 120 o 180 minuts. Els temps d'escolta més llargs recullen més paquets i donen una imatge més clara, però triguen més. |
| **Manté la pantalla encesa** | Manté la pantalla encesa durant l'escaneig. L'escaneig en si manté un bloqueig de CPU durant tota la seva execució i publica una notificació **S'estan escanejant els preajustos LoRa…**, de manera que continua recollint dades amb la pantalla apagada o l'aplicació en segon pla. |

El botó **Inicia l'escaneig** es queda desactivat — amb una explicació del motiu — fins que l'escaneig pot executar-se. Motius habituals pels quals està desactivat:

- El node **no està connectat**.
- **No s'ha seleccionat cap preajust** per escanejar.
- El preajust seleccionat usa **2,4 GHz**, que el vostre maquinari no admet.

### Progrés en directe

Mentre un escaneig s'executa, el descobriment mostra la seva etapa actual:

| Etapa | Què passa |
|-------|------------------|
| **Preparant l'escaneig** | Es desa la vostra configuració LoRa actual i el canal principal, i es prepara l'escaneig. |
| **Canviant a \<preajust\>** | Es canvia el node al següent preajust a provar. |
| **Reconnectant a \<preajust\>** | Es restableix la connexió després del canvi de preajust. |
| **Escoltant a \<preajust\>** | S'escolta el preajust actual per recollir paquets, amb una compte enrere fins al següent pas. |
| **Analitzant els resultats** | Es processen els paquets recollits i es classifiquen els preajustos. |
| **Restaurant el preajust d'origen** | Es torna a posar la vostra configuració LoRa original. |
| **Cancel·lant l'escaneig** | Heu tocat **Atura l'escaneig**; els resultats parcials es desen abans de restaurar el preajust original. |
| **L'escaneig ha fallat: \<motiu\>** | L'escaneig no ha pogut continuar — sovint perquè el node no ha tornat en un minut després d'un canvi de preajust. Els resultats recollits fins ara es desen, i el preajust original es restaura automàticament. |

![Compte enrere d'escolta que mostra el temps restant al preajust actual](../../assets/screenshots/discovery_dwell_progress.png)

Si un escaneig s'interromp — es tanca l'aplicació, o el node desapareix — l'aplicació restaura el vostre preajust original i el canal principal la pròxima vegada que es torni a connectar a aquell node, i us ho indica. Torneu a connectar el mateix node perquè això passi; fins que no ho feu, el node es queda en el preajust i canal en què l'hagi deixat l'escaneig.

### Llegir els resultats

Quan l'escaneig acaba, el descobriment presenta una targeta de resultat per preajust per a cada preajust provat, més un resum general.

![Targeta de resultat per preajust amb la classificació i les mètriques recollides](../../assets/screenshots/discovery_preset_result.png)

Les mètriques inclouen:

| Mètrica | Què us diu |
|--------|-------------------|
| Salut de RF | Qualitat general de l'entorn de ràdio en aquell preajust. |
| Utilització del canal | Com de ocupat estava l'espai aeri durant l'escolta. |
| Temps d'emissió | Temps de transmissió observat. |
| Nodes directes i retransmesos | Quants nodes de la xarxa s'han escoltat directament i quants per un repetidor. |
| Paquets dolents / duplicats | Recompte de paquets corruptes i repetits, que indica congestió o interferències. |

Funcions addicionals disponibles des dels resultats:

- **Historial d'escaneigs** — sessions desades que podeu revisar; veure o eliminar escaneigs anteriors.
- **Mapa del descobriment** — un mapa dels nodes trobats durant l'escaneig.
- **Exportació de l'informe** — exporta un informe en PDF a Android, o en text a les altres plataformes.

A les compilacions de **Google Play**, el descobriment pot generar un resum d'IA al dispositiu (Gemini Nano) dels vostres resultats. Les compilacions FOSS sempre usen el resum algorítmic, perquè aquesta variant no inclou la dependència propietària de ML Kit, així que totes les compilacions donen una interpretació llegible de l'escaneig.

## Balisa de malla

La Balisa de malla permet als nodes convidar altres a unir-se a la seva xarxa mesh. Un node que fa de balisa emet periòdicament una invitació — opcionalment anunciant un canal, una regió i un preajust del modem — que els nodes propers poden escoltar fins i tot abans de compartir una configuració.

Configureu-la a **Configuració → Configuració dels mòduls → Balisa de malla**. L'entrada només apareix als nodes que executen firmware 2.8.0 o posterior. Una fila **Regió** de només lectura a la part de dalt de la pantalla mostra la regió que anuncia la balisa: aquella regió, i el preajust, sempre són els que usa el propi node, així que una balisa no pot convidar ningú a una configuració que el vostre node no executa.

- **Escolta les balises** — rep les invitacions que emeten altres nodes.
- **Emet una balisa** — anuncia periòdicament aquesta xarxa mesh als nodes propers, amb un **Missatge** opcional de fins a 60 bytes, un **Interval d'emissió** triat entre intervals fixos d'1 hora a 72 hores, i un **Canal ofert** triat entre els canals del vostre node. El canal ofert és obligatori, i per defecte és el vostre canal principal. Per administració remota, el selector només ofereix el canal principal.
- **Destinacions de la balisa** — on transmet la balisa realment. La llista sempre té almenys una fila: la primera és la pròpia emissió de la balisa, no una d'addicional. Cada fila tria un **Canal** i un **Preajust de transmissió**. **Afegeix destinació** n'afegeix una fila, i **Elimina destinació** n'esborra una — eliminar l'última fila la substitueix per una de nova per defecte en lloc de buidar la llista.

Dues condicions bloquegen la configuració de la balisa:

- **El node no té cap regió definida.** La pantalla només mostra *Definiu la regió del vostre dispositiu abans de configurar una balisa.* Definiu la regió a **Configuració → LoRa** primer.
- **El node usa paràmetres LoRa personalitzats.** Una balisa anuncia un preajust del modem perquè altres s'hi uneixin, així que un node amb **Usa un preajust** desactivat no té cap preajust estàndard per oferir. En aquest estat, **Emet una balisa** es pot desactivar però no activar, i els paràmetres d'emissió són de només lectura. Escoltar balises no es veu afectat.

Les invitacions rebudes apareixen com a targetes **Invitacions de malla** a la pantalla de Descobriment. Cada targeta mostra el missatge del remitent, a més del canal ofert, la regió, el preajust i la qualitat del senyal, amb aquestes accions:

- **Uneix-te** — canvia al canal i preajust ofert (torna a sintonitzar el node i el reinicia). Quan l'oferta coincideix amb la vostra franja de freqüència actual, una acció **Afegeix el canal** l'afegeix sense reiniciar.
- **Descobreix** — inicia un escaneig de descobriment amb el preajust ofert perquè pugueu explorar aquella xarxa mesh abans d'unir-vos-hi (només es mostra quan la balisa ofereix un preajust).
- **Descarta** — ignora la invitació.

Els canals anunciats per les balises també apareixen a la configuració de l'escaneig com a **Canals de balisa** — seleccioneu-ne un per incloure'l com a destinació de l'escaneig.

Una invitació a una xarxa mesh on el vostre node ja és es suprimeix: sense targeta, sense notificació i sense entrada a **Canals de balisa**. Un canal només conta com un que ja teniu quan tant el seu nom com la seva clau coincideixen amb un canal del vostre node — el mateix nom amb una clau diferent és una altra xarxa mesh, així que aquella invitació encara us arriba.

## Exploració manual

Les eines següents estan disponibles en qualsevol moment des de les pantalles de la llista de nodes i del detall del node. Useu-les per investigar camins específics i construir una imatge de la topologia, al costat d'un escaneig complet o en lloc d'un.

### Traça de ruta

La traça de ruta revela el camí exacte que segueix un missatge des del vostre node fins a qualsevol altre node de la xarxa mesh, cosa que la converteix en la primera eina a usar quan depureu problemes de connectivitat.

#### Fer una traça de ruta

1. Aneu a **Nodes** i toqueu el node que voleu rastrejar.
2. A la pantalla de detall del node, busqueu **Traça de ruta** a la secció **Telemetria** i toqueu el seu botó de sol·licitud. Quan arriba un resultat, un segon botó a la mateixa fila obre el registre de la traça de ruta, on es llisten tots els salts amb la seva qualitat del senyal.

#### Llegir els resultats

Un resultat de traça de ruta es veu així:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Cada línia `⇊` entre dos nodes és un salt de retransmissió, i el SNR d'aquella línia és la qualitat només d'aquell tram. L'aplicació el colorea segons el llindar de desmodulació del preajust en ús, no segons un número fix: verd per sobre del llindar, groc a menys de 5,5 dB per sota, taronja a menys de 7,5 dB, i vermell més enllà. El llindar és −7,5 dB a Short Fast i millora 2,5 dB per cada pas de factor d'expansió, així que és −17,5 dB a Long Fast — el mateix SNR es llegeix de manera diferent en preajustos diferents. Vegeu [Mesurador de senyal](signal-meter). Una sol·licitud que també rep una resposta afegeix un segon bloc sota **Ruta traçada de tornada cap a nosaltres:**.

| Què cal mirar | Què significa |
|------------------|---------------|
| Tots els salts mostren un SNR bo (verd) | Camí saludable — els missatges circulen de manera fiable |
| Un salt mostra un SNR dolent (taronja o vermell) | Enllaç feble — aquest tram de repetidor és fràgil |
| Molts salts (4 o més) | Camí llarg — considereu recol·locar un node per acurtar-lo |
| Camí diferent en repetir | La xarxa s'adapta — hi ha diverses rutes, senyal de redundància |

Feu la traça de ruta diverses vegades durant uns minuts, esperant els 10 segons de pausa entre sol·licituds. Si el camí canvia, la vostra xarxa té rutes redundants, senyal d'una xarxa ben connectada. Un repetidor que no es va registrar a la ruta apareix com a **Salt desconegut**.

#### Resolució de problemes amb la traça de ruta

- **Sense resposta** — la traça de ruta no ha rebut res. El node de destinació pot estar fora de línia, fora d'abast o en un canal diferent. Comproveu que els dos nodes comparteixen almenys un canal amb la mateixa clau de xifratge.
- **Límit de freqüència** — el vostre node ha rebutjat la sol·licitud perquè envia una traça de ruta cada 10 segons. L'anell del botó de traça de ruta fa la compte enrere fins que se'n permet una altra.
- **La traça de ruta s'esgota** — el camí pot ser massa llarg (supera el límit de salts) o un node repetidor està congestionat. Proveu d'augmentar el límit de salts a **Configuració → LoRa**.
- **No es pot mostrar el mapa de la traça de ruta perquè el node d'inici o de destinació no té informació de posició** — el camí s'ha rastrejat, però un dels extrems mai no ha compartit una posició.
- **Camins asimètrics** — una traça de ruta de A→B pot seguir un camí diferent que la de B→A. És normal — la propagació de ràdio no sempre és simètrica.

### Informació de veïns

El mòdul Informació de veïns permet que cada node emeti una llista dels nodes que pot **escoltar directament** (un salt). Quan diversos nodes comparteixen les seves llistes de veïns, podeu reconstruir un mapa de topologia de tota la xarxa mesh.

#### Activar la informació de veïns

1. Aneu a **Configuració → Configuració dels mòduls → Informació de veïns**.
2. Activeu el mòdul.
3. Definiu **Interval d'actualització**. L'aplicació accepta el que escriviu; el firmware aplica el seu propi mínim i restableix un valor per sota d'aquest.
4. Activeu **Transmet per LoRa**. Sense això, la vostra llista de veïns només va a MQTT i a aquesta aplicació, mai per l'aire.

Quan està activat i transmetent per LoRa, el vostre node emet periòdicament la seva llista de veïns. Altres nodes amb la Informació de veïns activada fan el mateix.

#### Veure les dades de veïns

- Obriu la pantalla de detall d'un node i busqueu **Informació de veïns** a la secció **Telemetria**. La fila apareix quan l'aplicació ha rebut la llista de veïns d'aquell node, o mentre el mòdul Informació de veïns està activat per al vostre node connectat. El seu botó de sol·licitud demana al node una llista nova, i només apareix mentre el vostre node connectat té el mòdul activat, perquè el firmware descarta la informació de veïns d'un node que l'ha desactivat. El seu botó de registre obre el [registre d'Informació de veïns](node-metrics#informació-de-veïns) del node.
- Cada entrada de veí mostra el node que s'ha escoltat directament i la seva qualitat del senyal.
- Combineu les dades de veïns de diversos nodes per entendre la topologia completa de la xarxa mesh.

> ℹ️ **Nota:** la Informació de veïns augmenta l'ús del temps d'emissió perquè cada node activat emet periòdicament la seva llista de veïns. El firmware no accepta un interval més curt de 14400 segons (4 hores) per aquest motiu; a les xarxes mesh ocupades, deixeu-lo al valor per defecte de 21600 segons o augmenteu-lo encara més.

### La llista de nodes com a eina de descobriment

El filtrat i l'ordenació de la llista de nodes la converteixen en una eina de descobriment pròpia.

#### Trobar nodes nous

- Ordeneu per **Escoltat per últim cop** per veure els nodes més actius recentment a dalt.
- Activeu **Inclou els desconeguts** per veure els nodes que han aparegut a la xarxa mesh però encara no han enviat informació d'usuari — sovint són nodes acabats d'engegar.

#### Avaluar la connectivitat

- Ordeneu per **Salts de distància** per veure quins nodes són accessibles directament (0 salts) i quins per retransmissió.
- Ordeneu per **Distància** per trobar nodes propers i verificar que són accessibles.
- Useu **Exclou MQTT** per centrar-vos en els nodes accessibles per LoRa (no per un pont d'internet).

#### Auditoria de la infraestructura

- Desactiveu **Exclou la infraestructura** per veure els nodes Repetidor, Repetidor tardà i Client base.
- Comproveu la seva qualitat del senyal i les hores d'última escolta per verificar que els nodes d'infraestructura estan bé.

Vegeu [Nodes](nodes) per als detalls complets de les opcions de filtrat i ordenació.

## Consells per explorar la xarxa mesh

- **Comenceu per la traça de ruta** — us dona informació immediata i aplicable sobre un camí concret.
- **Activeu la Informació de veïns als nodes clau** — sobretot als repetidors, per construir una imatge de la columna vertebral.
- **Mireu el mapa** — les posicions dels nodes al [Mapa](map-and-waypoints) juntament amb les dades del senyal us ajuden a entendre per què alguns enllaços són forts i d'altres febles.
- **Compareu el senyal al llarg del temps** — useu la guia del [Mesurador de senyal](signal-meter) per interpretar correctament els valors de SNR i RSSI.

## Temes relacionats

- [Nodes](nodes) — la llista de nodes que omplen aquests escaneigs
- [Mapa i punts de ruta](map-and-waypoints) — veure els nodes trobats geogràficament
- [Mesurador de senyal](signal-meter) — interpretar el SNR i el RSSI que informa un escaneig
- [Configuració — Mòduls i administració](settings-module-admin) — configurar els mòduls de Balisa de malla i Informació de veïns
- [Missatges i canals](messages-and-channels) — unir-vos a una xarxa mesh que heu trobat i començar a parlar
