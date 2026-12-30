---
title: Definições — Módulos e administração
parent: Guia do utilizador
nav_order: 8
last_updated: 2026-12-27
description: Configure os módulos de funcionalidades opcionais (MQTT, telemetria, mensagens predefinidas, TAK e outros) e faça a administração do dispositivo.
aliases:
  - modules
  - module-config
  - administration
---

# Definições — Módulos e administração

Configure os módulos de funcionalidades opcionais e faça a administração do dispositivo. Os módulos estendem o MT_SW com capacidades especializadas — cada um pode ser ativado ou desativado de forma independente.

Ative apenas os módulos que usa. Desativar os módulos não usados reduz o tempo de emissão, poupa bateria e simplifica a configuração. Um módulo que espera pode não aparecer por três motivos: a função do seu nó não o ativa, o seu firmware é mais antigo do que a versão que o introduziu, ou a build do firmware exclui-o para este hardware.

As definições dos módulos usam um layout em cartões, com interruptores, listas pendentes, campos de texto e controlos deslizantes:

![Uma definição de interruptor na posição ligada](../../assets/screenshots/settings_switch.png)

![Uma definição de lista pendente, expandida para mostrar a lista de opções](../../assets/screenshots/settings_dropdown.png)

![Uma definição de campo de texto com um valor introduzido](../../assets/screenshots/settings_text_field.png)

![Um cartão de definições de módulo com o título e os controlos agrupados](../../assets/screenshots/settings_titled_card.png)

## Configuração dos módulos

Todos os módulos ficam em **Definições → Configuração dos módulos**.

Guardar um ecrã de módulo reinicia o nó: o botão diz **Guardar e reiniciar**, e o nó fica inacessível durante alguns segundos depois. A Notificação externa e o Sinal de baliza mesh são exceções: o botão diz **Guardar**. A Notificação externa pode ainda reiniciar o nó em algumas alterações, enquanto uma alteração no Sinal de baliza mesh se aplica sem reinício.

### Módulo MQTT

Liga as mensagens da mesh a um broker MQTT e vice-versa, para ligação à internet. É assim que estende a sua mesh para além do alcance LoRa ou que a integra com sistemas de automação doméstica.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Endereço | Endereço do broker MQTT | `mqtt.meshtastic.org` |
| Encriptação ativada | Os pacotes publicados continuam encriptados com a chave do canal | Ligado |
| Saída JSON ativada | Publica e consome mensagens MQTT em JSON. Só aparece num nó com firmware anterior à 2.8, que removeu o suporte a JSON, ou enquanto a definição continuar ligada | Desligado |
| Relatório no mapa | Publica a posição no mapa público — veja o cartão de relatório no mapa a seguir | Desligado |
| Proxy de cliente MQTT | Deixa a aplicação ligada transportar o tráfego MQTT do nó, em vez de o nó chegar ele próprio ao broker | Desligado |
| MQTT ativado | Liga a ponte MQTT | Desligado |
| Proxy MQTT nesta aplicação | A metade da aplicação do **Proxy de cliente MQTT**: indica se esta aplicação atua como esse retransmissor. Mostra se o retransmissor está a correr e só pode ser ligado enquanto o **MQTT ativado** e o **Proxy de cliente MQTT** estiverem ambos ligados. Veja [MQTT](mqtt) | — |
| Palavra-passe | Palavra-passe de autenticação | a do broker público |
| Tópico raiz | Caminho base do tópico MQTT | `msh` |
| TLS ativado | Usar uma ligação segura | Desligado |
| Nome de utilizador | Nome de utilizador de autenticação | o do broker público |

Ao ligar o **Relatório no mapa**, aparece um cartão de consentimento intitulado *Consentimento para partilhar dados não encriptados do nó
via MQTT*, com um interruptor **Concordo.** por baixo. O resto do cartão não existe no ecrã
até concordar:

