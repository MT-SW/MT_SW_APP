---
title: Descoberta da mesh local
parent: Guia do usuário
nav_order: 12
last_updated: 2026-11-20
description: Explore a sua rede mesh — o scanner de Descoberta da mesh local, caminhos de rastreamento, mapas de vizinhos e ferramentas de descoberta de nós.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Descoberta da mesh local

As ferramentas de descoberta ajudam você a entender **como** a sua rede mesh está conectada — quais nós conseguem ouvir uns aos outros, por quais caminhos as mensagens passam e onde estão os gargalos ou os enlaces fracos.

O aplicativo oferece duas abordagens complementares:

- **Descoberta da mesh local (Scanner)** — um modo automático que faz o seu nó conectado passar por diferentes presets LoRa, escuta em cada um e classifica qual preset tem o melhor desempenho no seu local.
- **Exploração manual** — rastreamento de rota, Informações de vizinhos e a lista de nós, que você pode usar a qualquer momento para investigar caminhos e a topologia específicos.

## Descoberta da mesh local (Scanner)

A Descoberta da mesh local é um modo de varredura dedicado que ajuda a encontrar o melhor preset de modem LoRa para o seu local e a ver quais nós estão ativos em cada preset. Ele faz o seu nó conectado passar por um ou mais presets que você escolhe, permanece em cada um — escuta por um tempo definido — para coletar pacotes e depois analisa e classifica os resultados.

Conecte o seu nó e abra **Configurações → Avançado → Descoberta da mesh local**. No Android, a seção **Avançado** aparece somente para um nó conectado localmente, nunca pela administração remota, e fica acinzentada até que o aplicativo termine de ler a configuração do nó. Em um dispositivo gerenciado, as entradas ficam desativadas, exceto o **Painel de depuração**, que lê os logs locais do aplicativo e continua disponível. No computador, a Descoberta da mesh local tem entrada própria na tela de Configurações, sem essa trava.

A descoberta altera as configurações LoRa do seu nó enquanto ele varre e depois restaura a sua configuração original quando termina.

Cada preset é varrido na mesh pública: a faixa de frequência padrão desse preset, decodificada com o canal público padrão. Se o seu nó usar uma faixa de frequência personalizada, a varredura usa a faixa padrão e devolve a sua faixa ao terminar. Se o seu canal primário tiver nome ou chave personalizados, a varredura troca para o canal público padrão antes da primeira mudança de preset e restaura o seu canal quando a varredura termina, seja ao completar, ao você parar ou se falhar. Mudanças de canal não reiniciam o nó, então isso acontece na hora, no começo e no fim da varredura.

### Configurando uma varredura

Antes de começar, configure estes controles:

| Controle | Descrição |
|---------|-----------|
| **Presets LoRa** | Selecione um ou mais presets para varrer. A descoberta permanece em cada preset selecionado, um de cada vez. |
| **Tempo de escuta** | Tempo de escuta em cada preset. Escolha entre 1, 5, 15, 30, 45, 60, 90, 120 ou 180 minutos. Tempos de escuta maiores coletam mais pacotes e dão um quadro mais claro, mas demoram mais. |
| **Manter tela ligada** | Mantém a tela ligada durante a varredura. A própria varredura mantém um bloqueio de CPU ativo durante toda a execução e exibe a notificação **Varrendo presets LoRa…**, então continua coletando com a tela desligada ou com o aplicativo em segundo plano. |

O botão **Iniciar varredura** fica desativado — com uma explicação do motivo — até que a varredura possa rodar. Motivos comuns para ele estar desativado:

- O nó **não está conectado**.
- **Nenhum preset** foi selecionado para varrer.
- O preset selecionado usa **2,4 GHz**, que o seu hardware não suporta.

### Progresso ao vivo

Enquanto uma varredura roda, a Descoberta mostra a etapa atual:

| Etapa | O que está acontecendo |
|-------|------------------|
| **Preparando a varredura** | Salvando a sua configuração LoRa atual e o canal primário e se preparando para varrer. |
| **Mudando para \<preset\>** | Trocando o nó para o próximo preset a testar. |
| **Reconectando em \<preset\>** | Restabelecendo a conexão depois da mudança de preset. |
| **Escutando em \<preset\>** | Escutando o preset atual para coletar pacotes, com uma contagem regressiva até a próxima etapa. |
| **Analisando resultados** | Processando os pacotes coletados e classificando os presets. |
| **Restaurando o preset original** | Devolvendo a sua configuração LoRa original. |
| **Cancelando a varredura** | Você tocou em **Parar varredura**; os resultados parciais são salvos antes de o preset original ser restaurado. |
| **Falha na varredura: \<motivo\>** | A varredura não pôde continuar — mais comumente porque o nó não voltou em até um minuto após uma mudança de preset. Os resultados coletados até então são salvos, e o preset original é restaurado automaticamente. |

