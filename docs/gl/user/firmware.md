---
title: Actualizacións de firmware
parent: Guía de usuario
nav_order: 13
last_updated: 2026-12-18
description: Update your node's firmware over Bluetooth, Wi-Fi, or USB — OTA process, version channels, pre-flight checks, and recovery.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Actualizacións de firmware

Mantén o teu nodo de malla ao día co último firmware para ter novas funcións, correccións de erros e melloras de seguridade.

## Comprobar as actualizacións

1. Abre **Axustes** do nodo conectado e, en **Avanzado**, toca **Actualización de firmware**. A entrada só aparece nos nodos que admiten OTA.
2. A pantalla abre cunha tarxeta para o teu dispositivo: a súa imaxe e nome, o firmware que usa, e como se compara a versión elixida: **Ao día**, **A versión X está dispoñible**, ou **A versión X é anterior a este firmware** cando instalala suporía baixar a versión do dispositivo. **Avanzado** na tarxeta mostra o destino PlatformIO e a arquitectura, para soporte técnico.
3. Debaixo da tarxeta, elixe un canal de publicación. As notas da versión elixida aparecen debaixo do botón **Actualizar**. Unha versión máis nova aparece de contado arriba e queda escollida por defecto, tamén en MT_SW_FIRMWARE, e as placas novas dunha publicación saen na lista sen actualizar a aplicación.

![A tarxeta do dispositivo cunha actualización dispoñible](../../assets/screenshots/firmware_radio_card.png)

A aplicación tamén te avisa cando o nodo conectado vai por detrás da última versión estable. A pestana **Conectar** mostra unha tarxeta **Actualización de firmware dispoñible** co nome da versión instalada e da estable, e unha notificación di o mesmo unha vez por nodo e versión. O seu botón di **Actualizar** cando a aplicación pode actualizar o nodo pola conexión actual, e abre a pantalla de actualización de firmware coa versión estable elixida. Di **Abrir MT_SW_APP Flasher** cando a aplicación non pode.

## Métodos de actualización

A pantalla de actualización de firmware escolle o método segundo a forma en que o nodo está conectado. O seu botón **Actualizar** leva a icona do método: Bluetooth, Wi-Fi ou USB.

| Conexión | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Rede | — | Wi-Fi OTA | — |
| USB | Transferencia de ficheiros USB | — | Transferencia de ficheiros USB |

