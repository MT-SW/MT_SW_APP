---
title: Connexions
parent: Guide de l'utilisateur
nav_order: 2
last_updated: 2027-01-01
description: Connectez votre téléphone, votre ordinateur ou votre navigateur à un nœud du mesh par Bluetooth, USB, TCP/IP ou WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Connexions

MT_SW prend en charge plusieurs méthodes de transport pour communiquer entre votre téléphone ou votre ordinateur et un nœud.

## Bluetooth (BLE)

Le Bluetooth Low Energy est la méthode de connexion par défaut et la plus courante sur Android.

### Appairer une radio

1. Allumez votre nœud. La plupart des nœuds annoncent leur présence en Bluetooth dès leur démarrage, il n'y a donc pas de mode d'appairage à activer. Les nœuds dotés d'un écran tactile couleur sortent d'usine avec le Bluetooth désactivé : activez-le d'abord depuis le menu affiché sur l'écran du nœud.
2. Ouvrez l'application et allez dans l'onglet **Connexion**.
3. Touchez **Rechercher des appareils Bluetooth**. Les nœuds du mesh à proximité apparaissent dans la liste.
4. Sélectionnez votre nœud dans la liste.
5. Android vous demande de l'appairer. Si votre nœud a un écran, il affiche un code PIN à six chiffres. Saisissez-le dans la boîte de dialogue Android. Si votre nœud n'a pas d'écran, le code PIN est `123456`.

