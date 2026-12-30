---
title: Métriques des nœuds
parent: Guide de l'utilisateur
nav_order: 5
last_updated: 2026-12-26
description: Tableaux de bord de télémétrie pour chaque nœud du mesh — santé de l'appareil, capteurs d'environnement, qualité de l'air, qualité du signal, énergie, traceroute et historique de position.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Métriques des nœuds

L'écran de détails d'un nœud fournit une télémétrie et des métriques complètes pour chaque nœud de votre mesh.

## Consulter les métriques

1. Allez dans **Nœuds**.
2. Appuyez sur le nœud que vous voulez examiner.
3. Faites défiler jusqu'à la section **Télémétrie** et trouvez la catégorie souhaitée — **Qualité du signal**, **Métriques de l'appareil**, **Métriques d'environnement**, **Métriques de qualité de l'air**, **Métriques d'énergie**, **Position**, et les autres.
4. Appuyez sur le bouton d'actualisation d'une ligne pour demander au nœud une nouvelle mesure. Le bouton graphique à côté ouvre l'historique de cette catégorie, et n'apparaît que lorsque le nœud a transmis ce type de télémétrie.

![Détails du nœud — appareil local](../../assets/screenshots/nodes_detail_local.png)

La ligne **Position** se déploie pour afficher les données de localisation des nœuds qui partagent leur GPS :

![Contenu de position en ligne](../../assets/screenshots/nodes_position.png)

> ℹ️ **Remarque :** Les métriques ne sont disponibles que lorsqu'elles ont été transmises par le nœud distant. Les métriques se mettent à jour aux intervalles configurés dans les réglages de télémétrie de chaque nœud.

## Métriques de l'appareil

Informations de fonctionnement de base transmises par chaque nœud :

| Métrique | Description |
|--------|-------------|
| Niveau de batterie | Pourcentage de batterie actuel |
| Tension | Lecture de la tension de la batterie |
| ChUtil | Pourcentage du temps d'émission local utilisé |
| AirUtil | Pourcentage de la dernière heure pendant laquelle ce nœud a émis |
| Durée de fonctionnement | Temps écoulé depuis le dernier redémarrage |

Les métriques de l'appareil n'ont pas de cartes sur l'écran de détails du nœud. Utilisez le bouton graphique de sa ligne pour ouvrir l'écran des métriques de l'appareil, où le niveau de batterie, la tension, ChUtil et AirUtil sont tracés dans le temps, et chaque mesure — durée de fonctionnement incluse — est listée avec son horodatage en dessous. Choisissez une période en haut de l'écran, et utilisez l'icône d'enregistrement dans la barre d'application pour exporter l'historique visible au format CSV.

Les graphiques, listes et exports de télémétrie couvrent les 10 000 dernières mesures que le journal des paquets conserve pour un nœud. Au-delà, **Tout** l'indique sous les intervalles de temps.

> 💡 **Astuce :** Lorsqu'une catégorie affiche des cartes (Environnement, Qualité de l'air et Énergie), maintenez une carte appuyée pour copier sa valeur dans le presse-papiers. Sur un écran de graphique, pincez pour zoomer sur l'axe du temps. Une coupure dans une ligne signifie que le nœud est resté silencieux plus longtemps que d'habitude, et un point est une mesure isolée entre deux coupures.

## Métriques d'environnement

Données des capteurs d'environnement (nécessite un matériel compatible) :

| Métrique | Exemples de capteurs |
|--------|-----------------|
| Température | BME280, BME680, SHT31 |
| Humidité | BME280, BME680, SHT31 |
| Pression atmosphérique | BME280, BMP280 |
| Résistance au gaz | BME680 |
| IAQ (qualité de l'air) | BME680 |

Les mesures environnementales sont représentées dans le temps, un graphique par unité, empilés : la température, l'humidité, la pression et chaque autre valeur transmise par le nœud ont chacune leur graphique, avec l'unité sur l'axe Y. L'humidité et l'humidité du sol vont de 0 à 100 %. Une unité sans données n'a pas de graphique. La résistance au gaz est exprimée en kΩ et est désactivée tant que le nœud transmet l'IAQ, qui en est dérivé. Touchez sa puce pour l'afficher.

L'indice **IAQ (qualité de l'air intérieur)** du BME680 est une valeur unique de 0 à 500+ dérivée de la résistance au gaz, affichée sur une échelle de sept niveaux. Chaque niveau a une couleur et un libellé :

| IAQ | Libellé |
|-----|-------|
| 0–50 | Excellent |
| 51–100 | Bon |
| 101–150 | Légèrement pollué |
| 151–200 | Modérément pollué |
| 201–250 | Fortement pollué |
| 251–350 | Gravement pollué |
| 351 et plus | Extrêmement pollué |