| Definição | Descrição |
|---------|-------------|
| Concordo. | Consentimento explícito para transmitir os dados do seu nó, incluindo uma posição aproximada, sem encriptação. O relatório no mapa não começa sem isto |
| Intervalo de publicação no mapa | Com que frequência reportar. Uma lista pendente de intervalos fixos, de 1 hora a 72 horas — não se oferece nada mais curto |
| Controlo deslizante de precisão | O controlo deslizante não tem rótulo próprio. Define com que grosseria a sua posição é publicada, de 12 a 15; a linha por baixo mostra *±* a distância resultante, nas suas próprias unidades |

Veja [MQTT](mqtt) para um guia de utilização detalhado, com encriptação, privacidade e configuração do broker.

### Módulo série

Ativa a comunicação pela porta série para integrações com dispositivos externos (módulos GPS, sensores ou hardware personalizado). Quando ativada, a porta série do nó pode enviar e receber dados protobuf ou de texto, permitindo que microcontroladores ou computadores externos interajam com a mesh.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Velocidade | Velocidade da porta, de **110 Baud** a **921600 Baud** | Predefinida |
| Eco | Devolve pela porta série os pacotes que enviar | Desligado |
| Modo | Qual o protocolo que a porta usa: **Predefinido**, **Simples**, **Protobufs**, **Mensagem de texto**, **Posições NMEA** ou **CalTopo**, além de `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` e `LOGTEXT` com os nomes do firmware | Predefinido |
| Substituir a porta de consola série | Assume a porta que a consola de depuração normalmente usa | Desligado |
| Pino GPIO de receção de dados (rxd) / Pino GPIO de envio de dados (txd) | Pinos GPIO para a ligação série | 0 |
| Série ativada | Liga a comunicação série | Desligado |
| Tempo limite | Quanto tempo esperar antes de tratar os dados recebidos como um pacote completo. 0 usa 250 ms | 0 |

### Módulo de notificação externa

Controla alertas por campainha, LED ou vibração no hardware do nó. Útil em dispositivos que precisam de sinalizar fisicamente quando chega uma mensagem — sobretudo em instalações sem vigilância ou ao ar livre.

Há dois gatilhos independentes — uma **mensagem** recebida e um carácter de campainha (**bell**) recebido —
e cada um pode acionar separadamente o LED, a campainha e o motor de vibração, o que dá seis interruptores. O
firmware liga o módulo e escolhe as saídas, no hardware que tem campainha, motor de vibração ou LED de
notificação; noutros casos, tudo começa desligado.

| Definição | Descrição |
|---------|-------------|
| Ativo | Se o pino do LED é ativo em nível alto ou baixo. Aparece depois de definir o **Pino GPIO de saída** |
| Alertar ao receber uma campainha / Alertar pela campainha GPIO ao receber uma campainha / Alertar pelo motor de vibração GPIO ao receber uma campainha | Que saídas disparam ao receber um carácter de campainha |
| Alertar ao receber uma mensagem / Alertar pela campainha GPIO ao receber uma mensagem / Alerta do motor de vibração | Que saídas disparam ao receber uma mensagem |
| Notificação externa ativada | Interruptor geral do módulo |
| Duração da saída GPIO | Quanto tempo dura cada alerta |
| Tempo limite de insistência | Continua a repetir o alerta durante este tempo até ser reconhecido. **Não definido** desativa a insistência |
| Pino GPIO de saída | Pino a que o LED está ligado |
| Pino GPIO da campainha de saída | Pino a que a campainha está ligada |
| Pino GPIO do motor de vibração de saída | Pino a que o motor de vibração está ligado |
| Toque | O toque reproduzido numa campainha PWM, em RTTTL. Pode ser importado de um ficheiro |
| Usar I2S como campainha | Envia o alerta por uma saída de áudio I2S em vez disso |
| Usar campainha PWM | Comanda a campainha com PWM, o que permite tons e não apenas uma nota única. Aparece depois de definir o **Pino GPIO da campainha de saída** |

