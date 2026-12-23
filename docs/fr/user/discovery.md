---
title: Découverte locale du mesh
parent: Guide de l'utilisateur
nav_order: 12
last_updated: 2026-11-20
description: Explorer votre réseau mesh — le scanner de découverte locale du mesh, les chemins traceroute, les cartes de voisins et les outils de découverte des nœuds.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Découverte locale du mesh

Les outils de découverte vous aident à comprendre **comment** votre réseau mesh est connecté — quels nœuds s'entendent entre eux, quels chemins suivent les messages, et où se trouvent les goulots d'étranglement et les liens faibles.

L'application propose deux approches complémentaires :

- **Découverte locale du mesh (scanner)** — un mode automatique qui fait passer votre nœud connecté par différents préréglages LoRa, écoute sur chacun, et classe les préréglages qui fonctionnent le mieux à votre emplacement.
- **Exploration manuelle** — traceroute, informations de voisins et liste des nœuds, que vous pouvez utiliser à tout moment pour examiner des chemins précis et la topologie.

## Découverte locale du mesh (scanner)

La découverte locale du mesh est un mode de balayage dédié qui vous aide à trouver le meilleur préréglage de modem LoRa pour votre emplacement et à voir quels nœuds sont actifs sur chaque préréglage. Il fait passer votre nœud connecté par un ou plusieurs préréglages que vous choisissez, reste sur chacun pendant un temps défini — il écoute pour collecter des paquets — puis analyse et classe les résultats.

Connectez votre nœud, puis ouvrez **Réglages → Avancé → Découverte locale du mesh**. Sur Android, la section **Avancé** n'apparaît que pour un nœud connecté localement, jamais via l'administration à distance, et reste grisée tant que l'application n'a pas fini de lire la configuration du nœud. Sur un appareil géré, ses entrées sont désactivées, sauf **Panneau de débogage**, qui lit les journaux locaux de l'application et reste disponible. Sur ordinateur, la découverte locale du mesh a sa propre entrée dans l'écran Réglages, sans cette condition.

La découverte modifie les réglages LoRa de votre nœud pendant le balayage, puis restaure votre configuration d'origine à la fin.

Chaque préréglage est balayé sur le mesh public : le créneau de fréquence par défaut pour ce préréglage, décodé avec le canal public par défaut. Si votre nœud utilise un créneau de fréquence personnalisé, le balayage utilise le créneau par défaut et remet le vôtre en place à la fin. Si votre canal principal a un nom ou une clé personnalisés, le balayage passe sur le canal public par défaut avant le premier changement de préréglage et restaure votre canal à la fin du balayage, qu'il se termine, que vous l'arrêtiez ou qu'il échoue. Les changements de canal ne redémarrent pas le nœud, donc cela se fait immédiatement au début et à la fin du balayage.

### Préparer un balayage

Avant de commencer, configurez ces commandes :

| Commande | Description |
|---------|-------------|
| **Préréglages LoRa** | Sélectionnez un ou plusieurs préréglages à balayer. La découverte reste sur chaque préréglage sélectionné à tour de rôle. |
| **Durée d'écoute** | Temps d'écoute sur chaque préréglage. Choisissez entre 1, 5, 15, 30, 45, 60, 90, 120 ou 180 minutes. Des durées plus longues collectent plus de paquets et donnent une image plus nette, mais prennent plus de temps. |
| **Garder l'écran allumé** | Garde l'écran allumé pendant le balayage. Le balayage lui-même maintient un verrou de réveil du processeur pendant toute sa durée et affiche une notification **Balayage des préréglages LoRa…**, ce qui lui permet de continuer à collecter écran éteint ou application en arrière-plan. |

Le bouton **Démarrer le balayage** reste désactivé — avec une explication de la raison — tant que le balayage ne peut pas démarrer. Raisons courantes de désactivation :

- Le nœud n'est **pas connecté**.
- **Aucun préréglage** n'a été sélectionné pour le balayage.
- Le préréglage sélectionné utilise **2,4 GHz**, que votre matériel ne prend pas en charge.

### Progression en direct

Pendant qu'un balayage tourne, la découverte affiche son étape en cours :

| Étape | Ce qui se passe |
|-------|------------------|
| **Préparation du balayage** | Sauvegarde de votre configuration LoRa actuelle et de votre canal principal, et préparation du balayage. |
| **Passage sur \<préréglage\>** | Changement du nœud vers le préréglage suivant à tester. |
| **Reconnexion sur \<préréglage\>** | Rétablissement de la connexion après le changement de préréglage. |
| **Écoute sur \<préréglage\>** | Écoute du préréglage en cours pour collecter des paquets, avec un compte à rebours avant l'étape suivante. |
| **Analyse des résultats** | Traitement des paquets collectés et classement des préréglages. |
| **Restauration du préréglage d'origine** | Remise en place de votre configuration LoRa d'origine. |
| **Annulation du balayage** | Vous avez appuyé sur **Arrêter le balayage** ; les résultats partiels sont enregistrés avant la restauration du préréglage d'origine. |
| **Échec du balayage : \<raison\>** | Le balayage n'a pas pu continuer — le plus souvent parce que le nœud n'est pas revenu dans la minute suivant un changement de préréglage. Les résultats collectés jusqu'ici sont enregistrés, et le préréglage d'origine est restauré automatiquement. |

