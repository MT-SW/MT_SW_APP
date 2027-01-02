---
title: Aplicación de escritorio
parent: Guía de usuario
nav_order: 14
last_updated: 2026-12-27
description: Install and use the MT_SW Desktop app on Linux, macOS, and Windows — connections, feature parity, and keyboard shortcuts.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# Aplicación de escritorio

Esta páxina explica como instalar a aplicación de escritorio de MT_SW, como conectar un nodo, e en que se diferencia de Android. A aplicación de escritorio comparte a súa base de código con Android mediante Kotlin Multiplatform, así que a maioría das funcións funcionan igual en Linux, macOS e Windows.

## Instalación

### Linux

- Descarga o paquete `.deb`, `.rpm` ou `.AppImage` desde a [páxina de versións](https://github.com/meshtastic/Meshtastic-Android/releases). Cada un vén en versión x86_64 e en versión arm64 (aarch64).
- O `.deb` recomenda o paquete `fonts-noto-color-emoji`. Os emoji debúxanse coas tipografías do sistema, así que nun escritorio mínimo sen tipografía de emoji en cor, como Raspberry Pi OS, instálaa ou os emoji aparecerán como caixas. Tamén recomenda `libnotify4`, que necesitan as notificacións de escritorio. O `.rpm` e o `.AppImage` non levan estas recomendacións.
- Ou instala desde Flathub: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Ou compílao desde o código fonte con `./kotlin run -m desktopApp`

### macOS

- Descarga o paquete `.dmg` desde a [páxina de versións](https://github.com/meshtastic/Meshtastic-Android/releases). Está compilado só para Apple silicon.
- Ou compílao desde o código fonte

### Windows

- Descarga o instalador `.msi` ou `.exe` desde a [páxina de versións](https://github.com/meshtastic/Meshtastic-Android/releases). Ambos son versións x64.
- Ou compílao desde o código fonte

## Conectar o teu nodo

Os tres transportes están na pestana **Conectar**, igual que en Android. Elixe un co selector de transporte. Consulta [Conexións](connections) para o percorrido completo.

### Serie USB (principal)

O método de conexión máis fiable no escritorio:

Conecta o teu nodo por USB, selecciona **USB** no selector de transporte, e fai clic no porto serie do nodo na lista. A lista actualízase sola cando aparecen e desaparecen portos.

### TCP/IP

Para nodos conectados á rede, selecciona **Rede** no selector de transporte, e despois:

1. Activa **Buscar dispositivos de rede** e fai clic nun nodo que a busca atope, ou
2. Fai clic en **Engadir dispositivo manualmente…** e introduce o enderezo IP ou o nome de servidor do nodo e o porto (predeterminado: `4403`).

### Bluetooth (BLE)

O Bluetooth Low Energy admítese no escritorio mediante a biblioteca [Kable](https://github.com/JuulLabs/kable):

1. Asegúrate de que o sistema ten un adaptador Bluetooth, e selecciona **Bluetooth** no selector de transporte.
2. Fai clic en **Buscar dispositivos Bluetooth**, despois selecciona o teu nodo da lista.

## Paridade de funcións

| Función | Android | Escritorio | Notas |
|---------|---------|---------|-------|
| Mensaxería | ✓ | ✓ | Paridade completa |
| Lista de nodos | ✓ | ✓ | Paridade completa |
| Mapa | ✓ | ✓ | Mapa interactivo MapLibre, con selectores de mapa base e de capas e fontes de teselas propias. Pódese descargar o terreo sen conexión (sombreado e curvas de nivel); os paquetes de mapa base sen conexión e os arquivos locais `.mbtiles` non |
| Capas do mapa (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | O mesmo almacén de capas e a mesma folla que en Android; os ficheiros importados debúxanse no mapa do escritorio |
| Planificador de emprazamentos | ✓ | ✓ | Calcula a estimación de cobertura na aplicación e engádea ao mapa como capa, como en Android |
| Axustes | ✓ | ✓ | Paridade completa |
| Bluetooth (BLE) | ✓ | ✓ | Mediante Kable no escritorio |
| Actualización de firmware | ✓ | ✓ | A actualización por USB, BLE e Wi-Fi (ESP32) na aplicación funciona igual que en Android. O proceso de mantemento por USB —borrado de fábrica e actualización do cargador de arranque para nRF52/RP2040— é só de Android |
| Notificacións | ✓ | ✓ | Notificacións nativas do sistema |
| Widgets | ✓ | ✗ | Só Android |
| Asistente de IA (Chirpy) | ✓* | ✗ | Só Android en versión Google |
| Funcións da aplicación (IA do sistema) | ✓† | ✗ | Só Android en versión Google |

*Chirpy IA precisa Android 14 ou posterior nas versións Google con hardware compatible.

†As funcións da aplicación expoñen accións da aplicación á IA do sistema Android nas versións Google. Consulta [Funcións da aplicación](app-functions).

## Diferenzas de interface

A aplicación de escritorio usa a mesma interface Compose Multiplatform que Android, con adaptacións para pantallas máis grandes e para a interacción de escritorio.

### Atallos de teclado

Os atallos usan **⌘** (Command) en macOS e **Ctrl** en Windows e Linux. (A tecla Super / Windows non está asignada.)

| Atallo | Acción |
|----------|--------|
| **⌘/Ctrl+Q** | Sair da aplicación |
| **⌘/Ctrl+,** | Abrir Axustes |
| **⌘/Ctrl+1** | Cambiar á pestana Mensaxes |
| **⌘/Ctrl+2** | Cambiar á pestana Nodos |
| **⌘/Ctrl+3** | Cambiar á pestana Mapa |
| **⌘/Ctrl+4** | Cambiar á pestana Conectar |
| **⌘/Ctrl+/** | Abrir Acerca de |

### Xanela e bandexa do sistema

- **Cambio de tamaño da xanela** — o deseño adaptable axústase ás dimensións da xanela
- **Bandexa do sistema** — ao pechar a xanela minimízase á bandexa do sistema para que a malla funcione en segundo plano, sempre que se poida facer clic na icona da bandexa para volver traer a xanela. En Linux isto precisa un escritorio con bandexa StatusNotifierItem. Onde non hai esa bandexa, ao pechar a aplicación sae
- **Menú da bandexa** — fai clic dereito na icona da bandexa para **Mostrar MT_SW** ou **Sair**. Mentres un nodo está conectado, o menú mostra tamén o seu nome, as mensaxes sen ler e o nivel de batería
- **Contador de non lidas** — en macOS, a icona do Dock mostra cantas mensaxes hai sen ler
- **Máis xanelas** — **Xanela → Abrir o mapa nunha nova xanela** abre o mapa nunha xanela propia, e **Abrir no panel** na parte superior dunha conversa ou dos detalles dun nodo fai o mesmo para esa pantalla
- **Paneis fixados** — **Xanela → Fixar panel** fixa **Telemetría**, **Rastrexador de nodos** ou **Ruta de traza** como unha pequena xanela que queda enriba doutras aplicacións. Os botóns da súa parte superior desactivan **Sempre por riba**, baixan a opacidade ata o 40 % e pechan a xanela
- **Disposición recordada** — as xanelas e os paneis que estean abertos ao saír volven aparecer onde estaban ao seguinte arranque
- **Suspensión** — o ordenador mantense activo durante unha actualización de firmware, e durante unha busca de descubrimento de malla configurada para manter o dispositivo activo, mentres a pantalla da busca siga aberta
- **Interacción co rato** — estados ao pasar o rato e navegación de escritorio estándar

### Preferencias de notificación

A aplicación de escritorio ofrece interruptores dentro da aplicación para controlar que notificacións se mostran. Atópaos na sección **Notificacións da aplicación** da pantalla de Axustes: **Notificacións de mensaxes directas**, **Notificacións de nodos novos**, **Notificacións de batería baixa**, **Notificacións de reaccións**, **Notificacións de puntos de referencia**, **Vixilancia de nodos (un nodo está en silencio)**, **Notificacións de alarma** (mensaxes coa campá), **Avisos do dispositivo** e **Notificacións de actualización**.

En Windows e macOS as notificacións de mensaxes agrúpanse, un grupo por conversa.

## Navegador da documentación integrado

A aplicación de escritorio inclúe un navegador de documentación integrado para acceder rapidamente á axuda sen saír da aplicación.

![Navegador de documentación coa táboa de contidos](../../assets/screenshots/docs-browser_toc.png)

O navegador busca nos títulos e palabras clave de todas as páxinas:

![Buscando no navegador de documentación](../../assets/screenshots/docs-browser_search.png)

As páxinas da documentación móstranse con todo o seu formato:

![Unha páxina da documentación](../../assets/screenshots/docs-browser_page.png)

## Compilar desde o código fonte

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Requisitos:
- Non hai nada que instalar para o JDK: o contedor `./kotlin` descarga o Kotlin Toolchain e prepara o seu propio JDK
- Non fai falta o SDK de Android para as compilacións só de escritorio

## Limitacións coñecidas

- Os paquetes de mapa base sen conexión e os arquivos locais `.mbtiles` non están dispoñibles no escritorio. O terreo sen conexión si —consulta [Mapa e puntos de referencia](map-and-waypoints).
- A importación de capas `.kml`/`.kmz`/GeoJSON funciona —consulta [Mapa e puntos de referencia](map-and-waypoints#capas-do-mapa). As fontes de teselas de rede propias tamén funcionan —consulta [Mapa e puntos de referencia](map-and-waypoints#engadir-a-túa-propia-fonte-de-teselas)
- O proceso de mantemento por USB —borrado de fábrica e actualización do cargador de arranque para nRF52/RP2040— é só de Android, e a aplicación de escritorio non o ofrece. Usa en cambio o [Web Flasher](https://flasher.meshtastic.org)
- Algunhas funcións específicas de Android (widgets, canles de notificación concretas) non están dispoñibles
- O rendemento pode variar en hardware de baixas prestacións que execute Compose Desktop. A aplicación pode usar ata o 90 % da RAM da máquina para o seu montón (o modelo do asistente e os mapas precisan espazo); a JVM só toma o que realmente usa
- A vinculación BLE non se admite no escritorio (a vinculación funciona sen vinculación persistente)

## Se a aplicación non arranca

Cada arranque escribe un novo `startup.log` na cartafol de datos de MT_SW (onde a aplicación garda os seus datos). Lista a versión da aplicación, o sistema operativo e os pasos de arranque que alcanzou. Se un erro para a aplicación, unha mensaxe indica a causa e o ficheiro.

Adxunta `startup.log` ao teu informe no [seguidor de incidencias](https://github.com/MT-SW/MT_SW_APP/issues). Cópiao antes de volver arrancar a aplicación, porque o seguinte arranque o substitúe.

## Temas relacionados

- [Conexións](connections) — visión xeral dos métodos de conexión
- [Actualizacións de firmware](firmware) — a actualización por USB, BLE e Wi-Fi na aplicación funcionan igual que en Android
- [Mapa e puntos de referencia](map-and-waypoints) — mapas base, capas, fontes de teselas propias, e o que o mapa do escritorio non fai
