---
title: Integración con TAK
parent: Guía de usuario
nav_order: 10
last_updated: 2026-11-15
description: Interopera con ATAK y WinTAK — compartir posición CoT, roles TAK y configuración del complemento.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# Integración con TAK

MT_SW se integra con el ecosistema Team Awareness Kit (TAK), lo que permite la interoperabilidad entre los nodos de la malla y las aplicaciones TAK como ATAK y WinTAK.

## Descripción general

El módulo TAK permite que los nodos de la malla:
- Compartan datos de posición en formato CoT (Cursor on Target) compatible con TAK
- Aparezcan como miembros del equipo en los mapas de TAK
- Reciban mensajes TAK PLI (Position Location Information)

## Configuración

### Requisitos previos

- ATAK (Android Team Awareness Kit), iTAK o WinTAK instalado
- El **Device Role** de tu nodo (en Configuración del dispositivo) configurado como **TAK** o **TAK Tracker**; es lo que hace que el módulo TAK aparezca en la Configuración de módulos
- Firmware 2.8.0 o posterior en el nodo. Un firmware anterior acepta la escritura de configuración TAK pero nunca la guarda, así que la app oculta la entrada del módulo TAK por debajo de esa versión, aunque el rol esté bien configurado. Consulta [Actualizaciones de firmware](firmware)

> ⚠️ **Aviso:** El **antiguo complemento de ATAK** ya no forma parte de esta vía y no puede
> funcionar. Hacía de puente a través de la API AIDL entre procesos, que se eliminó en la app 2.8.0;
> el servicio de la malla funciona solo dentro del proceso. No lo instales. La interoperabilidad se hace
> a través del servidor TAK local de la propia app más el Conversor de Malla a CoT, ambos descritos en las
> siguientes secciones, con ATAK estándar en el mismo teléfono o WinTAK en el mismo ordenador.

### Configuración

Ve a **Ajustes → Configuración de módulos → TAK (ATAK)**. Los propios ajustes del módulo son tu identidad TAK:
no hay aquí ningún interruptor de activación aparte, porque el ajuste **Device Role** de la Configuración del dispositivo es lo que activa TAK. Tu nodo difunde esta identidad, que aparece en los mapas TAK.

| Ajuste | Descripción | Predeterminado |
|---------|-------------|---------|
| Rol | Tu función operativa dentro del equipo: Miembro del equipo, Líder de equipo, HQ, Francotirador, Médico, Observador avanzado, RTO o K9 | Predeterminado (Miembro del equipo) |
| Equipo | El color de tu equipo en el mapa TAK, uno de los 14 colores estándar de equipo TAK, como Azul, Rojo, Cian o Verde | Predeterminado (Cian) |

Tu indicativo TAK no es un ajuste aparte. El firmware usa el nombre largo de tu nodo.

Los colores de equipo son los colores estándar de TAK, así que coordínalos con tu equipo TAK para usar asignaciones de equipo coherentes.

### Servidor TAK local

La app también puede ejecutar un **servidor TAK local**, para que ATAK en el **mismo teléfono**, WinTAK en el mismo ordenador que ejecuta la app de escritorio, o ATAK/iTAK en el mismo iPhone o iPad puedan conectarse directamente, sin un servidor TAK remoto. El servidor se enlaza solo a localhost (`127.0.0.1:8089`) y usa TLS con autenticación mutua por certificado (mTLS), así que no es accesible desde otros dispositivos de la red.

Abre **Ajustes → Avanzado → Servidor TAK**. Son ajustes de la app guardados en este teléfono, por eso están junto a **Actualización de firmware** y **Panel de depuración** y no bajo la configuración del módulo TAK, y por eso no necesitan un rol TAK ni firmware 2.8.0. En Android 17 o posterior, al activar el servidor se pide el permiso de red local que necesita para abrir su socket, y primero se explica por qué si lo rechazaste una vez. Si Android no vuelve a preguntar, la app apaga el servidor de nuevo y ofrece abrir los ajustes de la app:

![Ajustes del servidor TAK local con interruptor de activación y opción de exportación](../../assets/screenshots/tak_server_enabled.png)

- **Activar servidor TAK local**: inicia el servidor mTLS de solo bucle local en el puerto **8089** para las conexiones de ATAK desde el mismo dispositivo. **Conversor de Malla a CoT**, **Canal de malla TAK**, **Exportar** y **Regenerar certificados** aparecen solo mientras está activado.
- **Estado**: bajo el interruptor: *Desactivado*, *Iniciando servidor TAK*, *Escuchando en 127.0.0.1:8089, esperando a ATAK*, el número de conexiones de clientes locales, *El servidor TAK no está en marcha*, o *No se pudo iniciar el servidor TAK. Apágalo y enciéndelo para reintentar.* Si un cliente es rechazado porque su certificado no pertenece a esta instalación, aparece una advertencia bajo el estado; vuelve a exportar el paquete de datos e impórtalo en ATAK.
- **Conversor de Malla a CoT**: desactivado por defecto. Con el servidor en marcha, sintetiza un contacto CoT por cada nodo de tu base de datos, de modo que los nodos de malla normales aparecen como contactos en el mapa de ATAK. **Esto es lo que sustituyó a la visibilidad de nodos del antiguo complemento**; sin él, solo aparecen los nodos con rol TAK. Cuando el nodo conectado tiene firmware anterior a 2.8.0 y el interruptor está activado, un aviso bajo él indica que solo se transmiten a ATAK la posición y los mensajes de chat.
- **Canal de malla TAK**: elige por qué canal de malla se envía el tráfico TAK saliente (predeterminado: el canal principal, índice 0). El tráfico TAK entrante se acepta desde cualquier canal. Coincide con el ajuste equivalente de iOS y del complemento ATAK antiguo.
- **Exportar paquete de datos TAK**: genera un paquete de datos `.zip` que ATAK puede importar para conectarse a este servidor. El icono de compartir de la barra superior hace lo mismo. Los certificados del paquete son exclusivos de esta instalación.
- **Regenerar certificados**: emite una nueva identidad de servidor y de cliente tras confirmar. Todos los paquetes exportados antes dejan de funcionar, así que vuelve a exportarlo e impórtalo de nuevo en ATAK.
## Roles TAK

Los nodos configurados con roles relacionados con TAK se comportan de forma distinta a los clientes estándar:

| Rol | Descripción |
|------|-------------|
| **TAK** | Para un nodo emparejado con un dispositivo ATAK. Desactiva muchas difusiones rutinarias para favorecer el flujo de paquetes CoT. |
| **TAK Tracker** | Difunde PLI TAK automáticamente, con el intervalo definido en la configuración de posición, y desactiva muchas difusiones rutinarias. Ideal para balizas de posición desatendidas, como vehículos y equipos. |

> 💡 **Consejo:** Usa **TAK Tracker** para dispositivos que solo necesitan informar de su posición (por ejemplo, un nodo montado en un vehículo). Usa **TAK** para dispositivos en los que los usuarios participan activamente en las operaciones TAK.

### Formato CoT (Cursor on Target)

Los mensajes TAK usan el formato XML Cursor on Target, un estándar militar para compartir datos de conciencia situacional. MT_SW convierte sus mensajes protobuf internos a formato CoT al conectar con sistemas TAK, así que no hace falta ninguna conversión manual de formato.

## Formato de transmisión (V1 / V2)

MT_SW admite dos formatos de transmisión TAK, elegidos automáticamente según el firmware del nodo conectado; no requieren configuración manual:

| Formato | Compatibilidad | Características |
|--------|--------------|----------|
| V1 (heredado) | Firmware 2.7.x y anteriores | Codificación protobuf simple en el puerto 72. Admite solo el compartir posición (PLI) y el chat (GeoChat); las formas, marcadores, rutas y otros eventos CoT tipados se descartan |
| V2 (actual) | Firmware 2.8.0 y posteriores | Codificación compacta comprimida con zstd en el puerto 78. Añade formas, marcadores, rutas, aeronaves, casevac, emergencias y tipos de tarea CoT, además de todo lo que admite V1 |

Un nodo sigue retransmitiendo los paquetes V1 de nodos antiguos aunque él mismo ejecute V2, así que las mallas con firmware mixto siguen funcionando.

## Uso con ATAK

Una vez configurado:
- Los nodos de la malla aparecen como marcadores en el mapa de ATAK con etiquetas de indicativo
- Los mensajes de chat pueden pasar entre la malla y las redes TAK
- Las actualizaciones de posición fluyen en ambos sentidos entre MT_SW y TAK
- Los nodos TAK Tracker difunden PLI automáticamente; sus posiciones aparecen en los mapas de ATAK sin configuración en el lado de ATAK
- En Android, las rutas recibidas de la malla también se guardan como paquete de datos (`.zip`) en **Descargas**; impórtalo en ATAK para añadir la ruta. Una ruta que el remitente tuvo que acortar se guarda con «(incomplete)» en su nombre, y una ruta con un punto fuera de coordenadas válidas o con más de 64 puntos no se guarda. Una actualización de la misma ruta sobrescribe su archivo en lugar de añadir una copia. Tras reinstalar la app, la primera actualización de una ruta guarda una copia renombrada, y las siguientes sobrescriben esa. En Android 9 y anteriores, el archivo va a la carpeta de la app dentro de `Android/data`. La app de escritorio no guarda archivos de ruta

> ℹ️ **Nota:** La integración con TAK requiere roles de nodo específicos. Los nodos cliente estándar no participan automáticamente en las operaciones TAK, aunque con el **Conversor de Malla a CoT** activado sigan apareciendo en el mapa de ATAK como contactos.

## Solución de problemas

| Problema | Causa | Solución |
|---------|-------|----------|
| El nodo no aparece en el mapa de ATAK | Ajuste de **Device Role** incorrecto, o Conversor de Malla a CoT desactivado | Configura el **Device Role** del nodo como TAK o TAK Tracker. Para que aparezcan nodos normales (sin rol TAK), activa también el **Conversor de Malla a CoT** en **Ajustes → Avanzado → Servidor TAK** |
| Las actualizaciones de posición están desfasadas | Se perdió la señal GPS o el intervalo es demasiado largo | Revisa el estado del GPS; reduce el intervalo de difusión de posición en la configuración de posición |
| ATAK muestra «desconectado» | El servidor TAK local está apagado, o ATAK apunta a otro lugar | Comprueba que **Activar servidor TAK local** esté activado y que ATAK se conecte a `127.0.0.1:8089`; si tienes dudas, vuelve a importar el paquete de datos exportado |
| Formas, marcadores o rutas no se transmiten | El nodo emisor usa V1 heredado (firmware 2.7.x o anterior) | Actualiza el firmware del nodo emisor a 2.8.0 o posterior para el formato V2 |
| Los datos CoT no fluyen | Canal no coincidente | Todos los nodos TAK deben estar en el mismo canal con el mismo cifrado |

## Consideraciones de seguridad

> 🔒 **Privacidad:** Los datos TAK comparten tu posición e información de indicativo. El módulo TAK respeta
> el mismo cifrado de canal que el resto de mensajes de la malla; en entornos sensibles, usa un
> canal con una clave no predeterminada.

## Temas relacionados

- [Ajustes — Módulos y administración](settings-module-admin) — configuración del módulo TAK
- [Nodos](nodes) — roles TAK y TAK Tracker en la lista de nodos
- [Mapa y puntos de referencia](map-and-waypoints) — posiciones de los nodos en el mapa
