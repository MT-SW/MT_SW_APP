---
title: Configurações — Módulos e administração
parent: Guia do usuário
nav_order: 8
last_updated: 2026-12-27
description: Configure os módulos opcionais de recursos (MQTT, telemetria, mensagens predefinidas, TAK e outros) e faça a administração do dispositivo.
aliases:
  - modules
  - module-config
  - administration
---

# Configurações — Módulos e administração

Configure os módulos opcionais de recursos e faça a administração do dispositivo. Os módulos ampliam o MT_SW com recursos especializados — cada um pode ser ativado ou desativado de forma independente.

Ative apenas os módulos que você usa. Desativar os módulos não usados reduz o tempo de transmissão no ar, economiza bateria e simplifica sua configuração. Um módulo que você espera encontrar pode estar faltando por três motivos: a função do seu nó não o ativa, seu firmware é mais antigo que a versão que o incluiu, ou a compilação do firmware exclui esse módulo para este hardware.

As configurações dos módulos usam um layout em cartões, com chaves de ativação, listas suspensas, campos de texto e controles deslizantes:

![Uma configuração de chave na posição ligada](../../assets/screenshots/settings_switch.png)

![Uma configuração de lista suspensa, expandida para mostrar a lista de opções](../../assets/screenshots/settings_dropdown.png)

![Uma configuração de campo de texto com um valor digitado](../../assets/screenshots/settings_text_field.png)

![Um cartão de configurações de módulo com seu título e controles agrupados](../../assets/screenshots/settings_titled_card.png)

## Configuração de módulos

Todos os módulos ficam em **Configurações → Configuração de módulos**.

Salvar a tela de um módulo reinicia o nó: o botão diz **Salvar e reiniciar**, e o nó fica inacessível por alguns segundos depois. Notificação externa e Beacon da malha são as exceções: o botão diz **Salvar**. A Notificação externa ainda pode reiniciar o nó em algumas alterações, enquanto uma alteração no Beacon da malha é aplicada sem reinício.

### Módulo MQTT

Faz a ponte entre as mensagens da malha e um broker MQTT, para conexão com a internet. É assim que você amplia sua malha além do alcance do LoRa ou a integra a sistemas de automação residencial.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Endereço | Endereço do broker MQTT | `mqtt.meshtastic.org` |
| Criptografia ativada | Pacotes publicados continuam criptografados com a chave do canal | Ligado |
| Saída em JSON ativada | Publica e consome mensagens MQTT em JSON. Aparece somente para um nó com firmware anterior à 2.8, que removeu o suporte a JSON, ou enquanto a configuração ainda estiver ligada | Desligado |
| Relatório no mapa | Publica a posição no mapa público — veja o cartão de relatório no mapa a seguir | Desligado |
| Proxy de cliente MQTT | Deixa o aplicativo conectado transportar o tráfego MQTT do nó, em vez de o nó alcançar o broker diretamente | Desligado |
| MQTT ativado | Liga a ponte MQTT | Desligado |
| Proxy MQTT neste aplicativo | A parte do aplicativo do **Proxy de cliente MQTT**: se este aplicativo atua como esse retransmissor. Mostra se o retransmissor está em execução, e só pode ser ligado enquanto **MQTT ativado** e **Proxy de cliente MQTT** estiverem ambos ligados. Veja [MQTT](mqtt) | — |
| Senha | Senha de autenticação | A do broker público |
| Tópico raiz | Caminho base do tópico MQTT | `msh` |
| TLS ativado | Usa uma conexão segura | Desligado |
| Nome de usuário | Nome de usuário de autenticação | O do broker público |

Ao ligar o **Relatório no mapa**, aparece um cartão de consentimento com o título *Consentir em compartilhar dados não criptografados do
nó via MQTT*, com uma chave **Eu concordo.** embaixo. O restante do cartão não aparece na tela
até você concordar:

