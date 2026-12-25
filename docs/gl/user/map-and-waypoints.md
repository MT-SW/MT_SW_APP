---
title: Mapa e puntos de referencia
parent: Guía de usuario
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

# Mapa e puntos de referencia

A pantalla do mapa mostra as posicións xeográficas dos nodos da túa malla, xunto cos puntos de referencia compartidos.

Na aplicación web, o mapa, os mapas dos nodos, as rutas, o mapa de traza de ruta e o mapa de descubrimento funcionan con MapLibre, e o [Planificador de emprazamentos](#planificador-de-emprazamentos) e as [capas do mapa](#capas-do-mapa) tamén funcionan alí. Os ficheiros importados e as estimacións de cobertura duran ata que recargues ou peches a pestaña do navegador, e os ficheiros `.kmz` non se poden importar. Os mapas sen conexión e as descargas de terreo só están nas aplicacións de Android e de escritorio.

## Vista do mapa

O mapa mostra:
- **Posicións dos nodos** — marcadores de cor para cada nodo que informa da súa localización
- **Puntos de referencia** — puntos de interese compartidos
- **A túa posición** — a túa localización GPS actual

### Marcadores dos nodos

Cada nodo que informa dunha posición móstrase como un marcador de **chip de nodo** co nome curto do nodo. O chip toma a cor de identidade propia do nodo (unha cor estable derivada do seu número de nodo), o mesmo chip que na lista de nodos, así que un nodo se ve igual en todas partes. A cor do marcador **non** indica se o nodo está en liña ou fóra de liña. Cando a posición dun nodo se actualiza en directo, o seu marcador pulsa brevemente. Tocar un chip abre os detalles dese nodo.

### Controis do mapa

- **Zoom** — pelliza ou usa os botóns +/-
- **Desprazamento** — arrastra para explorar
- **Centrar** — toca o botón de localización para seguir a túa posición
- **Toque nun nodo** — toca un marcador de nodo para ver os detalles

A barra de ferramentas flotante dá acceso rápido á brúxula, aos selectores de tipo de mapa e de capas, aos filtros de nodos, ao Planificador de emprazamentos e ao seguimento da localización. Toca a brúxula para orientar o norte cara arriba, ou toca o botón de localización para seguir a túa posición actual. Mentres o mapa te segue, a brúxula activa e desactiva o bloqueo de orientación, para que o mapa xire co teléfono. Nas versións de **Google Play** aparece ademais un botón de actualizar mentres se mostra unha capa de rede; nas versións **FOSS** e **Escritorio**, actualiza unha capa de rede desde a súa propia fila na folla de capas.

![Barra de ferramentas flotante do mapa con controis de brúxula, filtro, actualizar e localización](../../assets/screenshots/map_controls_overlay.png)

### Filtrar o mapa

Toca o botón de filtro da barra flotante para abrir **Filtrar mapa**. **Mostrar** controla o que se debuxa: **Só favoritos**, **Mostrar puntos de referencia**, **Mostrar círculos de precisión**, e un control deslizante que oculta os nodos dos que non se sabe nada desde hai pouco. **Funcións dos nodos** é un chip por cada función de dispositivo, máis **Todos** para mostrar todas as funcións; un chip seleccionado significa que esa función se mostra. **Nodos** restrinxe aínda máis o conxunto con **Ocultar nodos fóra de liña**, **Mostrar só nodos directos**, **Só asinados**, **Só cifrados**, **Excluír MQTT**, **Mostrar nodos ignorados**, e **Incluír descoñecidos** — as mesmas regras que os [filtros da lista de nodos](nodes).

Un punto sobre o botón de filtro indica que polo menos un filtro está ocultando nodos: comproba iso antes de concluír que a malla está en silencio. Desactivar **Mostrar puntos de referencia** oculta todos os puntos, incluídos os teus. **Mostrar nodos ignorados** engádeos ao mapa en lugar de mostrar só eles, ao contrario que **Mostrar só nodos ignorados** da lista de nodos.

## Vista de malla AR

A vista de malla debuxa os nodos e os puntos de referencia sobre a cámara do teléfono, cada un na dirección e á altura onde está, coa súa distancia e a antigüidade da súa posición. Necesita a cámara traseira e un sensor de orientación, así que só aparece en teléfonos Android que teñan ambos, tanto nas versións de Google Play como nas FOSS. Non está dispoñible en Escritorio. Ao abrila, pide acceso á cámara e despois á localización.

Toca o botón da vista de malla (**Abrir vista de malla**) entre os botóns do mapa, xunto ao planificador, para ver toda a malla. A vista ábrese primeiro como **panorama do terreo**: o horizonte en todas as direccións desde onde está o teu nodo (a súa posición e altura), cos nodos colocados sobre el. Cambias o lugar co botón «Desde»: o teu nodo (predeterminado), este teléfono, calquera outro nodo con posición, ou unha posición escrita a man. A altura da antena calcúlase por defecto a partir da altitude do nodo («Desde o nodo») e pódese fixar a man (2, 5, 10, 20, 30 m). Os nodos debúxanse como no mapa (unha insignia de cor co nome curto), cun contorno **verde** cando están por enriba da cresta que teñen diante e **vermello** cando unha cresta os oculta. Arrastra para xirar a vista, escolle o alcance do terreo (2, 5, 15, 25, 40, 80 ou 100 km; só carga terreo) e, por separado, «Nodos ata» (25, 50, 100, 200, 500 ou 1000 km; 100 km por defecto; os nodos máis alá do alcance do terreo seguen debuxándose e só os ocultan os outeiros dentro do terreo cargado), e toca un nodo para abrir os seus detalles. «Opcións» fixa a altura das antenas dos nodos mostrados, o factor de horizonte radio (4/3, ou 1 para un cálculo puramente xeométrico), o campo de visión (60°–360°), e mostrar só os nodos á vista e os nomes. En «Opcións» tamén podes activar **Edificios** (desactivado por defecto): a liña do horizonte elévase cos edificios de OpenStreetMap. Descárgaos unha vez («Descargar edificios», arredor do teu dispositivo conectado: todos os edificios ata 15 km, só os altos —oito plantas ou 20 m e máis— a 25, 50 ou 100 km) e lense desde o dispositivo, así que abrir o panorama segue sendo rápido; «Borrar os edificios gardados» os elimina. É só xeometría: un nodo á vista aínda pode estar fóra do alcance radio, algo que decide o perfil de ligazón do planificador. O terreo vén da mesma fonte que o planificador (é necesaria internet) e o método vén da vista de Horizonte de MeshRF (GPL-3.0). A icona da cámara na parte superior cambia á vista de cámara descrita máis abaixo, e volver desde a cámara leva de novo ao panorama. Unha ruta ou unha traza de ruta ábrense directamente na vista de cámara. A vista filtrase cos mesmos axustes de **Filtrar mapa** que o mapa. O menú de mantemento premido da lista de nodos, a páxina de detalles dun nodo, a súa folla de brúxula, o seu rexistro de posicións e un mapa de traza de ruta tamén abren a vista. Aberta desde un nodo, mostra só ese nodo, máis a ruta ou o percorrido de onde viñeches. O panorama xira co teléfono (botón **Brúxula**; tocar a vista desactiva a brúxula para mirar a man). O botón **Mover** mostra o mesmo mapa que o principal (mapa base, zoom, nodos como insignias de cor) cunha cruz no centro: móveo e solta, e o panorama redibúxase desde o novo lugar, en calquera punto da zona (**Volver ao meu nodo** restaura o lugar predeterminado). O interruptor **Só favoritos** en «Opcións» mostra só os nodos favoritos. Os nodos que non informan dunha posición exacta reciben **círculos de precisión**: un círculo no suelo no mapa de mover, unha elipse do tamaño da incerteza no panorama; desactívaos en «Opcións». O alcance, as alturas das antenas, o factor de horizonte radio e o alcance dos nodos recórdanse. A vista usa as mesmas cores que o resto da aplicación. En «Opcións» hai ademais **Terreo sen conexión**: o botón «Gardar terreo» garda no dispositivo o terreo arredor do lugar desde onde miras, para cada alcance ata o elixido en «Canto terreo gardar» (2, 5, 15, 25, 40, 80 ou 100 km; 100 km por defecto) (ocupa entre uns dez e algunhas decenas de MB, e o tamaño amósase). O terreo gardado funciona sen internet, e tanto o panorama como o planificador de ligazóns o usan; «Borrar o terreo gardado» o elimina. O aspecto do terreo (cristas suavizadas, néboa dos vales, textura da rocha, bosques, luz cálida de sol baixo) depende do axuste **Calidade do panorama** en «Máis opcións»: _Automática_ (predeterminada: comeza na mellor e baixa un nivel por si soa cando a imaxe se entrecorta), _Mellor_, _Moi boa_ ou _Boa_ (lixeira). Unha elección manual desactiva o modo automático. As cristas teñen un degradado de vidro cun contorno claro; a textura da rocha e do bosque (gran e bosque escuro nas pendentes) actívase por separado co axuste **Textura de rocha e bosque** (desactivado por defecto).

- **Toca** un nodo para abrir a súa páxina de detalles, ou un punto de referencia para abrir a súa información.
- **Mantén premido** un nodo ou un punto de referencia para localizalo. A vista di canto xirar e inclinar, o teléfono fai tic mentres te achegas, e pulsa unha vez cando estás no obxectivo.
- Un nodo cuxa incerteza de posición cobre o teu propio lugar non ten unha dirección con sentido, así que vai ao radar da parte inferior. Apunta o teléfono cara abaixo para agrandar o radar.
- Os xeovallados dos puntos de referencia aparecen delineados, e a vista di cando estás dentro dun deles.
- As sesións de [estudo de sinal](#estudo-de-sinal) mostradas no mapa pintanse no chan arredor de ti, coas mesmas cores, ata uns 300 m. Mentres un estudo está gravando, a vista di isto co seu número de lecturas, para que poidas percorrer unha ruta e ver como se enche a cobertura.

Cando a posición do teléfono non ten altitude, os obxectivos quedan ao mesmo nivel que ti e a vista di que a elevación é aproximada. Sen acceso á cámara, ou mentres o teléfono está demasiado quente, a vista segue como brúxula.

## Puntos de referencia

Os puntos de referencia son puntos de interese compartidos, visibles para todas as persoas da túa malla.

### Crear un punto de referencia

O teu nodo debe estar conectado: o mapa ignora o mantemento premido mentres non o está, porque gardar un punto de referencia significa difundilo.

1. Mantén premido o mapa no lugar desexado.
2. Escribe un nome e unha descrición opcional.
3. Elixe unha icona ou emoji para o punto de referencia.
4. Toca **Enviar** para compartilo coa malla.

Os puntos de referencia difúndense sempre a toda a malla no canle principal. A diferenza dunha mensaxe, un punto de referencia non se pode dirixir a un só canle nin enviar como mensaxe directa.

### Propiedades do punto de referencia

| Propiedade | Descrición |
|----------|-------------|
| Nome | Identificador curto (máximo 29 caracteres) |
| Descrición | Descrición opcional máis longa |
| Icona | Emoji visual do marcador no mapa |
| Bloqueado | Se está bloqueado, só quen o creou pode editalo ou borralo |
| Caducidade | Data e hora opcionais de eliminación automática |
| Xeovalla | Zona opcional de alerta ao entrar ou saír — consulta [Xeovallas dos puntos de referencia](#xeovallas-dos-puntos-de-referencia) |

### Caducidade do punto de referencia

Un punto de referencia permanece ata que se borra, a non ser que actives **Caduca** no editor de puntos de referencia. O interruptor fixa a caducidade a oito horas vista; cámbiaa cos selectores de **Data** e **Hora**. Cando pasa ese momento, o punto de referencia elimínase, o que resulta útil para marcadores temporais como puntos de reunión, perigos ou lugares de encontro.

Os puntos de referencia caducados ocúltanse automaticamente do mapa para que non saturen a pantalla. A conta atrás da caducidade baséase na hora absoluta que escolliches, non nunha duración desde que se creou ou recibiu o punto de referencia.

### Xeovallas dos puntos de referencia

Calquera punto de referencia pode definir tamén unha **xeovalla** — unha zona de alerta — para que ti ou outras persoas recibades un aviso cando un nodo entra nela ou sae:

1. Fixa un **radio da xeovalla** nos chips predefinidos (ou **Desactivada** para apagala), ou toca **Fixar zona no mapa** e despois o mapa no punto ao que debe chegar o círculo arredor do alfinete (radio propio).
2. Cando xa hai unha rexión definida, activa **Avisar ao entrar** e/ou **Avisar ao saír**.
3. Opcionalmente activa **Só favoritos** para limitar os avisos aos nodos favoritos.

Como os puntos de referencia (e as súas xeovallas) se difunden a toda a malla, por defecto só o **creador** recibe o aviso. Se outra persoa comparte contigo un punto de referencia con xeovalla, a súa vista de detalles ofrece unha opción **Avisarme dos cruzamentos** para que tamén recibas os avisos de entrada e saída.

### Xestionar os puntos de referencia

- Toca un punto de referencia para ver o seu nome, descrición e radio da xeovalla. Nas versións de **Google Play**, o primeiro toque abre a burbulla de información do marcador — toca a burbulla para abrir o propio punto de referencia
- Os **puntos de referencia bloqueados** só os pode cambiar na malla o nodo que os bloqueou
- Os puntos de referencia desbloqueados pode editalos calquera membro da malla mentres está conectado a un nodo — ao gardar, o punto de referencia vólvese a difundir
- Ao confirmar un borrado, elimínase a túa propia copia. Para eliminalo tamén do mapa das demais persoas, selecciona **Borrar para todos** no diálogo de borrado; esa casilla aparece só nun punto de referencia que podes cambiar (desbloqueado, ou bloqueado por ti) e só mentres estás conectado

## Capas do mapa

Toca a icona de capas do mapa para abrir **Xestionar capas do mapa**. Permite importar as túas propias superposicións en formato `.kml`, `.kmz` ou GeoJSON, incluídas as superposicións de chan KMZ (imaxes xeorreferenciadas, como teselas topográficas ou aéreas exportadas), que se colocan segundo os seus límites indicados. Engade unha con **Engadir capa** escollendo un ficheiro, abrindo un ficheiro con MT_SW, ou compartíndoo á aplicación desde outra aplicación. Un ficheiro abierto ou compartido así recházase se supera os 50 MB (10 MB no caso de GeoJSON). **Engadir capa de rede** pide en cambio un nome e un URL `https://` que apunte a un ficheiro KML ou GeoJSON (`http://` tamén funciona no escritorio, pero en Android só para `localhost`); esa capa leva entón o seu propio botón de actualizar na folla. A folla despraza todo como unha soa páxina, así que a lista de capas segue accesible aínda que haxa moitas rexións descargadas. Nas versións de **Google Play**, o botón de actualizar da barra volve descargar dunha vez todas as capas de rede visibles.

O tamaño dunha capa ten límite para protexer a memoria: unha capa GeoJSON de máis de 10 MB e unha KML ou KMZ de máis de 50 MB recházanse ao importar e non se debuxan, e un ficheiro `.json` que non é GeoJSON recházase. Nas versións de **Google Play**, unha capa con máis detalle do que o mapa pode debuxar queda sen debuxar, e unha mensaxe indica o nome da capa.

As capas importadas aparecen na lista cun interruptor para mostrar ou ocultar cada unha e unha opción para eliminala. Cada capa — importada ou superposición integrada — ten o seu propio control deslizante de opacidade mentres está activada, para que unha superposición poida esvaecerse en lugar de só apagarse. Isto funciona na versión Google Play, na versión FOSS e en **Escritorio**, que comparte o mesmo almacén de capas e o mesmo selector de ficheiros.

### Planificador de emprazamentos

O **Planificador de emprazamentos** estima a cobertura radio dun transmisor e debúxaa no mapa como unha superposición codificada por cores. Ábreo desde o botón do Planificador de emprazamentos na barra do mapa, ou desde a páxina de detalles dun nodo con **Estimar cobertura** (só aparece nos nodos con posición coñecida). O formulario ten catro seccións:

- **Emprazamento / Transmisor**: nome, latitude e lonxitude, **Potencia TX (W)**, **Frecuencia (MHz)**, **Altura da antena (m)** e **Ganancia da antena (dBi)**. Chips como **Usar a localización do nodo actual** e **Usar o centro do mapa** enchen as coordenadas.
- **Receptor**: **Sensibilidade do receptor (dBm)** e **Altura do receptor (m)**.
- **Opcións de simulación**: **Alcance máximo (km)**, de 1 a 150.
- **Visualización**: **Paleta de cores**.

Toca **Estimar cobertura** para executalo. A aplicación calcula a estimación por si mesma, usando o modelo de propagación ITU-R P.1812 sobre o terreo de Mapterhorn, tanto en Google Play, FOSS, Escritorio como na aplicación web. O terreo descárgase a primeira vez que se estima unha zona, así que ese paso necesita conexión de rede; se falla, o formulario volve cunha nota para comprobar a conexión. A estimación terminada engádese en **Xestionar capas do mapa** como capa de estimación de cobertura, e o mapa vai até ela.

### Estudo de sinal

O Planificador de emprazamentos prevé a cobertura; o **estudo de sinal** mídea. Activa **Gravar** na parte inferior da folla de capas, despois camiña ou conduce co teu dispositivo. Cada paquete que o dispositivo escoita por LoRa rexístrase coa súa intensidade de sinal (RSSI e SNR) e coa localización do teléfono nese momento. O estudo só escoita: non envía nada á malla.

![Controis do estudo de sinal gravando unha sesión, coa lenda de cores, o interruptor de mapa de calor e dúas sesións listadas](../../assets/screenshots/map_signal_survey.png)

Cada vez que activas **Gravar** comeza unha nova sesión, e desactivalo a termina. A sesión dibúxase no mapa mentres se grava: cadrados de cor ao longo da túa ruta, cada un representando a lectura máis clara tomada dentro del. Os cadrados miden uns 50 m de lado a nivel de rúa e crecen ao afastarte, así que un estudo segue visible a escala da cidade.

- **As cores** valoran o mellor SNR do cadrado fronte ao predefinido de modem coa que se gravou a sesión, a mesma valoración que usa o medidor de sinal: verde é bo, amarelo regular, laranxa malo, e vermello demasiado débil para fiarse. Consulta [Como funciona o medidor de sinal](signal-meter).
- **Toca un cadrado** para ver o seu SNR e RSSI, cantas lecturas contén, cantos nodos se escoitaron alí, e cando chegou a última. Hai liñas que van desde o cadrado a cada nodo escoitado alí directamente, na cor do sinal dese nodo, así que podes ver que nodo cubre cada rúa. Unha liña remata onde o nodo informa da súa posición, coa precisión que comparte; un nodo que non comparte posición non recibe liña.
- **Mostrar como mapa de calor** cambia os cadrados por un brillo suave nas mesmas cores. Cada cor brilla onde a ruta pasou por cadrados desa valoración, así que un lugar onde estiveches un tempo non brilla máis que outro por onde só pasaches en coche. Non se pode tocar os cadrados mentres se ve o mapa de calor.
- **Na [vista de malla AR](#vista-de-malla-ar)** as sesións visibles pintanse no chan arredor de ti.
- **As sesións** listanse debaixo do interruptor, a máis recente primeiro. O ollo mostra ou oculta unha sesión no mapa, o botón de descargar exporta as súas lecturas como CSV a un ficheiro que escolles, e o cesto a borra.

A gravación está desactivada ata que a actives, e mantense activa ata que a desactives ou a aplicación se peche, así que segue usando a localización mentres a aplicación funciona en segundo plano. As lecturas gárdanse por dispositivo. Quedan no teu dispositivo a non ser que as exportes, e inclúense nunha copia de seguridade da base de datos. Unha lectura sitúase onde está o dispositivo: pola propia localización GPS do dispositivo mentres a súa última posición teña menos de 15 segundos, si non pola localización do teléfono se esta ten menos de 15 segundos e unha precisión de 50 m, ou se non indica precisión. Un dispositivo cunha posición fixa, ou un GPS que informa de que está parado, sitúase nesa posición. Para un dispositivo conectado pola rede, úsase a localización do teléfono só mentres o dispositivo non informa dunha posición propia, porque pode estar noutro lugar. Sen ningunha das dúas, non se rexistra nada; a liña debaixo de **Gravar** di que falta, cun botón para dar acceso ou abrir os axustes de localización. A gravación tamén se pausa mentres non hai ningún dispositivo conectado e durante os primeiros 15 segundos despois de conectar. O estudo de sinal funciona en Android, iPhone/iPad e escritorio. Un ordenador non ten localización propia, así que usa só a posición GPS do dispositivo conectado; ata que o dispositivo informe dunha, a liña debaixo de **Gravar** indica que está esperándoa.

## Compartir a posición

### Activar o compartir a posición

O teu nodo comparte a súa posición GPS segundo:
- **Intervalo de difusión** — compartir a posición cun temporizador fixo
- **Posición intelixente** — compartir só cando te moveches o suficiente; **Intervalo mínimo** fixa o tempo mínimo entre difusións e **Distancia mínima** canto debes moverte
- **Posición fixa** — publicar unha latitude, lonxitude e altitude que introduces a man en lugar da lectura GPS
- **Modo GPS** — **Activado**, **Desactivado** ou **Non presente** neste hardware; ofrécese só mentres **Posición fixa** está desactivada

Configura o comportamento da posición en **Axustes → Configuración do dispositivo → Posición**, e ao gardalo o nodo reinicia. Sen conexión, a pantalla abre en modo de só lectura, cun aviso para conectar antes de cambiar nada. Para a lista completa de campos, consulta [Axustes — Dispositivo e usuario](settings-radio-user).

### Consideracións de privacidade

> 🔒 **Privacidade:** Os datos de posición difúndense a todos os nodos do teu canle. Se non queres compartir a túa localización, fixa o **Modo GPS** en **Desactivado**, ou usa unha **Posición fixa** noutro lugar. Para seguir compartindo unha posición sen localizarte con precisión, edita o canle en **Axustes → Canles**, desactiva **Localización precisa** e fixa o control deslizante debaixo: o canle publicará entón unha zona aproximada, mostrada como ± unha distancia, en lugar dun punto exacto. Un canle que non está cifrado de forma segura (unha clave dun byte, a clave predeterminada, ou ningunha clave no canal principal ou nun secundario cuxo principal sexa algunha destas) non pode transportar localización precisa: o interruptor desactívase con «Non dispoñible nun canle que non está cifrado de forma segura», e o control deslizante detense en 15 bits.

## Fontes de mapas

Todas as versións ofrecen un selector de mapa base na barra do mapa. As versións de **Google Play** abren cos tipos de mapa propios de Google; as versións **FOSS** e **Escritorio** abren cos estilos vectoriais de MapLibre. Máis abaixo no selector de mapa base, as tres ofrecen os mesmos mapas base raster:

| Mapa base | Notas |
| --- | --- |
| Normal / Satélite / Terreo / Híbrido | Só Google Play — os tipos de mapa propios de Google |
| Liberty | Predeterminado en FOSS e Escritorio. Mapa vectorial de rúas |
| Positron | Só FOSS e Escritorio. Mapa vectorial de baixo contraste; mantén legibles os marcadores de nodos enriba |
| Dark | Só FOSS e Escritorio. Mapa vectorial adecuado para temas escuros |
| OpenStreetMap | Teselas raster clásicas de rúas |
| OpenTopoMap | Raster topográfico |
| USGS Topo / USGS Imagery | Só cobertura dos EUA |
| Esri Topo / Esri Imagery | Imaxe topográfica e satélite |

As superposicións pódense activar sobre calquera mapa base, desde a folla de capas:

- **Radar meteorolóxico** — reflectividade NOAA NEXRAD (cobertura dos EUA)
- **Sombreado do relevo** — relevo do terreo desde unha fonte de teselas en liña, só en **FOSS** e **Escritorio**; Google Play debuxa o sombreado do relevo desde o terreo sen conexión descargado. Útil para entender por que falla unha ligazón, xa que o alcance LoRa está limitado polo terreo

### Engadir a túa propia fonte de teselas

Calquera punto final de teselas XYZ pode engadirse como mapa base, en todas as versións e no escritorio. Abre **Xestionar fontes de teselas propias** ao pé do selector de mapa base e pega unha plantilla de URL usando `{z}`, `{x}` e `{y}` — e `{s}` se o provedor usa subdominios rotativos. Por exemplo, un servizo cartográfico nacional:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

En **Android** a plantilla debe usar `https://`; o `http://` simple só funciona para `localhost`.

As teselas gárdanse en caché no disco, así que desprazar o mapa non volve descargar o que acabas de ver.

En **Android**, a mesma pantalla tamén importa un arquivo `.mbtiles` local para uso totalmente sen conexión.

Nas versións **FOSS**, selecciona primeiro un mapa base vectorial — Liberty, Positron ou Dark —, xa que unha descarga se define sobre un estilo vectorial e **Iniciar descarga** queda desactivado sobre un raster. Encadra na pantalla a zona que queres, despois toca **Iniciar descarga** na sección **Xestor de caché** da folla de capas: iso crea un paquete en pausa que cubre o zoom actual máis dous niveis máis de detalle. Preme play na fila do paquete para descargalo. Mentres se abre a base de datos sen conexión, a sección mostra unha barra de progreso. Se non se pode abrir, a sección di **Os mapas sen conexión non están dispoñibles neste dispositivo** e **Iniciar descarga** queda desactivado. Se a zona non se pode gardar, a sección di **Non se puido gardar esta zona para uso sen conexión**.

Nas versións de **Google Play**, a sección **Xestor sen conexión** da folla de capas descarga as súas propias rexións sen conexión — auga, estradas e límites administrativos extraídos do conxunto público de mapas base de Protomaps, debuxados directamente como formas do mapa en lugar de teselas raster. Encadra a zona que queres, toca **Iniciar descarga**, e cando remate activa **Mostrar no mapa** para debuxala. O interruptor está desactivado por defecto, así que unha descarga nunca tapa o mapa en vivo sen que llo pidas. Sen rede, tamén indica os lugares e as masas de auga visibles. **Escritorio** non ten descargas de mapa base sen conexión, aínda que o terreo sen conexión descrito a continuación si funciona alí.

### Terreo sen conexión

O sombreado do relevo e as curvas de nivel tamén se poden descargar para uso sen conexión, así que unha zona descargada segue mostrando por que falla unha ligazón cando non hai rede. Os datos do terreo proveñen de Mapterhorn e aparecen acreditados no mapa. Nas versións de **Google Play**, cada rexión descargada na lista do **Xestor sen conexión** ten un botón **Descargar terreo**. O terreo engádese a esa rexión e comparte o seu límite de almacenamento, e unha zona demasiado grande para o terreo pídelle que amplíe ou escolla unha rexión máis pequena. Cando o terreo está descargado, o botón cede o paso aos interruptores **Sombreado do relevo** e **Curvas de nivel**, ambos desactivados ata que os actives. O sombreado do relevo debúxase a toda forza ata un nivel de zoom máis aló do terreo máis detallado descargado para ese punto, esvaécese a metade de forza a dous niveis e desaparece a tres; as curvas de nivel seguen debuxándose. Nas versións de Google Play, activar **Sombreado do relevo** ofrece tamén **Sombrear os vales**, desactivado por defecto, que escurece os vales e as gargantas segundo o pouco ceo que ven, sexa cal sexa a dirección á que miran a luz. Nas versións **FOSS** e **Escritorio**, a folla de capas ten unha sección propia de **Terreo sen conexión**: encadra a zona, toca **Iniciar descarga**, e a partir de entón o sombreado do relevo e as curvas de nivel debúxanse automaticamente sempre que a zona descargada estea na pantalla.

### Sen conexión

Cando o dispositivo non ten conexión de rede, aparece sobre o mapa unha píldora que di **Sen conexión — mostrando datos do mapa en caché**. Nas versións de **Google Play**, se importaches un arquivo `.mbtiles` local, o mapa cambia a el automaticamente no momento en que cae a rede — sen interruptor que lembrar — e volve cando recuperas a conexión, sempre que non escollesses entre tanto outro mapa base. Nas versións **FOSS**, unha zona sen conexión descargada segue renderizándose por si mesma; a píldora alí é só informativa. **Escritorio** descarga terreo sen conexión pero non paquetes de mapa base, así que a píldora tamén é alí só informativa.

## Temas relacionados

- [Nodos](nodes) — ver e filtrar a lista de nodos
- [Métricas dos nodos](node-metrics) — calidade do sinal e historial de posicións de nodos concretos
- [Descubrimento local de mallas](discovery) — traza de ruta e información de veciños para entender a topoloxía da malla
- [Unidades e idioma](units-and-locale) — formatos de distancia e coordenadas

## Capa de propagación

Os axustes das capas do mapa teñen unha sección **Propagación (previsión do tempo)**: unha capa de cor mostra onde o tempo amplía o alcance da túa banda radio. Ofrece unha escolla de tipo, un control deslizante de transparencia, un control deslizante de hora (unha previsión de 24 horas) e actualización automática. Descrición: [Funcións MT_SW](mt-sw-features). Datos: Open-Meteo.com (CC BY 4.0). A previsión descárgase por **zonas**: podes engadir varias (ata 8), máis pequenas, máis grandes, máis ou menos detalladas (**Engadir zona para esta vista**, con escolla de detalle: normal, detallado, moi detallado). As zonas poden solaparse; onde o fan, debúxase por enriba a de malla máis fina. Cada zona pode ter nome (un campo de nome ao engadila; as que non o teñen chámanse «Zona 1, 2…»), e cando hai varias, os seus contornos debúxanse no mapa. Cada zona elimínase por separado co seu botón de cesto, e **Actualizar todas as zonas** descarga todas de unha vez, cada unha dentro dos seus propios límites. As zonas gárdanse no dispositivo; a actualización automática actualízaas todas xuntas cando a previsión máis antiga ten xa algunhas horas.
