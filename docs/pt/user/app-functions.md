---
title: Funções da aplicação
parent: Manual do Utilizador
nav_order: 19
last_updated: 2026-10-21
description: Disponibilize as funções da rede mesh ao sistema Android e a assistentes de IA no dispositivo, como o Gemini, para que executem fluxos da rede sem abrir a aplicação.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Funções da aplicação

As funções da aplicação expõem as capacidades da MT_SW ao sistema Android e a assistentes de IA no dispositivo (como o Gemini), através da API App Functions do Android. Com elas ativadas, um assistente pode descobrir e acionar fluxos da rede mesh por si — por exemplo, enviar uma mensagem ou verificar o estado da sua rede — sem que abra a aplicação. As funções da aplicação estão disponíveis **apenas nas versões Android de tipo Google**.

> ℹ️ **Nota:** Isto é separado do assistente **Chirpy** dentro da aplicação. As funções da aplicação permitem ao assistente de IA *do sistema* atuar na sua rede mesh; o Chirpy é um assistente de conversa dentro da própria aplicação MT_SW.

## Ativar as funções da aplicação

Controle as funções da aplicação em **Definições → IA do sistema**. O ecrã tem:

- Um **interruptor principal** com o nome **"Permitir acesso da IA"**, com o subtítulo *"Permitir que os assistentes de IA do sistema (por exemplo, o Gemini) descubram e usem as funções da rede mesh"*. Quando está desligado, nenhuma função é exposta ao sistema.
- Um **interruptor individual para cada função**, para expor apenas as capacidades que quiser.

> ⚠️ **Importante:** As funções da aplicação vêm ativadas de fábrica. Numa versão de tipo Google, o interruptor principal e todas as funções individuais, incluindo **Enviar mensagem**, começam ativados — por isso um assistente pode ler os dados da sua rede e enviar mensagens para a sua rede enquanto não desligar **Permitir acesso da IA**.

As funções estão agrupadas na secção **Funções de escrita** (funções que alteram algo ou enviam dados para a sua rede) e na secção **Funções de leitura** (funções que apenas devolvem informação).

![Ecrã das funções da aplicação com o interruptor principal e os interruptores de cada função](../../assets/screenshots/app-functions_settings.png)

A captura de ecrã tem **Enviar mensagem** e **Obter mensagens recentes** desligadas, para ilustrar o controlo função a função; numa instalação nova, todos os interruptores aparecem ligados.

### Funções de escrita

| Função | O que faz |
|----------|--------------|
| **Enviar mensagem** | Envia uma mensagem de texto a um contacto (mensagem direta) ou a um canal. Recusa texto com mais de 228 bytes e envia no máximo cinco mensagens por minuto, por isso mantenha curtas as mensagens escritas pelo assistente. |

### Funções de leitura

| Função | O que devolve |
|----------|-----------------|
| **Obter estado da rede** | Se está ligado a um nó e quantos nós estão online. |
| **Obter lista de nós** | A lista dos nós da sua rede. |
| **Obter informação dos canais** | Informação sobre os seus canais. |
| **Obter estado do dispositivo** | Estado do nó ligado. |
| **Obter detalhes do nó** | Informação detalhada sobre um nó específico. |
| **Obter métricas da rede** | Telemetria e métricas da sua rede. |
| **Obter mensagens recentes** | Mensagens recentes das suas conversas. |
| **Obter resumo das não lidas** | Um resumo das mensagens por ler. |

## Privacidade

> 🔒 **Privacidade:** A função **Enviar mensagem** permite que um assistente envie mensagens para a sua rede em seu nome, e as funções de leitura expõem-lhe dados de nós, mensagens e métricas. Como todas começam ativadas, a escolha que faz aqui é o que desligar, e não o que ligar. Cada função tem o seu próprio interruptor, e **Permitir acesso da IA** desliga todas de uma vez.

## Tópicos relacionados

- [Mensagens e canais](messages-and-channels) — enviar mensagens diretamente na aplicação
- [Nós](nodes) — a lista de nós de onde as funções de leitura retiram dados
- [Métricas dos nós](node-metrics) — a telemetria por trás de Obter métricas da rede
