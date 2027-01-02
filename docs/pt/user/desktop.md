---
title: Aplicação de computador
parent: User Guide
nav_order: 14
last_updated: 2026-12-27
description: Instale e use a aplicação MT_SW para computador em Linux, macOS e Windows — ligações, paridade de funcionalidades e atalhos de teclado.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# Aplicação de computador

Esta página explica como instalar a aplicação MT_SW para computador, como ligar um nó e em que se diferencia do Android. A aplicação de computador partilha a sua base de código com o Android através do Kotlin Multiplatform, por isso a maioria das funcionalidades funciona de forma idêntica em Linux, macOS e Windows.

## Instalação

### Linux

- Transfira o pacote `.deb`, `.rpm` ou `.AppImage` na [página de versões](https://github.com/meshtastic/Meshtastic-Android/releases). Cada um existe em versão x86_64 e arm64 (aarch64).
- O `.deb` recomenda o pacote `fonts-noto-color-emoji`. Os emojis são desenhados com os tipos de letra do sistema, por isso, num ambiente de trabalho mínimo sem um tipo de letra de emojis a cores, como o Raspberry Pi OS, instale-o, senão os emojis aparecem como caixas. Também recomenda `libnotify4`, necessário para as notificações do ambiente de trabalho. O `.rpm` e o `.AppImage` não incluem estas recomendações.
- Ou instale a partir do Flathub: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Ou compile a partir do código-fonte com `./kotlin run -m desktopApp`

### macOS

- Transfira o pacote `.dmg` na [página de versões](https://github.com/meshtastic/Meshtastic-Android/releases). É feito apenas para Apple silicon.
- Ou compile a partir do código-fonte

### Windows

- Transfira o instalador `.msi` ou `.exe` na [página de versões](https://github.com/meshtastic/Meshtastic-Android/releases). Ambos são versões x64.
- Ou compile a partir do código-fonte

## Ligar o seu nó

As três formas de transporte estão todas no separador **Ligar**, tal como no Android. Escolha uma com o seletor de transporte. Consulte [Ligações](connections) para o passo a passo completo.

### USB Serial (principal)

O método de ligação mais fiável no computador:

Ligue o seu nó por USB, selecione **USB** no seletor de transporte e clique na porta série do nó na lista. A lista atualiza-se sozinha à medida que as portas aparecem e desaparecem.

### TCP/IP

Para nós ligados à rede, selecione **Rede** no seletor de transporte e, em seguida:

1. Ative **Procurar dispositivos de rede** e clique num nó que a procura encontrar, ou
2. Clique em **Adicionar dispositivo manualmente…** e introduza o endereço IP ou o nome de anfitrião do nó e a porta (predefinida: `4403`).

### Bluetooth (BLE)

O Bluetooth Low Energy é suportado no computador através da biblioteca [Kable](https://github.com/JuulLabs/kable):

1. Confirme que o sistema tem um adaptador Bluetooth e selecione **Bluetooth** no seletor de transporte.
2. Clique em **Procurar dispositivos Bluetooth** e, em seguida, selecione o seu nó na lista.

## Paridade de funcionalidades

| Funcionalidade | Android | Computador | Notas |
|---------|---------|---------|-------|
| Mensagens | ✓ | ✓ | Paridade total |
| Lista de nós | ✓ | ✓ | Paridade total |
| Mapa | ✓ | ✓ | Mapa MapLibre interativo, com seletores de mapa base e sobreposições e fontes de mosaicos personalizadas. Pode transferir o relevo offline (sombreamento e curvas de nível); pacotes de mapa base offline e arquivos `.mbtiles` locais não |
| Camadas do mapa (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Mesmo armazenamento de camadas e mesma folha que no Android; os ficheiros importados são desenhados no mapa do computador |
| Planeador de cobertura | ✓ | ✓ | Calcula a estimativa de cobertura na aplicação e acrescenta-a ao mapa como camada, tal como no Android |
| Definições | ✓ | ✓ | Paridade total |
| Bluetooth (BLE) | ✓ | ✓ | Através do Kable no computador |
| Atualização de firmware | ✓ | ✓ | A atualização na aplicação por USB, BLE e Wi-Fi (ESP32) funciona igual ao Android. O fluxo de manutenção USB — apagar de fábrica e atualizar o bootloader nRF52/RP2040 — é exclusivo do Android |
| Notificações | ✓ | ✓ | Notificações nativas do sistema operativo |
| Widgets | ✓ | ✗ | Exclusivo do Android |
| Assistente de IA (Chirpy) | ✓* | ✗ | Apenas Android, versão Google |
| Funções da aplicação (IA do sistema) | ✓† | ✗ | Apenas Android, versão Google |

*O Chirpy AI requer Android 14+ nas versões Google, com hardware compatível.

†As Funções da aplicação expõem ações da aplicação à IA do sistema Android nas versões Google. Consulte [Funções da aplicação](app-functions).

## Diferenças de interface

A aplicação de computador usa a mesma interface Compose Multiplatform, com adaptações para ecrãs maiores e para a interação com o computador.

### Atalhos de teclado

Os atalhos usam **⌘** (Command) no macOS e **Ctrl** no Windows e Linux. (A tecla Super / Windows não tem atalhos associados.)

| Atalho | Ação |
|----------|--------|
| **⌘/Ctrl+Q** | Sair da aplicação |
| **⌘/Ctrl+,** | Abrir Definições |
| **⌘/Ctrl+1** | Mudar para o separador Mensagens |
| **⌘/Ctrl+2** | Mudar para o separador Nós |
| **⌘/Ctrl+3** | Mudar para o separador Mapa |
| **⌘/Ctrl+4** | Mudar para o separador Ligar |
| **⌘/Ctrl+/** | Abrir Sobre |

### Janela e área de notificação

- **Redimensionar a janela** — o layout adaptável ajusta-se às dimensões da janela
- **Área de notificação** — fechar a janela minimiza-a para a área de notificação, para que a mesh continue a funcionar em segundo plano, desde que seja possível clicar no ícone para trazer a janela de volta. No Linux, isso exige um ambiente de trabalho com uma área de notificação StatusNotifierItem. Onde não exista essa área, fechar a janela encerra a aplicação
- **Menu da área de notificação** — clique com o botão direito no ícone para ver **Mostrar MT_SW** ou **Sair**. Enquanto um nó estiver ligado, o menu mostra também o seu nome, as mensagens por ler e o nível da bateria
- **Contagem de não lidas** — no macOS, o ícone do Dock mostra quantas mensagens estão por ler
- **Mais janelas** — **Janela → Abrir mapa numa nova janela** abre o mapa numa janela própria, e **Abrir em painel**, no topo de uma conversa ou dos detalhes de um nó, faz o mesmo para esse ecrã
- **Painéis fixados** — **Janela → Fixar painel** fixa **Telemetria**, **Rastreador de nós** ou **Rota** como uma pequena janela que fica por cima das outras aplicações. Os botões no topo desligam o **Sempre no topo**, reduzem a opacidade para 40% e fecham-na
- **Disposição guardada** — as janelas e painéis que estiverem abertos ao sair voltam a aparecer no mesmo sítio no arranque seguinte
- **Suspensão** — o computador fica acordado durante uma atualização de firmware e durante uma procura de dispositivos na mesh que esteja configurada para manter o dispositivo acordado, enquanto o ecrã da procura estiver aberto
- **Interação com o rato** — estados de passagem e navegação habitual de computador

### Preferências de notificação

A aplicação de computador oferece interruptores na aplicação para controlar que notificações são mostradas. Encontre-os na secção **Notificações da aplicação** do ecrã de Definições: **Notificações de mensagens diretas**, **Notificações de novos nós**, **Notificações de bateria fraca**, **Notificações de reações**, **Notificações de pontos de passagem**, **Vigilância de nó (um nó está em silêncio)**, **Notificações de alarme** (mensagens com o sino), **Avisos do rádio** e **Notificações de atualização**.

No Windows e no macOS as notificações de mensagens são agrupadas, um grupo por conversa.

## Navegador de documentação integrado

A aplicação de computador inclui um navegador de documentação integrado, para consultar a ajuda sem sair da aplicação.

![Navegador de documentação com índice](../../assets/screenshots/docs-browser_toc.png)

O navegador pesquisa os títulos das páginas e as palavras-chave de toda a documentação:

![Pesquisa no navegador de documentação](../../assets/screenshots/docs-browser_search.png)

As páginas de documentação são apresentadas com toda a formatação:

![Uma página de documentação](../../assets/screenshots/docs-browser_page.png)

## Compilar a partir do código-fonte

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Requisitos:
- Nada para instalar no JDK: o wrapper `./kotlin` transfere o Kotlin Toolchain e prepara o seu próprio JDK
- Não é necessário o Android SDK para compilações apenas de computador

## Limitações conhecidas

- Os downloads de mapa base offline e os arquivos `.mbtiles` locais não estão disponíveis no computador. O relevo offline está — consulte [Mapa e pontos de passagem](map-and-waypoints).
- A importação de `.kml`/`.kmz`/GeoJSON funciona — consulte
  [Mapa e pontos de passagem](map-and-waypoints#camadas-do-mapa). As fontes de mosaicos de rede personalizadas também funcionam — consulte
  [Mapa e pontos de passagem](map-and-waypoints#adicionar-a-sua-própria-fonte-de-tiles)
- O fluxo de manutenção USB — apagar de fábrica e atualizar o bootloader nRF52/RP2040 — é exclusivo do Android, e a aplicação de computador
  não o oferece. Use em alternativa o [Web Flasher](https://flasher.meshtastic.org)
- Algumas funcionalidades específicas do Android (widgets, determinados canais de notificação) não estão disponíveis
- O desempenho pode variar em hardware de baixa especificação a executar Compose Desktop. A aplicação pode usar até 90% da RAM da máquina para o seu heap (o modelo do assistente e os mapas precisam de espaço); a JVM usa apenas o que realmente precisa
- O emparelhamento BLE (bonding) não é suportado no computador (o emparelhamento funciona sem bonding)

## Se a app não arrancar

Em cada arranque é escrito um novo `startup.log` na pasta de dados do MT_SW (a pasta onde a app guarda os seus dados). Indica a versão da app, o sistema operativo e os passos de arranque que a app alcançou. Se um erro parar a app, uma mensagem indica a causa e o ficheiro.

Anexe o `startup.log` ao seu relatório no [registo de problemas](https://github.com/MT-SW/MT_SW_APP/issues). Copie-o antes de voltar a arrancar a app, porque o arranque seguinte o substitui.

## Temas relacionados

- [Ligações](connections) — visão geral dos métodos de ligação
- [Atualizações de firmware](firmware) — a atualização por USB, BLE e Wi-Fi funciona igual ao Android
- [Mapa e pontos de passagem](map-and-waypoints) — mapas base, camadas, fontes de mosaicos personalizadas e o que o mapa do computador não faz