![Contagem regressiva da escuta mostrando o tempo restante no preset atual](../../assets/screenshots/discovery_dwell_progress.png)

Se uma varredura for interrompida — o aplicativo foi fechado ou o nó saiu de alcance — o aplicativo restaura o seu preset original e o canal primário na próxima vez que se reconectar a esse nó, e avisa que fez isso. Reconecte o mesmo nó para que isso aconteça; até lá, o nó continua no preset e no canal em que a varredura o deixou.

### Lendo os resultados

Quando a varredura termina, a Descoberta apresenta um cartão de resultado por preset para cada preset testado, mais um resumo geral.

![Cartão de resultado por preset com classificação e métricas coletadas](../../assets/screenshots/discovery_preset_result.png)

As métricas incluem:

| Métrica | O que ela informa |
|--------|-------------------|
| Saúde de RF | Qualidade geral do ambiente de rádio naquele preset. |
| Utilização do canal | Quão ocupadas estavam as ondas de rádio durante a escuta. |
| Tempo de transmissão | Tempo de transmissão observado. |
| Nós diretos x retransmitidos | Quantos nós da mesh foram ouvidos diretamente versus por um repetidor. |
| Pacotes ruins / duplicados | Contagens de pacotes corrompidos e repetidos, indicando congestionamento ou interferência. |

Recursos adicionais disponíveis a partir dos resultados:

- **Histórico de varreduras** — sessões salvas que você pode rever; ver ou apagar varreduras passadas.
- **Mapa da descoberta** — um mapa dos nós encontrados durante a varredura.
- **Exportação de relatório** — exporta um relatório em PDF no Android, ou em texto nas outras plataformas.

Nas versões **Google Play**, a Descoberta pode gerar um resumo de IA no próprio dispositivo (Gemini Nano) dos seus resultados. As versões FOSS sempre usam o resumo algorítmico, porque essa variante deixa de fora a dependência proprietária do ML Kit, então todas as versões dão uma interpretação legível da varredura.

## Beacon da mesh

O Beacon da mesh permite que os nós convidem outros para entrar na sua mesh. Um nó em modo beacon transmite periodicamente um convite — opcionalmente anunciando um canal, uma região e um preset de modem — que nós próximos conseguem ouvir mesmo antes de compartilhar uma configuração.

Configure-o em **Configurações → Configuração de módulos → Beacon da mesh**. A entrada aparece somente em nós com firmware 2.8.0 ou mais recente. Uma linha **Região** somente leitura no topo da tela mostra a região que o beacon anuncia: essa região e o preset são sempre os que o próprio nó usa, então um beacon não pode convidar ninguém para configurações que o seu nó não está usando.

- **Escutar beacons** — receber convites transmitidos por outros nós.
- **Transmitir um beacon** — anunciar periodicamente esta mesh para nós próximos, com uma **Mensagem** opcional de até 60 bytes, um **Intervalo de transmissão** escolhido entre intervalos fixos de 1 a 72 horas, e um **Canal oferecido** escolhido entre os canais do seu próprio nó. O canal oferecido é obrigatório e vem por padrão com o seu canal primário. Pela administração remota, o seletor oferece somente o canal primário.
- **Destinos do beacon** — onde o beacon realmente transmite. A lista sempre tem pelo menos uma linha: a primeira é a própria transmissão do beacon, não um extra. Cada linha escolhe um **Canal** e um **Preset de transmissão**. **Adicionar destino** acrescenta uma linha, e **Remover destino** apaga uma — remover a última linha a substitui por um padrão novo, em vez de deixar a lista vazia.

Duas condições bloqueiam a configuração do beacon:

- **O nó não tem região definida.** A tela mostra apenas *Defina a região do seu rádio antes de configurar um beacon.* Defina a região em **Configurações → LoRa** primeiro.
- **O nó usa configurações LoRa personalizadas.** Um beacon anuncia um preset de modem para outros entrarem, então um nó com **Usar preset** desligado não tem um preset padrão para oferecer. Nesse estado, **Transmitir um beacon** pode ser desligado, mas não ligado, e as configurações de transmissão ficam somente leitura. Escutar beacons não é afetado.

Convites recebidos aparecem como cartões **Convites da mesh** na tela de Descoberta. Cada cartão mostra a mensagem do remetente, além do canal oferecido, da região, do preset e da qualidade do sinal, com estas ações:

- **Entrar** — trocar para o canal e o preset oferecidos (reajusta o nó e o reinicia). Quando a oferta corresponde à sua faixa de frequência atual, a ação **Adicionar canal** a acrescenta sem reiniciar.
- **Descobrir** — usar o preset oferecido para iniciar uma varredura da Descoberta e pesquisar aquela mesh antes de entrar (mostrado somente quando o beacon oferece um preset).
- **Dispensar** — ignorar o convite.

Canais anunciados por beacons também aparecem na configuração da varredura como **Canais de beacon** — selecione um para incluí-lo como alvo da varredura.

Um convite para uma mesh em que o seu nó já está é suprimido: sem cartão, sem notificação e sem entrada em **Canais de beacon**. Um canal conta como um que você já tem somente quando tanto o nome quanto a chave correspondem a um canal do seu nó — o mesmo nome com outra chave é outra mesh, então esse convite ainda chega a você.

## Exploração manual

As ferramentas a seguir estão disponíveis a qualquer momento nas telas de lista de nós e de detalhes do nó. Use-as para investigar caminhos específicos e montar um quadro da topologia, junto com uma varredura completa ou no lugar dela.

### Rastreamento de rota

O rastreamento de rota revela o caminho exato que uma mensagem percorre do seu nó até qualquer outro nó da mesh, o que faz dele a primeira ferramenta a usar ao depurar problemas de conectividade.

#### Executando um rastreamento de rota

1. Vá para **Nós** e toque no nó que você quer rastrear.
2. Na tela de detalhes do nó, encontre **Rastreamento de rota** na seção **Telemetria** e toque no botão de pedido dele. Quando chegar um resultado, um segundo botão na mesma linha abre o registro do rastreamento, onde cada salto aparece com a qualidade do sinal.

#### Lendo os resultados

Um resultado de rastreamento de rota tem esta aparência:

```text
Rota rastreada em direção ao destino:

■ Seu nó (VOCÊ)
⇊ 8.5 dB
■ Nó repetidor (RLAY)
⇊ -8.75 dB
■ Nó alvo (TGT1)
```

Cada linha `⇊` entre dois nós é um salto de repetidor, e o SNR nessa linha é a qualidade apenas daquele trecho. O aplicativo colore a linha em relação ao piso de demodulação do preset em uso, não a um número fixo: verde acima do piso, amarelo até 5,5 dB abaixo dele, laranja até 7,5 dB, e vermelho além disso. O piso é −7,5 dB no Short Fast e melhora 2,5 dB a cada passo de fator de espalhamento, então é −17,5 dB no Long Fast — o mesmo SNR é lido de forma diferente em presets diferentes. Veja [Medidor de sinal](signal-meter). Um pedido que também recebe resposta acrescenta um segundo bloco em **Rota rastreada de volta para nós:**.

| O que observar | O que significa |
|------------------|---------------|
| Todos os saltos com SNR bom (verde) | Caminho saudável — as mensagens fluem com confiabilidade |
| Um salto com SNR ruim (laranja ou vermelho) | Enlace fraco — este trecho de repetidor é frágil |
| Muitos saltos (4 ou mais) | Caminho longo — considere reposicionar um nó para encurtá-lo |
| Caminho diferente em uma nova tentativa | A mesh está se adaptando — existem várias rotas, sinal de redundância |

Faça o rastreamento de rota várias vezes ao longo de alguns minutos, aguardando o tempo de espera de 10 segundos entre os pedidos. Se o caminho mudar, a sua mesh tem rotas redundantes, sinal de uma rede bem conectada. Um repetidor que não se registrou na rota aparece como **Salto desconhecido**.

#### Resolvendo problemas com o rastreamento de rota

- **Sem resposta** — o rastreamento não recebeu nada de volta. O nó alvo pode estar offline, fora de alcance ou em outro canal. Verifique se os dois nós compartilham pelo menos um canal com a mesma chave de criptografia.
- **Limitado por taxa** — o seu nó recusou o pedido porque envia um rastreamento a cada 10 segundos. O anel no botão de rastreamento conta a contagem regressiva até o próximo ser permitido.
- **Rastreamento expira** — o caminho pode ser longo demais (excede o limite de saltos) ou um nó repetidor pode estar congestionado. Tente aumentar o limite de saltos em **Configurações → LoRa**.
- **Não é possível mostrar o mapa do rastreamento porque o nó de início ou de destino não tem informação de posição** — o caminho foi rastreado, mas uma das pontas nunca compartilhou uma posição.
- **Caminhos assimétricos** — um rastreamento de A→B pode seguir um caminho diferente do de B→A. Isso é normal — a propagação de rádio nem sempre é simétrica.

