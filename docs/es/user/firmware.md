---
title: Actualizaciones del firmware
parent: Guía del usuario
nav_order: 13
last_updated: 2026-12-18
description: Actualiza el firmware de tu nodo por Bluetooth, Wi-Fi o USB — proceso OTA, canales de versiones, comprobaciones previas y recuperación.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Actualizaciones del firmware

Mantén tu nodo de malla actualizado con el último firmware para tener nuevas funciones, correcciones de errores y mejoras de seguridad.

## Buscar actualizaciones

1. Abre **Ajustes** del nodo conectado y, en **Avanzado**, toca **Actualización del firmware**. La opción aparece solo en los nodos compatibles con OTA.
2. La pantalla se abre con una tarjeta para tu radio: su imagen y nombre, el firmware que ejecuta y cómo se compara la versión elegida: **Actualizado**, **La versión X está disponible** o **La versión X es más antigua que este firmware** cuando instalarla supondría una degradación de la radio. **Avanzado** en la tarjeta muestra el destino de PlatformIO y la arquitectura, para soporte técnico.
3. Debajo de la tarjeta, elige un canal de versiones. Las notas de la versión seleccionada aparecen debajo del botón **Actualizar**. Una versión más nueva aparece enseguida arriba y queda elegida por defecto, también en MT_SW_FIRMWARE, y las placas nuevas de una publicación salen en la lista sin actualizar la aplicación.

![La tarjeta de la radio con una actualización disponible](../../assets/screenshots/firmware_radio_card.png)

La aplicación también te avisa cuando el nodo conectado está por detrás de la última versión estable. La pestaña **Conexión** muestra una tarjeta **Actualización del firmware disponible** con la versión instalada y la estable, y una notificación dice lo mismo una vez por nodo y versión. Su botón dice **Actualizar** cuando la aplicación puede actualizar el nodo con la conexión actual, y abre la pantalla de Actualización del firmware con la versión estable seleccionada. Dice **Abrir el programador de MT_SW** cuando la aplicación no puede hacerlo.

## Métodos de actualización

La pantalla de Actualización del firmware elige el método según cómo está conectado el nodo. Su botón **Actualizar** lleva el icono del método: Bluetooth, Wi-Fi o USB.

| Conexión | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Red | — | Wi-Fi OTA | — |
| USB | Transferencia de archivos USB | — | Transferencia de archivos USB |

