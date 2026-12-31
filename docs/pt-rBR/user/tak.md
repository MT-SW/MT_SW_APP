---
title: Integração com TAK
parent: Guia do usuário
nav_order: 10
last_updated: 2026-11-15
description: Interoperabilidade com ATAK e WinTAK — compartilhamento de posição CoT, funções TAK e configuração do plugin.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# Integração com TAK

O MT_SW se integra ao ecossistema Team Awareness Kit (TAK), permitindo a interoperabilidade entre os nós da mesh e aplicativos TAK como o ATAK e o WinTAK.

## Visão geral

O módulo TAK permite que os nós da mesh:
- Compartilhem dados de posição no formato CoT (Cursor on Target), compatível com o TAK
- Apareçam como membros da equipe nos mapas do TAK
- Recebam mensagens PLI (Position Location Information) do TAK

## Configuração

### Pré-requisitos

- ATAK (Android Team Awareness Kit), iTAK ou WinTAK instalado
- A **Função do dispositivo** (Configuração do dispositivo) do seu nó definida como **TAK** ou **TAK Tracker** — é isso que faz o módulo TAK
  aparecer na Configuração de módulos
- Firmware 2.8.0 ou mais recente no nó. Firmwares anteriores aceitam a gravação da configuração TAK, mas nunca a armazenam; por isso, o
  aplicativo esconde a entrada do módulo TAK abaixo dessa versão, mesmo com a função configurada corretamente.
  Veja [Atualizações de firmware](firmware)

> ⚠️ **Aviso:** o **antigo plugin do ATAK** não faz mais parte deste caminho e não funciona mais. Ele fazia a ponte pela API AIDL entre
> processos, que foi removida no aplicativo 2.8.0; o serviço da mesh agora roda apenas dentro do próprio processo. Não o instale. A
> interoperabilidade funciona pelo servidor TAK local do próprio aplicativo mais o Conversor Mesh para CoT,
> descritos nas seções a seguir, com o ATAK padrão no mesmo telefone ou o WinTAK no mesmo computador.

### Configuração

Acesse **Configurações → Configuração de módulos → TAK (ATAK)**. As configurações do módulo são a sua identidade TAK — não há um interruptor
separado de ativação aqui, porque é a **Função do dispositivo**, na Configuração do dispositivo,
que liga o TAK. O seu nó transmite essa identidade, que aparece nos mapas do TAK.

| Configuração | Descrição | Padrão |
|---------|-------------|---------|
| Função | O seu papel operacional na equipe: Membro da equipe, Líder da equipe, Quartel-general, Atirador, Médico, Observador avançado, RTO ou K9 | Padrão (Membro da equipe) |
| Equipe | A cor da sua equipe no mapa TAK, uma das 14 cores padrão do TAK, como Azul, Vermelho, Ciano ou Verde | Padrão (Ciano) |

O seu indicativo TAK não é uma configuração separada. O firmware usa o nome longo do seu nó.

As cores de equipe são as cores padrão do TAK, então combine com a sua equipe TAK para usar as mesmas atribuições de equipe.

### Servidor TAK local

O aplicativo também pode executar um **servidor TAK local**, para que o ATAK no **mesmo telefone**, o WinTAK no mesmo computador com o aplicativo para computador, ou o ATAK/iTAK no mesmo iPhone ou iPad consigam se conectar diretamente, sem um servidor TAK remoto. O servidor fica preso apenas ao localhost (`127.0.0.1:8089`) e usa TLS com autenticação mútua por certificado (mTLS), então não pode ser acessado por outros dispositivos da rede.

Abra **Configurações → Avançado → Servidor TAK**. São configurações do aplicativo guardadas neste telefone, por isso ficam ao lado de **Atualização de firmware** e **Painel de depuração**, e não na configuração do módulo TAK — e por isso não precisam de uma função TAK nem do firmware 2.8.0. No Android 17 e mais recente, ao ligar o servidor, o aplicativo pede a permissão de rede local que ele precisa para abrir o seu socket, e explica antes o motivo, caso você a tenha recusado uma vez. Se o Android não perguntar de novo, o aplicativo desliga o servidor e oferece abrir as configurações do aplicativo:

![Configurações do Servidor TAK local com o interruptor de ativação e a opção de exportar](../../assets/screenshots/tak_server_enabled.png)

- **Ativar servidor TAK local** — inicia o servidor mTLS somente de loopback na porta **8089** para conexões do ATAK no mesmo dispositivo. **Conversor Mesh para CoT**, **Canal TAK da mesh**, **Exportar** e **Gerar certificados novamente** aparecem somente enquanto ele estiver ligado.
- **Estado** — abaixo do interruptor: *Desligado*, *Iniciando o servidor TAK*, *Escutando em 127.0.0.1:8089 — aguardando o ATAK*, a quantidade de conexões de clientes locais, *O servidor TAK não está em execução* ou *Não foi possível iniciar o servidor TAK. Desligue e ligue para tentar de novo.* Se um cliente for recusado porque o certificado dele não pertence a esta instalação, um aviso aparece abaixo do estado; exporte o pacote de dados de novo e importe-o no ATAK.
- **Conversor Mesh para CoT** — desligado por padrão. Com o servidor em execução, ele cria um contato CoT para cada nó do seu banco de dados
  de nós, de modo que os nós comuns da mesh aparecem como contatos no mapa do ATAK.
  **Foi isso que substituiu a visibilidade de nós do antigo plugin**
  — sem ele, só aparecem os nós com função TAK.
  Quando o nó conectado roda firmware anterior a 2.8.0 e a chave está ligada,
  um aviso abaixo dela informa que somente a localização e as mensagens de chat são repassadas ao ATAK.
- **Canal TAK da mesh** — escolhe por qual canal da mesh o tráfego TAK de saída é enviado (padrão: o canal principal, índice 0). O tráfego TAK de entrada é aceito de qualquer canal. Corresponde à configuração equivalente no iOS e no antigo plugin do ATAK.
- **Exportar pacote de dados TAK** — gera um pacote de dados `.zip` que o ATAK pode importar para se conectar a este servidor. O ícone de compartilhar na barra superior faz o mesmo. Os certificados do pacote são exclusivos desta instalação.
- **Gerar certificados novamente** — emite uma nova identidade para o servidor e para o cliente, depois da sua confirmação. Todos os pacotes exportados antes deixam de funcionar; então exporte-o de novo e importe-o no ATAK.
## Funções TAK

Os nós configurados com funções relacionadas ao TAK se comportam de forma diferente dos clientes comuns:

| Função | Descrição |
|------|------|
| **TAK** | Para um nó pareado com um dispositivo ATAK. Desliga muitas transmissões rotineiras para dar prioridade ao fluxo de pacotes CoT. |
| **TAK Tracker** | Transmite o PLI do TAK automaticamente, no intervalo definido na configuração de posição, e desliga muitas transmissões rotineiras. Indicado para balizas de posição sem supervisão, como veículos e equipamentos. |

> 💡 **Dica:** use **TAK Tracker** para dispositivos que só precisam informar a posição (por exemplo, um nó montado em um veículo). Use **TAK** para dispositivos em que as pessoas participam ativamente das operações TAK.

### Formato CoT (Cursor on Target)

As mensagens TAK usam o formato XML Cursor on Target — um padrão militar para compartilhar dados de consciência situacional. O MT_SW converte as suas mensagens protobuf internas para o formato CoT ao fazer a ponte com sistemas TAK, então não é preciso nenhuma conversão manual de formato.

## Formato de transmissão (V1 / V2)

O MT_SW oferece dois formatos de transmissão TAK, escolhidos automaticamente conforme o firmware do nó conectado — não é preciso nenhuma configuração manual:

