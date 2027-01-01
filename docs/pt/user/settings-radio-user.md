---
title: Definições — Rádio e utilizador
parent: User Guide
nav_order: 7
last_updated: 2026-12-18
description: Configure o hardware do nó, as predefinições LoRa, o perfil de utilizador, a partilha de posição, a gestão de energia e a segurança.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Definições — Rádio e utilizador

Configure a identidade de utilizador do nó, a região e os parâmetros LoRa, o comportamento de posição e energia, a ligação à rede e Bluetooth, e as definições de segurança.

## Como funcionam estes ecrãs

Tudo isto está no ecrã **Definições**. **Utilizador**, **LoRa**, **Canais** e **Segurança** estão listados aqui diretamente, em **Configuração**.
**Dispositivo**, **Posição**, **Energia**, **Rede**, **Ecrã** e **Bluetooth** estão um nível abaixo, em **Definições → Configuração do dispositivo**.
A **Rede** só aparece em nós com Wi-Fi ou Ethernet,
e o **Bluetooth** só em nós com Bluetooth.

O campo **Pesquisar definições** no topo do ecrã **Definições** encontra uma definição pelo seu nome, pela sua descrição
ou por um termo relacionado, como *ttl* para **Limite de saltos**. Ao escolher um resultado, abre-se o ecrã que contém a definição,
desloca-se até ela e realça-a durante um momento. Enquanto administra um nó remoto,
os resultados deixam de fora as definições da aplicação deste telemóvel.

Sem nenhum nó ligado, os ecrãs abrem na mesma e mostram as definições lidas por último do seu nó,
com a linha *Ligue-se a um rádio para alterar estas definições.* Os controlos ficam desativados até
um nó ligar.

As definições usam controlos de preferência habituais — listas pendentes, interruptores e deslizadores:

| Controlo | Captura de ecrã |
|---------|------------|
| Lista pendente | ![Uma definição de lista pendente, expandida a mostrar a lista de opções](../../assets/screenshots/settings_dropdown.png) |
| Interruptor | ![Uma definição de interruptor na posição ligada](../../assets/screenshots/settings_switch.png) |
| Deslizador | ![Uma definição de deslizador com o valor numérico atual](../../assets/screenshots/settings_slider.png) |

## Definições de utilizador

### Perfil de utilizador

