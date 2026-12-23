---
title: Notificaciones
parent: Guía del usuario
nav_order: 18
last_updated: 2026-12-22
description: Para qué sirve cada notificación de MT_SW, cómo silenciar un tipo sin los demás, y qué puedes hacer desde una notificación de mensaje o desde un reloj.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Notificaciones

MT_SW muestra una notificación cuando algo de la malla necesita tu atención mientras la aplicación está fuera de vista: un mensaje, un nodo nuevo, una batería baja o un aviso de tu nodo. Cada tipo es su propia categoría de notificación de Android, así que puedes silenciar uno y mantener los demás.

## Categorías de notificación

Para ver las categorías, toca **Notificaciones de la aplicación** en la sección **Información** de **Ajustes**. Se abre la configuración de notificaciones de Android para MT_SW, donde las categorías aparecen en tres grupos.

En iPhone/iPad esta fila se llama **Notificaciones (en los ajustes del iPhone)** y abre la página de la aplicación en los Ajustes del iPhone. Contiene los ajustes de notificaciones del sistema (sonido, avisos, insignia, pantalla de bloqueo) y los interruptores de qué eventos muestran una notificación: mensaje directo, nodos nuevos, batería baja, reacciones, waypoints y el sonido mientras la aplicación está abierta. Un cambio en los ajustes del iPhone funciona al instante, y los cambios hechos por la propia aplicación (por ejemplo, el apagado automático de las notificaciones de nodos nuevos en un evento) aparecen allí.

| Grupo | Categoría | Se muestra por | Al tocarla se abre |
|---|---|---|---|
| Mensajes | Notificaciones de mensajes directos | Un mensaje enviado directamente a ti | La conversación |
| Mensajes | Notificaciones de mensajes de difusión | Un mensaje en uno de tus canales | El canal |
| Mensajes | Notificaciones de reacciones | Una reacción con emoji a un mensaje de una de tus conversaciones | La conversación |
| Mensajes | Notificaciones de waypoints | Un waypoint compartido en la malla, o un cruce de geovalla | El waypoint en el mapa |
| Mensajes | Notificaciones de alerta | Una alerta crítica de un nodo | La conversación |
| Malla | Notificaciones de nodos nuevos | Un nodo oído por primera vez | Los detalles del nodo, o la lista de nodos si son varios los nuevos |
| Malla | Vigilancia de nodos | Un nodo en silencio más tiempo del fijado para él en la vigilancia | Los detalles del nodo |
| Malla | Notificaciones de invitación a la malla | Una invitación para unirse a una malla cercana | Descubrimiento de malla local |
| Malla | Notificaciones de batería baja (nodos favoritos) | La batería de un nodo favorito se está agotando | Los detalles del nodo |
| Dispositivo | Notificaciones de servicio | La conexión con tu nodo mientras la aplicación se ejecuta en segundo plano | La aplicación |
| Dispositivo | Notificaciones de batería baja | La batería de tu nodo se está agotando | Los detalles del nodo |
| Dispositivo | Notificaciones de radio | Avisos de tu nodo, como solicitudes de verificación de claves y advertencias de seguridad | La aplicación |
| Dispositivo | Notificaciones de actualización y conexión | Una actualización de firmware para tu nodo, o un problema al reconectarlo | Actualización de firmware, o Conexiones |

Por defecto, los mensajes directos, las alertas y los avisos de tu nodo aparecen en pantalla, las invitaciones a la malla y la notificación de servicio llegan sin sonido, y el resto suena. Android conserva lo que cambies en una categoría, y la aplicación no puede revertirlo.

Las notificaciones de alerta reproducen un sonido de alarma. Para que también atraviesen No molestar, abre la categoría y permite que anule No molestar; es el paso que ofrece [Primeros pasos](onboarding#permiso-de-alertas-críticas) durante la configuración.

Los nodos nuevos comparten una sola notificación, que los cuenta y enumera los cinco más recientes. Alerta como máximo una vez cada 15 minutos, y se actualiza sin sonido entre medias.

La notificación de servicio permanece en el panel de notificaciones mientras MT_SW está conectado en segundo plano. Muestra el estado de la conexión, y también el progreso mientras se ejecuta una actualización de firmware o un escaneo de preajustes. En Android 16 y posteriores puedes convertirla en una [notificación adaptativa](connections#notificaciones-adaptativas) que muestra tu malla o un nodo en la barra de estado.

En un televisor, la aplicación se desconecta de tu nodo cuando sales de ella, una vez terminada cualquier actualización de firmware o escaneo de preajustes, y se reconecta cuando la abres de nuevo.

> ℹ️ **Nota:** La aplicación de escritorio no tiene categorías de notificación. Cambia las notificaciones desde sus propios ajustes, descritos en [Preferencias de notificación](desktop#preferencias-de-notificación).

## Cuándo te avisa un mensaje

Una notificación agrupa los mensajes recientes de cada conversación. Si un mensaje nuevo se añade a ella depende de dónde estés:

- **Leyendo esa conversación:** no se muestra nada, porque el mensaje ya está en pantalla.
- **En la aplicación, en otra pantalla:** la notificación se actualiza sin sonido.
- **En cualquier otro lugar:** la notificación se actualiza y te avisa según esté configurada su categoría.

Silenciar una conversación o un canal detiene sus notificaciones, salvo un mensaje que te mencione. Silenciar un nodo detiene sus notificaciones incluso cuando te menciona. Cómo silenciar está explicado en [Mensajes y canales](messages-and-channels). Una alerta crítica te avisa aunque estés leyendo su conversación, y solo silenciarla la acalla. Un canal silenciado en la radio también se silencia en el teléfono, salvo una alerta crítica o un mensaje que te mencione.

## Actuar desde una notificación

Una notificación de mensaje tiene tres acciones:

- **Responder** envía un mensaje a esa conversación sin abrir la aplicación. La notificación se actualiza entonces para mostrar tu respuesta.
- **Marcar como leído** borra el contador de no leídos de la conversación y descarta la notificación.
- **👍** reacciona al mensaje más reciente con un pulgar hacia arriba.

En Android 11 y posteriores, una notificación de mensaje también puede abrirse como una burbuja flotante, descrita en [Burbujas de conversación](messages-and-channels#burbujas-de-conversación).

## En un reloj

Un reloj Wear OS emparejado con tu teléfono muestra todas las notificaciones de MT_SW salvo la de servicio, que Android mantiene en el teléfono porque nunca desaparece. Una notificación de mensaje conserva sus acciones en el reloj, y **Responder** allí puede ofrecer respuestas sugeridas. Los propios ajustes de notificación del reloj deciden si MT_SW aparece en él.

## Notificaciones de prueba

En Ajustes (escritorio y teléfono) hay tres botones de prueba: «Prueba de alarma (SOS)», «Prueba de aviso de la radio» y «Prueba de notificación de nodo nuevo». Muestran al instante cómo son estas notificaciones y si llegan, sin esperar a un evento real. Un tipo que está desactivado en los ajustes tampoco llega como prueba. La prueba de vigilancia de nodos está en los detalles del nodo.

## Temas relacionados

- [Mensajes y canales](messages-and-channels): silenciar conversaciones y nodos, burbujas y estados de mensaje
- [Primeros pasos](onboarding): los pasos de notificación y alerta crítica de la configuración
- [Actualizaciones de firmware](firmware): la pantalla que abre una notificación de actualización
- [Descubrimiento de malla local](discovery): lo que ofrece una invitación a la malla