![Compte à rebours d'écoute indiquant le temps restant sur le préréglage actuel](../../assets/screenshots/discovery_dwell_progress.png)

Si un balayage est interrompu — l'application est fermée, ou le nœud disparaît — l'application restaure votre préréglage d'origine et votre canal principal la prochaine fois qu'elle se reconnecte à ce nœud, et vous en informe. Reconnectez le même nœud pour que cela se produise ; tant que ce n'est pas fait, le nœud reste sur le préréglage et le canal sur lesquels le balayage l'a laissé.

### Lire les résultats

Lorsque le balayage se termine, la découverte présente une carte de résultat par préréglage testé, ainsi qu'un résumé global.

![Carte de résultat par préréglage avec classement et métriques collectées](../../assets/screenshots/discovery_preset_result.png)

Les métriques comprennent :

| Métrique | Ce qu'elle indique |
|--------|-------------------|
| Santé RF | Qualité globale de l'environnement radio sur ce préréglage. |
| Taux d'occupation du canal | Charge des ondes pendant l'écoute. |
| Temps d'émission | Durée d'émission observée. |
| Nœuds directs ou relayés | Nombre de nœuds du mesh entendus directement, ou via un relais. |
| Paquets mauvais / doublons | Nombre de paquets corrompus et répétés, signe de congestion ou d'interférence. |

Fonctions supplémentaires disponibles depuis les résultats :

- **Historique des balayages** — sessions enregistrées que vous pouvez revoir ; consulter ou supprimer les balayages passés.
- **Carte de découverte** — une carte des nœuds trouvés pendant le balayage.
- **Export du rapport** — exporter un rapport en PDF sur Android, ou en texte sur les autres plateformes.

Sur les versions **Google Play**, la découverte peut générer un résumé IA sur l'appareil (Gemini Nano) de vos résultats. Les versions FOSS utilisent toujours le résumé algorithmique, car cette variante n'inclut pas la dépendance ML Kit propriétaire ; ainsi chaque version fournit une interprétation lisible du balayage.

## Balise mesh

La balise mesh permet aux nœuds d'inviter d'autres nœuds à rejoindre leur mesh. Un nœud en balise diffuse périodiquement une invitation — en annonçant éventuellement un canal, une région et un préréglage de modem — que les nœuds voisins peuvent entendre avant même de partager une configuration.

Configurez-la dans **Réglages → Configuration du module → Balise mesh**. L'entrée n'apparaît que sur les nœuds avec le firmware 2.8.0 ou plus récent. Une ligne **Région** en lecture seule en haut de l'écran affiche la région annoncée par la balise : cette région et le préréglage sont toujours ceux que le nœud utilise lui-même, donc une balise ne peut pas inviter quelqu'un sur des réglages que votre nœud n'utilise pas.

- **Écouter les balises** — recevoir les invitations diffusées par d'autres nœuds.
- **Diffuser une balise** — annoncer périodiquement ce mesh aux nœuds voisins, avec un **Message** facultatif de 60 octets au maximum, un **Intervalle de diffusion** choisi parmi des intervalles fixes entre 1 heure et 72 heures, et un **Canal proposé** choisi parmi les canaux de votre nœud. Le canal proposé est obligatoire, et vaut par défaut votre canal principal. Via l'administration à distance, le sélecteur ne propose que le canal principal.
- **Cibles de diffusion** — là où la balise émet réellement. La liste contient toujours au moins une ligne : la première est l'émission propre de la balise, ce n'est pas une cible supplémentaire. Chaque ligne choisit un **Canal** et un **Préréglage d'émission**. **Ajouter une cible** ajoute une ligne, et **Retirer la cible** en supprime une — retirer la dernière ligne la remplace par une nouvelle ligne par défaut au lieu de vider la liste.

Deux conditions bloquent la configuration de la balise :

- **Le nœud n'a pas de région définie.** L'écran n'affiche que *Définissez la région de votre radio avant de configurer une balise.* Définissez la région dans **Réglages → LoRa** d'abord.
- **Le nœud utilise des réglages LoRa personnalisés.** Une balise annonce un préréglage de modem que d'autres peuvent rejoindre, donc un nœud dont **Utiliser le préréglage** est désactivé n'a pas de préréglage standard à proposer. Dans cet état, **Diffuser une balise** peut être désactivé mais pas activé, et les réglages de diffusion sont en lecture seule. L'écoute des balises n'est pas affectée.

Les invitations reçues apparaissent sous forme de cartes **Invitations mesh** sur l'écran Découverte. Chaque carte affiche le message de l'expéditeur, ainsi que le canal proposé, la région, le préréglage et la qualité du signal, avec ces actions :

- **Rejoindre** — passer sur le canal et le préréglage proposés (reconfigure le nœud et le redémarre). Lorsque l'offre correspond à votre créneau de fréquence actuel, une action **Ajouter le canal** l'ajoute sans redémarrage.
- **Découvrir** — lancer un balayage de découverte avec le préréglage proposé pour explorer ce mesh avant de le rejoindre (affiché seulement lorsque la balise propose un préréglage).
- **Ignorer** — ne pas tenir compte de l'invitation.

Les canaux annoncés par les balises apparaissent aussi dans la configuration du balayage sous **Canaux des balises** — sélectionnez-en un pour l'inclure comme cible de balayage.

Une invitation vers un mesh sur lequel votre nœud se trouve déjà est supprimée : ni carte, ni notification, ni entrée **Canaux des balises**. Un canal n'est considéré comme déjà connu que lorsque son nom et sa clé correspondent tous deux à un canal de votre nœud — le même nom avec une clé différente est un autre mesh, donc cette invitation vous parvient quand même.

## Exploration manuelle

Les outils suivants sont disponibles à tout moment depuis la liste des nœuds et les écrans de détails. Utilisez-les pour examiner des chemins précis et construire une image de la topologie, en complément ou à la place d'un balayage complet.

### Traceroute

Le traceroute révèle le chemin exact qu'emprunte un message entre votre nœud et n'importe quel autre nœud du mesh, ce qui en fait le premier outil à utiliser pour déboguer un problème de connectivité.

#### Lancer un traceroute

1. Allez dans **Nœuds** et appuyez sur le nœud que vous voulez tracer.
2. Sur l'écran de détails du nœud, trouvez **Traceroute** dans la section **Télémétrie** et appuyez sur son bouton de demande. Une fois qu'un résultat arrive, un second bouton sur la même ligne ouvre le journal du traceroute, où chaque saut est listé avec sa qualité de signal.

#### Lire les résultats

Un résultat de traceroute ressemble à ceci :

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Chaque ligne `⇊` entre deux nœuds est un saut de relais, et le SNR sur cette ligne est la qualité de ce seul segment. L'application la colore par rapport au seuil de démodulation du préréglage utilisé, et non par un nombre fixe : vert au-dessus du seuil, jaune à moins de 5,5 dB en dessous, orange à moins de 7,5 dB, et rouge au-delà. Le seuil est de −7,5 dB sur Short Fast et s'améliore de 2,5 dB à chaque cran de facteur d'étalement, donc il est de −17,5 dB sur Long Fast — le même SNR se lit différemment selon les préréglages. Voir [Mesureur de signal](signal-meter). Une demande qui reçoit aussi une réponse ajoute un second bloc sous **Route tracée en retour vers nous :**.

| Ce qu'il faut regarder | Ce que cela signifie |
|------------------|---------------|
| Tous les sauts affichent un bon SNR (vert) | Chemin sain — les messages passent de façon fiable |
| Un saut affiche un SNR faible (orange ou rouge) | Lien faible — ce segment de relais est fragile |
| Beaucoup de sauts (4 ou plus) | Chemin long — pensez à repositionner un nœud pour le raccourcir |
| Chemin différent lors d'un nouvel essai | Le mesh s'adapte — plusieurs routes existent, signe de redondance |

Lancez le traceroute plusieurs fois sur quelques minutes, en attendant la fin du délai de 10 secondes entre les demandes. Si le chemin change, votre mesh a des routes redondantes, signe d'un réseau bien connecté. Un relais qui ne s'est pas enregistré dans la route apparaît comme **Saut inconnu**.

#### Dépannage avec le traceroute

- **Aucune réponse** — Le traceroute n'a rien reçu en retour. Le nœud cible est peut-être hors ligne, hors de portée, ou sur un autre canal. Vérifiez que les deux nœuds partagent au moins un canal avec la même clé de chiffrement.
- **Limité en débit** — Votre nœud a refusé la demande, car il n'envoie qu'un traceroute toutes les 10 secondes. L'anneau du bouton de traceroute compte à rebours jusqu'à la prochaine demande autorisée.
- **Le traceroute expire** — Le chemin est peut-être trop long (il dépasse la limite de sauts) ou un nœud relais est saturé. Essayez d'augmenter la limite de sauts dans **Réglages → LoRa**.
- **Impossible d'afficher la carte du traceroute car le nœud de départ ou de destination n'a pas d'information de position** — Le chemin a été tracé, mais l'une des extrémités n'a jamais partagé de position.
- **Chemins asymétriques** — Un traceroute de A vers B peut emprunter un chemin différent de celui de B vers A. C'est normal — la propagation radio n'est pas toujours symétrique.

### Informations de voisins

Le module Informations de voisins permet à chaque nœud de diffuser une liste des nœuds qu'il peut **entendre directement** (à un seul saut). Lorsque plusieurs nœuds partagent leurs listes de voisins, vous pouvez reconstituer une carte de la topologie de tout le mesh.

#### Activer les informations de voisins

1. Allez dans **Réglages → Configuration du module → Informations de voisins**.
2. Activez le module.
3. Réglez **Intervalle de mise à jour**. L'application accepte ce que vous saisissez ; le firmware impose son propre minimum et remet à zéro une valeur inférieure.
4. Activez **Émettre via LoRa**. Sans cela, votre liste de voisins part uniquement vers MQTT et vers cette application, jamais par les ondes.

Une fois activé et en émission via LoRa, votre nœud diffuse périodiquement sa liste de voisins. Les autres nœuds ayant les informations de voisins activées font de même.

#### Consulter les données de voisins

- Ouvrez l'écran de détails d'un nœud et trouvez **Informations de voisins** dans la section **Télémétrie**. La ligne apparaît dès que l'application a reçu la liste de voisins de ce nœud, ou pendant que le module Informations de voisins est activé sur votre nœud connecté. Son bouton de demande demande au nœud une liste fraîche, et n'apparaît que lorsque votre nœud connecté a le module activé, car le firmware supprime les informations de voisins d'un nœud qui l'a désactivé. Son bouton de journal ouvre le [journal des informations de voisins](node-metrics#informations-de-voisins) du nœud.
- Chaque entrée de voisin affiche le nœud directement entendu et sa qualité de signal.
- Combinez les données de voisins de plusieurs nœuds pour comprendre toute la topologie du mesh.

> ℹ️ **Remarque :** Les informations de voisins augmentent l'utilisation du temps d'émission, car chaque nœud activé diffuse périodiquement sa liste de voisins. Le firmware n'accepte pas d'intervalle inférieur à 14400 secondes (4 heures) pour cette raison ; sur les mesh chargés, laissez la valeur par défaut de 21600 secondes ou augmentez-la encore.

### La liste des nœuds comme outil de découverte

Le filtrage et le tri de la liste des nœuds en font un outil de découverte à part entière.

#### Trouver de nouveaux nœuds

- Triez par **Dernière écoute** pour voir en haut les nœuds les plus récemment actifs.
- Activez **Inclure les inconnus** pour voir les nœuds apparus sur le mesh mais n'ayant pas encore envoyé leurs informations utilisateur — ce sont souvent des nœuds fraîchement allumés.

#### Évaluer la connectivité

- Triez par **Sauts** pour voir quels nœuds sont directement joignables (0 saut) et lesquels sont relayés.
- Triez par **Distance** pour trouver les nœuds proches et vérifier qu'ils sont joignables.
- Utilisez **Exclure MQTT** pour vous concentrer sur les nœuds joignables par LoRa (et non via un pont internet).

#### Audit de l'infrastructure

- Désactivez **Exclure l'infrastructure** pour voir les nœuds Router, Router Late et Client Base.
- Vérifiez leur qualité de signal et leurs heures de dernière écoute pour confirmer que vos nœuds d'infrastructure sont en bonne santé.

Voir [Nœuds](nodes) pour le détail complet du filtrage et des options de tri.

## Conseils pour explorer le mesh

- **Commencez par le traceroute** — il donne une information immédiate et utilisable sur un chemin précis.
- **Activez les informations de voisins sur les nœuds clés** — surtout les routers, pour dessiner l'épine dorsale du réseau.
- **Consultez la carte** — les positions des nœuds sur la [carte](map-and-waypoints) combinées aux données de signal aident à comprendre pourquoi certains liens sont forts et d'autres faibles.
- **Comparez le signal dans le temps** — utilisez le guide du [Mesureur de signal](signal-meter) pour interpréter correctement les valeurs SNR et RSSI.

## Sujets connexes

- [Nœuds](nodes) — la liste des nœuds que ces balayages alimentent
- [Carte et points de passage](map-and-waypoints) — voir les nœuds découverts sur la carte
- [Mesureur de signal](signal-meter) — interpréter le SNR et le RSSI qu'un balayage indique
- [Réglages — Modules et administration](settings-module-admin) — configurer les modules Balise mesh et Informations de voisins
- [Messages et canaux](messages-and-channels) — rejoindre un mesh trouvé et commencer à échanger
