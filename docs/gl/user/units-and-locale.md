---
title: Unidades, medida e configuración rexional
parent: Guía de usuario
nav_order: 16
last_updated: 2026-10-21
description: How the app formats temperature, distance, speed, and other measurements based on your device locale.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Unidades, medida e configuración rexional

A aplicación MT_SW mostra automaticamente as temperaturas, distancias, velocidades e horas nas unidades que está configurado o teu dispositivo. Se os axustes do dispositivo non poden expresar as unidades que queres, un axuste **Unidades** dentro da aplicación substitúeos.

## Como funciona

Os nodos da malla transmiten sempre os datos en **unidades métricas** (metros, °C, m/s, hPa, etc.). Cando a aplicación recibe estes datos, convértos e móstraos no sistema de unidades que indica a configuración rexional do teu dispositivo.

En Android, as túas preferencias de medida decídense segundo os axustes do sistema de **Idioma e rexión**. No escritorio (JVM), a aplicación usa o `Locale` predeterminado da JVM.

As unidades seguen a **rexión** do teu dispositivo, non o idioma da pantalla. Os idiomas simples — como **Inglés** no axuste de idioma da propia aplicación ou no idioma por aplicación de Android — manteñen a rexión que teña configurada o teu dispositivo. Unha opción que nomea unha rexión propia, como **Inglés (Canadá)**, anúlaa e trae consigo as unidades desa rexión. En Android 16 e posteriores, a preferencia **Sistema de medida** de todo o sistema anula a rexión para a distancia, a velocidade e as demais medidas — pero non para a temperatura, que segue a rexión.

> 💡 **Consello:** por defecto non hai nada que configurar — cambia as preferencias de medida do sistema e cada pantalla de MT_SW se actualiza sola. Se o teu dispositivo non ofrece ningún axuste de rexión ou medida que funcione (algunhas versións de fabricante non o fan), define **Axustes → Unidades** dentro da aplicación.

## A pantalla propia do nodo é aparte

**Axustes → Configuración do dispositivo → Pantalla → Unidades de pantalla** configura a pantalla do nodo, non a aplicación. O axuste **Reloxo de 12 horas** tamén, e ambos aplícanse só á pantalla do nodo. A temperatura nesa pantalla ten axuste propio, **Mostrar en Fahrenheit**, no módulo de Telemetría do nodo. Ver a [referencia do módulo de Telemetría](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) en meshtastic.org.