Cuando en la tabla no hay método, la pantalla indica que las actualizaciones del firmware no son compatibles con esta conexión. Conéctate de otra forma o usa el [Programador web](https://flasher.meshtastic.org).

### OTA (por el aire) mediante Bluetooth

El método de actualización más habitual para usuarios de Android:

> ⚠️ **Advertencia:** Interrumpir una actualización del firmware puede dejar el nodo sin poder arrancar. Mantén el teléfono o el ordenador cerca y ambos dispositivos encendidos hasta que la actualización termine.

1. Asegúrate de que tu nodo está conectado por Bluetooth.
2. Ve a la pantalla de Actualización del firmware.
3. Elige **Estable**, **Alfa**, **Nocturna** o **Archivo local** y, a continuación, selecciona la versión del firmware que quieras.
4. Revisa la lista **Antes de actualizar, asegúrate de que:** que hay encima del botón: la radio está cargada o enchufada, el teléfono o el ordenador sigue cerca de ella y la aplicación permanece abierta hasta que termine. Por Wi-Fi, la segunda línea dice «tu teléfono o ordenador y el dispositivo siguen en la misma red», y por USB, «el cable sigue conectado».
5. Toca **Actualizar**. La actualización empieza al instante. Con **Borrar dispositivo durante la actualización** activado, aparece primero **¿Borrar y actualizar?**. Para **Archivo local**, el botón dice **Seleccionar archivo local** y abre el selector de archivos.
6. Espera a que la actualización termine. La pantalla indica el paso en el que está: **Preparando la radio**, **Enviando el firmware** y, después, **Reiniciando la radio**. Mientras la aplicación se comunica con la radio, **Detalles** muestra lo que está haciendo en ese momento.

![La lista de comprobación encima del botón Actualizar](../../assets/screenshots/firmware_checklist.png)

![Enviando el firmware, con el progreso de la transferencia](../../assets/screenshots/firmware_sending.png)

Mientras la actualización se descarga, procesa, sube o verifica, la pantalla permanece encendida. Durante una actualización, incluida la revisión del gestor de arranque, el botón atrás del sistema o el gesto y la flecha de la barra superior preguntan **¿Detener la actualización?** con **Detener** y **Seguir**. Un nodo que está a mitad de una actualización permanece en modo de actualización hasta que la termines o la recuperes. También puedes tocar **Jugar a Chirpy Hop** para jugar a un corto juego de carrera: toca para saltar y desliza hacia abajo para agacharte. El progreso de la actualización sigue visible encima del juego, y atrás vuelve a la pantalla de actualización. Cuando la actualización termina o falla, el juego se detiene y ofrece **Volver a la actualización**. Tu mejor puntuación se guarda en este dispositivo.

![El firmware buscando actualizaciones](../../assets/screenshots/firmware_checking.png)

Algunas placas se fabrican con un gestor de arranque que no admite una actualización por Bluetooth. En estos casos, la pantalla muestra una tarjeta de advertencia antes de empezar, con una sugerencia para la placa cuando existe. **No volver a mostrar para este dispositivo** la oculta para ese nodo. Cuando un gestor de arranque nRF de serie limita la velocidad de la subida, la pantalla lo indica durante la subida y de nuevo en la pantalla de éxito, con un enlace al Gestor de arranque nRF52 de Meshtastic, que hace las actualizaciones por Bluetooth mucho más rápidas.

#### Borrar dispositivo durante la actualización

Cuando la aplicación lo ofrece, aparece un interruptor **Borrar dispositivo durante la actualización** encima del botón de actualizar. Es una opción que se activa para cada actualización y nunca se recuerda.

| Método | Qué hace el borrado |
|---|---|
| OTA por BLE / Wi-Fi | Restablece de fábrica el dispositivo cuando la actualización está verificada. Se eliminan todos los ajustes y el emparejamiento Bluetooth. |
| USB | Borra por completo la memoria flash del dispositivo y, después, instala desde cero el firmware seleccionado. |

No se ofrece para un archivo de firmware local ni durante una actualización de recuperación; el borrado por USB sigue la secuencia de mantenimiento que aparece más abajo (Android y escritorio). Por USB solo se ofrece en nodos nRF52 y RP2040, y cuando la aplicación no puede borrar uno con seguridad, el interruptor aparece desactivado con el motivo. Después, el dispositivo hay que configurarlo y emparejarlo otra vez.

### Hardware desconocido: elegir el tipo

Cuando la aplicación no puede saber qué hardware es (una placa casera / PRIVATE_HW, o un puerto o dispositivo elegido sin conexión), la pantalla de actualización muestra los botones **ESP32**, **nRF52** y **RP2040**. La elección decide qué instalador se usa; después eliges tu propio archivo. Un tipo que no se puede grabar por la conexión actual aparece en gris. Todas las versiones (por cable, cuando el sistema lo permite). Sin conexión, los botones aparecen solo después de elegir **No está en la lista (DIY u otro)** al final de la lista de modelos. La pregunta y esa opción aparecen solo con el archivo local, porque para una placa así no hay nada que descargar.

### ESP32 por Bluetooth sin conexión con la aplicación

Un ESP32 que funciona y que no está conectado a la aplicación se puede elegir en la lista de dispositivos Bluetooth (pestaña «Otro dispositivo»), indicando su modelo, y grabar con un archivo. La aplicación envía entonces al dispositivo el comando de modo OTA directamente y escribe el archivo por Bluetooth.

Solo funciona si el dispositivo ya tiene una partición OTA (depende de cómo se instaló; la aplicación no puede cambiarlo). Sin ella, el dispositivo lo rechaza y no se cambia nada. Tampoco funciona en un dispositivo con el modo gestionado activado. Si no hay partición OTA, conecta el dispositivo con un cable y haz una instalación completa en la aplicación (archivo de fábrica / completo, también tu propio archivo completo de nuestra distribución). Una instalación completa borra los ajustes, los canales y las claves, así que guarda antes una copia de seguridad de tus datos. Después de eso, la partición OTA ya está.

### OTA por Wi-Fi (ESP32 conectado a la red)

Cuando un nodo ESP32 está conectado por la red en lugar de por Bluetooth, la aplicación ofrece **OTA por Wi-Fi**, que envía la misma actualización por TCP:

1. Conéctate al nodo por la red (consulta [Conexiones](connections)).
2. Abre la pantalla de Actualización del firmware y elige una versión.
3. Toca **Actualizar**. Mantén el nodo y tu teléfono o ordenador en la misma red durante toda la transferencia.

La OTA por Wi-Fi instala la imagen de aplicación del ESP32, un archivo `.bin`, en lugar del `.uf2` que usa una actualización por USB. La aplicación selecciona por ti el archivo correcto de la versión.

#### Primera vez en un ESP32 con firmware de MT_SW: el archivo completo (`-full.bin`)

La actualización por el aire (OTA) desde esta aplicación funciona en un ESP32 solo después de que hayas grabado una vez un archivo completo especial (`-full.bin`).

- Graba ese archivo desde una página web: el programador web original u otro. Grabarlo desde esta aplicación no funcionará.
- **Advertencia:** el archivo borra todos los ajustes del dispositivo. Primero haz una copia de seguridad de los ajustes, luego graba el archivo y después restaura los ajustes.
- Después de eso, cada siguiente actualización por Wi-Fi funciona desde esta aplicación.
- Si ya grabaste el firmware original con el programador web y usaste la opción de borrado, ya está cubierto y puedes actualizar de inmediato.
- Si necesitas un `-full.bin` para tu dispositivo, pide ayuda al equipo de MT_SW e indícales qué hardware tienes.

La misma información aparece en la pantalla de Actualización del firmware cuando eliges **Archivo local** para un ESP32.

### ESP32 por USB (Android y escritorio)

**Elección y herramientas:** «Actualización de software» o «Instalación completa»; los ajustes avanzados están detrás del engranaje.

**Herramientas del ESP32 (Android y escritorio).** Copia de seguridad automática de los ajustes antes de grabar (se puede desactivar), comprobación de que el archivo cabe en la partición, copia de seguridad completa de la memoria en un archivo, información del chip y un monitor serie. No probado en un dispositivo. Las copias de seguridad contienen las claves del dispositivo; no las compartas.

**Más opciones USB del ESP32.** Detrás del engranaje del ESP32: subida comprimida (activada por defecto), velocidad de hasta 921600, direcciones preparadas para archivos adicionales y borrado de la memoria con confirmación. El tamaño de la memoria flash se lee del chip. No probado en un dispositivo.

**Instalación limpia desde una versión por USB.** Con la instalación completa activada, la aplicación descarga ella misma el archivo .factory.bin del dispositivo. No probado en un dispositivo.

Conecta el dispositivo con un cable y conéctate a él por USB. Un archivo de aplicación normal graba solo la aplicación. Los archivos de fábrica y completos necesitan «Instalación completa». El modo avanzado permite una dirección, más archivos, borrar la memoria flash (solo instalación completa) y una escritura más rápida. En iPhone/iPad no está permitido.

### Actualización por USB dentro de la aplicación

Cuando tu nodo nRF52 o RP2040 está conectado por **USB/serie** (en lugar de por Bluetooth), la pantalla de Actualización del firmware ofrece **Transferencia de archivos USB**. La aplicación reinicia el dispositivo en modo de actualización y después muestra **Actualizar por USB** como pasos numerados: el primero, poner la radio en modo de actualización, ya está hecho, y **Elegir unidad** pide la unidad del dispositivo; a continuación, la aplicación escribe en ella el archivo `.uf2`. En escritorio, ese paso dice **Guardar firmware** y guarda el archivo mediante un selector de archivos. Esta opción aparece solo con una conexión USB/serie. No está disponible por Bluetooth, y los nodos ESP32 no tienen ruta de actualización por USB en la aplicación.

![Actualizar por USB como pasos numerados, tal como los muestra el escritorio](../../assets/screenshots/firmware_usb_steps.png)

La aplicación web hace la misma actualización por Web Serial: reinicia el nodo en modo DFU y guarda el `.uf2` mediante el diálogo de guardado del navegador; elige allí la unidad DFU del nodo. Cuando el navegador no tiene diálogo de guardado, el archivo llega como descarga, y la actualización termina solo cuando lo copias en esa unidad. Es la única actualización que ofrece la aplicación web; las actualizaciones por Bluetooth y los nodos ESP32 necesitan la aplicación de Android o de escritorio, o el [Programador web](https://flasher.meshtastic.org). La lista de versiones solo se descarga en los sitios que el servidor del firmware permite, así que una copia autoalojada de la aplicación web se actualiza desde un archivo local.

Un gestor de arranque nRF de proveedor suministrado como `.zip` (por ejemplo, RAK WisBlock RAK4631) no se puede copiar a la unidad. Usa la actualización del gestor de arranque de la aplicación, o graba el `.zip` con una herramienta DFU serie como `adafruit-nrfutil`. Un gestor de arranque suministrado como `update-....uf2` **sí** se puede instalar copiándolo en la unidad; así funciona la propia actualización del gestor de arranque de la aplicación. La aplicación muestra una sugerencia cuando corresponde la ruta solo serie.

### Borrado de fábrica y actualización del gestor de arranque

Con una conexión **USB/serie**, los dispositivos nRF52 y RP2040 se pueden borrar como parte de una actualización; esa es la opción **Borrar dispositivo durante la actualización** descrita antes en esta página. Los dispositivos nRF52 ofrecen además **Actualizar el gestor de arranque** cuando hay publicado un gestor de arranque actualizado para la placa; los dispositivos RP2040 no ejecutan ningún gestor de arranque de Adafruit, así que nunca lo ven. La actualización instala el [Gestor de arranque nRF52 de Meshtastic](https://github.com/meshtastic/nRF52_Bootloader) indicado en la tarjeta.

Ambas cosas funcionan en Android y en escritorio (en escritorio eliges la carpeta de la unidad del dispositivo). iPhone/iPad no las tienen: usa el [Programador web](https://flasher.meshtastic.org) en un ordenador.

Selecciona una versión del firmware antes de cualquiera de las dos: la aplicación oculta ambas hasta que se elige una versión, porque el firmware se reinstala después de borrar el dispositivo o de escribir el nuevo gestor de arranque.

Tanto un borrado por USB como una actualización del gestor de arranque escriben dos archivos seguidos, así que se te pide elegir la unidad de actualización del dispositivo dos veces: una para la imagen de borrado o del gestor de arranque, y otra después para el firmware. Cada paso muestra sus pasos numerados. Un borrado empieza en cuanto tocas **Elegir unidad** y seleccionas la unidad; una actualización del gestor de arranque muestra primero las versiones instalada y más reciente, y no escribe nada hasta que tocas **Instalar gestor de arranque**. **Omitir** reinstala el firmware sin él.

La aplicación lee `INFO_UF2.TXT` de la unidad que seleccionas para confirmar que es realmente la unidad de actualización del dispositivo y para identificar la placa antes de escribir nada.

Para una actualización del gestor de arranque, la aplicación también lee del `INFO_UF2.TXT` la versión del gestor de arranque instalada y la muestra junto a la versión más reciente antes de escribir nada. Cuando el firmware en ejecución no informa de su gestor de arranque, la versión instalada solo aparece cuando el dispositivo se ha reiniciado en modo de actualización. Si las dos coinciden, el gestor de arranque se deja como está: toca **Siguiente** para reinstalar el firmware. Si no coinciden, elige **Instalar gestor de arranque** para escribirlo, o **Omitir** para reinstalar el firmware sin cambiarlo.

![El gestor de arranque instalado y el más reciente antes de escribir nada](../../assets/screenshots/firmware_bootloader_review.png)

En nRF52, la aplicación debe saber, antes de empezar, qué pila Bluetooth usa tu dispositivo, porque no puede leer el gestor de arranque hasta que el dispositivo se ha reiniciado. Si no puede confirmar la pila, se niega a borrar y te remite al [Programador web](https://flasher.meshtastic.org). En el Programador web, elegir la pila Bluetooth equivocada puede dejar el nodo recuperable solo con un programador de hardware.

Cuando la unidad es legible, el borrado de un dispositivo nRF52 depende de su gestor de arranque:

- **Los gestores de arranque nuevos se borran solos.** Un gestor de arranque que anuncia compatibilidad con el borrado de fábrica en `INFO_UF2.TXT` (OTAFIX 2.4 y posteriores) acepta un único archivo de borrado, independiente de la placa. El gestor de arranque elimina tus ajustes, canales, claves y la lista de nodos guardada, deja el firmware instalado en su sitio y vuelve como unidad de actualización al cabo de uno o dos segundos para el archivo de firmware. En esta ruta no hay ninguna elección de pila Bluetooth que pueda equivocarse.
- **Los gestores de arranque antiguos necesitan un borrado específico de la pila Bluetooth.** En estos, la aplicación escribe un pequeño programa de borrado adaptado a la pila Bluetooth de tu dispositivo y después lo ejecuta por el puerto serie. Si la unidad informa de una pila distinta de la esperada, la aplicación se niega en lugar de adivinar.

La aplicación elige la ruta según lo que informa la unidad; tú no la eliges.

Igual que por Bluetooth, **Actualizar el gestor de arranque** pregunta qué gestor de arranque instalar (ver abajo) y qué volver a poner: **tu propio archivo .uf2** o la versión oficial, que solo se escribe cuando la eliges, después de una advertencia.

### Versión del gestor de arranque y actualización por Bluetooth

Un nodo nRF52 con firmware que informa de la versión de su gestor de arranque la muestra mientras funciona. La tarjeta del dispositivo en la pantalla de firmware muestra entonces una fila **Gestor de arranque** con la versión más reciente al lado, en cualquier conexión. Todo gestor de arranque anterior a la 2.6.0 informa el mismo valor, así que estos aparecen como **Gestor de arranque: anterior a la 2.6.0**. Un nodo que no informa de ninguna versión no muestra la fila.

La pantalla ofrece **Actualizar el gestor de arranque** por Bluetooth cuando se cumplen todas estas condiciones:

- el nodo está conectado por Bluetooth

Después de tocar el botón, eliges **qué gestor de arranque** instalar:

- **Última versión** (predeterminada). Si el dispositivo ya la tiene, no se escribe nada.
- **Otra versión**, incluidas las antiguas, de la lista de versiones leída de internet; la descarga se comprueba con su suma de verificación.
- **Archivo de gestor de arranque propio**: `.zip` por Bluetooth, `.uf2` por USB.

El último paquete de gestor de arranque descargado se queda en la aplicación: se puede volver a instalar el mismo sin internet, y la lista de versiones de la última descarga sigue disponible. El firmware original se sigue descargando de internet.

En la pantalla de actualización, **Gestores de arranque guardados** guarda paquetes para hasta 5 modelos (una versión por modelo) para lugares sin internet. Un paquete guardado se usa automáticamente. Cuando sale una versión más nueva, **Actualizar** la descarga para los modelos guardados, **Reemplazar** cambia un modelo por otro y **Eliminar** libera un hueco. Trae tu propio archivo de firmware.

Al guardar eliges el **modelo y la versión**. Cuando sale una más nueva, la pantalla de actualización pregunta si descargarla para todos los modelos guardados, para uno, o si dejarlo para más tarde. **Gestor de arranque manual** (una placa nRF52 casera o sin modelo conocido) te permite elegir un modelo y una versión, descargarla una vez o guardarla, e instalarla con tu propio archivo de firmware. El nombre del modelo no se comprueba en ese caso: una elección equivocada puede dejar el dispositivo inservible.

**nRF por cable** (Android y escritorio): con un dispositivo nRF52, conectado o elegido de la lista, la pantalla de actualización ofrece **Actualizar gestor de arranque** y **Borrar** (solo borrar, o borrar e instalar el firmware). La aplicación reinicia el dispositivo en modo de actualización por sí misma (conectado, o elegido de la lista de puertos); si no aparece ninguna unidad, pulsa RESET dos veces. Después elige la unidad. Por Bluetooth también se puede instalar un gestor de arranque en un dispositivo elegido sin conexión (**Actualizar gestor de arranque**).

**Borrado de nRF52 por Bluetooth (todas las versiones).** El botón **Borrar** funciona también por Bluetooth, también en iPhone/iPad y sin internet: la aplicación envía su propio pequeño programa, que borra ajustes, canales, claves, la lista de nodos y los emparejamientos de un nRF52840, y después instala el firmware o deja el dispositivo en modo de actualización. El gestor de arranque no se toca; la memoria externa no se borra. Antes de cualquier borrado (también por cable) la aplicación pregunta una segunda vez y tienes que marcar una casilla. No probado en un dispositivo.

Actualización: un dispositivo que se reinicia mientras se escribe en la unidad ya no se informa como fallo; aparece una sugerencia para desenchufar el USB durante una actualización del gestor de arranque. Calidad del aire: índices de COV y NOx.

Hasta 5 versiones oficiales del firmware se pueden guardar para el campo debajo del engranaje de la pantalla de actualización; por cable, la aplicación ofrece instalar el firmware después del gestor de arranque.

Los archivos de borrado se guardan junto con los gestores de arranque, debajo del engranaje.

La pantalla tiene un único botón **Actualizar el gestor de arranque**; elegir el modelo y la versión a mano se abre desde su ventana (al instante por Bluetooth). **Borrar** aparece en gris cuando no se puede usar.

Por Bluetooth, el botón **Actualizar el gestor de arranque** reinicia el dispositivo en modo de actualización por sí mismo (todas las versiones).

Los gestores de arranque guardados se abren desde el **engranaje** de la barra superior de la pantalla de actualización, con cualquier dispositivo (también ESP32) o sin ninguno.

**Advertencia:** un gestor de arranque equivocado, dañado o más antiguo puede dejar el dispositivo inservible de forma permanente. Otra versión o un archivo propio necesitan «Entiendo el riesgo». La aplicación no puede comprobar que tu archivo propio encaja con la placa.

La aplicación también pregunta qué instalar después del gestor de arranque: **tu propio archivo OTA .zip** o la versión original. La original se instala solo cuando la eliges, tras una advertencia de que otro firmware (por ejemplo MT_SW_FIRMWARE) perdería algunas funciones. Cuando el dispositivo ejecuta un firmware más nuevo que los oficiales, solo se ofrece tu propio archivo.

Desenchufa el cable USB antes de empezar. Con un cable conectado, el nuevo gestor de arranque aparece como unidad de actualización, no por Bluetooth, y la aplicación no puede enviar el firmware.

La aplicación envía el nuevo gestor de arranque por Bluetooth y después instala tu archivo o la versión original, porque al escribir el gestor de arranque se borra. Toda la actualización tarda unos 10 minutos. Después, la fila **Gestor de arranque** muestra la última versión.

Antes de escribir, la aplicación verifica la descarga y lee el nombre de la placa del gestor de arranque. Si el paquete no supera la verificación, no se escribe nada. Por Bluetooth, la actualización solo funciona con un gestor de arranque que use DFU heredado. En cualquier otro caso, la actualización se detiene sin escribir nada y la aplicación intenta devolver el nodo a su firmware. Si se queda en modo de actualización, consulta [Actualización bloqueada](#actualización-bloqueada). Si el gestor de arranque indica otra placa o ninguna, no se escribe nada y el nodo se reinicia con su firmware.

Un nodo que no vuelve por Bluetooth después de escribir el gestor de arranque se puede terminar de cualquiera de las dos formas: instalar el firmware desde su unidad de actualización por USB, o desenchufarlo, reiniciarlo y usar **Reanudar la actualización del firmware** en la pestaña **Conexión**.

### Lo que hace el gestor de arranque nRF52

La versión 2.6.0 y posteriores del Gestor de arranque nRF52 de Meshtastic hace lo siguiente mientras la unidad de actualización está activa.

- **Copia de seguridad.** `CURRENT.UF2` en la unidad es una copia del firmware instalado. Cópialo fuera para hacer una copia de seguridad, o de vuelta a la unidad para reinstalar.
- **Pantalla.** En un nodo con pantalla, el título dice BOOTLOADER, ERASE, WRONG FILE o NO FIRMWARE, y una barra de progreso muestra la copia.
- **Informe de fallo.** Después de un fallo, el gestor de arranque lo registra una sola vez, y la aplicación muestra **El gestor de arranque informó de un fallo:** con los valores `id`, `pc` e `info` la primera vez que lee la unidad durante una actualización por USB.
- **Archivo equivocado.** Un archivo de firmware que la placa no puede aceptar se rechaza como WRONG FILE.
- **Copia interrumpida.** Si el cable se desconecta a mitad de la copia, el nodo se queda sin firmware. Vuelve a conectarlo y copia el firmware una vez más.
- **Inactivo.** Tras 6 minutos sin actividad de actualización, un nodo con firmware lo arranca. Un nodo sin firmware sigue esperando.
- **Placas de un solo botón.** La T1000-E y la MeshTracker X1 no tienen botón de reinicio. Mantén pulsado el botón unos 3 segundos mientras el nodo se enciende para entrar en modo de actualización. Expulsa la unidad desde el ordenador para salir sin copiar ningún archivo. La actualización por USB de la aplicación no necesita botón.

### Otras opciones de grabado

Para recuperación o cuando no están disponibles ni la OTA ni la actualización por USB de la aplicación:
- Usa el [Programador web de Meshtastic](https://flasher.meshtastic.org)
- O la [herramienta CLI de Meshtastic](https://meshtastic.org/docs/getting-started/flashing-firmware) en el escritorio

## Canales de versiones

| Canal | Descripción |
|-------|-------------|
| Estable | Recomendado para la mayoría de usuarios; versiones probadas |
| Alfa | Versiones de prueba; pueden contener errores |
| Archivo local | Graba un archivo de firmware que seleccionas tú mismo, en lugar de una versión descargada. El botón dice **Seleccionar archivo local**, y la aplicación pide que confirmes el nombre del archivo antes de grabar |

## Lista de comprobación previa a la actualización

Antes de actualizar:
- [ ] Batería por encima del 50 %, recomendado. La aplicación solo se niega a iniciar una actualización cuando el nodo informa del 10 % o menos
- [ ] Una conexión estable por el método con el que vas a actualizar: Bluetooth, Wi-Fi o USB
- [ ] Anota tus ajustes actuales (pueden restablecerse en los cambios de versión mayor)
- [ ] Revisa las notas de la versión por si hay cambios incompatibles
- [ ] Actualiza la propia aplicación MT_SW, antes de las actualizaciones del firmware o junto con ellas, para asegurar la compatibilidad

## Después de la actualización

Una vez escrito el firmware, la aplicación verifica la actualización y espera a que el dispositivo vuelva a estar en línea:

![Reiniciando la radio mientras la aplicación espera a que se vuelva a conectar](../../assets/screenshots/firmware_verifying.png)

Cuando la actualización tiene éxito:
- El nodo se reinicia automáticamente
- La conexión Bluetooth se restablece
- Comprueba que tus ajustes siguen intactos
- Confirma la nueva versión en la tarjeta de la radio, arriba de la pantalla de Actualización del firmware; también aparece en la página de detalles del nodo y en la pantalla de Conexiones

![Éxito de la actualización del firmware](../../assets/screenshots/firmware_success.png)

## Solución de problemas

### Actualización bloqueada

Si la actualización parece congelada:
- Dale un minuto. Después de escribir la imagen, la aplicación espera hasta **60 segundos** a que el nodo vuelva y comunique su nueva versión, así que es normal una pausa en el paso de verificación.
- Si sigue bloqueada después de eso, apaga y enciende el nodo.
- Vuelve a intentar la actualización.

El mensaje **Tiempo de verificación agotado. El dispositivo no se volvió a conectar a tiempo.** significa que la imagen se escribió, pero el nodo no volvió dentro de ese plazo. **Reintentar** vuelve a esperar al nodo sin escribir nada, y **Listo** cierra la pantalla. Si el nodo sigue sin volver, apágalo y enciéndelo, luego vuelve a abrir la pantalla de Actualización del firmware y comprueba la versión en la tarjeta de la radio antes de repetir la actualización.

### La actualización no terminó

Cuando una actualización se detiene, la pantalla muestra **La actualización no terminó** con lo que hay que hacer a continuación. Cuando la única explicación es un error técnico, dice que la actualización se detuvo antes de terminar, y **Detalles** muestra ese error. **Reintentar** vuelve a comprobar el nodo; cuando una actualización por Bluetooth lo dejó esperando en modo de actualización, la pantalla ofrece la actualización de recuperación.

![Error de la actualización del firmware](../../assets/screenshots/firmware_error.png)

### Tu radio no entró en modo de actualización

Una radio nRF52 con un gestor de arranque anterior a la 2.6.0 a menudo se reinicia directamente en su firmware cuando una actualización por Bluetooth le pide esperar en modo de actualización. La pantalla lo indica cuando se cumplen todas estas condiciones: la radio aceptó la petición de reinicio de la actualización por Bluetooth, ningún escaneo encontró después la radio en modo de actualización, su gestor de arranque es anterior a la 2.6.0 o no informa de versión, y la aplicación tiene un gestor de arranque más nuevo para esa placa. Actualiza el gestor de arranque por USB, y luego vuelve a intentar la actualización por Bluetooth: en Android, conecta la radio a la aplicación con un cable y toca **Actualizar gestor de arranque** en **Actualizaciones del firmware**; desde un ordenador, sigue [Actualizar el gestor de arranque nRF52](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), la guía que abre **Saber más**. Si el gestor de arranque ya está al día, olvida la radio en los ajustes Bluetooth del teléfono, vuelve a emparejarla y reintenta: un emparejamiento obsoleto también puede impedir que entre en modo de actualización.

### La radio no arranca después de la actualización

Una actualización por Bluetooth que se detiene a mitad puede dejar el nodo esperando en modo gestor de arranque. Mientras la aplicación está desconectada, la pestaña **Conexión** muestra entonces una tarjeta **Terminar la actualización** con el nombre del nodo. Toca **Reanudar la actualización del firmware** y mantén el nodo cerca para que la aplicación pueda volver a grabarlo, o descarta la tarjeta si la actualización no se puede terminar desde el teléfono.

Si la aplicación te indicó que la actualización por Bluetooth no pudo terminarse, sigue la instrucción que te dio: conecta el nodo por USB a un ordenador y guarda el firmware en su unidad de actualización. Una herramienta DFU serie como `adafruit-nrfutil` también funciona desde un ordenador. Un gestor de arranque nRF de serie no puede completar de forma fiable una actualización por el aire interrumpida.

En el Gestor de arranque nRF52 de Meshtastic 2.6.0 y posteriores, una actualización por Bluetooth interrumpida puede volver a empezar, y el lugar donde espera el nodo depende de su alimentación:

- Con batería, espera la actualización por Bluetooth, así que **Reanudar la actualización del firmware** puede llegar a él.
- Conectado a un ordenador, muestra NO FIRMWARE y aparece como su unidad de actualización, no por Bluetooth. Copia el archivo `.uf2` del firmware de tu placa en la unidad, o usa el [Programador web](https://flasher.meshtastic.org). Desconéctalo para reanudar por Bluetooth. La actualización por USB de la aplicación no puede empezar aquí.

Si no, cuando tu nodo no arranca:
1. Prueba a conectarlo por USB a un ordenador
2. Usa el programador web en modo de recuperación/DFU
3. Graba una versión del firmware que sepas que funciona
4. Consulta el Discord del proyecto original para los pasos de recuperación de tu dispositivo

### Avisos de compatibilidad

Al conectarse, la aplicación compara el firmware del nodo con dos umbrales y reacciona de forma distinta a cada uno:

| Versión del firmware | Qué ves | Qué ocurre |
|---|---|---|
| Por debajo de **2.3.15** | **Se requiere actualizar el firmware.** | La aplicación se desconecta del nodo. No trabaja con un firmware tan antiguo. |
| Desde **2.3.15** hasta, sin incluir, **2.5.14** | **Se requiere actualizar el firmware** | El nodo sigue conectado, pero el diálogo bloquea el resto de la aplicación hasta que se actualiza el firmware. Indica las versiones instalada, mínima y estable más reciente. **Actualizar firmware** abre la pantalla de Actualización del firmware; **Desconectar** desconecta el nodo. |
| **2.5.14** o más reciente | Nada | — |

Una cadena de versión que la aplicación no puede interpretar se ignora en lugar de tratarla como demasiado antigua, así que una lectura pasajera nunca desconecta un nodo que funciona.

## Temas relacionados

- [Conexiones](connections): reconectarse después de una actualización del firmware
- [Guía de grabación del firmware](https://meshtastic.org/docs/getting-started/flashing-firmware): recorrido completo de la grabación del firmware en meshtastic.org
- [Dispositivos compatibles](https://meshtastic.org/docs/hardware/devices): comprueba la compatibilidad del firmware por dispositivo
- [Preguntas frecuentes](https://meshtastic.org/docs/faq/): preguntas habituales en meshtastic.org
