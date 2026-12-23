---
title: Telemetría e sensores
parent: Guía de usuario
nav_order: 9
last_updated: 2026-11-15
description: Sensor data on the mesh — supported environment, air quality, and power sensors, plus configuration and viewing guides.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetría e sensores

Os nodos da malla poden recoller e compartir datos de sensores pola malla. A telemetría permite que os nodos equipados con sensores emitan información ambiental, de enerxía e do estado do dispositivo, visible na pantalla de detalles do nodo e rexistrada no tempo.

## Telemetría do dispositivo

Todos os nodos da malla informan da telemetría básica do dispositivo:

| Métrica | Descrición | Rango típico |
|--------|-------------|---------------|
| Nivel de batería | Porcentaxe de carga | 0–100% |
| Tensión | Tensión da batería | 3,0–4,2 V (LiPo) |
| ChUtil | % do tempo de antena local en uso | 0–100% |
| AirUtil | % da última hora que o nodo pasou emitindo | 0–100% |
| Tempo de actividade | Segundos desde o último arranque | Varía |

## Sensores ambientais

Sensores ambientais admitidos:

### Temperatura e humidade

| Sensor | Temperatura | Humidade | Presión | Notas |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Recomendado, todo en un |
| BME680 | ✓ | ✓ | ✓ | Engade resistencia ao gas/IAQ |
| SHT31 | ✓ | ✓ | — | Alta precisión |
| MCP9808 | ✓ | — | — | Temperatura de precisión |
| LPS22 | — | — | ✓ | Só presión |

### Calidade do aire