| Configuração | Descrição |
|---------|-------------|
| Eu concordo. | Consentimento explícito para transmitir os dados do seu nó, incluindo uma posição aproximada, sem criptografia. O relatório no mapa não começa sem ele |
| Intervalo de publicação no mapa | Com que frequência relatar. Uma lista suspensa com intervalos fixos de 1 hora a 72 horas — nada mais curto é oferecido |
| Controle deslizante de precisão | O controle deslizante não tem rótulo próprio. Ele define com que grau de detalhe a sua posição é publicada, de 12 a 15; a linha embaixo mostra *±* a distância resultante, na sua própria unidade |

Veja [MQTT](mqtt) para um guia de uso detalhado, incluindo criptografia, privacidade e configuração do broker.

### Módulo serial

Ativa a comunicação pela porta serial para integrações com dispositivos externos (módulos GPS, sensores ou hardware personalizado). Quando ativada, a porta serial do nó pode enviar e receber dados protobuf ou texto, permitindo que microcontroladores ou computadores externos interajam com a malha.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Velocidade | Velocidade da porta, de **110 Baud** a **921600 Baud** | Padrão |
| Eco | Devolve pela porta serial os pacotes que você envia | Desligado |
| Modo | Qual protocolo a porta usa: **Padrão**, **Simples**, **Protobufs**, **Mensagem de texto**, **Posições NMEA** ou **CalTopo**, além de `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` e `LOGTEXT` pelos nomes do firmware | Padrão |
| Substituir a porta serial do console | Assume a porta que o console de depuração normalmente usa | Desligado |
| Pino GPIO de recepção de dados (rxd) / Pino GPIO de transmissão de dados (txd) | Pinos GPIO da conexão serial | 0 |
| Serial ativada | Liga a comunicação serial | Desligado |
| Tempo limite | Quanto tempo esperar antes de tratar os dados recebidos como um pacote completo. 0 usa 250 ms | 0 |

### Módulo de notificação externa

Controla alertas de campainha, LED ou vibração no hardware do seu nó. É útil para dispositivos que precisam sinalizar fisicamente a chegada de uma mensagem — especialmente útil em instalações sem supervisão ou ao ar livre.

Há dois gatilhos independentes — uma **mensagem** recebida e um caractere de **sino** recebido —
e cada um pode acionar separadamente o LED, a campainha e o motor de vibração, o que dá seis chaves. O
firmware liga o módulo e escolhe as saídas, em hardware que tem campainha, motor de vibração ou LED de
notificação; em outros casos, tudo começa desligado.

| Configuração | Descrição |
|---------|-------------|
| Ativo | Se o pino do LED é ativo em nível alto ou baixo. Aparece depois que o **Pino GPIO de saída** é definido |
| Alertar ao receber um sino / Alertar campainha GPIO ao receber um sino / Alertar motor de vibração GPIO ao receber um sino | Quais saídas disparam ao receber um caractere de sino |
| Alertar ao receber uma mensagem / Alertar campainha GPIO ao receber uma mensagem / Alerta de vibração | Quais saídas disparam ao chegar uma mensagem |
| Notificação externa ativada | Chave geral do módulo |
| Duração da saída GPIO | Por quanto tempo dura um único alerta |
| Tempo limite de insistência | Continua repetindo o alerta por esse tempo até ser confirmado. **Não definido** desativa a insistência |
| Pino GPIO de saída | Pino ao qual o LED está ligado |
| Pino GPIO da campainha de saída | Pino ao qual a campainha está ligada |
| Pino GPIO do vibrador de saída | Pino ao qual o motor de vibração está ligado |
| Toque | O tom tocado em uma campainha PWM, em RTTTL. Pode ser importado de um arquivo |
| Usar I2S como campainha | Envia o alerta por uma saída de áudio I2S, no lugar |
| Usar campainha PWM | Comanda a campainha por PWM, o que permite tons em vez de uma única altura. Aparece depois que o **Pino GPIO da campainha de saída** é definido |

