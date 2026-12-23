---
title: Descoberta local da rede mesh
parent: Guia do utilizador
nav_order: 12
last_updated: 2026-11-20
description: Explore a sua rede mesh — o analisador de descoberta local, os caminhos do traceroute, os mapas de vizinhos e as ferramentas de descoberta de nós.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Descoberta local da rede mesh

As ferramentas de descoberta ajudam a perceber **como** a sua rede mesh está ligada — que nós se ouvem uns aos outros, que caminhos seguem as mensagens e onde existem estrangulamentos ou ligações fracas.

A aplicação oferece duas abordagens complementares:

- **Descoberta local da rede mesh (Analisador)** — um modo automático que faz o seu nó ligado percorrer diferentes predefinidos LoRa, escuta em cada um e classifica qual tem melhor desempenho na sua localização.
- **Exploração manual** — traceroute, Informação de vizinhos e a lista de nós, que pode usar a qualquer momento para investigar caminhos específicos e a topologia.

## Descoberta local da rede mesh (Analisador)

A descoberta local da rede mesh é um modo de análise dedicado que ajuda a encontrar o melhor predefinido de modem LoRa para a sua localização e a ver que nós estão ativos em cada predefinido. Faz o seu nó ligado percorrer um ou mais predefinidos que escolher, fica em cada um durante um tempo definido — escuta para recolher pacotes — e depois analisa e classifica os resultados.

Ligue o seu nó e abra **Definições → Avançado → Descoberta local da rede mesh**. No Android, a secção **Avançado** só aparece para um nó ligado localmente, nunca através da administração remota, e fica acinzentada até a aplicação terminar de ler a configuração do nó. Num dispositivo gerido, as suas entradas ficam desativadas, exceto o **Painel de depuração**, que lê registos locais da aplicação e continua disponível. No computador, a descoberta local da rede mesh tem a sua própria entrada no ecrã Definições, sem esta restrição.

A descoberta altera as definições LoRa do seu nó enquanto analisa e depois restaura a sua configuração original quando termina.

Cada predefinido é analisado na rede mesh pública: o slot de frequência predefinido para esse predefinido, descodificado com o canal público predefinido. Se o seu nó usar um slot de frequência personalizado, a análise usa o slot predefinido e volta a colocar o seu slot quando termina. Se o seu canal principal tiver um nome ou uma chave personalizados, a análise muda-o para o canal público predefinido antes da primeira mudança de predefinido e restaura o seu canal quando a análise termina, seja por conclusão, por paragem ou por falha. As mudanças de canal não reiniciam o nó, por isso isto acontece de imediato no início e no fim da análise.

### Preparar uma análise

Antes de começar, configure estes controlos:

| Controlo | Descrição |
|---------|-----------|
| **Predefinidos LoRa** | Escolha um ou mais predefinidos para analisar. A descoberta fica em cada predefinido escolhido, por ordem. |
| **Tempo de escuta** | Tempo de escuta em cada predefinido. Escolha entre 1, 5, 15, 30, 45, 60, 90, 120 ou 180 minutos. Tempos mais longos recolhem mais pacotes e dão uma imagem mais clara, mas demoram mais. |
| **Manter o ecrã ativo** | Mantém o ecrã ligado durante a análise. A própria análise mantém o CPU acordado durante toda a execução e mostra a notificação **A analisar predefinidos LoRa…**, por isso continua a recolher com o ecrã desligado ou a aplicação em segundo plano. |

O botão **Iniciar análise** fica desativado — com a explicação do motivo — até a análise poder correr. Motivos comuns para estar desativado:

- O nó **não está ligado**.
- **Nenhum predefinido** foi escolhido para analisar.
- O predefinido escolhido usa **2,4 GHz**, que o seu hardware não suporta.

### Progresso em direto

Enquanto uma análise corre, a descoberta mostra a fase atual:

| Fase | O que está a acontecer |
|-------|------------------|
| **A preparar a análise** | A guardar a sua configuração LoRa atual e o canal principal, e a preparar a análise. |
| **A mudar para \<predefinido\>** | A mudar o nó para o próximo predefinido a testar. |
| **A religar em \<predefinido\>** | A restabelecer a ligação depois da mudança de predefinido. |
| **A escutar em \<predefinido\>** | A escutar o predefinido atual para recolher pacotes, com uma contagem decrescente até ao passo seguinte. |
| **A analisar resultados** | A processar os pacotes recolhidos e a classificar os predefinidos. |
| **A restaurar o predefinido original** | A repor a sua configuração LoRa original. |
| **A cancelar a análise** | Tocou em **Parar análise**; os resultados parciais são guardados antes de o predefinido original ser restaurado. |
| **Análise falhou: \<motivo\>** | A análise não pôde continuar — na maioria das vezes porque o nó não voltou no espaço de um minuto após uma mudança de predefinido. Os resultados recolhidos até ali são guardados, e o predefinido original é restaurado automaticamente. |

