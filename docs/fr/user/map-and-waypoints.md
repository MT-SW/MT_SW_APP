---
title: Carte et waypoints
parent: User Guide
nav_order: 6
last_updated: 2026-12-22
description: Voir la position des nœuds sur la carte, créer et partager des waypoints, gérer les couches de carte, le Planificateur de site et les relevés de signal, et contrôler le partage de position et la confidentialité.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Carte et waypoints

L'écran Carte affiche les positions géographiques des nœuds de votre mesh, ainsi que les waypoints partagés.

Dans l'application web, la carte, les cartes des nœuds, les traces, la carte de traceroute et la carte de découverte fonctionnent avec MapLibre, et le [Planificateur de site](#planificateur-de-site) ainsi que les [couches de carte](#couches-de-carte) y fonctionnent aussi. Les fichiers importés et les estimations de couverture restent disponibles jusqu'au rechargement ou à la fermeture de l'onglet du navigateur, et les fichiers `.kmz` ne peuvent pas être importés. Les cartes hors ligne et les téléchargements de terrain n'existent que dans les applications Android et Bureau.

## Vue de la carte

La carte affiche :
- **Les positions des nœuds** — des repères colorés pour chaque nœud qui signale sa position ;
- **Les waypoints** — des points d'intérêt partagés ;
- **Votre position** — votre position GPS actuelle.

### Repères des nœuds

Chaque nœud qui signale une position apparaît sous forme de **pastille de nœud** affichant son nom court. La pastille a la couleur d'identité propre au nœud (une couleur stable dérivée de son numéro de nœud) — la même pastille que dans la liste des nœuds, donc un nœud a le même aspect partout. La couleur du repère **n'indique pas** si le nœud est en ligne ou hors ligne. Lorsque la position d'un nœud se met à jour en direct, son repère pulse brièvement. Un appui sur une pastille ouvre les détails de ce nœud.

### Commandes de la carte

- **Zoom** — pincez ou utilisez les boutons +/- ;
- **Déplacement** — faites glisser pour explorer ;
- **Centrer** — appuyez sur le bouton de localisation pour suivre votre position ;
- **Appui sur un nœud** — appuyez sur un repère de nœud pour voir ses détails.

La barre d'outils flottante donne un accès rapide à la boussole, aux sélecteurs de type de carte et de couches, aux filtres de nœuds, au Planificateur de site et au suivi de position. Appuyez sur la boussole pour remettre le nord en haut, ou sur le bouton de localisation pour suivre votre position actuelle. Lorsque la carte vous suit, la boussole active ou désactive à la place le verrouillage du cap, de sorte que la carte tourne avec le téléphone. Sur les versions **Google Play**, un bouton d'actualisation rejoint ces commandes tant qu'une couche réseau est affichée ; sur **FOSS** et **Bureau**, actualisez une couche réseau depuis sa propre ligne dans la feuille des couches.

![Barre d'outils flottante de la carte avec la boussole, le filtre, l'actualisation et les commandes de localisation](../../assets/screenshots/map_controls_overlay.png)

### Filtrer la carte

Appuyez sur le bouton de filtre de la barre d'outils flottante pour ouvrir **Filtrer la carte**. **Affichage** contrôle ce qui est dessiné : **Seulement les favoris**, **Afficher les waypoints**, **Afficher les cercles de précision** et un curseur qui masque les nœuds dont on n'a pas eu de nouvelles récemment. **Rôles des nœuds** est une puce par rôle d'appareil, plus **Tous** pour tout afficher ; une puce sélectionnée signifie que ce rôle est affiché. **Nœuds** restreint davantage l'ensemble avec **Masquer les nœuds hors ligne**, **Afficher seulement les nœuds directs**, **Signés uniquement**, **Chiffrés uniquement**, **Exclure MQTT**, **Afficher les nœuds ignorés** et **Inclure les inconnus** — les mêmes règles que les [filtres](nodes) de la liste des nœuds.

Un point sur le bouton de filtre signifie qu'au moins un filtre masque des nœuds : vérifiez-le avant de conclure que le mesh est calme. Désactiver **Afficher les waypoints** masque chaque waypoint, y compris les vôtres. **Afficher les nœuds ignorés** les ajoute à la carte au lieu de n'afficher que ceux-là — contrairement à **Afficher uniquement les nœuds ignorés** de la liste des nœuds.

