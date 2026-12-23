---
title: Notificações
parent: Manual do Utilizador
nav_order: 18
last_updated: 2026-12-22
description: Para que serve cada notificação da MT_SW, como silenciar um tipo sem os outros e o que pode fazer a partir de uma notificação de mensagem ou de um relógio.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Notificações

A MT_SW mostra uma notificação quando algo na rede precisa da sua atenção com a aplicação fora de vista: uma mensagem, um nó novo, uma bateria fraca ou um aviso do seu nó. Cada tipo é uma categoria de notificação própria do Android, por isso pode silenciar um e manter os restantes.

## Categorias de notificações

Para ver as categorias, toque em **Notificações da aplicação** na secção **Informação** das **Definições**. Abre-se a definição de notificações do Android para a MT_SW, onde as categorias estão em três grupos.

No iPhone/iPad, esta linha chama-se **Notificações (nas definições do iPhone)** e abre a página da aplicação nas Definições do iPhone. Tem as definições de notificação do sistema (som, avisos, distintivo, ecrã de bloqueio) e os interruptores de quais os eventos que mostram uma notificação: mensagem direta, nós novos, bateria fraca, reações, waypoints e o som com a aplicação aberta. Uma alteração nas definições do iPhone funciona de imediato, e as alterações feitas pela própria aplicação (por exemplo, o desligar automático das notificações de nós novos num evento) aparecem lá.

| Grupo | Categoria | Enviada para | Ao tocar, abre |
|---|---|---|---|
| Mensagens | Notificações de mensagens diretas | Uma mensagem enviada diretamente para si | A conversa |
| Mensagens | Notificações de mensagens de difusão | Uma mensagem num dos seus canais | O canal |
| Mensagens | Notificações de reações | Uma reação com emoji a uma mensagem numa das suas conversas | A conversa |
| Mensagens | Notificações de waypoints | Um waypoint partilhado na rede, ou a passagem por uma geocerca | O waypoint no mapa |
| Mensagens | Notificações de alerta | Um alerta crítico de um nó | A conversa |
| Rede | Notificações de nós novos | Um nó ouvido pela primeira vez | Os detalhes do nó, ou a lista de nós quando são vários novos |
| Rede | Vigilância de nós | Um nó sem sinal durante mais tempo do que o definido para ele na vigilância | Os detalhes do nó |
| Rede | Notificações de convite para a rede | Um convite para entrar numa rede mesh próxima | A Descoberta de redes locais |
| Rede | Notificações de bateria fraca (nós favoritos) | A bateria de um nó favorito a acabar | Os detalhes do nó |
| Dispositivo | Notificações de serviço | A ligação ao seu nó enquanto a aplicação corre em segundo plano | A aplicação |
| Dispositivo | Notificações de bateria fraca | A bateria do seu nó a acabar | Os detalhes do nó |
| Dispositivo | Notificações do rádio | Avisos do seu nó, como pedidos de verificação de chaves e avisos de segurança | A aplicação |
| Dispositivo | Notificações de atualização e de ligação | Uma atualização de firmware para o seu nó, ou um problema ao voltar a ligar-se a ele | Atualização de firmware, ou Ligações |

Por predefinição, as mensagens diretas, os alertas e os avisos do seu nó aparecem no ecrã, os convites para a rede e a notificação de serviço chegam sem som, e as restantes fazem som. O Android guarda tudo o que alterar numa categoria, e a aplicação não o pode repor.

As notificações de alerta tocam um som de alarme. Para que passem também pelo Não Incomodar, abra a categoria e permita que ignore o Não Incomodar, passo que o [Primeiros passos](onboarding#permissão-de-alertas-críticos) oferece durante a configuração.

Os nós novos partilham uma notificação, que os conta e lista os cinco mais recentes. Avisa no máximo uma vez a cada 15 minutos e, entre avisos, atualiza-se sem som.

A notificação de serviço fica na barra de estado enquanto a MT_SW está ligada em segundo plano. Mostra o estado da ligação e também o progresso durante uma atualização de firmware ou uma pesquisa de predefinições. No Android 16 ou mais recente pode transformá-la numa [notificação adaptativa](connections#notificações-adaptativas) que mostra a sua rede ou um nó na barra de estado.

Numa TV, a aplicação desliga-se do seu nó quando a deixa, depois de terminar qualquer atualização de firmware ou pesquisa de predefinições, e volta a ligar-se quando a abre de novo.

> ℹ️ **Nota:** A aplicação de computador não tem categorias de notificações. Em vez disso, liga e desliga as notificações nas suas próprias definições, descritas em [Preferências de notificações](desktop#preferências-de-notificação).

## Quando uma mensagem o avisa

Uma notificação reúne as mensagens recentes de cada conversa. Se uma nova mensagem acrescenta a essa notificação depende de onde estiver:

- **A ler essa conversa:** nada é publicado, porque a mensagem já está no ecrã.
- **Na aplicação, noutro ecrã:** a notificação atualiza-se sem som.
- **Em qualquer outro lugar:** a notificação atualiza-se e avisa-o conforme estiver definido a sua categoria.

Silenciar uma conversa ou um canal interrompe as respetivas notificações, exceto uma mensagem que o mencione. Silenciar um nó interrompe as notificações dele, mesmo quando o mencionar. Como silenciar está explicado em [Mensagens e canais](messages-and-channels). Um alerta crítico continua a avisá-lo enquanto lê a respetiva conversa, e só silenciá-lo o cala. Um canal silenciado no rádio fica em silêncio também no telemóvel, exceto um alerta crítico ou uma mensagem que o mencione.

## Agir a partir de uma notificação

Uma notificação de mensagem tem três ações:

- **Responder** envia uma mensagem para essa conversa sem abrir a aplicação. A notificação atualiza-se para mostrar a sua resposta.
- **Marcar como lida** limpa a contagem de não lidas da conversa e fecha a notificação.
- **👍** reage à mensagem mais recente com um polegar para cima.

No Android 11 e mais recente, uma notificação de mensagem também pode abrir-se como uma **bolha** flutuante, descrita em [Bolhas de conversa](messages-and-channels#bolhas-de-conversa).

## Num relógio

Um relógio Wear OS emparelhado com o telemóvel mostra todas as notificações da MT_SW, exceto a notificação de serviço, que o Android mantém no telemóvel porque nunca desaparece. Uma notificação de mensagem mantém as suas ações no relógio, e **Responder** aí pode oferecer respostas sugeridas. As próprias definições de notificação do relógio decidem se a MT_SW aparece nele.

## Notificações de teste

Nas Definições (computador e telemóvel) há três botões de teste: "Teste de alarme (SOS)", "Teste de aviso do rádio" e "Teste de notificação de nó novo". Mostram de imediato como são estas notificações e se chegam, sem esperar por um evento real. Um tipo que esteja desligado nas definições também não chega como teste. O teste da vigilância de nós está nos detalhes do nó.

## Tópicos relacionados

- [Mensagens e canais](messages-and-channels) — silenciar conversas e nós, bolhas e estados das mensagens
- [Primeiros passos](onboarding) — os passos de notificações e de alertas críticos da configuração
- [Atualizações de firmware](firmware) — o ecrã que uma notificação de atualização abre
- [Descoberta de redes locais](discovery) — o que um convite para a rede oferece
