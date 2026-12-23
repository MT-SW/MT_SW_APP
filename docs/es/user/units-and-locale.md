---
title: Unidades, medidas y configuración regional
parent: Guía del usuario
nav_order: 16
last_updated: 2026-10-21
description: Cómo la aplicación muestra la temperatura, la distancia, la velocidad y otras medidas según la configuración regional de tu dispositivo.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Unidades, medidas y configuración regional

La aplicación MT_SW muestra automáticamente las temperaturas, distancias, velocidades y horas en las unidades que tenga configuradas tu dispositivo. Si los ajustes de tu dispositivo no pueden expresar las unidades que quieres, un ajuste de **Unidades** dentro de la aplicación las sustituye.

## Cómo funciona

Los nodos de malla siempre transmiten los datos en **unidades métricas** (metros, °C, m/s, hPa, etc.). Cuando la aplicación recibe estos datos, los convierte y los muestra en el sistema de unidades que indique la configuración regional de tu dispositivo.

En Android, tus preferencias de medida las determinan los ajustes del sistema de **Idioma y región**. En el escritorio (JVM), la aplicación usa el `Locale` predeterminado de la JVM.

Las unidades siguen la **región** de tu dispositivo, no el idioma de la pantalla. Los idiomas genéricos, como **Inglés** en el ajuste de idioma de la propia aplicación o en el idioma por aplicación de Android, mantienen la región que tenga tu dispositivo. Una opción que nombra una región propia, como **Inglés (Canadá)**, la sustituye y trae consigo las unidades de esa región. En Android 16 o posterior, la preferencia del sistema **Sistema de medida** sustituye a la región para la distancia, la velocidad y las demás medidas, pero no para la temperatura, que sigue la región.

> 💡 **Consejo:** Por defecto no hay nada que configurar: cambia las preferencias de medida de tu sistema y todas las pantallas de MT_SW se actualizan automáticamente. Si tu dispositivo no ofrece ninguna opción de región o de medida que funcione (algunas versiones de fabricante no la tienen), configura **Ajustes → Unidades** en la aplicación.

## La pantalla del propio nodo es independiente

**Ajustes → Configuración del dispositivo → Pantalla → Unidades de pantalla** configura la pantalla del nodo, no la aplicación. El ajuste **Reloj de 12 horas** también hace lo mismo, y ambos se aplican solo a la pantalla del nodo. La temperatura en esa pantalla tiene su propio ajuste, **Mostrar en Fahrenheit**, en el módulo de Telemetría del nodo. Consulta la [referencia del módulo de Telemetría](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) en meshtastic.org.

