---
title: Primeros pasos
parent: Guía del usuario
nav_order: 1
last_updated: 2026-12-18
description: Configuración de la primera ejecución: permisos, flujo de inicio y próximos pasos después de conectar tu nodo.
aliases:
  - first-launch
  - setup
  - intro
---

# Primeros pasos

Esta página cubre el flujo de la primera ejecución de la app Android de MT_SW, para qué sirve cada permiso y cómo revisarlos más tarde.

## Primera ejecución

Cuando abres la app por primera vez, te guía por un flujo de introducción que configura los permisos y ajustes esenciales. Completa cada paso en orden o sáltalo; nada de esto es una oferta de una sola vez. Cada permiso se puede revisar y conceder más tarde desde la sección **Permisos** de **Ajustes** dentro de la app.

### Pantalla de bienvenida

La pantalla de bienvenida presenta MT_SW con tres filas de funciones:

| | |
|---|---|
| **Mantente conectado en cualquier lugar** | Comunícate fuera de la red, con tus amigos y tu comunidad, sin cobertura móvil. |
| **Crea tus propias redes** | Monta fácilmente redes mesh privadas para una comunicación segura y fiable en zonas remotas. |
| **Registra y comparte ubicaciones** | Comparte tu ubicación en tiempo real y mantén a tu grupo coordinado con las funciones GPS integradas. |

Toca **Empezar** para avanzar por el proceso de configuración.

![Pantalla de bienvenida](../../assets/screenshots/onboarding_welcome.png)

## Permisos

La app pide varios permisos durante la configuración. Cada uno tiene una finalidad concreta, y algunos son necesarios para el funcionamiento básico.

### Permiso de Bluetooth

El Bluetooth es el método de conexión principal entre tu teléfono y un nodo de la malla. La pantalla **Bluetooth** muestra lo que te aporta el permiso:
- **Descubrimiento**: encontrar e identificar dispositivos MT_SW cercanos.
- **Configuración**: gestionar de forma inalámbrica los ajustes y canales de tu dispositivo.

En Android 12 y versiones posteriores, Android pide una sola vez el permiso **Dispositivos cercanos**, y esa única concesión cubre tanto el escaneo como la conexión. Sin él, tendrás que usar conexiones USB o TCP. En hardware sin Bluetooth LE, la configuración omite esta pantalla.

### Permiso de ubicación

> ℹ️ **Nota:** La ubicación no es necesaria para el Bluetooth en Android 12 y versiones posteriores. **Android 11 y anteriores** muestran un solo paso de ubicación, en la pantalla de Bluetooth, en lugar de dos: esas versiones tratan un escaneo Bluetooth como una capacidad de ubicación, así que la app pide la Ubicación en lugar de "Dispositivos cercanos". Preguntar dos veces te llevaría al punto en que Android deja de mostrar el diálogo por completo (una segunda denegación en Android 11; la casilla "No volver a preguntar" en Android 10 y versiones anteriores). En **Android 12 y versiones posteriores** los dos son independientes: "Dispositivos cercanos" se declara `neverForLocation`, y rechazar la ubicación no impide encontrar o conectar un nodo.

MT_SW también usa tu ubicación para:
- Mostrar tu posición en el mapa de la malla
- Calcular las distancias a otros nodos
- Compartir tus coordenadas GPS con otros miembros de la malla (si está activado)

En Android 12 y versiones posteriores, elige **Precisa** para compartir tu posición con la malla: una concesión aproximada todavía te muestra en el mapa, pero compartir la posición necesita ubicación precisa.

Concede **"Mientras se usa la app"**. La app no pide la ubicación en segundo plano: `ACCESS_BACKGROUND_LOCATION` no está en su manifiesto, así que Android no ofrecerá la opción "Siempre", y las actualizaciones de posición ocurren mientras la app está en primer plano o ejecutando su servicio en primer plano.

Rechazar la ubicación deja el resto de la app funcionando: en Android 12 y versiones posteriores, el Bluetooth no se ve afectado y solo se desactivan la posición en el mapa y el compartir posición. En Android 11 y versiones anteriores, el escaneo Bluetooth también se detiene, porque es el permiso del que depende Android; además, los **Servicios de ubicación** del sistema deben estar activados para que un escaneo devuelva algo.

### Permiso de notificaciones

Las notificaciones te avisan de:
- Mensajes entrantes de canales y mensajes directos
- Nuevos nodos que se unen a la malla
- Batería baja en un nodo remoto

Las preferencias de notificación se pueden ajustar más tarde en los ajustes del sistema Android: la app crea un canal de notificación independiente por categoría (más unos pocos internos, como el del servicio en segundo plano), así que puedes activarlas o silenciarlas una a una.

### Permiso de alertas críticas

Las alertas críticas son notificaciones de alta prioridad que atraviesan el modo No molestar, para alertas de emergencia de la malla y mensajes urgentes.

