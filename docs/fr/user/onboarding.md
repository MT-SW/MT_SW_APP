---
title: Premiers pas
parent: Guide de l'utilisateur
nav_order: 1
last_updated: 2026-12-18
description: Premier lancement — autorisations, déroulement de l'accueil et étapes suivantes après la connexion de votre nœud.
aliases:
  - first-launch
  - setup
  - intro
---

# Premiers pas

Cette page décrit le premier lancement de l'application Android MT_SW, à quoi sert chaque autorisation, et comment y revenir plus tard.

## Premier lancement

Lorsque vous ouvrez l'application pour la première fois, elle vous guide à travers une présentation qui configure les autorisations et réglages essentiels. Suivez chaque étape dans l'ordre ou passez-la — rien ici n'est une proposition unique. Chaque autorisation peut être revue et accordée plus tard depuis la section **Autorisations** des **Réglages** de l'application.

### Écran d'accueil

L'écran d'accueil présente MT_SW avec trois lignes de fonctionnalités :

| | |
|---|---|
| **Restez connecté partout** | Communiquez hors réseau avec vos amis et votre communauté, sans réseau cellulaire. |
| **Créez vos propres réseaux** | Montez facilement des réseaux mesh privés pour une communication sûre et fiable dans les zones isolées. |
| **Suivez et partagez les positions** | Partagez votre position en temps réel et gardez votre groupe coordonné grâce aux fonctions GPS intégrées. |

Appuyez sur **Commencer** pour passer dans la configuration.

