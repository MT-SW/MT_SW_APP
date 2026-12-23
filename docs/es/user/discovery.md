---
title: Descubrimiento de la malla local
parent: Guía del usuario
nav_order: 12
last_updated: 2026-11-20
description: Explora tu red mesh: el escáner de descubrimiento de la malla local, las rutas de traceroute, los mapas de vecinos y las herramientas de descubrimiento de nodos.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Descubrimiento de la malla local

Las herramientas de descubrimiento te ayudan a entender **cómo** está conectada tu red mesh: qué nodos se oyen entre sí, por qué caminos viajan los mensajes y dónde hay cuellos de botella o enlaces débiles.

La app ofrece dos enfoques complementarios:

- **Descubrimiento de la malla local (escáner)**: un modo automático que hace rotar tu nodo conectado por distintos preajustes LoRa, escucha en cada uno y clasifica cuál funciona mejor en tu ubicación.
- **Exploración manual**: traceroute, Info de vecinos y la lista de nodos, que puedes usar en cualquier momento para investigar caminos concretos y la topología.

## Descubrimiento de la malla local (escáner)

El descubrimiento de la malla local es un modo de escaneo dedicado que te ayuda a encontrar el mejor preajuste de módem LoRa para tu ubicación y a ver qué nodos están activos en cada preajuste. Hace rotar tu nodo conectado por uno o más preajustes que elijas, permanece en cada uno durante un tiempo fijo para recoger paquetes y después analiza y clasifica los resultados.

Conecta tu nodo y abre **Ajustes → Avanzado → Descubrimiento de la malla local**. En Android, la sección **Avanzado** aparece solo para un nodo conectado localmente, nunca a través de la administración remota, y permanece atenuada hasta que la app termina de leer la configuración del nodo. En un dispositivo gestionado sus entradas están desactivadas, excepto el **Panel de depuración**, que lee registros locales de la app y sigue disponible. En escritorio, el descubrimiento de la malla local tiene su propia entrada en la pantalla de Ajustes, sin esa restricción.

El descubrimiento cambia la configuración LoRa de tu nodo mientras escanea, y después restaura tu configuración original al terminar.

Cada preajuste se escanea en la malla pública: la ranura de frecuencia por defecto de ese preajuste, decodificada con el canal público por defecto. Si tu nodo usa una ranura de frecuencia personalizada, el escaneo usa la ranura por defecto y devuelve tu ranura al terminar. Si tu canal principal tiene un nombre o una clave personalizados, el escaneo cambia primero al canal público por defecto antes del primer cambio de preajuste y restaura tu canal cuando termina el escaneo, tanto si se completa, como si lo detienes o si falla. Los cambios de canal no reinician el nodo, así que esto ocurre al instante al principio y al final del escaneo.

### Configurar un escaneo

Antes de empezar, configura estos controles:

| Control | Descripción |
|---------|-------------|
| **Preajustes LoRa** | Selecciona uno o más preajustes para escanear. El descubrimiento permanece en cada preajuste seleccionado por turnos. |
| **Tiempo de escucha** | Tiempo de escucha en cada preajuste. Elige entre 1, 5, 15, 30, 45, 60, 90, 120 o 180 minutos. Los tiempos de escucha más largos recogen más paquetes y dan una imagen más clara, pero tardan más. |
| **Mantener la pantalla encendida** | Mantiene la pantalla encendida durante el escaneo. El propio escaneo mantiene un bloqueo de CPU durante toda su ejecución y muestra una notificación **Escaneando preajustes LoRa…**, así que sigue recogiendo datos con la pantalla apagada o la app en segundo plano. |

El botón **Iniciar escaneo** permanece desactivado, con una explicación de por qué, hasta que el escaneo puede ejecutarse. Motivos habituales por los que está desactivado:

- El nodo **no está conectado**.
- **No hay preajustes** seleccionados para escanear.
- El preajuste seleccionado usa **2,4 GHz**, que tu hardware no admite.

### Progreso en directo

Mientras se ejecuta un escaneo, el descubrimiento muestra su etapa actual:

| Etapa | Qué está pasando |
|-------|------------------|
| **Preparando el escaneo** | Guardando tu configuración LoRa actual y tu canal principal, y preparándose para escanear. |
| **Cambiando a \<preajuste\>** | Cambiando el nodo al siguiente preajuste que se va a probar. |
| **Reconectando en \<preajuste\>** | Restableciendo la conexión tras el cambio de preajuste. |
| **Escuchando en \<preajuste\>** | Escuchando en el preajuste actual para recoger paquetes, con una cuenta atrás hasta el siguiente paso. |
| **Analizando resultados** | Procesando los paquetes recogidos y clasificando los preajustes. |
| **Restaurando el preajuste original** | Devolviendo tu configuración LoRa original. |
| **Cancelando el escaneo** | Has tocado **Detener escaneo**; los resultados parciales se guardan antes de restaurar el preajuste original. |
| **Escaneo fallido: \<motivo\>** | El escaneo no pudo continuar; lo más habitual es que el nodo no volviera en un minuto tras un cambio de preajuste. Los resultados recogidos hasta ese momento se guardan, y el preajuste original se restaura automáticamente. |

