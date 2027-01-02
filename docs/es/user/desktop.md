---
title: App de escritorio
parent: Guía de usuario
nav_order: 14
last_updated: 2026-12-27
description: Instala y usa la app de escritorio de MT_SW en Linux, macOS y Windows — conexiones, paridad de funciones y atajos de teclado.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# App de escritorio

Esta página explica cómo instalar la app de escritorio de MT_SW, cómo conectar un nodo y en qué se diferencia de Android. La app de escritorio comparte su base de código con Android mediante Kotlin Multiplatform, así que la mayoría de funciones funcionan igual en Linux, macOS y Windows.

## Instalación

### Linux

- Descarga el paquete `.deb`, `.rpm` o `.AppImage` desde la [página de versiones](https://github.com/meshtastic/Meshtastic-Android/releases). Cada uno viene en versión x86_64 y arm64 (aarch64).
- El `.deb` recomienda el paquete `fonts-noto-color-emoji`. Los emojis se dibujan con las fuentes del sistema, así que en un escritorio mínimo sin fuente de emojis en color, como Raspberry Pi OS, instálala o los emojis aparecerán como cuadros. También recomienda `libnotify4`, que necesitan las notificaciones de escritorio. Los `.rpm` y `.AppImage` no incluyen estas recomendaciones.
- O instálala desde Flathub: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- O compílala desde el código fuente con `./kotlin run -m desktopApp`

### macOS

- Descarga el paquete `.dmg` desde la [página de versiones](https://github.com/meshtastic/Meshtastic-Android/releases). Está compilado solo para Apple silicon.
- O compílala desde el código fuente

### Windows

- Descarga el instalador `.msi` o `.exe` desde la [página de versiones](https://github.com/meshtastic/Meshtastic-Android/releases). Ambos son compilaciones x64.
- O compílala desde el código fuente

## Conectar tu nodo

Los tres transportes están en la pestaña **Conectar**, igual que en Android. Elige uno con el selector de transporte. Consulta [Conexiones](connections) para ver el recorrido completo.

### USB serie (principal)

El método de conexión más fiable en escritorio:

Conecta tu nodo por USB, selecciona **USB** en el selector de transporte y haz clic en el puerto serie del nodo en la lista. La lista se actualiza sola a medida que aparecen y desaparecen puertos.

### TCP/IP

Para nodos conectados a la red, selecciona **Red** en el selector de transporte y después:

1. Activa **Buscar dispositivos de red** y haz clic en un nodo que encuentre la búsqueda, o
2. Haz clic en **Añadir dispositivo manualmente…** e introduce la dirección IP o el nombre de host del nodo y el puerto (predeterminado: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy es compatible en escritorio mediante la biblioteca [Kable](https://github.com/JuulLabs/kable):

1. Asegúrate de que tu sistema tenga un adaptador Bluetooth y selecciona **Bluetooth** en el selector de transporte.
2. Haz clic en **Buscar dispositivos Bluetooth** y después selecciona tu nodo de la lista.

## Paridad de funciones

| Función | Android | Escritorio | Notas |
|---------|---------|---------|-------|
| Mensajería | ✓ | ✓ | Paridad completa |
| Lista de nodos | ✓ | ✓ | Paridad completa |
| Mapa | ✓ | ✓ | Mapa interactivo MapLibre, con selectores de mapa base y de capas, y fuentes de teselas personalizadas. El terreno sin conexión (sombreado y curvas de nivel) se puede descargar; los mapas base sin conexión y los archivos `.mbtiles` locales no |
| Capas de mapa (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | El mismo almacén y la misma hoja que en Android; los archivos importados se dibujan en el mapa de escritorio |
| Planificador de cobertura | ✓ | ✓ | Calcula la estimación de cobertura en la app y la añade al mapa como capa, como en Android |
| Ajustes | ✓ | ✓ | Paridad completa |
| Bluetooth (BLE) | ✓ | ✓ | Mediante Kable en escritorio |
| Actualización de firmware | ✓ | ✓ | Las actualizaciones dentro de la app por USB, BLE y Wi-Fi (ESP32) funcionan igual que en Android. El flujo de mantenimiento USB —borrado de fábrica y actualización del gestor de arranque de nRF52/RP2040— es solo de Android |
| Notificaciones | ✓ | ✓ | Notificaciones nativas del sistema |
| Widgets | ✓ | ✗ | Solo Android |
| Asistente de IA (Chirpy) | ✓* | ✗ | Solo Android, versión Google |
| Funciones de la app (IA del sistema) | ✓† | ✗ | Solo Android, versión Google |

*Chirpy AI requiere Android 14 o posterior en las compilaciones de la versión Google y hardware compatible.

†Las funciones de la app exponen acciones de la app a la IA del sistema Android en las compilaciones de la versión Google. Consulta [Funciones de la app](app-functions).

## Diferencias de interfaz

La app de escritorio usa la misma interfaz Compose Multiplatform, con adaptaciones para pantallas grandes e interacción de escritorio.

### Atajos de teclado

Los atajos usan **⌘** (Comando) en macOS y **Ctrl** en Windows y Linux. (La tecla Super / Windows no está asignada.)

| Atajo | Acción |
|----------|--------|
| **⌘/Ctrl+Q** | Salir de la app |
| **⌘/Ctrl+,** | Abrir Ajustes |
| **⌘/Ctrl+1** | Ir a la pestaña Mensajes |
| **⌘/Ctrl+2** | Ir a la pestaña Nodos |
| **⌘/Ctrl+3** | Ir a la pestaña Mapa |
| **⌘/Ctrl+4** | Ir a la pestaña Conectar |
| **⌘/Ctrl+/** | Abrir Acerca de |

### Ventana y bandeja del sistema

- **Cambio de tamaño de la ventana**: el diseño adaptable se ajusta a las dimensiones de la ventana
- **Bandeja del sistema**: cerrar la ventana la minimiza a la bandeja del sistema para que la malla siga funcionando en segundo plano, siempre que se pueda hacer clic en el icono de la bandeja para volver a mostrar la ventana. En Linux eso requiere un entorno de escritorio con bandeja StatusNotifierItem. Donde no haya esa bandeja, cerrar la ventana cierra la app
- **Menú de la bandeja**: haz clic con el botón derecho en el icono de la bandeja para ver **Mostrar MT_SW** o **Salir**. Mientras hay un nodo conectado, el menú también muestra su nombre, los mensajes sin leer y el nivel de batería
- **Contador de no leídos**: en macOS, el icono del Dock muestra cuántos mensajes hay sin leer
- **Más ventanas**: **Ventana → Abrir mapa en una nueva ventana** abre el mapa en una ventana propia, y **Abrir en panel**, en la parte superior de una conversación o de los detalles de un nodo, hace lo mismo con esa pantalla
- **Tableros fijados**: **Ventana → Fijar tablero** fija **Telemetría**, **Rastreador de nodos** o **Traza de ruta** como una pequeña ventana que se mantiene encima de otras apps. Los botones de su parte superior desactivan **Siempre encima**, bajan la opacidad hasta el 40% y la cierran
- **Diseño recordado**: las ventanas y tableros abiertos al salir vuelven a su sitio al siguiente inicio
- **Suspensión**: el ordenador permanece despierto durante una actualización de firmware y durante un escaneo de descubrimiento de la malla que esté configurado para mantener el dispositivo activo, mientras la pantalla de escaneo siga abierta
- **Interacción con el ratón**: estados al pasar el cursor y navegación de escritorio estándar

### Preferencias de notificación

La app de escritorio ofrece interruptores dentro de la app para controlar qué notificaciones se muestran. Los encontrarás en la sección **Notificaciones de la app** de la pantalla Ajustes: **Notificaciones de mensajes directos**, **Notificaciones de nuevos nodos**, **Notificaciones de batería baja**, **Notificaciones de reacciones**, **Notificaciones de puntos de referencia**, **Vigilancia de nodos (un nodo está en silencio)**, **Notificaciones de alarma** (mensajes con la campana), **Avisos de la radio** y **Notificaciones de actualizaciones**.

En Windows y macOS las notificaciones de mensajes se agrupan, un grupo por conversación.

## Navegador de documentación integrado

La app de escritorio incluye un navegador de documentación integrado para consultar la ayuda sin salir de la app.

![Navegador de documentación con índice](../../assets/screenshots/docs-browser_toc.png)

El navegador busca en los títulos de página y las palabras clave de toda la documentación:

![Búsqueda en el navegador de documentación](../../assets/screenshots/docs-browser_search.png)

Las páginas de documentación se muestran con todo su formato:

![Una página de documentación](../../assets/screenshots/docs-browser_page.png)

## Compilar desde el código fuente

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Requisitos:
- Nada que instalar para el JDK: el envoltorio `./kotlin` descarga el Kotlin Toolchain y provisiona su propio JDK
- No hace falta el SDK de Android para compilaciones solo de escritorio

## Limitaciones conocidas

- Las descargas de mapas base sin conexión y los archivos `.mbtiles` locales no están disponibles en escritorio. El terreno sin conexión sí — consulta [Mapa y puntos de referencia](map-and-waypoints).
- La importación de `.kml`/`.kmz`/GeoJSON como capas funciona — consulta [Mapa y puntos de referencia](map-and-waypoints#capas-del-mapa). Las fuentes de teselas de red personalizadas también funcionan — consulta [Mapa y puntos de referencia](map-and-waypoints#añadir-tu-propia-fuente-de-teselas)
- El flujo de mantenimiento USB —borrado de fábrica y actualización del gestor de arranque de nRF52/RP2040— es solo de Android, y la app de escritorio no lo ofrece. Usa en su lugar el [Web Flasher](https://flasher.meshtastic.org)
- Algunas funciones específicas de Android (widgets, ciertos canales de notificación) no están disponibles
- El rendimiento puede variar en hardware de gama baja que ejecute Compose Desktop. La app puede usar hasta el 90% de la RAM de la máquina para su montón (el modelo del asistente y los mapas necesitan espacio); la JVM solo toma lo que realmente usa
- El emparejamiento BLE (bonding) no es compatible en escritorio (el emparejamiento funciona sin bonding)

## Si la app no arranca

Cada inicio escribe un nuevo `startup.log` en la carpeta de datos de MT_SW (la que la app usa para sus datos). Indica la versión de la app, el sistema operativo y los pasos de arranque que alcanzó la app. Si un error detiene la app, un mensaje indica la causa y el archivo.

Adjunta `startup.log` a tu informe en el [gestor de incidencias](https://github.com/MT-SW/MT_SW_APP/issues). Cópialo antes de volver a abrir la app, porque el siguiente inicio lo reemplaza.

## Temas relacionados

- [Conexiones](connections) — resumen de los métodos de conexión
- [Actualizaciones de firmware](firmware) — la actualización dentro de la app por USB, BLE y Wi-Fi funciona igual que en Android
- [Mapa y puntos de referencia](map-and-waypoints) — mapas base, capas, fuentes de teselas personalizadas y lo que el mapa de escritorio no hace