### Informações de vizinhos

O módulo Informações de vizinhos permite que cada nó transmita uma lista dos nós que ele consegue **ouvir diretamente** (um salto). Quando vários nós compartilham suas listas de vizinhos, você consegue montar um mapa da topologia de toda a mesh.

#### Ativando as Informações de vizinhos

1. Vá para **Configurações → Configuração de módulos → Informações de vizinhos**.
2. Ative o módulo.
3. Defina o **Intervalo de atualização**. O aplicativo aceita o que você digitar; o firmware impõe o próprio mínimo e redefine um valor abaixo dele.
4. Ligue **Transmitir via LoRa**. Sem isso, a sua lista de vizinhos vai somente para o MQTT e para este aplicativo, nunca pelo ar.

Uma vez ativado e transmitindo via LoRa, o seu nó transmite periodicamente a lista de vizinhos. Outros nós com as Informações de vizinhos ativadas fazem o mesmo.

#### Vendo os dados de vizinhos

- Abra a tela de detalhes de um nó e encontre **Informações de vizinhos** na seção **Telemetria**. A linha aparece quando o aplicativo recebe a lista de vizinhos desse nó, ou enquanto o módulo estiver ligado no seu nó conectado. O botão de pedido pede ao nó uma lista nova, e só aparece enquanto o seu nó conectado tiver o módulo ligado, porque o firmware descarta as informações de vizinhos de um nó que o tenha desligado. O botão de registro abre o [registro de Informações de vizinhos](node-metrics#informações-de-vizinhos) do nó.
- Cada entrada de vizinho mostra o nó que foi ouvido diretamente e a qualidade do sinal dele.
- Combine os dados de vizinhos de vários nós para entender a topologia completa da mesh.

> ℹ️ **Observação:** As Informações de vizinhos aumentam o uso do tempo de transmissão, porque cada nó com o módulo ativo transmite periodicamente a sua lista de vizinhos. O firmware não aceita um intervalo menor que 14400 segundos (4 horas) por esse motivo; em meshes ocupadas, deixe no padrão de 21600 segundos ou aumente mais.

### A lista de nós como ferramenta de descoberta

A filtragem e a ordenação da lista de nós fazem dela uma ferramenta de descoberta por si só.

#### Encontrando nós novos

- Ordene por **Último contato** para ver os nós ativos mais recentemente no topo.
- Ative **Incluir desconhecidos** para ver nós que apareceram na mesh mas ainda não enviaram informações do usuário — muitas vezes são nós recém-ligados.

#### Avaliando a conectividade

- Ordene por **Saltos de distância** para ver quais nós são diretamente alcançáveis (0 saltos) e quais são retransmitidos.
- Ordene por **Distância** para encontrar nós próximos e confirmar que são alcançáveis.
- Use **Excluir MQTT** para focar em nós alcançáveis via LoRa (não pela ponte de internet).

#### Auditoria da infraestrutura

- Desative **Excluir infraestrutura** para ver os nós Roteador, Roteador Tardio e Cliente Base.
- Confira a qualidade do sinal e a hora do último contato deles para verificar se os seus nós de infraestrutura estão saudáveis.

Veja [Nós](nodes) para todos os detalhes das opções de filtragem e ordenação.

## Dicas para explorar a mesh

- **Comece pelo rastreamento de rota** — ele dá uma informação imediata e útil sobre um caminho específico.
- **Ative as Informações de vizinhos nos nós principais** — especialmente roteadores, para montar um quadro da espinha dorsal.
- **Confira o mapa** — as posições dos nós no [Mapa](map-and-waypoints), combinadas com os dados de sinal, ajudam a entender por que alguns enlaces são fortes e outros, fracos.
- **Compare o sinal ao longo do tempo** — use o guia do [Medidor de sinal](signal-meter) para interpretar corretamente os valores de SNR e RSSI.

## Tópicos relacionados

- [Nós](nodes) — a lista de nós que essas varreduras preenchem
- [Mapa e waypoints](map-and-waypoints) — ver os nós descobertos geograficamente
- [Medidor de sinal](signal-meter) — interpretar o SNR e o RSSI que uma varredura informa
- [Configurações — Módulos e administração](settings-module-admin) — configurar o Beacon da mesh e o módulo de Informações de vizinhos
- [Mensagens e canais](messages-and-channels) — entrar em uma mesh que você encontrou e começar a conversar
