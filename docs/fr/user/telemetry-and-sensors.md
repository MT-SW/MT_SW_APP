---
title: Télémétrie et capteurs
parent: Guide de l'utilisateur
nav_order: 9
last_updated: 2026-11-15
description: Données des capteurs sur le mesh — capteurs d'environnement, de qualité de l'air et de puissance pris en charge, avec des guides de configuration et de consultation.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Télémétrie et capteurs

Les nœuds mesh peuvent collecter et partager des données de capteurs sur le réseau mesh. La télémétrie permet aux nœuds équipés de capteurs de diffuser des informations sur l'environnement, la puissance et l'état de l'appareil, visibles sur l'écran de détail du nœud et enregistrées dans le temps.

## Télémétrie de l'appareil

Tous les nœuds mesh signalent une télémétrie de base :

| Mesure | Description | Plage habituelle |
|--------|-------------|---------------|
| Niveau de batterie | Pourcentage de charge | 0–100 % |
| Tension | Tension de la batterie | 3,0–4,2 V (LiPo) |
| ChUtil | % du temps d'antenne local utilisé | 0–100 % |
| AirUtil | % de la dernière heure pendant laquelle ce nœud a émis | 0–100 % |
| Temps de fonctionnement | Secondes depuis le dernier démarrage | Variable |

## Capteurs d'environnement

Capteurs environnementaux pris en charge :

### Température et humidité

| Capteur | Température | Humidité | Pression | Remarques |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Recommandé, tout-en-un |
| BME680 | ✓ | ✓ | ✓ | Ajoute la résistance au gaz / IAQ |
| SHT31 | ✓ | ✓ | — | Haute précision |
| MCP9808 | ✓ | — | — | Température de précision |
| LPS22 | — | — | ✓ | Pression uniquement |

### Qualité de l'air