## Vue réalité augmentée du mesh

La vue du mesh dessine les nœuds et les waypoints par-dessus la caméra du téléphone, chacun dans la direction et à la hauteur où il se trouve, avec sa distance et l'âge de sa position. Elle nécessite une caméra arrière et un capteur d'orientation : elle n'apparaît donc que sur les téléphones Android qui disposent des deux, dans les versions Google Play et FOSS. Elle n'est pas disponible sur Bureau. À l'ouverture, elle demande l'accès à la caméra puis à la localisation.

Appuyez sur le bouton de vue du mesh (**Ouvrir la vue du mesh**) parmi les boutons de la carte, à côté du planificateur, pour voir tout le mesh. La vue s'ouvre d'abord en **panorama du terrain** : la ligne d'horizon tout autour, vue depuis l'endroit où se trouve votre nœud (sa position et sa hauteur), avec les nœuds placés devant elle. Vous changez le lieu avec le bouton « Depuis » : votre nœud (par défaut), ce téléphone, un autre nœud ayant une position, ou une position saisie à la main. La hauteur de l'antenne est par défaut déduite de l'altitude du nœud (« Depuis le nœud ») et peut être réglée à la main (2, 5, 10, 20, 30 m). Les nœuds sont dessinés comme sur la carte (un repère coloré avec le nom court) avec un contour **vert** lorsqu'ils dépassent la crête devant eux et **rouge** lorsqu'une crête les cache. Faites glisser pour tourner la vue, choisissez la portée du terrain (2, 5, 15, 25, 40, 80 ou 100 km ; elle ne charge que le terrain) et, séparément, « Nœuds jusqu'à » (25, 50, 100, 200, 500 ou 1000 km ; 100 km par défaut ; les nœuds au-delà de la portée du terrain restent dessinés et ne sont masqués que par les collines dans le terrain chargé). Appuyez sur un nœud pour ouvrir ses détails. « Options » règle la hauteur des antennes des nœuds affichés, le facteur d'horizon radio (4/3, ou 1 pour un calcul purement géométrique), le champ de vision (60°–360°), l'affichage seulement des nœuds en vue et l'affichage des noms. Dans « Options », vous pouvez aussi activer les **Bâtiments** (désactivés par défaut) : la ligne d'horizon est relevée par les bâtiments d'OpenStreetMap. Vous les téléchargez une fois (« Télécharger les bâtiments », autour de votre radio connectée : tous les bâtiments jusqu'à 15 km, seulement les hauts — huit étages ou 20 m et plus — à 25, 50 ou 100 km) ; ils sont ensuite lus depuis l'appareil, donc l'ouverture du panorama reste rapide ; « Supprimer les bâtiments enregistrés » les efface. Ce n'est que de la géométrie : un nœud en vue peut quand même être hors de portée radio, ce que décide le profil de liaison du planificateur. Le terrain vient de la même source que le planificateur (une connexion Internet est nécessaire) et la méthode est celle de la vue Horizon de MeshRF (GPL-3.0). L'icône d'appareil photo en haut bascule vers la vue caméra décrite ci-dessous, et depuis la caméra, on revient au panorama. Une trace ou un traceroute s'ouvre directement en vue caméra. La vue est filtrée par les mêmes réglages **Filtrer la carte** que la carte. Le menu d'appui prolongé de la liste des nœuds, la page de détails d'un nœud, sa feuille de boussole, son journal de position et une carte de traceroute ouvrent aussi la vue. Ouverte depuis un nœud, elle n'affiche que ce nœud, plus la trace ou la route d'où vous venez. Le panorama tourne avec le téléphone (bouton **Boussole** ; toucher la vue désactive la boussole pour regarder autour à la main). Le bouton **Déplacer** affiche la même carte que la carte principale (fond de carte, zoom, nœuds sous forme de repères colorés) avec une croix au centre : déplacez-la, relâchez, et le panorama est redessiné depuis le nouvel endroit, n'importe où dans la zone (**Revenir à mon nœud** rétablit le lieu par défaut). L'interrupteur **Seulement les favoris** dans « Options » n'affiche que les nœuds favoris. Les nœuds qui n'envoient pas de position exacte reçoivent des **cercles de précision** : un cercle au sol sur la carte de déplacement, un ovale de la taille du doute dans le panorama ; désactivez-les dans « Options ». La portée, les hauteurs d'antenne, le facteur d'horizon radio et la portée des nœuds sont mémorisés. La vue utilise les mêmes couleurs que le reste de l'application. « Options » contient aussi le **Terrain hors ligne** : le bouton « Enregistrer le terrain » sauvegarde sur l'appareil le terrain autour du lieu d'où vous regardez, pour chaque portée jusqu'à celle choisie dans « Quantité de terrain à enregistrer » (2, 5, 15, 25, 40, 80 ou 100 km ; 100 km par défaut) (cela prend de environ dix à quelques dizaines de Mo, et la taille est affichée). Le terrain enregistré fonctionne sans Internet, et le panorama comme le planificateur de liaison s'en servent ; « Supprimer le terrain enregistré » l'efface. L'aspect du terrain (crêtes adoucies, brume de vallée, texture de roche, forêts, lumière chaude de soleil bas) dépend du réglage **Qualité du panorama** dans « Plus d'options » : _Automatique_ (par défaut : commence au meilleur niveau et descend tout seul lorsque l'image saccade), _Meilleure_, _Très bonne_ ou _Bonne_ (léger). Un choix manuel désactive le mode automatique. Les crêtes ont un dégradé de verre avec un contour clair ; la texture de roche et de forêt (grain et forêt sombre sur les pentes) s'active séparément avec le réglage **Texture de roche et de forêt** (désactivé par défaut).

