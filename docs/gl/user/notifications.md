---
title: Notificacións
parent: Guía de usuario
nav_order: 18
last_updated: 2026-12-22
description: What each MT_SW notification is for, how to silence one kind without the others, and what you can do from a message notification or a watch.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Notificacións

MT_SW publica unha notificación cando algo da malla te necesita mentres a aplicación non está á vista: unha mensaxe, un nodo novo, batería baixa, ou un aviso do teu nodo. Cada tipo é a súa propia categoría de notificación de Android, así que podes silenciar un e manter o resto.

## Categorías de notificación

Para ver as categorías, toca **Notificacións da aplicación** na sección **Información** de **Axustes**. Ábrese a configuración de notificacións de Android para MT_SW, onde as categorías están en tres grupos.

No iPhone/iPad esta fila chámase **Notificacións (nos axustes do iPhone)** e abre a páxina da aplicación nos Axustes do iPhone. Ten os axustes de notificación do sistema (son, avisos, insignia, pantalla de bloqueo) e os interruptores de que eventos mostran unha notificación: mensaxe directa, nodos novos, batería baixa, reaccións, puntos de referencia e o son mentres a aplicación está aberta. Un cambio nos axustes do iPhone funciona de inmediato, e os cambios feitos pola propia aplicación (por exemplo o apagado automático das notificacións de nodos novos durante un evento) aparecen alí.

| Grupo | Categoría | Publícase por | Ao tocala abre |
|---|---|---|---|
| Mensaxes | Notificacións de mensaxes directas | Unha mensaxe enviada directamente a ti | A conversa |
| Mensaxes | Notificacións de difusión | Unha mensaxe nun dos teus canles | O canle |
| Mensaxes | Notificacións de reaccións | Unha reacción con emoji a unha mensaxe dunha das túas conversas | A conversa |
| Mensaxes | Notificacións de puntos de referencia | Un punto de referencia compartido na malla, ou o cruzamento dunha xeovalla | O punto de referencia no mapa |
| Mensaxes | Notificacións de alerta | Unha alerta crítica dun nodo | A conversa |
| Malla | Notificacións de nodos novos | Un nodo escoitado por primeira vez | Os detalles do nodo, ou a lista de nodos cando son varios novos |
| Malla | Vixilancia de nodos | Un nodo en silencio durante máis tempo do que se fixo para el no vixiante | Os detalles do nodo |
| Malla | Notificacións de invitación á malla | Unha invitación para unirse a unha malla próxima | Descubrimento local de mallas |
| Malla | Notificacións de batería baixa (nodos favoritos) | A batería dun nodo favorito baixa | Os detalles do nodo |
| Dispositivo | Notificacións do servizo | A conexión co teu nodo mentres a aplicación funciona en segundo plano | A aplicación |
| Dispositivo | Notificacións de batería baixa | A batería do teu nodo baixa | Os detalles do nodo |
| Dispositivo | Notificacións do dispositivo | Avisos do teu nodo, como peticións de verificación de claves e avisos de seguridade | A aplicación |
| Dispositivo | Notificacións de actualización e conexión | Unha actualización de firmware para o teu nodo, ou un problema ao reconectar | Actualización de firmware, ou Conexións |

Por defecto, as mensaxes directas, as alertas e os avisos do teu nodo aparecen en pantalla, as invitacións á malla e a notificación do servizo chegan sen son, e o resto fai son. Android conserva o que cambies nunha categoría, e a aplicación non o pode volver cambiar.

As notificacións de alerta reproducen un son de alarma. Para que tamén pasen o modo No molestar, abre a categoría e permite que sobrepase o No molestar; é o paso que [Primeiros pasos](onboarding#permiso-de-alertas-críticas) ofrece durante a configuración.

As notificacións de nodos novos comparten unha soa notificación, que os conta e lista os cinco máis recentes. Avisa como moito unha vez cada 15 minutos, e actualízase sen son entre medias.

A notificación do servizo queda na barra mentres MT_SW está conectado en segundo plano. Mostra o estado da conexión, e tamén o progreso mentres corre unha actualización de firmware ou unha busca de preaxustes. En Android 16 e posteriores podes convertela nunha [notificación adaptativa](connections#notificacións-adaptativas) que mostra na barra de estado a túa malla ou un nodo.

Nunha televisión, a aplicación desconecta o nodo cando sales dela, unha vez que remate calquera actualización de firmware ou busca de preaxustes, e reconecta cando a volves abrir.

> ℹ️ **Nota:** A aplicación de escritorio non ten categorías de notificación. En cambio, activa ou desactiva as notificacións desde os seus propios axustes, descritos en [Preferencias de notificación](desktop#preferencias-de-notificación).

## Cando unha mensaxe te avisa

Unha notificación recolle as mensaxes recentes de cada conversa. Se unha nova mensaxe engade algo a ela depende de onde estés:

- **Lendo esa conversa:** non se publica nada, porque a mensaxe xa está na pantalla.
- **Na aplicación, noutra pantalla:** a notificación actualízase sen son.
- **En calquera outro lugar:** a notificación actualízase e avísate segundo estea configurada a súa categoría.

Silenciar unha conversa ou un canle detén as súas notificacións, agás unha mensaxe que te mencione. Silenciar un nodo detén as súas notificacións aínda que te mencione. Como silenciar está en [Mensaxes e canles](messages-and-channels). Unha alerta crítica segue avisándote mentres estás lendo a súa conversa, e só silenciala a detén. Un canle silenciado no dispositivo tamén se silencia no teléfono, agás unha alerta crítica ou unha mensaxe que te mencione.

## Actuar desde unha notificación

Unha notificación de mensaxe ten tres accións:

- **Responder** envía unha mensaxe a esa conversa sen abrir a aplicación. Despois a notificación actualízase para mostrar a túa resposta.
- **Marcar como lida** limpa o contador de non lidas da conversa e descarta a notificación.
- **👍** reacciona á mensaxe máis nova cun pulgar arriba.

En Android 11 e posteriores, unha notificación de mensaxe tamén pode abrirse como burbulla flotante, descrita en [Burbullas de conversa](messages-and-channels#burbullas-de-conversa).

## No reloxo

Un reloxo Wear OS emparellado co teu teléfono mostra todas as notificacións de MT_SW agás a notificación do servizo, que Android mantén no teléfono porque nunca desaparece. Unha notificación de mensaxe conserva as súas accións no reloxo, e **Responder** alí pode ofrecer respostas suxeridas. Os axustes de notificación do propio reloxo deciden se MT_SW aparece nel.

## Notificacións de proba

En Axustes (escritorio e teléfono) hai tres botóns de proba: «Probar alarma (SOS)», «Probar aviso do dispositivo» e «Probar notificación de nodo novo». Mostran de inmediato como son estas notificacións e se chegan, sen esperar a un evento real. Un tipo que está desactivado nos axustes tampouco chega como proba. A proba de vixilancia de nodos está nos detalles do nodo.

## Temas relacionados

- [Mensaxes e canles](messages-and-channels) — silenciar conversas e nodos, burbullas e estados das mensaxes
- [Primeiros pasos](onboarding) — os pasos de notificacións e alertas críticas da configuración
- [Actualizacións de firmware](firmware) — a pantalla que abre unha notificación de actualización
- [Descubrimento local de mallas](discovery) — o que ofrece unha invitación á malla
