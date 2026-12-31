---
title: Mensaxes e canles
parent: Guía de usuario
nav_order: 3
last_updated: 2026-12-30
description: Send and receive messages, manage channels, configure encryption, search conversations, and use quick chat, reactions, and message actions.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Mensaxes e canles

MT_SW admite dous modos de comunicación: **difusións por canle** e **mensaxes directas**.

## Canles

Os canles son grupos de comunicación compartidos. Todos os nodos configurados coa mesma clave de canle poden ler e enviar mensaxes nese canle.

### Canle predeterminado

Cada nodo de malla trae un canle **LongFast** predeterminado. Está cifrado cunha clave predeterminada coñecida, así que calquera persoa co mesmo predefinido pode lelo.

### Seguridade do canle

Cada canle leva unha icona de cadeado que mostra o bo que é a súa protección. Toca a icona para ver a mesma explicación dentro da aplicación.

| Icona | Que significa |
|------|---------------|
| Cadeado pechado verde | O canle está cifrado de forma segura, cunha clave AES de 128 ou 256 bits. |
| Cadeado aberto amarelo | O canle non está cifrado de forma segura —non usa ningunha clave, ou usa unha clave coñecida dun byte— e non transporta localización precisa. |
| Cadeado aberto vermello | Sen cifrado seguro, e o canle transporta datos de localización precisa. |
| Cadeado aberto vermello con distintivo de aviso | Sen cifrado seguro, con datos de localización precisa, e subindo eses datos a internet por MQTT. |

Só o tamaño da clave non cambia a icona: unha clave de 128 bits e unha de 256 bits mostran ambas o cadeado verde.

> 🔒 **Seguridade:** Configura sempre unha PSK única para as comunicacións privadas. O canle predeterminado está aberto a propósito para que os usuarios novos poidan descubrir a malla, pero para calquera cousa sensible debes crear un canle cifrado aparte.

### Engadir un canle

