---
title: Primeiros passos
parent: Guia do usuário
nav_order: 1
last_updated: 2026-12-18
description: Configuração do primeiro uso — permissões, fluxo de boas-vindas e próximos passos depois de conectar o seu nó.
aliases:
  - first-launch
  - setup
  - intro
---

# Primeiros passos

Esta página cobre o fluxo do primeiro uso do aplicativo MT_SW para Android, o que cada permissão faz e como revisá-las depois.

## Primeiro uso

Quando você abre o aplicativo pela primeira vez, ele guia você por um fluxo de introdução que configura as permissões e as configurações essenciais. Conclua cada etapa na ordem ou pule-a — nada aqui é uma oferta única. Toda permissão pode ser revisada e concedida depois, na seção **Permissões** das **Configurações** dentro do aplicativo.

### Tela de boas-vindas

A tela de boas-vindas apresenta o MT_SW com três recursos:

| | |
|---|---|
| **Fique conectado em qualquer lugar** | Converse fora da rede, com amigos e a comunidade, sem sinal de celular. |
| **Crie as suas próprias redes** | Monte facilmente redes mesh privadas para uma comunicação segura e confiável em áreas remotas. |
| **Rastreie e compartilhe localizações** | Compartilhe a sua localização em tempo real e mantenha o seu grupo coordenado com os recursos de GPS integrados. |

Toque em **Começar** para avançar pela configuração.

![Tela de boas-vindas](../../assets/screenshots/onboarding_welcome.png)

## Permissões

O aplicativo pede várias permissões durante a configuração. Cada uma tem uma finalidade específica, e algumas são necessárias para o funcionamento principal.

### Permissão de Bluetooth

O Bluetooth é o principal método de conexão entre o seu celular e um nó da mesh. A tela **Bluetooth** mostra o que a permissão oferece:
- **Descoberta** — encontrar e identificar dispositivos MT_SW perto de você.
- **Configuração** — gerenciar sem fio as configurações e os canais do seu dispositivo.

No Android 12 e versões mais recentes, o Android pede uma vez, para **Dispositivos próximos**, e essa única concessão cobre tanto a busca quanto a conexão. Sem ela, você precisará usar as conexões USB ou TCP. Em hardware sem Bluetooth LE, a configuração pula esta tela.

### Permissão de localização

> ℹ️ **Observação:** A localização não é necessária para o Bluetooth no Android 12 e versões mais recentes. **Android 11 e versões anteriores** mostram uma única etapa de localização, na tela de Bluetooth, em vez de duas — essas versões tratam a busca Bluetooth como um recurso de localização, então o aplicativo pede a Localização em vez de "Dispositivos próximos". Pedir duas vezes empurraria você para o ponto em que o Android deixa de mostrar a caixa de diálogo (uma segunda recusa no Android 11; a caixa "Não perguntar novamente" no Android 10 e versões anteriores). No **Android 12 e versões mais recentes**, as duas são separadas: "Dispositivos próximos" é declarada `neverForLocation`, e recusar a Localização não impede você de encontrar ou conectar a um nó.

O MT_SW também usa a sua localização para:
- Mostrar a sua posição no mapa da mesh
- Calcular as distâncias até outros nós
- Compartilhar as suas coordenadas de GPS com outros membros da mesh (se ativado)

No Android 12 e versões mais recentes, escolha **Precisa** para compartilhar a sua posição com a mesh: uma concessão aproximada ainda mostra você no mapa, mas o compartilhamento de posição exige localização precisa.

Conceda **"Enquanto o app está em uso"**. O aplicativo não pede localização em segundo plano — `ACCESS_BACKGROUND_LOCATION` não está no manifesto dele — então o Android não oferece a opção "Sempre", e as atualizações de posição acontecem enquanto o aplicativo está em primeiro plano ou executando o seu serviço em primeiro plano.

Recusar mantém o restante do aplicativo funcionando: no Android 12 e versões mais recentes, o Bluetooth não é afetado e somente a posição no mapa e o compartilhamento de posição são desativados. No Android 11 e versões anteriores, a busca Bluetooth também para, porque é a permissão da qual o Android a faz depender — e os **Serviços de localização** do sistema também precisam estar ligados para que uma busca retorne algo.

### Permissão de notificações

As notificações avisam você sobre:
- Mensagens recebidas de canais e mensagens diretas
- Novos nós entrando na mesh
- Bateria fraca em um nó remoto

As preferências de notificação podem ser ajustadas depois nas configurações de notificação do Android — o aplicativo cria um canal de notificação separado para cada categoria (além de alguns internos, como o do serviço em segundo plano), então você pode ativá-los ou silenciá-los individualmente.

### Permissão de alertas críticos

Alertas críticos são notificações de alta prioridade que furam o modo Não perturbe — para alertas de emergência da mesh e mensagens urgentes.

