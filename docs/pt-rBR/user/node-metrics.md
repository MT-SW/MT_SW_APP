---
title: Métricas do nó
parent: Guia do usuário
nav_order: 5
last_updated: 2026-12-26
description: Painéis de telemetria de cada nó da mesh — saúde do dispositivo, sensores de ambiente, qualidade do ar, qualidade do sinal, energia, rota de rastreamento e histórico de posição.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Métricas do nó

A tela de detalhes do nó oferece telemetria e métricas completas de cada nó da sua mesh.

## Vendo as métricas

1. Vá para **Nós**.
2. Toque no nó que você quer inspecionar.
3. Role até a seção **Telemetria** e encontre a categoria que você quer — **Qualidade do sinal**, **Métricas do dispositivo**, **Métricas de ambiente**, **Métricas de qualidade do ar**, **Métricas de energia**, **Posição**, e as demais.
4. Toque no botão de atualizar em uma linha para pedir ao nó uma leitura nova. O botão de gráfico ao lado abre o histórico dessa categoria, e aparece assim que o nó tiver informado esse tipo de telemetria.

![Detalhes do nó — dispositivo local](../../assets/screenshots/nodes_detail_local.png)

A linha **Posição** se expande para mostrar os dados de localização dos nós que compartilham GPS:

![Conteúdo de posição na linha](../../assets/screenshots/nodes_position.png)

> ℹ️ **Observação:** As métricas só estão disponíveis quando foram informadas pelo nó remoto. As métricas são atualizadas nos intervalos configurados nas configurações de telemetria de cada nó.

## Métricas do dispositivo

Informações básicas de funcionamento informadas por cada nó:

| Métrica | Descrição |
|--------|-------------|
| Nível da bateria | Porcentagem atual da bateria |
| Tensão | Leitura da tensão da bateria |
| ChUtil | Porcentagem do tempo de ar local em uso |
| AirUtil | Porcentagem da última hora em que este nó ficou transmitindo |
| Tempo ligado | Tempo desde a última reinicialização |

As Métricas do dispositivo não têm cartões na tela de detalhes do nó. Use o botão de gráfico na linha delas para abrir a tela de Métricas do dispositivo, onde nível da bateria, tensão, ChUtil e AirUtil são plotados ao longo do tempo e cada leitura — incluindo o tempo ligado — é listada com a data e a hora embaixo. Escolha um intervalo de tempo no topo da tela e use o ícone de salvar na barra superior para exportar o histórico visível em CSV.

Gráficos, listas e exportações de telemetria cobrem as 10.000 leituras mais recentes que o log de pacotes guarda para um nó. Além disso, **All** (Tudo) avisa isso abaixo dos intervalos de tempo.

> 💡 **Dica:** onde uma categoria mostra cartões — Environment, Air Quality e Power — toque e segure um cartão para copiar o valor para a área de transferência. Em uma tela de gráfico, faça pinça para ampliar o eixo de tempo. Uma quebra em uma linha significa que o nó ficou silencioso por mais tempo que o normal, e um ponto é uma leitura com quebra dos dois lados.

## Métricas de ambiente

Dados de sensores ambientais (requer hardware compatível):

| Métrica | Exemplos de sensores |
|--------|-----------------|
| Temperatura | BME280, BME680, SHT31 |
| Umidade | BME280, BME680, SHT31 |
| Pressão atmosférica | BME280, BMP280 |
| Resistência a gases | BME680 |
| IAQ (qualidade do ar interno) | BME680 |

As métricas ambientais são exibidas em gráficos ao longo do tempo, um gráfico por unidade, empilhados: temperatura, umidade, pressão, e cada outra leitura que o nó informa ganha seu próprio gráfico, com a unidade no eixo Y. Umidade e umidade do solo vão de 0 a 100%. Uma unidade sem dados não ganha gráfico. A resistência de gás está em kΩ e começa desligada enquanto o nó informa o IAQ, que é derivado dela. Toque no chip dela para exibi-la.

O índice **IAQ (qualidade do ar interno)** do BME680 é um único valor de 0 a 500+ derivado da resistência a gases, mostrado numa escala de sete faixas. Cada faixa tem uma cor e um rótulo:

| IAQ | Rótulo |
|-----|-------|
| 0–50 | Excelente |
| 51–100 | Bom |
| 101–150 | Levemente poluído |
| 151–200 | Moderadamente poluído |
| 201–250 | Muito poluído |
| 251–350 | Gravemente poluído |
| 351 ou mais | Extremamente poluído |