Le graphique IAQ colore ces bandes derrière la courbe.

Sur l'écran de détails d'un nœud, la tuile **IAQ** est en tête des mesures d'environnement. Elle affiche la valeur avec son libellé de niveau, par exemple **120 (Légèrement pollué)**, dans la couleur du niveau, avec une barre dégradée qui indique où la valeur se situe sur l'échelle. Appuyez dessus pour ouvrir la légende.

![Légende IAQ listant les sept niveaux avec leurs couleurs](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Astuce :** Les métriques d'environnement nécessitent un capteur connecté au nœud distant. Tous les nœuds ne transmettent pas de données d'environnement. Voir [Télémétrie et capteurs](telemetry-and-sensors) pour la liste complète des capteurs pris en charge.

## Métriques de qualité de l'air

La qualité de l'air est une vue de métriques dédiée aux nœuds équipés d'un capteur de particules, d'indice de gaz ou de CO₂. Elle est **séparée de la mesure IAQ du BME680** listée sous Métriques d'environnement — l'IAQ est un indice unique dérivé de la résistance au gaz, tandis que la vue Qualité de l'air trace les mesures de particules, de COV, de NOx et de CO₂.

Les indices viennent en premier, puis le CO₂, puis les mesures brutes de particules : AQI, indice COV, indice NOx, CO₂, PM2.5, PM1.0, PM10.

| Métrique | Unité | Description |
|--------|------|-------------|
| AQI | indice EPA | AQI **NowCast** de l'EPA calculé à partir de l'historique récent de PM2.5 du nœud, avec un libellé de gravité en couleur et une barre dégradée. Les mesures sont moyennées par heure d'horloge, comme le fait l'EPA, et l'AQI s'affiche tant que 2 des 3 dernières heures d'horloge ont une mesure. |
| Indice COV | 1–500 | Indice COV Sensirion (SGP40, SGP41, SEN5x) : **Normal** jusqu'à 100, **Modéré** jusqu'à 250, **Élevé** jusqu'à 400, **Très élevé** au-delà, avec une barre dégradée |
| Indice NOx | 1–500 | Indice NOx Sensirion (SGP41, SEN5x) : **Normal** jusqu'à 20, **Modéré** jusqu'à 150, **Élevé** jusqu'à 300, **Très élevé** au-delà, avec une barre dégradée |
| CO₂ | ppm | Concentration de dioxyde de carbone |
| PM2.5 | µg/m³ | Particules jusqu'à 2,5 microns |
| PM1.0 | µg/m³ | Particules jusqu'à 1,0 micron |
| PM10 | µg/m³ | Particules jusqu'à 10 microns |
| Température CO₂ | °C / °F | Température transmise par le capteur de CO₂ lui-même (par exemple SCD4x) |
| Humidité CO₂ | % | Humidité relative transmise par le capteur de CO₂ |

Les mesures de CO₂ sont colorées selon leur gravité, pour lire la qualité de l'air d'un coup d'œil. Le mode sombre utilise des teintes plus claires des mêmes couleurs :

| Niveau | Plage de CO₂ (ppm) | Couleur |
|------|-----------------|-------|
| Bon | < 1000 | Vert |
| Confiné | < 2000 | Ambre |
| Mauvais | < 5000 | Orange |
| Dangereux | < 30000 | Rouge |
| Évacuer | ≥ 30000 | Rouge foncé |

![Mesures de qualité de l'air avec gravité du CO₂ codée par couleur](../../assets/screenshots/node-metrics_air_quality.png)

La ligne **Métriques de qualité de l'air** est toujours listée sur l'écran de détails du nœud ; son bouton graphique apparaît dès que le nœud a transmis de la télémétrie de qualité de l'air. Depuis la vue Qualité de l'air, vous pouvez :

- Choisir une **période** pour les graphiques. Les mesures de particules partagent un axe commun, mis à l'échelle pour que les valeurs nulles restent visibles, et le CO₂ a son propre axe à droite pour ne pas aplatir les autres.
- Filtrez avec les **puces de mesures** : seules les mesures ayant des données sont affichées. Lorsque le journal contient un AQI, le graphique commence sur les indices et le CO₂, et les mesures de particules restent hors du graphique et des entrées du journal qui ont un AQI. Lorsque l'AQI, le COV, les NOx ou le CO₂ sont seuls sur le graphique, leurs bandes de gravité colorent l'arrière-plan. Une puce activée ou désactivée le reste à la prochaine ouverture de la vue ; les puces de légende du graphique Environnement fonctionnent de la même façon.
- Appuyer sur la tuile **AQI**, **Indice COV** ou **Indice NOx** de l'écran de détails du nœud pour ouvrir sa légende.
- **Actualiser / demander** la dernière télémétrie de qualité de l'air.
- **Exporter en CSV** pour une analyse dans un tableur.

Voir [Télémétrie et capteurs](telemetry-and-sensors) pour le matériel de qualité de l'air pris en charge.

## Qualité du signal

Informations sur la qualité du signal radio :

| Métrique | Description |
|--------|-------------|
| SNR | Rapport signal sur bruit (plus il est élevé, mieux c'est) |
| RSSI | Indicateur de puissance du signal reçu (plus il est proche de 0, mieux c'est) |
| Bruit de fond | Bruit RF ambiant local en dBm (plus il est négatif, plus c'est calme) |

### Référence de qualité du signal

La qualité du signal est notée à partir du **SNR par rapport au seuil de démodulation du préréglage de modem LoRa actif**, et non à partir de seuils fixes — un même SNR n'a pas le même sens selon le préréglage (par exemple, −16 dB est noté Bon sur Long Fast mais Aucun sur Short Fast). Lorsque le RSSI et une mesure de bruit de fond sont tous deux disponibles, l'application note aussi leur différence par rapport à la limite du préréglage et retient la note la plus mauvaise. Sinon, le RSSI n'est qu'un affichage. Dans le tableau, *limite* désigne la limite SNR du préréglage.

| Qualité | Critères |
|---------|----------|
| Bon | SNR au-dessus de la limite du préréglage |
| Moyen | moins de 5,5 dB sous la limite |
| Mauvais | de 5,5 dB à 7,5 dB sous la limite |
| Aucun | plus de 7,5 dB sous la limite |

Voir [Comprendre le mesureur de signal](signal-meter) pour l'explication complète.

Les statistiques locales de votre nœud connecté sont aussi affichées dans la Qualité du signal lorsqu'elles sont disponibles. Ces journaux comprennent le bruit de fond, les compteurs de trafic, les compteurs de relais, le nombre de nœuds en ligne et la durée de fonctionnement. Le graphique du bruit de fond utilise une ligne de référence en tirets à −85 dBm pour repérer un environnement RF encombré. Lorsque le SNR est représenté, des lignes annotées indiquent où commencent les notes Bon, Moyen et Mauvais pour votre préréglage LoRa.

- **Demander** — demander au nœud connecté un nouveau rapport de télémétrie de statistiques locales
- **Effacer** — supprimer les journaux de statistiques locales de ce nœud
- **Enregistrer** — exporter l'historique visible des statistiques locales au format CSV

## Métriques d'énergie

Télémétrie de gestion de l'énergie (nécessite un capteur INA ou un matériel compatible) :

| Métrique | Description |
|--------|-------------|
| Tension | Lecture de tension par canal |
| Courant | Consommation par canal, en milliampères |

L'écran de détails du nœud affiche une carte pour chaque canal ayant transmis des données, jusqu'à huit, sous le nom que vous avez donné au canal ou **Canal** *N*. Un canal qui n'a transmis que la tension ou que le courant n'affiche que cette lecture. Le bouton graphique de la ligne **Métriques d'énergie** ouvre l'écran des graphiques. Il liste une puce pour chaque canal ayant transmis des données, jusqu'à huit, et trace celui que vous sélectionnez. Utilisez le champ de libellé sous les puces pour donner un nom à un canal, par exemple Solaire ou Batterie. L'application ne calcule pas de puissance en watts à partir de la tension et du courant.

## Traceroute

Le traceroute montre le chemin qu'emprunte un message dans le mesh :

1. Depuis la section **Télémétrie** de l'écran de détails du nœud, appuyez sur le bouton d'actualisation de la ligne **Traceroute**. Vous ne pouvez pas faire de traceroute vers votre propre nœud. L'application envoie au plus un traceroute toutes les 10 secondes, vers n'importe quel nœud, et **Tracer la route** dans le menu d'appui prolongé de la liste des nœuds partage ce même délai.
2. L'application envoie une demande de traceroute au nœud cible. La demande affiche **En attente de réponse** dans l'historique jusqu'à son aboutissement.
3. Les résultats affichent chaque saut avec son SNR.

L'anneau du bouton de traceroute indique le nombre de secondes restantes avant que la prochaine demande ne soit autorisée, et **Tracer la route** de la liste des nœuds affiche **Tracer la route dans** *N* **s** pendant la même attente.

### Lire les résultats de traceroute

Un traceroute est un aller-retour, donc chaque résultat enregistré porte un nombre de sauts dans chaque sens, **Sauts aller** et **Sauts retour**, plus le temps **Aller-retour** en secondes. Un résultat marqué **Direct** a atteint la cible sans relais intermédiaire. Appuyez sur un résultat pour lire la route tracée vers la destination et la route tracée en retour vers vous, avec le SNR de chaque saut. Cette vue propose **Voir sur la carte**, qui dessine le même chemin avec la route vers la destination en trait plein et la route de retour vers vous en pointillés, dès que les nœuds de départ et de destination ont tous deux partagé une position.

Un relais qui ne s'est pas enregistré dans la route apparaît comme **Saut inconnu**, et un relais dont votre nœud n'a aucune trace apparaît avec son identifiant de nœud, par exemple `!a1b2c3d4`. Un saut dont le nœud a été entendu en dernier via MQTT est marqué `(MQTT)`.

L'historique conserve aussi les traceroutes que cette application n'a pas demandés :

- **Observé** marque une réponse de ce nœud à une demande faite ailleurs, par exemple lancée depuis l'écran de votre propre nœud. Il a des nombres de sauts mais pas de temps aller-retour, et ses points sur le graphique sont des anneaux vides.
- **Tracé par** *nœud* marque un traceroute que ce nœud a fait vers le vôtre. Il montre la route entrante avec le SNR de chaque saut, mais pas de route de retour, pas de temps aller-retour, pas de carte, et il reste hors du graphique.

Un résultat marqué **Aucune réponse** signifie que la cible n'a pas répondu dans les deux minutes, ou que le mesh a signalé que la demande n'a pas pu être livrée. La cible est peut-être hors de portée, endormie ou configurée pour ne pas répondre. Attendez la fin du délai de 10 secondes et réessayez ; si l'échec persiste, envoyez d'abord un message direct pour confirmer que le nœud est joignable.

Un résultat marqué **Limité en débit** signifie que votre nœud a refusé la demande, car il n'envoie qu'un traceroute toutes les 10 secondes. Attendez la fin du délai et réessayez.

## Journal de position

Le bouton graphique de la ligne **Position** ouvre l'historique de position du nœud : sa trace sur une carte, et une liste de chaque rapport de position avec la latitude, la longitude, les satellites en vue, l'altitude, la vitesse, le cap et l'horodatage. Depuis la barre d'application, vous pouvez :

- **Exporter GPX** pour enregistrer la trace dans un fichier GPX. Les rapports sans fix GPS sont exclus.
- Enregistrer la liste au format CSV.
- **Effacer** la trace enregistrée, après confirmation. Cette action est irréversible.
- Demander à un nœud distant une nouvelle position.

## Informations de voisins

Indique quels nœuds un nœud donné peut entendre directement, utile pour comprendre la topologie du mesh. La ligne **Informations de voisins** apparaît dès que la liste de voisins de ce nœud est parvenue à l'application, ou pendant que le module est activé sur votre nœud connecté. Son journal trace le nombre de voisins et le SNR moyen de chaque rapport, et liste chaque rapport ainsi que chaque demande restée sans réponse. Voir [Découverte locale du mesh](discovery#informations-de-voisins) pour activer le module.

## Métriques de l'hôte

Les nœuds qui exécutent MT_SW sur un hôte Linux, comme un Raspberry Pi, transmettent l'état de santé de l'hôte : mémoire libre, espace disque libre, charges moyennes sur une, cinq et quinze minutes, et durée de fonctionnement. Une barre de charge est pleine à une charge de 1,00. La ligne **Métriques de l'hôte** est toujours listée ; son bouton de graphique apparaît dès qu'un nœud les a transmises.

## Métriques PAX

Un nœud qui exécute le module compteur PAX indique combien d'appareils Wi-Fi et Bluetooth il a vus à proximité, sous forme d'estimation de la taille d'une foule, et trace les deux comptes avec leur total. La ligne **Métriques PAX** est toujours listée ; son bouton graphique apparaît dès qu'un nœud les a transmises. Les comptes concernent des appareils, pas des personnes.

## Sujets connexes

- [Nœuds](nodes) — liste des nœuds, filtrage et tri
- [Télémétrie et capteurs](telemetry-and-sensors) — capteurs pris en charge et configuration
- [Mesureur de signal](signal-meter) — comment la qualité du signal est calculée à partir du SNR et du RSSI
- [Découverte locale du mesh](discovery) — détails du traceroute et informations de voisins
- [Unités et paramètres régionaux](units-and-locale) — formats d'affichage de la température, de la distance et de la vitesse
