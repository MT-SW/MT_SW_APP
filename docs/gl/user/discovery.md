---
title: Descubrimento da malla local
parent: Guía de usuario
nav_order: 12
last_updated: 2026-11-20
description: Explore your mesh network — the Local Mesh Discovery scanner, traceroute paths, neighbor maps, and node discovery tools.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Descubrimento da malla local

As ferramentas de descubrimento axudan a entender **como** está conectada a túa malla — que nodos se escoitan entre si, por que camiños van as mensaxes, e onde hai atascos ou ligazóns débiles.

A aplicación ofrece dous enfoques complementarios:

- **Descubrimento da malla local (Escáner)** — un modo automático que fai pasar o nodo conectado por distintos presets LoRa, escoita en cada un e ordena cal funciona mellor no teu lugar.
- **Exploración manual** — traza de ruta, Información de veciños e a lista de nodos, que podes usar en calquera momento para investigar camiños e topoloxía concretos.

## Descubrimento da malla local (Escáner)

O descubrimento da malla local é un modo de escaneo dedicado que axúdache a atopar o mellor preset do módem LoRa para o teu lugar e a ver que nodos están activos en cada preset. Fai pasar o nodo conectado por un ou máis presets que escollas, permanece en cada un — escoita durante un tempo fixado — para reunir paquetes, e despois analiza e ordena os resultados.

Conecta o teu nodo e abre **Axustes → Avanzado → Descubrimento da malla local**. En Android a sección **Avanzado** aparece só para un nodo conectado localmente, nunca pola administración remota, e queda en gris ata que a aplicación termina de ler a configuración do nodo. Nun dispositivo xestionado as súas entradas están desactivadas, salvo o **Panel de depuración**, que le os rexistros locais da aplicación e segue dispoñible. No escritorio, o descubrimento da malla local ten entrada propia na pantalla Axustes, sen ese control.

O descubrimento cambia os axustes LoRa do teu nodo mentres escanea, e despois restaura a túa configuración orixinal cando termina.

Cada preset escanéase na malla pública: o slot de frecuencia predeterminado para ese preset, descodificado co canal público predeterminado. Se o teu nodo usa un slot de frecuencia propio, o escaneo usa o slot predeterminado e devolve o teu slot ao terminar. Se o teu canal principal ten un nome ou unha clave propios, o escaneo cambia ao canal público predeterminado antes do primeiro cambio de preset e restaura o teu canal cando remata o escaneo, sexa que se complete, que ti o pares ou que falle. Os cambios de canal non reinician o nodo, así que isto ocorre de inmediato ao comezo e ao final do escaneo.

### Preparar un escaneo

Antes de comezar, configura estes controis:

| Control | Descrición |
|---------|-------------|
| **Presets LoRa** | Escolle un ou máis presets para escanear. O descubrimento permanece en cada preset escollido por quenda. |
| **Tempo de escoita** | Tempo de escoita en cada preset. Escolle entre 1, 5, 15, 30, 45, 60, 90, 120 ou 180 minutos. Os tempos máis longos reúnen máis paquetes e dan unha imaxe máis clara, pero tardan máis. |
| **Manter a pantalla activa** | Mantén a pantalla acesa durante o escaneo. O propio escaneo mantén un bloqueo de CPU durante toda a execución e publica unha notificación **Escaneando presets LoRa…**, así que segue reunindo datos coa pantalla apagada ou a aplicación en segundo plano. |

O botón **Iniciar escaneo** queda desactivado — co motivo explicado — até que o escaneo poida executarse. Motivos habituais de que estea desactivado:

- O nodo **non está conectado**.
- **Non se seleccionou ningún preset** para escanear.
- O preset escollido usa **2,4 GHz**, que o teu hardware non admite.

### Progreso en directo

Mentres se executa un escaneo, o descubrimento mostra a súa etapa actual:

| Etapa | Que está pasando |
|-------|------------------|
| **Preparando o escaneo** | Gardando a túa configuración LoRa actual e o canal principal, e preparándose para escanear. |
| **Cambiando a \<preset\>** | Cambiando o nodo ao seguinte preset a probar. |
| **Reconectando en \<preset\>** | Restablecendo a conexión despois do cambio de preset. |
| **Escoitando en \<preset\>** | Escoitando no preset actual para reunir paquetes, cunha conta atrás até o seguinte paso. |
| **Analizando os resultados** | Procesando os paquetes reunidos e ordenando os presets. |
| **Restaurando o preset de orixe** | Devolvendo a túa configuración LoRa orixinal. |
| **Cancelando o escaneo** | Tocaches **Parar escaneo**; gárdanse os resultados parciais antes de restaurar o preset orixinal. |
| **Escaneo fallido: \<motivo\>** | O escaneo non puido continuar — máis a miúdo porque o nodo non volveu nun minuto despois dun cambio de preset. Os resultados reunidos ata entón gárdanse, e o preset orixinal restáurase automaticamente. |

