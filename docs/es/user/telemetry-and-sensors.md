---
title: Telemetría y sensores
parent: Guía del usuario
nav_order: 9
last_updated: 2026-11-15
description: Datos de sensores en la malla — sensores ambientales, de calidad del aire y de energía compatibles, además de guías de configuración y visualización.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetría y sensores

Los nodos de malla pueden recoger y compartir datos de sensores por la red de malla. La telemetría permite que los nodos equipados con sensores difundan información ambiental, de energía y del estado del dispositivo, visible en la pantalla de detalles del nodo y registrada a lo largo del tiempo.

## Telemetría del dispositivo

Todos los nodos de malla informan de la telemetría básica del dispositivo:

| Métrica | Descripción | Rango típico |
|--------|-------------|---------------|
| Nivel de batería | Porcentaje de carga | 0–100 % |
| Voltaje | Voltaje de la batería | 3,0–4,2 V (LiPo) |
| ChUtil | % del tiempo de emisión local en uso | 0–100 % |
| AirUtil | % de la última hora en que este nodo estuvo transmitiendo | 0–100 % |
| Tiempo de actividad | Segundos desde el último arranque | Variable |

## Sensores ambientales

Sensores ambientales compatibles:

### Temperatura y humedad

| Sensor | Temperatura | Humedad | Presión | Notas |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Recomendado, todo en uno |
| BME680 | ✓ | ✓ | ✓ | Añade resistencia de gas / IAQ |
| SHT31 | ✓ | ✓ | — | Alta precisión |
| MCP9808 | ✓ | — | — | Temperatura de precisión |
| LPS22 | — | — | ✓ | Solo presión |

### Calidad del aire

