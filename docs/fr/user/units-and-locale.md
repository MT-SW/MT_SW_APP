---
title: Unités, mesures et paramètres régionaux
parent: Guide de l'utilisateur
nav_order: 16
last_updated: 2026-10-21
description: Comment l'application met en forme la température, les distances, la vitesse et les autres mesures selon les paramètres régionaux de votre appareil.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Unités, mesures et paramètres régionaux

L'application MT_SW affiche automatiquement les températures, distances, vitesses et heures dans les unités configurées sur votre appareil. Si les paramètres de votre appareil ne permettent pas d'exprimer les unités souhaitées, un réglage **Unités** dans l'application les remplace.

## Fonctionnement

Les nœuds mesh transmettent toujours les données en **unités métriques** (mètres, °C, m/s, hPa, etc.). Lorsque l'application reçoit ces données, elle les convertit et les affiche selon le système d'unités défini par les paramètres régionaux de votre appareil.

Sur Android, vos préférences de mesure sont déterminées par les réglages système **Langue et région**. Sur ordinateur (JVM), l'application utilise le `Locale` par défaut de la JVM.

Les unités suivent la **région** de votre appareil, et non la langue d'affichage. Les langues simples — comme **Anglais** dans le réglage Langue de l'application ou la langue par application d'Android — conservent la région configurée sur votre appareil. Un choix qui désigne sa propre région, comme **Anglais (Canada)**, la remplace et apporte avec lui les unités de cette région. Sur Android 16 et plus récent, la préférence **Système de mesure** à l'échelle du système remplace la région pour la distance, la vitesse et les autres mesures — mais pas pour la température, qui continue de suivre la région.

