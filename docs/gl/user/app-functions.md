---
title: Funcións da aplicación
parent: Guía de usuario
nav_order: 19
last_updated: 2026-10-21
description: Expose mesh capabilities to the Android system and on-device AI assistants such as Gemini, so they can run mesh workflows without opening the app.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Funcións da aplicación

As funcións da aplicación expoñen as capacidades de MT_SW ao sistema Android e aos asistentes de IA do dispositivo (como Gemini), a través da API de funcións de aplicación de Android. Con elas activadas, un asistente pode descubrir e activar fluxos de traballo da malla por ti —por exemplo enviar unha mensaxe ou consultar o estado da malla— sen que abras a aplicación. As funcións da aplicación están dispoñibles **só nas versións de Android de tipo Google**.

> ℹ️ **Nota:** Isto é independente do asistente **Chirpy** dentro da aplicación. As funcións da aplicación permiten que o asistente de IA *do sistema* actúe sobre a túa malla; Chirpy é un asistente conversacional dentro da propia aplicación MT_SW.

## Activar as funcións da aplicación

Controla as funcións da aplicación desde **Axustes → IA do sistema**. A pantalla ten:

- Un **interruptor principal** con etiqueta **«Permitir acceso da IA»**, co subtítulo *«Deixar que os asistentes de IA do sistema (por exemplo Gemini) descubran e usen as funcións da malla»*. Cando está desactivado, non se expón ningunha función ao sistema.
- Un **interruptor individual para cada función**, para expoñer só as capacidades que queiras.

> ⚠️ **Importante:** As funcións da aplicación vense activadas de fábrica. Nunha versión Google, o interruptor principal e cada función individual, incluída **Enviar mensaxe**, empezan activados, así que un asistente pode ler os datos da túa malla e enviar mensaxes á túa malla ata que desactives **Permitir acceso da IA**.

As funcións agrúpanse en dúas seccións: **Funcións de escritura** (as que cambian algo ou envían datos á túa malla) e **Funcións de lectura** (as que só devolven información).

![Pantalla de funcións da aplicación co interruptor principal e os individuais](../../assets/screenshots/app-functions_settings.png)

A captura ten **Enviar mensaxe** e **Obter as mensaxes recentes** desactivadas para mostrar o control por función; unha instalación nova mostra todos os interruptores activados.

### Funcións de escritura

| Función | Que fai |
|----------|--------------|
| **Enviar mensaxe** | Envía unha mensaxe de texto a un contacto (mensaxe directa) ou a un canle. Rexeita texto de máis de 228 bytes, e envía como moito cinco mensaxes por minuto, así que mantén breves as mensaxes que compón o asistente. |

### Funcións de lectura

| Función | Que devolve |
|----------|-----------------|
| **Obter o estado da malla** | Se estás conectado a un nodo, e cantos nodos están en liña. |
| **Obter a lista de nodos** | A lista de nodos da túa malla. |
| **Obter información dos canles** | Información sobre os teus canles. |
| **Obter o estado do dispositivo** | O estado do teu nodo conectado. |
| **Obter os detalles dun nodo** | Información detallada dun nodo concreto. |
| **Obter as métricas da malla** | Telemetría e métricas da túa malla. |
| **Obter as mensaxes recentes** | Mensaxes recentes das túas conversas. |
| **Obter o resumo de non lidas** | Un resumo das mensaxes sen ler. |

## Privacidade

> 🔒 **Privacidade:** A función **Enviar mensaxe** permite que un asistente envíe mensaxes á túa malla en teu nome, e as funcións de lectura expoñen ao asistente datos de nodos, mensaxes e métricas. Como todas empezan activadas, a elección que fas aquí é o que hai que desactivar e non o que hai que activar. Cada función ten o seu propio interruptor, e **Permitir acceso da IA** desactívaas todas de golpe.

## Temas relacionados

- [Mensaxes e canles](messages-and-channels) — enviar mensaxes directamente na aplicación
- [Nodos](nodes) — a lista de nodos da que len as funcións de lectura
- [Métricas dos nodos](node-metrics) — a telemetría detrás de Obter as métricas da malla