![Conta atrás de escoita que mostra o tempo que queda no preset actual](../../assets/screenshots/discovery_dwell_progress.png)

Se un escaneo se interrompe — a aplicación se pecha, ou o nodo se vai — a aplicación restaura o teu preset e canal principal orixinais a próxima vez que se reconecte a ese nodo, e avísache de que o fixo. Reconecta o mesmo nodo para que iso ocorra; ata que o fagas, o nodo queda no preset e canal en que o deixou o escaneo.

### Ler os resultados

Cando o escaneo se completa, o descubrimento presenta unha tarxeta de resultado por preset para cada preset probado, máis un resumo xeral.

![Tarxeta de resultado por preset, con clasificación e métricas reunidas](../../assets/screenshots/discovery_preset_result.png)

As métricas inclúen:

| Métrica | Que che indica |
|--------|-------------------|
| Saúde RF | Calidade xeral do ambiente de radio nese preset. |
| Uso do canal | Canto de ocupadas estiveron as ondas durante a escoita. |
| Tempo de emisión | Tempo de transmisión observado. |
| Nodos directos fronte a retransmitidos | Cantos nodos da malla se escoitaron directamente fronte aos que chegaron por un repetidor. |
| Paquetes malos / duplicados | Recontos de paquetes corrompidos e repetidos, que indican congestión ou interferencia. |

Funcións adicionais dispoñibles desde os resultados:

- **Historial de escaneos** — sesións gardadas ás que podes volver; ver ou borrar escaneos anteriores.
- **Mapa do descubrimento** — un mapa dos nodos atopados durante o escaneo.
- **Exportar informe** — exporta un informe en PDF en Android, ou en texto nas demais plataformas.

Nas versións de **Google Play**, o descubrimento pode xerar un resumo de IA no propio dispositivo (Gemini Nano) dos teus resultados. As versións FOSS usan sempre o resumo algorítmico, porque esa variante non inclúe a dependencia propietaria de ML Kit, así que todas as versións dan unha interpretación lexible do escaneo.

## Baliza da malla

A Baliza da malla permite que os nodos inviten a outros a unirse á súa malla. Un nodo que emite baliza difunde de forma periódica un convite — anunciando opcionalmente un canal, unha rexión e un preset do módem — que os nodos próximos poden escoitar mesmo antes de compartir unha configuración.

Configúrala en **Axustes → Configuración do módulo → Baliza da malla**. A entrada aparece só nos nodos con firmware 2.8.0 ou posterior. Unha fila **Rexión** de só lectura na parte superior da pantalla mostra a rexión que anuncia a baliza: esa rexión, e o preset, son sempre os que usa o propio nodo, así que unha baliza non pode convidar a nadie a axustes que o teu nodo non está usando.

- **Escoitar balizas** — recibe os convites que difunden outros nodos.
- **Emitir unha baliza** — anuncia de forma periódica esta malla aos nodos próximos, cunha **Mensaxe** opcional de até 60 bytes, un **Intervalo de emisión** escollido entre intervalos fixos de 1 hora a 72 horas, e un **Canal ofrecido** escollido entre os propios canais do nodo. O canal ofrecido é obrigatorio, e por defecto é o teu canal principal. Na administración remota o selector ofrece só o canal principal.
- **Destinos da emisión** — onde emite realmente a baliza. A lista sempre ten polo menos unha fila: a primeira é a propia emisión da baliza, non unha extra. Cada fila escolle un **Canal** e un **Preset de emisión**. **Engadir destino** acrecenta unha fila, e **Quitar destino** elimina unha — quitar a última fila substitúea por unha nova predeterminada en vez de deixar a lista baleira.

Dúas condicións bloquean a configuración da baliza:

- **O nodo non ten rexión definida.** A pantalla non mostra máis que *Define a rexión do teu dispositivo antes de configurar unha baliza.* Define primeiro a rexión en **Axustes → LoRa**.
- **O nodo usa axustes LoRa propios.** Unha baliza anuncia un preset do módem para que outros se unan, así que un nodo con **Usar preset** desactivado non ten un preset estándar que ofrecer. Nese estado **Emitir unha baliza** pódese desactivar pero non activar, e os axustes de emisión son de só lectura. Escoitar balizas non se ve afectado.

