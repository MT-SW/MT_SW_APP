---
title: Configurações — Rádio e usuário
parent: Guia do usuário
nav_order: 7
last_updated: 2026-12-18
description: Configure o hardware do nó, as predefinições LoRa, o perfil do usuário, o compartilhamento de posição, o gerenciamento de energia e a segurança.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Configurações — Rádio e usuário

Configure a identidade de usuário do seu nó, a região e os parâmetros LoRa, o comportamento de posição e energia, a conectividade de rede e Bluetooth e as configurações de segurança.

## Como essas telas funcionam

Tudo aqui fica na tela **Configurações**. **Usuário**, **LoRa**, **Canais** e **Segurança**
aparecem ali diretamente, em **Configuração**. **Dispositivo**, **Posição**, **Energia**, **Rede**,
**Tela** e **Bluetooth** ficam um nível abaixo, em **Configurações → Configuração do dispositivo**.
**Rede** aparece somente em nós com Wi-Fi ou Ethernet, e **Bluetooth** somente em nós com Bluetooth.

O campo **Pesquisar configurações**, no topo da tela **Configurações**, encontra uma configuração pelo
nome, pela descrição ou por um termo relacionado, como *ttl* para **Limite de saltos**. Ao escolher um
resultado, abre-se a tela que contém a configuração, ela rola até lá e fica destacada por um momento. Enquanto
você administra um nó remoto, os resultados deixam de fora as configurações do aplicativo deste telefone.

Sem nenhum nó conectado, as telas continuam abrindo e mostram as configurações
lidas por último do seu próprio nó, sob a linha *Conecte-se a um rádio para
alterar estas configurações.* Os controles ficam desativados até que um nó se conecte.

As configurações usam os controles padrão de preferências — listas suspensas, interruptores e controles deslizantes:

| Controle | Captura de tela |
|---------|------------|
| Lista suspensa | ![Uma configuração em lista suspensa, expandida mostrando a lista de opções](../../assets/screenshots/settings_dropdown.png) |
| Interruptor | ![Uma configuração em interruptor, na posição ligada](../../assets/screenshots/settings_switch.png) |
| Controle deslizante | ![Uma configuração em controle deslizante, com o valor numérico atual exibido](../../assets/screenshots/settings_slider.png) |

## Configurações do usuário

### Perfil do usuário

