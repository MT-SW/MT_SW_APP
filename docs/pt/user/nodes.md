---
title: Nós
parent: Guia do utilizador
nav_order: 4
last_updated: 2026-12-22
description: Ver, filtrar e ordenar os nós da mesh — ver detalhes, qualidade do sinal, funções e ações rápidas.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Nós

O ecrã Nós mostra todos os nós visíveis na sua mesh.

## Lista de nós

A lista de nós mostra todos os nós que o seu nó ouviu, incluindo:
- **Nome do nó** — o nome longo do nó, ou o nome de apresentação que lhe deu (ver [Nomes de apresentação](#nomes-de-apresentação))
- **Nome curto** — identificador de 4 caracteres
- **Qualidade do sinal** — SNR, RSSI e uma palavra de qualidade, mostrados apenas para os nós que o seu nó ouviu diretamente. No layout Completo, um nó alcançado através de um repetidor mostra aqui o número de saltos; um nó ouvido apenas por MQTT não mostra nenhum dos dois
- **Último contacto** — tempo desde a última comunicação
- **Distância** — distância estimada (se as posições forem partilhadas)
- **Altitude** — altitude da última posição do nó, mostrada apenas quando essa posição a inclui
- **Bateria** — nível da bateria do nó remoto (se a telemetria estiver ativa)

### Escolher o que a lista mostra

A lista tem duas densidades, definidas em **Definições → Layout dos nós**. **Completo** mostra todos os campos que um nó reportou e oculta os que não enviou. **Compacto** cabe mais nós no ecrã e deixa escolher os campos — **Energia**, **Hora do último contacto**, **Hora relativa do último contacto**, **Distância e rumo**, **Saltos de distância**, **Sinal (apenas direto)**, **Canal** e **Dispositivo e função**. O interruptor **Métricas do ambiente** aplica-se às duas densidades. Uma pré-visualização acima dos interruptores mostra o efeito antes de sair do ecrã.

### Dados extra por baixo de um nó

A linha extra de cada nó tem três partes, ativadas em **Definições → Layout dos nós**:

- **Métricas do ambiente** — tensão e corrente do sensor (do pacote de telemetria do ambiente ou da energia; a tensão ao lado da percentagem da bateria não se repete) no topo, e por baixo todos os sensores meteorológicos (temperatura, humidade, pressão, vento, chuva, luz, UV e outros). Ocupa as linhas necessárias.
- **Estatísticas extra → Éter** — com rótulos curtos (sem eles quando "Só ícones" está ativo). Um nó com número de saltos mostra-as apenas como ícones, a partir do lado direito da linha "Saltos", sem linha extra: utilização do canal e tempo de emissão (nos nós que não são o seu, porque o seu já as mostra mais acima) e o nível de ruído (com correção LNA, se estiver definida).
- **Estatísticas extra → Pacotes** — uma linha separada na borda direita: TX, RX, B (mau), D (duplicados) e Enc. (reencaminhados).
- **Estatísticas extra → Hardware** — uma linha separada na borda direita: CPU, memória usada (RAM), flash e PSRAM, e a força do sinal Wi-Fi do nó.

As três opções de estatísticas estão ativas por omissão. Mostram-se apenas os dados mais recentes dos pacotes do nó, sem histórico nem medições em tempo real; se o último pacote não tinha um valor, é usado o de um pacote anterior. Os campos que um nó não envia ficam ocultos.

Apresentação: **Páginas** (uma página de cada vez; as páginas mudam sozinhas, e deslizar para a esquerda ou para a direita muda-as manualmente e pausa a mudança automática durante um momento) ou **Tudo de uma vez**. O interruptor **Só ícones (sem rótulos)** funciona independentemente do layout e também remove os rótulos de saltos e canal do cartão do nó (no layout completo); o botão (i) ao lado explica os ícones. A pré-visualização nas definições reflete todos os interruptores de uma só vez.

### Indicadores de estado do nó

| Indicador | Significado |
|-------|---------|
| Hora do último contacto a verde | Nó ouvido nas últimas 2 horas |
| Hora do último contacto normal | Nó não ouvido há mais de 2 horas |
| Hora do último contacto a laranja com ícone de sinal riscado | Não ouvido desde que as definições LoRa do seu nó mudaram, por isso não é alcançável a partir daqui |
| Nome riscado | Nó que ignorou |
| ⭐ Favorito | Nó que marcou como favorito. |

Não existe um nível separado para "ausente", mas o estado laranja de inalcançável tem prioridade sobre o verde:
um nó pode estar online e ainda assim ser inalcançável com as definições atuais. Os nós conhecidos
apenas por MQTT nunca são mostrados como inalcançáveis. O estado laranja exige que o seu nó tenha firmware 2.8.1
ou mais recente, a primeira versão que indica quais os nós que ouviu com as definições LoRa atuais.

### Cores da bateria na lista

O nível da bateria na lista de nós tem cor para ver a situação energética de relance. As cores são as mesmas em toda a aplicação:

| Cor | Nível da bateria | Significado |
|-------|---------------|---------|
| Dourado | 50% ou mais (e alimentação externa) | Bom |
| Vermelho | 20% a 49% | Razoável: vale a pena pensar em carregar |
| Roxo | abaixo de 20% | Baixo: o nó pode sair da rede em breve |

Um nó com alimentação externa (adaptador, painel solar) aparece como totalmente carregado.

### Saúde da rede e cores

O ecrã **Saúde da rede** mostra o estado de todos os nós ao mesmo tempo. No topo há um anel com a percentagem de nós em bom estado, o número de nós em cada estado e quantos estão online. Cada separador (Energia, Sinal, Éter, Ambiente, Recursos, Tráfego, Vizinhos) tem um ícone na cor do pior nó desse separador.

| Cor | Significado |
|-------|---------|
| Dourado | Bom |
| Vermelho | Razoável |
| Roxo | Mau |
| Branco (preto num tema claro) | Muito mau |
| Cinzento | Sem dados para avaliar |

Limites em cada separador:

- **Energia**: bom: 50% ou mais, ou alimentação externa; razoável: 20-49%; mau: 5-19%; muito mau: abaixo de 5%.
- **Sinal**: a cor de um nó acompanha o seu nível de ruído (noise floor), após a correção LNA, se existir: bom abaixo de -100 dBm; razoável de -100 a -90 dBm; mau de -90 a -80 dBm; muito mau de -80 dBm para cima. O número grande na lista é justamente esse nível de ruído. O SNR (nos gráficos, no resumo e no relatório) é avaliado como na lista de nós, pelo preset e pelas definições do rádio, veja [Como funciona o medidor de sinal do MT_SW](signal-meter).
- **Éter** (utilização do canal): bom: abaixo de 15%; razoável: 15-25%; mau: 25-40%; muito mau: 40% ou mais.
- **Vizinhos**: bom: 3 ou mais; razoável: 2; mau: 1; muito mau: 0.
- **Ambiente, Recursos, Tráfego**: sem avaliação por cor; o cartão mostra quantos nós reportam dados.

O botão **Só problemas** mantém apenas os nós avaliados como maus ou muito maus. O botão (i) na barra superior recorda estas cores e limites para o separador escolhido.

Ao tocar num nó, abrem-se os seus detalhes. Aí pode ver os mesmos dados de quatro formas: **Linha** (com zonas coloridas), **Medidor**, **Barras** e **Mapa de calor**, e, para a bateria, o SNR e a utilização do canal, também uma faixa **Tempo em cada estado**. O ícone **Resumo** na barra superior abre um resumo geral da rede com gráficos; pode partilhá-lo ou guardá-lo como PDF, página HTML, Markdown, texto ou CSV.

### Funções dos nós

Os nós podem ser configurados com funções diferentes que afetam o seu comportamento na mesh:

| Função | Descrição |
|------|-------------|
| Cliente | Nó padrão de utilizador final |
| Cliente Base | Trata o tráfego de nós favoritos com prioridade de Repetidor Tardio; todo o outro tráfego como Cliente |
| Cliente Silencioso | Recebe, mas não retransmite |
| Cliente Oculto | Como Cliente Silencioso, mas também se oculta da lista de nós |
| Repetidor | Dá prioridade ao reencaminhamento de mensagens; fica acordado para retransmitir |
| Repetidor Tardio | Nó de infraestrutura que retransmite uma vez, mas só depois de todos os outros modos (dá cobertura complementar) |
| ~~Cliente Repetidor~~ | ⚠️ **Descontinuado** (removido no firmware 2.3.15) — já não é selecionável; use Repetidor ou Cliente |
| ~~Retransmissor~~ | ⚠️ **Descontinuado** (removido no firmware 2.7.11) — já não é selecionável; use Repetidor |
| Rastreador | Otimizado para enviar a posição em intervalos regulares |
| Sensor | Otimizado para enviar telemetria |
| TAK | Funciona com sistemas TAK (envia/recebe CoT) |
| Rastreador TAK | Apenas envio de posição para TAK |
| Perdido e Achado | Envia a sua posição para o canal predefinido como mensagem de texto em intervalos regulares, para ajudar a recuperar um nó perdido |

### Escolher uma função

A maioria dos utilizadores deve manter a função predefinida **Cliente**. Considere outra função quando:

- **Repetidor** — tem um nó num local fixo e elevado com energia fiável (telhado, colina). Os repetidores ficam acordados continuamente para reencaminhar mensagens aos outros e são essenciais para alargar a cobertura da mesh. Não use Repetidor em nós portáteis a pilhas.
- **Repetidor Tardio** — um nó de infraestrutura que retransmite sempre os pacotes uma vez, mas só depois de todos os outros modos de encaminhamento terem tido a sua vez. Dá cobertura complementar a grupos locais sem competir com os repetidores principais.
- **Cliente Base** — trata o tráfego de e para os seus nós favoritos com prioridade de Repetidor Tardio (garantindo que essas mensagens têm cobertura extra), enquanto trata tudo o resto como um Cliente normal.
- **Cliente Silencioso** — quer receber tráfego da mesh mas não contribuir para a retransmissão. Útil para nós apenas de monitorização ou para reduzir a congestão em zonas densas.
- **Rastreador** — um nó sem vigilância cujo único objetivo é emitir a sua posição GPS (por exemplo, um veículo, um animal de estimação ou um bem). Entra em repouso entre emissões para poupar bateria.
- **Sensor** — um nó sem vigilância que envia telemetria ambiental (temperatura, humidade, qualidade do ar). Perfil de energia semelhante ao do Rastreador.
- **TAK / Rastreador TAK** — só são necessários se houver interligação com sistemas ATAK/WinTAK. Ver [Integração TAK](tak) para detalhes.

> 💡 **Dica:** A mesh funciona melhor quando a maioria dos nós são **Cliente** ou **Repetidor**. Demasiados nós Cliente Silencioso reduzem a resiliência da mesh; demasiados Repetidores numa zona densa podem causar congestão. Uma boa regra prática: um Repetidor por cada 5 a 10 Clientes na sua área.

### Indicadores de segurança

Cada nó tem um ícone de segurança ao lado do nome na lista de nós. Toque nele para ler o que significa e escolha **Mostrar todos os significados** nesse diálogo para a legenda completa. O ecrã de detalhes mostra o mesmo estado por extenso, numa linha **Segurança** que abre o mesmo diálogo.

| Ícone | Significado | Mostrado em |
|------|-----------|-----------|
| Pessoa com escudo com visto (verde) | **Contacto verificado** — verificou a chave deste nó pessoalmente, trocando códigos QR de contacto, por isso a sua identidade está confirmada. É a confiança mais forte que a lista mostra. O seu próprio nó ligado também a tem | Qualquer versão de firmware |
| Nós com escudo com visto (verde) | **Nó assinado** — este nó assina as suas emissões com a sua chave de identidade, por isso a identidade é consistente ao longo do tempo, mas não a verificou pessoalmente. No firmware 2.8 o ícone aparece só pela versão, antes de qualquer emissão assinada ter sido ouvida | Firmware 2.8 ou mais recente, e qualquer nó cuja emissão assinada o seu nó tenha verificado |
| 🔒 Cadeado fechado (verde) | **Cifragem com chave pública**: há uma chave pública guardada e corresponde, por isso as mensagens diretas para este nó são cifradas, a não ser que o seu nó seja licenciado | Firmware anterior a 2.8, ou sem versão reportada |
| 🔓 Cadeado aberto (amarelo) | **Sem chave pública**: não foi recebida nenhuma chave pública deste nó, por isso não pode receber mensagens diretas, a não ser que o seu nó seja licenciado. Use **Pedir informações do utilizador** na página de detalhes do nó para pedir uma | Firmware anterior a 2.8, ou sem versão reportada |
| Chave riscada (vermelho) | **Chave pública não corresponde** — chegou uma chave diferente para este nó depois de ter sido guardada uma. Investigue antes de confiar | Qualquer versão de firmware |

Cada nó com firmware 2.8 ou mais recente assina as suas emissões, por isso, nesse firmware, o estado assinado é a base e os cadeados não são mostrados.

As mensagens diretas usam cifragem com chave pública, por isso o seu nó precisa da chave pública do outro nó antes de poder enviar uma. Recusa o envio em vez de recorrer à cifragem do canal. Um nó licenciado (Radioamador) não precisa de chave: nunca cifra, por isso as suas mensagens diretas saem sem cifra, e só um nó licenciado as aceita. As chaves chegam dentro da informação do nó, por isso um cadeado aberto costuma desaparecer sozinho quando esse nó é ouvido corretamente.

Uma divergência nunca substitui a chave que já tem. A aplicação mantém a primeira chave registada e recusa a nova, tal como o firmware, para que uma informação de nó estranha ou hostil não quebre em silêncio as mensagens cifradas com um contacto. A página de detalhes do nó mostra as duas chaves, **Chave pública guardada** e **Nova chave pública**; toque e mantenha em qualquer uma para a copiar.

No firmware 2.8 o número do nó deriva da chave pública, mas uma chave que produz um número escolhido é fácil de gerar, por isso um número igual não prova nada. Quando as duas chaves produzem o número do nó, o aviso diz isso.

Compare as duas chaves com o dono antes de confiar em qualquer uma. Só depois de o dono confirmar a nova chave, por exemplo após repor um nó com firmware anterior a 2.8, toque e mantenha o nó com o rádio ligado, escolha **Remover** e deixe os dois nós trocarem chaves de novo. Removê-lo antes significa que o seu nó confia na primeira chave que ouvir, que pode não ser a do dono.

## Ações rápidas

Na lista de nós, pode:
- **Tocar** num nó para ver a sua página de detalhes
- **Tocar e manter** para ações rápidas:
  - **Mensagem**, para abrir uma mensagem direta
  - **Definir nome de apresentação**, para dar ao nó um [nome local](#nomes-de-apresentação)
  - **Adicionar aos favoritos** ou **Remover dos favoritos**
  - **Silenciar notificações** ou **Reativar**, mostrado apenas quando o seu nó já reportou firmware 2.7.18 ou mais recente
  - **Traçar rota**, que mostra **Traçar rota em** *N* **s** e fica desativado durante 10 segundos depois de qualquer pedido de traceroute
  - **Abrir bússola**, para um nó com posição
  - **Abrir vista AR da mesh**, para um nó com posição num telemóvel que suporte a [vista AR da mesh](map-and-waypoints#vista-de-rede-em-ra)
  - **Ignorar** ou **Deixar de ignorar**
  - **Remover**

Enquanto um nó está ignorado, as suas ações de favorito, mensagem, traçar rota e remover ficam desativadas.

Se tocar e mantiver **o seu próprio nó**, obtém um menu próprio, só com estas ações, cada uma mostrada apenas com o nó ligado:

- **Atualizar estado** abre o ecrã Definições do utilizador com o cursor já no campo Mensagem de estado. Precisa de firmware 2.7.20 ou mais recente com o módulo Mensagem de estado incluído. Ver [Definições — Rádio e utilizador](settings-radio-user) para o próprio campo.
- **Editar nome** abre [Definições - Rádio e utilizador](settings-radio-user), onde altera o nome que o seu nó envia a todos.
- **Partilhar contacto** abre o [diálogo de contacto](#partilhar-um-contacto), no firmware 2.6.8 ou mais recente.

## Partilhar um contacto

No ecrã de detalhes de um nó, toque em **Partilhar contacto** para criar uma ligação e um código QR para esse nó. A partir do mesmo diálogo, **Partilhar ligação** abre a folha de partilha do Android com o código QR anexado como imagem, para que a pessoa a quem o envia o possa ler de outro ecrã (no computador, **Guardar código QR** guarda o código como PNG); **Escrever em etiqueta NFC** guarda-o numa etiqueta NFC gravável; e **Copiar** coloca-o na área de transferência. Enquanto esse diálogo estiver aberto à sua frente, o telemóvel também oferece a mesma ligação a qualquer leitor NFC, para que alguém possa obter o contacto encostando o telemóvel ao seu, sem qualquer etiqueta.

Partilhar assim o seu próprio contacto marca-o como verificado pessoalmente, por isso quem o importar vê o ícone **Contacto verificado** em vez do de assinado. Retransmitir o contacto de outra pessoa passa apenas o que a sua aplicação já tinha registado sobre ela.

### Imprimir uma etiqueta de nome

Num telemóvel Android com Bluetooth, **Imprimir etiqueta** no mesmo diálogo imprime o contacto como etiqueta de nome numa impressora de etiquetas Niimbot D110 carregada com etiquetas recortadas de 12 mm, ou numa Niimbot B1 carregada com etiquetas recortadas de 50 mm de largura. A etiqueta tem o código QR do contacto, o nome curto e longo e o ID do nó. Numa D110, um nome curto que seja um único emoji fica do lado direito como um alfinete, e o nome longo passa a ser a linha grande.

A folha de impressão mostra a etiqueta tal como será impressa. Escolha o **Comprimento da etiqueta** para corresponder ao rolo: 30 mm ou 40 mm numa D110, onde uma etiqueta de 40 mm acrescenta uma faixa de cabeçalho, e 30 mm, 50 mm redonda ou 80 mm numa B1. Uma B1 imprime um cartão com uma faixa de cabeçalho no topo, os nomes e o ID do nó à esquerda e o código QR à direita; o cartão de 80 mm é o mesmo, maior. Uma etiqueta redonda tem a faixa no topo, o nome curto por cima do código QR, e o nome longo e o ID do nó por baixo. A folha dispõe a etiqueta para a D110 até ser ligada uma B1, e a partir daí para a impressora usada por último. Ligue a impressora, feche a aplicação Niimbot se estiver aberta, e toque na impressora quando aparecer em **Impressora**, depois toque em **Imprimir**. A aplicação lembra o comprimento e a impressora, e volta a ligar-se a essa impressora da próxima vez que estiver ligada e a folha estiver aberta. A impressora tem a sua própria ligação Bluetooth, por isso o seu nó continua ligado.

Um nome longo que tornasse o código QR demasiado denso para ser lido é encurtado apenas dentro do código, não na etiqueta. Um nome demasiado longo para caber na etiqueta é cortado com reticências (…). Quando a impressora para, a folha indica o motivo, como uma tampa aberta ou falta de etiquetas.

Para adicionar o contacto de outra pessoa, use o botão de importação na lista de nós e escolha **Ler código QR de contacto partilhado**, **Ler NFC de contacto partilhado** ou **Introduzir ligação de contacto partilhado**. A aplicação pede que confirme com **Importar contacto partilhado?**, e avisa quando o contacto já existe.

## Nomes de apresentação

Pode dar a qualquer nó um nome de apresentação local que substitui o seu nome longo na lista de nós, nos detalhes do nó, nas mensagens, nas notificações, nos mapas e no widget de rastreio de nós. Defina-o no menu de toque e manutenção do nó (**Definir nome de apresentação**) ou no cartão **Nome de apresentação** nos detalhes do nó. Guardar um nome vazio apaga-o. Os nomes estão limitados a 36 bytes em UTF-8, o mesmo limite da aplicação Apple.

O avatar mostra sempre o nome curto que o nó emite. Enquanto houver um nome de apresentação, os detalhes do nó mostram o nome longo emitido numa linha **Nome longo** por baixo do nome, para que o nome real continue legível.

Os nomes de apresentação ficam guardados apenas neste dispositivo. Nunca são enviados pela mesh nem entregues a outra aplicação, por isso os códigos QR, a partilha de contactos, a abertura de uma posição numa aplicação de mapas e as exportações de mensagens, da base de dados de nós e de GPX usam sempre o nome real do nó. As cópias de segurança da aplicação incluem os nomes de apresentação, tal como as notas. Remover um nó remove também o seu nome de apresentação.

O seu próprio nó também pode ter um nome de apresentação, no cartão **Nome de apresentação**. O item **Editar nome** do menu de toque e manutenção do seu nó faz outra coisa: altera o nome que o seu nó emite a todos.

## Filtrar e ordenar

### Pesquisa de texto

Escreva no campo **Filtrar** para filtrar os nós pelo nome longo, nome curto, ID do nó (em hexadecimal ou decimal) ou mensagem de estado. A lista atualiza-se enquanto escreve, e a linha acima do campo conta os nós online, os mostrados e o total.

### Interruptores de filtro

O botão de ordenação no fim do campo de pesquisa abre um menu com as opções de ordenação em **Ordenar por** e estes interruptores em **Filtrar por**.

| Filtro | Descrição |
|--------|-------------|
| **Ocultar nós offline** | Mostra apenas os nós ouvidos nas últimas 2 horas |
| **Mostrar só nós diretos** | Mostra apenas os nós que o seu nó ouviu diretamente por LoRa, sem repetidor pelo meio. Os nós ouvidos por MQTT ficam de fora |
| **Incluir desconhecidos** | Mostra nós que ainda não enviaram informação de utilizador. **Ativo por omissão**, para que um nó ouvido antes de a sua informação chegar continue visível; estes têm uma marca a indicar que estão incompletos, e não podem receber mensagens diretas até a sua informação de utilizador trazer uma chave pública, a não ser que o seu nó seja licenciado, e nesse caso só um nó licenciado aceita a mensagem |
| **Excluir infraestrutura** | Oculta os nós com função de infraestrutura (Repetidor, Repetidor Tardio, Cliente Base e nós Retransmissor antigos) e qualquer nó a quem não se possa enviar mensagens, seja qual for a função |
| **Excluir MQTT** | Oculta os nós ouvidos apenas através da ponte de internet MQTT |
| **Ocultar nós não ouvidos** | Oculta os nós que o seu próprio nó não ouviu desde que as suas definições LoRa mudaram. Desativado por omissão, e não faz nada a não ser que o seu nó tenha firmware 2.8.1 ou mais recente |
| **Só assinados** | Mostra apenas os nós cujas emissões assinadas o seu nó realmente ouviu e verificou. Mais rigoroso do que o ícone: um nó na 2.8 aparece como assinado pela versão do firmware antes de chegar qualquer emissão assinada, e um contacto verificado pessoalmente em firmware mais antigo não fica assinado |
| **Só cifrados** | Mostra os nós com uma chave pública correspondente guardada, a chave de que uma mensagem direta cifrada precisa. Um nó com chave que não corresponde fica excluído |
| **Mostrar só nós ignorados** | Substitui a lista pelos nós que ignorou. Todos os outros ficam ocultos enquanto esta opção estiver ativa, e aparece um aviso no topo da lista para voltar atrás |

### Nós não ouvidos com as definições LoRa atuais

Quando as definições LoRa do seu nó mudam — um predefinido, região ou slot de frequência diferente — os nós ouvidos com as definições antigas continuam na lista,
mas já não podem ser alcançados. No firmware 2.8.1 ou mais recente,
a aplicação marca-os com uma hora de último contacto laranja
e um ícone de sinal riscado, e mostra um aviso no topo da lista: **N nós não ouvidos com as suas definições LoRa atuais**.
A contagem deixa de fora os seus favoritos, o seu próprio nó e os nós ouvidos apenas por MQTT.

O aviso oferece duas ações:

- **Manter** fecha o aviso e deixa todos os nós no lugar. A aplicação guarda a escolha para cada um desses nós,
  por isso o aviso só volta para nós que ainda não manteve. Um nó mantido que o seu nó volta a ouvir é esquecido,
  e volta a ser contado após uma mudança posterior nas definições.
- **Remover** pede confirmação e depois apaga todos os nós contados no aviso.

**Remover** é uma eliminação em massa e não há como desfazer, por isso use **Manter** se esperar voltar às definições antigas.
Os nós removidos voltam a aparecer se o seu nó os voltar a ouvir.

O filtro **Ocultar nós não ouvidos** faz a mesma ocultação sem apagar nada.

### Opções de ordenação

| Ordenação | Descrição |
|------|-------------|
| **Último contacto** | Os nós ouvidos mais recentemente primeiro |
| **A-Z** | Ordenados pelo nome longo do nó |
| **Distância** | Os nós mais próximos primeiro (requer partilha de posição) |
| **Saltos de distância** | Menos saltos de repetidor primeiro |
| **Canal** | Agrupados por índice de canal |
| **via MQTT** | Agrupados por MQTT ou ouvidos pelo nó |
| **via Favorito** (predefinido) | Favoritos primeiro, depois os restantes |

## Nós por salto

Toque no ícone do histograma de saltos na barra superior da lista de nós para abrir **Nós por salto**, um gráfico de barras com quantos nós estão a cada distância de saltos (0 = direto, 1 = a um repetidor de distância, e assim por diante). Filtre o gráfico por uma janela de último contacto — **Tudo**, **1 hora**, **8 horas** ou **24 h** — para comparar a última hora com um período mais longo e avaliar o quão ocupada e espalhada está a sua mesh local.

## Detalhes do nó

Ao tocar num nó abre-se a vista de detalhes com informação completa. Ver [Métricas do nó](node-metrics) para todos os detalhes sobre métricas e telemetria.

A qualidade do sinal é avaliada em relação ao seu predefinido de modem. O mesmo SNR pode ser bom num predefinido de longo alcance e mau num mais rápido. As cores do SNR da rota e da informação de vizinhos também usam esse predefinido. O texto do RSSI tem as suas próprias cores de força; só afeta a avaliação de qualidade quando também há uma leitura do nível de ruído.

O cartão Detalhes tem o nome curto do nó, a função, a mensagem de estado, os IDs, a hora do último contacto, os saltos de distância, o tempo ligado, o SNR e o RSSI, o transporte por onde foi ouvido pela última vez, o estado de **Segurança** e a sua chave pública:

![Secção de detalhes do nó](../../assets/screenshots/nodes_detail_section.png)

Indicadores de estado em linha mostram as métricas principais de relance:

| Indicador | Captura de ecrã |
|-----------|------------|
| Qualidade do sinal | ![Sinal](../../assets/screenshots/nodes_signal_info.png) |
| Nível da bateria | ![Bateria](../../assets/screenshots/nodes_battery_info.png) |
| Número de saltos | ![Saltos](../../assets/screenshots/nodes_hops_info.png) |
| Último contacto | ![Último contacto](../../assets/screenshots/nodes_last_heard.png) |
| Distância | ![Distância](../../assets/screenshots/nodes_distance_info.png) |

### Estado de suporte do hardware

Quando o hardware de um nó é reconhecido, a vista de detalhes indica o dispositivo e marca o seu estado de suporte, retirado do registo de dispositivos do projeto original e não da aplicação:

| Marca | Significado |
| --- | --- |
| Roseta (verde) | **Suportado** — hardware que o projeto original suporta ativamente |
| Chave inglesa (azul-celeste) | **Hardware de fabricante independente** — construído e testado por um fabricante independente, mostrado como um nível próprio, tenha ou não o projeto já promovido |
| Não verificado (vermelho) | **Suportado pela comunidade** — hardware que o projeto não suporta ativamente, incluindo placas antigas |

O rótulo acompanha sempre a marca, por isso o estado nunca é transmitido só pela cor.

### Modelo 3D do dispositivo

Quando o flasher web do Meshtastic tem um modelo 3D do hardware do nó, a imagem do dispositivo no ecrã de detalhes tem uma etiqueta 3D. Toque nela para abrir o modelo em ecrã inteiro, onde um arrastar o roda. Nas versões da Google Play, **Ver no seu espaço** coloca o modelo sobre uma superfície real, em tamanho real, através do ARCore, e no Android 10 ou mais recente o botão do obturador guarda a vista em Imagens/MT_SW. As versões FOSS e de computador mostram o modelo sem a vista AR.

O modelo também pode ser rodado no navegador e no iPhone e iPad, igualmente sem a vista AR.

O botão da banana (**Banana para comparar**) coloca uma banana em tamanho real ao lado do dispositivo, no visualizador de modelos e na vista AR. A banana tem 185 mm (7,3 in) de altura, para mostrar o tamanho do dispositivo. Fica desligada sempre que abre o modelo.

### Ligações do dispositivo ("Quero um")

Quando o hardware de um nó é reconhecido, a vista de detalhes mostra uma secção recolhível **"Quero um"** com ligações para locais onde comprar ou saber mais sobre esse dispositivo: a página do produto do fabricante, as variantes do produto e anúncios regionais em mercados (como AliExpress, Amazon e revendedores suportados), filtrados para o seu país. Cada ligação abre através do serviço de redirecionamento `msh.to`. Os dispositivos sem ligações correspondentes não mostram a secção.

Um diretório completo e navegável de todas as ligações também está disponível em **Definições → Ligações de dispositivos**. O item fica oculto enquanto tiver as Definições abertas para um nó remoto.

Algumas destas são ligações de afiliado. Ambos os locais o indicam acima das ligações: as ligações de produtos podem ser de afiliado, e as compras podem render uma comissão à Meshtastic.

### Shell remota

**Abrir terminal**, no cartão **Administração** do nó, abre uma shell num nó Linux que execute `meshtasticd` 2.8.2 ou mais recente, transportada pela mesh. O nó só a aceita de um nó cuja chave pública esteja na sua lista **Segurança → Chave de administração**, a mesma lista usada pela administração remota. A shell fica desligada a não ser que o operador do nó a ative, com `DMShell: true` em `Security` no seu `config.yaml`. A aplicação inicia primeiro essa sessão de administração se não existir uma, e o título do cartão mostra se está ativa. A linha pode aparecer em qualquer nó `meshtasticd` antes de a aplicação conhecer a versão do firmware; um nó mais antigo recusa a shell ao abri-la. O terminal ocupa a janela inteira. Se o nó nunca responder, o ecrã diz isso ao fim de um minuto; um nó com a shell desligada não responde a nada.

A mesh transporta algumas centenas de bytes por segundo, e o terminal foi feito em torno disso:

- Depois de o nó ter repetido o primeiro carácter de uma linha, o que escreve aparece **sublinhado** no cursor até o nó o repetir. Num prompt que não repete, como uma palavra-passe, não se mostra nada do que escreve; no modo de linha, a caixa de comando oculta o texto e não o guarda no histórico.
- O subtítulo mostra o tempo de ida e volta medido. Quando o nó deixa de responder, uma linha no topo do terminal indica há quanto tempo foi ouvido pela última vez.
- As duas linhas de teclas extra dão **ESC**, **TAB**, setas, **HOME**, **END**, **PGUP** e **PGDN**. **CTRL** e **ALT** são fixas: toque uma vez para aplicar à tecla seguinte, duas vezes para bloquear, uma terceira vez para libertar. **CTRL** e depois **c** interrompe um comando em execução. O Ctrl e o Alt de um teclado físico funcionam como habitualmente.
- O **Modo de linha**, no menu **⋮**, dá-lhe uma caixa de comando: cada comando sai numa só transmissão, **↑** e **↓** recuperam comandos anteriores sem perguntar ao nó, e atalhos oferecem comandos comuns para um anfitrião `meshtasticd`. É a forma mais barata de usar a shell numa mesh ocupada.
- O menu **⋮** também cola a partir da área de transferência e altera o tamanho do texto.

Cores, linhas de progresso e `clear` são apresentados como num terminal de computador. Programas de ecrã inteiro como `vi` ou `top` redesenham o ecrã inteiro a cada tecla, o que a mesh não consegue transportar, por isso o terminal mostra um aviso em vez disso.

## Quando não aparece nenhum nó

A lista fica vazia até o seu nó ouvir outro nó.

- **Nenhum dispositivo ligado** — a aplicação não está ligada a um nó. Ver [Ligações](connections).
- **A procurar nós** — o nó está ligado e à escuta, mas ainda não chegou nada. Confirme que a região e o predefinido de modem correspondem à mesh à sua volta, e deixe **Incluir desconhecidos** ativo para que um nó que ainda não enviou o nome continue a aparecer. Ver [Definições — Rádio e utilizador](settings-radio-user).
- Um nó que esperava não aparece — verifique os interruptores de filtro. **Mostrar só nós diretos**, **Excluir MQTT** e **Excluir infraestrutura** ocultam, cada um, uma categoria inteira de nós.

## Temas relacionados

- [Métricas do nó](node-metrics) — painéis de telemetria detalhados para cada nó
- [Mensagens e canais](messages-and-channels) — enviar uma mensagem direta a um nó
- [Mapa e pontos de passagem](map-and-waypoints) — ver as posições dos nós no mapa
- [Descoberta local da mesh](discovery) — traceroute e informação de vizinhos para explorar a topologia
- [Medidor de sinal](signal-meter) — perceber o que significam as barras de sinal
