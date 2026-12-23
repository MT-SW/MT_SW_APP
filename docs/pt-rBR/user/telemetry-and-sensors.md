---
title: Telemetria e sensores
parent: Guia do usuário
nav_order: 9
last_updated: 2026-11-15
description: Dados dos sensores na malha — sensores ambientais, de qualidade do ar e de energia compatíveis, além de guias de configuração e visualização.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetria e sensores

Os nós da malha podem coletar e compartilhar dados de sensores pela rede. A telemetria permite que nós equipados com sensores transmitam informações ambientais, de energia e de saúde do dispositivo, visíveis na tela de detalhes do nó e registradas ao longo do tempo.

## Telemetria do dispositivo

Todos os nós da malha informam telemetria básica do dispositivo:

| Métrica | Descrição | Faixa típica |
|--------|-------------|---------------|
| Nível da bateria | Percentual de carga | 0–100% |
| Tensão | Tensão da bateria | 3,0–4,2 V (LiPo) |
| ChUtil | % do tempo de transmissão local em uso | 0–100% |
| AirUtil | % da última hora em que este nó transmitiu | 0–100% |
| Tempo ligado | Segundos desde a última inicialização | Varia |

## Sensores ambientais

Sensores ambientais compatíveis:

### Temperatura e umidade

| Sensor | Temperatura | Umidade | Pressão | Observações |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Recomendado, tudo em um |
| BME680 | ✓ | ✓ | ✓ | Acrescenta resistência a gases / IAQ |
| SHT31 | ✓ | ✓ | — | Alta precisão |
| MCP9808 | ✓ | — | — | Temperatura de precisão |
| LPS22 | — | — | ✓ | Somente pressão |

### Qualidade do ar

