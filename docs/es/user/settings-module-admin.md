---
title: Ajustes — Módulos y administración
parent: Guía del usuario
nav_order: 8
last_updated: 2026-12-27
description: Configura los módulos opcionales de funciones (MQTT, telemetría, mensajes predefinidos, TAK y más) y realiza la administración del dispositivo.
aliases:
  - modules
  - module-config
  - administration
---

# Ajustes — Módulos y administración

Configura los módulos opcionales de funciones y realiza la administración del dispositivo. Los módulos amplían MT_SW con capacidades especiales; cada uno se puede activar o desactivar por separado.

Activa solo los módulos que uses. Desactivar los que no usas reduce el tiempo de emisión, ahorra batería y simplifica la configuración. Un módulo que esperas puede faltar por tres motivos: el rol de tu nodo no lo activa, tu firmware es anterior a la versión que lo añadió, o la compilación del firmware lo excluye para este hardware.

Los ajustes de los módulos usan un diseño en tarjetas con interruptores, desplegables, campos de texto y deslizadores:

![Un ajuste de interruptor en la posición activada](../../assets/screenshots/settings_switch.png)

![Un ajuste desplegable, desplegado para mostrar su lista de opciones](../../assets/screenshots/settings_dropdown.png)

![Un campo de texto de ajuste con un valor introducido](../../assets/screenshots/settings_text_field.png)

![Una tarjeta de ajustes de módulo con su título y los controles agrupados](../../assets/screenshots/settings_titled_card.png)

## Configuración de módulos

Todos los módulos están en **Ajustes → Configuración de módulos**.

Al guardar una pantalla de módulo, el nodo se reinicia: el botón dice **Guardar y reiniciar**, y el nodo no responde durante unos segundos después. Notificación externa y Baliza de malla son las excepciones: su botón dice **Guardar**. Notificación externa puede reiniciar el nodo para algunos cambios, mientras que un cambio en la Baliza de malla se aplica sin reinicio.

### Módulo MQTT

Conecta los mensajes de la malla con un broker MQTT para tener conexión a internet. Así es como amplías tu malla más allá del alcance de LoRa o la integras con sistemas de domótica.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Dirección | Dirección del broker MQTT | `mqtt.meshtastic.org` |
| Cifrado activado | Los paquetes publicados siguen cifrados con la clave del canal | Activado |
| Salida JSON activada | Publica y consume mensajes MQTT en JSON. Solo se muestra en un nodo con firmware anterior a 2.8, que eliminó el soporte JSON, o mientras el ajuste siga activo | Desactivado |
| Informe de mapa | Publica la posición en el mapa público; mira la tarjeta de informe de mapa que sigue | Desactivado |
| Proxy de cliente MQTT | Deja que la aplicación conectada transporte el tráfico MQTT del nodo, en lugar de que el propio nodo llegue al broker | Desactivado |
| MQTT activado | Activa el puente MQTT | Desactivado |
| Proxy MQTT en esta aplicación | La mitad del **Proxy de cliente MQTT** que está en la aplicación: indica si esta aplicación actúa como ese relé. Muestra si el relé está en marcha y solo se puede activar cuando **MQTT activado** y **Proxy de cliente MQTT** están los dos activados. Consulta [MQTT](mqtt) | — |
| Contraseña | Contraseña de autenticación | La del broker público |
| Tema raíz | Ruta base del tema MQTT | `msh` |
| TLS activado | Usa una conexión segura | Desactivado |
| Nombre de usuario | Nombre de usuario de autenticación | El del broker público |

Al activar **Informe de mapa** aparece una tarjeta de consentimiento titulada *Consentir compartir datos del nodo sin cifrar
por MQTT*, con un interruptor **Acepto.** debajo. El resto de la tarjeta no aparece en pantalla
hasta que aceptas:

