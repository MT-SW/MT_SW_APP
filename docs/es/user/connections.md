---
title: Conexiones
parent: Guía de usuario
nav_order: 2
last_updated: 2027-01-01
description: Conecta tu teléfono, ordenador o navegador a un nodo de la malla por Bluetooth, USB, TCP/IP o WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Conexiones

MT_SW admite varios métodos de transporte para comunicarse entre tu teléfono u ordenador y un nodo.

## Bluetooth (BLE)

Bluetooth Low Energy es el método de conexión predeterminado y el más común en Android.

### Emparejar una radio

1. Enciende tu nodo. La mayoría de los nodos se anuncian por Bluetooth en cuanto arrancan, así que no hay un modo de emparejamiento que activar. Los nodos con pantalla táctil en color salen de fábrica con el Bluetooth apagado, así que primero actívalo desde el menú en pantalla del propio nodo.
2. Abre la app y ve a la pestaña **Conectar**.
3. Toca **Buscar dispositivos Bluetooth**. Los nodos de la malla cercanos aparecen en la lista.
4. Selecciona tu nodo de la lista.
5. Android te pide emparejar. Si tu nodo tiene pantalla, muestra un PIN de seis dígitos. Escríbelo en el cuadro de diálogo de Android. Si tu nodo no tiene pantalla, el PIN es `123456`.

![Búsqueda de dispositivos Bluetooth, con un nodo encontrado en la lista](../../assets/screenshots/connections_bluetooth_scan.png)

### Conectar desde un código QR o una etiqueta NFC

Algunos nodos vienen con un código de conexión, impreso en una etiqueta o mostrado en la pantalla del nodo.
Escanéalo con la cámara del teléfono, o abre el botón flotante de la pestaña **Conectar**, toca **Escanear código QR de conexión** y apúntalo al código. El mismo botón acepta también el enlace pegado como URL. Un código también puede venir de una etiqueta NFC: acerca el teléfono a una etiqueta que contenga el enlace en la forma `meshtastic://meshtastic/connections`, o elige antes **Escanear código NFC de conexión** en el botón. La app pregunta si quieres conectar y muestra la dirección del nodo, además de su PIN de emparejamiento cuando el código lo incluye. Toca **Conectar** y la app copia el PIN y empareja. Hasta Android 16, la app introduce el PIN por ti; si Android lo rechaza, el cuadro de emparejamiento te lo pide. En Android 17, el cuadro de emparejamiento te lo pide y tú lo pegas. Opción de MT_SW: si activaste el menú de importación en la barra superior (Ajustes, Funciones de MT_SW), ese mismo menú aparece como el botón de más en la parte superior de la pestaña **Conectar**, en lugar del botón flotante. En iPhone y iPad, el menú escanea con la cámara (iOS pide permiso de cámara) o acepta el enlace como URL; las etiquetas NFC no están disponibles allí.

Si el código escaneado no es un código de conexión de la malla, o tiene una dirección que la app no puede usar, aparece el mensaje «Ese código no es un código de conexión de la malla.» y no se conecta a nada. Una dirección de red necesita un host, y una dirección USB necesita un nombre de puerto. Un PIN del código que no tenga seis dígitos, del 100000 al 999999 (sin cero inicial), se ignora, y el emparejamiento lo pedirá como de costumbre.

