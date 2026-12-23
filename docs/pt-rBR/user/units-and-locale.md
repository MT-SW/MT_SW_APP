---
title: Unidades, medidas e região
parent: Guia do usuário
nav_order: 16
last_updated: 2026-10-21
description: Como o aplicativo formata temperatura, distância, velocidade e outras medidas de acordo com a região do seu dispositivo.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Unidades, medidas e região

O aplicativo MT_SW exibe automaticamente temperaturas, distâncias, velocidades e horários nas unidades que o seu dispositivo está configurado para usar. Se as configurações do seu dispositivo não conseguirem expressar as unidades que você quer, uma configuração **Unidades** dentro do aplicativo as substitui.

## Como funciona

Os nós da malha sempre transmitem os dados em **unidades métricas** (metros, °C, m/s, hPa etc.). Quando o aplicativo recebe esses dados, ele converte e exibe os valores no sistema de unidades que a região do seu dispositivo especifica.

No Android, suas preferências de medidas são determinadas pelas configurações de **Idioma e região** do sistema. No computador (JVM), o aplicativo usa o `Locale` padrão da JVM.

As unidades seguem a **região** do seu dispositivo, não o idioma de exibição. Idiomas genéricos — como **Inglês** na configuração de idioma do próprio aplicativo ou no idioma por aplicativo do Android — mantêm a região que o seu dispositivo está configurado para usar. Uma opção que nomeia uma região própria, como **Inglês (Canadá)**, substitui essa região e traz as unidades dela. No Android 16+, a preferência do sistema **Sistema de medidas** substitui a região para distância, velocidade e as outras medidas — mas não para a temperatura, que continua seguindo a região.

> 💡 **Dica:** por padrão não há nada para configurar — altere as preferências de medida do sistema e todas as telas do MT_SW se atualizam automaticamente. Se o seu dispositivo não oferecer uma configuração de região ou de medidas que funcione (alguns modelos de fabricantes não oferecem), defina **Configurações → Unidades** no aplicativo.

## A tela do próprio nó é separada

**Configurações → Configuração do dispositivo → Tela → Unidades de exibição** configura a tela do nó, não o aplicativo. A configuração **Relógio de 12 horas** também faz isso, e ambas valem somente para a tela do nó. A temperatura nessa tela tem uma configuração própria, **Exibir em Fahrenheit**, no módulo de Telemetria do nó. Veja a [referência do módulo de Telemetria](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) em meshtastic.org.

