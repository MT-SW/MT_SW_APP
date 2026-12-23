---
title: Como funciona o medidor de sinal do MT_SW
parent: Guia do utilizador
nav_order: 15
last_updated: 2026-10-21
description: Como o medidor de sinal avalia a qualidade a partir da SNR em relação ao preset do modem LoRa — espectro expandido, presets e o que as barras significam realmente.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Como funciona o medidor de sinal do MT_SW

O medidor de sinal — as barras ou a cor de estado ao lado de um nó — é calculado de forma diferente das barras de um telemóvel ou de um router Wi-Fi. Esta página explica o que mede e porque a mesma leitura pode significar outra coisa noutro preset.

## RSSI e SNR

Sempre que o rádio LoRa recebe uma mensagem, reporta duas medições:

- **RSSI (Received Signal Strength Indicator)** — a potência bruta que chega à antena.
- **SNR (Signal-to-Noise Ratio)** — quanto o sinal se eleva acima do ruído de fundo.

> 💡 **Dica:** Pense no RSSI como o volume com que um amigo fala e na SNR como a facilidade com que consegue distinguir a voz dele do ruído da sala. Um amigo a gritar num concerto de rock pode ser alto (RSSI elevado) mas incompreensível (SNR má), enquanto um sussurro numa biblioteca silenciosa é fraco (RSSI baixo) mas perfeitamente claro (SNR ótima).

## Descodificar abaixo do nível de ruído

Os rádios normais, como o FM ou o Wi-Fi, perdem o sinal para a estática quando o ruído de fundo é mais forte do que ele (uma SNR negativa). A modulação de espectro expandido do LoRa permite ao rádio extrair um sinal do ruído mesmo quando este é mais forte, por isso valores de SNR negativos são comuns e esperados no LoRa — por exemplo, −10 dB significa que o sinal está 10 decibéis abaixo do ruído de fundo.

Cada preset de modem tem um limite de SNR: a SNR mais baixa à qual esse preset ainda consegue descodificar uma mensagem. Os presets mais lentos toleram um sinal mais fraco e mais ruidoso (um limite mais negativo, maior alcance); os presets mais rápidos precisam de um sinal mais forte (um limite menos negativo, alcance mais curto).

## Avaliar a qualidade do sinal

A aplicação avalia a qualidade do sinal (Nenhum, Mau, Razoável ou Bom) a partir da SNR em relação ao limite de SNR do preset ativo. Quando estão disponíveis tanto o RSSI como uma leitura do ruído de fundo, avalia também a diferença entre eles em relação a esse limite e usa a avaliação pior. Caso contrário, usa apenas a SNR.

Com uma configuração LoRa manual (sem preset), o limiar vem do fator de dispersão (SF) dessa configuração, tal como para o preset com o mesmo SF. As bandas narrow e lite têm limites próprios (narrow de -3/-7/-12 dB com SF7, lite de -5/-10/-15 dB com SF9), reduzidos em 2,5 dB por cada SF mais alto.

Como a avaliação é relativa ao preset, a mesma SNR tem avaliações diferentes em presets diferentes. Uma SNR de −16 dB é avaliada como Bom no Long Fast (limite de SNR −17,5 dB), mas como Nenhum no Short Fast (limite de SNR −7,5 dB). Seja `limit` o limite de SNR do preset ativo:

| Nível | Barras | Critério | Significado |
|-------|--------|----------|---------|
| Bom | Cheio | SNR acima de `limit` | Confortavelmente acima do limiar de desmodulação — uma ligação saudável. |
| Razoável | 3 | menos de 5,5 dB abaixo de `limit` | Descodificável, mas a aproximar-se do limiar. |
| Mau | 2 | de 5,5 dB a 7,5 dB abaixo de `limit` | No limite do que o preset consegue recuperar. |
| Nenhum | 1 | mais de 7,5 dB abaixo de `limit` | Muito abaixo do limiar do preset; é provável que se percam mais pacotes deste nó. |

O ícone nunca fica em branco, por isso conte as barras com atenção: uma única barra significa Nenhum, não uma ligação fraca mas utilizável, e Bom é uma cunha cheia e não um conjunto de barras. Um ícone cinzento de três barras com a indicação Desconhecido é outro estado — o pacote não trazia nenhuma medição de SNR, o que não é o mesmo que medir e encontrar um valor demasiado fraco.

> ℹ️ **Nota:** As cores da SNR no traceroute e na informação de vizinhos também usam os limites do preset ativo. O texto do RSSI tem cores de intensidade próprias: verde acima de −115 dBm, amarelo acima de −120 dBm, laranja acima de −126 dBm, e vermelho em −126 dBm ou abaixo.

## Diagnosticar interferências locais

Um RSSI excelente combinado com uma avaliação de uma ou duas barras (Nenhum ou Mau) aponta para interferência local, não para distância. Uma fonte de alimentação barata, um computador ruidoso ou um transmissor próximo podem criar estática suficiente para abafar um sinal normalmente forte.

## Onde aparece a informação de sinal

Na aplicação, a informação de sinal aparece em vários sítios:

- **Lista de nós** — um ícone de barras de sinal, mostrado apenas para os nós que o seu nó ouviu diretamente por LoRa. Um nó alcançado através de um retransmissor mostra antes o número de saltos, porque a SNR medida pelo seu nó descreve o último salto, não o caminho completo
- **Detalhes do nó** — SNR, RSSI e a palavra de qualidade no cartão **Detalhes**, no topo do ecrã
- **Traceroute** — qualidade do sinal por salto para cada nó retransmissor
- **Qualidade do sinal** — dados históricos de SNR e RSSI nos gráficos de métricas

![Entrada na lista de nós com uma avaliação de sinal Bom: SNR de 12,5 dB, RSSI de −42 dBm e o ícone verde de intensidade do sinal](../../assets/screenshots/nodes_signal_info.png)

## Temas relacionados

- [Nós](nodes) — onde aparecem as barras de sinal na lista de nós
- [Métricas do nó](node-metrics) — histórico de SNR/RSSI e referência de qualidade do sinal por nó
- [Definições — Rádio e utilizador](settings-radio-user) — presets do modem e os respetivos limites de SNR
