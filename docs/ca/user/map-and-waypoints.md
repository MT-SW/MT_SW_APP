---
title: Mapa i punts de ruta
parent: Guia d'usuari
nav_order: 6
last_updated: 2026-12-22
description: View node positions on the map, create and share waypoints, manage map layers, Site Planner and signal surveys, and control position sharing and privacy.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Mapa i punts de ruta

La pantalla del Mapa mostra les posicions geogràfiques dels nodes de la vostra malla, juntament amb els punts de ruta compartits.

A l'aplicació web el mapa, els mapes dels nodes, les traces, el mapa de traceroute i el mapa de descobriment funcionen amb MapLibre, i el [Planificador d'emplaçaments](#planificador-demplaçaments) i les [capes del mapa](#capes-del-mapa) també hi funcionen. Els fitxers importats i les estimacions de cobertura duren fins que torneu a carregar o tanqueu la pestanya del navegador, i els fitxers `.kmz` no es poden importar. Els mapes sense connexió i les descàrregues de terreny només són a les aplicacions d'Android i d'ordinador.

## Vista del mapa

El mapa mostra:
- **Posicions dels nodes** — marcadors de colors per a cada node que informa de la seva ubicació
- **Punts de ruta** — punts d'interès compartits
- **La vostra posició** — la vostra ubicació GPS actual

### Marcadors dels nodes

Cada node que informa d'una posició es mostra com un marcador de **etiqueta de node** amb el nom curt del node. L'etiqueta té el color propi d'identitat del node (un color estable derivat del seu número de node) — la mateixa etiqueta que a la llista de nodes, de manera que un node es veu igual a tot arreu. El color del marcador **no** indica si està en línia o fora de línia. Quan la posició d'un node s'actualitza en directe, el seu marcador pulsa breument. En tocar una etiqueta s'obren els detalls d'aquell node.

### Controls del mapa

- **Zoom** — pinceu o useu els botons + / -
- **Desplaçament** — arrossegueu per explorar
- **Centra** — toqueu el botó d'ubicació per seguir la vostra posició
- **Toc a un node** — toqueu un marcador de node per veure'n els detalls

La barra d'eines flotant dona accés ràpid a la brúixola, als selectors de tipus de mapa i de capes, als filtres de nodes, al Planificador d'emplaçaments i al seguiment de la ubicació. Toqueu la brúixola per tornar a orientar el nord amunt, o toqueu el botó d'ubicació per seguir la vostra posició actual. Mentre el mapa us segueix, la brúixola activa i desactiva el bloqueig de rumb, de manera que el mapa gira amb el telèfon. A les versions **Google Play** s'hi afegeix un botó d'actualitzar mentre es mostra una capa de xarxa; a **FOSS** i **Ordinador**, actualitzeu una capa de xarxa des de la seva pròpia fila del full de capes.

![Barra d'eines flotant del mapa amb la brúixola, el filtre, l'actualització i els controls d'ubicació](../../assets/screenshots/map_controls_overlay.png)

### Filtrar el mapa

Toqueu el botó de filtre de la barra d'eines flotant per obrir **Filtra el mapa**. **Visualització** controla què es dibuixa: **Només preferits**, **Mostra els punts de ruta**, **Mostra els cercles de precisió**, i un control lliscant que amaga els nodes dels quals no s'ha sentit res recentment. **Funcions dels nodes** és una etiqueta per a cada funció del dispositiu, més **Tots** per mostrar totes les funcions; una etiqueta seleccionada vol dir que aquella funció es mostra. **Nodes** redueix encara més el conjunt amb **Amaga els nodes fora de línia**, **Mostra només els nodes directes**, **Només signats**, **Només xifrats**, **Exclou MQTT**, **Mostra els nodes ignorats** i **Inclou els desconeguts** — les mateixes regles que els [filtres de la llista de nodes](nodes).

Un punt al botó de filtre vol dir que almenys un filtre amaga nodes — comproveu-ho abans de concloure que la malla està en silenci. Desactivar **Mostra els punts de ruta** amaga tots els punts de ruta, inclosos els vostres. **Mostra els nodes ignorats** els afegeix al mapa en lloc de mostrar només ells — a diferència de **Mostra només els nodes ignorats** de la llista de nodes.

## Vista de malla RA

La vista de malla dibuixa els nodes i els punts de ruta sobre la càmera del telèfon, cadascun en la direcció i a l'alçada on es troba, amb la seva distància i l'antiguitat de la seva posició. Necessita una càmera posterior i un sensor d'orientació, així que només apareix als telèfons Android que en tenen totes dues, tant a les versions de Google Play com a les FOSS. No està disponible a l'ordinador. En obrir-la, demana accés a la càmera i després a la ubicació.

Toqueu el botó de la vista de malla (**Obre la vista de malla**) entre els botons del mapa, al costat del planificador, per veure tota la malla. La vista s'obre primer com a **panoràmica del terreny**: la línia de l'horitzó a tot el voltant, vista des del lloc on és el vostre node (la seva posició i alçada), amb els nodes col·locats davant seu. Canvieu el lloc amb el botó «Des de»: el vostre node (per defecte), aquest telèfon, qualsevol altre node amb posició, o una posició escrita a mà. L'alçada de l'antena es calcula per defecte a partir de l'altitud del node («Des del node») i es pot fixar a mà (2, 5, 10, 20, 30 m). Els nodes es dibuixen com al mapa (una insígnia de color amb el nom curt) amb un contorn **verd** quan són per sobre de la carena que tenen al davant i un contorn **vermell** quan una carena els amaga. Arrossegueu per girar la vista, trieu el rang del terreny (2, 5, 15, 25, 40, 80 o 100 km; només carrega el terreny) i, per separat, «Nodes fins a» (25, 50, 100, 200, 500 o 1000 km; 100 km per defecte; els nodes més enllà del rang del terreny es continuen dibuixant i només els amaguen els turons dins del terreny carregat), i toqueu un node per obrir-ne els detalls. «Opcions» fixa l'alçada de les antenes dels nodes mostrats, el factor de l'horitzó de ràdio (4/3, o 1 per a un de purament geomètric), el camp de visió (60°–360°), i si només es mostren els nodes a la vista i els noms. A «Opcions» també podeu activar **Edificis** (desactivat per defecte): la línia de l'horitzó s'eleva amb els edificis d'OpenStreetMap. Els descarregueu una vegada («Descarrega els edificis», al voltant del dispositiu de ràdio connectat: tots els edificis fins a 15 km, només els alts — vuit plantes o 20 m i més — a 25, 50 o 100 km) i es llegeixen del dispositiu, de manera que obrir la panoràmica continua sent ràpid; «Esborra els edificis desats» els elimina. És només geometria: un node a la vista pot continuar fora de l'abast de ràdio, cosa que decideix el perfil d'enllaç del planificador. El terreny surt de la mateixa font que el planificador (cal internet) i el mètode de la vista Horitzó de MeshRF (GPL-3.0). La icona de càmera de dalt canvia a la vista de càmera descrita més avall, i en tornar de la càmera torneu a la panoràmica. Una traça o un traceroute s'obren directament a la vista de càmera. La vista es filtra amb els mateixos ajustos **Filtra el mapa** que el mapa. El menú de mantenir premut de la llista de nodes, la pàgina de detalls d'un node, el seu full de brúixola, el seu registre de posició i un mapa de traceroute també obren la vista. Si s'obre des d'un node, només mostra aquell node, més la traça o la ruta d'on veniu. La panoràmica gira amb el telèfon (el botó **Brúixola**; tocar la vista apaga la brúixola perquè pugueu mirar al voltant a mà). El botó **Mou** mostra el mateix mapa que el principal (mapa base, zoom, nodes com a insígnies de color) amb una creu al mig: mogueu-la i deixeu anar, i la panoràmica es redibuixa des del nou lloc, en qualsevol punt de l'àrea (**Torna al meu node** restaura el lloc per defecte). L'interruptor **Només preferits** a «Opcions» mostra només els nodes preferits. Els nodes que no informen d'una posició exacta reben **cercles de precisió**: un cercle al terra al mapa de desplaçament, un oval de la mida del dubte a la panoràmica; apagueu-los a «Opcions». El rang, les alçades de les antenes, el factor de l'horitzó de ràdio i el rang dels nodes es recorden. La vista fa servir els mateixos colors que la resta de l'aplicació. A «Opcions» també hi ha **Terreny sense connexió**: el botó «Desa el terreny» desa al dispositiu el terreny al voltant del lloc des d'on mireu, per a cada rang fins al triat a «Quant terreny desar» (2, 5, 15, 25, 40, 80 o 100 km; 100 km per defecte) (ocupa de deu a unes quantes desenes de MB, i la mida es mostra). El terreny desat funciona sense internet i tant la panoràmica com el planificador d'enllaços l'usen; «Esborra el terreny desat» l'elimina. L'aspecte del terreny (carenes suavitzades, boira de valls, textura de roca, boscos, llum càlida de sol baix) depèn de l'ajust **Qualitat de la panoràmica** a «Més opcions»: _Automàtica_ (per defecte: comença a la millor i baixa sola quan la imatge va a batzegades), _Millor_, _Molt bona_ o _Bona_ (lleugera). Una elecció manual desactiva el mode automàtic. Les carenes tenen un degradat de vidre amb un contorn clar; la textura de roca i de bosc (gra i bosc fosc a les pendents) s'activa per separat amb l'ajust **Textura de roca i bosc** (desactivat per defecte).

- **Toc** a un node per obrir la seva pàgina de detalls, o a un punt de ruta per obrir-ne la informació.
- **Mantenir premut** un node o un punt de ruta per trobar-lo. La vista indica quant cal girar i inclinar, el telèfon fa un clic quan us hi acosteu, i pulsa una vegada quan esteu a l'objectiu.
- Un node amb una incertesa de posició que cobreix el vostre propi punt no té una direcció útil, així que es posa al radar de sota. Apunteu el telèfon cap avall per ampliar el radar.
- Les geovalles dels punts de ruta es dibuixen amb contorn, i la vista indica quan sou dins d'una.
- Les sessions d'[enquesta de senyal](#enquesta-de-senyal) que es mostren al mapa es pinten al terra al vostre voltant, amb els mateixos colors, fins a uns 300 m. Mentre una enquesta grava, la vista ho indica amb el seu nombre de lectures, de manera que podeu recórrer una ruta i veure com s'omple la cobertura.

Quan la posició del telèfon no té altitud, els objectius es col·loquen al mateix nivell que vosaltres i la vista indica que l'elevació és aproximada. Sense accés a la càmera, o mentre el telèfon és massa calent, la vista continua com a brúixola.

## Punts de ruta

Els punts de ruta són punts d'interès compartits, visibles per a tots els de la vostra malla.

### Crear un punt de ruta

El vostre node ha d'estar connectat — el mapa ignora un toc mantingut mentre no ho està, perquè desar un punt de ruta vol dir difondre'l.

1. Mantingueu premut el mapa a la ubicació desitjada.
2. Introduïu un nom i una descripció opcional.
3. Trieu una icona o emoji per al punt de ruta.
4. Toqueu **Envia** per compartir-lo amb la malla.

Els punts de ruta sempre es difonen a tota la malla pel canal principal. A diferència d'un missatge, un punt de ruta no es pot adreçar a un sol canal ni enviar com a missatge directe.

### Propietats del punt de ruta

| Propietat | Descripció |
|----------|-------------|
| Nom | Identificador curt (màxim 29 caràcters) |
| Descripció | Descripció opcional més llarga |
| Icona | Emoji de marcador visual al mapa |
| Bloquejat | Si està bloquejat, només el creador el pot editar o esborrar |
| Caducitat | Data i hora opcionals d'eliminació automàtica |
| Geovalla | Zona opcional d'alerta d'entrada i sortida — vegeu [Geovalles dels punts de ruta](#geovalles-dels-punts-de-ruta) |

### Caducitat del punt de ruta

Un punt de ruta es queda fins que s'elimina, tret que activeu **Caduca** a l'editor de punts de ruta. L'interruptor fixa la caducitat a vuit hores vista; canvieu-la amb els selectors de **Data** i **Hora**. Quan passa aquell moment, el punt de ruta s'elimina, cosa que va bé per a marcadors temporals com punts de trobada, perills o llocs de cita.

Els punts de ruta caducats s'amaguen automàticament del mapa perquè no embruttin la pantalla. El compte enrere de caducitat es basa en l'hora absoluta que heu triat, no en una durada des de quan es va crear o rebre el punt de ruta.

### Geovalles dels punts de ruta

Qualsevol punt de ruta també pot definir una **geovalla** — una zona d'alerta — perquè vosaltres o altres rebeu un avís quan un node hi entra o en surt:

1. Fixeu un **radi de la geovalla** des de les etiquetes predefinides (o **Apagat** per desactivar-la), o toqueu **Defineix una zona al mapa** i després el mapa en el punt on ha d'arribar el cercle al voltant del marcador (un radi propi).
2. Quan s'hagi definit una regió, activeu **Avisa en entrar** i/o **Avisa en sortir**.
3. Opcionalment, activeu **Només preferits** per limitar les alertes als nodes preferits.

Com que els punts de ruta (i les seves geovalles) es difonen a tota la malla, només el **creador** rep alertes per defecte. Si una altra persona us comparteix un punt de ruta amb geovalla, la seva vista de detalls ofereix l'opció **Avisa'm dels creuaments** perquè també pugueu rebre alertes d'entrada i sortida.

### Gestionar els punts de ruta

- Toqueu un punt de ruta per veure'n el nom, la descripció i el radi de la geovalla. A les versions **Google Play** el primer toc obre la bombolla d'informació del marcador — toqueu la bombolla per obrir el punt de ruta mateix
- Els **punts de ruta bloquejats** només els pot canviar a la malla el node que els va bloquejar
- Els punts de ruta desbloquejats els pot editar qualsevol membre de la malla mentre esteu connectats a un node — desar-los torna a difondre el punt de ruta
- En confirmar una eliminació s'esborra la vostra còpia. Per treure'l també del mapa de tots els altres, seleccioneu **Esborra per a tothom** al diàleg d'eliminació; aquesta casella només apareix per a un punt de ruta que podeu canviar (desbloquejat, o bloquejat per vosaltres) i només mentre esteu connectats

## Capes del mapa

Toqueu la icona de capes del mapa per obrir **Gestiona les capes del mapa**. Importa les vostres pròpies superposicions en format `.kml`, `.kmz` o GeoJSON, incloent-hi les superposicions de terra KMZ (imatges georeferenciades, com ara mapes topogràfics o fotografies aèries exportats), que es col·loquen als límits indicats. Afegiu-ne una triant un fitxer amb **Afegeix una capa**, obrint un fitxer amb MT_SW, o compartint-lo a l'aplicació des d'una altra. Un fitxer obert o compartit així es rebutja si supera els 50 MB (10 MB per a GeoJSON). **Afegeix una capa de xarxa** en canvi demana un nom i una URL `https://` que apunti a un fitxer KML o GeoJSON (`http://` també funciona a l'ordinador, però a Android només per a `localhost`); aquesta capa després té el seu propi botó d'actualitzar al full. El full es desplaça com una sola pàgina, així que la llista de capes continua accessible sota una llista llarga de regions descarregades. A les versions **Google Play** el botó d'actualitzar de la barra d'eines torna a obtenir totes les capes de xarxa visibles de cop.

La mida d'una capa té límit per protegir la memòria: una capa GeoJSON de més de 10 MB i una KML o KMZ de més de 50 MB es rebutgen en importar-les i no es dibuixen, i un fitxer `.json` que no és GeoJSON es rebutja. A les versions **Google Play**, una capa amb més detall del que el mapa pot dibuixar es deixa sense dibuixar, i un missatge en diu el nom.

Les capes importades es llisten amb un interruptor per mostrar/amagar cadascuna i una opció per treure-la. Cada capa — importada o superposició integrada — té el seu propi control lliscant d'opacitat mentre està activada, de manera que una superposició es pot esvair en lloc de només apagar-se. Això funciona a la versió Google Play, a la FOSS i a **Ordinador**, que comparteix el mateix emmagatzematge de capes i el mateix selector de fitxers.

### Planificador d'emplaçaments

El **Planificador d'emplaçaments** estima la cobertura de RF per a un transmissor i la dibuixa al mapa com una superposició de colors. Obriu-lo des del botó del Planificador d'emplaçaments de la barra d'eines del mapa, o des de la pàgina de detalls d'un node amb **Estima la cobertura** (només es mostra per als nodes amb una posició coneguda). El formulari té quatre seccions:

- **Emplaçament / Transmissor**: nom, latitud i longitud, **Potència TX (W)**, **Freqüència (MHz)**, **Alçada de l'antena (m)** i **Guany de l'antena (dBi)**. Les etiquetes com **Fes servir la ubicació del node actual** i **Fes servir el centre del mapa** omplen les coordenades.
- **Receptor**: **Sensibilitat del receptor (dBm)** i **Alçada del receptor (m)**.
- **Opcions de simulació**: **Abast màxim (km)**, de 1 a 150.
- **Visualització**: **Paleta de colors**.

Toqueu **Estima la cobertura** per executar-lo. L'aplicació fa el càlcul per si mateixa, fent servir el model de propagació ITU-R P.1812 sobre el terreny de Mapterhorn, tant a Google Play com a FOSS, Ordinador i l'aplicació web. El terreny es descarrega la primera vegada que s'estima una àrea, així que aquest pas necessita connexió de xarxa; si falla, el formulari torna amb una nota per comprovar la connexió. L'estimació acabada s'afegeix a **Gestiona les capes del mapa** com a capa d'estimació de cobertura, i el mapa s'hi mou.

### Enquesta de senyal

El Planificador d'emplaçaments prediu la cobertura; l'**Enquesta de senyal** la mesura. Activeu **Grava** a la part inferior del full de capes, i després camineu o conduïu amb el vostre dispositiu de ràdio. Cada paquet que el dispositiu sent per LoRa es registra amb la seva força de senyal (RSSI i SNR) i la ubicació del telèfon en aquell moment. L'enquesta només escolta: no envia res a la malla.

![Controls de l'enquesta de senyal que graven una sessió, amb la llegenda de colors, l'interruptor del mapa de calor i dues sessions llistades](../../assets/screenshots/map_signal_survey.png)

Cada vegada que activeu **Grava** comença una sessió nova, i desactivar-lo la finalitza. La sessió es dibuixa al mapa mentre grava: quadrats de colors al llarg de la vostra ruta, cadascun representant la lectura més clara presa dins seu. Els quadrats fan uns 50 m d'amplada al nivell del carrer i creixen quan allunyeu el zoom, així que una enquesta es continua veient a escala de ciutat.

- Els **colors** valoren el millor SNR del quadrat contra el preajust del modem amb què es va gravar la sessió, la mateixa valoració que usa el mesurador de senyal: verd és bo, groc acceptable, taronja dolent, i vermell massa feble per confiar-hi. Vegeu [Com funciona el mesurador de senyal](signal-meter).
- **Toqueu un quadrat** per veure'n el SNR i el RSSI, quantes lectures conté, quants nodes s'hi han sentit i quan va arribar l'última. Les línies van des del quadrat fins a cada node sentit allà directament, del color del senyal d'aquell node, de manera que podeu veure quin node cobreix quin carrer. Una línia acaba on el node informa de la seva posició, a la precisió que comparteix; un node que no comparteix cap posició no té línia.
- **Mostra com a mapa de calor** canvia els quadrats per un brillantor suau amb els mateixos colors. Cada color brilla on la ruta ha passat per quadrats d'aquella valoració, de manera que un lloc on us vau estar aturats una estona no brilla més que un per on vau passar en cotxe. Els quadrats no es poden tocar mentre es mostra el mapa de calor.
- **A la [vista de malla RA](#vista-de-malla-ra)** les sessions visibles es pinten al terra al vostre voltant.
- Les **sessions** es llisten sota l'interruptor, la més recent primer. L'ull mostra o amaga una sessió al mapa, el botó de descàrrega n'exporta les lectures com a CSV a un fitxer que trieu, i la paperera l'elimina.

L'enregistrament està desactivat fins que l'activeu, i continua fins que el desactiveu o l'aplicació es tanca, així que continua fent servir la ubicació mentre l'aplicació corre en segon pla. Les lectures es guarden per dispositiu de ràdio. Es queden al vostre dispositiu tret que les exporteu, i s'inclouen en una còpia de seguretat de la base de dades. Una lectura es col·loca on és el dispositiu de ràdio: pel seu propi GPS mentre la seva última posició té menys de 15 segons, si no pel de la posició del telèfon si té menys de 15 segons i és precisa a 50 m, o si no informa de cap precisió. Un dispositiu de ràdio amb una posició fixa, o un GPS que informa que està quiet, es col·loca en aquesta posició. Per a un dispositiu de ràdio connectat per xarxa, només s'usa la ubicació del telèfon mentre el dispositiu no informa de cap posició pròpia, perquè el dispositiu podria ser en un altre lloc. Si no hi ha cap de les dues, no es registra res; la línia sota **Grava** diu què falta, amb un botó per concedir l'accés o obrir la configuració de ubicació. L'enregistrament també es pausa mentre no hi ha cap dispositiu de ràdio connectat i durant els primers 15 segons després de connectar-se. L'enquesta de senyal funciona a Android, iPhone/iPad i ordinador. Un ordinador no té ubicació pròpia, així que només fa servir la posició GPS del dispositiu de ràdio connectat; fins que el dispositiu no n'informi, la línia sota **Grava** diu que n'espera una.

## Compartició de la posició

### Activar la compartició de la posició

El vostre node comparteix la seva posició GPS segons:
- **Interval de difusió** — compartir la posició amb un temporitzador fix
- **Posició intel·ligent** — compartir només quan us hàgiu mogut prou; **Interval mínim** fixa la distància més curta entre difusions i **Distància mínima** quant us heu de moure
- **Posició fixa** — publicar una latitud, longitud i altitud que introduïu a mà en lloc de la lectura del GPS
- **Mode GPS** — **Activat**, **Desactivat** o **No present** en aquest maquinari; només s'ofereix mentre **Posició fixa** és desactivada

Configureu el comportament de la posició a **Configuració → Configuració del dispositiu → Posició**, i desar-la reinicia el node. Sense connexió la pantalla s'obre només de lectura, amb un avís per connectar-vos abans de canviar res. Per a la llista completa de camps, vegeu [Configuració — Dispositiu i usuari](settings-radio-user).

### Consideracions de privadesa

> 🔒 **Privadesa:** Les dades de posició es difonen a tots els nodes del vostre canal. Si no voleu que es comparteixi la vostra ubicació, fixeu el **Mode GPS** a **Desactivat**, o useu una **Posició fixa** en un altre lloc. Per seguir compartint una posició sense indicar exactament on sou, editeu el canal a **Configuració → Canals**, desactiveu **Ubicació precisa** i ajusteu el control lliscant de sota — el canal publicarà llavors una àrea aproximada, mostrada com ± una distància, en lloc d'un punt exacte. Un canal que no està xifrat de manera segura (una clau d'un byte, la clau per defecte, o cap clau al canal principal o en un canal secundari el principal del qual és un d'aquests) no pot transportar una ubicació precisa: l'interruptor queda desactivat amb «No disponible en un canal que no està xifrat de manera segura», i el control lliscant s'atura als 15 bits.

## Fonts del mapa

Totes les versions ofereixen un selector de mapa base a la barra d'eines del mapa. Les versions **Google Play** s'obren amb els tipus de mapa de Google; les versions **FOSS** i **Ordinador** s'obren amb els estils vectorials de MapLibre. Més avall al selector de mapa base, les tres ofereixen els mateixos mapes base ràster:

| Mapa base | Notes |
| --- | --- |
| Normal / Satèl·lit / Terreny / Híbrid | Només Google Play — els tipus de mapa propis de Google |
| Liberty | Per defecte a FOSS i Ordinador. Mapa vectorial de carrers |
| Positron | Només FOSS i Ordinador. Mapa vectorial de baix contrast; fa que les marques dels nodes es llegeixin bé a sobre |
| Dark | Només FOSS i Ordinador. Mapa vectorial adequat per als temes foscos |
| OpenStreetMap | Rajoles de carrers ràster clàssiques |
| OpenTopoMap | Ràster topogràfic |
| USGS Topo / USGS Imagery | Només cobertura dels EUA |
| Esri Topo / Esri Imagery | Imatges topogràfiques i de satèl·lit |

Les superposicions es poden activar sobre qualsevol mapa base, des del full de capes:

- **Radar meteorològic** — reflectivitat NOAA NEXRAD (cobertura dels EUA)
- **Ombrejat** — relleu del terreny d'una font de rajoles en línia, només a **FOSS** i **Ordinador**; Google Play dibuixa l'ombrejat a partir del terreny sense connexió descarregat. Útil per entendre per què falla un enllaç, perquè l'abast de LoRa està limitat pel terreny

### Afegir la vostra pròpia font de rajoles

Qualsevol punt final de rajoles XYZ es pot afegir com a mapa base, a totes les versions i a l'ordinador. Obriu **Gestiona les fonts de rajoles pròpies** al peu del selector de mapa base i enganxeu una plantilla d'URL amb `{z}`, `{x}` i `{y}` — més `{s}` si el proveïdor fa servir subdominis rotatius. Per exemple, un servei de cartografia nacional:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

A **Android** la plantilla ha de fer servir `https://`; el `http://` simple només funciona per a `localhost`.

Les rajoles es guarden a la memòria cau del disc, així que desplaçar el mapa no torna a descarregar el que acabeu de veure.

A **Android**, la mateixa pantalla també importa un arxiu `.mbtiles` local per a un ús completament sense connexió.

A les versions **FOSS**, primer seleccioneu un mapa base vectorial — Liberty, Positron o Dark — perquè una descàrrega es defineix sobre un estil vectorial i **Inicia la descàrrega** queda desactivat sobre un de ràster. Enfoqueu a la pantalla l'àrea que voleu i toqueu **Inicia la descàrrega** a la secció **Gestor de memòria cau** del full de capes: això crea un paquet en pausa que cobreix el zoom actual més dos nivells més profunds. Premeu play a la fila del paquet per descarregar-lo. Mentre s'obre la base de dades sense connexió, la secció mostra una barra de progrés. Si no es pot obrir, la secció diu **Els mapes sense connexió no estan disponibles en aquest dispositiu** i **Inicia la descàrrega** queda desactivat. Si no es pot desar l'àrea, la secció diu **No s'ha pogut desar aquesta àrea per usar-la sense connexió**.

A **Google Play**, la secció **Gestor sense connexió** del full de capes descarrega les seves pròpies regions sense connexió — aigua, carreteres i límits administratius extrets del conjunt de dades públic del mapa base de Protomaps, dibuixats directament com a formes del mapa en lloc de rajoles ràster. Enfoqueu l'àrea que voleu, toqueu **Inicia la descàrrega**, i quan acabi activeu **Mostra al mapa** per dibuixar-la. L'interruptor és apagat per defecte, així que una descàrrega mai no tapa el mapa en directe sense demanar-ho. Sense xarxa també anomena els llocs i les masses d'aigua que es veuen. L'**Ordinador** no té descàrregues de mapa base sense connexió, tot i que el terreny sense connexió que es descriu a continuació sí que hi funciona.

### Terreny sense connexió

L'ombrejat i els contorns d'elevació també es poden descarregar per usar-los sense connexió, perquè una àrea descarregada continuï mostrant per què falla un enllaç quan no hi ha xarxa. Les dades del terreny vénen de Mapterhorn i s'acrediten al mapa. A **Google Play**, cada regió descarregada de la llista del **Gestor sense connexió** té un botó **Descarrega el terreny**. El terreny s'adjunta a aquesta regió i comparteix el seu límit d'emmagatzematge, i una àrea massa gran per al terreny us demana apropar el zoom o triar una regió més petita. Un cop descarregat el terreny, el botó dona pas als interruptors **Ombrejat** i **Contorns**, tots dos desactivats fins que els activeu. L'ombrejat es dibuixa a força completa fins a un nivell de zoom més enllà del terreny més profund descarregat en aquell punt, s'esvaeix a mitja força a dos nivells més enllà i desapareix a tres; els contorns continuen dibuixant-se. A **Google Play**, activar **Ombrejat** també ofereix **Ombreja les valls**, desactivat per defecte, que enfosqueix les valls i les gorges segons el poc cel que veuen, sigui quina sigui la cara que miren a la llum. A les versions **FOSS** i **Ordinador**, el full de capes té una secció **Terreny sense connexió** pròpia: enfoqueu l'àrea, toqueu **Inicia la descàrrega**, i a partir d'aleshores l'ombrejat i els contorns es dibuixen automàticament, sempre que l'àrea descarregada sigui a la vista.

### Quan no hi ha connexió

Apareix una píndola amb el text **Sense connexió — mostrant dades del mapa desades** sobre el mapa sempre que el dispositiu no té connexió de xarxa. A les versions **Google Play**, si heu importat un arxiu `.mbtiles` local, el mapa hi canvia automàticament en el moment en què cau la xarxa — sense interruptor a recordar — i torna en reconnectar-vos, sempre que entretant no hàgiu triat vosaltres un altre mapa base. A les versions **FOSS**, una àrea sense connexió descarregada continua renderitzant-se per si mateixa; la píndola només és informativa allà. **Ordinador** descarrega terreny sense connexió però no paquets de mapa base, així que la píndola també és informativa allà.

## Temes relacionats

- [Nodes](nodes) — veure i filtrar la llista de nodes
- [Mètriques dels nodes](node-metrics) — qualitat del senyal i historial de posicions de cada node
- [Descobriment de malles locals](discovery) — traceroute i informació de veïns per entendre la topologia de la malla
- [Unitats i idioma](units-and-locale) — formats de distància i de coordenades

## Capa de propagació

Els ajustos de les capes del mapa tenen una secció **Propagació (previsió meteorològica)**: una capa de colors mostra on el temps amplia l'abast de la banda de ràdio. Té una tria de tipus, un control lliscant de transparència, un control lliscant d'hores (una previsió de 24 hores) i actualització automàtica. Descripció: [Funcions de MT_SW](mt-sw-features). Dades: Open-Meteo.com (CC BY 4.0). La previsió es descarrega per **àrees**: n'hi podeu afegir diverses (fins a 8), més petites, més grans, més o menys detallades (**Afegeix una àrea per a aquesta vista**, amb una tria de detall: normal, detallat, molt detallat). Les àrees es poden solapar; quan ho fan, la de quadrícula més fina es dibuixa a sobre. Cada àrea es pot anomenar (un camp de nom en afegir-la; les que no tenen nom són «Àrea 1, 2…»), i amb diverses d'elles els seus contorns es dibuixen al mapa. Cada àrea s'elimina per separat amb el seu botó de paperera, i **Actualitza totes les àrees** les descarrega totes de cop, cadascuna dins dels seus límits. Les àrees es desen al dispositiu; l'actualització automàtica les actualitza totes juntes quan la previsió més antiga té unes quantes hores.