| Sensor | Métrica | Notas |
|--------|--------|-------|
| BME680 | Resistencia de gas / IAQ | Compuestos orgánicos volátiles |
| PMSA003I | PM1.0, PM2.5, PM10 | Consulta [Métricas de calidad del aire](#métricas-de-calidad-del-aire) |
| SEN55 | PM, COV, NOx, temperatura, humedad | Multisensor. Sus índices de COV y NOx se muestran como tarjetas y series de gráfico |
| SEN6x | PM, CO₂, temperatura, humedad | Su registro de estado se exporta siempre; cuando informa de un fallo (ventilador, RH&T, gas, CO₂, HCHO o PM), los nombres de los fallos aparecen como una tarjeta de Estado del sensor y en cada entrada del registro de calidad del aire |

### Suelo

| Métrica | Unidad | Notas |
|--------|--------|-------|
| Temperatura del suelo | °C / °F | Informada junto con la humedad del suelo por las sondas de suelo |
| Humedad del suelo | % | Contenido volumétrico de agua |

Ambas aparecen como tarjetas de información en la pantalla de detalles del nodo, junto a las demás lecturas ambientales.

La química de las sondas de suelo y de los sondeos de calidad del agua (pH, conductividad, salinidad, NPK, oxígeno disuelto, ORP, turbidez, nitrato, amonio, demanda de oxígeno, irradiancia solar) aparece como una fila **Suelo y agua** de tarjetas de información en la pantalla de detalles del nodo, en cuanto un nodo informa de alguna de ellas, y se incluye en la exportación de la base de datos de nodos. No tiene pantalla de gráfico ni de registro, y la fila no tiene botón de solicitud.

### Luz y UV

| Sensor | Métrica |
|--------|--------|
| OPT3001 | Luz ambiental (lux) |
| VEML7700 | Luz ambiental (lux) |
| LTR390 | Índice UV |

### Clima y otras lecturas

| Métrica | Unidad | Dónde aparece |
|--------|--------|------------------|
| Velocidad del viento | km/h o mph | Tarjeta y gráfico. Los sensores informan en metros por segundo; la aplicación convierte para ajustarse a tu unidad, y el gráfico usa la misma unidad que la tarjeta |
| Dirección del viento, racha y calma | grados, km/h o mph | Listada con cada lectura en la pantalla de Métricas ambientales; no se grafica |
| Lluvia, última hora y últimas 24 horas | mm o in | Listada con cada lectura en la pantalla de Métricas ambientales; no se grafica |
| Rayos, impactos en la última hora y distancia de tormenta | recuento, km o mi | Tarjeta y listada con cada lectura en la pantalla de Métricas ambientales; no se grafica. Procede de un detector AS3935. La distancia de tormenta siempre va en km o mi, porque el detector resuelve kilómetros enteros |
| Radiación | µR/h | Tarjeta y gráfico |
| Peso | kg o lb | Solo tarjeta: células de carga, como una báscula de colmena |
| Distancia | mm o in | Solo tarjeta: nivel de agua, desde un sensor de distancia |
| Punto de rocío | °C o °F | Solo tarjeta: calculado a partir de la temperatura y la humedad |
| Temperatura 1-Wire | °C o °F | Tarjeta y gráfico, hasta ocho sondas tipo DS18B20 |
| Voltaje ADC | V | Tarjeta y gráfico, hasta ocho canales analógicos sin procesar |

## Métricas de energía

Los nodos con sensores de energía de la serie INA pueden informar de:

| Métrica | Descripción |
|--------|-------------|
| Voltaje | Lectura de voltaje por canal |
| Corriente | Consumo de corriente por canal, en mA |

La pantalla de detalles del nodo muestra tarjetas de solo lectura para cada canal que informó datos, hasta ocho. Usa el botón del gráfico de la fila **Métricas de energía** para abrir la pantalla de gráfico, que muestra una etiqueta para cada canal que informó datos —hasta ocho— y grafica el que selecciones. Cambia el nombre de un canal allí, en el campo de etiqueta debajo de las etiquetas, por algo como Solar o Batería. No hay una lectura de vatios aparte: la aplicación grafica el voltaje y la corriente, y no calcula la potencia a partir de ellos.

Es útil para vigilar la carga solar o el estado de la batería en nodos remotos.

## Configurar la telemetría

1. Ve a **Ajustes → Configuración de módulos → Telemetría**.
2. Cada grupo de métricas tiene su propio interruptor de activación y su propio intervalo:
   - **Métricas del dispositivo** — batería, voltaje, tiempo de actividad, ChUtil y AirUtil. Su interruptor, **Difundir métricas del dispositivo**, aparece solo en firmware 2.7.13 y posteriores. Desactivado, el nodo deja de difundir estas métricas por la malla, pero sigue enviándolas a la aplicación conectada; en firmware anterior puedes cambiar el intervalo pero no detener la difusión
   - **Métricas ambientales** — temperatura, humedad, presión y demás lecturas de los sensores
   - **Métricas de calidad del aire** — lecturas de partículas y CO₂
   - **Métricas de energía** — lecturas de voltaje y corriente por canal

   Lo ambiental tiene un interruptor adicional, **Mostrar en la pantalla del dispositivo**, para mostrar sus lecturas
   en la propia pantalla del nodo, y **Mostrar en Fahrenheit** para mostrar allí sus temperaturas en Fahrenheit.
   Lo de energía tiene **Pantalla de energía** para el mismo fin.

### Elegir un intervalo

Estos son valores nominales, no horarios fijos. En una malla congestionada, el firmware retrasa automáticamente los intervalos
según cuántos nodos estén en línea, así que no tienes que ajustarlos a mano según el tamaño de la malla. Alárgalos de forma deliberada
solo para ahorrar batería.


## Métricas de calidad del aire

Los nodos con sensores de partículas o de CO₂ informan de datos de calidad del aire:

| Métrica | Unidad | Descripción |
|--------|--------|-------------|
| PM1.0 | µg/m³ | Partículas ultrafinas |
| PM2.5 | µg/m³ | Partículas finas |
| PM10 | µg/m³ | Partículas gruesas |
| Índice VOC | 1–500 | Compuestos orgánicos volátiles, de un Sensirion SGP40, SGP41 o SEN5x |
| Índice NOx | 1–500 | Óxidos de nitrógeno, de un Sensirion SGP41 o SEN5x |
| CO₂ | ppm | Concentración de dióxido de carbono |

Los sensores de CO₂ como el SCD4x también informan de su propia temperatura y humedad, que aparecen junto a las lecturas anteriores. A partir del historial de PM2.5, la aplicación deriva además un valor de **AQI EPA NowCast**.

La lectura de CO₂ se codifica por colores según la gravedad (Bueno → Cargado → Malo → Peligroso → Evacuar). Consulta [Métricas del nodo — Calidad del aire](node-metrics#métricas-de-calidad-del-aire) para ver los rangos exactos en ppm, los colores y el detalle del AQI.

Los datos de calidad del aire se pueden ver como tarjetas de información en la pantalla de detalles del nodo, representar en un gráfico a lo largo del tiempo y exportar a CSV.

## Ver la telemetría

1. Ve a **Nodos** y selecciona un nodo.
2. La sección **Telemetría** muestra una fila para cada tipo de métrica —Dispositivo, Ambiente, Calidad del aire, Energía, Host, PAX y las demás—, lo haya informado o no este nodo. Una fila se rellena con lecturas, y aparece un botón de gráfico, en cuanto ese nodo ha enviado ese tipo de telemetría. Una fila vacía significa que no ha llegado nada, no que falte el sensor. **Suelo y agua** es la excepción: su fila aparece solo después de que el nodo informe de lecturas de suelo o agua.
3. Usa el botón de gráfico de una fila para abrir el historial de esa métrica, donde puedes elegir un periodo de tiempo. Las pantallas de Dispositivo, Ambiente, Calidad del aire, Energía, Calidad de señal y Posición también exportan sus lecturas a CSV.

![Pantalla de detalles del nodo con el menú de acciones del gráfico de telemetría abierto](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Solución de problemas

- **¿No se muestran datos ambientales?** El nodo remoto necesita un sensor físico conectado (por ejemplo, un BME280 por I2C). La telemetría del dispositivo (batería, tiempo de actividad) siempre está disponible, pero las métricas ambientales requieren hardware.
- **¿Lecturas desactualizadas?** Revisa el intervalo de informe: los intervalos muy largos (7200 s o más) significan que los datos se actualizan con poca frecuencia. Comprueba también que el nodo remoto sigue en línea.
- **¿Conflicto de sensores en el bus I2C?** Algunos sensores comparten direcciones I2C. Si tienes varios sensores en el mismo bus, busca colisiones de direcciones en la salida de depuración serie del nodo.

## Temas relacionados

- [Métricas del nodo](node-metrics): ver los datos de telemetría en la pantalla de detalles del nodo
- [Ajustes — Módulos y administración](settings-module-admin): configuración del módulo de telemetría
- [Unidades y configuración regional](units-and-locale): unidades de visualización de temperatura y presión