![Écran d'accueil](../../assets/screenshots/onboarding_welcome.png)

## Autorisations

L'application demande plusieurs autorisations pendant la configuration. Chacune répond à un besoin précis, et certaines sont indispensables au fonctionnement de base.

### Autorisation Bluetooth

Le Bluetooth est la principale méthode de connexion entre votre téléphone et un nœud du mesh. L'écran **Bluetooth** montre ce que l'autorisation vous apporte :
- **Découverte** — trouver et identifier les appareils MT_SW à proximité.
- **Configuration** — gérer sans fil les réglages et les canaux de votre appareil.

Sur Android 12 et plus récent, Android demande une seule fois l'autorisation **Appareils à proximité**, et cette seule autorisation couvre à la fois la recherche et la connexion. Sans elle, il faudra utiliser une connexion USB ou TCP. Sur un matériel sans Bluetooth LE, la configuration saute cet écran.

### Autorisation de localisation

> ℹ️ **Remarque :** La localisation n'est pas nécessaire pour le Bluetooth sur Android 12 et plus récent. **Android 11 et les versions antérieures** affichent une seule étape de localisation, sur l'écran Bluetooth, au lieu de deux — ces versions considèrent une recherche Bluetooth comme une capacité de localisation, donc l'application demande la Localisation plutôt que « Appareils à proximité ». Demander deux fois vous rapprocherait du point où Android cesse de proposer la boîte de dialogue (un second refus sur Android 11 ; la case « Ne plus demander » sur Android 10 et les versions antérieures). Sur **Android 12 et plus récent**, les deux sont séparées : « Appareils à proximité » est déclaré `neverForLocation`, et refuser la localisation n'empêche pas de trouver et de connecter un nœud.

MT_SW utilise aussi votre localisation pour :
- Afficher votre position sur la carte du mesh
- Calculer les distances vers les autres nœuds
- Partager vos coordonnées GPS avec les autres membres du mesh (si activé)

Sur Android 12 et plus récent, choisissez **Précise** pour partager votre position avec le mesh : une autorisation approximative vous affiche toujours sur la carte, mais le partage de position exige une localisation précise.

Accordez **« Pendant l'utilisation de l'application »**. L'application ne demande pas la localisation en arrière-plan — `ACCESS_BACKGROUND_LOCATION` ne figure pas dans son manifeste — donc Android ne propose pas l'option « Toujours », et les mises à jour de position ont lieu pendant que l'application est au premier plan ou exécute son service de premier plan.

Refuser laisse le reste de l'application fonctionner : sur Android 12 et plus récent, le Bluetooth n'est pas touché et seuls l'affichage de votre position sur la carte et le partage de position sont désactivés. Sur Android 11 et les versions antérieures, la recherche Bluetooth s'arrête aussi, car c'est l'autorisation dont Android la fait dépendre — et les **Services de localisation** du système doivent aussi être activés pour qu'une recherche renvoie quoi que ce soit.

### Autorisation des notifications

Les notifications vous avertissent :
- des messages entrants venant des canaux et des messages directs
- des nouveaux nœuds qui rejoignent le mesh
- d'une batterie faible sur un nœud distant

Les préférences de notification peuvent être affinées plus tard dans les réglages Android du système — l'application crée un canal de notification distinct par catégorie (et quelques canaux internes, comme celui du service en arrière-plan), ce qui vous permet de les activer ou de les rendre silencieuses une par une.

### Alertes critiques

Les alertes critiques sont des notifications à haute priorité qui passent malgré le mode Ne pas déranger — pour les alertes d'urgence du mesh et les messages urgents.

Cette étape n'est pas une demande d'autorisation à l'exécution. Il n'y a aucune boîte de dialogue accepter/refuser : le bouton ouvre la page des réglages Android du canal **Notifications d'alerte** de l'application, où vous activez vous-même le comportement de passage. Appuyez sur **Configurer les alertes critiques** pour ouvrir cette page, ou sur **Passer** pour continuer — vous pourrez atteindre la même page plus tard depuis les réglages de notification Android de MT_SW. Cette étape n'apparaît que si vous avez accordé les notifications à l'écran précédent — si vous les passez ou les refusez, la configuration s'arrête là.

### Revoir les autorisations plus tard

La section **Autorisations** des **Réglages** résume l'état de chaque autorisation à l'exécution. Sur Android 12 et plus récent, elle en liste cinq : **Autorisation Appareils à proximité** (Bluetooth), **Autorisation de localisation**, **Notifications de l'application**, **Autorisation caméra** (scanner les codes QR de canal, de contact et de connexion) et **Autorisation réseau local** (trouver et joindre les nœuds sur votre réseau Wi-Fi). Sur un matériel sans Bluetooth LE, la ligne **Autorisation Appareils à proximité** est omise. Sur Android 11 et les versions antérieures, une seule ligne **Autorisation de localisation** couvre le Bluetooth et la localisation, donc il y en a quatre. Les deux dernières ne sont jamais demandées pendant la configuration, seulement lorsqu'une fonction en a besoin pour la première fois.

La section affiche *Tout autorisé* lorsque chaque autorisation est accordée, *Rien ne demande votre attention* lorsque certaines n'ont jamais été demandées, et indique un nombre lorsqu'une autorisation est refusée — auquel cas elle se déploie d'elle-même. Appuyez sur la ligne pour la déployer ou la replier à tout moment :

| État | Ce que fait un appui sur la ligne |
|---|---|
| **Autorisé** | Ouvre la page système, pour revoir ou révoquer l'autorisation |
| **Jamais demandé** | La demande |
| **Refusé — appuyez pour autoriser** | Explique à quoi sert l'autorisation, puis la redemande si vous acceptez |
| **Bloqué — appuyez pour ouvrir les réglages système** | Android n'affiche plus sa boîte de dialogue, donc cela ouvre la page où vous pouvez la réactiver |
| **Non requis sur cette version d'Android** | Rien — l'autorisation n'existe pas sur votre appareil |
| **Approximatif seulement** | Affiché sur la ligne de localisation pendant que le partage de position est activé et qu'Android n'accorde qu'une localisation approximative. Le partage exige une localisation précise |

Cela compte surtout pour les notifications. Si vous les refusez pendant la configuration, cette ligne est le moyen de revenir en arrière : Android cesse d'afficher la boîte de dialogue après un refus ferme (un second refus), et à ce moment la ligne passe à **Bloqué** et vous envoie vers la page des réglages système. La demande de notification n'existe que sur Android 13 et plus récent — sur les versions antérieures, les notifications sont activées par défaut et gérées depuis les réglages Android eux-mêmes.

## Après la configuration

Une fois les autorisations accordées, l'application ouvre l'interface principale. Votre première action doit être la connexion à un nœud du mesh — voir [Connexions](connections) pour les instructions détaillées. Un nœud qui n'a pas encore de région LoRa ouvre une configuration guidée la première fois que vous le connectez — voir [Après votre première connexion](connections#après-votre-première-connexion).

> 💡 **Astuce :** Si vous avez passé certaines autorisations pendant la configuration, ouvrez la section **Autorisations** des **Réglages** de l'application. Chaque autorisation à l'exécution y figure avec son état actuel et un moyen d'y revenir — y compris les notifications, que le système ne redemandera pas tout seul une seconde fois.

Les fonctions demandent aussi les autorisations au moment où elles en ont besoin. Sur l'onglet **Connexion**, une carte au-dessus de la liste des appareils explique à quoi sert l'autorisation Bluetooth et propose **Accorder l'autorisation** ; une fois qu'Android cesse de la demander, ce bouton devient **Ouvrir les réglages**.

## Sur Google TV

> Pour l’instant, nous ne publions pas la version TV.

L'application s'installe sur Google TV et fonctionne avec la seule télécommande. La configuration se termine après l'étape Bluetooth. Le focus s'affiche sous forme d'anneau, et les listes de nœuds et de contacts s'ouvrent sur leur première ligne ; **Retour** depuis le contenu d'un écran ramène à l'onglet actif, et un second **Retour** ramène à l'accueil. Sur la carte, **Sélectionner** commence le déplacement avec la croix directionnelle, un second **Sélectionner** zoome, un appui prolongé dézoome, et **Retour** quitte. Dans **Canaux**, chaque canal a **Monter**, **Descendre** et **Supprimer** à côté.

Vous débutez avec les réseaux mesh ? Le [guide de démarrage](https://meshtastic.org/docs/getting-started) sur meshtastic.org couvre le choix du matériel, la configuration initiale du nœud et votre premier réseau mesh.

## Sujets connexes

- [Connexions](connections) — associer votre premier nœud
- [Messages et canaux](messages-and-channels) — envoyer votre premier message
- [Nœuds](nodes) — voir qui d'autre est sur votre mesh
- [Carte et points de passage](map-and-waypoints) — voir les positions des nœuds
- [Réglages — Radio et utilisateur](settings-radio-user) — configurer votre nœud et votre profil d'utilisateur
