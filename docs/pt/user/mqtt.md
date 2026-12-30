---
title: MQTT
parent: Manual do Utilizador
nav_order: 11
last_updated: 2026-12-26
description: Ligue a sua rede à Internet — configuração do broker MQTT, camadas de encriptação e envio para o mapa.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

O MQTT liga a sua rede mesh à Internet, permitindo comunicação para além do alcance do rádio.

## Visão geral

O módulo MQTT liga o seu nó a um broker MQTT, permitindo:
- Que as mensagens cheguem a nós em redes mesh físicas diferentes através da Internet
- A integração com sistemas de automação doméstica e de monitorização
- Publicar as posições dos nós no mapa público da rede
- Circuitos de dados à medida para registo e alertas

## Como funciona

```text
[O seu nó] → Rádio → [Nó de ligação com Wi-Fi] → Broker MQTT → [Ligação remota] → Rádio → [Nó remoto]
```

Um nó de ligação com acesso à Internet (Wi-Fi ou Ethernet) publica as mensagens da rede num tópico MQTT. As ligações remotas que estejam subscritas ao mesmo tópico injetam essas mensagens nas suas redes locais.

## Configuração

### Ativar o MQTT

1. Vá a **Definições → Configuração do módulo → MQTT**.
2. Ligue **MQTT ativado**.
3. Configure a ligação ao broker:

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| **Endereço** | Nome de anfitrião do broker MQTT. Vazio significa o broker público | mqtt.meshtastic.org |
| **Nome de utilizador** | Autenticação no broker | meshdev |
| **Palavra-passe** | Autenticação no broker | large4cats |
| **Encriptação ativada** | Os pacotes publicados continuam encriptados com a chave do canal | Ativada |
| **Saída em JSON ativada** | Mostrada apenas para um nó com firmware anterior à versão 2.8, ou enquanto a definição estiver ainda ligada. Veja [Formatos das mensagens](#formatos-das-mensagens) | Desativada |
| **TLS ativado** | Ligação segura ao broker | Desativado |
| **Tópico raiz** | Tópico base das mensagens. São aceites letras de qualquer escrita. Um campo vazio usa a predefinição do firmware | `msh`, que o nó reescreve para `msh/<REGIÃO>` quando define uma região enquanto usa o broker público |
| **Proxy de cliente MQTT** | Encaminha o MQTT através da aplicação ligada | Desativado |
| **Envio para o mapa** | Envia a posição para o mapa público | Desativado |

Uma raiz que o nó rejeitaria torna o campo vermelho e bloqueia **Guardar**: espaços ou caracteres de controlo, `+` ou `#`, uma barra final, duas barras seguidas, ou um último segmento `2`. O campo aceita no máximo 31 bytes (æ, ø e å contam como dois) e ignora o que for escrito além disso.

### Estado da ligação e teste da ligação

No topo do ecrã de definições do MQTT aparece o estado do retransmissor que esta aplicação executa:
**Ligado**, **A ligar…**, **A religar…**, **Desligado** ou **Inativo**. Aparece **Inativo** sempre que a aplicação não está a retransmitir, o que inclui o caso normal de um nó que chega ao broker pela sua própria Wi-Fi ou Ethernet. A ligação própria do nó ao broker não é mostrada aqui.

Quando o broker aceita a ligação mas recusa uma subscrição, o estado indica os tópicos recusados e o motivo dado pelo broker: *Ligado, mas o broker recusou todos os tópicos* quando nada foi concedido, ou *Ligado, mas o broker recusou* seguido dos tópicos quando só alguns foram recusados. A causa habitual é a lista de controlo de acessos do broker.

**Testar ligação** verifica o broker antes de gravar as definições no nó, e distingue os tipos de falha: o nome de anfitrião não resolve, a ligação TCP é recusada, o TLS falha, a tentativa excede o tempo, ou o broker rejeita as suas credenciais, com o motivo indicado.

No computador, um broker cujo certificado vem de uma autoridade de certificação privada funciona depois de o sistema operativo confiar nessa autoridade. Reinicie a aplicação depois de a adicionar.

Na aplicação web, o navegador só alcança um broker através de WebSocket. Com um endereço simples do broker, incluindo o `mqtt.meshtastic.org` predefinido, **Testar ligação** e **Encontrar tópicos perto de si** param com a mensagem "Um navegador só alcança o MQTT através de WebSocket. Defina o endereço do broker como o seu URL wss://.", e o mesmo acontece com o estado quando o **Proxy de cliente MQTT** faz a retransmissão pela aplicação; sem ele, o estado fica **Inativo**. Isto aplica-se apenas ao que a própria aplicação liga; a ligação do nó ao broker pela sua Wi-Fi não é afetada.

### Encontrar tópicos perto de si

O tópico da região (`msh/US`) transporta todas as ligações de uma região. **Encontrar tópicos perto de si**, por baixo do campo do tópico raiz, fica a escutar o broker durante um minuto e lista as raízes mais específicas em uso à sua volta, com o número de nós ouvidos em cada uma.

- **Perto de si** lista a região, depois o país quando o broker o mostra em uso (`msh/EU_868/DE`), depois o seu estado ou província e a sua cidade, com nome obtido a partir da posição do nó ou, se não houver, da localização do telemóvel ou do computador que usa. Os nomes dos lugares vêm do geocodificador desse dispositivo quando existe (Android), o qual os pode procurar em linha; a própria localização nunca chega ao broker. As raízes comunitárias cujos nomes não dizem onde ficam (`msh/US/DMV`) aparecem quando servem a sua área, a partir de um diretório que a aplicação atualiza a partir da API do Meshtastic.
- **Tópicos ativos** lista todas as outras raízes ouvidas. As raízes do seu estado ou cidade aparecem primeiro, depois as dos estados vizinhos, e depois as restantes.
- **Tópico personalizado** aceita qualquer raiz que o nó aceite: até 31 bytes (letras como æ, ø e å ocupam dois), sem barra final, sem `+` nem `#`. As sugestões mantêm as letras próprias do seu lugar, por isso uma raiz como `msh/EU_868/NO/Østlandet` é oferecida e guardada tal como está escrita.

O localizador só subscreve e não publica nada. Escolher um tópico preenche o campo do tópico raiz, e nada chega ao nó até guardar. Precisa de a região LoRa estar definida. Sem localização, ou no computador, lista ainda a região e todas as raízes que ouvir.

### O proxy MQTT nesta aplicação

Se o seu nó não tiver acesso à Internet, pode usar a aplicação como ligação MQTT. Ligue **MQTT ativado** e **Proxy de cliente MQTT** na configuração do módulo. A aplicação passa então o tráfego MQTT entre o nó e o broker, através da ligação à Internet do seu telemóvel ou computador.

O interruptor **Proxy MQTT nesta aplicação**, no topo do ecrã de definições do MQTT, mostra se este retransmissor está em execução e permite cortá-lo (ou reiniciá-lo) de imediato, sem editar e voltar a guardar a configuração MQTT do nó. Um tópico raiz com `+` ou `#` para o retransmissor com **MQTT parado: o tópico raiz contém + ou #. Remova-o nas definições do MQTT.** Remova o carácter, guarde as definições do MQTT e volte a ligar o retransmissor quando o nó se religar.

No Android, a app mantém o telemóvel acordado enquanto o retransmissor está ligado ao broker, para que as mensagens continuem a ser reencaminhadas com o ecrã desligado. Isto gasta mais bateria. Desative o interruptor quando não precisar do retransmissor.

### Broker público predefinido

A comunidade mantém um broker público em `mqtt.meshtastic.org`. Destina-se a uso geral e a testes.

Quando esta aplicação retransmite o MQTT para o nó, as ligações a esse broker usam sempre TLS na porta 8883, mesmo que **TLS ativado** esteja desligado. Esta ativação é da própria aplicação, e o interruptor diz isso. Um nó que chega ao broker pela sua própria Wi-Fi ou Ethernet não força nada: usa **TLS ativado** tal como está guardado, por isso ligue-o você próprio, ou o nó liga-se sem encriptação na porta 1883. Para qualquer outro broker, o interruptor decide nos dois casos. Uma porta escrita no endereço, como em `broker.example.com:8884`, é mantida; sem ela, o TLS usa a porta 8883 e as ligações simples usam a 1883.

> 🔒 **Privacidade:** As mensagens no broker público podem ser lidas por qualquer pessoa subscrita. Use sempre a encriptação dos canais para comunicações privadas.

### Broker privado

Para mais privacidade e controlo, pode executar o seu próprio broker MQTT:
- Mosquitto (leve, de código aberto)
- HiveMQ
- EMQX

Configure o seu nó para apontar para o seu broker privado, com as credenciais adequadas.

## Envio para o mapa

Quando o **Envio para o mapa** está ligado, o seu nó publica periodicamente um relatório de mapa no broker. O relatório segue sem encriptação, quaisquer que sejam as chaves dos seus canais, e inclui o identificador do seu nó, os nomes longo e curto, a localização aproximada, o modelo do equipamento, a função, a versão do firmware, a região LoRa, a predefinição do modem e o nome do canal principal.

Ao ligar esta opção abre-se um cartão de consentimento. Ligue **Concordo.** e escolha um **Intervalo de envio para o mapa** de uma hora ou mais — o ecrã não guarda enquanto não o fizer. Um cursor, sem rótulo próprio, define a precisão da posição entre 12 e 15, e a aplicação mostra a precisão resultante como uma distância ±, para que possa publicar uma localização aproximada em vez de uma exata.

Os relatórios aparecem em [meshmap.net](https://meshmap.net) e em serviços de mapas comunitários semelhantes.

> 🔒 **Privacidade:** Um relatório de mapa pode ser lido por qualquer pessoa subscrita ao broker. Deixe o **Envio para o mapa** desligado se não quiser publicar a sua localização aproximada.

## Envio e receção

| Sentido | Descrição |
|-----------|-------------|
| **Envio** | Mensagens da rede → broker MQTT |
| **Receção** | Mensagens do broker MQTT → rede |

O envio e a receção são definições por canal, não definições do módulo MQTT. Abra **Definições → Canais**, toque no canal e use **Envio MQTT ativado** e **Receção MQTT ativada**. Cada canal que quiser ligar para fora precisa do envio ligado, e cada canal em que quiser injetar tráfego MQTT precisa da receção ligada.

## Formatos das mensagens

Os nós de ligação publicam pacotes como protobufs binários da rede no tópico `/2/e/`, que é o que a ligação entre nós da rede usa.

O firmware 2.7 e anterior pode também publicar JSON legível no tópico `/2/json/`, para consumidores fora da rede, como painéis e automação doméstica, quando `json_enabled` está ligado. O firmware 2.8 retirou o suporte a JSON e ignora o campo. A aplicação mostra **Saída em JSON ativada** apenas para um nó com firmware mais antigo, ou enquanto a definição estiver ligada; e, quando está ligada, o proxy MQTT da própria aplicação também subscreve o tópico `/2/json/` e descodifica esses dados.

## Encriptação e privacidade

O modelo de encriptação por camadas:

1. **A encriptação do canal** acontece na rede mesh *antes* do MQTT. Se o seu canal tiver uma PSK, a carga MQTT já vem encriptada — o broker e quaisquer subscritores só veem o texto cifrado.
2. **Encriptação ativada** (a definição do módulo) decide qual cópia do pacote o nó de ligação publica — não é uma camada extra. Se a deixar ligada, o broker recebe o pacote ainda encriptado com a sua chave de canal. Se a desligar, o nó de ligação publica o pacote desencriptado, e qualquer subscritor do tópico lê as suas mensagens em texto simples. Desligue-a apenas quando for dono do broker e quiser cargas em texto simples para um painel.
3. **TLS** encripta a ligação TCP ao próprio broker, impedindo a escuta na rede.

> 🔒 **Segurança:** O canal público predefinido tem uma chave bem conhecida. As mensagens do canal predefinido enviadas por MQTT ficam, na prática, **sem encriptação** — qualquer pessoa as pode decifrar. Use sempre uma PSK própria para comunicações privadas.

## Boas práticas

- Use encriptação ao nível do canal (PSK) nos canais que ligam ao MQTT
- Não ative o MQTT num nó sem acesso próprio à Internet, a não ser que o **Proxy de cliente MQTT** esteja ligado (o nó põe em fila as mensagens que não consegue enviar e desperdiça memória)
- Use um broker privado em instalações sensíveis
- Tenha cuidado com o tempo de antena ao receber mensagens de tópicos MQTT movimentados — cada mensagem recebida consome tempo de antena na sua rede local
- Considere ativar apenas o envio se só quiser acompanhar a sua rede à distância, sem injetar mensagens de volta

## Resolução de problemas

### O MQTT não liga

- **Verifique o Wi-Fi** — o nó de ligação tem de ter uma ligação ativa à Internet (Wi-Fi ou Ethernet). O MQTT não funciona pela própria ligação de rádio LoRa.
- **Confirme as credenciais** — com credenciais erradas, a maioria dos brokers falha em silêncio — verifique se há espaços no fim.
- **Firewall** — as portas 1883 (MQTT) ou 8883 (MQTT sobre TLS) têm de estar acessíveis. Algumas redes só permitem tráfego web (portas 80 e 443).
- **Resolução DNS** — se usar um nome de anfitrião de broker próprio, confirme que o nó o consegue resolver. Experimente diretamente o endereço IP do broker.

### As mensagens não são ligadas

- **Verifique as definições de envio e receção** — se só o envio estiver ativo, as mensagens vão da rede para o MQTT mas não voltam. Ative a receção no nó de ligação de destino.
- **Canal diferente** — ambos os nós de ligação têm de partilhar o mesmo canal com a mesma PSK. Uma diferença faz com que as mensagens sejam cifradas com chaves distintas e apareçam como lixo.
- **Tópico diferente** — ambos os nós de ligação têm de usar exatamente o mesmo tópico raiz. No broker público, definir uma região reescreve uma raiz predefinida para `msh/<REGIÃO>` (por exemplo `msh/US`), por isso os nós de ligação de regiões diferentes não se encontram até dar a ambos a mesma raiz explícita. O firmware 2.8.0 e anteriores reescrevem também uma raiz que comece por `msh` num broker privado.
- **Ignorar MQTT ativo** — numa região com limite de ciclo de serviço, o nó liga **Ignorar MQTT** (configuração LoRa, **Avançadas**) quando define a região, e depois deixa cair todos os pacotes que chegaram por MQTT. Desligue-o nos nós recetores, e não só no nó de ligação.
- **OK para MQTT desligado** — num broker público, um nó de ligação só envia para o MQTT os pacotes de outros nós quando o nó emissor tem **OK para MQTT** (configuração LoRa, **Avançadas**) ligado. O seu próprio tráfego liga-se sempre; o dos seus vizinhos não, até eles o autorizarem.

## Tópicos relacionados

- [Definições — Módulos e administração](settings-module-admin) — referência da configuração do módulo MQTT
- [Mensagens e canais](messages-and-channels) — encriptação dos canais e configuração da PSK
- [Guia de integração MQTT](https://meshtastic.org/docs/software/integrations/mqtt) — documentação detalhada do MQTT em meshtastic.org