| Sensor | Métrica | Notas |
|--------|--------|-------|
| BME680 | Resistencia ao gas / IAQ | Compostos orgánicos volátiles |
| PMSA003I | PM1.0, PM2.5, PM10 | Ver [Métricas da calidade do aire](#métricas-da-calidade-do-aire) |
| SEN55 | PM, VOC, NOx, temperatura, humidade | Multisensor. Os seus índices VOC e NOx móstranse como tarxetas e series do gráfico |
| SEN6x | PM, CO₂, temperatura, humidade | O seu rexistro de estado expórtase sempre; cando informa dunha avaría (ventilador, HR e T, gas, CO₂, HCHO ou PM), os nomes das avarías aparecen como unha tarxeta de Estado do sensor e en cada entrada do rexistro da Calidade do aire |

### Chan

| Métrica | Unidade | Notas |
|--------|------|-------|
| Temperatura do chan | °C / °F | Informada xunto coa humidade do chan polas sondas do chan |
| Humidade do chan | % | Contido volumétrico de auga |

Ambas aparecen como tarxetas de información na pantalla de detalles do nodo, xunto ás outras lecturas do ambiente.

A química das sondas de chan e das sondas de calidade da auga (pH, conductividade, salinidade, NPK, osíxeno disolto, ORP, turbidez, nitrato, amonio, demanda de osíxeno, irradiancia solar) aparece como unha fila **Chan e auga** de tarxetas de información na pantalla de detalles do nodo, en canto un nodo informa de algún deses datos, e inclúese na exportación da base de datos de nodos. Non ten pantalla de gráfico nin de rexistro, e a fila non ten botón de petición.

### Luz e UV

| Sensor | Métrica |
|--------|--------|
| OPT3001 | Luz ambiental (lux) |
| VEML7700 | Luz ambiental (lux) |
| LTR390 | Índice UV |

### Tempo e outras lecturas

| Métrica | Unidade | Onde aparece |
|--------|------|------------------|
| Velocidade do vento | km/h ou mph | Tarxeta e gráfico. Os sensores informan en metros por segundo; a aplicación convérteo segundo o axuste de unidades, e o gráfico usa a mesma unidade que a tarxeta |
| Dirección do vento, racha e calma | graos, km/h ou mph | Listada con cada lectura na pantalla de Métricas do ambiente; sen gráfico |
| Chuvia, última hora e últimas 24 horas | mm ou in | Listada con cada lectura na pantalla de Métricas do ambiente; sen gráfico |
| Raios, descargas na última hora e distancia da tormenta | número, km ou mi | Tarxeta e listada con cada lectura na pantalla de Métricas do ambiente; sen gráfico. Procede dun detector AS3935. A distancia da tormenta vai sempre en km ou mi, xa que o detector resolve quilómetros enteiros |
| Radiación | µR/h | Tarxeta e gráfico |
| Peso | kg ou lb | Só tarxeta — células de carga, como unha báscula de colmea |
| Distancia | mm ou in | Só tarxeta — nivel de auga, desde un sensor de distancia |
| Punto de rocío | °C ou °F | Só tarxeta — calculado a partir da temperatura e da humidade |
| Temperatura 1-Wire | °C ou °F | Tarxeta e gráfico, até oito sondas tipo DS18B20 |
| Tensión ADC | V | Tarxeta e gráfico, até oito canais analóxicos brutos |

## Métricas de enerxía

Os nodos con sensores de enerxía da serie INA poden informar de:

| Métrica | Descrición |
|--------|-------------|
| Tensión | Lectura de tensión por canal |
| Corrente | Consumo de corrente por canal, en mA |

A pantalla de detalles do nodo mostra tarxetas de só lectura para cada canal que informou datos, até oito. Usa o botón do gráfico da fila **Métricas de enerxía** para abrir a pantalla de gráficos, que lista un chip por cada canal que informou datos — até oito — e representa o que escollas. Cambia o nome dun canal aí, no campo de etiqueta debaixo dos chips, por algo como Solar ou Batería. Non hai unha lectura de vatios aparte; a aplicación representa a tensión e a corrente, e non calcula a potencia a partir delas.

Útil para vixiar a carga solar ou a saúde da batería nos nodos remotos.

## Configurar a telemetría

1. Vai a **Axustes → Configuración do módulo → Telemetría**.
2. Cada grupo de métricas ten o seu propio interruptor de activación e o seu propio intervalo:
   - **Métricas do dispositivo** — batería, tensión, tempo de actividade, ChUtil e AirUtil. O seu interruptor, **Difundir métricas do dispositivo**, aparece só no firmware 2.7.13 e posteriores. Desactivado, o nodo deixa de difundir estas métricas á malla pero segue enviándoas á aplicación conectada; no firmware máis antigo podes cambiar o intervalo pero non deter a difusión
   - **Métricas do ambiente** — temperatura, humidade, presión e as demais lecturas dos sensores
   - **Métricas da calidade do aire** — lecturas de partículas e de CO₂
   - **Métricas de enerxía** — as lecturas de tensión e corrente por canal

   Ambiente ten un interruptor extra, **Mostrar na pantalla do dispositivo**, para mostrar as súas lecturas na
   pantalla propia do nodo, e **Mostrar en Fahrenheit** para mostrar alí as súas temperaturas en Fahrenheit. Enerxía ten
   a **Pantalla de enerxía** para o mesmo fin.

### Escoller un intervalo

Estes son valores nominais, non horarios estritos. Nunha malla saturada o firmware retrasa automaticamente
os intervalos segundo o número de nodos en liña, así que non hai que axustalos a man
segundo o tamaño da malla. Alárgaos deliberadamente só para aforrar batería.


## Métricas da calidade do aire

Os nodos con sensores de partículas ou de CO₂ informan de datos da calidade do aire:

| Métrica | Unidade | Descrición |
|--------|------|-------------|
| PM1.0 | µg/m³ | Partículas en suspensión ultrafinas |
| PM2.5 | µg/m³ | Partículas en suspensión finas |
| PM10 | µg/m³ | Partículas en suspensión grosas |
| Índice VOC | 1–500 | Compostos orgánicos volátiles, de un Sensirion SGP40, SGP41 ou SEN5x |
| Índice NOx | 1–500 | Óxidos de nitróxeno, de un Sensirion SGP41 ou SEN5x |
| CO₂ | ppm | Concentración de dióxido de carbono |

Os sensores de CO₂ como o SCD4x informan tamén da súa propia temperatura e humidade, que aparecen xunto ás lecturas de arriba. A partir do historial de PM2,5 a aplicación calcula ademais un valor de **AQI NowCast da EPA**.

A lectura de CO₂ está codificada por cor segundo a gravidade (Boa → Cargada → Mala → Insegura → Evacuar). Ver [Métricas do nodo — Calidade do aire](node-metrics#métricas-da-calidade-do-aire) para as bandas exactas de ppm, as cores e o detalle do AQI.

Os datos da calidade do aire pódense ver como tarxetas de información na pantalla de detalles do nodo, representar no tempo e exportar a CSV.

## Ver a telemetría

1. Vai a **Nodos** e selecciona un nodo.
2. A sección **Telemetría** lista unha fila por cada tipo de métrica — Dispositivo, Ambiente, Calidade do aire, Enerxía, Host, PAX, e as demais — informe ou non deles este nodo. Unha fila énchese de lecturas, e gaña un botón de gráfico, en canto ese nodo envía ese tipo de telemetría. Unha fila baleira significa que aínda non chegou nada, non que falte o sensor. **Chan e auga** é a excepción: a súa fila aparece só cando o nodo informa de lecturas do chan ou da auga.
3. Usa o botón do gráfico dunha fila para abrir o historial desa métrica, onde podes escoller un período. As pantallas de Dispositivo, Ambiente, Calidade do aire, Enerxía, Calidade do sinal e Posición tamén exportan as súas lecturas a CSV.

![Pantalla de detalles do nodo co menú de accións do gráfico de telemetría aberto](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Resolución de problemas

- **Non se ven datos do ambiente?** O nodo remoto necesita un sensor físico conectado (por exemplo, un BME280 por I2C). A telemetría do dispositivo (batería, tempo de actividade) está sempre dispoñible, pero as métricas do ambiente requiren hardware.
- **Lecturas desactualizadas?** Comproba o intervalo de informe — os intervalos moi longos (7200 s ou máis) fan que os datos se actualicen pouco. Comproba tamén que o nodo remoto segue en liña.
- **Conflito de sensores no bus I2C?** Algúns sensores comparten enderezos I2C. Se tes varios sensores no mesmo bus, busca colisións de enderezos na saída de depuración serie do nodo.

## Temas relacionados

- [Métricas do nodo](node-metrics) — ver os datos de telemetría na pantalla de detalles do nodo
- [Axustes — Módulos e administración](settings-module-admin) — configuración do módulo de telemetría
- [Unidades e configuración rexional](units-and-locale) — unidades de visualización de temperatura e presión
