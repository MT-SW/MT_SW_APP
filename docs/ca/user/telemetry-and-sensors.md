---
title: Telemetria i sensors
parent: Guia d'usuari
nav_order: 9
last_updated: 2026-11-15
description: Dades dels sensors a la malla — sensors d'entorn, qualitat de l'aire i energia compatibles, i guies de configuració i visualització.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetria i sensors

Els nodes de la xarxa mesh poden recollir i compartir dades de sensors per la xarxa. La telemetria permet que els nodes amb sensors emetin informació ambiental, d'energia i de salut del dispositiu, visible a la pantalla de detall del node i registrada al llarg del temps.

## Telemetria del dispositiu

Tots els nodes de la xarxa mesh informen de la telemetria bàsica del dispositiu:

| Mètrica | Descripció | Rang habitual |
|--------|-------------|---------------|
| Nivell de bateria | Percentatge de càrrega | 0–100 % |
| Tensió | Tensió de la bateria | 3,0–4,2 V (LiPo) |
| ChUtil | % de temps d'emissió local en ús | 0–100 % |
| AirUtil | % de l'última hora que el node ha passat transmetent | 0–100 % |
| Temps en funcionament | Segons des de l'últim arrencada | Variable |

## Sensors ambientals

Sensors ambientals compatibles:

### Temperatura i humitat

| Sensor | Temperatura | Humitat | Pressió | Observacions |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Recomanat, tot en un |
| BME680 | ✓ | ✓ | ✓ | Afegeix la resistència del gas / IAQ |
| SHT31 | ✓ | ✓ | — | Alta precisió |
| MCP9808 | ✓ | — | — | Temperatura de precisió |
| LPS22 | — | — | ✓ | Només pressió |

### Qualitat de l'aire

| Sensor | Mètrica | Observacions |
|--------|--------|-------|
| BME680 | Resistència del gas / IAQ | Compostos orgànics volàtils |
| PMSA003I | PM1.0, PM2.5, PM10 | Vegeu [Mètriques de qualitat de l'aire](#mètriques-de-qualitat-de-laire) |
| SEN55 | PM, VOC, NOx, temperatura, humitat | Multisensor. Els seus índexs VOC i NOx es mostren com a targetes i sèries de gràfic |
| SEN6x | PM, CO₂, temperatura, humitat | El seu registre d'estat s'exporta sempre; quan informa d'una fallada (ventilador, RH&T, gas, CO₂, HCHO o PM), els noms de les fallades apareixen com una targeta d'Estat del sensor i a cada entrada del registre de Qualitat de l'aire |

### Sòl

| Mètrica | Unitat | Observacions |
|--------|------|-------|
| Temperatura del sòl | °C / °F | Informada juntament amb la humitat del sòl per les sondes de sòl |
| Humitat del sòl | % | Contingut volumètric d'aigua |

Totes dues apareixen com a targetes d'informació a la pantalla de detall del node, al costat de les altres lectures d'entorn.

La química de les sondes de sòl i de les sondes d'aigua (pH, conductivitat, salinitat, NPK, oxigen dissolt, ORP, turbidesa, nitrat, amoni, demanda d'oxigen, irradiància solar) apareix com a fila **Sòl i aigua** de targetes d'informació a la pantalla de detall del node, en el moment en què un node n'informa, i s'inclou a l'exportació de la base de dades de nodes. No té pantalla de gràfic ni de registre, i la fila no té botó de sol·licitud.

### Llum i UV

| Sensor | Mètrica |
|--------|--------|
| OPT3001 | Llum ambiental (lux) |
| VEML7700 | Llum ambiental (lux) |
| LTR390 | Índex UV |

### Meteorologia i altres lectures

| Mètrica | Unitat | On apareix |
|--------|--------|------------------|
| Velocitat del vent | km/h o mph | Targeta i gràfic. Els sensors informen en metres per segon; l'aplicació ho converteix segons el vostre paràmetre d'unitats, i el gràfic usa la mateixa unitat que la targeta |
| Direcció del vent, ràfega i calma | graus, km/h o mph | Llistat amb cada lectura a la pantalla de Mètriques de l'entorn; no es dibuixa en gràfic |
| Pluja, última hora i últimes 24 hores | mm o in | Llistat amb cada lectura a la pantalla de Mètriques de l'entorn; no es dibuixa en gràfic |
| Llamp, impactes a l'última hora i distància de la tempesta | recompte, km o mi | Targeta i llistat amb cada lectura a la pantalla de Mètriques de l'entorn; no es dibuixa en gràfic. Des d'un detector AS3935. La distància de la tempesta és sempre en km o mi, ja que el detector resol quilòmetres sencers |
| Radiació | µR/h | Targeta i gràfic |
| Pes | kg o lb | Només targeta — cèl·lules de càrrega, com una bàscula de rusc |
| Distància | mm o in | Només targeta — nivell d'aigua, des d'un sensor de distància |
| Punt de rosada | °C o °F | Només targeta — calculat a partir de la temperatura i la humitat |
| Temperatura 1-Wire | °C o °F | Targeta i gràfic, fins a vuit sondes d'estil DS18B20 |
| Tensió ADC | V | Targeta i gràfic, fins a vuit canals analògics en brut |

## Mètriques d'energia

Els nodes amb sensors d'energia de la sèrie INA poden informar de:

| Mètrica | Descripció |
|--------|-------------|
| Tensió | Lectura de tensió per canal |
| Corrent | Consum de corrent per canal, en mA |