| Ajuste | Descripción |
|---------|-------------|
| Acepto. | Consentimiento explícito para transmitir los datos de tu nodo, incluida una posición aproximada, sin cifrar. El informe de mapa no empieza sin él |
| Intervalo de publicación del mapa | Con qué frecuencia informar. Un desplegable de intervalos fijos de 1 a 72 horas; no se ofrece nada más corto |
| Deslizador de precisión | El deslizador no tiene etiqueta propia. Define con cuánta precisión se publica tu posición, de 12 a 15; la línea de debajo muestra *±* la distancia resultante, en tus propias unidades |

Consulta [MQTT](mqtt) para una guía de uso detallada, con cifrado, privacidad y configuración del broker.

### Módulo serie

Activa la comunicación por el puerto serie para integraciones con dispositivos externos (módulos GPS, sensores o hardware propio). Cuando está activado, el puerto serie del nodo puede enviar y recibir datos protobuf o de texto, lo que permite que microcontroladores u ordenadores externos interactúen con la malla.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Velocidad (baudios) | Velocidad del puerto, de **110 baudios** a **921600 baudios** | Predeterminada |
| Eco | Devuelve por el puerto serie los paquetes que envías | Desactivado |
| Modo | Qué protocolo habla el puerto: **Predeterminado**, **Simple**, **Protobufs**, **Mensaje de texto**, **Posiciones NMEA** o **CalTopo**, además de `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` y `LOGTEXT` con sus nombres de firmware | Predeterminado |
| Sustituir el puerto de consola serie | Toma el control del puerto que normalmente usa la consola de depuración | Desactivado |
| Pin GPIO de recepción de datos (rxd) / Pin GPIO de transmisión de datos (txd) | Pines GPIO de la conexión serie | 0 |
| Serie activada | Activa la comunicación serie | Desactivado |
| Tiempo de espera | Cuánto esperar antes de tratar los datos recibidos como un paquete completo. 0 usa 250 ms | 0 |

### Módulo de notificación externa

Controla las alertas del zumbador, el LED o la vibración en el hardware de tu nodo. Es útil para dispositivos que necesitan avisar físicamente cuando llega un mensaje, sobre todo en instalaciones desatendidas o al aire libre.

Hay dos disparadores independientes —un **mensaje** entrante y un carácter de **campana** recibido—
y cada uno puede activar por separado el LED, el zumbador y el motor de vibración, lo que da seis interruptores. El
firmware activa el módulo y elige las salidas, en hardware que tenga zumbador, motor de vibración o LED de notificación;
en el resto, todo empieza desactivado.

| Ajuste | Descripción |
|---------|-------------|
| Activo | Si el pin del LED es activo en alto o en bajo. Aparece una vez establecido el **Pin de salida GPIO** |
| Avisar al recibir una campana / Avisar con GPIO zumbador al recibir una campana / Avisar con GPIO vibrador al recibir una campana | Qué salidas se activan al recibir un carácter de campana |
| Avisar al recibir un mensaje / Avisar con GPIO zumbador al recibir un mensaje / Alerta del motor de vibración | Qué salidas se activan con un mensaje entrante |
| Notificación externa activada | Interruptor general del módulo |
| Duración de la salida GPIO | Cuánto dura una sola alerta |
| Tiempo de insistencia | Repite la alerta durante este tiempo hasta que se confirme. **Sin definir** desactiva la insistencia |
| Pin GPIO de salida | Pin al que está conectado el LED |
| Pin GPIO de salida del zumbador | Pin al que está conectado el zumbador |
| Pin GPIO de salida del vibrador | Pin al que está conectado el motor de vibración |
| Tono de llamada | El tono que suena en un zumbador PWM, en RTTTL. Se puede importar desde un archivo |
| Usar I2S como zumbador | Envía la alerta por una salida de audio I2S |
| Usar zumbador PWM | Maneja el zumbador con PWM, lo que permite tonos y no solo un tono fijo. Aparece una vez establecido el **Pin GPIO de salida del zumbador** |

### Módulo Almacenar y reenviar