| Sensor | Métrica | Observações |
|--------|--------|-------|
| BME680 | Resistência a gases / IAQ | Compostos orgânicos voláteis |
| PMSA003I | PM1.0, PM2.5, PM10 | Veja [Métricas de qualidade do ar](#métricas-de-qualidade-do-ar) |
| SEN55 | PM, VOC, NOx, temperatura, umidade | Sensor de múltiplas medições. Seus índices de VOC e NOx aparecem como cartões e séries de gráfico |
| SEN6x | PM, CO₂, temperatura, umidade | Seu registro de status é sempre exportado; quando ele informa uma falha (ventilador, RH&T, gás, CO₂, HCHO ou PM), os nomes das falhas aparecem como um cartão de Status do sensor e em cada entrada do registro de qualidade do ar |

### Solo

| Métrica | Unidade | Observações |
|--------|------|-------|
| Temperatura do solo | °C / °F | Informada junto com a umidade do solo pelas sondas de solo |
| Umidade do solo | % | Teor volumétrico de água |

Ambas aparecem como cartões de informação na tela de detalhes do nó, ao lado das demais leituras ambientais.

As medições químicas de sondas de solo e de sondas de qualidade da água (pH, condutividade, salinidade, NPK, oxigênio dissolvido, ORP, turbidez, nitrato, amônio, demanda de oxigênio, irradiância solar) aparecem como uma linha de cartões de informação **Solo e água** na tela de detalhes do nó, assim que um nó informar alguma delas, e são incluídas na exportação do banco de dados de nós. Essa linha não tem tela de gráfico nem de registro, e não tem botão de solicitação.

### Luz e UV

| Sensor | Métrica |
|--------|--------|
| OPT3001 | Luz ambiente (lux) |
| VEML7700 | Luz ambiente (lux) |
| LTR390 | Índice UV |

### Clima e outras leituras

| Métrica | Unidade | Onde aparece |
|--------|------|------------------|
| Velocidade do vento | km/h ou mph | Cartão e gráfico. Os sensores informam metros por segundo; o aplicativo converte para a sua configuração de unidade, e o gráfico usa a mesma unidade do cartão |
| Direção do vento, rajada e calmaria | graus, km/h ou mph | Listadas com cada leitura na tela de Métricas ambientais; não aparecem em gráfico |
| Chuva, última hora e últimas 24 horas | mm ou in | Listadas com cada leitura na tela de Métricas ambientais; não aparecem em gráfico |
| Raios, descargas na última hora e distância da tempestade | contagem, km ou mi | Cartão e listados com cada leitura na tela de Métricas ambientais; não aparecem em gráfico. Vêm de um detector AS3935. A distância da tempestade é sempre em km ou mi, já que o detector resolve apenas quilômetros inteiros |
| Radiação | µR/h | Cartão e gráfico |
| Peso | kg ou lb | Somente cartão — células de carga, como a balança de uma colmeia |
| Distância | mm ou in | Somente cartão — nível de água, a partir de um sensor de distância |
| Ponto de orvalho | °C ou °F | Somente cartão — calculado a partir da temperatura e da umidade |
| Temperatura 1-Wire | °C ou °F | Cartão e gráfico, até oito sondas tipo DS18B20 |
| Tensão ADC | V | Cartão e gráfico, até oito canais analógicos brutos |

## Métricas de energia

Nós com sensores de energia da série INA podem informar:

| Métrica | Descrição |
|--------|-------------|
| Tensão | Leitura de tensão por canal |
| Corrente | Consumo de corrente por canal, em mA |

A tela de detalhes do nó mostra cartões somente de leitura para cada canal que informou dados, até oito. Use o botão de gráfico na linha **Métricas de energia** para abrir a tela de gráfico, que lista uma etiqueta para cada canal que informou dados — até oito — e exibe o gráfico do canal que você selecionar. Renomeie um canal ali, no campo de rótulo abaixo das etiquetas, para algo como Solar ou Bateria. Não há uma leitura de potência em watts separada; o aplicativo mostra o gráfico de tensão e corrente, e não calcula a potência a partir deles.

Útil para monitorar a carga solar ou a saúde da bateria em nós remotos.

## Configurando a telemetria

1. Vá para **Configurações → Configuração de módulos → Telemetria**.
2. Cada grupo de métricas tem sua própria chave de ativação e seu próprio intervalo:
   - **Métricas do dispositivo** — bateria, tensão, tempo ligado, ChUtil e AirUtil. Sua chave, **Transmitir métricas do dispositivo**, aparece somente no firmware 2.7.13 e posteriores. Quando desligada, o nó deixa de transmitir essas métricas para a malha, mas continua enviando-as ao aplicativo conectado; em firmwares mais antigos você pode alterar o intervalo, mas não parar a transmissão
   - **Métricas ambientais** — temperatura, umidade, pressão e as demais leituras dos sensores
   - **Métricas de qualidade do ar** — leituras de partículas e CO₂
   - **Métricas de energia** — as leituras de tensão e corrente por canal

      O grupo ambiental tem uma chave extra, **Mostrar na tela do dispositivo**, para exibir suas leituras na
   tela do próprio nó, e **Exibir em Fahrenheit** para mostrar as temperaturas dele em Fahrenheit ali. O grupo
   de energia tem **Tela de energia** para o mesmo fim.

### Escolhendo um intervalo

Estes são valores nominais, não horários fixos. Em uma malha congestionada, o firmware recua automaticamente
para intervalos mais longos conforme o número de nós online, então você não precisa ajustá-los manualmente
pelo tamanho da malha. Aumente-os de propósito apenas para economizar bateria.


## Métricas de qualidade do ar

Nós com sensores de material particulado ou de CO₂ informam dados de qualidade do ar:

| Métrica | Unidade | Descrição |
|--------|------|-------------|
| PM1.0 | µg/m³ | Material particulado ultrafino |
| PM2.5 | µg/m³ | Material particulado fino |
| PM10 | µg/m³ | Material particulado grosso |
| Índice de VOC | 1–500 | Compostos orgânicos voláteis, de um Sensirion SGP40, SGP41 ou SEN5x |
| Índice de NOx | 1–500 | Óxidos de nitrogênio, de um Sensirion SGP41 ou SEN5x |
| CO₂ | ppm | Concentração de dióxido de carbono |

Sensores de CO₂ como o SCD4x também informam a própria temperatura e umidade, que aparecem junto das leituras acima. A partir do histórico de PM2.5, o aplicativo ainda calcula um valor de **EPA NowCast AQI**.

A leitura de CO₂ é colorida conforme a gravidade (Bom → Abafado → Ruim → Perigoso → Evacuar). Veja [Métricas do nó — Qualidade do ar](node-metrics#métricas-de-qualidade-do-ar) para as faixas exatas de ppm, as cores e os detalhes do AQI.

Os dados de qualidade do ar podem ser vistos como cartões de informação na tela de detalhes do nó, representados em gráfico ao longo do tempo e exportados para CSV.

## Visualizando a telemetria

1. Vá para **Nós** e selecione um nó.
2. A seção **Telemetria** lista uma linha para cada tipo de métrica — Dispositivo, Ambiente, Qualidade do ar, Energia, Host, PAX e as demais — tendo ou não esse nó informado. Uma linha se preenche com leituras e ganha um botão de gráfico assim que esse nó enviar aquele tipo de telemetria. Uma linha vazia significa que nada chegou, e não que o sensor está ausente. **Solo e água** é a exceção: sua linha só aparece depois que o nó informa leituras de solo ou água.
3. Use o botão de gráfico de uma linha para abrir o histórico daquela métrica, onde você pode escolher um período. As telas de Dispositivo, Ambiente, Qualidade do ar, Energia, Qualidade do sinal e Posição também exportam suas leituras em CSV.

![Tela de detalhes do nó com o menu de ações do gráfico de telemetria aberto](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Solução de problemas

- **Nenhum dado ambiental aparece?** O nó remoto precisa de um sensor físico conectado (por exemplo, um BME280 no I2C). A telemetria do dispositivo (bateria, tempo ligado) está sempre disponível, mas as métricas ambientais exigem hardware.
- **Leituras antigas?** Verifique o intervalo de envio — intervalos muito longos (7200 s ou mais) significam que os dados são atualizados raramente. Verifique também se o nó remoto ainda está online.
- **Conflito de sensores no barramento I2C?** Alguns sensores compartilham endereços I2C. Se você tem vários sensores no mesmo barramento, procure colisões de endereço na saída de depuração serial do nó.

## Tópicos relacionados

- [Métricas do nó](node-metrics) — veja os dados de telemetria na tela de detalhes do nó
- [Configurações — Módulos e administração](settings-module-admin) — configuração do módulo de telemetria
- [Unidades e região](units-and-locale) — unidades de exibição de temperatura e pressão
