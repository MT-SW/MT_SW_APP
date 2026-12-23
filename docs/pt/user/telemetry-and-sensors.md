---
title: Telemetria e sensores
parent: Guia do utilizador
nav_order: 9
last_updated: 2026-11-15
description: Dados dos sensores na mesh — sensores ambientais, de qualidade do ar e de energia suportados, além de guias de configuração e visualização.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetria e sensores

Os nós da mesh podem recolher e partilhar dados de sensores na rede mesh. A telemetria permite que os nós equipados com sensores difundam informação ambiental, de energia e do estado do dispositivo, visível no ecrã de detalhes do nó e registada ao longo do tempo.

## Telemetria do dispositivo

Todos os nós da mesh reportam telemetria básica do dispositivo:

| Métrica | Descrição | Intervalo típico |
|--------|-------------|---------------|
| Nível de bateria | Percentagem de carga | 0–100% |
| Tensão | Tensão da bateria | 3,0–4,2 V (LiPo) |
| ChUtil | % do tempo de antena local em uso | 0–100% |
| AirUtil | % da última hora em que este nó esteve a transmitir | 0–100% |
| Tempo ligado | Segundos desde o último arranque | Varia |

## Sensores ambientais

Sensores ambientais suportados:

### Temperatura e humidade

| Sensor | Temperatura | Humidade | Pressão | Notas |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Recomendado, tudo num só |
| BME680 | ✓ | ✓ | ✓ | Acrescenta resistência a gases / IAQ |
| SHT31 | ✓ | ✓ | — | Alta precisão |
| MCP9808 | ✓ | — | — | Temperatura de precisão |
| LPS22 | — | — | ✓ | Apenas pressão |

### Qualidade do ar

