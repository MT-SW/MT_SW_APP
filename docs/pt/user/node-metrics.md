---
title: Métricas do nó
parent: Guia do utilizador
nav_order: 5
last_updated: 2026-12-26
description: Painéis de telemetria para cada nó da mesh — saúde do dispositivo, sensores ambientais, qualidade do ar, qualidade do sinal, energia, traceroute e histórico de posições.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Métricas do nó

O ecrã de detalhes do nó oferece telemetria e métricas completas para cada nó da sua mesh.

## Ver as métricas

1. Vá a **Nós**.
2. Toque no nó que quer inspecionar.
3. Desloque-se até à secção **Telemetria** e encontre a categoria que quer — **Qualidade do sinal**, **Métricas do dispositivo**, **Métricas do ambiente**, **Métricas da qualidade do ar**, **Métricas de energia**, **Posição** e as restantes.
4. Toque no botão de atualização de uma linha para pedir ao nó uma leitura nova. O botão de gráfico ao lado abre o histórico dessa categoria, e só aparece depois de o nó ter reportado esse tipo de telemetria.

![Detalhes do nó — dispositivo local](../../assets/screenshots/nodes_detail_local.png)

A linha **Posição** expande-se para mostrar os dados de localização dos nós que partilham GPS:

![Conteúdo da posição em linha](../../assets/screenshots/nodes_position.png)

> ℹ️ **Nota:** As métricas só estão disponíveis quando foram reportadas pelo nó remoto. As métricas são atualizadas nos intervalos configurados nas definições de telemetria de cada nó.

## Métricas do dispositivo

Informação básica de funcionamento reportada por cada nó:

| Métrica | Descrição |
|--------|-------------|
| Nível da bateria | Percentagem atual da bateria |
| Tensão | Leitura da tensão da bateria |
| ChUtil | Percentagem do tempo de emissão local em uso |
| AirUtil | Percentagem da última hora em que este nó esteve a transmitir |
| Tempo ligado | Tempo desde o último reinício |

As Métricas do dispositivo não têm cartões no ecrã de detalhes do nó. Use o botão de gráfico na sua linha para abrir o ecrã de Métricas do dispositivo, onde o nível da bateria, a tensão, o ChUtil e o AirUtil são representados ao longo do tempo, e cada leitura — incluindo o tempo ligado — aparece listada com a sua data e hora por baixo. Escolha um período no topo do ecrã, e use o ícone de guardar na barra superior para exportar o histórico visível como CSV.

Gráficos, listas e exportações de telemetria abrangem as 10 000 leituras mais recentes que o registo de pacotes guarda para um nó. Além disso, **All** (Todas) indica-o por baixo dos intervalos de tempo.

> 💡 **Sugestão:** onde uma categoria mostra cartões — Environment, Air Quality e Power — toque sem soltar num cartão para copiar o seu valor para a área de transferência. Num ecrã de gráfico, faça pinça para ampliar o eixo do tempo. Uma interrupção numa linha significa que o nó esteve sem sinal mais tempo do que o habitual, e um ponto é uma leitura com interrupção dos dois lados.

## Métricas do ambiente

Dados de sensores ambientais (requer hardware compatível):

| Métrica | Exemplos de sensores |
|--------|-----------------|
| Temperatura | BME280, BME680, SHT31 |
| Humidade | BME280, BME680, SHT31 |
| Pressão atmosférica | BME280, BMP280 |
| Resistência ao gás | BME680 |
| IAQ (qualidade do ar interior) | BME680 |

As métricas ambientais são representadas em gráficos ao longo do tempo, um gráfico por unidade, empilhados: temperatura, humidade, pressão, e cada outra leitura que o nó reporta tem o seu próprio gráfico, com a unidade no eixo Y. A humidade e a humidade do solo vão de 0 a 100%. Uma unidade sem dados não tem gráfico. A resistência ao gás está em kΩ e começa desativada enquanto o nó reporta o IAQ, que é derivado dela. Toque no seu chip para o mostrar.

O índice **IAQ (Qualidade do ar interior)** do BME680 é um único valor de 0–500+ derivado da resistência ao gás, mostrado numa escala de sete faixas. Cada faixa tem uma cor e um rótulo:

| IAQ | Rótulo |
|-----|-------|
| 0–50 | Excelente |
| 51–100 | Bom |
| 101–150 | Ligeiramente poluído |
| 151–200 | Moderadamente poluído |
| 201–250 | Muito poluído |
| 251–350 | Gravemente poluído |
| 351 e acima | Extremamente poluído |

