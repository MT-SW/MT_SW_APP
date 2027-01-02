---
title: Mises à jour du micrologiciel
parent: Guide de l'utilisateur
nav_order: 13
last_updated: 2026-12-18
description: Mettez à jour le micrologiciel de votre nœud par Bluetooth, Wi-Fi ou USB — processus OTA, canaux de version, vérifications préalables et récupération.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Mises à jour du micrologiciel

Gardez votre nœud mesh à jour avec le dernier micrologiciel pour les nouvelles fonctions, les corrections de bogues et les améliorations de sécurité.

## Vérifier les mises à jour

1. Ouvrez les **Paramètres** du nœud connecté et, sous **Avancé**, appuyez sur **Mise à jour du micrologiciel**. Cette entrée n'apparaît que pour les nœuds compatibles OTA.
2. L'écran s'ouvre avec une carte pour votre radio : son image et son nom, le micrologiciel qu'elle exécute, et la comparaison avec la version choisie : **À jour**, **La version X est disponible**, ou **La version X est plus ancienne que ce micrologiciel** lorsque l'installation rétrograderait la radio. **Avancé** sur la carte affiche la cible PlatformIO et l'architecture, pour l'assistance.
3. Sous la carte, choisissez un canal de version. Les notes de la version sélectionnée se trouvent sous le bouton **Mettre à jour**. Une version plus récente apparaît aussitôt en haut et est choisie par défaut, aussi pour MT_SW_FIRMWARE, et les nouvelles cartes d’une publication figurent dans la liste sans mise à jour de l’application.

![La carte de la radio avec une mise à jour disponible](../../assets/screenshots/firmware_radio_card.png)

L'application vous indique aussi lorsque le nœud connecté est en retard sur la dernière version stable. L'onglet **Connexion** affiche une carte **Mise à jour du micrologiciel disponible** indiquant la version installée et la version stable, et une notification le signale une fois par nœud et par version. Son bouton affiche **Mettre à jour** lorsque l'application peut mettre à jour le nœud par la connexion actuelle, et ouvre l'écran Mise à jour du micrologiciel avec la version stable sélectionnée. Il affiche **Ouvrir le programmateur MT_SW** lorsque l'application ne le peut pas.

## Méthodes de mise à jour

L'écran Mise à jour du micrologiciel choisit la méthode selon la façon dont le nœud est connecté. Son bouton **Mettre à jour** porte l'icône de la méthode : Bluetooth, Wi-Fi ou USB.

| Connexion | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Réseau | — | Wi-Fi OTA | — |
| USB | Transfert de fichiers USB | — | Transfert de fichiers USB |

