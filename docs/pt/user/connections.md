---
title: Ligações
parent: User Guide
nav_order: 2
last_updated: 2027-01-01
description: Ligue o seu telemóvel, computador ou navegador a um nó da mesh por Bluetooth, USB, TCP/IP ou WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Ligações

O MT_SW suporta vários métodos de transporte para comunicar entre o seu telemóvel ou computador e um nó.

## Bluetooth (BLE)

O Bluetooth Low Energy é o método de ligação predefinido e mais comum no Android.

### Emparelhar um rádio

1. Ligue o seu nó. A maioria dos nós anuncia-se por Bluetooth assim que arranca, por isso não há nenhum modo de emparelhamento a ativar. Os nós com ecrã tátil a cores saem de fábrica com o Bluetooth desligado, por isso ative-o primeiro no menu do próprio ecrã do nó.
2. Abra a aplicação e aceda ao separador **Ligar**.
3. Toque em **Procurar dispositivos Bluetooth**. Os nós da mesh próximos aparecem na lista.
4. Selecione o seu nó na lista.
5. O Android pede-lhe que emparelhe. Se o seu nó tiver ecrã, este mostra um PIN de seis dígitos. Escreva-o na caixa de diálogo do Android. Se o seu nó não tiver ecrã, o PIN é `123456`.

![Procura de dispositivos Bluetooth, com um nó encontrado na lista](../../assets/screenshots/connections_bluetooth_scan.png)

### Ligar através de um código QR ou de uma etiqueta NFC

Alguns nós vêm com um código de ligação, impresso numa etiqueta ou mostrado no ecrã do nó. Leia-o com a câmara do telemóvel, ou toque no botão flutuante do separador **Ligar**, toque em **Ler código QR de ligação** e aponte-o para o código. O mesmo botão aceita também a ligação colada como URL. Um código também pode vir de uma etiqueta NFC: encoste o telemóvel a uma etiqueta que contenha a ligação na forma `meshtastic://meshtastic/connections`, ou escolha primeiro **Ler etiqueta NFC de ligação** no botão. A aplicação pergunta se deve ligar e mostra o endereço do nó, e também o seu PIN de emparelhamento, quando o código o tiver. Toque em **Ligar** e a aplicação copia o PIN e emparelha. Até ao Android 16, a aplicação introduz o PIN por si, e se o Android o recusar, a caixa de emparelhamento pede-o; no Android 17, a caixa de emparelhamento pede-o e tem de o colar. Opção do MT_SW: se tiver ativado o menu de importação na barra superior (Definições, Funcionalidades MT_SW), o mesmo menu aparece como botão de adicionar no topo do separador **Ligar**, em vez do botão flutuante. No iPhone/iPad, o menu lê o código com a câmara (o iOS pede a permissão da câmara) ou aceita a ligação como URL; as etiquetas NFC não estão disponíveis nesses dispositivos.

Um código lido que não seja um código de ligação da mesh, ou que tenha um endereço que a aplicação não consegue usar, mostra "Este código não é um código de ligação da mesh." e não liga a nada. Um endereço de rede precisa de um anfitrião, e um endereço USB precisa de um nome de porta. Um PIN no código que não tenha seis dígitos entre 100000 e 999999 (sem zero à esquerda) é ignorado, e o emparelhamento pede-o como de costume.

