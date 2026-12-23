---
title: Funciones de aplicación
parent: Guía del usuario
nav_order: 19
last_updated: 2026-10-21
description: Expón las capacidades de la malla al sistema Android y a asistentes de IA en el dispositivo, como Gemini, para que ejecuten flujos de la malla sin abrir la aplicación.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Funciones de aplicación

Las funciones de aplicación exponen las capacidades de MT_SW al sistema Android y a asistentes de IA en el dispositivo (como Gemini) mediante la API de funciones de aplicación de Android. Con ellas activadas, un asistente puede descubrir y activar flujos de la malla por ti, por ejemplo enviar un mensaje o consultar el estado de tu malla, sin que abras la aplicación. Las funciones de aplicación están disponibles **solo en las versiones Android de Google**.

> ℹ️ **Nota:** Esto es independiente del asistente **Chirpy** dentro de la aplicación. Las funciones de aplicación permiten que el asistente de IA *del sistema* actúe sobre tu malla; Chirpy es un asistente conversacional dentro de la propia aplicación MT_SW.

## Activar las funciones de aplicación

Controla las funciones de aplicación desde **Ajustes → IA del sistema**. La pantalla tiene:

- Un **interruptor general** con la etiqueta **«Permitir acceso de IA»**, con el subtítulo *«Permite que los asistentes de IA del sistema (p. ej., Gemini) descubran y usen las funciones de la malla»*. Cuando está desactivado, no se expone ninguna función al sistema.
- Un **interruptor individual para cada función**, para que expongas solo las capacidades que quieras.

> ⚠️ **Importante:** Las funciones de aplicación vienen activadas de fábrica. En una versión Google, el interruptor general y cada función individual, **Enviar mensaje** incluido, empiezan activados, así que un asistente puede leer los datos de tu malla y enviar mensajes a tu malla hasta que desactives **Permitir acceso de IA**.

Las funciones se agrupan en una sección **Funciones de escritura** (funciones que cambian algo o envían datos a tu malla) y una sección **Funciones de lectura** (funciones que solo devuelven información).

![Pantalla de funciones de aplicación con el interruptor general y los interruptores por función](../../assets/screenshots/app-functions_settings.png)

La captura tiene **Enviar mensaje** y **Obtener mensajes recientes** desactivados para ilustrar el control por función; una instalación nueva muestra todos los interruptores activados.

### Funciones de escritura

| Función | Qué hace |
|----------|--------------|
| **Enviar mensaje** | Envía un mensaje de texto a un contacto (mensaje directo) o a un canal. Rechaza texto de más de 228 bytes y envía como máximo cinco mensajes por minuto, así que mantén breves los mensajes redactados por el asistente. |

### Funciones de lectura

| Función | Qué devuelve |
|----------|-----------------|
| **Obtener estado de la malla** | Si estás conectado a un nodo, y cuántos nodos están en línea. |
| **Obtener lista de nodos** | La lista de nodos de tu malla. |
| **Obtener información de canales** | Información sobre tus canales. |
| **Obtener estado del dispositivo** | Estado de tu nodo conectado. |
| **Obtener detalles de un nodo** | Información detallada sobre un nodo concreto. |
| **Obtener métricas de la malla** | Telemetría y métricas de tu malla. |
| **Obtener mensajes recientes** | Mensajes recientes de tus conversaciones. |
| **Obtener resumen de no leídos** | Un resumen de los mensajes sin leer. |

## Privacidad

> 🔒 **Privacidad:** La función **Enviar mensaje** permite que un asistente envíe mensajes a tu malla en tu nombre, y las funciones de lectura exponen al asistente datos de nodos, mensajes y métricas. Como todas empiezan activadas, lo que decides aquí es qué desactivar, no qué activar. Cada función tiene su propio interruptor, y **Permitir acceso de IA** las apaga todas a la vez.

## Temas relacionados

- [Mensajes y canales](messages-and-channels): enviar mensajes directamente en la aplicación
- [Nodos](nodes): la lista de nodos de la que leen las funciones de lectura
- [Métricas de nodo](node-metrics): la telemetría en la que se basa Obtener métricas de la malla