Lorsque le tableau n'indique aucune méthode, l'écran précise que les mises à jour du micrologiciel ne sont pas prises en charge par cette connexion. Connectez-vous autrement, ou utilisez le [Web Flasher](https://flasher.meshtastic.org).

### OTA (par les airs) via Bluetooth

La méthode de mise à jour la plus courante pour les utilisateurs Android :

> ⚠️ **Attention :** interrompre une mise à jour du micrologiciel peut empêcher le nœud de démarrer. Gardez le téléphone ou l'ordinateur à proximité et les deux appareils alimentés jusqu'à la fin de la mise à jour.

1. Vérifiez que votre nœud est connecté par Bluetooth.
2. Ouvrez l'écran Mise à jour du micrologiciel.
3. Choisissez **Stable**, **Alpha**, **Nightly** ou **Fichier local**, puis sélectionnez la version du micrologiciel souhaitée.
4. Vérifiez la liste **Avant de mettre à jour, assurez-vous que :** au-dessus du bouton : la radio est chargée ou branchée, votre téléphone ou ordinateur reste à proximité, et l'application reste ouverte jusqu'à la fin. Par Wi-Fi, la deuxième ligne indique « votre téléphone ou ordinateur et l'appareil restent sur le même réseau », par USB « le câble reste branché ».
5. Appuyez sur **Mettre à jour**. La mise à jour démarre immédiatement. Si **Effacer l'appareil pendant la mise à jour** est activé, **Effacer et mettre à jour ?** demande d'abord confirmation. Pour **Fichier local**, le bouton affiche **Sélectionner le fichier local** et ouvre le sélecteur de fichiers.
6. Attendez la fin de la mise à jour. L'écran indique l'étape en cours : **Préparation de votre radio**, **Envoi du micrologiciel**, puis **Redémarrage de votre radio**. Pendant que l'application communique avec la radio, **Détails** montre ce qu'elle fait à ce moment.

![La liste de contrôle au-dessus du bouton Mettre à jour](../../assets/screenshots/firmware_checklist.png)

![Envoi du micrologiciel, avec la progression du transfert](../../assets/screenshots/firmware_sending.png)

Pendant que la mise à jour se télécharge, se traite, s'envoie ou se vérifie, l'écran reste allumé. Pendant une mise à jour, y compris la vérification du chargeur de démarrage, le bouton retour du système ou le geste, ainsi que la flèche de la barre supérieure, affichent **Arrêter la mise à jour ?** avec **Arrêter** et **Continuer**. Un nœud en cours de mise à jour reste en mode mise à jour jusqu'à ce que vous terminiez ou récupériez la mise à jour. Vous pouvez aussi appuyer sur **Lancer Chirpy Hop** pour jouer à un court jeu de course : appuyez pour sauter, glissez vers le bas pour vous accroupir. La progression de la mise à jour reste visible au-dessus du jeu, et le retour ramène à l'écran de mise à jour. Lorsque la mise à jour se termine ou échoue, le jeu s'arrête et propose **Retour à la mise à jour**. Votre meilleur score est conservé sur cet appareil.

![Le micrologiciel recherche des mises à jour](../../assets/screenshots/firmware_checking.png)

Certaines cartes sont livrées avec un chargeur de démarrage qui ne peut pas recevoir une mise à jour Bluetooth. Pour celles-ci, l'écran affiche une carte d'avertissement avant de commencer, avec une indication pour la carte lorsqu'elle existe. **Ne plus afficher pour cet appareil** la masque pour ce nœud. Lorsqu'un chargeur de démarrage nRF d'origine limite la vitesse de l'envoi, l'écran le signale pendant l'envoi, puis à nouveau sur l'écran de réussite, avec un lien vers le Meshtastic nRF52 Bootloader, qui rend les mises à jour Bluetooth beaucoup plus rapides.

#### Effacer l'appareil pendant la mise à jour

Lorsque l'application le propose, un interrupteur **Effacer l'appareil pendant la mise à jour** apparaît au-dessus du bouton de mise à jour. C'est une option activée pour chaque mise à jour, et elle n'est jamais mémorisée.

| Méthode | Ce que fait l'effacement |
|---|---|
| OTA BLE / Wi-Fi | Rétablit les réglages d'usine de l'appareil une fois la mise à jour vérifiée. Tous les réglages et l'appairage Bluetooth sont supprimés. |
| USB | Efface complètement la mémoire flash de l'appareil, puis installe le micrologiciel choisi à partir de zéro. |

Cette option n'est pas proposée pour un fichier de micrologiciel local ni pendant une mise à jour de récupération ; l'effacement USB suit la séquence de maintenance ci-dessous (Android et ordinateur). Par USB, elle n'est proposée que pour les nœuds nRF52 et RP2040, et lorsque l'application ne peut pas effacer un appareil en toute sécurité, l'interrupteur apparaît désactivé avec la raison. Ensuite, l'appareil doit de nouveau être configuré, puis appairé.

### Matériel inconnu : choisir le type

Lorsque l'application ne peut pas déterminer le matériel (une carte artisanale / PRIVATE_HW, ou un port ou un appareil choisi sans connexion), l'écran de mise à jour affiche les boutons **ESP32**, **nRF52** et **RP2040**. Le choix détermine l'installeur utilisé ; vous choisissez ensuite votre propre fichier. Un type qui ne peut pas être flashé par la connexion actuelle est grisé. Toutes les versions (par câble lorsque le système le permet). Sans connexion, les boutons n'apparaissent qu'après avoir choisi **Non listé (DIY ou autre)** à la fin de la liste des modèles. La question et cette entrée n'apparaissent qu'avec le fichier local, car il n'existe rien à télécharger pour une telle carte.

### ESP32 par Bluetooth sans connexion à l'application

Un ESP32 fonctionnel qui n'est pas connecté à l'application peut être choisi dans la liste des appareils Bluetooth (onglet « Autre appareil »), avec son modèle, puis flashé avec un fichier. L'application envoie ensuite directement à l'appareil la commande du mode OTA et écrit le fichier par Bluetooth.

Cela ne fonctionne que si l'appareil possède déjà une partition OTA (cela dépend de la façon dont il a été installé ; l'application ne peut pas la modifier). Sans elle, l'appareil refuse et rien n'est modifié. Cela ne fonctionne pas non plus sur un appareil dont le mode géré est activé. S'il n'y a pas de partition OTA, connectez l'appareil avec un câble et effectuez une installation complète dans l'application (fichier d'usine / complet, ou votre propre fichier complet provenant de notre distribution). Une installation complète efface les réglages, les canaux et les clés, donc sauvegardez d'abord vos données. Ensuite, la partition OTA est présente.

### OTA par Wi-Fi (ESP32 connecté au réseau)

Lorsqu'un nœud ESP32 est connecté par le réseau plutôt que par Bluetooth, l'application propose **Wi-Fi OTA**, qui envoie la même mise à jour par TCP :

1. Connectez-vous au nœud par le réseau (voir [Connexions](connections)).
2. Ouvrez l'écran Mise à jour du micrologiciel et choisissez une version.
3. Appuyez sur **Mettre à jour**. Gardez le nœud et votre téléphone ou ordinateur sur le même réseau pendant tout le transfert.

Le Wi-Fi OTA installe l'image de l'application ESP32, un fichier `.bin`, plutôt que le `.uf2` utilisé par une mise à jour USB. L'application sélectionne pour vous le bon fichier dans la version.

#### Première fois sur un ESP32 avec le micrologiciel MT_SW : le fichier complet (`-full.bin`)

La mise à jour à distance (OTA) depuis cette application ne fonctionne sur un ESP32 qu'après avoir flashé une fois un fichier complet spécial (`-full.bin`).

- Flashez ce fichier depuis une page web : le web flasher d'origine ou un autre. Le flasher depuis cette application ne fonctionnera pas.
- **Attention :** ce fichier efface tous les réglages de l'appareil. Faites d'abord une sauvegarde des réglages, puis flashez le fichier, puis restaurez les réglages.
- Ensuite, chaque mise à jour suivante par Wi-Fi fonctionne depuis cette application.
- Si vous avez déjà flashé le micrologiciel d'origine avec le web flasher et utilisé l'option d'effacement, c'est déjà fait et vous pouvez mettre à jour immédiatement.
- Si vous avez besoin d'un `-full.bin` pour votre appareil, demandez à l'équipe MT_SW et indiquez le matériel que vous avez.

Les mêmes informations s'affichent sur l'écran Mise à jour du micrologiciel lorsque vous choisissez **Fichier local** pour un ESP32.

### ESP32 par USB (Android et ordinateur)

**Choix et outils :** « Mise à jour logicielle » ou « Installation complète » ; les réglages avancés se trouvent derrière l'engrenage.

**Outils ESP32 (Android et ordinateur).** Sauvegarde automatique des réglages avant le flashage (désactivable), vérification que le fichier correspond à la partition, sauvegarde complète de la mémoire dans un fichier, informations sur la puce et moniteur série. Non testé sur un appareil. Les sauvegardes contiennent les clés de l'appareil, ne les partagez pas.

**Autres options USB pour ESP32.** Derrière l'engrenage ESP32 : envoi compressé (activé par défaut), vitesse jusqu'à 921600, adresses prêtes pour des fichiers supplémentaires et effacement de la mémoire avec confirmation. La taille de la mémoire flash est lue depuis la puce. Non testé sur un appareil.

**Installation propre depuis une version par USB.** Lorsque l'installation complète est activée, l'application télécharge elle-même le fichier .factory.bin de l'appareil. Non testé sur un appareil.

Connectez l'appareil avec un câble et connectez-vous à lui par USB. Un simple fichier d'application n'écrit que l'application. Les fichiers d'usine et complets nécessitent « Installation complète ». Le mode avancé permet une adresse, des fichiers supplémentaires, l'effacement de la mémoire flash (installation complète uniquement) et une écriture plus rapide. L'iPhone et l'iPad ne le permettent pas.

### Mise à jour USB dans l'application

Lorsque votre nœud nRF52 ou RP2040 est connecté par **USB/série** (et non par Bluetooth), l'écran Mise à jour du micrologiciel propose **Transfert de fichiers USB**. L'application redémarre l'appareil en mode mise à jour, puis affiche **Mise à jour par USB** sous forme d'étapes numérotées : la première, mettre la radio en mode mise à jour, est déjà faite, et **Choisir le lecteur** demande le lecteur de l'appareil, puis l'application écrit le fichier `.uf2` dessus. Sur ordinateur, cette étape s'intitule **Enregistrer le micrologiciel** et enregistre le fichier via un sélecteur de fichiers. Cette option n'apparaît que sur une connexion USB/série. Elle n'est pas disponible par Bluetooth, et les nœuds ESP32 n'ont pas de chemin de mise à jour USB dans l'application.

![Mise à jour par USB en étapes numérotées, telle qu'affichée sur ordinateur](../../assets/screenshots/firmware_usb_steps.png)

L'application web effectue la même mise à jour par Web Serial : elle redémarre le nœud en mode DFU et enregistre le `.uf2` par la boîte d'enregistrement du navigateur ; choisissez là le lecteur DFU du nœud. Lorsque le navigateur n'a pas de boîte d'enregistrement, le fichier arrive sous forme de téléchargement, et la mise à jour ne se termine qu'une fois vous l'avez copié sur ce lecteur. C'est la seule mise à jour proposée par l'application web ; les mises à jour Bluetooth et les nœuds ESP32 nécessitent l'application Android ou ordinateur, ou le [Web Flasher](https://flasher.meshtastic.org). La liste des versions ne se télécharge que sur les sites autorisés par l'hôte des micrologiciels, donc une copie auto-hébergée de l'application web se met à jour depuis un fichier local.

Un chargeur de démarrage nRF du fabricant fourni sous forme de `.zip` (par ex. RAK WisBlock RAK4631) ne peut pas être copié sur le lecteur. Utilisez la mise à niveau du chargeur de démarrage de l'application, ou flashez le `.zip` avec un outil DFU série comme `adafruit-nrfutil`. Un chargeur de démarrage fourni sous forme de `update-....uf2` **peut** être installé en le copiant sur le lecteur ; c'est ainsi que fonctionne la mise à niveau du chargeur de démarrage de l'application. L'application affiche une indication lorsque la voie série seule s'applique.

### Effacement d'usine et mise à niveau du chargeur de démarrage

Sur une connexion **USB/série**, les appareils nRF52 et RP2040 peuvent être effacés dans le cadre d'une mise à jour : c'est l'option **Effacer l'appareil pendant la mise à jour** décrite plus haut sur cette page. Les appareils nRF52 proposent en plus **Mettre à niveau le chargeur de démarrage** lorsqu'un chargeur de démarrage mis à niveau est publié pour la carte ; les appareils RP2040 n'utilisent aucun chargeur de démarrage Adafruit, donc ils ne le voient jamais. La mise à niveau installe la version du [Meshtastic nRF52 Bootloader](https://github.com/meshtastic/nRF52_Bootloader) indiquée sur la carte.

Les deux fonctionnent sur Android et ordinateur (sur ordinateur, vous choisissez le dossier du lecteur de l'appareil). L'iPhone et l'iPad ne les ont pas : utilisez le [Web Flasher](https://flasher.meshtastic.org) sur un ordinateur.

Sélectionnez une version du micrologiciel avant l'une ou l'autre action : l'application masque les deux tant qu'aucune version n'est choisie, car le micrologiciel est réinstallé après l'effacement de l'appareil ou l'écriture du nouveau chargeur de démarrage.

Un effacement USB comme une mise à niveau du chargeur de démarrage écrivent tour à tour deux fichiers ; on vous demande donc de choisir le lecteur de mise à jour de l'appareil deux fois : une fois pour l'image d'effacement ou du chargeur de démarrage, puis de nouveau pour le micrologiciel. Chaque passe affiche ses étapes numérotées. Un effacement commence dès que vous appuyez sur **Choisir le lecteur** et sélectionnez le lecteur ; une mise à niveau du chargeur de démarrage affiche d'abord les versions installée et la plus récente, et rien n'est écrit tant que vous n'appuyez pas sur **Installer le chargeur de démarrage**. **Ignorer** réinstalle le micrologiciel sans lui.

L'application lit `INFO_UF2.TXT` sur le lecteur que vous avez sélectionné pour confirmer qu'il s'agit bien du lecteur de mise à jour de l'appareil et pour identifier la carte avant d'écrire quoi que ce soit.

Pour une mise à niveau du chargeur de démarrage, l'application lit aussi la version installée du chargeur dans `INFO_UF2.TXT` et l'affiche à côté de la dernière version publiée avant d'écrire quoi que ce soit. Lorsque le micrologiciel en cours d'exécution ne signale pas son chargeur de démarrage, la version installée n'apparaît qu'une fois l'appareil redémarré en mode mise à jour. Si les deux correspondent, le chargeur de démarrage reste tel quel : appuyez sur **Suivant** pour réinstaller le micrologiciel. Sinon, choisissez **Installer le chargeur de démarrage** pour l'écrire, ou **Ignorer** pour réinstaller le micrologiciel sans le modifier.

![Le chargeur de démarrage installé et le plus récent avant toute écriture](../../assets/screenshots/firmware_bootloader_review.png)

Sur nRF52, l'application doit déjà connaître la pile Bluetooth utilisée par votre appareil avant de commencer, car elle ne peut pas lire le chargeur de démarrage tant que l'appareil n'a pas redémarré. Si elle ne peut pas confirmer la pile, elle refuse d'effacer et vous renvoie vers le [Web Flasher](https://flasher.meshtastic.org). Dans le Web Flasher, choisir la mauvaise pile Bluetooth peut ne laisser le nœud récupérable qu'avec un programmateur matériel.

Une fois le lecteur lisible, la façon dont un appareil nRF52 est effacé dépend de son chargeur de démarrage :

- **Les chargeurs de démarrage récents s'effacent eux-mêmes.** Un chargeur de démarrage qui annonce la prise en charge de l'effacement d'usine dans `INFO_UF2.TXT` (OTAFIX 2.4 et ultérieur) accepte un seul fichier d'effacement indépendant de la carte. Le chargeur de démarrage efface lui-même vos réglages, canaux, clés et la liste des nœuds enregistrés, laisse le micrologiciel installé en place, et revient comme lecteur de mise à jour une ou deux secondes plus tard pour le fichier du micrologiciel. Il n'y a aucun choix de pile Bluetooth à faire sur ce chemin.
- **Les anciens chargeurs de démarrage nécessitent un effacement propre à la pile Bluetooth.** Sur ces appareils, l'application écrit un petit programme d'effacement adapté à la pile Bluetooth de votre appareil, puis le lance par le port série. Si le lecteur signale une autre pile que celle attendue, l'application refuse au lieu de deviner.

L'application choisit le chemin d'après ce que signale le lecteur ; vous ne le choisissez pas.

Comme sur Bluetooth, **Mettre à niveau le chargeur de démarrage** demande quel chargeur installer (voir plus bas) et ce qu'il faut remettre : **votre propre fichier .uf2** ou la version officielle, qui n'est écrite que lorsque vous la choisissez, après un avertissement.

### Version du chargeur de démarrage et mise à niveau par Bluetooth

Un nœud nRF52 dont le micrologiciel signale la version de son chargeur de démarrage l'affiche pendant son fonctionnement. La carte de l'appareil sur l'écran du micrologiciel affiche alors une ligne **Chargeur de démarrage** avec la dernière version publiée à côté, quelle que soit la connexion. Tous les chargeurs de démarrage antérieurs à 2.6.0 signalent la même valeur, donc ils affichent **Chargeur de démarrage : antérieur à 2.6.0**. Un nœud qui ne signale aucune version n'affiche aucune ligne.

L'écran propose **Mettre à niveau le chargeur de démarrage** par Bluetooth lorsque toutes ces conditions sont réunies :

- le nœud est connecté par Bluetooth

Après avoir appuyé sur le bouton, vous choisissez **quel chargeur de démarrage** installer :

- **Dernière version** (par défaut). Si l'appareil l'a déjà, rien n'est écrit.
- **Autre version**, y compris les plus anciennes, depuis la liste des versions lue sur Internet ; le téléchargement est vérifié par sa somme de contrôle.
- **Fichier de chargeur de démarrage personnel** : `.zip` par Bluetooth, `.uf2` par USB.

Le dernier paquet de chargeur de démarrage téléchargé reste dans l'application : le même peut être réinstallé sans Internet, et la liste des versions du dernier téléchargement reste disponible. Le micrologiciel d'origine est toujours téléchargé depuis Internet.

Sur l'écran de mise à jour, **Chargeurs enregistrés** conserve les paquets pour jusqu'à 5 modèles (une version par modèle) pour les endroits sans Internet. Un paquet enregistré est utilisé automatiquement. Lorsqu'une version plus récente sort, **Mettre à jour** la télécharge pour les modèles enregistrés, **Remplacer** remplace un modèle par un autre et **Supprimer** libère une place. Apportez votre propre fichier de micrologiciel.

Lors de l'enregistrement, vous choisissez le **modèle et la version**. Lorsqu'une version plus récente sort, l'écran de mise à jour demande s'il faut la télécharger pour tous les modèles enregistrés, pour un seul, ou pas maintenant. **Chargeur de démarrage manuel** (une carte nRF52 artisanale ou sans modèle connu) permet de choisir un modèle et une version, de télécharger une fois ou d'enregistrer, et de l'installer avec votre propre fichier de micrologiciel. Le nom du modèle n'est alors pas vérifié : un mauvais choix peut rendre l'appareil inutilisable.

**nRF par câble** (Android et ordinateur) : avec un appareil nRF52, connecté ou choisi dans la liste, l'écran de mise à jour propose **Mettre à jour le chargeur de démarrage** et **Effacer** (effacer seulement, ou effacer et installer le micrologiciel). L'application redémarre elle-même l'appareil en mode mise à jour (connecté, ou choisi dans la liste des ports) ; si aucun lecteur n'apparaît, appuyez deux fois sur RESET. Choisissez ensuite le lecteur. Par Bluetooth, un chargeur de démarrage peut aussi être installé sur un appareil choisi sans connexion (**Mettre à jour le chargeur de démarrage**).

**Effacement nRF52 par Bluetooth (toutes les versions).** Le bouton **Effacer** fonctionne aussi par Bluetooth, également sur iPhone/iPad et sans Internet : l'application envoie son propre petit programme, qui efface les réglages, canaux, clés, la liste des nœuds et les appairages sur un nRF52840, puis installe le micrologiciel ou laisse l'appareil en mode mise à jour. Le chargeur de démarrage n'est pas touché ; la mémoire externe n'est pas effacée. Avant tout effacement (même par câble), l'application demande une seconde fois et vous devez cocher une case. Non testé sur un appareil.

Mise à jour : un appareil qui redémarre pendant l'écriture sur le lecteur n'est plus signalé comme une erreur ; une indication demande de débrancher l'USB pendant une mise à jour du chargeur de démarrage. Qualité de l'air : indices COV et NOx.

Jusqu'à 5 versions officielles du micrologiciel peuvent être enregistrées pour le terrain sous l'engrenage de l'écran de mise à jour ; par câble, l'application propose d'installer le micrologiciel après le chargeur de démarrage.

Les fichiers d'effacement sont enregistrés avec les chargeurs de démarrage sous l'engrenage.

L'écran n'a qu'un bouton **Mettre à jour le chargeur de démarrage** ; choisir le modèle et la version à la main s'ouvre depuis sa fenêtre (immédiatement par Bluetooth). **Effacer** est grisé lorsqu'il ne peut pas être utilisé.

Par Bluetooth, le bouton **Mettre à jour le chargeur de démarrage** redémarre lui-même l'appareil en mode mise à jour (toutes les versions).

Les chargeurs de démarrage enregistrés s'ouvrent depuis l'**engrenage** de la barre supérieure de l'écran de mise à jour, avec n'importe quel appareil (ESP32 aussi) ou sans appareil.

**Attention :** un chargeur de démarrage erroné, endommagé ou plus ancien peut rendre l'appareil définitivement inutilisable. Une autre version ou un fichier personnel nécessite « Je comprends le risque ». L'application ne peut pas vérifier que votre propre fichier convient à la carte.

L'application demande aussi quoi installer après le chargeur de démarrage : **votre propre fichier OTA .zip** ou la version officielle. La version officielle n'est installée que si vous la choisissez, après un avertissement indiquant que d'autres micrologiciels (par ex. MT_SW_FIRMWARE) perdraient certaines fonctions. Lorsque l'appareil exécute un micrologiciel plus récent que les versions officielles, seul votre propre fichier est proposé.

Débranchez le câble USB avant de commencer. Avec un câble branché, le nouveau chargeur de démarrage apparaît comme lecteur de mise à jour, et non par Bluetooth, et l'application ne peut pas envoyer le micrologiciel.

L'application envoie le nouveau chargeur de démarrage par Bluetooth, puis installe votre fichier ou la version officielle, car l'écriture du chargeur de démarrage efface celui-ci. L'ensemble de la mise à niveau dure environ 10 minutes. Ensuite, la ligne **Chargeur de démarrage** affiche la dernière version publiée.

Avant d'écrire, l'application vérifie le téléchargement et lit le nom de la carte depuis le chargeur de démarrage. Si le paquet échoue à la vérification, rien n'est écrit. Par Bluetooth, la mise à niveau ne fonctionne que sur un chargeur de démarrage qui utilise le DFU Legacy. Sur tout autre, la mise à jour s'arrête sans rien écrire et l'application tente de remettre le nœud sur son micrologiciel. S'il reste en mode mise à jour, voir [Mise à jour bloquée](#mise-à-jour-bloquée). Si le chargeur de démarrage indique une autre carte ou aucune, rien n'est écrit et le nœud redémarre sur son micrologiciel.

Un nœud qui ne revient pas par Bluetooth après l'écriture du chargeur de démarrage peut être terminé de l'une des deux façons : installez le micrologiciel depuis son lecteur de mise à jour par USB, ou débranchez-le, réinitialisez-le, et utilisez **Reprendre la mise à jour du micrologiciel** dans l'onglet **Connexion**.

### Ce que fait le chargeur de démarrage nRF52

La version 2.6.0 et ultérieures du Meshtastic nRF52 Bootloader fait ce qui suit pendant que le lecteur de mise à jour est actif.

- **Sauvegarde.** `CURRENT.UF2` sur le lecteur est une copie du micrologiciel installé. Copiez-le ailleurs pour sauvegarder, ou remettez-le sur le lecteur pour réinstaller.
- **Écran.** Sur un nœud avec écran, le titre affiche BOOTLOADER, ERASE, WRONG FILE ou NO FIRMWARE, et une barre de progression montre la copie.
- **Rapport de panne.** Après une panne, le chargeur de démarrage l'enregistre une seule fois, et l'application affiche **Le chargeur de démarrage a signalé une panne :** avec les valeurs `id`, `pc` et `info` la première fois qu'elle lit le lecteur pendant une mise à jour USB.
- **Mauvais fichier.** Un fichier de micrologiciel que la carte ne peut pas accepter est refusé avec WRONG FILE.
- **Copie interrompue.** Si le câble est retiré pendant la copie, le nœud n'a plus de micrologiciel. Rebranchez-le et copiez de nouveau le micrologiciel.
- **Inactif.** Après 6 minutes sans activité de mise à jour, un nœud qui a un micrologiciel le démarre. Un nœud sans micrologiciel continue d'attendre.
- **Cartes à un seul bouton.** Le T1000-E et le MeshTracker X1 n'ont pas de bouton de réinitialisation. Maintenez le bouton enfoncé pendant environ 3 secondes pendant la mise sous tension du nœud pour entrer en mode mise à jour. Éjectez le lecteur depuis l'ordinateur pour quitter sans copier de fichier. La mise à jour USB de l'application n'a pas besoin de bouton.

### Autres options de flashage

Pour la récupération, ou lorsque ni l'OTA ni la mise à jour USB dans l'application ne sont disponibles :
- Utilisez le [Meshtastic Web Flasher](https://flasher.meshtastic.org)
- Ou l'[outil CLI Meshtastic](https://meshtastic.org/docs/getting-started/flashing-firmware) sur ordinateur

## Canaux de version

| Canal | Description |
|---------|-------------|
| Stable | Recommandé pour la plupart des utilisateurs ; versions testées |
| Alpha | Versions de prévisualisation ; peuvent contenir des bogues |
| Fichier local | Flasher un fichier de micrologiciel que vous sélectionnez vous-même, au lieu d'une version téléchargée. Le bouton affiche **Sélectionner le fichier local**, et l'application vous demande de confirmer le nom du fichier avant le flashage |

## Liste de contrôle avant la mise à jour

Avant de mettre à jour :
- [ ] Batterie au-dessus de 50 %, recommandé. L'application elle-même refuse de démarrer une mise à jour uniquement lorsque le nœud indique 10 % ou moins
- [ ] Une connexion stable par la méthode que vous utilisez pour la mise à jour : Bluetooth, Wi-Fi ou USB
- [ ] Notez vos réglages actuels (ils peuvent être réinitialisés lors des changements de version majeure)
- [ ] Lisez les notes de version pour les changements incompatibles
- [ ] Mettez à jour l'application MT_SW elle-même, avant ou en même temps que le micrologiciel, pour assurer la compatibilité

## Après la mise à jour

Une fois le micrologiciel écrit, l'application vérifie la mise à jour et attend que l'appareil revienne en ligne :

![Redémarrage de votre radio pendant que l'application attend de la reconnecter](../../assets/screenshots/firmware_verifying.png)

Une fois la mise à jour réussie :
- Le nœud redémarre automatiquement
- La connexion Bluetooth se rétablit
- Vérifiez que vos réglages sont intacts
- Confirmez la nouvelle version sur la carte de la radio en haut de l'écran Mise à jour du micrologiciel — elle est aussi affichée sur la page de détail du nœud et sur l'écran Connexions

![Mise à jour du micrologiciel réussie](../../assets/screenshots/firmware_success.png)

## Dépannage

### Mise à jour bloquée

Si la mise à jour semble figée :
- Patientez une minute. Après l'écriture de l'image, l'application attend jusqu'à **60 secondes** que le nœud revienne et signale sa nouvelle version ; une pause à l'étape de vérification est donc normale.
- S'il est toujours bloqué après cela, éteignez puis rallumez le nœud.
- Relancez la mise à jour.

Le message **La vérification a expiré. L'appareil ne s'est pas reconnecté à temps.** signifie que l'image a été écrite mais que le nœud n'est pas revenu dans ce délai. **Réessayer** attend de nouveau le nœud sans rien écrire, et **Terminé** quitte l'écran. Si le nœud ne revient toujours pas, éteignez-le puis rallumez-le, rouvrez ensuite l'écran Mise à jour du micrologiciel et vérifiez la version sur la carte de la radio avant de relancer la mise à jour.

### La mise à jour ne s'est pas terminée

Lorsqu'une mise à jour s'arrête, l'écran affiche **La mise à jour ne s'est pas terminée** avec la marche à suivre. Lorsque la seule explication est une erreur technique, il indique que la mise à jour s'est arrêtée avant la fin, et **Détails** affiche cette erreur. **Réessayer** vérifie de nouveau le nœud ; lorsqu'une mise à jour Bluetooth l'a laissé en attente en mode mise à jour, l'écran propose à la place la mise à jour de récupération.

![Erreur de mise à jour du micrologiciel](../../assets/screenshots/firmware_error.png)

### Votre radio n'est pas passée en mode mise à jour

Une radio nRF52 dotée d'un chargeur de démarrage antérieur à 2.6.0 redémarre souvent directement sur son micrologiciel lorsqu'une mise à jour Bluetooth lui demande d'attendre en mode mise à jour. L'écran l'indique lorsque toutes ces conditions sont réunies : la radio a accepté la demande de redémarrage de la mise à jour Bluetooth, aucune recherche n'a alors permis de la trouver en mode mise à jour, son chargeur de démarrage est antérieur à 2.6.0 ou non signalé, et l'application dispose d'un chargeur plus récent pour cette carte. Mettez le chargeur de démarrage à jour par USB, puis relancez la mise à jour Bluetooth : sur Android, connectez la radio à l'application avec un câble et appuyez sur **Mettre à niveau le chargeur de démarrage** dans **Mises à jour du micrologiciel** ; depuis un ordinateur, suivez [Mettre à jour le chargeur de démarrage nRF52](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), le guide qu'ouvre **En savoir plus**. Si le chargeur de démarrage est déjà à jour, oubliez la radio dans les réglages Bluetooth du téléphone, appairez-la de nouveau et réessayez : un appairage périmé peut aussi l'empêcher de passer en mode mise à jour.

### La radio ne démarre pas après la mise à jour

Une mise à jour Bluetooth interrompue en cours de route peut laisser le nœud en attente en mode chargeur de démarrage. Lorsque l'application est déconnectée, l'onglet **Connexion** affiche alors une carte **Terminer la mise à jour** qui nomme le nœud. Appuyez sur **Reprendre la mise à jour du micrologiciel** et gardez le nœud à proximité pour que l'application puisse le reflasher, ou fermez la carte si la mise à jour ne peut pas être terminée depuis le téléphone.

Si l'application vous a indiqué que la mise à jour Bluetooth n'a pas pu être terminée, suivez ses instructions : connectez le nœud par USB et enregistrez le micrologiciel sur son lecteur de mise à jour. Un outil DFU série comme `adafruit-nrfutil` fonctionne aussi depuis un ordinateur. Un chargeur de démarrage nRF d'origine ne peut pas de manière fiable terminer une mise à jour à distance interrompue.

Sur le Meshtastic nRF52 Bootloader 2.6.0 et ultérieur, une mise à jour Bluetooth interrompue peut recommencer depuis le début, et l'endroit où attend le nœud dépend de son alimentation :

- Sur batterie, il attend la mise à jour Bluetooth, donc **Reprendre la mise à jour du micrologiciel** peut l'atteindre.
- Branché à un ordinateur, il affiche NO FIRMWARE et apparaît comme son lecteur de mise à jour, et non par Bluetooth. Copiez le fichier `.uf2` du micrologiciel de votre carte sur le lecteur, ou utilisez le [Web Flasher](https://flasher.meshtastic.org). Débranchez-le pour reprendre par Bluetooth. La mise à jour USB de l'application ne peut pas démarrer ici.

Sinon, si votre nœud ne démarre pas :
1. Essayez de le connecter par USB à un ordinateur
2. Utilisez le web flasher en mode récupération/DFU
3. Flashez une version du micrologiciel connue pour fonctionner
4. Consultez le Discord du projet d'origine pour les étapes de récupération propres à l'appareil

### Avertissements de compatibilité

À la connexion, l'application compare le micrologiciel du nœud à deux seuils et réagit différemment à chacun :

| Version du micrologiciel | Ce que vous voyez | Ce qui se passe |
|---|---|---|
| Inférieure à **2.3.15** | **Mise à jour du micrologiciel requise.** | L'application se déconnecte du nœud. Elle ne fonctionne pas avec un micrologiciel aussi ancien. |
| **2.3.15** jusqu'à **2.5.14** exclu | **Mise à jour du micrologiciel requise** | Le nœud reste connecté, mais la boîte de dialogue bloque le reste de l'application jusqu'à la mise à jour du micrologiciel. Elle indique les versions installée, minimale et stable la plus récente. **Mettre à jour le micrologiciel** ouvre l'écran Mise à jour du micrologiciel ; **Déconnecter** déconnecte le nœud. |
| **2.5.14** ou plus récente | Rien | — |

Une chaîne de version que l'application ne peut pas lire est ignorée au lieu d'être considérée comme trop ancienne, donc une lecture passagère ne déconnecte jamais un nœud qui fonctionne.

## Sujets connexes

- [Connexions](connections) — reconnexion après une mise à jour du micrologiciel
- [Guide de flashage du micrologiciel](https://meshtastic.org/docs/getting-started/flashing-firmware) — guide complet de flashage sur meshtastic.org
- [Appareils pris en charge](https://meshtastic.org/docs/hardware/devices) — vérifiez la compatibilité du micrologiciel par appareil
- [FAQ](https://meshtastic.org/docs/faq/) — questions courantes sur meshtastic.org