### Módulo Armazenar e encaminhar

Guarda mensagens para nós que ficaram offline por um tempo e depois as reenvia quando esses nós voltam. Essencial em malhas onde os nós entram e saem do alcance com frequência — garante que as mensagens não se percam em desconexões breves. Um servidor precisa de um ESP32 com PSRAM ou de um nó `meshtasticd` em Linux. Um nó com a função Roteador ou Roteador tardio atua como servidor mesmo com a configuração de servidor desligada.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Máximo de retorno do histórico | Maior número de mensagens armazenadas devolvidas por pedido. 0 usa 25 | 0 |
| Janela de retorno do histórico | Até que ponto no passado, em minutos, as mensagens armazenadas são devolvidas. 0 usa 240 | 0 |
| Número de registros | Maior número de mensagens a armazenar. 0 usa três quartos da PSRAM livre | 0 |
| Enviar sinal de vida | Anuncia periodicamente que este nó é um servidor de armazenar e encaminhar | Desligado |
| Servidor | Atua como servidor de armazenar e encaminhar para a malha | Desligado |
| Armazenar e encaminhar ativado | Liga o armazenar e encaminhar | Desligado |

### Módulo de teste de alcance

Ferramenta automática de teste de alcance para avaliar a qualidade do enlace entre nós. Quando ativada, o nó transmite periodicamente mensagens de teste com contadores crescentes. Um nó receptor registra essas mensagens, permitindo que você se afaste a pé ou de carro e depois analise até que distância as mensagens deixaram de chegar.

O teste de alcance só funciona em um canal primário protegido. Enquanto o seu canal primário ainda
usar a chave padrão do canal, os controles de intervalo e de CSV ficam desativados — você ainda pode
desligar um módulo já ativado — e ao salvar o módulo é desativado à força se o canal tiver voltado a
ser público.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Teste de alcance ativado | Liga o teste de alcance | Desligado |
| Salvar | Registra os dados de teste recebidos como CSV no próprio sistema de arquivos do nó. Somente nós ESP32 | Desligado |
| Intervalo de envio | Tempo entre as transmissões de teste, escolhido em uma lista suspensa de intervalos fixos. **Não definido** interrompe os envios | Não definido |

### Módulo de telemetria

Controla quais dados de telemetria o seu nó compartilha com a malha. A telemetria inclui a saúde do dispositivo (bateria, tempo ligado) e os dados de sensores ambientais (temperatura, umidade, pressão).

Cada um dos quatro grupos de métricas tem sua própria chave de ativação e seu próprio intervalo, então
você pode informar a saúde da bateria com frequência e os sensores raramente. Os intervalos vão de 30 minutos a 72 horas.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Métricas de qualidade do ar ativadas | Informa os dados de sensores de partículas e CO₂ | Desligado |
| Intervalo das métricas de qualidade do ar | Com que frequência informá-las | — |
| Transmitir métricas do dispositivo | Envia as métricas do dispositivo para a malha. Quando desligada, elas vão somente para os clientes conectados. Só aparece no firmware 2.7.13 e posteriores | Desligado |
| Intervalo das métricas do dispositivo | Com que frequência informar bateria, tempo ligado e utilização do canal | — |
| Exibir em Fahrenheit | Usa °F na tela do dispositivo. É somente a tela do nó — o aplicativo segue a configuração regional do seu celular, veja [Unidades e região](units-and-locale) | Desligado |
| Métricas ambientais ativadas | Informa os sensores ambientais conectados | Desligado |
| Intervalo das métricas ambientais | Com que frequência informá-las | — |
| Medição de energia ativada | Informa as leituras de tensão e corrente por canal | Desligado |
| Intervalo das métricas de energia | Com que frequência informá-las | — |
| Tela de energia | Mostra também as leituras de energia na tela do dispositivo | Desligado |
| Mostrar qualidade do ar na tela do dispositivo | Mostra também as leituras de qualidade do ar na tela do dispositivo. Aparece para o firmware 2.7.18 e posteriores | Desligado |
| Mostrar ambiente na tela do dispositivo | Mostra também as leituras ambientais na tela do dispositivo | Desligado |

