---
title: Primeiros passos
parent: Guia do utilizador
nav_order: 1
last_updated: 2026-12-18
description: Configuração do primeiro arranque — permissões, fluxo de introdução e próximos passos depois de ligar o seu nó.
aliases:
  - first-launch
  - setup
  - intro
---

# Primeiros passos

Esta página descreve o fluxo do primeiro arranque da aplicação Android MT_SW, para que serve cada permissão e como voltar a revê-las mais tarde.

## Primeiro arranque

Quando abre a aplicação pela primeira vez, esta guia-o por um fluxo de introdução que configura as permissões e as definições essenciais. Complete cada passo por ordem ou salte-o — nada aqui é uma oferta única. Cada permissão pode ser revista e concedida mais tarde na secção **Permissões** das **Definições** dentro da aplicação.

### Ecrã de boas-vindas

O ecrã de boas-vindas apresenta o MT_SW com três linhas de funcionalidades:

| | |
|---|---|
| **Mantenha-se ligado em qualquer lugar** | Comunique fora da rede, com os seus amigos e a sua comunidade, sem rede móvel. |
| **Crie as suas próprias redes** | Monte facilmente redes mesh privadas para uma comunicação segura e fiável em zonas remotas. |
| **Localize e partilhe posições** | Partilhe a sua localização em tempo real e mantenha o seu grupo coordenado com as funcionalidades GPS integradas. |

Toque em **Começar** para avançar pelo fluxo de configuração.

![Ecrã de boas-vindas](../../assets/screenshots/onboarding_welcome.png)

## Permissões

A aplicação pede várias permissões durante a configuração. Cada uma serve um fim específico, e algumas são necessárias para o funcionamento principal.

### Permissão de Bluetooth

O Bluetooth é o método principal de ligação entre o seu telemóvel e um nó da mesh. O ecrã **Bluetooth** mostra o que a permissão lhe permite:
- **Descoberta** — encontrar e identificar dispositivos MT_SW perto de si.
- **Configuração** — gerir sem fios as definições e os canais do seu dispositivo.

No Android 12 ou mais recente, o Android pede uma vez, para **Dispositivos próximos**, e essa única concessão cobre tanto a procura como a ligação. Sem ela, terá de usar as ligações USB ou TCP. Em hardware sem Bluetooth LE, a configuração salta este ecrã.

### Permissão de localização

> ℹ️ **Nota:** A localização não é necessária para o Bluetooth no Android 12 ou mais recente. **Android 11 e anteriores** mostram um único passo de localização, no ecrã do Bluetooth, em vez de dois — essas versões tratam uma procura Bluetooth como uma capacidade de localização, por isso a aplicação pede a Localização em vez de "Dispositivos próximos". Pedir duas vezes empurraria-o para o ponto em que o Android deixa de mostrar o diálogo (uma segunda recusa no Android 11; a caixa "Não perguntar novamente" no Android 10 e anteriores). No **Android 12 ou mais recente** as duas são separadas: "Dispositivos próximos" está declarada como `neverForLocation`, e recusar a Localização não impede de encontrar ou ligar a um nó.

O MT_SW também usa a sua localização para:
- Mostrar a sua posição no mapa da mesh
- Calcular distâncias até outros nós
- Partilhar as suas coordenadas GPS com outros membros da mesh (se ativado)

No Android 12 ou mais recente, escolha **Precisa** para partilhar a sua posição com a mesh: uma concessão aproximada ainda o mostra no mapa, mas a partilha de posição exige localização precisa.

Conceda **"Enquanto usa a aplicação"**. A aplicação não pede localização em segundo plano — `ACCESS_BACKGROUND_LOCATION` não consta do seu manifesto — por isso o Android não oferece a opção "Sempre", e as atualizações de posição acontecem enquanto a aplicação está em primeiro plano ou a correr o seu serviço em primeiro plano.

Recusar deixa o resto da aplicação a funcionar: no Android 12 ou mais recente, o Bluetooth não é afetado e só ficam desativados o mapa de posição e a partilha de posição. No Android 11 e anteriores, a procura Bluetooth também para, porque é essa a permissão a que o Android a condiciona — e os **Serviços de localização** do sistema também têm de estar ligados para a procura devolver algo.

### Permissão de notificações

As notificações avisam-no sobre:
- Mensagens recebidas dos canais e mensagens diretas
- Novos nós que entram na mesh
- Bateria fraca num nó remoto

As preferências de notificação podem ser ajustadas mais tarde nas definições do sistema Android — a aplicação cria um canal de notificação separado por categoria (mais alguns internos, como o serviço em segundo plano), por isso pode ativá-los ou silenciá-los individualmente.

### Permissão de alertas críticos

Os alertas críticos são notificações de prioridade alta que furam o Não incomodar — para alertas de emergência da mesh e mensagens urgentes.

