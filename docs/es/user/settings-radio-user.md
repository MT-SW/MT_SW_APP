---
title: Ajustes — Radio y usuario
parent: Guía de usuario
nav_order: 7
last_updated: 2026-12-18
description: Configura el hardware de tu nodo, los preajustes LoRa, el perfil de usuario, el uso compartido de posición, la gestión de energía y la seguridad.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Ajustes — Radio y usuario

Configura la identidad de usuario de tu nodo, la región y los parámetros LoRa, el comportamiento de posición y energía, la conectividad de red y Bluetooth, y los ajustes de seguridad.

## Cómo funcionan estas pantallas

Todo está en la pantalla **Ajustes**. **Usuario**, **LoRa**, **Canales** y **Seguridad** aparecen
ahí directamente, bajo **Configuración**. **Dispositivo**, **Posición**, **Energía**, **Red**,
**Pantalla** y **Bluetooth** están un nivel más abajo, en **Ajustes → Configuración del dispositivo**.
**Red** aparece solo en nodos con Wi-Fi o Ethernet, y **Bluetooth** solo en nodos con Bluetooth.

El campo **Buscar ajustes** de la parte superior de la pantalla **Ajustes** encuentra un ajuste por su
nombre, su descripción o un término relacionado, como *ttl* para **Límite de saltos**. Al elegir un
resultado se abre la pantalla que contiene el ajuste, se desplaza hasta él y lo resalta un momento.
Mientras administras un nodo remoto, los resultados no incluyen los ajustes propios de la app de este
teléfono.

Sin ningún nodo conectado, las pantallas se abren igualmente y muestran los últimos ajustes leídos de
tu propio nodo, bajo la línea *Conecta una radio para cambiar estos ajustes.* Los controles permanecen
desactivados hasta que se conecte un nodo.

Los ajustes usan controles estándar: menús desplegables, interruptores y deslizadores:

| Control | Captura de pantalla |
|---------|------------|
| Menú desplegable | ![Un ajuste de menú desplegable, desplegado para mostrar su lista de opciones](../../assets/screenshots/settings_dropdown.png) |
| Interruptor | ![Un ajuste de interruptor en la posición de encendido](../../assets/screenshots/settings_switch.png) |
| Deslizador | ![Un ajuste de deslizador con su valor numérico actual](../../assets/screenshots/settings_slider.png) |

## Ajustes de usuario

### Perfil de usuario

