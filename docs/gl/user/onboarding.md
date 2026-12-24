---
title: Primeiros pasos
parent: Guía de usuario
nav_order: 1
last_updated: 2026-12-18
description: First-launch setup — permissions, onboarding flow, and next steps after connecting your node.
aliases:
  - first-launch
  - setup
  - intro
---

# Primeiros pasos

Esta páxina explica o percorrido do primeiro inicio da aplicación Android de MT_SW, para que serve cada permiso e como revisalos máis tarde.

## Primeiro inicio

Cando abres a aplicación por primeira vez, a aplicación lévache por un percorrido de introdución que configura os permisos e os axustes esenciais. Completa cada paso por orde ou sáltao — nada aquí é unha oferta de unha soa vez. Cada permiso pódese revisar e conceder máis tarde desde a sección **Permisos** de **Axustes** dentro da aplicación.

### Pantalla de benvida

A pantalla de benvida presenta MT_SW con tres filas de funcións:

| | |
|---|---|
| **Mantente conectado en calquera lugar** | Comunícate sen cobertura móbil cos teus amigos e a túa comunidade. |
| **Crea as túas propias redes** | Configura facilmente redes de malla privadas para unha comunicación segura e fiable en zonas remotas. |
| **Localiza e comparte posicións** | Comparte a túa localización en tempo real e mantén coordinado o teu grupo coas funcións GPS integradas. |

Toca **Comezar** para seguir o percorrido de configuración.

![Pantalla de benvida](../../assets/screenshots/onboarding_welcome.png)

## Permisos

A aplicación pide varios permisos durante a configuración. Cada un serve para un fin concreto, e algúns son necesarios para o funcionamento básico.

### Permiso de Bluetooth

O Bluetooth é o método de conexión principal entre o teu teléfono e un nodo da malla. A pantalla **Bluetooth** mostra o que che dá o permiso:
- **Descubrimento** — atopar e identificar dispositivos MT_SW próximos.
- **Configuración** — xestionar sen cables os axustes e as canles do teu dispositivo.

En Android 12 e posteriores, Android pregunta unha vez, por **Dispositivos próximos**, e esa única concesión cubre tanto o escaneo como a conexión. Sen ela, terás que usar conexións USB ou TCP. No hardware sen Bluetooth LE, a configuración omite esta pantalla.

### Permiso de localización

> ℹ️ **Nota:** a localización non é necesaria para o Bluetooth en Android 12 e posteriores. **Android 11 e anteriores** mostran un só paso de localización, na pantalla do Bluetooth, en vez de dous — esas versións tratan un escaneo Bluetooth como unha función de localización, así que a aplicación pide Localización en vez de «Dispositivos próximos». Preguntar dúas veces acercaría o punto en que Android deixa de ofrecer o diálogo (unha segunda negativa en Android 11; a casilla «Non volver preguntar» en Android 10 e anteriores). En **Android 12 e posteriores** os dous son separados: «Dispositivos próximos» declárase como `neverForLocation`, e rexeitar a Localización non impide atopar nin conectarse a un nodo.

MT_SW usa tamén a túa localización para:
- Mostrar a túa posición no mapa da malla
- Calcular as distancias aos outros nodos
- Compartir as túas coordenadas GPS cos outros membros da malla (se está activado)

En Android 12 e posteriores, escolle **Precisa** para compartir a túa posición coa malla: unha concesión aproximada aínda te mostra no mapa, pero compartir a posición necesita localización precisa.

Concede **«Mentres se usa a aplicación»**. A aplicación non pide localización en segundo plano — `ACCESS_BACKGROUND_LOCATION` non está no seu manifesto — así que Android non ofrecerá a opción «Sempre», e as actualizacións de posición ocorren mentres a aplicación está en primeiro plano ou executando o seu servizo en primeiro plano.

Se rexeitas, o resto da aplicación segue funcionando: en Android 12 e posteriores, o Bluetooth non se ve afectado e só se desactivan a posición no mapa e o compartir posición. En Android 11 e anteriores, o escaneo Bluetooth tamén se detén, porque ese é o permiso que Android usa como condición, e os **Servizos de localización** do sistema tamén teñen que estar activados para que un escaneo devolva algo.

### Permiso de notificacións

As notificacións avísanche de:
- Mensaxes entrantes das canles e das mensaxes directas
- Novos nodos que se unen á malla
- Batería baixa nun nodo remoto

As preferencias de notificación pódense axustar máis tarde nos axustes do sistema Android — a aplicación crea un canal de notificacións separado por categoría (e algúns internos, como o do servizo en segundo plano), así que podes activalos ou silencialos un a un.

### Permiso de alertas críticas

As alertas críticas son notificacións de alta prioridade que atravesan o Non molestar — para alertas de emerxencia da malla e mensaxes urxentes.

