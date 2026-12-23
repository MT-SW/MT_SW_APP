---
title: Unidades, medidas e região
parent: Guia do utilizador
nav_order: 16
last_updated: 2026-10-21
description: Como a aplicação formata a temperatura, a distância, a velocidade e outras medidas, de acordo com a região do seu dispositivo.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Unidades, medidas e região

A aplicação MT_SW mostra automaticamente as temperaturas, distâncias, velocidades e horas nas unidades configuradas no seu dispositivo. Se as definições do dispositivo não conseguirem expressar as unidades que deseja, uma definição **Unidades** na própria aplicação substitui-as.

## Como funciona

Os nós da mesh transmitem sempre os dados em **unidades métricas** (metros, °C, m/s, hPa, etc.). Quando a aplicação recebe estes dados, converte-os e mostra os valores no sistema de unidades que a região do seu dispositivo especifica.

No Android, as preferências de medida são determinadas pelas definições do sistema **Idioma e região**. No computador (JVM), a aplicação usa o `Locale` predefinido da JVM.

As unidades seguem a **região** do seu dispositivo, não o idioma de apresentação. Idiomas genéricos — como o **Inglês** na definição de idioma da própria aplicação ou no idioma por aplicação do Android — mantêm a região configurada no dispositivo. Uma escolha que indica uma região própria, como **Inglês (Canadá)**, substitui-a e traz consigo as unidades dessa região. No Android 16+, a preferência de sistema **Sistema de medida** substitui a região para a distância, a velocidade e as outras medidas — mas não para a temperatura, que continua a seguir a região.

> 💡 **Dica:** Por omissão, não há nada a configurar — altere as preferências de medida do sistema e todos os ecrãs do MT_SW se atualizam automaticamente. Se o seu dispositivo não oferecer nenhuma definição de região ou de medida que funcione (algumas versões dos fabricantes não o fazem), defina **Definições → Unidades** na aplicação.

## O ecrã do próprio nó é separado

**Definições → Configuração do dispositivo → Ecrã → Unidades do ecrã** configura o ecrã do nó, não a aplicação. A definição **Relógio de 12 horas** também faz isso, e ambas se aplicam apenas ao ecrã do nó. A temperatura nesse ecrã tem a sua própria definição, **Mostrar em Fahrenheit**, no módulo de Telemetria do nó. Veja a [referência do módulo de Telemetria](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) em meshtastic.org.