Para criar um código de ligação para o nó a que está ligado, toque em **Print label** (Imprimir etiqueta) no cartão de ligação. Imprime uma etiqueta de ligação numa impressora de etiquetas Niimbot D110 ou B1, da mesma forma que [um contacto é impresso como cartão de identificação](nodes#printing-a-name-tag), com os nomes do nó ao lado do código, por baixo de uma faixa SCAN TO CONNECT, em todos os comprimentos de etiqueta. A linha inferior indica como a leitura estabelece a ligação (Bluetooth, Wi-Fi ou Ethernet, com "PIN" quando o código o inclui) e acrescenta o ID do nó quando couber; o cartão de uma B1 tem o ID do nó numa linha própria, e a etiqueta de 70 mm indica como a leitura liga por baixo do nome curto, com o ID do nó na faixa ao fundo. O botão aparece num telemóvel Android com Bluetooth, para um nó ligado por Bluetooth ou pela rede; uma ligação USB não tem código para partilhar.

> 🔒 **Segurança:** Quando o nó está ligado por Bluetooth e emparelha com um PIN fixo entre 100000 e 999999, o código contém esse PIN, e quem ler a etiqueta pode emparelhar com o nó. Desligue **Incluir o PIN de emparelhamento** na folha de impressão para imprimir apenas o endereço. O PIN nunca é impresso como texto, e a aplicação nunca define nem altera o PIN. Um nó ligado pela rede, ou um que emparelhe com um PIN aleatório ou sem PIN, recebe um código sem PIN.

Para mudar o método de emparelhamento, ou para ligar o Bluetooth num nó que o traz desligado, abra **Definições → Configuração do dispositivo → Bluetooth**. Consulte [Definições — Rádio e utilizador](settings-radio-user). Para mais informações, consulte [Configuração Bluetooth](https://meshtastic.org/docs/configuration/radio/bluetooth) em meshtastic.org.

Use o seletor de transporte — uma linha de botões segmentados por baixo do cartão de ligação — para alternar entre os transportes Bluetooth, Rede e USB (só um está ativo de cada vez):

![Ecrã de ligações com o seletor de transporte a mostrar Bluetooth, Rede e USB](../../assets/screenshots/connections_transport_filters.png)

Em hardware sem Bluetooth LE, o seletor deixa de fora o **Bluetooth**, e em hardware sem anfitrião USB deixa de fora o **USB**. Quando a **Rede** é o único transporte que sobra, o seletor fica oculto.

> 💡 **Dica:** Se o seu nó não aparecer, verifique se não está já ligado a outro telemóvel, ou fora de alcance.

O ecrã indica qualquer coisa do lado da aplicação que esteja a bloquear uma procura, com a solução associada:

| O que vê | O que significa |
|---|---|
| Um cartão a pedir **Dispositivos próximos** | A permissão ainda não foi concedida. **Conceder permissão** pede-a; quando o Android deixar de pedir, o botão passa a **Abrir definições**. |
| **O Bluetooth está desligado** | O adaptador está desativado — o cartão abre as definições de Bluetooth. |
| **A procura Bluetooth também precisa dos serviços de localização** | Apenas Android 11 e anteriores: a permissão está concedida, mas o interruptor de localização do sistema está desligado. |
| Sem cartão, e **Não foram vistos dispositivos Bluetooth** por baixo do cabeçalho | Nada deste lado está a bloquear a procura. O nó está fora de alcance, desligado ou já ligado noutro sítio. |

A explicação fica nesse cartão, e não no controlo de procura: tocar em **Procurar dispositivos Bluetooth** depois de ter recusado uma vez volta a pedir a permissão ao Android diretamente.

### Estado da ligação

O ícone do separador **Ligar** na barra de navegação mostra o estado da ligação pela cor:

| Ícone | Estado | Descrição |
|------|------|-------------|
| 🟢 | Ligado | Ligação ativa ao nó. A etiqueta mostra o transporte em uso: Bluetooth, Wi-Fi ou USB |
| 🟠 | A ligar | A ligar, a carregar a configuração e a lista de nós do nó, ou a voltar a ligar após uma queda, com uma contagem decrescente até à próxima tentativa |
| 🔴 | Desligado | Sem ligação ativa, ou a aplicação deixou de tentar após uma falha. Toque em **Ligar** para tentar de novo |
| 🟡 | Dispositivo em repouso | Um nó com poupança de energia desligou a ligação Bluetooth para dormir. A aplicação espera que ele acorde e volte a ligar-se; não está a falhar |

São estes os quatro estados que a aplicação modela. "Dispositivo em repouso" é normal em configurações de poupança de energia e não exige qualquer ação.

Ao ligar, um indicador de estado mostra o estado atual da ligação — toque em **Parar de ligar** para abandonar a tentativa:

![Estado de ligação](../../assets/screenshots/connections_connecting.png)

A linha de estado indica o passo em curso: a ligar ao rádio e, depois, a carregar a sua configuração e a sua lista de nós. Um passo que dure menos de meio segundo é saltado em vez de piscar no ecrã. Após uma queda, a aplicação faz uma contagem decrescente até à próxima tentativa. **Aguardando para conectar** significa que outra parte da aplicação está a usar a ligação, como uma atualização do firmware por USB; a ligação começa quando isso terminar. Quando uma tentativa falha, uma linha por baixo indica o motivo:

| Mensagem | O que fazer |
|---|---|
| Rádio não encontrado | Ligue o nó e aproxime-se. |
| Não foi possível ligar | Desligue o nó de qualquer outra aplicação ou dispositivo. Caso contrário, aproxime-se, ou esqueça o nó nas definições de Bluetooth e volte a emparelhar. |
| O rádio precisa de emparelhamento | Emparelhe quando o sistema pedir, com o PIN do ecrã do nó, ou com o seu PIN fixo, se tiver um. |
| O rádio recusou a ligação | Normalmente falta um emparelhamento: tente de novo e introduza o PIN quando lho pedirem. |
| Falha no emparelhamento | Verifique o PIN e emparelhe de novo. |
| A ligação caiu | Aproxime-se. A aplicação continua a tentar. |
| O Bluetooth está desligado | Ligue-o. No Android 11 e anteriores, a mensagem também indica os serviços de localização, de que a procura precisa nessas versões. |

O texto de erro da própria plataforma vai para o registo da aplicação, e não para o cartão.

Depois de ligado, o cartão de ligação mostra o nome do nó e a versão do firmware, a intensidade do sinal por Bluetooth e a predefinição do modem LoRa e a região, por exemplo "Longo alcance - rápido · Estados Unidos". Um nó com definições de modem personalizadas mostra **Personalizado** em vez da predefinição. Toque na linha da predefinição para abrir o ecrã LoRa.

Sem nenhum nó escolhido ainda, o cartão de ligação indica **Nenhum dispositivo selecionado**. Um painel sem nada para listar diz isso por baixo do cabeçalho, com uma sugestão:

| Painel | O que mostra |
|---|---|
| Bluetooth | **Não foram vistos dispositivos Bluetooth**, e "Certifique-se de que está ao alcance do dispositivo." Inicie uma procura a partir do cabeçalho. |
| Rede | **Não foram vistos dispositivos de rede**, e "Certifique-se de que está ligado à mesma rede que o dispositivo." Mostrado apenas enquanto nada tiver sido encontrado e **Dispositivos de rede recentes** estiver vazio. **Adicionar dispositivo manualmente…** continua por baixo. |
| USB | **Não foram detetados dispositivos USB**, e "Ligue um dispositivo com um cabo de dados USB para usar a porta série." No navegador, **Nenhum dispositivo série adicionado**, a indicar **Adicionar dispositivo série…**. |

### Resolução de problemas Bluetooth

- **Nó não encontrado:** Desligue e volte a ligar o Bluetooth. No Android 11 e anteriores, confirme também que os serviços de localização do sistema estão ativos. Essas versões não devolvem resultados de procura sem eles.
- **A procura Bluetooth não conseguiu começar:** Tente de novo e, se o problema se repetir, desligue e ligue o Bluetooth.
- **A ligação cai:** Aproxime-se do nó; verifique se há interferências.
- **Falha no emparelhamento, ou o emparelhamento não foi concluído:** Confirme que a permissão **Dispositivos próximos** está concedida e volte a emparelhar.
- **Emparelhamento rejeitado:** Esqueça o dispositivo nas definições Bluetooth do Android e tente de novo.
- **Não foi possível estabelecer uma ligação estável após várias tentativas:** A aplicação deixou de tentar após três handshakes falhados. Um nó que continua a falhar aqui costuma estar a bloquear ao voltar a ligar. Desligue e volte a ligar a alimentação do nó e, depois, toque nele no separador **Ligar** para iniciar uma tentativa nova.

## USB Serial

As ligações USB são uma alternativa com cabo, útil no computador ou quando o Bluetooth não está disponível.

### Configuração

1. Ligue o seu nó ao telemóvel com um cabo USB de dados. Os cabos só de carregamento não têm linhas de dados, e um nó ligado a um desses cabos nunca aparece na lista.
2. A aplicação pede a permissão USB. Toque em **Permitir**.
3. A ligação é estabelecida automaticamente.

> ℹ️ **Nota:** As ligações USB exigem suporte OTG nos dispositivos Android.

### Resolução de problemas USB

- **Permissão USB recusada:** Desligue o nó e volte a ligá-lo. O Android volta a perguntar ao reconectar.
- **Nenhum nó na lista:** Verifique se o cabo transporta dados e não apenas energia, e se o telemóvel suporta OTG.

## TCP/IP (Rede)

Alguns nós da mesh suportam ligação Wi-Fi/Ethernet, permitindo ligações TCP através da sua rede local. Ligue primeiro o nó à rede. Ligue-se a ele por Bluetooth ou USB, abra **Definições → Configuração do dispositivo → Rede** e, em **Opções Wi-Fi**, ative **Wi-Fi ativado** e introduza o **SSID** e a **Palavra-passe**. O ecrã de Rede só aparece para nós cujo hardware suporte Wi-Fi ou Ethernet. Quando o nó tiver um endereço, volte e ligue-se a ele pela rede.

### Ligar pela rede

1. Confirme que o nó está na mesma rede local que o seu telemóvel ou computador.
2. No separador **Ligar**, selecione **Rede** no seletor de transporte.
3. Escolha o nó de uma de duas formas:
   - **Procurar dispositivos de rede**: ative para descobrir automaticamente os nós que se anunciam na rede local (mDNS / `_meshtastic._tcp`). Os dispositivos encontrados aparecem na lista; toque num para ligar.
   - **Adicionar dispositivo manualmente…**: introduza o endereço IP (ou nome de anfitrião) e a porta (predefinida: `4403`), ou um URL `ws://` ou `wss://` para chegar ao nó por WebSocket (abaixo).
4. Os endereços de rede usados anteriormente ficam guardados em **Dispositivos de rede recentes** para reconectar (toque e mantenha para remover um).

### WebSocket

Um nó cujo firmware serve a API WebSocket para telemóvel responde em `/api/v1/ws`. O firmware publicado ainda não a serve. Introduza o endereço como URL, por exemplo `ws://192.168.1.50` ou `wss://meshtastic.local:9443`. O caminho predefinido é `/api/v1/ws`, e a porta vai dentro do URL, por isso o campo da porta não é usado. Os nós usam um certificado autoassinado que a aplicação não confia, por isso, no Android e no computador, ligue com `ws://`.

Se o nó não tiver nada em `/api/v1/ws`, a aplicação indica que o firmware ainda não suporta ligações WebSocket e que deve atualizar o firmware ou ligar-se por TCP. Se recusar a ligação por outro motivo, ou se o endereço tiver outro caminho, a aplicação pede para verificar se o caminho é `/api/v1/ws` e se o firmware do nó tem a API WebSocket. A aplicação recusa um endereço WebSocket na porta `4403`, a API TCP do nó, e um endereço cujo esquema não corresponda à porta: `ws://` nas portas `443` ou `9443`, onde o firmware serve TLS. Endereços que diferem apenas na capitalização do esquema ou do anfitrião, ou numa porta predefinida (`80` para `ws://`, `443` para `wss://`), são o mesmo dispositivo.

A procura na rede usa mDNS, que só funciona quando o telemóvel e o nó estão na mesma sub-rede. Se o telemóvel não estiver de todo ligado ao Wi-Fi, a aplicação avisa que uma procura na rede pode não encontrar nada. No Android 17 e mais recente, a aplicação precisa da **Permissão de rede local** para alcançar um nó na sua própria rede Wi-Fi, e não apenas para o descobrir; por isso, escrever o endereço à mão não contorna uma permissão recusada. Conceda-a a partir do cartão no painel de Rede, ou na secção **Permissões** das **Definições**. Um nó com endereço público, ou acedido por uma VPN, não precisa de permissão.

### Quando usar TCP

- O nó está na mesma rede local
- Testes com um nó simulado
- Ambientes onde o Bluetooth tem problemas de interferência

### Configuração Wi-Fi para mPWRD-OS

**Definições → Configuração Wi-Fi para mPWRD-OS** é uma ferramenta separada e mais restrita. Envia credenciais Wi-Fi por Bluetooth apenas para dispositivos **mPWRD-OS**, usando o protocolo próprio deles. Não configura o Wi-Fi de um nó normal da mesh. Está disponível no Android, no computador e na web.

1. Abra o ecrã e aguarde enquanto a aplicação procura por Bluetooth; depois toque no seu dispositivo na lista. Cada linha mostra o nome do dispositivo e a intensidade do sinal, e o seu endereço Bluetooth quando a plataforma o indica (Android, e computador em Linux). No macOS, iOS e no navegador, a plataforma oculta o endereço, por isso escolha pelo nome. Toque em **Procurar novamente** se o dispositivo não estiver na lista. No navegador, **Escolher dispositivo** abre a lista do próprio navegador.
2. Um link que indique um dispositivo pelo endereço mostra primeiro esse endereço e os botões **Ligar** e **Cancelar**. Compare o endereço com o do dispositivo e toque em **Ligar**. Quando a plataforma não indica endereços, o link não pode ser usado: o ecrã diz isso e você escolhe o dispositivo manualmente.
3. Toque em **Procurar redes** e depois escolha uma rede em **Redes disponíveis**, ou ative **Rede oculta** e escreva o nome em **Nome da rede (SSID)**.
4. Introduza a **Palavra-passe** e toque em **Aplicar**.
Quando o dispositivo se juntar à rede, o ecrã mostra **Dispositivo ligado** com o seu **Endereço IP** (**IP indisponível** quando não o indicou) e um cartão **Concluir configuração do dispositivo** com o início de sessão predefinido e um botão **Abrir cliente SSH**. Inicie sessão por SSH para alterar o nome de utilizador e a palavra-passe predefinidos.

Se a procura indicar **Não foram encontradas redes** ou falhar por completo, aproxime o telemóvel do dispositivo e procure de novo. Se aparecer **Falha ao aplicar a configuração Wi-Fi**, verifique a palavra-passe e tente de novo.

## Depois da primeira ligação

Estar ligado não é o mesmo que conseguir transmitir.

Um nó sai de fábrica sem região LoRa definida, e não transmite até definir uma. Na primeira vez que liga um nó assim, a aplicação abre uma configuração guiada, e o separador **Ligar** mostra um cartão **Definir a sua região** que volta a abri-la. A configuração abre com uma introdução (**Seguinte**, ou **Agora não** para sair) e conduz por quatro escolhas antes de um resumo:

1. **Região.** Pesquise na lista a região onde se encontra. A aplicação sugere a que corresponde às definições de idioma e região; confirme-a ou escolha outra. **Seguinte** fica indisponível até escolher uma região.
2. **Predefinição.** A predefinição do modem define o alcance e a velocidade da mesh, e todos os elementos de uma mesh usam a mesma. **Guardar** escreve a região e a predefinição em conjunto. No firmware anterior à 2.8, o nó reinicia depois de guardar, e a configuração continua quando ele voltar a ligar-se.
3. **Nome.** Introduza os nomes que as outras pessoas veem nas suas listas de nós e nos mapas. No firmware que o oferece, a página tem também uma **Mensagem de estado**. **Guardar** escreve os nomes, e **Ignorar** avança sem guardar. Os operadores com licença saltam esta página.
4. **Mesh próximas.** Num nó com o módulo [Beacon da mesh](discovery#baliza-da-mesh), ative **Ouvir beacons** para receber convites de mesh próximas e, depois, toque em **Entrar** ou **Adicionar canal** numa que tenha ouvido.

A configuração escreve apenas no nó a que está ligado, e apenas enquanto essa ligação se mantiver. Se fechar a configuração, a aplicação não a volta a abrir sozinha para esse nó. Depois de definida a região, o cartão deixa de aparecer. O ecrã **Definições** tem uma linha para o seu próprio nó que diz **Configurar rádio** até a região estar definida e **Editar definições do rádio** depois.

Depois de definida a região, o separador também avisa se o nó só recebe: um cartão **A transmissão está desativada**, com o texto "Este dispositivo pode receber, mas não envia nada por LoRa." Toque nele para abrir o ecrã LoRa e voltar a ativar **Transmissão ativada**. Uma região não definida já impede o nó de transmitir, por isso a aplicação indica primeiro esse motivo e só mostra o cartão de transmissão depois de definir uma região.

Estes cartões aparecem apenas para o nó a que está ligado, quando não está em modo gerido e as suas definições podem ser alteradas.

Para mais informações, consulte [Definições — Rádio e utilizador](settings-radio-user#configuração-lora).

### Modo transparente

Um nó em modo transparente é o rádio de outro programa, como o meshtasticd. Passa tramas LoRa brutas a esse programa e não faz mais nada, por isso mensagens, posições, atualizações de nós e administração remota não funcionam a partir da aplicação.

Quando liga a um nó com o modo transparente ativo, a aplicação mostra um aviso com duas opções:

- **Desligar** limpa o modo transparente e deixa todas as outras definições LoRa como estavam. Isto para qualquer anfitrião que esteja a usar o nó como rádio. A aplicação indica sucesso quando o nó confirma que a definição está desligada. Se o nó continuar a indicar que está ligado, ou não responder, o aviso diz isso e oferece **Tentar novamente**.
- **Manter ligado** fecha o aviso. Um cartão **O modo transparente está ativo** continua no separador **Ligações** durante toda a ligação; toque nele para voltar a abrir o aviso. O aviso também volta a aparecer na próxima vez que ligar ao nó.

Enquanto o modo transparente estiver ativo, o editor de mensagens é substituído por uma linha a dizer que o envio está desativado, e um reenvio ou uma reação são recusados com o mesmo motivo. Uma resposta escrita numa notificação de mensagem também é recusada, e a notificação indica o motivo.

Pode também alterar a definição em **Definições → LoRa**, no cartão **Avançadas**, para o nó a que está ligado. Desligá-la aí é confirmado da mesma forma: o aviso lê a definição de volta e indica o resultado. Ligá-la também é confirmado: a gravação termina quando o nó indica que o modo transparente está ativo. O firmware que não suporta o modo transparente ignora a definição, e a gravação indica-o.

Substituir os canais a partir de uma ligação ou código QR, ou importar um ficheiro de configuração, deixa o modo transparente como está no nó.

## Notificações adaptativas

No Android 16 e mais recente, as **Definições** têm uma linha **Notificações adaptativas** logo acima da secção de informações (ao lado da gestão de notificações da aplicação). Coloca na barra de estado e na notificação de serviço uma única coisa que escolher:

- **Estado da mesh:** tudo sobre o seu nó — a ligação, quantos nós estão online, mensagens por ler, bateria, tempo de atividade, carga do canal e tempo no ar, tráfego (enviado, recebido, mau, duplicado, retransmitido), nível de ruído e a carga do hardware: processador (CPU), RAM, flash, PSRAM e intensidade do sinal Wi-Fi (o que o nó indicar). A barra de estado mostra os nós online, por exemplo `5/12`.
- **Seguir um nó:** a bateria, o sinal, a função, a carga do canal e o tempo no ar, o tráfego e a carga do processador e da memória do nó escolhido (o que esse nó enviou por último), quando foi ouvido pela última vez, os seus saltos e a distância ao seu nó. A barra de estado mostra a bateria dele, ou há quanto tempo foi ouvido quando não indica bateria. Escolha o nó numa lista com os favoritos primeiro, depois os ouvidos mais recentemente, ou pesquise-o pelo nome.

Toque na linha para iniciar uma, mudar para a outra ou parar. Só uma está em execução de cada vez, e fica desligada até a iniciar. Nos detalhes de um nó, **Seguir nas notificações adaptativas** começa a seguir esse nó diretamente.

Enquanto uma está em execução, a linha indica o que mostra e tem um botão **Parar**, e a própria notificação de serviço tem uma ação **Parar notificações adaptativas**. Qualquer uma delas termina e deixa o rádio ligado; a notificação volta ao seu estado habitual de ligação e estatísticas da mesh.

Uma ligação interrompida mantém-na a funcionar e mostra o estado da ligação até o nó voltar. Desligar, mudar de nó, ou apagar ou ignorar o nó seguido, para-a. Se a linha indicar que as notificações adaptativas estão desativadas para a aplicação, o Android mostra-a como uma notificação normal até as permitir nas definições do sistema.

## Comportamento de reconexão

A aplicação volta a ligar-se ao último nó selecionado ao arrancar. Pode mudar de transporte a partir do separador **Ligar** em qualquer altura.

Um nó serve uma ligação WebSocket de cada vez. Quando outra aplicação a toma ("Outra aplicação tomou a ligação WebSocket deste rádio"), ou quando o nó a fecha por causa de uma mensagem demasiado grande, a aplicação não volta a ligar-se sozinha, mesmo quando a rede regressa. Ligue-se de novo a partir do separador **Ligar** para a recuperar.

Para desligar, toque no botão de desligar no separador **Ligar**:

![Desligar do nó](../../assets/screenshots/connections_disconnect.png)

## Mosaico das Definições rápidas

No Android pode adicionar um mosaico **MT_SW_APP** às Definições rápidas: puxe para baixo a cortina de notificações, toque no botão de edição (lápis) e arraste o mosaico para o sítio.

- **Ligado** — o mosaico está ativo e mostra o nome curto do seu nó. Toque nele para desligar, igual ao botão de desligar do separador **Ligar**.
- **A ligar** — o mosaico está ativo e diz "A ligar". Toque nele para cancelar.
- **Desligado** ou **Dispositivo em repouso** — o mosaico está inativo. Toque nele para voltar a ligar ao nó que selecionou por último.
- **Nenhum dispositivo selecionado** — toque no mosaico para abrir o separador **Ligar** e escolher um nó.

Desligar esquece o nó selecionado, por isso, depois de desligar, o mosaico abre o separador **Ligar**. Se o Android não deixar a aplicação voltar a ligar em segundo plano, o mosaico abre a aplicação e a ligação começa a partir daí. Com o telemóvel bloqueado, o mosaico pede-lhe que o desbloqueie primeiro.

## Ligações no computador

No computador (Linux/macOS/Windows), a aplicação suporta:
- **Bluetooth (BLE)** — através da biblioteca Kable; funciona no macOS, Linux e Windows
- **USB Serial** — método principal de ligação por cabo
- **TCP/IP** — para nós ligados à rede, ou [WebSocket](#websocket) com um URL `ws://`

Consulte [Aplicação de computador](desktop) para detalhes específicos de cada plataforma e os atalhos de teclado.

## Ligações na web

A aplicação web liga-se a um rádio através das APIs Bluetooth e série do próprio navegador, e por [WebSocket](#websocket) na rede; por isso, o que oferece depende do navegador:

| Transporte | Funciona em |
|---|---|
| Bluetooth | Chrome, Edge e Opera em Windows, macOS, ChromeOS e Android. No Chrome em Linux é preciso `chrome://flags/#enable-experimental-web-platform-features`. |
| USB série | Chrome, Edge e Opera num computador. |
| Rede | Todos os navegadores, para um nó que sirva a API WebSocket para telemóvel. Um navegador não consegue abrir a ligação TCP na porta `4403`. |

O seletor mostra apenas os transportes que este navegador tem, e um cartão indica o que falta e quais os navegadores que o têm. O Firefox e o Safari não têm Bluetooth nem série, por isso oferecem apenas **Rede**.

- **Bluetooth:** **Procurar dispositivos Bluetooth** abre o seletor de dispositivos do navegador. Escolher um nó aí é a seleção, e a aplicação liga de imediato. Um nó que precise de emparelhamento faz o sistema pedir o PIN, o do ecrã do nó ou o seu PIN fixo.
- **USB série:** o navegador lista apenas as portas que permitiu a este site usar, por isso um nó ligado não aparece sozinho. **Adicionar dispositivo série…** abre o seletor de portas do navegador, filtrado para os chips e placas USB série usados pelos nós da mesh, e liga-se à porta que escolher. **Mostrar todas as portas série…** abre-o sem filtro. Uma placa conhecida aparece pelo nome, como RAK4631, e as outras portas pelo chip ou ID USB.
- **Rede:** **Adicionar dispositivo manualmente…** aceita um URL `ws://` ou `wss://`, ou apenas um anfitrião. Um anfitrião simples na porta `443` ou `9443`, onde o firmware serve TLS, liga com `wss://`, e na porta `80` com `ws://`; em qualquer outra porta usa `wss://` quando a própria página foi aberta por `https://`, e `ws://` caso contrário. No meshtasticd, use a porta `9443`: o seu `HTTPPort` simples só escuta no próprio nó, a menos que `HTTPBindAll` esteja definido. Um endereço IPv6 vai entre parênteses retos, como `[fd00::1]`. Não há procura de rede num navegador. Um endereço `wss://` exige que primeiro aceite o certificado do nó: abra `https://` e o endereço e a porta do nó num separador, por exemplo `https://192.168.1.50:9443`, e aceite o aviso. O Chrome pede permissão para acesso à rede local na primeira vez que uma página aberta por `https://` alcança um nó; alguns navegadores bloqueiam um endereço `ws://` a partir dessa página, por isso use `wss://` nesse caso. O navegador não diz à página porque falhou um WebSocket, por isso a mensagem da aplicação indica o que verificar para o endereço que tentou.

## Temas relacionados

- [Primeiros passos](onboarding) — configuração do primeiro arranque e permissões
- [Definições — Rádio e utilizador](settings-radio-user) — Bluetooth, região e configuração de rede
- [Mensagens e canais](messages-and-channels) — envie a sua primeira mensagem depois de ligar o nó
- [Nós](nodes) — veja quem mais está na sua mesh
- [Aplicação de computador](desktop) — detalhes de ligação específicos do computador
- [Dispositivos suportados](https://meshtastic.org/docs/hardware/devices) — lista completa dos nós compatíveis em meshtastic.org