| Formato | Compatibilidade | Recursos |
|--------|--------------|----------|
| V1 (legado) | Firmware 2.7.x e anteriores | Codificação protobuf pura na porta 72. Oferece suporte apenas a compartilhamento de posição (PLI) e chat (GeoChat) — formas, marcadores, rotas e outros eventos CoT tipados são descartados |
| V2 (atual) | Firmware 2.8.0+ | Codificação compacta comprimida com zstd na porta 78. Acrescenta os tipos CoT de formas, marcadores, rotas, aeronaves, casevac, emergência e tarefas, além de tudo o que o V1 oferece |

Um nó ainda repassa pacotes V1 legados de nós mais antigos mesmo rodando V2 por conta própria, então as meshes com firmwares misturados continuam funcionando.

## Uso com o ATAK

Depois de configurado:
- Os nós da mesh aparecem como marcadores no mapa do ATAK, com rótulos de indicativo
- As mensagens de chat podem fazer a ponte entre as redes mesh e TAK
- As atualizações de posição fluem nos dois sentidos entre o MT_SW e o TAK
- Os nós TAK Tracker transmitem o PLI automaticamente — as posições deles aparecem nos mapas do ATAK sem nenhuma configuração do lado do ATAK
- No Android, as rotas recebidas da mesh também são salvas como um pacote de dados (`.zip`) na pasta **Downloads**; importe-o no ATAK para adicionar a rota. Uma rota que o remetente precisou encurtar é salva com "(incomplete)" no nome, e uma rota com um ponto fora de coordenadas válidas ou com mais de 64 pontos não é salva. Uma atualização da mesma rota sobrescreve o arquivo dela, em vez de criar uma cópia. Depois que o aplicativo é reinstalado, a primeira atualização de uma rota salva uma cópia renomeada, e as seguintes sobrescrevem essa cópia. No Android 9 e anteriores, o arquivo vai para a pasta do próprio aplicativo em `Android/data`. O aplicativo para computador não salva arquivos de rota

> ℹ️ **Observação:** a integração com o TAK exige funções específicas dos nós. Os nós clientes comuns não participam automaticamente das operações TAK — embora, com o **Conversor Mesh para CoT** ligado, eles ainda apareçam no mapa do ATAK como contatos.

## Solução de problemas

| Problema | Causa | Solução |
|---------|-------|----------|
| O nó não aparece no mapa do ATAK | Função do dispositivo errada, ou Conversor Mesh para CoT desligado | Defina a **Função do dispositivo** do nó como TAK ou TAK Tracker. Para que nós comuns (sem função TAK) apareçam, também ative o **Conversor Mesh para CoT** em **Configurações → Avançado → Servidor TAK** |
| As atualizações de posição estão desatualizadas | Fix do GPS perdido ou intervalo longo demais | Verifique o status do GPS; reduza o intervalo de transmissão da posição na Configuração de posição |
| O ATAK mostra "desconectado" | O servidor TAK local está desligado, ou o ATAK está apontando para outro lugar | Confirme que **Ativar servidor TAK local** está ligado e que o ATAK se conecta a `127.0.0.1:8089` — importe de novo o pacote de dados exportado se tiver dúvidas |
| Formas, marcadores ou rotas não são repassados | O nó emissor está no V1 legado (firmware 2.7.x ou anterior) | Atualize o firmware do nó emissor para 2.8.0+ para o formato V2 |
| Os dados CoT não fluem | Canal diferente | Todos os nós TAK precisam estar no mesmo canal, com a mesma criptografia |

## Considerações de segurança

> 🔒 **Privacidade:** os dados TAK compartilham a sua posição e as suas informações de indicativo. O módulo TAK respeita
> a mesma criptografia de canal das outras mensagens da mesh — em ambientes sensíveis, use um canal
> com uma chave que não seja a padrão.

## Tópicos relacionados

- [Configurações — Módulos e administração](settings-module-admin) — configuração do módulo TAK
- [Nós](nodes) — funções TAK e TAK Tracker na lista de nós
- [Mapa e waypoints](map-and-waypoints) — posições dos nós no mapa
