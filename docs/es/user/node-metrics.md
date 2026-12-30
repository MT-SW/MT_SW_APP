---
title: Métricas del nodo
parent: Guía del usuario
nav_order: 5
last_updated: 2026-12-26
description: Paneles de telemetría para cada nodo de la malla: salud del dispositivo, sensores de entorno, calidad del aire, calidad de señal, energía, traceroute e historial de posición.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Métricas del nodo

La pantalla de detalle del nodo ofrece telemetría y métricas completas para cada nodo de tu malla.

## Ver las métricas

1. Ve a **Nodos**.
2. Toca el nodo que quieres revisar.
3. Desplázate hasta la sección **Telemetría** y busca la categoría que quieras: **Calidad de señal**, **Métricas del dispositivo**, **Métricas de entorno**, **Métricas de calidad del aire**, **Métricas de energía**, **Posición** y el resto.
4. Toca el botón de actualizar de una fila para pedir al nodo una lectura nueva. El botón de gráfico junto a él abre el historial de esa categoría, y aparece cuando el nodo ha informado de ese tipo de telemetría.

![Detalle del nodo: dispositivo local](../../assets/screenshots/nodes_detail_local.png)

La fila **Posición** se expande para mostrar los datos de ubicación de los nodos que comparten GPS:

![Contenido de posición en línea](../../assets/screenshots/nodes_position.png)

> ℹ️ **Nota:** Las métricas solo están disponibles cuando el nodo remoto las ha informado. Las métricas se actualizan con los intervalos configurados en los ajustes de telemetría de cada nodo.

## Métricas del dispositivo

Información básica de funcionamiento que informa cada nodo:

| Métrica | Descripción |
|--------|-------------|
| Nivel de batería | Porcentaje actual de batería |
| Voltaje | Lectura de voltaje de la batería |
| ChUtil | Porcentaje del tiempo de antena local en uso |
| AirUtil | Porcentaje de la última hora que este nodo ha dedicado a transmitir |
| Tiempo activo | Tiempo desde el último reinicio |

Las métricas del dispositivo no tienen tarjetas en la pantalla de detalle del nodo. Usa el botón de gráfico de su fila para abrir la pantalla de métricas del dispositivo, donde el nivel de batería, el voltaje, ChUtil y AirUtil se representan a lo largo del tiempo y cada lectura, incluido el tiempo activo, aparece listada con su marca de tiempo debajo. Elige un intervalo de tiempo arriba y usa el icono de guardar en la barra superior para exportar el historial visible como CSV.

Los gráficos, las listas y las exportaciones de telemetría cubren las 10.000 lecturas más recientes que guarda el registro de paquetes para un nodo. Más allá de eso, **Todo** lo indica debajo de los intervalos de tiempo.

> 💡 **Consejo:** Donde una categoría muestra tarjetas (Entorno, Calidad del aire y Energía), mantén pulsada una tarjeta para copiar su valor al portapapeles. En una pantalla de gráfico, pellizca para ampliar el eje de tiempo. Una interrupción en una línea significa que el nodo estuvo en silencio más tiempo de lo habitual, y un punto es una lectura con una interrupción a ambos lados.

## Métricas de entorno

Datos de sensores ambientales (requiere hardware compatible):

| Métrica | Ejemplos de sensores |
|--------|-----------------|
| Temperatura | BME280, BME680, SHT31 |
| Humedad | BME280, BME680, SHT31 |
| Presión atmosférica | BME280, BMP280 |
| Resistencia de gas | BME680 |
| ICA (calidad del aire interior) | BME680 |

Las métricas de entorno se representan en el tiempo, un gráfico por unidad, apilados: la temperatura, la humedad, la presión y cada otra lectura que informa el nodo tienen su propio gráfico con la unidad en el eje Y. La humedad y la humedad del suelo van de 0 a 100 %. Una unidad sin datos no tiene gráfico. La resistencia del gas está en kΩ y empieza desactivada mientras el nodo informa del IAQ, que se deriva de ella. Toca su chip para mostrarla.

El índice **ICA (Índice de calidad del aire interior)** del BME680 es un único valor de 0 a 500 o más, derivado de la resistencia de gas, y se muestra sobre una escala de siete bandas. Cada banda tiene un color y una etiqueta:

| ICA | Etiqueta |
|-----|-------|
| 0–50 | Excelente |
| 51–100 | Buena |
| 101–150 | Ligeramente contaminada |
| 151–200 | Moderadamente contaminada |
| 201–250 | Muy contaminada |
| 251–350 | Gravemente contaminada |
| 351 o más | Extremadamente contaminada |