![Recherche d'appareils Bluetooth, avec un nœud détecté dans la liste](../../assets/screenshots/connections_bluetooth_scan.png)

### Se connecter depuis un code QR ou une étiquette NFC

Certains nœuds sont livrés avec un code de connexion, imprimé sur une étiquette ou affiché sur l'écran du nœud. Scannez-le avec l'appareil photo de votre téléphone, ou ouvrez le bouton flottant de l'onglet **Connexion**, touchez **Scanner le code QR de connexion** et pointez-le vers le code. Le même bouton accepte aussi le lien collé sous forme d'URL. Un code peut aussi provenir d'une étiquette NFC : approchez le téléphone d'une étiquette contenant le lien sous la forme `meshtastic://meshtastic/connections`, ou choisissez d'abord **Scanner le code de connexion NFC** depuis le bouton. L'application demande s'il faut se connecter et affiche l'adresse du nœud, ainsi que son code PIN d'appairage si le code en contient un. Touchez **Connecter** et l'application copie le code PIN puis s'appaire. Jusqu'à Android 16, l'application saisit le code PIN à votre place ; si Android le refuse, la boîte de dialogue d'appairage vous le demande. Sur Android 17, la boîte de dialogue d'appairage le demande et vous le collez. Option MT_SW : si vous avez activé le menu d'import dans la barre supérieure (Paramètres, fonctions MT_SW), le même menu devient le bouton plus en haut de l'onglet **Connexion**, à la place du bouton flottant. Sur iPhone/iPad, le menu scanne avec l'appareil photo (iOS demande l'autorisation de la caméra) ou accepte le lien sous forme d'URL ; les étiquettes NFC ne sont pas disponibles sur ces appareils.

Un code scanné qui n'est pas un code de connexion mesh, ou dont l'adresse n'est pas utilisable par l'application, affiche « Ce code n'est pas un code de connexion mesh. » et ne connecte à rien. Une adresse réseau doit avoir un hôte, et une adresse USB doit avoir un nom de port. Un code PIN présent dans le code qui n'est pas composé de six chiffres entre 100000 et 999999 (donc sans zéro en tête) est ignoré, et l'appairage le demande normalement.

Pour créer un code de connexion pour le nœud auquel vous êtes connecté, appuyez sur **Imprimer l'étiquette** sur la carte de connexion. Cela imprime une étiquette de connexion sur une imprimante d'étiquettes Niimbot D110 ou B1, de la même façon qu'un [contact s'imprime en badge](nodes#printing-a-name-tag), avec les noms du nœud à côté du code, sous une bande SCAN TO CONNECT, sur toutes les longueurs d'étiquette. La ligne du bas indique comment la lecture établit la connexion (Bluetooth, Wi-Fi ou Ethernet, avec « PIN » lorsque le code en contient un) et ajoute l'ID du nœud lorsque la place le permet ; la carte d'une B1 affiche l'ID du nœud sur une ligne à part, et son étiquette de 70 mm indique comment la lecture établit la connexion sous le nom court, avec l'ID du nœud dans la bande en bas. Le bouton apparaît sur un téléphone Android avec Bluetooth, pour un nœud connecté en Bluetooth ou par le réseau ; une connexion USB n'a pas de code à partager.

> 🔒 **Sécurité :** Lorsque le nœud est connecté en Bluetooth et s'appaire avec un code PIN fixe entre 100000 et 999999, le code contient ce PIN, et quiconque scanne l'étiquette peut s'appairer avec le nœud. Désactivez **Inclure le code PIN d'appairage** dans la feuille d'impression pour n'imprimer que l'adresse. Le PIN n'est jamais imprimé en clair, et l'application ne le définit ni ne le modifie jamais. Un nœud connecté par le réseau, ou qui s'appaire avec un PIN aléatoire ou sans PIN, reçoit un code sans PIN.

Pour changer la méthode d'appairage, ou activer le Bluetooth pour un nœud qui le sort désactivé, ouvrez **Paramètres → Configuration de l'appareil → Bluetooth**. Voir [Paramètres : radio et utilisateur](settings-radio-user). Pour plus d'informations, voir la [configuration Bluetooth](https://meshtastic.org/docs/configuration/radio/bluetooth) sur meshtastic.org.

Utilisez le sélecteur de transport, une rangée de boutons segmentés sous la carte de connexion, pour passer entre les transports Bluetooth, Réseau et USB (un seul est actif à la fois) :

![Écran de connexion avec le sélecteur de transport affichant Bluetooth, Réseau et USB](../../assets/screenshots/connections_transport_filters.png)

Sur un matériel sans Bluetooth LE, le sélecteur n'affiche pas **Bluetooth**, et sur un matériel sans hôte USB, il n'affiche pas **USB**. Lorsque **Réseau** est le seul transport restant, le sélecteur est masqué.

> 💡 **Astuce :** Si votre nœud n'apparaît pas, vérifiez qu'il n'est pas déjà connecté à un autre téléphone, ou qu'il n'est pas hors de portée.

L'écran indique ce qui, côté application, bloque une recherche, avec la solution associée :

| Ce que vous voyez | Ce que cela signifie |
|---|---|
| Une carte demandant les **Appareils à proximité** | L'autorisation n'a pas été accordée. **Accorder l'autorisation** la demande ; une fois qu'Android cesse de la demander, le bouton devient **Ouvrir les paramètres**. |
| **Le Bluetooth est désactivé** | L'adaptateur est désactivé — la carte ouvre les paramètres Bluetooth. |
| **La recherche Bluetooth nécessite aussi les services de localisation** | Android 11 et plus ancien uniquement : l'autorisation est accordée, mais l'interrupteur système de localisation est désactivé. |
| Aucune carte, et **Aucun appareil Bluetooth détecté** sous l'en-tête | Rien de ce côté ne bloque la recherche. Le nœud est hors de portée, éteint ou déjà connecté ailleurs. |

L'explication se trouve dans cette carte, et non dans le bouton de recherche : toucher **Rechercher des appareils Bluetooth** après avoir refusé une fois demande à nouveau l'autorisation directement à Android.

### État de la connexion

L'icône de l'onglet **Connexion** dans la barre de navigation indique l'état de la connexion par sa couleur :

| Icône | État | Description |
|------|-------|-------------|
| 🟢 | Connecté | Liaison active avec le nœud. Le badge indique le transport utilisé : Bluetooth, Wi-Fi ou USB |
| 🟠 | Connexion en cours | Connexion, chargement de la configuration et de la liste des nœuds du nœud, ou reconnexion après une coupure avec un compte à rebours avant la prochaine tentative |
| 🔴 | Déconnecté | Aucune connexion active, ou l'application a cessé d'essayer après un échec. Touchez **Connecter** pour réessayer |
| 🟡 | Appareil en veille | Un nœud économe en énergie a coupé sa liaison Bluetooth pour dormir. L'application attend qu'il se réveille et se reconnecte, sans échec |

Ce sont les quatre états que l'application modélise. « Appareil en veille » est normal avec les configurations économes en énergie et ne demande aucune action.

Pendant la connexion, un indicateur affiche l'état en cours — touchez **Arrêter la connexion** pour abandonner la tentative :

![État de connexion en cours](../../assets/screenshots/connections_connecting.png)

La ligne d'état indique l'étape en cours : connexion à la radio, puis chargement de sa configuration et de sa liste de nœuds. Une étape qui dure moins d'une demi-seconde est sautée au lieu d'apparaître un bref instant. Après une coupure, un compte à rebours précède la prochaine tentative. **En attente de connexion** signifie qu'une autre partie de l'application utilise la liaison, par exemple une mise à jour du firmware par USB ; la connexion démarre quand elle est terminée. Lorsqu'une tentative échoue, une ligne dessous indique la raison :

| Message | Que faire |
|---|---|
| Radio introuvable | Allumez le nœud et rapprochez-vous. |
| Connexion impossible | Déconnectez le nœud de toute autre application ou appareil. Sinon, rapprochez-vous, ou oubliez le nœud dans vos paramètres Bluetooth et appairez-le à nouveau. |
| La radio nécessite un appairage | Appairez-la lorsque le système le demande, avec le code PIN affiché sur l'écran du nœud, ou son code PIN fixe s'il en a un. |
| La radio a refusé la connexion | Généralement un appairage manquant : réessayez et saisissez le code PIN lorsqu'il est demandé. |
| Échec de l'appairage | Vérifiez le code PIN et appairez à nouveau. |
| La connexion a été coupée | Rapprochez-vous. L'application continue de réessayer. |
| Le Bluetooth est désactivé | Activez-le. Sur Android 11 et plus ancien, le message mentionne aussi les services de localisation, nécessaires à la recherche sur ces versions. |

Le texte d'erreur propre à la plateforme est envoyé au journal de l'application, pas à la carte.

Une fois connectée, la carte de connexion affiche le nom du nœud et la version de son firmware, sa puissance de signal en Bluetooth, ainsi que son préréglage de modem LoRa et sa région, par exemple « Longue portée - Rapide · États-Unis ». Un nœud sur des réglages de modem personnalisés affiche **Personnalisé** à la place du préréglage. Touchez la ligne du préréglage pour ouvrir l'écran LoRa.

Si aucun nœud n'est encore choisi, la carte de connexion affiche **Aucun appareil sélectionné**. Un volet sans rien à lister l'indique sous son en-tête, avec une indication :

| Volet | Ce qu'il affiche |
|---|---|
| Bluetooth | **Aucun appareil Bluetooth détecté**, et « Vérifiez que vous êtes à portée de l'appareil. » Lancez une recherche depuis l'en-tête. |
| Réseau | **Aucun appareil réseau détecté**, et « Vérifiez que vous êtes connecté au même réseau que l'appareil. » Affiché uniquement tant que rien n'a été découvert et que **Appareils réseau récents** est vide. **Ajouter un appareil manuellement…** reste disponible en dessous. |
| USB | **Aucun appareil USB détecté**, et « Branchez un appareil avec un câble de données USB pour utiliser le port série. » Dans un navigateur, **Aucun appareil série ajouté**, avec un renvoi vers **Ajouter un appareil série…**. |

### Dépannage du Bluetooth

- **Nœud introuvable :** désactivez puis réactivez le Bluetooth. Sur Android 11 et plus ancien, vérifiez aussi que les services de localisation du système sont activés. Ces versions ne renvoient aucun résultat de recherche sans eux.
- **La recherche Bluetooth n'a pas pu démarrer :** réessayez, et désactivez puis réactivez le Bluetooth si cela se reproduit.
- **La connexion se coupe :** rapprochez-vous du nœud ; vérifiez les interférences.
- **L'appairage a échoué, ou n'a pas abouti :** vérifiez que l'autorisation **Appareils à proximité** est accordée, puis appairez à nouveau.
- **Appairage refusé :** oubliez l'appareil dans les paramètres Bluetooth d'Android et réessayez.
- **Impossible d'établir une connexion stable après plusieurs tentatives :** l'application a cessé de réessayer après trois échecs de négociation. Un nœud qui échoue sans cesse ici plante généralement à la reconnexion. Éteignez puis rallumez le nœud, puis touchez-le à nouveau dans l'onglet **Connexion** pour lancer une tentative propre.

## USB série

Les connexions USB offrent une alternative filaire, utile sur ordinateur ou lorsque le Bluetooth n'est pas disponible.

### Configuration

1. Branchez votre nœud à votre téléphone avec un câble de données USB. Les câbles de charge seule ne transportent pas de données, et un nœud branché avec un tel câble n'apparaît jamais dans la liste.
2. L'application demande l'autorisation USB. Touchez **Autoriser**.
3. La connexion s'établit automatiquement.

> ℹ️ **Remarque :** Les connexions USB exigent la prise en charge de l'OTG sur les appareils Android.

### Dépannage USB

- **Autorisation USB refusée :** débranchez le nœud puis rebranchez-le. Android redemande l'autorisation à la reconnexion.
- **Aucun nœud dans la liste :** vérifiez que le câble transporte des données et non uniquement de l'alimentation, et que le téléphone prend en charge l'OTG.

## TCP/IP (réseau)

Certains nœuds du mesh prennent en charge la connectivité Wi-Fi/Ethernet, ce qui permet des connexions TCP sur votre réseau local. Connectez d'abord le nœud à votre réseau. Connectez-vous à lui en Bluetooth ou en USB, ouvrez **Paramètres → Configuration de l'appareil → Réseau**, puis, sous **Options Wi-Fi**, activez **WiFi activé** et saisissez le **SSID** et le **Mot de passe**. L'écran Réseau n'apparaît que pour les nœuds dont le matériel prend en charge le Wi-Fi ou l'Ethernet. Une fois que le nœud a une adresse, revenez et connectez-vous-y par le réseau.

### Se connecter par le réseau

1. Assurez-vous que le nœud se trouve sur le même réseau local que votre téléphone ou votre ordinateur.
2. Dans l'onglet **Connexion**, sélectionnez **Réseau** dans le sélecteur de transport.
3. Choisissez le nœud de deux façons :
   - **Rechercher des appareils réseau** : activez cette option pour découvrir automatiquement les nœuds qui s'annoncent sur le réseau local (mDNS / `_meshtastic._tcp`). Les appareils trouvés apparaissent dans la liste ; touchez-en un pour vous connecter.
   - **Ajouter un appareil manuellement…** : saisissez l'adresse IP (ou le nom d'hôte) et le port (par défaut : `4403`) du nœud, ou une URL `ws://` ou `wss://` pour l'atteindre en WebSocket (voir ci-dessous).
4. Les adresses réseau déjà utilisées sont mémorisées sous **Appareils réseau récents** pour la reconnexion (appui prolongé pour en supprimer une).

### WebSocket

Un nœud dont le firmware sert l'API téléphone WebSocket répond sur `/api/v1/ws`. Le firmware publié ne la sert pas encore. Saisissez son adresse sous forme d'URL, par exemple `ws://192.168.1.50` ou `wss://meshtastic.local:9443`. Le chemin vaut par défaut `/api/v1/ws`, et le port s'écrit dans l'URL : le champ de port n'est donc pas utilisé. Les nœuds utilisent un certificat auto-signé que l'application ne reconnaît pas ; sur Android et sur bureau, connectez-vous donc avec `ws://`.

Si le nœud ne répond rien sur `/api/v1/ws`, l'application indique que son firmware ne prend pas encore en charge les connexions WebSocket, et qu'il faut mettre à jour le firmware ou se connecter en TCP. Si le nœud refuse la connexion pour une autre raison, ou si l'adresse a un autre chemin, l'application demande de vérifier que le chemin est bien `/api/v1/ws` et que le firmware du nœud dispose de l'API WebSocket. L'application refuse une adresse WebSocket sur le port `4403`, l'API TCP du nœud, ainsi qu'une adresse dont le schéma ne correspond pas au port : `ws://` sur `443` ou `9443`, les ports sur lesquels le firmware sert le TLS. Les adresses qui ne diffèrent que par la casse du schéma ou de l'hôte, ou par un port par défaut (`80` pour `ws://`, `443` pour `wss://`), désignent le même appareil.

La découverte réseau utilise mDNS, qui ne fonctionne que lorsque le téléphone et le nœud sont sur le même sous-réseau. Si le téléphone n'est pas du tout connecté au Wi-Fi, l'application avertit qu'une recherche réseau risque de ne rien trouver. Sur Android 17 et plus récent, l'application a besoin de l'**autorisation de réseau local** pour atteindre un nœud sur votre propre Wi-Fi, et pas seulement pour le découvrir : saisir l'adresse à la main ne contourne donc pas une autorisation refusée. Accordez-la depuis la carte du volet Réseau, ou depuis la section **Autorisations** des **Paramètres**. Un nœud accessible par une adresse publique, ou joint par un VPN, n'a besoin d'aucune autorisation.

### Quand utiliser TCP

- Le nœud se trouve sur le même réseau local ;
- Test avec un nœud simulé ;
- Environnements où le Bluetooth subit des interférences.

### Configuration Wi-Fi pour mPWRD-OS

**Paramètres → Configuration Wi-Fi pour mPWRD-OS** est un outil distinct et plus restreint. Il envoie les identifiants Wi-Fi en Bluetooth, uniquement aux appareils **mPWRD-OS**, avec leur propre protocole. Il ne configure pas le Wi-Fi d'un nœud mesh ordinaire. Il est disponible sur Android, sur bureau et sur le web.

1. Ouvrez l'écran et attendez pendant que l'application recherche en Bluetooth, puis touchez votre appareil dans la liste. Chaque ligne affiche le nom de l'appareil et sa puissance de signal, ainsi que son adresse Bluetooth lorsque la plateforme la fournit (Android, et bureau sous Linux). Sous macOS, iOS et dans le navigateur, la plateforme masque l'adresse : choisissez alors par nom. Touchez **Rechercher à nouveau** si l'appareil n'est pas listé. Dans un navigateur, **Choisir un appareil** ouvre la liste propre au navigateur.
2. Un lien désignant un appareil par son adresse affiche d'abord cette adresse, ainsi que les boutons **Connecter** et **Annuler**. Comparez l'adresse avec celle de l'appareil, puis touchez **Connecter**. Lorsque la plateforme ne fournit pas d'adresses, le lien ne peut pas être utilisé : l'écran l'indique et vous choisissez vous-même l'appareil.
3. Touchez **Rechercher des réseaux**, puis choisissez un réseau dans **Réseaux disponibles**, ou activez **Réseau masqué** et saisissez le nom dans **Nom du réseau (SSID)**.
4. Saisissez le **Mot de passe** et touchez **Appliquer**.
Lorsque l'appareil rejoint le réseau, l'écran affiche **Appareil connecté** avec son **Adresse IP** (**IP indisponible** lorsqu'il n'en a pas transmis), ainsi qu'une carte **Terminer la configuration de l'appareil** avec l'identifiant par défaut et un bouton **Ouvrir un client SSH**. Connectez-vous en SSH pour changer le nom d'utilisateur et le mot de passe par défaut.

Si le scan indique **Aucun réseau trouvé** ou échoue complètement, rapprochez le téléphone de l'appareil et relancez le scan. Si **Échec de l'application de la configuration Wi-Fi** apparaît, vérifiez le mot de passe et réessayez.

## Après votre première connexion

Être connecté ne signifie pas pouvoir émettre.

Un nœud sort d'usine sans région LoRa définie, et il n'émet pas tant que vous n'en avez pas réglé une. La première fois que vous connectez un tel nœud, l'application ouvre une configuration guidée, et l'onglet **Connexion** affiche une carte **Définir votre région** qui la rouvre. La configuration commence par une présentation (**Suivant**, ou **Pas maintenant** pour quitter) et vous fait passer par quatre choix avant un récapitulatif :

1. **Région.** Recherchez dans la liste la région où vous vous trouvez. L'application propose celle qui correspond à vos paramètres de langue et de région ; confirmez-la ou choisissez-en une autre. **Suivant** reste indisponible tant qu'aucune région n'est choisie.
2. **Préréglage.** Le préréglage de modem définit la portée et le débit du mesh, et tous les membres d'un mesh utilisent le même. **Enregistrer** écrit la région et le préréglage ensemble. Sur un firmware plus ancien que 2.8, le nœud redémarre après l'enregistrement, et la configuration reprend dès qu'il se reconnecte.
3. **Nom.** Saisissez les noms que les autres voient dans leurs listes de nœuds et sur leurs cartes. Sur un firmware qui le propose, la page comporte aussi un **Message d'état**. **Enregistrer** écrit les noms, et **Passer** continue sans rien enregistrer. Les opérateurs radioamateurs titulaires d'une licence passent cette page.
4. **Mesh à proximité.** Sur un nœud disposant du module [Balise mesh](discovery#balise-mesh), activez **Écouter les balises** pour recevoir les invitations des mesh voisins, puis touchez **Rejoindre** ou **Ajouter le canal** sur l'un de ceux que vous avez entendus.

La configuration n'écrit que sur le nœud auquel vous êtes connecté, et seulement tant que cette connexion tient. Si vous fermez la configuration, l'application ne la rouvre pas d'elle-même pour ce nœud. Une fois la région définie, la carte n'est plus affichée. L'écran **Paramètres** comporte une ligne pour votre propre nœud, qui affiche **Configurer la radio** tant que la région n'est pas définie, puis **Modifier les réglages radio**.

Une fois la région définie, l'onglet vous avertit aussi si le nœud est en réception seule : une carte **L'émission est désactivée**, qui indique « Cet appareil peut recevoir mais n'enverra rien par LoRa. » Touchez-la pour ouvrir l'écran LoRa et réactiver **Émission activée**. Une région non définie empêche déjà le nœud d'émettre ; l'application signale donc ce point en premier et retient la carte d'émission tant que vous n'avez pas défini de région.

Ces cartes n'apparaissent que pour le nœud auquel vous êtes connecté, lorsqu'il n'est pas en mode géré et que ses réglages sont modifiables.

Pour plus d'informations, voir [Paramètres : radio et utilisateur](settings-radio-user#configuration-lora).

### Mode transparent

Un nœud en mode transparent sert de radio à un autre programme, comme meshtasticd. Il transmet les trames LoRa brutes à ce programme et ne fait rien d'autre : la messagerie, les positions, les mises à jour des nœuds et l'administration à distance ne fonctionnent donc pas depuis l'application.

Lorsque vous vous connectez à un nœud dont le mode transparent est activé, l'application affiche un avis avec deux choix :

- **Désactiver** retire le mode transparent et laisse tous les autres réglages LoRa tels quels. Cela arrête tout hôte qui utilise le nœud comme radio. L'application confirme la réussite lorsque le nœud valide que le réglage est désactivé. Si le nœud indique encore qu'il est activé, ou ne répond pas, l'avis le signale et propose **Réessayer**.
- **Laisser activé** ferme l'avis. Une carte **Le mode transparent est activé** reste dans l'onglet **Connexions** pendant toute la connexion ; touchez-la pour rouvrir l'avis. L'avis revient aussi la prochaine fois que vous vous connectez au nœud.

Tant que le mode transparent est activé, la zone de rédaction des messages est remplacée par une ligne indiquant que l'envoi est désactivé, et un renvoi ou une réaction est refusé pour la même raison. Une réponse saisie dans une notification de message est elle aussi refusée, et une notification indique la raison.

Vous pouvez aussi modifier ce réglage dans **Paramètres → LoRa**, sur la carte **Avancé**, pour le nœud auquel vous êtes connecté. Le désactiver là-bas se confirme de la même façon : l'avis relit le réglage et indique le résultat. L'activer se confirme aussi : l'enregistrement se termine lorsque le nœud signale le mode transparent activé. Un firmware qui ne prend pas en charge le mode transparent ignore le réglage, et l'enregistrement l'indique.

Remplacer vos canaux à partir d'un lien ou d'un code QR, ou importer un fichier de configuration, laisse le mode transparent tel qu'il est sur le nœud.

## Notifications adaptatives

Sur Android 16 et plus récent, **Paramètres** comporte une ligne **Notifications adaptatives** juste au-dessus de la section d'informations (à côté de la gestion des notifications de l'application). Elle place dans la barre d'état et dans la notification du service une seule chose que vous choisissez :

- **État du mesh :** tout ce qui concerne votre nœud — la connexion, le nombre de nœuds en ligne, les messages non lus, la batterie, le temps de fonctionnement, la charge du canal et le temps d'antenne, le trafic (envoyés, reçus, erronés, doublons, relayés), le niveau de bruit et la charge matérielle : processeur (CPU), RAM, mémoire flash, PSRAM et puissance du signal Wi-Fi (selon ce que le nœud signale). La barre d'état affiche les nœuds en ligne, par exemple `5/12`.
- **Suivre un nœud :** la batterie, le signal, le rôle, la charge du canal et le temps d'antenne, le trafic, ainsi que la charge du processeur et de la mémoire du nœud choisi (ce qu'il a envoyé en dernier), l'heure de sa dernière réception, ses sauts et sa distance par rapport à votre nœud. La barre d'état affiche sa batterie, ou le temps écoulé depuis sa dernière réception lorsqu'il ne signale pas de batterie. Choisissez le nœud dans une liste où les favoris viennent en premier, puis les nœuds entendus le plus récemment, ou recherchez-le par son nom.