![Contagem decrescente da escuta a mostrar o tempo restante no predefinido atual](../../assets/screenshots/discovery_dwell_progress.png)

Se uma análise for interrompida — a aplicação foi fechada ou o nó desapareceu — a aplicação restaura o seu predefinido e canal principal originais na próxima vez que se ligar a esse nó, e avisa que o fez. Volte a ligar o mesmo nó para que isso aconteça; até lá, o nó fica no predefinido e canal em que a análise o deixou.

### Ler os resultados

Quando a análise termina, a descoberta apresenta um cartão de resultado por predefinido testado, mais um resumo geral.

![Cartão de resultado por predefinido com classificação e métricas recolhidas](../../assets/screenshots/discovery_preset_result.png)

As métricas incluem:

| Métrica | O que diz |
|--------|-------------------|
| Saúde RF | Qualidade geral do ambiente de rádio nesse predefinido. |
| Utilização do canal | Quão ocupado esteve o ar durante a escuta. |
| Tempo de emissão | Tempo de transmissão observado. |
| Nós diretos vs. reencaminhados | Quantos nós da mesh foram ouvidos diretamente e quantos através de um repetidor. |
| Pacotes maus / duplicados | Contagem de pacotes corrompidos e repetidos, indicando congestão ou interferência. |

Funcionalidades adicionais disponíveis a partir dos resultados:

- **Histórico de análises** — sessões guardadas que pode voltar a ver; ver ou apagar análises passadas.
- **Mapa da descoberta** — um mapa dos nós encontrados durante a análise.
- **Exportação de relatório** — exporta um relatório em PDF no Android, ou em texto nas outras plataformas.

Nas versões da **Google Play**, a descoberta pode gerar um resumo de IA no próprio dispositivo (Gemini Nano) dos seus resultados. As versões FOSS usam sempre o resumo algorítmico, porque essa variante não inclui a dependência proprietária do ML Kit, por isso todas as versões dão uma interpretação legível da análise.

## Baliza da mesh

A baliza da mesh permite que os nós convidem outros a juntar-se à sua mesh. Um nó em modo baliza emite periodicamente um convite — opcionalmente a anunciar um canal, uma região e um predefinido de modem — que os nós próximos conseguem ouvir mesmo antes de partilharem uma configuração.

Configure-a em **Definições → Configuração dos módulos → Baliza da mesh**. A entrada só aparece em nós com firmware 2.8.0 ou mais recente. Uma linha **Região** apenas de leitura no topo do ecrã mostra a região que a baliza anuncia: essa região e o predefinido são sempre os que o próprio nó usa, por isso uma baliza não pode convidar ninguém para definições que o seu nó não usa.

- **Escutar balizas** — receber os convites emitidos por outros nós.
- **Emitir uma baliza** — anunciar periodicamente esta mesh aos nós próximos, com uma **Mensagem** opcional de até 60 bytes, um **Intervalo de emissão** escolhido entre intervalos fixos de 1 a 72 horas, e um **Canal oferecido** escolhido entre os canais do seu próprio nó. O canal oferecido é obrigatório e, por omissão, é o seu canal principal. Na administração remota, o seletor oferece apenas o canal principal.
- **Destinos da emissão** — onde a baliza transmite de facto. A lista tem sempre pelo menos uma linha: a primeira é a própria transmissão da baliza, não um extra. Cada linha escolhe um **Canal** e um **Predefinido de transmissão**. **Adicionar destino** acrescenta uma linha, e **Remover destino** apaga uma — remover a última linha substitui-a por uma nova predefinida em vez de deixar a lista vazia.

Duas condições bloqueiam a configuração da baliza:

- **O nó não tem região definida.** O ecrã mostra apenas *Defina a região do seu rádio antes de configurar uma baliza.* Defina primeiro a região em **Definições → LoRa**.
- **O nó usa definições LoRa personalizadas.** Uma baliza anuncia um predefinido de modem para os outros entrarem, por isso um nó com **Usar predefinido** desligado não tem um predefinido padrão para oferecer. Nesse estado, **Emitir uma baliza** pode ser desligado mas não ligado, e as definições de emissão são apenas de leitura. Escutar balizas não é afetado.

