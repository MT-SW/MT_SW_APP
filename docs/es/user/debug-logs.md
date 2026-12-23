---
title: Registros de depuración
parent: Guía del usuario
nav_order: 22
last_updated: 2026-11-16
description: Consulta y exporta los registros de depuración de la propia app desde dentro de la app, y adjunta una captura a un informe de error para diagnosticar fallos, sin necesidad de adb.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Registros de depuración

Cuando algo funciona mal, los registros de depuración de la app son lo más útil que puedes adjuntar a un informe de error. MT_SW puede capturarlos **por ti, desde dentro de la app**; no necesitas `adb` ni ninguna herramienta de escritorio para recogerlos.

Abre el **Panel de depuración** desde **Ajustes → Avanzado → Panel de depuración**.

Si vas a abrir una incidencia, exporta tus registros (consulta [Exportar](#exporting)) y adjunta el archivo `.txt` a tu informe: los errores de MT_SW se notifican desde **Ajustes → Informar de un error o una idea** (nuestro Discord, los grupos y la malla); solo cuando el error también ocurre en la app original puedes informarlo en el [registro de incidencias de Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android/issues). Una captura de registros que cubra el momento en que ocurrió el problema convierte "no funciona" en algo que un desarrollador puede seguir y localizar.

## Las dos pestañas

El Panel de depuración tiene cuatro pestañas (**Registros del dispositivo** es una adición de MT_SW):

- **Paquetes**: el tráfico decodificado de la malla que tu nodo ha enviado y recibido (mensajes a nivel de protocolo). Es útil para diagnosticar el comportamiento de la malla y del enrutamiento.
- **Registros de la app**: el registro de diagnóstico propio de la app (*logcat* de Android), incluidas las advertencias, los errores y las trazas de error de la propia app. Suele ser lo que necesita un informe de error.
- **Registros del dispositivo**: registros en directo enviados por la propia radio (los mismos que en su puerto serie), con búsqueda, colores por nivel y exportación. Antes activa "Registros de depuración" en los ajustes de seguridad del dispositivo. Por Bluetooth funciona con cualquier firmware; por Wi-Fi y USB solo con el firmware de MT_SW.
- **Espejo**: una vista en directo de la pantalla del nodo conectado, con controles remotos; consulta [Espejo](#mirror).

Las pestañas **Paquetes** y **Registros de la app** tienen cada una su propio botón de **exportar** y generan su propio archivo, así que puedes tomar el que te interese o ambos.

## Ver paquetes

La pestaña **Paquetes** muestra cada paquete registrado; toca uno para desplegarlo, incluido su contenido decodificado cuando lo hay.

- **Buscar**: escribe en **Buscar en los registros…** para resaltar coincidencias, y muévete entre ellas con las flechas.
- **Filtros**: añade tus propios filtros de texto o elige entre **Filtros predefinidos**: tu ID de nodo, la dirección de difusión `!ffffffff`, `decoded`, la fecha de hoy y cada nombre de puerto. El interruptor de coincidencia cambia entre coincidir con cualquier filtro o con todos.
- **Ajustes**: el icono de engranaje muestra **Guardar registros de malla**, que activa o desactiva la escritura de paquetes en el registro, y **Tiempo de conservación de registros MeshLog**, de una hora a un año, o **No borrar nunca los registros**.
- **Borrar registros**: el icono de papelera elimina todos los paquetes guardados, tras confirmarlo.

## Ver registros de la app

La pestaña **Registros de la app** muestra las líneas de registro más recientes de **solo esta app**, nunca de otras apps de tu teléfono.

- **Buscar**: escribe en el cuadro de búsqueda para filtrar las líneas que coincidan.
- **Filtro por nivel**: los chips **V / D / I / W / E** activan o desactivan las líneas Verbose, Debug, Info, Warn y Error. Toca un nivel para ocultarlo; tócalo de nuevo para mostrarlo. Las líneas Fatal siempre se muestran.
- **Actualizar**: el icono de actualizar vuelve a leer los registros más recientes.

Las líneas de error y de advertencia van coloreadas para que los problemas destaquen.

## Espejo

La pestaña **Espejo** muestra la pantalla del nodo conectado. Sin conexión indica **No conectado a un dispositivo.**, y **La reflejo de pantalla necesita un firmware más nuevo** cuando el nodo no informa de una pantalla; en ese caso el control direccional sigue enviando teclas.

- **Espejo desactivado / Reflejando**: el interruptor transmite la pantalla de forma continua, y **Actualizar** obtiene una sola imagen. En una pantalla de tinta electrónica es mejor usar **Actualizar**, porque la pantalla se actualiza despacio.
- **Control direccional**: las flechas, **OK** y **Atrás** pulsan los botones del nodo.
- **Teclado**: el chip **Teclado** captura las teclas: las flechas navegan, Intro es OK, Esc es atrás y el texto escrito llega al nodo. En un nodo sin panel táctil, tocar la pantalla reflejada también lo alterna. En un nodo con pantalla táctil, un toque o una pulsación larga sobre la imagen envía un toque, y un deslizamiento envía una dirección.

El espejo se detiene al salir de la pestaña, y los controles están desactivados en un nodo gestionado.

El espejo necesita un firmware más nuevo que 2.8.2 en un nodo con BaseUI. Los nodos InkHUD no se pueden reflejar, y los nodos Meshtastic UI (MUI) solo con un firmware compilado con reflejo MUI, que ninguna versión activa, y solo en placas que también puedan ejecutar BaseUI. Un nodo MUI envía a una conexión a la vez, así que una segunda app no ve imagen hasta que se detiene la primera.

## Exportar

Toca el icono de **descargar** para guardar los registros actuales en un archivo. La app muestra primero una advertencia sobre lo que contiene el archivo; confírmala y elige después dónde se guarda el archivo con el selector de archivos del sistema. El archivo lleva una fecha y hora en el nombre (por ejemplo `meshtastic_logcat_20260701_143312.txt`), así que las exportaciones repetidas nunca se sobrescriben. La misma advertencia protege la exportación de la pestaña **Paquetes**. Tras la advertencia, la app pide el formato: texto o JSON (los mismos datos, sin claves ni contraseñas, en forma estructurada), para los registros de paquetes, los registros del dispositivo y logcat.

Adjunta ese archivo a tu informe (consulta arriba a dónde enviarlo).

> 🔒 **Privacidad:** Las exportaciones **ocultan** automáticamente las claves privadas, las claves de administrador, las contraseñas de sesión y las PSK de los canales, y omiten los bytes de paquete en bruto. Lo demás se mantiene: el archivo puede contener el texto de tus mensajes, ubicaciones precisas y datos de los nodos. Léelo antes de compartirlo en público, y compártelo en privado si tienes cualquier duda.

## Escritorio

La app de escritorio no tiene logcat del sistema, así que la pestaña **Registros de la app** muestra en su lugar la salida de registro que la propia app captura. La búsqueda, el filtrado y la exportación funcionan igual. Las versiones de lanzamiento capturan líneas Info, Warn y Error; las líneas Verbose y Debug solo aparecen en las versiones de desarrollo.

## Temas relacionados

- [Ayuda y documentación en la app](help-and-docs): leer esta documentación sin conexión dentro de la app
- [Conexiones](connections): si el problema es conectarse a tu nodo en primer lugar
