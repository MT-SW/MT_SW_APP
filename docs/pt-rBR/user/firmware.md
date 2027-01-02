---
title: Atualizações de firmware
parent: Guia do usuário
nav_order: 13
last_updated: 2026-12-18
description: Atualize o firmware do seu nó por Bluetooth, Wi-Fi ou USB — processo OTA, canais de versão, verificações antes da atualização e recuperação.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Atualizações de firmware

Mantenha seu nó da malha atualizado com o firmware mais recente, para ter novos recursos, correções de erros e melhorias de segurança.

## Verificando atualizações

1. Abra as **Configurações** do nó conectado e, em **Avançado**, toque em **Atualização de firmware**. A opção aparece somente para nós compatíveis com OTA.
2. A tela abre com um cartão do seu rádio: a imagem e o nome dele, o firmware que ele usa e como a versão selecionada se compara: **Atualizado**, **A versão X está disponível** ou **A versão X é mais antiga que este firmware**, quando instalá-la faria o rádio voltar a uma versão anterior. **Avançado** no cartão mostra o alvo do PlatformIO e a arquitetura, para suporte.
3. Abaixo do cartão, escolha um canal de versão. As notas da versão selecionada ficam embaixo do botão **Atualizar**. Uma versão mais nova aparece logo no topo e já vem selecionada, também no MT_SW_FIRMWARE, e as placas novas de um lançamento entram na lista sem atualizar o app.

![O cartão do rádio com uma atualização disponível](../../assets/screenshots/firmware_radio_card.png)

O aplicativo também avisa quando o nó conectado está atrás da versão estável mais recente. A aba **Conectar** mostra um cartão **Atualização de firmware disponível** com a versão instalada e a versão estável, e uma notificação informa o mesmo, uma vez por nó e por versão. O botão diz **Atualizar** quando o aplicativo consegue atualizar o nó pela conexão atual, e abre a tela de Atualização de firmware com a versão estável já selecionada. Ele diz **Abrir o Flasher do MT_SW** quando o aplicativo não consegue.

## Métodos de atualização

A tela de Atualização de firmware escolhe o método conforme a forma como o nó está conectado. O botão **Atualizar** traz o ícone do método: Bluetooth, Wi-Fi ou USB.

| Conexão | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Rede | — | Wi-Fi OTA | — |
| USB | Transferência de arquivo USB | — | Transferência de arquivo USB |

