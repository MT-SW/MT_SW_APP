---
title: Atualizações de firmware
parent: Guia do utilizador
nav_order: 13
last_updated: 2026-12-18
description: Atualize o firmware do seu nó por Bluetooth, Wi-Fi ou USB — processo OTA, canais de versão, verificações prévias e recuperação.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Atualizações de firmware

Mantenha o seu nó da rede mesh atualizado com o firmware mais recente, para novas funcionalidades, correções de erros e melhorias de segurança.

## Verificar atualizações

1. Abra as **Definições** do nó ligado e, em **Avançado**, toque em **Atualização de firmware**. A entrada só aparece nos nós compatíveis com OTA.
2. O ecrã abre com um cartão para o seu rádio: a imagem e o nome, o firmware que está a correr e a comparação com a versão escolhida: **Atualizado**, **A versão X está disponível** ou **A versão X é mais antiga do que este firmware** quando instalar a versão provocaria uma descida de versão no rádio. **Avançado** no cartão mostra o destino PlatformIO e a arquitetura, para apoio técnico.
3. Por baixo do cartão, escolha um canal de versões. As notas da versão escolhida ficam por baixo do botão **Atualizar**. Uma versão mais recente aparece logo no topo e fica escolhida por predefinição, também no MT_SW_FIRMWARE, e as placas novas de uma publicação surgem na lista sem atualizar a aplicação.

![O cartão do rádio com uma atualização disponível](../../assets/screenshots/firmware_radio_card.png)

A aplicação também lhe indica quando o nó ligado está atrás da última versão estável. O separador **Ligar** mostra um cartão **Atualização de firmware disponível** com a versão instalada e a versão estável, e uma notificação diz o mesmo uma vez por nó e versão. O botão diz **Atualizar** quando a aplicação consegue atualizar o nó através da ligação atual, e abre o ecrã de Atualização de firmware com a versão estável já selecionada. Diz **Abrir o Flasher do MT_SW_APP** quando a aplicação não consegue.

## Métodos de atualização

O ecrã de Atualização de firmware escolhe o método conforme a forma como o nó está ligado. O botão **Atualizar** tem o ícone do método: Bluetooth, Wi-Fi ou USB.

| Ligação | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Rede | — | Wi-Fi OTA | — |
| USB | Transferência de ficheiros USB | — | Transferência de ficheiros USB |

