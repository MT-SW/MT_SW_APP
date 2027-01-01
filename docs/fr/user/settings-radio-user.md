---
title: Paramètres — Radio et utilisateur
parent: Guide de l'utilisateur
nav_order: 7
last_updated: 2026-12-18
description: Configurer le matériel de votre nœud, les préréglages LoRa, le profil utilisateur, le partage de position, la gestion de l'énergie et la sécurité.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Paramètres — Radio et utilisateur

Configurez l'identité utilisateur de votre nœud, la région et les paramètres LoRa, le comportement de position et d'énergie, la connectivité réseau et Bluetooth, ainsi que les réglages de sécurité.

## Fonctionnement de ces écrans

Tout se trouve sur l'écran **Paramètres**. **Utilisateur**, **LoRa**, **Canaux** et **Sécurité** y figurent directement,
sous **Configuration**. **Appareil**, **Position**, **Énergie**, **Réseau**, **Affichage** et **Bluetooth** se trouvent
un niveau plus bas, sous **Paramètres → Configuration de l'appareil**. **Réseau** n'apparaît que sur les nœuds dotés
de Wi-Fi ou d'Ethernet, et **Bluetooth** uniquement sur les nœuds dotés de Bluetooth.

Le champ **Rechercher dans les paramètres**, en haut de l'écran **Paramètres**, trouve un réglage par son nom, sa description
ou un terme associé, comme *ttl* pour **Limite de sauts**. Choisir un résultat ouvre l'écran qui contient le réglage,
défile jusqu'à lui et le met en évidence un instant. Pendant que vous administrez un nœud distant,
les résultats excluent les paramètres propres à ce téléphone.

Sans nœud connecté, les écrans s'ouvrent quand même et affichent les derniers réglages lus depuis votre propre nœud,
sous la ligne *Connectez une radio pour modifier ces réglages.* Les commandes restent désactivées
tant qu'un nœud n'est pas connecté.

Les réglages utilisent les commandes standard : listes déroulantes, interrupteurs et curseurs :

| Commande | Capture d'écran |
|---------|------------|
| Liste déroulante | ![Un réglage en liste déroulante, déplié pour afficher la liste de ses options](../../assets/screenshots/settings_dropdown.png) |
| Interrupteur | ![Un réglage en interrupteur, sur la position activée](../../assets/screenshots/settings_switch.png) |
| Curseur | ![Un réglage en curseur, avec sa valeur numérique actuelle affichée](../../assets/screenshots/settings_slider.png) |

## Réglages utilisateur

### Profil utilisateur