Os convites recibidos aparecen como tarxetas **Convites da malla** na pantalla do Descubrimento. Cada tarxeta mostra a mensaxe do remitente, máis o canal ofrecido, a rexión, o preset e a calidade do sinal, con estas accións:

- **Unirse** — cambia ao canal e preset ofrecidos (reajusta o nodo e reinicia). Cando a oferta coincide co teu slot de frecuencia actual, a acción **Engadir canal** engádeo sen reinicio.
- **Descubrir** — sementa un escaneo do descubrimento co preset ofrecido para que poidas explorar esa malla antes de unirte (móstrase só cando a baliza ofrece un preset).
- **Descartar** — ignora o convite.

Os canais anunciados polas balizas aparecen tamén na configuración do escaneo como **Canais de balizas** — escolle un para incluílo como destino do escaneo.

Un convite a unha malla na que o teu nodo xa está suprímese: sen tarxeta, sen notificación e sen entrada en **Canais de balizas**. Un canal conta como un que xa tes só cando coinciden tanto o seu nome como a súa clave con un canal do teu nodo — o mesmo nome cunha clave distinta é outra malla, así que ese convite aínda chega a ti.

## Exploración manual

As seguintes ferramentas están dispoñibles en calquera momento desde a lista de nodos e as pantallas de detalles. Úsaas para investigar camiños concretos e construír unha imaxe da topoloxía, xunto cun escaneo completo ou en vez del.

### Traza de ruta

A traza de ruta revela o camiño exacto que segue unha mensaxe desde o teu nodo ata calquera outro nodo da malla, polo que é a primeira ferramenta á que hai que recorrer ao depurar problemas de conectividade.

#### Facer unha traza de ruta

1. Vai a **Nodos** e toca o nodo que queres trazar.
2. Na pantalla de detalles do nodo, atopa **Traza de ruta** na sección **Telemetría** e toca o seu botón de petición. Cando chega un resultado, un segundo botón na mesma fila abre o rexistro da traza de ruta, onde se listan todos os saltos coa súa calidade de sinal.

#### Ler os resultados

Un resultado de traza de ruta ten este aspecto:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Cada liña `⇊` entre dous nodos é un salto de repetidor, e o SNR desa liña é a calidade só dese segmento. A aplicación a colorea segundo o chan de desmodulación do preset en uso, non un número fixo: verde por riba do chan, amarelo a menos de 5,5 dB por debaixo, laranxa a menos de 7,5 dB e vermello máis aló. O chan é de −7,5 dB en Short Fast e mellora 2,5 dB por cada paso de factor de dispersión, así que é −17,5 dB en Long Fast — o mesmo SNR léese de xeito distinto en presets distintos. Ver [Medidor de sinal](signal-meter). Unha petición que tamén recibe resposta engade un segundo bloque debaixo de **Route traced back to us:**.

| Que buscar | Que significa |
|------------------|---------------|
| Todos os saltos mostran un SNR bo (verde) | Camiño san — as mensaxes fluén con fiabilidade |
| Un salto mostra un SNR malo (laranxa ou vermello) | Ligazón débil — este segmento de repetidor é fráxil |
| Moitos saltos (4 ou máis) | Camiño longo — considera recolocar un nodo para acurtalo |
| Camiño distinto ao repetir | A malla está adaptándose — hai varias rutas, sinal de redundancia |

Fai a traza de ruta varias veces durante uns minutos, esperando os 10 segundos de espera entre peticións. Se o camiño cambia, a túa malla ten rutas redundantes, sinal dunha rede ben conectada. Un repetidor que non se rexistrou a si mesmo na ruta aparece como **Salto descoñecido**.

#### Resolver problemas coa traza de ruta

- **Sen resposta** — a traza de ruta non recibiu nada. O nodo de destino pode estar fóra de liña, fóra de alcance ou nun canal distinto. Comproba que os dous nodos comparten polo menos un canal coa mesma clave de cifrado.
- **Límite de peticións** — o teu nodo rexeitou a petición porque envía unha traza de ruta cada 10 segundos. O anel do botón da traza conta atrás até que se permite a seguinte.
- **A traza de ruta caduca** — o camiño pode ser demasiado longo (supera o límite de saltos) ou un nodo repetidor está saturado. Proba a aumentar o límite de saltos en **Axustes → LoRa**.
- **Non se pode mostrar o mapa da traza de ruta porque o nodo de inicio ou de destino non ten información de posición** — o camiño trazouse, pero un dos extremos nunca compartiu unha posición.
- **Camiños asimétricos** — unha traza de ruta de A→B pode seguir un camiño distinto ao de B→A. É normal — a propagación de radio non sempre é simétrica.

