---
title: Integración con TAK
parent: Guía de usuario
nav_order: 10
last_updated: 2026-11-15
description: Interoperate with ATAK and WinTAK — CoT position sharing, TAK roles, and plugin setup.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# Integración con TAK

MT_SW integrase co ecosistema Team Awareness Kit (TAK), o que permite a interoperabilidade entre os nodos da malla e as aplicacións TAK como ATAK e WinTAK.

## Visión xeral

O módulo TAK permite que os nodos da malla:
- Compartan datos de posición en formato CoT (Cursor on Target) compatible con TAK
- Aparezan como membros do equipo nas pantallas de mapa de TAK
- Reciban mensaxes TAK PLI (Position Location Information)

## Configuración

### Requisitos previos

- ATAK (Android Team Awareness Kit), iTAK ou WinTAK instalado
- A túa **Función do dispositivo** (Configuración do dispositivo) en **TAK** ou **Rastrexador TAK** —
  isto é o que fai que o módulo TAK aparezca na configuración de módulos
- Firmware 2.8.0 ou posterior no nodo. Un firmware anterior acepta unha escritura da configuración TAK
  e nunca a garda, así que a aplicación oculta a entrada do módulo TAK
  por debaixo desa versión aínda que a función estea ben configurada. Ver [Actualizacións do firmware](firmware)

> ⚠️ **Aviso:** o **antigo complemento de ATAK** xa non forma parte deste camiño e non pode
> funcionar. Facía a ponte pola API AIDL entre procesos, que se eliminou na aplicación 2.8.0; o servizo
> da malla funciona só dentro do proceso. Non o instales. A interoperabilidade faise pelo servidor TAK local
> da propia aplicación e polo Conversor de malla a CoT, ambos descritos nas seccións seguintes, con ATAK estándar no mesmo teléfono ou WinTAK no mesmo computador.

### Configuración

Vai a **Axustes → Configuración do módulo → TAK (ATAK)**. Os axustes propios do módulo son a túa identidade TAK —
non hai aquí un interruptor de activación separado, porque o axuste **Función do dispositivo** da configuración do dispositivo é o que
activa TAK. O teu nodo emite esta identidade, que aparece nos mapas de TAK.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Función | A túa función operativa dentro do equipo: Membro do equipo, Líder do equipo, Cuartel xeral, Franco-tirador, Médico, Observador avanzado, RTO ou K9 | Predeterminada (Membro do equipo) |
| Equipo | A cor do teu equipo no mapa de TAK, unha das 14 cores estándar de equipo de TAK, como Azul, Vermello, Cian ou Verde | Predeterminada (Cian) |

O teu indicativo de TAK non é un axuste aparte. O firmware usa o nome longo do teu nodo.

As cores de equipo son as cores estándar de TAK, así que coordínate co teu equipo de TAK para usar asignacións de equipo coherentes.

### Servidor TAK local

A aplicación pode executar tamén un **servidor TAK local**, para que ATAK no **mesmo teléfono**, WinTAK no mesmo computador que executa a aplicación de escritorio, ou ATAK/iTAK no mesmo iPhone ou iPad, poidan conectarse directamente sen un servidor TAK remoto. O servidor vincúlase só ao localhost (`127.0.0.1:8089`) e usa TLS con autenticación mutua de certificados (mTLS), así que non é accesible desde outros dispositivos da rede.

Abre **Axustes → Avanzado → Servidor TAK**. Son axustes da aplicación gardados neste teléfono, por iso están xunto a **Actualización do firmware** e o **Panel de depuración** e non baixo a configuración do módulo TAK — e por iso non necesitan nin unha función TAK nin firmware 2.8.0. En Android 17 e posteriores, activar o servidor pide o permiso de rede local que necesita para abrir o seu socket, e explica antes o motivo se o rexeitaches unha vez. Se Android non volve preguntar, a aplicación desactiva de novo o servidor e ofrece abrir os axustes da aplicación:

![Axustes do servidor TAK local co interruptor de activación e a opción de exportar](../../assets/screenshots/tak_server_enabled.png)

- **Activar o servidor TAK local** — inicia o servidor mTLS só de bucle na porta **8089** para as conexións de ATAK desde o mesmo dispositivo. **Conversor de malla a CoT**, **Canle da malla TAK**, **Exportar** e **Rexenerar os certificados** aparecen só mentres está activo.
- **Estado** — debaixo do interruptor: *Desactivado*, *Iniciando o servidor TAK*, *Escoitando en 127.0.0.1:8089 — esperando ATAK*, o número de conexións de clientes locais, *O servidor TAK non está en marcha*, ou *Non se puido iniciar o servidor TAK. Apágao e acéndeo para volver intentalo.* Se se rexeita un cliente porque o seu certificado non pertence a esta instalación, aparece un aviso debaixo do estado; exporta de novo o paquete de datos e impórtao en ATAK.
- **Conversor de malla a CoT** — desactivado por defecto. Mentres o servidor está en marcha, isto
  crea un contacto CoT para cada nodo da túa base de datos de nodos, así
  que os nodos normais da malla aparecen no mapa de ATAK como contactos. **Isto substituíu a
  visibilidade de nodos do antigo complemento** — sen el, só aparecen os nodos con función TAK.
  Cando o nodo conectado ten firmware anterior ao 2.8.0 e o interruptor está activo, un
  aviso debaixo indica que só a localización e as mensaxes de chat se conectan con ATAK.
- **Canle da malla TAK** — escolle por cal canal da malla sae o tráfico TAK saínte (predeterminado: o canal principal, índice 0). O tráfico TAK entrante acéptase de calquera canal. Coincide co axuste equivalente en iOS e no antigo complemento de ATAK.
- **Exportar paquete de datos TAK** — xera un paquete de datos `.zip` que ATAK pode importar para conectarse a este servidor. A icona de compartir da barra superior fai o mesmo. Os certificados do paquete son únicos desta instalación.
- **Rexenerar os certificados** — emite unha nova identidade de servidor e de cliente despois de confirmalo. Todos os paquetes que exportaches antes deixan de funcionar, así que expórtao de novo e impórtao de novo en ATAK.
## Funcións TAK

Os nodos configurados con funcións relacionadas con TAK comportanse de xeito distinto aos clientes estándar:

| Función | Descrición |
|------|-------------|
| **TAK** | Para un nodo emparellado cun dispositivo ATAK. Desactiva moitas emisións rutineiras para favorecer o fluxo de paquetes CoT. |
| **Rastrexador TAK** | Emite PLI de TAK automaticamente, ao intervalo fixado pola configuración da posición, e desactiva moitas emisións rutineiras. Axeitado para balizas de posición sen vixilancia, como vehículos e equipos. |

> 💡 **Consello:** usa **Rastrexador TAK** para os dispositivos que só necesitan informar da posición (por exemplo, un nodo montado nun vehículo). Usa **TAK** para os dispositivos nos que os usuarios participan activamente nas operacións de TAK.

### Formato CoT (Cursor on Target)

As mensaxes TAK usan o formato XML Cursor on Target — un estándar militar para compartir datos de conciencia situacional. MT_SW converte as súas mensaxes protobuf internas a formato CoT ao facer a ponte cos sistemas TAK, así que non fai falta ningunha conversión manual de formato.

## Formato de transmisión (V1 / V2)

MT_SW admite dous formatos de transmisión TAK, escollidos automaticamente segundo o firmware do nodo conectado — non fai falta configuración manual:

| Formato | Compatibilidade | Funcións |
|--------|--------------|----------|
| V1 (herdado) | Firmware 2.7.x e anteriores | Codificación protobuf simple no porto 72. Admite só compartir posición (PLI) e chat (GeoChat) — as formas, marcadores, rutas e outros eventos CoT tipados descártanse |
| V2 (actual) | Firmware 2.8.0+ | Codificación compacta comprimida con zstd no porto 78. Engade formas, marcadores, rutas, aeronaves, casevac, emerxencia e tipos de tarefa CoT ademais de todo o que admite V1 |

Un nodo segue retransmitindo os paquetes V1 herdados dos nodos máis antigos aínda que el mesmo execute V2, así que as mallas con firmware mixto seguen funcionando.

## Uso con ATAK

Unha vez configurado:
- os nodos da malla aparecen como marcadores no mapa de ATAK, coas etiquetas de indicativo
- as mensaxes de chat poden facer a ponte entre as redes da malla e TAK
- as actualizacións de posición fluen en dous sentidos entre MT_SW e TAK
- os nodos Rastrexador TAK emiten PLI automaticamente — as súas posicións aparecen nos mapas de ATAK sen configuración do lado de ATAK
- En Android, as rutas recibidas da malla gárdanse tamén como paquete de datos (`.zip`) en **Descargas**; impórtao en ATAK para engadir a ruta. Unha ruta que o remitente tivo que acurtar gárdase con «(incomplete)» no nome, e unha ruta cun punto fóra das coordenadas válidas ou con máis de 64 puntos non se garda. Unha actualización da mesma ruta sobrescribe o seu ficheiro en vez de engadir unha copia. Despois de reinstalar a aplicación, a primeira actualización dunha ruta garda unha copia renomeada, e as seguintes sobrescríbena. En Android 9 e anteriores o ficheiro vai á carpeta propia da aplicación dentro de `Android/data`. A aplicación de escritorio non garda ficheiros de rutas

> ℹ️ **Nota:** a integración con TAK require funcións de nodo específicas. Os nodos cliente estándar non participan automaticamente nas operacións de TAK — aínda que, con **Conversor de malla a CoT** activado, seguen aparecendo no mapa de ATAK como contactos.

## Resolución de problemas

| Problema | Causa | Solución |
|---------|-------|----------|
| O nodo non aparece no mapa de ATAK | Axuste de **Función do dispositivo** incorrecto, ou Conversor de malla a CoT desactivado | Define a **Función do dispositivo** do nodo como TAK ou Rastrexador TAK. Para que aparezan os nodos normais (sen función TAK), activa tamén o **Conversor de malla a CoT** en **Axustes → Avanzado → Servidor TAK** |
| As actualizacións de posición están desactualizadas | Fixación GPS perdida ou intervalo demasiado longo | Comproba o estado do GPS; reduce o intervalo de emisión da posición na Configuración da posición |
| ATAK mostra «desconectado» | O servidor TAK local está desactivado, ou ATAK apunta a outro sitio | Comproba que **Activar o servidor TAK local** está activo, e que ATAK se conecta a `127.0.0.1:8089` — se non estás seguro, impor de novo o paquete de datos exportado |
| As formas, marcadores ou rutas non fan a ponte | O nodo emisor está no V1 herdado (firmware 2.7.x ou anterior) | Actualiza o firmware do nodo emisor a 2.8.0+ para o formato de transmisión V2 |
| Os datos CoT non fluen | Canal non coincidente | Todos os nodos TAK teñen que estar no mesmo canal coa mesma cifra |

## Consideracións de seguridade

> 🔒 **Privacidade:** os datos de TAK comparten a túa posición e o teu indicativo. O módulo TAK respecta
> o mesmo cifrado de canal que as demais mensaxes da malla — en contornos sensibles, usa un
> canal cunha clave non predeterminada.

## Temas relacionados

- [Axustes — Módulos e administración](settings-module-admin) — configuración do módulo TAK
- [Nodos](nodes) — as funcións TAK e Rastrexador TAK na lista de nodos
- [Mapa e puntos de referencia](map-and-waypoints) — posicións dos nodos no mapa
