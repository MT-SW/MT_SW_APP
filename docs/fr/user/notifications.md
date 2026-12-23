---
title: Notifications
parent: User Guide
nav_order: 18
last_updated: 2026-12-22
description: À quoi sert chaque notification MT_SW, comment en couper une sans les autres, et ce que vous pouvez faire depuis une notification de message ou une montre.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Notifications

MT_SW affiche une notification lorsqu'un élément de votre mesh a besoin de vous alors que l'application n'est pas visible : un message, un nouveau nœud, une batterie faible ou un avis de votre nœud. Chaque type est une catégorie de notification Android distincte, vous pouvez donc en couper une et garder les autres.

## Catégories de notifications

Pour voir les catégories, appuyez sur **Notifications de l'application** dans la section **Informations** des **Réglages**. Cela ouvre les réglages de notifications Android pour MT_SW, où les catégories sont rangées en trois groupes.

Sur iPhone/iPad, cette ligne s'appelle **Notifications (dans les réglages de l'iPhone)** et ouvre la page de l'application dans les réglages de l'iPhone. On y trouve les réglages système des notifications (son, bannières, pastille, écran verrouillé) et les interrupteurs qui déterminent quels événements affichent une notification : message direct, nouveaux nœuds, batterie faible, réactions, waypoints et le son lorsque l'application est ouverte. Un changement dans les réglages de l'iPhone prend effet immédiatement, et les changements faits par l'application elle-même (par exemple la désactivation automatique des notifications de nouveaux nœuds lors d'un événement) s'y affichent.

| Groupe | Catégorie | Envoyée pour | Un appui ouvre |
|---|---|---|---|
| Messages | Notifications de messages directs | Un message qui vous est envoyé directement | La conversation |
| Messages | Notifications de messages diffusés | Un message sur un de vos canaux | Le canal |
| Messages | Notifications de réactions | Une réaction emoji à un message d'une de vos conversations | La conversation |
| Messages | Notifications de waypoints | Un waypoint partagé sur le mesh, ou le franchissement d'une géoclôture | Le waypoint sur la carte |
| Messages | Notifications d'alerte | Une alerte critique envoyée par un nœud | La conversation |
| Mesh | Notifications de nouveaux nœuds | Un nœud entendu pour la première fois | Les détails du nœud, ou la liste des nœuds si plusieurs sont nouveaux |
| Mesh | Surveillance d'un nœud | Un nœud silencieux plus longtemps que la durée réglée pour lui dans la surveillance | Les détails du nœud |
| Mesh | Notifications d'invitation au mesh | Une invitation à rejoindre un mesh proche | Découverte du mesh local |
| Mesh | Notifications de batterie faible (nœuds favoris) | La batterie d'un nœud favori est presque vide | Les détails du nœud |
| Appareil | Notifications de service | La connexion à votre nœud pendant que l'application tourne en arrière-plan | L'application |
| Appareil | Notifications de batterie faible | La batterie de votre nœud est presque vide | Les détails du nœud |
| Appareil | Notifications radio | Avis de votre nœud, comme les demandes de vérification de clé et les avertissements de sécurité | L'application |
| Appareil | Notifications de mise à jour et de connexion | Une mise à jour du micrologiciel de votre nœud, ou un problème de reconnexion à celui-ci | Mise à jour du micrologiciel, ou Connexions |

Par défaut, les messages directs, les alertes et les avis de votre nœud s'affichent à l'écran, les invitations au mesh et la notification de service arrivent sans son, et les autres émettent un son. Android conserve ce que vous modifiez pour une catégorie, et l'application ne peut pas le rétablir.

Les notifications d'alerte jouent un son d'alarme. Pour qu'elles passent aussi le mode Ne pas déranger, ouvrez la catégorie et autorisez-la à passer outre le mode Ne pas déranger, étape que propose [Mise en route](onboarding#critical-alerts-permission) pendant la configuration.