Os convites recebidos aparecem como cartões **Convites da mesh** no ecrã Descoberta. Cada cartão mostra a mensagem do emissor, além do canal oferecido, da região, do predefinido e da qualidade do sinal, com estas ações:

- **Entrar** — mudar para o canal e o predefinido oferecidos (reajusta o nó e reinicia). Quando a oferta corresponde ao seu slot de frequência atual, a ação **Adicionar canal** acrescenta-o sem reinício.
- **Descobrir** — iniciar uma análise da descoberta com o predefinido oferecido para estudar essa mesh antes de entrar (mostrado apenas quando a baliza oferece um predefinido).
- **Dispensar** — ignorar o convite.

Os canais anunciados pelas balizas também aparecem na configuração da análise como **Canais de balizas** — escolha um para o incluir como destino da análise.

Um convite para uma mesh em que o seu nó já está é suprimido: sem cartão, sem notificação e sem entrada em **Canais de balizas**. Um canal só conta como um que já tem quando o nome e a chave coincidem com um canal do seu nó — o mesmo nome com uma chave diferente é outra mesh, por isso esse convite continua a chegar-lhe.

## Exploração manual

As ferramentas seguintes estão disponíveis a qualquer momento a partir dos ecrãs da lista de nós e dos detalhes do nó. Use-as para investigar caminhos específicos e construir uma imagem da topologia, em conjunto com uma análise completa ou em vez dela.

### Traceroute

O traceroute revela o caminho exato que uma mensagem segue desde o seu nó até qualquer outro nó da mesh, por isso é a primeira ferramenta a usar ao depurar problemas de ligação.

#### Fazer um traceroute

1. Vá a **Nós** e toque no nó que quer rastrear.
2. No ecrã de detalhes do nó, encontre **Traceroute** na secção **Telemetria** e toque no seu botão de pedido. Quando chegar um resultado, um segundo botão na mesma linha abre o registo do traceroute, onde cada salto aparece com a sua qualidade de sinal.

#### Ler os resultados

Um resultado de traceroute tem este aspeto:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Cada linha `⇊` entre dois nós é um salto de repetidor, e o SNR nessa linha é a qualidade apenas desse segmento. A aplicação colore-a em relação ao limiar de desmodulação do predefinido em uso, não a um número fixo: verde acima do limiar, amarelo a menos de 5,5 dB abaixo dele, laranja a menos de 7,5 dB e vermelho para além disso. O limiar é −7,5 dB no Short Fast e melhora 2,5 dB por cada passo de fator de espalhamento, por isso é −17,5 dB no Long Fast — o mesmo SNR lê-se de forma diferente em predefinidos diferentes. Ver [Medidor de sinal](signal-meter). Um pedido que também recebe resposta acrescenta um segundo bloco em **Rota rastreada de volta até nós:**.

| O que observar | O que significa |
|------------------|---------------|
| Todos os saltos com SNR bom (verde) | Caminho saudável — as mensagens circulam de forma fiável |
| Um salto com SNR mau (laranja ou vermelho) | Ligação fraca — este segmento de repetidor é frágil |
| Muitos saltos (4+) | Caminho longo — considere reposicionar um nó para o encurtar |
| Caminho diferente numa nova tentativa | A mesh está a adaptar-se — existem várias rotas, sinal de redundância |

Faça o traceroute várias vezes ao longo de alguns minutos, esperando pelo tempo de espera de 10 segundos entre pedidos. Se o caminho mudar, a sua mesh tem rotas redundantes, sinal de uma rede bem ligada. Um repetidor que não se registou na rota aparece como **Salto desconhecido**.

#### Resolver problemas com o traceroute

- **Sem resposta** — o traceroute não recebeu nada de volta. O nó alvo pode estar offline, fora de alcance ou noutro canal. Verifique se os dois nós partilham pelo menos um canal com a mesma chave de cifragem.
- **Limite de pedidos** — o seu nó recusou o pedido porque envia um traceroute de 10 em 10 segundos. O anel do botão de traceroute faz a contagem decrescente até o próximo ser permitido.
- **O traceroute expira** — o caminho pode ser demasiado longo (excede o limite de saltos) ou um nó repetidor pode estar congestionado. Experimente aumentar o limite de saltos em **Definições → LoRa**.
- **Não é possível mostrar o mapa do traceroute porque o nó de início ou de destino não tem informação de posição** — o caminho foi rastreado, mas uma das extremidades nunca partilhou uma posição.
- **Caminhos assimétricos** — um traceroute de A→B pode seguir um caminho diferente de B→A. Isto é normal — a propagação de rádio nem sempre é simétrica.