Quando a tabela não tem um método, a tela informa que atualizações de firmware não são compatíveis com essa conexão. Conecte de outra forma, ou use o [Web Flasher](https://flasher.meshtastic.org).

### OTA (pelo ar) via Bluetooth

O método de atualização mais comum para usuários de Android:

> ⚠️ **Aviso:** interromper uma atualização de firmware pode deixar o nó sem conseguir iniciar. Mantenha o celular ou o computador por perto e os dois dispositivos ligados até a atualização terminar.

1. Confirme que o nó está conectado por Bluetooth.
2. Vá para a tela de Atualização de firmware.
3. Escolha **Estável**, **Alpha**, **Noturna** ou **Arquivo local**, e depois selecione a versão de firmware desejada.
4. Confira a lista **Antes de atualizar, certifique-se de que:** acima do botão: o rádio está carregado ou ligado na tomada, o celular ou o computador fica perto dele e o aplicativo permanece aberto até terminar. Pelo Wi-Fi, a segunda linha diz "seu celular ou computador e o dispositivo continuam na mesma rede", e pelo USB, "o cabo continua conectado".
5. Toque em **Atualizar**. A atualização começa logo em seguida. Com **Apagar dispositivo durante a atualização** ativado, **Apagar e atualizar?** pergunta antes. Para **Arquivo local**, o botão diz **Selecionar arquivo local** e abre o seletor de arquivos.
6. Aguarde a atualização terminar. A tela mostra a etapa em que está: **Preparando seu rádio**, **Enviando firmware**, depois **Reiniciando seu rádio**. Enquanto o aplicativo se comunica com o rádio, **Detalhes** mostra o que ele está fazendo naquele momento.

![A lista de verificação acima do botão Atualizar](../../assets/screenshots/firmware_checklist.png)

![Enviando firmware, com o progresso da transferência](../../assets/screenshots/firmware_sending.png)

Enquanto a atualização baixa, processa, envia ou verifica, a tela fica ligada. Durante uma atualização, inclusive na revisão do bootloader, o botão voltar do sistema ou o gesto e a seta na barra superior perguntam **Parar atualização?** com **Parar** e **Continuar**. Um nó que está no meio de uma atualização permanece em modo de atualização até você concluir ou recuperá-lo. Você também pode tocar em **Jogar Chirpy Hop** para abrir um jogo curto de corrida: toque para pular e deslize para baixo para agachar. O progresso da atualização continua visível acima do jogo, e voltar retorna à tela de atualização. Quando a atualização termina ou falha, o jogo para e oferece **Voltar à atualização**. Sua melhor pontuação fica guardada neste dispositivo.

![Firmware verificando atualizações](../../assets/screenshots/firmware_checking.png)

Algumas placas vêm com um bootloader que não aceita atualização por Bluetooth. Nesses casos, a tela mostra um cartão de aviso antes de você começar, com uma dica para a placa, quando ela existe. **Não mostrar novamente para este dispositivo** oculta o aviso para esse nó. Quando um bootloader nRF padrão limita a velocidade do envio, a tela informa isso durante o envio e de novo na tela de sucesso, com um link para o Bootloader nRF52 da Meshtastic, que deixa as atualizações por Bluetooth bem mais rápidas.

#### Apagar dispositivo durante a atualização

Onde o aplicativo oferece essa opção, aparece uma chave **Apagar dispositivo durante a atualização** acima do botão de atualização. Ela precisa ser ativada a cada atualização e nunca fica guardada.

| Método | O que apagar faz |
|---|---|
| OTA por BLE / Wi-Fi | Restaura o dispositivo de fábrica depois que a atualização é verificada. Todas as configurações e o pareamento Bluetooth são removidos. |
| USB | Apaga completamente a memória flash do dispositivo e depois instala o firmware escolhido do zero. |

Essa opção não é oferecida para arquivo de firmware local nem durante uma atualização de recuperação; o apagamento por USB segue a sequência de manutenção descrita abaixo (Android e computador). Pelo USB, é oferecida somente para nós nRF52 e RP2040, e quando o aplicativo não consegue apagar um deles com segurança, a chave aparece desativada, com o motivo. Depois disso, o dispositivo precisa ser configurado — e pareado — novamente.

### Hardware desconhecido: escolhendo o tipo

Quando o aplicativo não consegue identificar o hardware (uma placa caseira / PRIVATE_HW, ou uma porta ou dispositivo escolhido sem conexão), a tela de atualização mostra os botões **ESP32**, **nRF52** e **RP2040**. A escolha define qual instalador será usado; depois você escolhe o seu próprio arquivo. Um tipo que não pode ser gravado pela conexão atual fica acinzentado. Todas as versões (com cabo, onde o sistema permite). Sem conexão, os botões só aparecem depois que você escolhe **Não está na lista (DIY ou outro)** no fim da lista de modelos. A pergunta e essa opção aparecem somente com o arquivo local, pois não há nada para baixar para uma placa assim.

### ESP32 por Bluetooth sem conexão com o aplicativo

Um ESP32 funcionando que não está conectado ao aplicativo pode ser escolhido na lista de dispositivos Bluetooth (aba "Outro dispositivo"), informando o modelo, e receber um arquivo. O aplicativo então envia ao dispositivo o comando para o modo OTA diretamente e grava o arquivo por Bluetooth.

Isso só funciona se o dispositivo já tiver uma partição OTA (depende de como ele foi instalado; o aplicativo não consegue alterar isso). Sem ela, o dispositivo recusa e nada é alterado. Também não funciona em dispositivo com o modo gerenciado ativado. Se não houver partição OTA, conecte o dispositivo com um cabo e faça uma instalação completa no aplicativo (arquivo de fábrica / completo, inclusive o seu próprio arquivo completo da nossa distribuição). Uma instalação completa apaga configurações, canais e chaves, então salve antes uma cópia de segurança dos seus dados. Depois dela, a partição OTA estará disponível.

### OTA via Wi-Fi (ESP32 conectado pela rede)

Quando um nó ESP32 está conectado pela rede, e não por Bluetooth, o aplicativo oferece **Wi-Fi OTA**, que envia a mesma atualização por TCP:

1. Conecte-se ao nó pela rede (veja [Conexões](connections)).
2. Abra a tela de Atualização de firmware e escolha uma versão.
3. Toque em **Atualizar**. Mantenha o nó e o seu celular ou computador na mesma rede durante toda a transferência.

O Wi-Fi OTA instala a imagem do aplicativo do ESP32, um arquivo `.bin`, e não o `.uf2` usado na atualização por USB. O aplicativo escolhe o arquivo correto da versão para você.

#### Primeira vez em um ESP32 com firmware do MT_SW: o arquivo completo (`-full.bin`)

A atualização pelo ar (OTA) a partir deste aplicativo só funciona em um ESP32 depois que você gravou, uma vez, um arquivo completo especial (`-full.bin`).

- Grave esse arquivo por uma página web: o web flasher original ou outro. Gravá-lo por este aplicativo não vai funcionar.
- **Aviso:** o arquivo apaga todas as configurações do dispositivo. Primeiro faça uma cópia de segurança das configurações, depois grave o arquivo e depois restaure as configurações.
- Depois disso, todas as próximas atualizações pelo Wi-Fi funcionam a partir deste aplicativo.
- Se você já gravou o firmware original com o web flasher e usou a opção de apagar, isso já está resolvido e você pode atualizar imediatamente.
- Se precisar de um `-full.bin` para o seu dispositivo, peça à equipe do MT_SW e informe qual hardware você tem.

A mesma informação aparece na tela de Atualização de firmware quando você escolhe **Arquivo local** para um ESP32.

### ESP32 por USB (Android e computador)

**Escolha e ferramentas:** "Atualização de software" ou "Instalação completa"; as configurações avançadas ficam atrás da engrenagem.

**Ferramentas do ESP32 (Android e computador).** Cópia de segurança automática das configurações antes de gravar (pode ser desligada), verificação de que o arquivo cabe na partição, cópia de segurança completa da memória em um arquivo, informações do chip e um monitor serial. Não testado em um dispositivo. As cópias de segurança contêm as chaves do dispositivo, não as compartilhe.

**Mais opções USB do ESP32.** Atrás da engrenagem do ESP32: envio compactado (ativado por padrão), velocidade de até 921600, endereços prontos para arquivos extras e apagamento da memória com confirmação. O tamanho da memória flash é lido do chip. Não testado em um dispositivo.

**Instalação limpa a partir de uma versão por USB.** Com a instalação completa ativada, o aplicativo baixa sozinho o .factory.bin do dispositivo. Não testado em um dispositivo.

Conecte o dispositivo com um cabo e conecte-se a ele por USB. Um arquivo de aplicativo simples grava somente o aplicativo. Arquivos de fábrica e completos exigem "Instalação completa". O modo avançado permite um endereço, mais arquivos, apagar a memória flash (somente na instalação completa) e gravação mais rápida. iPhone/iPad não permitem isso.

### Atualização USB dentro do aplicativo

Quando o seu nó nRF52 ou RP2040 está conectado por **USB/serial** (e não por Bluetooth), a tela de Atualização de firmware oferece **Transferência de arquivo USB**. O aplicativo reinicia o dispositivo no modo de atualização e depois mostra **Atualizar por USB** como etapas numeradas: a primeira, colocar o rádio no modo de atualização, já está feita, e **Escolher unidade** pede a unidade do dispositivo, para então o aplicativo gravar o arquivo `.uf2` nela. No computador, essa etapa diz **Salvar firmware** e salva o arquivo por um seletor de arquivos. Essa opção aparece somente em conexão USB/serial. Não está disponível por Bluetooth, e os nós ESP32 não têm caminho de atualização por USB no aplicativo.

![Atualizar por USB como etapas numeradas, como o computador as mostra](../../assets/screenshots/firmware_usb_steps.png)

O aplicativo web faz a mesma atualização pelo Web Serial: ele reinicia o nó no modo DFU e salva o `.uf2` pela janela de salvar do navegador; escolha ali a unidade DFU do nó. Onde o navegador não tem janela de salvar, o arquivo chega como um download, e a atualização só termina quando você o copia para essa unidade. É a única atualização que o aplicativo web oferece; atualizações por Bluetooth e nós ESP32 precisam do aplicativo para Android ou computador, ou do [Web Flasher](https://flasher.meshtastic.org). A lista de versões só é baixada em sites que o servidor de firmware permite, então uma cópia hospedada por você do aplicativo web se atualiza a partir de um arquivo local.

Um bootloader nRF de fornecedor, fornecido como `.zip` (por exemplo, RAK WisBlock RAK4631), não pode ser copiado para a unidade. Use a atualização de bootloader do aplicativo, ou grave o `.zip` com uma ferramenta de DFU serial, como o `adafruit-nrfutil`. Um bootloader fornecido como `update-....uf2` **pode** ser instalado copiando-o para a unidade; é assim que a própria atualização de bootloader do aplicativo funciona. O aplicativo mostra uma dica quando o caminho somente serial se aplica.

### Apagamento de fábrica e atualização do bootloader

Em uma conexão **USB/serial**, dispositivos nRF52 e RP2040 podem ser apagados como parte de uma atualização — é a opção **Apagar dispositivo durante a atualização** descrita antes nesta página. Dispositivos nRF52 também oferecem **Atualizar bootloader** quando há um bootloader atualizado publicado para a placa; dispositivos RP2040 não usam bootloader da Adafruit, então nunca o veem. A atualização instala a versão do [Bootloader nRF52 da Meshtastic](https://github.com/meshtastic/nRF52_Bootloader) indicada no cartão.

Ambos funcionam no Android e no computador (no computador, você escolhe a pasta da unidade do dispositivo). iPhone/iPad não têm essas opções — use o [Web Flasher](https://flasher.meshtastic.org) em um computador.

Escolha uma versão de firmware antes de qualquer uma delas: o aplicativo esconde as duas até que uma versão seja escolhida, porque o firmware é reinstalado depois que o dispositivo é apagado ou que o novo bootloader é gravado.

Tanto o apagamento por USB quanto a atualização do bootloader gravam dois arquivos em sequência, então você é perguntado duas vezes qual é a unidade de atualização do dispositivo: primeiro para a imagem de apagamento ou do bootloader, depois de novo para o firmware. Cada etapa mostra seus passos numerados. Um apagamento começa assim que você toca em **Escolher unidade** e seleciona a unidade; uma atualização de bootloader primeiro mostra as versões instalada e mais recente, e nada é gravado até você tocar em **Instalar bootloader**. **Pular** reinstala o firmware sem ele.

O aplicativo lê `INFO_UF2.TXT` da unidade que você selecionou para confirmar que ela é realmente a unidade de atualização do dispositivo e para identificar a placa antes de gravar qualquer coisa.

Na atualização do bootloader, o aplicativo também lê a versão do bootloader instalada em `INFO_UF2.TXT` e a mostra ao lado da versão mais recente, antes de gravar qualquer coisa. Quando o firmware em execução não informa o bootloader, a versão instalada só aparece depois que o dispositivo reinicia no modo de atualização. Se as duas forem iguais, o bootloader fica como está: toque em **Próximo** para reinstalar o firmware. Caso contrário, escolha **Instalar bootloader** para gravá-lo, ou **Pular** para reinstalar o firmware sem alterá-lo.

![O bootloader instalado e o mais recente antes de qualquer gravação](../../assets/screenshots/firmware_bootloader_review.png)

No nRF52, o aplicativo precisa saber, antes de começar, qual pilha Bluetooth o seu dispositivo usa, porque não consegue ler o bootloader até o dispositivo reiniciar. Se não conseguir confirmar a pilha, ele se recusa a apagar e indica o [Web Flasher](https://flasher.meshtastic.org). No Web Flasher, escolher a pilha Bluetooth errada pode deixar o nó recuperável somente com um programador de hardware.

Quando a unidade estiver legível, a forma como um dispositivo nRF52 é apagado depende do seu bootloader:

- **Bootloaders mais novos se apagam sozinhos.** Um bootloader que informa suporte a apagamento de fábrica em `INFO_UF2.TXT` (OTAFIX 2.4 e posteriores) aceita um único arquivo de apagamento, independente da placa. O bootloader apaga suas configurações, canais, chaves e a lista de nós armazenada, deixa o firmware instalado no lugar e volta como uma unidade de atualização um ou dois segundos depois, para receber o arquivo do firmware. Nesse caminho não há escolha de pilha Bluetooth para errar.
- **Bootloaders mais antigos precisam de um apagamento específico para a pilha Bluetooth.** Nesses casos, o aplicativo grava um pequeno programa de apagamento compatível com a pilha Bluetooth do seu dispositivo e o inicia pela porta serial. Se a unidade informar uma pilha diferente da esperada, o aplicativo se recusa em vez de adivinhar.

O aplicativo escolhe o caminho a partir do que a unidade informa; você não escolhe.

Como pelo Bluetooth, **Atualizar bootloader** pergunta qual bootloader instalar (veja abaixo) e o que colocar de volta: **seu próprio arquivo .uf2** ou a versão oficial, que só é gravada quando você a escolhe, depois de um aviso.

### Versão do bootloader e atualização por Bluetooth

Um nó nRF52 com firmware que informa a versão do bootloader a mostra enquanto está em funcionamento. O cartão do dispositivo na tela de firmware então mostra uma linha **Bootloader** com a versão mais recente ao lado, em qualquer conexão. Todos os bootloaders anteriores à 2.6.0 informam o mesmo valor, então aparecem como **Bootloader: anterior a 2.6.0**. Um nó que não informa versão não mostra a linha.

A tela oferece **Atualizar bootloader** por Bluetooth quando todas estas condições são verdadeiras:

- o nó está conectado por Bluetooth

Depois de tocar no botão, você escolhe **qual bootloader** instalar:

- **Versão mais recente** (padrão). Se o dispositivo já a tiver, nada é gravado.
- **Outra versão**, inclusive as mais antigas, da lista de versões lida da internet; o download é verificado pelo seu checksum.
- **Arquivo de bootloader próprio**: `.zip` por Bluetooth, `.uf2` por USB.

O último pacote de bootloader baixado fica guardado no aplicativo: o mesmo pode ser instalado de novo sem internet, e a lista de versões do último download continua disponível. O firmware original ainda é baixado da internet.

Na tela de atualização, **Bootloaders salvos** guarda pacotes para até 5 modelos (uma versão por modelo) para lugares sem internet. Um pacote salvo é usado automaticamente. Quando sai uma versão nova, **Atualizar** baixa a nova para os modelos salvos, **Substituir** troca um modelo por outro e **Excluir** libera espaço. Traga seu próprio arquivo de firmware.

Ao salvar, você escolhe o **modelo e a versão**. Quando sai uma versão nova, a tela de atualização pergunta se você quer baixá-la para todos os modelos salvos, para um só, ou agora não. **Bootloader manual** (uma placa nRF52 caseira ou sem modelo conhecido) permite escolher um modelo e uma versão, baixar uma vez ou salvar, e instalar com o seu próprio arquivo de firmware. O nome do modelo não é verificado nesse caso: uma escolha errada pode inutilizar o dispositivo.

**nRF por cabo** (Android e computador): com um dispositivo nRF52, conectado ou escolhido na lista, a tela de atualização oferece **Atualizar bootloader** e **Apagar** (só apagar, ou apagar e instalar o firmware). O aplicativo reinicia o dispositivo no modo de atualização sozinho (conectado, ou escolhido na lista de portas); se nenhuma unidade aparecer, pressione RESET duas vezes. Depois escolha a unidade. Por Bluetooth, um bootloader também pode ser instalado em um dispositivo escolhido sem conexão (**Atualizar bootloader**).

**Apagamento nRF52 por Bluetooth (todas as versões).** O botão **Apagar** também funciona por Bluetooth, inclusive em iPhone/iPad e sem internet: o aplicativo envia o seu próprio pequeno programa, que apaga configurações, canais, chaves, a lista de nós e os pareamentos em um nRF52840, e depois instala o firmware ou deixa o dispositivo no modo de atualização. O bootloader não é alterado; a memória externa não é apagada. Antes de qualquer apagamento (também por cabo), o aplicativo pergunta uma segunda vez e você precisa marcar uma caixa. Não testado em um dispositivo.

Atualização: um dispositivo que reinicia durante a gravação na unidade não é mais informado como falha; aparece uma dica para desconectar o USB durante a atualização do bootloader. Qualidade do ar: índices de VOC e NOx.

Até 5 versões oficiais de firmware podem ser salvas para uso em campo, em **Configurações** da tela de atualização; por cabo, o aplicativo oferece instalar o firmware depois do bootloader.

Os arquivos de apagamento são salvos junto com os bootloaders, na engrenagem.

A tela tem um único botão **Atualizar bootloader**; escolher modelo e versão manualmente abre a partir da sua janela (na hora, por Bluetooth). **Apagar** fica acinzentado quando não pode ser usado.

Por Bluetooth, o botão **Atualizar bootloader** reinicia o dispositivo no modo de atualização sozinho (todas as versões).

Os bootloaders salvos abrem pela **engrenagem** na barra superior da tela de atualização, com qualquer dispositivo (inclusive ESP32) ou sem nenhum.

**Aviso:** um bootloader errado, danificado ou mais antigo pode inutilizar o dispositivo de forma permanente. Outra versão ou um arquivo próprio exige "Eu entendo o risco". O aplicativo não consegue verificar se o seu arquivo próprio serve na placa.

O aplicativo também pergunta o que instalar depois do bootloader: **seu próprio arquivo OTA .zip** ou a versão original. A original só é instalada quando você a escolhe, depois de um aviso de que outro firmware (por exemplo, MT_SW_FIRMWARE) perderia algumas funções. Quando o dispositivo roda um firmware mais novo que os oficiais, só o seu próprio arquivo é oferecido.

Desconecte o cabo USB antes de começar. Com um cabo ligado, o novo bootloader aparece como uma unidade de atualização, e não por Bluetooth, e o aplicativo não consegue enviar o firmware.

O aplicativo envia o novo bootloader por Bluetooth e depois instala o seu arquivo ou a versão original, porque gravar o bootloader apaga o que estava antes. A atualização completa leva cerca de 10 minutos. Depois disso, a linha **Bootloader** mostra a versão mais recente.

Antes de gravar, o aplicativo verifica o download e lê o nome da placa no bootloader. Se o pacote falhar na verificação, nada é gravado. Por Bluetooth, a atualização só funciona em um bootloader que usa DFU Legacy. Em qualquer outro, a atualização para sem gravar nada, e o aplicativo tenta devolver o nó ao seu firmware. Se ele permanecer no modo de atualização, veja [Atualização travada](#atualização-travada). Se o bootloader indicar uma placa diferente ou nenhuma, nada é gravado e o nó reinicia com o seu firmware.

Um nó que não volta a responder por Bluetooth depois de gravado o bootloader pode ser concluído de qualquer forma: instale o firmware pela unidade de atualização, por USB, ou desconecte-o, reinicie-o e use **Retomar atualização de firmware** na aba **Conectar**.

### O que o bootloader nRF52 faz

A versão 2.6.0 e posteriores do Bootloader nRF52 da Meshtastic faz o seguinte enquanto a unidade de atualização está ativa.

- **Cópia de segurança.** `CURRENT.UF2` na unidade é uma cópia do firmware instalado. Copie-o para fora para fazer uma cópia de segurança, ou de volta para a unidade para reinstalar.
- **Tela.** Em um nó com tela, o título mostra BOOTLOADER, ERASE, WRONG FILE ou NO FIRMWARE, e uma barra de progresso mostra a cópia.
- **Relatório de falha.** Depois de uma falha, o bootloader a registra uma vez, e o aplicativo mostra **O bootloader relatou uma falha:** com os valores `id`, `pc` e `info` na primeira vez em que lê a unidade durante uma atualização por USB.
- **Arquivo errado.** Um arquivo de firmware que a placa não pode aceitar é recusado como WRONG FILE.
- **Cópia interrompida.** Se o cabo for puxado no meio da cópia, o nó fica sem firmware. Conecte-o de novo e copie o firmware mais uma vez.
- **Ocioso.** Depois de 6 minutos sem atividade de atualização, um nó com firmware o inicia. Um nó sem firmware continua esperando.
- **Placas com um único botão.** A T1000-E e a MeshTracker X1 não têm botão de reinício. Segure o botão por cerca de 3 segundos enquanto o nó liga para entrar no modo de atualização. Ejete a unidade pelo computador para sair sem copiar nenhum arquivo. A atualização por USB do aplicativo não precisa de botão.

### Outras opções de gravação

Para recuperação, ou quando nem OTA nem a atualização USB do aplicativo estão disponíveis:
- Use o [Web Flasher do Meshtastic](https://flasher.meshtastic.org)
- Ou a [ferramenta de linha de comando do Meshtastic](https://meshtastic.org/docs/getting-started/flashing-firmware) no computador

## Canais de versão

| Canal | Descrição |
|---------|-------------|
| Estável | Recomendado para a maioria dos usuários; versões testadas |
| Alpha | Versões de prévia; podem conter erros |
| Arquivo local | Grava um arquivo de firmware que você mesmo seleciona, em vez de uma versão baixada. O botão diz **Selecionar arquivo local**, e o aplicativo pede que você confirme o nome do arquivo antes de gravar |

## Lista de verificação antes da atualização

Antes de atualizar:
- [ ] Bateria acima de 50%, recomendado. O próprio aplicativo só recusa iniciar uma atualização quando o nó informa 10% ou menos
- [ ] Uma conexão estável pelo método que você vai usar: Bluetooth, Wi-Fi ou USB
- [ ] Anote suas configurações atuais (elas podem ser redefinidas em mudanças de versão principal)
- [ ] Leia as notas da versão para ver mudanças incompatíveis
- [ ] Atualize o próprio aplicativo MT_SW, antes ou junto com as atualizações de firmware, para garantir compatibilidade

## Depois da atualização

Depois que o firmware é gravado, o aplicativo verifica a atualização e espera o dispositivo voltar a ficar online:

![Reiniciando seu rádio enquanto o aplicativo espera a reconexão](../../assets/screenshots/firmware_verifying.png)

Quando a atualização tem sucesso:
- O nó reinicia automaticamente
- A conexão Bluetooth é restabelecida
- Confira se suas configurações estão intactas
- Confirme a nova versão no cartão do rádio, no topo da tela de Atualização de firmware — ela também aparece na página de detalhes do nó e na tela de Conexões

![Sucesso na atualização do firmware](../../assets/screenshots/firmware_success.png)

## Solução de problemas

### Atualização travada

Se a atualização parecer congelada:
- Dê um minuto. Depois de gravar a imagem, o aplicativo espera até **60 segundos** para o nó voltar e informar sua nova versão, então uma pausa na etapa de verificação é esperada.
- Se continuar travada depois disso, desligue e ligue o nó.
- Tente a atualização novamente.

A mensagem **Tempo de verificação esgotado. O dispositivo não se reconectou a tempo.** significa que a imagem foi gravada, mas o nó não voltou dentro desse intervalo. **Tentar novamente** espera o nó de novo sem gravar nada, e **Concluído** fecha a tela. Se o nó ainda não voltar, desligue e ligue-o, depois reabra a tela de Atualização de firmware e confira a versão no cartão do rádio antes de repetir a atualização.

### A atualização não terminou

Quando uma atualização para, a tela mostra **A atualização não terminou** com o que fazer a seguir. Quando a única explicação é um erro técnico, ela diz que a atualização parou antes de terminar, e **Detalhes** mostra esse erro. **Tentar novamente** verifica o nó de novo; quando uma atualização por Bluetooth o deixou esperando no modo de atualização, a tela oferece a atualização de recuperação.

![Erro na atualização do firmware](../../assets/screenshots/firmware_error.png)

### Seu rádio não entrou no modo de atualização

Um rádio nRF52 com bootloader anterior à 2.6.0 muitas vezes reinicia direto no seu firmware quando uma atualização por Bluetooth pede que ele espere no modo de atualização. A tela informa isso quando todas estas condições são verdadeiras: o rádio recebeu o pedido de reinício da atualização por Bluetooth, nenhuma busca encontrou o rádio no modo de atualização, o bootloader dele é anterior à 2.6.0 ou não informado, e o aplicativo tem um bootloader mais novo para aquela placa. Atualize o bootloader por USB e depois tente a atualização por Bluetooth de novo: no Android, conecte o rádio ao aplicativo com um cabo e toque em **Atualizar bootloader** em **Atualizações de firmware**; em um computador, siga [Atualizar o bootloader do nRF52](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), o guia que abre com **Saiba mais**. Se o bootloader já estiver atualizado, esqueça o rádio nas configurações de Bluetooth do celular, pareie de novo e tente outra vez: um pareamento antigo também pode impedir que ele entre no modo de atualização.

### O rádio não inicia depois da atualização

Uma atualização por Bluetooth que para no meio pode deixar o nó esperando no modo bootloader. Enquanto o aplicativo está desconectado, a aba **Conectar** então mostra um cartão **Concluir atualização** com o nome do nó. Toque em **Retomar atualização de firmware** e mantenha o nó por perto para que o aplicativo possa gravá-lo de novo, ou dispense o cartão se a atualização não puder ser concluída pelo celular.

Se o aplicativo informou que a atualização por Bluetooth não pôde ser concluída, siga a instrução que ele deu: conecte o nó por USB e salve o firmware na unidade de atualização dele. Uma ferramenta de DFU serial, como o `adafruit-nrfutil`, também funciona a partir de um computador. Um bootloader nRF padrão não consegue concluir de forma confiável uma atualização pelo ar interrompida.

No Bootloader nRF52 da Meshtastic 2.6.0 e posteriores, uma atualização por Bluetooth interrompida pode recomeçar, e o lugar em que o nó espera depende da alimentação:

- Na bateria, ele espera a atualização por Bluetooth, então **Retomar atualização de firmware** consegue alcançá-lo.
- Ligado a um computador, ele mostra NO FIRMWARE e aparece como sua unidade de atualização, e não por Bluetooth. Copie o arquivo `.uf2` do firmware da sua placa para a unidade, ou use o [Web Flasher](https://flasher.meshtastic.org). Desconecte-o para retomar por Bluetooth. A atualização por USB do aplicativo não pode começar nesse caso.

Caso contrário, se o seu nó não iniciar:
1. Tente conectar por USB a um computador
2. Use o web flasher no modo de recuperação/DFU
3. Grave uma versão de firmware que você sabe que funciona
4. Consulte o Discord do projeto original para os passos de recuperação específicos do dispositivo

### Avisos de compatibilidade

Ao conectar, o aplicativo compara o firmware do nó com dois limites e reage de forma diferente a cada um:

| Versão do firmware | O que você vê | O que acontece |
|---|---|---|
| Abaixo de **2.3.15** | **Atualização de firmware necessária.** | O aplicativo desconecta do nó. Ele não opera com um firmware tão antigo. |
| De **2.3.15** até, mas sem incluir, **2.5.14** | **Atualização de firmware necessária** | O nó continua conectado, mas o diálogo bloqueia o resto do aplicativo até o firmware ser atualizado. Ele informa as versões instalada, mínima e estável mais recente. **Atualizar firmware** abre a tela de Atualização de firmware; **Desconectar** desconecta o nó. |
| **2.5.14** ou mais recente | Nada | — |

Uma string de versão que o aplicativo não consegue interpretar é ignorada, e não tratada como antiga demais, então uma leitura passageira nunca desconecta um nó que funciona.

## Tópicos relacionados

- [Conexões](connections) — reconexão depois de uma atualização de firmware
- [Guia de gravação de firmware](https://meshtastic.org/docs/getting-started/flashing-firmware) — passo a passo completo da gravação de firmware em meshtastic.org
- [Dispositivos compatíveis](https://meshtastic.org/docs/hardware/devices) — confira a compatibilidade de firmware por dispositivo
- [FAQ](https://meshtastic.org/docs/faq/) — perguntas frequentes em meshtastic.org
