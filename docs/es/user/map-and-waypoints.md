---
title: Mapa y waypoints
parent: Guía del usuario
nav_order: 6
last_updated: 2026-12-22
description: Ver las posiciones de los nodos en el mapa, crear y compartir waypoints, gestionar capas del mapa, Site Planner y estudios de señal, y controlar el uso compartido de la posición y la privacidad.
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

# Mapa y waypoints

La pantalla del mapa muestra las posiciones geográficas de los nodos de tu malla, junto con los waypoints compartidos.

En la aplicación web, el mapa, los mapas de nodos, las rutas, el mapa de traceroute y el mapa de descubrimiento funcionan con MapLibre, y el [Site Planner](#site-planner) y las [capas del mapa](#capas-del-mapa) también funcionan ahí. Los archivos importados y las estimaciones de cobertura duran hasta que recargues o cierres la pestaña del navegador, y los archivos `.kmz` no se pueden importar. Los mapas sin conexión y las descargas de terreno solo están disponibles en las aplicaciones de Android y de escritorio.

## Vista del mapa

El mapa muestra:
- **Posiciones de los nodos**: marcadores de colores para cada nodo que informa de su ubicación
- **Waypoints**: puntos de interés compartidos
- **Tu posición**: tu ubicación GPS actual

### Marcadores de nodo

Cada nodo que informa de una posición se muestra como un marcador de **etiqueta de nodo** con el nombre corto del nodo. La etiqueta tiene el color de la identidad propia del nodo (un color estable derivado de su número de nodo): la misma etiqueta que en la lista de nodos, así que un nodo se ve igual en todas partes. El color del marcador **no** indica si el nodo está en línea o desconectado. Cuando la posición de un nodo se actualiza en directo, su marcador parpadea brevemente. Tocar una etiqueta abre los detalles de ese nodo.

### Controles del mapa

- **Zoom**: pellizca o usa los botones +/-
- **Desplazar**: arrastra para explorar
- **Centrar**: toca el botón de ubicación para seguir tu posición
- **Tocar un nodo**: toca un marcador de nodo para ver sus detalles

La barra de herramientas flotante da acceso rápido a la brújula, a los selectores de tipo de mapa y de capas, a los filtros de nodos, a Site Planner y al seguimiento de la ubicación. Toca la brújula para volver a orientar el norte arriba, o toca el botón de ubicación para seguir tu posición actual. Mientras el mapa te sigue, la brújula activa o desactiva en su lugar el bloqueo de rumbo, de modo que el mapa gira con el teléfono. En las versiones de **Google Play** aparece un botón de actualizar junto a ellos mientras se muestra una capa de red; en **FOSS** y **Escritorio**, actualiza una capa de red desde su propia fila en la hoja de capas.

![Barra de herramientas flotante del mapa con controles de brújula, filtro, actualizar y ubicación](../../assets/screenshots/map_controls_overlay.png)

### Filtrar el mapa

Toca el botón de filtro de la barra de herramientas flotante para abrir **Filtrar mapa**. **Mostrar** controla lo que se dibuja: **Solo favoritos**, **Mostrar waypoints**, **Mostrar círculos de precisión** y un control deslizante que oculta los nodos de los que no se ha sabido nada recientemente. **Roles de nodo** es un chip por cada rol de dispositivo, más **Todos** para mostrar cada rol; un chip seleccionado significa que ese rol se muestra. **Nodos** reduce aún más el conjunto con **Ocultar nodos desconectados**, **Solo mostrar nodos directos**, **Solo firmados**, **Solo cifrados**, **Excluir MQTT**, **Mostrar nodos ignorados** e **Incluir desconocidos**: las mismas reglas que los [filtros](nodes) de la lista de nodos.

Un punto en el botón de filtro indica que al menos un filtro está ocultando nodos: revísalo antes de concluir que la malla está tranquila. Desactivar **Mostrar waypoints** oculta todos los waypoints, incluidos los tuyos. **Mostrar nodos ignorados** los añade al mapa en lugar de mostrar solo ellos, a diferencia de **Mostrar solo nodos ignorados** de la lista de nodos.

## Vista de malla en RA

La vista de malla dibuja nodos y waypoints sobre la cámara del teléfono, cada uno en la dirección y a la altura en que se encuentra, con su distancia y la antigüedad de su posición. Necesita una cámara trasera y un sensor de orientación, así que solo aparece en teléfonos Android que tengan ambos, tanto en las versiones de Google Play como en las FOSS. No está disponible en Escritorio. Al abrirla, pide acceso a la cámara y luego a la ubicación.

Toca el botón de la vista de malla (**Abrir vista de malla**) entre los botones del mapa, junto al planificador, para ver toda la malla. La vista se abre primero como **panorama del terreno**: el horizonte en todas las direcciones tal como se ve desde donde está tu nodo (su posición y su altura), con los nodos colocados frente a él. Cambias el lugar con el botón «Desde»: tu nodo (el predeterminado), este teléfono, cualquier otro nodo con posición o una posición que escribas a mano. La altura de la antena se calcula por defecto a partir de la altitud del nodo («Desde nodo») y se puede fijar a mano (2, 5, 10, 20, 30 m). Los nodos se dibujan como en el mapa (una insignia de color con el nombre corto) con un contorno **verde** cuando están por encima de la cresta que tienen delante y **rojo** cuando una cresta los oculta. Arrastra para girar la vista, elige el rango del terreno (2, 5, 15, 25, 40, 80 o 100 km; solo carga terreno) y, por separado, «Nodos hasta» (25, 50, 100, 200, 500 o 1000 km; 100 km por defecto; los nodos más allá del rango del terreno se siguen dibujando y solo los ocultan las colinas dentro del terreno cargado), y toca un nodo para abrir sus detalles. «Opciones» fija la altura de las antenas de los nodos mostrados, el factor de horizonte de radio (4/3, o 1 para uno puramente geométrico), el campo de visión (60°–360°), y mostrar solo los nodos a la vista y los nombres. En «Opciones» también puedes activar **Edificios** (desactivado por defecto): el horizonte se eleva con los edificios de OpenStreetMap. Los descargas una vez («Descargar edificios», alrededor de tu radio conectada: todos los edificios hasta 15 km, solo los altos —ocho plantas o 20 m en adelante— a 25, 50 o 100 km) y se leen desde el dispositivo, así que abrir el panorama sigue siendo rápido; «Eliminar edificios guardados» los borra. Es solo geometría: un nodo a la vista puede seguir fuera del alcance de radio, algo que decide el perfil de enlace del planificador. El terreno procede de la misma fuente que el planificador (hace falta internet) y el método procede de la vista Horizon de MeshRF (GPL-3.0). El icono de cámara de la parte superior cambia a la vista de cámara descrita más abajo, y desde la cámara se vuelve al panorama. Una ruta o un traceroute se abren directamente en la vista de cámara. La vista se filtra con los mismos ajustes de **Filtrar mapa** que el mapa. El menú de mantener pulsado de la lista de nodos, la página de detalles de un nodo, su hoja de brújula, su registro de posiciones y un mapa de traceroute también abren la vista. Si se abre desde un nodo, muestra solo ese nodo, más la ruta o el recorrido desde el que llegaste. El panorama gira con el teléfono (el botón **Brújula**; tocar la vista desactiva la brújula para que mires alrededor con la mano). El botón **Mover** muestra el mismo mapa que el principal (mapa base, zoom, nodos como insignias de color) con una cruz en el centro: muévela y suelta, y el panorama se vuelve a dibujar desde el nuevo lugar, en cualquier punto de la zona (**Volver a mi nodo** restablece el lugar predeterminado). El interruptor **Solo favoritos** de «Opciones» muestra solo los nodos favoritos. Los nodos que no informan de una posición exacta reciben **círculos de precisión**: un círculo en el suelo en el mapa de movimiento, y un óvalo del tamaño de la duda en el panorama; desactívalos en «Opciones». El rango, las alturas de antena, el factor de horizonte de radio y el rango de nodos se recuerdan. La vista usa los mismos colores que el resto de la aplicación. «Opciones» también contiene **Terreno sin conexión**: el botón «Guardar terreno» guarda en el dispositivo el terreno alrededor del lugar desde el que miras, para cada rango hasta el elegido en «Cuánto terreno guardar» (2, 5, 15, 25, 40, 80 o 100 km; 100 km por defecto) (ocupa entre unas diez y unas decenas de MB, y se muestra el tamaño). El terreno guardado funciona sin internet, y tanto el panorama como el planificador de enlaces lo usan; «Eliminar terreno guardado» lo borra. El aspecto del terreno (crestas suavizadas, neblina de valle, textura de roca, bosques, luz cálida de sol bajo) depende del ajuste **Calidad del panorama** de «Más opciones»: _Automática_ (por defecto: empieza en la mejor y baja sola cuando la imagen se entrecorta), _Mejor_, _Muy buena_ o _Buena_ (ligera). Una elección manual desactiva el modo automático. Las crestas tienen un degradado de cristal con un contorno claro; la textura de roca y bosque (grano y bosque oscuro en las laderas) se activa por separado con el ajuste **Textura de roca y bosque** (desactivado por defecto).

- **Toca** un nodo para abrir su página de detalles, o un waypoint para abrir su información.
- **Mantén pulsado** un nodo o waypoint para encontrarlo. La vista indica cuánto girar e inclinar, el teléfono emite un tic a medida que te acercas, y parpadea una vez cuando estás sobre el objetivo.
- Un nodo cuya incertidumbre de posición cubre tu propio lugar no tiene una dirección significativa, así que aparece en el radar de la parte inferior. Apunta el teléfono hacia abajo para agrandar el radar.
- Los perímetros de los waypoints (geovallas) aparecen delineados, y la vista indica cuándo estás dentro de uno.
- Las sesiones de [estudio de señal](#estudio-de-señal) mostradas en el mapa se pintan en el suelo a tu alrededor, con los mismos colores, hasta unos 300 m. Mientras un estudio está grabando, la vista lo indica con su número de lecturas, para que puedas recorrer una ruta y ver cómo se llena la cobertura.

Cuando la posición de tu teléfono no tiene altitud, los objetivos aparecen a tu mismo nivel y la vista indica que la elevación es aproximada. Sin acceso a la cámara, o cuando el teléfono está demasiado caliente, la vista sigue funcionando como una brújula.

## Waypoints

Los waypoints son puntos de interés compartidos, visibles para todos los miembros de tu malla.

### Crear un waypoint

Tu nodo debe estar conectado: el mapa ignora una pulsación prolongada cuando no lo está, porque guardar un waypoint implica difundirlo.

1. Mantén pulsado el mapa en la ubicación deseada.
2. Escribe un nombre y una descripción opcional.
3. Elige un icono o emoji para el waypoint.
4. Toca **Enviar** para compartirlo con la malla.

Los waypoints siempre se difunden a toda la malla en el canal principal. A diferencia de un mensaje, un waypoint no puede dirigirse a un solo canal ni enviarse como mensaje directo.

### Propiedades del waypoint

| Propiedad | Descripción |
|----------|-------------|
| Nombre | Identificador corto (máximo 29 caracteres) |
| Descripción | Descripción opcional más larga |
| Icono | Emoji visual del marcador en el mapa |
| Bloqueado | Si está bloqueado, solo quien lo creó puede editarlo o eliminarlo |
| Caducidad | Fecha y hora opcionales de eliminación automática |
| Geovalla | Zona opcional de alerta de entrada o salida; consulta [Geovallas de waypoints](#geovallas-de-waypoints) |

### Caducidad del waypoint

Un waypoint permanece hasta que se elimine, a menos que actives **Caduca** en el editor de waypoints. El interruptor fija la caducidad a ocho horas vista; cámbiala con los selectores de **Fecha** y **Hora**. Cuando pasa ese momento, el waypoint se elimina, lo que resulta útil para marcadores temporales como puntos de reunión, peligros o lugares de encuentro.

Los waypoints caducados se ocultan automáticamente del mapa para que no saturen la pantalla. La cuenta atrás de caducidad se basa en la hora absoluta que elegiste, no en una duración desde que se creó o recibió el waypoint.

### Geovallas de waypoints

Cualquier waypoint también puede definir una **geovalla**, una zona de alerta, para que tú u otros reciban un aviso cuando un nodo entra en ella o sale de ella:

1. Fija un **radio de geovalla** con los chips predefinidos (o **Desactivado** para apagarla), o toca **Definir área en el mapa** y luego el mapa en el punto al que debe llegar el círculo alrededor del pin (radio propio).
2. Una vez fijada una zona, activa **Avisar al entrar** y/o **Avisar al salir**.
3. Opcionalmente, activa **Solo favoritos** para limitar las alertas a tus nodos favoritos.

Como los waypoints (y sus geovallas) se difunden a toda la malla, solo el **creador** recibe alertas por defecto. Si alguien más te comparte un waypoint con geovalla, su vista de detalles ofrece una opción **Avisarme de los cruces** para que también recibas alertas de entrada y salida.

### Gestionar waypoints

- Toca un waypoint para ver su nombre, descripción y radio de geovalla. En las versiones de **Google Play**, el primer toque abre la burbuja de información del marcador; toca la burbuja para abrir el propio waypoint.
- Los **waypoints bloqueados** solo pueden ser modificados en la malla por el nodo que los bloqueó.
- Los waypoints desbloqueados pueden ser editados por cualquier miembro de la malla mientras esté conectado a un nodo; al guardar se vuelve a difundir el waypoint.
- Al confirmar una eliminación se borra tu propia copia. Para quitarlo también del mapa de todos los demás, selecciona **Eliminar para todos** en el diálogo de eliminación; esa casilla aparece solo en un waypoint que puedes modificar (desbloqueado, o bloqueado por ti) y solo mientras estás conectado.

## Capas del mapa

Toca el icono de capas del mapa para abrir **Gestionar capas del mapa**. Ahí importas tus propias superposiciones en formato `.kml`, `.kmz` o GeoJSON, incluidas las superposiciones terrestres KMZ (imágenes georreferenciadas, como mapas topográficos o aéreos exportados), que se dibujan en sus límites indicados. Añade una eligiendo un archivo con **Añadir capa**, abriendo un archivo con MT_SW o compartiéndolo a la aplicación desde otra. Un archivo abierto o compartido de este modo se rechaza si supera los 50 MB (10 MB para GeoJSON). **Añadir capa de red** pide un nombre y una URL `https://` que apunte a un archivo KML o GeoJSON (`http://` también funciona en Escritorio, pero en Android solo para `localhost`); esa capa tiene después su propio botón de actualizar en la hoja. La hoja se desplaza como una sola página, así que la lista de capas sigue accesible aunque haya muchas regiones descargadas. En las versiones de **Google Play**, el botón de actualizar de la barra de herramientas vuelve a descargar todas las capas de red visibles a la vez.

El tamaño de una capa está limitado para proteger la memoria: una capa GeoJSON de más de 10 MB y una KML o KMZ de más de 50 MB se rechazan al importarla y no se dibujan, y un archivo `.json` que no sea GeoJSON se rechaza. En las versiones de **Google Play**, una capa con más detalle del que el mapa puede dibujar se deja sin dibujar, y un mensaje indica el nombre de la capa.

Las capas importadas aparecen con un interruptor para mostrar u ocultar cada una y una opción para eliminarla. Cada capa —importada o superposición integrada— tiene su propio control deslizante de opacidad mientras está activada, así que una superposición puede atenuarse en lugar de solo apagarse. Esto funciona en la versión de Google Play, en la versión FOSS y en **Escritorio**, que comparte el mismo almacén de capas y el mismo selector de archivos.

### Site Planner

**Site Planner** estima la cobertura de RF de un transmisor y la dibuja en el mapa como una superposición codificada por colores. Ábrelo desde el botón de Site Planner de la barra de herramientas del mapa, o desde la página de detalles de un nodo con **Estimar cobertura** (solo se muestra para nodos con posición conocida). El formulario tiene cuatro secciones:

- **Sitio / transmisor**: nombre, latitud y longitud, **Potencia TX (W)**, **Frecuencia (MHz)**, **Altura de antena (m)** y **Ganancia de antena (dBi)**. Chips como **Usar ubicación actual del nodo** y **Usar centro del mapa** rellenan las coordenadas.
- **Receptor**: **Sensibilidad del receptor (dBm)** y **Altura del receptor (m)**.
- **Opciones de simulación**: **Alcance máximo (km)**, de 1 a 150.
- **Pantalla**: **Paleta de colores**.

Toca **Estimar cobertura** para ejecutarlo. La aplicación calcula la estimación por sí misma, usando el modelo de propagación ITU-R P.1812 sobre el terreno de Mapterhorn, tanto en Google Play como en FOSS, Escritorio y la aplicación web. El terreno se descarga la primera vez que se estima una zona, así que ese paso necesita conexión de red; si falla, el formulario vuelve con una nota para que compruebes tu conexión. La estimación terminada se añade en **Gestionar capas del mapa** como una capa de estimación de cobertura, y el mapa se desplaza hasta ella.

### Estudio de señal

Site Planner predice la cobertura; el **estudio de señal** la mide. Activa **Grabar** en la parte inferior de la hoja de capas y luego camina o conduce con tu radio. Cada paquete que la radio escucha por LoRa se registra con su intensidad de señal (RSSI y SNR) y la ubicación de tu teléfono en ese momento. El estudio solo escucha: no envía nada a la malla.

![Controles del estudio de señal grabando una sesión, con la leyenda de colores, el interruptor de mapa de calor y dos sesiones en la lista](../../assets/screenshots/map_signal_survey.png)

Cada vez que activas **Grabar** empieza una sesión nueva, y desactivarlo la termina. La sesión se dibuja en el mapa mientras graba: cuadrados de color a lo largo de tu ruta, cada uno representa la lectura más clara tomada dentro de él. Los cuadrados miden unos 50 m a nivel de calle y crecen al alejar el zoom, así que un estudio sigue siendo visible a escala de ciudad.

- **Los colores** valoran el mejor SNR del cuadrado frente al preajuste de módem con el que se grabó la sesión, la misma valoración que usa el medidor de señal: verde es bueno, amarillo regular, naranja malo y rojo demasiado débil para confiar en él. Consulta [Cómo funciona el medidor de señal](signal-meter).
- **Toca un cuadrado** para ver su SNR y RSSI, cuántas lecturas contiene, cuántos nodos se escucharon allí y cuándo llegó la última. Desde el cuadrado salen líneas hasta cada nodo escuchado directamente allí, en el color de la señal de ese nodo, para que veas qué nodo cubre cada calle. Una línea termina donde el nodo informa de su posición, con la precisión que comparte; un nodo que no comparte posición no tiene línea.
- **Mostrar como mapa de calor** sustituye los cuadrados por un resplandor suave en los mismos colores. Cada color brilla donde la ruta pasó por cuadrados de esa valoración, así que un punto en el que te quedaste un rato no brilla más que uno por el que solo pasaste en coche. Los cuadrados no se pueden tocar mientras se muestra el mapa de calor.
- **En la [vista de malla en RA](#vista-de-malla-en-ra)** las sesiones visibles se pintan en el suelo a tu alrededor.
- **Las sesiones** aparecen en una lista debajo del interruptor, de la más reciente a la más antigua. El ojo muestra u oculta una sesión en el mapa, el botón de descarga exporta sus lecturas como CSV a un archivo que eliges, y la papelera la elimina.

La grabación está desactivada hasta que la actives, y sigue activa hasta que la desactives o se cierre la aplicación, así que sigue usando la ubicación mientras la aplicación se ejecuta en segundo plano. Las lecturas se guardan por radio. Permanecen en tu dispositivo a menos que las exportes, y se incluyen en una copia de seguridad de la base de datos. Una lectura se coloca donde está la radio: por el GPS propio de la radio mientras su última posición tenga menos de 15 segundos; si no, por la posición de tu teléfono si tiene menos de 15 segundos y una precisión de 50 m, o si no informa de ninguna precisión. Una radio con posición fija, o un GPS que informa de que está quieto, se coloca en esa posición. Para una radio conectada por red, la ubicación del teléfono solo se usa mientras la radio no informe de una posición propia, ya que la radio puede estar en otro lugar. Si no hay ninguna de las dos, no se registra nada; la línea bajo **Grabar** indica qué falta, con un botón para conceder acceso o abrir los ajustes de ubicación. La grabación también se pausa mientras no hay ninguna radio conectada y durante los primeros 15 segundos tras conectar. El estudio de señal funciona en Android, iPhone/iPad y escritorio. Un ordenador no tiene ubicación propia, así que usa solo la posición GPS de la radio conectada; hasta que la radio informe de una, la línea bajo **Grabar** indica que está esperando.

## Compartir posición

### Activar el uso compartido de la posición

Tu nodo comparte su posición GPS según:
- **Intervalo de difusión**: comparte la posición con un temporizador fijo
- **Posición inteligente**: comparte solo cuando te has movido lo suficiente; **Intervalo mínimo** fija el espacio más corto entre difusiones y **Distancia mínima** cuánto debes moverte
- **Posición fija**: publica una latitud, longitud y altitud que escribes a mano en lugar de la lectura GPS
- **Modo GPS**: **Activado**, **Desactivado** o **No presente** en este hardware; se ofrece solo mientras **Posición fija** está desactivada

Configura el comportamiento de la posición en **Ajustes → Configuración del dispositivo → Posición**; al guardarlo, el nodo se reinicia. Sin conexión, la pantalla se abre en modo de solo lectura, con un aviso para conectarte antes de cambiar nada. Para la lista completa de campos, consulta [Ajustes — Radio y usuario](settings-radio-user).

### Consideraciones de privacidad

> 🔒 **Privacidad:** La posición se difunde a todos los nodos de tu canal. Si no quieres que se comparta tu ubicación, fija **Modo GPS** en **Desactivado**, o usa una **Posición fija** en otro lugar. Para seguir compartiendo una posición sin señalarte con precisión, edita el canal en **Ajustes → Canales**, desactiva **Ubicación precisa** y ajusta el control deslizante debajo: el canal entonces publica un área aproximada, mostrada como ± una distancia, en lugar de un punto exacto. Un canal que no está cifrado de forma segura (una clave de un byte, la clave predeterminada o ninguna clave en el canal principal o en un secundario cuyo principal sea uno de estos) no puede transmitir la ubicación precisa: el interruptor se desactiva con «No disponible en un canal que no está cifrado de forma segura», y el control deslizante se detiene en 15 bits.

## Fuentes de mapa

Todas las versiones ofrecen un selector de mapa base desde la barra de herramientas del mapa. Las versiones de **Google Play** se abren con los tipos de mapa propios de Google; las versiones **FOSS** y **Escritorio**
se abren con los estilos vectoriales de MapLibre. Más abajo en el selector de mapa base, las tres ofrecen
los mismos mapas base ráster:

| Mapa base | Notas |
| --- | --- |
| Normal / Satélite / Terreno / Híbrido | Solo Google Play: los tipos de mapa propios de Google |
| Liberty | Predeterminado en FOSS y Escritorio. Mapa vectorial de calles |
| Positron | Solo FOSS y Escritorio. Mapa vectorial de bajo contraste; mantiene legibles los marcadores de nodo encima |
| Dark | Solo FOSS y Escritorio. Mapa vectorial adecuado para temas oscuros |
| OpenStreetMap | Teselas clásicas de calles en ráster |
| OpenTopoMap | Topográfico en ráster |
| USGS Topo / USGS Imagery | Solo cobertura de EE. UU. |
| Esri Topo / Esri Imagery | Topográfico e imágenes de satélite |

Las superposiciones se pueden activar sobre cualquier mapa base, desde la hoja de capas:

- **Radar meteorológico**: reflectividad NOAA NEXRAD (cobertura de EE. UU.)
- **Sombreado del relieve**: relieve del terreno desde una fuente de teselas en línea, solo en **FOSS** y **Escritorio**;
  Google Play dibuja el sombreado desde el terreno sin conexión descargado. Útil para entender por qué falla un enlace,
  ya que el alcance LoRa está limitado por el terreno

### Añadir tu propia fuente de teselas

Cualquier punto final de teselas XYZ se puede añadir como mapa base, en todas las versiones y en escritorio. Abre **Gestionar
fuentes de teselas personalizadas** al pie del selector de mapa base y pega una plantilla de URL con `{z}`, `{x}`
e `{y}`, y además `{s}` si el proveedor usa subdominios rotativos. Por ejemplo, un servicio cartográfico nacional:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

En **Android**, la plantilla debe usar `https://`; el `http://` simple solo funciona para `localhost`.

Las teselas se guardan en caché en disco, así que al desplazarte no se vuelve a descargar lo que acabas de ver.

En **Android**, la misma pantalla también importa un archivo local `.mbtiles` para uso totalmente sin conexión.

En las versiones **FOSS**, selecciona primero un mapa base vectorial —Liberty, Positron o Dark—, porque una descarga se
define sobre un estilo vectorial y **Iniciar descarga** permanece desactivado sobre uno ráster. Encuadra en pantalla la
zona que quieras y luego toca **Iniciar descarga** en la sección **Gestor de caché** de la hoja de capas: eso crea un
paquete en pausa que cubre el zoom actual y dos niveles más de detalle. Pulsa play en la fila del paquete para descargarlo.
Mientras se abre la base de datos sin conexión, la sección muestra una barra de progreso. Si no se puede abrir,
la sección indica **Los mapas sin conexión no están disponibles en este dispositivo** y **Iniciar descarga** permanece
desactivado. Si la zona no se puede guardar, la sección indica **No se pudo guardar esta zona para uso sin conexión**.

En **Google Play**, la sección **Gestor sin conexión** de la hoja de capas descarga sus propias regiones sin conexión: agua,
carreteras y límites administrativos extraídos del conjunto público de datos de Protomaps, dibujados directamente como
formas en el mapa en lugar de teselas ráster. Encuadra la zona que quieras, toca **Iniciar descarga** y, cuando termine, activa
**Mostrar en el mapa** para dibujarla. El interruptor está desactivado por defecto, así que una descarga nunca tapa
el mapa en directo sin que lo pidas. Sin red, también indica los lugares y las masas de agua visibles. **Escritorio** no tiene
descargas de mapas base sin conexión, aunque el terreno sin conexión que se describe a continuación sí funciona allí.

### Terreno sin conexión

El sombreado y las curvas de nivel pueden descargarse también para uso sin conexión, así que una zona descargada sigue mostrando por qué
falla un enlace cuando no hay red. Los datos del terreno proceden de Mapterhorn y se acreditan en el mapa. En **Google Play**, cada
región descargada de la lista **Gestor sin conexión** tiene un botón **Descargar terreno**. El terreno se asocia a esa región y comparte
su límite de almacenamiento, y una zona demasiado grande para el terreno te pide que acerques el zoom o elijas una región más pequeña.
Una vez descargado el terreno, el botón da paso a los interruptores **Sombreado del relieve** y **Curvas de nivel**, ambos desactivados
hasta que los actives. El sombreado se dibuja con toda su intensidad hasta un nivel de zoom más allá del terreno más detallado
descargado para ese punto, se atenúa a la mitad de intensidad a dos niveles más y desaparece a los tres; las curvas de nivel siguen
dibujándose. En **Google Play**, al activar **Sombreado del relieve** también aparece **Sombrear valles**, desactivado por defecto,
que oscurece los valles y desfiladeros según el cielo que ven, sea cual sea la orientación respecto a la luz. En las versiones **FOSS**
y **Escritorio**, la hoja de capas tiene una sección propia de **Terreno sin conexión**: encuadra la zona, toca **Iniciar descarga**,
y el sombreado y las curvas de nivel se dibujan automáticamente desde entonces, siempre que la zona descargada esté a la vista.

### Uso sin conexión

Aparece una píldora con el texto **Sin conexión: mostrando datos de mapa en caché** sobre el mapa siempre que el dispositivo
no tenga conexión de red. En las versiones de **Google Play**, si has importado un archivo `.mbtiles` local,
el mapa cambia a él automáticamente en cuanto se corta la red —sin ningún interruptor que recordar— y vuelve a cambiar
cuando te reconectas, siempre que no hayas elegido otro mapa base entre medias. En las versiones **FOSS**, un
área sin conexión descargada sigue renderizándose por sí sola; allí la píldora es solo informativa. **Escritorio**
descarga terreno sin conexión pero no paquetes de mapas base, así que la píldora también es solo informativa allí.

## Temas relacionados

- [Nodos](nodes): ver y filtrar tu lista de nodos
- [Métricas de nodo](node-metrics): calidad de señal e historial de posición de nodos individuales
- [Descubrimiento de malla local](discovery): traceroute e información de vecinos para entender la topología de la malla
- [Unidades e idioma](units-and-locale): formatos de visualización de distancias y coordenadas

## Capa de propagación

Los ajustes de capas del mapa tienen una sección **Propagación (pronóstico del tiempo)**: una capa de color muestra dónde el tiempo amplía el alcance de tu banda de radio. Tiene una elección de tipo, un control deslizante de transparencia, un control deslizante de hora (un pronóstico de 24 horas) y actualización automática. Descripción: [Funciones de MT_SW](mt-sw-features). Datos: Open-Meteo.com (CC BY 4.0). El pronóstico se descarga por **zonas**: puedes añadir varias (hasta 8), más pequeñas, más grandes, con más o menos detalle (**Añadir zona para esta vista**, con una elección de detalle: normal, detallado, muy detallado). Las zonas pueden solaparse; donde lo hagan, se dibuja encima la de cuadrícula más fina. Cada zona puede tener un nombre (un campo de nombre al añadirla; las que no tienen nombre se llaman «Zona 1, 2…»), y con varias de ellas sus contornos se dibujan en el mapa. Cada zona se elimina por separado con su botón de papelera, y **Actualizar todas las zonas** descarga todas a la vez, cada una dentro de sus propios límites. Las zonas se guardan en el dispositivo; la actualización automática las actualiza todas juntas cuando el pronóstico más antiguo tiene unas pocas horas.
