---
title: Axustes — Módulos e administración
parent: Guía de usuario
nav_order: 8
last_updated: 2026-12-27
description: Configure optional feature modules (MQTT, telemetry, canned messages, TAK, and more) and perform device administration.
aliases:
  - modules
  - module-config
  - administration
---

# Axustes — Módulos e administración

Configura os módulos de funcións opcionais e realiza a administración do dispositivo. Os módulos amplían MT_SW con capacidades especializadas — cada un pode activarse ou desactivarse de forma independente.

Activa só os módulos que usas. Desactivar os non usados reduce o tempo de antena, aforra batería e simplifica a configuración. Un módulo que esperas pode faltar por tres motivos: a función do teu nodo non o activa, o firmware é anterior á versión que o engadiu, ou a compilación do firmware o exclúe para este hardware.

Os axustes dos módulos usan unha disposición por tarxetas, con interruptores, listas desplegables, campos de texto e controis deslizantes:

![Un axuste de interruptor na posición activada](../../assets/screenshots/settings_switch.png)

![Un axuste de lista desplegable, despregado para mostrar a súa lista de opcións](../../assets/screenshots/settings_dropdown.png)

![Un axuste de campo de texto co valor introducido](../../assets/screenshots/settings_text_field.png)

![Unha tarxeta de axustes de módulo co seu título e os controis agrupados](../../assets/screenshots/settings_titled_card.png)

## Configuración dos módulos

Todos os módulos están en **Axustes → Configuración do módulo**.

Gardar unha pantalla de módulo reinicia o nodo: o botón di **Gardar e reiniciar**, e o nodo non é accesible durante uns segundos despois. Notificación externa e Baliza da malla son as excepcións: o seu botón di **Gardar**. A Notificación externa pode aínda reiniciar o nodo para algúns cambios, mentres que un cambio na Baliza da malla se aplica sen reinicio.

### Módulo MQTT

Conecta as mensaxes da malla con un broker MQTT e viceversa, para ter conectividade a internet. Así é como amplías a túa malla máis aló do alcance LoRa ou a integras con sistemas de domótica.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Enderezo | Enderezo do broker MQTT | `mqtt.meshtastic.org` |
| Cifrado activado | Os paquetes publicados seguen cifrados coa clave do canal | Activado |
| Saída JSON activada | Publica e consume mensaxes MQTT en JSON. Móstrase só para un nodo con firmware anterior ao 2.8, que eliminou o soporte JSON, ou mentres o axuste segue activo | Desactivado |
| Informe ao mapa | Publica a posición no mapa público — ver a tarxeta de informe ao mapa que segue | Desactivado |
| Proxy de cliente MQTT | Deixa que a aplicación conectada leve o tráfico MQTT do nodo, en vez de que o nodo chegue ao broker por si mesmo | Desactivado |
| MQTT activado | Activa a ponte MQTT | Desactivado |
| Proxy MQTT nesta aplicación | A metade da aplicación do **Proxy de cliente MQTT**: se esta aplicación actúa como esa retransmisión. Mostra se a retransmisión está en marcha, e só se pode activar mentres **MQTT activado** e **Proxy de cliente MQTT** están activos. Ver [MQTT](mqtt) | — |
| Contrasinal | Contrasinal de autenticación | O do broker público |
| Tema raíz | Ruta base do tema MQTT | `msh` |
| TLS activado | Usa unha conexión segura | Desactivado |
| Usuario | Nome de usuario de autenticación | O do broker público |

Activar **Informe ao mapa** mostra unha tarxeta de consentimento titulada *Consentimento para compartir datos do nodo sen cifrar
por MQTT*, cun interruptor **Estou de acordo.** debaixo. O resto da tarxeta non existe na pantalla
ata que aceptes:

| Axuste | Descrición |
|---------|-------------|
| Estou de acordo. | Consentimento explícito para transmitir os datos do teu nodo, incluída unha posición aproximada, sen cifrar. O informe ao mapa non arranca sen el |
| Intervalo de publicación no mapa | Cada canto informar. Unha lista desplegable de intervalos fixos de 1 hora a 72 horas — non se ofrece ningún máis curto |
| Control deslizante de precisión | O control deslizante non ten etiqueta propia. Fixa con que precisión se publica a túa posición, de 12 a 15; a liña debaixo mostra *±* a distancia resultante, nas túas propias unidades |

Ver [MQTT](mqtt) para unha guía detallada de uso, con cifrado, privacidade e configuración do broker.

### Módulo serie

Activa a comunicación pola porta serie para integracións con dispositivos externos (módulos GPS, sensores ou hardware propio). Cando está activo, a porta serie do nodo pode enviar e recibir datos protobuf ou de texto, o que permite que microcontroladores ou computadores externos interactúen coa malla.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Baudios | Velocidade da porta, de **110 baudios** a **921600 baudios** | Predeterminado |
| Eco | Devolve pola porta serie os paquetes que envías | Desactivado |
| Modo | Que protocolo fala a porta: **Predeterminado**, **Simple**, **Protobufs**, **Mensaxe de texto**, **Posicións NMEA** ou **CalTopo**, e ademais `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` e `LOGTEXT` cos seus nomes de firmware | Predeterminado |
| Substituír a porta serie da consola | Toma a porta que normalmente usa a consola de depuración | Desactivado |
| Pin GPIO de recepción de datos (rxd) / Pin GPIO de transmisión de datos (txd) | Pines GPIO para a conexión serie | 0 |
| Serie activada | Activa a comunicación serie | Desactivado |
| Tempo de espera | Canto esperar antes de tratar os datos recibidos como un paquete completo. 0 usa 250 ms | 0 |

### Módulo de notificación externa

Controla alertas de zumbador, LED ou vibración no hardware do teu nodo. É útil para dispositivos que deben sinalar fisicamente cando chega unha mensaxe — especialmente nas instalacións sen vixilancia ou ao aire libre.

Hai dous disparadores independentes — unha **mensaxe** entrante e un carácter de **campá** recibido —
e cada un pode activar por separado o LED, o zumbador e o motor de vibración, o que dá seis interruptores. O
firmware activa o módulo, e escolle as saídas, no hardware que ten zumbador, motor de vibración
ou LED de notificación; nos demais, todo comeza desactivado.

| Axuste | Descrición |
|---------|-------------|
| Activo | Se o pin do LED é activo en alto ou en baixo. Móstrase cando se define o **Pin GPIO de saída** |
| Alertar ao recibir unha campá / Alerta GPIO do zumbador ao recibir unha campá / Alerta GPIO do motor de vibración ao recibir unha campá | Que saídas se activan ao recibir un carácter de campá |
| Alertar ao recibir unha mensaxe / Alerta GPIO do zumbador ao recibir unha mensaxe / Alerta do motor de vibración | Que saídas se activan cando chega unha mensaxe |
| Notificación externa activada | Interruptor xeral do módulo |
| Duración da saída GPIO | Canto dura cada alerta |
| Tempo de insistencia | Segue repetindo a alerta durante este tempo ata que se recoñeza. **Sen definir** desactiva a insistencia |
| Pin GPIO de saída | Pin ao que está conectado o LED |
| Pin GPIO de saída do zumbador | Pin ao que está conectado o zumbador |
| Pin GPIO de saída do motor de vibración | Pin ao que está conectado o motor de vibración |
| Melodía | O tono que soa nun zumbador PWM, en RTTTL. Pódese importar desde un ficheiro |
| Usar I2S como zumbador | Envía a alerta por unha saída de audio I2S no seu lugar |
| Usar zumbador PWM | Controla o zumbador con PWM, o que permite tons e non un só ton. Móstrase cando se define o **Pin GPIO de saída do zumbador** |

### Módulo de almacenar e reenviar

