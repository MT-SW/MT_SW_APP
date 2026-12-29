---
title: Nodos
parent: Guía del usuario
nav_order: 4
last_updated: 2026-12-22
description: Explora, filtra y ordena los nodos de la malla: ver detalles, calidad de señal, roles y acciones rápidas.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Nodos

La pantalla de Nodos muestra cada nodo visible en tu malla.

## Lista de nodos

La lista de nodos muestra todos los nodos que tu nodo ha oído, incluyendo:
- **Nombre del nodo**: el nombre largo del nodo, o el nombre visible que le hayas puesto (consulta [Nombres visibles](#nombres-visibles))
- **Nombre corto**: identificador de 4 caracteres
- **Calidad de señal**: SNR, RSSI y una palabra de calidad, que solo aparecen para los nodos que tu nodo oyó directamente. En el diseño Completo, un nodo alcanzado a través de un relé muestra aquí su número de saltos; un nodo oído solo por MQTT no muestra ninguno de los dos
- **Última escucha**: tiempo desde la última comunicación
- **Distancia**: distancia estimada (si se comparten posiciones)
- **Elevación**: altitud según la última posición del nodo, que solo aparece cuando esa posición la incluye
- **Batería**: nivel de batería del nodo remoto (si la telemetría está activada)

### Elegir qué muestra la lista

La lista tiene dos densidades, configuradas en **Ajustes → Diseño de nodos**. **Completo** muestra todos los campos que un nodo ha informado y oculta los que no ha informado. **Compacto** cabe más nodos en pantalla y te deja elegir tú los campos: **Energía**, **Hora de última escucha**, **Hora relativa de última escucha**, **Distancia y rumbo**, **Saltos de distancia**, **Señal (solo directa)**, **Canal** y **Dispositivo y rol**. El interruptor **Métricas de entorno** se aplica a ambas densidades. Una vista previa encima de los interruptores muestra el efecto antes de salir de la pantalla.

### Datos extra bajo un nodo

La línea extra bajo cada nodo tiene tres partes, que se activan en **Ajustes → Diseño de nodos**:

- **Métricas de entorno**: voltaje e intensidad del sensor (del paquete de telemetría de entorno o de energía; el voltaje junto al porcentaje de batería no se repite) arriba, y todos los sensores meteorológicos debajo (temperatura, humedad, presión, viento, lluvia, luz, UV y otros). Ocupa tantas líneas como haga falta.
- **Estadísticas extra → Éter**: con etiquetas cortas (sin ellas cuando «Solo iconos» está activado). Un nodo con número de saltos muestra estos datos solo como iconos, desde el lado derecho de la línea «Saltos», sin línea extra: utilización del canal y tiempo en antena (para nodos distintos del tuyo, ya que el tuyo los muestra más arriba) y el nivel de ruido (con corrección LNA, si está configurada).
- **Estadísticas extra → Paquetes**: una línea aparte en el borde derecho: TX, RX, B (malos), D (duplicados) y Retr. (retransmitidos).
- **Estadísticas extra → Hardware**: una línea aparte en el borde derecho: CPU, memoria usada (RAM), flash y PSRAM, y la intensidad de la señal Wi-Fi del nodo.

Las tres opciones de estadísticas están activadas por defecto. Solo se muestran los datos más recientes de los paquetes del nodo, sin historial ni mediciones en directo; si el último paquete no traía un valor, se toma de uno anterior. Los campos que un nodo no envía quedan ocultos.

Pantalla: **Páginas** (una página cada vez; las páginas cambian solas, y deslizar a la izquierda o a la derecha las cambia a mano y pausa el cambio automático un momento) o **Todo a la vez**. El interruptor **Solo iconos (sin etiquetas)** funciona independientemente del diseño y también quita las etiquetas de saltos y canal de la tarjeta del nodo (en el diseño completo); el botón (i) junto a él explica los iconos. La vista previa de los ajustes refleja todos los interruptores a la vez.

### Indicadores de estado del nodo

| Indicador | Significado |
|-------|---------|
| Hora de última escucha en verde | Nodo oído en las últimas 2 horas |
| Hora de última escucha normal | Nodo no oído desde hace más de 2 horas |
| Hora de última escucha en naranja con un icono de señal tachado | No oído desde que cambiaron los ajustes LoRa de tu nodo, así que no se puede alcanzar desde aquí |
| Nombre tachado | Nodo que has ignorado |
| ⭐ Favorito | Nodo que has marcado como favorito. |

No hay un nivel separado de «ausente», pero el estado naranja de no alcanzable tiene prioridad sobre el verde: un nodo puede estar
en línea y aun así ser inalcanzable con tus ajustes actuales. Los nodos conocidos
solo por MQTT nunca se muestran como inalcanzables. El estado naranja requiere que tu nodo tenga firmware 2.8.1 o posterior,
la primera versión que informa de qué nodos ha oído con sus ajustes LoRa actuales.

### Colores de batería en la lista

El nivel de batería en la lista de nodos tiene color para que veas la situación energética de un vistazo. Los colores son los mismos que en el resto de la app:

| Color | Nivel de batería | Significado |
|-------|---------------|---------|
| Dorado | 50 % o más (y alimentación externa) | Bueno |
| Rojo | Del 20 % al 49 % | Regular: conviene pensar en cargarlo |
| Morado | Menos del 20 % | Bajo: el nodo puede desconectarse de la red pronto |

Un nodo con alimentación externa (adaptador, panel solar) aparece como completamente cargado.

### Salud de la red y colores

La pantalla **Salud de la red** muestra cómo están todos los nodos a la vez. Arriba hay un anillo con la proporción de nodos en buen estado, el número de nodos en cada estado y cuántos están en línea. Cada pestaña (Energía, Señal, Éter, Entorno, Recursos, Tráfico, Vecinos) tiene un icono del color del nodo peor de esa pestaña.

| Color | Significado |
|-------|---------|
| Dorado | Bueno |
| Rojo | Regular |
| Morado | Malo |
| Blanco (negro con un tema claro) | Muy malo |
| Gris | Sin datos para valorar |

Límites de cada pestaña:

- **Energía**: bueno: 50 % o más, o alimentación externa; regular: 20-49 %; malo: 5-19 %; muy malo: menos del 5 %.
- **Señal**: el color de un nodo sigue su nivel de ruido (noise floor), tras la corrección LNA si está configurada: bueno por debajo de -100 dBm; regular de -100 a -90 dBm; malo de -90 a -80 dBm; muy malo de -80 dBm hacia arriba. El número grande de la lista es justamente ese nivel de ruido. El SNR (en los gráficos, el resumen y el informe) se valora como en la lista de nodos, según el preset y los ajustes de la radio, véase [Cómo funciona el medidor de señal de MT_SW](signal-meter).
- **Éter** (utilización del canal): bueno: menos del 15 %; regular: 15-25 %; malo: 25-40 %; muy malo: 40 % o más.
- **Vecinos**: bueno: 3 o más; regular: 2; malo: 1; muy malo: 0.
- **Entorno, Recursos, Tráfico**: sin veredicto de color; la tarjeta muestra cuántos nodos informan de datos.

El botón **Solo problemas** conserva solo los nodos valorados como malos o muy malos. El botón (i) de la barra superior te recuerda estos colores y límites para la pestaña seleccionada.

Al tocar un nodo se abren sus detalles. Allí puedes ver los mismos datos de cuatro formas: **Línea** (con zonas de color), **Indicador**, **Barras** y **Mapa de calor**, y para la batería, el SNR y la utilización del canal también una franja **Tiempo en cada estado**. El icono **Resumen** de la barra superior abre un resumen general de la red con gráficos; puedes compartirlo o guardarlo como PDF, página HTML, Markdown, texto o CSV.

### Roles de nodo

Los nodos se pueden configurar con distintos roles que afectan a su comportamiento en la malla:

| Rol | Descripción |
|------|-------------|
| Cliente | Nodo de usuario final estándar |
| Cliente base | Trata el tráfico de los nodos favoritos con prioridad de Router Late; todo el demás tráfico como Cliente |
| Cliente silencioso | Recibe, pero no retransmite |
| Cliente oculto | Como Cliente silencioso, y además se oculta de la lista de nodos |
| Router | Da prioridad al reenvío de mensajes; permanece despierto para retransmitir |
| Router Late | Nodo de infraestructura que retransmite una vez, pero solo después de todos los demás modos (aporta cobertura complementaria) |
| ~~Router Cliente~~ | ⚠️ **Obsoleto** (eliminado en el firmware 2.3.15): ya no se puede seleccionar; usa Router o Cliente en su lugar |
| ~~Repetidor~~ | ⚠️ **Obsoleto** (eliminado en el firmware 2.7.11): ya no se puede seleccionar; usa Router en su lugar |
| Rastreador | Optimizado para informar de la posición a intervalos regulares |
| Sensor | Optimizado para informar de telemetría |
| TAK | Se comunica con sistemas TAK (envía y recibe CoT) |
| Rastreador TAK | Solo informa de la posición para TAK |
| Perdido y encontrado | Envía su posición al canal por defecto como mensaje de texto a intervalos regulares, para ayudar a recuperar un nodo perdido |

### Elegir un rol

La mayoría de usuarios deberían mantener el rol por defecto **Cliente**. Considera un rol distinto cuando:

- **Router**: tienes un nodo en una ubicación fija y elevada con energía fiable (azotea, cima de una colina). Los routers permanecen despiertos de forma continua para retransmitir mensajes a otros y son esenciales para ampliar la cobertura de la malla. No uses Router en nodos portátiles con batería.
- **Router Late**: un nodo de infraestructura que siempre retransmite los paquetes una vez, pero solo después de que todos los demás modos de enrutamiento hayan tenido su turno. Aporta cobertura complementaria para grupos locales sin competir con los routers principales.
- **Cliente base**: trata el tráfico desde y hacia tus nodos favoritos con prioridad de Router Late (asegurando que esos mensajes reciban cobertura extra de retransmisión) mientras gestiona todo lo demás como un Cliente normal.
- **Cliente silencioso**: quieres recibir tráfico de la malla pero no contribuir a retransmitirlo. Útil para nodos que solo sirven para observar o para reducir la congestión en zonas densas.
- **Rastreador**: un nodo sin supervisión cuyo único propósito es difundir su posición GPS (por ejemplo, un vehículo, una mascota o un activo). Duerme entre difusiones para ahorrar batería.
- **Sensor**: un nodo sin supervisión que informa de telemetría ambiental (temperatura, humedad, calidad del aire). Tiene un perfil de consumo similar al del Rastreador.
- **TAK / Rastreador TAK**: solo es necesario si te comunicas con sistemas ATAK/WinTAK. Consulta [Integración con TAK](tak) para más detalles.

> 💡 **Consejo:** La malla funciona mejor cuando la mayoría de los nodos son **Cliente** o **Router**. Demasiados nodos Cliente silencioso reducen la resistencia de la malla; demasiados routers en una zona densa pueden causar congestión. Una buena regla general: un router por cada 5-10 clientes en tu zona.

### Indicadores de seguridad

Cada nodo lleva un icono de seguridad junto a su nombre en la lista de nodos. Tócalo para leer su significado, y elige **Mostrar todos los significados** en ese diálogo para ver la leyenda completa. La pantalla de detalle muestra el mismo estado con palabras, como una fila **Seguridad** que abre el mismo diálogo.

| Icono | Significado | Se muestra en |
|------|-----------|-----------|
| Persona con escudo con check (verde) | **Contacto verificado**: has verificado la clave de este nodo en persona intercambiando códigos QR de contacto, así que su identidad está confirmada. La confianza más alta que muestra la lista. Tu propio nodo conectado también lo lleva | Cualquier versión de firmware |
| Icono de nodos con escudo con check (verde) | **Nodo firmado**: este nodo firma sus difusiones con su clave de identidad, así que su identidad es coherente a lo largo del tiempo, pero no la has verificado en persona. En el firmware 2.8 el icono aparece solo por la versión, antes de oír ninguna difusión firmada | Firmware 2.8 o posterior, y cualquier nodo cuya difusión firmada tu nodo haya verificado |
| 🔒 Candado cerrado (verde) | **Cifrado de clave pública**: hay una clave pública guardada y coincide, así que los mensajes directos a este nodo van cifrados, a menos que tu propio nodo tenga licencia | Firmware anterior a 2.8, o sin versión informada |
| 🔓 Candado abierto (amarillo) | **Sin clave pública**: no se ha recibido ninguna clave pública de este nodo, así que no se le puede enviar un mensaje directo a menos que tu propio nodo tenga licencia. Usa **Solicitar información de usuario** en la página de detalle del nodo para pedir una | Firmware anterior a 2.8, o sin versión informada |
| Llave tachada (rojo) | **Clave pública no coincide**: llegó una clave distinta para este nodo después de guardar una. Investiga antes de confiar | Cualquier versión de firmware |

Todos los nodos con firmware 2.8 o posterior firman sus difusiones, así que en ese firmware el estado firmado es la base y los candados no se muestran.

Los mensajes directos usan cifrado de clave pública, así que tu nodo necesita la clave pública del otro nodo antes de poder enviar uno. Rechaza el envío en lugar de recurrir al cifrado de canal. Un nodo con licencia (Radioaficionado) no necesita clave: nunca cifra, así que sus mensajes directos salen sin cifrar, y solo un nodo con licencia los acepta. Las claves llegan dentro de la información del nodo, por eso un candado abierto suele desaparecer solo cuando se oye bien a ese nodo.

Una discrepancia nunca sustituye la clave que ya tienes. La app conserva la primera clave registrada y rechaza la nueva, como hace el firmware, así que una información de nodo extraña o hostil no puede romper en silencio el cifrado de mensajes con un contacto. La pantalla de detalle del nodo muestra ambas claves, **Clave pública guardada** y **Nueva clave pública**; mantén pulsada cualquiera de las dos para copiarla.

En el firmware 2.8 el número de nodo se deriva de la clave pública, pero una clave que produce un número elegido es fácil de generar, así que un número coincidente no demuestra nada. Cuando ambas claves producen el número de nodo, la advertencia lo indica.

Compara las dos claves con el propietario antes de confiar en cualquiera de ellas. Solo cuando el propietario confirme la nueva clave, por ejemplo tras restablecer un nodo con firmware anterior a 2.8, mantén pulsado el nodo mientras estás conectado a tu radio, elige **Eliminar** y deja que los dos nodos intercambien claves de nuevo. Eliminarlo antes significa que tu nodo confiará en la clave que oiga primero, que puede no ser la del propietario.

## Acciones rápidas

Desde la lista de nodos, puedes:
- **Tocar** un nodo para ver su página de detalle
- **Mantener pulsado** para acciones rápidas:
  - **Mensaje**, para abrir un mensaje directo
  - **Establecer nombre visible**, para dar al nodo un [nombre local](#nombres-visibles)
  - **Añadir a favoritos** o **Quitar de favoritos**
  - **Silenciar notificaciones** o **Reactivar**, que solo aparece cuando tu propio nodo ha informado de firmware 2.7.18 o posterior
  - **Trazar ruta**, que muestra **Trazar ruta en** *N* **s** y permanece desactivado durante 10 segundos tras cualquier solicitud de traceroute
  - **Abrir brújula**, para un nodo con posición
  - **Abrir vista de malla**, para un nodo con posición en un teléfono compatible con la [vista de malla en RA](map-and-waypoints#vista-de-malla-en-ra)
  - **Ignorar** o **Quitar de ignorados**
  - **Eliminar**

Mientras un nodo está ignorado, sus acciones de favorito, mensaje, traceroute y eliminar están desactivadas.

Mantén pulsado **tu propio nodo** en su lugar y verás un menú propio, con solo estas acciones, cada una visible solo mientras el nodo está conectado:

- **Actualizar estado** abre la pantalla de ajustes de Usuario con el cursor ya en el campo Mensaje de estado. Necesita firmware 2.7.20 o posterior con el módulo de mensaje de estado incluido. Consulta [Ajustes: Radio y usuario](settings-radio-user) para ver el propio campo.
- **Editar nombre** abre [Ajustes: Radio y usuario](settings-radio-user), donde cambias el nombre que tu nodo difunde a todos.
- **Compartir contacto** abre el [diálogo de contacto](#compartir-un-contacto), en firmware 2.6.8 o posterior.

## Compartir un contacto

En la pantalla de detalle de un nodo, toca **Compartir contacto** para generar un enlace y un código QR de ese nodo. Desde el mismo diálogo, **Compartir enlace** abre la hoja de compartir de Android con el código QR adjunto como imagen, para que la persona a quien se lo envías pueda escanearlo desde otra pantalla (en escritorio, **Guardar código QR** guarda el código como PNG en su lugar); **Escribir en etiqueta NFC** lo guarda en una etiqueta NFC escribible; y **Copiar** lo pone en el portapapeles. Mientras ese diálogo está abierto y delante de ti, el teléfono también ofrece el mismo enlace a cualquier lector NFC, de modo que alguien puede tomar el contacto acercando su teléfono al tuyo sin necesidad de ninguna etiqueta.

Compartir tu propio contacto así lo marca como verificado en persona, de modo que quien lo importe ve el icono de **Contacto verificado** en lugar del de firmado. Retransmitir el contacto de otra persona pasa solo lo que tu app ya tenía registrado sobre ella.

### Imprimir una etiqueta con el nombre

En un teléfono Android con Bluetooth, **Imprimir etiqueta** en el mismo diálogo imprime el contacto como etiqueta con el nombre en una impresora de etiquetas Niimbot D110 cargada con etiquetas troqueladas de 12 mm, o en una Niimbot B1 cargada con etiquetas troqueladas de 50 mm de ancho. La etiqueta lleva el código QR del contacto, su nombre corto y largo, y su ID de nodo. En una D110, un nombre corto que sea un solo emoji va a la derecha como un pin, y el nombre largo pasa a ser la línea grande.

La hoja de impresión muestra la etiqueta tal como se imprimirá. Elige **Longitud de etiqueta** para que coincida con el rollo: 30 mm o 40 mm en una D110, donde una etiqueta de 40 mm añade una banda de cabecera, y 30 mm, 50 mm redonda u 80 mm en una B1. Una B1 imprime una tarjeta con una banda de cabecera arriba, los nombres y el ID del nodo a la izquierda y el código QR a la derecha; la tarjeta de 80 mm es la misma, pero más grande. Una etiqueta redonda tiene la banda arriba, el nombre corto sobre el código QR, y el nombre largo y el ID del nodo debajo. La hoja dispone la etiqueta para la D110 hasta que se conecte una B1, y a partir de entonces para la impresora usada por última vez. Enciende la impresora, cierra la app de Niimbot si está abierta, toca la impresora cuando aparezca bajo **Impresora** y luego toca **Imprimir**. La app recuerda la longitud y la impresora, y vuelve a conectarse a esa impresora la próxima vez que esté encendida y la hoja esté abierta. La impresora tiene su propia conexión Bluetooth, así que tu nodo sigue conectado.

Un nombre largo que haría que el código QR fuera demasiado denso para escanearlo se acorta solo dentro del código, no en la etiqueta. Un nombre demasiado largo para caber en la etiqueta se corta con puntos suspensivos (…). Cuando la impresora se detiene, la hoja indica por qué, como una tapa abierta o falta de etiquetas.

Para añadir el contacto de otra persona, usa el botón de importar de la lista de nodos y elige **Escanear código QR de contacto compartido**, **Escanear NFC de contacto compartido** o **Introducir URL de contacto compartido**. La app te pide confirmar con **¿Importar contacto compartido?**, y te avisa cuando el contacto es uno que ya tienes.

## Nombres visibles

Puedes dar a cualquier nodo un nombre visible local que sustituya a su nombre largo en la lista de nodos, los detalles del nodo, los mensajes, las notificaciones, los mapas y el widget del rastreador de nodos. Establécelo desde el menú de mantener pulsado del nodo (**Establecer nombre visible**) o desde la tarjeta **Nombre visible** en los detalles del nodo. Guardar un nombre vacío lo borra. Los nombres están limitados a 36 bytes en UTF-8, el mismo límite que la app de Apple.

El avatar siempre muestra el nombre corto que difunde el nodo. Mientras hay un nombre visible establecido, los detalles del nodo muestran el nombre largo que difunde el nodo en una fila **Nombre largo** bajo el nombre, para que el nombre real siga siendo legible.

Los nombres visibles se guardan solo en este dispositivo. Nunca se envían por la malla ni se entregan a otra app, así que los códigos QR, el compartir contactos, abrir una posición en una app de mapas, y las exportaciones de mensajes, de la base de datos de nodos y GPX usan todos el nombre real del nodo. Las copias de seguridad de la app sí incluyen los nombres visibles, igual que las notas. Eliminar un nodo también elimina su nombre visible.

Tu propio nodo también puede tener un nombre visible, desde su tarjeta **Nombre visible**. El elemento **Editar nombre** del menú de mantener pulsado de tu propio nodo hace algo distinto: cambia el nombre que tu nodo difunde a todos.

## Filtrar y ordenar

### Búsqueda de texto

Escribe en el campo **Filtrar** para filtrar los nodos por nombre largo, nombre corto, ID de nodo (en hexadecimal o decimal) o mensaje de estado. La lista se actualiza mientras escribes, y la línea encima del campo cuenta los nodos en línea, los mostrados y el total.

### Interruptores de filtro

El botón de ordenar al final del campo de búsqueda abre un menú con las opciones de ordenación bajo **Ordenar por** y estos interruptores bajo **Filtrar por**.

| Filtro | Descripción |
|--------|-------------|
| **Ocultar nodos sin conexión** | Muestra solo los nodos oídos en las últimas 2 horas |
| **Mostrar solo nodos directos** | Muestra solo los nodos que tu nodo oyó directamente por LoRa, sin ningún relé en medio. Los nodos oídos por MQTT se excluyen |
| **Incluir desconocidos** | Muestra los nodos que todavía no han enviado información de usuario. **Activado por defecto**, para que un nodo oído antes de que llegue su información siga visible; estos llevan una insignia que indica que están incompletos, y no se les puede enviar mensajes directos hasta que su información de usuario traiga una clave pública, salvo que tu propio nodo tenga licencia; en ese caso solo acepta el mensaje un nodo con licencia |
| **Excluir infraestructura** | Oculta los nodos con rol de infraestructura (Router, Router Late, Cliente base y nodos Repetidor heredados) y cualquier nodo al que no se pueda enviar mensajes, sea cual sea su rol |
| **Excluir MQTT** | Oculta los nodos oídos solo a través del puente de internet MQTT |
| **Ocultar nodos no oídos** | Oculta los nodos que tu propio nodo no ha oído desde que cambiaron sus ajustes LoRa. Desactivado por defecto, y no hace nada a menos que tu nodo tenga firmware 2.8.1 o posterior |
| **Solo firmados** | Muestra solo los nodos cuyas difusiones firmadas tu nodo ha oído realmente y verificado. Más estricto que el icono: un nodo 2.8 se muestra como firmado por su versión de firmware antes de que llegue ninguna difusión firmada, y un contacto verificado en persona con firmware anterior no está firmado en absoluto |
| **Solo cifrados** | Muestra los nodos con una clave pública coincidente guardada, la clave que necesita un mensaje directo cifrado. Se excluye un nodo con clave no coincidente |
| **Mostrar solo nodos ignorados** | Sustituye la lista por los nodos que has ignorado. Todos los demás nodos quedan ocultos mientras está activado, y aparece un aviso en la parte superior de la lista para volver |

### Nodos no oídos con tus ajustes actuales

Cuando cambian los ajustes LoRa de tu nodo —un preajuste, región o ranura de frecuencia distinta—, los nodos oídos con los ajustes
anteriores siguen en la lista, pero ya no se les puede alcanzar. En el firmware 2.8.1 o posterior, la app los marca con una hora de
última escucha naranja y un icono de señal tachado, y muestra un aviso en la parte superior de la lista: **N nodos no oídos con tus
ajustes LoRa actuales**. El recuento deja fuera tus favoritos,
tu propio nodo y los nodos oídos solo por MQTT.

El aviso ofrece dos acciones:

- **Conservar** descarta el aviso y deja todos los nodos en su sitio. La app recuerda la elección para cada uno de esos nodos,
  así que el aviso solo vuelve para los nodos que no has conservado. Un nodo conservado que tu nodo vuelve a oír se olvida,
  y se vuelve a contar tras un cambio posterior de ajustes.
- **Eliminar** te pide confirmación y luego borra todos los nodos que contaba el aviso.

**Eliminar** es un borrado masivo y no hay forma de deshacerlo, así que usa **Conservar** si esperas volver a los ajustes anteriores.
Los nodos eliminados reaparecen si tu nodo vuelve a oírlos.

El filtro **Ocultar nodos no oídos** hace la misma ocultación sin borrar nada.

### Opciones de ordenación

| Ordenar | Descripción |
|------|-------------|
| **Última escucha** | Primero los nodos oídos más recientemente |
| **A-Z** | Ordenados por nombre largo del nodo |
| **Distancia** | Primero los nodos más cercanos (requiere compartir posición) |
| **Saltos de distancia** | Primero los que tienen menos saltos de relé |
| **Canal** | Agrupados por índice de canal |
| **vía MQTT** | Agrupados por MQTT o por oído en la malla |
| **vía Favorito** (por defecto) | Primero los nodos favoritos, luego el resto |

## Nodos por salto

Toca el icono de histograma de saltos en la barra superior de la lista de nodos para abrir **Nodos por salto**, un gráfico de barras con cuántos nodos hay a cada distancia de saltos (0 = directos, 1 = a un relé, y así sucesivamente). Filtra el gráfico por un intervalo de última escucha —**Todos**, **1 hora**, **8 horas** o **24 h**— para comparar la última hora con un periodo más largo y calibrar cuánta actividad y cuán extendida está tu malla local.

## Detalle del nodo

Al tocar un nodo se abre la vista de detalle con información completa. Consulta [Métricas del nodo](node-metrics) para ver todos los detalles de métricas y telemetría.

La calidad de la señal se valora según tu preajuste de módem. El mismo SNR puede ser bueno en un preajuste de largo alcance y malo en uno más rápido. Los colores del SNR de los resultados de traceroute y de info de vecinos también usan ese preajuste. El texto del RSSI tiene sus propios colores de intensidad; solo afecta a la valoración de calidad cuando también hay una lectura del nivel de ruido.

La tarjeta de Detalles incluye el nombre corto del nodo, su rol, su mensaje de estado, sus IDs, la hora de última escucha, los saltos, el tiempo activo, el SNR y el RSSI, el transporte por el que se oyó por última vez, su estado de **Seguridad** y su clave pública:

![Sección de detalles del nodo](../../assets/screenshots/nodes_detail_section.png)

Los indicadores de estado en línea muestran las métricas clave de un vistazo:

| Indicador | Captura |
|-----------|------------|
| Calidad de señal | ![Señal](../../assets/screenshots/nodes_signal_info.png) |
| Nivel de batería | ![Batería](../../assets/screenshots/nodes_battery_info.png) |
| Número de saltos | ![Saltos](../../assets/screenshots/nodes_hops_info.png) |
| Última escucha | ![Última escucha](../../assets/screenshots/nodes_last_heard.png) |
| Distancia | ![Distancia](../../assets/screenshots/nodes_distance_info.png) |

### Estado de soporte del hardware

Cuando se reconoce el hardware de un nodo, la vista de detalle indica el dispositivo y marca su estado de soporte, tomado del registro de dispositivos del proyecto original y no de la app:

| Marca | Significado |
| --- | --- |
| Roseta (verde) | **Compatible**: hardware que el proyecto original soporta activamente |
| Llave inglesa (azul cielo) | **Hardware de fabricante independiente**: construido y probado por un fabricante independiente, se muestra como su propio escalón, esté o no promocionado ya por el proyecto |
| No verificado (rojo) | **Compatible por la comunidad**: hardware que el proyecto no soporta activamente, incluidas las placas antiguas |

La etiqueta siempre acompaña a la marca, así que el estado nunca se transmite solo con el color.

### Modelo 3D del dispositivo

Cuando el flasher web de Meshtastic tiene un modelo 3D del hardware del nodo, la imagen del dispositivo en la pantalla de detalle lleva una insignia 3D. Tócala para abrir el modelo a pantalla completa, donde un arrastre lo gira. En las versiones de Google Play, **Ver en tu espacio** coloca el modelo sobre una superficie real a tamaño real mediante ARCore, y en Android 10 y posteriores el botón del obturador guarda la vista en Imágenes/MT_SW. Las versiones FOSS y de escritorio muestran el modelo sin la vista de RA.

El modelo también se puede girar en el navegador y en iPhone y iPad, igualmente sin vista AR.

El botón del plátano (**Plátano de referencia**) coloca un plátano de tamaño real junto al dispositivo, en el visor del modelo y en la vista de RA. El plátano mide 185 mm (7,3 in) de alto, así que muestra lo grande que es el dispositivo. Se desactiva cada vez que abres el modelo.

### Enlaces de dispositivo («Lo quiero»)

Cuando se reconoce el hardware de un nodo, la vista de detalle muestra una sección plegable **«Lo quiero»** con enlaces a sitios donde comprar o informarse sobre ese dispositivo: la página de producto del fabricante, las variantes del producto y los anuncios de mercados regionales (como AliExpress, Amazon y distribuidores compatibles), filtrados por tu país. Cada enlace se abre a través del servicio de redirección `msh.to`. Los dispositivos sin enlaces coincidentes no muestran la sección.

Un directorio completo y navegable de todos los enlaces también está disponible en **Ajustes → Enlaces de dispositivos**. El elemento está oculto mientras tienes abiertos los Ajustes de un nodo remoto.

Algunos de estos son enlaces de afiliado. Ambos lugares lo indican encima de los enlaces: los enlaces de producto pueden ser de afiliado, y las compras pueden generar una comisión para Meshtastic.

### Shell remota

**Abrir terminal**, en la tarjeta **Administración** del nodo, abre un shell en un nodo Linux que ejecuta `meshtasticd` 2.8.2 o posterior, transportado por la malla. El nodo solo lo acepta desde un nodo cuya clave pública esté en su lista **Seguridad → Clave de administrador**, la misma lista que usa la administración remota. El shell está desactivado a menos que el operador del nodo lo active, con `DMShell: true` bajo `Security` en su `config.yaml`. La app inicia primero esa sesión de administración si no hay una, y el título de la tarjeta muestra si está activa. La fila puede aparecer en cualquier nodo `meshtasticd` antes de que la app conozca su versión de firmware; un nodo más antiguo rechaza el shell al abrirlo. El terminal ocupa toda la ventana. Si el nodo nunca responde, la pantalla lo indica tras un minuto; un nodo con el shell desactivado no responde nada.

La malla transporta unos pocos cientos de bytes por segundo, y el terminal está pensado para eso:

- Una vez que el nodo ha repetido el primer carácter de una línea, lo que escribes aparece **subrayado** en el cursor hasta que el nodo lo repite. En un indicador que no repite, como una contraseña, no se muestra nada de lo que escribes; en el modo de línea, el cuadro de comandos oculta el texto y lo mantiene fuera del historial.
- El subtítulo muestra el tiempo de ida y vuelta medido. Cuando el nodo deja de responder, una línea en la parte superior del terminal indica hace cuánto se le oyó por última vez.
- Las dos filas de teclas extra ofrecen **ESC**, **TAB**, flechas, **INICIO**, **FIN**, **RePág** y **AvPág**. **CTRL** y **ALT** son pegajosas: toca una vez para aplicarlas a la siguiente tecla, dos veces para bloquearlas, y una tercera vez para soltarlas. **CTRL** y luego **c** interrumpe un comando en ejecución. El Ctrl y el Alt de un teclado físico funcionan como siempre.
- El **modo línea**, en el menú **⋮**, te da un cuadro de comandos: cada comando sale en una sola transmisión, **↑** y **↓** recuperan comandos anteriores sin consultar al nodo, y unas fichas ofrecen comandos habituales para un host `meshtasticd`. Es la forma más barata de usar el shell en una malla ocupada.
- El menú **⋮** también pega desde el portapapeles y cambia el tamaño del texto.

El color, las líneas de progreso y `clear` se muestran como lo harían en un terminal de escritorio. Los programas a pantalla completa como `vi` o `top` redibujan toda la pantalla con cada tecla, lo que la malla no puede transportar, así que el terminal muestra un aviso en su lugar.

## Cuando no aparece ningún nodo

La lista permanece vacía hasta que tu nodo oye a otro nodo.

- **No hay dispositivo conectado**: la app no está conectada a un nodo. Consulta [Conexiones](connections).
- **Buscando nodos**: el nodo está conectado y escuchando, pero todavía no ha llegado nada. Comprueba que su región y su preajuste de módem coinciden con la malla que te rodea, y deja activado **Incluir desconocidos** para que un nodo que aún no ha enviado su nombre siga apareciendo. Consulta [Ajustes: Radio y usuario](settings-radio-user).
- Falta un nodo que esperabas: revisa los interruptores de filtro. **Mostrar solo nodos directos**, **Excluir MQTT** y **Excluir infraestructura** ocultan cada uno una categoría entera de nodos.

## Temas relacionados

- [Métricas del nodo](node-metrics): paneles de telemetría detallados para cada nodo
- [Mensajes y canales](messages-and-channels): enviar un mensaje directo a un nodo
- [Mapa y puntos de referencia](map-and-waypoints): ver las posiciones de los nodos geográficamente
- [Descubrimiento de la malla local](discovery): traceroute e info de vecinos para explorar la topología
- [Medidor de señal](signal-meter): entender qué significan las barras de señal