Veja [Telemetria e sensores](telemetry-and-sensors) para os sensores compatíveis e recomendações de configuração.

### Módulo de mensagens predefinidas

Mensagens pré-configuradas acessíveis pelos botões físicos do nó (para nós com encoders rotativos, teclados ou hardware de entrada semelhante). Defina uma lista de mensagens de envio rápido que podem ser transmitidas sem um celular conectado — ideal para uso em campo.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Evento de giro no sentido horário / Evento de giro no sentido anti-horário / Evento de pressão do encoder | Qual evento de tecla cada ação do encoder produz: **Nenhum**, **Cima**, **Baixo**, **Esquerda**, **Direita**, **Selecionar**, **Voltar** ou **Cancelar** | Nenhum |
| Mensagens | Lista de mensagens separadas por quebra de linha | Vazio |
| Pino A / Pino B / Pino de pressão | Os três pinos aos quais o encoder rotativo está ligado | 0 |
| Encoder rotativo | Usa um encoder rotativo como dispositivo de entrada | Desligado |
| Enviar sino | Envia um caractere de sino junto com a mensagem, para que o módulo de notificação externa de um nó receptor possa tocar | Desligado |
| Entrada Cima/Baixo/Selecionar | Um esquema de entrada separado e mais simples, com botões de cima, baixo e selecionar, em vez de um encoder | Desligado |

Algumas placas com encoders ou teclas integrados vêm com as configurações de entrada já preenchidas.
Dois campos mais antigos, **Mensagens predefinidas ativadas** e **Permitir fonte de entrada**, aparecem
somente para um nó com firmware anterior à 2.7, ou enquanto ainda guardarem algum valor.

### Módulo de áudio

Suporte de áudio Codec2 para comunicação de voz de baixa largura de banda pela malha. Este é um recurso **experimental** que codifica a voz em pacotes de dados muito pequenos, usando o codec Codec2. Ele precisa de hardware específico, de um microfone e alto-falante I2S, e a qualidade da voz é baixa.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Taxa de bits | Taxa de bits do Codec2, de **450 bps** a **3200 bps**. Taxas menores usam menos largura de banda e dão um áudio pior | Padrão |
| Codec2 ativado | Liga o módulo de áudio | Desligado |
| Pino de relógio I2S | Pino GPIO para o relógio de bits do I2S | 0 |
| Pino de entrada de dados I2S | Pino GPIO para a entrada de dados I2S | 0 |
| Pino de saída de dados I2S | Pino GPIO para a saída de dados I2S | 0 |
| Pino de seleção de palavra I2S | Pino GPIO para a seleção de palavra I2S | 0 |
| Pino PTT | Pino GPIO do botão de fala (pressionar para falar). 0 usa o GPIO 39 | 0 |

### Módulo de hardware remoto

Controle de GPIO pela rede da malha. Permite que um nó remoto leia ou escreva nos pinos GPIO de outro nó — útil para acionar relés, ler chaves ou controlar hardware externo à distância.

> ⚠️ **Aviso:** ligar **Permitir acesso a pinos não definidos** dá aos nós remotos acesso a todos os pinos GPIO, o que pode interferir no hardware do próprio nó. Ligue-o somente em nós GPIO dedicados.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Permitir acesso a pinos não definidos | Permite acesso a qualquer pino GPIO (risco de segurança) | Desligado |
| Pinos disponíveis | Até 4 pinos GPIO que este nó expõe para leitura/escrita remota | Nenhum |
| Hardware remoto ativado | Liga o acesso GPIO remoto | Desligado |