### Información de veciños

O módulo de Información de veciños permite que cada nodo emita unha lista dos nodos que pode **escoitar directamente** (un só salto). Cando varios nodos comparten as súas listas de veciños, pódese compoñer un mapa da topoloxía de toda a malla.

#### Activar a Información de veciños

1. Vai a **Axustes → Configuración do módulo → Información de veciños**.
2. Activa o módulo.
3. Fixa o **Intervalo de actualización**. A aplicación acepta o que escribas; o firmware impón o seu propio mínimo e restablece un valor por debaixo del.
4. Activa **Emitir por LoRa**. Sen el, a túa lista de veciños vai só a MQTT e a esta aplicación, nunca polo aire.

Unha vez activado e emitindo por LoRa, o teu nodo emite de forma periódica a súa lista de veciños. Os outros nodos con Información de veciños activada fan o mesmo.

#### Ver os datos de veciños

- Abre a pantalla de detalles dun nodo e atopa **Información de veciños** na sección **Telemetría**. A fila aparece cando a aplicación recibiu a lista de veciños dese nodo, ou mentres o módulo de Información de veciños está activo no teu nodo conectado. O seu botón de petición pide ao nodo unha lista nova, e aparece só mentres o teu nodo conectado ten o módulo activo, porque o firmware descarta a información de veciños nun nodo que o ten desactivado. O seu botón de rexistro abre o [rexistro de Información de veciños](node-metrics#información-de-veciños) do nodo.
- Cada entrada de veciño mostra o nodo que se escoitou directamente e a súa calidade de sinal.
- Combina os datos de veciños de varios nodos para entender a topoloxía completa da malla.

> ℹ️ **Nota:** a Información de veciños aumenta o uso de tempo de antena, porque cada nodo activado emite de forma periódica a súa lista de veciños. O firmware non acepta un intervalo máis curto de 14400 segundos (4 horas) por esta razón; nas mallas concorridas, déixao no predeterminado de 21600 segundos ou aumenta aínda máis.

### A lista de nodos como ferramenta de descubrimento

O filtrado e a ordenación da lista de nodos fano unha ferramenta de descubrimento por dereito propio.

#### Atopar nodos novos

- Ordena por **Último escoitado** para ver arriba os nodos máis activos recentemente.
- Activa **Incluír descoñecidos** para ver os nodos que apareceron na malla pero aínda non enviaron información de usuario — adoitan ser nodos recén acendidos.

#### Avaliar a conectividade

- Ordena por **Saltos de distancia** para ver que nodos son accesibles directamente (0 saltos) fronte aos retransmitidos.
- Ordena por **Distancia** para atopar nodos próximos e comprobar que son accesibles.
- Usa **Excluír MQTT** para centrarte nos nodos accesibles por LoRa (non pola ponte de internet).

#### Auditoría da infraestrutura

- Desactiva **Excluír infraestrutura** para ver os nodos Router, Router tardío e Cliente base.
- Comproba a súa calidade de sinal e as horas do último escoitado para verificar que os nodos de infraestrutura están sans.

Ver [Nodos](nodes) para os detalles completos das opcións de filtrado e ordenación.

## Consellos para explorar a malla

- **Comeza pola traza de ruta** — dá información inmediata e útil sobre un camiño concreto.
- **Activa a Información de veciños nos nodos clave** — sobre todo nos routers, para construír unha imaxe da columna vertebral.
- **Mira o mapa** — as posicións dos nodos no [Mapa](map-and-waypoints) combinadas cos datos de sinal axúdanche a entender por que algunhas ligazóns son fortes e outras débiles.
- **Compara o sinal ao longo do tempo** — usa a guía do [Medidor de sinal](signal-meter) para interpretar correctamente os valores de SNR e RSSI.

## Temas relacionados

- [Nodos](nodes) — a lista de nodos que enchen estes escaneos
- [Mapa e puntos de referencia](map-and-waypoints) — ver os nodos atopados xeograficamente
- [Medidor de sinal](signal-meter) — interpretar o SNR e o RSSI que informa un escaneo
- [Axustes — Módulos e administración](settings-module-admin) — configurar os módulos de Baliza da malla e Información de veciños
- [Mensaxes e canais](messages-and-channels) — unirse a unha malla que atopaches e empezar a falar
