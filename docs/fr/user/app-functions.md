---
title: Fonctions de l'application
parent: User Guide
nav_order: 19
last_updated: 2026-10-21
description: Exposer les fonctions du mesh au système Android et aux assistants IA embarqués comme Gemini, afin qu'ils puissent lancer des scénarios du mesh sans ouvrir l'application.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Fonctions de l'application

Les fonctions de l'application exposent les capacités de MT_SW au système Android et aux assistants IA embarqués (comme Gemini) grâce à l'API App Functions d'Android. Une fois activées, un assistant peut découvrir et déclencher pour vous des scénarios du mesh, par exemple envoyer un message ou vérifier l'état de votre mesh, sans que vous ouvriez l'application. Les fonctions de l'application sont disponibles **uniquement dans les versions Android de type Google**.

> ℹ️ **Remarque :** Ceci est distinct de l'assistant **Chirpy** intégré à l'application. Les fonctions de l'application permettent à l'assistant IA *du système* d'agir sur votre mesh ; Chirpy est un assistant conversationnel à l'intérieur même de l'application MT_SW.

## Activer les fonctions de l'application

Gérez les fonctions de l'application dans **Réglages → IA du système**. L'écran contient :

- Un **interrupteur général** intitulé **« Autoriser l'accès de l'IA »**, avec le sous-titre *« Permettre aux assistants IA du système (par ex. Gemini) de découvrir et d'utiliser les fonctions du mesh »*. Lorsqu'il est désactivé, aucune fonction n'est exposée au système.
- Un **interrupteur individuel pour chaque fonction**, pour n'exposer que les capacités que vous souhaitez.

> ⚠️ **Important :** Les fonctions de l'application sont activées dès l'installation. Sur une version de type Google, l'interrupteur général et chaque fonction, **Envoyer un message** compris, sont activés par défaut. Un assistant peut donc lire vos données du mesh et envoyer des messages à votre mesh tant que vous n'avez pas désactivé **Autoriser l'accès de l'IA**.

Les fonctions sont regroupées en une section **Fonctions d'écriture** (fonctions qui modifient quelque chose ou envoient des données vers votre mesh) et une section **Fonctions de lecture** (fonctions qui ne font que renvoyer des informations).

![Écran des fonctions de l'application avec l'interrupteur général et les interrupteurs individuels](../../assets/screenshots/app-functions_settings.png)

La capture d'écran montre **Envoyer un message** et **Obtenir les messages récents** désactivés pour illustrer le réglage fonction par fonction ; une installation neuve affiche tous les interrupteurs activés.

### Fonctions d'écriture

| Fonction | Ce qu'elle fait |
|----------|-----------------|
| **Envoyer un message** | Envoie un message texte à un contact (message direct) ou à un canal. Elle refuse un texte de plus de 228 octets et envoie au maximum cinq messages par minute, donc gardez les messages rédigés par l'assistant courts. |

### Fonctions de lecture

| Fonction | Ce qu'elle renvoie |
|----------|--------------------|
| **Obtenir l'état du mesh** | Si vous êtes connecté à un nœud, et combien de nœuds sont en ligne. |
| **Obtenir la liste des nœuds** | La liste des nœuds de votre mesh. |
| **Obtenir les informations sur les canaux** | Des informations sur vos canaux. |
| **Obtenir l'état de l'appareil** | L'état de votre nœud connecté. |
| **Obtenir les détails d'un nœud** | Des informations détaillées sur un nœud précis. |
| **Obtenir les métriques du mesh** | La télémétrie et les métriques de votre mesh. |
| **Obtenir les messages récents** | Les messages récents de vos conversations. |
| **Obtenir le résumé des non-lus** | Un résumé des messages non lus. |

## Confidentialité

> 🔒 **Confidentialité :** La fonction **Envoyer un message** permet à un assistant d'envoyer des messages à votre mesh en votre nom, et les fonctions de lecture lui donnent accès aux données des nœuds, des messages et des métriques. Comme toutes sont activées dès le départ, le choix à faire ici consiste à désactiver ce que vous ne voulez pas, et non à activer ce que vous voulez. Chaque fonction a son propre interrupteur, et **Autoriser l'accès de l'IA** les désactive toutes d'un coup.

## Sujets associés

- [Messages et canaux](messages-and-channels) — envoyer des messages directement dans l'application
- [Nœuds](nodes) — la liste des nœuds dont puisent les fonctions de lecture
- [Métriques des nœuds](node-metrics) — la télémétrie derrière Obtenir les métriques du mesh
