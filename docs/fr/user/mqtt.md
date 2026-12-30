---
title: MQTT
parent: User Guide
nav_order: 11
last_updated: 2026-12-26
description: Relier votre mesh à Internet — configuration du courtier MQTT, couches de chiffrement et signalement sur la carte.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT relie votre réseau mesh à Internet, ce qui permet de communiquer au-delà de la portée radio.

## Vue d'ensemble

Le module MQTT connecte votre nœud à un courtier MQTT, ce qui permet :
- aux messages d'atteindre des nœuds situés sur d'autres mesh physiques via Internet ;
- l'intégration avec des systèmes de domotique et de supervision ;
- la publication des positions des nœuds sur la carte publique du mesh ;
- des chaînes de données personnalisées pour la journalisation et les alertes.

## Fonctionnement

```text
[Votre nœud] → Radio → [Passerelle avec Wi-Fi] → Courtier MQTT → [Passerelle distante] → Radio → [Nœud distant]
```

Une passerelle disposant d'un accès Internet (Wi-Fi ou Ethernet) publie les messages du mesh sur un sujet MQTT. Les passerelles distantes abonnées au même sujet injectent ces messages dans leur propre mesh local.

## Configuration

### Activer MQTT

1. Ouvrez **Réglages → Configuration du module → MQTT**.
2. Activez **MQTT activé**.
3. Configurez la connexion au courtier :

