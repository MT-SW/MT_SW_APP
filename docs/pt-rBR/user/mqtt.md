---
title: MQTT
parent: Guia do usuário
nav_order: 11
last_updated: 2026-12-26
description: Conecte sua malha à internet — configuração do broker MQTT, camadas de criptografia e relatórios de mapa.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

O MQTT conecta a sua malha de rede à internet, permitindo comunicação além do alcance do rádio.

## Visão geral

O módulo MQTT conecta o seu nó a um broker MQTT, permitindo:
- Que mensagens cheguem a nós em malhas físicas diferentes pela internet
- Integração com sistemas de automação residencial e monitoramento
- Publicação de posições dos nós no mapa público da malha
- Pipelines de dados personalizados para registro e alertas

## Como funciona

```text
[Seu nó] → Rádio → [Nó gateway com Wi-Fi] → Broker MQTT → [Gateway remoto] → Rádio → [Nó remoto]
```

Um nó gateway com acesso à internet (Wi-Fi ou Ethernet) publica as mensagens da malha em um tópico MQTT. Gateways remotos inscritos no mesmo tópico injetam essas mensagens na malha local deles.

## Configuração

### Ativar o MQTT

1. Vá em **Configurações → Configuração de módulos → MQTT**.
2. Ative **MQTT ativado**.
3. Configure a conexão com o broker:

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| **Endereço** | Nome de host do broker MQTT. Vazio significa o broker público | mqtt.meshtastic.org |
| **Usuário** | Autenticação no broker | meshdev |
| **Senha** | Autenticação no broker | large4cats |
| **Criptografia ativada** | Os pacotes publicados continuam criptografados com a chave do canal | Ativada |
| **Saída em JSON ativada** | Mostrada apenas para um nó com firmware anterior à versão 2.8, ou enquanto a configuração ainda estiver ligada. Veja [Formatos de mensagem](#formatos-de-mensagem) | Desativada |
| **TLS ativado** | Conexão segura com o broker | Desativado |
| **Tópico raiz** | Tópico base das mensagens. Letras de qualquer alfabeto são aceitas. Um campo vazio usa o padrão do firmware | `msh`, que o nó reescreve como `msh/<REGIÃO>` quando você define uma região enquanto ele usa o broker público |
| **Proxy de cliente MQTT** | Retransmite o MQTT pelo aplicativo conectado | Desativado |
| **Relatório de mapa** | Informa a posição ao mapa público | Desativado |

Uma raiz que o nó rejeitaria deixa o campo vermelho e bloqueia **Salvar**: espaços ou caracteres de controle, `+` ou `#`, uma barra final, duas barras seguidas, ou um último segmento `2`. O campo aceita no máximo 31 bytes (æ, ø e å contam como dois) e ignora o que for digitado além disso.

### Estado da conexão e teste de conexão

No topo da tela de configurações do MQTT aparece o estado do relay que este aplicativo executa: **Conectado**, **Conectando…**, **Reconectando…**, **Desconectado** ou **Inativo**. Ele mostra **Inativo** sempre que o aplicativo não está retransmitindo, o que inclui o caso normal de um nó que alcança o broker pelo próprio Wi-Fi ou Ethernet. A conexão do próprio nó com o broker não é informada aqui.

Quando o broker aceita a conexão mas recusa uma inscrição, o estado informa os tópicos recusados e o motivo do broker: *Conectado, mas o broker recusou todos os tópicos* quando nada foi concedido, ou *Conectado, mas o broker recusou* seguido dos tópicos quando apenas alguns foram. A causa mais comum é a lista de controle de acesso do broker.

**Testar conexão** verifica o broker antes de você gravar as configurações no nó, e distingue os tipos de falha: o nome do host não resolve, a conexão TCP é recusada, o TLS falha, a tentativa expira, ou o broker rejeita suas credenciais com um motivo.

No computador, um broker cujo certificado vem de uma autoridade certificadora privada funciona quando essa autoridade é confiável para o sistema operacional. Reinicie o aplicativo depois de adicionar a autoridade.

No aplicativo web, o navegador só alcança um broker por WebSocket. Com um endereço de broker simples, incluindo o padrão `mqtt.meshtastic.org`, **Testar conexão** e **Encontrar tópicos perto de você** param com a mensagem "Um navegador só alcança MQTT por WebSocket. Defina o endereço do broker como sua URL wss://.", e o mesmo acontece com o estado quando o **Proxy de cliente MQTT** faz o aplicativo retransmitir; sem ele, o estado continua **Inativo**. Isso vale somente para o que o próprio aplicativo conecta; a conexão de um nó pelo próprio Wi-Fi ou Ethernet não é afetada.

### Encontrar tópicos perto de você

O tópico da região (`msh/US`) transporta todos os gateways da região. **Encontrar tópicos perto de você**, abaixo do campo de tópico raiz, escuta o broker por um minuto e lista as raízes mais estreitas em uso ao seu redor, com o número de nós ouvidos em cada uma.

- **Perto de você** lista a região, depois o país quando o broker mostra que ele está em uso (`msh/EU_868/DE`), depois o seu estado ou província e cidade, com nome obtido da posição do nó ou, na falta dela, da localização do celular ou do computador que você usa. Os nomes dos lugares vêm do geocodificador desse aparelho quando ele tem um (Android), que pode consultá-los online; a própria localização nunca chega ao broker. Raízes de comunidades cujo nome não diz onde ficam (`msh/US/DMV`) aparecem quando atendem a sua área, a partir de um diretório que o aplicativo atualiza pela API da Meshtastic.
- **Tópicos ativos** lista todas as outras raízes ouvidas. Raízes do seu estado ou cidade vêm primeiro, depois as de estados vizinhos, depois as demais.
- **Tópico personalizado** aceita qualquer raiz que o nó aceite: até 31 bytes (letras como æ, ø e å ocupam dois), sem barra final, sem `+` nem `#`. As sugestões mantêm as letras do seu próprio lugar, então uma raiz como `msh/EU_868/NO/Østlandet` é oferecida e salva exatamente como escrita.

O localizador apenas se inscreve e não publica nada. Escolher um tópico preenche o campo de tópico raiz, e nada chega ao nó até você salvar. Ele precisa de a região LoRa estar definida. Sem localização, ou no computador, ele ainda lista a região e todas as raízes que ouve.

### Proxy MQTT neste aplicativo

Se o seu nó não tem acesso próprio à internet, ele pode usar o aplicativo como gateway MQTT. Ative **MQTT ativado** e **Proxy de cliente MQTT** na configuração do módulo. O aplicativo então retransmite o tráfego MQTT entre o nó e o broker pela conexão de internet do seu celular ou computador.

A chave **Proxy MQTT neste aplicativo**, no topo da tela de configurações do MQTT, mostra se este relay está em execução e permite cortá-lo (ou reiniciá-lo) imediatamente, sem editar e salvar de novo a configuração MQTT do nó. Um tópico raiz com `+` ou `#` interrompe o relay, com a mensagem **MQTT parado: o tópico raiz contém + ou #. Remova-o nas configurações de MQTT.** Remova o caractere, salve as configurações de MQTT e ligue o relay de novo quando o nó reconectar.

No Android, o app mantém o celular acordado enquanto o relay está conectado ao broker, para que as mensagens continuem sendo repassadas com a tela desligada. Isso consome mais bateria. Desligue a chave quando não precisar do relay.

### Broker público padrão

A comunidade mantém um broker público em `mqtt.meshtastic.org`. Ele se destina a uso geral e a testes.

Quando este aplicativo retransmite MQTT para o nó, as conexões com esse broker sempre usam TLS na porta 8883, mesmo que **TLS ativado** esteja desligado. Essa elevação é do próprio aplicativo, e a chave informa isso. Um nó que alcança o broker pelo próprio Wi-Fi ou Ethernet não força nada: ele usa **TLS ativado** como está salvo, então ligue-o você mesmo ou o nó conectará sem criptografia na porta 1883. Para qualquer outro broker, a chave decide nos dois casos. Uma porta escrita no endereço, como em `broker.example.com:8884`, é mantida; sem ela, o TLS usa a porta 8883 e as conexões simples usam a 1883.

> 🔒 **Privacidade:** As mensagens no broker público podem ser lidas por qualquer pessoa inscrita. Use sempre a criptografia de canal para comunicações privadas.

### Broker privado

Para mais privacidade e controle, você pode executar o seu próprio broker MQTT:
- Mosquitto (leve, código aberto)
- HiveMQ
- EMQX

Configure o seu nó para apontar para o seu broker privado, com as credenciais adequadas.

## Relatório de mapa

Quando o **Relatório de mapa** está ligado, o seu nó publica periodicamente um relatório de mapa no broker. O relatório sai sem criptografia, independentemente das chaves que os seus canais usam, e traz o id do nó, os nomes longo e curto, a localização aproximada, o modelo do hardware, a função, a versão do firmware, a região LoRa, a predefinição do modem e o nome do canal principal.

Ao ligá-lo, aparece um cartão de consentimento. Ligue **Concordo.** e escolha um **Intervalo de publicação no mapa** de uma hora ou mais — a tela não salva até que você faça isso. Um controle deslizante, sem rótulo próprio, define a precisão da posição de 12 a 15, e o aplicativo mostra a precisão resultante como uma distância ±, para que você publique uma localização aproximada em vez de exata.

Os relatórios aparecem em [meshmap.net](https://meshmap.net) e em serviços comunitários de mapa semelhantes.

> 🔒 **Privacidade:** Um relatório de mapa pode ser lido por qualquer pessoa inscrita no broker. Deixe o **Relatório de mapa** desligado se você não quer que a sua localização aproximada seja publicada.

## Envio e recebimento

| Direção | Descrição |
|-----------|-------------|
| **Envio** | Mensagens da malha → broker MQTT |
| **Recebimento** | Mensagens do broker MQTT → malha |

O envio e o recebimento são configurações por canal, não configurações do módulo MQTT. Abra **Configurações → Canais**, toque no canal e use **Envio MQTT ativado** e **Recebimento MQTT ativado**. Todo canal que você quer levar para fora precisa do envio ligado, e todo canal no qual você quer injetar tráfego MQTT precisa do recebimento ligado.

## Formatos de mensagem

Os gateways publicam pacotes como protobufs binários da malha no tópico `/2/e/`, que é o que a ponte entre nós da malha usa.

O firmware 2.7 e anteriores também pode publicar JSON legível no tópico `/2/json/`, para consumidores fora da malha, como painéis e automação residencial, quando `json_enabled` está ligado. O firmware 2.8 removeu o suporte a JSON e ignora o campo. O aplicativo mostra **Saída em JSON ativada** somente para um nó com firmware mais antigo, ou enquanto a configuração ainda está ligada; e, enquanto estiver ligada, o proxy MQTT do aplicativo também se inscreve no tópico `/2/json/` e decodifica esses pacotes.

## Criptografia e privacidade

Entenda o modelo de criptografia em camadas:

1. **A criptografia do canal** acontece na malha, *antes* do MQTT. Se o seu canal tem uma PSK, a carga MQTT já está criptografada — o broker e qualquer assinante veem apenas o texto cifrado.
2. **Criptografia ativada** (a configuração do módulo) decide qual cópia do pacote o gateway publica — não é uma camada extra. Com ela ligada, o broker recebe o pacote ainda criptografado com a chave do seu canal. Desligada, o gateway publica o pacote descriptografado, e qualquer um inscrito no tópico lê as suas mensagens em texto claro. Desligue-a somente quando você for dono do broker e quiser cargas em texto simples para um painel.
3. **TLS** criptografa a conexão TCP com o próprio broker, impedindo a espionagem na rede.

> 🔒 **Segurança:** O canal público padrão tem uma chave bem conhecida. As mensagens do canal padrão enviadas por MQTT são, na prática, **sem criptografia** — qualquer pessoa pode decodificá-las. Use sempre uma PSK personalizada para comunicações privadas.

## Boas práticas

- Use criptografia no nível de canal (PSK) nos canais que fazem ponte com o MQTT
- Não ative o MQTT em um nó sem acesso próprio à internet, a menos que o **Proxy de cliente MQTT** esteja ligado (o nó enfileira mensagens que não consegue enviar e desperdiça memória)
- Use um broker privado em implantações sensíveis
- Cuidado com o tempo no ar ao receber mensagens do MQTT: cada mensagem recebida consome tempo no ar da sua malha local
- Considere ativar somente envio se você quer apenas monitorar a sua malha à distância, sem injetar mensagens de volta

## Solução de problemas

### MQTT não conecta

- **Verifique o Wi-Fi** — o nó gateway precisa de uma conexão ativa com a internet (Wi-Fi ou Ethernet). O MQTT não funciona pelo próprio enlace de rádio LoRa.
- **Confirme as credenciais** — com credenciais incorretas, a maioria dos brokers falha em silêncio — confira se há espaços no fim.
- **Firewall** — as portas 1883 (MQTT) ou 8883 (MQTT sobre TLS) precisam estar acessíveis. Algumas redes permitem apenas tráfego web (portas 80 e 443).
- **Resolução DNS** — se usar um nome de host de broker personalizado, verifique se o nó consegue resolvê-lo. Tente o endereço IP do broker diretamente.

### Mensagens não fazem a ponte

- **Verifique as configurações de envio/recebimento** — se apenas o envio estiver ligado, as mensagens vão da malha para o MQTT, mas não voltam. Ligue o recebimento no gateway receptor.
- **Canal diferente** — os dois gateways precisam compartilhar o mesmo canal com a mesma PSK. Uma diferença faz com que as mensagens sejam cifradas com chaves diferentes e apareçam como lixo.
- **Tópico diferente** — os dois gateways precisam usar exatamente a mesma raiz de tópico. No broker público, definir uma região reescreve a raiz padrão como `msh/<REGIÃO>` (por exemplo `msh/US`), então gateways de regiões diferentes não se encontram até você dar às duas a mesma raiz explícita. O firmware 2.8.0 e anteriores também reescrevem uma raiz que começa com `msh` em um broker privado.
- **Ignorar MQTT ligado** — em uma região com limite de ciclo de trabalho, o nó liga **Ignorar MQTT** (configuração LoRa, **Avançado**) quando você define a região, e então descarta todo pacote que chegou a ele por MQTT. Desligue-o nos nós receptores, não só no gateway.
- **OK para MQTT desligado** — em um broker público, um gateway envia para o MQTT os pacotes de outros nós somente quando o nó remetente tem **OK para MQTT** (configuração LoRa, **Avançado**) ligado. O seu próprio tráfego faz a ponte de qualquer forma; o dos seus vizinhos não, até que eles optem por isso.

## Tópicos relacionados

- [Configurações — Módulos e administração](settings-module-admin) — referência de configuração do módulo MQTT
- [Mensagens e canais](messages-and-channels) — criptografia de canal e configuração de PSK
- [Guia de integração MQTT](https://meshtastic.org/docs/software/integrations/mqtt) — documentação detalhada de MQTT em meshtastic.org