### Módulo Store & Forward

Guarda em memória as mensagens para nós que estiveram temporariamente offline e reenvia-as quando esses nós voltam a ligar. Essencial em meshes onde os nós entram e saem do alcance com frequência — garante que as mensagens não se perdem em desconexões breves. Um servidor precisa de um ESP32 com PSRAM ou de um nó `meshtasticd` em Linux. Um nó com a função Router ou Router Late atua como servidor mesmo com a definição de servidor desligada.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Máximo de histórico devolvido | Máximo de mensagens guardadas devolvidas por pedido. 0 usa 25 | 0 |
| Janela de histórico devolvido | Até que distância atrás, em minutos, se devolvem as mensagens guardadas. 0 usa 240 | 0 |
| Número de registos | Máximo de mensagens a guardar. 0 usa três quartos da PSRAM livre | 0 |
| Enviar sinal de vida | Anuncia periodicamente que este nó é um servidor de store-and-forward | Desligado |
| Servidor | Atua como servidor de store-and-forward para a mesh | Desligado |
| Store and Forward ativado | Liga o store and forward | Desligado |

### Módulo de teste de alcance

Ferramenta automática para testar a qualidade da ligação entre nós. Quando ativada, o nó envia periodicamente mensagens de teste com contadores crescentes. Um nó recetor regista essas mensagens, o que lhe permite afastar-se a pé ou de carro e, depois, analisar a que distância as mensagens deixaram de chegar.

O teste de alcance só funciona num canal principal protegido. Enquanto o seu canal principal usar a chave predefinida do canal,
os controlos de intervalo e CSV ficam desativados — ainda pode desligar um módulo já ativado — e ao guardar
o módulo é forçado a desligar se o canal tiver voltado a ser público.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Teste de alcance ativado | Liga o teste de alcance | Desligado |
| Guardar | Regista os dados de teste recebidos como CSV no próprio sistema de ficheiros do nó. Só nós ESP32 | Desligado |
| Intervalo de envio | Tempo entre transmissões de teste, escolhido numa lista pendente de intervalos fixos. **Não definido** deixa de enviar | Não definido |

### Módulo de telemetria

Controla que dados de telemetria o seu nó partilha com a mesh. A telemetria inclui o estado do dispositivo (bateria, tempo ligado) e os dados de sensores ambientais (temperatura, humidade, pressão).

Cada um dos quatro grupos de métricas tem o seu próprio interruptor de ativação e o seu próprio intervalo,
por isso pode reportar a saúde da bateria com frequência e os sensores raramente. Os intervalos vão de 30 minutos a 72 horas.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Métricas de qualidade do ar ativadas | Reporta os dados dos sensores de partículas e de CO₂ | Desligado |
| Intervalo das métricas de qualidade do ar | Com que frequência as reportar | — |
| Difundir métricas do dispositivo | Envia as métricas do dispositivo para a mesh. Quando está desligado, vão apenas para os clientes ligados. Só aparece no firmware 2.7.13 e posteriores | Desligado |
| Intervalo das métricas do dispositivo | Com que frequência reportar a bateria, o tempo ligado e a utilização do canal | — |
| Mostrar em Fahrenheit | Usa °F no ecrã do dispositivo. É só o ecrã do nó — a aplicação segue a região do seu telemóvel, veja [Unidades e região](units-and-locale) | Desligado |
| Métricas ambientais ativadas | Reporta os sensores ambientais ligados | Desligado |
| Intervalo das métricas ambientais | Com que frequência as reportar | — |
| Métricas de energia ativadas | Reporta as leituras de tensão e corrente por canal | Desligado |
| Intervalo das métricas de energia | Com que frequência as reportar | — |
| Ecrã de energia | Mostra também as leituras de energia no ecrã do dispositivo | Desligado |
| Mostrar qualidade do ar no ecrã do dispositivo | Mostra também as leituras de qualidade do ar no ecrã do dispositivo. Aparece para o firmware 2.7.18 e posteriores | Desligado |
| Mostrar ambiente no ecrã do dispositivo | Mostra também as leituras ambientais no ecrã do dispositivo | Desligado |

