---
title: Conexões
parent: Guia do usuário
nav_order: 2
last_updated: 2027-01-01
description: Conecte o seu telefone, computador ou navegador a um nó da mesh por Bluetooth, USB, TCP/IP ou WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Conexões

O MT_SW oferece vários métodos de transporte para a comunicação entre o seu telefone ou computador e um nó.

## Bluetooth (BLE)

O Bluetooth Low Energy é o método de conexão padrão e mais comum no Android.

### Pareando um rádio

1. Ligue o seu nó. A maioria dos nós anuncia a sua presença por Bluetooth assim que inicia, então não há um modo de pareamento para ativar. Nós com tela sensível ao toque colorida saem de fábrica com o Bluetooth desligado, então ligue-o primeiro pelo menu na tela do próprio nó.
2. Abra o aplicativo e vá até a aba **Conectar**.
3. Toque em **Buscar dispositivos Bluetooth**. Os nós da mesh próximos aparecem na lista.
4. Selecione o seu nó na lista.
5. O Android pede o pareamento. Se o seu nó tiver tela, ela mostra um PIN de seis dígitos. Digite-o na janela do Android. Se o seu nó não tiver tela, o PIN é `123456`.

![Busca de dispositivos Bluetooth, com um nó encontrado na lista](../../assets/screenshots/connections_bluetooth_scan.png)

### Conectando por QR code ou etiqueta NFC

Alguns nós vêm com um código de conexão, impresso em uma etiqueta ou exibido na tela do nó. Leia-o com a câmera do telefone ou abra o botão flutuante na aba **Conectar**, toque em **Ler QR code de conexão** e aponte para o código. O mesmo botão aceita o link colado como URL. Um código também pode vir de uma etiqueta NFC: aproxime o telefone de uma etiqueta que tenha o link no formato `meshtastic://meshtastic/connections`, ou escolha **Ler código de conexão por NFC** no botão antes. O aplicativo pergunta se deve conectar e mostra o endereço do nó, além do PIN de pareamento, quando o código o tiver. Toque em **Conectar** e o aplicativo copia o PIN e faz o pareamento. Até o Android 16, o aplicativo digita o PIN por você, e, se o Android recusar, a janela de pareamento pede o PIN; no Android 17, a janela de pareamento pede o PIN, e você o cola. Opção do MT_SW: se você ativou o menu de importação na barra superior (Configurações, Recursos do MT_SW), o mesmo menu fica no botão de mais no topo da aba **Conectar**, em vez do botão flutuante. No iPhone/iPad, o menu lê o código com a câmera (o iOS pede permissão de câmera) ou aceita o link como URL; etiquetas NFC não estão disponíveis ali.

Um código lido que não seja um código de conexão da mesh, ou que tenha um endereço que o aplicativo não consegue usar, mostra "Este código não é um código de conexão da mesh." e não conecta a nada. Um endereço de rede precisa de um host, e um endereço USB precisa de um nome de porta. Um PIN no código que não tenha seis dígitos entre 100000 e 999999 (ou seja, sem zero à esquerda) é ignorado, e o pareamento o pede normalmente.