> 💡 **Astuce :** par défaut, il n'y a rien à configurer — changez vos préférences de mesure système et chaque écran de MT_SW se met à jour automatiquement. Si votre appareil n'offre aucun réglage de région ou de mesure fonctionnel (certaines versions des fabricants n'en ont pas), réglez **Paramètres → Unités** dans l'application à la place.

## L'écran du nœud est séparé

**Paramètres → Configuration de l'appareil → Affichage → Unités d'affichage** configure l'écran du nœud, et non l'application. Le réglage **Horloge 12 heures** fait de même, et les deux ne s'appliquent qu'à l'écran du nœud. La température sur cet écran a son propre réglage, **Afficher en Fahrenheit**, dans le module Télémétrie du nœud. Voir la [référence du module Télémétrie](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) sur meshtastic.org.

Si la liste de vos nœuds affiche des miles alors que l'écran du nœud affiche des kilomètres, c'est pour cette raison : les deux sont réglés à des endroits différents. Modifier le réglage du nœud ne change jamais ce que l'application affiche. Voir le guide [Configuration de l'affichage](https://meshtastic.org/docs/configuration/radio/display) sur meshtastic.org pour les options côté appareil.

## Température

Les valeurs de température des capteurs d'environnement sont transmises en **°C** et affichées selon la préférence d'unité de température de votre appareil.

![Mesures d'environnement avec la température](../../assets/screenshots/nodes_environment_metrics.png)

| Votre réglage | Ce que vous voyez |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Cela concerne tous les affichages de température de l'application : télémétrie d'environnement du nœud, température du sol, point de rosée et axes des graphiques de télémétrie.

La température suit la **préférence de température** de la région, indépendamment du système de distance. Les régions qui mélangent les systèmes fonctionnent correctement — un téléphone britannique affiche des miles pour la distance mais des **°C** pour la température. Sur Android 14 et plus récent, la préférence régionale **Température** (Paramètres → Système → Langues → Préférences régionales) remplace la valeur par défaut de la région.

## Distance et altitude

Les distances entre nœuds et les altitudes GPS sont transmises en **mètres** et automatiquement mises à l'échelle et converties.

![Affichage des informations de distance](../../assets/screenshots/nodes_distance_info.png)

| Votre réglage | Petite distance | Grande distance | Altitude |
|---|---|---|---|
| Métrique | 350 m | 2,5 km | 1 200 m |
| Impérial (US) | 1 148 ft | 1,6 mi | 3 937 ft |

L'application utilise une mise à l'échelle naturelle : les courtes distances restent en mètres ou en pieds, tandis que les plus longues passent automatiquement en kilomètres ou en miles.

### Où ces valeurs apparaissent

- **Liste des nœuds** — distance et relèvement de chaque nœud
- **Détail du nœud** — altitude, distance depuis votre position
- **Carte** — distances des waypoints, distances des sauts de traceroute
- **Boussole** — distance jusqu'au nœud sélectionné

## Vitesse

La vitesse sol GPS est affichée dans l'unité de vitesse préférée de votre région.

| Votre réglage | Ce que vous voyez |
|---|---|
| Métrique | 12 km/h |
| Impérial (US) | 7 mph |

## Vent

La vitesse du vent, la rafale et le minimum sont transmis par le capteur en **m/s** et convertis pour l'affichage — l'application montre l'unité qu'utilisent les prévisions météo dans votre région, et non l'unité brute du capteur.

| Votre réglage | Ce que vous voyez |
|---|---|
| Métrique | 18,0 km/h |
| Impérial (US) | 11,2 mph |

Les trois s'affichent dans la même unité partout où ils apparaissent : la section environnement du détail du nœud, le journal de télémétrie d'environnement et les graphiques.

## Poids

Les relevés d'une balance connectée sont transmis en **kg** et convertis pour l'affichage.

| Votre réglage | Ce que vous voyez |
|---|---|
| Métrique | 1,50 kg |
| Impérial (US) | 3,31 lb |

## Pluie

Les mesures de pluie (cumuls sur 1 heure et sur 24 heures) sont transmises en **mm** et converties pour l'affichage.

| Votre réglage | Ce que vous voyez |
|---|---|
| Métrique | 12,0 mm |
| Impérial (US) | 0,47 in |

## Unités qui ne changent jamais

Certaines unités sont des normes internationales et s'affichent de la même façon quels que soient vos paramètres régionaux :

| Mesure | Unité | Pourquoi |
|---|---|---|
| Pression atmosphérique | hPa | Norme météorologique internationale |
| Cap / relèvement | ° (degrés) | Convention de navigation universelle |
| Rayonnement | µR/h | Unité de dosimétrie standard |
| Coordonnées GPS | degrés décimaux | Norme géographique universelle |
| Humidité, batterie, humidité du sol | % | Universel |
| Tailles de données et débits | B, kB, MB, GB (décimal : 1 MB vaut 1 000 000 octets) | Correspond aux chiffres de stockage qu'affiche Android ; le nombre lui-même suit la mise en forme de vos paramètres régionaux |

## Date et heure

Tous les horodatages de l'application — dernière réception, heures des messages, journaux de télémétrie, axes des graphiques — suivent les préférences de date et d'heure de votre appareil.

| Réglage | Ce qu'il contrôle | Exemple |
|---|---|---|
| **Heure sur 24 heures** | Format de l'horloge | 14:30 ou 2:30 PM |
| **Format de date** | Ordre de la date | 09/05/2026 ou 05/09/2026 |

L'application utilise aussi le **temps relatif** lorsque c'est pertinent — par exemple « il y a 5 min » ou « il y a 2 heures » dans la liste des nœuds — qui est automatiquement traduit dans la langue de votre appareil.

## Changer votre système de mesure

Par défaut, l'application suit votre appareil, et votre système de mesure (métrique ou impérial) est lié à votre réglage de région :

1. Ouvrez **Paramètres Android → Système → Langue et région**
2. Changez votre **Région**
3. Revenez dans MT_SW — les valeurs se mettent à jour immédiatement

Sur Android 16 et plus récent, la préférence **Système de mesure** à l'échelle du système remplace la région pour la distance, la vitesse et les autres mesures — mais pas pour la température. La température est déterminée séparément, et sur Android 14 et plus récent vous la remplacez seule dans **Préférences régionales → Température**.

Toutes les régions anglophones ne sont pas entièrement métriques. **Anglais (Royaume-Uni)** utilise les miles et les pieds pour la distance, donc la liste des nœuds affiche des miles et l'altitude en pieds. Pour des distances métriques, réglez le paramètre **Unités** de l'application sur Métrique (voir [Remplacer les unités dans l'application](#remplacer-les-unités-dans-lapplication)), ou choisissez une région entièrement métrique comme Anglais (Canada), Anglais (Irlande) ou Anglais (Nouvelle-Zélande).

Certains téléphones n'offrent pas du tout le menu **Préférences régionales** et ne listent que l'anglais (États-Unis). Sur ces appareils, utilisez le réglage **Unités** de l'application (voir [Remplacer les unités dans l'application](#remplacer-les-unités-dans-lapplication)).

### Remplacer les unités dans l'application

Tous les appareils ne peuvent pas exprimer toutes les préférences — certaines versions des fabricants n'ont aucune préférence régionale, certaines n'offrent qu'une seule variante de l'anglais,
et les régions du Royaume-Uni sont impériales pour la distance même si vous préféreriez lire l'altitude en mètres.
Pour ces cas, l'application a son propre interrupteur :

1. Dans MT_SW, ouvrez **Paramètres → Unités**
2. Choisissez **Par défaut du système**, **Métrique** ou **Impérial**
3. Chaque écran se met à jour immédiatement — aucun redémarrage nécessaire

**Par défaut du système** suit les paramètres de région et de mesure de votre téléphone ou ordinateur. Forcer **Métrique** ou **Impérial** s'applique à tout,
la température comprise (métrique → °C, impérial → °F), même lorsque les préférences régionales du système indiquent autre chose.
Ce réglage existe sur Android comme sur ordinateur.

## Sujets connexes

- [Métriques du nœud](node-metrics) — où la température, la distance et les valeurs des capteurs sont affichées
- [Télémétrie et capteurs](telemetry-and-sensors) — les capteurs qui produisent ces mesures
- [Mesure et mise en forme](../developer/measurement) — référence développeur pour les utilitaires de mise en forme
- [Paramètres — Radio et utilisateur](settings-radio-user) — la configuration d'affichage qui règle les unités sur l'écran du nœud
- [Configuration de l'affichage](https://meshtastic.org/docs/configuration/radio/display) — unités, horloge et options de boussole pour l'écran du nœud, sur meshtastic.org