En **Ajustes → Usuario**. La pantalla también muestra el **ID de nodo** y el **Modelo de hardware**, solo de lectura.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Radioaficionado con licencia (Ham) | Actívalo si tienes una licencia de radioaficionado. Activarlo requiere confirmar en un cuadro de diálogo, porque el modo con licencia elimina las claves de cifrado de los canales y envía todo el tráfico en texto plano. En firmware que firma paquetes, el resumen añade que una NodeInfo firmada vincula tu indicativo con la clave de tu nodo sin demostrar que tienes la licencia, y que la firma detecta cambios pero no hace privado el tráfico ni evita las repeticiones. En tu propio nodo, cambia **Nombre largo** por **Indicativo** (hasta 7 caracteres) y añade un **Nombre largo** aparte y opcional, que se añade tras el indicativo. Mediante administración remota el campo sigue llamándose **Nombre largo** | Desactivado |
| Nombre largo | El nombre que difunde tu nodo. Hasta 24 bytes en firmware 2.8 o posterior, y 39 en firmware anterior. Para renombrar otro nodo solo en este dispositivo, consulta [Nombres a mostrar](nodes#nombres-visibles) | Lo define el firmware |
| Nombre corto | Hasta cuatro caracteres | Lo define el firmware |
| Mensaje de estado | Un texto corto y público de estado que otros nodos muestran junto al tuyo, de hasta 80 bytes; se borra con **✕** en el campo. El nodo lo difunde por la malla al cambiarlo y de nuevo cada 12 horas. Requiere firmware 2.7.20 o posterior; con firmware anterior no aparece | Vacío |
| Sin mensajes | Marca el nodo como no vigilado o de infraestructura, al que nadie debería escribir. Esta app lo muestra con un icono en la lista de nodos. Cambiarlo requiere firmware 2.6.9 o posterior | Desactivado |

### Aplicar cambios

El pie aparece en cuanto cambias algo. **Descartar** desecha el cambio, y el otro botón lo escribe en el
nodo: dice **Guardar y reiniciar** en las pantallas que el firmware aplica con un reinicio (Posición,
Red, Bluetooth, Seguridad y la mayoría de pantallas de módulos), y **Guardar** en el resto.

El mensaje de estado se guarda con el mismo **Guardar**, pero nunca reinicia el nodo y, como el resto de
esta pantalla, también se puede editar en un nodo remoto que administras. Para tu propio nodo hay un
atajo mientras está conectado: mantén pulsado tu nodo en la [lista de nodos](nodes.md) y elige
**Actualizar estado**. El firmware antiguo y un nodo desconectado no tienen atajo; el propio campo sigue
siendo la vía.

## Configuración del dispositivo

En **Ajustes → Configuración del dispositivo → Dispositivo**. Estos ajustes definen el papel del nodo en la malla y el comportamiento local de su hardware.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| GPIO del botón / GPIO del zumbador | Avanzado: a qué pines están conectados el botón de usuario y el zumbador PWM | 0 (predeterminado de la placa) |
| Device Role | Comportamiento del nodo: **Client**, **Client Mute**, **Client Hidden**, **Client Base**, **Router**, **Router Late**, **Tracker**, **Sensor**, **TAK**, **TAK Tracker** o **Lost and Found**. La descripción del papel elegido aparece bajo el campo. Al elegir **Router** o **Router Late** se abre un cuadro en el que confirmas que has leído la guía sobre papeles del dispositivo; hasta entonces **Aceptar** está desactivado | Client |
| Desactivar latido del LED | Controla el LED de estado que parpadea. Pese a su nombre, el interruptor está encendido cuando el LED parpadea | Activado (el LED parpadea) |
| Doble toque como botón | Trata un doble toque en un acelerómetro compatible como una pulsación del botón | Desactivado |
| Intervalo de difusión de información del nodo | Cada cuánto vuelve a anunciarse el nodo. Un menú con intervalos fijos: **Sin definir** y luego de 3 a 72 horas | 3 horas |
| Modo de retransmisión | Qué paquetes retransmite el nodo: **Todos**, **Todos sin decodificar**, **Solo local**, **Solo conocidos**, **Ninguno** o **Solo portnums principales**. La descripción del modo elegido aparece bajo el campo. **Ninguno** no se permite con los papeles Router | Todos |
| Zona horaria | Cadena de zona horaria POSIX para las fechas en la pantalla del nodo y en su registro. **Usar la zona horaria de este dispositivo** la rellena desde el teléfono u ordenador que ejecuta la app, y **✕** la borra | Vacío |
| Ping ad hoc con triple clic | Envía una posición en el canal principal al pulsar tres veces el botón de usuario | Activado |

## Configuración LoRa

En **Ajustes → LoRa**. Estos ajustes deciden dónde y cómo transmite el nodo. La región, el preajuste y los
ajustes manuales del módem están en la tarjeta **Opciones**. Los demás están en **Avanzado**.

> ⚠️ **Importante:** Operar sin la región correcta puede infringir la normativa radioeléctrica local. Consulta la [guía de configuración de región](https://meshtastic.org/docs/getting-started/initial-config) en meshtastic.org para más detalles.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Ancho de banda (kHz) | Solo modo manual: el ancho de banda del canal en kHz, escrito directamente. En la región de 2,4 GHz la app ofrece en su lugar una lista de los anchos de banda que admite tu nodo, encabezada por **Predeterminado (812,5 kHz)**. Un valor guardado que no esté en esa lista aparece como *No compatible* y bloquea el guardado hasta que elijas uno compatible | Del preajuste |
| Tasa de codificación | Solo modo manual: de 5 a 8, el denominador de 4/n. Más redundancia cuesta tiempo de emisión | Del preajuste |
| Sustitución de tasa de codificación | Solo modo preajuste, firmware 2.7.18 o posterior: sube la tasa de codificación del preajuste para corregir más errores, manteniendo su ancho de banda y su factor de dispersión. Solo se ofrecen tasas superiores a la del preajuste, y un preajuste que ya está en 4/8 no tiene ninguna. Los nodos con el mismo preajuste siguen oyéndose entre sí, pero cada paquete tarda más en el aire y consume más del ciclo de trabajo. Cambiar a un preajuste que ya cumple la sustitución la restablece al valor predeterminado del preajuste | Predeterminado del preajuste |
| Sustitución de frecuencia | Sustituye por completo la frecuencia de funcionamiento calculada, en MHz. No la desplaza. Mientras vale 0, el campo muestra la frecuencia calculada con **Auto** al lado | 0 (usar la calculada) |
| Ranura de frecuencia | Qué ranura usar dentro de la banda de la región. En 0 la región elige la ranura, normalmente a partir del nombre del canal principal, y el campo muestra esa ranura con **Auto** al lado | 0 (automático) |
| Límite de saltos | Cuántas veces puede repetirse un mensaje antes de dejar de reenviarse, de 0 a 7 | 3 |
| Ignorar MQTT | Descarta los paquetes que llegaron por MQTT en lugar de por el aire. El firmware lo activa automáticamente cuando eliges una región con límite de ciclo de trabajo: las bandas de la UE, Tailandia y Ucrania 433 | Desactivado, hasta que elijas una región con límite de ciclo |
| Permitir MQTT | Permite que las pasarelas reenvíen tus paquetes a MQTT | Desactivado |
| Ignorar límite de ciclo | Ignora el límite de ciclo de trabajo de la región. Ilegal en la mayoría de regiones; actívalo solo donde lo permita tu licencia | Desactivado |
| Ventilador PA desactivado | Apaga el ventilador del amplificador de potencia. Solo aparece en hardware que lo tiene | Desactivado |
| Preajustes | Equilibrio entre velocidad y alcance, por su nombre completo, como **Long Range - Fast**. Consulta [Preajustes de módem](#preajustes-de-módem) | Long Fast. Cuando un nodo con firmware 2.8 o posterior se configura por primera vez en la región Estados Unidos, la app elige Long Turbo |
| Región | Región normativa para las bandas de frecuencia. Debes configurarla antes de transmitir. En firmware 2.8 o posterior, la primera región que configures también crea la clave de identidad del nodo y le asigna un número de nodo nuevo | Sin definir (hay que configurarla) |
| Ganancia RX reforzada | Ganancia de recepción extra en radios SX126x; consume un poco más de corriente | Activado |
| Factor de dispersión | Solo modo manual: de 5 a 12. Más alto llega más lejos, pero más despacio. En radios SX127x (RF95) el firmware no acepta 5 ni 6 y usa 11 en su lugar | Del preajuste |
| Transmisión activada | Desactivarlo convierte el nodo en solo recepción | Activado |
| Potencia de transmisión | En dBm. 0 usa la potencia máxima legal en la región, lo que sirve para la mayoría de nodos | 0 (máximo de la región) |
| Modo transparente | Convierte el nodo en un módem LoRa en bruto para otro programa, como meshtasticd. La app pide confirmación antes de activarlo, porque la mensajería, las posiciones, las actualizaciones de nodos y la administración remota dejan de funcionar desde la app mientras esté activo. Solo puedes cambiarlo en el nodo al que estás conectado; un nodo remoto que lo tenga activo se muestra en solo lectura, porque la administración remota no llega a un nodo en modo transparente. El firmware que no lo admite ignora el ajuste, y al guardar se indica. Consulta [Modo transparente](connections#modo-transparente) | Desactivado |
| Usar preajuste | Desactívalo para fijar a mano el **Factor de dispersión**, la **Tasa de codificación** y el **Ancho de banda**, en lugar de tomarlos del preajuste del módem | Activado |

La lista de preajustes también se filtra según lo que permite legalmente tu región, así que un preajuste
permitido en una región no aparece en otra. Cambiar de región puede, por tanto, dejar tu preajuste actual
ilegal: la app lo corrige por ti, cambiando al predeterminado de la región en lugar de dejar un ajuste
no utilizable. La lista de regiones se filtra según lo que admite tu firmware, así que las regiones
añadidas en la 2.8 aparecen solo con la 2.8 o posterior, junto con la región que ya tenga configurada el nodo.

Algunas regiones son asignaciones de radioaficionado cuyos preajustes solo pueden usar operadores con
licencia. En firmware 2.8 o posterior, la app conoce cuáles son esas regiones y atenúa toda la lista
**Preajustes** hasta que actives **Radioaficionado con licencia (Ham)** en el nodo que configuras; el
texto bajo el campo lo indica mientras la lista está atenuada.

### Preajustes de módem

Los preajustes Lite, Narrow, Medium Turbo y Tiny necesitan firmware 2.8 o posterior; la app los oculta en nodos más antiguos.

Esta tabla usa los nombres cortos. El menú **Preajustes** escribe cada uno completo, como **Long Range - Fast**, **Short Range - Turbo** y **Lite - Slow**.

Los valores de **Límite SNR** son negativos a propósito. LoRa puede decodificar señales *por debajo* del nivel de ruido, así que un límite más negativo significa que el preajuste tolera una señal más débil y ruidosa (más alcance). Consulta [Cómo funciona el medidor de señal](signal-meter) para la explicación completa.

| Preajuste | Alcance | Velocidad | Límite SNR | Ideal para |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Zonas urbanas densas con visión directa; aplicaciones con mucho volumen de datos |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Barrios urbanos; edificios a pocas manzanas |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Alcance corto suburbano; densidad de edificios moderada |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Zonas suburbanas; densidad de edificios moderada |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Suburbano o rural; alcance moderado con menor velocidad |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | Alcance parecido a Long Fast pero con ancho de banda de 500 kHz; más rendimiento |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Uso general (predeterminado)**: alcance y velocidad equilibrados |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Rural con algo de relieve; uso ocasional |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | Banda SRD de 866 MHz de la UE (ancho de banda de 125 kHz); comparable a Medium Fast |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | Banda SRD de 866 MHz de la UE (ancho de banda de 125 kHz); comparable a Long Fast |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | Banda de 868 MHz de la UE (ancho de banda de 62,5 kHz); evita interferencias con otros dispositivos |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | Banda de 868 MHz de la UE (ancho de banda de 62,5 kHz); comparable a Long Fast |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Como Medium Fast pero con ancho de banda de 500 kHz; no es legal en todas las regiones. Necesita firmware 2.8 o posterior |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | Bandas de radioaficionado que limitan el ancho de banda ocupado; estos preajustes usan 15,6 kHz. Necesita firmware 2.8 o posterior, una radio SX126x o SX127x, y un TCXO de ±5 ppm o mejor |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | Mismas restricciones de banda que Tiny Fast, con más alcance. Mismos requisitos de firmware, nodo y TCXO |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Obsoleto. Sigue siendo seleccionable, pero podría eliminarse en una futura versión del firmware |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Obsoleto. El firmware 2.6.5 y posteriores ya no lo admiten |

#### Cómo elegir un preajuste de módem

El preajuste del módem controla el equilibrio fundamental entre **alcance** y **velocidad de datos**:

- **Los preajustes más lentos** usan más dispersión, lo que permite decodificar señales más débiles (límite SNR más bajo). Significa más alcance, pero menos bytes por segundo.
- **Los preajustes más rápidos** meten más datos en cada transmisión, pero necesitan una señal más fuerte para decodificarse.

**Orientación práctica:**

- **Malla urbana (muchos nodos, distancias cortas):** usa **Long Fast** (predeterminado) o **Short Fast**. Más velocidad significa menos congestión del aire cuando muchos nodos comparten el canal.
- **Malla rural o dispersa (pocos nodos, distancias largas):** usa **Long Moderate**. El alcance importa más que la velocidad cuando los nodos están lejos.
- **Cumplimiento normativo en la UE, 866/868 MHz:** usa **Lite Fast**, **Lite Slow**, **Narrow Fast** o **Narrow Slow**; están optimizados para las bandas SRD y de 868 MHz de la UE, con anchos de banda más estrechos.
- **Enlaces de infraestructura fija:** usa **Short Turbo** o **Long Turbo** para enlaces punto a punto dedicados, con buenas antenas y visión directa.
- **Entornos mixtos:** quédate con **Long Fast**: es el predeterminado de la comunidad y garantiza la compatibilidad con otros de tu zona.

Todos los nodos del mismo canal deben usar el mismo preajuste de módem. Los nodos con preajustes distintos
no pueden comunicarse aunque compartan frecuencia y clave de cifrado.

Las estimaciones de alcance de la tabla de [Preajustes de módem](#preajustes-de-módem) suponen terreno llano y
antenas modestas. Una ventaja de altura (colina, azotea) aumenta mucho el alcance efectivo. Un Router bien
situado con Long Fast puede superar a menudo a un nodo a nivel del suelo con Long Slow.

## Configuración de pantalla

En **Ajustes → Configuración del dispositivo → Pantalla**. Estos ajustes controlan la **pantalla del nodo**, no la de la app.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Reloj de 12 horas | Muestra el reloj del nodo en formato de 12 horas en lugar de 24 | Desactivado |
| Apuntar siempre al norte | Solo aparece en nodos con firmware anterior a 2.7.1, o mientras el ajuste siga activado. Los firmware 2.7.1 y posteriores lo ignoran: el estilo de brújula se elige en el propio nodo, en su menú **Brújula** | Desactivado |
| Encabezado en negrita | Dibuja en negrita el texto del encabezado de la pantalla | Desactivado |
| Intervalo de carrusel | Cada cuánto cambia el nodo a su siguiente pantalla por sí solo: **Sin definir** (nunca) o de 15 segundos a 15 minutos | Sin definir |
| Orientación de la brújula | Desplazamiento de giro de la rosa de la brújula: **0°**, **90°**, **180°** o **270°**, cada uno con una variante **Invertida** | 0° |
| Modo de pantalla | Diseño de la pantalla: **Diseño predeterminado de 128x64**, **Optimizado para pantallas de 2 colores**, **Barra superior invertida para pantallas de 2 colores** o **Pantallas TFT a todo color** | Predeterminado, o color en nodos con pantalla en color |
| Unidades de pantalla | **Métrico** o **Imperial** en la pantalla del nodo | Métrico |
| Voltear pantalla | Voltea la pantalla para un montaje invertido | Desactivado |
| Nombres largos de nodos | Muestra los nombres completos de los nodos en su pantalla en lugar de los cortos. Visible en firmware 2.7.13 y posteriores | Desactivado |
| Burbujas de mensajes | Dibuja los mensajes en la pantalla del nodo como burbujas. Visible en firmware 2.7.19 y posteriores | Activado en una pantalla en color de 200 píxeles o más; si no, desactivado |
| Tipo de OLED | Sustituye la detección automática de la pantalla: **Detectar automáticamente**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** o **SH1107 Rotada** | Detectar automáticamente |
| Pantalla encendida durante | Cuánto tiempo permanece encendida la pantalla tras pulsar un botón o recibir un mensaje: de 15 segundos a 1 hora, o **Siempre encendida** | 10 minutos |
| Encender pantalla al tocar o mover | Enciende la pantalla al tocar o mover el nodo. Necesita un acelerómetro | Desactivado |

## Configuración de posición

En **Ajustes → Configuración del dispositivo → Posición**. Estos ajustes deciden de dónde sale la posición del
nodo y con qué frecuencia se comparte.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Intervalo de difusión | El tiempo máximo que el nodo pasa sin difundir su posición: **Sin definir**, o de 1 minuto a 72 horas | 1 hora |
| Posición fija | Difunde una **Latitud**, **Longitud** y **Altitud** introducidas a mano en lugar de un fijo GPS en directo. **Establecer desde la ubicación de este dispositivo** las rellena desde el teléfono o navegador que ejecuta la app. En Android, cuando la aplicación no tiene acceso a la ubicación precisa, primero lo pide y usted elige precisa o aproximada. El botón para fijar la posición desde su ubicación ahora funciona también en el ordenador. | Desactivado |
| GPIO de activación GPS / GPIO de recepción GPS / GPIO de transmisión GPS | Avanzado: los pines a los que está conectado un módulo GPS adicional. Oculto en placas cuyo fabricante ya conectó el GPS, salvo que un pin ya tenga valor | 0 |
| Modo GPS | **Activado**, **Desactivado** o **No presente**. Oculto mientras **Posición fija** está activa | Depende del hardware |
| Distancia mínima | En metros. Con **Posición inteligente** activada, cuánto debes moverte antes de que se considere una difusión | 100 m |
| Intervalo mínimo | Con **Posición inteligente** activada, el intervalo más corto entre difusiones una vez cumplida la distancia | 5 minutos |
| Indicadores de posición | Un grupo de casillas que elige qué campos viajan con la posición, como la altitud, su referencia y precisión, los satélites visibles y la marca de tiempo | **Altitud**, **La altitud es sobre el nivel del mar**, **Velocidad del vehículo**, **Rumbo del vehículo**, **DOP**, **Número de satélites** |
| Posición inteligente | Difunde según el movimiento, no solo según el reloj | Activado |
| Intervalo de actualización | Cada cuánto pide el nodo una posición a su GPS. Oculto mientras **Posición fija** está activa | 2 minutos |

## Configuración de energía

En **Ajustes → Configuración del dispositivo → Energía**. Estos ajustes equilibran la duración de la batería y la disponibilidad.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Corrección manual del ADC | Activa una corrección manual para las lecturas de voltaje de la batería | Desactivado |
| Sustitución del ADC | El factor de corrección en sí; solo se muestra mientras la sustitución está activa | — |
| Dirección I2C de INA_2XX de la batería | Dirección de un sensor de energía externo de la serie INA, si está instalado | 0 |
| Tiempo mínimo de actividad | El tiempo mínimo que el nodo permanece despierto una vez activado | 10 segundos |
| Ahorro de energía | Dormir todo lo posible. En los papeles Tracker y Sensor incluye la radio LoRa. No recomendado para un nodo que uses con la app, ni para uno sin botón de usuario | Desactivado |
| Apagado al perder energía | Cuánto tiempo tras quitar la alimentación externa se apaga el nodo. **Sin definir** lo desactiva, y los valores de menos de 30 segundos se suben a 30 | Sin definir |
| Duración del sueño profundo | Cuánto dura el estado de sueño más profundo | — |
| Tiempo de espera del Bluetooth | Cuánto espera a que se conecte un teléfono antes de dormir | 1 minuto |

## Configuración de red

En **Ajustes → Configuración del dispositivo → Red**, en nodos con Wi-Fi o Ethernet. Cuando el nodo está en una
red, una tarjeta **Conexiones actuales:** en la parte superior muestra su **IP Wi-Fi:** o **IP Ethernet:**.

> ⚠️ **Aviso:** Activar **Wi-Fi activado** o **Ethernet activado** corta la conexión Bluetooth entre tu teléfono y el nodo. Vuelve a conectarte por red después desde la pantalla [Conexiones](connections), o desactiva el Wi-Fi de nuevo desde la propia pantalla del nodo o por USB. Guardar esta pantalla también reinicia siempre el nodo.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Modo de dirección | **DHCP**, o **Estática** con los cuatro campos de dirección que siguen | DHCP |
| Ethernet activado | Usa una conexión por cable. Solo aparece en hardware con Ethernet | Desactivado |
| IP / Puerta de enlace / Máscara de subred / DNS | La dirección estática; solo aparece cuando el **Modo de dirección** es **Estática** | — |
| Servidor NTP | Servidor de sincronización horaria | `meshtastic.pool.ntp.org` |
| Contraseña | Contraseña de la red. Aparece solo cuando **Wi-Fi activado** está activo | — |
| Servidor Rsyslog | Servidor de registro remoto | — |
| SSID | Nombre de la red a la que conectarse. Aparece solo cuando **Wi-Fi activado** está activo. **Elegir una red Wi-Fi de la lista** muestra las redes de 2,4 GHz cercanas al teléfono u ordenador (la red actual aparece arriba; un candado marca las redes con contraseña). Tras elegir una red con contraseña, una ventana aparte la pide, y después de **Conectar** la radio recibe la red y la contraseña de inmediato y se une (como **Enviar**); una red sin contraseña se conecta de inmediato. La app nunca lee las contraseñas guardadas del teléfono. **Escanear código QR de Wi-Fi** rellena este campo y **Contraseña** a partir de un código QR de Wi-Fi estándar; en Android, acercar el teléfono a una etiqueta NFC de Wi-Fi mientras esta pantalla está abierta los rellena de la misma forma, y la app ofrece abrir los ajustes del sistema si el NFC está desactivado | — |
| Difusión UDP | Comparte el tráfico de la malla con otros nodos a través de la red local | Desactivado |
| Wi-Fi activado | Conecta el nodo al Wi-Fi | Desactivado |

![Configuración de red con una dirección IPv4 estática introducida](../../assets/screenshots/settings_ipv4_field.png)

## Configuración de Bluetooth

En **Ajustes → Configuración del dispositivo → Bluetooth**, en nodos con Bluetooth.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Bluetooth activado | Activa o desactiva el Bluetooth del nodo | Activado, salvo en algunos nodos con pantalla en color |
| PIN fijo | PIN para emparejar, que se usa con **PIN fijo**. Debe tener seis dígitos, del 100000 al 999999, así que no se admite un cero inicial. El campo se pone en rojo y **Guardar** queda desactivado cuando editas el PIN y no es válido, o cuando el **Modo de emparejamiento** es **PIN fijo** y el PIN no es válido | 123456 |
| Modo de emparejamiento | **PIN aleatorio**, **PIN fijo** o **Sin PIN (Just Works)** | **PIN aleatorio** en nodos con pantalla, **PIN fijo** en nodos sin pantalla |

## Configuración de seguridad

En **Ajustes → Seguridad**. La pantalla está agrupada en tarjetas: **Autenticidad de paquetes**, **Clave de mensaje directo**
(el par de claves de tu nodo), **Claves de administración**, **Registros** y **Administración**.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Clave de administración | Claves públicas autorizadas a administrar este nodo de forma remota, hasta tres | Ninguna |
| Copias de seguridad de claves | Guarda en este teléfono una copia cifrada de las claves del nodo. Solo para tu propio nodo, y no en la app de escritorio | — |
| Registros de depuración | Muestra el registro de depuración en directo por serie, y permite ver y exportar los registros del nodo con la posición oculta por Bluetooth | Desactivado |
| Eliminar copia de claves | Elimina del teléfono la copia de seguridad de claves guardada | — |
| Dispositivo gestionado | Bloquea toda la lista de Configuración, no solo los canales: cada ajuste del nodo pasa a solo lectura y solo un administrador puede cambiar algo. Solo se puede elegir cuando una **Clave de administración** tiene una clave de 32 bytes, y al guardar sin ninguna clave de administración de 32 bytes se desactiva. La app comprueba solo la longitud, así que confirma que un dispositivo administrador tiene la clave privada correspondiente antes de activarlo. Si se pierden todas las claves de administración, la única recuperación es borrar el nodo con el [Web Flasher](https://flasher.meshtastic.org) | Desactivado |
| Clave privada | La clave privada de tu nodo (manéjala con cuidado). Aparece oculta cuando ves otro nodo por administración remota, porque el firmware no la envía | Generada por el nodo |
| Nivel de protección | Cómo se tratan los paquetes sin firmar: **Estricto — Exigir autenticación**, **Equilibrado — Preferir autenticados** o **Compatible — Aceptar sin firmar**. Necesita firmware que admita la firma de paquetes; **Estricto** pide confirmación | Compatible |
| Clave pública | La clave pública de tu nodo (solo lectura) | Derivada de la clave privada |
| Regenerar clave privada | Emite un nuevo par de claves para este nodo, tras una confirmación. Todo el que conociera tu clave antigua debe aprender la nueva | — |
| Restaurar claves | Vuelve a escribir en el nodo las claves guardadas (disponible cuando existe una copia) | — |
| Consola serie | Consola serie a través de la Stream API | Activado |

### Modo de bloqueo

El bloqueo cifra el almacenamiento del dispositivo y exige una frase de paso en cada conexión. Necesita
firmware compatible; si no, la fila no aparece.

> ⚠️ **Aviso:** No hay recuperación de la frase de paso. Si la pierdes, hay que borrar el dispositivo
> para recuperarlo, lo que destruye sus claves, canales y ajustes.

Al activarlo, se te pide definir y confirmar una frase de paso, y confirmar que **bloquea el puerto de
depuración (SWD) en el hardware donde el bloqueo surte efecto**. Esa parte no se puede revertir desde la
app. Desactivar el bloqueo más tarde descifra el almacenamiento y reinicia el dispositivo, pero el puerto
sigue bloqueado. Volver a abrirlo requiere un borrado completo del chip con una sonda de depuración, lo que
destruye todo lo que hay en el dispositivo.

Junto a la frase de paso defines los límites que terminan una sesión automáticamente:

| Campo | Qué hace |
|---|---|
| Arranques restantes | Cuántos arranques del dispositivo sobrevive el estado desbloqueado. Empieza en 50 |
| Horas hasta caducar | Duración del estado desbloqueado según el reloj |
| Límite de sesión (minutos) | Límite de tiempo de funcionamiento por arranque del estado desbloqueado. 0, el predeterminado, significa sin límite |

Una vez activo, la fila dice *Activo — almacenamiento cifrado, esta conexión autenticada* cuando está
desbloqueado, o *Activo — introduce tu frase de paso para desbloquear esta conexión* cuando no lo está.
**Bloquear ahora** termina la sesión actual de inmediato. Las frases de paso erróneas repetidas tienen un
retardo progresivo antes de poder intentarlo de nuevo.

## Temas relacionados

- [Ajustes — Módulos y administración](settings-module-admin) — módulos opcionales y administración del dispositivo
- [Medidor de señal](signal-meter) — cómo los preajustes de módem afectan a los umbrales de calidad de señal
- [Configuración LoRa](https://meshtastic.org/docs/configuration/radio/lora) — referencia detallada de LoRa en meshtastic.org
- [Configuración inicial](https://meshtastic.org/docs/getting-started/initial-config) — guía de configuración de región en meshtastic.org
