---
title: Conexións
parent: Guía de usuario
nav_order: 2
last_updated: 2027-01-01
description: Connect your phone, desktop or browser to a mesh node over Bluetooth, USB, TCP/IP or WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Conexións

MT_SW admite varios métodos de transporte para comunicarse entre o teu teléfono ou ordenador e un nodo.

## Bluetooth (BLE)

Bluetooth Low Energy é o método de conexión predeterminado e o máis habitual en Android.

### Vincular un dispositivo

1. Acende o teu nodo. A maioría dos nodos anuncia a súa presenza por Bluetooth en canto arrancan, así que non hai ningún modo de vinculación que activar. Os nodos con pantalla táctil a cor saen de fábrica con Bluetooth desactivado, así que primeiro actívao desde o propio menú do nodo na pantalla.
2. Abre a aplicación e vai á pestana **Conectar**.
3. Toca **Buscar dispositivos Bluetooth**. Os nodos de malla próximos aparecen na lista.
4. Selecciona o teu nodo da lista.
5. Android pídeche que o vincules. Se o teu nodo ten pantalla, mostra un PIN de seis díxitos. Escríbeo no diálogo de Android. Se o teu nodo non ten pantalla, o PIN é `123456`.

![Buscando dispositivos Bluetooth, cun nodo descuberto na lista](../../assets/screenshots/connections_bluetooth_scan.png)

### Conectar desde un código QR ou unha etiqueta NFC

Algúns nodos traen un código de conexión, impreso nunha etiqueta ou mostrado na pantalla do nodo. Escanéao coa cámara do teléfono, ou abre o botón flotante na pestana **Conectar**, toca **Escanear código QR de conexión** e apunta ao código. O mesmo botón admite o enlace pegado como URL. Un código tamén pode vir dunha etiqueta NFC: achega o teléfono a unha etiqueta que teña a forma `meshtastic://meshtastic/connections` do enlace, ou elixe antes **Escanear etiqueta NFC de conexión** no botón. A aplicación pregunta se queres conectar e mostra o enderezo do nodo, e tamén o seu PIN de vinculación cando o código o inclúe. Toca **Conectar** e a aplicación copia o PIN e vincula. Ata Android 16 a aplicación introduce o PIN por ti, e se Android o rexeita, o diálogo de vinculación pregunta en lugar de facelo; en Android 17 o diálogo de vinculación pregunta sempre e ti pegas o PIN. Opción MT_SW: se activaches o menú de importación na barra superior (Axustes, Funcións MT_SW), o mesmo menú é o botón de máis na parte superior da pestana **Conectar** en lugar do botón flotante. No iPhone/iPad o menú escanea coa cámara (iOS pide permiso para a cámara) ou admite o enlace como URL; as etiquetas NFC non están dispoñibles aí.

Un código escaneado que non sexa un código de conexión de malla, ou cun enderezo que a aplicación non pode usar, mostra «Ese código non é un código de conexión de malla.» e non conecta con nada. Un enderezo de rede precisa un servidor, e un enderezo USB precisa un nome de porto. Un PIN do código que non sexa de seis díxitos entre 100000 e 999999 (sen cero á esquerda) ignórase, e a vinculación pídeo como de costume.

