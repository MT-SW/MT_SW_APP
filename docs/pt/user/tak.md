---
title: Integração com TAK
parent: User Guide
nav_order: 10
last_updated: 2026-11-15
description: Interoperar com ATAK e WinTAK — partilha de posição CoT, funções TAK e configuração do plugin.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# Integração com TAK

O MT_SW integra-se com o ecossistema Team Awareness Kit (TAK), permitindo a interoperabilidade entre os nós da mesh e aplicações TAK como o ATAK e o WinTAK.

## Visão geral

O módulo TAK permite que os nós da mesh:
- Partilhem dados de posição no formato CoT (Cursor on Target) compatível com TAK
- Apareçam como membros da equipa nos mapas TAK
- Recebam mensagens PLI (Position Location Information) do TAK

## Configuração

### Pré-requisitos

- ATAK (Android Team Awareness Kit), iTAK ou WinTAK instalado
- A **Função do dispositivo** (configuração do Dispositivo) do seu nó definida como **TAK** ou **TAK Tracker** — é isto que faz aparecer
  o módulo TAK na configuração de Módulos
- Firmware 2.8.0 ou mais recente no nó. Versões anteriores aceitam uma escrita da configuração TAK mas nunca a guardam,
  por isso a aplicação oculta a entrada do módulo TAK abaixo dessa versão, mesmo que a função esteja correta. Consulte
  [Atualizações de firmware](firmware)

> ⚠️ **Aviso:** O **antigo plugin ATAK** já não faz parte deste caminho e não pode funcionar. Fazia a ponte através da API AIDL entre processos,
> que foi removida na aplicação 2.8.0; o serviço da mesh corre apenas dentro do próprio processo. Não o instale.
> A interoperabilidade faz-se através do servidor TAK local da própria aplicação e do Conversor Mesh para CoT, descritos nas secções seguintes,
> com o ATAK normal no mesmo telemóvel ou o WinTAK no mesmo computador.

### Configuração

Aceda a **Definições → Configuração de módulos → TAK (ATAK)**. As definições do módulo são a sua identidade TAK —
não existe aqui um interruptor de ativação separado, porque é a definição **Função do dispositivo** na configuração do Dispositivo
que liga o TAK. O seu nó transmite esta identidade, que aparece nos mapas TAK.

| Definição | Descrição | Predefinição |
|---------|-------------|---------|
| Função | A sua função operacional na equipa: Membro da equipa, Chefe de equipa, Sede, Atirador furtivo, Médico, Observador avançado, RTO ou K9 | Predefinida (Membro da equipa) |
| Equipa | A cor da sua equipa no mapa TAK, uma das 14 cores padrão de equipa TAK, como Azul, Vermelho, Ciano ou Verde | Predefinida (Ciano) |

O seu indicativo TAK não é uma definição separada. O firmware usa o nome longo do seu nó.

As cores de equipa são as cores padrão do TAK, por isso coordene-se com a sua equipa TAK para usar atribuições de equipa consistentes.

### Servidor TAK local

A aplicação pode também executar um **servidor TAK local**, para que o ATAK no **mesmo telemóvel**, o WinTAK no mesmo computador que executa a aplicação de computador, ou o ATAK/iTAK no mesmo iPhone ou iPad se possam ligar diretamente, sem um servidor TAK remoto. O servidor fica ligado apenas ao localhost (`127.0.0.1:8089`) e usa TLS com autenticação mútua por certificado (mTLS), por isso não é acessível a partir de outros dispositivos da rede.

Abra **Definições → Avançadas → Servidor TAK**. São definições da aplicação guardadas neste telemóvel, por isso ficam ao lado de **Atualização de firmware** e **Painel de depuração** e não na configuração do módulo TAK — e por isso não precisam de uma função TAK nem de firmware 2.8.0. No Android 17 e mais recente, ao ligar o servidor, a aplicação pede a permissão de rede local de que precisa para abrir o seu socket, e explica primeiro o motivo se a tiver recusado uma vez. Se o Android não voltar a perguntar, a aplicação desliga o servidor e oferece-se para abrir as definições da aplicação:

![Definições do Servidor TAK local com interruptor de ativação e opção de exportação](../../assets/screenshots/tak_server_enabled.png)

- **Ativar servidor TAK local** — inicia o servidor mTLS apenas de loopback na porta **8089** para ligações ATAK a partir do mesmo dispositivo. **Conversor Mesh para CoT**, **Canal mesh TAK**, **Exportar** e **Regenerar certificados** só aparecem enquanto estiver ligado.
- **Estado** — por baixo do interruptor: *Desligado*, *A iniciar o servidor TAK*, *A escutar em 127.0.0.1:8089 — a aguardar o ATAK*, o número de ligações de clientes locais, *O servidor TAK não está em execução* ou *Não foi possível iniciar o servidor TAK. Desligue e ligue para tentar de novo.* Se um cliente for recusado porque o seu certificado não pertence a esta instalação, aparece um aviso por baixo do estado; exporte outra vez o pacote de dados e importe-o no ATAK.
- **Conversor Mesh para CoT** — desligado por predefinição. Com o servidor em execução, cria um contacto CoT para cada nó
  da sua base de dados de nós, para que os nós normais da mesh apareçam como contactos no mapa ATAK. **É isto que substituiu
  a visibilidade de nós do antigo plugin** — sem ele, só aparecem os nós com função TAK.
  Quando o nó ligado tem firmware anterior a 2.8.0 e o interruptor está ligado,
  aparece por baixo um aviso a dizer que apenas a localização e as mensagens
  de chat são transmitidas para o ATAK.
- **Canal mesh TAK** — escolhe em que canal da mesh são enviadas as mensagens TAK de saída (predefinição: o canal principal, índice 0). As mensagens TAK de entrada são aceites de qualquer canal. Corresponde à definição equivalente no iOS e no antigo plugin ATAK.
- **Exportar pacote de dados TAK** — gera um pacote de dados `.zip` que o ATAK pode importar para se ligar a este servidor. O ícone de partilha na barra superior faz o mesmo. Os certificados do pacote são exclusivos desta instalação.
- **Regenerar certificados** — emite uma nova identidade de servidor e de cliente depois de confirmar. Todos os pacotes exportados antes deixam de funcionar, por isso exporte-os outra vez e importe-os novamente no ATAK.
## Funções TAK

Os nós configurados com funções relacionadas com TAK comportam-se de forma diferente dos clientes normais:

| Função | Descrição |
|------|-------------|
| **TAK** | Para um nó emparelhado com um dispositivo ATAK. Desliga muitas transmissões de rotina para dar prioridade ao fluxo de pacotes CoT. |
| **TAK Tracker** | Transmite automaticamente o PLI TAK, no intervalo definido pela configuração de posição, e desliga muitas transmissões de rotina. Adequado a balizas de posição sem supervisão, como veículos e equipamento. |

> 💡 **Dica:** Use **TAK Tracker** para dispositivos que só precisam de comunicar a posição (por exemplo, um nó montado num veículo). Use **TAK** para dispositivos onde os utilizadores participam ativamente nas operações TAK.

### Formato CoT (Cursor on Target)

As mensagens TAK usam o formato XML Cursor on Target — uma norma militar para partilhar dados de consciência situacional. O MT_SW converte as suas mensagens protobuf internas para o formato CoT ao ligar-se a sistemas TAK, por isso não é necessária nenhuma conversão manual de formato.

## Formato de transmissão (V1 / V2)

O MT_SW suporta dois formatos de transmissão TAK, escolhidos automaticamente com base no firmware do nó ligado — sem configuração manual:

| Formato | Compatibilidade | Funcionalidades |
|--------|--------------|----------|
| V1 (Legado) | Firmware 2.7.x e anteriores | Codificação protobuf simples na porta 72. Suporta apenas a partilha de posição (PLI) e o chat (GeoChat) — formas, marcadores, rotas e outros eventos CoT tipados são descartados |
| V2 (Atual) | Firmware 2.8.0+ | Codificação compacta comprimida com zstd na porta 78. Acrescenta formas, marcadores, rotas, aeronaves, casevac, emergência e tipos de tarefa CoT a tudo o que o V1 suporta |

Um nó continua a retransmitir pacotes V1 legados de nós mais antigos, mesmo quando ele próprio executa V2, por isso as redes mesh com firmwares misturados continuam a funcionar.

## Utilização com o ATAK

Depois de configurado:
- os nós da mesh aparecem como marcadores no mapa ATAK, com etiquetas de indicativo
- as mensagens de chat podem fazer a ponte entre as redes mesh e TAK
- as atualizações de posição circulam nos dois sentidos entre o MT_SW e o TAK
- os nós TAK Tracker transmitem o PLI automaticamente — as suas posições aparecem nos mapas ATAK sem qualquer configuração do lado do ATAK
- No Android, as rotas recebidas da mesh também são guardadas como pacote de dados (`.zip`) em **Transferências**; importe-o no ATAK para adicionar a rota. Uma rota que o remetente teve de encurtar é guardada com «(incomplete)» no nome, e uma rota com um ponto fora de coordenadas válidas ou com mais de 64 pontos não é guardada. Uma atualização da mesma rota substitui o seu ficheiro em vez de criar uma cópia. Depois de a aplicação ser reinstalada, a primeira atualização de uma rota guarda uma cópia com outro nome, e as seguintes substituem essa. No Android 9 e anteriores, o ficheiro vai para a pasta da própria aplicação em `Android/data`. A aplicação de computador não guarda ficheiros de rota

> ℹ️ **Nota:** A integração TAK exige funções específicas dos nós. Os nós clientes normais não participam automaticamente nas operações TAK — embora, com o **Conversor Mesh para CoT** ligado, continuem a aparecer no mapa ATAK como contactos.

## Resolução de problemas

| Problema | Causa | Solução |
|---------|-------|----------|
| O nó não aparece no mapa ATAK | Definição errada de Função do dispositivo, ou Conversor Mesh para CoT desligado | Defina a **Função do dispositivo** do nó como TAK ou TAK Tracker. Para que os nós normais (sem função TAK) apareçam, ative também o **Conversor Mesh para CoT** em **Definições → Avançadas → Servidor TAK** |
| As atualizações de posição estão desatualizadas | Perda da correção GPS ou intervalo demasiado longo | Verifique o estado do GPS; reduza o intervalo de transmissão da posição na configuração de Posição |
| O ATAK mostra "desligado" | O servidor TAK local está desligado, ou o ATAK está apontado para outro lado | Confirme que **Ativar servidor TAK local** está ligado e que o ATAK se liga a `127.0.0.1:8089` — se tiver dúvidas, importe outra vez o pacote de dados exportado |
| Formas, marcadores ou rotas não são transmitidos | O nó emissor está no V1 legado (firmware 2.7.x ou anterior) | Atualize o firmware do nó emissor para 2.8.0+ para o formato de transmissão V2 |
| Os dados CoT não circulam | Canal diferente | Todos os nós TAK devem estar no mesmo canal, com a mesma encriptação |

## Considerações de segurança

> 🔒 **Privacidade:** Os dados TAK partilham a sua posição e informação de indicativo. O módulo TAK respeita a mesma encriptação de canal
> que as restantes mensagens da mesh — em ambientes sensíveis, use um canal
> com uma chave não predefinida.

## Temas relacionados

- [Definições — Módulos e administração](settings-module-admin) — configuração do módulo TAK
- [Nós](nodes) — funções TAK e TAK Tracker na lista de nós
- [Mapa e pontos de passagem](map-and-waypoints) — posições dos nós no mapa