Se a lista de nodos mostra millas mentres a pantalla do nodo mostra quilómetros, este é o motivo: os dous defínense en lugares distintos. Cambiar o axuste do nodo nunca altera o que mostra a aplicación. Para as opcións do lado do dispositivo, ver a guía [Configuración da pantalla](https://meshtastic.org/docs/configuration/radio/display) en meshtastic.org.

## Temperatura

Os valores de temperatura dos sensores ambientais transmítense en **°C** e móstranse segundo a preferencia de unidade de temperatura do teu dispositivo.

![Métricas ambientais con temperatura](../../assets/screenshots/nodes_environment_metrics.png)

| O teu axuste | Veste |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Isto afecta a todas as visualizacións de temperatura da aplicación: a telemetría ambiental do nodo, a temperatura do chan, o punto de rocío e os eixes dos gráficos de telemetría.

A temperatura segue a **preferencia de temperatura** da túa configuración rexional, independente do sistema de distancia. As configuracións rexionais que mesturan sistemas funcionan correctamente — un teléfono do Reino Unido mostra millas para a distancia pero **°C** para a temperatura. En Android 14 e posteriores, a preferencia rexional **Temperatura** (Axustes → Sistema → Idiomas → Preferencias rexionais) anula o predeterminado da configuración rexional.

## Distancia e altitude

As distancias entre nodos e as altitudes GPS transmítense en **metros** e escálanse e conviértense automaticamente.

![Visualización da información de distancia](../../assets/screenshots/nodes_distance_info.png)

| O teu axuste | Distancia curta | Distancia longa | Altitude |
|---|---|---|---|
| Métrico | 350 m | 2,5 km | 1.200 m |
| Imperial (EE. UU.) | 1.148 ft | 1,6 mi | 3.937 ft |

A aplicación usa unha escala natural: as distancias curtas quedan en metros ou pés, mentres que as máis longas pasan a quilómetros ou millas automaticamente.

### Onde aparecen estes valores

- **Lista de nodos** — distancia e rumbo a cada nodo
- **Detalles do nodo** — altitude, distancia desde a túa posición
- **Mapa** — distancias dos puntos de referencia, distancias dos saltos da traza de ruta
- **Brúxula** — distancia ao nodo seleccionado

## Velocidade

A velocidade GPS sobre o terreo móstrase na unidade de velocidade preferida da túa configuración rexional.

| O teu axuste | Veste |
|---|---|
| Métrico | 12 km/h |
| Imperial (EE. UU.) | 7 mph |

## Vento

A velocidade do vento, a racha e a calma transmítense desde o sensor en **m/s** e convértense para a súa visualización — a aplicación mostra a unidade que usan as previsións do tempo na túa rexión, non a unidade bruta do sensor.

| O teu axuste | Veste |
|---|---|
| Métrico | 18,0 km/h |
| Imperial (EE. UU.) | 11,2 mph |

As tres lense na mesma unidade en todos os lugares onde aparecen: a sección de ambiente dos detalles do nodo, o rexistro de telemetría ambiental e os gráficos.

## Peso

As lecturas dunha báscula conectada transmítense en **kg** e conviértense para a súa visualización.

| O teu axuste | Veste |
|---|---|
| Métrico | 1,50 kg |
| Imperial (EE. UU.) | 3,31 lb |

## Pluviosidade

As medicións de chuvia (totais de 1 hora e de 24 horas) transmítense en **mm** e conviértense para a súa visualización.

| O teu axuste | Veste |
|---|---|
| Métrico | 12,0 mm |
| Imperial (EE. UU.) | 0,47 in |

## Unidades que nunca cambian

Algunhas unidades son estándares internacionais e mostranse igual con independencia da túa configuración rexional:

| Medida | Unidade | Por que |
|---|---|---|
| Presión atmosférica | hPa | Estándar meteorolóxico internacional |
| Dirección / rumbo | ° (graos) | Convención universal de navegación |
| Radiación | µR/h | Unidade estándar de dosimetría |
| Coordenadas GPS | graos decimais | Estándar xeográfico universal |
| Humidade, batería, humidade do chan | % | Universal |
| Tamaños de datos e velocidades de transferencia | B, kB, MB, GB (decimal: 1 MB son 1.000.000 bytes) | Coincide coas cifras de almacenamento que mostra Android; o número en si segue o formato da túa configuración rexional |

## Data e hora

Todas as marcas de tempo da aplicación — último escoitado, horas das mensaxes, rexistros de telemetría, eixes dos gráficos — seguen as preferencias de data e hora do teu dispositivo.

| Axuste | Que controla | Exemplo |
|---|---|---|
| **Hora de 24 horas** | Formato do reloxo | 14:30 vs 2:30 p. m. |
| **Formato de data** | Orde da data | 09/05/2026 vs 05/09/2026 |

A aplicación usa tamén a **hora relativa** onde ten sentido — por exemplo, «hai 5 min» ou «hai 2 horas» na lista de nodos — que se adapta automaticamente ao idioma do teu dispositivo.

## Cambiar o sistema de medida

Por defecto a aplicación segue o teu dispositivo, e o teu sistema de medida (métrico ou imperial) está ligado ao axuste da túa rexión:

1. Abre **Axustes de Android → Sistema → Idioma e rexión**
2. Cambia a túa **Rexión**
3. Volve a MT_SW — os valores actualízanse de inmediato

En Android 16 e posteriores, a preferencia **Sistema de medida** de todo o sistema anula a rexión para a distancia, a velocidade e as demais medidas — pero non para a temperatura. A temperatura resólvese por separado, e en Android 14 e posteriores cámbiaa por si soa en **Preferencias rexionais → Temperatura**.

Non todas as rexións en inglés son totalmente métricas. **Inglés (Reino Unido)** usa millas e pés para a distancia, así que a lista de nodos mostra millas e a altitude en pés. Para distancias métricas, define o axuste **Unidades** da aplicación en Métrico (ver [Anular as unidades na aplicación](#anular-as-unidades-na-aplicación)), ou escolle unha rexión totalmente métrica, como Inglés (Canadá), Inglés (Irlanda) ou Inglés (Nova Zelanda).

Algúns teléfonos non ofrecen de ningún xeito o menú **Preferencias rexionais** e só listan Inglés (Estados Unidos). Nesos dispositivos, usa o axuste **Unidades** da aplicación (ver [Anular as unidades na aplicación](#anular-as-unidades-na-aplicación)).

### Anular as unidades na aplicación

Non todos os dispositivos poden expresar todas as preferencias — algunhas versións de fabricante non traen ningunha preferencia
rexional, algunhas ofrecen só unha variante do inglés, e as rexións do Reino Unido son imperiais para a distancia
aínda que prefiras ler a altitude en metros. Para eses casos, a aplicación ten o seu propio interruptor:

1. En MT_SW, abre **Axustes → Unidades**
2. Escolle **Predeterminado do sistema**, **Métrico** ou **Imperial**
3. Cada pantalla se actualiza de inmediato — non fai falta reiniciar

**Predeterminado do sistema** segue a rexión e os axustes de medida do teu teléfono ou computador. Forzar
**Métrico** ou **Imperial** aplícase a todo, incluída a temperatura (métrico → °C, imperial → °F), aínda que as
preferencias rexionais do propio sistema digan outra cousa. O axuste existe tanto en Android como no escritorio.

## Temas relacionados

- [Métricas do nodo](node-metrics) — onde se mostran a temperatura, a distancia e os valores dos sensores
- [Telemetría e sensores](telemetry-and-sensors) — os sensores que producen estas medidas
- [Medida e formato](../developer/measurement) — referencia para desenvolvedores das utilidades de formato
- [Axustes — Dispositivo e usuario](settings-radio-user) — a configuración da pantalla que fixa as unidades na pantalla propia do nodo
- [Configuración da pantalla](https://meshtastic.org/docs/configuration/radio/display) — unidades, reloxo e axustes da brúxula para a pantalla propia do nodo, en meshtastic.org