| Capteur | Mesure | Remarques |
|--------|--------|-------|
| BME680 | Résistance au gaz / IAQ | Composés organiques volatils |
| PMSA003I | PM1.0, PM2.5, PM10 | Voir [Mesures de qualité de l'air](#mesures-de-qualité-de-lair) |
| SEN55 | PM, COV, NOx, Température, Humidité | Multi-capteur. Ses indices COV et NOx apparaissent sous forme de cartes et de séries de graphique |
| SEN6x | PM, CO₂, Température, Humidité | Son registre d'état est toujours exporté ; lorsqu'il signale une panne (ventilateur, RH&T, gaz, CO₂, HCHO ou PM), les noms des pannes apparaissent sous forme de carte État du capteur et sur chaque entrée du journal de qualité de l'air |

### Sol

| Mesure | Unité | Remarques |
|--------|------|-----------|
| Température du sol | °C / °F | Signalée avec l'humidité du sol par les sondes de sol |
| Humidité du sol | % | Teneur volumique en eau |

Les deux apparaissent sous forme de cartes d'information sur l'écran de détail du nœud, à côté des autres relevés d'environnement.

La chimie des sondes de sol et des sondes de qualité de l'eau (pH, conductivité, salinité, NPK, oxygène dissous, ORP, turbidité, nitrate, ammonium, demande en oxygène, irradiance solaire) apparaît sous forme d'une rangée de cartes d'information **Sol et eau** sur l'écran de détail du nœud, dès qu'un nœud en signale une partie, et elle est incluse dans l'export de la base de données des nœuds. Elle n'a ni graphique ni écran de journal, et la rangée n'a pas de bouton de demande.

### Lumière et UV

| Capteur | Mesure |
|--------|--------|
| OPT3001 | Lumière ambiante (lux) |
| VEML7700 | Lumière ambiante (lux) |
| LTR390 | Indice UV |

### Météo et autres relevés

| Mesure | Unité | Où elle apparaît |
|--------|------|------------------|
| Vitesse du vent | km/h ou mph | Carte et graphique. Les capteurs transmettent des mètres par seconde ; l'application convertit selon votre réglage d'unité, et le graphique utilise la même unité que la carte |
| Direction du vent, rafale et minimum | degrés, km/h ou mph | Listées avec chaque relevé sur l'écran des mesures d'environnement ; non représentées sur un graphique |
| Pluie, dernière heure et dernières 24 heures | mm ou in | Listées avec chaque relevé sur l'écran des mesures d'environnement ; non représentées sur un graphique |
| Foudre, impacts dans la dernière heure et distance de l'orage | nombre, km ou mi | Carte et listées avec chaque relevé sur l'écran des mesures d'environnement ; non représentées sur un graphique. Provenant d'un détecteur AS3935. La distance de l'orage est toujours en km ou mi, car le détecteur résout des kilomètres entiers |
| Rayonnement | µR/h | Carte et graphique |
| Poids | kg ou lb | Carte uniquement — cellules de charge, comme une balance de ruche |
| Distance | mm ou in | Carte uniquement — niveau d'eau, depuis un capteur de distance |
| Point de rosée | °C ou °F | Carte uniquement — calculé à partir de la température et de l'humidité |
| Température 1-Wire | °C ou °F | Carte et graphique, jusqu'à huit sondes de type DS18B20 |
| Tension ADC | V | Carte et graphique, jusqu'à huit canaux analogiques bruts |

## Mesures de puissance

Les nœuds dotés de capteurs de puissance de la série INA peuvent signaler :

| Mesure | Description |
|--------|-------------|
| Tension | Lecture de tension par canal |
| Courant | Consommation de courant par canal, en mA |

L'écran de détail du nœud affiche des cartes en lecture seule pour chaque canal ayant transmis des données, jusqu'à huit. Utilisez le bouton graphique de la rangée **Mesures de puissance** pour ouvrir l'écran du graphique, qui affiche une puce pour chaque canal ayant transmis des données — jusqu'à huit — et trace celui que vous sélectionnez. Renommez un canal ici, dans le champ d'étiquette sous les puces, par exemple Solaire ou Batterie. Il n'y a pas de relevé de puissance en watts séparé ; l'application trace la tension et le courant, et ne calcule pas la puissance à partir de ceux-ci.

Utile pour surveiller la charge solaire ou l'état de la batterie des nœuds isolés.

## Configurer la télémétrie

1. Allez dans **Paramètres → Configuration des modules → Télémétrie**.
2. Chaque groupe de mesures a son propre interrupteur d'activation et son propre intervalle :
   - **Mesures de l'appareil** — batterie, tension, temps de fonctionnement, ChUtil et AirUtil. Son interrupteur, **Diffuser les mesures de l'appareil**, n'apparaît que sur le micrologiciel 2.7.13 et plus récent. Désactivé, le nœud cesse de diffuser ces mesures au mesh mais continue de les envoyer à l'application connectée ; sur un micrologiciel plus ancien, vous pouvez changer l'intervalle mais pas arrêter la diffusion
   - **Mesures d'environnement** — température, humidité, pression et autres relevés de capteurs
   - **Mesures de qualité de l'air** — relevés de particules et de CO₂
   - **Mesures de puissance** — relevés de tension et de courant par canal

   L'environnement a un interrupteur supplémentaire, **Afficher sur l'écran de l'appareil**, pour afficher ses relevés sur l'écran du nœud,
   et **Afficher en Fahrenheit** pour afficher ses températures en Fahrenheit.
   La puissance dispose de **Écran de puissance** dans le même but.

### Choisir un intervalle

Ce sont des valeurs indicatives, pas des calendriers stricts. Sur un mesh encombré, le micrologiciel ralentit automatiquement vers des intervalles plus longs
selon le nombre de nœuds en ligne, donc vous n'avez pas besoin de les régler à la main selon la taille du mesh.
Allongez-les délibérément seulement pour économiser la batterie.


## Mesures de qualité de l'air

Les nœuds dotés de capteurs de particules ou de CO₂ signalent des données de qualité de l'air :

| Mesure | Unité | Description |
|--------|------|-------------|
| PM1.0 | µg/m³ | Particules ultrafines |
| PM2.5 | µg/m³ | Particules fines |
| PM10 | µg/m³ | Particules grossières |
| Indice COV | 1–500 | Composés organiques volatils, issus d'un Sensirion SGP40, SGP41 ou SEN5x |
| Indice NOx | 1–500 | Oxydes d'azote, issus d'un Sensirion SGP41 ou SEN5x |
| CO₂ | ppm | Concentration de dioxyde de carbone |

Les capteurs de CO₂ comme le SCD4x signalent aussi leur propre température et humidité, qui apparaissent à côté des relevés ci-dessus. À partir de l'historique PM2.5, l'application calcule en plus une valeur **IQA EPA NowCast**.

Le relevé de CO₂ est coloré selon la gravité (Bon → Renfermé → Mauvais → Dangereux → Évacuer). Voir [Métriques du nœud — Qualité de l'air](node-metrics#métriques-de-qualité-de-lair) pour les seuils exacts en ppm, les couleurs et le détail de l'IQA.

Les données de qualité de l'air peuvent être consultées sous forme de cartes d'information sur l'écran de détail du nœud, tracées dans le temps et exportées en CSV.

## Consulter la télémétrie

1. Allez dans **Nœuds** et sélectionnez un nœud.
2. La section **Télémétrie** affiche une ligne pour chaque type de mesure — Appareil, Environnement, Qualité de l'air, Puissance, Hôte, PAX et les autres — que ce nœud ait ou non transmis cette mesure. Une ligne se remplit de relevés et affiche un bouton graphique une fois que ce nœud a envoyé ce type de télémétrie. Une ligne vide signifie que rien n'est arrivé, et non que le capteur est absent. **Sol et eau** fait exception : sa ligne n'apparaît qu'après que le nœud a signalé des relevés de sol ou d'eau.
3. Utilisez le bouton graphique d'une ligne pour ouvrir l'historique de cette mesure, où vous pouvez choisir une période. Les écrans Appareil, Environnement, Qualité de l'air, Puissance, Qualité du signal et Position exportent aussi leurs relevés en CSV.

![Écran de détail du nœud avec le menu d'actions du graphique de télémétrie ouvert](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Dépannage

- **Aucune donnée d'environnement affichée ?** Le nœud distant a besoin d'un capteur physique raccordé (par ex. un BME280 sur I2C). La télémétrie de l'appareil (batterie, temps de fonctionnement) est toujours disponible, mais les mesures d'environnement nécessitent du matériel.
- **Relevés figés ?** Vérifiez l'intervalle de transmission — des intervalles très longs (7200 s et plus) signifient que les données ne se mettent à jour que rarement. Vérifiez aussi que le nœud distant est toujours en ligne.
- **Conflit de capteurs sur le bus I2C ?** Certains capteurs partagent les mêmes adresses I2C. Si vous avez plusieurs capteurs sur le même bus, vérifiez les conflits d'adresses dans la sortie de débogage série du nœud.

## Sujets connexes

- [Métriques du nœud](node-metrics) — consulter la télémétrie sur l'écran de détail du nœud
- [Paramètres — Modules et administration](settings-module-admin) — configuration du module de télémétrie
- [Unités et paramètres régionaux](units-and-locale) — unités d'affichage de la température et de la pression