Veja [Telemetria e sensores](telemetry-and-sensors) para os sensores suportados e recomendações de configuração.

### Módulo de mensagens predefinidas

Mensagens pré-configuradas acessíveis a partir dos botões físicos do nó (para nós com encoders rotativos, teclados ou hardware de entrada semelhante). Defina uma lista de mensagens de envio rápido que podem ser transmitidas sem telemóvel ligado — ideal para uso no terreno.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Evento de rotação no sentido horário / Evento de rotação no sentido anti-horário / Evento de pressão do encoder | Que evento de tecla cada ação do encoder produz: **Nenhum**, **Cima**, **Baixo**, **Esquerda**, **Direita**, **Selecionar**, **Voltar** ou **Cancelar** | Nenhum |
| Mensagens | Lista de mensagens separadas por linhas novas | Vazio |
| Pino A / Pino B / Pino de pressão | Os três pinos a que o encoder rotativo está ligado | 0 |
| Encoder rotativo | Usa um encoder rotativo como dispositivo de entrada | Desligado |
| Enviar campainha | Envia um carácter de campainha junto com a mensagem, para que o módulo de notificação externa de um nó recetor possa tocar | Desligado |
| Entrada cima/baixo/selecionar | Um esquema de entrada separado e mais simples, com botões de cima/baixo/selecionar em vez de um encoder | Desligado |

Algumas placas com encoders ou teclas incorporados vêm com as definições de entrada já preenchidas. Dois campos antigos, **Mensagens predefinidas ativadas** e **Permitir fonte de entrada**,
só aparecem para um nó com firmware anterior à 2.7, ou enquanto ainda tiverem um valor.

### Módulo de áudio

Suporte de áudio Codec2 para comunicação de voz de baixa largura de banda na mesh. Esta é uma funcionalidade **experimental** que codifica a voz em pacotes de dados muito pequenos, usando o codec Codec2. Precisa de hardware específico, um microfone e um altifalante I2S, e a qualidade de voz é baixa.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Taxa de bits | Taxa de bits Codec2, de **450 bps** a **3200 bps**. Taxas mais baixas usam menos largura de banda e dão áudio pior | Predefinida |
| Codec2 ativado | Liga o módulo de áudio | Desligado |
| Pino de relógio I2S | Pino GPIO do relógio de bits I2S | 0 |
| Pino de entrada de dados I2S | Pino GPIO para os dados I2S de entrada | 0 |
| Pino de saída de dados I2S | Pino GPIO para os dados I2S de saída | 0 |
| Pino de seleção de palavra I2S | Pino GPIO para a seleção de palavra I2S | 0 |
| Pino PTT | Pino GPIO do botão de premir para falar. 0 usa o GPIO 39 | 0 |

### Módulo de hardware remoto

Controlo de GPIO através da rede mesh. Permite que um nó remoto leia ou escreva nos pinos GPIO de outro nó — útil para ativar relés, ler interruptores ou controlar hardware externo à distância.

> ⚠️ **Aviso:** Ligar **Permitir acesso a pinos não definidos** dá aos nós remotos acesso a todos os pinos GPIO, o que pode interferir com o hardware do próprio nó. Ligue-o apenas em nós GPIO dedicados.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Permitir acesso a pinos não definidos | Permite o acesso a qualquer pino GPIO (risco de segurança) | Desligado |
| Pinos disponíveis | Até 4 pinos GPIO que este nó expõe para leitura/escrita remota | Nenhum |
| Hardware remoto ativado | Liga o acesso GPIO remoto | Desligado |