Em **Definições → Utilizador**. O ecrã mostra também o **ID do nó** e o **Modelo de hardware**, apenas para leitura.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Radioamador licenciado (Ham) | Ative se tiver uma licença de radioamador. Ativar esta opção passa por uma caixa de confirmação, porque o modo licenciado remove as chaves de encriptação dos canais e envia todo o tráfego em texto simples. Nos firmwares que assinam pacotes, o resumo acrescenta que um NodeInfo assinado liga o seu indicativo à chave do seu nó sem provar que tem a licença, e que a assinatura deteta alterações mas não torna o tráfego privado nem impede a repetição. No seu próprio nó, a opção muda o rótulo **Nome longo** para **Indicativo** (até 7 caracteres) e acrescenta um **Nome longo** separado e opcional, que é anexado ao indicativo. Na administração remota, o campo continua a chamar-se **Nome longo** | Desligado |
| Nome longo | O nome que o seu nó transmite. Até 24 bytes no firmware 2.8 ou mais recente, e 39 em firmware anterior. Para mudar o nome de outro nó apenas neste dispositivo, consulte [Nomes de exibição](nodes#nomes-de-apresentação) | Definido pelo firmware |
| Nome curto | Até quatro caracteres | Definido pelo firmware |
| Mensagem de estado | Um texto curto e público de estado que os outros nós mostram junto ao seu, até 80 bytes; limpa-se com o **✕** no campo. O nó transmite-a à mesh quando a altera e volta a transmiti-la a cada 12 horas. Requer firmware 2.7.20 ou mais recente; sem ele, não aparece | Vazio |
| Não enviável | Marca o nó como não monitorizado ou de infraestrutura, um nó a que ninguém deve tentar enviar mensagens. Esta aplicação mostra-o com um ícone na lista de nós. É necessário firmware 2.6.9 ou mais recente para o alterar | Desligado |

### Aplicar alterações

O rodapé aparece assim que altera algo. **Descartar** deita fora a alteração, e o outro botão escreve-a no nó: diz **Guardar e reiniciar** nos ecrãs que o firmware aplica com um reinício — Posição, Rede, Bluetooth, Segurança e a maioria dos ecrãs de módulos — e **Guardar** em todos os outros.

A mensagem de estado é guardada com o mesmo **Guardar**, mas nunca reinicia o nó —
e, tal como o resto deste ecrã, pode ser editada num nó remoto que administre.
Para o seu próprio nó existe um atalho enquanto estiver ligado: toque e mantenha o seu nó na [lista de nós](nodes.md)
e escolha **Atualizar estado**.
Nos firmwares mais antigos e com o nó desligado não há atalho — o próprio campo continua a ser o caminho.

## Configuração do dispositivo

Em **Definições → Configuração do dispositivo → Dispositivo**. Estas definições determinam a função do nó na mesh e o comportamento local do hardware.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| GPIO do botão / GPIO do buzzer | Avançado: a que pinos estão ligados o botão do utilizador e o buzzer PWM | 0 (predefinição da placa) |
| Função do dispositivo | Comportamento do nó: **Cliente**, **Cliente silencioso**, **Cliente oculto**, **Cliente base**, **Repetidor**, **Repetidor tardio**, **Localizador**, **Sensor**, **TAK**, **TAK Tracker** ou **Achados e perdidos**. A descrição da função escolhida aparece por baixo do campo. Ao escolher **Repetidor** ou **Repetidor tardio**, abre-se uma caixa em que confirma ter lido as orientações sobre funções antes de **Aceitar** ficar ativo | Cliente |
| Desativar LED de pulsação | Controla o LED de estado intermitente. Apesar do nome, o interruptor está ligado quando o LED pisca | Ligado (LED a piscar) |
| Duplo toque como botão | Trata um duplo toque num acelerómetro compatível como um toque no botão | Desligado |
| Intervalo de anúncio do nó | Com que frequência o nó se volta a anunciar. Uma lista pendente de intervalos fixos: **Não definido** e depois de 3 a 72 horas | 3 horas |
| Modo de retransmissão | Que pacotes o nó retransmite: **Todos**, **Todos sem descodificar**, **Apenas local**, **Apenas conhecidos**, **Nenhum** ou **Apenas portnums principais**. A descrição do modo escolhido aparece por baixo do campo. **Nenhum** não é permitido com as funções de Repetidor | Todos |
| Fuso horário | Texto de fuso horário POSIX para as datas no ecrã do nó e no seu registo. **Usar o fuso horário deste dispositivo** preenche-o a partir do telemóvel ou computador que executa a aplicação, e o **✕** limpa-o | Vazio |
| Toque triplo para ping ad hoc | Envia uma posição no canal principal quando o botão do utilizador é premido três vezes | Ligado |

## Configuração LoRa

Em **Definições → LoRa**. Estas definições decidem onde e como o nó transmite. A região, a predefinição e as definições manuais do modem estão no cartão **Opções**. As restantes estão em **Avançadas**.

> ⚠️ **Importante:** Operar sem a região correta pode violar os regulamentos locais de rádio. Consulte o [guia de configuração de região](https://meshtastic.org/docs/getting-started/initial-config) em meshtastic.org para mais detalhes.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Largura de banda (kHz) | Apenas modo manual: a largura de banda do canal em kHz, escrita diretamente. Na região de 2,4 GHz, a aplicação oferece uma lista das larguras de banda que o seu nó suporta, encabeçada por **Predefinida (812,5 kHz)**. Um valor guardado que não conste dessa lista aparece como *Não suportado* e impede a gravação até escolher um valor suportado | Da predefinição |
| Taxa de codificação | Apenas modo manual: de 5 a 8, o denominador de 4/n. Mais redundância custa tempo no ar | Da predefinição |
| Sobreposição da taxa de codificação | Apenas modo predefinido, firmware 2.7.18 ou mais recente: aumenta a taxa de codificação da predefinição para mais correção de erros, mantendo a largura de banda e o fator de espalhamento. São oferecidas apenas taxas acima da própria predefinição, e uma predefinição já em 4/8 não tem nenhuma. Os nós na mesma predefinição continuam a ouvir-se, mas cada pacote demora mais no ar e usa mais do ciclo de trabalho. Mudar para uma predefinição que já cumpra a sobreposição repõe a predefinição | Predefinição da predefinição |
| Sobreposição de frequência | Substitui diretamente a frequência de funcionamento calculada, em MHz. Não a desloca. Enquanto estiver a 0, o campo mostra a frequência calculada com **Automático** ao lado | 0 (usar a calculada) |
| Slot de frequência | Qual o slot dentro da banda da região a usar. Com 0, a região escolhe o slot, normalmente a partir do nome do canal principal, e o campo mostra esse slot com **Automático** ao lado | 0 (automático) |
| Limite de saltos | Quantas vezes uma mensagem pode ser repetida antes de deixar de ser reencaminhada, de 0 a 7 | 3 |
| Ignorar MQTT | Descarta os pacotes que chegaram por MQTT em vez de pelo ar. O firmware liga isto automaticamente sempre que define uma região com limite de ciclo de trabalho — as bandas UE, a Tailândia e a Ucrânia 433 | Desligado, até definir uma região com limite de ciclo de trabalho |
| OK para MQTT | Permite que os seus pacotes sejam reencaminhados para MQTT pelos gateways | Desligado |
| Sobrepor ciclo de trabalho | Ignora o limite de ciclo de trabalho da região. Ilegal na maioria das regiões; ative-o apenas onde a sua licença o permita | Desligado |
| Ventoinha do PA desativada | Desliga a ventoinha do amplificador de potência. Só aparece em hardware que a tenha | Desligado |
| Predefinições | Compromisso entre velocidade e alcance, listado pelo nome completo, como **Longo alcance - rápido**. Consulte [Predefinições do modem](#predefinições-do-modem) | Long Fast. Quando um nó com firmware 2.8 ou mais recente é definido pela primeira vez para a região dos Estados Unidos, a aplicação escolhe Long Turbo |
| Região | Região regulamentar para as bandas de frequência. Tem de a definir antes de transmitir. No firmware 2.8 ou mais recente, a primeira região definida também cria a chave de identidade do nó e lhe atribui um novo número de nó | Não definida (deve configurar) |
| Ganho de receção reforçado | Ganho extra de receção nos rádios SX126x; consome um pouco mais de corrente | Ligado |
| Fator de espalhamento | Apenas modo manual: de 5 a 12. Valores mais altos chegam mais longe, mas mais devagar. Nos rádios SX127x (RF95), o firmware não aceita 5 nem 6 e usa 11 em vez disso | Da predefinição |
| Transmissão ativada | Desligar esta opção torna o nó apenas de receção | Ligado |
| Potência de transmissão | Em dBm. 0 usa a potência mais alta legal para a região, o que serve a maioria dos nós | 0 (máximo da região) |
| Modo transparente | Transforma o nó num modem LoRa bruto para outro programa, como o meshtasticd. A aplicação pede confirmação antes de o ativar, porque mensagens, posições, atualizações de nós e administração remota deixam de funcionar a partir da aplicação enquanto estiver ativo. Só pode alterá-lo no nó a que está ligado; um nó remoto que o tenha ativo mostra-o apenas para leitura, porque a administração remota não chega a um nó em modo transparente. O firmware que não o suporta ignora a definição, e a gravação indica-o. Consulte [Modo transparente](connections#modo-transparente) | Desligado |
| Usar predefinição | Desligue para definir o **Fator de espalhamento**, a **Taxa de codificação** e a **Largura de banda** manualmente, em vez de os obter da predefinição do modem | Ligado |

A lista de predefinições é também filtrada pelo que a sua região permite legalmente, por isso uma predefinição permitida numa região não aparece noutra.
Mudar de região pode, portanto, deixar a predefinição atual ilegal — a aplicação corrige-a para si,
mudando para a predefinição da própria região em vez de deixar uma definição inutilizável.
A lista de regiões é filtrada pelo que o seu firmware suporta, por isso as regiões acrescentadas na 2.8
só aparecem na 2.8 ou mais recente, juntamente com a região que o nó já tiver definida.

Algumas regiões são alocações de radioamador cujas predefinições só podem ser usadas por operadores licenciados. No firmware 2.8 ou mais recente, a aplicação conhece essas regiões e deixa toda a lista **Predefinições** cinzenta até **Radioamador licenciado (Ham)** estar ativo para o nó que está a configurar; o texto por baixo do campo indica-o enquanto estiver cinzento.

### Predefinições do modem

As predefinições Lite, Narrow, Medium Turbo e Tiny exigem firmware 2.8 ou mais recente — a aplicação oculta-as nos nós mais antigos.

Esta tabela usa os nomes curtos. A lista **Predefinições** escreve cada um por extenso, como **Longo alcance - rápido**, **Curto alcance - turbo** e **Lite - lento**.

Os valores de **Limite SNR** são negativos de propósito. O LoRa consegue descodificar sinais *abaixo* do nível de ruído, por isso um limite mais negativo significa que a predefinição tolera um sinal mais fraco e ruidoso (mais alcance). Consulte [Como funciona o medidor de sinal](signal-meter) para a explicação completa.

| Predefinição | Alcance | Velocidade | Limite SNR | Ideal para |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Zonas urbanas densas com visão direta; aplicações com muitos dados |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Bairros urbanos; edifícios a poucos quarteirões |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Curto alcance suburbano; densidade moderada de edifícios |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Zonas suburbanas; densidade moderada de edifícios |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Suburbano/rural; alcance moderado com velocidade mais lenta |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | Alcance semelhante ao Long Fast, mas com largura de banda de 500 kHz; débito mais alto |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Uso geral (predefinida)** — alcance e velocidade equilibrados |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Rural com algum relevo; uso ocasional |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | Banda SRD de 866 MHz da UE (largura de banda de 125 kHz); comparável ao Medium Fast |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | Banda SRD de 866 MHz da UE (largura de banda de 125 kHz); comparável ao Long Fast |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | Banda de 868 MHz da UE (largura de banda de 62,5 kHz); evita interferências com outros dispositivos |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | Banda de 868 MHz da UE (largura de banda de 62,5 kHz); comparável ao Long Fast |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Como o Medium Fast, mas com largura de banda de 500 kHz; não é legal em todas as regiões. Requer firmware 2.8 ou mais recente |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | Bandas de amador que limitam a largura de banda ocupada; estas predefinições usam 15,6 kHz. Requer firmware 2.8 ou mais recente, um rádio SX126x ou SX127x e um TCXO de ±5 ppm ou melhor |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | As mesmas restrições de banda do Tiny Fast, com mais alcance. Os mesmos requisitos de firmware, nó e TCXO |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Obsoleta. Continua selecionável, mas pode ser removida numa futura versão do firmware |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Obsoleta. O firmware 2.6.5 e mais recente já não a suporta |

#### Escolher uma predefinição do modem

A predefinição do modem controla o compromisso fundamental entre **alcance** e **débito**:

- **As predefinições mais lentas** usam mais espalhamento, o que torna os sinais descodificáveis a níveis mais fracos (limite SNR mais baixo). Isto significa mais alcance, mas menos bytes por segundo.
- **As predefinições mais rápidas** transportam mais dados por transmissão, mas precisam de um sinal mais forte para serem descodificadas.

**Orientações práticas:**

- **Mesh urbana (muitos nós, distâncias curtas):** Use **Long Fast** (predefinida) ou **Short Fast**. Mais velocidade significa menos congestionamento no ar quando muitos nós partilham o canal.
- **Mesh rural/esparsa (poucos nós, distâncias longas):** Use **Long Moderate**. O alcance importa mais do que a velocidade quando os nós estão longe uns dos outros.
- **Conformidade regulamentar UE 866/868 MHz:** Use **Lite Fast**, **Lite Slow**, **Narrow Fast** ou **Narrow Slow** — estão otimizadas para as bandas SRD/868 MHz da UE, com larguras de banda mais estreitas.
- **Ligações fixas de infraestrutura:** Use **Short Turbo** ou **Long Turbo** para ligações ponto a ponto dedicadas, com boas antenas e visão direta.
- **Ambientes mistos:** Fique com **Long Fast** — é a predefinição da comunidade e garante compatibilidade com os outros nós da sua zona.

Todos os nós no mesmo canal têm de usar a mesma predefinição do modem. Nós com predefinições diferentes não conseguem comunicar, mesmo que partilhem a mesma frequência e chave de encriptação.

As estimativas de alcance na tabela [Predefinições do modem](#predefinições-do-modem) assumem terreno plano e antenas modestas. A vantagem de altitude (colina, telhado) aumenta muito o alcance efetivo. Um Repetidor bem colocado com Long Fast consegue muitas vezes superar um nó ao nível do solo com Long Slow.

## Configuração do ecrã

Em **Definições → Configuração do dispositivo → Ecrã**. Estas definições controlam o **ecrã do próprio nó**, e não o da aplicação.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Relógio de 12 horas | Mostra o relógio do nó em formato de 12 horas, em vez de 24 horas | Desligado |
| Apontar sempre para norte | Mostrado apenas para um nó com firmware anterior à 2.7.1, ou enquanto a definição continuar ativa. O firmware 2.7.1 e mais recente ignora-a: o estilo da bússola escolhe-se no próprio nó, no seu menu **Bússola** | Desligado |
| Cabeçalho em negrito | Desenha o texto do cabeçalho do ecrã a negrito | Desligado |
| Intervalo do carrossel | Com que frequência o nó passa sozinho para o ecrã seguinte: **Não definido** (nunca) ou de 15 segundos a 15 minutos | Não definido |
| Orientação da bússola | Desvio de rotação da rosa dos ventos: **0°**, **90°**, **180°** ou **270°**, cada um com uma variante **Invertida** | 0° |
| Modo de visualização | Disposição do ecrã: **Disposição padrão 128x64**, **Otimizada para ecrãs de 2 cores**, **Barra superior invertida para ecrãs de 2 cores** ou **Ecrãs TFT a cores completas** | Padrão, ou a cores em nós com ecrã a cores |
| Unidades de exibição | **Métricas** ou **Imperiais** no ecrã do nó | Métricas |
| Inverter ecrã | Inverte o ecrã para uma montagem invertida | Desligado |
| Nomes longos de nós | Mostra os nomes completos dos nós no ecrã do nó, em vez de nomes curtos. Mostrado para firmware 2.7.13 e mais recente | Desligado |
| Balões de mensagens | Desenha as mensagens no ecrã do nó como balões. Mostrado para firmware 2.7.19 e mais recente | Ligado para um ecrã a cores de 200 pixels ou mais, caso contrário Desligado |
| Tipo de OLED | Substitui a deteção automática do OLED: **Detetar automaticamente**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** ou **SH1107 rodado** | Detetar automaticamente |
| Ecrã ligado durante | Durante quanto tempo o ecrã fica aceso após um toque num botão ou uma mensagem recebida: de 15 segundos a 1 hora, ou **Sempre ligado** | 10 minutos |
| Acordar o ecrã ao toque ou movimento | Acende o ecrã quando o nó é tocado ou movido. Precisa de um acelerómetro | Desligado |

## Configuração de posição

Em **Definições → Configuração do dispositivo → Posição**. Estas definições decidem de onde vem a posição do nó e com que frequência é partilhada.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Intervalo de transmissão | O período máximo sem o nó transmitir a sua posição: **Não definido**, ou de 1 minuto a 72 horas | 1 hora |
| Posição fixa | Transmite a **Latitude**, **Longitude** e **Altitude** introduzidas manualmente, em vez de uma correção GPS em tempo real. **Definir a partir da localização deste dispositivo** preenche-as a partir do telemóvel ou navegador que executa a aplicação. No Android, quando a aplicação não tem acesso à localização precisa, primeiro pede-o e escolhe precisa ou aproximada. O botão que define a posição fixa a partir da sua localização funciona agora também no computador. | Desligado |
| GPIO de ativação GPS / GPIO de receção GPS / GPIO de transmissão GPS | Avançado: os pinos a que está ligado um módulo GPS acessório. Ocultos em placas cujo fabricante já ligou o GPS, a menos que um pino já tenha um valor | 0 |
| Modo GPS | **Ativado**, **Desativado** ou **Não presente**. Oculto enquanto a **Posição fixa** estiver ligada | Depende do hardware |
| Distância mínima | Em metros. Com a **Posição inteligente** ligada, a distância que tem de percorrer antes de se considerar uma transmissão | 100 m |
| Intervalo mínimo | Com a **Posição inteligente** ligada, o intervalo mais curto entre transmissões depois de cumprida a distância | 5 minutos |
| Sinalizadores de posição | Um grupo de caixas de seleção que escolhe que campos seguem com a posição, como altitude, a sua referência e precisão, satélites visíveis e carimbo de data/hora | **Altitude**, **Altitude é o nível médio do mar**, **Velocidade do veículo**, **Rumo do veículo**, **DOP**, **Número de satélites** |
| Posição inteligente | Transmite com base no movimento, e não apenas no relógio | Ligado |
| Intervalo de atualização | Com que frequência o nó pede uma correção ao GPS. Oculto enquanto a **Posição fixa** estiver ligada | 2 minutos |

## Configuração de energia

Em **Definições → Configuração do dispositivo → Energia**. Estas definições trocam a autonomia da bateria pela disponibilidade.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Correção do multiplicador ADC | Ativa uma correção manual para as leituras de tensão da bateria | Desligado |
| Sobreposição ADC | O próprio fator de correção, mostrado apenas enquanto a sobreposição estiver ativa | — |
| Endereço I2C do INA_2XX da bateria | Endereço de um sensor de energia externo da série INA, se estiver instalado | 0 |
| Tempo mínimo acordado | O período mais curto que o nó fica acordado depois de ser despertado | 10 segundos |
| Poupança de energia | Dorme o máximo possível. Nas funções Localizador e Sensor isto inclui o rádio LoRa. Não é para um nó que use com a aplicação, nem para um sem botão do utilizador | Desligado |
| Desligar em caso de perda de energia | Quanto tempo depois de a alimentação externa ser retirada o nó se desliga. **Não definido** desativa a função, e valores abaixo de 30 segundos sobem para 30 | Não definido |
| Duração do sono profundo | Quanto tempo dura o estado de sono mais profundo | — |
| Tempo de espera pelo Bluetooth | Quanto tempo espera por um telemóvel ligar-se antes de dormir | 1 minuto |

## Configuração de rede

Em **Definições → Configuração do dispositivo → Rede**, em nós com Wi-Fi ou Ethernet. Quando o nó está numa rede,
um cartão **Ligações atuais:** no topo mostra o seu **IP Wi-Fi:** ou **IP Ethernet:**.

> ⚠️ **Aviso:** Ativar o **Wi-Fi ativado** ou o **Ethernet ativado** termina a ligação Bluetooth entre o seu telemóvel e o nó. Volte a ligar-se pela rede a partir do ecrã [Ligações](connections), ou desligue o Wi-Fi outra vez no próprio ecrã do nó ou por USB. Guardar este ecrã também reinicia sempre o nó.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Modo de endereço | **DHCP**, ou **Estático** com os quatro campos de endereço que se seguem | DHCP |
| Ethernet ativado | Usa uma ligação por cabo. Mostrado apenas em hardware com Ethernet | Desligado |
| IP / Gateway / Máscara / DNS | O endereço estático, mostrado apenas quando o **Modo de endereço** é **Estático** | — |
| Servidor NTP | Servidor de sincronização de hora | `meshtastic.pool.ntp.org` |
| Palavra-passe | Palavra-passe da rede. Aparece apenas quando o **Wi-Fi ativado** está ligado | — |
| Servidor Rsyslog | Servidor de registo remoto | — |
| SSID | Nome da rede à qual se ligar. Aparece apenas quando o **Wi-Fi ativado** está ligado. **Escolher uma rede Wi-Fi da lista** mostra as redes de 2,4 GHz à volta do telemóvel ou computador (a rede atual fica no topo; um cadeado marca as redes com palavra-passe). Depois de escolher uma rede com palavra-passe, uma janela separada pede-a, e após **Ligar** o rádio recebe a rede e a palavra-passe de imediato e junta-se a ela (como **Enviar**); uma rede sem palavra-passe liga-se logo. A aplicação nunca lê as palavras-passe guardadas no telemóvel. **Ler código QR de Wi-Fi** preenche-o e também a **Palavra-passe** a partir de um código QR de Wi-Fi padrão; no Android, encostar o telemóvel a uma etiqueta NFC de Wi-Fi com este ecrã aberto preenche-os da mesma forma, e a aplicação oferece abrir as definições do sistema se o NFC estiver desligado | — |
| Transmissão UDP | Partilha o tráfego da mesh com outros nós através da rede local | Desligado |
| Wi-Fi ativado | Liga o nó ao Wi-Fi | Desligado |

![Configuração de rede com um endereço IPv4 estático introduzido](../../assets/screenshots/settings_ipv4_field.png)

## Configuração Bluetooth

Em **Definições → Configuração do dispositivo → Bluetooth**, em nós com Bluetooth.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Bluetooth ativado | Liga ou desliga o Bluetooth do nó | Ligado, exceto em alguns nós com ecrã a cores |
| PIN fixo | Código PIN para o emparelhamento, usado com **PIN fixo**. Tem de ter seis dígitos entre 100000 e 999999, por isso não é permitido zero à esquerda. O campo fica vermelho e o **Guardar** fica desativado quando editou o PIN para um valor inválido, ou quando o **Modo de emparelhamento** é **PIN fixo** e o PIN é inválido | 123456 |
| Modo de emparelhamento | **PIN aleatório**, **PIN fixo** ou **Sem PIN (Just Works)** | **PIN aleatório** em nós com ecrã, **PIN fixo** em nós sem ecrã |

## Configuração de segurança

Em **Definições → Segurança**. O ecrã está agrupado em cartões: **Autenticidade dos pacotes**, **Chave de mensagens diretas** (o par de chaves do seu nó), **Chaves de administrador**, **Registos** e **Administração**.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Chave de administrador | Chaves públicas autorizadas a administrar este nó remotamente, até três | Nenhuma |
| Cópias de segurança das chaves | Guarda neste telemóvel uma cópia cifrada das chaves do nó. Apenas para o seu próprio nó, e não na aplicação de computador | — |
| Registos de depuração | Emite registos de depuração em direto pela porta série, e vê e exporta os registos dos nós, com a posição ocultada, por Bluetooth | Desligado |
| Apagar cópia de segurança das chaves | Remove do telemóvel a cópia de segurança das chaves guardada | — |
| Dispositivo gerido | Bloqueia a lista inteira de Configuração, e não apenas os canais — todas as definições do nó ficam só para leitura, e só um administrador pode alterar algo. Só pode ser selecionado depois de uma **Chave de administrador** ter uma chave de 32 bytes, e guardar sem nenhuma chave de administrador de 32 bytes desliga-o. A aplicação verifica apenas o comprimento, por isso confirme que um dispositivo administrador tem a chave privada correspondente antes de o ativar. Se todas as chaves de administrador forem perdidas, a única recuperação é apagar o nó com o [Web Flasher](https://flasher.meshtastic.org) | Desligado |
| Chave privada | A chave privada do seu nó (trate-a com cuidado). Aparece ocultada quando vê outro nó por administração remota — o firmware não a envia | Gerada pelo nó |
| Nível de proteção | Como são tratados os pacotes sem assinatura: **Estrito — exigir autenticação**, **Equilibrado — preferir autenticados** ou **Compatível — aceitar sem assinatura**. Requer firmware que suporte assinatura de pacotes; **Estrito** pede confirmação | Compatível |
| Chave pública | A chave pública do seu nó (apenas leitura) | Derivada da chave privada |
| Gerar nova chave privada | Emite um novo par de chaves para este nó, após confirmação. Todos os pares que conheciam a sua chave antiga têm de conhecer a nova | — |
| Restaurar chaves | Escreve de volta no nó as chaves guardadas na cópia de segurança (disponível quando existe uma cópia) | — |
| Consola série | Consola série através da Stream API | Ligado |

### Modo de bloqueio

O bloqueio cifra o armazenamento do dispositivo e exige uma frase-passe a cada ligação.
Precisa de firmware compatível; sem ele, a linha não aparece.

> ⚠️ **Aviso:** Não há recuperação da frase-passe. Se a perder, é preciso apagar o dispositivo para o recuperar,
> o que destrói as suas chaves, canais e definições.

Ao ativá-lo, é-lhe pedido que defina e confirme uma frase-passe, e que reconheça que **bloqueia a porta de depuração (SWD) no hardware onde o bloqueio tem efeito**.
Esta parte não é reversível a partir da aplicação. Desligar o bloqueio mais tarde desencripta o armazenamento e reinicia o dispositivo,
mas a porta continua bloqueada. Para a reabrir é preciso um apagamento completo do chip com uma sonda de depuração,
o que destrói tudo no dispositivo.

Juntamente com a frase-passe, define os limites que terminam uma sessão automaticamente:

| Campo | O que faz |
|---|---|
| Arranques restantes | Quantos arranques do dispositivo o estado desbloqueado sobrevive. Começa em 50 |
| Horas até expirar | Duração, no relógio de parede, do estado desbloqueado |
| Limite de sessão (minutos) | Um limite de tempo ligado desde o arranque para o estado desbloqueado. 0, a predefinição, significa sem limite |

Quando está ativo, a linha mostra *Ativo — armazenamento cifrado, esta ligação autenticada* quando desbloqueado,
ou *Ativo — introduza a sua frase-passe para desbloquear esta ligação* quando não está. **Bloquear agora** termina a sessão atual
de imediato. As frases-passe erradas repetidas são limitadas com um atraso
antes de poder tentar de novo.

## Temas relacionados

- [Definições — Módulos e administração](settings-module-admin) — módulos opcionais de funcionalidades e administração do dispositivo
- [Medidor de sinal](signal-meter) — como as predefinições do modem afetam os limiares de qualidade do sinal
- [Configuração LoRa](https://meshtastic.org/docs/configuration/radio/lora) — referência detalhada das definições LoRa em meshtastic.org
- [Configuração inicial](https://meshtastic.org/docs/getting-started/initial-config) — guia de configuração de região em meshtastic.org
