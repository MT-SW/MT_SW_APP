---
title: MQTT
parent: Guía del usuario
nav_order: 11
last_updated: 2026-12-26
description: Conecta tu malla a internet: configuración del broker MQTT, capas de cifrado e informes para el mapa.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT conecta tu malla de red con internet, permitiendo la comunicación a larga distancia más allá del alcance de radio.

## Descripción general

El módulo MQTT conecta tu nodo a un broker MQTT, lo que permite:
- Que los mensajes lleguen a nodos de mallas físicas distintas a través de internet
- La integración con sistemas de domótica y monitorización
- Publicar las posiciones de los nodos en el mapa público de la malla
- Canalizaciones de datos personalizadas para registro y alertas

## Cómo funciona

```text
[Tu nodo] → Radio → [Nodo puerta de enlace con Wi-Fi] → Broker MQTT → [Puerta de enlace remota] → Radio → [Nodo remoto]
```

Una puerta de enlace con acceso a internet (Wi-Fi o Ethernet) publica los mensajes de la malla en un tema MQTT. Las puertas de enlace remotas suscritas al mismo tema inyectan esos mensajes en su malla local.

## Configuración

### Activar MQTT

1. Ve a **Ajustes → Configuración del módulo → MQTT**.
2. Activa **MQTT activado**.
3. Configura la conexión al broker:

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| **Dirección** | Nombre de host del broker MQTT. Vacío significa el broker público | mqtt.meshtastic.org |
| **Usuario** | Autenticación en el broker | meshdev |
| **Contraseña** | Autenticación en el broker | large4cats |
| **Cifrado activado** | Los paquetes publicados siguen cifrados con la clave del canal | Activado |
| **Salida JSON activada** | Solo se muestra para un nodo con firmware anterior a 2.8, o mientras el ajuste sigue activo. Consulta [Formatos de mensaje](#formatos-de-mensaje) | Desactivado |
| **TLS activado** | Conexión segura con el broker | Desactivado |
| **Tema raíz** | Tema base de los mensajes. Se aceptan letras de cualquier escritura. Un campo vacío usa el valor predeterminado del firmware | `msh`, que el nodo reescribe como `msh/<REGIÓN>` cuando eliges una región mientras usa el broker público |
| **Proxy de cliente MQTT** | Retransmite MQTT a través de la aplicación conectada | Desactivado |
| **Informe al mapa** | Informa de la posición al mapa público | Desactivado |

Una raíz que el nodo rechazaría pone el campo en rojo y bloquea **Guardar**: espacios o caracteres de control, `+` o `#`, una barra final, dos barras seguidas o un último segmento `2`. El campo admite como máximo 31 bytes (æ, ø y å cuentan como dos) e ignora lo que se escriba a partir de ese límite.

### Estado de la conexión y prueba de conexión

La parte superior de la pantalla de ajustes de MQTT muestra el estado del relé que ejecuta esta aplicación: **Conectado**, **Conectando…**, **Reconectando…**, **Desconectado**, o **Inactivo**. Se lee como
**Inactivo** siempre que la aplicación no esté retransmitiendo, lo que incluye el caso normal de un nodo que llega
al broker por su propio Wi-Fi o Ethernet.
La conexión propia del nodo con el broker no se informa
aquí.

Cuando el broker acepta la conexión pero rechaza una suscripción, el estado indica los temas rechazados y el motivo
del broker: *Conectado, pero el broker rechazó todos los temas* si no se concedió ninguno, o *Conectado, pero el
broker rechazó* seguido de los temas si solo se concedieron algunos. La causa habitual es la lista de control de
acceso del broker.

**Probar conexión** comprueba el broker antes de guardar los ajustes en el nodo, y distingue los modos de fallo: que el
nombre de host no se resuelva, que la conexión TCP sea rechazada, que falle TLS, que se agote el tiempo de espera o que
el broker rechace tus credenciales con un motivo.

En escritorio, un broker cuyo certificado procede de una autoridad de certificación privada funciona una vez que el
sistema operativo confía en esa autoridad. Reinicia la aplicación después de añadir la autoridad.

En la aplicación web, el navegador solo llega a un broker mediante WebSocket. Con una dirección de broker simple,
incluido `mqtt.meshtastic.org`, **Probar conexión** y **Buscar temas cerca de ti** se detienen con el mensaje «Un
navegador solo llega a MQTT mediante WebSocket. Configura la dirección del broker con su URL wss://», y lo mismo ocurre
con el estado una vez que **Proxy de cliente MQTT** tiene la aplicación retransmitiendo; sin él, el estado permanece en
**Inactivo**. Esto cubre solo lo que la propia aplicación conecta; la conexión de un nodo al broker por su propio
Wi-Fi no se ve afectada.

### Buscar temas cerca de ti

El tema de región (`msh/US`) lleva todas las puertas de enlace de la región. **Buscar temas cerca de ti**, debajo del
campo de tema raíz, escucha el broker durante un minuto y enumera las raíces más específicas en uso a tu alrededor, con
el número de nodos escuchados en cada una.

- **Cerca de ti** enumera la región, después el país cuando el broker lo muestra en uso (`msh/EU_868/DE`), y luego tu
  estado o provincia y tu ciudad, con nombre a partir de la posición del nodo o, si no está disponible, la ubicación del
  teléfono o del ordenador que usas. Los nombres de lugar proceden del geocodificador de ese dispositivo cuando lo tiene
  (Android), que puede consultarlos en línea; la ubicación en sí nunca llega al broker. Las raíces comunitarias cuyos
  nombres no indican dónde están (`msh/US/DMV`) aparecen cuando sirven a tu zona, desde un directorio que la aplicación actualiza desde la API de Meshtastic.
- **Temas activos** enumera todas las demás raíces escuchadas. Primero aparecen las raíces de tu estado o ciudad, luego
  las de los estados vecinos, y después el resto.
- **Tema personalizado** acepta cualquier raíz que el nodo admita: hasta 31 bytes (las letras como æ, ø y å cuentan
  como dos), sin barra final ni `+` o `#`. Las sugerencias conservan las letras propias de tu lugar, así que una raíz
  como `msh/EU_868/NO/Østlandet` se ofrece y se guarda tal cual está escrita.

El buscador solo se suscribe y no publica nada. Al elegir un tema se rellena el campo de tema raíz, y nada llega al
nodo hasta que guardas. Necesita que la región LoRa esté configurada. Sin ubicación, o en escritorio, sigue
enumerando la región y todas las raíces que escucha.

### Proxy MQTT en esta aplicación

Si tu nodo no tiene acceso a internet propio, puede usar la aplicación como su puerta de enlace MQTT. Activa **MQTT activado** y **Proxy de cliente MQTT** en la configuración del módulo. La aplicación retransmite entonces el tráfico MQTT entre el nodo y el broker a través de la conexión a internet de tu teléfono u ordenador.

El interruptor **Proxy MQTT en esta aplicación**, en la parte superior de la pantalla de ajustes de MQTT, indica si este relé está en marcha y permite cortarlo (o reiniciarlo) de inmediato, sin editar ni volver a guardar la configuración MQTT del nodo. Un tema raíz que contenga `+` o `#` detiene el relé con **MQTT detenido: el tema raíz contiene + o #. Elimínalo en los ajustes de MQTT.** Quita el carácter, guarda los ajustes de MQTT y vuelve a activar el relé cuando el nodo se reconecte.

En Android, la app mantiene el teléfono despierto mientras el relé está conectado al broker, así los mensajes siguen puenteándose con la pantalla apagada. Esto consume más batería. Desactiva el interruptor cuando no necesites el relé.

### Broker público predeterminado

La comunidad mantiene un broker público en `mqtt.meshtastic.org`. Está pensado para uso general y para pruebas.

Cuando esta aplicación retransmite MQTT para el nodo, las conexiones a ese broker siempre usan TLS en el puerto 8883 aunque **TLS activado** esté desactivado. Esa mejora la aplica la propia aplicación, y el interruptor lo indica. Un nodo que llega al broker por su propio Wi-Fi o Ethernet no fuerza nada: usa **TLS activado** tal como está guardado, así que actívalo tú mismo o el nodo se conecta sin cifrar por el puerto 1883. Para cualquier otro broker, el interruptor decide en ambos casos. Un puerto escrito en la dirección, como en `broker.example.com:8884`, se conserva; sin él, TLS usa el puerto 8883 y las conexiones sin cifrar usan el 1883.

> 🔒 **Privacidad:** Los mensajes del broker público pueden leerlos todos los suscritos. Usa siempre cifrado de canal para las comunicaciones privadas.

### Broker privado

Para más privacidad y control, puedes ejecutar tu propio broker MQTT:
- Mosquitto (ligero, de código abierto)
- HiveMQ
- EMQX

Configura tu nodo para que apunte a tu broker privado con las credenciales adecuadas.

## Informe al mapa

Cuando **Informe al mapa** está activado, tu nodo publica periódicamente un informe de mapa en el broker. El informe sale sin cifrar, sean cuales sean las claves de tus canales, e incluye el ID de tu nodo, su nombre largo y corto, la ubicación aproximada, el modelo de hardware, el rol, la versión del firmware, la región LoRa, el preajuste del módem y el nombre del canal principal.

Al activarlo se abre una tarjeta de consentimiento. Activa **Acepto.** y elige un **Intervalo de publicación en el mapa** de una hora o más; la pantalla no guarda hasta que lo hagas. Un control deslizante, sin etiqueta propia, fija la precisión de la posición de 12 a 15, y la aplicación muestra la precisión resultante como una distancia ±, para que publiques una ubicación aproximada en lugar de una exacta.

Los informes aparecen en [meshmap.net](https://meshmap.net) y en servicios comunitarios de mapas similares.

> 🔒 **Privacidad:** Un informe de mapa puede leerlo cualquiera suscrito al broker. Deja **Informe al mapa** desactivado si no quieres que se publique tu ubicación aproximada.

## Subida frente a bajada

| Dirección | Descripción |
|-----------|-------------|
| **Subida** | Mensajes de la malla → broker MQTT |
| **Bajada** | Mensajes del broker MQTT → malla |

La subida y la bajada son ajustes por canal, no ajustes del módulo MQTT. Abre **Ajustes → Canales**, toca el canal y usa **Subida MQTT activada** y **Bajada MQTT activada**. Cada canal que quieras puentear hacia fuera necesita la subida activada, y cada canal en el que quieras inyectar tráfico MQTT necesita la bajada activada.

## Formatos de mensaje

Las puertas de enlace publican paquetes como protobufs binarios de la malla en el tema `/2/e/`, que es lo que usa el puenteo entre nodos de la malla.

El firmware 2.7 y anteriores también puede publicar JSON legible en el tema `/2/json/` para consumidores fuera de la malla, como paneles y domótica, cuando `json_enabled` está activado. El firmware 2.8 eliminó el soporte de JSON e ignora ese campo. La aplicación muestra **Salida JSON activada** solo para un nodo con firmware antiguo, o mientras el ajuste sigue activo; y mientras está activado, el proxy MQTT de la aplicación también se suscribe al tema `/2/json/` y decodifica esas cargas.

## Cifrado y privacidad

Entender el modelo de cifrado por capas:

1. **El cifrado del canal** se aplica en la malla *antes* de MQTT. Si tu canal tiene una PSK, la carga MQTT ya está cifrada: el broker y cualquier suscriptor ven solo el texto cifrado.
2. **Cifrado activado** (el ajuste del módulo) decide qué copia del paquete publica la puerta de enlace: no es una capa extra. Si lo dejas activado, el broker recibe el paquete todavía cifrado con la clave de tu canal. Si lo desactivas, la puerta de enlace publica el paquete descifrado, y cualquiera suscrito al tema lee tus mensajes en claro. Desactívalo solo si eres dueño del broker y quieres cargas sin cifrar para un panel.
3. **TLS** cifra la conexión TCP con el propio broker, evitando la escucha a nivel de red.

> 🔒 **Seguridad:** El canal público predeterminado tiene una clave muy conocida. Los mensajes del canal predeterminado enviados por MQTT están, en la práctica, **sin cifrar**: cualquiera puede descifrarlos. Usa siempre una PSK propia para las comunicaciones privadas.

## Buenas prácticas

- Usa cifrado a nivel de canal (PSK) en los canales que puentean a MQTT.
- No actives MQTT en un nodo sin acceso propio a internet, a menos que **Proxy de cliente MQTT** esté activado (el nodo pone en cola los mensajes que no puede enviar y desperdicia memoria).
- Usa un broker privado en despliegues sensibles.
- Ten en cuenta el tiempo de emisión al bajar mensajes desde temas MQTT muy activos: cada mensaje bajado consume tiempo de emisión en tu malla local.
- Considera activar solo la subida si solo necesitas monitorizar tu malla a distancia sin inyectar mensajes de vuelta.

## Solución de problemas

### MQTT no conecta

- **Comprueba el Wi-Fi**: la puerta de enlace debe tener una conexión activa a internet (Wi-Fi o Ethernet). MQTT no funciona por el propio enlace de radio LoRa.
- **Verifica las credenciales**: con credenciales incorrectas, la mayoría de los brokers fallan en silencio; revisa si hay espacios al final.
- **Cortafuegos**: el puerto 1883 (MQTT) o el 8883 (MQTT sobre TLS) debe ser accesible. Algunas redes solo permiten tráfico web (puertos 80 y 443).
- **Resolución DNS**: si usas un nombre de host de broker propio, verifica que el nodo puede resolverlo. Prueba la dirección IP del broker directamente.

### Los mensajes no se puentean

- **Revisa los ajustes de subida y bajada**: si solo está activada la subida, los mensajes van de la malla a MQTT, pero no de vuelta. Activa la bajada en la puerta de enlace receptora.
- **Canal distinto**: ambas puertas de enlace deben compartir el mismo canal con la misma PSK. Una diferencia hace que los mensajes se cifren con claves distintas y aparezcan como basura.
- **Tema distinto**: ambas puertas de enlace deben usar exactamente el mismo tema raíz. En el broker público, configurar una región reescribe una raíz predeterminada como `msh/<REGIÓN>` (por ejemplo `msh/US`), así que las puertas de enlace de regiones distintas no se encuentran hasta que des a ambas la misma raíz explícita. El firmware 2.8.0 y anteriores también reescriben una raíz que empieza por `msh` en un broker privado.
- **Ignorar MQTT activado**: en una región con límite de ciclo de trabajo, el nodo activa **Ignorar MQTT** (configuración LoRa, **Avanzado**) al fijar la región, y después descarta todos los paquetes que le llegaron por MQTT. Desactívalo en los nodos receptores, no solo en la puerta de enlace.
- **Enviar a MQTT desactivado**: en un broker público, una puerta de enlace solo sube los paquetes de otros nodos si el nodo emisor tiene **Enviar a MQTT** (configuración LoRa, **Avanzado**) activado. Tu propio tráfico se puentea de todos modos; el de tus vecinos no, hasta que ellos lo activen.

## Temas relacionados

- [Ajustes — Módulos y administración](settings-module-admin): referencia de la configuración del módulo MQTT
- [Mensajes y canales](messages-and-channels): cifrado de canales y configuración de PSK
- [Guía de integración MQTT](https://meshtastic.org/docs/software/integrations/mqtt): documentación detallada de MQTT en meshtastic.org
