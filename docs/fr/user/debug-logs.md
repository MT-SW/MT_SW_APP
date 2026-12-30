---
title: Journaux de débogage
parent: Guide de l'utilisateur
nav_order: 22
last_updated: 2026-12-27
description: Consulter et exporter les journaux de débogage de l'application depuis l'application elle-même, et joindre une capture à un rapport de bogue pour aider à diagnostiquer les problèmes — sans adb.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Journaux de débogage

Lorsque quelque chose ne fonctionne pas correctement, les journaux de débogage de l'application sont la chose la plus utile à joindre à un rapport de bogue. MT_SW peut les capturer **pour vous, depuis l'application** — vous n'avez pas besoin d'`adb` ni d'aucun outil sur ordinateur pour les collecter.

Ouvrez le **Panneau de débogage** depuis **Réglages → Avancé → Panneau de débogage**.

Si vous signalez un problème, exportez vos journaux (voir [Exporter](#exporter)) et joignez le fichier `.txt` à votre rapport : signalez les bogues de MT_SW via **Réglages → Signaler un bogue ou une idée** (notre Discord, les groupes et le mesh) ; ce n'est que si le bogue se produit aussi dans l'application d'origine que vous pouvez le signaler sur le [gestionnaire de tickets de Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android/issues). Une capture de journal qui couvre le moment du problème transforme « ça ne marche pas » en quelque chose qu'un développeur peut vraiment suivre.

## Les trois onglets

Le Panneau de débogage comporte quatre onglets (**Journaux de l'appareil** est un ajout de MT_SW) :

- **Paquets** — le trafic mesh décodé que votre nœud a envoyé et reçu (messages au niveau du protocole). Utile pour diagnostiquer le comportement du mesh et du routage.
- **Journaux de l'application** — le journal de diagnostic de l'application elle-même (*logcat* Android), avec les avertissements, erreurs et traces de pile de l'application. C'est généralement ce dont a besoin un rapport de bogue.
- **Journaux de l'appareil** — journaux en direct envoyés par la radio elle-même (comme sur son port série), avec recherche, couleurs par niveau et export. Activez d'abord « Journaux de débogage » dans les réglages de sécurité de l'appareil. Via Bluetooth, cela fonctionne avec n'importe quel firmware ; via Wi-Fi et USB, seulement avec le firmware MT_SW.
- **Miroir** — une vue en direct de l'écran du nœud connecté, avec des commandes à distance ; voir [Miroir](#miroir).

Les onglets **Paquets** et **Journaux de l'application** ont chacun leur propre bouton d'**export** et produisent leur propre fichier, donc vous pouvez prendre celui qui est utile — ou les deux.

## Consulter les paquets

L'onglet **Paquets** liste chaque paquet enregistré ; touchez-en un pour le développer, y compris sa charge utile décodée lorsqu'il en a une. Sous son type, une entrée indique comment la radio était connectée (**Bluetooth**, **Réseau**, **Série** ou **Mode démo**) et quand cette connexion a commencé, ainsi que **Rejoué par la radio** pour un paquet que la radio a reçu avant que l'application ne se connecte. Les entrées enregistrées par une version antérieure à 2.8.7 n'affichent pas ces éléments.

- **Recherche** — tapez dans **Rechercher dans les journaux…** pour surligner les correspondances, et passez de l'une à l'autre avec les flèches.
- **Filtres** — ajoutez vos propres filtres de texte, ou choisissez dans les **Filtres prédéfinis** : l'identifiant de votre propre nœud, l'adresse de diffusion `!ffffffff`, `decoded`, la date du jour, et chaque nom de port. L'interrupteur de correspondance permet de choisir entre une correspondance avec n'importe quel filtre ou avec tous.
- **Paramètres** — l'icône en forme d'engrenage affiche **Journal des paquets** : d'une heure à un an, **Garder indéfiniment** ou **Ne pas stocker**, qui supprime, après confirmation, les paquets enregistrés de toutes les radios et n'en enregistre plus aucun. Choisir de nouveau une durée réactive le journal. Les graphiques des nœuds, les trajets de position et les traceroutes sont construits à partir de ce journal.
- **Effacer les journaux** — l'icône de suppression efface, après confirmation, les paquets enregistrés de toutes les radios. Les nouveaux paquets continuent d'être enregistrés.

Dans les applications Android et de bureau, chaque radio a son propre journal des paquets. **Effacer les journaux** et **Ne pas stocker** les vident tous. Une durée plus courte s'applique immédiatement à la radio que vous utilisez, et au journal d'une autre radio dans l'heure environ qui suit son passage à celle-ci.

## Consulter les journaux de l'application

L'onglet **Journaux de l'application** affiche les lignes de journal les plus récentes de **cette application uniquement** — jamais des autres applications de votre téléphone.

- **Recherche** — tapez dans le champ de recherche pour filtrer sur les lignes correspondantes.
- **Filtre de niveau** — les puces **V / D / I / W / E** activent ou désactivent les lignes Verbose, Debug, Info, Warn et Error. Appuyez sur un niveau pour le masquer ; appuyez à nouveau pour le réafficher. Les lignes Fatal sont toujours affichées.
- **Actualiser** — l'icône d'actualisation relit les derniers journaux.

Les lignes d'erreur et d'avertissement sont teintées pour que les problèmes ressortent.

## Miroir

L'onglet **Miroir** affiche l'écran du nœud connecté. Il indique **Non connecté à un appareil.** sans connexion, et **Le miroir d'écran nécessite un firmware plus récent** lorsque le nœud ne signale pas d'écran ; la croix directionnelle envoie quand même les touches dans ce cas.

- **Miroir désactivé / Miroir actif** — l'interrupteur diffuse l'écran en continu, et **Actualiser** récupère une seule image. Sur un écran e-ink, préférez **Actualiser**, car l'écran se met à jour lentement.
- **Croix directionnelle** — les flèches, **OK** et **Retour** appuient sur les boutons du nœud.
- **Clavier** — la puce **Clavier** capte les touches : les flèches naviguent, Entrée correspond à OK, Échap à Retour, et le texte tapé est transmis au nœud. Sur un nœud sans écran tactile, appuyer sur l'écran en miroir bascule aussi cette fonction. Sur un nœud doté d'un écran tactile, un appui ou un appui prolongé sur l'image envoie un toucher, et un glissement envoie une direction.

Le miroir s'arrête lorsque vous quittez l'onglet, et les commandes sont désactivées sur un nœud géré.

Le miroir nécessite un firmware plus récent que 2.8.2 sur un nœud qui exécute BaseUI. Les nœuds InkHUD ne peuvent pas être mis en miroir, et les nœuds Meshtastic UI (MUI) seulement avec un firmware compilé avec le miroir MUI, qu'aucune version n'active, et seulement sur les cartes capables aussi d'exécuter BaseUI. Un nœud MUI diffuse vers une seule connexion à la fois, donc une seconde application n'obtient aucune image tant que la première ne s'arrête pas.

## Exporter

Appuyez sur l'icône **télécharger** pour enregistrer les journaux actuels dans un fichier. L'application affiche d'abord un avertissement sur le contenu du fichier — confirmez-le, puis choisissez l'emplacement du fichier avec le sélecteur de fichiers du système. Le fichier porte un horodatage (par exemple `meshtastic_logcat_20260701_143312.txt`), pour que des exports répétés ne s'écrasent jamais. Le même avertissement protège l'export de l'onglet **Paquets**. Après l'avertissement, l'application demande le format : texte ou JSON (les mêmes données, sans les clés ni les mots de passe, sous une forme structurée), pour les journaux de paquets, les journaux de l'appareil et le logcat.

Un grand journal des paquets met un certain temps à s'enregistrer. Si une exportation **Paquets** s'arrête en cours de route, le fichier se termine par **Export arrêté prématurément : des entrées plus anciennes manquent**. Exportez à nouveau pour obtenir le journal complet.

Joignez ce fichier à votre rapport (voir plus haut où l'envoyer).

> 🔒 **Confidentialité :** Les exports **masquent automatiquement** les clés privées, les clés d'administration, les mots de passe de session et les PSK des canaux, et suppriment les octets bruts des paquets. Le reste reste : le fichier peut contenir le texte de vos messages, des positions précises et des informations sur les nœuds. Relisez-le avant de le partager publiquement, et partagez-le en privé si vous avez le moindre doute.

## Ordinateur

L'application de bureau n'a pas de logcat système, donc l'onglet **Journaux de l'application** affiche à la place la sortie de journal capturée par l'application elle-même. La recherche, le filtrage et l'export fonctionnent de la même façon. Les versions de production capturent les lignes Info, Warn et Error ; les lignes Verbose et Debug n'apparaissent que dans les versions de développement.

## Sujets connexes

- [Aide et documentation intégrée](help-and-docs) — lire cette documentation hors ligne dans l'application
- [Connexions](connections) — si le problème est la connexion à votre nœud