La pantalla de detall del node mostra targetes de només lectura per a cada canal que ha informat dades, fins a vuit. Useu el botó de gràfic de la fila **Mètriques d'energia** per obrir la pantalla de gràfics, que llista un xip per a cada canal que ha informat dades — fins a vuit — i dibuixa el que seleccioneu. Canvieu-li el nom allà, al camp d'etiqueta sota els xips, per a alguna cosa com Solar o Bateria. No hi ha cap lectura de watts a part; l'aplicació dibuixa la tensió i el corrent, i no en calcula la potència.

Útil per supervisar la càrrega solar o la salut de la bateria en nodes remots.

## Configurar la telemetria

1. Aneu a **Configuració → Configuració dels mòduls → Telemetria**.
2. Cada grup de mètriques té el seu propi interruptor d'activació i el seu propi interval:
   - **Mètriques del dispositiu** — bateria, tensió, temps en funcionament, ChUtil i AirUtil. El seu interruptor, **Difon les mètriques del dispositiu**, només apareix al firmware 2.7.13 i posteriors. Desactivat, el node deixa de difondre aquestes mètriques a la xarxa però les continua enviant a l'aplicació connectada; en un firmware anterior podeu canviar l'interval però no aturar la difusió
   - **Mètriques de l'entorn** — temperatura, humitat, pressió i les altres lectures dels sensors
   - **Mètriques de qualitat de l'aire** — lectures de partícules i de CO₂
   - **Mètriques d'energia** — les lectures de tensió i corrent per canal

   L'entorn té un interruptor addicional, **Mostra a la pantalla del dispositiu**, per mostrar les seves lectures a la pantalla del propi node, i **Mostra en Fahrenheit** per mostrar-hi les temperatures en Fahrenheit. L'energia té **Pantalla d'energia** amb el mateix objectiu.

### Triar un interval

Són valors nominals, no horaris fixos. En una xarxa congestionada el firmware augmenta automàticament els intervals segons quants nodes hi ha en línia, de manera que no cal ajustar-los a mà segons la mida de la xarxa. Allargueu-los de manera deliberada només per estalviar bateria.


## Mètriques de qualitat de l'aire

Els nodes amb sensors de partícules o de CO₂ informen de dades de qualitat de l'aire:

| Mètrica | Unitat | Descripció |
|--------|------|-------------|
| PM1.0 | µg/m³ | Partícules ultrafines |
| PM2.5 | µg/m³ | Partícules fines |
| PM10 | µg/m³ | Partícules gruixudes |
| Índex VOC | 1–500 | Compostos orgànics volàtils, d'un Sensirion SGP40, SGP41 o SEN5x |
| Índex NOx | 1–500 | Òxids de nitrogen, d'un Sensirion SGP41 o SEN5x |
| CO₂ | ppm | Concentració de diòxid de carboni |

Els sensors de CO₂ com el SCD4x també informen de la seva pròpia temperatura i humitat, que apareixen al costat de les lectures anteriors. A partir de l'historial de PM2.5 l'aplicació deriva a més un valor d'**AQI NowCast de l'EPA**.

La lectura de CO₂ té un codi de colors segons la gravetat (Bo → Carregat → Dolent → Insalubre → Evacuar). Vegeu [Mètriques del node — Qualitat de l'aire](node-metrics#mètriques-de-qualitat-de-laire) per als rangs exactes de ppm, els colors i el detall de l'AQI.

Les dades de qualitat de l'aire es poden veure com a targetes d'informació a la pantalla de detall del node, dibuixar-les al llarg del temps i exportar-les en CSV.

## Veure la telemetria

1. Aneu a **Nodes** i seleccioneu un node.
2. La secció **Telemetria** llista una fila per a cada tipus de mètrica — Dispositiu, Entorn, Qualitat de l'aire, Energia, Amfitrió, PAX, i la resta — hagi informat o no aquest node d'aquella mètrica. Una fila s'omple amb lectures, i afegeix un botó de gràfic, quan aquell node ha enviat aquell tipus de telemetria. Una fila buida vol dir que no ha arribat res, no que el sensor falti. **Sòl i aigua** n'és l'excepció: la seva fila només apareix quan el node informa de lectures de sòl o d'aigua.
3. Useu el botó de gràfic d'una fila per obrir l'historial d'aquella mètrica, on podeu triar un interval de temps. Les pantalles de Dispositiu, Entorn, Qualitat de l'aire, Energia, Qualitat del senyal i Posició també exporten les seves lectures en CSV.

![Pantalla de detall del node amb el menú d'accions dels gràfics de telemetria obert](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Resolució de problemes

- **No es mostren dades d'entorn?** El node remot necessita un sensor físic connectat (per exemple un BME280 per I2C). La telemetria del dispositiu (bateria, temps en funcionament) sempre està disponible, però les mètriques d'entorn requereixen maquinari.
- **Lectures antigues?** Comproveu l'interval d'informe — els intervals molt llargs (7200 s o més) volen dir que les dades s'actualitzen poc sovint. Verifiqueu també que el node remot continua en línia.
- **Conflicte de sensors al bus I2C?** Alguns sensors comparteixen adreces I2C. Si teniu diversos sensors al mateix bus, busqueu col·lisions d'adreces a la sortida de depuració sèrie del node.

## Temes relacionats

- [Mètriques del node](node-metrics) — veure les dades de telemetria a la pantalla de detall del node
- [Configuració — Mòduls i administració](settings-module-admin) — configuració del mòdul de telemetria
- [Unitats i configuració regional](units-and-locale) — unitats de visualització de temperatura i pressió