Almacena en búfer as mensaxes para os nodos que estiveron temporalmente fóra de liña, e despois as reproduce cando ese nodo se reconecta. É esencial nas mallas onde os nodos entran e saen do alcance con regularidade — garante que as mensaxes non se perdan durante desconexións breves. Un servidor necesita un ESP32 con PSRAM ou un nodo `meshtasticd` de Linux. Un nodo coa función Router ou Router tardío actúa como servidor aínda que o axuste de servidor estea desactivado.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Máximo de historial devolto | Número máximo de mensaxes almacenadas que se devolven por petición. 0 usa 25 | 0 |
| Xanela de historial devolto | Até canto atrás, en minutos, se devolven as mensaxes almacenadas. 0 usa 240 | 0 |
| Número de rexistros | Número máximo de mensaxes que se almacenan. 0 usa tres cuartos da PSRAM libre | 0 |
| Enviar latido | Anuncia de forma periódica que este nodo é un servidor de almacenar e reenviar | Desactivado |
| Servidor | Actúa como servidor de almacenar e reenviar para a malla | Desactivado |
| Almacenar e reenviar activado | Activa almacenar e reenviar | Desactivado |

### Módulo de proba de alcance

Ferramenta automatizada de proba de alcance para avaliar a calidade da ligazón entre nodos. Cando está activa, o nodo emite de forma periódica mensaxes de proba con contadores crecentes. Un nodo receptor rexistra esas mensaxes, o que permite afastarte a pé ou en coche e despois analizar a que distancia deixaron de chegar.

A proba de alcance só funciona nun canal primario asegurado. Mentres o teu
canal primario siga usando a clave predeterminada do canal, os controis de intervalo
e CSV quedan desactivados — aínda podes desactivar un módulo xa activo — e
gardar desactiva o módulo á forza se o canal volveu a ser público.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Proba de alcance activada | Activa a proba de alcance | Desactivado |
| Gardar | Rexistra os datos de proba recibidos como CSV no propio sistema de ficheiros do nodo. Só nodos ESP32 | Desactivado |
| Intervalo de emisión | Tempo entre as emisións de proba, escollido nunha lista de intervalos fixos. **Sen definir** deixa de enviar | Sen definir |

### Módulo de telemetría

Controla que datos de telemetría comparte o teu nodo coa malla. A telemetría inclúe o estado do dispositivo (batería, tempo de actividade) e os datos dos sensores ambientais (temperatura, humidade, presión).

Cada un dos catro grupos de métricas ten o seu propio interruptor de activación e o seu propio intervalo, así que podes
informar do estado da batería con frecuencia e dos sensores con pouca frecuencia. Os intervalos van de 30 minutos a 72 horas.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Métricas da calidade do aire activadas | Informa dos datos dos sensores de partículas e de CO₂ | Desactivado |
| Intervalo das métricas da calidade do aire | Cada canto informar delas | — |
| Difundir métricas do dispositivo | Envía as métricas do dispositivo á malla. Cando está desactivado, só chegan aos clientes conectados. Móstrase só no firmware 2.7.13 e posteriores | Desactivado |
| Intervalo das métricas do dispositivo | Cada canto informar da batería, do tempo de actividade e do uso do canal | — |
| Mostrar en Fahrenheit | Usa °F na pantalla do dispositivo. Só afecta á pantalla do nodo — a aplicación segue a configuración rexional do teu teléfono, ver [Unidades e configuración rexional](units-and-locale) | Desactivado |
| Métricas do ambiente activadas | Informa dos sensores ambientais conectados | Desactivado |
| Intervalo das métricas do ambiente | Cada canto informar delas | — |
| Medición de enerxía activada | Informa das lecturas de tensión e corrente por canal | Desactivado |
| Intervalo das métricas de enerxía | Cada canto informar delas | — |
| Pantalla de enerxía | Mostra tamén as lecturas de enerxía na pantalla do dispositivo | Desactivado |
| Mostrar calidade do aire na pantalla do dispositivo | Mostra tamén as lecturas da calidade do aire na pantalla do dispositivo. Móstrase desde o firmware 2.7.18 | Desactivado |
| Mostrar ambiente na pantalla do dispositivo | Mostra tamén as lecturas do ambiente na pantalla do dispositivo | Desactivado |