Esta etapa não é um pedido de permissão em tempo de execução. Não há caixa de concessão ou recusa: o botão abre a página de configurações do sistema Android do canal de **Alertas de notificação** do aplicativo, onde você mesmo ativa o comportamento de furar o bloqueio. Toque em **Configurar alertas críticos** para abrir essa página, ou em **Pular** para seguir adiante — você pode chegar à mesma página depois, pelas configurações de notificação do Android para o MT_SW. Esta etapa aparece somente se você tiver concedido as notificações na tela anterior — se pular ou recusar, a configuração termina ali.

### Revisando as permissões depois

A seção **Permissões** das **Configurações** resume a situação de cada permissão em tempo de execução. No Android 12 e versões mais recentes, ela lista cinco: **Permissão de dispositivos próximos** (Bluetooth), **Permissão de localização**, **Notificações do aplicativo**, **Permissão de câmera** (para escanear códigos QR de canais, contatos e de conexão) e **Permissão de rede local** (para encontrar e alcançar nós na sua rede Wi-Fi). Em hardware sem Bluetooth LE, a linha **Permissão de dispositivos próximos** fica de fora. No Android 11 e versões anteriores, uma única linha **Permissão de localização** cobre o Bluetooth e a localização, então são quatro. As duas últimas nunca são pedidas durante a configuração, só quando um recurso precisa delas pela primeira vez.

A seção mostra *Tudo permitido* quando todas as permissões estão concedidas, *Nada precisa da sua atenção* quando algumas nunca foram pedidas, e indica uma quantidade quando alguma foi negada — nesse caso ela se expande sozinha. Toque na linha para expandir ou recolher a qualquer momento:

| Estado | O que tocar na linha faz |
|---|---|
| **Permitida** | Abre a página do sistema, para você revisar ou revogar |
| **Ainda não pedida** | Solicita a permissão |
| **Negada — toque para permitir** | Explica para que serve a permissão e pergunta de novo se você concordar |
| **Bloqueada — toque para abrir as configurações do sistema** | O Android não mostra mais a caixa de diálogo, então isso abre a página onde você pode reativá-la |
| **Não exigida nesta versão do Android** | Nada — a permissão não existe no seu dispositivo |
| **Somente aproximada** | Mostrada na linha de localização enquanto o compartilhamento de posição está ativo e o Android concede somente localização aproximada. O compartilhamento exige localização precisa |

Isso importa mais para as notificações. Se você recusá-las durante a configuração, esta linha é o caminho de volta: o Android deixa de mostrar a caixa de diálogo depois que você recusa com firmeza (uma segunda recusa), e nesse ponto a linha passa para **Bloqueada** e leva você à página de configurações do sistema. O pedido de notificação só existe no Android 13 e versões mais recentes — em versões anteriores, as notificações já vêm ativadas e são gerenciadas nas configurações próprias do Android.

## Depois da configuração

Depois que você concede as permissões, o aplicativo abre a interface principal. O seu primeiro passo deve ser conectar-se a um nó da mesh — veja [Conexões](connections) para instruções detalhadas. Um nó que ainda não tem região LoRa abre uma configuração guiada na primeira vez que você o conecta — veja [Depois da sua primeira conexão](connections#depois-da-sua-primeira-conexão).

> 💡 **Dica:** Se você pulou alguma permissão durante a configuração, abra a seção **Permissões** das **Configurações** no aplicativo. Toda permissão em tempo de execução aparece ali com o estado atual e um caminho para voltar a ela — inclusive as notificações, que o sistema não volta a pedir por conta própria.

Os recursos também pedem permissão no contexto. Na aba **Conectar**, um cartão acima da lista de dispositivos explica para que serve a permissão de Bluetooth e oferece o botão **Conceder permissão**; quando o Android para de pedir, esse botão passa a ser **Abrir configurações**.

## No Google TV

> Por enquanto não publicamos a versão para TV.

O aplicativo instala-se no Google TV e funciona só com o controle remoto. A configuração termina depois da etapa de Bluetooth. O foco aparece como um anel, e as listas de nós e de contatos abrem na primeira linha; **Voltar** a partir do conteúdo de uma tela leva à aba ativa, e um segundo **Voltar** vai para a tela inicial. No mapa, **Selecionar** começa a mover o mapa com o direcional, **Selecionar** de novo aproxima, segurar afasta, e **Voltar** sai. Em **Canais**, cada canal tem **Mover para cima**, **Mover para baixo** e **Excluir** ao lado dele.

Novo em redes mesh? O [guia de primeiros passos](https://meshtastic.org/docs/getting-started) no meshtastic.org aborda a escolha do hardware, a configuração inicial do nó e a sua primeira mesh.

## Tópicos relacionados

- [Conexões](connections) — emparelhe o seu primeiro nó
- [Mensagens e canais](messages-and-channels) — envie a sua primeira mensagem
- [Nós](nodes) — veja quem mais está na sua mesh
- [Mapa e waypoints](map-and-waypoints) — veja as posições dos nós
- [Configurações — Rádio e usuário](settings-radio-user) — configure o seu nó e o seu perfil de usuário
