---
title: Comment fonctionne le compteur de signal MT_SW
parent: Guide de l'utilisateur
nav_order: 15
last_updated: 2026-10-21
description: Comment le compteur de signal note la qualité à partir du SNR par rapport au préréglage du modem LoRa — étalement de spectre, préréglages et ce que signifient vraiment les barres.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Comment fonctionne le compteur de signal MT_SW

Le compteur de signal — les barres ou la couleur d'état à côté d'un nœud — se calcule différemment des barres d'un téléphone portable ou d'un routeur Wi-Fi. Cette page explique ce qu'il mesure et pourquoi le même relevé peut signifier autre chose avec un autre préréglage.

## RSSI et SNR

Chaque fois que la radio LoRa reçoit un message, elle rapporte deux mesures :

- **RSSI (Received Signal Strength Indicator)** — la puissance brute qui atteint l'antenne.
- **SNR (Signal-to-Noise Ratio)** — de combien le signal dépasse le bruit de fond.

> 💡 **Astuce :** pensez au RSSI comme à la force de la voix d'un ami, et au SNR comme à la facilité avec laquelle vous distinguez sa voix du bruit dans la pièce. Un ami qui crie dans un concert de rock peut être fort (RSSI élevé) mais incompréhensible (mauvais SNR), tandis qu'un murmure dans une bibliothèque silencieuse est faible (RSSI bas) mais parfaitement clair (excellent SNR).

## Décoder sous le plancher de bruit

Les radios classiques comme la FM ou le Wi-Fi perdent un signal dans les parasites dès que le bruit de fond est plus fort que lui (un SNR négatif). L'étalement de spectre de LoRa permet à la radio d'extraire un signal du bruit même lorsque celui-ci est plus fort, donc les valeurs de SNR négatives sont courantes et normales sur LoRa — par exemple, −10 dB signifie que le signal est 10 décibels plus faible que le bruit de fond.

Chaque préréglage de modem a une limite de SNR : le SNR le plus bas auquel ce préréglage peut encore décoder un message. Les préréglages plus lents tolèrent un signal plus faible et plus bruyant (une limite plus négative, une portée plus longue) ; les préréglages plus rapides exigent un signal plus fort (une limite moins négative, une portée plus courte).

## Noter la qualité du signal

L'application note la qualité du signal (Aucun, Mauvais, Moyen ou Bon) à partir du SNR par rapport à la limite de SNR du préréglage actif. Lorsque le RSSI et une mesure du plancher de bruit sont tous deux disponibles, elle note aussi l'écart entre les deux par rapport à cette limite et retient la note la plus faible. Sinon, elle n'utilise que le SNR.

Avec une configuration LoRa manuelle (sans préréglage), le plancher provient du facteur d'étalement (SF) de cette configuration, comme pour le préréglage ayant le même SF. Les bandes étroite et lite ont leurs propres limites (étroite de -3/-7/-12 dB en SF7, lite de -5/-10/-15 dB en SF9), réduites de 2,5 dB pour chaque SF plus élevé.

Comme la note est relative au préréglage, le même SNR n'obtient pas la même note selon le préréglage. Un SNR de −16 dB obtient Bon sur Long Fast (limite de SNR −17,5 dB) mais Aucun sur Short Fast (limite de SNR −7,5 dB). Soit `limit` la limite de SNR du préréglage actif :

| Niveau | Barres | Critère | Signification |
|-------|----------|----------|---------|
| Bon | Pleine | SNR supérieur à `limit` | Nettement au-dessus du plancher de démodulation — une liaison saine. |
| Moyen | 3 | moins de 5,5 dB sous `limit` | Décodable, mais proche du plancher. |
| Mauvais | 2 | de 5,5 dB à 7,5 dB sous `limit` | À la limite de ce que le préréglage peut récupérer. |
| Aucun | 1 | plus de 7,5 dB sous `limit` | Très en dessous du plancher du préréglage ; les paquets suivants de ce nœud risquent d'être perdus. |

L'icône n'est jamais vide, donc comptez bien les barres : une seule barre signifie Aucun, et non une liaison faible mais utilisable, et Bon est un coin plein plutôt qu'un ensemble de barres. Une icône grise à trois barres étiquetée Inconnu est un autre état encore — le paquet ne portait aucune mesure de SNR, ce qui n'est pas la même chose que d'en mesurer une et de la trouver trop faible.

> ℹ️ **Remarque :** les couleurs du SNR du traceroute et des informations sur les voisins utilisent elles aussi les limites du préréglage actif. Le texte du RSSI a des couleurs d'intensité distinctes : vert au-dessus de −115 dBm, jaune au-dessus de −120 dBm, orange au-dessus de −126 dBm, et rouge à −126 dBm ou en dessous.

## Diagnostiquer les interférences locales

Un excellent RSSI associé à une note d'une ou deux barres (Aucun ou Mauvais) signale des interférences locales, et non la distance. Une alimentation électrique bon marché, un ordinateur bruyant ou un émetteur à proximité peuvent créer assez de parasites pour noyer un signal par ailleurs fort.

## Où apparaissent les informations de signal

Dans l'application, les données de signal apparaissent à plusieurs endroits :

- **Liste des nœuds** — une icône de barres de signal, affichée uniquement pour les nœuds que votre nœud a entendus directement par LoRa. Un nœud atteint par un relais affiche à la place son nombre de sauts, car le SNR mesuré par votre nœud décrit le dernier saut, et non le chemin complet
- **Détail du nœud** — SNR, RSSI et le mot de qualité dans la carte **Détails** en haut de l'écran
- **Traceroute** — qualité du signal par saut pour chaque nœud relais
- **Qualité du signal** — historique des données SNR et RSSI dans les graphiques de mesures

![Entrée de la liste des nœuds affichant une note de signal Bon : SNR de 12,5 dB, RSSI de −42 dBm, et l'icône verte d'intensité du signal](../../assets/screenshots/nodes_signal_info.png)

## Sujets connexes

- [Nœuds](nodes) — où apparaissent les barres de signal dans la liste des nœuds
- [Métriques du nœud](node-metrics) — historique SNR/RSSI et référence de qualité du signal par nœud
- [Paramètres — Radio et utilisateur](settings-radio-user) — préréglages du modem et leurs limites de SNR