### Módulo de informações de vizinhos

Transmite informações sobre os vizinhos ouvidos diretamente, permitindo mapear a topologia da malha. Cada nó ativado compartilha periodicamente uma lista dos outros nós que consegue ouvir e a qualidade do sinal deles.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Informações de vizinhos ativadas | Liga a transmissão de vizinhos | Desligado |
| Transmitir por LoRa | Transmite também as informações de vizinhos por LoRa, e não apenas por MQTT e pelo aplicativo conectado. Indisponível em um canal que usa a chave e o nome padrão | Desligado |
| Intervalo de atualização | Com que frequência transmitir a lista de vizinhos, em segundos. Mínimo de 4 horas | 0 (padrão do firmware) |

Veja [Descoberta local da malha](discovery) para saber como usar os dados de vizinhos na exploração da topologia da malha.

### Módulo de iluminação ambiente

Controla LEDs RGB endereçáveis NeoPixel ou semelhantes em hardware compatível. Pode ser usado como indicadores visuais de estado, luzes de notificação ou efeitos decorativos.

Escolha a cor com a linha **Cores predefinidas** do seletor ou com os controles deslizantes **Vermelho**, **Verde** e **Azul**.
**Avançado** abre campos numéricos para os mesmos três valores.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Corrente | Corrente de acionamento do LED, de 0 a 31 | 10 |
| Estado do LED | Liga ou desliga o LED | Desligado |
| Vermelho / Verde / Azul | Valores individuais dos canais de cor, de 0 a 255 | Derivado do número do nó |

### Módulo de sensor de detecção

Transforma o seu nó em um sistema de alerta de sensor de movimento ou de porta. Quando um pino GPIO detecta uma mudança de estado (movimento detectado, porta aberta), o nó transmite uma mensagem de alerta pela malha.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Sensor de detecção ativado | Liga o sensor de detecção. Também precisa estar ligado nos nós que recebem seus alertas ou que desenham o gráfico do seu registro | Desligado |
| Pino GPIO a monitorar | Pino GPIO ligado ao sensor. 0 desativa o módulo | 0 |
| Tempo mínimo entre transmissões de detecção | Tempo mínimo entre as transmissões de alerta | 0, que o firmware trata como 1 hora (12 horas nas funções Roteador) |
| Nome | Nome personalizado para este sensor, usado nas suas mensagens | Vazio |
| Enviar sino | Inclui um caractere de sino nos alertas | Desligado |
| Intervalo de transmissão de estado | Com que frequência enviar o estado do sensor, tendo ou não detectado algo. **Não definido** envia somente quando há detecção | Não definido |
| Tipo de gatilho | Como o estado do pino se converte em evento de detecção: **Alto**, **Baixo**, **Borda de subida**, **Borda de descida**, **Qualquer borda em alto** ou **Qualquer borda em baixo** | Alto |
| Usar resistor pull-up interno | Ativa o resistor pull-up interno do pino | Desligado |

### Módulo contador de pessoas (Paxcounter)

Contador de pessoas que usa requisições de sondagem Wi-Fi e BLE. Conta os dispositivos próximos ouvindo passivamente as requisições de sondagem que celulares e notebooks emitem ao procurar redes. Disponível somente em dispositivos ESP32. As contagens são aproximadas, pois uma pessoa pode carregar vários dispositivos, então o módulo serve para estimar o fluxo de pessoas em trilhas ou locais de eventos.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Limite BLE (dBm) | O mesmo ponto de corte para os anúncios BLE | 0, que o firmware trata como −80 dBm |
| Contador de pessoas ativado | Liga a contagem de pessoas. Wi-Fi e Bluetooth precisam estar ambos desligados no nó para que funcione | Desligado |
| Intervalo de atualização | Com que frequência informar as contagens | — |
| Limite Wi-Fi (dBm) | Ignora sondagens Wi-Fi mais fracas que isso, para que dispositivos distantes não sejam contados | 0, que o firmware trata como −80 dBm |