Se a lista de nós mostrar milhas enquanto a tela do nó mostrar quilômetros, este é o motivo: as duas são definidas em lugares diferentes. Alterar a configuração do nó nunca muda o que o aplicativo exibe. Veja o guia [Configuração de tela](https://meshtastic.org/docs/configuration/radio/display) em meshtastic.org para as opções do lado do dispositivo.

## Temperatura

Os valores de temperatura dos sensores ambientais são transmitidos em **°C** e exibidos de acordo com a preferência de unidade de temperatura do seu dispositivo.

![Métricas ambientais com temperatura](../../assets/screenshots/nodes_environment_metrics.png)

| Sua configuração | Você vê |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Isso afeta todas as exibições de temperatura no aplicativo: telemetria ambiental do nó, temperatura do solo, ponto de orvalho e os eixos dos gráficos de telemetria.

A temperatura segue a **preferência de temperatura** da região, independentemente do sistema de distância. Regiões que misturam sistemas funcionam corretamente — um celular do Reino Unido mostra milhas para distância, mas **°C** para temperatura. No Android 14+, a preferência regional **Temperatura** (Configurações → Sistema → Idiomas → Preferências regionais) substitui o padrão da região.

## Distância e altitude

As distâncias entre nós e as altitudes de GPS são transmitidas em **metros** e automaticamente ajustadas e convertidas.

![Exibição de informações de distância](../../assets/screenshots/nodes_distance_info.png)

| Sua configuração | Distância curta | Distância longa | Altitude |
|---|---|---|---|
| Métrico | 350 m | 2,5 km | 1.200 m |
| Imperial (EUA) | 1.148 ft | 1,6 mi | 3.937 ft |

O aplicativo usa escala natural: distâncias curtas ficam em metros ou pés, enquanto distâncias maiores mudam automaticamente para quilômetros ou milhas.

### Onde isso aparece

- **Lista de nós** — distância e rumo até cada nó
- **Detalhes do nó** — altitude, distância da sua posição
- **Mapa** — distâncias de waypoints, distâncias dos saltos de traceroute
- **Bússola** — distância até o nó selecionado

## Velocidade

A velocidade de deslocamento pelo GPS é exibida na unidade de velocidade preferida da sua região.

| Sua configuração | Você vê |
|---|---|
| Métrico | 12 km/h |
| Imperial (EUA) | 7 mph |

## Vento

A velocidade do vento, a rajada e a calmaria são transmitidas pelo sensor em **m/s** e convertidas para exibição — o aplicativo mostra a unidade que as previsões do tempo usam na sua região, e não a unidade bruta do sensor.

| Sua configuração | Você vê |
|---|---|
| Métrico | 18,0 km/h |
| Imperial (EUA) | 11,2 mph |

As três aparecem na mesma unidade em todos os lugares onde são exibidas: na seção de ambiente dos Detalhes do nó, no registro de telemetria ambiental e nos gráficos.

## Peso

As leituras de uma balança conectada são transmitidas em **kg** e convertidas para exibição.

| Sua configuração | Você vê |
|---|---|
| Métrico | 1,50 kg |
| Imperial (EUA) | 3,31 lb |

## Chuva

As medições de chuva (totais de 1 hora e de 24 horas) são transmitidas em **mm** e convertidas para exibição.

| Sua configuração | Você vê |
|---|---|
| Métrico | 12,0 mm |
| Imperial (EUA) | 0,47 in |

## Unidades que nunca mudam

Algumas unidades são padrões internacionais e são exibidas sempre do mesmo jeito, independentemente da região:

| Medida | Unidade | Motivo |
|---|---|---|
| Pressão barométrica | hPa | Padrão meteorológico internacional |
| Direção / rumo | ° (graus) | Convenção universal de navegação |
| Radiação | µR/h | Unidade padrão de dosimetria |
| Coordenadas GPS | graus decimais | Padrão geográfico universal |
| Umidade, bateria, umidade do solo | % | Universal |
| Tamanhos de dados e taxas de transferência | B, kB, MB, GB (decimal: 1 MB são 1.000.000 bytes) | Coincide com os valores de armazenamento que o Android mostra; o número em si segue a formatação da região |

## Data e hora

Todos os horários no aplicativo — última vez ouvido, horários das mensagens, registros de telemetria, eixos dos gráficos — seguem as preferências de data e hora do seu dispositivo.

| Configuração | O que controla | Exemplo |
|---|---|---|
| **Formato de 24 horas** | Formato do relógio | 14:30 ou 2:30 PM |
| **Formato de data** | Ordem da data | 09/05/2026 ou 05/09/2026 |

O aplicativo também usa **tempo relativo** onde faz sentido — por exemplo, "há 5 min" ou "há 2 horas" na lista de nós — que é traduzido automaticamente para o idioma do seu dispositivo.

## Alterando o sistema de medidas

Por padrão, o aplicativo segue o seu dispositivo, e o sistema de medidas (métrico ou imperial) está ligado à configuração de região:

1. Abra **Configurações do Android → Sistema → Idioma e região**
2. Altere a sua **Região**
3. Volte ao MT_SW — os valores são atualizados imediatamente

No Android 16+, a preferência do sistema **Sistema de medidas** substitui a região para distância, velocidade e as outras medidas — mas não para a temperatura. A temperatura é resolvida separadamente, e no Android 14+ você a substitui sozinho em **Preferências regionais → Temperatura**.

Nem todas as regiões em inglês são totalmente métricas. **Inglês (Reino Unido)** usa milhas e pés para distância, então a lista de nós mostra milhas e altitude em pés. Para distâncias métricas, defina a configuração **Unidades** do aplicativo como Métrico (veja [Substituindo as unidades no aplicativo](#substituindo-as-unidades-no-aplicativo)), ou escolha uma região totalmente métrica, como Inglês (Canadá), Inglês (Irlanda) ou Inglês (Nova Zelândia).

Alguns celulares não oferecem o menu **Preferências regionais** e listam apenas Inglês (Estados Unidos). Nesses dispositivos, use a configuração **Unidades** do aplicativo (veja [Substituindo as unidades no aplicativo](#substituindo-as-unidades-no-aplicativo)).

### Substituindo as unidades no aplicativo

Nem todo dispositivo consegue expressar todas as preferências — algumas versões de fabricantes não trazem preferências regionais nenhuma, algumas oferecem apenas uma variante do inglês,
e as regiões do Reino Unido usam unidades imperiais para distância mesmo que você prefira ler a altitude em
metros. Para esses casos, o aplicativo tem sua própria chave:

1. No MT_SW, abra **Configurações → Unidades**
2. Escolha **Padrão do sistema**, **Métrico** ou **Imperial**
3. Todas as telas são atualizadas imediatamente — sem precisar reiniciar

**Padrão do sistema** segue as configurações de região e de medidas do seu celular ou computador. Forçar **Métrico** ou **Imperial** se aplica a tudo,
inclusive à temperatura (métrico → °C, imperial → °F), mesmo quando as preferências regionais do sistema dizem outra coisa.
A configuração existe tanto no Android quanto no computador.

## Tópicos relacionados

- [Métricas do nó](node-metrics) — onde a temperatura, a distância e os valores dos sensores são exibidos
- [Telemetria e sensores](telemetry-and-sensors) — os sensores que produzem essas medidas
- [Medidas e formatação](../developer/measurement) — referência para desenvolvedores sobre os utilitários de formatação
- [Configurações — Rádio e usuário](settings-radio-user) — a configuração de Tela que define as unidades na tela do próprio nó
- [Configuração de tela](https://meshtastic.org/docs/configuration/radio/display) — unidades, relógio e opções de bússola da tela do próprio nó, em meshtastic.org