Este paso non é unha petición de permiso en tempo de execución. Non hai diálogo de concesión ou denegación: o botón abre a páxina de axustes do sistema Android do canal **Alertas de notificación** da aplicación, onde activas por ti mesmo o comportamento de atravesar. Toca **Configurar alertas críticas** para abrir esa páxina, ou **Saltar** para seguir — podes chegar á mesma páxina máis tarde desde os axustes de notificacións de Android para MT_SW. Este paso aparece só se concedeches as notificacións na pantalla anterior — se as saltas ou rexeitas, a configuración remata aí.

### Revisar os permisos máis tarde

A sección **Permisos** de **Axustes** resume en que estado está cada permiso en tempo de execución. En Android 12 e posteriores enumera cinco: **Permiso de dispositivos próximos** (Bluetooth), **Permiso de localización**, **Notificacións da aplicación**, **Permiso de cámara** (para escanear os códigos QR de canles, contactos e de conexión) e **Permiso de rede local** (para atopar e chegar aos nodos na túa rede Wi-Fi). No hardware sen Bluetooth LE, a fila **Permiso de dispositivos próximos** omítese. En Android 11 e anteriores unha única fila **Permiso de localización** cubre o Bluetooth e a localización, polo que son catro. As dúas últimas nunca se piden durante a configuración, só cando unha función as necesita por primeira vez.

A sección di *Todo permitido* cando todos os permisos están concedidos, *Nada precisa a túa atención* cando algúns nunca se pediron, e indica un número cando algún está denegado — caso no que se despregue por si soa. Toca a fila para despregala ou pregala en calquera momento:

| Estado | Que fai tocar a fila |
|---|---|
| **Permitido** | Abre a páxina do sistema, para revisalo ou revogalo |
| **Aínda non solicitado** | Pídeo |
| **Denegado — selecciona para permitir** | Explica para que serve o permiso, e despois volve preguntar se aceptas |
| **Bloqueado — selecciona para abrir os axustes do sistema** | Android xa non mostra o seu diálogo, así que isto abre a páxina onde o podes volver activar |
| **Non requirido nesta versión de Android** | Nada — o permiso non existe no teu dispositivo |
| **Só aproximado** | Mostrado na fila de localización mentres o compartir posición está activo e Android concede só a localización aproximada. Compartir necesita localización precisa |

Isto é o máis importante para as notificacións. Se as rexeitas durante a configuración, esta fila é o camiño de volta: Android deixa de mostrar o diálogo cando as rexeitaches con firmeza (unha segunda negativa), e nese momento esta fila pasa a **Bloqueado** e lévate á páxina de axustes do sistema. O aviso de notificacións só existe en Android 13 e posteriores — nas versións anteriores as notificacións están activadas por defecto e xestionadas desde os axustes propios de Android.

## Despois da configuración

Despois de conceder os permisos, a aplicación abre a interface principal. A túa primeira acción debería ser conectar a un nodo da malla — ver [Conexións](connections) para as instrucións detalladas. Un nodo que aínda non ten rexión LoRa abre unha configuración guiada a primeira vez que o conectas — ver [Despois da primeira conexión](connections#despois-da-primeira-conexión).

> 💡 **Consello:** se saltaches algún permiso durante a configuración, abre a sección **Permisos** de **Axustes** na aplicación. Todos os permisos en tempo de execución aparecen aí co seu estado actual e cun xeito de volver a eles — incluídas as notificacións, para as que o sistema non volverá preguntar por si mesmo.

As funcións tamén piden no contexto. Na lapela **Conectar**, unha tarxeta enriba da lista de dispositivos explica para que serve o permiso de Bluetooth e ofrece **Conceder permiso**; cando Android deixa de preguntar, ese botón pasa a ser **Abrir axustes**.

## En Google TV

> Polo momento non publicamos a versión para televisor.

A aplicación instálase en Google TV e funciona só co mando. A configuración remata despois do paso de Bluetooth. O foco móstrase como un anel, e as listas de nodos e contactos abren na súa primeira fila; **Atrás** desde o contido dunha pantalla leva á lapela activa, e un segundo **Atrás** leva ao inicio. No mapa, **Seleccionar** comeza a desprazarse co mando direccional, **Seleccionar** de novo amplía, mantelo preme aleja, e **Atrás** sae. En **Canles**, cada canle ten **Subir**, **Baixar** e **Eliminar** ao seu lado.

Novo nas redes de malla? A [guía de primeiros pasos](https://meshtastic.org/docs/getting-started) en meshtastic.org cobre a elección do hardware, a configuración inicial do nodo e a túa primeira configuración de malla.

## Temas relacionados

- [Conexións](connections) — emparellar o teu primeiro nodo
- [Mensaxes e canais](messages-and-channels) — enviar a túa primeira mensaxe
- [Nodos](nodes) — ver quen máis está na túa malla
- [Mapa e puntos de referencia](map-and-waypoints) — ver as posicións dos nodos
- [Axustes — Dispositivo e usuario](settings-radio-user) — configurar o teu nodo e o teu perfil de usuario