### Módulo de mensagem de status

A mensagem de status não tem uma tela de módulo. Ela é editada junto com o restante da identidade do nó,
em [Configurações — Rádio e usuário](settings-radio-user#perfil-do-usuário).

### Módulo Beacon da malha

Transmite um convite para a sua malha e recebe convites de outras. A opção aparece somente em nós
com firmware 2.8.0 ou mais recente. Veja [Descoberta local da malha](discovery)
para o passo a passo completo.

### Módulo TAK

Integração com o Team Awareness Kit, para interoperar com ATAK e WinTAK. A opção aparece com o rótulo
**TAK (ATAK)**. Duas condições precisam ser verdadeiras antes que ela apareça na lista de módulos: o nó precisa ter firmware 2.8.0 ou mais recente, e a sua
**Função do dispositivo** em **Configurações → Configuração do dispositivo → Dispositivo** precisa estar definida como **TAK** ou **Rastreador TAK**.
Veja [Integração com TAK](tak) para a configuração e o uso detalhados.

## Administração

### Administração remota

A administração remota altera as configurações de outro nó pela malha. O nó de destino precisa listar a chave pública do seu nó como uma das suas entradas de **Chave de administrador**, definidas na tela **Configurações → Segurança** dele.

1. Toque no nó de destino na lista de nós para abrir a tela de detalhes dele.
2. No cartão **Administração**, toque em **Administração remota**. O aplicativo primeiro estabelece uma sessão com o nó, mostrando *Estabelecendo sessão remota…*, e depois abre as **Configurações** dele.
3. Altere a configuração.
4. Toque em **Salvar** ou **Salvar e reiniciar**. As alterações são enviadas pela malha.

### Ações do dispositivo

**Configurações → Administração** reúne ações pontuais, cada uma atrás de uma caixa de confirmação que informa o nó que será afetado:

| Ação | O que faz |
|---|---|
| Definir hora | Envia o relógio do seu celular para o nó |
| Reiniciar | Reinicia o nó |
| Reiniciar no modo DFU | Reinicia um nó nRF52 no seu bootloader, onde ele fica fora da malha até que um novo firmware seja gravado ou ele seja reiniciado. No bootloader 2.6.0 e posteriores, ele inicia o firmware instalado depois de 6 minutos sem atividade de atualização. Aparece somente em nós nRF52 |
| Desligar | Desliga o nó |
| Redefinição de fábrica | Devolve todas as configurações ao padrão de fábrica |
| Redefinir banco de dados de nós | Limpa o banco de dados de nós. Esta caixa traz a chave **Preservar favoritos?** |

> ⚠️ **Aviso:** a redefinição de fábrica apaga todas as configurações, canais e chaves, e não pode ser desfeita. Antes de redefinir, use **Exportar configuração** para salvar as configurações do nó e **Fazer backup das chaves** na tela de Segurança para salvar as chaves, para que você possa restaurar ambas depois.

### Backup e restauração

**Configurações → Backup e restauração** grava toda a configuração do nó conectado em um arquivo com
**Exportar configuração**, e lê de volta um arquivo salvo com **Importar configuração**.
As configurações de Gerenciamento de tráfego são exportadas, mas não aplicadas na importação. Exporte antes
de uma redefinição de fábrica, ou para copiar a configuração de um nó para outro. A seção aparece somente
para o seu próprio nó, e não na administração remota.

A mesma seção faz o backup dos dados do próprio aplicativo para um nó: suas mensagens e nós como estão
armazenados no aplicativo, e não as configurações do nó.

- **Fazer backup dos dados do aplicativo** salva esses dados em um arquivo com o nome do nó e a data. Ele também inclui as caminhadas com as fotos, os resultados lembrados do planejador, o histórico de dispositivos, as áreas de propagação salvas, as camadas de mapa importadas e as conversas e a memória do assistente. A restauração os adiciona de volta e não apaga os outros (a lista de resultados do planejador e o histórico do mesmo dispositivo vêm do backup). Mapas baixados, terreno, prédios e modelos ficam fora dele.
- **Restaurar dados do aplicativo** substitui as mensagens e nós do aplicativo, para aquele nó, por um backup,
  confirmação. Ele aceita uma cópia de segurança íntegra desta versão do app ou de uma anterior, mas não
  de uma versão com um banco de dados mais novo.
  A restauração tem efeito depois que você reinicia o aplicativo e reconecta a esse nó.

Ambas desconectam o nó primeiro, depois de perguntar, e agem sobre os dados do nó que estava conectado.
Sem nenhum nó conectado, agem sobre o nó conectado mais recentemente. Elas ficam desativadas, com a linha
*Conecte-se a um rádio primeiro. Ainda não há dados do aplicativo para fazer backup ou restaurar.*, até que o
aplicativo tenha armazenado dados de algum nó.

### Avançado

**Configurações → Avançado** reúne as ferramentas que leem ou reescrevem o estado local, e também aparece
somente para o seu próprio nó: **Atualização de firmware** em hardware compatível com OTA, **Limpar banco de
dados de nós**, **Servidor TAK**, **Descoberta local da malha** e o **Painel de depuração**.

#### Limpar banco de dados de nós

Remove nós do seu banco de dados de nós — da cópia do aplicativo *e* da do próprio nó, então isso não é uma
limpeza apenas visual. Os dois filtros se combinam em vez de agir separadamente; a tela descreve isso como
*As seleções são cumulativas*.

- **Limpar nós vistos pela última vez há mais de N dias** — sempre aplicado. O controle deslizante vai de 7 a 365 dias e começa em 30;
  com **Limpar somente nós desconhecidos** ligado, seu mínimo cai para 0.
- **Limpar somente nós desconhecidos** — restringe a mesma remoção aos nós que nunca enviaram suas informações de usuário.
  O limite de idade continua valendo por cima disso.

A tela lista os nós colocados na fila para exclusão conforme você altera os filtros. **Limpar agora** executa a
remoção, depois de mais uma confirmação, e isso não pode ser desfeito. Nós favoritos, nós ignorados e nós com
uma chave pública ouvida nos últimos sete dias nunca são removidos, independentemente dos filtros — por isso a
lista da fila pode ser menor do que você espera.

#### Painel de depuração

Abre as abas **Pacotes** e **Registros do aplicativo** para visualizar, filtrar e exportar a saída de diagnóstico. Veja [Registros de depuração](debug-logs) para o passo a passo completo.

### Configurações do aplicativo

A seção **Aplicativo** da tela **Configurações** configura o aplicativo, e não o nó, e aparece somente quando o
seu próprio nó está selecionado. Ela reúne, nesta ordem:

- **Permitir análises e relatórios de falhas.** — aceitar ou recusar os diagnósticos. Somente na versão do Google Play.
- **Fornecer a localização do celular à malha** — compartilha a posição deste celular quando o nó não tem um sinal de GPS.
  Precisa de localização precisa: com a localização aproximada permitida, ligá-la pede a localização precisa.
  Enquanto o celular fica parado, o GPS descansa: depois de três leituras seguidas na mesma área, na precisão com que o seu nó compartilha a posição, o aplicativo deixa de pedir localização até que o celular se mova, e o nó continua transmitindo a última posição. O GPS permanece ligado quando nenhum canal compartilha uma posição, com precisão total, na função Perdido e achado, ou em um celular sem sensor de movimento.
- **Codificação compacta para cirílico** — como caracteres parecidos são tratados nos nomes.
- **Idioma**, **Tema** e **Unidades**. Além de claro, escuro e dinâmico, o **Tema** tem dois temas **preto e branco** (claro: fundo branco e texto escuro; escuro: fundo preto e texto claro). Neles, todo o interior do aplicativo fica em tons de cinza, incluindo sinal, gráficos, cores dos nós e o mapa. Caixas de diálogo e menus ainda podem mostrar algumas cores. **Unidades** é métrico, imperial ou segue o sistema, e
  é o item para onde o [Unidades e região](units-and-locale) encaminha você.
- **Mostrar data e hora completas nas mensagens**.
- **Device DB cache limit** (Limite de cache do banco de dados do dispositivo), que define quantos bancos de dados de rádios ficam neste dispositivo. Acima do limite, apaga-se o banco de dados do rádio menos usado recentemente, incluindo as mensagens.
- **Export rangetest packets** (Exportar pacotes de teste de alcance), **Export all packets** (Exportar todos os pacotes) e **Export node database** (Exportar banco de dados de nós). Os dois arquivos de pacotes terminam nas colunas **link**, **connected** e **replay**: como o rádio estava conectado, quando essa conexão começou e se o rádio ouviu o pacote antes de o app se conectar. Ficam vazias nas linhas registradas por uma versão anterior à 2.8.7.
- **Layout dos nós** — quanto detalhe cada linha da lista de nós mostra.
- **Provisionamento Wi-Fi para mPWRD-OS** — veja [Conexões](connections).
- **Filtro de mensagens** — oculta as mensagens recebidas que contêm palavras que você listar. Sem palavras configuradas,
  ele não faz nada.
- **IA do sistema** — aparece somente onde as funções do aplicativo estão disponíveis; veja
  [Funções do aplicativo](app-functions).

Uma seção **Permissões** fica acima de **Aplicativo**, para que um usuário que pulou uma permissão durante a
integração possa voltar a ela. **Informações** fica abaixo, com **Mostrar introdução**, **Notificações do
aplicativo**, **Configurações do sistema**, **Sobre**, a versão do aplicativo e o **Chirpy Hop**, o jogo de
corrida. **Ajuda e documentação** encerra a tela.

### Sobre

**Configurações → Sobre** traz a identidade do próprio aplicativo, e não a do nó, em três seções:

- **O que é o MT_SW?** — uma breve descrição do projeto.
- **Aplicativos** — abre com **Precisa de hardware?**, um carrossel rotativo de dispositivos populares que leva a páginas
  onde comprar um. Também lista o repositório no GitHub, a versão do aplicativo em execução e
  **Agradecimentos** (veja a próxima seção).
- **Informações do projeto** — links para o site, para esta documentação e para a licença GNU GPL v3
  sob a qual o aplicativo é distribuído.

O rodapé informa o copyright e que o aplicativo é software livre, sem garantia, que você pode
redistribuir sob a mesma licença.

### Agradecimentos

Acessada a partir de **Sobre**, lista cada biblioteca de código aberto que o aplicativo inclui, com a sua licença,
gerada na compilação pelo AboutLibraries.

### Solução de problemas da administração remota

- **"Não foi possível alcançar o nó — tente novamente ou aproxime-se."** O destino pode estar fora de alcance ou offline, ou não listar a chave pública do seu nó como chave de administrador. Confira as entradas de **Chave de administrador** no nó de destino.
- **"Conecte-se a um rádio para administrar nós remotos."** O seu próprio nó não está conectado. Reconecte-o pela tela de [Conexões](connections).
- **Alterações não aplicadas** — algumas configurações exigem reinício para ter efeito. Tente a ação de Reiniciar depois de salvar.

## Tópicos relacionados

- [Configurações — Rádio e usuário](settings-radio-user) — configurações principais do nó e do perfil do usuário
- [Referência de configuração de módulos](https://meshtastic.org/docs/configuration/module) — documentação detalhada dos módulos em meshtastic.org
- [FAQ](https://meshtastic.org/docs/faq/) — perguntas frequentes em meshtastic.org