![Cuenta atrás de escucha que muestra el tiempo restante en el preajuste actual](../../assets/screenshots/discovery_dwell_progress.png)

Si un escaneo se interrumpe —la app se cierra o el nodo desaparece—, la app restaura tu preajuste original y tu canal principal la próxima vez que se reconecte a ese nodo, y te avisa de que lo ha hecho. Reconecta el mismo nodo para que eso ocurra; hasta entonces, el nodo permanece en el preajuste y el canal donde lo dejó el escaneo.

### Leer los resultados

Cuando el escaneo termina, el descubrimiento presenta una tarjeta de resultados por preajuste para cada uno que haya probado, además de un resumen general.

![Tarjeta de resultados por preajuste con clasificación y métricas recogidas](../../assets/screenshots/discovery_preset_result.png)

Las métricas incluyen:

| Métrica | Qué te indica |
|--------|-------------------|
| Salud de RF | Calidad general del entorno de radio en ese preajuste. |
| Utilización del canal | Cuánto de ocupado estuvo el aire durante la escucha. |
| Tiempo en antena | Tiempo de transmisión observado. |
| Nodos directos frente a retransmitidos | Cuántos nodos de la malla se oyeron directamente frente a través de un relé. |
| Paquetes erróneos / duplicados | Recuento de paquetes corruptos y repetidos, que indica congestión o interferencias. |

Funciones adicionales disponibles desde los resultados:

- **Historial de escaneos**: sesiones guardadas a las que puedes volver; ver o eliminar escaneos anteriores.
- **Mapa de descubrimiento**: un mapa de los nodos encontrados durante el escaneo.
- **Exportar informe**: exporta un informe como PDF en Android, o como texto en otras plataformas.

En las versiones de **Google Play**, el descubrimiento puede generar un resumen de IA en el dispositivo (Gemini Nano) de tus resultados. Las versiones FOSS siempre usan el resumen algorítmico, porque esa variante no incluye la dependencia propietaria de ML Kit; así, todas las versiones ofrecen una interpretación legible del escaneo.

## Mesh Beacon

Mesh Beacon permite que los nodos inviten a otros a unirse a su malla. Un nodo que emite balizas difunde periódicamente una invitación, que puede anunciar opcionalmente un canal, una región y un preajuste de módem, y que los nodos cercanos pueden oír incluso antes de compartir una configuración.

Configúralo en **Ajustes → Configuración de módulos → Mesh Beacon**. La entrada aparece solo en nodos con firmware 2.8.0 o posterior. Una fila **Región** de solo lectura en la parte superior de la pantalla muestra la región que anuncia la baliza: esa región y el preajuste son siempre los que usa el propio nodo, así que una baliza no puede invitar a nadie a una configuración que tu nodo no esté usando.

- **Escuchar balizas**: recibir las invitaciones que difunden otros nodos.
- **Difundir una baliza**: anunciar periódicamente esta malla a los nodos cercanos, con un **Mensaje** opcional de hasta 60 bytes, un **Intervalo de difusión** elegido entre intervalos fijos de 1 a 72 horas, y un **Canal ofrecido** elegido entre los canales de tu propio nodo. El canal ofrecido es obligatorio y por defecto es tu canal principal. Con la administración remota, el selector ofrece solo el canal principal.
- **Destinos de difusión**: dónde transmite realmente la baliza. La lista siempre tiene al menos una fila: la primera es la transmisión propia de la baliza, no una adicional. Cada fila elige un **Canal** y un **Preajuste de transmisión**. **Añadir destino** agrega una fila, y **Quitar destino** elimina una; quitar la última fila la sustituye por una nueva por defecto en lugar de dejar la lista vacía.

Dos condiciones bloquean la configuración de la baliza:

- **El nodo no tiene región configurada.** La pantalla solo muestra *Configura la región de tu radio antes de preparar una baliza.* Configura antes la región en **Ajustes → LoRa**.
- **El nodo usa ajustes LoRa personalizados.** Una baliza anuncia un preajuste de módem para que otros se unan, así que un nodo con **Usar preajuste** desactivado no tiene un preajuste estándar que ofrecer. En ese estado, **Difundir una baliza** se puede desactivar pero no activar, y los ajustes de difusión son de solo lectura. Escuchar balizas no se ve afectado.