Touchez la ligne pour en démarrer une, passer à l'autre ou l'arrêter. Une seule fonctionne à la fois, et elle est désactivée tant que vous ne la démarrez pas. Dans les détails d'un nœud, **Suivre dans les notifications adaptatives** démarre directement le suivi de ce nœud.

Pendant qu'une fonction tourne, la ligne indique ce qu'elle affiche et comporte un bouton **Arrêter**, et la notification du service porte elle-même l'action **Arrêter les notifications adaptatives**. L'une ou l'autre l'arrête et laisse la radio connectée ; la notification revient à son état de connexion habituel et à ses statistiques de mesh.

Une liaison coupée maintient la fonction en marche et affiche l'état de la connexion jusqu'au retour du nœud. Se déconnecter, changer de nœud, ou supprimer ou ignorer le nœud suivi arrête la fonction. Si la ligne indique que les notifications adaptatives sont désactivées pour l'application, Android les affiche comme une notification ordinaire tant que vous ne les autorisez pas dans les paramètres système.

## Comportement de reconnexion

L'application se reconnecte au dernier nœud sélectionné au démarrage. Vous pouvez changer de transport à tout moment depuis l'onglet **Connexion**.

Un nœud ne sert qu'une connexion WebSocket à la fois. Lorsqu'une autre application la prend (« Une autre application a pris la connexion WebSocket de cette radio »), ou lorsque le nœud la ferme à cause d'un message trop volumineux, l'application ne se reconnecte pas toute seule, même lorsque le réseau revient. Reconnectez-vous depuis l'onglet **Connexion** pour la reprendre.