Guarda los mensajes de los nodos que estuvieron desconectados temporalmente y los reenvía cuando esos nodos vuelven a conectarse. Es imprescindible en mallas donde los nodos entran y salen del alcance con frecuencia: evita perder mensajes en desconexiones breves. Un servidor necesita un ESP32 con PSRAM o un nodo `meshtasticd` en Linux. Un nodo con rol de Router o Router tardío actúa como servidor aunque el ajuste de servidor esté desactivado.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Máximo de historial devuelto | Número máximo de mensajes guardados que se devuelven por petición. 0 usa 25 | 0 |
| Ventana de historial devuelto | Hasta cuánto atrás, en minutos, se devuelven los mensajes guardados. 0 usa 240 | 0 |
| Número de registros | Número máximo de mensajes que se guardan. 0 usa tres cuartas partes de la PSRAM libre | 0 |
| Enviar latido | Anuncia periódicamente que este nodo es un servidor de almacenar y reenviar | Desactivado |
| Servidor | Actúa como servidor de almacenar y reenviar para la malla | Desactivado |
| Almacenar y reenviar activado | Activa almacenar y reenviar | Desactivado |

### Módulo de prueba de alcance

Herramienta automática para evaluar la calidad del enlace entre nodos. Cuando está activada, el nodo envía periódicamente mensajes de prueba con contadores crecientes. Un nodo receptor registra esos mensajes, lo que te permite alejarte andando o en coche y después analizar a qué distancia dejaron de llegar.

La prueba de alcance solo funciona en un canal principal protegido. Mientras tu canal principal use la clave de canal predeterminada, 
los controles de intervalo y CSV siguen desactivados —puedes seguir apagando un módulo que ya estaba activado—,
y al guardar el módulo se desactiva a la fuerza si el canal
ha vuelto a ser público.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Prueba de alcance activada | Activa la prueba de alcance | Desactivado |
| Guardar | Registra los datos de prueba recibidos como CSV en el propio sistema de archivos del nodo. Solo nodos ESP32 | Desactivado |
| Intervalo de envío | Tiempo entre transmisiones de prueba, elegido de un desplegable de intervalos fijos. **Sin definir** deja de enviar | Sin definir |

### Módulo de telemetría

Controla qué datos de telemetría comparte tu nodo con la malla. La telemetría incluye el estado del dispositivo (batería, tiempo de actividad) y los datos de sensores ambientales (temperatura, humedad, presión).

Cada uno de los cuatro grupos de métricas tiene su propio interruptor y su propio intervalo, así que puedes informar del estado de la batería a menudo
y de los sensores pocas veces. Los intervalos van de 30 minutos a 72 horas.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Métricas de calidad del aire activadas | Informa de los datos de sensores de partículas y CO₂ | Desactivado |
| Intervalo de métricas de calidad del aire | Con qué frecuencia informar de ellas | — |
| Difundir métricas del dispositivo | Envía las métricas del dispositivo a la malla. Si está desactivado, solo se envían a los clientes conectados. Solo se muestra en firmware 2.7.13 y posteriores | Desactivado |
| Intervalo de métricas del dispositivo | Con qué frecuencia informar de batería, tiempo de actividad y uso del canal | — |
| Mostrar en Fahrenheit | Usa °F en la pantalla del dispositivo. Es solo la pantalla del nodo: la aplicación sigue la configuración regional de tu teléfono; consulta [Unidades y configuración regional](units-and-locale) | Desactivado |
| Métricas ambientales activadas | Informa de los sensores ambientales conectados | Desactivado |
| Intervalo de métricas ambientales | Con qué frecuencia informar de ellas | — |
| Medición de energía activada | Informa de las lecturas de voltaje e intensidad por canal | Desactivado |
| Intervalo de métricas de energía | Con qué frecuencia informar de ellas | — |
| Pantalla de energía | Muestra también las lecturas de energía en la pantalla del dispositivo | Desactivado |
| Mostrar calidad del aire en la pantalla del dispositivo | Muestra también las lecturas de calidad del aire en la pantalla del dispositivo. Aparece desde el firmware 2.7.18 | Desactivado |
| Mostrar ambiente en la pantalla del dispositivo | Muestra también las lecturas ambientales en la pantalla del dispositivo | Desactivado |