Para crear un código de conexión para el nodo al que estás conectado, toca **Imprimir etiqueta** en la tarjeta de conexión. Imprime una etiqueta de conexión en una impresora de etiquetas Niimbot D110 o B1, del mismo modo que [un contacto se imprime como una etiqueta con nombre](nodes#printing-a-name-tag), con los nombres del nodo junto al código bajo una franja SCAN TO CONNECT en cada longitud de etiqueta. La línea inferior indica cómo se conecta al escanear (Bluetooth, Wi-Fi o Ethernet, con "PIN" cuando el código lo incluye) y añade el ID del nodo donde cabe; la tarjeta de una B1 tiene el ID del nodo en una línea propia, y la etiqueta de 70 mm de la B1 indica cómo se conecta al escanear bajo el nombre corto, con el ID del nodo en la franja de abajo. El botón aparece en un teléfono Android con Bluetooth, para un nodo conectado por Bluetooth o por red; una conexión USB no tiene código que compartir.

> 🔒 **Seguridad:** Cuando el nodo está conectado por Bluetooth y empareja con un PIN fijo de 100000 a 999999, el código lleva ese PIN, y cualquiera que escanee la etiqueta puede emparejarse con el nodo. Desactiva **Incluir el PIN de emparejamiento** en la hoja de impresión para imprimir solo la dirección. El PIN nunca se imprime como texto, y la app nunca lo establece ni lo cambia. Un nodo conectado por red, o uno que empareja con un PIN aleatorio o sin PIN, obtiene un código sin PIN.

Para cambiar el método de emparejamiento, o para activar el Bluetooth de un nodo que sale con él apagado, abre **Ajustes → Configuración del dispositivo → Bluetooth**. Consulta [Ajustes — Radio y usuario](settings-radio-user). Para más información, consulta [Configuración de Bluetooth](https://meshtastic.org/docs/configuration/radio/bluetooth) en meshtastic.org.

Usa el selector de transporte, una fila de botones segmentados debajo de la tarjeta de conexión, para cambiar entre los transportes Bluetooth, Red y USB (solo uno está activo a la vez):

![Pantalla de conexiones con el selector de transporte mostrando Bluetooth, Red y USB](../../assets/screenshots/connections_transport_filters.png)

En hardware sin Bluetooth LE, el selector omite **Bluetooth**, y en hardware sin host USB omite **USB**. Si **Red** es el único transporte que queda, el selector se oculta.

> 💡 **Consejo:** Si tu nodo no aparece, comprueba que no esté ya conectado a otro teléfono, o que no esté fuera de alcance.

La pantalla indica cualquier cosa del lado de la app que esté bloqueando una búsqueda, junto con la solución:

| Lo que ves | Qué significa |
|---|---|
| Una tarjeta que pide **Dispositivos cercanos** | El permiso no se ha concedido. **Conceder permiso** lo solicita; cuando Android deja de preguntar, el botón pasa a ser **Abrir ajustes**. |
| **El Bluetooth está desactivado** | El adaptador está apagado; la tarjeta abre los ajustes de Bluetooth. |
| **La búsqueda Bluetooth también necesita los servicios de ubicación** | Solo Android 11 y anteriores: el permiso está concedido, pero el interruptor de ubicación del sistema está apagado. |
| Sin tarjeta, y **No se han visto dispositivos Bluetooth** bajo el encabezado | Nada de este lado bloquea la búsqueda. El nodo está fuera de alcance, apagado o ya conectado en otro lugar. |

La explicación aparece en esa tarjeta, no en el control de búsqueda: si has rechazado el permiso una vez, tocar **Buscar dispositivos Bluetooth** vuelve a pedirlo directamente a Android.

### Estado de la conexión

El icono de la pestaña **Conectar** de la barra de navegación muestra el estado de la conexión por su color:

| Icono | Estado | Descripción |
|------|-------|-------------|
| 🟢 | Conectado | Enlace activo con el nodo. La insignia muestra el transporte en uso: Bluetooth, Wi-Fi o USB |
| 🟠 | Conectando | Conectando, cargando la configuración del nodo y la lista de nodos, o reconectando tras una caída con una cuenta atrás hasta el siguiente intento |
| 🔴 | Desconectado | Sin conexión activa, o la app dejó de intentarlo tras un fallo. Toca **Conectar** para volver a intentarlo |
| 🟡 | Dispositivo en reposo | Un nodo con ahorro de energía cortó su enlace Bluetooth para dormir. La app espera a que despierte y se reconecte; no es un fallo |

Estos son los cuatro estados que modela la app. «Dispositivo en reposo» es normal con configuraciones de ahorro de energía y no requiere ninguna acción.

Al conectar, un indicador muestra el estado actual de la conexión; toca **Detener conexión** para abandonar el intento:

![Estado de conexión](../../assets/screenshots/connections_connecting.png)

La línea de estado indica el paso en curso: conectando con la radio, y después cargando su configuración y su lista de nodos. Un paso que dura menos de medio segundo se omite en lugar de parpadear. Tras una caída, cuenta atrás hasta el siguiente intento. **Esperando para conectar** significa que otra parte de la aplicación está usando el enlace, como una actualización de firmware por USB; la conexión comienza cuando termine. Cuando un intento falla, una línea debajo indica el motivo:

| Mensaje | Qué hacer |
|---|---|
| Radio no encontrada | Enciende el nodo y acércate. |
| No se pudo conectar | Desconecta el nodo de cualquier otra app o dispositivo. Si no, acércate, o olvida el nodo en los ajustes de Bluetooth y vuelve a emparejarlo. |
| La radio necesita emparejamiento | Empareja cuando lo pida el sistema, con el PIN de la pantalla del nodo, o con su PIN fijo si tiene uno. |
| La radio rechazó la conexión | Normalmente falta el emparejamiento: vuelve a intentarlo e introduce el PIN cuando se te pida. |
| El emparejamiento falló | Revisa el PIN y vuelve a emparejar. |
| Se perdió la conexión | Acércate. La app sigue reintentando. |
| El Bluetooth está desactivado | Actívalo. En Android 11 y anteriores, el mensaje también menciona los servicios de ubicación, que la búsqueda necesita en esas versiones. |

El texto de error de la plataforma va al registro de la app, no a la tarjeta.

Una vez conectado, la tarjeta de conexión muestra el nombre del nodo y la versión del firmware, su intensidad de señal por Bluetooth, y su preajuste de módem LoRa y su región, por ejemplo «Long Range - Fast · Estados Unidos». Un nodo con ajustes de módem personalizados muestra **Personalizado** en lugar del preajuste. Toca la fila del preajuste para abrir la pantalla LoRa.

Si todavía no has elegido ningún nodo, la tarjeta de conexión dice **No hay ningún dispositivo seleccionado**. Un panel sin nada que listar lo indica bajo su encabezado, con una pista:

| Panel | Qué muestra |
|---|---|
| Bluetooth | **No se han visto dispositivos Bluetooth** y «Asegúrate de estar dentro del alcance del dispositivo.» Inicia una búsqueda desde el encabezado. |
| Red | **No se han visto dispositivos de red** y «Asegúrate de estar conectado a la misma red que el dispositivo.» Se muestra solo mientras no se ha descubierto nada y **Dispositivos de red recientes** está vacío. **Añadir dispositivo manualmente…** queda debajo. |
| USB | **No se detectaron dispositivos USB** y «Conecta un dispositivo con un cable de datos USB para usar el puerto serie.» En un navegador, **No hay dispositivos serie añadidos**, con un aviso de **Añadir dispositivo serie…**. |

### Solución de problemas de Bluetooth

- **No se encuentra el nodo:** apaga el Bluetooth y vuelve a encenderlo. En Android 11 y anteriores, comprueba también que los servicios de ubicación del sistema estén activados. Esas versiones no devuelven resultados de búsqueda sin ellos.
- **La búsqueda Bluetooth no pudo iniciarse:** inténtalo de nuevo, y si se repite, apaga y enciende el Bluetooth.
- **La conexión se corta:** acércate al nodo y revisa si hay interferencias.
- **El emparejamiento falló o no se completó:** comprueba que el permiso **Dispositivos cercanos** esté concedido y vuelve a emparejar.
- **Emparejamiento rechazado:** olvida el dispositivo en los ajustes Bluetooth de Android y vuelve a intentarlo.
- **No se pudo establecer una conexión estable tras varios intentos:** la app dejó de reintentar tras tres handshakes fallidos. Un nodo que sigue fallando aquí suele estar cayendo al reconectar. Reinicia el nodo y luego tócalo de nuevo en la pestaña **Conectar** para iniciar un intento nuevo.

## USB serie

Las conexiones USB ofrecen una alternativa por cable, útil en el ordenador o cuando el Bluetooth no está disponible.

### Configuración

1. Conecta tu nodo al teléfono con un cable de datos USB. Los cables solo de carga no tienen líneas de datos, y un nodo conectado con uno nunca aparece en la lista.
2. La app pide permiso USB. Toca **Permitir**.
3. La conexión se establece automáticamente.

> ℹ️ **Nota:** Las conexiones USB requieren compatibilidad OTG en los dispositivos Android.

### Solución de problemas de USB

- **Permiso USB denegado:** desconecta el nodo y vuelve a conectarlo. Android vuelve a preguntar al reconectar.
- **No aparece ningún nodo en la lista:** comprueba que el cable transporte datos y no solo corriente, y que el teléfono admita OTG.

## TCP/IP (red)

Algunos nodos de la malla admiten conectividad Wi-Fi o Ethernet, lo que permite conexiones TCP por tu red local. Primero pon el nodo en tu red: conéctate a él por Bluetooth o USB, abre **Ajustes → Configuración del dispositivo → Red** y, en **Opciones de Wi-Fi**, activa **Wi-Fi activado** e introduce el **SSID** y la **Contraseña**. La pantalla de Red solo aparece en nodos cuyo hardware admite Wi-Fi o Ethernet. Una vez que el nodo tenga una dirección, vuelve y conéctate a él por red.

### Conectar por red

1. Asegúrate de que el nodo esté en la misma red local que tu teléfono o tu ordenador.
2. En la pestaña **Conectar**, selecciona **Red** en el selector de transporte.
3. Elige el nodo de una de estas dos formas:
   - **Buscar dispositivos de red**: actívalo para descubrir automáticamente los nodos que se anuncian en la red local (mDNS / `_meshtastic._tcp`). Los dispositivos encontrados aparecen en la lista; toca uno para conectarte.
   - **Añadir dispositivo manualmente…**: introduce la dirección IP (o el nombre de host) y el puerto del nodo (predeterminado: `4403`), o una URL `ws://` o `wss://` para llegar a él por WebSocket (más abajo).
4. Las direcciones de red usadas anteriormente se recuerdan bajo **Dispositivos de red recientes** para volver a conectarse (mantén pulsado para eliminar una).

### WebSocket

Un nodo cuyo firmware sirve la API del teléfono por WebSocket responde en `/api/v1/ws`. El firmware publicado todavía no la sirve. Introduce su dirección como URL, por ejemplo `ws://192.168.1.50` o `wss://meshtastic.local:9443`. La ruta predeterminada es `/api/v1/ws`, y el puerto va en la URL, así que el campo de puerto no se usa. Los nodos usan un certificado autofirmado que la app no reconoce, así que en Android y en escritorio conéctate con `ws://`.

Si el nodo no tiene nada en `/api/v1/ws`, la app indica que su firmware todavía no admite conexiones WebSocket y que actualices el firmware o te conectes por TCP. Si rechaza la conexión por otro motivo, o la dirección tiene otra ruta, la app pide comprobar que la ruta sea `/api/v1/ws` y que el firmware del nodo tenga la API WebSocket. La app rechaza una dirección WebSocket en el puerto `4403`, la API TCP del nodo, y también una cuyo esquema no encaje con el puerto: `ws://` en `443` o `9443`, los puertos en los que el firmware sirve TLS. Las direcciones que solo difieren en mayúsculas o minúsculas del esquema o del host, o en un puerto predeterminado (`80` para `ws://`, `443` para `wss://`), son el mismo dispositivo.

El descubrimiento de red usa mDNS, que solo funciona cuando el teléfono y el nodo están en la misma subred. Si el teléfono no está en Wi-Fi, la app avisa de que una búsqueda en red podría no encontrar nada. En Android 17 o posterior, la app necesita el **permiso de red local** para llegar a un nodo de tu propio Wi-Fi, no solo para descubrirlo; por eso escribir la dirección a mano no sirve para saltarse un permiso denegado. Concédelo desde la tarjeta de la pestaña Red, o desde la sección **Permisos** de **Ajustes**. Un nodo con dirección pública, o al que se llega por VPN, no necesita permiso.

### Cuándo usar TCP

- El nodo está en la misma red local
- Pruebas con un nodo simulado
- Entornos donde el Bluetooth tiene problemas de interferencias

### Configuración Wi-Fi para mPWRD-OS

**Ajustes → Configuración Wi-Fi para mPWRD-OS** es una herramienta aparte y más limitada. Envía credenciales Wi-Fi por Bluetooth solo a dispositivos **mPWRD-OS**, con su propio protocolo. No configura el Wi-Fi de un nodo de malla normal. Está disponible en Android, escritorio y web.

1. Abre la pantalla y espera mientras la app busca por Bluetooth; luego toca tu dispositivo en la lista. Cada fila muestra el nombre del dispositivo y su intensidad de señal, y su dirección Bluetooth cuando la plataforma la informa (Android, y escritorio en Linux). En macOS, iOS y en el navegador la plataforma oculta la dirección, así que elige por nombre. Toca **Buscar de nuevo** si el dispositivo no aparece. En el navegador, **Elegir dispositivo** abre la lista del propio navegador.
2. Un enlace que nombra un dispositivo por su dirección muestra antes esa dirección y los botones **Conectar** y **Cancelar**. Compara la dirección con la del dispositivo y toca **Conectar**. Si la plataforma no informa direcciones, el enlace no se puede usar: la pantalla lo indica y tú eliges el dispositivo.
3. Toca **Buscar redes**, y luego elige una red de **Redes disponibles**, o activa **Red oculta** y escribe el nombre en **Nombre de la red (SSID)**.
4. Introduce la **Contraseña** y toca **Aplicar**.

Cuando el dispositivo se une a la red, la pantalla muestra **Dispositivo conectado** con su **Dirección IP** (**IP no disponible** si no la informó), y una tarjeta **Completar configuración del dispositivo** con el inicio de sesión predeterminado y un botón **Abrir cliente SSH**. Inicia sesión por SSH para cambiar el usuario y la contraseña predeterminados.

Si la búsqueda informa **No se encontraron redes** o falla, acerca el teléfono al dispositivo y busca de nuevo. Si aparece **No se pudo aplicar la configuración Wi-Fi**, revisa la contraseña e inténtalo de nuevo.

## Después de tu primera conexión

Estar conectado no es lo mismo que poder transmitir.

Un nodo sale de fábrica sin región LoRa, y no transmite hasta que configures una. La primera vez que conectas
un nodo así, la app abre una configuración guiada, y la pestaña **Conectar** muestra una tarjeta **Elige tu región** que
vuelve a abrirla. La configuración empieza con una introducción (**Siguiente**, o **Ahora no** para salir) y te lleva
por cuatro elecciones antes de un resumen:

1. **Región.** Busca en la lista la región en la que estás. La app sugiere la que coincide con tu idioma y tu configuración regional; confírmala o elige otra. **Siguiente** no se activa hasta que elijas una región.
2. **Preajuste.** El preajuste del módem define el alcance y la velocidad de la malla, y todos los de una malla usan el mismo. **Guardar** escribe la región y el preajuste juntos. Con firmware anterior a 2.8, el nodo se reinicia tras guardar, y la configuración continúa cuando vuelve a conectarse.
3. **Nombre.** Escribe los nombres que otras personas ven en sus listas de nodos y en sus mapas. En firmware que lo ofrece, la página también tiene un **Mensaje de estado**. **Guardar** escribe los nombres, y **Omitir** pasa a la siguiente sin guardar. Los operadores con licencia omiten esta página.
4. **Mallas cercanas.** En un nodo con el módulo [Baliza de malla](discovery#mesh-beacon), activa **Escuchar balizas** para recibir invitaciones de mallas cercanas, y luego toca **Unirse** o **Añadir canal** en una que hayas oído.

La configuración escribe solo en el nodo al que estás conectado, y solo mientras esa conexión se mantenga. Si cierras la configuración, la app no la vuelve a abrir por sí sola para ese nodo. Una vez establecida la región, la tarjeta ya no se muestra. La pantalla **Ajustes** tiene una fila para tu propio nodo que dice **Configurar radio** hasta que se establece la región, y **Editar ajustes de radio** después.

Una vez establecida la región, la pestaña también te avisa si el nodo solo recibe: una tarjeta **La transmisión está desactivada**, que dice «Este dispositivo puede recibir pero no enviará nada por LoRa.» Tócala para abrir la pantalla LoRa y volver a activar **Transmisión activada**. Una región sin establecer ya impide que el nodo transmita, así que la app lo indica primero y retiene la tarjeta de transmisión hasta que configures una región.

Estas tarjetas solo aparecen para el nodo al que estás conectado cuando no está en modo gestionado y sus ajustes se pueden escribir.

Para más información, consulta [Ajustes — Radio y usuario](settings-radio-user#configuración-lora).

### Modo transparente

Un nodo en modo transparente es la radio de otro programa, como meshtasticd. Pasa las tramas LoRa en bruto a ese programa y no hace nada más, así que la mensajería, las posiciones, las actualizaciones de nodos y la administración remota no funcionan desde la app.

Cuando te conectas a un nodo que tiene el modo transparente activado, la app muestra un aviso con dos opciones:

- **Desactivar** quita el modo transparente y deja intacto el resto de ajustes LoRa. Esto detiene cualquier equipo que use el nodo como su radio. La app informa del éxito cuando el nodo confirma que el ajuste está desactivado. Si el nodo sigue indicando que está activado, o no responde, el aviso lo dice y ofrece **Reintentar**.
- **Dejar activado** cierra el aviso. Una tarjeta **El modo transparente está activado** permanece en la pestaña **Conexiones** durante el resto de la conexión; tócala para volver a abrir el aviso. El aviso también vuelve a aparecer la próxima vez que te conectes al nodo.

Mientras el modo transparente esté activado, el redactor de mensajes se sustituye por una línea que indica que el envío está desactivado, y un reenvío o una reacción se rechazan con el mismo motivo. Una respuesta escrita en una notificación de mensaje también se rechaza, y una notificación indica el motivo.

También puedes cambiar el ajuste en **Ajustes → LoRa**, en la tarjeta **Avanzado**, para el nodo al que estás conectado. Desactivarlo ahí se confirma del mismo modo: el aviso vuelve a leer el ajuste e informa del resultado. Activarlo también se confirma: el guardado termina cuando el nodo informa de que el modo transparente está activo. El firmware que no admite el modo transparente ignora el ajuste, y el guardado lo indica.

Reemplazar tus canales desde un enlace o código QR, o importar un archivo de configuración, deja el modo transparente en el nodo tal como está.

## Notificaciones adaptativas

En Android 16 o posterior, **Ajustes** tiene una fila **Notificaciones adaptativas** justo encima de la sección de información (junto a la gestión de notificaciones de la app). Pone en la barra de estado y en la notificación del servicio una sola cosa que tú eliges:

- **Estado de la malla:** todo sobre tu nodo: la conexión, cuántos nodos están en línea, los mensajes sin leer, la batería, el tiempo de actividad, la carga del canal y el tiempo en el aire, el tráfico (enviado, recibido, erróneo, duplicados, retransmitido), el nivel de ruido y la carga del hardware: procesador (CPU), RAM, memoria flash, PSRAM e intensidad de señal Wi-Fi (lo que el nodo informe). La barra de estado muestra los nodos en línea, como `5/12`.
- **Seguir un nodo:** la batería, la señal, el papel, la carga del canal y el tiempo en el aire, el tráfico y la carga de procesador y memoria del nodo elegido (lo último que envió), cuándo se le oyó por última vez, sus saltos y su distancia a tu nodo. La barra de estado muestra su batería, o cuánto hace que se le oyó si no informa de batería. Elige el nodo de una lista con los favoritos primero, luego los oídos más recientemente, o búscalo por nombre.

Toca la fila para iniciar uno, cambiar al otro o detenerlo. Solo se ejecuta uno a la vez, y está desactivado hasta que lo inicies. En los detalles de un nodo, **Seguir en notificaciones adaptativas** inicia el seguimiento de ese nodo directamente.

Mientras uno se ejecuta, la fila indica qué muestra y tiene un botón **Detener**, y la propia notificación del servicio tiene la acción **Detener notificaciones adaptativas**. Cualquiera de las dos lo termina y deja la radio conectada; la notificación vuelve a su estado habitual de conexión y estadísticas de la malla.

Un enlace caído lo mantiene en marcha y muestra el estado de la conexión hasta que el nodo vuelve. Desconectarse, cambiar de nodo, o borrar o ignorar el nodo seguido lo detiene. Si la fila dice que las notificaciones adaptativas están desactivadas para la app, Android lo muestra como una notificación normal hasta que las permitas en los ajustes del sistema.

## Comportamiento de reconexión

La app se reconecta al último nodo seleccionado al arrancar. Puedes cambiar de transporte desde la pestaña **Conectar** en cualquier momento.

Un nodo sirve una sola conexión WebSocket a la vez. Cuando otra app se la quita («Otra app tomó la conexión WebSocket de esta radio»), o el nodo la cierra por un mensaje demasiado grande, la app no se reconecta por sí sola, aunque la red vuelva. Vuelve a conectarte desde la pestaña **Conectar** para recuperarla.

Para desconectarte, toca el botón de desconexión de la pestaña **Conectar**:

![Desconectar del nodo](../../assets/screenshots/connections_disconnect.png)

## Icono de ajustes rápidos

En Android puedes añadir un icono **MT_SW_APP** a los Ajustes rápidos: desliza hacia abajo el panel de notificaciones, toca el botón de editar (lápiz) y arrastra el icono a su sitio.

- **Conectado**: el icono está activo y muestra el nombre corto de tu nodo. Tócalo para desconectarte, igual que el botón de desconexión de la pestaña **Conectar**.
- **Conectando**: el icono está activo y dice «Conectando». Tócalo para cancelar.
- **Desconectado** o **Dispositivo en reposo**: el icono está inactivo. Tócalo para volver a conectarte al nodo que elegiste por última vez.
- **No hay ningún dispositivo seleccionado**: toca el icono para abrir la pestaña **Conectar** y elegir un nodo.

Desconectarse olvida el nodo seleccionado, así que tras una desconexión el icono abre la pestaña **Conectar**. Si Android no deja que la app se reconecte en segundo plano, el icono abre la app en su lugar y la conexión empieza desde allí. En un teléfono bloqueado, el icono te pide desbloquearlo primero.

## Conexiones en escritorio

En escritorio (Linux, macOS, Windows), la app admite:
- **Bluetooth (BLE)**: mediante la biblioteca Kable; funciona en macOS, Linux y Windows
- **USB serie**: la conexión por cable principal
- **TCP/IP**: para nodos conectados a la red, o [WebSocket](#websocket) con una URL `ws://`

Consulta [App de escritorio](desktop) para los detalles de cada plataforma y los atajos de teclado.

## Conexiones web

La app web se conecta a una radio mediante las API Bluetooth y serie del propio navegador, y por [WebSocket](#websocket) en la red, así que lo que ofrece depende del navegador:

| Transporte | Funciona en |
|---|---|
| Bluetooth | Chrome, Edge y Opera en Windows, macOS, ChromeOS y Android. Chrome en Linux necesita `chrome://flags/#enable-experimental-web-platform-features`. |
| USB serie | Chrome, Edge y Opera en un ordenador. |
| Red | Todos los navegadores, hacia un nodo que sirva la API del teléfono por WebSocket. Un navegador no puede abrir la conexión TCP en el puerto `4403`. |

El selector muestra solo los transportes que tiene este navegador, y una tarjeta indica qué falta y qué navegadores lo tienen. Firefox y Safari no tienen ni Bluetooth ni serie, así que solo ofrecen **Red**.

- **Bluetooth:** **Buscar dispositivos Bluetooth** abre el selector de dispositivos del navegador. Elegir un nodo ahí es la selección, y la app se conecta de inmediato. Un nodo que necesita emparejamiento hace que el sistema pida su PIN, el de la pantalla del nodo o su PIN fijo.
- **USB serie:** el navegador solo muestra los puertos que has permitido usar a este sitio, así que un nodo conectado no aparece por sí solo. **Añadir dispositivo serie…** abre el selector de puertos del navegador, filtrado a los chips y placas USB serie que usan los nodos de la malla, y se conecta al puerto que elijas. **Mostrar todos los puertos serie…** lo abre sin filtro. Una placa conocida aparece por su nombre, como RAK4631, y los demás puertos por su chip o su ID USB.
- **Red:** **Añadir dispositivo manualmente…** acepta una URL `ws://` o `wss://`, o un host sin más. Un host sin esquema en el puerto `443` o `9443`, los puertos en los que el firmware sirve TLS, se conecta con `wss://`, y en el puerto `80` con `ws://`; en cualquier otro puerto usa `wss://` si la página se abrió por `https://`, y `ws://` en caso contrario. En meshtasticd usa el puerto `9443`: su `HTTPPort` normal solo escucha en el propio nodo, salvo que se configure `HTTPBindAll`. En el navegador no hay búsqueda de red. Una dirección `wss://` necesita que primero aceptes el certificado del nodo: abre en una pestaña `https://` y la dirección y el puerto del nodo, por ejemplo `https://192.168.1.50:9443`, y acepta la advertencia. Chrome pide permiso para acceder a la red local la primera vez que una página abierta por `https://` llega a un nodo; algunos navegadores bloquean una dirección `ws://` desde una página así, así que usa `wss://` allí. El navegador no dice a la página por qué falló un WebSocket, así que el mensaje de la app enumera lo que hay que comprobar para la dirección que intentó.

## Temas relacionados

- [Primeros pasos](onboarding) — configuración del primer inicio y permisos
- [Ajustes — Radio y usuario](settings-radio-user) — Bluetooth, región y configuración de red
- [Mensajes y canales](messages-and-channels) — envía tu primer mensaje una vez conectado el nodo
- [Nodos](nodes) — mira quién más está en tu malla
- [App de escritorio](desktop) — detalles de conexión específicos del escritorio
- [Dispositivos compatibles](https://meshtastic.org/docs/hardware/devices) — lista completa de nodos compatibles en meshtastic.org