Pour vous déconnecter, touchez le bouton de déconnexion dans l'onglet **Connexion** :

![Déconnexion du nœud](../../assets/screenshots/connections_disconnect.png)

## Case d'accès rapide

Sur Android, vous pouvez ajouter une case **MT_SW_APP** aux Réglages rapides : tirez le panneau de notifications vers le bas, touchez le bouton de modification (crayon), puis faites glisser la case à sa place.

- **Connecté** : la case est active et affiche le nom court de votre nœud. Touchez-la pour vous déconnecter, comme le bouton de déconnexion de l'onglet **Connexion**.
- **Connexion en cours** : la case est active et affiche « Connexion ». Touchez-la pour annuler.
- **Déconnecté** ou **Appareil en veille** : la case est désactivée. Touchez-la pour vous reconnecter au nœud sélectionné en dernier.
- **Aucun appareil sélectionné** : touchez la case pour ouvrir l'onglet **Connexion** et choisir un nœud.

Se déconnecter oublie le nœud sélectionné : après une déconnexion, la case ouvre donc l'onglet **Connexion**. Si Android n'autorise pas l'application à se reconnecter en arrière-plan, la case ouvre l'application à la place, et la connexion démarre à partir de là. Sur un téléphone verrouillé, la case vous demande de le déverrouiller d'abord.