Si la lista de nodos muestra millas mientras la pantalla del nodo muestra kilómetros, este es el motivo: los dos se configuran en lugares distintos. Cambiar el ajuste del nodo nunca altera lo que muestra la aplicación. Consulta la guía de [Configuración de pantalla](https://meshtastic.org/docs/configuration/radio/display) en meshtastic.org para las opciones del lado del dispositivo.

## Temperatura

Los valores de temperatura de los sensores ambientales se transmiten en **°C** y se muestran según la preferencia de unidad de temperatura de tu dispositivo.

![Métricas ambientales con temperatura](../../assets/screenshots/nodes_environment_metrics.png)

| Tu ajuste | Lo que ves |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Esto afecta a todas las visualizaciones de temperatura de la aplicación: telemetría ambiental del nodo, temperatura del suelo, punto de rocío y ejes de los gráficos de telemetría.

La temperatura sigue la **preferencia de temperatura** de tu configuración regional, de forma independiente del sistema de distancias. Las configuraciones regionales que mezclan sistemas funcionan bien: un teléfono del Reino Unido muestra millas para la distancia pero **°C** para la temperatura. En Android 14 o posterior, la preferencia regional de **Temperatura** (Ajustes → Sistema → Idiomas → Preferencias regionales) sustituye el valor predeterminado de la configuración regional.

## Distancia y altitud

Las distancias entre nodos y las altitudes GPS se transmiten en **metros** y se escalan y convierten automáticamente.

![Visualización de información de distancia](../../assets/screenshots/nodes_distance_info.png)

| Tu ajuste | Distancia corta | Distancia larga | Altitud |
|---|---|---|---|
| Métrico | 350 m | 2,5 km | 1.200 m |
| Imperial (EE. UU.) | 1.148 ft | 1,6 mi | 3.937 ft |

La aplicación usa una escala natural: las distancias cortas se quedan en metros o pies, y las largas cambian a kilómetros o millas automáticamente.

### Dónde aparecen

- **Lista de nodos** — distancia y rumbo a cada nodo
- **Detalle del nodo** — altitud, distancia desde tu posición
- **Mapa** — distancias a los puntos de ruta, distancias de los saltos de traceroute
- **Brújula** — distancia al nodo seleccionado

## Velocidad

La velocidad GPS sobre el suelo se muestra en la unidad de velocidad preferida de tu configuración regional.

| Tu ajuste | Lo que ves |
|---|---|
| Métrico | 12 km/h |
| Imperial (EE. UU.) | 7 mph |

## Viento

La velocidad del viento, la racha y la calma se transmiten por el sensor en **m/s** y se convierten para mostrarlas: la aplicación muestra la unidad que usan los pronósticos del tiempo en tu región, no la unidad original del sensor.

| Tu ajuste | Lo que ves |
|---|---|
| Métrico | 18,0 km/h |
| Imperial (EE. UU.) | 11,2 mph |

Las tres se muestran en la misma unidad dondequiera que aparezcan: la sección de entorno del detalle del nodo, el registro de telemetría ambiental y los gráficos.

## Peso

Las lecturas de una báscula conectada se transmiten en **kg** y se convierten para mostrarlas.

| Tu ajuste | Lo que ves |
|---|---|
| Métrico | 1,50 kg |
| Imperial (EE. UU.) | 3,31 lb |

## Lluvia

Las mediciones de lluvia (totales de 1 hora y de 24 horas) se transmiten en **mm** y se convierten para mostrarlas.

| Tu ajuste | Lo que ves |
|---|---|
| Métrico | 12,0 mm |
| Imperial (EE. UU.) | 0,47 in |

## Unidades que nunca cambian

Algunas unidades son estándares internacionales y se muestran igual sea cual sea tu configuración regional:

| Medida | Unidad | Motivo |
|---|---|---|
| Presión atmosférica | hPa | Estándar meteorológico internacional |
| Rumbo / rumbo de navegación | ° (grados) | Convención universal de navegación |
| Radiación | µR/h | Unidad de dosimetría estándar |
| Coordenadas GPS | grados decimales | Estándar geográfico universal |
| Humedad, batería, humedad del suelo | % | Universal |
| Tamaños de datos y velocidades de transferencia | B, kB, MB, GB (decimal: 1 MB son 1.000.000 bytes) | Coincide con las cifras de almacenamiento que muestra Android; el número en sí sigue el formato numérico de tu configuración regional |

## Fecha y hora

Todas las marcas de tiempo de la aplicación —último contacto, horas de los mensajes, registros de telemetría, ejes de los gráficos— siguen las preferencias de fecha y hora de tu dispositivo.

| Ajuste | Qué controla | Ejemplo |
|---|---|---|
| **Formato de 24 horas** | Formato del reloj | 14:30 frente a 2:30 p. m. |
| **Formato de fecha** | Orden de la fecha | 09/05/2026 frente a 05/09/2026 |

La aplicación también usa la **hora relativa** cuando tiene sentido, por ejemplo «hace 5 min» o «hace 2 horas» en la lista de nodos, que se traduce automáticamente al idioma de tu dispositivo.

## Cambiar tu sistema de medida

Por defecto, la aplicación sigue a tu dispositivo, y tu sistema de medida (métrico o imperial) va ligado a tu ajuste de región:

1. Abre **Ajustes de Android → Sistema → Idioma y región**
2. Cambia tu **Región**
3. Vuelve a MT_SW: los valores se actualizan al momento

En Android 16 o posterior, la preferencia del sistema **Sistema de medida** sustituye a la región para la distancia, la velocidad y las demás medidas, pero no para la temperatura. La temperatura se resuelve por separado, y en Android 14 o posterior la cambias por su cuenta en **Preferencias regionales → Temperatura**.

No todas las regiones de inglés son totalmente métricas. **Inglés (Reino Unido)** usa millas y pies para la distancia, así que la lista de nodos muestra millas y la altitud en pies. Para distancias métricas, configura el ajuste **Unidades** de la aplicación en Métrico (consulta [Sustituir las unidades en la aplicación](#sustituir-las-unidades-en-la-aplicación)), o elige una región totalmente métrica, como Inglés (Canadá), Inglés (Irlanda) o Inglés (Nueva Zelanda).

Algunos teléfonos no ofrecen el menú de **Preferencias regionales** y solo muestran Inglés (Estados Unidos). En esos dispositivos, usa el ajuste **Unidades** de la aplicación (consulta [Sustituir las unidades en la aplicación](#sustituir-las-unidades-en-la-aplicación)).

### Sustituir las unidades en la aplicación

No todos los dispositivos pueden expresar todas las preferencias: algunas versiones de fabricante no traen ninguna preferencia regional, otras ofrecen
una sola variante de inglés, y las regiones del Reino Unido usan unidades imperiales para la distancia aunque prefieras leer la altitud
en metros. Para esos casos, la aplicación tiene su propio interruptor:

1. En MT_SW, abre **Ajustes → Unidades**
2. Elige **Predeterminado del sistema**, **Métrico** o **Imperial**
3. Todas las pantallas se actualizan al momento, sin reiniciar

**Predeterminado del sistema** sigue la configuración de región y de medida de tu teléfono u ordenador. Forzar **Métrico** o **Imperial** se aplica a todo,
incluida la temperatura (métrico → °C, imperial → °F), incluso cuando las preferencias regionales del sistema digan
otra cosa. El ajuste existe tanto en Android como en el escritorio.

## Temas relacionados

- [Métricas del nodo](node-metrics): dónde se muestran la temperatura, la distancia y los valores de los sensores
- [Telemetría y sensores](telemetry-and-sensors): los sensores que producen estas medidas
- [Medida y formato](../developer/measurement): referencia para desarrolladores de las utilidades de formato
- [Ajustes — Radio y usuario](settings-radio-user): la configuración de pantalla que define las unidades en la pantalla del propio nodo
- [Configuración de pantalla](https://meshtastic.org/docs/configuration/radio/display): unidades, reloj y ajustes de brújula para la pantalla del propio nodo, en meshtastic.org
