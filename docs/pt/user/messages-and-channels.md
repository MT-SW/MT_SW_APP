---
title: Mensagens e canais
parent: Manual do Utilizador
nav_order: 3
last_updated: 2026-12-30
description: Envie e receba mensagens, gira canais, configure a encriptação, pesquise conversas e use o chat rápido, as reações e as ações sobre as mensagens.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Mensagens e canais

A MT_SW suporta dois modos de comunicação: **difusões por canal** e **mensagens diretas**.

## Canais

Os canais são grupos de comunicação partilhados. Todos os nós configurados com a mesma chave de canal podem ler e enviar mensagens nesse canal.

### Canal predefinido

Cada nó da rede mesh vem com um canal **LongFast** predefinido. É encriptado com uma chave predefinida bem conhecida, por isso qualquer pessoa na mesma predefinição o pode ler.

### Segurança do canal

Cada canal tem um ícone de cadeado que mostra o grau de proteção. Toque no ícone para ver a mesma explicação dentro da aplicação.

| Ícone | O que significa |
|------|---------------|
| Cadeado verde fechado | O canal está encriptado de forma segura, com uma chave AES de 128 bits ou de 256 bits. |
| Cadeado amarelo aberto | O canal não está encriptado de forma segura — não usa qualquer chave, ou usa uma chave de um byte bem conhecida — e não transporta localização precisa. |
| Cadeado vermelho aberto | Não está encriptado de forma segura, e o canal transporta dados de localização precisa. |
| Cadeado vermelho aberto com distintivo de aviso | Não está encriptado de forma segura, transporta dados de localização precisa e envia esses dados para a Internet por MQTT. |

O tamanho da chave, por si só, não altera o ícone: uma chave de 128 bits e uma de 256 bits mostram ambas o cadeado verde.

> 🔒 **Segurança:** Configure sempre uma PSK única para as comunicações privadas. O canal predefinido é deliberadamente aberto, para que novos utilizadores possam descobrir a rede — mas deve criar um canal encriptado à parte para tudo o que for sensível.

### Adicionar um canal