Consulta [Telemetría y sensores](telemetry-and-sensors) para ver los sensores compatibles y las recomendaciones de configuración.

### Módulo de mensajes predefinidos

Mensajes preconfigurados a los que se accede desde los botones físicos del nodo (para nodos con codificadores rotativos, teclados o hardware de entrada similar). Define una lista de mensajes de envío rápido que se pueden transmitir sin teléfono conectado: ideal para el uso en campo.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Evento de giro horario / Evento de giro antihorario / Evento de pulsación del codificador | Qué evento de tecla produce cada acción del codificador: **Ninguno**, **Arriba**, **Abajo**, **Izquierda**, **Derecha**, **Seleccionar**, **Atrás** o **Cancelar** | Ninguno |
| Mensajes | Lista de mensajes separados por saltos de línea | Vacío |
| Pin A / Pin B / Pin de pulsación | Los tres pines a los que está conectado el codificador rotativo | 0 |
| Codificador rotativo | Usa un codificador rotativo como dispositivo de entrada | Desactivado |
| Enviar campana | Envía un carácter de campana junto con el mensaje, para que el módulo de notificación externa de un nodo receptor pueda sonar | Desactivado |
| Entrada arriba/abajo/seleccionar | Un esquema de entrada aparte y más sencillo que usa botones arriba, abajo y seleccionar en lugar de un codificador | Desactivado |

Algunas placas con codificadores o teclas integrados vienen con los ajustes de entrada ya rellenados. Dos campos antiguos,
**Mensaje predefinido activado** y **Permitir fuente de entrada**, aparecen solo en un nodo con firmware anterior a 2.7,
o mientras todavía tengan un valor.

### Módulo de audio

Soporte de audio Codec2 para comunicación de voz de bajo ancho de banda por la malla. Es una función **experimental** que codifica la voz en paquetes de datos muy pequeños usando el códec Codec2. Necesita un hardware concreto, un micrófono y un altavoz I2S, y la calidad de voz es baja.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Tasa de bits | Tasa de bits de Codec2, de **450 bps** a **3200 bps**. Las tasas bajas usan menos ancho de banda y dan peor audio | Predeterminada |
| Codec2 activado | Activa el módulo de audio | Desactivado |
| Pin de reloj I2S | Pin GPIO para el reloj de bits I2S | 0 |
| Pin de datos de entrada I2S | Pin GPIO para los datos de entrada I2S | 0 |
| Pin de datos de salida I2S | Pin GPIO para los datos de salida I2S | 0 |
| Pin de selección de palabra I2S | Pin GPIO para la selección de palabra I2S | 0 |
| Pin PTT | Pin GPIO del botón de pulsar para hablar. 0 usa el GPIO 39 | 0 |

### Módulo de hardware remoto

Control de GPIO a través de la red de malla. Permite que un nodo remoto lea o escriba pines GPIO de otro nodo: útil para activar relés, leer interruptores o controlar hardware externo a distancia.

> ⚠️ **Advertencia:** Activar **Permitir acceso a pines no definidos** da a los nodos remotos acceso a todos los pines GPIO, lo que podría interferir con el hardware propio del nodo. Actívalo solo en nodos GPIO dedicados.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Permitir acceso a pines no definidos | Permite el acceso a cualquier pin GPIO (riesgo de seguridad) | Desactivado |
| Pines disponibles | Hasta 4 pines GPIO que este nodo expone para lectura/escritura remota | Ninguno |
| Hardware remoto activado | Activa el acceso GPIO remoto | Desactivado |

### Módulo de información de vecinos