| Sensor | Métrica | Notas |
|--------|--------|-------|
| BME680 | Resistência a gases / IAQ | Compostos orgânicos voláteis |
| PMSA003I | PM1.0, PM2.5, PM10 | Veja [Métricas de qualidade do ar](#métricas-de-qualidade-do-ar) |
| SEN55 | PM, VOC, NOx, temperatura, humidade | Multissensor. Os seus índices de VOC e NOx aparecem como cartões e séries de gráfico |
| SEN6x | PM, CO₂, temperatura, humidade | O seu registo de estado é sempre exportado; quando reporta uma avaria (ventoinha, RH&T, gás, CO₂, HCHO ou PM), os nomes das avarias aparecem como um cartão de Estado do sensor e em cada entrada do registo de qualidade do ar |

### Solo

| Métrica | Unidade | Notas |
|--------|--------|-------|
| Temperatura do solo | °C / °F | Reportada juntamente com a humidade do solo pelas sondas de solo |
| Humidade do solo | % | Teor volumétrico de água |

Ambas aparecem como cartões de informação no ecrã de detalhes do nó, junto às outras leituras ambientais.

A química das sondas de solo e dos sondas de qualidade da água (pH, condutividade, salinidade, NPK, oxigénio dissolvido, ORP, turbidez, nitrato, amónio, procura de oxigénio, irradiância solar) aparece como uma linha de cartões de informação **Solo e água** no ecrã de detalhes do nó, assim que um nó reporta alguma dessas leituras, e está incluída na exportação da base de dados de nós. Não tem ecrã de gráfico nem de registo, e a linha não tem botão de pedido.

### Luz e UV

| Sensor | Métrica |
|--------|--------|
| OPT3001 | Luz ambiente (lux) |
| VEML7700 | Luz ambiente (lux) |
| LTR390 | Índice UV |

### Meteorologia e outras leituras

| Métrica | Unidade | Onde aparece |
|--------|---------|------------------|
| Velocidade do vento | km/h ou mph | Cartão e gráfico. Os sensores reportam metros por segundo; a aplicação converte para corresponder à sua definição de unidades, e o gráfico usa a mesma unidade do cartão |
| Direção do vento, rajada e calmaria | graus, km/h ou mph | Listados com cada leitura no ecrã de Métricas ambientais; não são representados em gráfico |
| Precipitação, última hora e últimas 24 horas | mm ou in | Listados com cada leitura no ecrã de Métricas ambientais; não são representados em gráfico |
| Relâmpagos, descargas na última hora e distância da tempestade | número, km ou mi | Cartão e listados com cada leitura no ecrã de Métricas ambientais; não são representados em gráfico. Vêm de um detetor AS3935. A distância da tempestade é sempre em km ou mi, porque o detetor resolve apenas quilómetros inteiros |
| Radiação | µR/h | Cartão e gráfico |
| Peso | kg ou lb | Apenas cartão — células de carga, como uma balança de colmeia |
| Distância | mm ou in | Apenas cartão — nível de água, a partir de um sensor de distância |
| Ponto de orvalho | °C ou °F | Apenas cartão — calculado a partir da temperatura e da humidade |
| Temperatura 1-Wire | °C ou °F | Cartão e gráfico, até oito sondas do tipo DS18B20 |
| Tensão ADC | V | Cartão e gráfico, até oito canais analógicos brutos |

## Métricas de energia

Os nós com sensores de energia da série INA podem reportar:

| Métrica | Descrição |
|--------|-------------|
| Tensão | Leitura de tensão por canal |
| Corrente | Consumo de corrente por canal, em mA |

O ecrã de detalhes do nó mostra cartões só de leitura para cada canal que reportou dados, até oito. Use o botão de gráfico na linha **Métricas de energia** para abrir o ecrã de gráficos, que lista um chip para cada canal que reportou dados — até oito — e representa o que selecionar. Mude o nome de um canal aí, no campo de rótulo por baixo dos chips, para algo como Solar ou Bateria. Não há leitura separada de potência em watts; a aplicação representa a tensão e a corrente, e não calcula a potência a partir delas.

Útil para monitorizar a carga solar ou a saúde da bateria em nós remotos.

## Configurar a telemetria

1. Vá a **Definições → Configuração dos módulos → Telemetria**.
2. Cada grupo de métricas tem o seu próprio interruptor de ativação e o seu próprio intervalo:
   - **Métricas do dispositivo** — bateria, tensão, tempo ligado, ChUtil e AirUtil. O seu interruptor, **Difundir métricas do dispositivo**, só aparece no firmware 2.7.13 e posteriores. Desligado, o nó deixa de difundir estas métricas para a mesh mas continua a enviá-las para a aplicação ligada; em firmwares mais antigos pode alterar o intervalo mas não parar a difusão
   - **Métricas ambientais** — temperatura, humidade, pressão e as outras leituras dos sensores
   - **Métricas de qualidade do ar** — leituras de partículas e de CO₂
   - **Métricas de energia** — as leituras de tensão e corrente por canal

      O grupo ambiental tem um interruptor extra, **Mostrar no ecrã do dispositivo**, para mostrar as suas leituras
   no ecrã do próprio nó, e **Mostrar em Fahrenheit** para mostrar lá as temperaturas em Fahrenheit. A energia tem
   **Ecrã de energia** para o mesmo fim.

### Escolher um intervalo

Estes valores são nominais, não horários fixos. Numa mesh congestionada, o firmware recua automaticamente para intervalos mais longos,
em função do número de nós online, por isso não precisa de os ajustar manualmente
para o tamanho da mesh. Aumente-os de propósito apenas para poupar bateria.


## Métricas de qualidade do ar

Os nós com sensores de partículas ou de CO₂ reportam dados de qualidade do ar:

| Métrica | Unidade | Descrição |
|--------|---------|-------------|
| PM1.0 | µg/m³ | Partículas ultrafinas |
| PM2.5 | µg/m³ | Partículas finas |
| PM10 | µg/m³ | Partículas grossas |
| Índice VOC | 1–500 | Compostos orgânicos voláteis, de um Sensirion SGP40, SGP41 ou SEN5x |
| Índice NOx | 1–500 | Óxidos de azoto, de um Sensirion SGP41 ou SEN5x |
| CO₂ | ppm | Concentração de dióxido de carbono |

Os sensores de CO₂, como o SCD4x, também reportam a sua própria temperatura e humidade, que aparecem junto às leituras acima. A partir do histórico de PM2.5, a aplicação calcula ainda um valor de **AQI EPA NowCast**.

A leitura de CO₂ tem código de cores segundo a gravidade (Bom → Abafado → Mau → Inseguro → Evacuar). Veja [Métricas do nó — Qualidade do ar](node-metrics#métricas-da-qualidade-do-ar) para as faixas exatas de ppm, as cores e o detalhe do AQI.

Os dados de qualidade do ar podem ser vistos como cartões de informação no ecrã de detalhes do nó, representados em gráfico ao longo do tempo e exportados para CSV.

## Ver a telemetria

1. Vá a **Nós** e selecione um nó.
2. A secção **Telemetria** lista uma linha para cada tipo de métrica — Dispositivo, Ambiente, Qualidade do ar, Energia, Anfitrião, PAX e as restantes — tenha ou não este nó reportado esse tipo. Uma linha preenche-se com leituras, e ganha um botão de gráfico, assim que esse nó tiver enviado esse tipo de telemetria. Uma linha vazia significa que não chegou nada, não que o sensor esteja em falta. **Solo e água** é a exceção: a sua linha só aparece depois de o nó reportar leituras de solo ou de água.
3. Use o botão de gráfico de uma linha para abrir o histórico dessa métrica, onde pode escolher um período. Os ecrãs de Dispositivo, Ambiente, Qualidade do ar, Energia, Qualidade do sinal e Posição também exportam as suas leituras em CSV.

![Ecrã de detalhes do nó com o menu de ações do gráfico de telemetria aberto](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Resolução de problemas

- **Não aparecem dados ambientais?** O nó remoto precisa de um sensor físico ligado (por exemplo, um BME280 no I2C). A telemetria do dispositivo (bateria, tempo ligado) está sempre disponível, mas as métricas ambientais exigem hardware.
- **Leituras desatualizadas?** Verifique o intervalo de relatório — intervalos muito longos (7200 s ou mais) significam que os dados são atualizados com pouca frequência. Confirme também que o nó remoto continua online.
- **Conflito de sensores no barramento I2C?** Alguns sensores partilham endereços I2C. Se tiver vários sensores no mesmo barramento, verifique se há colisões de endereço na saída de depuração série do nó.

## Temas relacionados

- [Métricas do nó](node-metrics) — ver os dados de telemetria no ecrã de detalhes do nó
- [Definições — Módulos e administração](settings-module-admin) — configuração do módulo de telemetria
- [Unidades e região](units-and-locale) — unidades de apresentação da temperatura e da pressão
