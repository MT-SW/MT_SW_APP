---
title: Métricas do nodo
parent: Guía de usuario
nav_order: 5
last_updated: 2026-11-20
description: Telemetry dashboards for each mesh node — device health, environment sensors, air quality, signal quality, power, traceroute, and position history.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Métricas do nodo

A pantalla de detalles do nodo ofrece telemetría e métricas completas de cada nodo da túa malla.

## Ver as métricas

1. Vai a **Nodos**.
2. Toca o nodo que queres inspeccionar.
3. Despraza até a sección **Telemetría** e atopa a categoría que queres — **Calidade do sinal**, **Métricas do dispositivo**, **Métricas do ambiente**, **Métricas da calidade do aire**, **Métricas de enerxía**, **Posición**, e as demais.
4. Toca o botón de actualizar nunha fila para pedir ao nodo unha lectura nova. O botón do gráfico ao lado abre o historial desa categoría, e aparece cando o nodo xa informou dese tipo de telemetría.

![Detalles do nodo — dispositivo local](../../assets/screenshots/nodes_detail_local.png)

A fila **Posición** despregase para mostrar os datos de localización dos nodos que comparten GPS:

![Contido da posición en liña](../../assets/screenshots/nodes_position.png)

> ℹ️ **Nota:** as métricas só están dispoñibles cando o nodo remoto as informou. As métricas actualízanse nos intervalos configurados na telemetría de cada nodo.

## Métricas do dispositivo

Información básica de funcionamento que informa cada nodo:

| Métrica | Descrición |
|--------|-------------|
| Nivel de batería | Porcentaxe actual da batería |
| Tensión | Lectura da tensión da batería |
| ChUtil | Porcentaxe do tempo de antena local en uso |
| AirUtil | Porcentaxe da última hora que o nodo pasou emitindo |
| Tempo de actividade | Tempo desde o último reinicio |

As Métricas do dispositivo non teñen tarxetas na pantalla de detalles do nodo. Usa o botón do gráfico da súa fila para abrir a pantalla de Métricas do dispositivo, onde o nivel de batería, a tensión, ChUtil e AirUtil se representan no tempo e cada lectura — incluído o tempo de actividade — aparece listada coa súa marca de tempo debaixo. Escolle un período na parte superior da pantalla, e usa a icona de gardar na barra superior para exportar o historial visible como CSV.

> 💡 **Consello:** onde unha categoría sí mostra tarxetas — Ambiente, Calidade do aire e Enerxía — mantén premida unha tarxeta para copiar o seu valor ao portapapeis. Nunha pantalla de gráficos, pinza para ampliar o eixo do tempo.

## Métricas do ambiente

Datos dos sensores ambientais (necesita hardware compatible):

| Métrica | Exemplos de sensores |
|--------|-----------------|
| Temperatura | BME280, BME680, SHT31 |
| Humidade | BME280, BME680, SHT31 |
| Presión atmosférica | BME280, BMP280 |
| Resistencia ao gas | BME680 |
| IAQ (calidade do aire) | BME680 |

As métricas do ambiente represéntanse no tempo, un gráfico por unidade, apilados: a temperatura, a humidade, a presión e cada outra lectura que informe o nodo teñen o seu propio gráfico, coa unidade no eixo Y. A humidade e a humidade do chan van de 0 a 100%. Unha unidade sen datos non ten gráfico.

O índice **IAQ (calidade do aire interior)** do BME680 é un único valor de 0 a 500 ou máis, derivado da resistencia ao gas, mostrado sobre unha escala de sete bandas. Cada banda ten unha cor e unha etiqueta:

| IAQ | Etiqueta |
|-----|-------|
| 0–50 | Excelente |
| 51–100 | Boa |
| 101–150 | Lixeiramente contaminada |
| 151–200 | Moderadamente contaminada |
| 201–250 | Moi contaminada |
| 251–350 | Gravemente contaminada |
| 351 e máis | Extremadamente contaminada |

Na pantalla de detalles dun nodo, a tarxeta **IAQ** encabeza as lecturas do ambiente. Mostra o valor coa súa etiqueta de banda, como **120 (Lixeiramente contaminada)**, na cor da banda, cunha barra de degradado que marca onde cae o valor na escala. Tócaa para abrir a lenda.