O gráfico do IAQ sombreia estas faixas por trás da linha.

No ecrã de detalhes de um nó, o bloco **IAQ** encabeça as leituras do ambiente. Mostra o valor com o rótulo da faixa, como **120 (Ligeiramente poluído)**, na cor da faixa, com uma barra de gradiente a marcar onde o valor cai na escala. Toque nele para abrir a legenda.

![Legenda do IAQ com as sete faixas e as suas cores](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Dica:** As métricas do ambiente exigem um sensor ligado ao nó remoto. Nem todos os nós reportam dados ambientais. Ver [Telemetria e sensores](telemetry-and-sensors) para a lista completa de sensores suportados.

## Métricas da qualidade do ar

A Qualidade do ar é uma vista de métricas dedicada para nós equipados com um sensor de partículas, de índice de gases ou de CO₂. É **separada da leitura IAQ do BME680** indicada nas Métricas do ambiente — o IAQ é um único índice derivado da resistência ao gás, enquanto a vista da Qualidade do ar representa as medições de partículas, VOC, NOx e CO₂.

Os índices vêm primeiro, depois o CO₂, depois as leituras brutas de partículas: AQI, Índice de VOC, Índice de NOx, CO₂, PM2.5, PM1.0, PM10.

| Métrica | Unidade | Descrição |
|--------|------|-------------|
| AQI | índice EPA | AQI **NowCast** da EPA calculado a partir do histórico recente de PM2.5 do nó, com uma etiqueta de gravidade codificada por cor e uma barra de gradiente. As leituras são médias por hora de relógio, como faz a EPA, e o AQI aparece enquanto 2 das últimas 3 horas de relógio tiverem uma leitura |
| Índice de VOC | 1–500 | Índice de VOC da Sensirion (SGP40, SGP41, SEN5x): **Normal** até 100, **Moderado** até 250, **Elevado** até 400, **Muito elevado** acima disso, com uma barra de gradiente |
| Índice de NOx | 1–500 | Índice de NOx da Sensirion (SGP41, SEN5x): **Normal** até 20, **Moderado** até 150, **Elevado** até 300, **Muito elevado** acima disso, com uma barra de gradiente |
| CO₂ | ppm | Concentração de dióxido de carbono |
| PM2.5 | µg/m³ | Partículas até 2,5 micrómetros |
| PM1.0 | µg/m³ | Partículas até 1,0 micrómetro |
| PM10 | µg/m³ | Partículas até 10 micrómetros |
| Temperatura do CO₂ | °C / °F | Temperatura reportada pelo próprio sensor de CO₂ (por exemplo, SCD4x) |
| Humidade do CO₂ | % | Humidade relativa reportada pelo sensor de CO₂ |

As leituras de CO₂ têm cores conforme a gravidade, para que possa ler a qualidade do ar de relance. O modo escuro usa tons mais claros das mesmas cores:

| Faixa | Intervalo de CO₂ (ppm) | Cor |
|------|-----------------|-------|
| Bom | < 1000 | Verde |
| Abafado | < 2000 | Âmbar |
| Mau | < 5000 | Laranja |
| Perigoso | < 30000 | Vermelho |
| Evacuar | ≥ 30000 | Vermelho-escuro |

![Leituras da qualidade do ar com gravidade do CO₂ codificada por cor](../../assets/screenshots/node-metrics_air_quality.png)

A linha **Métricas da qualidade do ar** aparece sempre no ecrã de detalhes do nó; o seu botão de gráfico surge assim que o nó tiver reportado telemetria da qualidade do ar. A partir da vista da Qualidade do ar pode:

- Escolher um **período** para os gráficos. As leituras de partículas partilham um eixo com escala que mantém visíveis os valores zero, e o CO₂ tem o seu próprio eixo à direita para não achatar as outras.
- Filtre com **chips de métricas** — só são mostradas as métricas que têm dados. Enquanto o registo tiver um AQI, o gráfico começa nos índices e no CO₂, e as leituras de partículas ficam fora do gráfico e das entradas do registo que têm AQI. Com só o AQI, o VOC, o NOx ou o CO₂ no gráfico, as suas faixas de gravidade sombreiam o fundo. Um chip que ligue ou desligue mantém esse estado na próxima vez que abrir a vista; os chips da legenda do gráfico Environment funcionam da mesma forma.
- Tocar no bloco **AQI**, **Índice de VOC** ou **Índice de NOx** no ecrã de detalhes do nó para abrir a sua legenda.
- **Atualizar / pedir** a telemetria mais recente da qualidade do ar.
- **Exportar para CSV** para análise numa folha de cálculo.

Ver [Telemetria e sensores](telemetry-and-sensors) para o hardware de qualidade do ar suportado.

## Qualidade do sinal

Informação de qualidade do sinal de rádio:

| Métrica | Descrição |
|--------|-------------|
| SNR | Relação sinal-ruído (quanto mais alto, melhor) |
| RSSI | Indicador de força do sinal recebido (mais perto de 0 é melhor) |
| Nível de ruído | Ruído de RF de fundo local em dBm (mais negativo é mais silencioso) |

### Referência da qualidade do sinal

A qualidade do sinal é classificada a partir do **SNR relativo ao limiar de desmodulação do predefinido de modem LoRa ativo**, e não a partir de limiares fixos — um dado SNR significa coisas diferentes em predefinidos diferentes (por exemplo, −16 dB é classificado como Bom no Long Fast e como Nenhum no Short Fast). Quando o RSSI e uma leitura do nível de ruído estão ambos disponíveis, a aplicação também classifica a sua diferença em relação ao limite do predefinido e usa a pior classificação. Caso contrário, o RSSI é apenas para visualização. Na tabela, *limite* é o limite de SNR do predefinido.

| Qualidade | Critério |
|---------|----------|
| Bom | SNR acima do limite do predefinido |
| Razoável | menos de 5,5 dB abaixo do limite |
| Mau | 5,5 dB a 7,5 dB abaixo do limite |
| Nenhum | mais de 7,5 dB abaixo do limite |

Ver [Compreender o medidor de sinal](signal-meter) para a explicação completa.

As estatísticas locais do nó ligado também são mostradas em Signal Quality, quando disponíveis. Estes registos incluem o nível de ruído, contadores de tráfego, contadores de retransmissão, número de nós online e tempo de atividade. O gráfico do nível de ruído usa uma linha de referência tracejada em −85 dBm para ajudar a identificar um ambiente de RF congestionado. Onde o SNR está representado, linhas com etiqueta marcam onde começam as classificações Good, Fair e Bad para a sua predefinição LoRa.

- **Pedir** — pedir ao nó ligado um relatório novo de telemetria das Estatísticas locais
- **Limpar** — remover os registos de Estatísticas locais desse nó
- **Guardar** — exportar o histórico visível das Estatísticas locais como CSV

## Métricas de energia

Telemetria de gestão de energia (requer um sensor INA ou hardware compatível):

| Métrica | Descrição |
|--------|-------------|
| Tensão | Leitura de tensão por canal |
| Corrente | Consumo por canal, em miliamperes |

O ecrã de detalhes do nó mostra um cartão para cada canal que reportou dados, até oito, com o nome que deu ao canal ou **Canal** *N*. Um canal que reportou apenas tensão ou apenas corrente mostra só essa leitura. O botão de gráfico da linha **Métricas de energia** abre o ecrã de gráficos. Lista um chip para cada canal que reportou dados, até oito, e representa o que escolher. Use o campo de nome por baixo dos chips para dar ao canal um nome seu, como Solar ou Bateria. A aplicação não calcula uma potência em watts a partir da tensão e da corrente.

## Traceroute

O traceroute mostra o caminho que uma mensagem segue pela mesh:

1. Na secção **Telemetria** do ecrã de detalhes do nó, toque no botão de atualização da linha **Traceroute**. Não pode fazer traceroute ao seu próprio nó. A aplicação envia no máximo um traceroute a cada 10 segundos, para qualquer nó, e **Traçar rota** no menu de toque e manutenção da lista de nós partilha esse tempo de espera.
2. A aplicação envia um pedido de traceroute ao nó alvo. O pedido mostra **A aguardar resposta** no histórico até se resolver.
3. Os resultados mostram cada salto com o seu SNR.

O anel do botão de traceroute mostra os segundos que faltam até ser permitido o próximo pedido, e o **Traçar rota** da lista de nós mostra **Traçar rota em** *N* **s** durante a mesma espera.

### Ler os resultados do traceroute

Um traceroute é uma ida e volta, por isso cada resultado guardado traz um número de saltos em cada direção, **Saltos de ida** e **Saltos de volta**, mais o tempo de **Ida e volta** em segundos. Um resultado marcado como **Direto** chegou ao alvo sem repetidor pelo meio. Toque num resultado para ler a rota rastreada em direção ao destino e a rota rastreada de volta até si, com o SNR de cada salto. Essa vista oferece **Ver no mapa**, que desenha o mesmo caminho, com a rota em direção ao destino a cheio e a rota de volta a tracejado, desde que os nós de início e de destino tenham partilhado uma posição.

Um repetidor que não se registou na rota aparece como **Salto desconhecido**, e um repetidor do qual o seu nó não tem registo aparece como o ID do nó, como `!a1b2c3d4`. Um salto cujo nó foi ouvido pela última vez por MQTT aparece marcado como `(MQTT)`.

O histórico também guarda os traceroutes que esta aplicação não pediu:

- **Observado** marca uma resposta deste nó a um pedido feito noutro sítio, como um iniciado no ecrã do próprio nó. Tem contagens de saltos mas não tempo de ida e volta, e os seus pontos no gráfico são anéis vazios.
- **Traçado por** *nó* marca um traceroute que esse nó fez ao seu. Mostra a rota de entrada com o SNR de cada salto, mas não a rota de volta, nem tempo de ida e volta, nem mapa, e fica fora do gráfico.

Um resultado marcado como **Sem resposta** significa que o alvo não respondeu em dois minutos, ou que a mesh indicou que o pedido não pôde ser entregue. O alvo pode estar fora de alcance, a dormir ou configurado para não responder. Espere que o tempo de espera de 10 segundos passe e tente de novo; se continuar a falhar, envie primeiro uma mensagem direta para confirmar que o nó é alcançável.

Um resultado marcado como **Limite de pedidos** significa que o seu nó recusou o pedido porque envia um traceroute de 10 em 10 segundos. Espere pelo tempo de espera e tente de novo.

## Histórico de posições

O botão de gráfico da linha **Posição** abre o histórico de posições do nó: o seu trajeto num mapa, e uma lista de cada relatório de posição com latitude, longitude, satélites visíveis, altitude, velocidade, rumo e data e hora. A partir da barra superior pode:

- **Exportar GPX** para guardar o trajeto como ficheiro GPX. Os relatórios sem fixação de GPS ficam de fora.
- Guardar a lista como CSV.
- **Limpar** o trajeto registado, após confirmação. Não pode ser desfeito.
- Pedir a um nó remoto uma posição nova.

## Informação de vizinhos

Mostra quais os nós que um determinado nó consegue ouvir diretamente, útil para perceber a topologia da mesh. A linha **Informação de vizinhos** aparece assim que a lista de vizinhos desse nó chegou à aplicação, ou enquanto o módulo estiver ligado no seu nó ligado. O seu registo representa o número de vizinhos e o SNR médio de cada relatório, e lista cada relatório e cada pedido que não obteve resposta. Ver [Descoberta local da rede mesh](discovery#informação-de-vizinhos) para ativar o módulo.

## Métricas do anfitrião

Os nós que executam o MT_SW num anfitrião Linux, como um Raspberry Pi, reportam o estado do próprio anfitrião — memória livre, espaço livre em disco, médias de carga a um, cinco e quinze minutos, e há quanto tempo o anfitrião está ligado. Uma barra de carga fica cheia com uma carga de 1,00. A linha **Host Metrics** aparece sempre na lista; o botão do gráfico surge quando o nó as tiver reportado.

## Métricas PAX

Um nó com o módulo contador PAX reporta quantos dispositivos Wi-Fi e Bluetooth viu por perto, como estimativa do tamanho de uma multidão, e representa as duas contagens ao lado do seu total. A linha **Métricas PAX** aparece sempre; o seu botão de gráfico surge assim que as tiver reportado. As contagens são de dispositivos, não de pessoas.

## Temas relacionados

- [Nós](nodes) — lista de nós, filtragem e ordenação
- [Telemetria e sensores](telemetry-and-sensors) — sensores suportados e configuração
- [Medidor de sinal](signal-meter) — como a qualidade do sinal é calculada a partir do SNR e do RSSI
- [Descoberta local da rede mesh](discovery) — detalhes do traceroute e informação de vizinhos
- [Unidades e idioma](units-and-locale) — formatos de apresentação de temperatura, distância e velocidade
