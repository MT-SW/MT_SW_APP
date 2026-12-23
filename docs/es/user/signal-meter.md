---
title: Cómo funciona el medidor de señal de MT_SW
parent: Guía del usuario
nav_order: 15
last_updated: 2026-10-21
description: Cómo el medidor de señal valora la calidad a partir de la SNR respecto al preajuste del módem LoRa — espectro ensanchado, preajustes y lo que significan realmente las barras.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Cómo funciona el medidor de señal de MT_SW

El medidor de señal —las barras o el color de estado junto a un nodo— se calcula de forma distinta a las barras de un teléfono móvil o de un router Wi-Fi. Esta página explica qué mide y por qué la misma lectura puede significar algo distinto con otro preajuste.

## RSSI y SNR

Cada vez que la radio LoRa recibe un mensaje, informa de dos medidas:

- **RSSI (Indicador de intensidad de señal recibida)** — la potencia bruta que llega a la antena.
- **SNR (Relación señal-ruido)** — cuánto supera la señal al ruido de fondo.

> 💡 **Consejo:** Piensa en el RSSI como lo fuerte que habla un amigo, y en la SNR como lo fácil que resulta distinguir su voz del ruido de la habitación. Un amigo que grita en un concierto de rock puede sonar fuerte (RSSI alto) y, aun así, ser ininteligible (SNR mala), mientras que un susurro en una biblioteca silenciosa es débil (RSSI bajo) pero perfectamente claro (SNR excelente).

## Decodificar por debajo del nivel de ruido

Las radios estándar, como FM o Wi-Fi, pierden una señal entre la estática cuando el ruido de fondo es más fuerte que ella (una SNR negativa). La modulación de espectro ensanchado de LoRa permite a la radio extraer una señal del ruido incluso cuando el ruido es más fuerte, así que los valores de SNR negativos son comunes y normales en LoRa —por ejemplo, −10 dB significa que la señal es 10 decibelios más débil que el ruido de fondo.

Cada preajuste de módem tiene un límite de SNR: la SNR más baja a la que ese preajuste todavía puede decodificar un mensaje. Los preajustes más lentos toleran una señal más débil y ruidosa (un límite más negativo, mayor alcance); los más rápidos necesitan una señal más fuerte (un límite menos negativo, menor alcance).

## Valorar la calidad de la señal

La aplicación valora la calidad de la señal (Ninguna, Mala, Regular o Buena) a partir de la SNR respecto al límite de SNR del preajuste activo. Cuando el RSSI y una lectura del nivel de ruido están disponibles, también valora la diferencia entre ambos respecto a ese límite y usa la valoración peor. Si no, usa solo la SNR.

Con una configuración LoRa manual (sin preajuste), el nivel de referencia procede del factor de dispersión (SF) de esa configuración, igual que para el preajuste con el mismo SF. Las bandas estrecha y lite tienen sus propios límites (estrecha desde −3/−7/−12 dB con SF7, lite desde −5/−10/−15 dB con SF9), reducidos en 2,5 dB por cada SF más alto.

Como la valoración es relativa al preajuste, la misma SNR se valora de forma distinta en distintos preajustes. Una SNR de −16 dB se valora como Buena en Long Fast (límite de SNR −17,5 dB), pero como Ninguna en Short Fast (límite de SNR −7,5 dB). Sea `límite` el límite de SNR del preajuste activo:

| Nivel | Barras | Criterio | Significado |
|-------|----------|---------|---------|
| Buena | Completas | SNR por encima de `límite` | Bastante por encima del nivel de demodulación: un enlace sano. |
| Regular | 3 | menos de 5,5 dB por debajo de `límite` | Decodificable, pero acercándose al nivel mínimo. |
| Mala | 2 | de 5,5 dB a 7,5 dB por debajo de `límite` | En el límite de lo que el preajuste puede recuperar. |
| Ninguna | 1 | más de 7,5 dB por debajo de `límite` | Muy por debajo del nivel mínimo del preajuste; es probable que se pierdan más paquetes de este nodo. |

El icono nunca se queda en blanco, así que cuenta las barras con atención: una sola barra significa Ninguna, no un enlace débil pero utilizable, y Buena es una cuña sólida en lugar de un conjunto de barras. Un icono gris de tres barras con la etiqueta Desconocida es otro estado distinto: el paquete no traía ninguna medición de SNR, lo cual no es lo mismo que medirla y encontrarla demasiado débil.

> ℹ️ **Nota:** Los colores de SNR del traceroute y de la información de vecinos también usan los límites del preajuste activo. El texto del RSSI tiene colores de intensidad aparte: verde por encima de −115 dBm, amarillo por encima de −120 dBm, naranja por encima de −126 dBm, y rojo en −126 dBm o menos.

## Diagnosticar interferencias locales

Un RSSI muy bueno combinado con una valoración de una o dos barras (Ninguna o Mala) apunta a interferencias locales, no a la distancia. Una fuente de alimentación barata, un ordenador ruidoso o un transmisor cercano pueden generar suficiente estática para ahogar una señal por lo demás fuerte.

## Dónde aparece la información de señal

En la aplicación, los datos de señal aparecen en varios lugares:

- **Lista de nodos** — un icono de barras de señal, que se muestra solo para los nodos que tu nodo oyó directamente por LoRa. Un nodo alcanzado a través de un relé muestra en su lugar su número de saltos, porque la SNR que midió tu nodo describe el último salto, no el camino completo
- **Detalle del nodo** — SNR, RSSI y la palabra de calidad en la tarjeta **Detalles** de la parte superior de la pantalla
- **Traceroute** — calidad de señal por salto para cada nodo relé
- **Calidad de señal** — datos históricos de SNR y RSSI en los gráficos de métricas

![Entrada de la lista de nodos que muestra una valoración de señal Buena: 12,5 dB de SNR, −42 dBm de RSSI y el icono verde de intensidad de señal](../../assets/screenshots/nodes_signal_info.png)

## Temas relacionados

- [Nodos](nodes): dónde aparecen las barras de señal en la lista de nodos
- [Métricas del nodo](node-metrics): historial de SNR y RSSI y la referencia de calidad de señal por nodo
- [Ajustes — Radio y usuario](settings-radio-user): preajustes del módem y sus límites de SNR
