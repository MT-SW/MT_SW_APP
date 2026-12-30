---
title: Rexistros de depuración
parent: Guía de usuario
nav_order: 22
last_updated: 2026-12-27
description: View and export the app's own debug logs from inside the app, and attach a capture to a bug report to help diagnose bugs — no adb required.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Rexistros de depuración

Cando algo non funciona ben, os rexistros de depuración da aplicación son o que máis útil che pode resultar para adxuntar a un informe de erro. MT_SW pode recollelos **por ti, desde dentro da aplicación**: non precisas `adb` nin ningunha ferramenta de escritorio para recollelos.

Abre o **Panel de depuración** desde **Axustes → Avanzado → Panel de depuración**.

Se vas abrir unha incidencia, exporta os teus rexistros (consulta [Exportación](#exportación)) e adxunta o ficheiro `.txt` ao informe: comunica os erros de MT_SW a través de **Axustes → Informar dun erro ou idea** (o noso Discord, grupos e a malla); só cando o erro tamén ocorre na aplicación orixinal podes comunicalo no [rastrexador de incidencias de Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android/issues). Unha captura de rexistro que cubra o momento do problema fai que «non funciona» se converta en algo que un desenvolvedor pode seguir de verdade.

## As tres lapelas

O Panel de depuración ten catro pestanas (**Rexistros do dispositivo** é unha adición de MT_SW):

- **Paquetes** — o tráfico da malla decodificado que o teu nodo enviou e recibiu (mensaxes a nivel de protocolo). Útil para diagnosticar o comportamento da malla e do encamiñamento.
- **Rexistros da aplicación** — o rexistro de diagnóstico propio da aplicación (*logcat* de Android), incluídos avisos, erros e trazas de pila da propia aplicación. Normalmente isto é o que necesita un informe de erro.
- **Rexistros do dispositivo** — rexistros en directo que envía o propio dispositivo (os mesmos que pola súa porta serie), con busca, cores por nivel e exportación. Antes activa «Rexistros de depuración» nos axustes de seguridade do dispositivo. Por Bluetooth funciona con calquera firmware; por Wi-Fi e USB só co firmware MT_SW.
- **Espello** — vista en directo da pantalla do nodo conectado con controis remotos; consulta [Espello](#espello).

As pestanas **Paquetes** e **Rexistros da aplicación** teñen cada unha o seu propio botón de **exportar** e xeran o seu propio ficheiro, así que podes coller o que interese, ou os dous.

## Ver os paquetes

A lapela **Paquetes** lista cada paquete rexistrado; toca un para expandilo, incluída a súa carga descodificada cando a ten. Baixo o seu tipo, unha entrada mostra como estaba conectada a radio (**Bluetooth**, **Rede**, **Serie** ou **Modo demo**) e cando comezou esa conexión, e **Reproducido pola radio** nun paquete que a radio escoitou antes de que a aplicación se conectase. As entradas rexistradas por unha versión anterior á 2.8.7 non mostran estes datos.

- **Buscar** — escribe en **Buscar nos rexistros…** para resaltar as coincidencias, e muévete entre elas coas frechas.
- **Filtros** — engade os teus propios filtros de texto, ou elixe entre **Filtros predefinidos**: o teu ID de nodo, o enderezo de difusión `!ffffffff`, `decoded`, a data de hoxe e cada nome de porto. O interruptor de coincidencia alterna entre coincidir con calquera filtro ou con todos.
- **Axustes** — a icona de engrenaxe mostra **Rexistro de paquetes**: dunha hora a un ano, **Gardar sempre**, ou **Non gardar**, que, tras confirmar, elimina os paquetes gardados de todas as radios e non garda ningún novo. Escoller de novo un período volve activar o rexistro. Os gráficos dos nodos, as trazas de posición e os traceroutes constrúense a partir deste rexistro.
- **Borrar rexistros** — a icona de borrado elimina, tras confirmar, os paquetes gardados de todas as radios. Os paquetes novos seguen gardándose.

Nas aplicacións Android e de escritorio, cada radio ten o seu propio rexistro de paquetes. **Borrar rexistros** e **Non gardar** bórranos todos. Un período máis curto aplícase de inmediato á radio que usas, e ao rexistro doutra radio nunha hora aproximadamente desde que cambias a ela.

## Ver os rexistros da aplicación

A pestana **Rexistros da aplicación** mostra as liñas de rexistro máis recentes **só desta aplicación**, nunca doutras aplicacións do teléfono.

- **Buscar** — escribe no cadro de busca para filtrar as liñas coincidentes.
- **Filtro de nivel** — os botóns **V / D / I / W / E** activan ou desactivan as liñas Verbose, Debug, Info, Warn e Error. Toca un nivel para ocultalo; toca de novo para volver mostralo. As liñas Fatal móstranse sempre.
- **Actualizar** — a icona de actualizar volve ler os rexistros máis recentes.

As liñas de erro e de aviso van coloreadas para que os problemas se vexan.

## Espello

A pestana **Espello** mostra a pantalla do nodo conectado. Di **Non conectado a ningún dispositivo.** cando non hai conexión, e **O espello de pantalla necesita un firmware máis novo** cando o nodo non informa dunha pantalla; neste caso a cruceta segue enviando teclas.

- **Espello desactivado / Reflectindo** — o interruptor envía a pantalla de forma continua, e **Actualizar** trae un só fotograma. Nunha pantalla de tinta electrónica é mellor **Actualizar**, porque a pantalla se actualiza despacio.
- **Cruceta** — as teclas de frechas, **OK** e **Atrás** pulsan os botóns do nodo.
- **Teclado** — o botón **Teclado** captura as teclas: as frechas navegan, Intro é OK, Esc é atrás, e o texto escrito chega ao nodo. Nun nodo sen panel táctil, tocar a pantalla reflectida tamén a activa ou desactiva. Nun nodo con táctil, un toque ou manter premido sobre a imaxe envía un toque, e un deslizamento envía unha dirección.

O espello para cando sales da pestana, e os controis están desactivados nun nodo xestionado.

O espello necesita un firmware máis novo que 2.8.2 nun nodo que usa BaseUI. Os nodos InkHUD non se poden reflectir, e os nodos Meshtastic UI (MUI) só nun firmware compilado con espello MUI, que ningunha versión activa, e só en placas que tamén poden usar BaseUI. Un nodo MUI envía a imaxe a unha conexión á vez, así que unha segunda aplicación non recibe imaxe ata que a primeira para.

## Exportación

Toca a icona de **descargar** para gardar os rexistros actuais nun ficheiro. A aplicación mostra primeiro un aviso sobre o que contén o ficheiro: confírmao, despois elixe onde se garda o ficheiro co selector de ficheiros do sistema. O ficheiro lévalle un selo de data e hora (por exemplo `meshtastic_logcat_20260701_143312.txt`), para que as exportacións repetidas nunca se sobrescriban entre si. O mesmo aviso protexe a exportación da pestana **Paquetes**. Despois do aviso, a aplicación pregunta o formato: texto ou JSON (os mesmos datos, sen claves nin contrasinais, en forma estruturada), para os rexistros de paquetes, os rexistros do dispositivo e o logcat.

Un rexistro de paquetes grande tarda un pouco en gardarse. Se unha exportación de **Paquetes** se detén a medio, o ficheiro remata con **Exportación detida antes de tempo: faltan entradas antigas**. Exporta de novo para obter o rexistro completo.

Adxunta ese ficheiro ao teu informe (consulta arriba onde enviarlo).

> 🔒 **Privacidade:** As exportacións **redactan** automaticamente as claves privadas, as claves de administración, os códigos de sesión e as PSK dos canles, e eliminan os bytes en bruto dos paquetes. O resto queda: o ficheiro pode conter o texto das túas mensaxes, posicións precisas e datos dos nodos. Léao antes de compartilo publicamente, e comparte en privado se tes dúbidas.

## Escritorio

A aplicación de escritorio non ten logcat do sistema, así que a pestana **Rexistros da aplicación** mostra en cambio a saída de rexistro que a propia aplicación captura. A busca, o filtrado e a exportación funcionan igual. As versións finais capturan liñas Info, Warn e Error; as liñas Verbose e Debug aparecen só nas versións de desenvolvemento.

## Temas relacionados

- [Axuda e documentación na aplicación](help-and-docs) — ler esta documentación sen conexión dentro da aplicación
- [Conexións](connections) — se o problema é conectarse ao teu nodo para empezar
