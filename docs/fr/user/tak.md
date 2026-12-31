---
title: Intégration TAK
parent: Guide de l'utilisateur
nav_order: 10
last_updated: 2026-11-15
description: Interopérer avec ATAK et WinTAK : partage de position CoT, rôles TAK et configuration du plugin.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# Intégration TAK

MT_SW s'intègre à l'écosystème Team Awareness Kit (TAK), ce qui permet l'interopérabilité entre les nœuds du mesh et les applications TAK comme ATAK et WinTAK.

## Vue d'ensemble

Le module TAK permet aux nœuds du mesh :
- de partager des données de position au format CoT (Cursor on Target) compatible TAK ;
- d'apparaître comme membres d'équipe sur les cartes TAK ;
- de recevoir des messages TAK PLI (Position Location Information).

## Configuration

### Prérequis

- ATAK (Android Team Awareness Kit), iTAK ou WinTAK installé ;
- le **Rôle de l'appareil** de votre nœud (configuration de l'appareil) réglé sur **TAK** ou **TAK Tracker**
  : c'est ce qui fait apparaître le module TAK dans la configuration des modules ;
- firmware 2.8.0 ou plus récent sur le nœud. Un firmware plus ancien accepte une écriture de configuration TAK sans jamais la mémoriser,
  donc l'application masque l'entrée du module TAK en dessous de cette version, même si le rôle est bien réglé.
  Voir [Mises à jour du firmware](firmware)

> ⚠️ **Attention :** L'**ancien plugin ATAK** ne fait plus partie de cette méthode et ne peut pas fonctionner. Il passait par l'API AIDL inter-processus,
> qui a été supprimée dans la version 2.8.0 de l'application ; le service mesh ne fonctionne désormais que dans le processus de l'application.
> Ne l'installez pas. L'interopérabilité passe par le serveur TAK local de l'application et le Convertisseur Mesh vers CoT,
> décrits dans les sections suivantes, avec ATAK standard sur le même téléphone ou WinTAK sur le même ordinateur.

### Configuration