Se a lista de nós mostrar milhas enquanto o ecrã do nó mostra quilómetros, é por isto: as duas coisas são definidas em sítios diferentes. Alterar a definição do nó nunca altera o que a aplicação mostra. Veja o guia [Configuração do ecrã](https://meshtastic.org/docs/configuration/radio/display) em meshtastic.org para as opções do lado do dispositivo.

## Temperatura

Os valores de temperatura dos sensores ambientais são transmitidos em **°C** e mostrados de acordo com a preferência de unidade de temperatura do seu dispositivo.

![Métricas ambientais com temperatura](../../assets/screenshots/nodes_environment_metrics.png)

| A sua definição | Vê |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Isto afeta todas as indicações de temperatura da aplicação: a telemetria ambiental do nó, a temperatura do solo, o ponto de orvalho e os eixos dos gráficos de telemetria.

A temperatura segue a **preferência de temperatura** da região, independentemente do sistema de distâncias. As regiões que misturam sistemas funcionam corretamente — um telemóvel do Reino Unido mostra milhas para a distância, mas **°C** para a temperatura. No Android 14+, a preferência regional **Temperatura** (Definições → Sistema → Idiomas → Preferências regionais) substitui a predefinição da região.

## Distância e altitude

As distâncias entre nós e as altitudes GPS são transmitidas em **metros** e são automaticamente escaladas e convertidas.

![Visualização de informação de distância](../../assets/screenshots/nodes_distance_info.png)

| A sua definição | Distância pequena | Distância grande | Altitude |
|---|---|---|---|
| Métrico | 350 m | 2,5 km | 1.200 m |
| Imperial (EUA) | 1.148 ft | 1,6 mi | 3.937 ft |

A aplicação usa uma escala natural: as distâncias curtas ficam em metros ou pés, enquanto as distâncias mais longas passam automaticamente a quilómetros ou milhas.

### Onde aparecem

- **Lista de nós** — distância e rumo até cada nó
- **Detalhes do nó** — altitude, distância à sua posição
- **Mapa** — distâncias de waypoints, distâncias dos saltos de traceroute
- **Bússola** — distância até ao nó selecionado

## Velocidade

A velocidade GPS sobre o solo é mostrada na unidade de velocidade preferida da sua região.

| A sua definição | Vê |
|---|---|
| Métrico | 12 km/h |
| Imperial (EUA) | 7 mph |

## Vento

A velocidade do vento, a rajada e a calmaria são transmitidas pelo sensor em **m/s** e convertidas para apresentação — a aplicação mostra a unidade que as previsões do tempo usam na sua região, não a unidade bruta do sensor.

| A sua definição | Vê |
|---|---|
| Métrico | 18,0 km/h |
| Imperial (EUA) | 11,2 mph |

As três leituras usam sempre a mesma unidade onde quer que apareçam: na secção de ambiente do Detalhe do nó, no registo de Telemetria ambiental e nos gráficos.

## Peso

As leituras de uma balança ligada são transmitidas em **kg** e convertidas para apresentação.

| A sua definição | Vê |
|---|---|
| Métrico | 1,50 kg |
| Imperial (EUA) | 3,31 lb |

## Precipitação

As medições de precipitação (totais de 1 hora e de 24 horas) são transmitidas em **mm** e convertidas para apresentação.

| A sua definição | Vê |
|---|---|
| Métrico | 12,0 mm |
| Imperial (EUA) | 0,47 in |

## Unidades que nunca mudam

Algumas unidades são padrões internacionais e são apresentadas da mesma forma, seja qual for a região:

| Medida | Unidade | Porquê |
|---|---|---|
| Pressão atmosférica | hPa | Padrão meteorológico internacional |
| Rumo / orientação | ° (graus) | Convenção universal de navegação |
| Radiação | µR/h | Unidade padrão de dosimetria |
| Coordenadas GPS | graus decimais | Padrão geográfico universal |
| Humidade, bateria, humidade do solo | % | Universal |
| Tamanhos de dados e taxas de transferência | B, kB, MB, GB (decimal: 1 MB são 1.000.000 bytes) | Corresponde aos valores de armazenamento que o Android mostra; o número em si segue a formatação numérica da sua região |

## Data e hora

Todas as indicações de hora na aplicação — última vez ouvido, horas das mensagens, registos de telemetria, eixos dos gráficos — seguem as preferências de data e hora do seu dispositivo.

| Definição | O que controla | Exemplo |
|---|---|---|
| **Formato de 24 horas** | Formato da hora | 14:30 ou 2:30 PM |
| **Formato de data** | Ordem da data | 09/05/2026 ou 05/09/2026 |

A aplicação também usa a **hora relativa** onde faz sentido — por exemplo, «há 5 min» ou «há 2 horas» na lista de nós — que é automaticamente localizada para o idioma do seu dispositivo.

## Alterar o sistema de medidas

Por omissão, a aplicação segue o seu dispositivo, e o sistema de medidas (métrico ou imperial) fica ligado à definição de região:

1. Abra **Definições do Android → Sistema → Idioma e região**
2. Altere a sua **Região**
3. Volte ao MT_SW — os valores atualizam-se de imediato

No Android 16+, a preferência de sistema **Sistema de medida** substitui a região para a distância, a velocidade e as outras medidas — mas não para a temperatura. A temperatura é resolvida em separado e, no Android 14+, pode substituí-la sozinha em **Preferências regionais → Temperatura**.

Nem todas as regiões de inglês são totalmente métricas. **Inglês (Reino Unido)** usa milhas e pés para a distância, por isso a lista de nós mostra milhas e a altitude em pés. Para distâncias métricas, defina a definição **Unidades** da aplicação para Métrico (veja [Substituir as unidades na aplicação](#substituir-as-unidades-na-aplicação)), ou escolha uma região totalmente métrica, como Inglês (Canadá), Inglês (Irlanda) ou Inglês (Nova Zelândia).

Alguns telemóveis não oferecem o menu **Preferências regionais** e listam apenas Inglês (Estados Unidos). Nesses dispositivos, use a definição **Unidades** da aplicação (veja [Substituir as unidades na aplicação](#substituir-as-unidades-na-aplicação)).

### Substituir as unidades na aplicação

Nem todos os dispositivos conseguem expressar todas as preferências — algumas versões dos fabricantes não trazem nenhuma preferência regional, alguns oferecem apenas uma variante de inglês,
e as regiões do Reino Unido usam imperial para a distância, mesmo que prefira ler a altitude em metros.
Para esses casos, a aplicação tem o seu próprio seletor:

1. No MT_SW, abra **Definições → Unidades**
2. Escolha **Predefinição do sistema**, **Métrico** ou **Imperial**
3. Todos os ecrãs se atualizam de imediato — sem necessidade de reiniciar

**Predefinição do sistema** segue as definições de região e de medidas do seu telemóvel ou computador. Forçar **Métrico** ou **Imperial** aplica-se a tudo, incluindo a temperatura (métrico → °C, imperial → °F),
mesmo onde as preferências regionais do sistema digam outra coisa.
A definição existe tanto no Android como no computador.

## Temas relacionados

- [Métricas do nó](node-metrics) — onde são mostradas a temperatura, a distância e os valores dos sensores
- [Telemetria e sensores](telemetry-and-sensors) — os sensores que produzem estas medidas
- [Medidas e formatação](../developer/measurement) — referência para programadores sobre os utilitários de formatação
- [Definições — Rádio e utilizador](settings-radio-user) — a configuração de ecrã que define as unidades no ecrã do próprio nó
- [Configuração do ecrã](https://meshtastic.org/docs/configuration/radio/display) — unidades, relógio e opções de bússola para o ecrã do próprio nó, em meshtastic.org
