---
title: Aplicativo para computador
parent: Guia do usuário
nav_order: 14
last_updated: 2026-12-27
description: Instale e use o aplicativo MT_SW para computador no Linux, macOS e Windows — conexões, paridade de recursos e atalhos de teclado.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# Aplicativo para computador

Esta página explica como instalar o aplicativo MT_SW para computador, conectar um nó e como ele se diferencia do Android. O aplicativo para computador compartilha o seu código principal com o Android por meio do Kotlin Multiplatform, então a maioria dos recursos funciona igual no Linux, macOS e Windows.

## Instalação

### Linux

- Baixe o pacote `.deb`, `.rpm` ou `.AppImage` na [página de versões](https://github.com/meshtastic/Meshtastic-Android/releases). Cada um vem em uma versão x86_64 e em uma versão arm64 (aarch64).
- O `.deb` recomenda o pacote `fonts-noto-color-emoji`. Os emojis são desenhados com as fontes do sistema, então, em um desktop mínimo sem fonte de emoji colorida, como o Raspberry Pi OS, instale-a, ou os emojis aparecem como quadrados. Ele também recomenda `libnotify4`, necessário para as notificações da área de trabalho. `.rpm` e `.AppImage` não trazem essas recomendações.
- Ou instale pelo Flathub: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Ou compile a partir do código-fonte usando `./kotlin run -m desktopApp`

### macOS

- Baixe o pacote `.dmg` na [página de versões](https://github.com/meshtastic/Meshtastic-Android/releases). Ele é feito apenas para Apple silicon.
- Ou compile a partir do código-fonte

### Windows

- Baixe o instalador `.msi` ou `.exe` na [página de versões](https://github.com/meshtastic/Meshtastic-Android/releases). Ambos são versões x64.
- Ou compile a partir do código-fonte

## Conectando o seu nó

Os três tipos de transporte ficam na aba **Conectar**, igual no Android. Escolha um com o seletor de transporte. Veja [Conexões](connections) para o passo a passo completo.

### USB serial (principal)

O método de conexão mais confiável no computador:

Conecte o seu nó por USB, selecione **USB** no seletor de transporte e clique na porta serial do nó na lista. A lista se atualiza sozinha quando as portas aparecem e desaparecem.

### TCP/IP

Para nós conectados à rede, selecione **Rede** no seletor de transporte e depois:

1. Ative **Buscar dispositivos na rede** e clique em um nó que a busca encontrar, ou
2. Clique em **Adicionar dispositivo manualmente…** e digite o endereço IP ou o nome do host e a porta do nó (padrão: `4403`).

### Bluetooth (BLE)

O Bluetooth Low Energy é compatível com o computador pela biblioteca [Kable](https://github.com/JuulLabs/kable):

1. Confirme que o seu sistema tem um adaptador Bluetooth e selecione **Bluetooth** no seletor de transporte.
2. Clique em **Buscar dispositivos Bluetooth** e depois selecione o seu nó na lista.

## Paridade de recursos

| Recurso | Android | Computador | Observações |
|---------|---------|---------|-------|
| Mensagens | ✓ | ✓ | Paridade total |
| Lista de nós | ✓ | ✓ | Paridade total |
| Mapa | ✓ | ✓ | Mapa interativo MapLibre, com seletores de mapa base e sobreposições e fontes de telhas personalizadas. O relevo offline (sombreamento e curvas de nível) pode ser baixado; pacotes offline de mapa base e arquivos locais `.mbtiles` não |
| Camadas de mapa (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Mesmo armazenamento e mesma folha de camadas do Android; os arquivos importados aparecem no mapa do computador |
| Planejador de cobertura | ✓ | ✓ | Calcula a estimativa de cobertura no aplicativo e a adiciona ao mapa como camada, como no Android |
| Configurações | ✓ | ✓ | Paridade total |
| Bluetooth (BLE) | ✓ | ✓ | Pela Kable no computador |
| Atualização de firmware | ✓ | ✓ | As atualizações pelo aplicativo por USB, BLE e Wi-Fi (ESP32) funcionam igual ao Android. O fluxo de manutenção por USB — apagamento de fábrica e atualização do bootloader de nRF52/RP2040 — é exclusivo do Android |
| Notificações | ✓ | ✓ | Notificações nativas do sistema operacional |
| Widgets | ✓ | ✗ | Exclusivo do Android |
| Assistente de IA (Chirpy) | ✓* | ✗ | Somente Android, versão Google |
| Funções do app (IA do sistema) | ✓† | ✗ | Somente Android, versão Google |

*O Chirpy AI exige Android 14 ou superior nas versões Google, com hardware compatível.

†As Funções do app expõem ações do aplicativo para a IA do sistema Android nas versões Google. Veja [Funções do app](app-functions).

## Diferenças na interface

O aplicativo para computador usa a mesma interface do Compose Multiplatform, com adaptações para telas maiores e para a interação com o computador.

### Atalhos de teclado

Os atalhos usam **⌘** (Command) no macOS e **Ctrl** no Windows e Linux. (A tecla Super / Windows não é usada.)

| Atalho | Ação |
|----------|--------|
| **⌘/Ctrl+Q** | Sair do aplicativo |
| **⌘/Ctrl+,** | Abrir Configurações |
| **⌘/Ctrl+1** | Ir para a aba Mensagens |
| **⌘/Ctrl+2** | Ir para a aba Nós |
| **⌘/Ctrl+3** | Ir para a aba Mapa |
| **⌘/Ctrl+4** | Ir para a aba Conectar |
| **⌘/Ctrl+/** | Abrir Sobre |

### Janela e bandeja do sistema

- **Redimensionar a janela** — o layout responsivo se adapta às dimensões da janela
- **Bandeja do sistema** — ao fechar a janela, o aplicativo é minimizado para a bandeja do sistema, para continuar funcionando em segundo plano com a mesh, desde que o ícone da bandeja possa ser clicado para trazer a janela de volta. No Linux, isso exige um ambiente de desktop com bandeja StatusNotifierItem. Onde não houver essa bandeja, fechar a janela encerra o aplicativo
- **Menu da bandeja** — clique com o botão direito no ícone da bandeja para ver **Mostrar MT_SW** ou **Sair**. Enquanto um nó está conectado, o menu também mostra o nome dele, as mensagens não lidas e o nível da bateria
- **Contador de não lidas** — no macOS, o ícone do Dock mostra quantas mensagens não foram lidas
- **Mais janelas** — **Janela → Abrir mapa em nova janela** abre o mapa em uma janela própria, e **Abrir em painel**, no topo de uma conversa ou dos detalhes de um nó, faz o mesmo com essa tela
- **Painéis fixados** — **Janela → Fixar painel** fixa **Telemetria**, **Rastreador de nós** ou **Rota de trajeto** como uma pequena janela que fica por cima de outros aplicativos. Os botões no topo dela desligam **Sempre no topo**, reduzem a opacidade para 40% e fecham a janela
- **Layout lembrado** — as janelas e os painéis abertos quando você sai voltam ao mesmo lugar na próxima abertura
- **Suspensão** — o computador fica acordado durante uma atualização de firmware e durante uma busca de dispositivos na mesh configurada para manter o aparelho acordado, enquanto a tela da busca estiver aberta
- **Interação com o mouse** — estados ao passar o mouse e navegação padrão de desktop

### Preferências de notificação

O aplicativo para computador tem opções na tela para escolher quais notificações aparecem. Elas ficam na seção **Notificações do aplicativo** da tela Configurações: **Notificações de mensagens diretas**, **Notificações de novos nós**, **Notificações de bateria fraca**, **Notificações de reações**, **Notificações de waypoints**, **Vigilância de nó (um nó está em silêncio)**, **Notificações de alarme** (mensagens com o sino), **Avisos do rádio** e **Notificações de atualização**.

No Windows e no macOS as notificações de mensagens são agrupadas, um grupo por conversa.

## Navegador de documentação embutido

O aplicativo para computador tem um navegador de documentação embutido, para consultar a ajuda sem sair do aplicativo.

![Navegador de documentação com o índice](../../assets/screenshots/docs-browser_toc.png)

O navegador procura nos títulos das páginas e nas palavras-chave de toda a documentação:

![Pesquisa no navegador de documentação](../../assets/screenshots/docs-browser_search.png)

As páginas da documentação aparecem com toda a formatação:

![Uma página da documentação](../../assets/screenshots/docs-browser_page.png)

## Compilando a partir do código-fonte

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Requisitos:
- Nada para instalar do JDK: o wrapper `./kotlin` baixa o Kotlin Toolchain e provisiona o seu próprio JDK
- Não é preciso o Android SDK para compilações só de computador

## Limitações conhecidas

- Os downloads de mapa base offline e os arquivos locais `.mbtiles` não estão disponíveis no computador. O relevo offline está — veja [Mapa e waypoints](map-and-waypoints).
- A importação de `.kml`/`.kmz`/GeoJSON funciona — veja [Mapa e waypoints](map-and-waypoints#camadas-do-mapa). Fontes de telhas de rede
  personalizadas também funcionam — veja
  [Mapa e waypoints](map-and-waypoints#adicionar-a-sua-própria-fonte-de-blocos)
- O fluxo de manutenção por USB — apagamento de fábrica e atualização do bootloader de nRF52/RP2040 — é exclusivo do Android, e o aplicativo para computador
  não o oferece. Use o [Web Flasher](https://flasher.meshtastic.org) no lugar
- Alguns recursos exclusivos do Android (widgets, canais de notificação específicos) não estão disponíveis
- O desempenho pode variar em hardware de baixa especificação rodando o Compose Desktop. O aplicativo pode usar até 90% da RAM da máquina para a sua memória (o modelo do assistente e os mapas precisam de espaço); a JVM só usa o que de fato precisa
- O bonding BLE não é compatível no computador (o pareamento funciona sem bonding)

## Se o app não iniciar

Cada inicialização grava um novo `startup.log` na pasta de dados do MT_SW (onde o app guarda seus dados). Ele lista a versão do app, o sistema operacional e as etapas de inicialização que o app alcançou. Se um erro parar o app, uma mensagem informa a causa e o arquivo.

Anexe o `startup.log` ao seu relato no [rastreador de problemas](https://github.com/MT-SW/MT_SW_APP/issues). Copie-o antes de iniciar o app de novo, porque a próxima inicialização o substitui.

## Tópicos relacionados

- [Conexões](connections) — visão geral dos métodos de conexão
- [Atualizações de firmware](firmware) — a atualização pelo aplicativo por USB, BLE e Wi-Fi funciona igual ao Android
- [Mapa e waypoints](map-and-waypoints) — mapas base, camadas, fontes de telhas personalizadas e o que o mapa do computador não faz