Ver [Telemetría e sensores](telemetry-and-sensors) para os sensores admitidos e as recomendacións de configuración.

### Módulo de mensaxes predefinidas

Mensaxes preconfiguradas accesibles desde os botóns físicos do nodo (para nodos con codificadores rotativos, teclados ou hardware de entrada similar). Define unha lista de mensaxes de envío rápido que se poden transmitir sen un teléfono conectado — ideal para uso en campo.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Evento de xiro horario / Evento de xiro antihorario / Evento de pulsación do codificador | Que evento de tecla produce cada acción do codificador: **Ningún**, **Arriba**, **Abaixo**, **Esquerda**, **Dereita**, **Seleccionar**, **Atrás** ou **Cancelar** | Ningún |
| Mensaxes | Lista de mensaxes separadas por saltos de liña | Baleiro |
| Pin A / Pin B / Pin de pulsación | Os tres pines aos que está conectado o codificador rotativo | 0 |
| Codificador rotativo | Usa un codificador rotativo como dispositivo de entrada | Desactivado |
| Enviar campá | Envía un carácter de campá xunto coa mensaxe, para que o módulo de Notificación externa dun nodo receptor poida soar | Desactivado |
| Entrada arriba/abaixo/seleccionar | Un esquema de entrada separado e máis simple, con botóns de arriba, abaixo e seleccionar en vez dun codificador | Desactivado |

Algunhas placas con codificadores ou teclas integrados traen os axustes de entrada xa cubertos. Dous campos máis antigos,
**Mensaxe predefinida activada** e **Permitir fonte de entrada**, aparecen só para un nodo con firmware
anterior ao 2.7, ou mentres aínda teñan un valor.

### Módulo de audio

Soporte de audio Codec2 para comunicación de voz de baixo ancho de banda pola malla. Esta é unha función **experimental** que codifica a voz en paquetes de datos moi pequenos usando o códec Codec2. Necesita hardware específico, un micrófono e un altofalante I2S, e a calidade de voz é baixa.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Taxa de bits | Taxa de bits de Codec2, de **450 bps** a **3200 bps**. As taxas máis baixas usan menos ancho de banda e dan un audio peor | Predeterminado |
| Codec2 activado | Activa o módulo de audio | Desactivado |
| Pin de reloxo I2S | Pin GPIO para o reloxo de bits I2S | 0 |
| Pin de entrada de datos I2S | Pin GPIO para os datos de entrada I2S | 0 |
| Pin de saída de datos I2S | Pin GPIO para os datos de saída I2S | 0 |
| Pin de selección de palabra I2S | Pin GPIO para a selección de palabra I2S | 0 |
| Pin PTT | Pin GPIO para o botón de falar (premer para falar). 0 usa o GPIO 39 | 0 |

### Módulo de hardware remoto

Control GPIO pola malla. Permite que un nodo remoto lea ou escriba pines GPIO noutro nodo — útil para activar relés, ler interruptores ou controlar hardware externo a distancia.

> ⚠️ **Aviso:** activar **Permitir acceso a pines non definidos** dá aos nodos remotos acceso a todos os pines GPIO, o que podería interferir co hardware propio do nodo. Actívao só en nodos GPIO dedicados.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Permitir acceso a pines non definidos | Permite o acceso a calquera pin GPIO (risco de seguridade) | Desactivado |
| Pines dispoñibles | Até 4 pines GPIO que este nodo expón para lectura e escritura remotas | Ningún |
| Hardware remoto activado | Activa o acceso GPIO remoto | Desactivado |