### Módulo de informação de vizinhos

Difunde informação sobre os vizinhos ouvidos diretamente, permitindo mapear a topologia da mesh. Cada nó ativado partilha periodicamente uma lista dos outros nós que consegue ouvir e a qualidade do sinal.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Informação de vizinhos ativada | Liga a difusão de vizinhos | Desligado |
| Transmitir por LoRa | Difunde também a informação de vizinhos por LoRa, e não apenas por MQTT e pela aplicação ligada. Indisponível num canal que use a chave e o nome predefinidos | Desligado |
| Intervalo de atualização | Com que frequência difundir a lista de vizinhos, em segundos. Mínimo de 4 horas | 0 (predefinição do firmware) |

Veja [Descoberta local da mesh](discovery) para saber como usar os dados de vizinhos na exploração da topologia da mesh.

### Módulo de iluminação ambiente

Controla LEDs NeoPixel ou outros LEDs RGB endereçáveis integrados em hardware compatível. Podem servir como indicadores visuais de estado, luzes de notificação ou efeitos decorativos.

Escolha a cor com a linha de **Cores predefinidas** do seletor, ou com os controlos deslizantes **Vermelho**, **Verde** e **Azul**.
**Avançado** abre campos numéricos para os mesmos três valores.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Corrente | Corrente de excitação do LED, de 0 a 31 | 10 |
| Estado do LED | Liga ou desliga o LED | Desligado |
| Vermelho / Verde / Azul | Valores individuais dos canais de cor, de 0 a 255 | Derivados do número do nó |

### Módulo de sensor de deteção

Transforma o seu nó num sistema de alerta de movimento ou de porta. Quando um pino GPIO deteta uma mudança de estado (movimento detetado, porta aberta), o nó difunde uma mensagem de alerta pela mesh.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Sensor de deteção ativado | Liga o sensor de deteção. Também tem de estar ligado nos nós que recebem os seus alertas ou desenham o seu registo | Desligado |
| Pino GPIO a monitorizar | Pino GPIO ligado ao sensor. 0 desativa o módulo | 0 |
| Tempo mínimo entre difusões de deteção | Tempo mínimo entre difusões de alerta | 0, que o firmware trata como 1 hora (12 horas nas funções Router) |
| Nome | Nome personalizado deste sensor, usado nas suas mensagens | Vazio |
| Enviar campainha | Inclui um carácter de campainha nos alertas | Desligado |
| Intervalo de difusão de estado | Com que frequência enviar o estado do sensor, quer haja deteção quer não. **Não definido** envia só quando há deteção | Não definido |
| Tipo de gatilho | Como o estado do pino se converte num evento de deteção: **Alto**, **Baixo**, **Flanco ascendente**, **Flanco descendente**, **Qualquer flanco alto** ou **Qualquer flanco baixo** | Alto |
| Usar resistência pull-up interna | Ativa a resistência pull-up interna do pino | Desligado |

### Módulo Paxcounter

Contador de pessoas que usa pedidos de sondagem Wi-Fi e BLE. Conta os dispositivos próximos ouvindo passivamente os pedidos de sondagem que os telemóveis e os portáteis emitem quando procuram redes. Disponível apenas em dispositivos ESP32. As contagens são aproximadas, porque uma pessoa pode levar vários dispositivos, por isso o módulo serve para estimar a afluência em trilhos ou eventos.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Limiar BLE (dBm) | O mesmo limite para os anúncios BLE | 0, que o firmware trata como −80 dBm |
| Contador PAX ativado | Liga a contagem de pessoas. O Wi-Fi e o Bluetooth têm de estar ambos desligados no nó para funcionar | Desligado |
| Intervalo de atualização | Com que frequência reportar as contagens | — |
| Limiar Wi-Fi (dBm) | Ignora sondagens Wi-Fi mais fracas do que isto, para que dispositivos distantes não sejam contados | 0, que o firmware trata como −80 dBm |