1. Ligue-se ao seu nó. A linha **Canais** fica a cinzento até a aplicação ter uma ligação — veja [Ligações](connections).
2. Vá a **Definições** e toque em **Canais** em **Configuração**.
3. Toque no botão **+** para adicionar um canal. O editor abre-se na nova entrada.
4. Defina o nome do canal e a **PSK**, e escolha se o canal usa envio e receção por MQTT. Ao dar um nome a um canal novo, é gerada uma chave nova de 256 bits; o ícone de atualização ao lado de **PSK** gera outra.
5. Toque em **Guardar** para fechar o editor. A alteração ainda fica apenas no seu telemóvel.
6. Toque em **Enviar** no fundo da lista de canais para escrever as alterações no nó. **Cancelar**, ou sair do ecrã sem tocar em **Enviar**, descarta-as.
7. Opcional: partilhe os canais com as pessoas que precisam de acesso — veja [Partilhar e importar canais](#partilhar-e-importar-canais).

Tocar num canal existente abre o mesmo editor, onde pode alterar o nome, a PSK, o envio e a receção por MQTT, e a precisão da posição. Num canal que não está encriptado de forma segura, **Localização precisa** fica desativada e o cursor de precisão para em 15 bits. Na versão 2.7.13 ou mais recente do firmware, o editor tem também **Silenciar no rádio**, para o seu próprio nó e através da administração remota. Este silencia os alertas sonoros, luminosos e de ecrã do canal no rádio, e as suas notificações em todas as aplicações ligadas a ele, exceto um alerta crítico ou uma mensagem que o mencione. Uma mensagem com um carácter de campainha continua a acionar os alertas de campainha do rádio, se estiverem ativos. No separador **Mensagens**, um canal assim mostra o ícone de silêncio, e o seu diálogo **Silenciar notificações** indica que está silenciado no rádio. Um código de canal partilhado nunca leva consigo um silêncio, e uma importação mantém os silêncios que a aplicação leu por último no seu nó. Todas as alterações neste ecrã — adicionar, editar, apagar ou arrastar um canal para uma nova ordem — esperam por **Enviar** da mesma forma.

### Partilhar e importar canais

No ecrã **Canais**, toque em **Partilhar canais** para mostrar um código QR e uma ligação para os canais do seu nó. No Android, partilhar a ligação anexa também o código QR como imagem. No computador, **Guardar código QR** grava o código como PNG, tal como acontece num navegador que não consegue partilhar texto. Escolha o que o código faz no nó da outra pessoa antes de o entregar:

- **Substituir** apaga todos os canais do nó dela e põe os seus, aplicando as suas definições LoRa.
- **Adicionar** mantém os canais e as definições LoRa dela e acrescenta os seus.

Num telemóvel Android com Bluetooth, **Imprimir etiqueta** nesse diálogo imprime o código como etiqueta de canal numa impressora de etiquetas Niimbot D110 ou B1, da mesma forma que um [contacto se imprime como crachá](nodes#imprimir-uma-etiqueta-de-nome). A etiqueta indica o primeiro canal, a sua região e predefinição, e diz se ler o código adiciona canais ou os substitui. Um conjunto de canais cujo código QR seria denso demais para ler a partir da etiqueta não é impresso; partilhe menos canais para imprimir um.

Para receber os canais de outra pessoa, use o botão de importação no mesmo ecrã: **Ler código QR de canais partilhados**, **Introduzir URL de canais partilhados** ou, num telemóvel com NFC, **Ler canais partilhados por NFC**. O diálogo **Importar canais** lista os canais recebidos. Um código feito com **Substituir** abre com **Substituir** selecionado, e um código feito com **Adicionar** oferece apenas **Adicionar**; o controlo **Substituir** e **Adicionar** escolhe apenas o modo: nada muda no seu nó até tocar em **Substituir canais** ou **Adicionar canais**. Um canal que encaminha mensagens de ou para o MQTT, ou que partilha a sua localização, diz isso na respetiva linha.

- **Substituir** remove os canais do seu nó e depois lista todas as definições LoRa que vão mudar. As alterações ao envio e à receção, como desligar a transmissão, vêm primeiro num grupo próprio.
- **Adicionar** mantém os canais e as definições LoRa do seu nó, deixa-o escolher os canais recebidos que quer, e mostra quantas posições de canal estão em uso. Se a seleção não couber, uma linha diz quantos novos canais desmarcar. Só quando o seu nó está cheio pode desmarcar um canal já existente para abrir espaço, e uma linha a vermelho diz então quantos dos seus canais serão removidos. Um canal recebido com o mesmo nome de um dos seus mas com uma chave diferente fica assinalado na respetiva linha.

O título e os botões **Cancelar** e de confirmação ficam visíveis enquanto a lista se desloca. Se a importação falhar, por exemplo porque o nó se desligou, uma mensagem di-lo com um botão **Tentar novamente**. Até a aplicação ler os canais do seu nó, o diálogo di-lo e nenhum dos botões de confirmação pode ser tocado.

Uma ligação de canal partilhada para a MT_SW a partir de outra aplicação, por si só, abre o mesmo diálogo **Importar canais**. Qualquer outro texto partilhado abre-se como uma mensagem para enviar.

### Canais arquivados

Uma conversa pertence ao canal em que decorreu, não à posição que esse canal ocupava. Quando um canal sai do seu nó — ao ler um código QR de outro canal, ao substituir a chave de um canal ou ao mudar a predefinição do modem — a conversa é **arquivada**, em vez de ser apagada ou fundida com o que ocupa a posição.

Uma conversa arquivada:

- fica na lista **Canais** com o nome que o canal tinha, abaixo dos canais do seu nó, marcada com um ícone de histórico;
- mantém todo o histórico de mensagens, pesquisável como de costume;
- é só de leitura — não pode enviar, responder ou reagir, porque o canal já não está no nó por onde enviar, e não é oferecida como destino de partilha;
- volta automaticamente se voltar a adicionar exatamente esse canal, levando as mensagens de volta para a posição ativa.

Mudar a predefinição do modem também arquiva o canal: a predefinição faz parte da identidade de um canal predefinido, por isso **LongFast** e **MediumFast** são canais diferentes, mesmo que nem o nome nem a chave tenham mudado. Mudar apenas a região não arquiva nada.

Para remover de vez uma conversa arquivada, deslize-a para a esquerda na lista de conversas, ou toque e mantenha-a premido e apague-a na barra de ações.

## Mensagens diretas

As mensagens diretas (DM) vão para um nó específico. Quando ambos os nós têm a chave pública um do outro, o seu nó encripta a mensagem com a chave pública do outro nó, por isso ninguém mais na rede a pode ler — nem sequer os nós que partilham o seu canal. Um nó licenciado (radioamador) nunca encripta: as suas mensagens diretas saem sem encriptação, legíveis por qualquer pessoa ao alcance, e só um nó licenciado as aceita.

A menos que o seu nó seja licenciado, tem de já ter a chave pública do outro nó antes de poder enviar uma DM. As chaves viajam dentro da informação do nó, que os nós difundem periodicamente, por isso a chave costuma chegar sozinha depois de ouvir esse nó. Até lá, um nó que tenha o seu próprio par de chaves — a predefinição — recusa o envio em vez de recorrer à encriptação do canal, e a mensagem mostra **Chave do destinatário indisponível**.

Uma conversa com encriptação de chave pública tem um ícone de encriptação na barra superior. Um cadeado verde fechado significa que a mensagem direta está protegida por encriptação de chave pública; uma chave vermelha riscada significa que a chave pública do nó mudou e já não corresponde à que o seu nó guardou. Toque no ícone para ver os detalhes. Este ícone descreve a encriptação da conversa, por isso mantém os cadeados em todas as versões do firmware, em vez de mostrar os distintivos de assinado ou verificado da lista de nós. Uma resposta que chega encriptada com uma chave de canal, em vez de encriptação de chave pública, fica na mesma conversa e tem um cadeado amarelo aberto ao lado dos seus detalhes de sinal; quem tiver essa chave de canal pode lê-la. Mantenha a mensagem premida para ver os detalhes.

### Enviar uma mensagem direta

1. Abra o separador **Mensagens** e escolha uma conversa, ou toque e mantenha premido um nó na lista de nós e escolha **Mensagem**.
2. Escreva a sua mensagem e toque em **Enviar**.

Num teclado físico, Enter envia a mensagem e Shift+Enter começa uma nova linha. A tecla Enter do teclado no ecrã começa sempre uma nova linha.

### Gerir a lista de conversas

O separador **Mensagens** lista as suas conversas. Cada linha mostra o que precisa de ver de relance, e pode atuar diretamente sobre ela:

- **Os rascunhos não enviados mantêm-se.** Escreva numa conversa e saia sem enviar, e o texto continua lá quando voltar. A linha mostra-o como `Rascunho: …` em vez da última mensagem — um rascunho não enviado é aquilo que a linha está a aguardar *de si*.
- **Distintivo de não lidas.** Uma contagem fica na linha até abrir a conversa.
- **Deslize para a direita para silenciar** (deslize outra vez para reativar) e **deslize para a esquerda para apagar**. Um deslize silencia até o reativar. Apagar pede confirmação primeiro; silenciar mostra uma barra com **Anular**. Estes silêncios são do próprio telemóvel; um canal silenciado no rádio fica silenciado até desligar **Silenciar no rádio** no [editor de canais](#adicionar-um-canal).
- **Toque e mantenha premido para selecionar** uma ou mais conversas, depois use a barra de ações para **Afixar**, **Marcar como não lida**, silenciar ou apagar todas de uma vez. O silenciar da barra de ações abre **Silenciar notificações**, onde escolhe **8 horas**, **1 semana** ou **Sempre**, ou **Reativar**. Quando todas as conversas selecionadas já estão afixadas, **Afixar** passa a **Desafixar**. As conversas afixadas têm um marcador de afixação e sobem para o topo da **sua própria secção**.
- **O ícone (i) no topo da lista** abre um guia breve: o que fazem o toque, o toque e manter premido e o deslizar, como silenciar, e o que significam as etiquetas de entrega.
- **As durações de silêncio são iguais em todo o lado:** 1 hora, 24 horas, 2 dias, 1 semana, 2 semanas, 1 mês ou sempre (conversas privadas, canais e um dispositivo num canal). Os silêncios antigos de 8 horas continuam a funcionar até expirarem. As mensagens silenciadas continuam a ser guardadas; só as notificações e o som ficam desligados.
- **A lista está dividida em Canais e Mensagens diretas**, cada uma com um cabeçalho que se pode recolher, e cada uma ordenada de forma independente — por isso uma mensagem direta afixada sobe dentro da sua própria secção, e não acima da secção de Canais.

### Bolhas de conversa

No Android 11 e mais recente, uma notificação de mensagem pode abrir-se como uma **bolha** flutuante que fica por cima de tudo o que estiver a fazer. Toque no ícone de bolha na notificação para promover uma conversa; o Android guarda a escolha por conversa, e as definições de Bolhas do sistema controlam se elas são oferecidas.

### Estados das mensagens

Uma etiqueta de estado aparece apenas por baixo das **suas próprias** mensagens enviadas (as mensagens recebidas de outros não mostram etiqueta de estado):

| Estado | Significado |
|-------|---------|
| A enviar... | Em fila ou já entregue ao seu nó, ainda sem resultado. As duas fases partilham este texto, mas o ícone e a cor mudam à medida que avança — uma nuvem de envio amarela enquanto está em fila, uma seta azul quando o seu nó a recebeu |
| Entregue ao destinatário | Chegou uma confirmação de uma mensagem direta |
| Entregue ao destinatário · comprovada | A confirmação mais forte. A confirmação trazia uma prova que só o destinatário poderia ter produzido. Precisa do firmware 2.8.1 ou mais recente |
| Falha na prova de entrega | Algo confirmou a mensagem sem a chave que só o destinatário tem, por isso a confirmação não mostra que o destinatário a recebeu |
| Entregue à rede | Numa difusão por canal, a mensagem chegou à rede (as difusões não têm confirmação por destinatário) |
| Retransmitida, não confirmada pelo destinatário | Numa mensagem direta, mostrada numa cor de aviso — a mensagem foi retransmitida, mas ainda não chegou nenhuma confirmação |
| A encaminhar pela cadeia SF++... | A ser encaminhada/guardada pela cadeia Store & Forward Plus Plus |
| Confirmada pela cadeia SF++ | Entrega confirmada através da cadeia SF++ |
| Erro | A entrega falhou — toque no estado para ver o motivo específico (veja [Erros de entrega](#erros-de-entrega)) |

Toque no estado por baixo de qualquer mensagem que enviou para abrir os detalhes de entrega. Numa mensagem falhada, ou numa mensagem direta marcada como **Retransmitida, não confirmada pelo destinatário**, escolha **Reenviar** para a enviar outra vez. A mensagem mantém o seu lugar na conversa e o estado recomeça. **Reenviar** não é oferecido para **Canal/chave não coincidem** ou **A mensagem é demasiado grande para enviar**, que uma segunda tentativa não resolve, nem numa conversa arquivada.

O mesmo diálogo indica o nó que retransmitiu: numa mensagem de canal, o nó que a retransmitiu, e numa mensagem direta, o nó que retransmitiu a confirmação de volta, como **Confirmação retransmitida por Ridge (0x5A)**. Um pacote transporta apenas o último byte do identificador do nó retransmissor, por isso o nome é a melhor correspondência da aplicação entre os nós que conhece, e pode estar errado. Não aparece nenhuma linha quando não foi registado nenhum retransmissor, quando a confirmação veio diretamente do destinatário, ou quando o seu nó a recebeu por MQTT. Uma confirmação que atravessou uma ponte MQTT e depois chegou ao seu nó por LoRa indica o último retransmissor LoRa, se o seu nó tiver o firmware 2.7.5 ou mais recente.

### Erros de entrega

Quando uma mensagem não é entregue, o indicador de erro mostra o que correu mal:

| Erro | Significado | O que fazer |
|-------|---------|------------|
| Sem rota | Não existe caminho até ao nó de destino | O destinatário pode estar offline ou fora do alcance da rede. Tente mais tarde ou aproxime-se. |
| Sem interface de rádio | Não há nenhuma interface de rádio disponível para enviar | Verifique se o seu nó está ligado e disponível. |
| Falha ao entregar à rede | As tentativas esgotaram-se. A mesma etiqueta cobre três causas — um retransmissor a recusar (NAK), um simples tempo esgotado e o esgotamento das retransmissões. Uma mensagem que um retransmissor já confirmou mantém **Entregue à rede** ou **Retransmitida, não confirmada pelo destinatário** quando as retransmissões se esgotam | Aproxime-se, melhore o sinal ou espere que as condições melhorem. Toque no erro para ver a causa específica. |
| Limite de pedidos | A rede está a limitar o envio por enviar depressa de mais | Espere antes de voltar a enviar. |
| Não autorizado | O destino recusou o pedido | Verifique se tem o canal e as chaves certos para esse nó. |
| O destinatário precisa da sua chave | A encriptação da mensagem direta não pôde concluir-se porque o outro nó ainda não tem a sua chave pública | Troquem informação de nó — a chave viaja com ela. Acontece com frequência numa primeira DM a um novo contacto. |
| Chave do destinatário indisponível | Não tem a chave pública do destinatário | Espere que chegue a informação do nó dele, ou peça-lhe que a difunda. |
| Não foi possível enviar a mensagem encriptada | A encriptação falhou para esta mensagem direta | Confirme se os dois nós trocaram chaves e se estão em firmware compatível. |
| Sessão de administração expirada | Uma sessão de administração remota expirou | Reabra as definições do nó remoto para iniciar uma nova sessão. |
| Chave de administração não autorizada | O nó de destino não aceita a sua chave de administração | Confirme que a chave de administração é a mesma nos dois nós. |
| Canal/chave não coincidem | O canal/chave de destino não coincide | Confirme que os dois nós partilham o mesmo canal e a mesma PSK. |
| A mensagem é demasiado grande para enviar | A mensagem excede o tamanho máximo de carga | Encurte a mensagem e tente de novo. |
| Sem resposta da aplicação | A aplicação ou o plugin não respondeu ao pedido | Tente de novo ou verifique o estado da aplicação ou módulo de destino. |
| Limite de ciclo de serviço | Atingido o limite regional de tempo de antena | Espere que a janela do ciclo de serviço se reinicie. |
| Pedido inválido | Pedido mal formado ou inválido | Tente de novo depois de atualizar ou reiniciar a aplicação, se o problema persistir. |

> 💡 **Dica:** A maioria dos erros de entrega resolve-se sozinha. Se um nó estiver alcançável de forma intermitente, a rede volta a tentar. Para erros persistentes de **Sem rota**, verifique se os nós retransmissores intermédios estão online.

## Funcionalidades das mensagens

### Chat rápido

Mensagens pré-configuradas para comunicar depressa, úteis quando escrever não é prático (com luvas, ecrã pequeno, urgência):

- A linha do chat rápido fica escondida até a ligar. Abra uma conversa, toque no menu de três pontos na barra superior e depois toque em **Mostrar menu de chat rápido**. **Ocultar menu de chat rápido** volta a guardar a linha.
- A linha tem uma entrada incorporada, o sino de alerta 🔔. Acrescenta uma mensagem de alerta que inclui um carácter de sino, que os clientes que o suportam assinalam como alerta. Todos os outros botões da linha são criados por si.
- Adicione, edite, reordene e apague as suas próprias entradas a partir do mesmo menu de três pontos — toque em **Opções do chat rápido**.

![Opção de chat rápido](../../assets/screenshots/messages_quick_chat.png)

Cada entrada do chat rápido tem um **Nome** — o rótulo do botão, com no máximo cinco caracteres, em maiúsculas, preenchido automaticamente a partir do texto da mensagem — e a **Mensagem** que transporta. Um interruptor decide o que faz o toque no botão. Uma nova entrada começa em **Enviar de imediato**, por isso um toque envia a mensagem logo; desligue o interruptor e o rótulo passa a **Acrescentar à mensagem**, que põe o texto no campo de escrita para o editar antes de enviar.

![Novo diálogo de chat rápido com nome, mensagem e interruptor de envio imediato](../../assets/screenshots/messages_edit_quick_chat.png)

### Pesquisar mensagens

A pesquisa abrange todo o histórico de qualquer conversa, a partir do ecrã de conversa:

1. Abra uma conversa (um canal ou uma mensagem direta).
2. Toque no **ícone de pesquisa** na barra superior.
3. Escreva no campo **Pesquisar mensagens…**. A pesquisa corre à medida que escreve, em todas as mensagens guardadas nessa conversa.
4. Use o contador **N / M** de resultados e as **setas anterior / seguinte** para saltar entre as correspondências, que ficam realçadas na conversa.

![Barra de pesquisa de mensagens com contador de resultados e setas anterior/seguinte](../../assets/screenshots/messages_search_bar.png)

A pesquisa fica dentro da conversa de onde a abriu e não chega a outros canais nem contactos. Procura nas mensagens guardadas no seu telemóvel, por isso funciona sem Internet.

### Filtro de mensagens

O menu de três pontos da conversa também dá acesso ao filtro de mensagens, que oculta as mensagens que contêm as palavras que indicar. **Filtro de mensagens** abre as suas definições, **Mostrar N filtradas** revela o que foi ocultado nesta conversa, e **Desativar filtro aqui** desliga-o só para esta conversa. Veja [Definições — Módulos e administração](settings-module-admin) para a lista de palavras.

### Balões de mensagens

As mensagens aparecem como balões de conversa — as mensagens enviadas à direita, as recebidas à esquerda. Cada balão mostra o remetente, a data e hora e o estado de entrega. As mensagens com respostas incluem uma pré-visualização citada da mensagem original por cima da resposta.

### Formatação de texto

As mensagens suportam **Markdown** inline, simples. As mensagens recebidas mostram o estilo com os caracteres de sintaxe retirados:

| Tipo | Sintaxe | Aparece como |
|------|--------|------------|
| Negrito | `**negrito**` | **negrito** |
| Itálico | `*itálico*` | *itálico* |
| Riscado | `~~riscado~~` | ~~riscado~~ |
| Código inline | `` `código` `` | `código` em largura fixa |
| Ligação | `[texto](https://example.com)` | um **texto** que se pode tocar |

Ao escrever, foque o campo de mensagem e escreva pelo menos três caracteres para mostrar uma **barra de formatação** por baixo do campo. Selecione texto e toque num estilo para o envolver (toque outra vez para o remover); sem seleção, um estilo insere um par vazio com o cursor entre os marcadores. O botão de ligação abre um diálogo para introduzir um URL. À medida que escreve, o campo mostra o texto estilizado, mas a mensagem que envia continua a conter os caracteres Markdown.

A formatação segue na rede como caracteres literais, os mesmos bytes que o cliente Apple envia. Os clientes que não suportam Markdown (aplicações antigas, clientes de firmware simples) mostram os caracteres `**`/`~~` em bruto. URLs, endereços de email e números de telefone são ligados automaticamente, quer use Markdown quer não.

### Menções

Escreva `@` ao compor uma mensagem para mencionar um nó — um seletor sugere os contactos correspondentes à medida que escreve. Numa mensagem recebida, uma menção aparece como um chip realçado com o nome do nó; toque nele para ir diretamente à página de detalhes desse nó.

### Reações

Reaja às mensagens com emojis:
- **Toque e mantenha premida** uma mensagem — ou toque duas vezes nela — para mostrar uma barra de reações rápidas por cima do balão. Abrir a barra não envia nada.
- A barra lê-se da esquerda: **Mais ações da mensagem** (os três pontos), **Mais reações** (adicionar), depois os seus emojis mais usados, o mais usado logo ao lado do botão de adicionar.
- Toque num emoji na barra para o enviar; toque em **Mais reações** para abrir o seletor completo, ou em qualquer sítio fora da barra para a fechar sem enviar. Uma reação é um pacote real da rede, por isso só sai quando escolhe um emoji.
- As reações aparecem por baixo do balão da mensagem
- Vários utilizadores podem reagir à mesma mensagem
- Pode reagir às suas próprias mensagens ou às dos outros
- Toque sem soltar num distintivo de reação para abrir a mesma barra
- Toque num distintivo de reação para ver quem reagiu. Uma reação recebida indica o nó que a retransmitiu, e os detalhes de entrega da sua própria reação indicam o retransmissor da mesma forma que uma mensagem enviada

![Distintivos de reações com emojis mostrados por baixo de uma mensagem](../../assets/screenshots/messages_reaction.png)

As reações usam menos largura de banda da rede do que as mensagens de texto completas.

### Responder

**Deslize uma mensagem para a direita** para lhe responder — o campo de escrita abre com essa mensagem citada.
Ultrapassar o limite de resposta ativa a ação; largar antes disso faz voltar a mensagem sem enviar nada.
Responder está também na folha de ações, a que se chega tocando e mantendo premido e depois tocando em **Mais ações da mensagem**.

### Separadores de dia

As mensagens são agrupadas por dia. O separador por cima da primeira mensagem de cada dia lê **Hoje** ou **Ontem** para os dois dias mais recentes, e a própria data para os mais antigos.

### Ir para as mais recentes

Ao recuar numa conversa aparece um controlo para ir às mensagens mais recentes. Quando chegam mensagens enquanto está mais acima, indica o remetente mais recente e acrescenta uma contagem das outras mensagens por ler. Essa contagem é de mensagens, não de pessoas — cinco mensagens não lidas de uma só pessoa aparecem como o nome dela **+4**.

### Ações sobre as mensagens

Toque e mantenha premida ou toque duas vezes numa mensagem para abrir a barra de reações rápidas, depois toque em **Mais ações da mensagem** (o ícone de três pontos dessa barra) para abrir a folha de ações. A linha de emojis fica no topo da folha — é aí que vivem as reações. Por baixo, aparece **Assinada · verificada** numa mensagem cuja assinatura o seu nó confirmou com a chave do remetente, e **Entrega comprovada**, **Falha na prova de entrega** ou **Prova de entrega não verificada** quando a confirmação da sua mensagem trouxe uma prova de entrega. Seguem a data e hora e o estado de entrega da mensagem, e, numa mensagem recebida, o nó que a retransmitiu até si, como **Retransmitida por Ridge (0x5A)**. Não aparece retransmissor numa mensagem ouvida diretamente do remetente ou numa que o seu nó recebeu por MQTT. Uma mensagem que atravessou uma ponte MQTT e depois chegou ao seu nó por LoRa mostra o último retransmissor LoRa, se o seu nó tiver o firmware 2.7.5 ou mais recente. Depois, estas ações:

- **Responder** — citar a mensagem na sua resposta
- **Copiar** — copiar o texto da mensagem para a área de transferência
- **Traduzir** — traduzir uma mensagem recebida para o idioma do seu dispositivo, e alternar entre o texto original e o traduzido (apenas na versão Google Play; usa tradução no próprio dispositivo). A primeira tradução para um idioma pede para descarregar um modelo de idioma único e indica o tamanho; depois traduz quando o descarregamento terminar. Se o descarregamento falhar, ou se a mensagem já estiver no seu idioma, a aplicação diz isso em vez de traduzir
- **Selecionar** — inicia a seleção múltipla, para atuar sobre várias mensagens de uma vez
- **Silenciar mensagens deste dispositivo neste canal** — (só em canais, não nas suas próprias mensagens) escolha a duração do silêncio na lista. As mensagens continuam a ser guardadas e visíveis; só as notificações e o som ficam desligados, e só nesse canal. Um pequeno ícone de altifalante aparece ao lado do nome do dispositivo silenciado, e a mesma entrada do menu passa a **Reativar este dispositivo neste canal**. O silêncio mantém-se depois de reiniciar a aplicação
- **Apagar** — remove a mensagem deste telemóvel. Funciona em qualquer mensagem da conversa, sua ou não, e não a remove do nó ou do telemóvel de mais ninguém

### Prioridade das mensagens

A aplicação envia todas as mensagens que escreve com a mesma prioridade predefinida — não há nenhum nível de emergência ou de alerta para escolher, e nada na aplicação coloca uma mensagem direta acima de uma difusão por canal. Qualquer priorização entre elas acontece no firmware, não aqui. (A aplicação marca algum tráfego interno próprio, como pacotes de administração e de traceroute, como fiável ou de segundo plano, mas isso não é algo que controle a partir do editor de mensagens.)

### Limites das mensagens

- **Tamanho máximo:** 200 bytes (cerca de 200 caracteres em texto ASCII)
- O limite de 200 bytes aplica-se ao editor da aplicação — o limite de carga da rede é de 233 bytes, por isso mensagens de outros remetentes (por exemplo, Funções da aplicação) podem chegar um pouco mais longas
- **Limite de pedidos:** A rede garante a justiça no tempo de antena; um volume elevado de mensagens pode ser limitado
- **Entrega:** As mensagens são reenviadas automaticamente se não chegar nenhuma confirmação

## Boas práticas

- Use canais para coordenar grupos
- Use mensagens diretas para comunicação privada de pessoa para pessoa
- Mantenha as mensagens curtas — a largura de banda da rede é limitada
- Configure a encriptação para as comunicações sensíveis

## Tópicos relacionados

- [Nós](nodes) — toque num nó para iniciar uma mensagem direta
- [Definições — Rádio e utilizador](settings-radio-user) — configure a encriptação e as predefinições dos canais
- [MQTT](mqtt) — ligue as mensagens dos canais à Internet
- [Configuração dos canais](https://meshtastic.org/docs/configuration/radio/channels) — definições detalhadas dos canais em meshtastic.org
