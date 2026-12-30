---
title: Paramètres — Modules et administration
parent: Guide de l'utilisateur
nav_order: 8
last_updated: 2026-12-27
description: Configurez les modules de fonctions facultatifs (MQTT, télémétrie, messages préenregistrés, TAK et d'autres) et administrez l'appareil.
aliases:
  - modules
  - module-config
  - administration
---

# Paramètres — Modules et administration

Configurez les modules de fonctions facultatifs et administrez l'appareil. Les modules étendent MT_SW avec des capacités spécialisées ; chacun peut être activé ou désactivé indépendamment.

Activez uniquement les modules que vous utilisez. Désactiver les modules inutilisés réduit le temps d'antenne, économise la batterie et simplifie votre configuration. Un module que vous attendez peut manquer pour trois raisons : le rôle de votre nœud ne l'active pas, votre micrologiciel est plus ancien que la version qui l'a ajouté, ou le build du micrologiciel l'exclut pour ce matériel.

Les réglages des modules utilisent une disposition en cartes avec des interrupteurs, des listes déroulantes, des champs de texte et des curseurs :

![Un réglage à interrupteur en position activée](../../assets/screenshots/settings_switch.png)

![Un réglage en liste déroulante, développé pour afficher sa liste d'options](../../assets/screenshots/settings_dropdown.png)

![Un champ de texte de réglage avec une valeur saisie](../../assets/screenshots/settings_text_field.png)

![Une carte de réglages de module avec son titre et ses commandes regroupées](../../assets/screenshots/settings_titled_card.png)

## Configuration des modules

Chaque module se trouve sous **Paramètres → Configuration des modules**.

L'enregistrement d'un écran de module redémarre le nœud : le bouton affiche **Enregistrer et redémarrer**, et le nœud est injoignable pendant quelques secondes ensuite. Notification externe et Balise mesh font exception : leur bouton affiche **Enregistrer**. Notification externe peut toutefois redémarrer le nœud pour certaines modifications, tandis qu'une modification de la Balise mesh s'applique sans redémarrage.

### Module MQTT

Relie les messages du mesh à un courtier MQTT et inversement, pour la connexion Internet. C'est ainsi que vous étendez votre mesh au-delà de la portée LoRa ou que vous l'intégrez à des systèmes domotiques.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Adresse | Adresse du courtier MQTT | `mqtt.meshtastic.org` |
| Chiffrement activé | Les paquets publiés restent chiffrés avec la clé du canal | Activé |
| Sortie JSON activée | Publier et lire les messages MQTT en JSON. Affiché uniquement pour un nœud dont le micrologiciel est antérieur à la 2.8, qui a supprimé la prise en charge du JSON, ou tant que ce réglage est encore activé | Désactivé |
| Rapport à la carte | Publier la position sur la carte publique — voir la carte de rapport à la carte juste après | Désactivé |
| Proxy client MQTT | Laisser l'application connectée transporter le trafic MQTT du nœud, au lieu que le nœud atteigne lui-même le courtier | Désactivé |
| MQTT activé | Activer le pont MQTT | Désactivé |
| Proxy MQTT dans cette application | La moitié côté application de **Proxy client MQTT** : indique si cette application joue le rôle de relais. Il montre si le relais fonctionne, et ne peut être activé que lorsque **MQTT activé** et **Proxy client MQTT** sont tous deux actifs. Voir [MQTT](mqtt) | — |
| Mot de passe | Mot de passe d'authentification | Celui du courtier public |
| Sujet racine | Chemin de base du sujet MQTT | `msh` |
| TLS activé | Utiliser une connexion sécurisée | Désactivé |
| Nom d'utilisateur | Nom d'utilisateur d'authentification | Celui du courtier public |

Activer **Rapport à la carte** fait apparaître une carte de consentement intitulée *Consentement à la transmission non chiffrée des données du nœud
via MQTT*, avec un interrupteur **J'accepte.** dessous. Le reste de la carte
n'existe pas à l'écran tant que vous n'avez pas accepté :

| Réglage | Description |
|---------|-------------|
| J'accepte. | Consentement explicite à transmettre les données de votre nœud, y compris une position approximative, non chiffrée. Le rapport à la carte ne démarre pas sans lui |
| Intervalle de publication sur la carte | Fréquence du rapport. Une liste déroulante d'intervalles fixes, de 1 heure à 72 heures — rien de plus court n'est proposé |
| Curseur de précision | Le curseur n'a pas d'étiquette propre. Il règle la précision avec laquelle votre position est publiée, de 12 à 15 ; la ligne dessous affiche *±* la distance obtenue, dans vos propres unités |

Voir [MQTT](mqtt) pour un guide d'utilisation détaillé, incluant le chiffrement, la confidentialité et la configuration du courtier.

### Module série

Active la communication par le port série pour les intégrations d'appareils externes (modules GPS, capteurs ou matériel personnalisé). Lorsqu'il est activé, le port série du nœud peut envoyer et recevoir des données protobuf ou texte, ce qui permet à des microcontrôleurs ou ordinateurs externes d'interagir avec le mesh.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Débit | Vitesse du port, de **110 bauds** à **921600 bauds** | Par défaut |
| Écho | Renvoyer par le port série les paquets que vous envoyez | Désactivé |
| Mode | Le protocole parlé par le port : **Par défaut**, **Simple**, **Protobufs**, **Message texte**, **Positions NMEA** ou **CalTopo**, ainsi que `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` et `LOGTEXT` sous leurs noms du micrologiciel | Par défaut |
| Remplacer le port série de la console | Prendre le contrôle du port qu'utilise normalement la console de débogage | Désactivé |
| Broche GPIO de réception (rxd) / Broche GPIO d'émission (txd) | Broches GPIO de la connexion série | 0 |
| Série activée | Activer la communication série | Désactivé |
| Délai d'attente | Durée d'attente avant de considérer les données reçues comme un paquet complet. 0 utilise 250 ms | 0 |

### Module Notification externe

Commande les alertes du buzzer, de la LED ou de la vibration sur le matériel de votre nœud. Utile pour les appareils qui doivent signaler physiquement l'arrivée d'un message — particulièrement pour les installations sans surveillance ou en extérieur.

Il existe deux déclencheurs indépendants — un **message** entrant,
et un caractère **cloche** reçu — et chacun peut commander séparément la LED, le buzzer et le moteur de vibration, soit six interrupteurs.
Le micrologiciel active le module,
et choisit les sorties, sur le matériel qui dispose d'un buzzer, d'un moteur de vibration ou d'une LED de notification ; ailleurs, tout démarre désactivé.

| Réglage | Description |
|---------|-------------|
| Actif | Indique si la broche de la LED est active au niveau haut ou bas. Affiché une fois **Broche de sortie GPIO** réglée |
| Alerte à la réception d'une cloche / Alerte buzzer GPIO à la réception d'une cloche / Alerte moteur de vibration GPIO à la réception d'une cloche | Quelles sorties se déclenchent à la réception d'un caractère cloche |
| Alerte à la réception d'un message / Alerte buzzer GPIO à la réception d'un message / Alerte par vibration | Quelles sorties se déclenchent à l'arrivée d'un message |
| Notification externe activée | Interrupteur général du module |
| Durée de sortie GPIO | Durée d'une seule alerte |
| Délai de relance | Répéter l'alerte pendant cette durée jusqu'à ce qu'elle soit acquittée. **Non défini** désactive les relances |
| Broche de sortie GPIO | Broche à laquelle la LED est reliée |
| Broche de sortie buzzer GPIO | Broche à laquelle le buzzer est relié |
| Broche de sortie vibration GPIO | Broche à laquelle le moteur de vibration est relié |
| Sonnerie | La tonalité jouée sur un buzzer PWM, en RTTTL. Peut être importée depuis un fichier |
| Utiliser I2S comme buzzer | Envoyer l'alerte par une sortie audio I2S à la place |
| Utiliser un buzzer PWM | Piloter le buzzer en PWM, ce qui permet des tonalités et non une seule hauteur. Affiché une fois **Broche de sortie buzzer GPIO** réglée |

### Module Store & Forward

Met en mémoire tampon les messages destinés aux nœuds temporairement hors ligne, puis les rejoue lorsque ces nœuds se reconnectent. Indispensable pour les meshs où les nœuds entrent et sortent régulièrement de portée — garantit que les messages ne sont pas perdus lors de brèves déconnexions. Un serveur nécessite un ESP32 avec PSRAM ou un nœud `meshtasticd` sous Linux. Un nœud au rôle Routeur ou Routeur tardif agit comme serveur même avec le réglage serveur désactivé.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Nombre maximal de messages d'historique renvoyés | Nombre maximal de messages mémorisés renvoyés par demande. 0 utilise 25 | 0 |
| Fenêtre de renvoi de l'historique | Sur quelle durée, en minutes, les messages mémorisés sont renvoyés. 0 utilise 240 | 0 |
| Nombre d'enregistrements | Nombre maximal de messages à mémoriser. 0 utilise les trois quarts de la PSRAM libre | 0 |
| Envoyer un signal de présence | Annoncer périodiquement que ce nœud est un serveur store-and-forward | Désactivé |
| Serveur | Agir comme serveur store-and-forward pour le mesh | Désactivé |
| Store and Forward activé | Activer store and forward | Désactivé |

### Module Test de portée

Outil de test de portée automatisé pour évaluer la qualité de liaison entre nœuds. Lorsqu'il est activé, le nœud envoie périodiquement des messages de test avec des compteurs croissants. Un nœud récepteur enregistre ces messages, ce qui vous permet de vous éloigner à pied ou en voiture, puis d'analyser à quelle distance les messages ont cessé d'arriver.

Le test de portée ne fonctionne que sur un canal principal sécurisé. Tant que votre canal principal utilise la clé de canal par défaut,
les commandes d'intervalle et de CSV restent désactivées
— vous pouvez toujours désactiver un module déjà activé — et l'enregistrement
désactive de force le module si le canal est revenu à public.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Test de portée activé | Activer le test de portée | Désactivé |
| Enregistrer | Enregistrer les données de test reçues dans un CSV sur le système de fichiers du nœud. Nœuds ESP32 uniquement | Désactivé |
| Intervalle d'envoi | Temps entre les transmissions de test, choisi dans une liste déroulante d'intervalles fixes. **Non défini** arrête l'envoi | Non défini |

### Module Télémétrie

Contrôle les données de télémétrie que votre nœud partage avec le mesh. La télémétrie comprend l'état de l'appareil (batterie, temps de fonctionnement) et les données des capteurs d'environnement (température, humidité, pression).

Chacun des quatre groupes de mesures a son propre interrupteur d'activation et son propre intervalle, de sorte que vous pouvez signaler souvent l'état de la batterie
et rarement les capteurs. Les intervalles vont de 30 minutes à 72 heures.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Mesures de qualité de l'air activées | Transmettre les données des capteurs de particules et de CO₂ | Désactivé |
| Intervalle des mesures de qualité de l'air | Fréquence de transmission | — |
| Diffuser les mesures de l'appareil | Envoyer les mesures de l'appareil au mesh. Lorsqu'il est désactivé, elles ne vont qu'aux clients connectés. Affiché seulement sur le micrologiciel 2.7.13 et plus récent | Désactivé |
| Intervalle des mesures de l'appareil | Fréquence de transmission de la batterie, du temps de fonctionnement et de l'utilisation du canal | — |
| Afficher en Fahrenheit | Utiliser °F sur l'écran de l'appareil. Il ne concerne que l'écran du nœud — l'application suit la langue et la région de votre téléphone, voir [Unités et paramètres régionaux](units-and-locale) | Désactivé |
| Mesures d'environnement activées | Transmettre les capteurs d'environnement connectés | Désactivé |
| Intervalle des mesures d'environnement | Fréquence de transmission | — |
| Mesure de consommation activée | Transmettre les lectures de tension et de courant par canal | Désactivé |
| Intervalle des mesures de puissance | Fréquence de transmission | — |
| Écran de puissance | Afficher aussi les mesures de puissance sur l'écran de l'appareil | Désactivé |
| Afficher la qualité de l'air sur l'écran de l'appareil | Afficher aussi les mesures de qualité de l'air sur l'écran de l'appareil. Affiché pour le micrologiciel 2.7.18 et plus récent | Désactivé |
| Afficher l'environnement sur l'écran de l'appareil | Afficher aussi les mesures d'environnement sur l'écran de l'appareil | Désactivé |

Voir [Télémétrie et capteurs](telemetry-and-sensors) pour les capteurs pris en charge et les recommandations de configuration.

### Module Messages préenregistrés

Messages préconfigurés accessibles depuis les boutons physiques du nœud (pour les nœuds dotés d'encodeurs rotatifs, de claviers ou d'un matériel de saisie semblable). Définissez une liste de messages d'envoi rapide, transmissibles sans téléphone connecté — idéal sur le terrain.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Événement de rotation horaire / Événement de rotation antihoraire / Événement d'appui sur l'encodeur | Quel événement de touche chaque action de l'encodeur produit : **Aucun**, **Haut**, **Bas**, **Gauche**, **Droite**, **Sélectionner**, **Retour** ou **Annuler** | Aucun |
| Messages | Liste de messages séparés par des retours à la ligne | Vide |
| Broche A / Broche B / Broche d'appui | Les trois broches auxquelles l'encodeur rotatif est relié | 0 |
| Encodeur rotatif | Utiliser un encodeur rotatif comme périphérique de saisie | Désactivé |
| Envoyer la cloche | Envoyer un caractère cloche avec le message, pour que le module Notification externe du nœud destinataire puisse sonner | Désactivé |
| Saisie haut/bas/sélection | Un autre mode de saisie, plus simple, utilisant des boutons haut, bas et sélection plutôt qu'un encodeur | Désactivé |

Certaines cartes dotées d'encodeurs ou de touches intégrés arrivent avec les réglages de saisie déjà remplis. Deux anciens champs,
**Message préenregistré activé** et **Autoriser la source de saisie**,
n'apparaissent que pour un nœud dont le micrologiciel est antérieur à la 2.7, ou tant qu'ils contiennent encore une valeur.

### Module Audio

Prise en charge de l'audio Codec2 pour la voix à faible débit sur le mesh. C'est une fonction **expérimentale** qui encode la voix en très petits paquets de données avec le codec Codec2. Elle nécessite un matériel spécifique, un microphone et un haut-parleur I2S, et la qualité vocale est faible.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Débit | Débit Codec2, de **450 bit/s** à **3200 bit/s**. Les débits plus bas utilisent moins de bande passante et donnent un son moins bon | Par défaut |
| Codec2 activé | Activer le module audio | Désactivé |
| Broche d'horloge I2S | Broche GPIO de l'horloge binaire I2S | 0 |
| Broche d'entrée de données I2S | Broche GPIO pour les données I2S entrantes | 0 |
| Broche de sortie de données I2S | Broche GPIO pour les données I2S sortantes | 0 |
| Broche de sélection de mot I2S | Broche GPIO pour la sélection de mot I2S | 0 |
| Broche PTT | Broche GPIO du bouton d'émission (appui pour parler). 0 utilise le GPIO 39 | 0 |

### Module Matériel distant

Commande GPIO sur le réseau mesh. Permet à un nœud distant de lire ou d'écrire les broches GPIO d'un autre nœud — utile pour actionner des relais, lire des interrupteurs ou commander du matériel externe à distance.

> ⚠️ **Attention :** activer **Autoriser l'accès aux broches non définies** donne aux nœuds distants l'accès à toutes les broches GPIO, ce qui peut perturber le matériel du nœud. Ne l'activez que sur des nœuds GPIO dédiés.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Autoriser l'accès aux broches non définies | Autoriser l'accès à n'importe quelle broche GPIO (risque de sécurité) | Désactivé |
| Broches disponibles | Jusqu'à 4 broches GPIO que ce nœud expose pour la lecture/écriture à distance | Aucune |
| Matériel distant activé | Activer l'accès GPIO à distance | Désactivé |

### Module Informations sur les voisins

Diffuse des informations sur les voisins entendus directement, ce qui permet de cartographier la topologie du mesh. Chaque nœud activé partage périodiquement une liste des autres nœuds qu'il entend et de la qualité de leur signal.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Informations sur les voisins activées | Activer la diffusion des voisins | Désactivé |
| Transmettre par LoRa | Diffuser aussi les informations sur les voisins par LoRa, pas seulement par MQTT et l'application connectée. Indisponible sur un canal utilisant la clé et le nom par défaut | Désactivé |
| Intervalle de mise à jour | Fréquence de diffusion de la liste des voisins, en secondes. Minimum 4 heures | 0 (micrologiciel par défaut) |

Voir [Découverte locale du mesh](discovery) pour savoir comment utiliser les données des voisins pour explorer la topologie du mesh.

### Module Éclairage d'ambiance

Commande les LED RVB adressables NeoPixel ou autres intégrées sur le matériel compatible. Peut servir d'indicateurs d'état visuels, de voyants de notification ou d'effets décoratifs.

Choisissez la couleur avec la ligne **Couleurs prédéfinies** de l'échantillon ou avec les curseurs **Rouge**, **Vert** et **Bleu**.
**Avancé** ouvre des champs numériques pour ces trois mêmes valeurs.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Courant | Courant de commande de la LED, de 0 à 31 | 10 |
| État de la LED | Allumer ou éteindre la LED | Désactivé |
| Rouge / Vert / Bleu | Valeurs individuelles des canaux de couleur, de 0 à 255 | Déduit du numéro du nœud |

### Module Capteur de détection

Transforme votre nœud en système d'alerte pour capteur de mouvement ou de porte. Lorsqu'une broche GPIO détecte un changement d'état (mouvement détecté, porte ouverte), le nœud diffuse un message d'alerte sur le mesh.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Capteur de détection activé | Activer le capteur de détection. Il doit aussi être activé pour que les nœuds qui reçoivent ses alertes ou tracent son journal fonctionnent | Désactivé |
| Broche GPIO à surveiller | Broche GPIO reliée au capteur. 0 désactive le module | 0 |
| Délai minimal entre deux diffusions de détection | Temps minimal entre deux diffusions d'alerte | 0, que le micrologiciel traite comme 1 heure (12 heures sur les rôles Routeur) |
| Nom | Nom personnalisé de ce capteur, utilisé dans ses messages | Vide |
| Envoyer la cloche | Inclure un caractère cloche dans les alertes | Désactivé |
| Intervalle de diffusion de l'état | Fréquence d'envoi de l'état du capteur, qu'il y ait détection ou non. **Non défini** n'envoie qu'en cas de détection | Non défini |
| Type de déclenchement | Comment l'état de la broche correspond à un événement de détection : **Haut**, **Bas**, **Front montant**, **Front descendant**, **Les deux fronts (haut)** ou **Les deux fronts (bas)** | Haut |
| Utiliser la résistance de rappel interne | Activer la résistance de rappel interne de la broche | Désactivé |

### Module Compteur de personnes (Paxcounter)

Compteur de personnes utilisant les requêtes de sonde Wi-Fi et BLE. Compte les appareils à proximité en écoutant passivement les requêtes de sonde que les téléphones et ordinateurs émettent en cherchant des réseaux. Disponible uniquement sur les appareils ESP32. Les comptages sont approximatifs, car une personne peut porter plusieurs appareils ; le module convient donc pour estimer la fréquentation aux départs de sentiers ou dans les lieux d'événements.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Seuil BLE (dBm) | Même seuil pour les annonces BLE | 0, que le micrologiciel traite comme −80 dBm |
| Compteur de personnes activé | Activer le comptage. Le Wi-Fi et le Bluetooth doivent tous deux être désactivés sur le nœud pour qu'il fonctionne | Désactivé |
| Intervalle de mise à jour | Fréquence de transmission des comptages | — |
| Seuil Wi-Fi (dBm) | Ignorer les sondes Wi-Fi plus faibles que ceci, pour ne pas compter les appareils éloignés | 0, que le micrologiciel traite comme −80 dBm |

### Module Message d'état

Le message d'état n'a pas d'écran de module. Il se modifie avec le reste de l'identité du nœud,
dans [Paramètres — Radio et utilisateur](settings-radio-user#profil-utilisateur).

### Module Balise mesh

Diffuse une invitation à votre mesh, et reçoit les invitations des autres. L'entrée n'apparaît que sur
les nœuds dotés du micrologiciel 2.8.0 ou plus récent. Voir [Découverte locale du mesh](discovery)
pour le parcours complet.

### Module TAK

Intégration du Team Awareness Kit pour l'interopérabilité avec ATAK et WinTAK. L'entrée est intitulée **TAK (ATAK)**.
Deux conditions doivent être réunies avant qu'elle n'apparaisse dans la liste des modules : le nœud exécute le micrologiciel 2.8.0 ou plus récent,
et son **Rôle de l'appareil** dans **Paramètres → Configuration de l'appareil → Appareil** est réglé sur **TAK** ou **Traceur TAK**.
Voir [Intégration TAK](tak) pour la configuration et l'utilisation détaillées.

## Administration

### Administration à distance

L'administration à distance modifie les réglages d'un autre nœud par le mesh. Le nœud cible doit inscrire la clé publique de votre nœud comme l'une de ses entrées **Clé d'administration**, réglée sur son écran **Paramètres → Sécurité**.

1. Appuyez sur le nœud cible dans la liste des nœuds pour ouvrir son écran de détail.
2. Dans la carte **Administration**, appuyez sur **Administration à distance**. L'application établit d'abord une session avec le nœud, en affichant *Établissement de la session distante…*, puis ouvre ses **Paramètres**.
3. Modifiez la configuration.
4. Appuyez sur **Enregistrer** ou **Enregistrer et redémarrer**. Les modifications sont envoyées par le mesh.

### Actions sur l'appareil

**Paramètres → Administration** regroupe des actions ponctuelles, chacune derrière une boîte de confirmation qui indique le nœud visé :

| Action | Ce qu'elle fait |
|---|---|
| Régler l'heure | Envoie l'horloge de votre téléphone au nœud |
| Redémarrer | Redémarre le nœud |
| Redémarrer en mode DFU | Redémarre un nœud nRF52 dans son chargeur de démarrage, où il reste hors du mesh jusqu'à ce qu'un nouveau micrologiciel soit flashé ou qu'il soit réinitialisé. Avec le chargeur de démarrage 2.6.0 et ultérieur, il démarre le micrologiciel installé après 6 minutes sans activité de mise à jour. Affiché uniquement pour les nœuds nRF52 |
| Éteindre | Met le nœud hors tension |
| Réinitialisation d'usine | Rétablit chaque réglage à sa valeur d'usine |
| Réinitialisation de la base de nœuds | Efface la base de données des nœuds. Cette boîte de dialogue comporte un interrupteur **Conserver les favoris ?** |

> ⚠️ **Attention :** la réinitialisation d'usine efface tous les réglages, canaux et clés, et ne peut pas être annulée. Avant de réinitialiser, utilisez **Exporter la configuration** pour enregistrer les réglages du nœud et **Sauvegarder les clés** sur l'écran Sécurité pour enregistrer ses clés, afin de pouvoir les restaurer ensuite.

### Sauvegarde et restauration

**Paramètres → Sauvegarde et restauration** écrit toute la configuration du nœud connecté dans un fichier avec
**Exporter la configuration**, et relit un fichier enregistré avec **Importer la configuration**.
Les réglages de gestion du trafic sont exportés mais non appliqués à l'importation. Exportez avant une réinitialisation d'usine,
ou pour copier la configuration d'un nœud sur un autre. La section n'est affichée que pour votre propre
nœud, pas pour l'administration à distance.

La même section sauvegarde les données de l'application elle-même pour un nœud : ses messages et ses nœuds tels qu'ils sont stockés dans
l'application, et non les réglages du nœud.

- **Sauvegarder les données de l'application** enregistre ces données dans un fichier nommé d'après le nœud et la date. Elle contient aussi les randonnées avec leurs photos, les résultats mémorisés du planificateur, l'historique des appareils, les zones de propagation enregistrées, les couches de carte importées ainsi que les conversations et la mémoire de l'assistant. La restauration les ajoute sans supprimer les autres (la liste des résultats du planificateur et l'historique du même appareil sont repris de la sauvegarde). Les cartes téléchargées, le relief, les bâtiments et les modèles n'y sont pas inclus.
- **Restaurer les données de l'application** remplace les messages et les nœuds de l'application pour ce nœud par une sauvegarde, après confirmation.
  confirmation. Elle accepte une sauvegarde intacte de cette version de l'application ou d'une version plus ancienne, mais pas
  d'une version dotée d'une base de données plus récente.
  La restauration prend effet après que vous avez redémarré l'application et reconnecté ce nœud.

Les deux actions déconnectent d'abord le nœud, après demande, et agissent sur les données du nœud qui était connecté.
Sans nœud connecté, elles agissent sur le nœud connecté le plus récemment.
Elles restent désactivées, avec la ligne *Connectez d'abord une radio. Il n'y a pas encore de données de l'application à sauvegarder ou à restaurer.*,
tant que l'application n'a pas enregistré de données pour un nœud.

### Avancé

**Paramètres → Avancé** regroupe les outils qui lisent ou réécrivent l'état local, et n'est également affiché que pour votre propre nœud :
**Mise à jour du micrologiciel** sur le matériel compatible OTA, **Nettoyer la base de nœuds**, **Serveur TAK**,
**Découverte locale du mesh** et le **Panneau de débogage**.

#### Nettoyer la base de nœuds

Élimine des nœuds de votre base de données de nœuds — de la copie de l'application *et* de celle du nœud,
donc ce n'est pas un simple nettoyage d'affichage. Les deux filtres se combinent au lieu d'agir séparément ; l'écran l'indique comme
*Les sélections s'ajoutent*.

- **Nettoyer les nœuds vus pour la dernière fois il y a plus de N jours** — toujours appliqué. Le curseur va de 7 jours à 365 et commence à 30 ; avec
  **Nettoyer uniquement les nœuds inconnus** activé, son minimum descend à 0.
- **Nettoyer uniquement les nœuds inconnus** — restreint la même purge aux nœuds n'ayant jamais envoyé leurs informations d'utilisateur. La limite d'âge
  s'applique toujours en plus.

L'écran liste les nœuds placés en file de suppression à mesure que vous modifiez les filtres. **Nettoyer maintenant** exécute la purge,
après une confirmation supplémentaire, et elle ne peut pas être annulée. Les nœuds favoris, les nœuds ignorés
et les nœuds dont une clé publique a été entendue au cours des sept derniers jours
ne sont jamais supprimés, quels que soient les filtres — c'est pourquoi la liste de file peut être plus courte que prévu.

#### Panneau de débogage

Ouvre les onglets **Paquets** et **Journaux de l'application** pour consulter, filtrer et exporter les informations de diagnostic. Voir [Journaux de débogage](debug-logs) pour le parcours complet.

### Paramètres de l'application

La section **Application** de l'écran **Paramètres** configure l'application et non le nœud,
et n'apparaît que lorsque votre propre nœud est sélectionné. Elle contient, dans l'ordre :

- **Autoriser les analyses et les rapports de plantage.** — accepter ou refuser les diagnostics. Version Google Play uniquement.
- **Fournir la position du téléphone au mesh** — partager la position de ce téléphone lorsque le nœud n'a pas de signal GPS.
  Cela nécessite la position précise : si la position approximative est autorisée, l'activer demande la position précise.
  Lorsque le téléphone reste immobile, son GPS se met en veille : après trois positions successives dans la même zone, à la précision avec laquelle votre nœud partage sa position, l'application cesse de demander la localisation jusqu'à ce que le téléphone bouge, et le nœud continue de diffuser la dernière position. Le GPS reste actif lorsqu'aucun canal ne partage de position, à pleine précision, sur le rôle Perdu et retrouvé, ou sur un téléphone sans capteur de mouvement.
- **Codage compact pour le cyrillique** — la façon dont les caractères qui se ressemblent dans les noms sont traités.
- **Langue**, **Thème** et **Unités**. Outre clair, sombre et dynamique, **Thème** propose deux thèmes **noir et blanc** (clair : fond blanc et texte sombre, sombre : fond noir et texte clair).
  Dans ces thèmes, tout l'intérieur de l'application est en nuances de gris, y compris le signal, les graphiques, les couleurs des nœuds et la carte. Les boîtes de dialogue et les menus peuvent encore afficher quelques couleurs. **Unités** est métrique, impérial, ou suit le système, et est l'entrée vers laquelle [Unités et paramètres régionaux](units-and-locale) vous renvoie.
- **Afficher les horodatages complets des messages**.
- **Limite du cache de la base de données des appareils**, qui fixe le nombre de bases de données de radios conservées sur cet appareil. Au-delà de la limite, la base de la radio la moins récemment utilisée est supprimée, messages compris.
- **Exporter les paquets de test de portée**, **Exporter tous les paquets** et **Exporter la base de données des nœuds**. Les deux fichiers de paquets se terminent par les colonnes **link**, **connected** et **replay** : le mode de connexion de la radio, le début de cette connexion et si la radio a reçu le paquet avant que l'application ne se connecte. Elles sont vides pour les lignes enregistrées par une version antérieure à 2.8.7.
- **Disposition des nœuds** — le niveau de détail de chaque ligne de la liste des nœuds.
- **Configuration Wi-Fi pour mPWRD-OS** — voir [Connexions](connections).
- **Filtre de messages** — masque les messages entrants qui contiennent les mots que vous indiquez.
  Sans mot configuré, il ne fait rien.
- **IA système** — n'apparaît que là où les fonctions de l'application sont disponibles ;
  voir [Fonctions de l'application](app-functions).

Une section **Autorisations** se trouve au-dessus de **Application**, afin qu'un utilisateur ayant sauté une autorisation pendant l'accueil
puisse y revenir. **Informations** se trouve en dessous, avec **Afficher l'introduction**, **Notifications de l'application**,
**Paramètres système**, **À propos**, la version de l'application, et **Chirpy Hop**, le jeu de course.
**Aide et documentation** clôt l'écran.

### À propos

**Paramètres → À propos** présente l'identité de l'application elle-même plutôt que celle du nœud,
en trois sections :

- **Qu'est-ce que MT_SW ?** — une brève description du projet.
- **Applications** — s'ouvre avec **Besoin de matériel ?**, un carrousel tournant d'appareils populaires qui renvoie vers l'endroit où en acheter un.
  Il affiche aussi le dépôt GitHub, la version de l'application en cours et les
  **Remerciements** (voir la section suivante).
- **Informations sur le projet** — liens vers le site web, vers cette documentation,
  et vers la licence GNU GPL v3 sous laquelle l'application est publiée.

Le pied de page indique le droit d'auteur et précise que l'application est un logiciel libre sans garantie, que vous pouvez redistribuer sous la même licence.

### Remerciements

Accessible depuis **À propos**, cette liste présente chaque bibliothèque open source livrée avec l'application, avec sa licence,
générée à la compilation par AboutLibraries.

### Dépannage de l'administration à distance

- **« Impossible de joindre le nœud — réessayez ou rapprochez-vous. »** La cible est peut-être hors de portée ou hors ligne, ou elle ne liste pas la clé publique de votre nœud comme clé d'administration. Vérifiez les entrées **Clé d'administration** sur le nœud cible.
- **« Connectez une radio pour administrer les nœuds distants. »** Votre propre nœud n'est pas connecté. Reconnectez-le depuis l'écran [Connexions](connections).
- **Modifications non appliquées** — certains réglages nécessitent un redémarrage pour prendre effet. Essayez l'action Redémarrer après l'enregistrement.

## Sujets connexes

- [Paramètres — Radio et utilisateur](settings-radio-user) — réglages principaux du nœud et du profil utilisateur
- [Référence de configuration des modules](https://meshtastic.org/docs/configuration/module) — documentation détaillée des modules sur meshtastic.org
- [FAQ](https://meshtastic.org/docs/faq/) — questions courantes sur meshtastic.org
