---
title: Notificações
parent: Guia do usuário
nav_order: 18
last_updated: 2026-12-22
description: Para que serve cada notificação do MT_SW, como silenciar um tipo sem os outros, e o que você pode fazer a partir de uma notificação de mensagem ou de um relógio.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Notificações

O MT_SW exibe uma notificação quando algo na malha precisa de você enquanto o aplicativo está fora da vista: uma mensagem, um novo nó, bateria fraca ou um aviso do seu nó. Cada tipo é uma categoria de notificação própria do Android, então você pode silenciar um e manter os outros.

## Categorias de notificação

Para ver as categorias, toque em **Notificações do aplicativo** na seção **Informações** de **Configurações**. Ele abre as configurações de notificação do Android para o MT_SW, onde as categorias ficam em três grupos.

No iPhone/iPad, esta linha se chama **Notificações (nas configurações do iPhone)** e abre a página do aplicativo nos Ajustes do iPhone. Ela tem as configurações de notificação do sistema (som, banners, selo, tela de bloqueio) e as chaves de quais eventos mostram uma notificação: mensagem direta, novos nós, bateria fraca, reações, waypoints e o som com o aplicativo aberto. Uma mudança nos Ajustes do iPhone funciona na hora, e mudanças feitas pelo próprio aplicativo (por exemplo, o desligamento automático das notificações de novos nós em um evento) aparecem ali.

| Grupo | Categoria | Enviada para | Ao tocar, abre |
|---|---|---|---|
| Mensagens | Notificações de mensagem direta | Uma mensagem enviada diretamente a você | A conversa |
| Mensagens | Notificações de transmissão | Uma mensagem em um dos seus canais | O canal |
| Mensagens | Notificações de reação | Uma reação com emoji a uma mensagem em uma das suas conversas | A conversa |
| Mensagens | Notificações de waypoint | Um waypoint compartilhado na malha, ou um cruzamento de cerca geográfica | O waypoint no mapa |
| Mensagens | Notificações de alerta | Um alerta crítico de um nó | A conversa |
| Malha | Notificações de novo nó | Um nó ouvido pela primeira vez | Os detalhes do nó, ou a lista de nós quando vários são novos |
| Malha | Vigia de nó | Um nó em silêncio por mais tempo do que o definido para ele no vigia | Os detalhes do nó |
| Malha | Notificações de convite de malha | Um convite para entrar em uma malha próxima | Descoberta de malha local |
| Malha | Notificações de bateria fraca (nós favoritos) | A bateria de um nó favorito acabando | Os detalhes do nó |
| Dispositivo | Notificações de serviço | A conexão com o seu nó enquanto o aplicativo roda em segundo plano | O aplicativo |
| Dispositivo | Notificações de bateria fraca | A bateria do seu nó acabando | Os detalhes do nó |
| Dispositivo | Notificações do rádio | Avisos do seu nó, como pedidos de verificação de chave e alertas de segurança | O aplicativo |
| Dispositivo | Notificações de atualização e conexão | Uma atualização de firmware para o seu nó, ou um problema ao reconectar a ele | Atualização de firmware, ou Conexões |

Por padrão, mensagens diretas, alertas e avisos do seu nó aparecem na tela, convites de malha e a notificação de serviço chegam sem som, e as demais tocam um som. O Android mantém o que você mudar em uma categoria, e o aplicativo não consegue desfazer isso.

As notificações de alerta tocam um som de alarme. Para que elas também passem pelo Não Perturbe, abra a categoria e permita que ela sobreponha o Não Perturbe, que é o passo que [Primeiros passos](onboarding#permissão-de-alertas-críticos) oferece durante a configuração.

Novos nós compartilham uma única notificação, que conta quantos são e lista os cinco mais recentes. Ela alerta no máximo uma vez a cada 15 minutos e se atualiza sem som nos intervalos.

A notificação de serviço permanece na barra de notificações enquanto o MT_SW está conectado em segundo plano. Ela mostra o estado da conexão e também mostra o progresso enquanto roda uma atualização de firmware ou uma busca de predefinição. No Android 16 ou mais novo você pode transformá-la em uma [notificação adaptativa](connections#notificações-adaptativas) que mostra a sua malha ou um nó na barra de status.

Em uma TV, o aplicativo desconecta do seu nó quando você sai dele, assim que qualquer atualização de firmware ou busca de predefinição tiver terminado, e reconecta quando você o abre de novo.

> ℹ️ **Observação:** O aplicativo para computador não tem categorias de notificação. Ele liga e desliga as notificações pelas próprias configurações, descritas em [Preferências de notificação](desktop#preferências-de-notificação).

## Quando uma mensagem gera notificação

Uma notificação reúne as mensagens recentes de cada conversa. Se uma nova mensagem se soma a ela depende de onde você está:

- **Lendo essa conversa:** nada é exibido, já que a mensagem já está na tela.
- **No aplicativo, em outra tela:** a notificação é atualizada sem som.
- **Em qualquer outro lugar:** a notificação é atualizada e alerta você conforme a categoria estiver configurada.

Silenciar uma conversa ou um canal interrompe as suas notificações, exceto por uma mensagem que mencione você. Silenciar um nó interrompe as notificações dele mesmo quando ele menciona você. Como silenciar está em [Mensagens e canais](messages-and-channels). Um alerta crítico ainda alerta você enquanto você lê a conversa dele, e só silenciar o cala. Um canal silenciado no rádio também fica silenciado no celular, exceto por um alerta crítico ou uma mensagem que mencione você.

## Agir a partir de uma notificação

Uma notificação de mensagem tem três ações:

- **Responder** envia uma mensagem para essa conversa sem abrir o aplicativo. Depois a notificação é atualizada para mostrar a sua resposta.
- **Marcar como lida** zera a contagem de não lidas da conversa e dispensa a notificação.
- **👍** reage à mensagem mais recente com um joinha.

No Android 11 ou mais novo, uma notificação de mensagem também pode abrir como um balão flutuante, descrito em [Balões de conversa](messages-and-channels#balões-de-conversa).

## Em um relógio

Um relógio Wear OS pareado com o seu celular mostra todas as notificações do MT_SW, exceto a notificação de serviço, que o Android mantém no celular porque ela nunca desaparece. Uma notificação de mensagem mantém as suas ações no relógio, e **Responder** ali pode oferecer respostas sugeridas. As configurações de notificação do próprio relógio decidem se o MT_SW aparece nele.

## Testar notificações

Em Configurações (computador e celular) há três botões de teste: "Testar alarme (SOS)", "Testar aviso do rádio" e "Testar notificação de novo nó". Eles mostram na hora como essas notificações são e se chegam, sem esperar um evento real. Um tipo que está desligado nas configurações também não chega como teste. O teste do vigia de nó fica nos detalhes do nó.

## Tópicos relacionados

- [Mensagens e canais](messages-and-channels) — silenciar conversas e nós, balões e estados de mensagem
- [Primeiros passos](onboarding) — os passos de notificação e de alerta crítico da configuração
- [Atualizações de firmware](firmware) — a tela que uma notificação de atualização abre
- [Descoberta de malha local](discovery) — o que um convite de malha oferece