Este paso no es una petición de permiso en tiempo de ejecución. No hay ningún diálogo de conceder o denegar: el botón abre la página de ajustes del sistema Android para el canal **Alertas** de la app, donde tú mismo activas el comportamiento de excepción. Toca **Configurar alertas críticas** para abrir esa página, o **Omitir** para seguir; también puedes llegar a la misma página más tarde desde los ajustes de notificaciones de Android para MT_SW. Este paso aparece solo si concediste las notificaciones en la pantalla anterior; si las omites o las deniegas, la configuración termina ahí.

### Revisar los permisos más tarde

La sección **Permisos** de **Ajustes** resume el estado de cada permiso en tiempo de ejecución. En Android 12 y versiones posteriores muestra cinco: **Permiso de dispositivos cercanos** (Bluetooth), **Permiso de ubicación**, **Notificaciones de la app**, **Permiso de cámara** (para escanear códigos QR de canales, contactos y códigos de conexión) y **Permiso de red local** (para encontrar y alcanzar nodos en tu red Wi-Fi). En hardware sin Bluetooth LE, la fila **Permiso de dispositivos cercanos** no aparece. En Android 11 y versiones anteriores, una sola fila **Permiso de ubicación** cubre Bluetooth y ubicación, así que son cuatro. Los dos últimos nunca se piden durante la configuración, solo cuando una función los necesita por primera vez.

La sección indica *Todo permitido* cuando todos los permisos están concedidos, *Nada requiere tu atención* cuando algunos no se han pedido nunca, y nombra un número cuando hay alguno denegado; en ese caso se expande sola. Toca la fila para expandirla o contraerla en cualquier momento:

| Estado | Qué hace tocar la fila |
|---|---|
| **Permitido** | Abre la página del sistema, para revisarlo o revocarlo |
| **Sin pedir todavía** | Lo solicita |
| **Denegado: toca para permitir** | Explica para qué sirve el permiso y vuelve a preguntar si aceptas |
| **Bloqueado: toca para abrir los ajustes del sistema** | Android ya no muestra su diálogo, así que esto abre la página donde puedes volver a activarlo |
| **No necesario en esta versión de Android** | Nada: el permiso no existe en tu dispositivo |
| **Solo aproximada** | Aparece en la fila de ubicación mientras compartir posición está activado y Android concede solo ubicación aproximada. Compartir necesita ubicación precisa |

Esto es lo más importante en las notificaciones. Si las rechazas durante la configuración, esta fila es el camino de vuelta: Android deja de mostrar el diálogo una vez que las has rechazado con firmeza (una segunda denegación), y en ese momento esta fila pasa a **Bloqueado** y te lleva a la página de ajustes del sistema. La petición de notificaciones existe solo en Android 13 y versiones posteriores; en versiones anteriores las notificaciones están activadas por defecto y se gestionan desde los ajustes de Android.

## Después de la configuración

Cuando concedas los permisos, la app abre la interfaz principal. Tu primera acción debe ser conectar un nodo de la malla; consulta [Conexiones](connections) para las instrucciones detalladas. Un nodo que todavía no tiene región LoRa abre una configuración guiada la primera vez que lo conectas; consulta [Después de tu primera conexión](connections#después-de-tu-primera-conexión).

> 💡 **Consejo:** Si omitiste algún permiso durante la configuración, abre la sección **Permisos** de **Ajustes** en la app. Cada permiso en tiempo de ejecución aparece allí con su estado actual y una forma de volver a él, incluidas las notificaciones, que el sistema no volverá a pedir por su cuenta.

Las funciones también piden permisos en contexto. En la pestaña **Conectar**, una tarjeta encima de la lista de dispositivos explica para qué sirve el permiso de Bluetooth y ofrece **Conceder permiso**; cuando Android deja de pedirlo, ese botón pasa a ser **Abrir ajustes**.

## En Google TV

> Por ahora no publicamos la versión para televisor.

La app se instala en Google TV y funciona solo con el mando a distancia. La configuración termina después del paso de Bluetooth. El foco se muestra como un anillo, y las listas de nodos y de contactos se abren en su primera fila; **Atrás** desde el contenido de una pantalla lleva a la pestaña activa, y un segundo **Atrás** vuelve al inicio. En el mapa, **Seleccionar** empieza a desplazarse con el direccional, **Seleccionar** de nuevo amplía, mantenerlo pulsado reduce, y **Atrás** sale. En **Canales**, cada canal tiene junto a él **Subir**, **Bajar** y **Eliminar**.

¿Nuevo en las redes mesh? La [guía de inicio](https://meshtastic.org/docs/getting-started) en meshtastic.org cubre la elección de hardware, la configuración inicial del nodo y tu primera red mesh.

## Temas relacionados

- [Conexiones](connections): empareja tu primer nodo
- [Mensajes y canales](messages-and-channels): envía tu primer mensaje
- [Nodos](nodes): mira quién más está en tu malla
- [Mapa y puntos de referencia](map-and-waypoints): mira las posiciones de los nodos
- [Ajustes: Radio y usuario](settings-radio-user): configura tu nodo y tu perfil de usuario
