---
title: Mensajes y canales
parent: Guía del usuario
nav_order: 3
last_updated: 2026-12-30
description: Envía y recibe mensajes, gestiona canales, configura el cifrado, busca en las conversaciones y usa el chat rápido, las reacciones y las acciones de mensaje.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Mensajes y canales

MT_SW admite dos modos de comunicación: **difusiones por canal** y **mensajes directos**.

## Canales

Los canales son grupos de comunicación compartidos. Todos los nodos configurados con la misma clave de canal pueden leer y enviar mensajes en ese canal.

### Canal predeterminado

Cada nodo de la malla incluye un canal **LongFast** predeterminado. Está cifrado con una clave predeterminada muy conocida, así que cualquiera en el mismo preajuste puede leerlo.

### Seguridad del canal

Cada canal muestra un icono de candado que indica lo bien protegido que está. Toca el icono para ver la misma explicación dentro de la aplicación.

| Icono | Qué significa |
|------|---------------|
| Candado cerrado verde | El canal está cifrado de forma segura, con una clave AES de 128 bits o de 256 bits. |
| Candado abierto amarillo | El canal no está cifrado de forma segura: no usa ninguna clave, o usa una clave de un solo byte muy conocida, y no transmite la ubicación precisa. |
| Candado abierto rojo | No está cifrado de forma segura, y el canal transmite datos de ubicación precisa. |
| Candado abierto rojo con insignia de advertencia | No está cifrado de forma segura, transmite datos de ubicación precisa y envía esos datos a internet por MQTT. |

La longitud de la clave por sí sola no cambia el icono: una clave de 128 bits y una de 256 bits muestran el candado verde.

> 🔒 **Seguridad:** Configura siempre una PSK única para las comunicaciones privadas. El canal predeterminado está abierto a propósito para que los nuevos usuarios puedan descubrir la malla, pero para cualquier cosa sensible debes crear un canal cifrado aparte.

### Añadir un canal