Las invitaciones recibidas aparecen como tarjetas **Invitaciones de malla** en la pantalla de Descubrimiento. Cada tarjeta muestra el mensaje del remitente junto con el canal ofrecido, la región, el preajuste y la calidad de señal, con estas acciones:

- **Unirse**: cambia al canal y preajuste ofrecidos (reconfigura el nodo y lo reinicia). Cuando la oferta coincide con tu ranura de frecuencia actual, una acción **Añadir canal** lo añade sin reiniciar.
- **Descubrir**: inicia un escaneo de descubrimiento con el preajuste ofrecido para que puedas explorar esa malla antes de unirte (solo aparece cuando la baliza ofrece un preajuste).
- **Descartar**: ignora la invitación.

Los canales anunciados por las balizas también aparecen en la configuración del escaneo como **Canales de balizas**: selecciona uno para incluirlo como objetivo del escaneo.

Una invitación a una malla en la que tu nodo ya está se suprime: sin tarjeta, sin notificación y sin entrada en **Canales de balizas**. Un canal cuenta como uno que ya tienes solo cuando tanto su nombre como su clave coinciden con un canal de tu nodo; el mismo nombre con una clave distinta es otra malla, así que esa invitación sí te llega.

## Exploración manual

Las siguientes herramientas están disponibles en cualquier momento desde las pantallas de lista de nodos y de detalle de nodo. Úsalas para investigar caminos concretos y construir una imagen de la topología, junto con un escaneo completo o en lugar de él.

### Traceroute

El traceroute revela la ruta exacta que sigue un mensaje desde tu nodo hasta cualquier otro nodo de la malla, por lo que es la primera herramienta que conviene usar al depurar problemas de conectividad.

#### Ejecutar un traceroute

1. Ve a **Nodos** y toca el nodo que quieres rastrear.
2. En la pantalla de detalle del nodo, busca **Traceroute** en la sección **Telemetría** y toca su botón de solicitud. Cuando llega un resultado, un segundo botón de la misma fila abre el registro de traceroute, donde se enumera cada salto con su calidad de señal.

#### Leer los resultados

Un resultado de traceroute tiene este aspecto:

```text
Ruta trazada hacia el destino:

■ Tu nodo (TU)
⇊ 8,5 dB
■ Nodo relé (RLAY)
⇊ -8,75 dB
■ Nodo destino (TGT1)
```

Cada línea `⇊` entre dos nodos es un salto de relé, y el SNR de esa línea es la calidad de ese segmento por sí solo. La app la colorea según el umbral de demodulación del preajuste en uso, no según un número fijo: verde por encima del umbral, amarillo a menos de 5,5 dB por debajo, naranja a menos de 7,5 dB, y rojo más allá. El umbral es −7,5 dB en Short Fast y mejora 2,5 dB por cada paso de factor de dispersión, así que es −17,5 dB en Long Fast; el mismo SNR se lee de forma distinta en distintos preajustes. Consulta [Medidor de señal](signal-meter). Una solicitud que también recibe respuesta añade un segundo bloque bajo **Ruta trazada de vuelta hacia nosotros:**.

| Qué observar | Qué significa |
|------------------|---------------|
| Todos los saltos con SNR bueno (verde) | Camino sano: los mensajes fluyen de forma fiable |
| Un salto con SNR bajo (naranja o rojo) | Enlace débil: ese segmento de relé es frágil |
| Muchos saltos (4 o más) | Camino largo: considera recolocar un nodo para acortarlo |
| Camino distinto al reintentar | La malla se adapta: hay varias rutas, señal de redundancia |

Ejecuta el traceroute varias veces a lo largo de unos minutos, esperando a que termine el tiempo de espera de 10 segundos entre solicitudes. Si el camino cambia, tu malla tiene rutas redundantes, señal de una red bien conectada. Un relé que no se registró a sí mismo en la ruta aparece como **Salto desconocido**.

#### Solucionar problemas con el traceroute

- **Sin respuesta**: el traceroute no recibió nada de vuelta. El nodo de destino puede estar desconectado, fuera de alcance o en un canal distinto. Comprueba que ambos nodos comparten al menos un canal con la misma clave de cifrado.
- **Limitado**: tu nodo rechazó la solicitud porque envía un traceroute cada 10 segundos. El anillo del botón de traceroute cuenta atrás hasta que se permita el siguiente.
- **El traceroute se agota**: el camino puede ser demasiado largo (supera el límite de saltos) o un nodo relé está congestionado. Prueba a aumentar el límite de saltos en **Ajustes → LoRa**.
- **No se puede mostrar el mapa del traceroute porque el nodo de inicio o el de destino no tienen información de posición**: el camino se trazó, pero uno de los extremos nunca ha compartido una posición.
- **Caminos asimétricos**: un traceroute de A→B puede seguir un camino distinto que el de B→A. Es normal: la propagación de radio no siempre es simétrica.