Em **Configurações → Usuário**. A tela também mostra o **ID do nó** e o **Modelo de hardware**, somente para leitura.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Radioamador licenciado (Ham) | Ative se você tem uma licença de radioamador. Ativar esta opção passa por uma janela de confirmação, porque o modo licenciado remove as chaves de criptografia do canal e envia todo o tráfego em texto puro. Em firmwares que assinam pacotes, o resumo informa que um NodeInfo assinado liga o seu indicativo à chave do seu nó sem comprovar que você tem a licença, e que a assinatura detecta alterações, mas não torna o tráfego privado nem impede repetição. No seu próprio nó, ela então troca o rótulo de **Nome longo** para **Indicativo** (até 7 caracteres) e adiciona um **Nome longo** separado e opcional, acrescentado ao indicativo. Por administração remota, o campo continua como **Nome longo** | Desligado |
| Nome longo | O nome que o seu nó transmite. Até 24 bytes no firmware 2.8 ou mais recente, e 39 em firmwares anteriores. Para renomear outro nó somente neste dispositivo, veja [Nomes de exibição](nodes#nomes-de-exibição) | Definido pelo firmware |
| Nome curto | Até quatro caracteres | Definido pelo firmware |
| Mensagem de status | Um status curto e público, em texto livre, que outros nós exibem junto com o seu nó, de até 80 bytes; limpe com o **✕** no campo. O nó transmite a mensagem para a mesh quando você a altera e de novo a cada 12 horas. Exige firmware 2.7.20 ou mais recente; em firmwares anteriores ela não aparece | Vazio |
| Não recebe mensagens | Marca o nó como não monitorado ou de infraestrutura, um que ninguém deve tentar mensagear. Este aplicativo mostra isso com um ícone na lista de nós. É preciso firmware 2.6.9 ou mais recente para alterá-lo | Desligado |

### Aplicando alterações

O rodapé aparece assim que você altera algo. **Descartar** desfaz a alteração, e o outro botão a grava no nó: ele diz **Salvar e reiniciar** nas telas que o firmware aplica com uma reinicialização — Posição, Rede, Bluetooth, Segurança e a maioria das telas de módulos — e **Salvar** em todas as outras.

A mensagem de status é salva com o mesmo **Salvar**, mas nunca reinicia o nó — e,
como o restante desta tela, pode ser editada em um nó remoto que você administra. Para
o seu próprio nó, há um atalho enquanto ele estiver conectado: toque e segure o seu
nó na [lista de nós](nodes.md) e escolha **Atualizar status**. Firmwares mais
antigos e um nó desconectado não têm o atalho — o próprio campo continua sendo o caminho.

## Configuração do dispositivo

Em **Configurações → Configuração do dispositivo → Dispositivo**. Estas configurações definem a função do nó na mesh e o comportamento local do hardware.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| GPIO do botão / GPIO do buzzer | Avançado: a quais pinos o botão do usuário e o buzzer PWM estão ligados | 0 (padrão da placa) |
| Função do dispositivo | Comportamento do nó: **Cliente**, **Cliente mudo**, **Cliente oculto**, **Cliente base**, **Roteador**, **Roteador tardio**, **Rastreador**, **Sensor**, **TAK**, **TAK Tracker** ou **Achados e perdidos**. A descrição da função escolhida aparece abaixo do campo. Escolher **Roteador** ou **Roteador tardio** abre uma janela em que você confirma que leu as orientações sobre a função do dispositivo antes que **Aceitar** fique habilitado | Cliente |
| Desativar o LED de batimento | Controla o LED de estado que pisca. Apesar do nome, o interruptor fica ligado enquanto o LED pisca | Ligado (LED pisca) |
| Toque duplo como botão | Trata um toque duplo em um acelerômetro compatível como um pressionar de botão | Desligado |
| Intervalo de transmissão das informações do nó | Com que frequência o nó se anuncia de novo. Uma lista de intervalos fixos: **Não definido**, depois de 3 a 72 horas | 3 horas |
| Modo de retransmissão | Quais pacotes o nó repassa: **Todos**, **Todos sem decodificar**, **Somente local**, **Somente conhecidos**, **Nenhum** ou **Somente portnums principais**. A descrição do modo escolhido aparece abaixo do campo. **Nenhum** não é permitido com as funções de Roteador | Todos |
| Fuso horário | Texto de fuso horário POSIX para as datas na tela do nó e no seu registro. **Usar o fuso horário deste dispositivo** preenche o campo com o do telefone ou computador que roda o aplicativo, e o **✕** limpa o campo | Vazio |
| Ping ad hoc com triplo toque | Envia uma posição no canal principal quando o botão do usuário é tocado três vezes | Ligado |

## Configuração do LoRa

Em **Configurações → LoRa**. Estas configurações definem onde e como o nó transmite. A região, a predefinição e as configurações manuais do modem ficam no cartão **Opções**. As demais ficam em **Avançado**.

> ⚠️ **Importante:** operar sem a região correta pode violar as regulamentações de rádio locais. Veja o [guia de configuração de região](https://meshtastic.org/docs/getting-started/initial-config) no meshtastic.org para mais detalhes.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Largura de banda (kHz) | Somente no modo manual: a largura de banda do canal em kHz, digitada diretamente. Na região de 2,4 GHz, o aplicativo oferece uma lista das larguras de banda que o seu nó suporta, começando por **Padrão (812,5 kHz)**. Um valor salvo que não esteja nessa lista aparece como *Não suportado* e impede salvar até que você escolha um valor compatível | Da predefinição |
| Taxa de codificação | Somente no modo manual: de 5 a 8, o denominador de 4/n. Mais redundância custa tempo no ar | Da predefinição |
| Substituição da taxa de codificação | Somente no modo predefinição, firmware 2.7.18 ou mais recente: eleva a taxa de codificação da predefinição para mais correção de erros, mantendo a largura de banda e o fator de espalhamento. São oferecidas apenas taxas acima da própria predefinição, e uma predefinição que já está em 4/8 não tem nenhuma. Nós na mesma predefinição continuam se ouvindo, mas cada pacote demora mais no ar e usa mais do ciclo de trabalho. Trocar para uma predefinição que já atende à substituição a redefine para o padrão da predefinição | Padrão da predefinição |
| Substituição da frequência | Substitui por completo a frequência de operação calculada, em MHz. Não ajusta o valor calculado. Enquanto estiver em 0, o campo mostra a frequência calculada com **Auto** ao lado | 0 (usar a calculada) |
| Slot de frequência | Qual slot dentro da faixa da região usar. Em 0, a região escolhe o slot, geralmente pelo nome do canal principal, e o campo mostra esse slot com **Auto** ao lado | 0 (automático) |
| Limite de saltos | Quantas vezes uma mensagem pode ser repetida antes de deixar de ser repassada, de 0 a 7 | 3 |
| Ignorar MQTT | Descarta pacotes que chegaram pelo MQTT em vez de pelo ar. O firmware liga isso sozinho sempre que você define uma região com limite de ciclo de trabalho — as faixas da UE, a Tailândia e a Ucrânia 433 | Desligado, até você definir uma região com limite de ciclo de trabalho |
| OK para MQTT | Permite que os seus pacotes sejam repassados ao MQTT pelos gateways | Desligado |
| Substituir ciclo de trabalho | Ignora o limite de ciclo de trabalho da região. Ilegal na maioria das regiões; ligue-o somente onde a sua licença permitir | Desligado |
| Ventilador do PA desativado | Desliga o ventilador do amplificador de potência. Aparece somente em hardware que tem um | Desligado |
| Predefinições | Equilíbrio entre velocidade e alcance, listado pelo nome completo, como **Long Range - Fast**. Veja [Predefinições de modem](#predefinições-de-modem) | Long Fast. Quando um nó com firmware 2.8 ou mais recente é definido pela primeira vez para a região dos Estados Unidos, o aplicativo escolhe Long Turbo |
| Região | Região regulatória para as faixas de frequência. Você precisa defini-la antes de transmitir. No firmware 2.8 ou mais recente, a primeira região definida também cria a chave de identidade do nó e lhe dá um novo número de nó | Não definida (precisa configurar) |
| Ganho RX aumentado | Ganho extra de recepção nos rádios SX126x; consome um pouco mais de corrente | Ligado |
| Fator de espalhamento | Somente no modo manual: de 5 a 12. Um valor maior alcança mais longe, mas é mais lento. Nos rádios SX127x (RF95), o firmware não aceita 5 nem 6 e usa 11 no lugar | Da predefinição |
| Transmissão ativada | Desligar esta opção torna o nó somente de recepção | Ligado |
| Potência de transmissão | Em dBm. 0 usa a potência mais alta permitida pela região, o que serve para a maioria dos nós | 0 (máximo da região) |
| Modo transparente | Transforma o nó em um modem LoRa bruto para outro programa, como o meshtasticd. O aplicativo pede confirmação antes de ligá-lo, porque mensagens, posições, atualizações de nós e a administração remota param de funcionar pelo aplicativo enquanto ele estiver ligado. Você só pode alterá-lo no nó ao qual está conectado; um nó remoto com essa opção ligada aparece somente para leitura, porque a administração remota não alcança um nó em modo transparente. Firmwares que não suportam o modo ignoram a configuração, e o salvamento informa isso. Veja [Modo transparente](connections#modo-transparente) | Desligado |
| Usar predefinição | Desligue para definir o **Fator de espalhamento**, a **Taxa de codificação** e a **Largura de banda** manualmente, em vez de usar os valores da predefinição do modem | Ligado |

A lista de predefinições também é filtrada pelo que a sua região permite legalmente, então uma predefinição
permitida em uma região não aparece em outra. Por isso, trocar de região pode deixar a sua predefinição atual
ilegal — o aplicativo a corrige sozinho, trocando para a predefinição padrão da região, em vez de deixar uma
configuração inutilizável. A lista de regiões em si é filtrada pelo que o seu firmware suporta, então as regiões
acrescentadas na versão 2.8 aparecem somente na 2.8 ou mais recente, junto com a região que o nó já tiver definida.

Algumas regiões são alocações de radioamador cujas predefinições só podem ser usadas por operadores licenciados. No firmware 2.8 ou mais recente, o aplicativo conhece essas regiões e deixa toda a lista **Predefinições** em cinza até que **Radioamador licenciado (Ham)** esteja ligado para o nó que você está configurando; o texto abaixo do campo informa isso enquanto ele estiver em cinza.

### Predefinições de modem

As predefinições Lite, Narrow, Medium Turbo e Tiny exigem firmware 2.8 ou mais recente — o aplicativo as oculta nos nós mais antigos.

Esta tabela usa os nomes curtos. A lista **Predefinições** escreve cada uma por extenso, como **Long Range - Fast**, **Short Range - Turbo** e **Lite - Slow**.

Os valores de **Limite SNR** são negativos de propósito. O LoRa consegue decodificar sinais *abaixo* do piso de ruído, então um limite mais negativo significa que a predefinição tolera um sinal mais fraco e mais ruidoso (mais alcance). Veja [Como funciona o medidor de sinal](signal-meter) para a explicação completa.

| Predefinição | Alcance | Velocidade | Limite SNR | Ideal para |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Centro urbano denso com linha de visada; aplicações com muitos dados |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Bairros urbanos; prédios a poucas quadras |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Curto alcance suburbano; densidade moderada de prédios |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Áreas suburbanas; densidade moderada de prédios |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Suburbano/rural; alcance moderado com velocidade menor |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | Alcance semelhante ao Long Fast, mas com largura de banda de 500 kHz; taxa de transferência maior |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Uso geral (padrão)** — alcance e velocidade equilibrados |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Rural com algum relevo; uso ocasional |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | Faixa SRD de 866 MHz da UE (largura de banda de 125 kHz); comparável ao Medium Fast |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | Faixa SRD de 866 MHz da UE (largura de banda de 125 kHz); comparável ao Long Fast |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | Faixa de 868 MHz da UE (largura de banda de 62,5 kHz); evita interferência de outros dispositivos |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | Faixa de 868 MHz da UE (largura de banda de 62,5 kHz); comparável ao Long Fast |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Como o Medium Fast, mas com largura de banda de 500 kHz; não é legal em todas as regiões. Exige firmware 2.8 ou mais recente |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | Faixas de radioamador que limitam a largura de banda ocupada; estas predefinições usam 15,6 kHz. Exige firmware 2.8 ou mais recente, um rádio SX126x ou SX127x e um TCXO de ±5 ppm ou melhor |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | As mesmas restrições de faixa do Tiny Fast, com mais alcance. Os mesmos requisitos de firmware, nó e TCXO |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Obsoleta. Ainda pode ser selecionada, mas pode ser removida em uma versão futura do firmware |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Obsoleta. Os firmwares 2.6.5 e mais recentes não a suportam mais |

#### Escolhendo uma predefinição de modem

A predefinição de modem controla o equilíbrio fundamental entre **alcance** e **taxa de dados**:

- **Predefinições mais lentas** usam mais espalhamento, o que torna os sinais decodificáveis em níveis mais fracos (limite SNR mais baixo). Isso significa mais alcance, mas menos bytes por segundo.
- **Predefinições mais rápidas** colocam mais dados em cada transmissão, mas exigem um sinal mais forte para serem decodificadas.

**Orientações práticas:**

- **Mesh urbana (muitos nós, distâncias curtas):** use **Long Fast** (padrão) ou **Short Fast**. Uma velocidade maior significa menos congestionamento no ar quando muitos nós dividem o canal.
- **Mesh rural/esparsa (poucos nós, distâncias longas):** use **Long Moderate**. O alcance importa mais que a velocidade quando os nós estão distantes.
- **Conformidade regulatória na UE, 866/868 MHz:** use **Lite Fast**, **Lite Slow**, **Narrow Fast** ou **Narrow Slow** — são otimizadas para as faixas SRD/868 MHz da UE, com larguras de banda mais estreitas.
- **Enlaces fixos de infraestrutura:** use **Short Turbo** ou **Long Turbo** para enlaces ponto a ponto dedicados, com boas antenas e linha de visada.
- **Ambientes mistos:** fique com o **Long Fast** — é o padrão da comunidade e garante compatibilidade com os outros na sua região.

Todos os nós no mesmo canal precisam usar a mesma predefinição de modem. Nós com predefinições diferentes não se comunicam, mesmo que compartilhem a mesma frequência e a mesma chave de criptografia.

As estimativas de alcance na tabela de [Predefinições de modem](#predefinições-de-modem) supõem terreno plano e antenas modestas. Uma vantagem de altitude (topo de morro, telhado) aumenta muito o alcance efetivo. Um Roteador bem posicionado com Long Fast costuma superar um nó no nível do chão com Long Slow.

## Configuração da tela

Em **Configurações → Configuração do dispositivo → Tela**. Estas configurações controlam a **tela do próprio nó**, não a do aplicativo.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Relógio de 12 horas | Mostra o relógio do nó em formato de 12 horas, em vez de 24 horas | Desligado |
| Sempre apontar para o norte | Aparece somente para um nó com firmware anterior a 2.7.1, ou enquanto a configuração ainda estiver ligada. Os firmwares 2.7.1 e mais recentes a ignoram: o estilo da bússola é escolhido no próprio nó, no menu **Bússola** dele | Desligado |
| Cabeçalho em negrito | Desenha o texto do cabeçalho da tela em negrito | Desligado |
| Intervalo do carrossel | Com que frequência o nó passa sozinho para a próxima tela: **Não definido** (nunca) ou de 15 segundos a 15 minutos | Não definido |
| Deslocamento da bússola | Deslocamento de rotação da rosa dos ventos: **0°**, **90°**, **180°** ou **270°**, cada um com uma variante **Invertida** | 0° |
| Modo de tela | Layout da tela: **Layout padrão 128x64**, **Otimizado para telas de 2 cores**, **Barra superior invertida para telas de 2 cores** ou **Telas TFT em cores completas** | Padrão, ou colorido em nós com tela colorida |
| Unidades de exibição | **Métrico** ou **Imperial** na tela do nó | Métrico |
| Inverter a tela | Inverte o display para uma montagem invertida | Desligado |
| Nomes longos dos nós | Mostra os nomes completos dos nós na tela do nó, em vez dos nomes curtos. Aparece para o firmware 2.7.13 e mais recentes | Desligado |
| Balões de mensagem | Desenha as mensagens na tela do nó como balões. Aparece para o firmware 2.7.19 e mais recentes | Ligado para uma tela colorida de 200 pixels ou mais, senão Desligado |
| Tipo de OLED | Substitui a detecção automática do OLED: **Detectar automaticamente**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** ou **SH1107 girado** | Detectar automaticamente |
| Tela ligada por | Por quanto tempo o display fica aceso depois de um toque em botão ou de uma mensagem recebida: de 15 segundos a 1 hora, ou **Sempre ligada** | 10 minutos |
| Acordar a tela ao toque ou movimento | Acende a tela quando o nó é tocado ou movido. Exige um acelerômetro | Desligado |

## Configuração de posição

Em **Configurações → Configuração do dispositivo → Posição**. Estas configurações definem de onde vem a posição do nó e com que frequência ela é compartilhada.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Intervalo de transmissão | O maior tempo que o nó fica sem transmitir a sua posição: **Não definido**, ou de 1 minuto a 72 horas | 1 hora |
| Posição fixa | Transmite a **Latitude**, a **Longitude** e a **Altitude** digitadas manualmente, em vez de um fix de GPS ao vivo. **Definir a partir da localização deste dispositivo** preenche esses campos com os dados do telefone ou navegador que roda o aplicativo. No Android, quando o app não tem acesso à localização precisa, primeiro ele pede, e você escolhe precisa ou aproximada. O botão que define a posição fixa a partir da sua localização agora funciona também no computador. | Desligado |
| GPIO de ativação do GPS / GPIO de recepção do GPS / GPIO de transmissão do GPS | Avançado: os pinos aos quais um módulo GPS adicional está ligado. Ficam ocultos em placas cujo fabricante já ligou o GPS, a menos que um pino já tenha um valor | 0 |
| Modo GPS | **Ativado**, **Desativado** ou **Não presente**. Fica oculto enquanto a **Posição fixa** estiver ligada | Depende do hardware |
| Distância mínima | Em metros. Com o **Posicionamento inteligente** ligado, quanto você precisa se mover para que uma transmissão seja feita | 100 m |
| Intervalo mínimo | Com o **Posicionamento inteligente** ligado, o menor intervalo entre transmissões, depois que a distância for atingida | 5 minutos |
| Sinalizadores de posição | Um grupo de caixas de seleção que escolhe quais campos vão junto com a posição, como altitude, referência e precisão, satélites visíveis e carimbo de data/hora | **Altitude**, **Altitude é o nível médio do mar**, **Velocidade do veículo**, **Rumo do veículo**, **DOP**, **Número de satélites** |
| Posicionamento inteligente | Transmite com base no movimento, e não apenas no relógio | Ligado |
| Intervalo de atualização | Com que frequência o nó pede um fix ao seu GPS. Fica oculto enquanto a **Posição fixa** estiver ligada | 2 minutos |

## Configuração de energia

Em **Configurações → Configuração do dispositivo → Energia**. Estas configurações trocam a duração da bateria pela disponibilidade.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Substituição do multiplicador ADC | Ativa uma correção manual para as leituras de tensão da bateria | Desligado |
| Substituição do ADC | O próprio fator de correção, mostrado somente enquanto a substituição estiver ligada | — |
| Endereço I2C do INA_2XX da bateria | Endereço de um sensor de energia da série INA externo, se houver um instalado | 0 |
| Tempo mínimo acordado | O menor tempo que o nó fica acordado depois de despertar | 10 segundos |
| Economia de energia | Dormir o máximo possível. Nas funções Rastreador e Sensor, isso inclui o rádio LoRa. Não é para um nó que você usa com o aplicativo, nem para um sem botão do usuário | Desligado |
| Desligar ao perder energia | Quanto tempo depois que a energia externa é removida o nó se desliga. **Não definido** desativa a função, e valores abaixo de 30 segundos sobem para 30 | Não definido |
| Duração do sono profundo | Quanto tempo dura o estado de sono mais profundo | — |
| Tempo de espera pelo Bluetooth | Quanto tempo esperar por um telefone se conectar antes de dormir | 1 minuto |

## Configuração de rede

Em **Configurações → Configuração do dispositivo → Rede**, em nós com Wi-Fi ou Ethernet. Quando o nó
estiver em uma rede, um cartão **Conexões atuais:** no topo mostra o **IP Wi-Fi:** ou o **IP Ethernet:** dele.

> ⚠️ **Aviso:** ligar o **WiFi ativado** ou a **Ethernet ativada** encerra a conexão Bluetooth entre o seu telefone e o nó. Depois, reconecte pela rede na tela [Conexões](connections), ou desligue o Wi-Fi de novo pela própria tela do nó ou por USB. Salvar esta tela também sempre reinicia o nó.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Modo de endereço | **DHCP**, ou **Estático** com os quatro campos de endereço que seguem | DHCP |
| Ethernet ativada | Usa uma conexão com fio. Aparece somente em hardware que tem Ethernet | Desligado |
| IP / Gateway / Sub-rede / DNS | O endereço estático, mostrado somente quando o **Modo de endereço** é **Estático** | — |
| Servidor NTP | Servidor de sincronização de horário | `meshtastic.pool.ntp.org` |
| Senha | Senha da rede. Aparece somente depois que o **WiFi ativado** estiver ligado | — |
| Servidor Rsyslog | Servidor de registro remoto | — |
| SSID | Nome da rede à qual se conectar. Aparece somente depois que o **WiFi ativado** estiver ligado. **Escolher uma rede Wi-Fi da lista** mostra as redes de 2,4 GHz ao redor do telefone ou computador (a rede atual fica no topo; um cadeado marca as redes com senha). Depois que você escolhe uma rede com senha, uma janela separada pede a senha, e, após **Conectar**, o rádio recebe a rede e a senha de uma vez e entra nela (como **Enviar**); uma rede sem senha conecta na hora. O aplicativo nunca lê as senhas salvas do telefone. **Ler QR code de Wi-Fi** preenche o campo e a **Senha** a partir de um QR code padrão de Wi-Fi; no Android, encostar o telefone em uma etiqueta NFC de Wi-Fi com esta tela aberta faz o mesmo, e o aplicativo oferece abrir as configurações do sistema se o NFC estiver desligado | — |
| Transmissão UDP | Compartilha o tráfego da mesh com outros nós pela rede local | Desligado |
| WiFi ativado | Conecta o nó ao Wi-Fi | Desligado |

![Configuração de rede com um endereço IPv4 estático digitado](../../assets/screenshots/settings_ipv4_field.png)

## Configuração de Bluetooth

Em **Configurações → Configuração do dispositivo → Bluetooth**, em nós com Bluetooth.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Bluetooth ativado | Liga ou desliga o Bluetooth do nó | Ligado, exceto em alguns nós com tela colorida |
| PIN fixo | Código PIN para o pareamento, usado com **PIN fixo**. Precisa ter seis dígitos de 100000 a 999999, então um zero à esquerda não é permitido. O campo fica vermelho e o **Salvar** fica desabilitado quando você edita o PIN para um valor inválido, ou quando o **Modo de pareamento** é **PIN fixo** e o PIN é inválido | 123456 |
| Modo de pareamento | **PIN aleatório**, **PIN fixo** ou **Sem PIN (apenas conectar)** | **PIN aleatório** em nós com tela, **PIN fixo** em nós sem tela |

## Configuração de segurança

Em **Configurações → Segurança**. A tela é agrupada em cartões: **Autenticidade dos pacotes**, **Chave de mensagem direta** (o par de chaves do seu nó), **Chaves de administrador**, **Registros** e **Administração**.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Chave de administrador | Chaves públicas autorizadas a administrar este nó remotamente, até três | Nenhuma |
| Chaves de backup | Salva um backup criptografado das chaves do nó neste telefone. Somente para o seu próprio nó, e não no aplicativo para computador | — |
| Registros de depuração | Envia o registro de depuração ao vivo pela serial, e permite ver e exportar os registros do nó com a posição ocultada pelo Bluetooth | Desligado |
| Excluir backup de chaves | Remove o backup de chaves guardado neste telefone | — |
| Dispositivo gerenciado | Bloqueia toda a lista Configuração, não só os canais — cada configuração do nó fica somente leitura, e só um administrador pode alterar qualquer coisa. Só pode ser selecionado depois que uma **Chave de administrador** tiver uma chave de 32 bytes, e salvar sem nenhuma chave de administrador de 32 bytes desliga a opção. O aplicativo verifica só o tamanho, então confirme que um dispositivo administrador tem a chave privada correspondente antes de ligar esta opção. Se todas as chaves de administrador forem perdidas, a única recuperação é apagar o nó com o [Web Flasher](https://flasher.meshtastic.org) | Desligado |
| Chave privada | A chave privada do seu nó (trate com cuidado). Aparece ocultada quando você vê outro nó pela administração remota — o firmware não a envia | Gerada pelo nó |
| Nível de proteção | Como são tratados os pacotes sem assinatura: **Estrito — exigir autenticação**, **Equilibrado — preferir autenticados** ou **Compatível — aceitar sem assinatura**. Exige firmware que suporte assinatura de pacotes; o modo **Estrito** pede confirmação | Compatível |
| Chave pública | A chave pública do seu nó (somente leitura) | Derivada da chave privada |
| Gerar nova chave privada | Emite um novo par de chaves para este nó, depois de uma confirmação. Todo par que conhecia a sua chave antiga precisa aprender a nova | — |
| Restaurar chaves | Grava de volta no nó as chaves de backup (disponível depois que existir um backup) | — |
| Console serial | Console serial pela API Stream | Ligado |

### Modo de bloqueio

O bloqueio criptografa o armazenamento do dispositivo e exige uma frase-senha a
cada conexão. Ele precisa de firmware compatível; a linha não aparece sem ele.

> ⚠️ **Aviso:** não há recuperação de frase-senha. Se você a perder, será preciso apagar o
> dispositivo para voltar a usá-lo, o que destrói as suas chaves, canais e configurações.

Ao ativá-lo, você precisa definir e confirmar uma frase-senha, e confirmar que **ele bloqueia a porta de depuração
(SWD) nos equipamentos em que o bloqueio entra em vigor**. Essa parte não é reversível pelo aplicativo. Se você
desligar o bloqueio depois, o armazenamento é descriptografado e o dispositivo reinicia, mas a porta continua
bloqueada. Reabri-la exige um apagamento completo do chip com uma sonda de depuração, o que destrói tudo no dispositivo.

Junto com a frase-senha, você define os limites que encerram uma sessão automaticamente:

| Campo | O que faz |
|---|---|
| Inicializações restantes | Quantas inicializações do dispositivo o estado desbloqueado sobrevive. Começa em 50 |
| Horas até expirar | Tempo de vida, pelo relógio, do estado desbloqueado |
| Limite da sessão (minutos) | Um limite de tempo ligado por inicialização para o estado desbloqueado. 0, o padrão, significa sem limite |

Depois de ativo, a linha mostra *Ativo — armazenamento criptografado, esta conexão
autenticada* quando desbloqueado, ou *Ativo — digite sua frase-senha para desbloquear esta
conexão* quando não. **Bloquear agora** encerra a sessão atual na hora. Tentativas
repetidas com frase-senha errada são limitadas por um atraso antes que você possa tentar de novo.

## Tópicos relacionados

- [Configurações — Módulos e administração](settings-module-admin) — módulos de recursos opcionais e administração do dispositivo
- [Medidor de sinal](signal-meter) — como as predefinições de modem afetam os limites de qualidade do sinal
- [Configuração LoRa](https://meshtastic.org/docs/configuration/radio/lora) — referência detalhada das configurações LoRa no meshtastic.org
- [Configuração inicial](https://meshtastic.org/docs/getting-started/initial-config) — guia de configuração de região no meshtastic.org