## Connexions sur ordinateur

Sur ordinateur (Linux/macOS/Windows), l'application prend en charge :
- **Bluetooth (BLE)** — via la bibliothèque Kable ; fonctionne sous macOS, Linux et Windows ;
- **USB série** — méthode de connexion filaire principale ;
- **TCP/IP** — pour les nœuds connectés au réseau, ou le [WebSocket](#websocket) avec une URL `ws://`.

Voir [Application bureau](desktop) pour les particularités par plateforme et les raccourcis clavier.

## Connexions web

L'application web atteint une radio par les interfaces Bluetooth et série du navigateur, et par le [WebSocket](#websocket) sur le réseau. Ce qu'elle propose dépend donc du navigateur :

| Transport | Fonctionne dans |
|---|---|
| Bluetooth | Chrome, Edge et Opera sous Windows, macOS, ChromeOS et Android. Chrome sous Linux nécessite `chrome://flags/#enable-experimental-web-platform-features`. |
| USB série | Chrome, Edge et Opera sur ordinateur. |
| Réseau | Tous les navigateurs, vers un nœud qui sert l'API téléphone WebSocket. Un navigateur ne peut pas ouvrir la connexion TCP sur le port `4403`. |

Le sélecteur n'affiche que les transports dont dispose ce navigateur, et une carte indique ce qui manque et quels navigateurs le proposent. Firefox et Safari n'ont ni Bluetooth ni port série : ils ne proposent donc que **Réseau**.

- **Bluetooth :** **Rechercher des appareils Bluetooth** ouvre le sélecteur d'appareils du navigateur. Choisir un nœud là-bas vaut sélection, et l'application se connecte aussitôt. Un nœud qui exige un appairage fait demander au système son code PIN, celui affiché sur l'écran du nœud ou son code PIN fixe.
- **USB série :** le navigateur ne liste que les ports que vous avez autorisés pour ce site, si bien qu'un nœud branché n'apparaît pas tout seul. **Ajouter un appareil série…** ouvre le sélecteur de ports du navigateur, filtré sur les puces et cartes USB série utilisées par les nœuds mesh, et se connecte au port choisi. **Afficher tous les ports série…** l'ouvre sans filtre. Une carte connue s'affiche par son nom, comme RAK4631, et les autres ports par leur puce ou leur identifiant USB.
- **Réseau :** **Ajouter un appareil manuellement…** accepte une URL `ws://` ou `wss://`, ou un simple nom d'hôte. Un nom d'hôte seul sur le port `443` ou `9443`, les ports sur lesquels le firmware sert le TLS, se connecte en `wss://`, et sur le port `80` en `ws://` ; sur tout autre port, il utilise `wss://` lorsque la page elle-même a été ouverte en `https://`, et `ws://` sinon. Sur meshtasticd, utilisez le port `9443` : son `HTTPPort` simple n'écoute que sur le nœud lui-même, sauf si `HTTPBindAll` est activé. Une adresse IPv6 se met entre crochets, comme `[fd00::1]`. Il n'existe pas de recherche réseau dans un navigateur. Une adresse `wss://` exige d'abord que le certificat du nœud soit accepté : ouvrez dans un onglet `https://` suivi de l'adresse et du port du nœud, par exemple `https://192.168.1.50:9443`, puis acceptez l'avertissement. Chrome demande l'autorisation d'accéder au réseau local la première fois qu'une page ouverte en `https://` atteint un nœud ; certains navigateurs bloquent une adresse `ws://` depuis une telle page, utilisez donc `wss://` dans ce cas. Un navigateur n'indique pas à la page pourquoi un WebSocket a échoué : le message de l'application liste donc ce qu'il faut vérifier pour l'adresse essayée.

## Sujets associés

- [Premiers pas](onboarding) : configuration au premier lancement et autorisations
- [Paramètres : radio et utilisateur](settings-radio-user) : Bluetooth, région et configuration réseau
- [Messages et canaux](messages-and-channels) : envoyez votre premier message une fois le nœud connecté
- [Nœuds](nodes) : voir qui d'autre se trouve sur votre mesh
- [Application bureau](desktop) : détails de connexion propres au bureau
- [Appareils pris en charge](https://meshtastic.org/docs/hardware/devices) : liste complète des nœuds compatibles sur meshtastic.org