Este passo não é um pedido de permissão em execução. Não há diálogo de conceder/recusar: o botão abre a página das definições do sistema Android para o canal **Alertas** da aplicação, onde ativa por si o comportamento de passagem. Toque em **Configurar alertas críticos** para abrir essa página, ou em **Ignorar** para avançar — pode chegar à mesma página mais tarde nas notificações do Android para o MT_SW. Este passo só aparece se tiver concedido as notificações no ecrã anterior — se as ignorar ou recusar, a configuração termina aí.

### Rever as permissões mais tarde

A secção **Permissões** das **Definições** resume o estado de cada permissão em execução. No Android 12 ou mais recente lista cinco: **Permissão de dispositivos próximos** (Bluetooth), **Permissão de localização**, **Notificações da aplicação**, **Permissão de câmara** (para ler códigos QR de canais, de contactos e de ligação) e **Permissão de rede local** (para encontrar e alcançar nós na sua rede Wi-Fi). Em hardware sem Bluetooth LE, a linha **Permissão de dispositivos próximos** fica de fora. No Android 11 e anteriores, uma única linha **Permissão de localização** cobre o Bluetooth e a localização, por isso são quatro. As duas últimas nunca são pedidas durante a configuração, apenas quando uma funcionalidade as precisa pela primeira vez.

A secção mostra *Tudo permitido* quando todas as permissões estão concedidas, *Nada precisa da sua atenção* quando algumas nunca foram pedidas, e indica uma contagem quando uma foi recusada — caso em que se expande sozinha. Toque na linha para expandir ou recolher em qualquer altura:

| Estado | O que faz tocar na linha |
|---|---|
| **Permitida** | Abre a página do sistema, para rever ou revogar |
| **Ainda não pedida** | Pede-a |
| **Recusada — toque para permitir** | Explica para que serve a permissão e volta a pedir se concordar |
| **Bloqueada — toque para abrir as definições do sistema** | O Android já não mostra o seu diálogo, por isso isto abre a página onde pode voltar a ativá-la |
| **Não necessária nesta versão do Android** | Nada — a permissão não existe no seu dispositivo |
| **Apenas aproximada** | Mostrada na linha de localização enquanto a partilha de posição está ativa e o Android concede apenas localização aproximada. A partilha exige localização precisa |

Isto importa sobretudo para as notificações. Se as recusar durante a configuração, esta linha é o caminho de volta: o Android deixa de mostrar o diálogo depois de recusar com firmeza (uma segunda recusa), altura em que esta linha passa a **Bloqueada** e o leva para a página das definições do sistema. O pedido de notificações só existe no Android 13 ou mais recente — em versões anteriores as notificações estão ativas por omissão e são geridas nas definições do próprio Android.

## Depois da configuração

Depois de conceder as permissões, a aplicação abre a interface principal. A sua primeira ação deve ser ligar-se a um nó da mesh — ver [Ligações](connections) para instruções detalhadas. Um nó que ainda não tem região LoRa abre uma configuração guiada na primeira vez que o liga — ver [Depois da primeira ligação](connections#depois-da-primeira-ligação).

> 💡 **Dica:** Se saltou alguma permissão durante a configuração, abra a secção **Permissões** das **Definições** na aplicação. Cada permissão de execução está listada aí com o seu estado atual e um caminho para a ativar — incluindo as notificações, que o sistema não volta a pedir por iniciativa própria.

As funcionalidades também pedem no contexto. No separador **Ligar**, um cartão acima da lista de dispositivos explica para que serve a permissão de Bluetooth e oferece **Conceder permissão**; quando o Android deixa de pedir, esse botão passa a **Abrir definições**.

## No Google TV

> Por agora não publicamos a versão para televisão.

A aplicação instala-se no Google TV e funciona apenas com o comando. A configuração termina depois do passo do Bluetooth. O foco aparece como um anel, e as listas de nós e de contactos abrem na primeira linha; **Voltar** a partir do conteúdo de um ecrã move para o separador ativo, e um segundo **Voltar** vai para o início. No mapa, **Selecionar** começa a deslocar com o D-pad, **Selecionar** de novo amplia, mantê-lo carregado reduz, e **Voltar** sai. Em **Canais**, cada canal tem **Subir**, **Descer** e **Apagar** ao lado.

Novo nas redes mesh? O [guia de primeiros passos](https://meshtastic.org/docs/getting-started) em meshtastic.org cobre a escolha de hardware, a configuração inicial do nó e a sua primeira mesh.

## Temas relacionados

- [Ligações](connections) — emparelhar o seu primeiro nó
- [Mensagens e canais](messages-and-channels) — enviar a sua primeira mensagem
- [Nós](nodes) — ver quem mais está na sua mesh
- [Mapa e pontos de passagem](map-and-waypoints) — ver as posições dos nós
- [Definições — Rádio e utilizador](settings-radio-user) — configurar o seu nó e o perfil de utilizador
