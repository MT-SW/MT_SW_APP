---
title: Axustes — Dispositivo e usuario
parent: Guía de usuario
nav_order: 7
last_updated: 2026-12-18
description: Configure your node hardware, LoRa presets, user profile, position sharing, power management, and security.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Axustes — Dispositivo e usuario

Configura a identidade de usuario do teu nodo, a rexión e os parámetros LoRa, o comportamento da posición e da enerxía, a conectividade de rede e Bluetooth, e os axustes de seguridade.

## Como funcionan estas pantallas

Todo isto está na pantalla **Axustes**. **Usuario**, **LoRa**, **Canles** e **Seguridade** aparecen
alí directamente, baixo **Configuración**. **Dispositivo**, **Posición**, **Enerxía**, **Rede**, **Pantalla** e **Bluetooth** están un
nivel máis abaixo, en **Axustes → Configuración do dispositivo**. **Rede** aparece só nos
nodos con Wi-Fi ou Ethernet, e **Bluetooth** só nos nodos con Bluetooth.

O campo **Buscar axustes** na parte superior da pantalla **Axustes** atopa un axuste polo seu nome,
a súa descrición ou un termo relacionado, como *ttl* para **Límite de saltos**. Ao escoller un
resultado, ábrese a pantalla que contén o axuste, desprázase até el e resáltase durante un
momento. Mentres administras un nodo remoto, os resultados deixan fóra os axustes da aplicación deste teléfono.

Sen ningún nodo conectado, as pantallas abren igualmente e mostran os últimos axustes
lidos do teu nodo, baixo a liña *Conecta a un dispositivo para
cambiar estes axustes.* Os controis quedan desactivados ata que se conecte un nodo.

Os axustes usan controis de preferencias estándar — listas desplegables, interruptores e controis deslizantes:

| Control | Captura |
|---------|------------|
| Lista desplegable | ![Un axuste de lista desplegable, despregado para mostrar a súa lista de opcións](../../assets/screenshots/settings_dropdown.png) |
| Interruptor | ![Un axuste de interruptor na posición activada](../../assets/screenshots/settings_switch.png) |
| Control deslizante | ![Un axuste de control deslizante co seu valor numérico actual](../../assets/screenshots/settings_slider.png) |

## Axustes de usuario

### Perfil de usuario