Difunde información sobre los vecinos que el nodo oye directamente, lo que permite trazar la topología de la malla. Cada nodo activado comparte periódicamente una lista de los otros nodos que puede oír y la calidad de su señal.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Información de vecinos activada | Activa la difusión de vecinos | Desactivado |
| Transmitir por LoRa | Difunde también la información de vecinos por LoRa, no solo por MQTT y la aplicación conectada. No disponible en un canal que usa la clave y el nombre predeterminados | Desactivado |
| Intervalo de actualización | Con qué frecuencia difundir la lista de vecinos, en segundos. Mínimo 4 horas | 0 (predeterminado del firmware) |

Consulta [Descubrimiento local de la malla](discovery) para saber cómo usar los datos de vecinos para explorar la topología de la malla.

### Módulo de iluminación ambiental

Controla los LED RGB direccionables integrados en hardware compatible, como NeoPixel. Se puede usar como indicadores de estado visuales, luces de notificación o efectos decorativos.

Elige el color con la fila de **Colores predefinidos** de la muestra o con los deslizadores **Rojo**, **Verde** y **Azul**.
**Avanzado** abre campos numéricos para esos mismos tres valores.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Corriente | Corriente de control del LED, de 0 a 31 | 10 |
| Estado del LED | Enciende o apaga el LED | Desactivado |
| Rojo / Verde / Azul | Valores individuales de cada canal de color, de 0 a 255 | Derivados del número del nodo |

### Módulo de sensor de detección

Convierte tu nodo en un sistema de alerta por sensor de movimiento o de puerta. Cuando un pin GPIO detecta un cambio de estado (movimiento detectado, puerta abierta), el nodo difunde un mensaje de alerta por la malla.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Sensor de detección activado | Activa el sensor de detección. También debe estar activado en los nodos que reciben sus alertas o que grafican su registro | Desactivado |
| Pin GPIO a vigilar | Pin GPIO conectado al sensor. 0 desactiva el módulo | 0 |
| Tiempo mínimo entre difusiones de detección | Tiempo mínimo entre difusiones de alerta | 0, que el firmware trata como 1 hora (12 horas en roles Router) |
| Nombre | Nombre propio de este sensor, usado en sus mensajes | Vacío |
| Enviar campana | Incluye un carácter de campana en las alertas | Desactivado |
| Intervalo de difusión de estado | Con qué frecuencia enviar el estado del sensor, se detecte o no algo. **Sin definir** envía solo al detectar | Sin definir |
| Tipo de disparo | Cómo el estado del pin se convierte en un evento de detección: **Alto**, **Bajo**, **Flanco de subida**, **Flanco de bajada**, **Ambos flancos alto** o **Ambos flancos bajo** | Alto |
| Usar resistencia pull-up interna | Activa la resistencia pull-up interna del pin | Desactivado |

### Módulo contador de personas (Paxcounter)

Contador de personas que usa las solicitudes de sondeo Wi-Fi y BLE. Cuenta los dispositivos cercanos escuchando de forma pasiva las solicitudes de sondeo que emiten los teléfonos y portátiles al buscar redes. Solo disponible en dispositivos ESP32. Los recuentos son aproximados, porque una persona puede llevar varios dispositivos, así que el módulo sirve para estimar el tránsito de personas en senderos o en lugares de eventos.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Umbral BLE (dBm) | El mismo límite para los anuncios BLE | 0, que el firmware trata como −80 dBm |
| Contador de personas activado | Activa el recuento de personas. Wi-Fi y Bluetooth deben estar los dos desactivados en el nodo para que funcione | Desactivado |
| Intervalo de actualización | Con qué frecuencia informar de los recuentos | — |
| Umbral Wi-Fi (dBm) | Ignora los sondeos Wi-Fi más débiles que esto, para no contar dispositivos lejanos | 0, que el firmware trata como −80 dBm |

### Módulo de mensaje de estado