### Módulo de mensagem de estado

A mensagem de estado não tem ecrã de módulo. É editada com o resto da identidade do nó,
em [Definições — Rádio e utilizador](settings-radio-user#perfil-de-utilizador).

### Módulo Sinal de baliza mesh

Difunde um convite para a sua mesh e recebe convites de outros. A entrada só aparece em nós
com firmware 2.8.0 ou posterior.
Veja [Descoberta local da mesh](discovery) para o percurso completo.

### Módulo TAK

Integração com o Team Awareness Kit para interoperabilidade com ATAK e WinTAK. A entrada tem o nome **TAK (ATAK)**.
Duas condições têm de se verificar antes de aparecer na lista de módulos: o nó tem de correr firmware 2.8.0 ou posterior,
e a sua **Função do dispositivo** em **Definições → Configuração do dispositivo → Dispositivo** tem de estar em **TAK** ou **TAK Tracker**.
Veja [Integração TAK](tak) para a configuração e utilização detalhadas.

## Administração

### Administração remota

A administração remota altera as definições de outro nó através da mesh. O nó alvo tem de listar a chave pública do seu nó como uma das suas entradas de **Chave de administrador**, definida no ecrã **Definições → Segurança** dele.

1. Toque no nó alvo na lista de nós para abrir o seu ecrã de detalhes.
2. No cartão **Administração**, toque em **Administração remota**. A aplicação estabelece primeiro uma sessão com o nó, mostrando *A estabelecer sessão remota…*, e depois abre as suas **Definições**.
3. Altere a configuração.
4. Toque em **Guardar** ou **Guardar e reiniciar**. As alterações são enviadas pela mesh.

### Ações do dispositivo

**Definições → Administração** contém ações pontuais, cada uma atrás de uma janela de confirmação que indica o nó que vai atingir:

| Ação | O que faz |
|---|---|
| Definir hora | Envia o relógio do seu telemóvel para o nó |
| Reiniciar | Reinicia o nó |
| Reiniciar em modo DFU | Reinicia um nó nRF52 para o seu bootloader, onde fica fora da mesh até ser gravado um firmware novo ou até ser reposto. No bootloader 2.6.0 e posteriores, arranca o firmware instalado ao fim de 6 minutos sem atividade de atualização. Só aparece em nós nRF52 |
| Desligar | Desliga o nó |
| Repor para as definições de fábrica | Repõe todas as definições com o valor de fábrica |
| Repor base de dados de nós | Limpa a base de dados de nós. Esta janela tem um interruptor **Preservar favoritos?** |

> ⚠️ **Aviso:** Repor para as definições de fábrica apaga todas as definições, canais e chaves, e não pode ser desfeito. Antes de repor, use **Exportar configuração** para guardar as definições do nó e **Fazer cópia de segurança das chaves** no ecrã de Segurança para guardar as chaves, para que possa repor ambas depois.

### Cópia de segurança e restauro

**Definições → Cópia de segurança e restauro** grava a configuração completa do nó ligado num ficheiro com
**Exportar configuração**, e lê de volta um ficheiro guardado com **Importar configuração**.
As definições de Gestão de tráfego são exportadas, mas não aplicadas na importação. Exporte antes de uma reposição de fábrica,
ou para copiar a configuração de um nó para outro.
A secção só aparece para o seu próprio nó, não na administração remota.

A mesma secção faz a cópia de segurança dos dados da própria aplicação para um nó: as suas mensagens e nós tal como estão
guardados na aplicação, não as definições do nó.

- **Fazer cópia de segurança dos dados da aplicação** guarda esses dados num ficheiro com o nome do nó e a data. Inclui também as caminhadas com as fotos, os resultados memorizados do planeador, o histórico de dispositivos, as áreas de propagação guardadas, as camadas de mapa importadas e as conversas e a memória do assistente. O restauro adiciona-as de volta e não apaga as outras (a lista de resultados do planeador e o histórico do mesmo dispositivo são retirados da cópia). Mapas transferidos, terreno, edifícios e modelos ficam fora dela.
- **Restaurar dados da aplicação** substitui as mensagens e os nós da aplicação, para esse nó, por uma cópia de segurança,
  confirmação. Aceita uma cópia de segurança íntegra desta versão da app ou de uma anterior, mas não
  de uma versão com uma base de dados mais recente.
  O restauro tem efeito depois de reiniciar a aplicação e voltar a ligar-se a esse nó.

Ambas as ações desligam primeiro o nó, depois de perguntar, e atuam sobre os dados do nó que estava ligado.
Sem nó ligado, atuam sobre o nó ligado há mais pouco tempo. Ficam desativadas, com a linha
*Ligue-se primeiro a um rádio. Ainda não há dados da aplicação para fazer cópia de segurança ou restaurar.*,
até a aplicação ter dados guardados de algum nó.

### Avançado

**Definições → Avançado** reúne as ferramentas que leem ou reescrevem o estado local, e também só aparece para o seu próprio nó:
**Atualização de firmware** em hardware compatível com OTA, **Limpar base de dados de nós**, **Servidor TAK**,
**Descoberta local da mesh** e o **Painel de depuração**.

#### Limpar base de dados de nós

Remove nós da sua base de dados — da cópia da aplicação *e* da do próprio nó, por isso não é uma limpeza apenas visual.
Os dois filtros combinam-se em vez de atuar separadamente;
o ecrã diz *As seleções são cumulativas*.

- **Limpar nós vistos pela última vez há mais de N dias** — aplica-se sempre. O controlo deslizante vai de 7 dias a 365 e começa em 30;
  com **Limpar apenas nós desconhecidos** ligado, o mínimo desce para 0.
- **Limpar apenas nós desconhecidos** — restringe a mesma limpeza aos nós que nunca enviaram as suas informações de utilizador.
  O limite de idade continua a aplicar-se por cima disto.

O ecrã lista os nós em fila para eliminação à medida que ajusta os filtros. **Limpar agora** executa a limpeza,
depois de mais uma confirmação, e não pode ser desfeita. Os nós favoritos, os nós ignorados e os nós com uma chave pública
ouvida nos últimos sete dias nunca são removidos, seja qual for o filtro — por isso a lista em fila pode ser mais curta do que espera.

#### Painel de depuração

Abre os separadores **Pacotes** e **Registos da aplicação** para ver, filtrar e exportar a saída de diagnóstico. Veja [Registos de depuração](debug-logs) para o percurso completo.

### Definições da aplicação

A secção **Aplicação** do ecrã **Definições** configura a aplicação e não o nó, e só aparece quando o seu próprio nó está selecionado. Contém, por esta ordem:

- **Permitir análises e relatórios de falhas.** — aceitar ou recusar os diagnósticos. Só na versão da Google Play.
- **Fornecer a localização do telemóvel à mesh** — partilha a posição deste telemóvel quando o nó não tem uma posição GPS.
  Precisa de localização precisa: se a localização aproximada estiver permitida, ao ligar isto pede a precisa.
  Com o telemóvel parado, o GPS descansa: após três leituras seguidas na mesma área, à precisão com que o seu nó partilha a posição,
  a aplicação deixa de pedir localização até o telemóvel se mover, e o nó continua a difundir a última posição.
  O GPS mantém-se ligado quando nenhum canal partilha uma posição, com precisão total, na função Lost and Found ou num telemóvel sem sensor de movimento.
- **Codificação compacta para cirílico** — como são tratados os caracteres de aspeto semelhante nos nomes.
- **Idioma**, **Tema** e **Unidades**. Além de claro, escuro e dinâmico, o **Tema** tem dois temas **preto e branco** (claro: fundo branco e texto escuro, escuro: fundo preto e texto claro).
  Neles, todo o interior da aplicação fica em tons de cinzento, incluindo sinal, gráficos, cores dos nós e o mapa. As janelas e os menus podem ainda mostrar algumas cores.
  **Unidades** é métrico, imperial ou segue o sistema, e é a entrada para onde [Unidades e região](units-and-locale) o encaminha.
- **Mostrar data e hora completas nas mensagens**.
- **Limite da cache da base de dados do dispositivo**, que define quanto histórico se mantém.
- **Exportar pacotes de teste de alcance**, **Exportar todos os pacotes** e **Exportar base de dados de nós**.
- **Device DB cache limit** (Limite da cache da BD do dispositivo), que define quantas bases de dados de rádios ficam neste dispositivo. Acima do limite, apaga-se a base de dados do rádio usado há mais tempo, incluindo as mensagens.
- **Export rangetest packets** (Exportar pacotes de teste de alcance), **Export all packets** (Exportar todos os pacotes) e **Export node database** (Exportar base de dados de nós). Os dois ficheiros de pacotes terminam nas colunas **link**, **connected** e **replay**: como o rádio estava ligado, quando essa ligação começou e se o rádio ouviu o pacote antes de a app ligar. Ficam vazias nas linhas registadas por uma versão anterior à 2.8.7.
- **Filtro de mensagens** — oculta as mensagens recebidas que contenham palavras que indicar. Sem palavras configuradas, não faz nada.
- **IA do sistema** — aparece apenas onde as funções da aplicação estão disponíveis; veja [Funções da aplicação](app-functions).

Uma secção **Permissões** fica acima de **Aplicação**, para que um utilizador que tenha saltado uma permissão durante a configuração inicial a possa rever.
**Informações** fica por baixo, com **Mostrar introdução**, **Notificações da aplicação**, **Definições do sistema**, **Sobre**, a versão da aplicação e o **Chirpy Hop**, o jogo de corrida.
**Ajuda e documentação** fecha o ecrã.

### Sobre

**Definições → Sobre** mostra a identidade da própria aplicação e não a do nó, em três secções:

- **O que é o MT_SW?** — uma breve descrição do projeto.
- **Aplicações** — abre com **Precisa de hardware?**, um carrossel rotativo de dispositivos populares que liga a sítios onde os comprar.
  Lista também o repositório GitHub, a versão da aplicação em execução e os **Agradecimentos** (veja a secção seguinte).
- **Informações do projeto** — ligações para o site, para esta documentação e para a licença GNU GPL v3 sob a qual a aplicação é distribuída.

O rodapé indica o copyright e que a aplicação é software livre, sem garantia, que pode redistribuir sob a mesma licença.

### Agradecimentos

Acedida a partir de **Sobre**, lista todas as bibliotecas de código aberto que a aplicação inclui, com a respetiva licença,
gerada na compilação pelo AboutLibraries.

### Resolução de problemas da administração remota

- **"Não foi possível contactar o nó — tente novamente ou aproxime-se."** O alvo pode estar fora de alcance ou offline, ou não listar a chave pública do seu nó como chave de administrador. Verifique as entradas de **Chave de administrador** no nó alvo.
- **"Ligue-se a um rádio para administrar nós remotos."** O seu próprio nó não está ligado. Volte a ligá-lo a partir do ecrã de [Ligações](connections).
- **Alterações que não se aplicam** — algumas definições precisam de um reinício para terem efeito. Experimente a ação Reiniciar depois de guardar.

## Temas relacionados

- [Definições — Rádio e utilizador](settings-radio-user) — definições principais do nó e do perfil de utilizador
- [Referência de configuração dos módulos](https://meshtastic.org/docs/configuration/module) — documentação detalhada dos módulos em meshtastic.org
- [FAQ](https://meshtastic.org/docs/faq/) — perguntas frequentes em meshtastic.org