Allez dans **Paramètres → Configuration des modules → TAK (ATAK)**. Les réglages du module correspondent à votre identité TAK :
il n'y a pas d'interrupteur d'activation séparé ici, car c'est le réglage **Rôle de l'appareil** dans la configuration de l'appareil
qui active TAK. Votre nœud diffuse cette identité, qui apparaît sur les cartes TAK.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Rôle | Votre rôle opérationnel dans l'équipe : Membre d'équipe, Chef d'équipe, QG, Tireur d'élite, Secouriste, Observateur avancé, RTO ou K9 | Par défaut (Membre d'équipe) |
| Équipe | La couleur de votre équipe sur la carte TAK, l'une des 14 couleurs d'équipe TAK standard, comme Bleu, Rouge, Cyan ou Vert | Par défaut (Cyan) |

Votre indicatif TAK n'est pas un réglage séparé. Le firmware utilise le nom long de votre nœud.

Les couleurs d'équipe sont les couleurs TAK standard. Coordonnez-vous donc avec votre équipe TAK pour utiliser des affectations d'équipe cohérentes.

### Serveur TAK local

L'application peut aussi faire tourner un **serveur TAK local**, pour qu'ATAK sur le **même téléphone**, WinTAK sur le même ordinateur que l'application bureau, ou ATAK/iTAK sur le même iPhone ou iPad puissent se connecter directement, sans serveur TAK distant. Le serveur n'écoute que sur localhost (`127.0.0.1:8089`) et utilise TLS avec une authentification mutuelle par certificats (mTLS), donc il n'est pas accessible depuis les autres appareils du réseau.

Ouvrez **Paramètres → Avancé → Serveur TAK**. Ce sont des réglages de l'application enregistrés sur ce téléphone, c'est pourquoi ils se trouvent à côté de **Mise à jour du firmware** et de **Panneau de débogage** plutôt que dans la configuration du module TAK, et pourquoi ils n'exigent ni rôle TAK ni firmware 2.8.0. Sur Android 17 et plus récent, activer le serveur demande l'autorisation de réseau local dont il a besoin pour ouvrir son socket, et l'explique d'abord si vous l'avez refusée une fois. Si Android ne redemande plus, l'application désactive à nouveau le serveur et propose d'ouvrir les paramètres de l'application :

![Réglages du serveur TAK local avec l'interrupteur d'activation et l'option d'export](../../assets/screenshots/tak_server_enabled.png)

- **Activer le serveur TAK local** : démarre le serveur mTLS limité à la boucle locale sur le port **8089** pour les connexions ATAK depuis le même appareil. **Convertisseur Mesh vers CoT**, **Canal mesh TAK**, **Exporter** et **Régénérer les certificats** n'apparaissent que lorsqu'il est activé.
- **État** : sous l'interrupteur, il indique *Désactivé*, *Démarrage du serveur TAK*, *Écoute sur 127.0.0.1:8089 — en attente d'ATAK*, le nombre de connexions clientes locales, *Le serveur TAK ne fonctionne pas* ou *Impossible de démarrer le serveur TAK. Désactivez-le puis réactivez-le pour réessayer.* Si un client est refusé parce que son certificat n'appartient pas à cette installation, un avertissement apparaît sous l'état ; exportez à nouveau le paquet de données et importez-le dans ATAK.
- **Convertisseur Mesh vers CoT** : désactivé par défaut. Lorsque le serveur tourne, cette option crée un contact CoT pour chaque nœud
  de votre base de données, si bien que les nœuds mesh ordinaires apparaissent comme contacts sur la carte ATAK.
  **C'est ce qui a remplacé la visibilité des nœuds de l'ancien plugin** : sans cette option, seuls les nœuds au rôle TAK apparaissent. Lorsque le nœud connecté
  tourne sous un firmware plus ancien que 2.8.0 et que l'interrupteur est activé,
  une remarque sous l'option indique que seuls la position
  et les messages de discussion sont transmis à ATAK.
- **Canal mesh TAK** : choisit le canal mesh sur lequel le trafic TAK sortant est envoyé (par défaut : le canal principal, index 0). Le trafic TAK entrant est accepté depuis n'importe quel canal. Correspond au réglage équivalent sur iOS et dans l'ancien plugin ATAK.
- **Exporter le paquet de données TAK** : génère un paquet de données `.zip` qu'ATAK peut importer pour se connecter à ce serveur. L'icône de partage dans la barre supérieure fait la même chose. Les certificats du paquet sont propres à cette installation.
- **Régénérer les certificats** : émet une nouvelle identité serveur et client après confirmation. Tous les paquets exportés auparavant cessent de fonctionner ; exportez-les à nouveau et réimportez-les dans ATAK.
## Rôles TAK

Les nœuds configurés avec un rôle lié à TAK se comportent différemment des clients standard :

| Rôle | Description |
|------|-------------|
| **TAK** | Pour un nœud associé à un appareil ATAK. Désactive de nombreuses diffusions de routine pour privilégier le flux de paquets CoT. |
| **TAK Tracker** | Diffuse automatiquement les messages TAK PLI, à l'intervalle défini dans la configuration de position, et désactive de nombreuses diffusions de routine. Convient aux balises de position sans surveillance, comme les véhicules et le matériel. |

> 💡 **Astuce :** Utilisez **TAK Tracker** pour les appareils qui ont seulement besoin de signaler leur position (par exemple un nœud monté dans un véhicule). Utilisez **TAK** pour les appareils dont les utilisateurs participent activement aux opérations TAK.

### Format CoT (Cursor on Target)

Les messages TAK utilisent le format XML Cursor on Target, une norme militaire de partage de données de situation. MT_SW convertit ses messages protobuf internes au format CoT lorsqu'il fait le pont avec les systèmes TAK, donc aucune conversion de format manuelle n'est nécessaire.

## Format de transport (V1 / V2)

MT_SW prend en charge deux formats de transport TAK, choisis automatiquement selon le firmware du nœud connecté ; aucune configuration manuelle n'est nécessaire :

| Format | Compatibilité | Fonctionnalités |
|--------|--------------|----------|
| V1 (ancien) | Firmware 2.7.x et plus ancien | Encodage protobuf brut sur le port 72. Gère uniquement le partage de position (PLI) et le chat (GeoChat) : les formes, marqueurs, itinéraires et autres événements CoT typés sont abandonnés |
| V2 (actuel) | Firmware 2.8.0 et plus récent | Encodage compact compressé en zstd sur le port 78. Ajoute les formes, marqueurs, itinéraires, aéronefs, casevac, urgence et tâches CoT, en plus de tout ce que gère la V1 |

Un nœud relaie encore les paquets V1 issus des anciens nœuds, même lorsqu'il fait tourner lui-même la V2 ; les mesh aux firmwares mélangés continuent donc de fonctionner.

## Utilisation avec ATAK

Une fois configuré :
- les nœuds du mesh apparaissent comme marqueurs sur la carte ATAK, avec des étiquettes d'indicatif ;
- les messages de discussion peuvent passer entre les réseaux mesh et TAK ;
- les mises à jour de position circulent dans les deux sens entre MT_SW et TAK ;
- les nœuds TAK Tracker diffusent automatiquement le PLI : leurs positions apparaissent sur les cartes ATAK sans aucune configuration côté ATAK ;
- sur Android, les itinéraires reçus du mesh sont aussi enregistrés comme paquet de données (`.zip`) dans **Téléchargements** ; importez-le dans ATAK pour ajouter l'itinéraire. Un itinéraire que l'expéditeur a dû raccourcir est enregistré avec « (incomplete) » dans son nom, et un itinéraire avec un point hors des coordonnées valides ou avec plus de 64 points n'est pas enregistré. Une mise à jour du même itinéraire remplace son fichier au lieu d'en ajouter une copie. Après une réinstallation de l'application, la première mise à jour d'un itinéraire enregistre une copie renommée, et les mises à jour suivantes la remplacent. Sur Android 9 et plus ancien, le fichier va dans le dossier propre à l'application, sous `Android/data`. L'application bureau n'enregistre pas les fichiers d'itinéraire.

> ℹ️ **Remarque :** L'intégration TAK exige des rôles de nœud précis. Les nœuds clients standard ne participent pas automatiquement aux opérations TAK, même si, avec le **Convertisseur Mesh vers CoT** activé, ils apparaissent encore sur la carte ATAK comme contacts.

## Dépannage

| Problème | Cause | Solution |
|---------|-------|----------|
| Le nœud n'apparaît pas sur la carte ATAK | Mauvais **Rôle de l'appareil**, ou Convertisseur Mesh vers CoT désactivé | Réglez le **Rôle de l'appareil** du nœud sur TAK ou TAK Tracker. Pour que les nœuds ordinaires (sans rôle TAK) apparaissent, activez aussi le **Convertisseur Mesh vers CoT** dans **Paramètres → Avancé → Serveur TAK** |
| Les mises à jour de position sont périmées | Signal GPS perdu ou intervalle trop long | Vérifiez l'état du GPS ; réduisez l'intervalle de diffusion de position dans la configuration de position |
| ATAK affiche « déconnecté » | Le serveur TAK local est désactivé, ou ATAK pointe ailleurs | Vérifiez que **Activer le serveur TAK local** est activé et qu'ATAK se connecte à `127.0.0.1:8089`. Réimportez le paquet de données exporté en cas de doute |
| Formes, marqueurs ou itinéraires non transmis | Le nœud émetteur utilise la V1 ancienne (firmware 2.7.x ou plus ancien) | Mettez à jour le firmware du nœud émetteur vers 2.8.0 ou plus récent pour le format de transport V2 |
| Les données CoT ne circulent pas | Canal différent | Tous les nœuds TAK doivent être sur le même canal, avec un chiffrement identique |

## Considérations de sécurité

> 🔒 **Confidentialité :** Les données TAK partagent votre position et vos informations d'indicatif. Le module TAK respecte
> le même chiffrement de canal que les autres messages du mesh ;
> dans les environnements sensibles, utilisez un canal avec une clé non par défaut.

## Sujets associés

- [Paramètres : modules et administration](settings-module-admin) : configuration du module TAK
- [Nœuds](nodes) : rôles TAK et TAK Tracker dans la liste des nœuds
- [Carte et points de repère](map-and-waypoints) : positions des nœuds sur la carte
