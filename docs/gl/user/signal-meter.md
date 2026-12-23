---
title: Como funciona o medidor de sinal de MT_SW
parent: Guía de usuario
nav_order: 15
last_updated: 2026-10-21
description: How the Signal Meter rates quality from SNR relative to the LoRa modem preset — spread spectrum, presets, and what the bars really mean.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Como funciona o medidor de sinal de MT_SW

O medidor de sinal — as barras ou a cor de estado xunto a un nodo — calcúlase de xeito distinto ás barras dun teléfono móbil ou dun router Wi-Fi. Esta páxina explica o que mide e por que a mesma lectura pode significar outra cousa noutro preset.

## RSSI e SNR

Cada vez que o radio LoRa recibe unha mensaxe, informa de dúas medicións:

- **RSSI (Indicador de intensidade do sinal recibido)** — a potencia bruta que chega á antena.
- **SNR (Relación sinal-ruído)** — canto se eleva o sinal por riba do ruído de fondo.

> 💡 **Consello:** pensa no RSSI como o volume dun amigo que fala e no SNR como a facilidade con que distingues a súa voz do ruído da sala. Un amigo que berra nun concerto de rock pode soar forte (RSSI alto) e aínda así ser incomprensible (SNR malo), mentres que un susurro nunha biblioteca tranquila é débil (RSSI baixo) pero perfectamente claro (SNR excelente).

## Descodificar por debaixo do chan de ruído

Os radios estándar, como o FM ou o Wi-Fi, perden o sinal entre interferencias cando o ruído de fondo é máis forte que el (un SNR negativo). A modulación de espectro expandido de LoRa permite ao radio sacar un sinal do ruído aínda cando o ruído é máis forte, así que os valores de SNR negativos son frecuentes e normais en LoRa — por exemplo, −10 dB significa que o sinal é 10 decibelios máis débil que o ruído de fondo.

Cada preset do módem ten un límite de SNR: o SNR máis baixo co que ese preset aínda pode descodificar unha mensaxe. Os presets máis lentos toleran un sinal máis débil e ruidoso (un límite máis negativo, máis alcance); os máis rápidos necesitan un sinal máis forte (un límite menos negativo, menos alcance).

## Valoración da calidade do sinal

A aplicación valora a calidade do sinal (Ningunha, Mala, Regular ou Boa) segundo o SNR relativo ao límite de SNR do preset activo. Cando hai dispoñibles tanto o RSSI como unha lectura do chan de ruído, tamén valora a diferenza entre eles fronte a ese límite e usa a valoración máis baixa. En caso contrario, usa só o SNR.

Con configuración LoRa manual (sen preset) o chan sae do factor de dispersión (SF) desa configuración, igual que para o preset co mesmo SF. As bandas estreita e lite teñen os seus propios límites (a estreita de -3/-7/-12 dB con SF7, a lite de -5/-10/-15 dB con SF9), reducidos en 2,5 dB por cada SF máis alto.

Como a valoración é relativa ao preset, o mesmo SNR vale distinto en presets distintos. Un SNR de −16 dB valora como Bo en Long Fast (límite de SNR −17,5 dB) pero como Ningunha en Short Fast (límite de SNR −7,5 dB). Sexa `limit` o límite de SNR do preset activo:

| Nivel | Barras | Criterios | Significado |
|-------|------|----------|---------|
| Bo | Completo | SNR por riba de `limit` | Cómodamente por riba do chan de desmodulación — unha conexión sa. |
| Regular | 3 | menos de 5,5 dB por debaixo de `limit` | Descodificable, pero preto do chan. |
| Mala | 2 | de 5,5 dB a 7,5 dB por debaixo de `limit` | No límite do que o preset pode recuperar. |
| Ningunha | 1 | máis de 7,5 dB por debaixo de `limit` | Moi por debaixo do chan do preset; é probable que se perdan os paquetes seguintes deste nodo. |

A icona nunca queda en branco, así que conta as barras con coidado: unha soa barra significa Ningunha, non unha ligazón débil pero utilizable, e Boa é unha cuña sólida en vez dun conxunto de barras. Unha icona gris de tres barras etiquetada como Descoñecido é outro estado distinto — o paquete non levaba ningunha medición de SNR, o que non é o mesmo que medila e atopala demasiado débil.

> ℹ️ **Nota:** as cores do SNR da traza de ruta e da información de veciños usan tamén os límites do preset activo. O texto do RSSI ten cores de intensidade propias: verde por riba de −115 dBm, amarelo por riba de −120 dBm, laranxa por riba de −126 dBm, e vermello en −126 dBm ou menos.

## Diagnosticar interferencias locais

Un RSSI moi bo xunto cunha valoración de unha ou dúas barras (Ningunha ou Mala) apunta a interferencias locais, non á distancia. Unha fonte de alimentación barata, un computador ruidoso ou un transmisor próximo poden crear ruído suficiente para afogar un sinal por outro lado forte.

## Onde aparece a información do sinal

Na aplicación, os datos do sinal aparecen en varios lugares:

- **Lista de nodos** — unha icona de barras de sinal, mostrada só para os nodos que o teu nodo escoitou directamente por LoRa. Un nodo alcanzado a través dun repetidor mostra en cambio o seu número de saltos, porque o SNR que mediu o teu nodo describe o último salto, non todo o camiño
- **Detalles do nodo** — SNR, RSSI e a palabra de calidade na tarxeta **Detalles** da parte superior da pantalla
- **Traza de ruta** — calidade do sinal salto a salto para cada nodo repetidor
- **Calidade do sinal** — datos históricos de SNR e RSSI nos gráficos de métricas

![Entrada na lista de nodos que mostra unha valoración de sinal Bo: SNR de 12,5 dB, RSSI de −42 dBm e a icona verde de intensidade do sinal](../../assets/screenshots/nodes_signal_info.png)

## Temas relacionados

- [Nodos](nodes) — onde aparecen as barras de sinal na lista de nodos
- [Métricas do nodo](node-metrics) — historial de SNR/RSSI e referencia da calidade do sinal por nodo
- [Axustes — Dispositivo e usuario](settings-radio-user) — presets do módem e os seus límites de SNR