Les nouveaux nœuds partagent une seule notification, qui les compte et affiche les cinq plus récents. Elle ne vous alerte qu'au maximum toutes les 15 minutes et se met à jour sans son entre-temps.

La notification de service reste dans le volet tant que MT_SW est connecté en arrière-plan. Elle indique l'état de la connexion, et affiche aussi la progression pendant une mise à jour du micrologiciel ou une recherche de préréglages. Sur Android 16 et plus récent, vous pouvez la transformer en une [notification adaptative](connections#adaptive-notifications) qui affiche votre mesh ou un seul nœud dans la barre d'état.

Sur un téléviseur, l'application se déconnecte de votre nœud quand vous la quittez, une fois la mise à jour du micrologiciel ou la recherche de préréglages terminée, et se reconnecte lorsque vous la rouvrez.

> ℹ️ **Remarque :** L'application Bureau n'a pas de catégories de notifications. Elle règle les notifications depuis ses propres réglages, décrits dans [Préférences de notification](desktop#notification-preferences).

## Quand un message vous notifie

Une seule notification regroupe les messages récents de chaque conversation. Qu'un nouveau message s'ajoute ou non dépend de l'endroit où vous vous trouvez :

- **Vous lisez cette conversation :** aucune notification n'est affichée, puisque le message est déjà à l'écran.
- **Dans l'application, sur un autre écran :** la notification se met à jour sans son.
- **Ailleurs :** la notification se met à jour et vous alerte selon le réglage de sa catégorie.

Couper le son d'une conversation ou d'un canal arrête ses notifications, sauf pour un message qui vous mentionne. Couper le son d'un nœud arrête ses notifications, même lorsqu'il vous mentionne. La façon de couper le son est expliquée dans [Messages et canaux](messages-and-channels). Une alerte critique vous alerte toujours pendant que vous lisez sa conversation, et seule la mise en sourdine la fait taire. Un canal dont le son est coupé sur la radio est aussi silencieux sur le téléphone, sauf pour une alerte critique ou un message qui vous mentionne.

## Agir depuis une notification

Une notification de message propose trois actions :

- **Répondre** envoie un message à cette conversation sans ouvrir l'application. La notification se met ensuite à jour pour afficher votre réponse.
- **Marquer comme lu** efface le nombre de messages non lus de la conversation et ferme la notification.
- **👍** réagit au message le plus récent avec un pouce levé.

Sur Android 11 et plus récent, une notification de message peut aussi s'ouvrir sous forme de bulle flottante, décrite dans [Bulles de conversation](messages-and-channels#conversation-bubbles).

## Sur une montre

Une montre Wear OS jumelée à votre téléphone affiche toutes les notifications MT_SW, sauf la notification de service, qu'Android garde sur le téléphone parce qu'elle ne disparaît jamais. Une notification de message conserve ses actions sur la montre, et **Répondre** peut y proposer des réponses suggérées. Les réglages de notifications propres à la montre déterminent si MT_SW y apparaît.

## Notifications de test

Dans les Réglages (bureau et téléphone), trois boutons de test sont disponibles : « Test de l'alarme (SOS) », « Test d'un avis de la radio » et « Test de notification de nouveau nœud ». Ils montrent immédiatement à quoi ressemblent ces notifications et si elles arrivent bien, sans attendre un vrai événement. Un type désactivé dans les réglages n'arrive pas non plus en test. Le test de la surveillance d'un nœud se trouve dans les détails du nœud.

## Sujets associés

- [Messages et canaux](messages-and-channels) — couper le son des conversations et des nœuds, bulles et états des messages
- [Mise en route](onboarding) — les étapes de notification et d'alerte critique de la configuration
- [Mises à jour du micrologiciel](firmware) — l'écran qu'ouvre une notification de mise à jour
- [Découverte du mesh local](discovery) — ce que propose une invitation au mesh