### Módulo de información de veciños

Emite información sobre os veciños que se escoitan directamente, o que permite mapear a topoloxía da malla. Cada nodo activado comparte de forma periódica unha lista dos outros nodos que pode escoitar e a súa calidade de sinal.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Información de veciños activada | Activa a emisión de información de veciños | Desactivado |
| Emitir por LoRa | Emite tamén a información de veciños por LoRa, non só por MQTT e pola aplicación conectada. Non dispoñible nun canal que usa a clave e o nome predeterminados | Desactivado |
| Intervalo de actualización | Cada canto emitir a lista de veciños, en segundos. Mínimo 4 horas | 0 (predeterminado do firmware) |

Ver [Descubrimento da malla local](discovery) para saber como usar os datos de veciños na exploración da topoloxía da malla.

### Módulo de iluminación ambiental

Controla os NeoPixel integrados ou outros LED RGB direccionables en hardware compatible. Pode servir como indicador visual de estado, luz de notificación ou efecto decorativo.

Escolle a cor coa fila **Cores predefinidas** da mostra ou cos controis deslizantes **Vermello**, **Verde** e **Azul**.
**Avanzado** abre campos numéricos para os mesmos tres valores.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Corrente | Corrente de alimentación do LED, de 0 a 31 | 10 |
| Estado do LED | Acende ou apaga o LED | Desactivado |
| Vermello / Verde / Azul | Valores individuais dos canais de cor, de 0 a 255 | Calculado a partir do número do nodo |

### Módulo do sensor de detección

Converte o teu nodo nun sistema de alerta de movemento ou de porta. Cando un pin GPIO detecta un cambio de estado (movemento detectado, porta aberta), o nodo emite unha mensaxe de alerta pola malla.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Sensor de detección activado | Activa o sensor de detección. Tamén ten que estar activo nos nodos que reciben as súas alertas ou representan o seu rexistro | Desactivado |
| Pin GPIO a vixiar | Pin GPIO conectado ao sensor. 0 desactiva o módulo | 0 |
| Tempo mínimo entre emisións de detección | Tempo mínimo entre as emisións de alerta | 0, que o firmware trata como 1 hora (12 horas nas funcións Router) |
| Nome | Nome propio deste sensor, usado nas súas mensaxes | Baleiro |
| Enviar campá | Inclúe un carácter de campá nas alertas | Desactivado |
| Intervalo de emisión do estado | Cada canto enviar o estado do sensor, detecte ou non algo. **Sen definir** envía só ao detectar | Sen definir |
| Tipo de disparador | Como se asigna o estado do pin a un evento de detección: **Alto**, **Baixo**, **Flanco de subida**, **Flanco de baixada**, **Calquera flanco alto** ou **Calquera flanco baixo** | Alto |
| Usar resistencia de pull-up interna | Activa a resistencia de pull-up interna do pin | Desactivado |

### Módulo Paxcounter

Contador de persoas que usa peticións de sondaxe Wi-Fi e BLE. Conta os dispositivos próximos escoitando pasivamente as peticións de sondaxe que emiten os teléfonos e os portátiles ao buscar redes. Só dispoñible nos dispositivos ESP32. Os recontos son aproximados, porque unha persoa pode levar varios dispositivos, así que o módulo serve para estimar o tránsito de persoas en inicios de sendeiros ou en lugares de eventos.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Límite BLE (dBm) | O mesmo corte para os anuncios BLE | 0, que o firmware trata como −80 dBm |
| Contador PAX activado | Activa o recontado de persoas. Wi-Fi e Bluetooth teñen que estar apagados no nodo para que funcione | Desactivado |
| Intervalo de actualización | Cada canto informar dos recontos | — |
| Límite Wi-Fi (dBm) | Ignora as sondaxes Wi-Fi máis débiles que isto, para que non se contén os dispositivos lonxanos | 0, que o firmware trata como −80 dBm |

### Módulo de mensaxe de estado

