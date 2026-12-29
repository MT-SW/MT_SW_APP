---
title: Nœuds
parent: Guide de l'utilisateur
nav_order: 4
last_updated: 2026-12-22
description: Parcourir, filtrer et trier les nœuds du mesh — voir les détails, la qualité du signal, les rôles et les actions rapides.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Nœuds

L'écran Nœuds affiche chaque nœud visible sur votre mesh.

## Liste des nœuds

La liste des nœuds affiche chaque nœud que votre nœud a entendu, avec :
- **Nom du nœud** — le nom long du nœud, ou le nom d'affichage que vous lui avez donné (voir [Noms d'affichage](#noms-daffichage))
- **Nom court** — identifiant de 4 caractères
- **Qualité du signal** — SNR, RSSI et un mot de qualité, affichés uniquement pour les nœuds que votre nœud a entendus directement. Dans la disposition Complète, un nœud reçu via un relais affiche ici son nombre de sauts à la place ; un nœud entendu uniquement via MQTT n'affiche ni l'un ni l'autre
- **Dernière écoute** — temps écoulé depuis la dernière communication
- **Distance** — distance estimée (si les positions sont partagées)
- **Altitude** — altitude de la dernière position du nœud, affichée uniquement si cette position en contient une
- **Batterie** — niveau de batterie du nœud distant (si la télémétrie est activée)

### Choisir ce que la liste affiche

La liste a deux densités, à régler dans **Réglages → Disposition des nœuds**. **Complète** affiche chaque champ que le nœud a transmis et masque ceux qu'il n'a pas. **Compacte** fait tenir plus de nœuds à l'écran et vous laisse choisir les champs vous-même — **Alimentation**, **Heure de dernière écoute**, **Heure de dernière écoute relative**, **Distance et cap**, **Sauts**, **Signal (direct uniquement)**, **Canal** et **Appareil et rôle**. L'interrupteur **Métriques d'environnement** s'applique aux deux densités. Un aperçu au-dessus des interrupteurs montre l'effet avant de quitter l'écran.

### Données supplémentaires sous un nœud

La ligne supplémentaire sous chaque nœud comporte trois parties, à activer dans **Réglages → Disposition des nœuds** :

- **Métriques d'environnement** — tension et courant du capteur (issus du paquet de télémétrie environnement ou alimentation ; la tension affichée à côté du pourcentage de batterie n'est pas répétée) en haut, et tous les capteurs météo en dessous (température, humidité, pression, vent, pluie, luminosité, UV et d'autres). Elle prend autant de lignes que nécessaire.
- **Statistiques supplémentaires → Éther** — avec des libellés courts (sans eux si « Icônes seulement » est activé). Un nœud avec un nombre de sauts les affiche uniquement sous forme d'icônes, à droite de la ligne « Sauts », sans ligne supplémentaire : taux d'occupation du canal et temps d'émission (pour les nœuds autres que le vôtre, car le vôtre les affiche déjà plus haut) et le bruit de fond (avec correction LNA, si elle est définie).
- **Statistiques supplémentaires → Paquets** — une ligne séparée à droite : TX, RX, B (mauvais), D (doublons) et Przek. (relayés).
- **Statistiques supplémentaires → Matériel** — une ligne séparée à droite : CPU, mémoire utilisée (RAM), mémoire flash et PSRAM, ainsi que la force du signal Wi-Fi du nœud.

Les trois options de statistiques sont activées par défaut. Seules les données les plus récentes des paquets du nœud sont affichées, sans historique ni mesures en direct ; si le dernier paquet ne contenait pas une valeur, elle est prise dans un paquet plus ancien. Les champs que le nœud n'envoie pas sont masqués.

Affichage : **Pages** (une page à la fois ; les pages changent d'elles-mêmes, et un glissement vers la gauche ou la droite les change à la main et suspend le changement automatique un instant) ou **Tout en même temps**. L'interrupteur **Icônes seulement (sans étiquettes)** fonctionne indépendamment de la disposition et retire aussi les libellés des sauts et du canal de la carte du nœud (dans la disposition complète) ; le bouton (i) à côté explique les icônes. L'aperçu des réglages reflète tous les interrupteurs en même temps.

### Indicateurs d'état des nœuds

| Indicateur | Signification |
|-------|---------|
| Heure de dernière écoute en vert | Nœud entendu au cours des 2 dernières heures |
| Heure de dernière écoute normale | Nœud non entendu depuis plus de 2 heures |
| Heure de dernière écoute en orange avec une icône de signal barrée | Non entendu depuis le changement des réglages LoRa de votre nœud, donc il est injoignable d'ici |
| Nom barré | Nœud que vous avez ignoré |
| ⭐ Favori | Nœud que vous avez marqué comme favori. |

Il n'y a pas de niveau « absent » séparé, mais l'état orange injoignable a la priorité sur le vert :
un nœud peut être en ligne tout en étant injoignable avec vos réglages actuels. Les nœuds connus uniquement via MQTT ne sont jamais affichés comme injoignables.
L'état orange nécessite que votre nœud ait le firmware 2.8.1 ou plus récent, première version qui indique
quels nœuds il a entendus avec ses réglages LoRa actuels.

### Couleurs de la batterie dans la liste

Le niveau de batterie dans la liste des nœuds est coloré pour voir l'état de l'énergie d'un coup d'œil. Les couleurs sont les mêmes que partout ailleurs dans l'application :

| Couleur | Niveau de batterie | Signification |
|-------|---------------|---------|
| Or | 50 % et plus (ou alimentation externe) | Bon |
| Rouge | 20 % à 49 % | Moyen : il est temps de penser à la recharge |
| Violet | moins de 20 % | Faible : le nœud peut bientôt quitter le réseau |

Un nœud alimenté par une source externe (adaptateur, panneau solaire) apparaît comme entièrement chargé.

### Santé du réseau et couleurs

L'écran **Santé du réseau** montre l'état de tous les nœuds à la fois. En haut se trouve un anneau indiquant la part des nœuds en bon état, le nombre de nœuds dans chaque état et le nombre de nœuds en ligne. Chaque onglet (Énergie, Signal, Éther, Environnement, Ressources, Trafic, Voisins) a une icône de la couleur du nœud le plus mauvais de cet onglet.

| Couleur | Signification |
|-------|---------|
| Or | Bon |
| Rouge | Moyen |
| Violet | Mauvais |
| Blanc (noir sur thème clair) | Très mauvais |
| Gris | Pas de données pour juger |

Limites de chaque onglet :

- **Énergie** : bon : 50 % ou plus, ou alimentation externe ; moyen : 20-49 % ; mauvais : 5-19 % ; très mauvais : moins de 5 %.
- **Signal** : la couleur d'un nœud suit son bruit de fond (noise floor), après correction LNA si elle est réglée : bon en dessous de -100 dBm ; moyen de -100 à -90 dBm ; mauvais de -90 à -80 dBm ; très mauvais à partir de -80 dBm. Le grand nombre de la liste est justement ce bruit de fond. Le SNR (sur les graphiques, dans le résumé et le rapport) est évalué comme dans la liste des nœuds, selon le preset et les réglages de la radio, voir [Comment fonctionne le compteur de signal MT_SW](signal-meter).
- **Éther** (taux d'occupation du canal) : bon : moins de 15 % ; moyen : 15-25 % ; mauvais : 25-40 % ; très mauvais : 40 % et plus.
- **Voisins** : bon : 3 ou plus ; moyen : 2 ; mauvais : 1 ; très mauvais : 0.
- **Environnement, Ressources, Trafic** : pas de jugement par couleur ; la carte indique combien de nœuds fournissent des données.

Le bouton **Problèmes seulement** ne garde que les nœuds jugés mauvais ou très mauvais. Le bouton (i) dans la barre du haut rappelle ces couleurs et ces limites pour l'onglet sélectionné.

Un appui sur un nœud ouvre ses détails. On y voit les mêmes données de quatre façons : **Courbe** (avec des zones colorées), **Jauge**, **Barres** et **Carte de chaleur**, et pour la batterie, le SNR et le taux d'occupation du canal, aussi une bande **Temps passé dans chaque état**. L'icône **Résumé** dans la barre du haut ouvre un résumé global du réseau avec des graphiques ; vous pouvez le partager ou l'enregistrer en PDF, en page HTML, en Markdown, en texte ou en CSV.

### Rôles des nœuds

Les nœuds peuvent être configurés avec différents rôles qui influencent leur comportement dans le mesh :

| Rôle | Description |
|------|-------------|
| Client | Nœud utilisateur standard |
| Client Base | Traite le trafic des nœuds favoris avec la priorité Router Late ; tout autre trafic comme Client |
| Client Muet | Reçoit mais ne retransmet pas |
| Client Caché | Comme Client Muet, et en plus masqué dans la liste des nœuds |
| Router | Privilégie le relais des messages ; reste éveillé pour relayer |
| Router Late | Nœud d'infrastructure qui rediffuse une fois, mais seulement après tous les autres modes (assure une couverture complémentaire) |
| ~~Router Client~~ | ⚠️ **Obsolète** (retiré dans le firmware 2.3.15) — ne peut plus être sélectionné ; utilisez Router ou Client à la place |
| ~~Repeater~~ | ⚠️ **Obsolète** (retiré dans le firmware 2.7.11) — ne peut plus être sélectionné ; utilisez Router à la place |
| Tracker | Optimisé pour l'envoi de position à intervalles réguliers |
| Sensor | Optimisé pour l'envoi de télémétrie |
| TAK | Interopère avec les systèmes TAK (envoie/reçoit des CoT) |
| TAK Tracker | Envoi de position TAK uniquement |
| Lost and Found | Envoie sa position sur le canal par défaut sous forme de message texte à intervalles réguliers, pour aider à retrouver un nœud perdu |

### Choisir un rôle

La plupart des utilisateurs doivent garder le rôle **Client** par défaut. Pensez à un autre rôle lorsque :

- **Router** — Vous avez un nœud dans un emplacement fixe et élevé avec une alimentation fiable (toit, colline). Les Routers restent éveillés en permanence pour relayer les messages des autres et sont essentiels pour étendre la couverture du mesh. N'utilisez pas Router sur des nœuds portables alimentés par batterie.
- **Router Late** — Un nœud d'infrastructure qui rediffuse toujours les paquets une fois, mais seulement après que tous les autres modes de routage ont eu leur tour. Assure une couverture complémentaire pour les groupes locaux sans concurrencer les routers principaux.
- **Client Base** — Traite le trafic à destination et en provenance de vos nœuds favoris avec la priorité Router Late (ce qui garantit à ces messages une couverture de relais supplémentaire) tout en traitant le reste comme un Client normal.
- **Client Muet** — Vous voulez recevoir le trafic du mesh sans contribuer au relais. Utile pour les nœuds de surveillance seulement, ou pour réduire l'encombrement dans les zones denses.
- **Tracker** — Un nœud sans surveillance dont l'unique but est de diffuser sa position GPS (par exemple un véhicule, un animal ou un bien). Il se met en veille entre les diffusions pour économiser la batterie.
- **Sensor** — Un nœud sans surveillance qui transmet de la télémétrie environnementale (température, humidité, qualité de l'air). Profil d'énergie proche de celui du Tracker.
- **TAK / TAK Tracker** — Nécessaire seulement si vous interopérez avec les systèmes ATAK/WinTAK. Voir [Intégration TAK](tak) pour les détails.

> 💡 **Astuce :** Le mesh fonctionne le mieux lorsque la plupart des nœuds sont des **Client** ou des **Router**. Trop de nœuds Client Muet réduisent la résilience du mesh ; trop de Routers dans une zone dense peuvent provoquer un encombrement. Règle pratique : un Router pour 5 à 10 Clients dans votre zone.

### Indicateurs de sécurité

Chaque nœud porte une icône de sécurité à côté de son nom dans la liste des nœuds. Appuyez dessus pour lire sa signification, et choisissez **Afficher toutes les significations** dans cette fenêtre pour la légende complète. L'écran de détails montre le même état en toutes lettres, sous forme d'une ligne **Sécurité** qui ouvre la même fenêtre.

| Icône | Signification | Affiché pour |
|------|-----------|-----------|
| Personne avec un bouclier coché (vert) | **Contact vérifié** — vous avez vérifié la clé de ce nœud en personne en échangeant des codes QR de contact, son identité est donc confirmée. La confiance la plus forte affichée dans la liste. Votre propre nœud connecté la porte aussi | Toute version du firmware |
| Icône de nœuds avec un bouclier coché (vert) | **Nœud signé** — ce nœud signe ses diffusions avec sa clé d'identité, son identité est donc cohérente dans le temps, mais vous ne l'avez pas vérifiée en personne. Sur le firmware 2.8, l'icône apparaît dès la version seule, avant qu'une diffusion signée ait été entendue | Firmware 2.8 ou plus récent, et tout nœud dont votre nœud a vérifié une diffusion signée |
| 🔒 Cadenas fermé (vert) | **Chiffrement par clé publique** : une clé publique est enregistrée et correspond, donc les messages directs vers ce nœud sont chiffrés, sauf si votre propre nœud est sous licence | Firmware antérieur à 2.8, ou version non signalée |
| 🔓 Cadenas ouvert (jaune) | **Aucune clé publique** : aucune clé publique n'a été reçue pour ce nœud, donc il ne peut pas recevoir de message direct, sauf si votre propre nœud est sous licence. Utilisez **Demander les infos utilisateur** sur la page de détails du nœud pour en demander une | Firmware antérieur à 2.8, ou version non signalée |
| Clé barrée (rouge) | **Clé publique non concordante** — une clé différente est arrivée pour ce nœud après qu'une clé a été enregistrée. Vérifiez avant de faire confiance | Toute version du firmware |

Chaque nœud avec le firmware 2.8 ou plus récent signe ses diffusions, donc sur ce firmware l'état signé est la référence, et les cadenas ne sont pas affichés.

Les messages directs utilisent le chiffrement par clé publique, donc votre nœud a besoin de la clé publique de l'autre nœud avant de pouvoir en envoyer un. Il refuse l'envoi plutôt que de revenir au chiffrement du canal. Un nœud sous licence (Ham) n'a pas besoin de clé : il ne chiffre jamais, donc ses messages directs partent non chiffrés, et seul un nœud sous licence les accepte. Les clés arrivent dans les informations du nœud, c'est pourquoi un cadenas ouvert disparaît généralement de lui-même dès que ce nœud a été entendu correctement.

Une clé non concordante ne remplace jamais la clé que vous détenez déjà. L'application garde la première clé enregistrée et refuse la nouvelle, comme le fait le firmware, afin qu'une information de nœud fortuite ou malveillante ne puisse pas casser discrètement la messagerie chiffrée avec un contact. La page de détails du nœud affiche les deux clés, **Clé publique enregistrée** et **Nouvelle clé publique** ; restez appuyé sur l'une ou l'autre pour la copier.

Sur le firmware 2.8, le numéro de nœud est dérivé de la clé publique, mais une clé qui produit un numéro choisi est facile à générer, donc un numéro qui correspond ne prouve rien. Lorsque les deux clés produisent le numéro de nœud, l'avertissement le signale.

Comparez les deux clés avec le propriétaire avant de faire confiance à l'une ou à l'autre. Ce n'est qu'une fois que le propriétaire a confirmé la nouvelle clé, par exemple après une réinitialisation d'un nœud avec un firmware antérieur à 2.8, que vous restez appuyé sur le nœud tout en étant connecté à votre radio, choisissez **Supprimer** et laissez les deux nœuds échanger à nouveau leurs clés. Le supprimer plus tôt signifie que votre nœud fera confiance à la première clé qu'il entend, qui n'est peut-être pas celle du propriétaire.

## Actions rapides

Depuis la liste des nœuds, vous pouvez :
- **Appuyer** sur un nœud pour voir sa page de détails
- **Rester appuyé** pour les actions rapides :
  - **Message**, pour ouvrir un message direct
  - **Définir le nom d'affichage**, pour donner au nœud un [nom local](#noms-daffichage)
  - **Ajouter aux favoris** ou **Retirer des favoris**
  - **Désactiver les notifications** ou **Réactiver**, affiché seulement une fois que votre propre nœud a signalé le firmware 2.7.18 ou plus récent
  - **Tracer la route**, qui affiche **Tracer la route dans** *N* **s** et reste désactivé pendant 10 secondes après toute demande de traçage de route
  - **Ouvrir la boussole**, pour un nœud avec une position
  - **Ouvrir la vue mesh**, pour un nœud avec une position sur un téléphone prenant en charge la [vue mesh en RA](map-and-waypoints#vue-réalité-augmentée-du-mesh)
  - **Ignorer** ou **Retirer des ignorés**
  - **Supprimer**

Tant qu'un nœud est ignoré, ses actions favori, message, tracer la route et supprimer sont désactivées.

Restez appuyé sur **votre propre nœud** à la place, et vous obtenez un menu qui lui est propre, avec seulement ces actions, chacune affichée uniquement lorsque le nœud est connecté :

- **Mettre à jour le statut** ouvre l'écran Réglages utilisateur avec le curseur déjà dans le champ Message de statut. Il nécessite le firmware 2.7.20 ou plus récent avec le module Message de statut inclus. Voir [Réglages — Radio et utilisateur](settings-radio-user) pour le champ lui-même.
- **Modifier le nom** ouvre [Réglages — Radio et utilisateur](settings-radio-user), où vous changez le nom que votre nœud diffuse à tous.
- **Partager le contact** ouvre la [fenêtre de contact](#partager-un-contact), sur le firmware 2.6.8 ou plus récent.

## Partager un contact

Sur l'écran de détails d'un nœud, appuyez sur **Partager le contact** pour produire un lien et un code QR pour ce nœud. Depuis la même fenêtre, **Partager le lien** ouvre la feuille de partage Android avec le code QR joint en image, pour que la personne à qui vous l'envoyez puisse le scanner depuis un autre écran (sur ordinateur, **Enregistrer le code QR** enregistre le code en PNG à la place), **Écrire sur une étiquette NFC** l'enregistre sur une étiquette NFC inscriptible, et **Copier** le place dans le presse-papiers. Tant que cette fenêtre est ouverte et devant vous, le téléphone propose aussi le même lien à tout lecteur NFC, pour que quelqu'un puisse prendre le contact en approchant son téléphone du vôtre, sans étiquette.

Partager ainsi votre propre contact le marque comme vérifié en personne, donc celui qui l'importe voit l'icône **Contact vérifié** plutôt que l'icône signée. Relayer le contact de quelqu'un d'autre ne transmet que ce que votre application avait déjà enregistré à son sujet.

### Imprimer une étiquette de nom

Sur un téléphone Android avec Bluetooth, **Imprimer l'étiquette** dans la même fenêtre imprime le contact comme étiquette de nom sur une imprimante d'étiquettes Niimbot D110 chargée d'étiquettes découpées de 12 mm, ou sur une Niimbot B1 chargée d'étiquettes découpées de 50 mm de large. L'étiquette porte le code QR du contact, son nom court et son nom long, ainsi que son identifiant de nœud. Sur un D110, un nom court qui est un seul emoji se place à droite comme une épingle, et le nom long devient la grande ligne.

La feuille d'impression montre l'étiquette telle qu'elle sera imprimée. Choisissez **Longueur de l'étiquette** pour correspondre au rouleau : 30 mm ou 40 mm sur un D110, où une étiquette de 40 mm ajoute une bande d'en-tête, et 30 mm, 50 mm rond ou 80 mm sur une B1. Une B1 imprime une carte avec une bande d'en-tête en haut, les noms et l'identifiant du nœud à gauche et le code QR à droite ; la carte de 80 mm est la même, en plus grand. Une étiquette ronde a la bande en haut, le nom court au-dessus du code QR, et le nom long et l'identifiant du nœud en dessous. La feuille dispose l'étiquette pour le D110 jusqu'à ce qu'une B1 ait été connectée, et ensuite pour l'imprimante utilisée en dernier. Allumez l'imprimante, fermez l'application Niimbot si elle est ouverte, et appuyez sur l'imprimante lorsqu'elle apparaît sous **Imprimante**, puis appuyez sur **Imprimer**. L'application retient la longueur et l'imprimante, et se reconnecte à cette imprimante la prochaine fois qu'elle est allumée et que la feuille est ouverte. L'imprimante a sa propre connexion Bluetooth, donc votre nœud reste connecté.

Un nom long qui rendrait le code QR trop dense pour être scanné est raccourci uniquement à l'intérieur du code, pas sur l'étiquette. Un nom trop long pour tenir sur l'étiquette est coupé avec des points de suspension (…). Lorsque l'imprimante s'arrête, la feuille indique pourquoi, par exemple un capot ouvert ou plus d'étiquettes.

Pour ajouter le contact de quelqu'un d'autre, utilisez le bouton d'import dans la liste des nœuds et choisissez **Scanner le code QR du contact partagé**, **Scanner le contact partagé par NFC** ou **Saisir l'URL du contact partagé**. L'application vous demande de confirmer avec **Importer le contact partagé ?**, et vous prévient lorsque le contact est déjà dans votre liste.

## Noms d'affichage

Vous pouvez donner à n'importe quel nœud un nom d'affichage local qui remplace son nom long dans la liste des nœuds, les détails du nœud, les messages, les notifications, les cartes et le widget de suivi des nœuds. Définissez-le depuis le menu d'appui prolongé du nœud (**Définir le nom d'affichage**) ou depuis la carte **Nom d'affichage** dans les détails du nœud. Enregistrer un nom vide l'efface. Les noms sont limités à 36 octets en UTF-8, la même limite que l'application Apple.

L'avatar affiche toujours le nom court diffusé par le nœud. Lorsqu'un nom d'affichage est défini, les détails du nœud affichent le nom long diffusé dans une ligne **Nom long** sous le nom, pour que le vrai nom reste lisible.

Les noms d'affichage sont stockés uniquement sur cet appareil. Ils ne sont jamais envoyés sur le mesh ni transmis à une autre application, donc les codes QR, le partage de contacts, l'ouverture d'une position dans une application de cartes, ainsi que les exports des messages, de la base de nœuds et GPX utilisent tous le vrai nom du nœud. Les sauvegardes de l'application incluent bien les noms d'affichage, comme les notes. Supprimer un nœud supprime aussi son nom d'affichage.

Votre propre nœud peut aussi avoir un nom d'affichage, depuis sa carte **Nom d'affichage**. L'élément **Modifier le nom** du menu d'appui prolongé de votre nœud fait autre chose : il change le nom que votre nœud diffuse à tous.

## Filtrage et tri

### Recherche par texte

Saisissez dans le champ **Filtrer** pour filtrer les nœuds par nom long, nom court, identifiant de nœud (en hexadécimal ou en décimal) ou message de statut. La liste se met à jour pendant que vous tapez, et la ligne au-dessus du champ compte les nœuds en ligne, affichés et au total.

### Interrupteurs de filtre

Le bouton de tri à la fin du champ de recherche ouvre un menu avec les options de tri sous **Trier par** et ces interrupteurs sous **Filtrer par**.

| Filtre | Description |
|--------|-------------|
| **Masquer les nœuds hors ligne** | Afficher seulement les nœuds entendus au cours des 2 dernières heures |
| **Afficher seulement les nœuds directs** | Afficher seulement les nœuds que votre nœud a entendus directement en LoRa, sans relais entre les deux. Les nœuds entendus via MQTT sont exclus |
| **Inclure les inconnus** | Afficher les nœuds qui n'ont pas encore envoyé d'informations utilisateur. **Activé par défaut**, donc un nœud entendu avant l'arrivée de ses informations reste visible ; ils portent un badge indiquant qu'ils sont incomplets, et ne peuvent pas recevoir de message direct tant que leurs informations utilisateur n'apportent pas une clé publique, sauf si votre propre nœud est sous licence, et alors seul un nœud sous licence accepte le message |
| **Exclure l'infrastructure** | Masquer les nœuds de rôle infrastructure (Router, Router Late, Client Base et les nœuds Repeater hérités) et tout nœud auquel on ne peut pas écrire, quel que soit son rôle |
| **Exclure MQTT** | Masquer les nœuds entendus uniquement via le pont internet MQTT |
| **Masquer les nœuds non entendus** | Masquer les nœuds que votre propre nœud n'a pas entendus depuis le changement de ses réglages LoRa. Désactivé par défaut, et sans effet tant que votre nœud n'utilise pas le firmware 2.8.1 ou plus récent |
| **Signés seulement** | Afficher seulement les nœuds dont votre nœud a réellement entendu et vérifié les diffusions signées. Plus strict que l'icône : un nœud en 2.8 apparaît signé selon sa version de firmware avant l'arrivée d'une diffusion signée, et un contact vérifié en personne sur un firmware plus ancien n'est pas signé du tout |
| **Chiffrés seulement** | Afficher les nœuds dont une clé publique correspondante est enregistrée, la clé dont a besoin un message direct chiffré. Un nœud avec une clé non concordante est exclu |
| **Afficher seulement les nœuds ignorés** | Remplacer la liste par les nœuds que vous avez ignorés. Tous les autres nœuds sont masqués tant que ceci est activé, et une bannière apparaît en haut de la liste pour vous ramener en arrière |

### Nœuds non entendus avec vos réglages actuels

Lorsque les réglages LoRa de votre nœud changent — un autre préréglage, une autre région ou un autre créneau de fréquence — les nœuds entendus avec les anciens réglages restent dans la liste,
mais ne peuvent plus être joints. Sur le firmware 2.8.1 ou plus récent, l'application les marque
avec une heure de dernière écoute orange et une icône de signal barrée, et affiche une
bannière en haut de la liste : **N nœuds non entendus avec vos réglages LoRa actuels**. Le compteur
exclut vos favoris, votre propre nœud et les nœuds entendus uniquement via MQTT.

La bannière propose deux actions :

- **Conserver** ferme la bannière et laisse chaque nœud en place. L'application retient le choix pour
  chacun de ces nœuds, donc la bannière ne revient que pour les nœuds que vous n'avez pas conservés.
  Un nœud conservé que votre nœud entend à nouveau est oublié, et il est recompté après un changement ultérieur de réglages.
- **Supprimer** demande une confirmation, puis efface chaque nœud compté par la bannière.

**Supprimer** est une suppression en masse et il n'y a aucun moyen de revenir en arrière, donc utilisez **Conserver** si vous pensez revenir aux anciens réglages.
Les nœuds supprimés réapparaissent si votre nœud les entend à nouveau.

L'interrupteur **Masquer les nœuds non entendus** fait la même chose en les masquant, sans rien supprimer.

### Options de tri

| Tri | Description |
|------|-------------|
| **Dernière écoute** | Nœuds entendus le plus récemment en premier |
| **A-Z** | Trié par nom long du nœud |
| **Distance** | Nœuds les plus proches en premier (nécessite le partage de position) |
| **Sauts** | Moins de sauts de relais en premier |
| **Canal** | Groupés par index de canal |
| **via MQTT** | Groupés par MQTT ou entendus directement |
| **via Favori** (par défaut) | Favoris en premier, puis les autres |

## Nœuds par saut

Appuyez sur l'icône de l'histogramme des sauts dans la barre d'application de la liste des nœuds pour ouvrir **Nœuds par saut**, un graphique en barres du nombre de nœuds à chaque distance de saut (0 = direct, 1 = à un relais, et ainsi de suite). Filtrez le graphique sur une fenêtre de dernière écoute — **Tout**, **1 heure**, **8 heures** ou **24 h** — pour comparer la dernière heure avec une période plus longue et évaluer à quel point votre mesh local est chargé et étendu.

## Détails du nœud

Appuyer sur un nœud ouvre la vue de détails avec des informations complètes. Voir [Métriques des nœuds](node-metrics) pour le détail complet des métriques et de la télémétrie.

La qualité du signal est évaluée par rapport à votre préréglage de modem. Le même SNR peut être bon sur un préréglage longue portée et mauvais sur un plus rapide. Les couleurs du SNR des traceroutes et des informations de voisins utilisent aussi ce préréglage. Le texte RSSI a ses propres couleurs de force ; il n'influence la note de qualité que lorsqu'une mesure du bruit de fond est aussi disponible.

La carte Détails porte le nom court du nœud, son rôle, son message de statut, ses identifiants, l'heure de dernière écoute, les sauts, la durée de fonctionnement, le SNR et le RSSI, le transport par lequel il a été entendu en dernier, son état **Sécurité** et sa clé publique :

![Section de détails du nœud](../../assets/screenshots/nodes_detail_section.png)

Des indicateurs d'état en ligne montrent les métriques clés d'un coup d'œil :

| Indicateur | Capture d'écran |
|-----------|------------|
| Qualité du signal | ![Signal](../../assets/screenshots/nodes_signal_info.png) |
| Niveau de batterie | ![Batterie](../../assets/screenshots/nodes_battery_info.png) |
| Nombre de sauts | ![Sauts](../../assets/screenshots/nodes_hops_info.png) |
| Dernière écoute | ![Dernière écoute](../../assets/screenshots/nodes_last_heard.png) |
| Distance | ![Distance](../../assets/screenshots/nodes_distance_info.png) |

### État de prise en charge du matériel

Lorsque le matériel d'un nœud est reconnu, la vue de détails nomme l'appareil et indique son état de prise en charge, tiré du registre des appareils du projet d'origine et non de l'application :

| Marque | Signification |
| --- | --- |
| Rosette (vert) | **Pris en charge** — matériel que le projet d'origine prend activement en charge |
| Clé à molette (bleu ciel) | **Matériel de fabricant indépendant** — construit et testé par un fabricant indépendant, affiché comme son propre échelon, que le projet l'ait déjà promu ou non |
| Non vérifié (rouge) | **Pris en charge par la communauté** — matériel que le projet ne prend pas activement en charge, y compris les anciennes cartes |

L'étiquette accompagne toujours la marque, donc l'état n'est jamais transmis par la couleur seule.

### Modèle d'appareil en 3D

Lorsque le flasheur web Meshtastic dispose d'un modèle 3D du matériel du nœud, l'image de l'appareil sur l'écran de détails porte un badge 3D. Appuyez dessus pour ouvrir le modèle en plein écran, où un glissement le fait tourner. Sur les versions Google Play, **Voir dans votre espace** place le modèle sur une surface réelle à taille réelle grâce à ARCore, et sur Android 10 et plus récent le bouton de déclenchement enregistre la vue dans Images/MT_SW. Les versions FOSS et bureau affichent le modèle sans la vue en RA.

Le modèle se tourne aussi dans le navigateur et sur iPhone et iPad, également sans vue AR.

Le bouton banane (**Banane pour l'échelle**) pose une banane de taille réelle à côté de l'appareil, dans la visionneuse de modèles et dans la vue en RA. La banane mesure 185 mm (7,3 po) de haut, ce qui montre la taille de l'appareil. Elle est désactivée à chaque ouverture du modèle.

### Liens vers les appareils (« Je veux en avoir un »)

Lorsque le matériel d'un nœud est reconnu, la vue de détails affiche une section repliable **« Je veux en avoir un »** qui renvoie vers des endroits où acheter ou en savoir plus sur cet appareil : la page produit du fabricant, les variantes du produit et les annonces des marketplaces régionales (comme AliExpress, Amazon et les revendeurs pris en charge), filtrées selon votre pays. Chaque lien passe par le service de redirection `msh.to`. Les appareils sans liens correspondants n'affichent pas cette section.

Un répertoire complet et consultable de tous les liens est aussi disponible dans **Réglages → Liens vers les appareils**. L'élément est masqué pendant que vous avez les Réglages ouverts pour un nœud distant.

Certains de ces liens sont des liens d'affiliation. Les deux endroits l'indiquent au-dessus des liens : les liens produits peuvent être des liens d'affiliation, et les achats peuvent rapporter une commission à Meshtastic.

### Shell distant

**Ouvrir le terminal**, dans la carte **Administration** du nœud, ouvre un shell sur un nœud Linux qui exécute `meshtasticd` 2.8.2 ou plus récent, transporté par le mesh. Le nœud l'accepte uniquement depuis un nœud dont la clé publique figure dans sa liste **Sécurité → Clé d'administration**, la même liste que celle utilisée par l'administration à distance. Le shell est désactivé à moins que l'opérateur du nœud ne l'active avec `DMShell: true` sous `Security` dans son `config.yaml`. L'application lance d'abord cette session d'administration s'il n'y en a pas une, et le titre de la carte indique si elle est active. La ligne peut apparaître sur n'importe quel nœud `meshtasticd` avant que l'application connaisse sa version de firmware ; un nœud plus ancien refuse le shell à l'ouverture. Le terminal occupe toute la fenêtre. Si le nœud ne répond jamais, l'écran l'indique au bout d'une minute ; un nœud dont le shell est désactivé ne répond à rien.

Le mesh transporte quelques centaines d'octets par seconde, et le terminal est conçu autour de cela :

- Une fois que le nœud a renvoyé le premier caractère d'une ligne, ce que vous tapez apparaît **souligné** au curseur jusqu'à ce que le nœud le renvoie. À une invite qui ne renvoie pas l'écho, comme un mot de passe, rien de ce que vous tapez n'est affiché ; en mode ligne, la zone de commande masque son texte et le garde hors de l'historique.
- Le sous-titre affiche l'aller-retour mesuré. Lorsque le nœud cesse de répondre, une ligne en haut du terminal indique depuis combien de temps il a été entendu pour la dernière fois.
- Les deux rangées de touches supplémentaires proposent **ESC**, **TAB**, les flèches, **HOME**, **END**, **PGUP** et **PGDN**. **CTRL** et **ALT** sont collantes : appuyez une fois pour les appliquer à la touche suivante, deux fois pour les verrouiller, une troisième fois pour les relâcher. **CTRL** puis **c** interrompt une commande en cours. Le Ctrl et l'Alt d'un clavier matériel fonctionnent comme d'habitude.
- **Mode ligne**, dans le menu **⋮**, vous donne une zone de commande : chaque commande part en une seule transmission, **↑** et **↓** rappellent les commandes précédentes sans interroger le nœud, et des puces proposent les commandes courantes pour un hôte `meshtasticd`. C'est le moyen le moins coûteux d'utiliser le shell sur un mesh chargé.
- Le menu **⋮** permet aussi de coller depuis le presse-papiers et de changer la taille du texte.

Les couleurs, les lignes de progression et `clear` s'affichent comme dans un terminal d'ordinateur. Les programmes plein écran comme `vi` ou `top` redessinent tout l'écran à chaque touche, ce que le mesh ne peut pas transporter, donc le terminal affiche un avis à la place.

## Lorsqu'aucun nœud n'apparaît

La liste reste vide tant que votre nœud n'a pas entendu un autre nœud.

- **Aucun appareil connecté** — l'application n'est pas connectée à un nœud. Voir [Connexions](connections).
- **Recherche de nœuds** — le nœud est connecté et à l'écoute, mais rien n'est encore arrivé. Vérifiez que sa région et son préréglage de modem correspondent au mesh autour de vous, et laissez **Inclure les inconnus** activé pour qu'un nœud qui n'a pas encore envoyé son nom apparaisse quand même. Voir [Réglages — Radio et utilisateur](settings-radio-user).
- Un nœud attendu est absent — vérifiez les interrupteurs de filtre. **Afficher seulement les nœuds directs**, **Exclure MQTT** et **Exclure l'infrastructure** masquent chacun une catégorie entière de nœuds.

## Sujets connexes

- [Métriques des nœuds](node-metrics) — tableaux de bord de télémétrie pour chaque nœud
- [Messages et canaux](messages-and-channels) — envoyer un message direct à un nœud
- [Carte et points de passage](map-and-waypoints) — voir les positions des nœuds sur la carte
- [Découverte locale du mesh](discovery) — traceroute et informations de voisins pour explorer la topologie
- [Mesureur de signal](signal-meter) — comprendre ce que signifient les barres de signal