Cando a táboa non ten método, a pantalla di que as actualizacións de firmware non se admiten con esta conexión. Conecta de outra maneira, ou usa o [Web Flasher](https://flasher.meshtastic.org).

### OTA (Over-The-Air) por Bluetooth

O método de actualización máis habitual para usuarios de Android:

> ⚠️ **Aviso:** Interromper unha actualización de firmware pode deixar o nodo sen poder arrancar. Mantén o teléfono ou o ordenador cerca e os dous dispositivos con corrente ata que a actualización remate.

1. Asegúrate de que o nodo está conectado por Bluetooth.
2. Vai á pantalla de actualización de firmware.
3. Elixe **Estable**, **Alfa**, **Nightly** ou **Ficheiro local**, despois selecciona a versión de firmware desexada.
4. Comproba a lista **Antes de actualizar, asegúrate de que:** enriba do botón: o dispositivo está cargado ou conectado á corrente, o teléfono ou o ordenador está preto del, e a aplicación segue aberta ata que remate. Por Wi-Fi a segunda liña di «o teléfono ou o ordenador e o dispositivo seguen na mesma rede», e por USB «o cable segue conectado».
5. Toca **Actualizar**. A actualización comeza de inmediato. Con **Borrar o dispositivo durante a actualización** activado, **Borrar e actualizar?** pregunta antes. Para **Ficheiro local** o botón di **Seleccionar ficheiro local** e abre o selector de ficheiros.
6. Agarda a que a actualización remate. A pantalla indica o paso en que está: **Preparando o dispositivo**, **Enviando o firmware**, despois **Reiniciando o dispositivo**. Mentres a aplicación se comunica co dispositivo, **Detalles** mostra o que está a facer nese momento.

![A lista de comprobación enriba do botón Actualizar](../../assets/screenshots/firmware_checklist.png)

![Enviando o firmware, co progreso da transferencia](../../assets/screenshots/firmware_sending.png)

Mentres a actualización descarga, procesa, envía ou verifica, a pantalla mantense activa. Durante unha actualización, incluída a revisión do cargador de arranque, o botón ou xesto de volver do sistema e a frecha da barra superior preguntan **Parar a actualización?** con **Parar** e **Seguir**. Un nodo que está a mitad dunha actualización permanece en modo de actualización ata que a remates ou a recuperes. Tamén podes tocar **Xogar a Chirpy Hop** para xogar a un xogo curto de correr: toca para saltar, desliza cara abaixo para agacharte. O progreso da actualización segue visible enriba do xogo, e volver leva de novo á pantalla de actualización. Cando a actualización remata ou falla, o xogo para e ofrece **Volver á actualización**. A túa mellor puntuación gárdase neste dispositivo.

![Firmware comprobando actualizacións](../../assets/screenshots/firmware_checking.png)

Algunhas placas saen con un cargador de arranque que non pode recibir unha actualización por Bluetooth. Para estas, a pantalla mostra unha tarxeta de aviso antes de comezar, con unha pista para a placa cando existe. **Non mostrar de novo para este dispositivo** oculta o aviso para ese nodo. Cando un cargador de arranque nRF de fábrica limita a velocidade da subida, a pantalla di iso durante a subida, e de novo na pantalla de éxito, cunha ligazón ao Meshtastic nRF52 Bootloader, que fai as actualizacións por Bluetooth moito máis rápidas.

#### Borrar o dispositivo durante a actualización

Cando a aplicación o ofrece, aparece un interruptor **Borrar o dispositivo durante a actualización** enriba do botón de actualización. É unha opción que se activa por cada actualización e nunca se recorda.

| Método | Que fai o borrado |
|---|---|
| OTA por BLE / Wi-Fi | Restaura de fábrica o dispositivo cando a actualización se verifica. Quítanse todos os axustes e a vinculación Bluetooth. |
| USB | Borra por completo a memoria flash do dispositivo, e despois instala o firmware elixido desde cero. |

Non se ofrece para un ficheiro de firmware local nin durante unha actualización de recuperación; o borrado por USB segue a secuencia de mantemento de máis abaixo (Android e escritorio). Por USB ofrécese só para nodos nRF52 e RP2040, e cando a aplicación non pode borrar un deles con seguridade, o interruptor aparece desactivado co motivo. Despois hai que configurar o dispositivo outra vez, e vinculalo de novo.

### Hardware descoñecido: elixir o tipo

Cando a aplicación non pode saber cal é o hardware (unha placa caseira / PRIVATE_HW, ou un porto ou dispositivo elixido sen conexión), a pantalla de actualización mostra os botóns **ESP32**, **nRF52** e **RP2040**. A elección decide que instalador se usa; despois elixes o teu propio ficheiro. Un tipo que non se pode gravar pola conexión actual aparece en gris. Todas as versións (con cable onde o sistema o admite). Sen conexión, os botóns aparecen só despois de elixir **Non está na lista (DIY ou outro)** ao final da lista de modelos. A pregunta e esa entrada aparecen só co ficheiro local, xa que para esa placa non hai nada que descargar.

### ESP32 por Bluetooth sen conexión coa aplicación

Un ESP32 que funciona e que non está conectado á aplicación pode elixirse na lista de dispositivos Bluetooth (pestana «Outro dispositivo»), indicando o seu modelo, e gravarse cun ficheiro. A aplicación entón envía ao dispositivo a orde de modo OTA directamente e escribe o ficheiro por Bluetooth.

Só funciona se o dispositivo xa ten unha partición OTA (isto depende de como se instalou; a aplicación non o pode cambiar). Sen ela, o dispositivo rexeita a operación e non se cambia nada. Tampouco funciona nun dispositivo con modo xestionado activado. Se non hai partición OTA, conecta o dispositivo cun cable e fai unha instalación completa na aplicación (ficheiro de fábrica / completo, tamén o teu propio ficheiro completo da nosa distribución). Unha instalación completa borra os axustes, as canles e as claves, así que primeiro garda unha copia de seguridade dos teus datos. Despois diso a partición OTA xa está.

### OTA por Wi-Fi (ESP32 conectado pola rede)

Cando un nodo ESP32 está conectado pola rede en lugar de por Bluetooth, a aplicación ofrece **Wi-Fi OTA**, que envía a mesma actualización por TCP:

1. Conecta ao nodo pola rede (consulta [Conexións](connections)).
2. Abre a pantalla de actualización de firmware e elixe unha versión.
3. Toca **Actualizar**. Mantén o nodo e o teléfono ou o ordenador na mesma rede durante toda a transferencia.

O Wi-Fi OTA instala a imaxe da aplicación do ESP32, un ficheiro `.bin`, en lugar do `.uf2` que usa unha actualización por USB. A aplicación elixe por ti o ficheiro correcto da versión.

#### Primeira vez nun ESP32 con firmware MT_SW: o ficheiro completo (`-full.bin`)

A actualización por aire (OTA) desde esta aplicación funciona nun ESP32 só despois de gravar unha vez un ficheiro completo especial (`-full.bin`).

- Grava ese ficheiro desde unha páxina web: o web flasher orixinal ou outro. Gravalo desde esta aplicación non vai funcionar.
- **Aviso:** o ficheiro borra todos os axustes do dispositivo. Primeiro fai unha copia de seguridade dos axustes, despois grava o ficheiro, e despois restaura os axustes.
- Despois disto, todas as actualizacións seguintes por Wi-Fi funcionan desde esta aplicación.
- Se xa gravaches o firmware orixinal co web flasher e usaches a opción de borrado, isto xa está resolto e podes actualizar de inmediato.
- Se necesitas un `-full.bin` para o teu dispositivo, pregunta ao equipo de MT_SW e diles que hardware tes.

A mesma información aparece na pantalla de actualización de firmware cando elixes **Ficheiro local** para un ESP32.

### ESP32 por USB (Android e escritorio)

**Elección e ferramentas:** «Actualización de software» ou «Instalación completa»; os axustes avanzados están detrás da roda dentada.

**Ferramentas ESP32 (Android e escritorio).** Copia de seguridade automática dos axustes antes de gravar (pódese desactivar), comprobación de que o ficheiro cabe na partición, copia completa da memoria nun ficheiro, información do chip e un monitor serie. Non se probou nun dispositivo. As copias de seguridade conteñen as claves do dispositivo, non as compartas.

**Máis opcións USB para ESP32.** Detrás da roda dentada do ESP32: subida comprimida (activada por defecto), velocidade ata 921600, direccións predefinidas para ficheiros extra e borrado da memoria con confirmación. O tamaño da memoria flash lese do chip. Non se probou nun dispositivo.

**Instalación limpa desde unha versión por USB.** Con a instalación completa activada, a aplicación descarga ela mesma o .factory.bin do dispositivo. Non se probou nun dispositivo.

Conecta o dispositivo cun cable e conéctate a el por USB. Un ficheiro de aplicación simple grava só a aplicación. Os ficheiros de fábrica e completos necesitan «Instalación completa». O modo avanzado permite unha dirección, máis ficheiros, borrar a memoria flash (só na instalación completa) e escribir máis rápido. iPhone/iPad non permiten isto.

### Actualización por USB na aplicación

Cando o teu nodo nRF52 ou RP2040 está conectado por **USB/serie** (en lugar de Bluetooth), a pantalla de actualización de firmware ofrece **Transferencia de ficheiros USB**. A aplicación reinicia o dispositivo en modo de actualización, e despois mostra **Actualizar por USB** como pasos numerados: o primeiro, poñer o dispositivo en modo de actualización, xa está feito, e **Elixir unidade** pide a unidade do dispositivo; despois a aplicación escribe nela o ficheiro `.uf2`. No escritorio ese paso di **Gardar firmware** e garda o ficheiro cun selector de ficheiros. Esta opción só aparece nunha conexión USB/serie. Non está dispoñible por Bluetooth, e os nodos ESP32 non teñen vía de actualización por USB na aplicación.

![Actualizar por USB como pasos numerados, tal como os mostra o escritorio](../../assets/screenshots/firmware_usb_steps.png)

A aplicación web fai a mesma actualización por Web Serial: reinicia o nodo en modo DFU e garda o `.uf2` mediante o diálogo de gardado do navegador; elixe ahí a unidade DFU do nodo. Cando o navegador non ten diálogo de gardado, o ficheiro chega como descarga, e a actualización só remata cando o copias a esa unidade. É a única actualización que ofrece a aplicación web; as actualizacións por Bluetooth e os nodos ESP32 precisan a aplicación de Android ou de escritorio, ou o [Web Flasher](https://flasher.meshtastic.org). A lista de versións descárgase só en sitios que o servidor de firmware permite, así que unha copia da aplicación web aloxada por ti actualiza desde un ficheiro local.

Un cargador de arranque nRF do fabricante subministrado como `.zip` (por exemplo RAK WisBlock RAK4631) non se pode copiar á unidade. Usa a actualización do cargador de arranque da aplicación, ou grava o `.zip` cunha ferramenta DFU serie como `adafruit-nrfutil`. Un cargador de arranque subministrado como `update-....uf2` **si** se pode instalar copiándoo á unidade; así funciona a propia actualización do cargador da aplicación. A aplicación mostra unha pista cando aplica a vía só serie.

### Borrado de fábrica e actualización do cargador de arranque

Nunha conexión **USB/serie**, os dispositivos nRF52 e RP2040 pódense borrar como parte dunha actualización: é a opción **Borrar o dispositivo durante a actualización** descrita antes nesta páxina. Os dispositivos nRF52 ofrecen ademais **Actualizar o cargador de arranque** cando se publica un cargador actualizado para a placa; os dispositivos RP2040 non usan cargador de arranque Adafruit, así que nunca o ven. A actualización instala a versión do [Meshtastic nRF52 Bootloader](https://github.com/meshtastic/nRF52_Bootloader) indicada na tarxeta.

Ambas funcionan en Android e en escritorio (no escritorio elixes a carpeta da unidade do dispositivo). iPhone/iPad non as teñen: usa o [Web Flasher](https://flasher.meshtastic.org) nun ordenador.

Antes de calquera das dúas elixe unha versión de firmware: a aplicación oculta as dúas ata que se escolla unha versión, porque o firmware reinstálase despois de borrar o dispositivo ou de escribir o novo cargador de arranque.

Un borrado por USB e unha actualización do cargador de arranque escriben dous ficheiros seguidos, así que se che pide que elixas a unidade de actualización do dispositivo dúas veces: unha para a imaxe de borrado ou do cargador, e outra para o firmware. Cada paso mostra os seus pasos numerados. Un borrado comeza en canto tocas **Elixir unidade** e escolles a unidade; unha actualización do cargador de arranque primeiro mostra as versións instalada e máis recente, e non se escribe nada ata que tocas **Instalar cargador de arranque**. **Saltar** reinstala o firmware sen ese paso.

A aplicación le `INFO_UF2.TXT` da unidade que elixes para confirmar que é de verdade a unidade de actualización do dispositivo e para identificar a placa antes de escribir nada.

Nunha actualización do cargador de arranque, a aplicación tamén le do `INFO_UF2.TXT` a versión do cargador instalado e amósaa xunto á versión máis recente antes de escribir nada. Cando o firmware en uso non informa do seu cargador, a versión instalada aparece só despois de que o dispositivo se reinicie en modo de actualización. Se as dúas coinciden, o cargador queda como está: toca **Seguinte** para reinstalar o firmware. Se non, elixe **Instalar cargador de arranque** para escribilo, ou **Saltar** para reinstalar o firmware sen cambiar nada.

![O cargador de arranque instalado e o máis recente antes de escribir nada](../../assets/screenshots/firmware_bootloader_review.png)

Nun nRF52 a aplicación debe saber xa antes de comezar que pila Bluetooth usa o teu dispositivo, porque non pode ler o cargador de arranque ata que o dispositivo se reinicie. Se non pode confirmar a pila, negase a borrar e indícache o [Web Flasher](https://flasher.meshtastic.org). No Web Flasher, escoller a pila Bluetooth equivocada pode deixar o nodo recuperable só cun programador de hardware.

Cando a unidade xa se pode ler, o xeito de borrar un dispositivo nRF52 depende do seu cargador de arranque:

- **Os cargadores máis novos bórranse por si mesmos.** Un cargador que anuncia en `INFO_UF2.TXT` o soporte de borrado de fábrica (OTAFIX 2.4 e posteriores) acepta un único ficheiro de borrado independente da placa. O cargador borra el mesmo os teus axustes, canles, claves e a lista de nodos gardada, deixa o firmware instalado no seu sitio, e volve como unidade de actualización uns segundos despois para o ficheiro de firmware. Nesta vía non hai ningunha elección de pila Bluetooth que poida saír mal.
- **Os cargadores máis antigos necesitan un borrado específico para a pila Bluetooth.** Neles a aplicación escribe un pequeno programa de borrado adaptado á pila Bluetooth do dispositivo, e despois o inicia pola porta serie. Se a unidade informa dunha pila distinta da esperada, a aplicación negase en lugar de adiviñar.

A aplicación escolle a vía segundo o que informa a unidade; ti non a elixes.

Como sucede por Bluetooth, **Actualizar o cargador de arranque** pregunta cal cargador instalar (ver máis abaixo) e que poñer no seu lugar: **o teu propio ficheiro .uf2** ou a versión oficial, que só se escribe cando a elixes, despois dun aviso.

### Versión do cargador de arranque e actualización por Bluetooth

Un nodo nRF52 con firmware que informa da versión do seu cargador de arranque mostra esa versión mentres funciona. A tarxeta do dispositivo na pantalla de firmware mostra entón unha fila **Cargador de arranque** coa última versión ao lado, en calquera conexión. Todos os cargadores anteriores á 2.6.0 informan o mesmo valor, así que aparecen como **Cargador de arranque: anterior á 2.6.0**. Un nodo que non informa de versión non mostra fila.

A pantalla ofrece **Actualizar o cargador de arranque** por Bluetooth cando se cumpren todas estas condicións:

- o nodo está conectado por Bluetooth

Despois de tocar o botón, elixes **que cargador de arranque** instalar:

- **Última versión** (predeterminada). Se o dispositivo xa a ten, non se escribe nada.
- **Outra versión**, incluídas as anteriores, da lista de versións lida de internet; a descarga compróbase coa súa suma de verificación.
- **Ficheiro de cargador propio**: `.zip` por Bluetooth, `.uf2` por USB.

O último paquete de cargador descargado queda na aplicación: pódese instalar outra vez sen internet, e a lista de versións da última descarga segue dispoñible. O firmware orixinal aínda se descarga de internet.

Na pantalla de actualización, **Cargadores gardados** conserva paquetes para ata 5 modelos (unha versión por modelo) para lugares sen internet. Un paquete gardado úsase automaticamente. Cando sae unha versión nova, **Actualizar** descárgaa para os modelos gardados, **Substituír** cambia un modelo por outro, e **Eliminar** libera un sitio. Trae o teu propio ficheiro de firmware.

Ao gardar elixes o **modelo e a versión**. Cando sae unha máis nova, a pantalla de actualización pregunta se a descarga para todos os modelos gardados, para un só, ou se agora non. **Cargador manual** (unha placa nRF52 caseira ou sen modelo coñecido) permíteche elixir un modelo e unha versión, descargala unha vez ou gardala, e instalala co teu propio ficheiro de firmware. O nome do modelo non se comproba nese caso: unha elección errada pode deixar o dispositivo inútil.

**nRF por cable** (Android e escritorio): cun dispositivo nRF52, conectado ou elixido da lista, a pantalla de actualización ofrece **Actualizar o cargador de arranque** e **Borrar** (só borrar, ou borrar e instalar o firmware). A aplicación reinicia o dispositivo en modo de actualización por si mesma (conectado, ou elixido da lista de portos); se non aparece ningunha unidade, preme RESET dúas veces. Despois elixe a unidade. Por Bluetooth tamén se pode instalar un cargador de arranque nun dispositivo elixido sen conexión (**Actualizar o cargador de arranque**).

**Borrado nRF52 por Bluetooth (todas as versións).** O botón **Borrar** funciona tamén por Bluetooth, tamén en iPhone/iPad e sen internet: a aplicación envía o seu propio pequeno programa, que borra os axustes, canles, claves, a lista de nodos e as vinculacións nun nRF52840, e despois instala o firmware ou deixa o dispositivo en modo de actualización. O cargador de arranque non se toca; a memoria externa non se borra. Antes de calquera borrado (tamén por cable) a aplicación pregunta outra vez e tes que marcar unha caixa. Non se probou nun dispositivo.

Actualización: un dispositivo que se reinicia durante unha escritura na unidade xa non se conta como fallo; unha pista pide desconectar o USB durante unha actualización do cargador. Calidade do aire: índices de COV e NOx.

Ata 5 versións oficiais do firmware pódense gardar para uso en campo, baixo a roda dentada da pantalla de actualización; por cable a aplicación ofrece instalar o firmware despois do cargador de arranque.

Os ficheiros de borrado gárdanse cos cargadores de arranque, baixo a roda dentada.

A pantalla ten un só botón **Actualizar o cargador de arranque**; elixer modelo e versión a man abre desde a súa ventá (de inmediato por Bluetooth). **Borrar** aparece en gris cando non se pode usar.

Por Bluetooth, o botón **Actualizar o cargador de arranque** reinicia o dispositivo en modo de actualización por si mesmo (todas as versións).

Os cargadores gardados ábrense desde a **roda dentada** da barra superior da pantalla de actualización, con calquera dispositivo (tamén ESP32) ou sen ningún.

**Aviso:** un cargador de arranque equivocado, danado ou máis antigo pode deixar o dispositivo inútil de forma permanente. Outra versión ou un ficheiro propio precisan «Entendo o risco». A aplicación non pode comprobar que o teu ficheiro encaixa na placa.

A aplicación tamén pregunta que instalar despois do cargador de arranque: **o teu propio ficheiro .zip OTA** ou a versión orixinal. A orixinal instálase só cando a elixes, despois dun aviso de que outro firmware (por exemplo MT_SW_FIRMWARE) perdería algunhas funcións. Cando o dispositivo usa un firmware máis novo que os oficiais, só se ofrece o teu propio ficheiro.

Desconecta o cable USB antes de comezar. Con cable conectado, o novo cargador aparece como unidade de actualización, non por Bluetooth, e a aplicación non pode enviar o firmware.

A aplicación envía o novo cargador por Bluetooth, despois instala o teu ficheiro ou a versión orixinal, porque ao escribir o cargador o firmware bórrase. A actualización completa tarda uns 10 minutos. Despois, a fila **Cargador de arranque** mostra a última versión.

Antes de escribir, a aplicación comproba a descarga e le o nome da placa do cargador. Se o paquete non supera a comprobación, non se escribe nada. Por Bluetooth a actualización só funciona cun cargador que use DFU Legacy. En calquera outro a actualización para sen escribir nada e a aplicación intenta devolver o nodo ao seu firmware. Se queda en modo de actualización, consulta [Actualización bloqueada](#actualización-bloqueada). Se o cargador indica outra placa ou ningunha, non se escribe nada e o nodo reinicia co seu firmware.

Un nodo que non volve por Bluetooth despois de escribir o cargador pódese rematar de dous xeitos: instala o firmware desde a súa unidade de actualización por USB, ou desconéctao, reinícialo, e usa **Reanudar a actualización de firmware** na pestana **Conectar**.

### Que fai o cargador de arranque nRF52

A versión 2.6.0 e posteriores do Meshtastic nRF52 Bootloader fai o seguinte mentres a unidade de actualización está activa.

- **Copia de seguridade.** `CURRENT.UF2` na unidade é unha copia do firmware instalado. Cópiao fóra para facer unha copia de seguridade, ou de volta á unidade para reinstalar.
- **Pantalla.** Nun nodo con pantalla, o título di BOOTLOADER, ERASE, WRONG FILE ou NO FIRMWARE, e unha barra de progreso mostra a copia.
- **Informe de fallo.** Despois dun fallo, o cargador rexistra o fallo unha vez, e a aplicación mostra **O cargador de arranque informou dun fallo:** cos valores `id`, `pc` e `info` a primeira vez que le a unidade durante unha actualización por USB.
- **Ficheiro equivocado.** Un ficheiro de firmware que a placa non pode aceptar recházase como WRONG FILE.
- **Copia interrompida.** Se o cable se desconecta a mitad da copia, o nodo non ten firmware. Conéctao de novo e copia o firmware outra vez.
- **Inactivo.** Despois de 6 minutos sen actividade de actualización, un nodo con firmware arranca co seu firmware. Un nodo sen firmware segue esperando.
- **Placas cun só botón.** A T1000-E e a MeshTracker X1 non teñen botón de reinicio. Mantén o botón uns 3 segundos mentres o nodo se acende para entrar en modo de actualización. Expulsa a unidade desde o ordenador para saír sen copiar ningún ficheiro. A actualización por USB da aplicación non precisa botón.

### Outras opcións de gravación

Para recuperación, ou cando non están dispoñibles nin OTA nin a actualización por USB da aplicación:
- Usa o [Meshtastic Web Flasher](https://flasher.meshtastic.org)
- Ou a [ferramenta de liña de comandos Meshtastic CLI](https://meshtastic.org/docs/getting-started/flashing-firmware) no escritorio

## Canles de versión

| Canle | Descrición |
|---------|-------------|
| Estable | Recomendada para a maioría das persoas; versións probadas |
| Alfa | Versións de vista previa; poden ter erros |
| Ficheiro local | Grava un ficheiro de firmware que ti elixas, en lugar dunha versión descargada. O botón di **Seleccionar ficheiro local**, e a aplicación pide que confirmes o nome do ficheiro antes de gravar |

## Lista de comprobación antes de actualizar

Antes de actualizar:
- [ ] Batería por enriba do 50 %, recomendado. A propia aplicación só se nega a iniciar unha actualización cando o nodo informa do 10 % ou menos
- [ ] Unha conexión estable co método que vas usar para actualizar: Bluetooth, Wi-Fi ou USB
- [ ] Anota os teus axustes actuais (poden restaurarse ao cambiar de versión principal)
- [ ] Le as notas da versión para ver os cambios que rompen compatibilidade
- [ ] Actualiza a propia aplicación MT_SW, antes ou xunto coas actualizacións de firmware, para garantir a compatibilidade

## Despois da actualización

Despois de escribir o firmware, a aplicación verifica a actualización e agarda a que o dispositivo volva estar en liña:

![Reiniciando o dispositivo mentres a aplicación agarda a que se reconecte](../../assets/screenshots/firmware_verifying.png)

Cando a actualización funciona:
- O nodo reinicia automaticamente
- A conexión Bluetooth restablécese
- Comproba que os teus axustes seguen intactos
- Confirma a nova versión na tarxeta do dispositivo, arriba da pantalla de actualización de firmware: tamén se mostra na páxina de detalles do nodo e na pantalla Conexións

![Actualización de firmware correcta](../../assets/screenshots/firmware_success.png)

## Solución de problemas

### Actualización bloqueada

Se a actualización parece conxelada:
- Dalle un minuto. Despois de escribir a imaxe, a aplicación agarda até **60 segundos** a que o nodo volva e informe da súa nova versión, así que é normal unha pausa no paso de verificación.
- Se segue bloqueada despois, apaga e acende o nodo.
- Intenta de novo a actualización.

A mensaxe **Tempo de verificación esgotado. O dispositivo non se reconectou a tempo.** significa que a imaxe se escribiu pero o nodo non volveu dentro dese intervalo. **Probar de novo** agarda de novo polo nodo sen escribir nada, e **Feito** sae da pantalla. Se o nodo segue sen volver, apágao e acéndeo, despois abre de novo a pantalla de actualización de firmware e comproba a versión na tarxeta do dispositivo antes de repetir a actualización.

### A actualización non rematou

Cando unha actualización se detén, a pantalla di **A actualización non rematou** co que facer despois. Cando a única explicación é un erro técnico, di que a actualización se detivo antes de rematar, e **Detalles** mostra ese erro. **Probar de novo** volve comprobar o nodo; cando unha actualización por Bluetooth o deixou agardando en modo de actualización, a pantalla ofrece en cambio a actualización de recuperación.

![Erro na actualización de firmware](../../assets/screenshots/firmware_error.png)

### O dispositivo non entrou en modo de actualización

Un dispositivo nRF52 cun cargador de arranque anterior á 2.6.0 adoita reiniciarse directamente co seu firmware cando unha actualización por Bluetooth lle pide agardar en modo de actualización. A pantalla di iso cando se cumpren todas estas condicións: o dispositivo recibiu a petición de reinicio da actualización por Bluetooth, ningunha busca o atopou despois en modo de actualización, o seu cargador é anterior á 2.6.0 ou non informa de versión, e a aplicación ten un cargador máis novo para esa placa. Actualiza o cargador por USB, e despois proba de novo a actualización por Bluetooth: en Android, conecta o dispositivo á aplicación cun cable e toca **Actualizar o cargador de arranque** en **Actualizacións de firmware**; desde un ordenador, segue [Actualizar o cargador de arranque nRF52](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), que abre a guía **Saber máis**. Se o cargador xa está ao día, esquece o dispositivo nos axustes Bluetooth do teléfono, vincúlao de novo e volve intentalo: unha vinculación antiga tamén pode impedir que entre en modo de actualización.

### O dispositivo non arranca despois da actualización

Unha actualización por Bluetooth que se detén a mitad pode deixar o nodo esperando en modo cargador de arranque. Mentres a aplicación está desconectada, a pestana **Conectar** mostra entón unha tarxeta **Rematar a actualización** co nome do nodo. Toca **Reanudar a actualización de firmware** e mantén o nodo preto para que a aplicación poida gravalo de novo, ou pecha a tarxeta se a actualización non se pode rematar desde o teléfono.

Se a aplicación che dixo que a actualización por Bluetooth non se puido rematar, segue a indicación que deu: conecta o nodo por USB e garda o firmware na súa unidade de actualización. Unha ferramenta DFU serie como `adafruit-nrfutil` tamén funciona desde un ordenador. Un cargador nRF de fábrica non pode rematar de forma fiable unha actualización por aire interrompida.

No Meshtastic nRF52 Bootloader 2.6.0 e posteriores, unha actualización por Bluetooth interrompida pode comezar de novo, e onde agarda o nodo depende da súa alimentación:

- Con batería, agarda a actualización por Bluetooth, así que **Reanudar a actualización de firmware** pode chegar a el.
- Conectado a un ordenador, mostra NO FIRMWARE e aparece como a súa unidade de actualización, non por Bluetooth. Copia o `.uf2` do firmware da túa placa na unidade, ou usa o [Web Flasher](https://flasher.meshtastic.org). Desconéctao para seguir por Bluetooth. A actualización por USB da aplicación non pode arrancar aquí.

Doutro xeito, se o nodo non arranca:
1. Proba a conectalo por USB a un ordenador
2. Usa o web flasher en modo de recuperación/DFU
3. Grava unha versión de firmware que se saiba que funciona
4. Consulta o Discord do proxecto orixinal para os pasos de recuperación de cada dispositivo

### Avisos de compatibilidade

Ao conectar, a aplicación compara o firmware do nodo con dous límites e reacciona de forma distinta a cada un:

| Versión do firmware | Que ves | Que pasa |
|---|---|---|
| Por debaixo de **2.3.15** | **Require actualización de firmware.** | A aplicación desconecta o nodo. Non funciona con firmware tan antigo. |
| Desde **2.3.15** ata, sen incluír, **2.5.14** | **Require actualización de firmware** | O nodo segue conectado, pero o diálogo bloquea o resto da aplicación ata que se actualiza o firmware. Indica as versións instalada, mínima e estable máis recente. **Actualizar firmware** abre a pantalla de actualización de firmware; **Desconectar** desconecta o nodo. |
| **2.5.14** ou posterior | Nada | — |

Unha cadea de versión que a aplicación non pode ler ignórase en lugar de tratarse como antiga, así que unha lectura pasaxeira nunca desconecta un nodo que funciona.

## Temas relacionados

- [Conexións](connections) — reconectar despois dunha actualización de firmware
- [Guía de gravación de firmware](https://meshtastic.org/docs/getting-started/flashing-firmware) — guía completa de gravación de firmware en meshtastic.org
- [Dispositivos compatibles](https://meshtastic.org/docs/hardware/devices) — comproba a compatibilidade do firmware por dispositivo
- [FAQ](https://meshtastic.org/docs/faq/) — preguntas frecuentes en meshtastic.org