O gráfico de IAQ sombreia essas faixas atrás da linha.

Na tela de detalhes de um nó, o bloco **IAQ** encabeça as leituras de ambiente. Ele mostra o valor com o rótulo da faixa, como **120 (Levemente poluído)**, na cor da faixa, com uma barra em degradê marcando onde o valor cai na escala. Toque nele para abrir a legenda.

![Legenda do IAQ com as sete faixas e suas cores](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Dica:** As métricas de ambiente exigem um sensor conectado ao nó remoto. Nem todos os nós informam dados ambientais. Veja [Telemetria e sensores](telemetry-and-sensors) para a lista completa de sensores suportados.

## Métricas de qualidade do ar

A Qualidade do ar é uma visão de métricas dedicada para nós equipados com sensor de material particulado, de índice de gases ou de CO₂. Ela é **separada da leitura de IAQ do BME680** listada em Métricas de ambiente — o IAQ é um único índice derivado da resistência a gases, enquanto a visão de Qualidade do ar mostra em gráfico as medições de particulados, VOC, NOx e CO₂.

Os índices vêm primeiro, depois o CO₂, depois as leituras brutas de particulados: AQI, Índice de VOC, Índice de NOx, CO₂, PM2.5, PM1.0, PM10.

| Métrica | Unidade | Descrição |
|--------|------|-------------|
| AQI | índice EPA | AQI **NowCast** da EPA calculado a partir do histórico recente de PM2.5 do nó, com rótulo de gravidade colorido e uma barra em degradê. As leituras são médias por hora do relógio, como faz a EPA, e o AQI aparece enquanto 2 das últimas 3 horas do relógio tiverem leitura. |
| Índice de VOC | 1–500 | Índice de VOC da Sensirion (SGP40, SGP41, SEN5x): **Normal** até 100, **Moderado** até 250, **Alto** até 400, **Muito alto** acima disso, com uma barra em degradê |
| Índice de NOx | 1–500 | Índice de NOx da Sensirion (SGP41, SEN5x): **Normal** até 20, **Moderado** até 150, **Alto** até 300, **Muito alto** acima disso, com uma barra em degradê |
| CO₂ | ppm | Concentração de dióxido de carbono |
| PM2.5 | µg/m³ | Material particulado de até 2,5 micrômetros |
| PM1.0 | µg/m³ | Material particulado de até 1,0 micrômetro |
| PM10 | µg/m³ | Material particulado de até 10 micrômetros |
| Temperatura do CO₂ | °C / °F | Temperatura informada pelo próprio sensor de CO₂ (ex.: SCD4x) |
| Umidade do CO₂ | % | Umidade relativa informada pelo sensor de CO₂ |

As leituras de CO₂ são coloridas por gravidade, para que você perceba a qualidade do ar de relance. O modo escuro usa tons mais claros das mesmas cores:

| Faixa | Faixa de CO₂ (ppm) | Cor |
|------|-----------------|-------|
| Boa | < 1000 | Verde |
| Abafado | < 2000 | Âmbar |
| Ruim | < 5000 | Laranja |
| Insalubre | < 30000 | Vermelho |
| Evacuar | ≥ 30000 | Vermelho escuro |

![Leituras de qualidade do ar com a gravidade do CO₂ colorida](../../assets/screenshots/node-metrics_air_quality.png)

A linha **Métricas de qualidade do ar** aparece sempre na tela de detalhes do nó; o botão de gráfico dela aparece assim que o nó tiver informado telemetria de qualidade do ar. Na visão de Qualidade do ar você pode:

- Escolher um **intervalo de tempo** para os gráficos. As leituras de particulados compartilham um eixo, escalado para que valores zero continuem visíveis, e o CO₂ tem eixo próprio à direita, para não achatar os demais.
- Filtre com **chips de métricas** — só aparecem as métricas que têm dados. Enquanto o log tiver um AQI, o gráfico começa nos índices e no CO₂, e as leituras de partículas ficam fora do gráfico e das entradas do log que têm AQI. Com só AQI, VOC, NOx ou CO₂ no gráfico, suas faixas de gravidade sombreiam o fundo. Um chip que você liga ou desliga continua assim na próxima vez que abrir a visualização; os chips da legenda do gráfico Environment funcionam do mesmo jeito.
- Tocar nos blocos **AQI**, **Índice de VOC** ou **Índice de NOx** na tela de detalhes do nó para abrir a legenda deles.
- **Atualizar / pedir** a telemetria de qualidade do ar mais recente.
- **Exportar para CSV** para análise em planilha.

Veja [Telemetria e sensores](telemetry-and-sensors) para o hardware de qualidade do ar suportado.

## Qualidade do sinal

Informações sobre a qualidade do sinal de rádio:

| Métrica | Descrição |
|--------|-------------|
| SNR | Relação sinal-ruído (quanto maior, melhor) |
| RSSI | Indicador de intensidade do sinal recebido (quanto mais perto de 0, melhor) |
| Nível de ruído | Ruído de RF de fundo local em dBm (quanto mais negativo, mais silencioso) |

### Referência de qualidade do sinal

A qualidade do sinal é avaliada pelo **SNR em relação ao piso de demodulação do preset de modem LoRa ativo**, não por limites fixos — o mesmo SNR significa coisas diferentes em presets diferentes (por exemplo, −16 dB é avaliado como Bom no Long Fast e Nenhum no Short Fast). Quando o RSSI e uma leitura de nível de ruído estão ambos disponíveis, o aplicativo também avalia a diferença entre eles contra o limite do preset e usa a pior avaliação. Caso contrário, o RSSI é apenas informativo. Na tabela, *limite* é o limite de SNR do preset.

| Qualidade | Critério |
|---------|----------|
| Boa | SNR acima do limite do preset |
| Regular | menos de 5,5 dB abaixo do limite |
| Ruim | de 5,5 dB a 7,5 dB abaixo do limite |
| Nenhuma | mais de 7,5 dB abaixo do limite |

Veja [Entendendo o medidor de sinal](signal-meter) para a explicação completa.

As estatísticas locais do seu nó conectado também aparecem em Signal Quality, quando disponíveis. Esses logs incluem nível de ruído, contadores de tráfego, contadores de relay, número de nós online e tempo de atividade. O gráfico de nível de ruído usa uma linha de referência tracejada em −85 dBm para ajudar a identificar um ambiente de RF congestionado. Onde o SNR é plotado, linhas rotuladas marcam onde começam as classificações Good, Fair e Bad para o seu preset LoRa.

- **Pedir** — pedir ao nó conectado um relatório novo de telemetria de Estatísticas locais
- **Limpar** — remover os registros de Estatísticas locais desse nó
- **Salvar** — exportar o histórico visível de Estatísticas locais em CSV

## Métricas de energia

Telemetria de gerenciamento de energia (requer sensor INA ou hardware compatível):

| Métrica | Descrição |
|--------|-------------|
| Tensão | Leitura de tensão por canal |
| Corrente | Consumo por canal, em miliamperes |

A tela de detalhes do nó mostra um cartão para cada canal que informou dados, até oito, com o nome que você deu ao canal ou **Canal** *N*. Um canal que informou só tensão ou só corrente mostra apenas essa leitura. O botão de gráfico na linha **Métricas de energia** abre a tela de gráfico. Ela lista um chip para cada canal que informou dados, até oito, e mostra no gráfico o que você selecionar. Use o campo de rótulo abaixo dos chips para dar ao canal um nome seu, como Solar ou Bateria. O aplicativo não calcula potência em watts a partir de tensão e corrente.

## Rota de rastreamento

A rota de rastreamento mostra o caminho que uma mensagem percorre pela mesh:

1. Na seção **Telemetria** da tela de detalhes do nó, toque no botão de atualizar da linha **Rota de rastreamento**. Você não pode fazer rota de rastreamento do seu próprio nó. O aplicativo envia no máximo um rastreamento a cada 10 segundos, para qualquer nó, e **Rota de rastreamento** no menu de toque e segure da lista de nós compartilha essa mesma espera.
2. O aplicativo envia um pedido de rastreamento ao nó alvo. O pedido mostra **Aguardando resposta** no histórico até se resolver.
3. Os resultados mostram cada salto com o SNR dele.

O anel no botão de rastreamento mostra os segundos restantes até que o próximo pedido seja permitido, e a **Rota de rastreamento** da lista de nós mostra **Rota de rastreamento em** *N* **s** durante a mesma espera.

### Lendo os resultados da rota de rastreamento

Um rastreamento é uma ida e volta, então cada resultado salvo traz uma contagem de saltos em cada direção, **Saltos de ida** e **Saltos de volta**, além do tempo de **Ida e volta** em segundos. Um resultado marcado como **Direto** alcançou o alvo sem repetidor no meio. Toque em um resultado para ler a rota rastreada em direção ao destino e a rota rastreada de volta até você, com o SNR de cada salto. Essa visão oferece **Ver no mapa**, que desenha o mesmo caminho, com a rota em direção ao destino em linha contínua e a rota de volta até você em linha tracejada, desde que os nós de início e de destino tenham compartilhado uma posição.

Um repetidor que não se registrou na rota aparece como **Salto desconhecido**, e um repetidor que o seu nó não tem registro aparece como o ID do nó, como `!a1b2c3d4`. Um salto cujo nó foi ouvido pela última vez pelo MQTT é marcado com `(MQTT)`.

O histórico também guarda rastreamentos que este aplicativo não pediu:

- **Observado** marca uma resposta deste nó a um pedido feito em outro lugar, como um iniciado na tela do próprio nó. Ele tem contagens de saltos, mas não tem tempo de ida e volta, e os pontos dele no gráfico são anéis vazados.
- **Rastreado por** *nó* marca um rastreamento que aquele nó fez até o seu. Ele mostra a rota de entrada com o SNR de cada salto, mas não tem rota de volta, nem tempo de ida e volta, nem mapa, e fica fora do gráfico.

Um resultado marcado como **Sem resposta** significa que o alvo não respondeu em dois minutos, ou que a mesh informou que o pedido não pôde ser entregue. O alvo pode estar fora de alcance, dormindo ou configurado para não responder. Aguarde a espera de 10 segundos passar e tente de novo; se continuar falhando, envie primeiro uma mensagem direta para confirmar se o nó é alcançável.

Um resultado marcado como **Limitado por taxa** significa que o seu nó recusou o pedido porque envia um rastreamento a cada 10 segundos. Aguarde a espera e tente de novo.

## Registro de posição

O botão de gráfico na linha **Posição** abre o histórico de posições do nó: a trilha dele em um mapa, e uma lista de cada relatório de posição com latitude, longitude, satélites visíveis, altitude, velocidade, direção e data e hora. Na barra superior você pode:

- **Exportar GPX** para salvar a trilha como arquivo GPX. Relatórios sem fixação de GPS ficam de fora.
- Salvar a lista em CSV.
- **Limpar** a trilha gravada, após confirmação. Isso não pode ser desfeito.
- Pedir a um nó remoto uma posição nova.

## Informações de vizinhos

Mostra quais nós um determinado nó consegue ouvir diretamente, útil para entender a topologia da mesh. A linha **Informações de vizinhos** aparece assim que a lista de vizinhos desse nó chega ao aplicativo, ou enquanto o módulo estiver ligado no seu nó conectado. O registro dela mostra em gráfico a quantidade de vizinhos e o SNR médio de cada relatório, e lista cada relatório e cada pedido que não teve resposta. Veja [Descoberta da mesh local](discovery#informações-de-vizinhos) para ativar o módulo.

## Métricas do host

Nós que rodam o MT_SW em um host Linux, como um Raspberry Pi, informam a saúde do próprio host — memória livre, espaço livre em disco, médias de carga de um, cinco e quinze minutos, e há quanto tempo o host está ligado. Uma barra de carga fica cheia com carga de 1,00. A linha **Host Metrics** aparece sempre na lista; o botão do gráfico surge quando o nó já as informou.

## Métricas PAX

Um nó que roda o módulo contador PAX informa quantos dispositivos Wi-Fi e Bluetooth ele viu por perto, como uma estimativa do tamanho de uma multidão, e mostra em gráfico as duas contagens junto com o total. A linha **Métricas PAX** aparece sempre; o botão de gráfico dela aparece assim que um nó tiver informado esses dados. As contagens são de dispositivos, não de pessoas.

## Tópicos relacionados

- [Nós](nodes) — lista de nós, filtragem e ordenação
- [Telemetria e sensores](telemetry-and-sensors) — sensores suportados e configuração
- [Medidor de sinal](signal-meter) — como a qualidade do sinal é calculada a partir do SNR e do RSSI
- [Descoberta da mesh local](discovery) — detalhes do rastreamento de rota e informações de vizinhos
- [Unidades e idioma](units-and-locale) — formatos de exibição de temperatura, distância e velocidade