El gráfico de IAQ sombrea estas bandas detrás de la línea.

En la pantalla de detalle de un nodo, el recuadro **ICA** encabeza las lecturas de entorno. Muestra el valor con su etiqueta de banda, como **120 (Ligeramente contaminada)**, en el color de la banda, con una barra de degradado que marca dónde cae el valor en la escala. Tócalo para abrir la leyenda.

![Leyenda del ICA con las siete bandas y sus colores](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Consejo:** Las métricas de entorno requieren un sensor conectado al nodo remoto. No todos los nodos informan de datos ambientales. Consulta [Telemetría y sensores](telemetry-and-sensors) para ver la lista completa de sensores compatibles.

## Métricas de calidad del aire

La calidad del aire es una vista de métricas dedicada para nodos equipados con un sensor de partículas, de índice de gases o de CO₂. Es **independiente de la lectura ICA del BME680** que aparece en Métricas de entorno: el ICA es un único índice derivado de la resistencia de gas, mientras que la vista de calidad del aire representa las mediciones de partículas, COV, NOx y CO₂.

Los índices van primero, luego el CO₂, y después las lecturas brutas de partículas: AQI, índice COV, índice NOx, CO₂, PM2.5, PM1.0, PM10.

| Métrica | Unidad | Descripción |
|--------|------|-------------|
| AQI | índice EPA | AQI **NowCast** de la EPA calculado a partir del historial reciente de PM2.5 del nodo, con una etiqueta de gravedad codificada por color y una barra de degradado. Las lecturas se promedian por hora de reloj, como hace la EPA, y el AQI se muestra mientras 2 de las últimas 3 horas de reloj tengan una lectura. |
| Índice COV | 1–500 | Índice de COV de Sensirion (SGP40, SGP41, SEN5x): **Normal** hasta 100, **Moderado** hasta 250, **Alto** hasta 400, **Muy alto** por encima, con una barra de degradado |
| Índice NOx | 1–500 | Índice de NOx de Sensirion (SGP41, SEN5x): **Normal** hasta 20, **Moderado** hasta 150, **Alto** hasta 300, **Muy alto** por encima, con una barra de degradado |
| CO₂ | ppm | Concentración de dióxido de carbono |
| PM2.5 | µg/m³ | Partículas de hasta 2,5 micras |
| PM1.0 | µg/m³ | Partículas de hasta 1,0 micra |
| PM10 | µg/m³ | Partículas de hasta 10 micras |
| Temperatura del CO₂ | °C / °F | Temperatura que informa el propio sensor de CO₂ (por ejemplo, SCD4x) |
| Humedad del CO₂ | % | Humedad relativa que informa el sensor de CO₂ |

Las lecturas de CO₂ tienen código de color según la gravedad, para que puedas leer la calidad del aire de un vistazo. El modo oscuro usa tonos más claros de los mismos colores:

| Banda | Rango de CO₂ (ppm) | Color |
|------|-----------------|-------|
| Buena | < 1000 | Verde |
| Cargada | < 2000 | Ámbar |
| Mala | < 5000 | Naranja |
| Insegura | < 30000 | Rojo |
| Evacuar | ≥ 30000 | Rojo oscuro |

![Lecturas de calidad del aire con gravedad de CO₂ codificada por color](../../assets/screenshots/node-metrics_air_quality.png)

La fila **Métricas de calidad del aire** aparece siempre en la pantalla de detalle del nodo; su botón de gráfico aparece cuando el nodo ha informado de telemetría de calidad del aire. Desde la vista de calidad del aire puedes:

- Elegir un **intervalo de tiempo** para los gráficos. Las lecturas de partículas comparten un eje con escala tal que los valores cero siguen siendo visibles, y el CO₂ tiene su propio eje a la derecha para que no aplane las demás.
- Filtra con **chips de métricas**: solo se muestran las métricas que tienen datos. Mientras el registro tenga un AQI, el gráfico empieza con los índices y el CO₂, y las lecturas de partículas quedan fuera del gráfico y de las entradas del registro que tienen AQI. Con AQI, VOC, NOx o CO₂ como único elemento del gráfico, sus bandas de gravedad sombrean el fondo. Un chip que activas o desactivas se mantiene así la próxima vez que abras la vista; los chips de leyenda del gráfico de Entorno funcionan igual.
- Tocar el recuadro **AQI**, **Índice COV** o **Índice NOx** de la pantalla de detalle del nodo para abrir su leyenda.
- **Actualizar / solicitar** la telemetría de calidad del aire más reciente.
- **Exportar a CSV** para analizarla en una hoja de cálculo.

Consulta [Telemetría y sensores](telemetry-and-sensors) para ver el hardware de calidad del aire compatible.

## Calidad de señal

Información de calidad de la señal de radio:

| Métrica | Descripción |
|--------|-------------|
| SNR | Relación señal-ruido (cuanto más alta, mejor) |
| RSSI | Indicador de intensidad de señal recibida (cuanto más cerca de 0, mejor) |
| Nivel de ruido | Ruido de radiofrecuencia de fondo local en dBm (cuanto más negativo, más silencioso) |

### Referencia de calidad de señal

La calidad de la señal se valora según el **SNR en relación con el umbral de demodulación del preajuste de módem LoRa activo**, no con umbrales fijos: un mismo SNR significa cosas distintas en cada preajuste (por ejemplo, −16 dB se califica como Buena en Long Fast y como Ninguna en Short Fast). Cuando el RSSI y una lectura del nivel de ruido están disponibles, la app también valora su diferencia frente al límite del preajuste y usa la calificación peor. Si no, el RSSI solo se muestra. En la tabla, *límite* es el límite de SNR del preajuste.

| Calidad | Criterio |
|---------|----------|
| Buena | SNR por encima del límite del preajuste |
| Aceptable | menos de 5,5 dB por debajo del límite |
| Mala | de 5,5 dB a 7,5 dB por debajo del límite |
| Ninguna | más de 7,5 dB por debajo del límite |

Consulta [Entender el medidor de señal](signal-meter) para la explicación completa.

Las estadísticas locales del nodo conectado también se muestran en Calidad de señal cuando están disponibles. Estos registros incluyen el nivel de ruido de fondo, contadores de tráfico, contadores de relé, número de nodos en línea y tiempo de actividad. El gráfico del nivel de ruido usa una línea de referencia discontinua en −85 dBm que ayuda a identificar un entorno de radiofrecuencia saturado. Cuando se grafica el SNR, las líneas con etiqueta marcan dónde empiezan las calificaciones Buena, Regular y Mala para tu preajuste de LoRa.

- **Solicitar**: pide al nodo conectado un informe nuevo de telemetría de Estadísticas locales
- **Borrar**: elimina los registros de Estadísticas locales de ese nodo
- **Guardar**: exporta el historial visible de Estadísticas locales como CSV

## Métricas de energía

Telemetría de gestión de energía (requiere sensor INA o hardware compatible):

| Métrica | Descripción |
|--------|-------------|
| Voltaje | Lectura de voltaje por canal |
| Corriente | Consumo por canal, en miliamperios |

La pantalla de detalle del nodo muestra una tarjeta por cada canal que haya informado de datos, hasta ocho, con el nombre que le hayas dado al canal o **Canal** *N*. Un canal que informó solo de voltaje o solo de corriente muestra solo esa lectura. El botón de gráfico de la fila **Métricas de energía** abre la pantalla de gráficos. Muestra un chip por cada canal que haya informado de datos, hasta ocho, y representa el que selecciones. Usa el campo de etiqueta debajo de los chips para dar a un canal un nombre propio, como Solar o Batería. La app no calcula una potencia en vatios a partir de voltaje y corriente.

## Traceroute

El traceroute muestra la ruta que sigue un mensaje por la malla:

1. Desde la sección **Telemetría** de la pantalla de detalle del nodo, toca el botón de actualizar de la fila **Traceroute**. No puedes hacer traceroute de tu propio nodo. La app envía como máximo un traceroute cada 10 segundos, a cualquier nodo, y **Trazar ruta** del menú de mantener pulsado de la lista de nodos comparte ese mismo tiempo de espera.
2. La app envía una solicitud de traceroute al nodo de destino. La solicitud aparece como **Esperando respuesta** en el historial hasta que se resuelve.
3. Los resultados muestran cada salto con su SNR.

El anillo del botón de traceroute muestra los segundos que faltan para que se permita la siguiente solicitud, y **Trazar ruta** en la lista de nodos muestra **Trazar ruta en** *N* **s** durante la misma espera.

### Leer los resultados del traceroute

Un traceroute es un viaje de ida y vuelta, así que cada resultado guardado incluye un número de saltos en cada dirección, **Saltos de ida** y **Saltos de vuelta**, además del tiempo de **Ida y vuelta** en segundos. Un resultado marcado como **Directo** llegó al destino sin ningún relé intermedio. Toca un resultado para leer la ruta trazada hacia el destino y la ruta trazada de vuelta hacia ti, con el SNR de cada salto. Esa vista ofrece **Ver en el mapa**, que dibuja la misma ruta con el recorrido hacia el destino en línea continua y el de vuelta hacia ti en discontinua, siempre que los nodos de inicio y de destino hayan compartido una posición.

Un relé que no se registró a sí mismo en la ruta aparece como **Salto desconocido**, y un relé del que tu nodo no tiene registro aparece como su ID de nodo, como `!a1b2c3d4`. Un salto cuyo nodo se oyó por última vez a través de MQTT aparece marcado como `(MQTT)`.

El historial también guarda los traceroutes que esta app no solicitó:

- **Observado** marca una respuesta de este nodo a una solicitud hecha en otro lugar, como una iniciada desde la pantalla de tu propio nodo. Tiene recuentos de saltos pero no tiempo de ida y vuelta, y sus puntos en el gráfico son anillos huecos.
- **Trazado por** *nodo* marca un traceroute que ese nodo hizo hacia el tuyo. Muestra la ruta de entrada con el SNR de cada salto, pero no la ruta de vuelta, ni tiempo de ida y vuelta, ni mapa, y no aparece en el gráfico.

Un resultado marcado como **Sin respuesta** significa que el destino no contestó en dos minutos, o que la malla informó de que la solicitud no se pudo entregar. El destino puede estar fuera de alcance, dormido o configurado para no responder. Espera a que termine el tiempo de espera de 10 segundos e inténtalo de nuevo; si sigue fallando, envía primero un mensaje directo para confirmar que el nodo es alcanzable.

Un resultado marcado como **Limitado** significa que tu nodo rechazó la solicitud porque envía un traceroute cada 10 segundos. Espera a que termine el tiempo de espera e inténtalo de nuevo.

## Registro de posición

El botón de gráfico de la fila **Posición** abre el historial de posiciones del nodo: su recorrido en un mapa y una lista de cada informe de posición con latitud, longitud, satélites visibles, altitud, velocidad, rumbo y marca de tiempo. Desde la barra superior puedes:

- **Exportar GPX** para guardar el recorrido como archivo GPX. Los informes sin señal GPS se omiten.
- Guardar la lista como CSV.
- **Borrar** el recorrido registrado, tras confirmarlo. No se puede deshacer.
- Pedir a un nodo remoto una posición nueva.

## Info de vecinos

Muestra qué nodos puede oír directamente un nodo dado, lo que resulta útil para entender la topología de la malla. La fila **Info de vecinos** aparece cuando la lista de vecinos de ese nodo ha llegado a la app, o mientras el módulo está activado en tu nodo conectado. Su registro representa en un gráfico el número de vecinos y el SNR medio de cada informe, y enumera cada informe y cada solicitud que no obtuvo respuesta. Consulta [Descubrimiento de la malla local](discovery#info-de-vecinos) para activar el módulo.

## Métricas del host

Los nodos que ejecutan MT_SW en un host Linux, como una Raspberry Pi, informan del estado del propio host: memoria libre, espacio libre en disco, medias de carga de uno, cinco y quince minutos, y cuánto tiempo lleva encendido el host. La barra de carga está llena con una carga de 1,00. La fila **Métricas del host** siempre aparece en la lista; su botón de gráfico aparece cuando un nodo las ha informado.

## Métricas PAX

Un nodo que ejecuta el módulo contador PAX informa de cuántos dispositivos Wi-Fi y Bluetooth ha visto cerca, como estimación del tamaño de una multitud, y representa los dos recuentos junto con su total. La fila **Métricas PAX** aparece siempre; su botón de gráfico aparece cuando un nodo las ha informado. Los recuentos son de dispositivos, no de personas.

## Temas relacionados

- [Nodos](nodes): lista de nodos, filtrado y ordenación
- [Telemetría y sensores](telemetry-and-sensors): sensores compatibles y configuración
- [Entender el medidor de señal](signal-meter): cómo se calcula la calidad de la señal a partir del SNR y el RSSI
- [Descubrimiento de la malla local](discovery): detalles del traceroute e info de vecinos
- [Unidades y configuración regional](units-and-locale): formatos de visualización de temperatura, distancia y velocidad