1. Conéctate a tu nodo. La fila **Canales** permanece en gris hasta que la aplicación tenga una conexión; consulta [Conexiones](connections).
2. Ve a **Ajustes** y toca **Canales** en **Configuración**.
3. Toca el botón **+** para añadir un canal. El editor se abre en la nueva entrada.
4. Escribe el nombre del canal y la **PSK**, y elige si el canal usa enlace de subida y de bajada de MQTT. Al poner nombre a un canal nuevo se genera una clave nueva de 256 bits; el icono de actualizar junto a **PSK** genera otra.
5. Toca **Guardar** para cerrar el editor. El cambio solo está en tu teléfono por ahora.
6. Toca **Enviar** al final de la lista de canales para escribir los cambios en el nodo. **Cancelar**, o salir de la pantalla sin tocar **Enviar**, descarta los cambios.
7. Opcional: comparte los canales con las personas que necesiten acceso; consulta [Compartir e importar canales](#compartir-e-importar-canales).

Al tocar un canal existente se abre el mismo editor, donde puedes cambiar el nombre, la PSK, el enlace de subida y de bajada de MQTT, y la precisión de la posición. En un canal que no está cifrado de forma segura, **Ubicación precisa** está desactivada y el control deslizante de precisión se detiene en 15 bits. En firmware 2.7.13 o posterior, el editor también tiene **Silenciar en la radio**, para tu propio nodo y mediante administración remota. Silencia el zumbador, el LED y las alertas en pantalla del canal en la radio, y sus notificaciones en todas las aplicaciones conectadas a él, salvo una alerta crítica o un mensaje que te mencione. Un mensaje con el carácter de campana sigue activando las alertas de campana de la radio, si están activadas. En la pestaña **Mensajes**, un canal así muestra el icono de silencio, y su diálogo **Silenciar notificaciones** indica que está silenciado en la radio. Un código de canal compartido nunca incluye un silencio, y una importación conserva los silencios que la aplicación leyó por última vez de tu nodo. Cada cambio en esta pantalla —añadir, editar, eliminar o arrastrar un canal a un nuevo orden— espera a **Enviar** de la misma forma.

### Compartir e importar canales

En la pantalla **Canales**, toca **Compartir canales** para mostrar un código QR y un enlace de los canales de tu nodo. En Android, al compartir el enlace también se adjunta el código QR como imagen. En el escritorio, **Guardar código QR** guarda el código como PNG, como ocurre en un navegador que no puede compartir texto. Elige qué hace el código en el nodo de la otra persona antes de entregarlo:

- **Reemplazar** sobrescribe todos los canales de su nodo con los tuyos y aplica tus ajustes de LoRa.
- **Añadir** conserva sus canales y ajustes de LoRa y añade los tuyos.

En un teléfono Android con Bluetooth, **Imprimir etiqueta** en ese diálogo imprime el código como etiqueta de canal en una impresora de etiquetas Niimbot D110 o B1, de la misma forma que un [contacto se imprime como etiqueta con nombre](nodes#imprimir-una-etiqueta-con-el-nombre). La etiqueta muestra el nombre del primer canal, su región y preajuste, e indica si escanearla añade canales o los reemplaza. Un conjunto de canales cuyo código QR sea demasiado denso para escanearse desde la etiqueta no se imprime; comparte menos canales para imprimirlo.

Para recibir los canales de otra persona, usa el botón de importar de la misma pantalla: **Escanear código QR de canales compartidos**, **Introducir URL de canales compartidos** o, en un teléfono con NFC, **Escanear canales compartidos por NFC**. El diálogo **Importar canales** muestra los canales entrantes. Un código creado con **Reemplazar** se abre con **Reemplazar** seleccionado, y un código creado con **Añadir** solo ofrece **Añadir**. Los controles **Reemplazar** y **Añadir** solo eligen el modo: no cambia nada en tu nodo hasta que toques **Reemplazar canales** o **Añadir canales**. Un canal que reenvía mensajes hacia o desde MQTT, o que comparte tu ubicación, lo indica en su fila.

- **Reemplazar** elimina los canales de tu nodo y después enumera cada ajuste de LoRa que va a cambiar. Los cambios en el envío y la recepción, como desactivar la transmisión, aparecen primero en su propio grupo.
- **Añadir** conserva los canales y ajustes de LoRa de tu nodo, te deja seleccionar los canales entrantes que quieras y muestra cuántas ranuras de canal están en uso. Si la selección no cabe, una línea indica cuántos canales nuevos debes desmarcar. Solo cuando tu nodo está lleno puedes desmarcar un canal que ya tenga para dejar espacio, y entonces una línea roja indica cuántos de tus canales se eliminarán. Un canal entrante con el mismo nombre que uno tuyo pero con una clave distinta se marca en su fila.

El título y los botones **Cancelar** y de confirmación permanecen visibles mientras la lista se desplaza. Si la importación falla, por ejemplo porque el nodo se desconectó, un mensaje lo indica con un botón **Reintentar**. Hasta que la aplicación lea los canales de tu nodo, el diálogo lo indica y ninguno de los botones de confirmación se puede tocar.

Un enlace de canal compartido en MT_SW desde otra aplicación, por sí solo, abre el mismo diálogo **Importar canales**. Cualquier otro texto compartido se abre como un mensaje para enviar.

### Canales archivados

Una conversación pertenece al canal en el que se mantuvo, no a la ranura que ocupaba ese canal. Cuando un canal sale de tu nodo —escaneas un QR de otro canal, reemplazas la clave de un canal o cambias el preajuste del módem—, su conversación se **archiva** en lugar de borrarse o fusionarse con lo que ocupe la ranura.

Una conversación archivada:

- permanece en la lista **Canales** con el nombre que tenía el canal, debajo de los canales de tu nodo, marcada con un icono de historial;
- conserva todo su historial de mensajes, con búsqueda como siempre;
- es de solo lectura: no puedes enviar, responder ni reaccionar, porque el canal ya no está en el nodo para enviar, y no se ofrece como destino para compartir;
- vuelve automáticamente si vuelves a añadir ese canal exacto, y sus mensajes regresan a la ranura activa.

Cambiar el preajuste del módem también archiva el canal: el preajuste forma parte de la identidad de un canal predeterminado, así que **LongFast** y **MediumFast** son canales distintos aunque ni el nombre ni la clave hayan cambiado. Cambiar solo la región no archiva nada.

Para eliminar definitivamente una conversación archivada, desliza el dedo hacia la izquierda en la lista de conversaciones, o mantenla pulsada y elimínala desde la barra de acciones.

## Mensajes directos

Los mensajes directos (MD) van a un nodo concreto. Cuando ambos nodos tienen la clave pública del otro, tu nodo cifra el mensaje con la clave pública del otro nodo, así que nadie más de la malla puede leerlo, ni siquiera los nodos que comparten tu canal. Un nodo con licencia (radioaficionado) nunca cifra: sus mensajes directos salen sin cifrar, legibles por cualquiera en alcance, y solo un nodo con licencia los acepta.

Salvo que tu nodo tenga licencia, debe tener ya la clave pública del otro nodo antes de poder enviarle un MD. Las claves viajan dentro de la información del nodo, que los nodos difunden periódicamente, así que la clave normalmente llega sola una vez que has recibido algo de ese nodo. Hasta que llegue, un nodo que tenga su propio par de claves —el predeterminado— rechaza el envío en lugar de recurrir al cifrado del canal, y el mensaje muestra **Clave del destinatario no disponible**.

Una conversación con clave pública lleva un icono de cifrado en su barra superior. Un candado cerrado verde significa que el mensaje directo está protegido con cifrado de clave pública; una clave tachada en rojo significa que la clave pública del nodo cambió y ya no coincide con la que tu nodo guardó. Toca el icono para ver los detalles. Este icono describe el cifrado de la conversación, así que mantiene los candados en todas las versiones de firmware en lugar de mostrar las insignias de firmado o verificado de la lista de nodos. Una respuesta que llega cifrada con una clave de canal en lugar de con cifrado de clave pública permanece en la misma conversación y lleva un candado abierto amarillo junto a sus detalles de señal; cualquiera que tenga esa clave de canal puede leerla. Mantén pulsado el mensaje para ver los detalles.

### Enviar un mensaje directo

1. Abre la pestaña **Mensajes** y selecciona una conversación, o mantén pulsado un nodo en la lista de nodos y elige **Mensaje**.
2. Escribe tu mensaje y toca **Enviar**.

Con un teclado físico, Intro envía el mensaje y Mayús+Intro inicia una nueva línea. La tecla Intro del teclado en pantalla siempre inicia una nueva línea.

### Gestionar la lista de conversaciones

La pestaña **Mensajes** muestra tus conversaciones. Cada fila muestra lo que necesitas ver de un vistazo, y puedes
actuar directamente sobre ella:

- **Los borradores no enviados se conservan.** Escribe en una conversación y sal sin enviar, y el texto seguirá allí
  cuando vuelvas. La fila lo muestra como `Borrador: …` en lugar del último mensaje; un borrador no enviado es lo que la
  fila está esperando *de ti*.
- **Insignia de no leídos.** Aparece un contador en la fila hasta que abras la conversación.
- **Desliza a la derecha para silenciar** (desliza de nuevo para reactivar) y **desliza a la izquierda para eliminar**.
  Un deslizamiento silencia hasta que lo reactives. Eliminar pide confirmación; silenciar muestra una barra con **Deshacer**.
  Estos silencios son los del teléfono; un canal silenciado en la radio sigue silenciado
  hasta que desactives **Silenciar en la radio** en el [editor de canales](#añadir-un-canal).
- **Mantén pulsado para seleccionar** una o varias conversaciones, y luego usa la barra de acciones para
  **Fijar**, **Marcar como no leído**, silenciarlas o eliminarlas a la vez. El silencio de la barra de acciones
  abre **Silenciar notificaciones**, donde eliges **8 horas**, **1 semana** o **Siempre**, o **Reactivar**.
  Cuando todas las conversaciones seleccionadas ya están fijadas, **Fijar** se convierte en **Desfijar**.
  Las conversaciones fijadas llevan una marca de fijado y suben a la parte superior de **su propia sección**.
- **El icono (i) en la parte superior de la lista** abre una guía breve: qué hacen tocar, mantener pulsado y deslizar, cómo silenciar y qué significan las etiquetas de entrega.
- **Las duraciones de silencio son las mismas en todas partes:** 1 hora, 24 horas, 2 días, 1 semana, 2 semanas, 1 mes o siempre (chats privados, canales y un dispositivo en un canal). Los silencios antiguos de 8 horas siguen funcionando hasta que caducan. Los mensajes silenciados se siguen guardando; solo se desactivan las notificaciones y el sonido.
- **La lista se divide en Canales y Mensajes directos**, cada uno con un encabezado plegable y cada uno
  ordenado de forma independiente, de modo que un mensaje directo fijado sube dentro de su propia sección,
  no por encima de la sección de Canales.

### Burbujas de conversación

En Android 11 y posteriores, una notificación de mensaje puede abrirse como una **burbuja** flotante que
permanece sobre cualquier otra cosa que estés haciendo. Toca el icono de burbuja en la notificación para
promover una conversación; Android recuerda la elección por conversación, y los ajustes de
Burbujas del sistema determinan si se ofrecen.

### Estados del mensaje

Una etiqueta de estado aparece solo debajo de **tus propios** mensajes salientes (los mensajes entrantes de otras personas no muestran etiqueta de estado):

| Estado | Significado |
|-------|---------|
| Enviando... | En cola o ya entregado a tu nodo, sin resolver todavía en ningún sentido. Ambas fases comparten este texto, pero el icono y el color cambian a medida que avanza: una nube amarilla de subida mientras está en cola, una flecha azul cuando tu nodo lo tiene |
| Entregado al destinatario | Llegó un acuse de recibo para un mensaje directo |
| Entregado al destinatario · verificado | La confirmación más sólida. El acuse incluía una prueba que solo el destinatario podía haber producido. Requiere firmware 2.8.1 o posterior |
| Fallo en la prueba de entrega | Algo confirmó el mensaje sin la clave que solo tiene el destinatario, así que el acuse no demuestra que el destinatario lo recibiera |
| Entregado a la malla | En una difusión por canal, el mensaje llegó a la malla (las difusiones no tienen acuse por destinatario) |
| Retransmitido, sin confirmar por el destinatario | En un mensaje directo, se muestra en un color de advertencia: el mensaje fue retransmitido, pero aún no ha llegado ningún acuse |
| Enrutando por la cadena SF++... | Enrutado o almacenado en búfer por la cadena Store & Forward Plus Plus |
| Confirmado en la cadena SF++ | Entrega confirmada mediante la cadena SF++ |
| Error | La entrega falló: toca el estado para ver el motivo concreto (consulta [Errores de entrega](#errores-de-entrega)) |

Toca el estado bajo cualquier mensaje que hayas enviado para abrir sus detalles de entrega. Para un mensaje fallido, o un mensaje directo marcado como **Retransmitido, sin confirmar por el destinatario**, elige **Reenviar** para enviarlo de nuevo. El mensaje conserva su lugar en la conversación y su estado vuelve a empezar. **Reenviar** no se ofrece para **Canal/clave no coinciden** o **El mensaje es demasiado grande para enviarse**, que un segundo intento no puede arreglar, ni en una conversación archivada.

El mismo diálogo indica el nodo que retransmitió: para un mensaje de canal, el nodo que lo retransmitió, y para un mensaje directo, el nodo que retransmitió el acuse de vuelta, como **Acuse retransmitido por Ridge (0x5A)**. Un paquete solo transporta el último byte del ID de nodo del retransmisor, así que el nombre es la mejor coincidencia de la aplicación entre los nodos que conoce y puede ser erróneo. No aparece ninguna línea cuando no se registró ningún retransmisor, cuando el acuse volvió directamente desde el destinatario o cuando tu nodo lo recibió por MQTT. Un acuse que cruzó un puente MQTT y luego llegó a tu nodo por LoRa indica su último retransmisor LoRa, si tu nodo tiene firmware 2.7.5 o posterior.

### Errores de entrega

Cuando un mensaje no se entrega, el indicador de error muestra qué salió mal:

| Error | Significado | Qué hacer |
|-------|---------|------------|
| Sin ruta | No existe ningún camino hasta el nodo de destino | El destinatario puede estar desconectado o fuera del alcance de la malla. Inténtalo más tarde o acércate. |
| Sin interfaz de radio | No hay ninguna interfaz de radio disponible para enviar | Comprueba que tu nodo está conectado y disponible. |
| Fallo al entregar a la malla | Se agotaron los reintentos. La misma etiqueta cubre tres causas: un relé que rechaza (NAK), un simple tiempo de espera agotado y quedarse sin retransmisiones. Un mensaje que un relé ya confirmó mantiene **Entregado a la malla** o **Retransmitido, sin confirmar por el destinatario** cuando se agotan sus retransmisiones | Acércate, mejora la señal o espera a que mejoren las condiciones. Toca el error para ver la causa concreta. |
| Límite de frecuencia | La malla te limita porque envías demasiado rápido | Espera antes de volver a enviar. |
| No autorizado | El destino rechazó la solicitud | Comprueba que tienes el canal y las claves correctos para ese nodo. |
| El destinatario necesita tu clave | El cifrado del mensaje directo no pudo completarse porque el otro nodo aún no tiene tu clave pública | Intercambia la información del nodo: la clave viaja con ella. Es habitual en un primer MD a un contacto nuevo. |
| Clave del destinatario no disponible | No tienes la clave pública del destinatario | Espera a que llegue la información de su nodo, o pídele que la difunda. |
| No se pudo enviar el mensaje cifrado | El cifrado falló para este mensaje directo | Verifica que ambos nodos hayan intercambiado claves y tengan firmware compatible. |
| Sesión de administración caducada | Una sesión de administración remota agotó el tiempo | Vuelve a abrir los ajustes del nodo remoto para iniciar una nueva sesión. |
| Clave de administración no autorizada | El nodo de destino no acepta tu clave de administración | Verifica que la clave de administración coincida en ambos nodos. |
| Canal/clave no coinciden | El canal o la clave del destino no coinciden | Verifica que ambos nodos compartan el mismo canal y la misma PSK. |
| El mensaje es demasiado grande para enviarse | El mensaje supera el tamaño máximo de carga | Acorta el mensaje e inténtalo de nuevo. |
| Sin respuesta de la aplicación | La aplicación o el complemento no respondió a la solicitud | Reintenta o revisa el estado de la aplicación o el módulo de destino. |
| Límite de ciclo de trabajo | Se alcanzó el límite de tiempo de emisión regional | Espera a que se reinicie la ventana del ciclo de trabajo. |
| Solicitud no válida | Solicitud mal formada o no válida | Reintenta tras actualizar o reiniciar la aplicación si el problema persiste. |

> 💡 **Consejo:** La mayoría de los errores de entrega se resuelven solos. Si un nodo es alcanzable de forma intermitente, la malla reintentará. Ante errores de **Sin ruta** persistentes, comprueba que los nodos Router intermedios estén en línea.

## Funciones de mensajes

### Chat rápido

Mensajes preconfigurados para una comunicación rápida, útiles cuando escribir resulta poco práctico (guantes, pantalla pequeña, urgencia):

- La fila de chat rápido está oculta hasta que la actives. Abre una conversación, toca el menú de desbordamiento en la barra superior y luego toca **Mostrar menú de chat rápido**. **Ocultar menú de chat rápido** vuelve a guardar la fila.
- La fila incluye una entrada integrada: el timbre de alerta 🔔. Añade un mensaje de alerta que incluye un carácter de campana, que los clientes compatibles marcan como alerta. Todos los demás botones de la fila los has creado tú.
- Añade, edita, reordena y elimina tus propias entradas desde el mismo menú de desbordamiento: toca **Opciones de chat rápido**.

![Opción de chat rápido](../../assets/screenshots/messages_quick_chat.png)

Cada entrada de chat rápido tiene un **Nombre**, que es la etiqueta del botón, limitada a cinco caracteres, siempre en mayúsculas y rellenada automáticamente a partir del texto del mensaje, y el **Mensaje** que envía. Un interruptor decide qué hace el botón al tocarlo. Una entrada nueva empieza con **Enviar al instante**, así que al tocarla el mensaje se envía enseguida; desactiva el interruptor y la etiqueta cambia a **Añadir al mensaje**, que pone el texto en el campo de entrada para que lo edites antes.

![Diálogo de chat rápido nuevo con nombre, mensaje y el interruptor de enviar al instante](../../assets/screenshots/messages_edit_quick_chat.png)

### Buscar mensajes

La búsqueda abarca todo el historial de cualquier conversación, desde la pantalla de chat:

1. Abre una conversación (un canal o un mensaje directo).
2. Toca el **icono de búsqueda** en la barra superior.
3. Escribe en el campo **Buscar mensajes…**. La búsqueda se ejecuta mientras escribes, en todos los mensajes guardados de esa conversación.
4. Usa el contador de resultados **N / M** y las **flechas anterior / siguiente** para saltar entre coincidencias, que quedan resaltadas en la conversación.

![Barra de búsqueda de mensajes con contador de resultados y flechas anterior/siguiente](../../assets/screenshots/messages_search_bar.png)

La búsqueda se limita a la conversación desde la que la abriste y no llega a otros canales ni contactos. Busca en los mensajes guardados en tu teléfono, así que funciona sin conexión.

### Filtro de mensajes

El menú de desbordamiento de la conversación también da acceso al filtro de mensajes, que oculta los mensajes que contienen palabras que indiques. **Filtro de mensajes** abre sus ajustes, **Mostrar N filtrados** revela lo que ocultó en esta conversación, y **Desactivar filtro aquí** lo apaga solo para esta conversación. Consulta [Ajustes — Módulos y administración](settings-module-admin) para ver la lista de palabras.

### Burbujas de mensaje

Los mensajes aparecen como burbujas de chat: los enviados a la derecha y los recibidos a la izquierda. Cada burbuja muestra el remitente, la hora y el estado de entrega. Los mensajes con respuestas incluyen una vista previa citada del mensaje original encima de la respuesta.

### Formato de texto

Los mensajes admiten **Markdown** básico en línea. Los mensajes recibidos muestran el estilo sin los caracteres de sintaxis:

| Tipo | Sintaxis | Se muestra como |
|------|--------|------------|
| Negrita | `**negrita**` | **negrita** |
| Cursiva | `*cursiva*` | *cursiva* |
| Tachado | `~~tachado~~` | ~~tachado~~ |
| Código en línea | `` `código` `` | `código` en monoespacio |
| Enlace | `[etiqueta](https://example.com)` | una **etiqueta** que se puede tocar |

Al redactar, enfoca el campo del mensaje y escribe al menos tres caracteres para mostrar una **barra de formato** debajo de la entrada. Selecciona un texto y toca un estilo para envolverlo (toca de nuevo para quitarlo); sin selección, un estilo inserta un par vacío con el cursor entre los marcadores. El botón de enlace abre un diálogo para escribir una URL. Mientras escribes, el campo muestra el texto con estilo, pero el mensaje que envías sigue conteniendo los caracteres de Markdown.

El formato viaja en la malla como caracteres literales, los mismos bytes que envía el cliente de Apple. Los clientes que no admiten Markdown (aplicaciones antiguas, clientes de firmware simple) muestran los caracteres `**`/`~~` tal cual. Las URL, direcciones de correo y números de teléfono se enlazan automáticamente, con o sin Markdown.

### Menciones

Escribe `@` al redactar para mencionar un nodo: un selector sugiere contactos que coinciden mientras escribes. En un mensaje recibido, una mención aparece como una etiqueta resaltada con el nombre del nodo; tócala para ir directamente a la página de detalles de ese nodo.

### Reacciones

Reacciona a los mensajes con emojis:
- **Mantén pulsado** un mensaje —o tócalo dos veces— para mostrar una barra de reacción rápida encima de la burbuja. Abrir la barra no envía nada.
- La barra se lee de izquierda a derecha: **Más acciones del mensaje** (los tres puntos), **Más reacciones** (añadir) y, después, tus emojis más usados, el más usado justo al lado del botón de añadir.
- Toca un emoji de la barra para enviarlo; toca **Más reacciones** para abrir el selector completo,
  o cualquier lugar fuera de la barra para cerrarla sin enviar.
  Una reacción es un paquete real de la malla, así que solo se envía cuando eliges un emoji.
- Las reacciones aparecen debajo de la burbuja del mensaje.
- Varias personas pueden reaccionar al mismo mensaje.
- Puedes reaccionar a tus propios mensajes o a los de otros.
- Mantén pulsada una insignia de reacción para abrir la misma barra.
- Toca una insignia de reacción para ver quién reaccionó. Una reacción recibida indica el nodo que la retransmitió, y los detalles de entrega de tu propia reacción indican el relé de la misma forma que un mensaje enviado.

![Insignias de reacción con emojis mostradas debajo de un mensaje](../../assets/screenshots/messages_reaction.png)

Las reacciones usan menos ancho de banda de la malla que los mensajes de texto completos.

### Responder

**Desliza un mensaje hacia la derecha** para responderlo: el redactor se abre con ese mensaje citado.
Al pasar el umbral de respuesta se activa la acción; si lo sueltas antes, vuelve a su sitio sin enviar nada.
Responder también está en la hoja de acciones, a la que se llega manteniendo pulsado y luego tocando **Más acciones del mensaje**.

### Separadores de día

Los mensajes se agrupan por día. El separador encima del primer mensaje de cada día dice **Hoy**
o **Ayer** para los dos días más recientes, y la fecha en sí para los anteriores.

### Ir a lo más reciente

Al desplazarte hacia atrás por una conversación aparece un control para ir a lo más reciente. Cuando llegan mensajes
mientras estás desplazado hacia arriba, indica el remitente más reciente y añade un contador de los otros mensajes sin leer.
Ese contador cuenta mensajes, no personas:
cinco sin leer de una sola persona aparece como su nombre **+4**.

### Acciones del mensaje

Mantén pulsado o toca dos veces un mensaje para abrir la barra de reacción rápida, y luego toca **Más acciones del mensaje**
(el icono de desbordamiento de esa barra) para abrir la hoja de acciones. La fila de emojis recorre la parte superior de la
hoja: ahí están las reacciones. Debajo, aparece **Firmado · verificado** en un mensaje cuya firma tu nodo comprobó con la clave
del remitente, y **Entrega verificada**, **Fallo en la prueba de entrega** o **Prueba de entrega sin comprobar** aparece
cuando el acuse de tu mensaje incluyó una prueba de entrega. Después vienen la hora del mensaje y el estado de entrega, y en
un mensaje recibido, el nodo que te lo retransmitió, como **Retransmitido por Ridge (0x5A)**.
No se muestra ningún relé para un mensaje recibido directamente de su remitente ni para uno que tu nodo recibió por MQTT. Un mensaje que cruzó un puente
MQTT y luego llegó a tu nodo por LoRa muestra su último relé LoRa,
si tu nodo tiene firmware 2.7.5 o posterior. Después,
estas acciones:

- **Responder**: cita el mensaje en tu respuesta.
- **Copiar**: copia el texto del mensaje al portapapeles.
- **Traducir**: traduce un mensaje recibido al idioma de tu dispositivo y alterna entre el texto original y el traducido (solo en la versión de Google Play; usa traducción en el dispositivo). La primera traducción a un idioma pide descargar un modelo de idioma de una sola vez e indica su tamaño, y luego traduce una vez terminada la descarga. Si la descarga falla, o si el mensaje ya está en tu idioma, la aplicación lo indica en lugar de traducirlo.
- **Seleccionar**: inicia la selección múltiple, para actuar sobre varios mensajes a la vez.
- **Silenciar mensajes de este dispositivo en este canal**: (solo en canales, no en tus propios mensajes) elige una duración de silencio de la lista. Los mensajes se siguen guardando y son visibles; solo se desactivan las notificaciones y el sonido, y solo en ese canal. Aparece un pequeño icono de altavoz junto al nombre del dispositivo silenciado, y la misma opción del menú cambia a **Reactivar este dispositivo en este canal**. El silencio se conserva al reiniciar la aplicación.
- **Eliminar**: quita el mensaje de este teléfono. Funciona con cualquier mensaje de la conversación, tuyo o no, y no lo elimina del nodo ni del teléfono de nadie más.

### Prioridad de los mensajes

La aplicación envía todos los mensajes que redactas con la misma prioridad predeterminada: no hay un nivel de
emergencia o de alerta que elegir, y nada en la aplicación sube un mensaje directo por encima de una difusión de canal.
Cualquier priorización entre ambos ocurre en el firmware, no aquí.
(La aplicación sí marca algunos de sus propios tráficos internos, como los paquetes de administración y de traceroute,
como fiables o de segundo plano, pero eso no es algo que controles desde el redactor de mensajes.)

### Límites de los mensajes

- **Longitud máxima:** 200 bytes (aproximadamente 200 caracteres para texto ASCII)
- El límite de 200 bytes se aplica al redactor de la aplicación: el límite de carga de la malla es de 233 bytes, así que los mensajes de otros remitentes (por ejemplo, las Funciones de aplicación) pueden llegar algo más largos.
- **Límite de frecuencia:** la malla aplica equidad de tiempo de emisión; un volumen elevado de mensajes puede ser limitado.
- **Entrega:** los mensajes se reintentan automáticamente si no llega ningún acuse.

## Buenas prácticas

- Usa canales para coordinar grupos.
- Usa mensajes directos para la comunicación privada entre personas.
- Mantén los mensajes cortos: el ancho de banda de la malla es limitado.
- Configura el cifrado para las comunicaciones sensibles.

## Temas relacionados

- [Nodos](nodes): toca un nodo para iniciar un mensaje directo
- [Ajustes — Radio y usuario](settings-radio-user): configura el cifrado de canales y los preajustes
- [MQTT](mqtt): puentea los mensajes de canal a internet
- [Configuración de canales](https://meshtastic.org/docs/configuration/radio/channels): ajustes detallados de canal en meshtastic.org