El mensaje de estado no tiene pantalla de módulo. Se edita junto con el resto de la identidad del nodo, en
[Ajustes — Radio y usuario](settings-radio-user#perfil-de-usuario).

### Módulo Baliza de malla

Difunde una invitación a tu malla y recibe invitaciones de otros. La opción aparece solo en nodos
con firmware 2.8.0 o posterior. Consulta
[Descubrimiento local de la malla](discovery) para ver el recorrido completo.

### Módulo TAK

Integración con el Team Awareness Kit para la interoperabilidad con ATAK y WinTAK. La opción se llama **TAK (ATAK)**.
Para que aparezca en la lista de módulos tienen que cumplirse dos condiciones: el nodo tiene firmware 2.8.0 o posterior,
y su **Rol del dispositivo** en **Ajustes → Configuración del dispositivo → Dispositivo** está en **TAK** o **Rastreador TAK**.
Consulta [Integración con TAK](tak) para la configuración y el uso detallados.

## Administración

### Administración remota

La administración remota cambia los ajustes de otro nodo a través de la malla. El nodo de destino debe tener tu clave pública en una de sus entradas de **Clave de administrador**, configurada en su pantalla **Ajustes → Seguridad**.

1. Toca el nodo de destino en la lista de nodos para abrir su pantalla de detalles.
2. En la tarjeta **Administración**, toca **Administración remota**. La aplicación primero establece una sesión con el nodo, mostrando *Estableciendo sesión remota…*, y luego abre sus **Ajustes**.
3. Modifica la configuración.
4. Toca **Guardar** o **Guardar y reiniciar**. Los cambios se envían por la malla.

### Acciones del dispositivo

**Ajustes → Administración** contiene acciones de una sola vez, cada una detrás de un diálogo de confirmación que indica el nodo al que llegará:

| Acción | Qué hace |
|---|---|
| Ajustar hora | Envía la hora de tu teléfono al nodo |
| Reiniciar | Reinicia el nodo |
| Reiniciar en modo DFU | Reinicia un nodo nRF52 en su gestor de arranque, donde permanece fuera de la malla hasta que se graba un firmware nuevo o se restablece. En el gestor de arranque 2.6.0 y posteriores arranca el firmware instalado tras 6 minutos sin actividad de actualización. Solo se muestra en nodos nRF52 |
| Apagar | Apaga el nodo |
| Restablecer de fábrica | Devuelve todos los ajustes a su valor de fábrica |
| Restablecer la base de datos de nodos | Borra la base de datos de nodos. Este diálogo incluye un interruptor **¿Conservar favoritos?** |

> ⚠️ **Advertencia:** El restablecimiento de fábrica borra todos los ajustes, canales y claves, y no se puede deshacer. Antes de restablecer, usa **Exportar configuración** para guardar los ajustes del nodo y **Copia de seguridad de claves** en la pantalla de Seguridad para guardar sus claves, de modo que puedas recuperar ambas después.

### Copia de seguridad y restauración

**Ajustes → Copia de seguridad y restauración** guarda la configuración completa del nodo conectado en un archivo con
**Exportar configuración**, y lee un archivo guardado con **Importar configuración**.
Los ajustes de gestión de tráfico se exportan pero no se aplican al importar. Exporta antes de un restablecimiento de fábrica,
o para copiar la configuración de un nodo a otro. La sección solo se muestra para tu propio nodo,
no en la administración remota.

La misma sección hace una copia de seguridad de los datos propios de la aplicación para un nodo: sus mensajes y nodos tal como están guardados en la aplicación,
no los ajustes del nodo.

- **Hacer copia de seguridad de los datos de la aplicación** guarda esos datos en un archivo con el nombre del nodo y la fecha. También incluye las excursiones con sus fotos, los resultados recordados del planificador, el historial de dispositivos, las zonas de propagación guardadas, las capas de mapa importadas y las conversaciones y la memoria del asistente. Restaurar las añade sin borrar las demás (la lista de resultados del planificador y el historial del mismo dispositivo se toman de la copia). Los mapas descargados, el terreno, los edificios y los modelos no se incluyen.
- **Restaurar los datos de la aplicación** sustituye los mensajes y nodos de la aplicación de ese nodo por una copia de seguridad, tras una confirmación.
  confirmación. Acepta una copia de seguridad íntegra de esta versión de la app o de una anterior, pero no
  de una versión con una base de datos más reciente.
  La restauración surte efecto cuando reinicias la aplicación y te vuelves a conectar a ese nodo.

Ambas acciones desconectan primero el nodo, tras preguntar, y actúan sobre los datos del nodo que estaba conectado.
Si no hay ningún nodo conectado, actúan sobre el nodo conectado más recientemente. Permanecen desactivadas, con el texto
*Conéctate a una radio primero. Todavía no hay datos de la aplicación que copiar o restaurar.*,
hasta que la aplicación tenga datos guardados de algún nodo.

### Avanzado

**Ajustes → Avanzado** reúne las herramientas que leen o reescriben el estado local, y también se muestra solo para tu propio nodo:
**Actualización del firmware** en hardware compatible con OTA, **Limpiar base de datos de nodos**, **Servidor TAK**,
**Descubrimiento local de la malla** y el **Panel de depuración**.

#### Limpiar base de datos de nodos

Elimina nodos de tu base de datos de nodos, tanto de la copia de la aplicación *como* de la del propio nodo,
así que no es una limpieza solo visual.
Los dos filtros se combinan en lugar de actuar por separado; la pantalla lo indica como *Las selecciones se suman*.

- **Limpiar nodos vistos por última vez hace más de N días** — siempre se aplica. El deslizador va de 7 días a 365 y empieza en 30;
  con **Limpiar solo nodos desconocidos** activado, su mínimo baja a 0.
- **Limpiar solo nodos desconocidos** — restringe la misma purga a los nodos que nunca enviaron su información de usuario.
  El límite de antigüedad sigue aplicándose encima.

La pantalla muestra los nodos en cola para borrar a medida que cambias los filtros. **Limpiar ahora** lleva a cabo la purga,
tras una confirmación más, y no se puede deshacer. Los nodos favoritos, los nodos ignorados y los nodos con una clave pública
oída en los últimos siete días nunca se eliminan, pase lo que pase con los filtros;
por eso la lista en cola puede ser más corta de lo que esperas.

#### Panel de depuración

Abre las pestañas **Paquetes** y **Registros de la aplicación** para ver, filtrar y exportar la salida de diagnóstico. Consulta [Registros de depuración](debug-logs) para el recorrido completo.

### Ajustes de la aplicación

La sección **App** de la pantalla **Ajustes** configura la aplicación y no el nodo,
y solo aparece cuando tu propio nodo está seleccionado. Incluye, en este orden:

- **Permitir análisis y envío de fallos.** — acepta o rechaza el diagnóstico. Solo en la versión de Google Play.
- **Compartir la ubicación del teléfono con la malla** — comparte la posición de este teléfono cuando el nodo no tiene señal GPS.
  Necesita ubicación precisa: si la ubicación aproximada está permitida, al activarlo pide la precisa.
  Cuando el teléfono está quieto, su GPS descansa: tras tres lecturas seguidas en la misma zona, con la precisión con la que tu nodo comparte su posición, la aplicación deja de pedir ubicación hasta que el teléfono se mueve, y el nodo sigue difundiendo la última posición. El GPS sigue encendido cuando ningún canal comparte una posición, con precisión total, con el rol Perdido y encontrado, o en un teléfono sin sensor de movimiento.
- **Codificación compacta para cirílico** — cómo se tratan los caracteres parecidos en los nombres.
- **Idioma**, **Tema** y **Unidades**. Además de claro, oscuro y dinámico, **Tema** tiene dos temas **blanco y negro** (claro: fondo blanco y texto oscuro; oscuro: fondo negro y texto claro). En ellos, todo el interior de la aplicación está en tonos de gris, incluidas las señales, los gráficos, los colores de los nodos y el mapa. Los diálogos y los menús pueden seguir mostrando algunos colores.
  **Unidades** es métrico, imperial o seguir el sistema, y es la entrada a la que te envía [Unidades y configuración regional](units-and-locale).
- **Mostrar la fecha y hora completas de los mensajes**.
- **Límite de caché de la base de datos del dispositivo**, que define cuántas bases de datos de radios se mantienen en este dispositivo. Al superar el límite, se borra la base de datos de la radio usada menos recientemente, incluidos sus mensajes.
- **Exportar paquetes de prueba de alcance**, **Exportar todos los paquetes** y **Exportar base de datos de nodos**. Los dos archivos de paquetes terminan con las columnas **link**, **connected** y **replay**: cómo se conectó la radio, cuándo empezó esa conexión y si la radio captó el paquete antes de que la app se conectara. Están vacías en las filas registradas por una versión anterior a la 2.8.7.
- **Diseño de nodos** — cuánto detalle muestra cada fila de la lista de nodos.
- **Aprovisionamiento Wi-Fi para mPWRD-OS** — consulta [Conexiones](connections).
- **Filtro de mensajes** — oculta los mensajes entrantes que contengan las palabras que indiques.
  Sin palabras configuradas, no hace nada.
- **IA del sistema** — aparece solo donde las funciones de la aplicación están disponibles; consulta
  [Funciones de la aplicación](app-functions).

Una sección **Permisos** aparece encima de **App**, para que un usuario que se saltó un permiso
durante la configuración inicial pueda volver a él. **Información** aparece debajo, con **Mostrar introducción**,
**Notificaciones de la aplicación**, **Ajustes del sistema**, **Acerca de**, la versión de la aplicación y **Chirpy Hop**,
el juego de carrera. **Ayuda y documentación** cierra la pantalla.

### Acerca de

**Ajustes → Acerca de** muestra la identidad de la propia aplicación y no la del nodo, en tres secciones:

- **¿Qué es MT_SW?** — una descripción breve del proyecto.
- **Aplicaciones** — empieza con **¿Necesitas hardware?**, un carrusel rotativo de dispositivos populares
  que enlaza a dónde comprar uno. También muestra el repositorio de GitHub, la versión de la aplicación en ejecución y
  **Reconocimientos** (ver la siguiente sección).
- **Información del proyecto** — enlaces al sitio web, a esta documentación y a la licencia GNU GPL v3
  con la que se publica la aplicación.

El pie de página indica el copyright y que la aplicación es software libre sin garantía,
que puedes redistribuir con la misma licencia.

### Reconocimientos

Se llega desde **Acerca de**, y enumera cada biblioteca de código abierto que incluye la aplicación, con su licencia,
generada en el momento de compilar con AboutLibraries.

### Solución de problemas de la administración remota

- **«No se pudo contactar con el nodo — inténtalo de nuevo o acércate.»** El destino puede estar fuera de alcance o desconectado, o no tiene tu clave pública en sus claves de administrador. Revisa las entradas de **Clave de administrador** del nodo de destino.
- **«Conecta una radio para administrar nodos remotos.»** Tu propio nodo no está conectado. Vuelve a conectarlo desde la pantalla de [Conexiones](connections).
- **Los cambios no se aplican** — algunos ajustes necesitan un reinicio para tener efecto. Prueba la acción de Reiniciar después de guardar.

## Temas relacionados

- [Ajustes — Radio y usuario](settings-radio-user): ajustes básicos del nodo y del perfil de usuario
- [Referencia de configuración de módulos](https://meshtastic.org/docs/configuration/module): documentación detallada de los módulos en meshtastic.org
- [Preguntas frecuentes](https://meshtastic.org/docs/faq/): preguntas habituales en meshtastic.org