A mensaxe de estado non ten pantalla de módulo. Edítase xunto co resto da identidade do nodo, en
[Axustes — Dispositivo e usuario](settings-radio-user#perfil-de-usuario).

### Módulo Baliza da malla

Emite un convite á túa malla e recibe os convites
doutros. A entrada aparece só nos nodos con firmware 2.8.0 ou
posterior. Ver [Descubrimento da malla local](discovery) para o percorrido completo.

### Módulo TAK

Integración de Team Awareness Kit para a interoperabilidade con ATAK e WinTAK. A entrada leva o nome **TAK
(ATAK)**. Antes de que aparezca na lista de módulos teñen que cumprirse dúas cousas: o nodo ten
firmware 2.8.0 ou posterior, e a súa **Función do dispositivo** en **Axustes → Configuración do dispositivo →
Dispositivo** está en **TAK** ou **Rastrexador TAK**. Ver [Integración con TAK](tak) para a configuración e o uso detallados.

## Administración

### Administración remota

A administración remota cambia os axustes doutro nodo pola malla. O nodo de destino ten que listar a clave pública do teu nodo como unha das súas entradas **Clave de administrador**, definida na súa pantalla **Axustes → Seguridade**.

1. Toca o nodo de destino na lista de nodos para abrir a súa pantalla de detalles.
2. Na tarxeta **Administración**, toca **Administración remota**. A aplicación establece primeiro unha sesión co nodo, mostrando *Estabelecendo sesión remota…*, e despois abre os seus **Axustes**.
3. Modifica a configuración.
4. Toca **Gardar** ou **Gardar e reiniciar**. Os cambios envíanse pola malla.

### Accións do dispositivo

**Axustes → Administración** contén accións dunha soa vez, cada unha tras un diálogo de confirmación que indica o nodo ao que chegará:

| Acción | Que fai |
|---|---|
| Fixar a hora | Envía o reloxo do teu teléfono ao nodo |
| Reiniciar | Reinicia o nodo |
| Reiniciar en modo DFU | Reinicia un nodo nRF52 no seu cargador de arranque, onde queda fóra da malla ata que se grave un firmware novo ou se restablece. Co cargador de arranque 2.6.0 e posteriores arranca o firmware instalado despois de 6 minutos sen actividade de actualización. Móstrase só nos nodos nRF52 |
| Apagar | Apaga o nodo |
| Restablecemento de fábrica | Devolve todos os axustes ao seu predeterminado de fábrica |
| Restablecer a base de datos de nodos | Borra a base de datos de nodos. Este diálogo leva un interruptor **Conservar os favoritos?** |

> ⚠️ **Aviso:** o restablecemento de fábrica borra todos os axustes, canles e claves, e non se pode desfacer. Antes de restablecer, usa **Exportar configuración** para gardar os axustes do nodo e **Claves de copia de seguridade** na pantalla de Seguridade para gardar as súas claves, así poderás restaurar ambas despois.

### Copia de seguridade e restauración

**Axustes → Copia de seguridade e restauración** escribe toda a configuración do nodo conectado nun ficheiro con
**Exportar configuración**, e le de novo un ficheiro gardado con **Importar configuración**.
Os axustes de xestión do tráfico exportanse, pero non se aplican ao importar. Exporta antes dun
restablecemento de fábrica, ou para copiar a configuración dun nodo noutro. A sección móstrase só para o
teu propio nodo, non pola administración remota.

A mesma sección fai a copia de seguridade dos datos propios da aplicación para un nodo:
as súas mensaxes e nodos tal como os garda a aplicación, non os axustes do nodo.

- **Facer copia de seguridade dos datos da aplicación** garda eses datos nun ficheiro co nome do nodo e a data. Tamén inclúe as excursións coas súas fotos, os resultados gardados do planificador, o historial dos dispositivos, as zonas de propagación gardadas, as capas de mapa importadas e as conversas e a memoria do asistente. Ao restaurar engádense e non se borran as demais (a lista de resultados do planificador e o historial do mesmo dispositivo tómanse da copia). Os mapas descargados, o terreo, os edificios e os modelos quedan fóra da copia.
- **Restaurar os datos da aplicación** substitúe as mensaxes e os nodos da aplicación para ese nodo por unha
  confirmación. Acepta unha copia de seguridade non danada desta versión da aplicación ou dunha anterior, pero non
  dunha versión cunha base de datos máis nova.
  versión da base de datos. A restauración faise efectiva despois de reiniciar a aplicación e reconectar ese nodo.

Ambas accións desconectan antes o nodo, despois de preguntar, e actúan sobre os datos
do nodo que estaba conectado. Sen ningún nodo conectado, actúan sobre o nodo conectado
máis recentemente. Quedan desactivadas, coa liña *Conecta primeiro un dispositivo. Aínda non hai datos da
aplicación para copiar ou restaurar.*, ata que a aplicación garde datos de algún nodo.

### Avanzado

**Axustes → Avanzado** reúne as ferramentas que len ou reescriben o estado local, e tamén se
mostra só para o teu propio nodo: **Actualización do firmware** no hardware con OTA, **Limpar a
base de datos de nodos**, **Servidor TAK**, **Descubrimento da malla local** e o **Panel de depuración**.

#### Limpar a base de datos de nodos

Elimina nodos da túa base de datos — da copia da aplicación *e* da propia
do nodo, así que non é unha limpeza só de visualización. Os dous filtros combínanse
en vez de actuar por separado; a pantalla o indica como *As seleccións son acumulativas*.

- **Limpar os nodos vistos por última vez hai máis de N días** — aplícase sempre. O control deslizante vai de
  7 días a 365 e comeza en 30; con **Limpar só os nodos descoñecidos** activado, o seu mínimo baixa a 0.
- **Limpar só os nodos descoñecidos** — limita a mesma purga aos nodos que nunca
  enviaron a súa información de usuario. O límite de antigüidade segue aplicándose por riba.

A pantalla lista os nodos postos na cola para borrar mentres mueves os filtros. **Limpar agora** leva a
cabo a purga, despois dunha confirmación máis, e non se pode desfacer. Os nodos favoritos, os nodos
ignorados e os nodos cunha clave pública escoitada nos últimos sete días non se eliminan nunca, sexan
cales sexan os filtros — por iso a lista da cola pode ser máis curta do que esperas.

#### Panel de depuración

Abre as lapelas **Paquetes** e **Rexistros da aplicación** para ver, filtrar e exportar a saída de diagnóstico. Ver [Rexistros de depuración](debug-logs) para o percorrido completo.

### Axustes da aplicación

A sección **Aplicación** da pantalla **Axustes** configura a aplicación en vez do nodo, e
aparece só cando o teu propio nodo está seleccionado. Contén, por orde:

- **Permitir análises e informes de fallos.** — acepta ou rexeita os diagnósticos. Só na versión de Google Play.
- **Fornecer a localización do teléfono á malla** — comparte a posición deste teléfono cando o nodo non ten fixación GPS. Necesita localización precisa: con localización aproximada permitida, activalo pide a precisa. Mentres o teléfono está
  quieto, o seu GPS descansa: despois de tres fixacións seguidas na mesma zona, coa precisión coa que o teu nodo comparte a súa posición, a aplicación deixa de pedir localización até que o teléfono
  se mova, e o nodo segue emitindo a última posición. O GPS queda activo cando ningún canal comparte unha posición, con precisión total, na función Perdido e atopado, ou nun teléfono sen sensor de movemento.
- **Codificación compacta para cirílico** — como se tratan os caracteres que se parecen nos nomes.
- **Idioma**, **Tema** e **Unidades**. Ademais do tema claro, escuro e dinámico, **Tema** ten dous temas de **branco e negro** (claro: fondo branco e texto escuro; escuro: fondo negro e texto claro). Neles, todo o interior da aplicación está en tons de gris,
  incluídos a sinal, os gráficos, as cores dos nodos e o mapa. Os diálogos e os menús poden seguir mostrando algunhas cores. **Unidades** é métrico, imperial ou seguir o sistema, e é a entrada á que te leva [Unidades e configuración rexional](units-and-locale).
- **Mostrar as marcas de tempo completas das mensaxes**.
- **Límite da caché da base de datos de dispositivos**, que fixa cantas bases de datos de radios se conservan neste dispositivo. Ao superar o límite, elimínase a base de datos da radio usada menos recentemente, coas mensaxes incluídas.
- **Exportar paquetes de proba de alcance**, **Exportar todos os paquetes** e **Exportar a base de datos de nodos**. Os dous ficheiros de paquetes rematan coas columnas **link**, **connected** e **replay**: como estaba conectada a radio, cando comezou esa conexión e se a radio escoitou o paquete antes de que a aplicación se conectase. Están baleiras nas filas rexistradas por unha versión anterior á 2.8.7.
- **Disposición de nodos** — canto detalle mostra cada fila da lista de nodos.
- **Configuración Wi-Fi para mPWRD-OS** — ver [Conexións](connections).
- **Filtro de mensaxes** — oculta as mensaxes entrantes que conteñen
  as palabras que indicas. Sen palabras configuradas non fai nada.
- **IA do sistema** — aparece só onde hai
  funcións da aplicación dispoñibles; ver [Funcións da aplicación](app-functions).

Unha sección **Permisos** sitúase por riba de **Aplicación**, para que un usuario que saltou un permiso durante a
incorporación poida volver a el. **Información** queda debaixo, con **Mostrar a introdución**,
**Notificacións da aplicación**, **Axustes do sistema**, **Acerca de**, a versión da aplicación e **Chirpy Hop**,
o xogo de correr. **Axuda e documentación** pecha a pantalla.

### Acerca de

**Axustes → Acerca de** mostra a identidade propia da aplicación, non a do nodo, en tres seccións:

- **Que é MT_SW?** — unha breve descrición do proxecto.
- **Aplicacións** — abre con **Precisas hardware?**, un carrusel rotatorio de dispositivos populares
  que leva a onde mercalo. Tamén lista o repositorio de GitHub,
  a versión da aplicación en uso e **Recoñecementos** (ver a seguinte sección).
- **Información do proxecto** — ligazóns ao sitio web, a esta documentación e
  á licenza GNU GPL v3 coa que se publica a aplicación.

O pé indica o copyright e que a aplicación é software libre sen garantía, que podes redistribuír baixo
a mesma licenza.

### Recoñecementos

Accesible desde **Acerca de**, lista todas as bibliotecas de código aberto que inclúe a aplicación, coa súa licenza,
xerada en tempo de compilación por AboutLibraries.

### Resolución de problemas da administración remota

- **«Non se puido chegar ao nodo — inténtao de novo ou achégate.»** O destino pode estar fóra de alcance ou fóra de liña, ou non listar a clave pública do teu nodo como clave de administrador. Revisa as entradas **Clave de administrador** do nodo de destino.
- **«Conecta un dispositivo para administrar os nodos remotos.»** O teu propio nodo non está conectado. Reconéctao desde a pantalla [Conexións](connections).
- **Os cambios non se aplican** — algúns axustes precisan un reinicio para entrar en vigor. Proba a acción Reiniciar despois de gardar.

## Temas relacionados

- [Axustes — Dispositivo e usuario](settings-radio-user) — axustes básicos do nodo e do perfil de usuario
- [Referencia da configuración dos módulos](https://meshtastic.org/docs/configuration/module) — documentación detallada dos módulos en meshtastic.org
- [Preguntas frecuentes](https://meshtastic.org/docs/faq/) — preguntas habituais en meshtastic.org
