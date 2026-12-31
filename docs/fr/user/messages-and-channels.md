---
title: Messages et canaux
parent: User Guide
nav_order: 3
last_updated: 2026-12-30
description: Envoyer et recevoir des messages, gérer les canaux, configurer le chiffrement, rechercher dans les conversations, et utiliser le chat rapide, les réactions et les actions sur les messages.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Messages et canaux

MT_SW prend en charge deux modes de communication : **les diffusions sur canal** et **les messages directs**.

## Canaux

Les canaux sont des groupes de communication partagés. Tous les nœuds configurés avec la même clé de canal peuvent lire et envoyer des messages sur ce canal.

### Canal par défaut

Chaque nœud du mesh est livré avec le canal **LongFast** par défaut. Il est chiffré avec une clé par défaut bien connue, donc quiconque est sur le même préréglage peut le lire.

### Sécurité des canaux

Chaque canal porte une icône de cadenas qui indique son niveau de protection. Appuyez sur l'icône pour voir la même explication dans l'application.

| Icône | Signification |
|-------|---------------|
| Cadenas vert fermé | Le canal est chiffré de façon sûre, avec une clé AES de 128 bits ou de 256 bits. |
| Cadenas jaune ouvert | Le canal n'est pas chiffré de façon sûre — il n'utilise aucune clé, ou une clé d'un octet bien connue — et il ne transporte pas de position précise. |
| Cadenas rouge ouvert | Non chiffré de façon sûre, et le canal transporte des données de position précise. |
| Cadenas rouge ouvert avec un badge d'avertissement | Non chiffré de façon sûre, transporte des données de position précise, et envoie ces données sur Internet via MQTT. |

La longueur de la clé seule ne change pas l'icône : une clé de 128 bits et une clé de 256 bits affichent toutes deux le cadenas vert.

> 🔒 **Sécurité :** Configurez toujours une PSK unique pour les communications privées. Le canal par défaut est volontairement ouvert pour que les nouveaux utilisateurs puissent découvrir le mesh, mais vous devriez créer un canal chiffré distinct pour tout ce qui est sensible.

### Ajouter un canal

