---
title: Nós
parent: Guia do usuário
nav_order: 4
last_updated: 2026-12-22
description: Navegue, filtre e ordene os nós da mesh — veja detalhes, qualidade do sinal, funções e ações rápidas.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Nós

A tela Nós lista todos os nós visíveis na sua mesh.

## Lista de nós

A lista de nós mostra todos os nós que o seu nó ouviu, incluindo:
- **Nome do nó** — o nome longo do nó, ou o nome de exibição que você deu a ele (veja [Nomes de exibição](#nomes-de-exibição))
- **Nome curto** — identificador de 4 caracteres
- **Qualidade do sinal** — SNR, RSSI e uma palavra de qualidade, mostrados somente para nós que o seu nó ouviu diretamente. No layout Completo, um nó alcançado por um repetidor mostra aqui o número de saltos; um nó ouvido apenas pelo MQTT não mostra nenhum dos dois
- **Último contato** — tempo desde a última comunicação
- **Distância** — distância estimada (se as posições forem compartilhadas)
- **Elevação** — altitude da última posição do nó, mostrada somente quando essa posição inclui altitude
- **Bateria** — nível de bateria do nó remoto (se a telemetria estiver ativada)

### Escolhendo o que a lista mostra

A lista tem dois modos de densidade, definidos em **Configurações → Layout de nós**. **Completo** mostra todos os campos que um nó informou e oculta os que ele não informou. **Compacto** cabe mais nós na tela e deixa você escolher os campos — **Energia**, **Hora do último contato**, **Hora relativa do último contato**, **Distância e direção**, **Saltos de distância**, **Sinal (somente direto)**, **Canal** e **Dispositivo e função**. A opção **Métricas de ambiente** vale para os dois modos. Uma prévia acima das opções mostra o efeito antes de você sair da tela.

### Dados extras abaixo de um nó

A linha extra abaixo de cada nó tem três partes, ativadas em **Configurações → Layout de nós**:

- **Métricas de ambiente** — tensão e corrente do sensor (do pacote de telemetria de ambiente ou de energia; a tensão ao lado da porcentagem da bateria não é repetida) no topo, e todos os sensores meteorológicos abaixo (temperatura, umidade, pressão, vento, chuva, luz, UV e outros). Ocupa quantas linhas forem necessárias.
- **Estatísticas extras → Éter** — com rótulos curtos (sem eles quando "Somente ícones" está ativado). Um nó com número de saltos mostra essas informações somente como ícones, à direita da linha "Saltos", sem linha extra: utilização do canal e tempo de transmissão (para nós que não são o seu, pois o seu já aparece mais acima) e o nível de ruído (com correção LNA, se configurada).
- **Estatísticas extras → Pacotes** — uma linha separada na borda direita: TX, RX, B (ruins), D (duplicados) e Przek. (retransmitidos).
- **Estatísticas extras → Hardware** — uma linha separada na borda direita: CPU, memória usada (RAM), flash e PSRAM, e a intensidade do sinal Wi-Fi do nó.

As três opções de estatísticas vêm ativadas por padrão. Só são mostrados os dados mais recentes dos pacotes do nó, sem histórico e sem medições ao vivo; se o último pacote não tinha um valor, ele é tirado de um pacote anterior. Campos que o nó não envia ficam ocultos.

Exibição: **Páginas** (uma página por vez; as páginas mudam sozinhas, e deslizar para a esquerda ou para a direita as muda manualmente e pausa a troca automática por um momento) ou **Tudo de uma vez**. A opção **Somente ícones (sem rótulos)** funciona independentemente do layout e também remove os rótulos de saltos e canal do cartão do nó (no layout completo); o botão (i) ao lado explica os ícones. A prévia nas configurações reflete todas as opções ao mesmo tempo.

### Indicadores de status do nó

| Indicador | Significado |
|-------|---------|
| Hora do último contato em verde | Nó ouvido nas últimas 2 horas |
| Hora do último contato normal | Nó não ouvido há mais de 2 horas |
| Hora do último contato em laranja com ícone de sinal riscado | Nó não ouvido desde que as configurações LoRa do seu nó mudaram, então não pode ser alcançado daqui |
| Nome riscado | Nó que você ignorou |
| ⭐ Favorito | Nó que você marcou como favorito. |

Não existe uma faixa "ausente" separada, mas o estado laranja de inalcançável tem prioridade sobre o verde: um nó pode estar online
e ainda assim ser inalcançável com as suas configurações atuais. Nós conhecidos apenas pelo MQTT
nunca são mostrados como inalcançáveis. O estado laranja exige que o seu nó tenha firmware 2.8.1
ou mais recente, a primeira versão que informa quais nós ouviu com as configurações LoRa atuais.

### Cores da bateria na lista

O nível de bateria na lista de nós tem cor para você ver a situação de energia de relance. As cores são as mesmas em todo o aplicativo:

| Cor | Nível de bateria | Significado |
|-------|---------------|---------|
| Dourado | 50% ou mais (ou energia externa) | Bom |
| Vermelho | 20% a 49% | Regular: hora de pensar em carregar |
| Roxo | abaixo de 20% | Baixo: o nó pode sair da rede em breve |

Um nó ligado à energia externa (adaptador, painel solar) aparece como totalmente carregado.

### Saúde da rede e cores

A tela **Saúde da rede** mostra como todos os nós estão ao mesmo tempo. No topo há um anel com a parcela de nós em bom estado, o número de nós em cada estado e quantos estão online. Cada aba (Energia, Sinal, Éter, Ambiente, Recursos, Tráfego, Vizinhos) tem um ícone na cor do pior nó daquela aba.

| Cor | Significado |
|-------|---------|
| Dourado | Bom |
| Vermelho | Regular |
| Roxo | Ruim |
| Branco (preto em tema claro) | Muito ruim |
| Cinza | Sem dados para avaliar |

Limites em cada aba:

- **Energia**: bom: 50% ou mais, ou energia externa; regular: 20-49%; ruim: 5-19%; muito ruim: abaixo de 5%.
- **Sinal**: a cor de um nó acompanha o seu nível de ruído (noise floor), após a correção LNA, se houver: bom abaixo de -100 dBm; regular de -100 a -90 dBm; ruim de -90 a -80 dBm; muito ruim de -80 dBm para cima. O número grande na lista é justamente esse nível de ruído. O SNR (nos gráficos, no resumo e no relatório) é avaliado como na lista de nós, pelo preset e pelas configurações do rádio, veja [Como funciona o medidor de sinal do MT_SW](signal-meter).
- **Éter** (utilização do canal): bom: abaixo de 15%; regular: 15-25%; ruim: 25-40%; muito ruim: 40% ou mais.
- **Vizinhos**: bom: 3 ou mais; regular: 2; ruim: 1; muito ruim: 0.
- **Ambiente, Recursos, Tráfego**: sem veredito de cor; o cartão mostra quantos nós informam dados.

O botão **Somente problemas** mantém apenas os nós avaliados como ruins ou muito ruins. O botão (i) na barra superior lembra essas cores e limites da aba selecionada.

Tocar em um nó abre os detalhes. Lá você vê os mesmos dados de quatro formas: **Linha** (com zonas coloridas), **Medidor**, **Barras** e **Mapa de calor**, e, para bateria, SNR e utilização do canal, também uma faixa **Tempo em cada estado**. O ícone **Resumo** na barra superior abre um resumo geral da rede com gráficos; você pode compartilhá-lo ou salvá-lo como PDF, página HTML, Markdown, texto ou CSV.

### Funções dos nós

Os nós podem ser configurados com funções diferentes que afetam o comportamento deles na mesh:

| Função | Descrição |
|------|-------------|
| Cliente | Nó padrão de usuário final |
| Cliente Base | Trata o tráfego de nós favoritos com prioridade de Roteador Tardio; todo o resto do tráfego como Cliente |
| Cliente Mudo | Recebe, mas não retransmite |
| Cliente Oculto | Igual a Cliente Mudo, e também fica oculto na lista de nós |
| Roteador | Dá prioridade ao encaminhamento de mensagens; fica acordado para retransmitir |
| Roteador Tardio | Nó de infraestrutura que retransmite uma vez, mas somente depois de todos os outros modos (oferece cobertura complementar) |
| ~~Cliente Roteador~~ | ⚠️ **Descontinuada** (removida no firmware 2.3.15) — não pode mais ser selecionada; use Roteador ou Cliente |
| ~~Repetidor~~ | ⚠️ **Descontinuada** (removida no firmware 2.7.11) — não pode mais ser selecionada; use Roteador |
| Rastreador | Otimizado para enviar a posição em intervalos regulares |
| Sensor | Otimizado para enviar telemetria |
| TAK | Interopera com sistemas TAK (envia/recebe CoT) |
| Rastreador TAK | Somente envio de posição para o TAK |
| Perdido e Achado | Envia a posição para o canal padrão como mensagem de texto em intervalos regulares, para ajudar a recuperar um nó perdido |

### Escolhendo uma função

A maioria dos usuários deve manter a função padrão **Cliente**. Considere outra função quando:

- **Roteador** — você tem um nó em local fixo e elevado, com energia confiável (telhado, topo de morro). Roteadores ficam acordados o tempo todo para retransmitir mensagens para os outros e são essenciais para ampliar a cobertura da mesh. Não use Roteador em nós portáteis alimentados por bateria.
- **Roteador Tardio** — um nó de infraestrutura que sempre retransmite pacotes uma vez, mas somente depois que todos os outros modos de roteamento tiveram a vez. Oferece cobertura complementar para grupos locais sem competir com os roteadores principais.
- **Cliente Base** — trata o tráfego de/para os seus nós favoritos com prioridade de Roteador Tardio (garantindo que essas mensagens tenham cobertura extra de retransmissão) enquanto trata todo o resto como um Cliente normal.
- **Cliente Mudo** — você quer receber o tráfego da mesh, mas não contribuir com a retransmissão. Útil para nós somente de monitoramento ou para reduzir congestionamento em áreas densas.
- **Rastreador** — um nó sem supervisão cuja única função é transmitir a posição GPS (por exemplo, um veículo, um pet ou um bem). Dorme entre as transmissões para economizar bateria.
- **Sensor** — um nó sem supervisão que informa telemetria ambiental (temperatura, umidade, qualidade do ar). Perfil de energia parecido com o do Rastreador.
- **TAK / Rastreador TAK** — só são necessários se você for interoperar com sistemas ATAK/WinTAK. Veja [Integração TAK](tak) para detalhes.

> 💡 **Dica:** A mesh funciona melhor quando a maioria dos nós é **Cliente** ou **Roteador**. Nós Cliente Mudo em excesso reduzem a resiliência da mesh; Roteadores em excesso em uma área densa podem causar congestionamento. Uma boa regra prática: um Roteador para cada 5–10 Clientes na sua área.

### Indicadores de segurança

Cada nó tem um ícone de segurança ao lado do nome na lista de nós. Toque nele para ler o que significa e escolha **Mostrar todos os significados** nessa janela para ver a legenda completa. A tela de detalhes mostra o mesmo estado por extenso, como uma linha **Segurança** que abre a mesma janela.

| Ícone | Significado | Mostrado para |
|------|-----------|-----------|
| Pessoa com escudo e check (verde) | **Contato verificado** — você verificou a chave deste nó pessoalmente, trocando códigos QR de contato, então a identidade está confirmada. É a confiança mais forte que a lista mostra. O seu próprio nó conectado também tem esse ícone | Qualquer versão de firmware |
| Ícone de nós com escudo e check (verde) | **Nó assinado** — este nó assina as suas transmissões com a chave de identidade, então a identidade dele é consistente ao longo do tempo, mas você não a verificou pessoalmente. No firmware 2.8 o ícone aparece só pela versão, antes de qualquer transmissão assinada ser ouvida | Firmware 2.8 ou mais recente, e qualquer nó cuja transmissão assinada o seu nó tenha verificado |
| 🔒 Cadeado fechado (verde) | **Criptografia de chave pública**: há uma chave pública registrada e ela confere, então mensagens diretas para este nó são criptografadas, a menos que o seu próprio nó seja licenciado | Firmware anterior a 2.8, ou sem versão informada |
| 🔓 Cadeado aberto (amarelo) | **Sem chave pública**: nenhuma chave pública foi recebida para este nó, então ele não pode receber mensagem direta, a menos que o seu próprio nó seja licenciado. Use **Solicitar informações do usuário** na página de detalhes do nó para pedir uma | Firmware anterior a 2.8, ou sem versão informada |
| Chave riscada (vermelho) | **Chave pública não confere** — chegou uma chave diferente para este nó depois que uma já estava registrada. Investigue antes de confiar | Qualquer versão de firmware |

Todo nó com firmware 2.8 ou mais recente assina as suas transmissões, então, nesse firmware, o estado assinado é a referência e os cadeados não são mostrados.

Mensagens diretas usam criptografia de chave pública, então o seu nó precisa da chave pública do outro nó antes de poder enviar uma. Ele recusa o envio em vez de voltar para a criptografia de canal. Um nó licenciado (Ham) não precisa de chave: ele nunca criptografa, então as mensagens diretas dele saem sem criptografia, e só um nó licenciado as aceita. As chaves chegam dentro das informações do nó, por isso um cadeado aberto normalmente se resolve sozinho quando esse nó é ouvido corretamente.

Uma divergência nunca substitui a chave que você já tem. O aplicativo mantém a primeira chave registrada e recusa a nova, como faz o firmware, para que um nó perdido ou hostil não quebre silenciosamente a mensagem criptografada com um contato. A página de detalhes do nó mostra as duas chaves, **Chave pública registrada** e **Nova chave pública**; toque e segure qualquer uma delas para copiar.

No firmware 2.8, o número do nó é derivado da chave pública, mas uma chave que produz um número escolhido é fácil de gerar, então um número que confere não prova nada. Quando as duas chaves produzem o número do nó, o aviso informa isso.

Compare as duas chaves com o dono antes de confiar em qualquer uma delas. Só depois que o dono confirmar a nova chave, por exemplo após redefinir um nó com firmware anterior a 2.8, toque e segure o nó com o rádio conectado, escolha **Remover** e deixe os dois nós trocarem chaves de novo. Remover antes disso significa que o seu nó vai confiar na primeira chave que ouvir, que pode não ser a chave do dono.

## Ações rápidas

Na lista de nós, você pode:
- **Tocar** em um nó para ver a página de detalhes
- **Tocar e segurar** para ações rápidas:
  - **Mensagem**, para abrir uma mensagem direta
  - **Definir nome de exibição**, para dar ao nó um [nome local](#nomes-de-exibição)
  - **Adicionar aos favoritos** ou **Remover dos favoritos**
  - **Silenciar notificações** ou **Reativar notificações**, mostrado somente quando o seu próprio nó informou firmware 2.7.18 ou mais recente
  - **Rota de rastreamento**, que mostra **Rota de rastreamento em** *N* **s** e fica desativada por 10 segundos após qualquer pedido de rastreamento
  - **Abrir bússola**, para um nó com posição
  - **Abrir visão de mesh**, para um nó com posição em um telefone que suporta a [visão AR da mesh](map-and-waypoints#visão-ar-da-malha)
  - **Ignorar** ou **Remover dos ignorados**
  - **Remover**

Enquanto um nó está ignorado, as ações de favorito, mensagem, rota de rastreamento e remoção ficam desativadas.

Toque e segure **o seu próprio nó** e você recebe um menu próprio, só com estas ações, cada uma mostrada somente com o nó conectado:

- **Atualizar status** abre a tela de configurações do usuário com o cursor já no campo Mensagem de status. Exige firmware 2.7.20 ou mais recente com o módulo de Mensagem de status incluído. Veja [Configurações — Rádio e usuário](settings-radio-user) para o próprio campo.
- **Editar nome** abre [Configurações - Rádio e usuário](settings-radio-user), onde você muda o nome que o seu nó transmite para todos.
- **Compartilhar contato** abre a [janela de contato](#compartilhando-um-contato), no firmware 2.6.8 ou mais recente.

## Compartilhando um contato

Na tela de detalhes de um nó, toque em **Compartilhar contato** para gerar um link e um código QR para esse nó. Na mesma janela, **Compartilhar link** abre a folha de compartilhamento do Android com o código QR anexado como imagem, para que a pessoa que recebe possa escaneá-lo em outra tela (no computador, **Salvar código QR** salva o código como PNG), **Gravar em etiqueta NFC** salva o contato em uma etiqueta NFC gravável, e **Copiar** coloca o link na área de transferência. Enquanto essa janela estiver aberta e na frente, o telefone também oferece o mesmo link a qualquer leitor NFC, para que alguém possa pegar o contato encostando o celular no seu, sem nenhuma etiqueta.

Compartilhar o seu próprio contato dessa forma o marca como verificado pessoalmente, então quem importar vê o ícone **Contato verificado** em vez do ícone de assinado. Repassar o contato de outra pessoa transmite somente o que o seu aplicativo já tinha registrado sobre ela.

### Imprimindo uma etiqueta de nome

Em um telefone Android com Bluetooth, **Imprimir etiqueta** na mesma janela imprime o contato como etiqueta de nome em uma impressora de etiquetas Niimbot D110 carregada com etiquetas recortadas de 12 mm, ou em uma Niimbot B1 carregada com etiquetas recortadas de 50 mm de largura. A etiqueta traz o código QR do contato, o nome curto e longo e o ID do nó. Na D110, um nome curto que seja um único emoji fica à direita, como um alfinete, e o nome longo vira a linha grande.

A folha de impressão mostra a etiqueta como ela será impressa. Escolha **Comprimento da etiqueta** para combinar com o rolo: 30 mm ou 40 mm na D110, onde uma etiqueta de 40 mm acrescenta uma faixa de cabeçalho, e 30 mm, 50 mm redonda ou 80 mm na B1. A B1 imprime um cartão com uma faixa de cabeçalho no topo, os nomes e o ID do nó à esquerda e o código QR à direita; o cartão de 80 mm é o mesmo, só que maior. Uma etiqueta redonda tem a faixa no topo, o nome curto sobre o código QR, e o nome longo e o ID do nó embaixo. A folha monta a etiqueta para a D110 até que uma B1 tenha sido conectada, e daí em diante para a impressora usada por último. Ligue a impressora, feche o aplicativo Niimbot se ele estiver aberto, toque na impressora quando ela aparecer em **Impressora** e depois toque em **Imprimir**. O aplicativo lembra o comprimento e a impressora, e conecta-se de novo a ela na próxima vez que estiver ligada e a folha estiver aberta. A impressora tem a sua própria conexão Bluetooth, então o seu nó continua conectado.

Um nome longo que deixaria o código QR denso demais para escanear é encurtado somente dentro do código, não na etiqueta. Um nome longo demais para caber na etiqueta é cortado com reticências (…). Quando a impressora para, a folha informa o motivo, como tampa aberta ou falta de etiquetas.

Para adicionar o contato de outra pessoa, use o botão de importar na lista de nós e escolha **Escanear código QR de contato compartilhado**, **Escanear NFC de contato compartilhado** ou **Informar URL de contato compartilhado**. O aplicativo pede que você confirme com **Importar contato compartilhado?** e avisa quando o contato já é um que você tem.

## Nomes de exibição

Você pode dar a qualquer nó um nome de exibição local, que substitui o nome longo dele na lista de nós, nos detalhes do nó, nas mensagens, nas notificações, nos mapas e no widget de rastreador de nós. Defina-o pelo menu de toque e segure do nó (**Definir nome de exibição**) ou pelo cartão **Nome de exibição** nos detalhes do nó. Salvar um nome vazio o remove. Os nomes são limitados a 36 bytes de UTF-8, o mesmo limite do aplicativo da Apple.

O avatar sempre mostra o nome curto transmitido pelo nó. Enquanto um nome de exibição estiver definido, os detalhes do nó mostram o nome longo transmitido em uma linha **Nome longo** abaixo do nome, para que o nome real continue legível.

Os nomes de exibição são guardados somente neste dispositivo. Eles nunca são enviados pela mesh nem entregues a outro aplicativo, então códigos QR, compartilhamento de contatos, abrir uma posição em um app de mapas, e as exportações de mensagens, banco de nós e GPX usam sempre o nome real do nó. Os backups do aplicativo incluem os nomes de exibição, assim como as anotações. Remover um nó também remove o nome de exibição dele.

O seu próprio nó também pode ter um nome de exibição, pelo cartão **Nome de exibição**. O item **Editar nome** do menu de toque e segure do seu próprio nó faz outra coisa: muda o nome que o seu nó transmite para todos.

## Filtrando e ordenando

### Busca por texto

Digite no campo **Filtrar** para filtrar os nós pelo nome longo, nome curto, ID do nó (em hexadecimal ou decimal) ou mensagem de status. A lista atualiza enquanto você digita, e a linha acima do campo conta os nós online, mostrados e no total.

### Opções de filtro

O botão de ordenação no fim do campo de busca abre um menu com as opções de ordenação em **Ordenar por** e estas opções em **Filtrar por**.

| Filtro | Descrição |
|--------|-------------|
| **Ocultar nós offline** | Mostra somente nós ouvidos nas últimas 2 horas |
| **Mostrar somente nós diretos** | Mostra somente nós que o seu nó ouviu diretamente pelo LoRa, sem repetidor no meio. Nós ouvidos pelo MQTT ficam de fora |
| **Incluir desconhecidos** | Mostra nós que ainda não enviaram informações do usuário. **Ativado por padrão**, para que um nó ouvido antes de suas informações chegarem continue visível; eles têm um selo marcando-os como incompletos, e não podem receber mensagem direta até que as informações do usuário tragam uma chave pública, a menos que o seu próprio nó seja licenciado, e nesse caso só um nó licenciado aceita a mensagem |
| **Excluir infraestrutura** | Oculta nós com função de infraestrutura (Roteador, Roteador Tardio, Cliente Base e nós Repetidor antigos) e qualquer nó que não possa receber mensagens, seja qual for a função |
| **Excluir MQTT** | Oculta nós ouvidos somente pela ponte de internet MQTT |
| **Ocultar nós não ouvidos** | Oculta nós que o seu próprio nó não ouviu desde que as configurações LoRa mudaram. Desativado por padrão, e não faz nada a menos que o seu nó tenha firmware 2.8.1 ou mais recente |
| **Somente assinados** | Mostra somente nós cujas transmissões assinadas o seu nó realmente ouviu e verificou. Mais rigoroso que o ícone: um nó 2.8 aparece como assinado pela versão do firmware antes de qualquer transmissão assinada chegar, e um contato verificado pessoalmente em firmware mais antigo não é assinado de jeito nenhum |
| **Somente criptografados** | Mostra nós com uma chave pública correspondente registrada, a chave que uma mensagem direta criptografada precisa. Um nó com divergência de chave fica de fora |
| **Mostrar somente nós ignorados** | Substitui a lista pelos nós que você ignorou. Todos os outros nós ficam ocultos enquanto isso estiver ativo, e um aviso aparece no topo da lista para você voltar |

### Nós não ouvidos nas suas configurações atuais

Quando as configurações LoRa do seu nó mudam — um preset, região ou faixa de frequência diferente — os nós ouvidos
com as configurações antigas continuam na lista, mas não podem mais ser alcançados. No firmware 2.8.1 ou mais recente,
o aplicativo os marca com uma hora de último contato em laranja e um ícone de sinal riscado, e mostra um aviso no topo
da lista: **N nós não ouvidos nas suas configurações LoRa atuais**. A contagem deixa de fora os seus favoritos,
o seu próprio nó e os nós ouvidos somente pelo MQTT.

O aviso oferece duas ações:

- **Manter** dispensa o aviso e deixa todos os nós no lugar. O aplicativo lembra a escolha de cada um desses nós,
  então o aviso só volta para nós que você não manteve. Um nó mantido que o seu nó ouve de novo é esquecido,
  e é contado de novo após uma mudança posterior de configurações.
- **Remover** pede confirmação e depois apaga todos os nós contados pelo aviso.

**Remover** é uma exclusão em massa e não há como desfazer, então use **Manter** se você espera voltar às configurações antigas.
Nós removidos reaparecem se o seu nó os ouvir de novo.

A opção **Ocultar nós não ouvidos** faz a mesma ocultação sem apagar nada.

### Opções de ordenação

| Ordenação | Descrição |
|------|-------------|
| **Último contato** | Nós ouvidos mais recentemente primeiro |
| **A-Z** | Ordenados pelo nome longo do nó |
| **Distância** | Nós mais próximos primeiro (requer compartilhamento de posição) |
| **Saltos de distância** | Menos saltos de repetidor primeiro |
| **Canal** | Agrupados pelo índice do canal |
| **via MQTT** | Agrupados entre MQTT e ouvidos pelo nó |
| **via Favorito** (padrão) | Nós favoritos primeiro, depois o resto |

## Nós por salto

Toque no ícone do histograma de saltos na barra superior da lista de nós para abrir **Nós por salto**, um gráfico de barras com quantos nós estão em cada distância de salto (0 = direto, 1 = um repetidor de distância, e assim por diante). Filtre o gráfico por uma janela de último contato — **Tudo**, **1 hora**, **8 horas** ou **24 h** — para comparar a última hora com um período mais longo e avaliar o quão movimentada e espalhada está a sua mesh local.

## Detalhes do nó

Tocar em um nó abre a visão de detalhes com informações completas. Veja [Métricas do nó](node-metrics) para todos os detalhes sobre métricas e telemetria.

A qualidade do sinal é avaliada de acordo com o seu preset do modem. O mesmo SNR pode ser bom em um preset de longo alcance e ruim em um mais rápido. As cores de SNR de rota de rastreamento e de informações de vizinhos também usam esse preset. O texto de RSSI tem suas próprias cores de intensidade; ele afeta a avaliação de qualidade somente quando uma leitura de nível de ruído também está disponível.

O cartão de Detalhes traz o nome curto do nó, a função, a mensagem de status, os IDs, a hora do último contato, os saltos de distância, o tempo de atividade, SNR e RSSI, o transporte pelo qual foi ouvido por último, o estado de **Segurança** e a chave pública dele:

![Seção de detalhes do nó](../../assets/screenshots/nodes_detail_section.png)

Indicadores de status na linha mostram as principais métricas de relance:

| Indicador | Captura de tela |
|-----------|------------|
| Qualidade do sinal | ![Sinal](../../assets/screenshots/nodes_signal_info.png) |
| Nível da bateria | ![Bateria](../../assets/screenshots/nodes_battery_info.png) |
| Número de saltos | ![Saltos](../../assets/screenshots/nodes_hops_info.png) |
| Último contato | ![Último contato](../../assets/screenshots/nodes_last_heard.png) |
| Distância | ![Distância](../../assets/screenshots/nodes_distance_info.png) |

### Situação de suporte ao hardware

Quando o hardware de um nó é reconhecido, a visão de detalhes informa o nome do dispositivo e marca a situação de suporte, tirada do registro de dispositivos do projeto original e não do aplicativo:

| Marca | Significado |
| --- | --- |
| Roseta (verde) | **Suportado** — hardware que o projeto original suporta ativamente |
| Chave inglesa (azul-céu) | **Hardware de fabricante independente** — construído e testado por um fabricante independente, mostrado como um nível próprio, tenha ou não o projeto promovido ainda |
| Não verificado (vermelho) | **Suportado pela comunidade** — hardware que o projeto não suporta ativamente, incluindo placas antigas |

O rótulo sempre acompanha a marca, então a situação nunca é transmitida só pela cor.

### Modelo 3D do dispositivo

Quando o instalador web da Meshtastic tem um modelo 3D do hardware do nó, a imagem do dispositivo na tela de detalhes tem um selo 3D. Toque nele para abrir o modelo em tela cheia, onde um arrasto o gira. Em versões do Google Play, **Ver no seu espaço** coloca o modelo em uma superfície real, em tamanho real, pelo ARCore, e no Android 10 ou mais recente o botão do obturador salva a visão em Imagens/MT_SW. As versões FOSS e de desktop mostram o modelo sem a visão AR.

O modelo também pode ser girado no navegador e no iPhone e iPad, igualmente sem a visão AR.

O botão de banana (**Banana para escala**) coloca uma banana em tamanho real ao lado do dispositivo, no visualizador de modelos e na visão AR. A banana tem 185 mm (7,3 in) de altura, então mostra o tamanho do dispositivo. Ela fica desligada toda vez que você abre o modelo.

### Links do dispositivo ("Quero um")

Quando o hardware de um nó é reconhecido, a visão de detalhes mostra uma seção recolhível **"Quero um"** com links para lugares onde comprar ou saber mais sobre esse dispositivo: a página de produto do fabricante, variantes do produto e anúncios de marketplaces regionais (como AliExpress, Amazon e lojas parceiras), filtrados para o seu país. Cada link abre pelo serviço de redirecionamento `msh.to`. Dispositivos sem links correspondentes não mostram a seção.

Um diretório completo e navegável de todos os links também fica disponível em **Configurações → Links de dispositivos**. O item fica oculto enquanto você estiver com as Configurações abertas para um nó remoto.

Alguns desses são links de afiliados. Os dois lugares avisam isso acima dos links: links de produtos podem ser de afiliados, e compras podem render uma comissão para a Meshtastic.

### Shell remoto

**Abrir terminal**, no cartão **Administração** do nó, abre um shell em um nó Linux que roda `meshtasticd` 2.8.2 ou mais recente, transportado pela mesh. O nó aceita somente de um nó cuja chave pública esteja na lista **Segurança → Chave de administrador** dele, a mesma lista que a administração remota usa. O shell fica desligado a menos que o operador do nó o ative, com `DMShell: true` em `Security` no `config.yaml` dele. O aplicativo inicia primeiro a sessão de administrador, se ainda não houver uma, e o título do cartão mostra se ela está ativa. A linha pode aparecer em qualquer nó `meshtasticd` antes de o aplicativo conhecer a versão do firmware; um nó mais antigo recusa o shell quando ele é aberto. O terminal ocupa a janela inteira. Se o nó nunca responder, a tela avisa depois de um minuto; um nó com o shell desligado não responde nada.

A mesh transporta algumas centenas de bytes por segundo, e o terminal foi feito em torno disso:

- Depois que o nó repetir o primeiro caractere de uma linha, o que você digitar aparece **sublinhado** no cursor até o nó devolvê-lo. Em um prompt que não repete, como o de senha, nada do que você digita é mostrado; no modo de linha, a caixa de comando mascara o texto e o mantém fora do histórico.
- O subtítulo mostra o tempo de ida e volta medido. Quando o nó para de responder, uma linha no topo do terminal diz há quanto tempo ele foi ouvido pela última vez.
- As duas linhas de teclas extras trazem **ESC**, **TAB**, setas, **HOME**, **END**, **PGUP** e **PGDN**. **CTRL** e **ALT** são fixas: toque uma vez para aplicar à próxima tecla, duas vezes para travar, uma terceira vez para soltar. **CTRL** e depois **c** interrompe um comando em execução. O Ctrl e o Alt de um teclado físico funcionam normalmente.
- **Modo de linha**, no menu **⋮**, dá a você uma caixa de comando: cada comando sai em uma única transmissão, **↑** e **↓** recuperam comandos anteriores sem consultar o nó, e atalhos oferecem comandos comuns para um host `meshtasticd`. É a forma mais barata de usar o shell em uma mesh ocupada.
- O menu **⋮** também cola da área de transferência e muda o tamanho do texto.

Cores, linhas de progresso e `clear` são exibidos como em um terminal de computador. Programas de tela cheia como `vi` ou `top` redesenham a tela inteira a cada tecla, o que a mesh não consegue transportar, então o terminal mostra um aviso no lugar.

## Quando nenhum nó aparece

A lista fica vazia até que o seu nó ouça outro nó.

- **Nenhum dispositivo conectado** — o aplicativo não está conectado a um nó. Veja [Conexões](connections).
- **Procurando nós** — o nó está conectado e escutando, mas ainda nada chegou. Confira se a região e o preset do modem dele combinam com a mesh ao seu redor, e deixe **Incluir desconhecidos** ativado para que um nó que ainda não enviou o nome dele continue aparecendo. Veja [Configurações — Rádio e usuário](settings-radio-user).
- Um nó que você espera não aparece — confira as opções de filtro. **Mostrar somente nós diretos**, **Excluir MQTT** e **Excluir infraestrutura** cada uma oculta uma categoria inteira de nós.

## Tópicos relacionados

- [Métricas do nó](node-metrics) — painéis de telemetria detalhados de cada nó
- [Mensagens e canais](messages-and-channels) — enviar uma mensagem direta para um nó
- [Mapa e waypoints](map-and-waypoints) — ver as posições dos nós no mapa
- [Descoberta da mesh local](discovery) — rota de rastreamento e informações de vizinhos para explorar a topologia
- [Medidor de sinal](signal-meter) — entender o que as barras de sinal significam