1. Conéctate ao teu nodo. A fila **Canles** queda en gris ata que a aplicación teña conexión — consulta [Conexións](connections).
2. Vai a **Axustes** e, en **Configuración**, toca **Canles**.
3. Toca o botón **+** para engadir un canle. O editor ábrese sobre a entrada nova.
4. Fixa o nome do canle e a **PSK**, e escolle se o canle usa subida e baixada de MQTT. Ao dar nome a un canle novo xérase unha clave nova de 256 bits; a icona de actualizar xunto a **PSK** xera outra.
5. Toca **Gardar** para pechar o editor. O cambio segue só no teu teléfono.
6. Toca **Enviar** na parte inferior da lista de canles para escribir os cambios no nodo. **Cancelar**, ou saír da pantalla sen tocar **Enviar**, descarta os cambios.
7. Opcional: comparte os canles coas persoas que necesitan acceso — consulta [Compartir e importar canles](#compartir-e-importar-canles).

Tocar un canle existente abre o mesmo editor, onde podes cambiar o nome, a PSK, a subida e a baixada de MQTT, e a precisión da posición. Nun canle que non está cifrado de forma segura, **Localización precisa** está desactivada e o control deslizante de precisión se detén en 15 bits. Na versión 2.7.13 ou posterior do firmware, o editor ten tamén **Silenciar no dispositivo**, para o teu propio nodo e para a administración remota. Silencia os avisos de zumbador, LED e pantalla do canle no dispositivo, e as súas notificacións en todas as aplicacións conectadas a el, agás unha alerta crítica ou unha mensaxe que te mencione. Unha mensaxe cun carácter de campá segue activando os avisos de campá do dispositivo, se están activados. Na pestana **Mensaxes**, un canal así mostra a icona de silencio, e o seu diálogo **Silenciar notificacións** di que está silenciado no dispositivo. Un código de canle compartido nunca leva silencio, e unha importación conserva os silencios que a aplicación leu por última vez do teu nodo. Todas as edicións desta pantalla —engadir, editar, borrar ou arrastrar un canle a unha nova orde— agardan a **Enviar** do mesmo xeito.

### Compartir e importar canles

Na pantalla **Canles**, toca **Compartir canles** para mostrar un código QR e unha ligazón cos canles do teu nodo. En Android, ao compartir a ligazón, o código QR vai adxunto tamén como imaxe. En escritorio, **Gardar código QR** garda o código como PNG, igual que nun navegador que non pode compartir texto. Escolle o que fai o código no nodo da outra persoa antes de entregalo:

- **Substituír** sobrescribe todos os canles do seu nodo cos teus e aplica os teus axustes de LoRa.
- **Engadir** conserva os seus canles e axustes de LoRa e engade os teus.

Nun teléfono Android con Bluetooth, **Imprimir etiqueta** neste diálogo imprime o código como etiqueta de canle nunha impresora de etiquetas Niimbot D110 ou B1, do mesmo xeito que [un contacto se imprime como cartel co nome](nodes#imprimir-unha-etiqueta-de-nome). A etiqueta indica o primeiro canle, a súa rexión e o seu predefinido, e di se ao escanearla se engaden canles ou se os substitúe. Un conxunto de canles cuxo código QR sería demasiado denso para escanearse desde a etiqueta non se imprime; comparte menos canles para imprimir un.

Para incorporar os canles doutra persoa, usa o botón de importación nesa mesma pantalla: **Escanear código QR de canles compartidos**, **Escribir URL de canles compartidos** ou, nun teléfono con NFC, **Escanear canles compartidos por NFC**. O diálogo **Importar canles** lista os canles entrantes. Un código feito con **Substituír** ábrese con **Substituír** seleccionado, un código feito con **Engadir** ofrece só **Engadir**, e o control **Substituír** e **Engadir** só elixe o modo: non cambia nada no teu nodo ata que tocas **Substituír canles** ou **Engadir canles**. Un canle que reenvía mensaxes de ou a MQTT, ou que comparte a túa localización, di iso na súa fila.

- **Substituír** borra os canles do teu nodo, e despois lista cada axuste de LoRa que vai cambiar. Os cambios no envío e na recepción, como desactivar a transmisión, van primeiro, nun grupo propio.
- **Engadir** conserva os canles e axustes de LoRa do teu nodo, permíteche seleccionar os canles entrantes que queiras, e mostra cantas ranuras de canle están en uso. Se a selección non cabe, unha liña di cantos canles novos hai que desmarcar. Só cando o teu nodo está cheo podes desmarcar un canle que xa ten para facer sitio, e unha liña en vermello di entón cantos dos teus canles se eliminarán. Un canle entrante co mesmo nome que un dos teus pero con outra clave márcase na súa fila.

O título e os botóns **Cancelar** e de confirmación seguen visibles mentres a lista se desprazar. Se a importación falla, por exemplo porque o nodo se desconectou, unha mensaxe di iso cun botón **Reintentar**. Ata que a aplicación lea os canles do teu nodo, o diálogo di iso e ningún botón de confirmación se pode tocar.

Unha ligazón de canle compartida en MT_SW desde outra aplicación, por si soa, abre o mesmo diálogo **Importar canles**. Calquera outro texto compartido ábrese como unha mensaxe para enviar.

### Canles arquivados

Unha conversa pertence ao canle no que se mantivo, non á ranura que ese canle ocupaba. Cando un canle sae do teu nodo —escaneas outro código QR de canle, cambias a clave dun canle, ou cambias o predefinido do modem— a súa conversa **arquívase** en lugar de borrarse ou fusionarse con quen ocupe a ranura.

Unha conversa arquivada:

- queda na lista **Canles** co nome que tiña o canle, debaixo dos canles do teu nodo, marcada cunha icona de historial;
- conserva todo o seu historial de mensaxes, que se pode buscar como sempre;
- é só de lectura: non podes enviar, responder nin reaccionar, porque o canle xa non está no nodo para enviar por el, e non se ofrece como destino de compartir;
- volve automaticamente se engades de novo ese canle exacto, levando as súas mensaxes de volta á ranura activa.

Cambiar o predefinido do modem tamén arquiva o canle: o predefinido forma parte da identidade dun canle predeterminado, así que **LongFast** e **MediumFast** son canles distintos aínda que non cambien nin o nome nin a clave. Cambiar só a rexión non arquiva nada.

Para borrar definitivamente unha conversa arquivada, desprázaa cara á esquerda na lista de conversas, ou mantenla premida e bórrala desde a barra de accións.

## Mensaxes directas

As mensaxes directas (DM) van a un nodo concreto. Cando ambos nodos teñen as chaves públicas do outro, o teu nodo cifra a mensaxe coa chave pública do outro nodo, así que ninguén máis da malla pode lela —nin sequera os nodos que comparten o teu canle. Un nodo con licenza (radioaficionado) nunca cifra: as súas mensaxes directas saen sen cifrar, lexibles por calquera que estea ao alcance, e só un nodo con licenza as acepta.

Salvo que o teu nodo teña licenza, debe ter xa a chave pública do outro nodo antes de poder enviar unha DM. As chaves viaxan dentro da información do nodo, que os nodos difunden periodicamente, así que a chave adoita chegar soa cando xa soubeches algo dese nodo. Ata entón, un nodo que ten o seu propio par de chaves —o predeterminado— rexeita o envío en lugar de recorrer ao cifrado do canle, e a mensaxe mostra **Chave do destinatario non dispoñible**.

Unha conversa con chave pública leva unha icona de cifrado na súa barra superior. Un cadeado pechado verde significa que a mensaxe directa está protexida por cifrado de chave pública; unha chave riscada en vermello significa que a chave pública do nodo cambiou e xa non coincide coa que o teu nodo gardou. Toca a icona para ver os detalles. Esta icona describe o cifrado da conversa, así que mantén os cadeados en todas as versións do firmware en lugar de mostrar as insignias de asinado ou verificado da lista de nodos. Unha resposta que chega cifrada cunha clave de canle, en lugar de cifrado de chave pública, queda na mesma conversa e leva un cadeado aberto amarelo xunto aos seus detalles de sinal; calquera que teña esa clave de canle pode lela. Mantén premida a mensaxe para ver os detalles.

### Enviar unha mensaxe directa

1. Abre a pestana **Mensaxes** e selecciona unha conversa, ou mantén premido un nodo na lista de nodos e elixe **Mensaxe**.
2. Escribe a mensaxe e toca **Enviar**.

Cun teclado físico, Intro envía a mensaxe e Maiús+Intro comeza unha liña nova. A tecla Intro do teclado en pantalla comeza sempre unha liña nova.

### Xestionar a lista de conversas

A pestana **Mensaxes** lista as túas conversas. Cada fila mostra o que necesitas dun vistazo, e podes actuar sobre ela directamente:

- **As borradores sen enviar sobreviven.** Escribe nunha conversa e sae sen enviar, e o texto segue alí cando volvas. A fila mostrao como `Borrador: …` no lugar da última mensaxe — un borrador sen enviar é o que a fila está esperando *de ti*.
- **Insignia de non lidas.** Un contador aparece na fila ata que abras a conversa.
- **Desprazar cara á dereita para silenciar** (desprazar de novo para reactivar) e **desprazar cara á esquerda para borrar**. Un desprazamento silencia ata que o reactives. Borrar pregunta antes; silenciar mostra un aviso con **Desfacer**. Estes silencios son do propio teléfono; un canle silenciado no dispositivo segue silenciado ata que desactives **Silenciar no dispositivo** no [editor de canles](#engadir-un-canle).
- **Mantén premido para seleccionar** unha ou máis conversas, despois usa a barra de accións para **Fixar**, **Marcar como non lida**, silenciar ou borrar todas xuntas. O silencio da barra de accións abre **Silenciar notificacións**, onde escollas **8 horas**, **1 semana** ou **Sempre**, ou **Reactivar**. Cando todas as conversas seleccionadas xa están fixadas, **Fixar** pasa a ser **Desfixar**. As conversas fixadas levan unha marca de fixado e suben ao principio da **súa propia sección**.
- **A icona (i) na parte superior da lista** abre unha guía breve: o que fan tocar, manter premido e desprazar, como silenciar, e o que significan as etiquetas de entrega.
- **As duracións de silencio son iguais en todas partes:** 1 hora, 24 horas, 2 días, 1 semana, 2 semanas, 1 mes ou sempre (chats privados, canles e un dispositivo nun canle). Os silencios antigos de 8 horas seguen funcionando ata que caduquen. As mensaxes silenciadas gárdanse igual; só se desactivan as notificacións e o son.
- **A lista divídese en Canles e Mensaxes directas**, cada unha cun encabezado que se pode pregar e ordenada por separado — así unha mensaxe directa fixada sobe dentro da súa propia sección, non por enriba da sección de Canles.

### Burbullas de conversa

En Android 11 e posteriores, unha notificación de mensaxe pode abrirse como unha **burbulla** flotante que queda por enriba do que esteas facendo. Toca a icona de burbulla na notificación para promover unha conversa; Android recorda a elección por conversa, e os axustes de Burbullas do sistema controlan se se ofrecen.

### Estados das mensaxes

Unha etiqueta de estado aparece debaixo **das túas propias** mensaxes saíntes só (as mensaxes entrantes doutras persoas non mostran etiqueta de estado):

| Estado | Significado |
|-------|---------|
| Enviando... | En cola ou xa entregada ao teu nodo, sen resolver aínda en ningún sentido. As dúas etapas comparten este texto, pero a icona e a cor cambian segundo avanza — unha nube de subida amarela mentres está en cola, unha frecha azul cando o teu nodo a recibiu |
| Entregada ao destinatario | Chegou unha confirmación dunha mensaxe directa |
| Entregada ao destinatario · probada | A confirmación máis forte. A confirmación levaba unha proba que só o destinatario podía producir. Necesita firmware 2.8.1 ou posterior |
| Fallou a proba de entrega | Algo confirmou a mensaxe sen a clave que só o destinatario ten, así que a confirmación non mostra que o destinatario a recibiu |
| Entregada á malla | Nunha difusión de canle, a mensaxe chegou á malla (as difusións non teñen confirmación por destinatario) |
| Retransmitida, sen confirmar polo destinatario | Nunha mensaxe directa, mostrada nunha cor de aviso — a mensaxe foi retransmitida pero aínda non chegou ningunha confirmación |
| Encamiñando pola cadea SF++… | Encamiñada ou almacenada pola cadea Store & Forward Plus Plus |
| Confirmada pola cadea SF++ | Entrega confirmada pola cadea SF++ |
| Erro | A entrega fallou — toca o estado para ver o motivo concreto (consulta [Erros de entrega](#erros-de-entrega)) |

Toca o estado debaixo de calquera mensaxe que enviaches para abrir os seus detalles de entrega. Para unha mensaxe fallida, ou unha mensaxe directa marcada como **Retransmitida, sen confirmar polo destinatario**, escolle **Reenviar** para enviala de novo. A mensaxe conserva o seu lugar na conversa e o seu estado comeza de novo. **Reenviar** non se ofrece en **Canle/clave non coincidente** ou **A mensaxe é demasiado grande para enviar**, que un segundo intento non arranxa, nin nunha conversa arquivada.

O mesmo diálogo indica o nodo que retransmitiu: nunha mensaxe de canle, o nodo que a retransmitiu, e nunha mensaxe directa, o nodo que retransmitiu a confirmación de volta, por exemplo **Confirmación retransmitida por Ridge (0x5A)**. Un paquete leva só o último byte do ID de nodo do retransmisor, así que o nome é a mellor coincidencia da aplicación entre os nodos que coñece, e pode ser erróneo. Non aparece ningunha liña cando non se rexistrou retransmisión, cando a confirmación chegou directamente do destinatario, ou cando o teu nodo a recibiu por MQTT. Unha confirmación que cruzou unha ponte MQTT e despois chegou ao teu nodo por LoRa indica o seu último retransmisor LoRa, se o teu nodo usa firmware 2.7.5 ou posterior.

### Erros de entrega

Cando unha mensaxe non se entrega, o indicador de erro mostra o que fallou:

| Erro | Significado | Que facer |
|-------|---------|------------|
| Sen ruta | Non existe ningún camiño ata o nodo de destino | O destinatario pode estar fóra de liña ou fóra do alcance da malla. Inténtao máis tarde ou achégate. |
| Sen interface de dispositivo | Non hai interface de dispositivo dispoñible para enviar | Comproba que o teu nodo está conectado e dispoñible. |
| Non se puido entregar á malla | Esgotáronse os reintentos. A mesma etiqueta cobre tres causas de fondo — un retransmisor que rexeita (NAK), un simple tempo de espera e quedar sen retransmisións. Unha mensaxe que un retransmisor xa confirmou mantén **Entregada á malla** ou **Retransmitida, sen confirmar polo destinatario** cando se esgotan as súas retransmisións | Achégate, mellora o sinal ou espera a que as condicións melloren. Toca o erro para ver a causa concreta. |
| Limitada a velocidade | A malla limita o envío por enviar demasiado rápido | Espera antes de enviar de novo. |
| Sen autorización | O destino rexeitou a petición | Comproba que tes o canle e as claves correctas para ese nodo. |
| O destinatario precisa a túa clave | O cifrado de mensaxe directa non pode completarse porque o outro nodo aínda non ten a túa chave pública | Intercambia a información do nodo — a clave viaxa con ela. Habitual na primeira DM a un contacto novo. |
| Chave do destinatario non dispoñible | Non tes a chave pública do destinatario | Espera a que chegue a información do seu nodo, ou pídelle que a difunda. |
| Non se puido enviar a mensaxe cifrada | Fallou o cifrado desta mensaxe directa | Verifica que ambos nodos intercambiaron chaves e que usan firmware compatible. |
| A sesión de administración caducou | Esgotouse o tempo dunha sesión de administración remota | Abre de novo os axustes do nodo remoto para iniciar unha nova sesión. |
| Clave de administración non autorizada | O nodo de destino non acepta a túa clave de administración | Verifica que a clave de administración coincide nos dous nodos. |
| Canle/clave non coincidente | O canle/clave de destino non coincide | Verifica que os dous nodos comparten o mesmo canle e PSK. |
| A mensaxe é demasiado grande para enviar | A mensaxe supera o tamaño máximo de carga | Acorta a mensaxe e inténtao de novo. |
| Sen resposta da aplicación | A aplicación ou o complemento non respondeu á petición | Inténtao de novo ou comproba o estado da aplicación ou do módulo de destino. |
| Límite do ciclo de traballo | Alcanzouse o límite de tempo de emisión da rexión | Agarda a que se reinicie a ventá do ciclo de traballo. |
| Petición non válida | Petición mal formada ou non válida | Inténtao de novo despois de actualizar ou reiniciar a aplicación se persiste. |

> 💡 **Consello:** A maioría dos erros de entrega resólvense soos. Se un nodo é accesible de forma intermitente, a malla volverá intentalo. Para erros **Sen ruta** persistentes, comproba que os nodos Router intermedios están en liña.

## Funcións das mensaxes

### Chat rápido

Mensaxes predefinidas para comunicarse rapidamente, útiles cando escribir non é práctico (con luvas, pantalla pequena, urxencia):

- A fila de chat rápido está oculta ata que a actives. Abre unha conversa, toca o menú de máis na barra superior, despois toca **Mostrar menú de chat rápido**. **Ocultar menú de chat rápido** volve gardar a fila.
- A fila leva unha entrada integrada: o campá de alerta 🔔. Engade unha mensaxe de alerta que inclúe un carácter de campá, que os clientes que o admiten marcan como alerta. Todos os demais botóns da fila son os que ti creaches.
- Engade, edita, reordena e borra as túas propias entradas desde o mesmo menú de máis — toca **Opcións de chat rápido**.

![Opción de chat rápido](../../assets/screenshots/messages_quick_chat.png)

Cada entrada de chat rápido ten un **Nome** —a etiqueta do botón, limitada a cinco caracteres, en maiúsculas, e cuberta por ti a partir do texto da mensaxe— e a **Mensaxe** que leva. Un interruptor decide o que fai tocar o botón. Unha entrada nova comeza en **Enviar de inmediato**, así que un toque envía a mensaxe directamente; desactiva o interruptor e a etiqueta cambia a **Engadir á mensaxe**, que pon o texto no campo de entrada para que o edites antes.

![Diálogo de chat rápido novo con nome, mensaxe e interruptor de enviar de inmediato](../../assets/screenshots/messages_edit_quick_chat.png)

### Buscar mensaxes

A busca cobre o historial completo de calquera conversa, desde a pantalla do chat:

1. Abre unha conversa (un canle ou unha mensaxe directa).
2. Toca a **icona de buscar** na barra superior.
3. Escribe no campo **Buscar mensaxes…**. A busca faise mentres escribes, en todas as mensaxes gardadas nesa conversa.
4. Usa o contador de resultados **N / M** e as **frechas anterior / seguinte** para saltar entre as coincidencias, que quedan resaltadas na conversa.

![Barra de busca de mensaxes con contador de resultados e frechas anterior e seguinte](../../assets/screenshots/messages_search_bar.png)

A busca mantense dentro da conversa desde a que a abriches e non chega a outros canles nin contactos. Coincide coas mensaxes gardadas no teu teléfono, así que funciona sen conexión.

### Filtro de mensaxes

O menú de máis da conversa tamén leva ao filtro de mensaxes, que oculta as mensaxes que conteñen palabras que ti listas. **Filtro de mensaxes** abre os seus axustes, **Mostrar N filtradas** revela o que ocultou nesta conversa, e **Desactivar o filtro aquí** apágao só para esta conversa. Consulta [Axustes — Módulos e administración](settings-module-admin) para a lista de palabras.

### Burbullas de mensaxe

As mensaxes aparecen como burbullas de chat: as enviadas á dereita, as recibidas á esquerda. Cada burbulla mostra o remitente, a hora e o estado de entrega. As mensaxes con respostas inclúen unha vista previa citada da mensaxe orixinal enriba da resposta.

### Formato do texto

As mensaxes admiten **Markdown** lixeiro en liña. As mensaxes recibidas mostran o estilo sen os caracteres de sintaxe:

| Tipo | Sintaxe | Móstrase como |
|------|--------|------------|
| Negra | `**negra**` | **negra** |
| Cursiva | `*cursiva*` | *cursiva* |
| Riscado | `~~riscado~~` | ~~riscado~~ |
| Código en liña | `` `código` `` | `código` en paso fixo |
| Ligazón | `[etiqueta](https://example.com)` | unha **etiqueta** que se pode tocar |

Ao escribir, pon o foco no campo de mensaxe e escribe polo menos tres caracteres para mostrar unha **barra de formato** debaixo do campo. Selecciona texto e toca un estilo para envolvelo (toca de novo para quitalo); sen selección, un estilo insire un par baleiro co cursor entre os marcadores. O botón de ligazón abre un diálogo para escribir un URL. Mentres escribes, o campo mostra o texto con estilo, pero a mensaxe que envías segue conténdo os caracteres de Markdown.

O formato vai como caracteres literais na malla, os mesmos bytes que envía o cliente de Apple. Os clientes que non admiten Markdown (aplicacións antigas, clientes de firmware simple) mostran os caracteres `**`/`~~` en bruto. Os URL, os enderezos de correo e os números de teléfono enlázanse automaticamente, uses ou non Markdown.

### Mencións

Escribe `@` ao compor para mencionar un nodo: un selector suxire os contactos que coinciden mentres escribes. Nunha mensaxe recibida, unha mención aparece como un chip resaltado co nome do nodo; tócao para ir directamente á páxina de detalles dese nodo.

### Reaccións

Reacciona ás mensaxes con emoji:
- **Mantén premida** unha mensaxe —ou fai dobre toque— para mostrar unha barra de reacción rápida enriba da burbulla. Abrir a barra non envía nada.
- A barra le, de esquerda a dereita: **Máis accións da mensaxe** (os tres puntos), **Máis reaccións** (engadir), e despois os teus emoji máis usados, o máis usado xusto ao lado do botón de engadir.
- Toca un emoji da barra para enviarlo; toca **Máis reaccións** para abrir o selector completo, ou calquera punto fóra da barra para pechala sen enviar. Unha reacción é un paquete real da malla, así que só sae cando escolles un emoji.
- As reaccións aparecen debaixo da burbulla da mensaxe
- Varias persoas poden reaccionar á mesma mensaxe
- Podes reaccionar ás túas propias mensaxes ou ás doutras
- Mantén premida unha insignia de reacción para abrir a mesma barra
- Toca unha insignia de reacción para ver quen reaccionou. Unha reacción recibida indica o nodo que a retransmitiu, e os detalles de entrega da túa propia reacción indican o retransmisor do mesmo xeito que unha mensaxe enviada

![Insignias de reacción con emoji debaixo dunha mensaxe](../../assets/screenshots/messages_reaction.png)

As reaccións usan menos ancho de banda da malla que as mensaxes de texto completas.

### Responder

**Despraza unha mensaxe cara á dereita** para respondela: o editor abre coa mensaxe citada.
Desprazar máis aló do limiar de resposta activa a acción; soltar antes dese punto fai que volva sen enviar nada.
Responder tamén está na folla de accións, á que se chega mantendo premido e despois tocando **Máis accións da mensaxe**.

### Separadores de día

As mensaxes agrúpanse por día. O separador enriba da primeira mensaxe de cada día di **Hoxe** ou **Onte** para os dous días máis recentes, e a data en si para os anteriores.

### Ir á última

Desprazarse cara atrás por unha conversa mostra un control de ir á última. Cando chegan mensaxes mentres estás desprazado cara arriba, indica o remitente máis recente e engade un contador das outras mensaxes sen ler. Ese contador son mensaxes, non persoas: cinco sen ler dunha mesma persoa aparecen como o seu nome **+4**.

### Accións da mensaxe

Mantén premida ou fai dobre toque nunha mensaxe para abrir a barra de reacción rápida, despois toca **Máis accións da mensaxe** (a icona de máis desa barra) para abrir a folla de accións. A fila de emoji vai pola parte superior da folla —alí viven as reaccións—. Debaixo, **Asinada · verificada** aparece nunha mensaxe cuxa sinatura o teu nodo comprobou coa clave do remitente, e **Entrega probada**, **Fallou a proba de entrega** ou **Proba de entrega sen comprobar** aparece cando a confirmación da túa mensaxe levaba unha proba de entrega. Seguen a hora e o estado de entrega da mensaxe, e, nunha mensaxe recibida, o nodo que a retransmitiu até ti, por exemplo **Retransmitida por Ridge (0x5A)**. Non aparece ningún retransmisor nunha mensaxe recibida directamente do seu remitente, ou nunha que o teu nodo recibiu por MQTT. Unha mensaxe que cruzou unha ponte MQTT e despois chegou ao teu nodo por LoRa mostra o seu último retransmisor LoRa, se o teu nodo usa firmware 2.7.5 ou posterior. Despois estas accións:

- **Responder** — cita a mensaxe na túa resposta
- **Copiar** — copia o texto da mensaxe no portapapeis
- **Traducir** — traduce unha mensaxe recibida ao idioma do teu dispositivo, e alterna entre o texto orixinal e o traducido (só versión Google Play; usa tradución no dispositivo). A primeira tradución a un idioma pide descargar un modelo de idioma de só unha vez e indica o seu tamaño, e despois traduce cando remata a descarga. Se a descarga falla, ou a mensaxe xa está no teu idioma, a aplicación di iso en lugar de traducir
- **Seleccionar** — inicia a selección múltiple, para actuar sobre varias mensaxes a un tempo
- **Silenciar as mensaxes deste dispositivo neste canle** — (só canles, non nas túas propias mensaxes) elixe unha duración de silencio da lista. As mensaxes seguen gardadas e visibles; só se desactivan as notificacións e o son, e só nese canle. Aparece unha pequena icona de altofalante xunto ao nome do dispositivo silenciado, e a mesma entrada do menú pasa a ser **Reactivar este dispositivo neste canle**. O silencio sobrevive a un reinicio da aplicación
- **Borrar** — elimina a mensaxe deste teléfono. Funciona con calquera mensaxe da conversa, sexa túa ou non, e non a elimina do nodo ou do teléfono de ninguén máis

### Prioridade das mensaxes

A aplicación envía cada mensaxe que compós coa mesma prioridade predeterminada: non hai ningún nivel de emerxencia ou alerta que escoller, e nada na aplicación sitúa unha mensaxe directa por enriba dunha difusión de canle. Calquera priorización entre elas faise no firmware, non aquí. (A aplicación sí marca algún tráfico interno propio, como os paquetes de administración e de traza de ruta, como fiable ou de segundo plano, pero iso non o controlas desde o editor de mensaxes.)

### Límites das mensaxes

- **Lonxitude máxima:** 200 bytes (uns 200 caracteres para texto ASCII)
- O límite de 200 bytes aplícase ao editor da aplicación; o límite da carga da malla en si é de 233 bytes, así que as mensaxes doutros remitentes (por exemplo as Funcións da aplicación) poden chegar un pouco máis longas
- **Limitación de velocidade:** a malla aplica equidade no tempo de emisión; un volume de mensaxes alto pode limitarse
- **Entrega:** as mensaxes reintentanse automaticamente se non se recibe confirmación

## Boas prácticas

- Usa os canles para a coordinación de grupo
- Usa as mensaxes directas para a comunicación privada persoa a persoa
- Mantén as mensaxes curtas — o ancho de banda da malla é limitado
- Configura o cifrado para as comunicacións sensibles

## Temas relacionados

- [Nodos](nodes) — toca un nodo para iniciar unha mensaxe directa
- [Axustes — Dispositivo e usuario](settings-radio-user) — configura o cifrado e os predefinidos dos canles
- [MQTT](mqtt) — leva as mensaxes dos canles a internet
- [Configuración de canles](https://meshtastic.org/docs/configuration/radio/channels) — axustes detallados dos canles en meshtastic.org