![Lenda do IAQ con as sete bandas e as súas cores](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Consello:** as métricas do ambiente requiren un sensor conectado ao nodo remoto. Non todos os nodos informan de datos ambientais. Ver [Telemetría e sensores](telemetry-and-sensors) para a lista completa de sensores admitidos.

## Métricas da calidade do aire

A Calidade do aire é unha vista de métricas dedicada para os nodos equipados cun sensor de partículas, de índice de gases ou de CO₂. É **distinta da lectura IAQ do BME680** que aparece en Métricas do ambiente — o IAQ é un único índice derivado da resistencia ao gas, mentres que a vista da Calidade do aire representa as medicións de partículas, VOC, NOx e CO₂.

Os índices aparecen primeiro, despois o CO₂, despois as lecturas brutas de partículas: AQI, índice VOC, índice NOx, CO₂, PM2,5, PM1,0, PM10.

| Métrica | Unidade | Descrición |
|--------|------|-------------|
| AQI | índice EPA | AQI **NowCast** da EPA calculado a partir do historial recente de PM2,5 do nodo, cunha etiqueta de gravidade codificada por cor e unha barra de degradado. As lecturas prodúcense promediadas por hora de reloxo, como fai a EPA, e o AQI mostrase mentres 2 das últimas 3 horas de reloxo teñen unha lectura. |
| Índice VOC | 1–500 | Índice VOC de Sensirion (SGP40, SGP41, SEN5x): **Normal** ata 100, **Moderado** ata 250, **Alto** ata 400, **Moi alto** por riba, cunha barra de degradado |
| Índice NOx | 1–500 | Índice NOx de Sensirion (SGP41, SEN5x): **Normal** ata 20, **Moderado** ata 150, **Alto** ata 300, **Moi alto** por riba, cunha barra de degradado |
| CO₂ | ppm | Concentración de dióxido de carbono |
| PM2,5 | µg/m³ | Partículas en suspensión de até 2,5 micras |
| PM1,0 | µg/m³ | Partículas en suspensión de até 1,0 micra |
| PM10 | µg/m³ | Partículas en suspensión de até 10 micras |
| Temperatura do CO₂ | °C / °F | Temperatura que informa o propio sensor de CO₂ (por exemplo, SCD4x) |
| Humidade do CO₂ | % | Humidade relativa que informa o sensor de CO₂ |

As lecturas de CO₂ están codificadas por cor segundo a gravidade, para que leas a calidade do aire de un vistazo:

| Banda | Rango de CO₂ (ppm) | Cor |
|------|-----------------|-------|
| Boa | < 1000 | Verde |
| Cargada | < 2000 | Ámbar |
| Mala | < 5000 | Laranxa |
| Insegura | < 30000 | Vermello |
| Evacuar | ≥ 30000 | Vermello escuro |

![Lecturas da calidade do aire con gravidade do CO₂ codificada por cor](../../assets/screenshots/node-metrics_air_quality.png)

A fila **Métricas da calidade do aire** cótase sempre na pantalla de detalles do nodo; o seu botón do gráfico aparece cando o nodo informou da telemetría da calidade do aire. Desde a vista da Calidade do aire podes:

- Escoller un **período** para os gráficos. As lecturas de partículas comparten un eixe escalado para que as lecturas en cero sigan visibles, e o CO₂ ten o seu propio eixe á dereita para que non as aplane.
- Filtrar con **chips de métricas** — só se mostran as métricas que teñen datos. Mentres o rexistro teña un AQI, o gráfico comeza polos índices e o CO₂, e as lecturas de partículas quedan fóra do gráfico e das entradas do rexistro que teñen un AQI. Un chip que activas ou desactivas queda así a próxima vez que abras a vista; os chips da lenda do gráfico do Ambiente funcionan do mesmo xeito.
- Tocar a tarxeta **AQI**, **Índice VOC** ou **Índice NOx** na pantalla de detalles do nodo para abrir a súa lenda.
- **Actualizar / pedir** a telemetría máis recente da calidade do aire.
- **Exportar a CSV** para analizala nunha folla de cálculo.

Ver [Telemetría e sensores](telemetry-and-sensors) para o hardware de calidade do aire admitido.

## Calidade do sinal

Información sobre a calidade do sinal de radio:

| Métrica | Descrición |
|--------|-------------|
| SNR | Relación sinal-ruído (canto máis alta, mellor) |
| RSSI | Indicador de intensidade do sinal recibido (canto máis preto de 0, mellor) |
| Chan de ruído | Ruído de RF de fondo local en dBm (canto máis negativo, máis tranquilo) |

### Referencia da calidade do sinal

A calidade do sinal valórase segundo o **SNR relativo ao chan de desmodulación do preset do módem LoRa activo**, non segundo límites fixos — un mesmo SNR significa cousas distintas en presets distintos (por exemplo, −16 dB vale como Boa en Long Fast pero como Ningunha en Short Fast). Cando hai dispoñibles tanto o RSSI como unha lectura do chan de ruído, a aplicación tamén valora a súa diferenza fronte ao límite do preset e usa a valoración máis baixa. Se non, o RSSI só se mostra. Na táboa, *límite* é o límite de SNR do preset.

| Calidade | Criterios |
|---------|----------|
| Boa | SNR por riba do límite do preset |
| Regular | menos de 5,5 dB por debaixo do límite |
| Mala | de 5,5 dB a 7,5 dB por debaixo do límite |
| Ningunha | máis de 7,5 dB por debaixo do límite |

Ver [Como funciona o medidor de sinal](signal-meter) para a explicación completa.

A calidade do sinal mostra tamén as Estatísticas locais do teu nodo conectado, cando están dispoñibles. Estes rexistros inclúen o chan de ruído, os contadores de tráfico, os contadores de repetidores, o número de nodos en liña e o tempo de actividade. O gráfico do chan de ruído usa unha liña de referencia a trazos en −85 dBm para axudar a identificar un ambiente de RF saturado.

- **Pedir** — pide ao nodo conectado un informe de telemetría de Estatísticas locais novo
- **Borrar** — elimina os rexistros de Estatísticas locais dese nodo
- **Gardar** — exporta o historial visible de Estatísticas locais como CSV

## Métricas de enerxía

Telemetría de xestión da enerxía (necesita un sensor INA ou hardware compatible):

| Métrica | Descrición |
|--------|-------------|
| Tensión | Lectura de tensión por canal |
| Corrente | Consumo por canal, en miliamperios |

A pantalla de detalles do nodo mostra unha tarxeta por cada canal que informou datos, até oito, co nome que lle deches ao canal ou **Canal** *N*. Un canal que informou só de tensión ou só de corrente mostra só esa lectura. O botón do gráfico da fila **Métricas de enerxía** abre a pantalla de gráficos. Lista un chip por cada canal que informou datos, até oito, e representa o que escolles. Usa o campo de etiqueta debaixo dos chips para dar a un canal un nome propio, como Solar ou Batería. A aplicación non calcula unha potencia en vatios a partir da tensión e da corrente.

## Traza de ruta

A traza de ruta mostra o camiño que segue unha mensaxe pola malla:

1. Desde a sección **Telemetría** da pantalla de detalles do nodo, toca o botón de actualizar na fila **Traza de ruta**. Non podes trazar a ruta do teu propio nodo. A aplicación envía como máximo unha traza de ruta cada 10 segundos, a calquera nodo, e **Traza de ruta** no menú de mantemento da lista de nodos comparte esa espera.
2. A aplicación envía unha petición de traza de ruta ao nodo de destino. A petición di **Agardando resposta** no historial até que se resolve.
3. Os resultados mostran cada salto co seu SNR.

O anel do botón da traza de ruta mostra os segundos que faltan até que se permite a seguinte petición, e o **Traza de ruta** da lista de nodos di **Traza de ruta en** *N* **s** durante esa mesma espera.

### Ler os resultados da traza de ruta

Unha traza de ruta é unha ida e volta, así que cada resultado gardado leva un número de saltos en cada sentido, **Saltos de ida** e **Saltos de volta**, máis o tempo de **Ida e volta** en segundos. Un resultado marcado como **Directo** chegou ao destino sen repetidor no medio. Toca un resultado para ler a ruta trazada cara ao destino e a ruta trazada de volta a ti, co SNR de cada salto. Esa vista ofrece **Ver no mapa**, que debuxa o mesmo camiño, cunha liña continua para a ruta cara ao destino e unha liña a trazos para a ruta de volta a ti, sempre que os nodos de inicio e de destino compartiron unha posición.

Un repetidor que non se rexistrou a si mesmo na ruta aparece como **Salto descoñecido**, e un repetidor do que o teu nodo non ten rexistro aparece co seu ID de nodo, como `!a1b2c3d4`. Un salto cuxo nodo se escoitou por última vez por MQTT márcase como `(MQTT)`.

O historial garda tamén as trazas de ruta que esta aplicación non pediu:

- **Observada** marca unha resposta deste nodo a unha petición feita noutro lugar, como unha iniciada desde a propia pantalla do teu nodo. Ten os saltos contados pero non o tempo de ida e volta, e os seus puntos no gráfico son aros ocos.
- **Trazada por** *nodo* marca unha traza de ruta que ese nodo fixo ata o teu. Mostra a ruta de entrada co SNR de cada salto, pero non a ruta de volta, nin tempo de ida e volta, nin mapa, e queda fóra do gráfico.

Un resultado marcado como **Sen resposta** significa que o destino non respondeu en dous minutos, ou que a malla informou de que a petición non se puido entregar. O destino pode estar fóra de alcance, durmido, ou configurado para non responder. Agarda a que remate a espera de 10 segundos e proba de novo; se segue fallando, envía primeiro unha mensaxe directa para confirmar que o nodo é accesible.

Un resultado marcado como **Límite de peticións** significa que o teu nodo rexeitou a petición porque envía unha traza de ruta cada 10 segundos. Agarda a espera e proba de novo.

## Rexistro de posición

O botón do gráfico da fila **Posición** abre o historial de posicións do nodo: o seu rastro nun mapa, e unha lista de cada informe de posición coa latitude, a lonxitude, os satélites visibles, a altitude, a velocidade, o rumbo e a marca de tempo. Desde a barra superior podes:

- **Exportar GPX** para gardar o rastro como ficheiro GPX. Os informes sen fixación GPS quedan fóra.
- Gardar a lista como CSV.
- **Borrar** o rastro gardado, despois dunha confirmación. Non se pode desfacer.
- Pedir a un nodo remoto unha posición nova.

## Información de veciños

Mostra que nodos pode escoitar directamente un nodo dado, o que é útil para entender a topoloxía da malla. A fila **Información de veciños** aparece cando a lista de veciños dese nodo chegou á aplicación, ou mentres o módulo está activo no teu nodo conectado. O seu rexistro representa o número de veciños e o SNR medio de cada informe, e lista cada informe e cada petición que non recibiu resposta. Ver [Descubrimento da malla local](discovery#información-de-veciños) para activar o módulo.

## Métricas do host

Os nodos que executan MT_SW nun host Linux, como unha Raspberry Pi, informan da saúde do propio host — memoria libre, espazo libre en disco, as cargas medias de un, cinco e quince minutos, e canto tempo leva en funcionamento o host. A fila **Métricas do host** cótase sempre; o seu botón do gráfico aparece cando un nodo as informou.

## Métricas PAX

Un nodo que executa o módulo contador PAX informa de cantos dispositivos Wi-Fi e Bluetooth viu nas proximidades, como estimación do tamaño dunha multitude, e representa os dous recontos xunto ao seu total. A fila **Métricas PAX** cótase sempre; o seu botón do gráfico aparece cando un nodo as informou. Os recontos son de dispositivos, non de persoas.

## Temas relacionados

- [Nodos](nodes) — lista de nodos, filtrado e ordenación
- [Telemetría e sensores](telemetry-and-sensors) — sensores admitidos e configuración
- [Medidor de sinal](signal-meter) — como se calcula a calidade do sinal a partir do SNR e do RSSI
- [Descubrimento da malla local](discovery) — detalles da traza de ruta e información de veciños
- [Unidades e configuración rexional](units-and-locale) — formatos de visualización de temperatura, distancia e velocidade