### Informação de vizinhos

O módulo Informação de vizinhos permite que cada nó emita uma lista dos nós que consegue **ouvir diretamente** (um salto). Quando vários nós partilham as suas listas de vizinhos, pode montar um mapa da topologia de toda a mesh.

#### Ativar a informação de vizinhos

1. Vá a **Definições → Configuração dos módulos → Informação de vizinhos**.
2. Ative o módulo.
3. Defina o **Intervalo de atualização**. A aplicação aceita o que escrever; o firmware impõe o seu próprio mínimo e repõe um valor abaixo dele.
4. Ative **Transmitir por LoRa**. Sem isto, a sua lista de vizinhos vai apenas para o MQTT e para esta aplicação, nunca pelo ar.

Depois de ativado e a transmitir por LoRa, o seu nó emite periodicamente a sua lista de vizinhos. Os outros nós com a Informação de vizinhos ativa fazem o mesmo.

#### Ver os dados de vizinhos

- Abra o ecrã de detalhes de um nó e encontre **Informação de vizinhos** na secção **Telemetria**. A linha aparece assim que a aplicação recebe a lista de vizinhos desse nó, ou enquanto o módulo Informação de vizinhos estiver ligado no seu nó ligado. O botão de pedido pede ao nó uma lista nova, e só aparece enquanto o seu nó ligado tiver o módulo ativo, porque o firmware descarta a informação de vizinhos num nó que o tenha desligado. O botão de registo abre o [registo de Informação de vizinhos](node-metrics#informação-de-vizinhos) do nó.
- Cada entrada de vizinho mostra o nó que foi ouvido diretamente e a sua qualidade de sinal.
- Combine os dados de vizinhos de vários nós para perceber a topologia completa da mesh.

> ℹ️ **Nota:** A Informação de vizinhos aumenta o uso do tempo de emissão, porque cada nó ativo emite periodicamente a sua lista de vizinhos. O firmware não aceita um intervalo inferior a 14400 segundos (4 horas) por esta razão; em meshes ocupadas, deixe no predefinido de 21600 segundos ou aumente-o ainda mais.

### A lista de nós como ferramenta de descoberta

A filtragem e a ordenação da lista de nós fazem dela uma ferramenta de descoberta por si só.

#### Encontrar nós novos

- Ordene por **Último contacto** para ver no topo os nós ativos mais recentemente.
- Ative **Incluir desconhecidos** para ver os nós que apareceram na mesh mas ainda não enviaram informação de utilizador — são muitas vezes nós recém-ligados.

#### Avaliar a ligação

- Ordene por **Saltos de distância** para ver quais os nós diretamente alcançáveis (0 saltos) e quais os reencaminhados.
- Ordene por **Distância** para encontrar nós próximos e confirmar que são alcançáveis.
- Use **Excluir MQTT** para se concentrar nos nós alcançáveis por LoRa (não pela ponte de internet).

#### Auditoria da infraestrutura

- Desative **Excluir infraestrutura** para ver os nós Repetidor, Repetidor Tardio e Cliente Base.
- Verifique a qualidade de sinal e as horas do último contacto para confirmar que os seus nós de infraestrutura estão saudáveis.

Ver [Nós](nodes) para todos os detalhes sobre as opções de filtragem e ordenação.

## Dicas para explorar a mesh

- **Comece pelo traceroute** — dá-lhe informação imediata e útil sobre um caminho específico.
- **Ative a Informação de vizinhos nos nós principais** — sobretudo nos repetidores, para construir uma imagem da espinha dorsal.
- **Veja o mapa** — as posições dos nós no [Mapa](map-and-waypoints), combinadas com os dados de sinal, ajudam a perceber porque é que algumas ligações são fortes e outras fracas.
- **Compare o sinal ao longo do tempo** — use o guia do [Medidor de sinal](signal-meter) para interpretar corretamente os valores de SNR e RSSI.

## Temas relacionados

- [Nós](nodes) — a lista de nós que estas análises preenchem
- [Mapa e pontos de passagem](map-and-waypoints) — ver os nós de descoberta geograficamente
- [Medidor de sinal](signal-meter) — interpretar o SNR e o RSSI que uma análise reporta
- [Definições — Módulos e administração](settings-module-admin) — configurar a Baliza da mesh e os módulos de Informação de vizinhos
- [Mensagens e canais](messages-and-channels) — entrar numa mesh que encontrou e começar a falar
