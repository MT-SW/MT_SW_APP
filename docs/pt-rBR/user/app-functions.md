---
title: Funções do aplicativo
parent: Guia do usuário
nav_order: 19
last_updated: 2026-10-21
description: Exponha recursos da malha ao sistema Android e a assistentes de IA no aparelho, como o Gemini, para que executem fluxos da malha sem abrir o aplicativo.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Funções do aplicativo

As Funções do aplicativo expõem os recursos do MT_SW ao sistema Android e a assistentes de IA no aparelho (como o Gemini), por meio da API de Funções do aplicativo do Android. Com elas ativadas, um assistente pode descobrir e acionar fluxos da malha para você — por exemplo, enviar uma mensagem ou verificar o estado da sua malha — sem que você abra o aplicativo. As Funções do aplicativo estão disponíveis **somente nas versões Android do Google**.

> ℹ️ **Observação:** Isto é separado do assistente **Chirpy** dentro do aplicativo. As Funções do aplicativo permitem que o assistente de IA *do sistema* atue na sua malha; o Chirpy é um assistente conversacional dentro do próprio aplicativo MT_SW.

## Ativar as Funções do aplicativo

Controle as Funções do aplicativo em **Configurações → IA do sistema**. A tela tem:

- Uma **chave geral** com o rótulo **"Permitir acesso de IA"**, com a legenda *"Permita que assistentes de IA do sistema (por exemplo, Gemini) descubram e usem as funções da malha"*. Quando está desligada, nenhuma função é exposta ao sistema.
- Uma **chave individual para cada função**, para que você exponha só os recursos que quiser.

> ⚠️ **Importante:** As Funções do aplicativo vêm ligadas de fábrica. Na versão Android do Google, a chave geral e cada função individual, **Enviar mensagem** incluída, começam ativadas — então um assistente pode ler os dados da sua malha e enviar mensagens para ela até você desligar **Permitir acesso de IA**.

As funções são agrupadas em uma seção **Funções de escrita** (funções que alteram algo ou enviam dados para a sua malha) e uma seção **Funções de leitura** (funções que apenas devolvem informações).

![Tela de Funções do aplicativo com chaves geral e individuais](../../assets/screenshots/app-functions_settings.png)

A captura de tela mostra **Enviar mensagem** e **Obter mensagens recentes** desligadas para ilustrar o controle individual de cada função; uma instalação nova mostra todas as chaves ligadas.

### Funções de escrita

| Função | O que faz |
|----------|--------------|
| **Enviar mensagem** | Envia uma mensagem de texto para um contato (mensagem direta) ou para um canal. Recusa textos com mais de 228 bytes e envia no máximo cinco mensagens por minuto, então mantenha as mensagens escritas pelo assistente curtas. |

### Funções de leitura

| Função | O que devolve |
|----------|-----------------|
| **Obter estado da malha** | Se você está conectado a um nó e quantos nós estão online. |
| **Obter lista de nós** | A lista de nós da sua malha. |
| **Obter informações dos canais** | Informações sobre os seus canais. |
| **Obter estado do dispositivo** | Estado do seu nó conectado. |
| **Obter detalhes do nó** | Informações detalhadas sobre um nó específico. |
| **Obter métricas da malha** | Telemetria e métricas da sua malha. |
| **Obter mensagens recentes** | Mensagens recentes das suas conversas. |
| **Obter resumo de não lidas** | Um resumo das mensagens não lidas. |

## Privacidade

> 🔒 **Privacidade:** A função **Enviar mensagem** permite que um assistente envie mensagens para a sua malha em seu nome, e as funções de leitura expõem dados de nós, mensagens e métricas a ele. Como todas começam ativadas, a escolha que você faz aqui é o que desligar, não o que ligar. Cada função tem a própria chave, e **Permitir acesso de IA** desliga todas de uma vez.

## Tópicos relacionados

- [Mensagens e canais](messages-and-channels) — enviar mensagens diretamente no aplicativo
- [Nós](nodes) — a lista de nós de onde as funções de leitura tiram os dados
- [Métricas do nó](node-metrics) — a telemetria por trás de Obter métricas da malha