Para criar um código de conexão para o nó ao qual você está conectado, toque em **Print label** (Imprimir etiqueta) no cartão de conexão. Ele imprime uma etiqueta de conexão em uma impressora de etiquetas Niimbot D110 ou B1, da mesma forma que [um contato é impresso como crachá](nodes#printing-a-name-tag), com os nomes do nó ao lado do código, sob uma faixa SCAN TO CONNECT, em todos os tamanhos de etiqueta. A linha de baixo mostra como a leitura conecta (Bluetooth, Wi-Fi ou Ethernet, com "PIN" quando o código o inclui) e acrescenta o ID do nó onde couber; o cartão da B1 tem o ID do nó em uma linha própria, e a etiqueta de 70 mm mostra como a leitura conecta abaixo do nome curto, com o ID do nó na faixa ao longo da parte inferior. O botão aparece em um celular Android com Bluetooth, para um nó conectado por Bluetooth ou pela rede; uma conexão USB não tem código para compartilhar.

> 🔒 **Segurança:** quando o nó está conectado por Bluetooth e pareia com um PIN fixo entre 100000 e 999999, o código carrega esse PIN, e quem ler a etiqueta pode parear com o nó. Desligue **Incluir o PIN de pareamento** na folha de impressão para imprimir somente o endereço. O PIN nunca é impresso como texto, e o aplicativo nunca define nem altera esse PIN. Um nó conectado pela rede, ou que pareia com um PIN aleatório ou sem PIN, gera um código sem PIN.

Para mudar o método de pareamento, ou para ligar o Bluetooth de um nó que sai de fábrica com ele desligado, abra **Configurações → Configuração do dispositivo → Bluetooth**. Veja [Configurações — Rádio e usuário](settings-radio-user). Para mais informações, veja [Configuração do Bluetooth](https://meshtastic.org/docs/configuration/radio/bluetooth) no meshtastic.org.

Use o seletor de transporte — uma linha de botões segmentados abaixo do cartão de conexão — para alternar entre os transportes Bluetooth, Rede e USB (apenas um fica ativo de cada vez):

![Tela de conexões com o seletor de transporte mostrando Bluetooth, Rede e USB](../../assets/screenshots/connections_transport_filters.png)

Em hardware sem Bluetooth LE, o seletor deixa de fora o **Bluetooth**, e em hardware sem host USB, deixa de fora o **USB**. Quando a **Rede** é o único transporte restante, o seletor fica oculto.

> 💡 **Dica:** se o seu nó não aparecer, verifique se ele não está conectado a outro telefone e se está ao alcance.

A tela informa qualquer coisa do lado do aplicativo que esteja bloqueando a busca, com a solução ao lado:

| O que você vê | O que significa |
|---|---|
| Um cartão pedindo **Dispositivos próximos** | A permissão não foi concedida. **Conceder permissão** a solicita; quando o Android para de perguntar, o botão vira **Abrir configurações**. |
| **O Bluetooth está desligado** | O adaptador está desativado — o cartão abre as configurações de Bluetooth. |
| **A busca por Bluetooth também precisa dos serviços de localização** | Somente Android 11 e anteriores: a permissão está concedida, mas a chave de localização do sistema está desligada. |
| Nenhum cartão, e **Nenhum dispositivo Bluetooth encontrado** embaixo do cabeçalho | Nada deste lado está bloqueando a busca. O nó está fora de alcance, desligado ou já conectado em outro lugar. |

A explicação fica nesse cartão, não no controle de busca: tocar em **Buscar dispositivos Bluetooth** depois de você ter recusado uma vez pergunta ao Android de novo, diretamente.

### Estado da conexão

O ícone da aba **Conectar** na barra de navegação mostra o estado da conexão pela cor:

| Ícone | Estado | Descrição |
|------|-------|-----------|
| 🟢 | Conectado | Ligação ativa com o nó. A etiqueta mostra o transporte em uso: Bluetooth, Wi-Fi ou USB |
| 🟠 | Conectando | Conectando, carregando a configuração do nó e a lista de nós, ou reconectando após uma queda, com uma contagem regressiva até a próxima tentativa |
| 🔴 | Desconectado | Nenhuma conexão ativa, ou o aplicativo parou de tentar depois de uma falha. Toque em **Conectar** para tentar de novo |
| 🟡 | Dispositivo em repouso | Um nó com economia de energia desfez a ligação Bluetooth para dormir. O aplicativo está aguardando ele acordar e reconectar, não falhando |

Estes são os quatro estados que o aplicativo modela. "Dispositivo em repouso" é normal em configurações de economia de energia e não exige nenhuma ação.

Ao conectar, um indicador mostra o estado atual da conexão — toque em **Parar de conectar** para desistir da tentativa:

![Estado de conexão em andamento](../../assets/screenshots/connections_connecting.png)

A linha de estado informa a etapa em andamento: conectando ao rádio, depois carregando a configuração e a lista de nós. Uma etapa que dura menos de meio segundo é pulada, em vez de piscar na tela. Após uma queda, a linha faz a contagem regressiva até a próxima tentativa. **Aguardando para conectar** significa que outra parte do aplicativo está usando a conexão, como uma atualização de firmware por USB; a conexão começa quando isso terminar. Quando uma tentativa falha, uma linha abaixo dela explica o motivo:

| Mensagem | O que fazer |
|---|---|
| Rádio não encontrado | Ligue o nó e aproxime-se. |
| Não foi possível conectar | Desconecte o nó de qualquer outro aplicativo ou dispositivo. Caso contrário, aproxime-se, ou esqueça o nó nas configurações de Bluetooth e pareie de novo. |
| O rádio precisa de pareamento | Pareie quando o sistema pedir, com o PIN da tela do nó, ou com o PIN fixo, se houver um definido. |
| O rádio recusou a conexão | Geralmente é um pareamento que falta: tente de novo e digite o PIN quando pedido. |
| Falha no pareamento | Confira o PIN e pareie de novo. |
| A conexão caiu | Aproxime-se. O aplicativo continua tentando. |
| O Bluetooth está desligado | Ligue-o. No Android 11 e anteriores, a mensagem também cita os serviços de localização, que a busca exige ali. |

O texto de erro da própria plataforma vai para o registro do aplicativo, não para o cartão.

Depois de conectado, o cartão de conexão mostra o nome e a versão do firmware do nó, a intensidade do sinal pelo Bluetooth e a predefinição de modem LoRa e a região, por exemplo "Long Range - Fast · Estados Unidos". Um nó com configurações de modem personalizadas mostra **Personalizado** no lugar da predefinição. Toque na linha da predefinição para abrir a tela LoRa.

Quando nenhum nó foi escolhido ainda, o cartão de conexão mostra **Nenhum dispositivo selecionado**. Um painel sem nada para listar informa isso embaixo do cabeçalho, com uma dica:

| Painel | O que mostra |
|---|---|
| Bluetooth | **Nenhum dispositivo Bluetooth encontrado**, e "Verifique se o dispositivo está ao seu alcance." Inicie uma busca pelo cabeçalho. |
| Rede | **Nenhum dispositivo de rede encontrado**, e "Verifique se você está conectado à mesma rede que o dispositivo." Aparece somente enquanto nada foi descoberto e **Dispositivos de rede recentes** está vazio. **Adicionar dispositivo manualmente…** fica abaixo dele. |
| USB | **Nenhum dispositivo USB detectado**, e "Conecte um dispositivo com cabo USB de dados para usar a serial." No navegador, **Nenhum dispositivo serial adicionado**, apontando para **Adicionar dispositivo serial…**. |

### Solução de problemas do Bluetooth

- **Nó não encontrado:** desligue e ligue o Bluetooth de novo. No Android 11 e anteriores, confirme também que os serviços de localização do sistema estão ligados. Essas versões não devolvem resultados de busca sem eles.
- **A busca por Bluetooth não pôde começar:** tente de novo e, se repetir, desligue e ligue o Bluetooth.
- **A conexão cai:** aproxime-se do nó; verifique se há interferência.
- **Falha no pareamento, ou o pareamento não foi concluído:** confirme que a permissão **Dispositivos próximos** está concedida e pareie de novo.
- **Pareamento recusado:** esqueça o dispositivo nas configurações de Bluetooth do Android e tente de novo.
- **Não foi possível estabelecer uma conexão estável depois de várias tentativas:** o aplicativo parou de tentar depois de três handshakes com falha. Um nó que continua falhando aqui normalmente está travando ao reconectar. Desligue e ligue o nó, depois toque nele de novo na aba **Conectar** para iniciar uma tentativa nova.

## USB serial

As conexões USB são uma alternativa com fio, útil no computador ou quando o Bluetooth não está disponível.

### Configuração

1. Conecte o seu nó ao telefone com um cabo USB de dados. Cabos só de carga não têm as linhas de dados, e um nó conectado a um desses cabos nunca aparece na lista.
2. O aplicativo pede a permissão de USB. Toque em **Permitir**.
3. A conexão é estabelecida automaticamente.

> ℹ️ **Observação:** as conexões USB exigem suporte a OTG nos dispositivos Android.

### Solução de problemas do USB

- **Permissão de USB negada:** desconecte o nó e conecte-o de novo. O Android pergunta de novo ao reconectar.
- **Nenhum nó na lista:** verifique se o cabo transporta dados e não apenas energia, e se o telefone é compatível com OTG.

## TCP/IP (Rede)

Alguns nós da mesh são compatíveis com conexão Wi-Fi/Ethernet, o que permite conexões baseadas em TCP pela sua rede local. Primeiro, coloque o nó na sua rede. Conecte-se a ele por Bluetooth ou USB, abra **Configurações → Configuração do dispositivo → Rede** e, em **Opções de Wi-Fi**, ative **WiFi ativado** e digite o **SSID** e a **Senha**. A tela Rede aparece somente para nós cujo hardware é compatível com Wi-Fi ou Ethernet. Quando o nó tiver um endereço, volte e conecte-se a ele pela rede.

### Conectando pela rede

1. Confirme que o nó está na mesma rede local que o seu telefone ou computador.
2. Na aba **Conectar**, selecione **Rede** no seletor de transporte.
3. Escolha o nó de uma de duas formas:
   - **Buscar dispositivos de rede**: ative para descobrir automaticamente os nós que se anunciam na rede local (mDNS / `_meshtastic._tcp`). Os dispositivos encontrados aparecem na lista; toque em um para conectar.
   - **Adicionar dispositivo manualmente…**: digite o endereço IP (ou o nome do host) e a porta do nó (padrão: `4403`), ou uma URL `ws://` ou `wss://` para chegar a ele por WebSocket (abaixo).
4. Os endereços de rede usados anteriormente ficam guardados em **Dispositivos de rede recentes** para reconexão (toque e segure para remover um).

### WebSocket

Um nó cujo firmware serve a API de telefone WebSocket responde em `/api/v1/ws`. O firmware publicado ainda não oferece isso. Digite o endereço dele como URL, como `ws://192.168.1.50` ou `wss://meshtastic.local:9443`. O caminho padrão é `/api/v1/ws`, e a porta vai na URL, então o campo de porta não é usado. Os nós usam um certificado autoassinado que o aplicativo não confia, então, no Android e no computador, conecte com `ws://`.

Se o nó não tiver nada em `/api/v1/ws`, o aplicativo informa que o firmware dele ainda não oferece conexões WebSocket e pede para atualizar o firmware ou conectar por TCP. Se ele recusar a conexão por outro motivo, ou se o endereço tiver outro caminho, o aplicativo pede para verificar se o caminho é `/api/v1/ws` e se o firmware do nó tem a API WebSocket. O aplicativo recusa um endereço WebSocket na porta `4403`, a API TCP do nó, e um endereço cujo esquema não combina com a porta: `ws://` nas portas `443` ou `9443`, as portas em que o firmware serve TLS. Endereços que diferem apenas pela capitalização do esquema ou do host, ou por uma porta padrão (`80` para `ws://`, `443` para `wss://`), são o mesmo dispositivo.

A descoberta de rede usa mDNS, que só funciona quando o telefone e o nó estão na mesma sub-rede. Se o telefone não estiver em Wi-Fi, o aplicativo avisa que uma busca na rede pode não encontrar nada. No Android 17 e mais recente, o aplicativo precisa da **permissão de rede local** para alcançar um nó na sua própria rede Wi-Fi, e não apenas para descobri-lo; então digitar o endereço manualmente não contorna uma permissão negada. Conceda-a pelo cartão no painel Rede ou pela seção **Permissões** das **Configurações**. Um nó com endereço público, ou acessado por VPN, não precisa de permissão.

### Quando usar TCP

- O nó está na mesma rede local
- Testes com um nó simulado
- Ambientes em que o Bluetooth sofre com interferências

### Provisionamento de Wi-Fi para o mPWRD-OS

**Configurações → Provisionamento de Wi-Fi para o mPWRD-OS** é uma ferramenta separada e mais restrita. Ela envia credenciais de Wi-Fi por Bluetooth somente para dispositivos **mPWRD-OS**, usando o protocolo próprio deles. Não configura o Wi-Fi de um nó comum da mesh. Está disponível no Android, no computador e na web.

1. Abra a tela e aguarde enquanto o aplicativo busca por Bluetooth, depois toque no seu dispositivo na lista. Cada linha mostra o nome do dispositivo e a intensidade do sinal, além do endereço Bluetooth dele, quando a plataforma informa (Android, e computador Linux). No macOS, iOS e no navegador, a plataforma oculta o endereço, então escolha pelo nome. Toque em **Buscar de novo** se o dispositivo não aparecer na lista. No navegador, **Escolher dispositivo** abre a lista do próprio navegador.
2. Um link que identifica um dispositivo pelo endereço mostra esse endereço e os botões **Conectar** e **Cancelar** antes de tudo. Compare o endereço com o que está no dispositivo e toque em **Conectar**. Quando a plataforma não informa endereços, o link não pode ser usado: a tela avisa isso e você escolhe o dispositivo manualmente.
3. Toque em **Buscar redes**, depois escolha uma rede em **Redes disponíveis**, ou ative **Rede oculta** e digite o nome em **Nome da rede (SSID)**.
4. Digite a **Senha** e toque em **Aplicar**.
Quando o dispositivo entrar na rede, a tela mostra **Dispositivo conectado** com o **Endereço IP** dele (**IP indisponível** quando ele não informou um), e um cartão **Concluir configuração do dispositivo** com o login padrão e um botão **Abrir cliente SSH**. Entre por SSH para alterar o nome de usuário e a senha padrão.

Se a busca informar **Nenhuma rede encontrada** ou falhar de vez, aproxime o telefone do dispositivo e busque de novo. Se aparecer **Falha ao aplicar a configuração de Wi-Fi**, confira a senha e tente de novo.

## Depois da sua primeira conexão

Estar conectado não é o mesmo que poder transmitir.

Um nó sai de fábrica sem região LoRa definida, e não transmite até que você a defina. Na primeira vez que você conecta um nó assim, o aplicativo abre uma configuração guiada, e a aba **Conectar** mostra um cartão **Defina a sua região** que reabre essa configuração. A configuração começa com uma introdução (**Avançar**, ou **Agora não** para sair) e leva você por quatro escolhas antes de um resumo:

1. **Região.** Pesquise na lista a região onde você está. O aplicativo sugere a que combina com as suas configurações de idioma e região; confirme ou escolha outra. **Avançar** fica indisponível até que uma região seja escolhida.
2. **Predefinição.** A predefinição de modem define o alcance e a velocidade da mesh, e todos na mesh usam a mesma. **Salvar** grava a região e a predefinição juntas. Em firmwares anteriores a 2.8, o nó reinicia depois de salvar, e a configuração continua quando ele reconectar.
3. **Nome.** Digite os nomes que outras pessoas verão nas listas de nós e nos mapas delas. Quando o firmware oferece essa opção, a página também tem uma **Mensagem de status**. **Salvar** grava os nomes, e **Pular** avança sem salvar. Operadores licenciados pulam esta página.
4. **Redes próximas.** Em um nó com o módulo [Beacon da mesh](discovery#beacon-da-mesh), ative **Escutar beacons** para receber convites de redes próximas, depois toque em **Entrar** ou **Adicionar canal** em uma que você tenha ouvido.

A configuração grava somente no nó ao qual você está conectado, e somente enquanto essa conexão se mantiver. Se você fechar a configuração, o aplicativo não a abre de novo para esse nó por conta própria. Quando a região estiver definida, o cartão deixa de aparecer. A tela **Configurações** tem uma linha para o seu próprio nó que mostra **Configurar rádio** enquanto a região não estiver definida e **Editar configurações do rádio** depois.

Quando a região estiver definida, a aba também avisa se o nó só recebe: um cartão **A transmissão está desativada**, com o texto "Este dispositivo pode receber, mas não enviará nada pelo LoRa." Toque nele para abrir a tela LoRa e reativar **Transmissão ativada**. Uma região não definida já impede o nó de transmitir, então o aplicativo informa isso primeiro e só mostra o cartão de transmissão depois que você definir uma região.

Esses cartões aparecem somente para o nó ao qual você está conectado, quando ele não está em modo gerenciado e as suas configurações podem ser alteradas.

Para mais informações, veja [Configurações — Rádio e usuário](settings-radio-user#configuração-do-lora).

### Modo transparente

Um nó em modo transparente é o rádio de outro programa, como o meshtasticd. Ele repassa quadros LoRa brutos para esse programa e não faz mais nada, então mensagens, posições, atualizações de nós e administração remota não funcionam pelo aplicativo.

Quando você conecta a um nó com o modo transparente ligado, o aplicativo mostra um aviso com duas opções:

- **Desligar** desativa o modo transparente e mantém todas as outras configurações LoRa como estavam. Isso interrompe qualquer host que esteja usando o nó como rádio. O aplicativo informa sucesso quando o nó confirma que a configuração está desligada. Se o nó ainda informar que está ligada, ou não responder, o aviso diz isso e oferece **Tentar de novo**.
- **Manter ligado** fecha o aviso. Um cartão **O modo transparente está ligado** continua na aba **Conexões** durante o resto da conexão; toque nele para abrir o aviso de novo. O aviso também volta na próxima vez que você conectar ao nó.

Enquanto o modo transparente estiver ligado, o campo de mensagem é substituído por uma linha dizendo que o envio está desativado, e um reenvio ou uma reação é recusado pelo mesmo motivo. Uma resposta digitada em uma notificação de mensagem também é recusada, e a notificação informa o motivo.

Você também pode alterar a configuração em **Configurações → LoRa**, no cartão **Avançado**, para o nó ao qual está conectado. Desligá-la ali é confirmado do mesmo jeito: o aviso lê a configuração de volta e informa o resultado. Ligá-la também é confirmado: o salvamento termina quando o nó informa que o modo transparente está ligado. Um firmware que não oferece suporte ao modo transparente ignora a configuração, e o salvamento informa isso.

Substituir os canais por um link ou QR code, ou importar um arquivo de configuração, mantém o modo transparente como está no nó.

## Notificações adaptativas

No Android 16 e mais recente, **Configurações** tem uma linha **Notificações adaptativas** logo acima da seção de informações (ao lado do gerenciamento de notificações do aplicativo). Ela coloca na barra de status e na notificação de serviço uma única coisa que você escolhe:

- **Estado da mesh:** tudo sobre o seu nó — a conexão, quantos nós estão online, mensagens não lidas, bateria, tempo ligado, carga do canal e tempo de transmissão, tráfego (enviado, recebido, com erro, duplicados, repassados), nível de ruído e a carga do hardware: processador (CPU), RAM, flash, PSRAM e intensidade do sinal Wi-Fi (o que o nó informar). A barra de status mostra os nós online, como `5/12`.
- **Acompanhar um nó:** a bateria, o sinal, a função, a carga e o tempo de transmissão do canal, o tráfego, a carga do processador e da memória do nó escolhido (o que ele enviou por último), quando foi ouvido pela última vez, os saltos dele e a distância até o seu nó. A barra de status mostra a bateria dele, ou há quanto tempo foi ouvido quando ele não informa a bateria. Escolha o nó em uma lista com os favoritos primeiro, depois os ouvidos mais recentemente, ou pesquise pelo nome.

Toque na linha para iniciar um modo, trocar para o outro ou parar. Só um fica em execução por vez, e ele fica desligado até você iniciá-lo. Nos detalhes de um nó, **Acompanhar em notificações adaptativas** começa a acompanhar esse nó diretamente.

Enquanto um estiver em execução, a linha informa o que mostra e tem um botão **Parar**, e a própria notificação de serviço tem a ação **Parar notificações adaptativas**. Qualquer um dos dois encerra o modo e mantém o rádio conectado; a notificação volta ao estado de conexão e às estatísticas da mesh de costume.

Uma queda da conexão mantém o modo em execução e mostra o estado da conexão até o nó voltar. Desconectar, trocar de nó, ou excluir ou ignorar o nó acompanhado encerra o modo. Se a linha disser que as notificações adaptativas estão desligadas para o aplicativo, o Android as mostra como uma notificação comum até que você as permita nas configurações do sistema.

## Comportamento de reconexão

O aplicativo se reconecta ao último nó selecionado ao iniciar. Você pode trocar de transporte pela aba **Conectar** a qualquer momento.

Um nó atende a uma conexão WebSocket por vez. Quando outro aplicativo a assume ("Outro aplicativo assumiu a conexão WebSocket deste rádio"), ou o nó a encerra por causa de uma mensagem grande demais, o aplicativo não se reconecta por conta própria, mesmo quando a rede volta. Conecte de novo pela aba **Conectar** para retomá-la.

Para desconectar, toque no botão de desconexão na aba **Conectar**:

![Desconectar do nó](../../assets/screenshots/connections_disconnect.png)

## Bloco de Configurações rápidas

No Android, você pode adicionar um bloco **MT_SW_APP** às Configurações rápidas: puxe a barra de notificações para baixo, toque no botão de editar (lápis) e arraste o bloco para o lugar desejado.

- **Conectado** — o bloco fica ativo e mostra o nome curto do seu nó. Toque nele para desconectar, igual ao botão de desconexão da aba **Conectar**.
- **Conectando** — o bloco fica ativo e mostra "Conectando". Toque nele para cancelar.
- **Desconectado** ou **Dispositivo em repouso** — o bloco fica inativo. Toque nele para reconectar ao nó que você selecionou por último.
- **Nenhum dispositivo selecionado** — toque no bloco para abrir a aba **Conectar** e escolher um nó.

Desconectar esquece o nó selecionado, então, depois de uma desconexão, o bloco abre a aba **Conectar**. Se o Android não permitir que o aplicativo reconecte em segundo plano, o bloco abre o aplicativo, e a conexão começa a partir dali. Com o telefone bloqueado, o bloco pede que você o desbloqueie primeiro.

## Conexões no computador

No computador (Linux/macOS/Windows), o aplicativo oferece:
- **Bluetooth (BLE)** — pela biblioteca Kable; funciona no macOS, Linux e Windows
- **USB serial** — método principal de conexão por fio
- **TCP/IP** — para nós conectados à rede, ou [WebSocket](#websocket) com uma URL `ws://`

Veja [Aplicativo para computador](desktop) para detalhes específicos de cada plataforma e os atalhos de teclado.

## Conexões na web

O aplicativo web acessa um rádio pelas APIs de Bluetooth e de porta serial do próprio navegador, e pela rede por [WebSocket](#websocket), então o que ele oferece depende do navegador:

| Transporte | Funciona em |
|---|---|
| Bluetooth | Chrome, Edge e Opera no Windows, macOS, ChromeOS e Android. No Linux, o Chrome precisa de `chrome://flags/#enable-experimental-web-platform-features`. |
| USB serial | Chrome, Edge e Opera em um computador. |
| Rede | Todos os navegadores, para um nó que serve a API de telefone WebSocket. Um navegador não consegue abrir a conexão TCP na porta `4403`. |

O seletor mostra somente os transportes que este navegador tem, e um cartão informa o que falta e quais navegadores o oferecem. Firefox e Safari não têm Bluetooth nem serial, então oferecem somente **Rede**.

- **Bluetooth:** **Buscar dispositivos Bluetooth** abre o seletor de dispositivos do navegador. Escolher um nó ali é a seleção, e o aplicativo conecta na hora. Um nó que precisa de pareamento faz o sistema pedir o PIN dele, o da tela do nó ou o PIN fixo.
- **USB serial:** o navegador lista somente as portas que você permitiu que este site use, então um nó conectado não aparece sozinho. **Adicionar dispositivo serial…** abre o seletor de portas do navegador, filtrado para os chips e placas seriais USB usados pelos nós da mesh, e conecta à porta que você escolher. **Mostrar todas as portas seriais…** abre o seletor sem filtro. Uma placa conhecida aparece pelo nome, como RAK4631, e as outras portas pelo chip ou pelo ID USB.
- **Rede:** **Adicionar dispositivo manualmente…** aceita uma URL `ws://` ou `wss://`, ou apenas um host. Um host simples na porta `443` ou `9443`, as portas em que o firmware serve TLS, conecta com `wss://`, e na porta `80` com `ws://`; em qualquer outra porta, usa `wss://` quando a página foi aberta por `https://` e `ws://` caso contrário. No meshtasticd, use a porta `9443`: a `HTTPPort` simples só escuta no próprio nó, a menos que `HTTPBindAll` esteja definido. Um endereço IPv6 vai entre colchetes, como `[fd00::1]`. Não há busca de rede no navegador. Um endereço `wss://` precisa de o certificado do nó aceito antes: abra `https://` e o endereço e a porta do nó em uma aba, como `https://192.168.1.50:9443`, e aceite o aviso. O Chrome pede permissão para acessar a rede local na primeira vez que uma página aberta por `https://` alcança um nó; alguns navegadores bloqueiam um endereço `ws://` vindo dessa página, então use `wss://` nesse caso. O navegador não informa à página o motivo de uma falha no WebSocket, então a mensagem do aplicativo lista o que verificar para o endereço que ele tentou.

## Tópicos relacionados

- [Primeiros passos](onboarding) — configuração do primeiro uso e permissões
- [Configurações — Rádio e usuário](settings-radio-user) — configuração de Bluetooth, região e rede
- [Mensagens e canais](messages-and-channels) — envie a sua primeira mensagem depois que o nó estiver conectado
- [Nós](nodes) — veja quem mais está na sua mesh
- [Aplicativo para computador](desktop) — detalhes de conexão específicos do computador
- [Dispositivos compatíveis](https://meshtastic.org/docs/hardware/devices) — lista completa dos nós compatíveis no meshtastic.org
