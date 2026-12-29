---
title: Nodos
parent: Guía de usuario
nav_order: 4
last_updated: 2026-12-22
description: Browse, filter, and sort mesh nodes — view details, signal quality, roles, and quick actions.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Nodos

A pantalla Nodos enumera todos os nodos visibles na túa malla.

## Lista de nodos

A lista de nodos mostra todos os nodos que o teu nodo escoitou, incluíndo:
- **Nome do nodo** — o nome longo do nodo, ou o nome visible que lle deches (ver [Nomes visibles](#nomes-visibles))
- **Nome curto** — identificador de 4 caracteres
- **Calidade do sinal** — SNR, RSSI e unha palabra de calidade, mostrados só para os nodos que o teu nodo escoitou directamente. Na disposición Completa, un nodo alcanzado a través dun repetidor mostra aquí o seu número de saltos; un nodo escoitado só por MQTT non mostra ningún dos dous
- **Último escoitado** — tempo desde a última comunicación
- **Distancia** — distancia estimada (se se comparten posicións)
- **Elevación** — altitude da última posición do nodo, mostrada só cando esa posición a inclúe
- **Batería** — nivel de batería do nodo remoto (se a telemetría está activada)

### Escoller o que mostra a lista

A lista ten dúas densidades, configuradas en **Axustes → Disposición de nodos**. **Completa** mostra todos os campos que o nodo informou e oculta os que non informou. **Compacta** cabe máis nodos na pantalla e permíteche escoller ti os campos — **Potencia**, **Hora do último escoitado**, **Hora relativa do último escoitado**, **Distancia e rumbo**, **Saltos de distancia**, **Sinal (só directo)**, **Canal** e **Dispositivo e función**. O interruptor **Métricas do ambiente** aplícase a ambas densidades. Unha vista previa por riba dos interruptores mostra o efecto antes de saíres da pantalla.

### Datos extra debaixo dun nodo

A liña extra de cada nodo ten tres partes, activadas en **Axustes → Disposición de nodos**:

- **Métricas do ambiente** — tensión e corrente do sensor (do paquete de telemetría do ambiente ou da enerxía; a tensión xunto á porcentaxe da batería non se repite) na parte superior, e debaixo todos os sensores meteorolóxicos (temperatura, humidade, presión, vento, chuvia, luz, UV e outros). Ocupa as liñas que faga falta.
- **Estatísticas extra → Éter** — con etiquetas curtas (sen elas cando está activo «Só iconas»). Un nodo con número de saltos mostra estes datos só como iconas, desde o lado dereito da liña «Saltos», sen liña extra: uso do canal e tempo de emisión (para nodos distintos do teu, porque o teu xa os mostra máis arriba) e o chan de ruído (con corrección LNA, se está configurada).
- **Estatísticas extra → Paquetes** — liña separada no bordo dereito: TX, RX, B (malos), D (duplicados) e Ret. (retransmitidos).
- **Estatísticas extra → Hardware** — liña separada no bordo dereito: CPU, memoria usada (RAM), flash e PSRAM, e a intensidade do sinal Wi-Fi do nodo.

As tres opcións de estatísticas están activadas por defecto. Móstranse só os datos máis recentes dos paquetes do nodo, sen historial e sen medicións en directo; se o último paquete non tiña un valor, tómase dun anterior. Os campos que un nodo non envía ocúltanse.

Visualización: **Páxinas** (unha páxina de cada vez; as páxinas cambian soas, e deslizar a esquerda ou á dereita cámbiaas á man e pausa o cambio automático durante un momento) ou **Todo de golpe**. O interruptor **Só iconas (sen etiquetas)** funciona independentemente da disposición e tamén quita as etiquetas de saltos e canle da tarxeta do nodo (na disposición completa); o botón (i) ao lado explica as iconas. A vista previa dos axustes reflicte todos os interruptores ao mesmo tempo.

### Indicadores do estado do nodo

| Indicador | Significado |
|-------|---------|
| Hora do último escoitado en verde | Nodo escoitado nas últimas 2 horas |
| Hora do último escoitado normal | Nodo non escoitado desde hai máis de 2 horas |
| Hora do último escoitado en laranxa cunha icona de sinal tachada | Non escoitado desde que cambiaron os axustes LoRa do teu nodo, polo que non se pode chegar a el desde aquí |
| Nome tachado | Nodo que ignoraches |
| ⭐ Favorito | Nodo que marcaches como favorito. |

Non hai un nivel «ausente» aparte, pero o estado laranxa de non alcanzable ten prioridade sobre o verde:
un nodo pode estar en liña e seguir sendo inalcanzable cos teus axustes actuais. Os nodos coñecidos só
por MQTT nunca se mostran como non alcanzables. O estado laranxa necesita que o teu nodo teña
firmware 2.8.1 ou posterior, a primeira versión que informa de que nodos escoitou cos seus axustes LoRa actuais.

### Cores da batería na lista

O nivel de batería na lista de nodos ten cor, para que vexas de un vistazo a situación da enerxía. As cores son as mesmas que en todas partes da aplicación:

| Cor | Nivel de batería | Significado |
|-------|---------------|---------|
| Ouro | 50% ou máis (e alimentación externa) | Bo |
| Vermello | 20% a 49% | Regular: é hora de pensar en cargala |
| Púrpura | menos do 20% | Baixo: o nodo pode desconectarse da rede en pouco tempo |

Un nodo con alimentación externa (adaptador, panel solar) aparece como totalmente cargado.

### Saúde da rede e cores

A pantalla **Saúde da rede** mostra como lle van todos os nodos á vez. Arriba hai un anel coa porcentaxe de nodos en bo estado, o número de nodos en cada estado e cantos están en liña. Cada lapela (Potencia, Sinal, Éter, Ambiente, Recursos, Tráfico, Veciños) ten unha icona na cor do peor nodo desa lapela.

| Cor | Significado |
|-------|---------|
| Ouro | Bo |
| Vermello | Regular |
| Púrpura | Malo |
| Branco (negro nun tema claro) | Moi malo |
| Gris | Sen datos para valorar |

Límites de cada lapela:

- **Potencia**: bo: 50% ou máis, ou alimentación externa; regular: 20-49%; malo: 5-19%; moi malo: menos do 5%.
- **Sinal**: a cor dun nodo segue o seu nivel de ruído (noise floor), despois da corrección LNA se está definida: bo por baixo de -100 dBm; regular de -100 a -90 dBm; malo de -90 a -80 dBm; moi malo de -80 dBm cara arriba. O número grande da lista é precisamente ese nivel de ruído. O SNR (nos gráficos, no resumo e no informe) avalíase como na lista de nodos, segundo o preset e os axustes da radio, ver [Como funciona o medidor de sinal de MT_SW](signal-meter).
- **Éter** (uso do canal): bo: por baixo do 15%; regular: 15-25%; malo: 25-40%; moi malo: 40% ou máis.
- **Veciños**: bo: 3 ou máis; regular: 2; malo: 1; moi malo: 0.
- **Ambiente, Recursos, Tráfico**: sen xuízo de cor; a tarxeta mostra cantos nodos informan de datos.

O botón **Só problemas** mantén só os nodos xulgados malos ou moi malos. O botón (i) na barra superior lémbrache destas cores e límites para a lapela seleccionada.

Tocar un nodo abre os seus detalles. Alí podes ver os mesmos datos de catro xeitos: **Liña** (con zonas coloreadas), **Indicador**, **Barras** e **Mapa de calor**, e para a batería, o SNR e o uso do canal tamén unha franxa de **Tempo en cada estado**. A icona **Resumo** na barra superior abre un resumo xeral da rede con gráficos; podes compartilo ou gardalo como PDF, páxina HTML, Markdown, texto ou CSV.

### Funcións dos nodos

Os nodos pódense configurar con funcións distintas que afectan ao seu comportamento na malla:

| Función | Descrición |
|------|-------------|
| Cliente | Nodo estándar de usuario final |
| Cliente base | Trata o tráfico dos nodos favoritos coa prioridade do Router tardío; o resto do tráfico como Cliente |
| Cliente silenciado | Recibe pero non retransmite |
| Cliente oculto | Como Cliente silenciado, e ademais se oculta da lista de nodos |
| Router | Dá prioridade ao reenvío de mensaxes; mantense activo para retransmitir |
| Router tardío | Nodo de infraestrutura que retransmite unha vez, pero só despois de todos os demais modos (dá cobertura complementaria) |
| ~~Cliente Router~~ | ⚠️ **Obsoleto** (eliminado no firmware 2.3.15) — xa non se pode seleccionar; usa Router ou Cliente |
| ~~Repetidor~~ | ⚠️ **Obsoleto** (eliminado no firmware 2.7.11) — xa non se pode seleccionar; usa Router |
| Rastrexador | Optimizado para informar da posición a intervalos regulares |
| Sensor | Optimizado para informar da telemetría |
| TAK | Funciona con sistemas TAK (envía e recibe CoT) |
| Rastrexador TAK | Só informa da posición para TAK |
| Perdido e atopado | Envía a súa posición ao canal predeterminado como mensaxe de texto a intervalos regulares, para axudar a recuperar un nodo perdido |

### Escoller unha función

A maioría dos usuarios debería manter a función predeterminada **Cliente**. Considera outra función cando:

- **Router** — tes un nodo nun lugar fixo e elevado con enerxía fiable (tellado, outeiro). Os Routers mantéñense activos de forma continua para retransmitir mensaxes doutros e son esenciais para ampliar a cobertura da malla. Non uses Router en nodos portátiles con batería.
- **Router tardío** — nodo de infraestrutura que sempre retransmite os paquetes unha vez, pero só despois de que todos os demais modos de encamiñamento tiveron a súa quenda. Dá cobertura complementaria a grupos locais sen competir cos routers principais.
- **Cliente base** — trata o tráfico de e cara aos teus nodos favoritos coa prioridade do Router tardío (para que esas mensaxes teñan cobertura de retransmisión extra) e o resto como un Cliente normal.
- **Cliente silenciado** — queres recibir tráfico da malla pero non contribuír a retransmitilo. Útil para nodos só de observación ou para reducir a congestión en zonas densas.
- **Rastrexador** — un nodo sen vixilancia cuxa única función é emitir a súa posición GPS (por exemplo, un vehículo, unha mascota ou un activo). Dorme entre emisións para aforrar batería.
- **Sensor** — un nodo sen vixilancia que informa da telemetría ambiental (temperatura, humidade, calidade do aire). Perfil de enerxía parecido ao do Rastrexador.
- **TAK / Rastrexador TAK** — só fai falta se se traballa con sistemas ATAK/WinTAK. Ver [Integración con TAK](tak) para os detalles.

> 💡 **Consello:** a malla funciona mellor cando a maioría dos nodos son **Cliente** ou **Router**. Demasiados nodos Cliente silenciados reducen a resistencia da malla; demasiados Routers nunha zona densa poden causar congestión. Unha regra práctica: un Router por cada 5–10 Clientes na túa zona.

### Indicadores de seguridade

Cada nodo leva unha icona de seguridade xunto ao seu nome na lista. Tócaa para ler o que significa, e escolle **Mostrar todos os significados** nese diálogo para ver a lenda completa. A pantalla de detalles mostra o mesmo estado con palabras, como unha fila **Seguridade** que abre o mesmo diálogo.

| Icona | Significado | Mostrada para |
|------|-----------|-----------|
| Persoa cun escudo con marca (verde) | **Contacto verificado** — verificaches a clave deste nodo en persoa intercambiando códigos QR de contacto, así que a súa identidade está confirmada. É a confianza máis forte que mostra a lista. O teu propio nodo conectado tamén a leva | Calquera versión de firmware |
| Icona de nodos con escudo con marca (verde) | **Nodo asinado** — este nodo asina as súas emisións coa súa clave de identidade, así que a súa identidade é coherente no tempo, pero non o verificaches en persoa. No firmware 2.8 a icona aparece só pola versión, antes de que se escoite ningunha emisión asinada | Firmware 2.8 ou posterior, e calquera nodo cuxa emisión asinada o teu nodo verificou |
| 🔒 Cadeado pechado (verde) | **Cifrado de clave pública**: hai unha clave pública gardada e coincide, polo que as mensaxes directas a este nodo van cifradas, salvo que o teu propio nodo teña licenza | Firmware anterior ao 2.8, ou sen versión informada |
| 🔓 Cadeado aberto (amarelo) | **Sen clave pública**: non se recibiu ningunha clave pública deste nodo, polo que non se lle pode enviar unha mensaxe directa salvo que o teu propio nodo teña licenza. Usa **Pedir información do usuario** na páxina de detalles do nodo para pedir unha | Firmware anterior ao 2.8, ou sen versión informada |
| Clave tachada (vermello) | **Clave pública non coincidente** — chegou unha clave distinta para este nodo despois de que se gardara unha. Investiga antes de confiar | Calquera versión de firmware |

Cada nodo con firmware 2.8 ou posterior asina as súas emisións, así que nese firmware o estado asinado é a base e os cadeados non se mostran.

As mensaxes directas usan cifrado de clave pública, así que o teu nodo necesita a clave pública do outro nodo antes de poder enviar unha. Rexeita o envío en vez de recorrer ao cifrado do canal. Un nodo con licenza (Radioafeccionado) non necesita clave: nunca cifra, así que as súas mensaxes directas saen sen cifrar, e só un nodo con licenza as acepta. As claves chegan dentro da información do nodo, por iso un cadeado aberto adoita desaparecer só cando se escoita ben a ese nodo.

Unha clave non coincidente nunca substitúe a clave que xa tes. A aplicación conserva a primeira clave que rexistrou e rexeita a nova, como fai o firmware, así que unha información de nodo errónea ou hostil non pode romper en silencio as mensaxes cifradas cun contacto. A páxina de detalles do nodo mostra as dúas claves, **Clave pública gardada** e **Nova clave pública**; mantén premida unha das dúas para copiala.

No firmware 2.8 o número do nodo derívase da clave pública, pero xerar unha clave que produza un número escollido é doado, así que un número que coincida non proba nada. Cando as dúas claves producen o mesmo número do nodo, o aviso así o indica.

Compara as dúas claves co propietario antes de confiar en calquera. Só cando o propietario confirme a nova clave, por exemplo despois de restablecer un nodo con firmware anterior ao 2.8, mantén premido o nodo estando conectado ao teu dispositivo, escolle **Eliminar** e deixa que os dous nodos intercambien claves de novo. Eliminalo antes significa que o teu nodo confía na clave que oe primeiro, que pode non ser a do propietario.

## Accións rápidas

Desde a lista de nodos, podes:
- **Tocar** un nodo para ver a súa páxina de detalles
- **Manter premido** para accións rápidas:
  - **Mensaxe**, para abrir unha mensaxe directa
  - **Definir nome visible**, para dar ao nodo un [nome local](#nomes-visibles)
  - **Engadir a favoritos** ou **Quitar de favoritos**
  - **Silenciar notificacións** ou **Reactivar**, mostrado só cando o teu propio nodo informou firmware 2.7.18 ou posterior
  - **Traza de ruta**, que di **Traza de ruta en** *N* **s** e queda desactivado durante 10 segundos despois de calquera petición de traza de ruta
  - **Abrir brúxula**, para un nodo con posición
  - **Abrir vista da malla**, para un nodo con posición nun teléfono que admite a [vista AR da malla](map-and-waypoints#vista-de-malla-ar)
  - **Ignorar** ou **Quitar de ignorados**
  - **Eliminar**

Mentres un nodo está ignorado, as accións de favorito, mensaxe, traza de ruta e eliminar quedan desactivadas.

Se mantés premido **o teu propio nodo**, obtés un menú propio, só con estas accións, cada unha mostrada só mentres o nodo está conectado:

- **Actualizar estado** abre a pantalla de axustes do usuario co cursor xa no campo Mensaxe de estado. Necesita firmware 2.7.20 ou posterior con incluído o módulo de Mensaxe de estado. Ver [Axustes — Dispositivo e usuario](settings-radio-user) para o propio campo.
- **Editar nome** abre [Axustes — Dispositivo e usuario](settings-radio-user), onde cambias o nome que o teu nodo emite a todos.
- **Compartir contacto** abre o [diálogo de contacto](#compartir-un-contacto), con firmware 2.6.8 ou posterior.

## Compartir un contacto

Na pantalla de detalles dun nodo, toca **Compartir contacto** para xerar unha ligazón e un código QR para ese nodo. Desde o mesmo diálogo, **Compartir ligazón** abre a folla de compartir de Android con o código QR adxunto como imaxe, para que a persoa á que lla envías o poida escanear desde outra pantalla (no computador, **Gardar código QR** garda o código como PNG), **Escribir na etiqueta NFC** grábao nunha etiqueta NFC escribible, e **Copiar** déixao no portapapeis. Mentres ese diálogo está aberto e diante de ti, o teléfono tamén ofrece a mesma ligazón a calquera lector NFC, así que alguén pode tomar o contacto achegando o seu teléfono ao teu, sen ningunha etiqueta.

Compartir así o teu propio contacto márcao como verificado en persoa, así que quen o importa ve a icona **Contacto verificado** en vez da de asinado. Ao reenviar o contacto doutra persoa, pásase só o que a túa aplicación xa tiña rexistrado sobre ela.

### Imprimir unha etiqueta de nome

Nun teléfono Android con Bluetooth, **Imprimir etiqueta** no mesmo diálogo imprime o contacto como etiqueta de nome nunha impresora de etiquetas Niimbot D110 cargada con etiquetas troqueladas de 12 mm, ou nunha Niimbot B1 cargada con etiquetas troqueladas de 50 mm de ancho. A etiqueta leva o código QR do contacto, o seu nome curto e longo, e o seu ID de nodo. Na D110, un nome curto que é un único emoji vai á dereita como un alfiler, e o nome longo convértese na liña grande.

A folla de impresión mostra a etiqueta tal como se imprimirá. Escolle **Lonxitude da etiqueta** para que coincida co rolo: 30 mm ou 40 mm na D110, onde unha etiqueta de 40 mm engade unha banda de cabeceira, e 30 mm, 50 mm redonda ou 80 mm na B1. A B1 imprime unha tarxeta cunha banda de cabeceira de lado a lado arriba, os nomes e o ID do nodo á esquerda e o código QR á dereita; a tarxeta de 80 mm é a mesma, máis grande. Unha etiqueta redonda ten a banda na parte superior, o nome curto sobre o código QR, e o nome longo e o ID do nodo debaixo. A folla distribúe a etiqueta para a D110 ata que se conecte unha B1, e desde entón para a impresora usada por última vez. Acende a impresora, pecha a aplicación Niimbot se está aberta, e toca a impresora cando aparezca en **Impresora**, despois toca **Imprimir**. A aplicación lembra a lonxitude e a impresora, e conéctase de novo a esa impresora a próxima vez que estea acesa e a folla estea aberta. A impresora ten a súa propia conexión Bluetooth, así que o teu nodo segue conectado.

Un nome longo que fai o código QR demasiado denso para escanearse acórtase só dentro do código, non na etiqueta. Un nome demasiado longo para caber na etiqueta córtase con puntos suspensivos (…). Cando a impresora se detén, a folla di o motivo, por exemplo unha tapa aberta ou falta de etiquetas.

Para engadir o contacto doutra persoa, usa o botón de importar na lista de nodos e escolle **Escanear código QR de contacto compartido**, **Escanear NFC de contacto compartido** ou **Introducir URL de contacto compartido**. A aplicación pídeche que confirmes con **Importar contacto compartido?**, e avisa cando o contacto é un que xa tes.

## Nomes visibles

Podes dar a calquera nodo un nome visible local que substitúe o seu nome longo na lista de nodos, nos detalles do nodo, nas mensaxes, nas notificacións, nos mapas e no widget do rastrexador de nodos. Defínese desde o menú de mantemento do nodo (**Definir nome visible**) ou desde a tarxeta **Nome visible** nos detalles do nodo. Gardar un nome baleiro borra o nome visible. Os nomes están limitados a 36 bytes de UTF-8, o mesmo límite que a aplicación de Apple.

O avatar mostra sempre o nome curto que emite o nodo. Mentres hai un nome visible definido, os detalles do nodo mostran o nome longo que emite o nodo nunha fila **Nome longo** debaixo do nome, para que o nome real siga sendo lexible.

Os nomes visibles gárdanse só neste dispositivo. Nunca se envían pola malla nin se entregan a outra aplicación, así que os códigos QR, o compartir de contactos, a apertura dunha posición nunha aplicación de mapas e as exportacións de mensaxes, base de datos de nodos e GPX usan todos o nome real do nodo. As copias de seguridade da aplicación sí inclúen os nomes visibles, igual que as notas. Eliminar un nodo tamén elimina o seu nome visible.

O teu propio nodo tamén pode ter un nome visible, desde a súa tarxeta **Nome visible**. O elemento **Editar nome** do menú de mantemento do teu propio nodo fai outra cousa: cambia o nome que o teu nodo emite a todos.

## Filtrar e ordenar

### Busca de texto

Escribe no campo **Filtro** para filtrar nodos por nome longo, nome curto, ID do nodo (en hexadecimal ou decimal) ou mensaxe de estado. A lista actualízase mentres escribes, e a liña sobre o campo conta os nodos en liña, mostrados e en total.

### Interruptores de filtro

O botón de ordenar ao final do campo de busca abre un menú con as opcións de ordenación en **Ordenar por** e estes interruptores en **Filtrar por**.

| Filtro | Descrición |
|--------|-------------|
| **Ocultar nodos fóra de liña** | Mostra só os nodos escoitados nas últimas 2 horas |
| **Mostrar só nodos directos** | Mostra só os nodos que o teu nodo escoitou directamente por LoRa, sen repetidor no medio. Os nodos escoitados por MQTT quedan fóra |
| **Incluír descoñecidos** | Mostra os nodos que aínda non enviaron información de usuario. **Activado por defecto**, así que un nodo escoitado antes de que chegue a súa información segue visible; estes levan un distintivo que indica que está incompleto, e non se lles pode enviar mensaxe directa ata que a súa información de usuario traia unha clave pública, salvo que o teu nodo teña licenza, e entón só un nodo con licenza acepta a mensaxe |
| **Excluír infraestrutura** | Oculta os nodos de función de infraestrutura (Router, Router tardío, Cliente base e os nodos Repetidor antigos) e calquera nodo ao que non se pode enviar mensaxe, sexa cal sexa a súa función |
| **Excluír MQTT** | Oculta os nodos escoitados só a través da ponte de internet MQTT |
| **Ocultar nodos non escoitados** | Oculta os nodos que o teu propio nodo non escoitou desde que cambiaron os seus axustes LoRa. Desactivado por defecto, e non fai nada salvo que o teu nodo teña firmware 2.8.1 ou posterior |
| **Só asinados** | Mostra só os nodos cuxas emisións asinadas o teu nodo escoitou e verificou de verdade. Máis estrito que a icona: un nodo 2.8 aparece como asinado pola súa versión de firmware antes de que chegue ningunha emisión asinada, e un contacto verificado en persoa en firmware anterior non está asinado de ningún xeito |
| **Só cifrados** | Mostra os nodos con clave pública coincidente gardada, a clave que necesita unha mensaxe directa cifrada. Exclúese un nodo con clave non coincidente |
| **Mostrar só nodos ignorados** | Substitúe a lista polos nodos que ignoraches. Todos os demais nodos ocúltanse mentres isto está activo, e aparece un aviso na parte superior da lista para volver |

### Nodos non escoitados cos teus axustes actuais

Cando cambian os axustes LoRa do teu nodo — un preset, rexión ou slot de frecuencia distinto —
os nodos escoitados cos axustes anteriores seguen na lista pero xa non se pode chegar a eles. Con firmware
2.8.1 ou posterior, a aplicación márcaos cunha hora do último escoitado en laranxa e unha icona de sinal
tachada, e mostra un aviso na parte superior da lista: **N nodos non escoitados cos teus axustes LoRa actuais**.
O conto deixa fóra os teus favoritos, o teu propio nodo e os nodos escoitados só por MQTT.

O aviso ofrece dúas accións:

- **Manter** descarta o aviso e deixa todos os nodos no seu sitio. A aplicación lembra a escolla para
  cada un deses nodos, así que o aviso só volve para os nodos que non mantiveches. Un nodo
  mantido que o teu nodo volve escoitar esquécese, e cóntase de novo despois dun cambio de axustes posterior.
- **Eliminar** pídeche confirmación e despois borra todos os nodos que contaba o aviso.

**Eliminar** é un borrado masivo e non hai desfacer, así que usa **Manter** se esperas
volver aos axustes anteriores. Os nodos eliminados reaparecen se o teu nodo os volve escoitar.

O filtro **Ocultar nodos non escoitados** fai a mesma ocultación sen borrar nada.

### Opcións de ordenación

| Ordenación | Descrición |
|------|-------------|
| **Último escoitado** | Primeiro os nodos escoitados máis recentemente |
| **A-Z** | Ordenados polo nome longo do nodo |
| **Distancia** | Primeiro os nodos máis próximos (require compartir posición) |
| **Saltos de distancia** | Primeiro os que teñen menos saltos de repetidor |
| **Canal** | Agrupados polo índice do canal |
| **vía MQTT** | Agrupados por MQTT fronte a escoitados polo nodo |
| **vía Favorito** (predeterminado) | Primeiro os favoritos, despois o resto |

## Nodos por salto

Toca a icona do histograma de saltos na barra da lista de nodos para abrir **Nodos por salto**, un gráfico de barras de cantos nodos hai a cada distancia en saltos (0 = directo, 1 = a un repetidor de distancia, e así sucesivamente). Filtra o gráfico por unha xanela de último escoitado — **Todos**, **1 hora**, **8 horas** ou **24 h** — para comparar a última hora cun período máis longo e calibrar a densidade e a dispersión da túa malla local.

## Detalles do nodo

Tocar un nodo abre a vista de detalles con información completa. Consulta [Métricas do nodo](node-metrics) para ver os detalles completos das métricas e da telemetría.

A calidade do sinal valórase segundo o teu preset do módem. O mesmo SNR pode ser bo nun preset de longo alcance e malo nun máis rápido. As cores do SNR da traza de ruta e da información de veciños usan tamén ese preset. O texto do RSSI ten as súas propias cores de intensidade; só afecta á valoración da calidade cando tamén hai unha lectura do chan de ruído.

A tarxeta Detalles inclúe o nome curto do nodo, a función, a mensaxe de estado, os IDs, a hora do último escoitado, os saltos de distancia, o tempo de actividade, o SNR e o RSSI, o transporte polo que se escoitou por última vez, o estado de **Seguridade** e a súa clave pública:

![Sección de detalles do nodo](../../assets/screenshots/nodes_detail_section.png)

Os indicadores de estado en liña mostran as métricas principais de un vistazo:

| Indicador | Captura |
|-----------|------------|
| Calidade do sinal | ![Sinal](../../assets/screenshots/nodes_signal_info.png) |
| Nivel de batería | ![Batería](../../assets/screenshots/nodes_battery_info.png) |
| Número de saltos | ![Saltos](../../assets/screenshots/nodes_hops_info.png) |
| Último escoitado | ![Último escoitado](../../assets/screenshots/nodes_last_heard.png) |
| Distancia | ![Distancia](../../assets/screenshots/nodes_distance_info.png) |

### Estado de compatibilidade do hardware

Cando se recoñece o hardware dun nodo, a vista de detalles indica o nome do dispositivo e marca o seu estado de compatibilidade, tomado do rexistro de dispositivos do proxecto orixinal e non da aplicación:

| Marca | Significado |
| --- | --- |
| Roseta (verde) | **Compatible** — hardware que o proxecto orixinal admite activamente |
| Chave inglesa (azul celeste) | **Hardware de fabricante independente** — construído e probado por un fabricante independente, mostrado como un nivel propio se ou non o proxecto o promoveu xa |
| Sen verificar (vermello) | **Compatible pola comunidade** — hardware que o proxecto non admite activamente, incluídas as placas antigas |

A etiqueta acompaña sempre á marca, así que o estado nunca se transmite só pola cor.

### Modelo 3D do dispositivo

Cando o flasher web de MT_SW ten un modelo 3D do hardware do nodo, a imaxe do dispositivo na pantalla de detalles leva un distintivo 3D. Tócao para abrir o modelo a pantalla completa, onde arrastrar o fai xirar. Nas compilacións de Google Play, **Ver no teu espazo** coloca o modelo sobre unha superficie real e a tamaño real mediante ARCore, e en Android 10 e posteriores o botón do obturador garda a vista en Imaxes/MT_SW. As compilacións FOSS e de computador mostran o modelo sen a vista AR.

O modelo tamén se pode xirar no navegador e en iPhone e iPad, igualmente sen vista AR.

O botón do plátano (**Plátano para escala**) coloca un plátano a tamaño real xunto ao dispositivo, no visor do modelo e na vista AR. O plátano mide 185 mm (7,3 pulgadas) de alto, así que mostra o tamaño do dispositivo. Desactívase cada vez que abres o modelo.

### Ligazóns do dispositivo («Quéroo»)

Cando se recoñece o hardware dun nodo, a vista de detalles mostra unha sección **«Quéroo»** que se pode pregar, con ligazóns para comprar ou saber máis sobre ese dispositivo: a páxina do produto do fabricante, as variantes do produto e as fichas dos mercados rexionais (como AliExpress, Amazon e os comercios admitidos), filtradas polo teu país. Cada ligazón ábrese mediante o servizo de redirección `msh.to`. Os dispositivos sen ligazóns coincidentes non mostran a sección.

Tamén hai un directorio completo e navegable de todas as ligazóns en **Axustes → Ligazóns de dispositivos**. O elemento está oculto mentres tes abertos os axustes dun nodo remoto.

Algunhas destas son ligazóns de afiliado. Os dous lugares dío enriba das ligazóns: as ligazóns de produtos poden ser de afiliado, e as compras poden darlle a MT_SW unha comisión.

### Shell remoto

**Abrir terminal**, na tarxeta **Administración** do nodo, abre un shell nun nodo Linux que executa `meshtasticd` 2.8.2 ou posterior, transportado pola malla. O nodo acéptao só desde un nodo cuxa clave pública estea na súa lista **Seguridade → Clave de administrador**, a mesma lista que usa a administración remota. O shell está desactivado salvo que o operador do nodo o active, con `DMShell: true` en `Security` no seu `config.yaml`. A aplicación inicia antes esa sesión de administración se non existe unha, e o título da tarxeta mostra se está activa. A fila pode aparecer en calquera nodo `meshtasticd` antes de que a aplicación coñeza a súa versión de firmware; un nodo máis antigo rexeita o shell ao abrirse. O terminal ocupa toda a xanela. Se o nodo nunca responde, a pantalla di iso ao cabo dun minuto; un nodo con shell desactivado non responde nada.

A malla transporta algunhas centenas de bytes por segundo, e o terminal está deseñado para iso:

- Cando o nodo fai eco do primeiro carácter dunha liña, o que escribes aparece **subliñado** no cursor ata que o nodo o devolve. Nun aviso que non fai eco, como un contrasinal, non se mostra nada do que escribes; no modo de liña, a caixa de comandos oculta o seu texto e non o garda no historial.
- O subtítulo mostra o tempo de ida e volta medido. Cando o nodo deixa de responder, unha liña na parte superior do terminal indica canto tempo pasou desde que se escoitou por última vez.
- As dúas filas de teclas extra dan **ESC**, **TAB**, frechas, **HOME**, **END**, **PGUP** e **PGDN**. **CTRL** e **ALT** son persistentes: toca unha vez para aplicalos á seguinte tecla, dúas para bloquear, unha terceira para soltar. **CTRL** e despois **c** interrompe un comando en execución. Os Ctrl e Alt dun teclado físico funcionan como sempre.
- **Modo de liña**, no menú **⋮**, ofréceche unha caixa de comandos: cada comando sae nunha soa transmisión, **↑** e **↓** recuperan comandos anteriores sen preguntarlle ao nodo, e as fichas ofrecen comandos habituais para un servidor `meshtasticd`. É a forma máis barata de usar o shell nunha malla ocupada.
- O menú **⋮** tamén pega desde o portapapeis e cambia o tamaño do texto.

A cor, as liñas de progreso e `clear` móstranse como se mostrarían nun terminal de escritorio. Os programas a pantalla completa, como `vi` ou `top`, redeseñan toda a pantalla por cada tecla, o que a malla non pode transportar, así que o terminal mostra un aviso no seu lugar.

## Cando non aparecen nodos

A lista queda baleira ata que o teu nodo escoite outro nodo.

- **Non hai ningún dispositivo conectado** — a aplicación non está conectada a un nodo. Ver [Conexións](connections).
- **Buscando nodos** — o nodo está conectado e escoitando, pero aínda non chegou nada. Comproba que a súa rexión e o preset do módem coinciden coa malla que tes ao redor, e deixa activado **Incluír descoñecidos** para que un nodo que aínda non enviou o seu nome siga aparecendo. Ver [Axustes — Dispositivo e usuario](settings-radio-user).
- Falta un nodo que esperas — revisa os interruptores de filtro. **Mostrar só nodos directos**, **Excluír MQTT** e **Excluír infraestrutura** ocultan cada un unha categoría completa de nodos.

## Temas relacionados

- [Métricas do nodo](node-metrics) — paneis de telemetría detallados para cada nodo
- [Mensaxes e canais](messages-and-channels) — envía unha mensaxe directa a un nodo
- [Mapa e puntos de referencia](map-and-waypoints) — ver as posicións dos nodos no mapa
- [Descubrimento da malla local](discovery) — traza de ruta e información de veciños para explorar a topoloxía
- [Medidor de sinal](signal-meter) — entender o que significan as barras de sinal