En **Axustes → Usuario**. A pantalla tamén mostra o **ID do nodo** e o **Modelo de hardware**, só de lectura.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Radioafeccionado con licenza (Ham) | Actívao se tes unha licenza de radioafeccionado. Activalo pasa por un diálogo de confirmación, porque o modo con licenza quita as claves de cifrado do canal e envía todo o tráfico en texto plano. No firmware que asina paquetes, o resumo engade que un NodeInfo asinado vincula o teu indicativo á clave do teu nodo sen demostrar que tes a licenza, e que a asinatura detecta cambios pero non fai o tráfico privado nin evita a repetición. No teu propio nodo, entón, cambia o nome de **Nome longo** a **Indicativo** (ata 7 caracteres) e engade un **Nome longo** aparte e opcional que se achega ao indicativo. Na administración remota o campo segue como **Nome longo** | Desactivado |
| Nome longo | O nome que emite o teu nodo. Ata 24 bytes no firmware 2.8 ou posterior, e 39 no firmware máis antigo. Para renomear outro nodo só neste dispositivo, ver [Nomes visibles](nodes#nomes-visibles) | Definido polo firmware |
| Nome curto | Ata catro caracteres | Definido polo firmware |
| Mensaxe de estado | Un estado breve e público en texto libre que os outros nodos mostran xunto ao teu, ata 80 bytes, borrado co **✕** do campo. O nodo emíteo pola malla cando o cambias e de novo cada 12 horas. Necesita firmware 2.7.20 ou posterior, e en caso contrario non aparece | Baleiro |
| Non mensaxeable | Marca o nodo como non vixiado ou de infraestrutura, un ao que ninguén debería tentar enviar mensaxes. Esta aplicación mostrao cunha icona na lista de nodos. Para cambialo fai falta firmware 2.6.9 ou posterior | Desactivado |

### Aplicar os cambios

O pé aparece en canto cambias algo. **Descartar** tira o cambio, e o outro botón escríbeo no nodo: di **Gardar e reiniciar** nas pantallas que o firmware aplica con un reinicio — Posición, Rede, Bluetooth, Seguridade e a maioría das pantallas de módulos — e **Gardar** en todas as demais.

A mensaxe de estado gárdase co mesmo **Gardar**, pero nunca reinicia o nodo —
e, como o resto desta pantalla, pode editarse nun nodo remoto que administras. Para o
teu propio nodo hai un atallo mentres está conectado: mantén premido o teu nodo
na [lista de nodos](nodes.md) e escolle **Actualizar estado**. O firmware máis antigo e un nodo
desconectado non teñen atallo — o propio campo segue sendo a vía de acceso.

## Configuración do dispositivo

En **Axustes → Configuración do dispositivo → Dispositivo**. Estes axustes fixan a función do nodo na malla e o comportamento do seu hardware local.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| GPIO do botón / GPIO do zumbador | Avanzado: a que pines están conectados o botón de usuario e o zumbador PWM | 0 (predeterminado da placa) |
| Función do dispositivo | Comportamento do nodo: **Cliente**, **Cliente silenciado**, **Cliente oculto**, **Cliente base**, **Router**, **Router tardío**, **Rastrexador**, **Sensor**, **TAK**, **Rastrexador TAK** ou **Perdido e atopado**. A descrición da función escollida aparece debaixo do campo. Escoller **Router** ou **Router tardío** abre un diálogo no que confirmas que leches a guía sobre funcións de dispositivo antes de que se active **Aceptar** | Cliente |
| Desactivar o latido do LED | Controla o LED de estado que parpadea. Malia a etiqueta, o interruptor está activado cando o LED parpadea | Activado (o LED parpadea) |
| Dobre toque como botón | Trata un dobre toque nun acelerómetro compatible como unha pulsación do botón | Desactivado |
| Intervalo de emisión da información do nodo | Cada canto tempo o nodo se anuncia de novo. Unha lista desplegable de intervalos fixos: **Sen definir**, e despois de 3 a 72 horas | 3 horas |
| Modo de retransmisión | Que paquetes retransmite o nodo: **Todos**, **Todos sen descodificar**, **Só local**, **Só coñecidos**, **Ningún** ou **Só portnums principais**. A descrición do modo escollido aparece debaixo do campo. **Ningún** non está permitido coas funcións de Router | Todos |
| Zona horaria | Cadea de zona horaria POSIX para as datas na pantalla do nodo e no seu rexistro. **Usar a zona horaria deste dispositivo** énchea desde o teléfono ou o computador que executa a aplicación, e o **✕** a borra | Baleiro |
| Ping ad hoc con triple clic | Envía unha posición no canal principal cando se fai triple clic no botón de usuario | Activado |

## Configuración LoRa

En **Axustes → LoRa**. Estes axustes deciden onde e como emite o nodo. A rexión, o preset e os axustes manuais do módem están na tarxeta **Opcións**. O resto está en **Avanzado**.

> ⚠️ **Importante:** Funcionar sen a rexión correcta pode infrinxir a normativa local de radio. Para os detalles, consulta a [guía de configuración da rexión](https://meshtastic.org/docs/getting-started/initial-config) en meshtastic.org.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Ancho de banda (kHz) | Só modo manual: o ancho de banda do canal en kHz, escrito directamente. Na rexión de 2,4 GHz a aplicación ofrece unha lista dos anchos de banda que admite o teu nodo, encabezada por **Predeterminado (812,5 kHz)**. Un valor gardado que non está nesa lista aparece como *Non admitido* e bloquea o gardado ata que escolles un admitido | Segundo o preset |
| Taxa de codificación | Só modo manual: de 5 a 8, o denominador de 4/n. Máis redundancia custa tempo en antena | Segundo o preset |
| Anulación da taxa de codificación | Só modo preset, firmware 2.7.18 ou posterior: sube a taxa de codificación do preset para máis corrección de erros, mantendo o seu ancho de banda e o seu factor de dispersión. Ofrécense só as taxas por riba das do propio preset, e un preset xa en 4/8 non ten ningunha. Os nodos do mesmo preset seguen escoitándose, pero cada paquete tarda máis en antena e usa máis do ciclo de traballo. Cambiar a un preset que xa cumpre a anulación restablece a anulación ao predeterminado do preset | Predeterminado do preset |
| Anulación da frecuencia | Substitúe por completo a frecuencia de operación calculada, en MHz. Non compensa o valor calculado. Mentres está en 0, o campo mostra a frecuencia calculada con **Auto** ao lado | 0 (usar a calculada) |
| Slot de frecuencia | Que slot dentro da banda da rexión usar. En 0 a rexión escolle o slot, normalmente polo nome do canal principal, e o campo mostra ese slot con **Auto** ao lado | 0 (automático) |
| Límite de saltos | Cantas veces pode repetirse unha mensaxe antes de deixar de reenviarse, de 0 a 7 | 3 |
| Ignorar MQTT | Descarta os paquetes que chegaron por MQTT en vez de polo aire. O firmware activao por ti sempre que fixas unha rexión con límite de ciclo de traballo — as bandas da UE, Tailandia e Ucraína 433 | Desactivado, ata que fixes unha rexión con límite de ciclo de traballo |
| Permitir MQTT | Permite que os teus paquetes sexan reenviados a MQTT polas pasarelas | Desactivado |
| Anular o ciclo de traballo | Ignora o límite de ciclo de traballo da rexión. Ilegal na maioría das rexións; actívao só onde a túa licenza o permita | Desactivado |
| Ventilador do amplificador desactivado | Apaga o ventilador do amplificador de potencia. Móstrase só no hardware que o ten | Desactivado |
| Presets | Compromiso entre velocidade e alcance, listados co nome completo, por exemplo **Long Range - Fast**. Ver [Presets do módem](#presets-do-módem) | Long Fast. Cando un nodo con firmware 2.8 ou posterior se fixa por primeira vez na rexión Estados Unidos, a aplicación escolle Long Turbo |
| Rexión | Rexión regulatoria para as bandas de frecuencia. Debes definila antes de emitir. No firmware 2.8 ou posterior, a primeira rexión definida tamén crea a clave de identidade do nodo e lle dá un novo número de nodo | Sen definir (hai que configurala) |
| Ganancia de recepción reforzada | Ganancia extra de recepción nos radios SX126x; consume un pouco de corrente | Activado |
| Factor de dispersión | Só modo manual: de 5 a 12. Máis alto dispersa máis lonxe pero máis lento. Nos radios SX127x (RF95) o firmware non acepta 5 nin 6 e usa 11 no seu lugar | Segundo o preset |
| Emisión activada | Desactivalo fai que o nodo só reciba | Activado |
| Potencia de emisión | En dBm. 0 usa a potencia máis alta legal para a rexión, que convén á maioría dos nodos | 0 (máximo da rexión) |
| Modo transparente | Converte o nodo nun módem LoRa en bruto para outro programa, como meshtasticd. A aplicación pídeche confirmación antes de activalo, porque a mensaxería, as posicións, as actualizacións de nodos e a administración remota deixan de funcionar desde a aplicación mentres está activo. Só o podes cambiar no nodo ao que estás conectado; un nodo remoto que o ten activado móstrao só de lectura, porque a administración remota non chega a un nodo en modo transparente. O firmware que non o admite ignora o axuste, e o gardado indícao. Ver [Modo transparente](connections#modo-transparente) | Desactivado |
| Usar preset | Desactivalo para fixar o **Factor de dispersión**, a **Taxa de codificación** e o **Ancho de banda** a man, en vez de tomalos do preset do módem | Activado |

A lista de presets tamén se filtra segundo o que a túa rexión permite legalmente, así que un
preset permitido nunha rexión non aparece noutra. Cambiar a rexión pode deixar o teu preset actual ilegal —
a aplicación arránxao por ti, pasando ao predeterminado da propia rexión en vez de deixar un axuste inutilizable.
A propia lista de rexións tamén se filtra segundo o que admite o firmware, así que as rexións
engadidas na 2.8 aparecen só na 2.8 ou posterior, xunto coa rexión que o nodo xa teña definida.

Algunhas rexións son asignacións de radioafeccionado cuxos presets só poden usar operadores con licenza. No firmware 2.8 ou posterior, a aplicación sabe cales son esas rexións e deixa en gris toda a lista **Presets** ata que se active **Radioafeccionado con licenza (Ham)** para o nodo que configuras; o texto debaixo do campo di iso mentres está en gris.

### Presets do módem

Os presets Lite, Narrow, Medium Turbo e Tiny necesitan firmware 2.8 ou posterior — a aplicación ocúltaos nos nodos máis antigos.

Esta táboa usa os nomes curtos. A lista **Presets** deletrea cada un, como **Long Range - Fast**, **Short Range - Turbo** e **Lite - Slow**.

Os valores de **Límite de SNR** son negativos a propósito. LoRa pode descodificar sinais *por baixo* do chan de ruído, así que un límite máis negativo significa que o preset tolera un sinal máis débil e máis ruidoso (máis alcance). Para a explicación completa, ver [Como funciona o medidor de sinal](signal-meter).

| Preset | Alcance | Velocidade | Límite de SNR | Mellor para |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Urbano denso con visibilidade directa; aplicacións con moito tráfico de datos |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Barrios urbanos; edificios a poucas mazás |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Alcance curto en periferia; densidade de edificios moderada |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Zonas periféricas; densidade de edificios moderada |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Periferia/rural; alcance moderado con menos velocidade |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | Alcance parecido ao de Long Fast pero con ancho de banda de 500 kHz; maior rendemento |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Uso xeral (predeterminado)** — alcance e velocidade equilibrados |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Rural con algún relevo; uso ocasional |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | Banda SRD de 866 MHz da UE (ancho de banda de 125 kHz); comparable a Medium Fast |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | Banda SRD de 866 MHz da UE (ancho de banda de 125 kHz); comparable a Long Fast |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | Banda de 868 MHz da UE (ancho de banda de 62,5 kHz); evita interferencias con outros dispositivos |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | Banda de 868 MHz da UE (ancho de banda de 62,5 kHz); comparable a Long Fast |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Como Medium Fast pero con ancho de banda de 500 kHz; non é legal en todas as rexións. Necesita firmware 2.8 ou posterior |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | Bandas de radioafeccionado que limitan o ancho de banda ocupado; estes presets usan 15,6 kHz. Necesita firmware 2.8 ou posterior, un radio SX126x ou SX127x, e un TCXO de ±5 ppm ou mellor |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | As mesmas restricións de banda que Tiny Fast, con máis alcance. Os mesmos requisitos de firmware, nodo e TCXO |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Obsoleto. Aínda se pode seleccionar, pero pode eliminarse nunha versión futura do firmware |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Obsoleto. O firmware 2.6.5 e posteriores xa non o admiten |

#### Escoller un preset do módem

O preset do módem controla o compromiso fundamental entre **alcance** e **taxa de datos**:

- **Os presets máis lentos** usan máis dispersión, o que permite descodificar sinais en niveis de sinal máis débiles (límite de SNR máis baixo). Isto significa máis alcance pero menos bytes por segundo.
- **Os presets máis rápidos** meten máis datos en cada emisión, pero necesitan un sinal máis forte para descodificarse.

**Orientación práctica:**

- **Malla urbana (moitos nodos, distancias curtas):** usa **Long Fast** (predeterminado) ou **Short Fast**. Máis velocidade significa menos congestión de antena cando moitos nodos comparten o canal.
- **Malla rural ou dispersa (poucos nodos, distancias longas):** usa **Long Moderate**. O alcance importa máis que a velocidade cando os nodos están lonxe.
- **Cumprimento da normativa da UE para 866/868 MHz:** usa **Lite Fast**, **Lite Slow**, **Narrow Fast** ou **Narrow Slow** — están optimizados para as bandas SRD/868 MHz da UE, con anchos de banda máis estreitos.
- **Ligazóns de infraestrutura fixa:** usa **Short Turbo** ou **Long Turbo** para ligazóns punto a punto dedicadas, con boas antenas e visibilidade directa.
- **Contornos mixtos:** mantén **Long Fast** — é o predeterminado da comunidade e garante a compatibilidade cos demais da túa zona.

Todos os nodos do mesmo canal deben usar o mesmo preset do módem. Os nodos con presets distintos non se poden comunicar aínda que compartan a mesma frecuencia e a mesma clave de cifrado.

As estimacións de alcance da táboa de [Presets do módem](#presets-do-módem) supoñen terreo plano e antenas modestas. A vantaxe de altitude (outeiro, tellado) aumenta moito o alcance efectivo. Un Router ben colocado con Long Fast adoita superar a un nodo a nivel do chan con Long Slow.

## Configuración da pantalla

En **Axustes → Configuración do dispositivo → Pantalla**. Estes controlan a **pantalla do propio nodo**, non a da aplicación.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Reloxo de 12 horas | Mostra o reloxo do nodo en formato de 12 horas en vez de 24 | Desactivado |
| Apuntar sempre ao norte | Móstrase só nun nodo con firmware anterior ao 2.7.1, ou mentres o axuste segue activo. O firmware 2.7.1 e posteriores ignórao: o estilo da brúxula escóllese no nodo, no seu menú **Brúxula** | Desactivado |
| Cabeceira en negriña | Debuxa o texto da cabeceira da pantalla en negriña | Desactivado |
| Intervalo do carrusel | Cada canto tempo o nodo pasa á seguinte pantalla por si mesmo: **Sen definir** (nunca), ou de 15 segundos a 15 minutos | Sen definir |
| Orientación da brúxula | Desprazamento de rotación da rosa dos ventos: **0°**, **90°**, **180°** ou **270°**, cada un con unha variante **Invertida** | 0° |
| Modo de pantalla | Disposición da pantalla: **Disposición predeterminada de 128x64**, **Optimizada para pantallas de 2 cores**, **Barra superior invertida para pantallas de 2 cores** ou **Pantallas TFT a cor completa** | Predeterminada, ou en cor nos nodos cunha pantalla en cor |
| Unidades de pantalla | **Métrico** ou **Imperial** na pantalla do nodo | Métrico |
| Voltear pantalla | Volta a pantalla para unha montaxe invertida | Desactivado |
| Nomes longos dos nodos | Mostra os nomes completos dos nodos na pantalla do nodo en vez dos nomes curtos. Móstrase desde o firmware 2.7.13 | Desactivado |
| Burbullas de mensaxes | Debuxa as mensaxes na pantalla do nodo como burbullas. Móstrase desde o firmware 2.7.19 | Activado nunha pantalla en cor de 200 píxeles ou máis, se non, Desactivado |
| Tipo de OLED | Substitúe a detección automática do OLED: **Detectar automaticamente**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** ou **SH1107 xirada** | Detectar automaticamente |
| Pantalla activa durante | Canto tempo queda iluminada a pantalla despois dunha pulsación de botón ou dunha mensaxe recibida: de 15 segundos a 1 hora, ou **Sempre activa** | 10 minutos |
| Activar pantalla ao tocar ou mover | Ilumina a pantalla cando se toca ou se move o nodo. Necesita un acelerómetro | Desactivado |

## Configuración da posición

En **Axustes → Configuración do dispositivo → Posición**. Estes axustes deciden de onde sae a posición do nodo e con que frecuencia se comparte.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Intervalo de emisión | O maior tempo que o nodo pasa sen emitir a súa posición: **Sen definir**, ou de 1 minuto a 72 horas | 1 hora |
| Posición fixa | Emite unha **Latitude**, **Lonxitude** e **Altitude** introducidas a man en vez dunha fixación GPS en directo. **Definir desde a localización deste dispositivo** énchas desde o teléfono ou o navegador que executa a aplicación. En Android, cando a aplicación non ten acceso á localización precisa, primeiro pídeo e vostede escolle precisa ou aproximada. O botón para fixar a posición desde a súa localización funciona agora tamén no ordenador. | Desactivado |
| GPIO de activación do GPS / GPIO de recepción do GPS / GPIO de transmisión do GPS | Avanzado: os pines aos que está conectado un módulo GPS engadido. Ocúltanse nas placas cuxo fabricante conectou o GPS, salvo que un pin xa teña un valor | 0 |
| Modo GPS | **Activado**, **Desactivado** ou **Non presente**. Oculto mentres está activa a **Posición fixa** | Depende do hardware |
| Distancia mínima | En metros. Con **Posición intelixente** activa, canto hai que moverse antes de que se considere unha emisión | 100 m |
| Intervalo mínimo | Con **Posición intelixente** activa, o menor intervalo entre emisións unha vez cumprida a distancia | 5 minutos |
| Marcas de posición | Un grupo de casillas que escolle que campos viaxan coa posición, como a altitude, a súa referencia e precisión, os satélites visibles e a marca de tempo | **Altitude**, **Altitude sobre o nivel medio do mar**, **Velocidade do vehículo**, **Rumbo do vehículo**, **DOP**, **Número de satélites** |
| Posición intelixente | Emite segundo o movemento e non só segundo o reloxo | Activado |
| Intervalo de actualización | Con que frecuencia o nodo pide ao seu GPS unha fixación. Oculto mentres está activa a **Posición fixa** | 2 minutos |

## Configuración da enerxía

En **Axustes → Configuración do dispositivo → Enerxía**. Estes axustes equilibran a duración da batería coa dispoñibilidade.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Anulación do multiplicador ADC | Activa unha corrección manual para as lecturas da tensión da batería | Desactivado |
| Anulación ADC | O propio factor de corrección, mostrado só mentres está activa a anulación | — |
| Enderezo I2C INA_2XX da batería | Enderezo dun sensor de enerxía externo da serie INA, se o hai | 0 |
| Tempo mínimo de espertar | O menor tempo que o nodo permanece espertó unha vez espertado | 10 segundos |
| Aforro de enerxía | Durmir o máis posible. Nas funcións Rastrexador e Sensor isto inclúe o radio LoRa. Non é para un nodo que uses coa aplicación, nin para un sen botón de usuario | Desactivado |
| Apagado ao perder a alimentación | Canto tempo despois de quitar a alimentación externa se apaga o nodo. **Sen definir** desactívao, e os valores por debaixo de 30 segundos súbense a 30 | Sen definir |
| Duración do sono profundo | Canto dura o estado de sono máis profundo | — |
| Tempo de espera do Bluetooth | Canto tempo agarda a conexión dun teléfono antes de durmir | 1 minuto |

## Configuración da rede

En **Axustes → Configuración do dispositivo → Rede**, nos nodos con Wi-Fi ou Ethernet. Cando o nodo está
nunha rede, unha tarxeta **Conexións actuais:** na parte superior mostra o seu **IP Wi-Fi:** ou **IP Ethernet:**.

> ⚠️ **Aviso:** Activar **WiFi activado** ou **Ethernet activado** pecha a conexión Bluetooth entre o teléfono e o nodo. Despois, reconéctate pola rede desde a pantalla [Conexións](connections), ou apaga de novo o Wi-Fi desde a propia pantalla do nodo ou por USB. Gardar esta pantalla tamén reinicia sempre o nodo.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Modo de enderezo | **DHCP**, ou **Estático** cos catro campos de enderezo que seguen | DHCP |
| Ethernet activado | Usa unha conexión por cable. Móstrase só no hardware que ten Ethernet | Desactivado |
| IP / Porta de enlace / Máscara de subrede / DNS | O enderezo estático, mostrado só cando o **Modo de enderezo** é **Estático** | — |
| Servidor NTP | Servidor de sincronización da hora | `meshtastic.pool.ntp.org` |
| Contrasinal | Contrasinal da rede. Aparece só cando o **WiFi activado** está activo | — |
| Servidor Rsyslog | Servidor de rexistro remoto | — |
| SSID | Nome da rede á que conectar. Aparece só cando o **WiFi activado** está activo. **Escoller unha rede Wi-Fi da lista** mostra as redes de 2,4 GHz ao redor do teléfono ou do computador (a rede actual vai arriba, e un cadeado marca as redes con contrasinal). Despois de escoller unha rede con contrasinal, unha xanela aparte pídeo, e despois de **Conectar** o dispositivo recibe a rede e o contrasinal de inmediato e únese (como **Enviar**); unha rede sen contrasinal conéctase de inmediato. A aplicación nunca le os contrasinais gardados do teléfono. **Escanear código QR de Wi-Fi** énchelo e énche o **Contrasinal** a partir dun código QR de Wi-Fi estándar; en Android, achegar o teléfono a unha etiqueta NFC de Wi-Fi mentres esta pantalla está aberta énchea do mesmo xeito, e a aplicación ofrece abrir os axustes do sistema se o NFC está apagado | — |
| Difusión UDP | Comparte o tráfico da malla con outros nodos pola rede local | Desactivado |
| WiFi activado | Conecta o nodo ao Wi-Fi | Desactivado |

![Configuración de rede con un enderezo IPv4 estático introducido](../../assets/screenshots/settings_ipv4_field.png)

## Configuración do Bluetooth

En **Axustes → Configuración do dispositivo → Bluetooth**, nos nodos con Bluetooth.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Bluetooth activado | Activa ou desactiva o Bluetooth do nodo | Activado, salvo nalgúns nodos cunha pantalla en cor |
| PIN fixo | Código PIN para emparellar, usado con **PIN fixo**. Ten que ter seis cifras de 100000 a 999999, así que non se admite un cero á esquerda. O campo pon en vermello e **Gardar** queda desactivado cando editaches o PIN para un non válido, ou cando o **Modo de emparellamento** é **PIN fixo** e o PIN non é válido | 123456 |
| Modo de emparellamento | **PIN aleatorio**, **PIN fixo** ou **Sen PIN (Just Works)** | **PIN aleatorio** nos nodos con pantalla, **PIN fixo** nos que non a teñen |

## Configuración de seguridade

En **Axustes → Seguridade**. A pantalla está agrupada en tarxetas: **Autenticidade dos paquetes**, **Clave de mensaxe directa** (o par de claves do teu nodo), **Claves de administrador**, **Rexistros** e **Administración**.

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| Clave de administrador | Claves públicas autorizadas a administrar este nodo de forma remota, ata tres | Ningunha |
| Claves de copia de seguridade | Garda unha copia cifrada das claves do nodo neste teléfono. Só para o teu propio nodo, e non na aplicación de escritorio | — |
| Rexistros de depuración | Emite o rexistro de depuración en directo pola serie, e ve e exporta por Bluetooth os rexistros do nodo con posicións ocultas | Desactivado |
| Borrar a copia de seguridade das claves | Quita a copia de seguridade gardada das claves deste teléfono | — |
| Dispositivo xestionado | Bloquea toda a lista de Configuración, non só as canles: cada axuste do nodo pasa a ser de só lectura e só un administrador pode cambiar algo. Só se pode escoller cando unha **Clave de administrador** contén unha clave de 32 bytes, e gardar sen ningunha clave de administrador de 32 bytes desactívao. A aplicación comproba só a lonxitude, así que confirma que un dispositivo administrador ten a clave privada correspondente antes de activar isto. Se se perden todas as claves de administrador, a única recuperación é borrar o nodo co [Flasher web](https://flasher.meshtastic.org) | Desactivado |
| Clave privada | A clave privada do teu nodo (manexar con coidado). Móstrase oculta cando miras outro nodo pola administración remota — o firmware non a envía | Xerada polo nodo |
| Nivel de protección | Como se tratan os paquetes sen asinar: **Estrito — Requirir autenticación**, **Equilibrado — Preferir autenticados** ou **Compatible — Aceptar sen asinar**. Necesita firmware que admita a asinatura de paquetes; o **Estrito** pide confirmación | Compatible |
| Clave pública | A clave pública do teu nodo (só de lectura) | Derivada da clave privada |
| Regenerar a clave privada | Emite un novo par de claves para este nodo, tras unha confirmación. Cada par que coñecía a túa clave antiga ten que aprender a nova | — |
| Restaurar as claves | Escribe no nodo as claves copiadas (dispoñible cando xa hai unha copia de seguridade) | — |
| Consola serie | Consola serie pola API de fluxo | Activado |

### Modo de bloqueo

O bloqueo cifra o almacenamento do dispositivo e pide un contrasinal en
cada conexión. Necesita un firmware compatible; sen el, a fila non aparece.

> ⚠️ **Aviso:** Non hai recuperación do contrasinal. Perdelo significa borrar o dispositivo
> para recuperalo, o que destrúe as súas claves, canles e axustes.

Ao activalo pídeche que definas e confirmes un contrasinal, e que recoñezas que **bloquea o porto de depuración (SWD)
no hardware onde o bloqueo fai efecto**. Esa parte non se pode revertir desde a aplicación. Desactivar o bloqueo
despois descifra o almacenamento e reinicia o dispositivo, pero o porto segue bloqueado. Para volver a abrilo fai
falta un borrado completo do chip cun sonda de depuración, o que destrúe todo o que hai no dispositivo.

Xunto ao contrasinal defines os límites que terminan unha sesión automaticamente:

| Campo | Que fai |
|---|---|
| Arranques restantes | Cantos arranques do dispositivo sobrevive o estado desbloqueado. Empeza en 50 |
| Horas ata caducar | Vida do estado desbloqueado segundo o reloxo |
| Límite de sesión (minutos) | Un límite de tempo de funcionamento por arranque para o estado desbloqueado. 0, o predeterminado, significa sen límite |

Cando está activo, a fila di *Activo — almacenamento cifrado, esta conexión autenticada*
se está desbloqueado, ou *Activo — introduce o teu contrasinal para desbloquear esta
conexión* se non. **Bloquear agora** termina a sesión actual de inmediato. Os contrasinais erróneos
repetidos téñense limitados cun tempo de espera antes de poder probar de novo.

## Temas relacionados

- [Axustes — Módulos e administración](settings-module-admin) — módulos de funcións opcionais e administración do dispositivo
- [Medidor de sinal](signal-meter) — como os presets do módem afectan aos limiares de calidade do sinal
- [Configuración LoRa](https://meshtastic.org/docs/configuration/radio/lora) — referencia detallada dos axustes LoRa en meshtastic.org
- [Configuración inicial](https://meshtastic.org/docs/getting-started/initial-config) — guía de configuración da rexión en meshtastic.org