Dans **Paramètres → Utilisateur**. L'écran affiche aussi l'**Identifiant du nœud** et le **Modèle matériel**, en lecture seule.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Radioamateur titulaire d'une licence (Ham) | Activez si vous détenez une licence de radioamateur. L'activation passe par une boîte de dialogue de confirmation, car le mode sous licence supprime les clés de chiffrement des canaux et envoie tout le trafic en clair. Sur un firmware qui signe les paquets, le résumé indique qu'une NodeInfo signée lie votre indicatif à la clé de votre nœud sans prouver que vous détenez la licence, et que la signature détecte les modifications sans rendre le trafic privé ni empêcher le rejeu. Sur votre propre nœud, **Nom long** est alors renommé **Indicatif** (jusqu'à 7 caractères), et un **Nom long** distinct et facultatif est ajouté après l'indicatif. Via l'administration à distance, le champ reste **Nom long** | Désactivé |
| Nom long | Le nom que diffuse votre nœud. Jusqu'à 24 octets sur un firmware 2.8 ou plus récent, et 39 sur un firmware plus ancien. Pour renommer un autre nœud uniquement sur cet appareil, voir [Noms d'affichage](nodes#noms-daffichage) | Défini par le firmware |
| Nom court | Jusqu'à quatre caractères | Défini par le firmware |
| Message d'état | Un court texte libre et public, affiché par les autres nœuds à côté du vôtre, jusqu'à 80 octets, effacé avec le **✕** dans le champ. Le nœud le diffuse dans le mesh lorsque vous le changez, puis à nouveau toutes les 12 heures. Nécessite un firmware 2.7.20 ou plus récent, et n'apparaît pas sur les autres | Vide |
| Non joignable | Marque le nœud comme non surveillé ou comme infrastructure, un nœud à qui personne ne devrait tenter d'écrire. Cette application l'affiche avec une icône dans la liste des nœuds. Un firmware 2.6.9 ou plus récent est nécessaire pour le modifier | Désactivé |

### Appliquer les modifications

Le pied de page apparaît dès que vous changez quelque chose. **Annuler** abandonne la modification, et l'autre bouton l'écrit dans le nœud : il affiche **Enregistrer et redémarrer** sur les écrans que le firmware applique avec un redémarrage — Position, Réseau, Bluetooth, Sécurité et la plupart des écrans de modules — et **Enregistrer** partout ailleurs.

Le message d'état s'enregistre avec le même **Enregistrer**, mais il ne redémarre jamais le nœud — et, comme le reste de cet écran,
il peut être modifié sur un nœud distant que vous administrez. Pour votre propre nœud, il existe un raccourci lorsqu'il est connecté :
appuyez longuement sur votre nœud dans la [liste des nœuds](nodes.md)
et choisissez **Mettre à jour le statut**.
Les anciens firmwares et un nœud déconnecté n'ont pas de raccourci : le champ lui-même reste le moyen d'y accéder.

## Configuration de l'appareil

Dans **Paramètres → Configuration de l'appareil → Appareil**. Ces réglages définissent le rôle du nœud dans le mesh et le comportement de son matériel local.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Broche GPIO du bouton / Broche GPIO du buzzer | Avancé : les broches auxquelles sont reliés le bouton utilisateur et le buzzer PWM | 0 (valeur de la carte) |
| Rôle de l'appareil | Comportement du nœud : **Client**, **Client silencieux**, **Client caché**, **Client de base**, **Routeur**, **Routeur tardif**, **Traqueur**, **Capteur**, **TAK**, **TAK Tracker** ou **Objets trouvés et perdus**. La description du rôle choisi apparaît sous le champ. Choisir **Routeur** ou **Routeur tardif** ouvre une boîte de dialogue où vous confirmez avoir lu les consignes sur les rôles avant que **Accepter** ne devienne disponible | Client |
| Désactiver le voyant de battement | Contrôle le voyant d'état clignotant. Malgré le libellé, l'interrupteur est activé lorsque le voyant clignote | Activé (le voyant clignote) |
| Double appui comme bouton | Traite un double appui sur un accéléromètre compatible comme un appui sur le bouton | Désactivé |
| Intervalle de diffusion des infos du nœud | La fréquence à laquelle le nœud se réannonce. Une liste déroulante d'intervalles fixes : **Non défini**, puis de 3 à 72 heures | 3 heures |
| Mode de rediffusion | Les paquets que le nœud relaie : **Tous**, **Tous sans décodage**, **Local uniquement**, **Connus uniquement**, **Aucun** ou **Ports principaux uniquement**. La description du mode choisi apparaît sous le champ. **Aucun** n'est pas autorisé avec les rôles Routeur | Tous |
| Fuseau horaire | Chaîne de fuseau horaire POSIX pour les dates sur l'écran du nœud et dans son journal. **Utiliser le fuseau horaire de cet appareil** la remplit à partir du téléphone ou de l'ordinateur qui fait tourner l'application, et le **✕** l'efface | Vide |
| Ping ad hoc par triple clic | Envoie une position sur le canal principal lorsque le bouton utilisateur est pressé trois fois | Activé |

## Configuration LoRa

Dans **Paramètres → LoRa**. Ces réglages déterminent où et comment le nœud émet. La région, le préréglage et les réglages de modem manuels se trouvent sur la carte **Options**. Les autres sont sur **Avancé**.

> ⚠️ **Important :** Fonctionner sans la bonne région peut enfreindre la réglementation radio locale. Voir le [guide de configuration de la région](https://meshtastic.org/docs/getting-started/initial-config) sur meshtastic.org pour plus de détails.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Largeur de bande (kHz) | Mode manuel uniquement : la largeur de bande du canal en kHz, saisie directement. Sur la région 2,4 GHz, l'application propose à la place une liste des largeurs de bande prises en charge par votre nœud, en tête de laquelle figure **Par défaut (812,5 kHz)**. Une valeur enregistrée absente de cette liste apparaît comme *Non prise en charge* et bloque l'enregistrement jusqu'à ce que vous en choisissiez une prise en charge | Selon le préréglage |
| Taux de codage | Mode manuel uniquement : de 5 à 8, le dénominateur de 4/n. Plus de redondance coûte du temps d'antenne | Selon le préréglage |
| Remplacement du taux de codage | Mode préréglage uniquement, firmware 2.7.18 ou plus récent : relève le taux de codage du préréglage pour une meilleure correction d'erreurs, tout en conservant sa largeur de bande et son facteur d'étalement. Seuls les taux supérieurs à celui du préréglage sont proposés, et un préréglage déjà à 4/8 n'en a aucun. Les nœuds sur le même préréglage s'entendent toujours, mais chaque paquet prend plus de temps en l'air et consomme davantage du cycle d'utilisation. Passer à un préréglage qui satisfait déjà le remplacement rétablit la valeur par défaut du préréglage | Valeur par défaut du préréglage |
| Remplacement de la fréquence | Remplace directement la fréquence de fonctionnement calculée, en MHz. Il ne décale pas la valeur calculée. Tant qu'il vaut 0, le champ affiche la fréquence calculée avec **Auto** à côté | 0 (utiliser la valeur calculée) |
| Créneau de fréquence | Le créneau à utiliser dans la bande de la région. À 0, la région le choisit, généralement d'après le nom du canal principal, et le champ affiche ce créneau avec **Auto** à côté | 0 (automatique) |
| Limite de sauts | Combien de fois un message peut être répété avant de cesser d'être transmis, de 0 à 7 | 3 |
| Ignorer MQTT | Rejette les paquets reçus par MQTT plutôt que par voie radio. Le firmware l'active automatiquement lorsque vous choisissez une région soumise à une limite de cycle d'utilisation — les bandes UE, la Thaïlande et l'Ukraine 433 | Désactivé, jusqu'au choix d'une région limitée en cycle d'utilisation |
| Autoriser MQTT | Autorise les passerelles à transmettre vos paquets vers MQTT | Désactivé |
| Ignorer le cycle d'utilisation | Ignore la limite de cycle d'utilisation de la région. Illégal dans la plupart des régions ; activez-le uniquement là où votre licence l'autorise | Désactivé |
| Ventilateur de l'amplificateur désactivé | Éteint le ventilateur de l'amplificateur de puissance. N'apparaît que sur le matériel qui en possède un | Désactivé |
| Préréglages | Compromis entre vitesse et portée, listés par nom complet, comme **Longue portée - Rapide**. Voir [Préréglages de modem](#préréglages-de-modem) | Long Fast. Lorsqu'un nœud sous firmware 2.8 ou plus récent est réglé pour la première fois sur la région États-Unis, l'application choisit Long Turbo |
| Région | Région réglementaire pour les bandes de fréquences. Vous devez la définir avant d'émettre. Sur un firmware 2.8 ou plus récent, la première région définie crée aussi la clé d'identité du nœud et lui attribue un nouveau numéro de nœud | Non défini (à configurer) |
| Gain de réception renforcé | Gain de réception supplémentaire sur les radios SX126x ; consomme un peu de courant | Activé |
| Facteur d'étalement | Mode manuel uniquement : de 5 à 12. Plus il est élevé, plus la portée est grande, mais plus le débit est lent. Sur les radios SX127x (RF95), le firmware n'accepte ni 5 ni 6 et utilise 11 à la place | Selon le préréglage |
| Émission activée | Désactiver ce réglage fait du nœud un appareil en réception seule | Activé |
| Puissance d'émission | En dBm. 0 utilise la puissance maximale autorisée dans la région, ce qui convient à la plupart des nœuds | 0 (maximum de la région) |
| Mode transparent | Fait du nœud un modem LoRa brut pour un autre programme, comme meshtasticd. L'application demande une confirmation avant de l'activer, car la messagerie, les positions, les mises à jour des nœuds et l'administration à distance ne fonctionnent plus depuis l'application tant qu'il est activé. Vous ne pouvez le modifier que sur le nœud auquel vous êtes connecté ; un nœud distant qui l'a activé l'affiche en lecture seule, car l'administration à distance n'atteint pas un nœud en mode transparent. Un firmware qui ne le prend pas en charge ignore le réglage, et l'enregistrement le signale. Voir [Mode transparent](connections#mode-transparent) | Désactivé |
| Utiliser le préréglage | Désactivez-le pour régler **Facteur d'étalement**, **Taux de codage** et **Largeur de bande** à la main, au lieu de les prendre du préréglage de modem | Activé |

La liste des préréglages est aussi filtrée selon ce que votre région autorise légalement : un préréglage autorisé dans une région
n'apparaît donc pas dans une autre. Changer de région peut donc rendre votre préréglage actuel illégal — l'application le corrige
pour vous, en passant au préréglage par défaut de la région plutôt que de laisser un réglage inutilisable en place.
La liste des régions elle-même est filtrée selon ce que votre firmware prend en charge : les régions ajoutées en 2.8
n'apparaissent donc que sur la version 2.8 ou plus récente, aux côtés de la région déjà définie sur le nœud.

Certaines régions sont des attributions de radioamateur dont les préréglages ne peuvent être utilisés que par les opérateurs titulaires d'une licence. Sur un firmware 2.8 ou plus récent, l'application connaît ces régions et grise toute la liste **Préréglages** tant que **Radioamateur titulaire d'une licence (Ham)** n'est pas activé pour le nœud que vous configurez ; le texte sous le champ l'indique pendant qu'il est grisé.

### Préréglages de modem

Les préréglages Lite, Narrow, Medium Turbo et Tiny nécessitent un firmware 2.8 ou plus récent — l'application les masque sur les nœuds plus anciens.

Ce tableau utilise les noms courts. La liste **Préréglages** les écrit en entier, comme **Longue portée - Rapide**, **Courte portée - Turbo** et **Lite - Lent**.

Les valeurs de **Limite SNR** sont négatives à dessein. LoRa peut décoder des signaux *sous* le plancher de bruit ; une limite plus négative signifie donc que le préréglage tolère un signal plus faible et plus bruité (donc plus de portée). Voir [Comment fonctionne le mesureur de signal](signal-meter) pour l'explication complète.

| Préréglage | Portée | Vitesse | Limite SNR | Idéal pour |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbit/s | −7,5 dB | Zone urbaine dense avec vue dégagée ; applications très gourmandes en données |
| Short Fast | ~3 km | 10,9 kbit/s | −7,5 dB | Quartiers urbains ; bâtiments à quelques pâtés de maisons |
| Short Slow | ~5 km | 6,25 kbit/s | −10 dB | Courte portée en périphérie ; densité de bâtiments moyenne |
| Medium Fast | ~5 km | 3,52 kbit/s | −12,5 dB | Zones périurbaines ; densité de bâtiments moyenne |
| Medium Slow | ~8 km | 1,95 kbit/s | −15 dB | Périurbain/rural ; portée moyenne à débit plus lent |
| Long Turbo | ~10 km | 1,34 kbit/s | −17,5 dB | Portée proche de Long Fast mais avec une bande passante de 500 kHz ; débit plus élevé |
| Long Fast | ~10 km | 1,1 kbit/s | −17,5 dB | **Usage général (par défaut)** — portée et vitesse équilibrées |
| Long Moderate | ~20 km | 0,34 kbit/s | −17,5 dB | Rural avec un peu de relief ; usage occasionnel |
| Lite Fast | ~5 km | 1,76 kbit/s | −12,5 dB | Bande SRD UE 866 MHz (bande passante 125 kHz) ; comparable à Medium Fast |
| Lite Slow | ~10 km | 0,98 kbit/s | −15 dB | Bande SRD UE 866 MHz (bande passante 125 kHz) ; comparable à Long Fast |
| Narrow Fast | ~5 km | 2,28 kbit/s | −7,5 dB | Bande UE 868 MHz (bande passante 62,5 kHz) ; évite les interférences avec d'autres appareils |
| Narrow Slow | ~10 km | 1,30 kbit/s | −10 dB | Bande UE 868 MHz (bande passante 62,5 kHz) ; comparable à Long Fast |
| Medium Turbo | ~5 km | 7,0 kbit/s | −12,5 dB | Comme Medium Fast mais avec une bande passante de 500 kHz ; pas légal dans toutes les régions. Nécessite un firmware 2.8 ou plus récent |
| Tiny Fast | ~10 km | 0,68 kbit/s | −7,5 dB | Bandes radioamateur qui limitent la largeur de bande occupée ; ces préréglages utilisent 15,6 kHz. Nécessite un firmware 2.8 ou plus récent, une radio SX126x ou SX127x et un TCXO de ±5 ppm ou mieux |
| Tiny Slow | ~20 km | 0,33 kbit/s | −10 dB | Mêmes restrictions de bande que Tiny Fast, portée plus longue. Mêmes exigences de firmware, de nœud et de TCXO |
| Long Slow | ~30 km | 0,18 kbit/s | −20 dB | Obsolète. Toujours sélectionnable, mais pourra être retiré d'un futur firmware |
| Very Long Slow | ~40+ km | 0,09 kbit/s | −20 dB | Obsolète. Le firmware 2.6.5 et plus récent ne le prend plus en charge |

#### Choisir un préréglage de modem

Le préréglage de modem règle le compromis fondamental entre **portée** et **débit** :

- **Les préréglages plus lents** utilisent davantage d'étalement, ce qui permet de décoder des signaux plus faibles (limite SNR plus basse). Cela signifie une plus grande portée mais moins d'octets par seconde.
- **Les préréglages plus rapides** transportent plus de données par émission, mais exigent un signal plus fort pour être décodés.

**Conseils pratiques :**

- **Mesh urbain (beaucoup de nœuds, courtes distances) :** utilisez **Long Fast** (par défaut) ou **Short Fast**. Une vitesse plus élevée réduit l'encombrement du temps d'antenne lorsque de nombreux nœuds partagent le canal.
- **Mesh rural ou épars (peu de nœuds, longues distances) :** utilisez **Long Moderate**. La portée compte davantage que la vitesse lorsque les nœuds sont éloignés.
- **Conformité réglementaire UE 866/868 MHz :** utilisez **Lite Fast**, **Lite Slow**, **Narrow Fast** ou **Narrow Slow** — ils sont optimisés pour les bandes SRD UE et 868 MHz, avec des largeurs de bande plus étroites.
- **Liaisons d'infrastructure fixes :** utilisez **Short Turbo** ou **Long Turbo** pour des liaisons point à point dédiées, avec de bonnes antennes et une vue dégagée.
- **Environnements mixtes :** restez sur **Long Fast** — c'est le réglage communautaire par défaut, et il assure la compatibilité avec les autres nœuds de votre région.

Tous les nœuds d'un même canal doivent utiliser le même préréglage de modem. Des nœuds aux préréglages différents ne peuvent pas communiquer, même s'ils partagent la même fréquence et la même clé de chiffrement.

Les estimations de portée du tableau [Préréglages de modem](#préréglages-de-modem) supposent un terrain plat et des antennes modestes. L'avantage d'altitude (sommet de colline, toit) augmente nettement la portée effective. Un routeur bien placé en Long Fast peut souvent surpasser un nœud au niveau du sol en Long Slow.

## Configuration de l'affichage

Dans **Paramètres → Configuration de l'appareil → Affichage**. Ces réglages contrôlent **l'écran du nœud**, et non celui de l'application.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Horloge 12 heures | Affiche l'heure du nœud au format 12 heures plutôt que 24 heures | Désactivé |
| Toujours pointer au nord | Affiché uniquement pour un nœud sous firmware plus ancien que 2.7.1, ou tant que le réglage reste activé. Les firmwares 2.7.1 et plus récents l'ignorent : le style de boussole se choisit sur le nœud, dans son menu **Boussole** | Désactivé |
| Titre en gras | Affiche le texte des titres de l'écran en gras | Désactivé |
| Intervalle du carrousel | La fréquence à laquelle le nœud passe seul à son écran suivant : **Non défini** (jamais), ou de 15 secondes à 15 minutes | Non défini |
| Orientation de la boussole | Décalage de rotation rose des vents : **0°**, **90°**, **180°** ou **270°**, chacun avec une variante **Inversée** | 0° |
| Mode d'affichage | Disposition de l'écran : **Disposition par défaut 128x64**, **Optimisée pour les écrans 2 couleurs**, **Barre supérieure inversée pour les écrans 2 couleurs** ou **Écrans TFT couleur intégrale** | Par défaut, ou couleur sur les nœuds dotés d'un écran couleur |
| Unités d'affichage | **Métrique** ou **Impérial** sur l'écran du nœud | Métrique |
| Retourner l'écran | Retourne l'affichage pour un montage inversé | Désactivé |
| Noms de nœuds longs | Affiche les noms complets des nœuds sur l'écran du nœud au lieu des noms courts. Affiché pour les firmwares 2.7.13 et plus récents | Désactivé |
| Bulles de messages | Dessine les messages de l'écran du nœud sous forme de bulles. Affiché pour les firmwares 2.7.19 et plus récents | Activé pour un écran couleur de 200 pixels ou plus, sinon désactivé |
| Type d'OLED | Remplace la détection automatique de l'OLED : **Détecter automatiquement**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** ou **SH1107 tourné** | Détecter automatiquement |
| Écran allumé pendant | Durée d'éclairage de l'écran après un appui sur un bouton ou la réception d'un message : de 15 secondes à 1 heure, ou **Toujours allumé** | 10 minutes |
| Réveiller l'écran au toucher ou au mouvement | Allume l'écran lorsque le nœud est touché ou déplacé. Nécessite un accéléromètre | Désactivé |

## Configuration de la position

Dans **Paramètres → Configuration de l'appareil → Position**. Ces réglages déterminent d'où vient la position du nœud et à quelle fréquence elle est partagée.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Intervalle de diffusion | Le délai maximal sans diffusion de position du nœud : **Non défini**, ou de 1 minute à 72 heures | 1 heure |
| Position fixe | Diffuse une **Latitude**, une **Longitude** et une **Altitude** saisies à la main au lieu d'un point GPS en direct. **Définir depuis la position de cet appareil** les remplit à partir du téléphone ou du navigateur qui fait tourner l'application. Sur Android, quand l’application n’a pas accès à la position précise, elle le demande d’abord et vous choisissez précise ou approximative. Le bouton qui définit la position fixe à partir de votre position fonctionne désormais aussi sur ordinateur. | Désactivé |
| Broche GPIO d'activation GPS / Broche GPIO de réception GPS / Broche GPIO d'émission GPS | Avancé : les broches auxquelles est relié un module GPS additionnel. Masquées sur les cartes dont le fabricant a câblé le GPS, sauf si une broche contient déjà une valeur | 0 |
| Mode GPS | **Activé**, **Désactivé** ou **Absent**. Masqué lorsque **Position fixe** est activée | Selon le matériel |
| Distance minimale | En mètres. Avec **Position intelligente** activée, distance à parcourir avant qu'une diffusion soit envisagée | 100 m |
| Intervalle minimal | Avec **Position intelligente** activée, le délai le plus court entre deux diffusions une fois la distance atteinte | 5 minutes |
| Indicateurs de position | Un groupe de cases à cocher qui choisit les champs transmis avec une position, comme l'altitude, sa référence et sa précision, les satellites visibles et l'horodatage | **Altitude**, **Altitude par rapport au niveau de la mer**, **Vitesse du véhicule**, **Cap du véhicule**, **DOP**, **Nombre de satellites** |
| Position intelligente | Diffuse selon le déplacement plutôt que uniquement selon l'horloge | Activé |
| Intervalle de mise à jour | La fréquence à laquelle le nœud demande un point à son GPS. Masqué lorsque **Position fixe** est activée | 2 minutes |

## Configuration de l'énergie

Dans **Paramètres → Configuration de l'appareil → Énergie**. Ces réglages arbitrent entre autonomie de la batterie et disponibilité.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Correction du multiplicateur ADC | Active une correction manuelle des mesures de tension de batterie | Désactivé |
| Correction ADC | Le facteur de correction lui-même, affiché uniquement lorsque la correction est activée | — |
| Adresse I2C INA_2XX de la batterie | Adresse d'un capteur de puissance externe de la série INA, s'il est installé | 0 |
| Temps d'éveil minimal | Le temps le plus court pendant lequel le nœud reste éveillé une fois réveillé | 10 secondes |
| Économie d'énergie | Dormir autant que possible. Sur les rôles Traqueur et Capteur, cela inclut la radio LoRa. Déconseillé pour un nœud utilisé avec l'application, ou sans bouton utilisateur | Désactivé |
| Arrêt en cas de coupure d'alimentation | Délai après la coupure de l'alimentation externe avant que le nœud ne s'éteigne. **Non défini** le désactive, et les valeurs inférieures à 30 secondes sont portées à 30 | Non défini |
| Durée de veille profonde | Durée de l'état de veille le plus profond | — |
| Durée d'attente Bluetooth | Temps d'attente d'une connexion d'un téléphone avant de se mettre en veille | 1 minute |

## Configuration réseau

Dans **Paramètres → Configuration de l'appareil → Réseau**, sur les nœuds dotés de Wi-Fi ou d'Ethernet.
Lorsque le nœud est sur un réseau, une carte **Connexions actuelles :** en haut affiche son **IP Wi-Fi :** ou **IP Ethernet :**.

> ⚠️ **Attention :** Activer **WiFi activé** ou **Ethernet activé** coupe la connexion Bluetooth entre votre téléphone et le nœud. Reconnectez-vous ensuite par le réseau depuis l'écran [Connexions](connections), ou désactivez à nouveau le Wi-Fi depuis l'écran du nœud ou en USB. L'enregistrement de cet écran redémarre toujours le nœud.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Mode d'adresse | **DHCP**, ou **Statique** avec les quatre champs d'adresse qui suivent | DHCP |
| Ethernet activé | Utilise une connexion filaire. Affiché uniquement sur le matériel équipé d'Ethernet | Désactivé |
| IP / Passerelle / Masque de sous-réseau / DNS | L'adresse statique, affichée uniquement lorsque **Mode d'adresse** vaut **Statique** | — |
| Serveur NTP | Serveur de synchronisation de l'heure | `meshtastic.pool.ntp.org` |
| Mot de passe | Mot de passe du réseau. N'apparaît qu'une fois **WiFi activé** activé | — |
| Serveur Rsyslog | Serveur de journalisation distant | — |
| SSID | Nom du réseau auquel se connecter. N'apparaît qu'une fois **WiFi activé** activé. **Choisir un réseau Wi-Fi dans la liste** affiche les réseaux 2,4 GHz autour du téléphone ou de l'ordinateur (le réseau actuel est en tête, un cadenas signale les réseaux protégés par un mot de passe). Après avoir choisi un réseau protégé, une fenêtre séparée demande le mot de passe, et après **Connecter**, la radio reçoit aussitôt le réseau et le mot de passe et le rejoint (comme **Envoyer**) ; un réseau sans mot de passe se connecte aussitôt. L'application ne lit jamais les mots de passe enregistrés du téléphone. **Scanner un code QR Wi-Fi** le remplit ainsi que **Mot de passe** à partir d'un code QR Wi-Fi standard ; sur Android, approcher le téléphone d'une étiquette NFC Wi-Fi pendant que cet écran est ouvert les remplit de la même façon, et l'application propose d'ouvrir les paramètres système si le NFC est désactivé | — |
| Diffusion UDP | Partage le trafic du mesh avec les autres nœuds sur le réseau local | Désactivé |
| WiFi activé | Connecte le nœud au Wi-Fi | Désactivé |

![Configuration réseau avec une adresse IPv4 statique saisie](../../assets/screenshots/settings_ipv4_field.png)

## Configuration Bluetooth

Dans **Paramètres → Configuration de l'appareil → Bluetooth**, sur les nœuds dotés de Bluetooth.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Bluetooth activé | Active ou désactive le Bluetooth du nœud | Activé, sauf sur certains nœuds à écran couleur |
| Code PIN fixe | Code PIN d'appairage, utilisé avec **PIN fixe**. Doit comporter six chiffres entre 100000 et 999999 ; un zéro en tête n'est pas autorisé. Le champ devient rouge et **Enregistrer** reste désactivé lorsque vous avez modifié le PIN en une valeur invalide, ou lorsque **Mode d'appairage** vaut **PIN fixe** et que le PIN est invalide | 123456 |
| Mode d'appairage | **PIN aléatoire**, **PIN fixe** ou **Sans PIN (Just Works)** | **PIN aléatoire** sur les nœuds dotés d'un écran, **PIN fixe** sur ceux qui n'en ont pas |

## Configuration de la sécurité

Dans **Paramètres → Sécurité**. L'écran est organisé en cartes : **Authenticité des paquets**, **Clé de message direct** (la paire de clés de votre nœud), **Clés d'administration**, **Journaux** et **Administration**.

| Réglage | Description | Par défaut |
|---------|-------------|---------|
| Clé d'administration | Clés publiques autorisées à administrer ce nœud à distance, jusqu'à trois | Aucune |
| Sauvegardes de clés | Enregistre une sauvegarde chiffrée des clés du nœud sur ce téléphone. Uniquement pour votre propre nœud, et non dans l'application bureau | — |
| Journaux de débogage | Diffuse en direct les journaux de débogage sur le port série, et consulte et exporte les journaux du nœud, avec les positions masquées, via Bluetooth | Désactivé |
| Supprimer la sauvegarde des clés | Supprime la sauvegarde des clés enregistrée sur ce téléphone | — |
| Appareil géré | Verrouille toute la liste Configuration, pas seulement les canaux — chaque réglage du nœud devient en lecture seule et seul un administrateur peut rien modifier. Sélectionnable uniquement lorsqu'une **Clé d'administration** contient une clé de 32 octets, et l'enregistrement sans clé d'administration de 32 octets l'éteint. L'application ne vérifie que la longueur : assurez-vous qu'un appareil administrateur détient la clé privée correspondante avant de l'activer. Si toutes les clés d'administration sont perdues, la seule récupération est d'effacer le nœud avec le [Web Flasher](https://flasher.meshtastic.org) | Désactivé |
| Clé privée | La clé privée de votre nœud (à manipuler avec précaution). Masquée lorsque vous consultez un autre nœud par l'administration à distance — le firmware ne l'envoie pas | Générée par le nœud |
| Niveau de protection | Comment sont traités les paquets non signés : **Strict — Exiger l'authentification**, **Équilibré — Préférer l'authentifié** ou **Compatible — Accepter les non signés**. Nécessite un firmware qui prend en charge la signature des paquets ; **Strict** demande une confirmation | Compatible |
| Clé publique | La clé publique de votre nœud (lecture seule) | Dérivée de la clé privée |
| Régénérer la clé privée | Émet une nouvelle paire de clés pour ce nœud, après confirmation. Tous les pairs qui connaissaient votre ancienne clé doivent apprendre la nouvelle | — |
| Restaurer les clés | Réécrit les clés sauvegardées dans le nœud (disponible dès qu'une sauvegarde existe) | — |
| Console série | Console série via l'API Stream | Activé |

### Mode verrouillage

Le verrouillage chiffre le stockage de l'appareil et exige un mot de passe pour chaque connexion.
Il nécessite un firmware compatible ; la ligne n'apparaît pas sinon.

> ⚠️ **Attention :** Il n'existe aucune récupération du mot de passe. Le perdre oblige à effacer l'appareil pour le retrouver,
> ce qui détruit ses clés, ses canaux et ses réglages.

Activer le verrouillage vous demande de définir et confirmer un mot de passe, et de reconnaître qu'**il verrouille le port de débogage
(SWD) sur le matériel où le verrouillage prend effet**. Cette partie n'est pas réversible depuis l'application.
Désactiver plus tard le verrouillage déchiffre le stockage et redémarre l'appareil, mais le port reste verrouillé.
Le rouvrir exige un effacement complet de la puce avec une sonde de débogage, qui détruit tout ce qui se trouve sur l'appareil.

Avec le mot de passe, vous définissez les limites qui mettent automatiquement fin à une session :

| Champ | Ce qu'il fait |
|---|---|
| Démarrages restants | Nombre de démarrages de l'appareil que l'état déverrouillé survit. Commence à 50 |
| Heures avant expiration | Durée de vie de l'état déverrouillé en temps réel |
| Limite de session (minutes) | Limite de durée d'allumage par démarrage pour l'état déverrouillé. 0, la valeur par défaut, signifie aucune limite |

Une fois actif, la ligne affiche *Actif — stockage chiffré, cette connexion authentifiée* lorsqu'il est déverrouillé,
ou *Actif — saisissez votre mot de passe pour déverrouiller cette connexion* lorsqu'il ne l'est pas. **Verrouiller maintenant**
met fin immédiatement à la session en cours. Les mots de passe erronés répétés sont limités par un délai croissant
avant que vous puissiez réessayer.

## Sujets associés

- [Paramètres — Modules et administration](settings-module-admin) — modules optionnels et administration de l'appareil
- [Mesureur de signal](signal-meter) — comment les préréglages de modem influencent les seuils de qualité du signal
- [Configuration LoRa](https://meshtastic.org/docs/configuration/radio/lora) — référence détaillée des réglages LoRa sur meshtastic.org
- [Configuration initiale](https://meshtastic.org/docs/getting-started/initial-config) — guide de configuration de la région sur meshtastic.org
