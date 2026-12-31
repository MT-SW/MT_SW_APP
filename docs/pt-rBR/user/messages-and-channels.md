---
title: Mensagens e canais
parent: Guia do usuário
nav_order: 3
last_updated: 2026-12-30
description: Envie e receba mensagens, gerencie canais, configure a criptografia, pesquise conversas e use o chat rápido, reações e ações de mensagem.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Mensagens e canais

O MT_SW oferece dois modos de comunicação: **transmissões em canal** e **mensagens diretas**.

## Canais

Canais são grupos de comunicação compartilhados. Todos os nós configurados com a mesma chave de canal podem ler e enviar mensagens nesse canal.

### Canal padrão

Todo nó da malha vem com o canal padrão **LongFast**. Ele é criptografado com uma chave padrão bem conhecida, por isso qualquer pessoa na mesma predefinição pode lê-lo.

### Segurança do canal

Cada canal tem um ícone de cadeado que mostra o nível de proteção. Toque no ícone para ver a mesma explicação dentro do aplicativo.

| Ícone | O que significa |
|------|---------------|
| Cadeado verde fechado | O canal está criptografado com segurança, com uma chave AES de 128 bits ou de 256 bits. |
| Cadeado amarelo aberto | O canal não está criptografado com segurança — não usa nenhuma chave, ou usa uma chave de um byte bem conhecida — e não transporta localização precisa. |
| Cadeado vermelho aberto | Não está criptografado com segurança e transporta dados de localização precisa. |
| Cadeado vermelho aberto com selo de aviso | Não está criptografado com segurança, transporta dados de localização precisa e envia esses dados para a internet por MQTT. |

Só o tamanho da chave não muda o ícone: uma chave de 128 bits e uma de 256 bits mostram o cadeado verde.

> 🔒 **Segurança:** Sempre configure uma PSK exclusiva para comunicações privadas. O canal padrão é aberto de propósito, para que novos usuários encontrem a malha, mas você deve criar um canal separado e criptografado para qualquer assunto sensível.

### Como adicionar um canal

