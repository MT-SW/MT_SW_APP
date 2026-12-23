---
title: Como funciona o medidor de sinal do MT_SW
parent: Guia do usuário
nav_order: 15
last_updated: 2026-10-21
description: Como o medidor de sinal avalia a qualidade a partir do SNR em relação à predefinição do modem LoRa — espectro espalhado, predefinições e o que as barras realmente significam.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Como funciona o medidor de sinal do MT_SW

O medidor de sinal — as barras ou a cor de estado ao lado de um nó — é calculado de forma diferente das barras de um celular ou de um roteador Wi-Fi. Esta página explica o que ele mede e por que a mesma leitura pode significar outra coisa em outra predefinição.

## RSSI e SNR

Cada vez que o rádio LoRa recebe uma mensagem, ele informa duas medições:

- **RSSI (Indicador de Intensidade de Sinal Recebido)** — a potência bruta que chega à antena.
- **SNR (Relação Sinal-Ruído)** — quanto o sinal está acima do ruído de fundo.

> 💡 **Dica:** pense no RSSI como o volume de um amigo que fala, e no SNR como a facilidade de distinguir a voz dele no ruído da sala. Um amigo gritando em um show de rock pode ser alto (RSSI alto) e ainda assim incompreensível (SNR ruim), enquanto um sussurro em uma biblioteca silenciosa é fraco (RSSI baixo) e ainda assim perfeitamente claro (SNR ótimo).

## Decodificando abaixo do piso de ruído

Rádios comuns, como FM ou Wi-Fi, perdem o sinal para a estática quando o ruído de fundo fica mais forte que ele (um SNR negativo). A modulação de espectro espalhado do LoRa permite que o rádio tire um sinal do ruído mesmo quando o ruído é mais forte, então valores de SNR negativos são comuns e esperados no LoRa — por exemplo, −10 dB significa que o sinal é 10 decibéis mais fraco que o ruído de fundo.

Cada predefinição de modem tem um limite de SNR: o menor SNR em que aquela predefinição ainda consegue decodificar uma mensagem. Predefinições mais lentas toleram um sinal mais fraco e mais ruidoso (um limite mais negativo, alcance maior); predefinições mais rápidas precisam de um sinal mais forte (um limite menos negativo, alcance menor).

## Avaliando a qualidade do sinal

O aplicativo avalia a qualidade do sinal (Nenhum, Ruim, Razoável ou Bom) a partir do SNR em relação ao limite de SNR da predefinição ativa. Quando o RSSI e uma leitura do piso de ruído estão ambos disponíveis, ele também avalia a diferença entre os dois em relação a esse limite e usa a pior avaliação. Caso contrário, usa somente o SNR.

Com uma configuração manual de LoRa (sem predefinição), o piso vem do fator de espalhamento (SF) dessa configuração, da mesma forma que para a predefinição com o mesmo SF. As faixas estreita e lite têm limites próprios (a estreita de -3/-7/-12 dB em SF7, a lite de -5/-10/-15 dB em SF9), reduzidos em 2,5 dB para cada SF mais alto.

Como a avaliação é relativa à predefinição, o mesmo SNR é avaliado de forma diferente em predefinições diferentes. Um SNR de −16 dB é avaliado como Bom em Long Fast (limite de SNR −17,5 dB), mas como Nenhum em Short Fast (limite de SNR −7,5 dB). Seja `limite` o limite de SNR da predefinição ativa:

| Nível | Barras | Critério | Significado |
|-------|---------|----------|-------------|
| Bom | Cheio | SNR acima de `limite` | Bem acima do piso de demodulação — uma conexão saudável. |
| Razoável | 3 | menos de 5,5 dB abaixo de `limite` | Decodificável, mas se aproximando do piso. |
| Ruim | 2 | de 5,5 dB a 7,5 dB abaixo de `limite` | No limite do que a predefinição consegue recuperar. |
| Nenhum | 1 | mais de 7,5 dB abaixo de `limite` | Muito abaixo do piso da predefinição; novos pacotes deste nó provavelmente se perderão. |

O ícone nunca fica em branco, então conte as barras com atenção: uma única barra significa Nenhum, não um enlace fraco mas utilizável, e Bom é uma cunha cheia em vez de um conjunto de barras. Um ícone cinza de três barras com o rótulo Desconhecido é outro estado — o pacote não trazia nenhuma medição de SNR, o que não é a mesma coisa que medir e encontrar um valor fraco demais.

> ℹ️ **Nota:** as cores de SNR do traceroute e das informações de vizinhos também usam os limites da predefinição ativa. O texto do RSSI tem cores de intensidade próprias: verde acima de −115 dBm, amarelo acima de −120 dBm, laranja acima de −126 dBm, e vermelho em −126 dBm ou abaixo.

## Diagnosticando interferência local

Um RSSI ótimo combinado com uma avaliação de uma ou duas barras (Nenhum ou Ruim) aponta para interferência local, e não para distância. Uma fonte de alimentação barata, um computador barulhento ou um transmissor próximo podem gerar estática suficiente para abafar um sinal normalmente forte.

## Onde as informações de sinal aparecem

No aplicativo, os dados de sinal aparecem em vários lugares:

- **Lista de nós** — um ícone de barras de sinal, mostrado somente para os nós que o seu nó ouviu diretamente por LoRa. Um nó alcançado por meio de um retransmissor mostra o número de saltos, porque o SNR medido pelo seu nó descreve o último salto, e não o caminho inteiro
- **Detalhes do nó** — SNR, RSSI e a palavra de qualidade no cartão **Detalhes** no topo da tela
- **Traceroute** — qualidade do sinal de cada salto, para cada nó retransmissor
- **Qualidade do sinal** — dados históricos de SNR e RSSI nos gráficos de métricas

![Entrada na lista de nós com avaliação de sinal Bom: SNR de 12,5 dB, RSSI de −42 dBm e o ícone verde de intensidade de sinal](../../assets/screenshots/nodes_signal_info.png)

## Tópicos relacionados

- [Nós](nodes) — onde as barras de sinal aparecem na lista de nós
- [Métricas do nó](node-metrics) — histórico de SNR/RSSI e a referência de qualidade do sinal por nó
- [Configurações — Rádio e usuário](settings-radio-user) — predefinições de modem e seus limites de SNR
