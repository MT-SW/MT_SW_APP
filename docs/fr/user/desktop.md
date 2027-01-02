---
title: Application bureau
parent: Guide de l'utilisateur
nav_order: 14
last_updated: 2026-12-27
description: Installer et utiliser l'application bureau MT_SW sous Linux, macOS et Windows : connexions, parité des fonctions et raccourcis clavier.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# Application bureau

Cette page explique comment installer l'application bureau MT_SW, connecter un nœud et en quoi elle diffère d'Android. L'application bureau partage sa base de code avec Android grâce à Kotlin Multiplatform ; la plupart des fonctions marchent donc de la même façon sous Linux, macOS et Windows.

## Installation

### Linux

- Téléchargez le paquet `.deb`, `.rpm` ou `.AppImage` depuis la [page des versions](https://github.com/meshtastic/Meshtastic-Android/releases). Chacun existe en version x86_64 et arm64 (aarch64).
- Le `.deb` recommande le paquet `fonts-noto-color-emoji`. Les emoji sont dessinés avec les polices du système ; sur un bureau minimal sans police d'emoji en couleur, comme Raspberry Pi OS, installez-la, sinon les emoji s'affichent sous forme de carrés. Il recommande aussi `libnotify4`, dont les notifications de bureau ont besoin. Les `.rpm` et `.AppImage` ne comportent pas ces recommandations.
- Ou installez-la depuis Flathub : `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Ou compilez-la depuis les sources avec `./kotlin run -m desktopApp`

### macOS

- Téléchargez le paquet `.dmg` depuis la [page des versions](https://github.com/meshtastic/Meshtastic-Android/releases). Il est compilé uniquement pour les puces Apple silicon.
- Ou compilez-la depuis les sources.

### Windows

- Téléchargez l'installateur `.msi` ou `.exe` depuis la [page des versions](https://github.com/meshtastic/Meshtastic-Android/releases). Les deux sont des versions x64.
- Ou compilez-la depuis les sources.

## Connecter votre nœud

Les trois moyens de connexion se trouvent dans l'onglet **Connexion**, comme sur Android. Choisissez-en un avec le sélecteur de transport. Voir [Connexions](connections) pour le guide complet.

### USB série (principal)

La méthode de connexion la plus fiable sur bureau :

Branchez votre nœud en USB, sélectionnez **USB** dans le sélecteur de transport, puis cliquez sur le port série du nœud dans la liste. La liste se met à jour toute seule à mesure que les ports apparaissent et disparaissent.

### TCP/IP

Pour les nœuds connectés au réseau, sélectionnez **Réseau** dans le sélecteur de transport, puis :

1. Activez **Rechercher des appareils réseau** et cliquez sur un nœud trouvé par la recherche, ou
2. Cliquez sur **Ajouter un appareil manuellement…** et saisissez l'adresse IP ou le nom d'hôte du nœud ainsi que le port (par défaut : `4403`).

### Bluetooth (BLE)

Le Bluetooth Low Energy est pris en charge sur bureau grâce à la bibliothèque [Kable](https://github.com/JuulLabs/kable) :

1. Vérifiez que votre système dispose d'un adaptateur Bluetooth, puis sélectionnez **Bluetooth** dans le sélecteur de transport.
2. Cliquez sur **Rechercher des appareils Bluetooth**, puis sélectionnez votre nœud dans la liste.

## Parité des fonctions

| Fonction | Android | Bureau | Remarques |
|---------|---------|---------|-------|
| Messagerie | ✓ | ✓ | Parité complète |
| Liste des nœuds | ✓ | ✓ | Parité complète |
| Carte | ✓ | ✓ | Carte MapLibre interactive, avec sélecteurs de fond de carte et de couches, et sources de tuiles personnalisées. Le relief hors ligne (ombrage et courbes de niveau) peut être téléchargé ; les packs de fonds de carte hors ligne et les archives `.mbtiles` locales ne le peuvent pas |
| Couches de carte (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Même magasin de couches et même feuille que sur Android ; les fichiers importés s'affichent sur la carte bureau |
| Planificateur de site | ✓ | ✓ | Calcule l'estimation de couverture dans l'application et l'ajoute à la carte sous forme de couche, comme sur Android |
| Paramètres | ✓ | ✓ | Parité complète |
| Bluetooth (BLE) | ✓ | ✓ | Via Kable sur bureau |
| Mise à jour du firmware | ✓ | ✓ | Les mises à jour intégrées en USB, BLE et Wi-Fi (ESP32) fonctionnent comme sur Android. La procédure de maintenance USB — effacement d'usine et mise à jour du bootloader pour nRF52/RP2040 — est réservée à Android |
| Notifications | ✓ | ✓ | Notifications natives du système |
| Widgets | ✓ | ✗ | Réservé à Android |
| Assistant IA (Chirpy) | ✓* | ✗ | Uniquement sur Android, version Google |
| Fonctions de l'application (IA système) | ✓† | ✗ | Uniquement sur Android, version Google |

*Chirpy IA exige Android 14 ou plus récent sur les versions Google, avec un matériel compatible.

†Les fonctions de l'application exposent des actions à l'IA système d'Android sur les versions Google. Voir [Fonctions de l'application](app-functions).

## Différences d'interface

L'application bureau utilise la même interface Compose Multiplatform, avec des adaptations pour les grands écrans et l'interaction sur ordinateur.

### Raccourcis clavier

Les raccourcis utilisent **⌘** (Commande) sous macOS et **Ctrl** sous Windows et Linux. (La touche Super / Windows n'est pas attribuée.)

| Raccourci | Action |
|----------|--------|
| **⌘/Ctrl+Q** | Quitter l'application |
| **⌘/Ctrl+,** | Ouvrir les paramètres |
| **⌘/Ctrl+1** | Aller à l'onglet Messages |
| **⌘/Ctrl+2** | Aller à l'onglet Nœuds |
| **⌘/Ctrl+3** | Aller à l'onglet Carte |
| **⌘/Ctrl+4** | Aller à l'onglet Connexion |
| **⌘/Ctrl+/** | Ouvrir À propos |

### Fenêtre et zone de notification

- **Redimensionnement de la fenêtre** : la mise en page s'adapte aux dimensions de la fenêtre ;
- **Zone de notification** : fermer la fenêtre la réduit dans la zone de notification, pour que le mesh continue de fonctionner en arrière-plan, à condition que l'icône puisse être cliquée pour rouvrir la fenêtre. Sous Linux, il faut un environnement de bureau avec une zone de notification StatusNotifierItem. Là où elle n'existe pas, fermer la fenêtre quitte l'application ;
- **Menu de la zone de notification** : clic droit sur l'icône pour **Afficher MT_SW** ou **Quitter**. Lorsqu'un nœud est connecté, le menu affiche aussi son nom, le nombre de messages non lus et le niveau de batterie ;
- **Compteur de non-lus** : sous macOS, l'icône du Dock indique le nombre de messages non lus ;
- **Autres fenêtres** : **Fenêtre → Ouvrir la carte dans une nouvelle fenêtre** ouvre la carte dans sa propre fenêtre, et **Ouvrir dans un panneau**, en haut d'une conversation ou des détails d'un nœud, fait de même pour cet écran ;
- **Tableaux épinglés** : **Fenêtre → Épingler un tableau** épingle **Télémétrie**, **Suivi des nœuds** ou **Traceroute** sous forme de petite fenêtre qui reste au-dessus des autres applications. Les boutons en haut de cette fenêtre permettent de désactiver **Toujours au premier plan**, de réduire l'opacité jusqu'à 40 %, et de la fermer ;
- **Disposition mémorisée** : les fenêtres et tableaux ouverts à la fermeture de l'application reviennent à leur emplacement au prochain démarrage ;
- **Veille** : l'ordinateur reste éveillé pendant une mise à jour du firmware et pendant une recherche de nœuds configurée pour maintenir l'appareil éveillé, tant que l'écran de recherche reste ouvert ;
- **Souris** : effets de survol et navigation de bureau classique.

### Préférences de notification

L'application bureau propose des interrupteurs dans l'application pour choisir les notifications affichées. Ils se trouvent dans la section **Notifications de l'application** de l'écran Paramètres : **Notifications des messages directs**, **Notifications des nouveaux nœuds**, **Notifications de batterie faible**, **Notifications des réactions**, **Notifications des points de repère**, **Surveillance des nœuds (un nœud est silencieux)**, **Notifications d'alarme** (messages avec la cloche), **Avis de la radio** et **Notifications de mise à jour**.

Sous Windows et macOS, les notifications de messages sont regroupées, un groupe par conversation.

## Navigateur de documentation intégré

L'application bureau comprend un navigateur de documentation intégré, pour consulter l'aide sans quitter l'application.

![Navigateur de documentation avec la table des matières](../../assets/screenshots/docs-browser_toc.png)

Le navigateur recherche dans les titres de pages et les mots-clés de toute la documentation :

![Recherche dans le navigateur de documentation](../../assets/screenshots/docs-browser_search.png)

Chaque page de documentation s'affiche avec sa mise en forme complète :

![Une page de documentation](../../assets/screenshots/docs-browser_page.png)

## Compiler depuis les sources

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Prérequis :
- Rien à installer pour le JDK : le wrapper `./kotlin` télécharge le Kotlin Toolchain et prépare son propre JDK
- Aucun SDK Android n'est nécessaire pour les compilations bureau uniquement

## Limites connues

- Les téléchargements de fonds de carte hors ligne et les archives `.mbtiles` locales ne sont pas disponibles sur bureau. Le relief hors ligne l'est : voir [Carte et points de repère](map-and-waypoints).
- L'import de `.kml`/`.kmz`/GeoJSON fonctionne : voir [Carte et points de repère](map-and-waypoints#couches-de-carte).
  Les sources de tuiles réseau personnalisées fonctionnent aussi :
  voir [Carte et points de repère](map-and-waypoints#ajouter-votre-propre-source-de-tuiles).
- La procédure de maintenance USB — effacement d'usine et mise à jour du bootloader pour nRF52/RP2040 — est réservée à Android,
  et l'application bureau ne la propose pas. Utilisez plutôt le [Web Flasher](https://flasher.meshtastic.org).
- Certaines fonctions propres à Android (widgets, canaux de notification spécifiques) ne sont pas disponibles.
- Les performances peuvent varier sur du matériel peu puissant avec Compose Desktop. L'application peut utiliser jusqu'à 90 % de la RAM de la machine pour son tas (le modèle de l'assistant et les cartes ont besoin de place) ; la JVM ne prend que ce qu'elle utilise réellement.
- Le bonding BLE n'est pas pris en charge sur bureau (l'appairage fonctionne sans bonding).

## Si l'application ne démarre pas

Chaque démarrage écrit un nouveau `startup.log` dans le dossier de données MT_SW (celui où l'application conserve ses données). Il indique la version de l'application, le système d'exploitation et les étapes de démarrage atteintes. Si une erreur arrête l'application, un message indique la cause et le fichier.

Joignez `startup.log` à votre signalement sur le [gestionnaire de tickets](https://github.com/MT-SW/MT_SW_APP/issues). Copiez-le avant de relancer l'application, car le démarrage suivant le remplacera.

## Sujets associés

- [Connexions](connections) : vue d'ensemble des méthodes de connexion
- [Mises à jour du firmware](firmware) : les mises à jour intégrées en USB, BLE et Wi-Fi fonctionnent toutes comme sur Android
- [Carte et points de repère](map-and-waypoints) : fonds de carte, couches, sources de tuiles personnalisées et ce que la carte bureau ne fait pas