| Réglage | Description | Par défaut |
|---------|-------------|------------|
| **Adresse** | Nom d'hôte du courtier MQTT. Un champ vide signifie le courtier public | mqtt.meshtastic.org |
| **Nom d'utilisateur** | Authentification auprès du courtier | meshdev |
| **Mot de passe** | Authentification auprès du courtier | large4cats |
| **Chiffrement activé** | Les paquets publiés restent chiffrés avec la clé du canal | Activé |
| **Sortie JSON activée** | Affiché uniquement pour un nœud dont le micrologiciel est plus ancien que 2.8, ou tant que ce réglage est encore actif. Voir [Formats des messages](#formats-des-messages) | Désactivé |
| **TLS activé** | Connexion sécurisée au courtier | Désactivé |
| **Sujet racine** | Sujet de base des messages. Les lettres de tous les alphabets sont acceptées. Un champ vide utilise la valeur par défaut du micrologiciel | `msh`, que le nœud réécrit en `msh/<REGION>` lorsque vous choisissez une région alors qu'il utilise le courtier public |
| **Proxy client MQTT** | Relaie MQTT via l'application connectée | Désactivé |
| **Signalement sur la carte** | Signale la position sur la carte publique | Désactivé |

Une racine que le nœud rejetterait fait passer le champ en rouge et bloque **Enregistrer** : espaces ou caractères de contrôle, `+` ou `#`, une barre oblique finale, deux barres obliques de suite, ou un dernier segment égal à `2`. Le champ accepte au maximum 31 octets (æ, ø et å comptent pour deux) et ignore la saisie au-delà.

### État de la connexion et test de connexion

En haut de l'écran des réglages MQTT, l'état du relais exécuté par cette application s'affiche : **Connecté**, **Connexion en cours…**, **Reconnexion en cours…**, **Déconnecté** ou **Inactif**. L'état est **Inactif** chaque fois que l'application ne relaie pas, y compris dans le cas normal où le nœud rejoint le courtier par son propre Wi-Fi ou Ethernet. La connexion propre du nœud au courtier n'est pas indiquée ici.

Lorsque le courtier accepte la connexion mais refuse un abonnement, l'état indique les sujets refusés et la raison donnée par le courtier : *Connecté, mais le courtier a refusé tous les sujets* si rien n'a été accordé, ou *Connecté, mais le courtier a refusé* suivi des sujets lorsque seuls certains l'ont été. La liste de contrôle d'accès du courtier en est la cause habituelle.

**Tester la connexion** vérifie le courtier avant d'enregistrer les réglages dans le nœud, et distingue les causes d'échec : nom d'hôte non résolu, connexion TCP refusée, échec TLS, délai dépassé, ou identifiants refusés par le courtier avec une raison.

Sur bureau, un courtier dont le certificat provient d'une autorité de certification privée fonctionne une fois que le système d'exploitation fait confiance à cette autorité. Redémarrez l'application après avoir ajouté l'autorité.

Dans l'application web, le navigateur ne peut joindre un courtier que par WebSocket. Avec une adresse de courtier simple, y compris `mqtt.meshtastic.org` par défaut, **Tester la connexion** et **Trouver des sujets près de vous** s'arrêtent avec le message « Un navigateur ne peut joindre MQTT que par WebSocket. Réglez l'adresse du courtier sur son URL wss:// ». Le même message apparaît dans l'état une fois que **Proxy client MQTT** fait relayer l'application ; sans cela, l'état reste **Inactif**. Cela ne concerne que ce que l'application elle-même se connecte ; un nœud qui joint le courtier par son propre Wi-Fi ou Ethernet n'est pas touché.

### Trouver des sujets près de vous

Le sujet de région (`msh/US`) regroupe toutes les passerelles de la région. **Trouver des sujets près de vous**, sous le champ du sujet racine, écoute le courtier pendant une minute et affiche les racines plus précises utilisées autour de vous, avec le nombre de nœuds entendus sur chacune.

- **Près de vous** affiche la région, puis le pays lorsque le courtier le montre utilisé (`msh/EU_868/DE`), puis votre état ou province et votre ville, dont les noms viennent de la position du nœud ou, à défaut, de l'emplacement du téléphone ou de l'ordinateur que vous utilisez. Les noms de lieux proviennent du géocodeur de cet appareil lorsqu'il en a un (Android), qui peut les chercher en ligne ; l'emplacement lui-même n'atteint jamais le courtier. Les racines communautaires dont le nom n'indique pas où elles se trouvent (`msh/US/DMV`) apparaissent lorsqu'elles desservent votre région, à partir d'un répertoire que l'application actualise depuis l'API Meshtastic.
- **Sujets actifs** affiche toutes les autres racines entendues. Les racines de votre état ou de votre ville passent en premier, puis celles des états voisins, puis les autres.
- **Sujet personnalisé** accepte toute racine que le nœud accepte : jusqu'à 31 octets (les lettres comme æ, ø et å en comptent deux), sans barre oblique finale, sans `+` ni `#`. Les suggestions gardent les lettres propres à votre lieu : une racine comme `msh/EU_868/NO/Østlandet` est proposée et enregistrée telle quelle.

Le module de recherche ne fait que s'abonner et ne publie rien. Choisir un sujet remplit le champ du sujet racine, et rien n'est envoyé au nœud tant que vous n'avez pas enregistré. Il faut que la région LoRa soit réglée. Sans position, ou sur bureau, il affiche tout de même la région et toutes les racines entendues.

### Proxy MQTT dans cette application

Si votre nœud n'a pas d'accès Internet propre, il peut utiliser l'application comme passerelle MQTT. Activez **MQTT activé** et **Proxy client MQTT** dans la configuration du module. L'application relaie alors le trafic MQTT entre le nœud et le courtier, via la connexion Internet de votre téléphone ou de votre ordinateur.

L'interrupteur **Proxy MQTT dans cette application**, en haut de l'écran des réglages MQTT, indique si ce relais fonctionne et permet de le couper (ou de le relancer) immédiatement, sans modifier ni réenregistrer la configuration MQTT du nœud. Une racine de sujet contenant `+` ou `#` arrête le relais avec le message **MQTT arrêté : la racine du sujet contient + ou #. Retirez-le dans les réglages MQTT.** Retirez le caractère, enregistrez les réglages MQTT, puis réactivez le relais une fois que le nœud s'est reconnecté.

Sur Android, l'application empêche le téléphone de se mettre en veille tant que le relais est connecté au broker, afin que les messages continuent d'être transmis écran éteint. Cela consomme davantage de batterie. Désactivez l'interrupteur lorsque vous n'avez pas besoin du relais.

### Courtier public par défaut

La communauté gère un courtier public à l'adresse `mqtt.meshtastic.org`. Il est destiné à un usage général et aux tests.

Lorsque cette application relaie MQTT pour le nœud, les connexions à ce courtier utilisent toujours TLS sur le port 8883, même si **TLS activé** est désactivé. Cette mise à niveau relève de l'application elle-même, et l'interrupteur l'indique. Un nœud qui joint le courtier par son propre Wi-Fi ou Ethernet n'impose rien : il utilise **TLS activé** tel qu'enregistré, donc activez-le vous-même, faute de quoi le nœud se connecte en clair sur le port 1883. Pour tout autre courtier, l'interrupteur décide dans les deux cas. Un port écrit dans l'adresse, comme dans `broker.example.com:8884`, est conservé ; sans port, TLS utilise le 8883 et les connexions simples le 1883.

> 🔒 **Confidentialité :** Les messages sur le courtier public peuvent être lus par quiconque s'y abonne. Utilisez toujours le chiffrement des canaux pour les communications privées.

### Courtier privé

Pour une meilleure confidentialité et un meilleur contrôle, vous pouvez faire tourner votre propre courtier MQTT :
- Mosquitto (léger, libre)
- HiveMQ
- EMQX

Configurez votre nœud pour pointer vers votre courtier privé, avec les identifiants appropriés.

## Signalement sur la carte

Lorsque **Signalement sur la carte** est activé, votre nœud publie périodiquement un rapport de carte sur le courtier. Ce rapport part non chiffré, quelles que soient les clés de vos canaux, et contient l'identifiant de votre nœud, son nom long et court, sa position approximative, le modèle matériel, le rôle, la version du micrologiciel, la région LoRa, le préréglage de modulation et le nom du canal principal.

Activer cette option ouvre une carte de consentement. Activez **J'accepte.** et choisissez un **Intervalle de publication sur la carte** d'une heure ou plus : l'écran n'enregistre rien tant que vous ne l'avez pas fait. Un curseur, sans étiquette propre, règle la précision de la position de 12 à 15, et l'application affiche la précision obtenue sous forme de distance ±, pour que vous puissiez publier une position approximative plutôt qu'exacte.

Les rapports apparaissent sur [meshmap.net](https://meshmap.net) et des services communautaires de cartes similaires.

> 🔒 **Confidentialité :** Un rapport de carte peut être lu par quiconque s'abonne au courtier. Laissez **Signalement sur la carte** désactivé si vous ne voulez pas publier votre position approximative.

## Liaison montante et descendante

| Sens | Description |
|------|-------------|
| **Liaison montante** | Messages du mesh → courtier MQTT |
| **Liaison descendante** | Messages du courtier MQTT → mesh |

La liaison montante et la liaison descendante sont des réglages par canal, et non des réglages du module MQTT. Ouvrez **Réglages → Canaux**, appuyez sur le canal et utilisez **Liaison montante MQTT activée** et **Liaison descendante MQTT activée**. Chaque canal que vous voulez relier vers l'extérieur doit avoir la liaison montante activée, et chaque canal dans lequel vous voulez injecter le trafic MQTT doit avoir la liaison descendante activée.

## Formats des messages

Les passerelles publient les paquets sous forme de protobufs binaires du mesh sur le sujet `/2/e/`, celui qu'utilise la liaison entre nœuds du mesh.

Le micrologiciel 2.7 et plus ancien peut aussi publier du JSON lisible sur le sujet `/2/json/` pour des consommateurs extérieurs au mesh, comme des tableaux de bord et la domotique, lorsque `json_enabled` est activé. Le micrologiciel 2.8 a supprimé la prise en charge du JSON et ignore ce champ. L'application n'affiche **Sortie JSON activée** que pour un nœud sur un micrologiciel plus ancien, ou tant que ce réglage est encore actif ; dans ce cas, le proxy MQTT de l'application s'abonne aussi au sujet `/2/json/` et décode ces charges utiles.

## Chiffrement et confidentialité

Le modèle de chiffrement en couches :

1. **Le chiffrement du canal** se fait sur le mesh *avant* MQTT. Si votre canal a une PSK, la charge utile MQTT est déjà chiffrée : le courtier et les abonnés ne voient que le texte chiffré.
2. **Chiffrement activé** (réglage du module) détermine quelle copie du paquet la passerelle publie : ce n'est pas une couche supplémentaire. Laissé activé, le courtier reçoit le paquet encore chiffré avec votre clé de canal. Désactivé, la passerelle publie le paquet déchiffré, et quiconque est abonné au sujet lit vos messages en clair. Ne le désactivez que si vous possédez le courtier et voulez des charges utiles en clair pour un tableau de bord.
3. **TLS** chiffre la connexion TCP vers le courtier lui-même, pour empêcher l'écoute au niveau du réseau.

> 🔒 **Sécurité :** Le canal public par défaut a une clé connue de tous. Les messages du canal par défaut envoyés via MQTT sont en pratique **non chiffrés** : n'importe qui peut les décoder. Utilisez toujours une PSK personnalisée pour les communications privées.

## Bonnes pratiques

- Utilisez le chiffrement au niveau du canal (PSK) sur les canaux reliés à MQTT.
- N'activez pas MQTT sur un nœud sans accès Internet propre, sauf si **Proxy client MQTT** est activé (le nœud met en file d'attente les messages qu'il ne peut pas envoyer et gaspille de la mémoire).
- Utilisez un courtier privé pour les déploiements sensibles.
- Tenez compte du temps d'antenne lorsque vous descendez des messages depuis des sujets MQTT chargés : chaque message descendu consomme du temps d'antenne sur votre mesh local.
- Envisagez la liaison montante seule si vous voulez seulement surveiller votre mesh à distance sans réinjecter de messages.

## Dépannage

### MQTT ne se connecte pas

- **Vérifiez le Wi-Fi** : la passerelle doit avoir une connexion Internet active (Wi-Fi ou Ethernet). MQTT ne fonctionne pas sur la liaison radio LoRa elle-même.
- **Vérifiez les identifiants** : avec des identifiants incorrects, la plupart des courtiers échouent silencieusement. Vérifiez les espaces en fin de champ.
- **Pare-feu** : le port 1883 (MQTT) ou 8883 (MQTT sur TLS) doit être accessible. Certains réseaux n'autorisent que le trafic web (ports 80 et 443).
- **Résolution DNS** : si vous utilisez un nom d'hôte de courtier personnalisé, vérifiez que le nœud peut le résoudre. Essayez directement l'adresse IP du courtier.

### Les messages ne sont pas relayés

- **Vérifiez les réglages de liaison montante et descendante** : si seule la liaison montante est activée, les messages vont du mesh vers MQTT mais pas dans l'autre sens. Activez la liaison descendante sur la passerelle réceptrice.
- **Canal différent** : les deux passerelles doivent partager le même canal avec la même PSK. Une différence signifie que les messages sont chiffrés avec des clés différentes et apparaissent comme du bruit.
- **Sujet différent** : les deux passerelles doivent utiliser exactement la même racine de sujet. Sur le courtier public, le réglage d'une région réécrit une racine par défaut en `msh/<REGION>` (par exemple `msh/US`), donc les passerelles de régions différentes ne se rencontrent pas tant que vous ne donnez pas à toutes deux la même racine explicite. Les micrologiciels 2.8.0 et plus anciens réécrivent aussi une racine commençant par `msh` sur un courtier privé.
- **Ignorer MQTT est activé** : dans une région soumise à une limite de cycle d'utilisation, le nœud active **Ignorer MQTT** (configuration LoRa, **Avancé**) lorsque vous réglez la région, et supprime alors chaque paquet arrivé via MQTT. Désactivez-le sur les nœuds récepteurs, pas seulement sur la passerelle.
- **OK pour MQTT est désactivé** : sur un courtier public, une passerelle ne relaie vers Internet les paquets d'autres nœuds que si le nœud émetteur a **OK pour MQTT** (configuration LoRa, **Avancé**) activé. Votre propre trafic est relayé dans tous les cas ; celui de vos voisins ne l'est pas tant qu'ils n'ont pas accepté.

## Sujets associés

- [Réglages — Modules et administration](settings-module-admin) — référence de la configuration du module MQTT
- [Messages et canaux](messages-and-channels) — chiffrement des canaux et configuration de la PSK
- [Guide d'intégration MQTT](https://meshtastic.org/docs/software/integrations/mqtt) — documentation détaillée MQTT sur meshtastic.org