- **Appuyez** sur un nœud pour ouvrir sa page de détails, ou sur un waypoint pour ouvrir ses informations.
- **Appui prolongé** sur un nœud ou un waypoint pour le trouver. La vue indique de combien tourner et incliner, le téléphone émet des tics à mesure que vous vous rapprochez, et il pulse une fois que vous êtes sur la cible.
- Un nœud dont l'incertitude de position couvre votre propre emplacement n'a pas de direction utile ; il apparaît donc sur le radar en bas. Pointez le téléphone vers le bas pour agrandir le radar.
- Les géoclôtures des waypoints sont tracées, et la vue indique quand vous êtes à l'intérieur de l'une d'elles.
- Les sessions de [relevé de signal](#relevé-de-signal) affichées sur la carte sont peintes au sol autour de vous, dans les mêmes couleurs, sur environ 300 m. Pendant qu'un relevé enregistre, la vue l'indique avec son nombre de mesures, pour que vous puissiez suivre un trajet et voir la couverture se remplir.

Lorsque la position de votre téléphone n'a pas d'altitude, les cibles sont au même niveau que vous et la vue indique que l'élévation est approximative. Sans accès à la caméra, ou lorsque le téléphone est trop chaud, la vue continue en boussole.

## Waypoints

Les waypoints sont des points d'intérêt partagés, visibles par tous les membres de votre mesh.

### Créer un waypoint

Votre nœud doit être connecté — la carte ignore un appui prolongé tant qu'il ne l'est pas, car enregistrer un waypoint signifie le diffuser.

1. Appuyez longuement sur la carte à l'endroit souhaité.
2. Saisissez un nom et une description facultative.
3. Choisissez une icône ou un emoji pour le waypoint.
4. Appuyez sur **Envoyer** pour le partager avec le mesh.

Les waypoints sont toujours diffusés à tout le mesh sur le canal principal. Contrairement à un message, un waypoint ne peut pas être adressé à un seul canal ni envoyé en message direct.

### Propriétés d'un waypoint

| Propriété | Description |
|-----------|-------------|
| Nom | Identifiant court (29 caractères maximum) |
| Description | Description plus longue facultative |
| Icône | Emoji de repère affiché sur la carte |
| Verrouillé | Si verrouillé, seul le créateur peut le modifier ou le supprimer |
| Expiration | Date et heure de suppression automatique facultatives |
| Géoclôture | Zone d'alerte facultative d'entrée et de sortie — voir [Géoclôtures des waypoints](#géoclôtures-des-waypoints) |

### Expiration d'un waypoint

Un waypoint reste en place jusqu'à sa suppression, sauf si vous activez **Expire** dans l'éditeur de waypoints. L'interrupteur fixe l'expiration à huit heures ; modifiez-la avec les sélecteurs **Date** et **Heure**. Une fois ce moment passé, le waypoint est supprimé, ce qui convient aux repères temporaires comme les points de ralliement, les dangers ou les lieux de rendez-vous.

Les waypoints expirés sont masqués automatiquement de la carte pour ne pas l'encombrer. Le compte à rebours d'expiration se base sur l'heure absolue que vous avez choisie, et non sur une durée depuis la création ou la réception du waypoint.

### Géoclôtures des waypoints

Tout waypoint peut aussi définir une **géoclôture** — une zone d'alerte — pour que vous ou d'autres soyez prévenus lorsqu'un nœud y entre ou en sort :

1. Réglez un **rayon de géoclôture** à partir des puces prédéfinies (ou **Désactivée** pour la couper), ou appuyez sur **Définir la zone sur la carte** puis sur la carte à l'endroit où doit atteindre le cercle autour de l'épingle (rayon personnalisé).
2. Une fois la zone définie, activez **Alerter à l'entrée** et/ou **Alerter à la sortie**.
3. Vous pouvez activer **Favoris seulement** pour limiter les alertes à vos nœuds favoris.

Comme les waypoints (et leurs géoclôtures) sont diffusés à tout le mesh, seul le **créateur** est alerté par défaut. Si quelqu'un d'autre vous partage un waypoint géoclôturé, sa vue de détails propose une option **M'avertir des franchissements** pour que vous puissiez aussi recevoir les alertes d'entrée et de sortie pour ce waypoint.

### Gérer les waypoints

- Appuyez sur un waypoint pour voir son nom, sa description et le rayon de sa géoclôture. Sur les versions **Google Play**, le premier appui ouvre la bulle d'informations du repère — appuyez sur la bulle pour ouvrir le waypoint lui-même.
- **Les waypoints verrouillés** ne peuvent être modifiés sur le mesh que par le nœud qui les a verrouillés.
- Les waypoints déverrouillés peuvent être modifiés par tout membre du mesh connecté à un nœud — l'enregistrement rediffuse le waypoint.
- Confirmer une suppression retire votre propre copie. Pour le retirer aussi de la carte de tout le monde, cochez **Supprimer pour tout le monde** dans la boîte de suppression ; cette case n'apparaît que pour un waypoint que vous pouvez modifier (déverrouillé, ou verrouillé par vous) et seulement lorsque vous êtes connecté.

## Couches de carte

Appuyez sur l'icône des couches sur la carte pour ouvrir **Gérer les couches de carte**. Vous pouvez y importer vos propres superpositions aux formats `.kml`, `.kmz` ou GeoJSON, y compris les superpositions au sol KMZ (images géoréférencées, comme des tuiles topographiques ou aériennes exportées), qui se plaquent à leurs limites indiquées. Ajoutez-en une en choisissant un fichier avec **Ajouter une couche**, en ouvrant un fichier avec MT_SW, ou en le partageant vers l'application depuis une autre application. Un fichier ouvert ou partagé ainsi est refusé s'il dépasse 50 Mo (10 Mo pour GeoJSON). **Ajouter une couche réseau** demande à la place un nom et une URL `https://` pointant vers un fichier KML ou GeoJSON (`http://` fonctionne aussi sur Bureau, mais sur Android seulement pour `localhost`) ; cette couche a ensuite son propre bouton d'actualisation dans la feuille. La feuille défile comme une seule page, pour que la liste des couches reste accessible sous une longue liste de régions téléchargées. Sur les versions **Google Play**, le bouton d'actualisation de la barre d'outils recharge toutes les couches réseau visibles d'un coup.

La taille d'une couche est limitée pour protéger la mémoire : une couche GeoJSON de plus de 10 Mo et une couche KML ou KMZ de plus de 50 Mo sont refusées à l'import et ne sont pas dessinées, et un fichier `.json` qui n'est pas du GeoJSON est refusé. Sur les versions **Google Play**, une couche plus détaillée que ce que la carte peut afficher n'est pas dessinée, et un message indique le nom de la couche.

Les couches importées sont listées avec un interrupteur pour afficher ou masquer chacune, et une option pour la supprimer. Chaque couche — importée ou superposition intégrée — a son propre curseur d'opacité lorsqu'elle est activée, si bien qu'une superposition peut être atténuée au lieu d'être seulement désactivée. Cela fonctionne sur la version Google Play, la version FOSS et **Bureau**, qui partage le même magasin de couches et le même sélecteur de fichiers.

### Planificateur de site

**Planificateur de site** estime la couverture radio d'un émetteur et la dessine sur la carte sous forme de superposition colorée. Ouvrez-le avec le bouton Planificateur de site de la barre d'outils de la carte, ou depuis la page de détails d'un nœud avec **Estimer la couverture** (affiché seulement pour les nœuds dont la position est connue). Le formulaire comporte quatre sections :

- **Site / Émetteur** : nom, latitude et longitude, **Puissance d'émission (W)**, **Fréquence (MHz)**, **Hauteur d'antenne (m)** et **Gain d'antenne (dBi)**. Des puces comme **Utiliser la position actuelle du nœud** et **Utiliser le centre de la carte** remplissent les coordonnées.
- **Récepteur** : **Sensibilité du récepteur (dBm)** et **Hauteur du récepteur (m)**.
- **Options de simulation** : **Portée maximale (km)**, de 1 à 150.
- **Affichage** : **Palette de couleurs**.

Appuyez sur **Estimer la couverture** pour lancer le calcul. L'application calcule l'estimation elle-même, avec le modèle de propagation ITU-R P.1812 sur le terrain Mapterhorn, sur Google Play, FOSS, Bureau et l'application web de la même façon. Le terrain se télécharge la première fois qu'une zone est estimée, donc cette étape a besoin d'une connexion réseau ; en cas d'échec, le formulaire revient avec une note vous invitant à vérifier votre connexion. L'estimation terminée est ajoutée sous **Gérer les couches de carte** comme couche d'estimation de couverture, et la carte se déplace vers elle.

### Relevé de signal

Le Planificateur de site prédit la couverture ; le **relevé de signal** la mesure. Activez **Enregistrer** en bas de la feuille des couches, puis marchez ou roulez avec votre radio. Chaque paquet que la radio entend sur LoRa est enregistré avec sa force de signal (RSSI et SNR) et la position de votre téléphone à cet instant. Le relevé ne fait qu'écouter : il n'envoie rien sur le mesh.

![Commandes du relevé de signal enregistrant une session, avec la légende des couleurs, l'interrupteur de carte de chaleur et deux sessions listées](../../assets/screenshots/map_signal_survey.png)

Chaque fois que vous activez **Enregistrer**, une nouvelle session commence, et la désactiver la termine. La session se dessine sur la carte pendant l'enregistrement : des carrés colorés le long de votre trajet, chacun représentant la meilleure mesure prise à l'intérieur. Les carrés mesurent environ 50 m de côté à l'échelle d'une rue et grossissent quand vous dézoomez, si bien qu'un relevé reste visible à l'échelle de la ville.

- **Les couleurs** notent le meilleur SNR du carré par rapport au préréglage de modulation sur lequel la session a été enregistrée, la même notation que le signalemètre : vert est bon, jaune correct, orange mauvais, et rouge trop faible pour s'y fier. Voir [Fonctionnement du signalemètre](signal-meter).
- **Appuyez sur un carré** pour voir son SNR et son RSSI, combien de mesures il contient, combien de nœuds y ont été entendus et l'heure de la dernière réception. Des lignes partent du carré vers chaque nœud entendu directement à cet endroit, dans la couleur du signal de ce nœud, pour voir quel nœud couvre quelle rue. Une ligne s'arrête là où le nœud signale sa position, à la précision qu'il partage ; un nœud qui ne partage aucune position n'a pas de ligne.
- **Afficher en carte de chaleur** remplace les carrés par une lueur douce dans les mêmes couleurs. Chaque couleur luit là où le trajet est passé par des carrés de cette note, donc un endroit où vous êtes resté longtemps ne brille pas davantage qu'un endroit que vous avez seulement traversé. Les carrés ne peuvent pas être touchés lorsque la carte de chaleur est affichée.
- **Dans la [vue réalité augmentée du mesh](#vue-réalité-augmentée-du-mesh)**, les sessions visibles sont peintes au sol autour de vous.
- **Les sessions** sont listées sous l'interrupteur, les plus récentes en premier. L'œil affiche ou masque une session sur la carte, le bouton de téléchargement exporte ses mesures en CSV vers un fichier que vous choisissez, et la corbeille la supprime.

L'enregistrement est désactivé tant que vous ne l'activez pas, et reste actif jusqu'à ce que vous le désactiviez ou que l'application s'arrête, donc il continue d'utiliser la localisation pendant que l'application tourne en arrière-plan. Les mesures sont conservées par radio. Elles restent sur votre appareil sauf si vous les exportez, et elles sont incluses dans une sauvegarde de la base de données. Une mesure est placée là où se trouve la radio : par le GPS de la radio si sa dernière position a moins de 15 secondes, sinon par la position de votre téléphone si elle a moins de 15 secondes et une précision de 50 m, ou si elle n'indique aucune précision. Une radio à position fixe, ou un GPS qui indique qu'elle est immobile, est placée à cette position. Pour une radio connectée par le réseau, la localisation du téléphone n'est utilisée que tant que la radio ne signale aucune position propre, car la radio peut se trouver ailleurs. Sans l'une ni l'autre, rien n'est enregistré ; la ligne sous **Enregistrer** indique ce qui manque, avec un bouton pour accorder l'accès ou ouvrir les réglages de localisation. L'enregistrement est aussi suspendu lorsqu'aucune radio n'est connectée et pendant les 15 premières secondes après la connexion. Le relevé de signal fonctionne sur Android, iPhone/iPad et bureau. Un ordinateur n'a pas de localisation propre : il n'utilise que la position GPS de la radio connectée ; tant que la radio n'en a pas signalé une, la ligne sous **Enregistrer** indique qu'elle est en attente.

## Partage de position

### Activer le partage de position

Votre nœud partage sa position GPS selon :
- **Intervalle de diffusion** — partager la position à intervalle fixe ;
- **Position intelligente** — partager seulement après avoir suffisamment bougé ; **Intervalle minimum** fixe le délai le plus court entre deux diffusions et **Distance minimum** la distance qu'il faut parcourir ;
- **Position fixe** — publier une latitude, une longitude et une altitude saisies à la main au lieu de la lecture GPS ;
- **Mode GPS** — **Activé**, **Désactivé** ou **Absent** sur ce matériel ; proposé seulement lorsque **Position fixe** est désactivée.

Réglez le comportement de la position dans **Réglages → Configuration de l'appareil → Position** ; enregistrer ce réglage redémarre le nœud. Sans connexion, l'écran s'ouvre en lecture seule, avec une invitation à vous connecter avant de modifier quoi que ce soit. Pour la liste complète des champs, voir [Réglages — Radio et utilisateur](settings-radio-user).

### Confidentialité

> 🔒 **Confidentialité :** La position est diffusée à tous les nœuds de votre canal. Si vous ne voulez pas partager votre localisation, réglez **Mode GPS** sur **Désactivé**, ou utilisez une **Position fixe** ailleurs. Pour continuer à partager une position sans vous situer précisément, modifiez le canal dans **Réglages → Canaux**, désactivez **Localisation précise**, et réglez le curseur situé dessous : le canal publie alors une zone approximative, affichée sous forme de ± une distance, au lieu d'un point exact. Un canal qui n'est pas chiffré de façon sûre (une clé d'un octet, la clé par défaut, ou aucune clé sur le canal principal ou sur un canal secondaire dont le principal est l'un de ceux-là) ne peut pas transporter la position précise : l'interrupteur est désactivé avec la mention « Non disponible sur un canal non chiffré de façon sûre », et le curseur s'arrête à 15 bits.

## Sources de cartes

Chaque version propose un sélecteur de fond de carte dans la barre d'outils de la carte. Les versions **Google Play** s'ouvrent sur les types de carte de Google ; les versions **FOSS** et **Bureau** s'ouvrent sur les styles vectoriels de MapLibre. Plus bas dans le sélecteur de fond de carte, les trois offrent les mêmes fonds raster :

| Fond de carte | Remarques |
| --- | --- |
| Normal / Satellite / Terrain / Hybride | Google Play uniquement — types de carte de Google |
| Liberty | Par défaut sur FOSS et Bureau. Carte routière vectorielle |
| Positron | FOSS et Bureau uniquement. Carte vectorielle à faible contraste ; garde les repères des nœuds lisibles |
| Dark | FOSS et Bureau uniquement. Carte vectorielle adaptée aux thèmes sombres |
| OpenStreetMap | Tuiles routières raster classiques |
| OpenTopoMap | Topographique raster |
| USGS Topo / USGS Imagery | Couverture États-Unis uniquement |
| Esri Topo / Esri Imagery | Imagerie topographique et satellite |

Des superpositions peuvent être activées par-dessus n'importe quel fond de carte, depuis la feuille des couches :

- **Radar météo** — réflectivité NOAA NEXRAD (couverture États-Unis) ;
- **Ombrage** — relief du terrain issu d'une source de tuiles en ligne, sur **FOSS** et **Bureau** uniquement ; Google Play dessine l'ombrage à partir du terrain hors ligne téléchargé à la place. Utile pour comprendre pourquoi une liaison échoue, car la portée LoRa est limitée par le relief.

### Ajouter votre propre source de tuiles

Tout point de terminaison de tuiles XYZ peut être ajouté comme fond de carte, sur toutes les versions et sur bureau. Ouvrez **Gérer les sources de tuiles personnalisées** au pied du sélecteur de fond de carte et collez un modèle d'URL utilisant `{z}`, `{x}` et `{y}` — plus `{s}` si le fournisseur utilise des sous-domaines tournants. Par exemple, un service de cartographie national :

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

Sur **Android**, le modèle doit utiliser `https://` ; `http://` ne fonctionne que pour `localhost`.

Les tuiles sont mises en cache sur le disque, donc le déplacement de la carte ne retélécharge pas ce que vous venez de regarder.

Sur **Android**, le même écran importe aussi une archive locale `.mbtiles` pour un usage entièrement hors ligne.

Sur les versions **FOSS**, sélectionnez d'abord un fond vectoriel — Liberty, Positron ou Dark — car un téléchargement est défini par rapport à un style vectoriel, et **Démarrer le téléchargement** reste désactivé sur un fond raster. Cadrez la zone souhaitée à l'écran, puis appuyez sur **Démarrer le téléchargement** dans la section **Gestionnaire de cache** de la feuille des couches : cela crée un lot en pause couvrant le zoom actuel et deux niveaux plus détaillés. Appuyez sur lecture sur la ligne du lot pour le télécharger. Pendant l'ouverture de la base hors ligne, la section affiche une barre de progression. Si elle ne peut pas être ouverte, la section affiche **Cartes hors ligne indisponibles sur cet appareil** et **Démarrer le téléchargement** reste désactivé. Si la zone ne peut pas être enregistrée, la section affiche **Impossible d'enregistrer cette zone pour un usage hors ligne**.

Sur **Google Play**, la section **Gestionnaire hors ligne** de la feuille des couches télécharge à la place ses propres régions hors ligne — eau, routes et limites administratives extraites du jeu de données de fond public Protomaps, dessinées directement comme formes sur la carte plutôt que comme tuiles raster. Cadrez la zone souhaitée, appuyez sur **Démarrer le téléchargement**, et une fois le téléchargement terminé, activez **Afficher sur la carte** pour la dessiner. L'interrupteur est désactivé par défaut, donc un téléchargement ne recouvre jamais la carte en direct sans que vous l'ayez demandé. Sans réseau, il nomme aussi les lieux et les plans d'eau visibles. **Bureau** n'a pas de téléchargements de fonds de carte hors ligne, bien que le terrain hors ligne décrit ci-dessous y fonctionne.

### Terrain hors ligne

L'ombrage et les courbes de niveau peuvent aussi être téléchargés pour un usage hors ligne, pour qu'une zone téléchargée montre toujours pourquoi une liaison échoue sans réseau. Les données de terrain viennent de Mapterhorn et sont créditées sur la carte. Sur **Google Play**, chaque région téléchargée de la liste **Gestionnaire hors ligne** a un bouton **Télécharger le terrain**. Le terrain se rattache à cette région et partage sa limite de stockage ; une zone trop grande pour le terrain vous invite à zoomer ou à choisir une région plus petite. Une fois le terrain téléchargé, le bouton laisse place aux interrupteurs **Ombrage** et **Courbes de niveau**, tous deux désactivés tant que vous ne les activez pas. L'ombrage se dessine à pleine intensité jusqu'à un niveau de zoom au-delà du terrain le plus détaillé téléchargé pour cet endroit, s'atténue de moitié deux niveaux plus loin et disparaît à trois ; les courbes de niveau continuent de s'afficher.
Sur **Google Play**, activer **Ombrage** propose aussi **Assombrir les vallées**, désactivé par défaut, qui assombrit les vallées et les gorges selon la faible part de ciel qu'elles voient, quelle que soit leur orientation par rapport à la lumière. Sur les versions **FOSS** et **Bureau**, la feuille des couches a sa propre section **Terrain hors ligne** : cadrez la zone, appuyez sur **Démarrer le téléchargement**, et l'ombrage et les courbes de niveau se dessinent automatiquement à partir de là, dès que la zone téléchargée est à l'écran.

### Passer hors ligne

Une pastille indiquant **Hors ligne — affichage des données de carte en cache** apparaît sur la carte chaque fois que l'appareil n'a pas de connexion réseau. Sur les versions **Google Play**, si vous avez importé une archive locale `.mbtiles`, la carte bascule dessus dès que le réseau tombe — sans bouton à retenir — et revient à la normale dès la reconnexion, tant que vous n'avez pas choisi un autre fond de carte entre-temps. Sur les versions **FOSS**, une zone hors ligne téléchargée continue de s'afficher toute seule ; la pastille n'y est qu'informative. **Bureau** télécharge le terrain hors ligne mais pas les lots de fonds de carte, donc la pastille y est aussi purement informative.

## Sujets associés

- [Nœuds](nodes) — voir et filtrer votre liste de nœuds
- [Métriques des nœuds](node-metrics) — qualité du signal et historique de position pour chaque nœud
- [Découverte du mesh local](discovery) — traceroute et informations de voisinage pour comprendre la topologie du mesh
- [Unités et langue](units-and-locale) — formats d'affichage des distances et des coordonnées

## Couche de propagation

Les réglages des couches de carte ont une section **Propagation (prévisions météo)** : une couche colorée montre où la météo étend la portée de votre bande radio. Elle propose un choix de type, un curseur de transparence, un curseur d'heure (une prévision sur 24 heures) et l'actualisation automatique. Description : [Fonctions de MT_SW](mt-sw-features). Données : Open-Meteo.com (CC BY 4.0). La prévision est téléchargée pour des **zones** : vous pouvez en ajouter plusieurs (jusqu'à 8), plus petites, plus grandes, plus ou moins détaillées (**Ajouter une zone pour cette vue**, avec un choix de détail : normal, détaillé, très détaillé). Les zones peuvent se chevaucher ; là où c'est le cas, celle à la grille la plus fine est dessinée par-dessus. Chaque zone peut recevoir un nom (un champ de nom lors de l'ajout ; les zones sans nom sont « Zone 1, 2… »), et avec plusieurs zones, leurs contours sont tracés sur la carte. Chaque zone se supprime séparément avec son bouton corbeille, et **Mettre à jour toutes les zones** les télécharge toutes d'un coup, chacune dans ses propres limites. Les zones sont enregistrées sur l'appareil ; l'actualisation automatique les met toutes à jour ensemble dès que la prévision la plus ancienne a quelques heures.