Para crear un código de conexión para o nodo ao que estás conectado, toca **Imprimir etiqueta** na tarxeta de conexión. Imprime unha etiqueta de conexión nunha impresora de etiquetas Niimbot D110 ou B1, do mesmo xeito que [un contacto se imprime como crachá](nodes#printing-a-name-tag), cos nomes do nodo xunto ao código baixo unha banda SCAN TO CONNECT en todas as lonxitudes de etiqueta. A liña inferior indica como a lectura establece a conexión (Bluetooth, Wi-Fi ou Ethernet, con «PIN» cando o código o inclúe) e engade o ID do nodo cando cabe; a tarxeta da B1 ten o ID do nodo nunha liña propia, e a súa etiqueta de 70 mm indica como a lectura establece a conexión baixo o nome curto, co ID do nodo na franxa inferior. O botón aparece nun teléfono Android con Bluetooth, para un nodo conectado por Bluetooth ou pola rede; unha conexión USB non ten código que compartir.

> 🔒 **Seguridade:** Cando o nodo está conectado por Bluetooth e vincula cun PIN fixo de 100000 a 999999, o código leva ese PIN, e calquera que escanee a etiqueta pode vincularse co nodo. Desactiva **Incluír o PIN de vinculación** na folla de impresión para imprimir só o enderezo. O PIN non se imprime nunca como texto, e a aplicación nunca o establece nin o cambia. Un nodo conectado pola rede, ou un que vincula cun PIN aleatorio ou sen PIN, recibe un código sen PIN.

Para cambiar o método de vinculación, ou activar Bluetooth nun nodo que sae de fábrica con el desactivado, abre **Axustes → Configuración do dispositivo → Bluetooth**. Consulta [Axustes — Dispositivo e usuario](settings-radio-user). Para máis información, consulta [Configuración de Bluetooth](https://meshtastic.org/docs/configuration/radio/bluetooth) en meshtastic.org.

Usa o selector de transporte — unha fila de botóns segmentados debaixo da tarxeta de conexión — para cambiar entre os transportes Bluetooth, Rede e USB (só un está activo á vez):

![Pantalla de conexións co selector de transporte mostrando Bluetooth, Rede e USB](../../assets/screenshots/connections_transport_filters.png)

No hardware sen Bluetooth LE o selector omite **Bluetooth**, e no hardware sen host USB omite **USB**. Cando **Rede** é o único transporte que queda, o selector ocultase.

> 💡 **Consello:** Se o teu nodo non aparece, comproba que non está xa conectado a outro teléfono, ou que non está fóra de alcance.

A pantalla indica calquera cousa do lado da aplicación que bloquea unha busca, coa solución xunto:

| O que ves | Que significa |
|---|---|
| Unha tarxeta que pide **Dispositivos próximos** | Non se concedeu o permiso. **Conceder permiso** pídeo; cando Android deixa de preguntar, o botón pasa a ser **Abrir axustes**. |
| **O Bluetooth está desactivado** | O adaptador está desactivado — a tarxeta abre os axustes de Bluetooth. |
| **A busca por Bluetooth tamén precisa servizos de localización** | Só Android 11 e anteriores: o permiso está concedido pero o interruptor de localización do sistema está desactivado. |
| Sen tarxeta, e **Non se viron dispositivos Bluetooth** baixo o encabezado | Nada deste lado bloquea a busca. O nodo está fóra de alcance, apagado ou xa conectado noutro sitio. |

A explicación está nesa tarxeta, non no control de busca: tocar **Buscar dispositivos Bluetooth** despois de rexeitar unha vez pregunta de novo a Android directamente.

### Estado da conexión

A icona da pestana **Conectar** na barra de navegación mostra o estado da conexión por cor:

| Icona | Estado | Descrición |
|------|-------|-------------|
| 🟢 | Conectado | Ligazón activa co nodo. A insignia mostra o transporte en uso: Bluetooth, Wi-Fi ou USB |
| 🟠 | Conectando | Conectando, cargando a configuración do nodo e a lista de nodos, ou reconectando tras unha caída, cunha conta atrás ata o seguinte intento |
| 🔴 | Desconectado | Sen conexión activa, ou a aplicación deixou de intentalo tras un fallo. Toca **Conectar** para tentalo de novo |
| 🟡 | Dispositivo durmido | Un nodo de aforro de enerxía cortou a ligazón Bluetooth para durmir. A aplicación agarda a que esperte e reconecte; non está fallando |

Estes son os catro estados que modela a aplicación. «Dispositivo durmido» é normal nas configuracións de aforro de enerxía e non precisa ningunha acción.

Ao conectar, un indicador mostra o estado actual da conexión — toca **Deixar de conectar** para abandonar o intento:

![Estado de conexión](../../assets/screenshots/connections_connecting.png)

A liña de estado indica o paso en curso: conectando co dispositivo, despois cargando a súa configuración e a súa lista de nodos. Un paso que dura menos de medio segundo sáltase en lugar de parpadear. Tras unha caída conta atrás ata o seguinte intento. **Agardando para conectar** significa que outra parte da aplicación está usando a ligazón, como unha actualización do firmware por USB; a conexión comeza cando remate. Cando un intento falla, unha liña debaixo di o motivo:

| Mensaxe | Que facer |
|---|---|
| Non se atopou o dispositivo | Acende o nodo e achégate. |
| Non se puido conectar | Desconecta o nodo de calquera outra aplicación ou dispositivo. Se non, achégate, ou esquece o nodo nos axustes de Bluetooth e vincúlao de novo. |
| O dispositivo precisa vincularse | Vincula cando o sistema o pida, co PIN da pantalla do nodo, ou co seu PIN fixo se hai un. |
| O dispositivo cancelou a conexión | Normalmente falta a vinculación: tenta de novo e introduce o PIN cando se pida. |
| Fallou a vinculación | Comproba o PIN e vincula de novo. |
| A conexión caeu | Achégate. A aplicación segue reintentándoo. |
| O Bluetooth está desactivado | Actívao. En Android 11 e anteriores a mensaxe tamén menciona os servizos de localización, que a busca necesita alí. |

O texto de erro da plataforma vai ao rexistro da aplicación, non á tarxeta.

Unha vez conectado, a tarxeta de conexión mostra o nome do nodo e a versión do firmware, a súa potencia de sinal por Bluetooth, e o seu predefinido de modem LoRa e a rexión, por exemplo «Long Range - Fast · Estados Unidos». Un nodo con axustes de modem personalizados mostra **Personalizado** en lugar do predefinido. Toca a fila do predefinido para abrir a pantalla LoRa.

Sen nodo elixido aínda, a tarxeta de conexión di **Ningún dispositivo seleccionado**. Un panel sen nada que listar di isto debaixo do seu encabezado, cunha pista:

| Panel | Que mostra |
|---|---|
| Bluetooth | **Non se viron dispositivos Bluetooth**, e «Comproba que estás ao alcance do dispositivo.» Inicia unha busca desde o encabezado. |
| Rede | **Non se viron dispositivos de rede**, e «Comproba que estás conectado á mesma rede que o dispositivo.» Mostrase só mentres non se atopou nada e **Dispositivos de rede recentes** está baleiro. **Engadir dispositivo manualmente…** queda debaixo. |
| USB | **Non se detectou ningún dispositivo USB**, e «Conecta un dispositivo cun cable de datos USB para usar o porto serie.» Nun navegador, **Non se engadiron dispositivos serie**, apuntando a **Engadir dispositivo serie…**. |

### Solución de problemas co Bluetooth

- **Non se atopa o nodo:** Apaga o Bluetooth e volve acendelo. En Android 11 e anteriores, comproba tamén que os servizos de localización do sistema estean activados. Esas versións non devolven resultados sen eles.
- **A busca por Bluetooth non puido comezar:** Tenta de novo, e se se repite, apaga e acende o Bluetooth.
- **A conexión cae:** Achégate ao nodo e comproba se hai interferencias.
- **Fallou a vinculación, ou non se completou:** Comproba que o permiso **Dispositivos próximos** estea concedido, e vincula de novo.
- **Vinculación rexeitada:** Esquece o dispositivo nos axustes de Bluetooth de Android e tenta de novo.
- **Non se puido establecer unha conexión estable tras varios intentos:** A aplicación deixou de reintentar tras tres intentos de handshake fallidos. Un nodo que segue fallando aquí adoita estar caendo ao reconectar. Apaga e acende o nodo, despois tócao de novo na pestana **Conectar** para iniciar un intento limpo.

## Serie USB

As conexións USB ofrecen unha alternativa con cable, útil para o ordenador ou cando non hai Bluetooth.

### Configuración

1. Conecta o nodo ao teléfono cun cable de datos USB. Os cables só de carga non teñen liñas de datos, e un nodo conectado con eles nunca aparece na lista.
2. A aplicación pide permiso USB. Toca **Permitir**.
3. A conexión establécese automaticamente.

> ℹ️ **Nota:** As conexións USB requiren compatibilidade OTG nos dispositivos Android.

### Solución de problemas co USB

- **Permiso USB denegado:** Desconecta o nodo e conéctao de novo. Android pregunta de novo ao reconectar.
- **Ningún nodo na lista:** Comproba que o cable leva datos e non só enerxía, e que o teléfono admite OTG.

## TCP/IP (rede)

Algúns nodos MT_SW admiten conectividade Wi-Fi/Ethernet, o que permite conexións TCP pola túa rede local. Primeiro pon o nodo na túa rede. Conéctate a el por Bluetooth ou USB, abre **Axustes → Configuración do dispositivo → Rede**, e en **Opcións Wi-Fi** activa **WiFi activado** e introduce o **SSID** e o **Contrasinal**. A pantalla Rede aparece só nos nodos cuxo hardware admite Wi-Fi ou Ethernet. Cando o nodo teña enderezo, volve e conéctate a el pola rede.

### Conexión pola rede

1. Asegúrate de que o nodo está na mesma rede local que o teléfono ou o ordenador.
2. Na pestana **Conectar**, selecciona **Rede** no selector de transporte.
3. Escolle o nodo de dúas maneiras:
   - **Buscar dispositivos de rede**: activa isto para descubrir automaticamente os nodos que se anuncian na rede local (mDNS / `_meshtastic._tcp`). Os dispositivos descubertos aparecen na lista; toca un para conectar.
   - **Engadir dispositivo manualmente…**: introduce o enderezo IP (ou nome de servidor) do nodo e o porto (predeterminado: `4403`), ou un URL `ws://` ou `wss://` para chegar por WebSocket (máis abaixo).
4. Os enderezos de rede usados antes recórdanse en **Dispositivos de rede recentes** para reconectar (mantén premido para eliminar un).

### WebSocket

Un nodo cuxo firmware serve a API WebSocket para teléfono responde en `/api/v1/ws`. O firmware publicado aínda non a serve. Introduce o seu enderezo como URL, por exemplo `ws://192.168.1.50` ou `wss://meshtastic.local:9443`. A ruta predetermínase a `/api/v1/ws`, e o porto vai no URL, así que o campo de porto non se usa. Os nodos usan un certificado autofirmado que a aplicación non recoñece, así que en Android e en escritorio conecta con `ws://`.

Se o nodo non ten nada en `/api/v1/ws`, a aplicación di que o seu firmware aínda non admite conexións WebSocket e que actualices o firmware ou conectes por TCP. Se rexeita a conexión por outro motivo, ou o enderezo ten outra ruta, a aplicación pide comprobar que a ruta é `/api/v1/ws` e que o firmware do nodo ten a API WebSocket. A aplicación rexeita un enderezo WebSocket no porto `4403`, a API TCP do nodo, e tamén un cuxo esquema non case co porto: `ws://` nos portos `443` ou `9443`, onde o firmware serve TLS. Os enderezos que só difiren en maiúsculas e minúsculas no esquema ou no servidor, ou nun porto predeterminado (`80` para `ws://`, `443` para `wss://`), son o mesmo dispositivo.

A descuberta de rede usa mDNS, que só funciona cando o teléfono e o nodo están na mesma subrede. Se o teléfono non está en Wi-Fi, a aplicación avisa de que unha busca na rede pode non atopar nada. En Android 17 e posteriores, a aplicación precisa o **permiso de rede local** para chegar a un nodo da túa propia Wi-Fi, non só para descubrilo, así que escribir o enderezo a man non evita un permiso denegado. Concédeo desde a tarxeta da pantalla Rede ou desde a sección **Permisos** de **Axustes**. Un nodo cun enderezo público, ou ao que se chega por VPN, non precisa permiso.

### Cando usar TCP

- O nodo está na mesma rede local
- Probas cun nodo simulado
- Lugares onde o Bluetooth ten problemas de interferencias

### Aprovisionamento Wi-Fi para mPWRD-OS

**Axustes → Aprovisionamento Wi-Fi para mPWRD-OS** é unha ferramenta aparte e máis estreita. Envía as credenciais Wi-Fi por Bluetooth só a dispositivos **mPWRD-OS**, usando o seu propio protocolo. Non configura o Wi-Fi dun nodo de malla común. Está dispoñible en Android, en escritorio e na web.

1. Abre a pantalla e agarda mentres a aplicación busca por Bluetooth, despois toca o teu dispositivo na lista. Cada fila mostra o nome e a potencia de sinal do dispositivo, e o seu enderezo Bluetooth onde a plataforma o informa (Android, e escritorio en Linux). En macOS, iOS e no navegador a plataforma oculta o enderezo, así que elixe por nome. Toca **Buscar de novo** se o dispositivo non aparece. Nun navegador, **Escoller dispositivo** abre a lista propia do navegador.
2. Unha ligazón que nomea un dispositivo por enderezo mostra primeiro ese enderezo e os botóns **Conectar** e **Cancelar**. Compara o enderezo co do dispositivo, despois toca **Conectar**. Cando a plataforma non informa de enderezos, a ligazón non se pode usar: a pantalla di iso e ti elixes o dispositivo.
3. Toca **Buscar redes**, despois escolle unha rede de **Redes dispoñibles**, ou activa **Rede oculta** e escribe o nome en **Nome da rede (SSID)**.
4. Introduce o **Contrasinal** e toca **Aplicar**.
Cando o dispositivo se une á rede, a pantalla mostra **Dispositivo conectado** co seu **Enderezo IP** (**IP non dispoñible** cando non o informou), e unha tarxeta **Completar a configuración do dispositivo** co acceso predeterminado e un botón **Abrir cliente SSH**. Inicia sesión por SSH para cambiar o nome de usuario e o contrasinal predeterminados.

Se a busca informa **Non se atoparon redes** ou falla por completo, achégate ao dispositivo e busca de novo. Se aparece **Non se puido aplicar a configuración Wi-Fi**, comproba o contrasinal e tenta de novo.

## Despois da primeira conexión

Estar conectado non é o mesmo que poder transmitir.

Un nodo sae de fábrica sen rexión LoRa definida, e non transmite ata que ti a fixes. A primeira vez que conectas un nodo así, a aplicación abre unha configuración guiada, e a pestana **Conectar** mostra unha tarxeta **Define a túa rexión** que a reabre. A configuración abre cunha introdución (**Seguinte**, ou **Agora non** para saír) e lévache por catro opcións antes dun resumo:

1. **Rexión.** Busca na lista a rexión onde estás. A aplicación suxire a que coincide coa túa lingua e configuración rexional; confírmaa ou escolle outra. **Seguinte** queda desactivado ata que se elixa unha rexión.
2. **Predefinido.** O predefinido de modem fixa o alcance e a velocidade da malla, e todos na malla usan o mesmo. **Gardar** escribe a rexión e o predefinido xuntos. No firmware anterior á 2.8 o nodo reinicia tras gardar, e a configuración continúa cando reconecta.
3. **Nome.** Introduce os nomes que outras persoas ven nas súas listas de nodos e nos seus mapas. No firmware que o ofrece, a páxina tamén ten unha **Mensaxe de estado**. **Gardar** escribe os nomes, e **Saltar** pasa á seguinte sen gardar. Os operadores con licenza saltan esta páxina.
4. **Malla próximas.** Nun nodo co módulo [Mesh Beacon](discovery#baliza-da-malla), activa **Escoitar balizas** para manter as invitacións de mallas próximas, despois toca **Unirse** ou **Engadir canle** nunha que escoitaches.

A configuración escribe só no nodo ao que estás conectado, e só mentres esa conexión se mantén. Se pechas a configuración, a aplicación non a abre de novo para ese nodo por conta propia. Cando a rexión está definida, a tarxeta deixa de mostrarse. A pantalla **Axustes** ten unha fila para o teu propio nodo que di **Configurar dispositivo** ata que se define a rexión, e **Editar axustes do dispositivo** despois.

Cando a rexión está definida, a pestana tamén avisa se o nodo só recibe: unha tarxeta **A transmisión está desactivada**, que di «Este dispositivo pode recibir pero non enviará nada por LoRa». Tócaa para abrir a pantalla LoRa e volver activar **Transmisión activada**. Unha rexión sen definir xa impide que o nodo transmita, así que a aplicación di iso primeiro e retén a tarxeta de transmisión ata que definas unha rexión.

Estas tarxetas aparecen só para o nodo ao que estás conectado cando non está en modo xestionado e os seus axustes se poden escribir.

Para máis información, consulta [Axustes — Dispositivo e usuario](settings-radio-user#configuración-lora).

### Modo transparente

Un nodo en modo transparente actúa como dispositivo para outro programa, como meshtasticd. Pasa tramas LoRa en bruto a ese programa e non fai nada máis, así que a mensaxería, as posicións, as actualizacións de nodos e a administración remota non funcionan desde a aplicación.

Ao conectar cun nodo que ten o modo transparente activado, a aplicación mostra un aviso con dúas opcións:

- **Desactivar** borra o modo transparente e deixa intacto o resto de axustes LoRa. Isto detén calquera equipo que use o nodo como dispositivo. A aplicación informa de éxito cando o nodo confirma que o axuste está desactivado. Se o nodo segue indicando que está activado, ou non responde, o aviso dino e ofrece **Reintentar**.
- **Deixar activado** pecha o aviso. Unha tarxeta **O modo transparente está activado** queda na pestana **Conexións** durante o resto da conexión; tócaa para abrir de novo o aviso. O aviso tamén volve aparecer a próxima vez que conectas ao nodo.

Mentres o modo transparente está activado, o editor de mensaxes cambia por unha liña que di que o envío está desactivado, e reenviar ou reaccionar recházase co mesmo motivo. Tamén se rexeita unha resposta escrita nunha notificación de mensaxe, e a notificación di por que.

Tamén podes cambiar o axuste en **Axustes → LoRa**, na tarxeta **Avanzado**, para o nodo ao que estás conectado. Desactivalo alí confírmase igual: o aviso lee o axuste e informa do resultado. Activalo tamén se confirma: o gardado termina cando o nodo informa de que o modo transparente está activado. O firmware que non admite o modo transparente ignora o axuste, e o gardado así o indica.

Substituír os canles a partir dunha ligazón ou código QR, ou importar un ficheiro de configuración, deixa o modo transparente tal e como está no nodo.

## Notificacións adaptativas

En Android 16 e posteriores, **Axustes** ten unha fila **Notificacións adaptativas** xusto enriba da sección de información (xunto á xestión de notificacións da aplicación). Pon unha cousa que elixes na barra de estado e na notificación do servizo:

- **Estado da malla:** todo sobre o teu nodo — a conexión, cantos nodos están en liña, mensaxes sen ler, batería, tempo de actividade, carga do canal e tempo de emisión, tráfico (enviado, recibido, erróneo, duplicados, retransmitido), nivel de ruído e carga do hardware: procesador (CPU), RAM, memoria flash, PSRAM e potencia do sinal Wi-Fi (o que informe o nodo). A barra de estado mostra os nodos en liña, por exemplo `5/12`.
- **Seguir un nodo:** a batería, o sinal, a función, a carga do canal e o tempo de emisión, o tráfico e a carga de procesador e memoria do nodo elixido (o que enviou por último), cando se escoitou por última vez, os seus saltos e a súa distancia ao teu nodo. A barra de estado mostra a súa batería, ou canto tempo fai que se escoitou cando non informa de batería. Elixe o nodo dunha lista con primeiro os favoritos, despois os escoitados máis recentemente, ou busca por nome.

Toca a fila para iniciar unha, cambiar á outra ou paralas. Só corre unha á vez, e está desactivada ata que a inicias. Nos detalles dun nodo, **Seguir en notificacións adaptativas** comeza a seguir ese nodo directamente.

Mentres corre unha, a fila di o que mostra e ten un botón **Parar**, e a propia notificación do servizo ten unha acción **Parar notificacións adaptativas**. Calquera das dúas termina e deixa o dispositivo conectado; a notificación volve ao seu estado habitual de conexión e estatísticas da malla.

Unha ligazón caída mantén a función en marcha e mostra o estado da conexión ata que o nodo volva. Desconectar, cambiar de nodo, ou eliminar ou ignorar o nodo seguido, paraa. Se a fila di que as notificacións adaptativas están desactivadas para a aplicación, Android as mostra como unha notificación normal ata que as permitas nos axustes do sistema.

## Comportamento de reconexión

A aplicación reconecta co último nodo elixido ao arrancar. Podes cambiar de transporte desde a pestana **Conectar** en calquera momento.

Un nodo atende unha conexión WebSocket á vez. Cando outra aplicación a toma («Outra aplicación tomou a conexión WebSocket deste dispositivo»), ou o nodo a pecha por unha mensaxe demasiado grande, a aplicación non reconecta por conta propia, aínda que a rede volva. Conecta de novo desde a pestana **Conectar** para recuperala.

Para desconectar, toca o botón de desconexión na pestana **Conectar**:

![Desconectar do nodo](../../assets/screenshots/connections_disconnect.png)

## Mosaico de axustes rápidos

En Android podes engadir un mosaico **MT_SW_APP** aos Axustes rápidos: baixa a persiana de notificacións, toca o botón de editar (lapis) e arrastra o mosaico ao seu sitio.

- **Conectado** - o mosaico está activo e mostra o nome curto do teu nodo. Tócao para desconectar, igual que o botón de desconexión da pestana **Conectar**.
- **Conectando** - o mosaico está activo e di «Conectando». Tócao para cancelar.
- **Desconectado** ou **Dispositivo durmido** - o mosaico está apagado. Tócao para reconectar co último nodo elixido.
- **Ningún dispositivo seleccionado** - toca o mosaico para abrir a pestana **Conectar** e elixir un nodo.

Desconectar esquece o nodo elixido, así que despois dunha desconexión o mosaico abre a pestana **Conectar**. Se Android non deixa á aplicación reconectar en segundo plano, o mosaico abre a aplicación en lugar de iso, e a conexión comeza desde aí. Nun teléfono bloqueado, o mosaico pide primeiro desbloquear.

## Conexións de escritorio

En escritorio (Linux/macOS/Windows), a aplicación admite:
- **Bluetooth (BLE)** — mediante a biblioteca Kable; funciona en macOS, Linux e Windows
- **Serie USB** — método principal de conexión con cable
- **TCP/IP** — para nodos conectados á rede, ou [WebSocket](#websocket) con un URL `ws://`

Consulta [Aplicación de escritorio](desktop) para os detalles de cada plataforma e os atallos de teclado.

## Conexións web

A aplicación web chega a un dispositivo pola API Bluetooth e serie propia do navegador, e pola rede por [WebSocket](#websocket), así que o que ofrece depende do navegador:

| Transporte | Funciona en |
|---|---|
| Bluetooth | Chrome, Edge e Opera en Windows, macOS, ChromeOS e Android. Chrome en Linux necesita `chrome://flags/#enable-experimental-web-platform-features`. |
| Serie USB | Chrome, Edge e Opera nun ordenador. |
| Rede | Todos os navegadores, a un nodo que sirva a API WebSocket para teléfono. Un navegador non pode abrir a conexión TCP no porto `4403`. |

O selector mostra só os transportes que este navegador ten, e unha tarxeta di o que falta e que navegadores o teñen. Firefox e Safari non teñen nin Bluetooth nin serie, así que só ofrecen **Rede**.

- **Bluetooth:** **Buscar dispositivos Bluetooth** abre o selector de dispositivos do navegador. Escoller un nodo alí é a selección, e a aplicación conecta de inmediato. Un nodo que precisa vinculación fai que o sistema pida o seu PIN, o da pantalla do nodo ou o seu PIN fixo.
- **Serie USB:** o navegador só lista os portos que permitiches a esta web usar, así que un nodo conectado non aparece por si só. **Engadir dispositivo serie…** abre o selector de portos do navegador, filtrado aos chips e placas serie USB que usan os nodos de malla, e conecta ao porto que escolles. **Mostrar todos os portos serie…** abre o selector sen filtro. Unha placa coñecida aparece polo nome, como RAK4631, e os demais portos polo seu chip ou ID USB.
- **Rede:** **Engadir dispositivo manualmente…** acepta un URL `ws://` ou `wss://`, ou un servidor simple. Un servidor simple no porto `443` ou `9443`, onde o firmware serve TLS, conecta con `wss://`, e no porto `80` con `ws://`; en calquera outro porto usa `wss://` cando a propia páxina se abriu por `https://` e `ws://` no resto de casos. En meshtasticd usa o porto `9443`: o seu `HTTPPort` simple só escoita no propio nodo a menos que se active `HTTPBindAll`. Un enderezo IPv6 vai entre corchetes, como `[fd00::1]`. Non hai busca de rede nun navegador. Un enderezo `wss://` precisa primeiro que se acepte o certificado do nodo: abre `https://` e o enderezo e o porto do nodo nunha pestana, por exemplo `https://192.168.1.50:9443`, e acepta o aviso. Chrome pregunta se permite o acceso á rede local a primeira vez que unha páxina aberta por `https://` chega a un nodo; algúns navegadores bloquean un enderezo `ws://` desde esa páxina, así que usa `wss://` nese caso. Un navegador non lle di á páxina por que falla un WebSocket, así que a mensaxe da aplicación enumera o que comprobar para o enderezo que probou.

## Temas relacionados

- [Primeiros pasos](onboarding) — configuración e permisos da primeira execución
- [Axustes — Dispositivo e usuario](settings-radio-user) — Bluetooth, rexión e configuración de rede
- [Mensaxes e canles](messages-and-channels) — envía a túa primeira mensaxe cando o nodo estea conectado
- [Nodos](nodes) — mira quen máis está na túa malla
- [Aplicación de escritorio](desktop) — detalles de conexión específicos do escritorio
- [Dispositivos compatibles](https://meshtastic.org/docs/hardware/devices) — lista completa de nodos compatibles en meshtastic.org