1. Connectez-vous à votre nœud. La ligne **Canaux** reste grisée tant que l'application n'a pas de connexion — voir [Connexions](connections).
2. Allez dans **Réglages**, puis appuyez sur **Canaux** sous **Configuration**.
3. Appuyez sur le bouton **+** pour ajouter un canal. L'éditeur s'ouvre sur la nouvelle entrée.
4. Réglez le nom du canal et la **PSK**, et choisissez si le canal utilise la liaison montante et descendante MQTT. Nommer un nouveau canal génère pour vous une nouvelle clé de 256 bits ; l'icône de rafraîchissement à côté de **PSK** en génère une autre.
5. Appuyez sur **Enregistrer** pour fermer l'éditeur. Le changement n'existe encore que sur votre téléphone.
6. Appuyez sur **Envoyer** en bas de la liste des canaux pour écrire les changements dans le nœud. **Annuler**, ou quitter l'écran sans appuyer sur **Envoyer**, les jette.
7. Facultatif : partagez les canaux avec les personnes qui en ont besoin — voir [Partager et importer des canaux](#partager-et-importer-des-canaux).

Appuyer sur un canal existant ouvre le même éditeur, où vous pouvez modifier le nom, la PSK, la liaison montante et descendante MQTT, et la précision de position. Sur un canal qui n'est pas chiffré de façon sûre, **Position précise** est désactivée et le curseur de précision s'arrête à 15 bits. À partir du micrologiciel 2.7.13, l'éditeur propose aussi **Couper le son sur la radio**, pour votre propre nœud et via l'administration à distance. Cela coupe les alertes sonores, lumineuses et d'écran du canal sur la radio, ainsi que ses notifications dans chaque application connectée à celle-ci, sauf une alerte critique ou un message qui vous mentionne. Un message contenant le caractère cloche déclenche quand même les alertes cloche de la radio, si elles sont activées. Dans l'onglet **Messages**, un tel canal affiche l'icône de sourdine, et sa boîte de dialogue **Couper les notifications** indique qu'il est coupé sur la radio. Un code de canal partagé ne transporte jamais de sourdine, et un import conserve les sourdines que l'application a lues en dernier depuis votre nœud. Chaque modification sur cet écran — ajout, modification, suppression, ou glissement d'un canal dans un nouvel ordre — attend **Envoyer** de la même façon.

### Partager et importer des canaux

Sur l'écran **Canaux**, appuyez sur **Partager les canaux** pour afficher un code QR et un lien pour les canaux de votre nœud. Sur Android, partager le lien joint aussi le code QR sous forme d'image. Sur bureau, **Enregistrer le code QR** enregistre le code en PNG, comme dans un navigateur qui ne peut pas partager de texte. Choisissez ce que fait le code sur le nœud de l'autre personne avant de le transmettre :

- **Remplacer** écrase tous les canaux de son nœud par les vôtres et applique vos réglages LoRa.
- **Ajouter** conserve ses canaux et ses réglages LoRa, et ajoute les vôtres à la suite.

Sur un téléphone Android avec Bluetooth, **Imprimer l'étiquette** dans cette boîte de dialogue imprime le code comme étiquette de canal sur une imprimante d'étiquettes Niimbot D110 ou B1, de la même façon qu'un [contact s'imprime comme badge](nodes#imprimer-une-étiquette-de-nom). L'étiquette indique le premier canal, sa région et son préréglage, et précise si le scan ajoute des canaux ou les remplace. Un ensemble de canaux dont le code QR serait trop dense pour être scanné depuis l'étiquette n'est pas imprimé ; partagez moins de canaux pour pouvoir l'imprimer.

Pour recevoir les canaux de quelqu'un d'autre, utilisez le bouton d'import sur le même écran : **Scanner le code QR des canaux partagés**, **Saisir l'URL des canaux partagés** ou, sur un téléphone avec NFC, **Scanner les canaux partagés en NFC**. La boîte de dialogue **Importer les canaux** liste les canaux entrants. Un code créé avec **Remplacer** s'ouvre avec **Remplacer** sélectionné, un code créé avec **Ajouter** propose seulement **Ajouter**, et le contrôle **Remplacer** et **Ajouter** ne fait que choisir le mode : rien ne change sur votre nœud tant que vous n'appuyez pas sur **Remplacer les canaux** ou **Ajouter les canaux**. Un canal qui transmet des messages vers MQTT ou depuis MQTT, ou qui partage votre position, l'indique sur sa ligne.

- **Remplacer** supprime les canaux de votre nœud, puis liste chaque réglage LoRa qui va changer. Les changements d'émission et de réception, comme la désactivation de l'émission, viennent en premier dans leur propre groupe.
- **Ajouter** conserve les canaux et réglages LoRa de votre nœud, vous laisse cocher les canaux entrants que vous voulez, et indique combien d'emplacements de canaux sont utilisés. Si la sélection ne rentre pas, une ligne indique combien de nouveaux canaux décocher. Ce n'est que lorsque votre nœud est plein que vous pouvez décocher un canal déjà présent pour faire de la place ; une ligne rouge indique alors combien de vos canaux seront supprimés. Un canal entrant portant le même nom qu'un des vôtres mais une clé différente est marqué sur sa ligne.

Le titre, ainsi que les boutons **Annuler** et de confirmation, restent visibles pendant que la liste défile. Si l'import échoue, par exemple parce que le nœud s'est déconnecté, un message l'indique avec un bouton **Réessayer**. Tant que l'application n'a pas lu les canaux de votre nœud, la boîte de dialogue le signale, et aucun des deux boutons de confirmation ne peut être appuyé.

Un lien de canal partagé dans MT_SW depuis une autre application, seul, ouvre la même boîte de dialogue **Importer les canaux**. Tout autre texte partagé s'ouvre comme un message à envoyer.

### Canaux archivés

Une conversation appartient au canal sur lequel elle a eu lieu, et non à l'emplacement qu'occupait ce canal. Lorsqu'un canal quitte votre nœud — vous scannez un autre code QR de canal, vous remplacez la clé d'un canal, ou vous changez le préréglage de modulation — sa conversation est **archivée**, et non supprimée ni fusionnée avec ce qui prend l'emplacement.

Une conversation archivée :

- reste dans la liste **Canaux** sous le nom qu'avait le canal, sous les canaux de votre nœud, marquée d'une icône d'historique ;
- conserve tout son historique de messages, consultable comme d'habitude ;
- est en lecture seule — vous ne pouvez pas envoyer, répondre ni réagir, car le canal n'est plus sur le nœud pour émettre, et il n'est pas proposé comme cible de partage ;
- revient automatiquement si vous réajoutez ce canal exact, et ses messages reviennent alors dans l'emplacement actif.

Changer le préréglage de modulation archive aussi le canal : le préréglage fait partie de l'identité d'un canal par défaut, donc **LongFast** et **MediumFast** sont des canaux différents même si ni le nom ni la clé n'ont changé. Changer seulement la région n'archive rien.

Pour supprimer définitivement une conversation archivée, faites-la glisser vers la gauche dans la liste des conversations, ou appuyez longuement dessus et supprimez-la depuis la barre d'actions.

## Messages directs

Les messages directs (DM) vont à un nœud précis. Lorsque les deux nœuds ont la clé publique de l'autre, votre nœud chiffre le message avec la clé publique de l'autre nœud, de sorte que personne d'autre sur le mesh ne peut le lire — pas même les nœuds qui partagent votre canal. Un nœud sous licence (radioamateur) ne chiffre jamais : ses messages directs partent non chiffrés, lisibles par quiconque est à portée, et seul un nœud sous licence les accepte.

Sauf si votre nœud est sous licence, il doit déjà posséder la clé publique de l'autre nœud avant de pouvoir envoyer un DM. Les clés voyagent dans les informations de nœud, que les nœuds diffusent périodiquement, donc la clé arrive généralement toute seule dès que vous avez entendu ce nœud. Jusque-là, un nœud qui possède sa propre paire de clés — c'est le réglage par défaut — refuse l'envoi plutôt que de revenir au chiffrement par canal, et le message affiche **Clé du destinataire indisponible**.

Une conversation à clé publique porte une icône de chiffrement dans sa barre supérieure. Un cadenas vert fermé signifie que le message direct est protégé par chiffrement à clé publique ; une clé rouge barrée signifie que la clé publique du nœud a changé et ne correspond plus à celle que votre nœud avait enregistrée. Appuyez sur l'icône pour les détails. Cette icône décrit le chiffrement de la conversation, elle garde donc les cadenas sur chaque version du micrologiciel au lieu d'afficher les badges signé ou vérifié de la liste des nœuds. Une réponse arrivée chiffrée avec une clé de canal au lieu du chiffrement à clé publique reste dans la même conversation et porte un cadenas jaune ouvert à côté de ses détails de signal ; quiconque possède cette clé de canal peut la lire. Appuyez longuement sur le message pour les détails.

### Envoyer un message direct

1. Ouvrez l'onglet **Messages** et sélectionnez une conversation, ou appuyez longuement sur un nœud dans la liste des nœuds et choisissez **Message**.
2. Tapez votre message et appuyez sur **Envoyer**.

Avec un clavier matériel, Entrée envoie le message et Maj+Entrée commence une nouvelle ligne. La touche Entrée du clavier à l'écran commence toujours une nouvelle ligne.

### Gérer la liste des conversations

L'onglet **Messages** liste vos conversations. Chaque ligne montre ce qu'il faut voir d'un coup d'œil, et vous pouvez agir directement dessus :

- **Les brouillons non envoyés sont conservés.** Écrivez dans une conversation et quittez sans envoyer : le texte est toujours là à votre retour. La ligne l'affiche sous la forme `Brouillon : …` à la place du dernier message — un brouillon non envoyé est précisément ce que la ligne attend de *vous*.
- **Pastille de non-lus.** Un nombre apparaît sur la ligne jusqu'à ce que vous ouvriez la conversation.
- **Glisser vers la droite pour mettre en sourdine** (glisser à nouveau pour rétablir le son) et **glisser vers la gauche pour supprimer**. Une mise en sourdine reste active jusqu'à ce que vous la leviez. Supprimer demande d'abord confirmation ; couper le son affiche un bandeau avec **Annuler**. Ces sourdines sont celles du téléphone ; un canal coupé sur la radio reste coupé tant que vous ne désactivez pas **Couper le son sur la radio** dans l'[éditeur de canal](#ajouter-un-canal).
- **Appui prolongé pour sélectionner** une ou plusieurs conversations, puis utiliser la barre d'actions pour **Épingler**, **Marquer comme non lu**, couper le son ou supprimer toutes ensemble. La mise en sourdine de la barre d'actions ouvre **Couper les notifications**, où vous choisissez **8 heures**, **1 semaine** ou **Toujours**, ou **Réactiver le son**. Lorsque toutes les conversations sélectionnées sont déjà épinglées, **Épingler** devient **Désépingler**. Les conversations épinglées portent un marqueur d'épingle et remontent en haut de **leur propre section**.
- **L'icône (i) en haut de la liste** ouvre un bref guide : ce que font l'appui, l'appui prolongé et le glissement, comment couper le son, et ce que signifient les libellés de remise.
- **Les durées de sourdine sont les mêmes partout :** 1 heure, 24 heures, 2 jours, 1 semaine, 2 semaines, 1 mois ou toujours (discussions privées, canaux et appareil sur un canal). Les anciennes sourdines de 8 heures restent valides jusqu'à leur expiration. Les messages en sourdine sont tout de même enregistrés ; seules les notifications et les sons sont coupés.
- **La liste est divisée en Canaux et Messages directs**, chacun avec un en-tête repliable, et chacun trié indépendamment — un message direct épinglé remonte donc dans sa propre section, et non au-dessus de la section Canaux.

### Bulles de conversation

Sur Android 11 et plus récent, une notification de message peut s'ouvrir sous forme de **bulle** flottante qui reste au-dessus de ce que vous faites. Appuyez sur l'icône de bulle de la notification pour promouvoir une conversation ; Android retient ce choix pour chaque conversation, et les réglages système des bulles déterminent si elles sont proposées.

### États des messages

Un libellé d'état n'apparaît que sous **vos propres** messages sortants (les messages reçus des autres n'affichent aucun libellé d'état) :

| État | Signification |
|------|---------------|
| Envoi… | En file d'attente ou déjà remis à votre nœud, sans issue encore connue dans un sens ou dans l'autre. Les deux étapes partagent ce texte, mais l'icône et la couleur changent à mesure que cela progresse — un nuage de téléversement jaune en attente, une flèche bleue une fois que votre nœud l'a reçu |
| Remis au destinataire | Un accusé de réception est revenu pour un message direct |
| Remis au destinataire · prouvé | La confirmation la plus forte. L'accusé de réception contenait une preuve que seul le destinataire pouvait produire. Nécessite le micrologiciel 2.8.1 ou plus récent |
| Échec de la preuve de remise | Quelque chose a accusé réception du message sans la clé que seul le destinataire possède, donc l'accusé ne prouve pas que le destinataire l'a reçu |
| Remis au mesh | Pour une diffusion sur canal, le message a atteint le mesh (les diffusions n'ont pas d'accusé par destinataire) |
| Relayé, non confirmé par le destinataire | Pour un message direct, affiché dans une couleur d'avertissement — le message a été relayé mais aucun accusé n'est encore revenu |
| Acheminement via la chaîne SF++… | Routé ou mis en mémoire tampon par la chaîne Store & Forward Plus Plus |
| Confirmé sur la chaîne SF++ | Remise confirmée via la chaîne SF++ |
| Erreur | Échec de la remise — appuyez sur l'état pour connaître la raison précise (voir [Erreurs de remise](#erreurs-de-remise)) |

Appuyez sur l'état sous n'importe quel message que vous avez envoyé pour ouvrir ses détails de remise. Pour un message en échec, ou un message direct marqué **Relayé, non confirmé par le destinataire**, choisissez **Renvoyer** pour l'envoyer à nouveau. Le message garde sa place dans la conversation et son état repart de zéro. **Renvoyer** n'est pas proposé pour **Canal/clé non concordant** ou **Le message est trop volumineux pour être envoyé**, qu'une seconde tentative ne peut pas corriger, ni dans une conversation archivée.

La même boîte de dialogue indique le nœud relais : pour un message de canal, le nœud qui l'a relayé, et pour un message direct, le nœud qui a relayé l'accusé de réception en retour, comme **Accusé relayé par Ridge (0x5A)**. Un paquet ne transporte que le dernier octet de l'identifiant du nœud relais, donc le nom est la meilleure correspondance de l'application parmi les nœuds qu'elle connaît, et peut être faux. Aucune ligne n'apparaît lorsqu'aucun relais n'a été enregistré, lorsque l'accusé est revenu directement du destinataire, ou lorsque votre nœud l'a reçu via MQTT. Un accusé qui a traversé un pont MQTT puis a atteint votre nœud par LoRa nomme son dernier relais LoRa, si votre nœud fonctionne avec le micrologiciel 2.7.5 ou plus récent.

### Erreurs de remise

Lorsqu'un message ne parvient pas à destination, l'indicateur d'erreur montre ce qui s'est passé :

| Erreur | Signification | Que faire |
|--------|---------------|-----------|
| Pas de route | Aucun chemin n'existe vers le nœud de destination | Le destinataire est peut-être hors ligne ou hors de portée du mesh. Réessayez plus tard ou rapprochez-vous. |
| Pas d'interface radio | Aucune interface radio disponible pour l'envoi | Vérifiez que votre nœud est connecté et disponible. |
| Échec de remise au mesh | Les nouvelles tentatives sont épuisées. Ce même libellé couvre trois causes sous-jacentes — un relais qui refuse (NAK), un simple délai dépassé, et l'épuisement des retransmissions. Un message qu'un relais a déjà accusé reçu garde **Remis au mesh** ou **Relayé, non confirmé par le destinataire** lorsque ses retransmissions s'épuisent | Rapprochez-vous, améliorez le signal, ou attendez que les conditions s'améliorent. Appuyez sur l'erreur pour la cause précise. |
| Limité en débit | Le mesh freine votre envoi car vous envoyez trop vite | Attendez avant d'envoyer à nouveau. |
| Non autorisé | La destination a refusé la demande | Vérifiez que vous avez le bon canal et les bonnes clés pour ce nœud. |
| Le destinataire a besoin de votre clé | Le chiffrement du message direct n'a pas pu aboutir car l'autre nœud n'a pas encore votre clé publique | Échangez les informations de nœud — la clé voyage avec elles. Fréquent lors d'un premier DM à un nouveau contact. |
| Clé du destinataire indisponible | Vous ne possédez pas la clé publique du destinataire | Attendez que ses informations de nœud arrivent, ou demandez-lui de les diffuser. |
| Impossible d'envoyer le message chiffré | Le chiffrement a échoué pour ce message direct | Vérifiez que les deux nœuds ont échangé leurs clés et qu'ils sont sur des micrologiciels compatibles. |
| Session d'administration expirée | Une session d'administration à distance a expiré | Rouvrez les réglages du nœud distant pour démarrer une nouvelle session. |
| Clé d'administration non autorisée | Le nœud cible n'accepte pas votre clé d'administration | Vérifiez que la clé d'administration correspond sur les deux nœuds. |
| Canal/clé non concordant | Le canal ou la clé de destination ne correspond pas | Vérifiez que les deux nœuds partagent le même canal et la même PSK. |
| Le message est trop volumineux pour être envoyé | Le message dépasse la taille maximale de charge utile | Raccourcissez le message et réessayez. |
| Aucune réponse de l'application | L'application ou le module n'a pas répondu à la demande | Réessayez, ou vérifiez l'état de l'application ou du module de destination. |
| Limite de cycle d'utilisation | Limite de temps d'antenne régionale atteinte | Attendez que la fenêtre du cycle d'utilisation se réinitialise. |
| Requête invalide | Requête mal formée ou invalide | Réessayez après la mise à jour ou le redémarrage de l'application si le problème persiste. |

> 💡 **Astuce :** La plupart des erreurs de remise se résolvent d'elles-mêmes. Si un nœud n'est joignable que par intermittence, le mesh réessaiera. Pour les erreurs **Pas de route** persistantes, vérifiez que les nœuds routeurs intermédiaires sont en ligne.

## Fonctions des messages

### Chat rapide

Messages préconfigurés pour une communication rapide, utiles lorsque taper est peu pratique (gants, petit écran, urgence) :

- La rangée de chat rapide est masquée tant que vous ne l'activez pas. Ouvrez une conversation, appuyez sur le menu à trois points dans la barre supérieure, puis appuyez sur **Afficher le menu de chat rapide**. **Masquer le menu de chat rapide** la range à nouveau.
- La rangée contient une entrée intégrée, la cloche d'alerte 🔔. Elle ajoute un message d'alerte qui inclut un caractère cloche, que les clients compatibles signalent comme alerte. Tous les autres boutons de la rangée sont ceux que vous avez créés.
- Ajoutez, modifiez, réordonnez et supprimez vos propres entrées depuis le même menu à trois points — appuyez sur **Options du chat rapide**.

![Option de chat rapide](../../assets/screenshots/messages_quick_chat.png)

Chaque entrée de chat rapide a un **Nom** — l'étiquette du bouton, limitée à cinq caractères, mise en majuscules, et remplie pour vous à partir du texte du message — et le **Message** qu'elle transporte. Un interrupteur détermine ce que fait l'appui sur le bouton. Une nouvelle entrée démarre sur **Envoyer immédiatement**, donc un appui envoie tout de suite le message ; désactivez l'interrupteur et l'étiquette devient **Ajouter au message**, ce qui place le texte dans le champ de saisie pour que vous le modifiez d'abord.

![Nouvelle boîte de dialogue de chat rapide avec le nom, le message et l'interrupteur d'envoi immédiat](../../assets/screenshots/messages_edit_quick_chat.png)

### Rechercher dans les messages

La recherche couvre tout l'historique de n'importe quelle conversation, depuis l'écran de discussion :

1. Ouvrez une conversation (un canal ou un message direct).
2. Appuyez sur l'**icône de recherche** dans la barre supérieure.
3. Tapez dans le champ **Rechercher dans les messages…**. La recherche s'exécute au fur et à mesure que vous tapez, dans tous les messages enregistrés de cette conversation.
4. Utilisez le compteur **N / M** et les **flèches précédent / suivant** pour passer d'une correspondance à l'autre ; elles sont surlignées dans la conversation.

![Barre de recherche de messages avec compteur de résultats et flèches précédent/suivant](../../assets/screenshots/messages_search_bar.png)

La recherche reste dans la conversation depuis laquelle vous l'avez ouverte et n'atteint ni les autres canaux ni les autres contacts. Elle porte sur les messages enregistrés sur votre téléphone, elle fonctionne donc hors ligne.

### Filtre de messages

Le menu à trois points de la conversation donne aussi accès au filtre de messages, qui masque les messages contenant des mots que vous listez. **Filtre de messages** ouvre ses réglages, **Afficher N filtrés** révèle ce qu'il a masqué dans cette conversation, et **Désactiver le filtre ici** le désactive pour cette seule conversation. Voir [Réglages — Modules et administration](settings-module-admin) pour la liste des mots.

### Bulles de messages

Les messages apparaissent comme des bulles de discussion — les messages envoyés à droite, les messages reçus à gauche. Chaque bulle affiche l'expéditeur, l'horodatage et l'état de remise. Les messages qui sont des réponses incluent un aperçu cité du message d'origine au-dessus de la réponse.

### Mise en forme du texte

Les messages prennent en charge un **Markdown** léger en ligne. Les messages reçus affichent la mise en forme sans les caractères de syntaxe :

| Type | Syntaxe | Rendu |
|------|---------|-------|
| Gras | `**gras**` | **gras** |
| Italique | `*italique*` | *italique* |
| Barré | `~~barré~~` | ~~barré~~ |
| Code en ligne | `` `code` `` | `code` en chasse fixe |
| Lien | `[libellé](https://example.com)` | un **libellé** cliquable |

Lors de la rédaction, placez le curseur dans le champ de message et tapez au moins trois caractères pour faire apparaître une **barre d'outils de mise en forme** sous la saisie. Sélectionnez du texte et appuyez sur un style pour l'encadrer (appuyez à nouveau pour l'enlever) ; sans sélection, un style insère une paire vide avec le curseur entre les marqueurs. Le bouton de lien ouvre une boîte de dialogue pour saisir une URL. Pendant la saisie, le champ affiche le texte mis en forme, mais le message envoyé contient toujours les caractères Markdown.

La mise en forme est transportée sous forme de caractères littéraux sur le mesh, les mêmes octets qu'envoie le client Apple. Les clients qui ne prennent pas en charge le Markdown (anciennes applications, clients de micrologiciel simples) affichent les caractères bruts `**`/`~~`. Les URL, adresses e-mail et numéros de téléphone sont liés automatiquement, avec ou sans Markdown.

### Mentions

Tapez `@` pendant la rédaction pour mentionner un nœud — un sélecteur propose les contacts correspondants au fur et à mesure que vous tapez. Dans un message reçu, une mention apparaît sous forme de puce en surbrillance affichant le nom du nœud ; appuyez dessus pour aller directement à la page de détails de ce nœud.

### Réactions

Réagissez aux messages avec des emojis :
- **Appuyez longuement** sur un message — ou tapez deux fois dessus — pour faire apparaître une barre de réaction rapide au-dessus de la bulle. Ouvrir la barre n'envoie rien.
- La barre se lit, de gauche à droite : **Plus d'actions sur le message** (les trois points), **Plus de réactions** (ajouter), puis vos emojis les plus utilisés, le plus utilisé juste à côté du bouton d'ajout.
- Appuyez sur un emoji de la barre pour l'envoyer ; appuyez sur **Plus de réactions** pour ouvrir le sélecteur complet, ou n'importe où en dehors de la barre pour la fermer sans rien envoyer. Une réaction est un vrai paquet du mesh, elle n'est donc émise que lorsque vous choisissez un emoji.
- Les réactions apparaissent sous la bulle du message.
- Plusieurs utilisateurs peuvent réagir au même message.
- Vous pouvez réagir à vos propres messages ou à ceux des autres.
- Appuyez longuement sur un badge de réaction pour ouvrir la même barre.
- Appuyez sur un badge de réaction pour voir qui a réagi. Une réaction reçue indique le nœud qui l'a relayée, et les détails de remise de votre propre réaction nomment le relais de la même façon qu'un message envoyé.

![Badges de réaction emoji affichés sous un message](../../assets/screenshots/messages_reaction.png)

Les réactions utilisent moins de bande passante du mesh que les messages texte complets.

### Répondre

**Glissez un message vers la droite** pour y répondre — le compositeur s'ouvre avec ce message cité.
Dépasser le seuil de réponse active l'action ; relâcher avant revient sans rien envoyer.
Répondre se trouve aussi dans la feuille d'actions, accessible en appuyant longuement puis en appuyant sur **Plus d'actions sur le message**.

### Séparateurs de jour

Les messages sont regroupés par jour. Le séparateur au-dessus du premier message de chaque jour indique **Aujourd'hui** ou **Hier** pour les deux jours les plus récents, et la date elle-même pour les plus anciens.

### Aller au plus récent

Remonter dans une conversation fait apparaître une commande « aller au plus récent ». Lorsque des messages arrivent pendant que vous êtes remonté, elle nomme le dernier expéditeur et ajoute un compteur des autres messages non lus. Ce compteur compte des messages, pas des personnes : cinq messages non lus d'une même personne s'affichent comme son nom **+4**.

### Actions sur les messages

Appuyez longuement ou tapez deux fois sur un message pour ouvrir la barre de réaction rapide, puis appuyez sur **Plus d'actions sur le message** (l'icône de menu sur cette barre) pour ouvrir la feuille d'actions. La rangée d'emojis s'affiche en haut de la feuille — c'est là que vivent les réactions. Dessous, **Signé · vérifié** apparaît sur un message dont votre nœud a contrôlé la signature avec la clé de l'expéditeur, et **Remise prouvée**, **Échec de la preuve de remise** ou **Preuve de remise non vérifiée** apparaît lorsque l'accusé de votre message contenait une preuve de remise. Viennent ensuite l'horodatage du message et son état de remise, et, pour un message reçu, le nœud qui vous l'a relayé, comme **Relayé par Ridge (0x5A)**. Aucun relais n'apparaît pour un message entendu directement de son expéditeur ou reçu par votre nœud via MQTT. Un message qui a traversé un pont MQTT puis atteint votre nœud par LoRa affiche son dernier relais LoRa, si votre nœud fonctionne avec le micrologiciel 2.7.5 ou plus récent. Puis ces actions :

- **Répondre** — citer le message dans votre réponse
- **Copier** — copier le texte du message dans le presse-papiers
- **Traduire** — traduire un message reçu dans la langue de votre appareil, et basculer entre le texte original et le texte traduit (version Google Play uniquement ; utilise la traduction sur l'appareil). La première traduction vers une langue demande de télécharger un modèle de langue unique et indique sa taille, puis traduit une fois le téléchargement terminé. Si le téléchargement échoue, ou si le message est déjà dans votre langue, l'application le signale au lieu de traduire
- **Sélectionner** — passer en sélection multiple, pour agir sur plusieurs messages à la fois
- **Couper le son des messages de cet appareil sur ce canal** — (canaux uniquement, pas sur vos propres messages) choisissez une durée de sourdine dans la liste. Les messages restent enregistrés et visibles ; seules les notifications et les sons sont coupés, et seulement sur ce canal. Une petite icône de haut-parleur apparaît à côté du nom de l'appareil mis en sourdine, et la même entrée de menu devient **Rétablir le son de cet appareil sur ce canal**. La sourdine survit au redémarrage de l'application
- **Supprimer** — retire le message de ce téléphone. Cela fonctionne sur n'importe quel message de la conversation, le vôtre ou non, et ne le supprime ni du nœud ni du téléphone de quelqu'un d'autre

### Priorité des messages

L'application envoie chaque message que vous rédigez avec la même priorité par défaut — il n'y a pas de niveau d'urgence ou d'alerte à choisir, et rien dans l'application ne place un message direct au-dessus d'une diffusion sur canal. Toute hiérarchisation entre les deux se fait dans le micrologiciel, pas ici. (L'application marque certains de ses propres trafics internes, comme les paquets d'administration et de traceroute, comme fiables ou en arrière-plan, mais ce n'est pas quelque chose que vous contrôlez depuis le compositeur de messages.)

### Limites des messages

- **Longueur maximale :** 200 octets (environ 200 caractères pour un texte ASCII)
- La limite de 200 octets s'applique au compositeur de l'application — la limite de charge utile du mesh est elle-même de 233 octets, donc les messages d'autres expéditeurs (par exemple les App Functions) peuvent arriver un peu plus longs
- **Limitation de débit :** le mesh assure l'équité du temps d'antenne ; un volume de messages élevé peut être ralenti
- **Remise :** les messages sont renvoyés automatiquement si aucun accusé de réception n'est reçu

## Bonnes pratiques

- Utilisez les canaux pour la coordination de groupe
- Utilisez les messages directs pour la communication privée de personne à personne
- Gardez les messages courts — la bande passante du mesh est limitée
- Configurez le chiffrement pour les communications sensibles

## Sujets associés

- [Nœuds](nodes) — appuyez sur un nœud pour commencer un message direct
- [Réglages — Radio et utilisateur](settings-radio-user) — configurer le chiffrement des canaux et les préréglages
- [MQTT](mqtt) — relier les messages de canal à Internet
- [Configuration des canaux](https://meshtastic.org/docs/configuration/radio/channels) — réglages détaillés des canaux sur meshtastic.org