### Info de vecinos

El módulo Info de vecinos permite que cada nodo difunda una lista de los nodos que puede **oír directamente** (un solo salto). Cuando varios nodos comparten sus listas de vecinos, puedes componer un mapa de topología de toda la malla.

#### Activar Info de vecinos

1. Ve a **Ajustes → Configuración de módulos → Info de vecinos**.
2. Activa el módulo.
3. Ajusta el **Intervalo de actualización**. La app acepta lo que escribas; el firmware aplica su propio mínimo y restablece un valor inferior.
4. Activa **Transmitir por LoRa**. Sin esto, tu lista de vecinos solo se envía a MQTT y a esta app, nunca por el aire.

Una vez activado y transmitiendo por LoRa, tu nodo difunde periódicamente su lista de vecinos. Los demás nodos con Info de vecinos activada hacen lo mismo.

#### Ver los datos de vecinos

- Abre la pantalla de detalle de un nodo y busca **Info de vecinos** en la sección **Telemetría**. La fila aparece cuando la app ha recibido la lista de vecinos de ese nodo, o mientras el módulo Info de vecinos está activado en tu nodo conectado. Su botón de solicitud pide al nodo una lista nueva, y solo aparece mientras tu nodo conectado tiene el módulo activado, porque el firmware descarta la info de vecinos de un nodo que lo tiene desactivado. Su botón de registro abre el [registro de Info de vecinos](node-metrics#info-de-vecinos) del nodo.
- Cada entrada de vecino muestra el nodo que se oyó directamente y su calidad de señal.
- Combina los datos de vecinos de varios nodos para entender la topología completa de la malla.

> ℹ️ **Nota:** Info de vecinos aumenta el uso del tiempo en antena, porque cada nodo con el módulo activado difunde periódicamente su lista de vecinos. El firmware no acepta un intervalo menor de 14400 segundos (4 horas) por esta razón; en mallas muy ocupadas, deja el valor por defecto de 21600 segundos o auméntalo.

### La lista de nodos como herramienta de descubrimiento

El filtrado y la ordenación de la lista de nodos la convierten en una herramienta de descubrimiento por sí misma.

#### Encontrar nodos nuevos

- Ordena por **Última escucha** para ver arriba los nodos activos más recientemente.
- Activa **Incluir desconocidos** para ver los nodos que han aparecido en la malla pero aún no han enviado información de usuario; a menudo son nodos recién encendidos.

#### Evaluar la conectividad

- Ordena por **Saltos de distancia** para ver qué nodos son directamente alcanzables (0 saltos) frente a los retransmitidos.
- Ordena por **Distancia** para encontrar nodos cercanos y comprobar que son alcanzables.
- Usa **Excluir MQTT** para centrarte en los nodos alcanzables por LoRa (no a través de un puente de internet).

#### Auditoría de infraestructura

- Desactiva **Excluir infraestructura** para ver los nodos Router, Router Late y Client Base.
- Revisa su calidad de señal y sus horas de última escucha para comprobar que tu infraestructura está sana.

Consulta [Nodos](nodes) para ver todos los detalles de las opciones de filtrado y ordenación.

## Consejos para explorar la malla

- **Empieza con el traceroute**: te da información inmediata y útil sobre un camino concreto.
- **Activa Info de vecinos en los nodos clave**, sobre todo en los routers, para construir una imagen de la red troncal.
- **Revisa el mapa**: las posiciones de los nodos en el [Mapa](map-and-waypoints) junto con los datos de señal ayudan a entender por qué unos enlaces son fuertes y otros débiles.
- **Compara la señal a lo largo del tiempo**: usa la guía del [Medidor de señal](signal-meter) para interpretar correctamente los valores de SNR y RSSI.

## Temas relacionados

- [Nodos](nodes): la lista de nodos que llenan estos escaneos
- [Mapa y puntos de referencia](map-and-waypoints): ver los nodos descubiertos geográficamente
- [Medidor de señal](signal-meter): interpretar el SNR y el RSSI que informa un escaneo
- [Ajustes: módulos y administración](settings-module-admin): configurar los módulos Mesh Beacon e Info de vecinos
- [Mensajes y canales](messages-and-channels): únete a una malla que hayas encontrado y empieza a hablar