Onde a tabela não tem método, o ecrã indica que as atualizações de firmware não são suportadas com esta ligação. Ligue de outra forma, ou use o [Web Flasher](https://flasher.meshtastic.org).

### OTA (pelo ar) por Bluetooth

O método de atualização mais comum para utilizadores de Android:

> ⚠️ **Aviso:** Interromper uma atualização de firmware pode deixar o nó incapaz de arrancar. Mantenha o telemóvel ou o computador por perto e ambos os dispositivos ligados até a atualização terminar.

1. Certifique-se de que o nó está ligado por Bluetooth.
2. Vá ao ecrã de Atualização de firmware.
3. Escolha **Estável**, **Alfa**, **Nightly** ou **Ficheiro local** e, depois, selecione a versão de firmware pretendida.
4. Verifique a lista **Antes de atualizar, certifique-se de que:** por cima do botão: o rádio está carregado ou ligado à corrente, o telemóvel ou o computador fica perto dele e a aplicação fica aberta até terminar. Por Wi-Fi, a segunda linha diz «o telemóvel ou o computador e o dispositivo ficam na mesma rede», e por USB «o cabo fica ligado».
5. Toque em **Atualizar**. A atualização começa de imediato. Com **Apagar dispositivo durante a atualização** ativado, **Apagar e atualizar?** pergunta primeiro. Em **Ficheiro local**, o botão diz **Selecionar ficheiro local** e abre o seletor de ficheiros.
6. Aguarde até a atualização terminar. O ecrã indica o passo em que está: **A preparar o rádio**, **A enviar firmware** e depois **A reiniciar o rádio**. Enquanto a aplicação comunica com o rádio, **Detalhes** mostra o que está a fazer naquele momento.

![A lista de verificação por cima do botão Atualizar](../../assets/screenshots/firmware_checklist.png)

![A enviar firmware, com o progresso da transferência](../../assets/screenshots/firmware_sending.png)

Enquanto a atualização transfere, processa, envia ou verifica, o ecrã mantém-se ligado. Durante uma atualização, incluindo a verificação do bootloader, o botão ou o gesto de voltar do sistema e a seta na barra superior perguntam **Parar atualização?** com **Parar** e **Continuar**. Um nó que está a meio de uma atualização continua em modo de atualização até terminar ou recuperá-lo. Também pode tocar em **Jogar Chirpy Hop** para jogar um pequeno jogo de corrida: toque para saltar, deslize para baixo para se agachar. O progresso da atualização continua visível por cima do jogo, e o botão de voltar regressa ao ecrã de atualização. Quando a atualização termina ou falha, o jogo para e oferece **Voltar à atualização**. A sua melhor pontuação fica guardada neste dispositivo.

![Firmware a procurar atualizações](../../assets/screenshots/firmware_checking.png)

Algumas placas vêm com um bootloader que não aceita atualização por Bluetooth. Nestes casos, o ecrã mostra um cartão de aviso antes de começar, com uma dica para a placa, quando existe. **Não mostrar novamente para este dispositivo** oculta-o para esse nó. Quando um bootloader nRF original limita a velocidade do envio, o ecrã di-lo durante o envio e outra vez no ecrã de sucesso, com uma ligação para o Meshtastic nRF52 Bootloader, que torna as atualizações por Bluetooth muito mais rápidas.

#### Apagar dispositivo durante a atualização

Onde a aplicação o oferece, aparece um interruptor **Apagar dispositivo durante a atualização** por cima do botão de atualização. É uma opção ativada de propósito para cada atualização e nunca fica guardada.

| Método | O que o apagamento faz |
|---|---|
| OTA por BLE / Wi-Fi | Repõe o dispositivo para as definições de fábrica quando a atualização estiver verificada. Todas as definições e o emparelhamento Bluetooth são removidos. |
| USB | Apaga completamente a memória flash do dispositivo e, depois, instala de raiz o firmware selecionado. |

Não é oferecido para um ficheiro de firmware local nem durante uma atualização de recuperação; o apagamento por USB segue a sequência de manutenção abaixo (Android e computador). Por USB, é oferecido apenas para nós nRF52 e RP2040, e quando a aplicação não consegue apagar um deles em segurança, o interruptor aparece desativado com o motivo. Depois, o dispositivo precisa de ser configurado — e emparelhado — de novo.

### Hardware desconhecido: escolher o tipo

Quando a aplicação não consegue saber o que é o hardware (uma placa feita em casa / PRIVATE_HW, ou uma porta ou dispositivo escolhido sem ligação), o ecrã de atualização mostra os botões **ESP32**, **nRF52** e **RP2040**. A escolha define o instalador usado; depois escolhe o seu próprio ficheiro. Um tipo que não pode ser gravado com a ligação atual fica a cinzento. Todas as versões (com cabo onde o sistema o permite). Sem ligação, os botões só aparecem depois de escolher **Não está na lista (DIY ou outro)** no fim da lista de modelos. A pergunta e essa entrada só aparecem com o ficheiro local, porque não há nada para transferir para uma placa destas.

### ESP32 por Bluetooth sem ligação à aplicação

Um ESP32 em funcionamento que não está ligado à aplicação pode ser escolhido na lista de dispositivos Bluetooth (separador «Outro dispositivo»), indicando o modelo, e gravado com um ficheiro. A aplicação envia então ao dispositivo o comando de modo OTA diretamente e escreve o ficheiro por Bluetooth.

Só funciona se o dispositivo já tiver uma partição OTA (isto depende da forma como foi instalado; a aplicação não a consegue alterar). Sem ela, o dispositivo recusa e nada é alterado. Também não funciona num dispositivo com o modo gerido ativado. Se não houver partição OTA, ligue o dispositivo com um cabo e faça uma instalação completa na aplicação (ficheiro de fábrica / completo, também o seu próprio ficheiro completo da nossa distribuição). Uma instalação completa apaga definições, canais e chaves, por isso guarde primeiro uma cópia de segurança dos seus dados. Depois disso, a partição OTA fica disponível.

### OTA por Wi-Fi (ESP32 ligado à rede)

Quando um nó ESP32 está ligado pela rede em vez de Bluetooth, a aplicação oferece **Wi-Fi OTA**, que envia a mesma atualização por TCP:

1. Ligue-se ao nó pela rede (veja [Ligações](connections)).
2. Abra o ecrã de Atualização de firmware e escolha uma versão.
3. Toque em **Atualizar**. Mantenha o nó e o telemóvel ou o computador na mesma rede durante toda a transferência.

O Wi-Fi OTA instala a imagem da aplicação do ESP32, um ficheiro `.bin`, em vez do `.uf2` usado numa atualização por USB. A aplicação escolhe automaticamente o ficheiro certo da versão.

#### Primeira vez num ESP32 com firmware MT_SW: o ficheiro completo (`-full.bin`)

A atualização pelo ar (OTA) a partir desta aplicação só funciona num ESP32 depois de ter gravado uma vez um ficheiro completo especial (`-full.bin`).

- Grave esse ficheiro a partir de uma página web: o web flasher original ou outro. Gravá-lo a partir desta aplicação não vai funcionar.
- **Aviso:** o ficheiro apaga todas as definições do dispositivo. Faça primeiro uma cópia de segurança das definições, depois grave o ficheiro e, por fim, restaure as definições.
- Depois disso, todas as atualizações seguintes por Wi-Fi funcionam a partir desta aplicação.
- Se já tiver gravado o firmware original com o web flasher e usou a opção de apagar, está tratado e pode atualizar logo.
- Se precisar de um `-full.bin` para o seu dispositivo, peça à equipa do MT_SW e diga-lhes qual é o seu hardware.

A mesma informação aparece no ecrã de Atualização de firmware quando escolhe **Ficheiro local** para um ESP32.

### ESP32 por USB (Android e computador)

**Escolha e ferramentas:** «Atualização de software» ou «Instalação completa»; as definições avançadas estão atrás da engrenagem.

**Ferramentas ESP32 (Android e computador).** Cópia de segurança automática das definições antes de gravar (pode ser desligada), verificação de que o ficheiro cabe na partição, cópia de segurança completa da memória para um ficheiro, informação do chip e um monitor de série. Não testado num dispositivo. As cópias de segurança contêm as chaves do dispositivo; não as partilhe.

**Mais opções USB para ESP32.** Atrás da engrenagem do ESP32: envio comprimido (ativado por omissão), velocidade até 921600, endereços predefinidos para ficheiros extra e apagamento da memória com confirmação. O tamanho da memória flash é lido do chip. Não testado num dispositivo.

**Instalação limpa a partir de uma versão por USB.** Com a instalação completa ativada, a aplicação transfere ela própria o ficheiro .factory.bin do dispositivo. Não testado num dispositivo.

Ligue o dispositivo com um cabo e ligue-se a ele por USB. Um ficheiro de aplicação simples grava apenas a aplicação. Os ficheiros de fábrica e completos precisam de «Instalação completa». O modo avançado permite um endereço, mais ficheiros, apagar a memória flash (só na instalação completa) e uma escrita mais rápida. iPhone/iPad não permitem isto.

### Atualização por USB na aplicação

Quando o seu nó nRF52 ou RP2040 está ligado por **USB/série** (em vez de Bluetooth), o ecrã de Atualização de firmware oferece **Transferência de ficheiros USB**. A aplicação reinicia o dispositivo em modo de atualização e depois mostra **Atualizar por USB** como passos numerados: o primeiro, colocar o rádio em modo de atualização, já está feito, e **Escolher unidade** pede a unidade do dispositivo; depois, a aplicação grava o ficheiro `.uf2` nela. No computador, esse passo diz **Guardar firmware** e guarda o ficheiro através de um seletor de ficheiros. Esta opção só aparece numa ligação USB/série. Não está disponível por Bluetooth, e os nós ESP32 não têm caminho de atualização por USB na aplicação.

![Atualizar por USB em passos numerados, como o computador os mostra](../../assets/screenshots/firmware_usb_steps.png)

A aplicação web faz a mesma atualização por Web Serial: reinicia o nó em modo DFU e guarda o `.uf2` através da janela de guardar do navegador; escolha ali a unidade DFU do nó. Onde o navegador não tem janela de guardar, o ficheiro chega como transferência, e a atualização só termina quando o copiar para essa unidade. É a única atualização que a aplicação web oferece; as atualizações por Bluetooth e os nós ESP32 precisam da aplicação para Android ou computador, ou do [Web Flasher](https://flasher.meshtastic.org). A lista de versões só se transfere em sites que o servidor de firmware permite, por isso uma cópia self-hosted da aplicação web atualiza a partir de um ficheiro local.

Um bootloader nRF do fabricante fornecido como `.zip` (por exemplo, RAK WisBlock RAK4631) não pode ser copiado para a unidade. Use a atualização do bootloader da aplicação ou grave o `.zip` com uma ferramenta de DFU série, como o `adafruit-nrfutil`. Um bootloader fornecido como `update-....uf2` **pode** ser instalado copiando-o para a unidade; é assim que funciona a própria atualização do bootloader da aplicação. A aplicação mostra uma dica quando se aplica o caminho apenas por série.

### Apagamento de fábrica e atualização do bootloader

Numa ligação **USB/série**, os dispositivos nRF52 e RP2040 podem ser apagados como parte de uma atualização — é a opção **Apagar dispositivo durante a atualização** descrita antes nesta página. Os dispositivos nRF52 oferecem ainda **Atualizar bootloader** quando existe um bootloader atualizado publicado para a placa; os dispositivos RP2040 não usam nenhum bootloader Adafruit, por isso nunca o veem. A atualização instala o [Meshtastic nRF52 Bootloader](https://github.com/meshtastic/nRF52_Bootloader) indicado no cartão.

Ambos funcionam no Android e no computador (no computador escolhe a pasta da unidade do dispositivo). No iPhone/iPad não existem — use o [Web Flasher](https://flasher.meshtastic.org) num computador.

Escolha uma versão de firmware antes de qualquer uma delas: a aplicação esconde ambas até escolher uma versão, porque o firmware é reinstalado depois de o dispositivo ser apagado ou de o novo bootloader ser escrito.

Tanto um apagamento por USB como uma atualização do bootloader escrevem dois ficheiros seguidos, por isso é-lhe pedido que escolha a unidade de atualização do dispositivo duas vezes: uma para a imagem de apagamento ou do bootloader e outra para o firmware. Cada passagem mostra os seus passos numerados. Um apagamento começa logo que toca em **Escolher unidade** e escolhe a unidade; uma atualização do bootloader mostra primeiro as versões instalada e mais recente, e nada é escrito até tocar em **Instalar bootloader**. **Ignorar** reinstala o firmware sem ele.

A aplicação lê o `INFO_UF2.TXT` da unidade que selecionou para confirmar que é mesmo a unidade de atualização do dispositivo e para identificar a placa antes de escrever seja o que for.

Numa atualização do bootloader, a aplicação também lê do `INFO_UF2.TXT` a versão do bootloader instalada e mostra-a ao lado da versão mais recente antes de escrever seja o que for. Quando o firmware em execução não indica o seu bootloader, a versão instalada só aparece depois de o dispositivo reiniciar em modo de atualização. Se as duas coincidirem, o bootloader fica como está: toque em **Seguinte** para reinstalar o firmware. Caso contrário, escolha **Instalar bootloader** para o gravar, ou **Ignorar** para reinstalar o firmware sem o alterar.

![O bootloader instalado e o mais recente antes de se escrever seja o que for](../../assets/screenshots/firmware_bootloader_review.png)

No nRF52, a aplicação tem de já saber que stack Bluetooth o seu dispositivo usa antes de começar, porque não consegue ler o bootloader até o dispositivo reiniciar. Se não conseguir confirmar a stack, recusa apagar e indica-lhe o [Web Flasher](https://flasher.meshtastic.org). No Web Flasher, escolher a stack Bluetooth errada pode deixar o nó recuperável apenas com um programador de hardware.

Quando a unidade estiver legível, a forma como um dispositivo nRF52 é apagado depende do seu bootloader:

- **Os bootloaders mais recentes apagam-se sozinhos.** Um bootloader que anuncia suporte de apagamento de fábrica no `INFO_UF2.TXT` (OTAFIX 2.4 e posteriores) aceita um único ficheiro de apagamento, independente da placa. O bootloader apaga as suas definições, canais, chaves e a lista de nós guardada, deixa o firmware instalado no lugar e volta como unidade de atualização um ou dois segundos depois, para o ficheiro de firmware. Neste caminho não há escolha de stack Bluetooth que possa correr mal.
- **Os bootloaders mais antigos precisam de um apagamento específico da stack Bluetooth.** Nestes, a aplicação escreve um pequeno programa de apagamento adequado à stack Bluetooth do seu dispositivo e depois arranca-o pela porta série. Se a unidade indicar uma stack diferente da esperada, a aplicação recusa em vez de adivinhar.

A aplicação escolhe o caminho a partir do que a unidade indica; não é você que escolhe.

Tal como por Bluetooth, **Atualizar bootloader** pergunta qual o bootloader a instalar (ver abaixo) e o que colocar a seguir: **o seu próprio ficheiro .uf2** ou a versão oficial, que só é escrita quando a escolher, depois de um aviso.

### Versão do bootloader e atualização por Bluetooth

Um nó nRF52 com firmware que indica a versão do bootloader mostra-a enquanto está a funcionar. O cartão do dispositivo no ecrã de firmware apresenta então uma linha **Bootloader** com a versão mais recente ao lado, em qualquer ligação. Todos os bootloaders anteriores à 2.6.0 indicam o mesmo valor, por isso aparecem como **Bootloader: anterior a 2.6.0**. Um nó que não indica nenhuma versão não mostra essa linha.

O ecrã oferece **Atualizar bootloader** por Bluetooth quando se verificam todas estas condições:

- o nó está ligado por Bluetooth

Depois de tocar no botão, escolhe **qual bootloader** instalar:

- **Última versão** (predefinida). Se o dispositivo já a tiver, nada é escrito.
- **Outra versão**, incluindo as mais antigas, a partir da lista de versões lida da internet; a transferência é verificada pela sua soma de controlo.
- **Ficheiro de bootloader próprio**: `.zip` por Bluetooth, `.uf2` por USB.

O último pacote de bootloader transferido fica guardado na aplicação: o mesmo pode ser instalado de novo sem internet, e a lista de versões da última transferência continua disponível. O firmware original continua a ser transferido da internet.

No ecrã de atualização, **Bootloaders guardados** mantém pacotes para até 5 modelos (uma versão por modelo) para locais sem internet. Um pacote guardado é usado automaticamente. Quando sai uma versão mais recente, **Atualizar** transfere-a para os modelos guardados, **Substituir** troca um modelo por outro e **Apagar** liberta espaço. Traga o seu próprio ficheiro de firmware.

Ao guardar, escolhe o **modelo e a versão**. Quando sai uma mais recente, o ecrã de atualização pergunta se a transfere para todos os modelos guardados, para um só, ou se deixa para mais tarde. **Bootloader manual** (uma placa nRF52 feita em casa ou sem modelo conhecido) deixa escolher um modelo e uma versão, transferir uma vez ou guardar, e instalá-lo com o seu próprio ficheiro de firmware. O nome do modelo não é verificado nesse caso: uma escolha errada pode inutilizar o dispositivo.

**nRF por cabo** (Android e computador): com um dispositivo nRF52, ligado ou escolhido na lista, o ecrã de atualização oferece **Atualizar bootloader** e **Apagar** (só apagar, ou apagar e instalar o firmware). A aplicação reinicia sozinha o dispositivo em modo de atualização (ligado, ou escolhido na lista de portas); se não aparecer nenhuma unidade, prima RESET duas vezes. Depois escolha a unidade. Por Bluetooth, um bootloader também pode ser instalado num dispositivo escolhido sem ligação (**Atualizar bootloader**).

**Apagar nRF52 por Bluetooth (todas as versões).** O botão **Apagar** também funciona por Bluetooth, inclusive no iPhone/iPad e sem internet: a aplicação envia o seu próprio pequeno programa, que apaga definições, canais, chaves, a lista de nós e os emparelhamentos num nRF52840, e depois instala o firmware ou deixa o dispositivo em modo de atualização. O bootloader não é alterado; a memória externa não é apagada. Antes de qualquer apagamento (também por cabo), a aplicação pergunta uma segunda vez e tem de marcar uma caixa. Não testado num dispositivo.

Atualização: um dispositivo que reinicia durante a escrita na unidade já não é dado como falha; surge uma dica para desligar o USB durante uma atualização do bootloader. Qualidade do ar: índices de VOC e NOx.

Até 5 versões oficiais de firmware podem ser guardadas para uso no terreno, em engrenagem no ecrã de atualização; por cabo, a aplicação oferece instalar o firmware depois do bootloader.

Os ficheiros de apagamento são guardados com os bootloaders, em engrenagem.

O ecrã tem um único botão **Atualizar bootloader**; escolher o modelo e a versão manualmente abre-se a partir da sua janela (de imediato por Bluetooth). **Apagar** fica a cinzento quando não pode ser usado.

Por Bluetooth, o botão **Atualizar bootloader** reinicia sozinho o dispositivo em modo de atualização (todas as versões).

Os bootloaders guardados abrem a partir da **engrenagem** na barra superior do ecrã de atualização, com qualquer dispositivo (também ESP32) ou sem nenhum.

**Aviso:** um bootloader errado, danificado ou mais antigo pode inutilizar o dispositivo de forma permanente. Outra versão ou um ficheiro próprio exigem «Compreendo o risco». A aplicação não consegue verificar se o seu ficheiro próprio serve para a placa.

A aplicação também pergunta o que instalar depois do bootloader: **o seu próprio ficheiro .zip de OTA** ou a versão original. A original só é instalada quando a escolher, depois de um aviso de que outro firmware (por exemplo, MT_SW_FIRMWARE) perderia algumas funções. Quando o dispositivo tem um firmware mais recente do que os oficiais, só lhe é oferecido o seu próprio ficheiro.

Desligue o cabo USB antes de começar. Com um cabo ligado, o novo bootloader aparece como unidade de atualização, não por Bluetooth, e a aplicação não consegue enviar o firmware.

A aplicação envia o novo bootloader por Bluetooth e depois instala o seu ficheiro ou a versão original, porque ao escrever o bootloader este é apagado. A atualização completa demora cerca de 10 minutos. Depois disso, a linha **Bootloader** mostra a versão mais recente.

Antes de escrever, a aplicação verifica a transferência e lê o nome da placa a partir do bootloader. Se o pacote falhar a verificação, nada é escrito. Por Bluetooth, a atualização só funciona num bootloader que use o DFU Legacy. Em qualquer outro, a atualização para sem escrever nada e a aplicação tenta devolver o nó ao seu firmware. Se ficar em modo de atualização, veja [Atualização bloqueada](#atualização-bloqueada). Se o bootloader indicar outra placa ou nenhuma, nada é escrito e o nó reinicia com o seu firmware.

Um nó que não volta a ligar por Bluetooth depois de o bootloader ser escrito pode ser concluído de qualquer das formas: instale o firmware a partir da sua unidade de atualização por USB, ou desligue-o, reinicie-o e use **Retomar atualização de firmware** no separador **Ligar**.

### O que o bootloader nRF52 faz

A versão 2.6.0 e posteriores do Meshtastic nRF52 Bootloader faz o seguinte enquanto a unidade de atualização estiver disponível.

- **Cópia de segurança.** `CURRENT.UF2` na unidade é uma cópia do firmware instalado. Copie-o para fora para fazer uma cópia de segurança, ou de volta para a unidade para reinstalar.
- **Ecrã.** Num nó com ecrã, o título mostra BOOTLOADER, ERASE, WRONG FILE ou NO FIRMWARE, e uma barra de progresso mostra a cópia.
- **Relatório de falha.** Depois de uma falha, o bootloader regista-a uma vez, e a aplicação mostra **O bootloader comunicou uma falha:** com os valores `id`, `pc` e `info` na primeira vez que lê a unidade durante uma atualização por USB.
- **Ficheiro errado.** Um ficheiro de firmware que a placa não consegue aceitar é recusado com WRONG FILE.
- **Cópia interrompida.** Se o cabo for retirado a meio da cópia, o nó fica sem firmware. Volte a ligá-lo e copie o firmware mais uma vez.
- **Inativo.** Ao fim de 6 minutos sem atividade de atualização, um nó com firmware arranca-o. Um nó sem firmware continua à espera.
- **Placas com um só botão.** O T1000-E e o MeshTracker X1 não têm botão de reset. Mantenha o botão premido cerca de 3 segundos enquanto o nó liga, para entrar em modo de atualização. Ejete a unidade do computador para sair sem copiar nenhum ficheiro. A atualização por USB da aplicação não precisa de botão.

### Outras opções de gravação

Para recuperação, ou quando não há OTA nem USB na aplicação:
- Use o [Meshtastic Web Flasher](https://flasher.meshtastic.org)
- Ou a [ferramenta de linha de comandos Meshtastic CLI](https://meshtastic.org/docs/getting-started/flashing-firmware) no computador

## Canais de versão

| Canal | Descrição |
|---------|-------------|
| Estável | Recomendado para a maioria dos utilizadores; versões testadas |
| Alfa | Versões de pré-visualização; podem conter erros |
| Ficheiro local | Grave um ficheiro de firmware que escolher você mesmo, em vez de uma versão transferida. O botão diz **Selecionar ficheiro local**, e a aplicação pede que confirme o nome do ficheiro antes de gravar |

## Lista de verificação antes da atualização

Antes de atualizar:
- [ ] Bateria acima de 50%, recomendado. A própria aplicação só recusa iniciar uma atualização quando o nó indica 10% ou menos
- [ ] Uma ligação estável pelo método com que vai atualizar: Bluetooth, Wi-Fi ou USB
- [ ] Anote as suas definições atuais (podem repor-se em mudanças de versão principal)
- [ ] Leia as notas da versão para ver alterações incompatíveis
- [ ] Atualize a própria aplicação MT_SW, antes ou em conjunto com as atualizações de firmware, para garantir compatibilidade

## Depois da atualização

Depois de o firmware ser escrito, a aplicação verifica a atualização e espera que o dispositivo volte a ficar online:

![A reiniciar o rádio enquanto a aplicação espera que ele volte a ligar](../../assets/screenshots/firmware_verifying.png)

Quando a atualização for bem-sucedida:
- O nó reinicia automaticamente
- A ligação Bluetooth é restabelecida
- Verifique se as suas definições estão intactas
- Confirme a nova versão no cartão do rádio no topo do ecrã de Atualização de firmware — também aparece na página de detalhes do nó e no ecrã de Ligações

![Atualização de firmware concluída com sucesso](../../assets/screenshots/firmware_success.png)

## Resolução de problemas

### Atualização bloqueada

Se a atualização parecer congelada:
- Dê-lhe um minuto. Depois de escrever a imagem, a aplicação espera até **60 segundos** que o nó volte e indique a nova versão, por isso uma pausa na fase de verificação é normal.
- Se continuar bloqueada depois disso, desligue e volte a ligar a energia do nó.
- Tente a atualização outra vez.

A mensagem **Tempo esgotado na verificação. O dispositivo não voltou a ligar a tempo.** significa que a imagem foi escrita, mas o nó não voltou dentro desse intervalo. **Tentar novamente** volta a esperar pelo nó sem escrever nada, e **Concluído** fecha o ecrã. Se o nó continuar sem voltar, desligue e volte a ligar a energia, depois reabra o ecrã de Atualização de firmware e verifique a versão no cartão do rádio antes de repetir a atualização.

### A atualização não terminou

Quando uma atualização para, o ecrã mostra **A atualização não terminou** com o que fazer a seguir. Quando a única explicação é um erro técnico, indica que a atualização parou antes de terminar, e **Detalhes** mostra esse erro. **Tentar novamente** verifica o nó outra vez; quando uma atualização por Bluetooth o deixou à espera em modo de atualização, o ecrã oferece em vez disso a atualização de recuperação.

![Erro na atualização de firmware](../../assets/screenshots/firmware_error.png)

### O seu rádio não entrou em modo de atualização

Um rádio nRF52 com um bootloader anterior à 2.6.0 muitas vezes volta a arrancar diretamente o seu firmware quando uma atualização por Bluetooth lhe pede para esperar em modo de atualização. O ecrã indica isso quando se verificam todas estas condições: o rádio aceitou o pedido de reinício da atualização por Bluetooth, nenhuma pesquisa encontrou depois o rádio em modo de atualização, o bootloader é anterior à 2.6.0 ou não foi indicado, e a aplicação tem um bootloader mais recente para essa placa. Atualize o bootloader por USB e depois tente a atualização por Bluetooth de novo: no Android, ligue o rádio à aplicação com um cabo e toque em **Atualizar bootloader** em **Atualizações de firmware**; a partir de um computador, siga [Atualizar o bootloader nRF52](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), o guia que abre com **Saber mais**. Se o bootloader já estiver atualizado, esqueça o rádio nas definições de Bluetooth do telemóvel, emparelhe-o de novo e tente outra vez: um emparelhamento antigo também pode impedir que entre em modo de atualização.

### O rádio não arranca depois da atualização

Uma atualização por Bluetooth que pare a meio pode deixar o nó à espera em modo bootloader. Enquanto a aplicação estiver desligada, o separador **Ligar** mostra então um cartão **Concluir atualização** com o nome do nó. Toque em **Retomar atualização de firmware** e mantenha o nó por perto para que a aplicação o possa voltar a gravar, ou feche o cartão se a atualização não puder ser concluída a partir do telemóvel.

Se a aplicação lhe indicou que a atualização por Bluetooth não pôde ser concluída, siga a instrução que deu: ligue o nó por USB ao computador e grave o firmware na sua unidade de atualização. Uma ferramenta de DFU série como o `adafruit-nrfutil` também funciona a partir de um computador. Um bootloader nRF original não consegue concluir de forma fiável uma atualização pelo ar interrompida.

No Meshtastic nRF52 Bootloader 2.6.0 e posteriores, uma atualização por Bluetooth interrompida pode recomeçar, e o sítio onde o nó fica à espera depende da sua alimentação:

- Com bateria, fica à espera da atualização por Bluetooth, por isso **Retomar atualização de firmware** consegue chegar a ele.
- Ligado a um computador, mostra NO FIRMWARE e aparece como a sua unidade de atualização, não por Bluetooth. Copie o ficheiro `.uf2` de firmware da sua placa para a unidade, ou use o [Web Flasher](https://flasher.meshtastic.org). Desligue-o para retomar por Bluetooth. A atualização por USB da aplicação não pode começar aqui.

Caso contrário, se o seu nó não arrancar:
1. Tente ligar por USB a um computador
2. Use o web flasher no modo de recuperação/DFU
3. Grave uma versão de firmware que se saiba estar em bom estado
4. Consulte o Discord do projeto original para os passos de recuperação específicos do dispositivo

### Avisos de compatibilidade

Ao ligar, a aplicação compara o firmware do nó com dois limites e reage de forma diferente a cada um:

| Versão do firmware | O que vê | O que acontece |
|---|---|---|
| Abaixo de **2.3.15** | **É necessária uma atualização de firmware.** | A aplicação desliga-se do nó. Não funciona com um firmware tão antigo. |
| **2.3.15** até, sem incluir, **2.5.14** | **É necessária uma atualização de firmware** | O nó continua ligado, mas a janela bloqueia o resto da aplicação até o firmware ser atualizado. Indica as versões estáveis instalada, mínima e mais recente. **Atualizar firmware** abre o ecrã de Atualização de firmware; **Desligar** desliga o nó. |
| **2.5.14** ou mais recente | Nada | — |

Uma string de versão que a aplicação não consegue interpretar é ignorada em vez de ser tratada como demasiado antiga, por isso uma leitura passageira nunca desliga um nó que está a funcionar.

## Temas relacionados

- [Ligações](connections) — voltar a ligar depois de uma atualização de firmware
- [Guia de gravação de firmware](https://meshtastic.org/docs/getting-started/flashing-firmware) — tutorial completo de gravação de firmware em meshtastic.org
- [Dispositivos suportados](https://meshtastic.org/docs/hardware/devices) — verifique a compatibilidade do firmware por dispositivo
- [FAQ](https://meshtastic.org/docs/faq/) — perguntas frequentes em meshtastic.org