1. Conecte-se ao seu nó. A linha **Canais** fica acinzentada até que o aplicativo tenha uma conexão — veja [Conexões](connections).
2. Vá em **Configurações** e toque em **Canais**, em **Configuração**.
3. Toque no botão **+** para adicionar um canal. O editor abre na nova entrada.
4. Defina o nome do canal e a **PSK**, e escolha se o canal usa envio e recebimento por MQTT. Ao dar nome a um canal novo, o aplicativo gera uma chave nova de 256 bits; o ícone de atualização ao lado de **PSK** gera outra.
5. Toque em **Salvar** para fechar o editor. A alteração ainda fica só no seu celular.
6. Toque em **Enviar**, no fim da lista de canais, para gravar as alterações no nó. **Cancelar**, ou sair da tela sem tocar em **Enviar**, descarta tudo.
7. Opcional: compartilhe os canais com as pessoas que precisam de acesso — veja [Compartilhar e importar canais](#compartilhar-e-importar-canais).

Tocar em um canal existente abre o mesmo editor, onde você pode mudar o nome, a PSK, o envio e recebimento por MQTT e a precisão da posição. Em um canal que não está criptografado com segurança, **Localização precisa** fica desativada e o controle deslizante de precisão para em 15 bits. Na versão 2.7.13 ou mais nova do firmware, o editor também tem **Silenciar no rádio**, para o seu próprio nó e pela administração remota. Essa opção silencia os alertas de campainha, LED e tela do canal no rádio, e as notificações em todos os aplicativos conectados a ele, exceto um alerta crítico ou uma mensagem que mencione você. Uma mensagem com o caractere de sino ainda dispara os alertas de sino do rádio, se estiverem ativados. Na aba **Mensagens**, um canal assim mostra o ícone de silêncio, e o diálogo **Silenciar notificações** informa que ele está silenciado no rádio. Um código de canal compartilhado nunca traz o silêncio, e uma importação mantém os silêncios que o aplicativo leu por último no seu nó. Toda alteração nesta tela — adicionar, editar, apagar ou arrastar um canal para uma nova ordem — aguarda **Enviar**, do mesmo jeito.

### Compartilhar e importar canais

Na tela **Canais**, toque em **Compartilhar canais** para mostrar um código QR e um link dos canais do seu nó. No Android, compartilhar o link também anexa o código QR como imagem. No computador, **Salvar código QR** salva o código como PNG, como acontece em um navegador que não consegue compartilhar texto. Escolha o que o código faz no nó da outra pessoa antes de entregá-lo:

- **Substituir** sobrescreve todos os canais do nó dela com os seus e aplica as suas configurações LoRa.
- **Adicionar** mantém os canais e as configurações LoRa dela e acrescenta os seus.

Em um celular Android com Bluetooth, **Imprimir etiqueta** nesse diálogo imprime o código como etiqueta de canal em uma impressora de etiquetas Niimbot D110 ou B1, do mesmo jeito que um [contato é impresso como crachá](nodes#imprimindo-uma-etiqueta-de-nome). A etiqueta traz o nome do primeiro canal, a região e a predefinição, e informa se ao ler o código os canais serão adicionados ou substituídos. Um conjunto de canais cujo código QR fica denso demais para ser lido na etiqueta não é impresso; compartilhe menos canais para imprimir.

Para receber os canais de outra pessoa, use o botão de importação na mesma tela: **Ler código QR de canais compartilhados**, **Digitar URL de canais compartilhados** ou, em um celular com NFC, **Ler canais compartilhados por NFC**. O diálogo **Importar canais** lista os canais recebidos. Um código feito com **Substituir** abre com **Substituir** selecionado, e um código feito com **Adicionar** oferece só **Adicionar**; o controle **Substituir** e **Adicionar** apenas escolhe o modo: nada muda no seu nó até você tocar em **Substituir canais** ou **Adicionar canais**. Um canal que encaminha mensagens para o MQTT ou para ele, ou que compartilha sua localização, informa isso na sua linha.

- **Substituir** remove os canais do seu nó e depois lista cada configuração LoRa que vai mudar. Mudanças de envio e recebimento, como desligar a transmissão, aparecem primeiro, em um grupo próprio.
- **Adicionar** mantém os canais e as configurações LoRa do seu nó, deixa você marcar os canais recebidos que quiser e mostra quantos espaços de canal estão em uso. Se a seleção não couber, uma linha informa quantos canais novos desmarcar. Só quando o seu nó está cheio você pode desmarcar um canal que já está nele para abrir espaço, e uma linha vermelha diz quantos dos seus canais serão removidos. Um canal recebido com o mesmo nome de um dos seus, mas com chave diferente, fica marcado na sua linha.

O título e os botões **Cancelar** e de confirmação continuam visíveis enquanto a lista rola. Se a importação falhar, por exemplo porque o nó foi desconectado, uma mensagem informa isso com um botão **Tentar de novo**. Até o aplicativo ler os canais do seu nó, o diálogo avisa e nenhum dos dois botões de confirmação pode ser tocado.

Um link de canal compartilhado no MT_SW a partir de outro aplicativo, sozinho, abre o mesmo diálogo **Importar canais**. Qualquer outro texto compartilhado abre como uma mensagem para enviar.

### Canais arquivados

Uma conversa pertence ao canal em que foi feita, não ao espaço que aquele canal ocupava. Quando um canal sai do seu nó — você lê outro código QR de canal, troca a chave de um canal ou muda a predefinição do modem —, a conversa é **arquivada**, e não apagada nem mesclada com o que ocupar o espaço.

Uma conversa arquivada:

- continua na lista **Canais** com o nome que o canal tinha, abaixo dos canais do seu nó, marcada com um ícone de histórico;
- mantém todo o histórico de mensagens, pesquisável como de costume;
- é somente leitura — você não pode enviar, responder nem reagir, porque o canal não está mais no nó para enviar, e ele não é oferecido como destino de compartilhamento;
- volta automaticamente se você adicionar de novo esse mesmo canal, levando as mensagens de volta ao espaço ativo.

Mudar a predefinição do modem também arquiva o canal: a predefinição faz parte da identidade de um canal padrão, então **LongFast** e **MediumFast** são canais diferentes, mesmo que nem o nome nem a chave tenham mudado. Mudar só a região não arquiva nada.

Para remover de vez uma conversa arquivada, deslize-a para a esquerda na lista de conversas, ou toque e segure e apague-a pela barra de ações.

## Mensagens diretas

Mensagens diretas (DMs) vão para um nó específico. Quando os dois nós têm a chave pública um do outro, o seu nó criptografa a mensagem com a chave pública do outro nó, então ninguém mais na malha consegue ler — nem mesmo os nós que compartilham o seu canal. Um nó licenciado (Ham) nunca criptografa: as mensagens diretas dele saem sem criptografia, legíveis por qualquer um ao alcance, e só um nó licenciado as aceita.

A menos que o seu nó seja licenciado, ele precisa já ter a chave pública do outro nó antes de enviar uma DM. As chaves viajam dentro das informações do nó, que os nós transmitem periodicamente, então a chave geralmente chega sozinha depois que você ouve aquele nó. Até lá, um nó que tem o seu próprio par de chaves — o padrão — recusa o envio em vez de recorrer à criptografia do canal, e a mensagem mostra **Chave do destinatário indisponível**.

Uma conversa com chave pública traz um ícone de criptografia na barra superior. Um cadeado verde fechado significa que a mensagem direta está protegida por criptografia de chave pública; uma chave vermelha riscada significa que a chave pública do nó mudou e não corresponde mais à que o seu nó guardou. Toque no ícone para ver os detalhes. Esse ícone descreve a criptografia da conversa, então ele mantém os cadeados em todas as versões do firmware, em vez de mostrar os selos de assinado ou verificado da lista de nós. Uma resposta que chega criptografada com a chave de um canal, e não com criptografia de chave pública, continua na mesma conversa e traz um cadeado amarelo aberto ao lado dos seus detalhes de sinal; qualquer pessoa com essa chave de canal pode lê-la. Toque e segure a mensagem para ver os detalhes.

### Como enviar uma mensagem direta

1. Abra a aba **Mensagens** e selecione uma conversa, ou toque e segure um nó na lista de nós e escolha **Mensagem**.
2. Digite a sua mensagem e toque em **Enviar**.

Com teclado físico, Enter envia a mensagem e Shift+Enter começa uma nova linha. A tecla Enter do teclado na tela sempre começa uma nova linha.

### Como gerenciar a lista de conversas

A aba **Mensagens** lista as suas conversas. Cada linha mostra o que você precisa ver de relance, e você pode agir sobre ela diretamente:

- **Rascunhos não enviados ficam guardados.** Digite algo em uma conversa e saia sem enviar, e o texto continua lá quando você voltar. A linha mostra `Rascunho: …` no lugar da última mensagem — um rascunho não enviado é o que a linha está esperando *de você*.
- **Selo de não lidas.** Um número fica na linha até você abrir a conversa.
- **Deslize para a direita para silenciar** (deslize de novo para reativar) e **deslize para a esquerda para apagar**. Um deslize silencia até você reativar. Apagar pede confirmação; silenciar mostra uma mensagem rápida com **Desfazer**. Esses silêncios são do próprio celular; um canal silenciado no rádio continua silenciado até você desligar **Silenciar no rádio** no [editor do canal](#como-adicionar-um-canal).
- **Toque e segure para selecionar** uma ou mais conversas e use a barra de ações para **Fixar**, **Marcar como não lida**, silenciar ou apagar todas juntas. O silêncio da barra de ações abre **Silenciar notificações**, onde você escolhe **8 horas**, **1 semana** ou **Sempre**, ou **Reativar**. Quando todas as conversas selecionadas já estão fixadas, **Fixar** vira **Desafixar**. Conversas fixadas têm um marcador de fixação e sobem para o topo da **própria seção**.
- **O ícone (i) no topo da lista** abre um guia curto: o que fazem tocar, tocar e segurar e deslizar, como silenciar e o que significam as etiquetas de entrega.
- **Os tempos de silêncio são iguais em todos os lugares:** 1 hora, 24 horas, 2 dias, 1 semana, 2 semanas, 1 mês ou sempre (conversas privadas, canais e um dispositivo em um canal). Silêncios antigos de 8 horas continuam funcionando até expirar. As mensagens silenciadas continuam salvas; só as notificações e o som são desligados.
- **A lista é dividida em Canais e Mensagens diretas**, cada uma com um cabeçalho recolhível, e cada uma é ordenada separadamente — assim, uma mensagem direta fixada sobe dentro da própria seção, não acima da seção de Canais.

### Balões de conversa

No Android 11 ou mais novo, uma notificação de mensagem pode ser aberta como um **balão** flutuante que fica por cima de qualquer outra coisa que você esteja fazendo. Toque no ícone de balão na notificação para transformar uma conversa em balão; o Android lembra a escolha por conversa, e as configurações de Balões do sistema controlam se eles são oferecidos.

### Estados da mensagem

Um rótulo de estado aparece apenas sob as mensagens **que você** envia (mensagens recebidas de outras pessoas não mostram rótulo de estado):

| Estado | Significado |
|-------|---------|
| Enviando... | Na fila ou já entregue ao seu nó, ainda sem resultado. As duas etapas têm este mesmo texto, mas o ícone e a cor mudam conforme avança — uma nuvem amarela de envio enquanto está na fila, uma seta azul quando o seu nó já a recebeu |
| Entregue ao destinatário | Chegou uma confirmação de recebimento de uma mensagem direta |
| Entregue ao destinatário · comprovado | A confirmação mais forte. A confirmação trouxe uma prova que só o destinatário poderia ter gerado. Requer firmware 2.8.1 ou mais novo |
| Falha na prova de entrega | Algo confirmou a mensagem sem a chave que só o destinatário tem, então a confirmação não mostra que o destinatário recebeu |
| Entregue à malha | Para uma transmissão em canal, a mensagem chegou à malha (transmissões não têm confirmação por destinatário) |
| Retransmitida, não confirmada pelo destinatário | Para uma mensagem direta, mostrada em cor de alerta — a mensagem foi retransmitida, mas ainda não chegou nenhuma confirmação |
| Roteando pela cadeia SF++... | Sendo roteada/armazenada pela cadeia Store & Forward Plus Plus |
| Confirmada na cadeia SF++ | Entrega confirmada pela cadeia SF++ |
| Erro | A entrega falhou — toque no estado para ver o motivo específico (veja [Erros de entrega](#erros-de-entrega)) |

Toque no estado sob qualquer mensagem enviada para abrir os detalhes da entrega. Para uma mensagem com falha, ou uma mensagem direta marcada como **Retransmitida, não confirmada pelo destinatário**, escolha **Reenviar** para enviá-la de novo. A mensagem mantém o seu lugar na conversa e o estado recomeça. **Reenviar** não é oferecido para **Canal/chave não confere** ou **Mensagem grande demais para enviar**, que uma segunda tentativa não resolve, nem em uma conversa arquivada.

O mesmo diálogo informa o nó que retransmitiu: para uma mensagem de canal, o nó que a retransmitiu; para uma mensagem direta, o nó que retransmitiu a confirmação de volta, como **Confirmação retransmitida por Ridge (0x5A)**. Um pacote traz apenas o último byte do ID do nó que retransmitiu, então o nome é a melhor correspondência do aplicativo entre os nós que ele conhece, e pode estar errado. Nenhuma linha aparece quando não foi registrado nenhum retransmissor, quando a confirmação veio direto do destinatário ou quando o seu nó a recebeu por MQTT. Uma confirmação que atravessou uma ponte MQTT e depois chegou ao seu nó por LoRa informa o último retransmissor LoRa, se o seu nó roda firmware 2.7.5 ou mais novo.

### Erros de entrega

Quando uma mensagem não é entregue, o indicador de erro mostra o que deu errado:

| Erro | Significado | O que fazer |
|-------|---------|------------|
| Sem rota | Não há caminho até o nó de destino | O destinatário pode estar offline ou fora do alcance da malha. Tente mais tarde ou aproxime-se. |
| Sem interface de rádio | Nenhuma interface de rádio disponível para enviar | Verifique se o seu nó está conectado e disponível. |
| Falha ao entregar à malha | As tentativas se esgotaram. O mesmo rótulo cobre três causas — um retransmissor recusando (NAK), um simples tempo esgotado e o fim das retransmissões. Uma mensagem que um retransmissor já confirmou mantém **Entregue à malha** ou **Retransmitida, não confirmada pelo destinatário** quando as retransmissões acabam | Aproxime-se, melhore o sinal ou espere as condições melhorarem. Toque no erro para ver a causa específica. |
| Limite de envio atingido | A malha está limitando você por enviar rápido demais | Espere antes de enviar de novo. |
| Não autorizado | O destino recusou o pedido | Verifique se você tem o canal e as chaves certas para esse nó. |
| Destinatário precisa da sua chave | A criptografia da mensagem direta não pôde ser concluída porque o outro nó ainda não tem a sua chave pública | Troquem informações do nó — a chave viaja com elas. Comum em uma primeira DM para um novo contato. |
| Chave do destinatário indisponível | Você não tem a chave pública do destinatário | Espere as informações do nó dele chegarem, ou peça para ele transmiti-las. |
| Não foi possível enviar mensagem criptografada | A criptografia falhou para esta mensagem direta | Verifique se os dois nós trocaram chaves e se estão em firmware compatível. |
| Sessão de administração expirada | Uma sessão de administração remota expirou | Reabra as configurações do nó remoto para iniciar uma nova sessão. |
| Chave de administração não autorizada | O nó de destino não aceita a sua chave de administração | Verifique se a chave de administração é a mesma nos dois nós. |
| Canal/chave não confere | O canal/chave de destino não corresponde | Verifique se os dois nós usam o mesmo canal e a mesma PSK. |
| Mensagem grande demais para enviar | A mensagem excede o tamanho máximo de carga | Encurte a mensagem e tente de novo. |
| Sem resposta do aplicativo | O aplicativo ou plugin não respondeu ao pedido | Tente de novo ou verifique o estado do aplicativo ou módulo de destino. |
| Limite de ciclo de trabalho | Atingido o limite regional de tempo no ar | Espere a janela do ciclo de trabalho ser reiniciada. |
| Pedido inválido | Pedido malformado ou inválido | Tente de novo após atualizar ou reiniciar o aplicativo, se isso persistir. |

> 💡 **Dica:** A maioria dos erros de entrega se resolve sozinha. Se um nó está acessível de forma intermitente, a malha tenta de novo. Para erros de **Sem rota** persistentes, verifique se os nós roteadores intermediários estão online.

## Recursos de mensagem

### Chat rápido

Mensagens pré-configuradas para comunicação rápida, úteis quando digitar não é prático (com luvas, tela pequena, urgência):

- A linha do chat rápido fica oculta até você ativá-la. Abra uma conversa, toque no menu de três pontos na barra superior e toque em **Mostrar menu de chat rápido**. **Ocultar menu de chat rápido** guarda a linha de novo.
- A linha traz uma entrada embutida, o sino de alerta 🔔. Ela acrescenta uma mensagem de alerta com um caractere de sino, que os aplicativos compatíveis marcam como alerta. Todos os outros botões da linha são criados por você.
- Adicione, edite, reordene e apague as suas próprias entradas pelo mesmo menu de três pontos — toque em **Opções do chat rápido**.

![Opção de chat rápido](../../assets/screenshots/messages_quick_chat.png)

Cada entrada de chat rápido tem um **Nome** — o rótulo do botão, limitado a cinco caracteres, sempre em maiúsculas e preenchido automaticamente a partir do texto da mensagem — e a **Mensagem** que ela carrega. Um interruptor decide o que o toque no botão faz. Uma entrada nova começa com **Enviar na hora**, então um toque envia a mensagem imediatamente; desligue o interruptor e o rótulo muda para **Anexar à mensagem**, que coloca o texto no campo de digitação para você editar antes.

![Novo diálogo de chat rápido com nome, mensagem e interruptor de enviar na hora](../../assets/screenshots/messages_edit_quick_chat.png)

### Pesquisar mensagens

A pesquisa cobre todo o histórico de qualquer conversa, a partir da tela de conversa:

1. Abra uma conversa (um canal ou uma mensagem direta).
2. Toque no **ícone de pesquisa** na barra superior.
3. Digite no campo **Pesquisar mensagens…**. A pesquisa roda enquanto você digita, em todas as mensagens guardadas nessa conversa.
4. Use o contador **N / M** de resultados e as **setas anterior / próximo** para pular entre as ocorrências, que ficam destacadas na conversa.

![Barra de pesquisa de mensagens com contador de resultados e setas anterior/próximo](../../assets/screenshots/messages_search_bar.png)

A pesquisa fica dentro da conversa em que você a abriu e não alcança outros canais nem contatos. Ela procura nas mensagens guardadas no seu celular, então funciona offline.

### Filtro de mensagens

O menu de três pontos da conversa também leva ao filtro de mensagens, que oculta mensagens que contenham palavras que você listar. **Filtro de mensagens** abre as suas configurações, **Mostrar N filtradas** revela o que foi ocultado nesta conversa, e **Desativar filtro aqui** o desliga apenas para esta conversa. Veja [Configurações — Módulos e administração](settings-module-admin) para a lista de palavras.

### Balões de mensagem

As mensagens aparecem como balões de conversa — mensagens enviadas à direita, recebidas à esquerda. Cada balão mostra o remetente, a hora e o estado de entrega. Mensagens que são respostas incluem uma prévia citada da mensagem original acima da resposta.

### Formatação de texto

As mensagens aceitam **Markdown** inline leve. Mensagens recebidas mostram o estilo com os caracteres de sintaxe removidos:

| Tipo | Sintaxe | Aparece como |
|------|--------|------------|
| Negrito | `**negrito**` | **negrito** |
| Itálico | `*itálico*` | *itálico* |
| Tachado | `~~tachado~~` | ~~tachado~~ |
| Código inline | `` `código` `` | `código` em fonte monoespaçada |
| Link | `[texto](https://example.com)` | um **texto** que pode ser tocado |

Ao escrever, foque o campo de mensagem e digite pelo menos três caracteres para mostrar uma **barra de formatação** abaixo da entrada. Selecione um texto e toque em um estilo para envolvê-lo (toque de novo para removê-lo); sem seleção, um estilo insere um par vazio com o cursor entre os marcadores. O botão de link abre um diálogo para digitar uma URL. Enquanto você digita, o campo mostra o texto estilizado, mas a mensagem enviada ainda contém os caracteres Markdown.

A formatação vai como caracteres literais na malha, os mesmos bytes que o cliente Apple envia. Clientes que não aceitam Markdown (aplicativos antigos, clientes de firmware simples) mostram os caracteres `**`/`~~` crus. URLs, endereços de e-mail e números de telefone recebem link automaticamente, com ou sem Markdown.

### Menções

Digite `@` ao escrever para mencionar um nó — um seletor sugere contatos correspondentes conforme você digita. Em uma mensagem recebida, uma menção aparece como um chip destacado com o nome do nó; toque nele para ir direto à página de detalhes desse nó.

### Reações

Reaja às mensagens com emojis:
- **Toque e segure** uma mensagem — ou toque duas vezes nela — para abrir acima do balão uma barra de reação rápida. Abrir a barra não envia nada.
- A barra mostra, da esquerda para a direita: **Mais ações da mensagem** (os três pontos), **Mais reações** (adicionar), depois os seus emojis mais usados, o mais usado logo ao lado do botão de adicionar.
- Toque em um emoji da barra para enviá-lo; toque em **Mais reações** para abrir o seletor completo, ou em qualquer lugar fora da barra para fechá-la sem enviar. Uma reação é um pacote real da malha, então só é enviada quando você escolhe um emoji.
- As reações aparecem abaixo do balão da mensagem
- Vários usuários podem reagir à mesma mensagem
- Você pode reagir às suas próprias mensagens ou às de outras pessoas
- Toque e segure um selo de reação para abrir a mesma barra
- Toque em um selo de reação para ver quem reagiu. Uma reação recebida informa o nó que a retransmitiu, e os detalhes de entrega da sua própria reação informam o retransmissor do mesmo jeito que uma mensagem enviada

![Selos de reação com emojis exibidos abaixo de uma mensagem](../../assets/screenshots/messages_reaction.png)

As reações usam menos largura de banda da malha do que mensagens de texto completas.

### Responder

**Deslize uma mensagem para a direita** para respondê-la — o campo de escrita abre com essa mensagem citada.
Ao passar do limite de resposta, a ação fica armada; soltar antes disso faz o gesto voltar sem enviar nada.
Responder também está na folha de ações, acessada tocando e segurando e depois em **Mais ações da mensagem**.

### Separadores de dia

As mensagens são agrupadas por dia. O separador acima da primeira mensagem de cada dia mostra **Hoje** ou **Ontem** para os dois dias mais recentes, e a própria data para os mais antigos.

### Ir para o mais recente

Ao rolar uma conversa para trás, aparece um controle de ir para o mais recente. Quando chegam mensagens enquanto você está rolado para cima, ele mostra o nome do remetente mais recente e acrescenta uma contagem das outras mensagens não lidas. Essa contagem é de mensagens, não de pessoas — cinco não lidas de uma mesma pessoa aparecem como o nome dela **+4**.

### Ações de mensagem

Toque e segure ou toque duas vezes em uma mensagem para abrir a barra de reação rápida, depois toque em **Mais ações da mensagem** (o ícone de três pontos dessa barra) para abrir a folha de ações. A linha de emojis fica no topo da folha — é ali que vivem as reações. Abaixo dela, **Assinado · verificado** aparece em uma mensagem cuja assinatura o seu nó conferiu com a chave do remetente, e **Entrega comprovada**, **Falha na prova de entrega** ou **Prova de entrega não verificada** aparece quando a confirmação da sua mensagem trouxe uma prova de entrega. Seguem a hora da mensagem e o estado de entrega, e, para uma mensagem recebida, o nó que a retransmitiu até você, como **Retransmitida por Ridge (0x5A)**. Nenhum retransmissor aparece para uma mensagem ouvida diretamente do remetente ou uma que o seu nó recebeu por MQTT. Uma mensagem que atravessou uma ponte MQTT e depois chegou ao seu nó por LoRa mostra o último retransmissor LoRa, se o seu nó roda firmware 2.7.5 ou mais novo. Depois, estas ações:

- **Responder** — citar a mensagem na sua resposta
- **Copiar** — copiar o texto da mensagem para a área de transferência
- **Traduzir** — traduzir uma mensagem recebida para o idioma do seu dispositivo e alternar entre o texto original e o traduzido (somente na versão da Google Play; usa tradução no próprio aparelho). A primeira tradução para um idioma pede para baixar um modelo de idioma de uso único e informa o tamanho; depois traduz assim que o download termina. Se o download falhar, ou se a mensagem já estiver no seu idioma, o aplicativo avisa em vez de traduzir
- **Selecionar** — inicia a seleção múltipla, para agir sobre várias mensagens de uma vez
- **Silenciar mensagens deste dispositivo neste canal** — (somente canais, não nas suas próprias mensagens) escolha um tempo de silêncio na lista. As mensagens continuam salvas e visíveis; só as notificações e o som são desligados, e só naquele canal. Um pequeno ícone de alto-falante aparece ao lado do nome do dispositivo silenciado, e o mesmo item do menu vira **Reativar este dispositivo neste canal**. O silêncio sobrevive a um reinício do aplicativo
- **Apagar** — remove a mensagem deste celular. Funciona em qualquer mensagem da conversa, sua ou não, e não a remove do nó ou do celular de mais ninguém

### Prioridade da mensagem

O aplicativo envia toda mensagem que você escreve com a mesma prioridade padrão — não há nível de emergência ou alerta para escolher, e nada no aplicativo coloca uma mensagem direta acima de uma transmissão em canal. Qualquer priorização entre elas acontece no firmware, não aqui. (O aplicativo marca alguns dos seus próprios tráfegos internos, como pacotes de administração e de traceroute, como confiáveis ou de segundo plano, mas isso não é algo que você controla pelo campo de escrita.)

### Limites de mensagem

- **Tamanho máximo:** 200 bytes (cerca de 200 caracteres em texto ASCII)
- O limite de 200 bytes vale para o campo de escrita do aplicativo — o limite de carga da malha em si é de 233 bytes, então mensagens de outros remetentes (por exemplo, Funções do aplicativo) podem chegar um pouco maiores
- **Limite de envio:** a malha garante justiça no tempo no ar; um volume grande de mensagens pode ser limitado
- **Entrega:** as mensagens são reenviadas automaticamente se nenhuma confirmação chegar

## Boas práticas

- Use canais para coordenar grupos
- Use mensagens diretas para comunicação privada de pessoa para pessoa
- Mantenha as mensagens curtas — a largura de banda da malha é limitada
- Configure a criptografia para comunicações sensíveis

## Tópicos relacionados

- [Nós](nodes) — toque em um nó para iniciar uma mensagem direta
- [Configurações — Rádio e usuário](settings-radio-user) — configure a criptografia dos canais e as predefinições
- [MQTT](mqtt) — faça a ponte das mensagens de canal para a internet
- [Configuração de canais](https://meshtastic.org/docs/configuration/radio/channels) — configurações detalhadas de canal em meshtastic.org
